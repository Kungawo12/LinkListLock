import java.util.Random;
import lists.CoarseList;

public class TestCoarseList {
    public static void main(String[] args) {
        CoarseList<Integer> list = new CoarseList<>();
        long startTime = System.currentTimeMillis();
    
       //insertion phase
        Thread[]threads = new Thread[Constants.NUM_THREADS];
        for (int i = 0; i < Constants.NUM_THREADS; i++) {
            threads[i] = new Thread(() -> {
                Random rand = new Random();
                for (int j = 0; j < Constants.Insertions_per_thread; j++) {
                    int num = rand.nextInt(Constants.Range) + 1; 
                    list.add(num);
                }
            });
            threads[i].start();
        }
        for(Thread t: threads){
            try {
                t.join();
            } catch (Exception e) {
            e.printStackTrace();
            }
        }


        Thread[] lookupThreads = new Thread[Constants.NUM_THREADS];
        for (int i = 0; i < Constants.NUM_THREADS; i++) {
            lookupThreads[i] = new Thread(() -> {
                Random rand = new Random();
                for (int j = 0; j < Constants.Lookups_per_thread; j++) {
                    int num = rand.nextInt(Constants.Range) + 1;
                    list.contains(num);
                }
            });
            lookupThreads[i].start();
        }
        for(Thread t: lookupThreads){
            try {
                t.join();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        long endTime = System.currentTimeMillis();
        System.out.println("CoarseList total time: " + (endTime - startTime) + " ms");
    }
}
