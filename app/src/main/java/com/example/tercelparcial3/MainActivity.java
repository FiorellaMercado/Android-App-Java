package com.example.tercelparcial3;


import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    private static final int REQUEST_CALL_PHONE = 1;
    private static final int REQUEST_SEND_SMS = 2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
    public void makePhoneCall (View view) {
        if (ContextCompat.checkSelfPermission (MainActivity.this, Manifest.permission. CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions (MainActivity.this, new String[] {Manifest.permission. CALL_PHONE}, REQUEST_CALL_PHONE);
        } else {

            String phoneNumber = "0971882870"; // Coloca aquí el número de teléfono al que quieras llamar
            Intent intent = new Intent (Intent.ACTION_CALL);
            intent.setData (Uri.parse("tel:" + phoneNumber));
            startActivity(intent);
        }
    }
    public void makePhoneCall2 (View view) {
        if (ContextCompat.checkSelfPermission (MainActivity.this, Manifest.permission. CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions (MainActivity.this, new String[] {Manifest.permission. CALL_PHONE}, REQUEST_CALL_PHONE);
        } else {

            String phoneNumber = "0971449245";
            Intent intent = new Intent (Intent.ACTION_CALL);
            intent.setData (Uri.parse("tel:" + phoneNumber));
            startActivity(intent);
        }
    }

    public void sendSMS (View view) {

        if (ContextCompat.checkSelfPermission (MainActivity.this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions (MainActivity.this, new String[] {Manifest.permission.SEND_SMS}, REQUEST_SEND_SMS);
        } else {
            String phoneNumber = "0971882870";
            Intent intent = new Intent (Intent.ACTION_SENDTO);
            intent.setData (Uri.parse("smsto:" + phoneNumber));
            intent.putExtra("sms_body", "Hola, ¿cómo estás?...");
            startActivity(intent);
        }
    }
    public void sendSMS2 (View view) {

        if (ContextCompat.checkSelfPermission (MainActivity.this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions (MainActivity.this, new String[] {Manifest.permission.SEND_SMS}, REQUEST_SEND_SMS);
        } else {
            String phoneNumber = "0971449245"; // Coloca aquí el número de teléfono al que quieras enviar el mensaje
            Intent intent = new Intent (Intent.ACTION_SENDTO);
            intent.setData (Uri.parse("smsto:" + phoneNumber));
            intent.putExtra("sms_body", "Hola, ¿cómo estás?...");
            startActivity(intent);
        }
    }


    @Override
    public void onRequestPermissionsResult (int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult (requestCode, permissions, grantResults);
        switch (requestCode) {
            case REQUEST_CALL_PHONE:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    makePhoneCall (findViewById(R.id.button_call));
                } else {
                    Toast.makeText(this, "Permiso denegado para llamar", Toast.LENGTH_SHORT).show();
                }
                break;

            case REQUEST_SEND_SMS:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    sendSMS (findViewById(R.id.button_sms));
                } else {
                    Toast.makeText(this, "Permiso denegado para enviar SMS", Toast.LENGTH_SHORT).show();
                }
                break;


        }
    }
}
