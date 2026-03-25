fun main() {


    var firstname = "John"
    var lastname = "Wekesa"
    var language = "Kotlin"


    println(firstname[0])
    println(lastname.uppercase())
    println(firstname.lowercase())

    //String Concatenation - Joining strings
    println(firstname +lastname)
    println(firstname + " " + lastname)


    // String Interpolation
    println("My fullname is" + firstname + " " + lastname + " " +"I'm learning Kotlin")
    println("My fullname is $firstname $lastname. I'm learning $language")


}