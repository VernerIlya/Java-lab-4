package com.autostream.utils;

import java.util.List;
import java.util.Map;

public class TableFormatter {

    public static void printCarTable(List<String> cars) {
        if (cars.isEmpty()) {
            System.out.println(ConsoleColors.YELLOW + "Нет данных для отображения" + ConsoleColors.RESET);
            return;
        }

        System.out.println(ConsoleColors.CYAN + "┌─────────────────────────────────────────────────────┐" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.CYAN + "│" + ConsoleColors.YELLOW_BOLD + "                 ФИЛЬТРОВАННЫЕ АВТОМОБИЛИ              " + ConsoleColors.CYAN + "│" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.CYAN + "├─────────────────────────────────────────────────────┤" + ConsoleColors.RESET);

        for (int i = 0; i < cars.size(); i++) {
            System.out.printf(ConsoleColors.CYAN + "│" + ConsoleColors.WHITE + " %d. %-50s " + ConsoleColors.CYAN + "│\n",
                    i + 1, cars.get(i));
        }

        System.out.println(ConsoleColors.CYAN + "└─────────────────────────────────────────────────────┘" + ConsoleColors.RESET);
    }

    public static void printShowroomTable(List<String> cars) {
        if (cars.isEmpty()) {
            System.out.println(ConsoleColors.YELLOW + "Нет данных для отображения" + ConsoleColors.RESET);
            return;
        }

        System.out.println(ConsoleColors.GREEN + "┌─────────────────────────────────────────────────────┐" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.GREEN + "│" + ConsoleColors.YELLOW_BOLD + "                ТОП-3 SUV В АВТОСАЛОНЕ               " + ConsoleColors.GREEN + "│" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.GREEN + "├─────────────────────────────────────────────────────┤" + ConsoleColors.RESET);

        for (int i = 0; i < cars.size(); i++) {
            String medal = "";
            switch (i) {
                case 0: medal = "🥇 "; break;
                case 1: medal = "🥈 "; break;
                case 2: medal = "🥉 "; break;
            }
            System.out.printf(ConsoleColors.GREEN + "│" + ConsoleColors.WHITE + " %s%-47s " + ConsoleColors.GREEN + "│\n",
                    medal, cars.get(i));
        }

        System.out.println(ConsoleColors.GREEN + "└─────────────────────────────────────────────────────┘" + ConsoleColors.RESET);
    }

    public static void printOrdersTable(Map<String, Double> orders) {
        if (orders.isEmpty()) {
            System.out.println(ConsoleColors.YELLOW + "Нет данных для отображения" + ConsoleColors.RESET);
            return;
        }

        System.out.println(ConsoleColors.PURPLE + "┌─────────────────────────────────────────────────────┐" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.PURPLE + "│" + ConsoleColors.YELLOW_BOLD + "           ЗАКАЗЫ С ЗАПЧАСТЯМИ ДВИГАТЕЛЯ            " + ConsoleColors.PURPLE + "│" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.PURPLE + "├──────────────────────────┬──────────────────────────┤" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.PURPLE + "│" + ConsoleColors.CYAN_BOLD + "         Клиент         " +
                ConsoleColors.PURPLE + "│" + ConsoleColors.CYAN_BOLD + "     Общая стоимость     " + ConsoleColors.PURPLE + "│" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.PURPLE + "├──────────────────────────┼──────────────────────────┤" + ConsoleColors.RESET);

        orders.forEach((client, total) -> {
            System.out.printf(ConsoleColors.PURPLE + "│" + ConsoleColors.WHITE + " %-24s " +
                            ConsoleColors.PURPLE + "│" + ConsoleColors.WHITE + " %-24.2f " + ConsoleColors.PURPLE + "│\n",
                    client, total);
        });

        System.out.println(ConsoleColors.PURPLE + "└──────────────────────────┴──────────────────────────┘" + ConsoleColors.RESET);
    }

    public static void printPartsTable(List<String> parts) {
        if (parts.isEmpty()) {
            System.out.println(ConsoleColors.YELLOW + "Нет данных для отображения" + ConsoleColors.RESET);
            return;
        }

        System.out.println(ConsoleColors.BLUE + "┌─────────────────────────────────────────────────────┐" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + "│" + ConsoleColors.YELLOW_BOLD + "           ДОРОГИЕ ЗАПЧАСТИ В НАЛИЧИИ               " + ConsoleColors.BLUE + "│" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.BLUE + "├─────────────────────────────────────────────────────┤" + ConsoleColors.RESET);

        for (int i = 0; i < parts.size(); i++) {
            System.out.printf(ConsoleColors.BLUE + "│" + ConsoleColors.WHITE + " %d. %-50s " + ConsoleColors.BLUE + "│\n",
                    i + 1, parts.get(i));
        }

        System.out.println(ConsoleColors.BLUE + "└─────────────────────────────────────────────────────┘" + ConsoleColors.RESET);
    }

    public static void printClientsTable(List<String> clients) {
        if (clients.isEmpty()) {
            System.out.println(ConsoleColors.YELLOW + "Нет данных для отображения" + ConsoleColors.RESET);
            return;
        }

        System.out.println(ConsoleColors.YELLOW + "┌─────────────────────────────────────────────────────┐" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.YELLOW + "│" + ConsoleColors.YELLOW_BOLD + "          КЛИЕНТЫ С БОЛЬШИМИ ЗАКАЗАМИ              " + ConsoleColors.YELLOW + "│" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.YELLOW + "├─────────────────────────────────────────────────────┤" + ConsoleColors.RESET);

        for (int i = 0; i < clients.size(); i++) {
            String rank = "";
            switch (i) {
                case 0: rank = "👑 "; break;
                case 1: rank = "⭐ "; break;
                case 2: rank = "🔸 "; break;
                default: rank = "• ";
            }
            System.out.printf(ConsoleColors.YELLOW + "│" + ConsoleColors.WHITE + " %s%-47s " + ConsoleColors.YELLOW + "│\n",
                    rank, clients.get(i));
        }

        System.out.println(ConsoleColors.YELLOW + "└─────────────────────────────────────────────────────┘" + ConsoleColors.RESET);
    }
}