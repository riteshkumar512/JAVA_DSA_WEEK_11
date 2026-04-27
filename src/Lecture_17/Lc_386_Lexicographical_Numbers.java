package Lecture_17;

import java.util.ArrayList;
import java.util.List;

public class Lc_386_Lexicographical_Numbers {
    public static void main(String[] args) {
        int n=15;
        List<Integer> ll=new ArrayList<>();
        print(0,n,ll);

    }
    public static void print(int curr,int n,List<Integer> ll){
        if (curr>n){
            return;
        }
//        System.out.println(curr);
        if (curr!=0){
            ll.add(curr);
        }
        int i=0;
        if (curr==0){
            i=1;
        }
        for (;i<=9;i++){
            print(curr*10+i,n,ll);
        }
    }
}
