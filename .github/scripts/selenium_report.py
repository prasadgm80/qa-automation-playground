"""Helpers for the Selenium CI workflows.

  summarize <browser> <testng-results.xml> <qase-url> <out-dir>
      Writes summary-<browser>.txt (step summary) and results-<browser>.json.
  mail <reports-dir> <out.html> <workflow> <overall-result> <run-url>
      Builds the HTML email body: summary table plus per-test details.
"""
import glob
import html
import json
import os
import sys
import xml.etree.ElementTree as ET


def summarize(browser, xml_path, qase_url, out_dir):
    os.makedirs(out_dir, exist_ok=True)
    data = {"browser": browser, "total": 0, "passed": 0, "failed": 0, "skipped": 0,
            "qase": qase_url, "tests": []}
    if os.path.isfile(xml_path):
        root = ET.parse(xml_path).getroot()
        for key in ("total", "passed", "failed", "skipped"):
            data[key] = int(root.get(key, 0))
        for m in root.iter("test-method"):
            if m.get("is-config") == "true":
                continue
            data["tests"].append({"name": m.get("name"), "status": m.get("status"),
                                  "ms": int(m.get("duration-ms", 0))})
    with open(os.path.join(out_dir, f"results-{browser}.json"), "w") as f:
        json.dump(data, f)
    lines = [f"Browser: {browser}",
             f"Total: {data['total']}  Passed: {data['passed']}  "
             f"Failed: {data['failed']}  Skipped: {data['skipped']}",
             f"Qase run: {qase_url or 'n/a'}"]
    with open(os.path.join(out_dir, f"summary-{browser}.txt"), "w") as f:
        f.write("\n".join(lines) + "\n")
    print("\n".join(lines))


COLORS = {"PASS": "#2e7d32", "FAIL": "#c62828", "SKIP": "#ef6c00"}
TH = "padding:6px 10px;background:#37474f;color:#fff;text-align:left;border:1px solid #ccc"
TD = "padding:6px 10px;border:1px solid #ccc"


def head_row(cols):
    return "<tr>" + "".join(f"<th style='{TH}'>{c}</th>" for c in cols) + "</tr>"


def mail(reports_dir, out_path, workflow, overall, run_url):
    results = []
    for p in sorted(glob.glob(os.path.join(reports_dir, "summary-*", "results-*.json"))):
        with open(p) as f:
            results.append(json.load(f))
    e = html.escape
    color = "#2e7d32" if overall == "success" else "#c62828"
    h = ["<div style='font-family:Arial,sans-serif;font-size:14px'>",
         f"<h2>{e(workflow)}</h2>",
         f"<p>Overall result: <b style='color:{color}'>{e(overall.upper())}</b><br>"
         f"<a href='{e(run_url)}'>View workflow run</a></p>"]
    if results:
        h.append("<h3>Summary</h3><table style='border-collapse:collapse'>"
                 + head_row(("Browser", "Total", "Passed", "Failed", "Skipped", "Qase run")))
        for r in results:
            qase = f"<a href='{e(r['qase'])}'>Open</a>" if r.get("qase") else "n/a"
            fail_style = f"{TD};color:#c62828;font-weight:bold" if r["failed"] else TD
            h.append(f"<tr><td style='{TD}'>{e(r['browser'])}</td><td style='{TD}'>{r['total']}</td>"
                     f"<td style='{TD};color:#2e7d32'>{r['passed']}</td>"
                     f"<td style='{fail_style}'>{r['failed']}</td>"
                     f"<td style='{TD}'>{r['skipped']}</td><td style='{TD}'>{qase}</td></tr>")
        h.append("</table>")
        for r in results:
            if not r["tests"]:
                continue
            h.append(f"<h3>Test details - {e(r['browser'])}</h3>"
                     "<table style='border-collapse:collapse'>"
                     + head_row(("Test", "Status", "Duration (s)")))
            for t in r["tests"]:
                c = COLORS.get(t["status"], "#000")
                h.append(f"<tr><td style='{TD}'>{e(t['name'] or '')}</td>"
                         f"<td style='{TD};color:{c};font-weight:bold'>{e(t['status'] or '')}</td>"
                         f"<td style='{TD}'>{t['ms'] / 1000:.1f}</td></tr>")
            h.append("</table>")
    else:
        h.append("<p>No test results were produced.</p>")
    h.append("<p>Extent report(s) are attached as HTML files.</p></div>")
    with open(out_path, "w") as f:
        f.write("\n".join(h))


if __name__ == "__main__":
    {"summarize": summarize, "mail": mail}[sys.argv[1]](*sys.argv[2:])
