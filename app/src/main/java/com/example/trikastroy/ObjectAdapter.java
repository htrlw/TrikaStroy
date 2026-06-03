package com.example.trikastroy;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class ObjectAdapter extends ArrayAdapter<ObjectModel> {

    Context context;
    ArrayList<ObjectModel> list;

    public ObjectAdapter(Context context,
                         ArrayList<ObjectModel> list){

        super(context, 0, list);

        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public View getView(int position,
                        @Nullable View convertView,
                        @NonNull ViewGroup parent) {

        if(convertView == null){

            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_object,
                            parent,
                            false);
        }

        TextView tvName =
                convertView.findViewById(R.id.tvName);

        TextView tvAddress =
                convertView.findViewById(R.id.tvAddress);

        TextView tvStatus =
                convertView.findViewById(R.id.tvStatus);

        ObjectModel object = list.get(position);

        tvName.setText(object.name);

        tvAddress.setText(
                "Адрес: " + object.address);

        tvStatus.setText(
                "Статус: " + object.status);

        return convertView;
    }
}