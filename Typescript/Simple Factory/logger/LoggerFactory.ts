import { DebugLogger } from "./DebugLogger";
import { ErrorLogger } from "./ErrorLogger";
import { ILogger } from "./ILogger";
import { InfoLogger } from "./InfoLogger";
import { LogLevel } from "./LogLevel";

export class LoggerFactory {
    public static createLogger (logLevel : LogLevel): ILogger | null {
        switch(logLevel){
            case LogLevel.DEBUG:
                return new DebugLogger();
            case LogLevel.ERROR:
                return new ErrorLogger();
            case LogLevel.INFO:
                return new InfoLogger()
            default:
                return null
        }
    }
}