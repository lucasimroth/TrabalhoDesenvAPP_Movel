package cs.up.edu.br

import cs.up.edu.br.models.*
import cs.up.edu.br.logic.EstiloDeRolagem
import cs.up.edu.br.logic.GeradorDeAtributos

import kotlin.random.Random

fun main() {
    println("======================================================")
    println("    CRIADOR DE PERSONAGENS - OLD DRAGON 2E")
    println("======================================================\n")

    // --- Criando e exibindo a Maga Elfa ---
    criarEExibirMagaElfa()
}

/**
 * Função para criar e exibir uma Maga Elfa de exemplo.
 */
fun criarEExibirMagaElfa() {
    println(">>> Criando uma Maga Elfa (Rolagem Clássica)...")

    // Item que a Maga vai usar
    val cajado = Arma(nome = "Cajado", carga = 1, dano = "1d4")

    // Lógica de Criação
    val valoresRolados = GeradorDeAtributos.gerarValores(EstiloDeRolagem.CLASSICO)
    val atributos = Atributos(
        forca = valoresRolados[5],
        destreza = valoresRolados[1],
        constituicao = valoresRolados[2],
        inteligencia = valoresRolados[0], // Inteligência é o mais importante para Mago
        sabedoria = valoresRolados[3],
        carisma = valoresRolados[4]
    )

    val maga = Personagem(
        nome = "Lyra Silvestre",
        raca = Elfo(),
        classe = Mago(),
        atributos = atributos,
        alinhamento = "Neutralidade"
    )

    // Adiciona equipamento ao inventário
    maga.inventario.add(cajado)

    exibirFichaCompleta(maga)
}

/**
 * Função reutilizável para exibir a ficha completa de qualquer personagem.
 */
fun exibirFichaCompleta(personagem: Personagem) {
    val raca = personagem.raca
    val classe = personagem.classe
    val atributos = personagem.atributos
    val nivel = personagem.nivel

    // Renda Inicial (página 56)
    val rendaInicial = (Random.nextInt(1, 7) + Random.nextInt(1, 7) + Random.nextInt(1, 7)) * 10

    println("\n----------- FICHA DE PERSONAGEM -----------")
    println("Nome: ${personagem.nome} | Raça: ${raca.nome} | Classe: ${classe.nome} | Nível: $nivel | Alinhamento: ${personagem.alinhamento}")
    println("----------------- Atributos -----------------")
    println("FOR: ${atributos.forca} (Mod: ${atributos.modificadorForca}) | DES: ${atributos.destreza} (Mod: ${atributos.modificadorDestreza}) | CON: ${atributos.constituicao} (Mod: ${atributos.modificadorConstituicao})")
    println("INT: ${atributos.inteligencia} (Mod: ${atributos.modificadorInteligencia}) | SAB: ${atributos.sabedoria} (Mod: ${atributos.modificadorSabedoria}) | CAR: ${atributos.carisma} (Mod: ${atributos.modificadorCarisma})")
    println("----------------- Combate -----------------")
    println("Pontos de Vida (PV): ${personagem.pontosDeVida}")
    println("Classe de Armadura (CA): ${personagem.classeDeArmadura}")
    println("Base de Ataque Corpo a Corpo (BAC): ${personagem.baseDeAtaqueCorpoACorpo}")
    println("Base de Ataque à Distância (BAD): ${personagem.baseDeAtaqueADistancia}")
    println("----------------- Jogadas de Proteção -----------------")
    println("Base: ${personagem.jogadaDeProtecaoBase} | JPD (c/ DES): ${personagem.jogadaDeProtecaoDestreza} | JPC (c/ CON): ${personagem.jogadaDeProtecaoConstituicao} | JPS (c/ SAB): ${personagem.jogadaDeProtecaoSabedoria}")
    println("---------------- Habilidades & Outros ----------------")
    println("Movimento: ${raca.movimentoBase}m | Infravisão: ${raca.infravisao}m")
    println("\n>> Habilidades Raciais (${raca.nome}):")
    raca.obterHabilidadesRaciais().forEach { println(" - $it") }
    println("\n>> Habilidades de Classe (${classe.nome} - Nv. $nivel):")
    classe.obterHabilidadeDeClasse(nivel).forEach { println(" - $it") }
    println("\n----------------- Inventário & Dinheiro -----------------")
    println("Dinheiro Inicial: $rendaInicial PO")
    personagem.inventario.forEach {
        println(" - ${it.nome} (Carga: ${it.carga})")
    }
    println("-------------------------------------------")
}