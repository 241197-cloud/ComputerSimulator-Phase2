package computersimulator;

/** A peripheral keyboard. */
public class Keyboard implements Connectable {
    private String deviceName;
    private boolean connected;

    public Keyboard(String deviceName) {
        if (deviceName == null || deviceName.trim().isEmpty())
            throw new IllegalArgumentException("Keyboard name cannot be empty.");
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
        System.out.println("Keyboard: " + deviceName + " | Status: " + (connected ? "Connected" : "Disconnected"));
    }
}
