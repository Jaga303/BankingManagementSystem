package BankingManagementSystem

class Bank {
    var balance: Int = 0

    fun deposit(amount: Int){
        if(balance >= 0){
            balance += amount
            println("Amount added successfully !")
        }
    }

    fun withdraw(amount: Int){
        if(amount >0){
            if(balance > amount){
                if(balance >= 0){
                    balance -= amount
                    println("Amount successfully withdraw !")
                }else{
                    println("Your current balance is 0.0")
                }
            }else{
                println("Your balance is less than amount !")
            }


        }else{
            println("Invalid Amount! ")
        }
    }

    fun viewBalance(pin: Int){
        println("Your current balance is: $balance")
        println("Amount viewed successfully !")
    }

    fun changePassword(pin: Int): Int{
        return pin
    }

}