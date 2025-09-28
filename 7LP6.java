class SmartDevice {
    String deviceId;

    SmartDevice(String deviceId) {
        this.deviceId = deviceId;
    }

    void status() {
        System.out.println("Device " + deviceId + " is active.");
    }
}

class SmartClassroom extends SmartDevice {
    SmartClassroom(String deviceId) {
        super(deviceId);
    }

    void controlLighting() {
        System.out.println("Classroom " + deviceId + " lighting adjusted.");
    }

    void controlAC() {
        System.out.println("Classroom " + deviceId + " AC temperature set.");
    }

    void controlProjector() {
        System.out.println("Classroom " + deviceId + " projector turned on.");
    }
}

class SmartLab extends SmartDevice {
    SmartLab(String deviceId) {
        super(deviceId);
    }

    void manageEquipment() {
        System.out.println("Lab " + deviceId + " equipment managed.");
    }

    void safetySystem() {
        System.out.println("Lab " + deviceId + " safety systems checked.");
    }
}

class SmartLibrary extends SmartDevice {
    SmartLibrary(String deviceId) {
        super(deviceId);
    }

    void trackOccupancy() {
        System.out.println("Library " + deviceId + " occupancy tracked.");
    }

    void checkBookAvailability() {
        System.out.println("Library " + deviceId + " book availability updated.");
    }
}

public class SmartCampus {
    public static void main(String[] args) {
        SmartDevice[] devices = {
            new SmartClassroom("C101"),
            new SmartLab("L202"),
            new SmartLibrary("LIB303")
        };

        for (SmartDevice device : devices) {
            device.status();

            if (device instanceof SmartClassroom) {
                SmartClassroom c = (SmartClassroom) device;
                c.controlLighting();
                c.controlAC();
                c.controlProjector();
            } else if (device instanceof SmartLab) {
                SmartLab l = (SmartLab) device;
                l.manageEquipment();
                l.safetySystem();
            } else if (device instanceof SmartLibrary) {
                SmartLibrary lib = (SmartLibrary) device;
                lib.trackOccupancy();
                lib.checkBookAvailability();
            }

            System.out.println();
        }
    }
}
