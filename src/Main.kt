fun main (){
    virou_fumaca()
}

//17
fun virou_fumaca(){
    print("Digite a quantidade de cigarros fumados por dia: ")
    val cigarros = readln().toInt()
    print("Digite a quantidade de anos que fumou: ")
    val anos = readln().toInt()
    val dias = anos * 365
    val horas = dias * 24
    val minutos = horas * 60
    val qualidade = (dias * (cigarros * 10))
    val final = qualidade / 1440

    println("a quantidade de dias de vida perdidos é $final")
}