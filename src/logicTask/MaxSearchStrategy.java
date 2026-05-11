package logicTask;

public class MaxSearchStrategy implements ProcessingStrategy {
    @Override
    public String process(double[] numbers) {
        if (numbers == null || numbers.length == 0) return "No data";
        double max = numbers[0];
        for (double n : numbers) if (n > max) max = n;
        return "Maximum value: " + max;
    }
}