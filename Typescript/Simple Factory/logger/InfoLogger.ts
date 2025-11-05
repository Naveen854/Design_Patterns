import { ILogger } from "./ILogger";

export class InfoLogger implements ILogger {
  public log(message: string){
    console.log(`INFO : ${message}`)
  }
}