import net.minecraft.class_332;

public class mku {
  public static int zhr = 4;
  
  public static float ixd = 4.0F;
  
  public static xcl zx;
  
  public static void sqt(class_332 paramclass_332, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4) {
    yes(paramclass_332, paramDouble1, paramDouble2, paramDouble3, paramDouble4, 0.0D, 0.0D, 0.0D, 0.0D, 1.0F, false);
  }
  
  public static void ytl(class_332 paramclass_332, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5) {
    yes(paramclass_332, paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble5, paramDouble5, paramDouble5, 1.0F, false);
  }
  
  public static void tef(class_332 paramclass_332, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, float paramFloat) {
    yes(paramclass_332, paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble5, paramDouble5, paramDouble5, paramFloat, false);
  }
  
  public static void pir(class_332 paramclass_332, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, float paramFloat) {
    yes(paramclass_332, paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble5, paramDouble5, paramDouble5, paramFloat, true);
  }
  
  public static void yes(class_332 paramclass_332, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8, float paramFloat, boolean paramBoolean) {
    // Byte code:
    //   0: dload #5
    //   2: dload_1
    //   3: dcmpg
    //   4: ifge -> 17
    //   7: dload_1
    //   8: dstore #19
    //   10: dload #5
    //   12: dstore_1
    //   13: dload #19
    //   15: dstore #5
    //   17: dload #7
    //   19: dload_3
    //   20: dcmpg
    //   21: ifge -> 34
    //   24: dload_3
    //   25: dstore #19
    //   27: dload #7
    //   29: dstore_3
    //   30: dload #19
    //   32: dstore #7
    //   34: dload #5
    //   36: dload_1
    //   37: dsub
    //   38: dstore #19
    //   40: dload #7
    //   42: dload_3
    //   43: dsub
    //   44: dstore #21
    //   46: dload #19
    //   48: dconst_0
    //   49: dcmpg
    //   50: ifle -> 60
    //   53: dload #21
    //   55: dconst_0
    //   56: dcmpg
    //   57: ifgt -> 61
    //   60: return
    //   61: iload #18
    //   63: ifeq -> 72
    //   66: invokestatic rdt : ()Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   69: goto -> 81
    //   72: getstatic mku.zhr : I
    //   75: getstatic mku.ixd : F
    //   78: invokestatic bbq : (IF)Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   81: astore #23
    //   83: aload #23
    //   85: ifnonnull -> 93
    //   88: invokestatic mn : ()Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   91: astore #23
    //   93: aload #23
    //   95: ifnonnull -> 99
    //   98: return
    //   99: invokestatic method_1551 : ()Lnet/minecraft/class_310;
    //   102: astore #24
    //   104: aload #24
    //   106: invokevirtual method_1522 : ()Lnet/minecraft/class_276;
    //   109: getfield field_1482 : I
    //   112: i2f
    //   113: fstore #25
    //   115: aload #24
    //   117: invokevirtual method_1522 : ()Lnet/minecraft/class_276;
    //   120: getfield field_1481 : I
    //   123: i2f
    //   124: fstore #26
    //   126: fload #25
    //   128: fconst_0
    //   129: fcmpg
    //   130: ifle -> 140
    //   133: fload #26
    //   135: fconst_0
    //   136: fcmpg
    //   137: ifgt -> 141
    //   140: return
    //   141: getstatic mku.zx : Lxcl;
    //   144: ifnonnull -> 166
    //   147: new xcl
    //   150: dup
    //   151: getstatic zn.qmk : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   154: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   157: iconst_4
    //   158: bipush #6
    //   160: invokespecial <init> : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;II)V
    //   163: putstatic mku.zx : Lxcl;
    //   166: getstatic mku.zx : Lxcl;
    //   169: invokevirtual zag : ()V
    //   172: getstatic mku.zx : Lxcl;
    //   175: dload_1
    //   176: dload_3
    //   177: invokevirtual dky : (DD)Lxcl;
    //   180: invokevirtual zea : ()I
    //   183: istore #27
    //   185: getstatic mku.zx : Lxcl;
    //   188: dload_1
    //   189: dload #7
    //   191: invokevirtual dky : (DD)Lxcl;
    //   194: invokevirtual zea : ()I
    //   197: istore #28
    //   199: getstatic mku.zx : Lxcl;
    //   202: dload #5
    //   204: dload #7
    //   206: invokevirtual dky : (DD)Lxcl;
    //   209: invokevirtual zea : ()I
    //   212: istore #29
    //   214: getstatic mku.zx : Lxcl;
    //   217: dload #5
    //   219: dload_3
    //   220: invokevirtual dky : (DD)Lxcl;
    //   223: invokevirtual zea : ()I
    //   226: istore #30
    //   228: getstatic mku.zx : Lxcl;
    //   231: iload #27
    //   233: iload #28
    //   235: iload #29
    //   237: iload #30
    //   239: invokevirtual uhx : (IIII)V
    //   242: getstatic mku.zx : Lxcl;
    //   245: invokevirtual zfy : ()V
    //   248: dload_1
    //   249: d2f
    //   250: dload_3
    //   251: d2f
    //   252: dload #5
    //   254: d2f
    //   255: dload #7
    //   257: d2f
    //   258: dload #9
    //   260: d2f
    //   261: dload #11
    //   263: d2f
    //   264: dload #13
    //   266: d2f
    //   267: dload #15
    //   269: d2f
    //   270: fload #25
    //   272: fload #26
    //   274: fconst_0
    //   275: fconst_1
    //   276: fload #17
    //   278: invokestatic min : (FF)F
    //   281: invokestatic max : (FF)F
    //   284: invokestatic kh : (FFFFFFFFFFF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
    //   287: astore #31
    //   289: invokestatic hxu : ()Lwh;
    //   292: aload #24
    //   294: invokevirtual method_1522 : ()Lnet/minecraft/class_276;
    //   297: invokevirtual yc : (Lnet/minecraft/class_276;)Lwh;
    //   300: getstatic s.ngk : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   303: invokevirtual hi : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lwh;
    //   306: getstatic mku.zx : Lxcl;
    //   309: invokevirtual v : (Lxcl;)Lwh;
    //   312: ldc 189201651
    //   314: dup
    //   315: ishl
    //   316: ldc -409468928
    //   318: ixor
    //   319: new java/lang/StringBuilder
    //   322: dup
    //   323: ldc '叿?췿뇿闿﷿?俿闿闿'
    //   325: invokespecial <init> : (Ljava/lang/String;)V
    //   328: swap
    //   329: ldc -2014183307
    //   331: ldc 1773778444
    //   333: ishl
    //   334: ldc 537350158
    //   336: ixor
    //   337: dup2
    //   338: if_icmpge -> 397
    //   341: pop
    //   342: dup2
    //   343: invokevirtual charAt : (I)C
    //   346: dup
    //   347: ldc 65024
    //   349: iand
    //   350: bipush #9
    //   352: ishr
    //   353: swap
    //   354: bipush #7
    //   356: ishl
    //   357: ior
    //   358: sipush #159
    //   361: isub
    //   362: bipush #45
    //   364: ixor
    //   365: sipush #186
    //   368: ixor
    //   369: sipush #165
    //   372: iadd
    //   373: i2c
    //   374: dup
    //   375: dup2_x2
    //   376: pop2
    //   377: dup2_x2
    //   378: dup2_x1
    //   379: pop2
    //   380: invokevirtual setCharAt : (IC)V
    //   383: pop
    //   384: ldc -1150690873
    //   386: ldc 744036650
    //   388: imul
    //   389: ldc -3069529
    //   391: ixor
    //   392: iadd
    //   393: swap
    //   394: goto -> 328
    //   397: pop2
    //   398: invokevirtual toString : ()Ljava/lang/String;
    //   401: aload #31
    //   403: invokevirtual aq : (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)Lwh;
    //   406: ldc -1133726668
    //   408: ldc 1427762343
    //   410: iushr
    //   411: ldc 24697192
    //   413: ixor
    //   414: new java/lang/StringBuilder
    //   417: dup
    //   418: ldc '㴈㞈え㫈㴈㱈㓈㤈㷈'
    //   420: invokespecial <init> : (Ljava/lang/String;)V
    //   423: swap
    //   424: ldc 1573383682
    //   426: ldc 570869013
    //   428: iand
    //   429: bipush #9
    //   431: ior
    //   432: ldc 2031160107
    //   434: iand
    //   435: dup2
    //   436: if_icmpge -> 509
    //   439: pop
    //   440: dup2
    //   441: invokevirtual charAt : (I)C
    //   444: bipush #56
    //   446: iadd
    //   447: dup
    //   448: ldc 65528
    //   450: iand
    //   451: iconst_3
    //   452: ishr
    //   453: swap
    //   454: bipush #13
    //   456: ishl
    //   457: ior
    //   458: dup
    //   459: ldc 65532
    //   461: iand
    //   462: iconst_2
    //   463: ishr
    //   464: swap
    //   465: bipush #14
    //   467: ishl
    //   468: ior
    //   469: dup
    //   470: ldc 65534
    //   472: iand
    //   473: iconst_1
    //   474: ishr
    //   475: swap
    //   476: bipush #15
    //   478: ishl
    //   479: ior
    //   480: sipush #128
    //   483: isub
    //   484: i2c
    //   485: dup
    //   486: dup2_x2
    //   487: pop2
    //   488: dup2_x2
    //   489: dup2_x1
    //   490: pop2
    //   491: invokevirtual setCharAt : (IC)V
    //   494: pop
    //   495: ldc 1505728141
    //   497: dup
    //   498: iushr
    //   499: iconst_1
    //   500: ior
    //   501: ldc 135266307
    //   503: iand
    //   504: iadd
    //   505: swap
    //   506: goto -> 423
    //   509: pop2
    //   510: invokevirtual toString : ()Ljava/lang/String;
    //   513: aload #23
    //   515: invokestatic bkq : ()Lnet/minecraft/class_12137;
    //   518: invokevirtual h : (Ljava/lang/String;Lcom/mojang/blaze3d/textures/GpuTextureView;Lnet/minecraft/class_12137;)Lwh;
    //   521: invokevirtual jg : ()V
    //   524: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\mku.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */