public class Main {
    public static void main(String[] args) {

        Product product1 = new Product(1, "Морковь", 120, "Овощи");
        Product product2 = new Product(1, "Баклажан", 150, "Овощи");
        Product product3 = new Product(2, "Яблоко", 100, "Фрукты");
        Product product4 = new Product(3, "Груша", 180, "Фрукты");

        System.out.println(product1.toString());
        System.out.println(product1.equals(product2));

        Product[] products1 = {product1, product4, product3};
        Product[] products2 = {product1, product2, product3, product4};
        Product[] products3 = {product3, product4};

        Order order1 = new Order("Иванов", products1);
        Order order2 = new Order("Иванов", products1);
        Order order3 = new Order("Иванов", products2);
        Order order4 = new Order("Петров", products2);
        Order order5 = new Order("Петров", products3);

        System.out.println(order1.toString());
        System.out.println(order2.toString());
        System.out.println(order3.toString());
        System.out.println(order4.toString());
        System.out.println(order5.toString());

        System.out.println(order1.equals(order2));
        System.out.println(order2.equals(order3));
        System.out.println(order3.equals(order4));
        System.out.println(order4.equals(order5));

    }
}