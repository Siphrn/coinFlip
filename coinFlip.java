public class coinFlip {
    public static void main(String[] args) {
        // Declaring variables;
        int tries = 0;
        int inARow = 23; // Change this to however many times you want the coin to land in a row.
        int current = 0;
        
        // While loop which ends once the current tries in. a row reaches inARow.
        while (current < inARow) {
            int flip = (int) (Math.random() * 10);
            if (flip > 5) {
                current++;
                tries++;
            } else {
                tries++;
                current = 0;
            }
        }
        System.out.println("To reach " + current + " heads in a row, it took " + tries + " tries.");
    }
}
