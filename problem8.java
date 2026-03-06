class ParkingLot {
    String[] spots = new String[500];

    int hash(String plate) {
        return Math.abs(plate.hashCode()) % spots.length;
    }

    int park(String plate) {
        int i = hash(plate);
        while (spots[i] != null) {
            i = (i + 1) % spots.length;
        }
        spots[i] = plate;
        return i;
    }

    void exit(String plate) {
        for (int i = 0; i < spots.length; i++) {
            if (plate.equals(spots[i])) {
                spots[i] = null;
                return;
            }
        }
    }
}