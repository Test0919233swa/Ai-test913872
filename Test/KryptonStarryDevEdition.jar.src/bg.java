import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_1792;

public class bg extends usf {
  public to jw;
  
  public dc wb;
  
  public int dk;
  
  public boolean mux;
  
  public static final MethodHandle[] tjp = new MethodHandle[-839262150 * -839262150 ^ 0xD9398D4A];
  
  public bg() {
    // Byte code:
    //   0: goto -> 424
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: dconst_0
    //   10: ldc2_w 5.0
    //   13: dconst_1
    //   14: dconst_1
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   20: checkcast dc
    //   23: putfield wb : Ldc;
    //   26: aload_0
    //   27: iconst_2
    //   28: anewarray qee
    //   31: dup
    //   32: iconst_0
    //   33: aload_0
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   39: aastore
    //   40: dup
    //   41: iconst_1
    //   42: aload_0
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   48: aastore
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   54: return
    //   55: pop2
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   61: iconst_m1
    //   62: <illegal opcode> JNT : ()Lyb;
    //   67: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   70: aload_0
    //   71: ldc -225850578
    //   73: dup
    //   74: iand
    //   75: iconst_0
    //   76: ior
    //   77: ldc 203686016
    //   79: iand
    //   80: ldc '６￪ￄￆ'
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   87: checkcast java/lang/StringBuilder
    //   90: goto -> 456
    //   93: aload_0
    //   94: ldc -1205873724
    //   96: ldc 377565663
    //   98: isub
    //   99: iconst_0
    //   100: ior
    //   101: ldc 1375754760
    //   103: iand
    //   104: ldc '⃵㫵㩵㟵ၵ⩵㟵㩵㋵㛵'
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   111: checkcast java/lang/StringBuilder
    //   114: goto -> 117
    //   117: swap
    //   118: ldc -638146361
    //   120: ldc 2082766384
    //   122: dup2
    //   123: iadd
    //   124: isub
    //   125: ishr
    //   126: bipush #-26
    //   128: ixor
    //   129: dup2
    //   130: if_icmpge -> 427
    //   133: pop
    //   134: dup2
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   140: bipush #117
    //   142: ixor
    //   143: dup
    //   144: ldc 65520
    //   146: iand
    //   147: iconst_4
    //   148: ishr
    //   149: swap
    //   150: bipush #12
    //   152: ishl
    //   153: ior
    //   154: dup
    //   155: ldc 65024
    //   157: iand
    //   158: bipush #9
    //   160: ishr
    //   161: swap
    //   162: bipush #7
    //   164: ishl
    //   165: ior
    //   166: dup
    //   167: ldc 65534
    //   169: iand
    //   170: iconst_1
    //   171: ishr
    //   172: swap
    //   173: bipush #15
    //   175: ishl
    //   176: ior
    //   177: dup
    //   178: ldc 65024
    //   180: iand
    //   181: bipush #9
    //   183: ishr
    //   184: swap
    //   185: bipush #7
    //   187: ishl
    //   188: ior
    //   189: i2c
    //   190: dup
    //   191: dup2_x2
    //   192: pop2
    //   193: dup2_x2
    //   194: dup2_x1
    //   195: pop2
    //   196: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   201: pop
    //   202: ldc -1005344067
    //   204: ldc -1567146602
    //   206: isub
    //   207: ldc 561802534
    //   209: ixor
    //   210: iadd
    //   211: swap
    //   212: goto -> 117
    //   215: swap
    //   216: ldc 2015973000
    //   218: dup
    //   219: ior
    //   220: bipush #34
    //   222: ior
    //   223: ldc -2087681925
    //   225: iand
    //   226: dup2
    //   227: if_icmpge -> 55
    //   230: pop
    //   231: dup2
    //   232: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   237: dup
    //   238: ldc 64512
    //   240: iand
    //   241: bipush #10
    //   243: ishr
    //   244: swap
    //   245: bipush #6
    //   247: ishl
    //   248: ior
    //   249: dup
    //   250: ldc 65408
    //   252: iand
    //   253: bipush #7
    //   255: ishr
    //   256: swap
    //   257: bipush #9
    //   259: ishl
    //   260: ior
    //   261: sipush #239
    //   264: isub
    //   265: bipush #59
    //   267: isub
    //   268: sipush #171
    //   271: isub
    //   272: i2c
    //   273: dup
    //   274: dup2_x2
    //   275: pop2
    //   276: dup2_x2
    //   277: dup2_x1
    //   278: pop2
    //   279: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   284: pop
    //   285: ldc -232370658
    //   287: ldc -1844614268
    //   289: ldc -139705877
    //   291: isub
    //   292: iadd
    //   293: iconst_0
    //   294: ior
    //   295: ldc 1627914313
    //   297: iand
    //   298: iadd
    //   299: swap
    //   300: goto -> 215
    //   303: pop2
    //   304: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   309: <illegal opcode> JNT : ()Lep;
    //   314: ldc ep
    //   316: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   321: checkcast to
    //   324: putfield jw : Lto;
    //   327: aload_0
    //   328: ldc 712832874
    //   330: ldc -290668188
    //   332: dup
    //   333: ior
    //   334: imul
    //   335: iconst_0
    //   336: ior
    //   337: ldc 151007237
    //   339: iand
    //   340: ldc '??󟸿'
    //   342: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   347: checkcast java/lang/StringBuilder
    //   350: goto -> 353
    //   353: swap
    //   354: ldc -1337100802
    //   356: dup
    //   357: isub
    //   358: iconst_5
    //   359: ior
    //   360: ldc 332541037
    //   362: iand
    //   363: dup2
    //   364: if_icmpge -> 3
    //   367: pop
    //   368: dup2
    //   369: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   374: dup
    //   375: ldc 65504
    //   377: iand
    //   378: iconst_5
    //   379: ishr
    //   380: swap
    //   381: bipush #11
    //   383: ishl
    //   384: ior
    //   385: bipush #8
    //   387: ixor
    //   388: bipush #84
    //   390: iadd
    //   391: sipush #154
    //   394: ixor
    //   395: sipush #162
    //   398: iadd
    //   399: i2c
    //   400: dup
    //   401: dup2_x2
    //   402: pop2
    //   403: dup2_x2
    //   404: dup2_x1
    //   405: pop2
    //   406: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   411: pop
    //   412: ldc -1068424406
    //   414: dup
    //   415: ishr
    //   416: ldc -1043383
    //   418: ixor
    //   419: iadd
    //   420: swap
    //   421: goto -> 353
    //   424: goto -> 93
    //   427: pop2
    //   428: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   433: ldc -2025852485
    //   435: ldc -1734399732
    //   437: iadd
    //   438: iconst_0
    //   439: ior
    //   440: ldc 1610629136
    //   442: iand
    //   443: ldc 'ЬҔҒ҈҄ѬҒѼѰѬ҂҂ҜϪѺ҈҂ѲҐϪҒ҈ҒѴ҄ϪѼ҆ϪҜ҈ҔҎϪ҈ѶѶϪѺѬ҆Ѳ'
    //   445: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   450: checkcast java/lang/StringBuilder
    //   453: goto -> 215
    //   456: swap
    //   457: ldc -940769969
    //   459: dup
    //   460: ishr
    //   461: sipush #-28707
    //   464: ixor
    //   465: dup2
    //   466: if_icmpge -> 303
    //   469: pop
    //   470: dup2
    //   471: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   476: bipush #72
    //   478: ixor
    //   479: bipush #13
    //   481: isub
    //   482: dup
    //   483: ldc 65534
    //   485: iand
    //   486: iconst_1
    //   487: ishr
    //   488: swap
    //   489: bipush #15
    //   491: ishl
    //   492: ior
    //   493: bipush #9
    //   495: iadd
    //   496: sipush #156
    //   499: iadd
    //   500: i2c
    //   501: dup
    //   502: dup2_x2
    //   503: pop2
    //   504: dup2_x2
    //   505: dup2_x1
    //   506: pop2
    //   507: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   512: pop
    //   513: ldc -1993242936
    //   515: ldc -447774421
    //   517: iadd
    //   518: ldc 1853949938
    //   520: ixor
    //   521: iadd
    //   522: swap
    //   523: goto -> 456
  }
  
  public static int yio(int paramInt) {
    return (paramInt < 9) ? (36 + paramInt) : paramInt;
  }
  
  public void mg() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   12: return
  }
  
  public void q() {
    // Byte code:
    //   0: goto -> 24
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: aload_0
    //   10: iconst_0
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   16: aload_0
    //   17: iconst_0
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   23: return
    //   24: goto -> 3
  }
  
  @bd
  public void irs(od paramod) {
    // Byte code:
    //   0: goto -> 18
    //   3: ldc_w 223246369
    //   6: ldc_w 174905554
    //   9: ishl
    //   10: ldc_w 696351287
    //   13: ixor
    //   14: istore_2
    //   15: goto -> 87
    //   18: ldc_w 387577469
    //   21: istore_2
    //   22: goto -> 140
    //   25: ldc_w -1314311837
    //   28: ldc_w -2063477016
    //   31: dup2
    //   32: imul
    //   33: imul
    //   34: ishl
    //   35: ldc_w 176441860
    //   38: ior
    //   39: ldc_w -543270115
    //   42: iand
    //   43: istore_2
    //   44: goto -> 87
    //   47: aload_0
    //   48: iconst_1
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   54: aload_0
    //   55: aload_0
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   71: return
    //   72: aload_0
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   83: ifnonnull -> 25
    //   86: return
    //   87: iload_2
    //   88: ldc_w 1003777897
    //   91: ixor
    //   92: ldc_w 12452838
    //   95: ixor
    //   96: ldc_w 684922831
    //   99: isub
    //   100: ldc_w 1840202954
    //   103: ixor
    //   104: ldc_w 1382442241
    //   107: iadd
    //   108: ldc_w 575019262
    //   111: ixor
    //   112: lookupswitch default -> 47, -723712038 -> 72, 1248123020 -> 47
    //   140: aload_0
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   146: <illegal opcode> JNT : ()Lep;
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   156: ifne -> 3
    //   159: return
  }
  
  @bd
  public void gd(mk parammk) {
    // Byte code:
    //   0: goto -> 453
    //   3: ldc_w -1665308206
    //   6: ldc_w 1018658137
    //   9: ldc_w 776843088
    //   12: isub
    //   13: iadd
    //   14: ldc_w -1267819222
    //   17: ixor
    //   18: istore #7
    //   20: goto -> 581
    //   23: aload_0
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   34: aload_0
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   55: iload #4
    //   57: <illegal opcode> JNT : (I)I
    //   62: bipush #40
    //   64: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   69: aload_0
    //   70: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   85: aload_0
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   101: return
    //   102: aload_0
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   108: <illegal opcode> JNT : ()Lep;
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   118: ifeq -> 131
    //   121: aload_0
    //   122: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   127: ifne -> 192
    //   130: return
    //   131: ldc_w -308478791
    //   134: dup
    //   135: isub
    //   136: ldc_w 636389597
    //   139: ixor
    //   140: istore #7
    //   142: goto -> 581
    //   145: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   150: checkcast fa
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   158: checkcast nc
    //   161: ldc_w ap
    //   164: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lusf;
    //   169: checkcast ap
    //   172: astore_2
    //   173: aload_2
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   179: ifeq -> 208
    //   182: aload_2
    //   183: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   188: ifeq -> 208
    //   191: return
    //   192: ldc_w 82271981
    //   195: ldc_w -81136029
    //   198: iushr
    //   199: ldc_w 1941458809
    //   202: ixor
    //   203: istore #7
    //   205: goto -> 581
    //   208: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   213: checkcast fa
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   221: checkcast nc
    //   224: ldc_w tn
    //   227: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lusf;
    //   232: checkcast tn
    //   235: astore_3
    //   236: aload_3
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   242: ifeq -> 3
    //   245: aload_3
    //   246: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   251: ifeq -> 3
    //   254: return
    //   255: aload_0
    //   256: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   266: istore #6
    //   268: iload #6
    //   270: iconst_m1
    //   271: if_icmpne -> 485
    //   274: return
    //   275: aload_0
    //   276: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   286: ifnonnull -> 145
    //   289: return
    //   290: ldc_w -1781987323
    //   293: dup
    //   294: iushr
    //   295: ldc_w 771468473
    //   298: ixor
    //   299: istore #7
    //   301: goto -> 648
    //   304: aload_0
    //   305: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   310: ifle -> 435
    //   313: aload_0
    //   314: dup
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   320: iconst_1
    //   321: isub
    //   322: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   327: return
    //   328: aload_0
    //   329: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   334: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   339: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   344: astore #4
    //   346: aload #4
    //   348: bipush #40
    //   350: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   355: astore #5
    //   357: aload #5
    //   359: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   364: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   369: if_acmpne -> 290
    //   372: aload_0
    //   373: aload_0
    //   374: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   379: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   384: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   389: return
    //   390: ldc_w -1090062863
    //   393: ldc_w -557693607
    //   396: dup
    //   397: imul
    //   398: ishr
    //   399: ldc_w -124833803
    //   402: ixor
    //   403: istore #7
    //   405: goto -> 648
    //   408: aload_0
    //   409: iconst_0
    //   410: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   415: aload_0
    //   416: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   421: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   426: istore #4
    //   428: iload #4
    //   430: iconst_m1
    //   431: if_icmpne -> 23
    //   434: return
    //   435: ldc_w 531131210
    //   438: dup
    //   439: imul
    //   440: ldc_w 94440103
    //   443: ior
    //   444: ldc_w -1884734809
    //   447: iand
    //   448: istore #7
    //   450: goto -> 581
    //   453: ldc_w -943964530
    //   456: istore #7
    //   458: goto -> 275
    //   461: aload_0
    //   462: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   467: ifle -> 390
    //   470: aload_0
    //   471: dup
    //   472: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   477: iconst_1
    //   478: isub
    //   479: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   484: return
    //   485: aload_0
    //   486: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   491: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   496: aload_0
    //   497: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   502: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   507: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   512: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   517: iload #6
    //   519: <illegal opcode> JNT : (I)I
    //   524: bipush #40
    //   526: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   531: aload_0
    //   532: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   537: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   542: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   547: aload_0
    //   548: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   553: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   558: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   563: aload_0
    //   564: aload_0
    //   565: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   570: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   575: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   580: return
    //   581: iload #7
    //   583: ldc_w 486438663
    //   586: isub
    //   587: ldc_w 1279307656
    //   590: isub
    //   591: ldc_w 1321633477
    //   594: isub
    //   595: ldc_w 1049754703
    //   598: ixor
    //   599: ldc_w 625738835
    //   602: isub
    //   603: ldc_w 2026908216
    //   606: iadd
    //   607: lookupswitch default -> 408, -1493348949 -> 328, -1386862665 -> 102, -653053692 -> 304, 1015977729 -> 408
    //   648: iload #7
    //   650: ldc_w 533487156
    //   653: iadd
    //   654: ldc_w 1636712290
    //   657: iadd
    //   658: ldc_w 1037671349
    //   661: isub
    //   662: ldc_w 765187068
    //   665: iadd
    //   666: ldc_w 24259781
    //   669: iadd
    //   670: ldc_w 1364081519
    //   673: isub
    //   674: lookupswitch default -> 461, 682735529 -> 255, 1251388460 -> 461
  }
  
  public int pds(class_1792 paramclass_1792) {
    // Byte code:
    //   0: goto -> 49
    //   3: iload_3
    //   4: bipush #36
    //   6: if_icmpge -> 153
    //   9: aload_2
    //   10: iload_3
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   16: aload_1
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   22: ifeq -> 175
    //   25: iload_3
    //   26: ireturn
    //   27: aload_0
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   43: astore_2
    //   44: iconst_0
    //   45: istore_3
    //   46: goto -> 116
    //   49: ldc_w 990945765
    //   52: istore #4
    //   54: goto -> 137
    //   57: iload #4
    //   59: ldc_w 521717627
    //   62: iadd
    //   63: ldc_w 1009407973
    //   66: ixor
    //   67: ldc_w 886815989
    //   70: isub
    //   71: ldc_w 444254884
    //   74: iadd
    //   75: ldc_w 1785364181
    //   78: iadd
    //   79: ldc_w 984481365
    //   82: ixor
    //   83: lookupswitch default -> 191, -1744882570 -> 3, -1584619054 -> 193, 1390879024 -> 191
    //   116: ldc_w -1631954071
    //   119: ldc_w 1117599837
    //   122: swap
    //   123: isub
    //   124: ldc_w 1078600347
    //   127: ior
    //   128: ldc_w 1515889407
    //   131: iand
    //   132: istore #4
    //   134: goto -> 57
    //   137: aload_0
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   143: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   148: ifnonnull -> 27
    //   151: iconst_m1
    //   152: ireturn
    //   153: ldc_w 1826916885
    //   156: ldc_w 1804903715
    //   159: dup_x1
    //   160: ishr
    //   161: imul
    //   162: ldc_w 89135497
    //   165: ior
    //   166: ldc_w -1378730567
    //   169: iand
    //   170: istore #4
    //   172: goto -> 57
    //   175: ldc_w -35939724
    //   178: ldc_w -1935695043
    //   181: isub
    //   182: ldc_w 689916508
    //   185: ixor
    //   186: istore #4
    //   188: goto -> 57
    //   191: iconst_m1
    //   192: ireturn
    //   193: iinc #3, 1
    //   196: goto -> 116
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 705
    //   3: iadd
    //   4: goto -> 1350
    //   7: bipush #122
    //   9: goto -> 96
    //   12: iand
    //   13: goto -> 409
    //   16: pop
    //   17: goto -> 1228
    //   20: ldc_w 2066577045
    //   23: goto -> 50
    //   26: dup2
    //   27: invokevirtual charAt : (I)C
    //   30: goto -> 840
    //   33: aload_0
    //   34: aload #7
    //   36: aload #5
    //   38: aload #6
    //   40: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   43: goto -> 1218
    //   46: isub
    //   47: goto -> 1178
    //   50: isub
    //   51: goto -> 756
    //   54: ixor
    //   55: goto -> 349
    //   58: ixor
    //   59: goto -> 541
    //   62: ldc_w 41918032
    //   65: goto -> 475
    //   68: isub
    //   69: goto -> 1008
    //   72: ixor
    //   73: goto -> 872
    //   76: ldc_w 1470620093
    //   79: goto -> 868
    //   82: aload_3
    //   83: iconst_4
    //   84: aaload
    //   85: checkcast java/lang/Integer
    //   88: invokevirtual intValue : ()I
    //   91: istore #10
    //   93: goto -> 1000
    //   96: iadd
    //   97: goto -> 973
    //   100: pop
    //   101: goto -> 882
    //   104: pop2
    //   105: invokevirtual toString : ()Ljava/lang/String;
    //   108: ldc bg
    //   110: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   113: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   116: astore #6
    //   118: aload_3
    //   119: iconst_3
    //   120: aaload
    //   121: checkcast java/lang/String
    //   124: new java/lang/StringBuilder
    //   127: dup
    //   128: dup2_x1
    //   129: pop2
    //   130: invokespecial <init> : (Ljava/lang/String;)V
    //   133: ldc_w -788235109
    //   136: goto -> 62
    //   139: new java/lang/UnsupportedOperationException
    //   142: dup
    //   143: ldc_w 'Unsupported handle type!'
    //   146: invokespecial <init> : (Ljava/lang/String;)V
    //   149: athrow
    //   150: ldc_w 996573394
    //   153: goto -> 225
    //   156: ixor
    //   157: goto -> 461
    //   160: sipush #227
    //   163: goto -> 238
    //   166: ldc_w 2125489723
    //   169: goto -> 545
    //   172: dup2
    //   173: invokevirtual charAt : (I)C
    //   176: goto -> 1168
    //   179: ior
    //   180: goto -> 7
    //   183: ishr
    //   184: swap
    //   185: bipush #6
    //   187: goto -> 787
    //   190: dup
    //   191: goto -> 446
    //   194: bipush #115
    //   196: goto -> 1372
    //   199: aload_0
    //   200: aload #7
    //   202: aload #6
    //   204: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   207: goto -> 1218
    //   210: ishr
    //   211: swap
    //   212: bipush #11
    //   214: goto -> 855
    //   217: ior
    //   218: goto -> 1276
    //   221: dup
    //   222: goto -> 597
    //   225: iadd
    //   226: goto -> 736
    //   229: dup2
    //   230: goto -> 893
    //   233: bipush #7
    //   235: goto -> 844
    //   238: iadd
    //   239: goto -> 642
    //   242: iand
    //   243: goto -> 233
    //   246: ldc_w 1691837053
    //   249: goto -> 72
    //   252: pop
    //   253: goto -> 26
    //   256: ixor
    //   257: goto -> 1051
    //   260: if_icmpge -> 1292
    //   263: goto -> 1272
    //   266: iand
    //   267: goto -> 864
    //   270: bipush #31
    //   272: goto -> 369
    //   275: iconst_3
    //   276: goto -> 525
    //   279: iadd
    //   280: goto -> 325
    //   283: ldc_w 1683341496
    //   286: goto -> 752
    //   289: ldc_w 1581517628
    //   292: goto -> 766
    //   295: ldc_w 518988036
    //   298: goto -> 471
    //   301: ior
    //   302: goto -> 507
    //   305: ldc_w 347131581
    //   308: goto -> 1328
    //   311: ior
    //   312: goto -> 1039
    //   315: dup
    //   316: goto -> 940
    //   319: ldc_w 338948830
    //   322: goto -> 783
    //   325: sipush #139
    //   328: goto -> 54
    //   331: iadd
    //   332: goto -> 1033
    //   335: ishr
    //   336: swap
    //   337: iconst_0
    //   338: goto -> 677
    //   341: iand
    //   342: goto -> 859
    //   345: aaload
    //   346: goto -> 354
    //   349: bipush #61
    //   351: goto -> 1312
    //   354: dup
    //   355: ifnonnull -> 1218
    //   358: goto -> 16
    //   361: ixor
    //   362: goto -> 384
    //   365: dup2
    //   366: goto -> 591
    //   369: iadd
    //   370: goto -> 467
    //   373: bipush #13
    //   375: goto -> 1340
    //   378: ldc_w 458910568
    //   381: goto -> 638
    //   384: sipush #192
    //   387: goto -> 1210
    //   390: isub
    //   391: goto -> 295
    //   394: aload_0
    //   395: aload #7
    //   397: aload #5
    //   399: aload #6
    //   401: ldc bg
    //   403: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   406: goto -> 1218
    //   409: bipush #14
    //   411: goto -> 1200
    //   414: ishr
    //   415: swap
    //   416: iconst_4
    //   417: goto -> 1316
    //   420: iadd
    //   421: goto -> 654
    //   424: ldc_w 450789020
    //   427: goto -> 931
    //   430: ldc_w 469640067
    //   433: goto -> 791
    //   436: ldc_w 657056453
    //   439: goto -> 611
    //   442: ixor
    //   443: goto -> 289
    //   446: ldc 65534
    //   448: goto -> 266
    //   451: isub
    //   452: goto -> 1093
    //   455: ldc_w 535962570
    //   458: goto -> 587
    //   461: ldc_w 1581517628
    //   464: goto -> 1029
    //   467: dup
    //   468: goto -> 513
    //   471: ixor
    //   472: goto -> 424
    //   475: ishl
    //   476: goto -> 519
    //   479: iadd
    //   480: goto -> 657
    //   483: ldc_w 1006565258
    //   486: goto -> 569
    //   489: bipush #13
    //   491: ishr
    //   492: goto -> 983
    //   495: iconst_3
    //   496: goto -> 708
    //   499: iadd
    //   500: goto -> 770
    //   503: i2c
    //   504: goto -> 1062
    //   507: sipush #175
    //   510: goto -> 1085
    //   513: ldc_w 49152
    //   516: goto -> 12
    //   519: ldc_w 2090532864
    //   522: goto -> 256
    //   525: isub
    //   526: goto -> 503
    //   529: swap
    //   530: aastore
    //   531: goto -> 693
    //   534: goto -> 558
    //   537: iadd
    //   538: goto -> 275
    //   541: iadd
    //   542: goto -> 674
    //   545: ixor
    //   546: goto -> 345
    //   549: bipush #82
    //   551: goto -> 537
    //   554: iand
    //   555: goto -> 762
    //   558: swap
    //   559: dup
    //   560: invokevirtual length : ()I
    //   563: swap
    //   564: dup_x2
    //   565: pop
    //   566: goto -> 365
    //   569: ixor
    //   570: goto -> 1356
    //   573: pop
    //   574: goto -> 628
    //   577: ldc_w 249553973
    //   580: goto -> 903
    //   583: iand
    //   584: goto -> 1012
    //   587: iadd
    //   588: goto -> 1045
    //   591: if_icmpge -> 104
    //   594: goto -> 100
    //   597: ldc 65504
    //   599: goto -> 554
    //   602: i2c
    //   603: goto -> 681
    //   606: bipush #104
    //   608: goto -> 3
    //   611: iadd
    //   612: goto -> 20
    //   615: aload_0
    //   616: aload #7
    //   618: aload #5
    //   620: aload #6
    //   622: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   625: goto -> 1218
    //   628: ldc_w 558158709
    //   631: goto -> 797
    //   634: isub
    //   635: goto -> 648
    //   638: isub
    //   639: goto -> 1376
    //   642: sipush #188
    //   645: goto -> 68
    //   648: ldc_w 919116559
    //   651: goto -> 451
    //   654: goto -> 989
    //   657: ldc_w 2066577045
    //   660: goto -> 1174
    //   663: ishr
    //   664: swap
    //   665: bipush #15
    //   667: goto -> 851
    //   670: iand
    //   671: goto -> 817
    //   674: goto -> 1051
    //   677: ishl
    //   678: goto -> 732
    //   681: dup
    //   682: dup2_x2
    //   683: pop2
    //   684: dup2_x2
    //   685: dup2_x1
    //   686: pop2
    //   687: invokevirtual setCharAt : (IC)V
    //   690: goto -> 1346
    //   693: aload_2
    //   694: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   697: goto -> 1071
    //   700: bipush #38
    //   702: goto -> 1020
    //   705: goto -> 82
    //   708: ixor
    //   709: goto -> 558
    //   712: iand
    //   713: goto -> 1066
    //   716: dup
    //   717: goto -> 822
    //   720: ldc_w 996573394
    //   723: goto -> 1192
    //   726: ldc_w 756207511
    //   729: goto -> 1188
    //   732: ior
    //   733: goto -> 194
    //   736: ldc_w 458910568
    //   739: goto -> 634
    //   742: sipush #173
    //   745: goto -> 1288
    //   748: iconst_1
    //   749: goto -> 907
    //   752: iadd
    //   753: goto -> 577
    //   756: ldc_w 756207511
    //   759: goto -> 1260
    //   762: iconst_5
    //   763: goto -> 210
    //   766: iadd
    //   767: goto -> 803
    //   770: ldc_w 1348727839
    //   773: goto -> 442
    //   776: ldc_w 57344
    //   779: iand
    //   780: goto -> 489
    //   783: isub
    //   784: goto -> 1099
    //   787: ishl
    //   788: goto -> 1268
    //   791: ldc_w 704050312
    //   794: goto -> 1324
    //   797: ldc_w 1497050798
    //   800: goto -> 46
    //   803: ldc_w 2125489723
    //   806: goto -> 813
    //   809: ishl
    //   810: goto -> 899
    //   813: ixor
    //   814: goto -> 529
    //   817: bipush #16
    //   819: goto -> 335
    //   822: ldc 64512
    //   824: goto -> 341
    //   827: dup
    //   828: goto -> 583
    //   831: ldc 65408
    //   833: goto -> 242
    //   836: ior
    //   837: goto -> 1382
    //   840: dup
    //   841: goto -> 776
    //   844: ishr
    //   845: swap
    //   846: bipush #9
    //   848: goto -> 878
    //   851: ishl
    //   852: goto -> 915
    //   855: ishl
    //   856: goto -> 836
    //   859: bipush #10
    //   861: goto -> 183
    //   864: iconst_1
    //   865: goto -> 663
    //   868: ishr
    //   869: goto -> 495
    //   872: ldc_w 1027287915
    //   875: goto -> 331
    //   878: ishl
    //   879: goto -> 301
    //   882: dup2
    //   883: invokevirtual charAt : (I)C
    //   886: goto -> 977
    //   889: isub
    //   890: goto -> 190
    //   893: if_icmpge -> 946
    //   896: goto -> 252
    //   899: ior
    //   900: goto -> 742
    //   903: isub
    //   904: goto -> 1366
    //   907: ior
    //   908: goto -> 1105
    //   911: i2c
    //   912: goto -> 1386
    //   915: ior
    //   916: goto -> 911
    //   919: iand
    //   920: goto -> 989
    //   923: ior
    //   924: goto -> 221
    //   927: iconst_0
    //   928: goto -> 670
    //   931: iadd
    //   932: goto -> 246
    //   935: bipush #74
    //   937: goto -> 1320
    //   940: ldc_w 61440
    //   943: goto -> 712
    //   946: pop2
    //   947: invokevirtual toString : ()Ljava/lang/String;
    //   950: astore #5
    //   952: aload_3
    //   953: iconst_2
    //   954: aaload
    //   955: checkcast java/lang/String
    //   958: new java/lang/StringBuilder
    //   961: dup
    //   962: dup2_x1
    //   963: pop2
    //   964: invokespecial <init> : (Ljava/lang/String;)V
    //   967: ldc_w 1918517243
    //   970: goto -> 76
    //   973: dup
    //   974: goto -> 831
    //   977: bipush #122
    //   979: iadd
    //   980: goto -> 315
    //   983: swap
    //   984: iconst_3
    //   985: ishl
    //   986: goto -> 179
    //   989: swap
    //   990: dup
    //   991: invokevirtual length : ()I
    //   994: swap
    //   995: dup_x2
    //   996: pop
    //   997: goto -> 229
    //   1000: getstatic bg.tjp : [Ljava/lang/invoke/MethodHandle;
    //   1003: iload #10
    //   1005: goto -> 1111
    //   1008: dup
    //   1009: goto -> 1282
    //   1012: iconst_0
    //   1013: goto -> 311
    //   1016: pop
    //   1017: goto -> 305
    //   1020: isub
    //   1021: goto -> 270
    //   1024: bipush #22
    //   1026: goto -> 279
    //   1029: iadd
    //   1030: goto -> 166
    //   1033: ldc_w 122756034
    //   1036: goto -> 1184
    //   1039: ldc_w 117486096
    //   1042: goto -> 919
    //   1045: ldc_w 1348727839
    //   1048: goto -> 156
    //   1051: swap
    //   1052: dup
    //   1053: invokevirtual length : ()I
    //   1056: swap
    //   1057: dup_x2
    //   1058: pop
    //   1059: goto -> 1081
    //   1062: dup
    //   1063: goto -> 1398
    //   1066: bipush #12
    //   1068: goto -> 414
    //   1071: astore_0
    //   1072: new java/lang/invoke/MutableCallSite
    //   1075: dup
    //   1076: aload_0
    //   1077: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1080: areturn
    //   1081: dup2
    //   1082: goto -> 260
    //   1085: ixor
    //   1086: goto -> 1024
    //   1089: ixor
    //   1090: goto -> 319
    //   1093: ldc_w 535962570
    //   1096: goto -> 499
    //   1099: ldc_w 424157717
    //   1102: goto -> 390
    //   1105: ldc_w 537014337
    //   1108: goto -> 1214
    //   1111: ldc_w 657056453
    //   1114: goto -> 479
    //   1117: lookupswitch default -> 139, 463841546 -> 33, 630597594 -> 394, 701696704 -> 615, 1735124305 -> 615, 2020149095 -> 199
    //   1168: bipush #106
    //   1170: isub
    //   1171: goto -> 160
    //   1174: isub
    //   1175: goto -> 726
    //   1178: ldc_w -938892090
    //   1181: goto -> 58
    //   1184: isub
    //   1185: goto -> 1117
    //   1188: iadd
    //   1189: goto -> 720
    //   1192: iadd
    //   1193: goto -> 378
    //   1196: isub
    //   1197: goto -> 1360
    //   1200: ishr
    //   1201: swap
    //   1202: iconst_2
    //   1203: goto -> 1206
    //   1206: ishl
    //   1207: goto -> 217
    //   1210: ixor
    //   1211: goto -> 602
    //   1214: iand
    //   1215: goto -> 420
    //   1218: dup
    //   1219: getstatic bg.tjp : [Ljava/lang/invoke/MethodHandle;
    //   1222: swap
    //   1223: iload #10
    //   1225: goto -> 436
    //   1228: aload_3
    //   1229: iconst_0
    //   1230: aaload
    //   1231: checkcast java/lang/Integer
    //   1234: invokevirtual intValue : ()I
    //   1237: istore #4
    //   1239: aload_3
    //   1240: iconst_1
    //   1241: aaload
    //   1242: checkcast java/lang/String
    //   1245: new java/lang/StringBuilder
    //   1248: dup
    //   1249: dup2_x1
    //   1250: pop2
    //   1251: invokespecial <init> : (Ljava/lang/String;)V
    //   1254: ldc_w 1484197188
    //   1257: goto -> 827
    //   1260: iadd
    //   1261: goto -> 150
    //   1264: isub
    //   1265: goto -> 455
    //   1268: ior
    //   1269: goto -> 606
    //   1272: pop
    //   1273: goto -> 172
    //   1276: sipush #158
    //   1279: goto -> 361
    //   1282: ldc_w 57344
    //   1285: goto -> 1336
    //   1288: ixor
    //   1289: goto -> 716
    //   1292: pop2
    //   1293: invokevirtual toString : ()Ljava/lang/String;
    //   1296: iconst_0
    //   1297: ldc bg
    //   1299: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1302: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1305: astore #7
    //   1307: iload #4
    //   1309: goto -> 283
    //   1312: iadd
    //   1313: goto -> 935
    //   1316: ishl
    //   1317: goto -> 923
    //   1320: iadd
    //   1321: goto -> 549
    //   1324: ior
    //   1325: goto -> 483
    //   1328: ldc_w 292358585
    //   1331: swap
    //   1332: ior
    //   1333: goto -> 748
    //   1336: iand
    //   1337: goto -> 373
    //   1340: ishr
    //   1341: swap
    //   1342: iconst_3
    //   1343: goto -> 809
    //   1346: pop
    //   1347: goto -> 430
    //   1350: sipush #181
    //   1353: goto -> 1196
    //   1356: iadd
    //   1357: goto -> 534
    //   1360: sipush #212
    //   1363: goto -> 889
    //   1366: ldc_w 1683776320
    //   1369: goto -> 1089
    //   1372: iadd
    //   1373: goto -> 700
    //   1376: ldc_w 919116559
    //   1379: goto -> 1264
    //   1382: dup
    //   1383: goto -> 927
    //   1386: dup
    //   1387: dup2_x2
    //   1388: pop2
    //   1389: dup2_x2
    //   1390: dup2_x1
    //   1391: pop2
    //   1392: invokevirtual setCharAt : (IC)V
    //   1395: goto -> 573
    //   1398: dup2_x2
    //   1399: pop2
    //   1400: dup2_x2
    //   1401: dup2_x1
    //   1402: pop2
    //   1403: invokevirtual setCharAt : (IC)V
    //   1406: goto -> 1016
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 673
    //   3: pop
    //   4: goto -> 472
    //   7: iand
    //   8: bipush #10
    //   10: goto -> 1055
    //   13: goto -> 418
    //   16: iand
    //   17: bipush #16
    //   19: goto -> 682
    //   22: ldc_w 1245105910
    //   25: goto -> 287
    //   28: ldc_w 14535787
    //   31: goto -> 1309
    //   34: aaload
    //   35: goto -> 1290
    //   38: ishr
    //   39: swap
    //   40: bipush #10
    //   42: goto -> 401
    //   45: ldc_w 103450723
    //   48: goto -> 1169
    //   51: ishl
    //   52: ior
    //   53: goto -> 323
    //   56: pop2
    //   57: invokevirtual toString : ()Ljava/lang/String;
    //   60: astore #5
    //   62: aload_3
    //   63: iconst_2
    //   64: aaload
    //   65: checkcast java/lang/String
    //   68: new java/lang/StringBuilder
    //   71: dup
    //   72: dup2_x1
    //   73: pop2
    //   74: invokespecial <init> : (Ljava/lang/String;)V
    //   77: ldc_w 1769871623
    //   80: goto -> 1297
    //   83: i2c
    //   84: goto -> 1021
    //   87: iadd
    //   88: goto -> 34
    //   91: ixor
    //   92: goto -> 45
    //   95: iand
    //   96: bipush #6
    //   98: goto -> 38
    //   101: iadd
    //   102: goto -> 1265
    //   105: isub
    //   106: goto -> 851
    //   109: ldc_w 1960739931
    //   112: goto -> 309
    //   115: iadd
    //   116: goto -> 13
    //   119: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   122: goto -> 138
    //   125: ldc_w 103450723
    //   128: goto -> 87
    //   131: goto -> 243
    //   134: pop
    //   135: goto -> 429
    //   138: iload #11
    //   140: ifeq -> 186
    //   143: goto -> 861
    //   146: iconst_0
    //   147: goto -> 737
    //   150: dup
    //   151: ldc 65534
    //   153: goto -> 1002
    //   156: sipush #220
    //   159: ixor
    //   160: goto -> 83
    //   163: if_icmpge -> 781
    //   166: goto -> 704
    //   169: sipush #212
    //   172: iadd
    //   173: goto -> 1074
    //   176: astore_0
    //   177: new java/lang/invoke/MutableCallSite
    //   180: dup
    //   181: aload_0
    //   182: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   185: areturn
    //   186: dup
    //   187: getstatic bg.tjp : [Ljava/lang/invoke/MethodHandle;
    //   190: swap
    //   191: iload #10
    //   193: goto -> 1062
    //   196: dup
    //   197: ldc_w 32768
    //   200: goto -> 724
    //   203: ishl
    //   204: ior
    //   205: goto -> 713
    //   208: i2c
    //   209: goto -> 397
    //   212: isub
    //   213: goto -> 22
    //   216: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   219: goto -> 138
    //   222: sipush #134
    //   225: isub
    //   226: goto -> 764
    //   229: ishl
    //   230: ior
    //   231: goto -> 1033
    //   234: dup2
    //   235: goto -> 163
    //   238: iconst_1
    //   239: ixor
    //   240: goto -> 115
    //   243: aload_3
    //   244: iconst_0
    //   245: aaload
    //   246: checkcast java/lang/Integer
    //   249: invokevirtual intValue : ()I
    //   252: istore #4
    //   254: aload_3
    //   255: iconst_1
    //   256: aaload
    //   257: checkcast java/lang/String
    //   260: new java/lang/StringBuilder
    //   263: dup
    //   264: dup2_x1
    //   265: pop2
    //   266: invokespecial <init> : (Ljava/lang/String;)V
    //   269: ldc_w 1933134153
    //   272: goto -> 976
    //   275: ldc_w 1929398340
    //   278: goto -> 339
    //   281: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   284: goto -> 138
    //   287: isub
    //   288: goto -> 628
    //   291: aload_2
    //   292: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   295: goto -> 176
    //   298: dup
    //   299: iconst_0
    //   300: goto -> 16
    //   303: ldc_w 4774942
    //   306: goto -> 455
    //   309: iadd
    //   310: goto -> 1256
    //   313: iadd
    //   314: goto -> 964
    //   317: ldc_w 366424468
    //   320: goto -> 624
    //   323: iconst_2
    //   324: ixor
    //   325: goto -> 1140
    //   328: swap
    //   329: dup
    //   330: invokevirtual length : ()I
    //   333: swap
    //   334: dup_x2
    //   335: pop
    //   336: goto -> 234
    //   339: ldc_w 40631196
    //   342: iand
    //   343: goto -> 730
    //   346: ldc_w 366424468
    //   349: goto -> 91
    //   352: ldc_w 842331983
    //   355: goto -> 1228
    //   358: dup2
    //   359: goto -> 503
    //   362: isub
    //   363: goto -> 1365
    //   366: dup
    //   367: ldc 65534
    //   369: goto -> 708
    //   372: iconst_3
    //   373: ixor
    //   374: goto -> 366
    //   377: pop
    //   378: goto -> 275
    //   381: ishl
    //   382: ior
    //   383: goto -> 150
    //   386: ishl
    //   387: ior
    //   388: goto -> 922
    //   391: ldc_w 1151791826
    //   394: goto -> 1313
    //   397: dup
    //   398: goto -> 980
    //   401: ishl
    //   402: ior
    //   403: goto -> 666
    //   406: iand
    //   407: bipush #12
    //   409: goto -> 889
    //   412: ldc_w -854864410
    //   415: goto -> 956
    //   418: swap
    //   419: dup
    //   420: invokevirtual length : ()I
    //   423: swap
    //   424: dup_x2
    //   425: pop
    //   426: goto -> 1039
    //   429: dup2
    //   430: invokevirtual charAt : (I)C
    //   433: goto -> 810
    //   436: ishl
    //   437: ior
    //   438: goto -> 998
    //   441: dup
    //   442: ldc_w 49152
    //   445: goto -> 1317
    //   448: ishr
    //   449: swap
    //   450: bipush #15
    //   452: goto -> 1251
    //   455: iand
    //   456: goto -> 418
    //   459: ldc_w -2002085853
    //   462: goto -> 1165
    //   465: ldc_w 1694163252
    //   468: iushr
    //   469: goto -> 741
    //   472: dup2
    //   473: invokevirtual charAt : (I)C
    //   476: goto -> 1330
    //   479: dup
    //   480: ishr
    //   481: goto -> 238
    //   484: new java/lang/UnsupportedOperationException
    //   487: dup
    //   488: ldc_w 'Unsupported handle type!'
    //   491: invokespecial <init> : (Ljava/lang/String;)V
    //   494: athrow
    //   495: ixor
    //   496: goto -> 840
    //   499: isub
    //   500: goto -> 109
    //   503: if_icmpge -> 548
    //   506: goto -> 134
    //   509: isub
    //   510: goto -> 1049
    //   513: iadd
    //   514: goto -> 1262
    //   517: ishr
    //   518: swap
    //   519: iconst_0
    //   520: goto -> 229
    //   523: isub
    //   524: goto -> 595
    //   527: isub
    //   528: goto -> 834
    //   531: pop
    //   532: goto -> 1146
    //   535: dup
    //   536: ldc_w 63488
    //   539: goto -> 775
    //   542: ldc_w 1953487706
    //   545: goto -> 694
    //   548: pop2
    //   549: invokevirtual toString : ()Ljava/lang/String;
    //   552: iconst_0
    //   553: ldc bg
    //   555: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   558: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   561: astore #6
    //   563: aload_3
    //   564: iconst_3
    //   565: aaload
    //   566: checkcast java/lang/String
    //   569: new java/lang/StringBuilder
    //   572: dup
    //   573: dup2_x1
    //   574: pop2
    //   575: invokespecial <init> : (Ljava/lang/String;)V
    //   578: ldc_w 1168201157
    //   581: goto -> 459
    //   584: ldc_w 63488
    //   587: iand
    //   588: goto -> 1232
    //   591: isub
    //   592: goto -> 1109
    //   595: ldc_w 1692057463
    //   598: goto -> 1136
    //   601: ishr
    //   602: swap
    //   603: iconst_5
    //   604: goto -> 51
    //   607: bipush #54
    //   609: iadd
    //   610: goto -> 535
    //   613: isub
    //   614: goto -> 28
    //   617: ishr
    //   618: swap
    //   619: bipush #10
    //   621: goto -> 647
    //   624: ixor
    //   625: goto -> 125
    //   628: ldc_w 14535787
    //   631: goto -> 857
    //   634: iand
    //   635: bipush #11
    //   637: goto -> 970
    //   640: swap
    //   641: iconst_5
    //   642: ishl
    //   643: ior
    //   644: goto -> 298
    //   647: ishl
    //   648: ior
    //   649: goto -> 169
    //   652: bipush #90
    //   654: iadd
    //   655: goto -> 915
    //   658: getstatic bg.tjp : [Ljava/lang/invoke/MethodHandle;
    //   661: iload #10
    //   663: goto -> 1130
    //   666: sipush #184
    //   669: ixor
    //   670: goto -> 208
    //   673: goto -> 1085
    //   676: ishr
    //   677: swap
    //   678: iconst_0
    //   679: goto -> 829
    //   682: ishr
    //   683: swap
    //   684: iconst_0
    //   685: goto -> 386
    //   688: iand
    //   689: bipush #16
    //   691: goto -> 517
    //   694: ixor
    //   695: goto -> 1043
    //   698: ishr
    //   699: swap
    //   700: iconst_4
    //   701: goto -> 879
    //   704: pop
    //   705: goto -> 1102
    //   708: iand
    //   709: iconst_1
    //   710: goto -> 448
    //   713: dup
    //   714: iconst_0
    //   715: goto -> 1216
    //   718: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   721: goto -> 138
    //   724: iand
    //   725: bipush #15
    //   727: goto -> 1007
    //   730: ldc_w 33572869
    //   733: ixor
    //   734: goto -> 1013
    //   737: ior
    //   738: goto -> 303
    //   741: iconst_0
    //   742: ior
    //   743: goto -> 1244
    //   746: iadd
    //   747: goto -> 1238
    //   750: iand
    //   751: bipush #16
    //   753: goto -> 769
    //   756: ixor
    //   757: goto -> 817
    //   760: isub
    //   761: goto -> 146
    //   764: dup
    //   765: iconst_0
    //   766: goto -> 688
    //   769: ishr
    //   770: swap
    //   771: iconst_0
    //   772: goto -> 203
    //   775: iand
    //   776: bipush #11
    //   778: goto -> 601
    //   781: pop2
    //   782: invokevirtual toString : ()Ljava/lang/String;
    //   785: ldc bg
    //   787: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   790: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   793: invokevirtual returnType : ()Ljava/lang/Class;
    //   796: astore #7
    //   798: aload_0
    //   799: aload #6
    //   801: aload #5
    //   803: aload #7
    //   805: iload #4
    //   807: goto -> 1068
    //   810: sipush #223
    //   813: isub
    //   814: goto -> 441
    //   817: ldc_w 226072627
    //   820: goto -> 864
    //   823: ldc_w 1643182494
    //   826: goto -> 527
    //   829: ishl
    //   830: ior
    //   831: goto -> 1348
    //   834: ldc_w 1277934351
    //   837: goto -> 105
    //   840: swap
    //   841: dup
    //   842: invokevirtual length : ()I
    //   845: swap
    //   846: dup_x2
    //   847: pop
    //   848: goto -> 358
    //   851: ldc_w 1692057463
    //   854: goto -> 212
    //   857: isub
    //   858: goto -> 317
    //   861: goto -> 291
    //   864: ixor
    //   865: goto -> 895
    //   868: iand
    //   869: bipush #6
    //   871: goto -> 617
    //   874: ishl
    //   875: ior
    //   876: goto -> 196
    //   879: ishl
    //   880: ior
    //   881: goto -> 607
    //   884: bipush #6
    //   886: goto -> 495
    //   889: ishr
    //   890: swap
    //   891: iconst_4
    //   892: goto -> 901
    //   895: ldc_w 174922748
    //   898: goto -> 1017
    //   901: ishl
    //   902: ior
    //   903: goto -> 991
    //   906: dup
    //   907: iconst_0
    //   908: goto -> 750
    //   911: isub
    //   912: goto -> 938
    //   915: dup
    //   916: ldc_w 61440
    //   919: goto -> 1124
    //   922: bipush #31
    //   924: iadd
    //   925: goto -> 222
    //   928: iadd
    //   929: goto -> 352
    //   932: dup
    //   933: ldc 64512
    //   935: goto -> 7
    //   938: ldc_w 1277934351
    //   941: goto -> 523
    //   944: ishl
    //   945: ior
    //   946: goto -> 156
    //   949: ishr
    //   950: swap
    //   951: bipush #15
    //   953: goto -> 436
    //   956: ixor
    //   957: goto -> 328
    //   960: ishr
    //   961: goto -> 884
    //   964: ldc_w 1666391564
    //   967: goto -> 928
    //   970: ishr
    //   971: swap
    //   972: iconst_5
    //   973: goto -> 944
    //   976: dup
    //   977: goto -> 760
    //   980: dup2_x2
    //   981: pop2
    //   982: dup2_x2
    //   983: dup2_x1
    //   984: pop2
    //   985: invokevirtual setCharAt : (IC)V
    //   988: goto -> 1344
    //   991: sipush #153
    //   994: iadd
    //   995: goto -> 1283
    //   998: i2c
    //   999: goto -> 1271
    //   1002: iand
    //   1003: iconst_1
    //   1004: goto -> 949
    //   1007: ishr
    //   1008: swap
    //   1009: iconst_1
    //   1010: goto -> 1355
    //   1013: iadd
    //   1014: goto -> 1115
    //   1017: iadd
    //   1018: goto -> 391
    //   1021: dup
    //   1022: dup2_x2
    //   1023: pop2
    //   1024: dup2_x2
    //   1025: dup2_x1
    //   1026: pop2
    //   1027: invokevirtual setCharAt : (IC)V
    //   1030: goto -> 531
    //   1033: bipush #106
    //   1035: ixor
    //   1036: goto -> 1158
    //   1039: dup2
    //   1040: goto -> 1118
    //   1043: ldc_w 1989799912
    //   1046: goto -> 362
    //   1049: ldc_w 1063062752
    //   1052: goto -> 756
    //   1055: ishr
    //   1056: swap
    //   1057: bipush #6
    //   1059: goto -> 381
    //   1062: ldc_w 593997477
    //   1065: goto -> 101
    //   1068: ldc_w 215097140
    //   1071: goto -> 499
    //   1074: sipush #241
    //   1077: iadd
    //   1078: goto -> 372
    //   1081: pop
    //   1082: goto -> 131
    //   1085: iconst_0
    //   1086: istore #11
    //   1088: aload_3
    //   1089: iconst_4
    //   1090: aaload
    //   1091: checkcast java/lang/Integer
    //   1094: invokevirtual intValue : ()I
    //   1097: istore #10
    //   1099: goto -> 658
    //   1102: dup2
    //   1103: invokevirtual charAt : (I)C
    //   1106: goto -> 652
    //   1109: ldc_w 1643182494
    //   1112: goto -> 911
    //   1115: goto -> 840
    //   1118: if_icmpge -> 56
    //   1121: goto -> 3
    //   1124: iand
    //   1125: bipush #12
    //   1127: goto -> 698
    //   1130: ldc_w 593997477
    //   1133: goto -> 313
    //   1136: isub
    //   1137: goto -> 1334
    //   1140: bipush #124
    //   1142: isub
    //   1143: goto -> 906
    //   1146: ldc_w 1235120806
    //   1149: goto -> 465
    //   1152: ldc_w 105974811
    //   1155: goto -> 479
    //   1158: dup
    //   1159: ldc_w 61440
    //   1162: goto -> 406
    //   1165: ixor
    //   1166: goto -> 412
    //   1169: iadd
    //   1170: goto -> 1360
    //   1173: lookupswitch default -> 484, 103258614 -> 216, 544108375 -> 119, 964247982 -> 718, 1818903395 -> 281
    //   1216: iand
    //   1217: bipush #16
    //   1219: goto -> 676
    //   1222: nop
    //   1223: nop
    //   1224: nop
    //   1225: nop
    //   1226: nop
    //   1227: athrow
    //   1228: isub
    //   1229: goto -> 823
    //   1232: bipush #11
    //   1234: ishr
    //   1235: goto -> 640
    //   1238: ldc_w 842331983
    //   1241: goto -> 591
    //   1244: ldc_w -1033127901
    //   1247: iand
    //   1248: goto -> 513
    //   1251: ishl
    //   1252: ior
    //   1253: goto -> 932
    //   1256: ldc_w 500731294
    //   1259: goto -> 1340
    //   1262: goto -> 328
    //   1265: ldc_w 1666391564
    //   1268: goto -> 746
    //   1271: dup
    //   1272: dup2_x2
    //   1273: pop2
    //   1274: dup2_x2
    //   1275: dup2_x1
    //   1276: pop2
    //   1277: invokevirtual setCharAt : (IC)V
    //   1280: goto -> 377
    //   1283: dup
    //   1284: ldc_w 65472
    //   1287: goto -> 95
    //   1290: dup
    //   1291: ifnonnull -> 138
    //   1294: goto -> 1081
    //   1297: ldc_w 1451957980
    //   1300: goto -> 960
    //   1303: ishr
    //   1304: swap
    //   1305: iconst_2
    //   1306: goto -> 874
    //   1309: isub
    //   1310: goto -> 346
    //   1313: isub
    //   1314: goto -> 1173
    //   1317: iand
    //   1318: bipush #14
    //   1320: goto -> 1303
    //   1323: dup
    //   1324: ldc_w 65472
    //   1327: goto -> 868
    //   1330: dup
    //   1331: goto -> 584
    //   1334: ldc_w 1245105910
    //   1337: goto -> 613
    //   1340: iadd
    //   1341: goto -> 542
    //   1344: pop
    //   1345: goto -> 1152
    //   1348: dup
    //   1349: ldc_w 63488
    //   1352: goto -> 634
    //   1355: ishl
    //   1356: ior
    //   1357: goto -> 1323
    //   1360: swap
    //   1361: aastore
    //   1362: goto -> 291
    //   1365: ldc_w 1742602605
    //   1368: goto -> 509
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\bg.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */