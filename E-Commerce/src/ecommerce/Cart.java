package ecommerce;

import java.util.ArrayList;

/*
 * @author Eren
 */

public class Cart {
private ArrayList<Product> products;
    private ArrayList<Integer> quantities;
    
    public Cart(){
    products = new ArrayList<>();
    quantities = new ArrayList<>();
   }
    
    public void addProduct(Product product, int quantity){
    int index = products.indexOf(product);
        if (index >= 0){
        quantities.set(index, quantities.get(index) + quantity);  
        } else {
        products.add(product);
        quantities.add(quantity);
        }
        System.out.println(product.getName() + " added to cart (" + quantity + " pcs).");

    }
    
    public void removeProduct(Product product, int quantity){
        int index = products.indexOf(product);
        if(index >= 0){
        int currentQty = quantities.get(index);
        if(quantity >= currentQty){
        products.remove(index);
        quantities.remove(index);
        System.out.println(product.getName() + " completely removed from cart.");
        } else {
        quantities.set(index, currentQty - quantity);
        System.out.println(quantity + " items of " + product.getName() + " removed from cart.");
            } 
        } else {
            System.out.println(product.getName() + " not found in cart.");
        }
    }
    
    public void clearCart(){
    products.clear();
    quantities.clear();
    System.out.println("Cart has been cleared.");
    }
    
    
    public void listProducts(){
        System.out.println("Product list: ");
        if (products.size() == 0){
            System.out.println("Your product list is empty.");
        } else {
        for(int i = 0; i < products.size(); i++){
            System.out.println(quantities.get(i) + " units of " + products.get(i));
            }
        }
    }
    
    public ArrayList<Product> getProducts() {
        return products;
    }

    public ArrayList<Integer> getQuantities() {
        return quantities;
    }

    @Override
    public String toString() {
    return "Cart {\n" +
           "  Products   : " + products + "\n" +
           "  Quantities : " + quantities + "\n" +
           '}';
    }
}
