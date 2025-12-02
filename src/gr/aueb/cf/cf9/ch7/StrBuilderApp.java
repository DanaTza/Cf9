package gr.aueb.cf.cf9.ch7;

public class StrBuilderApp {
    public static void main(String[] args) {
        String concatStr = "";
        long timeStart =0L;
        long timeEnd = 0L;
        double elapsedTime =0.0;


        timeStart = System.currentTimeMillis();

        for (int i = 1; i <= 15_000; i++) {
            concatStr = concatStr + i;

        }
        timeEnd = System.currentTimeMillis();
        elapsedTime  = (timeEnd -timeStart) / 1000.0;
        System.out.println("Elapsed time :" + elapsedTime + "seconds");


        // string builder
        StringBuilder sb = new StringBuilder();
        timeStart = System.currentTimeMillis();

        for (int i = 1; i <= 15_000; i++) {
            sb.append(i);

        }
        timeEnd = System.currentTimeMillis();
        elapsedTime  = (timeEnd -timeStart) / 1000.0;
        System.out.println("Elapsed time :" + elapsedTime + "seconds");
    }
}
