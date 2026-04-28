// Source code is decompiled from a .class file using FernFlower decompiler.
class BankMandiri extends Bank {
   BankMandiri() {
      super("Mandiri");
   }

   void sukuBunga() {
      System.out.println("Suku bunga Bank Mandiri adalah 3.8%");
   }

   void transferUang(int var1, String var2, String var3) {
      System.out.println("Transfer melalui Bank Mandiri");
      super.transferUang(var1, var2, var3);
   }
}
