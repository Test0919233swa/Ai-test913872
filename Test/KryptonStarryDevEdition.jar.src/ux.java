import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_11280;

public class ux {
  public static int aa;
  
  public static iys gzz;
  
  public static class_11280 gq;
  
  public static void ny() {
    gq.method_71100();
  }
  
  public static GpuBufferSlice cgk(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, pw parampw1, pw parampw2, pw parampw3, float paramFloat9, float paramFloat10, float paramFloat11, boolean paramBoolean) {
    gzz.sto = paramFloat1;
    gzz.wo = paramFloat2;
    gzz.ljs = paramFloat3;
    gzz.gdj = paramFloat4;
    gzz.amx = paramFloat5;
    gzz.gwt = paramFloat6;
    gzz.ifj = paramFloat7;
    gzz.agn = paramFloat8;
    gzz.sji = parampw1;
    gzz.rax = parampw2;
    gzz.tgl = parampw3;
    gzz.ga = paramFloat9;
    gzz.cju = paramFloat10;
    gzz.hml = paramFloat11;
    gzz.hua = paramBoolean ? 1.0F : 0.0F;
    return gq.method_71102(gzz);
  }
  
  static {
    // Byte code:
    //   0: new com/mojang/blaze3d/buffers/Std140SizeCalculator
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: invokevirtual putVec4 : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   10: invokevirtual putVec4 : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   13: invokevirtual putVec4 : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   16: invokevirtual putVec4 : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   19: invokevirtual putVec4 : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   22: invokevirtual putVec4 : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   25: invokevirtual get : ()I
    //   28: putstatic ux.aa : I
    //   31: new iys
    //   34: dup
    //   35: invokespecial <init> : ()V
    //   38: putstatic ux.gzz : Liys;
    //   41: new net/minecraft/class_11280
    //   44: dup
    //   45: ldc 1300773025
    //   47: dup
    //   48: isub
    //   49: iconst_0
    //   50: ior
    //   51: ldc -1246660922
    //   53: iand
    //   54: new java/lang/StringBuilder
    //   57: dup
    //   58: ldc 'ｼﾕﾮﾗﾫﾐﾑｇｒｇｸﾓﾆﾔﾔｇﾊ･ｰ'
    //   60: invokespecial <init> : (Ljava/lang/String;)V
    //   63: swap
    //   64: ldc 1060621718
    //   66: ldc -1445296142
    //   68: ior
    //   69: bipush #19
    //   71: ior
    //   72: sipush #8219
    //   75: iand
    //   76: dup2
    //   77: if_icmpge -> 135
    //   80: pop
    //   81: dup2
    //   82: invokevirtual charAt : (I)C
    //   85: bipush #11
    //   87: ixor
    //   88: dup
    //   89: ldc 65535
    //   91: iand
    //   92: iconst_0
    //   93: ishr
    //   94: swap
    //   95: bipush #16
    //   97: ishl
    //   98: ior
    //   99: sipush #219
    //   102: iadd
    //   103: bipush #100
    //   105: isub
    //   106: bipush #93
    //   108: iadd
    //   109: i2c
    //   110: dup
    //   111: dup2_x2
    //   112: pop2
    //   113: dup2_x2
    //   114: dup2_x1
    //   115: pop2
    //   116: invokevirtual setCharAt : (IC)V
    //   119: pop
    //   120: ldc -1561149276
    //   122: ldc -986907165
    //   124: ishl
    //   125: iconst_1
    //   126: ior
    //   127: ldc -1603747705
    //   129: iand
    //   130: iadd
    //   131: swap
    //   132: goto -> 63
    //   135: pop2
    //   136: invokevirtual toString : ()Ljava/lang/String;
    //   139: getstatic ux.aa : I
    //   142: sipush #256
    //   145: invokespecial <init> : (Ljava/lang/String;II)V
    //   148: putstatic ux.gq : Lnet/minecraft/class_11280;
    //   151: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar\\ux.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */