/**V02
1. String cidade = "Fortaleza";

int tamanho = cidade.length();

System.out.println(tamanho);

2. String nome = "joana";

System.out.println(nome.toUpperCase());

        3. Antes de um printIn, tem de ter um "System.out."

V03

[0.0, 1.0, 4.0, 9.0, 16.0, 25.0, 36.0, 49.0, 64.0, 81.0]

V04

É as chavetas
 **/

class Exercicios {
    public static void main(String[] args) {

        int soma = 0;
        for (int i = 100; i <= 200; i++) {
            System.out.println(i);
        }

        for (int i = 2; i <= 1000; i += 2) {
            soma += i;
        }
        System.out.println("A soma dos números pares de 1 até 1000 é: " + soma);

        System.out.println("Múltiplos de 5 entre 1 e 100:");
        for (int i = 5; i <= 100; i += 5) {
            System.out.println(i);
        }

        System.out.println("Fatoriais de 1 a 6:");
        for (int n = 1; n <= 6; n++) {
            int fatorial = 1;

            for (int i = 1; i <= n; i++) {
                fatorial *= i; // fatorial = fatorial * i
            }
            System.out.println(n + "! = " + fatorial);
        }
    }

}

