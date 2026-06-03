package com.example.trikastroy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

public class MainActivity extends AppCompatActivity {

    Button btnProfile;
    Button btnObjects;
    Button btnMaterials;
    Button btnRequests;
    Button btnAssign;

    TextView tvLogout;
    TextView tvWelcome;
    TextView tvObjectsCount;
    TextView tvRequestsCount;
    TextView tvMaterialsCount;

    int userId;
    String fullname;
    String role;

    String email;

    String URL_STATS =
            "http://okaybomg.beget.tech/api/get_stats.php?user_id=";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        userId = getIntent().getIntExtra(
                "user_id",
                0
        );


        fullname = getIntent().getStringExtra(
                "fullname"
        );

        email = getIntent().getStringExtra(
                "email");

        role = getIntent().getStringExtra(
                "role"
        );

        btnProfile = findViewById(R.id.btnProfile);
        btnObjects = findViewById(R.id.btnObjects);
        btnMaterials = findViewById(R.id.btnMaterials);
        btnRequests = findViewById(R.id.btnRequests);
        btnAssign =
                findViewById(R.id.btnAssign);

        btnAssign.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            MainActivity.this,
                            AssignObjectActivity.class
                    )
            );

        });

        if(role != null && role.equals("admin")){

            btnObjects.setText(
                    "Все объекты"
            );

        }

        if(role.equals("admin")){

            btnAssign.setVisibility(
                    View.VISIBLE
            );

        }

        tvLogout = findViewById(R.id.tvLogout);

        tvWelcome = findViewById(R.id.tvWelcome);

        tvObjectsCount =
                findViewById(R.id.tvObjectsCount);

        tvRequestsCount =
                findViewById(R.id.tvRequestsCount);

        tvMaterialsCount =
                findViewById(R.id.tvMaterialsCount);

        tvWelcome.setText(
                "Добро пожаловать,\n" + fullname
        );

        loadStats();

        tvLogout.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            LoginActivity.class
                    );

            startActivity(intent);

            finish();

        });

        btnProfile.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            ProfileActivity.class
                    );

            intent.putExtra(
                    "fullname",
                    fullname
            );

            intent.putExtra(
                    "email",
                    email);

            intent.putExtra(
                    "role",
                    role
            );

            startActivity(intent);

        });

        btnObjects.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            ObjectsActivity.class
                    );

            intent.putExtra(
                    "user_id",
                    userId
            );

            intent.putExtra(
                    "role",
                    role);

            startActivity(intent);

        });

        btnRequests.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            RequestsActivity.class
                    );

            intent.putExtra(
                    "role",
                    role);

            intent.putExtra(
                    "user_id",
                    userId
            );

            startActivity(intent);

        });

        btnMaterials.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            MaterialsActivity.class
                    );

            startActivity(intent);

        });

    }

    private void loadStats(){

        JsonObjectRequest request =
                new JsonObjectRequest(

                        Request.Method.GET,

                        URL_STATS + userId,

                        null,

                        response -> {

                            try {

                                int objects =
                                        response.getInt(
                                                "objects"
                                        );

                                int requests =
                                        response.getInt(
                                                "requests"
                                        );

                                int materials =
                                        response.getInt(
                                                "materials"
                                        );

                                tvObjectsCount.setText(
                                        "Мои объекты: "
                                                + objects
                                );

                                tvRequestsCount.setText(
                                        "Мои заявки: "
                                                + requests
                                );

                                tvMaterialsCount.setText(
                                        "Материалов в системе: "
                                                + materials
                                );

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
}