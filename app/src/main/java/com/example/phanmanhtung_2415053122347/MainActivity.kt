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
        binding_2347.btnThem.setOnClickListener {
            themDon_2347()
        }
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
    private fun themDon_2347(){
        val ten = binding_2347.edtTenKhach.text.toString().chuanHoaTen_2347()
        val soLuong = binding_2347.edtSoLuong.text.toString().toIntOrNull()
        val tenHopLe = ten.length in 2..40
        val luongHopLe = soLuong in 1..9 && soLuong!=null
        binding_2347.edtSoLuong.error = if (luongHopLe) "" else "Vui long nhap so luong tu 1-9"
        binding_2347.edtTenKhach.error = if (tenHopLe) "" else "Vui long nhap ten hop le"
        if (ten.length !in 2..40|| soLuong == null || soLuong !in 1..9) return
        soThuTu_2347++
        val maDon = QuyTacDon_2347.taoMaDon_2347(soThuTu_2347)
        val tenVietTat = ten.viettatTen_2347()
        val phanLoaiNhom = QuyTacDon_2347.phanLoai_2347(soLuong)
        val don = DonHang(maDon_2347 = maDon, tenKhach_2347 = ten, soLuong_2347 = soLuong, tenVietTat_2347 = tenVietTat, phanLoai_2347 = phanLoaiNhom)
        danhSach_2347.add(don)
        adapter_2347.notifyItemInserted(danhSach_2347.lastIndex)
        binding_2347.edtTenKhach.text.clear()
        binding_2347.edtSoLuong.text.clear()
        binding_2347.edtSoLuong.error = null
        binding_2347.edtTenKhach.error = null
    }
}