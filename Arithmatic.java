public class Arithmatic
{
    public static void main(String x[])
    {    
        System.out.printf("Give two numbers for arithmatic expressions :");
        float A=Float.parseFloat(x[0]);
        float B=Float.parseFloat(x[1]);

        float add=A+B;
        float mul=A*B;
        float div=A/B;
        float sub=A-B;
        float mod=A%B;
          
        System.out.printf("Two numbers for arithmatic expressions are %f and %f \n:",A,B);
       
        System.out.printf("Addition is %.2f + %.2f = %.2f\n",A,B,add);
        System.out.printf("Substraction is %.2f - %.2f = %.2f\n",A,B,sub);
        System.out.printf("Multiplication is %.2f * %.2f = %.2f\n",A,B,mul);
        System.out.printf("Division is %.2f / %.2f = %.2f\n",A,B,div);
        System.out.printf("Mod is %.2f %% %.2f = %.2f\n",A,B,mod);

    }
}