package ecommerce;

/*
 * @author Eren
 */

public class Product {
private String name;
    private String color;
    private String category;
    private int stockAmount;
    private double weight;
    private String description;

    public Product(String name, String color, String category, int stockAmount, double weight, String description) {
        this.name = name;
        this.color = color;
        this.category = category;
        this.stockAmount = stockAmount;
        this.weight = weight;
        this.description = description;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getStockAmount() {
        return stockAmount;
    }

    public void setStockAmount(int stockAmount) {
        this.stockAmount = stockAmount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void decreaseStock(int amount){
    if(stockAmount >= amount){
        stockAmount -= amount;
    } else {
        System.out.println("Not enough stock for " + name + " product. ");
        }
    }

    @Override
    public String toString() {
    return "Product {\n" +
           "  Name         : " + name + "\n" +
           "  Color        : " + color + "\n" +
           "  Category     : " + category + "\n" +
           "  Stock Amount : " + stockAmount + "\n" +
           "  Weight       : " + weight + "\n" +
           "  Description  : " + description + "\n" +
           '}';
    }
}
