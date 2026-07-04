import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import java.util.Set;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2248;

public class ka extends qup {
  public lo zsq;
  
  public List hen;
  
  public int egl = 11;
  
  public int zhe = 6;
  
  public Set uao;
  
  public int nxa = 40;
  
  public int dzx = 8;
  
  public wc af;
  
  public List kdr;
  
  public int yyo;
  
  public int czyr;
  
  public int ywf;
  
  public static final MethodHandle[] yik = new MethodHandle[(0x628DFDE3 | 0x254AD37D & 0x5CFA0E92 | 0x124) & 0x8020013C];
  
  public ka(unz paramunz, lo paramlo) {
    // Byte code:
    //   0: goto -> 76
    //   3: swap
    //   4: ldc -1023925584
    //   6: ldc 684975565
    //   8: iushr
    //   9: bipush #8
    //   11: ior
    //   12: ldc 699983917
    //   14: iand
    //   15: dup2
    //   16: if_icmpge -> 237
    //   19: pop
    //   20: dup2
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   26: sipush #185
    //   29: ixor
    //   30: sipush #129
    //   33: iadd
    //   34: sipush #150
    //   37: isub
    //   38: sipush #144
    //   41: isub
    //   42: sipush #219
    //   45: isub
    //   46: i2c
    //   47: dup
    //   48: dup2_x2
    //   49: pop2
    //   50: dup2_x2
    //   51: dup2_x1
    //   52: pop2
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   58: pop
    //   59: ldc -1374445280
    //   61: dup
    //   62: ldc 1649948160
    //   64: ior
    //   65: ior
    //   66: iconst_1
    //   67: ior
    //   68: ldc 27279383
    //   70: iand
    //   71: iadd
    //   72: swap
    //   73: goto -> 3
    //   76: goto -> 336
    //   79: pop2
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   85: invokespecial <init> : (Ljava/lang/String;)V
    //   88: aload_0
    //   89: bipush #11
    //   91: putfield egl : I
    //   94: aload_0
    //   95: bipush #6
    //   97: putfield zhe : I
    //   100: aload_0
    //   101: bipush #40
    //   103: putfield nxa : I
    //   106: aload_0
    //   107: bipush #8
    //   109: putfield dzx : I
    //   112: aload_0
    //   113: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   118: checkcast wc
    //   121: putfield af : Lwc;
    //   124: aload_0
    //   125: iconst_0
    //   126: putfield yyo : I
    //   129: aload_0
    //   130: iconst_0
    //   131: putfield czyr : I
    //   134: aload_0
    //   135: iconst_0
    //   136: putfield ywf : I
    //   139: aload_0
    //   140: aload_2
    //   141: putfield zsq : Llo;
    //   144: aload_0
    //   145: aload_2
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   156: checkcast java/util/HashSet
    //   159: putfield uao : Ljava/util/Set;
    //   162: aload_0
    //   163: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   168: checkcast java/util/ArrayList
    //   171: putfield hen : Ljava/util/List;
    //   174: <illegal opcode> JNT : ()Lnet/minecraft/class_7922;
    //   179: aload_0
    //   180: <illegal opcode> accept : (Lka;)Ljava/util/function/Consumer;
    //   185: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   190: aload_0
    //   191: aload_0
    //   192: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   197: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   202: checkcast java/util/ArrayList
    //   205: putfield kdr : Ljava/util/List;
    //   208: aload_0
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   214: ldc 780088985
    //   216: ldc -1608497132
    //   218: ishl
    //   219: iconst_0
    //   220: ior
    //   221: ldc 71350760
    //   223: iand
    //   224: ldc 'ŪŜŘŋŚőėėė'
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   231: checkcast java/lang/StringBuilder
    //   234: goto -> 3
    //   237: pop2
    //   238: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   243: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   248: aload_0
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   254: aload_0
    //   255: <illegal opcode> run : (Lka;)Ljava/lang/Runnable;
    //   260: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   265: return
    //   266: swap
    //   267: ldc 1333845492
    //   269: ldc -327936800
    //   271: iushr
    //   272: ldc 1333845497
    //   274: ixor
    //   275: dup2
    //   276: if_icmpge -> 79
    //   279: pop
    //   280: dup2
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   286: sipush #192
    //   289: ixor
    //   290: bipush #21
    //   292: isub
    //   293: bipush #74
    //   295: iadd
    //   296: bipush #36
    //   298: iadd
    //   299: dup
    //   300: ldc 65528
    //   302: iand
    //   303: iconst_3
    //   304: ishr
    //   305: swap
    //   306: bipush #13
    //   308: ishl
    //   309: ior
    //   310: i2c
    //   311: dup
    //   312: dup2_x2
    //   313: pop2
    //   314: dup2_x2
    //   315: dup2_x1
    //   316: pop2
    //   317: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   322: pop
    //   323: ldc -1119339750
    //   325: ldc -646993215
    //   327: ixor
    //   328: ldc 1680314842
    //   330: ixor
    //   331: iadd
    //   332: swap
    //   333: goto -> 266
    //   336: aload_0
    //   337: aload_1
    //   338: putfield wuu : Lunz;
    //   341: aload_0
    //   342: ldc -1151867661
    //   344: ldc 1391682205
    //   346: ior
    //   347: ldc -67639553
    //   349: ixor
    //   350: ldc_w '˿ȏχȏɿ·gŷχϟɿȿϿ'
    //   353: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   358: checkcast java/lang/StringBuilder
    //   361: goto -> 266
  }
  
  public String rnw() {
    // Byte code:
    //   0: goto -> 235
    //   3: ldc_w 776174757
    //   6: ldc_w 226103936
    //   9: isub
    //   10: ldc_w -2074397608
    //   13: ixor
    //   14: istore_3
    //   15: goto -> 257
    //   18: ldc_w 184514507
    //   21: ldc_w -1841080630
    //   24: imul
    //   25: ldc_w 2016882879
    //   28: ixor
    //   29: istore_3
    //   30: goto -> 257
    //   33: ldc_w 346294091
    //   36: ldc_w -1246881439
    //   39: iadd
    //   40: ldc_w 1344929347
    //   43: ior
    //   44: ldc_w 1437466219
    //   47: iand
    //   48: istore_3
    //   49: goto -> 257
    //   52: ldc_w 1992982244
    //   55: ldc_w -2031912294
    //   58: dup2
    //   59: isub
    //   60: ishr
    //   61: ixor
    //   62: ldc_w -2049268345
    //   65: ixor
    //   66: istore_3
    //   67: goto -> 502
    //   70: pop2
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   81: iload_2
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   87: ldc_w -1023571414
    //   90: ldc_w -1459857386
    //   93: isub
    //   94: ldc_w 436285972
    //   97: ixor
    //   98: ldc_w '?翱뿳忰뿳翳忱뿳忳㿨'
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   106: checkcast java/lang/StringBuilder
    //   109: goto -> 3
    //   112: pop2
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   118: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   123: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   128: areturn
    //   129: aload_0
    //   130: <illegal opcode> JNT : (Ljava/lang/Object;)Llo;
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   145: aload_0
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   156: istore_2
    //   157: astore_1
    //   158: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   163: checkcast java/lang/StringBuilder
    //   166: ldc_w -1762775019
    //   169: ldc_w -1611119336
    //   172: isub
    //   173: ldc_w -151655683
    //   176: ixor
    //   177: ldc_w 'ʇ̗Ϗ̗̇ΏįȿϏΧ̇χ·ɿį'
    //   180: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   185: checkcast java/lang/StringBuilder
    //   188: goto -> 18
    //   191: pop2
    //   192: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   197: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   202: aload_1
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   208: ldc_w 1943244456
    //   211: ldc_w 600745994
    //   214: iadd
    //   215: iconst_0
    //   216: ior
    //   217: ldc_w 134481996
    //   220: iand
    //   221: ldc_w 'æè'
    //   224: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   229: checkcast java/lang/StringBuilder
    //   232: goto -> 33
    //   235: ldc_w 891160840
    //   238: istore_3
    //   239: goto -> 129
    //   242: ldc_w -15592157
    //   245: ldc_w -1551698152
    //   248: ixor
    //   249: ldc_w -1547482286
    //   252: ixor
    //   253: istore_3
    //   254: goto -> 502
    //   257: iload_3
    //   258: ldc_w 1219526340
    //   261: isub
    //   262: ldc_w 1409487290
    //   265: iadd
    //   266: ldc_w 61290126
    //   269: isub
    //   270: ldc_w 1265390095
    //   273: ixor
    //   274: ldc_w 804553193
    //   277: iadd
    //   278: ldc_w 1995311014
    //   281: iadd
    //   282: lookupswitch default -> 575, -1909165447 -> 316, -1013214613 -> 575, 1256603781 -> 408
    //   316: swap
    //   317: ldc_w -1050374975
    //   320: ldc_w -1008958352
    //   323: dup
    //   324: ishr
    //   325: iadd
    //   326: ldc_w -1050390377
    //   329: ixor
    //   330: dup2
    //   331: if_icmpge -> 242
    //   334: pop
    //   335: dup2
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   341: dup
    //   342: ldc_w 49152
    //   345: iand
    //   346: bipush #14
    //   348: ishr
    //   349: swap
    //   350: iconst_2
    //   351: ishl
    //   352: ior
    //   353: dup
    //   354: ldc_w 32768
    //   357: iand
    //   358: bipush #15
    //   360: ishr
    //   361: swap
    //   362: iconst_1
    //   363: ishl
    //   364: ior
    //   365: sipush #141
    //   368: ixor
    //   369: sipush #156
    //   372: ixor
    //   373: sipush #217
    //   376: iadd
    //   377: i2c
    //   378: dup
    //   379: dup2_x2
    //   380: pop2
    //   381: dup2_x2
    //   382: dup2_x1
    //   383: pop2
    //   384: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   389: pop
    //   390: ldc_w -2141958377
    //   393: ldc_w 286918705
    //   396: ior
    //   397: iconst_0
    //   398: ior
    //   399: ldc_w 100769865
    //   402: iand
    //   403: iadd
    //   404: swap
    //   405: goto -> 3
    //   408: swap
    //   409: ldc_w 1064390583
    //   412: ldc_w -2027838307
    //   415: iand
    //   416: bipush #14
    //   418: ior
    //   419: ldc_w -1601812433
    //   422: iand
    //   423: dup2
    //   424: if_icmpge -> 560
    //   427: pop
    //   428: dup2
    //   429: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   434: bipush #96
    //   436: ixor
    //   437: bipush #79
    //   439: isub
    //   440: dup
    //   441: iconst_0
    //   442: iand
    //   443: bipush #16
    //   445: ishr
    //   446: swap
    //   447: iconst_0
    //   448: ishl
    //   449: ior
    //   450: dup
    //   451: ldc_w 57344
    //   454: iand
    //   455: bipush #13
    //   457: ishr
    //   458: swap
    //   459: iconst_3
    //   460: ishl
    //   461: ior
    //   462: dup
    //   463: ldc_w 65472
    //   466: iand
    //   467: bipush #6
    //   469: ishr
    //   470: swap
    //   471: bipush #10
    //   473: ishl
    //   474: ior
    //   475: i2c
    //   476: dup
    //   477: dup2_x2
    //   478: pop2
    //   479: dup2_x2
    //   480: dup2_x1
    //   481: pop2
    //   482: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   487: pop
    //   488: ldc_w 1505747952
    //   491: dup
    //   492: iand
    //   493: ldc_w 1505747953
    //   496: ixor
    //   497: iadd
    //   498: swap
    //   499: goto -> 18
    //   502: iload_3
    //   503: ldc_w 1932185650
    //   506: ixor
    //   507: ldc_w 357652855
    //   510: isub
    //   511: ldc_w 1896889501
    //   514: ixor
    //   515: ldc_w 868279032
    //   518: ixor
    //   519: ldc_w 741076385
    //   522: isub
    //   523: ldc_w 960743802
    //   526: isub
    //   527: lookupswitch default -> 70, -1317614719 -> 191, -1024799390 -> 70, -796325274 -> 112
    //   560: ldc_w -810373927
    //   563: ldc_w -1763782505
    //   566: isub
    //   567: ldc_w 578730496
    //   570: ixor
    //   571: istore_3
    //   572: goto -> 502
    //   575: swap
    //   576: ldc_w 63400864
    //   579: ldc_w -899372632
    //   582: dup_x1
    //   583: ixor
    //   584: iand
    //   585: ldc_w -937394166
    //   588: ixor
    //   589: dup2
    //   590: if_icmpge -> 52
    //   593: pop
    //   594: dup2
    //   595: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   600: sipush #175
    //   603: iadd
    //   604: bipush #17
    //   606: isub
    //   607: sipush #176
    //   610: isub
    //   611: sipush #220
    //   614: ixor
    //   615: dup
    //   616: ldc_w 49152
    //   619: iand
    //   620: bipush #14
    //   622: ishr
    //   623: swap
    //   624: iconst_2
    //   625: ishl
    //   626: ior
    //   627: i2c
    //   628: dup
    //   629: dup2_x2
    //   630: pop2
    //   631: dup2_x2
    //   632: dup2_x1
    //   633: pop2
    //   634: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   639: pop
    //   640: ldc_w 1829291926
    //   643: ldc_w -661491018
    //   646: ishl
    //   647: ldc_w -444596223
    //   650: ixor
    //   651: iadd
    //   652: swap
    //   653: goto -> 33
  }
  
  public int rvj() {
    return 580;
  }
  
  public int hc() {
    return 460;
  }
  
  public void pn(mv parammv, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, float paramFloat) {
    // Byte code:
    //   0: goto -> 1721
    //   3: iload #48
    //   5: ldc_w 2057017780
    //   8: iadd
    //   9: ldc_w 645050093
    //   12: iadd
    //   13: ldc_w 519861396
    //   16: ixor
    //   17: ldc_w 908638984
    //   20: iadd
    //   21: ldc_w 1478542404
    //   24: ixor
    //   25: ldc_w 129272993
    //   28: isub
    //   29: lookupswitch default -> 1263, -1870616466 -> 1263, 1047277986 -> 1729, 1108014885 -> 206
    //   64: aload #31
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   71: bipush #66
    //   73: <illegal opcode> JNT : (II)I
    //   78: istore #36
    //   80: iload #32
    //   82: bipush #11
    //   84: imul
    //   85: istore #37
    //   87: iload #37
    //   89: iload #36
    //   91: iadd
    //   92: aload #31
    //   94: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   99: <illegal opcode> JNT : (II)I
    //   104: istore #38
    //   106: iload #37
    //   108: istore #39
    //   110: goto -> 502
    //   113: swap
    //   114: ldc_w -976762755
    //   117: ldc_w 111281506
    //   120: dup_x1
    //   121: isub
    //   122: iadd
    //   123: ldc_w -976762759
    //   126: ixor
    //   127: dup2
    //   128: if_icmpge -> 2909
    //   131: pop
    //   132: dup2
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   138: sipush #193
    //   141: iadd
    //   142: dup
    //   143: ldc_w 65535
    //   146: iand
    //   147: iconst_0
    //   148: ishr
    //   149: swap
    //   150: bipush #16
    //   152: ishl
    //   153: ior
    //   154: iconst_2
    //   155: isub
    //   156: bipush #53
    //   158: isub
    //   159: dup
    //   160: ldc_w 65534
    //   163: iand
    //   164: iconst_1
    //   165: ishr
    //   166: swap
    //   167: bipush #15
    //   169: ishl
    //   170: ior
    //   171: i2c
    //   172: dup
    //   173: dup2_x2
    //   174: pop2
    //   175: dup2_x2
    //   176: dup2_x1
    //   177: pop2
    //   178: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   183: pop
    //   184: ldc_w -526499519
    //   187: ldc_w -474436941
    //   190: ldc_w -1531792000
    //   193: iadd
    //   194: isub
    //   195: iconst_1
    //   196: ior
    //   197: ldc_w 101453553
    //   200: iand
    //   201: iadd
    //   202: swap
    //   203: goto -> 631
    //   206: pop2
    //   207: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   212: <illegal opcode> JNT : ()Lpw;
    //   217: iload #43
    //   219: iload #39
    //   221: iload #40
    //   223: iload #41
    //   225: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   230: aload_0
    //   231: aload_1
    //   232: ldc_w 1241998726
    //   235: dup
    //   236: ldc_w -56082639
    //   239: ishr
    //   240: imul
    //   241: iconst_0
    //   242: ior
    //   243: ldc_w 3489800
    //   246: iand
    //   247: ldc_w '蝘?쭘썘䅘荘??'
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   255: checkcast java/lang/StringBuilder
    //   258: goto -> 953
    //   261: iload #48
    //   263: ldc_w 683754636
    //   266: isub
    //   267: ldc_w 1142565216
    //   270: isub
    //   271: ldc_w 1028953147
    //   274: iadd
    //   275: ldc_w 2102924882
    //   278: isub
    //   279: ldc_w 819428555
    //   282: iadd
    //   283: ldc_w 1217038305
    //   286: isub
    //   287: lookupswitch default -> 2633, -41124905 -> 64, 1179152550 -> 2595, 1865830737 -> 2633
    //   320: swap
    //   321: ldc_w -107386306
    //   324: ldc_w 671137310
    //   327: ldc_w -1244236034
    //   330: ishl
    //   331: iadd
    //   332: ldc_w 2040097336
    //   335: ixor
    //   336: dup2
    //   337: if_icmpge -> 2471
    //   340: pop
    //   341: dup2
    //   342: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   347: sipush #153
    //   350: iadd
    //   351: sipush #248
    //   354: isub
    //   355: dup
    //   356: ldc_w 65534
    //   359: iand
    //   360: iconst_1
    //   361: ishr
    //   362: swap
    //   363: bipush #15
    //   365: ishl
    //   366: ior
    //   367: bipush #14
    //   369: isub
    //   370: dup
    //   371: ldc_w 65532
    //   374: iand
    //   375: iconst_2
    //   376: ishr
    //   377: swap
    //   378: bipush #14
    //   380: ishl
    //   381: ior
    //   382: i2c
    //   383: dup
    //   384: dup2_x2
    //   385: pop2
    //   386: dup2_x2
    //   387: dup2_x1
    //   388: pop2
    //   389: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   394: pop
    //   395: ldc_w -1086861631
    //   398: ldc_w 231453694
    //   401: ishl
    //   402: iconst_1
    //   403: ior
    //   404: ldc_w -1468039997
    //   407: iand
    //   408: iadd
    //   409: swap
    //   410: goto -> 828
    //   413: swap
    //   414: ldc_w 1852341482
    //   417: ldc_w -992392577
    //   420: imul
    //   421: ldc_w 72064028
    //   424: ixor
    //   425: dup2
    //   426: if_icmpge -> 2428
    //   429: pop
    //   430: dup2
    //   431: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   436: bipush #40
    //   438: ixor
    //   439: bipush #31
    //   441: isub
    //   442: dup
    //   443: ldc_w 63488
    //   446: iand
    //   447: bipush #11
    //   449: ishr
    //   450: swap
    //   451: iconst_5
    //   452: ishl
    //   453: ior
    //   454: dup
    //   455: ldc_w 65472
    //   458: iand
    //   459: bipush #6
    //   461: ishr
    //   462: swap
    //   463: bipush #10
    //   465: ishl
    //   466: ior
    //   467: sipush #245
    //   470: isub
    //   471: i2c
    //   472: dup
    //   473: dup2_x2
    //   474: pop2
    //   475: dup2_x2
    //   476: dup2_x1
    //   477: pop2
    //   478: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   483: pop
    //   484: ldc_w -1075841378
    //   487: ldc_w -1934642662
    //   490: ishl
    //   491: iconst_1
    //   492: ior
    //   493: ldc_w -2071907185
    //   496: iand
    //   497: iadd
    //   498: swap
    //   499: goto -> 413
    //   502: ldc_w 734859999
    //   505: dup
    //   506: ior
    //   507: ldc_w 297534604
    //   510: ixor
    //   511: istore #48
    //   513: goto -> 1318
    //   516: aload_0
    //   517: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   522: goto -> 704
    //   525: bipush #35
    //   527: bipush #35
    //   529: bipush #40
    //   531: sipush #255
    //   534: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   539: checkcast pw
    //   542: goto -> 2925
    //   545: aload_0
    //   546: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   551: iload #10
    //   553: iadd
    //   554: bipush #40
    //   556: isub
    //   557: istore #39
    //   559: bipush #100
    //   561: istore #40
    //   563: bipush #30
    //   565: istore #41
    //   567: aload_0
    //   568: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   573: iload #9
    //   575: iadd
    //   576: iload #40
    //   578: isub
    //   579: bipush #20
    //   581: isub
    //   582: istore #42
    //   584: iload #42
    //   586: iload #40
    //   588: isub
    //   589: bipush #10
    //   591: isub
    //   592: istore #43
    //   594: iload #43
    //   596: iload #40
    //   598: isub
    //   599: bipush #10
    //   601: isub
    //   602: istore #44
    //   604: aload_0
    //   605: aload_1
    //   606: ldc_w 709991093
    //   609: dup
    //   610: ior
    //   611: iconst_0
    //   612: ior
    //   613: ldc_w -1803550456
    //   616: iand
    //   617: ldc_w '8b@'
    //   620: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   625: checkcast java/lang/StringBuilder
    //   628: goto -> 631
    //   631: ldc_w 1887169702
    //   634: ldc_w -185534028
    //   637: ldc_w 42638509
    //   640: iand
    //   641: ishr
    //   642: ldc_w -1863976609
    //   645: ixor
    //   646: istore #48
    //   648: goto -> 2241
    //   651: iload #48
    //   653: ldc_w 1455679375
    //   656: ixor
    //   657: ldc_w 935374485
    //   660: ixor
    //   661: ldc_w 928953782
    //   664: ixor
    //   665: ldc_w 840427602
    //   668: isub
    //   669: ldc_w 430871596
    //   672: isub
    //   673: ldc_w 1853211497
    //   676: isub
    //   677: lookupswitch default -> 3305, 503991338 -> 3305, 1107208474 -> 3076
    //   704: istore #32
    //   706: aload #31
    //   708: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   713: i2d
    //   714: ldc2_w 11.0
    //   717: ddiv
    //   718: <illegal opcode> JNT : (D)D
    //   723: d2i
    //   724: istore #33
    //   726: bipush #48
    //   728: istore #34
    //   730: iconst_0
    //   731: iload #33
    //   733: bipush #6
    //   735: isub
    //   736: <illegal opcode> JNT : (II)I
    //   741: istore #35
    //   743: aload_0
    //   744: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   749: ifne -> 1475
    //   752: aload_0
    //   753: aload_0
    //   754: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   759: iload #35
    //   761: <illegal opcode> JNT : (II)I
    //   766: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   771: aload_0
    //   772: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   777: istore #32
    //   779: goto -> 973
    //   782: aload #31
    //   784: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   789: ifeq -> 545
    //   792: aload_0
    //   793: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   798: ifne -> 2016
    //   801: ldc_w -97055638
    //   804: ldc_w -1287941789
    //   807: ior
    //   808: iconst_0
    //   809: ior
    //   810: ldc_w 79692436
    //   813: iand
    //   814: ldc_w 'ᴀ㸀㄀㬀㸀㈀㨀䈀㔀㸀䐀㴀㌀'
    //   817: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   822: checkcast java/lang/StringBuilder
    //   825: goto -> 2192
    //   828: ldc_w 1216762053
    //   831: ldc_w 2091302617
    //   834: dup_x1
    //   835: iand
    //   836: ishl
    //   837: ldc_w 1152647240
    //   840: ior
    //   841: ldc_w 1157539678
    //   844: iand
    //   845: istore #48
    //   847: goto -> 2241
    //   850: istore #28
    //   852: iload #9
    //   854: bipush #40
    //   856: isub
    //   857: istore #29
    //   859: iload #10
    //   861: iload #28
    //   863: aload_0
    //   864: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   869: isub
    //   870: isub
    //   871: bipush #75
    //   873: isub
    //   874: istore #30
    //   876: aload_1
    //   877: bipush #25
    //   879: bipush #25
    //   881: bipush #30
    //   883: sipush #255
    //   886: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   891: checkcast pw
    //   894: iload #27
    //   896: i2d
    //   897: iload #28
    //   899: i2d
    //   900: iload #27
    //   902: iload #29
    //   904: iadd
    //   905: i2d
    //   906: iload #28
    //   908: iload #30
    //   910: iadd
    //   911: i2d
    //   912: ldc2_w 5.0
    //   915: ldc2_w 5.0
    //   918: ldc2_w 5.0
    //   921: ldc2_w 5.0
    //   924: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   929: aload_0
    //   930: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   935: ifne -> 1704
    //   938: aload_0
    //   939: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   944: goto -> 2489
    //   947: iinc #39, 1
    //   950: goto -> 502
    //   953: ldc_w -936759312
    //   956: ldc_w -1396477337
    //   959: ishl
    //   960: ldc_w 583018420
    //   963: ior
    //   964: ldc_w 987803572
    //   967: iand
    //   968: istore #48
    //   970: goto -> 2241
    //   973: ldc_w -1692821473
    //   976: ldc_w -2066409848
    //   979: dup
    //   980: ishr
    //   981: ishr
    //   982: ldc_w 268438530
    //   985: ior
    //   986: ldc_w 868765179
    //   989: iand
    //   990: istore #48
    //   992: goto -> 261
    //   995: swap
    //   996: ldc_w -1396382434
    //   999: ldc_w -77185427
    //   1002: iand
    //   1003: bipush #9
    //   1005: ior
    //   1006: ldc_w 1469743801
    //   1009: iand
    //   1010: dup2
    //   1011: if_icmpge -> 1766
    //   1014: pop
    //   1015: dup2
    //   1016: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1021: dup
    //   1022: iconst_0
    //   1023: iand
    //   1024: bipush #16
    //   1026: ishr
    //   1027: swap
    //   1028: iconst_0
    //   1029: ishl
    //   1030: ior
    //   1031: sipush #202
    //   1034: isub
    //   1035: sipush #142
    //   1038: ixor
    //   1039: dup
    //   1040: ldc_w 57344
    //   1043: iand
    //   1044: bipush #13
    //   1046: ishr
    //   1047: swap
    //   1048: iconst_3
    //   1049: ishl
    //   1050: ior
    //   1051: dup
    //   1052: ldc_w 61440
    //   1055: iand
    //   1056: bipush #12
    //   1058: ishr
    //   1059: swap
    //   1060: iconst_4
    //   1061: ishl
    //   1062: ior
    //   1063: i2c
    //   1064: dup
    //   1065: dup2_x2
    //   1066: pop2
    //   1067: dup2_x2
    //   1068: dup2_x1
    //   1069: pop2
    //   1070: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1075: pop
    //   1076: ldc_w 1542492809
    //   1079: dup
    //   1080: ldc_w 1840054093
    //   1083: imul
    //   1084: imul
    //   1085: iconst_1
    //   1086: ior
    //   1087: ldc_w 333451043
    //   1090: iand
    //   1091: iadd
    //   1092: swap
    //   1093: goto -> 953
    //   1096: aload_0
    //   1097: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1102: bipush #20
    //   1104: iadd
    //   1105: istore #27
    //   1107: aload_0
    //   1108: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1113: ifne -> 2625
    //   1116: iload #24
    //   1118: iload #26
    //   1120: iadd
    //   1121: bipush #15
    //   1123: iadd
    //   1124: goto -> 850
    //   1127: bipush #50
    //   1129: bipush #50
    //   1131: bipush #55
    //   1133: sipush #255
    //   1136: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1141: checkcast pw
    //   1144: goto -> 2120
    //   1147: iload #39
    //   1149: iload #38
    //   1151: if_icmpge -> 2036
    //   1154: iload #39
    //   1156: iload #37
    //   1158: isub
    //   1159: bipush #11
    //   1161: idiv
    //   1162: istore #40
    //   1164: iload #39
    //   1166: iload #37
    //   1168: isub
    //   1169: bipush #11
    //   1171: irem
    //   1172: istore #41
    //   1174: iload #27
    //   1176: iconst_5
    //   1177: iadd
    //   1178: iload #41
    //   1180: iload #34
    //   1182: imul
    //   1183: iadd
    //   1184: istore #42
    //   1186: iload #28
    //   1188: iconst_5
    //   1189: iadd
    //   1190: iload #40
    //   1192: iload #34
    //   1194: imul
    //   1195: iadd
    //   1196: istore #43
    //   1198: aload #31
    //   1200: iload #39
    //   1202: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1207: checkcast net/minecraft/class_2248
    //   1210: astore #44
    //   1212: aload_0
    //   1213: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   1218: aload #44
    //   1220: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1225: istore #45
    //   1227: iload #45
    //   1229: ifeq -> 525
    //   1232: bipush #100
    //   1234: iconst_1
    //   1235: <illegal opcode> JNT : (II)Lpw;
    //   1240: goto -> 2925
    //   1243: ldc_w -278335824
    //   1246: ldc_w 678162305
    //   1249: ldc_w -794730589
    //   1252: imul
    //   1253: ior
    //   1254: ldc_w -1845808726
    //   1257: ixor
    //   1258: istore #48
    //   1260: goto -> 1318
    //   1263: pop2
    //   1264: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1269: sipush #255
    //   1272: iconst_1
    //   1273: <illegal opcode> JNT : (II)Lpw;
    //   1278: iload #42
    //   1280: iload #39
    //   1282: iload #40
    //   1284: iload #41
    //   1286: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   1291: aload_0
    //   1292: aload_1
    //   1293: ldc_w -217190080
    //   1296: ldc_w -1226643110
    //   1299: ixor
    //   1300: ldc_w 1173297178
    //   1303: ixor
    //   1304: ldc_w 'ʓ΃ϫΓΣϛ'
    //   1307: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1312: checkcast java/lang/StringBuilder
    //   1315: goto -> 828
    //   1318: iload #48
    //   1320: ldc_w 1891651835
    //   1323: isub
    //   1324: ldc_w 1853842579
    //   1327: isub
    //   1328: ldc_w 733021212
    //   1331: iadd
    //   1332: ldc_w 1167788769
    //   1335: isub
    //   1336: ldc_w 1293992660
    //   1339: isub
    //   1340: ldc_w 1463769437
    //   1343: ixor
    //   1344: lookupswitch default -> 2208, -1558589839 -> 1147, -1328152346 -> 2208, 1803023937 -> 782, 1888032431 -> 2237
    //   1388: fstore #40
    //   1390: ldc_w 40.0
    //   1393: iload #39
    //   1395: i2f
    //   1396: ldc_w 6.0
    //   1399: iload #33
    //   1401: i2f
    //   1402: fdiv
    //   1403: fmul
    //   1404: <illegal opcode> JNT : (FF)F
    //   1409: fstore #41
    //   1411: iload #38
    //   1413: iload #39
    //   1415: i2f
    //   1416: fload #41
    //   1418: fsub
    //   1419: fload #40
    //   1421: fmul
    //   1422: f2i
    //   1423: iadd
    //   1424: istore #42
    //   1426: aload_1
    //   1427: sipush #255
    //   1430: iconst_1
    //   1431: <illegal opcode> JNT : (II)Lpw;
    //   1436: iload #37
    //   1438: i2d
    //   1439: iload #42
    //   1441: i2d
    //   1442: iload #37
    //   1444: iload #36
    //   1446: iadd
    //   1447: i2d
    //   1448: iload #42
    //   1450: i2f
    //   1451: fload #41
    //   1453: fadd
    //   1454: f2d
    //   1455: ldc2_w 3.0
    //   1458: ldc2_w 3.0
    //   1461: ldc2_w 3.0
    //   1464: ldc2_w 3.0
    //   1467: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   1472: goto -> 1893
    //   1475: ldc_w 834230087
    //   1478: ldc_w -1102648944
    //   1481: imul
    //   1482: ldc_w 851500367
    //   1485: ixor
    //   1486: istore #48
    //   1488: goto -> 261
    //   1491: pop2
    //   1492: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1497: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1502: iload #47
    //   1504: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   1509: ldc_w ')'
    //   1512: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1517: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1522: astore #20
    //   1524: aload_1
    //   1525: aload #20
    //   1527: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   1532: dstore #21
    //   1534: aload_1
    //   1535: aload #20
    //   1537: iload #15
    //   1539: iload #12
    //   1541: iconst_2
    //   1542: idiv
    //   1543: iadd
    //   1544: i2d
    //   1545: dload #21
    //   1547: ldc2_w 2.0
    //   1550: ddiv
    //   1551: dsub
    //   1552: iload #11
    //   1554: bipush #8
    //   1556: iadd
    //   1557: i2d
    //   1558: sipush #245
    //   1561: sipush #245
    //   1564: sipush #245
    //   1567: sipush #255
    //   1570: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1575: checkcast pw
    //   1578: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   1583: pop2
    //   1584: aload_0
    //   1585: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1590: bipush #20
    //   1592: iadd
    //   1593: istore #23
    //   1595: iload #11
    //   1597: iload #13
    //   1599: iadd
    //   1600: bipush #10
    //   1602: iadd
    //   1603: istore #24
    //   1605: iload #9
    //   1607: bipush #40
    //   1609: isub
    //   1610: istore #25
    //   1612: bipush #30
    //   1614: istore #26
    //   1616: aload_0
    //   1617: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1622: ifne -> 1096
    //   1625: aload_0
    //   1626: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   1631: aload_1
    //   1632: iload #23
    //   1634: i2d
    //   1635: iload #24
    //   1637: i2d
    //   1638: iload #25
    //   1640: i2d
    //   1641: iload #26
    //   1643: i2d
    //   1644: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDD)V
    //   1649: goto -> 1096
    //   1652: iload #48
    //   1654: ldc_w 562313970
    //   1657: ixor
    //   1658: ldc_w 735442767
    //   1661: iadd
    //   1662: ldc_w 1440052076
    //   1665: ixor
    //   1666: ldc_w 468423434
    //   1669: iadd
    //   1670: ldc_w 1380935351
    //   1673: ixor
    //   1674: ldc_w 360227185
    //   1677: isub
    //   1678: lookupswitch default -> 2737, -1998491651 -> 3208, -1244893588 -> 2737
    //   1704: aload_0
    //   1705: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   1710: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1715: checkcast java/util/ArrayList
    //   1718: goto -> 2489
    //   1721: ldc_w 437006584
    //   1724: istore #48
    //   1726: goto -> 1923
    //   1729: pop2
    //   1730: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1735: bipush #70
    //   1737: bipush #40
    //   1739: bipush #40
    //   1741: sipush #255
    //   1744: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1749: checkcast pw
    //   1752: iload #44
    //   1754: iload #39
    //   1756: iload #40
    //   1758: iload #41
    //   1760: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   1765: return
    //   1766: ldc_w -216929954
    //   1769: ldc_w -1883722249
    //   1772: iushr
    //   1773: ldc_w 1478328364
    //   1776: ixor
    //   1777: istore #48
    //   1779: goto -> 3
    //   1782: swap
    //   1783: ldc_w 556079157
    //   1786: ldc_w 1183121722
    //   1789: ishl
    //   1790: bipush #10
    //   1792: ior
    //   1793: ldc_w 687135882
    //   1796: iand
    //   1797: dup2
    //   1798: if_icmpge -> 3085
    //   1801: pop
    //   1802: dup2
    //   1803: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1808: dup
    //   1809: ldc_w 65024
    //   1812: iand
    //   1813: bipush #9
    //   1815: ishr
    //   1816: swap
    //   1817: bipush #7
    //   1819: ishl
    //   1820: ior
    //   1821: dup
    //   1822: ldc_w 57344
    //   1825: iand
    //   1826: bipush #13
    //   1828: ishr
    //   1829: swap
    //   1830: iconst_3
    //   1831: ishl
    //   1832: ior
    //   1833: dup
    //   1834: ldc_w 32768
    //   1837: iand
    //   1838: bipush #15
    //   1840: ishr
    //   1841: swap
    //   1842: iconst_1
    //   1843: ishl
    //   1844: ior
    //   1845: dup
    //   1846: ldc_w 65472
    //   1849: iand
    //   1850: bipush #6
    //   1852: ishr
    //   1853: swap
    //   1854: bipush #10
    //   1856: ishl
    //   1857: ior
    //   1858: sipush #250
    //   1861: ixor
    //   1862: i2c
    //   1863: dup
    //   1864: dup2_x2
    //   1865: pop2
    //   1866: dup2_x2
    //   1867: dup2_x1
    //   1868: pop2
    //   1869: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1874: pop
    //   1875: ldc_w -1732661652
    //   1878: ldc_w -231075336
    //   1881: iand
    //   1882: iconst_1
    //   1883: ior
    //   1884: ldc_w 8617607
    //   1887: iand
    //   1888: iadd
    //   1889: swap
    //   1890: goto -> 1782
    //   1893: ldc_w 723609532
    //   1896: dup
    //   1897: iushr
    //   1898: ldc_w -1038190862
    //   1901: ixor
    //   1902: istore #48
    //   1904: goto -> 261
    //   1907: ldc_w 1281138665
    //   1910: ldc_w 156478229
    //   1913: iand
    //   1914: ldc_w -1801119699
    //   1917: ixor
    //   1918: istore #48
    //   1920: goto -> 2052
    //   1923: aload_0
    //   1924: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1929: istore #9
    //   1931: aload_0
    //   1932: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1937: istore #10
    //   1939: iload_3
    //   1940: bipush #9
    //   1942: iadd
    //   1943: istore #11
    //   1945: sipush #150
    //   1948: istore #12
    //   1950: bipush #30
    //   1952: istore #13
    //   1954: aload_0
    //   1955: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1960: bipush #20
    //   1962: iadd
    //   1963: istore #14
    //   1965: iload #14
    //   1967: iload #12
    //   1969: iadd
    //   1970: bipush #10
    //   1972: iadd
    //   1973: istore #15
    //   1975: aload_0
    //   1976: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1981: ifne -> 1127
    //   1984: sipush #255
    //   1987: iconst_1
    //   1988: <illegal opcode> JNT : (II)Lpw;
    //   1993: goto -> 2120
    //   1996: bipush #50
    //   1998: bipush #50
    //   2000: bipush #55
    //   2002: sipush #255
    //   2005: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2010: checkcast pw
    //   2013: goto -> 2324
    //   2016: ldc_w 323710667
    //   2019: ldc_w -352475291
    //   2022: iadd
    //   2023: ldc_w 607373538
    //   2026: ior
    //   2027: ldc_w 791927018
    //   2030: iand
    //   2031: istore #48
    //   2033: goto -> 1318
    //   2036: ldc_w 807882255
    //   2039: ldc_w 26289554
    //   2042: ixor
    //   2043: ldc_w -1289402914
    //   2046: ixor
    //   2047: istore #48
    //   2049: goto -> 1318
    //   2052: iload #48
    //   2054: ldc_w 270893944
    //   2057: ixor
    //   2058: ldc_w 1955362858
    //   2061: ixor
    //   2062: ldc_w 200534601
    //   2065: iadd
    //   2066: ldc_w 799406664
    //   2069: iadd
    //   2070: ldc_w 498973998
    //   2073: iadd
    //   2074: ldc_w 2047499438
    //   2077: isub
    //   2078: lookupswitch default -> 3160, -1677193866 -> 3160, -676745841 -> 947
    //   2104: ldc_w -192412189
    //   2107: ldc_w -977545741
    //   2110: ior
    //   2111: ldc_w 766043844
    //   2114: ixor
    //   2115: istore #48
    //   2117: goto -> 2052
    //   2120: astore #16
    //   2122: aload_1
    //   2123: aload #16
    //   2125: iload #14
    //   2127: i2d
    //   2128: iload #11
    //   2130: i2d
    //   2131: iload #14
    //   2133: iload #12
    //   2135: iadd
    //   2136: i2d
    //   2137: iload #11
    //   2139: iload #13
    //   2141: iadd
    //   2142: i2d
    //   2143: ldc2_w 5.0
    //   2146: ldc2_w 5.0
    //   2149: ldc2_w 5.0
    //   2152: ldc2_w 5.0
    //   2155: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   2160: aload_1
    //   2161: ldc_w -112867183
    //   2164: ldc_w 498308448
    //   2167: ldc_w 290061777
    //   2170: ishl
    //   2171: ishl
    //   2172: iconst_0
    //   2173: ior
    //   2174: ldc_w 67645958
    //   2177: iand
    //   2178: ldc_w 'ʣˉˉɡʥˉˏ˧˷ˇ'
    //   2181: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2186: checkcast java/lang/StringBuilder
    //   2189: goto -> 413
    //   2192: ldc_w -1710590273
    //   2195: ldc_w 1083293539
    //   2198: ishr
    //   2199: ldc_w 774953368
    //   2202: ixor
    //   2203: istore #48
    //   2205: goto -> 1652
    //   2208: ldc_w 2049339020
    //   2211: ldc_w 140056380
    //   2214: ldc_w -2067213350
    //   2217: iand
    //   2218: ior
    //   2219: ldc_w 2054061980
    //   2222: ixor
    //   2223: ldc_w '?￻῿뿿⿿꿿　￻　俿뿿俿⿿䀀俿㿿'
    //   2226: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2231: checkcast java/lang/StringBuilder
    //   2234: goto -> 2407
    //   2237: fconst_0
    //   2238: goto -> 1388
    //   2241: iload #48
    //   2243: ldc_w 196576613
    //   2246: isub
    //   2247: ldc_w 2006172636
    //   2250: iadd
    //   2251: ldc_w 1970622333
    //   2254: isub
    //   2255: ldc_w 204934732
    //   2258: ixor
    //   2259: ldc_w 710801539
    //   2262: iadd
    //   2263: ldc_w 518659473
    //   2266: iadd
    //   2267: lookupswitch default -> 320, -2137247700 -> 320, -876196137 -> 113, 1851303670 -> 995
    //   2300: ldc_w -482634794
    //   2303: ldc_w -1974211587
    //   2306: ldc_w 22940053
    //   2309: iand
    //   2310: ixor
    //   2311: ldc_w -1944428355
    //   2314: ior
    //   2315: ldc_w -1902414659
    //   2318: iand
    //   2319: istore #48
    //   2321: goto -> 651
    //   2324: astore #19
    //   2326: aload_1
    //   2327: aload #19
    //   2329: iload #15
    //   2331: i2d
    //   2332: iload #11
    //   2334: i2d
    //   2335: iload #15
    //   2337: iload #12
    //   2339: iadd
    //   2340: i2d
    //   2341: iload #11
    //   2343: iload #13
    //   2345: iadd
    //   2346: i2d
    //   2347: ldc2_w 5.0
    //   2350: ldc2_w 5.0
    //   2353: ldc2_w 5.0
    //   2356: ldc2_w 5.0
    //   2359: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   2364: aload_0
    //   2365: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   2370: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2375: istore #47
    //   2377: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2382: checkcast java/lang/StringBuilder
    //   2385: ldc_w -624943271
    //   2388: dup
    //   2389: ishr
    //   2390: bipush #-19
    //   2392: ixor
    //   2393: ldc_w 'Ҭ،ټ،֬ۼ،׼Ƽȼ'
    //   2396: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2401: checkcast java/lang/StringBuilder
    //   2404: goto -> 2826
    //   2407: ldc_w -303959708
    //   2410: dup
    //   2411: dup2
    //   2412: imul
    //   2413: imul
    //   2414: ixor
    //   2415: ldc_w -1860003198
    //   2418: ior
    //   2419: ldc_w -542990681
    //   2422: iand
    //   2423: istore #48
    //   2425: goto -> 1652
    //   2428: pop2
    //   2429: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2434: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   2439: dstore #17
    //   2441: aload_1
    //   2442: ldc_w -1305519358
    //   2445: ldc_w 465996709
    //   2448: ldc_w 1719075611
    //   2451: isub
    //   2452: ior
    //   2453: ldc_w -1217406070
    //   2456: ixor
    //   2457: ldc_w '?뀄뀄퀆쀅뀄ꠄ전蠄䠄'
    //   2460: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2465: checkcast java/lang/StringBuilder
    //   2468: goto -> 1782
    //   2471: ldc_w 1749145398
    //   2474: dup
    //   2475: iadd
    //   2476: ldc_w 612143109
    //   2479: ior
    //   2480: ldc_w 763146447
    //   2483: iand
    //   2484: istore #48
    //   2486: goto -> 3
    //   2489: astore #31
    //   2491: aload_0
    //   2492: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2497: ifne -> 516
    //   2500: aload_0
    //   2501: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2506: goto -> 704
    //   2509: astore #39
    //   2511: aload_1
    //   2512: aload #39
    //   2514: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   2519: dstore #40
    //   2521: aload_1
    //   2522: aload #39
    //   2524: iload #27
    //   2526: iload #29
    //   2528: iconst_2
    //   2529: idiv
    //   2530: iadd
    //   2531: i2d
    //   2532: dload #40
    //   2534: ldc2_w 2.0
    //   2537: ddiv
    //   2538: dsub
    //   2539: iload #28
    //   2541: iload #30
    //   2543: iconst_2
    //   2544: idiv
    //   2545: iadd
    //   2546: bipush #10
    //   2548: isub
    //   2549: i2d
    //   2550: sipush #150
    //   2553: sipush #150
    //   2556: sipush #150
    //   2559: sipush #200
    //   2562: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2567: checkcast pw
    //   2570: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   2575: pop2
    //   2576: goto -> 545
    //   2579: ldc_w 692078328
    //   2582: ldc_w -1275472806
    //   2585: ishr
    //   2586: ldc_w -1436084825
    //   2589: ixor
    //   2590: istore #48
    //   2592: goto -> 651
    //   2595: aload_0
    //   2596: aload_0
    //   2597: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2602: iload #35
    //   2604: <illegal opcode> JNT : (II)I
    //   2609: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   2614: aload_0
    //   2615: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2620: istore #32
    //   2622: goto -> 973
    //   2625: iload #24
    //   2627: bipush #15
    //   2629: iadd
    //   2630: goto -> 850
    //   2633: iload #33
    //   2635: bipush #6
    //   2637: if_icmple -> 1893
    //   2640: bipush #6
    //   2642: istore #36
    //   2644: iload #27
    //   2646: iload #29
    //   2648: iadd
    //   2649: iload #36
    //   2651: isub
    //   2652: iconst_5
    //   2653: isub
    //   2654: istore #37
    //   2656: iload #28
    //   2658: iconst_5
    //   2659: iadd
    //   2660: istore #38
    //   2662: iload #30
    //   2664: bipush #10
    //   2666: isub
    //   2667: istore #39
    //   2669: aload_1
    //   2670: bipush #20
    //   2672: bipush #20
    //   2674: bipush #25
    //   2676: sipush #150
    //   2679: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2684: checkcast pw
    //   2687: iload #37
    //   2689: i2d
    //   2690: iload #38
    //   2692: i2d
    //   2693: iload #37
    //   2695: iload #36
    //   2697: iadd
    //   2698: i2d
    //   2699: iload #38
    //   2701: iload #39
    //   2703: iadd
    //   2704: i2d
    //   2705: ldc2_w 3.0
    //   2708: ldc2_w 3.0
    //   2711: ldc2_w 3.0
    //   2714: ldc2_w 3.0
    //   2717: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   2722: iload #35
    //   2724: ifle -> 1243
    //   2727: iload #32
    //   2729: i2f
    //   2730: iload #35
    //   2732: i2f
    //   2733: fdiv
    //   2734: goto -> 1388
    //   2737: swap
    //   2738: ldc_w 488511361
    //   2741: ldc_w 881352143
    //   2744: dup_x1
    //   2745: iushr
    //   2746: ishr
    //   2747: bipush #12
    //   2749: ixor
    //   2750: dup2
    //   2751: if_icmpge -> 2300
    //   2754: pop
    //   2755: dup2
    //   2756: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2761: dup
    //   2762: ldc_w 65472
    //   2765: iand
    //   2766: bipush #6
    //   2768: ishr
    //   2769: swap
    //   2770: bipush #10
    //   2772: ishl
    //   2773: ior
    //   2774: dup
    //   2775: ldc_w 65532
    //   2778: iand
    //   2779: iconst_2
    //   2780: ishr
    //   2781: swap
    //   2782: bipush #14
    //   2784: ishl
    //   2785: ior
    //   2786: sipush #221
    //   2789: iadd
    //   2790: sipush #229
    //   2793: isub
    //   2794: bipush #57
    //   2796: iadd
    //   2797: i2c
    //   2798: dup
    //   2799: dup2_x2
    //   2800: pop2
    //   2801: dup2_x2
    //   2802: dup2_x1
    //   2803: pop2
    //   2804: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2809: pop
    //   2810: ldc_w 104398119
    //   2813: ldc_w -638648389
    //   2816: ishl
    //   2817: ldc_w 939524097
    //   2820: ixor
    //   2821: iadd
    //   2822: swap
    //   2823: goto -> 2192
    //   2826: swap
    //   2827: ldc_w 342056774
    //   2830: ldc_w 1597676783
    //   2833: ldc_w 2057396124
    //   2836: iand
    //   2837: iand
    //   2838: ldc_w 270539790
    //   2841: ixor
    //   2842: dup2
    //   2843: if_icmpge -> 1491
    //   2846: pop
    //   2847: dup2
    //   2848: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2853: sipush #243
    //   2856: iadd
    //   2857: bipush #122
    //   2859: ixor
    //   2860: bipush #121
    //   2862: isub
    //   2863: bipush #92
    //   2865: ixor
    //   2866: dup
    //   2867: ldc_w 65520
    //   2870: iand
    //   2871: iconst_4
    //   2872: ishr
    //   2873: swap
    //   2874: bipush #12
    //   2876: ishl
    //   2877: ior
    //   2878: i2c
    //   2879: dup
    //   2880: dup2_x2
    //   2881: pop2
    //   2882: dup2_x2
    //   2883: dup2_x1
    //   2884: pop2
    //   2885: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2890: pop
    //   2891: ldc_w -750215803
    //   2894: ldc_w -632984721
    //   2897: ishl
    //   2898: iconst_1
    //   2899: ior
    //   2900: ldc_w -2145094535
    //   2903: iand
    //   2904: iadd
    //   2905: swap
    //   2906: goto -> 2826
    //   2909: ldc_w 1735297264
    //   2912: ldc_w 949116068
    //   2915: ishr
    //   2916: ldc_w -260828487
    //   2919: ixor
    //   2920: istore #48
    //   2922: goto -> 3
    //   2925: astore #46
    //   2927: aload_1
    //   2928: aload #46
    //   2930: iload #42
    //   2932: i2d
    //   2933: iload #43
    //   2935: i2d
    //   2936: iload #42
    //   2938: bipush #40
    //   2940: iadd
    //   2941: i2d
    //   2942: iload #43
    //   2944: bipush #40
    //   2946: iadd
    //   2947: i2d
    //   2948: ldc2_w 4.0
    //   2951: ldc2_w 4.0
    //   2954: ldc2_w 4.0
    //   2957: ldc2_w 4.0
    //   2960: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   2965: aload_1
    //   2966: aload #44
    //   2968: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   2973: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2978: checkcast net/minecraft/class_1799
    //   2981: iload #42
    //   2983: iload #43
    //   2985: bipush #40
    //   2987: fconst_2
    //   2988: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIIF)V
    //   2993: iload #6
    //   2995: iload #42
    //   2997: if_icmplt -> 2104
    //   3000: iload #6
    //   3002: iload #42
    //   3004: bipush #40
    //   3006: iadd
    //   3007: if_icmpgt -> 2104
    //   3010: iload #7
    //   3012: iload #43
    //   3014: if_icmplt -> 2104
    //   3017: iload #7
    //   3019: iload #43
    //   3021: bipush #40
    //   3023: iadd
    //   3024: if_icmpgt -> 2104
    //   3027: aload_1
    //   3028: sipush #200
    //   3031: iconst_1
    //   3032: <illegal opcode> JNT : (II)Lpw;
    //   3037: iload #42
    //   3039: i2d
    //   3040: iload #43
    //   3042: i2d
    //   3043: iload #42
    //   3045: bipush #40
    //   3047: iadd
    //   3048: i2d
    //   3049: iload #43
    //   3051: bipush #40
    //   3053: iadd
    //   3054: i2d
    //   3055: ldc2_w 4.0
    //   3058: ldc2_w 4.0
    //   3061: ldc2_w 4.0
    //   3064: ldc2_w 4.0
    //   3067: dconst_1
    //   3068: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDDD)V
    //   3073: goto -> 2104
    //   3076: pop2
    //   3077: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3082: goto -> 2509
    //   3085: pop2
    //   3086: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3091: iload #14
    //   3093: iload #12
    //   3095: iconst_2
    //   3096: idiv
    //   3097: iadd
    //   3098: i2d
    //   3099: dload #17
    //   3101: ldc2_w 2.0
    //   3104: ddiv
    //   3105: dsub
    //   3106: iload #11
    //   3108: bipush #8
    //   3110: iadd
    //   3111: i2d
    //   3112: sipush #245
    //   3115: sipush #245
    //   3118: sipush #245
    //   3121: sipush #255
    //   3124: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   3129: checkcast pw
    //   3132: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   3137: pop2
    //   3138: aload_0
    //   3139: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   3144: iconst_1
    //   3145: if_icmpne -> 1996
    //   3148: sipush #255
    //   3151: iconst_1
    //   3152: <illegal opcode> JNT : (II)Lpw;
    //   3157: goto -> 2324
    //   3160: iload #45
    //   3162: ifeq -> 1907
    //   3165: aload_1
    //   3166: ldc_w '✓'
    //   3169: iload #42
    //   3171: bipush #40
    //   3173: iadd
    //   3174: bipush #12
    //   3176: isub
    //   3177: i2d
    //   3178: iload #43
    //   3180: iconst_2
    //   3181: iadd
    //   3182: i2d
    //   3183: iconst_0
    //   3184: sipush #255
    //   3187: iconst_0
    //   3188: sipush #255
    //   3191: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   3196: checkcast pw
    //   3199: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   3204: pop2
    //   3205: goto -> 1907
    //   3208: swap
    //   3209: ldc_w 1082587351
    //   3212: dup
    //   3213: ishl
    //   3214: ldc_w 1803550738
    //   3217: ixor
    //   3218: dup2
    //   3219: if_icmpge -> 2579
    //   3222: pop
    //   3223: dup2
    //   3224: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3229: bipush #11
    //   3231: iadd
    //   3232: dup
    //   3233: ldc_w 64512
    //   3236: iand
    //   3237: bipush #10
    //   3239: ishr
    //   3240: swap
    //   3241: bipush #6
    //   3243: ishl
    //   3244: ior
    //   3245: dup
    //   3246: ldc_w 65024
    //   3249: iand
    //   3250: bipush #9
    //   3252: ishr
    //   3253: swap
    //   3254: bipush #7
    //   3256: ishl
    //   3257: ior
    //   3258: dup
    //   3259: ldc_w 65024
    //   3262: iand
    //   3263: bipush #9
    //   3265: ishr
    //   3266: swap
    //   3267: bipush #7
    //   3269: ishl
    //   3270: ior
    //   3271: bipush #64
    //   3273: isub
    //   3274: i2c
    //   3275: dup
    //   3276: dup2_x2
    //   3277: pop2
    //   3278: dup2_x2
    //   3279: dup2_x1
    //   3280: pop2
    //   3281: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3286: pop
    //   3287: ldc_w -1382747592
    //   3290: ldc_w 1904534256
    //   3293: ior
    //   3294: iconst_1
    //   3295: ior
    //   3296: ldc_w 2100231
    //   3299: iand
    //   3300: iadd
    //   3301: swap
    //   3302: goto -> 2407
    //   3305: pop2
    //   3306: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3311: goto -> 2509
  }
  
  public boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 441
    //   3: ldc_w -192747916
    //   6: ldc_w -1016068884
    //   9: iushr
    //   10: ldc_w -2054510823
    //   13: ior
    //   14: ldc_w -1917077701
    //   17: iand
    //   18: istore #33
    //   20: goto -> 740
    //   23: istore #20
    //   25: iload #5
    //   27: bipush #40
    //   29: isub
    //   30: istore #21
    //   32: iload #6
    //   34: iload #20
    //   36: aload_0
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   42: isub
    //   43: isub
    //   44: bipush #75
    //   46: isub
    //   47: istore #22
    //   49: aload_0
    //   50: iload_3
    //   51: i2d
    //   52: iload #4
    //   54: i2d
    //   55: iload #19
    //   57: iload #20
    //   59: iload #21
    //   61: iload #22
    //   63: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   68: ifeq -> 458
    //   71: aload_0
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   77: ifne -> 326
    //   80: aload_0
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   86: goto -> 601
    //   89: istore #24
    //   91: bipush #48
    //   93: istore #25
    //   95: iload #24
    //   97: bipush #11
    //   99: imul
    //   100: istore #26
    //   102: iload_3
    //   103: iload #19
    //   105: isub
    //   106: iconst_5
    //   107: isub
    //   108: istore #27
    //   110: iload #4
    //   112: iload #20
    //   114: isub
    //   115: iconst_5
    //   116: isub
    //   117: istore #28
    //   119: iload #27
    //   121: iload #25
    //   123: idiv
    //   124: istore #29
    //   126: iload #28
    //   128: iload #25
    //   130: idiv
    //   131: istore #30
    //   133: iload #29
    //   135: iflt -> 458
    //   138: iload #29
    //   140: bipush #11
    //   142: if_icmpge -> 458
    //   145: iload #26
    //   147: iload #30
    //   149: bipush #11
    //   151: imul
    //   152: iadd
    //   153: iload #29
    //   155: iadd
    //   156: istore #31
    //   158: iload #31
    //   160: iflt -> 458
    //   163: iload #31
    //   165: aload #23
    //   167: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   172: if_icmpge -> 458
    //   175: aload #23
    //   177: iload #31
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   184: checkcast net/minecraft/class_2248
    //   187: astore #32
    //   189: aload_0
    //   190: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   195: aload #32
    //   197: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   202: ifeq -> 277
    //   205: aload_0
    //   206: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   211: aload #32
    //   213: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   218: pop
    //   219: goto -> 933
    //   222: aload_0
    //   223: iload_3
    //   224: i2d
    //   225: iload #4
    //   227: i2d
    //   228: iload #17
    //   230: iload #12
    //   232: iload #13
    //   234: iload #14
    //   236: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   241: ifeq -> 257
    //   244: aload_0
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   255: iconst_1
    //   256: ireturn
    //   257: ldc_w -104821543
    //   260: ldc_w -579481597
    //   263: ixor
    //   264: ldc_w 134386272
    //   267: ior
    //   268: ldc_w -1455189017
    //   271: iand
    //   272: istore #33
    //   274: goto -> 740
    //   277: ldc_w -505261967
    //   280: ldc_w 1642472449
    //   283: isub
    //   284: ldc_w 968617219
    //   287: ixor
    //   288: istore #33
    //   290: goto -> 621
    //   293: aload_0
    //   294: iload_3
    //   295: i2d
    //   296: iload #4
    //   298: i2d
    //   299: iload #11
    //   301: iload #7
    //   303: iload #8
    //   305: iload #9
    //   307: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   312: ifeq -> 413
    //   315: aload_0
    //   316: iconst_1
    //   317: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   322: iconst_1
    //   323: ireturn
    //   324: iconst_1
    //   325: ireturn
    //   326: ldc_w 1215786133
    //   329: dup
    //   330: ldc_w -1322712901
    //   333: ishr
    //   334: iadd
    //   335: ldc_w -292317071
    //   338: ixor
    //   339: istore #33
    //   341: goto -> 344
    //   344: iload #33
    //   346: ldc_w 2023912210
    //   349: ixor
    //   350: ldc_w 1404093649
    //   353: iadd
    //   354: ldc_w 1895719092
    //   357: iadd
    //   358: ldc_w 1122778529
    //   361: iadd
    //   362: ldc_w 257432119
    //   365: iadd
    //   366: ldc_w 1186454533
    //   369: ixor
    //   370: lookupswitch default -> 396, -1282549409 -> 396, -969918035 -> 449
    //   396: aload_0
    //   397: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   402: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   407: checkcast java/util/ArrayList
    //   410: goto -> 601
    //   413: ldc_w 1198699008
    //   416: ldc_w 1732984981
    //   419: imul
    //   420: ldc_w -1769678914
    //   423: ior
    //   424: ldc_w -557320257
    //   427: iand
    //   428: istore #33
    //   430: goto -> 689
    //   433: iload #18
    //   435: bipush #15
    //   437: iadd
    //   438: goto -> 23
    //   441: ldc_w -1616219539
    //   444: istore #33
    //   446: goto -> 818
    //   449: aload_0
    //   450: aload_1
    //   451: iload_2
    //   452: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)Z
    //   457: ireturn
    //   458: ldc_w -810466670
    //   461: dup
    //   462: imul
    //   463: ldc_w 705003549
    //   466: ixor
    //   467: istore #33
    //   469: goto -> 344
    //   472: aload_0
    //   473: iload_3
    //   474: i2d
    //   475: iload #4
    //   477: i2d
    //   478: iload #16
    //   480: iload #12
    //   482: iload #13
    //   484: iload #14
    //   486: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   491: ifeq -> 569
    //   494: aload_0
    //   495: <illegal opcode> JNT : (Ljava/lang/Object;)Lunz;
    //   500: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   505: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   510: checkcast fa
    //   513: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   518: checkcast vp
    //   521: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   526: iconst_1
    //   527: ireturn
    //   528: iload #7
    //   530: iload #9
    //   532: iadd
    //   533: bipush #10
    //   535: iadd
    //   536: istore #18
    //   538: aload_0
    //   539: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   544: bipush #20
    //   546: iadd
    //   547: istore #19
    //   549: aload_0
    //   550: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   555: ifne -> 433
    //   558: iload #18
    //   560: bipush #30
    //   562: iadd
    //   563: bipush #15
    //   565: iadd
    //   566: goto -> 23
    //   569: ldc_w 373171851
    //   572: ldc_w 1520539020
    //   575: dup2
    //   576: ior
    //   577: ishr
    //   578: iadd
    //   579: ldc_w 990012184
    //   582: ior
    //   583: ldc_w -1086064705
    //   586: iand
    //   587: istore #33
    //   589: goto -> 740
    //   592: aload_0
    //   593: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   598: goto -> 89
    //   601: astore #23
    //   603: aload_0
    //   604: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   609: ifne -> 592
    //   612: aload_0
    //   613: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   618: goto -> 89
    //   621: iload #33
    //   623: ldc_w 357402249
    //   626: isub
    //   627: ldc_w 1453166470
    //   630: ixor
    //   631: ldc_w 169890116
    //   634: ixor
    //   635: ldc_w 272810175
    //   638: iadd
    //   639: ldc_w 1241158095
    //   642: ixor
    //   643: ldc_w 881904534
    //   646: iadd
    //   647: lookupswitch default -> 324, 1729848266 -> 324, 1778450622 -> 672
    //   672: aload_0
    //   673: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   678: aload #32
    //   680: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   685: pop
    //   686: goto -> 933
    //   689: iload #33
    //   691: ldc_w 468671097
    //   694: isub
    //   695: ldc_w 588293347
    //   698: ixor
    //   699: ldc_w 1131489298
    //   702: ixor
    //   703: ldc_w 1063145560
    //   706: ixor
    //   707: ldc_w 1467921455
    //   710: ixor
    //   711: ldc_w 1422257946
    //   714: isub
    //   715: lookupswitch default -> 293, -635082404 -> 293, 1976641193 -> 953
    //   740: iload #33
    //   742: ldc_w 551742447
    //   745: iadd
    //   746: ldc_w 524001793
    //   749: iadd
    //   750: ldc_w 1796518488
    //   753: isub
    //   754: ldc_w 1950444023
    //   757: ixor
    //   758: ldc_w 1298544517
    //   761: iadd
    //   762: ldc_w 965234301
    //   765: iadd
    //   766: lookupswitch default -> 528, -1245482714 -> 472, -415486781 -> 222, 272272783 -> 528
    //   800: ldc_w -411734942
    //   803: dup
    //   804: ixor
    //   805: ldc_w 1117358953
    //   808: ior
    //   809: ldc_w -404750485
    //   812: iand
    //   813: istore #33
    //   815: goto -> 689
    //   818: aload_0
    //   819: aload_1
    //   820: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   825: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   830: istore_3
    //   831: aload_0
    //   832: aload_1
    //   833: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   838: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   843: istore #4
    //   845: aload_0
    //   846: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   851: istore #5
    //   853: aload_0
    //   854: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   859: istore #6
    //   861: aload_0
    //   862: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   867: bipush #40
    //   869: iadd
    //   870: istore #7
    //   872: sipush #150
    //   875: istore #8
    //   877: bipush #30
    //   879: istore #9
    //   881: aload_0
    //   882: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   887: bipush #20
    //   889: iadd
    //   890: istore #10
    //   892: iload #10
    //   894: iload #8
    //   896: iadd
    //   897: bipush #10
    //   899: iadd
    //   900: istore #11
    //   902: aload_0
    //   903: iload_3
    //   904: i2d
    //   905: iload #4
    //   907: i2d
    //   908: iload #10
    //   910: iload #7
    //   912: iload #8
    //   914: iload #9
    //   916: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   921: ifeq -> 800
    //   924: aload_0
    //   925: iconst_0
    //   926: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   931: iconst_1
    //   932: ireturn
    //   933: ldc_w 505934384
    //   936: ldc_w -705564051
    //   939: iushr
    //   940: ldc_w 1289625221
    //   943: ior
    //   944: ldc_w -50454905
    //   947: iand
    //   948: istore #33
    //   950: goto -> 621
    //   953: aload_0
    //   954: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   959: iload #6
    //   961: iadd
    //   962: bipush #40
    //   964: isub
    //   965: istore #12
    //   967: bipush #100
    //   969: istore #13
    //   971: bipush #30
    //   973: istore #14
    //   975: aload_0
    //   976: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   981: iload #5
    //   983: iadd
    //   984: iload #13
    //   986: isub
    //   987: bipush #20
    //   989: isub
    //   990: istore #15
    //   992: iload #15
    //   994: iload #13
    //   996: isub
    //   997: bipush #10
    //   999: isub
    //   1000: istore #16
    //   1002: iload #16
    //   1004: iload #13
    //   1006: isub
    //   1007: bipush #10
    //   1009: isub
    //   1010: istore #17
    //   1012: aload_0
    //   1013: iload_3
    //   1014: i2d
    //   1015: iload #4
    //   1017: i2d
    //   1018: iload #15
    //   1020: iload #12
    //   1022: iload #13
    //   1024: iload #14
    //   1026: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   1031: ifeq -> 3
    //   1034: aload_0
    //   1035: <illegal opcode> JNT : (Ljava/lang/Object;)Llo;
    //   1040: aload_0
    //   1041: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   1046: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1051: checkcast java/util/HashSet
    //   1054: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1059: aload_0
    //   1060: <illegal opcode> JNT : (Ljava/lang/Object;)Lunz;
    //   1065: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1070: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1075: checkcast fa
    //   1078: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1083: checkcast vp
    //   1086: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1091: iconst_1
    //   1092: ireturn
  }
  
  public boolean method_25401(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4) {
    // Byte code:
    //   0: goto -> 3
    //   3: ldc_w 1336557965
    //   6: istore #20
    //   8: goto -> 392
    //   11: aload_0
    //   12: dload_1
    //   13: dload_3
    //   14: dload #5
    //   16: dload #7
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Z
    //   23: ireturn
    //   24: astore #17
    //   26: aload #17
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   33: i2d
    //   34: ldc2_w 11.0
    //   37: ddiv
    //   38: <illegal opcode> JNT : (D)D
    //   43: d2i
    //   44: istore #18
    //   46: iconst_0
    //   47: iload #18
    //   49: bipush #6
    //   51: isub
    //   52: <illegal opcode> JNT : (II)I
    //   57: istore #19
    //   59: aload_0
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   65: ifne -> 329
    //   68: dload #7
    //   70: dconst_0
    //   71: dcmpl
    //   72: ifle -> 345
    //   75: aload_0
    //   76: iconst_0
    //   77: aload_0
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   83: iconst_1
    //   84: isub
    //   85: <illegal opcode> JNT : (II)I
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   95: goto -> 106
    //   98: iload #12
    //   100: bipush #15
    //   102: iadd
    //   103: goto -> 500
    //   106: ldc_w 1422077770
    //   109: ldc_w 121683539
    //   112: ldc_w 673048898
    //   115: ixor
    //   116: isub
    //   117: ldc_w 671101830
    //   120: ior
    //   121: ldc_w 1796879271
    //   124: iand
    //   125: istore #20
    //   127: goto -> 147
    //   130: aload_0
    //   131: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   141: checkcast java/util/ArrayList
    //   144: goto -> 24
    //   147: iload #20
    //   149: ldc_w 1691896579
    //   152: isub
    //   153: ldc_w 533936304
    //   156: isub
    //   157: ldc_w 469138685
    //   160: isub
    //   161: ldc_w 1632382688
    //   164: iadd
    //   165: ldc_w 1015011650
    //   168: iadd
    //   169: ldc_w 116309370
    //   172: iadd
    //   173: lookupswitch default -> 299, -861186128 -> 361, -739806101 -> 299, 756611219 -> 600, 1815320755 -> 268
    //   216: iload #20
    //   218: ldc_w 1433223546
    //   221: iadd
    //   222: ldc_w 2110310566
    //   225: iadd
    //   226: ldc_w 880667108
    //   229: ixor
    //   230: ldc_w 1344154015
    //   233: iadd
    //   234: ldc_w 478616449
    //   237: ixor
    //   238: ldc_w 89539904
    //   241: ixor
    //   242: lookupswitch default -> 130, 334364079 -> 130, 1963461527 -> 11
    //   268: dload #7
    //   270: dconst_0
    //   271: dcmpg
    //   272: ifge -> 106
    //   275: aload_0
    //   276: iload #19
    //   278: aload_0
    //   279: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   284: iconst_1
    //   285: iadd
    //   286: <illegal opcode> JNT : (II)I
    //   291: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   296: goto -> 106
    //   299: dload #7
    //   301: dconst_0
    //   302: dcmpl
    //   303: ifle -> 478
    //   306: aload_0
    //   307: iconst_0
    //   308: aload_0
    //   309: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   314: iconst_1
    //   315: isub
    //   316: <illegal opcode> JNT : (II)I
    //   321: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   326: goto -> 106
    //   329: ldc_w -734190726
    //   332: ldc_w -2063270242
    //   335: iushr
    //   336: ldc_w -808538244
    //   339: ixor
    //   340: istore #20
    //   342: goto -> 147
    //   345: ldc_w 1262770857
    //   348: ldc_w 1910388616
    //   351: iushr
    //   352: ldc_w -925247842
    //   355: ixor
    //   356: istore #20
    //   358: goto -> 147
    //   361: dload #7
    //   363: dconst_0
    //   364: dcmpg
    //   365: ifge -> 106
    //   368: aload_0
    //   369: iload #19
    //   371: aload_0
    //   372: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   377: iconst_1
    //   378: iadd
    //   379: <illegal opcode> JNT : (II)I
    //   384: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   389: goto -> 106
    //   392: aload_0
    //   393: dload_1
    //   394: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   399: i2d
    //   400: dstore_1
    //   401: aload_0
    //   402: dload_3
    //   403: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   408: i2d
    //   409: dstore_3
    //   410: aload_0
    //   411: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   416: istore #9
    //   418: aload_0
    //   419: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   424: istore #10
    //   426: aload_0
    //   427: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   432: bipush #40
    //   434: iadd
    //   435: istore #11
    //   437: iload #11
    //   439: bipush #30
    //   441: iadd
    //   442: bipush #10
    //   444: iadd
    //   445: istore #12
    //   447: aload_0
    //   448: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   453: bipush #20
    //   455: iadd
    //   456: istore #13
    //   458: aload_0
    //   459: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   464: ifne -> 98
    //   467: iload #12
    //   469: bipush #30
    //   471: iadd
    //   472: bipush #15
    //   474: iadd
    //   475: goto -> 500
    //   478: ldc_w 1819434234
    //   481: ldc_w -696216939
    //   484: dup
    //   485: ior
    //   486: iadd
    //   487: ldc_w 1746538946
    //   490: ior
    //   491: ldc_w 2031801319
    //   494: iand
    //   495: istore #20
    //   497: goto -> 147
    //   500: istore #14
    //   502: iload #9
    //   504: bipush #40
    //   506: isub
    //   507: istore #15
    //   509: iload #10
    //   511: iload #14
    //   513: aload_0
    //   514: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   519: isub
    //   520: isub
    //   521: bipush #75
    //   523: isub
    //   524: istore #16
    //   526: aload_0
    //   527: dload_1
    //   528: dload_3
    //   529: iload #13
    //   531: iload #14
    //   533: iload #15
    //   535: iload #16
    //   537: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   542: ifeq -> 563
    //   545: aload_0
    //   546: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   551: ifne -> 584
    //   554: aload_0
    //   555: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   560: goto -> 24
    //   563: ldc_w -1891801693
    //   566: dup
    //   567: dup2
    //   568: iand
    //   569: imul
    //   570: ixor
    //   571: ldc_w 1167112211
    //   574: ior
    //   575: ldc_w 1436204083
    //   578: iand
    //   579: istore #20
    //   581: goto -> 216
    //   584: ldc_w -1778131573
    //   587: ldc_w -1152665559
    //   590: ixor
    //   591: ldc_w -1771707479
    //   594: ixor
    //   595: istore #20
    //   597: goto -> 216
    //   600: iconst_1
    //   601: ireturn
  }
  
  public boolean method_25404(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 56
    //   3: ldc_w -428620545
    //   6: ldc_w -92621001
    //   9: ishr
    //   10: ldc_w 704914611
    //   13: ior
    //   14: ldc_w 723496375
    //   17: iand
    //   18: istore_2
    //   19: goto -> 142
    //   22: ldc_w 1590597523
    //   25: ldc_w 332330544
    //   28: ior
    //   29: ldc_w 152128065
    //   32: ior
    //   33: ldc_w 963726177
    //   36: iand
    //   37: istore_2
    //   38: goto -> 142
    //   41: ldc_w 134335971
    //   44: ldc_w 1754888773
    //   47: ixor
    //   48: ldc_w 64397571
    //   51: ixor
    //   52: istore_2
    //   53: goto -> 142
    //   56: ldc_w -74719673
    //   59: istore_2
    //   60: goto -> 226
    //   63: aload_0
    //   64: aload_1
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   70: ireturn
    //   71: aload_1
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   77: sipush #257
    //   80: if_icmpne -> 3
    //   83: aload_0
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)Llo;
    //   89: aload_0
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   100: checkcast java/util/HashSet
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   108: aload_0
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;)Lunz;
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   119: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   124: checkcast fa
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   132: checkcast vp
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   140: iconst_1
    //   141: ireturn
    //   142: iload_2
    //   143: ldc_w 327416568
    //   146: iadd
    //   147: ldc_w 1663155905
    //   150: isub
    //   151: ldc_w 1729108431
    //   154: iadd
    //   155: ldc_w 2092536751
    //   158: ixor
    //   159: ldc_w 1017881714
    //   162: ixor
    //   163: ldc_w 391804633
    //   166: iadd
    //   167: lookupswitch default -> 200, -2010378861 -> 71, 433761081 -> 63, 1378669135 -> 200
    //   200: aload_0
    //   201: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   206: ifne -> 22
    //   209: aload_0
    //   210: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   215: aload_1
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   221: ifeq -> 22
    //   224: iconst_1
    //   225: ireturn
    //   226: aload_1
    //   227: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   232: sipush #256
    //   235: if_icmpne -> 41
    //   238: aload_0
    //   239: <illegal opcode> JNT : (Ljava/lang/Object;)Llo;
    //   244: aload_0
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   255: checkcast java/util/HashSet
    //   258: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   263: aload_0
    //   264: <illegal opcode> JNT : (Ljava/lang/Object;)Lunz;
    //   269: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   274: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   279: checkcast fa
    //   282: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   287: checkcast vp
    //   290: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   295: iconst_1
    //   296: ireturn
  }
  
  public boolean method_25400(class_11905 paramclass_11905) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 8
    //   6: iconst_1
    //   7: ireturn
    //   8: aload_0
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   14: ifne -> 6
    //   17: aload_0
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   23: aload_1
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   29: ireturn
  }
  
  public void olt() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 75
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   22: astore_1
    //   23: aload_0
    //   24: aload_0
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   35: aload_1
    //   36: <illegal opcode> test : (Ljava/lang/String;)Ljava/util/function/Predicate;
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   46: <illegal opcode> JNT : ()Ljava/util/stream/Collector;
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   56: checkcast java/util/List
    //   59: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/List;)V
    //   64: goto -> 67
    //   67: aload_0
    //   68: iconst_0
    //   69: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   74: return
    //   75: aload_0
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   91: ifeq -> 6
    //   94: aload_0
    //   95: aload_0
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   106: checkcast java/util/ArrayList
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/List;)V
    //   114: goto -> 67
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1307
    //   3: swap
    //   4: dup
    //   5: invokevirtual length : ()I
    //   8: swap
    //   9: dup_x2
    //   10: pop
    //   11: goto -> 98
    //   14: isub
    //   15: goto -> 846
    //   18: ldc_w 1094067013
    //   21: goto -> 1264
    //   24: ishl
    //   25: goto -> 1303
    //   28: dup
    //   29: goto -> 1146
    //   32: ldc_w 524908291
    //   35: goto -> 1379
    //   38: iand
    //   39: goto -> 963
    //   42: ixor
    //   43: goto -> 1323
    //   46: ldc_w 417939546
    //   49: goto -> 1126
    //   52: ldc_w 65534
    //   55: goto -> 753
    //   58: goto -> 996
    //   61: swap
    //   62: aastore
    //   63: goto -> 70
    //   66: ixor
    //   67: goto -> 61
    //   70: aload_2
    //   71: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   74: goto -> 896
    //   77: bipush #11
    //   79: goto -> 411
    //   82: getstatic ka.yik : [Ljava/lang/invoke/MethodHandle;
    //   85: iload #10
    //   87: goto -> 1038
    //   90: iadd
    //   91: goto -> 58
    //   94: ixor
    //   95: goto -> 827
    //   98: dup2
    //   99: goto -> 512
    //   102: aload_0
    //   103: aload #7
    //   105: aload #6
    //   107: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   110: goto -> 1355
    //   113: ishl
    //   114: goto -> 892
    //   117: ishr
    //   118: swap
    //   119: iconst_5
    //   120: goto -> 928
    //   123: pop
    //   124: goto -> 932
    //   127: sipush #175
    //   130: goto -> 1078
    //   133: ldc_w 65504
    //   136: goto -> 700
    //   139: if_icmpge -> 761
    //   142: goto -> 1365
    //   145: ixor
    //   146: goto -> 939
    //   149: pop2
    //   150: invokevirtual toString : ()Ljava/lang/String;
    //   153: ldc ka
    //   155: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   158: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   161: astore #6
    //   163: aload_3
    //   164: iconst_3
    //   165: aaload
    //   166: checkcast java/lang/String
    //   169: new java/lang/StringBuilder
    //   172: dup
    //   173: dup2_x1
    //   174: pop2
    //   175: invokespecial <init> : (Ljava/lang/String;)V
    //   178: ldc_w -951450923
    //   181: goto -> 302
    //   184: pop
    //   185: goto -> 673
    //   188: sipush #249
    //   191: goto -> 1334
    //   194: ishr
    //   195: swap
    //   196: bipush #10
    //   198: goto -> 113
    //   201: ixor
    //   202: goto -> 910
    //   205: ixor
    //   206: goto -> 531
    //   209: isub
    //   210: goto -> 287
    //   213: iand
    //   214: goto -> 1044
    //   217: iand
    //   218: goto -> 77
    //   221: iand
    //   222: goto -> 1130
    //   225: bipush #86
    //   227: goto -> 357
    //   230: ldc_w 470596590
    //   233: goto -> 630
    //   236: ixor
    //   237: goto -> 518
    //   240: ldc_w 247891732
    //   243: goto -> 1369
    //   246: ior
    //   247: goto -> 797
    //   250: ior
    //   251: goto -> 648
    //   254: bipush #97
    //   256: goto -> 1013
    //   259: ldc_w -38196
    //   262: goto -> 94
    //   265: ldc_w 796571812
    //   268: goto -> 685
    //   271: sipush #191
    //   274: goto -> 1319
    //   277: ixor
    //   278: goto -> 1175
    //   281: ldc_w 769888159
    //   284: goto -> 821
    //   287: bipush #66
    //   289: goto -> 387
    //   292: ldc_w 195479149
    //   295: goto -> 1240
    //   298: dup
    //   299: goto -> 52
    //   302: ldc_w -1498462013
    //   305: goto -> 1216
    //   308: iconst_1
    //   309: goto -> 250
    //   312: aload_0
    //   313: aload #7
    //   315: aload #5
    //   317: aload #6
    //   319: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   322: goto -> 1355
    //   325: bipush #74
    //   327: isub
    //   328: goto -> 1234
    //   331: ishr
    //   332: swap
    //   333: bipush #14
    //   335: goto -> 1196
    //   338: ldc_w 69703216
    //   341: goto -> 1206
    //   344: bipush #86
    //   346: goto -> 1116
    //   349: pop
    //   350: goto -> 945
    //   353: ishl
    //   354: goto -> 545
    //   357: ixor
    //   358: goto -> 807
    //   361: iadd
    //   362: goto -> 230
    //   365: iand
    //   366: goto -> 669
    //   369: ldc_w 1094067013
    //   372: goto -> 951
    //   375: ixor
    //   376: goto -> 344
    //   379: iadd
    //   380: goto -> 604
    //   383: iadd
    //   384: goto -> 1268
    //   387: isub
    //   388: goto -> 188
    //   391: ldc_w -1482700808
    //   394: swap
    //   395: ixor
    //   396: goto -> 1025
    //   399: ior
    //   400: goto -> 254
    //   403: pop
    //   404: goto -> 281
    //   407: aaload
    //   408: goto -> 985
    //   411: ishr
    //   412: swap
    //   413: iconst_5
    //   414: goto -> 1280
    //   417: ishr
    //   418: swap
    //   419: bipush #13
    //   421: goto -> 24
    //   424: ldc_w 63488
    //   427: goto -> 864
    //   430: dup
    //   431: goto -> 922
    //   434: new java/lang/UnsupportedOperationException
    //   437: dup
    //   438: ldc_w 'Unsupported handle type!'
    //   441: invokespecial <init> : (Ljava/lang/String;)V
    //   444: athrow
    //   445: lookupswitch default -> 434, 363126731 -> 312, 801323093 -> 1049, 1344760376 -> 102, 1639143538 -> 654, 2078949331 -> 1049
    //   496: iconst_5
    //   497: goto -> 738
    //   500: dup
    //   501: dup2_x2
    //   502: pop2
    //   503: dup2_x2
    //   504: dup2_x1
    //   505: pop2
    //   506: invokevirtual setCharAt : (IC)V
    //   509: goto -> 403
    //   512: if_icmpge -> 868
    //   515: goto -> 184
    //   518: ldc_w 267498257
    //   521: goto -> 1031
    //   524: goto -> 3
    //   527: isub
    //   528: goto -> 1169
    //   531: ldc_w 267498257
    //   534: goto -> 1260
    //   537: iadd
    //   538: goto -> 1349
    //   541: ixor
    //   542: goto -> 1191
    //   545: ixor
    //   546: goto -> 308
    //   549: aload_3
    //   550: iconst_0
    //   551: aaload
    //   552: checkcast java/lang/Integer
    //   555: invokevirtual intValue : ()I
    //   558: istore #4
    //   560: aload_3
    //   561: iconst_1
    //   562: aaload
    //   563: checkcast java/lang/String
    //   566: new java/lang/StringBuilder
    //   569: dup
    //   570: dup2_x1
    //   571: pop2
    //   572: invokespecial <init> : (Ljava/lang/String;)V
    //   575: ldc_w -625794693
    //   578: goto -> 1066
    //   581: bipush #96
    //   583: goto -> 1181
    //   586: ixor
    //   587: goto -> 1134
    //   590: dup
    //   591: goto -> 792
    //   594: isub
    //   595: goto -> 338
    //   598: ldc_w -1910129618
    //   601: goto -> 714
    //   604: i2c
    //   605: goto -> 852
    //   608: sipush #208
    //   611: goto -> 1220
    //   614: sipush #232
    //   617: goto -> 749
    //   620: isub
    //   621: goto -> 1062
    //   624: ldc_w 2621568
    //   627: goto -> 640
    //   630: ixor
    //   631: goto -> 708
    //   634: ldc_w 65472
    //   637: goto -> 213
    //   640: iand
    //   641: goto -> 996
    //   644: iconst_0
    //   645: goto -> 1315
    //   648: ldc_w 285213505
    //   651: goto -> 959
    //   654: aload_0
    //   655: aload #7
    //   657: aload #5
    //   659: aload #6
    //   661: ldc ka
    //   663: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   666: goto -> 1355
    //   669: iconst_3
    //   670: goto -> 417
    //   673: dup2
    //   674: invokevirtual charAt : (I)C
    //   677: goto -> 1389
    //   680: bipush #47
    //   682: goto -> 1161
    //   685: isub
    //   686: goto -> 1200
    //   689: bipush #15
    //   691: goto -> 541
    //   694: sipush #156
    //   697: goto -> 201
    //   700: iand
    //   701: goto -> 496
    //   704: ixor
    //   705: goto -> 1299
    //   708: ldc_w 1058799689
    //   711: goto -> 145
    //   714: ldc_w -786147942
    //   717: goto -> 1274
    //   720: ldc_w 1850849660
    //   723: goto -> 1329
    //   726: ldc_w 1212827144
    //   729: goto -> 586
    //   732: ldc_w 1511318602
    //   735: goto -> 1250
    //   738: ishr
    //   739: swap
    //   740: bipush #11
    //   742: goto -> 967
    //   745: iconst_1
    //   746: goto -> 1342
    //   749: iadd
    //   750: goto -> 225
    //   753: iand
    //   754: goto -> 745
    //   757: ixor
    //   758: goto -> 726
    //   761: pop2
    //   762: invokevirtual toString : ()Ljava/lang/String;
    //   765: astore #5
    //   767: aload_3
    //   768: iconst_2
    //   769: aaload
    //   770: checkcast java/lang/String
    //   773: new java/lang/StringBuilder
    //   776: dup
    //   777: dup2_x1
    //   778: pop2
    //   779: invokespecial <init> : (Ljava/lang/String;)V
    //   782: ldc_w 906261249
    //   785: goto -> 720
    //   788: ior
    //   789: goto -> 689
    //   792: ldc 65528
    //   794: goto -> 365
    //   797: ldc_w -1763736575
    //   800: goto -> 38
    //   803: ior
    //   804: goto -> 1228
    //   807: sipush #225
    //   810: goto -> 209
    //   813: pop
    //   814: goto -> 598
    //   817: ior
    //   818: goto -> 694
    //   821: ldc_w 1306918863
    //   824: goto -> 888
    //   827: swap
    //   828: dup
    //   829: invokevirtual length : ()I
    //   832: swap
    //   833: dup_x2
    //   834: pop
    //   835: goto -> 955
    //   838: pop
    //   839: goto -> 549
    //   842: isub
    //   843: goto -> 18
    //   846: ldc_w 1844638590
    //   849: goto -> 66
    //   852: dup
    //   853: dup2_x2
    //   854: pop2
    //   855: dup2_x2
    //   856: dup2_x1
    //   857: pop2
    //   858: invokevirtual setCharAt : (IC)V
    //   861: goto -> 349
    //   864: iand
    //   865: goto -> 1156
    //   868: pop2
    //   869: invokevirtual toString : ()Ljava/lang/String;
    //   872: iconst_0
    //   873: ldc ka
    //   875: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   878: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   881: astore #7
    //   883: iload #4
    //   885: goto -> 292
    //   888: iushr
    //   889: goto -> 906
    //   892: ior
    //   893: goto -> 127
    //   896: astore_0
    //   897: new java/lang/invoke/MutableCallSite
    //   900: dup
    //   901: aload_0
    //   902: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   905: areturn
    //   906: iconst_0
    //   907: goto -> 246
    //   910: dup
    //   911: goto -> 133
    //   914: dup2
    //   915: goto -> 979
    //   918: iadd
    //   919: goto -> 445
    //   922: ldc_w 65532
    //   925: goto -> 221
    //   928: ishl
    //   929: goto -> 399
    //   932: dup2
    //   933: invokevirtual charAt : (I)C
    //   936: goto -> 325
    //   939: ldc_w 390326127
    //   942: goto -> 757
    //   945: ldc_w -284887217
    //   948: goto -> 391
    //   951: isub
    //   952: goto -> 1007
    //   955: dup2
    //   956: goto -> 139
    //   959: iand
    //   960: goto -> 90
    //   963: iadd
    //   964: goto -> 524
    //   967: ishl
    //   968: goto -> 803
    //   971: ixor
    //   972: goto -> 1017
    //   975: ixor
    //   976: goto -> 1244
    //   979: if_icmpge -> 149
    //   982: goto -> 123
    //   985: dup
    //   986: ifnonnull -> 1355
    //   989: goto -> 838
    //   992: ishr
    //   993: goto -> 259
    //   996: swap
    //   997: dup
    //   998: invokevirtual length : ()I
    //   1001: swap
    //   1002: dup_x2
    //   1003: pop
    //   1004: goto -> 914
    //   1007: ldc_w 796571812
    //   1010: goto -> 14
    //   1013: isub
    //   1014: goto -> 590
    //   1017: dup
    //   1018: goto -> 634
    //   1021: ixor
    //   1022: goto -> 680
    //   1025: ldc_w 1218130102
    //   1028: goto -> 704
    //   1031: iadd
    //   1032: goto -> 240
    //   1035: goto -> 827
    //   1038: ldc_w 1388506583
    //   1041: goto -> 383
    //   1044: bipush #6
    //   1046: goto -> 194
    //   1049: aload_0
    //   1050: aload #7
    //   1052: aload #5
    //   1054: aload #6
    //   1056: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1059: goto -> 1355
    //   1062: dup
    //   1063: goto -> 424
    //   1066: ldc_w 439835406
    //   1069: goto -> 992
    //   1072: sipush #149
    //   1075: goto -> 1021
    //   1078: ixor
    //   1079: goto -> 614
    //   1082: isub
    //   1083: goto -> 1100
    //   1086: aload_3
    //   1087: iconst_4
    //   1088: aaload
    //   1089: checkcast java/lang/Integer
    //   1092: invokevirtual intValue : ()I
    //   1095: istore #10
    //   1097: goto -> 82
    //   1100: i2c
    //   1101: goto -> 1104
    //   1104: dup
    //   1105: dup2_x2
    //   1106: pop2
    //   1107: dup2_x2
    //   1108: dup2_x1
    //   1109: pop2
    //   1110: invokevirtual setCharAt : (IC)V
    //   1113: goto -> 813
    //   1116: iadd
    //   1117: goto -> 298
    //   1120: sipush #245
    //   1123: goto -> 620
    //   1126: ixor
    //   1127: goto -> 3
    //   1130: iconst_2
    //   1131: goto -> 331
    //   1134: ldc_w 425557138
    //   1137: goto -> 918
    //   1140: ldc_w 952492083
    //   1143: goto -> 361
    //   1146: ldc_w 63488
    //   1149: goto -> 217
    //   1152: ior
    //   1153: goto -> 1072
    //   1156: bipush #11
    //   1158: goto -> 117
    //   1161: ixor
    //   1162: goto -> 28
    //   1165: i2c
    //   1166: goto -> 500
    //   1169: ldc_w 524908291
    //   1172: goto -> 842
    //   1175: ldc_w 1823535574
    //   1178: goto -> 975
    //   1181: isub
    //   1182: goto -> 1310
    //   1185: ldc_w 1388506583
    //   1188: goto -> 537
    //   1191: bipush #34
    //   1193: goto -> 379
    //   1196: ishl
    //   1197: goto -> 788
    //   1200: ldc_w 1844638590
    //   1203: goto -> 1338
    //   1206: ixor
    //   1207: goto -> 732
    //   1210: ldc_w 368717234
    //   1213: goto -> 594
    //   1216: iushr
    //   1217: goto -> 46
    //   1220: isub
    //   1221: goto -> 1120
    //   1224: ior
    //   1225: goto -> 644
    //   1228: sipush #227
    //   1231: goto -> 1082
    //   1234: sipush #173
    //   1237: goto -> 375
    //   1240: ixor
    //   1241: goto -> 1210
    //   1244: ldc_w 1618424235
    //   1247: goto -> 527
    //   1250: ixor
    //   1251: goto -> 1140
    //   1254: bipush #44
    //   1256: isub
    //   1257: goto -> 271
    //   1260: iadd
    //   1261: goto -> 1383
    //   1264: isub
    //   1265: goto -> 265
    //   1268: ldc_w 673933418
    //   1271: goto -> 205
    //   1274: ldc_w -1927711620
    //   1277: goto -> 353
    //   1280: ishl
    //   1281: goto -> 817
    //   1284: ishl
    //   1285: goto -> 1152
    //   1288: dup2
    //   1289: invokevirtual charAt : (I)C
    //   1292: goto -> 1254
    //   1295: isub
    //   1296: goto -> 32
    //   1299: iadd
    //   1300: goto -> 1035
    //   1303: ior
    //   1304: goto -> 430
    //   1307: goto -> 1086
    //   1310: bipush #62
    //   1312: goto -> 971
    //   1315: ior
    //   1316: goto -> 624
    //   1319: isub
    //   1320: goto -> 608
    //   1323: ldc_w 1618424235
    //   1326: goto -> 1295
    //   1329: dup_x1
    //   1330: imul
    //   1331: goto -> 1224
    //   1334: ixor
    //   1335: goto -> 1165
    //   1338: ixor
    //   1339: goto -> 407
    //   1342: ishr
    //   1343: swap
    //   1344: bipush #15
    //   1346: goto -> 1284
    //   1349: ldc_w 673933418
    //   1352: goto -> 236
    //   1355: dup
    //   1356: getstatic ka.yik : [Ljava/lang/invoke/MethodHandle;
    //   1359: swap
    //   1360: iload #10
    //   1362: goto -> 1185
    //   1365: pop
    //   1366: goto -> 1288
    //   1369: ixor
    //   1370: goto -> 1373
    //   1373: ldc_w 1823535574
    //   1376: goto -> 42
    //   1379: isub
    //   1380: goto -> 369
    //   1383: ldc_w 247891732
    //   1386: goto -> 277
    //   1389: bipush #101
    //   1391: isub
    //   1392: goto -> 581
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 159
    //   3: ixor
    //   4: goto -> 114
    //   7: ixor
    //   8: goto -> 190
    //   11: isub
    //   12: goto -> 1258
    //   15: iconst_2
    //   16: goto -> 55
    //   19: bipush #10
    //   21: goto -> 424
    //   24: ixor
    //   25: goto -> 184
    //   28: swap
    //   29: dup
    //   30: invokevirtual length : ()I
    //   33: swap
    //   34: dup_x2
    //   35: pop
    //   36: goto -> 1246
    //   39: iload #11
    //   41: ifeq -> 971
    //   44: goto -> 292
    //   47: isub
    //   48: goto -> 1263
    //   51: ixor
    //   52: goto -> 250
    //   55: ixor
    //   56: goto -> 133
    //   59: iadd
    //   60: goto -> 652
    //   63: dup2
    //   64: goto -> 824
    //   67: ldc_w 1089980117
    //   70: goto -> 620
    //   73: ixor
    //   74: goto -> 570
    //   77: ldc_w 1152341
    //   80: goto -> 474
    //   83: ixor
    //   84: goto -> 28
    //   87: getstatic ka.yik : [Ljava/lang/invoke/MethodHandle;
    //   90: iload #10
    //   92: goto -> 445
    //   95: sipush #185
    //   98: goto -> 312
    //   101: ldc_w 230844010
    //   104: goto -> 73
    //   107: dup
    //   108: goto -> 1012
    //   111: goto -> 202
    //   114: ldc_w 1543218861
    //   117: goto -> 59
    //   120: bipush #34
    //   122: goto -> 11
    //   125: iand
    //   126: goto -> 129
    //   129: iadd
    //   130: goto -> 1243
    //   133: dup
    //   134: goto -> 225
    //   137: dup2
    //   138: invokevirtual charAt : (I)C
    //   141: goto -> 326
    //   144: iadd
    //   145: goto -> 178
    //   148: ldc_w 1960922195
    //   151: iushr
    //   152: goto -> 243
    //   155: dup
    //   156: goto -> 741
    //   159: goto -> 1341
    //   162: ishl
    //   163: ior
    //   164: goto -> 707
    //   167: goto -> 256
    //   170: iadd
    //   171: goto -> 1103
    //   174: iand
    //   175: goto -> 957
    //   178: ldc_w 1929610746
    //   181: goto -> 24
    //   184: ldc_w 230844010
    //   187: goto -> 490
    //   190: ldc_w 1305868671
    //   193: goto -> 514
    //   196: ldc_w 715746251
    //   199: goto -> 3
    //   202: swap
    //   203: dup
    //   204: invokevirtual length : ()I
    //   207: swap
    //   208: dup_x2
    //   209: pop
    //   210: goto -> 63
    //   213: dup_x1
    //   214: goto -> 392
    //   217: dup2
    //   218: goto -> 332
    //   221: ishl
    //   222: goto -> 1239
    //   225: ldc_w 63488
    //   228: goto -> 554
    //   231: ldc_w 1847174563
    //   234: goto -> 995
    //   237: sipush #202
    //   240: goto -> 918
    //   243: sipush #7675
    //   246: ixor
    //   247: goto -> 1250
    //   250: ldc_w 1368317291
    //   253: goto -> 170
    //   256: aload_3
    //   257: iconst_0
    //   258: aaload
    //   259: checkcast java/lang/Integer
    //   262: invokevirtual intValue : ()I
    //   265: istore #4
    //   267: aload_3
    //   268: iconst_1
    //   269: aaload
    //   270: checkcast java/lang/String
    //   273: new java/lang/StringBuilder
    //   276: dup
    //   277: dup2_x1
    //   278: pop2
    //   279: invokespecial <init> : (Ljava/lang/String;)V
    //   282: ldc_w -1575643296
    //   285: goto -> 662
    //   288: iadd
    //   289: goto -> 939
    //   292: goto -> 932
    //   295: dup
    //   296: iconst_0
    //   297: goto -> 316
    //   300: ldc_w 431159482
    //   303: goto -> 1016
    //   306: ldc_w 2051403701
    //   309: goto -> 1024
    //   312: iadd
    //   313: goto -> 1151
    //   316: iand
    //   317: bipush #16
    //   319: goto -> 1091
    //   322: i2c
    //   323: goto -> 666
    //   326: bipush #68
    //   328: ixor
    //   329: goto -> 386
    //   332: if_icmpge -> 789
    //   335: goto -> 751
    //   338: dup
    //   339: dup2_x2
    //   340: pop2
    //   341: dup2_x2
    //   342: dup2_x1
    //   343: pop2
    //   344: invokevirtual setCharAt : (IC)V
    //   347: goto -> 550
    //   350: ixor
    //   351: goto -> 1332
    //   354: ldc_w 730826437
    //   357: goto -> 1254
    //   360: i2c
    //   361: goto -> 338
    //   364: iand
    //   365: bipush #9
    //   367: goto -> 526
    //   370: iadd
    //   371: goto -> 1338
    //   374: ldc_w -5683186
    //   377: goto -> 872
    //   380: ldc_w 1089980117
    //   383: goto -> 542
    //   386: bipush #91
    //   388: isub
    //   389: goto -> 1370
    //   392: iushr
    //   393: goto -> 1147
    //   396: iadd
    //   397: goto -> 380
    //   400: iadd
    //   401: goto -> 682
    //   404: ldc_w 571840352
    //   407: goto -> 83
    //   410: dup
    //   411: goto -> 1358
    //   414: iushr
    //   415: goto -> 1006
    //   418: ldc_w -2027987628
    //   421: goto -> 1077
    //   424: isub
    //   425: goto -> 120
    //   428: swap
    //   429: dup
    //   430: invokevirtual length : ()I
    //   433: swap
    //   434: dup_x2
    //   435: pop
    //   436: goto -> 217
    //   439: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   442: goto -> 39
    //   445: ldc_w 90907136
    //   448: goto -> 1231
    //   451: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   454: goto -> 39
    //   457: dup
    //   458: ifnonnull -> 39
    //   461: goto -> 1171
    //   464: nop
    //   465: nop
    //   466: nop
    //   467: nop
    //   468: nop
    //   469: athrow
    //   470: pop
    //   471: goto -> 1290
    //   474: ixor
    //   475: goto -> 202
    //   478: ldc_w 857514660
    //   481: goto -> 7
    //   484: sipush #139
    //   487: goto -> 636
    //   490: ixor
    //   491: goto -> 1061
    //   494: ishl
    //   495: ior
    //   496: goto -> 695
    //   499: ishl
    //   500: ior
    //   501: goto -> 999
    //   504: ldc_w 65532
    //   507: goto -> 907
    //   510: iadd
    //   511: goto -> 1269
    //   514: ixor
    //   515: goto -> 834
    //   518: ishl
    //   519: goto -> 1316
    //   522: iconst_1
    //   523: goto -> 648
    //   526: ishr
    //   527: swap
    //   528: bipush #7
    //   530: goto -> 1066
    //   533: iadd
    //   534: goto -> 95
    //   537: bipush #11
    //   539: goto -> 773
    //   542: ixor
    //   543: goto -> 196
    //   546: iushr
    //   547: goto -> 77
    //   550: pop
    //   551: goto -> 374
    //   554: iand
    //   555: goto -> 888
    //   558: ldc_w 1961067506
    //   561: goto -> 510
    //   564: iand
    //   565: bipush #7
    //   567: goto -> 865
    //   570: aaload
    //   571: goto -> 457
    //   574: ishl
    //   575: goto -> 1131
    //   578: lookupswitch default -> 1180, 285441766 -> 1071, 947395022 -> 1028, 1664874349 -> 451, 1779759481 -> 439
    //   620: ixor
    //   621: goto -> 735
    //   624: dup
    //   625: dup2_x2
    //   626: pop2
    //   627: dup2_x2
    //   628: dup2_x1
    //   629: pop2
    //   630: invokevirtual setCharAt : (IC)V
    //   633: goto -> 470
    //   636: isub
    //   637: goto -> 762
    //   640: iand
    //   641: goto -> 537
    //   644: iadd
    //   645: goto -> 578
    //   648: ior
    //   649: goto -> 1135
    //   652: ldc_w 1929610746
    //   655: goto -> 928
    //   658: ixor
    //   659: goto -> 360
    //   662: dup
    //   663: goto -> 755
    //   666: dup
    //   667: dup2_x2
    //   668: pop2
    //   669: dup2_x2
    //   670: dup2_x1
    //   671: pop2
    //   672: invokevirtual setCharAt : (IC)V
    //   675: goto -> 1286
    //   678: iand
    //   679: goto -> 1296
    //   682: ldc_w 759049470
    //   685: goto -> 1312
    //   688: ishr
    //   689: swap
    //   690: bipush #14
    //   692: goto -> 221
    //   695: bipush #42
    //   697: iadd
    //   698: goto -> 295
    //   701: ishr
    //   702: swap
    //   703: iconst_3
    //   704: goto -> 494
    //   707: dup
    //   708: ldc_w 57344
    //   711: goto -> 1364
    //   714: ixor
    //   715: goto -> 370
    //   718: ishr
    //   719: swap
    //   720: iconst_5
    //   721: goto -> 1301
    //   724: ishr
    //   725: swap
    //   726: bipush #9
    //   728: goto -> 499
    //   731: ixor
    //   732: goto -> 951
    //   735: ldc_w 715746251
    //   738: goto -> 350
    //   741: ldc_w 63488
    //   744: goto -> 640
    //   747: pop
    //   748: goto -> 137
    //   751: pop
    //   752: goto -> 911
    //   755: ldc_w -1105033510
    //   758: ishl
    //   759: goto -> 893
    //   762: dup
    //   763: goto -> 1156
    //   766: dup2
    //   767: invokevirtual charAt : (I)C
    //   770: goto -> 1279
    //   773: ishr
    //   774: swap
    //   775: iconst_5
    //   776: goto -> 1377
    //   779: iadd
    //   780: goto -> 558
    //   783: ishr
    //   784: swap
    //   785: iconst_1
    //   786: goto -> 574
    //   789: pop2
    //   790: invokevirtual toString : ()Ljava/lang/String;
    //   793: ldc ka
    //   795: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   798: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   801: invokevirtual returnType : ()Ljava/lang/Class;
    //   804: astore #7
    //   806: aload_0
    //   807: aload #6
    //   809: aload #5
    //   811: aload #7
    //   813: iload #4
    //   815: goto -> 231
    //   818: if_icmpge -> 1034
    //   821: goto -> 897
    //   824: if_icmpge -> 1191
    //   827: goto -> 747
    //   830: isub
    //   831: goto -> 962
    //   834: ldc_w 545783640
    //   837: goto -> 400
    //   840: ishr
    //   841: swap
    //   842: iconst_4
    //   843: goto -> 518
    //   846: dup
    //   847: ldc_w 65408
    //   850: goto -> 859
    //   853: ldc_w -271164676
    //   856: goto -> 148
    //   859: iand
    //   860: bipush #7
    //   862: goto -> 724
    //   865: ishr
    //   866: swap
    //   867: bipush #9
    //   869: goto -> 162
    //   872: dup
    //   873: goto -> 213
    //   876: sipush #243
    //   879: goto -> 533
    //   882: ldc_w 2073178451
    //   885: goto -> 779
    //   888: bipush #11
    //   890: goto -> 718
    //   893: isub
    //   894: goto -> 404
    //   897: pop
    //   898: goto -> 766
    //   901: bipush #73
    //   903: iadd
    //   904: goto -> 19
    //   907: iand
    //   908: goto -> 1227
    //   911: dup2
    //   912: invokevirtual charAt : (I)C
    //   915: goto -> 901
    //   918: isub
    //   919: goto -> 1275
    //   922: sipush #197
    //   925: goto -> 1115
    //   928: ixor
    //   929: goto -> 101
    //   932: aload_2
    //   933: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   936: goto -> 981
    //   939: ldc_w 804018228
    //   942: goto -> 991
    //   945: ldc_w 149108341
    //   948: goto -> 51
    //   951: ldc_w 1368317291
    //   954: goto -> 288
    //   957: bipush #12
    //   959: goto -> 840
    //   962: dup
    //   963: goto -> 504
    //   966: ishl
    //   967: ior
    //   968: goto -> 846
    //   971: dup
    //   972: getstatic ka.yik : [Ljava/lang/invoke/MethodHandle;
    //   975: swap
    //   976: iload #10
    //   978: goto -> 1097
    //   981: astore_0
    //   982: new java/lang/invoke/MutableCallSite
    //   985: dup
    //   986: aload_0
    //   987: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   990: areturn
    //   991: iadd
    //   992: goto -> 67
    //   995: iadd
    //   996: goto -> 478
    //   999: dup
    //   1000: ldc_w 65024
    //   1003: goto -> 364
    //   1006: ldc_w 46420230
    //   1009: goto -> 1119
    //   1012: isub
    //   1013: goto -> 1320
    //   1016: isub
    //   1017: goto -> 945
    //   1020: ior
    //   1021: goto -> 410
    //   1024: isub
    //   1025: goto -> 882
    //   1028: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1031: goto -> 39
    //   1034: pop2
    //   1035: invokevirtual toString : ()Ljava/lang/String;
    //   1038: astore #5
    //   1040: aload_3
    //   1041: iconst_2
    //   1042: aaload
    //   1043: checkcast java/lang/String
    //   1046: new java/lang/StringBuilder
    //   1049: dup
    //   1050: dup2_x1
    //   1051: pop2
    //   1052: invokespecial <init> : (Ljava/lang/String;)V
    //   1055: ldc_w -1934971541
    //   1058: goto -> 1235
    //   1061: swap
    //   1062: aastore
    //   1063: goto -> 932
    //   1066: ishl
    //   1067: ior
    //   1068: goto -> 1084
    //   1071: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1074: goto -> 39
    //   1077: ldc_w 1253714959
    //   1080: ishl
    //   1081: goto -> 414
    //   1084: sipush #231
    //   1087: iadd
    //   1088: goto -> 322
    //   1091: ishr
    //   1092: swap
    //   1093: iconst_0
    //   1094: goto -> 966
    //   1097: ldc_w 90907136
    //   1100: goto -> 1127
    //   1103: ldc_w 804018228
    //   1106: goto -> 396
    //   1109: ldc_w 431159482
    //   1112: goto -> 47
    //   1115: ixor
    //   1116: goto -> 876
    //   1119: ixor
    //   1120: goto -> 428
    //   1123: iadd
    //   1124: goto -> 484
    //   1127: isub
    //   1128: goto -> 1109
    //   1131: ior
    //   1132: goto -> 1166
    //   1135: ldc_w 1613761185
    //   1138: goto -> 125
    //   1141: sipush #179
    //   1144: goto -> 1328
    //   1147: imul
    //   1148: goto -> 522
    //   1151: bipush #9
    //   1153: goto -> 658
    //   1156: ldc_w 32768
    //   1159: goto -> 678
    //   1162: ior
    //   1163: goto -> 922
    //   1166: bipush #32
    //   1168: goto -> 830
    //   1171: pop
    //   1172: goto -> 167
    //   1175: bipush #64
    //   1177: goto -> 1324
    //   1180: new java/lang/UnsupportedOperationException
    //   1183: dup
    //   1184: ldc_w 'Unsupported handle type!'
    //   1187: invokespecial <init> : (Ljava/lang/String;)V
    //   1190: athrow
    //   1191: pop2
    //   1192: invokevirtual toString : ()Ljava/lang/String;
    //   1195: iconst_0
    //   1196: ldc ka
    //   1198: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1201: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1204: astore #6
    //   1206: aload_3
    //   1207: iconst_3
    //   1208: aaload
    //   1209: checkcast java/lang/String
    //   1212: new java/lang/StringBuilder
    //   1215: dup
    //   1216: dup2_x1
    //   1217: pop2
    //   1218: invokespecial <init> : (Ljava/lang/String;)V
    //   1221: ldc_w 46420230
    //   1224: goto -> 418
    //   1227: iconst_2
    //   1228: goto -> 688
    //   1231: isub
    //   1232: goto -> 300
    //   1235: dup
    //   1236: goto -> 546
    //   1239: ior
    //   1240: goto -> 1175
    //   1243: goto -> 28
    //   1246: dup2
    //   1247: goto -> 818
    //   1250: iadd
    //   1251: goto -> 111
    //   1254: iadd
    //   1255: goto -> 306
    //   1258: bipush #92
    //   1260: goto -> 1123
    //   1263: ldc_w 149108341
    //   1266: goto -> 731
    //   1269: ldc_w 1040594148
    //   1272: goto -> 644
    //   1275: i2c
    //   1276: goto -> 624
    //   1279: sipush #140
    //   1282: iadd
    //   1283: goto -> 1141
    //   1286: pop
    //   1287: goto -> 853
    //   1290: ldc_w -667490160
    //   1293: goto -> 107
    //   1296: bipush #15
    //   1298: goto -> 783
    //   1301: ishl
    //   1302: goto -> 1162
    //   1305: dup
    //   1306: ldc_w 65408
    //   1309: goto -> 564
    //   1312: iadd
    //   1313: goto -> 354
    //   1316: ior
    //   1317: goto -> 15
    //   1320: iconst_1
    //   1321: goto -> 714
    //   1324: isub
    //   1325: goto -> 237
    //   1328: iadd
    //   1329: goto -> 155
    //   1332: ldc_w 1543218861
    //   1335: goto -> 144
    //   1338: goto -> 428
    //   1341: iconst_0
    //   1342: istore #11
    //   1344: aload_3
    //   1345: iconst_4
    //   1346: aaload
    //   1347: checkcast java/lang/Integer
    //   1350: invokevirtual intValue : ()I
    //   1353: istore #10
    //   1355: goto -> 87
    //   1358: ldc_w 61440
    //   1361: goto -> 174
    //   1364: iand
    //   1365: bipush #13
    //   1367: goto -> 701
    //   1370: sipush #185
    //   1373: isub
    //   1374: goto -> 1305
    //   1377: ishl
    //   1378: goto -> 1020
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ka.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */