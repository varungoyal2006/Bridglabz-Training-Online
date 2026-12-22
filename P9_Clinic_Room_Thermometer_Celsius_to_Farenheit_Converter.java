import java.util.Scanner;

public class P9_Clinic_Room_Thermometer_Celsius_to_Farenheit_Converter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double temp = 0.0;
        System.out.println("Entered the measured temperature: ");
        temp = Double.parseDouble(sc.nextLine());

        double far = ((temp * 9.0) / 5.0) + 32.0;

        System.out.println("Celsius: "+ temp);
        System.out.println("Fahrenheit: "+ far);

        if(temp > 37.5) {
            System.out.println("Status: Fever Alert");
        }
        else {
            System.out.println("Satus: Normal Reading");
        }
        sc.close();
    }
}
