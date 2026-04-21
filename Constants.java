public class Constants {
    public static final int NUM_THREADS = 4;
    public static final int TOTAL_INSERTIONS = 800000;
    public static final int Insertions_per_thread = TOTAL_INSERTIONS / NUM_THREADS;
    public static final int Total_lookups = 1000000;
    public static final int Lookups_per_thread = Total_lookups / NUM_THREADS;
    public static final int Range= 100000;
}
