void main() {


    IO.println("Somadora");
int i ;
    int somadora = 0;
    Scanner sc = new Scanner(System.in);


   do {


       IO.println("Digite um numero para somar: (digite 0 para parar)");
       i = sc.nextInt();

       somadora +=  i;





   } while ( i !=0 );
    IO.println(somadora);











}