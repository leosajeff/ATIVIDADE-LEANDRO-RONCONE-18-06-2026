class produto(val nome: String, var preco: Double,val quantidadeEstoque: Int){

fun aplicarDesconto(percentual : Double) {

    if (percentual < 0 || percentual > 100) {
        println("Erro: percentual inválido ($percentual). Informe um valor entre 0 e 100.")
    }

    else {
        preco -= preco * (percentual / 100)
        println("Desconto de $percentual% aplicado ao produto $nome.")
         }
    }
}


fun main() {
    val produto1 = produto("camisa", 70.0, quantidadeEstoque = 20 )
    val produto2 = produto("calça", 100.0 , quantidadeEstoque  = 50)
    val produto3 = produto("chinelo", 60.0 , quantidadeEstoque = 100)

        val produtos = listOf(produto1, produto2, produto3)

    for (produto in produtos) {
        println("produto: ${produto.nome} | produto: ${"%.2f".format( produto.preco)} | quantidade: ${produto.quantidadeEstoque}")}

    produto1.aplicarDesconto(15.0)   // válido
    produto2.aplicarDesconto(30.0)   // válido
    produto3.aplicarDesconto(120.0)  // inválido

}