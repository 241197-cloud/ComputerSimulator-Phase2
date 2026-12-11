package computersimulator;

/** Shared capability for peripheral devices that can connect to a computer. */
public interface Connectable {
    String getDeviceName();
    boolean isConnected();
    boolean connect();
    boolean disconnect();
    void displayDeviceInfo();
}
