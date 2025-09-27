public class AirplaneAdapter implements Vehicle {
    private final Airplane airplane;

    public AirplaneAdapter(Airplane airplane) {
        this.airplane = airplane;
    }

    @Override
    public void drive() {
        System.out.print("Adapter in action → ");
        airplane.fly();
    }
}
