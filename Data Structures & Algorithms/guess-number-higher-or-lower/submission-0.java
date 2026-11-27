public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int low = 1;
        int high = n;

        while(low <= high) {
            int pick = low + (high - low) / 2;

            if(guess(pick) == 0) {
                return pick;
            }

            if(guess(pick) == 1) {
                low = pick + 1;
            } else {
                high = pick - 1;
            }
        }

        return -1;
    }
}