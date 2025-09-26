// Target Interface - what the client expects
interface MetricConverter {
    double convertLength(double meters);    // meters -> feet
    double convertWeight(double kilograms); // kg -> pounds
}
