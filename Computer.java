package computersimulator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** The computer owns/references its internal hardware and manages peripherals. */
public class Computer {
    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;
    private ArrayList<Connectable> peripheralDevices;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Computer name cannot be empty.");
        if (cpu == null || ram == null || storage == null)
            throw new IllegalArgumentException("Computer hardware cannot be null.");
        this.name = name.trim();
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.poweredOn = false;
        this.peripheralDevices = new ArrayList<Connectable>();
    }

    public String getName() { return name; }
    public CPU getCpu() { return cpu; }
    public RAM getRam() { return ram; }
    public Storage getStorage() { return storage; }
    public boolean isPoweredOn() { return poweredOn; }

    public void powerOn() {
        if (!poweredOn) {
            cpu.resetRegisters();
            poweredOn = true;
        }
    }

    public void shutDown() {
        poweredOn = false;
    }

    public void displayPowerStatus() {
        System.out.println("Power: " + (poweredOn ? "ON" : "OFF"));
    }

    public void displaySpecifications() {
        System.out.println("\nComputer: " + name);
        displayPowerStatus();
        cpu.displaySpecifications();
        ram.displaySpecifications();
        storage.displaySpecifications();
        displayConnectedDevices();
    }

    /** Internal hardware replacement is permitted only while powered off. */
    public boolean replaceCPU(CPU newCPU) {
        if (poweredOn || newCPU == null) return false;
        cpu = newCPU;
        return true;
    }

    public boolean upgradeRAM(RAM newRAM) {
        if (poweredOn || newRAM == null) return false;
        ram = newRAM;
        return true;
    }

    public boolean replaceStorage(Storage newStorage) {
        if (poweredOn || newStorage == null) return false;
        storage = newStorage;
        return true;
    }

    /** Adds a peripheral through the shared interface (runtime polymorphism). */
    public boolean connectPeripheral(Connectable device) {
        if (device == null || peripheralDevices.contains(device)) return false;
        if (!device.connect()) return false;
        peripheralDevices.add(device);
        return true;
    }

    public boolean disconnectPeripheral(int index) {
        if (index < 0 || index >= peripheralDevices.size()) return false;
        Connectable device = peripheralDevices.get(index);
        if (!device.disconnect()) return false;
        peripheralDevices.remove(index);
        return true;
    }

    public void displayConnectedDevices() {
        System.out.println("\nConnected peripheral devices:");
        if (peripheralDevices.isEmpty()) {
            System.out.println("No peripheral devices are connected.");
            return;
        }
        for (int i = 0; i < peripheralDevices.size(); i++) {
            System.out.print((i + 1) + ". ");
            peripheralDevices.get(i).displayDeviceInfo();
        }
    }

    public int getConnectedDeviceCount() { return peripheralDevices.size(); }

    /** Read-only view; callers cannot directly modify the computer's collection. */
    public List<Connectable> getPeripheralDevices() {
        return Collections.unmodifiableList(peripheralDevices);
    }
}
