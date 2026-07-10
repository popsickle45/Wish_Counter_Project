package WishTracker.Data;
// database
import WishTracker.Model.Item;
import java.util.ArrayList;
import java.util.List;
public class ItemDataBase {

    private static List<Item> AllList = new ArrayList<>();
    /*
     this is the list of all items in the game
     class ItemDatabase:
    - a List<Item> containing all items
    - constructor or static block that fills the list with real characters/weapons
    - getAllItems() -> returns the whole list
    - findByName(String name) -> searches list, returns matching Item (or null if not found)
      */
    static {
        AllList.add(new Item("Arlechino" , 5 , "Limited " , "Character"));

    }

    public static List<Item> getAllList (){
        return AllList; //returns all the data
    }

    public static Item findByName(String name){
        for (Item item : AllList){
            if (item.getName().equalsIgnoreCase(name)){ //finding the item ignoring cases
                return item;
            }
        }
        return null;

    }

}
