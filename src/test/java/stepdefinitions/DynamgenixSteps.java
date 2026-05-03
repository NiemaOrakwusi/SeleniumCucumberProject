package stepdefinitions;

import core.ConfigReader;
import core.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pages.ContactSection;
import pages.FooterComponent;
import pages.HeaderComponent;
import pages.HomePage;
import pages.NavigationMenu;
import pages.ServicesSection;
import utils.ExtentReportManager;

public class DynamgenixSteps {

    private HomePage home() {
        return new HomePage(TestContext.getDriver());
    }

    @Given("the user is on the Dynamgenix homepage")
    public void theUserIsOnTheDynamgenixHomepage() {
        var driver = TestContext.getDriver();
        String url = ConfigReader.getBaseUrl();
        if (!driver.getCurrentUrl().contains("dynamgenix.com")) {
            driver.get(url);
        }
    }

    @Then("the page should load successfully for public visitors")
    public void thePageShouldLoadSuccessfullyForPublicVisitors() {
        HomePage p = home();
        Assert.assertTrue(p.loadedWithDynamgenixBranding(), report("Homepage branding/title/url mismatch.", p));
    }

    @Then("the browser title should reference Dynamgenix")
    public void theBrowserTitleShouldReferenceDynamgenix() {
        HomePage p = home();
        String t = p.title();
        Assert.assertNotNull(t, "Title was null.");
        Assert.assertTrue(t.toLowerCase().contains("dynamgenix"),
                "Title did not reference Dynamgenix. Actual: '" + t + "'.");
    }

    @Then("the address bar URL should be the Dynamgenix site")
    public void theAddressBarUrlShouldBeTheDynamgenixSite() {
        String u = home().currentUrl();
        Assert.assertTrue(u != null && u.contains("dynamgenix.com"),
                "URL not on dynamgenix.com. Actual: '" + u + "'.");
    }

    @Then("the hero headline should be visible above the fold")
    public void theHeroHeadlineShouldBeVisibleAboveTheFold() {
        HomePage p = home();
        Assert.assertTrue(p.heroVisible(), report("Hero heading not visible within timeout.", p));
    }

    @Then("the primary {string} style CTA should be visible")
    public void thePrimaryStyleCtaShouldBeVisible(String ignoredLabel) {
        HomePage p = home();
        Assert.assertTrue(p.primaryCtaReachable(), report("Primary CTA not visible/enabled.", p));
    }

    @Then("the primary consultation CTA should be clickable")
    public void thePrimaryConsultationCtaShouldBeClickable() {
        HomePage p = home();
        Assert.assertTrue(p.primaryCtaReachable(), report("Primary CTA not clickable.", p));
    }

    @Then("primary navigation should be visible with links")
    public void primaryNavigationShouldBeVisibleWithLinks() {
        HeaderComponent h = home().header();
        Assert.assertTrue(h.headerDisplayed(), report("Header not displayed.", home()));
        NavigationMenu m = h.menu();
        Assert.assertTrue(m.isNavigationPresent(), report("Navigation root missing.", home()));
        int count = m.visibleNavLinks().size();
        Assert.assertTrue(count >= 2,
                "Expected multiple nav links, saw " + count + ". " + report("", home()));
    }

    @When("the user scrolls to the footer region")
    public void theUserScrollsToTheFooterRegion() {
        WebElement foot = home().footer().footer();
        home().el().scrollIntoView(foot);
    }

    @When("the user activates the header brand link to home")
    public void theUserActivatesTheHeaderBrandLinkToHome() {
        NavigationMenu m = home().header().menu();
        m.firstLogoOrHomeLink().click();
    }

    @Then("the viewport should show top-of-page content again")
    public void theViewportShouldShowTopOfPageContentAgain() {
        var driver = TestContext.getDriver();
        Number y = (Number) ((JavascriptExecutor) driver).executeScript("return window.scrollY;");
        boolean nearTop = y == null || y.doubleValue() < 80;
        boolean hero = home().heroVisible();
        Assert.assertTrue(nearTop || hero,
                "Expected near top or hero visible after logo click. scrollY=" + y + ", hero=" + hero);
    }

    @When("the user selects a cybersecurity services navigation entry")
    public void theUserSelectsCybersecurityServicesNavigationEntry() {
        NavigationMenu m = home().header().menu();
        openFirstMatching(m, "service");
    }

    @Then("the user should land on services-related content in view")
    public void theUserShouldLandOnServicesRelatedContentInView() {
        ServicesSection s = home().services();
        Assert.assertTrue(s.servicesBlockVisible(),
                report("Services section not visible after navigation.", home()));
    }

    @Then("the footer should be displayed")
    public void theFooterShouldBeDisplayed() {
        FooterComponent f = home().footer();
        Assert.assertTrue(f.footerVisible(), report("Footer not displayed.", home()));
    }

    @Then("the footer should expose contact or product links")
    public void theFooterShouldExposeContactOrProductLinks() {
        FooterComponent f = home().footer();
        int links = f.footerLinks().size();
        boolean emails = f.containsEmailReference();
        Assert.assertTrue(links >= 1 || emails,
                "Footer lacked links and known contact hints. links=" + links + ". " + report("", home()));
    }

    @When("the user scrolls to the contact segment")
    public void theUserScrollsToTheContactSegment() {
        try {
            WebElement anchor = home().waits().untilVisible(ContactSection.CONTACT_ANCHOR);
            home().el().scrollIntoView(anchor);
        } catch (Exception e) {
            ((JavascriptExecutor) TestContext.getDriver()).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        }
    }

    @Then("a contact or conversation section should be visible")
    public void aContactOrConversationSectionShouldBeVisible() {
        Assert.assertTrue(home().contact().contactAreaVisible(),
                report("Contact segment not located.", home()));
    }

    @Then("at least one high-intent CTA such as Talk, Trial, or Submit should be available")
    public void atLeastOneHighIntentCtaShouldBeAvailable() {
        var contact = home().contact();
        boolean any = contact.primaryTalkCtaVisible() || contact.trialCtaVisible() || contact.submitControlPresent();
        Assert.assertTrue(any,
                report("No Talk / Trial / Submit controls detected in page flow.", home()));
    }

    @Then("mobile menu or condensed navigation should behave according to execution mode")
    public void mobileMenuOrCondensedNavigationShouldBehaveAccordingToExecutionMode() {
        HeaderComponent h = home().header();
        Assert.assertTrue(h.headerDisplayed(), report("Header missing.", home()));
        if (!ConfigReader.isMobileEmulation()) {
            ExtentReportManager.getTest().info("Desktop execution: full nav expected.");
            Assert.assertTrue(h.menu().isNavigationPresent(),
                    report("Desktop: navigation root missing.", home()));
            return;
        }
        ExtentReportManager.getTest().info("Mobile emulation: checking compact nav or menu control.");
        boolean toggle = h.mobileMenuControlPresent();
        int links = h.menu().visibleNavLinks().size();
        Assert.assertTrue(toggle || links >= 1,
                "Mobile: need menu toggle or visible nav links. toggle=" + toggle + ", links=" + links + ". "
                        + report("", home()));
    }

    @Then("hero and primary CTA should remain visible and usable for mobile execution mode")
    public void heroAndPrimaryCtaShouldRemainVisibleAndUsableForMobileExecutionMode() {
        if (!ConfigReader.isMobileEmulation()) {
            ExtentReportManager.getTest().info("Skipped mobile-only hero/CTA tightening on desktop.");
            return;
        }
        HomePage p = home();
        Assert.assertTrue(p.heroVisible(), report("Hero not visible on mobile.", p));
        Assert.assertTrue(p.primaryCtaReachable(), report("Primary CTA unusable on mobile.", p));
    }

    @Then("the header should not overlap the first content band on mobile emulation")
    public void theHeaderShouldNotOverlapTheFirstContentBandOnMobileEmulation() {
        if (!ConfigReader.isMobileEmulation()) {
            ExtentReportManager.getTest().info("Skipped header overlap heuristic on desktop.");
            return;
        }
        HeaderComponent h = home().header();
        int headerBottom = h.headerHeight();
        int firstY = h.mainContentTopOffset();
        Assert.assertTrue(firstY >= headerBottom - 8,
                "Possible header/content overlap on mobile: headerH~=" + headerBottom + ", firstContentY=" + firstY
                        + ". " + report("", home()));
    }

    @Then("layout should avoid horizontal overflow in mobile execution mode")
    public void layoutShouldAvoidHorizontalOverflowInMobileExecutionMode() {
        if (!ConfigReader.isMobileEmulation()) {
            ExtentReportManager.getTest().info("Skipped horizontal overflow check on desktop.");
            return;
        }
        Assert.assertTrue(home().noHorizontalOverflow(),
                report("Horizontal overflow detected (scrollWidth vs viewport).", home()));
    }

    @Then("the footer should be displayed for mobile execution mode")
    public void theFooterShouldBeDisplayedForMobileExecutionMode() {
        if (!ConfigReader.isMobileEmulation()) {
            ExtentReportManager.getTest().info("Skipped mobile footer assertion on desktop.");
            return;
        }
        Assert.assertTrue(home().footer().footerVisible(), report("Footer not visible on mobile.", home()));
    }

    private void openFirstMatching(NavigationMenu m, String fragment) {
        String f = fragment.toLowerCase();
        for (WebElement link : m.visibleNavLinks()) {
            String txt = link.getText() == null ? "" : link.getText().toLowerCase();
            String href = link.getDomAttribute("href");
            if (txt.contains(f) || (href != null && href.toLowerCase().contains(f))) {
                m.el().scrollIntoView(link);
                m.el().jsClick(link);
                return;
            }
        }
        WebElement fallback = home().waits().untilVisible(ServicesSection.SERVICES_HEADING);
        home().el().scrollIntoView(fallback);
    }

    private static String report(String detail, HomePage p) {
        return detail + " url='" + p.currentUrl() + "', title='" + p.title() + "'.";
    }
}
