public class Car{
    private int id;
    private int year;
    private double price;
    private String brand;
    private String model;
    private String colour;
    private String registrationNumber;

    public Car(int id, int year, double price, String brand, String model, 
    String colour, String registrationNumber){
        this.id = id;
        this.year = year;
        this.price = price;
        this.brand = brand;
        this.model = model;
        this.colour = colour;
        this.registrationNumber = registrationNumber;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public int getYear(){
        return year;
    }

    public void setYear(int year){
        this.year = year;
    }
    
    public double getPrice(){
        return price;
    }

    public void setPrice(double price){
        this.price = price;
    }
    
    public String getBrand(){
        return brand;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }
    
    public String getModel(){
        return model;
    }

    public void setModel(String model){
        this.model = model;
    }
    
    public String getColour(){
        return colour;
    }

    public void setColour(String colour){
        this.colour = colour;
    }

    public String getRegistrationNumber(){
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber){
        this.registrationNumber = registrationNumber;
    }
}