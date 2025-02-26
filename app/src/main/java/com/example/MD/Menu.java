package com.example.MD;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;

import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

//import static com.example.MD.MainActivity.bluetoothSerialmain;
//import static com.example.MD.MainActivity.i;


public class Menu extends AppCompatActivity {

    TextView menu_dish1, menu_dish2, menu_dish3, menu_dish4, menu_dish5, menu_dish1_rate, menu_dish2_rate, menu_dish3_rate, menu_dish4_rate, menu_dish5_rate, dish1_quant, dish2_quant, dish3_quant, dish4_quant, dish5_quant, menu_total;
    Button  dish1_addbtn, dish2_addbtn, dish3_addbtn,dish4_addbtn, dish5_addbtn, dish1_miunsbtn, dish2_miunsbtn, dish3_miunsbtn, dish4_miunsbtn, dish5_miunsbtn;
    public static ArrayList<Orderitem> arrayList=new ArrayList();
    TextView home,save;
    Animation blink;
    TextView cow250,cow500,cow1l,buff250,buff500,buff1l,dish3quantity,dish4quantity,dish5quantity,dish3stock,dish4stock,dish5stock;
    ImageView img1,img2,img3,img4,img5;
    String dish1stts,dish2stts,dish3stts,dish4stts,dish5stts;
    LinearLayout menu_linear1, menu_linear2, menu_linear3, menu_linear4, menu_linear5,linear1,linear2,linear3,linear4,linear5;
    int count1 = 0, count2 = 0, count3 = 0, count4 = 0, count5 = 0,count6 = 0;;
    double cart;
    int dish_total;
    double dish1_total, dish2_total, dish3_total, dish4_total, dish5_total;
    String dish1rate,dish2rate,dish3rate,dish4rate,dish5rate,quant3,quant4,quant5;
    String dish_1,dish_2,dish_3,dish_4,dish_5;
    MediaPlayer mMediaPlayer;
    Context context;
    String dishstock1,dishstock2,dishstock3,dishstock4,dishstock5;
    int dishstock1new,dishstock2new,dishstock3new,dishstock4new,dishstock5new;
    String Modelno;
    SharedPreferences sharedPreferencesnew;
    public static HashMap<String, String> hasordecode = new HashMap<>();
    public static HashMap<String, Integer> hasordecodelist = new HashMap<>();
    public static HashMap<String, Integer> hasordecodeliststock = new HashMap<>();
    TextView no,snf,density,protein,fat,quality;
    String mailid, password;
    IdleCountDownTimer idleCountDownTimer;
    int i=0;


@RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
private void manageNetworkConnections(Boolean isEthernet) {
    Log.d("Network", "inside the Managing network connections");
    // Get the connectivity manager
    ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
    if (isEthernet){
        // Check if Ethernet is available
        NetworkRequest ethernetRequest = new NetworkRequest.Builder()
                .addTransportType(NetworkCapabilities.TRANSPORT_ETHERNET)
                .build();

        connectivityManager.requestNetwork(ethernetRequest, new ConnectivityManager.NetworkCallback() {
            @Override
            public void onAvailable(Network network) {
                Log.d("Network", "Ethernet is available");

                // Bind Ethernet network only if it's not bound already
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    Network activeNetwork = connectivityManager.getBoundNetworkForProcess();
                    if (activeNetwork != null) {
                        Log.d("Network", "Releasing currently bound network before binding Ethernet");
                        connectivityManager.bindProcessToNetwork(null); // Unbind the current network
                    }
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    connectivityManager.bindProcessToNetwork(network); // Bind Ethernet
                    Log.d("network Log:"," Ethernet Succesfully Bind");
                }
                Log.d("Network", "Bound to Ethernet");
            }

            @Override
            public void onUnavailable() {
                Log.d("Network", "Ethernet is unavailable");
            }
        });

    }
    else {
        // Check if Wi-Fi is available
        NetworkRequest wifiRequest = new NetworkRequest.Builder()
                .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
                .build();

        connectivityManager.requestNetwork(wifiRequest, new ConnectivityManager.NetworkCallback() {
            @Override
            public void onAvailable(Network network) {
                Log.d("Network", "Wi-Fi is available");

                // Check if Ethernet is bound and unbind it if necessary
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    Network activeNetwork = connectivityManager.getBoundNetworkForProcess();
                    if (activeNetwork != null) {
                        Log.d("Network", "Releasing currently bound network before binding Wi-Fi");
                        connectivityManager.bindProcessToNetwork(null); // Unbind the current network
                    }
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    connectivityManager.bindProcessToNetwork(network); // Bind Wi-Fi
                    Log.d("network Log:","wifi Succesfully Bind");
                }
                Log.d("Network", "Bound to Wi-Fi");
            }

            @Override
            public void onUnavailable() {
                Log.d("Network", "Wi-Fi is unavailable");
            }
        });

    }
}


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_menu);
        overridePendingTransition(R.anim.enter_activity, R.anim.exit_activity);
        idleCountDownTimer = new IdleCountDownTimer(30000, 30000);
        idleCountDownTimer.start();
        context=this;
        init();


        hasordecode.clear();
        hasordecodelist.clear();
        hasordecodeliststock.clear();
        blink = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_blink);
        try {
            mMediaPlayer = new MediaPlayer();
            mMediaPlayer = MediaPlayer.create(this, R.raw.selectmenu);
            mMediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mMediaPlayer.setLooping(false);
            mMediaPlayer.start();
        }catch (Exception e){}


/*        quality.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                dialog();


            }
        });*/


        sharedPreferencesnew = getSharedPreferences("jc", MODE_PRIVATE);
        //owner info
        try {
            dishstock1 = sharedPreferencesnew.getString("stock1","");

        }catch (Exception e){

        }

        try {
            dishstock2 = sharedPreferencesnew.getString("stock2","");

        }catch (Exception e){

        }
        try {
            dishstock3 = sharedPreferencesnew.getString("stock3","");
            dish3stock.setText("Stock Servings" + ": "  + dishstock3);
        }catch (Exception e){


        }
        try {
            dishstock4 = sharedPreferencesnew.getString("stock4","");
            dish4stock.setText("Stock Qty" + ": "  + dishstock4);
        }catch (Exception e){}

        try {
            dishstock5 = sharedPreferencesnew.getString("stock5","");
            dish5stock.setText("Stock Qty" + ": "  + dishstock5);
        }catch (Exception e){}



        try {
            dishstock1new= Integer.parseInt(dishstock1);
            dishstock2new= Integer.parseInt(dishstock2);
            dishstock3new= Integer.parseInt(dishstock3);
            dishstock4new= Integer.parseInt(dishstock4);
            dishstock5new= Integer.parseInt(dishstock5);
        }catch (Exception e){}





        if (dishstock1new <= 2){
            img1.setImageResource(R.drawable.outofstock);
            img1.setEnabled(false);
            img1.clearAnimation();
            cow250.setVisibility(View.INVISIBLE);
            cow500.setVisibility(View.INVISIBLE);
            cow1l.setVisibility(View.INVISIBLE);
        }else if (dishstock1new >= 3){
            img1.setImageResource(R.drawable.cow);
            img1.setEnabled(true);
            cow250.setVisibility(View.VISIBLE);
            cow500.setVisibility(View.VISIBLE);
            cow1l.setVisibility(View.VISIBLE);
        }

        if (dishstock2new <= 2){
            //openWhatsApp();
            img2.setImageResource(R.drawable.outofstock);
            img2.setEnabled(false);
            img2.clearAnimation();
            buff250.setVisibility(View.INVISIBLE);
            buff500.setVisibility(View.INVISIBLE);
            buff1l.setVisibility(View.INVISIBLE);
        }else if (dishstock2new >= 3){
            img2.setImageResource(R.drawable.buffalo);
            img2.setEnabled(true);
            buff250.setVisibility(View.VISIBLE);
            buff500.setVisibility(View.VISIBLE);
            buff1l.setVisibility(View.VISIBLE);
        }

        if (dishstock3new <= 2){
            img3.setImageResource(R.drawable.outofstock);
            img3.setEnabled(false);
            img3.clearAnimation();
            linear3.setVisibility(View.INVISIBLE);
        }else if (dishstock3new >= 3){
            img3.setImageResource(R.drawable.buttermilk);
            img3.setEnabled(true);
            linear3.setVisibility(View.VISIBLE);
        }

        if (dishstock4new <= 2){
            img4.setImageResource(R.drawable.outofstock);
            img4.setEnabled(false);
            img4.clearAnimation();
            linear4.setVisibility(View.INVISIBLE);
        }else if (dishstock4new >= 3){
            img4.setImageResource(R.drawable.curd);
            img4.setEnabled(true);
            linear4.setVisibility(View.VISIBLE);
        }


        if (dishstock5new <= 2){
            img5.setImageResource(R.drawable.outofstock);
            img5.setEnabled(false);
            img5.clearAnimation();
            linear5.setVisibility(View.INVISIBLE);
        }else if (dishstock5new >= 3){
            img5.setImageResource(R.drawable.paneer);
            img5.setEnabled(true);
            linear5.setVisibility(View.VISIBLE);
        }


        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
        mailid = sharedPreferences.getString("email", "");
        password = sharedPreferences.getString("password", "");

        //dish rate
        String cow1rate = sharedPreferences.getString("cow1rate","");
        cow250.setText("250ml Rs " + cow1rate+".00");
        String cow2rate = sharedPreferences.getString("cow2rate", "");
        cow500.setText("500ml Rs " + cow2rate+".00");
        String cow3rate = sharedPreferences.getString("cow3rate", "");
        cow1l.setText("1litre Rs " + cow3rate+".00");
        String buff1rate = sharedPreferences.getString("buff1rate","");
        buff250.setText("250ml Rs " + buff1rate+".00");
        String buff2rate = sharedPreferences.getString("buff2rate", "");
        buff500.setText("500ml Rs " + buff2rate+".00");
        String buff3rate = sharedPreferences.getString("buff3rate", "");
        buff1l.setText("1litre Rs " + buff3rate+".00");
        dish3rate = sharedPreferences.getString("dish3rate", "");
        menu_dish3_rate.setText("Rs " + dish3rate+".00");
        dish4rate = sharedPreferences.getString("dish4rate", "");
        menu_dish4_rate.setText("Rs " + dish4rate+".00");
        dish5rate = sharedPreferences.getString("dish5rate", "");
        menu_dish5_rate.setText("Rs " + dish5rate+".00");

        //Dish Name
        dish_1 = sharedPreferences.getString("dish1", "");
        menu_dish1.setText(dish_1);
        dish_2 = sharedPreferences.getString("dish2", "");
        menu_dish2.setText(dish_2);
        dish_3 = sharedPreferences.getString("dish3", "");
        menu_dish3.setText(dish_3);
        dish_4 = sharedPreferences.getString("dish4", "");
        menu_dish4.setText(dish_4);
        dish_5 = sharedPreferences.getString("dish5", "");
        menu_dish5.setText(dish_5);
        quant3 = sharedPreferences.getString("dish3quant", "");
        dish3quantity.setText(quant3 + "ml");
        quant4 = sharedPreferences.getString("dish4quant", "");
        dish4quantity.setText(quant4 + "g");
        quant5 = sharedPreferences.getString("dish5quant", "");
        dish5quantity.setText(quant5 + "g");

        //dish status
        dish1stts = sharedPreferences.getString("dishstatus1", "");
        dish2stts = sharedPreferences.getString("dishstatus2", "");
        dish3stts = sharedPreferences.getString("dishstatus3", "");
        dish4stts = sharedPreferences.getString("dishstatus4", "");
        dish5stts = sharedPreferences.getString("dishstatus5", "");


        // GetPrice();
        if (dish1stts.contains("disable")) {
            menu_linear1.setVisibility(View.GONE);
        }
        if (dish2stts.contains("disable")) {
            menu_linear2.setVisibility(View.GONE);
        }
        if (dish3stts.contains("disable")) {
            menu_linear3.setVisibility(View.GONE);
        }
        if (dish4stts.contains("disable")) {
            menu_linear4.setVisibility(View.GONE);
        }
        if (dish5stts.contains("disable")) {
            menu_linear5.setVisibility(View.GONE);
        }

        dish3_quant.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    count1=0;
                    count2=0;

                    if (Double.parseDouble(dish3_quant.getText().toString()) == 0)
                    {
                        img3.clearAnimation();
                    }
                    dish3_total = Double.parseDouble(dish3_quant.getText().toString()) * Double.parseDouble(dish3rate);
                    cart = Double.parseDouble(dish3_quant.getText().toString()) + Double.parseDouble(dish4_quant.getText().toString()) + Double.parseDouble(dish5_quant.getText().toString());
                    if (cart == 10) {
                        Disable();

                    } else {
                        Enable();

                    }
                } catch (NumberFormatException e) {
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total1 = dish3_total + dish4_total + dish5_total;
                menu_total.setText(Double.toString(total1)+"0");


            }
        });
        dish4_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    count1=0;
                    count2=0;
                    if (Double.parseDouble(dish4_quant.getText().toString()) == 0)
                    {
                        img4.clearAnimation();
                    }
                    dish4_total = Double.parseDouble(dish4_quant.getText().toString()) * Double.parseDouble(dish4rate);
                    cart = Double.parseDouble(dish3_quant.getText().toString()) + Double.parseDouble(dish4_quant.getText().toString()) + Double.parseDouble(dish5_quant.getText().toString());
                    if (cart == 10) {
                        Disable();

                    } else {
                        Enable();

                    }
                } catch (NumberFormatException e) {
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total1 = dish3_total + dish4_total + dish5_total;
                menu_total.setText(Double.toString(total1)+"0");


            }
        });


        dish5_quant.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    count1=0;
                    count2=0;
                    if (Double.parseDouble(dish5_quant.getText().toString()) == 0)
                    {
                        img5.clearAnimation();
                    }

                    dish5_total = Double.parseDouble(dish5_quant.getText().toString()) * Double.parseDouble(dish5rate);
                    cart = Double.parseDouble(dish3_quant.getText().toString()) + Double.parseDouble(dish4_quant.getText().toString()) + Double.parseDouble(dish5_quant.getText().toString());
                    if (cart == 10) {
                        Disable();

                    } else {
                        Enable();

                    }
                } catch (NumberFormatException e) {
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                double total1 = dish3_total + dish4_total + dish5_total;
                menu_total.setText(Double.toString(total1) +"0");


            }
        });


        JSONObject menuDetailsJson = new JSONObject();
// Initialize menuDetailsJson at the top (outside listeners)
       // JSONObject menuDetailsJson = new JSONObject();
        cow250.setOnClickListener(v -> {
            // Reset the other items (if needed)
            count1 =0;
            count2 = 0;
            count3 = 0;
            count4 = 0;
            count5 = 0;
            count6 = 0;
            dish3_quant.setText("0");
            dish4_quant.setText("0");
            dish5_quant.setText("0");
            dish_total=0;
            hasordecodelist.remove("2");
            hasordecodeliststock.remove("2");

            // Change the background resources to show selection
            cow250.setBackgroundResource(R.drawable.edit_text);
            cow500.setBackgroundResource(R.drawable.yellow);
            cow1l.setBackgroundResource(R.drawable.yellow);

            // Show toast to indicate selection and price
            Toast.makeText(getApplicationContext(),
                    "Selected " + menu_dish1.getText().toString() +
                            " Rs: " + cow250.getText().toString(),
                    Toast.LENGTH_LONG).show();

            img1.startAnimation(blink);

            // Play click sound
            try {
                mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                mMediaPlayer.start();
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Clear unnecessary animations
            img3.clearAnimation();
            img2.clearAnimation();

            // Extract the price and process the logic for Cow 250
            try {
                String cow250Text = cow250.getText().toString();
                String[] parts = cow250Text.split("Rs");
                if (parts.length > 1) {
                    String numericPrice = parts[1].trim().replaceAll("[^0-9.]", "");
                    int cow250Price = (int) Double.parseDouble(numericPrice);

                    // Set the total price for Cow 250
                    // Set the total price for Cow 250
                    dish_total = cow250Price;  // This stores the numeric price of Cow 250 in dish_total
                    // Set the dish total based on Cow 250 price

                    // Set counter for Cow 250
                    count1 = 1; // You can set this to another value based on your requirement for Cow 250
                    hasordecodelist.put("1", 1); // Map to Cow 250 ID (1)
                    hasordecodeliststock.put("1", 1); // Map the stock as per selection

                    // Show the bottle dialog
                    showBottleDialog();  // This will handle updating the menu total based on bottle selection

                } else {
                    Toast.makeText(getApplicationContext(),
                            "Price not found in: " + cow250Text,
                            Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
                Toast.makeText(getApplicationContext(),
                        "Invalid price format: " + cow250.getText().toString(),
                        Toast.LENGTH_SHORT).show();
            }
        });
        cow500.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Reset other items (if needed) - you might want to reset other items like cow250, cow1l, etc.
                // Reset the previous selected item
                count1 =0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 =0;
                dish_total=0;
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                hasordecodelist.remove("2");
                hasordecodeliststock.remove("2");

                // Change the background resources to show selection for cow500
                cow250.setBackgroundResource(R.drawable.yellow);
                cow500.setBackgroundResource(R.drawable.edit_text);  // Set selected state
                cow1l.setBackgroundResource(R.drawable.yellow);

                // Show toast to indicate selection and price
                Toast.makeText(getApplicationContext(),
                        "Selected " + menu_dish1.getText().toString() + " Rs: " + cow500.getText().toString(),
                        Toast.LENGTH_LONG).show();

                img1.startAnimation(blink);

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    e.printStackTrace();
                }

                // Clear unnecessary animations
                img3.clearAnimation();
                img2.clearAnimation();

                // Extract the price for cow500 and process the logic
                try {
                    String cow500Text = cow500.getText().toString();
                    String[] parts = cow500Text.split("Rs");
                    if (parts.length > 1) {
                        String numericPrice = parts[1].trim().replaceAll("[^0-9.]", "");
                        int cow500Price = (int) Double.parseDouble(numericPrice);  // Convert price to int

                        // Add the cow500 price to the dish total
                        dish_total += cow500Price;  // Add cow500Price to the total

                        // Set the dish total based on cow500 price
                        menu_total.setText(dish_total + ".00");  // Update the menu total display

                        // Set counter for Cow 500
                        count1 = 2; // You can set this to another value based on your requirement for Cow 500
                        hasordecodelist.put("1", 2); // Map to Cow 500 ID (2)
                        hasordecodeliststock.put("1", 2); // Map the stock for Cow 500

                        // Show the bottle dialog (for bottle selection after selecting Cow 500)
                        showBottleDialog();  // This will handle updating the menu total based on bottle selection

                    } else {
                        Toast.makeText(getApplicationContext(),
                                "Price not found in: " + cow500Text,
                                Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(),
                            "Invalid price format: " + cow500.getText().toString(),
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        cow1l.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Reset other items (if needed)
                // Reset previous selections for Cow 250, Cow 500, and Cow 1L
                count1 = 0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
                dish_total=0;
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                hasordecodelist.remove("2");
                hasordecodeliststock.remove("2");

                // Change the background resources to show selection for cow1l
                cow250.setBackgroundResource(R.drawable.yellow);
                cow500.setBackgroundResource(R.drawable.yellow);
                cow1l.setBackgroundResource(R.drawable.edit_text);  // Set selected state for cow1l

                // Show toast to indicate selection and price
                Toast.makeText(getApplicationContext(),
                        "Selected " + menu_dish1.getText().toString() + " Rs: " + cow1l.getText().toString(),
                        Toast.LENGTH_LONG).show();

                img1.startAnimation(blink);

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    e.printStackTrace();
                }

                // Clear unnecessary animations
                img3.clearAnimation();
                img2.clearAnimation();

                // Extract the price for cow1l and process the logic
                try {
                    String cow1lText = cow1l.getText().toString();
                    String[] parts = cow1lText.split("Rs");
                    if (parts.length > 1) {
                        String numericPrice = parts[1].trim().replaceAll("[^0-9.]", "");
                        int cow1lPrice = (int) Double.parseDouble(numericPrice);  // Convert price to int

                        // Add the cow1l price to the dish total
                        dish_total += cow1lPrice;  // Add cow1lPrice to the total

                        // Set the dish total based on cow1l price
                        menu_total.setText(dish_total + ".00");  // Update the menu total display

                        // Set counter for Cow 1L
                        count1 = count1 + 4;// You can set this to another value based on your requirement for Cow 1L
                        hasordecodelist.put("1", 4); // Map to Cow 1L ID (3)
                        hasordecodeliststock.put("1", 4); // Map the stock for Cow 1L

                        // Show the bottle dialog (for bottle selection after selecting Cow 1L)
                        showBottleDialog();  // This will handle updating the menu total based on bottle selection

                    } else {
                        Toast.makeText(getApplicationContext(),
                                "Price not found in: " + cow1lText,
                                Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(),
                            "Invalid price format: " + cow1l.getText().toString(),
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
        buff250.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Reset Cow Milk menu
                cow250.setBackgroundResource(R.drawable.yellow);
                cow500.setBackgroundResource(R.drawable.yellow);
                cow1l.setBackgroundResource(R.drawable.yellow);
                count1 = 0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
                dish_total=0;
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                hasordecodelist.remove("1");
                hasordecodeliststock.remove("1");

                // Change the background resources to show selection for buff250
                buff250.setBackgroundResource(R.drawable.edit_text);
                buff500.setBackgroundResource(R.drawable.yellow);
                buff1l.setBackgroundResource(R.drawable.yellow);

                // Show toast to indicate selection and price
                Toast.makeText(getApplicationContext(),
                        "Selected " + menu_dish2.getText().toString() + " Rs: " + buff250.getText().toString(),
                        Toast.LENGTH_LONG).show();

                img2.startAnimation(blink);

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    e.printStackTrace();
                }

                // Clear unnecessary animations
                img3.clearAnimation();
                img1.clearAnimation();

                // Extract the price for buff250 and process the logic
                try {
                    String buff250Text = buff250.getText().toString();
                    String[] parts = buff250Text.split("Rs");
                    if (parts.length > 1) {
                        String numericPrice = parts[1].trim().replaceAll("[^0-9.]", "");
                        int buff250Price = (int) Double.parseDouble(numericPrice);  // Convert price to int

                        // Add the buff250 price to the dish total
                        dish_total += buff250Price;  // Add buff250Price to the total

                        // Set the dish total based on buff250 price
                        menu_total.setText(dish_total + ".00");  // Update the menu total display

                        // Set counter for Buff 250
                        count2 = 1; // You can set this to another value based on your requirement for Buff 250
                        hasordecodelist.put("2", 1); // Map to Buff 250 ID (2)
                        hasordecodeliststock.put("2", 1); // Map the stock for Buff 250

                        // Show the bottle dialog (for bottle selection after selecting Buff 250)
                        showBottleDialog();  // This will handle updating the menu total based on bottle selection

                    } else {
                        Toast.makeText(getApplicationContext(),
                                "Price not found in: " + buff250Text,
                                Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(),
                            "Invalid price format: " + buff250.getText().toString(),
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        buff500.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Reset Cow Milk menu
                cow250.setBackgroundResource(R.drawable.yellow);
                cow500.setBackgroundResource(R.drawable.yellow);
                cow1l.setBackgroundResource(R.drawable.yellow);
                count1 = 0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
                dish_total=0;
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                hasordecodelist.remove("1");
                hasordecodeliststock.remove("1");

                // Change the background resources to show selection for buff500
                buff250.setBackgroundResource(R.drawable.yellow);
                buff500.setBackgroundResource(R.drawable.edit_text);
                buff1l.setBackgroundResource(R.drawable.yellow);

                // Show toast to indicate selection and price
                Toast.makeText(getApplicationContext(),
                        "Selected " + menu_dish2.getText().toString() + " Rs: " + buff500.getText().toString(),
                        Toast.LENGTH_LONG).show();

                img2.startAnimation(blink);

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    e.printStackTrace();
                }

                // Clear unnecessary animations
                img3.clearAnimation();
                img1.clearAnimation();

                // Extract the price for buff500 and process the logic
                try {
                    String buff500Text = buff500.getText().toString();
                    String[] parts = buff500Text.split("Rs");
                    if (parts.length > 1) {
                        String numericPrice = parts[1].trim().replaceAll("[^0-9.]", "");
                        int buff500Price = (int) Double.parseDouble(numericPrice);  // Convert price to int

                        // Add the buff500 price to the dish total
                        dish_total += buff500Price;  // Add buff500Price to the total

                        // Set the dish total based on buff500 price
                        menu_total.setText(dish_total + ".00");  // Update the menu total display

                        // Set counter for Buff 500
                        count2 = 2; // You can set this to another value based on your requirement for Buff 500
                        hasordecodelist.put("2", 2); // Map to Buff 500 ID (2)
                        hasordecodeliststock.put("2", 2); // Map the stock for Buff 500

                        // Show the bottle dialog (for bottle selection after selecting Buff 500)
                        showBottleDialog();  // This will handle updating the menu total based on bottle selection

                    } else {
                        Toast.makeText(getApplicationContext(),
                                "Price not found in: " + buff500Text,
                                Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(),
                            "Invalid price format: " + buff500.getText().toString(),
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
        buff1l.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Reset Cow Milk menu
                cow250.setBackgroundResource(R.drawable.yellow);
                cow500.setBackgroundResource(R.drawable.yellow);
                cow1l.setBackgroundResource(R.drawable.yellow);
                count1 = 0;
                count2 = 0;
                count3 = 0;
                count4 = 0;
                count5 = 0;
                count6 = 0;
                dish3_quant.setText("0");
                dish4_quant.setText("0");
                dish5_quant.setText("0");
                dish_total=0;
                hasordecodelist.remove("1");
                hasordecodeliststock.remove("1");

                // Change the background resources to show selection for buff1l
                buff250.setBackgroundResource(R.drawable.yellow);
                buff500.setBackgroundResource(R.drawable.yellow);
                buff1l.setBackgroundResource(R.drawable.edit_text);

                // Show toast to indicate selection and price
                Toast.makeText(getApplicationContext(),
                        "Selected " + menu_dish2.getText().toString() + " Rs: " + buff1l.getText().toString(),
                        Toast.LENGTH_LONG).show();

                img2.startAnimation(blink);

                // Play click sound
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                } catch (Exception e) {
                    e.printStackTrace();
                }

                // Clear unnecessary animations
                img3.clearAnimation();
                img1.clearAnimation();

                // Extract the price for buff1l and process the logic
                try {
                    String buff1lText = buff1l.getText().toString();
                    String[] parts = buff1lText.split("Rs");
                    if (parts.length > 1) {
                        String numericPrice = parts[1].trim().replaceAll("[^0-9.]", "");
                        int buff1lPrice = (int) Double.parseDouble(numericPrice);  // Convert price to int

                        // Add the buff1l price to the dish total
                        dish_total += buff1lPrice;  // Add buff1lPrice to the total

                        // Set the dish total based on buff1l price
                        menu_total.setText(dish_total + ".00");  // Update the menu total display

                        // Set counter for Buff 1L
                        count2 = 4; // You can set this to another value based on your requirement for Buff 1L
                        hasordecodelist.put("2", 4); // Map to Buff 1L ID (4)
                        hasordecodeliststock.put("2", 4); // Map the stock for Buff 1L

                        // Show the bottle dialog (for bottle selection after selecting Buff 1L)
                        showBottleDialog();  // This will handle updating the menu total based on bottle selection

                    } else {
                        Toast.makeText(getApplicationContext(),
                                "Price not found in: " + buff1lText,
                                Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    Toast.makeText(getApplicationContext(),
                            "Invalid price format: " + buff1l.getText().toString(),
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        img3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cow();
                buffalo();
                Toast.makeText(getApplicationContext(), "Selected" + "  " + menu_dish3.getText().toString() + " " + "Rs:" + "  " + menu_dish3_rate.getText().toString() , Toast.LENGTH_LONG).show();

                img3.startAnimation(blink);
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                }catch (Exception e){

                }
                img1.clearAnimation();
                img2.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                i++;
                if (i == 10) {
                    i = 0;
                } else if (count3 == 10) {
                    dish3_addbtn.setClickable(false);
                    dish3_addbtn.setClickable(true);

                } else {
                    dish3_addbtn.setClickable(true);
                    count3 = count3 + 1;
                    dish3display(count3);
                    hasordecodelist.put("3",count3);
                    hasordecodeliststock.put("3", count3);



                }
            }
        });
        img4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cow();
                buffalo();
                Toast.makeText(getApplicationContext(), "Selected" + "  " + menu_dish4.getText().toString() + " " + "Rs:" + "  " + menu_dish4_rate.getText().toString() , Toast.LENGTH_LONG).show();
                img4.startAnimation(blink);
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                }catch (Exception e){

                }
                img2.clearAnimation();
                img3.clearAnimation();
                img1.clearAnimation();
                img5.clearAnimation();
                i++;
                if (i == 10) {
                    i = 0;


                } else if (count4 == 10) {
                    dish4_addbtn.setClickable(false);
                    dish4_addbtn.setClickable(true);

                } else {
                    dish4_addbtn.setClickable(true);
                    count4 = count4 + 1;
                    dish4display(count4);
                    hasordecodelist.put("4",count4);
                    hasordecodeliststock.put("4", count4);



                }
            }
        });

        img5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cow();
                buffalo();
                Toast.makeText(getApplicationContext(), "Selected" + "  " + menu_dish5.getText().toString() + " " + "Rs:" + "  " + menu_dish5_rate.getText().toString() , Toast.LENGTH_LONG).show();
                img5.startAnimation(blink);
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                }catch (Exception e){

                }
                img2.clearAnimation();
                img3.clearAnimation();
                img1.clearAnimation();
                img4.clearAnimation();
                i++;
                if (i == 10) {
                    i = 0;

                } else if (count5 == 10) {
                    dish5_addbtn.setClickable(false);
                    dish5_addbtn.setClickable(true);

                } else {
                    dish5_addbtn.setClickable(true);
                    count5 = count5 + 1;
                    dish5display(count5);
                    hasordecodelist.put("5",count5);
                    hasordecodeliststock.put("5", count5);



                }
            }
        });

        dish3_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count1=0;
                count2=0;
                cow();
                buffalo();
                Toast.makeText(getApplicationContext(), "Selected" + "  " + menu_dish3.getText().toString() + " " + "Rs:" + "  " + menu_dish3_rate.getText().toString() , Toast.LENGTH_LONG).show();
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                }catch (Exception e){

                }
                img3.startAnimation(blink);
                img1.clearAnimation();
                img2.clearAnimation();
                img4.clearAnimation();
                img5.clearAnimation();
                // Reset the cow and buffalo menus when dish3 is selected
                cow250.setBackgroundResource(R.drawable.yellow);
                cow500.setBackgroundResource(R.drawable.yellow);
                cow1l.setBackgroundResource(R.drawable.yellow);
                buff250.setBackgroundResource(R.drawable.yellow);
                buff500.setBackgroundResource(R.drawable.yellow);
                buff1l.setBackgroundResource(R.drawable.yellow);

                // Reset counts for cow and buffalo
                count1 = 0;
                count2 = 0;
                hasordecodelist.remove("1"); // Remove cow orders
                hasordecodelist.remove("2"); // Remove buffalo orders
                hasordecodeliststock.remove("1"); // Remove cow stock
                hasordecodeliststock.remove("2"); // Remove buffalo stock
                i++;
                if (i == 10) {
                    i = 0;


                } else if (count3 == 10) {
                    dish3_addbtn.setClickable(false);
                    dish3_addbtn.setClickable(true);

                } else {
                    dish3_addbtn.setClickable(true);
                    count3 = count3 + 1;
                    dish3display(count3);
                    hasordecodelist.put("3",count3);
                    hasordecodeliststock.put("3", count3);
                }
            }
        });
        dish3_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count1=0;
                count2=0;
                Toast.makeText(getApplicationContext(), "Removed" + "  " + menu_dish3.getText().toString() + " " + "From Cart", Toast.LENGTH_LONG).show();
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                }catch (Exception e){

                }
                if (count3 < 0) {
                    count3 = 0;
                    dish3display(count3);
                }
                if (count3 > 0) {
                    count3 = count3 - 1;
                    dish3display(count3);
                    hasordecodelist.put("3",count3);


                }
            }
        });

        dish4_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count1=0;
                count2=0;
                cow();
                buffalo();
                Toast.makeText(getApplicationContext(), "Selected" + "  " + menu_dish4.getText().toString() + " " + "Rs:" + "  " + menu_dish4_rate.getText().toString() , Toast.LENGTH_LONG).show();
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                }catch (Exception e){

                }
                img4.startAnimation(blink);
                img2.clearAnimation();
                img3.clearAnimation();
                img1.clearAnimation();
                img5.clearAnimation();
                // Reset the cow and buffalo menus when dish3 is selected
                cow250.setBackgroundResource(R.drawable.yellow);
                cow500.setBackgroundResource(R.drawable.yellow);
                cow1l.setBackgroundResource(R.drawable.yellow);
                buff250.setBackgroundResource(R.drawable.yellow);
                buff500.setBackgroundResource(R.drawable.yellow);
                buff1l.setBackgroundResource(R.drawable.yellow);

                // Reset counts for cow and buffalo
                count1 = 0;
                count2 = 0;
                hasordecodelist.remove("1"); // Remove cow orders
                hasordecodelist.remove("2"); // Remove buffalo orders
                hasordecodeliststock.remove("1"); // Remove cow stock
                hasordecodeliststock.remove("2"); // Remove buffalo stock
                i++;
                if (i == 10) {
                    i = 0;


                } else if (count4 == 10) {
                    dish4_addbtn.setClickable(false);
                    dish4_addbtn.setClickable(true);

                } else {
                    dish4_addbtn.setClickable(true);
                    count4 = count4 + 1;
                    dish4display(count4);
                    hasordecodelist.put("4",count4);
                    hasordecodeliststock.put("4", count4);



                }
            }
        });
        dish4_miunsbtn.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                count1=0;
                count2=0;
                Toast.makeText(getApplicationContext(), "Removed" + "  " + menu_dish4.getText().toString() + " " + "From Cart", Toast.LENGTH_LONG).show();
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                }catch (Exception e){

                }
                if (count4 < 0) {
                    count4 = 0;
                    dish4display(count4);
                }
                if (count4 > 0) {
                    count4 = count4 - 1;
                    dish4display(count4);
                    hasordecodelist.put("4",count4);


                }
            }
        });

        dish5_addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count1=0;
                count2=0;
                cow();
                buffalo();
                Toast.makeText(getApplicationContext(), "Selected" + "  " + menu_dish5.getText().toString() + " " + "Rs:" + "  " + menu_dish5_rate.getText().toString() , Toast.LENGTH_LONG).show();
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                }catch (Exception e){

                }
                img5.startAnimation(blink);
                img2.clearAnimation();
                img3.clearAnimation();
                img1.clearAnimation();
                img4.clearAnimation();
                // Reset the cow and buffalo menus when dish3 is selected
                cow250.setBackgroundResource(R.drawable.yellow);
                cow500.setBackgroundResource(R.drawable.yellow);
                cow1l.setBackgroundResource(R.drawable.yellow);
                buff250.setBackgroundResource(R.drawable.yellow);
                buff500.setBackgroundResource(R.drawable.yellow);
                buff1l.setBackgroundResource(R.drawable.yellow);

                // Reset counts for cow and buffalo
                count1 = 0;
                count2 = 0;
                hasordecodelist.remove("1"); // Remove cow orders
                hasordecodelist.remove("2"); // Remove buffalo orders
                hasordecodeliststock.remove("1"); // Remove cow stock
                hasordecodeliststock.remove("2"); // Remove buffalo stock
                i++;
                if (i == 10) {
                    i = 0;


                } else if (count5 == 10) {
                    dish5_addbtn.setClickable(false);
                    dish5_addbtn.setClickable(true);

                } else {
                    dish5_addbtn.setClickable(true);
                    count5 = count5 + 1;
                    dish5display(count5);
                    hasordecodelist.put("5",count5);
                    hasordecodeliststock.put("5", count5);



                }
            }
        });
        dish5_miunsbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count1=0;
                count2=0;
                Toast.makeText(getApplicationContext(), "Removed" + "  " + menu_dish5.getText().toString() + " " + "From Cart", Toast.LENGTH_LONG).show();
                try {
                    mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                    mMediaPlayer.start();
                }catch (Exception e){

                }

                if (count5 < 0) {
                    count5 = 0;
                    dish5display(count5);
                }
                if (count5 > 0) {
                    count5 = count5 - 1;
                    dish5display(count5);
                    hasordecodelist.put("5",count5);


                }
            }
        });


        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
//                    bluetoothSerialmain.stop();
                    Log.d("messgae", "we stopped");
                }catch (Exception e){}

                onBackPressed();
            }
        });

        SharedPreferences sharedPreferencess = getSharedPreferences("p006", MODE_PRIVATE);
        String val = sharedPreferencess.getString("valuee","");





        save.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("LongLogTag")
            @Override
            public void onClick(View v) {
                Log.d("error", "here 1");
                Log.d("error", val);
                if (val.equals("free")) {
                    if (menu_total.getText().toString().equals("0.00") ||
                            menu_total.getText().toString().equals(".00") ||
                            menu_total.getText().toString().equals("add")) {
                        showCustomDialog();
                    } else {
                        Intent i = new Intent(getApplicationContext(), TerminalActivity.class);
                        JSONObject menuDetailsJson = new JSONObject();

                        try {
                            // Update for cow250
                            double cow_250 = 0;
                            try {
                                cow_250 = Double.parseDouble(cow250.getText().toString());
                            } catch (NumberFormatException e) {
                                cow_250 = 0;
                            }
                            {
                             if(count1 ==1)
                                menuDetailsJson.put("cow250", new JSONObject()
                                        .put("name", menu_dish1.getText().toString())
                                        .put("quantity", 1)
                                        .put("rate", cow1rate)
                                        .put("total", cow1rate)); // Ensure you calculate total if needed
                            }

                            // Update for cow500
                            double cow_500 = 0;
                            try {
                                cow_500 = Double.parseDouble(cow500.getText().toString());
                            } catch (NumberFormatException e) {
                                cow_500 = 0;
                            }
                            {
                                if(count1 ==2)
                                menuDetailsJson.put("cow500", new JSONObject()
                                        .put("name", menu_dish1.getText().toString())
                                        .put("quantity", 1)
                                        .put("rate", cow2rate)
                                        .put("total", cow2rate)); // Ensure you calculate total if needed
                            }

                            // Update for cow1l
                            double cow_1l = 0;
                            try {
                                cow_1l = Double.parseDouble(cow1l.getText().toString());
                            } catch (NumberFormatException e) {
                                cow_1l = 0;
                            }
                             {
                                 if(count1 ==4)
                                menuDetailsJson.put("cow1l", new JSONObject()
                                        .put("name", menu_dish1.getText().toString())
                                        .put("quantity", 1)
                                        .put("rate", buff1rate)
                                        .put("total", buff1rate)); // Ensure you calculate total if needed
                            }

                            // Update for buff250
                            double buff_250 = 0;
                            try {
                                buff_250 = Double.parseDouble(buff250.getText().toString());
                            } catch (NumberFormatException e) {
                                buff_250 = 0;
                            }


                            // Update for buff500
                            double buff_500 = 0;
                            try {

                                buff_500 = Double.parseDouble(buff500.getText().toString());
                            } catch (NumberFormatException e) {
                                buff_500 = 0;
                            }
                           {
                               if(count2 ==2)
                                menuDetailsJson.put("buff500", new JSONObject()
                                        .put("name", menu_dish2.getText().toString())
                                        .put("quantity", 1)
                                        .put("rate", buff2rate)
                                        .put("total", buff2rate)); // Ensure you calculate total if needed
                            }

                            // Update for buff1l
                            double buff_1l = 0;

                            try {
                                buff_1l = Double.parseDouble(buff1l.getText().toString());
                            } catch (NumberFormatException e) {
                                buff_1l = 0;
                            }
                            {
                                if(count2 ==4)
                                menuDetailsJson.put("buff1l", new JSONObject()
                                        .put("name", menu_dish2.getText().toString())
                                        .put("quantity", 1)
                                        .put("rate", buff3rate)
                                        .put("total", buff3rate)); // Ensure you calculate total if needed
                            }

                            // For dish3, dish4, dish5 as previously
                            double quantityDish3 = 0;
                            try {
                                quantityDish3 = Double.parseDouble(dish3_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish3 = 0;
                            }
                            if (quantityDish3 > 0) {
                                menuDetailsJson.put("dish3", new JSONObject()
                                        .put("name", dish_3)
                                        .put("quantity", quantityDish3)
                                        .put("rate", dish3rate)
                                        .put("total", dish3_total));
                            }

                            double quantityDish4 = 0;
                            try {
                                quantityDish4 = Double.parseDouble(dish4_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish4 = 0;
                            }
                            if (quantityDish4 > 0) {
                                menuDetailsJson.put("dish4", new JSONObject()
                                        .put("name", dish_4)
                                        .put("quantity", quantityDish4)
                                        .put("rate", dish4rate)
                                        .put("total", dish4_total));
                            }

                            double quantityDish5 = 0;
                            try {
                                quantityDish5 = Double.parseDouble(dish5_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish5 = 0;
                            }
                            if (quantityDish5 > 0) {
                                menuDetailsJson.put("dish5", new JSONObject()
                                        .put("name", dish_5)
                                        .put("quantity", quantityDish5)
                                        .put("rate", dish5rate)
                                        .put("total", dish5_total));
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        // Log the selected menu details for debugging
                        Log.d("FnalSelectdetail", menuDetailsJson.toString());

                        // Get the totalAmount and convert it to a string
                        String totalAmount = menu_total.getText().toString();

                        // Pass totalAmount and menuDetailsJson as extras
                        i.putExtra("totalAmount", totalAmount);
                        i.putExtra("menuDetails", menuDetailsJson.toString());

                        i.putExtra("totalAmount", menu_total.getText().toString());

                        // Pass the selected menu details to the next activity
                        i.putExtra("menuDetails", menuDetailsJson.toString());

                        // Update the hasordecode map dynamically
                        hasordecode.put( "D","("+count1+","+count2+","+count3+","+count4+","+count5+","+count6+")");

                        // Log for debugging
                        Log.d("HasOrDecode", hasordecode.toString());

                        // Start the next activity
                        startActivity(i);
                        finish();
                    }
                }


            else if (val.equals("paid")){


                    if (menu_total.getText().toString().equals("0.00") ||
                            menu_total.getText().toString().equals(".00") ||
                            menu_total.getText().toString().equals("add")) {
                        showCustomDialog();
                    } else {

                        // Handle Wi-Fi and Ethernet connections
                        manageNetworkConnections(false);
                        Intent intent = new Intent(getApplicationContext(), Payment.class);
                        String t1 = menu_total.getText().toString().trim();
                        intent.putExtra("total" , t1);
                        JSONObject menuDetailsJson = new JSONObject();

                        try {
                            // Update for cow250
                            double cow_250 = 0;
                            try {
                                cow_250 = Double.parseDouble(cow250.getText().toString());
                            } catch (NumberFormatException e) {
                                cow_250 = 0;
                            }
                            {
                                if(count1 ==1)
                                    menuDetailsJson.put("cow250", new JSONObject()
                                            .put("name", menu_dish1.getText().toString())
                                            .put("quantity", 1)
                                            .put("rate", cow1rate)
                                            .put("total", cow1rate)); // Ensure you calculate total if needed
                            }

                            // Update for cow500
                            double cow_500 = 0;
                            try {
                                cow_500 = Double.parseDouble(cow500.getText().toString());
                            } catch (NumberFormatException e) {
                                cow_500 = 0;
                            }
                            {
                                if(count1 ==2)
                                    menuDetailsJson.put("cow500", new JSONObject()
                                            .put("name", menu_dish1.getText().toString())
                                            .put("quantity", 1)
                                            .put("rate", cow2rate)
                                            .put("total", cow2rate)); // Ensure you calculate total if needed
                            }

                            // Update for cow1l
                            double cow_1l = 0;
                            try {
                                cow_1l = Double.parseDouble(cow1l.getText().toString());
                            } catch (NumberFormatException e) {
                                cow_1l = 0;
                            }
                            {
                                if(count1 ==4)
                                    menuDetailsJson.put("cow1l", new JSONObject()
                                            .put("name", menu_dish1.getText().toString())
                                            .put("quantity", 1)
                                            .put("rate", buff1rate)
                                            .put("total", buff1rate)); // Ensure you calculate total if needed
                            }

                            // Update for buff250
                            double buff_250 = 0;
                            try {
                                buff_250 = Double.parseDouble(buff250.getText().toString());
                            } catch (NumberFormatException e) {
                                buff_250 = 0;
                            }
                            {
                                if(count2 ==1)
                                    menuDetailsJson.put("buff250", new JSONObject()
                                            .put("name", menu_dish2.getText().toString())
                                            .put("quantity", 1)
                                            .put("rate", buff1rate)
                                            .put("total", buff1rate)); // Ensure you calculate total if needed
                            }

                            // Update for buff500
                            double buff_500 = 0;
                            try {

                                buff_500 = Double.parseDouble(buff500.getText().toString());
                            } catch (NumberFormatException e) {
                                buff_500 = 0;
                            }
                            {
                                if(count2 ==2)
                                    menuDetailsJson.put("buff500", new JSONObject()
                                            .put("name", menu_dish2.getText().toString())
                                            .put("quantity", 1)
                                            .put("rate", buff2rate)
                                            .put("total", buff2rate)); // Ensure you calculate total if needed
                            }

                            // Update for buff1l
                            double buff_1l = 0;

                            try {
                                buff_1l = Double.parseDouble(buff1l.getText().toString());
                            } catch (NumberFormatException e) {
                                buff_1l = 0;
                            }
                            {
                                if(count2 ==4)
                                    menuDetailsJson.put("buff1l", new JSONObject()
                                            .put("name", menu_dish2.getText().toString())
                                            .put("quantity", 1)
                                            .put("rate", buff3rate)
                                            .put("total", buff3rate)); // Ensure you calculate total if needed
                            }

                            double quantityDish3 = 0;
                            try {
                                quantityDish3 = Double.parseDouble(dish3_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish3 = 0;
                            }
                            if (quantityDish3 > 0) {
                                menuDetailsJson.put("dish3", new JSONObject()
                                        .put("name", dish_3)
                                        .put("quantity", quantityDish3)
                                        .put("rate", dish3rate)
                                        .put("total", dish3_total));
                            }

                            double quantityDish4 = 0;
                            try {
                                quantityDish4 = Double.parseDouble(dish4_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish4 = 0;
                            }
                            if (quantityDish4> 0) {
                                menuDetailsJson.put("dish4", new JSONObject()
                                        .put("name", dish_4)
                                        .put("quantity", quantityDish4)
                                        .put("rate", dish4rate)
                                        .put("total", dish4_total));
                            }

                            double quantityDish5 = 0;
                            try {
                                quantityDish5 = Double.parseDouble(dish5_quant.getText().toString());
                            } catch (NumberFormatException e) {
                                quantityDish5 = 0;
                            }
                            if (quantityDish5 > 0) {
                                menuDetailsJson.put("dish5", new JSONObject()
                                        .put("name", dish_5)
                                        .put("quantity", quantityDish5)
                                        .put("rate", dish5rate)
                                        .put("total", dish5_total));
                            }



                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        // Log the selected menu details for debugging
                        Log.d("SelectedMenuDetails", menuDetailsJson.toString());

//                        // Check if the menu details JSON is populated
//                        if (menuDetailsJson.length() == 0) {
//                            Log.e("MenuDetails", "menuDetailsJson is empty, no dishes selected.");
//                            return;
//                        }

                        intent.putExtra("totalAmount", menu_total.getText().toString());

                        // Pass the selected menu details to the next activity
                        intent.putExtra("menuDetails", menuDetailsJson.toString());

                        // Update the hasordecode map dynamically
                        hasordecode.put( "D","("+count1+","+count2+","+count3+","+count4+","+count5+","+count6+")");

                        // Log for debugging
                        Log.d("HasOrDecode", hasordecode.toString());

                        // Start the next activity
                        startActivity(intent);
                        finish();
                    }

                }

            }
        });
    }
    private void showBottleDialog() {
        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
        String dish6rate = sharedPreferences.getString("dish6rate", "0"); // Default to "0" if not set
        int bottlePrice = Integer.parseInt(dish6rate); // Convert to integer for calculation

        // Create and configure the dialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.insertbottle, null);
        builder.setView(dialogView);

        AlertDialog dialog = builder.create();

        // Initialize views in the dialog
        TextView successText = dialogView.findViewById(R.id.sucess);
        TextView bottlePriceText = dialogView.findViewById(R.id.bottelprice);
        Button yesButton = dialogView.findViewById(R.id.yes);
        Button noButton = dialogView.findViewById(R.id.no);

        // Set dynamic content
        successText.setText("Do you want a bottle?");
        bottlePriceText.setText("Bottle Price: Rs " + bottlePrice);

        // Handle button clicks for Yes (Bottle selected)
        yesButton.setOnClickListener(v -> {

            // Set count6 to 1 when bottle is selected
            count6 = 1;
            // Play click sound
            try {
                mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                mMediaPlayer.start();
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Update the menu total based on bottle selection (dish_total + bottlePrice)
            int totalPrice = dish_total + bottlePrice;  // Sum of the dish total and bottle price

            // Update the TextView to show the updated total price
            menu_total.setText(totalPrice + ".00");

            Toast.makeText(getApplicationContext(), "Bottle added to your order!", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        // Handle button clicks for No (Bottle not selected)
        noButton.setOnClickListener(v -> {
            // Set count6 to 0 when bottle is not selected
            count6 = 0;
            // Play click sound
            try {
                mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.click);
                mMediaPlayer.start();
            } catch (Exception e) {
                e.printStackTrace();
            }


            // Update the menu total based on dish price only
            menu_total.setText(dish_total + ".00");

            Toast.makeText(getApplicationContext(), "No bottle selected.", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        dialog.show();
    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();
        try {
            Log.d("messgae", "we stopped");
        }catch (Exception e){}

        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        startActivity(intent);

        finish();
    }


    private void dish1display(int number) {
        dish1_quant.setText("" + number);

    }

    private void dish2display(int number) {
        dish2_quant.setText("" + number);
    }

    private void dish3display(int number) {
        dish3_quant.setText("" + number);
    }

    private void dish4display(int number) {
        dish4_quant.setText("" + number);
    }

    private void dish5display(int number) {
        dish5_quant.setText("" + number);
    }

    private void showCustomDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE); // before
        dialog.setContentView(R.layout.dialog_warning);
        dialog.setCancelable(false);

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialog.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;


        (dialog.findViewById(R.id.bt_close)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();
        dialog.getWindow().setAttributes(lp);
    }

    public void Enable() {


        dish3_addbtn.setEnabled(true);
        dish4_addbtn.setEnabled(true);
        dish5_addbtn.setEnabled(true);
        img1.setEnabled(true);
        img2.setEnabled(true);
        img3.setEnabled(true);
        img4.setEnabled(true);
        img5.setEnabled(true);


    }
    public void Disable() {


        dish3_addbtn.setEnabled(false);
        dish4_addbtn.setEnabled(false);
        dish5_addbtn.setEnabled(false);
        img1.setEnabled(false);
        img2.setEnabled(false);
        img3.setEnabled(false);
        img4.setEnabled(false);
        img5.setEnabled(false);

    }

   /* private void dialog() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE); // before
        dialog.setContentView(R.layout.snf);
        snf = dialog.findViewById(R.id.snf);
        density = dialog.findViewById(R.id.density);
        protein = dialog.findViewById(R.id.protein);
        fat = dialog.findViewById(R.id.fat);

        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
        String snf1 = sharedPreferences.getString("SNF", "");
        snf.setText("SNF : " + snf1);;
        String density1 = sharedPreferences.getString("Density", "");
        density.setText("DENSITY : " + density1);
        String protein1 = sharedPreferences.getString("Protein", "");
        protein.setText( "PROTEIN : " + protein1);
        String fat1 = sharedPreferences.getString("Fat", "");
        fat.setText("FAT : " + fat1);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        dialog.setCancelable(true);


        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(dialog.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;


        dialog.show();
    }*/




    private void cow(){
        cow250.setBackgroundResource(R.drawable.yellow);
        cow500.setBackgroundResource(R.drawable.yellow);
        cow1l.setBackgroundResource(R.drawable.yellow);
    }


    private void buffalo(){
        buff250.setBackgroundResource(R.drawable.yellow);
        buff500.setBackgroundResource(R.drawable.yellow);
        buff1l.setBackgroundResource(R.drawable.yellow);
    }

    private void rate(){
        dish3_quant.setText("0");
        dish4_quant.setText("0");
        dish5_quant.setText("0");
        count3 = 0;
        count4 = 0;
        count5 = 0;
    }

    private void init(){
        menu_dish1 = findViewById(R.id.menu1_name);
        menu_dish2 = findViewById(R.id.menu2_name);
        menu_dish3 = findViewById(R.id.menu3_name);
        menu_dish4 = findViewById(R.id.menu4_name);
        menu_dish5 = findViewById(R.id.menu5_name);
        cow250 = findViewById(R.id.cow250_rate);
        cow500 = findViewById(R.id.cow500_rate);
        cow1l = findViewById(R.id.cow1l_rate);
        buff250 = findViewById(R.id.buff250_rate);
        buff500 = findViewById(R.id.buff500_rate);
        buff1l = findViewById(R.id.buff1l_rate);
        menu_dish3_rate = findViewById(R.id.menu3_rate);
        menu_dish4_rate = findViewById(R.id.menu4_rate);
        menu_dish5_rate = findViewById(R.id.menu5_rate);
        dish3_quant = findViewById(R.id.dish3_quant);
        dish4_quant = findViewById(R.id.dish4_quant);
        dish5_quant = findViewById(R.id.dish5_quant);
        menu_total = findViewById(R.id.menutotal);
        home = findViewById(R.id.menu_home);
        save = findViewById(R.id.confirm);
        img1 = findViewById(R.id.dish1_img);
        img2 = findViewById(R.id.dish2_img);
        img3 = findViewById(R.id.dish3_img);
        img4 = findViewById(R.id.dish4_img);
        img5 = findViewById(R.id.dish5_img);
        menu_linear1 = findViewById(R.id.linear1);
        menu_linear2 = findViewById(R.id.linear2);
        menu_linear3 = findViewById(R.id.linear3);
        menu_linear4 = findViewById(R.id.linear4);
        menu_linear5 = findViewById(R.id.linear5);
        linear3 = findViewById(R.id.hori_linear3);
        linear4 = findViewById(R.id.hori_linear4);
        linear5 = findViewById(R.id.hori_linear5);
        dish3_addbtn = findViewById(R.id.dish3_addbtn);
        dish3_miunsbtn = findViewById(R.id.dish3_miunsbtn);
        dish4_addbtn = findViewById(R.id.dish4_addbtn);
        dish4_miunsbtn = findViewById(R.id.dish4_miunsbtn);
        dish5_addbtn = findViewById(R.id.dish5_addbtn);
        dish5_miunsbtn = findViewById(R.id.dish5_miunsbtn);
        dish3quantity = findViewById(R.id.menu3quantity);
        dish4quantity = findViewById(R.id.menu4quantity);
        dish5quantity = findViewById(R.id.menu5quantity);
        dish3stock = findViewById(R.id.menu3stock);
        dish4stock = findViewById(R.id.menu4stock);
        dish5stock = findViewById(R.id.menu5stock);
    }
    public class IdleCountDownTimer extends CountDownTimer {
        public IdleCountDownTimer(long startTime, long interval) {
            super(startTime, interval);
        }

        @Override
        public void onFinish() {
            //Time lapsed
//            bluetoothSerialmain.stop();
            Intent i = new Intent(getApplicationContext(), MainActivity.class);
            startActivity(i);

        }

        @Override
        public void onTick(long millisUntilFinished) {
        }
    }



    @Override
    public void onUserInteraction(){
        super.onUserInteraction();

        //Reset the count down
        idleCountDownTimer.cancel();

    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        //Reset the count down
        idleCountDownTimer.cancel();


        // Let the event flow
        return false;
    }
}