public class Main {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        ConsoleDisplay display = new ConsoleDisplay();
        FanController fan = new FanController();

        station.subscribe(display);
        station.subscribe(fan);

        station.setTemperature(26);   // display + fan notificados
        station.setTemperature(30);   // display + fan notificados

        station.unsubscribe(display); // remove o display

        station.setTemperature(27);   // apenas fan notificado
    }
}
