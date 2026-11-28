package minicomputer.hardware;

public class Storage {
    private String name;
    private int capacity;
    private int usedSpace;

    public Storage(String name, int capacity) {
        if (name == null || name.trim().isEmpty()) {
            name = "Storage";
        }
        if (capacity <= 0) {
            capacity = 128;
        }
        this.name = name;
        this.capacity = capacity;
        usedSpace = 0;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getUsedSpace() {
        return usedSpace;
    }

    public int getAvailableSpace() {
        return capacity - usedSpace;
    }

    public boolean store(int amount) {
        if (amount <= 0 || amount > getAvailableSpace()) {
            return false;
        }
        usedSpace += amount;
        return true;
    }

    public boolean remove(int amount) {
        if (amount <= 0 || amount > usedSpace) {
            return false;
        }
        usedSpace -= amount;
        return true;
    }

    public void displayInfo() {
        System.out.println("Storage: " + name);
        System.out.println("Storage capacity: " + capacity + " GB");
        System.out.println("Used storage: " + usedSpace + " GB");
        System.out.println("Available storage: " + getAvailableSpace() + " GB");
    }
}
