package com.mt;

public class Main {
    public static void main(String[] args) {
        MTApplication MTApplication = null;

        try {
            MTApplication = new MTApplication();
            System.out.println("Media Tracker initialized successfully.");
        } catch (Exception e) {
            System.err.println(
                    "Application startup failed: " + e.getMessage()
            );
        } finally {
            if (MTApplication != null) {
                MTApplication.shutdown();
            }
        }
    }
}
