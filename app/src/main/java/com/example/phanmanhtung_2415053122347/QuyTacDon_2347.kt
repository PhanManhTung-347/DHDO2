package com.example.phanmanhtung_2415053122347

object QuyTacDon_2347 {
    fun taoMaDon_2347(soThuTu: Int):String = "D$soThuTu"
    fun phanLoai_2347(soLuong: Int) = when(soLuong) {
        in 1..3 -> "Don nho"
        in 4..6 -> "Don vua"
        in 7..9 -> "Don lon"
        else -> "Khong hop le"
    }
}