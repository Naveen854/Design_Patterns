import java.util.Scanner;

interface IMainCourse {
    void prepare();
}

interface IDessert {
    void serve();
}

interface IFoodFactory {
    IMainCourse createMainCourse();
    IDessert createDessert();
}

class VegMainCourse implements IMainCourse {
    @Override
    public void prepare(){
        System.out.println("Preparing vegetarian main course.");
    }
}

class VegDessert implements IDessert {
    @Override
    public void serve(){
        System.out.println("Serving vegetarian dessert.");
    }
}

class NonVegMainCourse implements IMainCourse {
    @Override
    public void prepare(){
        System.out.println("Preparing non-vegetarian main course.");
    }
}

class NonVegDessert implements IDessert {
    @Override
    public void serve(){
        System.out.println("Serving non-vegetarian dessert.");
    }
}

class VegFoodFactory implements IFoodFactory {
    @Override
    public IMainCourse createMainCourse() {
        return new VegMainCourse();
    }

    @Override
    public IDessert createDessert() {
        return new VegDessert();
    }
}


class NonVegFoodFactory implements IFoodFactory {
    @Override
    public IMainCourse createMainCourse() {
        return new NonVegMainCourse();
    }

    @Override
    public IDessert createDessert() {
        return new NonVegDessert();
    }
}

class FoodFactory {
    public static IFoodFactory createFoodFactory(String choice) {
        if(choice.equals("veg")) {
            return new VegFoodFactory();
        } else if(choice.equals("non-veg")) {
            return new NonVegFoodFactory();
        }
        return null;
    }
}

public class FoodDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter food type (veg/non-veg): ");
        String choice = scanner.nextLine().toLowerCase();

        IFoodFactory foodFactory = FoodFactory.createFoodFactory(choice);
        if(foodFactory != null) {
            IMainCourse mainCourse = foodFactory.createMainCourse();
            IDessert dessert = foodFactory.createDessert();

            mainCourse.prepare();
            dessert.serve();
        } else {
            System.out.println("Invalid food type selected.");
        }

        scanner.close();
    }
}