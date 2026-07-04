import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;

public class oq implements cu {
  public static pw dxi = new pw(60, 60, 60, 180);
  
  public kj kj;
  
  public xcl zx = new xcl(s.rmu);
  
  public up[] cl;
  
  public up frc;
  
  public boolean us;
  
  public boolean uv;
  
  public double le = 1.0D;
  
  public double ix = 1.0D;
  
  public oq(kj paramkj) {
    this.kj = paramkj;
    byte[] arrayOfByte = e.txl(paramkj.xf());
    ByteBuffer byteBuffer = BufferUtils.createByteBuffer(arrayOfByte.length).put(arrayOfByte).flip();
    this.cl = new up[5];
    for (byte b = 0; b < this.cl.length; b++)
      this.cl[b] = new up(byteBuffer, (int)Math.round(27.0D * (b * 0.5D + 1.0D))); 
  }
  
  public void oc(double paramDouble) {
    this.zx.htv = paramDouble;
  }
  
  public void dk(double paramDouble, boolean paramBoolean1, boolean paramBoolean2) {
    // Byte code:
    //   0: aload_0
    //   1: getfield us : Z
    //   4: ifeq -> 117
    //   7: new java/lang/RuntimeException
    //   10: dup
    //   11: ldc -1298929883
    //   13: dup
    //   14: isub
    //   15: iconst_0
    //   16: ior
    //   17: ldc 2080620898
    //   19: iand
    //   20: new java/lang/StringBuilder
    //   23: dup
    //   24: ldc '᠐ꠏ頏ꀏ砏栏ꀐ⠏쀏ꀏ逐⠏瀏‏⠏透⠏透瀑ဏ⠏㠏䠏瀏䀑䠑᠏ࠏ怏怏⠏‏ꀏ렏䠏᠏⠏'
    //   26: invokespecial <init> : (Ljava/lang/String;)V
    //   29: swap
    //   30: ldc 935282751
    //   32: ldc 1207041555
    //   34: iushr
    //   35: bipush #32
    //   37: ior
    //   38: ldc 812007719
    //   40: iand
    //   41: dup2
    //   42: if_icmpge -> 109
    //   45: pop
    //   46: dup2
    //   47: invokevirtual charAt : (I)C
    //   50: dup
    //   51: iconst_0
    //   52: iand
    //   53: bipush #16
    //   55: ishr
    //   56: swap
    //   57: iconst_0
    //   58: ishl
    //   59: ior
    //   60: sipush #157
    //   63: isub
    //   64: bipush #63
    //   66: ixor
    //   67: sipush #182
    //   70: iadd
    //   71: dup
    //   72: ldc 63488
    //   74: iand
    //   75: bipush #11
    //   77: ishr
    //   78: swap
    //   79: iconst_5
    //   80: ishl
    //   81: ior
    //   82: i2c
    //   83: dup
    //   84: dup2_x2
    //   85: pop2
    //   86: dup2_x2
    //   87: dup2_x1
    //   88: pop2
    //   89: invokevirtual setCharAt : (IC)V
    //   92: pop
    //   93: ldc -1449931497
    //   95: ldc -1370796101
    //   97: ldc -1602184770
    //   99: ior
    //   100: imul
    //   101: ldc -2010510040
    //   103: ixor
    //   104: iadd
    //   105: swap
    //   106: goto -> 29
    //   109: pop2
    //   110: invokevirtual toString : ()Ljava/lang/String;
    //   113: invokespecial <init> : (Ljava/lang/String;)V
    //   116: athrow
    //   117: iload_3
    //   118: ifne -> 128
    //   121: aload_0
    //   122: getfield zx : Lxcl;
    //   125: invokevirtual zag : ()V
    //   128: iload #4
    //   130: ifeq -> 152
    //   133: aload_0
    //   134: aload_0
    //   135: getfield cl : [Lup;
    //   138: aload_0
    //   139: getfield cl : [Lup;
    //   142: arraylength
    //   143: iconst_1
    //   144: isub
    //   145: aaload
    //   146: putfield frc : Lup;
    //   149: goto -> 242
    //   152: dload_1
    //   153: ldc2_w 10.0
    //   156: dmul
    //   157: invokestatic floor : (D)D
    //   160: ldc2_w 10.0
    //   163: ddiv
    //   164: dstore #5
    //   166: dload #5
    //   168: ldc2_w 3.0
    //   171: dcmpl
    //   172: iflt -> 181
    //   175: iconst_5
    //   176: istore #7
    //   178: goto -> 229
    //   181: dload #5
    //   183: ldc2_w 2.5
    //   186: dcmpl
    //   187: iflt -> 196
    //   190: iconst_4
    //   191: istore #7
    //   193: goto -> 229
    //   196: dload #5
    //   198: ldc2_w 2.0
    //   201: dcmpl
    //   202: iflt -> 211
    //   205: iconst_3
    //   206: istore #7
    //   208: goto -> 229
    //   211: dload #5
    //   213: ldc2_w 1.5
    //   216: dcmpl
    //   217: iflt -> 226
    //   220: iconst_2
    //   221: istore #7
    //   223: goto -> 229
    //   226: iconst_1
    //   227: istore #7
    //   229: aload_0
    //   230: aload_0
    //   231: getfield cl : [Lup;
    //   234: iload #7
    //   236: iconst_1
    //   237: isub
    //   238: aaload
    //   239: putfield frc : Lup;
    //   242: aload_0
    //   243: iconst_1
    //   244: putfield us : Z
    //   247: aload_0
    //   248: iload_3
    //   249: putfield uv : Z
    //   252: aload_0
    //   253: aload_0
    //   254: getfield frc : Lup;
    //   257: invokevirtual aul : ()I
    //   260: i2d
    //   261: ldc2_w 27.0
    //   264: ddiv
    //   265: putfield le : D
    //   268: aload_0
    //   269: dconst_1
    //   270: dload_1
    //   271: aload_0
    //   272: getfield le : D
    //   275: dsub
    //   276: aload_0
    //   277: getfield le : D
    //   280: ddiv
    //   281: dadd
    //   282: putfield ix : D
    //   285: return
  }
  
  public double ua(String paramString, int paramInt, boolean paramBoolean) {
    if (paramString.isEmpty())
      return 0.0D; 
    up up1 = this.us ? this.frc : this.cl[0];
    return (up1.uwz(paramString, paramInt) + (paramBoolean ? true : false)) * this.ix / 1.5D;
  }
  
  public double nlr(boolean paramBoolean) {
    up up1 = this.us ? this.frc : this.cl[0];
    return (up1.aul() + 1 + (paramBoolean ? 1 : 0)) * this.ix / 1.5D;
  }
  
  public double jq(String paramString, double paramDouble1, double paramDouble2, pw parampw, boolean paramBoolean) {
    double d;
    boolean bool = this.us;
    if (!bool)
      znx(); 
    if (paramBoolean) {
      int i = dxi.qg;
      dxi.qg = (int)(parampw.qg / 255.0D * i);
      d = this.frc.xdg(this.zx, paramString, paramDouble1 + this.le * this.ix / 1.5D, paramDouble2 + this.le * this.ix / 1.5D, dxi, this.ix / 1.5D);
      this.frc.xdg(this.zx, paramString, paramDouble1, paramDouble2, parampw, this.ix / 1.5D);
      dxi.qg = i;
    } else {
      d = this.frc.xdg(this.zx, paramString, paramDouble1, paramDouble2, parampw, this.ix / 1.5D);
    } 
    if (!bool)
      bj(); 
    return d;
  }
  
  public boolean to() {
    return this.us;
  }
  
  public void bj() {
    // Byte code:
    //   0: aload_0
    //   1: getfield us : Z
    //   4: ifne -> 127
    //   7: new java/lang/RuntimeException
    //   10: dup
    //   11: ldc 986099605
    //   13: ldc 1238086267
    //   15: iadd
    //   16: iconst_0
    //   17: ior
    //   18: ldc 808033633
    //   20: iand
    //   21: new java/lang/StringBuilder
    //   24: dup
    //   25: ldc '虺??꡺쩺ꑺ쩺?졺쩺쩺屺쩺?졺偺剺䁺왺쉺??쩺졺䁺퉺큺?䁺왺쉺??퉺?칺䁺쑺쩺칺퉺?偺剺'
    //   27: invokespecial <init> : (Ljava/lang/String;)V
    //   30: swap
    //   31: ldc -499501183
    //   33: ldc -1642600784
    //   35: ior
    //   36: bipush #55
    //   38: ior
    //   39: ldc 29362231
    //   41: iand
    //   42: dup2
    //   43: if_icmpge -> 119
    //   46: pop
    //   47: dup2
    //   48: invokevirtual charAt : (I)C
    //   51: sipush #162
    //   54: ixor
    //   55: sipush #216
    //   58: ixor
    //   59: dup
    //   60: ldc 65534
    //   62: iand
    //   63: iconst_1
    //   64: ishr
    //   65: swap
    //   66: bipush #15
    //   68: ishl
    //   69: ior
    //   70: dup
    //   71: ldc 49152
    //   73: iand
    //   74: bipush #14
    //   76: ishr
    //   77: swap
    //   78: iconst_2
    //   79: ishl
    //   80: ior
    //   81: dup
    //   82: ldc 64512
    //   84: iand
    //   85: bipush #10
    //   87: ishr
    //   88: swap
    //   89: bipush #6
    //   91: ishl
    //   92: ior
    //   93: i2c
    //   94: dup
    //   95: dup2_x2
    //   96: pop2
    //   97: dup2_x2
    //   98: dup2_x1
    //   99: pop2
    //   100: invokevirtual setCharAt : (IC)V
    //   103: pop
    //   104: ldc -782073544
    //   106: ldc -1283767159
    //   108: ishr
    //   109: iconst_1
    //   110: ior
    //   111: ldc 149159
    //   113: iand
    //   114: iadd
    //   115: swap
    //   116: goto -> 30
    //   119: pop2
    //   120: invokevirtual toString : ()Ljava/lang/String;
    //   123: invokespecial <init> : (Ljava/lang/String;)V
    //   126: athrow
    //   127: aload_0
    //   128: getfield uv : Z
    //   131: ifne -> 302
    //   134: aload_0
    //   135: getfield zx : Lxcl;
    //   138: invokevirtual zfy : ()V
    //   141: invokestatic hxu : ()Lwh;
    //   144: invokestatic method_1551 : ()Lnet/minecraft/class_310;
    //   147: invokevirtual method_1522 : ()Lnet/minecraft/class_276;
    //   150: invokevirtual yc : (Lnet/minecraft/class_276;)Lwh;
    //   153: getstatic s.rmu : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   156: invokevirtual hi : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lwh;
    //   159: aload_0
    //   160: getfield zx : Lxcl;
    //   163: invokevirtual v : (Lxcl;)Lwh;
    //   166: ldc 133620386
    //   168: ldc 61508519
    //   170: ior
    //   171: iconst_0
    //   172: ior
    //   173: ldc -939518960
    //   175: iand
    //   176: new java/lang/StringBuilder
    //   179: dup
    //   180: ldc '毸歈櫰歸氈毰毸毠歸'
    //   182: invokespecial <init> : (Ljava/lang/String;)V
    //   185: swap
    //   186: ldc -106605211
    //   188: ldc 1475610209
    //   190: ishl
    //   191: bipush #9
    //   193: ior
    //   194: ldc 2167085
    //   196: iand
    //   197: dup2
    //   198: if_icmpge -> 272
    //   201: pop
    //   202: dup2
    //   203: invokevirtual charAt : (I)C
    //   206: dup
    //   207: ldc 65024
    //   209: iand
    //   210: bipush #9
    //   212: ishr
    //   213: swap
    //   214: bipush #7
    //   216: ishl
    //   217: ior
    //   218: bipush #54
    //   220: isub
    //   221: dup
    //   222: ldc 64512
    //   224: iand
    //   225: bipush #10
    //   227: ishr
    //   228: swap
    //   229: bipush #6
    //   231: ishl
    //   232: ior
    //   233: bipush #119
    //   235: iadd
    //   236: dup
    //   237: iconst_0
    //   238: iand
    //   239: bipush #16
    //   241: ishr
    //   242: swap
    //   243: iconst_0
    //   244: ishl
    //   245: ior
    //   246: i2c
    //   247: dup
    //   248: dup2_x2
    //   249: pop2
    //   250: dup2_x2
    //   251: dup2_x1
    //   252: pop2
    //   253: invokevirtual setCharAt : (IC)V
    //   256: pop
    //   257: ldc -552502775
    //   259: ldc 477000024
    //   261: ishl
    //   262: iconst_1
    //   263: ior
    //   264: ldc -522581255
    //   266: iand
    //   267: iadd
    //   268: swap
    //   269: goto -> 185
    //   272: pop2
    //   273: invokevirtual toString : ()Ljava/lang/String;
    //   276: aload_0
    //   277: getfield frc : Lup;
    //   280: getfield txx : Lsa;
    //   283: invokevirtual method_71659 : ()Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   286: aload_0
    //   287: getfield frc : Lup;
    //   290: getfield txx : Lsa;
    //   293: invokevirtual method_75484 : ()Lnet/minecraft/class_12137;
    //   296: invokevirtual h : (Ljava/lang/String;Lcom/mojang/blaze3d/textures/GpuTextureView;Lnet/minecraft/class_12137;)Lwh;
    //   299: invokevirtual jg : ()V
    //   302: aload_0
    //   303: iconst_0
    //   304: putfield us : Z
    //   307: aload_0
    //   308: dconst_1
    //   309: putfield ix : D
    //   312: return
  }
  
  public void sue() {
    for (up up1 : this.cl)
      up1.txx.close(); 
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\oq.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */