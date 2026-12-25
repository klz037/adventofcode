public class HelloWorld {
   public static void main(String[] args) {
      // a^b^b = a property//int data = 0xa4e5797;

      long table = 0x647257206F6C6548L; long idx = 0b111_010_110_011_101_100_011_010_010_001_000_000L;
      for (int i=0; i<11; i++){
         System.out.print((char) ((table>> (((idx >>> 3)&7) << 3)) & 0xFF));
         idx >>>=3;
      }
   } 
}
