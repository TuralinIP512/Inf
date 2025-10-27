public class Main{
    public static void main(String[] args){

        //Массив машин
        Car[] cars = {
            new Car(1, 2022, 100000, "BMW", "X5", "Black", "A678TT"),
            new Car(2, 2017, 120000, "Nissan", "Qashqai", "Black", "B621TM"),
            new Car(3, 2020, 80000, "Honda", "Civic", "White", "A67V22"),
            new Car(4, 2018, 150000, "Ford", "Focus", "Red", "S37S8UT"),
            new Car(5, 2021, 165000, "Kia", "Sportage", "Yellow", "611GRT")
        };

        //Тестирование getCarByBrendAndYearOperational
        int currentYear = 2025;

        System.out.println("1. BMW старше 2 лет (текущий год: " + currentYear + "):");
        Car[] oldBmws = getCarByBrendAndYearOperational(cars, "BMW", 2, currentYear);
        System.out.println("Найдено: " + oldBmws.length + " машин");
        for (Car car : oldBmws) {
            int yearsOperational = currentYear - car.getYear();
            System.out.println("  - " + car.getBrand() + " " + car.getModel() + 
                             " (" + car.getYear() + "), эксплуатируется: " + yearsOperational + " лет");
        }

        System.out.println("\n2. Honda старше 3 лет:");
        Car[] oldHondas = getCarByBrendAndYearOperational(cars, "Honda", 3, currentYear);
        System.out.println("Найдено: " + oldHondas.length + " машин");
        for (Car car : oldHondas) {
            int yearsOperational = currentYear - car.getYear();
            System.out.println("  - " + car.getBrand() + " " + car.getModel() + 
                             " (" + car.getYear() + "), эксплуатируется: " + yearsOperational + " лет");
        }

        System.out.println("\n3. Nissan старше 5 лет:");
        Car[] oldNissans = getCarByBrendAndYearOperational(cars, "Nissan", 5, currentYear);
        System.out.println("Найдено: " + oldNissans.length + " машин");
        for (Car car : oldNissans) {
            int yearsOperational = currentYear - car.getYear();
            System.out.println("  - " + car.getBrand() + " " + car.getModel() + 
                             " (" + car.getYear() + "), эксплуатируется: " + yearsOperational + " лет");
        }

        //Тестирование getCarByBrend
        System.out.println("\nПоиск BMW:");
        Car[] bmws = getCarByBrand(cars, "BMW");
        System.out.println("Найдено: " + bmws.length + " машин");

        System.out.println("\nПоиск Honda:");
        Car[] hondas = getCarByBrand(cars, "Honda");
        System.out.println("Найдено: " + hondas.length + " машин");

        System.out.println("\nПоиск Toyota (не существует):");
        Car[] toyotas = getCarByBrand(cars, "Toyota");
        System.out.println("Найдено: " + toyotas.length + " машин");
    }

    public static Car[] getCarByBrand(Car[] cars, String brand){
        
        int count = 0;
        for(Car car : cars){

            if(car != null && car.getBrand() != null && car.getBrand().equalsIgnoreCase(brand)) {
                count++;
            }
        }

        Car[] result = new Car[count];

        int index = 0;
        for (Car car : cars) {
            if (car != null && car.getBrand() != null && car.getBrand().equalsIgnoreCase(brand)) {
                result[index] = car;
                index++;
            }
        }

        return result;
    }

    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years, int currentYear) {
        //Количество подходящих машин
        int count = 0;
        for (Car car : cars) {
            if (car != null && car.getBrand() != null && 
                car.getBrand().equalsIgnoreCase(brend)) {
                int yearsOperational = currentYear - car.getYear();
                if (yearsOperational > years) {
                    count++;
                }
            }
        }

        Car[] result = new Car[count];

        //Заполняем массив подходящими машинами
        int index = 0;
        for (Car car : cars) {
            if (car != null && car.getBrand() != null && 
                car.getBrand().equalsIgnoreCase(brend)) {
                int yearsOperational = currentYear - car.getYear();
                if (yearsOperational > years) {
                    result[index] = car;
                    index++;
                }
            }
        }

        return result;
    }
}