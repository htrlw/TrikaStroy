package com.example.trikastroy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RequestsActivity extends AppCompatActivity {

    TextView tvBack;
    TextView tvTitle;

    Spinner spObject;
    Spinner spRequestType;

    EditText etRequest;

    Button btnAddRequest;
    Button btnAdminStatus;

    ListView listRequests;


    ArrayList<RequestModel> requestsList;
    ArrayList<ObjectModel> objectsList;

    int userId;
    String role;

    String URL_GET_REQUESTS =
            "http://okaybomg.beget.tech/api/get_requests.php?user_id=";

    String URL_ADD_REQUEST =
            "http://okaybomg.beget.tech/api/add_request.php";

    String URL_GET_OBJECTS =
            "http://okaybomg.beget.tech/api/get_objects.php?user_id=";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_requests);

        btnAddRequest = findViewById(R.id.btnAddRequest);
        btnAdminStatus = findViewById(R.id.btnAdminStatus);
        tvTitle = findViewById(R.id.tvTitle);

        role = getIntent().getStringExtra(
                "role"
        );

        userId = getIntent().getIntExtra(
                "user_id",
                0
        );



        btnAdminStatus.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            RequestsActivity.this,
                            AdminRequestsActivity.class
                    );

            startActivity(intent);

        });

        tvBack = findViewById(R.id.tvBack);


        spObject = findViewById(R.id.spObject);
        spRequestType = findViewById(R.id.spRequestType);

        etRequest = findViewById(R.id.etRequest);


        listRequests = findViewById(R.id.listRequests);

        if(role != null && role.equals("admin")){

            tvTitle.setText(
                    "Управление заявками"
            );
            spObject.setVisibility(View.GONE);
            spRequestType.setVisibility(View.GONE);
            etRequest.setVisibility(View.GONE);
            btnAddRequest.setVisibility(View.GONE);

            btnAdminStatus.setVisibility(
                    android.view.View.VISIBLE
            );

        }

        requestsList = new ArrayList<>();
        objectsList = new ArrayList<>();

        loadObjects();
        loadRequests();

        String[] requestTypes = {
                "Пополнение материалов",
                "Проблема на объекте",
                "Неисправность оборудования",
                "Запрос техники",
                "Другое"
        };

        ArrayAdapter<String> typeAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        requestTypes
                );

        typeAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spRequestType.setAdapter(typeAdapter);

        tvBack.setOnClickListener(v -> finish());

        btnAddRequest.setOnClickListener(v -> addRequest());
    }

    private void loadObjects(){

        JsonArrayRequest request =
                new JsonArrayRequest(

                        Request.Method.GET,
                        URL_GET_OBJECTS + userId,
                        null,

                        response -> {

                            try {

                                objectsList.clear();

                                for(int i = 0;
                                    i < response.length();
                                    i++){

                                    JSONObject object =
                                            response.getJSONObject(i);

                                    objectsList.add(
                                            new ObjectModel(
                                                    object.getInt("id"),
                                                    object.getString("name"),
                                                    object.getString("address"),
                                                    object.getString("status")
                                            )
                                    );
                                }

                                ArrayAdapter<ObjectModel> adapter =
                                        new ArrayAdapter<>(
                                                this,
                                                android.R.layout.simple_spinner_item,
                                                objectsList
                                        );

                                adapter.setDropDownViewResource(
                                        android.R.layout.simple_spinner_dropdown_item
                                );

                                spObject.setAdapter(adapter);

                            } catch (Exception e){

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

    private void loadRequests(){

        JsonArrayRequest request =
                new JsonArrayRequest(

                        Request.Method.GET,
                        URL_GET_REQUESTS + userId,
                        null,

                        response -> {

                            try {

                                requestsList.clear();

                                for(int i = 0;
                                    i < response.length();
                                    i++){

                                    JSONObject object =
                                            response.getJSONObject(i);

                                    requestsList.add(
                                            new RequestModel(
                                                    object.getInt("id"),
                                                    object.getString("request_type"),
                                                    object.getString("request_text"),
                                                    object.getString("status"),
                                                    object.getString("created_at"),
                                                    object.getString("object_name"),
                                                    object.getString("fullname")
                                            )
                                    );
                                }

                                RequestAdapter adapter =
                                        new RequestAdapter(
                                                this,
                                                requestsList
                                        );

                                listRequests.setAdapter(adapter);

                            } catch (Exception e){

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

    private void addRequest(){

        String requestText =
                etRequest.getText().toString().trim();

        ObjectModel selectedObject =
                (ObjectModel) spObject.getSelectedItem();

        String requestType =
                spRequestType.getSelectedItem().toString();

        StringRequest request =
                new StringRequest(

                        Request.Method.POST,
                        URL_ADD_REQUEST,

                        response -> {

                            Toast.makeText(
                                    this,
                                    "Заявка создана",
                                    Toast.LENGTH_LONG
                            ).show();

                            etRequest.setText("");

                            loadRequests();

                        },

                        error -> Toast.makeText(
                                this,
                                error.toString(),
                                Toast.LENGTH_LONG
                        ).show()

                ){

                    @Override
                    protected Map<String, String> getParams(){

                        Map<String, String> params =
                                new HashMap<>();

                        params.put(
                                "user_id",
                                String.valueOf(userId)
                        );

                        params.put(
                                "object_id",
                                String.valueOf(selectedObject.id)
                        );

                        params.put(
                                "request_type",
                                requestType
                        );

                        params.put(
                                "request_text",
                                requestText
                        );

                        return params;
                    }
                };

        Volley.newRequestQueue(this)
                .add(request);
    }
}