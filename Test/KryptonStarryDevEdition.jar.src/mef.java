import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_11280;
import org.joml.Matrix4f;

public class mef {
  public static int aa;
  
  public static ad vfy;
  
  public static class_11280 gq;
  
  public static void axww() {
    gq.method_71100();
  }
  
  public static GpuBufferSlice ukx(Matrix4f paramMatrix4f1, Matrix4f paramMatrix4f2) {
    vfy.zl = paramMatrix4f1;
    vfy.vtb = paramMatrix4f2;
    return gq.method_71102(vfy);
  }
  
  static {
    // Byte code:
    //   0: new com/mojang/blaze3d/buffers/Std140SizeCalculator
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: invokevirtual putMat4f : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   10: invokevirtual putMat4f : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   13: invokevirtual get : ()I
    //   16: putstatic mef.aa : I
    //   19: new ad
    //   22: dup
    //   23: invokespecial <init> : ()V
    //   26: putstatic mef.vfy : Lad;
    //   29: new net/minecraft/class_11280
    //   32: dup
    //   33: ldc -1264209631
    //   35: ldc 123666535
    //   37: dup_x1
    //   38: iand
    //   39: ishl
    //   40: iconst_0
    //   41: ior
    //   42: ldc -1589585903
    //   44: iand
    //   45: new java/lang/StringBuilder
    //   48: dup
    //   49: ldc '⏽迾毾韾蟾鏾鿾퟽鯽퟽᯽믾菾럾퟽ﯾ俽ᏽ'
    //   51: invokespecial <init> : (Ljava/lang/String;)V
    //   54: swap
    //   55: ldc 1460640335
    //   57: ldc -1497457958
    //   59: iushr
    //   60: bipush #7
    //   62: ixor
    //   63: dup2
    //   64: if_icmpge -> 129
    //   67: pop
    //   68: dup2
    //   69: invokevirtual charAt : (I)C
    //   72: dup
    //   73: ldc 65472
    //   75: iand
    //   76: bipush #6
    //   78: ishr
    //   79: swap
    //   80: bipush #10
    //   82: ishl
    //   83: ior
    //   84: dup
    //   85: ldc 65520
    //   87: iand
    //   88: iconst_4
    //   89: ishr
    //   90: swap
    //   91: bipush #12
    //   93: ishl
    //   94: ior
    //   95: bipush #62
    //   97: ixor
    //   98: bipush #38
    //   100: isub
    //   101: sipush #251
    //   104: iadd
    //   105: i2c
    //   106: dup
    //   107: dup2_x2
    //   108: pop2
    //   109: dup2_x2
    //   110: dup2_x1
    //   111: pop2
    //   112: invokevirtual setCharAt : (IC)V
    //   115: pop
    //   116: ldc -577233956
    //   118: dup
    //   119: ishr
    //   120: iconst_1
    //   121: ior
    //   122: iconst_3
    //   123: iand
    //   124: iadd
    //   125: swap
    //   126: goto -> 54
    //   129: pop2
    //   130: invokevirtual toString : ()Ljava/lang/String;
    //   133: getstatic mef.aa : I
    //   136: sipush #512
    //   139: invokespecial <init> : (Ljava/lang/String;II)V
    //   142: putstatic mef.gq : Lnet/minecraft/class_11280;
    //   145: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\mef.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */