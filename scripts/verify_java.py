#!/usr/bin/env python3
"""Compile and test every Java solution in the sheet and the AI pages.

A solution is any fenced block written as ```java title="Name.java" in
sheet/ or ai/. Its class (LeetCode's `class Solution` is renamed to `Name`)
is compiled together with tests/java/, and every test class's run() is called.

    python3 scripts/verify_java.py           # compile + run all tests
"""
import pathlib, re, shutil, subprocess, sys, textwrap

ROOT = pathlib.Path(__file__).resolve().parent.parent
SRC_DIRS = ["sheet", "ai"]
OUT = ROOT / "build" / "java"
FENCE = re.compile(r'^([ \t]*)```java title="([A-Za-z0-9_]+)\.java"[^\n]*\n(.*?)^\1```', re.M | re.S)
IMPORTS = """import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
"""

def main() -> int:
    shutil.rmtree(OUT, ignore_errors=True)
    src = OUT / "src"; src.mkdir(parents=True)
    seen = {}
    for d in SRC_DIRS:
        for md in sorted((ROOT / d).rglob("*.md")):
            text = md.read_text()
            for m in FENCE.finditer(text):
                indent, name, body = m.group(1), m.group(2), m.group(3)
                code = textwrap.dedent("\n".join(l[len(indent):] if l.startswith(indent) else l
                                                 for l in body.splitlines()))
                if name in seen:
                    print(f"duplicate solution name {name}: {seen[name]} and {md.relative_to(ROOT)}")
                    return 1
                seen[name] = md.relative_to(ROOT)
                imports = "\n".join(l for l in code.splitlines() if l.startswith("import "))
                code = "\n".join(l for l in code.splitlines() if not l.startswith("import "))
                code = re.sub(r"\bclass Solution\b", f"class {name}", code)
                if not re.search(rf"\b(class|interface|record|enum) {name}\b", code):
                    code = f"class {name} {{\n{code}\n}}"
                (src / f"{name}.java").write_text(IMPORTS + imports + "\n" + code + "\n")
    tests = sorted((ROOT / "tests" / "java").glob("*.java"))
    for t in tests:
        shutil.copy(t, src / t.name)
    test_classes = [t.stem for t in tests if t.stem.startswith("Test")]
    runner = "public class RunAll { public static void main(String[] a) throws Exception {\n"
    for c in test_classes:
        runner += f'  T.section("{c}"); {c}.run();\n'
    runner += "  T.summary(); } }\n"
    (src / "RunAll.java").write_text(runner)

    # Which solutions does no test mention?
    test_text = "\n".join(t.read_text() for t in tests)
    untested = sorted(n for n in seen if not re.search(rf"\b{n}\b", test_text))

    classes = OUT / "classes"; classes.mkdir()
    files = [str(p) for p in src.glob("*.java")]
    r = subprocess.run(["javac", "-nowarn", "-encoding", "UTF-8", "-d", str(classes), *files],
                       capture_output=True, text=True)
    if r.returncode != 0:
        print(r.stdout + r.stderr)
        print("COMPILE FAILED")
        return 1
    r = subprocess.run(["java", "-ea", "-cp", str(classes), "RunAll"], capture_output=True, text=True)
    print(r.stdout[-6000:], r.stderr[-4000:], sep="")
    print(f"{len(seen)} solutions compiled; {len(test_classes)} test classes.")
    if untested:
        print("No test mentions:", ", ".join(untested))
    return r.returncode

if __name__ == "__main__":
    sys.exit(main())
