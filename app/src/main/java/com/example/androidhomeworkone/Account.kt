package com.example.androidhomeworkone

open class Account(
    val accountNumber: String,
    val ownerName: String,
) {

    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount <= 0) {
            println("Error: Cannot deposit amount $amount.")
            return
        }

        balance += amount
        println("Success: Deposit amount $amount has been added. New balance - $balance.")
    }

    open fun withdraw(amount: Double) {
        if (amount <= 0) {
            println("Error: Cannot withdraw amount $amount.")
            return
        }

        if (balance < amount) {
            println("Error: Insufficient funds. Cannot withdraw amount $amount from balance $balance.")
            return
        }

        balance -= amount
        println("Success: Withdraw successful. New balance - $balance.")
    }

    fun printInfo() {
        println(
            "Account{" +
                    "accountNumber=$accountNumber," +
                    "ownerName=$ownerName," +
                    "balance=$balance" +
                    "}"
        )
    }
}