// Client - uses the adapter
public class Client {
    public static void main(String[] args) {
        ImperialSystem imperialSystem = new ImperialSystem();
        MetricConverter adapter = new UnitAdapter(imperialSystem);

        double meters = 10;
        double kilograms = 5;

        System.out.println(meters + " meters = "
                + adapter.convertLength(meters) + " feet");

        System.out.println(kilograms + " kg = "
                + adapter.convertWeight(kilograms) + " pounds");
    }
}