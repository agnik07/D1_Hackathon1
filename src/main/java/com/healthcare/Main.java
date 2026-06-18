package com.healthcare;

import com.healthcare.benchmark.PerformanceBenchmarkService;
import com.healthcare.engine.ClinicalDecisionEngine;
import com.healthcare.engine.rules.FeverRule;
import com.healthcare.engine.rules.HighHeartRateRule;
import com.healthcare.engine.rules.HypertensionRule;
import com.healthcare.engine.rules.LowHeartRateRule;
import com.healthcare.engine.rules.LowSpO2Rule;
import com.healthcare.model.ClinicalDecision;
import com.healthcare.model.FamilyMember;
import com.healthcare.model.HereditaryCondition;
import com.healthcare.model.Patient;
import com.healthcare.model.Vitals;
import com.healthcare.recursion.HospitalNode;
import com.healthcare.recursion.HospitalSearchService;
import com.healthcare.repository.InMemoryPatientRepository;
import com.healthcare.repository.InMemoryVitalsRepository;
import com.healthcare.service.ClinicalDecisionService;
import com.healthcare.service.FamilyRiskAnalyzer;
import com.healthcare.service.PatientAnalyticsService;
import com.healthcare.service.PatientProcessingEngine;
import com.healthcare.service.PatientRegistrationService;
import com.healthcare.service.PatientVitalsSummaryService;
import com.healthcare.util.PatientDataGenerator;
import com.healthcare.visualization.DecisionConsoleRenderer;
import com.healthcare.visualization.MonitoringDashboard;
import com.healthcare.visualization.stack.CallStackMonitor;
import com.healthcare.visualization.tree.RecursionTreeRenderer;

import java.time.Instant;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Application entry point demonstrating all platform capabilities.
 */
public final class Main {

    private Main() {
    }

    /**
     * Runs the smart patient monitoring platform demo.
     *
     * @param args CLI args (unused)
     */
    public static void main(String[] args) throws Exception {
        runLevel1Demo();
        runLevel2And3Demo();
        runLevel6Demo();
        runLevel7To10Demo();
    }

    private static void runLevel1Demo() {
        System.out.println("=== LEVEL 1: Patient Vital Statistics ===\n");

        InMemoryPatientRepository patientRepository = new InMemoryPatientRepository();
        InMemoryVitalsRepository vitalsRepository = new InMemoryVitalsRepository();
        PatientRegistrationService registrationService =
                new PatientRegistrationService(patientRepository, vitalsRepository);
        PatientVitalsSummaryService summaryService = new PatientVitalsSummaryService();

        Patient john = registrationService.registerPatient("P-0001", "John Doe");
        Vitals vitals = new Vitals(Instant.now(), 82, 99, 120, 80, 16, 37.0);
        Patient updated = registrationService.captureVitals(john.patientId(), vitals);

        System.out.println(summaryService.generateSummary(updated));
        System.out.println();
    }

    private static void runLevel2And3Demo() {
        System.out.println("=== LEVEL 2 & 3: Dashboard & Declarative Analytics ===\n");

        InMemoryPatientRepository patientRepository = new InMemoryPatientRepository();
        for (Patient patient : PatientDataGenerator.generatePatientsWithVitals(1000)) {
            patientRepository.save(patient);
        }

        PatientProcessingEngine engine = new PatientProcessingEngine(patientRepository);
        MonitoringDashboard dashboard = new MonitoringDashboard(engine);
        System.out.println(dashboard.render());

        PatientAnalyticsService analyticsService = new PatientAnalyticsService(patientRepository);
        System.out.println(analyticsService.compareCriticalPatientRetrieval().render());
        System.out.println();
    }

    private static void runLevel6Demo() {
        System.out.println("=== LEVEL 6: Recursive Hospital Search ===\n");

        Patient p1 = new Patient("P-ICU-1", "Patient1");
        Patient p2 = new Patient("P-ICU-2", "Patient2");
        Patient p3 = new Patient("P-GW-1", "Patient3");

        HospitalNode hospital = new HospitalNode.Builder("Hospital")
                .child(new HospitalNode.Builder("ICU")
                        .child(new HospitalNode("Patient1", p1))
                        .child(new HospitalNode("Patient2", p2))
                        .build())
                .child(new HospitalNode.Builder("GeneralWard")
                        .child(new HospitalNode("Patient3", p3))
                        .build())
                .build();

        HospitalSearchService searchService = new HospitalSearchService(hospital);
        searchService.findPatient("P-GW-1").ifPresent(p ->
                System.out.println("Found: " + p.name() + " (" + p.patientId() + ")"));
        searchService.getTraversalLogs().forEach(System.out::println);
        System.out.println();
    }

    private static void runLevel7To10Demo() throws Exception {
        System.out.println("=== LEVEL 7-10: Family Risk, Visualization, Benchmark ===\n");

        FamilyMember grandfather = FamilyMember.leaf(
                "GF-1", "Grandfather", EnumSet.of(HereditaryCondition.CARDIAC_DISEASE));
        FamilyMember grandmother = FamilyMember.leaf("GM-1", "Grandmother", Set.of());
        FamilyMember father = new FamilyMember(
                "F-1", "Father", EnumSet.of(HereditaryCondition.DIABETES), grandfather, grandmother);
        FamilyMember mother = FamilyMember.leaf("M-1", "Mother", EnumSet.of(HereditaryCondition.CANCER));

        Patient patient = new Patient("P-FH-1", "Demo Patient", null, father, mother);

        CallStackMonitor stackMonitor = new CallStackMonitor();
        FamilyRiskAnalyzer analyzer = new FamilyRiskAnalyzer(stackMonitor);
        var profile = analyzer.analyzeRecursive(patient);

        System.out.println("Inherited Conditions: " + profile.inheritedConditions());
        System.out.println("Risk Score: " + profile.riskScore());
        profile.explanationPath().forEach(line -> System.out.println("  " + line));

        RecursionTreeRenderer treeRenderer = new RecursionTreeRenderer();
        String consoleTree = treeRenderer.renderConsole(analyzer.lastRecursionTree());
        String mermaid = treeRenderer.renderMermaid(analyzer.lastRecursionTree());

        String treeMarkdown = "# Recursion Tree Visualization\n\n## Console Tree\n\n```\n"
                + consoleTree + "```\n\n## Mermaid Diagram\n\n" + mermaid;
        PatientDataGenerator.writeOutputFile("recursion-tree.md", treeMarkdown);
        PatientDataGenerator.writeOutputFile("call-stack.log", stackMonitor.renderLog());

        PerformanceBenchmarkService benchmarkService = new PerformanceBenchmarkService();
        String benchmarkReport = benchmarkService.runBenchmarks();
        PatientDataGenerator.writeOutputFile("benchmark-report.md", benchmarkReport);

        runClinicalDecisionDemo(patient);
    }

    private static void runClinicalDecisionDemo(Patient patient) {
        Vitals criticalVitals = new Vitals(
                Instant.now(), 130, 88, 85, 50, 26, 39.2);

        InMemoryVitalsRepository vitalsRepository = new InMemoryVitalsRepository(
                Map.of(patient.patientId(), criticalVitals));

        ClinicalDecisionEngine engine = new ClinicalDecisionEngine(List.of(
                new HighHeartRateRule(),
                new LowHeartRateRule(),
                new LowSpO2Rule(),
                new HypertensionRule(),
                new FeverRule()
        ));

        ClinicalDecisionService decisionService = new ClinicalDecisionService(vitalsRepository, engine);
        ClinicalDecision decision = decisionService.decide(patient.patientId());

        DecisionConsoleRenderer renderer = new DecisionConsoleRenderer();
        System.out.println(renderer.render(decision, patient));
    }
}
