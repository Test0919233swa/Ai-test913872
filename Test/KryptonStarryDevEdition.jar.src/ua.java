import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.function.Consumer;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class ua extends class_437 implements sv {
  public String dqv;
  
  public pw pg;
  
  public Consumer iai;
  
  public class_437 vjrq;
  
  public int yqz = 20;
  
  public int ti = 200;
  
  public int laq = 20;
  
  public int zp = 15;
  
  public int ixp = 4;
  
  public static pw uq;
  
  public boolean ikn;
  
  public boolean nz;
  
  public double dc;
  
  public double jpk;
  
  public double qlj;
  
  public double gek;
  
  public int[] uik;
  
  public int[] zgv;
  
  public static final MethodHandle[] mvn;
  
  public ua(String paramString, pw parampw, Consumer paramConsumer, class_437 paramclass_437) {
    // Byte code:
    //   0: goto -> 288
    //   3: aload_0
    //   4: <illegal opcode> JNT : ()Lnet/minecraft/class_5250;
    //   9: invokespecial <init> : (Lnet/minecraft/class_2561;)V
    //   12: aload_0
    //   13: bipush #20
    //   15: putfield yqz : I
    //   18: aload_0
    //   19: sipush #200
    //   22: putfield ti : I
    //   25: aload_0
    //   26: bipush #20
    //   28: putfield laq : I
    //   31: aload_0
    //   32: bipush #15
    //   34: putfield zp : I
    //   37: aload_0
    //   38: iconst_4
    //   39: putfield ixp : I
    //   42: aload_0
    //   43: iconst_0
    //   44: putfield ikn : Z
    //   47: aload_0
    //   48: iconst_0
    //   49: putfield nz : Z
    //   52: aload_0
    //   53: ldc2_w -1.0
    //   56: putfield gek : D
    //   59: aload_0
    //   60: aload_1
    //   61: putfield dqv : Ljava/lang/String;
    //   64: aload_0
    //   65: aload_2
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   71: putfield pg : Lpw;
    //   74: aload_0
    //   75: aload_3
    //   76: putfield iai : Ljava/util/function/Consumer;
    //   79: aload_0
    //   80: aload #4
    //   82: putfield vjrq : Lnet/minecraft/class_437;
    //   85: aload_2
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   91: aload_2
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   97: aload_2
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   103: aconst_null
    //   104: <illegal opcode> JNT : (III[F)[F
    //   109: checkcast [F
    //   112: astore #5
    //   114: aload_0
    //   115: aload #5
    //   117: iconst_0
    //   118: faload
    //   119: ldc 360.0
    //   121: fmul
    //   122: f2d
    //   123: putfield dc : D
    //   126: aload_0
    //   127: aload #5
    //   129: iconst_1
    //   130: faload
    //   131: f2d
    //   132: putfield jpk : D
    //   135: aload_0
    //   136: aload #5
    //   138: iconst_2
    //   139: faload
    //   140: f2d
    //   141: putfield qlj : D
    //   144: bipush #50
    //   146: istore #6
    //   148: aload_0
    //   149: iload #6
    //   151: newarray int
    //   153: putfield zgv : [I
    //   156: iconst_0
    //   157: istore #7
    //   159: goto -> 162
    //   162: ldc 396195922
    //   164: ldc 1150208688
    //   166: iand
    //   167: ldc -1171055892
    //   169: ior
    //   170: ldc -1171055620
    //   172: iand
    //   173: istore #10
    //   175: goto -> 240
    //   178: ldc -1256062078
    //   180: ldc 967243539
    //   182: ixor
    //   183: ldc -1677387369
    //   185: ixor
    //   186: istore #10
    //   188: goto -> 240
    //   191: iload #7
    //   193: iload #6
    //   195: if_icmpge -> 178
    //   198: iload #7
    //   200: i2d
    //   201: iload #6
    //   203: i2d
    //   204: ddiv
    //   205: ldc2_w 360.0
    //   208: dmul
    //   209: dstore #8
    //   211: aload_0
    //   212: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   217: iload #7
    //   219: dload #8
    //   221: dconst_1
    //   222: dconst_1
    //   223: <illegal opcode> JNT : (DDD)Lpw;
    //   228: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   233: iastore
    //   234: iinc #7, 1
    //   237: goto -> 162
    //   240: iload #10
    //   242: ldc 2124361793
    //   244: isub
    //   245: ldc 1269696691
    //   247: isub
    //   248: ldc 190511015
    //   250: iadd
    //   251: ldc 315308980
    //   253: isub
    //   254: ldc 190720118
    //   256: ixor
    //   257: ldc 1073757640
    //   259: ixor
    //   260: lookupswitch default -> 295, -1557428155 -> 191, 1973052859 -> 295
    //   288: ldc -1458806610
    //   290: istore #10
    //   292: goto -> 3
    //   295: return
  }
  
  public pw rc() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   12: aload_0
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   18: aload_0
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   24: <illegal opcode> JNT : (DDD)Lpw;
    //   29: astore_1
    //   30: aload_1
    //   31: sipush #255
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   39: aload_1
    //   40: areturn
  }
  
  public void yeu() {
    // Byte code:
    //   0: goto -> 281
    //   3: ldc 589688079
    //   5: ldc -1581993852
    //   7: ldc 1990749408
    //   9: iushr
    //   10: iadd
    //   11: ldc 985389502
    //   13: ixor
    //   14: istore #8
    //   16: goto -> 208
    //   19: aload_0
    //   20: aload_0
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   31: bipush #50
    //   33: istore_1
    //   34: aload_0
    //   35: iload_1
    //   36: iload_1
    //   37: imul
    //   38: newarray int
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;[I)V
    //   45: iconst_0
    //   46: istore_2
    //   47: goto -> 50
    //   50: ldc -541519924
    //   52: ldc 141009900
    //   54: imul
    //   55: ldc 587963315
    //   57: ior
    //   58: ldc 1937480699
    //   60: iand
    //   61: istore #8
    //   63: goto -> 157
    //   66: aload_0
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   72: aload_0
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   78: dsub
    //   79: <illegal opcode> JNT : (D)D
    //   84: ldc2_w 0.01
    //   87: dcmpg
    //   88: ifge -> 19
    //   91: return
    //   92: iload_3
    //   93: iload_1
    //   94: if_icmpge -> 260
    //   97: iload_3
    //   98: i2d
    //   99: iload_1
    //   100: i2d
    //   101: ddiv
    //   102: dstore #4
    //   104: dconst_1
    //   105: iload_2
    //   106: i2d
    //   107: iload_1
    //   108: i2d
    //   109: ddiv
    //   110: dsub
    //   111: dstore #6
    //   113: aload_0
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   119: iload_2
    //   120: iload_1
    //   121: imul
    //   122: iload_3
    //   123: iadd
    //   124: aload_0
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   130: dload #4
    //   132: dload #6
    //   134: <illegal opcode> JNT : (DDD)Lpw;
    //   139: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   144: iastore
    //   145: iinc #3, 1
    //   148: goto -> 3
    //   151: iinc #2, 1
    //   154: goto -> 50
    //   157: iload #8
    //   159: ldc_w 1507333618
    //   162: ixor
    //   163: ldc_w 2071061962
    //   166: ixor
    //   167: ldc_w 666294256
    //   170: iadd
    //   171: ldc_w 951990226
    //   174: isub
    //   175: ldc_w 1498511748
    //   178: iadd
    //   179: ldc_w 1816964714
    //   182: isub
    //   183: lookupswitch default -> 280, -1996366829 -> 280, 495965891 -> 289
    //   208: iload #8
    //   210: ldc_w 210698451
    //   213: isub
    //   214: ldc_w 1611659071
    //   217: ixor
    //   218: ldc_w 896755137
    //   221: isub
    //   222: ldc_w 1984337052
    //   225: iadd
    //   226: ldc_w 182697839
    //   229: iadd
    //   230: ldc_w 1095822096
    //   233: ixor
    //   234: lookupswitch default -> 151, -1664857665 -> 92, 1976300977 -> 151
    //   260: ldc_w 664651314
    //   263: ldc_w -882105617
    //   266: ldc_w -1381681125
    //   269: isub
    //   270: ishr
    //   271: ldc_w -1787114942
    //   274: ixor
    //   275: istore #8
    //   277: goto -> 208
    //   280: return
    //   281: ldc_w 1452789913
    //   284: istore #8
    //   286: goto -> 66
    //   289: iload_2
    //   290: iload_1
    //   291: if_icmpge -> 299
    //   294: iconst_0
    //   295: istore_3
    //   296: goto -> 3
    //   299: ldc_w -1814056187
    //   302: dup
    //   303: ior
    //   304: ldc_w -1944059677
    //   307: ior
    //   308: ldc_w -810695429
    //   311: iand
    //   312: istore #8
    //   314: goto -> 157
  }
  
  public void method_25394(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 256
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   14: ldc2_w 2.0
    //   17: ddiv
    //   18: dsub
    //   19: iload #26
    //   21: bipush #8
    //   23: iadd
    //   24: i2d
    //   25: sipush #245
    //   28: sipush #245
    //   31: sipush #245
    //   34: sipush #255
    //   37: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   42: checkcast pw
    //   45: iconst_0
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;Z)D
    //   51: pop2
    //   52: aload_1
    //   53: iload #29
    //   55: i2d
    //   56: iload #26
    //   58: i2d
    //   59: iload #29
    //   61: iload #7
    //   63: iadd
    //   64: i2d
    //   65: iload #26
    //   67: iload #27
    //   69: iadd
    //   70: i2d
    //   71: ldc2_w 5.0
    //   74: ldc2_w 5.0
    //   77: ldc2_w 5.0
    //   80: ldc2_w 5.0
    //   83: bipush #60
    //   85: bipush #60
    //   87: bipush #65
    //   89: sipush #255
    //   92: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   97: checkcast pw
    //   100: <illegal opcode> JNT : ()Lpw;
    //   105: <illegal opcode> JNT : ()Lpw;
    //   110: dconst_0
    //   111: iconst_0
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DZ)V
    //   117: <illegal opcode> JNT : ()Lcu;
    //   122: ldc_w 948773849
    //   125: ldc_w -846447989
    //   128: isub
    //   129: ldc_w 1795221838
    //   132: ixor
    //   133: ldc_w 'ύ֭ٽ׍׭ٝ'
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   141: checkcast java/lang/StringBuilder
    //   144: goto -> 220
    //   147: iload #32
    //   149: ldc_w 148516005
    //   152: ixor
    //   153: ldc_w 309423461
    //   156: iadd
    //   157: ldc_w 39263512
    //   160: iadd
    //   161: ldc_w 536009111
    //   164: isub
    //   165: ldc_w 1164338038
    //   168: isub
    //   169: ldc_w 176739992
    //   172: iadd
    //   173: lookupswitch default -> 3, -154014703 -> 3, 2122586492 -> 2641
    //   200: ldc_w 1090965675
    //   203: ldc_w -777103855
    //   206: ishr
    //   207: ldc_w 872670380
    //   210: ior
    //   211: ldc_w -23068996
    //   214: iand
    //   215: istore #32
    //   217: goto -> 147
    //   220: ldc_w 277173827
    //   223: ldc_w 2096627201
    //   226: ior
    //   227: ldc_w -2146958904
    //   230: ior
    //   231: ldc_w -662853138
    //   234: iand
    //   235: istore #32
    //   237: goto -> 2388
    //   240: ldc_w -1778609084
    //   243: ldc_w 2067913716
    //   246: iand
    //   247: ldc_w 832413353
    //   250: ixor
    //   251: istore #32
    //   253: goto -> 730
    //   256: ldc_w -598907689
    //   259: istore #32
    //   261: goto -> 2521
    //   264: ldc_w 973105357
    //   267: dup
    //   268: ishr
    //   269: ldc_w -867169838
    //   272: ixor
    //   273: istore #32
    //   275: goto -> 147
    //   278: swap
    //   279: ldc_w -132576672
    //   282: ldc_w 1143629737
    //   285: ior
    //   286: ldc_w -63213590
    //   289: ixor
    //   290: dup2
    //   291: if_icmpge -> 601
    //   294: pop
    //   295: dup2
    //   296: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   301: dup
    //   302: iconst_0
    //   303: iand
    //   304: bipush #16
    //   306: ishr
    //   307: swap
    //   308: iconst_0
    //   309: ishl
    //   310: ior
    //   311: sipush #240
    //   314: ixor
    //   315: dup
    //   316: ldc_w 65024
    //   319: iand
    //   320: bipush #9
    //   322: ishr
    //   323: swap
    //   324: bipush #7
    //   326: ishl
    //   327: ior
    //   328: dup
    //   329: ldc_w 65535
    //   332: iand
    //   333: iconst_0
    //   334: ishr
    //   335: swap
    //   336: bipush #16
    //   338: ishl
    //   339: ior
    //   340: dup
    //   341: ldc_w 65024
    //   344: iand
    //   345: bipush #9
    //   347: ishr
    //   348: swap
    //   349: bipush #7
    //   351: ishl
    //   352: ior
    //   353: i2c
    //   354: dup
    //   355: dup2_x2
    //   356: pop2
    //   357: dup2_x2
    //   358: dup2_x1
    //   359: pop2
    //   360: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   365: pop
    //   366: ldc_w 92867916
    //   369: ldc_w -1714940051
    //   372: ior
    //   373: iconst_1
    //   374: ior
    //   375: ldc_w 1647370257
    //   378: iand
    //   379: iadd
    //   380: swap
    //   381: goto -> 278
    //   384: swap
    //   385: ldc_w -610731611
    //   388: ldc_w -162481213
    //   391: iand
    //   392: bipush #8
    //   394: ior
    //   395: ldc_w 7143470
    //   398: iand
    //   399: dup2
    //   400: if_icmpge -> 866
    //   403: pop
    //   404: dup2
    //   405: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   410: dup
    //   411: iconst_0
    //   412: iand
    //   413: bipush #16
    //   415: ishr
    //   416: swap
    //   417: iconst_0
    //   418: ishl
    //   419: ior
    //   420: dup
    //   421: ldc_w 65535
    //   424: iand
    //   425: iconst_0
    //   426: ishr
    //   427: swap
    //   428: bipush #16
    //   430: ishl
    //   431: ior
    //   432: dup
    //   433: ldc_w 63488
    //   436: iand
    //   437: bipush #11
    //   439: ishr
    //   440: swap
    //   441: iconst_5
    //   442: ishl
    //   443: ior
    //   444: dup
    //   445: ldc_w 61440
    //   448: iand
    //   449: bipush #12
    //   451: ishr
    //   452: swap
    //   453: iconst_4
    //   454: ishl
    //   455: ior
    //   456: bipush #111
    //   458: isub
    //   459: i2c
    //   460: dup
    //   461: dup2_x2
    //   462: pop2
    //   463: dup2_x2
    //   464: dup2_x1
    //   465: pop2
    //   466: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   471: pop
    //   472: ldc_w 217204446
    //   475: ldc_w 1124618415
    //   478: iushr
    //   479: sipush #6629
    //   482: ixor
    //   483: iadd
    //   484: swap
    //   485: goto -> 384
    //   488: swap
    //   489: ldc_w 1700731555
    //   492: ldc_w -232468903
    //   495: iushr
    //   496: iconst_4
    //   497: ior
    //   498: ldc_w 631499087
    //   501: iand
    //   502: dup2
    //   503: if_icmpge -> 264
    //   506: pop
    //   507: dup2
    //   508: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   513: dup
    //   514: ldc_w 65408
    //   517: iand
    //   518: bipush #7
    //   520: ishr
    //   521: swap
    //   522: bipush #9
    //   524: ishl
    //   525: ior
    //   526: dup
    //   527: ldc_w 65024
    //   530: iand
    //   531: bipush #9
    //   533: ishr
    //   534: swap
    //   535: bipush #7
    //   537: ishl
    //   538: ior
    //   539: dup
    //   540: ldc_w 65520
    //   543: iand
    //   544: iconst_4
    //   545: ishr
    //   546: swap
    //   547: bipush #12
    //   549: ishl
    //   550: ior
    //   551: dup
    //   552: ldc_w 32768
    //   555: iand
    //   556: bipush #15
    //   558: ishr
    //   559: swap
    //   560: iconst_1
    //   561: ishl
    //   562: ior
    //   563: bipush #61
    //   565: iadd
    //   566: i2c
    //   567: dup
    //   568: dup2_x2
    //   569: pop2
    //   570: dup2_x2
    //   571: dup2_x1
    //   572: pop2
    //   573: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   578: pop
    //   579: ldc_w -144049196
    //   582: ldc_w 305476362
    //   585: ldc_w -975402920
    //   588: iushr
    //   589: iand
    //   590: iconst_1
    //   591: ior
    //   592: ldc_w 363285473
    //   595: iand
    //   596: iadd
    //   597: swap
    //   598: goto -> 240
    //   601: pop2
    //   602: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   607: iload #25
    //   609: iload #22
    //   611: iconst_2
    //   612: idiv
    //   613: iadd
    //   614: i2d
    //   615: <illegal opcode> JNT : ()Lcu;
    //   620: ldc_w -1105738967
    //   623: ldc_w 1666150029
    //   626: dup2
    //   627: ishr
    //   628: imul
    //   629: ishr
    //   630: iconst_0
    //   631: ior
    //   632: ldc_w 368832
    //   635: iand
    //   636: ldc_w 'ￎｵｗ'
    //   639: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   644: checkcast java/lang/StringBuilder
    //   647: goto -> 788
    //   650: ldc_w -1098380932
    //   653: ldc_w -1098574512
    //   656: imul
    //   657: ldc_w -1236748278
    //   660: ior
    //   661: ldc_w -143001265
    //   664: iand
    //   665: istore #32
    //   667: goto -> 2388
    //   670: pop2
    //   671: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   676: iload #29
    //   678: iload #7
    //   680: iconst_2
    //   681: idiv
    //   682: iadd
    //   683: i2d
    //   684: <illegal opcode> JNT : ()Lcu;
    //   689: ldc_w 913208964
    //   692: dup
    //   693: isub
    //   694: iconst_0
    //   695: ior
    //   696: ldc_w 1005151376
    //   699: iand
    //   700: ldc_w '0ĠƈİŀŸ'
    //   703: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   708: checkcast java/lang/StringBuilder
    //   711: goto -> 240
    //   714: ldc_w -1112854533
    //   717: ldc_w -794688433
    //   720: ixor
    //   721: ldc_w -866070423
    //   724: ixor
    //   725: istore #32
    //   727: goto -> 1960
    //   730: iload #32
    //   732: ldc_w 90318931
    //   735: iadd
    //   736: ldc_w 661909598
    //   739: isub
    //   740: ldc_w 859736760
    //   743: ixor
    //   744: ldc_w 1463633615
    //   747: ixor
    //   748: ldc_w 1993672392
    //   751: isub
    //   752: ldc_w 1765103060
    //   755: isub
    //   756: lookupswitch default -> 1818, -1161941511 -> 488, 1381945306 -> 1818
    //   784: iconst_0
    //   785: goto -> 2056
    //   788: swap
    //   789: ldc_w -97057044
    //   792: ldc_w 2143064484
    //   795: ishr
    //   796: ldc_w -6066067
    //   799: ixor
    //   800: dup2
    //   801: if_icmpge -> 1044
    //   804: pop
    //   805: dup2
    //   806: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   811: sipush #233
    //   814: iadd
    //   815: dup
    //   816: ldc_w 65535
    //   819: iand
    //   820: iconst_0
    //   821: ishr
    //   822: swap
    //   823: bipush #16
    //   825: ishl
    //   826: ior
    //   827: iconst_0
    //   828: iadd
    //   829: sipush #216
    //   832: ixor
    //   833: bipush #33
    //   835: isub
    //   836: i2c
    //   837: dup
    //   838: dup2_x2
    //   839: pop2
    //   840: dup2_x2
    //   841: dup2_x1
    //   842: pop2
    //   843: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   848: pop
    //   849: ldc_w -1434932892
    //   852: dup
    //   853: ldc_w -1616579153
    //   856: iushr
    //   857: iand
    //   858: bipush #97
    //   860: ixor
    //   861: iadd
    //   862: swap
    //   863: goto -> 788
    //   866: pop2
    //   867: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   872: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   877: ldc2_w 2.0
    //   880: ddiv
    //   881: dsub
    //   882: iload #21
    //   884: iload #23
    //   886: iadd
    //   887: iconst_5
    //   888: iadd
    //   889: i2d
    //   890: sipush #150
    //   893: sipush #150
    //   896: sipush #150
    //   899: sipush #255
    //   902: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   907: checkcast pw
    //   910: iconst_0
    //   911: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;Z)D
    //   916: pop2
    //   917: aload_0
    //   918: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   923: astore #24
    //   925: iload #17
    //   927: iload #22
    //   929: iadd
    //   930: bipush #15
    //   932: iadd
    //   933: istore #25
    //   935: aload_1
    //   936: iload #25
    //   938: i2d
    //   939: iload #21
    //   941: i2d
    //   942: iload #25
    //   944: iload #22
    //   946: iadd
    //   947: i2d
    //   948: iload #21
    //   950: iload #23
    //   952: iadd
    //   953: i2d
    //   954: ldc2_w 4.0
    //   957: ldc2_w 4.0
    //   960: ldc2_w 4.0
    //   963: ldc2_w 4.0
    //   966: aload #24
    //   968: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   973: aload #24
    //   975: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   980: aload #24
    //   982: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   987: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   992: checkcast pw
    //   995: <illegal opcode> JNT : ()Lpw;
    //   1000: <illegal opcode> JNT : ()Lpw;
    //   1005: dconst_0
    //   1006: iconst_0
    //   1007: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DZ)V
    //   1012: <illegal opcode> JNT : ()Lcu;
    //   1017: ldc_w 1450918363
    //   1020: ldc_w -923837262
    //   1023: iand
    //   1024: iconst_0
    //   1025: ior
    //   1026: ldc_w 209715200
    //   1029: iand
    //   1030: ldc_w 'ǈŤĬ'
    //   1033: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1038: checkcast java/lang/StringBuilder
    //   1041: goto -> 278
    //   1044: pop2
    //   1045: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1050: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   1055: ldc2_w 2.0
    //   1058: ddiv
    //   1059: dsub
    //   1060: iload #21
    //   1062: iload #23
    //   1064: iadd
    //   1065: iconst_5
    //   1066: iadd
    //   1067: i2d
    //   1068: sipush #150
    //   1071: sipush #150
    //   1074: sipush #150
    //   1077: sipush #255
    //   1080: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1085: checkcast pw
    //   1088: iconst_0
    //   1089: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;Z)D
    //   1094: pop2
    //   1095: iload #15
    //   1097: iload #13
    //   1099: iadd
    //   1100: bipush #45
    //   1102: isub
    //   1103: istore #26
    //   1105: bipush #30
    //   1107: istore #27
    //   1109: iload #14
    //   1111: iload #12
    //   1113: iadd
    //   1114: iload #7
    //   1116: isub
    //   1117: bipush #20
    //   1119: isub
    //   1120: istore #28
    //   1122: iload #28
    //   1124: iload #7
    //   1126: isub
    //   1127: iload #8
    //   1129: isub
    //   1130: istore #29
    //   1132: aload_1
    //   1133: iload #28
    //   1135: i2d
    //   1136: iload #26
    //   1138: i2d
    //   1139: iload #28
    //   1141: iload #7
    //   1143: iadd
    //   1144: i2d
    //   1145: iload #26
    //   1147: iload #27
    //   1149: iadd
    //   1150: i2d
    //   1151: ldc2_w 5.0
    //   1154: ldc2_w 5.0
    //   1157: ldc2_w 5.0
    //   1160: ldc2_w 5.0
    //   1163: sipush #255
    //   1166: iconst_1
    //   1167: <illegal opcode> JNT : (II)Lpw;
    //   1172: <illegal opcode> JNT : ()Lpw;
    //   1177: <illegal opcode> JNT : ()Lpw;
    //   1182: dconst_0
    //   1183: iconst_0
    //   1184: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DZ)V
    //   1189: <illegal opcode> JNT : ()Lcu;
    //   1194: ldc_w -1887843507
    //   1197: ldc_w 1653824346
    //   1200: ishr
    //   1201: bipush #-29
    //   1203: ixor
    //   1204: ldc_w '⎷⎧'
    //   1207: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1212: checkcast java/lang/StringBuilder
    //   1215: goto -> 650
    //   1218: ldc_w -767539814
    //   1221: ldc_w -90633061
    //   1224: isub
    //   1225: ldc_w -837034069
    //   1228: ixor
    //   1229: istore #32
    //   1231: goto -> 1960
    //   1234: swap
    //   1235: ldc_w 1876902410
    //   1238: ldc_w 1793084471
    //   1241: ixor
    //   1242: iconst_3
    //   1243: ior
    //   1244: ldc_w -771743417
    //   1247: iand
    //   1248: dup2
    //   1249: if_icmpge -> 1444
    //   1252: pop
    //   1253: dup2
    //   1254: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1259: bipush #98
    //   1261: ixor
    //   1262: dup
    //   1263: ldc_w 65535
    //   1266: iand
    //   1267: iconst_0
    //   1268: ishr
    //   1269: swap
    //   1270: bipush #16
    //   1272: ishl
    //   1273: ior
    //   1274: dup
    //   1275: ldc_w 65504
    //   1278: iand
    //   1279: iconst_5
    //   1280: ishr
    //   1281: swap
    //   1282: bipush #11
    //   1284: ishl
    //   1285: ior
    //   1286: sipush #243
    //   1289: isub
    //   1290: sipush #218
    //   1293: isub
    //   1294: i2c
    //   1295: dup
    //   1296: dup2_x2
    //   1297: pop2
    //   1298: dup2_x2
    //   1299: dup2_x1
    //   1300: pop2
    //   1301: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1306: pop
    //   1307: ldc_w 705516851
    //   1310: ldc_w -365022940
    //   1313: ishr
    //   1314: iconst_0
    //   1315: ior
    //   1316: ldc_w 1498032161
    //   1319: iand
    //   1320: iadd
    //   1321: swap
    //   1322: goto -> 1234
    //   1325: ldc_w 1224776642
    //   1328: ldc_w 1563259078
    //   1331: swap
    //   1332: ishr
    //   1333: ldc_w 1865937981
    //   1336: ixor
    //   1337: istore #32
    //   1339: goto -> 730
    //   1342: swap
    //   1343: ldc_w 222724766
    //   1346: ldc_w -20130747
    //   1349: ior
    //   1350: iconst_2
    //   1351: ior
    //   1352: ldc_w 2105602
    //   1355: iand
    //   1356: dup2
    //   1357: if_icmpge -> 1218
    //   1360: pop
    //   1361: dup2
    //   1362: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1367: bipush #69
    //   1369: iadd
    //   1370: dup
    //   1371: ldc_w 65535
    //   1374: iand
    //   1375: iconst_0
    //   1376: ishr
    //   1377: swap
    //   1378: bipush #16
    //   1380: ishl
    //   1381: ior
    //   1382: dup
    //   1383: ldc_w 65472
    //   1386: iand
    //   1387: bipush #6
    //   1389: ishr
    //   1390: swap
    //   1391: bipush #10
    //   1393: ishl
    //   1394: ior
    //   1395: sipush #139
    //   1398: isub
    //   1399: dup
    //   1400: ldc_w 61440
    //   1403: iand
    //   1404: bipush #12
    //   1406: ishr
    //   1407: swap
    //   1408: iconst_4
    //   1409: ishl
    //   1410: ior
    //   1411: i2c
    //   1412: dup
    //   1413: dup2_x2
    //   1414: pop2
    //   1415: dup2_x2
    //   1416: dup2_x1
    //   1417: pop2
    //   1418: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1423: pop
    //   1424: ldc_w -1570157992
    //   1427: ldc_w -807371715
    //   1430: dup_x1
    //   1431: ior
    //   1432: imul
    //   1433: iconst_1
    //   1434: ior
    //   1435: ldc_w 990396419
    //   1438: iand
    //   1439: iadd
    //   1440: swap
    //   1441: goto -> 650
    //   1444: pop2
    //   1445: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1450: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1455: aload #31
    //   1457: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1462: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1467: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   1472: ldc2_w 2.0
    //   1475: ddiv
    //   1476: dsub
    //   1477: iload #15
    //   1479: bipush #8
    //   1481: iadd
    //   1482: i2d
    //   1483: sipush #245
    //   1486: sipush #245
    //   1489: sipush #245
    //   1492: sipush #255
    //   1495: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1500: checkcast pw
    //   1503: iconst_0
    //   1504: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;Z)D
    //   1509: pop2
    //   1510: iload #15
    //   1512: bipush #45
    //   1514: iadd
    //   1515: istore #16
    //   1517: iload #14
    //   1519: bipush #20
    //   1521: iadd
    //   1522: istore #17
    //   1524: iload #16
    //   1526: istore #18
    //   1528: aload_0
    //   1529: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   1534: aload_0
    //   1535: aload_1
    //   1536: iload #17
    //   1538: iload #18
    //   1540: sipush #200
    //   1543: sipush #200
    //   1546: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   1551: iload #17
    //   1553: sipush #200
    //   1556: iadd
    //   1557: bipush #15
    //   1559: iadd
    //   1560: istore #19
    //   1562: iload #18
    //   1564: istore #20
    //   1566: aload_0
    //   1567: aload_1
    //   1568: iload #19
    //   1570: iload #20
    //   1572: bipush #20
    //   1574: sipush #200
    //   1577: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   1582: iload #18
    //   1584: sipush #200
    //   1587: iadd
    //   1588: bipush #15
    //   1590: iadd
    //   1591: istore #21
    //   1593: iload #12
    //   1595: bipush #40
    //   1597: isub
    //   1598: bipush #15
    //   1600: isub
    //   1601: iconst_2
    //   1602: idiv
    //   1603: istore #22
    //   1605: bipush #30
    //   1607: istore #23
    //   1609: aload_1
    //   1610: iload #17
    //   1612: i2d
    //   1613: iload #21
    //   1615: i2d
    //   1616: iload #17
    //   1618: iload #22
    //   1620: iadd
    //   1621: i2d
    //   1622: iload #21
    //   1624: iload #23
    //   1626: iadd
    //   1627: i2d
    //   1628: ldc2_w 4.0
    //   1631: ldc2_w 4.0
    //   1634: ldc2_w 4.0
    //   1637: ldc2_w 4.0
    //   1640: aload_0
    //   1641: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   1646: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1651: aload_0
    //   1652: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   1657: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1662: aload_0
    //   1663: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   1668: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1673: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1678: checkcast pw
    //   1681: <illegal opcode> JNT : ()Lpw;
    //   1686: <illegal opcode> JNT : ()Lpw;
    //   1691: dconst_0
    //   1692: iconst_0
    //   1693: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DZ)V
    //   1698: <illegal opcode> JNT : ()Lcu;
    //   1703: ldc_w -638701912
    //   1706: ldc_w -350725959
    //   1709: ldc_w -1699682586
    //   1712: iand
    //   1713: iand
    //   1714: iconst_0
    //   1715: ior
    //   1716: ldc_w 1166673681
    //   1719: iand
    //   1720: ldc_w 'ɿʋ˧˟˧˻ˇ˳'
    //   1723: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1728: checkcast java/lang/StringBuilder
    //   1731: goto -> 1884
    //   1734: pop2
    //   1735: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1740: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1745: aload #30
    //   1747: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1752: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1757: iload #14
    //   1759: iload #12
    //   1761: iconst_2
    //   1762: idiv
    //   1763: iadd
    //   1764: i2d
    //   1765: <illegal opcode> JNT : ()Lcu;
    //   1770: aload_0
    //   1771: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1776: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1781: astore #31
    //   1783: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1788: checkcast java/lang/StringBuilder
    //   1791: ldc_w -332908687
    //   1794: ldc_w -756044307
    //   1797: iushr
    //   1798: iconst_0
    //   1799: ior
    //   1800: ldc_w -1680859586
    //   1803: iand
    //   1804: ldc_w '䉢䟢䝂䟢䞂䂂㷂'
    //   1807: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1812: checkcast java/lang/StringBuilder
    //   1815: goto -> 1234
    //   1818: swap
    //   1819: ldc_w -2124596102
    //   1822: dup
    //   1823: ishl
    //   1824: ldc_w -402653182
    //   1827: ixor
    //   1828: dup2
    //   1829: if_icmpge -> 200
    //   1832: pop
    //   1833: dup2
    //   1834: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1839: bipush #57
    //   1841: iadd
    //   1842: sipush #141
    //   1845: ixor
    //   1846: bipush #40
    //   1848: ixor
    //   1849: bipush #66
    //   1851: iadd
    //   1852: bipush #106
    //   1854: ixor
    //   1855: i2c
    //   1856: dup
    //   1857: dup2_x2
    //   1858: pop2
    //   1859: dup2_x2
    //   1860: dup2_x1
    //   1861: pop2
    //   1862: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1867: pop
    //   1868: ldc_w -164074655
    //   1871: ldc_w -1283665913
    //   1874: iadd
    //   1875: ldc_w -1447740567
    //   1878: ixor
    //   1879: iadd
    //   1880: swap
    //   1881: goto -> 1325
    //   1884: swap
    //   1885: ldc_w -1319487755
    //   1888: dup
    //   1889: ishr
    //   1890: iconst_0
    //   1891: ior
    //   1892: bipush #8
    //   1894: iand
    //   1895: dup2
    //   1896: if_icmpge -> 2696
    //   1899: pop
    //   1900: dup2
    //   1901: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1906: bipush #93
    //   1908: ixor
    //   1909: bipush #94
    //   1911: ixor
    //   1912: dup
    //   1913: ldc_w 65532
    //   1916: iand
    //   1917: iconst_2
    //   1918: ishr
    //   1919: swap
    //   1920: bipush #14
    //   1922: ishl
    //   1923: ior
    //   1924: bipush #92
    //   1926: ixor
    //   1927: sipush #140
    //   1930: ixor
    //   1931: i2c
    //   1932: dup
    //   1933: dup2_x2
    //   1934: pop2
    //   1935: dup2_x2
    //   1936: dup2_x1
    //   1937: pop2
    //   1938: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1943: pop
    //   1944: ldc_w 1773887192
    //   1947: ldc_w 1566600579
    //   1950: ior
    //   1951: ldc_w 2113634266
    //   1954: ixor
    //   1955: iadd
    //   1956: swap
    //   1957: goto -> 1884
    //   1960: iload #32
    //   1962: ldc_w 1190849030
    //   1965: ixor
    //   1966: ldc_w 1975094835
    //   1969: isub
    //   1970: ldc_w 1266713929
    //   1973: ixor
    //   1974: ldc_w 157770090
    //   1977: isub
    //   1978: ldc_w 30568785
    //   1981: iadd
    //   1982: ldc_w 2077757359
    //   1985: ixor
    //   1986: lookupswitch default -> 2012, -509606510 -> 2012, 1226578279 -> 670
    //   2012: pop2
    //   2013: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2018: iload #28
    //   2020: iload #7
    //   2022: iconst_2
    //   2023: idiv
    //   2024: iadd
    //   2025: i2d
    //   2026: <illegal opcode> JNT : ()Lcu;
    //   2031: ldc_w -145029884
    //   2034: ldc_w 1831811270
    //   2037: imul
    //   2038: ldc_w -650460904
    //   2041: ixor
    //   2042: ldc_w '－ａ'
    //   2045: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2050: checkcast java/lang/StringBuilder
    //   2053: goto -> 1325
    //   2056: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2061: checkcast pw
    //   2064: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2069: <illegal opcode> JNT : (DDDDI)V
    //   2074: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2079: checkcast net/minecraft/class_310
    //   2082: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   2087: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2092: istore #5
    //   2094: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2099: checkcast net/minecraft/class_310
    //   2102: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   2107: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2112: istore #6
    //   2114: bipush #70
    //   2116: istore #7
    //   2118: bipush #8
    //   2120: istore #8
    //   2122: iload #7
    //   2124: iconst_2
    //   2125: imul
    //   2126: iload #8
    //   2128: iadd
    //   2129: istore #9
    //   2131: iload #9
    //   2133: bipush #40
    //   2135: iadd
    //   2136: istore #10
    //   2138: sipush #275
    //   2141: istore #11
    //   2143: iload #10
    //   2145: iload #11
    //   2147: <illegal opcode> JNT : (II)I
    //   2152: istore #12
    //   2154: sipush #370
    //   2157: istore #13
    //   2159: iload #5
    //   2161: iload #12
    //   2163: isub
    //   2164: iconst_2
    //   2165: idiv
    //   2166: istore #14
    //   2168: iload #6
    //   2170: iload #13
    //   2172: isub
    //   2173: iconst_2
    //   2174: idiv
    //   2175: istore #15
    //   2177: aload_1
    //   2178: iload #14
    //   2180: i2d
    //   2181: iload #15
    //   2183: i2d
    //   2184: iload #14
    //   2186: iload #12
    //   2188: iadd
    //   2189: i2d
    //   2190: iload #15
    //   2192: iload #13
    //   2194: iadd
    //   2195: i2d
    //   2196: dconst_0
    //   2197: dconst_0
    //   2198: ldc2_w 8.0
    //   2201: ldc2_w 8.0
    //   2204: bipush #30
    //   2206: bipush #30
    //   2208: bipush #35
    //   2210: sipush #240
    //   2213: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2218: checkcast pw
    //   2221: <illegal opcode> JNT : ()Lpw;
    //   2226: <illegal opcode> JNT : ()Lpw;
    //   2231: dconst_0
    //   2232: iconst_0
    //   2233: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DZ)V
    //   2238: aload_1
    //   2239: iload #14
    //   2241: i2d
    //   2242: iload #15
    //   2244: i2d
    //   2245: iload #14
    //   2247: iload #12
    //   2249: iadd
    //   2250: i2d
    //   2251: iload #15
    //   2253: bipush #30
    //   2255: iadd
    //   2256: i2d
    //   2257: dconst_0
    //   2258: dconst_0
    //   2259: dconst_0
    //   2260: dconst_0
    //   2261: bipush #40
    //   2263: bipush #40
    //   2265: bipush #45
    //   2267: sipush #255
    //   2270: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2275: checkcast pw
    //   2278: <illegal opcode> JNT : ()Lpw;
    //   2283: <illegal opcode> JNT : ()Lpw;
    //   2288: dconst_0
    //   2289: iconst_0
    //   2290: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DZ)V
    //   2295: iload #14
    //   2297: i2d
    //   2298: iload #15
    //   2300: bipush #30
    //   2302: iadd
    //   2303: i2d
    //   2304: iload #14
    //   2306: iload #12
    //   2308: iadd
    //   2309: i2d
    //   2310: iload #15
    //   2312: bipush #31
    //   2314: iadd
    //   2315: i2d
    //   2316: sipush #255
    //   2319: iconst_1
    //   2320: <illegal opcode> JNT : (II)Lpw;
    //   2325: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2330: <illegal opcode> JNT : (DDDDI)V
    //   2335: <illegal opcode> JNT : ()Lcu;
    //   2340: aload_0
    //   2341: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2346: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2351: astore #30
    //   2353: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2358: checkcast java/lang/StringBuilder
    //   2361: ldc_w 2127490299
    //   2364: ldc_w 306267289
    //   2367: iadd
    //   2368: iconst_0
    //   2369: ior
    //   2370: ldc_w 618663016
    //   2373: iand
    //   2374: ldc_w 'ߡुऩुख़ޙۉ'
    //   2377: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2382: checkcast java/lang/StringBuilder
    //   2385: goto -> 2740
    //   2388: iload #32
    //   2390: ldc_w 653590461
    //   2393: isub
    //   2394: ldc_w 843286117
    //   2397: ixor
    //   2398: ldc_w 783334988
    //   2401: ixor
    //   2402: ldc_w 936932014
    //   2405: ixor
    //   2406: ldc_w 1828162916
    //   2409: iadd
    //   2410: ldc_w 478358504
    //   2413: ixor
    //   2414: lookupswitch default -> 1342, 220419206 -> 1342, 454575622 -> 2440
    //   2440: swap
    //   2441: ldc_w -987311771
    //   2444: ldc_w -846203060
    //   2447: iushr
    //   2448: iconst_2
    //   2449: ior
    //   2450: ldc_w 1470104838
    //   2453: iand
    //   2454: dup2
    //   2455: if_icmpge -> 714
    //   2458: pop
    //   2459: dup2
    //   2460: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2465: bipush #97
    //   2467: iadd
    //   2468: sipush #214
    //   2471: iadd
    //   2472: bipush #89
    //   2474: isub
    //   2475: bipush #123
    //   2477: isub
    //   2478: dup
    //   2479: ldc_w 65520
    //   2482: iand
    //   2483: iconst_4
    //   2484: ishr
    //   2485: swap
    //   2486: bipush #12
    //   2488: ishl
    //   2489: ior
    //   2490: i2c
    //   2491: dup
    //   2492: dup2_x2
    //   2493: pop2
    //   2494: dup2_x2
    //   2495: dup2_x1
    //   2496: pop2
    //   2497: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2502: pop
    //   2503: ldc_w -1393859336
    //   2506: ldc_w -1494274923
    //   2509: iushr
    //   2510: iconst_0
    //   2511: ior
    //   2512: ldc_w 156482201
    //   2515: iand
    //   2516: iadd
    //   2517: swap
    //   2518: goto -> 220
    //   2521: <illegal opcode> JNT : ()V
    //   2526: iload_2
    //   2527: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2532: checkcast net/minecraft/class_310
    //   2535: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   2540: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2545: imul
    //   2546: istore_2
    //   2547: iload_3
    //   2548: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2553: checkcast net/minecraft/class_310
    //   2556: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   2561: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2566: imul
    //   2567: istore_3
    //   2568: aload_0
    //   2569: aload_1
    //   2570: iload_2
    //   2571: iload_3
    //   2572: fload #4
    //   2574: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIF)V
    //   2579: dconst_0
    //   2580: dconst_0
    //   2581: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2586: checkcast net/minecraft/class_310
    //   2589: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   2594: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2599: i2d
    //   2600: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2605: checkcast net/minecraft/class_310
    //   2608: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   2613: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2618: i2d
    //   2619: iconst_0
    //   2620: iconst_0
    //   2621: iconst_0
    //   2622: <illegal opcode> JNT : ()Lgr;
    //   2627: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2632: ifeq -> 784
    //   2635: sipush #180
    //   2638: goto -> 2056
    //   2641: pop2
    //   2642: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2647: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   2652: ldc2_w 2.0
    //   2655: ddiv
    //   2656: dsub
    //   2657: iload #26
    //   2659: bipush #8
    //   2661: iadd
    //   2662: i2d
    //   2663: sipush #245
    //   2666: sipush #245
    //   2669: sipush #245
    //   2672: sipush #255
    //   2675: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2680: checkcast pw
    //   2683: iconst_0
    //   2684: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;Z)D
    //   2689: pop2
    //   2690: <illegal opcode> JNT : ()V
    //   2695: return
    //   2696: pop2
    //   2697: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2702: iload #17
    //   2704: iload #22
    //   2706: iconst_2
    //   2707: idiv
    //   2708: iadd
    //   2709: i2d
    //   2710: <illegal opcode> JNT : ()Lcu;
    //   2715: ldc_w -746544763
    //   2718: ldc_w 1214495343
    //   2721: iushr
    //   2722: ldc_w 108289
    //   2725: ixor
    //   2726: ldc_w '开炀氀欀氀満栀涀'
    //   2729: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2734: checkcast java/lang/StringBuilder
    //   2737: goto -> 384
    //   2740: swap
    //   2741: ldc_w -1111727173
    //   2744: ldc_w 1735945267
    //   2747: ishl
    //   2748: ldc_w 500695047
    //   2751: ixor
    //   2752: dup2
    //   2753: if_icmpge -> 1734
    //   2756: pop
    //   2757: dup2
    //   2758: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2763: bipush #125
    //   2765: isub
    //   2766: bipush #36
    //   2768: isub
    //   2769: dup
    //   2770: ldc_w 65024
    //   2773: iand
    //   2774: bipush #9
    //   2776: ishr
    //   2777: swap
    //   2778: bipush #7
    //   2780: ishl
    //   2781: ior
    //   2782: dup
    //   2783: ldc_w 64512
    //   2786: iand
    //   2787: bipush #10
    //   2789: ishr
    //   2790: swap
    //   2791: bipush #6
    //   2793: ishl
    //   2794: ior
    //   2795: sipush #165
    //   2798: isub
    //   2799: i2c
    //   2800: dup
    //   2801: dup2_x2
    //   2802: pop2
    //   2803: dup2_x2
    //   2804: dup2_x1
    //   2805: pop2
    //   2806: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2811: pop
    //   2812: ldc_w -686051596
    //   2815: ldc_w 1024800154
    //   2818: imul
    //   2819: iconst_1
    //   2820: ior
    //   2821: ldc_w 798005
    //   2824: iand
    //   2825: iadd
    //   2826: swap
    //   2827: goto -> 2740
  }
  
  public void miw(class_332 paramclass_332, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: goto -> 408
    //   3: iload #7
    //   5: iload #6
    //   7: if_icmpge -> 243
    //   10: iconst_0
    //   11: istore #8
    //   13: goto -> 416
    //   16: ldc_w 114412032
    //   19: ldc_w 1852920273
    //   22: iushr
    //   23: ldc_w 1975020333
    //   26: ixor
    //   27: istore #11
    //   29: goto -> 334
    //   32: <illegal opcode> JNT : ()Lxa;
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   42: aload_1
    //   43: bipush #50
    //   45: bipush #50
    //   47: bipush #55
    //   49: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   54: checkcast pw
    //   57: iload_2
    //   58: iconst_1
    //   59: isub
    //   60: i2d
    //   61: iload_3
    //   62: iconst_1
    //   63: isub
    //   64: i2d
    //   65: iload_2
    //   66: iload #4
    //   68: iadd
    //   69: iconst_1
    //   70: iadd
    //   71: i2d
    //   72: iload_3
    //   73: iload #5
    //   75: iadd
    //   76: iconst_1
    //   77: iadd
    //   78: i2d
    //   79: ldc2_w 2.0
    //   82: ldc2_w 2.0
    //   85: ldc2_w 2.0
    //   88: ldc2_w 2.0
    //   91: dconst_1
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDDD)V
    //   97: iload_2
    //   98: aload_0
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   104: iload #4
    //   106: i2d
    //   107: dmul
    //   108: d2i
    //   109: iadd
    //   110: istore #7
    //   112: iload_3
    //   113: dconst_1
    //   114: aload_0
    //   115: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   120: dsub
    //   121: iload #5
    //   123: i2d
    //   124: dmul
    //   125: d2i
    //   126: iadd
    //   127: istore #8
    //   129: aload_1
    //   130: iconst_0
    //   131: iconst_0
    //   132: iconst_0
    //   133: sipush #200
    //   136: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   141: checkcast pw
    //   144: iload #7
    //   146: i2d
    //   147: iload #8
    //   149: i2d
    //   150: ldc2_w 6.0
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDD)V
    //   158: aload_1
    //   159: sipush #255
    //   162: sipush #255
    //   165: sipush #255
    //   168: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   173: checkcast pw
    //   176: iload #7
    //   178: i2d
    //   179: iload #8
    //   181: i2d
    //   182: ldc2_w 5.0
    //   185: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDD)V
    //   190: aload_0
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   196: astore #9
    //   198: aload_1
    //   199: aload #9
    //   201: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   206: aload #9
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   213: aload #9
    //   215: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   220: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   225: checkcast pw
    //   228: iload #7
    //   230: i2d
    //   231: iload #8
    //   233: i2d
    //   234: ldc2_w 4.0
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDD)V
    //   242: return
    //   243: ldc_w 1791658249
    //   246: ldc_w -1696238357
    //   249: ixor
    //   250: ldc_w 110258619
    //   253: ixor
    //   254: istore #11
    //   256: goto -> 334
    //   259: iload #11
    //   261: ldc_w 1314725065
    //   264: ixor
    //   265: ldc_w 1227618234
    //   268: ixor
    //   269: ldc_w 1202225457
    //   272: isub
    //   273: ldc_w 499897697
    //   276: ixor
    //   277: ldc_w 970618248
    //   280: ixor
    //   281: ldc_w 1121140515
    //   284: ixor
    //   285: lookupswitch default -> 506, -2082907539 -> 506, 936941196 -> 432
    //   312: iload #4
    //   314: iconst_4
    //   315: idiv
    //   316: istore #6
    //   318: <illegal opcode> JNT : ()Lxa;
    //   323: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   328: iconst_0
    //   329: istore #7
    //   331: goto -> 16
    //   334: iload #11
    //   336: ldc_w 224451262
    //   339: ixor
    //   340: ldc_w 583909272
    //   343: isub
    //   344: ldc_w 1855797865
    //   347: iadd
    //   348: ldc_w 483023587
    //   351: ixor
    //   352: ldc_w 789806231
    //   355: iadd
    //   356: ldc_w 994935660
    //   359: iadd
    //   360: lookupswitch default -> 32, -976776354 -> 32, 1120106290 -> 3
    //   388: ldc_w -1261467183
    //   391: ldc_w -968138871
    //   394: imul
    //   395: ldc_w 578988459
    //   398: ior
    //   399: ldc_w 1001631147
    //   402: iand
    //   403: istore #11
    //   405: goto -> 259
    //   408: ldc_w -740135797
    //   411: istore #11
    //   413: goto -> 312
    //   416: ldc_w -1546767959
    //   419: ldc_w -1919782100
    //   422: ixor
    //   423: ldc_w -1310186623
    //   426: ixor
    //   427: istore #11
    //   429: goto -> 259
    //   432: iload #8
    //   434: iload #6
    //   436: if_icmpge -> 388
    //   439: aload_0
    //   440: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   445: iload #7
    //   447: iload #6
    //   449: imul
    //   450: iload #8
    //   452: iadd
    //   453: iaload
    //   454: istore #9
    //   456: iload #9
    //   458: <illegal opcode> JNT : (I)Ljava/lang/Object;
    //   463: checkcast pw
    //   466: astore #10
    //   468: <illegal opcode> JNT : ()Lxa;
    //   473: iload_2
    //   474: iload #8
    //   476: iconst_4
    //   477: imul
    //   478: iadd
    //   479: i2d
    //   480: iload_3
    //   481: iload #7
    //   483: iconst_4
    //   484: imul
    //   485: iadd
    //   486: i2d
    //   487: ldc2_w 4.0
    //   490: ldc2_w 4.0
    //   493: aload #10
    //   495: <illegal opcode> JNT : (Ljava/lang/Object;DDDDLjava/lang/Object;)V
    //   500: iinc #8, 1
    //   503: goto -> 416
    //   506: iinc #7, 1
    //   509: goto -> 16
  }
  
  public void htv(class_332 paramclass_332, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: goto -> 90
    //   3: iload #10
    //   5: ldc_w 2023220971
    //   8: iadd
    //   9: ldc_w 138925985
    //   12: ixor
    //   13: ldc_w 352140355
    //   16: isub
    //   17: ldc_w 1673141980
    //   20: iadd
    //   21: ldc_w 2056870740
    //   24: ixor
    //   25: ldc_w 2002849117
    //   28: iadd
    //   29: lookupswitch default -> 98, 875870715 -> 183, 1498422325 -> 98
    //   56: ldc_w 108500963
    //   59: dup
    //   60: ishr
    //   61: ldc_w 134162777
    //   64: ixor
    //   65: istore #10
    //   67: goto -> 3
    //   70: ldc_w -1144447780
    //   73: ldc_w -1870056261
    //   76: ishr
    //   77: ldc_w -932957663
    //   80: ior
    //   81: ldc_w -865681809
    //   84: iand
    //   85: istore #10
    //   87: goto -> 3
    //   90: ldc_w -1059634076
    //   93: istore #10
    //   95: goto -> 161
    //   98: iload #7
    //   100: iload #6
    //   102: if_icmpge -> 56
    //   105: aload_0
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   111: iload #7
    //   113: iaload
    //   114: istore #8
    //   116: iload #8
    //   118: <illegal opcode> JNT : (I)Ljava/lang/Object;
    //   123: checkcast pw
    //   126: astore #9
    //   128: <illegal opcode> JNT : ()Lxa;
    //   133: iload_2
    //   134: i2d
    //   135: iload_3
    //   136: iload #7
    //   138: iconst_4
    //   139: imul
    //   140: iadd
    //   141: i2d
    //   142: iload #4
    //   144: i2d
    //   145: ldc2_w 4.0
    //   148: aload #9
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;DDDDLjava/lang/Object;)V
    //   155: iinc #7, 1
    //   158: goto -> 70
    //   161: iload #5
    //   163: iconst_4
    //   164: idiv
    //   165: istore #6
    //   167: <illegal opcode> JNT : ()Lxa;
    //   172: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   177: iconst_0
    //   178: istore #7
    //   180: goto -> 70
    //   183: <illegal opcode> JNT : ()Lxa;
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   193: aload_1
    //   194: bipush #50
    //   196: bipush #50
    //   198: bipush #55
    //   200: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   205: checkcast pw
    //   208: iload_2
    //   209: iconst_1
    //   210: isub
    //   211: i2d
    //   212: iload_3
    //   213: iconst_1
    //   214: isub
    //   215: i2d
    //   216: iload_2
    //   217: iload #4
    //   219: iadd
    //   220: iconst_1
    //   221: iadd
    //   222: i2d
    //   223: iload_3
    //   224: iload #5
    //   226: iadd
    //   227: iconst_1
    //   228: iadd
    //   229: i2d
    //   230: ldc2_w 2.0
    //   233: ldc2_w 2.0
    //   236: ldc2_w 2.0
    //   239: ldc2_w 2.0
    //   242: dconst_1
    //   243: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDDD)V
    //   248: iload_3
    //   249: aload_0
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   255: ldc2_w 360.0
    //   258: ddiv
    //   259: iload #5
    //   261: i2d
    //   262: dmul
    //   263: d2i
    //   264: iadd
    //   265: istore #7
    //   267: aload_1
    //   268: iconst_0
    //   269: iconst_0
    //   270: iconst_0
    //   271: sipush #180
    //   274: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   279: checkcast pw
    //   282: iload_2
    //   283: iconst_2
    //   284: isub
    //   285: i2d
    //   286: iload #7
    //   288: iconst_2
    //   289: isub
    //   290: i2d
    //   291: iload_2
    //   292: iload #4
    //   294: iadd
    //   295: iconst_2
    //   296: iadd
    //   297: i2d
    //   298: iload #7
    //   300: iconst_2
    //   301: iadd
    //   302: i2d
    //   303: ldc2_w 2.0
    //   306: ldc2_w 2.0
    //   309: ldc2_w 2.0
    //   312: ldc2_w 2.0
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   320: aload_1
    //   321: sipush #255
    //   324: sipush #255
    //   327: sipush #255
    //   330: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   335: checkcast pw
    //   338: iload_2
    //   339: iconst_1
    //   340: isub
    //   341: i2d
    //   342: iload #7
    //   344: iconst_1
    //   345: isub
    //   346: i2d
    //   347: iload_2
    //   348: iload #4
    //   350: iadd
    //   351: iconst_1
    //   352: iadd
    //   353: i2d
    //   354: iload #7
    //   356: iconst_1
    //   357: iadd
    //   358: i2d
    //   359: dconst_1
    //   360: dconst_1
    //   361: dconst_1
    //   362: dconst_1
    //   363: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   368: return
  }
  
  public boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 526
    //   3: iload #17
    //   5: sipush #200
    //   8: iadd
    //   9: bipush #15
    //   11: iadd
    //   12: istore #19
    //   14: iload #18
    //   16: istore #20
    //   18: aload_0
    //   19: iload_3
    //   20: i2d
    //   21: iload #4
    //   23: i2d
    //   24: iload #19
    //   26: iload #20
    //   28: bipush #20
    //   30: sipush #200
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   38: ifeq -> 429
    //   41: aload_0
    //   42: iconst_1
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   48: aload_0
    //   49: iload #4
    //   51: i2d
    //   52: iload #20
    //   54: sipush #200
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;DII)V
    //   62: iconst_1
    //   63: ireturn
    //   64: ldc_w 1475296006
    //   67: ldc_w -147665049
    //   70: ishr
    //   71: ldc_w -2042493183
    //   74: ior
    //   75: ldc_w -950065397
    //   78: iand
    //   79: istore #25
    //   81: goto -> 84
    //   84: iload #25
    //   86: ldc_w 97584000
    //   89: isub
    //   90: ldc_w 874376093
    //   93: isub
    //   94: ldc_w 580890285
    //   97: iadd
    //   98: ldc_w 554139638
    //   101: ixor
    //   102: ldc_w 1501965529
    //   105: isub
    //   106: ldc_w 598423190
    //   109: isub
    //   110: lookupswitch default -> 534, -1238622016 -> 136, -758688266 -> 534
    //   136: aload_0
    //   137: iload_3
    //   138: i2d
    //   139: iload #4
    //   141: i2d
    //   142: iload #24
    //   144: iload #21
    //   146: iload #7
    //   148: iload #22
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   155: ifeq -> 64
    //   158: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   163: checkcast net/minecraft/class_310
    //   166: aload_0
    //   167: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   172: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   177: iconst_1
    //   178: ireturn
    //   179: aload_1
    //   180: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   185: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   190: checkcast net/minecraft/class_310
    //   193: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   198: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   203: i2d
    //   204: dmul
    //   205: d2i
    //   206: istore_3
    //   207: aload_1
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   213: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   218: checkcast net/minecraft/class_310
    //   221: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   231: i2d
    //   232: dmul
    //   233: d2i
    //   234: istore #4
    //   236: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   241: checkcast net/minecraft/class_310
    //   244: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   254: istore #5
    //   256: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   261: checkcast net/minecraft/class_310
    //   264: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   269: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   274: istore #6
    //   276: bipush #70
    //   278: istore #7
    //   280: bipush #8
    //   282: istore #8
    //   284: iload #7
    //   286: iconst_2
    //   287: imul
    //   288: iload #8
    //   290: iadd
    //   291: istore #9
    //   293: iload #9
    //   295: bipush #40
    //   297: iadd
    //   298: istore #10
    //   300: sipush #275
    //   303: istore #11
    //   305: iload #10
    //   307: iload #11
    //   309: <illegal opcode> JNT : (II)I
    //   314: istore #12
    //   316: sipush #370
    //   319: istore #13
    //   321: iload #5
    //   323: iload #12
    //   325: isub
    //   326: iconst_2
    //   327: idiv
    //   328: istore #14
    //   330: iload #6
    //   332: iload #13
    //   334: isub
    //   335: iconst_2
    //   336: idiv
    //   337: istore #15
    //   339: iload #15
    //   341: bipush #45
    //   343: iadd
    //   344: istore #16
    //   346: iload #14
    //   348: bipush #20
    //   350: iadd
    //   351: istore #17
    //   353: iload #16
    //   355: istore #18
    //   357: aload_0
    //   358: iload_3
    //   359: i2d
    //   360: iload #4
    //   362: i2d
    //   363: iload #17
    //   365: iload #18
    //   367: sipush #200
    //   370: sipush #200
    //   373: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   378: ifeq -> 3
    //   381: aload_0
    //   382: iconst_1
    //   383: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   388: aload_0
    //   389: iload_3
    //   390: i2d
    //   391: iload #4
    //   393: i2d
    //   394: iload #17
    //   396: iload #18
    //   398: sipush #200
    //   401: sipush #200
    //   404: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)V
    //   409: iconst_1
    //   410: ireturn
    //   411: ldc_w -277762566
    //   414: dup
    //   415: iand
    //   416: ldc_w 162141193
    //   419: ior
    //   420: ldc_w 699022925
    //   423: iand
    //   424: istore #25
    //   426: goto -> 84
    //   429: iload #15
    //   431: iload #13
    //   433: iadd
    //   434: bipush #45
    //   436: isub
    //   437: istore #21
    //   439: bipush #30
    //   441: istore #22
    //   443: iload #14
    //   445: iload #12
    //   447: iadd
    //   448: iload #7
    //   450: isub
    //   451: bipush #20
    //   453: isub
    //   454: istore #23
    //   456: iload #23
    //   458: iload #7
    //   460: isub
    //   461: iload #8
    //   463: isub
    //   464: istore #24
    //   466: aload_0
    //   467: iload_3
    //   468: i2d
    //   469: iload #4
    //   471: i2d
    //   472: iload #23
    //   474: iload #21
    //   476: iload #7
    //   478: iload #22
    //   480: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   485: ifeq -> 411
    //   488: aload_0
    //   489: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/function/Consumer;
    //   494: aload_0
    //   495: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   500: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   505: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   510: checkcast net/minecraft/class_310
    //   513: aload_0
    //   514: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   519: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   524: iconst_1
    //   525: ireturn
    //   526: ldc_w 498849256
    //   529: istore #25
    //   531: goto -> 179
    //   534: iconst_0
    //   535: ireturn
  }
  
  public boolean method_25406(class_11909 paramclass_11909) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: iconst_0
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   13: aload_0
    //   14: iconst_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   20: iconst_0
    //   21: ireturn
  }
  
  public boolean method_25403(class_11909 paramclass_11909, double paramDouble1, double paramDouble2) {
    // Byte code:
    //   0: goto -> 28
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   9: ifeq -> 58
    //   12: aload_0
    //   13: iload #7
    //   15: i2d
    //   16: iload #21
    //   18: sipush #200
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;DII)V
    //   26: iconst_1
    //   27: ireturn
    //   28: ldc_w -1101780658
    //   31: istore #22
    //   33: goto -> 72
    //   36: iconst_0
    //   37: ireturn
    //   38: ldc_w 411977445
    //   41: ldc_w -1912230776
    //   44: iand
    //   45: ldc_w -1833074068
    //   48: ior
    //   49: ldc_w -1816276354
    //   52: iand
    //   53: istore #22
    //   55: goto -> 284
    //   58: ldc_w 582462485
    //   61: dup
    //   62: ishl
    //   63: ldc_w 1477852454
    //   66: ixor
    //   67: istore #22
    //   69: goto -> 284
    //   72: aload_1
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   78: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   83: checkcast net/minecraft/class_310
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   96: i2d
    //   97: dmul
    //   98: d2i
    //   99: istore #6
    //   101: aload_1
    //   102: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   107: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   112: checkcast net/minecraft/class_310
    //   115: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   125: i2d
    //   126: dmul
    //   127: d2i
    //   128: istore #7
    //   130: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   135: checkcast net/minecraft/class_310
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   143: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   148: istore #8
    //   150: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   155: checkcast net/minecraft/class_310
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   163: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   168: istore #9
    //   170: bipush #70
    //   172: istore #10
    //   174: bipush #8
    //   176: istore #11
    //   178: iload #10
    //   180: iconst_2
    //   181: imul
    //   182: iload #11
    //   184: iadd
    //   185: istore #12
    //   187: iload #12
    //   189: bipush #40
    //   191: iadd
    //   192: istore #13
    //   194: sipush #275
    //   197: istore #14
    //   199: iload #13
    //   201: iload #14
    //   203: <illegal opcode> JNT : (II)I
    //   208: istore #15
    //   210: sipush #370
    //   213: istore #16
    //   215: iload #8
    //   217: iload #15
    //   219: isub
    //   220: iconst_2
    //   221: idiv
    //   222: istore #17
    //   224: iload #9
    //   226: iload #16
    //   228: isub
    //   229: iconst_2
    //   230: idiv
    //   231: istore #18
    //   233: iload #18
    //   235: bipush #45
    //   237: iadd
    //   238: istore #19
    //   240: iload #17
    //   242: bipush #20
    //   244: iadd
    //   245: istore #20
    //   247: iload #19
    //   249: istore #21
    //   251: aload_0
    //   252: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   257: ifeq -> 38
    //   260: aload_0
    //   261: iload #6
    //   263: i2d
    //   264: iload #7
    //   266: i2d
    //   267: iload #20
    //   269: iload #21
    //   271: sipush #200
    //   274: sipush #200
    //   277: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)V
    //   282: iconst_1
    //   283: ireturn
    //   284: iload #22
    //   286: ldc_w 66175015
    //   289: ixor
    //   290: ldc_w 978925816
    //   293: ixor
    //   294: ldc_w 1016990988
    //   297: isub
    //   298: ldc_w 205953636
    //   301: iadd
    //   302: ldc_w 1863809739
    //   305: iadd
    //   306: ldc_w 2100757472
    //   309: iadd
    //   310: lookupswitch default -> 36, -1625959940 -> 36, 1728874166 -> 3
  }
  
  public void pgf(double paramDouble1, double paramDouble2, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: goto -> 50
    //   3: aload_0
    //   4: dload_1
    //   5: iload #5
    //   7: i2d
    //   8: dsub
    //   9: iload #7
    //   11: i2d
    //   12: ddiv
    //   13: dconst_0
    //   14: dconst_1
    //   15: <illegal opcode> JNT : (DDD)D
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   25: aload_0
    //   26: dconst_1
    //   27: dload_3
    //   28: iload #6
    //   30: i2d
    //   31: dsub
    //   32: iload #8
    //   34: i2d
    //   35: ddiv
    //   36: dsub
    //   37: dconst_0
    //   38: dconst_1
    //   39: <illegal opcode> JNT : (DDD)D
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   49: return
    //   50: goto -> 3
  }
  
  public void ljn(double paramDouble, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: dload_1
    //   8: iload_3
    //   9: i2d
    //   10: dsub
    //   11: iload #4
    //   13: i2d
    //   14: ddiv
    //   15: ldc2_w 360.0
    //   18: dmul
    //   19: dconst_0
    //   20: ldc2_w 359.99
    //   23: <illegal opcode> JNT : (DDD)D
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   33: return
  }
  
  public boolean method_25404(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 174
    //   3: ldc_w -1200493523
    //   6: ldc_w 297169746
    //   9: imul
    //   10: ldc_w -939502067
    //   13: ior
    //   14: ldc_w -590514307
    //   17: iand
    //   18: istore_2
    //   19: goto -> 72
    //   22: aload_1
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   28: sipush #256
    //   31: if_icmpne -> 55
    //   34: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   39: checkcast net/minecraft/class_310
    //   42: aload_0
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   53: iconst_1
    //   54: ireturn
    //   55: ldc_w -1469832706
    //   58: ldc_w 1315409476
    //   61: dup
    //   62: iushr
    //   63: iadd
    //   64: ldc_w 1409449863
    //   67: ixor
    //   68: istore_2
    //   69: goto -> 72
    //   72: iload_2
    //   73: ldc_w 1786462932
    //   76: iadd
    //   77: ldc_w 1442965914
    //   80: ixor
    //   81: ldc_w 1394897238
    //   84: isub
    //   85: ldc_w 1406664650
    //   88: isub
    //   89: ldc_w 20845942
    //   92: iadd
    //   93: ldc_w 1786750990
    //   96: isub
    //   97: lookupswitch default -> 181, 629652971 -> 124, 1354723363 -> 181
    //   124: aload_1
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   130: sipush #257
    //   133: if_icmpne -> 3
    //   136: aload_0
    //   137: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/function/Consumer;
    //   142: aload_0
    //   143: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   153: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   158: checkcast net/minecraft/class_310
    //   161: aload_0
    //   162: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   167: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   172: iconst_1
    //   173: ireturn
    //   174: ldc_w 1245803353
    //   177: istore_2
    //   178: goto -> 22
    //   181: iconst_0
    //   182: ireturn
  }
  
  public boolean dgj(double paramDouble1, double paramDouble2, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    if (paramDouble1 >= paramInt1 && paramDouble1 <= (paramInt1 + paramInt3) && paramDouble2 >= paramInt2 && paramDouble2 <= (paramInt2 + paramInt4));
  }
  
  public void method_25420(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {}
  
  public boolean method_25422() {
    return false;
  }
  
  static {
    // Byte code:
    //   0: ldc_w -1752397379
    //   3: ldc_w 1223762290
    //   6: ixor
    //   7: ldc_w -545412645
    //   10: ixor
    //   11: anewarray java/lang/invoke/MethodHandle
    //   14: putstatic ua.mvn : [Ljava/lang/invoke/MethodHandle;
    //   17: goto -> 20
    //   20: goto -> 23
    //   23: iconst_0
    //   24: iconst_0
    //   25: iconst_0
    //   26: iconst_0
    //   27: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   32: checkcast pw
    //   35: putstatic ua.uq : Lpw;
    //   38: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 214
    //   3: isub
    //   4: goto -> 520
    //   7: pop
    //   8: goto -> 811
    //   11: ishl
    //   12: goto -> 385
    //   15: iushr
    //   16: goto -> 60
    //   19: ldc_w 65504
    //   22: iand
    //   23: goto -> 772
    //   26: ldc_w 65528
    //   29: goto -> 1236
    //   32: ixor
    //   33: goto -> 628
    //   36: isub
    //   37: goto -> 95
    //   40: iand
    //   41: iconst_2
    //   42: goto -> 135
    //   45: sipush #236
    //   48: goto -> 662
    //   51: iushr
    //   52: goto -> 968
    //   55: iand
    //   56: iconst_1
    //   57: goto -> 415
    //   60: sipush #23762
    //   63: goto -> 919
    //   66: dup
    //   67: goto -> 179
    //   70: ldc_w 980087575
    //   73: goto -> 941
    //   76: swap
    //   77: aastore
    //   78: goto -> 287
    //   81: ixor
    //   82: goto -> 426
    //   85: ior
    //   86: goto -> 494
    //   89: ldc_w 849648165
    //   92: goto -> 36
    //   95: ldc_w 1732985854
    //   98: goto -> 294
    //   101: ldc_w 1436731650
    //   104: goto -> 754
    //   107: pop
    //   108: goto -> 1143
    //   111: iand
    //   112: iconst_4
    //   113: goto -> 1116
    //   116: ldc_w 204624961
    //   119: goto -> 951
    //   122: aaload
    //   123: goto -> 934
    //   126: bipush #11
    //   128: goto -> 1078
    //   131: dup2
    //   132: goto -> 600
    //   135: ishr
    //   136: swap
    //   137: bipush #14
    //   139: goto -> 959
    //   142: pop2
    //   143: invokevirtual toString : ()Ljava/lang/String;
    //   146: astore #5
    //   148: aload_3
    //   149: iconst_2
    //   150: aaload
    //   151: checkcast java/lang/String
    //   154: new java/lang/StringBuilder
    //   157: dup
    //   158: dup2_x1
    //   159: pop2
    //   160: invokespecial <init> : (Ljava/lang/String;)V
    //   163: ldc_w 696265632
    //   166: goto -> 316
    //   169: iadd
    //   170: goto -> 330
    //   173: ldc_w 780235087
    //   176: goto -> 606
    //   179: ixor
    //   180: goto -> 273
    //   183: ishl
    //   184: ior
    //   185: goto -> 846
    //   188: iadd
    //   189: goto -> 1179
    //   192: ishl
    //   193: goto -> 1204
    //   196: dup2
    //   197: invokevirtual charAt : (I)C
    //   200: goto -> 468
    //   203: pop
    //   204: goto -> 713
    //   207: ishr
    //   208: swap
    //   209: bipush #12
    //   211: goto -> 1183
    //   214: goto -> 1030
    //   217: ishl
    //   218: ior
    //   219: goto -> 651
    //   222: isub
    //   223: goto -> 364
    //   226: iadd
    //   227: goto -> 514
    //   230: dup
    //   231: goto -> 462
    //   234: bipush #88
    //   236: isub
    //   237: goto -> 1229
    //   240: dup
    //   241: goto -> 978
    //   244: iadd
    //   245: goto -> 645
    //   248: iadd
    //   249: goto -> 116
    //   252: sipush #164
    //   255: goto -> 188
    //   258: isub
    //   259: goto -> 277
    //   262: new java/lang/UnsupportedOperationException
    //   265: dup
    //   266: ldc_w 'Unsupported handle type!'
    //   269: invokespecial <init> : (Ljava/lang/String;)V
    //   272: athrow
    //   273: iconst_0
    //   274: goto -> 907
    //   277: ldc_w 285363406
    //   280: goto -> 506
    //   283: dup2
    //   284: goto -> 440
    //   287: aload_2
    //   288: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   291: goto -> 1098
    //   294: iadd
    //   295: goto -> 101
    //   298: isub
    //   299: goto -> 1065
    //   302: ldc_w -1997428667
    //   305: iand
    //   306: goto -> 478
    //   309: dup2
    //   310: invokevirtual charAt : (I)C
    //   313: goto -> 1094
    //   316: ldc_w -1831480166
    //   319: swap
    //   320: ixor
    //   321: goto -> 1371
    //   324: ldc_w 446346341
    //   327: goto -> 244
    //   330: goto -> 1286
    //   333: aload_0
    //   334: aload #7
    //   336: aload #5
    //   338: aload #6
    //   340: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   343: goto -> 446
    //   346: ldc_w 64512
    //   349: iand
    //   350: goto -> 472
    //   353: ishr
    //   354: swap
    //   355: bipush #14
    //   357: goto -> 11
    //   360: dup
    //   361: goto -> 901
    //   364: sipush #158
    //   367: goto -> 298
    //   370: isub
    //   371: goto -> 550
    //   374: iconst_2
    //   375: goto -> 353
    //   378: ishr
    //   379: swap
    //   380: bipush #15
    //   382: goto -> 1073
    //   385: ior
    //   386: goto -> 45
    //   389: pop2
    //   390: invokevirtual toString : ()Ljava/lang/String;
    //   393: iconst_0
    //   394: ldc ua
    //   396: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   399: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   402: astore #7
    //   404: iload #4
    //   406: goto -> 70
    //   409: ldc_w 960686740
    //   412: goto -> 1112
    //   415: ishr
    //   416: swap
    //   417: bipush #15
    //   419: goto -> 217
    //   422: ior
    //   423: goto -> 252
    //   426: ldc_w 960686740
    //   429: goto -> 1084
    //   432: iadd
    //   433: goto -> 1198
    //   436: ixor
    //   437: goto -> 1332
    //   440: if_icmpge -> 389
    //   443: goto -> 203
    //   446: dup
    //   447: getstatic ua.mvn : [Ljava/lang/invoke/MethodHandle;
    //   450: swap
    //   451: iload #10
    //   453: goto -> 324
    //   456: ldc_w 1726459853
    //   459: goto -> 81
    //   462: ldc_w 65532
    //   465: goto -> 768
    //   468: dup
    //   469: goto -> 19
    //   472: bipush #10
    //   474: ishr
    //   475: goto -> 1250
    //   478: iadd
    //   479: goto -> 1297
    //   482: sipush #193
    //   485: goto -> 1127
    //   488: ldc_w 716045378
    //   491: goto -> 852
    //   494: sipush #158
    //   497: goto -> 670
    //   500: ldc_w 287922976
    //   503: goto -> 782
    //   506: ixor
    //   507: goto -> 530
    //   510: iadd
    //   511: goto -> 89
    //   514: ldc_w 1175784335
    //   517: goto -> 1208
    //   520: ldc_w 1726459853
    //   523: goto -> 1316
    //   526: pop
    //   527: goto -> 733
    //   530: ldc_w 198920886
    //   533: goto -> 750
    //   536: bipush #14
    //   538: isub
    //   539: goto -> 945
    //   542: isub
    //   543: goto -> 230
    //   546: isub
    //   547: goto -> 500
    //   550: lookupswitch default -> 262, 136093329 -> 862, 195731084 -> 1358, 376440808 -> 333, 582419171 -> 786, 1874976279 -> 1358
    //   600: if_icmpge -> 142
    //   603: goto -> 1354
    //   606: iand
    //   607: goto -> 51
    //   610: dup
    //   611: dup2_x2
    //   612: pop2
    //   613: dup2_x2
    //   614: dup2_x1
    //   615: pop2
    //   616: invokevirtual setCharAt : (IC)V
    //   619: goto -> 693
    //   622: ldc_w 121910916
    //   625: goto -> 510
    //   628: ldc_w 1936284621
    //   631: goto -> 1257
    //   634: swap
    //   635: dup
    //   636: invokevirtual length : ()I
    //   639: swap
    //   640: dup_x2
    //   641: pop
    //   642: goto -> 131
    //   645: ldc_w 204624961
    //   648: goto -> 3
    //   651: dup
    //   652: ldc_w 65534
    //   655: goto -> 929
    //   658: iadd
    //   659: goto -> 974
    //   662: iadd
    //   663: goto -> 360
    //   666: ishl
    //   667: goto -> 1246
    //   670: ixor
    //   671: goto -> 1044
    //   674: bipush #89
    //   676: goto -> 679
    //   679: iadd
    //   680: goto -> 697
    //   683: i2c
    //   684: goto -> 240
    //   687: ldc_w -185177295
    //   690: goto -> 15
    //   693: pop
    //   694: goto -> 1055
    //   697: bipush #22
    //   699: goto -> 1108
    //   702: swap
    //   703: dup
    //   704: invokevirtual length : ()I
    //   707: swap
    //   708: dup_x2
    //   709: pop
    //   710: goto -> 283
    //   713: dup2
    //   714: invokevirtual charAt : (I)C
    //   717: goto -> 889
    //   720: iadd
    //   721: goto -> 758
    //   724: sipush #253
    //   727: goto -> 222
    //   730: goto -> 702
    //   733: ldc_w -1180269677
    //   736: goto -> 687
    //   739: bipush #55
    //   741: goto -> 542
    //   744: ldc_w 1175784335
    //   747: goto -> 1123
    //   750: isub
    //   751: goto -> 622
    //   754: iadd
    //   755: goto -> 488
    //   758: ldc_w 1856600632
    //   761: goto -> 764
    //   764: isub
    //   765: goto -> 1340
    //   768: iand
    //   769: goto -> 374
    //   772: iconst_5
    //   773: ishr
    //   774: goto -> 873
    //   777: bipush #7
    //   779: goto -> 1350
    //   782: ixor
    //   783: goto -> 1212
    //   786: aload_0
    //   787: aload #7
    //   789: aload #5
    //   791: aload #6
    //   793: ldc ua
    //   795: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   798: goto -> 446
    //   801: ixor
    //   802: goto -> 674
    //   805: bipush #78
    //   807: isub
    //   808: goto -> 536
    //   811: ldc_w 2028753715
    //   814: goto -> 1308
    //   817: ldc_w 446346341
    //   820: goto -> 248
    //   823: ldc_w -360313647
    //   826: imul
    //   827: goto -> 1175
    //   830: bipush #111
    //   832: goto -> 955
    //   835: pop
    //   836: goto -> 309
    //   839: dup
    //   840: ldc_w 65534
    //   843: goto -> 55
    //   846: bipush #67
    //   848: ixor
    //   849: goto -> 234
    //   852: iadd
    //   853: goto -> 1240
    //   856: ldc_w 1371931335
    //   859: goto -> 432
    //   862: aload_0
    //   863: aload #7
    //   865: aload #6
    //   867: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   870: goto -> 446
    //   873: swap
    //   874: bipush #11
    //   876: ishl
    //   877: ior
    //   878: goto -> 805
    //   881: iconst_4
    //   882: goto -> 207
    //   885: dup2
    //   886: goto -> 1131
    //   889: bipush #120
    //   891: isub
    //   892: goto -> 1224
    //   895: ldc_w 2015127620
    //   898: goto -> 226
    //   901: ldc_w 65520
    //   904: goto -> 1278
    //   907: ixor
    //   908: goto -> 634
    //   911: getstatic ua.mvn : [Ljava/lang/invoke/MethodHandle;
    //   914: iload #10
    //   916: goto -> 817
    //   919: ixor
    //   920: goto -> 169
    //   923: ldc_w -2005875750
    //   926: goto -> 823
    //   929: iand
    //   930: iconst_1
    //   931: goto -> 378
    //   934: dup
    //   935: ifnonnull -> 446
    //   938: goto -> 107
    //   941: ixor
    //   942: goto -> 1024
    //   945: bipush #21
    //   947: iadd
    //   948: goto -> 1320
    //   951: isub
    //   952: goto -> 456
    //   955: iadd
    //   956: goto -> 1137
    //   959: ishl
    //   960: ior
    //   961: goto -> 839
    //   964: isub
    //   965: goto -> 739
    //   968: ldc_w 352580905
    //   971: goto -> 436
    //   974: i2c
    //   975: goto -> 610
    //   978: dup2_x2
    //   979: pop2
    //   980: dup2_x2
    //   981: dup2_x1
    //   982: pop2
    //   983: invokevirtual setCharAt : (IC)V
    //   986: goto -> 526
    //   989: pop2
    //   990: invokevirtual toString : ()Ljava/lang/String;
    //   993: ldc ua
    //   995: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   998: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1001: astore #6
    //   1003: aload_3
    //   1004: iconst_3
    //   1005: aaload
    //   1006: checkcast java/lang/String
    //   1009: new java/lang/StringBuilder
    //   1012: dup
    //   1013: dup2_x1
    //   1014: pop2
    //   1015: invokespecial <init> : (Ljava/lang/String;)V
    //   1018: ldc_w 521650511
    //   1021: goto -> 923
    //   1024: ldc_w 541718412
    //   1027: goto -> 258
    //   1030: aload_3
    //   1031: iconst_4
    //   1032: aaload
    //   1033: checkcast java/lang/Integer
    //   1036: invokevirtual intValue : ()I
    //   1039: istore #10
    //   1041: goto -> 911
    //   1044: bipush #102
    //   1046: goto -> 1061
    //   1049: sipush #181
    //   1052: goto -> 801
    //   1055: ldc_w 1410323618
    //   1058: goto -> 1304
    //   1061: isub
    //   1062: goto -> 482
    //   1065: dup
    //   1066: goto -> 1218
    //   1069: i2c
    //   1070: goto -> 1336
    //   1073: ishl
    //   1074: ior
    //   1075: goto -> 1069
    //   1078: ishr
    //   1079: swap
    //   1080: iconst_5
    //   1081: goto -> 666
    //   1084: ixor
    //   1085: goto -> 1261
    //   1088: ldc_w 2015127620
    //   1091: goto -> 1267
    //   1094: dup
    //   1095: goto -> 346
    //   1098: astore_0
    //   1099: new java/lang/invoke/MutableCallSite
    //   1102: dup
    //   1103: aload_0
    //   1104: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1107: areturn
    //   1108: isub
    //   1109: goto -> 724
    //   1112: ixor
    //   1113: goto -> 856
    //   1116: ishr
    //   1117: swap
    //   1118: bipush #12
    //   1120: goto -> 183
    //   1123: isub
    //   1124: goto -> 76
    //   1127: isub
    //   1128: goto -> 1049
    //   1131: if_icmpge -> 989
    //   1134: goto -> 835
    //   1137: sipush #187
    //   1140: goto -> 658
    //   1143: aload_3
    //   1144: iconst_0
    //   1145: aaload
    //   1146: checkcast java/lang/Integer
    //   1149: invokevirtual intValue : ()I
    //   1152: istore #4
    //   1154: aload_3
    //   1155: iconst_1
    //   1156: aaload
    //   1157: checkcast java/lang/String
    //   1160: new java/lang/StringBuilder
    //   1163: dup
    //   1164: dup2_x1
    //   1165: pop2
    //   1166: invokespecial <init> : (Ljava/lang/String;)V
    //   1169: ldc_w -124345031
    //   1172: goto -> 66
    //   1175: ishr
    //   1176: goto -> 777
    //   1179: dup
    //   1180: goto -> 26
    //   1183: ishl
    //   1184: goto -> 422
    //   1187: dup2_x2
    //   1188: pop2
    //   1189: dup2_x2
    //   1190: dup2_x1
    //   1191: pop2
    //   1192: invokevirtual setCharAt : (IC)V
    //   1195: goto -> 7
    //   1198: ldc_w 1856600632
    //   1201: goto -> 546
    //   1204: ior
    //   1205: goto -> 830
    //   1208: isub
    //   1209: goto -> 122
    //   1212: ldc_w 1936284621
    //   1215: goto -> 1282
    //   1218: ldc_w 63488
    //   1221: goto -> 1346
    //   1224: bipush #47
    //   1226: goto -> 964
    //   1229: dup
    //   1230: ldc_w 65532
    //   1233: goto -> 40
    //   1236: iand
    //   1237: goto -> 1300
    //   1240: ldc_w 1394661011
    //   1243: goto -> 370
    //   1246: ior
    //   1247: goto -> 683
    //   1250: swap
    //   1251: bipush #6
    //   1253: ishl
    //   1254: goto -> 85
    //   1257: ixor
    //   1258: goto -> 895
    //   1261: ldc_w 1371931335
    //   1264: goto -> 720
    //   1267: iadd
    //   1268: goto -> 744
    //   1271: ishr
    //   1272: swap
    //   1273: bipush #13
    //   1275: goto -> 192
    //   1278: iand
    //   1279: goto -> 881
    //   1282: ixor
    //   1283: goto -> 1088
    //   1286: swap
    //   1287: dup
    //   1288: invokevirtual length : ()I
    //   1291: swap
    //   1292: dup_x2
    //   1293: pop
    //   1294: goto -> 885
    //   1297: goto -> 634
    //   1300: iconst_3
    //   1301: goto -> 1271
    //   1304: dup
    //   1305: goto -> 173
    //   1308: ldc_w -1861443824
    //   1311: swap
    //   1312: iand
    //   1313: goto -> 1327
    //   1316: ixor
    //   1317: goto -> 409
    //   1320: dup
    //   1321: ldc_w 65520
    //   1324: goto -> 111
    //   1327: iconst_1
    //   1328: ior
    //   1329: goto -> 302
    //   1332: iadd
    //   1333: goto -> 730
    //   1336: dup
    //   1337: goto -> 1187
    //   1340: ldc_w 287922976
    //   1343: goto -> 32
    //   1346: iand
    //   1347: goto -> 126
    //   1350: ixor
    //   1351: goto -> 702
    //   1354: pop
    //   1355: goto -> 196
    //   1358: aload_0
    //   1359: aload #7
    //   1361: aload #5
    //   1363: aload #6
    //   1365: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1368: goto -> 446
    //   1371: ldc_w -1151992006
    //   1374: ixor
    //   1375: goto -> 1286
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 331
    //   3: ishr
    //   4: swap
    //   5: bipush #15
    //   7: goto -> 271
    //   10: sipush #186
    //   13: goto -> 1124
    //   16: nop
    //   17: nop
    //   18: nop
    //   19: nop
    //   20: nop
    //   21: athrow
    //   22: iload #11
    //   24: ifeq -> 517
    //   27: goto -> 1432
    //   30: iadd
    //   31: goto -> 496
    //   34: ishl
    //   35: goto -> 657
    //   38: dup
    //   39: goto -> 1405
    //   42: ior
    //   43: goto -> 1251
    //   46: ldc_w 184618953
    //   49: goto -> 182
    //   52: goto -> 190
    //   55: dup
    //   56: goto -> 942
    //   59: ldc_w -1584221299
    //   62: goto -> 612
    //   65: bipush #15
    //   67: goto -> 696
    //   70: iadd
    //   71: goto -> 1057
    //   74: iadd
    //   75: goto -> 1350
    //   78: ior
    //   79: goto -> 1060
    //   82: swap
    //   83: iconst_4
    //   84: ishl
    //   85: goto -> 78
    //   88: dup2_x2
    //   89: pop2
    //   90: dup2_x2
    //   91: dup2_x1
    //   92: pop2
    //   93: invokevirtual setCharAt : (IC)V
    //   96: goto -> 1158
    //   99: ldc_w 557994305
    //   102: goto -> 105
    //   105: ixor
    //   106: goto -> 1335
    //   109: ldc_w 184618953
    //   112: goto -> 928
    //   115: isub
    //   116: goto -> 201
    //   119: dup
    //   120: goto -> 131
    //   123: dup
    //   124: goto -> 404
    //   127: iadd
    //   128: goto -> 344
    //   131: ldc_w 65504
    //   134: goto -> 731
    //   137: ldc_w 2126337399
    //   140: goto -> 908
    //   143: ldc_w 61440
    //   146: goto -> 836
    //   149: ishr
    //   150: swap
    //   151: iconst_4
    //   152: goto -> 34
    //   155: ldc_w 386755346
    //   158: goto -> 535
    //   161: ixor
    //   162: goto -> 338
    //   165: dup
    //   166: ldc_w 65534
    //   169: goto -> 555
    //   172: ior
    //   173: goto -> 1281
    //   176: if_icmpge -> 276
    //   179: goto -> 840
    //   182: isub
    //   183: goto -> 1089
    //   186: iconst_5
    //   187: goto -> 976
    //   190: swap
    //   191: dup
    //   192: invokevirtual length : ()I
    //   195: swap
    //   196: dup_x2
    //   197: pop
    //   198: goto -> 1277
    //   201: ldc_w 1916156679
    //   204: goto -> 1301
    //   207: ishl
    //   208: goto -> 744
    //   211: ishr
    //   212: swap
    //   213: bipush #11
    //   215: goto -> 1084
    //   218: bipush #117
    //   220: iadd
    //   221: goto -> 368
    //   224: dup2
    //   225: goto -> 248
    //   228: ior
    //   229: goto -> 1065
    //   232: ldc_w 4868058
    //   235: goto -> 649
    //   238: ishr
    //   239: swap
    //   240: iconst_0
    //   241: goto -> 1172
    //   244: iadd
    //   245: goto -> 392
    //   248: if_icmpge -> 868
    //   251: goto -> 995
    //   254: iconst_0
    //   255: istore #11
    //   257: aload_3
    //   258: iconst_4
    //   259: aaload
    //   260: checkcast java/lang/Integer
    //   263: invokevirtual intValue : ()I
    //   266: istore #10
    //   268: goto -> 1034
    //   271: ishl
    //   272: ior
    //   273: goto -> 1147
    //   276: pop2
    //   277: invokevirtual toString : ()Ljava/lang/String;
    //   280: ldc ua
    //   282: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   285: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   288: invokevirtual returnType : ()Ljava/lang/Class;
    //   291: astore #7
    //   293: aload_0
    //   294: aload #6
    //   296: aload #5
    //   298: aload #7
    //   300: iload #4
    //   302: goto -> 1305
    //   305: isub
    //   306: goto -> 46
    //   309: iconst_3
    //   310: ishr
    //   311: goto -> 955
    //   314: iadd
    //   315: goto -> 1369
    //   318: sipush #172
    //   321: isub
    //   322: goto -> 971
    //   325: if_icmpge -> 766
    //   328: goto -> 560
    //   331: goto -> 254
    //   334: iadd
    //   335: goto -> 506
    //   338: ldc_w 1655336219
    //   341: goto -> 1346
    //   344: bipush #17
    //   346: goto -> 816
    //   349: ixor
    //   350: goto -> 10
    //   353: ldc_w 1066501162
    //   356: goto -> 826
    //   359: bipush #16
    //   361: goto -> 398
    //   364: iadd
    //   365: goto -> 1187
    //   368: dup
    //   369: ldc_w 61440
    //   372: goto -> 452
    //   375: ldc_w -1577058048
    //   378: goto -> 684
    //   381: iand
    //   382: iconst_3
    //   383: goto -> 677
    //   386: ldc_w 331686044
    //   389: goto -> 854
    //   392: ldc_w 2054319259
    //   395: goto -> 74
    //   398: ishr
    //   399: swap
    //   400: iconst_0
    //   401: goto -> 576
    //   404: dup2_x2
    //   405: pop2
    //   406: dup2_x2
    //   407: dup2_x1
    //   408: pop2
    //   409: invokevirtual setCharAt : (IC)V
    //   412: goto -> 692
    //   415: ldc_w 1558419042
    //   418: ixor
    //   419: goto -> 727
    //   422: isub
    //   423: goto -> 848
    //   426: ishl
    //   427: ior
    //   428: goto -> 165
    //   431: ixor
    //   432: goto -> 702
    //   435: ldc_w 1715300870
    //   438: goto -> 30
    //   441: dup2
    //   442: invokevirtual charAt : (I)C
    //   445: goto -> 218
    //   448: iand
    //   449: goto -> 359
    //   452: iand
    //   453: bipush #12
    //   455: goto -> 1363
    //   458: ixor
    //   459: goto -> 55
    //   462: ldc_w 1867260969
    //   465: goto -> 364
    //   468: ishl
    //   469: goto -> 1289
    //   472: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   475: goto -> 22
    //   478: ldc_w 386755346
    //   481: goto -> 1285
    //   484: ldc_w 65535
    //   487: goto -> 509
    //   490: ldc_w 427585663
    //   493: goto -> 1177
    //   496: ldc_w 1187493683
    //   499: goto -> 1247
    //   502: dup
    //   503: goto -> 513
    //   506: goto -> 1335
    //   509: iand
    //   510: goto -> 762
    //   513: iconst_0
    //   514: goto -> 448
    //   517: dup
    //   518: getstatic ua.mvn : [Ljava/lang/invoke/MethodHandle;
    //   521: swap
    //   522: iload #10
    //   524: goto -> 1162
    //   527: iadd
    //   528: goto -> 386
    //   531: ixor
    //   532: goto -> 1267
    //   535: isub
    //   536: goto -> 435
    //   539: ldc_w 1940145554
    //   542: goto -> 1297
    //   545: ldc_w -236725823
    //   548: goto -> 1239
    //   551: pop
    //   552: goto -> 59
    //   555: iand
    //   556: iconst_1
    //   557: goto -> 3
    //   560: pop
    //   561: goto -> 630
    //   564: ixor
    //   565: goto -> 334
    //   568: ishl
    //   569: goto -> 1263
    //   572: ixor
    //   573: goto -> 820
    //   576: ishl
    //   577: goto -> 1416
    //   580: aload_3
    //   581: iconst_0
    //   582: aaload
    //   583: checkcast java/lang/Integer
    //   586: invokevirtual intValue : ()I
    //   589: istore #4
    //   591: aload_3
    //   592: iconst_1
    //   593: aaload
    //   594: checkcast java/lang/String
    //   597: new java/lang/StringBuilder
    //   600: dup
    //   601: dup2_x1
    //   602: pop2
    //   603: invokespecial <init> : (Ljava/lang/String;)V
    //   606: ldc_w 559306095
    //   609: goto -> 545
    //   612: ldc_w -42916370
    //   615: ixor
    //   616: goto -> 415
    //   619: swap
    //   620: dup
    //   621: invokevirtual length : ()I
    //   624: swap
    //   625: dup_x2
    //   626: pop
    //   627: goto -> 224
    //   630: dup2
    //   631: invokevirtual charAt : (I)C
    //   634: goto -> 38
    //   637: ishl
    //   638: goto -> 172
    //   641: ixor
    //   642: goto -> 966
    //   645: i2c
    //   646: goto -> 1259
    //   649: isub
    //   650: goto -> 1101
    //   653: ixor
    //   654: goto -> 502
    //   657: ior
    //   658: goto -> 756
    //   661: bipush #12
    //   663: ishr
    //   664: goto -> 82
    //   667: astore_0
    //   668: new java/lang/invoke/MutableCallSite
    //   671: dup
    //   672: aload_0
    //   673: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   676: areturn
    //   677: ishr
    //   678: swap
    //   679: bipush #13
    //   681: goto -> 426
    //   684: iand
    //   685: goto -> 190
    //   688: iand
    //   689: goto -> 1029
    //   692: pop
    //   693: goto -> 137
    //   696: ishr
    //   697: swap
    //   698: iconst_1
    //   699: goto -> 637
    //   702: sipush #242
    //   705: goto -> 314
    //   708: pop
    //   709: goto -> 1328
    //   712: ior
    //   713: goto -> 375
    //   716: bipush #12
    //   718: goto -> 149
    //   721: iand
    //   722: bipush #16
    //   724: goto -> 238
    //   727: iadd
    //   728: goto -> 52
    //   731: iand
    //   732: goto -> 186
    //   735: bipush #7
    //   737: goto -> 127
    //   740: dup
    //   741: goto -> 1356
    //   744: ldc_w 1466957825
    //   747: goto -> 1168
    //   750: ldc_w 1512019288
    //   753: goto -> 1080
    //   756: sipush #192
    //   759: goto -> 641
    //   762: iconst_0
    //   763: goto -> 988
    //   766: pop2
    //   767: invokevirtual toString : ()Ljava/lang/String;
    //   770: astore #5
    //   772: aload_3
    //   773: iconst_2
    //   774: aaload
    //   775: checkcast java/lang/String
    //   778: new java/lang/StringBuilder
    //   781: dup
    //   782: dup2_x1
    //   783: pop2
    //   784: invokespecial <init> : (Ljava/lang/String;)V
    //   787: ldc_w 1938110251
    //   790: goto -> 1181
    //   793: i2c
    //   794: goto -> 1393
    //   797: dup2
    //   798: invokevirtual charAt : (I)C
    //   801: goto -> 740
    //   804: ldc_w 1187493683
    //   807: goto -> 1273
    //   810: bipush #124
    //   812: ixor
    //   813: goto -> 793
    //   816: isub
    //   817: goto -> 119
    //   820: ldc_w 1655336219
    //   823: goto -> 305
    //   826: iadd
    //   827: goto -> 490
    //   830: sipush #236
    //   833: goto -> 349
    //   836: iand
    //   837: goto -> 716
    //   840: pop
    //   841: goto -> 441
    //   844: ishr
    //   845: goto -> 1003
    //   848: ldc_w 742541506
    //   851: goto -> 864
    //   854: isub
    //   855: goto -> 462
    //   858: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   861: goto -> 22
    //   864: isub
    //   865: goto -> 232
    //   868: pop2
    //   869: invokevirtual toString : ()Ljava/lang/String;
    //   872: iconst_0
    //   873: ldc ua
    //   875: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   878: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   881: astore #6
    //   883: aload_3
    //   884: iconst_3
    //   885: aaload
    //   886: checkcast java/lang/String
    //   889: new java/lang/StringBuilder
    //   892: dup
    //   893: dup2_x1
    //   894: pop2
    //   895: invokespecial <init> : (Ljava/lang/String;)V
    //   898: ldc_w 208263695
    //   901: goto -> 1375
    //   904: aaload
    //   905: goto -> 948
    //   908: ldc_w -723888204
    //   911: goto -> 207
    //   914: isub
    //   915: goto -> 904
    //   918: ldc_w 1258366979
    //   921: goto -> 1070
    //   924: isub
    //   925: goto -> 478
    //   928: isub
    //   929: goto -> 750
    //   932: ishl
    //   933: goto -> 228
    //   936: ldc_w 1203582914
    //   939: goto -> 527
    //   942: ldc_w 65024
    //   945: goto -> 688
    //   948: dup
    //   949: ifnonnull -> 22
    //   952: goto -> 708
    //   955: swap
    //   956: bipush #13
    //   958: ishl
    //   959: goto -> 1412
    //   962: ixor
    //   963: goto -> 619
    //   966: bipush #26
    //   968: goto -> 431
    //   971: iconst_5
    //   972: iadd
    //   973: goto -> 810
    //   976: ishr
    //   977: swap
    //   978: bipush #11
    //   980: goto -> 932
    //   983: bipush #60
    //   985: goto -> 531
    //   988: ishr
    //   989: swap
    //   990: bipush #16
    //   992: goto -> 568
    //   995: pop
    //   996: goto -> 797
    //   999: iand
    //   1000: goto -> 65
    //   1003: ldc_w 3785371
    //   1006: goto -> 962
    //   1009: ldc_w 1527244485
    //   1012: goto -> 539
    //   1015: dup
    //   1016: goto -> 1134
    //   1019: ldc_w 1210442008
    //   1022: goto -> 161
    //   1025: i2c
    //   1026: goto -> 123
    //   1029: bipush #9
    //   1031: goto -> 1111
    //   1034: getstatic ua.mvn : [Ljava/lang/invoke/MethodHandle;
    //   1037: iload #10
    //   1039: goto -> 353
    //   1042: new java/lang/UnsupportedOperationException
    //   1045: dup
    //   1046: ldc_w 'Unsupported handle type!'
    //   1049: invokespecial <init> : (Ljava/lang/String;)V
    //   1052: athrow
    //   1053: dup
    //   1054: goto -> 143
    //   1057: goto -> 619
    //   1060: bipush #45
    //   1062: goto -> 653
    //   1065: bipush #32
    //   1067: goto -> 1107
    //   1070: isub
    //   1071: goto -> 1228
    //   1074: ldc_w 427585663
    //   1077: goto -> 924
    //   1080: iadd
    //   1081: goto -> 1233
    //   1084: ishl
    //   1085: ior
    //   1086: goto -> 1140
    //   1089: ldc_w 1512019288
    //   1092: goto -> 1331
    //   1095: sipush #5824
    //   1098: goto -> 564
    //   1101: ldc_w 16780841
    //   1104: goto -> 115
    //   1107: ixor
    //   1108: goto -> 983
    //   1111: ishr
    //   1112: swap
    //   1113: bipush #7
    //   1115: goto -> 468
    //   1118: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1121: goto -> 22
    //   1124: iadd
    //   1125: goto -> 1015
    //   1128: ldc_w 1210442008
    //   1131: goto -> 572
    //   1134: ldc_w 32768
    //   1137: goto -> 999
    //   1140: sipush #190
    //   1143: iadd
    //   1144: goto -> 1323
    //   1147: dup
    //   1148: ldc_w 65504
    //   1151: goto -> 1427
    //   1154: iadd
    //   1155: goto -> 1074
    //   1158: pop
    //   1159: goto -> 1009
    //   1162: ldc_w 1066501162
    //   1165: goto -> 1154
    //   1168: ixor
    //   1169: goto -> 70
    //   1172: ishl
    //   1173: ior
    //   1174: goto -> 318
    //   1177: isub
    //   1178: goto -> 155
    //   1181: ldc_w 1519687881
    //   1184: goto -> 844
    //   1187: lookupswitch default -> 1042, 357658523 -> 472, 1617128801 -> 1118, 1963252958 -> 858, 2043489551 -> 1311
    //   1228: swap
    //   1229: aastore
    //   1230: goto -> 1420
    //   1233: ldc_w 1258366979
    //   1236: goto -> 914
    //   1239: iand
    //   1240: goto -> 99
    //   1243: isub
    //   1244: goto -> 1025
    //   1247: isub
    //   1248: goto -> 1019
    //   1251: iconst_0
    //   1252: goto -> 712
    //   1255: iadd
    //   1256: goto -> 804
    //   1259: dup
    //   1260: goto -> 88
    //   1263: ior
    //   1264: goto -> 1053
    //   1267: sipush #219
    //   1270: goto -> 458
    //   1273: isub
    //   1274: goto -> 1128
    //   1277: dup2
    //   1278: goto -> 176
    //   1281: dup
    //   1282: goto -> 484
    //   1285: isub
    //   1286: goto -> 1317
    //   1289: ior
    //   1290: goto -> 645
    //   1293: dup2
    //   1294: goto -> 325
    //   1297: ishr
    //   1298: goto -> 1095
    //   1301: ixor
    //   1302: goto -> 936
    //   1305: ldc_w 899285762
    //   1308: goto -> 244
    //   1311: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1314: goto -> 22
    //   1317: ldc_w 1715300870
    //   1320: goto -> 1255
    //   1323: dup
    //   1324: iconst_0
    //   1325: goto -> 721
    //   1328: goto -> 580
    //   1331: iadd
    //   1332: goto -> 918
    //   1335: swap
    //   1336: dup
    //   1337: invokevirtual length : ()I
    //   1340: swap
    //   1341: dup_x2
    //   1342: pop
    //   1343: goto -> 1293
    //   1346: isub
    //   1347: goto -> 109
    //   1350: ldc_w 1045257920
    //   1353: goto -> 422
    //   1356: ldc_w 65528
    //   1359: iand
    //   1360: goto -> 309
    //   1363: ishr
    //   1364: swap
    //   1365: iconst_4
    //   1366: goto -> 1388
    //   1369: sipush #183
    //   1372: goto -> 1243
    //   1375: ldc_w 1566208057
    //   1378: goto -> 42
    //   1381: dup
    //   1382: ldc_w 65528
    //   1385: goto -> 381
    //   1388: ishl
    //   1389: ior
    //   1390: goto -> 1381
    //   1393: dup
    //   1394: dup2_x2
    //   1395: pop2
    //   1396: dup2_x2
    //   1397: dup2_x1
    //   1398: pop2
    //   1399: invokevirtual setCharAt : (IC)V
    //   1402: goto -> 551
    //   1405: ldc_w 61440
    //   1408: iand
    //   1409: goto -> 661
    //   1412: ior
    //   1413: goto -> 830
    //   1416: ior
    //   1417: goto -> 735
    //   1420: aload_2
    //   1421: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1424: goto -> 667
    //   1427: iand
    //   1428: iconst_5
    //   1429: goto -> 211
    //   1432: goto -> 1420
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar\\ua.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */