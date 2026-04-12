import Laboratory.LaboratoryJIT;


public class Main {
    public static void main(String[] args) {
        /*
        int con=0;
        while (con<1000000){
            LaboratoryJIT.heavytask();
            ++con;
        }
         */
        long start_cold=System.nanoTime();
        LaboratoryJIT.toAdd();
        long end_cold=System.nanoTime();
        System.out.println("Time cold: "+(end_cold-start_cold)+" ns");
        int con=0;
        while (con<1000000){
            LaboratoryJIT.toAdd();
            ++con;
        }
        long start_hot=System.nanoTime();
        LaboratoryJIT.toAdd();
        long end_hot=System.nanoTime();
        System.out.println("Time cold: "+(end_hot-start_hot)+" ns");
    }
}