import net.minecraft.class_332;

public class hf {
  public static pw uol = new pw(18, 18, 22, 180);
  
  public static pw fkx = new pw(255, 255, 255, 140);
  
  public static pw cm = new pw(255, 255, 255, 25);
  
  public static int zhr = 4;
  
  public static float ixd = 4.0F;
  
  public static xcl zx;
  
  public static void jqv(class_332 paramclass_332, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5) {
    vrx(paramclass_332, paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble5, paramDouble5, paramDouble5, uol, fkx, cm, 2.0D, true);
  }
  
  public static void bnq(class_332 paramclass_332, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, pw parampw) {
    vrx(paramclass_332, paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble5, paramDouble5, paramDouble5, parampw, fkx, cm, 2.0D, true);
  }
  
  public static void vrx(class_332 paramclass_332, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8, pw parampw1, pw parampw2, pw parampw3, double paramDouble9, boolean paramBoolean) {
    gi(paramclass_332, paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, paramDouble7, paramDouble8, parampw1, parampw2, parampw3, paramDouble9, paramBoolean, false);
  }
  
  public static void vhu(class_332 paramclass_332, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8, pw parampw1, pw parampw2, pw parampw3, double paramDouble9) {
    gi(paramclass_332, paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble6, paramDouble7, paramDouble8, parampw1, parampw2, parampw3, paramDouble9, true, true);
  }
  
  public static void gi(class_332 paramclass_332, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8, pw parampw1, pw parampw2, pw parampw3, double paramDouble9, boolean paramBoolean1, boolean paramBoolean2) {
    // Byte code:
    //   0: dload #5
    //   2: dload_1
    //   3: dcmpg
    //   4: ifge -> 17
    //   7: dload_1
    //   8: dstore #24
    //   10: dload #5
    //   12: dstore_1
    //   13: dload #24
    //   15: dstore #5
    //   17: dload #7
    //   19: dload_3
    //   20: dcmpg
    //   21: ifge -> 34
    //   24: dload_3
    //   25: dstore #24
    //   27: dload #7
    //   29: dstore_3
    //   30: dload #24
    //   32: dstore #7
    //   34: dload #5
    //   36: dload_1
    //   37: dsub
    //   38: dstore #24
    //   40: dload #7
    //   42: dload_3
    //   43: dsub
    //   44: dstore #26
    //   46: dload #24
    //   48: dconst_0
    //   49: dcmpg
    //   50: ifle -> 60
    //   53: dload #26
    //   55: dconst_0
    //   56: dcmpg
    //   57: ifgt -> 61
    //   60: return
    //   61: aconst_null
    //   62: astore #28
    //   64: iload #22
    //   66: ifeq -> 91
    //   69: iload #23
    //   71: ifeq -> 80
    //   74: invokestatic rdt : ()Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   77: goto -> 89
    //   80: getstatic hf.zhr : I
    //   83: getstatic hf.ixd : F
    //   86: invokestatic bbq : (IF)Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   89: astore #28
    //   91: aload #28
    //   93: ifnull -> 100
    //   96: iconst_1
    //   97: goto -> 101
    //   100: iconst_0
    //   101: istore #29
    //   103: aload #28
    //   105: ifnonnull -> 113
    //   108: invokestatic mn : ()Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   111: astore #28
    //   113: invokestatic method_1551 : ()Lnet/minecraft/class_310;
    //   116: astore #30
    //   118: aload #30
    //   120: invokevirtual method_1522 : ()Lnet/minecraft/class_276;
    //   123: getfield field_1482 : I
    //   126: i2f
    //   127: fstore #31
    //   129: aload #30
    //   131: invokevirtual method_1522 : ()Lnet/minecraft/class_276;
    //   134: getfield field_1481 : I
    //   137: i2f
    //   138: fstore #32
    //   140: fload #31
    //   142: fconst_0
    //   143: fcmpg
    //   144: ifle -> 154
    //   147: fload #32
    //   149: fconst_0
    //   150: fcmpg
    //   151: ifgt -> 155
    //   154: return
    //   155: getstatic hf.zx : Lxcl;
    //   158: ifnonnull -> 180
    //   161: new xcl
    //   164: dup
    //   165: getstatic zn.qmk : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   168: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   171: iconst_4
    //   172: bipush #6
    //   174: invokespecial <init> : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;II)V
    //   177: putstatic hf.zx : Lxcl;
    //   180: getstatic hf.zx : Lxcl;
    //   183: invokevirtual zag : ()V
    //   186: getstatic hf.zx : Lxcl;
    //   189: dload_1
    //   190: dload_3
    //   191: invokevirtual dky : (DD)Lxcl;
    //   194: invokevirtual zea : ()I
    //   197: istore #33
    //   199: getstatic hf.zx : Lxcl;
    //   202: dload_1
    //   203: dload #7
    //   205: invokevirtual dky : (DD)Lxcl;
    //   208: invokevirtual zea : ()I
    //   211: istore #34
    //   213: getstatic hf.zx : Lxcl;
    //   216: dload #5
    //   218: dload #7
    //   220: invokevirtual dky : (DD)Lxcl;
    //   223: invokevirtual zea : ()I
    //   226: istore #35
    //   228: getstatic hf.zx : Lxcl;
    //   231: dload #5
    //   233: dload_3
    //   234: invokevirtual dky : (DD)Lxcl;
    //   237: invokevirtual zea : ()I
    //   240: istore #36
    //   242: getstatic hf.zx : Lxcl;
    //   245: iload #33
    //   247: iload #34
    //   249: iload #35
    //   251: iload #36
    //   253: invokevirtual uhx : (IIII)V
    //   256: getstatic hf.zx : Lxcl;
    //   259: invokevirtual zfy : ()V
    //   262: dload_1
    //   263: d2f
    //   264: dload_3
    //   265: d2f
    //   266: dload #5
    //   268: d2f
    //   269: dload #7
    //   271: d2f
    //   272: dload #9
    //   274: d2f
    //   275: dload #11
    //   277: d2f
    //   278: dload #13
    //   280: d2f
    //   281: dload #15
    //   283: d2f
    //   284: aload #17
    //   286: aload #18
    //   288: aload #19
    //   290: dload #20
    //   292: d2f
    //   293: fload #31
    //   295: fload #32
    //   297: iload #29
    //   299: invokestatic cgk : (FFFFFFFFLpw;Lpw;Lpw;FFFZ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
    //   302: astore #37
    //   304: aload #28
    //   306: ifnonnull -> 310
    //   309: return
    //   310: invokestatic hxu : ()Lwh;
    //   313: aload #30
    //   315: invokevirtual method_1522 : ()Lnet/minecraft/class_276;
    //   318: invokevirtual yc : (Lnet/minecraft/class_276;)Lwh;
    //   321: getstatic s.vrvh : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   324: invokevirtual hi : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lwh;
    //   327: getstatic hf.zx : Lxcl;
    //   330: invokevirtual v : (Lxcl;)Lwh;
    //   333: ldc -1442514478
    //   335: ldc 1254701206
    //   337: iand
    //   338: iconst_0
    //   339: ior
    //   340: ldc 71270656
    //   342: iand
    //   343: new java/lang/StringBuilder
    //   346: dup
    //   347: ldc 'ᇽᬽ᡽᳽᳽ᄽ᡽ᴽ᡽'
    //   349: invokespecial <init> : (Ljava/lang/String;)V
    //   352: swap
    //   353: ldc -2108483811
    //   355: dup
    //   356: ldc -112183910
    //   358: imul
    //   359: imul
    //   360: iconst_1
    //   361: ior
    //   362: ldc 956852253
    //   364: iand
    //   365: dup2
    //   366: if_icmpge -> 433
    //   369: pop
    //   370: dup2
    //   371: invokevirtual charAt : (I)C
    //   374: sipush #189
    //   377: iadd
    //   378: sipush #241
    //   381: isub
    //   382: bipush #9
    //   384: ixor
    //   385: dup
    //   386: ldc 32768
    //   388: iand
    //   389: bipush #15
    //   391: ishr
    //   392: swap
    //   393: iconst_1
    //   394: ishl
    //   395: ior
    //   396: dup
    //   397: ldc 65408
    //   399: iand
    //   400: bipush #7
    //   402: ishr
    //   403: swap
    //   404: bipush #9
    //   406: ishl
    //   407: ior
    //   408: i2c
    //   409: dup
    //   410: dup2_x2
    //   411: pop2
    //   412: dup2_x2
    //   413: dup2_x1
    //   414: pop2
    //   415: invokevirtual setCharAt : (IC)V
    //   418: pop
    //   419: ldc 261850977
    //   421: dup
    //   422: ixor
    //   423: iconst_1
    //   424: ior
    //   425: ldc 1474188963
    //   427: iand
    //   428: iadd
    //   429: swap
    //   430: goto -> 352
    //   433: pop2
    //   434: invokevirtual toString : ()Ljava/lang/String;
    //   437: aload #37
    //   439: invokevirtual aq : (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)Lwh;
    //   442: ldc -1963904258
    //   444: ldc -827677394
    //   446: isub
    //   447: ldc -1136226864
    //   449: ixor
    //   450: new java/lang/StringBuilder
    //   453: dup
    //   454: ldc 'ᰤᚤཤ᧤ᰤ᭤Ꮴᠤ᳤'
    //   456: invokespecial <init> : (Ljava/lang/String;)V
    //   459: swap
    //   460: ldc 910569473
    //   462: ldc 51695605
    //   464: isub
    //   465: bipush #9
    //   467: ior
    //   468: ldc 1275338619
    //   470: iand
    //   471: dup2
    //   472: if_icmpge -> 540
    //   475: pop
    //   476: dup2
    //   477: invokevirtual charAt : (I)C
    //   480: bipush #108
    //   482: isub
    //   483: sipush #208
    //   486: iadd
    //   487: sipush #184
    //   490: iadd
    //   491: dup
    //   492: ldc 63488
    //   494: iand
    //   495: bipush #11
    //   497: ishr
    //   498: swap
    //   499: iconst_5
    //   500: ishl
    //   501: ior
    //   502: dup
    //   503: ldc 63488
    //   505: iand
    //   506: bipush #11
    //   508: ishr
    //   509: swap
    //   510: iconst_5
    //   511: ishl
    //   512: ior
    //   513: i2c
    //   514: dup
    //   515: dup2_x2
    //   516: pop2
    //   517: dup2_x2
    //   518: dup2_x1
    //   519: pop2
    //   520: invokevirtual setCharAt : (IC)V
    //   523: pop
    //   524: ldc -1930129883
    //   526: ldc -372486488
    //   528: dup2
    //   529: iadd
    //   530: iushr
    //   531: ior
    //   532: ldc -1929916826
    //   534: ixor
    //   535: iadd
    //   536: swap
    //   537: goto -> 459
    //   540: pop2
    //   541: invokevirtual toString : ()Ljava/lang/String;
    //   544: aload #28
    //   546: invokestatic bkq : ()Lnet/minecraft/class_12137;
    //   549: invokevirtual h : (Ljava/lang/String;Lcom/mojang/blaze3d/textures/GpuTextureView;Lnet/minecraft/class_12137;)Lwh;
    //   552: invokevirtual jg : ()V
    //   555: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\hf.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */