package utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SelfHealingLocator {
    private static final Logger logger = LoggerFactory.getLogger(SelfHealingLocator.class);

    public Locator resolve(Page page, String... selectors) {
        if (page == null) {
            throw new IllegalArgumentException("Playwright Page cannot be null");
        }
        if (selectors == null || selectors.length == 0) {
            throw new IllegalArgumentException("At least one selector must be provided");
        }

        for (int index = 0; index < selectors.length; index++) {
            String selector = selectors[index];
            try {
                Locator locator = page.locator(selector);
                locator.waitFor(new Locator.WaitForOptions().setTimeout(2000L));
                if (index > 0) {
                    logger.warn("Self-healing recovery succeeded with fallback selector: {}", selector);
                }
                return locator;
            } catch (TimeoutError timeoutError) {
                if (index < selectors.length - 1) {
                    logger.warn("Healing Action Triggered for selector '{}' due to timeout. Falling back to '{}'", selector, selectors[index + 1]);
                } else {
                    logger.error("All locator strategies failed for selectors: {}", String.join(", ", selectors));
                    throw timeoutError;
                }
            } catch (RuntimeException runtimeException) {
                logger.error("Locator resolution failed unexpectedly for selector '{}': {}", selector, runtimeException.getMessage());
                if (index == selectors.length - 1) {
                    throw runtimeException;
                }
            }
        }

        throw new IllegalStateException("Unable to resolve a visible locator from the supplied selectors");
    }
}
