package com.example.phanmanhtung_2415053122347

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.phanmanhtung_2415053122347.databinding.ItemDonHangBinding

class DonHangAdapter(private val danhSach : List<DonHang>, private val onChon:(String)-> Unit):
    RecyclerView.Adapter<DonHangAdapter.DonViewHolder>() {
    class  DonViewHolder(val binding: ItemDonHangBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        DonViewHolder(ItemDonHangBinding.inflate(LayoutInflater.from(parent.context),parent,false))

    override fun onBindViewHolder(holder: DonViewHolder, position: Int) {
        val don = danhSach[position]
        with(holder.binding){
            txtThongTin.text =
                "${don.maDon_2347} - ${don.tenKhach_2347}\n" +
                        "${don.soLuong_2347} ly - ${don.soLuong_2347*10_000L}d"
            txtPhanLoai.text = "${don.tenVietTat_2347} - ${don.maDon_2347}"
            root.setOnClickListener { onChon(don.maDon_2347) }
        }
    }

    override fun getItemCount()= danhSach.size
}