package com.example.priyashop;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button loginButton = findViewById(R.id.loginButton);
        Button menuButton = findViewById(R.id.menuButton);
        TextView breadChip = findViewById(R.id.breadChip);
        TextView cakeChip = findViewById(R.id.cakeChip);
        TextView pastryChip = findViewById(R.id.pastryChip);
        TextView cupcakeChip = findViewById(R.id.cupcakeChip);
        Button sourdoughButton = findViewById(R.id.sourdoughButton);
        Button chocolateCakeButton = findViewById(R.id.chocolateCakeButton);
        Button croissantButton = findViewById(R.id.croissantButton);

        boolean isLoggedIn = getIntent().getBooleanExtra("is_logged_in", false);

        if (isLoggedIn) {
            loginButton.setText(R.string.logged_in_button);
            showMessage(getString(R.string.logged_in_message));
        }

        loginButton.setOnClickListener(view -> {
            if (isLoggedIn) {
                showMessage(getString(R.string.checkout_demo_message));
            } else {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        menuButton.setOnClickListener(view -> showMessage("Fresh menu coming up."));
        breadChip.setOnClickListener(view -> showMessage("Showing artisan breads."));
        cakeChip.setOnClickListener(view -> showMessage("Showing celebration cakes."));
        pastryChip.setOnClickListener(view -> showMessage("Showing flaky pastries."));
        cupcakeChip.setOnClickListener(view -> showMessage("Showing cupcake boxes."));
        sourdoughButton.setOnClickListener(view -> showMessage("Sourdough loaf added to your demo cart."));
        chocolateCakeButton.setOnClickListener(view -> showMessage("Chocolate truffle cake added to your demo cart."));
        croissantButton.setOnClickListener(view -> showMessage("Butter croissant added to your demo cart."));
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
