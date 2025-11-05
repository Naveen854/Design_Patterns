import logger.*;

public class Main {
    public static void main(String[] args){
        ILogger debugLogger = LoggerFactory.createLogger(LogLevel.DEBUG);
        debugLogger.log("This is a test debug log");
    }
}