#!/usr/bin/env bash
# Abre el mundo del servidor en el cliente. TestHook llena el inventario con /give y recorre: inventario, libro de recetas,
# cofre y creativo; tras cada línea INVTEST se saca una captura. Al final se revisan los números de cada etapa.
set -u
mkdir -p run/saves shots
rm -rf run/saves/smoke && cp -r run/world run/saves/smoke
pip install -q nbtlib >/dev/null 2>&1; python3 .github/smoke/allow_commands.py run/saves/smoke
cp .github/smoke/options.txt run/options.txt
Xvfb :99 -screen 0 1280x720x24 >/dev/null 2>&1 &
export DISPLAY=:99 LIBGL_ALWAYS_SOFTWARE=1
./gradlew runClient -PquickPlay=smoke -PinventarioTest --no-daemon > client.log 2>&1 &
pid=$!

# Espera la línea INVTEST <marca> y saca la captura <nombre>. Devuelve 1 si el cliente murió o no llegó.
shot() {
  for i in $(seq 1 150); do
    if grep -q "INVTEST $1" client.log; then sleep 1; import -window root "shots/$2.png" || echo "import falló"; return 0; fi
    if ! kill -0 $pid 2>/dev/null; then return 1; fi
    sleep 2
  done
  return 1
}
ok=1
shot extra_ocupadas inventario && shot recetas recetas && shot cofre cofre && shot creativo creativo || ok=0
for i in $(seq 1 15); do grep -q "INVTEST fin" client.log && break; sleep 2; done
pkill -f runClient || true; kill $pid 2>/dev/null || true; sleep 5; pkill -f java || true
grep -E "INVTEST" client.log
grep -nE "Exception|ERROR|Mixin" client.log | grep -viE "realms|telemetry|narrator|openal|sound|Couldn't connect" | head -60
if [ $ok != 1 ]; then echo "El cliente no completó la prueba"; tail -80 client.log; fi

val() { grep "INVTEST $1" client.log | tail -1 | sed -E "s/.* $2=([a-z0-9]+).*/\1/"; }
check() { if [ "$2" = "$3" ] || { [ "${4:-}" = ge ] && [ "$2" -ge "$3" ] 2>/dev/null; }; then echo "[OK ] $1 ($2)"; else echo "[FALLO] $1: $2, se esperaba $3"; ok=0; fi; }
cols=$(val columnas columnas); rows=$(val columnas filas); total=$((2 * ${cols:-0} * ${rows:-0}))
check "celdas extra con objetos" "$(val extra_ocupadas extra_ocupadas)" 1 ge
check "libro de recetas abierto" "$(val recetas libro)" true
check "con el libro solo se ve la columna derecha" "$(val recetas visibles)" $((total / 2))
check "celdas extra en el cofre" "$(val cofre extra)" $total
check "mismas ranuras en servidor y cliente" "$(val servidor slots)" "$(val cofre slots)"
check "objetos de las celdas extra sincronizados en el cofre" "$(val cofre ocupadas)" 1 ge
check "mayús+clic de celda extra al cofre" "$(val cofre en_cofre)" 1 ge
check "celdas extra en creativo" "$(val creativo extra)" $total
check "celdas visibles en creativo" "$(val creativo visibles)" $total

for f in shots/*.png; do convert "$f" -resize 900x -quality 70 "/tmp/$(basename "$f" .png).jpg"; echo "IMG $(basename "$f" .png) $(base64 -w0 "/tmp/$(basename "$f" .png).jpg")"; done
[ $ok = 1 ] || exit 1
