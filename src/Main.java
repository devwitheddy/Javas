public class Main {
    public static void main(String[] args) {

        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("# ");
            }
            System.out.println();
        }
        System.out.println("(a)");

        System.out.println("\nPattern (d):");
        for (int i = 1; i <= 8; i++) {
            for (int j = i; j < 8; j++) {        // print leading spaces
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("# ");
            }
            System.out.println();
        }

        System.out.println("(b)");
        for(int i = 8; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("# ");
            }
            System.out.println();
        }

        for (int i = 8; i >= 1; i--) {
            for (int j = i; j < 8; j++) {        // print leading spaces
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("# ");
            }
            System.out.println();
        }





    }
}