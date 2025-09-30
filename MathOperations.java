public class MathOperations {
    public static int add(int x, int y){
        return x + y;
    }
    public static int subtract(int e, int w){
        return e - w;
    }
    public static int multiply(int t, int u){
        return t * u;
    }
    public static double divide(int c, int g){
        return (double) c / g;
    }
    public static int findMax(int k, int l){
        return Math.max(k, l);
    }
    public static int difference(int z, int s){
        return Math.abs(z - s);
    }
    public static int squareArea(int side){
        return side * side;
    }
    public static int squarePerimeter(int side){
        return 4 * side;
    }
    public static double convertSecondsToMinutes(int seconds){
        return (double) seconds / 60.0;
    }
    public static double averageSpeed(double distance, double time){
        return distance / time;
    }
    public static double findHypotenuse(double a, double b){
        return Math.sqrt(a*a + b*b);
    }
    public static double circleCircumference(double radius){
        return 2 * Math.PI * radius;
    }
    public static double calculatePercentage(double total, double part){
        return (part / total) * 100;
    }
    public static double celsiusToFahrenheit(double c){
        return (double) c * 9 / 5 + 32;
    }
    public static double fahrenheitToCelsius(double f){
        return (double) (f - 32) * 5 / 9;
    }

public static void main(String[] args){
        int add1 = add(40, 60);
        System.out.println("Сумма чисел: " + add1);
        int sub1 = subtract(59, 12);
        System.out.println("Разница чисел: " + sub1);
        int mult1 = multiply(5, 8);
        System.out.println("Умножение: " + mult1);
        double div1 = divide(50, 7);
        System.out.println("Деление: " + div1);
        int fMax = findMax(3443, 54549);
        System.out.println("Макс число: " + fMax);
        int diff = difference(43, 93);
        System.out.println("Разница2: " + diff);
        int sqArea = squareArea(5);
        System.out.println("Площадь: " + sqArea);
        int sqPer = squarePerimeter(10);
        System.out.println("Периметр: " + sqPer);
        double conv = convertSecondsToMinutes(800);
        System.out.println("Конверт: " + conv);
        double speed = averageSpeed(90.5, 50);
        System.out.println("Скорость: " + speed);
        double hyp1 = findHypotenuse(5.5, 4.3);
        double hyp2 = findHypotenuse(1.3, 10.5);
        System.out.println("Гипотенуза1: " + hyp1);
        System.out.println("Гипотенуза2: " + hyp2);
        double circ1 = circleCircumference(3.3);
        double circ2 = circleCircumference(5);
        System.out.println("Длина окружности1: " + circ1);
        System.out.println("Длина окружности2: " + circ2);
        double perc = calculatePercentage(30, 5);
        System.out.println("Процент: " + perc);
        double cel = celsiusToFahrenheit(4);
        System.out.println("Фарен: " + cel);
        double fah = fahrenheitToCelsius(6.3);
        System.out.println("Цельс: " + fah);
}
}