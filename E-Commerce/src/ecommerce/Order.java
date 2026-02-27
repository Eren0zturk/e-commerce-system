package ecommerce;

/*
 * @author Eren
 */

public class Order {
private User orderer;
    private Cart cart;
    private CreditCard usedCard;

    public Order(User orderer, Cart cart, CreditCard usedCard) {
        this.orderer = orderer;
        this.cart = cart;
        this.usedCard = usedCard;
    }

    public User getOrderer() {
        return orderer;
    }

    public Cart getCart() {
        return cart;
    }

    public CreditCard getUsedCard() {
        return usedCard;
    }

    
    
    public void confirmOrder(){
        System.out.println("Processing order for " + orderer.getName() + "...");
        
        for (int i = 0; i < cart.getProducts().size(); i++){
            Product product = cart.getProducts().get(i);
            int quantity = cart.getQuantities().get(i);
        
        if (product.getStockAmount() >= quantity){
            product.decreaseStock(quantity);
            System.out.println("Ordered " + quantity + " units of " + product.getName() + ".");
            orderer.addOrderedProduct(product);
        } else {
            System.out.println("Insufficient stock for " + product.getName() + ".");
            }
        }
        
        System.out.println("Payment card: " + usedCard.getLastFourDigits());
        cart.clearCart();
        System.out.println("Order completed successfully.");
    }

    @Override
    public String toString() {
    return "Order {\n" +
           "  Orderer  : " + orderer + "\n" +
           "  Cart     : " + cart + "\n" +
           "  UsedCard : " + usedCard + "\n" +
           '}';
    }
}
