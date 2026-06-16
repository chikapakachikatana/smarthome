package smarthome;

public class Main {
    public static void main(String[] args) {

        SmartHome home = new SmartHome();


        SmartLight livingRoomLight = new SmartLight("Living Room Light", RoomType.LIVING_ROOM);
        SmartLight bedroomLight = new SmartLight("Bedroom Light", RoomType.BEDROOM);
        SmartThermostat thermostat = new SmartThermostat("Main Thermostat", RoomType.LIVING_ROOM);
        SmartTV tv = new SmartTV("Living Room TV", RoomType.LIVING_ROOM);


        home.addDevice(livingRoomLight);
        home.addDevice(bedroomLight);
        home.addDevice(thermostat);
        home.addDevice(tv);


        System.out.println("\n=== Initial State ===");
        home.printAllDevices();


        System.out.println("\n=== Controlling Devices ===");
        livingRoomLight.turnOn();
        livingRoomLight.increaseValue();
        livingRoomLight.increaseValue();
        livingRoomLight.increaseValue();

        thermostat.turnOn();
        thermostat.increaseValue();
        thermostat.increaseValue();

        tv.turnOn();
        tv.increaseValue();
        tv.increaseValue();

        bedroomLight.turnOn();


        System.out.println("\n=== Device Statuses ===");
        System.out.println(livingRoomLight.getStatus());
        System.out.println(thermostat.getStatus());
        System.out.println(tv.getStatus());
        System.out.println(bedroomLight.getStatus());


        System.out.println("\n=== Statistics ===");
        SmartHome.HomeStats stats = home.getStats();
        System.out.println(stats);


        System.out.println("\n=== Devices in LIVING_ROOM ===");
        for (SmartDevice device : home.getDevicesByRoom(RoomType.LIVING_ROOM)) {
            System.out.println(device);
        }


        System.out.println("\n=== Turning All Off ===");
        home.turnAllOff();
        home.printAllDevices();
    }
}