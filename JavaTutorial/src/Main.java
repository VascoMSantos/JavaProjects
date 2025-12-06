import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
    // Variáveis - componente para guardar informação (tipo nomeVariavel = valor (defino tipo específico) | ou | var nomeVariavel = valor 
    // (permite ao Java identificar automaticamnte o tipo do valor))
    // Tipos existentes:
        // inteiros: byte (ocupa 8 bits na memória; de -128 a 127)
        //           short (ocupa 16 bits na memória; de -32768 a 32767)
        //           int (ocupa 32 bits na memória; de -2147483648 a 2147483647)
        //           long (ocupa 64 bits na memória; de -9233372036854775808 a 9223372036854775807; para este tipo é necessário sempre colocar um 'L' no final do valor)
        // decimais: float (ocupa 32 bits na memória; precisão simples ("poucas" casas decimais); necessita que o valor acabe com 'f' (float pi = 3.1415f))
        //           double (ocupa 64 bits na memória; precisão dupla (para maior quantidade de casas decimais))
        // texto: String (para representar palavras e frases; representadas por aspas duplas "")
        //        char (para representar um único caracter; representados por aspas simples '')
        // boleanos: true ou false

        int idade = 26;
        var idade_string = "26";
        var true_var = true;
        char x = 'x';
        String palavra = "palavra";
        double pi = 3.14156;
        float pi_float = 3.1415f;

    // Condicionais - para definir condições (semelhantes aos ifs no Python)
        if (true_var) {
            System.out.println("Verdadeiro");
        } else {
            System.out.println("Falso");
        }

        if (idade > 30) {
            System.out.println("Estás velho!");
        } else {
            System.out.println("Estás novo que nem um bebé!");
        }
    
    // Vetores - coleção de variáveis do mesmo tipo
        int[] colecaoInt = {1,2,3,4,5}; // atenção que esta declaração de array é com tamanho fixo (e.g. 5 elementos, index max. = 4)
        int[] meusnumeros = new int[10]; // neste caso, podemos iniciar array sem valores iniciais, mas temos de definir o tamanho que o array vai ter
        meusnumeros[0] = 1; // atribuir valor inteiro 1 à posição 0 do vetor meusnumeros
        int comprimento_array = colecaoInt.length; // comprimento do vetor colecaoInt

    // ArrayList - permite facilidade de manipulação de vetores: acrescentar mais valores, aumentar tamanho do vetor, etc.
        ArrayList<String> lista = new ArrayList<>();
        lista.add(idade_string); // addicionar elemento ao array lista

        var valor = lista.get(0); // método do ArrayList para obter o valor no índice 0
        lista.remove(idade_string); // método para remover objeto da lista (pode ser feito por indicação do índice ou por indicação do próprio objeto (e.g. idade_string ou "26"))
        lista.size(); // comprimento do array lista
    
    // Loops
        // for
        for (int i = 0; i < lista.size(); i++) { // for (variável de iteração; condição de término; manipulação da variável de iteração) {}
            System.out.println(lista.get(i));
        }

        for (int i = 0; i < meusnumeros.length; i++) {
            System.out.println(meusnumeros[i]);
        }

        for (var v : lista){
            System.out.println(v);
        }

        // while
        while (true_var) {
            System.out.println("Estou no while!");
            true_var = false;
        }

    // Casting - conversão de um tipo de dado para outro (ex: String para int); isto apenas transforma o valor, acabando por estar a criar uma variável nova
        double res = 1.0;
        int res_Int = (int) res; // processo de casting explícito

        int res1 = 10;
        double res1_D = res1; // processo de casting implícito

        // Casting String para int & processo reverso
        String numero_s = "10";
        int numero_int = Integer.parseInt(numero_s);

        String numero_s1 = String.valueOf(numero_int);

        System.out.println("Hello, Java!");
    }
}