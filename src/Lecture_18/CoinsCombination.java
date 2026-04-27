package Lecture_18;

public class CoinsCombination {
    public static void main(String[] args) {
        int []coin={2,3,5};
        int amount=8;
        Coins(coin,amount,"",0);

    }
    public static void Coins(int[]coin ,int amount,String ans,int idx){
        if(amount==0){
            System.out.println(ans);
            return;
        }

        for(int i=idx;i<coin.length;i++){
            if(amount>=coin[i]){
                Coins(coin,amount-coin[i],ans+coin[i],i);
            }
        }
    }
}
