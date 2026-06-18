# Recursion Tree Visualization

## Console Tree

```
└── Risk(Demo Patient)
    ├── Risk(Father)
    │   ├── Risk(Father)
    │   └── Risk(Mother)
    └── Risk(Mother)
```

## Mermaid Diagram

```mermaid
graph TD
    N1["Risk(Demo Patient)"]
    N2["Risk(Father)"]
    N1 --> N2
    N3["Risk(Father)"]
    N2 --> N3
    N4["Risk(Mother)"]
    N2 --> N4
    N5["Risk(Mother)"]
    N1 --> N5
```
