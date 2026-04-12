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

    public static void toAdd(){
        int num=0;
        int con=0;
        while (con>100){
            num+=1;
            ++con;
        }
    }
}
