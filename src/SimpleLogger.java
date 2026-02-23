import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public class SimpleLogger {

    private static final Logger logger =
            Logger.getLogger(SimpleLogger.class.getName());

    static {
        try {
            File dir = new File("src/logs");
            dir.mkdirs();

            FileHandler fileHandler =
                    new FileHandler("src/logs/log.log", true);

            fileHandler.setFormatter(new Formatter() {
                @Override
                public String format(LogRecord record) {
                    return String.format(
                            "%1$tF %1$tT [%2$s] %3$s%n",
                            record.getMillis(),
                            record.getLevel(),
                            record.getMessage()
                    );
                }
            });

            logger.addHandler(fileHandler);
            logger.setUseParentHandlers(false);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void info(String message) {
        logger.info(message);
    }

    public static void error(String message) {
        logger.severe(message);
    }
}