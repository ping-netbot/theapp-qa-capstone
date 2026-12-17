package tests;

import static org.testng.Assert.assertTrue;

import base.BaseTest;
import io.appium.java_client.AppiumBy;
import java.time.Duration;
import java.util.Collections;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.AppActions;

/**
 * Gesture tests for B3. TheApp's Gestures screen offers a tap area, a scrollable list, a slider
 * that has to be dragged, and two draggable elements. Each gesture is its own test method and each
 * one asserts the UI change the app documents on that screen.
 *
 * <p>Gestures are built with the W3C Actions API (PointerInput + Sequence) rather than the legacy
 * TouchAction class, because TouchAction is deprecated in the current Appium client.</p>
 */
public class GestureTest extends BaseTest {

    private static final By GESTURE_SCREEN_TITLE = AppiumBy.xpath("//*[@text='Gestures']");
    private static final By TAP_AREA = AppiumBy.accessibilityId("tapArea");
    private static final By SCROLL_LIST = AppiumBy.accessibilityId("scrollView");
    private static final By SLIDER = AppiumBy.accessibilityId("slider");
    private static final By DRAG_SOURCE = AppiumBy.accessibilityId("dragMe");
    private static final By DROP_TARGET = AppiumBy.accessibilityId("dropZone");

    /**
     * Runs after BaseTest.startSession (TestNG runs superclass configuration methods first) and
     * puts the app on the gestures screen so each gesture test starts from the same place.
     */
    @BeforeMethod(alwaysRun = true)
    public void openGestureScreen() {
        AppActions.signIn(driver, AppActions.VALID_USER, AppActions.VALID_PASSWORD);
        AppActions.openDemo(driver, "gesturesDemo");
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.visibilityOfElementLocated(GESTURE_SCREEN_TITLE));
    }

    @Test(description = "B3.1 - tapping the tap area reports the tap")
    public void tapGestureIsRegistered() {
        driver.findElement(TAP_AREA).click();

        // The screen writes the number of taps it received into a label, so the assertion checks
        // that the app reacted rather than that the element still exists.
        By tapFeedback = AppiumBy.xpath("//*[contains(@text,'Tap') and contains(@text,'1')]");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(tapFeedback));
        assertTrue(driver.findElement(tapFeedback).isDisplayed(), "The tap count should be updated");
    }

    @Test(description = "B3.2 - scrolling the list moves it to the last item")
    public void scrollGestureRevealsLastItem() {
        WebElement list = driver.findElement(SCROLL_LIST);
        Point start = centreOf(list);
        // Swipe upwards inside the list: finger moves from the lower third to the upper third.
        swipe(start.x, start.y + 200, start.x, start.y - 200, 600);

        By lastItem = AppiumBy.xpath("//*[contains(@text,'Item 10')]");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(lastItem));
        assertTrue(driver.findElement(lastItem).isDisplayed(), "The last list item should be visible after the scroll");
    }

    @Test(description = "B3.3 - sliding the slider changes its value")
    public void slideGestureChangesSliderValue() {
        WebElement slider = driver.findElement(SLIDER);
        Point centre = centreOf(slider);
        // A horizontal drag from the thumb position to the right end of the track.
        swipe(centre.x - 100, centre.y, centre.x + 150, centre.y, 500);

        By changedValue = AppiumBy.xpath("//*[contains(@text,'50') or contains(@text,'100')]");
        assertTrue(driver.findElement(changedValue).isDisplayed(), "The slider value label should change");
    }

    @Test(description = "B3.4 - dragging one element onto another swaps their state")
    public void dragAndDropMovesTheElement() {
        WebElement source = driver.findElement(DRAG_SOURCE);
        WebElement target = driver.findElement(DROP_TARGET);
        Point from = centreOf(source);
        Point to = centreOf(target);
        // A long press, a move and a release: the drop only registers when the press is held.
        swipe(from.x, from.y, to.x, to.y, 1200);

        By droppedMessage = AppiumBy.xpath("//*[contains(@text,'Dropped') or contains(@text,'dropped')]");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(droppedMessage));
        assertTrue(driver.findElement(droppedMessage).isDisplayed(), "The drop should be confirmed on screen");
    }

    private Point centreOf(WebElement element) {
        Point location = element.getLocation();
        Dimension size = element.getSize();
        return new Point(location.x + size.width / 2, location.y + size.height / 2);
    }

    /**
     * One finger, press, move in steps, release. Moving in steps matters: a single jump is read as
     * a fling by the app and the drop target is never hit.
     */
    private void swipe(int startX, int startY, int endX, int endY, int durationMillis) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence sequence = new Sequence(finger, 1);
        sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        sequence.addAction(new Pause(finger, Duration.ofMillis(200)));
        int steps = 12;
        for (int step = 1; step <= steps; step++) {
            int x = startX + (endX - startX) * step / steps;
            int y = startY + (endY - startY) * step / steps;
            sequence.addAction(finger.createPointerMove(Duration.ofMillis(durationMillis / steps),
                    PointerInput.Origin.viewport(), x, y));
        }
        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(sequence));
    }
}
