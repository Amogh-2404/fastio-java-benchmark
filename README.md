# Java FastIO Benchmark

Performance comparison of Java input methods for competitive programming: Scanner vs BufferedReader vs FastReader.

## Overview

This repository contains benchmark code demonstrating the performance differences between three common Java input methods when processing large input sets (1 million integers).

## Results Summary

| Method          | Execution Time | Memory Usage | Speedup |
|-----------------|----------------|--------------|---------|
| Scanner         | 0.375 sec      | 39.23 MB     | Baseline |
| BufferedReader  | 0.091 sec      | 11.54 MB     | 4.12x faster |
| FastReader      | 0.053 sec      | 43.93 MB     | 7.08x faster |

## Quick Start

### Prerequisites

- Java 11 or higher
- Bash shell (for running scripts)

### Running the Benchmarks

1. Clone this repository:
   ```bash
   git clone https://github.com/Amogh-2404/fastio-java-benchmark.git
   cd fastio-java-benchmark
   ```

2. Generate test input:
   ```bash
   cd scripts
   ./generate_input.sh
   cd ..
   ```

3. Run benchmarks:
   ```bash
   ./scripts/run_benchmarks.sh
   ```

### Using FastReader in Your Code

Copy the `FastReader` class from `src/main/java/com/amogh/fastio/FastReader.java` into your competitive programming solution:

```java
FastReader fr = new FastReader();
int n = fr.nextInt();
long m = fr.nextLong();
String s = fr.next();
```

## Project Structure

```
fastio-java-benchmark/
├── src/main/java/com/amogh/fastio/
│   ├── FastReader.java           # Optimized input reader
│   ├── ScannerMethod.java        # Scanner implementation
│   ├── BufferedReaderMethod.java # BufferedReader implementation
│   ├── FastReaderMethod.java     # FastReader wrapper
│   └── BenchmarkRunner.java      # Benchmark harness
├── scripts/
│   ├── generate_input.sh         # Test data generator
│   ├── run_benchmarks.sh         # Benchmark runner
│   └── screenshot_formatter.sh   # Formatted output for screenshots
├── results/
│   └── benchmark_results.txt     # Benchmark output
└── docs/
    └── diagrams.md               # Mermaid diagrams for visualization
```

## Methodology

- **Test size:** 1,000,000 random integers (1 to 100,000)
- **Metrics:** Wall-clock execution time, memory usage
- **Verification:** Sum calculation to ensure correctness
- **Environment:** OpenJDK 11+, macOS/Linux

## When to Use Each Method

### Scanner
- Small inputs (<1,000 elements)
- Prototyping and debugging
- Code simplicity prioritized over performance

### BufferedReader
- Production applications
- Moderate inputs (1,000-100,000 elements)
- Balance between performance and code clarity

### FastReader
- **Competitive programming** (Codeforces, CodeChef, LeetCode)
- Large inputs (>100,000 elements)
- Time-critical scenarios where 7x speedup matters

## Related Article

For detailed analysis of why these performance differences exist, see the full Medium article:
[Java Input Method Performance Analysis](#) <!-- Link to be added after publication -->

## License

MIT License - see LICENSE file for details

## Author

**R.Amogh**
- GitHub: [@Amogh-2404](https://github.com/Amogh-2404)
- Email: ramogh2404@gmail.com

## Contributing

Contributions welcome! Please feel free to submit issues or pull requests.

## Acknowledgments

- Benchmark methodology inspired by competitive programming community best practices
- FastReader pattern from Codeforces community
