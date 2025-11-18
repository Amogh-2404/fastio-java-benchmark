#!/bin/bash
# Compiles Java code and runs benchmark comparison

echo "======================================"
echo "   FastIO Java Benchmark Runner"
echo "======================================"
echo ""

# Navigate to project root
cd "$(dirname "$0")/.."

# Check if test input exists
if [ ! -f "test_input.txt" ]; then
    echo "Test input file not found. Generating..."
    cd scripts
    chmod +x generate_input.sh
    ./generate_input.sh
    cd ..
    echo ""
fi

# Create output directory for compiled classes
mkdir -p out

echo "Compiling Java files..."
javac -d out src/main/java/com/amogh/fastio/*.java

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Compilation successful!"
echo ""

# Run benchmark
echo "Running benchmarks..."
echo ""
java -cp out com.amogh.fastio.BenchmarkRunner

echo ""
echo "Benchmark completed!"
