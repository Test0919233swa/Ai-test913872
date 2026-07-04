import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum kdg {
  crv, gmh, kha;
  
  public static final MethodHandle[] cti;
  
  static {
    // Byte code:
    //   0: ldc -825704045
    //   2: ldc 1440825223
    //   4: iushr
    //   5: bipush #21
    //   7: ior
    //   8: ldc -1704837027
    //   10: iand
    //   11: anewarray java/lang/invoke/MethodHandle
    //   14: putstatic kdg.cti : [Ljava/lang/invoke/MethodHandle;
    //   17: goto -> 248
    //   20: ldc 1873555928
    //   22: dup
    //   23: iushr
    //   24: iconst_0
    //   25: ior
    //   26: ldc 245863056
    //   28: iand
    //   29: ldc '¿肎±肏肹´'
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   36: checkcast java/lang/StringBuilder
    //   39: goto -> 251
    //   42: pop2
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   48: iconst_2
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   54: checkcast kdg
    //   57: putstatic kdg.kha : Lkdg;
    //   60: <illegal opcode> JNT : ()[Lkdg;
    //   65: checkcast [Lkdg;
    //   68: putstatic kdg.sut : [Lkdg;
    //   71: return
    //   72: swap
    //   73: ldc -66588775
    //   75: ldc 469186719
    //   77: dup
    //   78: ixor
    //   79: ishl
    //   80: bipush #8
    //   82: ior
    //   83: ldc 54525992
    //   85: iand
    //   86: dup2
    //   87: if_icmpge -> 164
    //   90: pop
    //   91: dup2
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   97: dup
    //   98: ldc 65535
    //   100: iand
    //   101: iconst_0
    //   102: ishr
    //   103: swap
    //   104: bipush #16
    //   106: ishl
    //   107: ior
    //   108: dup
    //   109: iconst_0
    //   110: iand
    //   111: bipush #16
    //   113: ishr
    //   114: swap
    //   115: iconst_0
    //   116: ishl
    //   117: ior
    //   118: sipush #148
    //   121: isub
    //   122: dup
    //   123: ldc 65408
    //   125: iand
    //   126: bipush #7
    //   128: ishr
    //   129: swap
    //   130: bipush #9
    //   132: ishl
    //   133: ior
    //   134: bipush #87
    //   136: isub
    //   137: i2c
    //   138: dup
    //   139: dup2_x2
    //   140: pop2
    //   141: dup2_x2
    //   142: dup2_x1
    //   143: pop2
    //   144: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   149: pop
    //   150: ldc 756699902
    //   152: dup
    //   153: iushr
    //   154: iconst_1
    //   155: ior
    //   156: ldc -2057901805
    //   158: iand
    //   159: iadd
    //   160: swap
    //   161: goto -> 72
    //   164: pop2
    //   165: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   170: iconst_1
    //   171: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   176: checkcast kdg
    //   179: putstatic kdg.gmh : Lkdg;
    //   182: ldc -394013069
    //   184: dup
    //   185: ldc 1121234129
    //   187: ixor
    //   188: imul
    //   189: iconst_0
    //   190: ior
    //   191: ldc -1056302047
    //   193: iand
    //   194: ldc '茰쬱쬱'
    //   196: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   201: checkcast java/lang/StringBuilder
    //   204: goto -> 322
    //   207: pop2
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   213: iconst_0
    //   214: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   219: checkcast kdg
    //   222: putstatic kdg.crv : Lkdg;
    //   225: ldc -1207771717
    //   227: ldc -1530594532
    //   229: iadd
    //   230: iconst_0
    //   231: ior
    //   232: ldc -1574436312
    //   234: iand
    //   235: ldc '吔掔斔悔昔悔朔应'
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   242: checkcast java/lang/StringBuilder
    //   245: goto -> 72
    //   248: goto -> 20
    //   251: swap
    //   252: ldc 597213673
    //   254: ldc -1460938073
    //   256: iushr
    //   257: ldc 4665733
    //   259: ixor
    //   260: dup2
    //   261: if_icmpge -> 207
    //   264: pop
    //   265: dup2
    //   266: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   271: bipush #16
    //   273: ixor
    //   274: sipush #198
    //   277: isub
    //   278: bipush #61
    //   280: ixor
    //   281: dup
    //   282: ldc 32768
    //   284: iand
    //   285: bipush #15
    //   287: ishr
    //   288: swap
    //   289: iconst_1
    //   290: ishl
    //   291: ior
    //   292: sipush #165
    //   295: iadd
    //   296: i2c
    //   297: dup
    //   298: dup2_x2
    //   299: pop2
    //   300: dup2_x2
    //   301: dup2_x1
    //   302: pop2
    //   303: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   308: pop
    //   309: ldc 588472984
    //   311: ldc -30426020
    //   313: iand
    //   314: ldc 570630169
    //   316: ixor
    //   317: iadd
    //   318: swap
    //   319: goto -> 251
    //   322: swap
    //   323: ldc 450554332
    //   325: ldc 1183148920
    //   327: ishr
    //   328: bipush #25
    //   330: ixor
    //   331: dup2
    //   332: if_icmpge -> 42
    //   335: pop
    //   336: dup2
    //   337: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   342: dup
    //   343: ldc 65520
    //   345: iand
    //   346: iconst_4
    //   347: ishr
    //   348: swap
    //   349: bipush #12
    //   351: ishl
    //   352: ior
    //   353: bipush #51
    //   355: ixor
    //   356: dup
    //   357: ldc 61440
    //   359: iand
    //   360: bipush #12
    //   362: ishr
    //   363: swap
    //   364: iconst_4
    //   365: ishl
    //   366: ior
    //   367: dup
    //   368: ldc 63488
    //   370: iand
    //   371: bipush #11
    //   373: ishr
    //   374: swap
    //   375: iconst_5
    //   376: ishl
    //   377: ior
    //   378: bipush #95
    //   380: ixor
    //   381: i2c
    //   382: dup
    //   383: dup2_x2
    //   384: pop2
    //   385: dup2_x2
    //   386: dup2_x1
    //   387: pop2
    //   388: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   393: pop
    //   394: ldc 358304132
    //   396: ldc -1099650525
    //   398: ishl
    //   399: iconst_1
    //   400: ior
    //   401: ldc 1141113289
    //   403: iand
    //   404: iadd
    //   405: swap
    //   406: goto -> 322
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 814
    //   3: sipush #250
    //   6: goto -> 382
    //   9: iconst_0
    //   10: goto -> 910
    //   13: ishr
    //   14: swap
    //   15: iconst_3
    //   16: goto -> 322
    //   19: isub
    //   20: goto -> 439
    //   23: ishr
    //   24: swap
    //   25: iconst_0
    //   26: goto -> 109
    //   29: ixor
    //   30: goto -> 303
    //   33: pop
    //   34: goto -> 1191
    //   37: dup
    //   38: ldc 65408
    //   40: goto -> 999
    //   43: ldc -1542513482
    //   45: goto -> 525
    //   48: swap
    //   49: bipush #7
    //   51: ishl
    //   52: ior
    //   53: goto -> 821
    //   56: bipush #118
    //   58: isub
    //   59: goto -> 90
    //   62: ishr
    //   63: swap
    //   64: bipush #9
    //   66: goto -> 429
    //   69: ldc 1052672
    //   71: goto -> 1030
    //   74: ldc -1038509105
    //   76: ixor
    //   77: goto -> 779
    //   80: ldc 508941
    //   82: goto -> 1223
    //   85: ldc 245225142
    //   87: goto -> 96
    //   90: dup
    //   91: ldc 57344
    //   93: goto -> 914
    //   96: ixor
    //   97: goto -> 507
    //   100: ldc -1583734613
    //   102: goto -> 981
    //   105: ixor
    //   106: goto -> 613
    //   109: ishl
    //   110: ior
    //   111: goto -> 1091
    //   114: ldc 2113886435
    //   116: goto -> 191
    //   119: dup2
    //   120: invokevirtual charAt : (I)C
    //   123: goto -> 218
    //   126: iand
    //   127: goto -> 711
    //   130: isub
    //   131: goto -> 1173
    //   134: dup
    //   135: iconst_0
    //   136: goto -> 529
    //   139: isub
    //   140: goto -> 835
    //   143: swap
    //   144: dup
    //   145: invokevirtual length : ()I
    //   148: swap
    //   149: dup_x2
    //   150: pop
    //   151: goto -> 1278
    //   154: ldc 425343035
    //   156: goto -> 609
    //   159: iadd
    //   160: goto -> 1133
    //   163: isub
    //   164: goto -> 971
    //   167: iadd
    //   168: goto -> 1130
    //   171: i2c
    //   172: goto -> 1151
    //   175: iand
    //   176: bipush #7
    //   178: goto -> 62
    //   181: ldc 2063191116
    //   183: goto -> 308
    //   186: ldc 1675679297
    //   188: goto -> 1098
    //   191: ldc -223021990
    //   193: imul
    //   194: goto -> 74
    //   197: pop
    //   198: goto -> 386
    //   201: ldc 988119083
    //   203: goto -> 1005
    //   206: isub
    //   207: goto -> 154
    //   210: ishl
    //   211: goto -> 1076
    //   214: iadd
    //   215: goto -> 260
    //   218: dup
    //   219: goto -> 364
    //   222: ldc 440001732
    //   224: goto -> 19
    //   227: ldc 1934903005
    //   229: goto -> 1136
    //   232: iconst_0
    //   233: goto -> 480
    //   236: dup
    //   237: ldc 57344
    //   239: goto -> 898
    //   242: pop
    //   243: goto -> 201
    //   246: iadd
    //   247: goto -> 1227
    //   250: iadd
    //   251: goto -> 467
    //   254: sipush #173
    //   257: goto -> 421
    //   260: ldc 1507841636
    //   262: goto -> 851
    //   265: isub
    //   266: goto -> 624
    //   269: aload_0
    //   270: aload #7
    //   272: aload #5
    //   274: aload #6
    //   276: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   279: goto -> 798
    //   282: dup2
    //   283: goto -> 443
    //   286: aload_0
    //   287: aload #7
    //   289: aload #6
    //   291: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   294: goto -> 798
    //   297: ishr
    //   298: swap
    //   299: iconst_2
    //   300: goto -> 593
    //   303: ldc 1727993584
    //   305: goto -> 265
    //   308: iadd
    //   309: goto -> 222
    //   312: ishl
    //   313: ior
    //   314: goto -> 598
    //   317: iand
    //   318: iconst_0
    //   319: goto -> 512
    //   322: ishl
    //   323: ior
    //   324: goto -> 134
    //   327: ishr
    //   328: swap
    //   329: bipush #13
    //   331: goto -> 1019
    //   334: ldc 440001732
    //   336: goto -> 163
    //   339: ishr
    //   340: swap
    //   341: iconst_3
    //   342: goto -> 458
    //   345: pop
    //   346: goto -> 1289
    //   349: dup
    //   350: ifnonnull -> 798
    //   353: goto -> 33
    //   356: iadd
    //   357: goto -> 1273
    //   360: pop
    //   361: goto -> 119
    //   364: ldc 65024
    //   366: iand
    //   367: goto -> 985
    //   370: dup
    //   371: ldc 65408
    //   373: goto -> 175
    //   376: sipush #207
    //   379: goto -> 130
    //   382: iadd
    //   383: goto -> 254
    //   386: dup2
    //   387: invokevirtual charAt : (I)C
    //   390: goto -> 1179
    //   393: ishr
    //   394: swap
    //   395: bipush #12
    //   397: goto -> 434
    //   400: bipush #15
    //   402: isub
    //   403: goto -> 845
    //   406: ldc 1582309
    //   408: goto -> 105
    //   411: ldc 169821635
    //   413: goto -> 722
    //   416: ldc 941094262
    //   418: goto -> 476
    //   421: ixor
    //   422: goto -> 605
    //   425: iconst_1
    //   426: goto -> 535
    //   429: ishl
    //   430: ior
    //   431: goto -> 400
    //   434: ishl
    //   435: ior
    //   436: goto -> 1144
    //   439: aaload
    //   440: goto -> 349
    //   443: if_icmpge -> 1238
    //   446: goto -> 360
    //   449: ldc 245225142
    //   451: goto -> 1163
    //   454: iadd
    //   455: goto -> 808
    //   458: ishl
    //   459: ior
    //   460: goto -> 693
    //   463: isub
    //   464: goto -> 171
    //   467: ldc 1507841636
    //   469: goto -> 817
    //   472: iadd
    //   473: goto -> 85
    //   476: isub
    //   477: goto -> 874
    //   480: ior
    //   481: goto -> 892
    //   484: ixor
    //   485: goto -> 1045
    //   488: aload_3
    //   489: iconst_4
    //   490: aaload
    //   491: checkcast java/lang/Integer
    //   494: invokevirtual intValue : ()I
    //   497: istore #10
    //   499: goto -> 552
    //   502: ldc 1626485745
    //   504: goto -> 582
    //   507: ldc 169821635
    //   509: goto -> 548
    //   512: ishr
    //   513: swap
    //   514: bipush #16
    //   516: goto -> 680
    //   519: dup
    //   520: ldc 61440
    //   522: goto -> 1124
    //   525: ishl
    //   526: goto -> 232
    //   529: iand
    //   530: bipush #16
    //   532: goto -> 23
    //   535: ior
    //   536: goto -> 80
    //   539: ishr
    //   540: swap
    //   541: iconst_4
    //   542: goto -> 1305
    //   545: goto -> 143
    //   548: iadd
    //   549: goto -> 904
    //   552: getstatic kdg.cti : [Ljava/lang/invoke/MethodHandle;
    //   555: iload #10
    //   557: goto -> 1233
    //   560: isub
    //   561: goto -> 792
    //   564: dup2
    //   565: invokevirtual charAt : (I)C
    //   568: goto -> 867
    //   571: dup2_x2
    //   572: pop2
    //   573: dup2_x2
    //   574: dup2_x1
    //   575: pop2
    //   576: invokevirtual setCharAt : (IC)V
    //   579: goto -> 345
    //   582: ixor
    //   583: goto -> 227
    //   586: aload_2
    //   587: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   590: goto -> 758
    //   593: ishl
    //   594: ior
    //   595: goto -> 37
    //   598: sipush #199
    //   601: isub
    //   602: goto -> 1070
    //   605: iconst_3
    //   606: goto -> 775
    //   609: iadd
    //   610: goto -> 449
    //   613: swap
    //   614: dup
    //   615: invokevirtual length : ()I
    //   618: swap
    //   619: dup_x2
    //   620: pop
    //   621: goto -> 995
    //   624: lookupswitch default -> 1102, 379241126 -> 920, 1097943426 -> 879, 1381137080 -> 286, 1648025016 -> 269, 1860513506 -> 269
    //   676: pop
    //   677: goto -> 564
    //   680: ishl
    //   681: ior
    //   682: goto -> 519
    //   685: ishl
    //   686: goto -> 425
    //   689: pop
    //   690: goto -> 114
    //   693: bipush #99
    //   695: isub
    //   696: goto -> 831
    //   699: ldc 1211443102
    //   701: goto -> 1113
    //   704: ldc_w 1141293710
    //   707: iadd
    //   708: goto -> 1084
    //   711: swap
    //   712: dup
    //   713: invokevirtual length : ()I
    //   716: swap
    //   717: dup_x2
    //   718: pop
    //   719: goto -> 282
    //   722: iadd
    //   723: goto -> 855
    //   726: ldc_w 1764381517
    //   729: goto -> 935
    //   732: ldc 65535
    //   734: goto -> 783
    //   737: dup
    //   738: goto -> 571
    //   741: sipush #164
    //   744: ixor
    //   745: goto -> 370
    //   748: iadd
    //   749: goto -> 502
    //   752: iand
    //   753: bipush #14
    //   755: goto -> 297
    //   758: astore_0
    //   759: new java/lang/invoke/MutableCallSite
    //   762: dup
    //   763: aload_0
    //   764: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   767: areturn
    //   768: sipush #242
    //   771: iadd
    //   772: goto -> 56
    //   775: ixor
    //   776: goto -> 1295
    //   779: iadd
    //   780: goto -> 545
    //   783: iand
    //   784: goto -> 1140
    //   787: ldc 2063191116
    //   789: goto -> 1080
    //   792: ldc_w 880546339
    //   795: goto -> 29
    //   798: dup
    //   799: getstatic kdg.cti : [Ljava/lang/invoke/MethodHandle;
    //   802: swap
    //   803: iload #10
    //   805: goto -> 416
    //   808: sipush #174
    //   811: goto -> 246
    //   814: goto -> 488
    //   817: iadd
    //   818: goto -> 787
    //   821: dup
    //   822: ldc 65520
    //   824: goto -> 1034
    //   827: isub
    //   828: goto -> 1301
    //   831: i2c
    //   832: goto -> 737
    //   835: ldc_w 1708424996
    //   838: goto -> 250
    //   841: i2c
    //   842: goto -> 1058
    //   845: dup
    //   846: ldc 65535
    //   848: goto -> 317
    //   851: iadd
    //   852: goto -> 181
    //   855: ldc_w 1226316406
    //   858: goto -> 991
    //   861: ldc_w 1708424996
    //   864: goto -> 214
    //   867: sipush #226
    //   870: isub
    //   871: goto -> 3
    //   874: ldc 425343035
    //   876: goto -> 472
    //   879: aload_0
    //   880: aload #7
    //   882: aload #5
    //   884: aload #6
    //   886: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   889: goto -> 798
    //   892: ldc_w 42573447
    //   895: goto -> 126
    //   898: iand
    //   899: bipush #13
    //   901: goto -> 339
    //   904: ldc_w 1226316406
    //   907: goto -> 356
    //   910: ior
    //   911: goto -> 69
    //   914: iand
    //   915: bipush #13
    //   917: goto -> 13
    //   920: aload_0
    //   921: aload #7
    //   923: aload #5
    //   925: aload #6
    //   927: ldc kdg
    //   929: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   932: goto -> 798
    //   935: iadd
    //   936: goto -> 186
    //   939: if_icmpge -> 1310
    //   942: goto -> 676
    //   945: ldc_w -1109227718
    //   948: goto -> 1015
    //   951: pop2
    //   952: invokevirtual toString : ()Ljava/lang/String;
    //   955: iconst_0
    //   956: ldc kdg
    //   958: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   961: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   964: astore #7
    //   966: iload #4
    //   968: goto -> 726
    //   971: swap
    //   972: aastore
    //   973: goto -> 586
    //   976: iand
    //   977: iconst_3
    //   978: goto -> 327
    //   981: iushr
    //   982: goto -> 406
    //   985: bipush #9
    //   987: ishr
    //   988: goto -> 48
    //   991: iadd
    //   992: goto -> 699
    //   995: dup2
    //   996: goto -> 939
    //   999: iand
    //   1000: bipush #7
    //   1002: goto -> 1282
    //   1005: ldc_w 1864531144
    //   1008: goto -> 685
    //   1011: isub
    //   1012: goto -> 1167
    //   1015: ior
    //   1016: goto -> 9
    //   1019: ishl
    //   1020: ior
    //   1021: goto -> 236
    //   1024: ldc_w 1442983588
    //   1027: goto -> 484
    //   1030: iand
    //   1031: goto -> 143
    //   1034: iand
    //   1035: iconst_4
    //   1036: goto -> 393
    //   1039: if_icmpge -> 951
    //   1042: goto -> 197
    //   1045: ldc_w 1903980950
    //   1048: goto -> 1011
    //   1051: ishr
    //   1052: swap
    //   1053: bipush #16
    //   1055: goto -> 210
    //   1058: dup
    //   1059: dup2_x2
    //   1060: pop2
    //   1061: dup2_x2
    //   1062: dup2_x1
    //   1063: pop2
    //   1064: invokevirtual setCharAt : (IC)V
    //   1067: goto -> 689
    //   1070: bipush #124
    //   1072: iadd
    //   1073: goto -> 741
    //   1076: ior
    //   1077: goto -> 376
    //   1080: iadd
    //   1081: goto -> 334
    //   1084: ldc_w 2055256252
    //   1087: ixor
    //   1088: goto -> 159
    //   1091: dup
    //   1092: ldc_w 65528
    //   1095: goto -> 976
    //   1098: ixor
    //   1099: goto -> 1024
    //   1102: new java/lang/UnsupportedOperationException
    //   1105: dup
    //   1106: ldc_w 'Unsupported handle type!'
    //   1109: invokespecial <init> : (Ljava/lang/String;)V
    //   1112: athrow
    //   1113: isub
    //   1114: goto -> 861
    //   1117: dup
    //   1118: ldc_w 49152
    //   1121: goto -> 752
    //   1124: iand
    //   1125: bipush #12
    //   1127: goto -> 539
    //   1130: goto -> 613
    //   1133: goto -> 711
    //   1136: isub
    //   1137: goto -> 1185
    //   1140: iconst_0
    //   1141: goto -> 1051
    //   1144: sipush #130
    //   1147: isub
    //   1148: goto -> 768
    //   1151: dup
    //   1152: dup2_x2
    //   1153: pop2
    //   1154: dup2_x2
    //   1155: dup2_x1
    //   1156: pop2
    //   1157: invokevirtual setCharAt : (IC)V
    //   1160: goto -> 242
    //   1163: ixor
    //   1164: goto -> 411
    //   1167: ldc_w 251494067
    //   1170: goto -> 748
    //   1173: sipush #178
    //   1176: goto -> 463
    //   1179: bipush #75
    //   1181: iadd
    //   1182: goto -> 1117
    //   1185: ldc_w 1093913898
    //   1188: goto -> 560
    //   1191: aload_3
    //   1192: iconst_0
    //   1193: aaload
    //   1194: checkcast java/lang/Integer
    //   1197: invokevirtual intValue : ()I
    //   1200: istore #4
    //   1202: aload_3
    //   1203: iconst_1
    //   1204: aaload
    //   1205: checkcast java/lang/String
    //   1208: new java/lang/StringBuilder
    //   1211: dup
    //   1212: dup2_x1
    //   1213: pop2
    //   1214: invokespecial <init> : (Ljava/lang/String;)V
    //   1217: ldc_w -1054396880
    //   1220: goto -> 100
    //   1223: iand
    //   1224: goto -> 167
    //   1227: sipush #218
    //   1230: goto -> 827
    //   1233: ldc 941094262
    //   1235: goto -> 206
    //   1238: pop2
    //   1239: invokevirtual toString : ()Ljava/lang/String;
    //   1242: ldc kdg
    //   1244: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1247: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1250: astore #6
    //   1252: aload_3
    //   1253: iconst_3
    //   1254: aaload
    //   1255: checkcast java/lang/String
    //   1258: new java/lang/StringBuilder
    //   1261: dup
    //   1262: dup2_x1
    //   1263: pop2
    //   1264: invokespecial <init> : (Ljava/lang/String;)V
    //   1267: ldc_w 1586481867
    //   1270: goto -> 945
    //   1273: ldc 1211443102
    //   1275: goto -> 139
    //   1278: dup2
    //   1279: goto -> 1039
    //   1282: ishr
    //   1283: swap
    //   1284: bipush #9
    //   1286: goto -> 312
    //   1289: ldc_w 913962543
    //   1292: goto -> 704
    //   1295: sipush #202
    //   1298: goto -> 454
    //   1301: dup
    //   1302: goto -> 732
    //   1305: ishl
    //   1306: ior
    //   1307: goto -> 841
    //   1310: pop2
    //   1311: invokevirtual toString : ()Ljava/lang/String;
    //   1314: astore #5
    //   1316: aload_3
    //   1317: iconst_2
    //   1318: aaload
    //   1319: checkcast java/lang/String
    //   1322: new java/lang/StringBuilder
    //   1325: dup
    //   1326: dup2_x1
    //   1327: pop2
    //   1328: invokespecial <init> : (Ljava/lang/String;)V
    //   1331: ldc_w 1188360949
    //   1334: goto -> 43
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 527
    //   3: isub
    //   4: goto -> 1023
    //   7: ldc_w 1275837329
    //   10: goto -> 1195
    //   13: bipush #55
    //   15: goto -> 662
    //   18: bipush #62
    //   20: iadd
    //   21: goto -> 1276
    //   24: iconst_0
    //   25: goto -> 694
    //   28: sipush #251
    //   31: goto -> 153
    //   34: dup
    //   35: ldc 61440
    //   37: goto -> 585
    //   40: iadd
    //   41: goto -> 1266
    //   44: swap
    //   45: dup
    //   46: invokevirtual length : ()I
    //   49: swap
    //   50: dup_x2
    //   51: pop
    //   52: goto -> 544
    //   55: aload_3
    //   56: iconst_0
    //   57: aaload
    //   58: checkcast java/lang/Integer
    //   61: invokevirtual intValue : ()I
    //   64: istore #4
    //   66: aload_3
    //   67: iconst_1
    //   68: aaload
    //   69: checkcast java/lang/String
    //   72: new java/lang/StringBuilder
    //   75: dup
    //   76: dup2_x1
    //   77: pop2
    //   78: invokespecial <init> : (Ljava/lang/String;)V
    //   81: ldc_w 26718595
    //   84: goto -> 710
    //   87: dup2
    //   88: invokevirtual charAt : (I)C
    //   91: goto -> 122
    //   94: iadd
    //   95: goto -> 676
    //   98: isub
    //   99: goto -> 670
    //   102: isub
    //   103: goto -> 573
    //   106: swap
    //   107: dup
    //   108: invokevirtual length : ()I
    //   111: swap
    //   112: dup_x2
    //   113: pop
    //   114: goto -> 1048
    //   117: isub
    //   118: iushr
    //   119: goto -> 425
    //   122: sipush #155
    //   125: iadd
    //   126: goto -> 1029
    //   129: iconst_0
    //   130: goto -> 262
    //   133: pop
    //   134: goto -> 141
    //   137: iadd
    //   138: goto -> 825
    //   141: ldc_w -1966570841
    //   144: goto -> 1142
    //   147: ldc_w -1112096314
    //   150: goto -> 1006
    //   153: iadd
    //   154: goto -> 243
    //   157: ldc_w -877608317
    //   160: goto -> 217
    //   163: ior
    //   164: goto -> 688
    //   167: iconst_1
    //   168: goto -> 333
    //   171: ldc_w 363182795
    //   174: goto -> 1044
    //   177: ldc_w -150797657
    //   180: iand
    //   181: goto -> 1187
    //   184: pop2
    //   185: invokevirtual toString : ()Ljava/lang/String;
    //   188: astore #5
    //   190: aload_3
    //   191: iconst_2
    //   192: aaload
    //   193: checkcast java/lang/String
    //   196: new java/lang/StringBuilder
    //   199: dup
    //   200: dup2_x1
    //   201: pop2
    //   202: invokespecial <init> : (Ljava/lang/String;)V
    //   205: ldc_w -27351553
    //   208: goto -> 157
    //   211: swap
    //   212: iconst_2
    //   213: ishl
    //   214: goto -> 1148
    //   217: ior
    //   218: goto -> 129
    //   221: ldc_w 67584
    //   224: goto -> 1002
    //   227: iadd
    //   228: goto -> 815
    //   231: dup
    //   232: dup2_x2
    //   233: pop2
    //   234: dup2_x2
    //   235: dup2_x1
    //   236: pop2
    //   237: invokevirtual setCharAt : (IC)V
    //   240: goto -> 968
    //   243: bipush #32
    //   245: goto -> 415
    //   248: iand
    //   249: bipush #11
    //   251: goto -> 1177
    //   254: ior
    //   255: goto -> 872
    //   258: isub
    //   259: goto -> 1271
    //   262: ior
    //   263: goto -> 221
    //   266: iadd
    //   267: goto -> 1183
    //   270: iand
    //   271: goto -> 908
    //   274: iadd
    //   275: goto -> 752
    //   278: pop2
    //   279: invokevirtual toString : ()Ljava/lang/String;
    //   282: ldc kdg
    //   284: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   287: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   290: invokevirtual returnType : ()Ljava/lang/Class;
    //   293: astore #7
    //   295: aload_0
    //   296: aload #6
    //   298: aload #5
    //   300: aload #7
    //   302: iload #4
    //   304: goto -> 171
    //   307: isub
    //   308: goto -> 941
    //   311: swap
    //   312: dup
    //   313: invokevirtual length : ()I
    //   316: swap
    //   317: dup_x2
    //   318: pop
    //   319: goto -> 1123
    //   322: pop
    //   323: goto -> 734
    //   326: goto -> 311
    //   329: isub
    //   330: goto -> 610
    //   333: ior
    //   334: goto -> 886
    //   337: ldc_w 1890814837
    //   340: goto -> 644
    //   343: ldc_w 8396832
    //   346: goto -> 560
    //   349: ldc_w 1375391358
    //   352: goto -> 137
    //   355: iadd
    //   356: goto -> 716
    //   359: ldc_w 510913750
    //   362: goto -> 876
    //   365: sipush #218
    //   368: goto -> 258
    //   371: ldc_w 2143444431
    //   374: goto -> 821
    //   377: bipush #55
    //   379: goto -> 1034
    //   382: pop
    //   383: goto -> 623
    //   386: ishl
    //   387: ior
    //   388: goto -> 703
    //   391: dup
    //   392: dup2_x2
    //   393: pop2
    //   394: dup2_x2
    //   395: dup2_x1
    //   396: pop2
    //   397: invokevirtual setCharAt : (IC)V
    //   400: goto -> 1217
    //   403: ldc_w 516104171
    //   406: goto -> 40
    //   409: bipush #73
    //   411: isub
    //   412: goto -> 1239
    //   415: isub
    //   416: goto -> 1221
    //   419: bipush #17
    //   421: ixor
    //   422: goto -> 472
    //   425: iconst_1
    //   426: ior
    //   427: goto -> 177
    //   430: ishl
    //   431: ior
    //   432: goto -> 419
    //   435: dup
    //   436: goto -> 991
    //   439: iconst_0
    //   440: istore #11
    //   442: aload_3
    //   443: iconst_4
    //   444: aaload
    //   445: checkcast java/lang/Integer
    //   448: invokevirtual intValue : ()I
    //   451: istore #10
    //   453: goto -> 979
    //   456: if_icmpge -> 184
    //   459: goto -> 382
    //   462: bipush #35
    //   464: goto -> 266
    //   467: bipush #68
    //   469: goto -> 1229
    //   472: bipush #57
    //   474: iadd
    //   475: goto -> 18
    //   478: iadd
    //   479: goto -> 403
    //   482: nop
    //   483: nop
    //   484: nop
    //   485: nop
    //   486: nop
    //   487: athrow
    //   488: ishr
    //   489: swap
    //   490: iconst_4
    //   491: goto -> 568
    //   494: isub
    //   495: goto -> 630
    //   498: iand
    //   499: iconst_3
    //   500: goto -> 1108
    //   503: iadd
    //   504: goto -> 1017
    //   507: bipush #99
    //   509: goto -> 1013
    //   512: goto -> 55
    //   515: ldc_w 1284773624
    //   518: goto -> 1165
    //   521: ldc_w 555176186
    //   524: goto -> 3
    //   527: goto -> 439
    //   530: isub
    //   531: goto -> 515
    //   534: astore_0
    //   535: new java/lang/invoke/MutableCallSite
    //   538: dup
    //   539: aload_0
    //   540: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   543: areturn
    //   544: dup2
    //   545: goto -> 456
    //   548: iand
    //   549: goto -> 1225
    //   552: iadd
    //   553: goto -> 24
    //   556: i2c
    //   557: goto -> 231
    //   560: iand
    //   561: goto -> 311
    //   564: isub
    //   565: goto -> 597
    //   568: ishl
    //   569: ior
    //   570: goto -> 972
    //   573: ldc_w 2012422221
    //   576: goto -> 1119
    //   579: ldc_w 341522613
    //   582: goto -> 530
    //   585: iand
    //   586: bipush #12
    //   588: goto -> 488
    //   591: ldc_w 357483138
    //   594: goto -> 494
    //   597: ldc_w 1284773624
    //   600: goto -> 355
    //   603: dup
    //   604: ifnonnull -> 1065
    //   607: goto -> 1115
    //   610: iconst_1
    //   611: goto -> 163
    //   614: goto -> 106
    //   617: iand
    //   618: bipush #12
    //   620: goto -> 930
    //   623: dup2
    //   624: invokevirtual charAt : (I)C
    //   627: goto -> 409
    //   630: ldc_w 510913750
    //   633: goto -> 503
    //   636: isub
    //   637: goto -> 1245
    //   640: ixor
    //   641: goto -> 28
    //   644: ixor
    //   645: goto -> 579
    //   648: ldc_w 1074449421
    //   651: goto -> 770
    //   654: ixor
    //   655: goto -> 521
    //   658: isub
    //   659: goto -> 959
    //   662: ixor
    //   663: goto -> 936
    //   666: isub
    //   667: goto -> 365
    //   670: ldc_w 2039102045
    //   673: goto -> 274
    //   676: ldc_w 287428430
    //   679: goto -> 904
    //   682: dup
    //   683: ldc 61440
    //   685: goto -> 617
    //   688: ldc_w 189274117
    //   691: goto -> 270
    //   694: ior
    //   695: goto -> 648
    //   698: bipush #106
    //   700: goto -> 1104
    //   703: dup
    //   704: ldc_w 65528
    //   707: goto -> 498
    //   710: ldc_w 422347293
    //   713: goto -> 552
    //   716: ldc_w 357483138
    //   719: goto -> 1073
    //   722: bipush #14
    //   724: ishr
    //   725: goto -> 211
    //   728: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   731: goto -> 1065
    //   734: dup2
    //   735: invokevirtual charAt : (I)C
    //   738: goto -> 1152
    //   741: ixor
    //   742: goto -> 831
    //   745: aload_2
    //   746: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   749: goto -> 534
    //   752: ldc_w 1832517057
    //   755: goto -> 741
    //   758: ixor
    //   759: goto -> 507
    //   762: ixor
    //   763: goto -> 467
    //   766: iadd
    //   767: goto -> 1161
    //   770: iand
    //   771: goto -> 44
    //   774: pop2
    //   775: invokevirtual toString : ()Ljava/lang/String;
    //   778: iconst_0
    //   779: ldc kdg
    //   781: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   784: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   787: astore #6
    //   789: aload_3
    //   790: iconst_3
    //   791: aaload
    //   792: checkcast java/lang/String
    //   795: new java/lang/StringBuilder
    //   798: dup
    //   799: dup2_x1
    //   800: pop2
    //   801: invokespecial <init> : (Ljava/lang/String;)V
    //   804: ldc_w 2016757185
    //   807: goto -> 1130
    //   810: bipush #8
    //   812: goto -> 640
    //   815: ldc_w 1134594753
    //   818: goto -> 926
    //   821: isub
    //   822: goto -> 1038
    //   825: ldc_w 516104171
    //   828: goto -> 766
    //   831: lookupswitch default -> 1093, 45198537 -> 1233, 76234093 -> 728, 391599876 -> 880, 448611609 -> 1059
    //   872: iconst_0
    //   873: goto -> 1173
    //   876: iadd
    //   877: goto -> 349
    //   880: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   883: goto -> 1065
    //   886: ldc_w 204226755
    //   889: goto -> 548
    //   892: ldc_w 2091582062
    //   895: goto -> 227
    //   898: ldc_w 341522613
    //   901: goto -> 564
    //   904: ixor
    //   905: goto -> 1211
    //   908: iadd
    //   909: goto -> 326
    //   912: goto -> 745
    //   915: isub
    //   916: goto -> 1206
    //   919: ldc_w 49152
    //   922: iand
    //   923: goto -> 722
    //   926: isub
    //   927: goto -> 1087
    //   930: ishr
    //   931: swap
    //   932: iconst_4
    //   933: goto -> 386
    //   936: bipush #70
    //   938: goto -> 666
    //   941: ldc_w 894230520
    //   944: goto -> 636
    //   947: bipush #110
    //   949: goto -> 964
    //   952: goto -> 44
    //   955: ixor
    //   956: goto -> 898
    //   959: bipush #124
    //   961: goto -> 915
    //   964: ixor
    //   965: goto -> 462
    //   968: pop
    //   969: goto -> 147
    //   972: sipush #184
    //   975: isub
    //   976: goto -> 556
    //   979: getstatic kdg.cti : [Ljava/lang/invoke/MethodHandle;
    //   982: iload #10
    //   984: goto -> 1251
    //   987: pop
    //   988: goto -> 87
    //   991: dup2_x2
    //   992: pop2
    //   993: dup2_x2
    //   994: dup2_x1
    //   995: pop2
    //   996: invokevirtual setCharAt : (IC)V
    //   999: goto -> 133
    //   1002: iand
    //   1003: goto -> 106
    //   1006: ldc_w -1288346660
    //   1009: dup_x1
    //   1010: goto -> 117
    //   1013: iadd
    //   1014: goto -> 377
    //   1017: ldc_w 1375391358
    //   1020: goto -> 478
    //   1023: ldc_w 106120638
    //   1026: goto -> 94
    //   1029: bipush #40
    //   1031: goto -> 1191
    //   1034: isub
    //   1035: goto -> 698
    //   1038: ldc_w 894230520
    //   1041: goto -> 102
    //   1044: ixor
    //   1045: goto -> 892
    //   1048: dup2
    //   1049: if_icmpge -> 774
    //   1052: goto -> 987
    //   1055: iadd
    //   1056: goto -> 1136
    //   1059: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1062: goto -> 1065
    //   1065: iload #11
    //   1067: ifeq -> 1077
    //   1070: goto -> 912
    //   1073: isub
    //   1074: goto -> 359
    //   1077: dup
    //   1078: getstatic kdg.cti : [Ljava/lang/invoke/MethodHandle;
    //   1081: swap
    //   1082: iload #10
    //   1084: goto -> 371
    //   1087: ldc_w 583850872
    //   1090: goto -> 654
    //   1093: new java/lang/UnsupportedOperationException
    //   1096: dup
    //   1097: ldc_w 'Unsupported handle type!'
    //   1100: invokespecial <init> : (Ljava/lang/String;)V
    //   1103: athrow
    //   1104: iadd
    //   1105: goto -> 1156
    //   1108: ishr
    //   1109: swap
    //   1110: bipush #13
    //   1112: goto -> 430
    //   1115: pop
    //   1116: goto -> 512
    //   1119: iadd
    //   1120: goto -> 337
    //   1123: dup2
    //   1124: if_icmpge -> 278
    //   1127: goto -> 322
    //   1130: ldc_w -1287172707
    //   1133: goto -> 254
    //   1136: ldc_w 1890814837
    //   1139: goto -> 955
    //   1142: ldc_w -1776919153
    //   1145: goto -> 329
    //   1148: ior
    //   1149: goto -> 1201
    //   1152: dup
    //   1153: goto -> 919
    //   1156: bipush #101
    //   1158: goto -> 762
    //   1161: aaload
    //   1162: goto -> 603
    //   1165: iadd
    //   1166: goto -> 591
    //   1169: iadd
    //   1170: goto -> 167
    //   1173: ior
    //   1174: goto -> 343
    //   1177: ishr
    //   1178: swap
    //   1179: iconst_5
    //   1180: goto -> 1257
    //   1183: i2c
    //   1184: goto -> 391
    //   1187: iadd
    //   1188: goto -> 952
    //   1191: ixor
    //   1192: goto -> 13
    //   1195: ldc_w -2068348501
    //   1198: goto -> 1169
    //   1201: bipush #92
    //   1203: goto -> 758
    //   1206: bipush #81
    //   1208: goto -> 1262
    //   1211: ldc_w 1312222146
    //   1214: goto -> 98
    //   1217: pop
    //   1218: goto -> 7
    //   1221: i2c
    //   1222: goto -> 435
    //   1225: iadd
    //   1226: goto -> 614
    //   1229: ixor
    //   1230: goto -> 810
    //   1233: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1236: goto -> 1065
    //   1239: dup
    //   1240: ldc 63488
    //   1242: goto -> 248
    //   1245: ldc_w 2012422221
    //   1248: goto -> 1055
    //   1251: ldc_w 2143444431
    //   1254: goto -> 307
    //   1257: ishl
    //   1258: ior
    //   1259: goto -> 682
    //   1262: iadd
    //   1263: goto -> 947
    //   1266: swap
    //   1267: aastore
    //   1268: goto -> 745
    //   1271: bipush #100
    //   1273: goto -> 658
    //   1276: sipush #230
    //   1279: isub
    //   1280: goto -> 34
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\kdg.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */