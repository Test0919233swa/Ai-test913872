import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum fu {
  duj, sej;
  
  public static final MethodHandle[] dgk;
  
  static {
    // Byte code:
    //   0: ldc -1267459719
    //   2: dup
    //   3: ishr
    //   4: iconst_5
    //   5: ior
    //   6: bipush #47
    //   8: iand
    //   9: anewarray java/lang/invoke/MethodHandle
    //   12: putstatic fu.dgk : [Ljava/lang/invoke/MethodHandle;
    //   15: goto -> 130
    //   18: swap
    //   19: ldc -1839350953
    //   21: ldc -103105734
    //   23: ixor
    //   24: iconst_1
    //   25: ior
    //   26: ldc -1876939625
    //   28: iand
    //   29: dup2
    //   30: if_icmpge -> 100
    //   33: pop
    //   34: dup2
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   40: dup
    //   41: ldc 61440
    //   43: iand
    //   44: bipush #12
    //   46: ishr
    //   47: swap
    //   48: iconst_4
    //   49: ishl
    //   50: ior
    //   51: dup
    //   52: ldc 61440
    //   54: iand
    //   55: bipush #12
    //   57: ishr
    //   58: swap
    //   59: iconst_4
    //   60: ishl
    //   61: ior
    //   62: sipush #150
    //   65: ixor
    //   66: sipush #138
    //   69: ixor
    //   70: sipush #171
    //   73: isub
    //   74: i2c
    //   75: dup
    //   76: dup2_x2
    //   77: pop2
    //   78: dup2_x2
    //   79: dup2_x1
    //   80: pop2
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   86: pop
    //   87: ldc -60356773
    //   89: ldc -142764272
    //   91: imul
    //   92: ldc -264887631
    //   94: ixor
    //   95: iadd
    //   96: swap
    //   97: goto -> 18
    //   100: pop2
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   106: iconst_1
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   112: checkcast fu
    //   115: putstatic fu.sej : Lfu;
    //   118: <illegal opcode> JNT : ()[Lfu;
    //   123: checkcast [Lfu;
    //   126: putstatic fu.ft : [Lfu;
    //   129: return
    //   130: goto -> 213
    //   133: swap
    //   134: ldc 1151993467
    //   136: ldc 2011616283
    //   138: imul
    //   139: ldc 181308157
    //   141: ixor
    //   142: dup2
    //   143: if_icmpge -> 237
    //   146: pop
    //   147: dup2
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   153: dup
    //   154: ldc 65528
    //   156: iand
    //   157: iconst_3
    //   158: ishr
    //   159: swap
    //   160: bipush #13
    //   162: ishl
    //   163: ior
    //   164: sipush #207
    //   167: isub
    //   168: dup
    //   169: ldc 63488
    //   171: iand
    //   172: bipush #11
    //   174: ishr
    //   175: swap
    //   176: iconst_5
    //   177: ishl
    //   178: ior
    //   179: sipush #197
    //   182: iadd
    //   183: sipush #195
    //   186: iadd
    //   187: i2c
    //   188: dup
    //   189: dup2_x2
    //   190: pop2
    //   191: dup2_x2
    //   192: dup2_x1
    //   193: pop2
    //   194: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   199: pop
    //   200: ldc 543852657
    //   202: ldc -798393536
    //   204: ixor
    //   205: ldc -268176592
    //   207: ixor
    //   208: iadd
    //   209: swap
    //   210: goto -> 133
    //   213: ldc -924195582
    //   215: ldc -263635522
    //   217: ldc 1235136903
    //   219: ixor
    //   220: iushr
    //   221: bipush #100
    //   223: ixor
    //   224: ldc '䘩蘯옯䘳'
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   231: checkcast java/lang/StringBuilder
    //   234: goto -> 133
    //   237: pop2
    //   238: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   243: iconst_0
    //   244: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   249: checkcast fu
    //   252: putstatic fu.duj : Lfu;
    //   255: ldc -91631269
    //   257: ldc -953659420
    //   259: iushr
    //   260: iconst_0
    //   261: ior
    //   262: ldc -263126806
    //   264: iand
    //   265: ldc 'ࠁก༁́'
    //   267: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   272: checkcast java/lang/StringBuilder
    //   275: goto -> 18
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 193
    //   3: ldc 35317
    //   5: goto -> 966
    //   8: sipush #155
    //   11: goto -> 825
    //   14: dup
    //   15: ifnonnull -> 286
    //   18: goto -> 1290
    //   21: isub
    //   22: goto -> 335
    //   25: sipush #198
    //   28: goto -> 1243
    //   31: goto -> 635
    //   34: ior
    //   35: goto -> 1237
    //   38: aload_0
    //   39: aload #7
    //   41: aload #5
    //   43: aload #6
    //   45: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   48: goto -> 286
    //   51: bipush #31
    //   53: goto -> 691
    //   56: ixor
    //   57: goto -> 275
    //   60: ior
    //   61: goto -> 740
    //   64: pop
    //   65: goto -> 496
    //   68: bipush #104
    //   70: goto -> 446
    //   73: ishl
    //   74: goto -> 34
    //   77: iconst_0
    //   78: goto -> 1276
    //   81: sipush #241
    //   84: goto -> 178
    //   87: iadd
    //   88: goto -> 782
    //   91: aload_3
    //   92: iconst_4
    //   93: aaload
    //   94: checkcast java/lang/Integer
    //   97: invokevirtual intValue : ()I
    //   100: istore #10
    //   102: goto -> 246
    //   105: iand
    //   106: goto -> 627
    //   109: ishl
    //   110: goto -> 1078
    //   113: sipush #199
    //   116: goto -> 732
    //   119: pop
    //   120: goto -> 1219
    //   123: ldc 704579658
    //   125: goto -> 413
    //   128: ldc 1954670812
    //   130: goto -> 1266
    //   133: ior
    //   134: goto -> 1270
    //   137: iand
    //   138: goto -> 161
    //   141: ixor
    //   142: goto -> 350
    //   145: ixor
    //   146: goto -> 156
    //   149: dup2
    //   150: invokevirtual charAt : (I)C
    //   153: goto -> 1042
    //   156: ldc 289784728
    //   158: goto -> 21
    //   161: bipush #12
    //   163: goto -> 951
    //   166: iadd
    //   167: goto -> 829
    //   170: iand
    //   171: goto -> 820
    //   174: pop
    //   175: goto -> 123
    //   178: isub
    //   179: goto -> 1164
    //   182: swap
    //   183: dup
    //   184: invokevirtual length : ()I
    //   187: swap
    //   188: dup_x2
    //   189: pop
    //   190: goto -> 305
    //   193: goto -> 91
    //   196: dup
    //   197: goto -> 436
    //   200: bipush #13
    //   202: goto -> 542
    //   205: ldc -291780934
    //   207: goto -> 422
    //   210: ldc 65534
    //   212: goto -> 623
    //   215: aload_3
    //   216: iconst_0
    //   217: aaload
    //   218: checkcast java/lang/Integer
    //   221: invokevirtual intValue : ()I
    //   224: istore #4
    //   226: aload_3
    //   227: iconst_1
    //   228: aaload
    //   229: checkcast java/lang/String
    //   232: new java/lang/StringBuilder
    //   235: dup
    //   236: dup2_x1
    //   237: pop2
    //   238: invokespecial <init> : (Ljava/lang/String;)V
    //   241: ldc -1980397818
    //   243: goto -> 970
    //   246: getstatic fu.dgk : [Ljava/lang/invoke/MethodHandle;
    //   249: iload #10
    //   251: goto -> 1255
    //   254: ixor
    //   255: goto -> 1107
    //   258: ldc 61440
    //   260: goto -> 137
    //   263: sipush #222
    //   266: goto -> 631
    //   269: bipush #96
    //   271: ixor
    //   272: goto -> 486
    //   275: ldc 408895989
    //   277: goto -> 723
    //   280: sipush #172
    //   283: goto -> 1053
    //   286: dup
    //   287: getstatic fu.dgk : [Ljava/lang/invoke/MethodHandle;
    //   290: swap
    //   291: iload #10
    //   293: goto -> 561
    //   296: iconst_0
    //   297: goto -> 393
    //   300: ldc 1799950659
    //   302: goto -> 141
    //   305: dup2
    //   306: goto -> 1086
    //   309: aaload
    //   310: goto -> 14
    //   313: iadd
    //   314: goto -> 1018
    //   317: ldc 1644040743
    //   319: goto -> 56
    //   322: ldc 2093550589
    //   324: goto -> 418
    //   327: pop
    //   328: goto -> 205
    //   331: ior
    //   332: goto -> 1021
    //   335: ldc 355149341
    //   337: goto -> 1156
    //   340: ixor
    //   341: goto -> 1082
    //   344: sipush #186
    //   347: goto -> 87
    //   350: ldc 1915313872
    //   352: goto -> 1251
    //   355: ixor
    //   356: goto -> 344
    //   359: new java/lang/UnsupportedOperationException
    //   362: dup
    //   363: ldc 'Unsupported handle type!'
    //   365: invokespecial <init> : (Ljava/lang/String;)V
    //   368: athrow
    //   369: isub
    //   370: goto -> 515
    //   373: pop2
    //   374: invokevirtual toString : ()Ljava/lang/String;
    //   377: iconst_0
    //   378: ldc fu
    //   380: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   383: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   386: astore #7
    //   388: iload #4
    //   390: goto -> 906
    //   393: iadd
    //   394: goto -> 280
    //   397: dup
    //   398: goto -> 258
    //   401: iadd
    //   402: goto -> 870
    //   405: ishr
    //   406: goto -> 1190
    //   409: iconst_1
    //   410: goto -> 889
    //   413: ldc -1707373532
    //   415: goto -> 1209
    //   418: iushr
    //   419: goto -> 77
    //   422: ldc 1853155114
    //   424: goto -> 1092
    //   427: pop
    //   428: goto -> 149
    //   431: ldc 1915313872
    //   433: goto -> 754
    //   436: ldc 65024
    //   438: goto -> 170
    //   441: ldc 1644040743
    //   443: goto -> 619
    //   446: ixor
    //   447: goto -> 957
    //   450: iadd
    //   451: goto -> 962
    //   454: dup2_x2
    //   455: pop2
    //   456: dup2_x2
    //   457: dup2_x1
    //   458: pop2
    //   459: invokevirtual setCharAt : (IC)V
    //   462: goto -> 174
    //   465: aload_2
    //   466: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   469: goto -> 660
    //   472: ldc 1799950659
    //   474: goto -> 947
    //   477: isub
    //   478: goto -> 309
    //   481: ldc 1111266587
    //   483: goto -> 538
    //   486: bipush #30
    //   488: goto -> 881
    //   491: ldc 1515262699
    //   493: goto -> 166
    //   496: ldc -1563928127
    //   498: goto -> 1213
    //   501: sipush #140
    //   504: goto -> 340
    //   507: ixor
    //   508: goto -> 481
    //   511: iadd
    //   512: goto -> 716
    //   515: ldc 898457517
    //   517: goto -> 1096
    //   520: ixor
    //   521: goto -> 128
    //   524: ixor
    //   525: goto -> 727
    //   528: if_icmpge -> 373
    //   531: goto -> 652
    //   534: ior
    //   535: goto -> 1286
    //   538: ixor
    //   539: goto -> 441
    //   542: ishr
    //   543: swap
    //   544: iconst_3
    //   545: goto -> 996
    //   548: iconst_3
    //   549: ishr
    //   550: goto -> 1100
    //   553: ixor
    //   554: goto -> 680
    //   557: iadd
    //   558: goto -> 491
    //   561: ldc 717719297
    //   563: goto -> 615
    //   566: ixor
    //   567: goto -> 1280
    //   570: iadd
    //   571: goto -> 1169
    //   574: ixor
    //   575: goto -> 313
    //   578: pop2
    //   579: invokevirtual toString : ()Ljava/lang/String;
    //   582: astore #5
    //   584: aload_3
    //   585: iconst_2
    //   586: aaload
    //   587: checkcast java/lang/String
    //   590: new java/lang/StringBuilder
    //   593: dup
    //   594: dup2_x1
    //   595: pop2
    //   596: invokespecial <init> : (Ljava/lang/String;)V
    //   599: ldc 642754337
    //   601: goto -> 322
    //   604: ishr
    //   605: swap
    //   606: bipush #7
    //   608: goto -> 1030
    //   611: ior
    //   612: goto -> 196
    //   615: iadd
    //   616: goto -> 767
    //   619: ixor
    //   620: goto -> 1009
    //   623: iand
    //   624: goto -> 409
    //   627: iadd
    //   628: goto -> 720
    //   631: iadd
    //   632: goto -> 68
    //   635: swap
    //   636: dup
    //   637: invokevirtual length : ()I
    //   640: swap
    //   641: dup_x2
    //   642: pop
    //   643: goto -> 1247
    //   646: if_icmpge -> 912
    //   649: goto -> 119
    //   652: pop
    //   653: goto -> 1194
    //   656: iand
    //   657: goto -> 851
    //   660: astore_0
    //   661: new java/lang/invoke/MutableCallSite
    //   664: dup
    //   665: aload_0
    //   666: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   669: areturn
    //   670: ldc 1245705263
    //   672: goto -> 369
    //   675: swap
    //   676: aastore
    //   677: goto -> 465
    //   680: ldc 1111266587
    //   682: goto -> 841
    //   685: sipush #199
    //   688: goto -> 355
    //   691: isub
    //   692: goto -> 397
    //   695: isub
    //   696: goto -> 685
    //   699: ldc 2096399969
    //   701: goto -> 988
    //   704: dup
    //   705: dup2_x2
    //   706: pop2
    //   707: dup2_x2
    //   708: dup2_x1
    //   709: pop2
    //   710: invokevirtual setCharAt : (IC)V
    //   713: goto -> 327
    //   716: i2c
    //   717: goto -> 808
    //   720: goto -> 182
    //   723: isub
    //   724: goto -> 675
    //   727: bipush #14
    //   729: goto -> 401
    //   732: isub
    //   733: goto -> 263
    //   736: dup
    //   737: goto -> 210
    //   740: ldc 990136721
    //   742: goto -> 105
    //   745: iadd
    //   746: goto -> 835
    //   749: ldc 753662925
    //   751: goto -> 763
    //   754: iadd
    //   755: goto -> 749
    //   758: ldc -846948738
    //   760: goto -> 405
    //   763: ixor
    //   764: goto -> 876
    //   767: ldc 683258429
    //   769: goto -> 902
    //   772: ldc_w -1373081467
    //   775: goto -> 574
    //   778: iand
    //   779: goto -> 200
    //   782: bipush #63
    //   784: goto -> 1026
    //   787: aload_0
    //   788: aload #7
    //   790: aload #5
    //   792: aload #6
    //   794: ldc fu
    //   796: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   799: goto -> 286
    //   802: ldc 65528
    //   804: iand
    //   805: goto -> 548
    //   808: dup
    //   809: dup2_x2
    //   810: pop2
    //   811: dup2_x2
    //   812: dup2_x1
    //   813: pop2
    //   814: invokevirtual setCharAt : (IC)V
    //   817: goto -> 64
    //   820: bipush #9
    //   822: goto -> 604
    //   825: iadd
    //   826: goto -> 736
    //   829: ldc_w 2142931566
    //   832: goto -> 254
    //   835: sipush #158
    //   838: goto -> 450
    //   841: ixor
    //   842: goto -> 317
    //   845: ldc_w 346132562
    //   848: goto -> 553
    //   851: swap
    //   852: dup
    //   853: invokevirtual length : ()I
    //   856: swap
    //   857: dup_x2
    //   858: pop
    //   859: goto -> 1160
    //   862: iushr
    //   863: goto -> 3
    //   866: isub
    //   867: goto -> 1260
    //   870: sipush #142
    //   873: goto -> 511
    //   876: ldc 1954670812
    //   878: goto -> 1175
    //   881: iadd
    //   882: goto -> 296
    //   885: ixor
    //   886: goto -> 635
    //   889: ishr
    //   890: swap
    //   891: bipush #15
    //   893: goto -> 73
    //   896: ldc_w 57344
    //   899: goto -> 778
    //   902: iadd
    //   903: goto -> 300
    //   906: ldc_w 529936881
    //   909: goto -> 566
    //   912: pop2
    //   913: invokevirtual toString : ()Ljava/lang/String;
    //   916: ldc fu
    //   918: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   921: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   924: astore #6
    //   926: aload_3
    //   927: iconst_3
    //   928: aaload
    //   929: checkcast java/lang/String
    //   932: new java/lang/StringBuilder
    //   935: dup
    //   936: dup2_x1
    //   937: pop2
    //   938: invokespecial <init> : (Ljava/lang/String;)V
    //   941: ldc_w -461615012
    //   944: goto -> 758
    //   947: ixor
    //   948: goto -> 431
    //   951: ishr
    //   952: swap
    //   953: iconst_4
    //   954: goto -> 109
    //   957: bipush #15
    //   959: goto -> 570
    //   962: dup
    //   963: goto -> 896
    //   966: ixor
    //   967: goto -> 182
    //   970: ldc_w -770905680
    //   973: goto -> 862
    //   976: ldc_w -1765562298
    //   979: goto -> 656
    //   982: ldc_w 1758048423
    //   985: goto -> 557
    //   988: iadd
    //   989: goto -> 670
    //   992: dup
    //   993: goto -> 454
    //   996: ishl
    //   997: goto -> 611
    //   1000: ldc 753662925
    //   1002: goto -> 520
    //   1005: i2c
    //   1006: goto -> 704
    //   1009: ldc 408895989
    //   1011: goto -> 477
    //   1014: iconst_1
    //   1015: goto -> 60
    //   1018: goto -> 851
    //   1021: bipush #18
    //   1023: goto -> 1074
    //   1026: ixor
    //   1027: goto -> 51
    //   1030: ishl
    //   1031: goto -> 1201
    //   1034: iadd
    //   1035: goto -> 31
    //   1038: iadd
    //   1039: goto -> 472
    //   1042: dup
    //   1043: goto -> 802
    //   1046: sipush #216
    //   1049: ixor
    //   1050: goto -> 113
    //   1053: iadd
    //   1054: goto -> 8
    //   1057: iadd
    //   1058: goto -> 1226
    //   1061: aload_0
    //   1062: aload #7
    //   1064: aload #5
    //   1066: aload #6
    //   1068: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1071: goto -> 286
    //   1074: ixor
    //   1075: goto -> 81
    //   1078: ior
    //   1079: goto -> 501
    //   1082: i2c
    //   1083: goto -> 992
    //   1086: if_icmpge -> 578
    //   1089: goto -> 427
    //   1092: imul
    //   1093: goto -> 772
    //   1096: iadd
    //   1097: goto -> 982
    //   1100: swap
    //   1101: bipush #13
    //   1103: ishl
    //   1104: goto -> 331
    //   1107: lookupswitch default -> 359, 301905426 -> 1179, 1165837386 -> 787, 1183207104 -> 1061, 1219654752 -> 38, 1590320721 -> 1061
    //   1156: iadd
    //   1157: goto -> 699
    //   1160: dup2
    //   1161: goto -> 646
    //   1164: bipush #95
    //   1166: goto -> 695
    //   1169: sipush #130
    //   1172: goto -> 745
    //   1175: ixor
    //   1176: goto -> 1231
    //   1179: aload_0
    //   1180: aload #7
    //   1182: aload #6
    //   1184: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1187: goto -> 286
    //   1190: iconst_m1
    //   1191: goto -> 885
    //   1194: dup2
    //   1195: invokevirtual charAt : (I)C
    //   1198: goto -> 269
    //   1201: ior
    //   1202: goto -> 25
    //   1205: iand
    //   1206: goto -> 1034
    //   1209: iadd
    //   1210: goto -> 1014
    //   1213: ldc_w -1022944871
    //   1216: goto -> 534
    //   1219: dup2
    //   1220: invokevirtual charAt : (I)C
    //   1223: goto -> 1046
    //   1226: ldc 683258429
    //   1228: goto -> 1038
    //   1231: ldc_w 346132562
    //   1234: goto -> 507
    //   1237: sipush #205
    //   1240: goto -> 866
    //   1243: isub
    //   1244: goto -> 1005
    //   1247: dup2
    //   1248: goto -> 528
    //   1251: iadd
    //   1252: goto -> 1000
    //   1255: ldc 717719297
    //   1257: goto -> 1057
    //   1260: sipush #179
    //   1263: goto -> 524
    //   1266: ixor
    //   1267: goto -> 845
    //   1270: ldc_w 204513825
    //   1273: goto -> 1205
    //   1276: ior
    //   1277: goto -> 976
    //   1280: ldc_w 82311838
    //   1283: goto -> 145
    //   1286: iconst_1
    //   1287: goto -> 133
    //   1290: pop
    //   1291: goto -> 215
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1214
    //   3: sipush #226
    //   6: goto -> 974
    //   9: ldc_w 1140933797
    //   12: goto -> 761
    //   15: dup2
    //   16: goto -> 349
    //   19: pop
    //   20: goto -> 1123
    //   23: bipush #55
    //   25: goto -> 564
    //   28: ldc_w 1444469080
    //   31: goto -> 374
    //   34: ldc_w 418573764
    //   37: goto -> 910
    //   40: sipush #181
    //   43: goto -> 662
    //   46: ior
    //   47: goto -> 1338
    //   50: ldc_w 1686993642
    //   53: goto -> 897
    //   56: i2c
    //   57: goto -> 1080
    //   60: pop2
    //   61: invokevirtual toString : ()Ljava/lang/String;
    //   64: ldc fu
    //   66: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   69: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   72: invokevirtual returnType : ()Ljava/lang/Class;
    //   75: astore #7
    //   77: aload_0
    //   78: aload #6
    //   80: aload #5
    //   82: aload #7
    //   84: iload #4
    //   86: goto -> 598
    //   89: aload_2
    //   90: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   93: goto -> 986
    //   96: isub
    //   97: goto -> 427
    //   100: ldc_w -304405469
    //   103: goto -> 1322
    //   106: isub
    //   107: goto -> 324
    //   110: iadd
    //   111: goto -> 202
    //   114: swap
    //   115: aastore
    //   116: goto -> 89
    //   119: ishr
    //   120: swap
    //   121: iconst_2
    //   122: goto -> 1233
    //   125: ldc_w 1746073922
    //   128: goto -> 1223
    //   131: ldc_w 188466243
    //   134: goto -> 106
    //   137: pop2
    //   138: invokevirtual toString : ()Ljava/lang/String;
    //   141: astore #5
    //   143: aload_3
    //   144: iconst_2
    //   145: aaload
    //   146: checkcast java/lang/String
    //   149: new java/lang/StringBuilder
    //   152: dup
    //   153: dup2_x1
    //   154: pop2
    //   155: invokespecial <init> : (Ljava/lang/String;)V
    //   158: ldc_w 411448924
    //   161: goto -> 1011
    //   164: ldc_w 23073796
    //   167: goto -> 1015
    //   170: ldc_w 109028790
    //   173: goto -> 574
    //   176: ldc_w 109028790
    //   179: goto -> 1353
    //   182: iconst_0
    //   183: goto -> 355
    //   186: ixor
    //   187: goto -> 222
    //   190: sipush #170
    //   193: goto -> 1318
    //   196: sipush #133
    //   199: goto -> 658
    //   202: ldc_w 1746073922
    //   205: goto -> 753
    //   208: bipush #37
    //   210: goto -> 96
    //   213: ishl
    //   214: ior
    //   215: goto -> 1111
    //   218: iand
    //   219: goto -> 436
    //   222: ldc_w 1477682124
    //   225: goto -> 1193
    //   228: iadd
    //   229: goto -> 114
    //   232: dup
    //   233: goto -> 937
    //   236: ishl
    //   237: ior
    //   238: goto -> 616
    //   241: ldc_w 1332458183
    //   244: goto -> 454
    //   247: ldc_w 618897562
    //   250: goto -> 765
    //   253: ldc_w 416169519
    //   256: goto -> 868
    //   259: pop
    //   260: goto -> 731
    //   263: sipush #207
    //   266: goto -> 1289
    //   269: sipush #198
    //   272: isub
    //   273: goto -> 335
    //   276: isub
    //   277: iand
    //   278: goto -> 319
    //   281: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   284: goto -> 1103
    //   287: aload_3
    //   288: iconst_0
    //   289: aaload
    //   290: checkcast java/lang/Integer
    //   293: invokevirtual intValue : ()I
    //   296: istore #4
    //   298: aload_3
    //   299: iconst_1
    //   300: aaload
    //   301: checkcast java/lang/String
    //   304: new java/lang/StringBuilder
    //   307: dup
    //   308: dup2_x1
    //   309: pop2
    //   310: invokespecial <init> : (Ljava/lang/String;)V
    //   313: ldc_w 405779699
    //   316: goto -> 1283
    //   319: iconst_1
    //   320: ior
    //   321: goto -> 492
    //   324: ldc_w 1603951838
    //   327: goto -> 186
    //   330: bipush #68
    //   332: goto -> 462
    //   335: dup
    //   336: goto -> 686
    //   339: ldc_w 190268266
    //   342: goto -> 1237
    //   345: ior
    //   346: goto -> 1059
    //   349: if_icmpge -> 1019
    //   352: goto -> 359
    //   355: iand
    //   356: goto -> 1129
    //   359: pop
    //   360: goto -> 1096
    //   363: ldc 61440
    //   365: goto -> 672
    //   368: ishr
    //   369: swap
    //   370: iconst_0
    //   371: goto -> 943
    //   374: isub
    //   375: goto -> 253
    //   378: iand
    //   379: bipush #11
    //   381: goto -> 1227
    //   384: ldc_w 623177523
    //   387: goto -> 475
    //   390: ior
    //   391: goto -> 9
    //   394: ior
    //   395: goto -> 1117
    //   398: dup
    //   399: ldc_w 65535
    //   402: goto -> 692
    //   405: ishr
    //   406: swap
    //   407: bipush #13
    //   409: goto -> 705
    //   412: swap
    //   413: dup
    //   414: invokevirtual length : ()I
    //   417: swap
    //   418: dup_x2
    //   419: pop
    //   420: goto -> 15
    //   423: iconst_0
    //   424: goto -> 390
    //   427: i2c
    //   428: goto -> 835
    //   431: bipush #14
    //   433: goto -> 119
    //   436: swap
    //   437: dup
    //   438: invokevirtual length : ()I
    //   441: swap
    //   442: dup_x2
    //   443: pop
    //   444: goto -> 1201
    //   447: goto -> 436
    //   450: iconst_0
    //   451: goto -> 532
    //   454: iadd
    //   455: goto -> 1357
    //   458: iand
    //   459: goto -> 450
    //   462: iadd
    //   463: goto -> 878
    //   466: iand
    //   467: iconst_1
    //   468: goto -> 738
    //   471: iadd
    //   472: goto -> 447
    //   475: ixor
    //   476: goto -> 516
    //   479: goto -> 89
    //   482: dup
    //   483: goto -> 363
    //   486: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   489: goto -> 1103
    //   492: ldc_w -1780695443
    //   495: iand
    //   496: goto -> 471
    //   499: dup
    //   500: getstatic fu.dgk : [Ljava/lang/invoke/MethodHandle;
    //   503: swap
    //   504: iload #10
    //   506: goto -> 592
    //   509: ishr
    //   510: swap
    //   511: bipush #16
    //   513: goto -> 236
    //   516: ldc_w 537849245
    //   519: goto -> 1247
    //   522: new java/lang/UnsupportedOperationException
    //   525: dup
    //   526: ldc 'Unsupported handle type!'
    //   528: invokespecial <init> : (Ljava/lang/String;)V
    //   531: athrow
    //   532: ishr
    //   533: swap
    //   534: bipush #16
    //   536: goto -> 1309
    //   539: ldc_w 980646728
    //   542: goto -> 110
    //   545: sipush #185
    //   548: iadd
    //   549: goto -> 725
    //   552: dup
    //   553: dup2_x2
    //   554: pop2
    //   555: dup2_x2
    //   556: dup2_x1
    //   557: pop2
    //   558: invokevirtual setCharAt : (IC)V
    //   561: goto -> 1262
    //   564: iadd
    //   565: goto -> 40
    //   568: ldc_w 2003955634
    //   571: goto -> 1092
    //   574: iadd
    //   575: goto -> 633
    //   578: ixor
    //   579: goto -> 1241
    //   582: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   585: goto -> 1103
    //   588: isub
    //   589: goto -> 780
    //   592: ldc_w 1686993642
    //   595: goto -> 824
    //   598: ldc_w 1227250792
    //   601: goto -> 1197
    //   604: isub
    //   605: goto -> 1367
    //   608: iadd
    //   609: goto -> 722
    //   612: pop
    //   613: goto -> 901
    //   616: dup
    //   617: ldc 61440
    //   619: goto -> 1361
    //   622: ishl
    //   623: ior
    //   624: goto -> 398
    //   627: if_icmpge -> 137
    //   630: goto -> 1003
    //   633: ldc_w 2003955634
    //   636: goto -> 921
    //   639: ldc_w 1105335303
    //   642: goto -> 893
    //   645: ldc_w 292874796
    //   648: goto -> 604
    //   651: dup2
    //   652: invokevirtual charAt : (I)C
    //   655: goto -> 545
    //   658: ixor
    //   659: goto -> 482
    //   662: isub
    //   663: goto -> 330
    //   666: dup
    //   667: ldc 65528
    //   669: goto -> 1313
    //   672: iand
    //   673: goto -> 859
    //   676: isub
    //   677: goto -> 3
    //   680: ldc_w 2059683731
    //   683: goto -> 1159
    //   686: ldc_w 49152
    //   689: goto -> 749
    //   692: iand
    //   693: iconst_0
    //   694: goto -> 509
    //   697: iand
    //   698: goto -> 1344
    //   701: ixor
    //   702: goto -> 1348
    //   705: ishl
    //   706: ior
    //   707: goto -> 925
    //   710: ior
    //   711: goto -> 1293
    //   714: ior
    //   715: goto -> 208
    //   718: iconst_1
    //   719: goto -> 46
    //   722: goto -> 412
    //   725: bipush #39
    //   727: iadd
    //   728: goto -> 1163
    //   731: dup2
    //   732: invokevirtual charAt : (I)C
    //   735: goto -> 269
    //   738: ishr
    //   739: swap
    //   740: bipush #15
    //   742: goto -> 622
    //   745: ishr
    //   746: goto -> 718
    //   749: iand
    //   750: goto -> 431
    //   753: isub
    //   754: goto -> 774
    //   757: isub
    //   758: goto -> 131
    //   761: iand
    //   762: goto -> 608
    //   765: ldc_w 729000398
    //   768: ldc_w -479358276
    //   771: goto -> 276
    //   774: ldc_w 1332458183
    //   777: goto -> 228
    //   780: lookupswitch default -> 522, 463553348 -> 281, 884383535 -> 582, 885058237 -> 486, 1064432115 -> 847
    //   824: ixor
    //   825: goto -> 28
    //   828: sipush #205
    //   831: ixor
    //   832: goto -> 996
    //   835: dup
    //   836: dup2_x2
    //   837: pop2
    //   838: dup2_x2
    //   839: dup2_x1
    //   840: pop2
    //   841: invokevirtual setCharAt : (IC)V
    //   844: goto -> 1334
    //   847: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   850: goto -> 1103
    //   853: ldc_w 623177523
    //   856: goto -> 578
    //   859: bipush #12
    //   861: goto -> 1187
    //   864: ishl
    //   865: goto -> 1330
    //   868: ixor
    //   869: goto -> 170
    //   872: ishr
    //   873: swap
    //   874: iconst_4
    //   875: goto -> 1205
    //   878: bipush #27
    //   880: goto -> 1007
    //   883: ixor
    //   884: goto -> 56
    //   887: sipush #134
    //   890: goto -> 1210
    //   893: iand
    //   894: goto -> 164
    //   897: ixor
    //   898: goto -> 1134
    //   901: goto -> 287
    //   904: nop
    //   905: nop
    //   906: nop
    //   907: nop
    //   908: nop
    //   909: athrow
    //   910: isub
    //   911: goto -> 680
    //   914: sipush #219
    //   917: ixor
    //   918: goto -> 196
    //   921: isub
    //   922: goto -> 384
    //   925: dup
    //   926: ldc 63488
    //   928: goto -> 378
    //   931: if_icmpge -> 60
    //   934: goto -> 259
    //   937: ldc_w 65535
    //   940: goto -> 458
    //   943: ishl
    //   944: goto -> 710
    //   947: iconst_0
    //   948: goto -> 1299
    //   951: getstatic fu.dgk : [Ljava/lang/invoke/MethodHandle;
    //   954: iload #10
    //   956: goto -> 50
    //   959: dup
    //   960: goto -> 182
    //   963: bipush #70
    //   965: goto -> 883
    //   968: ldc_w 2124424721
    //   971: goto -> 745
    //   974: iadd
    //   975: goto -> 959
    //   978: isub
    //   979: goto -> 1074
    //   982: iadd
    //   983: goto -> 125
    //   986: astore_0
    //   987: new java/lang/invoke/MutableCallSite
    //   990: dup
    //   991: aload_0
    //   992: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   995: areturn
    //   996: sipush #166
    //   999: iadd
    //   1000: goto -> 1055
    //   1003: pop
    //   1004: goto -> 651
    //   1007: ixor
    //   1008: goto -> 190
    //   1011: dup
    //   1012: goto -> 1183
    //   1015: ixor
    //   1016: goto -> 1140
    //   1019: pop2
    //   1020: invokevirtual toString : ()Ljava/lang/String;
    //   1023: iconst_0
    //   1024: ldc fu
    //   1026: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1029: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1032: astore #6
    //   1034: aload_3
    //   1035: iconst_3
    //   1036: aaload
    //   1037: checkcast java/lang/String
    //   1040: new java/lang/StringBuilder
    //   1043: dup
    //   1044: dup2_x1
    //   1045: pop2
    //   1046: invokespecial <init> : (Ljava/lang/String;)V
    //   1049: ldc_w 225490724
    //   1052: goto -> 639
    //   1055: i2c
    //   1056: goto -> 552
    //   1059: sipush #219
    //   1062: goto -> 701
    //   1065: goto -> 1140
    //   1068: ldc_w 1165547264
    //   1071: goto -> 968
    //   1074: ldc_w 980646728
    //   1077: goto -> 982
    //   1080: dup
    //   1081: dup2_x2
    //   1082: pop2
    //   1083: dup2_x2
    //   1084: dup2_x1
    //   1085: pop2
    //   1086: invokevirtual setCharAt : (IC)V
    //   1089: goto -> 19
    //   1092: isub
    //   1093: goto -> 853
    //   1096: dup2
    //   1097: invokevirtual charAt : (I)C
    //   1100: goto -> 914
    //   1103: iload #11
    //   1105: ifeq -> 499
    //   1108: goto -> 479
    //   1111: dup
    //   1112: ldc 65534
    //   1114: goto -> 466
    //   1117: ldc_w -1846572976
    //   1120: goto -> 218
    //   1123: ldc_w 665399150
    //   1126: goto -> 100
    //   1129: bipush #16
    //   1131: goto -> 368
    //   1134: ldc_w 1444469080
    //   1137: goto -> 1326
    //   1140: swap
    //   1141: dup
    //   1142: invokevirtual length : ()I
    //   1145: swap
    //   1146: dup_x2
    //   1147: pop
    //   1148: goto -> 1151
    //   1151: dup2
    //   1152: goto -> 931
    //   1155: ixor
    //   1156: goto -> 176
    //   1159: iadd
    //   1160: goto -> 645
    //   1163: bipush #67
    //   1165: ixor
    //   1166: goto -> 666
    //   1169: iand
    //   1170: goto -> 412
    //   1173: ldc_w 416169519
    //   1176: goto -> 1155
    //   1179: isub
    //   1180: goto -> 887
    //   1183: ixor
    //   1184: goto -> 947
    //   1187: ishr
    //   1188: swap
    //   1189: iconst_4
    //   1190: goto -> 864
    //   1193: isub
    //   1194: goto -> 34
    //   1197: isub
    //   1198: goto -> 339
    //   1201: dup2
    //   1202: goto -> 627
    //   1205: ishl
    //   1206: ior
    //   1207: goto -> 828
    //   1210: iadd
    //   1211: goto -> 232
    //   1214: goto -> 1266
    //   1217: ldc_w 1728602555
    //   1220: goto -> 757
    //   1223: isub
    //   1224: goto -> 241
    //   1227: ishr
    //   1228: swap
    //   1229: iconst_5
    //   1230: goto -> 213
    //   1233: ishl
    //   1234: goto -> 345
    //   1237: iadd
    //   1238: goto -> 1217
    //   1241: ldc_w 537849245
    //   1244: goto -> 978
    //   1247: isub
    //   1248: goto -> 539
    //   1251: dup
    //   1252: ifnonnull -> 1103
    //   1255: goto -> 612
    //   1258: iconst_0
    //   1259: goto -> 394
    //   1262: pop
    //   1263: goto -> 247
    //   1266: iconst_0
    //   1267: istore #11
    //   1269: aload_3
    //   1270: iconst_4
    //   1271: aaload
    //   1272: checkcast java/lang/Integer
    //   1275: invokevirtual intValue : ()I
    //   1278: istore #10
    //   1280: goto -> 951
    //   1283: dup
    //   1284: swap
    //   1285: ixor
    //   1286: goto -> 1258
    //   1289: isub
    //   1290: goto -> 963
    //   1293: sipush #248
    //   1296: goto -> 1179
    //   1299: ior
    //   1300: goto -> 1303
    //   1303: ldc_w -1033729308
    //   1306: goto -> 1169
    //   1309: ishl
    //   1310: goto -> 714
    //   1313: iand
    //   1314: iconst_3
    //   1315: goto -> 405
    //   1318: ixor
    //   1319: goto -> 263
    //   1322: isub
    //   1323: goto -> 423
    //   1326: isub
    //   1327: goto -> 1173
    //   1330: ior
    //   1331: goto -> 23
    //   1334: pop
    //   1335: goto -> 1068
    //   1338: ldc_w -686437053
    //   1341: goto -> 697
    //   1344: iadd
    //   1345: goto -> 1065
    //   1348: bipush #121
    //   1350: goto -> 676
    //   1353: iadd
    //   1354: goto -> 568
    //   1357: aaload
    //   1358: goto -> 1251
    //   1361: iand
    //   1362: bipush #12
    //   1364: goto -> 872
    //   1367: ldc_w 1491356751
    //   1370: goto -> 588
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\fu.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */