package com.autostream.services;

import com.autostream.models.*;
import com.autostream.utils.ConsoleColors;
import com.autostream.utils.JsonDataManager;
import com.autostream.utils.TableFormatter;

import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class AutoStreamService {
    private List<Car> cars;
    private List<CarInShowroom> showroomCars;
    private List<AutoPartOrder> autoPartOrders;
    private List<AutoPart> autoParts;
    private List<ServiceClient> serviceClients;

    private Scanner scanner;

    public AutoStreamService() {
        this.scanner = new Scanner(System.in);
        loadData();
    }

    private void loadData() {
        try {
            // Попытка загрузить данные из файлов
            cars = JsonDataManager.loadCars();
            showroomCars = JsonDataManager.loadShowroomCars();
            autoParts = JsonDataManager.loadAutoParts();
            autoPartOrders = JsonDataManager.loadAutoPartOrders();
            serviceClients = JsonDataManager.loadServiceClients();

            // Если файлы пустые, создаем тестовые данные
            if (cars.isEmpty() || showroomCars.isEmpty() || autoParts.isEmpty() ||
                    autoPartOrders.isEmpty() || serviceClients.isEmpty()) {
                System.out.println(ConsoleColors.YELLOW + "Создание тестовых данных..." + ConsoleColors.RESET);
                JsonDataManager.createSampleData();

                // Перезагружаем данные
                cars = JsonDataManager.loadCars();
                showroomCars = JsonDataManager.loadShowroomCars();
                autoParts = JsonDataManager.loadAutoParts();
                autoPartOrders = JsonDataManager.loadAutoPartOrders();
                serviceClients = JsonDataManager.loadServiceClients();
            }

            System.out.println(ConsoleColors.GREEN + "✓ Данные успешно загружены:" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.WHITE + "  • Автомобили: " + cars.size() + " шт.");
            System.out.println("  • Авто в салоне: " + showroomCars.size() + " шт.");
            System.out.println("  • Автозапчасти: " + autoParts.size() + " шт.");
            System.out.println("  • Заказы запчастей: " + autoPartOrders.size() + " шт.");
            System.out.println("  • Клиенты сервиса: " + serviceClients.size() + " шт." + ConsoleColors.RESET);

        } catch (IOException e) {
            System.out.println(ConsoleColors.RED + "Ошибка загрузки данных: " + e.getMessage() + ConsoleColors.RESET);
            // Создаем пустые списки в случае ошибки
            cars = new ArrayList<>();
            showroomCars = new ArrayList<>();
            autoParts = new ArrayList<>();
            autoPartOrders = new ArrayList<>();
            serviceClients = new ArrayList<>();
        }
    }

    // Сохранение всех данных
    private void saveAllData() {
        try {
            JsonDataManager.saveCars(cars);
            JsonDataManager.saveShowroomCars(showroomCars);
            JsonDataManager.saveAutoParts(autoParts);
            JsonDataManager.saveAutoPartOrders(autoPartOrders);
            JsonDataManager.saveServiceClients(serviceClients);
            System.out.println(ConsoleColors.GREEN + "✓ Все данные сохранены!" + ConsoleColors.RESET);
        } catch (IOException e) {
            System.out.println(ConsoleColors.RED + "Ошибка сохранения данных: " + e.getMessage() + ConsoleColors.RESET);
        }
    }

    // Задача 1: Фильтрация автомобилей
    public void task1FilterCars() {
        System.out.println(ConsoleColors.CYAN_BOLD + "\n=== ЗАДАЧА 1: ФИЛЬТРАЦИЯ АВТОМОБИЛЕЙ ===" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.YELLOW + "Критерии: возраст >15 лет, оценка двигателя или ходовой >80" + ConsoleColors.RESET);

        List<String> result = cars.stream()
                .filter(car -> car.getAge() > 15)
                .filter(car -> car.getEngineScore() > 80 || car.getChassisScore() > 80)
                .sorted(Comparator.comparing(Car::getBrand))
                .map(Car::toString)
                .collect(Collectors.toList());

        TableFormatter.printCarTable(result);
        System.out.println(ConsoleColors.CYAN + "Найдено автомобилей: " + result.size() + ConsoleColors.RESET);
    }

    // Задача 2: Фильтрация автомобилей в автосалоне
    public void task2FilterShowroomCars() {
        System.out.println(ConsoleColors.GREEN_BOLD + "\n=== ЗАДАЧА 2: ФИЛЬТРАЦИЯ АВТОМОБИЛЕЙ В АВТОСАЛОНЕ ===" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.YELLOW + "Критерии: цена >1 млн, тип кузова SUV, топ-3 самых новых" + ConsoleColors.RESET);

        List<String> result = showroomCars.stream()
                .filter(car -> car.getPrice() > 1000000)
                .filter(car -> "SUV".equals(car.getBodyType()))
                .sorted(Comparator.comparing(CarInShowroom::getYear).reversed())
                .limit(3)
                .map(car -> car.getBrand() + " " + car.getModel() + " (" + car.getYear() + ") - " +
                        String.format("%,d", car.getPrice()) + " руб.")
                .collect(Collectors.toList());

        TableFormatter.printShowroomTable(result);
    }

    // Задача 3: Обработка заказов на автозапчасти
    public void task3ProcessAutoPartOrders() {
        System.out.println(ConsoleColors.PURPLE_BOLD + "\n=== ЗАДАЧА 3: ОБРАБОТКА ЗАКАЗОВ НА АВТОЗАПЧАСТИ ===" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.YELLOW + "Критерии: заказы за последний месяц, содержащие запчасти двигателя" + ConsoleColors.RESET);

        LocalDate lastMonth = LocalDate.now().minusMonths(1);

        Map<String, Double> result = autoPartOrders.stream()
                .filter(order -> order.getOrderDate().isAfter(lastMonth))
                .filter(order -> order.getParts().stream()
                        .anyMatch(part -> "двигатель".equals(part.getCategory())))
                .collect(Collectors.groupingBy(
                        AutoPartOrder::getClientName,
                        Collectors.summingDouble(AutoPartOrder::getTotalCost)
                ));

        TableFormatter.printOrdersTable(result);
        System.out.println(ConsoleColors.PURPLE + "Найдено заказов: " + result.size() + ConsoleColors.RESET);
    }

    // Задача 4: Фильтрация автозапчастей
    public void task4FilterAutoParts() {
        System.out.println(ConsoleColors.BLUE_BOLD + "\n=== ЗАДАЧА 4: ФИЛЬТРАЦИЯ АВТОЗАПЧАСТЕЙ ===" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.YELLOW + "Критерии: цена >5000 руб, в наличии, сортировка по количеству" + ConsoleColors.RESET);

        List<String> result = autoParts.stream()
                .filter(part -> part.getPrice() > 5000)
                .filter(part -> part.getQuantity() > 0)
                .sorted(Comparator.comparing(AutoPart::getQuantity))
                .map(AutoPart::toString)
                .collect(Collectors.toList());

        TableFormatter.printPartsTable(result);
        System.out.println(ConsoleColors.BLUE + "Найдено запчастей: " + result.size() + ConsoleColors.RESET);
    }

    // Задача 5: Обработка клиентов автосервиса
    public void task5ProcessServiceClients() {
        System.out.println(ConsoleColors.YELLOW_BOLD + "\n=== ЗАДАЧА 5: ОБРАБОТКА КЛИЕНТОВ АВТОСЕРВИСА ===" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.YELLOW + "Критерии: общая сумма заказов >50к за месяц, +15% к диагностике" + ConsoleColors.RESET);

        LocalDate lastMonth = LocalDate.now().minusMonths(1);
        LocalDate twoWeeksAgo = LocalDate.now().minusWeeks(2);

        List<String> result = serviceClients.stream()
                .filter(client -> {
                    double totalLastMonth = client.getOrders().stream()
                            .filter(order -> order.getDate().isAfter(lastMonth))
                            .mapToDouble(order -> {
                                if ("диагностика".equals(order.getServiceType()) &&
                                        order.getDate().isAfter(twoWeeksAgo)) {
                                    return order.getCost() * order.getQuantity() * 1.15;
                                }
                                return order.getCost() * order.getQuantity();
                            })
                            .sum();
                    return totalLastMonth > 50000;
                })
                .sorted(Comparator.comparingInt(client -> -client.getOrders().size()))
                .map(ServiceClient::getContact)
                .collect(Collectors.toList());

        TableFormatter.printClientsTable(result);
        System.out.println(ConsoleColors.YELLOW + "Найдено клиентов: " + result.size() + ConsoleColors.RESET);
    }

    // Запуск всех тестов
    public void runAllTests() {
        System.out.println(ConsoleColors.RED_BOLD +
                "╔══════════════════════════════════════════════════════════════╗\n" +
                "║                   ЗАПУСК ВСЕХ ТЕСТОВ                        ║\n" +
                "║              STREAM API - АВТОТЕМАТИКА                     ║\n" +
                "╚══════════════════════════════════════════════════════════════╝" +
                ConsoleColors.RESET);

        task1FilterCars();
        task2FilterShowroomCars();
        task3ProcessAutoPartOrders();
        task4FilterAutoParts();
        task5ProcessServiceClients();
    }

    // Меню
    public void showMenu() {
        while (true) {
            printMainMenu();
            int choice = getIntInput("Выберите пункт меню: ");

            switch (choice) {
                case 1:
                    task1FilterCars();
                    break;
                case 2:
                    task2FilterShowroomCars();
                    break;
                case 3:
                    task3ProcessAutoPartOrders();
                    break;
                case 4:
                    task4FilterAutoParts();
                    break;
                case 5:
                    task5ProcessServiceClients();
                    break;
                case 6:
                    runAllTests();
                    break;
                case 7:
                    showDataManagementMenu();
                    break;
                case 8:
                    saveAllData();
                    break;
                case 0:
                    System.out.println(ConsoleColors.GREEN + "Выход из программы..." + ConsoleColors.RESET);
                    saveAllData(); // Автосохранение при выходе
                    return;
                default:
                    System.out.println(ConsoleColors.RED + "Неверный выбор!" + ConsoleColors.RESET);
            }

            if (choice != 0) {
                System.out.println("\n" + ConsoleColors.CYAN + "Нажмите Enter для продолжения..." + ConsoleColors.RESET);
                scanner.nextLine();
            }
        }
    }

    private void printMainMenu() {
        System.out.println(ConsoleColors.BLUE_BOLD +
                "\n╔══════════════════════════════════════════════════════════════╗\n" +
                "║                 ГЛАВНОЕ МЕНЮ - STREAM API                    ║\n" +
                "║                      АВТОТЕМАТИКА                           ║\n" +
                "╠══════════════════════════════════════════════════════════════╣\n" +
                "║ " + ConsoleColors.WHITE_BOLD + "1. Фильтрация автомобилей (старше 15 лет, оценка >80)    " + ConsoleColors.BLUE_BOLD + "║\n" +
                "║ " + ConsoleColors.WHITE_BOLD + "2. Топ-3 SUV в автосалоне (цена >1 млн)                 " + ConsoleColors.BLUE_BOLD + "║\n" +
                "║ " + ConsoleColors.WHITE_BOLD + "3. Заказы с запчастями двигателя (последний месяц)      " + ConsoleColors.BLUE_BOLD + "║\n" +
                "║ " + ConsoleColors.WHITE_BOLD + "4. Дорогие запчасти в наличии (цена >5000)              " + ConsoleColors.BLUE_BOLD + "║\n" +
                "║ " + ConsoleColors.WHITE_BOLD + "5. Клиенты с большими заказами (>50к за месяц)          " + ConsoleColors.BLUE_BOLD + "║\n" +
                "║ " + ConsoleColors.WHITE_BOLD + "6. Запустить все тесты                                  " + ConsoleColors.BLUE_BOLD + "║\n" +
                "║ " + ConsoleColors.WHITE_BOLD + "7. Управление данными                                   " + ConsoleColors.BLUE_BOLD + "║\n" +
                "║ " + ConsoleColors.WHITE_BOLD + "8. Сохранить все данные                                 " + ConsoleColors.BLUE_BOLD + "║\n" +
                "║ " + ConsoleColors.RED_BOLD + "0. Выход                                             " + ConsoleColors.BLUE_BOLD + "║\n" +
                "╚══════════════════════════════════════════════════════════════╝" +
                ConsoleColors.RESET);
    }

    private void showDataManagementMenu() {
        while (true) {
            System.out.println(ConsoleColors.PURPLE_BOLD +
                    "\n╔══════════════════════════════════════════════════════════════╗\n" +
                    "║                 УПРАВЛЕНИЕ ДАННЫМИ                           ║\n" +
                    "╠══════════════════════════════════════════════════════════════╣\n" +
                    "║ " + ConsoleColors.WHITE_BOLD + "1. Показать все автомобили                             " + ConsoleColors.PURPLE_BOLD + "║\n" +
                    "║ " + ConsoleColors.WHITE_BOLD + "2. Показать автомобили в автосалоне                   " + ConsoleColors.PURPLE_BOLD + "║\n" +
                    "║ " + ConsoleColors.WHITE_BOLD + "3. Показать все автозапчасти                          " + ConsoleColors.PURPLE_BOLD + "║\n" +
                    "║ " + ConsoleColors.WHITE_BOLD + "4. Показать все заказы запчастей                      " + ConsoleColors.PURPLE_BOLD + "║\n" +
                    "║ " + ConsoleColors.WHITE_BOLD + "5. Показать всех клиентов сервиса                     " + ConsoleColors.PURPLE_BOLD + "║\n" +
                    "║ " + ConsoleColors.WHITE_BOLD + "6. Пересоздать тестовые данные                        " + ConsoleColors.PURPLE_BOLD + "║\n" +
                    "║ " + ConsoleColors.RED_BOLD + "0. Назад в главное меню                           " + ConsoleColors.PURPLE_BOLD + "║\n" +
                    "╚══════════════════════════════════════════════════════════════╝" +
                    ConsoleColors.RESET);

            int choice = getIntInput("Выберите пункт меню: ");

            switch (choice) {
                case 1:
                    showAllCars();
                    break;
                case 2:
                    showAllShowroomCars();
                    break;
                case 3:
                    showAllAutoParts();
                    break;
                case 4:
                    showAllAutoPartOrders();
                    break;
                case 5:
                    showAllServiceClients();
                    break;
                case 6:
                    recreateTestData();
                    break;
                case 0:
                    return;
                default:
                    System.out.println(ConsoleColors.RED + "Неверный выбор!" + ConsoleColors.RESET);
            }
        }
    }

    private void showAllCars() {
        System.out.println(ConsoleColors.CYAN_BOLD + "\n=== ВСЕ АВТОМОБИЛИ (" + cars.size() + " шт.) ===" + ConsoleColors.RESET);
        cars.forEach(car -> System.out.println(ConsoleColors.WHITE + "• " + car + ConsoleColors.RESET));
    }

    private void showAllShowroomCars() {
        System.out.println(ConsoleColors.GREEN_BOLD + "\n=== АВТОМОБИЛИ В АВТОСАЛОНЕ (" + showroomCars.size() + " шт.) ===" + ConsoleColors.RESET);
        showroomCars.forEach(car -> System.out.println(ConsoleColors.WHITE + "• " + car + ConsoleColors.RESET));
    }

    private void showAllAutoParts() {
        System.out.println(ConsoleColors.BLUE_BOLD + "\n=== ВСЕ АВТОЗАПЧАСТИ (" + autoParts.size() + " шт.) ===" + ConsoleColors.RESET);
        autoParts.forEach(part -> System.out.println(ConsoleColors.WHITE + "• " + part + ConsoleColors.RESET));
    }

    private void showAllAutoPartOrders() {
        System.out.println(ConsoleColors.PURPLE_BOLD + "\n=== ВСЕ ЗАКАЗЫ ЗАПЧАСТЕЙ (" + autoPartOrders.size() + " шт.) ===" + ConsoleColors.RESET);
        autoPartOrders.forEach(order -> {
            System.out.println(ConsoleColors.WHITE + "• " + order + ConsoleColors.RESET);
            order.getParts().forEach(part ->
                    System.out.println(ConsoleColors.WHITE + "  └─ " + part.getName() + " - " + part.getPrice() + " руб. x" + part.getQuantity() + ConsoleColors.RESET));
        });
    }

    private void showAllServiceClients() {
        System.out.println(ConsoleColors.YELLOW_BOLD + "\n=== ВСЕ КЛИЕНТЫ СЕРВИСА (" + serviceClients.size() + " шт.) ===" + ConsoleColors.RESET);
        serviceClients.forEach(client -> {
            System.out.println(ConsoleColors.WHITE + "• " + client + ConsoleColors.RESET);
            client.getOrders().forEach(order ->
                    System.out.println(ConsoleColors.WHITE + "  └─ " + order + ConsoleColors.RESET));
        });
    }

    private void recreateTestData() {
        try {
            System.out.println(ConsoleColors.YELLOW + "Пересоздание тестовых данных..." + ConsoleColors.RESET);
            JsonDataManager.createSampleData();
            loadData(); // Перезагружаем данные
            System.out.println(ConsoleColors.GREEN + "✓ Тестовые данные успешно пересозданы!" + ConsoleColors.RESET);
        } catch (IOException e) {
            System.out.println(ConsoleColors.RED + "Ошибка создания тестовых данных: " + e.getMessage() + ConsoleColors.RESET);
        }
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(ConsoleColors.CYAN + prompt + ConsoleColors.RESET);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(ConsoleColors.RED + "Ошибка! Введите число." + ConsoleColors.RESET);
            }
        }
    }

    public void close() {
        scanner.close();
    }
}