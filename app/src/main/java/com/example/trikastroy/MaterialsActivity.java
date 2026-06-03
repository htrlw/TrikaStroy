package com.example.trikastroy;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;

public class MaterialsActivity
        extends AppCompatActivity {

    TextView tvBack;

    ListView listMaterials;

    ArrayList<MaterialModel> materialsList;

    String URL_MATERIALS =
            "http://okaybomg.beget.tech/api/get_materials.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_materials);

        tvBack = findViewById(R.id.tvBack);

        listMaterials =
                findViewById(R.id.listMaterials);

        materialsList = new ArrayList<>();

        loadMaterials();

        tvBack.setOnClickListener(v -> finish());
    }

    private void loadMaterials(){

        JsonArrayRequest request =
                new JsonArrayRequest(

                        Request.Method.GET,
                        URL_MATERIALS,
                        null,

                        response -> {

                            try {

                                materialsList.clear();

                                for(int i = 0;
                                    i < response.length();
                                    i++){

                                    JSONObject object =
                                            response.getJSONObject(i);

                                    String name =
                                            object.getString("name");

                                    String quantity =
                                            object.getString("quantity");

                                    String unit =
                                            object.getString("unit");

                                    materialsList.add(

                                            new MaterialModel(
                                                    name,
                                                    quantity,
                                                    unit
                                            )
                                    );
                                }

                                MaterialAdapter adapter =
                                        new MaterialAdapter(
                                                this,
                                                materialsList);

                                listMaterials.setAdapter(adapter);

                            } catch (Exception e){

                                Toast.makeText(this,
                                        e.toString(),
                                        Toast.LENGTH_LONG).show();
                            }

                        },

                        error -> Toast.makeText(this,
                                error.toString(),
                                Toast.LENGTH_LONG).show()

                );

        RequestQueue queue =
                Volley.newRequestQueue(this);

        queue.add(request);
    }
}