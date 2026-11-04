class PersonalComputer {
    private Monitor monitor;
    private Computer computer;
    PersonalComputer(Monitor monitor, Computer computer) {
        this.monitor = monitor;
        this.computer = computer;
    }
    public void turnOn() {
        computer.turnOn();
        monitor.turnOn();
    }
    public void printInfo() {
        computer.printInfo();
        monitor.printInfo();
    }
}

class Monitor {
    private String monitorSize, color, power;
    Monitor(String monitorSize, String color, String power) {
        this.monitorSize = monitorSize;
        this.color = color;
        this.power = power;
    }
    public void turnOn() {
        System.out.println("Turning on the monitor.");
    }
    public void printInfo() {
        System.out.println("The spec of the monitor");
        System.out.printf(" Size: %s\n", monitorSize);
        System.out.printf(" Color: %s\n", color);
        System.out.printf(" Power: %s\n", power);
    }
}

class Computer {
    private String cpu, memory, hd, color, power;
    Computer(String cpu, String memory, String hd, String color, String power){
        this.cpu = cpu;
        this.memory = memory;
        this.hd = hd;
        this.color = color;
        this.power = power;
    }
    public void turnOn() {
        System.out.println("Turning on the computer.");
    }
    public void printInfo() {
        System.out.println("The spec of the computer");
        System.out.printf(" CPU: %s\n", cpu);
        System.out.printf(" Memory: %s\n", memory);
        System.out.printf(" HDD: %s\n", hd);
        System.out.printf(" Color: %s\n", color);
        System.out.printf(" Power: %s\n", power);
    }
}
public class Homework5 {
    public static void main(String[] args) {
        Monitor monitor = new Monitor("24 inch", "Black", "45W");
        Computer computer = new Computer("Core i7", "16GB", "2TB", "White", "500W");
        PersonalComputer personalComputer = new PersonalComputer(monitor, computer);

        personalComputer.turnOn();
        personalComputer.printInfo();
    }
}
