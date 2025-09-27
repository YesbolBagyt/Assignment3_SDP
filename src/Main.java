public class Main {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota");
        Vehicle bus = new Bus("101A");
        Vehicle airplane = new AirplaneAdapter(new Airplane("Air Astana"));

        car.drive();
        bus.drive();
        airplane.drive();
    }
}
