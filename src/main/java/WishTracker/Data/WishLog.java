package WishTracker.Data;
//contains wish log manually putting
import WishTracker.Model.Wish;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
public class WishLog {

    private static List<Wish> AllWishes = new ArrayList<>();
    // Adding a new wish to the log
    public static void AddWish(Wish wish){
        AllWishes.add(wish);
        SortByDate();
    }
    public static void SortByDate(){
        AllWishes.sort(Comparator.comparing(Wish::getDate));//comparing with other dates
    }
    public static List<Wish> getAllWishes(){
        return AllWishes;//returning the wish log if they want
    }
    public static int getPityConuter(String BannerType){
        int pity = 0;
        for (int i = AllWishes.size()-1 ; i>=0;i--){
            Wish wish = AllWishes.get(i);
            if (!wish.getBannerType().equalsIgnoreCase(BannerType)){
                continue;//only checks the wishes of the following categories
            }
            if(wish.getItem().getRarity() == 5 ){
                break;
            }
            pity++;
        }
        return pity;
    }
    public static int getTotalWishes(){
        return AllWishes.size();
    }
    public static int getTotalPrimos(){
        return getTotalWishes()*160;
    }
    public static double getEstimateCost(){
        double primo = getTotalPrimos();
        return primo/1.62;

    }

}
