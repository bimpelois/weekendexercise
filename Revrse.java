public class Revrse{
public static void main(String[]args){

String word="bimpelois";
 

for(int x = word.length()-1 ; x >= 0 ; x--){
 char reverseWord = word.charAt(x);

System.out.println(reverseWord); 
}
}
}
