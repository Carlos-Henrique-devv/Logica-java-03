//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner = new Scanner(System.in);

    boolean whileBoolean = true;

    while (whileBoolean) {
        System.out.println("Calculadora...");
        System.out.println("Escolha a operação matematica!");

        System.out.print("Digite 1 para (Multiplicação), 2 para (Divisão), 3 para (Soma) e 4 para (Subtração) e digite 5 para sair: ");
        int opcao1 = scanner.nextInt();

        switch (opcao1) {
            case 1:
                System.out.print("Digite um número: ");
                double numMulti1 = scanner.nextDouble();

                System.out.print("Digite mais um número: ");
                double numMulti2 = scanner.nextDouble();

                System.out.println("O resultado da multiplicação é : " + (numMulti1 * numMulti2));

                break;

            case 2:
                System.out.print("Digite um número: ");
                double numDiv1 = scanner.nextDouble();

                System.out.print("Digite mais um número: ");
                double numDiv2 = scanner.nextDouble();

                System.out.println("O resultado da divisão é: " + (numDiv1 / numDiv2));

                break;

            case 3:
                System.out.print("Digite um número: ");
                int numSoma1 = scanner.nextInt();

                System.out.print("Digite mais um número: ");
                int numSoma2 = scanner.nextInt();

                System.out.println("O resultado da soma e: " + (numSoma1 + numSoma2));

                break;

            case 4:
                System.out.print("Digite um número: ");
                int numSub1 = scanner.nextInt();

                System.out.print("Digite mais um número: ");
                int numSub2 = scanner.nextInt();

                System.out.println("O resultado da subtração e: " + (numSub1 - numSub2));

                break;

            case 5:
                System.out.println("Saído do programa...");
                whileBoolean = false;
                break;

            default:
                System.out.println("Nenhuma opção valida");
                break;
        }
    }
    scanner.close();
}