import java.util.ArrayList;
import java.util.List;

class Part {

    String name;
    double price;

    public Part(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String toString() {
        return name + ": $" + price;
    }
}

class Computer {

    List<Part> parts = new ArrayList<>();

    public void addPart(Part part) {
        parts.add(part);
    }

    public double getPrice() {
        double total = 0;

        for (Part p : parts) {
            total += p.getPrice();
        }

        return total;
    }

    public void showComputer() {

        System.out.println("Computadora con:");

        for (Part p : parts) {
            System.out.println(p);
        }

        System.out.println("Total: $" + getPrice());
    }
}

class ComputerBuilder {

    private Computer computer;

    public ComputerBuilder() {
        computer = new Computer();
    }

    public ComputerBuilder addCPU() {
        computer.addPart(new Part("CPU Ryzen 5", 220.00));
        return this;
    }

    public ComputerBuilder addRAM() {
        computer.addPart(new Part("RAM 16GB", 80.00));
        return this;
    }

    public ComputerBuilder addStorage() {
        computer.addPart(new Part("SSD 1TB", 120.00));
        return this;
    }

    public ComputerBuilder addGPU() {
        computer.addPart(new Part("GPU RTX 4060", 400.00));
        return this;
    }

    public Computer build() {
        return computer;
    }
}

public class BuilderComputer {

    public static void main(String[] args) {

        ComputerBuilder builder = new ComputerBuilder();

        Computer pc = builder
                .addCPU()
                .addRAM()
                .addStorage()
                .addGPU()
                .build();

        pc.showComputer();
    }
}