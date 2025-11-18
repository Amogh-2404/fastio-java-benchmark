# Mermaid Diagrams for FastIO Article

This file contains all mermaid diagram code for the FastIO performance analysis article. Copy the code blocks and render them using [mermaid.live](https://mermaid.live) or your preferred mermaid renderer.

## Diagram 1: I/O Flow Architecture Comparison

**Usage:** Insert after "Technical Explanation: Why the Performance Gap Exists" section

**Mermaid Code:**
```mermaid
graph TB
    subgraph Scanner["Scanner Method (Slow)"]
        S1[Input Stream] --> S2[Read Character by Character]
        S2 --> S3[Regex Pattern Matching]
        S3 --> S4[Token Extraction]
        S4 --> S5[Type Conversion]
        S5 --> S6[Application Code]

        style S2 fill:#ffcccc
        style S3 fill:#ffcccc
    end

    subgraph BufferedReader["BufferedReader Method (Fast)"]
        B1[Input Stream] --> B2[8KB Buffer Read]
        B2 --> B3[String.split]
        B3 --> B4[Manual Parsing]
        B4 --> B5[Application Code]

        style B2 fill:#ccffcc
    end

    subgraph FastReader["FastReader Method (Fastest)"]
        F1[Input Stream] --> F2[8KB Buffer Read]
        F2 --> F3[StringTokenizer]
        F3 --> F4[Token Iteration]
        F4 --> F5[Manual Parsing]
        F5 --> F6[Application Code]

        style F2 fill:#ccffcc
        style F3 fill:#ccffcc
        style F4 fill:#ccffcc
    end
```

**How to render:**
1. Go to https://mermaid.live
2. Paste the code above
3. Click "Export PNG" or "Export SVG"
4. Download the image
5. Insert in Medium article after the "Technical Explanation" section

---

## Diagram 2: Performance Comparison Flow

**Usage:** Insert after "Performance Results" section

**Mermaid Code:**
```mermaid
graph LR
    A[1M Integers Input] --> B{Input Method}

    B -->|Scanner| C[0.375 sec<br/>39.23 MB]
    B -->|BufferedReader| D[0.091 sec<br/>11.54 MB<br/>4.12x faster]
    B -->|FastReader| E[0.053 sec<br/>43.93 MB<br/>7.08x faster]

    C --> F[Baseline Performance]
    D --> G[Good Performance]
    E --> H[Optimal Performance]

    style C fill:#ffcccc
    style D fill:#ffffcc
    style E fill:#ccffcc

    style F fill:#ff9999
    style G fill:#ffff99
    style H fill:#99ff99
```

**How to render:**
1. Go to https://mermaid.live
2. Paste the code above
3. Export as PNG/SVG
4. Insert after "Quantitative Analysis" section

---

## Diagram 3: Decision Flowchart - Which Method to Use

**Usage:** Insert in "Practical Application Guidelines" section

**Mermaid Code:**
```mermaid
graph TD
    START[Which Input Method?] --> Q1{Input Size?}

    Q1 -->|< 1,000 elements| SMALL[Small Input]
    Q1 -->|1K - 100K elements| MEDIUM[Medium Input]
    Q1 -->|> 100K elements| LARGE[Large Input]

    SMALL --> Q2{Code Simplicity<br/>Important?}
    Q2 -->|Yes| USE_SCANNER[Use Scanner<br/>✓ Simple API<br/>✓ Type-safe]
    Q2 -->|No| USE_BR1[Use BufferedReader<br/>✓ Slight speedup]

    MEDIUM --> Q3{Production Code?}
    Q3 -->|Yes| USE_BR2[Use BufferedReader<br/>✓ 4x faster<br/>✓ Recognizable]
    Q3 -->|No - Competitive| USE_FR1[Use FastReader<br/>✓ 7x faster]

    LARGE --> Q4{Performance Critical?}
    Q4 -->|Yes| USE_FR2[Use FastReader<br/>✓ 7x faster<br/>✓ Prevent TLE]
    Q4 -->|No| USE_BR3[Use BufferedReader<br/>✓ Good balance]

    style USE_SCANNER fill:#ffffcc
    style USE_BR1 fill:#ccffff
    style USE_BR2 fill:#ccffff
    style USE_BR3 fill:#ccffff
    style USE_FR1 fill:#ccffcc
    style USE_FR2 fill:#ccffcc
```

**How to render:**
1. Go to https://mermaid.live
2. Paste the code above
3. Export as PNG/SVG
4. Insert in "Practical Application Guidelines" section

---

## Alternative: Markdown Table Format

If you prefer not to use mermaid diagrams, here's a simple table format for the performance comparison:

```markdown
| Method          | Execution Time | Memory Usage | Speedup vs Scanner | Best For |
|-----------------|----------------|--------------|-------------------|----------|
| Scanner         | 0.375 sec      | 39.23 MB     | Baseline (1x)     | Small inputs, prototyping |
| BufferedReader  | 0.091 sec      | 11.54 MB     | 4.12x faster      | Production code, medium inputs |
| FastReader      | 0.053 sec      | 43.93 MB     | 7.08x faster      | Competitive programming, large inputs |
```

This table can be directly inserted into Medium articles without image uploads.

---

## Diagram Rendering Tools

### Option 1: Mermaid Live Editor (Recommended)
- URL: https://mermaid.live
- Steps: Paste code → Auto-renders → Export PNG/SVG
- Pros: No installation, immediate results
- Cons: Requires internet connection

### Option 2: VS Code Extension
- Extension: "Markdown Preview Mermaid Support"
- Steps: Install extension → Open .md file → Preview shows diagrams
- Pros: Offline, integrated workflow
- Cons: Requires VS Code setup

### Option 3: CLI Tool (Advanced)
```bash
npm install -g @mermaid-js/mermaid-cli
mmdc -i diagram.mmd -o diagram.png
```

### Option 4: Medium Direct (if supported)
Some Medium publications support mermaid code blocks directly. Try pasting the code in a code block with language set to "mermaid".

---

## Image Sizing Recommendations for Medium

- **Width**: 800-1200px (optimal for Medium articles)
- **Format**: PNG (better quality) or SVG (scalable)
- **Background**: White or transparent
- **Resolution**: 72-150 DPI (web standard)

When exporting from mermaid.live, use these settings for best Medium rendering.
