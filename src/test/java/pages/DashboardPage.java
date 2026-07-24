package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.junit.jupiter.api.Assertions;
import utils.SelfHealingLocator;

public class DashboardPage {
    private final Page page;
    private final SelfHealingLocator selfHealingLocator;

    public DashboardPage(Page page) {
        this.page = page;
        this.selfHealingLocator = new SelfHealingLocator();
    }

    public void open() {
        page.navigate("file:///" + System.getProperty("user.dir") + "/src/test/resources/mock-dashboard.html");
    }

    public Locator getPrimaryChart() {
        return selfHealingLocator.resolve(
                page,
                "[data-testid='dashboard-chart']",
                "[data-testid='dashboard-chart-fallback']",
                "[data-testid='dashboard-chart-legacy']"
        );
    }

    public void assertChartsLoaded() {
        Locator chart = getPrimaryChart();
        Assertions.assertTrue(chart.isVisible(), "The visualization chart did not render successfully");
    }
}
