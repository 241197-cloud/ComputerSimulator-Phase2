package computersimulator;

/** Main memory. Capacity and usage are measured in MB. */
public class RAM {
    private int totalCapacity;
    private int usedMemory;

    public RAM(int totalCapacity) {
        if (totalCapacity <= 0)
            throw new IllegalArgumentException("RAM capacity must be positive.");
        this.totalCapacity = totalCapacity;
        this.usedMemory = 0;
    }

    public int getTotalCapacity() { return totalCapacity; }
    public int getUsedMemory() { return usedMemory; }
    public int getAvailableMemory() { return totalCapacity - usedMemory; }

    public boolean allocate(int amount) {
        if (amount <= 0 || amount > getAvailableMemory()) return false;
        usedMemory += amount;
        return true;
    }

    public boolean release(int amount) {
        if (amount <= 0 || amount > usedMemory) return false;
        usedMemory -= amount;
        return true;
    }

    public void displaySpecifications() {
        System.out.println("RAM (MB): Total=" + totalCapacity + ", Used="
                + usedMemory + ", Available=" + getAvailableMemory());
    }
}
