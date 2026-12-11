package computersimulator;

/** Solid State Drive: flash storage with faster simulated access than an HDD. */
public class SSD extends Storage {
    private static final double SPEED_MB_PER_SECOND = 550.0;
    private static final double ACCESS_LATENCY_MS = 0.1;

    public SSD(String deviceName, int totalCapacity) {
        super(deviceName, totalCapacity);
    }

    @Override
    public double readData(int amount) {
        if (!hasReadableData(amount))
            throw new IllegalArgumentException("SSD read failed: requested data is not available.");
        return calculateTime(amount, SPEED_MB_PER_SECOND, ACCESS_LATENCY_MS);
    }

    @Override
    public double writeData(int amount) {
        if (!storeData(amount))
            throw new IllegalArgumentException("SSD write failed: invalid amount or insufficient space.");
        return calculateTime(amount, SPEED_MB_PER_SECOND, ACCESS_LATENCY_MS);
    }

    @Override
    public String getTypeName() { return "SSD"; }
}
