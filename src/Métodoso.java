import java.util.Scanner;
import java.util.Arrays;
public class Métodoso {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingresa el tamaño del array: ");
        int a = teclado.nextInt();
        int[] array = new int[a];

        System.out.println("Ingresa la cantidad de elementos:");
        for (int i = 0; i < a; i++) {
            array[i] = teclado.nextInt();
        }

        System.out.println("Arreglo 1: " + Arrays.toString(array));

        int[] v = array.clone();
        bubbleSort(v);
        System.out.println("Burbuja: " + Arrays.toString(v));

        int[] w = array.clone();
        selectionSort(w);
        System.out.println("Selección: " + Arrays.toString(w));

        int[] x = array.clone();
        insertionSort(x);
        System.out.println("Inserción: " + Arrays.toString(x));

        int[] y = array.clone();
        quickSort(y, 0, y.length - 1);
        System.out.println("QuickSort: " + Arrays.toString(y));

        int[] z = array.clone();
        mergeSort(z, 0, z.length - 1);
        System.out.println("MergeSort: " + Arrays.toString(z));
    }

    public static void bubbleSort(int[] arreglo) {
        int n = arreglo.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }
    }
    public static void selectionSort(int[] arreglo) {
        int n = arreglo.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arreglo[j] < arreglo[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arreglo[minIndex];
            arreglo[minIndex] = arreglo[i];
            arreglo[i] = temp;
        }
    }

    public static void insertionSort(int[] arreglo) {
        int n = arreglo.length;
        for (int i = 1; i < n; i++) {
            int key = arreglo[i];
            int j = i - 1;
            while (j >= 0 && arreglo[j] > key) {
                arreglo[j + 1] = arreglo[j];
                j--;
            }
            arreglo[j + 1] = key;
        }
    }

    public static void quickSort(int[] arreglo, int low, int high) {
        if (low < high) {
            int pi = partition(arreglo, low, high);
            quickSort(arreglo, low, pi - 1);
            quickSort(arreglo, pi + 1, high);
        }
    }

    private static int partition(int[] arreglo, int low, int high) {
        int pivot = arreglo[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arreglo[j] <= pivot) {
                i++;
                int temp = arreglo[i];
                arreglo[i] = arreglo[j];
                arreglo[j] = temp;
            }
        }
        int temp = arreglo[i + 1];
        arreglo[i + 1] = arreglo[high];
        arreglo[high] = temp;
        return i + 1;
    }

    public static void mergeSort(int[] arreglo, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arreglo, left, mid);
            mergeSort(arreglo, mid + 1, right);
            merge(arreglo, left, mid, right);
        }
    }

    private static void merge(int[] arreglo, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i)
            L[i] = arreglo[left + i];
        for (int j = 0; j < n2; ++j)
            R[j] = arreglo[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arreglo[k] = L[i];
                i++;
            } else {
                arreglo[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arreglo[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arreglo[k] = R[j];
            j++;
            k++;
        }
    }
}
