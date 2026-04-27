package Lecture_17;

import java.util.ArrayList;
import java.util.List;

public class Lc_17_Letter_Combination_Of_a_Phone_Number {
    static String[] key = { "", "", "abc" , "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
    public static void main(String[] args) {
        String ques="292";
        List<String> ll=new ArrayList<>();
        Keypad(ques,"",ll);
    }
    public static void Keypad(String ques,String ans,List<String> ll){
        if (ques.length()==0){
            System.out.println(ans);
            ll.add(ans);
            return;
        }

        char ch=ques.charAt(0);//2
        String str=key[ch-'0'];//abc
        for (int i = 0; i < str.length(); i++) {
            Keypad(ques.substring(1),ans+str.charAt(i),ll);
        }

    }
}
