
package com.example.listaexercicio2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.listaexercicio2.ui.theme.ListaExercicio2Theme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // Executa todos os exercícios
        executarTodosExercicios()

        setContent {
            ListaExercicio2Theme { }
        }
    }
}


// ==========================================
// EXERCÍCIO 12 - BATATA QUENTE
// ==========================================

fun exercicio12() {

    for (numero in 1..100) {

        if (numero % 3 == 0 && numero % 5 == 0) {
            println("BatataQuente")
        } else if (numero % 3 == 0) {
            println("Batata")
        } else if (numero % 5 == 0) {
            println("Quente")
        } else {
            println(numero)
        }
    }
}


// ==========================================
// EXERCÍCIO 13 - CRIAR UMA LISTA COM NÚMEROS ÍMPARES
// ==========================================

fun exercicio13() {

    val numeros = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9)

    val impares = numeros.filter { it % 2 != 0 }

    println("Números ímpares: $impares")
}


// ==========================================
// EXERCÍCIO 14 - CALCULAR O TOTAL DA COMPRA
// ==========================================

fun exercicio14() {

    val precos = listOf(10.0, 25.0, 15.0, 30.0)

    val total = precos.sum()

    println("Total da compra: R$ $total")
}


// ==========================================
// EXERCÍCIO 15 - MÉDIA DOS MAIORES DE IDADE
// ==========================================

fun exercicio15() {

    val idades = listOf(15, 20, 25, 17, 30, 16, 40)

    val maioresDeIdade = idades.filter { it >= 18 }

    if (maioresDeIdade.isNotEmpty()) {

        val media = maioresDeIdade.average()

        println("Média das idades dos maiores de idade: $media")

    } else {

        println("Não existem maiores de idade na lista.")
    }
}


// ==========================================
// EXERCÍCIO 16 - CALCULAR O FATORIAL
// ==========================================

fun exercicio16() {

    val numero = 5

    var fatorial = 1L

    if (numero < 0) {

        println("Não existe fatorial de número negativo.")

    } else {

        for (i in 1..numero) {
            fatorial *= i
        }

        println("O fatorial de $numero é: $fatorial")
    }
}


// ==========================================
// EXERCÍCIO 17 - CRIAR UM OBJETO PESSOA
// ==========================================

class Pessoa(
    val nome: String,
    val idade: Int,
    val cidade: String
) {

    fun exibirDados() {
        println("$nome tem $idade anos e mora em $cidade.")
    }
}

fun exercicio17() {

    val pessoa = Pessoa(
        nome = "Maria",
        idade = 25,
        cidade = "São Paulo"
    )

    pessoa.exibirDados()
}


// ==========================================
// EXERCÍCIO 18 - ENCONTRAR O PRODUTO MAIS CARO
// ==========================================

data class Produto(
    val nome: String,
    val preco: Double
)

fun exercicio18() {

    val produtos = arrayOf(
        Produto("Arroz", 25.0),
        Produto("Feijão", 10.0),
        Produto("Carne", 45.0),
        Produto("Leite", 7.0)
    )

    val produtoMaisCaro = produtos.maxByOrNull { it.preco }

    if (produtoMaisCaro != null) {
        println("Produto mais caro: ${produtoMaisCaro.nome}")
        println("Preço: R$ ${produtoMaisCaro.preco}")
    }
}


// ==========================================
// EXERCÍCIO 19 - CLASSE CONTA BANCÁRIA
// ==========================================

class ContaBancaria(
    val nomeTitular: String,
    private var saldo: Double = 0.0
) {

    fun depositar(valor: Double) {

        if (valor > 0) {
            saldo += valor
            println("Depósito realizado com sucesso!")
        } else {
            println("Valor de depósito inválido.")
        }
    }

    fun sacar(valor: Double) {

        if (valor <= 0) {
            println("Valor de saque inválido.")

        } else if (valor <= saldo) {
            saldo -= valor
            println("Saque realizado com sucesso!")

        } else {
            println("Saldo insuficiente.")
        }
    }

    fun consultarSaldo(): Double {
        return saldo
    }
}

fun exercicio19() {

    val conta = ContaBancaria(
        nomeTitular = "Maria",
        saldo = 1000.0
    )

    println("Titular: ${conta.nomeTitular}")
    println("Saldo inicial: R$ ${conta.consultarSaldo()}")

    conta.depositar(500.0)

    conta.sacar(200.0)

    println("Saldo atual: R$ ${conta.consultarSaldo()}")
}


// ==========================================
// EXERCÍCIO 20 - FUNCIONÁRIO E GERENTE
// ==========================================

open class Funcionario(
    val nome: String,
    val salario: Double
) {

    open fun retornarSalario(): Double {
        return salario
    }
}

class Gerente(
    nome: String,
    salario: Double
) : Funcionario(nome, salario) {

    override fun retornarSalario(): Double {
        return salario * 1.20
    }
}

fun exercicio20() {

    val funcionario = Funcionario(
        nome = "João",
        salario = 3000.0
    )

    val gerente = Gerente(
        nome = "Maria",
        salario = 5000.0
    )

    println("Funcionário: ${funcionario.nome}")
    println("Salário: R$ ${funcionario.retornarSalario()}")

    println("Gerente: ${gerente.nome}")
    println("Salário com comissão: R$ ${gerente.retornarSalario()}")
}


// ==========================================
// EXECUTAR TODOS OS EXERCÍCIOS
// ==========================================

fun executarTodosExercicios() {

    println("========== EXERCÍCIO 12 ==========")
    exercicio12()

    println("\n========== EXERCÍCIO 13 ==========")
    exercicio13()

    println("\n========== EXERCÍCIO 14 ==========")
    exercicio14()

    println("\n========== EXERCÍCIO 15 ==========")
    exercicio15()

    println("\n========== EXERCÍCIO 16 ==========")
    exercicio16()

    println("\n========== EXERCÍCIO 17 ==========")
    exercicio17()

    println("\n========== EXERCÍCIO 18 ==========")
    exercicio18()

    println("\n========== EXERCÍCIO 19 ==========")
    exercicio19()

    println("\n========== EXERCÍCIO 20 ==========")
    exercicio20()
}