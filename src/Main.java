//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();

        // Пример из условия: рост 1.87 м, вес 98 кг → ИМТ = 28
        double height = 1.87;
        double weight = 98;
        int bmi = service.calculate(height, weight);
        System.out.println("При росте " + height + " м и весе " + weight + " кг:");
        System.out.println("Индекс массы тела (ИМТ) = " + bmi);

        // Дополнительные тесты для проверки
        testVariousCases(service);
    }

    public static void testVariousCases(BmiService service) {
        System.out.println("\n=== Дополнительные тесты ===");

        // Массив тестовых данных: {рост, вес, ожидаемый ИМТ}
        double[][] testCases = {
                {1.70, 65, 22},   // 65 / (1.70*1.70) = 22.49 → 22
                {1.60, 50, 19},    // 50 / (1.60*1.60) = 19.53 → 19
                {1.80, 100, 30},   // 100 / (1.80*1.80) = 30.86 → 30
                {1.75, 70, 22},    // 70 / (1.75*1.75) = 22.85 → 22
                {1.90, 120, 33},   // 120 / (1.90*1.90) = 33.22 → 33
                {1.65, 45, 16}     // 45 / (1.65*1.65) = 16.52 → 16
        };

        for (double[] testCase : testCases) {
            double height = testCase[0];
            double weight = testCase[1];
            int expectedBmi = (int) testCase[2];

            int actualBmi = service.calculate(height, weight);

            System.out.println(String.format(
                    "Рост: %.2f м, Вес: %.0f кг → ИМТ: %d (ожидалось: %d) %s",
                    height, weight, actualBmi, expectedBmi,
                    actualBmi == expectedBmi ? "✓" : "✗"
            ));
        }
    }
}