import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_2248;

public class dv extends Record {
  public String nb;
  
  public pw kfp;
  
  public class_2248 qaz;
  
  public static final MethodHandle[] pal = new MethodHandle[(-1765921329 + 595596233 | 0x1) & 0x45412C4F];
  
  public dv(String paramString, pw parampw, class_2248 paramclass_2248) {
    this.nb = paramString;
    this.kfp = parampw;
    this.qaz = paramclass_2248;
  }
  
  public String toString() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: areturn
  }
  
  public boolean equals(Object paramObject) {
    // Byte code:
    //   0: goto -> 24
    //   3: aload_1
    //   4: checkcast dv
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: aload_0
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   23: ireturn
    //   24: goto -> 27
    //   27: aload_1
    //   28: instanceof dv
    //   31: ifne -> 3
    //   34: iconst_0
    //   35: ireturn
  }
  
  public int hashCode() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   17: ireturn
  }
  
  public String ddb() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: areturn
    //   10: goto -> 3
  }
  
  public pw fsg() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   9: areturn
    //   10: goto -> 3
  }
  
  public class_2248 mzv() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   9: areturn
    //   10: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1312
    //   3: dup2
    //   4: invokevirtual charAt : (I)C
    //   7: goto -> 1231
    //   10: ldc -2066947763
    //   12: isub
    //   13: goto -> 611
    //   16: ldc 1447586600
    //   18: goto -> 500
    //   21: isub
    //   22: goto -> 861
    //   25: sipush #190
    //   28: goto -> 446
    //   31: dup
    //   32: ldc 65520
    //   34: goto -> 123
    //   37: isub
    //   38: goto -> 291
    //   41: ishr
    //   42: swap
    //   43: bipush #12
    //   45: goto -> 504
    //   48: iand
    //   49: goto -> 624
    //   52: ldc 838750143
    //   54: goto -> 37
    //   57: pop2
    //   58: invokevirtual toString : ()Ljava/lang/String;
    //   61: iconst_0
    //   62: ldc dv
    //   64: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   67: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   70: astore #7
    //   72: iload #4
    //   74: goto -> 384
    //   77: aload_0
    //   78: aload #7
    //   80: aload #5
    //   82: aload #6
    //   84: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   87: goto -> 601
    //   90: iand
    //   91: goto -> 425
    //   94: dup
    //   95: dup2_x2
    //   96: pop2
    //   97: dup2_x2
    //   98: dup2_x1
    //   99: pop2
    //   100: invokevirtual setCharAt : (IC)V
    //   103: goto -> 1300
    //   106: isub
    //   107: goto -> 263
    //   110: bipush #24
    //   112: goto -> 645
    //   115: isub
    //   116: goto -> 576
    //   119: ixor
    //   120: goto -> 1085
    //   123: iand
    //   124: iconst_4
    //   125: goto -> 41
    //   128: iconst_0
    //   129: goto -> 568
    //   132: iadd
    //   133: goto -> 483
    //   136: isub
    //   137: goto -> 1156
    //   140: iadd
    //   141: goto -> 212
    //   144: swap
    //   145: dup
    //   146: invokevirtual length : ()I
    //   149: swap
    //   150: dup_x2
    //   151: pop
    //   152: goto -> 649
    //   155: sipush #131
    //   158: goto -> 132
    //   161: dup
    //   162: ldc 65504
    //   164: goto -> 768
    //   167: pop
    //   168: goto -> 897
    //   171: dup2
    //   172: imul
    //   173: iushr
    //   174: goto -> 347
    //   177: ishr
    //   178: swap
    //   179: iconst_0
    //   180: goto -> 199
    //   183: ishl
    //   184: ior
    //   185: goto -> 1051
    //   188: iadd
    //   189: goto -> 742
    //   192: dup2
    //   193: invokevirtual charAt : (I)C
    //   196: goto -> 581
    //   199: ishl
    //   200: ior
    //   201: goto -> 243
    //   204: dup
    //   205: goto -> 437
    //   208: isub
    //   209: goto -> 1171
    //   212: goto -> 144
    //   215: ldc 1013935281
    //   217: goto -> 208
    //   220: aload_0
    //   221: aload #7
    //   223: aload #5
    //   225: aload #6
    //   227: ldc dv
    //   229: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   232: goto -> 601
    //   235: getstatic dv.pal : [Ljava/lang/invoke/MethodHandle;
    //   238: iload #10
    //   240: goto -> 724
    //   243: i2c
    //   244: goto -> 1195
    //   247: ishr
    //   248: swap
    //   249: bipush #6
    //   251: goto -> 866
    //   254: ldc 1107464486
    //   256: goto -> 1296
    //   259: pop
    //   260: goto -> 884
    //   263: ldc 605655771
    //   265: goto -> 119
    //   268: ldc 1753855067
    //   270: goto -> 429
    //   273: dup
    //   274: goto -> 1081
    //   277: iconst_1
    //   278: goto -> 818
    //   281: ldc 127551723
    //   283: goto -> 1012
    //   286: ldc 575299699
    //   288: goto -> 513
    //   291: ldc 605655771
    //   293: goto -> 834
    //   296: ixor
    //   297: goto -> 204
    //   300: pop2
    //   301: invokevirtual toString : ()Ljava/lang/String;
    //   304: astore #5
    //   306: aload_3
    //   307: iconst_2
    //   308: aaload
    //   309: checkcast java/lang/String
    //   312: new java/lang/StringBuilder
    //   315: dup
    //   316: dup2_x1
    //   317: pop2
    //   318: invokespecial <init> : (Ljava/lang/String;)V
    //   321: ldc -766382304
    //   323: goto -> 1152
    //   326: iand
    //   327: bipush #16
    //   329: goto -> 177
    //   332: ior
    //   333: goto -> 357
    //   336: dup
    //   337: goto -> 948
    //   340: ishr
    //   341: swap
    //   342: bipush #11
    //   344: goto -> 450
    //   347: ior
    //   348: goto -> 128
    //   351: bipush #9
    //   353: isub
    //   354: goto -> 845
    //   357: ldc 560843359
    //   359: goto -> 48
    //   362: dup
    //   363: ifnonnull -> 601
    //   366: goto -> 734
    //   369: if_icmpge -> 690
    //   372: goto -> 167
    //   375: iand
    //   376: goto -> 379
    //   379: bipush #16
    //   381: goto -> 778
    //   384: ldc 1131435890
    //   386: goto -> 136
    //   389: ior
    //   390: goto -> 1291
    //   393: ldc 250779052
    //   395: goto -> 784
    //   398: ixor
    //   399: goto -> 277
    //   402: ldc 65504
    //   404: goto -> 1089
    //   407: iadd
    //   408: goto -> 1176
    //   411: sipush #194
    //   414: goto -> 830
    //   417: iand
    //   418: goto -> 738
    //   421: isub
    //   422: goto -> 536
    //   425: iconst_1
    //   426: goto -> 838
    //   429: iadd
    //   430: goto -> 281
    //   433: dup
    //   434: goto -> 572
    //   437: ldc 65504
    //   439: goto -> 417
    //   442: isub
    //   443: goto -> 1074
    //   446: ixor
    //   447: goto -> 1189
    //   450: ishl
    //   451: goto -> 1115
    //   454: swap
    //   455: aastore
    //   456: goto -> 1211
    //   459: sipush #238
    //   462: goto -> 1181
    //   465: iadd
    //   466: goto -> 856
    //   469: bipush #10
    //   471: goto -> 247
    //   474: isub
    //   475: goto -> 1143
    //   478: ldc 1753855067
    //   480: goto -> 465
    //   483: iconst_3
    //   484: goto -> 748
    //   487: ldc 1447586600
    //   489: goto -> 474
    //   492: isub
    //   493: goto -> 16
    //   496: ishl
    //   497: goto -> 1131
    //   500: isub
    //   501: goto -> 802
    //   504: ishl
    //   505: ior
    //   506: goto -> 1238
    //   509: ior
    //   510: goto -> 155
    //   513: isub
    //   514: goto -> 215
    //   517: dup2
    //   518: goto -> 756
    //   521: dup
    //   522: goto -> 563
    //   525: ishr
    //   526: swap
    //   527: bipush #11
    //   529: goto -> 729
    //   532: isub
    //   533: goto -> 52
    //   536: bipush #99
    //   538: goto -> 442
    //   541: iand
    //   542: iconst_3
    //   543: goto -> 811
    //   546: iconst_0
    //   547: goto -> 332
    //   550: dup
    //   551: iconst_0
    //   552: goto -> 326
    //   555: ishl
    //   556: goto -> 509
    //   559: pop
    //   560: goto -> 192
    //   563: ldc 65534
    //   565: goto -> 90
    //   568: ior
    //   569: goto -> 788
    //   572: iconst_0
    //   573: goto -> 375
    //   576: ldc 250658975
    //   578: goto -> 532
    //   581: bipush #108
    //   583: iadd
    //   584: goto -> 351
    //   587: aload_3
    //   588: iconst_4
    //   589: aaload
    //   590: checkcast java/lang/Integer
    //   593: invokevirtual intValue : ()I
    //   596: istore #10
    //   598: goto -> 235
    //   601: dup
    //   602: getstatic dv.pal : [Ljava/lang/invoke/MethodHandle;
    //   605: swap
    //   606: iload #10
    //   608: goto -> 1046
    //   611: ldc 1715346375
    //   613: ixor
    //   614: goto -> 870
    //   617: ishr
    //   618: swap
    //   619: bipush #14
    //   621: goto -> 183
    //   624: swap
    //   625: dup
    //   626: invokevirtual length : ()I
    //   629: swap
    //   630: dup_x2
    //   631: pop
    //   632: goto -> 517
    //   635: new java/lang/UnsupportedOperationException
    //   638: dup
    //   639: ldc 'Unsupported handle type!'
    //   641: invokespecial <init> : (Ljava/lang/String;)V
    //   644: athrow
    //   645: iadd
    //   646: goto -> 459
    //   649: dup2
    //   650: goto -> 762
    //   653: iadd
    //   654: goto -> 1078
    //   657: ior
    //   658: goto -> 336
    //   661: ldc 1846907966
    //   663: goto -> 1111
    //   666: ldc 250658975
    //   668: goto -> 1319
    //   671: aload_0
    //   672: aload #7
    //   674: aload #5
    //   676: aload #6
    //   678: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   681: goto -> 601
    //   684: sipush #222
    //   687: goto -> 296
    //   690: pop2
    //   691: invokevirtual toString : ()Ljava/lang/String;
    //   694: ldc dv
    //   696: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   699: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   702: astore #6
    //   704: aload_3
    //   705: iconst_3
    //   706: aaload
    //   707: checkcast java/lang/String
    //   710: new java/lang/StringBuilder
    //   713: dup
    //   714: dup2_x1
    //   715: pop2
    //   716: invokespecial <init> : (Ljava/lang/String;)V
    //   719: ldc 358797828
    //   721: goto -> 273
    //   724: ldc 56342136
    //   726: goto -> 492
    //   729: ishl
    //   730: ior
    //   731: goto -> 1025
    //   734: pop
    //   735: goto -> 1256
    //   738: iconst_5
    //   739: goto -> 1058
    //   742: sipush #209
    //   745: goto -> 852
    //   748: ixor
    //   749: goto -> 925
    //   752: ior
    //   753: goto -> 1016
    //   756: if_icmpge -> 57
    //   759: goto -> 559
    //   762: if_icmpge -> 300
    //   765: goto -> 822
    //   768: iand
    //   769: iconst_5
    //   770: goto -> 525
    //   773: ldc 1591193224
    //   775: goto -> 889
    //   778: ishr
    //   779: swap
    //   780: iconst_0
    //   781: goto -> 1244
    //   784: iadd
    //   785: goto -> 1041
    //   788: ldc 160305360
    //   790: goto -> 1252
    //   793: ldc 838750143
    //   795: goto -> 106
    //   798: isub
    //   799: goto -> 487
    //   802: ldc 4723597
    //   804: goto -> 1304
    //   807: iadd
    //   808: goto -> 393
    //   811: ishr
    //   812: swap
    //   813: bipush #13
    //   815: goto -> 1065
    //   818: ixor
    //   819: goto -> 140
    //   822: pop
    //   823: goto -> 3
    //   826: dup2
    //   827: goto -> 369
    //   830: ixor
    //   831: goto -> 919
    //   834: ixor
    //   835: goto -> 454
    //   838: ishr
    //   839: swap
    //   840: bipush #15
    //   842: goto -> 496
    //   845: sipush #186
    //   848: isub
    //   849: goto -> 1093
    //   852: isub
    //   853: goto -> 521
    //   856: ldc 127551723
    //   858: goto -> 1185
    //   861: ldc 1502634108
    //   863: goto -> 807
    //   866: ishl
    //   867: goto -> 389
    //   870: iadd
    //   871: goto -> 945
    //   874: astore_0
    //   875: new java/lang/invoke/MutableCallSite
    //   878: dup
    //   879: aload_0
    //   880: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   883: areturn
    //   884: ldc -351601389
    //   886: goto -> 10
    //   889: dup
    //   890: goto -> 1139
    //   893: iand
    //   894: goto -> 469
    //   897: dup2
    //   898: invokevirtual charAt : (I)C
    //   901: goto -> 1165
    //   904: sipush #135
    //   907: goto -> 915
    //   910: ldc 1092720815
    //   912: goto -> 1223
    //   915: ixor
    //   916: goto -> 684
    //   919: sipush #165
    //   922: goto -> 421
    //   925: i2c
    //   926: goto -> 94
    //   929: ldc 47422894
    //   931: goto -> 752
    //   934: swap
    //   935: dup
    //   936: invokevirtual length : ()I
    //   939: swap
    //   940: dup_x2
    //   941: pop
    //   942: goto -> 826
    //   945: goto -> 624
    //   948: ldc 64512
    //   950: goto -> 893
    //   953: iconst_5
    //   954: goto -> 340
    //   957: ldc 1107464486
    //   959: goto -> 115
    //   962: lookupswitch default -> 635, 328482720 -> 77, 461617451 -> 77, 466664481 -> 220, 603633938 -> 671, 1420139625 -> 1100
    //   1012: ixor
    //   1013: goto -> 1036
    //   1016: ldc -1963737105
    //   1018: goto -> 1227
    //   1021: i2c
    //   1022: goto -> 1119
    //   1025: dup
    //   1026: ldc 65532
    //   1028: goto -> 1031
    //   1031: iand
    //   1032: iconst_2
    //   1033: goto -> 617
    //   1036: ldc 384619507
    //   1038: goto -> 1308
    //   1041: ldc 984862076
    //   1043: goto -> 1315
    //   1046: ldc 56342136
    //   1048: goto -> 798
    //   1051: sipush #158
    //   1054: isub
    //   1055: goto -> 550
    //   1058: ishr
    //   1059: swap
    //   1060: bipush #11
    //   1062: goto -> 555
    //   1065: ishl
    //   1066: ior
    //   1067: goto -> 161
    //   1070: pop
    //   1071: goto -> 661
    //   1074: dup
    //   1075: goto -> 402
    //   1078: goto -> 934
    //   1081: isub
    //   1082: goto -> 546
    //   1085: aaload
    //   1086: goto -> 362
    //   1089: iand
    //   1090: goto -> 953
    //   1093: sipush #254
    //   1096: isub
    //   1097: goto -> 31
    //   1100: aload_0
    //   1101: aload #7
    //   1103: aload #6
    //   1105: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1108: goto -> 601
    //   1111: dup
    //   1112: goto -> 398
    //   1115: ior
    //   1116: goto -> 904
    //   1119: dup
    //   1120: dup2_x2
    //   1121: pop2
    //   1122: dup2_x2
    //   1123: dup2_x1
    //   1124: pop2
    //   1125: invokevirtual setCharAt : (IC)V
    //   1128: goto -> 1070
    //   1131: ior
    //   1132: goto -> 1021
    //   1135: iconst_1
    //   1136: goto -> 1207
    //   1139: ixor
    //   1140: goto -> 1135
    //   1143: ldc 4723597
    //   1145: goto -> 1148
    //   1148: iadd
    //   1149: goto -> 268
    //   1152: dup
    //   1153: goto -> 171
    //   1156: ldc 498180895
    //   1158: goto -> 407
    //   1161: isub
    //   1162: goto -> 254
    //   1165: bipush #29
    //   1167: isub
    //   1168: goto -> 411
    //   1171: ldc 1211485823
    //   1173: goto -> 21
    //   1176: ldc 1568530926
    //   1178: goto -> 1248
    //   1181: iadd
    //   1182: goto -> 25
    //   1185: ixor
    //   1186: goto -> 1218
    //   1189: sipush #132
    //   1192: goto -> 1287
    //   1195: dup
    //   1196: dup2_x2
    //   1197: pop2
    //   1198: dup2_x2
    //   1199: dup2_x1
    //   1200: pop2
    //   1201: invokevirtual setCharAt : (IC)V
    //   1204: goto -> 259
    //   1207: ixor
    //   1208: goto -> 653
    //   1211: aload_2
    //   1212: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1215: goto -> 874
    //   1218: ldc 384619507
    //   1220: goto -> 1161
    //   1223: isub
    //   1224: goto -> 962
    //   1227: ixor
    //   1228: goto -> 144
    //   1231: sipush #136
    //   1234: ixor
    //   1235: goto -> 110
    //   1238: dup
    //   1239: ldc 65528
    //   1241: goto -> 541
    //   1244: ishl
    //   1245: goto -> 657
    //   1248: isub
    //   1249: goto -> 286
    //   1252: iand
    //   1253: goto -> 934
    //   1256: aload_3
    //   1257: iconst_0
    //   1258: aaload
    //   1259: checkcast java/lang/Integer
    //   1262: invokevirtual intValue : ()I
    //   1265: istore #4
    //   1267: aload_3
    //   1268: iconst_1
    //   1269: aaload
    //   1270: checkcast java/lang/String
    //   1273: new java/lang/StringBuilder
    //   1276: dup
    //   1277: dup2_x1
    //   1278: pop2
    //   1279: invokespecial <init> : (Ljava/lang/String;)V
    //   1282: ldc -1976421403
    //   1284: goto -> 929
    //   1287: iadd
    //   1288: goto -> 433
    //   1291: bipush #70
    //   1293: goto -> 188
    //   1296: isub
    //   1297: goto -> 666
    //   1300: pop
    //   1301: goto -> 773
    //   1304: iadd
    //   1305: goto -> 478
    //   1308: isub
    //   1309: goto -> 957
    //   1312: goto -> 587
    //   1315: ixor
    //   1316: goto -> 910
    //   1319: isub
    //   1320: goto -> 793
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1340
    //   3: ixor
    //   4: goto -> 526
    //   7: ishl
    //   8: goto -> 441
    //   11: ior
    //   12: goto -> 437
    //   15: aaload
    //   16: goto -> 1349
    //   19: ishl
    //   20: goto -> 11
    //   23: iand
    //   24: goto -> 766
    //   27: ldc -90256564
    //   29: goto -> 615
    //   32: bipush #61
    //   34: goto -> 374
    //   37: dup
    //   38: dup2_x2
    //   39: pop2
    //   40: dup2_x2
    //   41: dup2_x1
    //   42: pop2
    //   43: invokevirtual setCharAt : (IC)V
    //   46: goto -> 404
    //   49: dup2_x2
    //   50: pop2
    //   51: dup2_x2
    //   52: dup2_x1
    //   53: pop2
    //   54: invokevirtual setCharAt : (IC)V
    //   57: goto -> 827
    //   60: bipush #11
    //   62: goto -> 1089
    //   65: swap
    //   66: dup
    //   67: invokevirtual length : ()I
    //   70: swap
    //   71: dup_x2
    //   72: pop
    //   73: goto -> 731
    //   76: bipush #89
    //   78: goto -> 577
    //   81: bipush #24
    //   83: goto -> 1303
    //   86: goto -> 1001
    //   89: ldc 729349377
    //   91: goto -> 672
    //   94: ior
    //   95: goto -> 445
    //   98: pop2
    //   99: invokevirtual toString : ()Ljava/lang/String;
    //   102: ldc dv
    //   104: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   107: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   110: invokevirtual returnType : ()Ljava/lang/Class;
    //   113: astore #7
    //   115: aload_0
    //   116: aload #6
    //   118: aload #5
    //   120: aload #7
    //   122: iload #4
    //   124: goto -> 1046
    //   127: ldc -1899446280
    //   129: goto -> 1016
    //   132: dup
    //   133: goto -> 495
    //   136: ior
    //   137: goto -> 1168
    //   140: ixor
    //   141: goto -> 1032
    //   144: iand
    //   145: goto -> 1155
    //   148: ixor
    //   149: goto -> 291
    //   152: isub
    //   153: goto -> 173
    //   156: i2c
    //   157: goto -> 1220
    //   160: ldc 1787921126
    //   162: goto -> 1324
    //   165: iadd
    //   166: goto -> 1328
    //   169: iadd
    //   170: goto -> 458
    //   173: swap
    //   174: aastore
    //   175: goto -> 1124
    //   178: ixor
    //   179: goto -> 866
    //   182: ixor
    //   183: goto -> 160
    //   186: bipush #79
    //   188: goto -> 856
    //   191: ixor
    //   192: goto -> 308
    //   195: dup
    //   196: goto -> 1240
    //   199: ixor
    //   200: goto -> 378
    //   203: ldc 1346721
    //   205: goto -> 1232
    //   208: astore_0
    //   209: new java/lang/invoke/MutableCallSite
    //   212: dup
    //   213: aload_0
    //   214: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   217: areturn
    //   218: ior
    //   219: goto -> 203
    //   222: ishr
    //   223: swap
    //   224: bipush #15
    //   226: goto -> 808
    //   229: bipush #22
    //   231: goto -> 927
    //   234: ldc 593559095
    //   236: goto -> 780
    //   239: iadd
    //   240: goto -> 76
    //   243: isub
    //   244: goto -> 1311
    //   247: dup2
    //   248: invokevirtual charAt : (I)C
    //   251: goto -> 417
    //   254: pop2
    //   255: invokevirtual toString : ()Ljava/lang/String;
    //   258: astore #5
    //   260: aload_3
    //   261: iconst_2
    //   262: aaload
    //   263: checkcast java/lang/String
    //   266: new java/lang/StringBuilder
    //   269: dup
    //   270: dup2_x1
    //   271: pop2
    //   272: invokespecial <init> : (Ljava/lang/String;)V
    //   275: ldc -26838708
    //   277: goto -> 476
    //   280: swap
    //   281: bipush #14
    //   283: ishl
    //   284: goto -> 1012
    //   287: ior
    //   288: goto -> 624
    //   291: ldc 2101102045
    //   293: goto -> 1141
    //   296: iload #11
    //   298: ifeq -> 914
    //   301: goto -> 574
    //   304: iconst_0
    //   305: goto -> 395
    //   308: iadd
    //   309: goto -> 86
    //   312: isub
    //   313: goto -> 705
    //   316: iconst_1
    //   317: goto -> 994
    //   320: lookupswitch default -> 784, 689088110 -> 426, 1583816959 -> 531, 1885959834 -> 511, 2012585754 -> 1201
    //   364: sipush #179
    //   367: goto -> 239
    //   370: isub
    //   371: goto -> 467
    //   374: iadd
    //   375: goto -> 195
    //   378: ldc 1887480212
    //   380: goto -> 148
    //   383: dup
    //   384: dup2_x2
    //   385: pop2
    //   386: dup2_x2
    //   387: dup2_x1
    //   388: pop2
    //   389: invokevirtual setCharAt : (IC)V
    //   392: goto -> 1197
    //   395: ior
    //   396: goto -> 1097
    //   399: ldc 1863491546
    //   401: goto -> 182
    //   404: pop
    //   405: goto -> 449
    //   408: isub
    //   409: goto -> 761
    //   412: ldc 284983707
    //   414: goto -> 1093
    //   417: dup
    //   418: goto -> 720
    //   421: bipush #7
    //   423: goto -> 504
    //   426: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   429: goto -> 296
    //   432: iconst_2
    //   433: ishr
    //   434: goto -> 280
    //   437: i2c
    //   438: goto -> 37
    //   441: ior
    //   442: goto -> 1151
    //   445: dup
    //   446: goto -> 816
    //   449: ldc 1392281143
    //   451: goto -> 27
    //   454: isub
    //   455: goto -> 1120
    //   458: ldc 2051462276
    //   460: goto -> 199
    //   463: pop
    //   464: goto -> 935
    //   467: ldc 943519212
    //   469: goto -> 1042
    //   472: isub
    //   473: goto -> 1145
    //   476: dup
    //   477: goto -> 848
    //   480: sipush #212
    //   483: goto -> 549
    //   486: ldc 1299219394
    //   488: goto -> 370
    //   491: iand
    //   492: goto -> 946
    //   495: iadd
    //   496: goto -> 804
    //   499: bipush #37
    //   501: goto -> 1160
    //   504: ishr
    //   505: swap
    //   506: bipush #9
    //   508: goto -> 19
    //   511: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   514: goto -> 296
    //   517: ldc -818429128
    //   519: goto -> 894
    //   522: iconst_1
    //   523: goto -> 222
    //   526: ldc 2101102045
    //   528: goto -> 243
    //   531: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   534: goto -> 296
    //   537: sipush #176
    //   540: goto -> 178
    //   543: ldc_w 719144402
    //   546: goto -> 165
    //   549: isub
    //   550: goto -> 499
    //   553: isub
    //   554: goto -> 591
    //   557: iand
    //   558: goto -> 316
    //   561: goto -> 65
    //   564: sipush #186
    //   567: goto -> 794
    //   570: ior
    //   571: goto -> 888
    //   574: goto -> 1124
    //   577: iadd
    //   578: goto -> 564
    //   581: iand
    //   582: goto -> 1073
    //   585: if_icmpge -> 98
    //   588: goto -> 1077
    //   591: ldc_w 1787354215
    //   594: goto -> 942
    //   597: ldc_w 49152
    //   600: goto -> 144
    //   603: ishr
    //   604: swap
    //   605: bipush #16
    //   607: goto -> 1116
    //   610: ldc 65534
    //   612: goto -> 1307
    //   615: ixor
    //   616: goto -> 1334
    //   619: ldc 1887480212
    //   621: goto -> 3
    //   624: sipush #229
    //   627: goto -> 140
    //   630: ldc_w 306217731
    //   633: goto -> 517
    //   636: pop2
    //   637: invokevirtual toString : ()Ljava/lang/String;
    //   640: iconst_0
    //   641: ldc dv
    //   643: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   646: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   649: astore #6
    //   651: aload_3
    //   652: iconst_3
    //   653: aaload
    //   654: checkcast java/lang/String
    //   657: new java/lang/StringBuilder
    //   660: dup
    //   661: dup2_x1
    //   662: pop2
    //   663: invokespecial <init> : (Ljava/lang/String;)V
    //   666: ldc_w 1735696683
    //   669: goto -> 132
    //   672: isub
    //   673: goto -> 798
    //   676: ior
    //   677: goto -> 860
    //   680: dup2
    //   681: goto -> 1270
    //   684: nop
    //   685: nop
    //   686: nop
    //   687: nop
    //   688: nop
    //   689: athrow
    //   690: ishl
    //   691: goto -> 136
    //   694: ldc_w 769468142
    //   697: goto -> 1224
    //   700: bipush #50
    //   702: goto -> 1236
    //   705: ldc_w 377277030
    //   708: goto -> 884
    //   711: ldc_w 1854366870
    //   714: goto -> 1320
    //   717: goto -> 950
    //   720: ldc 65532
    //   722: iand
    //   723: goto -> 432
    //   726: ldc 1863491546
    //   728: goto -> 1164
    //   731: dup2
    //   732: goto -> 1286
    //   735: dup
    //   736: goto -> 1265
    //   739: iconst_0
    //   740: goto -> 603
    //   743: ixor
    //   744: goto -> 32
    //   747: getstatic dv.pal : [Ljava/lang/invoke/MethodHandle;
    //   750: iload #10
    //   752: goto -> 726
    //   755: ldc_w 769468142
    //   758: goto -> 169
    //   761: ldc 943519212
    //   763: goto -> 472
    //   766: iadd
    //   767: goto -> 561
    //   770: ldc_w 65535
    //   773: goto -> 880
    //   776: iand
    //   777: goto -> 421
    //   780: ixor
    //   781: goto -> 320
    //   784: new java/lang/UnsupportedOperationException
    //   787: dup
    //   788: ldc 'Unsupported handle type!'
    //   790: invokespecial <init> : (Ljava/lang/String;)V
    //   793: athrow
    //   794: isub
    //   795: goto -> 735
    //   798: ldc_w 1879434094
    //   801: goto -> 553
    //   804: iconst_0
    //   805: goto -> 218
    //   808: ishl
    //   809: goto -> 1249
    //   812: ixor
    //   813: goto -> 619
    //   816: ldc_w 65408
    //   819: goto -> 776
    //   822: ldc 1787921126
    //   824: goto -> 312
    //   827: pop
    //   828: goto -> 1135
    //   831: iconst_0
    //   832: istore #11
    //   834: aload_3
    //   835: iconst_4
    //   836: aaload
    //   837: checkcast java/lang/Integer
    //   840: invokevirtual intValue : ()I
    //   843: istore #10
    //   845: goto -> 747
    //   848: ishl
    //   849: goto -> 304
    //   852: iadd
    //   853: goto -> 229
    //   856: iadd
    //   857: goto -> 81
    //   860: ldc_w 19136513
    //   863: goto -> 23
    //   866: sipush #220
    //   869: goto -> 1024
    //   872: ixor
    //   873: goto -> 1110
    //   876: dup
    //   877: goto -> 610
    //   880: iand
    //   881: goto -> 739
    //   884: ixor
    //   885: goto -> 694
    //   888: ldc_w 158404161
    //   891: goto -> 581
    //   894: imul
    //   895: goto -> 1276
    //   898: iand
    //   899: goto -> 65
    //   902: ldc_w -1623134842
    //   905: goto -> 1212
    //   908: sipush #147
    //   911: goto -> 1245
    //   914: dup
    //   915: getstatic dv.pal : [Ljava/lang/invoke/MethodHandle;
    //   918: swap
    //   919: iload #10
    //   921: goto -> 399
    //   924: goto -> 1292
    //   927: ixor
    //   928: goto -> 480
    //   931: isub
    //   932: goto -> 15
    //   935: dup2
    //   936: invokevirtual charAt : (I)C
    //   939: goto -> 1343
    //   942: ixor
    //   943: goto -> 1186
    //   946: iconst_3
    //   947: goto -> 1103
    //   950: aload_3
    //   951: iconst_0
    //   952: aaload
    //   953: checkcast java/lang/Integer
    //   956: invokevirtual intValue : ()I
    //   959: istore #4
    //   961: aload_3
    //   962: iconst_1
    //   963: aaload
    //   964: checkcast java/lang/String
    //   967: new java/lang/StringBuilder
    //   970: dup
    //   971: dup2_x1
    //   972: pop2
    //   973: invokespecial <init> : (Ljava/lang/String;)V
    //   976: ldc_w -75803562
    //   979: goto -> 1063
    //   982: isub
    //   983: goto -> 876
    //   986: dup2
    //   987: goto -> 585
    //   990: ishl
    //   991: goto -> 94
    //   994: ishr
    //   995: swap
    //   996: bipush #15
    //   998: goto -> 990
    //   1001: swap
    //   1002: dup
    //   1003: invokevirtual length : ()I
    //   1006: swap
    //   1007: dup_x2
    //   1008: pop
    //   1009: goto -> 680
    //   1012: ior
    //   1013: goto -> 186
    //   1016: ior
    //   1017: goto -> 1069
    //   1020: ixor
    //   1021: goto -> 908
    //   1024: iadd
    //   1025: goto -> 1207
    //   1028: iadd
    //   1029: goto -> 711
    //   1032: i2c
    //   1033: goto -> 383
    //   1036: sipush #249
    //   1039: goto -> 1020
    //   1042: isub
    //   1043: goto -> 1253
    //   1046: ldc_w 1759951359
    //   1049: goto -> 1228
    //   1052: ishr
    //   1053: swap
    //   1054: iconst_2
    //   1055: goto -> 690
    //   1058: ldc 2051462276
    //   1060: goto -> 812
    //   1063: ldc_w 280695241
    //   1066: goto -> 1216
    //   1069: iconst_0
    //   1070: goto -> 676
    //   1073: iadd
    //   1074: goto -> 924
    //   1077: pop
    //   1078: goto -> 1174
    //   1081: pop
    //   1082: goto -> 247
    //   1085: ixor
    //   1086: goto -> 543
    //   1089: ixor
    //   1090: goto -> 1036
    //   1093: ixor
    //   1094: goto -> 89
    //   1097: ldc_w -2013254968
    //   1100: goto -> 898
    //   1103: ishr
    //   1104: swap
    //   1105: bipush #13
    //   1107: goto -> 7
    //   1110: sipush #178
    //   1113: goto -> 852
    //   1116: ishl
    //   1117: goto -> 287
    //   1120: dup
    //   1121: goto -> 770
    //   1124: aload_2
    //   1125: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1128: goto -> 208
    //   1131: pop
    //   1132: goto -> 717
    //   1135: ldc_w 714303301
    //   1138: goto -> 127
    //   1141: isub
    //   1142: goto -> 486
    //   1145: ldc_w 1179459027
    //   1148: goto -> 931
    //   1151: dup
    //   1152: goto -> 597
    //   1155: bipush #14
    //   1157: goto -> 1052
    //   1160: isub
    //   1161: goto -> 1181
    //   1164: ixor
    //   1165: goto -> 822
    //   1168: sipush #223
    //   1171: goto -> 454
    //   1174: dup2
    //   1175: invokevirtual charAt : (I)C
    //   1178: goto -> 1259
    //   1181: bipush #94
    //   1183: goto -> 982
    //   1186: ldc_w 586918308
    //   1189: goto -> 1085
    //   1192: bipush #96
    //   1194: goto -> 872
    //   1197: pop
    //   1198: goto -> 630
    //   1201: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1204: goto -> 296
    //   1207: bipush #117
    //   1209: goto -> 743
    //   1212: ixor
    //   1213: goto -> 1001
    //   1216: imul
    //   1217: goto -> 902
    //   1220: dup
    //   1221: goto -> 49
    //   1224: iadd
    //   1225: goto -> 1058
    //   1228: ixor
    //   1229: goto -> 412
    //   1232: iand
    //   1233: goto -> 1292
    //   1236: isub
    //   1237: goto -> 60
    //   1240: ldc 65528
    //   1242: goto -> 491
    //   1245: iadd
    //   1246: goto -> 364
    //   1249: ior
    //   1250: goto -> 156
    //   1253: ldc_w 1179459027
    //   1256: goto -> 152
    //   1259: bipush #87
    //   1261: ixor
    //   1262: goto -> 537
    //   1265: ldc 65534
    //   1267: goto -> 557
    //   1270: if_icmpge -> 254
    //   1273: goto -> 463
    //   1276: iconst_1
    //   1277: goto -> 570
    //   1280: ldc_w 377277030
    //   1283: goto -> 1316
    //   1286: if_icmpge -> 636
    //   1289: goto -> 1081
    //   1292: swap
    //   1293: dup
    //   1294: invokevirtual length : ()I
    //   1297: swap
    //   1298: dup_x2
    //   1299: pop
    //   1300: goto -> 986
    //   1303: iadd
    //   1304: goto -> 1192
    //   1307: iand
    //   1308: goto -> 522
    //   1311: ldc 1299219394
    //   1313: goto -> 408
    //   1316: ixor
    //   1317: goto -> 755
    //   1320: iadd
    //   1321: goto -> 234
    //   1324: isub
    //   1325: goto -> 1280
    //   1328: ldc_w 1491162869
    //   1331: goto -> 1028
    //   1334: ldc_w -1469952646
    //   1337: goto -> 191
    //   1340: goto -> 831
    //   1343: bipush #61
    //   1345: isub
    //   1346: goto -> 700
    //   1349: dup
    //   1350: ifnonnull -> 296
    //   1353: goto -> 1131
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dv.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */