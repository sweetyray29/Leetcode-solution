class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
        Arrays.sort(buses);
        Arrays.sort(passengers);
        int j = 0;
        for (int i = 0; i < buses.length; i++) {
            int count = 0;
            while (j < passengers.length &&
                   passengers[j] <= buses[i] &&
                   count < capacity) {

                j++;
                count++;
            }
        }
        int ans;
        if (j > 0 && countFull(buses, passengers, capacity)) {
            ans = passengers[j - 1] - 1;
        } else {
            ans = buses[buses.length - 1];
        }
        while (j > 0 && Arrays.binarySearch(passengers, ans) >= 0) {
            ans--;
        }
        return ans;
    }
    boolean countFull(int[] buses, int[] passengers, int capacity) {
        int j = 0;
        for (int bus : buses) {
            int count = 0;            
            while (j < passengers.length &&
                   passengers[j] <= bus &&
                   count < capacity) {
                j++;
                count++;
            }
            if (bus == buses[buses.length - 1]) {
                return count == capacity;
            }
        }
        return false;
    }
}