class Expressions
  {
    public static void main(String[] args)
    {
      int a=10,b=10;

      //1.Arithmetic operations
      System.out.printl("Addition:",+(a+b));
      System.out.printl("Subtraction:",+(a-b));
      System.out.printl("Multiplication:",+(a*b));
      System.out.printl("Divison:",+(a/b));
      System.out.printl("Modulus:",+(a%b));

      //2.Operator precendence
      int result=a+b*2;
      System.out.println("Precendence:"+result);

      //3.comparative/relational operators
        System.out.printl("a==b:"+(a==b));
        System.out.printl("a!=b:"+(a!=b));
        System.out.printl("a>b:"+(a>b));
        System.out.printl("a<b:"+(a<b));
        System.out.printl("a>=b:"+(a>=b));
        System.out.printl("a<=b:"+(a<=b));

      //4.Expressions
      int sum=a+b;
      int multiply=a*b;

      System.out.println("sum expressions:"+sum);
      System.out.printl("Multiply expression:"+multiply);

      //5.unary operators 
      int x=10;
      System.out.printl("Increment:"+(++X));
      System.out.printl("Decrement:"+(--X));
      System.out.printl("unary minus:"+(-X));

      //6.Binary operators
      int c=10;
      System.out.println("Binary addition:"+c);

    }
  }
      
       
