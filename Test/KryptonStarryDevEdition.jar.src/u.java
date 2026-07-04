import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum u {
  js, nva, vfm;
  
  public static final MethodHandle[] ntsa;
  
  static {
    // Byte code:
    //   0: ldc u
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc 567005049
    //   7: dup
    //   8: imul
    //   9: bipush #20
    //   11: ior
    //   12: ldc 410064983
    //   14: iand
    //   15: anewarray java/lang/invoke/MethodHandle
    //   18: putstatic u.ntsa : [Ljava/lang/invoke/MethodHandle;
    //   21: goto -> 228
    //   24: pop2
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   30: iconst_1
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   36: checkcast u
    //   39: putstatic u.nva : Lu;
    //   42: ldc 765463376
    //   44: ldc 2126041219
    //   46: ishl
    //   47: ldc 1828739712
    //   49: ixor
    //   50: ldc '９８Ｒ＝Ｔ５９ＲＲ＝８ＲＫＷＲ；Ｖ'
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   57: checkcast java/lang/StringBuilder
    //   60: goto -> 313
    //   63: pop2
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   69: iconst_0
    //   70: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   75: checkcast u
    //   78: putstatic u.js : Lu;
    //   81: ldc -1191007495
    //   83: ldc 1593162269
    //   85: dup
    //   86: iushr
    //   87: ior
    //   88: iconst_0
    //   89: ior
    //   90: ldc 104616196
    //   92: iand
    //   93: ldc 'εϕϕυ͕΅ενυέ̵έενϵ̵͕ͭε͍'
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   100: checkcast java/lang/StringBuilder
    //   103: goto -> 231
    //   106: pop2
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   112: iconst_2
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   118: checkcast u
    //   121: putstatic u.vfm : Lu;
    //   124: <illegal opcode> JNT : ()[Lu;
    //   129: checkcast [Lu;
    //   132: putstatic u.ecq : [Lu;
    //   135: return
    //   136: ldc -1044705849
    //   138: ldc 1939014555
    //   140: imul
    //   141: ldc -877679491
    //   143: ixor
    //   144: ldc 'к〺尺к携䰺簺尺к〺ⰺ'
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   151: checkcast java/lang/StringBuilder
    //   154: goto -> 157
    //   157: swap
    //   158: ldc -1870421282
    //   160: dup
    //   161: ishl
    //   162: ldc -2147483637
    //   164: ixor
    //   165: dup2
    //   166: if_icmpge -> 63
    //   169: pop
    //   170: dup2
    //   171: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   176: bipush #51
    //   178: isub
    //   179: sipush #156
    //   182: ixor
    //   183: sipush #146
    //   186: ixor
    //   187: bipush #8
    //   189: isub
    //   190: dup
    //   191: ldc 64512
    //   193: iand
    //   194: bipush #10
    //   196: ishr
    //   197: swap
    //   198: bipush #6
    //   200: ishl
    //   201: ior
    //   202: i2c
    //   203: dup
    //   204: dup2_x2
    //   205: pop2
    //   206: dup2_x2
    //   207: dup2_x1
    //   208: pop2
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   214: pop
    //   215: ldc 583532149
    //   217: ldc -2059811381
    //   219: iushr
    //   220: ldc 284926
    //   222: ixor
    //   223: iadd
    //   224: swap
    //   225: goto -> 157
    //   228: goto -> 136
    //   231: swap
    //   232: ldc 617710008
    //   234: ldc -1416480011
    //   236: ldc -2062631590
    //   238: ixor
    //   239: iadd
    //   240: ldc 1399720307
    //   242: ixor
    //   243: dup2
    //   244: if_icmpge -> 24
    //   247: pop
    //   248: dup2
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   254: sipush #202
    //   257: ixor
    //   258: sipush #231
    //   261: isub
    //   262: dup
    //   263: ldc 49152
    //   265: iand
    //   266: bipush #14
    //   268: ishr
    //   269: swap
    //   270: iconst_2
    //   271: ishl
    //   272: ior
    //   273: dup
    //   274: ldc 65504
    //   276: iand
    //   277: iconst_5
    //   278: ishr
    //   279: swap
    //   280: bipush #11
    //   282: ishl
    //   283: ior
    //   284: iconst_4
    //   285: isub
    //   286: i2c
    //   287: dup
    //   288: dup2_x2
    //   289: pop2
    //   290: dup2_x2
    //   291: dup2_x1
    //   292: pop2
    //   293: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   298: pop
    //   299: ldc 643001992
    //   301: dup
    //   302: iushr
    //   303: iconst_1
    //   304: ior
    //   305: ldc 295210113
    //   307: iand
    //   308: iadd
    //   309: swap
    //   310: goto -> 231
    //   313: swap
    //   314: ldc 1130415529
    //   316: ldc -134496912
    //   318: dup2
    //   319: iadd
    //   320: imul
    //   321: iand
    //   322: bipush #17
    //   324: ior
    //   325: ldc -1565705637
    //   327: iand
    //   328: dup2
    //   329: if_icmpge -> 106
    //   332: pop
    //   333: dup2
    //   334: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   339: sipush #189
    //   342: ixor
    //   343: bipush #9
    //   345: iadd
    //   346: bipush #102
    //   348: iadd
    //   349: sipush #168
    //   352: iadd
    //   353: sipush #242
    //   356: ixor
    //   357: i2c
    //   358: dup
    //   359: dup2_x2
    //   360: pop2
    //   361: dup2_x2
    //   362: dup2_x1
    //   363: pop2
    //   364: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   369: pop
    //   370: ldc -202422739
    //   372: ldc -758562790
    //   374: ldc 1501504776
    //   376: ior
    //   377: ishl
    //   378: ldc -1275068415
    //   380: ixor
    //   381: iadd
    //   382: swap
    //   383: goto -> 313
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 947
    //   3: ldc 67786161
    //   5: iand
    //   6: goto -> 1044
    //   9: bipush #63
    //   11: isub
    //   12: goto -> 147
    //   15: ldc 529382277
    //   17: goto -> 1132
    //   20: dup
    //   21: getstatic u.ntsa : [Ljava/lang/invoke/MethodHandle;
    //   24: swap
    //   25: iload #10
    //   27: goto -> 197
    //   30: aload_3
    //   31: iconst_0
    //   32: aaload
    //   33: checkcast java/lang/Integer
    //   36: invokevirtual intValue : ()I
    //   39: istore #4
    //   41: aload_3
    //   42: iconst_1
    //   43: aaload
    //   44: checkcast java/lang/String
    //   47: new java/lang/StringBuilder
    //   50: dup
    //   51: dup2_x1
    //   52: pop2
    //   53: invokespecial <init> : (Ljava/lang/String;)V
    //   56: ldc 32527429
    //   58: goto -> 1312
    //   61: bipush #13
    //   63: goto -> 458
    //   66: dup
    //   67: ldc 64512
    //   69: goto -> 1100
    //   72: pop
    //   73: goto -> 974
    //   76: isub
    //   77: goto -> 464
    //   80: iadd
    //   81: goto -> 1326
    //   84: ldc 831768024
    //   86: goto -> 757
    //   89: isub
    //   90: goto -> 511
    //   93: ixor
    //   94: goto -> 731
    //   97: ishl
    //   98: ior
    //   99: goto -> 668
    //   102: ishl
    //   103: goto -> 1112
    //   106: sipush #197
    //   109: goto -> 93
    //   112: dup
    //   113: goto -> 1120
    //   116: dup2
    //   117: goto -> 1286
    //   120: ldc 1798283868
    //   122: goto -> 653
    //   125: aload_0
    //   126: aload #7
    //   128: aload #5
    //   130: aload #6
    //   132: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   135: goto -> 20
    //   138: ior
    //   139: goto -> 1175
    //   142: ldc 1475311327
    //   144: goto -> 775
    //   147: dup
    //   148: ldc 65408
    //   150: goto -> 1349
    //   153: iconst_0
    //   154: goto -> 475
    //   157: ishl
    //   158: ior
    //   159: goto -> 322
    //   162: pop
    //   163: goto -> 452
    //   166: pop
    //   167: goto -> 30
    //   170: ldc 575253987
    //   172: goto -> 604
    //   175: iand
    //   176: bipush #11
    //   178: goto -> 1255
    //   181: iadd
    //   182: goto -> 15
    //   185: sipush #134
    //   188: iadd
    //   189: goto -> 1052
    //   192: ldc 753497356
    //   194: goto -> 767
    //   197: ldc 831768024
    //   199: goto -> 1018
    //   202: ldc -138680871
    //   204: ixor
    //   205: goto -> 661
    //   208: if_icmpge -> 407
    //   211: goto -> 680
    //   214: dup
    //   215: dup2_x2
    //   216: pop2
    //   217: dup2_x2
    //   218: dup2_x1
    //   219: pop2
    //   220: invokevirtual setCharAt : (IC)V
    //   223: goto -> 543
    //   226: ldc 666012705
    //   228: goto -> 1318
    //   231: iand
    //   232: goto -> 883
    //   235: ixor
    //   236: goto -> 994
    //   239: dup2
    //   240: invokevirtual charAt : (I)C
    //   243: goto -> 396
    //   246: dup
    //   247: ldc 65532
    //   249: goto -> 271
    //   252: iand
    //   253: goto -> 1089
    //   256: ixor
    //   257: goto -> 1126
    //   260: ldc 1571766395
    //   262: goto -> 1163
    //   265: iand
    //   266: bipush #7
    //   268: goto -> 1186
    //   271: iand
    //   272: iconst_2
    //   273: goto -> 1151
    //   276: ldc 1210469080
    //   278: goto -> 80
    //   281: pop
    //   282: goto -> 1332
    //   285: isub
    //   286: goto -> 955
    //   289: iadd
    //   290: goto -> 981
    //   293: bipush #12
    //   295: goto -> 521
    //   298: dup
    //   299: iand
    //   300: goto -> 202
    //   303: aload_0
    //   304: aload #7
    //   306: aload #5
    //   308: aload #6
    //   310: ldc u
    //   312: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   315: goto -> 20
    //   318: iadd
    //   319: goto -> 600
    //   322: dup
    //   323: ldc 65535
    //   325: goto -> 708
    //   328: new java/lang/UnsupportedOperationException
    //   331: dup
    //   332: ldc 'Unsupported handle type!'
    //   334: invokespecial <init> : (Ljava/lang/String;)V
    //   337: athrow
    //   338: bipush #127
    //   340: iadd
    //   341: goto -> 66
    //   344: ishr
    //   345: swap
    //   346: bipush #16
    //   348: goto -> 1246
    //   351: dup
    //   352: goto -> 684
    //   355: ldc_w 1378662928
    //   358: goto -> 252
    //   361: astore_0
    //   362: new java/lang/invoke/MutableCallSite
    //   365: dup
    //   366: aload_0
    //   367: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   370: areturn
    //   371: ixor
    //   372: goto -> 192
    //   375: iand
    //   376: bipush #12
    //   378: goto -> 674
    //   381: bipush #109
    //   383: goto -> 235
    //   386: iand
    //   387: goto -> 293
    //   390: ldc_w 886351211
    //   393: goto -> 1296
    //   396: bipush #103
    //   398: ixor
    //   399: goto -> 864
    //   402: ishl
    //   403: ior
    //   404: goto -> 901
    //   407: pop2
    //   408: invokevirtual toString : ()Ljava/lang/String;
    //   411: astore #5
    //   413: aload_3
    //   414: iconst_2
    //   415: aaload
    //   416: checkcast java/lang/String
    //   419: new java/lang/StringBuilder
    //   422: dup
    //   423: dup2_x1
    //   424: pop2
    //   425: invokespecial <init> : (Ljava/lang/String;)V
    //   428: ldc_w 419946506
    //   431: goto -> 390
    //   434: swap
    //   435: dup
    //   436: invokevirtual length : ()I
    //   439: swap
    //   440: dup_x2
    //   441: pop
    //   442: goto -> 860
    //   445: ishr
    //   446: swap
    //   447: bipush #9
    //   449: goto -> 402
    //   452: ldc_w 597592870
    //   455: goto -> 1210
    //   458: ishr
    //   459: swap
    //   460: iconst_3
    //   461: goto -> 1167
    //   464: ldc_w 1141920553
    //   467: goto -> 753
    //   470: ldc 1475311327
    //   472: goto -> 657
    //   475: ior
    //   476: goto -> 355
    //   479: ishr
    //   480: swap
    //   481: bipush #13
    //   483: goto -> 1292
    //   486: iadd
    //   487: goto -> 276
    //   490: iadd
    //   491: goto -> 874
    //   494: sipush #153
    //   497: ixor
    //   498: goto -> 725
    //   501: ldc_w 1477337623
    //   504: goto -> 486
    //   507: iadd
    //   508: goto -> 720
    //   511: ldc_w 1141920553
    //   514: goto -> 1116
    //   517: iadd
    //   518: goto -> 647
    //   521: ishr
    //   522: swap
    //   523: iconst_4
    //   524: goto -> 102
    //   527: sipush #226
    //   530: goto -> 507
    //   533: goto -> 434
    //   536: sipush #244
    //   539: isub
    //   540: goto -> 1234
    //   543: pop
    //   544: goto -> 547
    //   547: ldc_w -138680872
    //   550: goto -> 298
    //   553: dup
    //   554: dup2_x2
    //   555: pop2
    //   556: dup2_x2
    //   557: dup2_x1
    //   558: pop2
    //   559: invokevirtual setCharAt : (IC)V
    //   562: goto -> 162
    //   565: pop2
    //   566: invokevirtual toString : ()Ljava/lang/String;
    //   569: ldc u
    //   571: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   574: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   577: astore #6
    //   579: aload_3
    //   580: iconst_3
    //   581: aaload
    //   582: checkcast java/lang/String
    //   585: new java/lang/StringBuilder
    //   588: dup
    //   589: dup2_x1
    //   590: pop2
    //   591: invokespecial <init> : (Ljava/lang/String;)V
    //   594: ldc_w -968089910
    //   597: goto -> 1217
    //   600: iconst_0
    //   601: goto -> 704
    //   604: isub
    //   605: goto -> 1181
    //   608: isub
    //   609: goto -> 843
    //   612: aload_0
    //   613: aload #7
    //   615: aload #5
    //   617: aload #6
    //   619: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   622: goto -> 20
    //   625: ior
    //   626: goto -> 1266
    //   629: ldc_w 2016416350
    //   632: goto -> 1028
    //   635: bipush #46
    //   637: isub
    //   638: goto -> 185
    //   641: ldc_w 339940454
    //   644: goto -> 779
    //   647: ldc_w 140241245
    //   650: goto -> 181
    //   653: isub
    //   654: goto -> 226
    //   657: ixor
    //   658: goto -> 1106
    //   661: iadd
    //   662: goto -> 690
    //   665: goto -> 883
    //   668: dup
    //   669: ldc 64512
    //   671: goto -> 930
    //   674: ishr
    //   675: swap
    //   676: iconst_4
    //   677: goto -> 1275
    //   680: pop
    //   681: goto -> 239
    //   684: ldc_w 65528
    //   687: goto -> 907
    //   690: goto -> 1089
    //   693: dup2
    //   694: goto -> 208
    //   697: ishr
    //   698: swap
    //   699: bipush #6
    //   701: goto -> 1270
    //   704: ior
    //   705: goto -> 1343
    //   708: iand
    //   709: iconst_0
    //   710: goto -> 344
    //   713: sipush #140
    //   716: ixor
    //   717: goto -> 1203
    //   720: bipush #91
    //   722: goto -> 1081
    //   725: bipush #18
    //   727: isub
    //   728: goto -> 1036
    //   731: iadd
    //   732: goto -> 533
    //   735: iand
    //   736: goto -> 434
    //   739: aload_3
    //   740: iconst_4
    //   741: aaload
    //   742: checkcast java/lang/Integer
    //   745: invokevirtual intValue : ()I
    //   748: istore #10
    //   750: goto -> 959
    //   753: ixor
    //   754: goto -> 1307
    //   757: isub
    //   758: goto -> 260
    //   761: ldc_w 217501476
    //   764: goto -> 517
    //   767: iadd
    //   768: goto -> 120
    //   771: iadd
    //   772: goto -> 112
    //   775: ixor
    //   776: goto -> 641
    //   779: ixor
    //   780: goto -> 1280
    //   783: lookupswitch default -> 328, 953339461 -> 1064, 1051954552 -> 612, 1330713733 -> 125, 1758105083 -> 303, 2113614208 -> 612
    //   832: ldc 1571766395
    //   834: goto -> 1221
    //   837: ldc_w 1754480358
    //   840: goto -> 608
    //   843: ldc_w 1132120233
    //   846: goto -> 1136
    //   849: ishl
    //   850: ior
    //   851: goto -> 854
    //   854: bipush #99
    //   856: ixor
    //   857: goto -> 338
    //   860: dup2
    //   861: goto -> 1022
    //   864: dup
    //   865: ldc 65408
    //   867: goto -> 1240
    //   870: i2c
    //   871: goto -> 911
    //   874: ldc 529382277
    //   876: goto -> 936
    //   879: ixor
    //   880: goto -> 629
    //   883: swap
    //   884: dup
    //   885: invokevirtual length : ()I
    //   888: swap
    //   889: dup_x2
    //   890: pop
    //   891: goto -> 693
    //   894: dup
    //   895: ldc_w 63488
    //   898: goto -> 175
    //   901: bipush #114
    //   903: isub
    //   904: goto -> 713
    //   907: iand
    //   908: goto -> 1048
    //   911: dup
    //   912: dup2_x2
    //   913: pop2
    //   914: dup2_x2
    //   915: dup2_x1
    //   916: pop2
    //   917: invokevirtual setCharAt : (IC)V
    //   920: goto -> 281
    //   923: aload_2
    //   924: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   927: goto -> 361
    //   930: iand
    //   931: bipush #10
    //   933: goto -> 697
    //   936: ixor
    //   937: goto -> 142
    //   940: ishr
    //   941: swap
    //   942: bipush #9
    //   944: goto -> 1261
    //   947: goto -> 739
    //   950: ishl
    //   951: ior
    //   952: goto -> 894
    //   955: aaload
    //   956: goto -> 987
    //   959: getstatic u.ntsa : [Ljava/lang/invoke/MethodHandle;
    //   962: iload #10
    //   964: goto -> 84
    //   967: sipush #221
    //   970: ixor
    //   971: goto -> 494
    //   974: dup2
    //   975: invokevirtual charAt : (I)C
    //   978: goto -> 9
    //   981: ldc_w 140241245
    //   984: goto -> 490
    //   987: dup
    //   988: ifnonnull -> 20
    //   991: goto -> 166
    //   994: dup
    //   995: goto -> 1075
    //   998: pop2
    //   999: invokevirtual toString : ()Ljava/lang/String;
    //   1002: iconst_0
    //   1003: ldc u
    //   1005: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1008: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1011: astore #7
    //   1013: iload #4
    //   1015: goto -> 837
    //   1018: isub
    //   1019: goto -> 832
    //   1022: if_icmpge -> 998
    //   1025: goto -> 1085
    //   1028: iadd
    //   1029: goto -> 501
    //   1032: iushr
    //   1033: goto -> 106
    //   1036: i2c
    //   1037: goto -> 553
    //   1040: iadd
    //   1041: goto -> 870
    //   1044: iadd
    //   1045: goto -> 665
    //   1048: iconst_3
    //   1049: goto -> 479
    //   1052: dup
    //   1053: ldc 65408
    //   1055: goto -> 265
    //   1058: ldc_w 1791585187
    //   1061: goto -> 879
    //   1064: aload_0
    //   1065: aload #7
    //   1067: aload #6
    //   1069: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1072: goto -> 20
    //   1075: ldc_w 61440
    //   1078: goto -> 386
    //   1081: ixor
    //   1082: goto -> 1158
    //   1085: pop
    //   1086: goto -> 1300
    //   1089: swap
    //   1090: dup
    //   1091: invokevirtual length : ()I
    //   1094: swap
    //   1095: dup_x2
    //   1096: pop
    //   1097: goto -> 116
    //   1100: iand
    //   1101: bipush #10
    //   1103: goto -> 1140
    //   1106: ldc_w 339940454
    //   1109: goto -> 256
    //   1112: ior
    //   1113: goto -> 351
    //   1116: ixor
    //   1117: goto -> 170
    //   1120: ldc_w 57344
    //   1123: goto -> 1199
    //   1126: ldc_w 354493983
    //   1129: goto -> 76
    //   1132: ixor
    //   1133: goto -> 470
    //   1136: isub
    //   1137: goto -> 1058
    //   1140: ishr
    //   1141: swap
    //   1142: bipush #6
    //   1144: goto -> 157
    //   1147: ior
    //   1148: goto -> 1229
    //   1151: ishr
    //   1152: swap
    //   1153: bipush #14
    //   1155: goto -> 849
    //   1158: bipush #50
    //   1160: goto -> 771
    //   1163: iadd
    //   1164: goto -> 761
    //   1167: ishl
    //   1168: goto -> 1171
    //   1171: ior
    //   1172: goto -> 381
    //   1175: ldc_w 16998673
    //   1178: goto -> 735
    //   1181: swap
    //   1182: aastore
    //   1183: goto -> 923
    //   1186: ishr
    //   1187: swap
    //   1188: bipush #9
    //   1190: goto -> 950
    //   1193: ldc_w 217501476
    //   1196: goto -> 289
    //   1199: iand
    //   1200: goto -> 61
    //   1203: dup
    //   1204: ldc_w 61440
    //   1207: goto -> 375
    //   1210: ldc_w -652167114
    //   1213: imul
    //   1214: goto -> 1338
    //   1217: dup
    //   1218: goto -> 625
    //   1221: iadd
    //   1222: goto -> 1193
    //   1225: dup
    //   1226: goto -> 1032
    //   1229: bipush #91
    //   1231: goto -> 1040
    //   1234: sipush #228
    //   1237: goto -> 1322
    //   1240: iand
    //   1241: bipush #7
    //   1243: goto -> 940
    //   1246: ishl
    //   1247: ior
    //   1248: goto -> 1251
    //   1251: i2c
    //   1252: goto -> 214
    //   1255: ishr
    //   1256: swap
    //   1257: iconst_5
    //   1258: goto -> 97
    //   1261: ishl
    //   1262: ior
    //   1263: goto -> 635
    //   1266: iconst_0
    //   1267: goto -> 138
    //   1270: ishl
    //   1271: ior
    //   1272: goto -> 967
    //   1275: ishl
    //   1276: ior
    //   1277: goto -> 246
    //   1280: ldc_w 354493983
    //   1283: goto -> 89
    //   1286: if_icmpge -> 565
    //   1289: goto -> 72
    //   1292: ishl
    //   1293: goto -> 1147
    //   1296: ixor
    //   1297: goto -> 153
    //   1300: dup2
    //   1301: invokevirtual charAt : (I)C
    //   1304: goto -> 536
    //   1307: ldc 575253987
    //   1309: goto -> 285
    //   1312: ldc_w 495861764
    //   1315: goto -> 318
    //   1318: iadd
    //   1319: goto -> 783
    //   1322: ixor
    //   1323: goto -> 527
    //   1326: ldc_w 1267256077
    //   1329: goto -> 371
    //   1332: ldc_w 1650405143
    //   1335: goto -> 1225
    //   1338: iconst_1
    //   1339: ior
    //   1340: goto -> 3
    //   1343: ldc_w -1073738986
    //   1346: goto -> 231
    //   1349: iand
    //   1350: bipush #7
    //   1352: goto -> 445
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1292
    //   3: iand
    //   4: bipush #6
    //   6: goto -> 446
    //   9: ldc_w -1812350008
    //   12: goto -> 1102
    //   15: ldc_w 543174831
    //   18: goto -> 125
    //   21: ishl
    //   22: goto -> 781
    //   25: ldc_w 2139237960
    //   28: goto -> 574
    //   31: iadd
    //   32: goto -> 1301
    //   35: nop
    //   36: nop
    //   37: nop
    //   38: nop
    //   39: nop
    //   40: athrow
    //   41: ishl
    //   42: ior
    //   43: goto -> 624
    //   46: pop2
    //   47: invokevirtual toString : ()Ljava/lang/String;
    //   50: astore #5
    //   52: aload_3
    //   53: iconst_2
    //   54: aaload
    //   55: checkcast java/lang/String
    //   58: new java/lang/StringBuilder
    //   61: dup
    //   62: dup2_x1
    //   63: pop2
    //   64: invokespecial <init> : (Ljava/lang/String;)V
    //   67: ldc_w -601668252
    //   70: goto -> 442
    //   73: dup2
    //   74: invokevirtual charAt : (I)C
    //   77: goto -> 469
    //   80: ldc_w 372513568
    //   83: goto -> 814
    //   86: pop
    //   87: goto -> 274
    //   90: ishr
    //   91: swap
    //   92: iconst_4
    //   93: goto -> 797
    //   96: iadd
    //   97: goto -> 758
    //   100: dup
    //   101: ldc_w 32768
    //   104: goto -> 1278
    //   107: isub
    //   108: goto -> 164
    //   111: isub
    //   112: goto -> 1032
    //   115: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   118: goto -> 191
    //   121: ixor
    //   122: goto -> 818
    //   125: iand
    //   126: goto -> 1353
    //   129: aload_2
    //   130: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   133: goto -> 357
    //   136: swap
    //   137: dup
    //   138: invokevirtual length : ()I
    //   141: swap
    //   142: dup_x2
    //   143: pop
    //   144: goto -> 465
    //   147: ldc 49152
    //   149: goto -> 684
    //   152: iadd
    //   153: goto -> 221
    //   156: isub
    //   157: goto -> 266
    //   160: ishl
    //   161: goto -> 505
    //   164: ldc_w 1754065487
    //   167: goto -> 694
    //   170: dup2
    //   171: ishr
    //   172: iushr
    //   173: goto -> 1003
    //   176: ishl
    //   177: ior
    //   178: goto -> 1266
    //   181: isub
    //   182: goto -> 216
    //   185: if_icmpge -> 46
    //   188: goto -> 438
    //   191: iload #11
    //   193: ifeq -> 422
    //   196: goto -> 316
    //   199: sipush #136
    //   202: ixor
    //   203: goto -> 247
    //   206: if_icmpge -> 1116
    //   209: goto -> 723
    //   212: isub
    //   213: goto -> 1344
    //   216: bipush #62
    //   218: goto -> 156
    //   221: ldc_w 1699244435
    //   224: goto -> 1162
    //   227: ishr
    //   228: swap
    //   229: bipush #12
    //   231: goto -> 41
    //   234: ldc_w -816689198
    //   237: goto -> 367
    //   240: sipush #203
    //   243: iadd
    //   244: goto -> 411
    //   247: dup
    //   248: ldc_w 57344
    //   251: goto -> 1081
    //   254: bipush #47
    //   256: isub
    //   257: goto -> 1109
    //   260: sipush #237
    //   263: goto -> 680
    //   266: dup
    //   267: goto -> 378
    //   270: iadd
    //   271: goto -> 325
    //   274: goto -> 1308
    //   277: getstatic u.ntsa : [Ljava/lang/invoke/MethodHandle;
    //   280: iload #10
    //   282: goto -> 993
    //   285: iadd
    //   286: goto -> 909
    //   289: dup2
    //   290: goto -> 185
    //   293: ishl
    //   294: ior
    //   295: goto -> 645
    //   298: iand
    //   299: bipush #14
    //   301: goto -> 1091
    //   304: ldc_w 898365888
    //   307: goto -> 96
    //   310: bipush #127
    //   312: ixor
    //   313: goto -> 1389
    //   316: goto -> 129
    //   319: ldc_w 1692236702
    //   322: goto -> 1042
    //   325: goto -> 136
    //   328: ior
    //   329: goto -> 768
    //   332: dup
    //   333: ifnonnull -> 191
    //   336: goto -> 86
    //   339: ishl
    //   340: ior
    //   341: goto -> 458
    //   344: ldc_w 1741944509
    //   347: goto -> 727
    //   350: ldc_w -2071821815
    //   353: iand
    //   354: goto -> 1186
    //   357: astore_0
    //   358: new java/lang/invoke/MutableCallSite
    //   361: dup
    //   362: aload_0
    //   363: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   366: areturn
    //   367: ldc_w 1619183632
    //   370: goto -> 588
    //   373: ishl
    //   374: ior
    //   375: goto -> 1206
    //   378: ldc_w 65472
    //   381: goto -> 1182
    //   384: iconst_1
    //   385: ior
    //   386: goto -> 350
    //   389: ldc_w -1187084352
    //   392: goto -> 764
    //   395: dup
    //   396: dup2_x2
    //   397: pop2
    //   398: dup2_x2
    //   399: dup2_x1
    //   400: pop2
    //   401: invokevirtual setCharAt : (IC)V
    //   404: goto -> 777
    //   407: ior
    //   408: goto -> 1304
    //   411: dup
    //   412: ldc_w 32768
    //   415: goto -> 688
    //   418: iadd
    //   419: goto -> 925
    //   422: dup
    //   423: getstatic u.ntsa : [Ljava/lang/invoke/MethodHandle;
    //   426: swap
    //   427: iload #10
    //   429: goto -> 80
    //   432: ldc 65532
    //   434: iand
    //   435: goto -> 1046
    //   438: pop
    //   439: goto -> 1155
    //   442: dup
    //   443: goto -> 170
    //   446: ishr
    //   447: swap
    //   448: bipush #10
    //   450: goto -> 176
    //   453: iand
    //   454: iconst_5
    //   455: goto -> 1063
    //   458: sipush #219
    //   461: isub
    //   462: goto -> 674
    //   465: dup2
    //   466: goto -> 824
    //   469: bipush #37
    //   471: ixor
    //   472: goto -> 834
    //   475: dup
    //   476: ldc 49152
    //   478: goto -> 298
    //   481: ishl
    //   482: goto -> 328
    //   485: pop
    //   486: goto -> 234
    //   489: ldc_w -1943728863
    //   492: goto -> 989
    //   495: sipush #232
    //   498: goto -> 1011
    //   501: isub
    //   502: goto -> 954
    //   505: ior
    //   506: goto -> 495
    //   509: i2c
    //   510: goto -> 1007
    //   513: lookupswitch default -> 840, 59693581 -> 115, 637211401 -> 1383, 737555142 -> 662, 1650372971 -> 582
    //   556: swap
    //   557: bipush #14
    //   559: ishl
    //   560: ior
    //   561: goto -> 1021
    //   564: dup
    //   565: goto -> 963
    //   568: bipush #-5
    //   570: ixor
    //   571: goto -> 31
    //   574: ixor
    //   575: goto -> 1248
    //   578: iand
    //   579: goto -> 1409
    //   582: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   585: goto -> 191
    //   588: imul
    //   589: goto -> 489
    //   592: ldc_w 1741944509
    //   595: goto -> 418
    //   598: ldc_w 1159746560
    //   601: ishl
    //   602: goto -> 969
    //   605: dup2
    //   606: goto -> 206
    //   609: bipush #6
    //   611: goto -> 850
    //   614: ixor
    //   615: goto -> 746
    //   618: ldc_w 1397508472
    //   621: goto -> 212
    //   624: dup
    //   625: ldc 65504
    //   627: goto -> 453
    //   630: isub
    //   631: goto -> 344
    //   634: dup2_x2
    //   635: pop2
    //   636: dup2_x2
    //   637: dup2_x1
    //   638: pop2
    //   639: invokevirtual setCharAt : (IC)V
    //   642: goto -> 1224
    //   645: dup
    //   646: ldc_w 61440
    //   649: goto -> 652
    //   652: iand
    //   653: bipush #12
    //   655: goto -> 90
    //   658: ishl
    //   659: goto -> 407
    //   662: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   665: goto -> 191
    //   668: ishr
    //   669: swap
    //   670: iconst_5
    //   671: goto -> 857
    //   674: bipush #67
    //   676: ixor
    //   677: goto -> 830
    //   680: ixor
    //   681: goto -> 772
    //   684: iand
    //   685: goto -> 1097
    //   688: iand
    //   689: bipush #15
    //   691: goto -> 1399
    //   694: isub
    //   695: goto -> 919
    //   698: iconst_0
    //   699: istore #11
    //   701: aload_3
    //   702: iconst_4
    //   703: aaload
    //   704: checkcast java/lang/Integer
    //   707: invokevirtual intValue : ()I
    //   710: istore #10
    //   712: goto -> 277
    //   715: isub
    //   716: goto -> 973
    //   719: isub
    //   720: goto -> 1057
    //   723: pop
    //   724: goto -> 73
    //   727: iadd
    //   728: goto -> 903
    //   731: swap
    //   732: dup
    //   733: invokevirtual length : ()I
    //   736: swap
    //   737: dup_x2
    //   738: pop
    //   739: goto -> 289
    //   742: ixor
    //   743: goto -> 983
    //   746: ldc_w 2000363803
    //   749: goto -> 107
    //   752: ldc_w 1448251453
    //   755: goto -> 715
    //   758: ldc_w 1984956754
    //   761: goto -> 1340
    //   764: ixor
    //   765: goto -> 136
    //   768: dup
    //   769: goto -> 897
    //   772: bipush #9
    //   774: goto -> 181
    //   777: pop
    //   778: goto -> 9
    //   781: iconst_0
    //   782: goto -> 1405
    //   785: ishr
    //   786: swap
    //   787: iconst_2
    //   788: goto -> 160
    //   791: ldc_w 2139237960
    //   794: goto -> 1087
    //   797: ishl
    //   798: ior
    //   799: goto -> 475
    //   802: ishl
    //   803: ior
    //   804: goto -> 254
    //   807: ldc_w 232669244
    //   810: ishr
    //   811: goto -> 568
    //   814: isub
    //   815: goto -> 304
    //   818: ldc_w 1459457081
    //   821: goto -> 959
    //   824: if_icmpge -> 861
    //   827: goto -> 915
    //   830: i2c
    //   831: goto -> 395
    //   834: bipush #33
    //   836: ixor
    //   837: goto -> 240
    //   840: new java/lang/UnsupportedOperationException
    //   843: dup
    //   844: ldc 'Unsupported handle type!'
    //   846: invokespecial <init> : (Ljava/lang/String;)V
    //   849: athrow
    //   850: ishr
    //   851: swap
    //   852: bipush #10
    //   854: goto -> 481
    //   857: ishl
    //   858: goto -> 999
    //   861: pop2
    //   862: invokevirtual toString : ()Ljava/lang/String;
    //   865: iconst_0
    //   866: ldc u
    //   868: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   871: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   874: astore #6
    //   876: aload_3
    //   877: iconst_3
    //   878: aaload
    //   879: checkcast java/lang/String
    //   882: new java/lang/StringBuilder
    //   885: dup
    //   886: dup2_x1
    //   887: pop2
    //   888: invokespecial <init> : (Ljava/lang/String;)V
    //   891: ldc_w 2116816089
    //   894: goto -> 1242
    //   897: ldc_w 63488
    //   900: goto -> 1038
    //   903: ldc_w 83791192
    //   906: goto -> 614
    //   909: ldc_w 1706586001
    //   912: goto -> 1166
    //   915: pop
    //   916: goto -> 937
    //   919: ldc_w 2099669406
    //   922: goto -> 1145
    //   925: ldc_w 83791192
    //   928: goto -> 742
    //   931: iand
    //   932: bipush #11
    //   934: goto -> 1075
    //   937: dup2
    //   938: invokevirtual charAt : (I)C
    //   941: goto -> 948
    //   944: iadd
    //   945: goto -> 25
    //   948: bipush #108
    //   950: isub
    //   951: goto -> 1149
    //   954: swap
    //   955: aastore
    //   956: goto -> 129
    //   959: iadd
    //   960: goto -> 1364
    //   963: ldc_w 63488
    //   966: goto -> 578
    //   969: iand
    //   970: goto -> 1015
    //   973: aaload
    //   974: goto -> 332
    //   977: ldc_w 508733604
    //   980: goto -> 152
    //   983: ldc_w 2000363803
    //   986: goto -> 1190
    //   989: ixor
    //   990: goto -> 270
    //   993: ldc_w 372513568
    //   996: goto -> 111
    //   999: ior
    //   1000: goto -> 260
    //   1003: imul
    //   1004: goto -> 389
    //   1007: dup
    //   1008: goto -> 634
    //   1011: iadd
    //   1012: goto -> 564
    //   1015: ldc_w 2037952240
    //   1018: goto -> 1379
    //   1021: sipush #228
    //   1024: iadd
    //   1025: goto -> 199
    //   1028: iadd
    //   1029: goto -> 1375
    //   1032: ldc_w 898365888
    //   1035: goto -> 1228
    //   1038: iand
    //   1039: goto -> 1070
    //   1042: ixor
    //   1043: goto -> 513
    //   1046: iconst_2
    //   1047: ishr
    //   1048: goto -> 556
    //   1051: ldc_w 1281338443
    //   1054: goto -> 1288
    //   1057: ldc_w 2099669406
    //   1060: goto -> 944
    //   1063: ishr
    //   1064: swap
    //   1065: bipush #11
    //   1067: goto -> 1370
    //   1070: bipush #11
    //   1072: goto -> 1170
    //   1075: ishr
    //   1076: swap
    //   1077: iconst_5
    //   1078: goto -> 293
    //   1081: iand
    //   1082: bipush #13
    //   1084: goto -> 1194
    //   1087: ixor
    //   1088: goto -> 752
    //   1091: ishr
    //   1092: swap
    //   1093: iconst_2
    //   1094: goto -> 339
    //   1097: bipush #14
    //   1099: goto -> 785
    //   1102: ldc_w -391843265
    //   1105: ixor
    //   1106: goto -> 384
    //   1109: dup
    //   1110: ldc_w 65520
    //   1113: goto -> 1213
    //   1116: pop2
    //   1117: invokevirtual toString : ()Ljava/lang/String;
    //   1120: ldc u
    //   1122: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1125: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1128: invokevirtual returnType : ()Ljava/lang/Class;
    //   1131: astore #7
    //   1133: aload_0
    //   1134: aload #6
    //   1136: aload #5
    //   1138: aload #7
    //   1140: iload #4
    //   1142: goto -> 1218
    //   1145: iadd
    //   1146: goto -> 791
    //   1149: sipush #211
    //   1152: goto -> 1028
    //   1155: dup2
    //   1156: invokevirtual charAt : (I)C
    //   1159: goto -> 1395
    //   1162: iadd
    //   1163: goto -> 319
    //   1166: isub
    //   1167: goto -> 977
    //   1170: ishr
    //   1171: swap
    //   1172: iconst_5
    //   1173: goto -> 658
    //   1176: ldc_w -1575819240
    //   1179: goto -> 807
    //   1182: iand
    //   1183: goto -> 609
    //   1186: iadd
    //   1187: goto -> 1350
    //   1190: isub
    //   1191: goto -> 1295
    //   1194: ishr
    //   1195: swap
    //   1196: iconst_3
    //   1197: goto -> 1273
    //   1200: ldc_w 1984956754
    //   1203: goto -> 630
    //   1206: dup
    //   1207: ldc_w 65472
    //   1210: goto -> 3
    //   1213: iand
    //   1214: iconst_4
    //   1215: goto -> 227
    //   1218: ldc_w 645590190
    //   1221: goto -> 121
    //   1224: pop
    //   1225: goto -> 1176
    //   1228: iadd
    //   1229: goto -> 1200
    //   1232: isub
    //   1233: goto -> 1051
    //   1236: ishr
    //   1237: swap
    //   1238: iconst_1
    //   1239: goto -> 802
    //   1242: ldc_w -548953676
    //   1245: goto -> 21
    //   1248: ldc_w 1448251453
    //   1251: goto -> 501
    //   1254: dup
    //   1255: dup2_x2
    //   1256: pop2
    //   1257: dup2_x2
    //   1258: dup2_x1
    //   1259: pop2
    //   1260: invokevirtual setCharAt : (IC)V
    //   1263: goto -> 485
    //   1266: dup
    //   1267: ldc_w 63488
    //   1270: goto -> 931
    //   1273: ishl
    //   1274: ior
    //   1275: goto -> 100
    //   1278: iand
    //   1279: bipush #15
    //   1281: goto -> 1236
    //   1284: dup
    //   1285: goto -> 598
    //   1288: iadd
    //   1289: goto -> 618
    //   1292: goto -> 698
    //   1295: ldc_w 1754065487
    //   1298: goto -> 719
    //   1301: goto -> 731
    //   1304: i2c
    //   1305: goto -> 1254
    //   1308: aload_3
    //   1309: iconst_0
    //   1310: aaload
    //   1311: checkcast java/lang/Integer
    //   1314: invokevirtual intValue : ()I
    //   1317: istore #4
    //   1319: aload_3
    //   1320: iconst_1
    //   1321: aaload
    //   1322: checkcast java/lang/String
    //   1325: new java/lang/StringBuilder
    //   1328: dup
    //   1329: dup2_x1
    //   1330: pop2
    //   1331: invokespecial <init> : (Ljava/lang/String;)V
    //   1334: ldc_w 2037952240
    //   1337: goto -> 1284
    //   1340: isub
    //   1341: goto -> 592
    //   1344: ldc_w 553765877
    //   1347: goto -> 285
    //   1350: goto -> 1353
    //   1353: swap
    //   1354: dup
    //   1355: invokevirtual length : ()I
    //   1358: swap
    //   1359: dup_x2
    //   1360: pop
    //   1361: goto -> 605
    //   1364: ldc_w 648451639
    //   1367: goto -> 1232
    //   1370: ishl
    //   1371: ior
    //   1372: goto -> 310
    //   1375: dup
    //   1376: goto -> 147
    //   1379: ixor
    //   1380: goto -> 731
    //   1383: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1386: goto -> 191
    //   1389: bipush #36
    //   1391: ixor
    //   1392: goto -> 509
    //   1395: dup
    //   1396: goto -> 432
    //   1399: ishr
    //   1400: swap
    //   1401: iconst_1
    //   1402: goto -> 373
    //   1405: ior
    //   1406: goto -> 15
    //   1409: bipush #11
    //   1411: goto -> 668
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar\\u.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */