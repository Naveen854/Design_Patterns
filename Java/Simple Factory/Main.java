import logger.*;

public class Main {
    public static void main(String[] args){
        ILogger debugLogger = LoggerFactory.createLogger(LogLevel.DEBUG);
        ILogger errorLogger = LoggerFactory.createLogger(LogLevel.ERROR);
        ILogger infoLogger = LoggerFactory.createLogger(LogLevel.INFO);

        debugLogger.log("This is a test debug log");
        
        errorLogger.log("This is a test error log");

        infoLogger.log("This is a test info log");
    }
}