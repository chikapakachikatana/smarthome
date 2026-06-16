package smarthome;

public class SmartLight extends SmartDevice implements Controllable {
    private int brightness;

    public SmartLight(String name, RoomType room) {
        super(name, room);
        this.brightness = 50;
    }

    @Override
    public void increaseValue() {
        if (brightness < 100) {
            brightness += 10;
            if (brightness > 100) brightness = 100;
            System.out.println(name + " brightness increased to " + brightness + "%");
        } else {
            System.out.println(name + " already at maximum brightness");
        }
    }

    @Override
    public void decreaseValue() {
        if (brightness > 0) {
            brightness -= 10;
            if (brightness < 0) brightness = 0;
            System.out.println(name + " brightness decreased to " + brightness + "%");
        } else {
            System.out.println(name + " already at minimum brightness");
        }
    }

    @Override
    public String getStatus() {
        return String.format("%s - Brightness: %d%%, %s", name, brightness, isOn ? "ON" : "OFF");
    }

    public int getBrightness() {
        return brightness;
    }
}