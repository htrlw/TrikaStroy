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

public class MaterialAdapter
        extends ArrayAdapter<MaterialModel> {

    Context context;

    ArrayList<MaterialModel> list;

    public MaterialAdapter(Context context,
                           ArrayList<MaterialModel> list){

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
                    .inflate(R.layout.item_material,
                            parent,
                            false);
        }

        TextView tvName =
                convertView.findViewById(R.id.tvName);

        TextView tvQuantity =
                convertView.findViewById(R.id.tvQuantity);

        MaterialModel material = list.get(position);

        tvName.setText(material.name);

        tvQuantity.setText(
                "Количество: "
                        + material.quantity
                        + " "
                        + material.unit);

        return convertView;
    }
}