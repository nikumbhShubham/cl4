import sys

current_key = None
sum_val = 0.0
count = 0

for line in sys.stdin:
    line = line.strip()
    if not line: continue
    key, val = line.split('\t')
    val = float(val)

    if key != current_key:
        if current_key:
            if "AVG_AGE" in current_key:
                print(f"{current_key}\t{sum_val/count}")
            else:
                print(f"{current_key}\t{sum_val}")
        current_key = key
        sum_val = 0.0
        count = 0
    
    sum_val += val
    count += 1

if current_key:
    if "AVG_AGE" in current_key:
        print(f"{current_key}\t{sum_val/count}")
    else:
        print(f"{current_key}\t{sum_val}")
