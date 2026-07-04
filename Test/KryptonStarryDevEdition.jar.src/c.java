import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum c {
  vaj, td;
  
  public static final MethodHandle[] olw;
  
  static {
    // Byte code:
    //   0: ldc -379986818
    //   2: ldc 323869882
    //   4: ixor
    //   5: bipush #15
    //   7: ior
    //   8: ldc 88247567
    //   10: iand
    //   11: anewarray java/lang/invoke/MethodHandle
    //   14: putstatic c.olw : [Ljava/lang/invoke/MethodHandle;
    //   17: goto -> 173
    //   20: ldc -904880381
    //   22: ldc 1984617773
    //   24: ldc 1555256257
    //   26: iand
    //   27: ior
    //   28: iconst_0
    //   29: ior
    //   30: ldc 11083888
    //   32: iand
    //   33: ldc '℀一㈀崀一尀开'
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   40: checkcast java/lang/StringBuilder
    //   43: goto -> 176
    //   46: swap
    //   47: ldc 1908127227
    //   49: dup
    //   50: ixor
    //   51: iconst_5
    //   52: ixor
    //   53: dup2
    //   54: if_icmpge -> 256
    //   57: pop
    //   58: dup2
    //   59: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   64: dup
    //   65: ldc 32768
    //   67: iand
    //   68: bipush #15
    //   70: ishr
    //   71: swap
    //   72: iconst_1
    //   73: ishl
    //   74: ior
    //   75: dup
    //   76: ldc 65534
    //   78: iand
    //   79: iconst_1
    //   80: ishr
    //   81: swap
    //   82: bipush #15
    //   84: ishl
    //   85: ior
    //   86: sipush #140
    //   89: ixor
    //   90: dup
    //   91: ldc 65535
    //   93: iand
    //   94: iconst_0
    //   95: ishr
    //   96: swap
    //   97: bipush #16
    //   99: ishl
    //   100: ior
    //   101: bipush #79
    //   103: iadd
    //   104: i2c
    //   105: dup
    //   106: dup2_x2
    //   107: pop2
    //   108: dup2_x2
    //   109: dup2_x1
    //   110: pop2
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   116: pop
    //   117: ldc -641094808
    //   119: ldc -635186257
    //   121: dup2
    //   122: ishl
    //   123: iushr
    //   124: ishl
    //   125: ldc -709623807
    //   127: ixor
    //   128: iadd
    //   129: swap
    //   130: goto -> 46
    //   133: pop2
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   139: iconst_0
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   145: checkcast c
    //   148: putstatic c.vaj : Lc;
    //   151: ldc 1849149738
    //   153: dup
    //   154: ior
    //   155: iconst_0
    //   156: ior
    //   157: ldc 281552464
    //   159: iand
    //   160: ldc 'ｳ'
    //   162: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   167: checkcast java/lang/StringBuilder
    //   170: goto -> 46
    //   173: goto -> 20
    //   176: swap
    //   177: ldc 751494286
    //   179: ldc 1221932303
    //   181: dup
    //   182: ior
    //   183: iushr
    //   184: sipush #22930
    //   187: ixor
    //   188: dup2
    //   189: if_icmpge -> 133
    //   192: pop
    //   193: dup2
    //   194: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   199: dup
    //   200: ldc 65472
    //   202: iand
    //   203: bipush #6
    //   205: ishr
    //   206: swap
    //   207: bipush #10
    //   209: ishl
    //   210: ior
    //   211: bipush #50
    //   213: ixor
    //   214: sipush #134
    //   217: iadd
    //   218: iconst_4
    //   219: ixor
    //   220: dup
    //   221: ldc 65532
    //   223: iand
    //   224: iconst_2
    //   225: ishr
    //   226: swap
    //   227: bipush #14
    //   229: ishl
    //   230: ior
    //   231: i2c
    //   232: dup
    //   233: dup2_x2
    //   234: pop2
    //   235: dup2_x2
    //   236: dup2_x1
    //   237: pop2
    //   238: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   243: pop
    //   244: ldc 1934980860
    //   246: dup
    //   247: iand
    //   248: ldc 1934980861
    //   250: ixor
    //   251: iadd
    //   252: swap
    //   253: goto -> 176
    //   256: pop2
    //   257: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   262: iconst_1
    //   263: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   268: checkcast c
    //   271: putstatic c.td : Lc;
    //   274: <illegal opcode> JNT : ()[Lc;
    //   279: checkcast [Lc;
    //   282: putstatic c.wye : [Lc;
    //   285: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 200
    //   3: swap
    //   4: dup
    //   5: invokevirtual length : ()I
    //   8: swap
    //   9: dup_x2
    //   10: pop
    //   11: goto -> 196
    //   14: sipush #229
    //   17: goto -> 801
    //   20: pop
    //   21: goto -> 424
    //   24: dup
    //   25: goto -> 279
    //   28: bipush #38
    //   30: ixor
    //   31: goto -> 592
    //   34: dup2_x2
    //   35: pop2
    //   36: dup2_x2
    //   37: dup2_x1
    //   38: pop2
    //   39: invokevirtual setCharAt : (IC)V
    //   42: goto -> 1208
    //   45: ldc 32538691
    //   47: goto -> 369
    //   50: sipush #213
    //   53: goto -> 1121
    //   56: goto -> 294
    //   59: ldc 283100027
    //   61: goto -> 793
    //   64: ldc -1686295595
    //   66: goto -> 1028
    //   69: sipush #194
    //   72: ixor
    //   73: goto -> 639
    //   76: ldc 1114760870
    //   78: goto -> 479
    //   81: ldc 1776564507
    //   83: goto -> 64
    //   86: ishl
    //   87: goto -> 525
    //   90: ixor
    //   91: goto -> 1303
    //   94: iadd
    //   95: goto -> 56
    //   98: ixor
    //   99: goto -> 1076
    //   102: new java/lang/UnsupportedOperationException
    //   105: dup
    //   106: ldc 'Unsupported handle type!'
    //   108: invokespecial <init> : (Ljava/lang/String;)V
    //   111: athrow
    //   112: ldc 1796392568
    //   114: goto -> 373
    //   117: ldc 65532
    //   119: goto -> 1108
    //   122: iand
    //   123: goto -> 905
    //   126: dup2
    //   127: invokevirtual charAt : (I)C
    //   130: goto -> 28
    //   133: ldc 1313137195
    //   135: goto -> 825
    //   138: ldc 863418099
    //   140: goto -> 182
    //   143: ldc 1059996934
    //   145: goto -> 940
    //   148: ldc 863418099
    //   150: goto -> 539
    //   153: isub
    //   154: goto -> 755
    //   157: iand
    //   158: goto -> 294
    //   161: dup
    //   162: ldc 61440
    //   164: iand
    //   165: bipush #12
    //   167: ishr
    //   168: swap
    //   169: iconst_4
    //   170: ishl
    //   171: ior
    //   172: goto -> 455
    //   175: aload_2
    //   176: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   179: goto -> 1212
    //   182: isub
    //   183: goto -> 1002
    //   186: ldc 1336114156
    //   188: goto -> 90
    //   191: ldc 704885162
    //   193: goto -> 510
    //   196: dup2
    //   197: goto -> 492
    //   200: goto -> 988
    //   203: ldc -1821601213
    //   205: goto -> 797
    //   208: isub
    //   209: goto -> 24
    //   212: ixor
    //   213: goto -> 657
    //   216: iand
    //   217: goto -> 760
    //   220: ixor
    //   221: goto -> 529
    //   224: aload_0
    //   225: aload #7
    //   227: aload #5
    //   229: aload #6
    //   231: ldc c
    //   233: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   236: goto -> 558
    //   239: pop2
    //   240: invokevirtual toString : ()Ljava/lang/String;
    //   243: astore #5
    //   245: aload_3
    //   246: iconst_2
    //   247: aaload
    //   248: checkcast java/lang/String
    //   251: new java/lang/StringBuilder
    //   254: dup
    //   255: dup2_x1
    //   256: pop2
    //   257: invokespecial <init> : (Ljava/lang/String;)V
    //   260: ldc -1063820128
    //   262: goto -> 203
    //   265: iadd
    //   266: goto -> 967
    //   269: sipush #175
    //   272: goto -> 833
    //   275: isub
    //   276: goto -> 191
    //   279: ldc 65472
    //   281: goto -> 325
    //   284: bipush #9
    //   286: ixor
    //   287: goto -> 269
    //   290: ixor
    //   291: goto -> 855
    //   294: swap
    //   295: dup
    //   296: invokevirtual length : ()I
    //   299: swap
    //   300: dup_x2
    //   301: pop
    //   302: goto -> 1125
    //   305: iconst_0
    //   306: iand
    //   307: goto -> 956
    //   310: ixor
    //   311: goto -> 607
    //   314: ishr
    //   315: swap
    //   316: bipush #14
    //   318: goto -> 948
    //   321: ior
    //   322: goto -> 851
    //   325: iand
    //   326: goto -> 1116
    //   329: swap
    //   330: dup
    //   331: invokevirtual length : ()I
    //   334: swap
    //   335: dup_x2
    //   336: pop
    //   337: goto -> 498
    //   340: isub
    //   341: goto -> 684
    //   344: dup
    //   345: dup2_x2
    //   346: pop2
    //   347: dup2_x2
    //   348: dup2_x1
    //   349: pop2
    //   350: invokevirtual setCharAt : (IC)V
    //   353: goto -> 514
    //   356: ldc 1502388202
    //   358: goto -> 1024
    //   361: ior
    //   362: goto -> 887
    //   365: iadd
    //   366: goto -> 148
    //   369: iand
    //   370: goto -> 3
    //   373: iadd
    //   374: goto -> 602
    //   377: sipush #243
    //   380: goto -> 208
    //   383: ixor
    //   384: goto -> 1071
    //   387: iadd
    //   388: goto -> 469
    //   391: dup2
    //   392: invokevirtual charAt : (I)C
    //   395: goto -> 1289
    //   398: aload_0
    //   399: aload #7
    //   401: aload #5
    //   403: aload #6
    //   405: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   408: goto -> 558
    //   411: ldc 1941403851
    //   413: goto -> 387
    //   416: isub
    //   417: goto -> 59
    //   420: ixor
    //   421: goto -> 1018
    //   424: aload_3
    //   425: iconst_0
    //   426: aaload
    //   427: checkcast java/lang/Integer
    //   430: invokevirtual intValue : ()I
    //   433: istore #4
    //   435: aload_3
    //   436: iconst_1
    //   437: aaload
    //   438: checkcast java/lang/String
    //   441: new java/lang/StringBuilder
    //   444: dup
    //   445: dup2_x1
    //   446: pop2
    //   447: invokespecial <init> : (Ljava/lang/String;)V
    //   450: ldc -2096904824
    //   452: goto -> 1054
    //   455: dup
    //   456: ldc 65532
    //   458: iand
    //   459: iconst_2
    //   460: ishr
    //   461: swap
    //   462: bipush #14
    //   464: ishl
    //   465: ior
    //   466: goto -> 910
    //   469: ldc 785928643
    //   471: goto -> 1112
    //   474: ldc 32768
    //   476: goto -> 122
    //   479: isub
    //   480: goto -> 143
    //   483: ldc 1712850531
    //   485: goto -> 1169
    //   488: ior
    //   489: goto -> 45
    //   492: if_icmpge -> 805
    //   495: goto -> 1236
    //   498: dup2
    //   499: if_icmpge -> 1173
    //   502: goto -> 893
    //   505: bipush #51
    //   507: goto -> 584
    //   510: iadd
    //   511: goto -> 112
    //   514: pop
    //   515: goto -> 81
    //   518: swap
    //   519: iconst_0
    //   520: ishl
    //   521: ior
    //   522: goto -> 69
    //   525: ior
    //   526: goto -> 676
    //   529: ldc 1758353217
    //   531: goto -> 340
    //   534: ldc 1183878437
    //   536: goto -> 420
    //   539: isub
    //   540: goto -> 1297
    //   543: ixor
    //   544: goto -> 1008
    //   547: dup
    //   548: ifnonnull -> 558
    //   551: goto -> 20
    //   554: isub
    //   555: goto -> 1164
    //   558: dup
    //   559: getstatic c.olw : [Ljava/lang/invoke/MethodHandle;
    //   562: swap
    //   563: iload #10
    //   565: goto -> 1278
    //   568: ior
    //   569: goto -> 1138
    //   572: pop
    //   573: goto -> 126
    //   576: iand
    //   577: goto -> 928
    //   580: ixor
    //   581: goto -> 186
    //   584: isub
    //   585: goto -> 1240
    //   588: i2c
    //   589: goto -> 765
    //   592: sipush #179
    //   595: goto -> 1227
    //   598: ishl
    //   599: goto -> 1309
    //   602: ldc 882493195
    //   604: goto -> 416
    //   607: iadd
    //   608: goto -> 611
    //   611: goto -> 3
    //   614: ldc 1422672176
    //   616: goto -> 275
    //   619: i2c
    //   620: goto -> 627
    //   623: iconst_0
    //   624: goto -> 568
    //   627: dup
    //   628: dup2_x2
    //   629: pop2
    //   630: dup2_x2
    //   631: dup2_x1
    //   632: pop2
    //   633: invokevirtual setCharAt : (IC)V
    //   636: goto -> 952
    //   639: dup
    //   640: ldc 57344
    //   642: iand
    //   643: bipush #13
    //   645: ishr
    //   646: swap
    //   647: iconst_3
    //   648: ishl
    //   649: ior
    //   650: goto -> 161
    //   653: iadd
    //   654: goto -> 1086
    //   657: aaload
    //   658: goto -> 547
    //   661: aload_0
    //   662: aload #7
    //   664: aload #6
    //   666: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   669: goto -> 558
    //   672: iadd
    //   673: goto -> 1231
    //   676: dup
    //   677: goto -> 117
    //   680: iadd
    //   681: goto -> 736
    //   684: lookupswitch default -> 102, 351161558 -> 661, 467298217 -> 1246, 527200111 -> 398, 815984402 -> 224, 852940561 -> 1246
    //   736: ldc 79075195
    //   738: goto -> 1293
    //   741: sipush #236
    //   744: goto -> 153
    //   747: iadd
    //   748: goto -> 1161
    //   751: ixor
    //   752: goto -> 973
    //   755: bipush #67
    //   757: goto -> 290
    //   760: bipush #11
    //   762: goto -> 775
    //   765: dup
    //   766: goto -> 34
    //   769: bipush #83
    //   771: isub
    //   772: goto -> 1263
    //   775: ishr
    //   776: swap
    //   777: iconst_5
    //   778: goto -> 86
    //   781: isub
    //   782: goto -> 1060
    //   785: ixor
    //   786: goto -> 922
    //   789: isub
    //   790: goto -> 1044
    //   793: ixor
    //   794: goto -> 1065
    //   797: ixor
    //   798: goto -> 623
    //   801: ixor
    //   802: goto -> 505
    //   805: pop2
    //   806: invokevirtual toString : ()Ljava/lang/String;
    //   809: iconst_0
    //   810: ldc c
    //   812: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   815: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   818: astore #7
    //   820: iload #4
    //   822: goto -> 76
    //   825: ixor
    //   826: goto -> 94
    //   829: ior
    //   830: goto -> 962
    //   833: ixor
    //   834: goto -> 741
    //   837: dup
    //   838: ldc 65535
    //   840: iand
    //   841: iconst_0
    //   842: ishr
    //   843: swap
    //   844: bipush #16
    //   846: ishl
    //   847: ior
    //   848: goto -> 1090
    //   851: i2c
    //   852: goto -> 344
    //   855: sipush #181
    //   858: goto -> 1104
    //   861: ldc_w -25752868
    //   864: ixor
    //   865: goto -> 747
    //   868: ishr
    //   869: swap
    //   870: iconst_1
    //   871: goto -> 936
    //   874: ldc_w -224849201
    //   877: goto -> 310
    //   880: dup2
    //   881: invokevirtual charAt : (I)C
    //   884: goto -> 284
    //   887: ldc_w -932949412
    //   890: goto -> 157
    //   893: pop
    //   894: goto -> 391
    //   897: getstatic c.olw : [Ljava/lang/invoke/MethodHandle;
    //   900: iload #10
    //   902: goto -> 534
    //   905: bipush #15
    //   907: goto -> 868
    //   910: sipush #156
    //   913: isub
    //   914: goto -> 837
    //   917: ldc 79075195
    //   919: goto -> 365
    //   922: sipush #192
    //   925: goto -> 1259
    //   928: iconst_0
    //   929: goto -> 361
    //   932: iconst_2
    //   933: goto -> 314
    //   936: ishl
    //   937: goto -> 829
    //   940: iadd
    //   941: goto -> 614
    //   944: iadd
    //   945: goto -> 50
    //   948: ishl
    //   949: goto -> 321
    //   952: pop
    //   953: goto -> 1048
    //   956: bipush #16
    //   958: ishr
    //   959: goto -> 518
    //   962: bipush #34
    //   964: goto -> 944
    //   967: ldc_w 161082354
    //   970: goto -> 220
    //   973: ldc_w 1855639366
    //   976: goto -> 1082
    //   979: ldc_w -1173126202
    //   982: dup
    //   983: iand
    //   984: ishr
    //   985: goto -> 861
    //   988: aload_3
    //   989: iconst_4
    //   990: aaload
    //   991: checkcast java/lang/Integer
    //   994: invokevirtual intValue : ()I
    //   997: istore #10
    //   999: goto -> 897
    //   1002: ldc_w 1987825571
    //   1005: goto -> 580
    //   1008: iconst_0
    //   1009: goto -> 488
    //   1012: ldc_w -672263345
    //   1015: goto -> 543
    //   1018: ldc_w 1855639366
    //   1021: goto -> 554
    //   1024: iadd
    //   1025: goto -> 917
    //   1028: ixor
    //   1029: goto -> 874
    //   1032: if_icmpge -> 239
    //   1035: goto -> 572
    //   1038: ldc_w 63488
    //   1041: goto -> 216
    //   1044: dup
    //   1045: goto -> 1038
    //   1048: ldc_w 677176393
    //   1051: goto -> 483
    //   1054: ldc_w 13079859
    //   1057: goto -> 576
    //   1060: ldc 1941403851
    //   1062: goto -> 672
    //   1065: ldc_w 1072778976
    //   1068: goto -> 265
    //   1071: ldc 1336114156
    //   1073: goto -> 98
    //   1076: ldc_w 639339393
    //   1079: goto -> 1157
    //   1082: isub
    //   1083: goto -> 356
    //   1086: dup
    //   1087: goto -> 474
    //   1090: dup
    //   1091: ldc 65532
    //   1093: iand
    //   1094: iconst_2
    //   1095: ishr
    //   1096: swap
    //   1097: bipush #14
    //   1099: ishl
    //   1100: ior
    //   1101: goto -> 769
    //   1104: isub
    //   1105: goto -> 377
    //   1108: iand
    //   1109: goto -> 932
    //   1112: ixor
    //   1113: goto -> 1222
    //   1116: bipush #6
    //   1118: goto -> 1150
    //   1121: isub
    //   1122: goto -> 14
    //   1125: dup2
    //   1126: goto -> 1032
    //   1129: iand
    //   1130: goto -> 329
    //   1133: bipush #11
    //   1135: goto -> 653
    //   1138: ldc_w -2147219428
    //   1141: goto -> 1129
    //   1144: sipush #162
    //   1147: goto -> 789
    //   1150: ishr
    //   1151: swap
    //   1152: bipush #10
    //   1154: goto -> 598
    //   1157: isub
    //   1158: goto -> 411
    //   1161: goto -> 329
    //   1164: ldc 1502388202
    //   1166: goto -> 680
    //   1169: ixor
    //   1170: goto -> 133
    //   1173: pop2
    //   1174: invokevirtual toString : ()Ljava/lang/String;
    //   1177: ldc c
    //   1179: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1182: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1185: astore #6
    //   1187: aload_3
    //   1188: iconst_3
    //   1189: aaload
    //   1190: checkcast java/lang/String
    //   1193: new java/lang/StringBuilder
    //   1196: dup
    //   1197: dup2_x1
    //   1198: pop2
    //   1199: invokespecial <init> : (Ljava/lang/String;)V
    //   1202: ldc_w -1242864141
    //   1205: goto -> 1012
    //   1208: pop
    //   1209: goto -> 1283
    //   1212: astore_0
    //   1213: new java/lang/invoke/MutableCallSite
    //   1216: dup
    //   1217: aload_0
    //   1218: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1221: areturn
    //   1222: swap
    //   1223: aastore
    //   1224: goto -> 175
    //   1227: isub
    //   1228: goto -> 1133
    //   1231: ldc 785928643
    //   1233: goto -> 212
    //   1236: pop
    //   1237: goto -> 880
    //   1240: sipush #210
    //   1243: goto -> 785
    //   1246: aload_0
    //   1247: aload #7
    //   1249: aload #5
    //   1251: aload #6
    //   1253: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1256: goto -> 558
    //   1259: iadd
    //   1260: goto -> 619
    //   1263: dup
    //   1264: ldc_w 49152
    //   1267: iand
    //   1268: bipush #14
    //   1270: ishr
    //   1271: swap
    //   1272: iconst_2
    //   1273: ishl
    //   1274: ior
    //   1275: goto -> 588
    //   1278: ldc 1183878437
    //   1280: goto -> 751
    //   1283: ldc_w -1648183439
    //   1286: goto -> 979
    //   1289: dup
    //   1290: goto -> 305
    //   1293: iadd
    //   1294: goto -> 138
    //   1297: ldc_w 1987825571
    //   1300: goto -> 383
    //   1303: ldc_w 639339393
    //   1306: goto -> 781
    //   1309: ior
    //   1310: goto -> 1144
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1317
    //   3: dup
    //   4: ldc 32768
    //   6: goto -> 664
    //   9: pop2
    //   10: invokevirtual toString : ()Ljava/lang/String;
    //   13: astore #5
    //   15: aload_3
    //   16: iconst_2
    //   17: aaload
    //   18: checkcast java/lang/String
    //   21: new java/lang/StringBuilder
    //   24: dup
    //   25: dup2_x1
    //   26: pop2
    //   27: invokespecial <init> : (Ljava/lang/String;)V
    //   30: ldc_w -1975610677
    //   33: goto -> 1198
    //   36: dup
    //   37: goto -> 894
    //   40: iconst_0
    //   41: goto -> 872
    //   44: dup
    //   45: ldc 32768
    //   47: goto -> 154
    //   50: iand
    //   51: goto -> 240
    //   54: iadd
    //   55: goto -> 1398
    //   58: bipush #91
    //   60: iadd
    //   61: goto -> 1340
    //   64: ishl
    //   65: ior
    //   66: goto -> 876
    //   69: ishl
    //   70: goto -> 313
    //   73: ldc_w 894678651
    //   76: goto -> 1154
    //   79: ldc_w 419506778
    //   82: goto -> 711
    //   85: bipush #48
    //   87: isub
    //   88: goto -> 1233
    //   91: isub
    //   92: goto -> 431
    //   95: aload_2
    //   96: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   99: goto -> 727
    //   102: ldc_w 63488
    //   105: goto -> 50
    //   108: dup
    //   109: goto -> 200
    //   112: ldc_w 1382391762
    //   115: iand
    //   116: goto -> 1249
    //   119: ldc_w 372838447
    //   122: goto -> 979
    //   125: ishl
    //   126: ior
    //   127: goto -> 548
    //   130: new java/lang/UnsupportedOperationException
    //   133: dup
    //   134: ldc 'Unsupported handle type!'
    //   136: invokespecial <init> : (Ljava/lang/String;)V
    //   139: athrow
    //   140: ishr
    //   141: swap
    //   142: iconst_5
    //   143: goto -> 69
    //   146: iand
    //   147: goto -> 302
    //   150: ixor
    //   151: goto -> 230
    //   154: iand
    //   155: bipush #15
    //   157: goto -> 915
    //   160: ldc_w 49152
    //   163: goto -> 174
    //   166: iadd
    //   167: goto -> 1021
    //   170: i2c
    //   171: goto -> 182
    //   174: iand
    //   175: goto -> 722
    //   178: pop
    //   179: goto -> 542
    //   182: dup
    //   183: goto -> 1354
    //   186: iadd
    //   187: goto -> 418
    //   190: imul
    //   191: goto -> 40
    //   194: ldc_w 2086853176
    //   197: goto -> 803
    //   200: ldc_w 64512
    //   203: iand
    //   204: goto -> 838
    //   207: ldc_w 1532243718
    //   210: goto -> 414
    //   213: if_icmpge -> 1098
    //   216: goto -> 949
    //   219: iadd
    //   220: goto -> 844
    //   223: ldc_w 1783689754
    //   226: ishl
    //   227: goto -> 974
    //   230: i2c
    //   231: goto -> 890
    //   234: ishr
    //   235: swap
    //   236: iconst_3
    //   237: goto -> 580
    //   240: bipush #11
    //   242: goto -> 140
    //   245: iadd
    //   246: goto -> 921
    //   249: ldc_w 446714500
    //   252: goto -> 772
    //   255: lookupswitch default -> 130, 494544794 -> 525, 509523861 -> 574, 982258549 -> 797, 1211395685 -> 909
    //   296: sipush #169
    //   299: goto -> 1346
    //   302: swap
    //   303: dup
    //   304: invokevirtual length : ()I
    //   307: swap
    //   308: dup_x2
    //   309: pop
    //   310: goto -> 517
    //   313: ior
    //   314: goto -> 296
    //   317: ldc_w -134517499
    //   320: goto -> 350
    //   323: ishr
    //   324: swap
    //   325: iconst_2
    //   326: goto -> 997
    //   329: isub
    //   330: goto -> 1287
    //   333: ixor
    //   334: goto -> 866
    //   337: ishr
    //   338: swap
    //   339: iconst_2
    //   340: goto -> 605
    //   343: dup2
    //   344: invokevirtual charAt : (I)C
    //   347: goto -> 108
    //   350: ixor
    //   351: goto -> 54
    //   354: ixor
    //   355: goto -> 73
    //   358: ldc_w -1636033175
    //   361: iand
    //   362: goto -> 219
    //   365: isub
    //   366: goto -> 194
    //   369: isub
    //   370: goto -> 1063
    //   373: ishl
    //   374: ior
    //   375: goto -> 793
    //   378: ixor
    //   379: goto -> 680
    //   382: ldc_w 609204499
    //   385: goto -> 1187
    //   388: ishr
    //   389: swap
    //   390: iconst_0
    //   391: goto -> 125
    //   394: ishr
    //   395: swap
    //   396: iconst_0
    //   397: goto -> 64
    //   400: ldc_w 1996795816
    //   403: goto -> 1069
    //   406: ior
    //   407: goto -> 853
    //   410: iconst_0
    //   411: goto -> 507
    //   414: iadd
    //   415: goto -> 698
    //   418: ldc_w 878427892
    //   421: goto -> 369
    //   424: swap
    //   425: bipush #6
    //   427: ishl
    //   428: goto -> 1245
    //   431: ldc_w 825089599
    //   434: goto -> 1183
    //   437: ior
    //   438: goto -> 1094
    //   441: iconst_2
    //   442: goto -> 737
    //   445: pop2
    //   446: invokevirtual toString : ()Ljava/lang/String;
    //   449: ldc c
    //   451: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   454: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   457: invokevirtual returnType : ()Ljava/lang/Class;
    //   460: astore #7
    //   462: aload_0
    //   463: aload #6
    //   465: aload #5
    //   467: aload #7
    //   469: iload #4
    //   471: goto -> 658
    //   474: ixor
    //   475: goto -> 1382
    //   478: dup2
    //   479: goto -> 213
    //   482: dup
    //   483: ifnonnull -> 983
    //   486: goto -> 931
    //   489: ldc_w 454129336
    //   492: goto -> 1024
    //   495: ldc 65532
    //   497: goto -> 564
    //   500: dup2
    //   501: invokevirtual charAt : (I)C
    //   504: goto -> 1034
    //   507: ior
    //   508: goto -> 744
    //   511: ldc_w 783289030
    //   514: goto -> 1012
    //   517: dup2
    //   518: goto -> 1276
    //   521: isub
    //   522: goto -> 382
    //   525: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   528: goto -> 983
    //   531: iconst_0
    //   532: goto -> 406
    //   535: sipush #221
    //   538: ixor
    //   539: goto -> 1401
    //   542: ldc_w -281742478
    //   545: goto -> 112
    //   548: dup
    //   549: ldc 65532
    //   551: goto -> 833
    //   554: ishl
    //   555: goto -> 437
    //   558: ldc_w 878427892
    //   561: goto -> 91
    //   564: iand
    //   565: goto -> 441
    //   568: iand
    //   569: bipush #14
    //   571: goto -> 337
    //   574: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   577: goto -> 983
    //   580: ishl
    //   581: ior
    //   582: goto -> 1388
    //   585: aaload
    //   586: goto -> 482
    //   589: ixor
    //   590: goto -> 585
    //   593: bipush #40
    //   595: ixor
    //   596: goto -> 704
    //   599: ldc_w -134517500
    //   602: goto -> 36
    //   605: ishl
    //   606: ior
    //   607: goto -> 1073
    //   610: iadd
    //   611: goto -> 558
    //   614: dup
    //   615: dup2_x2
    //   616: pop2
    //   617: dup2_x2
    //   618: dup2_x1
    //   619: pop2
    //   620: invokevirtual setCharAt : (IC)V
    //   623: goto -> 1173
    //   626: aload_3
    //   627: iconst_0
    //   628: aaload
    //   629: checkcast java/lang/Integer
    //   632: invokevirtual intValue : ()I
    //   635: istore #4
    //   637: aload_3
    //   638: iconst_1
    //   639: aaload
    //   640: checkcast java/lang/String
    //   643: new java/lang/StringBuilder
    //   646: dup
    //   647: dup2_x1
    //   648: pop2
    //   649: invokespecial <init> : (Ljava/lang/String;)V
    //   652: ldc_w 8455336
    //   655: goto -> 1044
    //   658: ldc_w 1282740979
    //   661: goto -> 1394
    //   664: iand
    //   665: bipush #15
    //   667: goto -> 1334
    //   670: ldc_w 894678651
    //   673: goto -> 684
    //   676: iadd
    //   677: goto -> 1028
    //   680: dup
    //   681: goto -> 160
    //   684: isub
    //   685: goto -> 1082
    //   688: ldc_w 86413776
    //   691: goto -> 223
    //   694: ior
    //   695: goto -> 1412
    //   698: ldc_w 419506778
    //   701: goto -> 1313
    //   704: sipush #198
    //   707: isub
    //   708: goto -> 85
    //   711: iadd
    //   712: goto -> 400
    //   715: ishr
    //   716: swap
    //   717: bipush #14
    //   719: goto -> 1007
    //   722: bipush #14
    //   724: goto -> 323
    //   727: astore_0
    //   728: new java/lang/invoke/MutableCallSite
    //   731: dup
    //   732: aload_0
    //   733: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   736: areturn
    //   737: ishr
    //   738: swap
    //   739: bipush #14
    //   741: goto -> 554
    //   744: ldc_w -486136830
    //   747: goto -> 1078
    //   750: iconst_3
    //   751: ishr
    //   752: goto -> 1221
    //   755: iconst_0
    //   756: istore #11
    //   758: aload_3
    //   759: iconst_4
    //   760: aaload
    //   761: checkcast java/lang/Integer
    //   764: invokevirtual intValue : ()I
    //   767: istore #10
    //   769: goto -> 1202
    //   772: ixor
    //   773: goto -> 207
    //   776: dup
    //   777: getstatic c.olw : [Ljava/lang/invoke/MethodHandle;
    //   780: swap
    //   781: iload #10
    //   783: goto -> 1148
    //   786: ishr
    //   787: swap
    //   788: bipush #14
    //   790: goto -> 963
    //   793: i2c
    //   794: goto -> 614
    //   797: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   800: goto -> 983
    //   803: iadd
    //   804: goto -> 1038
    //   807: iand
    //   808: bipush #16
    //   810: goto -> 388
    //   813: ldc_w 966290465
    //   816: iand
    //   817: goto -> 166
    //   820: ldc_w 1996795816
    //   823: goto -> 589
    //   826: ldc_w -1190352988
    //   829: iadd
    //   830: goto -> 190
    //   833: iand
    //   834: iconst_2
    //   835: goto -> 786
    //   838: bipush #10
    //   840: ishr
    //   841: goto -> 424
    //   844: goto -> 898
    //   847: sipush #137
    //   850: goto -> 329
    //   853: ldc_w 1547791353
    //   856: goto -> 1229
    //   859: dup2
    //   860: invokevirtual charAt : (I)C
    //   863: goto -> 535
    //   866: ldc_w 1094810515
    //   869: goto -> 886
    //   872: ior
    //   873: goto -> 1259
    //   876: bipush #115
    //   878: isub
    //   879: goto -> 1134
    //   882: pop
    //   883: goto -> 859
    //   886: ixor
    //   887: goto -> 119
    //   890: dup
    //   891: goto -> 1302
    //   894: iand
    //   895: goto -> 317
    //   898: swap
    //   899: dup
    //   900: invokevirtual length : ()I
    //   903: swap
    //   904: dup_x2
    //   905: pop
    //   906: goto -> 927
    //   909: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   912: goto -> 983
    //   915: ishr
    //   916: swap
    //   917: iconst_1
    //   918: goto -> 373
    //   921: ldc_w 783289030
    //   924: goto -> 521
    //   927: dup2
    //   928: goto -> 1210
    //   931: pop
    //   932: goto -> 1170
    //   935: ixor
    //   936: goto -> 489
    //   939: isub
    //   940: goto -> 410
    //   943: ldc_w 864371067
    //   946: goto -> 676
    //   949: pop
    //   950: goto -> 500
    //   953: ldc_w 609204499
    //   956: goto -> 354
    //   959: isub
    //   960: goto -> 847
    //   963: ishl
    //   964: ior
    //   965: goto -> 593
    //   968: ldc_w 1565734339
    //   971: goto -> 939
    //   974: iconst_1
    //   975: ior
    //   976: goto -> 358
    //   979: ixor
    //   980: goto -> 255
    //   983: iload #11
    //   985: ifeq -> 776
    //   988: goto -> 1191
    //   991: sipush #180
    //   994: goto -> 959
    //   997: ishl
    //   998: goto -> 694
    //   1001: sipush #246
    //   1004: goto -> 150
    //   1007: ishl
    //   1008: ior
    //   1009: goto -> 170
    //   1012: isub
    //   1013: goto -> 953
    //   1016: iand
    //   1017: iconst_2
    //   1018: goto -> 715
    //   1021: goto -> 1365
    //   1024: iadd
    //   1025: goto -> 1265
    //   1028: ldc_w 644292749
    //   1031: goto -> 333
    //   1034: dup
    //   1035: goto -> 1056
    //   1038: ldc_w 1117527520
    //   1041: goto -> 1292
    //   1044: ldc_w -812595629
    //   1047: goto -> 826
    //   1050: sipush #228
    //   1053: goto -> 1320
    //   1056: ldc_w 65528
    //   1059: iand
    //   1060: goto -> 750
    //   1063: ldc_w 825089599
    //   1066: goto -> 245
    //   1069: ixor
    //   1070: goto -> 1216
    //   1073: dup
    //   1074: iconst_0
    //   1075: goto -> 807
    //   1078: iand
    //   1079: goto -> 898
    //   1082: ldc_w 446714500
    //   1085: goto -> 474
    //   1088: bipush #16
    //   1090: ixor
    //   1091: goto -> 58
    //   1094: dup
    //   1095: goto -> 102
    //   1098: pop2
    //   1099: invokevirtual toString : ()Ljava/lang/String;
    //   1102: iconst_0
    //   1103: ldc c
    //   1105: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1108: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1111: astore #6
    //   1113: aload_3
    //   1114: iconst_3
    //   1115: aaload
    //   1116: checkcast java/lang/String
    //   1119: new java/lang/StringBuilder
    //   1122: dup
    //   1123: dup2_x1
    //   1124: pop2
    //   1125: invokespecial <init> : (Ljava/lang/String;)V
    //   1128: ldc_w 1847906427
    //   1131: goto -> 968
    //   1134: dup
    //   1135: ldc_w 65504
    //   1138: goto -> 1240
    //   1141: ishr
    //   1142: swap
    //   1143: bipush #11
    //   1145: goto -> 1282
    //   1148: ldc_w 1043372673
    //   1151: goto -> 186
    //   1154: isub
    //   1155: goto -> 249
    //   1158: dup
    //   1159: ldc 57344
    //   1161: goto -> 1376
    //   1164: nop
    //   1165: nop
    //   1166: nop
    //   1167: nop
    //   1168: nop
    //   1169: athrow
    //   1170: goto -> 626
    //   1173: pop
    //   1174: goto -> 688
    //   1177: iand
    //   1178: bipush #16
    //   1180: goto -> 394
    //   1183: iadd
    //   1184: goto -> 511
    //   1187: ixor
    //   1188: goto -> 670
    //   1191: goto -> 95
    //   1194: iadd
    //   1195: goto -> 79
    //   1198: dup
    //   1199: goto -> 1324
    //   1202: getstatic c.olw : [Ljava/lang/invoke/MethodHandle;
    //   1205: iload #10
    //   1207: goto -> 1328
    //   1210: if_icmpge -> 445
    //   1213: goto -> 882
    //   1216: swap
    //   1217: aastore
    //   1218: goto -> 95
    //   1221: swap
    //   1222: bipush #13
    //   1224: ishl
    //   1225: ior
    //   1226: goto -> 1296
    //   1229: iand
    //   1230: goto -> 1365
    //   1233: sipush #213
    //   1236: ixor
    //   1237: goto -> 3
    //   1240: iand
    //   1241: iconst_5
    //   1242: goto -> 1141
    //   1245: ior
    //   1246: goto -> 1050
    //   1249: iconst_1
    //   1250: ior
    //   1251: goto -> 813
    //   1254: dup
    //   1255: iconst_0
    //   1256: goto -> 1177
    //   1259: ldc_w 2021677188
    //   1262: goto -> 146
    //   1265: ldc_w 1258336931
    //   1268: goto -> 365
    //   1271: ishl
    //   1272: ior
    //   1273: goto -> 44
    //   1276: if_icmpge -> 9
    //   1279: goto -> 1408
    //   1282: ishl
    //   1283: ior
    //   1284: goto -> 1158
    //   1287: bipush #53
    //   1289: goto -> 378
    //   1292: iadd
    //   1293: goto -> 943
    //   1296: bipush #70
    //   1298: isub
    //   1299: goto -> 1254
    //   1302: dup2_x2
    //   1303: pop2
    //   1304: dup2_x2
    //   1305: dup2_x1
    //   1306: pop2
    //   1307: invokevirtual setCharAt : (IC)V
    //   1310: goto -> 1350
    //   1313: iadd
    //   1314: goto -> 820
    //   1317: goto -> 755
    //   1320: ixor
    //   1321: goto -> 991
    //   1324: ixor
    //   1325: goto -> 531
    //   1328: ldc_w 1043372673
    //   1331: goto -> 610
    //   1334: ishr
    //   1335: swap
    //   1336: iconst_1
    //   1337: goto -> 1271
    //   1340: dup
    //   1341: ldc 65532
    //   1343: goto -> 1016
    //   1346: ixor
    //   1347: goto -> 1001
    //   1350: pop
    //   1351: goto -> 599
    //   1354: dup2_x2
    //   1355: pop2
    //   1356: dup2_x2
    //   1357: dup2_x1
    //   1358: pop2
    //   1359: invokevirtual setCharAt : (IC)V
    //   1362: goto -> 178
    //   1365: swap
    //   1366: dup
    //   1367: invokevirtual length : ()I
    //   1370: swap
    //   1371: dup_x2
    //   1372: pop
    //   1373: goto -> 478
    //   1376: iand
    //   1377: bipush #13
    //   1379: goto -> 234
    //   1382: ldc_w 1532243718
    //   1385: goto -> 1194
    //   1388: bipush #73
    //   1390: ixor
    //   1391: goto -> 1088
    //   1394: iadd
    //   1395: goto -> 1416
    //   1398: goto -> 302
    //   1401: dup
    //   1402: ldc_w 49152
    //   1405: goto -> 568
    //   1408: pop
    //   1409: goto -> 343
    //   1412: dup
    //   1413: goto -> 495
    //   1416: ldc_w 348299218
    //   1419: goto -> 935
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\c.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */