import java.util.*;

class stringX
{
    public String Update(String str)
    {

        char Arr[] = str.toCharArray();

        Arr[0] = '_';

    
        return new String(Arr);

    }
}

class program253
{
    public static void main(String A[])
    {
    
        Scanner scanobj = new Scanner(System.in);

        System.out.println("Enter the string : ");

        String sobj = scanobj.nextLine();

        stringX strobj = new stringX();
        
        sobj = strobj.Update(sobj);             

        System.out.println(" Updated string is : "+sobj);
    
    }
}