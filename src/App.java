// YASMIN LOUISE FONTES GUIMARAES
//1261935138
public class App {
public static  int somaArray(int[] array) {
int soma = 0;
for (int i = 0; i < array.length; i++) {
    soma += array[i];
}
 return soma;

}
public static void main (String[] args) {
int [] valores = {20,30,40,50};
int resultado = somaArray(valores);
System.out.println("soma " + resultado );
}
}


