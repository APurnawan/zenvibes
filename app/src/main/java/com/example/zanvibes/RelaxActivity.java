package com.example.zanvibes;

import androidx.appcompat.app.AppCompatActivity;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Locale;

public class RelaxActivity extends AppCompatActivity implements TextToSpeech.OnInitListener {

    MediaPlayer mp;
    TextToSpeech tts;
    Button btnPlay, btnStop, btnAfirmasi, btnSimpan;
    TextView txtJudul, txtAfirmasi;
    String kategori, afirmasi;
    FileService fileService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_relax);

        txtJudul = findViewById(R.id.txtJudul);
        txtAfirmasi = findViewById(R.id.txtAfirmasi);
        btnPlay = findViewById(R.id.btnPlay);
        btnStop = findViewById(R.id.btnStop);
        btnAfirmasi = findViewById(R.id.btnAfirmasi);
        btnSimpan = findViewById(R.id.btnSimpan);

        kategori = getIntent().getStringExtra("kategori");
        txtJudul.setText("Kategori: " + kategori.toUpperCase());

        fileService = new FileService();
        tts = new TextToSpeech(this, this);
        mp = new MediaPlayer();

        switch (kategori) {
            case "meditasi":
                afirmasi = "Take a deep breath and feel the calm in your heart.";
                break;
            case "tidur":
                afirmasi = "Calm your mind, let your body rest peacefully.";
                break;
            case "fokus":
                afirmasi = "Focus on your goal, you can definitely achieve it.";
                break;
            case "relaks":
                afirmasi = "Relax yourself and enjoy this moment to the fullest.";
                break;
            default:
                afirmasi = "Enjoy this moment in peace.";
        }
        txtAfirmasi.setText(afirmasi);

        btnPlay.setOnClickListener(v -> {
            try {
                AssetFileDescriptor afd = getAssets().openFd(kategori + ".mp3");
                mp.reset();
                mp.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
                mp.prepare();
                mp.start();
                Toast.makeText(this, "Memutar audio: " + kategori, Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "Gagal memutar audio!", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        });

        btnStop.setOnClickListener(v -> {
            if (mp.isPlaying()) {
                mp.stop();
                mp.reset();
                Toast.makeText(this, "Audio dihentikan", Toast.LENGTH_SHORT).show();
            }
        });

        btnAfirmasi.setOnClickListener(v ->
                tts.speak(afirmasi, TextToSpeech.QUEUE_FLUSH, null, null));

        btnSimpan.setOnClickListener(v -> {
            FileService fileService = new FileService();
            fileService.simpanFavorit(RelaxActivity.this, kategori);
            Toast.makeText(RelaxActivity.this, "Kategori " + kategori + " disimpan sebagai favorit", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            tts.setLanguage(new Locale("id", "ID"));
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mp != null) {
            if (mp.isPlaying()) mp.stop();
            mp.release();
        }
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
    }
}
