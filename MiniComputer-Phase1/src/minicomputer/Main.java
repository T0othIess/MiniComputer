//Name: Amjad Ali Alami
//ID: 241097

//Name: Hadi Ayman Shaheen
//ID: 241134


package minicomputer;


import java.util.Scanner;
import minicomputer.hardware.CPU;
import minicomputer.hardware.RAM;
import minicomputer.hardware.Storage;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("MiniComputer Simulator - Phase 1");
        String name = readName(input, "Computer name: ");
        String model = readName(input, "CPU model: ");
        int cores = readPositiveInt(input, "Number of cores: ");
        int speed = readPositiveInt(input, "Clock speed (MHz): ");
        int ramCapacity = readPositiveInt(input, "RAM capacity (MB): ");
        String storageName = readName(input, "Storage name: ");
        int storageCapacity = readPositiveInt(input, "Storage capacity (GB): ");

        CPU cpu = new CPU(model, cores, speed);
        RAM ram = new RAM(ramCapacity);
        Storage storage = new Storage(storageName, storageCapacity);
        Computer computer = new Computer(name, cpu, ram, storage);

        int choice;
        int amount;
        do {
            showMenu();
            choice = readInt(input, "Enter choice: ");
            switch (choice) {
                case 1:
                    if (computer.powerOn()) {
                        System.out.println("Computer is now on.");
                    } else {
                        System.out.println("Computer is already on.");
                    }
                    break;
                case 2:
                    if (computer.shutdown()) {
                        System.out.println("Computer is now off.");
                    } else {
                        System.out.println("Computer is already off.");
                    }
                    break;
                case 3:
                    computer.displaySpecs();
                    break;
                case 4:
                    computer.displayStatus();
                    break;
                case 5:
                    computer.getRam().displayInfo();
                    break;
                case 6:
                    amount = readInt(input, "RAM to allocate (MB): ");
                    if (computer.allocateRAM(amount)) {
                        System.out.println("RAM allocated.");
                    } else {
                        System.out.println("Cannot allocate RAM. Check power, amount and available RAM.");
                    }
                    break;
                case 7:
                    amount = readInt(input, "RAM to release (MB): ");
                    if (computer.releaseRAM(amount)) {
                        System.out.println("RAM released.");
                    } else {
                        System.out.println("Cannot release RAM. Check power and used RAM.");
                    }
                    break;
                case 8:
                    computer.getStorage().displayInfo();
                    break;
                case 9:
                    amount = readInt(input, "Data size (GB): ");
                    if (computer.storeData(amount)) {
                        System.out.println("Data stored.");
                    } else {
                        System.out.println("Cannot store data. Check power, amount and available space.");
                    }
                    break;
                case 10:
                    amount = readInt(input, "Data to remove (GB): ");
                    if (computer.removeData(amount)) {
                        System.out.println("Data removed.");
                    } else {
                        System.out.println("Cannot remove data. Check power and used space.");
                    }
                    break;
                case 0:
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        input.close();
    }

    private static void showMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Power on");
        System.out.println("2. Shut down");
        System.out.println("3. Computer specifications");
        System.out.println("4. Power status");
        System.out.println("5. RAM information");
        System.out.println("6. Allocate RAM");
        System.out.println("7. Release RAM");
        System.out.println("8. Storage information");
        System.out.println("9. Store data");
        System.out.println("10. Remove data");
        System.out.println("0. Exit");
    }

    private static String readName(Scanner input, String message) {
        System.out.print(message);
        String name = input.nextLine().trim();
        while (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            System.out.print(message);
            name = input.nextLine().trim();
        }
        return name;
    }

    private static int readInt(Scanner input, String message) {
        System.out.print(message);
        while (!input.hasNextInt()) {
            System.out.println("Enter an integer.");
            input.nextLine();
            System.out.print(message);
        }
        int number = input.nextInt();
        input.nextLine();
        return number;
    }

    private static int readPositiveInt(Scanner input, String message) {
        int number = readInt(input, message);
        while (number <= 0) {
            System.out.println("Value must be positive.");
            number = readInt(input, message);
        }
        return number;
    }
}
