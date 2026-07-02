void main(String[] args) {
    Scanner scanner=new Scanner(System.in);
    int choice;
    do
    {
        System.out.println("Area Calculator Menu");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");
        System.out.println("4. Square");
        System.out.println("5. Exit");
        System.out.println("Select an Option");
        choice=scanner.nextInt();

        switch(choice)
        {
            case 1:
                System.out.println("Enter Radius");
                int num1=scanner.nextInt();
                int num2=314;
                int num3=num1*num1*num2;
                int result=num3/100;
                System.out.println("Area of Circle="+result);
                break;


            case 2:
                System.out.println("Enter Length");
                int num4=scanner.nextInt();
                System.out.println("Enter Width");
                int num5=scanner.nextInt();
                int result2=num4*num5;
                System.out.println("Area of Rectangle="+result2);
                break;

            case 3:
                System.out.println("Enter Base");
                int num6=scanner.nextInt();
                System.out.println("Enter Height");
                int num7=scanner.nextInt();
                int num8=num6*num7;
                int result3=num8/2;
                System.out.println("Area of Triangle="+result3);
                break;

            case 4:
                System.out.println("Enter Side");
                int num9=scanner.nextInt();
                int result4=num9*num9;
                System.out.println("Area of Square="+result4);
                break;

            case 5:
                System.out.println("Exiting Application");
                break;

            default:
                System.out.println("Invalid Selection");
                break;
        }

    }while(choice!=5);
}