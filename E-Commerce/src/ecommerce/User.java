package ecommerce;

import java.util.ArrayList;

/*
 * @author Eren
 */

public class User {
private String userName;
    private String name;
    private String surname;
    private String dateOfBirth;
    private String password;
    private String eMail;
    private String homeAdress;
    private String workAdress;
    private ArrayList<Product> ordered;
    private ArrayList<Product> favProducts;
    private ArrayList<CreditCard> creditCards;

    public User(String userName, String name, String surname, String dateOfBirth, String password, String eMail, String homeAdress, String workAdress) {
        this.userName = userName;
        this.name = name;
        this.surname = surname;
        this.dateOfBirth = dateOfBirth;
        this.password = password;
        this.eMail = eMail;
        this.homeAdress = homeAdress;
        this.workAdress = workAdress;
        this.ordered = new ArrayList<>();
        this.favProducts = new ArrayList<>();
        this.creditCards = new ArrayList<>();
    }


    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String geteMail() {
        return eMail;
    }

    public void seteMail(String eMail) {
        this.eMail = eMail;
    }

    public String getHomeAdress() {
        return homeAdress;
    }

    public void setHomeAdress(String homeAdress) {
        this.homeAdress = homeAdress;
    }

    public String getWorkAdress() {
        return workAdress;
    }

    public void setWorkAdress(String workAdress) {
        this.workAdress = workAdress;
    }

    public ArrayList<Product> getOrdered() {
        return ordered;
    }

    public void setOrdered(ArrayList<Product> ordered) {
        this.ordered = ordered;
    }

    public ArrayList<Product> getFavProducts() {
        return favProducts;
    }

    public void setFavProducts(ArrayList<Product> favProducts) {
        this.favProducts = favProducts;
    }

    public ArrayList<CreditCard> getCreditCard() {
        return creditCards;
    }

    public void setCreditCard(ArrayList<CreditCard> creditCards) {
        this.creditCards = creditCards;
    }
    
    
    public void addOrderedProduct(Product product){
        if(!this.ordered.contains(product)){
            this.ordered.add(product);
            System.out.println(product.getName() + " added to your order history.");
        } else {
            System.out.println(product.getName() + " is already in your order history.");
        }   
    }
    
    
    public void addCreditCard(CreditCard creditCard){
    if(!this.creditCards.contains(creditCard)){
        this.creditCards.add(creditCard);
        System.out.println("Card ending with " + creditCard.getLastFourDigits() + " successfully added");
    } else {
        System.out.println("Card ending with " + creditCard.getLastFourDigits() + " is already registered.");
        }
    }
    
    
    public void addFavProduct(Product product){
        if(!this.favProducts.contains(product)){
        favProducts.add(product);
        System.out.println(product.getName() + " added to favorite products. ");
        } else {
        System.out.println(product.getName() + " is already added to favorite products. ");
        }
    }

    @Override
    public String toString() {
    return "User {\n" +
           "  userName    : " + userName + "\n" +
           "  name        : " + name + "\n" +
           "  surname     : " + surname + "\n" +
           "  dateOfBirth : " + dateOfBirth + "\n" +
           "  eMail       : " + eMail + "\n" +
           "  homeAdress  : " + homeAdress + "\n" +
           "  workAdress  : " + workAdress + "\n" +
           "  ordered     : " + ordered + "\n" +
           "  favProducts : " + favProducts + "\n" +
           "  creditCards : " + creditCards + "\n" +
           '}';
    }
}
