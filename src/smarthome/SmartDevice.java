package smarthome;

public abstract class SmartDevice {
    protected String name;
    protected boolean isOn;
    protected RoomType room;

    public SmartDevice(String name, RoomType room) {
        this.name = name;
        this.room = room;
        this.isOn = false;
    }


    public final void turnOn() {
        this.isOn = true;
        System.out.println(name + " turned ON");
    }

    public final void turnOff() {
        this.isOn = false;
        System.out.println(name + " turned OFF");
    }

    public boolean isOn() {
        return isOn;
    }

    public String getName() {
        return name;
    }

    public RoomType getRoom() {
        return room;
    }


    public abstract String getStatus();

    @Override
    public String toString() {
        return String.format("%s [%s] - %s", name, room, isOn ? "ON" : "OFF");
    }
}