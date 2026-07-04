import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public class iy extends Record {
  public int sl;
  
  public String nb;
  
  public long jjo;
  
  public static final MethodHandle[] mqf = new MethodHandle[-1562731064 << 1875485234 ^ 0x77200003];
  
  public iy(int paramInt, String paramString, long paramLong) {
    this.sl = paramInt;
    this.nb = paramString;
    this.jjo = paramLong;
  }
  
  public String toString() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> toString : (Liy;)Ljava/lang/String;
    //   12: areturn
  }
  
  public int hashCode() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> hashCode : (Liy;)I
    //   9: ireturn
    //   10: goto -> 3
  }
  
  public boolean equals(Object paramObject) {
    // Byte code:
    //   0: goto -> 11
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> equals : (Liy;Ljava/lang/Object;)Z
    //   10: ireturn
    //   11: goto -> 3
  }
  
  public int nby() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: ireturn
    //   10: goto -> 3
  }
  
  public String exs() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: areturn
  }
  
  public long qmsi() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   12: lreturn
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1311
    //   3: ishr
    //   4: swap
    //   5: bipush #12
    //   7: goto -> 16
    //   10: sipush #150
    //   13: goto -> 1183
    //   16: ishl
    //   17: ior
    //   18: goto -> 520
    //   21: iand
    //   22: bipush #14
    //   24: goto -> 636
    //   27: bipush #55
    //   29: isub
    //   30: goto -> 1270
    //   33: if_icmpge -> 296
    //   36: goto -> 607
    //   39: swap
    //   40: dup
    //   41: invokevirtual length : ()I
    //   44: swap
    //   45: dup_x2
    //   46: pop
    //   47: goto -> 427
    //   50: ldc 1442840577
    //   52: goto -> 75
    //   55: bipush #108
    //   57: iadd
    //   58: goto -> 978
    //   61: ior
    //   62: goto -> 10
    //   65: dup
    //   66: getstatic iy.mqf : [Ljava/lang/invoke/MethodHandle;
    //   69: swap
    //   70: iload #10
    //   72: goto -> 441
    //   75: ixor
    //   76: goto -> 175
    //   79: ldc 1435121783
    //   81: goto -> 1376
    //   84: if_icmpge -> 1021
    //   87: goto -> 506
    //   90: iadd
    //   91: goto -> 1276
    //   94: bipush #87
    //   96: isub
    //   97: goto -> 972
    //   100: iand
    //   101: bipush #15
    //   103: goto -> 446
    //   106: ldc 1727169339
    //   108: goto -> 735
    //   111: ldc 583604916
    //   113: goto -> 658
    //   116: iadd
    //   117: goto -> 515
    //   120: isub
    //   121: goto -> 1356
    //   124: ldc 32768
    //   126: goto -> 350
    //   129: ldc 1196081195
    //   131: goto -> 1325
    //   134: iadd
    //   135: goto -> 1229
    //   138: ishr
    //   139: swap
    //   140: iconst_4
    //   141: goto -> 400
    //   144: ixor
    //   145: goto -> 1079
    //   148: iadd
    //   149: goto -> 1281
    //   152: iconst_1
    //   153: ixor
    //   154: goto -> 622
    //   157: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   160: goto -> 988
    //   163: ior
    //   164: goto -> 409
    //   167: pop
    //   168: goto -> 1130
    //   171: pop
    //   172: goto -> 565
    //   175: iadd
    //   176: goto -> 1384
    //   179: ldc 625994371
    //   181: goto -> 603
    //   184: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   187: goto -> 988
    //   190: pop2
    //   191: invokevirtual toString : ()Ljava/lang/String;
    //   194: astore #5
    //   196: aload_3
    //   197: iconst_2
    //   198: aaload
    //   199: checkcast java/lang/String
    //   202: new java/lang/StringBuilder
    //   205: dup
    //   206: dup2_x1
    //   207: pop2
    //   208: invokespecial <init> : (Ljava/lang/String;)V
    //   211: ldc -18869358
    //   213: goto -> 827
    //   216: ixor
    //   217: goto -> 1265
    //   220: pop
    //   221: goto -> 1232
    //   224: iand
    //   225: bipush #10
    //   227: goto -> 1294
    //   230: bipush #9
    //   232: ishr
    //   233: goto -> 1387
    //   236: iconst_0
    //   237: goto -> 538
    //   240: ixor
    //   241: goto -> 452
    //   244: ldc -469212156
    //   246: goto -> 867
    //   249: isub
    //   250: goto -> 415
    //   253: lookupswitch default -> 893, 239417358 -> 850, 429005050 -> 1187, 720043798 -> 157, 1709422827 -> 184
    //   296: pop2
    //   297: invokevirtual toString : ()Ljava/lang/String;
    //   300: ldc iy
    //   302: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   305: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   308: invokevirtual returnType : ()Ljava/lang/Class;
    //   311: astore #7
    //   313: aload_0
    //   314: aload #6
    //   316: aload #5
    //   318: aload #7
    //   320: iload #4
    //   322: goto -> 930
    //   325: isub
    //   326: goto -> 358
    //   329: iand
    //   330: goto -> 39
    //   333: ishr
    //   334: swap
    //   335: bipush #14
    //   337: goto -> 730
    //   340: ldc 1170471713
    //   342: goto -> 216
    //   345: dup
    //   346: ishl
    //   347: goto -> 796
    //   350: iand
    //   351: goto -> 1174
    //   354: ishl
    //   355: goto -> 1135
    //   358: dup
    //   359: goto -> 1198
    //   362: pop
    //   363: goto -> 1060
    //   366: swap
    //   367: dup
    //   368: invokevirtual length : ()I
    //   371: swap
    //   372: dup_x2
    //   373: pop
    //   374: goto -> 839
    //   377: iand
    //   378: goto -> 961
    //   381: iand
    //   382: iconst_5
    //   383: goto -> 1349
    //   386: getstatic iy.mqf : [Ljava/lang/invoke/MethodHandle;
    //   389: iload #10
    //   391: goto -> 1088
    //   394: dup
    //   395: ldc 65532
    //   397: goto -> 1003
    //   400: ishl
    //   401: ior
    //   402: goto -> 480
    //   405: iadd
    //   406: goto -> 1214
    //   409: sipush #188
    //   412: goto -> 325
    //   415: ldc 1170471713
    //   417: goto -> 1112
    //   420: swap
    //   421: bipush #7
    //   423: ishl
    //   424: goto -> 1380
    //   427: dup2
    //   428: goto -> 747
    //   431: isub
    //   432: goto -> 106
    //   435: ishr
    //   436: swap
    //   437: iconst_1
    //   438: goto -> 472
    //   441: ldc 911351356
    //   443: goto -> 90
    //   446: ishr
    //   447: swap
    //   448: iconst_1
    //   449: goto -> 1193
    //   452: ldc 1722580662
    //   454: goto -> 249
    //   457: ldc 49152
    //   459: goto -> 806
    //   462: ishr
    //   463: swap
    //   464: iconst_1
    //   465: goto -> 823
    //   468: isub
    //   469: goto -> 1153
    //   472: ishl
    //   473: goto -> 61
    //   476: iadd
    //   477: goto -> 835
    //   480: dup
    //   481: ldc 61440
    //   483: goto -> 955
    //   486: bipush #104
    //   488: ixor
    //   489: goto -> 1203
    //   492: imul
    //   493: goto -> 236
    //   496: iadd
    //   497: goto -> 1361
    //   500: sipush #181
    //   503: goto -> 1149
    //   506: pop
    //   507: goto -> 810
    //   510: bipush #25
    //   512: goto -> 1116
    //   515: ldc 1573475113
    //   517: goto -> 148
    //   520: dup
    //   521: ldc 65535
    //   523: goto -> 598
    //   526: ixor
    //   527: goto -> 709
    //   530: i2c
    //   531: goto -> 1179
    //   534: ior
    //   535: goto -> 111
    //   538: ior
    //   539: goto -> 877
    //   542: bipush #101
    //   544: iadd
    //   545: goto -> 1370
    //   548: ldc 65024
    //   550: iand
    //   551: goto -> 230
    //   554: dup2_x2
    //   555: pop2
    //   556: dup2_x2
    //   557: dup2_x1
    //   558: pop2
    //   559: invokevirtual setCharAt : (IC)V
    //   562: goto -> 1286
    //   565: goto -> 753
    //   568: dup
    //   569: dup2_x2
    //   570: pop2
    //   571: dup2_x2
    //   572: dup2_x1
    //   573: pop2
    //   574: invokevirtual setCharAt : (IC)V
    //   577: goto -> 167
    //   580: ixor
    //   581: goto -> 1290
    //   584: dup
    //   585: goto -> 548
    //   588: ixor
    //   589: goto -> 1243
    //   592: bipush #9
    //   594: ishr
    //   595: goto -> 420
    //   598: iand
    //   599: iconst_0
    //   600: goto -> 843
    //   603: isub
    //   604: goto -> 1334
    //   607: pop
    //   608: goto -> 923
    //   611: ldc 1317531171
    //   613: goto -> 739
    //   616: sipush #174
    //   619: goto -> 743
    //   622: iadd
    //   623: goto -> 1104
    //   626: ldc 127377214
    //   628: goto -> 405
    //   631: iand
    //   632: iconst_4
    //   633: goto -> 3
    //   636: ishr
    //   637: swap
    //   638: iconst_2
    //   639: goto -> 801
    //   642: iand
    //   643: bipush #14
    //   645: goto -> 1098
    //   648: dup
    //   649: goto -> 1314
    //   652: ishr
    //   653: swap
    //   654: iconst_2
    //   655: goto -> 354
    //   658: iand
    //   659: goto -> 714
    //   662: sipush #137
    //   665: ixor
    //   666: goto -> 55
    //   669: bipush #124
    //   671: isub
    //   672: goto -> 486
    //   675: goto -> 784
    //   678: ldc 1273273223
    //   680: goto -> 468
    //   683: ishl
    //   684: ior
    //   685: goto -> 394
    //   688: bipush #14
    //   690: goto -> 652
    //   693: i2c
    //   694: goto -> 648
    //   697: dup
    //   698: ldc 65520
    //   700: goto -> 631
    //   703: ldc 65024
    //   705: iand
    //   706: goto -> 592
    //   709: ldc 1435121783
    //   711: goto -> 1126
    //   714: swap
    //   715: dup
    //   716: invokevirtual length : ()I
    //   719: swap
    //   720: dup_x2
    //   721: pop
    //   722: goto -> 903
    //   725: ishl
    //   726: ior
    //   727: goto -> 1163
    //   730: ishl
    //   731: ior
    //   732: goto -> 542
    //   735: isub
    //   736: goto -> 611
    //   739: iadd
    //   740: goto -> 1070
    //   743: isub
    //   744: goto -> 941
    //   747: if_icmpge -> 190
    //   750: goto -> 220
    //   753: aload_3
    //   754: iconst_0
    //   755: aaload
    //   756: checkcast java/lang/Integer
    //   759: invokevirtual intValue : ()I
    //   762: istore #4
    //   764: aload_3
    //   765: iconst_1
    //   766: aaload
    //   767: checkcast java/lang/String
    //   770: new java/lang/StringBuilder
    //   773: dup
    //   774: dup2_x1
    //   775: pop2
    //   776: invokespecial <init> : (Ljava/lang/String;)V
    //   779: ldc -970246492
    //   781: goto -> 1144
    //   784: aload_2
    //   785: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   788: goto -> 1219
    //   791: ldc 975723918
    //   793: goto -> 129
    //   796: iconst_1
    //   797: ior
    //   798: goto -> 856
    //   801: ishl
    //   802: ior
    //   803: goto -> 94
    //   806: iand
    //   807: goto -> 688
    //   810: dup2
    //   811: invokevirtual charAt : (I)C
    //   814: goto -> 584
    //   817: ishr
    //   818: swap
    //   819: iconst_4
    //   820: goto -> 1093
    //   823: ishl
    //   824: goto -> 163
    //   827: dup
    //   828: goto -> 889
    //   831: iadd
    //   832: goto -> 678
    //   835: ishl
    //   836: goto -> 50
    //   839: dup2
    //   840: goto -> 84
    //   843: ishr
    //   844: swap
    //   845: bipush #16
    //   847: goto -> 1169
    //   850: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   853: goto -> 988
    //   856: ldc 34105617
    //   858: iand
    //   859: goto -> 134
    //   862: ishl
    //   863: ior
    //   864: goto -> 693
    //   867: ishl
    //   868: goto -> 911
    //   871: dup
    //   872: ldc 32768
    //   874: goto -> 100
    //   877: ldc 336036115
    //   879: goto -> 329
    //   882: dup
    //   883: ifnonnull -> 988
    //   886: goto -> 171
    //   889: ior
    //   890: goto -> 1107
    //   893: new java/lang/UnsupportedOperationException
    //   896: dup
    //   897: ldc 'Unsupported handle type!'
    //   899: invokespecial <init> : (Ljava/lang/String;)V
    //   902: athrow
    //   903: dup2
    //   904: goto -> 33
    //   907: iadd
    //   908: goto -> 1008
    //   911: iconst_0
    //   912: goto -> 534
    //   915: ixor
    //   916: goto -> 1301
    //   919: iadd
    //   920: goto -> 253
    //   923: dup2
    //   924: invokevirtual charAt : (I)C
    //   927: goto -> 1345
    //   930: ldc 2009896675
    //   932: goto -> 1056
    //   935: iand
    //   936: bipush #12
    //   938: goto -> 138
    //   941: dup
    //   942: goto -> 124
    //   945: dup
    //   946: ldc 65472
    //   948: goto -> 1339
    //   951: iadd
    //   952: goto -> 179
    //   955: iand
    //   956: bipush #12
    //   958: goto -> 817
    //   961: bipush #15
    //   963: goto -> 435
    //   966: nop
    //   967: nop
    //   968: nop
    //   969: nop
    //   970: nop
    //   971: athrow
    //   972: dup
    //   973: ldc 65504
    //   975: goto -> 381
    //   978: i2c
    //   979: goto -> 568
    //   982: sipush #182
    //   985: goto -> 580
    //   988: iload #11
    //   990: ifeq -> 65
    //   993: goto -> 675
    //   996: ishr
    //   997: swap
    //   998: bipush #10
    //   1000: goto -> 725
    //   1003: iand
    //   1004: iconst_2
    //   1005: goto -> 333
    //   1008: ldc 1134906989
    //   1010: goto -> 240
    //   1013: ixor
    //   1014: goto -> 79
    //   1017: iadd
    //   1018: goto -> 1365
    //   1021: pop2
    //   1022: invokevirtual toString : ()Ljava/lang/String;
    //   1025: iconst_0
    //   1026: ldc iy
    //   1028: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1031: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1034: astore #6
    //   1036: aload_3
    //   1037: iconst_3
    //   1038: aaload
    //   1039: checkcast java/lang/String
    //   1042: new java/lang/StringBuilder
    //   1045: dup
    //   1046: dup2_x1
    //   1047: pop2
    //   1048: invokespecial <init> : (Ljava/lang/String;)V
    //   1051: ldc -1999475120
    //   1053: goto -> 244
    //   1056: ixor
    //   1057: goto -> 1065
    //   1060: ldc -1168461239
    //   1062: goto -> 345
    //   1065: ldc 1481053372
    //   1067: goto -> 1239
    //   1070: ldc 602908806
    //   1072: goto -> 144
    //   1075: ixor
    //   1076: goto -> 366
    //   1079: ldc 527817546
    //   1081: goto -> 588
    //   1084: isub
    //   1085: goto -> 340
    //   1088: ldc 911351356
    //   1090: goto -> 116
    //   1093: ishl
    //   1094: ior
    //   1095: goto -> 1120
    //   1098: ishr
    //   1099: swap
    //   1100: iconst_2
    //   1101: goto -> 862
    //   1104: goto -> 39
    //   1107: ldc -18869358
    //   1109: goto -> 1075
    //   1112: ixor
    //   1113: goto -> 1306
    //   1116: iadd
    //   1117: goto -> 530
    //   1120: dup
    //   1121: ldc 49152
    //   1123: goto -> 21
    //   1126: ixor
    //   1127: goto -> 1158
    //   1130: ldc 1433219781
    //   1132: goto -> 1329
    //   1135: ior
    //   1136: goto -> 616
    //   1139: ishl
    //   1140: ior
    //   1141: goto -> 871
    //   1144: ldc 1743479762
    //   1146: goto -> 492
    //   1149: isub
    //   1150: goto -> 982
    //   1153: ldc 1400960746
    //   1155: goto -> 526
    //   1158: ldc 127377214
    //   1160: goto -> 907
    //   1163: bipush #108
    //   1165: iadd
    //   1166: goto -> 697
    //   1169: ishl
    //   1170: ior
    //   1171: goto -> 662
    //   1174: bipush #15
    //   1176: goto -> 462
    //   1179: dup
    //   1180: goto -> 554
    //   1183: isub
    //   1184: goto -> 510
    //   1187: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1190: goto -> 988
    //   1193: ishl
    //   1194: ior
    //   1195: goto -> 945
    //   1198: ldc 32768
    //   1200: goto -> 377
    //   1203: dup
    //   1204: ldc 64512
    //   1206: goto -> 224
    //   1209: ldc 331649553
    //   1211: goto -> 431
    //   1214: ldc 1134906989
    //   1216: goto -> 915
    //   1219: astore_0
    //   1220: new java/lang/invoke/MutableCallSite
    //   1223: dup
    //   1224: aload_0
    //   1225: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1228: areturn
    //   1229: goto -> 366
    //   1232: dup2
    //   1233: invokevirtual charAt : (I)C
    //   1236: goto -> 669
    //   1239: ixor
    //   1240: goto -> 1209
    //   1243: ldc 897650245
    //   1245: goto -> 951
    //   1248: iconst_0
    //   1249: istore #11
    //   1251: aload_3
    //   1252: iconst_4
    //   1253: aaload
    //   1254: checkcast java/lang/Integer
    //   1257: invokevirtual intValue : ()I
    //   1260: istore #10
    //   1262: goto -> 386
    //   1265: ldc 1442907049
    //   1267: goto -> 496
    //   1270: dup
    //   1271: ldc 61440
    //   1273: goto -> 935
    //   1276: ldc 1573475113
    //   1278: goto -> 831
    //   1281: ldc 1273273223
    //   1283: goto -> 120
    //   1286: pop
    //   1287: goto -> 791
    //   1290: dup
    //   1291: goto -> 457
    //   1294: ishr
    //   1295: swap
    //   1296: bipush #6
    //   1298: goto -> 1139
    //   1301: ldc 1722580662
    //   1303: goto -> 1084
    //   1306: ldc 1442907049
    //   1308: goto -> 1017
    //   1311: goto -> 1248
    //   1314: dup2_x2
    //   1315: pop2
    //   1316: dup2_x2
    //   1317: dup2_x1
    //   1318: pop2
    //   1319: invokevirtual setCharAt : (IC)V
    //   1322: goto -> 362
    //   1325: dup_x1
    //   1326: goto -> 476
    //   1329: dup
    //   1330: ixor
    //   1331: goto -> 152
    //   1334: ldc 1885932489
    //   1336: goto -> 919
    //   1339: iand
    //   1340: bipush #6
    //   1342: goto -> 996
    //   1345: dup
    //   1346: goto -> 703
    //   1349: ishr
    //   1350: swap
    //   1351: bipush #11
    //   1353: goto -> 683
    //   1356: ldc 1400960746
    //   1358: goto -> 1013
    //   1361: aaload
    //   1362: goto -> 882
    //   1365: swap
    //   1366: aastore
    //   1367: goto -> 784
    //   1370: dup
    //   1371: ldc 49152
    //   1373: goto -> 642
    //   1376: ixor
    //   1377: goto -> 626
    //   1380: ior
    //   1381: goto -> 500
    //   1384: goto -> 714
    //   1387: swap
    //   1388: bipush #7
    //   1390: ishl
    //   1391: ior
    //   1392: goto -> 27
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\iy.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */