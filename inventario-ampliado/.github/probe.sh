#!/usr/bin/env bash
# Sondeo de API: una entrada por línea en .github/probe.txt
#   paquete.Clase           -> firmas (javap -p)
#   paquete.Clase#metodo    -> bytecode de ese método (javap -c -p)
set -u
CP=$(find build ~/.gradle -name '*.jar' \( -name 'minecraft-patched*' -o -name 'neoforge-*' -o -name 'mixinextras*' \) 2>/dev/null | sort -u | paste -sd: -)
echo "CP=$CP"
while read -r e; do
  [ -z "$e" ] && continue
  case "$e" in \#*) continue;; esac
  if [[ "$e" == *"#"* ]]; then
    c=${e%%#*}; m=${e#*#}
    echo "=== $c :: $m"
    javap -c -p -cp "$CP" "$c" 2>&1 | awk -v m=" $m(" 'index($0, m) {p=1} p {print; n++} p && /^$/ {p=0} n > 1500 {exit}'
  else
    echo "=== $e"
    javap -p -cp "$CP" "$e" 2>&1 | grep -v 'lambda\$' | head -220
  fi
done < .github/probe.txt
