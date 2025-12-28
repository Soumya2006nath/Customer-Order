package com.example.customerorder

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent
import android.net.Uri



class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: OrderAdapter
    private val orderList = mutableListOf<OrderItem>()
    private val adminNumber = "917980707565"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPhone = findViewById<EditText>(R.id.etPhone)
        val btnAddMore = findViewById<Button>(R.id.btnAddMore)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        recyclerView = findViewById(R.id.recyclerOrders)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Start with one row
        orderList.add(OrderItem())
        adapter = OrderAdapter(orderList)
        recyclerView.adapter = adapter

        btnAddMore.setOnClickListener {
            orderList.add(OrderItem())
            adapter.notifyItemInserted(orderList.size - 1)
        }

        btnSubmit.setOnClickListener {
            val phone = etPhone.text.toString().trim()

            if (phone.isEmpty()) {
                Toast.makeText(this, "Enter phone number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val validItems = orderList.filter {
                it.description.isNotBlank() && it.quantity.isNotBlank() && it.quantity != "0"
            }

            if (validItems.isEmpty()) {
                Toast.makeText(this, "Add at least one valid item", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            sendToWhatsApp(phone, validItems)
        }

    }
    private fun sendToWhatsApp(customerPhone: String, items: List<OrderItem>) {

        val message = StringBuilder()
        message.append("📦 New Customer Order\n\n")
        message.append("📞 Customer Phone: $customerPhone\n\n")

        items.forEachIndexed { index, item ->
            message.append("${index + 1}) ${item.description}\n")
            message.append("   Qty: ${item.quantity} ${item.unit}\n\n")
        }

        openWhatsAppChat(adminNumber, message.toString())
    }


    private fun openWhatsAppChat(phone: String, message: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data =
                Uri.parse("https://wa.me/$phone?text=${Uri.encode(message)}")
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
        }
    }


}
