import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum ru {
  obg, hds;
  
  public static final MethodHandle[] kwx;
  
  static {
    // Byte code:
    //   0: ldc ru
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc -929493591
    //   7: ldc 1181558553
    //   9: ishl
    //   10: ldc 1375731727
    //   12: ixor
    //   13: anewarray java/lang/invoke/MethodHandle
    //   16: putstatic ru.kwx : [Ljava/lang/invoke/MethodHandle;
    //   19: goto -> 22
    //   22: goto -> 181
    //   25: pop2
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   31: iconst_0
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   37: checkcast ru
    //   40: putstatic ru.obg : Lru;
    //   43: ldc -259972021
    //   45: ldc -820381258
    //   47: dup_x1
    //   48: ior
    //   49: imul
    //   50: ldc 2121177674
    //   52: ixor
    //   53: ldc '￼耇'
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   60: checkcast java/lang/StringBuilder
    //   63: goto -> 66
    //   66: swap
    //   67: ldc 1496551078
    //   69: ldc -632796679
    //   71: iadd
    //   72: ldc 863754394
    //   74: ixor
    //   75: dup2
    //   76: if_icmpge -> 151
    //   79: pop
    //   80: dup2
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   86: dup
    //   87: iconst_0
    //   88: iand
    //   89: bipush #16
    //   91: ishr
    //   92: swap
    //   93: iconst_0
    //   94: ishl
    //   95: ior
    //   96: dup
    //   97: ldc 61440
    //   99: iand
    //   100: bipush #12
    //   102: ishr
    //   103: swap
    //   104: iconst_4
    //   105: ishl
    //   106: ior
    //   107: dup
    //   108: ldc 65528
    //   110: iand
    //   111: iconst_3
    //   112: ishr
    //   113: swap
    //   114: bipush #13
    //   116: ishl
    //   117: ior
    //   118: sipush #140
    //   121: iadd
    //   122: bipush #54
    //   124: isub
    //   125: i2c
    //   126: dup
    //   127: dup2_x2
    //   128: pop2
    //   129: dup2_x2
    //   130: dup2_x1
    //   131: pop2
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   137: pop
    //   138: ldc 1535303780
    //   140: ldc -95369958
    //   142: imul
    //   143: ldc -919093719
    //   145: ixor
    //   146: iadd
    //   147: swap
    //   148: goto -> 66
    //   151: pop2
    //   152: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   157: iconst_1
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   163: checkcast ru
    //   166: putstatic ru.hds : Lru;
    //   169: <illegal opcode> JNT : ()[Lru;
    //   174: checkcast [Lru;
    //   177: putstatic ru.shb : [Lru;
    //   180: return
    //   181: ldc 1215448228
    //   183: ldc -1695985634
    //   185: ishl
    //   186: iconst_0
    //   187: ixor
    //   188: ldc 'Ｏﲿﱧﱧ'
    //   190: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   195: checkcast java/lang/StringBuilder
    //   198: goto -> 201
    //   201: swap
    //   202: ldc 1079409433
    //   204: dup
    //   205: isub
    //   206: iconst_4
    //   207: ixor
    //   208: dup2
    //   209: if_icmpge -> 25
    //   212: pop
    //   213: dup2
    //   214: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   219: dup
    //   220: ldc 65528
    //   222: iand
    //   223: iconst_3
    //   224: ishr
    //   225: swap
    //   226: bipush #13
    //   228: ishl
    //   229: ior
    //   230: sipush #221
    //   233: ixor
    //   234: sipush #134
    //   237: iadd
    //   238: bipush #46
    //   240: isub
    //   241: sipush #195
    //   244: iadd
    //   245: i2c
    //   246: dup
    //   247: dup2_x2
    //   248: pop2
    //   249: dup2_x2
    //   250: dup2_x1
    //   251: pop2
    //   252: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   257: pop
    //   258: ldc 1776331073
    //   260: ldc 1086436858
    //   262: ishr
    //   263: bipush #27
    //   265: ixor
    //   266: iadd
    //   267: swap
    //   268: goto -> 201
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 935
    //   3: dup
    //   4: goto -> 233
    //   7: bipush #94
    //   9: isub
    //   10: goto -> 1194
    //   13: ldc 1922143033
    //   15: isub
    //   16: goto -> 332
    //   19: ldc 1562181964
    //   21: goto -> 591
    //   24: ior
    //   25: goto -> 615
    //   28: sipush #202
    //   31: ixor
    //   32: goto -> 1333
    //   35: swap
    //   36: aastore
    //   37: goto -> 1352
    //   40: iand
    //   41: goto -> 983
    //   44: iadd
    //   45: goto -> 834
    //   48: ldc -1898968844
    //   50: goto -> 942
    //   53: ior
    //   54: goto -> 114
    //   57: dup2
    //   58: goto -> 201
    //   61: ldc -2140059000
    //   63: goto -> 1067
    //   66: goto -> 271
    //   69: ldc 196694273
    //   71: goto -> 1083
    //   74: ior
    //   75: goto -> 1025
    //   78: bipush #13
    //   80: goto -> 414
    //   83: aload_3
    //   84: iconst_0
    //   85: aaload
    //   86: checkcast java/lang/Integer
    //   89: invokevirtual intValue : ()I
    //   92: istore #4
    //   94: aload_3
    //   95: iconst_1
    //   96: aaload
    //   97: checkcast java/lang/String
    //   100: new java/lang/StringBuilder
    //   103: dup
    //   104: dup2_x1
    //   105: pop2
    //   106: invokespecial <init> : (Ljava/lang/String;)V
    //   109: ldc -1047112983
    //   111: goto -> 1135
    //   114: ldc 16588804
    //   116: goto -> 40
    //   119: ior
    //   120: goto -> 291
    //   123: ior
    //   124: goto -> 1267
    //   127: bipush #9
    //   129: iadd
    //   130: goto -> 1201
    //   133: ldc 505181892
    //   135: goto -> 938
    //   138: bipush #37
    //   140: ixor
    //   141: goto -> 775
    //   144: isub
    //   145: goto -> 1229
    //   148: ior
    //   149: goto -> 360
    //   152: iadd
    //   153: goto -> 1246
    //   156: iadd
    //   157: goto -> 1293
    //   160: pop2
    //   161: invokevirtual toString : ()Ljava/lang/String;
    //   164: astore #5
    //   166: aload_3
    //   167: iconst_2
    //   168: aaload
    //   169: checkcast java/lang/String
    //   172: new java/lang/StringBuilder
    //   175: dup
    //   176: dup2_x1
    //   177: pop2
    //   178: invokespecial <init> : (Ljava/lang/String;)V
    //   181: ldc -1168431347
    //   183: goto -> 1141
    //   186: ishr
    //   187: swap
    //   188: bipush #15
    //   190: goto -> 792
    //   193: ixor
    //   194: goto -> 1313
    //   197: pop
    //   198: goto -> 706
    //   201: if_icmpge -> 843
    //   204: goto -> 1036
    //   207: ldc 595562234
    //   209: goto -> 1377
    //   212: ishl
    //   213: ior
    //   214: goto -> 127
    //   217: isub
    //   218: goto -> 35
    //   221: bipush #78
    //   223: iadd
    //   224: goto -> 28
    //   227: if_icmpge -> 540
    //   230: goto -> 1305
    //   233: ldc 65520
    //   235: iand
    //   236: goto -> 312
    //   239: dup
    //   240: goto -> 1381
    //   243: aload_0
    //   244: aload #7
    //   246: aload #5
    //   248: aload #6
    //   250: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   253: goto -> 889
    //   256: dup
    //   257: goto -> 595
    //   260: ldc 231870134
    //   262: goto -> 619
    //   265: dup
    //   266: ldc 65408
    //   268: goto -> 1004
    //   271: swap
    //   272: dup
    //   273: invokevirtual length : ()I
    //   276: swap
    //   277: dup_x2
    //   278: pop
    //   279: goto -> 1063
    //   282: ishl
    //   283: ior
    //   284: goto -> 1371
    //   287: iadd
    //   288: goto -> 690
    //   291: sipush #231
    //   294: goto -> 659
    //   297: ldc 281470347
    //   299: goto -> 1010
    //   302: iushr
    //   303: goto -> 1160
    //   306: iand
    //   307: bipush #6
    //   309: goto -> 971
    //   312: iconst_4
    //   313: ishr
    //   314: goto -> 628
    //   317: iadd
    //   318: goto -> 831
    //   321: iadd
    //   322: goto -> 1255
    //   325: ishr
    //   326: swap
    //   327: bipush #9
    //   329: goto -> 1155
    //   332: ldc 974257988
    //   334: ixor
    //   335: goto -> 410
    //   338: iand
    //   339: bipush #11
    //   341: goto -> 526
    //   344: iand
    //   345: goto -> 317
    //   348: isub
    //   349: goto -> 670
    //   352: iadd
    //   353: goto -> 19
    //   356: i2c
    //   357: goto -> 1283
    //   360: ldc 495016022
    //   362: goto -> 931
    //   365: ldc 6443381
    //   367: goto -> 873
    //   370: iconst_0
    //   371: goto -> 517
    //   374: aload_0
    //   375: aload #7
    //   377: aload #5
    //   379: aload #6
    //   381: ldc ru
    //   383: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   386: goto -> 889
    //   389: ishl
    //   390: ior
    //   391: goto -> 1147
    //   394: iushr
    //   395: goto -> 370
    //   398: dup
    //   399: goto -> 1181
    //   402: iadd
    //   403: goto -> 365
    //   406: iconst_0
    //   407: goto -> 148
    //   410: iadd
    //   411: goto -> 667
    //   414: ishr
    //   415: swap
    //   416: iconst_3
    //   417: goto -> 1238
    //   420: iadd
    //   421: goto -> 640
    //   424: lookupswitch default -> 1170, 585565193 -> 374, 984381253 -> 954, 1875309028 -> 243, 2026010336 -> 574, 2061882168 -> 243
    //   476: aload_3
    //   477: iconst_4
    //   478: aaload
    //   479: checkcast java/lang/Integer
    //   482: invokevirtual intValue : ()I
    //   485: istore #10
    //   487: goto -> 1359
    //   490: iand
    //   491: bipush #15
    //   493: goto -> 1299
    //   496: dup2
    //   497: invokevirtual charAt : (I)C
    //   500: goto -> 950
    //   503: pop
    //   504: goto -> 1046
    //   507: isub
    //   508: goto -> 1151
    //   511: bipush #13
    //   513: isub
    //   514: goto -> 356
    //   517: ior
    //   518: goto -> 48
    //   521: iand
    //   522: iconst_1
    //   523: goto -> 186
    //   526: ishr
    //   527: swap
    //   528: iconst_5
    //   529: goto -> 725
    //   532: swap
    //   533: bipush #12
    //   535: ishl
    //   536: ior
    //   537: goto -> 138
    //   540: pop2
    //   541: invokevirtual toString : ()Ljava/lang/String;
    //   544: ldc ru
    //   546: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   549: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   552: astore #6
    //   554: aload_3
    //   555: iconst_3
    //   556: aaload
    //   557: checkcast java/lang/String
    //   560: new java/lang/StringBuilder
    //   563: dup
    //   564: dup2_x1
    //   565: pop2
    //   566: invokespecial <init> : (Ljava/lang/String;)V
    //   569: ldc -1743730473
    //   571: goto -> 770
    //   574: aload_0
    //   575: aload #7
    //   577: aload #5
    //   579: aload #6
    //   581: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   584: goto -> 889
    //   587: ixor
    //   588: goto -> 623
    //   591: iadd
    //   592: goto -> 606
    //   595: dup2_x2
    //   596: pop2
    //   597: dup2_x2
    //   598: dup2_x1
    //   599: pop2
    //   600: invokevirtual setCharAt : (IC)V
    //   603: goto -> 503
    //   606: ldc 264647146
    //   608: goto -> 217
    //   611: ishl
    //   612: goto -> 74
    //   615: iconst_3
    //   616: goto -> 144
    //   619: iadd
    //   620: goto -> 1208
    //   623: ldc 722216635
    //   625: goto -> 420
    //   628: swap
    //   629: bipush #12
    //   631: ishl
    //   632: ior
    //   633: goto -> 1260
    //   636: ishl
    //   637: goto -> 119
    //   640: ldc 6443381
    //   642: goto -> 946
    //   645: sipush #251
    //   648: ixor
    //   649: goto -> 265
    //   652: dup
    //   653: ifnonnull -> 889
    //   656: goto -> 1340
    //   659: iadd
    //   660: goto -> 1031
    //   663: iadd
    //   664: goto -> 755
    //   667: goto -> 983
    //   670: sipush #207
    //   673: goto -> 287
    //   676: iconst_4
    //   677: ishr
    //   678: goto -> 532
    //   681: ldc 1890988156
    //   683: goto -> 156
    //   686: ixor
    //   687: goto -> 1224
    //   690: dup
    //   691: goto -> 1287
    //   694: dup2
    //   695: invokevirtual charAt : (I)C
    //   698: goto -> 877
    //   701: ldc 333280673
    //   703: goto -> 663
    //   706: ldc -1398566274
    //   708: goto -> 13
    //   711: ldc 333280673
    //   713: goto -> 44
    //   716: ldc 1680891125
    //   718: goto -> 352
    //   721: isub
    //   722: goto -> 424
    //   725: ishl
    //   726: ior
    //   727: goto -> 736
    //   730: iand
    //   731: bipush #15
    //   733: goto -> 797
    //   736: dup
    //   737: iconst_0
    //   738: goto -> 1273
    //   741: ldc 2070569077
    //   743: goto -> 61
    //   746: iand
    //   747: goto -> 765
    //   750: ldc 2015152042
    //   752: goto -> 1309
    //   755: ldc 1909008350
    //   757: goto -> 587
    //   760: ldc 851155018
    //   762: goto -> 1279
    //   765: bipush #15
    //   767: goto -> 1101
    //   770: ldc 1264639491
    //   772: goto -> 302
    //   775: dup
    //   776: ldc 65532
    //   778: goto -> 810
    //   781: dup
    //   782: ldc_w 32768
    //   785: goto -> 730
    //   788: iadd
    //   789: goto -> 239
    //   792: ishl
    //   793: ior
    //   794: goto -> 825
    //   797: ishr
    //   798: swap
    //   799: iconst_1
    //   800: goto -> 1213
    //   803: dup2
    //   804: invokevirtual charAt : (I)C
    //   807: goto -> 3
    //   810: iand
    //   811: iconst_2
    //   812: goto -> 924
    //   815: ishl
    //   816: ior
    //   817: goto -> 511
    //   820: ldc 851155018
    //   822: goto -> 686
    //   825: bipush #74
    //   827: iadd
    //   828: goto -> 221
    //   831: goto -> 1113
    //   834: ldc 1909008350
    //   836: goto -> 1014
    //   839: iand
    //   840: goto -> 78
    //   843: pop2
    //   844: invokevirtual toString : ()Ljava/lang/String;
    //   847: iconst_0
    //   848: ldc ru
    //   850: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   853: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   856: astore #7
    //   858: iload #4
    //   860: goto -> 863
    //   863: ldc_w 1381204077
    //   866: goto -> 903
    //   869: iadd
    //   870: goto -> 297
    //   873: isub
    //   874: goto -> 820
    //   877: sipush #212
    //   880: isub
    //   881: goto -> 398
    //   884: ldc 1680891125
    //   886: goto -> 321
    //   889: dup
    //   890: getstatic ru.kwx : [Ljava/lang/invoke/MethodHandle;
    //   893: swap
    //   894: iload #10
    //   896: goto -> 701
    //   899: pop
    //   900: goto -> 803
    //   903: isub
    //   904: goto -> 207
    //   907: ldc_w -556797005
    //   910: ixor
    //   911: goto -> 1367
    //   914: astore_0
    //   915: new java/lang/invoke/MutableCallSite
    //   918: dup
    //   919: aload_0
    //   920: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   923: areturn
    //   924: ishr
    //   925: swap
    //   926: bipush #14
    //   928: goto -> 1091
    //   931: iand
    //   932: goto -> 271
    //   935: goto -> 476
    //   938: iadd
    //   939: goto -> 69
    //   942: iand
    //   943: goto -> 1113
    //   946: isub
    //   947: goto -> 760
    //   950: dup
    //   951: goto -> 965
    //   954: aload_0
    //   955: aload #7
    //   957: aload #6
    //   959: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   962: goto -> 889
    //   965: ldc 65520
    //   967: iand
    //   968: goto -> 676
    //   971: ishr
    //   972: swap
    //   973: bipush #10
    //   975: goto -> 212
    //   978: ldc 722216635
    //   980: goto -> 402
    //   983: swap
    //   984: dup
    //   985: invokevirtual length : ()I
    //   988: swap
    //   989: dup_x2
    //   990: pop
    //   991: goto -> 57
    //   994: isub
    //   995: goto -> 1319
    //   998: ishr
    //   999: swap
    //   1000: iconst_4
    //   1001: goto -> 389
    //   1004: iand
    //   1005: bipush #7
    //   1007: goto -> 325
    //   1010: isub
    //   1011: goto -> 884
    //   1014: ixor
    //   1015: goto -> 978
    //   1018: ldc_w 1635104532
    //   1021: isub
    //   1022: goto -> 907
    //   1025: sipush #209
    //   1028: goto -> 994
    //   1031: bipush #16
    //   1033: goto -> 348
    //   1036: pop
    //   1037: goto -> 496
    //   1040: iand
    //   1041: bipush #12
    //   1043: goto -> 998
    //   1046: ldc_w 1078307526
    //   1049: goto -> 1018
    //   1052: sipush #147
    //   1055: isub
    //   1056: goto -> 7
    //   1059: iand
    //   1060: goto -> 406
    //   1063: dup2
    //   1064: goto -> 1164
    //   1067: ishr
    //   1068: goto -> 1348
    //   1071: dup
    //   1072: dup2_x2
    //   1073: pop2
    //   1074: dup2_x2
    //   1075: dup2_x1
    //   1076: pop2
    //   1077: invokevirtual setCharAt : (IC)V
    //   1080: goto -> 1251
    //   1083: ixor
    //   1084: goto -> 1107
    //   1087: dup2
    //   1088: goto -> 227
    //   1091: ishl
    //   1092: ior
    //   1093: goto -> 645
    //   1096: bipush #7
    //   1098: goto -> 1187
    //   1101: ishr
    //   1102: swap
    //   1103: iconst_1
    //   1104: goto -> 611
    //   1107: ldc_w 493508282
    //   1110: goto -> 193
    //   1113: swap
    //   1114: dup
    //   1115: invokevirtual length : ()I
    //   1118: swap
    //   1119: dup_x2
    //   1120: pop
    //   1121: goto -> 1087
    //   1124: dup2_x2
    //   1125: pop2
    //   1126: dup2_x2
    //   1127: dup2_x1
    //   1128: pop2
    //   1129: invokevirtual setCharAt : (IC)V
    //   1132: goto -> 197
    //   1135: ldc_w -602471654
    //   1138: goto -> 1059
    //   1141: ldc_w 1708663100
    //   1144: goto -> 394
    //   1147: i2c
    //   1148: goto -> 256
    //   1151: aaload
    //   1152: goto -> 652
    //   1155: ishl
    //   1156: ior
    //   1157: goto -> 781
    //   1160: iconst_0
    //   1161: goto -> 53
    //   1164: if_icmpge -> 160
    //   1167: goto -> 899
    //   1170: new java/lang/UnsupportedOperationException
    //   1173: dup
    //   1174: ldc_w 'Unsupported handle type!'
    //   1177: invokespecial <init> : (Ljava/lang/String;)V
    //   1180: athrow
    //   1181: ldc_w 57344
    //   1184: goto -> 839
    //   1187: ishr
    //   1188: swap
    //   1189: bipush #9
    //   1191: goto -> 636
    //   1194: dup
    //   1195: ldc_w 32768
    //   1198: goto -> 490
    //   1201: dup
    //   1202: ldc_w 65534
    //   1205: goto -> 521
    //   1208: ldc 281470347
    //   1210: goto -> 1242
    //   1213: ishl
    //   1214: ior
    //   1215: goto -> 1052
    //   1218: ldc_w 1608699230
    //   1221: goto -> 1234
    //   1224: ldc 231870134
    //   1226: goto -> 869
    //   1229: bipush #58
    //   1231: goto -> 788
    //   1234: iadd
    //   1235: goto -> 681
    //   1238: ishl
    //   1239: goto -> 24
    //   1242: isub
    //   1243: goto -> 716
    //   1246: ldc 264647146
    //   1248: goto -> 507
    //   1251: pop
    //   1252: goto -> 741
    //   1255: ldc 1562181964
    //   1257: goto -> 152
    //   1260: dup
    //   1261: ldc_w 65472
    //   1264: goto -> 306
    //   1267: ldc_w 1526759453
    //   1270: goto -> 344
    //   1273: iand
    //   1274: bipush #16
    //   1276: goto -> 1323
    //   1279: ixor
    //   1280: goto -> 260
    //   1283: dup
    //   1284: goto -> 1124
    //   1287: ldc_w 32768
    //   1290: goto -> 746
    //   1293: ldc_w 1612685037
    //   1296: goto -> 1329
    //   1299: ishr
    //   1300: swap
    //   1301: iconst_1
    //   1302: goto -> 815
    //   1305: pop
    //   1306: goto -> 694
    //   1309: ixor
    //   1310: goto -> 133
    //   1313: ldc_w 1245653862
    //   1316: goto -> 721
    //   1319: i2c
    //   1320: goto -> 1071
    //   1323: ishr
    //   1324: swap
    //   1325: iconst_0
    //   1326: goto -> 282
    //   1329: isub
    //   1330: goto -> 750
    //   1333: dup
    //   1334: ldc_w 63488
    //   1337: goto -> 338
    //   1340: pop
    //   1341: goto -> 83
    //   1344: iand
    //   1345: goto -> 1096
    //   1348: iconst_1
    //   1349: goto -> 123
    //   1352: aload_2
    //   1353: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1356: goto -> 914
    //   1359: getstatic ru.kwx : [Ljava/lang/invoke/MethodHandle;
    //   1362: iload #10
    //   1364: goto -> 711
    //   1367: iadd
    //   1368: goto -> 66
    //   1371: dup
    //   1372: ldc 61440
    //   1374: goto -> 1040
    //   1377: isub
    //   1378: goto -> 1218
    //   1381: ldc 65408
    //   1383: goto -> 1344
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 361
    //   3: ixor
    //   4: goto -> 449
    //   7: goto -> 612
    //   10: iconst_1
    //   11: ior
    //   12: goto -> 1426
    //   15: ior
    //   16: goto -> 58
    //   19: pop
    //   20: goto -> 344
    //   23: i2c
    //   24: goto -> 98
    //   27: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   30: goto -> 532
    //   33: iand
    //   34: goto -> 299
    //   37: ior
    //   38: goto -> 23
    //   41: iadd
    //   42: goto -> 387
    //   45: dup2
    //   46: goto -> 662
    //   49: ldc 65528
    //   51: goto -> 118
    //   54: dup2
    //   55: goto -> 1290
    //   58: dup
    //   59: goto -> 482
    //   62: ishl
    //   63: ior
    //   64: goto -> 674
    //   67: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   70: goto -> 532
    //   73: ishl
    //   74: ior
    //   75: goto -> 287
    //   78: isub
    //   79: goto -> 1220
    //   82: sipush #153
    //   85: goto -> 751
    //   88: iand
    //   89: goto -> 462
    //   92: ldc_w 1873741034
    //   95: goto -> 1083
    //   98: dup
    //   99: goto -> 235
    //   102: ldc_w 785938668
    //   105: goto -> 126
    //   108: pop
    //   109: goto -> 525
    //   112: ldc_w 1107111709
    //   115: goto -> 309
    //   118: iand
    //   119: goto -> 313
    //   122: iand
    //   123: goto -> 804
    //   126: iadd
    //   127: goto -> 881
    //   130: ior
    //   131: goto -> 668
    //   134: iadd
    //   135: goto -> 727
    //   138: pop
    //   139: goto -> 1077
    //   142: ior
    //   143: goto -> 547
    //   146: ldc_w 1517199594
    //   149: goto -> 1170
    //   152: ishr
    //   153: swap
    //   154: bipush #15
    //   156: goto -> 488
    //   159: sipush #216
    //   162: goto -> 221
    //   165: dup
    //   166: dup2_x2
    //   167: pop2
    //   168: dup2_x2
    //   169: dup2_x1
    //   170: pop2
    //   171: invokevirtual setCharAt : (IC)V
    //   174: goto -> 138
    //   177: ior
    //   178: goto -> 826
    //   181: iadd
    //   182: goto -> 92
    //   185: ldc_w 2038561300
    //   188: goto -> 987
    //   191: iadd
    //   192: goto -> 351
    //   195: ior
    //   196: goto -> 1414
    //   199: ldc_w 1749558462
    //   202: goto -> 723
    //   205: ior
    //   206: goto -> 159
    //   209: ldc_w 1204100992
    //   212: goto -> 1401
    //   215: ldc_w 785938668
    //   218: goto -> 1122
    //   221: ixor
    //   222: goto -> 340
    //   225: ishl
    //   226: goto -> 976
    //   229: ishr
    //   230: swap
    //   231: iconst_4
    //   232: goto -> 1303
    //   235: dup2_x2
    //   236: pop2
    //   237: dup2_x2
    //   238: dup2_x1
    //   239: pop2
    //   240: invokevirtual setCharAt : (IC)V
    //   243: goto -> 1178
    //   246: sipush #153
    //   249: goto -> 814
    //   252: if_icmpge -> 1224
    //   255: goto -> 737
    //   258: ldc_w 1940232544
    //   261: goto -> 3
    //   264: iconst_0
    //   265: goto -> 773
    //   268: ixor
    //   269: goto -> 102
    //   272: iconst_2
    //   273: goto -> 1070
    //   276: swap
    //   277: dup
    //   278: invokevirtual length : ()I
    //   281: swap
    //   282: dup_x2
    //   283: pop
    //   284: goto -> 54
    //   287: dup
    //   288: ldc_w 64512
    //   291: goto -> 1329
    //   294: dup
    //   295: iconst_0
    //   296: goto -> 584
    //   299: iconst_1
    //   300: goto -> 766
    //   303: ldc_w 1723177252
    //   306: goto -> 571
    //   309: ixor
    //   310: goto -> 146
    //   313: iconst_3
    //   314: goto -> 1146
    //   317: ishl
    //   318: ior
    //   319: goto -> 980
    //   322: ldc_w 876048305
    //   325: goto -> 332
    //   328: dup
    //   329: goto -> 195
    //   332: iadd
    //   333: goto -> 696
    //   336: ior
    //   337: goto -> 644
    //   340: iconst_5
    //   341: goto -> 1307
    //   344: dup2
    //   345: invokevirtual charAt : (I)C
    //   348: goto -> 478
    //   351: ldc_w 629513400
    //   354: goto -> 422
    //   357: pop
    //   358: goto -> 656
    //   361: goto -> 860
    //   364: dup
    //   365: goto -> 1395
    //   368: ixor
    //   369: goto -> 962
    //   372: isub
    //   373: goto -> 322
    //   376: isub
    //   377: goto -> 473
    //   380: ldc_w 1560599136
    //   383: ishl
    //   384: goto -> 78
    //   387: goto -> 462
    //   390: bipush #78
    //   392: goto -> 741
    //   395: ldc_w 2043792046
    //   398: goto -> 430
    //   401: dup
    //   402: getstatic ru.kwx : [Ljava/lang/invoke/MethodHandle;
    //   405: swap
    //   406: iload #10
    //   408: goto -> 627
    //   411: ishl
    //   412: goto -> 130
    //   415: ishr
    //   416: swap
    //   417: bipush #6
    //   419: goto -> 62
    //   422: ixor
    //   423: goto -> 303
    //   426: dup
    //   427: goto -> 1091
    //   430: iadd
    //   431: goto -> 1317
    //   434: i2c
    //   435: goto -> 1058
    //   438: sipush #164
    //   441: isub
    //   442: goto -> 294
    //   445: isub
    //   446: goto -> 854
    //   449: ldc_w 1749900799
    //   452: goto -> 191
    //   455: sipush #150
    //   458: ixor
    //   459: goto -> 1101
    //   462: swap
    //   463: dup
    //   464: invokevirtual length : ()I
    //   467: swap
    //   468: dup_x2
    //   469: pop
    //   470: goto -> 784
    //   473: bipush #62
    //   475: goto -> 840
    //   478: dup
    //   479: goto -> 710
    //   482: ldc_w 64512
    //   485: goto -> 1160
    //   488: ishl
    //   489: ior
    //   490: goto -> 920
    //   493: aload_3
    //   494: iconst_0
    //   495: aaload
    //   496: checkcast java/lang/Integer
    //   499: invokevirtual intValue : ()I
    //   502: istore #4
    //   504: aload_3
    //   505: iconst_1
    //   506: aaload
    //   507: checkcast java/lang/String
    //   510: new java/lang/StringBuilder
    //   513: dup
    //   514: dup2_x1
    //   515: pop2
    //   516: invokespecial <init> : (Ljava/lang/String;)V
    //   519: ldc_w -166372067
    //   522: goto -> 1132
    //   525: dup2
    //   526: invokevirtual charAt : (I)C
    //   529: goto -> 1266
    //   532: iload #11
    //   534: ifeq -> 401
    //   537: goto -> 1182
    //   540: dup2
    //   541: invokevirtual charAt : (I)C
    //   544: goto -> 997
    //   547: sipush #189
    //   550: goto -> 368
    //   553: ldc 65532
    //   555: goto -> 1112
    //   558: iand
    //   559: iconst_1
    //   560: goto -> 152
    //   563: getstatic ru.kwx : [Ljava/lang/invoke/MethodHandle;
    //   566: iload #10
    //   568: goto -> 209
    //   571: ixor
    //   572: goto -> 1311
    //   575: dup
    //   576: ixor
    //   577: goto -> 10
    //   580: ixor
    //   581: goto -> 112
    //   584: iand
    //   585: bipush #16
    //   587: goto -> 991
    //   590: ishl
    //   591: goto -> 142
    //   594: iand
    //   595: goto -> 1096
    //   598: isub
    //   599: goto -> 818
    //   602: ixor
    //   603: goto -> 276
    //   606: ldc_w 876048305
    //   609: goto -> 1433
    //   612: swap
    //   613: dup
    //   614: invokevirtual length : ()I
    //   617: swap
    //   618: dup_x2
    //   619: pop
    //   620: goto -> 45
    //   623: iadd
    //   624: goto -> 1038
    //   627: ldc_w 1204100992
    //   630: goto -> 181
    //   633: ior
    //   634: goto -> 1174
    //   637: aload_2
    //   638: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   641: goto -> 680
    //   644: ldc_w 33947650
    //   647: goto -> 762
    //   650: ldc_w -989780912
    //   653: goto -> 1410
    //   656: ldc_w 1319953121
    //   659: goto -> 575
    //   662: if_icmpge -> 887
    //   665: goto -> 108
    //   668: sipush #211
    //   671: goto -> 623
    //   674: bipush #109
    //   676: iadd
    //   677: goto -> 1017
    //   680: astore_0
    //   681: new java/lang/invoke/MutableCallSite
    //   684: dup
    //   685: aload_0
    //   686: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   689: areturn
    //   690: nop
    //   691: nop
    //   692: nop
    //   693: nop
    //   694: nop
    //   695: athrow
    //   696: ldc_w 2104389883
    //   699: goto -> 943
    //   702: iadd
    //   703: goto -> 937
    //   706: ishl
    //   707: goto -> 205
    //   710: ldc_w 65504
    //   713: iand
    //   714: goto -> 809
    //   717: iand
    //   718: bipush #10
    //   720: goto -> 1273
    //   723: isub
    //   724: goto -> 606
    //   727: ldc_w 635195132
    //   730: goto -> 1054
    //   733: iadd
    //   734: goto -> 7
    //   737: pop
    //   738: goto -> 540
    //   741: ixor
    //   742: goto -> 426
    //   745: ldc_w 65534
    //   748: goto -> 33
    //   751: isub
    //   752: goto -> 953
    //   755: swap
    //   756: bipush #11
    //   758: ishl
    //   759: goto -> 15
    //   762: iand
    //   763: goto -> 612
    //   766: ishr
    //   767: swap
    //   768: bipush #15
    //   770: goto -> 590
    //   773: ishr
    //   774: swap
    //   775: bipush #16
    //   777: goto -> 706
    //   780: isub
    //   781: goto -> 1126
    //   784: dup2
    //   785: goto -> 252
    //   788: bipush #76
    //   790: goto -> 376
    //   793: ldc_w 1172892154
    //   796: goto -> 780
    //   799: swap
    //   800: aastore
    //   801: goto -> 637
    //   804: bipush #12
    //   806: goto -> 229
    //   809: iconst_5
    //   810: ishr
    //   811: goto -> 755
    //   814: ixor
    //   815: goto -> 788
    //   818: iconst_0
    //   819: goto -> 336
    //   822: ishl
    //   823: goto -> 966
    //   826: ldc_w 566234128
    //   829: goto -> 88
    //   832: dup
    //   833: goto -> 49
    //   836: aaload
    //   837: goto -> 1010
    //   840: ixor
    //   841: goto -> 1380
    //   844: isub
    //   845: goto -> 199
    //   848: ldc_w 1584047283
    //   851: goto -> 1108
    //   854: ldc_w 1943457504
    //   857: goto -> 602
    //   860: iconst_0
    //   861: istore #11
    //   863: aload_3
    //   864: iconst_4
    //   865: aaload
    //   866: checkcast java/lang/Integer
    //   869: invokevirtual intValue : ()I
    //   872: istore #10
    //   874: goto -> 563
    //   877: ixor
    //   878: goto -> 1339
    //   881: ldc_w 2043792046
    //   884: goto -> 1138
    //   887: pop2
    //   888: invokevirtual toString : ()Ljava/lang/String;
    //   891: astore #5
    //   893: aload_3
    //   894: iconst_2
    //   895: aaload
    //   896: checkcast java/lang/String
    //   899: new java/lang/StringBuilder
    //   902: dup
    //   903: dup2_x1
    //   904: pop2
    //   905: invokespecial <init> : (Ljava/lang/String;)V
    //   908: ldc_w -790782401
    //   911: goto -> 914
    //   914: ldc_w -188986794
    //   917: goto -> 380
    //   920: bipush #21
    //   922: iadd
    //   923: goto -> 434
    //   926: new java/lang/UnsupportedOperationException
    //   929: dup
    //   930: ldc_w 'Unsupported handle type!'
    //   933: invokespecial <init> : (Ljava/lang/String;)V
    //   936: athrow
    //   937: ldc_w 2038561300
    //   940: goto -> 268
    //   943: iadd
    //   944: goto -> 836
    //   947: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   950: goto -> 532
    //   953: bipush #22
    //   955: goto -> 1034
    //   958: pop
    //   959: goto -> 1384
    //   962: dup
    //   963: goto -> 1116
    //   966: ior
    //   967: goto -> 82
    //   970: ldc_w -256430655
    //   973: goto -> 445
    //   976: ior
    //   977: goto -> 364
    //   980: dup
    //   981: ldc_w 65534
    //   984: goto -> 558
    //   987: ixor
    //   988: goto -> 215
    //   991: ishr
    //   992: swap
    //   993: iconst_0
    //   994: goto -> 73
    //   997: sipush #214
    //   1000: isub
    //   1001: goto -> 438
    //   1004: ldc_w 2104389883
    //   1007: goto -> 1142
    //   1010: dup
    //   1011: ifnonnull -> 532
    //   1014: goto -> 958
    //   1017: bipush #7
    //   1019: iadd
    //   1020: goto -> 455
    //   1023: ishr
    //   1024: swap
    //   1025: bipush #6
    //   1027: goto -> 822
    //   1030: iadd
    //   1031: goto -> 832
    //   1034: ixor
    //   1035: goto -> 246
    //   1038: i2c
    //   1039: goto -> 165
    //   1042: ldc_w 1195602363
    //   1045: goto -> 134
    //   1048: ldc_w -214613893
    //   1051: goto -> 650
    //   1054: isub
    //   1055: goto -> 258
    //   1058: dup
    //   1059: dup2_x2
    //   1060: pop2
    //   1061: dup2_x2
    //   1062: dup2_x1
    //   1063: pop2
    //   1064: invokevirtual setCharAt : (IC)V
    //   1067: goto -> 357
    //   1070: ishr
    //   1071: swap
    //   1072: bipush #14
    //   1074: goto -> 411
    //   1077: ldc_w 1399114131
    //   1080: goto -> 328
    //   1083: isub
    //   1084: goto -> 848
    //   1087: ishl
    //   1088: goto -> 37
    //   1091: ldc 61440
    //   1093: goto -> 122
    //   1096: bipush #10
    //   1098: goto -> 1296
    //   1101: dup
    //   1102: ldc_w 64512
    //   1105: goto -> 717
    //   1108: iadd
    //   1109: goto -> 185
    //   1112: iand
    //   1113: goto -> 272
    //   1116: ldc_w 64512
    //   1119: goto -> 594
    //   1122: iadd
    //   1123: goto -> 395
    //   1126: ldc_w 1749558462
    //   1129: goto -> 372
    //   1132: ldc_w 140750389
    //   1135: goto -> 598
    //   1138: iadd
    //   1139: goto -> 793
    //   1142: iadd
    //   1143: goto -> 799
    //   1146: ishr
    //   1147: swap
    //   1148: bipush #13
    //   1150: goto -> 225
    //   1153: iand
    //   1154: goto -> 264
    //   1157: goto -> 276
    //   1160: iand
    //   1161: goto -> 1405
    //   1164: ldc_w 1873741034
    //   1167: goto -> 1387
    //   1170: iadd
    //   1171: goto -> 1042
    //   1174: dup
    //   1175: goto -> 553
    //   1178: pop
    //   1179: goto -> 1048
    //   1182: goto -> 637
    //   1185: pop2
    //   1186: invokevirtual toString : ()Ljava/lang/String;
    //   1189: ldc ru
    //   1191: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1194: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1197: invokevirtual returnType : ()Ljava/lang/Class;
    //   1200: astore #7
    //   1202: aload_0
    //   1203: aload #6
    //   1205: aload #5
    //   1207: aload #7
    //   1209: iload #4
    //   1211: goto -> 1214
    //   1214: ldc_w 1074600556
    //   1217: goto -> 580
    //   1220: iconst_0
    //   1221: goto -> 177
    //   1224: pop2
    //   1225: invokevirtual toString : ()Ljava/lang/String;
    //   1228: iconst_0
    //   1229: ldc ru
    //   1231: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1234: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1237: astore #6
    //   1239: aload_3
    //   1240: iconst_3
    //   1241: aaload
    //   1242: checkcast java/lang/String
    //   1245: new java/lang/StringBuilder
    //   1248: dup
    //   1249: dup2_x1
    //   1250: pop2
    //   1251: invokespecial <init> : (Ljava/lang/String;)V
    //   1254: ldc_w 1687026849
    //   1257: goto -> 970
    //   1260: ldc_w 1697673841
    //   1263: goto -> 1335
    //   1266: sipush #155
    //   1269: isub
    //   1270: goto -> 1280
    //   1273: ishr
    //   1274: swap
    //   1275: bipush #6
    //   1277: goto -> 317
    //   1280: sipush #132
    //   1283: goto -> 1030
    //   1286: ixor
    //   1287: goto -> 733
    //   1290: if_icmpge -> 1185
    //   1293: goto -> 19
    //   1296: ishr
    //   1297: swap
    //   1298: bipush #6
    //   1300: goto -> 1087
    //   1303: ishl
    //   1304: goto -> 633
    //   1307: ixor
    //   1308: goto -> 390
    //   1311: ldc_w 1264100514
    //   1314: goto -> 877
    //   1317: ldc_w 1172892154
    //   1320: goto -> 844
    //   1323: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1326: goto -> 532
    //   1329: iand
    //   1330: bipush #10
    //   1332: goto -> 415
    //   1335: ixor
    //   1336: goto -> 1391
    //   1339: lookupswitch default -> 926, 366956175 -> 947, 616232319 -> 1323, 1199794987 -> 27, 1722719625 -> 67
    //   1380: dup
    //   1381: goto -> 745
    //   1384: goto -> 493
    //   1387: isub
    //   1388: goto -> 1420
    //   1391: iadd
    //   1392: goto -> 1157
    //   1395: ldc_w 65535
    //   1398: goto -> 1153
    //   1401: iadd
    //   1402: goto -> 1164
    //   1405: bipush #10
    //   1407: goto -> 1023
    //   1410: imul
    //   1411: goto -> 1260
    //   1414: ldc_w 1399114130
    //   1417: goto -> 1286
    //   1420: ldc_w 1584047283
    //   1423: goto -> 702
    //   1426: ldc_w 1569150685
    //   1429: iand
    //   1430: goto -> 41
    //   1433: iadd
    //   1434: goto -> 1004
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ru.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */