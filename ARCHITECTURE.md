# Architecture

## Overview

The Smart Patient Monitoring & Clinical Decision Support Platform follows **Clean Architecture** with clear separation of concerns across layers.

```mermaid
flowchart TB
    subgraph presentation [Presentation Layer]
        Main[Main]
        Dashboard[MonitoringDashboard]
        TreeRenderer[RecursionTreeRenderer]
        StackMonitor[CallStackMonitor]
    end

    subgraph application [Application / Service Layer]
        RegSvc[PatientRegistrationService]
        ProcEngine[PatientProcessingEngine]
        Analytics[PatientAnalyticsService]
        DecisionSvc[ClinicalDecisionService]
        FamilyAnalyzer[FamilyRiskAnalyzer]
        Benchmark[PerformanceBenchmarkService]
    end

    subgraph domain [Domain Layer]
        Patient[Patient]
        Vitals[Vitals]
        Rules[Clinical Rules]
        RiskProfile[RiskProfile]
    end

    subgraph infrastructure [Infrastructure Layer]
        PatientRepo[InMemoryPatientRepository]
        VitalsRepo[InMemoryVitalsRepository]
        HospitalSearch[HospitalSearchService]
    end

    Main --> RegSvc
    Main --> Dashboard
    RegSvc --> PatientRepo
    RegSvc --> VitalsRepo
    DecisionSvc --> VitalsRepo
    DecisionSvc --> Rules
    ProcEngine --> PatientRepo
    FamilyAnalyzer --> RiskProfile
    Benchmark --> FamilyAnalyzer
```

## Layer Responsibilities

| Layer | Package | Responsibility |
|-------|---------|----------------|
| Presentation | `visualization`, `Main` | Console rendering, dashboards, tree/stack visualization |
| Application | `service`, `benchmark` | Orchestration, use cases, benchmarking |
| Domain | `model`, `engine` | Business entities, pure rules, decision logic |
| Infrastructure | `repository`, `recursion` | In-memory persistence, hierarchical search |

## SOLID Principles

- **Single Responsibility**: Each rule class evaluates one clinical concern.
- **Open/Closed**: New rules implement `ClinicalRule` without modifying the engine.
- **Liskov Substitution**: Repository interfaces allow swapping in-memory and future persistent stores.
- **Interface Segregation**: `VitalsRepository` vs `MutableVitalsRepository` separate read/write concerns.
- **Dependency Inversion**: Services depend on repository interfaces, not concrete implementations.

## Immutability

Domain objects (`Patient`, `Vitals`, `ClinicalDecision`, `RiskProfile`) are immutable records. Updates produce new instances via `withUpdatedVitals()` rather than mutation.

## Thread Safety

`InMemoryPatientRepository` and `InMemoryVitalsRepository` use `ConcurrentHashMap` for thread-safe access in concurrent monitoring scenarios.

## Recursion Strategies

`FamilyRiskAnalyzer` implements three analysis strategies:

1. **Traditional recursion** — intuitive tree traversal with call stack growth
2. **Tail recursion** — accumulator-based reduction (conceptual; JVM does not optimize TCO)
3. **Iterative** — explicit `Deque` stack; preferred for production at scale

## Testing Strategy

JUnit 5 unit tests cover rules, repositories, services, recursion, family analysis, and benchmarks. JaCoCo enforces 80%+ coverage target.
