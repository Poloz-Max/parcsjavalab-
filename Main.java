import parcs.*;

public class Main {
    public static void main(String[] args) {
        task curtask = new task();
        curtask.addJarFile("Solver.jar");

        AMInfo info = new AMInfo(curtask, null);

        point p = new point(curtask);
        channel c = p.createChannel();

        p.execute("Solver");

        c.write(info.parent.readInt()); 

        int[] result = (int[]) c.readObject();

        System.out.print("Factors: ");
        for (int x : result) {
            System.out.print(x + " ");
        }

        curtask.end();
    }
}