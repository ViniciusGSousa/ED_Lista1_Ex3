import javax.swing.JOptionPane;

public class ex3 {

    public static void main(String[] args) 
    {

    	int num;
		num = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero entre 0 e 12: "));
		
        if (num < 0 || num > 12) 
        {
            System.out.println("Número inválido! Use valores entre 0 e 12.");
        } 
        else 
        {
            int resultado = fatorial(num);
            System.out.println("Fatorial de " + num + " = " + resultado);
        }
    }

    public static int fatorial(int n) {

        /*
         * CONDIÇÃO DE PARADA:
         * Quando n for igual a 0 ou 1.
         * A função retorna 1 e encerra a recursão.
         */
        if (n == 0 || n == 1) 
        {
            return 1;
        }

        /*
         * Como escrever a função para o termo n em função do termo anterior:
         * O valor do termo atual (n)
         * é n multiplicado pelo fatorial do termo anterior (n - 1).
         * A função chama a si mesma passando (n - 1)
         * até atingir a condição de parada.
         */
        return n * fatorial(n - 1);
    }
}
