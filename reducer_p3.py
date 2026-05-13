import sys

current_key = None
a = [0] * 2
b = [0] * 2

for line in sys.stdin:
    line = line.strip()
    if not line: continue
    key, value = line.split('\t')
    parts = value.split(',')

    if key != current_key:
        if current_key:
            res = sum(a[i] * b[i] for i in range(2))
            print(f"{current_key}\t{res}")
        current_key = key
        a = [0] * 2
        b = [0] * 2

    if parts[0] == "M":
        a[int(parts[1])] = int(parts[2])
    else:
        b[int(parts[1])] = int(parts[2])

if current_key:
    res = sum(a[i] * b[i] for i in range(2))
    print(f"{current_key}\t{res}")
