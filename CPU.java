package computersimulator;

/** Represents the processor and its basic registers. */
public class CPU {
    private String model;
    private int cores;
    private int accumulator;
    private int programCounter;
    private double clockSpeed;

    public CPU(String model, int cores, double clockSpeed) {
        if (model == null || model.trim().isEmpty())
            throw new IllegalArgumentException("CPU model cannot be empty.");
        if (cores <= 0 || !Double.isFinite(clockSpeed) || clockSpeed <= 0)
            throw new IllegalArgumentException("Invalid CPU specifications.");
        this.model = model.trim();
        this.cores = cores;
        this.clockSpeed = clockSpeed;
        resetRegisters();
    }

    public String getModel() { return model; }
    public int getCores() { return cores; }
    public double getClockSpeed() { return clockSpeed; }
    public int getAccumulator() { return accumulator; }
    public int getProgramCounter() { return programCounter; }

    public void setAccumulator(int value) { accumulator = value; }

    public boolean setProgramCounter(int value) {
        if (value < 0) return false;
        programCounter = value;
        return true;
    }

    public void resetRegisters() {
        accumulator = 0;
        programCounter = 0;
    }

    public void displaySpecifications() {
        System.out.println("CPU: " + model + ", " + cores + " cores, "
                + clockSpeed + " GHz, ACC=" + accumulator + ", PC=" + programCounter);
    }
}
