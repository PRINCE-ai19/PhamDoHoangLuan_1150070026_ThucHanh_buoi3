package com.example.bai_1;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // Buttons bài Custom Button
    Button btnBgSelector, btnBgSelectorDisabled, btnDrawableSelector, btnTxtSelector;
    Button btnRoundShape, btnBgShape, btnSelectorShape;

    // Buttons bài Custom Dialog + Toast
    Button buttonShowCustomDialog, buttonShowCustomToast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ===========================
        // ÁNH XẠ SELECTOR GROUP
        // ===========================
        btnBgSelector = findViewById(R.id.btnBgSelector);
        btnBgSelectorDisabled = findViewById(R.id.btnBgSelectorDisabled);
        btnDrawableSelector = findViewById(R.id.btnDrawableSelector);
        btnTxtSelector = findViewById(R.id.btnTxtSelector);

        // ===========================
        // ÁNH XẠ SHAPES GROUP
        // ===========================
        btnRoundShape = findViewById(R.id.btnRoundShape);
        btnBgShape = findViewById(R.id.btnBgShape);
        btnSelectorShape = findViewById(R.id.btnSelectorShape);

        // ===========================
        // ÁNH XẠ BUTTON DIALOG + TOAST
        // ===========================
        buttonShowCustomDialog = findViewById(R.id.buttonShowCustomDialog);
        buttonShowCustomToast = findViewById(R.id.buttonShowCustomToast);

        // ===========================
        // GÁN SỰ KIỆN SELECTORS
        // ===========================
        btnBgSelector.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Bạn nhấn: Background Selector", Toast.LENGTH_SHORT).show()
        );

        btnBgSelectorDisabled.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Nút này đang disable!", Toast.LENGTH_SHORT).show()
        );

        btnDrawableSelector.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Bạn nhấn: Drawable Selector", Toast.LENGTH_SHORT).show()
        );

        btnTxtSelector.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Bạn nhấn: Text Color Selector", Toast.LENGTH_SHORT).show()
        );

        // ===========================
        // GÁN SỰ KIỆN SHAPES
        // ===========================
        btnRoundShape.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Bạn nhấn: Rounded Shape", Toast.LENGTH_SHORT).show()
        );

        btnBgShape.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Bạn nhấn: Gradient Shape", Toast.LENGTH_SHORT).show()
        );

        btnSelectorShape.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Bạn nhấn: Shape Selector (nhấn giữ thử)", Toast.LENGTH_SHORT).show()
        );

        // ===========================
        // GÁN SỰ KIỆN CUSTOM DIALOG + TOAST
        // ===========================
        buttonShowCustomDialog.setOnClickListener(v -> showCustomDialog());
        buttonShowCustomToast.setOnClickListener(v -> showCustomToast());
    }

    // =====================================================
    // HÀM HIỂN THỊ CUSTOM DIALOG
    // =====================================================
    private void showCustomDialog() {

        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.custom_dialog);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        // Ánh xạ View bên trong dialog
        EditText edtUsername = dialog.findViewById(R.id.edtUsername);
        EditText edtPassword = dialog.findViewById(R.id.edtPassword);
        Button btnAgree = dialog.findViewById(R.id.btnAgree);
        Button btnExit = dialog.findViewById(R.id.btnExit);

        // Giá trị mặc định
        edtUsername.setText("admin");
        edtPassword.setText("12345678");

        // Sự kiện nút Đồng Ý
        btnAgree.setOnClickListener(v -> {

            String user = edtUsername.getText().toString();
            String pass = edtPassword.getText().toString();

            if (user.equals("admin") && pass.equals("12345678")) {
                Toast.makeText(MainActivity.this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            } else {
                Toast.makeText(MainActivity.this, "Sai tài khoản hoặc mật khẩu!", Toast.LENGTH_SHORT).show();
            }
        });

        // Sự kiện nút THOÁT
        btnExit.setOnClickListener(v -> {
            dialog.dismiss();
            Toast.makeText(MainActivity.this, "Đã thoát", Toast.LENGTH_SHORT).show();
        });

        dialog.show();
    }

    // =====================================================
    // HÀM HIỂN THỊ CUSTOM TOAST
    // =====================================================
    private void showCustomToast() {

        LayoutInflater inflater = getLayoutInflater();
        View view = inflater.inflate(R.layout.custom_toast, null);

        Toast toast = new Toast(getApplicationContext());
        toast.setView(view);
        toast.setGravity(Gravity.CENTER, 0, 0);
        toast.setDuration(Toast.LENGTH_LONG);
        toast.show();
    }
}
