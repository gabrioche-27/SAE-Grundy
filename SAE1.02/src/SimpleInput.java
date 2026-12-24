// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class SimpleInput {
   static final String STRING_TITLE = "Enter a String";
   static final String CHAR_TITLE = "Enter a char";
   static final String INT_TITLE = "Enter an int";
   static final String BOOLEAN_TITLE = "Select True or False";
   static final String FLOAT_TITLE = "Enter a float";
   static final String TRUE = "True";
   static final String FALSE = "False";
   static final String EMPTY_STRING = "";
   static Scanner sc;

   public SimpleInput() {
   }

   public static String getString(String var0) {
      System.out.print(var0);
      sc.hasNext();

      String var1;
      for(var1 = sc.nextLine(); var1.length() == 0; var1 = sc.nextLine()) {
      }

      return var1;
   }

   public static char getChar(String var0) {
      System.out.print(var0);
      sc.hasNext();
      String var1 = sc.nextLine();
      if (var1.length() != 1) {
         var1 = sc.nextLine();
      }

      while(var1.length() != 1) {
         System.out.print(var0);
         var1 = sc.nextLine();
      }

      return var1.charAt(0);
   }

   public static boolean getBoolean(String var0) {
      boolean var1 = false;
      boolean var2 = false;

      while(!var2) {
         try {
            var2 = true;
            System.out.print(var0);
            sc.hasNext();
            var1 = sc.nextBoolean();
         } catch (InputMismatchException var4) {
            var2 = false;
            sc.nextLine();
         }
      }

      return var1;
   }

   public static int getInt(String var0) {
      int var1 = 0;
      boolean var2 = false;

      while(!var2) {
         try {
            var2 = true;
            System.out.print(var0);
            sc.hasNext();
            var1 = sc.nextInt();
         } catch (InputMismatchException var4) {
            var2 = false;
            System.out.println("java.util.InputMismatchException exception");
            sc.nextLine();
         }
      }

      return var1;
   }

   public static float getFloat(String var0) {
      float var1 = 0.0F;
      boolean var2 = false;

      while(!var2) {
         try {
            var2 = true;
            System.out.print(var0);
            sc.hasNext();
            var1 = sc.nextFloat();
         } catch (InputMismatchException var4) {
            var2 = false;
            sc.nextLine();
         }
      }

      return var1;
   }

   public static double getDouble(String var0) {
      double var1 = (double)0.0F;
      sc.useLocale(Locale.ENGLISH);
      boolean var3 = false;

      while(!var3) {
         try {
            var3 = true;
            System.out.print(var0);
            var1 = sc.nextDouble();
         } catch (InputMismatchException var5) {
            var3 = false;
            sc.nextLine();
         }
      }

      return var1;
   }

   static {
      sc = new Scanner(System.in);
   }
}