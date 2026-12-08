

public class latihan2 {

    // Method Celcius ke Fahrenheit
    static double fahrenheit(double celcius) {
        return (9.0 / 5.0) * celcius + 32;
    }

    // Method Celcius ke Kelvin
    static double kelvin(double celcius) {
        return celcius + 273.15;
    }

    // Method Celcius ke Reamur
    static double reamur(double celcius) {
        return (4.0 / 5.0) * celcius;
    }

    public static void main(String[] args) {
        System.out.println("Farenheit = " + fahrenheit(30));
        System.out.println("Kelvin = " + kelvin(30));
        System.out.println("Reamur = " + reamur(30));
        
        }
}


