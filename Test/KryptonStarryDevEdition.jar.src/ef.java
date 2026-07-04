/*    */ import java.nio.charset.StandardCharsets;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ef
/*    */ {
/*    */   public static byte[] wvd(bmc parambmc, byte[]... paramVarArgs) {
/*  8 */     int i = 0;
/*  9 */     if (paramVarArgs != null) {
/* 10 */       for (byte[] arrayOfByte1 : paramVarArgs) {
/* 11 */         i += (arrayOfByte1 == null) ? 0 : arrayOfByte1.length;
/*    */       }
/*    */     }
/* 14 */     byte[] arrayOfByte = new byte[i];
/* 15 */     int j = 0;
/* 16 */     if (paramVarArgs != null)
/* 17 */       for (byte[] arrayOfByte1 : paramVarArgs) {
/* 18 */         if (arrayOfByte1 != null) {
/*    */ 
/*    */           
/* 21 */           System.arraycopy(arrayOfByte1, 0, arrayOfByte, j, arrayOfByte1.length);
/* 22 */           j += arrayOfByte1.length;
/*    */         } 
/*    */       }  
/* 25 */     return arrayOfByte;
/*    */   }
/*    */   
/*    */   public static byte[] fjp(String paramString) {
/* 29 */     return (paramString == null) ? new byte[0] : paramString.getBytes(StandardCharsets.UTF_8);
/*    */   }
/*    */   
/*    */   public static bmc ezo(byte[] paramArrayOfbyte, long paramLong) {
/* 33 */     return bmc.VALUE;
/*    */   }
/*    */   
/*    */   public static String qbph(byte[] paramArrayOfbyte, int paramInt, long paramLong) {
/* 37 */     if (paramArrayOfbyte == null) {
/* 38 */       return "";
/*    */     }
/* 40 */     int i = Math.max(0, Math.min(paramInt, paramArrayOfbyte.length));
/* 41 */     return new String(paramArrayOfbyte, i, paramArrayOfbyte.length - i, StandardCharsets.UTF_8);
/*    */   }
/*    */   
/*    */   public static String icr(byte[] paramArrayOfbyte, int paramInt1, int paramInt2, long paramLong) {
/* 45 */     if (paramArrayOfbyte == null) {
/* 46 */       return "";
/*    */     }
/* 48 */     int i = Math.max(0, Math.min(paramInt1, paramArrayOfbyte.length));
/* 49 */     int j = Math.max(0, Math.min(paramInt2, paramArrayOfbyte.length - i));
/* 50 */     return new String(paramArrayOfbyte, i, j, StandardCharsets.UTF_8);
/*    */   }
/*    */   
/*    */   public static String rku(byte[] paramArrayOfbyte, int[] paramArrayOfint, int paramInt) {
/* 54 */     return (paramArrayOfbyte == null) ? "" : new String(paramArrayOfbyte, StandardCharsets.UTF_8);
/*    */   }
/*    */   
/*    */   static void cbq(long paramLong) {}
/*    */   
/*    */   public void __jnt__init__4027283382148594292__() {}
/*    */   
/*    */   public static void guard() {}
/*    */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ef.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */