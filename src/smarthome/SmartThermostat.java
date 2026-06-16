package smarthome;

public class SmartThermostat extends SmartDevice implements Controllable {
    private int temperature;

    public SmartThermostat(String name, RoomType room) {
        super(name, room);
        this.temperature = 22;
    }

    @Override
    public void increaseValue() {
        if (temperature < 35) {
            temperature++;
            System.out.println(name + " temperature increased to " + temperature + "°C");
        } else {
            System.out.println(name + " already at maximum temperature");
        }
    }

    @Override
    public void decreaseValue() {
        if (temperature > 5) {
            temperature--;
            System.out.println(name + " temperature decreased to " + temperature + "°C");
        } else {
            System.out.println(name + " already at minimum temperature");
        }
    }

    @Override
    public String getStatus() {
        return String.format("%s - Temperature: %d°C, %s", name, temperature, isOn ? "ON" : "OFF");
    }

    public int getTemperature() {
        return temperature;
    }
}