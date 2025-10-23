package com.example.androidhomeworkone

class SavingsAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Error: Amount $amount exceeds the limit 500.")
            return
        }

        super.withdraw(amount)
    }

}