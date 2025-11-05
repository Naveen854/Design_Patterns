import { ILogger } from "./ILogger";

export class DebugLogger implements ILogger {
  public log(message: string){
    console.log(`DEBUG : ${message}`)
  }
}