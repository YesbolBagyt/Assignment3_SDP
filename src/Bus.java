public class Bus implements Vehicle {
    private final String route;

    public Bus(String route) {
        this.route = route;
    }

    @Override
    public void drive() {
        System.out.println("Bus is driving on route " + route );
    }
}
