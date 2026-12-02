#!/usr/bin/env python3
"""
Protect the built app so the shared HTML is hard to read, copy or modify.

  python build.py       # builds the readable app into ../app/src/main/assets/index.html
  python protect.py     # minifies + mangles that file IN PLACE (what you ship)

Run protect.py after build.py, before committing / building the APK. It mangles only the
app's own code (the <script data-app> blocks) with terser, strips comments and whitespace,
and adds a copyright banner. The public libraries (jsPDF, ZXing), fonts and translation
texts are left untouched.

A web app must hand the browser code it can run, so client-side code can never be truly
encrypted; this just makes the logic a dense, mangled blob that stops casual copying and
"reload-and-edit". The signed APK (compiled) plus the copyright notice are the real
protection. Keep the readable web-src/ source private.

Needs Node and terser:  npm install
"""
import re, subprocess, sys, json, pathlib

TARGET, YEAR = "../app/src/main/assets/index.html", "2026"
BANNER = (f"/*! DENIS Container Loading Inspection — © {YEAR} Maison Denis. "
          "All rights reserved. Proprietary software: no copying, modification, "
          "redistribution or reverse engineering without written permission from Maison Denis. */")
NODE = r"""
const {minify}=require('terser');const fs=require('fs');
(async()=>{const blocks=JSON.parse(fs.readFileSync(0,'utf8'));const out=[];
for(const code of blocks){const r=await minify(code,{compress:{passes:2},mangle:{toplevel:false},format:{comments:false}});
if(r.error){console.error(String(r.error));process.exit(1);}out.push(r.code);}
process.stdout.write(JSON.stringify(out));})();
"""


def main():
    html = pathlib.Path(TARGET).read_text()
    if "<script data-app>" not in html:
        sys.exit("Already protected or not built. Run build.py first (it writes the readable app).")
    blocks = list(re.finditer(r'<script data-app>(.*?)</script>', html, re.S))
    r = subprocess.run(["node", "-e", NODE], input=json.dumps([m.group(1) for m in blocks]),
                       capture_output=True, text=True)
    if r.returncode != 0:
        sys.exit("Minification failed (is terser installed? run npm install):\n" + r.stderr[-1500:])
    mins = json.loads(r.stdout)
    out, last = [], 0
    for m, code in zip(blocks, mins):
        out.append(html[last:m.start()]); out.append("<script>" + code + "</script>"); last = m.end()
    out.append(html[last:])
    result = "".join(out)
    result = result.replace("<head>", "<head>\n<!-- © " + YEAR + " Maison Denis. Proprietary. -->", 1)
    result = result.replace("<script>", "<script>" + BANNER, 1)
    pathlib.Path(TARGET).write_text(result)
    print(f"Protected {len(mins)} block(s) in {TARGET} ({len(result)/1_048_576:.2f} MB).")


if __name__ == "__main__":
    main()
