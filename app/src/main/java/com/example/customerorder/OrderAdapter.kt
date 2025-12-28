package com.example.customerorder

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import androidx.core.widget.doOnTextChanged


class OrderAdapter(
    private val items: MutableList<OrderItem>
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    inner class OrderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvSerial: TextView = view.findViewById(R.id.tvSerial)
        val etDescription: EditText = view.findViewById(R.id.etDescription)
        val etQuantity: EditText = view.findViewById(R.id.etQuantity)
        val spinnerUnit: Spinner = view.findViewById(R.id.spinnerUnit)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val item = items[position]

        holder.tvSerial.text = (position + 1).toString()

        // Prevent recycler bugs
        holder.etDescription.setText(item.description)
        holder.etQuantity.setText(item.quantity)

        // Spinner setup
        val units = arrayOf("pkt", "kg", "sacks")
        val adapter = ArrayAdapter(
            holder.itemView.context,
            android.R.layout.simple_spinner_item,
            units
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        holder.spinnerUnit.adapter = adapter
        holder.spinnerUnit.setSelection(units.indexOf(item.unit))

        holder.etDescription.doOnTextChanged { text, _, _, _ ->
            item.description = text.toString()
        }

        holder.etQuantity.doOnTextChanged { text, _, _, _ ->
            item.quantity = text.toString()
        }


        holder.spinnerUnit.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>, view: View?, pos: Int, id: Long
                ) {
                    item.unit = units[pos]
                }

                override fun onNothingSelected(parent: AdapterView<*>) {}
            }
    }

    override fun getItemCount(): Int = items.size
}
