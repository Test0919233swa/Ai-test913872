import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_11280;

public class mq {
  public static int aa;
  
  public static vd ec;
  
  public static class_11280 gq;
  
  public static void tw() {
    gq.method_71100();
  }
  
  public static GpuBufferSlice ta(float paramFloat1, float paramFloat2, float paramFloat3) {
    ec.vbqg = paramFloat1;
    ec.dsl = paramFloat2;
    ec.reo = paramFloat3;
    return gq.method_71102(ec);
  }
  
  static {
    // Byte code:
    //   0: new com/mojang/blaze3d/buffers/Std140SizeCalculator
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: invokevirtual putVec2 : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   10: invokevirtual putFloat : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   13: invokevirtual get : ()I
    //   16: putstatic mq.aa : I
    //   19: new vd
    //   22: dup
    //   23: invokespecial <init> : ()V
    //   26: putstatic mq.ec : Lvd;
    //   29: new net/minecraft/class_11280
    //   32: dup
    //   33: ldc 315980032
    //   35: ldc -400177839
    //   37: ior
    //   38: iconst_0
    //   39: ior
    //   40: ldc 84410498
    //   42: iand
    //   43: new java/lang/StringBuilder
    //   46: dup
    //   47: ldc '੪ࣺॊࣚࠚު޺௚ஊ௚৺ޚࠊࣺ௚ਊ৺প'
    //   49: invokespecial <init> : (Ljava/lang/String;)V
    //   52: swap
    //   53: ldc -1117020428
    //   55: ldc 1657895582
    //   57: dup_x1
    //   58: ior
    //   59: iand
    //   60: iconst_0
    //   61: ior
    //   62: ldc -2127789709
    //   64: iand
    //   65: dup2
    //   66: if_icmpge -> 127
    //   69: pop
    //   70: dup2
    //   71: invokevirtual charAt : (I)C
    //   74: sipush #131
    //   77: ixor
    //   78: sipush #246
    //   81: ixor
    //   82: sipush #177
    //   85: iadd
    //   86: dup
    //   87: ldc 65520
    //   89: iand
    //   90: iconst_4
    //   91: ishr
    //   92: swap
    //   93: bipush #12
    //   95: ishl
    //   96: ior
    //   97: sipush #230
    //   100: ixor
    //   101: i2c
    //   102: dup
    //   103: dup2_x2
    //   104: pop2
    //   105: dup2_x2
    //   106: dup2_x1
    //   107: pop2
    //   108: invokevirtual setCharAt : (IC)V
    //   111: pop
    //   112: ldc -740656071
    //   114: ldc 932787073
    //   116: imul
    //   117: iconst_0
    //   118: ior
    //   119: ldc 587336773
    //   121: iand
    //   122: iadd
    //   123: swap
    //   124: goto -> 52
    //   127: pop2
    //   128: invokevirtual toString : ()Ljava/lang/String;
    //   131: getstatic mq.aa : I
    //   134: bipush #64
    //   136: invokespecial <init> : (Ljava/lang/String;II)V
    //   139: putstatic mq.gq : Lnet/minecraft/class_11280;
    //   142: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\mq.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */