package calc;

import java.util.Scanner;

public class calc {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Выводим меню операций
        printMenu();
        
        // Получаем выбор операции
        int operation = getValidOperation(scanner);
        
        // Получаем числа
        System.out.print("Введите первое число: ");
        int firstNumber = scanner.nextInt();
        
        System.out.print("Введите второе число: ");
        int secondNumber = scanner.nextInt();
        
        // Выполняем вычисление
        try {
            int result = calculate(operation, firstNumber, secondNumber);
            System.out.println("Результат = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        
        System.out.println("Данилин Никита Глебович");
        scanner.close();
    }
    
    // Метод для вывода меню
    private static void printMenu() {
        System.out.println("Введите операцию:");
        System.out.println("1. Сложение");
        System.out.println("2. Вычитание");
        System.out.println("3. Умножение");
        System.out.println("4. Деление");
        System.out.print("Ваш выбор: ");
    }
    
    // Метод для получения корректной операции
    private static int getValidOperation(Scanner scanner) {
        while (true) {
            if (scanner.hasNextInt()) {
                int operation = scanner.nextInt();
                if (operation >= 1 && operation <= 4) {
                    return operation;
                }
            } else {
                scanner.next(); // очистка некорректного ввода
            }
            System.out.print("Неверная операция! Введите число от 1 до 4: ");
        }
    }
    
    // Метод для выполнения вычислений
    private static int calculate(int operation, int a, int b) {
        return switch (operation) {
            case 1 -> a + b;          // Сложение
            case 2 -> a - b;          // Вычитание
            case 3 -> a * b;          // Умножение
            case 4 -> {
                if (b == 0) {
                    throw new ArithmeticException("Деление на ноль невозможно!");
                }
                yield a / b;          // Деление
            }
            default -> throw new IllegalArgumentException("Неизвестная операция");
        };
    }
}