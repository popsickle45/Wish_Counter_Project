package WishTracker.Model;
//one single pull
import java.time.LocalDate;
public class Wish {
    private Item item;
    private String BannerType;// type of banners like standard and limited
    private int WishCnt; // how many wish they took
    private LocalDate Date; //which fate they pulled

   public Wish(Item item , String BannerType , int Wishcnt , LocalDate Date){
        this.item = item;
        this.BannerType = BannerType;
        this.WishCnt = Wishcnt;
        this.Date = Date;
    }

    public Item getItem() {
        return item;
    }
    public String getBannerType(){
        return BannerType;
    }
    public int Wishcnt(){
        return WishCnt;
    }
    public LocalDate getDate() {
        return Date;
    }

    public void setBannerType(String BannerType) {
        this.BannerType = BannerType;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public void setDate(LocalDate Date) {
        this.Date = Date;
    }
    public void setWishCnt(int Wishcnt){
        this.WishCnt = Wishcnt;
    }

}
