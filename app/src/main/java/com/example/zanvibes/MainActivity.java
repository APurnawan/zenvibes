package com.example.zanvibes;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    ImageView imgMeditasi, imgTidur, imgFokus;
    TextView txtFavorit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtFavorit = findViewById(R.id.txtFavorit);
        imgMeditasi = findViewById(R.id.imgMeditasi);
        imgTidur = findViewById(R.id.imgTidur);
        imgFokus = findViewById(R.id.imgFokus);


        tampilkanFavorit();

        imgMeditasi.setOnClickListener(v -> bukaRelaxActivity("meditasi"));
        imgTidur.setOnClickListener(v -> bukaRelaxActivity("tidur"));
        imgFokus.setOnClickListener(v -> bukaRelaxActivity("fokus"));
    }

    @Override
    protected void onResume() {
        super.onResume();
        tampilkanFavorit();
    }

    private void tampilkanFavorit() {
        FileService fileService = new FileService();
        String favorit = fileService.bacaFavorit(this);

        if (favorit != null && !favorit.isEmpty()) {
            txtFavorit.setText("Favorit terakhir: " + favorit);
        } else {
            txtFavorit.setText("Favorit terakhir: -");
        }
    }

    private void bukaRelaxActivity(String kategori) {
        Intent intent = new Intent(MainActivity.this, RelaxActivity.class);
        intent.putExtra("kategori", kategori);
        startActivity(intent);
    }
}
