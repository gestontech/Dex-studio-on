"""Deplace les gros assets du module de base vers le pack 'dexassets' (install-time)."""
import shutil, sys, zipfile

src, dst = sys.argv[1], sys.argv[2]
with zipfile.ZipFile(src) as a, zipfile.ZipFile(dst, "w", allowZip64=True) as b:
    names = a.namelist()
    if "dexassets/manifest/AndroidManifest.xml" not in names:
        sys.exit("Le pack dexassets est absent de l'AAB")
    size = {"base": 0, "dexassets": 0}
    for info in a.infolist():
        name = info.filename
        # anciennes signatures (le fichier sera re-signe) et index d'assets facultatifs
        if name.startswith("META-INF/") and name.upper().endswith((".SF", ".RSA", ".EC", "MANIFEST.MF")):
            continue
        if name in ("base/assets.pb", "dexassets/assets.pb"):
            continue
        if name == "dexassets/assets/dexassets.keep":
            continue
        if name.startswith("base/assets/") and info.file_size > 1_000_000:
            name = "dexassets/" + name[len("base/"):]
        out = zipfile.ZipInfo(name, info.date_time)
        out.compress_type = info.compress_type
        out.file_size = info.file_size
        with a.open(info) as r, b.open(out, "w") as w:
            shutil.copyfileobj(r, w, 1 << 20)
        top = name.split("/")[0]
        if top in size:
            size[top] += info.compress_size
for k, v in size.items():
    print(f"{k}: {v / 1048576:.0f} Mo compresses")
if size["base"] > 500 * 1048576:
    sys.exit("Le module de base depasse encore 500 Mo")
if size["dexassets"] > 1536 * 1048576:
    sys.exit("Le pack depasse 1,5 Go")
