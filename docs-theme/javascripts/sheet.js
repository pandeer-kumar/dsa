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
    wireBank();
  }

  // Company bank: filter rows by company and optionally hide solved ones.
  function wireBank() {
    const bar = document.querySelector(".bank-filter");
    if (!bar) return;
    const buttons = [...bar.querySelectorAll("button[data-co]")];
    const hideDone = bar.querySelector(".bank-hide-done");
    const fromHash = () => {
      const h = decodeURIComponent(location.hash.slice(1));
      return buttons.some((b) => b.dataset.co === h) ? h : "";
    };
    let co = fromHash();
    const apply = () => {
      const state = load();
      let shown = 0, total = 0;
      buttons.forEach((b) => b.classList.toggle("on", b.dataset.co === co));
      document.querySelectorAll(".bank-tier").forEach((tier) => {
        let tierShown = 0;
        tier.querySelectorAll("tbody tr").forEach((tr) => {
          total++;
          const ref = tr.querySelector("[data-sheet-ref]");
          const ok = (!co || tr.querySelector(`.co[data-co="${co}"]`)) &&
                     !(hideDone.checked && ref && state[ref.dataset.sheetRef]);
          tr.hidden = !ok;
          if (ok) { tierShown++; shown++; }
        });
        tier.hidden = tierShown === 0;
      });
      const done = [...document.querySelectorAll(".bank-tier tbody tr")].filter((tr) => {
        const ref = tr.querySelector("[data-sheet-ref]");
        return ref && state[ref.dataset.sheetRef] && (!co || tr.querySelector(`.co[data-co="${co}"]`));
      }).length;
      const of = co ? buttons.find((b) => b.dataset.co === co).textContent.replace(/ \(\d+\)$/, "") : "all companies";
      bar.querySelector(".bank-count").textContent = `Showing ${shown} of ${total} · ${done} done for ${of}`;
    };
    buttons.forEach((b) => b.onclick = () => {
      co = b.dataset.co;
      history.replaceState(null, "", co ? "#" + co : location.pathname + location.search);
      apply();
    });
    hideDone.onchange = apply;
    window.onhashchange = () => { if (document.querySelector(".bank-filter")) { co = fromHash(); apply(); } };
    apply();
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
