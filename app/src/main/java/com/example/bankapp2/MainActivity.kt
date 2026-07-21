
package com.example.bankapp2

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var amount: EditText
    private lateinit var deposit: Button
    private lateinit var withdraw: Button
    private lateinit var balance: Button

    private lateinit var reset: Button

    private lateinit var title: TextView
    private lateinit var listView: ListView

    private var currentBalance = 1000

    private val history = ArrayList<String>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        title = findViewById(R.id.tvTitle)
        amount = findViewById(R.id.etAmount)
        deposit = findViewById(R.id.btnDeposit)
        withdraw = findViewById(R.id.btnWithdraw)
        balance = findViewById(R.id.btnBalance)
        listView = findViewById(R.id.listView)
        reset = findViewById(R.id.btnReset)

        adapter = ArrayAdapter(this,
            android.R.layout.simple_list_item_1,
            history)

        listView.adapter = adapter

        deposit.setOnClickListener {

            val money = amount.text.toString().toIntOrNull()
            title.text = "Last Action : Deposit"

            if (money != null) {
                currentBalance += money
                history.add("Deposited ₹$money")
                adapter.notifyDataSetChanged()
                amount.text.clear()
            }
        }

        withdraw.setOnClickListener {

            val money = amount.text.toString().toIntOrNull()
            title.text = "Last Action : Withdraw"

            if (money != null) {

                if (money <= currentBalance) {

                    currentBalance -= money
                    history.add("Withdraw ₹$money")
                } else {
                    history.add("Insufficient Balance")
                }

                adapter.notifyDataSetChanged()
                amount.text.clear()
            }
        }

        balance.setOnClickListener {


            history.add("Current Balance : ₹$currentBalance")
            title.text = "Balance Checked"
            adapter.notifyDataSetChanged()
        }
        reset.setOnClickListener {

            currentBalance = 1000
            history.clear()
            history.add("Account Reset")
            history.add("Current Balance : ₹$currentBalance")
            adapter.notifyDataSetChanged()

        }
    }
}