package com.kittenandpuppy.system.config;

import com.kittenandpuppy.system.entity.*;
import com.kittenandpuppy.system.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private BusRepository busRepository;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private RouteRepository routeRepository;
    @Autowired
    private TripRepository tripRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        if (!userRepository.existsByEmail("admin@bus.com")) {
            User admin = new User();
            admin.setEmail("admin@bus.com");
            admin.setPassword(passwordEncoder.encode("password123"));
            admin.setFirstName("Администратор");
            admin.setLastName("Системы");
            admin.setCreatedAt(LocalDateTime.now());
            userRepository.save(admin);
        }
        if (!userRepository.existsByEmail("user@bus.com")) {
            User user = new User();
            user.setEmail("user@bus.com");
            user.setPassword(passwordEncoder.encode("password123"));
            user.setFirstName("Пользователь");
            user.setLastName("Иванов");
            user.setCreatedAt(LocalDateTime.now());
            userRepository.save(user);
        }

        if (busRepository.count() > 0) {
            System.out.println("Данные уже есть, загрузка пропущена.");
            return;
        }

        Random random = new Random(42);

        String[] models = {"ЛиАЗ-5292", "МАЗ-203", "НефАЗ-5299", "ПАЗ-3204", "Volgabus-5270", "ЛиАЗ-4292", "КАМАЗ-6282", "Yutong ZK6122H9"};
        int[] capacities = {110, 90, 100, 45, 105, 80, 70, 50};
        String[] letters = {"А", "В", "Е", "К", "М", "Н", "О", "Р", "С", "Т"};

        List<Bus> buses = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            int m = i % models.length;
            String plate = letters[i % letters.length] + String.format("%03d", 100 + i * 7)
                    + letters[(i + 3) % letters.length] + letters[(i + 5) % letters.length] + "01";
            Bus bus = new Bus(plate, models[m], capacities[m], 2012 + random.nextInt(13));
            if (i % 7 == 6) {
                bus.setStatus(BusStatus.MAINTENANCE);
            } else if (i % 19 == 18) {
                bus.setStatus(BusStatus.RETIRED);
            }
            buses.add(bus);
        }
        busRepository.saveAll(buses);

        String[] firstNames = {"Иван", "Сергей", "Алексей", "Дмитрий", "Андрей", "Михаил", "Николай", "Ярослав", "Владимир", "Олег", "Вячеслав", "Максим",
            "Никита", "Кирилл", "Матвей", "Владислав"};
        String[] lastNames = {"Петров", "Смирнов", "Кузнецов", "Попов", "Васильев", "Соколов", "Морозов", "Соловьев", "Крылов", "Березин", "Сорокин", "Громов", "Степанов", "Воронов",
            "Андреев", "Моисеев", "Евсеев", "Масленников", "Варенников", "Носов", "Овсянников", "Козлов"};

        List<Driver> drivers = new ArrayList<>();
        for (int i = 0; i < 25; i++) {
            Driver driver = new Driver();
            driver.setName(firstNames[i % firstNames.length] + " " + lastNames[(i * 3) % lastNames.length]);
            driver.setLicenseNumber("01 0" + (i % 5) + " " + String.format("%06d", 100000 + i * 137));
            driver.setPhone("+7 900 " + String.format("%03d-%02d-%02d", 100 + i, 10 + i, 20 + i));
            drivers.add(driver);
        }
        driverRepository.saveAll(drivers);

        String[][] places = {
                {"Центральный вокзал", "Аэропорт"},
                {"Университет", "ТЦ Жемчужина"},
                {"Северный район", "Красная площадь"},
                {"Южный порт", "Рынок"},
                {"Больница св.Ольги", "Автовокзал"},
                {"Центральный парк", "Стадион Динамо"},
                {"Завод Красный Октябрь", "ЖК Династия"},
                {"Библиотека им. Ленина", "Технопарк"},
                {"Речной вокзал", "Дачный посёлок"},
                {"Цирк", "Музей Науки"},
                {"Школа №12", "Парк Победы"},
                {"Лицей", "8 микрорайон"},
                {"ТРК Альтаир", "Поселок Щедрино"},
                {"Аквапарк", "Площадь Карла Маркса"},
                {"Рынок Черемушки", "Республиканская Больница"},
                {"ЦКЗ", "Инфекционная больница"},
                {"Пивзавод", "Казачий рынок"},
                {"Площадь Ленина", "Новые Черемушки"},
                {"Гипермаркет Лента", "Центральный парк"},
                {"Арена-2000", "ТРК Рио"},
                {"Автовокзал", "Северный район"},
                {"Вечный Огонь", "Центральный вокзал"},
                {"Поселок Тульский", "Центральный рынок"},
        };
        List<Route> routes = new ArrayList<>();
        for (int i = 0; i < places.length; i++) {
            Route route = new Route(String.valueOf(10 + i * 7), places[i][0], places[i][1]);
            route.setDistance(8.0 + random.nextInt(40));
            routes.add(route);
        }
        routeRepository.saveAll(routes);

        List<Bus> activeBuses = buses.stream()
                .filter(b -> b.getStatus() == BusStatus.ACTIVE)
                .toList();

        List<Trip> trips = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        for (int i = 0; i < 120; i++) {
            Trip trip = new Trip();
            trip.setBus(activeBuses.get(random.nextInt(activeBuses.size())));
            trip.setDriver(drivers.get(random.nextInt(drivers.size())));
            trip.setRoute(routes.get(random.nextInt(routes.size())));

            int hoursShift = random.nextInt(96) - 48;
            LocalDateTime departure = now.plusHours(hoursShift);
            trip.setDepartureTime(departure);

            if (hoursShift < -8) {
                trip.setStatus(i % 10 == 0 ? TripStatus.CANCELLED : TripStatus.COMPLETED);
                if (trip.getStatus() == TripStatus.COMPLETED) {
                    trip.setArrivalTime(departure.plusMinutes(40 + random.nextInt(60)));
                }
            } else if (hoursShift < 0) {
                trip.setStatus(TripStatus.IN_PROGRESS);
                trip.setArrivalTime(departure.plusMinutes(60));
            } else {
                trip.setStatus(TripStatus.SCHEDULED);
            }
            trips.add(trip);
        }
        tripRepository.saveAll(trips);

        System.out.println("Тестовые данные загружены: автобусов " + buses.size()
                + ", водителей " + drivers.size()
                + ", маршрутов " + routes.size()
                + ", рейсов " + trips.size());
    }
}
