package task1;

public class Main {
    public static void main(String[] args) {
        run(new Logger());                                          // у консоль
        run(new FileLoggerAdapter(new FileWriter("log.txt")));      // у файл
        System.out.println("Файловий лог записано в log.txt");
    }

    private static void run(Logger logger) {
        logger.log("Програму запущено");
        logger.warn("Мало вільної пам'яті");
        logger.error("Не вдалося відкрити з'єднання");
    }
}