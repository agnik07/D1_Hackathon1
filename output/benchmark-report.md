# Performance Benchmark Report

Simulated family-history analysis across increasing dataset sizes.

| Records | Strategy | Time (ms) | Memory (bytes) | Max Depth | Throughput (ops/s) |
|---------|----------|-----------|----------------|-----------|--------------------|
| 1000 | Recursive | 9.000 | 384 | 4 | 111111 |
| 1000 | Tail Recursive | 4.000 | 384 | 4 | 250000 |
| 1000 | Iterative | 6.000 | 384 | 4 | 166667 |
| 10000 | Recursive | 23.000 | 384 | 4 | 434783 |
| 10000 | Tail Recursive | 21.000 | 384 | 4 | 476190 |
| 10000 | Iterative | 17.000 | 384 | 4 | 588235 |
| 100000 | Recursive | 95.000 | 384 | 4 | 1052632 |
| 100000 | Tail Recursive | 44.000 | 384 | 4 | 2272727 |
| 100000 | Iterative | 61.000 | 384 | 4 | 1639344 |
| 1000000 | Recursive | 856.000 | 384 | 4 | 1168224 |
| 1000000 | Tail Recursive | 986.000 | 384 | 4 | 1014199 |
| 1000000 | Iterative | 1262.000 | 384 | 4 | 792393 |

## Recommendation

Iterative approach is preferred for production.
It avoids deep call stacks, provides predictable memory usage,
and maintains comparable throughput at scale.