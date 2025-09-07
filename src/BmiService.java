public class BmiService {
    public int calculate(double heightInMeters, double weightInKilograms) {
        // Рассчитываем ИМТ по формуле: вес / (рост * рост)
        double bmiIndex = weightInKilograms / (heightInMeters * heightInMeters);

        // Приводим к целому числу (дробная часть отбрасывается)
        return (int) bmiIndex;
    }
}
