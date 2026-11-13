package com.Recursion;
import java.util.ArrayList;
public class CombinationSum {
    public static void main(String[] args) {
        int[] arr = {2,3,6,7};
        int target = 7;
        combSum(arr,0,0,new ArrayList<>());
    }
    static void combSum(int[] arr,int i,int sum,ArrayList<Integer> list){
        if(sum==7){
            System.out.println(list);
            return;
        }
        if(sum>7) return;
        for(int index = i;index<arr.length;index++){
            list.add(arr[index]);
            combSum(arr,index,arr[index]+sum,list);
            list.remove(list.size()-1);
        }
    }
}
