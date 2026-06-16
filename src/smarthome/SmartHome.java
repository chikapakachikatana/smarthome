package smarthome;

import java.util.ArrayList;
import java.util.List;

public class SmartHome {
    private List<SmartDevice> devices;

    public SmartHome() {
        this.devices = new ArrayList<>();
    }


    public void addDevice(SmartDevice device) {
        devices.add(device);
        System.out.println("Added device: " + device.getName());
    }


    public boolean removeDevice(String name) {
        return devices.removeIf(device -> device.getName().equals(name));
    }


    public void turnAllOn() {
        for (SmartDevice device : devices) {
            device.turnOn();
        }
    }


    public void turnAllOff() {
        for (SmartDevice device : devices) {
            device.turnOff();
        }
    }


    public List<SmartDevice> getDevicesByRoom(RoomType room) {
        List<SmartDevice> result = new ArrayList<>();
        for (SmartDevice device : devices) {
            if (device.getRoom() == room) {
                result.add(device);
            }
        }
        return result;
    }


    public void printAllDevices() {
        System.out.println("=== All Devices ===");
        for (SmartDevice device : devices) {
            System.out.println(device);
        }
        System.out.println("===================");
    }


    public HomeStats getStats() {
        return new HomeStats(devices);
    }


    public static class HomeStats {
        private int totalDevices;
        private int devicesOn;
        private int devicesOff;

        public HomeStats(List<SmartDevice> devices) {
            this.totalDevices = devices.size();
            this.devicesOn = 0;
            this.devicesOff = 0;

            for (SmartDevice device : devices) {
                if (device.isOn()) {
                    devicesOn++;
                } else {
                    devicesOff++;
                }
            }
        }

        public int getTotalDevices() {
            return totalDevices;
        }

        public int getDevicesOn() {
            return devicesOn;
        }

        public int getDevicesOff() {
            return devicesOff;
        }

        public double getOnPercentage() {
            if (totalDevices == 0) return 0.0;
            return (double) devicesOn / totalDevices * 100;
        }

        @Override
        public String toString() {
            return String.format(
                    "Home Statistics: Total: %d, ON: %d, OFF: %d, ON Percentage: %.1f%%",
                    totalDevices, devicesOn, devicesOff, getOnPercentage()
            );
        }
    }
}