void main() {


    Scanner sc = new Scanner(System.in);


    IO.println("Digite 0 para sair");

    int menu;


    do {

         menu = sc.nextInt();
        IO.println("Digite 1 para sair");

        if (menu == 1) {

            break;

        }
    }while (menu != 1);


}