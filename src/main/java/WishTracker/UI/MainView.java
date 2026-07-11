package WishTracker.UI;
//contain the main UI
import WishTracker.Model.Wish;
import WishTracker.Model.Item;
import WishTracker.Data.WishLog;
import WishTracker.Data.ItemDataBase;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
public class MainView extends Application{
    private ListView<String> historylist = new ListView<>();
    private int pullNumber;
    private Label totalWishesLabel = new Label();
    private Label totalPrimogemsLabel = new Label();
    private Label estimatedCostLabel = new Label();
    private Label characterPityLabel = new Label();
    private Label weaponPityLabel = new Label();
    private Label standardPityLabel = new Label();
    private Label beginnerPityLabel = new Label();
    private Label chronicledPityLabel = new Label();

    @Override
    // this is JavaFX's official entry point,
    // automatically called when the app launches. Stage represents the actual window on screen.
    public void start(Stage stage){
        ComboBox<String> bannerBox = new ComboBox<>();//A dropdown menu
        bannerBox.getItems().addAll("Character-Limited", "weapon" , "Standard" , "Beginner" , "Chronicle");
        bannerBox.setPromptText("Banner Type");

        ComboBox<String> itemBox = new ComboBox<>();
        for (Item item : ItemDataBase.getAllList()){
            itemBox.getItems().add(item.getName());// fills the dropdown with the items of the list
        }
        itemBox.setPromptText("Item Name:");

        TextField PullNumberField = new TextField(); // plain input text
        PullNumberField.setPromptText("Pull number: ");

        DatePicker DatePicker = new DatePicker(LocalDate.now()); // built in calender widget

        Button logButton = new Button("Log Wish");

        logButton.setOnAction(e ->{
            /*this says "when this button is clicked, run the following code." The e -> part means "here's an event,
             and here's what to do when it happens" — it's a shorthand way of writing a small piece of behavior without
              creating a whole separate method.*/
            String Banner = bannerBox.getValue();// reads whatever the user currently has selected/entered
            String itemName = itemBox.getValue();
            String pullText = PullNumberField.getText();// reads the raw text file
            LocalDate Date  = DatePicker.getValue();
            if(Banner == null || itemName == null || pullText == null || Date == null ){
                return;
            }
            Item SelectedItem = ItemDataBase.findByName(itemName);
            int pullNumber = Integer.parseInt(pullText);//converting text to int for calculations

            Wish newWish = new Wish(SelectedItem , Banner , pullNumber , Date);
            WishLog.AddWish(newWish);

            refreshHistoryList();
            refreshStats();

            PullNumberField.clear();//clears the field after submission

        });
        /*HBox — arranges its child elements side-by-side, horizontally, in a row.
          VBox — stacks its child elements vertically, one on top of another.
          new Insets(10) — adds 10 pixels of padding/space around the edges of a container.
          Scene — represents everything visible inside the window at once (the whole layout tree).
          stage.setScene(...), stage.setTitle(...), stage.show() — attach the scene to the window,
          set the window's title bar text, and actually make the window appear.*/
        HBox formRow = new HBox(10, bannerBox, itemBox, PullNumberField, DatePicker, logButton);
        formRow.setPadding(new Insets(10));

        VBox StatsBox = new VBox(5 ,totalWishesLabel, totalPrimogemsLabel , estimatedCostLabel,
                characterPityLabel , weaponPityLabel , standardPityLabel , beginnerPityLabel ,
                chronicledPityLabel);

        VBox root = new VBox(10 , formRow , StatsBox ,historylist);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root , 700 ,900);
        stage.setScene(scene);
        stage.setTitle("Genshin Wish Tracker");
        stage.show();
        refreshStats();

    }
    private void refreshHistoryList(){
        historylist.getItems().clear();
        for(Wish wish : WishLog.getAllWishes()){
            String line = wish.getDate() + " | " + wish.getBannerType() + " | " +
                    wish.getItem().getName() + " ( " + wish.getItem().getRarity() + " *) ";
            historylist.getItems().add(line);
        }
    }

    private void refreshStats(){
        totalWishesLabel.setText("Total Wishes : "+  WishLog.getTotalWishes());
        totalPrimogemsLabel.setText("Total Primogems Spent : "+ WishLog.getTotalPrimos());
        estimatedCostLabel.setText(String.format("Estimated Cost : $ %.2f ", WishLog.getEstimateCost() ));
        characterPityLabel.setText("Character Pity: " + WishLog.getPityConuter("character-Limited"));
        weaponPityLabel.setText("Weapon Pity: "+ WishLog.getPityConuter("Weapon"));
        standardPityLabel.setText("Standard Pity : " + WishLog.getPityConuter("Standard"));
        beginnerPityLabel.setText("Beginner Banner Pity : " + WishLog.getPityConuter("Beginner"));
        chronicledPityLabel.setText("Chronicled Pity : "+ WishLog.getPityConuter("Chronicled"));
    }


}
