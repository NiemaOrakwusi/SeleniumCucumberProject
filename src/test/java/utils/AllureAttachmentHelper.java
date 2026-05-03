package utils;

import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

public final class AllureAttachmentHelper {
    private AllureAttachmentHelper() {
    }

    public static void attachScreenshotPng(String name, byte[] pngBytes) {
        if (pngBytes == null || pngBytes.length == 0) {
            Allure.addAttachment(name, "text/plain",
                    new ByteArrayInputStream("Screenshot unavailable.".getBytes(StandardCharsets.UTF_8)), ".txt");
            return;
        }
        Allure.addAttachment(name, "image/png", new ByteArrayInputStream(pngBytes), ".png");
    }

    public static void attachNote(String name, String body) {
        byte[] bytes = (body == null ? "" : body).getBytes(StandardCharsets.UTF_8);
        Allure.addAttachment(name, "text/plain", new ByteArrayInputStream(bytes), ".txt");
    }
}
