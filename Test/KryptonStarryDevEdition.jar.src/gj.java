import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum gj {
  bi, nc;
  
  public static final MethodHandle[] vej;
  
  static {
    // Byte code:
    //   0: ldc gj
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc -679395434
    //   7: ldc -267269937
    //   9: iushr
    //   10: ldc 110349
    //   12: ixor
    //   13: anewarray java/lang/invoke/MethodHandle
    //   16: putstatic gj.vej : [Ljava/lang/invoke/MethodHandle;
    //   19: goto -> 43
    //   22: ldc -944374221
    //   24: ldc 1409265933
    //   26: ior
    //   27: ldc -671088833
    //   29: ixor
    //   30: ldc '∀㤀㞀㠀'
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   37: checkcast java/lang/StringBuilder
    //   40: goto -> 84
    //   43: goto -> 22
    //   46: pop2
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   52: iconst_0
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   58: checkcast gj
    //   61: putstatic gj.bi : Lgj;
    //   64: ldc 293597281
    //   66: dup
    //   67: ishr
    //   68: ldc 146798640
    //   70: ixor
    //   71: ldc 'Â0:ÜÂä'
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   78: checkcast java/lang/StringBuilder
    //   81: goto -> 216
    //   84: swap
    //   85: ldc -1501773966
    //   87: ldc -748430062
    //   89: isub
    //   90: iconst_4
    //   91: ior
    //   92: ldc 686231821
    //   94: iand
    //   95: dup2
    //   96: if_icmpge -> 46
    //   99: pop
    //   100: dup2
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   106: dup
    //   107: ldc 63488
    //   109: iand
    //   110: bipush #11
    //   112: ishr
    //   113: swap
    //   114: iconst_5
    //   115: ishl
    //   116: ior
    //   117: dup
    //   118: ldc 63488
    //   120: iand
    //   121: bipush #11
    //   123: ishr
    //   124: swap
    //   125: iconst_5
    //   126: ishl
    //   127: ior
    //   128: dup
    //   129: ldc 49152
    //   131: iand
    //   132: bipush #14
    //   134: ishr
    //   135: swap
    //   136: iconst_2
    //   137: ishl
    //   138: ior
    //   139: dup
    //   140: ldc 65528
    //   142: iand
    //   143: iconst_3
    //   144: ishr
    //   145: swap
    //   146: bipush #13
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
    //   160: i2c
    //   161: dup
    //   162: dup2_x2
    //   163: pop2
    //   164: dup2_x2
    //   165: dup2_x1
    //   166: pop2
    //   167: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   172: pop
    //   173: ldc -8862194
    //   175: ldc -693700118
    //   177: ishl
    //   178: ldc -484952063
    //   180: ixor
    //   181: iadd
    //   182: swap
    //   183: goto -> 84
    //   186: pop2
    //   187: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   192: iconst_1
    //   193: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   198: checkcast gj
    //   201: putstatic gj.nc : Lgj;
    //   204: <illegal opcode> JNT : ()[Lgj;
    //   209: checkcast [Lgj;
    //   212: putstatic gj.lw : [Lgj;
    //   215: return
    //   216: swap
    //   217: ldc 1457442127
    //   219: dup
    //   220: ior
    //   221: ldc 1457442120
    //   223: ixor
    //   224: dup2
    //   225: if_icmpge -> 186
    //   228: pop
    //   229: dup2
    //   230: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   235: dup
    //   236: ldc 64512
    //   238: iand
    //   239: bipush #10
    //   241: ishr
    //   242: swap
    //   243: bipush #6
    //   245: ishl
    //   246: ior
    //   247: dup
    //   248: ldc 65408
    //   250: iand
    //   251: bipush #7
    //   253: ishr
    //   254: swap
    //   255: bipush #9
    //   257: ishl
    //   258: ior
    //   259: bipush #32
    //   261: ixor
    //   262: bipush #10
    //   264: iadd
    //   265: bipush #46
    //   267: ixor
    //   268: i2c
    //   269: dup
    //   270: dup2_x2
    //   271: pop2
    //   272: dup2_x2
    //   273: dup2_x1
    //   274: pop2
    //   275: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   280: pop
    //   281: ldc -1574671619
    //   283: ldc 417258688
    //   285: iand
    //   286: ldc 280769
    //   288: ixor
    //   289: iadd
    //   290: swap
    //   291: goto -> 216
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 162
    //   3: iadd
    //   4: goto -> 1122
    //   7: getstatic gj.vej : [Ljava/lang/invoke/MethodHandle;
    //   10: iload #10
    //   12: goto -> 211
    //   15: bipush #39
    //   17: isub
    //   18: goto -> 766
    //   21: iand
    //   22: bipush #9
    //   24: goto -> 801
    //   27: if_icmpge -> 646
    //   30: goto -> 878
    //   33: ldc 494018937
    //   35: goto -> 694
    //   38: ldc 1232145784
    //   40: goto -> 473
    //   43: ixor
    //   44: imul
    //   45: goto -> 1201
    //   48: aload_0
    //   49: aload #7
    //   51: aload #5
    //   53: aload #6
    //   55: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   58: goto -> 477
    //   61: swap
    //   62: dup
    //   63: invokevirtual length : ()I
    //   66: swap
    //   67: dup_x2
    //   68: pop
    //   69: goto -> 316
    //   72: iadd
    //   73: goto -> 591
    //   76: ldc 1232145784
    //   78: goto -> 683
    //   81: pop
    //   82: goto -> 1287
    //   85: ishl
    //   86: goto -> 445
    //   89: ior
    //   90: goto -> 634
    //   93: ldc 49152
    //   95: goto -> 192
    //   98: bipush #71
    //   100: isub
    //   101: goto -> 243
    //   104: ldc 1091606953
    //   106: goto -> 449
    //   109: pop2
    //   110: invokevirtual toString : ()Ljava/lang/String;
    //   113: ldc gj
    //   115: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   118: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   121: astore #6
    //   123: aload_3
    //   124: iconst_3
    //   125: aaload
    //   126: checkcast java/lang/String
    //   129: new java/lang/StringBuilder
    //   132: dup
    //   133: dup2_x1
    //   134: pop2
    //   135: invokespecial <init> : (Ljava/lang/String;)V
    //   138: ldc -1102948160
    //   140: goto -> 903
    //   143: aaload
    //   144: goto -> 236
    //   147: ishr
    //   148: swap
    //   149: bipush #14
    //   151: goto -> 567
    //   154: ldc 1123261367
    //   156: goto -> 1095
    //   159: goto -> 61
    //   162: goto -> 165
    //   165: aload_3
    //   166: iconst_4
    //   167: aaload
    //   168: checkcast java/lang/Integer
    //   171: invokevirtual intValue : ()I
    //   174: istore #10
    //   176: goto -> 7
    //   179: ixor
    //   180: goto -> 61
    //   183: iadd
    //   184: goto -> 1007
    //   187: bipush #98
    //   189: goto -> 949
    //   192: iand
    //   193: goto -> 742
    //   196: dup
    //   197: ldc 65024
    //   199: goto -> 1208
    //   202: ldc 62084674
    //   204: goto -> 406
    //   207: iadd
    //   208: goto -> 581
    //   211: ldc 691861777
    //   213: goto -> 545
    //   216: dup
    //   217: ldc 64512
    //   219: goto -> 640
    //   222: ldc 243330207
    //   224: goto -> 326
    //   227: dup
    //   228: goto -> 93
    //   231: ldc 1310224579
    //   233: goto -> 731
    //   236: dup
    //   237: ifnonnull -> 477
    //   240: goto -> 958
    //   243: dup
    //   244: goto -> 512
    //   247: ishl
    //   248: goto -> 1262
    //   251: ldc 844903707
    //   253: goto -> 1030
    //   256: ldc 823712389
    //   258: ixor
    //   259: goto -> 1248
    //   262: iand
    //   263: bipush #15
    //   265: goto -> 384
    //   268: ishr
    //   269: swap
    //   270: bipush #13
    //   272: goto -> 1063
    //   275: iadd
    //   276: goto -> 222
    //   279: dup2
    //   280: invokevirtual charAt : (I)C
    //   283: goto -> 98
    //   286: ixor
    //   287: goto -> 790
    //   290: ldc 691861777
    //   292: goto -> 72
    //   295: ixor
    //   296: goto -> 925
    //   299: iand
    //   300: goto -> 434
    //   303: ldc 2367492
    //   305: goto -> 299
    //   308: isub
    //   309: goto -> 1230
    //   312: dup2
    //   313: goto -> 1089
    //   316: dup2
    //   317: goto -> 628
    //   320: bipush #127
    //   322: iadd
    //   323: goto -> 1040
    //   326: ixor
    //   327: goto -> 698
    //   330: pop
    //   331: goto -> 962
    //   334: lookupswitch default -> 882, 72724212 -> 419, 1170662307 -> 48, 1284297605 -> 773, 1547459764 -> 48, 1565489586 -> 990
    //   384: ishr
    //   385: swap
    //   386: iconst_1
    //   387: goto -> 1282
    //   390: goto -> 434
    //   393: ldc 51896237
    //   395: goto -> 1293
    //   398: iand
    //   399: goto -> 1266
    //   402: ishl
    //   403: goto -> 899
    //   406: iadd
    //   407: goto -> 893
    //   410: isub
    //   411: goto -> 154
    //   414: swap
    //   415: aastore
    //   416: goto -> 560
    //   419: aload_0
    //   420: aload #7
    //   422: aload #5
    //   424: aload #6
    //   426: ldc gj
    //   428: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   431: goto -> 477
    //   434: swap
    //   435: dup
    //   436: invokevirtual length : ()I
    //   439: swap
    //   440: dup_x2
    //   441: pop
    //   442: goto -> 549
    //   445: ior
    //   446: goto -> 1172
    //   449: iadd
    //   450: goto -> 953
    //   453: ishl
    //   454: ior
    //   455: goto -> 596
    //   458: ishr
    //   459: swap
    //   460: bipush #6
    //   462: goto -> 529
    //   465: ixor
    //   466: goto -> 1180
    //   469: ixor
    //   470: goto -> 104
    //   473: ixor
    //   474: goto -> 1052
    //   477: dup
    //   478: getstatic gj.vej : [Ljava/lang/invoke/MethodHandle;
    //   481: swap
    //   482: iload #10
    //   484: goto -> 290
    //   487: ixor
    //   488: goto -> 38
    //   491: ldc 12751665
    //   493: goto -> 577
    //   496: sipush #179
    //   499: ixor
    //   500: goto -> 759
    //   503: ldc 1060173158
    //   505: goto -> 295
    //   508: iconst_0
    //   509: goto -> 183
    //   512: ldc 65472
    //   514: goto -> 398
    //   517: dup
    //   518: dup2_x2
    //   519: pop2
    //   520: dup2_x2
    //   521: dup2_x1
    //   522: pop2
    //   523: invokevirtual setCharAt : (IC)V
    //   526: goto -> 81
    //   529: ishl
    //   530: ior
    //   531: goto -> 869
    //   534: swap
    //   535: dup
    //   536: invokevirtual length : ()I
    //   539: swap
    //   540: dup_x2
    //   541: pop
    //   542: goto -> 312
    //   545: iadd
    //   546: goto -> 1047
    //   549: dup2
    //   550: goto -> 27
    //   553: ldc 563294187
    //   555: ldc -1349963307
    //   557: goto -> 43
    //   560: aload_2
    //   561: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   564: goto -> 1104
    //   567: ishl
    //   568: ior
    //   569: goto -> 939
    //   572: iand
    //   573: iconst_1
    //   574: goto -> 972
    //   577: dup
    //   578: goto -> 308
    //   581: ldc 928621878
    //   583: goto -> 1159
    //   586: ldc 1713490617
    //   588: goto -> 179
    //   591: ldc 763492964
    //   593: goto -> 207
    //   596: sipush #145
    //   599: isub
    //   600: goto -> 320
    //   603: sipush #154
    //   606: iadd
    //   607: goto -> 496
    //   610: iadd
    //   611: goto -> 678
    //   614: iconst_0
    //   615: goto -> 808
    //   618: ldc 1055666424
    //   620: goto -> 469
    //   623: ldc 1056386443
    //   625: goto -> 275
    //   628: if_icmpge -> 1305
    //   631: goto -> 968
    //   634: ldc_w 169121548
    //   637: goto -> 786
    //   640: iand
    //   641: bipush #10
    //   643: goto -> 458
    //   646: pop2
    //   647: invokevirtual toString : ()Ljava/lang/String;
    //   650: iconst_0
    //   651: ldc gj
    //   653: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   656: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   659: astore #7
    //   661: iload #4
    //   663: goto -> 623
    //   666: dup
    //   667: ldc_w 65532
    //   670: goto -> 1167
    //   673: ldc 51896237
    //   675: goto -> 487
    //   678: ldc 928621878
    //   680: goto -> 1301
    //   683: ixor
    //   684: goto -> 1148
    //   687: ishr
    //   688: swap
    //   689: bipush #7
    //   691: goto -> 453
    //   694: isub
    //   695: goto -> 231
    //   698: ldc_w 308502682
    //   701: goto -> 410
    //   704: i2c
    //   705: goto -> 517
    //   708: isub
    //   709: goto -> 508
    //   712: dup2
    //   713: invokevirtual charAt : (I)C
    //   716: goto -> 1256
    //   719: ishr
    //   720: swap
    //   721: iconst_2
    //   722: goto -> 85
    //   725: bipush #13
    //   727: iadd
    //   728: goto -> 704
    //   731: iadd
    //   732: goto -> 202
    //   735: sipush #207
    //   738: isub
    //   739: goto -> 603
    //   742: bipush #14
    //   744: goto -> 719
    //   747: bipush #10
    //   749: goto -> 1082
    //   752: ishr
    //   753: swap
    //   754: bipush #11
    //   756: goto -> 832
    //   759: sipush #150
    //   762: isub
    //   763: goto -> 1034
    //   766: dup
    //   767: ldc_w 65504
    //   770: goto -> 1099
    //   773: aload_0
    //   774: aload #7
    //   776: aload #5
    //   778: aload #6
    //   780: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   783: goto -> 477
    //   786: iand
    //   787: goto -> 534
    //   790: dup
    //   791: goto -> 1225
    //   794: dup2
    //   795: invokevirtual charAt : (I)C
    //   798: goto -> 15
    //   801: ishr
    //   802: swap
    //   803: bipush #7
    //   805: goto -> 1271
    //   808: ior
    //   809: goto -> 303
    //   812: iand
    //   813: iconst_3
    //   814: goto -> 268
    //   817: iadd
    //   818: goto -> 159
    //   821: ishr
    //   822: swap
    //   823: bipush #10
    //   825: goto -> 402
    //   828: isub
    //   829: goto -> 414
    //   832: ishl
    //   833: ior
    //   834: goto -> 735
    //   837: aload_3
    //   838: iconst_0
    //   839: aaload
    //   840: checkcast java/lang/Integer
    //   843: invokevirtual intValue : ()I
    //   846: istore #4
    //   848: aload_3
    //   849: iconst_1
    //   850: aaload
    //   851: checkcast java/lang/String
    //   854: new java/lang/StringBuilder
    //   857: dup
    //   858: dup2_x1
    //   859: pop2
    //   860: invokespecial <init> : (Ljava/lang/String;)V
    //   863: ldc_w -799549090
    //   866: goto -> 909
    //   869: dup
    //   870: ldc 63488
    //   872: goto -> 1332
    //   875: goto -> 534
    //   878: pop
    //   879: goto -> 712
    //   882: new java/lang/UnsupportedOperationException
    //   885: dup
    //   886: ldc_w 'Unsupported handle type!'
    //   889: invokespecial <init> : (Ljava/lang/String;)V
    //   892: athrow
    //   893: ldc_w 1986017126
    //   896: goto -> 3
    //   899: ior
    //   900: goto -> 1016
    //   903: ldc_w -2024056221
    //   906: goto -> 1252
    //   909: ldc_w -1233775641
    //   912: goto -> 1240
    //   915: dup
    //   916: ldc 65024
    //   918: goto -> 21
    //   921: ixor
    //   922: goto -> 1001
    //   925: ldc_w 1505089940
    //   928: goto -> 828
    //   931: iadd
    //   932: goto -> 503
    //   935: pop
    //   936: goto -> 279
    //   939: bipush #92
    //   941: ixor
    //   942: goto -> 196
    //   945: isub
    //   946: goto -> 227
    //   949: ixor
    //   950: goto -> 1021
    //   953: ldc 1060173158
    //   955: goto -> 921
    //   958: pop
    //   959: goto -> 837
    //   962: ldc_w 453015066
    //   965: goto -> 1075
    //   968: pop
    //   969: goto -> 794
    //   972: ishr
    //   973: swap
    //   974: bipush #15
    //   976: goto -> 1058
    //   979: ixor
    //   980: goto -> 1012
    //   983: dup
    //   984: ldc_w 32768
    //   987: goto -> 262
    //   990: aload_0
    //   991: aload #7
    //   993: aload #6
    //   995: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   998: goto -> 477
    //   1001: ldc_w 1505089940
    //   1004: goto -> 1163
    //   1007: bipush #87
    //   1009: goto -> 945
    //   1012: iconst_0
    //   1013: goto -> 89
    //   1016: bipush #86
    //   1018: goto -> 286
    //   1021: bipush #21
    //   1023: goto -> 708
    //   1026: iadd
    //   1027: goto -> 875
    //   1030: isub
    //   1031: goto -> 334
    //   1034: dup
    //   1035: ldc 65528
    //   1037: goto -> 812
    //   1040: sipush #237
    //   1043: ixor
    //   1044: goto -> 1068
    //   1047: ldc 763492964
    //   1049: goto -> 610
    //   1052: ldc_w 1182851275
    //   1055: goto -> 1176
    //   1058: ishl
    //   1059: ior
    //   1060: goto -> 1297
    //   1063: ishl
    //   1064: ior
    //   1065: goto -> 216
    //   1068: dup
    //   1069: ldc_w 65534
    //   1072: goto -> 572
    //   1075: ldc_w 706260126
    //   1078: ixor
    //   1079: goto -> 256
    //   1082: ishr
    //   1083: swap
    //   1084: bipush #6
    //   1086: goto -> 247
    //   1089: if_icmpge -> 109
    //   1092: goto -> 935
    //   1095: ixor
    //   1096: goto -> 33
    //   1099: iand
    //   1100: iconst_5
    //   1101: goto -> 752
    //   1104: astore_0
    //   1105: new java/lang/invoke/MutableCallSite
    //   1108: dup
    //   1109: aload_0
    //   1110: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1113: areturn
    //   1114: pop
    //   1115: goto -> 491
    //   1118: iadd
    //   1119: goto -> 187
    //   1122: ldc_w 1954371118
    //   1125: goto -> 1185
    //   1128: ixor
    //   1129: goto -> 1154
    //   1132: dup
    //   1133: dup2_x2
    //   1134: pop2
    //   1135: dup2_x2
    //   1136: dup2_x1
    //   1137: pop2
    //   1138: invokevirtual setCharAt : (IC)V
    //   1141: goto -> 330
    //   1144: iand
    //   1145: goto -> 747
    //   1148: ldc_w 1182851275
    //   1151: goto -> 465
    //   1154: ldc 1091606953
    //   1156: goto -> 931
    //   1159: ixor
    //   1160: goto -> 393
    //   1163: isub
    //   1164: goto -> 143
    //   1167: iand
    //   1168: iconst_2
    //   1169: goto -> 147
    //   1172: i2c
    //   1173: goto -> 1189
    //   1176: ixor
    //   1177: goto -> 618
    //   1180: ldc 1055666424
    //   1182: goto -> 1128
    //   1185: ixor
    //   1186: goto -> 251
    //   1189: dup
    //   1190: dup2_x2
    //   1191: pop2
    //   1192: dup2_x2
    //   1193: dup2_x1
    //   1194: pop2
    //   1195: invokevirtual setCharAt : (IC)V
    //   1198: goto -> 1114
    //   1201: ldc_w -745284411
    //   1204: ixor
    //   1205: goto -> 817
    //   1208: iand
    //   1209: bipush #9
    //   1211: goto -> 687
    //   1214: sipush #192
    //   1217: goto -> 1118
    //   1220: ishl
    //   1221: ior
    //   1222: goto -> 725
    //   1225: ldc 64512
    //   1227: goto -> 1144
    //   1230: iconst_1
    //   1231: goto -> 1244
    //   1234: ldc_w 163909155
    //   1237: goto -> 979
    //   1240: ixor
    //   1241: goto -> 586
    //   1244: ixor
    //   1245: goto -> 1026
    //   1248: iadd
    //   1249: goto -> 390
    //   1252: ior
    //   1253: goto -> 614
    //   1256: bipush #7
    //   1258: ixor
    //   1259: goto -> 915
    //   1262: ior
    //   1263: goto -> 1214
    //   1266: bipush #6
    //   1268: goto -> 821
    //   1271: ishl
    //   1272: ior
    //   1273: goto -> 983
    //   1276: ishr
    //   1277: swap
    //   1278: iconst_5
    //   1279: goto -> 1220
    //   1282: ishl
    //   1283: ior
    //   1284: goto -> 666
    //   1287: ldc_w -1111326882
    //   1290: goto -> 553
    //   1293: ixor
    //   1294: goto -> 76
    //   1297: i2c
    //   1298: goto -> 1132
    //   1301: ixor
    //   1302: goto -> 673
    //   1305: pop2
    //   1306: invokevirtual toString : ()Ljava/lang/String;
    //   1309: astore #5
    //   1311: aload_3
    //   1312: iconst_2
    //   1313: aaload
    //   1314: checkcast java/lang/String
    //   1317: new java/lang/StringBuilder
    //   1320: dup
    //   1321: dup2_x1
    //   1322: pop2
    //   1323: invokespecial <init> : (Ljava/lang/String;)V
    //   1326: ldc_w -106158477
    //   1329: goto -> 1234
    //   1332: iand
    //   1333: bipush #11
    //   1335: goto -> 1276
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 288
    //   3: ldc_w -2075885373
    //   6: goto -> 1381
    //   9: i2c
    //   10: goto -> 1251
    //   13: ldc_w 471492239
    //   16: goto -> 994
    //   19: pop
    //   20: goto -> 1244
    //   23: isub
    //   24: goto -> 887
    //   27: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   30: goto -> 514
    //   33: ldc_w 807218128
    //   36: goto -> 1213
    //   39: ixor
    //   40: goto -> 695
    //   43: bipush #117
    //   45: goto -> 136
    //   48: ldc 65472
    //   50: goto -> 1321
    //   53: astore_0
    //   54: new java/lang/invoke/MutableCallSite
    //   57: dup
    //   58: aload_0
    //   59: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   62: areturn
    //   63: aload_3
    //   64: iconst_0
    //   65: aaload
    //   66: checkcast java/lang/Integer
    //   69: invokevirtual intValue : ()I
    //   72: istore #4
    //   74: aload_3
    //   75: iconst_1
    //   76: aaload
    //   77: checkcast java/lang/String
    //   80: new java/lang/StringBuilder
    //   83: dup
    //   84: dup2_x1
    //   85: pop2
    //   86: invokespecial <init> : (Ljava/lang/String;)V
    //   89: ldc_w 1332153782
    //   92: goto -> 715
    //   95: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   98: goto -> 514
    //   101: ldc_w 65534
    //   104: goto -> 1240
    //   107: pop
    //   108: goto -> 1264
    //   111: iand
    //   112: goto -> 493
    //   115: ldc_w 1870338368
    //   118: goto -> 368
    //   121: ldc_w 942601637
    //   124: goto -> 248
    //   127: iconst_0
    //   128: goto -> 706
    //   131: bipush #116
    //   133: goto -> 800
    //   136: isub
    //   137: goto -> 385
    //   140: ldc_w 807218128
    //   143: goto -> 854
    //   146: dup
    //   147: goto -> 48
    //   150: new java/lang/UnsupportedOperationException
    //   153: dup
    //   154: ldc_w 'Unsupported handle type!'
    //   157: invokespecial <init> : (Ljava/lang/String;)V
    //   160: athrow
    //   161: ldc_w 411067561
    //   164: goto -> 777
    //   167: iconst_0
    //   168: goto -> 868
    //   171: ldc 63488
    //   173: iand
    //   174: goto -> 1359
    //   177: iadd
    //   178: goto -> 391
    //   181: bipush #6
    //   183: goto -> 378
    //   186: ldc_w 1367815440
    //   189: goto -> 214
    //   192: iadd
    //   193: goto -> 1210
    //   196: pop
    //   197: goto -> 675
    //   200: ixor
    //   201: goto -> 850
    //   204: ldc_w 1955708620
    //   207: goto -> 883
    //   210: ishr
    //   211: goto -> 818
    //   214: ixor
    //   215: goto -> 1274
    //   218: ldc_w 1367815440
    //   221: goto -> 927
    //   224: iadd
    //   225: goto -> 351
    //   228: ior
    //   229: goto -> 893
    //   232: bipush #44
    //   234: goto -> 436
    //   237: ldc_w 65534
    //   240: iand
    //   241: goto -> 1393
    //   244: ishl
    //   245: goto -> 1206
    //   248: ixor
    //   249: goto -> 1398
    //   252: ldc_w 39913525
    //   255: goto -> 1385
    //   258: ixor
    //   259: goto -> 1313
    //   262: bipush #56
    //   264: goto -> 964
    //   267: sipush #236
    //   270: goto -> 1006
    //   273: goto -> 1199
    //   276: iand
    //   277: goto -> 301
    //   280: ishl
    //   281: goto -> 663
    //   284: ixor
    //   285: goto -> 404
    //   288: goto -> 743
    //   291: sipush #147
    //   294: goto -> 1183
    //   297: ishl
    //   298: goto -> 984
    //   301: bipush #13
    //   303: goto -> 1110
    //   306: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   309: goto -> 514
    //   312: dup2_x2
    //   313: pop2
    //   314: dup2_x2
    //   315: dup2_x1
    //   316: pop2
    //   317: invokevirtual setCharAt : (IC)V
    //   320: goto -> 643
    //   323: sipush #251
    //   326: goto -> 1169
    //   329: ldc_w 1733737821
    //   332: goto -> 1106
    //   335: iadd
    //   336: goto -> 1341
    //   339: ldc_w 1478104247
    //   342: goto -> 682
    //   345: ldc_w 1955708620
    //   348: goto -> 177
    //   351: ldc_w 725017309
    //   354: goto -> 510
    //   357: ldc_w 665589205
    //   360: goto -> 879
    //   363: ldc 64512
    //   365: goto -> 824
    //   368: isub
    //   369: goto -> 931
    //   372: sipush #228
    //   375: goto -> 739
    //   378: ishr
    //   379: swap
    //   380: bipush #10
    //   382: goto -> 297
    //   385: sipush #229
    //   388: goto -> 814
    //   391: ldc_w 1478083997
    //   394: goto -> 468
    //   397: dup
    //   398: ifnonnull -> 514
    //   401: goto -> 671
    //   404: ldc_w 1241048301
    //   407: goto -> 1070
    //   410: ixor
    //   411: goto -> 262
    //   414: isub
    //   415: goto -> 787
    //   418: dup
    //   419: goto -> 101
    //   422: dup
    //   423: getstatic gj.vej : [Ljava/lang/invoke/MethodHandle;
    //   426: swap
    //   427: iload #10
    //   429: goto -> 345
    //   432: ior
    //   433: goto -> 912
    //   436: ixor
    //   437: goto -> 488
    //   440: dup
    //   441: goto -> 1022
    //   444: isub
    //   445: goto -> 186
    //   448: dup
    //   449: goto -> 171
    //   452: dup
    //   453: goto -> 551
    //   456: ixor
    //   457: goto -> 33
    //   460: iand
    //   461: goto -> 701
    //   464: ixor
    //   465: goto -> 1335
    //   468: iadd
    //   469: goto -> 541
    //   472: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   475: goto -> 514
    //   478: ixor
    //   479: goto -> 504
    //   482: swap
    //   483: iconst_5
    //   484: ishl
    //   485: goto -> 1082
    //   488: bipush #52
    //   490: goto -> 410
    //   493: swap
    //   494: dup
    //   495: invokevirtual length : ()I
    //   498: swap
    //   499: dup_x2
    //   500: pop
    //   501: goto -> 1195
    //   504: ldc_w 2132660778
    //   507: goto -> 1280
    //   510: iadd
    //   511: goto -> 838
    //   514: iload #11
    //   516: ifeq -> 422
    //   519: goto -> 273
    //   522: nop
    //   523: nop
    //   524: nop
    //   525: nop
    //   526: nop
    //   527: athrow
    //   528: ishr
    //   529: swap
    //   530: iconst_3
    //   531: goto -> 280
    //   534: ixor
    //   535: goto -> 584
    //   538: goto -> 1229
    //   541: ldc_w 942601637
    //   544: goto -> 284
    //   547: ixor
    //   548: goto -> 339
    //   551: ldc_w 57344
    //   554: goto -> 1270
    //   557: ldc_w -309441830
    //   560: goto -> 796
    //   563: iadd
    //   564: goto -> 121
    //   567: ldc_w 57344
    //   570: goto -> 276
    //   573: i2c
    //   574: goto -> 647
    //   577: swap
    //   578: bipush #15
    //   580: ishl
    //   581: goto -> 432
    //   584: lookupswitch default -> 150, 627911033 -> 472, 1150624302 -> 27, 1547062824 -> 306, 1701154315 -> 95
    //   628: swap
    //   629: dup
    //   630: invokevirtual length : ()I
    //   633: swap
    //   634: dup_x2
    //   635: pop
    //   636: goto -> 1002
    //   639: ior
    //   640: goto -> 161
    //   643: pop
    //   644: goto -> 862
    //   647: dup
    //   648: dup2_x2
    //   649: pop2
    //   650: dup2_x2
    //   651: dup2_x1
    //   652: pop2
    //   653: invokevirtual setCharAt : (IC)V
    //   656: goto -> 107
    //   659: iadd
    //   660: goto -> 828
    //   663: ior
    //   664: goto -> 232
    //   667: dup
    //   668: goto -> 1351
    //   671: pop
    //   672: goto -> 876
    //   675: dup2
    //   676: invokevirtual charAt : (I)C
    //   679: goto -> 858
    //   682: isub
    //   683: goto -> 357
    //   686: bipush #79
    //   688: goto -> 1078
    //   691: isub
    //   692: goto -> 1191
    //   695: ldc_w 1834864621
    //   698: goto -> 659
    //   701: bipush #10
    //   703: goto -> 760
    //   706: ior
    //   707: goto -> 252
    //   710: bipush #70
    //   712: goto -> 691
    //   715: ldc_w -1919284273
    //   718: goto -> 210
    //   721: ixor
    //   722: goto -> 1086
    //   725: if_icmpge -> 1284
    //   728: goto -> 196
    //   731: getstatic gj.vej : [Ljava/lang/invoke/MethodHandle;
    //   734: iload #10
    //   736: goto -> 204
    //   739: iadd
    //   740: goto -> 1255
    //   743: iconst_0
    //   744: istore #11
    //   746: aload_3
    //   747: iconst_4
    //   748: aaload
    //   749: checkcast java/lang/Integer
    //   752: invokevirtual intValue : ()I
    //   755: istore #10
    //   757: goto -> 731
    //   760: ishr
    //   761: swap
    //   762: bipush #6
    //   764: goto -> 1377
    //   767: if_icmpge -> 1133
    //   770: goto -> 998
    //   773: ishl
    //   774: goto -> 228
    //   777: iand
    //   778: goto -> 335
    //   781: if_icmpge -> 1043
    //   784: goto -> 19
    //   787: bipush #48
    //   789: goto -> 258
    //   792: iadd
    //   793: goto -> 267
    //   796: isub
    //   797: goto -> 1173
    //   800: ixor
    //   801: goto -> 936
    //   804: ior
    //   805: goto -> 9
    //   808: ldc_w 1197819191
    //   811: goto -> 224
    //   814: ixor
    //   815: goto -> 710
    //   818: ldc_w 40654
    //   821: goto -> 1355
    //   824: iand
    //   825: goto -> 968
    //   828: ldc_w 660456047
    //   831: goto -> 948
    //   834: aaload
    //   835: goto -> 397
    //   838: ldc_w 1870338368
    //   841: goto -> 1260
    //   844: ldc_w 223694538
    //   847: goto -> 547
    //   850: iconst_0
    //   851: goto -> 1120
    //   854: iadd
    //   855: goto -> 916
    //   858: dup
    //   859: goto -> 237
    //   862: ldc_w 374729695
    //   865: goto -> 557
    //   868: ior
    //   869: goto -> 1100
    //   872: ixor
    //   873: goto -> 1026
    //   876: goto -> 63
    //   879: isub
    //   880: goto -> 1030
    //   883: iadd
    //   884: goto -> 1325
    //   887: sipush #173
    //   890: goto -> 464
    //   893: dup
    //   894: goto -> 922
    //   897: dup
    //   898: goto -> 901
    //   901: dup2_x2
    //   902: pop2
    //   903: dup2_x2
    //   904: dup2_x1
    //   905: pop2
    //   906: invokevirtual setCharAt : (IC)V
    //   909: goto -> 1389
    //   912: dup
    //   913: goto -> 363
    //   916: ldc_w 1197819191
    //   919: goto -> 1179
    //   922: ldc 64512
    //   924: goto -> 460
    //   927: ixor
    //   928: goto -> 13
    //   931: swap
    //   932: aastore
    //   933: goto -> 1199
    //   936: bipush #60
    //   938: goto -> 23
    //   941: dup2
    //   942: invokevirtual charAt : (I)C
    //   945: goto -> 1344
    //   948: isub
    //   949: goto -> 958
    //   952: sipush #187
    //   955: goto -> 1074
    //   958: ldc_w 815497333
    //   961: goto -> 1373
    //   964: iadd
    //   965: goto -> 131
    //   968: bipush #10
    //   970: goto -> 1015
    //   973: ldc_w 1777231197
    //   976: goto -> 39
    //   979: bipush #20
    //   981: goto -> 721
    //   984: ior
    //   985: goto -> 686
    //   988: ldc_w 725017309
    //   991: goto -> 1365
    //   994: ixor
    //   995: goto -> 140
    //   998: pop
    //   999: goto -> 941
    //   1002: dup2
    //   1003: goto -> 725
    //   1006: iadd
    //   1007: goto -> 979
    //   1010: bipush #33
    //   1012: goto -> 414
    //   1015: ishr
    //   1016: swap
    //   1017: bipush #6
    //   1019: goto -> 244
    //   1022: iadd
    //   1023: goto -> 167
    //   1026: iadd
    //   1027: goto -> 538
    //   1030: ldc_w 406247048
    //   1033: goto -> 478
    //   1036: ishr
    //   1037: swap
    //   1038: bipush #15
    //   1040: goto -> 1187
    //   1043: pop2
    //   1044: invokevirtual toString : ()Ljava/lang/String;
    //   1047: astore #5
    //   1049: aload_3
    //   1050: iconst_2
    //   1051: aaload
    //   1052: checkcast java/lang/String
    //   1055: new java/lang/StringBuilder
    //   1058: dup
    //   1059: dup2_x1
    //   1060: pop2
    //   1061: invokespecial <init> : (Ljava/lang/String;)V
    //   1064: ldc_w 1486888131
    //   1067: goto -> 440
    //   1070: isub
    //   1071: goto -> 218
    //   1074: ixor
    //   1075: goto -> 146
    //   1078: isub
    //   1079: goto -> 291
    //   1082: ior
    //   1083: goto -> 452
    //   1086: sipush #210
    //   1089: goto -> 1129
    //   1092: iconst_1
    //   1093: goto -> 639
    //   1096: iconst_1
    //   1097: goto -> 1036
    //   1100: ldc_w 1083573304
    //   1103: goto -> 111
    //   1106: dup
    //   1107: goto -> 1369
    //   1110: ishr
    //   1111: swap
    //   1112: iconst_3
    //   1113: goto -> 773
    //   1116: ior
    //   1117: goto -> 952
    //   1120: ior
    //   1121: goto -> 3
    //   1124: bipush #13
    //   1126: goto -> 528
    //   1129: ixor
    //   1130: goto -> 323
    //   1133: pop2
    //   1134: invokevirtual toString : ()Ljava/lang/String;
    //   1137: iconst_0
    //   1138: ldc gj
    //   1140: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1143: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1146: astore #6
    //   1148: aload_3
    //   1149: iconst_3
    //   1150: aaload
    //   1151: checkcast java/lang/String
    //   1154: new java/lang/StringBuilder
    //   1157: dup
    //   1158: dup2_x1
    //   1159: pop2
    //   1160: invokespecial <init> : (Ljava/lang/String;)V
    //   1163: ldc_w -1286680549
    //   1166: goto -> 1223
    //   1169: ixor
    //   1170: goto -> 1010
    //   1173: ldc_w 684171524
    //   1176: goto -> 872
    //   1179: iadd
    //   1180: goto -> 988
    //   1183: ixor
    //   1184: goto -> 573
    //   1187: ishl
    //   1188: goto -> 804
    //   1191: dup
    //   1192: goto -> 567
    //   1195: dup2
    //   1196: goto -> 767
    //   1199: aload_2
    //   1200: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1203: goto -> 53
    //   1206: ior
    //   1207: goto -> 372
    //   1210: goto -> 628
    //   1213: iadd
    //   1214: goto -> 808
    //   1217: ldc_w 1081390599
    //   1220: goto -> 534
    //   1223: ldc_w -622020825
    //   1226: goto -> 200
    //   1229: swap
    //   1230: dup
    //   1231: invokevirtual length : ()I
    //   1234: swap
    //   1235: dup_x2
    //   1236: pop
    //   1237: goto -> 1317
    //   1240: iand
    //   1241: goto -> 1096
    //   1244: dup2
    //   1245: invokevirtual charAt : (I)C
    //   1248: goto -> 448
    //   1251: dup
    //   1252: goto -> 312
    //   1255: bipush #102
    //   1257: goto -> 792
    //   1260: isub
    //   1261: goto -> 834
    //   1264: ldc_w -620377041
    //   1267: goto -> 667
    //   1270: iand
    //   1271: goto -> 1124
    //   1274: ldc_w 471492239
    //   1277: goto -> 456
    //   1280: isub
    //   1281: goto -> 973
    //   1284: pop2
    //   1285: invokevirtual toString : ()Ljava/lang/String;
    //   1288: ldc gj
    //   1290: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1293: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1296: invokevirtual returnType : ()Ljava/lang/Class;
    //   1299: astore #7
    //   1301: aload_0
    //   1302: aload #6
    //   1304: aload #5
    //   1306: aload #7
    //   1308: iload #4
    //   1310: goto -> 844
    //   1313: i2c
    //   1314: goto -> 897
    //   1317: dup2
    //   1318: goto -> 781
    //   1321: iand
    //   1322: goto -> 181
    //   1325: ldc_w 1478083997
    //   1328: goto -> 563
    //   1331: iadd
    //   1332: goto -> 418
    //   1335: sipush #179
    //   1338: goto -> 1331
    //   1341: goto -> 493
    //   1344: sipush #198
    //   1347: iadd
    //   1348: goto -> 43
    //   1351: ishl
    //   1352: goto -> 1092
    //   1355: ixor
    //   1356: goto -> 1229
    //   1359: bipush #11
    //   1361: ishr
    //   1362: goto -> 482
    //   1365: iadd
    //   1366: goto -> 115
    //   1369: imul
    //   1370: goto -> 127
    //   1373: iadd
    //   1374: goto -> 1217
    //   1377: ishl
    //   1378: goto -> 1116
    //   1381: iand
    //   1382: goto -> 628
    //   1385: iand
    //   1386: goto -> 192
    //   1389: pop
    //   1390: goto -> 329
    //   1393: iconst_1
    //   1394: ishr
    //   1395: goto -> 577
    //   1398: ldc_w 1241048301
    //   1401: goto -> 444
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\gj.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */