// Progress tracking for the DSA Sheet. State lives in this browser's
// localStorage only: nothing is sent anywhere.
(function () {
  const KEY = "dsa-sheet-progress-v1";
  const load = () => { try { return JSON.parse(localStorage.getItem(KEY)) || {}; } catch (e) { return {}; } };
  const save = (s) => localStorage.setItem(KEY, JSON.stringify(s));

  function wire() {
    const state = load();
    document.querySelectorAll("input.sheet-done[data-id]").forEach((box) => {
      box.disabled = false;
      box.checked = !!state[box.dataset.id];
      box.onchange = () => {
        const s = load();
        if (box.checked) s[box.dataset.id] = new Date().toISOString().slice(0, 10);
        else delete s[box.dataset.id];
        save(s);
        render();
      };
    });
    render();
  }

  function render() {
    const state = load();
    const done = (prefix) => Object.keys(state).filter((k) => k.startsWith(prefix + ":")).length;
    document.querySelectorAll("[data-sheet-progress]").forEach((el) => {
      const prefix = el.dataset.sheetProgress, total = +el.dataset.total;
      const n = prefix === "*" ? Object.keys(state).length : done(prefix);
      const pct = total ? Math.round((100 * n) / total) : 0;
      el.innerHTML = `<span class="sheet-bar"><span style="width:${pct}%"></span></span> ${n} / ${total}`;
    });
    document.querySelectorAll("[data-sheet-ref]").forEach((el) => {
      el.textContent = state[el.dataset.sheetRef] ? "✅" : "·";
      el.title = state[el.dataset.sheetRef] ? "Done on " + state[el.dataset.sheetRef] : "Not done yet";
    });
    const page = document.querySelector("[data-sheet-page]");
    if (page) {
      const boxes = document.querySelectorAll("input.sheet-done[data-id]");
      const n = [...boxes].filter((b) => b.checked).length;
      page.textContent = `${n} / ${boxes.length} done on this page`;
    }
  }

  window.sheetReset = function () {
    if (confirm("Clear all sheet progress saved in this browser?")) { save({}); wire(); }
  };

  if (window.document$) window.document$.subscribe(wire);
  else document.addEventListener("DOMContentLoaded", wire);
})();
