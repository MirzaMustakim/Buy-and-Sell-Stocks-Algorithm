public class Binarytodecimal {
    
  // here we have to create the function that runs form binary to decimal over here 

  public static void BinarytoDecimal(int number){ // here we take the numbers
      int binary = number;
          int pow = 0;
           int Decno = 0;

                  while (binary > 0){     
                        int lastdigit = binary%10;  // from here we get binary data
                               Decno = Decno + lastdigit*(int)(Math.pow(2, pow));                                
                                     pow++;
                                       binary = binary/10;                          
                  }
                        System.out.println("Decimal number = " + Decno);
  }
      public static void main(String[] args) {
         BinarytoDecimal(111);
      }
}
