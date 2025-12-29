package com.example.s72393_soalan1;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.view.View;
import android.widget.ArrayAdapter;

public class MainActivity extends AppCompatActivity {
    private EditText edtBill;
    private RadioGroup rgTip;
    private RadioButton rb5, rb10, rb15;
    private Button btnCalculate;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtBill = findViewById(R.id.edtBill);
        rgTip = findViewById(R.id.rgTip);
        rb5 = findViewById(R.id.rb5);
        rb10 = findViewById(R.id.rb10);
        rb15 = findViewById(R.id.rb15);
        btnCalculate = findViewById(R.id.btnCalculate);
        txtResult = findViewById(R.id.txtResult);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                handleCalculate();
            }
        });

        rgTip.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rb5) {
                } else if (checkedId == R.id.rb10) {
                }
            }
        });
    }

    private void handleCalculate() {
        String bill = edtBill.getText().toString().trim();

    if(bill.isEmpty())

    {
        edtBill.setError("Bill Amount Required");
        edtBill.requestFocus();
        return;
    }

    String tip = "";
    int selectedId = rgTip.getCheckedRadioButtonId();
    if(selectedId ==R.id.rb5)tip ="5%";
    else if(selectedId ==R.id.rb10)tip ="10%";
    else tip ="15%";

    String summary = "Bill Amount: " + bill +
            "\nTip Percentage: " + tip;

    txtResult.setText(summary);
    Toast.makeText(this,"Calculated !",
    Toast.LENGTH_SHORT).show();
}
    }

