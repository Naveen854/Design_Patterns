// Veg and NonEvg Food
// Interfaces Main Course, Dessert, FoodFactory
// Veg factory will create  veg main course, veg dessert
// NonVeg factory will create  nonveg main course, nonveg dessert
// Abstract Factory to generate factories based on food type

interface IMainCourse {
    prepare(): void
}

interface IDessert {
    serve(): void
}

interface IFoodFactory {
    createMainCourse(): IMainCourse;
    serverDessert(): IDessert;
}

class VegMainCourse implements IMainCourse {
    prepare(): void {
        console.log("Preparing Veg Main Course");
    }
}

class VegDessert implements IDessert{
    serve(): void {
        console.log("Serving Veg Dessert");
    }
}


class NonVegMainCourse implements IMainCourse {
    prepare(): void {
        console.log("Preparing Non-Veg Main Course");
    }
}

class NonVegDessert implements IDessert {
    serve(): void {
        console.log("Serving Non-Veg Dessert");
    }
}

class VegFoodFactory implements IFoodFactory {
    createMainCourse(): IMainCourse {
        return new VegMainCourse();
    }
    serverDessert(): IDessert {
        return new VegDessert();
    }
}

class NonVegFoodFactory implements IFoodFactory {
    createMainCourse(): IMainCourse {
        return new NonVegMainCourse();
    }
    serverDessert(): IDessert {
        return new NonVegDessert();
    }
}

class FoodAbstractFactory {
    static createFoodFactory(foodType: string): IFoodFactory {
        if (foodType.toLowerCase() === "veg") {
            return new VegFoodFactory();
        } else if (foodType.toLowerCase() === "nonveg") {
            return new NonVegFoodFactory();
        }
        throw new Error("Invalid food type");
    }
}

// Client code
function foodDemo(factory: IFoodFactory) {
    const mainCourse: IMainCourse = factory.createMainCourse();
    const dessert: IDessert = factory.serverDessert();
    mainCourse.prepare();
    dessert.serve();
}

// Usage
const vegFactory = FoodAbstractFactory.createFoodFactory("veg");
foodDemo(vegFactory);

const nonVegFactory = FoodAbstractFactory.createFoodFactory("nonveg");
foodDemo(nonVegFactory);