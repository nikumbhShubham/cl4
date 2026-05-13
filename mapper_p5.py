import sys
import csv

# Use csv to correctly handle quoted fields like names
reader = csv.reader(sys.stdin)
for row in reader:
    if not row or row[0] == "PassengerId":
        continue
    
    try:
        survived = row[1]
        pclass = row[2]
        sex = row[4]
        age = row[5]

        if survived == "0":
            if sex == "male" and age:
                print(f"AVG_AGE_MALE\t{age}")
            elif sex == "female":
                print(f"FEMALE_DIED_CLASS_{pclass}\t1")
    except IndexError:
        continue
