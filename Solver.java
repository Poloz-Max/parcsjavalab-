import parcs.*;
import java.util.*;

public class Solver implements AM {

    public void run(AMInfo info) {
        int n = info.parent.readInt();

        int workersCount = 2; // у тебе 2 daemon

        int limit = (int) Math.sqrt(n);
        List<Integer> data = new ArrayList<>();
        for (int i = 2; i <= limit; i++) {
            data.add(i);
        }

        List<List<Integer>> chunks = splitChunks(data, workersCount);

        List<channel> channels = new ArrayList<>();

        for (int i = 0; i < workersCount; i++) {
            point p = info.createPoint();
            channel c = p.createChannel();
            p.execute("Worker");

            c.write(n);
            c.writeObject(chunks.get(i));

            channels.add(c);
        }

        List<Integer> factors = new ArrayList<>();

        for (channel c : channels) {
            List<Integer> part = (List<Integer>) c.readObject();
            factors.addAll(part);
        }

        int remaining = n;
        for (int x : factors) {
            remaining /= x;
        }

        if (remaining > 1) {
            factors.add(remaining);
        }

        Collections.sort(factors);

        info.parent.writeObject(factors.stream().mapToInt(i -> i).toArray());
    }

    private List<List<Integer>> splitChunks(List<Integer> data, int k) {
        List<List<Integer>> chunks = new ArrayList<>();
        int n = data.size();

        int base = n / k;
        int extra = n % k;

        int start = 0;
        for (int i = 0; i < k; i++) {
            int end = start + base + (i < extra ? 1 : 0);
            chunks.add(data.subList(start, end));
            start = end;
        }

        return chunks;
    }
}