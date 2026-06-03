package com.example.trikastroy;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import android.widget.EditText;

import com.android.volley.toolbox.StringRequest;


import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ObjectsActivity extends AppCompatActivity {

    ListView listObjects;
    TextView tvBack;

    Button btnAddObject;


    ArrayList<ObjectModel> objectsList;

    int userId;

    String role;

    String URL_ALL_OBJECTS =
            "http://okaybomg.beget.tech/api/get_all_objects.php";

    String URL_GET_OBJECTS =
            "http://okaybomg.beget.tech/api/get_objects.php?user_id=";

    String URL_ADD_OBJECT =
            "http://okaybomg.beget.tech/api/add_object.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_objects);

        role = getIntent().getStringExtra(
                "role"
        );

        userId = getIntent().getIntExtra(
                "user_id",
                0
        );

        btnAddObject =
                findViewById(R.id.btnAddObject);

        if(role != null &&
                role.equals("admin")){

            btnAddObject.setVisibility(
                    View.VISIBLE
            );

        }

        listObjects = findViewById(R.id.listObjects);

        btnAddObject = findViewById(R.id.btnAddObject);

        if(role != null &&
                role.equals("admin")){

            btnAddObject.setVisibility(
                    View.VISIBLE
            );

        }

        btnAddObject.setOnClickListener(v ->
                showAddObjectDialog());


        tvBack = findViewById(R.id.tvBack);

        objectsList = new ArrayList<>();

        loadObjects();

        tvBack.setOnClickListener(v -> finish());
    }

    private void loadObjects(){

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                (role != null &&
                        role.equals("admin"))
                        ? URL_ALL_OBJECTS
                        : URL_GET_OBJECTS + userId,
                null,

                response -> {

                    try {

                        objectsList.clear();

                        for(int i = 0; i < response.length(); i++){

                            JSONObject object =
                                    response.getJSONObject(i);

                            int id =
                                    object.getInt("id");

                            String name =
                                    object.getString("name");

                            String address =
                                    object.getString("address");

                            String status =
                                    object.getString("status");

                            objectsList.add(
                                    new ObjectModel(
                                            id,
                                            name,
                                            address,
                                            status
                                    )
                            );
                        }

                        ObjectAdapter adapter =
                                new ObjectAdapter(
                                        this,
                                        objectsList
                                );

                        listObjects.setAdapter(adapter);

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

        RequestQueue queue =
                Volley.newRequestQueue(this);

        queue.add(request);
    }

    private void showAddObjectDialog(){

        View view =
                getLayoutInflater().inflate(
                        R.layout.dialog_add_object,
                        null
                );

        EditText etName =
                view.findViewById(R.id.etName);

        EditText etAddress =
                view.findViewById(R.id.etAddress);

        Spinner spStatus =
                view.findViewById(R.id.spStatus);

        String[] statuses = {

                "Подготовка",
                "В работе",
                "Завершен"

        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        R.layout.spinner_item,
                        statuses
                );

        adapter.setDropDownViewResource(
                R.layout.spinner_dropdown_item
        );

        spStatus.setAdapter(adapter);

        new AlertDialog.Builder(this)
                .setTitle("Добавление объекта")
                .setView(view)

                .setPositiveButton(
                        "Добавить",
                        (dialog, which) -> {

                            String name =
                                    etName.getText()
                                            .toString()
                                            .trim();

                            String address =
                                    etAddress.getText()
                                            .toString()
                                            .trim();

                            String status =
                                    spStatus.getSelectedItem()
                                            .toString();

                            addObject(
                                    name,
                                    address,
                                    status
                            );

                        })

                .setNegativeButton(
                        "Отмена",
                        null
                )

                .show();
    }

    private void addObject(String name,
                           String address,
                           String status){

        StringRequest request =
                new StringRequest(

                        Request.Method.POST,
                        URL_ADD_OBJECT,

                        response -> {

                            Toast.makeText(
                                    this,
                                    "Объект добавлен",
                                    Toast.LENGTH_LONG
                            ).show();

                            objectsList.clear();

                            loadObjects();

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
                                "name",
                                name
                        );

                        params.put(
                                "address",
                                address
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
