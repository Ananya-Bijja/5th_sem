import java.util.Scanner;

class Subnetting{
    static long iptoInt(String ip){
        String parts[]=ip.split("\\.");
        long a=Long.parseLong(parts[0]);
        long b=Long.parseLong(parts[1]);
        long c=Long.parseLong(parts[2]);
        long d=Long.parseLong(parts[3]);
        return (a<<24)|(b<<16)|(c<<8)|d;
    }
    static String inttoip(Long ip){
        return ((ip>>24)&0xFF )+"."+((ip>>16)&0xFF )+"."+((ip>>8)&0xFF )+"."+((ip)&0xFF );
    }
    static long calculateSubnetMask(int prefix){
        if(prefix==0) return 0;
        return ((~((1<<(32-prefix))-1))&0xFFFFFFFFL);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int n=sc.nextInt();

        int prefix=n;
        int newprefix=n+1;

        long ip=iptoInt(s);
        long mask=calculateSubnetMask(prefix);
        long newmask=calculateSubnetMask(newprefix);

        int hosts=(1<<(32-newprefix))-2;
        for(int i=0;i<2;i++){

            long subnetaddress=(ip&mask)|(long)i<<(32-newprefix);
            long broadcast=subnetaddress|(~newmask&0xFFFFFFFFL);

            long firsthost=subnetaddress+1;
            long last=broadcast-1;

            System.out.println(inttoip(subnetaddress));
            System.out.println(inttoip(broadcast));
            System.out.println(inttoip(firsthost));
            System.out.println(inttoip(last));
        }
    }
}