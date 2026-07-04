import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.krypton.mixin.ProjectionMatrix2Accessor;
import net.minecraft.class_10366;
import net.minecraft.class_11278;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class gpz {
  public static Matrix4f rpq;
  
  public static class_11278 pta;
  
  public static Matrix4f vtb;
  
  public static Vector4f rnn;
  
  public static class_243 oeg;
  
  public static boolean nnb;
  
  public xcl rb;
  
  public xcl sqq;
  
  public RenderPipeline obe;
  
  public RenderPipeline lume;
  
  public gpz(RenderPipeline paramRenderPipeline1, RenderPipeline paramRenderPipeline2) {
    this.rb = new xcl(paramRenderPipeline1);
    this.sqq = new xcl(paramRenderPipeline2);
    this.obe = paramRenderPipeline1;
    this.lume = paramRenderPipeline2;
  }
  
  public static void sf() {
    float f1 = ((class_310)fa.lr).method_22683().method_4489();
    float f2 = ((class_310)fa.lr).method_22683().method_4506();
    RenderSystem.setProjectionMatrix(pta.method_71092(f1, f2), class_10366.field_54953);
    rpq.set((Matrix4fc)((ProjectionMatrix2Accessor)pta).krypton$callGetMatrix(f1, f2));
    nnb = false;
  }
  
  public static void win() {
    float f1 = (((class_310)fa.lr).method_22683().method_4489() / ((class_310)fa.lr).method_22683().method_4495());
    float f2 = (((class_310)fa.lr).method_22683().method_4506() / ((class_310)fa.lr).method_22683().method_4495());
    RenderSystem.setProjectionMatrix(pta.method_71092(f1, f2), class_10366.field_54953);
    rpq.set((Matrix4fc)((ProjectionMatrix2Accessor)pta).krypton$callGetMatrix(f1, f2));
    nnb = true;
  }
  
  public static Vector3f myky(double paramDouble1, double paramDouble2, double paramDouble3) {
    class_243 class_2431 = ((class_310)fa.lr).field_1773.method_19418().method_71156();
    rnn.set((float)(paramDouble1 - class_2431.field_1352), (float)(paramDouble2 - class_2431.field_1351), (float)(paramDouble3 - class_2431.field_1350), 1.0F);
    rnn.mul((Matrix4fc)vtb);
    rnn.mul((Matrix4fc)rpq);
    if (rnn.w <= 0.0F)
      return null; 
    float f1 = 1.0F / rnn.w;
    float f2 = rnn.x * f1;
    float f3 = rnn.y * f1;
    float f4 = ((class_310)fa.lr).method_22683().method_4495();
    float f5 = (f2 * 0.5F + 0.5F) * ((class_310)fa.lr).method_22683().method_4489() / f4;
    float f6 = (1.0F - f3 * 0.5F + 0.5F) * ((class_310)fa.lr).method_22683().method_4506() / f4;
    return new Vector3f(f5, f6, rnn.z * f1);
  }
  
  public static void kfv(Matrix4f paramMatrix4f1, Matrix4f paramMatrix4f2) {
    rpq.set((Matrix4fc)paramMatrix4f1);
    vtb.set((Matrix4fc)paramMatrix4f2);
    Matrix4f matrix4f1 = (new Matrix4f((Matrix4fc)paramMatrix4f1)).invert();
    Matrix4f matrix4f2 = (new Matrix4f((Matrix4fc)paramMatrix4f2)).invert();
    Vector4f vector4f = (new Vector4f(0.0F, 0.0F, 0.0F, 1.0F)).mul((Matrix4fc)matrix4f1).mul((Matrix4fc)matrix4f2);
    vector4f.div(vector4f.w);
    class_243 class_2431 = ((class_310)fa.lr).field_1773.method_19418().method_71156();
    oeg = new class_243(class_2431.field_1352 + vector4f.x, class_2431.field_1351 + vector4f.y, class_2431.field_1350 + vector4f.z);
  }
  
  public void htr() {
    this.rb.zag();
    this.sqq.zag();
  }
  
  public void otr(class_4587 paramclass_4587) {
    wh.hxu().yc(class_310.method_1551().method_1522()).hi(this.obe).xq(this.rb, paramclass_4587).jg();
    wh.hxu().yc(class_310.method_1551().method_1522()).hi(this.lume).xq(this.sqq, paramclass_4587).jg();
  }
  
  public void fzs(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, pw parampw1, pw parampw2) {
    this.rb.nc();
    this.rb.rlw(this.rb.gqf(paramDouble1, paramDouble2, paramDouble3).arf(parampw1).zea(), this.rb.gqf(paramDouble4, paramDouble5, paramDouble6).arf(parampw2).zea());
  }
  
  public void aen(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, pw parampw) {
    fzs(paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, parampw, parampw);
  }
  
  public void kcp(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, pw parampw, int paramInt) {
    this.rb.fyg(8, 24);
    int i = this.rb.gqf(paramDouble1, paramDouble2, paramDouble3).arf(parampw).zea();
    int j = this.rb.gqf(paramDouble1, paramDouble2, paramDouble6).arf(parampw).zea();
    int k = this.rb.gqf(paramDouble4, paramDouble2, paramDouble3).arf(parampw).zea();
    int m = this.rb.gqf(paramDouble4, paramDouble2, paramDouble6).arf(parampw).zea();
    int n = this.rb.gqf(paramDouble1, paramDouble5, paramDouble3).arf(parampw).zea();
    int i1 = this.rb.gqf(paramDouble1, paramDouble5, paramDouble6).arf(parampw).zea();
    int i2 = this.rb.gqf(paramDouble4, paramDouble5, paramDouble3).arf(parampw).zea();
    int i3 = this.rb.gqf(paramDouble4, paramDouble5, paramDouble6).arf(parampw).zea();
    if (paramInt == 0) {
      this.rb.rlw(i, n);
      this.rb.rlw(j, i1);
      this.rb.rlw(k, i2);
      this.rb.rlw(m, i3);
      this.rb.rlw(i, j);
      this.rb.rlw(k, m);
      this.rb.rlw(i, k);
      this.rb.rlw(j, m);
      this.rb.rlw(n, i1);
      this.rb.rlw(i2, i3);
      this.rb.rlw(n, i2);
      this.rb.rlw(i1, i3);
    } else {
      if (cd.fcx(paramInt, (byte)32) && cd.fcx(paramInt, (byte)8))
        this.rb.rlw(i, n); 
      if (cd.fcx(paramInt, (byte)32) && cd.fcx(paramInt, (byte)16))
        this.rb.rlw(j, i1); 
      if (cd.fcx(paramInt, (byte)64) && cd.fcx(paramInt, (byte)8))
        this.rb.rlw(k, i2); 
      if (cd.fcx(paramInt, (byte)64) && cd.fcx(paramInt, (byte)16))
        this.rb.rlw(m, i3); 
      if (cd.fcx(paramInt, (byte)32) && cd.fcx(paramInt, (byte)4))
        this.rb.rlw(i, j); 
      if (cd.fcx(paramInt, (byte)64) && cd.fcx(paramInt, (byte)4))
        this.rb.rlw(k, m); 
      if (cd.fcx(paramInt, (byte)8) && cd.fcx(paramInt, (byte)4))
        this.rb.rlw(i, k); 
      if (cd.fcx(paramInt, (byte)16) && cd.fcx(paramInt, (byte)4))
        this.rb.rlw(j, m); 
      if (cd.fcx(paramInt, (byte)32) && cd.fcx(paramInt, (byte)2))
        this.rb.rlw(n, i1); 
      if (cd.fcx(paramInt, (byte)64) && cd.fcx(paramInt, (byte)2))
        this.rb.rlw(i2, i3); 
      if (cd.fcx(paramInt, (byte)8) && cd.fcx(paramInt, (byte)2))
        this.rb.rlw(n, i2); 
      if (cd.fcx(paramInt, (byte)16) && cd.fcx(paramInt, (byte)2))
        this.rb.rlw(i1, i3); 
    } 
  }
  
  public void qn(int paramInt1, int paramInt2, int paramInt3, pw parampw, int paramInt4) {
    kcp(paramInt1, paramInt2, paramInt3, (paramInt1 + 1), (paramInt2 + 1), (paramInt3 + 1), parampw, paramInt4);
  }
  
  public void jtg(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8, double paramDouble9, double paramDouble10, double paramDouble11, double paramDouble12, pw parampw1, pw parampw2, pw parampw3, pw parampw4) {
    this.sqq.asd();
    this.sqq.uhx(this.sqq.gqf(paramDouble1, paramDouble2, paramDouble3).arf(parampw4).zea(), this.sqq.gqf(paramDouble4, paramDouble5, paramDouble6).arf(parampw1).zea(), this.sqq.gqf(paramDouble7, paramDouble8, paramDouble9).arf(parampw2).zea(), this.sqq.gqf(paramDouble10, paramDouble11, paramDouble12).arf(parampw3).zea());
  }
  
  public void mmj(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8, double paramDouble9, double paramDouble10, double paramDouble11, double paramDouble12, pw parampw) {
    jtg(paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, paramDouble7, paramDouble8, paramDouble9, paramDouble10, paramDouble11, paramDouble12, parampw, parampw, parampw, parampw);
  }
  
  public void tep(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, pw parampw) {
    mmj(paramDouble1, paramDouble2, paramDouble3, paramDouble1, paramDouble5, paramDouble3, paramDouble4, paramDouble5, paramDouble6, paramDouble4, paramDouble2, paramDouble6, parampw);
  }
  
  public void gvb(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, pw parampw) {
    mmj(paramDouble1, paramDouble2, paramDouble3, paramDouble1, paramDouble2, paramDouble5, paramDouble4, paramDouble2, paramDouble5, paramDouble4, paramDouble2, paramDouble3, parampw);
  }
  
  public void nk(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, pw parampw1, pw parampw2) {
    jtg(paramDouble1, paramDouble2, paramDouble3, paramDouble1, paramDouble5, paramDouble3, paramDouble4, paramDouble5, paramDouble6, paramDouble4, paramDouble2, paramDouble6, parampw1, parampw1, parampw2, parampw2);
  }
  
  public void uem(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8, double paramDouble9, double paramDouble10, double paramDouble11, double paramDouble12, pw parampw1, pw parampw2, tt paramtt) {
    if (paramtt.qg()) {
      this.rb.fyg(4, 8);
      int i = this.rb.gqf(paramDouble1, paramDouble2, paramDouble3).arf(parampw2).zea();
      int j = this.rb.gqf(paramDouble4, paramDouble5, paramDouble6).arf(parampw2).zea();
      int k = this.rb.gqf(paramDouble7, paramDouble8, paramDouble9).arf(parampw2).zea();
      int m = this.rb.gqf(paramDouble10, paramDouble11, paramDouble12).arf(parampw2).zea();
      this.rb.rlw(i, j);
      this.rb.rlw(j, k);
      this.rb.rlw(k, m);
      this.rb.rlw(m, i);
    } 
    if (paramtt.bhr())
      mmj(paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, paramDouble7, paramDouble8, paramDouble9, paramDouble10, paramDouble11, paramDouble12, parampw1); 
  }
  
  public void rvr(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, pw parampw1, pw parampw2, tt paramtt) {
    uem(paramDouble1, paramDouble2, paramDouble3, paramDouble1, paramDouble5, paramDouble3, paramDouble4, paramDouble5, paramDouble6, paramDouble4, paramDouble2, paramDouble6, parampw1, parampw2, paramtt);
  }
  
  public void hx(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, pw parampw1, pw parampw2, tt paramtt) {
    uem(paramDouble1, paramDouble2, paramDouble3, paramDouble1, paramDouble2, paramDouble5, paramDouble4, paramDouble2, paramDouble5, paramDouble4, paramDouble2, paramDouble3, parampw1, parampw2, paramtt);
  }
  
  public void rcj(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, pw parampw, int paramInt) {
    this.sqq.fyg(8, 36);
    int i = this.sqq.gqf(paramDouble1, paramDouble2, paramDouble3).arf(parampw).zea();
    int j = this.sqq.gqf(paramDouble1, paramDouble2, paramDouble6).arf(parampw).zea();
    int k = this.sqq.gqf(paramDouble4, paramDouble2, paramDouble3).arf(parampw).zea();
    int m = this.sqq.gqf(paramDouble4, paramDouble2, paramDouble6).arf(parampw).zea();
    int n = this.sqq.gqf(paramDouble1, paramDouble5, paramDouble3).arf(parampw).zea();
    int i1 = this.sqq.gqf(paramDouble1, paramDouble5, paramDouble6).arf(parampw).zea();
    int i2 = this.sqq.gqf(paramDouble4, paramDouble5, paramDouble3).arf(parampw).zea();
    int i3 = this.sqq.gqf(paramDouble4, paramDouble5, paramDouble6).arf(parampw).zea();
    if (paramInt == 0) {
      this.sqq.uhx(i, j, i1, n);
      this.sqq.uhx(k, i2, i3, m);
      this.sqq.uhx(i, n, i2, k);
      this.sqq.uhx(j, m, i3, i1);
      this.sqq.uhx(i, k, m, j);
      this.sqq.uhx(n, i1, i3, i2);
    } else {
      if (cd.fcx(paramInt, (byte)32))
        this.sqq.uhx(i, j, i1, n); 
      if (cd.fcx(paramInt, (byte)64))
        this.sqq.uhx(k, i2, i3, m); 
      if (cd.fcx(paramInt, (byte)8))
        this.sqq.uhx(i, n, i2, k); 
      if (cd.fcx(paramInt, (byte)16))
        this.sqq.uhx(j, m, i3, i1); 
      if (cd.fcx(paramInt, (byte)4))
        this.sqq.uhx(i, k, m, j); 
      if (cd.fcx(paramInt, (byte)2))
        this.sqq.uhx(n, i1, i3, i2); 
    } 
  }
  
  public void jr(int paramInt1, int paramInt2, int paramInt3, pw parampw, int paramInt4) {
    rcj(paramInt1, paramInt2, paramInt3, (paramInt1 + 1), (paramInt2 + 1), (paramInt3 + 1), parampw, paramInt4);
  }
  
  public void vqo(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, pw parampw1, pw parampw2, tt paramtt, int paramInt) {
    if (paramtt.qg())
      kcp(paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, parampw2, paramInt); 
    if (paramtt.bhr())
      rcj(paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, parampw1, paramInt); 
  }
  
  public void sqd(class_2338 paramclass_2338, pw parampw1, pw parampw2, tt paramtt, int paramInt) {
    if (paramtt.qg())
      kcp(paramclass_2338.method_10263(), paramclass_2338.method_10264(), paramclass_2338.method_10260(), (paramclass_2338.method_10263() + 1), (paramclass_2338.method_10264() + 1), (paramclass_2338.method_10260() + 1), parampw2, paramInt); 
    if (paramtt.bhr())
      rcj(paramclass_2338.method_10263(), paramclass_2338.method_10264(), paramclass_2338.method_10260(), (paramclass_2338.method_10263() + 1), (paramclass_2338.method_10264() + 1), (paramclass_2338.method_10260() + 1), parampw1, paramInt); 
  }
  
  public void tqic(class_238 paramclass_238, pw parampw1, pw parampw2, tt paramtt, int paramInt) {
    if (paramtt.qg())
      kcp(paramclass_238.field_1323, paramclass_238.field_1322, paramclass_238.field_1321, paramclass_238.field_1320, paramclass_238.field_1325, paramclass_238.field_1324, parampw2, paramInt); 
    if (paramtt.bhr())
      rcj(paramclass_238.field_1323, paramclass_238.field_1322, paramclass_238.field_1321, paramclass_238.field_1320, paramclass_238.field_1325, paramclass_238.field_1324, parampw1, paramInt); 
  }
  
  static {
    // Byte code:
    //   0: new org/joml/Matrix4f
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: putstatic gpz.rpq : Lorg/joml/Matrix4f;
    //   10: new net/minecraft/class_11278
    //   13: dup
    //   14: ldc_w 87892600
    //   17: dup
    //   18: iand
    //   19: ldc_w 87892600
    //   22: ixor
    //   23: new java/lang/StringBuilder
    //   26: dup
    //   27: ldc_w '໶࿖Ⴖྖဖྲྀབܶྖ࿖ྲྀ໖ึ෶ဖຶྲྀབܶ༶බဖ࿖ຶ႖'
    //   30: invokespecial <init> : (Ljava/lang/String;)V
    //   33: swap
    //   34: ldc_w 1019783646
    //   37: ldc_w 207166075
    //   40: ixor
    //   41: ldc_w 814855100
    //   44: ixor
    //   45: dup2
    //   46: if_icmpge -> 117
    //   49: pop
    //   50: dup2
    //   51: invokevirtual charAt : (I)C
    //   54: sipush #189
    //   57: isub
    //   58: bipush #115
    //   60: isub
    //   61: bipush #102
    //   63: isub
    //   64: dup
    //   65: ldc_w 65504
    //   68: iand
    //   69: iconst_5
    //   70: ishr
    //   71: swap
    //   72: bipush #11
    //   74: ishl
    //   75: ior
    //   76: dup
    //   77: ldc_w 65535
    //   80: iand
    //   81: iconst_0
    //   82: ishr
    //   83: swap
    //   84: bipush #16
    //   86: ishl
    //   87: ior
    //   88: i2c
    //   89: dup
    //   90: dup2_x2
    //   91: pop2
    //   92: dup2_x2
    //   93: dup2_x1
    //   94: pop2
    //   95: invokevirtual setCharAt : (IC)V
    //   98: pop
    //   99: ldc_w 515658957
    //   102: ldc_w -333340913
    //   105: ixor
    //   106: iconst_1
    //   107: ior
    //   108: ldc_w 67108893
    //   111: iand
    //   112: iadd
    //   113: swap
    //   114: goto -> 33
    //   117: pop2
    //   118: invokevirtual toString : ()Ljava/lang/String;
    //   121: ldc_w -10.0
    //   124: ldc_w 100.0
    //   127: iconst_1
    //   128: invokespecial <init> : (Ljava/lang/String;FFZ)V
    //   131: putstatic gpz.pta : Lnet/minecraft/class_11278;
    //   134: new org/joml/Matrix4f
    //   137: dup
    //   138: invokespecial <init> : ()V
    //   141: putstatic gpz.vtb : Lorg/joml/Matrix4f;
    //   144: new org/joml/Vector4f
    //   147: dup
    //   148: invokespecial <init> : ()V
    //   151: putstatic gpz.rnn : Lorg/joml/Vector4f;
    //   154: iconst_1
    //   155: putstatic gpz.nnb : Z
    //   158: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\gpz.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */