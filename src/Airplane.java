public class Airplane {
    private final String airline;

    public Airplane(String airline) {
        this.airline = airline;
    }

    public void fly() {
        System.out.println("Airplane of " + airline + " is flying ");
    }
}
