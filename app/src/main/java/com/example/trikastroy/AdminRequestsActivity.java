package com.example.trikastroy;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AdminRequestsActivity extends AppCompatActivity {

    ListView listRequests;
    TextView tvBack;

    ArrayList<RequestModel> requestsList;
    ArrayList<Integer> requestIds;

    String URL_GET =
            "http://okaybomg.beget.tech/api/get_requests.php?user_id=1";

    String URL_UPDATE =
            "http://okaybomg.beget.tech/api/update_request_status.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_requests);

        tvBack = findViewById(R.id.tvBack);

        tvBack.setOnClickListener(v -> finish());

        listRequests =
                findViewById(R.id.listRequests);

        requestsList =
                new ArrayList<>();

        requestIds =
                new ArrayList<>();

        loadRequests();
    }

    private void loadRequests(){

        JsonArrayRequest request =
                new JsonArrayRequest(
                        Request.Method.GET,
                        URL_GET,
                        null,

                        response -> {

                            try{

                                requestsList.clear();
                                requestIds.clear();

                                for(int i=0;
                                    i<response.length();
                                    i++){

                                    JSONObject obj =
                                            response.getJSONObject(i);

                                    requestIds.add(
                                            obj.getInt("id")
                                    );

                                    requestsList.add(
                                            new RequestModel(
                                                    obj.getInt("id"),
                                                    obj.getString("request_type"),
                                                    obj.getString("request_text"),
                                                    obj.getString("status"),
                                                    obj.getString("created_at"),
                                                    obj.getString("object_name"),
                                                    obj.getString("fullname")
                                            )
                                    );
                                }

                                RequestAdapter adapter =
                                        new RequestAdapter(
                                                this,
                                                requestsList
                                        );

                                listRequests.setAdapter(adapter);

                                listRequests.setOnItemClickListener(
                                        (parent,
                                         view,
                                         position,
                                         id) ->

                                                showStatusDialog(
                                                        requestIds.get(position)
                                                )
                                );

                            }
                            catch(Exception e){

                                Toast.makeText(
                                        this,
                                        e.toString(),
                                        Toast.LENGTH_LONG
                                ).show();
                            }

                        },

                        error -> Toast.makeText(
                                this,
                                error.toString(),
                                Toast.LENGTH_LONG
                        ).show()
                );

        Volley.newRequestQueue(this)
                .add(request);
    }

    private void showStatusDialog(int requestId){

        String[] statuses = {
                "Новая",
                "В работе",
                "Выполнена",
                "Отклонена"
        };

        final int[] selected = {0};

        AlertDialog.Builder builder =
                new AlertDialog.Builder(this);

        builder.setTitle("Изменить статус заявки");

        builder.setSingleChoiceItems(
                statuses,
                0,
                (dialog, which) ->
                        selected[0] = which
        );

        builder.setPositiveButton(
                "Сохранить",
                (dialog, which) ->

                        updateStatus(
                                requestId,
                                statuses[selected[0]]
                        )
        );

        builder.setNegativeButton(
                "Отмена",
                null
        );

        builder.show();
    }

    private void updateStatus(
            int requestId,
            String status){

        StringRequest request =
                new StringRequest(

                        Request.Method.POST,
                        URL_UPDATE,

                        response -> {

                            Toast.makeText(
                                    this,
                                    "Статус заявки успешно изменён",
                                    Toast.LENGTH_SHORT
                            ).show();

                            loadRequests();
                        },

                        error -> Toast.makeText(
                                this,
                                error.toString(),
                                Toast.LENGTH_LONG
                        ).show()

                ){

                    @Override
                    protected Map<String, String>
                    getParams(){

                        Map<String,String>
                                params =
                                new HashMap<>();

                        params.put(
                                "request_id",
                                String.valueOf(
                                        requestId
                                )
                        );

                        params.put(
                                "status",
                                status
                        );

                        return params;
                    }
                };

        Volley.newRequestQueue(this)
                .add(request);
    }
}