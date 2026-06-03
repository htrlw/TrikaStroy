package com.example.trikastroy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin;

    String URL_LOGIN = "http://okaybomg.beget.tech/api/login.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> loginUser());

    }

    private void loginUser(){

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        StringRequest stringRequest = new StringRequest(
                Request.Method.POST,
                URL_LOGIN,

                response -> {

                    try {

                        JSONObject jsonObject = new JSONObject(response);

                        boolean success = jsonObject.getBoolean("success");

                        if(success){

                            Toast.makeText(this,
                                    "Вход выполнен",
                                    Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(
                                    LoginActivity.this,
                                    MainActivity.class);

                            intent.putExtra(
                                    "user_id",
                                    jsonObject.getInt("user_id"));

                            intent.putExtra(
                                    "fullname",
                                    jsonObject.getString("fullname"));
                            intent.putExtra(
                                    "email",
                                    jsonObject.getString("email"));

                            intent.putExtra(
                                    "role",
                                    jsonObject.getString("role"));

                            startActivity(intent);

                            finish();

                        } else {

                            Toast.makeText(this,
                                    "Неверный email или пароль",
                                    Toast.LENGTH_SHORT).show();
                        }

                    } catch (Exception e){

                        e.printStackTrace();

                    }

                },

                error -> {

                    if(error.networkResponse != null){

                        String response = new String(error.networkResponse.data);

                        Toast.makeText(this,
                                response,
                                Toast.LENGTH_LONG).show();

                    } else {

                        Toast.makeText(this,
                                error.toString(),
                                Toast.LENGTH_LONG).show();
                    }

                })

        {

            @Override
            protected Map<String, String> getParams(){

                Map<String, String> params = new HashMap<>();


                params.put("email", email);
                params.put("password", password);

                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);

    }
}