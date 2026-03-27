fun main(args: Array<String>) {
    var myarr= arrayOf("Kenya","Tanzania","Uganda","Somalia","Ethiopia")
    println("I was born in ${myarr[0]}")
    var mynum=arrayOf(1,2,3,4,5)
    println(mynum)

//    range in kotlin
    println("Number range")
    for (num in 1..5){
        print(num)
    }
    println("character range:")
    for (chr in 'a'..'j'){
        print(chr)
    }


}