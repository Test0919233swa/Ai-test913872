import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public class mv {
  public static mv wca = new mv();
  
  public Deque xgz = new ArrayDeque();
  
  public List lbe = new ArrayList();
  
  public Deque hj = new ArrayDeque();
  
  public class_332 hx;
  
  public double yxx = 1.0D;
  
  public boolean yty;
  
  public boolean at;
  
  public static void yrv(class_332 paramclass_332, class_1799 paramclass_1799, int paramInt1, int paramInt2) {
    uhd(paramclass_332, paramclass_1799, paramInt1, paramInt2, 1.0F, true);
  }
  
  public static void uhd(class_332 paramclass_332, class_1799 paramclass_1799, int paramInt1, int paramInt2, float paramFloat, boolean paramBoolean) {
    if (paramclass_1799 == null || paramclass_1799.method_7960())
      return; 
    Matrix3x2fStack matrix3x2fStack = paramclass_332.method_51448();
    matrix3x2fStack.pushMatrix();
    if (paramBoolean)
      matrix3x2fStack.scale(1.0F / ((class_310)fa.lr).method_22683().method_4495()); 
    matrix3x2fStack.scale(paramFloat, paramFloat);
    int i = (int)(paramInt1 / paramFloat);
    int j = (int)(paramInt2 / paramFloat);
    paramclass_332.method_51427(paramclass_1799, i, j);
    matrix3x2fStack.popMatrix();
  }
  
  public static void kbj(class_332 paramclass_332, class_1799 paramclass_1799, int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
    if (paramclass_1799 == null || paramclass_1799.method_7960())
      return; 
    int i = (int)(16.0F * paramFloat);
    int j = (paramInt3 - i) / 2;
    int k = (paramInt3 - i) / 2;
    uhd(paramclass_332, paramclass_1799, paramInt1 + j, paramInt2 + k, paramFloat, true);
  }
  
  public void tne(class_332 paramclass_332) {
    // Byte code:
    //   0: aload_0
    //   1: getfield at : Z
    //   4: ifeq -> 107
    //   7: new java/lang/IllegalStateException
    //   10: dup
    //   11: ldc -884260357
    //   13: dup
    //   14: iand
    //   15: iconst_0
    //   16: ior
    //   17: ldc 303620
    //   19: iand
    //   20: new java/lang/StringBuilder
    //   23: dup
    //   24: ldc 'd˴ʔǜŴʼŌŴ˜Ŵ˜¼ŜŴŤʔʼｬＬńŔʌʌŴŌＬˤŬʔʌŴＬŔʌ˜ŴŔŌȔＬŔńˌʔ˼Ŵ'
    //   26: invokespecial <init> : (Ljava/lang/String;)V
    //   29: swap
    //   30: ldc 462938053
    //   32: ldc 1944026704
    //   34: dup_x1
    //   35: imul
    //   36: iand
    //   37: ldc 1125343807
    //   39: ixor
    //   40: dup2
    //   41: if_icmpge -> 99
    //   44: pop
    //   45: dup2
    //   46: invokevirtual charAt : (I)C
    //   49: sipush #150
    //   52: ixor
    //   53: bipush #97
    //   55: iadd
    //   56: bipush #74
    //   58: iadd
    //   59: sipush #155
    //   62: iadd
    //   63: dup
    //   64: ldc 65528
    //   66: iand
    //   67: iconst_3
    //   68: ishr
    //   69: swap
    //   70: bipush #13
    //   72: ishl
    //   73: ior
    //   74: i2c
    //   75: dup
    //   76: dup2_x2
    //   77: pop2
    //   78: dup2_x2
    //   79: dup2_x1
    //   80: pop2
    //   81: invokevirtual setCharAt : (IC)V
    //   84: pop
    //   85: ldc 1301725763
    //   87: ldc 1345894263
    //   89: ishr
    //   90: sipush #154
    //   93: ixor
    //   94: iadd
    //   95: swap
    //   96: goto -> 29
    //   99: pop2
    //   100: invokevirtual toString : ()Ljava/lang/String;
    //   103: invokespecial <init> : (Ljava/lang/String;)V
    //   106: athrow
    //   107: aload_0
    //   108: aload_1
    //   109: putfield hx : Lnet/minecraft/class_332;
    //   112: aload_0
    //   113: iconst_1
    //   114: putfield at : Z
    //   117: aload_0
    //   118: dconst_1
    //   119: putfield yxx : D
    //   122: aload_0
    //   123: getfield hj : Ljava/util/Deque;
    //   126: invokeinterface clear : ()V
    //   131: aload_0
    //   132: getfield xgz : Ljava/util/Deque;
    //   135: invokeinterface clear : ()V
    //   140: aload_0
    //   141: iconst_0
    //   142: putfield yty : Z
    //   145: aload_0
    //   146: getfield lbe : Ljava/util/List;
    //   149: invokeinterface clear : ()V
    //   154: invokestatic sf : ()V
    //   157: invokestatic nkq : ()Lcu;
    //   160: invokeinterface znx : ()V
    //   165: getstatic xa.so : Lxa;
    //   168: invokevirtual mxl : ()V
    //   171: return
  }
  
  public void edi() {
    // Byte code:
    //   0: aload_0
    //   1: getfield at : Z
    //   4: ifne -> 122
    //   7: new java/lang/IllegalStateException
    //   10: dup
    //   11: ldc -156452492
    //   13: dup
    //   14: dup_x1
    //   15: ishl
    //   16: iand
    //   17: ldc -1778384896
    //   19: ixor
    //   20: new java/lang/StringBuilder
    //   23: dup
    //   24: ldc 'ꀱ耬쀳倲耳ာ瀳耳倬耳倬ူ耳ာ瀳뀷쀷〷怳䀳耳瀳〷ꀬ뀳쀳耳〷ာ‬瀬〷䀳怳瀬쀳逬耳'
    //   26: invokespecial <init> : (Ljava/lang/String;)V
    //   29: swap
    //   30: ldc -1494599885
    //   32: dup
    //   33: iand
    //   34: bipush #8
    //   36: ior
    //   37: ldc 1225902121
    //   39: iand
    //   40: dup2
    //   41: if_icmpge -> 114
    //   44: pop
    //   45: dup2
    //   46: invokevirtual charAt : (I)C
    //   49: bipush #60
    //   51: ixor
    //   52: dup
    //   53: ldc 63488
    //   55: iand
    //   56: bipush #11
    //   58: ishr
    //   59: swap
    //   60: iconst_5
    //   61: ishl
    //   62: ior
    //   63: dup
    //   64: ldc 65534
    //   66: iand
    //   67: iconst_1
    //   68: ishr
    //   69: swap
    //   70: bipush #15
    //   72: ishl
    //   73: ior
    //   74: dup
    //   75: iconst_0
    //   76: iand
    //   77: bipush #16
    //   79: ishr
    //   80: swap
    //   81: iconst_0
    //   82: ishl
    //   83: ior
    //   84: sipush #147
    //   87: isub
    //   88: i2c
    //   89: dup
    //   90: dup2_x2
    //   91: pop2
    //   92: dup2_x2
    //   93: dup2_x1
    //   94: pop2
    //   95: invokevirtual setCharAt : (IC)V
    //   98: pop
    //   99: ldc 701652645
    //   101: ldc -639558696
    //   103: ishl
    //   104: iconst_1
    //   105: ior
    //   106: ldc 142770269
    //   108: iand
    //   109: iadd
    //   110: swap
    //   111: goto -> 29
    //   114: pop2
    //   115: invokevirtual toString : ()Ljava/lang/String;
    //   118: invokespecial <init> : (Ljava/lang/String;)V
    //   121: athrow
    //   122: aload_0
    //   123: getfield xgz : Ljava/util/Deque;
    //   126: invokeinterface isEmpty : ()Z
    //   131: ifne -> 141
    //   134: aload_0
    //   135: invokevirtual jia : ()V
    //   138: goto -> 122
    //   141: getstatic xa.so : Lxa;
    //   144: invokevirtual svl : ()V
    //   147: aload_0
    //   148: getfield lbe : Ljava/util/List;
    //   151: invokeinterface iterator : ()Ljava/util/Iterator;
    //   156: astore_1
    //   157: aload_1
    //   158: invokeinterface hasNext : ()Z
    //   163: ifeq -> 185
    //   166: aload_1
    //   167: invokeinterface next : ()Ljava/lang/Object;
    //   172: checkcast java/lang/Runnable
    //   175: astore_2
    //   176: aload_2
    //   177: invokeinterface run : ()V
    //   182: goto -> 157
    //   185: aload_0
    //   186: getfield lbe : Ljava/util/List;
    //   189: invokeinterface clear : ()V
    //   194: invokestatic nkq : ()Lcu;
    //   197: invokeinterface bj : ()V
    //   202: invokestatic win : ()V
    //   205: aload_0
    //   206: aconst_null
    //   207: putfield hx : Lnet/minecraft/class_332;
    //   210: aload_0
    //   211: iconst_0
    //   212: putfield at : Z
    //   215: return
  }
  
  public class_332 sds() {
    return this.hx;
  }
  
  public void tmg(double paramDouble) {
    this.hj.push(Double.valueOf(this.yxx));
    has(this.yxx * paramDouble);
  }
  
  public void gy() {
    if (this.hj.isEmpty()) {
      has(1.0D);
      return;
    } 
    has(((Double)this.hj.pop()).doubleValue());
  }
  
  public double nug() {
    return this.yxx;
  }
  
  public void has(double paramDouble) {
    this.yxx = Math.max(0.0D, Math.min(1.0D, paramDouble));
    xa.so.kik(this.yxx);
    cu.nkq().oc(this.yxx);
  }
  
  public void yg(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4) {
    double d1 = paramDouble1;
    double d2 = paramDouble2;
    double d3 = paramDouble3;
    double d4 = paramDouble4;
    if (!this.xgz.isEmpty()) {
      tu tu1 = this.xgz.peek();
      double d5 = tu1.qhp + tu1.zew;
      double d6 = tu1.ip + tu1.xy;
      double d7 = d1 + d3;
      double d8 = d2 + d4;
      d1 = Math.max(d1, tu1.qhp);
      d2 = Math.max(d2, tu1.ip);
      d7 = Math.min(d7, d5);
      d8 = Math.min(d8, d6);
      d3 = Math.max(0.0D, d7 - d1);
      d4 = Math.max(0.0D, d8 - d2);
    } 
    xa.so.svl();
    cu.nkq().bj();
    tu tu = new tu(d1, d2, d3, d4);
    this.xgz.push(tu);
    zsni(tu);
    cu.nkq().znx();
    xa.so.mxl();
  }
  
  public void jia() {
    if (this.xgz.isEmpty())
      return; 
    xa.so.svl();
    cu.nkq().bj();
    this.xgz.pop();
    if (this.xgz.isEmpty()) {
      ujf();
    } else {
      zsni(this.xgz.peek());
    } 
    cu.nkq().znx();
    xa.so.mxl();
  }
  
  public void zsni(tu paramtu) {
    int i = ((class_310)fa.lr).method_22683().method_4506();
    int j = (int)paramtu.qhp;
    int k = i - (int)(paramtu.ip + paramtu.xy);
    int m = Math.max(0, (int)paramtu.zew);
    int n = Math.max(0, (int)paramtu.xy);
    qbc qbc = (qbc)RenderSystem.getDevice();
    if (this.yty)
      qbc.ni(); 
    qbc.ola(j, k, m, n);
    this.yty = true;
  }
  
  public void ujf() {
    if (this.yty) {
      qbc qbc = (qbc)RenderSystem.getDevice();
      qbc.ni();
      this.yty = false;
    } 
  }
  
  public void kyn(Runnable paramRunnable) {
    this.lbe.add(paramRunnable);
  }
  
  public void nat(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, pw parampw) {
    pw pw1 = re(parampw);
    if (pw1.qg == 0)
      return; 
    xa.so.ejsz(paramDouble1, paramDouble2, paramDouble3, paramDouble4, pw1);
  }
  
  public void drk(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, pw parampw1, pw parampw2, pw parampw3, pw parampw4) {
    xa.so.yil(paramDouble1, paramDouble2, paramDouble3, paramDouble4, re(parampw1), re(parampw2), re(parampw3), re(parampw4));
  }
  
  public void fhp(pw parampw, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5) {
    xa.amr(this.hx, re(parampw), paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5);
  }
  
  public void ncd(pw parampw, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8) {
    xa.vsp(this.hx, re(parampw), paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, paramDouble7, paramDouble8);
  }
  
  public void ddr(int paramInt, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5) {
    xa.amr(this.hx, re(new pw(paramInt)), paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5);
  }
  
  public void afk(int paramInt, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8) {
    xa.uiw(this.hx, re(new pw(paramInt)).lil(), paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, paramDouble7, paramDouble8);
  }
  
  public void fzq(pw parampw, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8, double paramDouble9) {
    xa.rty(this.hx, re(parampw), paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, paramDouble7, paramDouble8, paramDouble9);
  }
  
  public void hkp(pw parampw, double paramDouble1, double paramDouble2, double paramDouble3) {
    xa.chs(this.hx, re(parampw), paramDouble1, paramDouble2, paramDouble3);
  }
  
  public void uan(int paramInt, double paramDouble1, double paramDouble2, double paramDouble3) {
    xa.mhq(this.hx, re(new pw(paramInt)).lil(), paramDouble1, paramDouble2, paramDouble3);
  }
  
  public void wte(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, pw parampw) {
    xa.tia(paramDouble1, paramDouble2, paramDouble3, paramDouble4, re(parampw));
  }
  
  public void zl(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, int paramInt) {
    xa.scl(paramDouble1, paramDouble2, paramDouble3, paramDouble4, re(new pw(paramInt)).lil());
  }
  
  public void izy(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, pw parampw) {
    xa.so.xxr(paramDouble1, paramDouble2, paramDouble3, paramDouble4, re(parampw));
  }
  
  public void nw(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, pw parampw) {
    xa.so.skq(paramDouble1, paramDouble2, paramDouble3, paramDouble4, re(parampw));
  }
  
  public void owf(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, pw parampw) {
    xa.so.hjs(paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, re(parampw));
  }
  
  public double sxz(String paramString, double paramDouble1, double paramDouble2, pw parampw, boolean paramBoolean) {
    return cu.nkq().jq(paramString, paramDouble1, paramDouble2, re(parampw), paramBoolean);
  }
  
  public double gh(String paramString, double paramDouble1, double paramDouble2, pw parampw) {
    return sxz(paramString, paramDouble1, paramDouble2, parampw, false);
  }
  
  public double yuj(String paramString) {
    return cu.nkq().vzf(paramString);
  }
  
  public double sqz() {
    return cu.nkq().jcx();
  }
  
  public void xc(String paramString, double paramDouble1, double paramDouble2, double paramDouble3, pw parampw) {
    // Byte code:
    //   0: aload_1
    //   1: invokestatic kd : (Ljava/lang/String;)Z
    //   4: ifne -> 8
    //   7: return
    //   8: aload_0
    //   9: aload #8
    //   11: invokevirtual re : (Lpw;)Lpw;
    //   14: astore #9
    //   16: aload_0
    //   17: aload_1
    //   18: dload_2
    //   19: dload #4
    //   21: dload #6
    //   23: aload #9
    //   25: <illegal opcode> run : (Ljava/lang/String;DDDLpw;)Ljava/lang/Runnable;
    //   30: invokevirtual kyn : (Ljava/lang/Runnable;)V
    //   33: return
  }
  
  public void kro(class_1799 paramclass_1799, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload_0
    //   1: getfield hx : Lnet/minecraft/class_332;
    //   4: astore #4
    //   6: aload_0
    //   7: aload #4
    //   9: aload_1
    //   10: iload_2
    //   11: iload_3
    //   12: <illegal opcode> run : (Lnet/minecraft/class_332;Lnet/minecraft/class_1799;II)Ljava/lang/Runnable;
    //   17: invokevirtual kyn : (Ljava/lang/Runnable;)V
    //   20: return
  }
  
  public void zvk(class_1799 paramclass_1799, int paramInt1, int paramInt2, float paramFloat, boolean paramBoolean) {
    // Byte code:
    //   0: aload_0
    //   1: getfield hx : Lnet/minecraft/class_332;
    //   4: astore #6
    //   6: aload_0
    //   7: aload #6
    //   9: aload_1
    //   10: iload_2
    //   11: iload_3
    //   12: fload #4
    //   14: iload #5
    //   16: <illegal opcode> run : (Lnet/minecraft/class_332;Lnet/minecraft/class_1799;IIFZ)Ljava/lang/Runnable;
    //   21: invokevirtual kyn : (Ljava/lang/Runnable;)V
    //   24: return
  }
  
  public void wah(class_1799 paramclass_1799, int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
    // Byte code:
    //   0: aload_0
    //   1: getfield hx : Lnet/minecraft/class_332;
    //   4: astore #6
    //   6: aload_0
    //   7: aload #6
    //   9: aload_1
    //   10: iload_2
    //   11: iload_3
    //   12: iload #4
    //   14: fload #5
    //   16: <illegal opcode> run : (Lnet/minecraft/class_332;Lnet/minecraft/class_1799;IIIF)Ljava/lang/Runnable;
    //   21: invokevirtual kyn : (Ljava/lang/Runnable;)V
    //   24: return
  }
  
  public pw re(pw parampw) {
    return (this.yxx >= 1.0D) ? parampw : new pw(parampw.kfl, parampw.smq, parampw.gx, (int)(parampw.qg * this.yxx));
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\mv.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */