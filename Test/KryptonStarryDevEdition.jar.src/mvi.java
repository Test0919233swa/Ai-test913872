import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum mvi {
  ee, io, nra;
  
  public static final MethodHandle[] xks;
  
  static {
    // Byte code:
    //   0: ldc -714004612
    //   2: ldc -1034544239
    //   4: iand
    //   5: ldc -1068498171
    //   7: ixor
    //   8: anewarray java/lang/invoke/MethodHandle
    //   11: putstatic mvi.xks : [Ljava/lang/invoke/MethodHandle;
    //   14: goto -> 47
    //   17: pop2
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   23: iconst_2
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   29: checkcast mvi
    //   32: putstatic mvi.nra : Lmvi;
    //   35: <illegal opcode> JNT : ()[Lmvi;
    //   40: checkcast [Lmvi;
    //   43: putstatic mvi.zws : [Lmvi;
    //   46: return
    //   47: goto -> 230
    //   50: swap
    //   51: ldc 1466153420
    //   53: ldc 1317687495
    //   55: swap
    //   56: imul
    //   57: bipush #8
    //   59: ior
    //   60: ldc -2060419032
    //   62: iand
    //   63: dup2
    //   64: if_icmpge -> 17
    //   67: pop
    //   68: dup2
    //   69: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   74: dup
    //   75: ldc 65534
    //   77: iand
    //   78: iconst_1
    //   79: ishr
    //   80: swap
    //   81: bipush #15
    //   83: ishl
    //   84: ior
    //   85: sipush #176
    //   88: ixor
    //   89: sipush #216
    //   92: ixor
    //   93: dup
    //   94: ldc 57344
    //   96: iand
    //   97: bipush #13
    //   99: ishr
    //   100: swap
    //   101: iconst_3
    //   102: ishl
    //   103: ior
    //   104: dup
    //   105: ldc 65535
    //   107: iand
    //   108: iconst_0
    //   109: ishr
    //   110: swap
    //   111: bipush #16
    //   113: ishl
    //   114: ior
    //   115: i2c
    //   116: dup
    //   117: dup2_x2
    //   118: pop2
    //   119: dup2_x2
    //   120: dup2_x1
    //   121: pop2
    //   122: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   127: pop
    //   128: ldc 1575093374
    //   130: dup
    //   131: isub
    //   132: iconst_1
    //   133: ixor
    //   134: iadd
    //   135: swap
    //   136: goto -> 50
    //   139: swap
    //   140: ldc 945396224
    //   142: ldc 241416825
    //   144: iushr
    //   145: bipush #24
    //   147: ixor
    //   148: dup2
    //   149: if_icmpge -> 368
    //   152: pop
    //   153: dup2
    //   154: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   159: dup
    //   160: ldc 65024
    //   162: iand
    //   163: bipush #9
    //   165: ishr
    //   166: swap
    //   167: bipush #7
    //   169: ishl
    //   170: ior
    //   171: dup
    //   172: ldc 65472
    //   174: iand
    //   175: bipush #6
    //   177: ishr
    //   178: swap
    //   179: bipush #10
    //   181: ishl
    //   182: ior
    //   183: bipush #17
    //   185: isub
    //   186: dup
    //   187: ldc 65024
    //   189: iand
    //   190: bipush #9
    //   192: ishr
    //   193: swap
    //   194: bipush #7
    //   196: ishl
    //   197: ior
    //   198: sipush #201
    //   201: ixor
    //   202: i2c
    //   203: dup
    //   204: dup2_x2
    //   205: pop2
    //   206: dup2_x2
    //   207: dup2_x1
    //   208: pop2
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   214: pop
    //   215: ldc 1578022798
    //   217: ldc -68002778
    //   219: ishr
    //   220: iconst_1
    //   221: ior
    //   222: ldc 1954562049
    //   224: iand
    //   225: iadd
    //   226: swap
    //   227: goto -> 139
    //   230: ldc 1521529590
    //   232: ldc -1111427249
    //   234: iadd
    //   235: ldc 410102341
    //   237: ixor
    //   238: ldc '\\tഉԉఉ'
    //   240: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   245: checkcast java/lang/StringBuilder
    //   248: goto -> 139
    //   251: pop2
    //   252: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   257: iconst_1
    //   258: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   263: checkcast mvi
    //   266: putstatic mvi.io : Lmvi;
    //   269: ldc -761097041
    //   271: ldc -931555106
    //   273: swap
    //   274: isub
    //   275: iconst_0
    //   276: ior
    //   277: ldc 577680
    //   279: iand
    //   280: ldc '샄Å胄䃂샂䃂胃상'
    //   282: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   287: checkcast java/lang/StringBuilder
    //   290: goto -> 50
    //   293: swap
    //   294: ldc -2141935503
    //   296: ldc -1675868241
    //   298: imul
    //   299: iconst_0
    //   300: ior
    //   301: ldc 34406792
    //   303: iand
    //   304: dup2
    //   305: if_icmpge -> 251
    //   308: pop
    //   309: dup2
    //   310: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   315: bipush #71
    //   317: isub
    //   318: sipush #130
    //   321: isub
    //   322: sipush #169
    //   325: iadd
    //   326: dup
    //   327: ldc 63488
    //   329: iand
    //   330: bipush #11
    //   332: ishr
    //   333: swap
    //   334: iconst_5
    //   335: ishl
    //   336: ior
    //   337: bipush #68
    //   339: isub
    //   340: i2c
    //   341: dup
    //   342: dup2_x2
    //   343: pop2
    //   344: dup2_x2
    //   345: dup2_x1
    //   346: pop2
    //   347: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   352: pop
    //   353: ldc -1135414766
    //   355: ldc -1628148239
    //   357: ixor
    //   358: iconst_1
    //   359: ior
    //   360: ldc -670023667
    //   362: iand
    //   363: iadd
    //   364: swap
    //   365: goto -> 293
    //   368: pop2
    //   369: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   374: iconst_0
    //   375: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   380: checkcast mvi
    //   383: putstatic mvi.ee : Lmvi;
    //   386: ldc 1073589257
    //   388: ldc -656344618
    //   390: ixor
    //   391: ldc -417507873
    //   393: ixor
    //   394: ldc '㠤栤뀤㠤耤栤逤堤'
    //   396: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   401: checkcast java/lang/StringBuilder
    //   404: goto -> 293
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1083
    //   3: dup
    //   4: ldc 64512
    //   6: goto -> 1027
    //   9: ishl
    //   10: ior
    //   11: goto -> 942
    //   14: iadd
    //   15: goto -> 1021
    //   18: getstatic mvi.xks : [Ljava/lang/invoke/MethodHandle;
    //   21: iload #10
    //   23: goto -> 908
    //   26: ishl
    //   27: ior
    //   28: goto -> 1123
    //   31: ldc 992535963
    //   33: goto -> 314
    //   36: ldc 681739318
    //   38: goto -> 991
    //   41: dup
    //   42: dup2_x2
    //   43: pop2
    //   44: dup2_x2
    //   45: dup2_x1
    //   46: pop2
    //   47: invokevirtual setCharAt : (IC)V
    //   50: goto -> 476
    //   53: ishr
    //   54: swap
    //   55: iconst_5
    //   56: goto -> 1411
    //   59: ior
    //   60: goto -> 1145
    //   63: dup
    //   64: ldc 63488
    //   66: goto -> 194
    //   69: iadd
    //   70: goto -> 824
    //   73: if_icmpge -> 534
    //   76: goto -> 1158
    //   79: iand
    //   80: goto -> 1378
    //   83: bipush #66
    //   85: goto -> 999
    //   88: swap
    //   89: dup
    //   90: invokevirtual length : ()I
    //   93: swap
    //   94: dup_x2
    //   95: pop
    //   96: goto -> 720
    //   99: aload_0
    //   100: aload #7
    //   102: aload #6
    //   104: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   107: goto -> 220
    //   110: iand
    //   111: goto -> 296
    //   114: ior
    //   115: goto -> 517
    //   118: ishr
    //   119: swap
    //   120: bipush #15
    //   122: goto -> 1259
    //   125: ldc -1720735767
    //   127: goto -> 1397
    //   130: pop
    //   131: goto -> 1135
    //   134: goto -> 1326
    //   137: aload_0
    //   138: aload #7
    //   140: aload #5
    //   142: aload #6
    //   144: ldc mvi
    //   146: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   149: goto -> 220
    //   152: swap
    //   153: aastore
    //   154: goto -> 521
    //   157: ishr
    //   158: swap
    //   159: iconst_4
    //   160: goto -> 870
    //   163: iadd
    //   164: goto -> 613
    //   167: bipush #74
    //   169: goto -> 1179
    //   172: astore_0
    //   173: new java/lang/invoke/MutableCallSite
    //   176: dup
    //   177: aload_0
    //   178: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   181: areturn
    //   182: isub
    //   183: goto -> 751
    //   186: dup
    //   187: goto -> 936
    //   190: ior
    //   191: goto -> 83
    //   194: iand
    //   195: bipush #11
    //   197: goto -> 1207
    //   200: new java/lang/UnsupportedOperationException
    //   203: dup
    //   204: ldc 'Unsupported handle type!'
    //   206: invokespecial <init> : (Ljava/lang/String;)V
    //   209: athrow
    //   210: dup
    //   211: ldc 57344
    //   213: goto -> 260
    //   216: ior
    //   217: goto -> 710
    //   220: dup
    //   221: getstatic mvi.xks : [Ljava/lang/invoke/MethodHandle;
    //   224: swap
    //   225: iload #10
    //   227: goto -> 1197
    //   230: ldc 61440
    //   232: goto -> 1183
    //   235: isub
    //   236: goto -> 186
    //   239: ldc 65528
    //   241: goto -> 490
    //   244: iand
    //   245: bipush #13
    //   247: goto -> 814
    //   250: if_icmpge -> 1086
    //   253: goto -> 445
    //   256: iconst_0
    //   257: goto -> 288
    //   260: iand
    //   261: bipush #13
    //   263: goto -> 528
    //   266: isub
    //   267: goto -> 366
    //   270: ldc 75265
    //   272: goto -> 932
    //   275: iadd
    //   276: goto -> 747
    //   279: ior
    //   280: goto -> 1033
    //   283: ldc 1265962238
    //   285: goto -> 1061
    //   288: ior
    //   289: goto -> 1299
    //   292: isub
    //   293: goto -> 167
    //   296: bipush #15
    //   298: goto -> 691
    //   301: i2c
    //   302: goto -> 1003
    //   305: ishr
    //   306: goto -> 841
    //   309: ldc 1518823728
    //   311: goto -> 409
    //   314: iushr
    //   315: goto -> 1341
    //   318: ldc -1506476282
    //   320: goto -> 1320
    //   323: ldc 233329568
    //   325: goto -> 1351
    //   328: ixor
    //   329: goto -> 323
    //   332: dup
    //   333: goto -> 239
    //   336: ishr
    //   337: swap
    //   338: iconst_4
    //   339: goto -> 973
    //   342: iand
    //   343: goto -> 1419
    //   346: ior
    //   347: goto -> 920
    //   350: ldc 325215537
    //   352: goto -> 328
    //   355: iconst_0
    //   356: ishr
    //   357: goto -> 771
    //   360: ldc -666610613
    //   362: ixor
    //   363: goto -> 424
    //   366: ldc 958649351
    //   368: goto -> 1383
    //   371: dup
    //   372: ldc 57344
    //   374: goto -> 244
    //   377: bipush #11
    //   379: goto -> 53
    //   382: ldc 1518823728
    //   384: goto -> 1119
    //   387: iconst_3
    //   388: goto -> 1313
    //   391: ldc 405342526
    //   393: goto -> 761
    //   396: aload_0
    //   397: aload #7
    //   399: aload #5
    //   401: aload #6
    //   403: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   406: goto -> 220
    //   409: isub
    //   410: goto -> 1369
    //   413: dup
    //   414: ldc 65520
    //   416: goto -> 836
    //   419: ishl
    //   420: ior
    //   421: goto -> 413
    //   424: iadd
    //   425: goto -> 134
    //   428: ixor
    //   429: goto -> 332
    //   432: ishl
    //   433: ior
    //   434: goto -> 1287
    //   437: ior
    //   438: goto -> 449
    //   441: isub
    //   442: goto -> 864
    //   445: pop
    //   446: goto -> 857
    //   449: bipush #117
    //   451: goto -> 275
    //   454: bipush #12
    //   456: goto -> 157
    //   459: isub
    //   460: goto -> 1387
    //   463: ldc 65535
    //   465: iand
    //   466: goto -> 355
    //   469: dup2
    //   470: invokevirtual charAt : (I)C
    //   473: goto -> 786
    //   476: pop
    //   477: goto -> 125
    //   480: isub
    //   481: goto -> 586
    //   484: bipush #20
    //   486: ixor
    //   487: goto -> 845
    //   490: iand
    //   491: goto -> 387
    //   494: sipush #250
    //   497: goto -> 292
    //   500: iadd
    //   501: goto -> 391
    //   504: bipush #15
    //   506: goto -> 924
    //   509: isub
    //   510: goto -> 152
    //   513: ixor
    //   514: goto -> 88
    //   517: i2c
    //   518: goto -> 1305
    //   521: aload_2
    //   522: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   525: goto -> 172
    //   528: ishr
    //   529: swap
    //   530: iconst_3
    //   531: goto -> 26
    //   534: pop2
    //   535: invokevirtual toString : ()Ljava/lang/String;
    //   538: ldc mvi
    //   540: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   543: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   546: astore #6
    //   548: aload_3
    //   549: iconst_3
    //   550: aaload
    //   551: checkcast java/lang/String
    //   554: new java/lang/StringBuilder
    //   557: dup
    //   558: dup2_x1
    //   559: pop2
    //   560: invokespecial <init> : (Ljava/lang/String;)V
    //   563: ldc_w 1078225922
    //   566: goto -> 1191
    //   569: goto -> 1419
    //   572: isub
    //   573: goto -> 1293
    //   576: ishr
    //   577: goto -> 1309
    //   580: ldc_w 1294632128
    //   583: goto -> 342
    //   586: aaload
    //   587: goto -> 728
    //   590: ldc_w 38336790
    //   593: goto -> 1071
    //   596: ixor
    //   597: goto -> 309
    //   600: ldc 405342526
    //   602: goto -> 1110
    //   605: ishl
    //   606: goto -> 437
    //   609: dup
    //   610: goto -> 230
    //   613: lookupswitch default -> 200, 520450826 -> 99, 725647565 -> 1166, 848758936 -> 396, 1040320330 -> 137, 2012535329 -> 396
    //   664: pop2
    //   665: invokevirtual toString : ()Ljava/lang/String;
    //   668: astore #5
    //   670: aload_3
    //   671: iconst_2
    //   672: aaload
    //   673: checkcast java/lang/String
    //   676: new java/lang/StringBuilder
    //   679: dup
    //   680: dup2_x1
    //   681: pop2
    //   682: invokespecial <init> : (Ljava/lang/String;)V
    //   685: ldc_w -1460052087
    //   688: goto -> 1051
    //   691: ishr
    //   692: swap
    //   693: iconst_1
    //   694: goto -> 778
    //   697: ishr
    //   698: swap
    //   699: bipush #6
    //   701: goto -> 954
    //   704: ldc_w 32768
    //   707: goto -> 79
    //   710: sipush #212
    //   713: goto -> 1403
    //   716: iadd
    //   717: goto -> 569
    //   720: dup2
    //   721: goto -> 250
    //   724: dup
    //   725: goto -> 463
    //   728: dup
    //   729: ifnonnull -> 220
    //   732: goto -> 1430
    //   735: ishr
    //   736: swap
    //   737: bipush #12
    //   739: goto -> 9
    //   742: ldc 63488
    //   744: goto -> 1393
    //   747: dup
    //   748: goto -> 1039
    //   751: ldc_w 1762985653
    //   754: goto -> 459
    //   757: ixor
    //   758: goto -> 1270
    //   761: ixor
    //   762: goto -> 590
    //   765: ldc_w 1863463236
    //   768: goto -> 509
    //   771: swap
    //   772: bipush #16
    //   774: ishl
    //   775: goto -> 190
    //   778: ishl
    //   779: goto -> 782
    //   782: ior
    //   783: goto -> 1162
    //   786: sipush #188
    //   789: iadd
    //   790: goto -> 914
    //   793: ior
    //   794: goto -> 580
    //   797: dup2
    //   798: goto -> 73
    //   801: iadd
    //   802: goto -> 283
    //   805: dup
    //   806: goto -> 742
    //   809: bipush #12
    //   811: goto -> 336
    //   814: ishr
    //   815: swap
    //   816: iconst_3
    //   817: goto -> 419
    //   820: ior
    //   821: goto -> 494
    //   824: ldc_w 1648863367
    //   827: goto -> 266
    //   830: sipush #181
    //   833: goto -> 235
    //   836: iand
    //   837: iconst_4
    //   838: goto -> 735
    //   841: iconst_0
    //   842: goto -> 1359
    //   845: sipush #237
    //   848: isub
    //   849: goto -> 371
    //   852: bipush #23
    //   854: goto -> 1374
    //   857: dup2
    //   858: invokevirtual charAt : (I)C
    //   861: goto -> 724
    //   864: sipush #215
    //   867: goto -> 428
    //   870: ishl
    //   871: goto -> 59
    //   874: ishr
    //   875: swap
    //   876: iconst_1
    //   877: goto -> 1355
    //   880: ldc 1265962238
    //   882: goto -> 1187
    //   885: goto -> 88
    //   888: ldc_w 38336790
    //   891: goto -> 928
    //   894: aload_3
    //   895: iconst_4
    //   896: aaload
    //   897: checkcast java/lang/Integer
    //   900: invokevirtual intValue : ()I
    //   903: istore #10
    //   905: goto -> 18
    //   908: ldc_w 243794600
    //   911: goto -> 572
    //   914: sipush #193
    //   917: goto -> 441
    //   920: iconst_0
    //   921: goto -> 279
    //   924: ixor
    //   925: goto -> 609
    //   928: ixor
    //   929: goto -> 959
    //   932: iand
    //   933: goto -> 1337
    //   936: ldc_w 32768
    //   939: goto -> 110
    //   942: dup
    //   943: ldc 65534
    //   945: goto -> 1114
    //   948: ldc_w 835215354
    //   951: goto -> 182
    //   954: ishl
    //   955: ior
    //   956: goto -> 63
    //   959: ldc_w 1305876040
    //   962: goto -> 14
    //   965: isub
    //   966: goto -> 977
    //   969: iand
    //   970: goto -> 809
    //   973: ishl
    //   974: goto -> 820
    //   977: ldc_w 1612043550
    //   980: goto -> 500
    //   983: isub
    //   984: goto -> 1249
    //   987: iadd
    //   988: goto -> 600
    //   991: iadd
    //   992: goto -> 880
    //   995: iand
    //   996: goto -> 716
    //   999: isub
    //   1000: goto -> 504
    //   1003: dup
    //   1004: dup2_x2
    //   1005: pop2
    //   1006: dup2_x2
    //   1007: dup2_x1
    //   1008: pop2
    //   1009: invokevirtual setCharAt : (IC)V
    //   1012: goto -> 130
    //   1015: ldc_w 611314315
    //   1018: goto -> 69
    //   1021: ldc_w 1556601000
    //   1024: goto -> 596
    //   1027: iand
    //   1028: bipush #10
    //   1030: goto -> 697
    //   1033: ldc_w 41943045
    //   1036: goto -> 995
    //   1039: ldc 61440
    //   1041: goto -> 969
    //   1044: ldc_w -1818681792
    //   1047: iushr
    //   1048: goto -> 360
    //   1051: ldc_w -551831090
    //   1054: goto -> 1407
    //   1057: iand
    //   1058: goto -> 1326
    //   1061: iadd
    //   1062: goto -> 1264
    //   1065: ldc_w 255014001
    //   1068: goto -> 163
    //   1071: ixor
    //   1072: goto -> 1129
    //   1075: ixor
    //   1076: goto -> 382
    //   1079: isub
    //   1080: goto -> 1015
    //   1083: goto -> 894
    //   1086: pop2
    //   1087: invokevirtual toString : ()Ljava/lang/String;
    //   1090: iconst_0
    //   1091: ldc mvi
    //   1093: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1096: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1099: astore #7
    //   1101: iload #4
    //   1103: goto -> 350
    //   1106: dup2
    //   1107: goto -> 1345
    //   1110: ixor
    //   1111: goto -> 888
    //   1114: iand
    //   1115: iconst_1
    //   1116: goto -> 118
    //   1119: isub
    //   1120: goto -> 36
    //   1123: bipush #55
    //   1125: iadd
    //   1126: goto -> 3
    //   1129: ldc_w 1305876040
    //   1132: goto -> 1203
    //   1135: ldc_w -666610614
    //   1138: goto -> 1044
    //   1141: ixor
    //   1142: goto -> 805
    //   1145: sipush #187
    //   1148: goto -> 757
    //   1151: dup2
    //   1152: invokevirtual charAt : (I)C
    //   1155: goto -> 484
    //   1158: pop
    //   1159: goto -> 1151
    //   1162: i2c
    //   1163: goto -> 41
    //   1166: aload_0
    //   1167: aload #7
    //   1169: aload #5
    //   1171: aload #6
    //   1173: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1176: goto -> 220
    //   1179: isub
    //   1180: goto -> 830
    //   1183: iand
    //   1184: goto -> 454
    //   1187: iadd
    //   1188: goto -> 765
    //   1191: ldc_w 1586667647
    //   1194: goto -> 576
    //   1197: ldc_w 243794600
    //   1200: goto -> 965
    //   1203: iadd
    //   1204: goto -> 1363
    //   1207: ishr
    //   1208: swap
    //   1209: iconst_5
    //   1210: goto -> 432
    //   1213: aload_3
    //   1214: iconst_0
    //   1215: aaload
    //   1216: checkcast java/lang/Integer
    //   1219: invokevirtual intValue : ()I
    //   1222: istore #4
    //   1224: aload_3
    //   1225: iconst_1
    //   1226: aaload
    //   1227: checkcast java/lang/String
    //   1230: new java/lang/StringBuilder
    //   1233: dup
    //   1234: dup2_x1
    //   1235: pop2
    //   1236: invokespecial <init> : (Ljava/lang/String;)V
    //   1239: ldc_w -659656734
    //   1242: goto -> 31
    //   1245: pop
    //   1246: goto -> 469
    //   1249: ldc_w 995900559
    //   1252: goto -> 1079
    //   1255: dup
    //   1256: goto -> 704
    //   1259: ishl
    //   1260: ior
    //   1261: goto -> 210
    //   1264: ldc_w 1863463236
    //   1267: goto -> 480
    //   1270: sipush #211
    //   1273: goto -> 1141
    //   1276: dup2_x2
    //   1277: pop2
    //   1278: dup2_x2
    //   1279: dup2_x1
    //   1280: pop2
    //   1281: invokevirtual setCharAt : (IC)V
    //   1284: goto -> 1415
    //   1287: bipush #58
    //   1289: ixor
    //   1290: goto -> 301
    //   1293: ldc_w 1612043550
    //   1296: goto -> 987
    //   1299: ldc_w 454312968
    //   1302: goto -> 1057
    //   1305: dup
    //   1306: goto -> 1276
    //   1309: iconst_0
    //   1310: goto -> 513
    //   1313: ishr
    //   1314: swap
    //   1315: bipush #13
    //   1317: goto -> 605
    //   1320: ldc_w -1544185362
    //   1323: goto -> 305
    //   1326: swap
    //   1327: dup
    //   1328: invokevirtual length : ()I
    //   1331: swap
    //   1332: dup_x2
    //   1333: pop
    //   1334: goto -> 797
    //   1337: iadd
    //   1338: goto -> 885
    //   1341: iconst_0
    //   1342: goto -> 793
    //   1345: if_icmpge -> 664
    //   1348: goto -> 1245
    //   1351: isub
    //   1352: goto -> 948
    //   1355: ishl
    //   1356: goto -> 114
    //   1359: ior
    //   1360: goto -> 270
    //   1363: ldc_w 1556601000
    //   1366: goto -> 1075
    //   1369: ldc 681739318
    //   1371: goto -> 801
    //   1374: iadd
    //   1375: goto -> 1255
    //   1378: bipush #15
    //   1380: goto -> 874
    //   1383: ixor
    //   1384: goto -> 1065
    //   1387: ldc_w 1144979960
    //   1390: goto -> 983
    //   1393: iand
    //   1394: goto -> 377
    //   1397: ldc_w 1880562883
    //   1400: goto -> 346
    //   1403: iadd
    //   1404: goto -> 852
    //   1407: iushr
    //   1408: goto -> 256
    //   1411: ishl
    //   1412: goto -> 216
    //   1415: pop
    //   1416: goto -> 318
    //   1419: swap
    //   1420: dup
    //   1421: invokevirtual length : ()I
    //   1424: swap
    //   1425: dup_x2
    //   1426: pop
    //   1427: goto -> 1106
    //   1430: pop
    //   1431: goto -> 1213
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 595
    //   3: iadd
    //   4: goto -> 455
    //   7: dup
    //   8: goto -> 1253
    //   11: aload_2
    //   12: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   15: goto -> 667
    //   18: ldc_w 2010182706
    //   21: goto -> 410
    //   24: ldc_w 989297268
    //   27: goto -> 30
    //   30: ldc_w -1244777887
    //   33: goto -> 944
    //   36: dup
    //   37: goto -> 570
    //   40: sipush #238
    //   43: goto -> 853
    //   46: iadd
    //   47: goto -> 1007
    //   50: bipush #14
    //   52: goto -> 982
    //   55: pop2
    //   56: invokevirtual toString : ()Ljava/lang/String;
    //   59: ldc mvi
    //   61: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   64: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   67: invokevirtual returnType : ()Ljava/lang/Class;
    //   70: astore #7
    //   72: aload_0
    //   73: aload #6
    //   75: aload #5
    //   77: aload #7
    //   79: iload #4
    //   81: goto -> 1213
    //   84: ldc_w 762890997
    //   87: goto -> 648
    //   90: ior
    //   91: goto -> 1307
    //   94: iadd
    //   95: goto -> 624
    //   98: ldc_w -222186016
    //   101: goto -> 1013
    //   104: swap
    //   105: dup
    //   106: invokevirtual length : ()I
    //   109: swap
    //   110: dup_x2
    //   111: pop
    //   112: goto -> 1128
    //   115: ior
    //   116: goto -> 952
    //   119: ior
    //   120: goto -> 209
    //   123: goto -> 468
    //   126: iadd
    //   127: goto -> 213
    //   130: ldc_w 1009038910
    //   133: goto -> 525
    //   136: aload_3
    //   137: iconst_0
    //   138: aaload
    //   139: checkcast java/lang/Integer
    //   142: invokevirtual intValue : ()I
    //   145: istore #4
    //   147: aload_3
    //   148: iconst_1
    //   149: aaload
    //   150: checkcast java/lang/String
    //   153: new java/lang/StringBuilder
    //   156: dup
    //   157: dup2_x1
    //   158: pop2
    //   159: invokespecial <init> : (Ljava/lang/String;)V
    //   162: ldc_w -1210151483
    //   165: goto -> 575
    //   168: dup
    //   169: goto -> 399
    //   172: i2c
    //   173: goto -> 823
    //   176: sipush #202
    //   179: goto -> 460
    //   182: isub
    //   183: goto -> 717
    //   186: iand
    //   187: goto -> 652
    //   190: isub
    //   191: goto -> 514
    //   194: ixor
    //   195: goto -> 1268
    //   198: sipush #180
    //   201: iadd
    //   202: goto -> 541
    //   205: iadd
    //   206: goto -> 998
    //   209: iconst_0
    //   210: goto -> 1341
    //   213: aaload
    //   214: goto -> 896
    //   217: if_icmpge -> 55
    //   220: goto -> 713
    //   223: isub
    //   224: goto -> 1138
    //   227: if_icmpge -> 1042
    //   230: goto -> 537
    //   233: iadd
    //   234: goto -> 1258
    //   237: ldc_w -810441493
    //   240: ishl
    //   241: goto -> 1264
    //   244: ldc_w 1700299897
    //   247: goto -> 1313
    //   250: ixor
    //   251: ixor
    //   252: goto -> 1363
    //   255: ldc_w 1402273179
    //   258: goto -> 1235
    //   261: ldc_w 647381027
    //   264: goto -> 857
    //   267: bipush #31
    //   269: isub
    //   270: goto -> 198
    //   273: ishr
    //   274: swap
    //   275: bipush #10
    //   277: goto -> 977
    //   280: goto -> 104
    //   283: ldc_w 674037986
    //   286: goto -> 382
    //   289: dup
    //   290: ldc 65472
    //   292: goto -> 308
    //   295: dup2
    //   296: goto -> 772
    //   299: dup
    //   300: iconst_0
    //   301: goto -> 548
    //   304: dup
    //   305: goto -> 1154
    //   308: iand
    //   309: bipush #6
    //   311: goto -> 273
    //   314: ishr
    //   315: swap
    //   316: bipush #12
    //   318: goto -> 1003
    //   321: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   324: goto -> 1103
    //   327: ixor
    //   328: goto -> 909
    //   331: lookupswitch default -> 1174, 738582498 -> 1203, 860747436 -> 1353, 1645751366 -> 321, 1880463417 -> 519
    //   372: ixor
    //   373: goto -> 1247
    //   376: sipush #237
    //   379: goto -> 327
    //   382: iand
    //   383: goto -> 468
    //   386: ixor
    //   387: goto -> 699
    //   390: pop
    //   391: goto -> 1190
    //   394: bipush #11
    //   396: goto -> 618
    //   399: ldc 65024
    //   401: goto -> 186
    //   404: dup2
    //   405: ishl
    //   406: ior
    //   407: goto -> 119
    //   410: isub
    //   411: goto -> 1082
    //   414: iadd
    //   415: goto -> 1036
    //   418: iconst_4
    //   419: goto -> 314
    //   422: getstatic mvi.xks : [Ljava/lang/invoke/MethodHandle;
    //   425: iload #10
    //   427: goto -> 479
    //   430: bipush #114
    //   432: goto -> 803
    //   435: isub
    //   436: goto -> 331
    //   439: iand
    //   440: goto -> 394
    //   443: iconst_0
    //   444: goto -> 464
    //   447: ixor
    //   448: goto -> 40
    //   451: iadd
    //   452: goto -> 1219
    //   455: swap
    //   456: aastore
    //   457: goto -> 11
    //   460: ixor
    //   461: goto -> 505
    //   464: ior
    //   465: goto -> 283
    //   468: swap
    //   469: dup
    //   470: invokevirtual length : ()I
    //   473: swap
    //   474: dup_x2
    //   475: pop
    //   476: goto -> 677
    //   479: ldc_w 1274174354
    //   482: goto -> 233
    //   485: ishl
    //   486: goto -> 115
    //   489: sipush #239
    //   492: goto -> 447
    //   495: ldc_w 355009808
    //   498: goto -> 948
    //   501: ixor
    //   502: goto -> 172
    //   505: bipush #34
    //   507: goto -> 768
    //   510: ior
    //   511: goto -> 168
    //   514: bipush #118
    //   516: goto -> 205
    //   519: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   522: goto -> 1103
    //   525: iadd
    //   526: goto -> 564
    //   529: ixor
    //   530: goto -> 7
    //   533: ior
    //   534: goto -> 1123
    //   537: pop
    //   538: goto -> 962
    //   541: sipush #171
    //   544: iadd
    //   545: goto -> 299
    //   548: iand
    //   549: bipush #16
    //   551: goto -> 1168
    //   554: iand
    //   555: goto -> 418
    //   558: ldc_w 1274174354
    //   561: goto -> 1022
    //   564: ldc_w 647381027
    //   567: goto -> 386
    //   570: ldc 65520
    //   572: goto -> 554
    //   575: ldc_w -1129965568
    //   578: goto -> 90
    //   581: isub
    //   582: goto -> 36
    //   585: ldc_w 300763173
    //   588: goto -> 1370
    //   591: ishl
    //   592: goto -> 940
    //   595: goto -> 1290
    //   598: iadd
    //   599: goto -> 934
    //   602: sipush #512
    //   605: goto -> 1330
    //   608: ldc_w 49152
    //   611: goto -> 695
    //   614: isub
    //   615: goto -> 763
    //   618: ishr
    //   619: swap
    //   620: iconst_5
    //   621: goto -> 485
    //   624: ldc_w 422803748
    //   627: goto -> 451
    //   630: dup
    //   631: dup2_x2
    //   632: pop2
    //   633: dup2_x2
    //   634: dup2_x1
    //   635: pop2
    //   636: invokevirtual setCharAt : (IC)V
    //   639: goto -> 1078
    //   642: iand
    //   643: bipush #9
    //   645: goto -> 835
    //   648: iadd
    //   649: goto -> 847
    //   652: bipush #9
    //   654: goto -> 927
    //   657: pop
    //   658: goto -> 1317
    //   661: ldc_w 1850758904
    //   664: goto -> 988
    //   667: astore_0
    //   668: new java/lang/invoke/MutableCallSite
    //   671: dup
    //   672: aload_0
    //   673: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   676: areturn
    //   677: dup2
    //   678: goto -> 227
    //   681: swap
    //   682: dup
    //   683: invokevirtual length : ()I
    //   686: swap
    //   687: dup_x2
    //   688: pop
    //   689: goto -> 295
    //   692: goto -> 681
    //   695: iand
    //   696: goto -> 50
    //   699: ldc_w 762890997
    //   702: goto -> 1088
    //   705: dup
    //   706: goto -> 608
    //   709: ixor
    //   710: goto -> 1132
    //   713: pop
    //   714: goto -> 877
    //   717: ldc_w 1700299897
    //   720: goto -> 414
    //   723: swap
    //   724: bipush #14
    //   726: ishl
    //   727: goto -> 533
    //   730: pop2
    //   731: invokevirtual toString : ()Ljava/lang/String;
    //   734: astore #5
    //   736: aload_3
    //   737: iconst_2
    //   738: aaload
    //   739: checkcast java/lang/String
    //   742: new java/lang/StringBuilder
    //   745: dup
    //   746: dup2_x1
    //   747: pop2
    //   748: invokespecial <init> : (Ljava/lang/String;)V
    //   751: ldc_w 1325050768
    //   754: goto -> 861
    //   757: ldc_w -1239281180
    //   760: goto -> 404
    //   763: bipush #57
    //   765: goto -> 529
    //   768: isub
    //   769: goto -> 705
    //   772: if_icmpge -> 730
    //   775: goto -> 657
    //   778: iadd
    //   779: goto -> 585
    //   782: iadd
    //   783: goto -> 261
    //   786: ldc_w 127124754
    //   789: goto -> 3
    //   792: ishr
    //   793: swap
    //   794: bipush #10
    //   796: goto -> 1098
    //   799: iadd
    //   800: goto -> 692
    //   803: isub
    //   804: goto -> 376
    //   807: ixor
    //   808: goto -> 681
    //   811: dup
    //   812: goto -> 1274
    //   815: ishl
    //   816: ior
    //   817: goto -> 1117
    //   820: goto -> 11
    //   823: dup
    //   824: dup2_x2
    //   825: pop2
    //   826: dup2_x2
    //   827: dup2_x1
    //   828: pop2
    //   829: invokevirtual setCharAt : (IC)V
    //   832: goto -> 973
    //   835: ishr
    //   836: swap
    //   837: bipush #7
    //   839: goto -> 815
    //   842: iconst_2
    //   843: ishr
    //   844: goto -> 723
    //   847: ldc_w 1850758904
    //   850: goto -> 182
    //   853: iadd
    //   854: goto -> 890
    //   857: ixor
    //   858: goto -> 84
    //   861: ldc_w -2050196897
    //   864: goto -> 237
    //   867: ixor
    //   868: goto -> 1349
    //   871: iand
    //   872: bipush #6
    //   874: goto -> 792
    //   877: dup2
    //   878: invokevirtual charAt : (I)C
    //   881: goto -> 1193
    //   884: ldc_w 1911839895
    //   887: goto -> 194
    //   890: sipush #151
    //   893: goto -> 501
    //   896: dup
    //   897: ifnonnull -> 1103
    //   900: goto -> 390
    //   903: sipush #204
    //   906: goto -> 614
    //   909: i2c
    //   910: goto -> 811
    //   913: ixor
    //   914: goto -> 786
    //   917: ishl
    //   918: goto -> 1243
    //   921: ldc_w 93957454
    //   924: goto -> 1324
    //   927: ishr
    //   928: swap
    //   929: bipush #7
    //   931: goto -> 917
    //   934: ldc_w 862384136
    //   937: goto -> 913
    //   940: ior
    //   941: goto -> 489
    //   944: iadd
    //   945: goto -> 1026
    //   948: isub
    //   949: goto -> 884
    //   952: sipush #212
    //   955: goto -> 581
    //   958: iadd
    //   959: goto -> 176
    //   962: dup2
    //   963: invokevirtual charAt : (I)C
    //   966: goto -> 1184
    //   969: ixor
    //   970: goto -> 255
    //   973: pop
    //   974: goto -> 921
    //   977: ishl
    //   978: ior
    //   979: goto -> 1161
    //   982: ishr
    //   983: swap
    //   984: iconst_2
    //   985: goto -> 591
    //   988: isub
    //   989: goto -> 244
    //   992: dup
    //   993: ldc 65024
    //   995: goto -> 642
    //   998: bipush #104
    //   1000: goto -> 958
    //   1003: ishl
    //   1004: goto -> 510
    //   1007: ldc_w 422803748
    //   1010: goto -> 598
    //   1013: ldc_w -112139989
    //   1016: ldc_w -878713940
    //   1019: goto -> 250
    //   1022: iadd
    //   1023: goto -> 130
    //   1026: ldc_w -255480620
    //   1029: goto -> 1345
    //   1032: isub
    //   1033: goto -> 903
    //   1036: ldc_w 139589551
    //   1039: goto -> 94
    //   1042: pop2
    //   1043: invokevirtual toString : ()Ljava/lang/String;
    //   1046: iconst_0
    //   1047: ldc mvi
    //   1049: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1052: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1055: astore #6
    //   1057: aload_3
    //   1058: iconst_3
    //   1059: aaload
    //   1060: checkcast java/lang/String
    //   1063: new java/lang/StringBuilder
    //   1066: dup
    //   1067: dup2_x1
    //   1068: pop2
    //   1069: invokespecial <init> : (Ljava/lang/String;)V
    //   1072: ldc_w 790349832
    //   1075: goto -> 757
    //   1078: pop
    //   1079: goto -> 98
    //   1082: ldc_w 1918427224
    //   1085: goto -> 372
    //   1088: iadd
    //   1089: goto -> 661
    //   1092: ldc_w 183204367
    //   1095: goto -> 867
    //   1098: ishl
    //   1099: ior
    //   1100: goto -> 289
    //   1103: iload #11
    //   1105: ifeq -> 1225
    //   1108: goto -> 820
    //   1111: nop
    //   1112: nop
    //   1113: nop
    //   1114: nop
    //   1115: nop
    //   1116: athrow
    //   1117: dup
    //   1118: ldc 65472
    //   1120: goto -> 871
    //   1123: bipush #117
    //   1125: goto -> 1032
    //   1128: dup2
    //   1129: goto -> 217
    //   1132: ldc_w 127124754
    //   1135: goto -> 126
    //   1138: ldc_w 2027113321
    //   1141: goto -> 969
    //   1144: ldc_w 139589551
    //   1147: goto -> 46
    //   1150: iadd
    //   1151: goto -> 280
    //   1154: ldc_w 65532
    //   1157: iand
    //   1158: goto -> 842
    //   1161: sipush #133
    //   1164: iadd
    //   1165: goto -> 1334
    //   1168: ishr
    //   1169: swap
    //   1170: iconst_0
    //   1171: goto -> 1285
    //   1174: new java/lang/UnsupportedOperationException
    //   1177: dup
    //   1178: ldc 'Unsupported handle type!'
    //   1180: invokespecial <init> : (Ljava/lang/String;)V
    //   1183: athrow
    //   1184: bipush #83
    //   1186: iadd
    //   1187: goto -> 1209
    //   1190: goto -> 136
    //   1193: bipush #87
    //   1195: isub
    //   1196: goto -> 267
    //   1199: pop
    //   1200: goto -> 24
    //   1203: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1206: goto -> 1103
    //   1209: iconst_3
    //   1210: goto -> 190
    //   1213: ldc_w 2030464514
    //   1216: goto -> 223
    //   1219: ldc_w 862384136
    //   1222: goto -> 709
    //   1225: dup
    //   1226: getstatic mvi.xks : [Ljava/lang/invoke/MethodHandle;
    //   1229: swap
    //   1230: iload #10
    //   1232: goto -> 558
    //   1235: isub
    //   1236: goto -> 495
    //   1239: isub
    //   1240: goto -> 1092
    //   1243: ior
    //   1244: goto -> 430
    //   1247: ldc_w 1357058079
    //   1250: goto -> 435
    //   1253: ldc 63488
    //   1255: goto -> 439
    //   1258: ldc_w 1009038910
    //   1261: goto -> 782
    //   1264: iand
    //   1265: goto -> 443
    //   1268: ldc_w 326856051
    //   1271: goto -> 778
    //   1274: dup2_x2
    //   1275: pop2
    //   1276: dup2_x2
    //   1277: dup2_x1
    //   1278: pop2
    //   1279: invokevirtual setCharAt : (IC)V
    //   1282: goto -> 1199
    //   1285: ishl
    //   1286: ior
    //   1287: goto -> 992
    //   1290: iconst_0
    //   1291: istore #11
    //   1293: aload_3
    //   1294: iconst_4
    //   1295: aaload
    //   1296: checkcast java/lang/Integer
    //   1299: invokevirtual intValue : ()I
    //   1302: istore #10
    //   1304: goto -> 422
    //   1307: ldc_w -1073832507
    //   1310: goto -> 807
    //   1313: iadd
    //   1314: goto -> 1144
    //   1317: dup2
    //   1318: invokevirtual charAt : (I)C
    //   1321: goto -> 304
    //   1324: ldc_w -89246912
    //   1327: goto -> 1239
    //   1330: iand
    //   1331: goto -> 104
    //   1334: sipush #165
    //   1337: isub
    //   1338: goto -> 1359
    //   1341: ior
    //   1342: goto -> 602
    //   1345: ixor
    //   1346: goto -> 799
    //   1349: iadd
    //   1350: goto -> 123
    //   1353: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1356: goto -> 1103
    //   1359: i2c
    //   1360: goto -> 630
    //   1363: ldc_w -1072777370
    //   1366: ixor
    //   1367: goto -> 1150
    //   1370: ixor
    //   1371: goto -> 18
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\mvi.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */