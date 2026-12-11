package computersimulator;

import java.util.Scanner;

/** Console menu for Phase 1 and Phase 2 functionality. */
public class Main {
    private static final Scanner input = new Scanner(System.in);

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(input.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid integer."); }
        }
    }

    private static int positiveInt(String prompt) {
        int value;
        do {
            value = readInt(prompt);
            if (value <= 0) System.out.println("Value must be positive.");
        } while (value <= 0);
        return value;
    }

    private static double positiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(input.nextLine().trim());
                if (Double.isFinite(value) && value > 0) return value;
            } catch (NumberFormatException e) { /* show validation below */ }
            System.out.println("Enter a positive number.");
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This value cannot be empty.");
        }
    }

    private static Computer createComputer() {
        System.out.println("=== Create Computer ===");
        String name = readText("Computer name: ");
        String model = readText("CPU model: ");
        int cores = positiveInt("CPU cores: ");
        double speed = positiveDouble("Clock speed (GHz): ");
        int ramCapacity = positiveInt("RAM capacity (MB): ");
        Storage storage = createStorage();
        return new Computer(name, new CPU(model, cores, speed), new RAM(ramCapacity), storage);
    }

    private static Storage createStorage() {
        System.out.println("Storage type: 1. HDD  2. SSD");
        int type;
        do {
            type = readInt("Choose storage type: ");
            if (type != 1 && type != 2) System.out.println("Choose 1 or 2.");
        } while (type != 1 && type != 2);
        String name = readText("Storage device name: ");
        int capacity = positiveInt("Storage capacity (MB): ");
        return type == 1 ? new HDD(name, capacity) : new SSD(name, capacity);
    }

    private static void result(boolean success) {
        System.out.println(success ? "Operation successful." : "Operation rejected. No changes made.");
    }

    private static void requirePowerOff(Computer computer) {
        if (computer.isPoweredOn()) System.out.println("Turn the computer OFF before replacing internal hardware.");
    }

    private static void storageRead(Computer computer) {
        if (!computer.isPoweredOn()) {
            System.out.println("Power on the computer before reading from storage.");
            return;
        }
        int amount = positiveInt("Amount to read (MB): ");
        try {
            double time = computer.getStorage().readData(amount);
            System.out.printf("Read completed using %s. Estimated access time: %.2f ms%n",
                    computer.getStorage().getTypeName(), time);
        } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }

    private static void storageWrite(Computer computer) {
        if (!computer.isPoweredOn()) {
            System.out.println("Power on the computer before writing to storage.");
            return;
        }
        int amount = positiveInt("Amount to write (MB): ");
        try {
            double time = computer.getStorage().writeData(amount);
            System.out.printf("Write completed using %s. Estimated access time: %.2f ms%n",
                    computer.getStorage().getTypeName(), time);
        } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }

    private static void upgradeHardware(Computer computer) {
        System.out.println("\n--- Hardware Upgrade (computer must be OFF) ---");
        System.out.println("1. Replace CPU\n2. Upgrade RAM\n3. Replace storage\n0. Back");
        int choice = readInt("Choice: ");
        if (choice >= 1 && choice <= 3) {
            if (computer.isPoweredOn()) { requirePowerOff(computer); return; }
            if (choice == 1) {
                CPU cpu = new CPU(readText("New CPU model: "), positiveInt("New CPU cores: "),
                        positiveDouble("New clock speed (GHz): "));
                result(computer.replaceCPU(cpu));
            } else if (choice == 2) {
                RAM ram = new RAM(positiveInt("New RAM capacity (MB): "));
                result(computer.upgradeRAM(ram));
            } else {
                Storage storage = createStorage();
                result(computer.replaceStorage(storage));
            }
        } else if (choice != 0) System.out.println("Invalid choice.");
    }

    private static void connectDevice(Computer computer) {
        System.out.println("1. Printer\n2. Keyboard");
        int type = readInt("Device type: ");
        String name = readText("Device name: ");
        Connectable device;
        if (type == 1) device = new Printer(name);
        else if (type == 2) device = new Keyboard(name);
        else { System.out.println("Invalid device type."); return; }
        result(computer.connectPeripheral(device));
    }

    private static void showMenu() {
        System.out.println("\n========== COMPUTER SIMULATOR ==========");
        System.out.println("1. Power ON");
        System.out.println("2. Shut down");
        System.out.println("3. Display computer specifications");
        System.out.println("4. Display power status");
        System.out.println("5. Display RAM information");
        System.out.println("6. Allocate RAM");
        System.out.println("7. Release RAM");
        System.out.println("8. Display storage information");
        System.out.println("9. Store data (Phase 1)");
        System.out.println("10. Remove data (Phase 1)");
        System.out.println("11. Reset CPU registers");
        System.out.println("12. Read data from storage (polymorphism)");
        System.out.println("13. Write data to storage (polymorphism)");
        System.out.println("14. Replace / upgrade internal hardware");
        System.out.println("15. Connect a peripheral device");
        System.out.println("16. Disconnect a peripheral device");
        System.out.println("17. Display connected peripheral devices");
        System.out.println("0. Exit");
    }

    public static void main(String[] args) {
        Computer computer = createComputer();
        while (true) {
            showMenu();
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1:
                    computer.powerOn();
                    computer.displayPowerStatus();
                    break;
                case 2:
                    computer.shutDown();
                    computer.displayPowerStatus();
                    break;
                case 3:
                    computer.displaySpecifications();
                    break;
                case 4:
                    computer.displayPowerStatus();
                    break;
                case 5:
                    computer.getRam().displaySpecifications();
                    break;
                case 6:
                case 7:
                case 9:
                case 10:
                case 11:
                    if (!computer.isPoweredOn()) {
                        System.out.println("Power on the computer first.");
                        break;
                    }
                    if (choice == 6) result(computer.getRam().allocate(readInt("Amount (MB): ")));
                    else if (choice == 7) result(computer.getRam().release(readInt("Amount (MB): ")));
                    else if (choice == 9) result(computer.getStorage().storeData(readInt("Amount (MB): ")));
                    else if (choice == 10) result(computer.getStorage().removeData(readInt("Amount (MB): ")));
                    else { computer.getCpu().resetRegisters(); System.out.println("Registers reset."); }
                    break;
                case 8:
                    computer.getStorage().displaySpecifications();
                    break;
                case 12:
                    storageRead(computer);
                    break;
                case 13:
                    storageWrite(computer);
                    break;
                case 14:
                    upgradeHardware(computer);
                    break;
                case 15:
                    connectDevice(computer);
                    break;
                case 16:
                    computer.displayConnectedDevices();
                    if (computer.getConnectedDeviceCount() > 0) {
                        int index = readInt("Enter device number to disconnect: ") - 1;
                        result(computer.disconnectPeripheral(index));
                    }
                    break;
                case 17:
                    computer.displayConnectedDevices();
                    break;
                case 0:
                    input.close();
                    System.out.println("Exiting Computer Simulator.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
