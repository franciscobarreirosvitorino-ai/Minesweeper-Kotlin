import java.io.File
// Funcões obrigatorias
fun criaMenu():String {
    val menuPrimeiro = ("\nBem vindo ao Campo DEISIado\n")
    val menuSegundo = ("\n1 - Novo Jogo\n2 - Ler Jogo\n0 - Sair\n")
    val menuTerceiro = menuPrimeiro + menuSegundo
    return menuTerceiro
} // cria o Menu do jogo
fun validaNome(nome:String,tamanhoMinimo:Int=3):Boolean {
    // Contar espaços e achar o primeiro espaço
    var primeiroEspaco = -1
    var espacoCount = 0
    var contador = 0
    while (contador < nome.length) {
        if (nome[contador] == ' ') {
            espacoCount++
            if (primeiroEspaco == -1) {
                primeiroEspaco = contador
            }
        }
        contador++
    }
    // Validar se há exatamente 1 espaço e ambas palavras têm ≥ 3 letras
    if (espacoCount != 1) {
        return false
    } else {
        val tamanhoPrimeira = primeiroEspaco
        val tamanhoSegunda = nome.length - tamanhoPrimeira - 1 // ao tamanho do nome tiramos a primeira palavra e um espaço

        if (tamanhoPrimeira < 3 || tamanhoSegunda < 3) {
            return false
        } else if (nome[0] in 'a'..'z' || nome[tamanhoPrimeira + 1] in 'a'..'z') { // se a primeira letra das duas palavras estiver dento de 'a' e 'z'
            return false
        }
        else return true
    }
} // valida se o nome é valido(3 letras 2 nomes e espaço no meio)
fun validaNumeroDeMinas(linhas:Int,colunas:Int,numMinas:Int):Boolean {
    if(numMinas <= 0 || linhas < 0 || colunas < 0) {
        return false
    }
    val espacos = (linhas * colunas) - 2
    if (numMinas > espacos) {
        return false
    }
    return true
}// valida se o numero de minas introduzido é valido
fun calculaNumeroDeMinas(linhas:Int,colunas:Int):Int {
    val espacos: Int = ((linhas * colunas) - 2)
    var numMinas = 0
    when (espacos) {
        0 -> numMinas = 0
        1 -> numMinas = 1
        in 2..5 -> numMinas = 2
        in 6..10 -> numMinas = 3
        in 11..20 -> numMinas = 6
        in 21..50 -> numMinas = 10
        else -> numMinas = 15
    }
    return numMinas
} // calcula numero de minas para os espaços existentes cajo seja por omissão
fun criaLegenda(colunas:Int):String {
    var letra = 'A'
    var legenda = ""
    var contador = 1
    while (contador <= colunas) {
        if (contador > 1) {
            legenda += "  "
        }
        legenda += "$letra"
        if (contador != colunas){
            legenda += " "
        }
        letra++
        contador++
    }
    return legenda
} // cria a legenda para o terreno
fun criaTerreno(geraMatrizTerreno:Array<Array<Pair<String,Boolean>>>,mostraLegenda:Boolean=true,mostraTudo:Boolean=false):String{
    var terreno : String = ""
    val nTotalLinhas = geraMatrizTerreno.size
    val nColunas = geraMatrizTerreno[0].size
    if(mostraLegenda){
        terreno = "    " + criaLegenda(nColunas) + "    " + "\n" //colunas
    }
    var posLinha = 1

    while(posLinha <= nTotalLinhas){//linhas
        terreno += imprimeLinha(geraMatrizTerreno,posLinha,mostraLegenda,mostraTudo)
        posLinha++
        if(posLinha <= nTotalLinhas) {
            if(mostraLegenda){
                terreno += "   "
            }
            terreno += "\n"
            terreno += imprimeSeparador(geraMatrizTerreno, posLinha, mostraLegenda)
        }
        if(mostraLegenda){
            terreno += "   "
        }
        if(posLinha <= nTotalLinhas || mostraLegenda) {
            terreno += "\n"
        }
    }
    return terreno
} // cria o terreno todo
fun obtemCoordenadas(coordenadas:String?):Pair<Int,Int>?{
    if (coordenadas?.length != 2) {
        return null
    }
    val posPrimeiro = coordenadas[0]
    if (posPrimeiro !in ('1'..'9')) {
        return null
    }
    var posSegundo = coordenadas[1]
    if (posSegundo.lowercaseChar() !in ('a'..'z')){
        return null
    }
    posSegundo = posSegundo.lowercaseChar()
    val primeiro : Int = (posPrimeiro.code - 49) // 49 é o caracter 1 na tabela ascii
    val segundo : Int = (posSegundo.code - 97) // 97 é o caracter a minusculo na tabela ascii
    return Pair(primeiro,segundo)
} // obtem as coordenadas
fun validaCoordenadasDentroTerreno(coordenadas:Pair<Int,Int>,numLinhas:Int,numColunas:Int):Boolean{
    val linha = coordenadas.first
    val coluna = coordenadas.second
    if (linha in 0..< numLinhas && coluna in 0..< numColunas){
        return true
    }
    return false
}//valida se o movimento esta dentro do terreno
fun validaMovimentoJogador(origem:Pair<Int,Int>,destino:Pair<Int,Int>):Boolean {
    var valido = true
    val linhaOrigem = origem.first
    val colunaOrigem = origem.second
    val linhaDestino = destino.first
    val colunaDestino = destino.second
    if (linhaOrigem < linhaDestino && linhaDestino - linhaOrigem > 2){ valido = false }
    if (linhaDestino < linhaOrigem && linhaOrigem - linhaDestino > 2){ valido = false }
    if (colunaOrigem < colunaDestino && colunaDestino - colunaOrigem > 2){ valido = false }
    if (colunaDestino < colunaOrigem && colunaOrigem - colunaDestino > 2){ valido = false }
    if (linhaOrigem == linhaDestino && colunaOrigem == colunaDestino){ valido = false } // se mover para a mesma posição
    return valido
} //valida se o movimento é valido
fun quadradoAVoltaDoPonto(linha:Int,coluna:Int,numLinhas:Int,numColunas:Int):Pair<Pair<Int,Int>,Pair<Int,Int>> {
    var posicaoSuperior = Pair(linha - 1,coluna - 1)
    var posicaoInferior = Pair(linha + 1,coluna + 1)
    if (posicaoSuperior.first < 0) {posicaoSuperior = Pair(0,posicaoSuperior.second)}
    if (posicaoSuperior.second < 0) {posicaoSuperior = Pair(posicaoSuperior.first,0)}
    if (posicaoInferior.first > numLinhas - 1) {posicaoInferior = Pair(numLinhas - 1,posicaoInferior.second)}
    if (posicaoInferior.second > numColunas - 1) {posicaoInferior = Pair(posicaoInferior.first,numColunas - 1)}
    return Pair(Pair(posicaoSuperior.first,posicaoSuperior.second),Pair(posicaoInferior.first,posicaoInferior.second))
} // percorre uma quadrado
fun contaMinasPerto(tabuleiro:Array<Array<Pair<String,Boolean>>>,linha:Int,coluna:Int):Int{
    var numMinasPerto = 0
    val numLinhas = tabuleiro.size //tamanho do primeiro Array que são as linhas
    val numColunas = tabuleiro[0].size //tamanho do segundo Array que são as colunas
    val quadrado = quadradoAVoltaDoPonto(linha,coluna,numLinhas,numColunas)
    for (posLinha in quadrado.first.first ..quadrado.second.first) {
        for (posColuna in quadrado.first.second..quadrado.second.second) {
            if (!(posLinha == linha && posColuna == coluna)) {
                if (tabuleiro[posLinha][posColuna].first == "*") { // conta minas no quadrado 3x3
                    numMinasPerto++
                }
            }
        }
    }
    return numMinasPerto
}// conta o numero de minas perto
fun geraMatrizTerreno(numLinhas:Int,numColunas:Int,numMinas:Int):Array<Array<Pair<String,Boolean>>>{
    val terreno = Array(numLinhas){Array(numColunas) {" " to false}}
    var minas = numMinas
    while (minas > 0){
        for (linha in 0..< numLinhas) {
            for (coluna in 0..< numColunas) {
                if (linha == 0 && coluna == 0  ) {
                    terreno[linha][coluna] = Pair("J",true)
                }
                else if (linha == numLinhas - 1 && coluna == numColunas -1 ) {
                    terreno[linha][coluna] = Pair("f",true)
                }
                else if (minas > 0 && terreno[linha][coluna].first == " "){
                    val colocaMina:Int = (0..5).random()
                    if (colocaMina == 1){
                        terreno[linha][coluna] = Pair("*",false)
                        minas -= 1
                    }
                }
            }
        }
    }
    return terreno
} // gera o terreno
fun preencheNumMinasNoTerreno(geraMatrizTerreno:Array<Array<Pair<String,Boolean>>>){
    val numColunas = geraMatrizTerreno[0].size
    val numLinhas = geraMatrizTerreno.size
    for (posLinha in 0..< numLinhas) {
        for (posColuna in 0..< numColunas) {
            if (geraMatrizTerreno[posLinha][posColuna].first == " ") {
                val nMinas = contaMinasPerto(geraMatrizTerreno,posLinha,posColuna)
                // alterar o Pair da celula mantendo o valor da segunda posição (BOOLEAN) e mudando a primeira para o numero de minas perto
                if (nMinas > 0) {
                    geraMatrizTerreno[posLinha][posColuna] = Pair(nMinas.toString(),false)
                }
            }
        }
    }
} // mete os numeros de minas a volta
fun revelaMatriz(geraMatrizTerreno:Array<Array<Pair<String,Boolean>>>,linha:Int,coluna:Int) {
    val numColunas = geraMatrizTerreno[0].size
    val numLinhas = geraMatrizTerreno.size
    val quadrado = quadradoAVoltaDoPonto(linha,coluna,numLinhas,numColunas)
    for (posLinha in quadrado.first.first..quadrado.second.first) {
        for (posColuna in quadrado.first.second..quadrado.second.second) {
            val valorCelula = geraMatrizTerreno[posLinha][posColuna].first
            if (valorCelula in "1".."9"){
                geraMatrizTerreno[posLinha][posColuna] = Pair(valorCelula,true)
            }
        }
    }
    if (geraMatrizTerreno[0][0].first != "J"){
        geraMatrizTerreno[0][0] = Pair(" ",false) // por causa do erro de ter numero na primeira casa quando o "J" muda de posição
    }
} //revela no mostra tudo
fun celulaTemNumeroMinasVisivel(geraMatrizTerreno:Array<Array<Pair<String,Boolean>>>,linha:Int,coluna:Int):Boolean{
    val celula = geraMatrizTerreno[linha][coluna].first
    if (celula in "0".."9"){
        return geraMatrizTerreno[linha][coluna].second
    }
    return false
} //vê se saltamos para numero
fun escondeMatriz(geraMatrizTerreno:Array<Array<Pair<String,Boolean>>>){
    val numColunas = geraMatrizTerreno[0].size
    val numLinhas = geraMatrizTerreno.size
    for (posLinha in 0..< numLinhas) {
        for (posColuna in 0..< numColunas) {
            if (geraMatrizTerreno[posLinha][posColuna].first != "J" && geraMatrizTerreno[posLinha][posColuna].first != "f"){
                geraMatrizTerreno[posLinha][posColuna] = Pair(geraMatrizTerreno[posLinha][posColuna].first,false)
            }
        }
    }
} // esconde tudo quando salta para numero
fun lerFicheiroJogo(nomeFicheiro:String,numLinhas:Int,numColunas:Int):Array<Array<Pair<String,Boolean>>>{
        val ficheiro = java.io.File(nomeFicheiro).readLines()
        val terreno = Array(numLinhas) {
            Array(numColunas) { Pair(" ", false) }
        }
        for (linha in 0..< numLinhas) {
            val partes = ficheiro[linha].split(",")
            for (coluna in 0..< partes.size) {
                terreno[linha][coluna] =
                    when (partes[coluna]) {
                        "J" -> Pair("J", true)
                        "f" -> Pair("f", true)
                        "*" -> Pair("*", false)
                        else -> Pair(" ", false)
                    }
            }
        }
        return terreno
    } // le o ficheiro
fun validaTerreno(terreno: Array<Array<Pair<String, Boolean>>>):Boolean{
    val numLinhas = terreno.size
    val numColunas = terreno[0].size
    var contaJ = 0
    var contaF = 0
    for (posLinha in 0..< numLinhas) {
        for (posColuna in 0..<numColunas) {
            if (terreno[posLinha][posColuna].first == "J") {
                contaJ += 1
            }
            if (terreno[posLinha][posColuna].first == "f") {
                contaF += 1
            }
        }
    }
    if(contaJ != 1 || contaF != 1 || terreno[0][0].first != "J" || terreno[numLinhas - 1][numColunas - 1].first != "f") {
        return false
    }
    return true
} // valida o terreno do ficheiro
// Funcões auxiliares
fun pedeNome():String {
    var nome : String = ""
    var valido: Boolean = false
    while (!valido) {
        print("Introduz o nome do jogador\n")
        nome = readln().toString()
        valido = validaNome(nome) // se for true volta para o while
        if (!valido) {
            print(respostaInvalida())
        }
    }
    return nome
}// pede a nome
fun pedeLegenda():Boolean {
    var quero: String = ""// Identifica se é (s/n)
    while (true) {
        print("Mostrar legenda (s/n)?\n")
        quero = readln()
        if (quero == "s") {
            return true
        } else if (quero == "n") {
            return false
        } else {
            print(respostaInvalida())
        }
    }
}// pede se quer legenda (true ou false)
fun pedeLinhas():Int {
    var validar = false
    var linhas : Int = 0
    while (!validar){
        print("Quantas linhas?\n")
        linhas = readln().toIntOrNull() ?: -1
        if (linhas !in 1 .. 9){
            print(respostaInvalida())
        }
        else {
            validar = true
        }
    }
    return linhas
}// pede as linhas (dentro de 9)
fun pedeColunas():Int {
    var validar = false
    var colunas : Int = 0
    while (!validar){
        print("Quantas colunas?\n")
        colunas = readln().toIntOrNull() ?: -1
        if (colunas in 3..26) {
            validar = true
        }
        else {
            print(respostaInvalida())
        }
    }
    return colunas
}// pede as colunas (3 ou 26)
fun pedeMinas(linhas:Int,colunas: Int): Int {
    var validar = false
    var resposta = ""
    var minas = 0
    while (!validar) {
        print("Quantas minas (ou enter para o valor por omissao)?\n")
        resposta = readlnOrNull() ?: ""
        minas = resposta.toIntOrNull() ?: -1
        if (resposta == "") {
            minas = calculaNumeroDeMinas(linhas,colunas)
            validar = true
        }
        if (validaNumeroDeMinas(linhas, colunas, minas)) {
            validar = true
        } else {
            print(respostaInvalida()) // se o numero não for compativel com o numero de linhas/colunas
        }
    }
    return minas
} // pede as minas e valida se cabem ou não no terreno
fun imprimeLinha(geraMatrizTerreno:Array<Array<Pair<String,Boolean>>>,nLinha:Int,mostraLegenda:Boolean,mostraTudo:Boolean):String {
    var linha : String = ""
    val nCol = geraMatrizTerreno[0].size
    if (mostraLegenda) {
        linha = " $nLinha "
    }
    var peca = ""
    var posColuna = 0
    while (posColuna < nCol) {
        if(geraMatrizTerreno[nLinha - 1][posColuna].second || mostraTudo) {
            peca = geraMatrizTerreno[nLinha - 1][posColuna].first
        }
        else
        {
            peca = " "
        }
        linha = linha + " $peca "
        posColuna++
        if (posColuna < nCol) {
            linha = linha + "|"
        }
    }
    return linha
}// imprime a linha
fun imprimeSeparador(geraMatrizTerreno:Array<Array<Pair<String,Boolean>>>,nLinha:Int,mostraLegenda:Boolean):String {
    var linha : String = ""
    val nCol = geraMatrizTerreno[0].size

    if (mostraLegenda) {
        linha = "   "
    }
    var posColuna = 0
    while (posColuna < nCol) {
        linha = linha + "---"
        posColuna++
        if (posColuna < nCol) {
            linha = linha + "+"
        }

    }
    return linha
} // imprime o ---+
fun respostaInvalida(): String{
    val invalido = ("Resposta invalida.\n")
    return invalido
} // escreve apenas
fun obtemPosicaoJogador(geraMatrizTerreno:Array<Array<Pair<String,Boolean>>>): Pair<Int,Int>{
    val numColunas = geraMatrizTerreno[0].size
    val numLinhas = geraMatrizTerreno.size
    var posJogador = Pair<Int,Int>(0,0)
    for (posLinha in 0..< numLinhas) {
        for (posColuna in 0..< numColunas) {
            if (geraMatrizTerreno[posLinha][posColuna].first == "J") {
                posJogador = Pair(posLinha,posColuna)
            }
        }
    }
    return posJogador;
} // posição atual
fun pedeCelula():String {
    var coordenadas : String? = ""
    println("Introduz a celula destino (ex: 2D)")
    coordenadas = readln()
    return coordenadas
}
fun decifraCelula(coordenadas: String):Pair<Int,Int> {
    var celula:Pair<Int,Int>?
    var celulaDestino : Pair<Int,Int>
    celulaDestino = Pair(-1,-1)
    celula = obtemCoordenadas(coordenadas)
    if (celula != null) {
        celulaDestino = celula
    }
    return celulaDestino
} // obtem as coordenadas corretas
fun moveJogador(terreno:Array<Array<Pair<String,Boolean>>>,posCelulaOrigem: Pair<Int,Int>,posCelulaDestino: Pair<Int,Int>): Int {
    val texto = terreno[posCelulaDestino.first][posCelulaDestino.second].first
    val visivel = terreno[posCelulaDestino.first][posCelulaDestino.second].second
    val nMinas = contaMinasPerto(terreno,posCelulaOrigem.first,posCelulaOrigem.second)
    escondeMatriz(terreno)
    if(texto == "*") {
        return 0
    }
    if (texto =="f"){
        return 2
    }
    terreno[posCelulaOrigem.first][posCelulaOrigem.second] = Pair(" ", false)
    if (nMinas > 0) { // poe Num de Mina onde antes tinha
        terreno[posCelulaOrigem.first][posCelulaOrigem.second] = Pair(nMinas.toString(),false)
    }
    terreno[posCelulaDestino.first][posCelulaDestino.second] = Pair("J", true) // move o jogador
    if(visivel && texto in "0" .. "9"){
        escondeMatriz(terreno)
    }
    else {
        revelaMatriz(terreno,posCelulaDestino.first,posCelulaDestino.second)
    }
    return 1
}
fun nomeFicheiro():String {
    var ficheiro :String = ""
        print("Qual o ficheiro de jogo a carregar?\n")
        ficheiro = readln().toString()
        if (!java.io.File(ficheiro).exists()) {
            ficheiro = ""
        }
    return ficheiro
} // pede no do ficheiro e vê se existe nos arquivos
fun validaFicheiro(nomeFicheiro: String,numLinhas:Int,numColunas: Int):Boolean{
    val ficheiro = java.io.File(nomeFicheiro).readLines()
    if (ficheiro.size != numLinhas) {
        return false
    }
    for (linha in ficheiro) {
        val partes = linha.split(",")
        if (partes.size != numColunas) {
            return false
        }
    }
    return true
} // valida o ficheiro do terreno
fun jogar(opcaoEscolhida:Int?): Boolean{
    var continua = true
    var gameOver: Boolean = false // variavel que acaba o jogo
    val nNome = pedeNome()  //Função auxiliar que pede o nome ao utilizador, tb devolde true ou false
    val bLegenda = pedeLegenda()    //Função auxiliar que pergunta se queremos legenda, devolve true ou false
    val nLinhas = pedeLinhas()  // Função auxiliar que pede linhas
    val nColunas = pedeColunas() // Função auxiliar que pede colunas
    var matrizTerreno : Array<Array<Pair<String,Boolean>>> = Array(nLinhas) { Array(nColunas) { Pair(" ", false) } }
    if (opcaoEscolhida == 1){
        val nMinas = pedeMinas(nLinhas,nColunas)// Função auxiliar que pede minas
        matrizTerreno = geraMatrizTerreno(nLinhas,nColunas,nMinas)
    }
    if (opcaoEscolhida == 2){
        val ficheiro = nomeFicheiro()
        if (ficheiro != "" && validaFicheiro(ficheiro,nLinhas,nColunas) && validaTerreno(lerFicheiroJogo(ficheiro,nLinhas,nColunas))){
            matrizTerreno = lerFicheiroJogo(ficheiro, nLinhas, nColunas)
        }
        else {
            print("Ficheiro Invalido.\n")
            gameOver = true
        }
    }
    if(!gameOver){
        preencheNumMinasNoTerreno(matrizTerreno) // faz para ambas (se o ficheiro for valido da 2)
        revelaMatriz(matrizTerreno,0,0)
        println(criaTerreno(matrizTerreno,bLegenda))
    }
    while(!gameOver) {
        val celula = pedeCelula()
        if (celula == "sair") {
            continua = false
            gameOver = true
        } else if (celula == "abracadabra") {
            println(criaTerreno(matrizTerreno,bLegenda,true))
        }
        else {
            val posCelulaDestino = decifraCelula(celula)
            val posCelulaOrigem = obtemPosicaoJogador(matrizTerreno)
            if (validaCoordenadasDentroTerreno(posCelulaDestino, nLinhas, nColunas)
                && validaMovimentoJogador(posCelulaOrigem,posCelulaDestino)){
                val movimento = moveJogador(matrizTerreno, posCelulaOrigem, posCelulaDestino)
                if (celulaTemNumeroMinasVisivel(matrizTerreno,posCelulaDestino.first, posCelulaDestino.second)) {
                    revelaMatriz(matrizTerreno, posCelulaDestino.first, posCelulaDestino.second)
                }
                when (movimento) {
                    0 -> {
                        println(criaTerreno(matrizTerreno, bLegenda,true))
                        println("Perdeste o jogo!")
                        gameOver = true
                    }
                    1 -> {
                        println(criaTerreno(matrizTerreno, bLegenda))
                    }
                    2 -> {
                        println(criaTerreno(matrizTerreno, bLegenda,true))
                        println("Ganhaste o jogo!")
                        gameOver = true
                    }
                }
            } else {
                println("Movimento invalido.")
                println(criaTerreno(matrizTerreno, bLegenda,false))
            }
        }
    }
    return continua
} // tem oq acontece se a opção escolhida for 1 ou 2
//Função principal
fun main(){
    var continua = true
    while (continua) {
        println(criaMenu()) // menu do jogo
        val opcaoEscolhida = readln().toIntOrNull() ?: -1 // escolhar a opção 0/1/2
        if (opcaoEscolhida == 1 || opcaoEscolhida == 2 ) { // se for 1 ou 2 acontece dentro do jogar
            continua = jogar(opcaoEscolhida)
        }
        else if (opcaoEscolhida == 0) { // sai do programa
            continua = false
        }
        else {
            print(respostaInvalida())
        }
    }
}


