import Laboratory.LaboratoryJIT;


public class Main {
    //-Xlog:gc*:file=log_practica_gc.log:time,uptime,level,tags -Xms512m -Xmx512m for methods clean and tash
    //-XX:+PrintCompilation for method to_Add
    public static void main(String[] args) {
        /*
        int con=0;
        while (con<1000000){
            LaboratoryJIT.heavytask();
            ++con;
        }

        long start_cold=System.nanoTime();
        long r1=LaboratoryJIT.toAdd(1000);
        long end_cold=System.nanoTime();
        System.out.println("Time cold: "+(end_cold-start_cold)+" ns");
        long r2=0;
        for (int i=0;i<100000;i++){
            r2=LaboratoryJIT.toAdd(i%1000);
        }
        long start_hot=System.nanoTime();
        long r3= LaboratoryJIT.toAdd(2000);
        long end_hot=System.nanoTime();
        System.out.println("Time hot: "+(end_hot-start_hot)+" ns");

         */

        for (int i=0;i<100000;i++){
            System.out.println(LaboratoryJIT.clean());
        }
        /*
        for (int i=0;i<10000000;i++){
            System.out.println(LaboratoryJIT.tash());
        }
        */

    }
    }
