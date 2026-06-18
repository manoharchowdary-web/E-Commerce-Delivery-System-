package sorting;

import catelog.Product;

public class Sortmanager {


    public void mergeSort(Product arr[],int left,int right){

        if(left<right){

            int mid=(left+right)/2;

            mergeSort(arr,left,mid);
            mergeSort(arr,mid+1,right);

            merge(arr,left,mid,right);
        }
    }



    private void merge(Product arr[],int left,int mid,int right){

        Product temp[] =
        new Product[right-left+1];


        int i=left;
        int j=mid+1;
        int k=0;


        while(i<=mid && j<=right){

            if(arr[i].getProductId()
                    <=arr[j].getProductId()){

                temp[k++]=arr[i++];
            }

            else{

                temp[k++]=arr[j++];
            }
        }


        while(i<=mid){

            temp[k++]=arr[i++];
        }


        while(j<=right){

            temp[k++]=arr[j++];
        }


        for(i=left;i<=right;i++){

            arr[i]=temp[i-left];
        }
    }



    public void quickSort(Product arr[],int low,int high){

        if(low<high){

            int pivot=partition(
                    arr,low,high);

            quickSort(arr,low,pivot-1);
            quickSort(arr,pivot+1,high);
        }
    }



    private int partition(
            Product arr[],
            int low,
            int high){


        int pivot =
        arr[high].getProductId();


        int i=low-1;


        for(int j=low;j<high;j++){

            if(arr[j].getProductId()
                    <pivot){

                i++;

                Product temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }


        Product temp=arr[i+1];
        arr[i+1]=arr[high];
        arr[high]=temp;


        return i+1;
    }



    public void heapSort(Product arr[]){

        int n=arr.length;


        for(int i=n/2-1;i>=0;i--){

            heapify(arr,n,i);
        }


        for(int i=n-1;i>0;i--){

            Product temp=arr[0];
            arr[0]=arr[i];
            arr[i]=temp;


            heapify(arr,i,0);
        }
    }



    private void heapify(
            Product arr[],
            int n,
            int i){


        int largest=i;

        int left=2*i+1;
        int right=2*i+2;


        if(left<n &&
        arr[left].getProductId()
        >arr[largest].getProductId())

            largest=left;



        if(right<n &&
        arr[right].getProductId()
        >arr[largest].getProductId())

            largest=right;



        if(largest!=i){

            Product temp=arr[i];
            arr[i]=arr[largest];
            arr[largest]=temp;


            heapify(
            arr,n,largest);
        }
    }



    public void display(Product arr[]){

        for(Product p:arr){

            System.out.println(p);
        }
    }
}