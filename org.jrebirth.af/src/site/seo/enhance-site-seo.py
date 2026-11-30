#!/usr/bin/env python3
"""
Post-process Maven site HTML for SEO: titles, meta description, canonical, Open Graph,
Twitter cards, sitemap.xml, and homepage JSON-LD. Intended to run in Maven post-site.
"""
from __future__ import annotations

import json
import re
import sys
from html import escape
from pathlib import Path
from urllib.parse import quote


MARKER = "<!-- jr-seo:enhanced -->"


def load_config(path: Path) -> dict:
    with path.open(encoding="utf-8") as f:
        return json.load(f)


def re_first(pattern: str, text: str) -> str | None:
    m = re.search(pattern, text, re.DOTALL | re.IGNORECASE)
    return m.group(1).strip() if m else None


def extract_page_hints(html: str) -> tuple[str | None, str | None]:
    title = re_first(r'id="catcherTitle"[^>]*>([^<]+)<', html)
    if not title:
        title = re_first(r"<h1[^>]*>([^<]+)</h1>", html)
    if not title:
        title = re_first(r"<h2[^>]*>([^<]+)</h2>", html)
    desc = re_first(r'id="catcherContent"[^>]*>([^<]+)<', html)
    if not desc:
        desc = re_first(r'<meta name="description" content="([^"]*)"', html)
    if title:
        title = re.sub(r"\s+", " ", title)
    if desc:
        desc = re.sub(r"\s+", " ", desc)
    return title, desc


def canonical_url(base: str, rel_path: str) -> str:
    rel = rel_path.replace("\\", "/")
    if rel == "index.html":
        return base.rstrip("/") + "/"
    return base.rstrip("/") + "/" + quote(rel, safe="/")


def should_exclude(rel_path: str, patterns: list[str]) -> bool:
    lower = rel_path.lower()
    return any(p.lower() in lower for p in patterns)


def strip_old_jr_seo(html: str) -> str:
    html = re.sub(r"\s*<!-- jr-seo:enhanced -->[\s\S]*?(?=\s*</head>)", "", html, flags=re.IGNORECASE)
    html = re.sub(r"<title>[^<]*</title>\s*", "", html, count=1)
    for name in ("description", "robots"):
        html = re.sub(
            rf'<meta name="{name}" content="[^"]*"\s*/?>\s*',
            "",
            html,
            flags=re.IGNORECASE,
        )
    for prop in (
        "og:title",
        "og:description",
        "og:url",
        "og:type",
        "og:site_name",
        "og:image",
        "twitter:card",
        "twitter:title",
        "twitter:description",
        "twitter:image",
    ):
        html = re.sub(
            rf'<meta property="{prop}" content="[^"]*"\s*/?>\s*',
            "",
            html,
            flags=re.IGNORECASE,
        )
        html = re.sub(
            rf'<meta name="{prop}" content="[^"]*"\s*/?>\s*',
            "",
            html,
            flags=re.IGNORECASE,
        )
    html = re.sub(r'<link rel="canonical" href="[^"]*"\s*/?>\s*', "", html, flags=re.IGNORECASE)
    html = re.sub(
        r'<script type="application/ld\+json">.*?</script>\s*',
        "",
        html,
        flags=re.DOTALL,
    )
    return html


def build_seo_block(
    title: str,
    description: str,
    canonical: str,
    og_image: str,
    twitter_card: str,
    json_ld: str | None,
    robots: str | None = None,
) -> str:
    t = escape(title, quote=True)
    d = escape(description, quote=True)
    c = escape(canonical, quote=True)
    img = escape(og_image, quote=True)
    lines = [
        MARKER,
        f"<title>{title}</title>",
        f'<meta name="description" content="{d}" />',
    ]
    if robots:
        lines.append(f'<meta name="robots" content="{escape(robots, quote=True)}" />')
    lines.extend(
        [
        f'<link rel="canonical" href="{c}" />',
        f'<meta property="og:title" content="{t}" />',
        f'<meta property="og:description" content="{d}" />',
        f'<meta property="og:url" content="{c}" />',
        f'<meta property="og:type" content="website" />',
        f'<meta property="og:site_name" content="JRebirth" />',
        f'<meta property="og:image" content="{img}" />',
        f'<meta name="twitter:card" content="{escape(twitter_card, quote=True)}" />',
        f'<meta name="twitter:title" content="{t}" />',
        f'<meta name="twitter:description" content="{d}" />',
        f'<meta name="twitter:image" content="{img}" />',
        ]
    )
    if json_ld:
        lines.append(f'<script type="application/ld+json">{json_ld}</script>')
    return "\n    ".join(lines) + "\n    "


def homepage_json_ld(canonical: str, description: str) -> str:
    payload = {
        "@context": "https://schema.org",
        "@graph": [
            {
                "@type": "WebSite",
                "@id": canonical.rstrip("/") + "/#website",
                "url": canonical,
                "name": "JRebirth",
                "description": description,
                "inLanguage": "en",
            },
            {
                "@type": "SoftwareApplication",
                "@id": canonical.rstrip("/") + "/#software",
                "name": "JRebirth Application Framework",
                "applicationCategory": "DeveloperApplication",
                "operatingSystem": "Windows, macOS, Linux",
                "description": description,
                "url": canonical,
                "downloadUrl": "https://central.sonatype.com/artifact/org.jrebirth.af/core",
                "license": "https://www.apache.org/licenses/LICENSE-2.0",
                "programmingLanguage": "Java",
                "offers": {"@type": "Offer", "price": "0", "priceCurrency": "USD"},
            },
            {
                "@type": "Organization",
                "@id": canonical.rstrip("/") + "/#organization",
                "name": "JRebirth",
                "url": "https://www.jrebirth.org/",
                "sameAs": ["https://github.com/JRebirth/JRebirth"],
            },
        ],
    }
    return json.dumps(payload, ensure_ascii=False, separators=(",", ":"))


def resolve_title(current: str | None, hints: str | None, override: str | None, site_name: str) -> str:
    if override:
        return override
    if current and current.strip() not in ("JRebirth", "JRebirth Application Framework"):
        if "–" in current or "—" in current or "JRebirth" in current:
            return current.strip()
    if hints:
        clean = hints.strip()
        if site_name.lower() in clean.lower():
            return clean
        return f"{clean} – {site_name}"
    return site_name


def enhance_html(rel_path: str, html: str, cfg: dict) -> str:
    overrides = cfg.get("overrides", {})
    rel_key = rel_path.replace("\\", "/")
    override = overrides.get(rel_key, {})

    current_title = re_first(r"<title>([^<]*)</title>", html)
    hint_title, hint_desc = extract_page_hints(html)

    title = resolve_title(
        current_title,
        hint_title,
        override.get("title"),
        cfg.get("siteName", "JRebirth"),
    )
    description = (
        override.get("description")
        or hint_desc
        or cfg.get("defaultDescription", "")
    )

    canonical = canonical_url(cfg["canonicalBase"], rel_key)
    og_image = cfg.get("defaultOgImage", "")
    twitter_card = cfg.get("twitterCard", "summary_large_image")

    json_ld = None
    if rel_key == "index.html":
        json_ld = homepage_json_ld(canonical, description)

    robots = "noindex, follow" if should_exclude(rel_key, cfg.get("sitemapExcludePatterns", [])) else None

    html = strip_old_jr_seo(html)
    block = build_seo_block(title, description, canonical, og_image, twitter_card, json_ld, robots)

    anchor = re.search(
        r'(<meta name="viewport"[^>]*/>)',
        html,
        re.IGNORECASE,
    )
    if anchor:
        insert_at = anchor.end()
        return html[:insert_at] + "\n    " + block + html[insert_at:]
    if re.search(r"</head>", html, re.IGNORECASE):
        return re.sub(r"</head>", block + "</head>", html, count=1, flags=re.IGNORECASE)
    return html


def write_sitemap(site_dir: Path, cfg: dict) -> None:
    base = cfg["canonicalBase"].rstrip("/")
    exclude = cfg.get("sitemapExcludePatterns", [])
    urls: list[str] = []
    for path in sorted(site_dir.rglob("*.html")):
        rel = path.relative_to(site_dir).as_posix()
        if should_exclude(rel, exclude):
            continue
        urls.append(canonical_url(base, rel))

    lines = [
        '<?xml version="1.0" encoding="UTF-8"?>',
        '<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9">',
    ]
    for loc in urls:
        lines.append("  <url>")
        lines.append(f"    <loc>{escape(loc, quote=True)}</loc>")
        lines.append("  </url>")
    lines.append("</urlset>")
    (site_dir / "sitemap.xml").write_text("\n".join(lines) + "\n", encoding="utf-8")


def main() -> int:
    if len(sys.argv) != 3:
        print("Usage: enhance-site-seo.py <site-directory> <site-seo.json>", file=sys.stderr)
        return 2
    site_dir = Path(sys.argv[1]).resolve()
    config_path = Path(sys.argv[2]).resolve()
    if not site_dir.is_dir():
        print(f"Site directory not found: {site_dir}", file=sys.stderr)
        return 1
    cfg = load_config(config_path)
    count = 0
    for path in site_dir.rglob("*.html"):
        rel = path.relative_to(site_dir).as_posix()
        original = path.read_text(encoding="utf-8", errors="replace")
        updated = enhance_html(rel, original, cfg)
        if updated != original:
            path.write_text(updated, encoding="utf-8")
            count += 1
    write_sitemap(site_dir, cfg)
    write_llms_txt(site_dir, cfg)
    print(f"Enhanced {count} HTML file(s); wrote sitemap.xml and llms.txt ({site_dir})")
    return 0


def write_llms_txt(site_dir: Path, cfg: dict) -> None:
    base = cfg["canonicalBase"].rstrip("/")
    lines = [
        "# JRebirth",
        "> Open-source JavaFX application framework (wB-CSMvc, Waves, Commands, Services).",
        "",
        "## Start here",
        f"- Home: {base}/",
        f"- Architecture: {base}/doc/Overview.html",
        f"- Install: {base}/doc/Installation.html",
        f"- Tutorial: {base}/doc/Archetype.html",
        f"- AI kit: {base}/doc/AI-Kit.html",
        f"- Apps & demos: {base}/apps/index.html",
        f"- FAQ: {base}/faq.html",
        "",
        "## More",
        f"- Documentation TOC: {base}/doc/Toc.html",
        f"- GitHub: https://github.com/JRebirth/JRebirth",
        f"- Maven Central: https://central.sonatype.com/artifact/org.jrebirth.af/core",
        "",
    ]
    (site_dir / "llms.txt").write_text("\n".join(lines), encoding="utf-8")


if __name__ == "__main__":
    raise SystemExit(main())