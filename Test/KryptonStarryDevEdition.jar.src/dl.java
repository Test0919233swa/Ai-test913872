import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum dl {
  q, pj;
  
  public static final MethodHandle[] ims;
  
  static {
    // Byte code:
    //   0: ldc 2006226852
    //   2: dup
    //   3: ior
    //   4: ldc 2006226859
    //   6: ixor
    //   7: anewarray java/lang/invoke/MethodHandle
    //   10: putstatic dl.ims : [Ljava/lang/invoke/MethodHandle;
    //   13: goto -> 189
    //   16: pop2
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   22: iconst_0
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   28: checkcast dl
    //   31: putstatic dl.q : Ldl;
    //   34: ldc -686874716
    //   36: ldc -327368789
    //   38: dup_x1
    //   39: isub
    //   40: iadd
    //   41: iconst_0
    //   42: ior
    //   43: ldc 537919552
    //   45: iand
    //   46: ldc '͸Ξπά΢άΜζ'
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   53: checkcast java/lang/StringBuilder
    //   56: goto -> 110
    //   59: pop2
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   65: iconst_1
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   71: checkcast dl
    //   74: putstatic dl.pj : Ldl;
    //   77: <illegal opcode> JNT : ()[Ldl;
    //   82: checkcast [Ldl;
    //   85: putstatic dl.bk : [Ldl;
    //   88: return
    //   89: ldc 1075097172
    //   91: ldc -1475068237
    //   93: isub
    //   94: ldc -1744801887
    //   96: ixor
    //   97: ldc 'ᇋ᪋ᯋ᷋᳋᲋ᯋᰋᡋ'
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   104: checkcast java/lang/StringBuilder
    //   107: goto -> 192
    //   110: swap
    //   111: ldc 829331954
    //   113: ldc -1329873609
    //   115: dup2
    //   116: ishl
    //   117: iand
    //   118: iadd
    //   119: bipush #8
    //   121: ior
    //   122: ldc 503333389
    //   124: iand
    //   125: dup2
    //   126: if_icmpge -> 59
    //   129: pop
    //   130: dup2
    //   131: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   136: sipush #235
    //   139: isub
    //   140: bipush #45
    //   142: isub
    //   143: dup
    //   144: ldc 65534
    //   146: iand
    //   147: iconst_1
    //   148: ishr
    //   149: swap
    //   150: bipush #15
    //   152: ishl
    //   153: ior
    //   154: bipush #36
    //   156: isub
    //   157: sipush #189
    //   160: isub
    //   161: i2c
    //   162: dup
    //   163: dup2_x2
    //   164: pop2
    //   165: dup2_x2
    //   166: dup2_x1
    //   167: pop2
    //   168: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   173: pop
    //   174: ldc 1667570497
    //   176: ldc 1690987499
    //   178: ishr
    //   179: iconst_0
    //   180: ior
    //   181: ldc -558723003
    //   183: iand
    //   184: iadd
    //   185: swap
    //   186: goto -> 110
    //   189: goto -> 89
    //   192: swap
    //   193: ldc 603003523
    //   195: ldc -1161621510
    //   197: iadd
    //   198: iconst_0
    //   199: ior
    //   200: ldc 607497
    //   202: iand
    //   203: dup2
    //   204: if_icmpge -> 16
    //   207: pop
    //   208: dup2
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   214: sipush #201
    //   217: iadd
    //   218: sipush #239
    //   221: ixor
    //   222: sipush #209
    //   225: isub
    //   226: bipush #22
    //   228: iadd
    //   229: dup
    //   230: ldc 65472
    //   232: iand
    //   233: bipush #6
    //   235: ishr
    //   236: swap
    //   237: bipush #10
    //   239: ishl
    //   240: ior
    //   241: i2c
    //   242: dup
    //   243: dup2_x2
    //   244: pop2
    //   245: dup2_x2
    //   246: dup2_x1
    //   247: pop2
    //   248: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   253: pop
    //   254: ldc 993319710
    //   256: dup
    //   257: ldc 1989471572
    //   259: iand
    //   260: imul
    //   261: iconst_1
    //   262: ior
    //   263: ldc -1051438589
    //   265: iand
    //   266: iadd
    //   267: swap
    //   268: goto -> 192
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1051
    //   3: ishl
    //   4: ior
    //   5: goto -> 1091
    //   8: aload_0
    //   9: aload #7
    //   11: aload #5
    //   13: aload #6
    //   15: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   18: goto -> 850
    //   21: aload_0
    //   22: aload #7
    //   24: aload #5
    //   26: aload #6
    //   28: ldc dl
    //   30: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   33: goto -> 850
    //   36: iconst_5
    //   37: ishr
    //   38: goto -> 734
    //   41: bipush #48
    //   43: ixor
    //   44: goto -> 910
    //   47: ishl
    //   48: ior
    //   49: goto -> 67
    //   52: swap
    //   53: dup
    //   54: invokevirtual length : ()I
    //   57: swap
    //   58: dup_x2
    //   59: pop
    //   60: goto -> 73
    //   63: ixor
    //   64: goto -> 77
    //   67: dup
    //   68: ldc 65528
    //   70: goto -> 177
    //   73: dup2
    //   74: goto -> 155
    //   77: swap
    //   78: dup
    //   79: invokevirtual length : ()I
    //   82: swap
    //   83: dup_x2
    //   84: pop
    //   85: goto -> 97
    //   88: isub
    //   89: goto -> 931
    //   92: iconst_1
    //   93: ior
    //   94: goto -> 477
    //   97: dup2
    //   98: goto -> 694
    //   101: ior
    //   102: goto -> 762
    //   105: ishr
    //   106: swap
    //   107: iconst_1
    //   108: goto -> 819
    //   111: sipush #148
    //   114: goto -> 897
    //   117: iadd
    //   118: goto -> 599
    //   121: ldc 571375456
    //   123: goto -> 196
    //   126: ishl
    //   127: goto -> 188
    //   130: iand
    //   131: goto -> 1098
    //   134: aload_0
    //   135: aload #7
    //   137: aload #5
    //   139: aload #6
    //   141: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   144: goto -> 850
    //   147: isub
    //   148: goto -> 680
    //   151: iadd
    //   152: goto -> 527
    //   155: if_icmpge -> 286
    //   158: goto -> 1207
    //   161: ixor
    //   162: goto -> 313
    //   165: ixor
    //   166: goto -> 742
    //   169: isub
    //   170: goto -> 1015
    //   173: pop
    //   174: goto -> 629
    //   177: iand
    //   178: iconst_3
    //   179: goto -> 868
    //   182: dup
    //   183: ldc 32768
    //   185: goto -> 925
    //   188: ior
    //   189: goto -> 318
    //   192: isub
    //   193: goto -> 522
    //   196: ixor
    //   197: goto -> 1144
    //   200: aload_3
    //   201: iconst_4
    //   202: aaload
    //   203: checkcast java/lang/Integer
    //   206: invokevirtual intValue : ()I
    //   209: istore #10
    //   211: goto -> 1027
    //   214: i2c
    //   215: goto -> 1156
    //   218: pop
    //   219: goto -> 828
    //   222: ldc 63488
    //   224: goto -> 1122
    //   227: iconst_0
    //   228: goto -> 1320
    //   231: ldc 90168738
    //   233: goto -> 1301
    //   236: iadd
    //   237: goto -> 994
    //   240: iadd
    //   241: goto -> 705
    //   244: pop2
    //   245: invokevirtual toString : ()Ljava/lang/String;
    //   248: astore #5
    //   250: aload_3
    //   251: iconst_2
    //   252: aaload
    //   253: checkcast java/lang/String
    //   256: new java/lang/StringBuilder
    //   259: dup
    //   260: dup2_x1
    //   261: pop2
    //   262: invokespecial <init> : (Ljava/lang/String;)V
    //   265: ldc 1508889406
    //   267: goto -> 747
    //   270: ior
    //   271: goto -> 809
    //   274: ldc 303620836
    //   276: goto -> 151
    //   279: aload_2
    //   280: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   283: goto -> 1168
    //   286: pop2
    //   287: invokevirtual toString : ()Ljava/lang/String;
    //   290: iconst_0
    //   291: ldc dl
    //   293: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   296: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   299: astore #7
    //   301: iload #4
    //   303: goto -> 1035
    //   306: dup
    //   307: ifnonnull -> 850
    //   310: goto -> 498
    //   313: ldc 1356775779
    //   315: goto -> 147
    //   318: bipush #39
    //   320: goto -> 236
    //   323: ishl
    //   324: goto -> 834
    //   327: aaload
    //   328: goto -> 306
    //   331: ldc 1967000277
    //   333: goto -> 1064
    //   336: isub
    //   337: goto -> 887
    //   340: ldc 65528
    //   342: goto -> 130
    //   345: iconst_1
    //   346: goto -> 270
    //   349: ishr
    //   350: swap
    //   351: bipush #13
    //   353: goto -> 550
    //   356: ldc 571375456
    //   358: goto -> 542
    //   361: ldc 808102401
    //   363: goto -> 893
    //   366: ldc 1514491700
    //   368: goto -> 967
    //   371: dup2
    //   372: invokevirtual charAt : (I)C
    //   375: goto -> 1054
    //   378: sipush #252
    //   381: goto -> 784
    //   384: ldc 1060748918
    //   386: goto -> 117
    //   389: dup2
    //   390: goto -> 1068
    //   393: ldc 473425035
    //   395: goto -> 838
    //   398: bipush #60
    //   400: goto -> 88
    //   403: ishl
    //   404: goto -> 824
    //   407: sipush #149
    //   410: goto -> 1060
    //   413: sipush #168
    //   416: ixor
    //   417: goto -> 1011
    //   420: lookupswitch default -> 604, 253706263 -> 914, 299623191 -> 134, 1598959785 -> 8, 1929970048 -> 21, 2016129228 -> 8
    //   472: ldc 143192107
    //   474: goto -> 864
    //   477: ldc 1709544041
    //   479: iand
    //   480: goto -> 1297
    //   483: dup2_x2
    //   484: pop2
    //   485: dup2_x2
    //   486: dup2_x1
    //   487: pop2
    //   488: invokevirtual setCharAt : (IC)V
    //   491: goto -> 173
    //   494: ior
    //   495: goto -> 642
    //   498: pop
    //   499: goto -> 1211
    //   502: dup
    //   503: dup2_x2
    //   504: pop2
    //   505: dup2_x2
    //   506: dup2_x1
    //   507: pop2
    //   508: invokevirtual setCharAt : (IC)V
    //   511: goto -> 1316
    //   514: dup
    //   515: goto -> 483
    //   518: ixor
    //   519: goto -> 532
    //   522: ldc 1842987253
    //   524: goto -> 708
    //   527: ldc 859354338
    //   529: goto -> 638
    //   532: dup
    //   533: goto -> 1150
    //   536: ishr
    //   537: swap
    //   538: iconst_5
    //   539: goto -> 126
    //   542: ixor
    //   543: goto -> 881
    //   546: ixor
    //   547: goto -> 767
    //   550: ishl
    //   551: goto -> 101
    //   554: bipush #47
    //   556: goto -> 726
    //   559: ldc 90168738
    //   561: goto -> 192
    //   564: ldc -1116399530
    //   566: goto -> 546
    //   569: iand
    //   570: iconst_0
    //   571: goto -> 998
    //   574: dup2
    //   575: invokevirtual charAt : (I)C
    //   578: goto -> 1193
    //   581: ldc 1842987253
    //   583: goto -> 953
    //   586: ior
    //   587: goto -> 554
    //   590: iand
    //   591: goto -> 860
    //   594: ldc 217198178
    //   596: goto -> 801
    //   599: ldc 2064642629
    //   601: goto -> 1197
    //   604: new java/lang/UnsupportedOperationException
    //   607: dup
    //   608: ldc 'Unsupported handle type!'
    //   610: invokespecial <init> : (Ljava/lang/String;)V
    //   613: athrow
    //   614: isub
    //   615: goto -> 948
    //   618: ishr
    //   619: swap
    //   620: bipush #10
    //   622: goto -> 906
    //   625: ixor
    //   626: goto -> 111
    //   629: ldc -210045485
    //   631: goto -> 962
    //   634: pop
    //   635: goto -> 574
    //   638: iadd
    //   639: goto -> 1110
    //   642: ldc 134284432
    //   644: goto -> 805
    //   647: iand
    //   648: goto -> 227
    //   651: bipush #35
    //   653: ixor
    //   654: goto -> 1201
    //   657: ldc 1998964049
    //   659: ishl
    //   660: goto -> 1305
    //   663: dup
    //   664: goto -> 937
    //   667: i2c
    //   668: goto -> 502
    //   671: ldc 1881748497
    //   673: goto -> 165
    //   676: isub
    //   677: goto -> 942
    //   680: ldc 1254489973
    //   682: goto -> 336
    //   685: ldc 1252913477
    //   687: goto -> 403
    //   690: iadd
    //   691: goto -> 274
    //   694: if_icmpge -> 244
    //   697: goto -> 634
    //   700: ldc 473425035
    //   702: goto -> 1243
    //   705: goto -> 767
    //   708: isub
    //   709: goto -> 393
    //   712: iushr
    //   713: goto -> 1116
    //   716: dup
    //   717: ldc 32768
    //   719: goto -> 778
    //   722: ixor
    //   723: goto -> 989
    //   726: isub
    //   727: goto -> 875
    //   730: iadd
    //   731: goto -> 1021
    //   734: swap
    //   735: bipush #11
    //   737: ishl
    //   738: ior
    //   739: goto -> 979
    //   742: ldc 1356775779
    //   744: goto -> 614
    //   747: ldc_w -459617432
    //   750: goto -> 1140
    //   753: ldc_w 1610629669
    //   756: goto -> 1085
    //   759: goto -> 77
    //   762: bipush #53
    //   764: goto -> 1047
    //   767: swap
    //   768: dup
    //   769: invokevirtual length : ()I
    //   772: swap
    //   773: dup_x2
    //   774: pop
    //   775: goto -> 389
    //   778: iand
    //   779: bipush #15
    //   781: goto -> 1126
    //   784: isub
    //   785: goto -> 214
    //   788: sipush #146
    //   791: goto -> 676
    //   794: dup2
    //   795: invokevirtual charAt : (I)C
    //   798: goto -> 41
    //   801: ixor
    //   802: goto -> 384
    //   805: iand
    //   806: goto -> 52
    //   809: ldc_w -1608773111
    //   812: goto -> 590
    //   815: ixor
    //   816: goto -> 331
    //   819: ishl
    //   820: ior
    //   821: goto -> 413
    //   824: iconst_0
    //   825: goto -> 494
    //   828: ldc_w 801768182
    //   831: goto -> 361
    //   834: ior
    //   835: goto -> 378
    //   838: ixor
    //   839: goto -> 671
    //   842: ixor
    //   843: goto -> 240
    //   846: iand
    //   847: goto -> 1074
    //   850: dup
    //   851: getstatic dl.ims : [Ljava/lang/invoke/MethodHandle;
    //   854: swap
    //   855: iload #10
    //   857: goto -> 356
    //   860: iadd
    //   861: goto -> 1313
    //   864: isub
    //   865: goto -> 901
    //   868: ishr
    //   869: swap
    //   870: bipush #13
    //   872: goto -> 3
    //   875: sipush #247
    //   878: goto -> 169
    //   881: ldc_w 158961122
    //   884: goto -> 1309
    //   887: ldc_w 113303079
    //   890: goto -> 971
    //   893: ixor
    //   894: goto -> 345
    //   897: iadd
    //   898: goto -> 1188
    //   901: swap
    //   902: aastore
    //   903: goto -> 279
    //   906: ishl
    //   907: goto -> 586
    //   910: dup
    //   911: goto -> 222
    //   914: aload_0
    //   915: aload #7
    //   917: aload #6
    //   919: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   922: goto -> 850
    //   925: iand
    //   926: bipush #15
    //   928: goto -> 105
    //   931: sipush #157
    //   934: goto -> 1106
    //   937: ldc 65472
    //   939: goto -> 846
    //   942: sipush #128
    //   945: goto -> 518
    //   948: ldc 1254489973
    //   950: goto -> 1136
    //   953: isub
    //   954: goto -> 700
    //   957: bipush #11
    //   959: goto -> 536
    //   962: dup
    //   963: ixor
    //   964: goto -> 92
    //   967: iadd
    //   968: goto -> 420
    //   971: ixor
    //   972: goto -> 1178
    //   975: ixor
    //   976: goto -> 472
    //   979: bipush #51
    //   981: ixor
    //   982: goto -> 716
    //   985: pop
    //   986: goto -> 371
    //   989: bipush #112
    //   991: goto -> 625
    //   994: dup
    //   995: goto -> 340
    //   998: ishr
    //   999: swap
    //   1000: bipush #16
    //   1002: goto -> 1183
    //   1005: ldc_w -2073101765
    //   1008: goto -> 657
    //   1011: i2c
    //   1012: goto -> 514
    //   1015: sipush #196
    //   1018: goto -> 722
    //   1021: ldc_w 978251985
    //   1024: goto -> 815
    //   1027: getstatic dl.ims : [Ljava/lang/invoke/MethodHandle;
    //   1030: iload #10
    //   1032: goto -> 121
    //   1035: ldc_w 1410482484
    //   1038: goto -> 690
    //   1041: ldc_w 113303079
    //   1044: goto -> 975
    //   1047: isub
    //   1048: goto -> 407
    //   1051: goto -> 200
    //   1054: bipush #67
    //   1056: isub
    //   1057: goto -> 398
    //   1060: ixor
    //   1061: goto -> 788
    //   1064: isub
    //   1065: goto -> 594
    //   1068: if_icmpge -> 1262
    //   1071: goto -> 985
    //   1074: bipush #6
    //   1076: goto -> 618
    //   1079: bipush #92
    //   1081: ixor
    //   1082: goto -> 651
    //   1085: ldc_w 760051309
    //   1088: goto -> 712
    //   1091: dup
    //   1092: ldc_w 65535
    //   1095: goto -> 569
    //   1098: iconst_3
    //   1099: goto -> 349
    //   1102: isub
    //   1103: goto -> 327
    //   1106: isub
    //   1107: goto -> 663
    //   1110: ldc_w 1432695795
    //   1113: goto -> 730
    //   1116: ldc_w 196611
    //   1119: goto -> 842
    //   1122: iand
    //   1123: goto -> 957
    //   1126: ishr
    //   1127: swap
    //   1128: iconst_1
    //   1129: goto -> 47
    //   1132: isub
    //   1133: goto -> 667
    //   1136: isub
    //   1137: goto -> 1041
    //   1140: ixor
    //   1141: goto -> 564
    //   1144: ldc_w 158961122
    //   1147: goto -> 1247
    //   1150: ldc_w 65535
    //   1153: goto -> 647
    //   1156: dup
    //   1157: dup2_x2
    //   1158: pop2
    //   1159: dup2_x2
    //   1160: dup2_x1
    //   1161: pop2
    //   1162: invokevirtual setCharAt : (IC)V
    //   1165: goto -> 218
    //   1168: astore_0
    //   1169: new java/lang/invoke/MutableCallSite
    //   1172: dup
    //   1173: aload_0
    //   1174: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1177: areturn
    //   1178: ldc 143192107
    //   1180: goto -> 1102
    //   1183: ishl
    //   1184: ior
    //   1185: goto -> 1079
    //   1188: bipush #127
    //   1190: goto -> 1132
    //   1193: dup
    //   1194: goto -> 1327
    //   1197: iadd
    //   1198: goto -> 366
    //   1201: bipush #34
    //   1203: ixor
    //   1204: goto -> 182
    //   1207: pop
    //   1208: goto -> 794
    //   1211: aload_3
    //   1212: iconst_0
    //   1213: aaload
    //   1214: checkcast java/lang/Integer
    //   1217: invokevirtual intValue : ()I
    //   1220: istore #4
    //   1222: aload_3
    //   1223: iconst_1
    //   1224: aaload
    //   1225: checkcast java/lang/String
    //   1228: new java/lang/StringBuilder
    //   1231: dup
    //   1232: dup2_x1
    //   1233: pop2
    //   1234: invokespecial <init> : (Ljava/lang/String;)V
    //   1237: ldc_w -1351074056
    //   1240: goto -> 1005
    //   1243: ixor
    //   1244: goto -> 1251
    //   1247: ixor
    //   1248: goto -> 231
    //   1251: ldc 1881748497
    //   1253: goto -> 161
    //   1256: ldc_w -1544667400
    //   1259: goto -> 63
    //   1262: pop2
    //   1263: invokevirtual toString : ()Ljava/lang/String;
    //   1266: ldc dl
    //   1268: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1271: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1274: astore #6
    //   1276: aload_3
    //   1277: iconst_3
    //   1278: aaload
    //   1279: checkcast java/lang/String
    //   1282: new java/lang/StringBuilder
    //   1285: dup
    //   1286: dup2_x1
    //   1287: pop2
    //   1288: invokespecial <init> : (Ljava/lang/String;)V
    //   1291: ldc_w -877669351
    //   1294: goto -> 685
    //   1297: iadd
    //   1298: goto -> 759
    //   1301: isub
    //   1302: goto -> 581
    //   1305: iadd
    //   1306: goto -> 1256
    //   1309: ixor
    //   1310: goto -> 559
    //   1313: goto -> 52
    //   1316: pop
    //   1317: goto -> 753
    //   1320: ishr
    //   1321: swap
    //   1322: bipush #16
    //   1324: goto -> 323
    //   1327: ldc_w 65504
    //   1330: iand
    //   1331: goto -> 36
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 617
    //   3: goto -> 1157
    //   6: iand
    //   7: iconst_5
    //   8: goto -> 1193
    //   11: isub
    //   12: goto -> 685
    //   15: ixor
    //   16: goto -> 778
    //   19: ishl
    //   20: goto -> 1331
    //   23: sipush #238
    //   26: goto -> 1200
    //   29: iand
    //   30: ixor
    //   31: goto -> 897
    //   34: isub
    //   35: goto -> 809
    //   38: dup
    //   39: ifnonnull -> 252
    //   42: goto -> 690
    //   45: ldc_w 1560437569
    //   48: goto -> 805
    //   51: i2c
    //   52: goto -> 1111
    //   55: nop
    //   56: nop
    //   57: nop
    //   58: nop
    //   59: nop
    //   60: athrow
    //   61: iand
    //   62: bipush #11
    //   64: goto -> 1277
    //   67: bipush #57
    //   69: goto -> 11
    //   72: swap
    //   73: aastore
    //   74: goto -> 375
    //   77: dup2
    //   78: goto -> 266
    //   81: ixor
    //   82: goto -> 1248
    //   85: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   88: goto -> 252
    //   91: iand
    //   92: goto -> 553
    //   95: if_icmpge -> 122
    //   98: goto -> 651
    //   101: ixor
    //   102: goto -> 1183
    //   105: ldc_w 1401978412
    //   108: goto -> 1088
    //   111: ishl
    //   112: ior
    //   113: goto -> 392
    //   116: iand
    //   117: bipush #9
    //   119: goto -> 1050
    //   122: pop2
    //   123: invokevirtual toString : ()Ljava/lang/String;
    //   126: iconst_0
    //   127: ldc dl
    //   129: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   132: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   135: astore #6
    //   137: aload_3
    //   138: iconst_3
    //   139: aaload
    //   140: checkcast java/lang/String
    //   143: new java/lang/StringBuilder
    //   146: dup
    //   147: dup2_x1
    //   148: pop2
    //   149: invokespecial <init> : (Ljava/lang/String;)V
    //   152: ldc_w -240648144
    //   155: goto -> 170
    //   158: ldc_w 717910804
    //   161: goto -> 511
    //   164: if_icmpge -> 730
    //   167: goto -> 568
    //   170: dup
    //   171: goto -> 223
    //   174: ldc_w 717910804
    //   177: goto -> 1179
    //   180: iand
    //   181: bipush #7
    //   183: goto -> 546
    //   186: isub
    //   187: goto -> 784
    //   190: ldc_w 1092288327
    //   193: ldc_w -1565408358
    //   196: goto -> 382
    //   199: ishl
    //   200: ior
    //   201: goto -> 890
    //   204: dup2
    //   205: invokevirtual charAt : (I)C
    //   208: goto -> 620
    //   211: ldc_w 1108506901
    //   214: goto -> 101
    //   217: dup
    //   218: ldc 63488
    //   220: goto -> 61
    //   223: ishl
    //   224: goto -> 826
    //   227: iconst_0
    //   228: istore #11
    //   230: aload_3
    //   231: iconst_4
    //   232: aaload
    //   233: checkcast java/lang/Integer
    //   236: invokevirtual intValue : ()I
    //   239: istore #10
    //   241: goto -> 1057
    //   244: ixor
    //   245: goto -> 23
    //   248: pop
    //   249: goto -> 857
    //   252: iload #11
    //   254: ifeq -> 864
    //   257: goto -> 1154
    //   260: ishr
    //   261: swap
    //   262: iconst_0
    //   263: goto -> 19
    //   266: if_icmpge -> 272
    //   269: goto -> 248
    //   272: pop2
    //   273: invokevirtual toString : ()Ljava/lang/String;
    //   276: ldc dl
    //   278: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   281: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   284: invokevirtual returnType : ()Ljava/lang/Class;
    //   287: astore #7
    //   289: aload_0
    //   290: aload #6
    //   292: aload #5
    //   294: aload #7
    //   296: iload #4
    //   298: goto -> 558
    //   301: dup
    //   302: ldc_w 65504
    //   305: goto -> 6
    //   308: bipush #43
    //   310: isub
    //   311: goto -> 1335
    //   314: ldc_w 81307395
    //   317: iand
    //   318: goto -> 702
    //   321: dup
    //   322: ldc_w 65535
    //   325: goto -> 627
    //   328: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   331: goto -> 252
    //   334: isub
    //   335: goto -> 698
    //   338: isub
    //   339: goto -> 411
    //   342: ishr
    //   343: swap
    //   344: bipush #7
    //   346: goto -> 592
    //   349: ishl
    //   350: ior
    //   351: goto -> 476
    //   354: iand
    //   355: bipush #14
    //   357: goto -> 1325
    //   360: ldc_w 276867632
    //   363: goto -> 853
    //   366: ldc_w 1401978412
    //   369: goto -> 819
    //   372: goto -> 990
    //   375: aload_2
    //   376: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   379: goto -> 572
    //   382: ixor
    //   383: iand
    //   384: goto -> 1290
    //   387: ishl
    //   388: ior
    //   389: goto -> 880
    //   392: dup
    //   393: ldc_w 65024
    //   396: goto -> 874
    //   399: iconst_0
    //   400: goto -> 91
    //   403: iushr
    //   404: goto -> 706
    //   407: ixor
    //   408: goto -> 679
    //   411: ldc_w 619592717
    //   414: goto -> 1204
    //   417: dup
    //   418: dup2_x2
    //   419: pop2
    //   420: dup2_x2
    //   421: dup2_x1
    //   422: pop2
    //   423: invokevirtual setCharAt : (IC)V
    //   426: goto -> 1234
    //   429: ldc_w 1244693530
    //   432: goto -> 1030
    //   435: dup2
    //   436: invokevirtual charAt : (I)C
    //   439: goto -> 1242
    //   442: ldc_w 1466288673
    //   445: goto -> 407
    //   448: ldc_w 1683996055
    //   451: goto -> 1303
    //   454: dup
    //   455: dup2_x2
    //   456: pop2
    //   457: dup2_x2
    //   458: dup2_x1
    //   459: pop2
    //   460: invokevirtual setCharAt : (IC)V
    //   463: goto -> 1189
    //   466: ldc_w 14438019
    //   469: goto -> 801
    //   472: iadd
    //   473: goto -> 519
    //   476: sipush #254
    //   479: isub
    //   480: goto -> 597
    //   483: ixor
    //   484: goto -> 1273
    //   487: ixor
    //   488: goto -> 1208
    //   491: ldc_w 2061663776
    //   494: goto -> 81
    //   497: iadd
    //   498: goto -> 1105
    //   501: ldc_w 1036496225
    //   504: goto -> 790
    //   507: dup
    //   508: goto -> 399
    //   511: ixor
    //   512: goto -> 466
    //   515: isub
    //   516: goto -> 501
    //   519: sipush #167
    //   522: goto -> 1046
    //   525: ishr
    //   526: swap
    //   527: bipush #16
    //   529: goto -> 349
    //   532: dup2
    //   533: goto -> 164
    //   536: isub
    //   537: goto -> 158
    //   540: ldc_w 279882016
    //   543: goto -> 1269
    //   546: ishr
    //   547: swap
    //   548: bipush #9
    //   550: goto -> 199
    //   553: bipush #16
    //   555: goto -> 260
    //   558: ldc_w 761153538
    //   561: goto -> 338
    //   564: ior
    //   565: goto -> 360
    //   568: pop
    //   569: goto -> 435
    //   572: astore_0
    //   573: new java/lang/invoke/MutableCallSite
    //   576: dup
    //   577: aload_0
    //   578: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   581: areturn
    //   582: i2c
    //   583: goto -> 417
    //   586: ldc_w -1343463659
    //   589: goto -> 190
    //   592: ishl
    //   593: ior
    //   594: goto -> 217
    //   597: dup
    //   598: ldc_w 64512
    //   601: goto -> 1222
    //   604: ldc_w -2049117551
    //   607: goto -> 655
    //   610: ishr
    //   611: swap
    //   612: bipush #10
    //   614: goto -> 711
    //   617: goto -> 227
    //   620: sipush #129
    //   623: iadd
    //   624: goto -> 1168
    //   627: iand
    //   628: iconst_0
    //   629: goto -> 525
    //   632: dup
    //   633: ldc_w 49152
    //   636: goto -> 354
    //   639: bipush #89
    //   641: goto -> 815
    //   644: sipush #140
    //   647: iadd
    //   648: goto -> 632
    //   651: pop
    //   652: goto -> 204
    //   655: ldc_w -1691637196
    //   658: dup_x1
    //   659: goto -> 29
    //   662: bipush #77
    //   664: goto -> 970
    //   667: ishl
    //   668: ior
    //   669: goto -> 1092
    //   672: dup
    //   673: ldc_w 65408
    //   676: goto -> 180
    //   679: ldc_w 886943380
    //   682: goto -> 515
    //   685: bipush #86
    //   687: goto -> 244
    //   690: pop
    //   691: goto -> 372
    //   694: ixor
    //   695: goto -> 1321
    //   698: aaload
    //   699: goto -> 38
    //   702: iadd
    //   703: goto -> 823
    //   706: bipush #101
    //   708: goto -> 694
    //   711: ishl
    //   712: ior
    //   713: goto -> 762
    //   716: ldc_w -1623610654
    //   719: goto -> 487
    //   722: ixor
    //   723: goto -> 1216
    //   726: isub
    //   727: goto -> 1134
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
    //   751: ldc_w 61262764
    //   754: goto -> 902
    //   757: ishl
    //   758: ior
    //   759: goto -> 301
    //   762: sipush #245
    //   765: iadd
    //   766: goto -> 308
    //   769: bipush #71
    //   771: goto -> 483
    //   774: iadd
    //   775: goto -> 1309
    //   778: ldc_w 510735467
    //   781: goto -> 886
    //   784: ldc_w 1036496225
    //   787: goto -> 334
    //   790: isub
    //   791: goto -> 72
    //   794: ldc_w 471204585
    //   797: iand
    //   798: goto -> 986
    //   801: iadd
    //   802: goto -> 1099
    //   805: iand
    //   806: goto -> 1157
    //   809: ldc_w 1466288673
    //   812: goto -> 722
    //   815: ixor
    //   816: goto -> 67
    //   819: iadd
    //   820: goto -> 1040
    //   823: goto -> 956
    //   826: iconst_0
    //   827: goto -> 1238
    //   830: iand
    //   831: bipush #6
    //   833: goto -> 610
    //   836: imul
    //   837: goto -> 491
    //   840: dup
    //   841: ldc_w 65024
    //   844: goto -> 116
    //   847: ldc_w 1070814862
    //   850: goto -> 1026
    //   853: iand
    //   854: goto -> 956
    //   857: dup2
    //   858: invokevirtual charAt : (I)C
    //   861: goto -> 1065
    //   864: dup
    //   865: getstatic dl.ims : [Ljava/lang/invoke/MethodHandle;
    //   868: swap
    //   869: iload #10
    //   871: goto -> 1173
    //   874: iand
    //   875: bipush #9
    //   877: goto -> 342
    //   880: dup
    //   881: ldc 65472
    //   883: goto -> 830
    //   886: iadd
    //   887: goto -> 847
    //   890: sipush #171
    //   893: iadd
    //   894: goto -> 51
    //   897: iconst_1
    //   898: ior
    //   899: goto -> 314
    //   902: ldc_w 841100440
    //   905: goto -> 836
    //   908: lookupswitch default -> 1144, 342160355 -> 85, 491443098 -> 328, 855247669 -> 1228, 1280333204 -> 1078
    //   952: isub
    //   953: goto -> 174
    //   956: swap
    //   957: dup
    //   958: invokevirtual length : ()I
    //   961: swap
    //   962: dup_x2
    //   963: pop
    //   964: goto -> 532
    //   967: goto -> 1248
    //   970: ixor
    //   971: goto -> 769
    //   974: ldc_w 418808365
    //   977: goto -> 536
    //   980: ldc_w 348745866
    //   983: goto -> 497
    //   986: iadd
    //   987: goto -> 3
    //   990: aload_3
    //   991: iconst_0
    //   992: aaload
    //   993: checkcast java/lang/Integer
    //   996: invokevirtual intValue : ()I
    //   999: istore #4
    //   1001: aload_3
    //   1002: iconst_1
    //   1003: aaload
    //   1004: checkcast java/lang/String
    //   1007: new java/lang/StringBuilder
    //   1010: dup
    //   1011: dup2_x1
    //   1012: pop2
    //   1013: invokespecial <init> : (Ljava/lang/String;)V
    //   1016: ldc_w 492895785
    //   1019: goto -> 716
    //   1022: dup2
    //   1023: goto -> 95
    //   1026: iadd
    //   1027: goto -> 908
    //   1030: iadd
    //   1031: goto -> 366
    //   1034: ldc_w 14438019
    //   1037: goto -> 1295
    //   1040: ldc_w 855498186
    //   1043: goto -> 1140
    //   1046: isub
    //   1047: goto -> 639
    //   1050: ishr
    //   1051: swap
    //   1052: bipush #7
    //   1054: goto -> 387
    //   1057: getstatic dl.ims : [Ljava/lang/invoke/MethodHandle;
    //   1060: iload #10
    //   1062: goto -> 974
    //   1065: bipush #86
    //   1067: ixor
    //   1068: goto -> 1263
    //   1071: ishr
    //   1072: swap
    //   1073: bipush #6
    //   1075: goto -> 111
    //   1078: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1081: goto -> 252
    //   1084: pop
    //   1085: goto -> 604
    //   1088: iadd
    //   1089: goto -> 1123
    //   1092: sipush #234
    //   1095: iadd
    //   1096: goto -> 672
    //   1099: ldc_w 1244693530
    //   1102: goto -> 1299
    //   1105: ldc_w 2048852761
    //   1108: goto -> 726
    //   1111: dup
    //   1112: dup2_x2
    //   1113: pop2
    //   1114: dup2_x2
    //   1115: dup2_x1
    //   1116: pop2
    //   1117: invokevirtual setCharAt : (IC)V
    //   1120: goto -> 1084
    //   1123: ldc_w 855498186
    //   1126: goto -> 1212
    //   1129: ishl
    //   1130: ior
    //   1131: goto -> 582
    //   1134: ldc_w 2114034598
    //   1137: goto -> 1259
    //   1140: isub
    //   1141: goto -> 540
    //   1144: new java/lang/UnsupportedOperationException
    //   1147: dup
    //   1148: ldc 'Unsupported handle type!'
    //   1150: invokespecial <init> : (Ljava/lang/String;)V
    //   1153: athrow
    //   1154: goto -> 375
    //   1157: swap
    //   1158: dup
    //   1159: invokevirtual length : ()I
    //   1162: swap
    //   1163: dup_x2
    //   1164: pop
    //   1165: goto -> 77
    //   1168: bipush #22
    //   1170: goto -> 472
    //   1173: ldc_w 418808365
    //   1176: goto -> 952
    //   1179: ixor
    //   1180: goto -> 1034
    //   1183: ldc_w 1491374572
    //   1186: goto -> 774
    //   1189: pop
    //   1190: goto -> 448
    //   1193: ishr
    //   1194: swap
    //   1195: bipush #11
    //   1197: goto -> 1129
    //   1200: isub
    //   1201: goto -> 507
    //   1204: ixor
    //   1205: goto -> 980
    //   1208: iconst_0
    //   1209: goto -> 564
    //   1212: isub
    //   1213: goto -> 1315
    //   1216: ldc_w 886943380
    //   1219: goto -> 186
    //   1222: iand
    //   1223: bipush #10
    //   1225: goto -> 1071
    //   1228: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1231: goto -> 252
    //   1234: pop
    //   1235: goto -> 586
    //   1238: ior
    //   1239: goto -> 45
    //   1242: bipush #87
    //   1244: ixor
    //   1245: goto -> 1283
    //   1248: swap
    //   1249: dup
    //   1250: invokevirtual length : ()I
    //   1253: swap
    //   1254: dup_x2
    //   1255: pop
    //   1256: goto -> 1022
    //   1259: isub
    //   1260: goto -> 211
    //   1263: bipush #97
    //   1265: iadd
    //   1266: goto -> 840
    //   1269: isub
    //   1270: goto -> 442
    //   1273: i2c
    //   1274: goto -> 454
    //   1277: ishr
    //   1278: swap
    //   1279: iconst_5
    //   1280: goto -> 667
    //   1283: sipush #221
    //   1286: ixor
    //   1287: goto -> 321
    //   1290: iconst_1
    //   1291: ior
    //   1292: goto -> 794
    //   1295: iadd
    //   1296: goto -> 429
    //   1299: iadd
    //   1300: goto -> 105
    //   1303: ldc_w 1912955608
    //   1306: goto -> 403
    //   1309: ldc_w 1750502232
    //   1312: goto -> 15
    //   1315: ldc_w 279882016
    //   1318: goto -> 34
    //   1321: iadd
    //   1322: goto -> 967
    //   1325: ishr
    //   1326: swap
    //   1327: iconst_2
    //   1328: goto -> 757
    //   1331: ior
    //   1332: goto -> 662
    //   1335: sipush #216
    //   1338: iadd
    //   1339: goto -> 644
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */