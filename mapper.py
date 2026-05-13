import sys

# The Mapper: Reads lines from STDIN
for line in sys.stdin:
    # Remove whitespace and split into words
    words = line.strip().split()
    for word in words:
        # Write the results to STDOUT (Hadoop reads this)
        # Format: word <tab> 1
        print(f"{word}\t1")
