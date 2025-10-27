public class Main{
    public static void main(String[] args){

        Car[] cars = {
            new Car(1, 2022, 100000, "BMW", "X5", "Black", "A678TT"),
            new Car(2, 2017, 120000, "Nissan", "Qashqai", "Black", "B621TM"),
            new Car(3, 2020, 80000, "Honda", "Civic", "White", "A67V22"),
            new Car(4, 2018, 150000, "Ford", "Focus", "Red", "S37S8UT"),
            new Car(5, 2021, 165000, "Kia", "Sportage", "Yellow", "611GRT")
        };

        System.out.println("Поиск BMW:");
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
}