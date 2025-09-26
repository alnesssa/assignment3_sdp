// Adapter - makes ImperialSystem usable through MetricConverter
class UnitAdapter implements MetricConverter {
    private ImperialSystem imperialSystem;

    public UnitAdapter(ImperialSystem imperialSystem) {
        this.imperialSystem = imperialSystem;
    }

    @Override
    public double convertLength(double meters) {
        return imperialSystem.metersToFeet(meters);
    }

    @Override
    public double convertWeight(double kilograms) {
        return imperialSystem.kilogramsToPounds(kilograms);
    }
}
