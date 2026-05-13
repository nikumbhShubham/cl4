import sys

for line in sys.stdin:
    parts = line.strip().split(',')
    if len(parts) < 4: continue
    matrix_name = parts[0]
    row = int(parts[1])
    col = int(parts[2])
    val = int(parts[3])

    if matrix_name == "M":
        for k in range(2):
            print(f"{row},{k}\tM,{col},{val}")
    else:
        for i in range(2):
            print(f"{i},{col}\tN,{row},{val}")
