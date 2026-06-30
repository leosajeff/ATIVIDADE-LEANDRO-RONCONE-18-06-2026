open class Produto(val nome: String, precoInicial: Double, var quantidadeEstoque: Int){

    private var preco: Double = precoInicial

    fun getPreco(): Double {
        return preco
    }

    fun setPreco(valor: Double) {
        if (valor >= 0) {
            preco = valor
        } else {
            println("Erro: o preço não pode ser negativo.")
        }
    }

    fun aplicarDesconto(percentual: Double) {

        if (percentual !in 0.0..100.0) {
            println("Erro: percentual inválido ($percentual). Informe um valor entre 0 e 100.")
        } else {
            val novoPreco = preco - (preco * percentual / 100)

            setPreco(novoPreco)

            println("Desconto de $percentual% aplicado ao produto $nome.")
        }
    }
}

class ProdutoPerecivel(nome: String,precoInicial: Double,quantidadeEstoque: Int, val dataValidade: String)
    :Produto(nome, precoInicial, quantidadeEstoque){

    fun estaVencido(dataHoje: String): Boolean {
        return dataValidade < dataHoje
        }
    }

abstract class FuncionarioBase(val nome: String, val salarioBase: Double){
    abstract fun calcularSalario(): Double
}
class Vendedor(nome: String, salarioBase: Double, var totalVendas: Double)
    :FuncionarioBase(nome, salarioBase){

    override fun calcularSalario(): Double {
        return salarioBase + (totalVendas * 0.05)
    }
}
class Gerente(nome: String, salarioBase: Double, val bonusFixo: Double)
    :FuncionarioBase(nome, salarioBase){

    override fun calcularSalario(): Double {
        return salarioBase + bonusFixo
    }
}

fun finalizarVenda(carrinho: List<Produto>, vendedor: Vendedor) {

    println("\n=== Finalizando Venda ===")

    val dataHoje = "20/06/26"
    var totalVendas = 0.0

    for (produto in carrinho) {
        if (produto is ProdutoPerecivel) {
            if (produto.estaVencido(dataHoje)) {
                println("AVISO: ${produto.nome} está vencido! " + "(validade: ${produto.dataValidade})")
            }
        }
        println("${produto.nome} - R$ ${"%.2f".format(produto.getPreco())}")

        totalVendas += produto.getPreco()
        if (produto.quantidadeEstoque > 0) {
            produto.quantidadeEstoque--
        }
    }
    vendedor.totalVendas += totalVendas

    println("\nTotall da venda: R$ ${"%.2f".format(totalVendas)}")

    println("Salário atualizado do vendedor ${vendedor.nome}: R$ ${"%.2f".format(vendedor.calcularSalario())}")






    vendedor.totalVendas += totalVendas

    println("\nTotal de vendas: R$ ${"%.2f".format(totalVendas)}")

    println("salário atualizado do vendedor ${vendedor.nome}: R$ ${"%.2f".format(vendedor.calcularSalario())}")
}


        fun main(){
        val produto1 = Produto("camisa", 70.0, 20)
        val produto2 = Produto("calça", 100.0, 50)
        val produto3 = Produto("chinelo", 60.0, 100)

        val produtos = listOf(produto1, produto2, produto3)

        println("=== Produtos antes do desconto ===")
        for (produto in produtos) {
            println(
                "Produto: ${produto.nome} | Preço: ${
                    "%.2f".format(produto.getPreco())
                } | Quantidade: ${produto.quantidadeEstoque}"
            )
        }

        produto1.aplicarDesconto(15.0)
        produto2.aplicarDesconto(30.0)
        produto3.aplicarDesconto(120.0)

        println("\n=== Produtos após desconto ===")
        for (produto in produtos) {
            println(
                "Produto: ${produto.nome} | Preço: ${
                    "%.2f".format(produto.getPreco())
                } | Quantidade: ${produto.quantidadeEstoque}"
            )
        }

        produto1.setPreco(-50.0)

        println("\n=== Produtos Perecíveis ===")

        val queijo = ProdutoPerecivel("queijo", 8.50, 30, "20/06/26")

        val iogurte = ProdutoPerecivel("iogurte", 5.99, 15, "15/07/26")

        val dataHoje = "20/06/26"
        println("${queijo.nome} - validade: ${queijo.dataValidade} - vencido? ${queijo.estaVencido(dataHoje)}")

        println("${iogurte.nome} - validade: ${iogurte.dataValidade} - vencido? ${iogurte.estaVencido(dataHoje)}")


        println("\n=== Funcionários ===")

        val vendedor1 = Vendedor(nome = "leandro", salarioBase = 1500.0, totalVendas = 10000.0)

        val vendedor2 = Vendedor(nome = "michael", salarioBase = 2200.0, totalVendas = 8000.0)

        val gerente1 = Gerente(nome = "jackson", salarioBase = 5000.0, bonusFixo = 1500.0)

        val colaborador: List<FuncionarioBase> = listOf(vendedor1, vendedor2, gerente1)

        for (colaborador in colaborador) {
            println("Funcionários: ${colaborador.nome} | Salário: ${"%.2f".format(colaborador.calcularSalario())}")
        }

        println("\n=== Folha de Pagamento ===")

        val funcionario1 = Vendedor(nome = "Prince", salarioBase = 2500.0, totalVendas = 15000.0)

        val funcionario2 = Gerente(nome = "james brown", salarioBase = 5000.0, bonusFixo = 1000.0)

        val funcionario3 = Vendedor(nome = "robson", salarioBase = 2400.0, totalVendas = 10000.0)

        val funcionario: List<FuncionarioBase> = listOf(funcionario1, funcionario2, funcionario3)
        var totalFolha = 0.0

        for (funcionario in funcionario) {
            val salarioFinal = funcionario.calcularSalario()

            val cargo = when (funcionario) {
                is Vendedor -> "Vendedor"
                is Gerente -> "Gerente"
                else -> "Funcionário"
            }
            println("${funcionario.nome} ($cargo) -> R$ ${"%.2f".format(salarioFinal)}")
            totalFolha += salarioFinal
        }
        println("\nTotal da folha: R$ ${"%.2f".format(totalFolha)}")

        println("\n=== Mini Sistema de Venda ====")
            val arroz = Produto("Arroz",25.0, 30,)
            val feijao = Produto("feijão", 12.0, 40)
            val leite = Produto("leite", 8.50, 20)

        val carrinho: List<Produto> = listOf(arroz, feijao, leite)

        val vendedorVenda = Vendedor(nome = "Fernanda", salarioBase = 2500.0, totalVendas = 0.0)
            finalizarVenda(carrinho, vendedorVenda)

        println("\n=== Estoque após a Venda ===")

        for (produto in carrinho) {
            println("${produto.nome} -> estoque: ${produto.quantidadeEstoque}")
        }
    }




