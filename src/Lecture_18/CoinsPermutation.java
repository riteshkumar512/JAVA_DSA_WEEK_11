package Lecture_18;

public class CoinsPermutation {
    public static void main(String[] args) {
        int []coin={2,3,5};
        int amount=8;
        Coins(coin,amount,"");

    }
    public static void Coins(int[]coin ,int amount,String ans){
        if(amount==0){
            System.out.println(ans);
            return;
        }

        for(int i=0;i<coin.length;i++){
            if(amount>=coin[i]){
                Coins(coin,amount-coin[i],ans+coin[i]);
            }
        }
    }
}
