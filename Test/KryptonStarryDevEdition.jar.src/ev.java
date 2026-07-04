import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public class ev extends Record {
  public int sl;
  
  public String nb;
  
  public String pn;
  
  public int htm;
  
  public static final MethodHandle[] ixg = new MethodHandle[577824028 - 162516187 ^ 0x18C11845];
  
  public ev(int paramInt1, String paramString1, String paramString2, int paramInt2) {
    this.sl = paramInt1;
    this.nb = paramString1;
    this.pn = paramString2;
    this.htm = paramInt2;
  }
  
  public String toString() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> toString : (Lev;)Ljava/lang/String;
    //   12: areturn
  }
  
  public int hashCode() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> hashCode : (Lev;)I
    //   9: ireturn
    //   10: goto -> 3
  }
  
  public boolean equals(Object paramObject) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: aload_1
    //   8: <illegal opcode> equals : (Lev;Ljava/lang/Object;)Z
    //   13: ireturn
  }
  
  public int qf() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   12: ireturn
  }
  
  public String tak() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: areturn
  }
  
  public String kff() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: areturn
  }
  
  public int sct() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: ireturn
    //   10: goto -> 3
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 169
    //   3: ldc 1204734620
    //   5: goto -> 172
    //   8: ldc -1565338797
    //   10: iand
    //   11: goto -> 704
    //   14: sipush #240
    //   17: iadd
    //   18: goto -> 290
    //   21: ldc 1373832832
    //   23: goto -> 131
    //   26: iadd
    //   27: goto -> 326
    //   30: dup
    //   31: ishr
    //   32: goto -> 765
    //   35: ldc 273570407
    //   37: goto -> 798
    //   40: isub
    //   41: goto -> 301
    //   44: aload_2
    //   45: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   48: goto -> 466
    //   51: sipush #157
    //   54: ixor
    //   55: goto -> 887
    //   58: ior
    //   59: goto -> 1093
    //   62: bipush #38
    //   64: goto -> 457
    //   67: iand
    //   68: bipush #9
    //   70: goto -> 1290
    //   73: dup
    //   74: goto -> 236
    //   77: if_icmpge -> 1042
    //   80: goto -> 1196
    //   83: ldc 905599607
    //   85: goto -> 492
    //   88: ishr
    //   89: swap
    //   90: bipush #9
    //   92: goto -> 198
    //   95: ldc 1395213207
    //   97: goto -> 729
    //   100: ixor
    //   101: goto -> 649
    //   104: ishl
    //   105: ior
    //   106: goto -> 583
    //   109: ixor
    //   110: goto -> 808
    //   113: iadd
    //   114: goto -> 738
    //   117: goto -> 44
    //   120: ldc -1572925281
    //   122: goto -> 572
    //   125: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   128: goto -> 938
    //   131: ixor
    //   132: goto -> 381
    //   135: iadd
    //   136: goto -> 412
    //   139: dup
    //   140: ifnonnull -> 938
    //   143: goto -> 371
    //   146: ldc 647359565
    //   148: ixor
    //   149: goto -> 1084
    //   152: ldc 2099956924
    //   154: goto -> 670
    //   157: ixor
    //   158: goto -> 309
    //   161: getstatic ev.ixg : [Ljava/lang/invoke/MethodHandle;
    //   164: iload #10
    //   166: goto -> 749
    //   169: goto -> 249
    //   172: iadd
    //   173: goto -> 1027
    //   176: ldc 752181597
    //   178: goto -> 1143
    //   181: dup
    //   182: ldc 65528
    //   184: goto -> 461
    //   187: bipush #40
    //   189: iadd
    //   190: goto -> 225
    //   193: iand
    //   194: iconst_2
    //   195: goto -> 1123
    //   198: ishl
    //   199: ior
    //   200: goto -> 813
    //   203: ldc 57344
    //   205: iand
    //   206: goto -> 577
    //   209: isub
    //   210: goto -> 176
    //   213: dup
    //   214: dup2_x2
    //   215: pop2
    //   216: dup2_x2
    //   217: dup2_x1
    //   218: pop2
    //   219: invokevirtual setCharAt : (IC)V
    //   222: goto -> 1264
    //   225: dup
    //   226: ldc 49152
    //   228: goto -> 375
    //   231: ldc 1465928986
    //   233: goto -> 606
    //   236: ior
    //   237: goto -> 1134
    //   240: dup
    //   241: goto -> 780
    //   244: ldc 1029782543
    //   246: goto -> 1019
    //   249: iconst_0
    //   250: istore #11
    //   252: aload_3
    //   253: iconst_4
    //   254: aaload
    //   255: checkcast java/lang/Integer
    //   258: invokevirtual intValue : ()I
    //   261: istore #10
    //   263: goto -> 161
    //   266: isub
    //   267: goto -> 754
    //   270: ishl
    //   271: ior
    //   272: goto -> 438
    //   275: ldc 1781311093
    //   277: goto -> 434
    //   280: pop
    //   281: goto -> 1297
    //   284: sipush #248
    //   287: goto -> 700
    //   290: dup
    //   291: ldc 65472
    //   293: goto -> 759
    //   296: bipush #6
    //   298: goto -> 952
    //   301: iconst_1
    //   302: goto -> 1008
    //   305: iand
    //   306: goto -> 1328
    //   309: ldc 1633305240
    //   311: goto -> 209
    //   314: ixor
    //   315: goto -> 1031
    //   318: dup2
    //   319: goto -> 77
    //   322: iushr
    //   323: goto -> 882
    //   326: swap
    //   327: aastore
    //   328: goto -> 44
    //   331: ldc 1045961940
    //   333: goto -> 1253
    //   336: isub
    //   337: goto -> 568
    //   340: ixor
    //   341: goto -> 35
    //   344: iadd
    //   345: goto -> 1323
    //   348: if_icmpge -> 674
    //   351: goto -> 537
    //   354: pop
    //   355: goto -> 1182
    //   358: ldc 1275873799
    //   360: goto -> 610
    //   363: ldc 1535946891
    //   365: goto -> 340
    //   368: goto -> 481
    //   371: pop
    //   372: goto -> 431
    //   375: iand
    //   376: bipush #14
    //   378: goto -> 1343
    //   381: ldc 1089204032
    //   383: goto -> 559
    //   386: nop
    //   387: nop
    //   388: nop
    //   389: nop
    //   390: nop
    //   391: athrow
    //   392: ldc 273570407
    //   394: goto -> 920
    //   397: ldc 1275873799
    //   399: goto -> 598
    //   402: isub
    //   403: goto -> 1147
    //   406: ishr
    //   407: swap
    //   408: iconst_4
    //   409: goto -> 733
    //   412: goto -> 1328
    //   415: iand
    //   416: bipush #13
    //   418: goto -> 928
    //   421: i2c
    //   422: goto -> 916
    //   425: iand
    //   426: bipush #16
    //   428: goto -> 819
    //   431: goto -> 847
    //   434: ixor
    //   435: goto -> 358
    //   438: iconst_3
    //   439: iadd
    //   440: goto -> 181
    //   443: i2c
    //   444: goto -> 240
    //   447: ldc 773052442
    //   449: goto -> 602
    //   452: ishl
    //   453: ior
    //   454: goto -> 546
    //   457: ixor
    //   458: goto -> 1272
    //   461: iand
    //   462: iconst_3
    //   463: goto -> 1168
    //   466: astore_0
    //   467: new java/lang/invoke/MutableCallSite
    //   470: dup
    //   471: aload_0
    //   472: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   475: areturn
    //   476: ldc 1728752349
    //   478: goto -> 878
    //   481: swap
    //   482: dup
    //   483: invokevirtual length : ()I
    //   486: swap
    //   487: dup_x2
    //   488: pop
    //   489: goto -> 934
    //   492: isub
    //   493: goto -> 964
    //   496: iand
    //   497: goto -> 481
    //   500: pop
    //   501: goto -> 120
    //   504: ldc 1027040503
    //   506: goto -> 1108
    //   509: ior
    //   510: goto -> 841
    //   513: iand
    //   514: iconst_2
    //   515: goto -> 791
    //   518: ldc 773052442
    //   520: goto -> 402
    //   523: ixor
    //   524: goto -> 40
    //   527: ldc 65472
    //   529: iand
    //   530: goto -> 1317
    //   533: dup2
    //   534: goto -> 1211
    //   537: pop
    //   538: goto -> 1175
    //   541: ldc 1373832832
    //   543: goto -> 1268
    //   546: dup
    //   547: ldc 65408
    //   549: goto -> 802
    //   552: sipush #221
    //   555: isub
    //   556: goto -> 591
    //   559: isub
    //   560: goto -> 363
    //   563: dup
    //   564: iconst_0
    //   565: goto -> 425
    //   568: dup
    //   569: goto -> 959
    //   572: ldc 980623242
    //   574: goto -> 1248
    //   577: bipush #13
    //   579: ishr
    //   580: goto -> 1304
    //   583: i2c
    //   584: goto -> 213
    //   587: isub
    //   588: goto -> 62
    //   591: sipush #196
    //   594: isub
    //   595: goto -> 14
    //   598: isub
    //   599: goto -> 541
    //   602: isub
    //   603: goto -> 476
    //   606: iadd
    //   607: goto -> 275
    //   610: isub
    //   611: goto -> 21
    //   614: pop2
    //   615: invokevirtual toString : ()Ljava/lang/String;
    //   618: iconst_0
    //   619: ldc ev
    //   621: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   624: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   627: astore #6
    //   629: aload_3
    //   630: iconst_3
    //   631: aaload
    //   632: checkcast java/lang/String
    //   635: new java/lang/StringBuilder
    //   638: dup
    //   639: dup2_x1
    //   640: pop2
    //   641: invokespecial <init> : (Ljava/lang/String;)V
    //   644: ldc 787215392
    //   646: goto -> 1223
    //   649: sipush #197
    //   652: goto -> 109
    //   655: dup
    //   656: getstatic ev.ixg : [Ljava/lang/invoke/MethodHandle;
    //   659: swap
    //   660: iload #10
    //   662: goto -> 231
    //   665: ldc -909359787
    //   667: goto -> 1130
    //   670: iadd
    //   671: goto -> 83
    //   674: pop2
    //   675: invokevirtual toString : ()Ljava/lang/String;
    //   678: astore #5
    //   680: aload_3
    //   681: iconst_2
    //   682: aaload
    //   683: checkcast java/lang/String
    //   686: new java/lang/StringBuilder
    //   689: dup
    //   690: dup2_x1
    //   691: pop2
    //   692: invokespecial <init> : (Ljava/lang/String;)V
    //   695: ldc -425262157
    //   697: goto -> 1118
    //   700: iadd
    //   701: goto -> 421
    //   704: iadd
    //   705: goto -> 368
    //   708: dup2
    //   709: invokevirtual charAt : (I)C
    //   712: goto -> 1071
    //   715: isub
    //   716: goto -> 284
    //   719: ishl
    //   720: ior
    //   721: goto -> 1217
    //   724: ldc 1204734620
    //   726: goto -> 26
    //   729: ixor
    //   730: goto -> 504
    //   733: ishl
    //   734: ior
    //   735: goto -> 563
    //   738: sipush #144
    //   741: goto -> 587
    //   744: ldc 311218797
    //   746: goto -> 496
    //   749: ldc 1465928986
    //   751: goto -> 344
    //   754: ldc 1535946891
    //   756: goto -> 1099
    //   759: iand
    //   760: bipush #6
    //   762: goto -> 1257
    //   765: iconst_1
    //   766: ior
    //   767: goto -> 8
    //   770: new java/lang/UnsupportedOperationException
    //   773: dup
    //   774: ldc 'Unsupported handle type!'
    //   776: invokespecial <init> : (Ljava/lang/String;)V
    //   779: athrow
    //   780: dup2_x2
    //   781: pop2
    //   782: dup2_x2
    //   783: dup2_x1
    //   784: pop2
    //   785: invokevirtual setCharAt : (IC)V
    //   788: goto -> 354
    //   791: ishr
    //   792: swap
    //   793: bipush #14
    //   795: goto -> 719
    //   798: isub
    //   799: goto -> 518
    //   802: iand
    //   803: bipush #7
    //   805: goto -> 88
    //   808: bipush #80
    //   810: goto -> 336
    //   813: bipush #94
    //   815: ixor
    //   816: goto -> 443
    //   819: ishr
    //   820: swap
    //   821: iconst_0
    //   822: goto -> 1278
    //   825: dup
    //   826: ldc 65532
    //   828: goto -> 513
    //   831: iconst_0
    //   832: goto -> 924
    //   835: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   838: goto -> 938
    //   841: sipush #222
    //   844: goto -> 100
    //   847: aload_3
    //   848: iconst_0
    //   849: aaload
    //   850: checkcast java/lang/Integer
    //   853: invokevirtual intValue : ()I
    //   856: istore #4
    //   858: aload_3
    //   859: iconst_1
    //   860: aaload
    //   861: checkcast java/lang/String
    //   864: new java/lang/StringBuilder
    //   867: dup
    //   868: dup2_x1
    //   869: pop2
    //   870: invokespecial <init> : (Ljava/lang/String;)V
    //   873: ldc -1385092846
    //   875: goto -> 73
    //   878: ixor
    //   879: goto -> 3
    //   882: ldc 15116035
    //   884: goto -> 314
    //   887: dup
    //   888: ldc 61440
    //   890: goto -> 910
    //   893: swap
    //   894: bipush #10
    //   896: ishl
    //   897: ior
    //   898: goto -> 1012
    //   901: ldc 1047856001
    //   903: goto -> 1339
    //   906: dup
    //   907: goto -> 527
    //   910: iand
    //   911: bipush #12
    //   913: goto -> 406
    //   916: dup
    //   917: goto -> 1200
    //   920: isub
    //   921: goto -> 447
    //   924: ior
    //   925: goto -> 1191
    //   928: ishr
    //   929: swap
    //   930: iconst_3
    //   931: goto -> 1103
    //   934: dup2
    //   935: goto -> 348
    //   938: iload #11
    //   940: ifeq -> 655
    //   943: goto -> 117
    //   946: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   949: goto -> 938
    //   952: ishr
    //   953: swap
    //   954: bipush #10
    //   956: goto -> 1080
    //   959: ldc 65472
    //   961: goto -> 1023
    //   964: lookupswitch default -> 770, 464328049 -> 1228, 588227326 -> 946, 1508756029 -> 125, 2004474299 -> 835
    //   1008: ior
    //   1009: goto -> 665
    //   1012: sipush #174
    //   1015: ixor
    //   1016: goto -> 1238
    //   1019: isub
    //   1020: goto -> 95
    //   1023: iand
    //   1024: goto -> 296
    //   1027: aaload
    //   1028: goto -> 139
    //   1031: swap
    //   1032: dup
    //   1033: invokevirtual length : ()I
    //   1036: swap
    //   1037: dup_x2
    //   1038: pop
    //   1039: goto -> 533
    //   1042: pop2
    //   1043: invokevirtual toString : ()Ljava/lang/String;
    //   1046: ldc ev
    //   1048: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1051: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1054: invokevirtual returnType : ()Ljava/lang/Class;
    //   1057: astore #7
    //   1059: aload_0
    //   1060: aload #6
    //   1062: aload #5
    //   1064: aload #7
    //   1066: iload #4
    //   1068: goto -> 1075
    //   1071: dup
    //   1072: goto -> 203
    //   1075: ldc 1164036075
    //   1077: goto -> 157
    //   1080: ishl
    //   1081: goto -> 58
    //   1084: iadd
    //   1085: goto -> 1310
    //   1088: ldc -1234618061
    //   1090: goto -> 1112
    //   1093: sipush #144
    //   1096: goto -> 113
    //   1099: ixor
    //   1100: goto -> 392
    //   1103: ishl
    //   1104: ior
    //   1105: goto -> 552
    //   1108: isub
    //   1109: goto -> 901
    //   1112: ldc -1881977625
    //   1114: isub
    //   1115: goto -> 146
    //   1118: ldc 816365736
    //   1120: goto -> 322
    //   1123: ishr
    //   1124: swap
    //   1125: bipush #14
    //   1127: goto -> 270
    //   1130: iand
    //   1131: goto -> 135
    //   1134: iconst_0
    //   1135: goto -> 1187
    //   1138: ldc 1089204032
    //   1140: goto -> 266
    //   1143: ixor
    //   1144: goto -> 244
    //   1147: ldc 1728752349
    //   1149: goto -> 1234
    //   1152: ishl
    //   1153: ior
    //   1154: goto -> 1283
    //   1157: ishl
    //   1158: ior
    //   1159: goto -> 51
    //   1162: dup
    //   1163: ldc 57344
    //   1165: goto -> 415
    //   1168: ishr
    //   1169: swap
    //   1170: bipush #13
    //   1172: goto -> 452
    //   1175: dup2
    //   1176: invokevirtual charAt : (I)C
    //   1179: goto -> 906
    //   1182: ldc 1701632947
    //   1184: goto -> 30
    //   1187: ior
    //   1188: goto -> 744
    //   1191: ldc 1076645039
    //   1193: goto -> 305
    //   1196: pop
    //   1197: goto -> 708
    //   1200: dup2_x2
    //   1201: pop2
    //   1202: dup2_x2
    //   1203: dup2_x1
    //   1204: pop2
    //   1205: invokevirtual setCharAt : (IC)V
    //   1208: goto -> 500
    //   1211: if_icmpge -> 614
    //   1214: goto -> 280
    //   1217: dup
    //   1218: ldc 65532
    //   1220: goto -> 193
    //   1223: ldc -1780056438
    //   1225: goto -> 1244
    //   1228: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1231: goto -> 938
    //   1234: ixor
    //   1235: goto -> 724
    //   1238: dup
    //   1239: ldc 65024
    //   1241: goto -> 67
    //   1244: ishl
    //   1245: goto -> 831
    //   1248: dup2
    //   1249: ior
    //   1250: goto -> 523
    //   1253: isub
    //   1254: goto -> 152
    //   1257: ishr
    //   1258: swap
    //   1259: bipush #10
    //   1261: goto -> 104
    //   1264: pop
    //   1265: goto -> 1088
    //   1268: ixor
    //   1269: goto -> 1138
    //   1272: sipush #195
    //   1275: goto -> 715
    //   1278: ishl
    //   1279: ior
    //   1280: goto -> 1162
    //   1283: sipush #243
    //   1286: ixor
    //   1287: goto -> 825
    //   1290: ishr
    //   1291: swap
    //   1292: bipush #7
    //   1294: goto -> 1152
    //   1297: dup2
    //   1298: invokevirtual charAt : (I)C
    //   1301: goto -> 187
    //   1304: swap
    //   1305: iconst_3
    //   1306: ishl
    //   1307: goto -> 509
    //   1310: goto -> 1031
    //   1313: ixor
    //   1314: goto -> 397
    //   1317: bipush #6
    //   1319: ishr
    //   1320: goto -> 893
    //   1323: ldc 1781311093
    //   1325: goto -> 1313
    //   1328: swap
    //   1329: dup
    //   1330: invokevirtual length : ()I
    //   1333: swap
    //   1334: dup_x2
    //   1335: pop
    //   1336: goto -> 318
    //   1339: ixor
    //   1340: goto -> 331
    //   1343: ishr
    //   1344: swap
    //   1345: iconst_2
    //   1346: goto -> 1157
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ev.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */