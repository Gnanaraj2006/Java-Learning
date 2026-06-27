package medium;

public class romanletters {
    public static void main(String[] args) {
        int a = 3749;
        System.out.println(intToRoman(a));
    }
  static String intToRoman(int num) {
        String roman = "";
        String[] romanletters = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        int[] number = {1000,900,500,400,100,90,50,40,10,9,5,4,1};


        for(int i=0; i<number.length; i++){

            while(num>=number[i]){

                roman += romanletters[i];
                num = num - number[i];
            }
        }
        return roman; }
}
