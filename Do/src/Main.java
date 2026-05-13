void main() {


    Scanner sc = new Scanner(System.in);



    int menu;

    do {

        IO.println("Escolha um numero para começar");

        IO.println("\n");

        IO.println("1-Dizer Olá");
        IO.println("2-Mostrar uma mensagem ");
        IO.println("3-Sair");



         menu = sc.nextInt();

        if (menu == 3) {

            IO.println("Tchau");
        }else if(menu == 2) {

            IO.println("Quero voltar a ser criança denovo");


        }else if(menu == 1) {


            IO.println("Fort abraço da minha parte quebrada, boa boa pa nois sempre, hoje é nois e amanhã é nois de novo e todo sempre");

        }


    } while (menu != 3);

}

