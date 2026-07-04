import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11909;

public class gb extends wj {
  public efi zzk;
  
  public static final MethodHandle[] vqu = new MethodHandle[(0x876D5F6B ^ 0xD724D2B2 | 0x20) & 0x8834202C];
  
  public gb(mb parammb, qee paramqee, int paramInt) {
    super(parammb, paramqee, paramInt);
    this.zzk = (efi)paramqee;
  }
  
  public void vk(mv parammv, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 285
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   19: dload #10
    //   21: iload #7
    //   23: i2d
    //   24: aload_0
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   35: pop2
    //   36: return
    //   37: swap
    //   38: ldc 1385422134
    //   40: ldc -1350765646
    //   42: iand
    //   43: bipush #7
    //   45: ior
    //   46: ldc 1170418375
    //   48: iand
    //   49: dup2
    //   50: if_icmpge -> 3
    //   53: pop
    //   54: dup2
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   60: bipush #64
    //   62: iadd
    //   63: bipush #120
    //   65: isub
    //   66: sipush #221
    //   69: isub
    //   70: dup
    //   71: ldc 63488
    //   73: iand
    //   74: bipush #11
    //   76: ishr
    //   77: swap
    //   78: iconst_5
    //   79: ishl
    //   80: ior
    //   81: dup
    //   82: ldc 49152
    //   84: iand
    //   85: bipush #14
    //   87: ishr
    //   88: swap
    //   89: iconst_2
    //   90: ishl
    //   91: ior
    //   92: i2c
    //   93: dup
    //   94: dup2_x2
    //   95: pop2
    //   96: dup2_x2
    //   97: dup2_x1
    //   98: pop2
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   104: pop
    //   105: ldc 1660936324
    //   107: ldc 1441406757
    //   109: dup2
    //   110: ishl
    //   111: ishl
    //   112: iadd
    //   113: iconst_0
    //   114: ior
    //   115: ldc 1091698753
    //   117: iand
    //   118: iadd
    //   119: swap
    //   120: goto -> 37
    //   123: swap
    //   124: ldc -125471037
    //   126: ldc 857740213
    //   128: ior
    //   129: ldc -73041931
    //   131: ixor
    //   132: dup2
    //   133: if_icmpge -> 194
    //   136: pop
    //   137: dup2
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   143: bipush #106
    //   145: isub
    //   146: iconst_4
    //   147: ixor
    //   148: dup
    //   149: ldc 64512
    //   151: iand
    //   152: bipush #10
    //   154: ishr
    //   155: swap
    //   156: bipush #6
    //   158: ishl
    //   159: ior
    //   160: sipush #217
    //   163: iadd
    //   164: bipush #61
    //   166: isub
    //   167: i2c
    //   168: dup
    //   169: dup2_x2
    //   170: pop2
    //   171: dup2_x2
    //   172: dup2_x1
    //   173: pop2
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   179: pop
    //   180: ldc 1131090709
    //   182: dup
    //   183: iadd
    //   184: iconst_1
    //   185: ior
    //   186: ldc 421583249
    //   188: iand
    //   189: iadd
    //   190: swap
    //   191: goto -> 123
    //   194: pop2
    //   195: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   200: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   210: astore #9
    //   212: aload_1
    //   213: aload #9
    //   215: iload #5
    //   217: i2d
    //   218: iload #7
    //   220: i2d
    //   221: <illegal opcode> JNT : ()Lpw;
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   231: pop2
    //   232: iload #5
    //   234: i2d
    //   235: aload_1
    //   236: aload #9
    //   238: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   243: dadd
    //   244: dstore #10
    //   246: aload_1
    //   247: iload #8
    //   249: istore #13
    //   251: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   256: checkcast java/lang/StringBuilder
    //   259: iload #13
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   266: ldc -1926145378
    //   268: dup
    //   269: ixor
    //   270: iconst_0
    //   271: ixor
    //   272: ldc '䄕씕񕜕윕휕'
    //   274: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   279: checkcast java/lang/StringBuilder
    //   282: goto -> 37
    //   285: goto -> 288
    //   288: aload_0
    //   289: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   294: iconst_5
    //   295: iadd
    //   296: istore #5
    //   298: aload_0
    //   299: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   304: aload_0
    //   305: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   310: iadd
    //   311: aload_0
    //   312: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   317: iadd
    //   318: aload_0
    //   319: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   324: iconst_2
    //   325: idiv
    //   326: iadd
    //   327: istore #6
    //   329: iload #6
    //   331: iconst_4
    //   332: isub
    //   333: istore #7
    //   335: aload_0
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;)Lefi;
    //   341: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   346: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   351: istore #8
    //   353: aload_0
    //   354: <illegal opcode> JNT : (Ljava/lang/Object;)Lefi;
    //   359: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   364: astore #12
    //   366: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   371: checkcast java/lang/StringBuilder
    //   374: aload #12
    //   376: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   381: ldc 873459505
    //   383: ldc -1241389696
    //   385: ishr
    //   386: iconst_0
    //   387: ior
    //   388: ldc 1247809542
    //   390: iand
    //   391: ldc '籤ᑤ'
    //   393: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   398: checkcast java/lang/StringBuilder
    //   401: goto -> 123
  }
  
  public void yr(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 62
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   10: aload_1
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;DD)Z
    //   21: ifeq -> 65
    //   24: aload_1
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   30: ifne -> 65
    //   33: aload_0
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   39: aload_0
    //   40: aload_0
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)Lefi;
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   51: checkcast pd
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   59: goto -> 65
    //   62: goto -> 3
    //   65: aload_0
    //   66: aload_1
    //   67: iload_2
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   73: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 454
    //   3: iadd
    //   4: goto -> 677
    //   7: ldc_w 646459385
    //   10: goto -> 1366
    //   13: dup
    //   14: dup2_x2
    //   15: pop2
    //   16: dup2_x2
    //   17: dup2_x1
    //   18: pop2
    //   19: invokevirtual setCharAt : (IC)V
    //   22: goto -> 921
    //   25: iand
    //   26: bipush #11
    //   28: goto -> 962
    //   31: aaload
    //   32: goto -> 1333
    //   35: ishr
    //   36: swap
    //   37: iconst_1
    //   38: goto -> 107
    //   41: ishl
    //   42: ior
    //   43: goto -> 330
    //   46: ldc_w 1321152599
    //   49: goto -> 391
    //   52: ixor
    //   53: goto -> 67
    //   56: ishl
    //   57: ior
    //   58: goto -> 733
    //   61: sipush #173
    //   64: goto -> 1132
    //   67: ldc_w 862168052
    //   70: goto -> 667
    //   73: isub
    //   74: goto -> 119
    //   77: pop
    //   78: goto -> 1094
    //   81: ldc_w 1656864830
    //   84: goto -> 1214
    //   87: dup
    //   88: goto -> 1057
    //   91: dup
    //   92: goto -> 494
    //   95: ior
    //   96: goto -> 186
    //   99: ishl
    //   100: goto -> 1154
    //   103: iconst_0
    //   104: goto -> 885
    //   107: ishl
    //   108: goto -> 95
    //   111: isub
    //   112: goto -> 103
    //   115: isub
    //   116: goto -> 448
    //   119: ldc_w 239199675
    //   122: goto -> 917
    //   125: lookupswitch default -> 843, 20749076 -> 428, 308570231 -> 1256, 985491516 -> 1256, 1600137478 -> 230, 2126107093 -> 807
    //   176: iadd
    //   177: goto -> 263
    //   180: ldc_w 2119216250
    //   183: goto -> 1277
    //   186: dup
    //   187: goto -> 824
    //   190: pop
    //   191: goto -> 467
    //   194: astore_0
    //   195: new java/lang/invoke/MutableCallSite
    //   198: dup
    //   199: aload_0
    //   200: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   203: areturn
    //   204: iadd
    //   205: goto -> 516
    //   208: aload_2
    //   209: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   212: goto -> 194
    //   215: swap
    //   216: dup
    //   217: invokevirtual length : ()I
    //   220: swap
    //   221: dup_x2
    //   222: pop
    //   223: goto -> 1081
    //   226: ixor
    //   227: goto -> 488
    //   230: aload_0
    //   231: aload #7
    //   233: aload #5
    //   235: aload #6
    //   237: ldc gb
    //   239: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   242: goto -> 1323
    //   245: dup2
    //   246: invokevirtual charAt : (I)C
    //   249: goto -> 1206
    //   252: dup
    //   253: ldc_w 65024
    //   256: goto -> 703
    //   259: iand
    //   260: goto -> 1201
    //   263: ldc_w 316541457
    //   266: goto -> 659
    //   269: i2c
    //   270: goto -> 91
    //   273: swap
    //   274: dup
    //   275: invokevirtual length : ()I
    //   278: swap
    //   279: dup_x2
    //   280: pop
    //   281: goto -> 342
    //   284: bipush #10
    //   286: goto -> 1197
    //   289: pop
    //   290: goto -> 298
    //   293: ishl
    //   294: ior
    //   295: goto -> 1074
    //   298: aload_3
    //   299: iconst_0
    //   300: aaload
    //   301: checkcast java/lang/Integer
    //   304: invokevirtual intValue : ()I
    //   307: istore #4
    //   309: aload_3
    //   310: iconst_1
    //   311: aaload
    //   312: checkcast java/lang/String
    //   315: new java/lang/StringBuilder
    //   318: dup
    //   319: dup2_x1
    //   320: pop2
    //   321: invokespecial <init> : (Ljava/lang/String;)V
    //   324: ldc_w -2043460556
    //   327: goto -> 7
    //   330: bipush #81
    //   332: ixor
    //   333: goto -> 252
    //   336: ldc_w 768143124
    //   339: goto -> 881
    //   342: dup2
    //   343: goto -> 985
    //   346: sipush #191
    //   349: iadd
    //   350: goto -> 931
    //   353: dup
    //   354: dup2_x2
    //   355: pop2
    //   356: dup2_x2
    //   357: dup2_x1
    //   358: pop2
    //   359: invokevirtual setCharAt : (IC)V
    //   362: goto -> 190
    //   365: ishr
    //   366: swap
    //   367: iconst_4
    //   368: goto -> 56
    //   371: ldc_w 105553987
    //   374: goto -> 893
    //   377: aload_3
    //   378: iconst_4
    //   379: aaload
    //   380: checkcast java/lang/Integer
    //   383: invokevirtual intValue : ()I
    //   386: istore #10
    //   388: goto -> 1340
    //   391: isub
    //   392: goto -> 1348
    //   395: iand
    //   396: goto -> 876
    //   399: iadd
    //   400: goto -> 644
    //   403: sipush #228
    //   406: goto -> 1109
    //   409: ldc_w 255328646
    //   412: goto -> 587
    //   415: ldc_w 1078540517
    //   418: iand
    //   419: goto -> 473
    //   422: ldc_w 473492828
    //   425: goto -> 623
    //   428: aload_0
    //   429: aload #7
    //   431: aload #5
    //   433: aload #6
    //   435: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   438: goto -> 1323
    //   441: dup2
    //   442: invokevirtual charAt : (I)C
    //   445: goto -> 944
    //   448: ldc_w 340083372
    //   451: goto -> 1158
    //   454: goto -> 377
    //   457: iadd
    //   458: goto -> 1028
    //   461: ishr
    //   462: swap
    //   463: iconst_0
    //   464: goto -> 627
    //   467: ldc_w 2095569792
    //   470: goto -> 1113
    //   473: iadd
    //   474: goto -> 1194
    //   477: iushr
    //   478: goto -> 284
    //   481: ishr
    //   482: swap
    //   483: bipush #15
    //   485: goto -> 99
    //   488: ldc_w 595707057
    //   491: goto -> 1063
    //   494: dup2_x2
    //   495: pop2
    //   496: dup2_x2
    //   497: dup2_x1
    //   498: pop2
    //   499: invokevirtual setCharAt : (IC)V
    //   502: goto -> 1128
    //   505: i2c
    //   506: goto -> 353
    //   509: ldc_w 65472
    //   512: iand
    //   513: goto -> 739
    //   516: ldc_w 1686618043
    //   519: goto -> 399
    //   522: iadd
    //   523: goto -> 180
    //   526: isub
    //   527: goto -> 403
    //   530: isub
    //   531: goto -> 336
    //   534: sipush #247
    //   537: isub
    //   538: goto -> 830
    //   541: pop2
    //   542: invokevirtual toString : ()Ljava/lang/String;
    //   545: astore #5
    //   547: aload_3
    //   548: iconst_2
    //   549: aaload
    //   550: checkcast java/lang/String
    //   553: new java/lang/StringBuilder
    //   556: dup
    //   557: dup2_x1
    //   558: pop2
    //   559: invokespecial <init> : (Ljava/lang/String;)V
    //   562: ldc_w 336979801
    //   565: goto -> 663
    //   568: ldc_w 893343208
    //   571: goto -> 615
    //   574: dup
    //   575: ldc_w 61440
    //   578: goto -> 1148
    //   581: ldc_w 486049333
    //   584: goto -> 723
    //   587: iadd
    //   588: goto -> 602
    //   591: ishl
    //   592: ior
    //   593: goto -> 709
    //   596: if_icmpge -> 768
    //   599: goto -> 889
    //   602: ldc_w 486049333
    //   605: goto -> 522
    //   608: ishr
    //   609: swap
    //   610: bipush #9
    //   612: goto -> 41
    //   615: isub
    //   616: goto -> 818
    //   619: ixor
    //   620: goto -> 215
    //   623: ixor
    //   624: goto -> 837
    //   627: ishl
    //   628: ior
    //   629: goto -> 925
    //   632: iand
    //   633: bipush #7
    //   635: goto -> 608
    //   638: ldc_w 862168052
    //   641: goto -> 1000
    //   644: swap
    //   645: aastore
    //   646: goto -> 208
    //   649: ldc_w 390286426
    //   652: goto -> 897
    //   655: ior
    //   656: goto -> 505
    //   659: ixor
    //   660: goto -> 125
    //   663: dup
    //   664: goto -> 477
    //   667: isub
    //   668: goto -> 1287
    //   671: ldc_w 1685503560
    //   674: goto -> 115
    //   677: ldc_w 473492828
    //   680: goto -> 1229
    //   683: swap
    //   684: bipush #10
    //   686: ishl
    //   687: ior
    //   688: goto -> 1052
    //   691: ldc_w 1611019689
    //   694: goto -> 1101
    //   697: ldc_w 255328646
    //   700: goto -> 991
    //   703: iand
    //   704: bipush #9
    //   706: goto -> 1004
    //   709: dup
    //   710: ldc_w 65024
    //   713: goto -> 858
    //   716: dup
    //   717: ldc_w 65504
    //   720: goto -> 1169
    //   723: iadd
    //   724: goto -> 975
    //   727: dup
    //   728: ldc 63488
    //   730: goto -> 25
    //   733: bipush #66
    //   735: isub
    //   736: goto -> 1067
    //   739: bipush #6
    //   741: ishr
    //   742: goto -> 683
    //   745: ldc_w 204896737
    //   748: goto -> 619
    //   751: iconst_1
    //   752: goto -> 481
    //   755: dup
    //   756: ldc_w 65532
    //   759: goto -> 1370
    //   762: ldc_w 2095569793
    //   765: goto -> 1210
    //   768: pop2
    //   769: invokevirtual toString : ()Ljava/lang/String;
    //   772: ldc gb
    //   774: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   777: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   780: astore #6
    //   782: aload_3
    //   783: iconst_3
    //   784: aaload
    //   785: checkcast java/lang/String
    //   788: new java/lang/StringBuilder
    //   791: dup
    //   792: dup2_x1
    //   793: pop2
    //   794: invokespecial <init> : (Ljava/lang/String;)V
    //   797: ldc_w -799579023
    //   800: goto -> 1354
    //   803: ixor
    //   804: goto -> 951
    //   807: aload_0
    //   808: aload #7
    //   810: aload #6
    //   812: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   815: goto -> 1323
    //   818: ldc_w 1443397378
    //   821: goto -> 1319
    //   824: ldc_w 65534
    //   827: goto -> 907
    //   830: dup
    //   831: ldc_w 65408
    //   834: goto -> 632
    //   837: ldc_w 105553987
    //   840: goto -> 1174
    //   843: new java/lang/UnsupportedOperationException
    //   846: dup
    //   847: ldc_w 'Unsupported handle type!'
    //   850: invokespecial <init> : (Ljava/lang/String;)V
    //   853: athrow
    //   854: ior
    //   855: goto -> 649
    //   858: iand
    //   859: bipush #9
    //   861: goto -> 1036
    //   864: ishl
    //   865: ior
    //   866: goto -> 955
    //   869: ishr
    //   870: swap
    //   871: bipush #14
    //   873: goto -> 1245
    //   876: bipush #15
    //   878: goto -> 35
    //   881: ixor
    //   882: goto -> 638
    //   885: ixor
    //   886: goto -> 1233
    //   889: pop
    //   890: goto -> 245
    //   893: iadd
    //   894: goto -> 46
    //   897: iand
    //   898: goto -> 273
    //   901: if_icmpge -> 1293
    //   904: goto -> 77
    //   907: iand
    //   908: goto -> 751
    //   911: ishr
    //   912: swap
    //   913: iconst_1
    //   914: goto -> 1273
    //   917: ixor
    //   918: goto -> 568
    //   921: pop
    //   922: goto -> 691
    //   925: dup
    //   926: ldc 64512
    //   928: goto -> 1188
    //   931: sipush #166
    //   934: iadd
    //   935: goto -> 574
    //   938: ldc_w 1321152599
    //   941: goto -> 530
    //   944: sipush #247
    //   947: ixor
    //   948: goto -> 61
    //   951: dup
    //   952: goto -> 1017
    //   955: sipush #249
    //   958: isub
    //   959: goto -> 1358
    //   962: ishr
    //   963: swap
    //   964: iconst_5
    //   965: goto -> 293
    //   968: ishr
    //   969: swap
    //   970: bipush #6
    //   972: goto -> 1085
    //   975: ldc_w 2119216250
    //   978: goto -> 3
    //   981: iadd
    //   982: goto -> 1142
    //   985: if_icmpge -> 541
    //   988: goto -> 1375
    //   991: iadd
    //   992: goto -> 581
    //   995: bipush #104
    //   997: goto -> 111
    //   1000: isub
    //   1001: goto -> 1182
    //   1004: ishr
    //   1005: swap
    //   1006: bipush #7
    //   1008: goto -> 591
    //   1011: iand
    //   1012: bipush #16
    //   1014: goto -> 461
    //   1017: ldc_w 32768
    //   1020: goto -> 395
    //   1023: iconst_1
    //   1024: ior
    //   1025: goto -> 415
    //   1028: goto -> 1117
    //   1031: iconst_1
    //   1032: ior
    //   1033: goto -> 1238
    //   1036: ishr
    //   1037: swap
    //   1038: bipush #7
    //   1040: goto -> 1047
    //   1043: dup2
    //   1044: goto -> 596
    //   1047: ishl
    //   1048: ior
    //   1049: goto -> 1379
    //   1052: dup
    //   1053: iconst_0
    //   1054: goto -> 1011
    //   1057: ldc_w 32768
    //   1060: goto -> 259
    //   1063: iadd
    //   1064: goto -> 1136
    //   1067: sipush #202
    //   1070: ixor
    //   1071: goto -> 755
    //   1074: sipush #168
    //   1077: isub
    //   1078: goto -> 716
    //   1081: dup2
    //   1082: goto -> 901
    //   1085: ishl
    //   1086: ior
    //   1087: goto -> 534
    //   1090: iadd
    //   1091: goto -> 1106
    //   1094: dup2
    //   1095: invokevirtual charAt : (I)C
    //   1098: goto -> 346
    //   1101: dup
    //   1102: ishr
    //   1103: goto -> 1023
    //   1106: goto -> 273
    //   1109: ixor
    //   1110: goto -> 87
    //   1113: dup
    //   1114: goto -> 1221
    //   1117: swap
    //   1118: dup
    //   1119: invokevirtual length : ()I
    //   1122: swap
    //   1123: dup_x2
    //   1124: pop
    //   1125: goto -> 1043
    //   1128: pop
    //   1129: goto -> 81
    //   1132: isub
    //   1133: goto -> 995
    //   1136: ldc_w 939445016
    //   1139: goto -> 176
    //   1142: ldc_w 1686618043
    //   1145: goto -> 1225
    //   1148: iand
    //   1149: bipush #12
    //   1151: goto -> 365
    //   1154: ior
    //   1155: goto -> 1269
    //   1158: iadd
    //   1159: goto -> 1250
    //   1162: ishr
    //   1163: swap
    //   1164: bipush #11
    //   1166: goto -> 864
    //   1169: iand
    //   1170: iconst_5
    //   1171: goto -> 1162
    //   1174: iadd
    //   1175: goto -> 938
    //   1178: iconst_0
    //   1179: goto -> 854
    //   1182: ldc_w 1128217111
    //   1185: goto -> 981
    //   1188: iand
    //   1189: bipush #10
    //   1191: goto -> 968
    //   1194: goto -> 215
    //   1197: ixor
    //   1198: goto -> 1117
    //   1201: bipush #15
    //   1203: goto -> 911
    //   1206: dup
    //   1207: goto -> 509
    //   1210: ixor
    //   1211: goto -> 1090
    //   1214: ldc_w -402460013
    //   1217: imul
    //   1218: goto -> 1031
    //   1221: ishl
    //   1222: goto -> 762
    //   1225: iadd
    //   1226: goto -> 31
    //   1229: ixor
    //   1230: goto -> 371
    //   1233: bipush #106
    //   1235: goto -> 803
    //   1238: ldc_w 1611137125
    //   1241: iand
    //   1242: goto -> 457
    //   1245: ishl
    //   1246: ior
    //   1247: goto -> 727
    //   1250: ldc_w 644533995
    //   1253: goto -> 226
    //   1256: aload_0
    //   1257: aload #7
    //   1259: aload #5
    //   1261: aload #6
    //   1263: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1266: goto -> 1323
    //   1269: iconst_3
    //   1270: goto -> 526
    //   1273: ishl
    //   1274: goto -> 655
    //   1277: iadd
    //   1278: goto -> 422
    //   1281: ldc_w 1106402483
    //   1284: goto -> 73
    //   1287: ldc_w 1128217111
    //   1290: goto -> 204
    //   1293: pop2
    //   1294: invokevirtual toString : ()Ljava/lang/String;
    //   1297: iconst_0
    //   1298: ldc gb
    //   1300: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1303: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1306: astore #7
    //   1308: iload #4
    //   1310: goto -> 1281
    //   1313: bipush #102
    //   1315: ixor
    //   1316: goto -> 269
    //   1319: ixor
    //   1320: goto -> 671
    //   1323: dup
    //   1324: getstatic gb.vqu : [Ljava/lang/invoke/MethodHandle;
    //   1327: swap
    //   1328: iload #10
    //   1330: goto -> 697
    //   1333: dup
    //   1334: ifnonnull -> 1323
    //   1337: goto -> 289
    //   1340: getstatic gb.vqu : [Ljava/lang/invoke/MethodHandle;
    //   1343: iload #10
    //   1345: goto -> 409
    //   1348: ldc_w 768143124
    //   1351: goto -> 52
    //   1354: dup
    //   1355: goto -> 1362
    //   1358: i2c
    //   1359: goto -> 13
    //   1362: imul
    //   1363: goto -> 745
    //   1366: ishl
    //   1367: goto -> 1178
    //   1370: iand
    //   1371: iconst_2
    //   1372: goto -> 869
    //   1375: pop
    //   1376: goto -> 441
    //   1379: sipush #186
    //   1382: ixor
    //   1383: goto -> 1313
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 489
    //   3: ishr
    //   4: swap
    //   5: bipush #12
    //   7: goto -> 896
    //   10: iand
    //   11: goto -> 763
    //   14: ior
    //   15: goto -> 515
    //   18: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   21: goto -> 481
    //   24: iadd
    //   25: goto -> 1393
    //   28: sipush #244
    //   31: goto -> 207
    //   34: dup
    //   35: goto -> 1031
    //   38: iadd
    //   39: goto -> 607
    //   42: i2c
    //   43: goto -> 719
    //   46: if_icmpge -> 1273
    //   49: goto -> 63
    //   52: ldc_w -290240498
    //   55: ldc_w -1619116191
    //   58: iadd
    //   59: ishr
    //   60: goto -> 746
    //   63: pop
    //   64: goto -> 148
    //   67: iconst_0
    //   68: goto -> 767
    //   71: aload_3
    //   72: iconst_0
    //   73: aaload
    //   74: checkcast java/lang/Integer
    //   77: invokevirtual intValue : ()I
    //   80: istore #4
    //   82: aload_3
    //   83: iconst_1
    //   84: aaload
    //   85: checkcast java/lang/String
    //   88: new java/lang/StringBuilder
    //   91: dup
    //   92: dup2_x1
    //   93: pop2
    //   94: invokespecial <init> : (Ljava/lang/String;)V
    //   97: ldc_w -497385610
    //   100: goto -> 601
    //   103: isub
    //   104: goto -> 753
    //   107: ior
    //   108: goto -> 972
    //   111: dup
    //   112: ldc_w 61440
    //   115: iand
    //   116: bipush #12
    //   118: ishr
    //   119: swap
    //   120: iconst_4
    //   121: ishl
    //   122: ior
    //   123: goto -> 345
    //   126: ldc_w 441886975
    //   129: goto -> 527
    //   132: ixor
    //   133: goto -> 1193
    //   136: iadd
    //   137: goto -> 1399
    //   140: iadd
    //   141: goto -> 910
    //   144: ishl
    //   145: goto -> 759
    //   148: dup2
    //   149: invokevirtual charAt : (I)C
    //   152: goto -> 1240
    //   155: ixor
    //   156: goto -> 1067
    //   159: dup
    //   160: ldc_w 65528
    //   163: iand
    //   164: iconst_3
    //   165: ishr
    //   166: swap
    //   167: bipush #13
    //   169: ishl
    //   170: ior
    //   171: goto -> 823
    //   174: ldc_w 32768
    //   177: iand
    //   178: goto -> 595
    //   181: dup2
    //   182: isub
    //   183: isub
    //   184: goto -> 984
    //   187: iconst_0
    //   188: goto -> 742
    //   191: ldc_w 376749312
    //   194: goto -> 126
    //   197: ixor
    //   198: goto -> 262
    //   201: ldc_w 264776012
    //   204: goto -> 197
    //   207: iadd
    //   208: goto -> 382
    //   211: ldc_w 2095361254
    //   214: goto -> 24
    //   217: ior
    //   218: goto -> 551
    //   221: i2c
    //   222: goto -> 1013
    //   225: iconst_1
    //   226: goto -> 1006
    //   229: dup
    //   230: ldc_w 57344
    //   233: iand
    //   234: bipush #13
    //   236: ishr
    //   237: swap
    //   238: iconst_3
    //   239: ishl
    //   240: ior
    //   241: goto -> 1052
    //   244: ldc_w 1494489795
    //   247: goto -> 181
    //   250: iand
    //   251: goto -> 630
    //   254: isub
    //   255: goto -> 655
    //   258: iconst_0
    //   259: goto -> 467
    //   262: lookupswitch default -> 1207, 982310316 -> 18, 1165338626 -> 698, 1351503818 -> 926, 1935190806 -> 659
    //   304: iand
    //   305: goto -> 422
    //   308: iand
    //   309: goto -> 812
    //   312: ishr
    //   313: swap
    //   314: iconst_5
    //   315: goto -> 1077
    //   318: swap
    //   319: dup
    //   320: invokevirtual length : ()I
    //   323: swap
    //   324: dup_x2
    //   325: pop
    //   326: goto -> 396
    //   329: isub
    //   330: goto -> 802
    //   333: isub
    //   334: goto -> 1218
    //   337: ishl
    //   338: goto -> 258
    //   341: isub
    //   342: goto -> 624
    //   345: sipush #144
    //   348: ixor
    //   349: goto -> 1361
    //   352: isub
    //   353: goto -> 1415
    //   356: ldc_w 666417591
    //   359: goto -> 992
    //   362: isub
    //   363: goto -> 28
    //   366: ldc_w 1657257058
    //   369: goto -> 616
    //   372: goto -> 731
    //   375: dup
    //   376: goto -> 174
    //   379: goto -> 318
    //   382: dup
    //   383: goto -> 568
    //   386: ldc_w -463075384
    //   389: goto -> 838
    //   392: iand
    //   393: goto -> 808
    //   396: dup2
    //   397: goto -> 863
    //   400: dup2
    //   401: goto -> 46
    //   404: iand
    //   405: goto -> 225
    //   408: ldc_w -2140222215
    //   411: goto -> 386
    //   414: ior
    //   415: goto -> 221
    //   418: iconst_4
    //   419: goto -> 352
    //   422: iconst_1
    //   423: goto -> 1089
    //   426: dup
    //   427: ifnonnull -> 481
    //   430: goto -> 704
    //   433: ixor
    //   434: goto -> 471
    //   437: iadd
    //   438: goto -> 1042
    //   441: ldc_w 992260118
    //   444: goto -> 1199
    //   447: iand
    //   448: goto -> 498
    //   451: nop
    //   452: nop
    //   453: nop
    //   454: nop
    //   455: nop
    //   456: athrow
    //   457: ishr
    //   458: swap
    //   459: iconst_4
    //   460: goto -> 679
    //   463: pop
    //   464: goto -> 791
    //   467: ior
    //   468: goto -> 1025
    //   471: ldc_w 1339583612
    //   474: goto -> 155
    //   477: iand
    //   478: goto -> 318
    //   481: iload #11
    //   483: ifeq -> 1326
    //   486: goto -> 512
    //   489: goto -> 1129
    //   492: ldc_w 1441410224
    //   495: goto -> 333
    //   498: bipush #11
    //   500: goto -> 312
    //   503: pop
    //   504: goto -> 408
    //   507: ldc 63488
    //   509: goto -> 447
    //   512: goto -> 1350
    //   515: sipush #131
    //   518: goto -> 1385
    //   521: ldc_w 162232435
    //   524: goto -> 968
    //   527: iand
    //   528: goto -> 1100
    //   531: ixor
    //   532: goto -> 441
    //   535: bipush #64
    //   537: iadd
    //   538: goto -> 159
    //   541: ldc_w 451965240
    //   544: goto -> 140
    //   547: dup
    //   548: goto -> 1403
    //   551: bipush #47
    //   553: goto -> 1203
    //   556: ldc_w 6556832
    //   559: goto -> 308
    //   562: sipush #161
    //   565: goto -> 254
    //   568: ldc_w 65534
    //   571: goto -> 404
    //   574: ldc_w 65534
    //   577: goto -> 304
    //   580: dup2
    //   581: invokevirtual charAt : (I)C
    //   584: goto -> 535
    //   587: ixor
    //   588: goto -> 1000
    //   591: iadd
    //   592: goto -> 1306
    //   595: bipush #15
    //   597: ishr
    //   598: goto -> 1344
    //   601: ldc_w -1674803757
    //   604: goto -> 337
    //   607: ldc_w 1105556899
    //   610: goto -> 1085
    //   613: goto -> 71
    //   616: iadd
    //   617: goto -> 851
    //   620: iconst_0
    //   621: goto -> 834
    //   624: ldc_w 1501807084
    //   627: goto -> 665
    //   630: bipush #12
    //   632: goto -> 457
    //   635: ldc_w 1479070870
    //   638: goto -> 1096
    //   641: iadd
    //   642: goto -> 547
    //   645: ixor
    //   646: goto -> 978
    //   649: sipush #221
    //   652: goto -> 996
    //   655: dup
    //   656: goto -> 1187
    //   659: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   662: goto -> 481
    //   665: iadd
    //   666: goto -> 1168
    //   669: ldc_w 332734671
    //   672: goto -> 1224
    //   675: ishl
    //   676: goto -> 414
    //   679: ishl
    //   680: goto -> 1232
    //   683: dup
    //   684: ldc_w 61440
    //   687: iand
    //   688: bipush #12
    //   690: ishr
    //   691: swap
    //   692: iconst_4
    //   693: ishl
    //   694: ior
    //   695: goto -> 42
    //   698: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   701: goto -> 481
    //   704: pop
    //   705: goto -> 613
    //   708: ishr
    //   709: swap
    //   710: bipush #13
    //   712: goto -> 675
    //   715: ixor
    //   716: goto -> 635
    //   719: dup
    //   720: dup2_x2
    //   721: pop2
    //   722: dup2_x2
    //   723: dup2_x1
    //   724: pop2
    //   725: invokevirtual setCharAt : (IC)V
    //   728: goto -> 463
    //   731: swap
    //   732: dup
    //   733: invokevirtual length : ()I
    //   736: swap
    //   737: dup_x2
    //   738: pop
    //   739: goto -> 1122
    //   742: ior
    //   743: goto -> 1158
    //   746: sipush #24844
    //   749: ixor
    //   750: goto -> 1381
    //   753: ldc_w 1501807084
    //   756: goto -> 1228
    //   759: ior
    //   760: goto -> 797
    //   763: iconst_3
    //   764: goto -> 708
    //   767: ior
    //   768: goto -> 556
    //   771: dup
    //   772: goto -> 574
    //   775: ldc_w 1339583612
    //   778: goto -> 531
    //   781: ior
    //   782: goto -> 418
    //   785: ldc_w 2119538386
    //   788: goto -> 1311
    //   791: ldc_w 814139824
    //   794: goto -> 52
    //   797: bipush #47
    //   799: goto -> 1236
    //   802: ldc_w 1000755842
    //   805: goto -> 136
    //   808: iadd
    //   809: goto -> 379
    //   812: swap
    //   813: dup
    //   814: invokevirtual length : ()I
    //   817: swap
    //   818: dup_x2
    //   819: pop
    //   820: goto -> 400
    //   823: bipush #24
    //   825: iadd
    //   826: goto -> 111
    //   829: bipush #74
    //   831: goto -> 362
    //   834: iadd
    //   835: goto -> 1340
    //   838: ixor
    //   839: goto -> 900
    //   842: ldc_w 1180534601
    //   845: goto -> 103
    //   848: goto -> 812
    //   851: ldc_w 63462153
    //   854: goto -> 437
    //   857: ldc_w 92799445
    //   860: goto -> 392
    //   863: if_icmpge -> 869
    //   866: goto -> 1265
    //   869: pop2
    //   870: invokevirtual toString : ()Ljava/lang/String;
    //   873: astore #5
    //   875: aload_3
    //   876: iconst_2
    //   877: aaload
    //   878: checkcast java/lang/String
    //   881: new java/lang/StringBuilder
    //   884: dup
    //   885: dup2_x1
    //   886: pop2
    //   887: invokespecial <init> : (Ljava/lang/String;)V
    //   890: ldc_w -1751145131
    //   893: goto -> 244
    //   896: ishl
    //   897: goto -> 107
    //   900: iconst_0
    //   901: goto -> 1377
    //   904: ldc_w 666417591
    //   907: goto -> 132
    //   910: ldc_w 2095361254
    //   913: goto -> 38
    //   916: ldc_w 1000755842
    //   919: goto -> 591
    //   922: iadd
    //   923: goto -> 366
    //   926: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   929: goto -> 481
    //   932: pop2
    //   933: invokevirtual toString : ()Ljava/lang/String;
    //   936: iconst_0
    //   937: ldc gb
    //   939: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   942: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   945: astore #6
    //   947: aload_3
    //   948: iconst_3
    //   949: aaload
    //   950: checkcast java/lang/String
    //   953: new java/lang/StringBuilder
    //   956: dup
    //   957: dup2_x1
    //   958: pop2
    //   959: invokespecial <init> : (Ljava/lang/String;)V
    //   962: ldc_w 1555862967
    //   965: goto -> 1152
    //   968: ixor
    //   969: goto -> 775
    //   972: sipush #128
    //   975: goto -> 1247
    //   978: ldc_w 1960477817
    //   981: goto -> 922
    //   984: iadd
    //   985: goto -> 187
    //   988: iconst_4
    //   989: goto -> 3
    //   992: ixor
    //   993: goto -> 521
    //   996: ixor
    //   997: goto -> 1146
    //   1000: ldc_w 1843665657
    //   1003: goto -> 645
    //   1006: ishr
    //   1007: swap
    //   1008: bipush #15
    //   1010: goto -> 144
    //   1013: dup
    //   1014: dup2_x2
    //   1015: pop2
    //   1016: dup2_x2
    //   1017: dup2_x1
    //   1018: pop2
    //   1019: invokevirtual setCharAt : (IC)V
    //   1022: goto -> 503
    //   1025: ldc_w 4541851
    //   1028: goto -> 477
    //   1031: dup2_x2
    //   1032: pop2
    //   1033: dup2_x2
    //   1034: dup2_x1
    //   1035: pop2
    //   1036: invokevirtual setCharAt : (IC)V
    //   1039: goto -> 1322
    //   1042: ldc_w 793232274
    //   1045: goto -> 715
    //   1048: ior
    //   1049: goto -> 857
    //   1052: dup
    //   1053: ldc 64512
    //   1055: iand
    //   1056: bipush #10
    //   1058: ishr
    //   1059: swap
    //   1060: bipush #6
    //   1062: ishl
    //   1063: ior
    //   1064: goto -> 1315
    //   1067: ldc_w 992260118
    //   1070: goto -> 1251
    //   1073: iadd
    //   1074: goto -> 211
    //   1077: ishl
    //   1078: goto -> 14
    //   1081: iadd
    //   1082: goto -> 67
    //   1085: isub
    //   1086: goto -> 916
    //   1089: ishr
    //   1090: swap
    //   1091: bipush #15
    //   1093: goto -> 1118
    //   1096: isub
    //   1097: goto -> 201
    //   1100: iconst_1
    //   1101: goto -> 1048
    //   1104: ldc_w 1180534601
    //   1107: goto -> 341
    //   1110: getstatic gb.vqu : [Ljava/lang/invoke/MethodHandle;
    //   1113: iload #10
    //   1115: goto -> 904
    //   1118: ishl
    //   1119: goto -> 217
    //   1122: dup2
    //   1123: if_icmpge -> 932
    //   1126: goto -> 1164
    //   1129: iconst_0
    //   1130: istore #11
    //   1132: aload_3
    //   1133: iconst_4
    //   1134: aaload
    //   1135: checkcast java/lang/Integer
    //   1138: invokevirtual intValue : ()I
    //   1141: istore #10
    //   1143: goto -> 1110
    //   1146: sipush #227
    //   1149: goto -> 1389
    //   1152: ldc_w 1170685263
    //   1155: goto -> 1081
    //   1158: ldc_w 26493537
    //   1161: goto -> 1336
    //   1164: pop
    //   1165: goto -> 580
    //   1168: ldc_w 451965240
    //   1171: goto -> 1073
    //   1174: sipush #194
    //   1177: goto -> 641
    //   1180: dup2
    //   1181: invokevirtual charAt : (I)C
    //   1184: goto -> 375
    //   1187: ldc_w 61440
    //   1190: goto -> 250
    //   1193: ldc_w 162232435
    //   1196: goto -> 433
    //   1199: isub
    //   1200: goto -> 842
    //   1203: iadd
    //   1204: goto -> 829
    //   1207: new java/lang/UnsupportedOperationException
    //   1210: dup
    //   1211: ldc_w 'Unsupported handle type!'
    //   1214: invokespecial <init> : (Ljava/lang/String;)V
    //   1217: athrow
    //   1218: ldc_w 333349781
    //   1221: goto -> 587
    //   1224: iand
    //   1225: goto -> 1357
    //   1228: iadd
    //   1229: goto -> 541
    //   1232: ior
    //   1233: goto -> 1174
    //   1236: iadd
    //   1237: goto -> 1269
    //   1240: sipush #218
    //   1243: ixor
    //   1244: goto -> 562
    //   1247: isub
    //   1248: goto -> 649
    //   1251: isub
    //   1252: goto -> 1104
    //   1255: astore_0
    //   1256: new java/lang/invoke/MutableCallSite
    //   1259: dup
    //   1260: aload_0
    //   1261: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1264: areturn
    //   1265: pop
    //   1266: goto -> 1180
    //   1269: i2c
    //   1270: goto -> 34
    //   1273: pop2
    //   1274: invokevirtual toString : ()Ljava/lang/String;
    //   1277: ldc gb
    //   1279: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1282: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1285: invokevirtual returnType : ()Ljava/lang/Class;
    //   1288: astore #7
    //   1290: aload_0
    //   1291: aload #6
    //   1293: aload #5
    //   1295: aload #7
    //   1297: iload #4
    //   1299: goto -> 785
    //   1302: iand
    //   1303: goto -> 988
    //   1306: swap
    //   1307: aastore
    //   1308: goto -> 1350
    //   1311: ixor
    //   1312: goto -> 492
    //   1315: sipush #203
    //   1318: iadd
    //   1319: goto -> 683
    //   1322: pop
    //   1323: goto -> 191
    //   1326: dup
    //   1327: getstatic gb.vqu : [Ljava/lang/invoke/MethodHandle;
    //   1330: swap
    //   1331: iload #10
    //   1333: goto -> 356
    //   1336: iand
    //   1337: goto -> 731
    //   1340: dup
    //   1341: goto -> 1409
    //   1344: swap
    //   1345: iconst_1
    //   1346: ishl
    //   1347: goto -> 781
    //   1350: aload_2
    //   1351: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1354: goto -> 1255
    //   1357: iadd
    //   1358: goto -> 848
    //   1361: dup
    //   1362: ldc_w 65024
    //   1365: iand
    //   1366: bipush #9
    //   1368: ishr
    //   1369: swap
    //   1370: bipush #7
    //   1372: ishl
    //   1373: ior
    //   1374: goto -> 229
    //   1377: ior
    //   1378: goto -> 669
    //   1381: iadd
    //   1382: goto -> 372
    //   1385: isub
    //   1386: goto -> 771
    //   1389: isub
    //   1390: goto -> 620
    //   1393: ldc_w 1105556899
    //   1396: goto -> 329
    //   1399: aaload
    //   1400: goto -> 426
    //   1403: ldc_w 65520
    //   1406: goto -> 1302
    //   1409: ldc_w 65528
    //   1412: goto -> 10
    //   1415: dup
    //   1416: goto -> 507
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\gb.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */