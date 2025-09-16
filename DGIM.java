import java.util.LinkedList;
import java.util.List;

public class DGIM {

    private final int windowSize;
    private final List<Bucket> buckets;

    public DGIM(int windowSize) {
        this.windowSize = windowSize;
        this.buckets = new LinkedList<>();
    }

    public void addBit(char bit) {
        // Step 1: Add the new bit
        if (bit == '1') {
            buckets.add(0, new Bucket(1, 0));
        }

        // Step 2: Increment the timestamp of all buckets
        for (int i = 0; i < buckets.size(); i++) {
            Bucket currentBucket = buckets.get(i);
            buckets.set(i, new Bucket(currentBucket.getSize(), currentBucket.getTimestamp() + 1));
        }

        // Step 3: Remove buckets that are out of the window
        while (!buckets.isEmpty() && buckets.get(buckets.size() - 1).getTimestamp() >= windowSize) {
            buckets.remove(buckets.size() - 1);
        }

        // Step 4: Merge buckets if necessary
        mergeBuckets();
    }

    private void mergeBuckets() {
        int i = 0;
        while (i < buckets.size() - 2) {
            // If there are at least three buckets of the same size, merge the last two
            if (buckets.get(i).getSize() == buckets.get(i + 1).getSize() &&
                    buckets.get(i + 1).getSize() == buckets.get(i + 2).getSize()) {
                Bucket mergedBucket = new Bucket(buckets.get(i + 1).getSize() * 2, buckets.get(i + 1).getTimestamp());
                buckets.set(i + 1, mergedBucket);
                buckets.remove(i + 2);
            } else {
                i++;
            }
        }
    }

    public double query() {
        if (buckets.isEmpty()) {
            return 0;
        }

        double totalSize = 0;
        Bucket lastBucket = buckets.get(buckets.size() - 1);

        for (int i = 0; i < buckets.size() - 1; i++) {
            totalSize += buckets.get(i).getSize();
        }

        totalSize += lastBucket.getSize() / 2.0;

        return totalSize;
    }

    private static class Bucket {
        private final int size;
        private final int timestamp;

        public Bucket(int size, int timestamp) {
            this.size = size;
            this.timestamp = timestamp;
        }

        public int getSize() {
            return size;
        }

        public int getTimestamp() {
            return timestamp;
        }
    }

    public static void main(String[] args) {
        DGIM dgim = new DGIM(20);
        String stream = "11010101011101101011";
        for (char bit : stream.toCharArray()) {
            dgim.addBit(bit);
        }
        System.out.println("Approximate number of 1's in the last window: " + dgim.query());
    }
}