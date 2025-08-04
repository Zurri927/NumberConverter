package com.example.numberconverter;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextDecimal;
    private EditText editTextBinary;
    private EditText editTextOctal;
    private EditText editTextHexa;
    private Button buttonClear;
    private String value;

    private View.OnFocusChangeListener onFocusChangeListener;
    private TextWatcher textWatcher;
    private View.OnClickListener copyClickListener;
    private int focusedViewId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextDecimal = findViewById(R.id.etvDecimal);
        editTextBinary = findViewById(R.id.etvBinary);
        editTextOctal = findViewById(R.id.etvOctal);
        editTextHexa = findViewById(R.id.etvHexa);

        buttonClear = findViewById(R.id.btnClear);
        buttonClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFields();
                Toast.makeText(MainActivity.this, "All fields cleared", Toast.LENGTH_SHORT).show();
            }
        });
            textWatcher = new TextWatcher() {

                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    value = ((EditText) findViewById(focusedViewId)).getText().toString().trim();

                    if (value.length() > 0) {
                        convertNumber();
                    }
                }

                @Override
                public void afterTextChanged(Editable s) {

                }
            };

        onFocusChangeListener = new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                   // Toast.makeText(getApplicationContext(),"FOCUS IN", Toast.LENGTH_SHORT).show();
                    focusedViewId = v.getId();
                    ((EditText) findViewById(focusedViewId)).addTextChangedListener(textWatcher);
                    GradientDrawable gradientDrawable = new GradientDrawable (
                        GradientDrawable.Orientation.TR_BL,
                        new int[] {Color.parseColor("#CCCC30"), Color.parseColor("#EC8282") }
                    );
                    gradientDrawable.setShape(GradientDrawable.RECTANGLE);
                    gradientDrawable.setCornerRadius(10);
                    if (focusedViewId == R.id.etvDecimal) {
                        gradientDrawable.setStroke(8, ContextCompat.getColor(getApplicationContext(), android.R.color.holo_green_light));
                    } else {
                        gradientDrawable.setStroke(8,
                                ContextCompat.getColor(getApplicationContext(), android.R.color.holo_blue_light));
                    }
                    v.setBackground(gradientDrawable);
                } else {
                    ((EditText) findViewById(focusedViewId)).removeTextChangedListener(textWatcher);
                    if (focusedViewId == R.id.etvDecimal) {
                        v.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.focusview_design));
                    } else {
                        v.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.view_design));
                    }
                }

            }
        };
        editTextDecimal.setOnFocusChangeListener(onFocusChangeListener);
        editTextBinary.setOnFocusChangeListener(onFocusChangeListener);
        editTextOctal.setOnFocusChangeListener(onFocusChangeListener);
        editTextHexa.setOnFocusChangeListener(onFocusChangeListener);

        copyClickListener = new View.OnClickListener() {
            public void onClick(View v) {

                ClipboardManager clipboardManager = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clipData = null;

                if (v.getId() == R.id.copyDecimal) {
                    clipData = ClipData.newPlainText("Copied Data", editTextDecimal.getText().toString());

                } else if (v.getId() == R.id.copyBinary) {
                    clipData = ClipData.newPlainText("Copied Data", editTextBinary.getText().toString());

                } else if (v.getId() == R.id.copyOctal) {
                    clipData = ClipData.newPlainText("Copied Data", editTextOctal.getText().toString());

                } else if (v.getId() == R.id.copyHexa) {
                    clipData = ClipData.newPlainText("Copied Data", editTextHexa.getText().toString());
                }

                if (clipData != null) {
                    clipboardManager.setPrimaryClip(clipData);
                    CharSequence copiedText = clipData.getItemAt(0).getText();

                    Toast.makeText(MainActivity.this, "Copied: " + copiedText, Toast.LENGTH_SHORT).show();
                }
            }
        };
        findViewById(R.id.copyDecimal).setOnClickListener(copyClickListener);
        findViewById(R.id.copyBinary).setOnClickListener(copyClickListener);
        findViewById(R.id.copyOctal).setOnClickListener(copyClickListener);
        findViewById(R.id.copyHexa).setOnClickListener(copyClickListener);
    }

    private void clearFields() {
        editTextDecimal.setText("");
        editTextBinary.setText("");
        editTextOctal.setText("");
        editTextHexa.setText("");
    }

    private void convertNumber() {

        try {
            long num = 0;

            if (focusedViewId == R.id.etvDecimal) {
                num = Long.parseLong(value);
                editTextBinary.setText(String.valueOf(Long.toBinaryString(num)));
                editTextOctal.setText(String.valueOf(Long.toOctalString(num)));
                editTextHexa.setText(String.valueOf(Long.toHexString(num)));

            } else if (focusedViewId == R.id.etvBinary) {
                num = Long.parseLong(value, 2);
                editTextDecimal.setText(String.valueOf(num));
                editTextOctal.setText(String.valueOf(Long.toOctalString(num)));
                editTextHexa.setText(String.valueOf(Long.toHexString(num)));

            } else if (focusedViewId == R.id.etvOctal) {
                num = Long.parseLong(value, 8);
                editTextDecimal.setText(String.valueOf(num));
                editTextBinary.setText(String.valueOf(Long.toBinaryString(num)));
                editTextHexa.setText(String.valueOf(Long.toHexString(num)));

            } else if (focusedViewId == R.id.etvHexa) {
                num = Long.parseLong(value, 16);
                editTextDecimal.setText(String.valueOf(num));
                editTextBinary.setText(String.valueOf(Long.toBinaryString(num)));
                editTextOctal.setText(String.valueOf(Long.toOctalString(num)));
            }

            Button aboutButton = findViewById(R.id.myButton);
            aboutButton.setOnClickListener(v -> {
                Toast.makeText(MainActivity.this, "Phoung Phoung(ZPK)", Toast.LENGTH_LONG).show();
            });

        } catch (NumberFormatException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
