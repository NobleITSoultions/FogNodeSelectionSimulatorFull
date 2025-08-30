from pathlib import Path

# Define the contents of the MainSimulation.java file again after environment reset
main_simulation_code = """
package org.fog.test;

import org.fog.scheduler.*;
import org.fog.entities.*;
import java.util.*;

public class MainSimulation {

    public static void main(String[] args) {
        String[] strategies = {
            "Random", "FirstFit", "Proximity", "MinMin", "RoundRobin", 
            "WeightedRoundRobin", "ReputationBased", "FuzzyLogic", 
            "QoSAware", "AHP_TOPSIS", "DRLSelector", "TALOFNS"
        };

        Map<String, Map<String, Double>> results = new HashMap<>();

        for (String strategy : strategies) {
            System.out.println("\\nRunning simulation for strategy: " + strategy);
            SimulationRunner runner = new SimulationRunner(strategy);
            runner.run();

            Map<String, Double> metrics = new HashMap<>();
            metrics.put("Average Latency (ms)", runner.getAverageLatency());
            metrics.put("Failure Rate (%)", runner.getFailureRate());
            metrics.put("Trust Violations (%)", runner.getTrustViolations());

            results.put(strategy, metrics);
        }

        System.out.println("\\n===== Simulation Summary =====");
        for (String strategy : strategies) {
            Map<String, Double> metrics = results.get(strategy);
            System.out.printf("%-18s | Latency: %6.2f ms | Failures: %5.2f%% | Trust Violations: %5.2f%%\\n",
                strategy,
                metrics.get("Average Latency (ms)"),
                metrics.get("Failure Rate (%)"),
                metrics.get("Trust Violations (%)"));
        }
    }
}

