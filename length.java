public class length{
public static void main(String[]args){

String word="0 1 2 3 4 ";
 

for(int x = word.length()-1 ; x >= 0 ; x--){
 char reverseWord = word.charAt(x);
System.out.println(reverseWord);
}
}
}

