abstract class NetworkDevice {
    public abstract clone(): NetworkDevice;
    public abstract display(): void;
    public abstract update(newName : string): void;
}


class Router extends NetworkDevice {
    private name: string;
    private ip:string;
    private securityPolicy: string;

    constructor(name: string, ip: string, securityPolicy: string){
        super();
        this.name = name;
        this.ip = ip;
        this.securityPolicy = securityPolicy;
    }

    public override clone(): NetworkDevice {
        return new Router(this.name, this.ip, this.securityPolicy)
    }

    public override display(): void {
        console.log("Router Name : ", this.name);
        console.log("IP Address : ", this.ip);
        console.log("Security Policy : ", this.securityPolicy)
    }

    public override update(newName: string): void{
        this.name = newName
    }
}


class Switch extends NetworkDevice {
    private name: string;
    private protocol: string;

    constructor(name: string, protocol: string){
        super();
        this.name = name;
        this.protocol = protocol;
    }

    public override clone(): NetworkDevice {
        return new Switch(this.name, this.protocol)
    }

    public override display(): void {
        console.log("Switch Name : ", this.name);
        console.log("Protocol : ", this.protocol);
    }

    public override update(newName: string): void{
        this.name = newName
    }
}

(function(){
    const routerPrototype = new Router("Router A", "192.168.1.1", "Firewall Enabled")
    const switchPrototype = new Switch("Switch X", "Ethernet");

    let routerClone = routerPrototype.clone();
    let switchClone = switchPrototype.clone();
    
    console.log("Router Clone");
    routerClone.display();

    console.log("\nSwitch Clone");
    switchClone.display();

    routerClone.update("Router B");
    switchClone.update("Switch Y");

    console.log("\nUpdated Router");
    routerClone.display();

    console.log("\nUdpated Switch");
    switchClone.display();
})()