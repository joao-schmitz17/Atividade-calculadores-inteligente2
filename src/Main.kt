fun main() {
    println("Digite a operação (ex: 4 - 9):")
    val operacao = readln().trim()
    val entrada = readln()

    val partes = entrada.split("+")
    val num1 = partes[0].toInt()
    val num2 = partes[2].toInt()

    var resultado = 0

    if (entrada.contains("+")) {
        resultado = num1 + num2
    } else if (entrada.contains("-")) {
        resultado = num1 - num2
    } else if (entrada.contains("*")) {
        resultado = num1 * num2
    } else if (entrada.contains("/")) {
        if (num2 != 0) {
            resultado = num1 / num2
        } else {
            println("Erro: divisão por zero!")
            return
        }
    } else {
        println("Operador inválido!")
        return
    }

    println("Resultado: $resultado")
}