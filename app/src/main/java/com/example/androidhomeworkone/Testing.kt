package com.example.androidhomeworkone

fun main() {
    val savings = SavingsAccount("S101", "George G.")
    val vip = VIPAccount("V202", "Mariam A.")

    savings.deposit(1000.0)
    vip.deposit(1000.0)

    savings.withdraw(501.0)
    savings.withdraw(500.0)
    savings.withdraw(450.0)

    vip.withdraw(1000.0)
    vip.withdraw(200.0)

    savings.printInfo()
    vip.printInfo()

}