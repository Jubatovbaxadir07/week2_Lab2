void main(){
    //Problem 1
//    Scanner input = new Scanner(System.in);
//    System.out.print("How many cappuccinos: ");
//    double cap = input.nextDouble();
//    System.out.print("How many muffins: ");
//    double muf = input.nextDouble();
//    double price = (cap*4.5+muf*3.0)*1.08+5.0;
//    System.out.printf("Grand total: $%.2f", price );

    //Problem 2
//    Scanner input = new Scanner(System.in);
//    System.out.print("Distance: ");
//    double dis = input.nextDouble();
//    double fuel = (dis/100.0)*8.5;
//    System.out.println("Fuel needed: " + fuel + " liters");
//    System.out.println("Total cost: " + fuel*12500 + " UZS");

    //Problem 3
//    Scanner input = new Scanner(System.in);
//    System.out.print("Seconds: ");
//    int sec = input.nextInt();
//    System.out.println(sec/3600 + " Hours " + (sec%3600)/60 + " minutes " + sec%60 + " seconds");

    //Problem 4
//    Scanner input = new Scanner(System.in);
//    System.out.print("How old are you?: ");
//    int age = input.nextInt();
//    if (age>=0 && age<=12) System.out.println("Ticket Price: $7");
//    else if (age>=13 && age<=17) System.out.println("Ticket Price: $10");
//    else if (age>=18 && age<=64) System.out.println("Ticket Price: $15");
//    else if (age>=65) System.out.println("Ticket Price: $10");
//    else System.out.println("Dude that's impossible");

    //Problem 5
//    Scanner input = new Scanner(System.in);
//    System.out.print("Year: ");
//    int age = input.nextInt();
//    if (age%400 == 0) System.out.println("That's Leap Year");
//    else if (age%4 == 0 && age%100 != 0) System.out.println("That's Leap Year");
//    else System.out.println("Nahh It's not");

    //Problem 6
//    Scanner input = new Scanner(System.in);
//    System.out.print("Weight: ");
//    double w = input.nextDouble();
//    if (w>=0 && w<2) System.out.println("Shipping cost: $5.00");
//    else if (w>=2 && w<10) System.out.println("Shipping cost: $10.00");
//    else if (w>=10) {
//        double w1 = 2*w-10;
//        System.out.printf("Shipping cost: $%.2f", w1);
//    }
//    else System.out.println("Dude come on");

    //problem 7
//    int pin = 1234;
//    int attempt = 0;
//    for (int i = 0; i<3; i++) {
//    Scanner input = new Scanner(System.in);
//    System.out.print("pin: ");
//    int age = input.nextInt();
//    if (age == pin) {
//        System.out.println("Access Granted");
//        break;
//    }
//    else if (i == 2) {
//        attempt++;
//        break;
//    }
//    else System.out.println("Try again");
//    attempt++;
//    }
//    if (attempt == 3) System.out.println("Account Locked");

    //problem 8
//    Scanner input = new Scanner(System.in);
//    System.out.print("Population: ");
//    int age = input.nextInt();
//    System.out.print("What u expect?: ");
//    int age2 = input.nextInt();
//    int year = 0;
//    while (age<age2) {
//        year++;
//        age += age*0.05;
//        System.out.println("Year " + year + ": " + age);
//    }
//    System.out.println("It will take " + year + " years to reach " + age2);

    //Problem 9
//    Scanner input = new Scanner(System.in);
//    System.out.print("Until?: ");
//    int age = input.nextInt();
//    for (int i = 1; i<=age; i++) {
//        if (i%3==0 && i%5==0) System.out.print("FizzBuzz, ");
//        else if (i%3==0) System.out.print("Fizz, ");
//        else if (i%5==0) System.out.print("Buzz, ");
//        else System.out.print(i + ", ");
//        if (i%10==0) System.out.print("\n");
//    }

    //problem 10
//    Scanner input = new Scanner(System.in);
//    System.out.print("Year: ");
//    int age = input.nextInt();
//    System.out.print("Deposit: ");
//    double age2 = input.nextDouble();
//    System.out.print("Percent: ");
//    double age3 = input.nextDouble();
//    int year = 0;
//    for (int i = 0; i < age; i++) {
//        year++;
//        age2 += age2*(age3/100);
//        System.out.printf("Year " + year + ": $%.2f%n", age2);
//    }
}