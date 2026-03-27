class person(val jina:String,val age:Int) {
    fun Introduction() {
        println("Hi My name is $jina and i am $age years old")
    }
}

fun main(args: Array<String>) {
    val myobj=person("liz",30)
    myobj.Introduction()
    val myobj2=person("maluu",40)

}