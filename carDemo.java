class Car {
	String model;
	int year;
	String color;
	double price;
	String brand;
	int mileage;

	Car(String model, int year, String color, double price, String brand, int mileage) {
		this.model = model;
		this.year = year;
		this.color = color;
		this.price = price;
		this.brand = brand;
		this.mileage = mileage;
	}

	void display() {
		System.out.println("Car Model: " + model);
		System.out.println("Year: " + year);
		System.out.println("Color: " + color);
		System.out.println("Price: $" + price);
		System.out.println("Brand: " + brand);
		System.out.println("Mileage: " + mileage + " km/l");
		System.out.println("---------------------------");
	}
}

public class carDemo {
	public static void main(String[] args) {
		Car car1 = new Car("Model S", 2020, "Red", 79999.99, "Tesla", 15);
		Car car2 = new Car("Civic", 2018, "Blue", 19999.99, "Honda", 20);
		Car car3 = new Car("Mustang", 2021, "Black", 55999.99, "Ford", 12);

		car1.display();
		car2.display();
		car3.display();
	}
}
