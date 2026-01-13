interface IButton {
    press(): void;
}

interface ITextBox {
    setText(text: String): void;
}

interface IUIFactory {
    createButton(): IButton;
    createTextBox(): ITextBox;
}

class MacButton implements IButton {
    press(): void {
        console.log("Mac Button Pressed");
    }
}

class MacTextBox implements ITextBox {
    setText(text: String): void {
        console.log("Mac TextBox: " + text);
    }
}

class WinButton implements IButton {
    press(): void {
        console.log("Windows Button Pressed");
    }
}

class WinTextBox implements ITextBox {
    setText(text: String): void {
        console.log("Windows TextBox: " + text);
    }
}

class MacUIFactory implements IUIFactory {
    createButton(): IButton {
        return new MacButton();
    }
    createTextBox(): ITextBox {
        return new MacTextBox();
    }
}

class WinUIFactory implements IUIFactory {
    createButton(): IButton {
        return new WinButton();
    }
    createTextBox(): ITextBox {
        return new WinTextBox();
    }
}

class GUIAbstractFactory {
    static createFactory(osType: string): IUIFactory {
        if (osType.toLowerCase() === "mac") {
            return new MacUIFactory();
        } else if (osType.toLowerCase() === "windows") {
            return new WinUIFactory();
        } else {
            throw new Error("Unsupported OS Type");
        }
    }
}

// Client code
function guiDemo(osType: string) {
    const factory: IUIFactory = GUIAbstractFactory.createFactory(osType);
    const button: IButton = factory.createButton();
    const textBox: ITextBox = factory.createTextBox();

    button.press();
    textBox.setText("Hello World!");
}

// Usage
guiDemo("windows");