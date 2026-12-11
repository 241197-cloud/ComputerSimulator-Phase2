# MiniComputer — Phase 2 (built on Phase 1)

**Course:** Object-Oriented Programming  
**Language:** Java 8+  
**Package:** `computersimulator`

This version extends the supplied Phase 1 project. It keeps the original `Computer`, `CPU`, `RAM`, and `Main` structure and the Phase 1 RAM/storage capacity operations, while changing `Storage` into an abstract parent and adding specialized storage and peripheral devices.

## 1. Phase 2 requirements coverage

| Assignment requirement | Implementation |
|---|---|
| Redesign `Storage` as abstract | `Storage.java` is declared `abstract`; it contains shared name/capacity/used-capacity state and common storage methods. |
| Abstract read/write operations | `readData(int)` and `writeData(int)` are abstract methods. |
| At least two concrete storage subclasses | `HDD` and `SSD` extend `Storage` and override both operations. |
| Meaningful difference between storage types | HDD simulation uses 120 MB/s and 8 ms latency; SSD uses 550 MB/s and 0.1 ms latency. These are illustrative simulation values, not hardware benchmarks. |
| `Connectable` interface | Declares device name/status, `connect`, `disconnect`, and information display. |
| At least two peripheral implementations | `Printer` and `Keyboard` implement `Connectable`. |
| Computer manages peripherals through common interface | `Computer` stores `ArrayList<Connectable>`, not a collection of concrete Printer/Keyboard types. |
| Connect, disconnect, display devices | `connectPeripheral`, `disconnectPeripheral`, and `displayConnectedDevices`. |
| Replace/upgrade internal hardware | `replaceCPU`, `upgradeRAM`, and `replaceStorage`. |
| Internal replacement only when OFF | Each replacement method rejects the operation while powered on. |
| Runtime polymorphism | Computer stores storage as `Storage` and peripherals as `Connectable`; overridden methods execute according to the actual object type. |
| Preserve Phase 1 | Power, specs, RAM allocate/release, storage capacity/store/remove, CPU register reset, and console menu remain. |

## 2. Class responsibilities and relationships

- **Computer:** coordinates the computer; has one CPU, one RAM module, one `Storage` reference, and zero or more `Connectable` peripherals.
- **CPU:** stores CPU specifications and the accumulator/program-counter registers.
- **RAM:** manages total, used, and available memory and validates allocation/release.
- **Storage (abstract):** owns common storage capacity state and defines the required read/write contract.
- **HDD / SSD:** concrete storage implementations with different simulated speeds and access latencies.
- **Connectable (interface):** defines the shared contract for connectable peripheral devices.
- **Printer / Keyboard:** concrete peripheral implementations of that contract.
- **Main:** creates the computer and provides the interactive console menu.

### Relationships
- `Computer` has-a `CPU`, `RAM`, and `Storage` (one of each).
- `HDD` and `SSD` inherit from `Storage`.
- `Printer` and `Keyboard` implement `Connectable`.
- `Computer` manages zero or more peripheral objects through `Connectable`.

## 3. Polymorphism explained

**Storage polymorphism:** `Computer.storage` is declared as `Storage`. The menu calls `computer.getStorage().readData(amount)` without checking whether the object is an HDD or SSD. Java selects the overridden implementation at runtime.

**Peripheral polymorphism:** `Computer` stores peripherals in `ArrayList<Connectable>`. It invokes `connect()`, `disconnect()`, and `displayDeviceInfo()` through the interface. The actual object (Printer or Keyboard) supplies the implementation.

## 4. Storage simulation model

All capacities and amounts are measured in MB. Estimated time is:

`time (ms) = access latency (ms) + (amount (MB) / speed (MB/s)) × 1000`

| Type | Simulated transfer speed | Simulated access latency |
|---|---:|---:|
| HDD | 120 MB/s | 8.0 ms |
| SSD | 550 MB/s | 0.1 ms |

The computer must be ON for the console read/write commands. A read succeeds only if the requested amount is positive and already stored. A write succeeds only if the amount is positive and enough free capacity exists. A successful write updates used storage. A read does not change used storage.

These values are deliberately simplified to make the difference visible in a classroom simulation.

## 5. Hardware replacement rules

- The computer must be OFF before replacing CPU, RAM, or storage.
- A null replacement component is rejected.
- Replacing RAM creates a new empty RAM module; the old module's allocated-memory state is not transferred.
- Replacing storage creates a new empty storage device; data on the previous simulated device is not copied.
- CPU replacement uses the new CPU's initial register state.
- The program rejects a replacement while the computer is ON and leaves the existing component unchanged.

## 6. Console menu

1. Power ON
2. Shut down
3. Display computer specifications
4. Display power status
5. Display RAM information
6. Allocate RAM
7. Release RAM
8. Display storage information
9. Store data (Phase 1 operation)
10. Remove data (Phase 1 operation)
11. Reset CPU registers
12. Read data from storage
13. Write data to storage
14. Replace / upgrade internal hardware
15. Connect a peripheral device
16. Disconnect a peripheral device
17. Display connected peripheral devices
0. Exit

## 7. How to run in NetBeans

1. Extract `ComputerSimulator_Phase2.zip`.
2. In NetBeans choose **File → Open Project** and select the extracted `ComputerSimulator` folder.
3. Open `Source Packages → computersimulator` to view the Java classes.
4. Run the project (`F6` / Run Project).
5. The project uses the Ant `build.xml` and the main class is `computersimulator.Main`.

The source is Java 8 compatible. If NetBeans does not recognize the folder automatically, create a Java Application project and copy all files from `src/computersimulator` into the same package.

## 8. Suggested demonstration sequence

1. Create a computer and choose HDD as its initial storage.
2. Power ON and display specifications.
3. Allocate a valid RAM amount, then attempt an amount larger than available to show validation.
4. Write a valid amount to storage, then read an amount no greater than the stored amount.
5. Connect a Printer and a Keyboard; display the connected list.
6. Disconnect one device and display the list again.
7. Attempt to upgrade RAM while ON; show that it is rejected.
8. Shut down the computer.
9. Replace the HDD with an SSD and upgrade RAM.
10. Power ON and display specifications to show the new hardware.
11. Write/read data on the SSD and compare its estimated time with the HDD simulation if demonstrated on a second computer/device.

## 9. Important note about Phase 3

This delivery intentionally implements Phase 1 and Phase 2 only. CPU instruction execution, Program/Instruction classes, Fetch–Decode–Execute, custom exceptions, and program loading belong to Phase 3 and have not been added here.

## 10. Files

- `src/computersimulator/*.java` — complete source code.
- `UML.dot` — editable UML source.
- `UML.png` — rendered UML diagram.
- `demonstration.txt` — suggested live demo script.
- `build.xml` — Ant build file.
