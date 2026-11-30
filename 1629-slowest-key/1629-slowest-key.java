class Solution {
    public char slowestKey(int[] releaseTimes, String keysPressed) {
        int n = keysPressed.length();
        int[] time = new int[n];

        for(int i = 0; i < releaseTimes.length; i++) {

            for(int j = 0; j < n; j++) {

                if(i == j) {
                    if(i == 0) {
                        time[j] = releaseTimes[i];
                    } 
                    else {
                        int timeTaken = releaseTimes[i];
                        int newTime = releaseTimes[i-1];

                        time[j] = timeTaken - newTime;
                    }
                }
            }
        }

        int max = 0;
        char ans = ' ';

        for(int i = 0; i < n; i++) {
            if(time[i] > max || 
              (time[i] == max && keysPressed.charAt(i) > ans)) {
                max = time[i];
                ans = keysPressed.charAt(i);
            }
        }

        return ans;
    }
}