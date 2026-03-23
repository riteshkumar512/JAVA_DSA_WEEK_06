package Lecture_11;

public class Time_and_Space_Complexity {
    public static void main(String[] args) {
        //Experimental way
        long start=System.currentTimeMillis();
        for (int i = 0; i < 1000_000; i++) {

        }
        long end=System.currentTimeMillis();
        System.out.println(end-start);
    }
}
