public class pattern1 {
    public static void main(String[] args) {
pattern1(4);
pattern2(4);
pattern3(4);
pattern4(4);
pattern5(5);
pattern6(5);
    }
    
    static void pattern1(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n ; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }
    
    static void pattern2(int n){
        for (int row = 1; row <=n; row++) {//for every row, run the col
            for (int col = 1; col <=row ; col++) {
                System.out.print("* ");
            }System.out.println();
        }
        System.out.println();
    }
    static void pattern3(int n){
        for (int row = 0; row <n; row++) {//for every row, run the col
            for (int col = 1; col <=n-row ; col++) {
                System.out.print("* ");
            }System.out.println();
        }
        System.out.println();
    }

    static void pattern4(int p){
        for (int row = 0; row < p; row++) {
            for (int col = 0; col < p; col++) {
                System.out.print("* ");
            }System.out.println();
        }
        System.out.println();
    }


    static void pattern5(int a){
        for (int row = 1; row <= a; row++) {
            for (int col = 1; col <=row; col++) {
                System.out.print(1*col+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void pattern6(int n) {
        for (int row = 0; row < 2 * n; row++) {
            int totalColsInRow = row > n ? 2 * n - row : row;
            for (int col = 0; col < totalColsInRow; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
