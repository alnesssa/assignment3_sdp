// Adaptee - existing system (Imperial units)
class ImperialSystem {
    public double metersToFeet(double meters) {
        return meters * 3.28084; // 1 meter = 3.28084 feet
    }

    public double kilogramsToPounds(double kg) {
        return kg * 2.20462; // 1 kilogram = 2.20462 pounds
    }
}