# Performance Benchmark Report

Simulated family-history analysis across increasing dataset sizes.

| Records | Strategy | Time (ms) | Memory (bytes) | Max Depth | Throughput (ops/s) |
|---------|----------|-----------|----------------|-----------|--------------------|
| 1000 | Recursive | 14.000 | 384 | 4 | 71429 |
| 1000 | Tail Recursive | 4.000 | 384 | 4 | 250000 |
| 1000 | Iterative | 5.000 | 384 | 4 | 200000 |
| 10000 | Recursive | 17.000 | 384 | 4 | 588235 |
| 10000 | Tail Recursive | 11.000 | 384 | 4 | 909091 |
| 10000 | Iterative | 12.000 | 384 | 4 | 833333 |
| 100000 | Recursive | 72.000 | 384 | 4 | 1388889 |
| 100000 | Tail Recursive | 46.000 | 384 | 4 | 2173913 |
| 100000 | Iterative | 32.000 | 384 | 4 | 3125000 |
| 1000000 | Recursive | 606.000 | 384 | 4 | 1650165 |
| 1000000 | Tail Recursive | 771.000 | 384 | 4 | 1297017 |
| 1000000 | Iterative | 797.000 | 384 | 4 | 1254705 |

## Recommendation

Iterative approach is preferred for production.
It avoids deep call stacks, provides predictable memory usage,
and maintains comparable throughput at scale.