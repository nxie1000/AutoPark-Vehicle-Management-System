public abstract class PersonalVehicle extends Vehicle {
    private String color;

    public PersonalVehicle(String make, String model, String color, int year,
                           double price, int invQuantity){
        super(make, model, year, price, invQuantity);
        this.color = color;
    }
    public String getColor(){return color;}

    public String toString(){
        return getYear() + " " + getMake() + ", " + getModel() + " (" + getColor() +
                "), price $" + String.format("%,.2f",getPrice()) + " each";
        //PER THE FORUM, WE DON'T NEED TO LIST HOW MANY ARE IN STOCK/SOLD FROM STOCK
    }
}
