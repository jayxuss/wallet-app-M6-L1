package com.app.walletapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.app.walletapp.R
import com.app.walletapp.data.DollarTransaction
import com.app.walletapp.util.DateUtil

class TransactionAdapter (
    private var transactions: List<DollarTransaction>
) : RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

    class TransactionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val type: TextView = view.findViewById(R.id.textType)
        val amount: TextView = view.findViewById(R.id.textAmount)
        val date: TextView = view.findViewById(R.id.textDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction, parent, false)
        return TransactionViewHolder(view)
    }

    override fun getItemCount(): Int = transactions.size

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        val transaction = transactions[position]
        holder.type.text = transaction.type
        holder.amount.text = "USD ${transaction.amount}"
        holder.date.text = DateUtil.formatTimestamp(transaction.timestamp)
    }

    fun updateData(newTransactions: List<DollarTransaction>) {
        transactions = newTransactions
        notifyDataSetChanged()
    }
}