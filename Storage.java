package computersimulator;

/**
 * Common abstract parent for storage devices.
 * Capacity and data amounts are measured in MB.
 */
public abstract class Storage {
    private String deviceName;
    private int totalCapacity;
    private int usedCapacity;

    public Storage(String deviceName, int totalCapacity) {
        if (deviceName == null || deviceName.trim().isEmpty())
            throw new IllegalArgumentException("Storage device name cannot be empty.");
        if (totalCapacity <= 0)
            throw new IllegalArgumentException("Storage capacity must be positive.");
        this.deviceName = deviceName.trim();
        this.totalCapacity = totalCapacity;
        this.usedCapacity = 0;
    }

    public String getDeviceName() { return deviceName; }
    public int getTotalCapacity() { return totalCapacity; }
    public int getUsedCapacity() { return usedCapacity; }
    public int getAvailableCapacity() { return totalCapacity - usedCapacity; }

    /** Simulates reading existing data and returns the estimated time in milliseconds. */
    public abstract double readData(int amount);

    /** Simulates writing new data and returns the estimated time in milliseconds. */
    public abstract double writeData(int amount);

    protected double calculateTime(int amount, double speedMBPerSecond, double latencyMs) {
        return latencyMs + (amount / speedMBPerSecond) * 1000.0;
    }

    protected boolean hasReadableData(int amount) {
        return amount > 0 && amount <= usedCapacity;
    }

    protected boolean canStore(int amount) {
        return amount > 0 && amount <= getAvailableCapacity();
    }

    public boolean storeData(int amount) {
        if (!canStore(amount)) return false;
        usedCapacity += amount;
        return true;
    }

    public boolean removeData(int amount) {
        if (amount <= 0 || amount > usedCapacity) return false;
        usedCapacity -= amount;
        return true;
    }

    public void displaySpecifications() {
        System.out.println(getTypeName() + " - " + deviceName + " (MB): Total="
                + totalCapacity + ", Used=" + usedCapacity
                + ", Available=" + getAvailableCapacity());
    }

    public abstract String getTypeName();
}
