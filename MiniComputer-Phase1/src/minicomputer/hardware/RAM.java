package minicomputer.hardware;

public class RAM {
    private int capacity;
    private int usedMemory;

    public RAM(int capacity) {
        if (capacity <= 0) {
            capacity = 1024;
        }
        this.capacity = capacity;
        usedMemory = 0;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getUsedMemory() {
        return usedMemory;
    }

    public int getAvailableMemory() {
        return capacity - usedMemory;
    }

    public boolean allocate(int amount) {
        if (amount <= 0 || amount > getAvailableMemory()) {
            return false;
        }
        usedMemory += amount;
        return true;
    }

    public boolean release(int amount) {
        if (amount <= 0 || amount > usedMemory) {
            return false;
        }
        usedMemory -= amount;
        return true;
    }

    public void displayInfo() {
        System.out.println("RAM capacity: " + capacity + " MB");
        System.out.println("Used RAM: " + usedMemory + " MB");
        System.out.println("Available RAM: " + getAvailableMemory() + " MB");
    }
}
