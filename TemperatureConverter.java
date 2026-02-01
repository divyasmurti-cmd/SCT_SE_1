import java.util.Scanner;
public class TemperatureConverter {

	static void fromCelcius(double c) {
		double f=(c*9/5)+32;
		double k=c+273.15;
		 System.out.println("Fahrenheit: " + f + " °F");
	        System.out.println("Kelvin: " + k + " K");
	}
	static void fromFahrenheit(double f) {
		 double c=(f-32)*5/9;
		 double k=c+273.15;
		 System.out.println("Celsius: " + c + " °C");
	        System.out.println("Kelvin: " + k + " K");
	}
	static void fromKelvin(double k) {
		double c=k-273.15;
		double f=(c * 9 / 5) + 32;
		  System.out.println("Celsius: " + c + " °C");
	        System.out.println("Fahrenheit: " + f + " °F");
	    }
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("=== Temperature Converter ===");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");
        System.out.print("Select the input temperature unit: ");
        int choice=sc.nextInt();
        System.out.println("Enter temperature value");
        double t=sc.nextDouble();
        System.out.println("\nConverted Values:");
        switch(choice) {
        case 1:
        	fromCelcius(t);
        	break;
        case 2:
        	fromFahrenheit(t);
        	break;
        case 3:
        	fromKelvin(t);
        	break;
        default:
        	System.out.println("Invalid choice.please selcet 1,2 or 3.");
        }

	}

}
