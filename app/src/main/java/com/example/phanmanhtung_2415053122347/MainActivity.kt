package com.example.phanmanhtung_2415053122347

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.phanmanhtung_2415053122347.databinding.ActivityMainBinding
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var binding_2347: ActivityMainBinding
    private val danhSach_2347 = mutableListOf<DonHang>()
    private var soThuTu_2347 = 0
    private var maDangChon_2347 :String? = null
    private val adapter_2347 = DonHangAdapter(danhSach_2347){ma->
        chonDon_2347(ma)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding_2347 = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding_2347.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding_2347.rvDon.layoutManager = LinearLayoutManager(this)
        binding_2347.rvDon.adapter = adapter_2347
    }
    private fun chonDon_2347(ma:String){
        val don = danhSach_2347.firstOrNull { it.maDon_2347 == ma}?: return
        maDangChon_2347 = ma
        binding_2347.txtDangChon.text =
            "Dang chon: ${don.maDon_2347} - ${don.tenKhach_2347} - ${don.soLuong_2347} ly"
        val tien = NumberFormat.getIntegerInstance(Locale.forLanguageTag("vi-VN")).format(don.soLuong_2347*10_000L)
        AlertDialog.Builder(this)
            .setTitle("Chi tiet ${don.maDon_2347}")
            .setMessage("""
                Ma don: ${don.maDon_2347}
                Ten khach: ${don.tenKhach_2347}
                So luong ban dau: ${don.soLuong_2347}
                Ten viet tat: ${don.tenVietTat_2347}
                Nhom: ${don.phanLoai_2347}
                Tien goc: ${tien}
            """.trimIndent()).setPositiveButton("Dong", null).show()
    }
}