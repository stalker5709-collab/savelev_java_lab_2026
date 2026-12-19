package ru.itis.studycenter;

import ru.itis.studycenter.config.ApplicationConfig;
import ru.itis.studycenter.presentation.console.ConsoleApplication;

public class Main {
    public static void main(String[] args) {
        ApplicationConfig applicationConfig = new ApplicationConfig();
        ConsoleApplication consoleApplication = applicationConfig.build();
        consoleApplication.run();
    }
}