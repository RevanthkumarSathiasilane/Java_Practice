package com.Recursion;

import java.util.ArrayList;

public class SubsetCode {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        subArr(arr,0,new ArrayList<>());
    }
    static void subArr(int[] arr,int i,ArrayList<Integer> list){
        if(arr.length == i){
            System.out.println(list);
            return;
        }
        list.add(arr[i]);
        subArr(arr,i+1,list);
        list.remove(list.size()-1);
        subArr(arr,i+1,list);
    }
}
