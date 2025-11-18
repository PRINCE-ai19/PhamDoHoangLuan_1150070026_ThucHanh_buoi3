package com.example.bai1;

import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView lvMain;
    ArrayList<Product> productList;
    MyListViewAdapter adapter;

    String[] titles = {
            "Hamburger", "Bánh mì", "Bánh bao",
            "Bánh ú", "Bánh giò chay", "Bánh giò nhân thịt"
    };

    String[] descriptions = {
            "Bánh mì kẹp thịt tròn", "Bánh mì kẹp thịt", "Bánh bao nhân thịt, trứng",
            "Bánh ú dùng cho tết, lễ", "Bánh giò chay bằng nếp hoặc tẻ", "Bánh giò có nhân thịt"
    };

    String[] prices = {
            "Giá: 12.000đ", "Giá: 10.000đ", "Giá: 12.000đ",
            "Giá: 5.000đ", "Giá: 5.000đ", "Giá: 8.000đ"
    };

    int[] imgs = {
            R.drawable.hamburger, R.drawable.banhmi, R.drawable.banhbao,
            R.drawable.banhu, R.drawable.banhgiochay, R.drawable.banhgiohan
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Xử lý EdgeToEdge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ
        lvMain = findViewById(R.id.lvMain);

        // Tạo danh sách
        productList = new ArrayList<>();
        for (int i = 0; i < titles.length; i++) {
            productList.add(new Product(imgs[i], titles[i], descriptions[i], prices[i]));
        }

        // Tạo adapter
        adapter = new MyListViewAdapter(this, productList);

        // Gán adapter cho ListView
        lvMain.setAdapter(adapter);

        // Bắt sự kiện click
        lvMain.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, android.view.View view, int position, long id) {
                // Ở đây bạn có thể mở chi tiết sản phẩm hoặc Toast
            }
        });
    }
}
