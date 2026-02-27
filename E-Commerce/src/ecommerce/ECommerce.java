package ecommerce;

/*
 * @author Eren
 */
public class ECommerce {
    public static void main(String[] args) {
       Product laptop = new Product("Dell G3 15 Gaming Laptop", "Silver", "Electronics", 10, 2.5, "High performance gaming laptop");
        Product phone = new Product("Iphone 16 Pro", "Black", "Electronics", 20, 0.9, "Latest model smartphone");
        Product book = new Product("Java Programming", "Blue", "Books", 50, 0.8, "Learn Java programming");
        
        
        User user = new User("melihsrt", "Melih", "Sert", "20/08/1987", "password123", 
                           "melih.sert@example.com", "123 Mustafa Kemal Sokak", "321 Cumhuriyet Sokak");
        
        
        CreditCard card1 = new CreditCard("1234567812345678", "12/25", "123", user);
        CreditCard card2 = new CreditCard("8765432187654321", "06/24", "456", user);
        
        System.out.println("\n--- Credit Card Operations Test ---");
        user.addCreditCard(card1);
        user.addCreditCard(card2);
        user.addCreditCard(card1);
        
        System.out.println(card1.getMaskedCardInfos());
        
        
        System.out.println("\n--- Favorite Products Test ---");
        user.addFavProduct(laptop);
        user.addFavProduct(phone);
        user.addFavProduct(laptop);
        
        
        System.out.println("\n--- Cart Operations Test ---");
        Cart cart = new Cart();
        
        
        cart.addProduct(laptop, 2);
        cart.addProduct(phone, 1);
        cart.addProduct(laptop, 1);
        cart.addProduct(book, 3);
        
        
        cart.listProducts();
        
        
        cart.removeProduct(phone, 1);
        cart.removeProduct(laptop, 1);
        
        
        
        cart.listProducts();
        
        
        System.out.println("\n--- Order Processing Test ---");
        Order order = new Order(user, cart, card1);
        order.confirmOrder();
        
        
        System.out.println("\n--- Post-Order Stock Status ---");
        System.out.println("Laptop stock: " + laptop.getStockAmount());
        System.out.println("Book stock: " + book.getStockAmount());
        
        
        System.out.println("\n--- Ordered Products Test ---");
        user.addOrderedProduct(laptop);
        user.addOrderedProduct(book);
        user.addOrderedProduct(laptop);
        
        
        System.out.println("\n--- Cart Clearance Test ---");
        cart.addProduct(phone, 2);
        cart.listProducts();
        cart.clearCart();
        cart.listProducts();
    }
}

