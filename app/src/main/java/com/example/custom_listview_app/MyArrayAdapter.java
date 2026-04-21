package com.example.custom_listview_app;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class MyArrayAdapter extends ArrayAdapter<Phone> {
    Activity context;
    int idlayout;
    ArrayList<Phone> mylist;

    // Tao contructor de MainActivity goi den va truyen cac tham so
    public MyArrayAdapter(Activity context, int idlayout, ArrayList<Phone> mylist) {
        super(context, idlayout, mylist);
        this.context = context;
        this.idlayout = idlayout;
        this.mylist = mylist;
    }
    // goi den ham getView de xay dung lai Adapter
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater myInflactor = context.getLayoutInflater();
        convertView = myInflactor.inflate(idlayout, null);
        Phone myphone = mylist.get(position);
        //ung voi moi thuoc tinh, ta thuc hien hai viec
        // - gan id
        ImageView imgphone = convertView.findViewById(R.id.imageFilterView2);
        // - thiet lap du lieu
        imgphone.setImageResource(myphone.getImagephone());
        // - textView
        TextView txtnamephone = convertView.findViewById(R.id.textView);
        txtnamephone.setText(myphone.getNamephone());
        // - price TextView (new)
        TextView txtPrice = convertView.findViewById(R.id.phonePrice);
        txtPrice.setText(myphone.getPrice());
        return convertView;

    }
}
