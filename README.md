# Smart Patient Monitoring & Clinical Decision Support Platform

A production-ready Java 17 platform for real-time patient vital monitoring, clinical alert generation, treatment recommendations, and enterprise-grade recursive analysis benchmarking — built for GE HealthCare clinical engineering standards.

## Problem Statement

Hospital care teams need a unified system to:

- Register patients and capture vital signs (HR, BP, temperature, SpO₂)
- Detect critical conditions and escalate alerts with clinical recommendations
- Process large patient cohorts (1,000+) with dashboard analytics
- Analyze family history for hereditary risk using recursive algorithms
- Compare recursive vs iterative performance at scale (up to 1M records)

## Architecture

See [ARCHITECTURE.md](ARCHITECTURE.md) for the full layered design. High-level flow:

```mermaid
flowchart LR
    Vitals[Vitals Capture] --> Engine[Clinical Decision Engine]
    Engine --> Alerts[Clinical Alerts]
    Engine --> Recommendations[Treatment Recommendations]
    Patients[Patient Repository] --> Dashboard[Monitoring Dashboard]
    Family[Family History] --> Analyzer[FamilyRiskAnalyzer]
    Analyzer --> Tree[Recursion Tree Viz]
    Analyzer --> Stack[Call Stack Monitor]
    Analyzer --> Benchmark[Performance Benchmark]
```

## Setup Instructions

**Prerequisites:** Java 17+, Maven 3.8+

```bash
# Clone and build
cd smart-patient-monitoring
mvn clean package

# Run tests (22 tests, JaCoCo coverage report)
mvn clean test

# Run the demo application
java -jar target/smart-patient-monitoring-1.0.0.jar
```

## Sample Execution

```
=== LEVEL 1: Patient Vital Statistics ===

Patient: John Doe

Heart Rate: 82 bpm
Blood Pressure: 120/80 mmHg
Temperature: 98.6°F
SpO₂: 99%

Status: STABLE
```

The dashboard (Level 2) displays risk distribution across 1,000 patients with ANSI-colored output.

Generated artifacts are written to `output/`:

| File | Description |
|------|-------------|
| `output/recursion-tree.md` | Console tree + Mermaid diagram |
| `output/call-stack.log` | PUSH/POP call stack trace |
| `output/benchmark-report.md` | Performance comparison at 1K–1M scale |

## Hackathon Levels Implemented

| Level | Feature | Package |
|-------|---------|---------|
| 1 | Patient registration & vitals summary | `service`, `repository` |
| 2 | Iterative processing engine (1,000+ patients) | `service/PatientProcessingEngine` |
| 3 | Declarative vs imperative analytics | `service/PatientAnalyticsService` |
| 4 | Pure clinical rules (HR, Temp, BP, O₂) | `engine/rules` |
| 5 | Immutable domain model with `withUpdatedVitals` | `model` |
| 6 | Recursive hospital navigation | `recursion` |
| 7 | Family history analyzer | `service/FamilyRiskAnalyzer` |
| 8 | Recursion tree visualization | `visualization/tree` |
| 9 | Call stack visualizer | `visualization/stack` |
| 10 | Enterprise benchmark (recursive/tail/iterative) | `benchmark` |

## Alert Rules

| Vital | Threshold | Priority |
|-------|-----------|----------|
| Heart Rate | < 50 or > 120 bpm | CRITICAL / HIGH |
| Temperature | > 100.4°F | MEDIUM / CRITICAL |
| Blood Pressure | > 140/90 mmHg | HIGH |
| SpO₂ | < 92% | CRITICAL |

## Benchmark Results

See `output/benchmark-report.md` for full metrics. Summary recommendation:

> **Iterative approach is preferred for production.** It avoids deep call stacks and provides predictable memory usage at 100K–1M record scale.

## Design Decisions

1. **Immutable records** — `Patient`, `Vitals`, `ClinicalDecision`, and `RiskProfile` are immutable; updates return new instances.
2. **Clean Architecture** — Domain logic is isolated from in-memory infrastructure adapters.
3. **Pure rules** — `HeartRateRule`, `TemperatureRule`, etc. are side-effect-free functions returning `RiskLevel`.
4. **Thread-safe repositories** — `ConcurrentHashMap` backing stores for concurrent monitoring.
5. **Three analysis strategies** — Traditional recursion for clarity, iterative for production scale.
6. **No external database** — In-memory repositories with pluggable interfaces for future persistence.

## Documentation

- [ARCHITECTURE.md](ARCHITECTURE.md) — Layer diagram, SOLID principles, testing strategy
- [docs/DeclarativeVsImperative.md](docs/DeclarativeVsImperative.md) — Stream vs loop comparison

## Test Coverage

Run with coverage report:

```bash
mvn clean verify
open target/site/jacoco/index.html
```

Tests cover: rule engine, repositories, recursive traversal, family history, benchmarks, validation, and immutability.
