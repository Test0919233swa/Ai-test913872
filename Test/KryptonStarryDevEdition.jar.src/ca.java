import com.mojang.blaze3d.buffers.GpuBufferSlice;
import net.minecraft.class_11280;

public class ca {
  public static int aa;
  
  public static wwb vs;
  
  public static class_11280 gq;
  
  public static void kz() {
    gq.method_71100();
  }
  
  public static GpuBufferSlice kh(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6, float paramFloat7, float paramFloat8, float paramFloat9, float paramFloat10, float paramFloat11) {
    vs.sto = paramFloat1;
    vs.wo = paramFloat2;
    vs.ljs = paramFloat3;
    vs.gdj = paramFloat4;
    vs.amx = paramFloat5;
    vs.gwt = paramFloat6;
    vs.ifj = paramFloat7;
    vs.agn = paramFloat8;
    vs.cju = paramFloat9;
    vs.hml = paramFloat10;
    vs.mhf = paramFloat11;
    return gq.method_71102(vs);
  }
  
  static {
    // Byte code:
    //   0: new com/mojang/blaze3d/buffers/Std140SizeCalculator
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: invokevirtual putVec4 : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   10: invokevirtual putVec4 : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   13: invokevirtual putVec4 : ()Lcom/mojang/blaze3d/buffers/Std140SizeCalculator;
    //   16: invokevirtual get : ()I
    //   19: putstatic ca.aa : I
    //   22: new wwb
    //   25: dup
    //   26: invokespecial <init> : ()V
    //   29: putstatic ca.vs : Lwwb;
    //   32: new net/minecraft/class_11280
    //   35: dup
    //   36: ldc -562140374
    //   38: ldc -685725750
    //   40: imul
    //   41: ldc -1293355740
    //   43: ixor
    //   44: new java/lang/StringBuilder
    //   47: dup
    //   48: ldc 'ⷠㅠ㓠だ⹠㯠㭠ᡠ᫠ᡠ⥠㩠⻠ㅠ⇠㣠㫠だ㩠㛠ᡠỠ⥠⯠'
    //   50: invokespecial <init> : (Ljava/lang/String;)V
    //   53: swap
    //   54: ldc -1520502491
    //   56: dup
    //   57: iushr
    //   58: bipush #24
    //   60: ior
    //   61: ldc 978387004
    //   63: iand
    //   64: dup2
    //   65: if_icmpge -> 141
    //   68: pop
    //   69: dup2
    //   70: invokevirtual charAt : (I)C
    //   73: dup
    //   74: ldc 65520
    //   76: iand
    //   77: iconst_4
    //   78: ishr
    //   79: swap
    //   80: bipush #12
    //   82: ishl
    //   83: ior
    //   84: bipush #27
    //   86: iadd
    //   87: sipush #161
    //   90: ixor
    //   91: dup
    //   92: ldc 65535
    //   94: iand
    //   95: iconst_0
    //   96: ishr
    //   97: swap
    //   98: bipush #16
    //   100: ishl
    //   101: ior
    //   102: dup
    //   103: ldc 65528
    //   105: iand
    //   106: iconst_3
    //   107: ishr
    //   108: swap
    //   109: bipush #13
    //   111: ishl
    //   112: ior
    //   113: i2c
    //   114: dup
    //   115: dup2_x2
    //   116: pop2
    //   117: dup2_x2
    //   118: dup2_x1
    //   119: pop2
    //   120: invokevirtual setCharAt : (IC)V
    //   123: pop
    //   124: ldc 86700752
    //   126: ldc -1463371047
    //   128: dup2
    //   129: ixor
    //   130: isub
    //   131: iushr
    //   132: sipush #1323
    //   135: ixor
    //   136: iadd
    //   137: swap
    //   138: goto -> 53
    //   141: pop2
    //   142: invokevirtual toString : ()Ljava/lang/String;
    //   145: getstatic ca.aa : I
    //   148: sipush #256
    //   151: invokespecial <init> : (Ljava/lang/String;II)V
    //   154: putstatic ca.gq : Lnet/minecraft/class_11280;
    //   157: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ca.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */