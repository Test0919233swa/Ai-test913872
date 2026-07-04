import dev.krypton.native.Loader;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.LinkedHashMap;
import java.util.Map;

public class jj extends LinkedHashMap<n, Boolean> {
  public static final MethodHandle[] vrf = new MethodHandle[(0xAC90ED11 ^ 0x86E3A5D6 | 0x1) & 0x9000B421];
  
  public jj(tn paramtn, int paramInt, float paramFloat, boolean paramBoolean) {
    super(paramInt, paramFloat, paramBoolean);
  }
  
  public boolean removeEldestEntry(Map.Entry paramEntry) {
    // Byte code:
    //   0: goto -> 4
    //   3: ireturn
    //   4: goto -> 11
    //   7: iconst_0
    //   8: goto -> 3
    //   11: aload_0
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   17: sipush #10000
    //   20: if_icmple -> 7
    //   23: iconst_1
    //   24: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1140
    //   3: iadd
    //   4: goto -> 276
    //   7: ldc 1085824068
    //   9: goto -> 679
    //   12: aload_0
    //   13: aload #7
    //   15: aload #6
    //   17: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   20: goto -> 217
    //   23: ishl
    //   24: goto -> 911
    //   27: pop2
    //   28: invokevirtual toString : ()Ljava/lang/String;
    //   31: astore #5
    //   33: aload_3
    //   34: iconst_2
    //   35: aaload
    //   36: checkcast java/lang/String
    //   39: new java/lang/StringBuilder
    //   42: dup
    //   43: dup2_x1
    //   44: pop2
    //   45: invokespecial <init> : (Ljava/lang/String;)V
    //   48: ldc -1666858929
    //   50: goto -> 901
    //   53: ldc 1213336723
    //   55: goto -> 92
    //   58: ldc -2094660179
    //   60: goto -> 53
    //   63: dup
    //   64: dup2_x2
    //   65: pop2
    //   66: dup2_x2
    //   67: dup2_x1
    //   68: pop2
    //   69: invokevirtual setCharAt : (IC)V
    //   72: goto -> 1007
    //   75: dup
    //   76: goto -> 848
    //   79: ixor
    //   80: goto -> 175
    //   83: iand
    //   84: goto -> 491
    //   87: ldc 1071687862
    //   89: goto -> 1277
    //   92: ishr
    //   93: goto -> 169
    //   96: aload_0
    //   97: aload #7
    //   99: aload #5
    //   101: aload #6
    //   103: ldc jj
    //   105: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   108: goto -> 217
    //   111: ldc -1221470012
    //   113: swap
    //   114: ishl
    //   115: goto -> 747
    //   118: ldc 2087119858
    //   120: goto -> 837
    //   123: ishl
    //   124: goto -> 1249
    //   127: ior
    //   128: goto -> 281
    //   131: bipush #83
    //   133: goto -> 757
    //   136: iadd
    //   137: goto -> 118
    //   140: ior
    //   141: goto -> 1184
    //   144: isub
    //   145: goto -> 1131
    //   148: aload_0
    //   149: aload #7
    //   151: aload #5
    //   153: aload #6
    //   155: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   158: goto -> 217
    //   161: ishl
    //   162: goto -> 1202
    //   165: ixor
    //   166: goto -> 1151
    //   169: sipush #-3995
    //   172: goto -> 629
    //   175: ldc 1332111055
    //   177: goto -> 341
    //   180: ldc 313650842
    //   182: goto -> 720
    //   185: ixor
    //   186: goto -> 380
    //   189: ishl
    //   190: goto -> 994
    //   193: ldc 7764245
    //   195: goto -> 1289
    //   198: iadd
    //   199: goto -> 482
    //   202: ishr
    //   203: swap
    //   204: bipush #13
    //   206: goto -> 1088
    //   209: iand
    //   210: goto -> 1332
    //   213: iadd
    //   214: goto -> 193
    //   217: dup
    //   218: getstatic jj.vrf : [Ljava/lang/invoke/MethodHandle;
    //   221: swap
    //   222: iload #10
    //   224: goto -> 551
    //   227: bipush #7
    //   229: goto -> 797
    //   232: iand
    //   233: goto -> 585
    //   236: iushr
    //   237: goto -> 670
    //   240: goto -> 1332
    //   243: ldc 439774916
    //   245: goto -> 633
    //   248: iand
    //   249: goto -> 329
    //   252: ishl
    //   253: goto -> 140
    //   256: bipush #70
    //   258: goto -> 144
    //   261: iand
    //   262: goto -> 1328
    //   265: sipush #195
    //   268: goto -> 703
    //   271: ldc 708974390
    //   273: goto -> 1281
    //   276: ldc 889815114
    //   278: goto -> 136
    //   281: ldc 287408343
    //   283: goto -> 248
    //   286: iadd
    //   287: goto -> 831
    //   290: iadd
    //   291: goto -> 376
    //   294: dup2
    //   295: goto -> 518
    //   298: dup
    //   299: goto -> 355
    //   302: dup2
    //   303: invokevirtual charAt : (I)C
    //   306: goto -> 641
    //   309: swap
    //   310: dup
    //   311: invokevirtual length : ()I
    //   314: swap
    //   315: dup_x2
    //   316: pop
    //   317: goto -> 637
    //   320: iand
    //   321: goto -> 949
    //   324: ldc 1384408020
    //   326: goto -> 448
    //   329: iadd
    //   330: goto -> 1266
    //   333: pop
    //   334: goto -> 58
    //   337: isub
    //   338: goto -> 716
    //   341: isub
    //   342: goto -> 513
    //   345: bipush #77
    //   347: goto -> 165
    //   350: ldc 65024
    //   352: goto -> 560
    //   355: ldc 49152
    //   357: goto -> 232
    //   360: iconst_2
    //   361: goto -> 821
    //   364: iadd
    //   365: goto -> 665
    //   368: iadd
    //   369: goto -> 541
    //   372: pop
    //   373: goto -> 1011
    //   376: i2c
    //   377: goto -> 529
    //   380: ldc 364258021
    //   382: goto -> 3
    //   385: ldc -637228080
    //   387: goto -> 7
    //   390: ldc -175140180
    //   392: goto -> 1192
    //   395: dup
    //   396: ifnonnull -> 217
    //   399: goto -> 1098
    //   402: ldc -426361047
    //   404: goto -> 390
    //   407: if_icmpge -> 915
    //   410: goto -> 778
    //   413: aload_3
    //   414: iconst_4
    //   415: aaload
    //   416: checkcast java/lang/Integer
    //   419: invokevirtual intValue : ()I
    //   422: istore #10
    //   424: goto -> 602
    //   427: isub
    //   428: goto -> 265
    //   431: ldc 364258021
    //   433: goto -> 975
    //   436: dup
    //   437: dup2_x2
    //   438: pop2
    //   439: dup2_x2
    //   440: dup2_x1
    //   441: pop2
    //   442: invokevirtual setCharAt : (IC)V
    //   445: goto -> 333
    //   448: isub
    //   449: goto -> 524
    //   452: ior
    //   453: goto -> 1179
    //   456: swap
    //   457: dup
    //   458: invokevirtual length : ()I
    //   461: swap
    //   462: dup_x2
    //   463: pop
    //   464: goto -> 294
    //   467: isub
    //   468: goto -> 693
    //   471: dup2
    //   472: invokevirtual charAt : (I)C
    //   475: goto -> 790
    //   478: ixor
    //   479: goto -> 75
    //   482: bipush #8
    //   484: goto -> 290
    //   487: aaload
    //   488: goto -> 395
    //   491: iadd
    //   492: goto -> 240
    //   495: ldc 65532
    //   497: goto -> 261
    //   500: iand
    //   501: goto -> 1157
    //   504: ldc 679033531
    //   506: goto -> 739
    //   509: ishl
    //   510: goto -> 1241
    //   513: ldc 1682299615
    //   515: goto -> 966
    //   518: if_icmpge -> 881
    //   521: goto -> 372
    //   524: ldc 873913677
    //   526: goto -> 1245
    //   529: dup
    //   530: dup2_x2
    //   531: pop2
    //   532: dup2_x2
    //   533: dup2_x1
    //   534: pop2
    //   535: invokevirtual setCharAt : (IC)V
    //   538: goto -> 962
    //   541: sipush #237
    //   544: goto -> 1307
    //   547: ixor
    //   548: goto -> 1170
    //   551: ldc 130867565
    //   553: goto -> 364
    //   556: ixor
    //   557: goto -> 711
    //   560: iand
    //   561: goto -> 614
    //   564: ishr
    //   565: swap
    //   566: bipush #12
    //   568: goto -> 23
    //   571: iconst_0
    //   572: goto -> 452
    //   575: ldc 65408
    //   577: goto -> 610
    //   580: ldc 65520
    //   582: goto -> 689
    //   585: bipush #14
    //   587: goto -> 1107
    //   590: ishr
    //   591: swap
    //   592: bipush #6
    //   594: goto -> 509
    //   597: ldc 2087119858
    //   599: goto -> 813
    //   602: getstatic jj.vrf : [Ljava/lang/invoke/MethodHandle;
    //   605: iload #10
    //   607: goto -> 1293
    //   610: iand
    //   611: goto -> 227
    //   614: bipush #9
    //   616: goto -> 841
    //   619: astore_0
    //   620: new java/lang/invoke/MutableCallSite
    //   623: dup
    //   624: aload_0
    //   625: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   628: areturn
    //   629: ixor
    //   630: goto -> 774
    //   633: iadd
    //   634: goto -> 1102
    //   637: dup2
    //   638: goto -> 825
    //   641: bipush #36
    //   643: isub
    //   644: goto -> 360
    //   647: isub
    //   648: goto -> 1323
    //   651: ior
    //   652: goto -> 804
    //   655: dup
    //   656: goto -> 580
    //   659: bipush #78
    //   661: isub
    //   662: goto -> 345
    //   665: ldc 7764245
    //   667: goto -> 467
    //   670: ior
    //   671: goto -> 1166
    //   674: ldc 873913677
    //   676: goto -> 782
    //   679: ior
    //   680: goto -> 1285
    //   683: sipush #198
    //   686: goto -> 547
    //   689: iand
    //   690: goto -> 1143
    //   693: ldc 905358592
    //   695: goto -> 707
    //   698: ldc 162173000
    //   700: goto -> 647
    //   703: ixor
    //   704: goto -> 1269
    //   707: ixor
    //   708: goto -> 1261
    //   711: ldc 2066099938
    //   713: goto -> 79
    //   716: i2c
    //   717: goto -> 436
    //   720: iand
    //   721: goto -> 309
    //   724: bipush #72
    //   726: goto -> 873
    //   729: new java/lang/UnsupportedOperationException
    //   732: dup
    //   733: ldc 'Unsupported handle type!'
    //   735: invokespecial <init> : (Ljava/lang/String;)V
    //   738: athrow
    //   739: ixor
    //   740: goto -> 243
    //   743: ixor
    //   744: goto -> 431
    //   747: iconst_0
    //   748: goto -> 1113
    //   751: sipush #217
    //   754: goto -> 1147
    //   757: iadd
    //   758: goto -> 868
    //   761: aload_2
    //   762: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   765: goto -> 619
    //   768: sipush #247
    //   771: goto -> 337
    //   774: iadd
    //   775: goto -> 979
    //   778: pop
    //   779: goto -> 471
    //   782: iadd
    //   783: goto -> 1135
    //   786: iadd
    //   787: goto -> 87
    //   790: sipush #186
    //   793: isub
    //   794: goto -> 1018
    //   797: ishr
    //   798: swap
    //   799: bipush #9
    //   801: goto -> 252
    //   804: dup
    //   805: goto -> 1161
    //   808: ldc 88080393
    //   810: goto -> 83
    //   813: iadd
    //   814: goto -> 487
    //   817: isub
    //   818: goto -> 906
    //   821: iadd
    //   822: goto -> 1315
    //   825: if_icmpge -> 27
    //   828: goto -> 1303
    //   831: sipush #219
    //   834: goto -> 1311
    //   837: iadd
    //   838: goto -> 998
    //   841: ishr
    //   842: swap
    //   843: bipush #7
    //   845: goto -> 123
    //   848: ldc 65528
    //   850: goto -> 500
    //   853: ldc 1553588738
    //   855: goto -> 556
    //   858: sipush #242
    //   861: goto -> 478
    //   864: dup2
    //   865: goto -> 407
    //   868: bipush #90
    //   870: goto -> 198
    //   873: isub
    //   874: goto -> 256
    //   877: iadd
    //   878: goto -> 1298
    //   881: pop2
    //   882: invokevirtual toString : ()Ljava/lang/String;
    //   885: iconst_0
    //   886: ldc jj
    //   888: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   891: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   894: astore #7
    //   896: iload #4
    //   898: goto -> 271
    //   901: ldc 2025476920
    //   903: goto -> 1273
    //   906: ldc 42491865
    //   908: goto -> 185
    //   911: ior
    //   912: goto -> 768
    //   915: pop2
    //   916: invokevirtual toString : ()Ljava/lang/String;
    //   919: ldc jj
    //   921: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   924: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   927: astore #6
    //   929: aload_3
    //   930: iconst_3
    //   931: aaload
    //   932: checkcast java/lang/String
    //   935: new java/lang/StringBuilder
    //   938: dup
    //   939: dup2_x1
    //   940: pop2
    //   941: invokespecial <init> : (Ljava/lang/String;)V
    //   944: ldc 2116868033
    //   946: goto -> 954
    //   949: bipush #10
    //   951: goto -> 590
    //   954: dup
    //   955: goto -> 877
    //   958: ixor
    //   959: goto -> 1092
    //   962: pop
    //   963: goto -> 402
    //   966: ixor
    //   967: goto -> 504
    //   970: ldc 1709633037
    //   972: goto -> 1319
    //   975: iadd
    //   976: goto -> 1197
    //   979: goto -> 309
    //   982: bipush #44
    //   984: goto -> 286
    //   987: ishr
    //   988: swap
    //   989: bipush #14
    //   991: goto -> 161
    //   994: ior
    //   995: goto -> 982
    //   998: swap
    //   999: aastore
    //   1000: goto -> 761
    //   1003: ixor
    //   1004: goto -> 324
    //   1007: pop
    //   1008: goto -> 385
    //   1011: dup2
    //   1012: invokevirtual charAt : (I)C
    //   1015: goto -> 659
    //   1018: bipush #24
    //   1020: goto -> 1206
    //   1023: aload_0
    //   1024: aload #7
    //   1026: aload #5
    //   1028: aload #6
    //   1030: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1033: goto -> 217
    //   1036: lookupswitch default -> 729, 459344822 -> 1023, 1263072618 -> 148, 1378878621 -> 96, 1509566906 -> 1023, 1925531447 -> 12
    //   1088: ishl
    //   1089: goto -> 651
    //   1092: sipush #192
    //   1095: goto -> 1175
    //   1098: pop
    //   1099: goto -> 1210
    //   1102: ldc 969107223
    //   1104: goto -> 786
    //   1107: ishr
    //   1108: swap
    //   1109: iconst_2
    //   1110: goto -> 189
    //   1113: ior
    //   1114: goto -> 180
    //   1117: ldc 905358592
    //   1119: goto -> 1003
    //   1122: isub
    //   1123: goto -> 674
    //   1126: bipush #41
    //   1128: goto -> 958
    //   1131: dup
    //   1132: goto -> 495
    //   1135: ldc 162173000
    //   1137: goto -> 817
    //   1140: goto -> 413
    //   1143: iconst_4
    //   1144: goto -> 564
    //   1147: ixor
    //   1148: goto -> 683
    //   1151: sipush #248
    //   1154: goto -> 368
    //   1157: iconst_3
    //   1158: goto -> 202
    //   1161: ldc 64512
    //   1163: goto -> 320
    //   1166: iconst_1
    //   1167: goto -> 127
    //   1170: bipush #82
    //   1172: goto -> 427
    //   1175: isub
    //   1176: goto -> 655
    //   1179: ldc 88121220
    //   1181: goto -> 209
    //   1184: i2c
    //   1185: goto -> 63
    //   1188: ixor
    //   1189: goto -> 456
    //   1192: ldc -1332316641
    //   1194: goto -> 236
    //   1197: ldc 889815114
    //   1199: goto -> 1253
    //   1202: ior
    //   1203: goto -> 751
    //   1206: ixor
    //   1207: goto -> 724
    //   1210: aload_3
    //   1211: iconst_0
    //   1212: aaload
    //   1213: checkcast java/lang/Integer
    //   1216: invokevirtual intValue : ()I
    //   1219: istore #4
    //   1221: aload_3
    //   1222: iconst_1
    //   1223: aaload
    //   1224: checkcast java/lang/String
    //   1227: new java/lang/StringBuilder
    //   1230: dup
    //   1231: dup2_x1
    //   1232: pop2
    //   1233: invokespecial <init> : (Ljava/lang/String;)V
    //   1236: ldc -670058439
    //   1238: goto -> 111
    //   1241: ior
    //   1242: goto -> 131
    //   1245: iadd
    //   1246: goto -> 698
    //   1249: ior
    //   1250: goto -> 298
    //   1253: iadd
    //   1254: goto -> 597
    //   1257: ior
    //   1258: goto -> 808
    //   1261: ldc 1384408020
    //   1263: goto -> 1122
    //   1266: goto -> 456
    //   1269: dup
    //   1270: goto -> 575
    //   1273: iand
    //   1274: goto -> 571
    //   1277: ixor
    //   1278: goto -> 970
    //   1281: ixor
    //   1282: goto -> 853
    //   1285: iconst_1
    //   1286: goto -> 1257
    //   1289: isub
    //   1290: goto -> 1117
    //   1293: ldc 130867565
    //   1295: goto -> 213
    //   1298: ldc -61231230
    //   1300: goto -> 1188
    //   1303: pop
    //   1304: goto -> 302
    //   1307: isub
    //   1308: goto -> 858
    //   1311: ixor
    //   1312: goto -> 1126
    //   1315: dup
    //   1316: goto -> 350
    //   1319: isub
    //   1320: goto -> 1036
    //   1323: ldc 42491865
    //   1325: goto -> 743
    //   1328: iconst_2
    //   1329: goto -> 987
    //   1332: swap
    //   1333: dup
    //   1334: invokevirtual length : ()I
    //   1337: swap
    //   1338: dup_x2
    //   1339: pop
    //   1340: goto -> 864
  }
  
  public static native void guard();
  
  static {
    Loader.init(jj.class);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\jj.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */