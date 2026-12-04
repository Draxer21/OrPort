#!/usr/bin/env bash
# Abre el mundo del servidor en el cliente; TestHook llena el inventario con /give, lo abre y escribe INVTEST en el registro.
set -u
mkdir -p run/saves shots
rm -rf run/saves/smoke && cp -r run/world run/saves/smoke
pip install -q nbtlib >/dev/null 2>&1; python3 .github/smoke/allow_commands.py run/saves/smoke
cp .github/smoke/options.txt run/options.txt
Xvfb :99 -screen 0 1280x720x24 >/dev/null 2>&1 &
export DISPLAY=:99 LIBGL_ALWAYS_SOFTWARE=1
./gradlew runClient -PquickPlay=smoke -PinventarioTest --no-daemon > client.log 2>&1 &
pid=$!
done_=0
for i in $(seq 1 120); do
  if grep -q "INVTEST extra_ocupadas" client.log; then done_=1; break; fi
  if ! kill -0 $pid 2>/dev/null; then break; fi
  sleep 5
done
sleep 3
import -window root shots/inventario.png || echo "import falló"; ls -la shots
pkill -f runClient || true; kill $pid 2>/dev/null || true; sleep 5; pkill -f java || true
grep -E "INVTEST" client.log
grep -nE "Exception|ERROR" client.log | grep -viE "realms|telemetry|narrator|openal|sound|Couldn't connect" | head -40
if [ $done_ != 1 ]; then echo "El cliente no completó la prueba"; tail -60 client.log; exit 1; fi
line=$(grep "INVTEST extra_ocupadas" client.log | tail -1)
filled=$(echo "$line" | sed -E 's/.*extra_ocupadas=([0-9]+).*/\1/')
if [ "$filled" -lt 1 ]; then echo "[FALLO] ninguna celda extra recibió objetos"; exit 1; fi
echo "[OK ] $filled celdas extra con objetos"
[ -e shots/inventario.png ] && convert shots/inventario.png -crop 900x420+190+150 shots/detalle.png
for f in shots/*.png; do convert "$f" -resize 800x -quality 70 "/tmp/$(basename "$f" .png).jpg"; echo "IMG $(basename "$f" .png) $(base64 -w0 "/tmp/$(basename "$f" .png).jpg")"; done
