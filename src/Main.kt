fun main(){
    //Task 1
    var num1 = 5
    var num2 = 10
    val TaskOneResult: String
    if (num1 > num2) {
        TaskOneResult = "Number 1 is bigger"
    }
    else if (num2 > num1) {
        TaskOneResult = "Number 2 is bigger"
    }
    else{
        TaskOneResult = "Numbers are equal"
    }
    println("Task 1 result = "+ TaskOneResult)

    //Task 2
    //num2 / num1
    var TaskTwoResult = 0
    var temp = num2
    while (num2 > 0){
        num2 = num2 - num1
        TaskTwoResult++
    }
    num2 = temp
    println("Task 2 result = "+ TaskTwoResult)

    //Task 3
    //num1 * num2
    temp = num2
    var TaskThreeResult = 0
    while (num2 > 0){
        TaskThreeResult += num1
        num2--
    }
    num2 = temp
    println("Task 3 result = "+ TaskThreeResult)

    //Task 4
    var N = 10
    var n = 1
    var sum = 0.0
    var factorial = 1.0
    var power3 = 1.0
    var powerN: Double

    while (n <= N) {
        factorial *= n.toDouble()   // n!
        power3 *= 3.0               // 3^n

        powerN = 1.0
        var i = 1
        while (i <= n) {            // обчислюємо n^n без функцій
            powerN *= n.toDouble()
            i++
        }

        sum += (power3 * factorial) / powerN
        println("Після $n ітерації: сума = $sum")

        n++
    }
}