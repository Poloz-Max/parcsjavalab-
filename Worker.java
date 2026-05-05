import parcs.*;
import java.util.*;

public class Worker implements AM {

    public void run(AMInfo info) {
        int n = info.parent.readInt();
        List<Integer> chunk = (List<Integer>) info.parent.readObject();

        List<Integer> factors = new ArrayList<>();

        for (int d : chunk) {
            if ((long)d * d > n) break;

            while (n % d == 0) {
                factors.add(d);
                n /= d;
            }
        }

        info.parent.writeObject(factors);
    }
}