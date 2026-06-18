package com.healthcare.service;

import com.healthcare.model.FamilyMember;
import com.healthcare.model.HereditaryCondition;
import com.healthcare.model.Patient;
import com.healthcare.model.RiskProfile;
import com.healthcare.visualization.stack.CallStackMonitor;
import com.healthcare.visualization.tree.RecursionTreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Analyzes family history using recursive, tail-recursive, and iterative strategies.
 */
public final class FamilyRiskAnalyzer {

    private static final double BASE_RISK = 5.0;
    private static final double DEPTH_DECAY = 0.65;

    private final CallStackMonitor stackMonitor;
    private RecursionTreeNode lastRecursionTree;

    /**
     * Creates an analyzer without call stack monitoring.
     */
    public FamilyRiskAnalyzer() {
        this(null);
    }

    /**
     * Creates an analyzer with optional call stack monitoring.
     *
     * @param stackMonitor optional monitor
     */
    public FamilyRiskAnalyzer(CallStackMonitor stackMonitor) {
        this.stackMonitor = stackMonitor;
    }

    /**
     * Analyzes family risk using traditional recursion (default entry point).
     *
     * @param patient patient with family history
     * @return risk profile
     */
    public RiskProfile analyze(Patient patient) {
        return analyzeRecursive(patient);
    }

    /**
     * Analyzes family risk using traditional recursion.
     *
     * @param patient patient with family history
     * @return risk profile
     */
    public RiskProfile analyzeRecursive(Patient patient) {
        validatePatient(patient);
        if (stackMonitor != null) {
            stackMonitor.reset();
        }

        Set<HereditaryCondition> inherited = new LinkedHashSet<>();
        List<String> path = new ArrayList<>();
        RecursionTreeNode treeRoot = new RecursionTreeNode("Risk(" + patient.name() + ")");

        analyzeMemberRecursive(
                patient.name(),
                patient.father(),
                patient.mother(),
                inherited,
                path,
                treeRoot,
                0
        );

        lastRecursionTree = treeRoot;
        return buildProfile(inherited, path);
    }

    /**
     * Analyzes family risk using tail-recursive accumulation.
     *
     * @param patient patient with family history
     * @return risk profile
     */
    public RiskProfile analyzeTailRecursive(Patient patient) {
        validatePatient(patient);
        if (stackMonitor != null) {
            stackMonitor.reset();
        }

        TailAccumulator accumulator = new TailAccumulator(
                patient.name(),
                new LinkedHashSet<>(),
                new ArrayList<>(),
                new RecursionTreeNode("Risk(" + patient.name() + ")")
        );

        analyzeTailRecursiveInternal(patient.father(), "Father", accumulator, 1);
        analyzeTailRecursiveInternal(patient.mother(), "Mother", accumulator, 1);

        lastRecursionTree = accumulator.treeRoot();
        return buildProfile(accumulator.inherited(), accumulator.path());
    }

    /**
     * Analyzes family risk using an explicit iterative stack.
     *
     * @param patient patient with family history
     * @return risk profile
     */
    public RiskProfile analyzeIterative(Patient patient) {
        validatePatient(patient);
        if (stackMonitor != null) {
            stackMonitor.reset();
        }

        Set<HereditaryCondition> inherited = new LinkedHashSet<>();
        List<String> path = new ArrayList<>();
        RecursionTreeNode treeRoot = new RecursionTreeNode("Risk(" + patient.name() + ")");

        Deque<IterativeFrame> stack = new ArrayDeque<>();
        if (patient.father() != null) {
            stack.push(new IterativeFrame(patient.father(), "Father", treeRoot, 1));
        }
        if (patient.mother() != null) {
            stack.push(new IterativeFrame(patient.mother(), "Mother", treeRoot, 1));
        }

        while (!stack.isEmpty()) {
            IterativeFrame frame = stack.pop();
            processMemberIterative(frame, inherited, path, stack);
        }

        lastRecursionTree = treeRoot;
        return buildProfile(inherited, path);
    }

    /**
     * Returns the recursion tree from the most recent analysis.
     *
     * @return recursion tree root
     */
    public RecursionTreeNode lastRecursionTree() {
        return lastRecursionTree;
    }

    private void analyzeMemberRecursive(
            String relation,
            FamilyMember father,
            FamilyMember mother,
            Set<HereditaryCondition> inherited,
            List<String> path,
            RecursionTreeNode treeNode,
            int depth) {

        if (father != null) {
            monitorPush("analyze", relation + " → Father");
            RecursionTreeNode fatherNode = new RecursionTreeNode("Risk(Father)");
            treeNode.addChild(fatherNode);
            collectMemberRecursive(father, "Father", inherited, path, fatherNode, depth + 1);
            monitorPop("analyze", relation + " → Father");
        }

        if (mother != null) {
            monitorPush("analyze", relation + " → Mother");
            RecursionTreeNode motherNode = new RecursionTreeNode("Risk(Mother)");
            treeNode.addChild(motherNode);
            collectMemberRecursive(mother, "Mother", inherited, path, motherNode, depth + 1);
            monitorPop("analyze", relation + " → Mother");
        }
    }

    private void collectMemberRecursive(
            FamilyMember member,
            String relation,
            Set<HereditaryCondition> inherited,
            List<String> path,
            RecursionTreeNode treeNode,
            int depth) {

        monitorPush("analyze", member.name());
        appendMemberFindings(member, relation, inherited, path, depth);

        analyzeMemberRecursive(
                member.name(),
                member.father(),
                member.mother(),
                inherited,
                path,
                treeNode,
                depth + 1
        );
        monitorPop("analyze", member.name());
    }

    private void analyzeTailRecursiveInternal(
            FamilyMember member,
            String relation,
            TailAccumulator accumulator,
            int depth) {

        if (member == null) {
            return;
        }

        monitorPush("analyze", member.name());
        RecursionTreeNode node = new RecursionTreeNode("Risk(" + relation + ")");
        accumulator.treeRoot().addChild(node);
        appendMemberFindings(member, relation, accumulator.inherited(), accumulator.path(), depth);

        analyzeTailRecursiveInternal(member.father(), "Father", accumulator.withTree(node), depth + 1);
        analyzeTailRecursiveInternal(member.mother(), "Mother", accumulator.withTree(node), depth + 1);
        monitorPop("analyze", member.name());
    }

    private void processMemberIterative(
            IterativeFrame frame,
            Set<HereditaryCondition> inherited,
            List<String> path,
            Deque<IterativeFrame> stack) {

        FamilyMember member = frame.member();
        monitorPush("analyze", member.name());

        RecursionTreeNode node = new RecursionTreeNode("Risk(" + frame.relation() + ")");
        frame.parentTreeNode().addChild(node);
        appendMemberFindings(member, frame.relation(), inherited, path, frame.depth());

        if (member.father() != null) {
            stack.push(new IterativeFrame(member.father(), "Father", node, frame.depth() + 1));
        }
        if (member.mother() != null) {
            stack.push(new IterativeFrame(member.mother(), "Mother", node, frame.depth() + 1));
        }

        monitorPop("analyze", member.name());
    }

    private void appendMemberFindings(
            FamilyMember member,
            String relation,
            Set<HereditaryCondition> inherited,
            List<String> path,
            int depth) {

        if (member.conditions().isEmpty()) {
            path.add(relation + " (" + member.name() + "): no hereditary conditions");
            return;
        }

        for (HereditaryCondition condition : member.conditions()) {
            inherited.add(condition);
            path.add(relation + " (" + member.name() + "): " + condition);
        }
    }

    private RiskProfile buildProfile(Set<HereditaryCondition> inherited, List<String> path) {
        double score = BASE_RISK;
        int index = 0;
        for (@SuppressWarnings("unused") HereditaryCondition ignored : inherited) {
            score += (30.0 * Math.pow(DEPTH_DECAY, index));
            index++;
        }
        score = Math.min(100.0, score);
        if (path.isEmpty()) {
            path.add("No family history available");
        }
        Set<HereditaryCondition> conditions = inherited.isEmpty()
                ? Set.of()
                : EnumSet.copyOf(inherited);
        return new RiskProfile(conditions, score, List.copyOf(path));
    }

    private void validatePatient(Patient patient) {
        if (patient == null) {
            throw new IllegalArgumentException("patient must be provided");
        }
    }

    private void monitorPush(String method, String arg) {
        if (stackMonitor != null) {
            stackMonitor.push(method, arg);
        }
    }

    private void monitorPop(String method, String arg) {
        if (stackMonitor != null) {
            stackMonitor.pop(method, arg);
        }
    }

    private record IterativeFrame(
            FamilyMember member,
            String relation,
            RecursionTreeNode parentTreeNode,
            int depth
    ) {
    }

    private record TailAccumulator(
            String patientName,
            Set<HereditaryCondition> inherited,
            List<String> path,
            RecursionTreeNode treeRoot
    ) {
        TailAccumulator withTree(RecursionTreeNode node) {
            return new TailAccumulator(patientName, inherited, path, node);
        }
    }
}
