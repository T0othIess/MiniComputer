package minicomputer;

import minicomputer.hardware.CPU;
import minicomputer.hardware.RAM;
import minicomputer.hardware.Storage;

public class Computer {
    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean isOn;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {
        if (name == null || name.trim().isEmpty()) {
            name = "Computer";
        }
        if (cpu == null) {
            cpu = new CPU("Unknown CPU", 1, 1000);
        }
        if (ram == null) {
            ram = new RAM(1024);
        }
        if (storage == null) {
            storage = new Storage("Storage", 128);
        }
        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        isOn = false;
    }

    public String getName() {
        return name;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isOn() {
        return isOn;
    }

    public boolean powerOn() {
        if (isOn) {
            return false;
        }
        cpu.resetRegisters();
        isOn = true;
        return true;
    }

    public boolean shutdown() {
        if (!isOn) {
            return false;
        }
        cpu.resetRegisters();
        ram.release(ram.getUsedMemory());
        isOn = false;
        return true;
    }

    public boolean allocateRAM(int amount) {
        if (!isOn) {
            return false;
        }
        return ram.allocate(amount);
    }

    public boolean releaseRAM(int amount) {
        if (!isOn) {
            return false;
        }
        return ram.release(amount);
    }

    public boolean storeData(int amount) {
        if (!isOn) {
            return false;
        }
        return storage.store(amount);
    }

    public boolean removeData(int amount) {
        if (!isOn) {
            return false;
        }
        return storage.remove(amount);
    }

    public void displayStatus() {
        if (isOn) {
            System.out.println("Power: ON");
        } else {
            System.out.println("Power: OFF");
        }
    }

    public void displaySpecs() {
        System.out.println("Computer: " + name);
        displayStatus();
        cpu.displaySpecs();
        ram.displayInfo();
        storage.displayInfo();
    }
}
