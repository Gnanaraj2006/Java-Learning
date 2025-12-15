//Find Smallest Letter Greater Than Target
public class smallest_character {
    public static void main(String[] args) {

        char[] letters = {'c', 'f', 'j'};
        char target = 'd';

        int start = 0;
        int end = letters.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (letters[mid] <= target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        char ans = (start == letters.length) ? letters[0] : letters[start];

        System.out.println("Smallest letter greater than " + target + " is: " + ans);
    }
}
