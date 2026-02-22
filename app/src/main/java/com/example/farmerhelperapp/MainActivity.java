package com.example.farmerhelperapp;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    String phone = "9876543210";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Spinner spCrop = findViewById(R.id.spCrop);
        Spinner spSoil = findViewById(R.id.spSoil);
        Spinner spSeason = findViewById(R.id.spSeason);
        TextView tvResult = findViewById(R.id.tvResult);
        Button btnShow = findViewById(R.id.btnShow);
        Button btnCall = findViewById(R.id.btnCall);
        Button btnSMS = findViewById(R.id.btnSMS);
        Button btnEmail = findViewById(R.id.btnEmail);
        spCrop.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Rice", "Wheat", "Cotton"}));
        spSoil.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Clay", "Sandy", "Loamy"}));
        spSeason.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Summer", "Winter", "Rainy"}));
        btnShow.setOnClickListener(v -> {
            String crop = spCrop.getSelectedItem().toString();
            if (crop.equals("Rice"))
                tvResult.setText("Rice grows well in clay soil with good water supply.");
            else if (crop.equals("Wheat"))
                tvResult.setText("Wheat requires cool climate and loamy soil.");
            else
                tvResult.setText("Cotton grows best in black soil with warm climate.");
        });
        btnCall.setOnClickListener(v -> confirm("call"));
        btnSMS.setOnClickListener(v -> confirm("sms"));
        btnEmail.setOnClickListener(v -> sendEmail());
    }
    private void confirm(String type) {
        new AlertDialog.Builder(this)
                .setTitle("Confirm")
                .setMessage("Do you want to proceed?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    if (type.equals("call")) {
                        Intent callIntent = new Intent(Intent.ACTION_DIAL);
                        callIntent.setData(Uri.parse("tel:" + phone));
                        startActivity(callIntent);
                    } else {
                        Intent smsIntent = new Intent(Intent.ACTION_VIEW);
                        smsIntent.setData(Uri.parse("sms:" + phone));
                        startActivity(smsIntent);
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }
    private void sendEmail() {
        Intent emailIntent = new Intent(Intent.ACTION_SEND);
        emailIntent.setType("message/rfc822");
        emailIntent.putExtra(Intent.EXTRA_EMAIL,
                new String[]{"agri@gmail.com"});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Farmer Guidance Request");
        emailIntent.putExtra(Intent.EXTRA_TEXT, "Hello Expert, I need guidance.");
        startActivity(Intent.createChooser(emailIntent, "Send Email"));
    }
}