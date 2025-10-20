package com.autostream;

import com.autostream.services.AutoStreamService;
import com.autostream.utils.ConsoleColors;

public class Main {
    public static void main(String[] args) {
        System.out.println(ConsoleColors.BLUE_BOLD +
                "╔══════════════════════════════════════════════════════════════╗\n" +
                "║          STREAM API - АВТОТЕМАТИКА v1.0                    ║\n" +
                "║                ЛАБОРАТОРНАЯ РАБОТА 4                       ║\n" +
                "╚══════════════════════════════════════════════════════════════╝" +
                ConsoleColors.RESET);

        AutoStreamService service = new AutoStreamService();
        service.showMenu();
        service.close();

        System.out.println(ConsoleColors.GREEN +
                "Программа завершена. Спасибо за использование!" + ConsoleColors.RESET);
    }
}