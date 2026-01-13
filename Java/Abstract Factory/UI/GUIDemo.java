import java.util.Scanner;

interface IButton {
    void press();
}

interface ITextBox {
    void setText(String text);
}

interface UIFactory {
    IButton createButton();
    ITextBox createTextBox();
}

class WinTextBox implements ITextBox {
    @Override
    public void setText(String text){
        System.out.println("Windows TextBox: " + text);
    }
}

class WinButton implements IButton{
    @Override
    public void press(){
        System.out.println("Windows Button Pressed");
    }
}

class MacTextBox implements ITextBox {
    @Override
    public void setText(String text){
        System.out.println("Mac TextBox: " + text);
    }
}

class MacButton implements IButton {
    @Override
    public void press(){
        System.out.println("Mac Button Pressed");
    }
}

class MacFactory implements UIFactory {
    @Override
    public IButton createButton(){
        return new MacButton();
    }

    @Override
    public ITextBox createTextBox(){
        return new MacTextBox();
    }
}   

class WindFactory implements UIFactory{
    @Override
    public IButton createButton(){
        return new WinButton();
    }

    @Override
    public ITextBox createTextBox(){
        return new WinTextBox();
    }
}

class GUIAbstractFactory{
    public static UIFactory createFactory(String osType){
        if(osType.equals("windows")){
            return new WindFactory();
        } else if(osType.equals("mac")){
            return new MacFactory();
        }
        return null;
    }
}

public class GUIDemo {
    public static void main(String[] args) {
        System.out.println("Enter the OS type (mac/windows): ");
        Scanner scanner = new Scanner(System.in);
        String osType = scanner.nextLine();
        scanner.close();

        UIFactory factory = GUIAbstractFactory.createFactory(osType);
        IButton button = factory.createButton();
        ITextBox textBox = factory.createTextBox();

        button.press();
        textBox.setText("Hello World!");
    }
}   