public class SumOfDigitsTask {
    public static void main(String[] args) {
        int number = 47;
        
        int firstDigit = number / 10;
        int secondDigit = number % 10;
        int sum = firstDigit + secondDigit;
        
        System.out.println("Двозначне число: " + number);
        System.out.println("Сума цифр: " + sum);
    }
}
