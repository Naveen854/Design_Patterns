import { ILogger } from "./ILogger";

export class ErrorLogger implements ILogger {
  public log(message: string){
    console.log(`ERROR : ${message}`)
  }
}