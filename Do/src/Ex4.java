void main () {


    IO.println(" Tabuada inteligente");


    Scanner sc = new Scanner(System.in);

    IO.println("Digite um número:");

    int tabuada = sc.nextInt();

    int multiplication = 0;
    do {

        multiplication++;

        IO.println(tabuada + "X" + tabuada + " = " + (tabuada*multiplication));

    } while ( multiplication !=10);




















}