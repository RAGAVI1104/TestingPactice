package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FramePage;

public class FrameTest extends BaseTest {

    @Test
    public void verifyFrameText() {
        try {
            FramePage frame = new FramePage(driver);

            frame.openFramesPage();

            String text = frame.getTextInsideFrame();

            Assert.assertEquals(
                    text,
                    "This is a sample page",
                    "Frame text mismatch"
            );

        } catch (Exception e) {
            Assert.fail("Frame text test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifyNestedFrameText() {
        try {
            FramePage frame = new FramePage(driver);

            frame.openNestedFramesPage();

            Assert.assertTrue(
                    frame.verifyNestedFrameText(),
                    "Nested frame text not verified"
            );

        } catch (Exception e) {
            Assert.fail("Nested frame test failed due to: " + e.getMessage());
        }
    }

    @Test
    public void verifySwitchBackToMainPage() {
        try {
            FramePage frame = new FramePage(driver);

            frame.openFramePage();

            frame.switchToFrame();

            String text = frame.getFrameText();

            Assert.assertEquals(
                    text,
                    "This is a sample page",
                    "Frame text mismatch before switching back"
            );

            frame.switchBackToMainPage();

            Assert.assertTrue(
                    frame.isMainPageAccessible(),
                    "Main page not accessible after frame switch"
            );

        } catch (Exception e) {
            Assert.fail("Switch back test failed due to: " + e.getMessage());
        }
    }
}