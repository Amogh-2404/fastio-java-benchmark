#!/bin/bash
# Generates test input file with random integers for benchmarking

OUTPUT_FILE="../test_input.txt"
NUM_INTEGERS=1000000
NUMBERS_PER_LINE=10

echo "Generating test input file..."
echo "  Output file: $OUTPUT_FILE"
echo "  Number of integers: $NUM_INTEGERS"
echo "  Numbers per line: $NUMBERS_PER_LINE"
echo ""

# Remove existing file if present
rm -f "$OUTPUT_FILE"

# Generate random integers and write to file
count=0
for ((i=1; i<=NUM_INTEGERS; i++)); do
    # Generate random number between 1 and 100000
    echo -n "$((RANDOM % 100000 + 1)) " >> "$OUTPUT_FILE"
    count=$((count + 1))

    # New line after NUMBERS_PER_LINE integers
    if [ $((count % NUMBERS_PER_LINE)) -eq 0 ]; then
        echo "" >> "$OUTPUT_FILE"
    fi

    # Progress indicator
    if [ $((i % 100000)) -eq 0 ]; then
        echo "  Progress: $i / $NUM_INTEGERS integers generated"
    fi
done

echo ""
echo "Test input file generated successfully!"
echo "File size: $(du -h "$OUTPUT_FILE" | cut -f1)"
