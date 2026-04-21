package com.example.custom_listview_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    // khai bao ListView
    String[] namephone = {"Dien thoai iphone 12", "Dien thoai samsung galaxy s21", "Dien thoai xiaomi redmi note 10", "Dien thoai oppo find x3 pro", "Dien thoai lg v60", "Dien thoai nokia 3310"};
    int[] imagephone = {R.drawable.imagephone, R.drawable.samsung, R.drawable.htc, R.drawable.lg, R.drawable.wp, R.drawable.sky};
    String[] prices = {"$799", "$999", "$199", "$899", "$499", "$59"};
    ArrayList<Phone> mylist; // khai bao mang chinh
    MyArrayAdapter myadapter; // khai bao adapter
    ListView listView; // khai bao listView

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.listview);
        mylist = new ArrayList<>();
        for (int i = 0; i < namephone.length; i++) {
            // use constructor with price
            String price = (i < prices.length) ? prices[i] : "";
            int image = (i < imagephone.length) ? imagephone[i] : R.drawable.imagephone;
            mylist.add(new Phone(namephone[i], image, price));
        }
        myadapter = new MyArrayAdapter(this, R.layout.layout_listview, mylist);
        listView.setAdapter(myadapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent myintent = new Intent(MainActivity.this, SubActivity.class);
                myintent.putExtra("name", namephone[position]);
                startActivity(myintent);
            }
        });

    }
}