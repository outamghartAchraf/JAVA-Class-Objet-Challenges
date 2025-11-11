public class Temperature {
    float celsius;

    public Temperature(float celsius){
        this.celsius = celsius;
    }


    public double toFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    public void display(){
        System.out.println("Temperature Celsius: " + celsius + "°C");
        System.out.println("Temperature  Fahrenheit: " + toFahrenheit() + "°F");
    }


}
