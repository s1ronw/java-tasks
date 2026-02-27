public class RoundingTask {
    public static void main(String[] args) {
        double value = 8.6;
        
        // Використовуємо Math.round для округлення до найближчого цілого
        long rounded = Math.round(value);
        
        System.out.println("Дійсне число: " + value);
        System.out.println("Округлене число: " + rounded);
    }
}
