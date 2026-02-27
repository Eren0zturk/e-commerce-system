package ecommerce;

/*
 * @author Eren
 */

public class CreditCard {
private String creditCardNumber;
    private String expirationDate;
    private String securityCode;
    private User cardUser;

    public CreditCard(String creditCardNumber, String expirationDate, String securityCode, User cardUser) {
        this.creditCardNumber = creditCardNumber;
        this.expirationDate = expirationDate;
        this.securityCode = securityCode;
        this.cardUser = cardUser;
    }

    public String getCreditCardNumber() {
        return creditCardNumber;
    }

    public void setCreditCardNumber(String creditCardNumber) {
        this.creditCardNumber = creditCardNumber;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    public String getSecurityCode() {
        return securityCode;
    }

    public void setSecurityCode(String securityCode) {
        this.securityCode = securityCode;
    }

    public User getCardUser() {
        return cardUser;
    }

    public void setCardUser(User cardUser) {
        this.cardUser = cardUser;
    }
    
    
    public String getMaskedCardInfos(){
        return "Card informations:\n" + "\nCard User: " + this.getCardUser() + "\nCard number: **** **** **** " + creditCardNumber.substring(12) + "\nExpiration Date: " + this.expirationDate + "\nSecurity Code: " + "**" + securityCode.substring(securityCode.length() - 1);
    }
    
    
    public String getLastFourDigits() {
    return this.creditCardNumber.substring(12);
}
    
    
    @Override
    public String toString() {
    return "CreditCard {\n" +
           "  Number : **** **** **** " + getLastFourDigits() + "\n" +
           "  User   : " + cardUser.getName() + "\n" +
           '}';
    }
}
