package computersimulator;

/** A peripheral printer. */
public class Printer implements Connectable {
    private String deviceName;
    private boolean connected;

    public Printer(String deviceName) {
        if (deviceName == null || deviceName.trim().isEmpty())
            throw new IllegalArgumentException("Printer name cannot be empty.");
        this.deviceName = deviceName.trim();
        this.connected = false;
    }

    @Override public String getDeviceName() { return deviceName; }
    @Override public boolean isConnected() { return connected; }
    @Override public boolean connect() {
        if (connected) return false;
        connected = true;
        return true;
    }
    @Override public boolean disconnect() {
        if (!connected) return false;
        connected = false;
        return true;
    }
    @Override public void displayDeviceInfo() {
        System.out.println("Printer: " + deviceName + " | Status: " + (connected ? "Connected" : "Disconnected"));
    }
}
