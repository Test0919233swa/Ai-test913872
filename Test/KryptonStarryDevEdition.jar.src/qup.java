import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_332;
import net.minecraft.class_437;

public abstract class qup extends class_437 implements sv {
  public static pw wzll;
  
  public static pw coe;
  
  public static pw syn;
  
  public static pw ymy;
  
  public static pw wce;
  
  public String dqv;
  
  public int jld;
  
  public int hiqd;
  
  public static final MethodHandle[] zqw;
  
  public qup(String paramString) {
    // Byte code:
    //   0: goto -> 18
    //   3: aload_0
    //   4: <illegal opcode> JNT : ()Lnet/minecraft/class_5250;
    //   9: invokespecial <init> : (Lnet/minecraft/class_2561;)V
    //   12: aload_0
    //   13: aload_1
    //   14: putfield dqv : Ljava/lang/String;
    //   17: return
    //   18: goto -> 3
  }
  
  public abstract int rvj();
  
  public abstract int hc();
  
  public int yfv() {
    return 30;
  }
  
  public String rnw() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: areturn
  }
  
  public abstract void pn(mv parammv, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, float paramFloat);
  
  public void method_25394(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 460
    //   3: <illegal opcode> JNT : ()Lmv;
    //   8: astore #5
    //   10: aload #5
    //   12: aload_1
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   18: aload_0
    //   19: iload_2
    //   20: i2d
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   26: istore_2
    //   27: aload_0
    //   28: iload_3
    //   29: i2d
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   35: istore_3
    //   36: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   41: checkcast net/minecraft/class_310
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   54: istore #6
    //   56: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   61: checkcast net/minecraft/class_310
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   69: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   74: istore #7
    //   76: aload #5
    //   78: dconst_0
    //   79: dconst_0
    //   80: iload #6
    //   82: i2d
    //   83: iload #7
    //   85: i2d
    //   86: iconst_0
    //   87: iconst_0
    //   88: iconst_0
    //   89: <illegal opcode> JNT : ()Lgr;
    //   94: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   99: ifeq -> 463
    //   102: sipush #180
    //   105: goto -> 108
    //   108: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   113: checkcast pw
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;DDDDLjava/lang/Object;)V
    //   121: aload_0
    //   122: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   127: istore #8
    //   129: aload_0
    //   130: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   135: istore #9
    //   137: aload_0
    //   138: iload #6
    //   140: iload #8
    //   142: isub
    //   143: iconst_2
    //   144: idiv
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   150: aload_0
    //   151: iload #7
    //   153: iload #9
    //   155: isub
    //   156: iconst_2
    //   157: idiv
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   163: aload_0
    //   164: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   169: istore #10
    //   171: aload #5
    //   173: <illegal opcode> JNT : ()Lpw;
    //   178: aload_0
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   184: i2d
    //   185: aload_0
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   191: i2d
    //   192: aload_0
    //   193: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   198: iload #8
    //   200: iadd
    //   201: i2d
    //   202: aload_0
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   208: iload #9
    //   210: iadd
    //   211: i2d
    //   212: ldc2_w 8.0
    //   215: ldc2_w 8.0
    //   218: ldc2_w 8.0
    //   221: ldc2_w 8.0
    //   224: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   229: aload #5
    //   231: <illegal opcode> JNT : ()Lpw;
    //   236: aload_0
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   242: i2d
    //   243: aload_0
    //   244: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   249: i2d
    //   250: aload_0
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   256: iload #8
    //   258: iadd
    //   259: i2d
    //   260: aload_0
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   266: iload #10
    //   268: iadd
    //   269: i2d
    //   270: ldc2_w 8.0
    //   273: ldc2_w 8.0
    //   276: dconst_0
    //   277: dconst_0
    //   278: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   283: aload #5
    //   285: aload_0
    //   286: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   291: i2d
    //   292: aload_0
    //   293: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   298: iload #10
    //   300: iadd
    //   301: i2d
    //   302: aload_0
    //   303: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   308: iload #8
    //   310: iadd
    //   311: i2d
    //   312: aload_0
    //   313: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   318: iload #10
    //   320: iadd
    //   321: iconst_1
    //   322: iadd
    //   323: i2d
    //   324: sipush #255
    //   327: iconst_1
    //   328: <illegal opcode> JNT : (II)Lpw;
    //   333: <illegal opcode> JNT : (Ljava/lang/Object;DDDDLjava/lang/Object;)V
    //   338: aload_0
    //   339: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   344: astore #11
    //   346: aload #5
    //   348: aload #11
    //   350: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   355: dstore #12
    //   357: aload #5
    //   359: aload #11
    //   361: aload_0
    //   362: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   367: iload #8
    //   369: iconst_2
    //   370: idiv
    //   371: iadd
    //   372: i2d
    //   373: dload #12
    //   375: ldc2_w 2.0
    //   378: ddiv
    //   379: dsub
    //   380: aload_0
    //   381: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   386: iload #10
    //   388: bipush #14
    //   390: isub
    //   391: iconst_2
    //   392: idiv
    //   393: iadd
    //   394: i2d
    //   395: <illegal opcode> JNT : ()Lpw;
    //   400: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   405: pop2
    //   406: aload_0
    //   407: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   412: iload #10
    //   414: iadd
    //   415: iconst_1
    //   416: iadd
    //   417: istore #14
    //   419: iload #9
    //   421: iload #10
    //   423: isub
    //   424: iconst_1
    //   425: isub
    //   426: istore #15
    //   428: aload_0
    //   429: aload #5
    //   431: aload_0
    //   432: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   437: iload #14
    //   439: iload #8
    //   441: iload #15
    //   443: iload_2
    //   444: iload_3
    //   445: fload #4
    //   447: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIIIIIF)V
    //   452: aload #5
    //   454: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   459: return
    //   460: goto -> 3
    //   463: iconst_0
    //   464: goto -> 108
  }
  
  public int rpx(double paramDouble) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: dload_1
    //   7: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   12: checkcast net/minecraft/class_310
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   25: i2d
    //   26: dmul
    //   27: d2i
    //   28: ireturn
  }
  
  public boolean dgj(double paramDouble1, double paramDouble2, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (paramDouble1 >= paramInt1 && paramDouble1 <= (paramInt1 + paramInt3) && paramDouble2 >= paramInt2 && paramDouble2 <= (paramInt2 + paramInt4));
  }
  
  public void soa(mv parammv, String paramString, pw parampw, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: goto -> 89
    //   3: aload_1
    //   4: aload_3
    //   5: iload #4
    //   7: i2d
    //   8: iload #5
    //   10: i2d
    //   11: iload #4
    //   13: iload #6
    //   15: iadd
    //   16: i2d
    //   17: iload #5
    //   19: iload #7
    //   21: iadd
    //   22: i2d
    //   23: ldc2_w 5.0
    //   26: ldc2_w 5.0
    //   29: ldc2_w 5.0
    //   32: ldc2_w 5.0
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   40: aload_1
    //   41: aload_2
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   47: dstore #8
    //   49: aload_1
    //   50: aload_2
    //   51: iload #4
    //   53: iload #6
    //   55: iconst_2
    //   56: idiv
    //   57: iadd
    //   58: i2d
    //   59: dload #8
    //   61: ldc2_w 2.0
    //   64: ddiv
    //   65: dsub
    //   66: iload #5
    //   68: iload #7
    //   70: bipush #14
    //   72: isub
    //   73: iconst_2
    //   74: idiv
    //   75: iadd
    //   76: i2d
    //   77: <illegal opcode> JNT : ()Lpw;
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   87: pop2
    //   88: return
    //   89: goto -> 3
  }
  
  public pw zep() {
    // Byte code:
    //   0: goto -> 13
    //   3: sipush #255
    //   6: iconst_1
    //   7: <illegal opcode> JNT : (II)Lpw;
    //   12: areturn
    //   13: goto -> 3
  }
  
  public void method_25420(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {}
  
  public boolean method_25422() {
    return false;
  }
  
  static {
    // Byte code:
    //   0: ldc_w -483369747
    //   3: ldc_w 649420158
    //   6: ldc_w 1980681547
    //   9: imul
    //   10: iushr
    //   11: bipush #58
    //   13: ior
    //   14: ldc_w 1191575806
    //   17: iand
    //   18: anewarray java/lang/invoke/MethodHandle
    //   21: putstatic qup.zqw : [Ljava/lang/invoke/MethodHandle;
    //   24: goto -> 128
    //   27: bipush #30
    //   29: bipush #30
    //   31: bipush #35
    //   33: sipush #240
    //   36: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   41: checkcast pw
    //   44: putstatic qup.wzll : Lpw;
    //   47: bipush #40
    //   49: bipush #40
    //   51: bipush #45
    //   53: sipush #255
    //   56: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   61: checkcast pw
    //   64: putstatic qup.coe : Lpw;
    //   67: sipush #245
    //   70: sipush #245
    //   73: sipush #245
    //   76: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   81: checkcast pw
    //   84: putstatic qup.syn : Lpw;
    //   87: sipush #245
    //   90: sipush #245
    //   93: sipush #245
    //   96: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   101: checkcast pw
    //   104: putstatic qup.ymy : Lpw;
    //   107: bipush #60
    //   109: bipush #60
    //   111: bipush #65
    //   113: sipush #255
    //   116: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   121: checkcast pw
    //   124: putstatic qup.wce : Lpw;
    //   127: return
    //   128: goto -> 27
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 732
    //   3: dup2
    //   4: goto -> 1286
    //   7: swap
    //   8: dup
    //   9: invokevirtual length : ()I
    //   12: swap
    //   13: dup_x2
    //   14: pop
    //   15: goto -> 1021
    //   18: ishr
    //   19: swap
    //   20: iconst_0
    //   21: goto -> 974
    //   24: dup
    //   25: goto -> 1248
    //   28: pop2
    //   29: invokevirtual toString : ()Ljava/lang/String;
    //   32: iconst_0
    //   33: ldc qup
    //   35: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   38: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   41: astore #7
    //   43: iload #4
    //   45: goto -> 832
    //   48: ldc_w 597971932
    //   51: goto -> 1346
    //   54: ishl
    //   55: goto -> 1427
    //   58: isub
    //   59: goto -> 1238
    //   62: ior
    //   63: goto -> 310
    //   66: iadd
    //   67: goto -> 502
    //   70: sipush #176
    //   73: goto -> 196
    //   76: ldc_w 977231482
    //   79: goto -> 1336
    //   82: iadd
    //   83: goto -> 568
    //   86: ior
    //   87: goto -> 251
    //   90: aaload
    //   91: goto -> 998
    //   94: bipush #75
    //   96: goto -> 1312
    //   99: dup2_x2
    //   100: pop2
    //   101: dup2_x2
    //   102: dup2_x1
    //   103: pop2
    //   104: invokevirtual setCharAt : (IC)V
    //   107: goto -> 693
    //   110: lookupswitch default -> 1029, 358313073 -> 544, 1098117528 -> 891, 1123651283 -> 544, 1682012708 -> 904, 2118980499 -> 393
    //   160: isub
    //   161: goto -> 881
    //   164: iconst_1
    //   165: goto -> 583
    //   168: ldc_w 65534
    //   171: goto -> 596
    //   174: dup
    //   175: goto -> 948
    //   178: ixor
    //   179: goto -> 1127
    //   182: isub
    //   183: goto -> 344
    //   186: pop
    //   187: goto -> 1011
    //   190: ldc_w 2051853393
    //   193: goto -> 940
    //   196: ixor
    //   197: goto -> 94
    //   200: ldc_w 1468879680
    //   203: goto -> 634
    //   206: iadd
    //   207: goto -> 48
    //   210: ishr
    //   211: swap
    //   212: bipush #16
    //   214: goto -> 1142
    //   217: iand
    //   218: goto -> 626
    //   221: isub
    //   222: goto -> 1381
    //   225: ldc_w 2051853393
    //   228: goto -> 764
    //   231: sipush #219
    //   234: goto -> 944
    //   237: ixor
    //   238: goto -> 936
    //   241: isub
    //   242: goto -> 461
    //   245: ldc_w 1388345205
    //   248: goto -> 659
    //   251: bipush #21
    //   253: goto -> 1391
    //   256: pop2
    //   257: invokevirtual toString : ()Ljava/lang/String;
    //   260: ldc qup
    //   262: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   265: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   268: astore #6
    //   270: aload_3
    //   271: iconst_3
    //   272: aaload
    //   273: checkcast java/lang/String
    //   276: new java/lang/StringBuilder
    //   279: dup
    //   280: dup2_x1
    //   281: pop2
    //   282: invokespecial <init> : (Ljava/lang/String;)V
    //   285: ldc_w -1849258428
    //   288: goto -> 718
    //   291: swap
    //   292: aastore
    //   293: goto -> 669
    //   296: ldc_w 65535
    //   299: goto -> 417
    //   302: ixor
    //   303: goto -> 875
    //   306: iadd
    //   307: goto -> 495
    //   310: dup
    //   311: goto -> 296
    //   314: swap
    //   315: dup
    //   316: invokevirtual length : ()I
    //   319: swap
    //   320: dup_x2
    //   321: pop
    //   322: goto -> 475
    //   325: iadd
    //   326: goto -> 410
    //   329: ldc_w 1438775130
    //   332: goto -> 66
    //   335: pop
    //   336: goto -> 838
    //   339: iconst_1
    //   340: ishr
    //   341: goto -> 676
    //   344: ldc_w 1468879680
    //   347: goto -> 1409
    //   350: ldc_w 65534
    //   353: goto -> 1405
    //   356: dup2_x2
    //   357: pop2
    //   358: dup2_x2
    //   359: dup2_x1
    //   360: pop2
    //   361: invokevirtual setCharAt : (IC)V
    //   364: goto -> 186
    //   367: ishl
    //   368: goto -> 806
    //   371: ldc_w -929311424
    //   374: goto -> 1298
    //   377: dup
    //   378: goto -> 1242
    //   381: ldc_w 2119077380
    //   384: goto -> 178
    //   387: ldc_w 259808417
    //   390: goto -> 1282
    //   393: aload_0
    //   394: aload #7
    //   396: aload #6
    //   398: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   401: goto -> 1395
    //   404: ldc_w 132162261
    //   407: goto -> 451
    //   410: goto -> 7
    //   413: iadd
    //   414: goto -> 190
    //   417: iand
    //   418: goto -> 606
    //   421: ldc_w 32768
    //   424: goto -> 441
    //   427: swap
    //   428: iconst_5
    //   429: ishl
    //   430: goto -> 86
    //   433: pop
    //   434: goto -> 557
    //   437: ior
    //   438: goto -> 70
    //   441: iand
    //   442: goto -> 1183
    //   445: ldc_w 1211273087
    //   448: goto -> 630
    //   451: isub
    //   452: goto -> 200
    //   455: ldc_w 1517962541
    //   458: goto -> 798
    //   461: bipush #25
    //   463: goto -> 471
    //   466: bipush #79
    //   468: goto -> 1267
    //   471: iadd
    //   472: goto -> 739
    //   475: dup2
    //   476: goto -> 982
    //   479: pop
    //   480: goto -> 753
    //   483: iand
    //   484: goto -> 314
    //   487: dup
    //   488: goto -> 518
    //   491: ixor
    //   492: goto -> 291
    //   495: goto -> 1127
    //   498: imul
    //   499: goto -> 381
    //   502: ldc_w 701056124
    //   505: goto -> 610
    //   508: ldc_w 806172318
    //   511: goto -> 760
    //   514: isub
    //   515: goto -> 957
    //   518: ishr
    //   519: goto -> 919
    //   522: ldc_w -519035712
    //   525: goto -> 1089
    //   528: ldc_w 1973249997
    //   531: goto -> 302
    //   534: i2c
    //   535: goto -> 1435
    //   538: bipush #51
    //   540: ixor
    //   541: goto -> 642
    //   544: aload_0
    //   545: aload #7
    //   547: aload #5
    //   549: aload #6
    //   551: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   554: goto -> 1395
    //   557: dup2
    //   558: invokevirtual charAt : (I)C
    //   561: goto -> 928
    //   564: iadd
    //   565: goto -> 579
    //   568: goto -> 314
    //   571: dup
    //   572: goto -> 350
    //   575: iadd
    //   576: goto -> 466
    //   579: dup
    //   580: goto -> 768
    //   583: ior
    //   584: goto -> 1421
    //   587: bipush #97
    //   589: goto -> 575
    //   592: ior
    //   593: goto -> 1376
    //   596: iand
    //   597: goto -> 683
    //   600: ldc_w 132162261
    //   603: goto -> 182
    //   606: iconst_0
    //   607: goto -> 1439
    //   610: iadd
    //   611: goto -> 1005
    //   614: ldc_w 1517962541
    //   617: goto -> 1204
    //   620: if_icmpge -> 1058
    //   623: goto -> 479
    //   626: iconst_0
    //   627: goto -> 210
    //   630: iadd
    //   631: goto -> 225
    //   634: ixor
    //   635: goto -> 455
    //   638: iadd
    //   639: goto -> 571
    //   642: bipush #20
    //   644: goto -> 887
    //   647: ishr
    //   648: swap
    //   649: iconst_1
    //   650: goto -> 54
    //   653: ldc_w 1413054867
    //   656: goto -> 703
    //   659: isub
    //   660: goto -> 1340
    //   663: sipush #253
    //   666: goto -> 1044
    //   669: aload_2
    //   670: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   673: goto -> 816
    //   676: swap
    //   677: bipush #15
    //   679: ishl
    //   680: goto -> 437
    //   683: iconst_1
    //   684: goto -> 961
    //   687: ldc_w 1525427957
    //   690: goto -> 487
    //   693: pop
    //   694: goto -> 810
    //   697: ldc_w -117933383
    //   700: goto -> 687
    //   703: ixor
    //   704: goto -> 90
    //   707: iand
    //   708: goto -> 1188
    //   711: ishr
    //   712: swap
    //   713: bipush #15
    //   715: goto -> 1263
    //   718: ldc_w 1855002498
    //   721: goto -> 1123
    //   724: iadd
    //   725: goto -> 968
    //   728: ishl
    //   729: goto -> 782
    //   732: goto -> 1162
    //   735: iadd
    //   736: goto -> 329
    //   739: i2c
    //   740: goto -> 1255
    //   743: ldc_w 1272957935
    //   746: goto -> 749
    //   749: iadd
    //   750: goto -> 786
    //   753: dup2
    //   754: invokevirtual charAt : (I)C
    //   757: goto -> 538
    //   760: iadd
    //   761: goto -> 1360
    //   764: ixor
    //   765: goto -> 508
    //   768: ldc_w 65534
    //   771: goto -> 707
    //   774: getstatic qup.zqw : [Ljava/lang/invoke/MethodHandle;
    //   777: iload #10
    //   779: goto -> 600
    //   782: ior
    //   783: goto -> 932
    //   786: ldc_w 597971932
    //   789: goto -> 1387
    //   792: ldc_w 730666797
    //   795: goto -> 735
    //   798: iadd
    //   799: goto -> 1152
    //   802: ior
    //   803: goto -> 522
    //   806: ior
    //   807: goto -> 1138
    //   810: ldc_w 1954462967
    //   813: goto -> 387
    //   816: astore_0
    //   817: new java/lang/invoke/MutableCallSite
    //   820: dup
    //   821: aload_0
    //   822: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   825: areturn
    //   826: ldc_w 768847667
    //   829: goto -> 1225
    //   832: ldc_w 1600051856
    //   835: goto -> 1158
    //   838: aload_3
    //   839: iconst_0
    //   840: aaload
    //   841: checkcast java/lang/Integer
    //   844: invokevirtual intValue : ()I
    //   847: istore #4
    //   849: aload_3
    //   850: iconst_1
    //   851: aaload
    //   852: checkcast java/lang/String
    //   855: new java/lang/StringBuilder
    //   858: dup
    //   859: dup2_x1
    //   860: pop2
    //   861: invokespecial <init> : (Ljava/lang/String;)V
    //   864: ldc_w 440621375
    //   867: goto -> 1025
    //   870: bipush #88
    //   872: goto -> 58
    //   875: ldc_w 1413054867
    //   878: goto -> 491
    //   881: ldc_w 773581263
    //   884: goto -> 1119
    //   887: ixor
    //   888: goto -> 377
    //   891: aload_0
    //   892: aload #7
    //   894: aload #5
    //   896: aload #6
    //   898: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   901: goto -> 1395
    //   904: aload_0
    //   905: aload #7
    //   907: aload #5
    //   909: aload #6
    //   911: ldc qup
    //   913: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   916: goto -> 1395
    //   919: iadd
    //   920: goto -> 992
    //   923: dup
    //   924: iushr
    //   925: goto -> 237
    //   928: dup
    //   929: goto -> 1176
    //   932: dup
    //   933: goto -> 421
    //   936: iconst_0
    //   937: goto -> 802
    //   940: ixor
    //   941: goto -> 1302
    //   944: isub
    //   945: goto -> 870
    //   948: dup_x1
    //   949: ior
    //   950: goto -> 498
    //   953: ior
    //   954: goto -> 587
    //   957: iconst_3
    //   958: goto -> 724
    //   961: ishr
    //   962: swap
    //   963: bipush #15
    //   965: goto -> 728
    //   968: sipush #164
    //   971: goto -> 1316
    //   974: ishl
    //   975: goto -> 953
    //   978: pop
    //   979: goto -> 1271
    //   982: if_icmpge -> 28
    //   985: goto -> 433
    //   988: iconst_1
    //   989: goto -> 1108
    //   992: ldc_w -117932655
    //   995: goto -> 1054
    //   998: dup
    //   999: ifnonnull -> 1395
    //   1002: goto -> 335
    //   1005: ldc_w 1180651259
    //   1008: goto -> 160
    //   1011: ldc_w -1081284059
    //   1014: goto -> 371
    //   1017: dup
    //   1018: goto -> 168
    //   1021: dup2
    //   1022: goto -> 620
    //   1025: dup
    //   1026: goto -> 923
    //   1029: new java/lang/UnsupportedOperationException
    //   1032: dup
    //   1033: ldc_w 'Unsupported handle type!'
    //   1036: invokespecial <init> : (Ljava/lang/String;)V
    //   1039: athrow
    //   1040: iadd
    //   1041: goto -> 528
    //   1044: iadd
    //   1045: goto -> 1216
    //   1048: sipush #214
    //   1051: goto -> 638
    //   1054: ixor
    //   1055: goto -> 325
    //   1058: pop2
    //   1059: invokevirtual toString : ()Ljava/lang/String;
    //   1062: astore #5
    //   1064: aload_3
    //   1065: iconst_2
    //   1066: aaload
    //   1067: checkcast java/lang/String
    //   1070: new java/lang/StringBuilder
    //   1073: dup
    //   1074: dup2_x1
    //   1075: pop2
    //   1076: invokespecial <init> : (Ljava/lang/String;)V
    //   1079: ldc_w -682323070
    //   1082: goto -> 174
    //   1085: ior
    //   1086: goto -> 534
    //   1089: iand
    //   1090: goto -> 7
    //   1093: ixor
    //   1094: goto -> 1017
    //   1097: sipush #175
    //   1100: goto -> 1234
    //   1103: bipush #16
    //   1105: goto -> 18
    //   1108: ishr
    //   1109: swap
    //   1110: bipush #15
    //   1112: goto -> 1372
    //   1115: imul
    //   1116: goto -> 1208
    //   1119: iadd
    //   1120: goto -> 826
    //   1123: iand
    //   1124: goto -> 1259
    //   1127: swap
    //   1128: dup
    //   1129: invokevirtual length : ()I
    //   1132: swap
    //   1133: dup_x2
    //   1134: pop
    //   1135: goto -> 3
    //   1138: dup
    //   1139: goto -> 1212
    //   1142: ishl
    //   1143: goto -> 62
    //   1146: sipush #200
    //   1149: goto -> 564
    //   1152: ldc_w 1272957935
    //   1155: goto -> 206
    //   1158: iadd
    //   1159: goto -> 245
    //   1162: aload_3
    //   1163: iconst_4
    //   1164: aaload
    //   1165: checkcast java/lang/Integer
    //   1168: invokevirtual intValue : ()I
    //   1171: istore #10
    //   1173: goto -> 774
    //   1176: ldc_w 65534
    //   1179: iand
    //   1180: goto -> 339
    //   1183: bipush #15
    //   1185: goto -> 647
    //   1188: iconst_1
    //   1189: goto -> 711
    //   1192: sipush #177
    //   1195: goto -> 221
    //   1198: ldc_w -999607838
    //   1201: goto -> 483
    //   1204: iadd
    //   1205: goto -> 743
    //   1208: iadd
    //   1209: goto -> 164
    //   1212: iconst_0
    //   1213: goto -> 1221
    //   1216: bipush #92
    //   1218: goto -> 1417
    //   1221: iand
    //   1222: goto -> 1103
    //   1225: isub
    //   1226: goto -> 1366
    //   1229: bipush #50
    //   1231: goto -> 241
    //   1234: iadd
    //   1235: goto -> 231
    //   1238: i2c
    //   1239: goto -> 1324
    //   1242: ldc_w 65535
    //   1245: goto -> 217
    //   1248: ldc_w 63488
    //   1251: iand
    //   1252: goto -> 1350
    //   1255: dup
    //   1256: goto -> 99
    //   1259: iconst_0
    //   1260: goto -> 1413
    //   1263: ishl
    //   1264: goto -> 1085
    //   1267: ixor
    //   1268: goto -> 1097
    //   1271: dup2
    //   1272: invokevirtual charAt : (I)C
    //   1275: goto -> 24
    //   1278: ixor
    //   1279: goto -> 653
    //   1282: ishr
    //   1283: goto -> 76
    //   1286: if_icmpge -> 256
    //   1289: goto -> 978
    //   1292: ldc_w 1211273087
    //   1295: goto -> 413
    //   1298: dup_x1
    //   1299: goto -> 1115
    //   1302: ldc_w 806172318
    //   1305: goto -> 1040
    //   1308: iadd
    //   1309: goto -> 110
    //   1312: isub
    //   1313: goto -> 1048
    //   1316: isub
    //   1317: goto -> 1146
    //   1320: pop
    //   1321: goto -> 697
    //   1324: dup
    //   1325: dup2_x2
    //   1326: pop2
    //   1327: dup2_x2
    //   1328: dup2_x1
    //   1329: pop2
    //   1330: invokevirtual setCharAt : (IC)V
    //   1333: goto -> 1320
    //   1336: ixor
    //   1337: goto -> 306
    //   1340: ldc_w 1409015514
    //   1343: goto -> 1356
    //   1346: iadd
    //   1347: goto -> 1292
    //   1350: bipush #11
    //   1352: ishr
    //   1353: goto -> 427
    //   1356: isub
    //   1357: goto -> 792
    //   1360: ldc_w 1973249997
    //   1363: goto -> 1278
    //   1366: ldc_w 1201812542
    //   1369: goto -> 1308
    //   1372: ishl
    //   1373: goto -> 592
    //   1376: bipush #21
    //   1378: goto -> 514
    //   1381: sipush #143
    //   1384: goto -> 1093
    //   1387: iadd
    //   1388: goto -> 445
    //   1391: ixor
    //   1392: goto -> 1192
    //   1395: dup
    //   1396: getstatic qup.zqw : [Ljava/lang/invoke/MethodHandle;
    //   1399: swap
    //   1400: iload #10
    //   1402: goto -> 404
    //   1405: iand
    //   1406: goto -> 988
    //   1409: ixor
    //   1410: goto -> 614
    //   1413: ior
    //   1414: goto -> 1198
    //   1417: ixor
    //   1418: goto -> 1229
    //   1421: ldc_w 536872975
    //   1424: goto -> 1431
    //   1427: ior
    //   1428: goto -> 663
    //   1431: iand
    //   1432: goto -> 82
    //   1435: dup
    //   1436: goto -> 356
    //   1439: ishr
    //   1440: swap
    //   1441: bipush #16
    //   1443: goto -> 367
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 892
    //   3: i2c
    //   4: goto -> 1309
    //   7: isub
    //   8: goto -> 238
    //   11: swap
    //   12: dup
    //   13: invokevirtual length : ()I
    //   16: swap
    //   17: dup_x2
    //   18: pop
    //   19: goto -> 478
    //   22: pop
    //   23: goto -> 461
    //   26: swap
    //   27: dup
    //   28: invokevirtual length : ()I
    //   31: swap
    //   32: dup_x2
    //   33: pop
    //   34: goto -> 510
    //   37: ixor
    //   38: goto -> 784
    //   41: ishl
    //   42: ior
    //   43: goto -> 117
    //   46: iand
    //   47: goto -> 26
    //   50: ishr
    //   51: swap
    //   52: iconst_4
    //   53: goto -> 258
    //   56: isub
    //   57: goto -> 500
    //   60: ishl
    //   61: goto -> 849
    //   64: ldc_w 927208757
    //   67: goto -> 371
    //   70: ixor
    //   71: goto -> 80
    //   74: if_icmpge -> 1329
    //   77: goto -> 391
    //   80: bipush #71
    //   82: goto -> 482
    //   85: sipush #180
    //   88: goto -> 56
    //   91: ldc_w 1455687933
    //   94: goto -> 904
    //   97: iconst_1
    //   98: goto -> 547
    //   101: goto -> 124
    //   104: ixor
    //   105: goto -> 365
    //   108: ishl
    //   109: goto -> 1313
    //   112: bipush #64
    //   114: goto -> 273
    //   117: sipush #153
    //   120: ixor
    //   121: goto -> 558
    //   124: swap
    //   125: dup
    //   126: invokevirtual length : ()I
    //   129: swap
    //   130: dup_x2
    //   131: pop
    //   132: goto -> 201
    //   135: iconst_0
    //   136: goto -> 1230
    //   139: ldc_w 32768
    //   142: goto -> 437
    //   145: ishr
    //   146: goto -> 1245
    //   149: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   152: goto -> 1139
    //   155: lookupswitch default -> 1264, 306298629 -> 303, 1064488309 -> 1133, 1273674343 -> 691, 1289306292 -> 149
    //   196: bipush #11
    //   198: goto -> 752
    //   201: dup2
    //   202: goto -> 74
    //   205: isub
    //   206: goto -> 703
    //   209: iconst_1
    //   210: ior
    //   211: goto -> 514
    //   214: dup
    //   215: ldc_w 32768
    //   218: goto -> 1220
    //   221: aload_2
    //   222: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   225: goto -> 339
    //   228: dup
    //   229: goto -> 551
    //   232: ldc_w 743849752
    //   235: goto -> 725
    //   238: ldc_w 1640530816
    //   241: goto -> 496
    //   244: dup
    //   245: ldc_w 65520
    //   248: goto -> 1128
    //   251: dup
    //   252: ldc_w 65520
    //   255: goto -> 798
    //   258: ishl
    //   259: goto -> 794
    //   262: ldc_w 481535500
    //   265: goto -> 327
    //   268: swap
    //   269: aastore
    //   270: goto -> 221
    //   273: iadd
    //   274: goto -> 895
    //   277: sipush #185
    //   280: goto -> 1358
    //   283: isub
    //   284: goto -> 268
    //   287: dup
    //   288: goto -> 1255
    //   291: ldc_w 2032107453
    //   294: goto -> 594
    //   297: ldc_w 1652699343
    //   300: goto -> 1181
    //   303: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   306: goto -> 1139
    //   309: ldc_w -2106547891
    //   312: goto -> 748
    //   315: iadd
    //   316: goto -> 790
    //   319: isub
    //   320: goto -> 1063
    //   323: iadd
    //   324: goto -> 886
    //   327: ixor
    //   328: goto -> 291
    //   331: isub
    //   332: goto -> 155
    //   335: i2c
    //   336: goto -> 736
    //   339: astore_0
    //   340: new java/lang/invoke/MutableCallSite
    //   343: dup
    //   344: aload_0
    //   345: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   348: areturn
    //   349: ldc_w 1058014374
    //   352: goto -> 1108
    //   355: iand
    //   356: goto -> 1382
    //   359: ldc_w 232342227
    //   362: goto -> 331
    //   365: sipush #189
    //   368: goto -> 1226
    //   371: ixor
    //   372: goto -> 425
    //   375: isub
    //   376: goto -> 565
    //   379: ixor
    //   380: goto -> 1317
    //   383: iand
    //   384: iconst_5
    //   385: goto -> 729
    //   388: goto -> 930
    //   391: pop
    //   392: goto -> 581
    //   395: aaload
    //   396: goto -> 1209
    //   399: ldc_w 63488
    //   402: goto -> 355
    //   405: ishr
    //   406: swap
    //   407: bipush #12
    //   409: goto -> 647
    //   412: ldc_w 1547372726
    //   415: goto -> 283
    //   418: sipush #217
    //   421: isub
    //   422: goto -> 251
    //   425: ldc_w 639113789
    //   428: goto -> 656
    //   431: ldc_w 32272441
    //   434: goto -> 1177
    //   437: iand
    //   438: goto -> 1123
    //   441: if_icmpge -> 998
    //   444: goto -> 678
    //   447: iadd
    //   448: goto -> 908
    //   451: ior
    //   452: goto -> 924
    //   455: ldc_w 280983786
    //   458: goto -> 7
    //   461: ldc_w -165894404
    //   464: goto -> 975
    //   467: dup2_x2
    //   468: pop2
    //   469: dup2_x2
    //   470: dup2_x1
    //   471: pop2
    //   472: invokevirtual setCharAt : (IC)V
    //   475: goto -> 652
    //   478: dup2
    //   479: goto -> 1078
    //   482: isub
    //   483: goto -> 1069
    //   486: iand
    //   487: goto -> 11
    //   490: ldc_w -1028824437
    //   493: goto -> 714
    //   496: isub
    //   497: goto -> 1362
    //   500: sipush #170
    //   503: goto -> 205
    //   506: isub
    //   507: goto -> 64
    //   510: dup2
    //   511: goto -> 441
    //   514: ldc_w 572397
    //   517: iand
    //   518: goto -> 807
    //   521: dup
    //   522: goto -> 467
    //   525: getstatic qup.zqw : [Ljava/lang/invoke/MethodHandle;
    //   528: iload #10
    //   530: goto -> 623
    //   533: sipush #221
    //   536: ixor
    //   537: goto -> 214
    //   540: sipush #193
    //   543: isub
    //   544: goto -> 1059
    //   547: ixor
    //   548: goto -> 1205
    //   551: ldc_w 49152
    //   554: iand
    //   555: goto -> 1047
    //   558: dup
    //   559: ldc_w 65504
    //   562: goto -> 383
    //   565: ldc_w 1809576302
    //   568: goto -> 506
    //   571: ldc_w 1686792050
    //   574: goto -> 900
    //   577: iadd
    //   578: goto -> 101
    //   581: dup2
    //   582: invokevirtual charAt : (I)C
    //   585: goto -> 540
    //   588: sipush #185
    //   591: goto -> 841
    //   594: iadd
    //   595: goto -> 629
    //   598: dup2
    //   599: invokevirtual charAt : (I)C
    //   602: goto -> 287
    //   605: iand
    //   606: goto -> 779
    //   609: iadd
    //   610: goto -> 135
    //   613: ldc_w 61440
    //   616: goto -> 605
    //   619: dup
    //   620: goto -> 1283
    //   623: ldc_w 1058014374
    //   626: goto -> 379
    //   629: ldc_w 1582897736
    //   632: goto -> 1094
    //   635: ldc_w -116562694
    //   638: goto -> 609
    //   641: bipush #37
    //   643: isub
    //   644: goto -> 244
    //   647: ishl
    //   648: ior
    //   649: goto -> 641
    //   652: pop
    //   653: goto -> 918
    //   656: ixor
    //   657: goto -> 91
    //   660: ishl
    //   661: ior
    //   662: goto -> 3
    //   665: ldc_w 1640530816
    //   668: goto -> 1169
    //   671: sipush #213
    //   674: iadd
    //   675: goto -> 533
    //   678: pop
    //   679: goto -> 598
    //   682: pop
    //   683: goto -> 388
    //   686: ishl
    //   687: ior
    //   688: goto -> 671
    //   691: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   694: goto -> 1139
    //   697: ldc_w 33026
    //   700: goto -> 1251
    //   703: dup
    //   704: goto -> 139
    //   707: ishr
    //   708: swap
    //   709: bipush #12
    //   711: goto -> 108
    //   714: ixor
    //   715: goto -> 914
    //   718: ishr
    //   719: swap
    //   720: bipush #12
    //   722: goto -> 41
    //   725: isub
    //   726: goto -> 1053
    //   729: ishr
    //   730: swap
    //   731: bipush #11
    //   733: goto -> 686
    //   736: dup
    //   737: dup2_x2
    //   738: pop2
    //   739: dup2_x2
    //   740: dup2_x1
    //   741: pop2
    //   742: invokevirtual setCharAt : (IC)V
    //   745: goto -> 1216
    //   748: ishr
    //   749: goto -> 1260
    //   752: isub
    //   753: goto -> 1164
    //   756: iconst_0
    //   757: istore #11
    //   759: aload_3
    //   760: iconst_4
    //   761: aaload
    //   762: checkcast java/lang/Integer
    //   765: invokevirtual intValue : ()I
    //   768: istore #10
    //   770: goto -> 525
    //   773: ldc_w -1608456171
    //   776: goto -> 486
    //   779: bipush #12
    //   781: goto -> 50
    //   784: ldc_w 1547372726
    //   787: goto -> 1084
    //   790: i2c
    //   791: goto -> 521
    //   794: ior
    //   795: goto -> 1147
    //   798: iand
    //   799: iconst_4
    //   800: goto -> 405
    //   803: isub
    //   804: goto -> 85
    //   807: iadd
    //   808: goto -> 1120
    //   811: ldc_w 1688665413
    //   814: goto -> 375
    //   817: ldc_w 366230062
    //   820: goto -> 1368
    //   823: ixor
    //   824: goto -> 232
    //   827: ixor
    //   828: goto -> 577
    //   831: dup
    //   832: getstatic qup.zqw : [Ljava/lang/invoke/MethodHandle;
    //   835: swap
    //   836: iload #10
    //   838: goto -> 349
    //   841: ixor
    //   842: goto -> 619
    //   845: iand
    //   846: goto -> 1279
    //   849: ior
    //   850: goto -> 335
    //   853: ldc_w 316638117
    //   856: goto -> 1158
    //   859: pop2
    //   860: invokevirtual toString : ()Ljava/lang/String;
    //   863: astore #5
    //   865: aload_3
    //   866: iconst_2
    //   867: aaload
    //   868: checkcast java/lang/String
    //   871: new java/lang/StringBuilder
    //   874: dup
    //   875: dup2_x1
    //   876: pop2
    //   877: invokespecial <init> : (Ljava/lang/String;)V
    //   880: ldc_w -414308656
    //   883: goto -> 490
    //   886: ldc_w 366230062
    //   889: goto -> 823
    //   892: goto -> 756
    //   895: bipush #110
    //   897: goto -> 315
    //   900: isub
    //   901: goto -> 1372
    //   904: isub
    //   905: goto -> 297
    //   908: sipush #208
    //   911: goto -> 1034
    //   914: iconst_0
    //   915: goto -> 451
    //   918: ldc_w 1689233544
    //   921: goto -> 1195
    //   924: ldc_w 1108619268
    //   927: goto -> 46
    //   930: aload_3
    //   931: iconst_0
    //   932: aaload
    //   933: checkcast java/lang/Integer
    //   936: invokevirtual intValue : ()I
    //   939: istore #4
    //   941: aload_3
    //   942: iconst_1
    //   943: aaload
    //   944: checkcast java/lang/String
    //   947: new java/lang/StringBuilder
    //   950: dup
    //   951: dup2_x1
    //   952: pop2
    //   953: invokespecial <init> : (Ljava/lang/String;)V
    //   956: ldc_w 369996430
    //   959: goto -> 635
    //   962: nop
    //   963: nop
    //   964: nop
    //   965: nop
    //   966: nop
    //   967: athrow
    //   968: swap
    //   969: iconst_2
    //   970: ishl
    //   971: ior
    //   972: goto -> 418
    //   975: ldc_w 145973427
    //   978: ishl
    //   979: goto -> 209
    //   982: iadd
    //   983: goto -> 817
    //   986: ishr
    //   987: swap
    //   988: iconst_5
    //   989: goto -> 1185
    //   992: ishr
    //   993: swap
    //   994: iconst_1
    //   995: goto -> 60
    //   998: pop2
    //   999: invokevirtual toString : ()Ljava/lang/String;
    //   1002: iconst_0
    //   1003: ldc qup
    //   1005: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1008: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1011: astore #6
    //   1013: aload_3
    //   1014: iconst_3
    //   1015: aaload
    //   1016: checkcast java/lang/String
    //   1019: new java/lang/StringBuilder
    //   1022: dup
    //   1023: dup2_x1
    //   1024: pop2
    //   1025: invokespecial <init> : (Ljava/lang/String;)V
    //   1028: ldc_w -296052439
    //   1031: goto -> 309
    //   1034: ixor
    //   1035: goto -> 588
    //   1038: goto -> 221
    //   1041: ldc_w 245004275
    //   1044: goto -> 323
    //   1047: bipush #14
    //   1049: ishr
    //   1050: goto -> 968
    //   1053: ldc_w 32272441
    //   1056: goto -> 319
    //   1059: dup
    //   1060: goto -> 613
    //   1063: ldc_w 280983786
    //   1066: goto -> 1378
    //   1069: bipush #45
    //   1071: goto -> 447
    //   1074: ior
    //   1075: goto -> 697
    //   1078: if_icmpge -> 859
    //   1081: goto -> 1112
    //   1084: isub
    //   1085: goto -> 395
    //   1088: ldc_w 743849752
    //   1091: goto -> 1234
    //   1094: iadd
    //   1095: goto -> 811
    //   1098: ior
    //   1099: goto -> 112
    //   1102: swap
    //   1103: iconst_0
    //   1104: ishl
    //   1105: goto -> 1116
    //   1108: ixor
    //   1109: goto -> 571
    //   1112: pop
    //   1113: goto -> 1238
    //   1116: ior
    //   1117: goto -> 1303
    //   1120: goto -> 11
    //   1123: bipush #15
    //   1125: goto -> 992
    //   1128: iand
    //   1129: iconst_4
    //   1130: goto -> 718
    //   1133: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1136: goto -> 1139
    //   1139: iload #11
    //   1141: ifeq -> 831
    //   1144: goto -> 1038
    //   1147: bipush #54
    //   1149: goto -> 104
    //   1152: bipush #16
    //   1154: ishr
    //   1155: goto -> 1102
    //   1158: ldc_w -479146616
    //   1161: goto -> 145
    //   1164: bipush #77
    //   1166: goto -> 803
    //   1169: isub
    //   1170: goto -> 1323
    //   1173: isub
    //   1174: goto -> 1041
    //   1177: isub
    //   1178: goto -> 455
    //   1181: isub
    //   1182: goto -> 359
    //   1185: ishl
    //   1186: goto -> 1098
    //   1189: ishr
    //   1190: swap
    //   1191: iconst_1
    //   1192: goto -> 660
    //   1195: dup
    //   1196: swap
    //   1197: ixor
    //   1198: goto -> 97
    //   1201: ixor
    //   1202: goto -> 412
    //   1205: iadd
    //   1206: goto -> 1300
    //   1209: dup
    //   1210: ifnonnull -> 1139
    //   1213: goto -> 682
    //   1216: pop
    //   1217: goto -> 853
    //   1220: iand
    //   1221: bipush #15
    //   1223: goto -> 1189
    //   1226: ixor
    //   1227: goto -> 277
    //   1230: ior
    //   1231: goto -> 773
    //   1234: isub
    //   1235: goto -> 431
    //   1238: dup2
    //   1239: invokevirtual charAt : (I)C
    //   1242: goto -> 228
    //   1245: ldc_w 1236866
    //   1248: goto -> 827
    //   1251: iand
    //   1252: goto -> 124
    //   1255: iconst_0
    //   1256: iand
    //   1257: goto -> 1152
    //   1260: iconst_0
    //   1261: goto -> 1074
    //   1264: new java/lang/UnsupportedOperationException
    //   1267: dup
    //   1268: ldc_w 'Unsupported handle type!'
    //   1271: invokespecial <init> : (Ljava/lang/String;)V
    //   1274: athrow
    //   1275: dup
    //   1276: goto -> 399
    //   1279: iconst_4
    //   1280: goto -> 707
    //   1283: ldc_w 65520
    //   1286: goto -> 845
    //   1289: dup2_x2
    //   1290: pop2
    //   1291: dup2_x2
    //   1292: dup2_x1
    //   1293: pop2
    //   1294: invokevirtual setCharAt : (IC)V
    //   1297: goto -> 22
    //   1300: goto -> 26
    //   1303: sipush #189
    //   1306: goto -> 70
    //   1309: dup
    //   1310: goto -> 1289
    //   1313: ior
    //   1314: goto -> 1275
    //   1317: ldc_w 1686792050
    //   1320: goto -> 1173
    //   1323: ldc_w 1790897837
    //   1326: goto -> 37
    //   1329: pop2
    //   1330: invokevirtual toString : ()Ljava/lang/String;
    //   1333: ldc qup
    //   1335: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1338: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1341: invokevirtual returnType : ()Ljava/lang/Class;
    //   1344: astore #7
    //   1346: aload_0
    //   1347: aload #6
    //   1349: aload #5
    //   1351: aload #7
    //   1353: iload #4
    //   1355: goto -> 262
    //   1358: isub
    //   1359: goto -> 196
    //   1362: ldc_w 1790897837
    //   1365: goto -> 1201
    //   1368: ixor
    //   1369: goto -> 1088
    //   1372: ldc_w 245004275
    //   1375: goto -> 982
    //   1378: isub
    //   1379: goto -> 665
    //   1382: bipush #11
    //   1384: goto -> 986
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\qup.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */