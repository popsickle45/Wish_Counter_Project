package WishTracker.Model;
//takes in the input from the user
public class Item {
    private String name ;
    private int rarity;
    private String BannerType;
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
    public Item(String name , int rarity , String BannerType , String category){
        this.name = name;
        this.rarity = rarity;
        this.BannerType = BannerType;
        this.category = category;
    }
    public String getName(){
        return name;
    }
    public int getRarity(){
        return rarity;
    }
    public String getBannerType(){
        return BannerType;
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
        this.BannerType = BannerType;
    }
    public void SetCategory(String category){
        this.category = category;
    }




}
