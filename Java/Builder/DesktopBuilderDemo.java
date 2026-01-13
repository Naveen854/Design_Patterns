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
    
    public abstract void buildGraphicsCard();

    public abstract void buildMotherboard();
    
    public abstract void buildMonitor();
    
    public abstract void buildMemory();
    
    public abstract void buildStorage();

    public abstract void buildProcessor();

    public Desktop getDesktop(){
        return desktop;
    }
}

class DellDesktopBuilder extends DesktopBuilder {

    DellDesktopBuilder(){
        desktop = new Desktop();
    }

    @Override
    public void buildGraphicsCard() {
        desktop.setGraphicsCard("NVIDIA GeForce RTX 3060");
    }

    @Override
    public void buildMotherboard() {
        desktop.setMotherboard("Dell OEM Motherboard");
    }

    @Override
    public void buildMonitor() {
        desktop.setMonitor("Dell 33-inch 4K Monitor");
    }

    @Override
    public void buildMemory() {
        desktop.setMemory("16GB DDR4 RAM");
    }

    @Override
    public void buildStorage() {
        desktop.setStorage("1TB SSD");
    }

    @Override
    public void buildProcessor() {
        desktop.setProcessor("Intel Core i7-11700K");
    }
}

class HPDesktopBuilder extends DesktopBuilder {

    HPDesktopBuilder(){
        desktop = new Desktop();
    }

    @Override
    public void buildGraphicsCard() {
        desktop.setGraphicsCard("AMD Radeon RX 6600 XT");
    }

    @Override
    public void buildMotherboard(){
        desktop.setMotherboard("HP OEM Motherboard");
    }


    @Override
    public void buildMonitor() {
        desktop.setMonitor("HP 32-inch QHD Monitor");
    }

    @Override
    public void buildMemory() {
        desktop.setMemory("16GB DDR4 RAM");
    }

    @Override
    public void buildStorage() {
        desktop.setStorage("512GB SSD + 1TB HDD");
    }

    @Override
    public void buildProcessor() {
        desktop.setProcessor("AMD Ryzen 7 5800X");
    }
}

//Director for Normal Builder Pattern
class DesktopDirector {
    public static Desktop build(DesktopBuilder builder) {
        builder.buildGraphicsCard();
        builder.buildMotherboard();
        builder.buildMonitor();
        builder.buildMemory();
        builder.buildStorage();
        builder.buildProcessor();
        return builder.getDesktop();
    }
}

public class DesktopBuilderDemo {
    public static void main(String[] args) {
        DesktopDirector director = new DesktopDirector();

        DellDesktopBuilder dellDesktopBuilder = new DellDesktopBuilder();
        Desktop dellDesktop = director.build(dellDesktopBuilder);
        dellDesktop.display();

        // HPDesktopBuilder hpDesktopBuilder = new HPDesktopBuilder();
        // Desktop hpDesktop = director.build(hpDesktopBuilder);
        // hpDesktop.display();
    }
}