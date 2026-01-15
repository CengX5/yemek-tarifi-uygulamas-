package com.example.yemektarafikitabi.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.Navigation
import androidx.recyclerview.widget.RecyclerView
import com.example.yemektarafikitabi.databinding.RecyclerRowBinding
import com.example.yemektarafikitabi.model.Tarif
import com.example.yemektarafikitabi.view.ListeFragmentDirections

class TarifAdapter(val tarifListesi:List<Tarif>) : RecyclerView.Adapter<TarifAdapter.tarifHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): tarifHolder {
        val recyclerRowBinding = RecyclerRowBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return tarifHolder(recyclerRowBinding)
    }

    override fun onBindViewHolder(
        holder: tarifHolder,
        position: Int
    ) {
        holder.binding.tarifViewTextView.text= tarifListesi[position].isim
        holder.itemView.setOnClickListener {
            val action = ListeFragmentDirections.actionListeFragmentToTarifFragment(bilgi = "eski",id = tarifListesi[position].id)
            Navigation.findNavController(it).navigate(action)
        }
    }

    override fun getItemCount(): Int {
        return tarifListesi.size
    }

    class tarifHolder (val binding: RecyclerRowBinding) : RecyclerView.ViewHolder(binding.root){

    }
}