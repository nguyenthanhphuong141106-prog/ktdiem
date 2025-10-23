package com.example.tinhdiemtrungbinh

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat

class diemtbMainActivity : AppCompatActivity() {

    private lateinit var edtDiem1: EditText
    private lateinit var edtDiem2: EditText
    private lateinit var edtDiem3: EditText
    private lateinit var btnTinhDiem: Button
    private lateinit var tvKetQua: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_diemtb_activity)

        // Ánh xạ
        edtDiem1 = findViewById(R.id.edtDiem1)
        edtDiem2 = findViewById(R.id.edtDiem2)
        edtDiem3 = findViewById(R.id.edtDiem3)
        btnTinhDiem = findViewById(R.id.btnTinhDiem)
        tvKetQua = findViewById(R.id.tvKetQua)

        // Xử lý khi nhấn nút
        btnTinhDiem.setOnClickListener {
            try {
                val d1 = edtDiem1.text.toString().toDouble()
                val d2 = edtDiem2.text.toString().toDouble()
                val d3 = edtDiem3.text.toString().toDouble()

                val tb = (d1 + d2 + d3) / 3
                val df = DecimalFormat("#.##")
                val tbFormat = df.format(tb)

                val xepLoai = when {
                    tb >= 8.0 -> "Giỏi 🎉"
                    tb >= 6.5 -> "Khá 👍"
                    tb >= 5.0 -> "Trung Bình 😐"
                    else -> "Yếu 😢"
                }

                // Hiển thị kết quả
                tvKetQua.text = "Điểm trung bình: $tbFormat\nXếp loại: $xepLoai"

            } catch (e: Exception) {
                Toast.makeText(this, "⚠️ Vui lòng nhập đủ và đúng định dạng điểm!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
