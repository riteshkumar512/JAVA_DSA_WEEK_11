package Lecture_18;

import java.util.ArrayList;
import java.util.List;

public class Lc_39_CombinationSum {
    public static void main(String[] args) {
        int []coin={2,3,5};
        int amount=8;
        List<Integer> ll=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        Coins(coin,amount,ll,0,ans);
        System.out.println(ans);

    }
    public static void Coins(int[]coin ,int amount,List<Integer>ll,int idx,List<List<Integer>> ans){
        if(amount==0){
            ans.add(new ArrayList<>(ll));
            return;
        }

        for(int i=idx;i<coin.length;i++){
            if(amount>=coin[i]){
                ll.add(coin[i]);
                Coins(coin,amount-coin[i],ll,i,ans);
                ll.remove(ll.size()-1);
            }
        }
    }
}
