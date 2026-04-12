import Laboratory.LaboratoryJIT;


public class Main {
    public static void main(String[] args) {
        int con=0;
        while (con<1000000){
            LaboratoryJIT.heavytask();
            ++con;
        }
    }
}