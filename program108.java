import java.util.*;

class ArrayX
{
    private int Arr[];
    private int iSize;
    
    public ArrayX(int iNo)
    {
        System.out.println("Inside counstruction");

        iSize = iNo;
        Arr = new int[iSize];
    }

    public void Accept()
    {
        Scanner sobj = new Scanner(System.in);

        int i = 0;

        System.out.println("Enter the elements of the array : ");

        for(i = 0; i<Arr.length; i++)
        {
            Arr[i] = sobj.nextInt();
        }
    }

    public void Display()
    {
        System.out.println("Elements of the array is : ");

        int i = 0;

        for(i = 0; i<Arr.length; i++)
        {
            System.out.println(Arr[i]);
        }
    }

    public float Average()
    {
        int i = 0, iSum = 0;

        for(i = 0; i<Arr.length; i++)
        {
            iSum = iSum + Arr[i];
        }

        return (iSum / iSize);
    }
}

class program108
{
    public static void main(String A[])
    {
        float fRet = 0;

        ArrayX aobj1 = new ArrayX(4);
        aobj1.Accept();
        aobj1.Display();

        fRet = aobj1.Average();

        System.out.println("Average is : "+fRet);

        
    }
}