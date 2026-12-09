package hw3;

abstract class Logger {
    public static int INFO = 1;
    public static int DEBUG = 2;
    public static int ERROR = 3;

    protected int level;
    protected Logger next;

    Logger(int level) { this.level = level; }

    Logger setNext(Logger next) {
        this.next = next;
        return next;
    }

    void log(int level, String message) {
        if (this.level <= level) {
            write(message);
        }
        if (next != null) {
            next.log(level, message);
        }
    }

    abstract void write(String message);
}

class ConsoleLogger extends Logger {
    ConsoleLogger(int level) { super(level); }
    void write(String message) { System.out.println("Console: " + message); }
}

class FileLogger extends Logger {
    FileLogger(int level) { super(level); }
    void write(String message) { System.out.println("File: " + message); }
}

class EmailLogger extends Logger {
    EmailLogger(int level) { super(level); }
    void write(String message) { System.out.println("Email: " + message); }
}

public class Chain {
    public static void main(String[] args) {
        Logger console = new ConsoleLogger(Logger.INFO);
        Logger file = new FileLogger(Logger.DEBUG);
        Logger email = new EmailLogger(Logger.ERROR);

        console.setNext(file).setNext(email);

        console.log(Logger.INFO, "обычное сообщение");
        System.out.println("---");
        console.log(Logger.ERROR, "что-то сломалось");
    }
}
