import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class py extends wj {
  public static pw trx;
  
  public static pw sqg;
  
  public static pw mzw;
  
  public static float yvw;
  
  public static float gob;
  
  public static int fej;
  
  public static int ead;
  
  public hq kzs;
  
  public float eft = 0.0F;
  
  public static final MethodHandle[] mes;
  
  public py(mb parammb, qee paramqee, int paramInt) {
    super(parammb, paramqee, paramInt);
    this.kzs = (hq)paramqee;
  }
  
  public void vk(mv parammv, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 785
    //   3: fstore #6
    //   5: aload_0
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   12: f2d
    //   13: fload #6
    //   15: f2d
    //   16: ldc2_w 0.3499999940395355
    //   19: fload #5
    //   21: f2d
    //   22: <illegal opcode> JNT : (DDDD)D
    //   27: d2f
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   33: aload_1
    //   34: aload_0
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)Lqee;
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   45: aload_0
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   51: iconst_5
    //   52: iadd
    //   53: i2d
    //   54: aload_0
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   60: aload_0
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   66: iadd
    //   67: aload_0
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   73: iadd
    //   74: bipush #9
    //   76: iadd
    //   77: i2d
    //   78: <illegal opcode> JNT : ()Lpw;
    //   83: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   88: pop2
    //   89: aload_0
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   100: ifeq -> 450
    //   103: ldc 1847981913
    //   105: ldc 1881757288
    //   107: imul
    //   108: iconst_0
    //   109: ior
    //   110: ldc -1574960111
    //   112: iand
    //   113: ldc '貁ᲃ벃಄?沃ᲃ沃ﲂ汿汿汿'
    //   115: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   120: checkcast java/lang/StringBuilder
    //   123: goto -> 126
    //   126: swap
    //   127: ldc 1203021675
    //   129: ldc 209356870
    //   131: ldc 1408511230
    //   133: iushr
    //   134: isub
    //   135: iconst_4
    //   136: ior
    //   137: ldc 671090716
    //   139: iand
    //   140: dup2
    //   141: if_icmpge -> 436
    //   144: pop
    //   145: dup2
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   151: dup
    //   152: ldc 65520
    //   154: iand
    //   155: iconst_4
    //   156: ishr
    //   157: swap
    //   158: bipush #12
    //   160: ishl
    //   161: ior
    //   162: sipush #202
    //   165: isub
    //   166: dup
    //   167: ldc 64512
    //   169: iand
    //   170: bipush #10
    //   172: ishr
    //   173: swap
    //   174: bipush #6
    //   176: ishl
    //   177: ior
    //   178: sipush #142
    //   181: iadd
    //   182: dup
    //   183: ldc 49152
    //   185: iand
    //   186: bipush #14
    //   188: ishr
    //   189: swap
    //   190: iconst_2
    //   191: ishl
    //   192: ior
    //   193: i2c
    //   194: dup
    //   195: dup2_x2
    //   196: pop2
    //   197: dup2_x2
    //   198: dup2_x1
    //   199: pop2
    //   200: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   205: pop
    //   206: ldc -1945301263
    //   208: ldc 1165206685
    //   210: dup_x1
    //   211: ixor
    //   212: ishr
    //   213: ldc 284475
    //   215: ixor
    //   216: iadd
    //   217: swap
    //   218: goto -> 126
    //   221: astore #7
    //   223: aload_1
    //   224: aload #7
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   231: dstore #8
    //   233: bipush #20
    //   235: istore #10
    //   237: ldc2_w 80.0
    //   240: dload #8
    //   242: ldc2_w 16.0
    //   245: dadd
    //   246: <illegal opcode> JNT : (DD)D
    //   251: d2i
    //   252: istore #11
    //   254: aload_0
    //   255: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   260: aload_0
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   266: iadd
    //   267: iload #11
    //   269: isub
    //   270: iconst_5
    //   271: isub
    //   272: istore #12
    //   274: aload_0
    //   275: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   280: aload_0
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   286: iadd
    //   287: aload_0
    //   288: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   293: iadd
    //   294: aload_0
    //   295: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   300: iload #10
    //   302: isub
    //   303: iconst_2
    //   304: idiv
    //   305: iadd
    //   306: istore #13
    //   308: <illegal opcode> JNT : ()Lpw;
    //   313: <illegal opcode> JNT : ()Lpw;
    //   318: aload_0
    //   319: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   324: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;F)Lpw;
    //   329: astore #14
    //   331: aload_1
    //   332: aload #14
    //   334: iload #12
    //   336: i2d
    //   337: iload #13
    //   339: i2d
    //   340: iload #12
    //   342: iload #11
    //   344: iadd
    //   345: i2d
    //   346: iload #13
    //   348: iload #10
    //   350: iadd
    //   351: i2d
    //   352: ldc2_w 4.0
    //   355: ldc2_w 4.0
    //   358: ldc2_w 4.0
    //   361: ldc2_w 4.0
    //   364: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   369: aload_0
    //   370: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   375: ldc_w 0.7
    //   378: fmul
    //   379: aload_0
    //   380: iload_2
    //   381: i2d
    //   382: iload_3
    //   383: i2d
    //   384: iload #12
    //   386: iload #13
    //   388: iload #11
    //   390: iload #10
    //   392: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   397: ifeq -> 432
    //   400: ldc_w 0.2
    //   403: goto -> 671
    //   406: fload #4
    //   408: ldc_w 0.05
    //   411: fmul
    //   412: fstore #5
    //   414: aload_0
    //   415: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   420: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   425: ifeq -> 445
    //   428: fconst_1
    //   429: goto -> 3
    //   432: fconst_0
    //   433: goto -> 671
    //   436: pop2
    //   437: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   442: goto -> 221
    //   445: fconst_0
    //   446: goto -> 3
    //   449: return
    //   450: aload_0
    //   451: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   456: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   461: <illegal opcode> JNT : (I)Ljava/lang/String;
    //   466: goto -> 221
    //   469: <illegal opcode> JNT : ()Lpw;
    //   474: <illegal opcode> JNT : ()Lpw;
    //   479: aload_0
    //   480: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   485: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;F)Lpw;
    //   490: astore #16
    //   492: aload_1
    //   493: aload #7
    //   495: iload #12
    //   497: i2d
    //   498: iload #11
    //   500: i2d
    //   501: dload #8
    //   503: dsub
    //   504: ldc2_w 2.0
    //   507: ddiv
    //   508: dadd
    //   509: iload #13
    //   511: iload #10
    //   513: bipush #8
    //   515: isub
    //   516: iconst_2
    //   517: idiv
    //   518: iadd
    //   519: iconst_3
    //   520: isub
    //   521: i2d
    //   522: aload #16
    //   524: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   529: pop2
    //   530: aload_0
    //   531: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   536: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   541: ifeq -> 449
    //   544: <illegal opcode> JNT : ()J
    //   549: l2d
    //   550: ldc2_w 500.0
    //   553: ddiv
    //   554: <illegal opcode> JNT : (D)D
    //   559: <illegal opcode> JNT : (D)D
    //   564: d2f
    //   565: ldc_w 0.3
    //   568: fmul
    //   569: fstore #17
    //   571: aload_0
    //   572: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   577: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   582: aload_0
    //   583: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   588: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   593: aload_0
    //   594: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   599: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   604: aload_0
    //   605: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   610: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   615: i2f
    //   616: fload #17
    //   618: fmul
    //   619: f2i
    //   620: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   625: checkcast pw
    //   628: astore #18
    //   630: aload_1
    //   631: aload #18
    //   633: iload #12
    //   635: i2d
    //   636: iload #13
    //   638: i2d
    //   639: iload #12
    //   641: iload #11
    //   643: iadd
    //   644: i2d
    //   645: iload #13
    //   647: iload #10
    //   649: iadd
    //   650: i2d
    //   651: ldc2_w 4.0
    //   654: ldc2_w 4.0
    //   657: ldc2_w 4.0
    //   660: ldc2_w 4.0
    //   663: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   668: goto -> 449
    //   671: <illegal opcode> JNT : (FF)F
    //   676: fstore #15
    //   678: fload #15
    //   680: fconst_0
    //   681: fcmpl
    //   682: ifle -> 469
    //   685: aload_0
    //   686: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   691: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   696: aload_0
    //   697: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   702: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   707: aload_0
    //   708: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   713: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   718: aload_0
    //   719: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   724: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   729: i2f
    //   730: fload #15
    //   732: fmul
    //   733: f2i
    //   734: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   739: checkcast pw
    //   742: astore #16
    //   744: aload_1
    //   745: aload #16
    //   747: iload #12
    //   749: i2d
    //   750: iload #13
    //   752: i2d
    //   753: iload #12
    //   755: iload #11
    //   757: iadd
    //   758: i2d
    //   759: iload #13
    //   761: iload #10
    //   763: iadd
    //   764: i2d
    //   765: ldc2_w 4.0
    //   768: ldc2_w 4.0
    //   771: ldc2_w 4.0
    //   774: ldc2_w 4.0
    //   777: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   782: goto -> 469
    //   785: goto -> 406
  }
  
  public boolean huo(double paramDouble1, double paramDouble2, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (paramDouble1 >= paramInt1 && paramDouble1 <= (paramInt1 + paramInt3) && paramDouble2 >= paramInt2 && paramDouble2 <= (paramInt2 + paramInt4));
  }
  
  public void yr(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 51
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   14: ifeq -> 120
    //   17: ldc_w -1093592951
    //   20: ldc_w -628505598
    //   23: iadd
    //   24: ldc_w -1722098549
    //   27: ixor
    //   28: ldc_w 'ňŭŧŠűŪŭŪųĪĪĪ'
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   36: checkcast java/lang/StringBuilder
    //   39: goto -> 139
    //   42: aload_0
    //   43: aload_1
    //   44: iload_2
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   50: return
    //   51: ldc_w -1667133742
    //   54: istore #10
    //   56: goto -> 3
    //   59: iload #10
    //   61: ldc_w 1859498046
    //   64: iadd
    //   65: ldc_w 1198382885
    //   68: iadd
    //   69: ldc_w 1707674607
    //   72: ixor
    //   73: ldc_w 1546219016
    //   76: isub
    //   77: ldc_w 1733774674
    //   80: ixor
    //   81: ldc_w 718210222
    //   84: iadd
    //   85: lookupswitch default -> 270, -2024923707 -> 231, -1722250369 -> 270, 939462860 -> 42
    //   120: aload_0
    //   121: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   126: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   131: <illegal opcode> JNT : (I)Ljava/lang/String;
    //   136: goto -> 361
    //   139: swap
    //   140: ldc_w 648081561
    //   143: ldc_w 1801561418
    //   146: ldc_w 911355915
    //   149: iand
    //   150: iand
    //   151: iconst_4
    //   152: ior
    //   153: ldc_w -1001154385
    //   156: iand
    //   157: dup2
    //   158: if_icmpge -> 316
    //   161: pop
    //   162: dup2
    //   163: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   168: dup
    //   169: ldc_w 65535
    //   172: iand
    //   173: iconst_0
    //   174: ishr
    //   175: swap
    //   176: bipush #16
    //   178: ishl
    //   179: ior
    //   180: dup
    //   181: iconst_0
    //   182: iand
    //   183: bipush #16
    //   185: ishr
    //   186: swap
    //   187: iconst_0
    //   188: ishl
    //   189: ior
    //   190: sipush #248
    //   193: isub
    //   194: bipush #79
    //   196: ixor
    //   197: bipush #83
    //   199: ixor
    //   200: i2c
    //   201: dup
    //   202: dup2_x2
    //   203: pop2
    //   204: dup2_x2
    //   205: dup2_x1
    //   206: pop2
    //   207: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   212: pop
    //   213: ldc_w 1035824450
    //   216: ldc_w 1579668896
    //   219: dup
    //   220: ior
    //   221: imul
    //   222: ldc_w 324678465
    //   225: ixor
    //   226: iadd
    //   227: swap
    //   228: goto -> 139
    //   231: aload_0
    //   232: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   242: ifeq -> 341
    //   245: aload_0
    //   246: <illegal opcode> JNT : (Ljava/lang/Object;)Lmb;
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;)Lusf;
    //   256: aload_1
    //   257: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   262: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   267: goto -> 341
    //   270: aload_0
    //   271: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   276: aload_1
    //   277: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   282: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   287: aload_0
    //   288: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   293: iconst_0
    //   294: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   299: goto -> 325
    //   302: ldc_w 1560075349
    //   305: dup
    //   306: ishr
    //   307: ldc_w 1012218072
    //   310: ixor
    //   311: istore #10
    //   313: goto -> 59
    //   316: pop2
    //   317: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   322: goto -> 361
    //   325: ldc_w 1084896497
    //   328: ldc_w 1233767545
    //   331: ishl
    //   332: ldc_w 253105496
    //   335: ixor
    //   336: istore #10
    //   338: goto -> 59
    //   341: ldc_w 1019927452
    //   344: ldc_w 1798511538
    //   347: ishl
    //   348: ldc_w 1159570177
    //   351: ior
    //   352: ldc_w -838994097
    //   355: iand
    //   356: istore #10
    //   358: goto -> 59
    //   361: astore_3
    //   362: <illegal opcode> JNT : ()Lcu;
    //   367: aload_3
    //   368: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   373: dstore #4
    //   375: bipush #20
    //   377: istore #6
    //   379: ldc2_w 80.0
    //   382: dload #4
    //   384: ldc2_w 16.0
    //   387: dadd
    //   388: <illegal opcode> JNT : (DD)D
    //   393: d2i
    //   394: istore #7
    //   396: aload_0
    //   397: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   402: aload_0
    //   403: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   408: iadd
    //   409: iload #7
    //   411: isub
    //   412: iconst_5
    //   413: isub
    //   414: istore #8
    //   416: aload_0
    //   417: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   422: aload_0
    //   423: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   428: iadd
    //   429: aload_0
    //   430: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   435: iadd
    //   436: aload_0
    //   437: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   442: iload #6
    //   444: isub
    //   445: iconst_2
    //   446: idiv
    //   447: iadd
    //   448: istore #9
    //   450: aload_0
    //   451: aload_1
    //   452: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   457: aload_1
    //   458: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   463: iload #8
    //   465: iload #9
    //   467: iload #7
    //   469: iload #6
    //   471: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   476: ifeq -> 325
    //   479: aload_0
    //   480: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   485: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   490: ifne -> 302
    //   493: aload_1
    //   494: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   499: ifne -> 325
    //   502: aload_0
    //   503: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   508: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   513: aload_0
    //   514: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   519: iconst_1
    //   520: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   525: goto -> 325
  }
  
  public void yz(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 70
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   10: return
    //   11: ldc_w -1390068202
    //   14: dup
    //   15: isub
    //   16: ldc_w 264508150
    //   19: ixor
    //   20: istore_2
    //   21: goto -> 292
    //   24: aload_1
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   30: sipush #259
    //   33: if_icmpne -> 236
    //   36: aload_0
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   47: ifeq -> 196
    //   50: aload_0
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)Lmb;
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Lusf;
    //   61: iconst_m1
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   67: goto -> 196
    //   70: ldc_w 773206807
    //   73: istore_2
    //   74: goto -> 155
    //   77: ldc_w 442134167
    //   80: ldc_w 1712803348
    //   83: ixor
    //   84: ldc_w -1428631060
    //   87: ior
    //   88: ldc_w -337849873
    //   91: iand
    //   92: istore_2
    //   93: goto -> 292
    //   96: aload_0
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   102: aload_1
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   108: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   113: aload_0
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   119: iconst_0
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   125: goto -> 77
    //   128: aload_0
    //   129: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   134: iconst_m1
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   140: aload_0
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   146: iconst_0
    //   147: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   152: goto -> 77
    //   155: aload_0
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   166: ifeq -> 77
    //   169: aload_1
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   175: sipush #256
    //   178: if_icmpne -> 215
    //   181: aload_0
    //   182: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   187: iconst_0
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   193: goto -> 77
    //   196: ldc_w 1511102023
    //   199: ldc_w -1156447908
    //   202: ior
    //   203: ldc_w -1934997023
    //   206: ior
    //   207: ldc_w -838964751
    //   210: iand
    //   211: istore_2
    //   212: goto -> 292
    //   215: ldc_w -996751596
    //   218: ldc_w -1172103414
    //   221: dup_x1
    //   222: ishl
    //   223: iadd
    //   224: ldc_w 1614975590
    //   227: ior
    //   228: ldc_w 1668806399
    //   231: iand
    //   232: istore_2
    //   233: goto -> 292
    //   236: ldc_w 1031753574
    //   239: dup
    //   240: iand
    //   241: ldc_w 784393264
    //   244: ior
    //   245: ldc_w -1076302280
    //   248: iand
    //   249: istore_2
    //   250: goto -> 292
    //   253: aload_0
    //   254: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   259: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   264: ifeq -> 11
    //   267: aload_0
    //   268: <illegal opcode> JNT : (Ljava/lang/Object;)Lmb;
    //   273: <illegal opcode> JNT : (Ljava/lang/Object;)Lusf;
    //   278: aload_1
    //   279: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   289: goto -> 11
    //   292: iload_2
    //   293: ldc_w 377851324
    //   296: ixor
    //   297: ldc_w 1159862668
    //   300: isub
    //   301: ldc_w 408979314
    //   304: isub
    //   305: ldc_w 1695226358
    //   308: isub
    //   309: ldc_w 904729112
    //   312: isub
    //   313: ldc_w 1201006802
    //   316: iadd
    //   317: lookupswitch default -> 128, -955410536 -> 24, 710598675 -> 128, 1265924121 -> 3, 1750907664 -> 96, 2021162834 -> 253
  }
  
  public void zxs() {
    // Byte code:
    //   0: goto -> 17
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: aload_0
    //   10: fconst_0
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   16: return
    //   17: goto -> 3
  }
  
  static {
    // Byte code:
    //   0: ldc_w 1545258729
    //   3: ldc_w -1761823335
    //   6: iadd
    //   7: ldc_w -216564722
    //   10: ixor
    //   11: anewarray java/lang/invoke/MethodHandle
    //   14: putstatic py.mes : [Ljava/lang/invoke/MethodHandle;
    //   17: goto -> 20
    //   20: goto -> 23
    //   23: ldc_w 16
    //   26: putstatic py.ead : I
    //   29: ldc_w 80
    //   32: putstatic py.fej : I
    //   35: ldc_w 0.35
    //   38: putstatic py.gob : F
    //   41: ldc_w 4.0
    //   44: putstatic py.yvw : F
    //   47: sipush #255
    //   50: sipush #255
    //   53: sipush #255
    //   56: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   61: checkcast pw
    //   64: putstatic py.trx : Lpw;
    //   67: bipush #60
    //   69: bipush #60
    //   71: bipush #65
    //   73: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   78: checkcast pw
    //   81: putstatic py.sqg : Lpw;
    //   84: bipush #80
    //   86: bipush #80
    //   88: bipush #85
    //   90: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   95: checkcast pw
    //   98: putstatic py.mzw : Lpw;
    //   101: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 746
    //   3: dup
    //   4: ldc_w 61440
    //   7: goto -> 504
    //   10: ldc_w -405004142
    //   13: swap
    //   14: ior
    //   15: goto -> 923
    //   18: aload_0
    //   19: aload #7
    //   21: aload #5
    //   23: aload #6
    //   25: ldc py
    //   27: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   30: goto -> 1118
    //   33: ldc_w 447145862
    //   36: goto -> 1029
    //   39: ldc_w 673867938
    //   42: goto -> 577
    //   45: isub
    //   46: goto -> 658
    //   49: pop
    //   50: goto -> 604
    //   53: bipush #14
    //   55: goto -> 1149
    //   58: pop2
    //   59: invokevirtual toString : ()Ljava/lang/String;
    //   62: iconst_0
    //   63: ldc py
    //   65: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   68: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   71: astore #7
    //   73: iload #4
    //   75: goto -> 204
    //   78: isub
    //   79: goto -> 955
    //   82: ldc_w 577755667
    //   85: goto -> 1337
    //   88: getstatic py.mes : [Ljava/lang/invoke/MethodHandle;
    //   91: iload #10
    //   93: goto -> 96
    //   96: ldc_w 850334278
    //   99: goto -> 807
    //   102: ldc_w 447145862
    //   105: goto -> 78
    //   108: ldc_w 577755667
    //   111: goto -> 880
    //   114: dup
    //   115: ldc 64512
    //   117: goto -> 870
    //   120: iand
    //   121: iconst_5
    //   122: goto -> 309
    //   125: dup
    //   126: goto -> 963
    //   129: sipush #215
    //   132: goto -> 919
    //   135: if_icmpge -> 58
    //   138: goto -> 1374
    //   141: ishr
    //   142: swap
    //   143: iconst_5
    //   144: goto -> 849
    //   147: bipush #14
    //   149: goto -> 860
    //   152: bipush #15
    //   154: goto -> 801
    //   157: ldc_w 1894826952
    //   160: goto -> 692
    //   163: ior
    //   164: goto -> 1093
    //   167: ishl
    //   168: goto -> 323
    //   171: iconst_0
    //   172: goto -> 163
    //   175: ldc_w 1073043434
    //   178: goto -> 1226
    //   181: ior
    //   182: goto -> 171
    //   185: dup
    //   186: goto -> 285
    //   189: iadd
    //   190: goto -> 454
    //   193: bipush #83
    //   195: goto -> 610
    //   198: ldc_w 65408
    //   201: goto -> 1246
    //   204: ldc_w 822096551
    //   207: goto -> 45
    //   210: iconst_3
    //   211: goto -> 316
    //   214: ldc_w 1792373799
    //   217: goto -> 1038
    //   220: ldc_w 4460608
    //   223: goto -> 490
    //   226: dup
    //   227: goto -> 1215
    //   230: iadd
    //   231: goto -> 439
    //   234: iand
    //   235: goto -> 291
    //   238: ldc_w 147554058
    //   241: goto -> 585
    //   244: isub
    //   245: goto -> 494
    //   248: iand
    //   249: goto -> 147
    //   252: ldc_w 1938020182
    //   255: goto -> 1437
    //   258: bipush #49
    //   260: isub
    //   261: goto -> 888
    //   264: ldc_w 2129729035
    //   267: goto -> 969
    //   270: bipush #7
    //   272: goto -> 1405
    //   275: isub
    //   276: goto -> 1270
    //   279: if_icmpge -> 520
    //   282: goto -> 1327
    //   285: ldc_w 65528
    //   288: goto -> 620
    //   291: swap
    //   292: dup
    //   293: invokevirtual length : ()I
    //   296: swap
    //   297: dup_x2
    //   298: pop
    //   299: goto -> 1395
    //   302: sipush #226
    //   305: ixor
    //   306: goto -> 853
    //   309: ishr
    //   310: swap
    //   311: bipush #11
    //   313: goto -> 1275
    //   316: ishr
    //   317: swap
    //   318: bipush #13
    //   320: goto -> 431
    //   323: ior
    //   324: goto -> 193
    //   327: aload_3
    //   328: iconst_0
    //   329: aaload
    //   330: checkcast java/lang/Integer
    //   333: invokevirtual intValue : ()I
    //   336: istore #4
    //   338: aload_3
    //   339: iconst_1
    //   340: aaload
    //   341: checkcast java/lang/String
    //   344: new java/lang/StringBuilder
    //   347: dup
    //   348: dup2_x1
    //   349: pop2
    //   350: invokespecial <init> : (Ljava/lang/String;)V
    //   353: ldc_w -1262078937
    //   356: goto -> 157
    //   359: ishr
    //   360: swap
    //   361: bipush #13
    //   363: goto -> 1103
    //   366: iadd
    //   367: goto -> 581
    //   370: lookupswitch default -> 1204, 108228160 -> 420, 160010367 -> 815, 293163656 -> 18, 1956769411 -> 815, 1996280538 -> 836
    //   420: aload_0
    //   421: aload #7
    //   423: aload #6
    //   425: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   428: goto -> 1118
    //   431: ishl
    //   432: goto -> 476
    //   435: iadd
    //   436: goto -> 798
    //   439: goto -> 291
    //   442: i2c
    //   443: goto -> 624
    //   446: ixor
    //   447: goto -> 1399
    //   450: pop
    //   451: goto -> 1362
    //   454: ldc_w 552632015
    //   457: goto -> 510
    //   460: ldc_w 1181846925
    //   463: goto -> 811
    //   466: ior
    //   467: goto -> 484
    //   470: bipush #103
    //   472: iadd
    //   473: goto -> 1292
    //   476: ior
    //   477: goto -> 1309
    //   480: isub
    //   481: goto -> 682
    //   484: sipush #253
    //   487: goto -> 688
    //   490: iand
    //   491: goto -> 1441
    //   494: ldc_w 2127287469
    //   497: goto -> 1238
    //   500: ixor
    //   501: goto -> 238
    //   504: iand
    //   505: bipush #12
    //   507: goto -> 589
    //   510: isub
    //   511: goto -> 108
    //   514: ldc_w 1514695788
    //   517: goto -> 930
    //   520: pop2
    //   521: invokevirtual toString : ()Ljava/lang/String;
    //   524: ldc py
    //   526: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   529: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   532: astore #6
    //   534: aload_3
    //   535: iconst_3
    //   536: aaload
    //   537: checkcast java/lang/String
    //   540: new java/lang/StringBuilder
    //   543: dup
    //   544: dup2_x1
    //   545: pop2
    //   546: invokespecial <init> : (Ljava/lang/String;)V
    //   549: ldc_w -46420291
    //   552: goto -> 226
    //   555: dup
    //   556: goto -> 1082
    //   559: ldc_w -1842181879
    //   562: goto -> 758
    //   565: pop
    //   566: goto -> 1015
    //   569: iadd
    //   570: goto -> 628
    //   573: iadd
    //   574: goto -> 1331
    //   577: ixor
    //   578: goto -> 648
    //   581: dup
    //   582: goto -> 941
    //   585: ixor
    //   586: goto -> 33
    //   589: ishr
    //   590: swap
    //   591: iconst_4
    //   592: goto -> 988
    //   595: ixor
    //   596: goto -> 1108
    //   599: ishl
    //   600: ior
    //   601: goto -> 1426
    //   604: ldc_w -174594503
    //   607: goto -> 716
    //   610: iadd
    //   611: goto -> 1346
    //   614: ldc_w 1833813505
    //   617: goto -> 1025
    //   620: iand
    //   621: goto -> 210
    //   624: dup
    //   625: goto -> 637
    //   628: goto -> 1178
    //   631: ldc_w 556174165
    //   634: goto -> 832
    //   637: dup2_x2
    //   638: pop2
    //   639: dup2_x2
    //   640: dup2_x1
    //   641: pop2
    //   642: invokevirtual setCharAt : (IC)V
    //   645: goto -> 565
    //   648: ldc_w 2129729035
    //   651: goto -> 189
    //   654: ixor
    //   655: goto -> 252
    //   658: ldc_w 1190361691
    //   661: goto -> 1011
    //   664: ldc_w 552632015
    //   667: goto -> 754
    //   670: sipush #204
    //   673: goto -> 947
    //   676: ldc_w 1205223921
    //   679: goto -> 1242
    //   682: ldc_w 673867938
    //   685: goto -> 1323
    //   688: iadd
    //   689: goto -> 1054
    //   692: iand
    //   693: goto -> 1060
    //   696: dup
    //   697: ifnonnull -> 1118
    //   700: goto -> 1319
    //   703: sipush #238
    //   706: goto -> 866
    //   709: ishr
    //   710: swap
    //   711: bipush #6
    //   713: goto -> 762
    //   716: ldc_w 1930058731
    //   719: goto -> 514
    //   722: iand
    //   723: goto -> 152
    //   726: dup
    //   727: ldc_w 65504
    //   730: goto -> 120
    //   733: iand
    //   734: goto -> 53
    //   737: iand
    //   738: iconst_3
    //   739: goto -> 359
    //   742: ior
    //   743: goto -> 703
    //   746: goto -> 997
    //   749: bipush #11
    //   751: goto -> 141
    //   754: isub
    //   755: goto -> 82
    //   758: iand
    //   759: goto -> 569
    //   762: ishl
    //   763: ior
    //   764: goto -> 980
    //   767: ldc_w 1792373799
    //   770: goto -> 595
    //   773: dup2
    //   774: invokevirtual charAt : (I)C
    //   777: goto -> 258
    //   780: dup2
    //   781: goto -> 1076
    //   784: ior
    //   785: goto -> 670
    //   788: ishl
    //   789: goto -> 742
    //   792: ldc_w 609219274
    //   795: goto -> 959
    //   798: goto -> 1441
    //   801: ishr
    //   802: swap
    //   803: iconst_1
    //   804: goto -> 167
    //   807: isub
    //   808: goto -> 214
    //   811: ixor
    //   812: goto -> 1368
    //   815: aload_0
    //   816: aload #7
    //   818: aload #5
    //   820: aload #6
    //   822: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   825: goto -> 1118
    //   828: iushr
    //   829: goto -> 884
    //   832: ixor
    //   833: goto -> 1452
    //   836: aload_0
    //   837: aload #7
    //   839: aload #5
    //   841: aload #6
    //   843: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   846: goto -> 1118
    //   849: ishl
    //   850: goto -> 466
    //   853: dup
    //   854: ldc_w 65528
    //   857: goto -> 737
    //   860: ishr
    //   861: swap
    //   862: iconst_2
    //   863: goto -> 788
    //   866: iadd
    //   867: goto -> 129
    //   870: iand
    //   871: bipush #10
    //   873: goto -> 709
    //   876: ishl
    //   877: goto -> 784
    //   880: iadd
    //   881: goto -> 631
    //   884: iconst_0
    //   885: goto -> 1299
    //   888: dup
    //   889: goto -> 198
    //   892: pop2
    //   893: invokevirtual toString : ()Ljava/lang/String;
    //   896: astore #5
    //   898: aload_3
    //   899: iconst_2
    //   900: aaload
    //   901: checkcast java/lang/String
    //   904: new java/lang/StringBuilder
    //   907: dup
    //   908: dup2_x1
    //   909: pop2
    //   910: invokespecial <init> : (Ljava/lang/String;)V
    //   913: ldc_w -170216742
    //   916: goto -> 1389
    //   919: ixor
    //   920: goto -> 1174
    //   923: ldc_w -402719493
    //   926: ixor
    //   927: goto -> 230
    //   930: ixor
    //   931: goto -> 984
    //   934: aload_2
    //   935: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   938: goto -> 1128
    //   941: ldc_w 63488
    //   944: goto -> 1189
    //   947: iadd
    //   948: goto -> 555
    //   951: iadd
    //   952: goto -> 1385
    //   955: aaload
    //   956: goto -> 696
    //   959: isub
    //   960: goto -> 39
    //   963: ldc 49152
    //   965: iand
    //   966: goto -> 1163
    //   969: iadd
    //   970: goto -> 664
    //   973: dup
    //   974: ldc_w 65532
    //   977: goto -> 1341
    //   980: i2c
    //   981: goto -> 1250
    //   984: imul
    //   985: goto -> 993
    //   988: ishl
    //   989: ior
    //   990: goto -> 114
    //   993: iconst_0
    //   994: goto -> 1358
    //   997: aload_3
    //   998: iconst_4
    //   999: aaload
    //   1000: checkcast java/lang/Integer
    //   1003: invokevirtual intValue : ()I
    //   1006: istore #10
    //   1008: goto -> 88
    //   1011: isub
    //   1012: goto -> 1220
    //   1015: ldc_w 2018716146
    //   1018: goto -> 1313
    //   1021: iand
    //   1022: goto -> 435
    //   1025: iadd
    //   1026: goto -> 676
    //   1029: isub
    //   1030: goto -> 1138
    //   1033: iconst_3
    //   1034: iadd
    //   1035: goto -> 973
    //   1038: ixor
    //   1039: goto -> 792
    //   1042: dup
    //   1043: dup2_x2
    //   1044: pop2
    //   1045: dup2_x2
    //   1046: dup2_x1
    //   1047: pop2
    //   1048: invokevirtual setCharAt : (IC)V
    //   1051: goto -> 49
    //   1054: sipush #137
    //   1057: goto -> 1266
    //   1060: ldc_w 817889280
    //   1063: goto -> 1114
    //   1066: isub
    //   1067: goto -> 767
    //   1070: sipush #176
    //   1073: goto -> 573
    //   1076: if_icmpge -> 892
    //   1079: goto -> 1418
    //   1082: ldc_w 32768
    //   1085: goto -> 722
    //   1088: ldc 49152
    //   1090: goto -> 248
    //   1093: ldc_w 134548484
    //   1096: goto -> 234
    //   1099: ixor
    //   1100: goto -> 442
    //   1103: ishl
    //   1104: ior
    //   1105: goto -> 470
    //   1108: ldc_w 609219274
    //   1111: goto -> 480
    //   1114: ixor
    //   1115: goto -> 1178
    //   1118: dup
    //   1119: getstatic py.mes : [Ljava/lang/invoke/MethodHandle;
    //   1122: swap
    //   1123: iload #10
    //   1125: goto -> 1303
    //   1128: astore_0
    //   1129: new java/lang/invoke/MutableCallSite
    //   1132: dup
    //   1133: aload_0
    //   1134: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1137: areturn
    //   1138: swap
    //   1139: aastore
    //   1140: goto -> 934
    //   1143: ldc_w 76617873
    //   1146: goto -> 1021
    //   1149: ishr
    //   1150: swap
    //   1151: iconst_2
    //   1152: goto -> 876
    //   1155: ior
    //   1156: goto -> 185
    //   1159: ior
    //   1160: goto -> 1280
    //   1163: bipush #14
    //   1165: ishr
    //   1166: goto -> 1352
    //   1169: ldc 49152
    //   1171: goto -> 733
    //   1174: i2c
    //   1175: goto -> 1042
    //   1178: swap
    //   1179: dup
    //   1180: invokevirtual length : ()I
    //   1183: swap
    //   1184: dup_x2
    //   1185: pop
    //   1186: goto -> 780
    //   1189: iand
    //   1190: goto -> 749
    //   1193: dup2
    //   1194: invokevirtual charAt : (I)C
    //   1197: goto -> 125
    //   1200: ior
    //   1201: goto -> 559
    //   1204: new java/lang/UnsupportedOperationException
    //   1207: dup
    //   1208: ldc_w 'Unsupported handle type!'
    //   1211: invokespecial <init> : (Ljava/lang/String;)V
    //   1214: athrow
    //   1215: dup
    //   1216: ixor
    //   1217: goto -> 828
    //   1220: ldc_w 149422810
    //   1223: goto -> 244
    //   1226: iadd
    //   1227: goto -> 614
    //   1230: ixor
    //   1231: goto -> 102
    //   1234: isub
    //   1235: goto -> 1070
    //   1238: ixor
    //   1239: goto -> 175
    //   1242: isub
    //   1243: goto -> 460
    //   1246: iand
    //   1247: goto -> 270
    //   1250: dup
    //   1251: dup2_x2
    //   1252: pop2
    //   1253: dup2_x2
    //   1254: dup2_x1
    //   1255: pop2
    //   1256: invokevirtual setCharAt : (IC)V
    //   1259: goto -> 450
    //   1262: dup
    //   1263: goto -> 1088
    //   1266: ixor
    //   1267: goto -> 1262
    //   1270: bipush #91
    //   1272: goto -> 366
    //   1275: ishl
    //   1276: ior
    //   1277: goto -> 3
    //   1280: bipush #113
    //   1282: goto -> 275
    //   1285: ishr
    //   1286: swap
    //   1287: bipush #14
    //   1289: goto -> 599
    //   1292: sipush #152
    //   1295: iadd
    //   1296: goto -> 726
    //   1299: ior
    //   1300: goto -> 220
    //   1303: ldc_w 850334278
    //   1306: goto -> 1066
    //   1309: dup
    //   1310: goto -> 1169
    //   1313: ldc_w -730527135
    //   1316: goto -> 951
    //   1319: pop
    //   1320: goto -> 327
    //   1323: ixor
    //   1324: goto -> 264
    //   1327: pop
    //   1328: goto -> 1378
    //   1331: sipush #135
    //   1334: goto -> 446
    //   1337: iadd
    //   1338: goto -> 1412
    //   1341: iand
    //   1342: iconst_2
    //   1343: goto -> 1285
    //   1346: sipush #247
    //   1349: goto -> 1234
    //   1352: swap
    //   1353: iconst_2
    //   1354: ishl
    //   1355: goto -> 1155
    //   1358: ior
    //   1359: goto -> 1143
    //   1362: ldc_w -978658072
    //   1365: goto -> 10
    //   1368: ldc_w 1206514308
    //   1371: goto -> 654
    //   1374: pop
    //   1375: goto -> 773
    //   1378: dup2
    //   1379: invokevirtual charAt : (I)C
    //   1382: goto -> 1033
    //   1385: iconst_0
    //   1386: goto -> 1200
    //   1389: ldc_w 1657299489
    //   1392: goto -> 181
    //   1395: dup2
    //   1396: goto -> 279
    //   1399: sipush #200
    //   1402: goto -> 1099
    //   1405: ishr
    //   1406: swap
    //   1407: bipush #9
    //   1409: goto -> 1433
    //   1412: ldc_w 556174165
    //   1415: goto -> 500
    //   1418: pop
    //   1419: goto -> 1193
    //   1422: dup2
    //   1423: goto -> 135
    //   1426: sipush #214
    //   1429: isub
    //   1430: goto -> 302
    //   1433: ishl
    //   1434: goto -> 1159
    //   1437: iadd
    //   1438: goto -> 370
    //   1441: swap
    //   1442: dup
    //   1443: invokevirtual length : ()I
    //   1446: swap
    //   1447: dup_x2
    //   1448: pop
    //   1449: goto -> 1422
    //   1452: ldc_w 147554058
    //   1455: goto -> 1230
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1003
    //   3: sipush #232
    //   6: goto -> 898
    //   9: ldc_w 65535
    //   12: iand
    //   13: goto -> 135
    //   16: dup2_x2
    //   17: pop2
    //   18: dup2_x2
    //   19: dup2_x1
    //   20: pop2
    //   21: invokevirtual setCharAt : (IC)V
    //   24: goto -> 762
    //   27: ishr
    //   28: swap
    //   29: iconst_1
    //   30: goto -> 609
    //   33: isub
    //   34: goto -> 715
    //   37: dup2_x2
    //   38: pop2
    //   39: dup2_x2
    //   40: dup2_x1
    //   41: pop2
    //   42: invokevirtual setCharAt : (IC)V
    //   45: goto -> 744
    //   48: dup
    //   49: ifnonnull -> 468
    //   52: goto -> 1369
    //   55: ixor
    //   56: goto -> 864
    //   59: pop2
    //   60: invokevirtual toString : ()Ljava/lang/String;
    //   63: iconst_0
    //   64: ldc py
    //   66: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   69: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   72: astore #6
    //   74: aload_3
    //   75: iconst_3
    //   76: aaload
    //   77: checkcast java/lang/String
    //   80: new java/lang/StringBuilder
    //   83: dup
    //   84: dup2_x1
    //   85: pop2
    //   86: invokespecial <init> : (Ljava/lang/String;)V
    //   89: ldc_w 1146259953
    //   92: goto -> 852
    //   95: ldc_w 1853014919
    //   98: goto -> 629
    //   101: bipush #11
    //   103: goto -> 721
    //   106: bipush #7
    //   108: goto -> 1251
    //   111: ldc_w -1086488586
    //   114: goto -> 1122
    //   117: goto -> 193
    //   120: bipush #64
    //   122: goto -> 1118
    //   125: iadd
    //   126: goto -> 727
    //   129: iand
    //   130: bipush #10
    //   132: goto -> 421
    //   135: iconst_0
    //   136: ishr
    //   137: goto -> 783
    //   140: ixor
    //   141: goto -> 1265
    //   144: ishr
    //   145: swap
    //   146: iconst_4
    //   147: goto -> 1153
    //   150: ldc_w -1029258843
    //   153: goto -> 754
    //   156: sipush #235
    //   159: goto -> 1170
    //   162: ldc_w -2076175282
    //   165: goto -> 571
    //   168: bipush #10
    //   170: goto -> 1335
    //   173: isub
    //   174: goto -> 633
    //   177: astore_0
    //   178: new java/lang/invoke/MutableCallSite
    //   181: dup
    //   182: aload_0
    //   183: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   186: areturn
    //   187: ldc_w 154674197
    //   190: goto -> 173
    //   193: aload_2
    //   194: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   197: goto -> 177
    //   200: lookupswitch default -> 1017, 1037930360 -> 361, 1577766693 -> 874, 1885343394 -> 1245, 2127034780 -> 294
    //   244: isub
    //   245: goto -> 979
    //   248: ixor
    //   249: goto -> 814
    //   252: ldc_w 451634371
    //   255: goto -> 1006
    //   258: if_icmpge -> 1289
    //   261: goto -> 1174
    //   264: ldc_w 629278163
    //   267: goto -> 244
    //   270: ior
    //   271: goto -> 1072
    //   274: iand
    //   275: goto -> 912
    //   278: ldc_w 1052862713
    //   281: goto -> 492
    //   284: ldc_w 1114647133
    //   287: goto -> 736
    //   290: iconst_5
    //   291: goto -> 1377
    //   294: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   297: goto -> 468
    //   300: bipush #53
    //   302: goto -> 625
    //   305: isub
    //   306: goto -> 482
    //   309: pop2
    //   310: invokevirtual toString : ()Ljava/lang/String;
    //   313: ldc py
    //   315: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   318: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   321: invokevirtual returnType : ()Ljava/lang/Class;
    //   324: astore #7
    //   326: aload_0
    //   327: aload #6
    //   329: aload #5
    //   331: aload #7
    //   333: iload #4
    //   335: goto -> 1342
    //   338: ldc_w 63488
    //   341: goto -> 1261
    //   344: iadd
    //   345: goto -> 352
    //   348: isub
    //   349: goto -> 808
    //   352: goto -> 1061
    //   355: ldc_w 1734564203
    //   358: goto -> 583
    //   361: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   364: goto -> 468
    //   367: iadd
    //   368: goto -> 200
    //   371: iconst_0
    //   372: goto -> 1057
    //   375: isub
    //   376: goto -> 476
    //   379: sipush #170
    //   382: goto -> 740
    //   385: dup
    //   386: goto -> 1086
    //   389: dup2
    //   390: goto -> 1164
    //   393: dup
    //   394: goto -> 9
    //   397: ior
    //   398: goto -> 120
    //   401: bipush #10
    //   403: ishr
    //   404: goto -> 795
    //   407: ldc_w 1750233333
    //   410: goto -> 367
    //   413: ishl
    //   414: goto -> 371
    //   417: pop
    //   418: goto -> 1107
    //   421: ishr
    //   422: swap
    //   423: bipush #6
    //   425: goto -> 1316
    //   428: ior
    //   429: goto -> 111
    //   432: ldc_w 18641242
    //   435: goto -> 1076
    //   438: ishl
    //   439: goto -> 959
    //   442: ishr
    //   443: swap
    //   444: bipush #10
    //   446: goto -> 1285
    //   449: isub
    //   450: goto -> 858
    //   453: dup
    //   454: goto -> 1255
    //   457: ldc_w 766103720
    //   460: goto -> 274
    //   463: bipush #10
    //   465: goto -> 1348
    //   468: iload #11
    //   470: ifeq -> 842
    //   473: goto -> 117
    //   476: ldc_w 676048884
    //   479: goto -> 1149
    //   482: ldc_w 1052862713
    //   485: goto -> 1373
    //   488: i2c
    //   489: goto -> 890
    //   492: isub
    //   493: goto -> 939
    //   496: pop
    //   497: goto -> 932
    //   500: dup
    //   501: goto -> 673
    //   504: dup
    //   505: ldc_w 32768
    //   508: goto -> 1415
    //   511: iconst_0
    //   512: istore #11
    //   514: aload_3
    //   515: iconst_4
    //   516: aaload
    //   517: checkcast java/lang/Integer
    //   520: invokevirtual intValue : ()I
    //   523: istore #10
    //   525: goto -> 661
    //   528: dup
    //   529: ldc_w 32768
    //   532: goto -> 730
    //   535: bipush #10
    //   537: ishr
    //   538: goto -> 944
    //   541: dup
    //   542: ishr
    //   543: goto -> 831
    //   546: iadd
    //   547: goto -> 1130
    //   550: iand
    //   551: goto -> 290
    //   554: ldc_w -1744830464
    //   557: goto -> 639
    //   560: swap
    //   561: dup
    //   562: invokevirtual length : ()I
    //   565: swap
    //   566: dup_x2
    //   567: pop
    //   568: goto -> 999
    //   571: iand
    //   572: goto -> 1061
    //   575: iand
    //   576: goto -> 820
    //   579: isub
    //   580: goto -> 407
    //   583: isub
    //   584: goto -> 1208
    //   587: ishl
    //   588: goto -> 1275
    //   591: ishl
    //   592: goto -> 270
    //   595: ixor
    //   596: goto -> 264
    //   599: if_icmpge -> 309
    //   602: goto -> 496
    //   605: isub
    //   606: goto -> 1158
    //   609: ishl
    //   610: ior
    //   611: goto -> 922
    //   614: ldc 64512
    //   616: goto -> 975
    //   619: ldc_w -348360212
    //   622: goto -> 541
    //   625: ixor
    //   626: goto -> 1028
    //   629: isub
    //   630: goto -> 278
    //   633: ldc_w 744654399
    //   636: goto -> 1053
    //   639: ixor
    //   640: goto -> 560
    //   643: ldc_w 596519798
    //   646: goto -> 150
    //   649: ldc_w -1373804985
    //   652: goto -> 428
    //   655: ldc_w 1748064684
    //   658: goto -> 1355
    //   661: getstatic py.mes : [Ljava/lang/invoke/MethodHandle;
    //   664: iload #10
    //   666: goto -> 187
    //   669: dup
    //   670: goto -> 1101
    //   673: ldc 64512
    //   675: iand
    //   676: goto -> 401
    //   679: iadd
    //   680: goto -> 929
    //   683: aload_3
    //   684: iconst_0
    //   685: aaload
    //   686: checkcast java/lang/Integer
    //   689: invokevirtual intValue : ()I
    //   692: istore #4
    //   694: aload_3
    //   695: iconst_1
    //   696: aaload
    //   697: checkcast java/lang/String
    //   700: new java/lang/StringBuilder
    //   703: dup
    //   704: dup2_x1
    //   705: pop2
    //   706: invokespecial <init> : (Ljava/lang/String;)V
    //   709: ldc_w -1378846312
    //   712: goto -> 770
    //   715: ldc_w 1734564203
    //   718: goto -> 951
    //   721: ishr
    //   722: swap
    //   723: iconst_5
    //   724: goto -> 438
    //   727: goto -> 560
    //   730: iand
    //   731: bipush #15
    //   733: goto -> 985
    //   736: isub
    //   737: goto -> 916
    //   740: iadd
    //   741: goto -> 1400
    //   744: pop
    //   745: goto -> 643
    //   748: ldc_w 1853014919
    //   751: goto -> 305
    //   754: iushr
    //   755: goto -> 432
    //   758: dup
    //   759: goto -> 37
    //   762: pop
    //   763: goto -> 619
    //   766: isub
    //   767: goto -> 95
    //   770: ldc_w 1741949080
    //   773: goto -> 991
    //   776: dup
    //   777: ldc_w 61440
    //   780: goto -> 825
    //   783: swap
    //   784: bipush #16
    //   786: ishl
    //   787: ior
    //   788: goto -> 1201
    //   791: isub
    //   792: goto -> 156
    //   795: swap
    //   796: bipush #6
    //   798: ishl
    //   799: goto -> 397
    //   802: sipush #143
    //   805: goto -> 1042
    //   808: ldc_w 505871467
    //   811: goto -> 838
    //   814: ldc_w 1557943889
    //   817: goto -> 605
    //   820: bipush #6
    //   822: goto -> 442
    //   825: iand
    //   826: bipush #12
    //   828: goto -> 144
    //   831: ldc_w -85050
    //   834: ixor
    //   835: goto -> 125
    //   838: ixor
    //   839: goto -> 1178
    //   842: dup
    //   843: getstatic py.mes : [Ljava/lang/invoke/MethodHandle;
    //   846: swap
    //   847: iload #10
    //   849: goto -> 1388
    //   852: ldc_w -1485960787
    //   855: goto -> 413
    //   858: ldc_w 744654399
    //   861: goto -> 33
    //   864: ldc_w 91511482
    //   867: goto -> 1033
    //   870: i2c
    //   871: goto -> 385
    //   874: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   877: goto -> 468
    //   880: ishl
    //   881: goto -> 1191
    //   884: ldc_w 363222118
    //   887: goto -> 766
    //   890: dup
    //   891: goto -> 16
    //   894: isub
    //   895: goto -> 284
    //   898: ixor
    //   899: goto -> 1134
    //   902: ior
    //   903: goto -> 3
    //   906: ldc_w 233566741
    //   909: goto -> 55
    //   912: iconst_0
    //   913: goto -> 1321
    //   916: ldc_w 363222118
    //   919: goto -> 1384
    //   922: sipush #188
    //   925: isub
    //   926: goto -> 1231
    //   929: goto -> 1214
    //   932: dup2
    //   933: invokevirtual charAt : (I)C
    //   936: goto -> 669
    //   939: swap
    //   940: aastore
    //   941: goto -> 193
    //   944: swap
    //   945: bipush #6
    //   947: ishl
    //   948: goto -> 902
    //   951: isub
    //   952: goto -> 252
    //   955: isub
    //   956: goto -> 802
    //   959: ior
    //   960: goto -> 106
    //   963: bipush #81
    //   965: goto -> 1241
    //   968: sipush #149
    //   971: iadd
    //   972: goto -> 504
    //   975: iand
    //   976: goto -> 463
    //   979: ldc_w 1114647133
    //   982: goto -> 1421
    //   985: ishr
    //   986: swap
    //   987: iconst_1
    //   988: goto -> 1037
    //   991: ishl
    //   992: goto -> 554
    //   995: iand
    //   996: goto -> 168
    //   999: dup2
    //   1000: goto -> 258
    //   1003: goto -> 511
    //   1006: isub
    //   1007: goto -> 1080
    //   1010: dup
    //   1011: goto -> 1363
    //   1014: goto -> 683
    //   1017: new java/lang/UnsupportedOperationException
    //   1020: dup
    //   1021: ldc_w 'Unsupported handle type!'
    //   1024: invokespecial <init> : (Ljava/lang/String;)V
    //   1027: athrow
    //   1028: bipush #98
    //   1030: goto -> 546
    //   1033: iadd
    //   1034: goto -> 1195
    //   1037: ishl
    //   1038: ior
    //   1039: goto -> 1404
    //   1042: iadd
    //   1043: goto -> 1237
    //   1046: dup2
    //   1047: invokevirtual charAt : (I)C
    //   1050: goto -> 393
    //   1053: isub
    //   1054: goto -> 355
    //   1057: ior
    //   1058: goto -> 162
    //   1061: swap
    //   1062: dup
    //   1063: invokevirtual length : ()I
    //   1066: swap
    //   1067: dup_x2
    //   1068: pop
    //   1069: goto -> 1331
    //   1072: i2c
    //   1073: goto -> 758
    //   1076: ixor
    //   1077: goto -> 344
    //   1080: ldc_w 505871467
    //   1083: goto -> 595
    //   1086: dup2_x2
    //   1087: pop2
    //   1088: dup2_x2
    //   1089: dup2_x1
    //   1090: pop2
    //   1091: invokevirtual setCharAt : (IC)V
    //   1094: goto -> 417
    //   1097: iand
    //   1098: goto -> 1214
    //   1101: ldc 64512
    //   1103: iand
    //   1104: goto -> 535
    //   1107: ldc_w -1088128015
    //   1110: goto -> 649
    //   1113: ldc 64512
    //   1115: goto -> 995
    //   1118: ixor
    //   1119: goto -> 1325
    //   1122: ixor
    //   1123: goto -> 679
    //   1126: aaload
    //   1127: goto -> 48
    //   1130: dup
    //   1131: goto -> 614
    //   1134: bipush #83
    //   1136: goto -> 140
    //   1139: pop
    //   1140: goto -> 1184
    //   1143: ldc_w 1673460377
    //   1146: goto -> 579
    //   1149: isub
    //   1150: goto -> 655
    //   1153: ishl
    //   1154: ior
    //   1155: goto -> 528
    //   1158: ldc_w 2095555118
    //   1161: goto -> 375
    //   1164: if_icmpge -> 59
    //   1167: goto -> 1139
    //   1170: iadd
    //   1171: goto -> 1425
    //   1174: pop
    //   1175: goto -> 1046
    //   1178: ldc_w 629278163
    //   1181: goto -> 894
    //   1184: dup2
    //   1185: invokevirtual charAt : (I)C
    //   1188: goto -> 500
    //   1191: ior
    //   1192: goto -> 1010
    //   1195: ldc_w 1756753039
    //   1198: goto -> 248
    //   1201: sipush #150
    //   1204: iadd
    //   1205: goto -> 1225
    //   1208: ldc_w 451634371
    //   1211: goto -> 348
    //   1214: swap
    //   1215: dup
    //   1216: invokevirtual length : ()I
    //   1219: swap
    //   1220: dup_x2
    //   1221: pop
    //   1222: goto -> 389
    //   1225: bipush #38
    //   1227: iadd
    //   1228: goto -> 968
    //   1231: dup
    //   1232: ldc 64512
    //   1234: goto -> 129
    //   1237: dup
    //   1238: goto -> 1113
    //   1241: ixor
    //   1242: goto -> 870
    //   1245: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1248: goto -> 468
    //   1251: iadd
    //   1252: goto -> 300
    //   1255: ldc_w 65504
    //   1258: goto -> 550
    //   1261: iand
    //   1262: goto -> 101
    //   1265: sipush #169
    //   1268: goto -> 1271
    //   1271: ixor
    //   1272: goto -> 379
    //   1275: ior
    //   1276: goto -> 453
    //   1279: ldc_w 1141245010
    //   1282: goto -> 1097
    //   1285: ishl
    //   1286: goto -> 1411
    //   1289: pop2
    //   1290: invokevirtual toString : ()Ljava/lang/String;
    //   1293: astore #5
    //   1295: aload_3
    //   1296: iconst_2
    //   1297: aaload
    //   1298: checkcast java/lang/String
    //   1301: new java/lang/StringBuilder
    //   1304: dup
    //   1305: dup2_x1
    //   1306: pop2
    //   1307: invokespecial <init> : (Ljava/lang/String;)V
    //   1310: ldc_w -78931971
    //   1313: goto -> 457
    //   1316: ishl
    //   1317: ior
    //   1318: goto -> 776
    //   1321: ior
    //   1322: goto -> 1279
    //   1325: sipush #193
    //   1328: goto -> 791
    //   1331: dup2
    //   1332: goto -> 599
    //   1335: ishr
    //   1336: swap
    //   1337: bipush #6
    //   1339: goto -> 587
    //   1342: ldc_w 2077814872
    //   1345: goto -> 1359
    //   1348: ishr
    //   1349: swap
    //   1350: bipush #6
    //   1352: goto -> 591
    //   1355: isub
    //   1356: goto -> 1143
    //   1359: iadd
    //   1360: goto -> 906
    //   1363: ldc_w 65472
    //   1366: goto -> 575
    //   1369: pop
    //   1370: goto -> 1014
    //   1373: isub
    //   1374: goto -> 1126
    //   1377: ishr
    //   1378: swap
    //   1379: bipush #11
    //   1381: goto -> 880
    //   1384: isub
    //   1385: goto -> 748
    //   1388: ldc_w 154674197
    //   1391: goto -> 449
    //   1394: nop
    //   1395: nop
    //   1396: nop
    //   1397: nop
    //   1398: nop
    //   1399: athrow
    //   1400: dup
    //   1401: goto -> 338
    //   1404: sipush #246
    //   1407: iadd
    //   1408: goto -> 488
    //   1411: ior
    //   1412: goto -> 963
    //   1415: iand
    //   1416: bipush #15
    //   1418: goto -> 27
    //   1421: isub
    //   1422: goto -> 884
    //   1425: bipush #48
    //   1427: goto -> 955
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\py.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */