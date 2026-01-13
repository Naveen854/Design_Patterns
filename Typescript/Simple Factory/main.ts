import { ILogger } from "./logger/ILogger";
import { LoggerFactory } from "./logger/LoggerFactory";
import { LogLevel } from "./logger/LogLevel";

function main() {
  const debugLogger: ILogger | null = LoggerFactory.createLogger(
    LogLevel.DEBUG
  );
  debugLogger?.log("This is a debug test log");

  const errorLogger: ILogger | null = LoggerFactory.createLogger(
    LogLevel.ERROR
  );
  errorLogger?.log("This is a error test log");

  const InfoLogger: ILogger | null = LoggerFactory.createLogger(LogLevel.INFO);
  InfoLogger?.log("This is a info test log");
}

main()