package smarthome;

public class SmartTV extends SmartDevice implements Controllable {
    private int volume;

    public SmartTV(String name, RoomType room) {
        super(name, room);
        this.volume = 30;
    }

    @Override
    public void increaseValue() {
        if (volume < 100) {
            volume += 5;
            if (volume > 100) volume = 100;
            System.out.println(name + " volume increased to " + volume + "%");
        } else {
            System.out.println(name + " already at maximum volume");
        }
    }

    @Override
    public void decreaseValue() {
        if (volume > 0) {
            volume -= 5;
            if (volume < 0) volume = 0;
            System.out.println(name + " volume decreased to " + volume + "%");
        } else {
            System.out.println(name + " already at minimum volume");
        }
    }

    @Override
    public String getStatus() {
        return String.format("%s - Volume: %d%%, %s", name, volume, isOn ? "ON" : "OFF");
    }

    public int getVolume() {
        return volume;
    }
}