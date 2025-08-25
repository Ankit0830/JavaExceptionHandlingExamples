package exceptionhandling;

public class ExceptionHandling 
{
   
    public static void main(String[] args) 
    {
        int a,b,c;
        try         //Using only try and catch block
        {
            a=10;
            b=5;
            c=a/b;
            System.out.println(c);
            System.out.println("Program Executed: ");
            System.out.println("Bye.");
        }
        catch(ArithmeticException e)
        {
            System.out.println("Division by Zero: "+e);
        }
        
        try             //Example of Nested try and catch block
        {
            int A[] = {10, 0, 2,5};
            
            try
            {
                int r;
                r = A[0]/A[1];
                System.out.println(r);
            }
            catch(ArithmeticException e)
            {
                System.out.println(e);
            }
            
            System.out.println(A[10]);    
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e);
        }
        finally
        {
            System.out.println("Finally is alwoays executed :");
            System.out.println("This Is Example of Nested try and catch block as well as finally block :");
            
        }

    }
    
}
