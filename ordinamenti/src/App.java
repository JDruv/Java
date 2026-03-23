import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Esercizi di programmazione semplici 
        // 1. bubble sort
  
    /*  int[] arr = inserisciNumero();
        bubbleSort(arr);
        StampaArray(arr);
        }

    */

    // Somma degli elementi di un array Calcola la somma di tutti i valori dentro un array.

   /*int[] arr = inserisciNumero();
    SommaArray(arr);
    StampaArray(arr);
   */

    // Conta occorrenze di un valore Conta quante volte un certo valore appare in un array.

    int arr[] = inserisciNumero();
    ContaValori(arr, 5);
    StampaArray(arr);

        















    }

    public static void StampaArray(int[] arr){
        System.out.println("Array ordinato: ");
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static int[] inserisciNumero(){

        Scanner scanner = new Scanner(System.in);
        int[] arr = new int[10];
        for (int i=0; i<10; i++){
            System.out.println("inserisci numero : ");
            arr[i] = scanner.nextInt();
            
        }
        scanner.close();
        return arr;
    }

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                    // scambia arr[j] e arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }


    public static void SommaArray(int[] arr){

        int somma = 0;

        for (int i=0; i<arr.length; i++){
            somma = somma + arr[i];
        }
        System.out.println("La somma degli elementi dell'array è: " + somma);
    }


    public static void ContaValori(int[] arr, int valore) {

        int count = 0;

        for (int i=0; i<arr.length; i++){
            if (arr[i] == valore){
                count++;
            }
        }
        System.out.println("il valore " + valore + "appare " + count + " volte nell'array");
    }








}
