import java.util.*;
import java.util.ArrayList;
import java.lang.*;
class Vehicle {
    public String Manufacturer;
    public String Year_of_Manufacture;
    public double Price;
    public String Color;
    
    
    public void Vehicle(String Manufacture, String year, double price, String color) {
        this.Manufacturer = Manufacture;
        this.Year_of_Manufacture = year;
        this.Price = price;
        this.Color = color;
    }

    
    public void Vehicle(String Manufacture, String year, String color) {
        this.Manufacturer = Manufacture;
        this.Year_of_Manufacture = year;
        this.Color = color;
    }


}

class Cars extends Vehicle {
    
    public int number_of_seats;
    public String engine_type;
    // public String Manufacturer;
    // public String Year_of_Manufacture;
    // public double Price;
    // public String Color;
    
    public void Cars(int seat, String engine, String Manufacturer, String Year_of_Manufacture, double Price, String Color) {
        super.Vehicle(Manufacturer, Year_of_Manufacture, Price, Color);
        // this.Manufacturer = super.Manufacturer;
        // this.Year_of_Manufacture = super.Year_of_Manufacture;
        // this.Price = super.Price;
        // this.Color = super.Color;

        this.number_of_seats = seat;
        this.engine_type = engine;
    }

    public int getSeat() {
        return this.number_of_seats;
    }

    public String getEngineType() {
        return this.engine_type;
    }

    public String getManufacture() {
        return this.Manufacturer;
    }

    public String getYear() {
        return this.Year_of_Manufacture;
    }
    public double getPrice() {
        return this.Price;
    }

    public String getColor() {
        return this.Color;
    }
    
    public void SetSeat(int seat) {
        this.number_of_seats = seat;
    }

    public void SetEngineType(String type) {
        this.engine_type = type;
    }

    public void SetManufacture(String man) {
        this.Manufacturer = man;
    }

    public void SetYear(String year) {
        this.Year_of_Manufacture = year;
    }
    
    public void SetPrice(double price) {
        this.Price = price;
    }

    public void SetColor(String color) {
        this.Color = color;
    }
}

class Truck extends Vehicle {
    public String tonnage;
    
    public void Truck(String tonnage, String Manufacturer, String Year_of_Manufacture, double Price, String Color) {
        super.Vehicle(Manufacturer, Year_of_Manufacture, Price, Color);
        this.tonnage = tonnage;
    }

    public String getManufacture() {
        return this.Manufacturer;
    }

    public String getYear() {
        return this.Year_of_Manufacture;
    }
    public double getPrice() {
        return this.Price;
    }

    public String getColor() {
        return this.Color;
    }

    public String getTonnage() {
        return this.tonnage;
    }

    public void SetManufacture(String man) {
        this.Manufacturer = man;
    }

    public void SetYear(String year) {
        this.Year_of_Manufacture = year;
    }
    
    public void SetPrice(double price) {
        this.Price = price;
    }

    public void SetColor(String color) {
        this.Color = color;
    }
}

class Traffic_Development_Management_System {
    ArrayList<Cars> cars = new ArrayList<Cars>();
    ArrayList<Truck> trucks = new ArrayList<Truck>();

    public void addCar(Cars car) {
        cars.add(car);
    }

    public void addTruck(Truck truck) {
        trucks.add(truck);
    }

    // register vehicle
    public void registerVehicle(int type, Cars car) {
        if (type == 0) {

            cars.add(car);
        }
    }

    @Override
    public void registerVehicle(int type, Truck truck) {
        if (type == 1) {

            trucks.add(truck);
        }
    }

    // del vehicle by manufacture
    public void delVehicle(int type, String Manufacture) {

        if (type == 0) {
            for (int i = 0; i < cars.size(); i++) {
                if (cars.get(i).getManufacture().equals(Manufacture)) {
                    cars.remove(i);
                }
            }
        }
        if (type == 1) {
            for (int i = 0; i < trucks.size(); i++) {
                if (trucks.get(i).getManufacture().equals(Manufacture)) {
                    trucks.remove(i);
                }
            }
        }

    }

    // search vehicle by color or year of manufacture
    public void searchVehicle(String color, String year) {
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getColor().equals(color) || cars.get(i).getYear().equals(year)) {
                System.out.println(cars.get(i).getManufacture() + " " + cars.get(i).getYear() + " "
                        + cars.get(i).getColor() + " " + cars.get(i).getSeat() + " " + cars.get(i).getEngineType());
            }
        }
        for (int i = 0; i < trucks.size(); i++) {
            if (trucks.get(i).getColor().equals(color) || trucks.get(i).getYear().equals(year)) {
                System.out.println(trucks.get(i).getManufacture() + " " + trucks.get(i).getYear() + " "
                        + trucks.get(i).getColor() + " " + trucks.get(i).getTonnage());
            }
        }
    }

}

public class ex_2 {
    public static void main(String[] args) {
        Traffic_Development_Management_System T = new Traffic_Development_Management_System();
        Scanner sn = new Scanner(System.in);
        int type = sn.nextInt();
        String Manufacture = sn.next();
        T.delVehicle(type, Manufacture);
    }
}

