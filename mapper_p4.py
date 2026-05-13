import sys

for line in sys.stdin:
    parts = line.strip().split(' ')
    if len(parts) == 2:
        name = parts[0]
        try:
            marks = int(parts[1])
            if marks >= 90: grade = "A"
            elif marks >= 75: grade = "B"
            elif marks >= 50: grade = "C"
            else: grade = "D"
            print(f"{name}\t{grade}")
        except ValueError:
            continue
