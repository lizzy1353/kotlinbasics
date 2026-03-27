fun main(args: Array<String>) {
   print("Enter marks:")
   val marks = readln().toInt()

   if (marks in 80..<100){
       println("Distinction")
   }
    else if (marks in 60..<80){
        println("Credit")
   }
    else if (marks in 50..59){
        println("Average")
    }
    else if (marks in 30 ..40){
        println("Fail")
    }

}

