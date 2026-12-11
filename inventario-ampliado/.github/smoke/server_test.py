"""Arranca el servidor, comprueba la configuración del mod y lo detiene. Deja run/world para la prueba del cliente."""
import os, socket, struct, sys, time

def rcon(cmd):
    s = socket.create_connection(("127.0.0.1", 25575), timeout=10)
    def send(i, t, body):
        data = struct.pack("<ii", i, t) + body.encode() + b"\0\0"
        s.sendall(struct.pack("<i", len(data)) + data)
        n = struct.unpack("<i", s.recv(4))[0]; buf = b""
        while len(buf) < n: buf += s.recv(n - len(buf))
        return buf[8:-2].decode(errors="replace")
    send(1, 3, "smoke"); out = send(2, 2, cmd); s.close(); return out

ok = True
import glob
found = glob.glob("run/**/inventario-server.toml", recursive=True)
print("encontrado:", found)
path = found[0] if found else "run/world/serverconfig/inventario-server.toml"
exists = os.path.exists(path)
print(f"[{'OK ' if exists else 'FALLO'}] configuración creada en {path}")
ok &= exists
if exists:
    text = open(path).read(); print(text)
    good = "columnasPorLado = 3" in text and "filas = 3" in text and "enContenedores = true" in text
    print(f"[{'OK ' if good else 'FALLO'}] valores por defecto 3 columnas x 3 filas, también en contenedores"); ok &= good
print(rcon("save-all flush")); time.sleep(2); print(rcon("stop"))
sys.exit(0 if ok else 1)
