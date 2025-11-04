package JUnitTesting;

import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;

public class TestRunner {

    /**
     * Run all tests
     */
    public static void runAllTests() {
        System.out.println("========================================");
        System.out.println("Running ALL TESTS");
        System.out.println("========================================\n");

        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(DiscoverySelectors.selectClass(CalculatorModelFastTests.class),
                           DiscoverySelectors.selectClass(CalculatorModelIntegrationTests.class),
                           DiscoverySelectors.selectClass(CalculatorModelSlowTests.class))
                .build();

        executeLauncher(request);
    }

    /**
     * Run only FAST tests (Unit tests - no external dependencies)
     */
    public static void runFastTests() {
        System.out.println("========================================");
        System.out.println("Running FAST TESTS (Unit Tests)");
        System.out.println("========================================\n");

        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(DiscoverySelectors.selectClass(CalculatorModelFastTests.class))
                .build();

        executeLauncher(request);
    }

    /**
     * Run only INTEGRATION tests
     */
    public static void runIntegrationTests() {
        System.out.println("========================================");
        System.out.println("Running INTEGRATION TESTS");
        System.out.println("========================================\n");

        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(DiscoverySelectors.selectClass(CalculatorModelIntegrationTests.class))
                .build();

        executeLauncher(request);
    }

    /**
     * Run only SLOW tests (Long-running, performance tests)
     */
    public static void runSlowTests() {
        System.out.println("========================================");
        System.out.println("Running SLOW TESTS (Performance Tests)");
        System.out.println("========================================\n");

        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(DiscoverySelectors.selectClass(CalculatorModelSlowTests.class))
                .build();

        executeLauncher(request);
    }

    /**
     * Run all tests except SLOW tests (for quick feedback during development)
     */
    public static void runFastAndIntegrationTests() {
        System.out.println("========================================");
        System.out.println("Running FAST + INTEGRATION TESTS");
        System.out.println("========================================\n");

        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(DiscoverySelectors.selectClass(CalculatorModelFastTests.class),
                           DiscoverySelectors.selectClass(CalculatorModelIntegrationTests.class))
                .build();

        executeLauncher(request);
    }

    /**
     * Helper method to execute tests with a launcher
     */
    private static void executeLauncher(LauncherDiscoveryRequest request) {
        SummaryGeneratingListener listener = new SummaryGeneratingListener();
        Launcher launcher = LauncherFactory.create();
        launcher.registerTestExecutionListeners(listener);
        launcher.execute(request);

        // Print summary
        System.out.println("\n========================================");
        System.out.println("TEST SUMMARY");
        System.out.println("========================================");
        System.out.println("Tests Found:        " + listener.getSummary().getTestsFoundCount());
        System.out.println("Tests Started:      " + listener.getSummary().getTestsStartedCount());

        // Calculate successful tests (started - failed - aborted)
        long successful = listener.getSummary().getTestsStartedCount()
                        - listener.getSummary().getTestsFailedCount()
                        - listener.getSummary().getTestsAbortedCount();
        System.out.println("Tests Successful:   " + successful);
        System.out.println("Tests Failed:       " + listener.getSummary().getTestsFailedCount());
        System.out.println("Tests Skipped:      " + listener.getSummary().getTestsSkippedCount());
        System.out.println("Tests Aborted:      " + listener.getSummary().getTestsAbortedCount());
        System.out.println("========================================\n");
    }

    /**
     * Main method - choose which test suite to run
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("\n========================================");
            System.out.println("Calculator Test Runner");
            System.out.println("========================================");
            System.out.println("Usage: java TestRunner <option>");
            System.out.println("\nAvailable options:");
            System.out.println("  all           - Run all tests");
            System.out.println("  fast          - Run fast tests only (unit tests)");
            System.out.println("  integration   - Run integration tests only");
            System.out.println("  slow          - Run slow tests only");
            System.out.println("  quick         - Run fast + integration tests");
            System.out.println("\nExample:");
            System.out.println("  java TestRunner fast");
            System.out.println("  java TestRunner all");
            System.out.println("========================================\n");

            // Run all tests by default if no args provided
            runAllTests();
            return;
        }

        String option = args[0].toLowerCase().trim();

        switch (option) {
            case "all":
                runAllTests();
                break;
            case "fast":
                runFastTests();
                break;
            case "integration":
                runIntegrationTests();
                break;
            case "slow":
                runSlowTests();
                break;
            case "quick":
                runFastAndIntegrationTests();
                break;
            default:
                System.out.println("Unknown option: " + option);
                System.out.println("Use: java TestRunner <all|fast|integration|slow|quick>");
        }
    }
}
