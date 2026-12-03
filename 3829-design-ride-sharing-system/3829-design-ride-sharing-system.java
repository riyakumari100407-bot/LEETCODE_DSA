
import java.util.*;

class RideSharingSystem {

    Queue<Integer> riders;
    Queue<Integer> drivers;

    public RideSharingSystem() {
        riders = new LinkedList<>();
        drivers = new LinkedList<>();
    }

    public void addRider(int riderId) {
        riders.offer(riderId);
    }

    public void addDriver(int driverId) {
        drivers.offer(driverId);
    }

    public int[] matchDriverWithRider() {

        if (riders.isEmpty() || drivers.isEmpty()) {
            return new int[]{-1, -1};
        }

        int driver = drivers.poll();
        int rider = riders.poll();

        return new int[]{driver, rider};
    }

    public void cancelRider(int riderId) {
        riders.remove(riderId);
    }
}

