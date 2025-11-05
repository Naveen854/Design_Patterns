package logger;

public class LoggerFactory {
    public static ILogger createLogger(LogLevel logLevel){
        switch(logLevel){
            case DEBUG:
                return new DebugLogger();
            default:
                return null;
        }
    }
}