// Classe - modelo que define a estrutura do nosso objeto: atributos (variáveis), métodos (comportamento do objeto)
// Construtores - método especial: chamado sempre que o objeto da classe é chamado (serve principalmente para construir objetos com determinados parâmetros e atribuir
// valores aos atributos; e moldar algumas dependências internas do objeto)
// Métodos - funções de uma classe (implementações que a classe faz; alguma lógica ou tarefa da classe)


public class JavaOOP {
    
    public static void main(String[] args) { // método de entrada da classe acionado quando a classe JavaOOP for executada (método principal de execução da classe principal); 
        Carro meuCarro = new Carro("Opel"); // isto faz com que o método construtor da classe Carro seja acionado.
        Carro meuCarro1 = new Carro("BMW");

        meuCarro.acelerar();
        meuCarro1.acelerar();
    }
}


class Carro {
    String modelo; //atributo de Carro

    public Carro(String modelo){ // método público que faz print simples - método construtor
        this.modelo = modelo;
        System.out.println("Carro criado.");
    }

    public void acelerar(){ // método void - não devolve nenhum valor (não tem return)
        System.out.println("Acelerando o carro " + this.modelo);
    }
}