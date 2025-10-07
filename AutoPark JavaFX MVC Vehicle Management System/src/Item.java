public abstract class Item {
    private double price;
    private int invQuantity;
    private int soldQuantity;

    public Item(double price, int invQuantity){
        this.price = price;
        this.invQuantity = invQuantity;
        this.soldQuantity = 0;
    }


    public double sellUnits(int amount){
        if( amount > 0 && invQuantity >= amount){
            invQuantity -= amount;
            soldQuantity += amount;
            return amount * price;
        }
        return 0;
    }

    public void setInvQuantity(int newQuantity){this.invQuantity = newQuantity;}
    public double getPrice(){return price;}
    public int getInvQuantity(){return invQuantity;}
    public int getSoldQuantity(){return soldQuantity;}
}
