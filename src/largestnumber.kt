fun main(args: Array<String>) {
//    create a script thst checks the largest number in three values
    print("Enter the first number:")
    val num1 = readln().toInt()
    print("Enter the second number:")
    val num2 = readln().toInt()
    print("Enter the third number:")
    val num3 = readln().toInt()

    if(num1 in num2..num3){
        println("num1 is the largest number")
    }
    else if(num2 in num3..num1){
        println("num2 is the median number")
    }
    else if(num3>=num1){
        println("num3 is the smaller number")
    }


}