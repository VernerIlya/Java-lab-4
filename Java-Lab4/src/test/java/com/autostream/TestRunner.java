package com.autostream;

import com.autostream.services.AutoStreamService;
import com.autostream.utils.ConsoleColors;

public class TestRunner {
    public static void main(String[] args) {
        System.out.println(ConsoleColors.RED_BOLD +
                "╔══════════════════════════════════════════════════════════════╗\n" +
                "║                ТЕСТОВЫЙ ЗАПУСК ПРОГРАММЫ                    ║\n" +
                "║              STREAM API - АВТОТЕМАТИКА                     ║\n" +
                "║                  ЛАБОРАТОРНАЯ РАБОТА 4                     ║\n" +
                "╚══════════════════════════════════════════════════════════════╝" +
                ConsoleColors.RESET);

        AutoStreamService service = new AutoStreamService();

        // Запуск всех тестов
        service.runAllTests();

        System.out.println(ConsoleColors.GREEN_BOLD +
                "\n✓ Все тесты завершены успешно!" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.YELLOW +
                "Запуск интерактивного меню..." + ConsoleColors.RESET);

        // Запуск меню
        service.showMenu();
        service.close();
    }
}