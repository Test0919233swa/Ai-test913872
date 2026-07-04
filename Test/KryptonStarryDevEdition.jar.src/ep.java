import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum ep {
  sg, cp;
  
  public static final MethodHandle[] nei;
  
  static {
    // Byte code:
    //   0: ldc 1144585840
    //   2: ldc 1989742390
    //   4: ishl
    //   5: ldc -1677721585
    //   7: ixor
    //   8: anewarray java/lang/invoke/MethodHandle
    //   11: putstatic ep.nei : [Ljava/lang/invoke/MethodHandle;
    //   14: goto -> 169
    //   17: pop2
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   23: iconst_1
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   29: checkcast ep
    //   32: putstatic ep.cp : Lep;
    //   35: <illegal opcode> JNT : ()[Lep;
    //   40: checkcast [Lep;
    //   43: putstatic ep.jp : [Lep;
    //   46: return
    //   47: swap
    //   48: ldc 468369198
    //   50: ldc -2137986572
    //   52: ldc -1092961074
    //   54: imul
    //   55: imul
    //   56: bipush #6
    //   58: ior
    //   59: ldc -2080325586
    //   61: iand
    //   62: dup2
    //   63: if_icmpge -> 17
    //   66: pop
    //   67: dup2
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   73: sipush #128
    //   76: ixor
    //   77: sipush #248
    //   80: iadd
    //   81: bipush #29
    //   83: ixor
    //   84: dup
    //   85: ldc 65024
    //   87: iand
    //   88: bipush #9
    //   90: ishr
    //   91: swap
    //   92: bipush #7
    //   94: ishl
    //   95: ior
    //   96: sipush #208
    //   99: iadd
    //   100: i2c
    //   101: dup
    //   102: dup2_x2
    //   103: pop2
    //   104: dup2_x2
    //   105: dup2_x1
    //   106: pop2
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   112: pop
    //   113: ldc -435861993
    //   115: ldc -1300911043
    //   117: imul
    //   118: iconst_1
    //   119: ior
    //   120: ldc -1792943995
    //   122: iand
    //   123: iadd
    //   124: swap
    //   125: goto -> 47
    //   128: pop2
    //   129: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   134: iconst_0
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   140: checkcast ep
    //   143: putstatic ep.sg : Lep;
    //   146: ldc 905068298
    //   148: ldc 1239923094
    //   150: iand
    //   151: iconst_0
    //   152: ior
    //   153: ldc 403211480
    //   155: iand
    //   156: ldc '﹫ﱫṪj﹫j'
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   163: checkcast java/lang/StringBuilder
    //   166: goto -> 47
    //   169: goto -> 172
    //   172: ldc -98772766
    //   174: ldc 861633379
    //   176: ishl
    //   177: ldc -790182128
    //   179: ixor
    //   180: ldc 'ŝŚųŝťů'
    //   182: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   187: checkcast java/lang/StringBuilder
    //   190: goto -> 193
    //   193: swap
    //   194: ldc -1120303687
    //   196: ldc -351560415
    //   198: ior
    //   199: ldc -12870209
    //   201: ixor
    //   202: dup2
    //   203: if_icmpge -> 128
    //   206: pop
    //   207: dup2
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   213: bipush #100
    //   215: iadd
    //   216: sipush #180
    //   219: isub
    //   220: sipush #229
    //   223: isub
    //   224: bipush #105
    //   226: ixor
    //   227: dup
    //   228: iconst_0
    //   229: iand
    //   230: bipush #16
    //   232: ishr
    //   233: swap
    //   234: iconst_0
    //   235: ishl
    //   236: ior
    //   237: i2c
    //   238: dup
    //   239: dup2_x2
    //   240: pop2
    //   241: dup2_x2
    //   242: dup2_x1
    //   243: pop2
    //   244: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   249: pop
    //   250: ldc -1840332773
    //   252: ldc -1300867632
    //   254: isub
    //   255: iconst_0
    //   256: ior
    //   257: ldc 393349
    //   259: iand
    //   260: iadd
    //   261: swap
    //   262: goto -> 193
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1112
    //   3: astore_0
    //   4: new java/lang/invoke/MutableCallSite
    //   7: dup
    //   8: aload_0
    //   9: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   12: areturn
    //   13: iand
    //   14: goto -> 108
    //   17: sipush #141
    //   20: goto -> 368
    //   23: ldc -1443376119
    //   25: goto -> 220
    //   28: iand
    //   29: goto -> 1155
    //   32: ldc 1174185859
    //   34: goto -> 146
    //   37: if_icmpge -> 530
    //   40: goto -> 119
    //   43: isub
    //   44: goto -> 302
    //   47: ixor
    //   48: goto -> 447
    //   51: bipush #15
    //   53: iadd
    //   54: goto -> 1235
    //   57: ishr
    //   58: swap
    //   59: bipush #14
    //   61: goto -> 930
    //   64: ldc 65520
    //   66: goto -> 1172
    //   69: pop
    //   70: goto -> 327
    //   73: sipush #188
    //   76: goto -> 163
    //   79: iadd
    //   80: goto -> 821
    //   83: ldc 880537148
    //   85: goto -> 1193
    //   88: dup
    //   89: dup2_x2
    //   90: pop2
    //   91: dup2_x2
    //   92: dup2_x1
    //   93: pop2
    //   94: invokevirtual setCharAt : (IC)V
    //   97: goto -> 949
    //   100: ixor
    //   101: goto -> 434
    //   104: iconst_0
    //   105: goto -> 1181
    //   108: swap
    //   109: dup
    //   110: invokevirtual length : ()I
    //   113: swap
    //   114: dup_x2
    //   115: pop
    //   116: goto -> 859
    //   119: pop
    //   120: goto -> 1207
    //   123: sipush #238
    //   126: iadd
    //   127: goto -> 1095
    //   130: ior
    //   131: goto -> 255
    //   134: ishr
    //   135: goto -> 875
    //   138: iand
    //   139: goto -> 167
    //   142: ixor
    //   143: goto -> 636
    //   146: iadd
    //   147: goto -> 83
    //   150: aaload
    //   151: goto -> 770
    //   154: ixor
    //   155: goto -> 339
    //   158: ldc 2133981143
    //   160: goto -> 443
    //   163: isub
    //   164: goto -> 1185
    //   167: iconst_3
    //   168: goto -> 748
    //   171: ior
    //   172: goto -> 743
    //   175: ldc 733222712
    //   177: goto -> 734
    //   180: sipush #167
    //   183: goto -> 285
    //   186: sipush #146
    //   189: ixor
    //   190: goto -> 1241
    //   193: sipush #232
    //   196: goto -> 967
    //   199: iadd
    //   200: goto -> 1256
    //   203: dup
    //   204: dup2_x2
    //   205: pop2
    //   206: dup2_x2
    //   207: dup2_x1
    //   208: pop2
    //   209: invokevirtual setCharAt : (IC)V
    //   212: goto -> 224
    //   215: ldc -697808052
    //   217: goto -> 1145
    //   220: dup
    //   221: goto -> 100
    //   224: pop
    //   225: goto -> 215
    //   228: ixor
    //   229: goto -> 73
    //   232: iand
    //   233: bipush #14
    //   235: goto -> 1085
    //   238: ixor
    //   239: goto -> 935
    //   242: iand
    //   243: goto -> 104
    //   246: ior
    //   247: goto -> 631
    //   250: bipush #56
    //   252: goto -> 867
    //   255: ldc 134747473
    //   257: goto -> 13
    //   260: i2c
    //   261: goto -> 996
    //   264: ixor
    //   265: goto -> 701
    //   268: ldc 16951410
    //   270: goto -> 28
    //   273: dup2
    //   274: invokevirtual charAt : (I)C
    //   277: goto -> 1102
    //   280: iand
    //   281: iconst_2
    //   282: goto -> 57
    //   285: iadd
    //   286: goto -> 849
    //   289: sipush #142
    //   292: goto -> 1247
    //   295: dup2
    //   296: goto -> 1126
    //   299: goto -> 884
    //   302: ldc 655432337
    //   304: goto -> 957
    //   307: ldc 1979914408
    //   309: goto -> 1091
    //   312: isub
    //   313: goto -> 879
    //   316: ldc 1383543661
    //   318: goto -> 456
    //   321: iand
    //   322: bipush #14
    //   324: goto -> 393
    //   327: dup2
    //   328: invokevirtual charAt : (I)C
    //   331: goto -> 419
    //   334: ldc 340739112
    //   336: goto -> 1218
    //   339: ldc 1383543661
    //   341: goto -> 945
    //   344: dup
    //   345: goto -> 64
    //   348: pop2
    //   349: invokevirtual toString : ()Ljava/lang/String;
    //   352: iconst_0
    //   353: ldc ep
    //   355: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   358: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   361: astore #7
    //   363: iload #4
    //   365: goto -> 158
    //   368: isub
    //   369: goto -> 250
    //   372: ldc -75929286
    //   374: goto -> 674
    //   377: dup
    //   378: getstatic ep.nei : [Ljava/lang/invoke/MethodHandle;
    //   381: swap
    //   382: iload #10
    //   384: goto -> 32
    //   387: sipush #175
    //   390: goto -> 228
    //   393: ishr
    //   394: swap
    //   395: iconst_2
    //   396: goto -> 1115
    //   399: ldc 1174185859
    //   401: goto -> 199
    //   404: sipush #240
    //   407: goto -> 971
    //   410: pop
    //   411: goto -> 1197
    //   414: ldc 1517514491
    //   416: goto -> 495
    //   419: sipush #147
    //   422: iadd
    //   423: goto -> 729
    //   426: getstatic ep.nei : [Ljava/lang/invoke/MethodHandle;
    //   429: iload #10
    //   431: goto -> 399
    //   434: iconst_1
    //   435: goto -> 142
    //   438: ldc 2016242150
    //   440: goto -> 1141
    //   443: isub
    //   444: goto -> 307
    //   447: ldc 2016242150
    //   449: goto -> 800
    //   452: dup_x1
    //   453: goto -> 264
    //   456: iadd
    //   457: goto -> 1072
    //   460: aload_3
    //   461: iconst_0
    //   462: aaload
    //   463: checkcast java/lang/Integer
    //   466: invokevirtual intValue : ()I
    //   469: istore #4
    //   471: aload_3
    //   472: iconst_1
    //   473: aaload
    //   474: checkcast java/lang/String
    //   477: new java/lang/StringBuilder
    //   480: dup
    //   481: dup2_x1
    //   482: pop2
    //   483: invokespecial <init> : (Ljava/lang/String;)V
    //   486: ldc -1587322799
    //   488: goto -> 986
    //   491: pop
    //   492: goto -> 273
    //   495: ixor
    //   496: goto -> 1251
    //   499: ldc 1292493247
    //   501: goto -> 47
    //   504: ldc -1301392109
    //   506: ixor
    //   507: goto -> 79
    //   510: iand
    //   511: goto -> 884
    //   514: sipush #131
    //   517: ixor
    //   518: goto -> 51
    //   521: iconst_4
    //   522: goto -> 1228
    //   525: ldc 1685498957
    //   527: goto -> 705
    //   530: pop2
    //   531: invokevirtual toString : ()Ljava/lang/String;
    //   534: astore #5
    //   536: aload_3
    //   537: iconst_2
    //   538: aaload
    //   539: checkcast java/lang/String
    //   542: new java/lang/StringBuilder
    //   545: dup
    //   546: dup2_x1
    //   547: pop2
    //   548: invokespecial <init> : (Ljava/lang/String;)V
    //   551: ldc 1525233611
    //   553: goto -> 372
    //   556: isub
    //   557: goto -> 692
    //   560: ishr
    //   561: swap
    //   562: bipush #14
    //   564: goto -> 759
    //   567: sipush #171
    //   570: iadd
    //   571: goto -> 260
    //   574: ishl
    //   575: ior
    //   576: goto -> 514
    //   579: pop2
    //   580: invokevirtual toString : ()Ljava/lang/String;
    //   583: ldc ep
    //   585: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   588: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   591: astore #6
    //   593: aload_3
    //   594: iconst_3
    //   595: aaload
    //   596: checkcast java/lang/String
    //   599: new java/lang/StringBuilder
    //   602: dup
    //   603: dup2_x1
    //   604: pop2
    //   605: invokespecial <init> : (Ljava/lang/String;)V
    //   608: ldc 1920877904
    //   610: goto -> 1120
    //   613: ixor
    //   614: goto -> 1137
    //   617: ixor
    //   618: goto -> 438
    //   621: dup
    //   622: ldc 65532
    //   624: goto -> 901
    //   627: dup2
    //   628: goto -> 719
    //   631: ldc 604424196
    //   633: goto -> 510
    //   636: iadd
    //   637: goto -> 777
    //   640: aload_0
    //   641: aload #7
    //   643: aload #5
    //   645: aload #6
    //   647: ldc ep
    //   649: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   652: goto -> 377
    //   655: bipush #106
    //   657: goto -> 1077
    //   660: ldc 1685498957
    //   662: goto -> 871
    //   665: ior
    //   666: iand
    //   667: goto -> 504
    //   670: isub
    //   671: goto -> 1261
    //   674: dup
    //   675: ishl
    //   676: goto -> 134
    //   679: aload_0
    //   680: aload #7
    //   682: aload #5
    //   684: aload #6
    //   686: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   689: goto -> 377
    //   692: ldc 1292493247
    //   694: goto -> 617
    //   697: ixor
    //   698: goto -> 175
    //   701: iadd
    //   702: goto -> 906
    //   705: isub
    //   706: goto -> 1166
    //   709: ixor
    //   710: goto -> 961
    //   713: sipush #184
    //   716: goto -> 941
    //   719: if_icmpge -> 579
    //   722: goto -> 69
    //   725: isub
    //   726: goto -> 1222
    //   729: bipush #106
    //   731: goto -> 790
    //   734: isub
    //   735: goto -> 895
    //   738: ldc 18912927
    //   740: goto -> 709
    //   743: bipush #60
    //   745: goto -> 312
    //   748: ishr
    //   749: swap
    //   750: bipush #13
    //   752: goto -> 824
    //   755: iadd
    //   756: goto -> 334
    //   759: ishl
    //   760: ior
    //   761: goto -> 764
    //   764: dup
    //   765: ldc 49152
    //   767: goto -> 232
    //   770: dup
    //   771: ifnonnull -> 377
    //   774: goto -> 855
    //   777: goto -> 1155
    //   780: ishl
    //   781: goto -> 171
    //   784: ldc_w 2044218497
    //   787: goto -> 670
    //   790: iadd
    //   791: goto -> 404
    //   794: ldc_w 1430055963
    //   797: goto -> 154
    //   800: ixor
    //   801: goto -> 525
    //   804: aload_0
    //   805: aload #7
    //   807: aload #5
    //   809: aload #6
    //   811: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   814: goto -> 377
    //   817: isub
    //   818: goto -> 738
    //   821: goto -> 108
    //   824: ishl
    //   825: goto -> 1203
    //   828: aload_2
    //   829: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   832: goto -> 3
    //   835: ldc_w 1632125044
    //   838: goto -> 755
    //   841: ldc_w -367999813
    //   844: dup2
    //   845: ior
    //   846: goto -> 665
    //   849: sipush #154
    //   852: goto -> 953
    //   855: pop
    //   856: goto -> 460
    //   859: dup2
    //   860: goto -> 37
    //   863: iadd
    //   864: goto -> 299
    //   867: isub
    //   868: goto -> 1064
    //   871: isub
    //   872: goto -> 794
    //   875: iconst_0
    //   876: goto -> 246
    //   879: bipush #45
    //   881: goto -> 238
    //   884: swap
    //   885: dup
    //   886: invokevirtual length : ()I
    //   889: swap
    //   890: dup_x2
    //   891: pop
    //   892: goto -> 627
    //   895: ldc_w 1303236752
    //   898: goto -> 1068
    //   901: iand
    //   902: iconst_2
    //   903: goto -> 560
    //   906: ldc_w -426740593
    //   909: goto -> 1214
    //   912: ixor
    //   913: goto -> 316
    //   916: aload_3
    //   917: iconst_4
    //   918: aaload
    //   919: checkcast java/lang/Integer
    //   922: invokevirtual intValue : ()I
    //   925: istore #10
    //   927: goto -> 426
    //   930: ishl
    //   931: ior
    //   932: goto -> 123
    //   935: sipush #173
    //   938: goto -> 1151
    //   941: isub
    //   942: goto -> 193
    //   945: iadd
    //   946: goto -> 150
    //   949: pop
    //   950: goto -> 23
    //   953: isub
    //   954: goto -> 387
    //   957: isub
    //   958: goto -> 1014
    //   961: ldc_w 41980085
    //   964: goto -> 1108
    //   967: iadd
    //   968: goto -> 344
    //   971: isub
    //   972: goto -> 17
    //   975: new java/lang/UnsupportedOperationException
    //   978: dup
    //   979: ldc_w 'Unsupported handle type!'
    //   982: invokespecial <init> : (Ljava/lang/String;)V
    //   985: athrow
    //   986: ldc_w 1448379005
    //   989: goto -> 613
    //   992: iadd
    //   993: goto -> 655
    //   996: dup
    //   997: dup2_x2
    //   998: pop2
    //   999: dup2_x2
    //   1000: dup2_x1
    //   1001: pop2
    //   1002: invokevirtual setCharAt : (IC)V
    //   1005: goto -> 410
    //   1008: ldc_w 65528
    //   1011: goto -> 138
    //   1014: lookupswitch default -> 975, 3751685 -> 679, 185199580 -> 804, 347615071 -> 679, 757475807 -> 1267, 1377320785 -> 640
    //   1064: dup
    //   1065: goto -> 1008
    //   1068: isub
    //   1069: goto -> 499
    //   1072: swap
    //   1073: aastore
    //   1074: goto -> 828
    //   1077: ixor
    //   1078: goto -> 713
    //   1081: isub
    //   1082: goto -> 414
    //   1085: ishr
    //   1086: swap
    //   1087: iconst_2
    //   1088: goto -> 574
    //   1091: ixor
    //   1092: goto -> 784
    //   1095: sipush #155
    //   1098: ixor
    //   1099: goto -> 567
    //   1102: bipush #51
    //   1104: isub
    //   1105: goto -> 289
    //   1108: isub
    //   1109: goto -> 835
    //   1112: goto -> 916
    //   1115: ishl
    //   1116: ior
    //   1117: goto -> 621
    //   1120: ldc_w -103747029
    //   1123: goto -> 242
    //   1126: if_icmpge -> 348
    //   1129: goto -> 491
    //   1132: ldc 1517514491
    //   1134: goto -> 697
    //   1137: iconst_0
    //   1138: goto -> 130
    //   1141: ixor
    //   1142: goto -> 660
    //   1145: ldc_w 175920801
    //   1148: goto -> 452
    //   1151: isub
    //   1152: goto -> 1189
    //   1155: swap
    //   1156: dup
    //   1157: invokevirtual length : ()I
    //   1160: swap
    //   1161: dup_x2
    //   1162: pop
    //   1163: goto -> 295
    //   1166: ldc_w 1430055963
    //   1169: goto -> 912
    //   1172: iand
    //   1173: goto -> 521
    //   1176: bipush #111
    //   1178: goto -> 992
    //   1181: ior
    //   1182: goto -> 268
    //   1185: i2c
    //   1186: goto -> 203
    //   1189: i2c
    //   1190: goto -> 88
    //   1193: isub
    //   1194: goto -> 1132
    //   1197: ldc_w -1301392110
    //   1200: goto -> 841
    //   1203: ior
    //   1204: goto -> 180
    //   1207: dup2
    //   1208: invokevirtual charAt : (I)C
    //   1211: goto -> 186
    //   1214: ixor
    //   1215: goto -> 863
    //   1218: isub
    //   1219: goto -> 1278
    //   1222: ldc_w 1303236752
    //   1225: goto -> 556
    //   1228: ishr
    //   1229: swap
    //   1230: bipush #12
    //   1232: goto -> 780
    //   1235: dup
    //   1236: ldc 65532
    //   1238: goto -> 280
    //   1241: dup
    //   1242: ldc 49152
    //   1244: goto -> 321
    //   1247: iadd
    //   1248: goto -> 1176
    //   1251: ldc 733222712
    //   1253: goto -> 725
    //   1256: ldc 880537148
    //   1258: goto -> 1081
    //   1261: ldc_w 912417930
    //   1264: goto -> 817
    //   1267: aload_0
    //   1268: aload #7
    //   1270: aload #6
    //   1272: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1275: goto -> 377
    //   1278: ldc_w 1843178737
    //   1281: goto -> 43
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 816
    //   3: bipush #43
    //   5: ixor
    //   6: goto -> 1064
    //   9: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   12: goto -> 659
    //   15: dup2
    //   16: invokevirtual charAt : (I)C
    //   19: goto -> 590
    //   22: isub
    //   23: goto -> 1162
    //   26: swap
    //   27: dup
    //   28: invokevirtual length : ()I
    //   31: swap
    //   32: dup_x2
    //   33: pop
    //   34: goto -> 188
    //   37: iadd
    //   38: goto -> 1192
    //   41: pop
    //   42: goto -> 292
    //   45: iconst_1
    //   46: goto -> 118
    //   49: sipush #212
    //   52: goto -> 1031
    //   55: ldc_w 899060843
    //   58: goto -> 907
    //   61: ldc_w 1593984778
    //   64: goto -> 1107
    //   67: ior
    //   68: goto -> 1094
    //   71: lookupswitch default -> 1147, 813559853 -> 163, 1079679958 -> 9, 1665912790 -> 1284, 1739656891 -> 122
    //   112: iand
    //   113: bipush #10
    //   115: goto -> 1100
    //   118: ior
    //   119: goto -> 518
    //   122: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   125: goto -> 659
    //   128: ldc_w 747259311
    //   131: goto -> 963
    //   134: isub
    //   135: goto -> 71
    //   138: iand
    //   139: goto -> 999
    //   142: ishl
    //   143: ior
    //   144: goto -> 763
    //   147: ldc_w 349168256
    //   150: goto -> 944
    //   153: ldc_w 1804734073
    //   156: goto -> 1395
    //   159: isub
    //   160: goto -> 586
    //   163: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   166: goto -> 659
    //   169: ishl
    //   170: ior
    //   171: goto -> 1344
    //   174: dup
    //   175: goto -> 691
    //   178: ldc_w 311443504
    //   181: goto -> 1184
    //   184: i2c
    //   185: goto -> 1387
    //   188: dup2
    //   189: goto -> 282
    //   192: iadd
    //   193: goto -> 45
    //   196: iadd
    //   197: goto -> 751
    //   200: ldc_w 179577634
    //   203: goto -> 1075
    //   206: astore_0
    //   207: new java/lang/invoke/MutableCallSite
    //   210: dup
    //   211: aload_0
    //   212: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   215: areturn
    //   216: goto -> 556
    //   219: ixor
    //   220: goto -> 49
    //   223: ior
    //   224: goto -> 356
    //   227: dup2
    //   228: goto -> 631
    //   231: ishl
    //   232: goto -> 434
    //   235: dup
    //   236: ldc_w 65504
    //   239: goto -> 1041
    //   242: pop
    //   243: goto -> 537
    //   246: iadd
    //   247: goto -> 546
    //   250: ldc_w -1181415728
    //   253: ishr
    //   254: goto -> 738
    //   257: bipush #77
    //   259: ixor
    //   260: goto -> 1009
    //   263: ldc_w 702624465
    //   266: goto -> 1280
    //   269: sipush #192
    //   272: isub
    //   273: goto -> 757
    //   276: ishr
    //   277: swap
    //   278: iconst_5
    //   279: goto -> 819
    //   282: if_icmpge -> 1208
    //   285: goto -> 995
    //   288: isub
    //   289: goto -> 1198
    //   292: ldc_w 306799199
    //   295: goto -> 250
    //   298: ishr
    //   299: swap
    //   300: iconst_3
    //   301: goto -> 1019
    //   304: sipush #221
    //   307: goto -> 159
    //   310: ldc_w 526996850
    //   313: goto -> 770
    //   316: iconst_2
    //   317: goto -> 684
    //   320: ishr
    //   321: swap
    //   322: bipush #13
    //   324: goto -> 667
    //   327: swap
    //   328: bipush #14
    //   330: ishl
    //   331: ior
    //   332: goto -> 911
    //   335: iand
    //   336: goto -> 701
    //   339: sipush #189
    //   342: ixor
    //   343: goto -> 360
    //   346: dup2
    //   347: goto -> 745
    //   350: ldc_w 1166183438
    //   353: goto -> 452
    //   356: dup
    //   357: goto -> 1275
    //   360: dup
    //   361: ldc 65520
    //   363: goto -> 717
    //   366: bipush #11
    //   368: goto -> 276
    //   371: iconst_2
    //   372: ishr
    //   373: goto -> 327
    //   376: goto -> 854
    //   379: ishl
    //   380: ior
    //   381: goto -> 388
    //   384: ior
    //   385: goto -> 1351
    //   388: sipush #188
    //   391: isub
    //   392: goto -> 339
    //   395: iadd
    //   396: goto -> 1338
    //   399: isub
    //   400: goto -> 924
    //   403: ishr
    //   404: swap
    //   405: bipush #14
    //   407: goto -> 379
    //   410: ldc_w 59040
    //   413: goto -> 416
    //   416: ixor
    //   417: goto -> 556
    //   420: iadd
    //   421: goto -> 647
    //   424: ldc_w 2021340664
    //   427: goto -> 627
    //   430: pop
    //   431: goto -> 15
    //   434: ior
    //   435: goto -> 1111
    //   438: iand
    //   439: goto -> 316
    //   442: dup
    //   443: goto -> 1124
    //   446: iand
    //   447: bipush #10
    //   449: goto -> 971
    //   452: isub
    //   453: goto -> 310
    //   456: iand
    //   457: goto -> 26
    //   460: dup
    //   461: ldc_w 64512
    //   464: goto -> 446
    //   467: isub
    //   468: goto -> 493
    //   471: ldc_w 349168256
    //   474: goto -> 1116
    //   477: getstatic ep.nei : [Ljava/lang/invoke/MethodHandle;
    //   480: iload #10
    //   482: goto -> 1263
    //   485: iadd
    //   486: goto -> 597
    //   489: pop
    //   490: goto -> 567
    //   493: ldc_w 470221974
    //   496: goto -> 934
    //   499: sipush #187
    //   502: goto -> 812
    //   505: dup
    //   506: ldc_w 65528
    //   509: goto -> 618
    //   512: ldc_w 899060843
    //   515: goto -> 420
    //   518: ldc_w 1614910041
    //   521: goto -> 1188
    //   524: dup
    //   525: goto -> 732
    //   528: ixor
    //   529: goto -> 512
    //   532: ishl
    //   533: ior
    //   534: goto -> 3
    //   537: goto -> 774
    //   540: ldc_w -511613483
    //   543: goto -> 1068
    //   546: goto -> 26
    //   549: sipush #248
    //   552: iadd
    //   553: goto -> 579
    //   556: swap
    //   557: dup
    //   558: invokevirtual length : ()I
    //   561: swap
    //   562: dup_x2
    //   563: pop
    //   564: goto -> 227
    //   567: ldc_w 149218927
    //   570: goto -> 883
    //   573: ldc_w -1420468199
    //   576: goto -> 384
    //   579: dup
    //   580: ldc_w 64512
    //   583: goto -> 112
    //   586: dup
    //   587: goto -> 1089
    //   590: sipush #128
    //   593: ixor
    //   594: goto -> 505
    //   597: goto -> 701
    //   600: iadd
    //   601: goto -> 200
    //   604: dup
    //   605: ifnonnull -> 659
    //   608: goto -> 242
    //   611: dup
    //   612: ldc_w 57344
    //   615: goto -> 637
    //   618: iand
    //   619: iconst_3
    //   620: goto -> 320
    //   623: ior
    //   624: goto -> 1172
    //   627: iadd
    //   628: goto -> 61
    //   631: if_icmpge -> 1295
    //   634: goto -> 1046
    //   637: iand
    //   638: bipush #13
    //   640: goto -> 298
    //   643: isub
    //   644: goto -> 471
    //   647: ldc_w 1243541584
    //   650: goto -> 897
    //   653: bipush #78
    //   655: isub
    //   656: goto -> 304
    //   659: iload #11
    //   661: ifeq -> 722
    //   664: goto -> 376
    //   667: ishl
    //   668: ior
    //   669: goto -> 460
    //   672: dup
    //   673: dup2_x2
    //   674: pop2
    //   675: dup2_x2
    //   676: dup2_x1
    //   677: pop2
    //   678: invokevirtual setCharAt : (IC)V
    //   681: goto -> 489
    //   684: ishr
    //   685: swap
    //   686: bipush #14
    //   688: goto -> 1079
    //   691: ldc 65532
    //   693: iand
    //   694: goto -> 371
    //   697: iadd
    //   698: goto -> 216
    //   701: swap
    //   702: dup
    //   703: invokevirtual length : ()I
    //   706: swap
    //   707: dup_x2
    //   708: pop
    //   709: goto -> 346
    //   712: swap
    //   713: aastore
    //   714: goto -> 854
    //   717: iand
    //   718: iconst_4
    //   719: goto -> 1024
    //   722: dup
    //   723: getstatic ep.nei : [Ljava/lang/invoke/MethodHandle;
    //   726: swap
    //   727: iload #10
    //   729: goto -> 153
    //   732: ldc_w 63488
    //   735: goto -> 1243
    //   738: sipush #4680
    //   741: ixor
    //   742: goto -> 246
    //   745: if_icmpge -> 1360
    //   748: goto -> 430
    //   751: ldc_w 1443002215
    //   754: goto -> 1015
    //   757: dup
    //   758: ldc 65532
    //   760: goto -> 849
    //   763: sipush #208
    //   766: ixor
    //   767: goto -> 611
    //   770: iadd
    //   771: goto -> 871
    //   774: aload_3
    //   775: iconst_0
    //   776: aaload
    //   777: checkcast java/lang/Integer
    //   780: invokevirtual intValue : ()I
    //   783: istore #4
    //   785: aload_3
    //   786: iconst_1
    //   787: aaload
    //   788: checkcast java/lang/String
    //   791: new java/lang/StringBuilder
    //   794: dup
    //   795: dup2_x1
    //   796: pop2
    //   797: invokespecial <init> : (Ljava/lang/String;)V
    //   800: ldc_w -868912073
    //   803: goto -> 573
    //   806: ldc_w 311443504
    //   809: goto -> 893
    //   812: isub
    //   813: goto -> 1136
    //   816: goto -> 978
    //   819: ishl
    //   820: goto -> 223
    //   823: dup
    //   824: dup2_x2
    //   825: pop2
    //   826: dup2_x2
    //   827: dup2_x1
    //   828: pop2
    //   829: invokevirtual setCharAt : (IC)V
    //   832: goto -> 1253
    //   835: dup
    //   836: ldc_w 32768
    //   839: goto -> 1269
    //   842: dup2
    //   843: invokevirtual charAt : (I)C
    //   846: goto -> 174
    //   849: iand
    //   850: iconst_2
    //   851: goto -> 403
    //   854: aload_2
    //   855: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   858: goto -> 206
    //   861: isub
    //   862: goto -> 178
    //   865: nop
    //   866: nop
    //   867: nop
    //   868: nop
    //   869: nop
    //   870: athrow
    //   871: ldc_w 179577634
    //   874: goto -> 861
    //   877: ldc_w 526996850
    //   880: goto -> 600
    //   883: ldc_w -1831780717
    //   886: goto -> 192
    //   889: isub
    //   890: goto -> 524
    //   893: iadd
    //   894: goto -> 901
    //   897: isub
    //   898: goto -> 147
    //   901: ldc_w 2052139362
    //   904: goto -> 37
    //   907: iadd
    //   908: goto -> 1178
    //   911: bipush #33
    //   913: ixor
    //   914: goto -> 235
    //   917: ishr
    //   918: swap
    //   919: bipush #12
    //   921: goto -> 231
    //   924: ldc_w 1876417017
    //   927: goto -> 395
    //   930: aaload
    //   931: goto -> 604
    //   934: ixor
    //   935: goto -> 1257
    //   938: iand
    //   939: bipush #13
    //   941: goto -> 1247
    //   944: ixor
    //   945: goto -> 930
    //   948: isub
    //   949: goto -> 877
    //   952: dup2_x2
    //   953: pop2
    //   954: dup2_x2
    //   955: dup2_x1
    //   956: pop2
    //   957: invokevirtual setCharAt : (IC)V
    //   960: goto -> 41
    //   963: iushr
    //   964: goto -> 410
    //   967: ior
    //   968: goto -> 499
    //   971: ishr
    //   972: swap
    //   973: bipush #6
    //   975: goto -> 169
    //   978: iconst_0
    //   979: istore #11
    //   981: aload_3
    //   982: iconst_4
    //   983: aaload
    //   984: checkcast java/lang/Integer
    //   987: invokevirtual intValue : ()I
    //   990: istore #10
    //   992: goto -> 477
    //   995: pop
    //   996: goto -> 842
    //   999: iconst_4
    //   1000: goto -> 917
    //   1003: ldc_w 1166183438
    //   1006: goto -> 948
    //   1009: bipush #96
    //   1011: ixor
    //   1012: goto -> 835
    //   1015: ixor
    //   1016: goto -> 55
    //   1019: ishl
    //   1020: ior
    //   1021: goto -> 257
    //   1024: ishr
    //   1025: swap
    //   1026: bipush #12
    //   1028: goto -> 1355
    //   1031: ixor
    //   1032: goto -> 1035
    //   1035: sipush #240
    //   1038: goto -> 288
    //   1041: iand
    //   1042: iconst_5
    //   1043: goto -> 1057
    //   1046: pop
    //   1047: goto -> 1331
    //   1050: ldc_w -2041512432
    //   1053: ixor
    //   1054: goto -> 485
    //   1057: ishr
    //   1058: swap
    //   1059: bipush #11
    //   1061: goto -> 1131
    //   1064: i2c
    //   1065: goto -> 823
    //   1068: ldc_w 1529898948
    //   1071: isub
    //   1072: goto -> 1050
    //   1075: isub
    //   1076: goto -> 806
    //   1079: ishl
    //   1080: goto -> 967
    //   1083: ishr
    //   1084: swap
    //   1085: iconst_1
    //   1086: goto -> 532
    //   1089: ldc 65532
    //   1091: goto -> 438
    //   1094: ldc_w 164352
    //   1097: goto -> 335
    //   1100: ishr
    //   1101: swap
    //   1102: bipush #6
    //   1104: goto -> 1290
    //   1107: ixor
    //   1108: goto -> 263
    //   1111: bipush #67
    //   1113: goto -> 219
    //   1116: ixor
    //   1117: goto -> 712
    //   1120: isub
    //   1121: goto -> 1168
    //   1124: ldc_w -1946303234
    //   1127: iand
    //   1128: goto -> 1120
    //   1131: ishl
    //   1132: ior
    //   1133: goto -> 269
    //   1136: bipush #111
    //   1138: goto -> 889
    //   1141: ldc_w 145276404
    //   1144: goto -> 467
    //   1147: new java/lang/UnsupportedOperationException
    //   1150: dup
    //   1151: ldc_w 'Unsupported handle type!'
    //   1154: invokespecial <init> : (Ljava/lang/String;)V
    //   1157: athrow
    //   1158: ixor
    //   1159: goto -> 1003
    //   1162: ldc_w 1391093482
    //   1165: goto -> 1391
    //   1168: iconst_0
    //   1169: goto -> 623
    //   1172: ldc_w 17318997
    //   1175: goto -> 456
    //   1178: ldc_w 1243541584
    //   1181: goto -> 643
    //   1184: iadd
    //   1185: goto -> 1237
    //   1188: iand
    //   1189: goto -> 697
    //   1192: ldc_w 1443002215
    //   1195: goto -> 528
    //   1198: i2c
    //   1199: goto -> 672
    //   1202: ldc_w 1859965139
    //   1205: goto -> 399
    //   1208: pop2
    //   1209: invokevirtual toString : ()Ljava/lang/String;
    //   1212: ldc ep
    //   1214: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1217: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1220: invokevirtual returnType : ()Ljava/lang/Class;
    //   1223: astore #7
    //   1225: aload_0
    //   1226: aload #6
    //   1228: aload #5
    //   1230: aload #7
    //   1232: iload #4
    //   1234: goto -> 424
    //   1237: ldc_w 2052139362
    //   1240: goto -> 196
    //   1243: iand
    //   1244: goto -> 366
    //   1247: ishr
    //   1248: swap
    //   1249: iconst_3
    //   1250: goto -> 142
    //   1253: pop
    //   1254: goto -> 540
    //   1257: ldc_w 47535421
    //   1260: goto -> 22
    //   1263: ldc_w 1804734073
    //   1266: goto -> 1158
    //   1269: iand
    //   1270: bipush #15
    //   1272: goto -> 1083
    //   1275: ldc 65520
    //   1277: goto -> 138
    //   1280: isub
    //   1281: goto -> 1141
    //   1284: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1287: goto -> 659
    //   1290: ishl
    //   1291: ior
    //   1292: goto -> 184
    //   1295: pop2
    //   1296: invokevirtual toString : ()Ljava/lang/String;
    //   1299: iconst_0
    //   1300: ldc ep
    //   1302: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1305: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1308: astore #6
    //   1310: aload_3
    //   1311: iconst_3
    //   1312: aaload
    //   1313: checkcast java/lang/String
    //   1316: new java/lang/StringBuilder
    //   1319: dup
    //   1320: dup2_x1
    //   1321: pop2
    //   1322: invokespecial <init> : (Ljava/lang/String;)V
    //   1325: ldc_w 922574698
    //   1328: goto -> 442
    //   1331: dup2
    //   1332: invokevirtual charAt : (I)C
    //   1335: goto -> 653
    //   1338: ldc_w 1088244015
    //   1341: goto -> 134
    //   1344: dup
    //   1345: ldc_w 57344
    //   1348: goto -> 938
    //   1351: iconst_0
    //   1352: goto -> 67
    //   1355: ishl
    //   1356: ior
    //   1357: goto -> 549
    //   1360: pop2
    //   1361: invokevirtual toString : ()Ljava/lang/String;
    //   1364: astore #5
    //   1366: aload_3
    //   1367: iconst_2
    //   1368: aaload
    //   1369: checkcast java/lang/String
    //   1372: new java/lang/StringBuilder
    //   1375: dup
    //   1376: dup2_x1
    //   1377: pop2
    //   1378: invokespecial <init> : (Ljava/lang/String;)V
    //   1381: ldc_w 1934631122
    //   1384: goto -> 128
    //   1387: dup
    //   1388: goto -> 952
    //   1391: iadd
    //   1392: goto -> 1202
    //   1395: ixor
    //   1396: goto -> 350
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ep.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */