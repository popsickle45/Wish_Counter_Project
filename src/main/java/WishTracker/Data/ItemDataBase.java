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
        AllList.add(new Item("Arlecchino" , 5 , "Limited " , "Character"));
        AllList.add(new Item("Albedo", 5 , "Limited" , "Character"));
        AllList.add(new Item("Alhaitham" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Aloy" , 5 , "Collab" , "Character"));
        AllList.add(new Item("Arataki Itto" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Baizu" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Chasca" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Chiori" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Citlali" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Chlorinde" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Columbina" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Cyno" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Dehya" , 5 , "Standard" , "Character"));
        AllList.add(new Item("Diluc" , 5 , "Standard" , "Character"));
        AllList.add(new Item("Durin" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Emilie" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Escoffier" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Eula" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Ganyu" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Hu Tao" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Ineffa" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Jean" , 5 , "Limited" , "Character"));
        AllList.add(new Item("Kaedehara Kazuha" , 5 , "Limited" , "Character"));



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
