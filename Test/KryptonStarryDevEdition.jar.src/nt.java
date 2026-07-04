import java.util.Objects;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_9799;
import org.joml.Matrix4f;

public class nt implements cu {
  public static nt oei = new nt();
  
  public class_9799 zt = new class_9799(2048);
  
  public class_4597.class_4598 ody = class_4597.method_22991(this.zt);
  
  public class_4587 vtg = new class_4587();
  
  public Matrix4f bio = new Matrix4f();
  
  public double ix = 2.0D;
  
  public boolean suo;
  
  public boolean us;
  
  public double htv = 1.0D;
  
  public void oc(double paramDouble) {
    this.htv = paramDouble;
  }
  
  public double ua(String paramString, int paramInt, boolean paramBoolean) {
    if (paramString.isEmpty())
      return 0.0D; 
    if (paramInt != paramString.length())
      paramString = paramString.substring(0, paramInt); 
    return (((class_310)fa.lr).field_1772.method_1727(paramString) + (paramBoolean ? 1 : 0)) * this.ix;
  }
  
  public double nlr(boolean paramBoolean) {
    Objects.requireNonNull(((class_310)fa.lr).field_1772);
    return (9 + (paramBoolean ? 1 : 0)) * this.ix;
  }
  
  public void dk(double paramDouble, boolean paramBoolean1, boolean paramBoolean2) {
    // Byte code:
    //   0: aload_0
    //   1: getfield us : Z
    //   4: ifeq -> 115
    //   7: new java/lang/RuntimeException
    //   10: dup
    //   11: ldc -979322582
    //   13: ldc -592481633
    //   15: dup
    //   16: iushr
    //   17: iushr
    //   18: ldc 1657822357
    //   20: ixor
    //   21: new java/lang/StringBuilder
    //   24: dup
    //   25: ldc 'ʪ˶͊˖˒˒˶ʲ˦̢̲ʺ˦͊˲˦̺˦̺Ɋ˺˦˞˖͊ǢǖȂˮ˶˒˒˦˲Ȃ̲̞˖ˮ˦'
    //   27: invokespecial <init> : (Ljava/lang/String;)V
    //   30: swap
    //   31: ldc 1967316351
    //   33: ldc -1910624571
    //   35: ldc 453941913
    //   37: iand
    //   38: ishl
    //   39: bipush #32
    //   41: ior
    //   42: ldc 357057832
    //   44: iand
    //   45: dup2
    //   46: if_icmpge -> 107
    //   49: pop
    //   50: dup2
    //   51: invokevirtual charAt : (I)C
    //   54: sipush #140
    //   57: isub
    //   58: sipush #251
    //   61: ixor
    //   62: sipush #193
    //   65: ixor
    //   66: dup
    //   67: ldc 65532
    //   69: iand
    //   70: iconst_2
    //   71: ishr
    //   72: swap
    //   73: bipush #14
    //   75: ishl
    //   76: ior
    //   77: bipush #51
    //   79: isub
    //   80: i2c
    //   81: dup
    //   82: dup2_x2
    //   83: pop2
    //   84: dup2_x2
    //   85: dup2_x1
    //   86: pop2
    //   87: invokevirtual setCharAt : (IC)V
    //   90: pop
    //   91: ldc 1406192106
    //   93: ldc -1796271608
    //   95: dup2
    //   96: iushr
    //   97: ixor
    //   98: ixor
    //   99: ldc -949220566
    //   101: ixor
    //   102: iadd
    //   103: swap
    //   104: goto -> 30
    //   107: pop2
    //   108: invokevirtual toString : ()Ljava/lang/String;
    //   111: invokespecial <init> : (Ljava/lang/String;)V
    //   114: athrow
    //   115: aload_0
    //   116: dload_1
    //   117: ldc2_w 2.0
    //   120: dmul
    //   121: putfield ix : D
    //   124: aload_0
    //   125: iconst_1
    //   126: putfield us : Z
    //   129: return
  }
  
  public double jq(String paramString, double paramDouble1, double paramDouble2, pw parampw, boolean paramBoolean) {
    boolean bool = this.us;
    if (!bool)
      znx(); 
    paramDouble1 += 0.5D * this.ix;
    paramDouble2 += 0.5D * this.ix;
    int i = parampw.qg;
    parampw.qg = (int)(parampw.qg / 255.0D * this.htv * 255.0D);
    Matrix4f matrix4f = this.bio;
    if (this.suo) {
      this.vtg.method_22903();
      this.vtg.method_22905((float)this.ix, (float)this.ix, 1.0F);
      matrix4f = this.vtg.method_23760().method_23761();
    } 
    ((class_310)fa.lr).field_1772.method_27521(paramString, (float)(paramDouble1 / this.ix), (float)(paramDouble2 / this.ix), parampw.jrs(), paramBoolean, matrix4f, (class_4597)this.ody, class_327.class_6415.field_33993, 0, 15728880);
    double d = paramDouble1 / this.ix + ((class_310)fa.lr).field_1772.method_1727(paramString);
    if (this.suo)
      this.vtg.method_22909(); 
    parampw.qg = i;
    if (!bool)
      bj(); 
    return (d - 1.0D) * this.ix;
  }
  
  public boolean to() {
    return this.us;
  }
  
  public void bj() {
    // Byte code:
    //   0: aload_0
    //   1: getfield us : Z
    //   4: ifne -> 106
    //   7: new java/lang/RuntimeException
    //   10: dup
    //   11: ldc -1314499960
    //   13: ldc 531150995
    //   15: isub
    //   16: ldc -1845650955
    //   18: ixor
    //   19: new java/lang/StringBuilder
    //   22: dup
    //   23: ldc '?횘흘풘풘풘풘횘흘'
    //   25: invokespecial <init> : (Ljava/lang/String;)V
    //   28: swap
    //   29: ldc 1964645794
    //   31: dup
    //   32: iand
    //   33: bipush #56
    //   35: ior
    //   36: ldc -2147409796
    //   38: iand
    //   39: dup2
    //   40: if_icmpge -> 98
    //   43: pop
    //   44: dup2
    //   45: invokevirtual charAt : (I)C
    //   48: bipush #124
    //   50: ixor
    //   51: sipush #192
    //   54: iadd
    //   55: sipush #155
    //   58: iadd
    //   59: dup
    //   60: ldc 65472
    //   62: iand
    //   63: bipush #6
    //   65: ishr
    //   66: swap
    //   67: bipush #10
    //   69: ishl
    //   70: ior
    //   71: sipush #200
    //   74: iadd
    //   75: i2c
    //   76: dup
    //   77: dup2_x2
    //   78: pop2
    //   79: dup2_x2
    //   80: dup2_x1
    //   81: pop2
    //   82: invokevirtual setCharAt : (IC)V
    //   85: pop
    //   86: ldc 1699204120
    //   88: dup
    //   89: ishl
    //   90: ldc 402653185
    //   92: ixor
    //   93: iadd
    //   94: swap
    //   95: goto -> 28
    //   98: pop2
    //   99: invokevirtual toString : ()Ljava/lang/String;
    //   102: invokespecial <init> : (Ljava/lang/String;)V
    //   105: athrow
    //   106: invokestatic getModelViewStack : ()Lorg/joml/Matrix4fStack;
    //   109: astore_1
    //   110: aload_1
    //   111: invokevirtual pushMatrix : ()Lorg/joml/Matrix4fStack;
    //   114: pop
    //   115: aload_0
    //   116: getfield suo : Z
    //   119: ifne -> 138
    //   122: aload_1
    //   123: aload_0
    //   124: getfield ix : D
    //   127: d2f
    //   128: aload_0
    //   129: getfield ix : D
    //   132: d2f
    //   133: fconst_1
    //   134: invokevirtual scale : (FFF)Lorg/joml/Matrix4f;
    //   137: pop
    //   138: aload_0
    //   139: getfield ody : Lnet/minecraft/class_4597$class_4598;
    //   142: invokevirtual method_22993 : ()V
    //   145: aload_1
    //   146: invokevirtual popMatrix : ()Lorg/joml/Matrix4fStack;
    //   149: pop
    //   150: aload_0
    //   151: ldc2_w 2.0
    //   154: putfield ix : D
    //   157: aload_0
    //   158: iconst_0
    //   159: putfield us : Z
    //   162: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\nt.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */