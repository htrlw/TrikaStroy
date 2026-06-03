package com.example.trikastroy;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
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

public class AssignObjectActivity extends AppCompatActivity {

    Spinner spUser, spObject;
    Button btnAssign;
    TextView tvBack;

    ArrayList<String> userNames;
    ArrayList<Integer> userIds;

    ArrayList<String> objectNames;
    ArrayList<Integer> objectIds;

    String URL_USERS =
            "http://okaybomg.beget.tech/api/get_users.php";

    String URL_OBJECTS =
            "http://okaybomg.beget.tech/api/get_all_objects.php";

    String URL_ASSIGN =
            "http://okaybomg.beget.tech/api/assign_user_object.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assign_object);

        spUser = findViewById(R.id.spUser);
        spObject = findViewById(R.id.spObject);
        btnAssign = findViewById(R.id.btnAssign);
        tvBack = findViewById(R.id.tvBack);

        userNames = new ArrayList<>();
        userIds = new ArrayList<>();

        objectNames = new ArrayList<>();
        objectIds = new ArrayList<>();

        tvBack.setOnClickListener(v -> finish());

        loadUsers();
        loadObjects();

        btnAssign.setOnClickListener(v -> assignObject());
    }

    private void loadUsers(){

        JsonArrayRequest request =
                new JsonArrayRequest(
                        Request.Method.GET,
                        URL_USERS,
                        null,

                        response -> {

                            try{

                                for(int i=0;
                                    i<response.length();
                                    i++){

                                    JSONObject user =
                                            response.getJSONObject(i);

                                    userIds.add(
                                            user.getInt("id")
                                    );

                                    userNames.add(
                                            user.getString(
                                                    "fullname"
                                            )
                                    );
                                }

                                ArrayAdapter<String> adapter =
                                        new ArrayAdapter<>(
                                                this,
                                                R.layout.spinner_item,
                                                userNames
                                        );

                                adapter.setDropDownViewResource(
                                        R.layout.spinner_dropdown_item
                                );

                                spUser.setAdapter(adapter);

                            }catch(Exception e){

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

    private void loadObjects(){

        JsonArrayRequest request =
                new JsonArrayRequest(
                        Request.Method.GET,
                        URL_OBJECTS,
                        null,

                        response -> {

                            try{

                                for(int i=0;
                                    i<response.length();
                                    i++){

                                    JSONObject object =
                                            response.getJSONObject(i);

                                    objectIds.add(
                                            object.getInt("id")
                                    );

                                    objectNames.add(
                                            object.getString(
                                                    "name"
                                            )
                                    );
                                }

                                ArrayAdapter<String> adapter =
                                        new ArrayAdapter<>(
                                                this,
                                                R.layout.spinner_item,
                                                objectNames
                                        );

                                adapter.setDropDownViewResource(
                                        R.layout.spinner_dropdown_item
                                );

                                spObject.setAdapter(adapter);

                            }catch(Exception e){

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

    private void assignObject(){

        int userId =
                userIds.get(
                        spUser.getSelectedItemPosition()
                );

        int objectId =
                objectIds.get(
                        spObject.getSelectedItemPosition()
                );

        StringRequest request =
                new StringRequest(

                        Request.Method.POST,
                        URL_ASSIGN,

                        response -> {

                            Toast.makeText(
                                    this,
                                    "Сотрудник назначен",
                                    Toast.LENGTH_LONG
                            ).show();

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
                                "user_id",
                                String.valueOf(
                                        userId
                                )
                        );

                        params.put(
                                "object_id",
                                String.valueOf(
                                        objectId
                                )
                        );

                        return params;
                    }
                };

        Volley.newRequestQueue(this)
                .add(request);
    }
}