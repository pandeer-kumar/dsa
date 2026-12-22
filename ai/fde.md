# Forward Deployed Engineer (FDE) Interviews

A **Forward Deployed Engineer** writes production code *inside a customer's problem*. The job sits between software engineering, solutions engineering and product. Palantir started the title. Since 2024 it has spread to AI labs and AI-product companies, where FDEs take a model or an agent platform and make it work on one customer's messy data, systems and constraints.

!!! quip "Commentary"
    Forward deployed engineer: a software engineer who can also translate "can you make it pop?" into a schema migration.

!!! warning "Reported, not official"
    Companies don't publish their FDE question banks. Everything here comes from **candidate reports and prep-industry write-ups** from 2025–2026 (see [Sources](#sources)). Loops differ by team and change often, so ask your recruiter which rounds you'll get.

**Who hires FDEs (or the same job under another name):**

| Company | Title(s) | Reported emphasis |
|---|---|---|
| Palantir | Forward Deployed Software Engineer (FDSE), Deployment Strategist | Decomposition, data modelling, stakeholder realism |
| OpenAI | Forward Deployed Engineer | Take-home build + defense, AI-enabled coding, customer empathy |
| Anthropic | Forward Deployed Engineer, Applied AI Engineer | Building with models, evaluating outputs, practical trade-offs |
| Scale AI | Forward Deployed Engineer / AI Engineer | Project-style coding, debugging an unfamiliar codebase, enterprise RAG / eval design |
| Databricks | Forward Deployed Engineer | Production systems, data pipelines, customer trust |
| Sierra | Agent Engineer | Take-home support agent, TypeScript debugging, plan/build/review onsite |
| Decagon, Cresta, Harvey, Glean and other AI-agent startups | FDE / Agent Engineer / AI Deployment Engineer | Shipping agents for enterprise customers; evals; integrations |

---

## The FDE loop: what each round tests

| Round | What happens | What they score | Prepare with |
|---|---|---|---|
| Recruiter / "why FDE" | Why customer-facing engineering, and why this company | Motivation, communication, travel/ambiguity tolerance | [Behavioral](#behavioral-questions) below |
| Coding | Usually **practical**: parse, clean, aggregate, call an API, write a class. Sometimes LeetCode-medium. Sometimes AI-enabled. | Working code fast, clean structure, edge cases | [FDE coding exercises](#fde-coding-exercises) below, [DSA Sheet](../sheet/index.md) |
| Take-home build + defense | Build a small working system for a customer use case (often an agent or RAG app), then defend it live | Scoping, prioritization, evals, observability, can you explain trade-offs | [Take-home checklist](#the-take-home-build) |
| Decomposition | A vague real-world problem ("a city wants faster ambulances"). Break it down, model the data, propose an MVP. Little or no code. | Structure, clarifying questions, data model, realism, trade-offs | [Decomposition](#decomposition-rounds) |
| Customer case / role-play | Interviewer plays a customer with a demand, a complaint or a bad idea | Listening, pushing back with reasons, finding the real need | [Customer scenarios](#customer-scenario-questions) |
| Production AI deep dive | Questions on evals, hallucination, latency, cost, security, deployment options | Real production judgment, not buzzwords | [Production AI questions](#production-ai-deep-dive-questions), [Agentic Q&A](agentic-engineering.md) |
| Debugging | Unfamiliar multi-file code that's broken (one reported version: ~200 lines calling a live model endpoint that returns nothing) | Systematic debugging: reproduce, isolate, read logs, fix, verify | [AI-assisted drills](ai-assisted-coding.md#practice-drills) |
| System design | An agent or AI system for a specific customer | Fits the customer's constraints, handles failure, measurable | [Agentic System Design](agentic-system-design.md) |

!!! focus "The one thing every round checks"
    **Do you go after the customer's actual outcome, or just the literal request?** Ask "what does success look like, and how will we measure it?" in every round, technical rounds included.

---

## Decomposition rounds

You get a broad problem with no right answer. Interviewers score **how you structure it**: clarifying questions, stakeholders, data, a first useful thing to ship, and trade-offs. A specific final answer matters less. For FDSE candidates, reports say Palantir weighs **stakeholder mapping and deployment realism** most heavily.

### The framework (memorize the order)

| Step | Ask yourself | Say out loud |
|---|---|---|
| 1. **Clarify the goal** | What decision or outcome changes if we succeed? | "Before I design anything: who's asking, and what does 'better' mean here?" |
| 2. **Pick one metric** | How will we know it worked? | "I'll use median and p90 response time, measured end to end." |
| 3. **Map stakeholders** | Who uses it, who owns the data, who can block it? | "Dispatchers use it, the city CIO owns the systems, the union cares about crew workload." |
| 4. **Break the metric into parts** | Where does the time, cost or error actually come from? | "Response time = call answered + triage + dispatch decision + drive." |
| 5. **Model the data** | Which entities and events exist, and where do they live? | Sketch tables: `Call`, `Incident`, `Unit`, `UnitLocationPing`, `Hospital`. |
| 6. **Find the biggest lever** | Which part is largest and most fixable? | "Drive time is 60% of the total, so I'd start there." |
| 7. **MVP** | What can ship in 2–4 weeks and prove value? | "A dashboard plus a recommended-unit suggestion. A human still decides." |
| 8. **Risks and rollout** | Data quality, privacy, adoption, failure modes | "Bad GPS pings → fallback to last known station. Shadow mode first." |
| 9. **Iterate** | What would v2 and v3 be? | "Then predictive pre-positioning of units by hour and neighborhood." |

### Worked example 1: "A city wants to cut ambulance response times in half."

??? success "Walk-through (what a strong answer sounds like)"
    **Clarify.** "Is this all calls, or the life-threatening ones? Is 'response time' counted from when the call rings or from dispatch? What's today's number?" Assume: priority-1 calls, ring to arrival on scene, currently a median of 11 minutes.

    **Metric.** Median and p90 of ring→arrival for priority-1 calls. p90 matters because the worst cases are where people die.

    **Break the metric down.** `call answer → triage → unit assigned → unit en route → arrival`. Ask for data on each segment. Suppose triage takes 2 minutes, assignment 1.5, and driving 7.5.

    **Stakeholders.** Call-takers, dispatchers, ambulance crews, hospital ERs (ambulances get stuck at handover), the city's IT team (who owns the computer-aided dispatch system), and the public.

    **Data model.**

    ```text
    Call(id, ring_ts, answer_ts, caller_location, priority)
    Incident(id, call_id, triage_code, assigned_unit_id, assigned_ts)
    Unit(id, type, home_station, status)
    UnitPing(unit_id, ts, lat, lon, status)        -- GPS, every 10 s
    Handover(unit_id, hospital_id, arrive_ts, clear_ts)
    ```

    **Levers, ranked:**
    1. **Assignment**: dispatchers pick the nearest unit *by station*, not by live GPS. Recommending the closest available unit by live location and road ETA is cheap and fast to ship.
    2. **Availability**: units stuck in hospital handover look "busy". Track handover times and flag the hospitals that are slow to release crews.
    3. **Positioning**: demand clusters by hour and area, so pre-position units (v2, needs historical modelling).
    4. **Triage**: a shorter scripted triage for obvious cases (needs medical sign-off, so it's slow to change).

    **MVP (4 weeks).** Ingest the GPS pings and dispatch logs. Show a live map plus a "recommended unit" with ETA. Run it in **shadow mode** for 2 weeks and compare its picks with the dispatcher's. Then switch it on as a suggestion. The dispatcher still decides.

    **Risks.** Stale GPS (fall back to the last known location plus an age warning). Road ETAs wrong at rush hour (calibrate against real drive times). Dispatcher trust (show *why* a unit was recommended). Privacy (caller location data must stay inside the city's systems).

    **Close with the measure.** "Success means p90 down by 2 minutes within a quarter. If the shadow-mode comparison shows no gain, we stop and look at handover delays instead."

### Worked example 2: "An insurance company wants an AI agent to process claims."

??? success "Walk-through"
    **Clarify.** "Which claims: auto, home, health? What does 'process' mean: intake, fraud screening, deciding payout? What volume? Today's cost and turnaround?" Assume: auto claims under $5k, 20k a month, currently a 6-day turnaround.

    **Metric.** Turnaround time, plus **error rate on decisions** as a guardrail (never trade accuracy for speed silently), plus cost per claim.

    **Stakeholders.** Claims adjusters (users), compliance and legal (they can block), the fraud team, customers, and IT (who owns the policy and claims systems).

    **Break it down.** Intake (forms, photos, police reports), coverage check, damage estimate, fraud signals, decision, payment, customer communication.

    **Where an agent helps and where it shouldn't.**
    - Good fit: extracting fields from documents, checking policy coverage against the policy text, drafting the adjuster's summary, chasing missing documents.
    - Keep with a human: final approve or deny, anything above a threshold, any fraud flag.

    **Architecture (MVP).** An agent with read-only tools `get_policy`, `get_claim_docs` and `check_coverage(policy, incident)`, and one write tool `request_missing_document` (sends a templated email). It outputs a **structured recommendation** `{coverage: yes|no|unclear, estimate, missing_docs, rationale with citations}` to the adjuster's queue.

    **Evals before launch.** 300 historical claims with known outcomes form the golden set. Measure field-extraction accuracy, coverage-decision agreement with the adjusters, and how often citations are correct. Gate releases on no regression.

    **Cost control.** Use a small model for extraction and a larger model only for the coverage reasoning. Cache policy text. Cap tokens per claim. The reported Scale-style version of this question asks about cost explicitly, so give numbers: "~8k tokens per claim × 20k claims a month: price it and compare it with adjuster hours saved."

    **Rollout.** Shadow mode, then assist mode (the adjuster sees the draft), then auto-approve only for low-value, high-confidence, no-flag claims. Audit log every step for compliance.

### Practice prompts

Do one a day, 30 minutes, out loud, using the framework. Write the data model each time.

1. A hospital wants to reduce no-show appointments.
2. A grocery chain wants fewer stockouts without more waste.
3. A bank wants to detect money-laundering networks.
4. A city wants to reduce traffic congestion.
5. An airline wants to cut the cost of flight delays.
6. A factory wants to predict machine failures.
7. A company's support team is overwhelmed: design an AI agent to help.
8. A law firm wants to search 20 years of contracts with an LLM.
9. A government agency wants to track the spread of a disease.
10. A retailer wants an AI shopping assistant that never recommends out-of-stock items.
11. A logistics company wants to cut failed deliveries.
12. A sales team wants an agent that updates the CRM after every call.

---

## Customer scenario questions

The interviewer plays the customer. Strong answers **find the underlying need, push back with reasons, and offer a path forward**. Never just say yes, and never just say no.

??? question "\"We want to fine-tune a model on our docs instead of using RAG.\""
    Ask *why*. Usually they want accurate answers about their documents, and fine-tuning teaches style and format better than it teaches facts. Facts change, and fine-tuned knowledge goes stale and can't cite sources. Propose RAG with citations first, measured on their own questions. Keep fine-tuning on the table for tone, output format, or a narrow classification task, once there's an eval set showing that RAG alone falls short.

??? question "\"The agent worked in the demo but fails in production.\""
    Get real failing examples first, the actual traces. Usual causes: production inputs are longer or messier, tools time out or return different shapes, users phrase things differently, retrieval misses documents that weren't in the demo set. Fix the process too: turn every failure into an eval case, add tracing per step, and gate releases on the eval.

??? question "\"We need 100% accuracy.\""
    No probabilistic system gives 100%, and neither do their humans today. Ask what today's human error rate is and what an error *costs*. Then design for it: high-confidence cases go automatic, low-confidence ones go to a person, and high-stakes actions need approval. Report precision at a given coverage level ("98% correct on the 70% we automate; the rest goes to people").

??? question "\"Our security team won't let data leave our network.\""
    Options: a cloud-hosted model in their region with zero-data-retention terms, a private deployment in their own cloud account, or a self-hosted open-weight model. Lay out the trade-offs: quality, cost, ops burden, latency. Redact or tokenize PII before calls. Bring the security team in early with a data-flow diagram. They're stakeholders, not blockers.

??? question "\"Responses are too slow.\""
    Measure where the time goes: retrieval, the model, tool calls, network. Fixes: stream tokens, use a smaller or faster model for easy steps, run independent tool calls in parallel, cache retrieval and prompt prefixes, shorten prompts, cut the number of agent steps. Agree on a latency target with the customer, for example p95 under 4 s to the first token.

??? question "\"Can you also add feature X?\" (out of scope, mid-project)"
    Find the need behind X. Estimate its cost and what it pushes back. Offer options: swap it for something in scope, put it in phase 2, or a cheaper version that covers 80% of the need. Put the decision in writing. Saying "yes" to everything is how deployments fail.

??? question "\"Your agent gave a customer a wrong refund amount. What happened?\""
    First contain it: pause that action or require approval, and fix the affected customer. Then investigate from the trace: was it bad retrieval, a wrong tool result, or the model doing arithmetic? Fix the root cause (compute amounts in code, not in the model) and add the case to the evals. Then write a short, blameless incident note for the customer. Owning it builds trust.

??? question "\"Why should we use you instead of building it ourselves?\""
    Don't oversell. Talk about time to value, eval tooling, experience with similar deployments, and ongoing improvements. Also say when building it themselves makes sense (a very narrow task, strong in-house ML team). Being honest earns trust.

??? question "\"Our users don't trust the AI's answers.\""
    Show sources (citations to the exact passage), confidence, and an easy way to flag a wrong answer. Measure trust by tracking how often users act on the answer and how often they override it. Start with a narrower scope where accuracy is high, and grow from there.

??? question "\"The model's costs are higher than we budgeted.\""
    Break the bill down per feature and per step. Fixes: route easy requests to a smaller model, cache prompts and results, trim the context (retrieve fewer and better chunks), cap agent steps, batch offline work. Compare the cost per resolved task, not per token, with the human cost.

---

## Production AI deep-dive questions

Short model answers. For longer treatments see the [Agentic Engineering Q&A](agentic-engineering.md).

??? question "How would you evaluate this agent? Walk me through the golden dataset, regression suite and drift detection."
    - **Golden set:** 100–500 real, representative tasks, with expected outcomes labeled by domain experts. Include hard and adversarial cases. Version it.
    - **Metrics:** task success (deterministic checks where possible, such as the right tool called or the right final state), plus an LLM-as-judge with a written rubric for open-ended answers, calibrated against human labels.
    - **Regression suite:** run on every prompt, model or tool change, and block the release if a key metric drops.
    - **Drift:** sample live traffic every week, label a slice, and compare score distributions. Also watch proxy signals: escalation rate, thumbs-down rate, tool error rate, average steps.
    - Reports say this question is where many candidates fail the final round at AI labs, so be concrete.

??? question "Hosted API model vs. self-hosted open-weight model on the customer's infrastructure?"
    - **Hosted:** best quality, no ops, fast to start. The concerns are data residency, vendor dependence, and cost at scale.
    - **Self-hosted:** data never leaves, and cost per token can be lower at high steady volume. The concerns are GPU capacity and ops, usually lower quality, and you own updates and safety.
    - A common middle ground is hosted with zero data retention in the customer's region, or a private deployment through their cloud provider.
    - Decide with the customer's quality bar (run the eval on both), volume, compliance rules and team skills.

??? question "How do you handle prompt injection in a customer-facing agent?"
    Assume it will happen. Treat all retrieved and tool-returned text as untrusted data, and put it in clearly marked sections. Give the agent least-privilege tools (read-only where possible). Require human approval for irreversible actions. Validate tool arguments in code. Allowlist destinations for anything that sends data out. Check output for leaked secrets. Red-team with injection cases in the eval set. Never rely on "the prompt tells it not to" alone.

??? question "How do you stop hallucinated answers in a RAG system?"
    Retrieve well (hybrid search, reranking) and measure recall@k. Instruct the model to answer only from the provided context and to say "I don't know" otherwise. Require a citation per claim, and verify in code that each cited span exists and supports the claim (an LLM judge can check support). Track a groundedness score in evals. In the UI, show sources.

??? question "How would you version and roll out a prompt change?"
    Prompts are code: keep them in version control with an ID. Run the regression eval, then canary to 5% of traffic with metrics compared against the old version, then ramp up. Make rollback one config flip. Log the prompt version in every trace.

??? question "What do you log, and what must you never log?"
    Log per step: inputs (redacted), retrieved document IDs, tool calls with arguments and results, model version, prompt version, tokens, latency, cost, final outcome and user feedback. Never log in plaintext: secrets, raw PII where policy forbids it, payment data. Set retention rules with the customer.

??? question "How do you make tool calls reliable?"
    Strict JSON schemas, argument validation with error messages the model can fix, timeouts, retries with backoff for transient errors only, idempotency keys for writes, and a cap on steps. Return errors to the model as text so it can recover. Watch the tool error rate per tool. (Built in [Agentic Coding #2 and #7](agentic-coding.md).)

??? question "When would you use a multi-agent design, and when not?"
    Use one agent until it clearly fails: it's simpler, cheaper and easier to debug. Split when the tasks need different tools or permissions, when the context gets too big, or when parallel research really speeds things up. Each extra agent adds failure points and cost, so define how sub-agents report back and what happens when one fails.

??? question "How do you estimate and control cost before launch?"
    Tokens per task × tasks per month × price. Measure on the eval set, not by guessing. Controls: model routing, caching, shorter context, step caps, batch APIs for offline work. Alert when cost per task drifts.

??? question "The customer's data is messy: duplicates, missing fields, five formats. What do you do?"
    Profile it first: counts, null rates, distinct formats. Write a normalization layer with tests. Dedupe with clear rules (same normalized email, or same phone). Keep raw and cleaned data apart, and quarantine records that fail validation. Report data-quality numbers to the customer. Building this is the [entity-resolution exercise](#3-deduplicate-customer-records) below.

??? question "How do you handle PII?"
    Minimize: send only the fields the task needs. Redact or tokenize before the model call and re-insert after. Choose deployments with data-residency guarantees. Control access by role. Audit-log every access. Check outputs for leaked PII.

??? question "What's your approach when you're dropped into a customer's unfamiliar codebase?"
    Run it and reproduce the problem first. Read the entry points, data flow and config. Check logs and recent changes. Add logging around the failing path. Form one hypothesis at a time and test it. Make the smallest fix, add a test, and explain it. AI tools help you read code faster, but verify what they say.

---

## The take-home build

A typical take-home is a small agent or RAG app for a described customer, built in a few days and then defended live. Reported grading covers **prioritization, metrics and observability** as much as features.

**Checklist that reviewers notice:**

- [ ] A README that opens with the **customer problem**, your scope decisions, and what you deliberately left out
- [ ] One command to run it; secrets read from env vars and never committed
- [ ] A small **eval set** (10–30 cases) and a script that prints the scores
- [ ] Logging or tracing for each agent step (tool calls, tokens, latency)
- [ ] Error handling: timeouts, a bad tool response, an empty retrieval
- [ ] At least one guardrail: human approval for a risky action, or "I don't know" when context is missing
- [ ] A cost estimate per request
- [ ] A "what I'd do next" section with 3–5 ranked items

**In the live defense** they ask "why this approach, and what did you decide against?" Prepare one alternative for every major choice and say why you rejected it.

---

!!! quip "Meanwhile"
    Customer data, a field guide: dates in four formats, phone numbers with emoji in them, and one column called `final_FINAL_v2_use_this`.

## FDE coding exercises

FDE coding rounds lean **practical**: messy input, a clear deliverable, working code fast. Each solution below is compiled and tested by `scripts/verify_java.py`.

### 1. Class-balanced sampling

Reported in an FDE loop (Cresta). Given labeled examples, return a sample with **at most `perClass` examples from each label**, so a rare class isn't drowned out. It must be reproducible (seeded) and keep the original order inside each class.

??? tip "Approach"
    Group by label, keeping insertion order with `LinkedHashMap`. For each group, if it's larger than `perClass`, pick `perClass` random indices with a partial Fisher–Yates shuffle, then sort the picked indices to keep the original order. Follow-ups: "sample to the size of the smallest class" (`perClass = min group size`) or "oversample rare classes" (sample with replacement up to a target).

??? success "Java solution · O(n log n) time"
    ```java title="BalancedSampler.java"
    class BalancedSampler {
        record Example(String text, String label) {}

        static List<Example> sample(List<Example> data, int perClass, long seed) {
            Random rnd = new Random(seed);
            Map<String, List<Example>> byLabel = new LinkedHashMap<>();
            for (Example e : data) byLabel.computeIfAbsent(e.label(), k -> new ArrayList<>()).add(e);

            List<Example> out = new ArrayList<>();
            for (List<Example> group : byLabel.values()) {
                if (group.size() <= perClass) { out.addAll(group); continue; }
                int[] idx = new int[group.size()];
                for (int i = 0; i < idx.length; i++) idx[i] = i;
                for (int i = 0; i < perClass; i++) {              // partial Fisher-Yates
                    int j = i + rnd.nextInt(idx.length - i);
                    int t = idx[i]; idx[i] = idx[j]; idx[j] = t;
                }
                int[] picked = Arrays.copyOf(idx, perClass);
                Arrays.sort(picked);                               // keep original order
                for (int i : picked) out.add(group.get(i));
            }
            return out;
        }

        /** Balance to the smallest class. */
        static List<Example> balanceToSmallest(List<Example> data, long seed) {
            Map<String, Integer> counts = new HashMap<>();
            for (Example e : data) counts.merge(e.label(), 1, Integer::sum);
            int min = counts.values().stream().min(Integer::compare).orElse(0);
            return sample(data, min, seed);
        }
    }
    ```

### 2. Parse a CSV log and report p95 latency per endpoint

The classic "here's a messy file, give me a report" task. Lines look like `timestamp,endpoint,status,latency_ms`. Fields may be quoted and contain commas. Skip malformed lines and **count** them; don't crash.

??? tip "Approach"
    Write a tiny CSV splitter that respects quotes (`""` inside quotes is an escaped quote). Then group latencies by endpoint and compute the p95 with the nearest-rank method: sort, then take index `ceil(0.95·n) − 1`. Report the endpoints sorted by name. Say out loud which percentile definition you picked, because interviewers check that you know there are several.

??? success "Java solution · O(n log n) time"
    ```java title="LatencyReport.java"
    class LatencyReport {
        record Row(String endpoint, int count, int errors, long p95) {}

        static List<String> splitCsv(String line) {
            List<String> out = new ArrayList<>();
            StringBuilder cur = new StringBuilder();
            boolean inQuotes = false;
            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                if (inQuotes) {
                    if (c == '"' && i + 1 < line.length() && line.charAt(i + 1) == '"') { cur.append('"'); i++; }
                    else if (c == '"') inQuotes = false;
                    else cur.append(c);
                } else if (c == '"') inQuotes = true;
                else if (c == ',') { out.add(cur.toString()); cur.setLength(0); }
                else cur.append(c);
            }
            out.add(cur.toString());
            return out;
        }

        static long percentile(List<Long> values, double p) {     // nearest-rank
            List<Long> s = new ArrayList<>(values);
            Collections.sort(s);
            int rank = (int) Math.ceil(p * s.size());
            return s.get(Math.max(0, rank - 1));
        }

        /** Returns the report rows; malformed[0] receives the number of skipped lines. */
        static List<Row> report(List<String> lines, int[] malformed) {
            Map<String, List<Long>> lat = new TreeMap<>();
            Map<String, Integer> errors = new HashMap<>();
            malformed[0] = 0;
            for (String line : lines) {
                if (line.isBlank() || line.startsWith("timestamp")) continue;  // header
                List<String> f = splitCsv(line);
                try {
                    if (f.size() != 4) throw new IllegalArgumentException();
                    String ep = f.get(1).trim();
                    int status = Integer.parseInt(f.get(2).trim());
                    long ms = Long.parseLong(f.get(3).trim());
                    if (ep.isEmpty() || ms < 0) throw new IllegalArgumentException();
                    lat.computeIfAbsent(ep, k -> new ArrayList<>()).add(ms);
                    if (status >= 500) errors.merge(ep, 1, Integer::sum);
                } catch (IllegalArgumentException e) {      // NumberFormatException is a subclass
                    malformed[0]++;
                }
            }
            List<Row> out = new ArrayList<>();
            for (var e : lat.entrySet())
                out.add(new Row(e.getKey(), e.getValue().size(), errors.getOrDefault(e.getKey(), 0),
                                percentile(e.getValue(), 0.95)));
            return out;
        }
    }
    ```

### 3. Deduplicate customer records

Customer data from three systems. Two records are the **same customer** if they share a normalized email *or* a normalized phone number, and that rule is transitive. Return the groups. This is entity resolution, the most common FDE data task.

??? tip "Approach"
    Normalize first: lowercase and trim emails, and for Gmail drop the dots and the `+tag` in the local part. Phones keep their digits only and then their last 10 digits. Then use **union-find**: map each normalized key to the first record that had it, and union every later record with that one. Group by root. It's the same idea as [Accounts Merge](../sheet/13-advanced-graphs.md). Follow-up: fuzzy names. Use them only as a *signal* to send pairs to human review, never to auto-merge.

??? success "Java solution · O(n · α(n)) time"
    ```java title="RecordDedup.java"
    class RecordDedup {
        record Customer(String id, String name, String email, String phone) {}

        static String normEmail(String e) {
            if (e == null || e.isBlank()) return null;
            e = e.trim().toLowerCase();
            int at = e.indexOf('@');
            if (at < 0) return null;
            String local = e.substring(0, at), domain = e.substring(at + 1);
            int plus = local.indexOf('+');
            if (plus >= 0) local = local.substring(0, plus);
            if (domain.equals("gmail.com") || domain.equals("googlemail.com")) {
                local = local.replace(".", ""); domain = "gmail.com";
            }
            return local + "@" + domain;
        }

        static String normPhone(String p) {
            if (p == null) return null;
            String d = p.replaceAll("[^0-9]", "");
            if (d.length() < 10) return null;                    // too short to trust
            return d.substring(d.length() - 10);
        }

        static int[] parent;
        static int find(int x) { while (parent[x] != x) x = parent[x] = parent[parent[x]]; return x; }

        /** Groups of record ids, each group sorted, groups ordered by their first id. */
        static List<List<String>> dedupe(List<Customer> rows) {
            int n = rows.size();
            parent = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
            Map<String, Integer> owner = new HashMap<>();
            for (int i = 0; i < n; i++) {
                Customer c = rows.get(i);
                for (String key : new String[]{"e:" + normEmail(c.email()), "p:" + normPhone(c.phone())}) {
                    if (key.endsWith(":null")) continue;
                    Integer j = owner.putIfAbsent(key, i);
                    if (j != null) parent[find(i)] = find(j);
                }
            }
            Map<Integer, List<String>> groups = new TreeMap<>();
            for (int i = 0; i < n; i++) groups.computeIfAbsent(find(i), k -> new ArrayList<>()).add(rows.get(i).id());
            List<List<String>> out = new ArrayList<>();
            for (List<String> g : groups.values()) { Collections.sort(g); out.add(g); }
            out.sort(Comparator.comparing(g -> g.get(0)));
            return out;
        }
    }
    ```

### 4. Fetch every page from a paginated API

Customer integrations always start here. `fetchPage(cursor)` returns items plus a `nextCursor` (null at the end). Pages can fail transiently. Return all items, **deduplicated by id** because APIs re-send items across pages, with a retry limit per page and a hard cap on the number of pages, so a buggy API can't loop forever.

??? tip "Approach"
    Loop while the cursor isn't null. Retry each page up to `maxRetries` times on a transient error; in production, wait with backoff between tries ([Agentic Coding #2](agentic-coding.md)). Stop if a cursor repeats (the API is looping) or after `maxPages`. Use a `LinkedHashMap` keyed by id so duplicates are dropped and order is kept.

??? success "Java solution · O(total items) time"
    ```java title="PaginatedFetcher.java"
    class PaginatedFetcher {
        record Item(String id, String value) {}
        record Page(List<Item> items, String nextCursor) {}
        static class TransientException extends RuntimeException {
            TransientException(String m) { super(m); }
        }
        interface Api { Page fetchPage(String cursor); }

        static List<Item> fetchAll(Api api, int maxRetries, int maxPages) {
            Map<String, Item> seen = new LinkedHashMap<>();
            Set<String> cursors = new HashSet<>();
            String cursor = "";                                  // "" = first page
            for (int page = 0; cursor != null && page < maxPages; page++) {
                if (!cursors.add(cursor)) break;                 // API is looping
                Page p = null;
                for (int attempt = 0; ; attempt++) {
                    try { p = api.fetchPage(cursor); break; }
                    catch (TransientException e) {
                        if (attempt == maxRetries) throw new IllegalStateException("page failed: " + cursor, e);
                        // production: sleep with exponential backoff + jitter here
                    }
                }
                for (Item it : p.items()) seen.putIfAbsent(it.id(), it);
                cursor = p.nextCursor();
            }
            return new ArrayList<>(seen.values());
        }
    }
    ```

---

## Behavioral questions

FDE behavioral rounds focus on **customer situations**. Prepare a STAR story (Situation, Task, Action, Result) for each, with numbers.

1. Tell me about something you delivered that didn't give the customer the outcome they expected.
2. Tell me about a time you had to tell a customer bad news.
3. Tell me about pushing back on a customer or stakeholder request.
4. A time you had to learn a new domain or codebase very fast.
5. A time you shipped with incomplete information. How did you limit the risk?
6. A time you turned a vague request into a clear plan.
7. A time you had to choose between a quick hack and doing it properly for a customer.
8. Tell me about a production incident you owned.
9. Why FDE and not a pure engineering role? (Talk about loving the customer's problem, not "I like talking to people".)
10. Walk me through an end-to-end AI or agentic system you built: what broke, how you measured it, what you'd change. (Reported at Glean and others, and asked almost everywhere.)

---

## A 2-week FDE prep plan

| Days | Do |
|---|---|
| 1–3 | Decomposition framework. Prompts 1–3 out loud, 30 min each, with a data model written each time. |
| 4–5 | Coding exercises 1–4 above from scratch, 40 minutes each, then compare. Plus 2 practical [design sheet](../sheet/19-design.md) problems. |
| 6–7 | [Agentic Q&A](agentic-engineering.md) sections 4, 7, 8, 9 (RAG, evals, production, security), plus the deep-dive questions above, out loud. |
| 8–9 | Build a mini take-home: a RAG or agent app with an eval script, tracing and a README. Time-box it to 6 hours. |
| 10 | Customer scenarios: have a friend play the customer for 5 of the scenarios above. |
| 11–12 | [Agentic System Design](agentic-system-design.md): 2 designs a day, tied to a specific customer. |
| 13 | Behavioral: write 8 STAR stories with numbers. |
| 14 | Full mock: 1 decomposition + 1 coding + 1 customer scenario, back to back. |

---

!!! quip "Before you go"
    The real FDE superpower: staying calm while the customer says "oh, we also have a second database nobody mentioned".

## Sources

Candidate reports and prep guides from 2025–2026. Treat them as signals, not ground truth.

- [Forward Deployed Engineer interview questions (2026): every round, with real examples](https://dev.to/manduks/forward-deployed-engineer-interview-questions-2026-every-round-with-real-examples-4klc) (DEV Community)
- [Forward Deployed Engineer Interview: The Definitive 2026 Guide](https://www.aced.io/blog/forward-deployed-engineer-interview-the-definitive-2026-guide-fde) (Aced / Exponent)
- [Forward deployed engineer interview questions (2026)](https://www.aicodex.to/articles/forward-deployed-engineer-interview-questions) (AI Codex)
- [FDE Interview Questions (2026)](https://fdeinterviews.com/fde-interview-questions) and [Scale AI FDE](https://fdeinterviews.com/company/scale-ai) (fdeinterviews.com)
- [Palantir Decomposition Interview: Examples and How to Prep](https://fonzi.ai/blog/palantir-decomposition-interview) (Fonzi)
- [The Palantir Decomposition Interview](https://www.scaler.com/blog/palantir-decomposition-interview/) (Scaler)
- [How decomposition is scored](https://www.educative.io/courses/palantir-forward-deployed-engineer-interview/how-decomposition-is-scored) (Educative)
- [OpenAI Forward Deployed Engineer interview guide](https://www.tryexponent.com/guides/openai-forward-deployed-engineer-interview) (Exponent)
- [What forward deployed engineering means](https://openai.com/index/forward-deployed-engineering-means/) (OpenAI)
- [Anthropic Forward Deployed Engineer interview](https://www.tryexponent.com/guides/anthropic-forward-deployed-engineer-interview) (Exponent)
- [Databricks Forward Deployed Engineer guide](https://prepfully.com/interview-guides/databricks-forward-deployed-engineer) (Prepfully)
- [Scale AI Forward Deployed Engineer interview guide](https://www.datainterview.com/blog/scale-ai-forward-deployed-engineer-interview) (DataInterview)
- [Sierra Agent Engineer interview guide](https://vibeengines.com/handbook/fde-interview-sierra) (Vibe Engines)
