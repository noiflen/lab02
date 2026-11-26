import java.util.Iterator;

public class PrimesGenerator implements Iterator<Integer> {
    private int count = 0;
    private int maxCount;
    private int current = 2;

    public PrimesGenerator(int n) {
        this.maxCount = n;
    }

    @Override
    public boolean hasNext() {
        return count < maxCount;
    }

    @Override
    public Integer next() {
        while (!isPrime(current)) {
            current++;
        }
        count++;
        int result = current;
        current++;
        return result;
    }

    private boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i < num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}