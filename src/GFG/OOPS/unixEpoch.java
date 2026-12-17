package GFG.OOPS;

import java.util.Date;

class unixEpochh {
    public java.util.Date dateCreated;
    public unixEpochh(){
        dateCreated=new java.util.Date();
    }
}
public class unixEpoch{
        public static void main(){
            unixEpochh ue = new unixEpochh();
            System.out.println(System.currentTimeMillis());
            System.out.println(ue.dateCreated);
            System.out.println(System.currentTimeMillis());
            System.out.println(System.nanoTime());

        }
}
