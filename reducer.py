import sys

current_word = None
current_count = 0
word = None

# The Reducer: Reads sorted output from Mapper
for line in sys.stdin:
    # Remove whitespace and parse the input
    line = line.strip()
    word, count = line.split('\t', 1)

    try:
        count = int(count)
    except ValueError:
        continue

    # Hadoop sorts the input so all same words are together
    if current_word == word:
        current_count += count
    else:
        if current_word:
            # Write result to STDOUT
            print(f"{current_word}\t{current_count}")
        current_word = word
        current_count = count

# Don't forget the last word!
if current_word == word:
    print(f"{current_word}\t{current_count}")
