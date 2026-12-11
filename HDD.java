package computersimulator;

/** Hard Disk Drive: mechanical storage with a comparatively higher access time. */
public class HDD extends Storage {
    private static final double SPEED_MB_PER_SECOND = 120.0;
    private static final double ACCESS_LATENCY_MS = 8.0;

    public HDD(String deviceName, int totalCapacity) {
        super(deviceName, totalCapacity);
    }

    @Override
    public double readData(int amount) {
        if (!hasReadableData(amount))
            throw new IllegalArgumentException("HDD read failed: requested data is not available.");
        return calculateTime(amount, SPEED_MB_PER_SECOND, ACCESS_LATENCY_MS);
    }

    @Override
    public double writeData(int amount) {
        if (!storeData(amount))
            throw new IllegalArgumentException("HDD write failed: invalid amount or insufficient space.");
        return calculateTime(amount, SPEED_MB_PER_SECOND, ACCESS_LATENCY_MS);
    }

    @Override
    public String getTypeName() { return "HDD"; }
}
