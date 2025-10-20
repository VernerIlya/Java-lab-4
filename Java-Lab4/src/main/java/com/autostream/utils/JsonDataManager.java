package com.autostream.utils;

import com.autostream.models.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JsonDataManager {
    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
            .create();

    private static final String DATA_DIR = "data/";

    // Сохранение данных в JSON файлы
    public static void saveCars(List<Car> cars) throws IOException {
        saveToJson(cars, "cars.json");
    }

    public static void saveShowroomCars(List<CarInShowroom> cars) throws IOException {
        saveToJson(cars, "showroom_cars.json");
    }

    public static void saveAutoParts(List<AutoPart> parts) throws IOException {
        saveToJson(parts, "auto_parts.json");
    }

    public static void saveAutoPartOrders(List<AutoPartOrder> orders) throws IOException {
        saveToJson(orders, "auto_part_orders.json");
    }

    public static void saveServiceClients(List<ServiceClient> clients) throws IOException {
        saveToJson(clients, "service_clients.json");
    }

    // Загрузка данных из JSON файлов
    public static List<Car> loadCars() throws IOException {
        return loadFromJson("cars.json", new TypeToken<List<Car>>(){}.getType());
    }

    public static List<CarInShowroom> loadShowroomCars() throws IOException {
        return loadFromJson("showroom_cars.json", new TypeToken<List<CarInShowroom>>(){}.getType());
    }

    public static List<AutoPart> loadAutoParts() throws IOException {
        return loadFromJson("auto_parts.json", new TypeToken<List<AutoPart>>(){}.getType());
    }

    public static List<AutoPartOrder> loadAutoPartOrders() throws IOException {
        return loadFromJson("auto_part_orders.json", new TypeToken<List<AutoPartOrder>>(){}.getType());
    }

    public static List<ServiceClient> loadServiceClients() throws IOException {
        return loadFromJson("service_clients.json", new TypeToken<List<ServiceClient>>(){}.getType());
    }

    // Вспомогательные методы
    private static <T> void saveToJson(List<T> data, String filename) throws IOException {
        createDataDir();
        try (FileWriter writer = new FileWriter(DATA_DIR + filename)) {
            gson.toJson(data, writer);
        }
    }

    private static <T> List<T> loadFromJson(String filename, Type type) throws IOException {
        createDataDir();
        File file = new File(DATA_DIR + filename);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (FileReader reader = new FileReader(file)) {
            return gson.fromJson(reader, type);
        }
    }

    private static void createDataDir() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    // Создание тестовых данных
    public static void createSampleData() throws IOException {
        // Автомобили
        List<Car> cars = Arrays.asList(
                new Car("Toyota", "Camry", 2005, "2.4L V4", 85, 75),
                new Car("Toyota", "Corolla", 2005, "1.8L V4", 78, 82),
                new Car("Toyota", "RAV4", 2015, "2.5L V4", 88, 85),
                new Car("Honda", "Civic", 2012, "1.8L V4", 82, 80),
                new Car("Honda", "Accord", 2008, "2.4L V4", 79, 76),
                new Car("Honda", "CR-V", 2018, "2.0L V4", 90, 88),
                new Car("BMW", "X5", 2010, "3.0L V6", 92, 85),
                new Car("BMW", "3 Series", 2015, "2.0L V4", 87, 83),
                new Car("BMW", "5 Series", 2012, "3.0L V6", 89, 86),
                new Car("Audi", "A4", 2016, "2.0L V4", 84, 82),
                new Car("Audi", "A6", 2014, "3.0L V6", 91, 87),
                new Car("Audi", "Q5", 2019, "2.0L V4", 86, 84),
                new Car("Mercedes", "C-Class", 2013, "2.0L V4", 83, 81),
                new Car("Mercedes", "E-Class", 2011, "3.0L V6", 88, 85),
                new Car("Ford", "Focus", 2009, "1.6L V4", 76, 78),
                new Car("Ford", "Mondeo", 2014, "2.0L V4", 81, 79),
                new Car("Ford", "Kuga", 2017, "2.0L V4", 85, 83),
                new Car("Volkswagen", "Golf", 2012, "1.4L V4", 79, 80),
                new Car("Volkswagen", "Passat", 2015, "2.0L V4", 84, 82),
                new Car("Volkswagen", "Tiguan", 2018, "2.0L V4", 87, 85),
                new Car("Lada", "Vesta", 2017, "1.6L V4", 65, 72),
                new Car("Lada", "Granta", 2015, "1.6L V4", 62, 70),
                new Car("Kia", "Rio", 2016, "1.4L V4", 77, 78),
                new Car("Kia", "Sportage", 2019, "2.0L V4", 86, 84),
                new Car("Hyundai", "Solaris", 2014, "1.6L V4", 75, 77),
                new Car("Hyundai", "Tucson", 2018, "2.0L V4", 84, 82),
                new Car("Nissan", "Qashqai", 2017, "2.0L V4", 83, 81),
                new Car("Nissan", "X-Trail", 2015, "2.5L V4", 85, 83),
                new Car("Mazda", "CX-5", 2018, "2.5L V4", 89, 86),
                new Car("Mazda", "6", 2016, "2.5L V4", 87, 84)
        );
        saveCars(cars);

        // Автомобили в автосалоне
        List<CarInShowroom> showroomCars = Arrays.asList(
                new CarInShowroom("Toyota", "RAV4", 2023, 2500000, "SUV"),
                new CarInShowroom("Toyota", "Camry", 2024, 2200000, "Sedan"),
                new CarInShowroom("Toyota", "Highlander", 2023, 3500000, "SUV"),
                new CarInShowroom("Honda", "CR-V", 2024, 2800000, "SUV"),
                new CarInShowroom("Honda", "Accord", 2023, 2300000, "Sedan"),
                new CarInShowroom("BMW", "X5", 2024, 5500000, "SUV"),
                new CarInShowroom("BMW", "X3", 2023, 4200000, "SUV"),
                new CarInShowroom("BMW", "3 Series", 2024, 3800000, "Sedan"),
                new CarInShowroom("Audi", "Q7", 2023, 6000000, "SUV"),
                new CarInShowroom("Audi", "Q5", 2024, 4500000, "SUV"),
                new CarInShowroom("Audi", "A6", 2023, 4800000, "Sedan"),
                new CarInShowroom("Mercedes", "GLE", 2024, 5800000, "SUV"),
                new CarInShowroom("Mercedes", "E-Class", 2023, 5200000, "Sedan"),
                new CarInShowroom("Ford", "Kuga", 2022, 1800000, "SUV"),
                new CarInShowroom("Ford", "Explorer", 2023, 3200000, "SUV"),
                new CarInShowroom("Volkswagen", "Tiguan", 2024, 2400000, "SUV"),
                new CarInShowroom("Volkswagen", "Touareg", 2023, 3800000, "SUV"),
                new CarInShowroom("Kia", "Sportage", 2024, 2400000, "SUV"),
                new CarInShowroom("Kia", "Sorento", 2023, 2900000, "SUV"),
                new CarInShowroom("Hyundai", "Tucson", 2023, 2200000, "SUV"),
                new CarInShowroom("Hyundai", "Santa Fe", 2024, 2700000, "SUV"),
                new CarInShowroom("Nissan", "X-Trail", 2023, 2600000, "SUV"),
                new CarInShowroom("Nissan", "Qashqai", 2024, 2300000, "SUV"),
                new CarInShowroom("Mazda", "CX-5", 2024, 2500000, "SUV"),
                new CarInShowroom("Mazda", "CX-9", 2023, 3300000, "SUV")
        );
        saveShowroomCars(showroomCars);

        // Автозапчасти
        List<AutoPart> autoParts = Arrays.asList(
                new AutoPart("Турбина Garrett", "двигатель", 45000, 2),
                new AutoPart("Генератор Bosch", "электрика", 8000, 0),
                new AutoPart("АКПП Aisin", "трансмиссия", 120000, 1),
                new AutoPart("Топливный насос", "двигатель", 7500, 3),
                new AutoPart("Стартер Mitsubishi", "электрика", 4800, 5),
                new AutoPart("Распредвал", "двигатель", 25000, 1),
                new AutoPart("Тормозные диски Brembo", "тормоза", 6000, 8),
                new AutoPart("Свечи зажигания NGK", "двигатель", 1200, 15),
                new AutoPart("Воздушный фильтр", "фильтры", 800, 12),
                new AutoPart("Масляный фильтр", "фильтры", 500, 20),
                new AutoPart("Топливный фильтр", "фильтры", 900, 10),
                new AutoPart("Амортизатор KYB", "подвеска", 4500, 6),
                new AutoPart("Пружина подвески", "подвеска", 3200, 4),
                new AutoPart("Ремень ГРМ", "двигатель", 3500, 7),
                new AutoPart("Ролик натяжителя", "двигатель", 1800, 5),
                new AutoPart("Термостат", "охлаждение", 2200, 3),
                new AutoPart("Радиатор охлаждения", "охлаждение", 8500, 2),
                new AutoPart("Компрессор кондиционера", "кондиционер", 15000, 1),
                new AutoPart("Конденсатор кондиционера", "кондиционер", 7200, 2),
                new AutoPart("Фара передняя", "оптика", 12500, 3),
                new AutoPart("Фонарь задний", "оптика", 6800, 4),
                new AutoPart("Аккумулятор Varta", "электрика", 9500, 6),
                new AutoPart("Трос стояночного тормоза", "тормоза", 1500, 8),
                new AutoPart("Тормозной суппорт", "тормоза", 8200, 2),
                new AutoPart("Сцепление LUK", "трансмиссия", 18500, 3)
        );
        saveAutoParts(autoParts);

        // Заказы автозапчастей
        List<AutoPartOrder> autoPartOrders = createAutoPartOrders(autoParts);
        saveAutoPartOrders(autoPartOrders);

        // Клиенты сервиса
        List<ServiceClient> serviceClients = createServiceClients();
        saveServiceClients(serviceClients);

        System.out.println(ConsoleColors.GREEN + "✓ Тестовые данные успешно созданы!" + ConsoleColors.RESET);
    }

    private static List<AutoPartOrder> createAutoPartOrders(List<AutoPart> parts) {
        return Arrays.asList(
                new AutoPartOrder("Иванов Иван Иванович", LocalDate.now().minusDays(10),
                        Arrays.asList(parts.get(0), parts.get(3), parts.get(7))),
                new AutoPartOrder("Петров Петр Петрович", LocalDate.now().minusMonths(2),
                        Arrays.asList(parts.get(6))),
                new AutoPartOrder("Сидоров Сергей Васильевич", LocalDate.now().minusDays(5),
                        Arrays.asList(parts.get(5), parts.get(3), parts.get(11))),
                new AutoPartOrder("Кузнецов Алексей Дмитриевич", LocalDate.now().minusDays(15),
                        Arrays.asList(parts.get(2), parts.get(0), parts.get(14))),
                new AutoPartOrder("Новикова Мария Сергеевна", LocalDate.now().minusDays(3),
                        Arrays.asList(parts.get(8), parts.get(9), parts.get(10))),
                new AutoPartOrder("Васильев Дмитрий Олегович", LocalDate.now().minusDays(20),
                        Arrays.asList(parts.get(12), parts.get(13), parts.get(15))),
                new AutoPartOrder("Смирнова Анна Викторовна", LocalDate.now().minusDays(7),
                        Arrays.asList(parts.get(16), parts.get(17))),
                new AutoPartOrder("Попов Игорь Николаевич", LocalDate.now().minusDays(12),
                        Arrays.asList(parts.get(18), parts.get(19), parts.get(20))),
                new AutoPartOrder("Федоров Максим Андреевич", LocalDate.now().minusDays(25),
                        Arrays.asList(parts.get(21), parts.get(22))),
                new AutoPartOrder("Морозова Екатерина Павловна", LocalDate.now().minusDays(8),
                        Arrays.asList(parts.get(23), parts.get(24), parts.get(7)))
        );
    }

    private static List<ServiceClient> createServiceClients() {
        return Arrays.asList(
                new ServiceClient("Иванов Иван Иванович", "ivanov@mail.ru",
                        Arrays.asList(
                                new ServiceOrder(LocalDate.now().minusDays(5), "диагностика", 5000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(3), "ремонт", 45000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(20), "ТО", 20000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(25), "замена масла", 3000, 1)
                        )),
                new ServiceClient("Петров Петр Петрович", "petrov@gmail.com",
                        Arrays.asList(
                                new ServiceOrder(LocalDate.now().minusDays(10), "ТО", 15000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(8), "диагностика", 5000, 2),
                                new ServiceOrder(LocalDate.now().minusDays(12), "ремонт", 30000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(15), "шиномонтаж", 4000, 1)
                        )),
                new ServiceClient("Сидоров Сергей Васильевич", "sidorov@yandex.ru",
                        Arrays.asList(
                                new ServiceOrder(LocalDate.now().minusMonths(2), "ремонт", 30000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(5), "диагностика", 5000, 1)
                        )),
                new ServiceClient("Кузнецов Алексей Дмитриевич", "kuznetsov@mail.ru",
                        Arrays.asList(
                                new ServiceOrder(LocalDate.now().minusDays(7), "диагностика", 5000, 3),
                                new ServiceOrder(LocalDate.now().minusDays(5), "ремонт", 60000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(3), "ТО", 25000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(1), "чистка инжектора", 8000, 1)
                        )),
                new ServiceClient("Новикова Мария Сергеевна", "novikova@mail.ru",
                        Arrays.asList(
                                new ServiceOrder(LocalDate.now().minusDays(2), "диагностика", 5000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(4), "замена тормозов", 12000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(6), "ТО", 18000, 1)
                        )),
                new ServiceClient("Васильев Дмитрий Олегович", "vasilev@gmail.com",
                        Arrays.asList(
                                new ServiceOrder(LocalDate.now().minusDays(9), "ремонт", 35000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(11), "диагностика", 5000, 2),
                                new ServiceOrder(LocalDate.now().minusDays(13), "замена свечей", 3000, 1)
                        )),
                new ServiceClient("Смирнова Анна Викторовна", "smirnova@yandex.ru",
                        Arrays.asList(
                                new ServiceOrder(LocalDate.now().minusDays(14), "ТО", 22000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(16), "диагностика", 5000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(18), "ремонт", 28000, 1)
                        )),
                new ServiceClient("Попов Игорь Николаевич", "popov@mail.ru",
                        Arrays.asList(
                                new ServiceOrder(LocalDate.now().minusDays(19), "диагностика", 5000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(21), "ремонт", 42000, 1)
                        )),
                new ServiceClient("Федоров Максим Андреевич", "fedorov@gmail.com",
                        Arrays.asList(
                                new ServiceOrder(LocalDate.now().minusDays(22), "ТО", 19000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(24), "диагностика", 5000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(26), "ремонт", 38000, 1)
                        )),
                new ServiceClient("Морозова Екатерина Павловна", "morozova@yandex.ru",
                        Arrays.asList(
                                new ServiceOrder(LocalDate.now().minusDays(27), "диагностика", 5000, 2),
                                new ServiceOrder(LocalDate.now().minusDays(29), "ремонт", 55000, 1),
                                new ServiceOrder(LocalDate.now().minusDays(31), "ТО", 21000, 1)
                        ))
        );
    }
}