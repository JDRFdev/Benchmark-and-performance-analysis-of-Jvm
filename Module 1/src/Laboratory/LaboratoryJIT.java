package Laboratory;

public class LaboratoryJIT {

    public static void heavytask(){
        long con=0;
        for (int i=0;i<12000;i++) {
            if(i % 2==0){
                ++con;
            }
        }
        System.out.println(con);
    }

    public static long toAdd(int limit){
        long num=0;
        for (int i=0;i<limit;i++) {
            num+=i;
        }
        return num;
    }
    public long clean(){
        long test=21;
        return test;
    }
    public Long tash(){
        Long test=new Long(521);
        return test;
    }
}
