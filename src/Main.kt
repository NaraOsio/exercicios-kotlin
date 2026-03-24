fun main() {

    val nome = "Nara"
    val idade = 20
    val cidade = "Cpão da Canoa"
    val maiuscula = nome.uppercase()
    println("Olá, $maiuscula. Você tem $idade e mora em $cidade")

    val preco = 200.0
    val porcentual = 0.2
    val calculo = calcularDesconto(preco, porcentual)
    val valorFinal = preco - calculo
    println("O valor final é R$ $valorFinal")

    nomeUsuario("Nara")

    val status: Status = Status.ENTREGUE
    val resultado = when (status) {
        Status.CRIADO -> "O PRODUTO FOI CRIADO"
        Status.EM_PRODUCAO -> "O PRODUTO FOI EM PRODUCAO"
        Status.ENTREGUE -> "O PRODUTO FOI ENTREGUE"
        Status.EM_ENTREGA -> "O PRODUTO ESTA EM ROTA DE ENTREGA"
        Status.CANCELADO -> "O PRODUTO FOI CANCELADO"
    }
    println(resultado)

    tabuada(10)

    val conta = ContaBancaria("Rafael")
    conta.depositar(1000.0)
    conta.sacar(500.0)
    conta.exibirSaldo()

    val moto = Moto("Yamaha", 180.0)
    val carro = Carro("Fiat", 220.0)
    moto.descrever()
    carro.descrever()

    val cartao = CartaoCredito()
    val pix = Pix()
    executarPagamento(cartao, 150.0)
    executarPagamento(pix, 75.0)

    tratarResultado(1)
    tratarResultado(-1)

    println("arara é palíndromo? ${"arara".isPalindromo()}")
    println("Maria é palíndromo? ${"Maria ".isPalindromo()}")
    println(99.90.formatarMoeda())
}

fun calcularDesconto(preco: Double, porcentual: Double): Double {
    return preco * porcentual
}

fun nomeUsuario(nome: String?) {
    println(nome ?: "Usuário anônimo")
}

enum class Status(val value: Int) {
    CRIADO(0),
    EM_PRODUCAO(1),
    EM_ENTREGA(2),
    ENTREGUE(3),
    CANCELADO(4)
}

fun tabuada(num1: Int) {
    for (i in 1..10) {
        println("$num1 x $i = ${num1 * i}")
    }
}

class ContaBancaria(var titular: String, var saldo: Double = 0.0) {

    fun depositar(valor: Double) {
        saldo += valor
    }

    fun sacar(valor: Double) {
        if (valor > saldo) {
            println("valor a sacar é maior do que o saldo no banco")
        } else {
            saldo -= valor
        }
    }

    fun exibirSaldo() {
        println("Seu saldo no banco é de ${saldo.formatarMoeda("R$")}")
    }
}

fun Double.formatarMoeda(simbolo: String): String {
    return "$simbolo $this"
}

open class Veiculo(var marca: String, var velocidadeMaxima: Double) {

    open fun descrever() {
        println("O veiculo tem a marca $marca e a velocidade maxima de $velocidadeMaxima")
    }
}

class Carro(marca: String, velocidadeMaxima: Double) :
    Veiculo(marca, velocidadeMaxima) {

    override fun descrever() {
        println("O carro tem a marca $marca e possui a velocidade maxima de $velocidadeMaxima")
    }
}

class Moto(marca: String, velocidadeMaxima: Double) :
    Veiculo(marca, velocidadeMaxima) {

    override fun descrever() {
        println("A moto tem a marca $marca e possui a velocidade maxima $velocidadeMaxima")
    }
}

interface Pagavel {
    fun pagar(valor: Double)
}

class CartaoCredito : Pagavel {
    override fun pagar(valor: Double) {
        println("Pagamento de ${valor.formatarMoeda("R$")} realizado no Cartão de Crédito")
    }
}

class Pix : Pagavel {
    override fun pagar(valor: Double) {
        println("Pagamento de ${valor.formatarMoeda("R$")} realizado via PIX")
    }
}

fun executarPagamento(pagamento: Pagavel, valor: Double) {
    pagamento.pagar(valor)
}

sealed class Resultado

data class Sucesso(val dados: String) : Resultado()
data class Erro(val mensagem: String) : Resultado()

fun buscarUsuario(id: Int): Resultado {
    return if (id > 0) {
        Sucesso("Usuário encontrado com ID $id")
    } else {
        Erro("ID inválido")
    }
}

fun tratarResultado(id: Int) {
    val resultado = buscarUsuario(id)

    when (resultado) {
        is Sucesso -> println(resultado.dados)
        is Erro -> println(resultado.mensagem)
    }
}

fun String.isPalindromo(): Boolean {
    val texto = this.lowercase()
    return texto == texto.reversed()
}

fun Double.formatarMoeda(): String {
    return "R$ %.2f".format(this)
}