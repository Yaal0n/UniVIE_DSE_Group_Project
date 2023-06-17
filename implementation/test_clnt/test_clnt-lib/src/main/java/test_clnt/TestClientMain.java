package test_clnt;

import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.TestPlan;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;

public class TestClientMain {
    public static void main(String[] args) {
    	System.out.println("Running the test client...");
        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(DiscoverySelectors.selectClass(ConsumerControllerTest.class))
                .build();

        Launcher launcher = LauncherFactory.create();

        // Register a listener of your choice
        TestPlan testPlan = launcher.discover(request);
        launcher.execute(request);
    }
}
