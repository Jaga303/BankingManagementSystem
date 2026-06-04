package BankingManagementSystem

import java.util.Scanner

class Customer {
    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val sc = Scanner(System.`in`)
            var choice: Int
            var myPin: Int = 1234
            val bank = Bank()
            do {
                println("========================")
                println("1. Deposit")
                println("2. Withdraw")
                println("3. View balance")
                println("4. Pin Change")
                println("5. Exit")
                println("========================")
                println()
                println("Enter your choice(1-5): ")

                choice = sc.nextInt()

                when {
                    choice == 1 -> {
                        println("Deposit selected")
                        println("Enter the amount to deposit: ")
                        var amount: Int = readLine()!!.toInt()

                        bank.deposit(amount)
                    }

                    choice == 2 -> {
                        println("Withdraw selected")
                        println("Enter the amount to withdraw: ")
                        var amount: Int = readLine()!!.toInt()
                        bank.withdraw(amount)

                    }

                    choice == 3 -> {
                        println("View balance selected")
                        println("Enter your pin: ")
                        var pin: Int = readLine()!!.toInt()

                        if (pin == myPin) {
                            bank.viewBalance(pin)
                        } else {
                            println("Invalid pin !")
                        }
                    }

                    choice == 4 ->{
                        println("Pin change selected")
                        println("Enter the new pin:")
                        var newPin: Int = readLine()!!.toInt()

                        myPin = bank.changePassword(newPin)
                        println("Pin changed successfully .")
                    }
                    choice == 5 ->{
                        return
                    }
                }

            } while (choice <= 5 && choice >= 1)

        }
    }
}