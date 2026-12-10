#!/usr/bin/env python3
"""Gera um mapa HTML interativo do histórico Git local, sem dependências."""
import argparse
import html
import json
from pathlib import Path
import subprocess
import sys

COLORS = ["#c4a2ff", "#65d8ef", "#f4aace", "#83d8ab", "#ffca79", "#8da8ff", "#fa9287", "#b9e17c"]

def git(*args):
    return subprocess.check_output(["git", *args], text=True, encoding="utf-8", errors="replace").strip("\r\n")

def history():
    raw = git("log", "--all", "--topo-order", "--date=short", "--format=%H%x1f%P%x1f%aN%x1f%ad%x1f%s%x1f%D%x1e")
    commits = []
    for record in raw.split("\x1e"):
        if not record.strip():
            continue
        sha, parents, author, date, subject, refs = record.lstrip("\n").split("\x1f", 5)
        commits.append(dict(sha=sha, parents=parents.split(), author=author, date=date, subject=subject, refs=refs.strip()))
    return commits

def layout(commits):
    # Track the parent SHA awaited by each active lane. Git's topological
    # ordering ensures parents always occur below their children.
    active = []
    paths = []
    nodes = []
    max_lanes = 1
    gap, row_height = 21, 44
    x = lambda i: 18 + i * gap
    for i, c in enumerate(commits):
        sha = c["sha"]
        if sha not in active:
            active.append(sha)
        before = active[:]
        index = before.index(sha)
        remaining = before[:index] + before[index+1:]
        for j, parent in enumerate(c["parents"]):
            if parent not in remaining:
                remaining.insert(min(index+j, len(remaining)), parent)
        after = remaining
        y = i * row_height + row_height / 2
        nodes.append((x(index), y, COLORS[index % len(COLORS)], len(c["parents"]) > 1))
        def edge(a, b, color):
            paths.append(f'<path d="M{a} {y} C{a} {y+22} {b} {y+22} {b} {y+44}" stroke="{color}" stroke-width="2" fill="none"/>')
        if i < len(commits)-1:
            for k, other in enumerate(before):
                if other != sha and other in after:
                    edge(x(k), x(after.index(other)), COLORS[k % len(COLORS)])
            for p in c["parents"]:
                if p in after:
                    edge(x(index), x(after.index(p)), COLORS[after.index(p) % len(COLORS)])
        max_lanes = max(max_lanes, len(before), len(after))
        active = after
    for nx, ny, color, merge in nodes:
        if merge:
            paths.append(f'<rect x="{nx-5}" y="{ny-5}" width="10" height="10" rx="1" fill="{color}" stroke="#12101c" stroke-width="2" transform="rotate(45 {nx} {ny})"/>')
        else:
            paths.append(f'<circle cx="{nx}" cy="{ny}" r="5" fill="{color}" stroke="#12101c" stroke-width="2"/>')
    return max_lanes*gap+25, "".join(paths)

def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("-o", "--output", default="mapa-git.html", help="Arquivo HTML de saída")
    args = parser.parse_args()
    try:
        root = Path(git("rev-parse", "--show-toplevel"))
        commits = history()
        refs = git("for-each-ref", "--format=%(refname:short)", "refs/heads", "refs/remotes").splitlines()
    except subprocess.CalledProcessError:
        sys.exit("Execute dentro de um repositório Git com pelo menos um commit.")
    width, svg = layout(commits)
    data = json.dumps(commits, ensure_ascii=False).replace("<", "\\u003c")
    branch_count = len([r for r in refs if not r.endswith("/HEAD")])
    authors = len({c["author"] for c in commits})
    merges = sum(len(c["parents"]) > 1 for c in commits)
    esc = html.escape
    rows = []
    for i,c in enumerate(commits):
        refs_html = "".join(f'<span class="ref">{esc(ref)}</span>' for ref in c["refs"].split(", ") if ref)
        rows.append(f'<button class="commit" data-i="{i}"><span class="message">{esc(c["subject"])} {refs_html}</span><span class="author">{esc(c["author"])}</span><span class="date">{esc(c["date"])}</span><code>{c["sha"][:8]}</code></button>')
    template = """<!doctype html>
<html lang="pt-BR"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>Mapa Git · __PROJECT__</title>
<style>
*{box-sizing:border-box}body{margin:0;background:#12101c;color:#eee9f7;font:14px system-ui,sans-serif}main{max-width:1420px;margin:auto;padding:28px}h1{font-size:28px;margin:0 0 8px}p{color:#a9a1b8;margin:0 0 20px}.stats{display:grid;grid-template-columns:repeat(4,1fr);gap:12px;margin:24px 0}.stat{background:#1c1729;border:1px solid #352c48;border-radius:12px;padding:16px}.stat b{display:block;font-size:26px;color:#d8c1ff}.stat span{color:#b9aec9}label{display:block;color:#c4b5d8;margin-bottom:7px}input{width:100%;max-width:620px;border:1px solid #57456f;border-radius:9px;padding:12px;background:#1c1729;color:inherit;font:inherit;outline-color:#bd9afa}.toolbar{display:flex;gap:16px;align-items:end;flex-wrap:wrap;margin-bottom:16px}.toolbar div:first-child{flex:1;min-width:240px}.count{color:#b9aec9}.details{border:1px solid #352c48;background:#1c1729;border-radius:12px;padding:16px;margin-bottom:16px;overflow-wrap:anywhere;min-height:72px}.details strong{display:block;margin-bottom:8px}.details code{font-size:12px;color:#d8c1ff}.viewport{overflow:auto;border:1px solid #352c48;border-radius:12px;background:#171321}.history{position:relative;min-width:__MINWIDTH__px}.heading,.commit{display:grid;grid-template-columns:minmax(280px,1fr) 150px 98px 90px;align-items:center;gap:12px;text-align:left}.heading{height:40px;background:#231c32;color:#b9aec9;padding:0 15px 0 __PAD__px;font-size:12px}.commit{height:44px;width:100%;padding:0 15px 0 __PAD__px;background:none;color:inherit;border:0;border-bottom:1px solid #272033;font:inherit;cursor:pointer}.commit:hover,.commit.selected{background:#322445}.commit.dim{opacity:.22}.commit:focus-visible{outline:2px solid #c4a2ff;outline-offset:-2px}.message,.author{white-space:nowrap;overflow:hidden;text-overflow:ellipsis}.author,.date,code{color:#b8afcb;font-size:12px}.ref{display:inline-block;background:#3d2e52;color:#d8c1ff;padding:3px 7px;border-radius:5px;margin-left:6px;font-size:11px}.graph{position:absolute;top:40px;left:0;pointer-events:none}.legend{display:flex;gap:18px;flex-wrap:wrap;color:#aba0be;font-size:12px;margin:12px 0}.legend b{color:#c4a2ff}.footer{margin:16px 0;color:#9b90ad;font-size:12px}@media(max-width:650px){main{padding:14px}.stats{grid-template-columns:repeat(2,1fr)}h1{font-size:23px}}
</style>
<main><h1>Mapa Git · __PROJECT__</h1><p>Histórico local · commits, ramificações e merges</p>
<div class="stats"><div class="stat"><b>__COMMITS__</b><span>Commits</span></div><div class="stat"><b>__BRANCHES__</b><span>Refs de branches</span></div><div class="stat"><b>__MERGES__</b><span>Merge commits</span></div><div class="stat"><b>__AUTHORS__</b><span>Autores</span></div></div>
<div class="toolbar"><div><label for="search">Buscar no histórico</label><input id="search" placeholder="SHA, mensagem, autor ou branch..."></div><span class="count" id="count">__COMMITS__ commits</span></div>
<div class="details" id="details">Selecione um commit para visualizar seus detalhes e seus pais.</div>
<div class="legend"><span><b>●</b> Commit comum</span><span><b>◆</b> Merge commit</span><span>Linhas coloridas: conexões entre commits</span></div>
<div class="viewport"><div class="history"><div class="heading"><span>Mensagem e referências</span><span>Autor</span><span>Data</span><span>SHA</span></div><svg class="graph" width="__WIDTH__" height="__HEIGHT__" aria-hidden="true">__SVG__</svg>__ROWS__</div></div>
<div class="footer">Dados obtidos por git log --all. Branches removidas e commits não alcançáveis por referências podem não aparecer. Nenhum dado é enviado à internet.</div></main>
<script type="application/json" id="data">__DATA__</script>
<script>
const data=JSON.parse(document.getElementById('data').textContent);
const rows=[...document.querySelectorAll('.commit')];
const detail=document.getElementById('details');
const search=document.getElementById('search');
function show(i){const c=data[i];rows.forEach((r,j)=>r.classList.toggle('selected',i===j));detail.replaceChildren();let title=document.createElement('strong');title.textContent=c.subject;detail.append(title);for(const [k,v] of [['SHA',c.sha],['Autor',c.author],['Data',c.date],['Pais',c.parents.join(', ')||'commit inicial'],['Refs',c.refs||'—']]){const line=document.createElement('div');line.textContent=k+': '+v;detail.append(line)}}
rows.forEach((r,i)=>r.addEventListener('click',()=>show(i)));
search.addEventListener('input',()=>{const q=search.value.trim().toLowerCase();let n=0;rows.forEach((r,i)=>{const c=data[i];const yes=[c.sha,c.subject,c.author,c.refs,c.date].join(' ').toLowerCase().includes(q);r.classList.toggle('dim',!yes);if(yes)n++});document.getElementById('count').textContent=n+' / '+data.length+' commits'}); 
</script></html>"""
    replacements={"PROJECT":esc(root.name),"COMMITS":str(len(commits)),"BRANCHES":str(branch_count),"MERGES":str(merges),"AUTHORS":str(authors),"WIDTH":str(width),"HEIGHT":str(len(commits)*44),"MINWIDTH":str(width+650),"PAD":str(width+10),"DATA":data,"SVG":svg,"ROWS":"".join(rows)}
    import re
    output=Path(args.output).resolve()
    output.write_text(re.sub(r"__([A-Z]+)__",lambda m:replacements[m.group(1)],template),encoding="utf-8")
    print(f"Mapa criado: {output} ({len(commits)} commits, {merges} merges)")

if __name__=="__main__":
    main()
