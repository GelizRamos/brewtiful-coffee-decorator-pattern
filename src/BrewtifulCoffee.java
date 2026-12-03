public class BrewtifulCoffee {
    public static void main(String[] args) {
        
        Coffee order1 = new BlackCoffee();
        System.out.println(order1.getDescription());
        System.out.println("Cost: ₱" + order1.getCost());

        System.out.println("----------------------");

        Coffee order2 = new Milk(new BlackCoffee());
        System.out.println(order2.getDescription());
        System.out.println("Cost: ₱" + order2.getCost());

        System.out.println("----------------------");

        Coffee order3 = new CaramelSyrup(new Milk(new BlackCoffee()));
        System.out.println(order3.getDescription());
        System.out.println("Cost: ₱" + order3.getCost());
    }
}