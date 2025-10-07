/*
Name: Nickolas Xie
Student number: 101337215
Section: COMP 1406 E
 */
import java.util.*;

public class AutoPark {
    private final int MAX_ITEMS = 10;
    private static int totalItem = 0;

    private String name;
    private double revenue;

    private int numSales;
    private List<Item> itemsInStock;
    private Map<Item,Integer> salesRecord;
    private List<Item> initialStock;//what we had originally,can be helpful for resetStock possibly
    public AutoPark(String name){//constructor for initialization
        this.name = name;
        this.revenue = 0.0;
        this.numSales = 0;
        this.itemsInStock = new ArrayList<>();
        this.salesRecord = new HashMap<>();
        this.initialStock = new ArrayList<>();
    }
    public boolean addAnItem(Item item){
        if (totalItem<MAX_ITEMS){
            itemsInStock.add(item);
            initialStock.add(item);//add item to the initial stock for reference
            totalItem++;
            return true;
        }
        return false;
    }


    //note that we need to make method to get items in stock because it's private here
    public List<Item> getItemsInStock(){//getter method for items in stock
        return itemsInStock;
    }
    public String[] getItems(){
        String[] itemsForStock = new String[itemsInStock.size()];
        for (int i=0; i<itemsInStock.size(); i++){
            itemsForStock[i] = itemsInStock.get(i).toString();
        }
        return itemsForStock;
    }
    public void recordSale(Item item,int quantity){
        if (salesRecord.containsKey(item)){
            salesRecord.put(item,salesRecord.get(item)+quantity);
        }else{
            salesRecord.put(item,quantity);
        }//keeping record of number of sales for an item
    }
    public String[] getTop3PopularItems(){//top 3 only!
        String[] mostPopular = new String[3];//we only store the top 3 most popular items
        List<Item> topItems = new ArrayList<>();


        if (salesRecord.isEmpty()){//check for when no items have been sold yet
            for (int i=0; i<3; i++){//only do them for the top 3, i<3
                if (i<itemsInStock.size()){
                    mostPopular[i] = itemsInStock.get(i).toString() +" (Sold:0)";
                }else{
                    mostPopular[i] = "";//fill remaining with empty string
                }
            }
            return mostPopular;
        }
        for (Item item:salesRecord.keySet()){
            topItems.add(item);
        }
        for (int i=0; i<topItems.size()-1; i++){//Bubble sort to rank them
            for (int j=0; j<topItems.size()-i-1; j++){
                if(salesRecord.get(topItems.get(j))<salesRecord.get(topItems.get(j+1))){
                    Item temp = topItems.get(j);//use temp to store value first
                    topItems.set(j,topItems.get(j+1));
                    topItems.set(j+1,temp);
                }
            }
        }
        int count=0;//temporarily make a count here
        for(int i=0; i<3; i++){
            if (i<topItems.size()){
                mostPopular[i] = topItems.get(i).toString() +" (Sold:" +salesRecord.get(topItems.get(i)) +")";
                count++;//increment since we filled a slot with item sold
            }

            else{
                if(i<itemsInStock.size()){//check for items in stock which haven't been sold
                    mostPopular[i] = itemsInStock.get(i).toString() +" (Sold: 0)";
                }else{
                    mostPopular[i]="";//or leave it empty otherwise.
                }
            }
        }
        return mostPopular;
    }
    //getter methods and increasing methods
    public int getNumSales() {return numSales;}
    public double getRevenue() {return revenue;}
    public void incrementSales() {this.numSales++;}
    public void increaseRevenue(double amount) {this.revenue += amount;}
    public void resetStock(){
        this.revenue = 0.0;//clears and returns back to normal
        this.numSales = 0;
        this.salesRecord.clear();
        this.itemsInStock.clear();//clear list
        totalItem = 0; //item count is reset and goes back to 0.
        for (Item item:initialStock){
            item.setInvQuantity(10);
            itemsInStock.add(item);//add to the items in stock list
            totalItem++;
        } //then add back the original
        Sedan s1 = new Sedan("Hyundai", "Sonata", "Black", 2020, 35000.00, 10);
        Sedan s2 = new Sedan("BMW", "3 Series", "White", 2022, 42000.00, 10);
        this.addAnItem(s1);
        this.addAnItem(s2);
        SUV suv1 = new SUV("Chevy", "Trailblazer", "Red", 2021, true, 32000.00, 10);
        SUV suv2 = new SUV("Jeep", "Grand Cherokee", "Green", 2018, false, 21000.00, 10);
        this.addAnItem(suv1);
        this.addAnItem(suv2);
        Truck t1 = new Truck("Toyota", "Tacoma", 2019, "goods", true, 28000.00, 10);
        Truck t2 = new Truck("Ford", "Ranger", 2022, "equipment", false, 30000.00, 10);
        this.addAnItem(t1);
        this.addAnItem(t2);
        MiniVan v1 = new MiniVan("Ford", "Transit", 2020, "goods", true, 22000.00, 10);
        MiniVan v2 = new MiniVan("Ram", "ProMaster", 2019, "equipment", false, 19000.00, 10);
        this.addAnItem(v1);
        this.addAnItem(v2);
        Tire tire1 = new Tire(10, 30, true, 390.00, 20);
        Tire tire2 = new Tire(12, 35, false, 320.00, 20);
        this.addAnItem(tire1);
        this.addAnItem(tire2);
    }
    public static AutoPark createPark() {
        AutoPark park = new AutoPark("VroomVille Vehicle Haven");
        totalItem = 0;
        Sedan s1 = new Sedan("Hyundai", "Sonata", "Black", 2020, 35000.00, 10);
        Sedan s2 = new Sedan("BMW", "3 Series", "White", 2022, 42000.00, 10);
        park.addAnItem(s1);
        park.addAnItem(s2);
        SUV suv1 = new SUV("Chevy", "Trailblazer", "Red", 2021, true, 32000.00, 10);
        SUV suv2 = new SUV("Jeep", "Grand Cherokee", "Green", 2018, false, 21000.00, 10);
        park.addAnItem(suv1);
        park.addAnItem(suv2);
        Truck t1 = new Truck("Toyota", "Tacoma", 2019, "goods", true, 28000.00, 10);
        Truck t2 = new Truck("Ford", "Ranger", 2022, "equipment", false, 30000.00, 10);
        park.addAnItem(t1);
        park.addAnItem(t2);
        MiniVan v1 = new MiniVan("Ford", "Transit", 2020, "goods", true, 22000.00, 10);
        MiniVan v2 = new MiniVan("Ram", "ProMaster", 2019, "equipment", false, 19000.00, 10);
        park.addAnItem(v1);
        park.addAnItem(v2);
        Tire tire1 = new Tire(10, 30, true, 390.00, 20);
        Tire tire2 = new Tire(12, 35, false, 320.00, 20);
        park.addAnItem(tire1);
        park.addAnItem(tire2);
        return park;
    }
}