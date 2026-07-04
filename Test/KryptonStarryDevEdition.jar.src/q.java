import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum q {
  iu, anf;
  
  public static final MethodHandle[] nen;
  
  static {
    // Byte code:
    //   0: ldc q
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc -1602569932
    //   7: ldc 47941886
    //   9: ldc -1962409845
    //   11: ishr
    //   12: ixor
    //   13: bipush #10
    //   15: ior
    //   16: ldc 1107558543
    //   18: iand
    //   19: anewarray java/lang/invoke/MethodHandle
    //   22: putstatic q.nen : [Ljava/lang/invoke/MethodHandle;
    //   25: goto -> 250
    //   28: swap
    //   29: ldc 2078985480
    //   31: ldc -676353169
    //   33: ishl
    //   34: ldc 1719926787
    //   36: ixor
    //   37: dup2
    //   38: if_icmpge -> 209
    //   41: pop
    //   42: dup2
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   48: sipush #233
    //   51: ixor
    //   52: bipush #40
    //   54: ixor
    //   55: dup
    //   56: ldc 65504
    //   58: iand
    //   59: iconst_5
    //   60: ishr
    //   61: swap
    //   62: bipush #11
    //   64: ishl
    //   65: ior
    //   66: sipush #175
    //   69: ixor
    //   70: sipush #180
    //   73: iadd
    //   74: i2c
    //   75: dup
    //   76: dup2_x2
    //   77: pop2
    //   78: dup2_x2
    //   79: dup2_x1
    //   80: pop2
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   86: pop
    //   87: ldc 418897554
    //   89: dup
    //   90: iand
    //   91: iconst_1
    //   92: ior
    //   93: ldc 1140858917
    //   95: iand
    //   96: iadd
    //   97: swap
    //   98: goto -> 28
    //   101: swap
    //   102: ldc -1091889931
    //   104: ldc -350345102
    //   106: imul
    //   107: bipush #6
    //   109: ior
    //   110: ldc 541335655
    //   112: iand
    //   113: dup2
    //   114: if_icmpge -> 253
    //   117: pop
    //   118: dup2
    //   119: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   124: bipush #20
    //   126: ixor
    //   127: dup
    //   128: ldc 65504
    //   130: iand
    //   131: iconst_5
    //   132: ishr
    //   133: swap
    //   134: bipush #11
    //   136: ishl
    //   137: ior
    //   138: dup
    //   139: ldc 65024
    //   141: iand
    //   142: bipush #9
    //   144: ishr
    //   145: swap
    //   146: bipush #7
    //   148: ishl
    //   149: ior
    //   150: dup
    //   151: iconst_0
    //   152: iand
    //   153: bipush #16
    //   155: ishr
    //   156: swap
    //   157: iconst_0
    //   158: ishl
    //   159: ior
    //   160: bipush #76
    //   162: iadd
    //   163: i2c
    //   164: dup
    //   165: dup2_x2
    //   166: pop2
    //   167: dup2_x2
    //   168: dup2_x1
    //   169: pop2
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   175: pop
    //   176: ldc 1839904206
    //   178: ldc 2038764823
    //   180: ixor
    //   181: ldc 338665688
    //   183: ixor
    //   184: iadd
    //   185: swap
    //   186: goto -> 101
    //   189: ldc 506658232
    //   191: dup
    //   192: ishr
    //   193: bipush #30
    //   195: ixor
    //   196: ldc ''
    //   198: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   203: checkcast java/lang/StringBuilder
    //   206: goto -> 28
    //   209: pop2
    //   210: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   215: iconst_0
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   221: checkcast q
    //   224: putstatic q.iu : Lq;
    //   227: ldc -1100181049
    //   229: ldc 742676857
    //   231: iushr
    //   232: iconst_0
    //   233: ior
    //   234: ldc -1683550976
    //   236: iand
    //   237: ldc '䀔翩耔䀖翩'
    //   239: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   244: checkcast java/lang/StringBuilder
    //   247: goto -> 101
    //   250: goto -> 189
    //   253: pop2
    //   254: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   259: iconst_1
    //   260: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   265: checkcast q
    //   268: putstatic q.anf : Lq;
    //   271: <illegal opcode> JNT : ()[Lq;
    //   276: checkcast [Lq;
    //   279: putstatic q.fzg : [Lq;
    //   282: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 771
    //   3: ior
    //   4: goto -> 28
    //   7: swap
    //   8: aastore
    //   9: goto -> 147
    //   12: swap
    //   13: dup
    //   14: invokevirtual length : ()I
    //   17: swap
    //   18: dup_x2
    //   19: pop
    //   20: goto -> 1249
    //   23: ishl
    //   24: ior
    //   25: goto -> 52
    //   28: ldc -1004003122
    //   30: goto -> 820
    //   33: ixor
    //   34: goto -> 188
    //   37: iconst_0
    //   38: goto -> 125
    //   41: bipush #78
    //   43: iadd
    //   44: goto -> 918
    //   47: ishl
    //   48: ior
    //   49: goto -> 1056
    //   52: iconst_3
    //   53: ixor
    //   54: goto -> 1161
    //   57: iconst_1
    //   58: ior
    //   59: goto -> 602
    //   62: ldc 32768
    //   64: iand
    //   65: goto -> 608
    //   68: ldc 65472
    //   70: iand
    //   71: goto -> 1050
    //   74: ldc 1170799790
    //   76: goto -> 546
    //   79: iand
    //   80: bipush #9
    //   82: goto -> 851
    //   85: ldc 2128200603
    //   87: goto -> 734
    //   90: imul
    //   91: goto -> 37
    //   94: dup
    //   95: goto -> 650
    //   98: dup
    //   99: ldc 65532
    //   101: goto -> 802
    //   104: isub
    //   105: goto -> 888
    //   108: ldc 1924757938
    //   110: goto -> 1326
    //   113: ldc -372643832
    //   115: ldc 1433835196
    //   117: goto -> 984
    //   120: ishl
    //   121: ior
    //   122: goto -> 285
    //   125: ior
    //   126: goto -> 358
    //   129: ldc 1179342142
    //   131: goto -> 790
    //   134: iand
    //   135: iconst_1
    //   136: goto -> 965
    //   139: pop
    //   140: goto -> 430
    //   143: iadd
    //   144: goto -> 1192
    //   147: aload_2
    //   148: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   151: goto -> 1040
    //   154: ldc 568695212
    //   156: goto -> 914
    //   159: ldc 549511016
    //   161: goto -> 1275
    //   164: ldc 1342177281
    //   166: ixor
    //   167: goto -> 1253
    //   170: swap
    //   171: bipush #10
    //   173: ishl
    //   174: ior
    //   175: goto -> 925
    //   178: ldc 829655878
    //   180: goto -> 639
    //   183: ishl
    //   184: ior
    //   185: goto -> 1330
    //   188: ldc 1542753598
    //   190: goto -> 1195
    //   193: isub
    //   194: goto -> 931
    //   197: isub
    //   198: goto -> 319
    //   201: ldc 634573343
    //   203: goto -> 1322
    //   206: pop2
    //   207: invokevirtual toString : ()Ljava/lang/String;
    //   210: astore #5
    //   212: aload_3
    //   213: iconst_2
    //   214: aaload
    //   215: checkcast java/lang/String
    //   218: new java/lang/StringBuilder
    //   221: dup
    //   222: dup2_x1
    //   223: pop2
    //   224: invokespecial <init> : (Ljava/lang/String;)V
    //   227: ldc 2132011558
    //   229: goto -> 1337
    //   232: dup
    //   233: goto -> 663
    //   236: ldc -1494798615
    //   238: goto -> 807
    //   241: dup2_x2
    //   242: pop2
    //   243: dup2_x2
    //   244: dup2_x1
    //   245: pop2
    //   246: invokevirtual setCharAt : (IC)V
    //   249: goto -> 1105
    //   252: iand
    //   253: bipush #11
    //   255: goto -> 1292
    //   258: dup2
    //   259: invokevirtual charAt : (I)C
    //   262: goto -> 94
    //   265: iand
    //   266: goto -> 1307
    //   269: ishr
    //   270: swap
    //   271: bipush #6
    //   273: goto -> 183
    //   276: iconst_4
    //   277: isub
    //   278: goto -> 997
    //   281: dup2
    //   282: goto -> 521
    //   285: dup
    //   286: ldc 64512
    //   288: goto -> 573
    //   291: iadd
    //   292: goto -> 570
    //   295: bipush #6
    //   297: ixor
    //   298: goto -> 764
    //   301: aload_0
    //   302: aload #7
    //   304: aload #5
    //   306: aload #6
    //   308: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   311: goto -> 1182
    //   314: ishl
    //   315: ior
    //   316: goto -> 1263
    //   319: iconst_0
    //   320: goto -> 3
    //   323: aload_3
    //   324: iconst_0
    //   325: aaload
    //   326: checkcast java/lang/Integer
    //   329: invokevirtual intValue : ()I
    //   332: istore #4
    //   334: aload_3
    //   335: iconst_1
    //   336: aaload
    //   337: checkcast java/lang/String
    //   340: new java/lang/StringBuilder
    //   343: dup
    //   344: dup2_x1
    //   345: pop2
    //   346: invokespecial <init> : (Ljava/lang/String;)V
    //   349: ldc -934615392
    //   351: goto -> 1282
    //   354: pop
    //   355: goto -> 159
    //   358: ldc 1434546304
    //   360: goto -> 798
    //   363: iand
    //   364: bipush #9
    //   366: goto -> 710
    //   369: ishr
    //   370: swap
    //   371: iconst_5
    //   372: goto -> 512
    //   375: ixor
    //   376: goto -> 178
    //   379: ishl
    //   380: ior
    //   381: goto -> 1302
    //   384: sipush #229
    //   387: iadd
    //   388: goto -> 398
    //   391: swap
    //   392: iconst_5
    //   393: ishl
    //   394: ior
    //   395: goto -> 717
    //   398: dup
    //   399: ldc 65534
    //   401: goto -> 134
    //   404: sipush #250
    //   407: iadd
    //   408: goto -> 295
    //   411: iadd
    //   412: goto -> 814
    //   415: pop
    //   416: goto -> 1150
    //   419: dup
    //   420: ifnonnull -> 1182
    //   423: goto -> 585
    //   426: dup
    //   427: goto -> 699
    //   430: ldc -1542387019
    //   432: goto -> 113
    //   435: lookupswitch default -> 614, 1118778687 -> 301, 1266374043 -> 589, 1299023643 -> 589, 1322176209 -> 674, 1835154725 -> 779
    //   484: ldc 1179342142
    //   486: goto -> 517
    //   489: swap
    //   490: dup
    //   491: invokevirtual length : ()I
    //   494: swap
    //   495: dup_x2
    //   496: pop
    //   497: goto -> 281
    //   500: bipush #74
    //   502: isub
    //   503: goto -> 910
    //   506: dup
    //   507: ldc 65024
    //   509: goto -> 1014
    //   512: ishl
    //   513: ior
    //   514: goto -> 754
    //   517: iadd
    //   518: goto -> 1358
    //   521: if_icmpge -> 206
    //   524: goto -> 415
    //   527: ixor
    //   528: goto -> 738
    //   531: iand
    //   532: bipush #6
    //   534: goto -> 643
    //   537: ldc 611533642
    //   539: goto -> 104
    //   542: pop
    //   543: goto -> 943
    //   546: ixor
    //   547: goto -> 841
    //   550: pop2
    //   551: invokevirtual toString : ()Ljava/lang/String;
    //   554: iconst_0
    //   555: ldc q
    //   557: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   560: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   563: astore #7
    //   565: iload #4
    //   567: goto -> 693
    //   570: goto -> 1307
    //   573: iand
    //   574: bipush #10
    //   576: goto -> 269
    //   579: dup
    //   580: ldc 65024
    //   582: goto -> 79
    //   585: pop
    //   586: goto -> 323
    //   589: aload_0
    //   590: aload #7
    //   592: aload #5
    //   594: aload #6
    //   596: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   599: goto -> 1182
    //   602: ldc -1222339567
    //   604: iand
    //   605: goto -> 143
    //   608: bipush #15
    //   610: ishr
    //   611: goto -> 1168
    //   614: new java/lang/UnsupportedOperationException
    //   617: dup
    //   618: ldc 'Unsupported handle type!'
    //   620: invokespecial <init> : (Ljava/lang/String;)V
    //   623: athrow
    //   624: ixor
    //   625: goto -> 954
    //   628: ldc 2128200603
    //   630: goto -> 1298
    //   633: dup
    //   634: ldc 65472
    //   636: goto -> 531
    //   639: ixor
    //   640: goto -> 1205
    //   643: ishr
    //   644: swap
    //   645: bipush #10
    //   647: goto -> 1001
    //   650: ldc_w 63488
    //   653: iand
    //   654: goto -> 1133
    //   657: if_icmpge -> 550
    //   660: goto -> 542
    //   663: dup2_x2
    //   664: pop2
    //   665: dup2_x2
    //   666: dup2_x1
    //   667: pop2
    //   668: invokevirtual setCharAt : (IC)V
    //   671: goto -> 354
    //   674: aload_0
    //   675: aload #7
    //   677: aload #5
    //   679: aload #6
    //   681: ldc q
    //   683: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   686: goto -> 1182
    //   689: isub
    //   690: goto -> 7
    //   693: ldc_w 1979397216
    //   696: goto -> 824
    //   699: dup2_x2
    //   700: pop2
    //   701: dup2_x2
    //   702: dup2_x1
    //   703: pop2
    //   704: invokevirtual setCharAt : (IC)V
    //   707: goto -> 139
    //   710: ishr
    //   711: swap
    //   712: bipush #7
    //   714: goto -> 120
    //   717: dup
    //   718: ldc_w 63488
    //   721: goto -> 252
    //   724: ishr
    //   725: swap
    //   726: iconst_3
    //   727: goto -> 1035
    //   730: isub
    //   731: goto -> 750
    //   734: isub
    //   735: goto -> 1139
    //   738: ldc_w 1641439758
    //   741: goto -> 1031
    //   744: ldc_w 772711780
    //   747: goto -> 527
    //   750: aaload
    //   751: goto -> 419
    //   754: i2c
    //   755: goto -> 426
    //   758: ldc_w -1073739968
    //   761: goto -> 265
    //   764: dup
    //   765: ldc_w 63488
    //   768: goto -> 900
    //   771: goto -> 1230
    //   774: ishl
    //   775: ior
    //   776: goto -> 500
    //   779: aload_0
    //   780: aload #7
    //   782: aload #6
    //   784: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   787: goto -> 1182
    //   790: iadd
    //   791: goto -> 1199
    //   794: ixor
    //   795: goto -> 1217
    //   798: iand
    //   799: goto -> 12
    //   802: iand
    //   803: iconst_2
    //   804: goto -> 1024
    //   807: ldc_w -1597724652
    //   810: iushr
    //   811: goto -> 57
    //   814: ldc_w 625976810
    //   817: goto -> 858
    //   820: iand
    //   821: goto -> 489
    //   824: isub
    //   825: goto -> 537
    //   828: sipush #137
    //   831: iadd
    //   832: goto -> 835
    //   835: bipush #122
    //   837: isub
    //   838: goto -> 1144
    //   841: ldc_w 1668488396
    //   844: goto -> 1226
    //   847: ior
    //   848: goto -> 758
    //   851: ishr
    //   852: swap
    //   853: bipush #7
    //   855: goto -> 314
    //   858: isub
    //   859: goto -> 74
    //   862: iconst_0
    //   863: goto -> 847
    //   866: ldc_w 156049884
    //   869: goto -> 730
    //   872: ldc_w 156049884
    //   875: goto -> 689
    //   878: ldc 568695212
    //   880: goto -> 1354
    //   883: ishl
    //   884: ior
    //   885: goto -> 1119
    //   888: ldc_w 1227641083
    //   891: goto -> 193
    //   894: iand
    //   895: bipush #13
    //   897: goto -> 724
    //   900: iand
    //   901: bipush #11
    //   903: goto -> 369
    //   906: pop
    //   907: goto -> 258
    //   910: i2c
    //   911: goto -> 1318
    //   914: ixor
    //   915: goto -> 866
    //   918: sipush #236
    //   921: isub
    //   922: goto -> 276
    //   925: bipush #97
    //   927: iadd
    //   928: goto -> 384
    //   931: ldc_w 772689438
    //   934: goto -> 1288
    //   937: ldc_w 1692037765
    //   940: goto -> 1101
    //   943: dup2
    //   944: invokevirtual charAt : (I)C
    //   947: goto -> 1062
    //   950: ixor
    //   951: goto -> 484
    //   954: ldc_w 341787211
    //   957: goto -> 33
    //   960: iand
    //   961: iconst_0
    //   962: goto -> 1343
    //   965: ishr
    //   966: swap
    //   967: bipush #15
    //   969: goto -> 883
    //   972: ishr
    //   973: swap
    //   974: bipush #7
    //   976: goto -> 47
    //   979: ldc 1924757938
    //   981: goto -> 375
    //   984: ior
    //   985: ishl
    //   986: goto -> 164
    //   989: getstatic q.nen : [Ljava/lang/invoke/MethodHandle;
    //   992: iload #10
    //   994: goto -> 628
    //   997: i2c
    //   998: goto -> 232
    //   1001: ishl
    //   1002: ior
    //   1003: goto -> 579
    //   1006: goto -> 489
    //   1009: ldc 829655878
    //   1011: goto -> 624
    //   1014: iand
    //   1015: bipush #9
    //   1017: goto -> 972
    //   1020: dup
    //   1021: goto -> 68
    //   1024: ishr
    //   1025: swap
    //   1026: bipush #14
    //   1028: goto -> 1244
    //   1031: isub
    //   1032: goto -> 435
    //   1035: ishl
    //   1036: ior
    //   1037: goto -> 506
    //   1040: astore_0
    //   1041: new java/lang/invoke/MutableCallSite
    //   1044: dup
    //   1045: aload_0
    //   1046: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1049: areturn
    //   1050: bipush #6
    //   1052: ishr
    //   1053: goto -> 170
    //   1056: bipush #7
    //   1058: ixor
    //   1059: goto -> 404
    //   1062: dup
    //   1063: goto -> 62
    //   1066: pop2
    //   1067: invokevirtual toString : ()Ljava/lang/String;
    //   1070: ldc q
    //   1072: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1075: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1078: astore #6
    //   1080: aload_3
    //   1081: iconst_3
    //   1082: aaload
    //   1083: checkcast java/lang/String
    //   1086: new java/lang/StringBuilder
    //   1089: dup
    //   1090: dup2_x1
    //   1091: pop2
    //   1092: invokespecial <init> : (Ljava/lang/String;)V
    //   1095: ldc_w -1192409702
    //   1098: goto -> 937
    //   1101: iadd
    //   1102: goto -> 862
    //   1105: pop
    //   1106: goto -> 236
    //   1109: dup2
    //   1110: goto -> 657
    //   1113: bipush #32
    //   1115: ixor
    //   1116: goto -> 1211
    //   1119: dup
    //   1120: ldc_w 57344
    //   1123: goto -> 894
    //   1126: ldc_w -1684647613
    //   1129: imul
    //   1130: goto -> 90
    //   1133: bipush #11
    //   1135: ishr
    //   1136: goto -> 391
    //   1139: ldc 634573343
    //   1141: goto -> 950
    //   1144: dup
    //   1145: ldc 65024
    //   1147: goto -> 363
    //   1150: dup2
    //   1151: invokevirtual charAt : (I)C
    //   1154: goto -> 1020
    //   1157: isub
    //   1158: goto -> 979
    //   1161: sipush #131
    //   1164: iadd
    //   1165: goto -> 828
    //   1168: swap
    //   1169: iconst_1
    //   1170: ishl
    //   1171: ior
    //   1172: goto -> 1113
    //   1175: ldc_w 268437513
    //   1178: iand
    //   1179: goto -> 291
    //   1182: dup
    //   1183: getstatic q.nen : [Ljava/lang/invoke/MethodHandle;
    //   1186: swap
    //   1187: iload #10
    //   1189: goto -> 85
    //   1192: goto -> 12
    //   1195: iadd
    //   1196: goto -> 878
    //   1199: ldc_w 669711472
    //   1202: goto -> 1157
    //   1205: ldc_w 341787211
    //   1208: goto -> 794
    //   1211: bipush #29
    //   1213: iadd
    //   1214: goto -> 98
    //   1217: ldc 1542753598
    //   1219: goto -> 1350
    //   1222: isub
    //   1223: goto -> 108
    //   1226: ixor
    //   1227: goto -> 744
    //   1230: aload_3
    //   1231: iconst_4
    //   1232: aaload
    //   1233: checkcast java/lang/Integer
    //   1236: invokevirtual intValue : ()I
    //   1239: istore #10
    //   1241: goto -> 989
    //   1244: ishl
    //   1245: ior
    //   1246: goto -> 633
    //   1249: dup2
    //   1250: goto -> 1269
    //   1253: iadd
    //   1254: goto -> 1006
    //   1257: ldc_w 1382123692
    //   1260: goto -> 411
    //   1263: bipush #13
    //   1265: iadd
    //   1266: goto -> 41
    //   1269: if_icmpge -> 1066
    //   1272: goto -> 906
    //   1275: ldc_w -334572665
    //   1278: dup_x1
    //   1279: goto -> 379
    //   1282: ldc_w -1358491793
    //   1285: goto -> 197
    //   1288: ixor
    //   1289: goto -> 1257
    //   1292: ishr
    //   1293: swap
    //   1294: iconst_5
    //   1295: goto -> 23
    //   1298: isub
    //   1299: goto -> 201
    //   1302: iconst_0
    //   1303: ior
    //   1304: goto -> 1175
    //   1307: swap
    //   1308: dup
    //   1309: invokevirtual length : ()I
    //   1312: swap
    //   1313: dup_x2
    //   1314: pop
    //   1315: goto -> 1109
    //   1318: dup
    //   1319: goto -> 241
    //   1322: ixor
    //   1323: goto -> 129
    //   1326: ixor
    //   1327: goto -> 1009
    //   1330: dup
    //   1331: ldc_w 65535
    //   1334: goto -> 960
    //   1337: ldc_w 452659801
    //   1340: goto -> 1126
    //   1343: ishr
    //   1344: swap
    //   1345: bipush #16
    //   1347: goto -> 774
    //   1350: iadd
    //   1351: goto -> 154
    //   1354: ixor
    //   1355: goto -> 872
    //   1358: ldc_w 669711472
    //   1361: goto -> 1222
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 505
    //   3: sipush #210
    //   6: isub
    //   7: goto -> 661
    //   10: sipush #145
    //   13: goto -> 501
    //   16: ldc_w 828065748
    //   19: goto -> 289
    //   22: ixor
    //   23: goto -> 1094
    //   26: iadd
    //   27: goto -> 230
    //   30: sipush #244
    //   33: goto -> 36
    //   36: isub
    //   37: goto -> 947
    //   40: swap
    //   41: iconst_5
    //   42: ishl
    //   43: goto -> 592
    //   46: swap
    //   47: dup
    //   48: invokevirtual length : ()I
    //   51: swap
    //   52: dup_x2
    //   53: pop
    //   54: goto -> 739
    //   57: iadd
    //   58: goto -> 927
    //   61: ishr
    //   62: swap
    //   63: bipush #12
    //   65: goto -> 951
    //   68: ldc_w 216127298
    //   71: goto -> 577
    //   74: ishl
    //   75: ior
    //   76: goto -> 762
    //   79: ldc_w 1234961425
    //   82: goto -> 1202
    //   85: ldc_w 92994618
    //   88: goto -> 1112
    //   91: dup2
    //   92: invokevirtual charAt : (I)C
    //   95: goto -> 417
    //   98: iand
    //   99: iconst_2
    //   100: goto -> 256
    //   103: ixor
    //   104: goto -> 923
    //   107: ldc_w 532353636
    //   110: goto -> 604
    //   113: ishl
    //   114: goto -> 779
    //   117: pop
    //   118: goto -> 543
    //   121: lookupswitch default -> 527, 646590097 -> 1145, 1161827181 -> 562, 1359884773 -> 1071, 1366184639 -> 917
    //   164: iadd
    //   165: goto -> 572
    //   168: aload_3
    //   169: iconst_0
    //   170: aaload
    //   171: checkcast java/lang/Integer
    //   174: invokevirtual intValue : ()I
    //   177: istore #4
    //   179: aload_3
    //   180: iconst_1
    //   181: aaload
    //   182: checkcast java/lang/String
    //   185: new java/lang/StringBuilder
    //   188: dup
    //   189: dup2_x1
    //   190: pop2
    //   191: invokespecial <init> : (Ljava/lang/String;)V
    //   194: ldc_w 1445018801
    //   197: goto -> 1238
    //   200: isub
    //   201: goto -> 1348
    //   204: sipush #236
    //   207: goto -> 1116
    //   210: ldc_w 957615402
    //   213: goto -> 703
    //   216: dup
    //   217: goto -> 1086
    //   220: iadd
    //   221: goto -> 1151
    //   224: ldc_w 322796103
    //   227: goto -> 665
    //   230: ldc_w 1850321983
    //   233: goto -> 220
    //   236: ior
    //   237: goto -> 309
    //   240: ldc_w 1585116034
    //   243: goto -> 943
    //   246: pop
    //   247: goto -> 732
    //   250: iand
    //   251: bipush #13
    //   253: goto -> 1059
    //   256: ishr
    //   257: swap
    //   258: bipush #14
    //   260: goto -> 888
    //   263: ishl
    //   264: ior
    //   265: goto -> 555
    //   268: ldc_w 1052889278
    //   271: goto -> 657
    //   274: dup2
    //   275: if_icmpge -> 1254
    //   278: goto -> 246
    //   281: ixor
    //   282: goto -> 1318
    //   285: isub
    //   286: goto -> 874
    //   289: isub
    //   290: goto -> 1178
    //   293: ldc_w 39948992
    //   296: goto -> 787
    //   299: ldc_w 1585116034
    //   302: goto -> 1026
    //   305: ixor
    //   306: goto -> 581
    //   309: bipush #27
    //   311: goto -> 200
    //   314: ldc_w 315875716
    //   317: goto -> 1299
    //   320: i2c
    //   321: goto -> 1030
    //   324: iload #11
    //   326: ifeq -> 864
    //   329: goto -> 1137
    //   332: pop
    //   333: goto -> 1188
    //   336: iand
    //   337: goto -> 344
    //   340: iadd
    //   341: goto -> 512
    //   344: bipush #11
    //   346: goto -> 669
    //   349: ldc_w 63488
    //   352: iand
    //   353: goto -> 1053
    //   356: ldc_w 65408
    //   359: goto -> 403
    //   362: bipush #94
    //   364: goto -> 466
    //   367: iand
    //   368: iconst_3
    //   369: goto -> 470
    //   372: ixor
    //   373: goto -> 210
    //   376: pop2
    //   377: invokevirtual toString : ()Ljava/lang/String;
    //   380: astore #5
    //   382: aload_3
    //   383: iconst_2
    //   384: aaload
    //   385: checkcast java/lang/String
    //   388: new java/lang/StringBuilder
    //   391: dup
    //   392: dup2_x1
    //   393: pop2
    //   394: invokespecial <init> : (Ljava/lang/String;)V
    //   397: ldc_w -527669965
    //   400: goto -> 1220
    //   403: iand
    //   404: goto -> 1157
    //   407: astore_0
    //   408: new java/lang/invoke/MutableCallSite
    //   411: dup
    //   412: aload_0
    //   413: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   416: areturn
    //   417: dup
    //   418: goto -> 349
    //   421: ixor
    //   422: goto -> 1140
    //   425: dup
    //   426: ldc_w 57344
    //   429: goto -> 250
    //   432: if_icmpge -> 968
    //   435: goto -> 1016
    //   438: dup
    //   439: ixor
    //   440: goto -> 596
    //   443: sipush #207
    //   446: ixor
    //   447: goto -> 630
    //   450: sipush #213
    //   453: ixor
    //   454: goto -> 443
    //   457: iand
    //   458: iconst_4
    //   459: goto -> 61
    //   462: ixor
    //   463: goto -> 121
    //   466: iadd
    //   467: goto -> 1162
    //   470: ishr
    //   471: swap
    //   472: bipush #13
    //   474: goto -> 1197
    //   477: ishr
    //   478: swap
    //   479: bipush #9
    //   481: goto -> 74
    //   484: ixor
    //   485: goto -> 10
    //   488: goto -> 168
    //   491: bipush #12
    //   493: iadd
    //   494: goto -> 624
    //   497: ixor
    //   498: goto -> 651
    //   501: isub
    //   502: goto -> 362
    //   505: goto -> 707
    //   508: ior
    //   509: goto -> 1206
    //   512: i2c
    //   513: goto -> 964
    //   516: ishr
    //   517: swap
    //   518: bipush #9
    //   520: goto -> 1344
    //   523: ixor
    //   524: goto -> 68
    //   527: new java/lang/UnsupportedOperationException
    //   530: dup
    //   531: ldc 'Unsupported handle type!'
    //   533: invokespecial <init> : (Ljava/lang/String;)V
    //   536: athrow
    //   537: ldc_w -1342177684
    //   540: goto -> 103
    //   543: ldc_w -1899041780
    //   546: goto -> 549
    //   549: ldc_w -1355736479
    //   552: goto -> 1049
    //   555: dup
    //   556: ldc_w 65408
    //   559: goto -> 645
    //   562: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   565: goto -> 324
    //   568: iadd
    //   569: goto -> 852
    //   572: bipush #111
    //   574: goto -> 497
    //   577: isub
    //   578: goto -> 79
    //   581: swap
    //   582: dup
    //   583: invokevirtual length : ()I
    //   586: swap
    //   587: dup_x2
    //   588: pop
    //   589: goto -> 274
    //   592: ior
    //   593: goto -> 1314
    //   596: isub
    //   597: goto -> 614
    //   600: iadd
    //   601: goto -> 1010
    //   604: isub
    //   605: goto -> 1248
    //   608: ldc_w 1052889278
    //   611: goto -> 568
    //   614: iconst_0
    //   615: goto -> 848
    //   618: bipush #40
    //   620: iadd
    //   621: goto -> 3
    //   624: sipush #129
    //   627: goto -> 285
    //   630: dup
    //   631: ldc_w 65520
    //   634: goto -> 457
    //   637: getstatic q.nen : [Ljava/lang/invoke/MethodHandle;
    //   640: iload #10
    //   642: goto -> 299
    //   645: iand
    //   646: bipush #7
    //   648: goto -> 477
    //   651: sipush #165
    //   654: goto -> 1228
    //   657: iadd
    //   658: goto -> 224
    //   661: i2c
    //   662: goto -> 801
    //   665: iadd
    //   666: goto -> 1106
    //   669: ishr
    //   670: swap
    //   671: iconst_5
    //   672: goto -> 113
    //   675: sipush #164
    //   678: goto -> 484
    //   681: dup2_x2
    //   682: pop2
    //   683: dup2_x2
    //   684: dup2_x1
    //   685: pop2
    //   686: invokevirtual setCharAt : (IC)V
    //   689: goto -> 117
    //   692: iand
    //   693: goto -> 904
    //   696: dup
    //   697: ldc_w 65528
    //   700: goto -> 367
    //   703: ixor
    //   704: goto -> 1232
    //   707: iconst_0
    //   708: istore #11
    //   710: aload_3
    //   711: iconst_4
    //   712: aaload
    //   713: checkcast java/lang/Integer
    //   716: invokevirtual intValue : ()I
    //   719: istore #10
    //   721: goto -> 637
    //   724: pop
    //   725: goto -> 773
    //   728: ishl
    //   729: goto -> 236
    //   732: dup2
    //   733: invokevirtual charAt : (I)C
    //   736: goto -> 491
    //   739: dup2
    //   740: goto -> 432
    //   743: ldc_w 1612713995
    //   746: goto -> 909
    //   749: ldc_w 721225091
    //   752: iand
    //   753: goto -> 1042
    //   756: sipush #226
    //   759: goto -> 840
    //   762: sipush #152
    //   765: iadd
    //   766: goto -> 937
    //   769: iadd
    //   770: goto -> 1194
    //   773: ldc_w 445629124
    //   776: goto -> 1100
    //   779: ior
    //   780: goto -> 844
    //   783: ixor
    //   784: goto -> 1120
    //   787: iand
    //   788: goto -> 46
    //   791: ixor
    //   792: goto -> 1303
    //   795: ldc_w 1507336546
    //   798: goto -> 372
    //   801: dup
    //   802: dup2_x2
    //   803: pop2
    //   804: dup2_x2
    //   805: dup2_x1
    //   806: pop2
    //   807: invokevirtual setCharAt : (IC)V
    //   810: goto -> 332
    //   813: aload_2
    //   814: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   817: goto -> 407
    //   820: isub
    //   821: goto -> 16
    //   824: bipush #76
    //   826: goto -> 1224
    //   829: dup2
    //   830: invokevirtual charAt : (I)C
    //   833: goto -> 450
    //   836: ixor
    //   837: goto -> 85
    //   840: iadd
    //   841: goto -> 320
    //   844: dup
    //   845: goto -> 356
    //   848: ior
    //   849: goto -> 293
    //   852: ldc_w 322796103
    //   855: goto -> 26
    //   858: ldc_w 263297183
    //   861: goto -> 956
    //   864: dup
    //   865: getstatic q.nen : [Ljava/lang/invoke/MethodHandle;
    //   868: swap
    //   869: iload #10
    //   871: goto -> 240
    //   874: bipush #122
    //   876: goto -> 960
    //   879: ldc 65472
    //   881: goto -> 692
    //   884: pop
    //   885: goto -> 488
    //   888: ishl
    //   889: ior
    //   890: goto -> 618
    //   893: aaload
    //   894: goto -> 1167
    //   897: iadd
    //   898: goto -> 901
    //   901: goto -> 1303
    //   904: bipush #6
    //   906: goto -> 1126
    //   909: iand
    //   910: goto -> 769
    //   913: isub
    //   914: goto -> 1080
    //   917: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   920: goto -> 324
    //   923: iadd
    //   924: goto -> 1077
    //   927: ldc_w 126071326
    //   930: goto -> 1184
    //   933: ior
    //   934: goto -> 824
    //   937: dup
    //   938: ldc 65532
    //   940: goto -> 98
    //   943: iadd
    //   944: goto -> 608
    //   947: dup
    //   948: goto -> 1324
    //   951: ishl
    //   952: ior
    //   953: goto -> 696
    //   956: iadd
    //   957: goto -> 1065
    //   960: isub
    //   961: goto -> 675
    //   964: dup
    //   965: goto -> 681
    //   968: pop2
    //   969: invokevirtual toString : ()Ljava/lang/String;
    //   972: iconst_0
    //   973: ldc q
    //   975: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   978: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   981: astore #6
    //   983: aload_3
    //   984: iconst_3
    //   985: aaload
    //   986: checkcast java/lang/String
    //   989: new java/lang/StringBuilder
    //   992: dup
    //   993: dup2_x1
    //   994: pop2
    //   995: invokespecial <init> : (Ljava/lang/String;)V
    //   998: ldc_w 1812973827
    //   1001: goto -> 216
    //   1004: ldc_w 1507336546
    //   1007: goto -> 281
    //   1010: ldc_w 1293805369
    //   1013: goto -> 791
    //   1016: pop
    //   1017: goto -> 91
    //   1020: ldc_w 92994618
    //   1023: goto -> 421
    //   1026: iadd
    //   1027: goto -> 268
    //   1030: dup
    //   1031: dup2_x2
    //   1032: pop2
    //   1033: dup2_x2
    //   1034: dup2_x1
    //   1035: pop2
    //   1036: invokevirtual setCharAt : (IC)V
    //   1039: goto -> 724
    //   1042: ldc_w 717816064
    //   1045: ixor
    //   1046: goto -> 897
    //   1049: ior
    //   1050: goto -> 537
    //   1053: bipush #11
    //   1055: ishr
    //   1056: goto -> 40
    //   1059: ishr
    //   1060: swap
    //   1061: iconst_3
    //   1062: goto -> 263
    //   1065: ldc_w 856997934
    //   1068: goto -> 462
    //   1071: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1074: goto -> 324
    //   1077: goto -> 46
    //   1080: ldc_w 1234961425
    //   1083: goto -> 836
    //   1086: isub
    //   1087: goto -> 1336
    //   1090: pop
    //   1091: goto -> 829
    //   1094: ldc_w 306347904
    //   1097: goto -> 1295
    //   1100: ldc_w 442003173
    //   1103: goto -> 508
    //   1106: ldc_w 1850321983
    //   1109: goto -> 57
    //   1112: ixor
    //   1113: goto -> 893
    //   1116: iadd
    //   1117: goto -> 30
    //   1120: ldc_w 1684106956
    //   1123: goto -> 820
    //   1126: ishr
    //   1127: swap
    //   1128: bipush #10
    //   1130: goto -> 728
    //   1133: ixor
    //   1134: goto -> 204
    //   1137: goto -> 813
    //   1140: swap
    //   1141: aastore
    //   1142: goto -> 813
    //   1145: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1148: goto -> 324
    //   1151: ldc_w 126071326
    //   1154: goto -> 1244
    //   1157: bipush #7
    //   1159: goto -> 516
    //   1162: bipush #44
    //   1164: goto -> 164
    //   1167: dup
    //   1168: ifnonnull -> 324
    //   1171: goto -> 884
    //   1174: dup2
    //   1175: goto -> 1283
    //   1178: ldc_w 401574352
    //   1181: goto -> 1340
    //   1184: isub
    //   1185: goto -> 795
    //   1188: ldc_w 1791576925
    //   1191: goto -> 749
    //   1194: goto -> 581
    //   1197: ishl
    //   1198: ior
    //   1199: goto -> 425
    //   1202: ixor
    //   1203: goto -> 1020
    //   1206: iconst_0
    //   1207: goto -> 1210
    //   1210: ior
    //   1211: goto -> 743
    //   1214: ldc_w 1022328512
    //   1217: goto -> 22
    //   1220: dup
    //   1221: goto -> 438
    //   1224: ixor
    //   1225: goto -> 1330
    //   1228: ixor
    //   1229: goto -> 756
    //   1232: ldc_w 216127298
    //   1235: goto -> 913
    //   1238: ldc_w -151213432
    //   1241: goto -> 600
    //   1244: isub
    //   1245: goto -> 1004
    //   1248: ldc_w 1157164265
    //   1251: goto -> 783
    //   1254: pop2
    //   1255: invokevirtual toString : ()Ljava/lang/String;
    //   1258: ldc q
    //   1260: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1263: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1266: invokevirtual returnType : ()Ljava/lang/Class;
    //   1269: astore #7
    //   1271: aload_0
    //   1272: aload #6
    //   1274: aload #5
    //   1276: aload #7
    //   1278: iload #4
    //   1280: goto -> 1214
    //   1283: if_icmpge -> 376
    //   1286: goto -> 1090
    //   1289: nop
    //   1290: nop
    //   1291: nop
    //   1292: nop
    //   1293: nop
    //   1294: athrow
    //   1295: isub
    //   1296: goto -> 314
    //   1299: isub
    //   1300: goto -> 107
    //   1303: swap
    //   1304: dup
    //   1305: invokevirtual length : ()I
    //   1308: swap
    //   1309: dup_x2
    //   1310: pop
    //   1311: goto -> 1174
    //   1314: dup
    //   1315: goto -> 879
    //   1318: ldc_w 957615402
    //   1321: goto -> 523
    //   1324: ldc_w 63488
    //   1327: goto -> 336
    //   1330: sipush #143
    //   1333: goto -> 340
    //   1336: iconst_0
    //   1337: goto -> 305
    //   1340: ixor
    //   1341: goto -> 858
    //   1344: ishl
    //   1345: goto -> 933
    //   1348: bipush #38
    //   1350: goto -> 1133
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\q.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */