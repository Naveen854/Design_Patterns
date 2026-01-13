interface ILogger{
    void log(String message);
}

class DebugLogger implements ILogger {
    @Override
    public void log(String message){
        System.out.println("[DEBUG] - " + message);
    }
}

class ErrorLogger implements ILogger {
    @Override
    public void log(String message){
        System.out.println("[ERROR] - " + message);
    }
}

class InfoLogger implements ILogger {
    @Override
    public void log(String message){
        System.out.println("[INFO] - " + message);
    }
}

interface ILoggerFactory {
    ILogger createLogger();
}

class DebugLoggerFactory implements ILoggerFactory{
    @Override
    public ILogger createLogger(){
        return new DebugLogger();
    }
}

class ErrorLoggerFactory implements ILoggerFactory{
    @Override
    public ILogger createLogger(){
        return new ErrorLogger();
    }
}

class InfoLoggerFactory implements ILoggerFactory{
    @Override
    public ILogger createLogger(){
        return new InfoLogger();
    }
}


public class LoggerDemo {
    public static void main(String[] args){
        DebugLoggerFactory debugLoggerFactory = new DebugLoggerFactory();
        ILogger debugLogger = debugLoggerFactory.createLogger();
        debugLogger.log("This is a debug test message for logging");

        InfoLoggerFactory infoLoggerFactory = new InfoLoggerFactory();
        ILogger infoLogger = infoLoggerFactory.createLogger();
        infoLogger.log("This is a info test message for logging");

        ErrorLoggerFactory errorLoggerFactory = new ErrorLoggerFactory();
        ILogger errorLogger = errorLoggerFactory.createLogger();
        errorLogger.log("This is a error test message for logging");
    }
}