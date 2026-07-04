import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import java.util.Map;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_1299;
import net.minecraft.class_1792;

public class dr extends qup {
  public zv edw;
  
  public List qnh;
  
  public int egl = 11;
  
  public int zhe = 6;
  
  public Map vxv;
  
  public int nxa = 40;
  
  public int dzx = 8;
  
  public wc af;
  
  public List orp;
  
  public int yyo;
  
  public int czyr;
  
  public int ywf;
  
  public static final MethodHandle[] xcuv = new MethodHandle[(0x86DE0B7B & 0x86DE0B7B | 0x24) & 0x382061F4];
  
  public dr(zv paramzv) {
    // Byte code:
    //   0: goto -> 273
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   14: aload_2
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   25: invokespecial <init> : (Ljava/lang/String;)V
    //   28: aload_0
    //   29: bipush #11
    //   31: putfield egl : I
    //   34: aload_0
    //   35: bipush #6
    //   37: putfield zhe : I
    //   40: aload_0
    //   41: bipush #40
    //   43: putfield nxa : I
    //   46: aload_0
    //   47: bipush #8
    //   49: putfield dzx : I
    //   52: aload_0
    //   53: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   58: checkcast wc
    //   61: putfield af : Lwc;
    //   64: aload_0
    //   65: iconst_0
    //   66: putfield yyo : I
    //   69: aload_0
    //   70: iconst_0
    //   71: putfield czyr : I
    //   74: aload_0
    //   75: iconst_0
    //   76: putfield ywf : I
    //   79: aload_0
    //   80: aload_1
    //   81: putfield edw : Lzv;
    //   84: aload_0
    //   85: aload_1
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   96: checkcast java/util/HashMap
    //   99: putfield vxv : Ljava/util/Map;
    //   102: aload_0
    //   103: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   108: checkcast java/util/ArrayList
    //   111: putfield qnh : Ljava/util/List;
    //   114: <illegal opcode> JNT : ()Lnet/minecraft/class_7922;
    //   119: aload_0
    //   120: <illegal opcode> accept : (Ldr;)Ljava/util/function/Consumer;
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   130: aload_0
    //   131: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   136: <illegal opcode> apply : ()Ljava/util/function/Function;
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Comparator;
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   151: aload_0
    //   152: aload_0
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   163: checkcast java/util/ArrayList
    //   166: putfield orp : Ljava/util/List;
    //   169: aload_0
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   175: ldc 857411962
    //   177: dup
    //   178: imul
    //   179: iconst_0
    //   180: ior
    //   181: ldc -1341124415
    //   183: iand
    //   184: ldc '菹쯹믹￺쏹ퟹ'
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   191: checkcast java/lang/StringBuilder
    //   194: goto -> 197
    //   197: swap
    //   198: ldc -1359829815
    //   200: ldc 1114935419
    //   202: ishl
    //   203: ldc 1207959561
    //   205: ixor
    //   206: dup2
    //   207: if_icmpge -> 411
    //   210: pop
    //   211: dup2
    //   212: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   217: bipush #123
    //   219: isub
    //   220: sipush #198
    //   223: iadd
    //   224: bipush #66
    //   226: isub
    //   227: dup
    //   228: ldc 64512
    //   230: iand
    //   231: bipush #10
    //   233: ishr
    //   234: swap
    //   235: bipush #6
    //   237: ishl
    //   238: ior
    //   239: bipush #78
    //   241: isub
    //   242: i2c
    //   243: dup
    //   244: dup2_x2
    //   245: pop2
    //   246: dup2_x2
    //   247: dup2_x1
    //   248: pop2
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   254: pop
    //   255: ldc_w -1992739532
    //   258: ldc_w 647246586
    //   261: ishl
    //   262: iconst_1
    //   263: ior
    //   264: ldc_w 561005803
    //   267: iand
    //   268: iadd
    //   269: swap
    //   270: goto -> 197
    //   273: goto -> 276
    //   276: aload_0
    //   277: aload_1
    //   278: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   283: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   288: astore_2
    //   289: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   294: checkcast java/lang/StringBuilder
    //   297: ldc_w -823889042
    //   300: ldc_w 1146422008
    //   303: ldc_w 1896887052
    //   306: iadd
    //   307: iadd
    //   308: ldc_w -2075547278
    //   311: ixor
    //   312: ldc_w '뺠㺙ﺖ뺅㺞㺙纘㺙ﺚ㺚ﺌ뺅'
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   320: checkcast java/lang/StringBuilder
    //   323: goto -> 326
    //   326: swap
    //   327: ldc_w 637978108
    //   330: ldc_w -99997016
    //   333: ishl
    //   334: bipush #12
    //   336: ior
    //   337: ldc_w 1362756047
    //   340: iand
    //   341: dup2
    //   342: if_icmpge -> 3
    //   345: pop
    //   346: dup2
    //   347: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   352: sipush #197
    //   355: iadd
    //   356: sipush #176
    //   359: iadd
    //   360: dup
    //   361: ldc_w 49152
    //   364: iand
    //   365: bipush #14
    //   367: ishr
    //   368: swap
    //   369: iconst_2
    //   370: ishl
    //   371: ior
    //   372: sipush #150
    //   375: iadd
    //   376: sipush #160
    //   379: ixor
    //   380: i2c
    //   381: dup
    //   382: dup2_x2
    //   383: pop2
    //   384: dup2_x2
    //   385: dup2_x1
    //   386: pop2
    //   387: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   392: pop
    //   393: ldc_w 1567951554
    //   396: ldc_w -1447933719
    //   399: ishl
    //   400: iconst_1
    //   401: ior
    //   402: ldc_w 363350029
    //   405: iand
    //   406: iadd
    //   407: swap
    //   408: goto -> 326
    //   411: pop2
    //   412: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   417: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   422: aload_0
    //   423: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   428: aload_0
    //   429: <illegal opcode> run : (Ldr;)Ljava/lang/Runnable;
    //   434: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   439: return
  }
  
  public String rnw() {
    // Byte code:
    //   0: goto -> 3
    //   3: ldc_w -1460810017
    //   6: istore_3
    //   7: goto -> 204
    //   10: ldc_w 220368275
    //   13: dup
    //   14: ixor
    //   15: ldc_w 1359253909
    //   18: ixor
    //   19: istore_3
    //   20: goto -> 266
    //   23: ldc_w 931956726
    //   26: ldc_w 371252475
    //   29: imul
    //   30: ldc_w 101130276
    //   33: ior
    //   34: ldc_w 379576429
    //   37: iand
    //   38: istore_3
    //   39: goto -> 343
    //   42: pop2
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   53: iload_2
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   59: ldc_w 147087357
    //   62: ldc_w 1453684421
    //   65: imul
    //   66: iconst_0
    //   67: ior
    //   68: ldc_w -2137915388
    //   71: iand
    //   72: ldc_w 'ƴƼƈǌ¤'
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   80: checkcast java/lang/StringBuilder
    //   83: goto -> 672
    //   86: swap
    //   87: ldc_w 844937573
    //   90: ldc_w -1896768239
    //   93: iand
    //   94: bipush #6
    //   96: ior
    //   97: ldc_w 1034700326
    //   100: iand
    //   101: dup2
    //   102: if_icmpge -> 657
    //   105: pop
    //   106: dup2
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   112: dup
    //   113: ldc_w 65520
    //   116: iand
    //   117: iconst_4
    //   118: ishr
    //   119: swap
    //   120: bipush #12
    //   122: ishl
    //   123: ior
    //   124: dup
    //   125: ldc 64512
    //   127: iand
    //   128: bipush #10
    //   130: ishr
    //   131: swap
    //   132: bipush #6
    //   134: ishl
    //   135: ior
    //   136: dup
    //   137: ldc_w 57344
    //   140: iand
    //   141: bipush #13
    //   143: ishr
    //   144: swap
    //   145: iconst_3
    //   146: ishl
    //   147: ior
    //   148: dup
    //   149: ldc_w 65535
    //   152: iand
    //   153: iconst_0
    //   154: ishr
    //   155: swap
    //   156: bipush #16
    //   158: ishl
    //   159: ior
    //   160: dup
    //   161: ldc_w 65408
    //   164: iand
    //   165: bipush #7
    //   167: ishr
    //   168: swap
    //   169: bipush #9
    //   171: ishl
    //   172: ior
    //   173: i2c
    //   174: dup
    //   175: dup2_x2
    //   176: pop2
    //   177: dup2_x2
    //   178: dup2_x1
    //   179: pop2
    //   180: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   185: pop
    //   186: ldc_w 1406665407
    //   189: ldc_w -1704755648
    //   192: iushr
    //   193: iconst_0
    //   194: ior
    //   195: ldc_w 539195457
    //   198: iand
    //   199: iadd
    //   200: swap
    //   201: goto -> 672
    //   204: aload_0
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;)Lzv;
    //   210: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   215: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   220: aload_0
    //   221: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   231: istore_2
    //   232: astore_1
    //   233: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   238: checkcast java/lang/StringBuilder
    //   241: ldc_w 600261395
    //   244: ldc_w -1754349783
    //   247: iadd
    //   248: ldc_w -1154088388
    //   251: ixor
    //   252: ldc_w '푉ᑎ瑌㑄鑈ᑎ둍ᑎ瑎鑎瑇㑄'
    //   255: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   260: checkcast java/lang/StringBuilder
    //   263: goto -> 23
    //   266: iload_3
    //   267: ldc_w 1934315644
    //   270: ixor
    //   271: ldc_w 56937474
    //   274: isub
    //   275: ldc_w 1254658764
    //   278: isub
    //   279: ldc_w 754559252
    //   282: iadd
    //   283: ldc_w 1124218886
    //   286: ixor
    //   287: ldc_w 1745927090
    //   290: iadd
    //   291: lookupswitch default -> 512, -1439764517 -> 512, -311092660 -> 42, -277532430 -> 691
    //   324: ldc_w -1203889191
    //   327: ldc_w -2048131770
    //   330: iadd
    //   331: ldc_w -2066658272
    //   334: ior
    //   335: ldc_w -724210070
    //   338: iand
    //   339: istore_3
    //   340: goto -> 266
    //   343: iload_3
    //   344: ldc_w 281643011
    //   347: iadd
    //   348: ldc_w 1713987455
    //   351: isub
    //   352: ldc_w 1506817470
    //   355: isub
    //   356: ldc_w 1691502904
    //   359: iadd
    //   360: ldc_w 653946369
    //   363: isub
    //   364: ldc_w 1502204894
    //   367: iadd
    //   368: lookupswitch default -> 86, -29801985 -> 404, 5964646 -> 86, 450434883 -> 554
    //   404: swap
    //   405: ldc_w 1230733891
    //   408: ldc_w -300123202
    //   411: ishl
    //   412: bipush #12
    //   414: ior
    //   415: ldc_w 262302
    //   418: iand
    //   419: dup2
    //   420: if_icmpge -> 10
    //   423: pop
    //   424: dup2
    //   425: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   430: dup
    //   431: ldc_w 65472
    //   434: iand
    //   435: bipush #6
    //   437: ishr
    //   438: swap
    //   439: bipush #10
    //   441: ishl
    //   442: ior
    //   443: sipush #179
    //   446: iadd
    //   447: sipush #250
    //   450: isub
    //   451: sipush #138
    //   454: isub
    //   455: dup
    //   456: ldc_w 65408
    //   459: iand
    //   460: bipush #7
    //   462: ishr
    //   463: swap
    //   464: bipush #9
    //   466: ishl
    //   467: ior
    //   468: i2c
    //   469: dup
    //   470: dup2_x2
    //   471: pop2
    //   472: dup2_x2
    //   473: dup2_x1
    //   474: pop2
    //   475: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   480: pop
    //   481: ldc_w 1706336163
    //   484: ldc_w 612134971
    //   487: iand
    //   488: ldc_w 607391778
    //   491: ixor
    //   492: iadd
    //   493: swap
    //   494: goto -> 23
    //   497: ldc_w -409908141
    //   500: ldc_w -1959722111
    //   503: iushr
    //   504: ldc_w 1097847617
    //   507: ixor
    //   508: istore_3
    //   509: goto -> 343
    //   512: pop2
    //   513: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   518: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   523: aload_1
    //   524: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   529: ldc_w -938669298
    //   532: ldc_w 1460550559
    //   535: ishr
    //   536: iconst_0
    //   537: ior
    //   538: iconst_0
    //   539: iand
    //   540: ldc_w '⼀㄀'
    //   543: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   548: checkcast java/lang/StringBuilder
    //   551: goto -> 497
    //   554: swap
    //   555: ldc_w 1720818378
    //   558: ldc_w -140945661
    //   561: ishr
    //   562: ldc_w 215102299
    //   565: ixor
    //   566: dup2
    //   567: if_icmpge -> 324
    //   570: pop
    //   571: dup2
    //   572: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   577: dup
    //   578: ldc_w 65024
    //   581: iand
    //   582: bipush #9
    //   584: ishr
    //   585: swap
    //   586: bipush #7
    //   588: ishl
    //   589: ior
    //   590: dup
    //   591: iconst_0
    //   592: iand
    //   593: bipush #16
    //   595: ishr
    //   596: swap
    //   597: iconst_0
    //   598: ishl
    //   599: ior
    //   600: dup
    //   601: ldc_w 32768
    //   604: iand
    //   605: bipush #15
    //   607: ishr
    //   608: swap
    //   609: iconst_1
    //   610: ishl
    //   611: ior
    //   612: dup
    //   613: ldc_w 49152
    //   616: iand
    //   617: bipush #14
    //   619: ishr
    //   620: swap
    //   621: iconst_2
    //   622: ishl
    //   623: ior
    //   624: sipush #156
    //   627: isub
    //   628: i2c
    //   629: dup
    //   630: dup2_x2
    //   631: pop2
    //   632: dup2_x2
    //   633: dup2_x1
    //   634: pop2
    //   635: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   640: pop
    //   641: ldc_w -1436711442
    //   644: ldc_w -1668902704
    //   647: ishl
    //   648: ldc_w -2047999999
    //   651: ixor
    //   652: iadd
    //   653: swap
    //   654: goto -> 497
    //   657: ldc_w -1288683581
    //   660: ldc_w 142023342
    //   663: ishr
    //   664: ldc_w 1764728764
    //   667: ixor
    //   668: istore_3
    //   669: goto -> 266
    //   672: ldc_w 701121973
    //   675: ldc_w -1179224595
    //   678: iadd
    //   679: ldc_w 405364875
    //   682: ior
    //   683: ldc_w 477848027
    //   686: iand
    //   687: istore_3
    //   688: goto -> 343
    //   691: pop2
    //   692: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   697: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   702: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   707: areturn
  }
  
  public int rvj() {
    return 580;
  }
  
  public int hc() {
    return 500;
  }
  
  public void pn(mv parammv, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, float paramFloat) {
    // Byte code:
    //   0: goto -> 1504
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   9: goto -> 3274
    //   12: pop2
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   18: iload #14
    //   20: iload #12
    //   22: iconst_2
    //   23: idiv
    //   24: iadd
    //   25: i2d
    //   26: dload #17
    //   28: ldc2_w 2.0
    //   31: ddiv
    //   32: dsub
    //   33: iload #11
    //   35: bipush #8
    //   37: iadd
    //   38: i2d
    //   39: <illegal opcode> JNT : ()Lpw;
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   49: pop2
    //   50: aload_0
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   56: iconst_1
    //   57: if_icmpne -> 1484
    //   60: aload_0
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   66: goto -> 1832
    //   69: iload #49
    //   71: ldc_w 11995038
    //   74: iadd
    //   75: ldc_w 1430179396
    //   78: isub
    //   79: ldc_w 2024221465
    //   82: isub
    //   83: ldc_w 896181806
    //   86: iadd
    //   87: ldc_w 1741988463
    //   90: ixor
    //   91: ldc_w 508073951
    //   94: ixor
    //   95: lookupswitch default -> 2378, -1161803152 -> 558, -801852369 -> 2378, -319682845 -> 1532
    //   128: iload #45
    //   130: ifeq -> 2778
    //   133: aload_0
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   139: aload #44
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   151: checkcast pw
    //   154: astore #47
    //   156: aload_1
    //   157: iconst_0
    //   158: iconst_0
    //   159: iconst_0
    //   160: sipush #200
    //   163: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   168: checkcast pw
    //   171: iload #42
    //   173: bipush #40
    //   175: iadd
    //   176: bipush #14
    //   178: isub
    //   179: i2d
    //   180: iload #43
    //   182: iconst_2
    //   183: iadd
    //   184: i2d
    //   185: iload #42
    //   187: bipush #40
    //   189: iadd
    //   190: iconst_2
    //   191: isub
    //   192: i2d
    //   193: iload #43
    //   195: bipush #14
    //   197: iadd
    //   198: i2d
    //   199: ldc2_w 3.0
    //   202: ldc2_w 3.0
    //   205: ldc2_w 3.0
    //   208: ldc2_w 3.0
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   216: aload_1
    //   217: aload #47
    //   219: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   224: aload #47
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   231: aload #47
    //   233: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   238: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   243: checkcast pw
    //   246: iload #42
    //   248: bipush #40
    //   250: iadd
    //   251: bipush #13
    //   253: isub
    //   254: i2d
    //   255: iload #43
    //   257: iconst_3
    //   258: iadd
    //   259: i2d
    //   260: iload #42
    //   262: bipush #40
    //   264: iadd
    //   265: iconst_3
    //   266: isub
    //   267: i2d
    //   268: iload #43
    //   270: bipush #13
    //   272: iadd
    //   273: i2d
    //   274: ldc2_w 2.0
    //   277: ldc2_w 2.0
    //   280: ldc2_w 2.0
    //   283: ldc2_w 2.0
    //   286: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   291: goto -> 2778
    //   294: istore #28
    //   296: iload #9
    //   298: bipush #40
    //   300: isub
    //   301: istore #29
    //   303: iload #10
    //   305: iload #28
    //   307: aload_0
    //   308: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   313: isub
    //   314: isub
    //   315: bipush #75
    //   317: isub
    //   318: istore #30
    //   320: aload_1
    //   321: bipush #25
    //   323: bipush #25
    //   325: bipush #30
    //   327: sipush #255
    //   330: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   335: checkcast pw
    //   338: iload #27
    //   340: i2d
    //   341: iload #28
    //   343: i2d
    //   344: iload #27
    //   346: iload #29
    //   348: iadd
    //   349: i2d
    //   350: iload #28
    //   352: iload #30
    //   354: iadd
    //   355: i2d
    //   356: ldc2_w 5.0
    //   359: ldc2_w 5.0
    //   362: ldc2_w 5.0
    //   365: ldc2_w 5.0
    //   368: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   373: aload_0
    //   374: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   379: ifne -> 3
    //   382: aload_0
    //   383: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   388: goto -> 3274
    //   391: swap
    //   392: ldc_w -936500940
    //   395: dup
    //   396: ishl
    //   397: ldc_w 322961412
    //   400: ixor
    //   401: dup2
    //   402: if_icmpge -> 1412
    //   405: pop
    //   406: dup2
    //   407: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   412: dup
    //   413: ldc_w 65534
    //   416: iand
    //   417: iconst_1
    //   418: ishr
    //   419: swap
    //   420: bipush #15
    //   422: ishl
    //   423: ior
    //   424: sipush #198
    //   427: isub
    //   428: bipush #50
    //   430: isub
    //   431: bipush #83
    //   433: ixor
    //   434: bipush #58
    //   436: isub
    //   437: i2c
    //   438: dup
    //   439: dup2_x2
    //   440: pop2
    //   441: dup2_x2
    //   442: dup2_x1
    //   443: pop2
    //   444: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   449: pop
    //   450: ldc_w -551826230
    //   453: ldc_w 1723133896
    //   456: isub
    //   457: iconst_1
    //   458: ior
    //   459: ldc_w 109650481
    //   462: iand
    //   463: iadd
    //   464: swap
    //   465: goto -> 1585
    //   468: astore #39
    //   470: aload_1
    //   471: aload #39
    //   473: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   478: dstore #40
    //   480: aload_1
    //   481: aload #39
    //   483: iload #27
    //   485: iload #29
    //   487: iconst_2
    //   488: idiv
    //   489: iadd
    //   490: i2d
    //   491: dload #40
    //   493: ldc2_w 2.0
    //   496: ddiv
    //   497: dsub
    //   498: iload #28
    //   500: iload #30
    //   502: iconst_2
    //   503: idiv
    //   504: iadd
    //   505: bipush #10
    //   507: isub
    //   508: i2d
    //   509: sipush #150
    //   512: sipush #150
    //   515: sipush #150
    //   518: sipush #200
    //   521: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   526: checkcast pw
    //   529: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   534: pop2
    //   535: goto -> 1178
    //   538: ldc_w -535416087
    //   541: ldc_w 144865456
    //   544: isub
    //   545: ldc_w 740584193
    //   548: ior
    //   549: ldc_w 1042705155
    //   552: iand
    //   553: istore #49
    //   555: goto -> 1621
    //   558: pop2
    //   559: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   564: aload_0
    //   565: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   570: iload #42
    //   572: iload #39
    //   574: iload #40
    //   576: iload #41
    //   578: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   583: aload_0
    //   584: aload_1
    //   585: ldc_w -600137264
    //   588: dup
    //   589: ishr
    //   590: sipush #-9158
    //   593: ixor
    //   594: ldc_w '⇩ラ㝩㇩㋩㙩'
    //   597: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   602: checkcast java/lang/StringBuilder
    //   605: goto -> 2735
    //   608: astore #16
    //   610: aload_1
    //   611: aload #16
    //   613: iload #14
    //   615: i2d
    //   616: iload #11
    //   618: i2d
    //   619: iload #14
    //   621: iload #12
    //   623: iadd
    //   624: i2d
    //   625: iload #11
    //   627: iload #13
    //   629: iadd
    //   630: i2d
    //   631: ldc2_w 5.0
    //   634: ldc2_w 5.0
    //   637: ldc2_w 5.0
    //   640: ldc2_w 5.0
    //   643: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   648: aload_1
    //   649: ldc_w -1229328284
    //   652: ldc_w 1328029635
    //   655: imul
    //   656: ldc_w 526268460
    //   659: ixor
    //   660: ldc_w 'ŰǄǄôŀǈǼƸ'
    //   663: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   668: checkcast java/lang/StringBuilder
    //   671: goto -> 1916
    //   674: aload_0
    //   675: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   680: istore #9
    //   682: aload_0
    //   683: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   688: istore #10
    //   690: aload_0
    //   691: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   696: bipush #40
    //   698: iadd
    //   699: istore #11
    //   701: sipush #150
    //   704: istore #12
    //   706: bipush #30
    //   708: istore #13
    //   710: aload_0
    //   711: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   716: bipush #20
    //   718: iadd
    //   719: istore #14
    //   721: iload #14
    //   723: iload #12
    //   725: iadd
    //   726: bipush #10
    //   728: iadd
    //   729: istore #15
    //   731: aload_0
    //   732: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   737: ifne -> 1601
    //   740: aload_0
    //   741: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   746: goto -> 608
    //   749: ldc_w 746217001
    //   752: ldc_w -1647681796
    //   755: ishl
    //   756: ldc_w 1216967066
    //   759: ixor
    //   760: istore #49
    //   762: goto -> 2262
    //   765: ldc_w 162282453
    //   768: ldc_w -539262852
    //   771: iushr
    //   772: ldc_w -2099795462
    //   775: ior
    //   776: ldc_w -287313926
    //   779: iand
    //   780: istore #49
    //   782: goto -> 3294
    //   785: aload_1
    //   786: aload #46
    //   788: iload #42
    //   790: i2d
    //   791: iload #43
    //   793: i2d
    //   794: iload #42
    //   796: bipush #40
    //   798: iadd
    //   799: i2d
    //   800: iload #43
    //   802: bipush #40
    //   804: iadd
    //   805: i2d
    //   806: ldc2_w 4.0
    //   809: ldc2_w 4.0
    //   812: ldc2_w 4.0
    //   815: ldc2_w 4.0
    //   818: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   823: aload_1
    //   824: aload #44
    //   826: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   831: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   836: checkcast net/minecraft/class_1799
    //   839: iload #42
    //   841: iload #43
    //   843: bipush #40
    //   845: fconst_2
    //   846: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIIF)V
    //   851: iload #6
    //   853: iload #42
    //   855: if_icmplt -> 3364
    //   858: iload #6
    //   860: iload #42
    //   862: bipush #40
    //   864: iadd
    //   865: if_icmpgt -> 3364
    //   868: iload #7
    //   870: iload #43
    //   872: if_icmplt -> 3364
    //   875: iload #7
    //   877: iload #43
    //   879: bipush #40
    //   881: iadd
    //   882: if_icmpgt -> 3364
    //   885: aload_1
    //   886: sipush #200
    //   889: iconst_1
    //   890: <illegal opcode> JNT : (II)Lpw;
    //   895: iload #42
    //   897: i2d
    //   898: iload #43
    //   900: i2d
    //   901: iload #42
    //   903: bipush #40
    //   905: iadd
    //   906: i2d
    //   907: iload #43
    //   909: bipush #40
    //   911: iadd
    //   912: i2d
    //   913: ldc2_w 4.0
    //   916: ldc2_w 4.0
    //   919: ldc2_w 4.0
    //   922: ldc2_w 4.0
    //   925: dconst_1
    //   926: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDDD)V
    //   931: goto -> 3364
    //   934: aload #31
    //   936: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   941: ifeq -> 1178
    //   944: aload_0
    //   945: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   950: ifne -> 765
    //   953: ldc_w -2070113323
    //   956: ldc_w 91426114
    //   959: iushr
    //   960: ldc_w 556213493
    //   963: ixor
    //   964: ldc_w '殄궄྄ꦄ궄鎄떄྄鮄궄름ꮄ鞄'
    //   967: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   972: checkcast java/lang/StringBuilder
    //   975: goto -> 2480
    //   978: swap
    //   979: ldc_w -975158998
    //   982: ldc_w -1655420820
    //   985: ixor
    //   986: bipush #16
    //   988: ior
    //   989: ldc_w -2113748840
    //   992: iand
    //   993: dup2
    //   994: if_icmpge -> 1680
    //   997: pop
    //   998: dup2
    //   999: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1004: dup
    //   1005: ldc_w 65408
    //   1008: iand
    //   1009: bipush #7
    //   1011: ishr
    //   1012: swap
    //   1013: bipush #9
    //   1015: ishl
    //   1016: ior
    //   1017: dup
    //   1018: ldc_w 57344
    //   1021: iand
    //   1022: bipush #13
    //   1024: ishr
    //   1025: swap
    //   1026: iconst_3
    //   1027: ishl
    //   1028: ior
    //   1029: dup
    //   1030: ldc_w 65024
    //   1033: iand
    //   1034: bipush #9
    //   1036: ishr
    //   1037: swap
    //   1038: bipush #7
    //   1040: ishl
    //   1041: ior
    //   1042: sipush #199
    //   1045: ixor
    //   1046: bipush #101
    //   1048: isub
    //   1049: i2c
    //   1050: dup
    //   1051: dup2_x2
    //   1052: pop2
    //   1053: dup2_x2
    //   1054: dup2_x1
    //   1055: pop2
    //   1056: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1061: pop
    //   1062: ldc_w 473364958
    //   1065: dup
    //   1066: imul
    //   1067: ldc_w -309748603
    //   1070: ixor
    //   1071: iadd
    //   1072: swap
    //   1073: goto -> 2226
    //   1076: ldc_w -1685772793
    //   1079: ldc_w 1767846391
    //   1082: iushr
    //   1083: ldc_w -837315039
    //   1086: ixor
    //   1087: istore #49
    //   1089: goto -> 2262
    //   1092: ldc_w -2050487876
    //   1095: ldc_w -1976223308
    //   1098: imul
    //   1099: ldc_w -839192668
    //   1102: ixor
    //   1103: istore #49
    //   1105: goto -> 1431
    //   1108: swap
    //   1109: ldc_w -234541558
    //   1112: ldc_w -1053256015
    //   1115: iushr
    //   1116: sipush #30987
    //   1119: ixor
    //   1120: dup2
    //   1121: if_icmpge -> 3199
    //   1124: pop
    //   1125: dup2
    //   1126: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1131: sipush #197
    //   1134: ixor
    //   1135: sipush #186
    //   1138: isub
    //   1139: bipush #120
    //   1141: iadd
    //   1142: sipush #250
    //   1145: ixor
    //   1146: bipush #22
    //   1148: iadd
    //   1149: i2c
    //   1150: dup
    //   1151: dup2_x2
    //   1152: pop2
    //   1153: dup2_x2
    //   1154: dup2_x1
    //   1155: pop2
    //   1156: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1161: pop
    //   1162: ldc_w -138572932
    //   1165: ldc_w -1598850498
    //   1168: ixor
    //   1169: ldc_w 1460597059
    //   1172: ixor
    //   1173: iadd
    //   1174: swap
    //   1175: goto -> 538
    //   1178: aload_0
    //   1179: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1184: iload #10
    //   1186: iadd
    //   1187: bipush #45
    //   1189: isub
    //   1190: istore #39
    //   1192: bipush #100
    //   1194: istore #40
    //   1196: bipush #30
    //   1198: istore #41
    //   1200: aload_0
    //   1201: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1206: iload #9
    //   1208: iadd
    //   1209: iload #40
    //   1211: isub
    //   1212: bipush #20
    //   1214: isub
    //   1215: istore #42
    //   1217: iload #42
    //   1219: iload #40
    //   1221: isub
    //   1222: bipush #10
    //   1224: isub
    //   1225: istore #43
    //   1227: iload #43
    //   1229: iload #40
    //   1231: isub
    //   1232: bipush #10
    //   1234: isub
    //   1235: istore #44
    //   1237: aload_0
    //   1238: aload_1
    //   1239: ldc_w 1723881368
    //   1242: ldc_w 791171312
    //   1245: ishr
    //   1246: iconst_0
    //   1247: ior
    //   1248: ldc_w -1751545562
    //   1251: iand
    //   1252: ldc_w 'ά΀ζΈ'
    //   1255: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1260: checkcast java/lang/StringBuilder
    //   1263: goto -> 1585
    //   1266: iload #49
    //   1268: ldc_w 1643582253
    //   1271: isub
    //   1272: ldc_w 1687582659
    //   1275: ixor
    //   1276: ldc_w 447900643
    //   1279: ixor
    //   1280: ldc_w 1292363935
    //   1283: isub
    //   1284: ldc_w 1012145607
    //   1287: isub
    //   1288: ldc_w 1476411245
    //   1291: iadd
    //   1292: lookupswitch default -> 785, -411373950 -> 3101, 1791074886 -> 128, 2051103495 -> 785
    //   1328: fstore #40
    //   1330: ldc_w 40.0
    //   1333: iload #39
    //   1335: i2f
    //   1336: ldc_w 6.0
    //   1339: iload #33
    //   1341: i2f
    //   1342: fdiv
    //   1343: fmul
    //   1344: <illegal opcode> JNT : (FF)F
    //   1349: fstore #41
    //   1351: iload #38
    //   1353: iload #39
    //   1355: i2f
    //   1356: fload #41
    //   1358: fsub
    //   1359: fload #40
    //   1361: fmul
    //   1362: f2i
    //   1363: iadd
    //   1364: istore #42
    //   1366: aload_1
    //   1367: aload_0
    //   1368: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   1373: iload #37
    //   1375: i2d
    //   1376: iload #42
    //   1378: i2d
    //   1379: iload #37
    //   1381: iload #36
    //   1383: iadd
    //   1384: i2d
    //   1385: iload #42
    //   1387: i2f
    //   1388: fload #41
    //   1390: fadd
    //   1391: f2d
    //   1392: ldc2_w 3.0
    //   1395: ldc2_w 3.0
    //   1398: ldc2_w 3.0
    //   1401: ldc2_w 3.0
    //   1404: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   1409: goto -> 2349
    //   1412: ldc_w -1892058434
    //   1415: dup
    //   1416: swap
    //   1417: isub
    //   1418: ldc_w 1528875857
    //   1421: ior
    //   1422: ldc_w 2067648373
    //   1425: iand
    //   1426: istore #49
    //   1428: goto -> 69
    //   1431: iload #49
    //   1433: ldc_w 63334716
    //   1436: iadd
    //   1437: ldc_w 868640493
    //   1440: ixor
    //   1441: ldc_w 1479689486
    //   1444: ixor
    //   1445: ldc_w 723554907
    //   1448: iadd
    //   1449: ldc_w 505282257
    //   1452: isub
    //   1453: ldc_w 874478956
    //   1456: iadd
    //   1457: lookupswitch default -> 2769, -1776551895 -> 2769, 2124493426 -> 3190
    //   1484: bipush #50
    //   1486: bipush #50
    //   1488: bipush #55
    //   1490: sipush #255
    //   1493: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1498: checkcast pw
    //   1501: goto -> 1832
    //   1504: ldc_w -569339460
    //   1507: istore #49
    //   1509: goto -> 674
    //   1512: ldc_w 1196004279
    //   1515: ldc_w 614178410
    //   1518: ishr
    //   1519: ldc_w 1111500307
    //   1522: ior
    //   1523: ldc_w -413782245
    //   1526: iand
    //   1527: istore #49
    //   1529: goto -> 3294
    //   1532: pop2
    //   1533: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1538: <illegal opcode> JNT : ()Lpw;
    //   1543: iload #43
    //   1545: iload #39
    //   1547: iload #40
    //   1549: iload #41
    //   1551: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   1556: aload_0
    //   1557: aload_1
    //   1558: ldc_w -197861218
    //   1561: ldc_w 327260662
    //   1564: iand
    //   1565: iconst_0
    //   1566: ior
    //   1567: ldc_w -1518454423
    //   1570: iand
    //   1571: ldc_w 'ǜ+26-Ƿǖ++'
    //   1574: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1579: checkcast java/lang/StringBuilder
    //   1582: goto -> 538
    //   1585: ldc_w 1397644714
    //   1588: ldc_w 123509628
    //   1591: ishl
    //   1592: ldc_w -1775696197
    //   1595: ixor
    //   1596: istore #49
    //   1598: goto -> 1621
    //   1601: bipush #50
    //   1603: bipush #50
    //   1605: bipush #55
    //   1607: sipush #255
    //   1610: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1615: checkcast pw
    //   1618: goto -> 608
    //   1621: iload #49
    //   1623: ldc_w 1036661301
    //   1626: ixor
    //   1627: ldc_w 1886525365
    //   1630: iadd
    //   1631: ldc_w 282561640
    //   1634: ixor
    //   1635: ldc_w 1114922698
    //   1638: iadd
    //   1639: ldc_w 880916284
    //   1642: ixor
    //   1643: ldc_w 1349565349
    //   1646: ixor
    //   1647: lookupswitch default -> 1108, -1039181870 -> 1108, -905571732 -> 391, 2051320746 -> 3009
    //   1680: ldc_w 969562705
    //   1683: ldc_w -1370253980
    //   1686: ishl
    //   1687: ldc_w 1380194659
    //   1690: ior
    //   1691: ldc_w 1927076835
    //   1694: iand
    //   1695: istore #49
    //   1697: goto -> 1431
    //   1700: istore #32
    //   1702: aload #31
    //   1704: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1709: i2d
    //   1710: ldc2_w 11.0
    //   1713: ddiv
    //   1714: <illegal opcode> JNT : (D)D
    //   1719: d2i
    //   1720: istore #33
    //   1722: bipush #48
    //   1724: istore #34
    //   1726: iconst_0
    //   1727: iload #33
    //   1729: bipush #6
    //   1731: isub
    //   1732: <illegal opcode> JNT : (II)I
    //   1737: istore #35
    //   1739: aload_0
    //   1740: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1745: ifne -> 1076
    //   1748: aload_0
    //   1749: aload_0
    //   1750: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1755: iload #35
    //   1757: <illegal opcode> JNT : (II)I
    //   1762: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1767: aload_0
    //   1768: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1773: istore #32
    //   1775: goto -> 749
    //   1778: iload #49
    //   1780: ldc_w 425424325
    //   1783: ixor
    //   1784: ldc_w 2053877463
    //   1787: iadd
    //   1788: ldc_w 836547731
    //   1791: ixor
    //   1792: ldc_w 1944231954
    //   1795: ixor
    //   1796: ldc_w 1016625021
    //   1799: isub
    //   1800: ldc_w 1458907257
    //   1803: iadd
    //   1804: lookupswitch default -> 2113, -1656133625 -> 2113, -1599085758 -> 978
    //   1832: astore #19
    //   1834: aload_1
    //   1835: aload #19
    //   1837: iload #15
    //   1839: i2d
    //   1840: iload #11
    //   1842: i2d
    //   1843: iload #15
    //   1845: iload #12
    //   1847: iadd
    //   1848: i2d
    //   1849: iload #11
    //   1851: iload #13
    //   1853: iadd
    //   1854: i2d
    //   1855: ldc2_w 5.0
    //   1858: ldc2_w 5.0
    //   1861: ldc2_w 5.0
    //   1864: ldc2_w 5.0
    //   1867: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   1872: aload_0
    //   1873: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   1878: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1883: istore #48
    //   1885: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1890: checkcast java/lang/StringBuilder
    //   1893: ldc_w -1922534270
    //   1896: ldc_w 744808831
    //   1899: ishl
    //   1900: iconst_0
    //   1901: ixor
    //   1902: ldc_w '|2'
    //   1905: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1910: checkcast java/lang/StringBuilder
    //   1913: goto -> 2496
    //   1916: swap
    //   1917: ldc_w 1073194769
    //   1920: ldc_w -1027978271
    //   1923: swap
    //   1924: imul
    //   1925: bipush #8
    //   1927: ior
    //   1928: ldc_w -1275066104
    //   1931: iand
    //   1932: dup2
    //   1933: if_icmpge -> 2968
    //   1936: pop
    //   1937: dup2
    //   1938: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1943: bipush #44
    //   1945: ixor
    //   1946: dup
    //   1947: iconst_0
    //   1948: iand
    //   1949: bipush #16
    //   1951: ishr
    //   1952: swap
    //   1953: iconst_0
    //   1954: ishl
    //   1955: ior
    //   1956: sipush #192
    //   1959: ixor
    //   1960: sipush #152
    //   1963: ixor
    //   1964: dup
    //   1965: ldc_w 65532
    //   1968: iand
    //   1969: iconst_2
    //   1970: ishr
    //   1971: swap
    //   1972: bipush #14
    //   1974: ishl
    //   1975: ior
    //   1976: i2c
    //   1977: dup
    //   1978: dup2_x2
    //   1979: pop2
    //   1980: dup2_x2
    //   1981: dup2_x1
    //   1982: pop2
    //   1983: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1988: pop
    //   1989: ldc_w 2121842265
    //   1992: dup
    //   1993: ishr
    //   1994: iconst_1
    //   1995: ior
    //   1996: ldc_w 65078017
    //   1999: iand
    //   2000: iadd
    //   2001: swap
    //   2002: goto -> 1916
    //   2005: fconst_0
    //   2006: goto -> 1328
    //   2009: iload #33
    //   2011: bipush #6
    //   2013: if_icmple -> 2349
    //   2016: bipush #6
    //   2018: istore #36
    //   2020: iload #27
    //   2022: iload #29
    //   2024: iadd
    //   2025: iload #36
    //   2027: isub
    //   2028: iconst_5
    //   2029: isub
    //   2030: istore #37
    //   2032: iload #28
    //   2034: iconst_5
    //   2035: iadd
    //   2036: istore #38
    //   2038: iload #30
    //   2040: bipush #10
    //   2042: isub
    //   2043: istore #39
    //   2045: aload_1
    //   2046: bipush #20
    //   2048: bipush #20
    //   2050: bipush #25
    //   2052: sipush #150
    //   2055: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2060: checkcast pw
    //   2063: iload #37
    //   2065: i2d
    //   2066: iload #38
    //   2068: i2d
    //   2069: iload #37
    //   2071: iload #36
    //   2073: iadd
    //   2074: i2d
    //   2075: iload #38
    //   2077: iload #39
    //   2079: iadd
    //   2080: i2d
    //   2081: ldc2_w 3.0
    //   2084: ldc2_w 3.0
    //   2087: ldc2_w 3.0
    //   2090: ldc2_w 3.0
    //   2093: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   2098: iload #35
    //   2100: ifle -> 2246
    //   2103: iload #32
    //   2105: i2f
    //   2106: iload #35
    //   2108: i2f
    //   2109: fdiv
    //   2110: goto -> 1328
    //   2113: swap
    //   2114: ldc_w -1069527314
    //   2117: dup
    //   2118: ishl
    //   2119: bipush #13
    //   2121: ior
    //   2122: ldc_w 671365037
    //   2125: iand
    //   2126: dup2
    //   2127: if_icmpge -> 1092
    //   2130: pop
    //   2131: dup2
    //   2132: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2137: bipush #125
    //   2139: isub
    //   2140: sipush #249
    //   2143: iadd
    //   2144: dup
    //   2145: ldc_w 65520
    //   2148: iand
    //   2149: iconst_4
    //   2150: ishr
    //   2151: swap
    //   2152: bipush #12
    //   2154: ishl
    //   2155: ior
    //   2156: dup
    //   2157: ldc_w 65504
    //   2160: iand
    //   2161: iconst_5
    //   2162: ishr
    //   2163: swap
    //   2164: bipush #11
    //   2166: ishl
    //   2167: ior
    //   2168: bipush #24
    //   2170: iadd
    //   2171: i2c
    //   2172: dup
    //   2173: dup2_x2
    //   2174: pop2
    //   2175: dup2_x2
    //   2176: dup2_x1
    //   2177: pop2
    //   2178: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2183: pop
    //   2184: ldc_w 22707610
    //   2187: dup
    //   2188: isub
    //   2189: iconst_1
    //   2190: ixor
    //   2191: iadd
    //   2192: swap
    //   2193: goto -> 2480
    //   2196: aload_0
    //   2197: aload_0
    //   2198: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2203: iload #35
    //   2205: <illegal opcode> JNT : (II)I
    //   2210: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   2215: aload_0
    //   2216: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2221: istore #32
    //   2223: goto -> 749
    //   2226: ldc_w 341300237
    //   2229: ldc_w -13748552
    //   2232: ldc_w 892282018
    //   2235: imul
    //   2236: isub
    //   2237: ldc_w -1497017944
    //   2240: ixor
    //   2241: istore #49
    //   2243: goto -> 1778
    //   2246: ldc_w 1730216916
    //   2249: ldc_w 347867641
    //   2252: ishr
    //   2253: ldc_w 547130692
    //   2256: ixor
    //   2257: istore #49
    //   2259: goto -> 3294
    //   2262: iload #49
    //   2264: ldc_w 2071261386
    //   2267: ixor
    //   2268: ldc_w 1816519162
    //   2271: iadd
    //   2272: ldc_w 1399831213
    //   2275: ixor
    //   2276: ldc_w 86837693
    //   2279: isub
    //   2280: ldc_w 82158384
    //   2283: isub
    //   2284: ldc_w 1522117615
    //   2287: iadd
    //   2288: lookupswitch default -> 2009, -1814832919 -> 2009, -1016204675 -> 2196, 127487572 -> 2431
    //   2324: ldc_w 1304666672
    //   2327: ldc_w 1215343220
    //   2330: iushr
    //   2331: sipush #1244
    //   2334: ixor
    //   2335: ldc_w '耎怂䀈ꀂ怂 䀈ꀁ쀂ꀁ쀃ꀁ쀁'
    //   2338: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2343: checkcast java/lang/StringBuilder
    //   2346: goto -> 2226
    //   2349: ldc_w 1977227340
    //   2352: ldc_w 1142465011
    //   2355: iand
    //   2356: ldc_w 36496591
    //   2359: ior
    //   2360: ldc_w -1163071793
    //   2363: iand
    //   2364: istore #49
    //   2366: goto -> 2262
    //   2369: aload_0
    //   2370: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2375: goto -> 1700
    //   2378: pop2
    //   2379: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2384: bipush #70
    //   2386: bipush #40
    //   2388: bipush #40
    //   2390: sipush #255
    //   2393: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2398: checkcast pw
    //   2401: iload #44
    //   2403: iload #39
    //   2405: iload #40
    //   2407: iload #41
    //   2409: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   2414: return
    //   2415: ldc_w -1623558948
    //   2418: ldc_w 1259305737
    //   2421: ior
    //   2422: ldc_w -393269616
    //   2425: ixor
    //   2426: istore #49
    //   2428: goto -> 1266
    //   2431: aload #31
    //   2433: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2438: bipush #66
    //   2440: <illegal opcode> JNT : (II)I
    //   2445: istore #36
    //   2447: iload #32
    //   2449: bipush #11
    //   2451: imul
    //   2452: istore #37
    //   2454: iload #37
    //   2456: iload #36
    //   2458: iadd
    //   2459: aload #31
    //   2461: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2466: <illegal opcode> JNT : (II)I
    //   2471: istore #38
    //   2473: iload #37
    //   2475: istore #39
    //   2477: goto -> 1512
    //   2480: ldc_w -1850657679
    //   2483: ldc_w 617520285
    //   2486: imul
    //   2487: ldc_w 867009595
    //   2490: ixor
    //   2491: istore #49
    //   2493: goto -> 1778
    //   2496: swap
    //   2497: ldc_w -1131914116
    //   2500: ldc_w -1849201832
    //   2503: ishr
    //   2504: iconst_2
    //   2505: ior
    //   2506: bipush #74
    //   2508: iand
    //   2509: dup2
    //   2510: if_icmpge -> 2589
    //   2513: pop
    //   2514: dup2
    //   2515: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2520: dup
    //   2521: ldc_w 32768
    //   2524: iand
    //   2525: bipush #15
    //   2527: ishr
    //   2528: swap
    //   2529: iconst_1
    //   2530: ishl
    //   2531: ior
    //   2532: dup
    //   2533: ldc_w 65535
    //   2536: iand
    //   2537: iconst_0
    //   2538: ishr
    //   2539: swap
    //   2540: bipush #16
    //   2542: ishl
    //   2543: ior
    //   2544: dup
    //   2545: ldc_w 65532
    //   2548: iand
    //   2549: iconst_2
    //   2550: ishr
    //   2551: swap
    //   2552: bipush #14
    //   2554: ishl
    //   2555: ior
    //   2556: bipush #21
    //   2558: ixor
    //   2559: bipush #120
    //   2561: ixor
    //   2562: i2c
    //   2563: dup
    //   2564: dup2_x2
    //   2565: pop2
    //   2566: dup2_x2
    //   2567: dup2_x1
    //   2568: pop2
    //   2569: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2574: pop
    //   2575: ldc_w 27129901
    //   2578: dup
    //   2579: imul
    //   2580: ldc_w -1312213016
    //   2583: ixor
    //   2584: iadd
    //   2585: swap
    //   2586: goto -> 2496
    //   2589: pop2
    //   2590: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2595: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   2600: iload #48
    //   2602: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   2607: ldc_w ')'
    //   2610: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   2615: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2620: astore #20
    //   2622: aload_1
    //   2623: aload #20
    //   2625: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   2630: dstore #21
    //   2632: aload_1
    //   2633: aload #20
    //   2635: iload #15
    //   2637: iload #12
    //   2639: iconst_2
    //   2640: idiv
    //   2641: iadd
    //   2642: i2d
    //   2643: dload #21
    //   2645: ldc2_w 2.0
    //   2648: ddiv
    //   2649: dsub
    //   2650: iload #11
    //   2652: bipush #8
    //   2654: iadd
    //   2655: i2d
    //   2656: <illegal opcode> JNT : ()Lpw;
    //   2661: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   2666: pop2
    //   2667: aload_0
    //   2668: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2673: bipush #20
    //   2675: iadd
    //   2676: istore #23
    //   2678: iload #11
    //   2680: iload #13
    //   2682: iadd
    //   2683: bipush #10
    //   2685: iadd
    //   2686: istore #24
    //   2688: iload #9
    //   2690: bipush #40
    //   2692: isub
    //   2693: istore #25
    //   2695: bipush #30
    //   2697: istore #26
    //   2699: aload_0
    //   2700: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2705: ifne -> 3213
    //   2708: aload_0
    //   2709: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   2714: aload_1
    //   2715: iload #23
    //   2717: i2d
    //   2718: iload #24
    //   2720: i2d
    //   2721: iload #25
    //   2723: i2d
    //   2724: iload #26
    //   2726: i2d
    //   2727: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDD)V
    //   2732: goto -> 3213
    //   2735: ldc_w -152831215
    //   2738: dup
    //   2739: iushr
    //   2740: ldc_w 1643028073
    //   2743: ior
    //   2744: ldc_w 1978637949
    //   2747: iand
    //   2748: istore #49
    //   2750: goto -> 1621
    //   2753: ldc_w 1664455502
    //   2756: ldc_w -1146724634
    //   2759: ishr
    //   2760: ldc_w -740404881
    //   2763: ixor
    //   2764: istore #49
    //   2766: goto -> 3294
    //   2769: pop2
    //   2770: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2775: goto -> 468
    //   2778: ldc_w 839244543
    //   2781: ldc_w 690565892
    //   2784: iand
    //   2785: ldc_w -924205944
    //   2788: ior
    //   2789: ldc_w -906232439
    //   2792: iand
    //   2793: istore #49
    //   2795: goto -> 1266
    //   2798: ldc_w 443197885
    //   2801: ldc_w -102082245
    //   2804: ishl
    //   2805: ldc_w 221413092
    //   2808: ior
    //   2809: ldc_w 792690676
    //   2812: iand
    //   2813: istore #49
    //   2815: goto -> 69
    //   2818: iload #39
    //   2820: iload #38
    //   2822: if_icmpge -> 2753
    //   2825: iload #39
    //   2827: iload #37
    //   2829: isub
    //   2830: bipush #11
    //   2832: idiv
    //   2833: istore #40
    //   2835: iload #39
    //   2837: iload #37
    //   2839: isub
    //   2840: bipush #11
    //   2842: irem
    //   2843: istore #41
    //   2845: iload #27
    //   2847: iconst_5
    //   2848: iadd
    //   2849: iload #41
    //   2851: iload #34
    //   2853: imul
    //   2854: iadd
    //   2855: istore #42
    //   2857: iload #28
    //   2859: iconst_5
    //   2860: iadd
    //   2861: iload #40
    //   2863: iload #34
    //   2865: imul
    //   2866: iadd
    //   2867: istore #43
    //   2869: aload #31
    //   2871: iload #39
    //   2873: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   2878: checkcast az
    //   2881: astore #44
    //   2883: aload_0
    //   2884: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   2889: aload #44
    //   2891: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   2896: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   2901: istore #45
    //   2903: iload #45
    //   2905: ifeq -> 3252
    //   2908: aload_0
    //   2909: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   2914: aload #44
    //   2916: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   2921: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   2926: checkcast pw
    //   2929: astore #47
    //   2931: aload #47
    //   2933: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2938: aload #47
    //   2940: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2945: aload #47
    //   2947: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2952: sipush #150
    //   2955: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2960: checkcast pw
    //   2963: astore #46
    //   2965: goto -> 2415
    //   2968: pop2
    //   2969: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2974: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   2979: dstore #17
    //   2981: aload_1
    //   2982: ldc_w 778823333
    //   2985: ldc_w 1377594686
    //   2988: iushr
    //   2989: iconst_0
    //   2990: ior
    //   2991: ldc_w -1651767251
    //   2994: iand
    //   2995: ldc_w ''
    //   2998: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3003: checkcast java/lang/StringBuilder
    //   3006: goto -> 3107
    //   3009: swap
    //   3010: ldc_w 1534093285
    //   3013: ldc_w 2064144422
    //   3016: ior
    //   3017: ldc_w 2071494625
    //   3020: ixor
    //   3021: dup2
    //   3022: if_icmpge -> 2798
    //   3025: pop
    //   3026: dup2
    //   3027: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3032: sipush #241
    //   3035: isub
    //   3036: sipush #231
    //   3039: iadd
    //   3040: bipush #95
    //   3042: ixor
    //   3043: dup
    //   3044: ldc_w 65535
    //   3047: iand
    //   3048: iconst_0
    //   3049: ishr
    //   3050: swap
    //   3051: bipush #16
    //   3053: ishl
    //   3054: ior
    //   3055: dup
    //   3056: ldc_w 65408
    //   3059: iand
    //   3060: bipush #7
    //   3062: ishr
    //   3063: swap
    //   3064: bipush #9
    //   3066: ishl
    //   3067: ior
    //   3068: i2c
    //   3069: dup
    //   3070: dup2_x2
    //   3071: pop2
    //   3072: dup2_x2
    //   3073: dup2_x1
    //   3074: pop2
    //   3075: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3080: pop
    //   3081: ldc_w -1049000708
    //   3084: ldc_w -539128649
    //   3087: dup
    //   3088: ixor
    //   3089: iadd
    //   3090: iconst_1
    //   3091: ior
    //   3092: ldc_w 738341379
    //   3095: iand
    //   3096: iadd
    //   3097: swap
    //   3098: goto -> 2735
    //   3101: iinc #39, 1
    //   3104: goto -> 1512
    //   3107: swap
    //   3108: ldc_w 1195031412
    //   3111: ldc_w -905132227
    //   3114: dup_x1
    //   3115: ishl
    //   3116: ishl
    //   3117: bipush #8
    //   3119: ior
    //   3120: ldc_w 298975432
    //   3123: iand
    //   3124: dup2
    //   3125: if_icmpge -> 12
    //   3128: pop
    //   3129: dup2
    //   3130: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3135: dup
    //   3136: ldc_w 65520
    //   3139: iand
    //   3140: iconst_4
    //   3141: ishr
    //   3142: swap
    //   3143: bipush #12
    //   3145: ishl
    //   3146: ior
    //   3147: bipush #96
    //   3149: iadd
    //   3150: sipush #245
    //   3153: ixor
    //   3154: sipush #222
    //   3157: iadd
    //   3158: bipush #42
    //   3160: isub
    //   3161: i2c
    //   3162: dup
    //   3163: dup2_x2
    //   3164: pop2
    //   3165: dup2_x2
    //   3166: dup2_x1
    //   3167: pop2
    //   3168: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3173: pop
    //   3174: ldc_w -84211091
    //   3177: ldc_w -1344035275
    //   3180: ishl
    //   3181: ldc_w 1302331393
    //   3184: ixor
    //   3185: iadd
    //   3186: swap
    //   3187: goto -> 3107
    //   3190: pop2
    //   3191: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3196: goto -> 468
    //   3199: ldc_w -1102277814
    //   3202: dup
    //   3203: iushr
    //   3204: ldc_w 1094934036
    //   3207: ixor
    //   3208: istore #49
    //   3210: goto -> 69
    //   3213: aload_0
    //   3214: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   3219: bipush #20
    //   3221: iadd
    //   3222: istore #27
    //   3224: aload_0
    //   3225: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   3230: ifne -> 3244
    //   3233: iload #24
    //   3235: iload #26
    //   3237: iadd
    //   3238: bipush #15
    //   3240: iadd
    //   3241: goto -> 294
    //   3244: iload #24
    //   3246: bipush #15
    //   3248: iadd
    //   3249: goto -> 294
    //   3252: bipush #35
    //   3254: bipush #35
    //   3256: bipush #40
    //   3258: sipush #255
    //   3261: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   3266: checkcast pw
    //   3269: astore #46
    //   3271: goto -> 2415
    //   3274: astore #31
    //   3276: aload_0
    //   3277: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   3282: ifne -> 2369
    //   3285: aload_0
    //   3286: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   3291: goto -> 1700
    //   3294: iload #49
    //   3296: ldc_w 204917093
    //   3299: isub
    //   3300: ldc_w 747504934
    //   3303: isub
    //   3304: ldc_w 474207098
    //   3307: iadd
    //   3308: ldc_w 515725873
    //   3311: iadd
    //   3312: ldc_w 1598173039
    //   3315: isub
    //   3316: ldc_w 1359336811
    //   3319: ixor
    //   3320: lookupswitch default -> 2324, -1835833277 -> 2005, -1269858129 -> 2818, 608789432 -> 934, 1960053952 -> 2324
    //   3364: ldc_w 1351472209
    //   3367: ldc_w -346313354
    //   3370: ixor
    //   3371: ldc_w -1642133
    //   3374: ixor
    //   3375: istore #49
    //   3377: goto -> 1266
  }
  
  public List php() {
    // Byte code:
    //   0: goto -> 151
    //   3: ldc_w -90157322
    //   6: ldc_w -1831502781
    //   9: iadd
    //   10: ldc_w 679633986
    //   13: ior
    //   14: ldc_w 1822319706
    //   17: iand
    //   18: istore #4
    //   20: goto -> 23
    //   23: iload #4
    //   25: ldc_w 1433190838
    //   28: isub
    //   29: ldc_w 1365086567
    //   32: ixor
    //   33: ldc_w 1647435143
    //   36: iadd
    //   37: ldc_w 489723345
    //   40: ixor
    //   41: ldc_w 123853209
    //   44: isub
    //   45: ldc_w 1642264142
    //   48: ixor
    //   49: lookupswitch default -> 76, -2036849704 -> 76, -1881776820 -> 101
    //   76: aload_1
    //   77: areturn
    //   78: goto -> 3
    //   81: ldc_w -1610154018
    //   84: ldc_w -911753067
    //   87: imul
    //   88: ldc_w 106204614
    //   91: ior
    //   92: ldc_w 1448381894
    //   95: iand
    //   96: istore #4
    //   98: goto -> 23
    //   101: aload_2
    //   102: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   107: ifeq -> 81
    //   110: aload_2
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   116: checkcast az
    //   119: astore_3
    //   120: aload_0
    //   121: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   126: aload_3
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   137: ifeq -> 78
    //   140: aload_1
    //   141: aload_3
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   147: pop
    //   148: goto -> 78
    //   151: ldc_w 450373390
    //   154: istore #4
    //   156: goto -> 159
    //   159: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   164: checkcast java/util/ArrayList
    //   167: astore_1
    //   168: aload_0
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   179: astore_2
    //   180: goto -> 3
  }
  
  public boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 1184
    //   3: ldc_w -802295992
    //   6: ldc_w 1020650122
    //   9: isub
    //   10: ldc_w 941778775
    //   13: ixor
    //   14: istore #36
    //   16: goto -> 851
    //   19: aload_0
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   25: iload #6
    //   27: iadd
    //   28: bipush #45
    //   30: isub
    //   31: istore #12
    //   33: bipush #100
    //   35: istore #13
    //   37: bipush #30
    //   39: istore #14
    //   41: aload_0
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   47: iload #5
    //   49: iadd
    //   50: iload #13
    //   52: isub
    //   53: bipush #20
    //   55: isub
    //   56: istore #15
    //   58: iload #15
    //   60: iload #13
    //   62: isub
    //   63: bipush #10
    //   65: isub
    //   66: istore #16
    //   68: iload #16
    //   70: iload #13
    //   72: isub
    //   73: bipush #10
    //   75: isub
    //   76: istore #17
    //   78: aload_0
    //   79: iload_3
    //   80: i2d
    //   81: iload #4
    //   83: i2d
    //   84: iload #15
    //   86: iload #12
    //   88: iload #13
    //   90: iload #14
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   97: ifeq -> 156
    //   100: aload_0
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;)Lzv;
    //   106: aload_0
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   117: checkcast java/util/HashMap
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   125: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   130: checkcast net/minecraft/class_310
    //   133: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   138: checkcast fa
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   146: checkcast vp
    //   149: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   154: iconst_1
    //   155: ireturn
    //   156: ldc_w 1124416826
    //   159: dup
    //   160: ixor
    //   161: ldc_w 472860382
    //   164: ior
    //   165: ldc_w 1026555870
    //   168: iand
    //   169: istore #36
    //   171: goto -> 215
    //   174: iload #7
    //   176: iload #9
    //   178: iadd
    //   179: bipush #10
    //   181: iadd
    //   182: istore #18
    //   184: aload_0
    //   185: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   190: bipush #20
    //   192: iadd
    //   193: istore #19
    //   195: aload_0
    //   196: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   201: ifne -> 315
    //   204: iload #18
    //   206: bipush #30
    //   208: iadd
    //   209: bipush #15
    //   211: iadd
    //   212: goto -> 553
    //   215: iload #36
    //   217: ldc_w 1806100763
    //   220: iadd
    //   221: ldc_w 1497895283
    //   224: iadd
    //   225: ldc_w 641332988
    //   228: iadd
    //   229: ldc_w 759199842
    //   232: ixor
    //   233: ldc_w 2066069616
    //   236: iadd
    //   237: ldc_w 732544404
    //   240: ixor
    //   241: lookupswitch default -> 665, -1902885394 -> 1214, -1892592267 -> 174, 62660174 -> 665
    //   276: aload_0
    //   277: aload #32
    //   279: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lpw;
    //   289: astore #33
    //   291: aload_0
    //   292: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   297: aload #32
    //   299: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   304: aload #33
    //   306: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   311: pop
    //   312: goto -> 1339
    //   315: iload #18
    //   317: bipush #15
    //   319: iadd
    //   320: goto -> 553
    //   323: ldc_w 2052747862
    //   326: ldc_w 1634834567
    //   329: ior
    //   330: ldc_w -302163031
    //   333: ixor
    //   334: istore #36
    //   336: goto -> 215
    //   339: iload #36
    //   341: ldc_w 904961380
    //   344: ixor
    //   345: ldc_w 613731341
    //   348: iadd
    //   349: ldc_w 1919202741
    //   352: iadd
    //   353: ldc_w 1139413661
    //   356: isub
    //   357: ldc_w 897346473
    //   360: iadd
    //   361: ldc_w 275213073
    //   364: ixor
    //   365: lookupswitch default -> 1450, -580199733 -> 1450, 90113249 -> 19
    //   392: istore #24
    //   394: bipush #48
    //   396: istore #25
    //   398: iload #24
    //   400: bipush #11
    //   402: imul
    //   403: istore #26
    //   405: iload_3
    //   406: iload #19
    //   408: isub
    //   409: iconst_5
    //   410: isub
    //   411: istore #27
    //   413: iload #4
    //   415: iload #20
    //   417: isub
    //   418: iconst_5
    //   419: isub
    //   420: istore #28
    //   422: iload #27
    //   424: iload #25
    //   426: idiv
    //   427: istore #29
    //   429: iload #28
    //   431: iload #25
    //   433: idiv
    //   434: istore #30
    //   436: iload #29
    //   438: iflt -> 920
    //   441: iload #29
    //   443: bipush #11
    //   445: if_icmpge -> 920
    //   448: iload #26
    //   450: iload #30
    //   452: bipush #11
    //   454: imul
    //   455: iadd
    //   456: iload #29
    //   458: iadd
    //   459: istore #31
    //   461: iload #31
    //   463: iflt -> 920
    //   466: iload #31
    //   468: aload #23
    //   470: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   475: if_icmpge -> 920
    //   478: aload #23
    //   480: iload #31
    //   482: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   487: checkcast az
    //   490: astore #32
    //   492: aload_1
    //   493: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   498: ifne -> 3
    //   501: aload_0
    //   502: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   507: aload #32
    //   509: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   514: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   519: ifeq -> 1115
    //   522: aload_0
    //   523: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   528: aload #32
    //   530: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   535: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   540: pop
    //   541: goto -> 1339
    //   544: aload_0
    //   545: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   550: goto -> 392
    //   553: istore #20
    //   555: iload #5
    //   557: bipush #40
    //   559: isub
    //   560: istore #21
    //   562: iload #6
    //   564: iload #20
    //   566: aload_0
    //   567: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   572: isub
    //   573: isub
    //   574: bipush #75
    //   576: isub
    //   577: istore #22
    //   579: aload_0
    //   580: iload_3
    //   581: i2d
    //   582: iload #4
    //   584: i2d
    //   585: iload #19
    //   587: iload #20
    //   589: iload #21
    //   591: iload #22
    //   593: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   598: ifeq -> 920
    //   601: aload_0
    //   602: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   607: ifne -> 1323
    //   610: aload_0
    //   611: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   616: goto -> 700
    //   619: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   624: checkcast net/minecraft/class_310
    //   627: aload #34
    //   629: aload #33
    //   631: aload_0
    //   632: aload #32
    //   634: <illegal opcode> accept : (Ldr;Laz;)Ljava/util/function/Consumer;
    //   639: aload_0
    //   640: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   645: checkcast ua
    //   648: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   653: goto -> 1339
    //   656: aload_0
    //   657: aload_1
    //   658: iload_2
    //   659: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)Z
    //   664: ireturn
    //   665: aload_0
    //   666: iload_3
    //   667: i2d
    //   668: iload #4
    //   670: i2d
    //   671: iload #17
    //   673: iload #12
    //   675: iload #13
    //   677: iload #14
    //   679: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   684: ifeq -> 720
    //   687: aload_0
    //   688: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   693: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   698: iconst_1
    //   699: ireturn
    //   700: astore #23
    //   702: aload_0
    //   703: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   708: ifne -> 544
    //   711: aload_0
    //   712: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   717: goto -> 392
    //   720: ldc_w 1439703501
    //   723: ldc_w 386323692
    //   726: ior
    //   727: ldc_w 1323082596
    //   730: ixor
    //   731: istore #36
    //   733: goto -> 215
    //   736: aload_0
    //   737: aload_1
    //   738: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   743: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   748: istore_3
    //   749: aload_0
    //   750: aload_1
    //   751: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   756: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   761: istore #4
    //   763: aload_0
    //   764: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   769: istore #5
    //   771: aload_0
    //   772: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   777: istore #6
    //   779: aload_0
    //   780: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   785: bipush #40
    //   787: iadd
    //   788: istore #7
    //   790: sipush #150
    //   793: istore #8
    //   795: bipush #30
    //   797: istore #9
    //   799: aload_0
    //   800: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   805: bipush #20
    //   807: iadd
    //   808: istore #10
    //   810: iload #10
    //   812: iload #8
    //   814: iadd
    //   815: bipush #10
    //   817: iadd
    //   818: istore #11
    //   820: aload_0
    //   821: iload_3
    //   822: i2d
    //   823: iload #4
    //   825: i2d
    //   826: iload #10
    //   828: iload #7
    //   830: iload #8
    //   832: iload #9
    //   834: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   839: ifeq -> 1194
    //   842: aload_0
    //   843: iconst_0
    //   844: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   849: iconst_1
    //   850: ireturn
    //   851: iload #36
    //   853: ldc_w 399178005
    //   856: isub
    //   857: ldc_w 2042934555
    //   860: iadd
    //   861: ldc_w 595970274
    //   864: ixor
    //   865: ldc_w 883400767
    //   868: isub
    //   869: ldc_w 702695380
    //   872: ixor
    //   873: ldc_w 1098997471
    //   876: isub
    //   877: lookupswitch default -> 1192, -1842959813 -> 1036, -431276252 -> 1192, 996390494 -> 276, 1909252767 -> 938
    //   920: ldc_w -218448391
    //   923: dup
    //   924: ior
    //   925: ldc_w 386154609
    //   928: ior
    //   929: ldc_w 1467346549
    //   932: iand
    //   933: istore #36
    //   935: goto -> 1131
    //   938: aload_0
    //   939: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   944: aload #32
    //   946: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   951: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   956: checkcast pw
    //   959: astore #33
    //   961: aload #32
    //   963: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   968: astore #34
    //   970: aload #34
    //   972: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   977: bipush #20
    //   979: if_icmple -> 619
    //   982: aload #34
    //   984: iconst_0
    //   985: bipush #17
    //   987: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/String;
    //   992: astore #35
    //   994: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   999: checkcast java/lang/StringBuilder
    //   1002: aload #35
    //   1004: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1009: ldc_w -1706813614
    //   1012: ldc_w -240972025
    //   1015: ior
    //   1016: iconst_0
    //   1017: ior
    //   1018: ldc_w 68722728
    //   1021: iand
    //   1022: ldc_w '⋀⋀⋀'
    //   1025: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1030: checkcast java/lang/StringBuilder
    //   1033: goto -> 1355
    //   1036: aload_1
    //   1037: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1042: iconst_1
    //   1043: if_icmpne -> 1339
    //   1046: aload_0
    //   1047: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   1052: aload #32
    //   1054: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   1059: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1064: ifne -> 1286
    //   1067: aload_0
    //   1068: aload #32
    //   1070: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   1075: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lpw;
    //   1080: astore #33
    //   1082: aload_0
    //   1083: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   1088: aload #32
    //   1090: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1299;
    //   1095: aload #33
    //   1097: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1102: pop
    //   1103: goto -> 1286
    //   1106: aload_0
    //   1107: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   1112: goto -> 700
    //   1115: ldc_w 1735369367
    //   1118: ldc_w -641717526
    //   1121: imul
    //   1122: ldc_w -2067391550
    //   1125: ixor
    //   1126: istore #36
    //   1128: goto -> 851
    //   1131: iload #36
    //   1133: ldc_w 1052636168
    //   1136: iadd
    //   1137: ldc_w 1250733215
    //   1140: ixor
    //   1141: ldc_w 1302904618
    //   1144: isub
    //   1145: ldc_w 341659382
    //   1148: iadd
    //   1149: ldc_w 1041427533
    //   1152: isub
    //   1153: ldc_w 1079442304
    //   1156: iadd
    //   1157: lookupswitch default -> 656, -1514738715 -> 656, 259560818 -> 1106
    //   1184: ldc_w 1579417912
    //   1187: istore #36
    //   1189: goto -> 736
    //   1192: iconst_1
    //   1193: ireturn
    //   1194: ldc_w -1224684066
    //   1197: ldc_w -548501410
    //   1200: iadd
    //   1201: ldc_w 1899039296
    //   1204: ior
    //   1205: ldc_w 1911646824
    //   1208: iand
    //   1209: istore #36
    //   1211: goto -> 339
    //   1214: aload_0
    //   1215: iload_3
    //   1216: i2d
    //   1217: iload #4
    //   1219: i2d
    //   1220: iload #16
    //   1222: iload #12
    //   1224: iload #13
    //   1226: iload #14
    //   1228: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   1233: ifeq -> 323
    //   1236: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1241: checkcast net/minecraft/class_310
    //   1244: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1249: checkcast fa
    //   1252: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1257: checkcast vp
    //   1260: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1265: iconst_1
    //   1266: ireturn
    //   1267: ldc_w -1223694454
    //   1270: ldc_w -849714168
    //   1273: dup2
    //   1274: ishr
    //   1275: iadd
    //   1276: isub
    //   1277: ldc_w 1352825821
    //   1280: ixor
    //   1281: istore #36
    //   1283: goto -> 339
    //   1286: ldc_w 2056443696
    //   1289: ldc_w -1437494437
    //   1292: ishr
    //   1293: ldc_w -1965247990
    //   1296: ixor
    //   1297: istore #36
    //   1299: goto -> 851
    //   1302: pop2
    //   1303: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1308: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1313: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1318: astore #34
    //   1320: goto -> 619
    //   1323: ldc_w -1292005401
    //   1326: ldc_w -1071171405
    //   1329: imul
    //   1330: ldc_w 79839329
    //   1333: ixor
    //   1334: istore #36
    //   1336: goto -> 1131
    //   1339: ldc_w -695099973
    //   1342: ldc_w -209106171
    //   1345: imul
    //   1346: ldc_w 997796681
    //   1349: ixor
    //   1350: istore #36
    //   1352: goto -> 851
    //   1355: swap
    //   1356: ldc_w 662033202
    //   1359: ldc_w 1611063895
    //   1362: iand
    //   1363: ldc_w 537182737
    //   1366: ixor
    //   1367: dup2
    //   1368: if_icmpge -> 1302
    //   1371: pop
    //   1372: dup2
    //   1373: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1378: dup
    //   1379: ldc_w 65408
    //   1382: iand
    //   1383: bipush #7
    //   1385: ishr
    //   1386: swap
    //   1387: bipush #9
    //   1389: ishl
    //   1390: ior
    //   1391: bipush #25
    //   1393: isub
    //   1394: dup
    //   1395: ldc_w 61440
    //   1398: iand
    //   1399: bipush #12
    //   1401: ishr
    //   1402: swap
    //   1403: iconst_4
    //   1404: ishl
    //   1405: ior
    //   1406: bipush #40
    //   1408: ixor
    //   1409: dup
    //   1410: ldc_w 65520
    //   1413: iand
    //   1414: iconst_4
    //   1415: ishr
    //   1416: swap
    //   1417: bipush #12
    //   1419: ishl
    //   1420: ior
    //   1421: i2c
    //   1422: dup
    //   1423: dup2_x2
    //   1424: pop2
    //   1425: dup2_x2
    //   1426: dup2_x1
    //   1427: pop2
    //   1428: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1433: pop
    //   1434: ldc_w -1988412518
    //   1437: ldc_w -2143217517
    //   1440: ishr
    //   1441: sipush #-3794
    //   1444: ixor
    //   1445: iadd
    //   1446: swap
    //   1447: goto -> 1355
    //   1450: aload_0
    //   1451: iload_3
    //   1452: i2d
    //   1453: iload #4
    //   1455: i2d
    //   1456: iload #11
    //   1458: iload #7
    //   1460: iload #8
    //   1462: iload #9
    //   1464: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   1469: ifeq -> 1267
    //   1472: aload_0
    //   1473: iconst_1
    //   1474: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1479: iconst_1
    //   1480: ireturn
  }
  
  public pw mjq(class_1299 paramclass_1299) {
    // Byte code:
    //   0: goto -> 91
    //   3: <illegal opcode> JNT : ()Lnet/minecraft/class_7922;
    //   8: aload_1
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2960;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   19: istore_2
    //   20: iload_2
    //   21: i2l
    //   22: <illegal opcode> JNT : (J)Ljava/lang/Object;
    //   27: checkcast java/util/Random
    //   30: astore_3
    //   31: bipush #100
    //   33: aload_3
    //   34: sipush #156
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   42: iadd
    //   43: istore #4
    //   45: bipush #100
    //   47: aload_3
    //   48: sipush #156
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   56: iadd
    //   57: istore #5
    //   59: bipush #100
    //   61: aload_3
    //   62: sipush #156
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   70: iadd
    //   71: istore #6
    //   73: iload #4
    //   75: iload #5
    //   77: iload #6
    //   79: sipush #255
    //   82: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   87: checkcast pw
    //   90: areturn
    //   91: goto -> 3
  }
  
  public boolean method_25401(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4) {
    // Byte code:
    //   0: goto -> 198
    //   3: iload #20
    //   5: ldc_w 1828993334
    //   8: ixor
    //   9: ldc_w 1341270286
    //   12: iadd
    //   13: ldc_w 387279167
    //   16: iadd
    //   17: ldc_w 1432224105
    //   20: iadd
    //   21: ldc_w 1217590942
    //   24: ixor
    //   25: ldc_w 625195774
    //   28: isub
    //   29: lookupswitch default -> 118, -721255226 -> 572, -102663577 -> 118
    //   56: iload #12
    //   58: bipush #15
    //   60: iadd
    //   61: goto -> 509
    //   64: ldc_w -208196905
    //   67: ldc_w 1267073100
    //   70: ior
    //   71: ldc_w 275385488
    //   74: ior
    //   75: ldc_w -1687450222
    //   78: iand
    //   79: istore #20
    //   81: goto -> 3
    //   84: ldc_w -1696267643
    //   87: dup
    //   88: iadd
    //   89: ldc_w 1845252221
    //   92: ixor
    //   93: istore #20
    //   95: goto -> 127
    //   98: ldc_w -1436243447
    //   101: ldc_w 1463965752
    //   104: iadd
    //   105: ldc_w -1403986721
    //   108: ior
    //   109: ldc_w -51192321
    //   112: iand
    //   113: istore #20
    //   115: goto -> 127
    //   118: aload_0
    //   119: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   124: goto -> 435
    //   127: iload #20
    //   129: ldc_w 1986232373
    //   132: iadd
    //   133: ldc_w 1079856502
    //   136: isub
    //   137: ldc_w 1089440858
    //   140: ixor
    //   141: ldc_w 49684209
    //   144: ixor
    //   145: ldc_w 1379743349
    //   148: iadd
    //   149: ldc_w 283014430
    //   152: isub
    //   153: lookupswitch default -> 222, -499163508 -> 585, 179995860 -> 222, 226745332 -> 273, 1454671876 -> 196
    //   196: iconst_1
    //   197: ireturn
    //   198: ldc_w 1059719487
    //   201: istore #20
    //   203: goto -> 323
    //   206: ldc_w 881566610
    //   209: ldc_w -1981571562
    //   212: ior
    //   213: ldc_w -1666343215
    //   216: ixor
    //   217: istore #20
    //   219: goto -> 127
    //   222: dload #7
    //   224: dconst_0
    //   225: dcmpg
    //   226: ifge -> 206
    //   229: aload_0
    //   230: iload #19
    //   232: aload_0
    //   233: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   238: iconst_1
    //   239: iadd
    //   240: <illegal opcode> JNT : (II)I
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   250: goto -> 206
    //   253: ldc_w -1331782886
    //   256: ldc_w 709889617
    //   259: ixor
    //   260: ldc_w -435025869
    //   263: ior
    //   264: ldc_w -159970825
    //   267: iand
    //   268: istore #20
    //   270: goto -> 3
    //   273: dload #7
    //   275: dconst_0
    //   276: dcmpl
    //   277: ifle -> 303
    //   280: aload_0
    //   281: iconst_0
    //   282: aload_0
    //   283: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   288: iconst_1
    //   289: isub
    //   290: <illegal opcode> JNT : (II)I
    //   295: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   300: goto -> 206
    //   303: ldc_w 121129244
    //   306: ldc_w -715501672
    //   309: ishr
    //   310: ldc_w 1430003478
    //   313: ior
    //   314: ldc_w -12656833
    //   317: iand
    //   318: istore #20
    //   320: goto -> 127
    //   323: dload_1
    //   324: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   329: checkcast net/minecraft/class_310
    //   332: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   337: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   342: i2d
    //   343: dmul
    //   344: dstore_1
    //   345: dload_3
    //   346: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   351: checkcast net/minecraft/class_310
    //   354: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   359: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   364: i2d
    //   365: dmul
    //   366: dstore_3
    //   367: aload_0
    //   368: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   373: istore #9
    //   375: aload_0
    //   376: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   381: istore #10
    //   383: aload_0
    //   384: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   389: bipush #40
    //   391: iadd
    //   392: istore #11
    //   394: iload #11
    //   396: bipush #30
    //   398: iadd
    //   399: bipush #10
    //   401: iadd
    //   402: istore #12
    //   404: aload_0
    //   405: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   410: bipush #20
    //   412: iadd
    //   413: istore #13
    //   415: aload_0
    //   416: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   421: ifne -> 56
    //   424: iload #12
    //   426: bipush #30
    //   428: iadd
    //   429: bipush #15
    //   431: iadd
    //   432: goto -> 509
    //   435: astore #17
    //   437: aload #17
    //   439: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   444: i2d
    //   445: ldc2_w 11.0
    //   448: ddiv
    //   449: <illegal opcode> JNT : (D)D
    //   454: d2i
    //   455: istore #18
    //   457: iconst_0
    //   458: iload #18
    //   460: bipush #6
    //   462: isub
    //   463: <illegal opcode> JNT : (II)I
    //   468: istore #19
    //   470: aload_0
    //   471: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   476: ifne -> 84
    //   479: dload #7
    //   481: dconst_0
    //   482: dcmpl
    //   483: ifle -> 98
    //   486: aload_0
    //   487: iconst_0
    //   488: aload_0
    //   489: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   494: iconst_1
    //   495: isub
    //   496: <illegal opcode> JNT : (II)I
    //   501: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   506: goto -> 206
    //   509: istore #14
    //   511: iload #9
    //   513: bipush #40
    //   515: isub
    //   516: istore #15
    //   518: iload #10
    //   520: iload #14
    //   522: aload_0
    //   523: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   528: isub
    //   529: isub
    //   530: bipush #75
    //   532: isub
    //   533: istore #16
    //   535: aload_0
    //   536: dload_1
    //   537: dload_3
    //   538: iload #13
    //   540: iload #14
    //   542: iload #15
    //   544: iload #16
    //   546: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   551: ifeq -> 64
    //   554: aload_0
    //   555: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   560: ifne -> 253
    //   563: aload_0
    //   564: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   569: goto -> 435
    //   572: aload_0
    //   573: dload_1
    //   574: dload_3
    //   575: dload #5
    //   577: dload #7
    //   579: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Z
    //   584: ireturn
    //   585: dload #7
    //   587: dconst_0
    //   588: dcmpg
    //   589: ifge -> 206
    //   592: aload_0
    //   593: iload #19
    //   595: aload_0
    //   596: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   601: iconst_1
    //   602: iadd
    //   603: <illegal opcode> JNT : (II)I
    //   608: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   613: goto -> 206
  }
  
  public boolean method_25404(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 20
    //   3: ldc_w -1231926514
    //   6: dup
    //   7: ishr
    //   8: ldc_w 1644201140
    //   11: ior
    //   12: ldc_w 1795220917
    //   15: iand
    //   16: istore_2
    //   17: goto -> 53
    //   20: ldc_w 698616262
    //   23: istore_2
    //   24: goto -> 211
    //   27: aload_0
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   33: ifne -> 188
    //   36: aload_0
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   42: aload_1
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   48: ifeq -> 188
    //   51: iconst_1
    //   52: ireturn
    //   53: iload_2
    //   54: ldc_w 332865796
    //   57: isub
    //   58: ldc_w 762848527
    //   61: iadd
    //   62: ldc_w 127428350
    //   65: iadd
    //   66: ldc_w 1044434693
    //   69: isub
    //   70: ldc_w 754800980
    //   73: isub
    //   74: ldc_w 675251146
    //   77: isub
    //   78: lookupswitch default -> 27, -121863269 -> 27, 811520623 -> 112, 1468963501 -> 120
    //   112: aload_0
    //   113: aload_1
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   119: ireturn
    //   120: aload_1
    //   121: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   126: sipush #257
    //   129: if_icmpne -> 279
    //   132: aload_0
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;)Lzv;
    //   138: aload_0
    //   139: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   144: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   149: checkcast java/util/HashMap
    //   152: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   157: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   162: checkcast net/minecraft/class_310
    //   165: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   170: checkcast fa
    //   173: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   178: checkcast vp
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   186: iconst_1
    //   187: ireturn
    //   188: ldc_w -1744664891
    //   191: ldc_w 812900843
    //   194: ldc_w -500704335
    //   197: iushr
    //   198: ixor
    //   199: ldc_w -1043316281
    //   202: ior
    //   203: ldc_w -304677945
    //   206: iand
    //   207: istore_2
    //   208: goto -> 53
    //   211: aload_1
    //   212: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   217: sipush #256
    //   220: if_icmpne -> 3
    //   223: aload_0
    //   224: <illegal opcode> JNT : (Ljava/lang/Object;)Lzv;
    //   229: aload_0
    //   230: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   235: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   240: checkcast java/util/HashMap
    //   243: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   248: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   253: checkcast net/minecraft/class_310
    //   256: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   261: checkcast fa
    //   264: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   269: checkcast vp
    //   272: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   277: iconst_1
    //   278: ireturn
    //   279: ldc_w -384192132
    //   282: ldc_w -620992378
    //   285: iadd
    //   286: ldc_w 1723140491
    //   289: ixor
    //   290: istore_2
    //   291: goto -> 53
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
  
  public void gke() {
    // Byte code:
    //   0: goto -> 114
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   19: ifeq -> 45
    //   22: aload_0
    //   23: aload_0
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   34: checkcast java/util/ArrayList
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/List;)V
    //   42: goto -> 106
    //   45: aload_0
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   61: astore_1
    //   62: aload_0
    //   63: aload_0
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   69: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   74: aload_1
    //   75: <illegal opcode> test : (Ljava/lang/String;)Ljava/util/function/Predicate;
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   85: <illegal opcode> JNT : ()Ljava/util/stream/Collector;
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   95: checkcast java/util/List
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/List;)V
    //   103: goto -> 106
    //   106: aload_0
    //   107: iconst_0
    //   108: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   113: return
    //   114: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 707
    //   3: dup
    //   4: goto -> 583
    //   7: dup
    //   8: goto -> 547
    //   11: dup
    //   12: iand
    //   13: goto -> 904
    //   16: isub
    //   17: goto -> 1012
    //   20: ishr
    //   21: swap
    //   22: bipush #15
    //   24: goto -> 702
    //   27: iadd
    //   28: goto -> 647
    //   31: sipush #162
    //   34: isub
    //   35: goto -> 496
    //   38: lookupswitch default -> 1309, 801758480 -> 369, 1191306191 -> 589, 1227048139 -> 1187, 1250242386 -> 369, 1994393052 -> 1213
    //   88: ldc_w 612291578
    //   91: goto -> 256
    //   94: dup2
    //   95: invokevirtual charAt : (I)C
    //   98: goto -> 1280
    //   101: dup
    //   102: goto -> 407
    //   105: ixor
    //   106: goto -> 690
    //   109: pop
    //   110: goto -> 502
    //   113: iand
    //   114: iconst_0
    //   115: goto -> 1005
    //   118: iadd
    //   119: goto -> 88
    //   122: ixor
    //   123: goto -> 972
    //   126: if_icmpge -> 752
    //   129: goto -> 365
    //   132: sipush #193
    //   135: goto -> 465
    //   138: dup
    //   139: ldc_w 63488
    //   142: goto -> 679
    //   145: ldc_w 1982069047
    //   148: goto -> 284
    //   151: dup2
    //   152: goto -> 992
    //   155: ior
    //   156: goto -> 815
    //   159: ixor
    //   160: goto -> 721
    //   163: ldc_w 1099533283
    //   166: goto -> 196
    //   169: bipush #17
    //   171: ixor
    //   172: goto -> 222
    //   175: ixor
    //   176: goto -> 853
    //   179: dup
    //   180: ldc_w 63488
    //   183: goto -> 233
    //   186: bipush #67
    //   188: ixor
    //   189: goto -> 479
    //   192: isub
    //   193: goto -> 804
    //   196: iadd
    //   197: goto -> 288
    //   200: dup
    //   201: ldc_w 65534
    //   204: goto -> 913
    //   207: ldc_w 1007352665
    //   210: goto -> 952
    //   213: iadd
    //   214: goto -> 676
    //   217: iconst_3
    //   218: ishr
    //   219: goto -> 1241
    //   222: dup
    //   223: ldc_w 65534
    //   226: goto -> 312
    //   229: i2c
    //   230: goto -> 1132
    //   233: iand
    //   234: bipush #11
    //   236: goto -> 1293
    //   239: ishl
    //   240: ior
    //   241: goto -> 558
    //   244: bipush #53
    //   246: ixor
    //   247: goto -> 715
    //   250: if_icmpge -> 508
    //   253: goto -> 1087
    //   256: ixor
    //   257: goto -> 38
    //   260: aload_2
    //   261: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   264: goto -> 888
    //   267: ldc_w -1405699807
    //   270: goto -> 748
    //   273: goto -> 1144
    //   276: pop
    //   277: goto -> 1095
    //   280: ixor
    //   281: goto -> 418
    //   284: ixor
    //   285: goto -> 1050
    //   288: ldc_w 1598088380
    //   291: goto -> 1305
    //   294: swap
    //   295: aastore
    //   296: goto -> 260
    //   299: bipush #12
    //   301: goto -> 1256
    //   304: iadd
    //   305: goto -> 1016
    //   308: isub
    //   309: goto -> 1120
    //   312: iand
    //   313: iconst_1
    //   314: goto -> 1371
    //   317: ishl
    //   318: goto -> 155
    //   321: bipush #7
    //   323: goto -> 438
    //   326: dup
    //   327: ifnonnull -> 1030
    //   330: goto -> 424
    //   333: aload_3
    //   334: iconst_0
    //   335: aaload
    //   336: checkcast java/lang/Integer
    //   339: invokevirtual intValue : ()I
    //   342: istore #4
    //   344: aload_3
    //   345: iconst_1
    //   346: aaload
    //   347: checkcast java/lang/String
    //   350: new java/lang/StringBuilder
    //   353: dup
    //   354: dup2_x1
    //   355: pop2
    //   356: invokespecial <init> : (Ljava/lang/String;)V
    //   359: ldc_w -1184975455
    //   362: goto -> 1101
    //   365: pop
    //   366: goto -> 665
    //   369: aload_0
    //   370: aload #7
    //   372: aload #5
    //   374: aload #6
    //   376: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   379: goto -> 1030
    //   382: iand
    //   383: iconst_4
    //   384: goto -> 1159
    //   387: ldc_w 737833991
    //   390: isub
    //   391: goto -> 710
    //   394: ishr
    //   395: swap
    //   396: bipush #16
    //   398: goto -> 553
    //   401: ldc_w 189309526
    //   404: goto -> 486
    //   407: dup2_x2
    //   408: pop2
    //   409: dup2_x2
    //   410: dup2_x1
    //   411: pop2
    //   412: invokevirtual setCharAt : (IC)V
    //   415: goto -> 830
    //   418: ldc_w 1645658006
    //   421: goto -> 304
    //   424: pop
    //   425: goto -> 333
    //   428: isub
    //   429: goto -> 163
    //   432: ldc_w 1491563895
    //   435: goto -> 280
    //   438: ishr
    //   439: swap
    //   440: bipush #9
    //   442: goto -> 317
    //   445: sipush #171
    //   448: ixor
    //   449: goto -> 458
    //   452: ldc_w 2103241900
    //   455: goto -> 122
    //   458: dup
    //   459: ldc_w 65532
    //   462: goto -> 956
    //   465: isub
    //   466: goto -> 7
    //   469: iadd
    //   470: goto -> 966
    //   473: ldc_w 2068581325
    //   476: goto -> 105
    //   479: dup
    //   480: ldc_w 65520
    //   483: goto -> 382
    //   486: iadd
    //   487: goto -> 452
    //   490: bipush #110
    //   492: iadd
    //   493: goto -> 445
    //   496: bipush #7
    //   498: ixor
    //   499: goto -> 229
    //   502: ldc_w 1412131789
    //   505: goto -> 11
    //   508: pop2
    //   509: invokevirtual toString : ()Ljava/lang/String;
    //   512: ldc dr
    //   514: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   517: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   520: astore #6
    //   522: aload_3
    //   523: iconst_3
    //   524: aaload
    //   525: checkcast java/lang/String
    //   528: new java/lang/StringBuilder
    //   531: dup
    //   532: dup2_x1
    //   533: pop2
    //   534: invokespecial <init> : (Ljava/lang/String;)V
    //   537: ldc_w -1990806661
    //   540: goto -> 794
    //   543: isub
    //   544: goto -> 3
    //   547: ldc_w 61440
    //   550: goto -> 944
    //   553: ishl
    //   554: ior
    //   555: goto -> 169
    //   558: i2c
    //   559: goto -> 869
    //   562: ishl
    //   563: ior
    //   564: goto -> 1206
    //   567: ldc_w 188439686
    //   570: goto -> 1083
    //   573: ldc_w 1491563895
    //   576: goto -> 672
    //   579: isub
    //   580: goto -> 432
    //   583: ldc_w 65408
    //   586: goto -> 1056
    //   589: aload_0
    //   590: aload #7
    //   592: aload #5
    //   594: aload #6
    //   596: ldc dr
    //   598: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   601: goto -> 1030
    //   604: ishr
    //   605: swap
    //   606: bipush #14
    //   608: goto -> 685
    //   611: iand
    //   612: goto -> 27
    //   615: ldc_w 119167154
    //   618: goto -> 118
    //   621: ldc_w 1644966610
    //   624: goto -> 790
    //   627: ldc_w 111413457
    //   630: goto -> 611
    //   633: ldc_w 2103241900
    //   636: goto -> 909
    //   639: ixor
    //   640: goto -> 918
    //   643: iadd
    //   644: goto -> 273
    //   647: goto -> 721
    //   650: ldc_w 1880389500
    //   653: goto -> 986
    //   656: ishl
    //   657: ior
    //   658: goto -> 736
    //   661: dup
    //   662: goto -> 862
    //   665: dup2
    //   666: invokevirtual charAt : (I)C
    //   669: goto -> 186
    //   672: ixor
    //   673: goto -> 1287
    //   676: goto -> 1350
    //   679: iand
    //   680: bipush #11
    //   682: goto -> 1299
    //   685: ishl
    //   686: ior
    //   687: goto -> 1066
    //   690: ldc_w 1221172377
    //   693: goto -> 428
    //   696: sipush #230
    //   699: goto -> 1116
    //   702: ishl
    //   703: ior
    //   704: goto -> 244
    //   707: goto -> 1266
    //   710: iconst_1
    //   711: ior
    //   712: goto -> 998
    //   715: dup
    //   716: ldc 64512
    //   718: goto -> 1166
    //   721: swap
    //   722: dup
    //   723: invokevirtual length : ()I
    //   726: swap
    //   727: dup_x2
    //   728: pop
    //   729: goto -> 928
    //   732: ixor
    //   733: goto -> 1350
    //   736: bipush #35
    //   738: isub
    //   739: goto -> 179
    //   742: ldc_w -2147483648
    //   745: goto -> 779
    //   748: iadd
    //   749: goto -> 1226
    //   752: pop2
    //   753: invokevirtual toString : ()Ljava/lang/String;
    //   756: astore #5
    //   758: aload_3
    //   759: iconst_2
    //   760: aaload
    //   761: checkcast java/lang/String
    //   764: new java/lang/StringBuilder
    //   767: dup
    //   768: dup2_x1
    //   769: pop2
    //   770: invokespecial <init> : (Ljava/lang/String;)V
    //   773: ldc_w -646114117
    //   776: goto -> 267
    //   779: ixor
    //   780: goto -> 1144
    //   783: dup
    //   784: ldc_w 65535
    //   787: goto -> 857
    //   790: isub
    //   791: goto -> 1044
    //   794: ldc_w -517946529
    //   797: goto -> 1232
    //   800: pop
    //   801: goto -> 94
    //   804: i2c
    //   805: goto -> 101
    //   808: ishr
    //   809: swap
    //   810: bipush #11
    //   812: goto -> 1176
    //   815: sipush #134
    //   818: goto -> 1340
    //   821: bipush #92
    //   823: goto -> 948
    //   826: iadd
    //   827: goto -> 294
    //   830: pop
    //   831: goto -> 650
    //   834: dup2
    //   835: invokevirtual charAt : (I)C
    //   838: goto -> 661
    //   841: ldc_w 1982069047
    //   844: goto -> 1252
    //   847: ldc_w 731286918
    //   850: goto -> 308
    //   853: iconst_0
    //   854: goto -> 732
    //   857: iand
    //   858: iconst_0
    //   859: goto -> 394
    //   862: ldc_w 65528
    //   865: iand
    //   866: goto -> 217
    //   869: dup
    //   870: dup2_x2
    //   871: pop2
    //   872: dup2_x2
    //   873: dup2_x1
    //   874: pop2
    //   875: invokevirtual setCharAt : (IC)V
    //   878: goto -> 276
    //   881: ishr
    //   882: swap
    //   883: bipush #6
    //   885: goto -> 239
    //   888: astore_0
    //   889: new java/lang/invoke/MutableCallSite
    //   892: dup
    //   893: aload_0
    //   894: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   897: areturn
    //   898: ldc_w 1007352665
    //   901: goto -> 1155
    //   904: iconst_0
    //   905: ior
    //   906: goto -> 932
    //   909: ixor
    //   910: goto -> 567
    //   913: iand
    //   914: iconst_1
    //   915: goto -> 20
    //   918: ldc_w 1616946917
    //   921: goto -> 1073
    //   924: ior
    //   925: goto -> 627
    //   928: dup2
    //   929: goto -> 250
    //   932: ldc_w -1962900431
    //   935: iand
    //   936: goto -> 213
    //   939: ishl
    //   940: ior
    //   941: goto -> 490
    //   944: iand
    //   945: goto -> 299
    //   948: isub
    //   949: goto -> 1020
    //   952: iadd
    //   953: goto -> 1077
    //   956: iand
    //   957: iconst_2
    //   958: goto -> 604
    //   961: ishl
    //   962: ior
    //   963: goto -> 200
    //   966: sipush #220
    //   969: goto -> 543
    //   972: ldc_w 188439686
    //   975: goto -> 1361
    //   978: isub
    //   979: goto -> 573
    //   982: ixor
    //   983: goto -> 898
    //   986: ldc_w -2017795506
    //   989: goto -> 16
    //   992: if_icmpge -> 1320
    //   995: goto -> 800
    //   998: ldc_w 16979001
    //   1001: iand
    //   1002: goto -> 643
    //   1005: ishr
    //   1006: swap
    //   1007: bipush #16
    //   1009: goto -> 656
    //   1012: iconst_1
    //   1013: goto -> 924
    //   1016: aaload
    //   1017: goto -> 326
    //   1020: sipush #208
    //   1023: goto -> 192
    //   1026: ior
    //   1027: goto -> 696
    //   1030: dup
    //   1031: getstatic dr.xcuv : [Ljava/lang/invoke/MethodHandle;
    //   1034: swap
    //   1035: iload #10
    //   1037: goto -> 401
    //   1040: iadd
    //   1041: goto -> 633
    //   1044: ldc_w 406474339
    //   1047: goto -> 579
    //   1050: ldc_w 1676202917
    //   1053: goto -> 1172
    //   1056: iand
    //   1057: goto -> 321
    //   1060: ldc_w 189309526
    //   1063: goto -> 1040
    //   1066: dup
    //   1067: ldc_w 65504
    //   1070: goto -> 1105
    //   1073: ixor
    //   1074: goto -> 473
    //   1077: ldc_w 1644966610
    //   1080: goto -> 1262
    //   1083: iadd
    //   1084: goto -> 841
    //   1087: pop
    //   1088: goto -> 834
    //   1091: ishl
    //   1092: goto -> 1026
    //   1095: ldc_w 716619725
    //   1098: goto -> 387
    //   1101: dup
    //   1102: goto -> 175
    //   1105: iand
    //   1106: iconst_5
    //   1107: goto -> 808
    //   1110: bipush #26
    //   1112: ixor
    //   1113: goto -> 138
    //   1116: ixor
    //   1117: goto -> 1126
    //   1120: ldc_w 346414219
    //   1123: goto -> 639
    //   1126: sipush #187
    //   1129: goto -> 469
    //   1132: dup
    //   1133: dup2_x2
    //   1134: pop2
    //   1135: dup2_x2
    //   1136: dup2_x1
    //   1137: pop2
    //   1138: invokevirtual setCharAt : (IC)V
    //   1141: goto -> 109
    //   1144: swap
    //   1145: dup
    //   1146: invokevirtual length : ()I
    //   1149: swap
    //   1150: dup_x2
    //   1151: pop
    //   1152: goto -> 151
    //   1155: iadd
    //   1156: goto -> 621
    //   1159: ishr
    //   1160: swap
    //   1161: bipush #12
    //   1163: goto -> 939
    //   1166: iand
    //   1167: bipush #10
    //   1169: goto -> 881
    //   1172: ixor
    //   1173: goto -> 207
    //   1176: ishl
    //   1177: ior
    //   1178: goto -> 1110
    //   1181: ldc_w 1676202917
    //   1184: goto -> 982
    //   1187: aload_0
    //   1188: aload #7
    //   1190: aload #6
    //   1192: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1195: goto -> 1030
    //   1198: ior
    //   1199: goto -> 132
    //   1202: dup2
    //   1203: goto -> 126
    //   1206: dup
    //   1207: ldc_w 65535
    //   1210: goto -> 113
    //   1213: aload_0
    //   1214: aload #7
    //   1216: aload #5
    //   1218: aload #6
    //   1220: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1223: goto -> 1030
    //   1226: ldc_w -2051813924
    //   1229: goto -> 159
    //   1232: ishl
    //   1233: goto -> 742
    //   1236: ishl
    //   1237: ior
    //   1238: goto -> 31
    //   1241: swap
    //   1242: bipush #13
    //   1244: ishl
    //   1245: goto -> 1198
    //   1248: ixor
    //   1249: goto -> 847
    //   1252: ixor
    //   1253: goto -> 1181
    //   1256: ishr
    //   1257: swap
    //   1258: iconst_4
    //   1259: goto -> 1091
    //   1262: isub
    //   1263: goto -> 1365
    //   1266: aload_3
    //   1267: iconst_4
    //   1268: aaload
    //   1269: checkcast java/lang/Integer
    //   1272: invokevirtual intValue : ()I
    //   1275: istore #10
    //   1277: goto -> 1378
    //   1280: sipush #146
    //   1283: iadd
    //   1284: goto -> 783
    //   1287: ldc_w 1645658006
    //   1290: goto -> 826
    //   1293: ishr
    //   1294: swap
    //   1295: iconst_5
    //   1296: goto -> 961
    //   1299: ishr
    //   1300: swap
    //   1301: iconst_5
    //   1302: goto -> 1236
    //   1305: isub
    //   1306: goto -> 615
    //   1309: new java/lang/UnsupportedOperationException
    //   1312: dup
    //   1313: ldc_w 'Unsupported handle type!'
    //   1316: invokespecial <init> : (Ljava/lang/String;)V
    //   1319: athrow
    //   1320: pop2
    //   1321: invokevirtual toString : ()Ljava/lang/String;
    //   1324: iconst_0
    //   1325: ldc dr
    //   1327: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1330: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1333: astore #7
    //   1335: iload #4
    //   1337: goto -> 1344
    //   1340: ixor
    //   1341: goto -> 821
    //   1344: ldc_w 1315195121
    //   1347: goto -> 1248
    //   1350: swap
    //   1351: dup
    //   1352: invokevirtual length : ()I
    //   1355: swap
    //   1356: dup_x2
    //   1357: pop
    //   1358: goto -> 1202
    //   1361: iadd
    //   1362: goto -> 145
    //   1365: ldc_w 406474339
    //   1368: goto -> 978
    //   1371: ishr
    //   1372: swap
    //   1373: bipush #15
    //   1375: goto -> 562
    //   1378: getstatic dr.xcuv : [Ljava/lang/invoke/MethodHandle;
    //   1381: iload #10
    //   1383: goto -> 1060
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 505
    //   3: bipush #37
    //   5: goto -> 1007
    //   8: sipush #202
    //   11: goto -> 584
    //   14: ior
    //   15: goto -> 184
    //   18: iconst_3
    //   19: goto -> 511
    //   22: ldc_w 844580939
    //   25: goto -> 750
    //   28: dup
    //   29: ifnonnull -> 621
    //   32: goto -> 1075
    //   35: new java/lang/UnsupportedOperationException
    //   38: dup
    //   39: ldc_w 'Unsupported handle type!'
    //   42: invokespecial <init> : (Ljava/lang/String;)V
    //   45: athrow
    //   46: iconst_0
    //   47: goto -> 1066
    //   50: iconst_0
    //   51: goto -> 908
    //   54: bipush #119
    //   56: goto -> 611
    //   59: dup
    //   60: dup2_x2
    //   61: pop2
    //   62: dup2_x2
    //   63: dup2_x1
    //   64: pop2
    //   65: invokevirtual setCharAt : (IC)V
    //   68: goto -> 471
    //   71: iadd
    //   72: goto -> 54
    //   75: ixor
    //   76: goto -> 1162
    //   79: nop
    //   80: nop
    //   81: nop
    //   82: nop
    //   83: nop
    //   84: athrow
    //   85: bipush #61
    //   87: ixor
    //   88: goto -> 18
    //   91: if_icmpge -> 120
    //   94: goto -> 1267
    //   97: swap
    //   98: dup
    //   99: invokevirtual length : ()I
    //   102: swap
    //   103: dup_x2
    //   104: pop
    //   105: goto -> 923
    //   108: ishl
    //   109: goto -> 493
    //   112: iadd
    //   113: goto -> 291
    //   116: iand
    //   117: goto -> 541
    //   120: pop2
    //   121: invokevirtual toString : ()Ljava/lang/String;
    //   124: iconst_0
    //   125: ldc dr
    //   127: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   130: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   133: astore #6
    //   135: aload_3
    //   136: iconst_3
    //   137: aaload
    //   138: checkcast java/lang/String
    //   141: new java/lang/StringBuilder
    //   144: dup
    //   145: dup2_x1
    //   146: pop2
    //   147: invokespecial <init> : (Ljava/lang/String;)V
    //   150: ldc_w -85806771
    //   153: goto -> 389
    //   156: i2c
    //   157: goto -> 160
    //   160: dup
    //   161: goto -> 1251
    //   164: dup2
    //   165: goto -> 605
    //   168: ldc_w 1379140024
    //   171: goto -> 1133
    //   174: ixor
    //   175: goto -> 194
    //   178: ldc_w 572728228
    //   181: goto -> 1101
    //   184: dup
    //   185: goto -> 324
    //   188: ldc_w 820818813
    //   191: goto -> 915
    //   194: ldc_w 1032774924
    //   197: goto -> 781
    //   200: iushr
    //   201: goto -> 403
    //   204: i2c
    //   205: goto -> 59
    //   208: pop
    //   209: goto -> 397
    //   212: pop
    //   213: goto -> 481
    //   216: bipush #10
    //   218: goto -> 241
    //   221: ior
    //   222: goto -> 736
    //   225: iconst_0
    //   226: goto -> 997
    //   229: dup
    //   230: goto -> 221
    //   233: ixor
    //   234: goto -> 822
    //   237: iadd
    //   238: goto -> 789
    //   241: ishr
    //   242: swap
    //   243: bipush #6
    //   245: goto -> 248
    //   248: ishl
    //   249: goto -> 273
    //   252: ldc_w -648577919
    //   255: goto -> 814
    //   258: iand
    //   259: goto -> 772
    //   262: iadd
    //   263: goto -> 1011
    //   266: dup2
    //   267: invokevirtual charAt : (I)C
    //   270: goto -> 558
    //   273: ior
    //   274: goto -> 696
    //   277: iadd
    //   278: goto -> 225
    //   281: sipush #165
    //   284: goto -> 237
    //   287: ixor
    //   288: goto -> 22
    //   291: swap
    //   292: aastore
    //   293: goto -> 1176
    //   296: ldc_w 1278250125
    //   299: goto -> 501
    //   302: ldc_w 572728228
    //   305: goto -> 1115
    //   308: iadd
    //   309: goto -> 1225
    //   312: ldc_w 937636313
    //   315: goto -> 521
    //   318: bipush #17
    //   320: iadd
    //   321: goto -> 903
    //   324: ldc_w 65024
    //   327: goto -> 258
    //   330: lookupswitch default -> 35, 288023814 -> 1203, 1545721481 -> 615, 2035437972 -> 726, 2069772446 -> 1105
    //   372: dup2
    //   373: invokevirtual charAt : (I)C
    //   376: goto -> 318
    //   379: ldc_w 820695968
    //   382: goto -> 641
    //   385: ishl
    //   386: goto -> 14
    //   389: dup
    //   390: goto -> 277
    //   393: ixor
    //   394: goto -> 262
    //   397: ldc_w -1336349348
    //   400: goto -> 1271
    //   403: ldc_w 470645384
    //   406: goto -> 467
    //   409: ldc_w 171480161
    //   412: goto -> 705
    //   415: ishl
    //   416: goto -> 742
    //   419: dup
    //   420: goto -> 200
    //   423: sipush #196
    //   426: goto -> 754
    //   429: ishr
    //   430: swap
    //   431: iconst_2
    //   432: goto -> 108
    //   435: ixor
    //   436: goto -> 487
    //   439: iadd
    //   440: goto -> 1290
    //   443: dup2
    //   444: invokevirtual charAt : (I)C
    //   447: goto -> 85
    //   450: ixor
    //   451: goto -> 8
    //   454: ishr
    //   455: swap
    //   456: bipush #14
    //   458: goto -> 385
    //   461: sipush #164
    //   464: goto -> 568
    //   467: ixor
    //   468: goto -> 1141
    //   471: pop
    //   472: goto -> 1048
    //   475: sipush #197
    //   478: goto -> 1237
    //   481: ldc_w 1280018133
    //   484: goto -> 229
    //   487: ldc_w 1032774924
    //   490: goto -> 580
    //   493: ior
    //   494: goto -> 1070
    //   497: ixor
    //   498: goto -> 3
    //   501: ixor
    //   502: goto -> 1119
    //   505: goto -> 1300
    //   508: goto -> 822
    //   511: ixor
    //   512: goto -> 674
    //   515: ldc_w 893150420
    //   518: goto -> 435
    //   521: isub
    //   522: goto -> 650
    //   525: goto -> 927
    //   528: isub
    //   529: goto -> 987
    //   532: iadd
    //   533: goto -> 629
    //   536: bipush #14
    //   538: goto -> 1241
    //   541: bipush #14
    //   543: goto -> 429
    //   546: sipush #138
    //   549: goto -> 1233
    //   552: sipush #155
    //   555: goto -> 71
    //   558: dup
    //   559: goto -> 890
    //   562: ldc_w 1379140024
    //   565: goto -> 1332
    //   568: ixor
    //   569: goto -> 204
    //   572: isub
    //   573: goto -> 546
    //   576: pop
    //   577: goto -> 372
    //   580: isub
    //   581: goto -> 296
    //   584: isub
    //   585: goto -> 1217
    //   588: swap
    //   589: bipush #13
    //   591: ishl
    //   592: goto -> 1296
    //   595: ior
    //   596: goto -> 660
    //   599: ldc_w -191676383
    //   602: goto -> 1166
    //   605: if_icmpge -> 843
    //   608: goto -> 576
    //   611: iadd
    //   612: goto -> 1371
    //   615: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   618: goto -> 621
    //   621: iload #11
    //   623: ifeq -> 1193
    //   626: goto -> 1014
    //   629: sipush #247
    //   632: goto -> 1247
    //   635: ldc_w 322923438
    //   638: goto -> 112
    //   641: iadd
    //   642: goto -> 168
    //   645: iconst_3
    //   646: ishr
    //   647: goto -> 588
    //   650: ldc_w 271027874
    //   653: goto -> 709
    //   656: iadd
    //   657: goto -> 884
    //   660: dup
    //   661: goto -> 678
    //   664: if_icmpge -> 1342
    //   667: goto -> 732
    //   670: dup
    //   671: goto -> 981
    //   674: dup
    //   675: goto -> 46
    //   678: ldc_w 49152
    //   681: goto -> 768
    //   684: ldc_w 1363798784
    //   687: goto -> 233
    //   690: ldc_w 65535
    //   693: goto -> 1281
    //   696: bipush #96
    //   698: goto -> 497
    //   701: isub
    //   702: goto -> 1187
    //   705: iand
    //   706: goto -> 97
    //   709: iadd
    //   710: goto -> 330
    //   713: iadd
    //   714: goto -> 797
    //   717: ixor
    //   718: goto -> 762
    //   721: bipush #61
    //   723: goto -> 1229
    //   726: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   729: goto -> 621
    //   732: pop
    //   733: goto -> 443
    //   736: ldc_w 1280018132
    //   739: goto -> 870
    //   742: ior
    //   743: goto -> 552
    //   746: iadd
    //   747: goto -> 635
    //   750: ixor
    //   751: goto -> 1156
    //   754: ixor
    //   755: goto -> 1285
    //   758: dup2
    //   759: goto -> 91
    //   762: ldc_w 155799366
    //   765: goto -> 993
    //   768: iand
    //   769: goto -> 536
    //   772: bipush #9
    //   774: goto -> 1054
    //   777: dup
    //   778: goto -> 1376
    //   781: isub
    //   782: goto -> 1001
    //   785: iadd
    //   786: goto -> 670
    //   789: i2c
    //   790: goto -> 969
    //   793: dup
    //   794: goto -> 1317
    //   797: goto -> 1141
    //   800: ixor
    //   801: goto -> 475
    //   804: ishr
    //   805: swap
    //   806: iconst_0
    //   807: goto -> 818
    //   810: iand
    //   811: goto -> 216
    //   814: imul
    //   815: goto -> 684
    //   818: ishl
    //   819: goto -> 595
    //   822: swap
    //   823: dup
    //   824: invokevirtual length : ()I
    //   827: swap
    //   828: dup_x2
    //   829: pop
    //   830: goto -> 758
    //   833: ldc_w 13903707
    //   836: goto -> 1022
    //   839: ishl
    //   840: goto -> 880
    //   843: pop2
    //   844: invokevirtual toString : ()Ljava/lang/String;
    //   847: astore #5
    //   849: aload_3
    //   850: iconst_2
    //   851: aaload
    //   852: checkcast java/lang/String
    //   855: new java/lang/StringBuilder
    //   858: dup
    //   859: dup2_x1
    //   860: pop2
    //   861: invokespecial <init> : (Ljava/lang/String;)V
    //   864: ldc_w -1606391040
    //   867: goto -> 252
    //   870: ixor
    //   871: goto -> 1152
    //   874: ldc_w 1458959493
    //   877: goto -> 528
    //   880: ior
    //   881: goto -> 281
    //   884: ldc_w 322923438
    //   887: goto -> 308
    //   890: ldc_w 65528
    //   893: iand
    //   894: goto -> 645
    //   897: ldc_w 820818813
    //   900: goto -> 959
    //   903: bipush #59
    //   905: goto -> 785
    //   908: ishr
    //   909: swap
    //   910: bipush #16
    //   912: goto -> 1277
    //   915: iadd
    //   916: goto -> 1032
    //   919: iconst_1
    //   920: goto -> 1221
    //   923: dup2
    //   924: goto -> 664
    //   927: aload_3
    //   928: iconst_0
    //   929: aaload
    //   930: checkcast java/lang/Integer
    //   933: invokevirtual intValue : ()I
    //   936: istore #4
    //   938: aload_3
    //   939: iconst_1
    //   940: aaload
    //   941: checkcast java/lang/String
    //   944: new java/lang/StringBuilder
    //   947: dup
    //   948: dup2_x1
    //   949: pop2
    //   950: invokespecial <init> : (Ljava/lang/String;)V
    //   953: ldc_w -529804221
    //   956: goto -> 419
    //   959: iadd
    //   960: goto -> 1026
    //   963: ldc_w 389916375
    //   966: goto -> 287
    //   969: dup
    //   970: dup2_x2
    //   971: pop2
    //   972: dup2_x2
    //   973: dup2_x1
    //   974: pop2
    //   975: invokevirtual setCharAt : (IC)V
    //   978: goto -> 208
    //   981: ldc_w 49152
    //   984: goto -> 116
    //   987: ldc_w 739881828
    //   990: goto -> 1079
    //   993: isub
    //   994: goto -> 312
    //   997: ior
    //   998: goto -> 409
    //   1001: ldc_w 1278250125
    //   1004: goto -> 1111
    //   1007: isub
    //   1008: goto -> 423
    //   1011: goto -> 97
    //   1014: goto -> 1176
    //   1017: bipush #83
    //   1019: goto -> 800
    //   1022: iadd
    //   1023: goto -> 379
    //   1026: ldc_w 1179498231
    //   1029: goto -> 656
    //   1032: ldc_w 1179498231
    //   1035: goto -> 746
    //   1038: iushr
    //   1039: goto -> 919
    //   1042: ldc_w 990083147
    //   1045: goto -> 717
    //   1048: ldc_w -1847329121
    //   1051: goto -> 777
    //   1054: ishr
    //   1055: swap
    //   1056: bipush #7
    //   1058: goto -> 839
    //   1061: bipush #37
    //   1063: goto -> 75
    //   1066: iand
    //   1067: goto -> 1262
    //   1070: bipush #126
    //   1072: goto -> 572
    //   1075: pop
    //   1076: goto -> 525
    //   1079: iadd
    //   1080: goto -> 963
    //   1083: ldc_w 65532
    //   1086: goto -> 1183
    //   1089: iadd
    //   1090: goto -> 562
    //   1093: iadd
    //   1094: goto -> 1042
    //   1097: iconst_0
    //   1098: goto -> 393
    //   1101: isub
    //   1102: goto -> 1336
    //   1105: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1108: goto -> 621
    //   1111: ixor
    //   1112: goto -> 833
    //   1115: isub
    //   1116: goto -> 515
    //   1119: ldc_w 13903707
    //   1122: goto -> 439
    //   1125: iconst_2
    //   1126: goto -> 454
    //   1129: isub
    //   1130: goto -> 1170
    //   1133: ixor
    //   1134: goto -> 897
    //   1137: ior
    //   1138: goto -> 461
    //   1141: swap
    //   1142: dup
    //   1143: invokevirtual length : ()I
    //   1146: swap
    //   1147: dup_x2
    //   1148: pop
    //   1149: goto -> 164
    //   1152: iadd
    //   1153: goto -> 508
    //   1156: ldc_w 760670274
    //   1159: goto -> 1129
    //   1162: dup
    //   1163: goto -> 1083
    //   1166: iand
    //   1167: goto -> 713
    //   1170: ldc_w 1906432615
    //   1173: goto -> 1093
    //   1176: aload_2
    //   1177: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1180: goto -> 1322
    //   1183: iand
    //   1184: goto -> 1125
    //   1187: sipush #201
    //   1190: goto -> 532
    //   1193: dup
    //   1194: getstatic dr.xcuv : [Ljava/lang/invoke/MethodHandle;
    //   1197: swap
    //   1198: iload #10
    //   1200: goto -> 302
    //   1203: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1206: goto -> 621
    //   1209: getstatic dr.xcuv : [Ljava/lang/invoke/MethodHandle;
    //   1212: iload #10
    //   1214: goto -> 178
    //   1217: dup
    //   1218: goto -> 690
    //   1221: ior
    //   1222: goto -> 599
    //   1225: aaload
    //   1226: goto -> 28
    //   1229: isub
    //   1230: goto -> 1061
    //   1233: isub
    //   1234: goto -> 721
    //   1237: isub
    //   1238: goto -> 156
    //   1241: ishr
    //   1242: swap
    //   1243: iconst_2
    //   1244: goto -> 415
    //   1247: isub
    //   1248: goto -> 1017
    //   1251: dup2_x2
    //   1252: pop2
    //   1253: dup2_x2
    //   1254: dup2_x1
    //   1255: pop2
    //   1256: invokevirtual setCharAt : (IC)V
    //   1259: goto -> 212
    //   1262: bipush #16
    //   1264: goto -> 804
    //   1267: pop
    //   1268: goto -> 266
    //   1271: ldc_w 1585037991
    //   1274: goto -> 1038
    //   1277: ishl
    //   1278: goto -> 1137
    //   1281: iand
    //   1282: goto -> 50
    //   1285: bipush #30
    //   1287: goto -> 701
    //   1290: ldc_w 820695968
    //   1293: goto -> 1089
    //   1296: ior
    //   1297: goto -> 793
    //   1300: iconst_0
    //   1301: istore #11
    //   1303: aload_3
    //   1304: iconst_4
    //   1305: aaload
    //   1306: checkcast java/lang/Integer
    //   1309: invokevirtual intValue : ()I
    //   1312: istore #10
    //   1314: goto -> 1209
    //   1317: ldc 64512
    //   1319: goto -> 810
    //   1322: astore_0
    //   1323: new java/lang/invoke/MutableCallSite
    //   1326: dup
    //   1327: aload_0
    //   1328: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1331: areturn
    //   1332: ixor
    //   1333: goto -> 188
    //   1336: ldc_w 893150420
    //   1339: goto -> 174
    //   1342: pop2
    //   1343: invokevirtual toString : ()Ljava/lang/String;
    //   1346: ldc dr
    //   1348: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1351: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1354: invokevirtual returnType : ()Ljava/lang/Class;
    //   1357: astore #7
    //   1359: aload_0
    //   1360: aload #6
    //   1362: aload #5
    //   1364: aload #7
    //   1366: iload #4
    //   1368: goto -> 874
    //   1371: bipush #31
    //   1373: goto -> 450
    //   1376: iushr
    //   1377: goto -> 1097
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dr.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */