class Desktop {
  private motherboard!: string;
  private cpu!: string;
  private gpu!: string;
  private ram!: string;
  private storage!: string;
  private monitor!: string;

  public setMotherboard(motherboard: string): void {
    this.motherboard = motherboard;
  }

  public getMotherboard(): string {
    return this.motherboard;
  }

  public setCpu(cpu: string): void {
    this.cpu = cpu;
  }

  public getCpu(): string {
    return this.cpu;
  }

  public setGpu(gpu: string): void {
    this.gpu = gpu;
  }

  public getGpu(): string {
    return this.gpu;
  }

  public setRam(ram: string): void {
    this.ram = ram;
  }

  public getRam(): string {
    return this.ram;
  }

  public setStorage(storage: string): void {
    this.storage = storage;
  }

  public getStorage(): string {
    return this.storage;
  }

  public setMemory(storage: string): void {
    this.storage = storage;
  }

  public getMemory(): string {
    return this.storage;
  }


  public setMonitor(monitor: string): void {
    this.monitor = monitor;
  }

  public getMonitor(): string {
    return this.monitor;
  }

  public display(): void {
    console.log(`Desktop Configuration:
        Motherboard: ${this.motherboard}
        CPU: ${this.cpu}
        GPU: ${this.gpu}
        RAM: ${this.ram}
        Storage: ${this.storage}
        Monitor: ${this.monitor}`);
  }
}

abstract class DesktopBuilder {
  protected desktop =  new Desktop();

  public abstract buildMotherboard(): void;
  public abstract buildCpu(): void;
  public abstract buildGpu(): void;
  public abstract buildRam(): void;
  public abstract buildStorage(): void;
  public abstract buildMonitor(): void;

  public getDesktop(): Desktop {
    return this.desktop;
  }
}

class DellDesktopBuilder extends DesktopBuilder {
    public buildGpu() : void{
        this.desktop.setGpu("NVIDIA GeForce RTX 3060");
    }

    public buildMotherboard() : void {
        this.desktop.setMotherboard("Dell OEM Motherboard");
    }

    public buildMonitor(): void {
        this.desktop.setMonitor("Dell 33-inch 4K Monitor");
    }

    public buildRam(): void {
        this.desktop.setMemory("16GB DDR4 RAM");
    }

    public buildStorage(): void {
        this.desktop.setStorage("1TB SSD");
    }

    public buildCpu() : void {
        this.desktop.setCpu("Intel Core i7-11700K");
    }
}

class DesktopDirector {
    public static build(builder: DesktopBuilder) : Desktop {
        builder.buildMotherboard();
        builder.buildCpu();
        builder.buildGpu();
        builder.buildRam();
        builder.buildStorage();
        builder.buildMonitor();
        return builder.getDesktop();
    }
}

function demoBuilderPattern() {
    const dellBuilder = new DellDesktopBuilder();
    const desktop = DesktopDirector.build(dellBuilder);
    desktop.display();
}

demoBuilderPattern();