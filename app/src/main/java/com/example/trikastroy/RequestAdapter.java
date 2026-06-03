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

public class RequestAdapter extends ArrayAdapter<RequestModel> {

    Context context;
    ArrayList<RequestModel> list;

    public RequestAdapter(Context context,
                          ArrayList<RequestModel> list){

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
                    .inflate(R.layout.item_request,
                            parent,
                            false);
        }

        TextView tvRequestText =
                convertView.findViewById(R.id.tvRequestText);

        TextView tvUser =
                convertView.findViewById(R.id.tvUser);

        TextView tvStatus =
                convertView.findViewById(R.id.tvStatus);

        TextView tvDate =
                convertView.findViewById(R.id.tvDate);

        RequestModel request = list.get(position);

        tvRequestText.setText(
                "Тип: " + request.requestType + "\nОписание: " + request.requestText);

        tvUser.setText(
                "Автор: " + request.fullname + "\nОбъект: " + request.objectName);

        tvStatus.setText(
                "Статус: " + request.status);

        tvDate.setText(
                "Дата: " + request.createdAt);

        return convertView;
    }
}