package com.example.checkproperties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CheckpropertiesApplication {

    private static final Logger log = LogManager.getLogger(CheckpropertiesApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(CheckpropertiesApplication.class, args);
        CheckpropertiesApplication props=new CheckpropertiesApplication();
//        props.bubblesort();
//        props.findNthLargest();
//        props.selectionSort();
        props.insertionSort();
    }

    public void bubblesort(){

        int[] arr = new int[]{24,78,12,3,15,8,25,99};
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
             if(arr[j]<arr[j+1]){
                 int temp=arr[j];
                 arr[j]=arr[j+1];
                 arr[j+1]=temp;
             }
            }
        }
        for(int i:arr){
            System.out.println(i);
        }

    }

    public void findNthLargest(){
        int[] arr = new int[]{24,78,12,3,15,8,25,99};
        int n=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println(arr[arr.length-n]);
    }

    public void selectionSort(){
        int[] arr = new int[]{24,78,12,3,15,8,25,99};
        for(int i=0;i<arr.length;i++){
            int min=arr[i];
            int loc=i;
            for(int j=i+1;j<arr.length-1;j++){
                if(min>arr[j]){
                    min=arr[j];
                    loc=j;
                }
            }
            if(loc!=i){
                int temp=arr[i];
                arr[i]=arr[loc];
                arr[loc]=temp;
            }

        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

    }

    public void insertionSort(){
        int[] arr = new int[]{24,7,12,3,15,8,25,99};
        for(int i=1;i<arr.length;i++){
            System.out.println(arr[i]);
            for(int j=0;j<i;j++){
                if(arr[j]<arr[i]){
                    System.out.println(arr[i]+" "+arr[j]);
                    int temp=arr[i];
                    for(int k=i;k>j;k--){
                        arr[k]=arr[k-1];
                    }
                    arr[j]=temp;
                    break;
                }
            }
        }
        for(int i:arr){
            System.out.println(i);
        }

    }

}
