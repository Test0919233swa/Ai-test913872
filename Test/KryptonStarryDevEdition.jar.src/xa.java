import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_12137;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;

public class xa {
  public static xa so;
  
  public static xa tug;
  
  public xcl sqq;
  
  public xcl rb;
  
  public boolean djk;
  
  public boolean ron = false;
  
  public xa(boolean paramBoolean) {
    this.djk = paramBoolean;
    this.sqq = new xcl(paramBoolean ? s.nl : s.mfh);
    this.rb = new xcl(s.qkn);
  }
  
  public static void smv() {
    so = new xa(false);
    tug = new xa(true);
  }
  
  public static void scl(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, int paramInt) {
    pw pw = new pw(paramInt);
    if (pw.qg == 0)
      return; 
    boolean bool = so.bsw();
    if (!bool)
      so.ceb(); 
    so.ejsz(paramDouble1, paramDouble2, paramDouble3 - paramDouble1, paramDouble4 - paramDouble2, pw);
    if (!bool)
      so.xrk(); 
  }
  
  public static void tia(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, pw parampw) {
    scl(paramDouble1, paramDouble2, paramDouble3, paramDouble4, parampw.lil());
  }
  
  public static void amr(class_332 paramclass_332, pw parampw, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5) {
    vsp(paramclass_332, parampw, paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble5, paramDouble5, paramDouble5);
  }
  
  public static void vsp(class_332 paramclass_332, pw parampw, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8) {
    if (parampw.qg == 0)
      return; 
    if (paramDouble3 < paramDouble1) {
      double d = paramDouble1;
      paramDouble1 = paramDouble3;
      paramDouble3 = d;
    } 
    if (paramDouble4 < paramDouble2) {
      double d = paramDouble2;
      paramDouble2 = paramDouble4;
      paramDouble4 = d;
    } 
    double d1 = paramDouble3 - paramDouble1;
    double d2 = paramDouble4 - paramDouble2;
    if (d1 <= 0.0D || d2 <= 0.0D)
      return; 
    double d3 = Math.min(d1, d2) / 2.0D;
    paramDouble5 = rkk(paramDouble5, d3);
    paramDouble6 = rkk(paramDouble6, d3);
    paramDouble7 = rkk(paramDouble7, d3);
    paramDouble8 = rkk(paramDouble8, d3);
    pw pw1 = new pw(parampw.kfl, parampw.smq, parampw.gx, parampw.qg);
    int i = (int)Math.ceil(paramDouble2);
    int j = (int)Math.floor(paramDouble4);
    boolean bool = so.bsw();
    if (!bool)
      so.ceb(); 
    for (int k = i; k < j; k++) {
      double d4 = k + 0.5D;
      double d5 = vev(paramDouble1, paramDouble2, paramDouble4, d4, paramDouble5, paramDouble7);
      double d6 = cjj(paramDouble3, paramDouble2, paramDouble4, d4, paramDouble6, paramDouble8);
      int m = (int)Math.ceil(d5);
      int n = (int)Math.floor(d6);
      if (n > m)
        so.ejsz(m, k, (n - m), 1.0D, pw1); 
    } 
    if (!bool)
      so.xrk(); 
  }
  
  public static void rty(class_332 paramclass_332, pw parampw, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8, double paramDouble9) {
    if (parampw.qg == 0)
      return; 
    if (paramDouble9 <= 0.0D)
      return; 
    if (paramDouble3 < paramDouble1) {
      double d = paramDouble1;
      paramDouble1 = paramDouble3;
      paramDouble3 = d;
    } 
    if (paramDouble4 < paramDouble2) {
      double d = paramDouble2;
      paramDouble2 = paramDouble4;
      paramDouble4 = d;
    } 
    double d1 = paramDouble3 - paramDouble1;
    double d2 = paramDouble4 - paramDouble2;
    if (d1 <= 0.0D || d2 <= 0.0D)
      return; 
    paramDouble9 = Math.min(paramDouble9, Math.min(d1, d2) / 2.0D);
    double d3 = Math.min(d1, d2) / 2.0D;
    paramDouble5 = rkk(paramDouble5, d3);
    paramDouble6 = rkk(paramDouble6, d3);
    paramDouble7 = rkk(paramDouble7, d3);
    paramDouble8 = rkk(paramDouble8, d3);
    double d4 = paramDouble1 + paramDouble9;
    double d5 = paramDouble2 + paramDouble9;
    double d6 = paramDouble3 - paramDouble9;
    double d7 = paramDouble4 - paramDouble9;
    if (d6 <= d4 || d7 <= d5) {
      vsp(paramclass_332, parampw, paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, paramDouble7, paramDouble8);
      return;
    } 
    double d8 = Math.max(0.0D, paramDouble5 - paramDouble9);
    double d9 = Math.max(0.0D, paramDouble6 - paramDouble9);
    double d10 = Math.max(0.0D, paramDouble7 - paramDouble9);
    double d11 = Math.max(0.0D, paramDouble8 - paramDouble9);
    pw pw1 = new pw(parampw.kfl, parampw.smq, parampw.gx, parampw.qg);
    int i = (int)Math.ceil(paramDouble2);
    int j = (int)Math.floor(paramDouble4);
    int k = (int)Math.ceil(d5);
    int m = (int)Math.floor(d7);
    boolean bool = so.bsw();
    if (!bool)
      so.ceb(); 
    for (int n = i; n < j; n++) {
      double d12 = n + 0.5D;
      double d13 = vev(paramDouble1, paramDouble2, paramDouble4, d12, paramDouble5, paramDouble7);
      double d14 = cjj(paramDouble3, paramDouble2, paramDouble4, d12, paramDouble6, paramDouble8);
      int i1 = (int)Math.ceil(d13);
      int i2 = (int)Math.floor(d14);
      if (i2 > i1)
        if (n < k || n >= m) {
          so.ejsz(i1, n, (i2 - i1), 1.0D, pw1);
        } else {
          double d15 = vev(d4, d5, d7, d12, d8, d10);
          double d16 = cjj(d6, d5, d7, d12, d9, d11);
          int i3 = (int)Math.ceil(d15);
          int i4 = (int)Math.floor(d16);
          if (i3 > i1)
            so.ejsz(i1, n, (Math.min(i3, i2) - i1), 1.0D, pw1); 
          if (i2 > i4)
            so.ejsz(Math.max(i4, i1), n, (i2 - Math.max(i4, i1)), 1.0D, pw1); 
        }  
    } 
    if (!bool)
      so.xrk(); 
  }
  
  public static void chs(class_332 paramclass_332, pw parampw, double paramDouble1, double paramDouble2, double paramDouble3) {
    if (parampw.qg == 0)
      return; 
    if (paramDouble3 <= 0.0D)
      return; 
    pw pw1 = new pw(parampw.kfl, parampw.smq, parampw.gx, parampw.qg);
    int i = (int)Math.ceil(paramDouble2 - paramDouble3);
    int j = (int)Math.floor(paramDouble2 + paramDouble3);
    double d = paramDouble3 * paramDouble3;
    boolean bool = so.bsw();
    if (!bool)
      so.ceb(); 
    for (int k = i; k < j; k++) {
      double d1 = k + 0.5D - paramDouble2;
      double d2 = d - d1 * d1;
      if (d2 > 0.0D) {
        double d3 = Math.sqrt(d2);
        int m = (int)Math.ceil(paramDouble1 - d3);
        int n = (int)Math.floor(paramDouble1 + d3);
        if (n > m)
          so.ejsz(m, k, (n - m), 1.0D, pw1); 
      } 
    } 
    if (!bool)
      so.xrk(); 
  }
  
  public static void uiw(class_332 paramclass_332, int paramInt, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8) {
    int i = paramInt >> 24 & 0xFF;
    if (i == 0)
      return; 
    if (paramDouble3 < paramDouble1) {
      double d = paramDouble1;
      paramDouble1 = paramDouble3;
      paramDouble3 = d;
    } 
    if (paramDouble4 < paramDouble2) {
      double d = paramDouble2;
      paramDouble2 = paramDouble4;
      paramDouble4 = d;
    } 
    double d1 = paramDouble3 - paramDouble1;
    double d2 = paramDouble4 - paramDouble2;
    if (d1 <= 0.0D || d2 <= 0.0D)
      return; 
    double d3 = Math.min(d1, d2) / 2.0D;
    paramDouble5 = rkk(paramDouble5, d3);
    paramDouble6 = rkk(paramDouble6, d3);
    paramDouble7 = rkk(paramDouble7, d3);
    paramDouble8 = rkk(paramDouble8, d3);
    int j = paramInt >> 16 & 0xFF;
    int k = paramInt >> 8 & 0xFF;
    int m = paramInt & 0xFF;
    pw pw = new pw(j, k, m, i);
    int n = (int)Math.ceil(paramDouble2);
    int i1 = (int)Math.floor(paramDouble4);
    boolean bool = so.bsw();
    if (!bool)
      so.ceb(); 
    for (int i2 = n; i2 < i1; i2++) {
      double d4 = i2 + 0.5D;
      double d5 = vev(paramDouble1, paramDouble2, paramDouble4, d4, paramDouble5, paramDouble7);
      double d6 = cjj(paramDouble3, paramDouble2, paramDouble4, d4, paramDouble6, paramDouble8);
      int i3 = (int)Math.ceil(d5);
      int i4 = (int)Math.floor(d6);
      if (i4 > i3)
        so.ejsz(i3, i2, (i4 - i3), 1.0D, pw); 
    } 
    if (!bool)
      so.xrk(); 
  }
  
  public static void mhq(class_332 paramclass_332, int paramInt, double paramDouble1, double paramDouble2, double paramDouble3) {
    int i = paramInt >> 24 & 0xFF;
    if (i == 0)
      return; 
    if (paramDouble3 <= 0.0D)
      return; 
    int j = paramInt >> 16 & 0xFF;
    int k = paramInt >> 8 & 0xFF;
    int m = paramInt & 0xFF;
    pw pw = new pw(j, k, m, i);
    int n = (int)Math.ceil(paramDouble2 - paramDouble3);
    int i1 = (int)Math.floor(paramDouble2 + paramDouble3);
    double d = paramDouble3 * paramDouble3;
    boolean bool = so.bsw();
    if (!bool)
      so.ceb(); 
    for (int i2 = n; i2 < i1; i2++) {
      double d1 = i2 + 0.5D - paramDouble2;
      double d2 = d - d1 * d1;
      if (d2 > 0.0D) {
        double d3 = Math.sqrt(d2);
        int i3 = (int)Math.ceil(paramDouble1 - d3);
        int i4 = (int)Math.floor(paramDouble1 + d3);
        if (i4 > i3)
          so.ejsz(i3, i2, (i4 - i3), 1.0D, pw); 
      } 
    } 
    if (!bool)
      so.xrk(); 
  }
  
  public static double vev(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6) {
    if (paramDouble5 > 0.0D && paramDouble4 < paramDouble2 + paramDouble5) {
      double d1 = paramDouble1 + paramDouble5;
      double d2 = paramDouble2 + paramDouble5;
      double d3 = paramDouble4 - d2;
      double d4 = Math.sqrt(Math.max(0.0D, paramDouble5 * paramDouble5 - d3 * d3));
      return d1 - d4;
    } 
    if (paramDouble6 > 0.0D && paramDouble4 > paramDouble3 - paramDouble6) {
      double d1 = paramDouble1 + paramDouble6;
      double d2 = paramDouble3 - paramDouble6;
      double d3 = paramDouble4 - d2;
      double d4 = Math.sqrt(Math.max(0.0D, paramDouble6 * paramDouble6 - d3 * d3));
      return d1 - d4;
    } 
    return paramDouble1;
  }
  
  public static double cjj(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6) {
    if (paramDouble5 > 0.0D && paramDouble4 < paramDouble2 + paramDouble5) {
      double d1 = paramDouble1 - paramDouble5;
      double d2 = paramDouble2 + paramDouble5;
      double d3 = paramDouble4 - d2;
      double d4 = Math.sqrt(Math.max(0.0D, paramDouble5 * paramDouble5 - d3 * d3));
      return d1 + d4;
    } 
    if (paramDouble6 > 0.0D && paramDouble4 > paramDouble3 - paramDouble6) {
      double d1 = paramDouble1 - paramDouble6;
      double d2 = paramDouble3 - paramDouble6;
      double d3 = paramDouble4 - d2;
      double d4 = Math.sqrt(Math.max(0.0D, paramDouble6 * paramDouble6 - d3 * d3));
      return d1 + d4;
    } 
    return paramDouble1;
  }
  
  public static double rkk(double paramDouble1, double paramDouble2) {
    return Double.isNaN(paramDouble1) ? 0.0D : class_3532.method_15350(paramDouble1, 0.0D, paramDouble2);
  }
  
  public void kik(double paramDouble) {
    this.sqq.htv = paramDouble;
  }
  
  public void ceb() {
    this.sqq.zag();
    this.rb.zag();
  }
  
  public void kgk() {
    this.sqq.zfy();
    this.rb.zfy();
  }
  
  public void mxl() {
    this.ron = true;
    ceb();
  }
  
  public void svl() {
    this.ron = false;
    xrk();
  }
  
  public boolean bsw() {
    return this.ron;
  }
  
  public void xrk() {
    fgk(null, null, null);
  }
  
  public void kli(GpuTextureView paramGpuTextureView, class_12137 paramclass_12137) {
    // Byte code:
    //   0: aload_0
    //   1: getfield djk : Z
    //   4: ifne -> 118
    //   7: new java/lang/IllegalStateException
    //   10: dup
    //   11: ldc -1322899983
    //   13: ldc 1786583984
    //   15: ixor
    //   16: iconst_0
    //   17: ior
    //   18: ldc 75514272
    //   20: iand
    //   21: new java/lang/StringBuilder
    //   24: dup
    //   25: ldc 'ﾟﾮ羥羧ﾧﾁﾯ羨ﾁﾮ羧ﾨﾧ羧ﾮﾁ羬羥ﾯﾥﾁ羡ﾁﾯ羧ﾭﾯ羯ﾮ羧ﾁ羬羥ﾯﾥﾁ羡ﾁﾨ羨ﾨ羋ﾯ羧ﾭﾯ羯ﾮ羧ﾧﾁﾞ羧ﾨﾧ羧ﾮ羧ﾮﾎﾗ'
    //   27: invokespecial <init> : (Ljava/lang/String;)V
    //   30: swap
    //   31: ldc 324323305
    //   33: ldc -2010937244
    //   35: isub
    //   36: bipush #57
    //   38: ior
    //   39: ldc 872431743
    //   41: iand
    //   42: dup2
    //   43: if_icmpge -> 110
    //   46: pop
    //   47: dup2
    //   48: invokevirtual charAt : (I)C
    //   51: dup
    //   52: ldc 64512
    //   54: iand
    //   55: bipush #10
    //   57: ishr
    //   58: swap
    //   59: bipush #6
    //   61: ishl
    //   62: ior
    //   63: sipush #160
    //   66: ixor
    //   67: dup
    //   68: ldc 65504
    //   70: iand
    //   71: iconst_5
    //   72: ishr
    //   73: swap
    //   74: bipush #11
    //   76: ishl
    //   77: ior
    //   78: bipush #39
    //   80: iadd
    //   81: sipush #243
    //   84: iadd
    //   85: i2c
    //   86: dup
    //   87: dup2_x2
    //   88: pop2
    //   89: dup2_x2
    //   90: dup2_x1
    //   91: pop2
    //   92: invokevirtual setCharAt : (IC)V
    //   95: pop
    //   96: ldc 589480767
    //   98: dup
    //   99: imul
    //   100: iconst_0
    //   101: ior
    //   102: ldc 67678209
    //   104: iand
    //   105: iadd
    //   106: swap
    //   107: goto -> 30
    //   110: pop2
    //   111: invokevirtual toString : ()Ljava/lang/String;
    //   114: invokespecial <init> : (Ljava/lang/String;)V
    //   117: athrow
    //   118: aload_0
    //   119: ldc 777680899
    //   121: dup
    //   122: iushr
    //   123: iconst_0
    //   124: ior
    //   125: ldc -1574653915
    //   127: iand
    //   128: new java/lang/StringBuilder
    //   131: dup
    //   132: ldc 'ȺǢƶǺɆȶȺȮǺ'
    //   134: invokespecial <init> : (Ljava/lang/String;)V
    //   137: swap
    //   138: ldc 1797700869
    //   140: ldc -1571036053
    //   142: swap
    //   143: iadd
    //   144: ldc 226664825
    //   146: ixor
    //   147: dup2
    //   148: if_icmpge -> 207
    //   151: pop
    //   152: dup2
    //   153: invokevirtual charAt : (I)C
    //   156: sipush #196
    //   159: iadd
    //   160: sipush #194
    //   163: isub
    //   164: dup
    //   165: ldc 65532
    //   167: iand
    //   168: iconst_2
    //   169: ishr
    //   170: swap
    //   171: bipush #14
    //   173: ishl
    //   174: ior
    //   175: bipush #113
    //   177: isub
    //   178: bipush #87
    //   180: iadd
    //   181: i2c
    //   182: dup
    //   183: dup2_x2
    //   184: pop2
    //   185: dup2_x2
    //   186: dup2_x1
    //   187: pop2
    //   188: invokevirtual setCharAt : (IC)V
    //   191: pop
    //   192: ldc -190092278
    //   194: ldc 1466869246
    //   196: ixor
    //   197: iconst_1
    //   198: ior
    //   199: ldc 1275081737
    //   201: iand
    //   202: iadd
    //   203: swap
    //   204: goto -> 137
    //   207: pop2
    //   208: invokevirtual toString : ()Ljava/lang/String;
    //   211: aload_1
    //   212: aload_2
    //   213: invokevirtual fgk : (Ljava/lang/String;Lcom/mojang/blaze3d/textures/GpuTextureView;Lnet/minecraft/class_12137;)V
    //   216: return
  }
  
  public void fgk(String paramString, GpuTextureView paramGpuTextureView, class_12137 paramclass_12137) {
    if (this.rb.qsw())
      this.rb.zfy(); 
    if (this.sqq.qsw())
      this.sqq.zfy(); 
    wh.hxu().yc(class_310.method_1551().method_1522()).hi(s.qkn).v(this.rb).jg();
    wh.hxu().yc(class_310.method_1551().method_1522()).hi(this.djk ? s.nl : s.mfh).v(this.sqq).h(paramString, paramGpuTextureView, paramclass_12137).jg();
  }
  
  public void hjs(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, pw parampw) {
    this.sqq.hks();
    this.sqq.jj(this.sqq.dky(paramDouble1, paramDouble2).arf(parampw).zea(), this.sqq.dky(paramDouble3, paramDouble4).arf(parampw).zea(), this.sqq.dky(paramDouble5, paramDouble6).arf(parampw).zea());
  }
  
  public void xxr(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, pw parampw) {
    this.rb.nc();
    this.rb.rlw(this.rb.dky(paramDouble1, paramDouble2).arf(parampw).zea(), this.rb.dky(paramDouble3, paramDouble4).arf(parampw).zea());
  }
  
  public void skq(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, pw parampw) {
    this.rb.fyg(4, 8);
    int i = this.rb.dky(paramDouble1, paramDouble2).arf(parampw).zea();
    int j = this.rb.dky(paramDouble1, paramDouble2 + paramDouble4).arf(parampw).zea();
    int k = this.rb.dky(paramDouble1 + paramDouble3, paramDouble2 + paramDouble4).arf(parampw).zea();
    int m = this.rb.dky(paramDouble1 + paramDouble3, paramDouble2).arf(parampw).zea();
    this.rb.rlw(i, j);
    this.rb.rlw(j, k);
    this.rb.rlw(k, m);
    this.rb.rlw(m, i);
  }
  
  public void yil(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, pw parampw1, pw parampw2, pw parampw3, pw parampw4) {
    this.sqq.asd();
    this.sqq.uhx(this.sqq.dky(paramDouble1, paramDouble2).arf(parampw1).zea(), this.sqq.dky(paramDouble1, paramDouble2 + paramDouble4).arf(parampw4).zea(), this.sqq.dky(paramDouble1 + paramDouble3, paramDouble2 + paramDouble4).arf(parampw3).zea(), this.sqq.dky(paramDouble1 + paramDouble3, paramDouble2).arf(parampw2).zea());
  }
  
  public void ejsz(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, pw parampw) {
    yil(paramDouble1, paramDouble2, paramDouble3, paramDouble4, parampw, parampw, parampw, parampw);
  }
  
  public void nyc(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, pw parampw) {
    this.sqq.asd();
    this.sqq.uhx(this.sqq.dky(paramDouble1, paramDouble2).dky(0.0D, 0.0D).arf(parampw).zea(), this.sqq.dky(paramDouble1, paramDouble2 + paramDouble4).dky(0.0D, 1.0D).arf(parampw).zea(), this.sqq.dky(paramDouble1 + paramDouble3, paramDouble2 + paramDouble4).dky(1.0D, 1.0D).arf(parampw).zea(), this.sqq.dky(paramDouble1 + paramDouble3, paramDouble2).dky(1.0D, 0.0D).arf(parampw).zea());
  }
  
  public void rfi(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, ly paramly, pw parampw) {
    this.sqq.asd();
    this.sqq.uhx(this.sqq.dky(paramDouble1, paramDouble2).dky(paramly.oqw, paramly.dtj).arf(parampw).zea(), this.sqq.dky(paramDouble1, paramDouble2 + paramDouble4).dky(paramly.oqw, paramly.xqgr).arf(parampw).zea(), this.sqq.dky(paramDouble1 + paramDouble3, paramDouble2 + paramDouble4).dky(paramly.lpa, paramly.xqgr).arf(parampw).zea(), this.sqq.dky(paramDouble1 + paramDouble3, paramDouble2).dky(paramly.lpa, paramly.dtj).arf(parampw).zea());
  }
  
  public void ucz(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8, double paramDouble9, pw parampw) {
    this.sqq.asd();
    double d1 = Math.toRadians(paramDouble5);
    double d2 = Math.cos(d1);
    double d3 = Math.sin(d1);
    double d4 = paramDouble1 + paramDouble3 / 2.0D;
    double d5 = paramDouble2 + paramDouble4 / 2.0D;
    double d6 = (paramDouble1 - d4) * d2 - (paramDouble2 - d5) * d3 + d4;
    double d7 = (paramDouble2 - d5) * d2 + (paramDouble1 - d4) * d3 + d5;
    int i = this.sqq.dky(d6, d7).dky(paramDouble6, paramDouble7).arf(parampw).zea();
    double d8 = (paramDouble1 - d4) * d2 - (paramDouble2 + paramDouble4 - d5) * d3 + d4;
    double d9 = (paramDouble2 + paramDouble4 - d5) * d2 + (paramDouble1 - d4) * d3 + d5;
    int j = this.sqq.dky(d8, d9).dky(paramDouble6, paramDouble9).arf(parampw).zea();
    double d10 = (paramDouble1 + paramDouble3 - d4) * d2 - (paramDouble2 + paramDouble4 - d5) * d3 + d4;
    double d11 = (paramDouble2 + paramDouble4 - d5) * d2 + (paramDouble1 + paramDouble3 - d4) * d3 + d5;
    int k = this.sqq.dky(d10, d11).dky(paramDouble8, paramDouble9).arf(parampw).zea();
    double d12 = (paramDouble1 + paramDouble3 - d4) * d2 - (paramDouble2 - d5) * d3 + d4;
    double d13 = (paramDouble2 - d5) * d2 + (paramDouble1 + paramDouble3 - d4) * d3 + d5;
    int m = this.sqq.dky(d12, d13).dky(paramDouble8, paramDouble7).arf(parampw).zea();
    this.sqq.uhx(i, j, k, m);
  }
  
  public void ioi(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, ly paramly, pw parampw) {
    ucz(paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramly.oqw, paramly.dtj, paramly.lpa, paramly.xqgr, parampw);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\xa.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */