package WishTracker.Model;
//takes in the input from the user
public class Item {
    private String name ;
    private int rarity;
    private String type;
    private String category;

   /* Item(){
        name = "Unknown ";
        rarity = 0;
        type = "S/L";
        Category = "w/C";
    }
    */
 /*
 this takes user input for the item they pulled
  */
    Item(String name , int rarity , String type , String category){
        this.name = name;
        this.rarity = rarity;
        this.type = type;
        this.category = category;
    }
    public String getName(){
        return name;
    }
    public int getRarity(){
        return rarity;
    }
    public String getType(){
        return type;
    }
    public String getCategory(){
        return category;
    }

    public void SetName(String name) {
        this.name = name;
    }
    public void SetRarity(int rarity){
        this.rarity = rarity;
    }
    public void SetType(String type){
        this.type = type;
    }
    public void SetCategory(String category){
        this.category = category;
    }




}
