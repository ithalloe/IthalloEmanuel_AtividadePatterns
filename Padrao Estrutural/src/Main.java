public class Main {
    public static void main(String[] args) {
        LegacyLogger legacy = new LegacyLogger();          // instancia o legado
        Logger logger = new LegacyLoggerAdapter(legacy);   // adapta para a interface nova
        Application app = new Application(logger);         // cliente recebe apenas Logger
        app.run();
    }
}
