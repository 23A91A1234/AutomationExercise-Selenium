
package com.automation.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenshotUtils {

    public static void captureScreenshot(WebDriver driver, String fileName) {

        File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        try {
            Path destination = Path.of(
                    "screenshots", fileName + ".png"
            );

            Files.createDirectories(destination.getParent());
            Files.copy(source.toPath(), destination);

        } catch (IOException e) {
            throw new RuntimeException("Screenshot could not be saved", e);
        }
    }
}
