package bala;


public class QuickSort {

    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);

            quickSort(arr, low, p - 1); //[10]             //[20,40,30]   //[20,30]
            
            quickSort(arr, p, high);  //[20,40,50,30]        [50]          //[40]
        }
    }

    

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[low + (high - low) / 2]; // 10           //50                                                    //40
        int i = low;//40                                         //20(0)       2                                         //20(0)
        int j = high;//30                                        //30(3)                                                  //30(2)
        

        while (i <= j) { //0<=4  //1<=1                         //0<=3                            //3<=2 x                  //0<=2     
            while (arr[i] < pivot) { //40<10 x  //20<10 x        //20<50, 40<50, 50<50 x                                    //20<40, 40<40 x
                i++;
            }

            while (arr[j] > pivot) { //30>10 , 50>10,  10>10 x   //20>10 , 40>10         //30>50 x                          //30>40 x
                j--;                //50       10                 //40
            }

            if (i <= j) { //0<2    //1<=0                                   //2<=3                                            //1<=2
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;   // [10,20,40,50,30]                        //[20,40,30,50]                                   [20,30,40]

                i++;  //1                                                   //3                                               //2
                j--;  //1                                                   //2                                                //1
            }
        }

        return i;
    }

    
    public static void main(String[] args) {
        int[] arr = {40, 20, 10, 50, 30};

        quickSort(arr, 0, arr.length - 1);

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

