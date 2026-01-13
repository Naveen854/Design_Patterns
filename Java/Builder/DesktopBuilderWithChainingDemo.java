class Desktop {
    private String graphicsCard;
    private String memory;
    private String motherboard;
    private String monitor;
    private String storage;
    private String processor;

    public void display(){
        System.out.println("Desktop Configuration:");
        System.out.println("Graphics Card: " + graphicsCard);
        System.out.println("Monitor: " + monitor);
        System.out.println("Memory: " + memory);
        System.out.println("Storage: " + storage);
        System.out.println("Processor: " + processor);
    }

    public String getGraphicsCard() {
        return graphicsCard;
    }

    public void setGraphicsCard(String graphicsCard) {
        this.graphicsCard = graphicsCard;
    }

    public void setMotherboard(String motherboard) {
        this.motherboard = motherboard;
    }

    public String getMotherBoard() {
        return motherboard;
    }

    public String getMonitor() {
        return monitor;
    }

    public void setMonitor(String monitor) {
        this.monitor = monitor;
    }

    public String getMemory() {
        return memory;
    }

    public void setMemory(String memory) {
        this.memory = memory;
    }

    public String getStorage() {
        return storage;
    }

    public void setStorage(String storage){
        this.storage = storage;
    }

    public String getProcessor(){
        return processor;
    }

    public void setProcessor(String processor){
        this.processor = processor;
    }
}

abstract class DesktopBuilder {
    Desktop desktop;
    
    abstract DesktopBuilder buildGraphicsCard();

    abstract DesktopBuilder buildMotherboard();
    
    abstract DesktopBuilder buildMonitor();
    
    abstract DesktopBuilder buildMemory();
    
    abstract DesktopBuilder buildStorage();

    abstract DesktopBuilder buildProcessor();

    Desktop build(){
        return desktop;
    }
}

class DellDesktopBuilder extends DesktopBuilder {
    DellDesktopBuilder(){
        desktop = new Desktop();
    }

    @Override
    public DesktopBuilder buildGraphicsCard() {
        desktop.setGraphicsCard("NVIDIA GeForce RTX 3060");
        return this;
    }

    @Override
    public DesktopBuilder buildMotherboard() {
        desktop.setMotherboard("Dell OEM Motherboard");
        return this;
    }

    @Override
    public DesktopBuilder buildMonitor() {
        desktop.setMonitor("Dell 33-inch 4K Monitor");
        return this;
    }

    @Override
    public DesktopBuilder buildMemory() {
        desktop.setMemory("16GB DDR4 RAM");
        return this;
    }

    @Override
    public DesktopBuilder buildStorage() {
        desktop.setStorage("1TB SSD");
        return this;
    }

    @Override
    public DesktopBuilder buildProcessor() {
        desktop.setProcessor("Intel Core i7-11700K");
        return this;
    }
}

class HPDesktopBuilder extends DesktopBuilder {

    HPDesktopBuilder(){
        desktop = new Desktop();
    }

    @Override
    public DesktopBuilder buildGraphicsCard() {
        desktop.setGraphicsCard("AMD Radeon RX 6600 XT");
        return this;
    }

    @Override
    public DesktopBuilder buildMotherboard(){
        desktop.setMotherboard("HP OEM Motherboard");
        return this;
    }


    @Override
    public DesktopBuilder buildMonitor() {
        desktop.setMonitor("HP 32-inch QHD Monitor");
        return this;
    }

    @Override
    public DesktopBuilder buildMemory() {
        desktop.setMemory("16GB DDR4 RAM");
        return this;
    }

    @Override
    public DesktopBuilder buildStorage() {
        desktop.setStorage("512GB SSD + 1TB HDD");
        return this;
    }

    @Override
    public DesktopBuilder buildProcessor() {
        desktop.setProcessor("AMD Ryzen 7 5800X");
        return this;
    }
}

//Director for Normal Builder Pattern
class DesktopDirector{
    public static Desktop build(DesktopBuilder builder) {
        return builder.buildGraphicsCard().
               buildMotherboard().
               buildMonitor().
               buildMemory().
               buildStorage().
               buildProcessor().
               build();
    }
}


public class DesktopBuilderWithChainingDemo {
    public static void main(String[] args) {
        DesktopDirector director = new DesktopDirector();

        // DellDesktopBuilder dellDesktopBuilder = new DellDesktopBuilder();
        // Desktop dellDesktop = director.build(dellDesktopBuilder);
        //dellDesktop.display();

        HPDesktopBuilder hpDesktopBuilder = new HPDesktopBuilder();
        Desktop hpDesktop = director.build(hpDesktopBuilder);
        hpDesktop.display();
    }
}