import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_310;

public class tq {
  public static int jz = 5;
  
  public static GpuTexture[] iop = new GpuTexture[5];
  
  public static GpuTextureView[] ls = new GpuTextureView[5];
  
  public static int lad;
  
  public static int ilo;
  
  public static int rw;
  
  public static boolean wzz;
  
  public static class_12137 ly;
  
  public static GpuTextureView fw;
  
  public static void rs() {}
  
  public static class_12137 bkq() {
    if (ly == null)
      ly = RenderSystem.getSamplerCache().method_75293(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false); 
    return ly;
  }
  
  public static GpuTextureView rdt() {
    return fw;
  }
  
  public static GpuTextureView mn() {
    if (ls[0] == null && !wzz) {
      class_276 class_276 = class_310.method_1551().method_1522();
      if (class_276 != null && class_276.field_1482 > 0 && class_276.field_1481 > 0)
        yqg(class_276.field_1482, class_276.field_1481); 
    } 
    return ls[0];
  }
  
  public static boolean shr() {
    return (fw != null);
  }
  
  public static void yqg(int paramInt1, int paramInt2) {
    // Byte code:
    //   0: getstatic tq.iop : [Lcom/mojang/blaze3d/textures/GpuTexture;
    //   3: iconst_0
    //   4: aaload
    //   5: ifnull -> 23
    //   8: getstatic tq.ilo : I
    //   11: iload_0
    //   12: if_icmpne -> 23
    //   15: getstatic tq.rw : I
    //   18: iload_1
    //   19: if_icmpne -> 23
    //   22: return
    //   23: invokestatic hg : ()V
    //   26: iload_0
    //   27: putstatic tq.ilo : I
    //   30: iload_1
    //   31: putstatic tq.rw : I
    //   34: iconst_0
    //   35: putstatic tq.lad : I
    //   38: iconst_0
    //   39: istore_2
    //   40: iload_2
    //   41: iconst_5
    //   42: if_icmpge -> 273
    //   45: iconst_1
    //   46: iload_0
    //   47: iload_2
    //   48: iconst_1
    //   49: iadd
    //   50: ishr
    //   51: invokestatic max : (II)I
    //   54: istore_3
    //   55: iconst_1
    //   56: iload_1
    //   57: iload_2
    //   58: iconst_1
    //   59: iadd
    //   60: ishr
    //   61: invokestatic max : (II)I
    //   64: istore #4
    //   66: iload_3
    //   67: iconst_4
    //   68: if_icmplt -> 273
    //   71: iload #4
    //   73: iconst_4
    //   74: if_icmpge -> 80
    //   77: goto -> 273
    //   80: getstatic tq.iop : [Lcom/mojang/blaze3d/textures/GpuTexture;
    //   83: iload_2
    //   84: invokestatic getDevice : ()Lcom/mojang/blaze3d/systems/GpuDevice;
    //   87: iload_2
    //   88: istore #5
    //   90: new java/lang/StringBuilder
    //   93: dup
    //   94: invokespecial <init> : ()V
    //   97: ldc 933890999
    //   99: ldc -2089095361
    //   101: iadd
    //   102: ldc -1155204362
    //   104: ixor
    //   105: new java/lang/StringBuilder
    //   108: dup
    //   109: ldc '쀚耜䀞쀛耛䀋耘䀝耜䀋'
    //   111: invokespecial <init> : (Ljava/lang/String;)V
    //   114: swap
    //   115: ldc -1848808341
    //   117: ldc 582286880
    //   119: iushr
    //   120: ldc -1848808347
    //   122: ixor
    //   123: dup2
    //   124: if_icmpge -> 210
    //   127: pop
    //   128: dup2
    //   129: invokevirtual charAt : (I)C
    //   132: dup
    //   133: ldc 65532
    //   135: iand
    //   136: iconst_2
    //   137: ishr
    //   138: swap
    //   139: bipush #14
    //   141: ishl
    //   142: ior
    //   143: dup
    //   144: iconst_0
    //   145: iand
    //   146: bipush #16
    //   148: ishr
    //   149: swap
    //   150: iconst_0
    //   151: ishl
    //   152: ior
    //   153: dup
    //   154: ldc 57344
    //   156: iand
    //   157: bipush #13
    //   159: ishr
    //   160: swap
    //   161: iconst_3
    //   162: ishl
    //   163: ior
    //   164: dup
    //   165: ldc 32768
    //   167: iand
    //   168: bipush #15
    //   170: ishr
    //   171: swap
    //   172: iconst_1
    //   173: ishl
    //   174: ior
    //   175: dup
    //   176: ldc 65535
    //   178: iand
    //   179: iconst_0
    //   180: ishr
    //   181: swap
    //   182: bipush #16
    //   184: ishl
    //   185: ior
    //   186: i2c
    //   187: dup
    //   188: dup2_x2
    //   189: pop2
    //   190: dup2_x2
    //   191: dup2_x1
    //   192: pop2
    //   193: invokevirtual setCharAt : (IC)V
    //   196: pop
    //   197: ldc 2010597832
    //   199: ldc 1371684365
    //   201: isub
    //   202: ldc 638913466
    //   204: ixor
    //   205: iadd
    //   206: swap
    //   207: goto -> 114
    //   210: pop2
    //   211: invokevirtual toString : ()Ljava/lang/String;
    //   214: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   217: iload #5
    //   219: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   222: invokevirtual toString : ()Ljava/lang/String;
    //   225: bipush #15
    //   227: getstatic com/mojang/blaze3d/textures/TextureFormat.RGBA8 : Lcom/mojang/blaze3d/textures/TextureFormat;
    //   230: iload_3
    //   231: iload #4
    //   233: iconst_1
    //   234: iconst_1
    //   235: invokeinterface createTexture : (Ljava/lang/String;ILcom/mojang/blaze3d/textures/TextureFormat;IIII)Lcom/mojang/blaze3d/textures/GpuTexture;
    //   240: aastore
    //   241: getstatic tq.ls : [Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   244: iload_2
    //   245: invokestatic getDevice : ()Lcom/mojang/blaze3d/systems/GpuDevice;
    //   248: getstatic tq.iop : [Lcom/mojang/blaze3d/textures/GpuTexture;
    //   251: iload_2
    //   252: aaload
    //   253: invokeinterface createTextureView : (Lcom/mojang/blaze3d/textures/GpuTexture;)Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   258: aastore
    //   259: getstatic tq.lad : I
    //   262: iconst_1
    //   263: iadd
    //   264: putstatic tq.lad : I
    //   267: iinc #2, 1
    //   270: goto -> 40
    //   273: getstatic tq.lad : I
    //   276: iconst_2
    //   277: if_icmpge -> 288
    //   280: iconst_1
    //   281: putstatic tq.wzz : Z
    //   284: invokestatic hg : ()V
    //   287: return
    //   288: iconst_0
    //   289: putstatic tq.wzz : Z
    //   292: goto -> 303
    //   295: astore_2
    //   296: iconst_1
    //   297: putstatic tq.wzz : Z
    //   300: invokestatic hg : ()V
    //   303: return
    // Exception table:
    //   from	to	target	type
    //   34	287	295	java/lang/Throwable
    //   288	292	295	java/lang/Throwable
  }
  
  public static void hg() {
    for (byte b = 0; b < 5; b++) {
      try {
        if (ls[b] != null)
          ls[b].close(); 
      } catch (Throwable throwable) {}
      try {
        if (iop[b] != null)
          iop[b].close(); 
      } catch (Throwable throwable) {}
      ls[b] = null;
      iop[b] = null;
    } 
    lad = 0;
  }
  
  public static GpuTextureView bbq(int paramInt, float paramFloat) {
    if (wzz)
      return fw = null; 
    class_276 class_276 = class_310.method_1551().method_1522();
    int i = class_276.field_1482;
    int j = class_276.field_1481;
    yqg(i, j);
    if (wzz || lad < 2)
      return fw = null; 
    int k = Math.max(1, Math.min(paramInt, lad - 1));
    try {
      owv(class_276.method_71639(), ls[0], iop[0].getWidth(0), iop[0].getHeight(0));
      int m;
      for (m = 0; m < k; m++)
        ih(s.mcw, ls[m], ls[m + 1], iop[m + 1].getWidth(0), iop[m + 1].getHeight(0), paramFloat); 
      for (m = k; m > 0; m--)
        ih(s.oka, ls[m], ls[m - 1], iop[m - 1].getWidth(0), iop[m - 1].getHeight(0), paramFloat); 
      return fw = ls[0];
    } catch (Throwable throwable) {
      wzz = true;
      return fw = null;
    } 
  }
  
  public static void owv(GpuTextureView paramGpuTextureView1, GpuTextureView paramGpuTextureView2, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: invokestatic getDevice : ()Lcom/mojang/blaze3d/systems/GpuDevice;
    //   3: invokeinterface createCommandEncoder : ()Lcom/mojang/blaze3d/systems/CommandEncoder;
    //   8: astore #4
    //   10: aload #4
    //   12: <illegal opcode> get : ()Ljava/util/function/Supplier;
    //   17: aload_1
    //   18: invokestatic empty : ()Ljava/util/OptionalInt;
    //   21: invokeinterface createRenderPass : (Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalInt;)Lcom/mojang/blaze3d/systems/RenderPass;
    //   26: astore #5
    //   28: aload #5
    //   30: getstatic s.mze : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   33: invokeinterface setPipeline : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
    //   38: aload #5
    //   40: ldc 1659870497
    //   42: dup
    //   43: isub
    //   44: iconst_0
    //   45: ixor
    //   46: new java/lang/StringBuilder
    //   49: dup
    //   50: ldc '棝糝痝筝浝绝畝绝'
    //   52: invokespecial <init> : (Ljava/lang/String;)V
    //   55: swap
    //   56: ldc -159016781
    //   58: ldc -357746195
    //   60: ldc 1785437621
    //   62: iushr
    //   63: imul
    //   64: ldc -2121754521
    //   66: ixor
    //   67: dup2
    //   68: if_icmpge -> 144
    //   71: pop
    //   72: dup2
    //   73: invokevirtual charAt : (I)C
    //   76: dup
    //   77: ldc 65535
    //   79: iand
    //   80: iconst_0
    //   81: ishr
    //   82: swap
    //   83: bipush #16
    //   85: ishl
    //   86: ior
    //   87: bipush #35
    //   89: iadd
    //   90: dup
    //   91: ldc_w 65408
    //   94: iand
    //   95: bipush #7
    //   97: ishr
    //   98: swap
    //   99: bipush #9
    //   101: ishl
    //   102: ior
    //   103: sipush #159
    //   106: ixor
    //   107: dup
    //   108: iconst_0
    //   109: iand
    //   110: bipush #16
    //   112: ishr
    //   113: swap
    //   114: iconst_0
    //   115: ishl
    //   116: ior
    //   117: i2c
    //   118: dup
    //   119: dup2_x2
    //   120: pop2
    //   121: dup2_x2
    //   122: dup2_x1
    //   123: pop2
    //   124: invokevirtual setCharAt : (IC)V
    //   127: pop
    //   128: ldc_w -1310809335
    //   131: ldc_w 1184673785
    //   134: ixor
    //   135: ldc_w -146666255
    //   138: ixor
    //   139: iadd
    //   140: swap
    //   141: goto -> 55
    //   144: pop2
    //   145: invokevirtual toString : ()Ljava/lang/String;
    //   148: getstatic gpz.rpq : Lorg/joml/Matrix4f;
    //   151: invokestatic getModelViewStack : ()Lorg/joml/Matrix4fStack;
    //   154: invokestatic ukx : (Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
    //   157: invokeinterface setUniform : (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
    //   162: aload #5
    //   164: ldc_w -334275635
    //   167: ldc_w 1432271280
    //   170: isub
    //   171: ldc_w -1766546915
    //   174: ixor
    //   175: new java/lang/StringBuilder
    //   178: dup
    //   179: ldc_w 'Ã¹¤³ÀÄÃÆ³'
    //   182: invokespecial <init> : (Ljava/lang/String;)V
    //   185: swap
    //   186: ldc_w 537432884
    //   189: dup
    //   190: ldc_w 1454899270
    //   193: imul
    //   194: isub
    //   195: ldc_w 407917301
    //   198: ixor
    //   199: dup2
    //   200: if_icmpge -> 267
    //   203: pop
    //   204: dup2
    //   205: invokevirtual charAt : (I)C
    //   208: bipush #15
    //   210: ixor
    //   211: sipush #130
    //   214: isub
    //   215: dup
    //   216: ldc 32768
    //   218: iand
    //   219: bipush #15
    //   221: ishr
    //   222: swap
    //   223: iconst_1
    //   224: ishl
    //   225: ior
    //   226: dup
    //   227: ldc_w 65534
    //   230: iand
    //   231: iconst_1
    //   232: ishr
    //   233: swap
    //   234: bipush #15
    //   236: ishl
    //   237: ior
    //   238: bipush #43
    //   240: iadd
    //   241: i2c
    //   242: dup
    //   243: dup2_x2
    //   244: pop2
    //   245: dup2_x2
    //   246: dup2_x1
    //   247: pop2
    //   248: invokevirtual setCharAt : (IC)V
    //   251: pop
    //   252: ldc_w -1776965180
    //   255: dup
    //   256: dup2
    //   257: iand
    //   258: ixor
    //   259: iand
    //   260: iconst_1
    //   261: ixor
    //   262: iadd
    //   263: swap
    //   264: goto -> 185
    //   267: pop2
    //   268: invokevirtual toString : ()Ljava/lang/String;
    //   271: aload_0
    //   272: invokestatic bkq : ()Lnet/minecraft/class_12137;
    //   275: invokeinterface bindTexture : (Ljava/lang/String;Lcom/mojang/blaze3d/textures/GpuTextureView;Lnet/minecraft/class_12137;)V
    //   280: aload #5
    //   282: iconst_0
    //   283: getstatic dj.tps : Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   286: invokeinterface setVertexBuffer : (ILcom/mojang/blaze3d/buffers/GpuBuffer;)V
    //   291: aload #5
    //   293: getstatic dj.xq : Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   296: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5595.field_27373 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;
    //   299: invokeinterface setIndexBuffer : (Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;)V
    //   304: aload #5
    //   306: iconst_0
    //   307: iconst_0
    //   308: bipush #6
    //   310: iconst_1
    //   311: invokeinterface drawIndexed : (IIII)V
    //   316: aload #5
    //   318: invokeinterface close : ()V
    //   323: goto -> 338
    //   326: astore #6
    //   328: aload #5
    //   330: invokeinterface close : ()V
    //   335: aload #6
    //   337: athrow
    //   338: return
    // Exception table:
    //   from	to	target	type
    //   28	316	326	finally
    //   326	328	326	finally
  }
  
  public static void ih(RenderPipeline paramRenderPipeline, GpuTextureView paramGpuTextureView1, GpuTextureView paramGpuTextureView2, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: ldc_w 0.5
    //   3: iload_3
    //   4: i2f
    //   5: fdiv
    //   6: fstore #6
    //   8: ldc_w 0.5
    //   11: iload #4
    //   13: i2f
    //   14: fdiv
    //   15: fstore #7
    //   17: invokestatic getDevice : ()Lcom/mojang/blaze3d/systems/GpuDevice;
    //   20: invokeinterface createCommandEncoder : ()Lcom/mojang/blaze3d/systems/CommandEncoder;
    //   25: astore #8
    //   27: aload #8
    //   29: <illegal opcode> get : ()Ljava/util/function/Supplier;
    //   34: aload_2
    //   35: invokestatic empty : ()Ljava/util/OptionalInt;
    //   38: invokeinterface createRenderPass : (Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalInt;)Lcom/mojang/blaze3d/systems/RenderPass;
    //   43: astore #9
    //   45: aload #9
    //   47: aload_0
    //   48: invokeinterface setPipeline : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
    //   53: aload #9
    //   55: ldc_w 1426580852
    //   58: ldc_w 1961871517
    //   61: ldc_w -931450403
    //   64: ixor
    //   65: iand
    //   66: ldc_w 335864128
    //   69: ixor
    //   70: new java/lang/StringBuilder
    //   73: dup
    //   74: ldc_w 'ﺺﻒﻠﻕﺱﻎﻡﻎ'
    //   77: invokespecial <init> : (Ljava/lang/String;)V
    //   80: swap
    //   81: ldc_w -316176522
    //   84: dup
    //   85: iushr
    //   86: sipush #956
    //   89: ixor
    //   90: dup2
    //   91: if_icmpge -> 145
    //   94: pop
    //   95: dup2
    //   96: invokevirtual charAt : (I)C
    //   99: bipush #26
    //   101: iadd
    //   102: sipush #145
    //   105: iadd
    //   106: bipush #37
    //   108: iadd
    //   109: sipush #152
    //   112: iadd
    //   113: bipush #43
    //   115: iadd
    //   116: i2c
    //   117: dup
    //   118: dup2_x2
    //   119: pop2
    //   120: dup2_x2
    //   121: dup2_x1
    //   122: pop2
    //   123: invokevirtual setCharAt : (IC)V
    //   126: pop
    //   127: ldc_w -1679953946
    //   130: ldc_w -1097004219
    //   133: ishl
    //   134: iconst_1
    //   135: ior
    //   136: ldc_w 4326151
    //   139: iand
    //   140: iadd
    //   141: swap
    //   142: goto -> 80
    //   145: pop2
    //   146: invokevirtual toString : ()Ljava/lang/String;
    //   149: getstatic gpz.rpq : Lorg/joml/Matrix4f;
    //   152: invokestatic getModelViewStack : ()Lorg/joml/Matrix4fStack;
    //   155: invokestatic ukx : (Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
    //   158: invokeinterface setUniform : (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
    //   163: aload #9
    //   165: ldc_w -1750361376
    //   168: ldc_w -1314555803
    //   171: dup
    //   172: iadd
    //   173: imul
    //   174: ldc_w -212192064
    //   177: ixor
    //   178: new java/lang/StringBuilder
    //   181: dup
    //   182: ldc_w 'p n{{'
    //   185: invokespecial <init> : (Ljava/lang/String;)V
    //   188: swap
    //   189: ldc_w -583674384
    //   192: ldc_w -553308404
    //   195: dup
    //   196: isub
    //   197: imul
    //   198: bipush #8
    //   200: ixor
    //   201: dup2
    //   202: if_icmpge -> 252
    //   205: pop
    //   206: dup2
    //   207: invokevirtual charAt : (I)C
    //   210: bipush #42
    //   212: iadd
    //   213: sipush #150
    //   216: ixor
    //   217: sipush #135
    //   220: ixor
    //   221: sipush #155
    //   224: ixor
    //   225: bipush #50
    //   227: iadd
    //   228: i2c
    //   229: dup
    //   230: dup2_x2
    //   231: pop2
    //   232: dup2_x2
    //   233: dup2_x1
    //   234: pop2
    //   235: invokevirtual setCharAt : (IC)V
    //   238: pop
    //   239: ldc_w -89595298
    //   242: dup
    //   243: ishr
    //   244: bipush #-2
    //   246: ixor
    //   247: iadd
    //   248: swap
    //   249: goto -> 188
    //   252: pop2
    //   253: invokevirtual toString : ()Ljava/lang/String;
    //   256: fload #6
    //   258: fload #7
    //   260: fload #5
    //   262: invokestatic ta : (FFF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
    //   265: invokeinterface setUniform : (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
    //   270: aload #9
    //   272: ldc_w 692965118
    //   275: ldc_w -1133193027
    //   278: ior
    //   279: ldc_w -1115824385
    //   282: ixor
    //   283: new java/lang/StringBuilder
    //   286: dup
    //   287: ldc_w '혀쬀얀츀힀햀혀풀츀'
    //   290: invokespecial <init> : (Ljava/lang/String;)V
    //   293: swap
    //   294: ldc_w -387214689
    //   297: ldc_w 1407861923
    //   300: ishl
    //   301: ldc_w 1197249777
    //   304: ixor
    //   305: dup2
    //   306: if_icmpge -> 388
    //   309: pop
    //   310: dup2
    //   311: invokevirtual charAt : (I)C
    //   314: dup
    //   315: ldc_w 65504
    //   318: iand
    //   319: iconst_5
    //   320: ishr
    //   321: swap
    //   322: bipush #11
    //   324: ishl
    //   325: ior
    //   326: dup
    //   327: ldc 65532
    //   329: iand
    //   330: iconst_2
    //   331: ishr
    //   332: swap
    //   333: bipush #14
    //   335: ishl
    //   336: ior
    //   337: sipush #163
    //   340: isub
    //   341: dup
    //   342: iconst_0
    //   343: iand
    //   344: bipush #16
    //   346: ishr
    //   347: swap
    //   348: iconst_0
    //   349: ishl
    //   350: ior
    //   351: sipush #148
    //   354: isub
    //   355: i2c
    //   356: dup
    //   357: dup2_x2
    //   358: pop2
    //   359: dup2_x2
    //   360: dup2_x1
    //   361: pop2
    //   362: invokevirtual setCharAt : (IC)V
    //   365: pop
    //   366: ldc_w 1535464267
    //   369: ldc_w -1925629256
    //   372: ldc_w -1314641252
    //   375: ixor
    //   376: imul
    //   377: iconst_1
    //   378: ior
    //   379: ldc_w 17598787
    //   382: iand
    //   383: iadd
    //   384: swap
    //   385: goto -> 293
    //   388: pop2
    //   389: invokevirtual toString : ()Ljava/lang/String;
    //   392: aload_1
    //   393: invokestatic bkq : ()Lnet/minecraft/class_12137;
    //   396: invokeinterface bindTexture : (Ljava/lang/String;Lcom/mojang/blaze3d/textures/GpuTextureView;Lnet/minecraft/class_12137;)V
    //   401: aload #9
    //   403: iconst_0
    //   404: getstatic dj.tps : Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   407: invokeinterface setVertexBuffer : (ILcom/mojang/blaze3d/buffers/GpuBuffer;)V
    //   412: aload #9
    //   414: getstatic dj.xq : Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   417: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5595.field_27373 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;
    //   420: invokeinterface setIndexBuffer : (Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;)V
    //   425: aload #9
    //   427: iconst_0
    //   428: iconst_0
    //   429: bipush #6
    //   431: iconst_1
    //   432: invokeinterface drawIndexed : (IIII)V
    //   437: aload #9
    //   439: invokeinterface close : ()V
    //   444: goto -> 459
    //   447: astore #10
    //   449: aload #9
    //   451: invokeinterface close : ()V
    //   456: aload #10
    //   458: athrow
    //   459: return
    // Exception table:
    //   from	to	target	type
    //   45	437	447	finally
    //   447	449	447	finally
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\tq.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */