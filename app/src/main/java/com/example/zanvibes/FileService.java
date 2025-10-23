package com.example.zanvibes;

import android.content.Context;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class FileService {


    public void simpanFavorit(Context context, String kategori) {
        try {
            FileOutputStream fos = context.openFileOutput("favorit.txt", Context.MODE_PRIVATE);
            fos.write(kategori.getBytes());
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public String bacaFavorit(Context context) {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(context.openFileInput("favorit.txt")))) {

            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }

        } catch (IOException e) {

            return "";
        }
        return sb.toString();
    }
}
