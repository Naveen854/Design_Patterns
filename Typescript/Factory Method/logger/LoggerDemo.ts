interface ILogger{
    log(message: string): void;
}

interface ILoggerFactory{
    createLogger(): ILogger;
}

class DebugLogger implements ILogger{
    log(message: string): void {
        console.log(`[DEBUG]: ${message}`);
    }
}

class ErrorLogger implements ILogger{
    log(message: string): void {
        console.log(`[ERROR]: ${message}`);
    }
}

class InfoLogger implements ILogger{
    log(message: string): void {
        console.log(`[INFO]: ${message}`);
    }
}

class DebugLoggerFactory implements ILoggerFactory{
    createLogger(): ILogger {
        return new DebugLogger();
    }
}

class ErrorLoggerFactory implements ILoggerFactory{
    createLogger(): ILogger {
        return new ErrorLogger();
    }
}

class InfoLoggerFactory implements ILoggerFactory{
    createLogger(): ILogger {
        return new InfoLogger();
    }
}

// Client code
function loggerDemo(factory: ILoggerFactory, message: string) {
    const logger: ILogger = factory.createLogger();
    logger.log(message);
}

// Usage
const debugFactory = new DebugLoggerFactory();
loggerDemo(debugFactory, "This is a debug message.");

const errorFactory = new ErrorLoggerFactory();
loggerDemo(errorFactory, "This is an error message.");

const infoFactory = new InfoLoggerFactory();
loggerDemo(infoFactory, "This is an info message.");