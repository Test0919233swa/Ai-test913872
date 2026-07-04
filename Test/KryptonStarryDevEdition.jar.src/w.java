import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum w {
  brw, mmf, sb, xz, lks;
  
  public static final MethodHandle[] gqc;
  
  static {
    // Byte code:
    //   0: ldc -62239182
    //   2: dup
    //   3: ishr
    //   4: sipush #-205
    //   7: ixor
    //   8: anewarray java/lang/invoke/MethodHandle
    //   11: putstatic w.gqc : [Ljava/lang/invoke/MethodHandle;
    //   14: goto -> 315
    //   17: swap
    //   18: ldc 403972081
    //   20: ldc -770251805
    //   22: iand
    //   23: bipush #14
    //   25: ior
    //   26: ldc 1285657615
    //   28: iand
    //   29: dup2
    //   30: if_icmpge -> 275
    //   33: pop
    //   34: dup2
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   40: iconst_0
    //   41: ixor
    //   42: sipush #142
    //   45: isub
    //   46: sipush #197
    //   49: iadd
    //   50: bipush #30
    //   52: iadd
    //   53: bipush #53
    //   55: iadd
    //   56: i2c
    //   57: dup
    //   58: dup2_x2
    //   59: pop2
    //   60: dup2_x2
    //   61: dup2_x1
    //   62: pop2
    //   63: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   68: pop
    //   69: ldc -1847892419
    //   71: ldc -2054287015
    //   73: dup
    //   74: iadd
    //   75: imul
    //   76: iconst_1
    //   77: ior
    //   78: ldc 605077765
    //   80: iand
    //   81: iadd
    //   82: swap
    //   83: goto -> 17
    //   86: swap
    //   87: ldc 1384969514
    //   89: ldc -1990887751
    //   91: ixor
    //   92: bipush #8
    //   94: ior
    //   95: bipush #104
    //   97: iand
    //   98: dup2
    //   99: if_icmpge -> 167
    //   102: pop
    //   103: dup2
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   109: bipush #117
    //   111: isub
    //   112: dup
    //   113: ldc 65532
    //   115: iand
    //   116: iconst_2
    //   117: ishr
    //   118: swap
    //   119: bipush #14
    //   121: ishl
    //   122: ior
    //   123: dup
    //   124: ldc 65472
    //   126: iand
    //   127: bipush #6
    //   129: ishr
    //   130: swap
    //   131: bipush #10
    //   133: ishl
    //   134: ior
    //   135: sipush #248
    //   138: isub
    //   139: bipush #55
    //   141: ixor
    //   142: i2c
    //   143: dup
    //   144: dup2_x2
    //   145: pop2
    //   146: dup2_x2
    //   147: dup2_x1
    //   148: pop2
    //   149: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   154: pop
    //   155: ldc 289563237
    //   157: dup
    //   158: ishl
    //   159: ldc 676088993
    //   161: ixor
    //   162: iadd
    //   163: swap
    //   164: goto -> 86
    //   167: pop2
    //   168: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   173: iconst_4
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   179: checkcast w
    //   182: putstatic w.lks : Lw;
    //   185: <illegal opcode> JNT : ()[Lw;
    //   190: checkcast [Lw;
    //   193: putstatic w.evor : [Lw;
    //   196: return
    //   197: swap
    //   198: ldc -1990608668
    //   200: ldc 67456233
    //   202: iushr
    //   203: ldc 4500692
    //   205: ixor
    //   206: dup2
    //   207: if_icmpge -> 454
    //   210: pop
    //   211: dup2
    //   212: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   217: dup
    //   218: ldc 49152
    //   220: iand
    //   221: bipush #14
    //   223: ishr
    //   224: swap
    //   225: iconst_2
    //   226: ishl
    //   227: ior
    //   228: bipush #40
    //   230: iadd
    //   231: bipush #111
    //   233: isub
    //   234: sipush #229
    //   237: iadd
    //   238: dup
    //   239: ldc 61440
    //   241: iand
    //   242: bipush #12
    //   244: ishr
    //   245: swap
    //   246: iconst_4
    //   247: ishl
    //   248: ior
    //   249: i2c
    //   250: dup
    //   251: dup2_x2
    //   252: pop2
    //   253: dup2_x2
    //   254: dup2_x1
    //   255: pop2
    //   256: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   261: pop
    //   262: ldc -521579614
    //   264: ldc 215882174
    //   266: ior
    //   267: ldc -318809153
    //   269: ixor
    //   270: iadd
    //   271: swap
    //   272: goto -> 197
    //   275: pop2
    //   276: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   281: iconst_2
    //   282: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   287: checkcast w
    //   290: putstatic w.sb : Lw;
    //   293: ldc -123651032
    //   295: dup
    //   296: iushr
    //   297: iconst_0
    //   298: ior
    //   299: ldc -1291370302
    //   301: iand
    //   302: ldc '￼￼Ώ鿼Ώ'
    //   304: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   309: checkcast java/lang/StringBuilder
    //   312: goto -> 318
    //   315: goto -> 580
    //   318: swap
    //   319: ldc -177760266
    //   321: ldc -121133359
    //   323: iand
    //   324: ldc -263747883
    //   326: ixor
    //   327: dup2
    //   328: if_icmpge -> 603
    //   331: pop
    //   332: dup2
    //   333: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   338: dup
    //   339: ldc 32768
    //   341: iand
    //   342: bipush #15
    //   344: ishr
    //   345: swap
    //   346: iconst_1
    //   347: ishl
    //   348: ior
    //   349: bipush #26
    //   351: iadd
    //   352: dup
    //   353: ldc 63488
    //   355: iand
    //   356: bipush #11
    //   358: ishr
    //   359: swap
    //   360: iconst_5
    //   361: ishl
    //   362: ior
    //   363: dup
    //   364: ldc 49152
    //   366: iand
    //   367: bipush #14
    //   369: ishr
    //   370: swap
    //   371: iconst_2
    //   372: ishl
    //   373: ior
    //   374: dup
    //   375: ldc 65504
    //   377: iand
    //   378: iconst_5
    //   379: ishr
    //   380: swap
    //   381: bipush #11
    //   383: ishl
    //   384: ior
    //   385: i2c
    //   386: dup
    //   387: dup2_x2
    //   388: pop2
    //   389: dup2_x2
    //   390: dup2_x1
    //   391: pop2
    //   392: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   397: pop
    //   398: ldc -1940662142
    //   400: ldc -1894123386
    //   402: isub
    //   403: iconst_1
    //   404: ior
    //   405: ldc 38019075
    //   407: iand
    //   408: iadd
    //   409: swap
    //   410: goto -> 318
    //   413: pop2
    //   414: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   419: iconst_0
    //   420: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   425: checkcast w
    //   428: putstatic w.brw : Lw;
    //   431: ldc -1487340445
    //   433: ldc 203784971
    //   435: imul
    //   436: iconst_0
    //   437: ior
    //   438: ldc 620830388
    //   440: iand
    //   441: ldc 'ퟙꏙ꿙꿙菙鯙鏙쟙'
    //   443: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   448: checkcast java/lang/StringBuilder
    //   451: goto -> 197
    //   454: pop2
    //   455: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   460: iconst_1
    //   461: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   466: checkcast w
    //   469: putstatic w.mmf : Lw;
    //   472: ldc -1214098361
    //   474: dup
    //   475: imul
    //   476: iconst_0
    //   477: ior
    //   478: ldc -1207614464
    //   480: iand
    //   481: ldc '￐ￅￃﾸ﾿ﾻￕￌ﾿ￂￂﾷﾽﾻ￈'
    //   483: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   488: checkcast java/lang/StringBuilder
    //   491: goto -> 17
    //   494: swap
    //   495: ldc -219630772
    //   497: dup
    //   498: iadd
    //   499: bipush #16
    //   501: ior
    //   502: ldc 405575730
    //   504: iand
    //   505: dup2
    //   506: if_icmpge -> 413
    //   509: pop
    //   510: dup2
    //   511: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   516: sipush #244
    //   519: ixor
    //   520: dup
    //   521: ldc 65532
    //   523: iand
    //   524: iconst_2
    //   525: ishr
    //   526: swap
    //   527: bipush #14
    //   529: ishl
    //   530: ior
    //   531: sipush #217
    //   534: ixor
    //   535: dup
    //   536: ldc 65535
    //   538: iand
    //   539: iconst_0
    //   540: ishr
    //   541: swap
    //   542: bipush #16
    //   544: ishl
    //   545: ior
    //   546: sipush #247
    //   549: isub
    //   550: i2c
    //   551: dup
    //   552: dup2_x2
    //   553: pop2
    //   554: dup2_x2
    //   555: dup2_x1
    //   556: pop2
    //   557: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   562: pop
    //   563: ldc 2023344900
    //   565: ldc 1433930661
    //   567: dup
    //   568: ior
    //   569: ishr
    //   570: iconst_1
    //   571: ior
    //   572: ldc -802025467
    //   574: iand
    //   575: iadd
    //   576: swap
    //   577: goto -> 494
    //   580: ldc -714755570
    //   582: ldc -1845737961
    //   584: iadd
    //   585: iconst_0
    //   586: ior
    //   587: ldc -2004613160
    //   589: iand
    //   590: ldc 'ڨݰڄݼݠڴڐڄݨۈڼڴݰݼݠڴ'
    //   592: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   597: checkcast java/lang/StringBuilder
    //   600: goto -> 494
    //   603: pop2
    //   604: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   609: iconst_3
    //   610: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   615: checkcast w
    //   618: putstatic w.xz : Lw;
    //   621: ldc -1823343873
    //   623: ldc -957809238
    //   625: iadd
    //   626: iconst_0
    //   627: ior
    //   628: ldc 75825668
    //   630: iand
    //   631: ldc '彶癶獶獶湶桶橶嵶'
    //   633: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   638: checkcast java/lang/StringBuilder
    //   641: goto -> 86
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 287
    //   3: sipush #159
    //   6: goto -> 1305
    //   9: i2c
    //   10: goto -> 1142
    //   13: ldc_w 1666945765
    //   16: goto -> 792
    //   19: ixor
    //   20: goto -> 3
    //   23: ior
    //   24: goto -> 475
    //   27: ishl
    //   28: goto -> 649
    //   31: isub
    //   32: goto -> 415
    //   35: ixor
    //   36: goto -> 1073
    //   39: ldc 32768
    //   41: goto -> 321
    //   44: ldc_w 65024
    //   47: goto -> 258
    //   50: ishl
    //   51: goto -> 537
    //   54: iconst_0
    //   55: goto -> 1196
    //   58: bipush #45
    //   60: iadd
    //   61: goto -> 499
    //   64: ldc_w 499414749
    //   67: goto -> 1101
    //   70: ishr
    //   71: swap
    //   72: bipush #7
    //   74: goto -> 1138
    //   77: bipush #124
    //   79: goto -> 1065
    //   82: isub
    //   83: goto -> 1204
    //   86: goto -> 1286
    //   89: iconst_5
    //   90: goto -> 704
    //   93: iand
    //   94: goto -> 89
    //   97: isub
    //   98: goto -> 1121
    //   101: aload_3
    //   102: iconst_0
    //   103: aaload
    //   104: checkcast java/lang/Integer
    //   107: invokevirtual intValue : ()I
    //   110: istore #4
    //   112: aload_3
    //   113: iconst_1
    //   114: aaload
    //   115: checkcast java/lang/String
    //   118: new java/lang/StringBuilder
    //   121: dup
    //   122: dup2_x1
    //   123: pop2
    //   124: invokespecial <init> : (Ljava/lang/String;)V
    //   127: ldc_w -1815861575
    //   130: goto -> 593
    //   133: sipush #139
    //   136: goto -> 371
    //   139: ixor
    //   140: goto -> 355
    //   143: dup
    //   144: goto -> 1240
    //   147: iconst_1
    //   148: goto -> 885
    //   151: ldc_w 606779306
    //   154: goto -> 509
    //   157: bipush #15
    //   159: goto -> 424
    //   162: iadd
    //   163: goto -> 13
    //   166: iadd
    //   167: goto -> 1040
    //   170: ldc_w 1672424804
    //   173: goto -> 442
    //   176: ldc_w 911047403
    //   179: goto -> 1332
    //   182: ldc_w 65528
    //   185: goto -> 399
    //   188: swap
    //   189: iconst_0
    //   190: ishl
    //   191: goto -> 760
    //   194: goto -> 749
    //   197: ldc_w 693453382
    //   200: goto -> 1154
    //   203: i2c
    //   204: goto -> 452
    //   207: dup
    //   208: goto -> 711
    //   211: pop2
    //   212: invokevirtual toString : ()Ljava/lang/String;
    //   215: ldc w
    //   217: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   220: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   223: astore #6
    //   225: aload_3
    //   226: iconst_3
    //   227: aaload
    //   228: checkcast java/lang/String
    //   231: new java/lang/StringBuilder
    //   234: dup
    //   235: dup2_x1
    //   236: pop2
    //   237: invokespecial <init> : (Ljava/lang/String;)V
    //   240: ldc_w 1449493290
    //   243: goto -> 64
    //   246: dup
    //   247: ifnonnull -> 565
    //   250: goto -> 1362
    //   253: iconst_0
    //   254: iand
    //   255: goto -> 1280
    //   258: iand
    //   259: goto -> 1387
    //   262: iadd
    //   263: goto -> 879
    //   266: aload_0
    //   267: aload #7
    //   269: aload #5
    //   271: aload #6
    //   273: ldc w
    //   275: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   278: goto -> 565
    //   281: ldc_w 1666945765
    //   284: goto -> 82
    //   287: goto -> 735
    //   290: aload_2
    //   291: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   294: goto -> 375
    //   297: dup2
    //   298: invokevirtual charAt : (I)C
    //   301: goto -> 1319
    //   304: aload_0
    //   305: aload #7
    //   307: aload #5
    //   309: aload #6
    //   311: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   314: goto -> 565
    //   317: iconst_3
    //   318: goto -> 468
    //   321: iand
    //   322: goto -> 1085
    //   325: ior
    //   326: goto -> 133
    //   329: ldc_w 65408
    //   332: goto -> 716
    //   335: iadd
    //   336: goto -> 625
    //   339: iconst_2
    //   340: goto -> 1130
    //   343: isub
    //   344: goto -> 197
    //   347: dup
    //   348: goto -> 395
    //   351: ishl
    //   352: goto -> 54
    //   355: ior
    //   356: goto -> 1036
    //   359: sipush #210
    //   362: goto -> 685
    //   365: ldc_w 1561444404
    //   368: goto -> 1046
    //   371: isub
    //   372: goto -> 77
    //   375: astore_0
    //   376: new java/lang/invoke/MutableCallSite
    //   379: dup
    //   380: aload_0
    //   381: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   384: areturn
    //   385: ldc_w 451177286
    //   388: goto -> 1126
    //   391: isub
    //   392: goto -> 436
    //   395: ior
    //   396: goto -> 147
    //   399: iand
    //   400: goto -> 317
    //   403: getstatic w.gqc : [Ljava/lang/invoke/MethodHandle;
    //   406: iload #10
    //   408: goto -> 1221
    //   411: iand
    //   412: goto -> 903
    //   415: dup
    //   416: goto -> 182
    //   419: bipush #53
    //   421: goto -> 1134
    //   424: ishr
    //   425: swap
    //   426: iconst_1
    //   427: goto -> 27
    //   430: ldc_w -989437759
    //   433: goto -> 411
    //   436: ldc_w 376027262
    //   439: goto -> 796
    //   442: isub
    //   443: goto -> 965
    //   446: ldc_w 933971590
    //   449: goto -> 162
    //   452: dup
    //   453: goto -> 1090
    //   456: ldc_w 295335303
    //   459: goto -> 575
    //   462: ldc_w 1882430414
    //   465: goto -> 166
    //   468: ishr
    //   469: swap
    //   470: bipush #13
    //   472: goto -> 907
    //   475: sipush #153
    //   478: goto -> 97
    //   481: dup2
    //   482: goto -> 513
    //   485: ixor
    //   486: goto -> 495
    //   489: ldc_w -1056767999
    //   492: goto -> 1246
    //   495: i2c
    //   496: goto -> 519
    //   499: bipush #23
    //   501: goto -> 1200
    //   504: ldc 65504
    //   506: goto -> 93
    //   509: isub
    //   510: goto -> 925
    //   513: if_icmpge -> 843
    //   516: goto -> 1383
    //   519: dup
    //   520: dup2_x2
    //   521: pop2
    //   522: dup2_x2
    //   523: dup2_x1
    //   524: pop2
    //   525: invokevirtual setCharAt : (IC)V
    //   528: goto -> 1268
    //   531: ldc_w -1295773947
    //   534: goto -> 1276
    //   537: ior
    //   538: goto -> 559
    //   541: ldc_w 449819908
    //   544: swap
    //   545: iadd
    //   546: goto -> 1109
    //   549: ldc_w -1052660028
    //   552: goto -> 700
    //   555: dup
    //   556: goto -> 504
    //   559: sipush #150
    //   562: goto -> 1264
    //   565: dup
    //   566: getstatic w.gqc : [Ljava/lang/invoke/MethodHandle;
    //   569: swap
    //   570: iload #10
    //   572: goto -> 446
    //   575: ixor
    //   576: goto -> 837
    //   579: sipush #136
    //   582: goto -> 31
    //   585: isub
    //   586: goto -> 170
    //   589: iadd
    //   590: goto -> 611
    //   593: ldc_w -45603042
    //   596: goto -> 351
    //   599: ixor
    //   600: goto -> 930
    //   603: iadd
    //   604: goto -> 786
    //   607: isub
    //   608: goto -> 462
    //   611: ldc_w 1936289495
    //   614: goto -> 343
    //   617: dup
    //   618: goto -> 44
    //   621: ishl
    //   622: goto -> 1210
    //   625: ldc_w 969002674
    //   628: goto -> 1250
    //   631: ldc_w 504249795
    //   634: goto -> 822
    //   637: sipush #191
    //   640: goto -> 1309
    //   643: ldc_w 278784316
    //   646: goto -> 603
    //   649: ior
    //   650: goto -> 1025
    //   653: ldc_w 278784316
    //   656: goto -> 1177
    //   659: pop2
    //   660: invokevirtual toString : ()Ljava/lang/String;
    //   663: iconst_0
    //   664: ldc w
    //   666: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   669: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   672: astore #7
    //   674: iload #4
    //   676: goto -> 1326
    //   679: ishr
    //   680: swap
    //   681: iconst_1
    //   682: goto -> 1054
    //   685: iadd
    //   686: goto -> 1020
    //   689: dup2
    //   690: invokevirtual charAt : (I)C
    //   693: goto -> 810
    //   696: isub
    //   697: goto -> 653
    //   700: ixor
    //   701: goto -> 749
    //   704: ishr
    //   705: swap
    //   706: bipush #11
    //   708: goto -> 1016
    //   711: ldc 32768
    //   713: goto -> 936
    //   716: iand
    //   717: goto -> 800
    //   720: ldc_w 901460922
    //   723: goto -> 541
    //   726: dup2
    //   727: goto -> 889
    //   730: bipush #126
    //   732: goto -> 19
    //   735: aload_3
    //   736: iconst_4
    //   737: aaload
    //   738: checkcast java/lang/Integer
    //   741: invokevirtual intValue : ()I
    //   744: istore #10
    //   746: goto -> 403
    //   749: swap
    //   750: dup
    //   751: invokevirtual length : ()I
    //   754: swap
    //   755: dup_x2
    //   756: pop
    //   757: goto -> 1113
    //   760: ior
    //   761: goto -> 143
    //   764: iand
    //   765: goto -> 1301
    //   768: pop
    //   769: goto -> 297
    //   772: ldc_w 1811482150
    //   775: goto -> 585
    //   778: dup
    //   779: goto -> 329
    //   782: pop
    //   783: goto -> 385
    //   786: ldc_w 755383095
    //   789: goto -> 35
    //   792: isub
    //   793: goto -> 1336
    //   796: isub
    //   797: goto -> 365
    //   800: bipush #7
    //   802: goto -> 1214
    //   805: bipush #53
    //   807: goto -> 1366
    //   810: dup
    //   811: goto -> 253
    //   814: isub
    //   815: goto -> 203
    //   818: ior
    //   819: goto -> 489
    //   822: iadd
    //   823: goto -> 456
    //   826: swap
    //   827: dup
    //   828: invokevirtual length : ()I
    //   831: swap
    //   832: dup_x2
    //   833: pop
    //   834: goto -> 726
    //   837: ldc_w 1798560728
    //   840: goto -> 607
    //   843: pop2
    //   844: invokevirtual toString : ()Ljava/lang/String;
    //   847: astore #5
    //   849: aload_3
    //   850: iconst_2
    //   851: aaload
    //   852: checkcast java/lang/String
    //   855: new java/lang/StringBuilder
    //   858: dup
    //   859: dup2_x1
    //   860: pop2
    //   861: invokespecial <init> : (Ljava/lang/String;)V
    //   864: ldc_w -150154193
    //   867: goto -> 176
    //   870: bipush #92
    //   872: goto -> 899
    //   875: iand
    //   876: goto -> 1378
    //   879: ldc_w 969002674
    //   882: goto -> 589
    //   885: ior
    //   886: goto -> 430
    //   889: if_icmpge -> 659
    //   892: goto -> 768
    //   895: isub
    //   896: goto -> 643
    //   899: iadd
    //   900: goto -> 730
    //   903: iadd
    //   904: goto -> 194
    //   907: ishl
    //   908: goto -> 1272
    //   911: ixor
    //   912: goto -> 151
    //   915: ior
    //   916: goto -> 1079
    //   919: ldc_w 1936289495
    //   922: goto -> 1158
    //   925: swap
    //   926: aastore
    //   927: goto -> 290
    //   930: sipush #163
    //   933: goto -> 814
    //   936: iand
    //   937: goto -> 157
    //   940: pop
    //   941: goto -> 1058
    //   944: ldc_w 693453382
    //   947: goto -> 1069
    //   950: sipush #254
    //   953: goto -> 485
    //   956: goto -> 826
    //   959: ldc_w 1113553287
    //   962: goto -> 895
    //   965: lookupswitch default -> 1392, 90896663 -> 1162, 1043963137 -> 304, 1273108795 -> 1227, 1305052132 -> 304, 1936269954 -> 266
    //   1016: ishl
    //   1017: goto -> 325
    //   1020: bipush #84
    //   1022: goto -> 1370
    //   1025: bipush #66
    //   1027: goto -> 1342
    //   1030: ldc_w 38346558
    //   1033: goto -> 347
    //   1036: iconst_1
    //   1037: goto -> 818
    //   1040: ldc_w 951698257
    //   1043: goto -> 1117
    //   1046: iadd
    //   1047: goto -> 631
    //   1050: dup
    //   1051: goto -> 39
    //   1054: ishl
    //   1055: goto -> 1185
    //   1058: dup2
    //   1059: invokevirtual charAt : (I)C
    //   1062: goto -> 58
    //   1065: isub
    //   1066: goto -> 9
    //   1069: ixor
    //   1070: goto -> 1352
    //   1073: ldc_w 606779306
    //   1076: goto -> 1374
    //   1079: ldc_w 104076865
    //   1082: goto -> 764
    //   1085: bipush #15
    //   1087: goto -> 679
    //   1090: dup2_x2
    //   1091: pop2
    //   1092: dup2_x2
    //   1093: dup2_x1
    //   1094: pop2
    //   1095: invokevirtual setCharAt : (IC)V
    //   1098: goto -> 1181
    //   1101: iushr
    //   1102: goto -> 339
    //   1105: aaload
    //   1106: goto -> 246
    //   1109: iconst_1
    //   1110: goto -> 915
    //   1113: dup2
    //   1114: goto -> 1313
    //   1117: isub
    //   1118: goto -> 772
    //   1121: bipush #31
    //   1123: goto -> 1297
    //   1126: dup
    //   1127: goto -> 1408
    //   1130: ixor
    //   1131: goto -> 826
    //   1134: isub
    //   1135: goto -> 1050
    //   1138: ishl
    //   1139: goto -> 23
    //   1142: dup
    //   1143: dup2_x2
    //   1144: pop2
    //   1145: dup2_x2
    //   1146: dup2_x1
    //   1147: pop2
    //   1148: invokevirtual setCharAt : (IC)V
    //   1151: goto -> 782
    //   1154: ixor
    //   1155: goto -> 959
    //   1158: isub
    //   1159: goto -> 944
    //   1162: aload_0
    //   1163: aload #7
    //   1165: aload #6
    //   1167: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1170: goto -> 565
    //   1173: iadd
    //   1174: goto -> 281
    //   1177: iadd
    //   1178: goto -> 1258
    //   1181: pop
    //   1182: goto -> 720
    //   1185: ior
    //   1186: goto -> 1403
    //   1189: ishr
    //   1190: swap
    //   1191: bipush #6
    //   1193: goto -> 50
    //   1196: ior
    //   1197: goto -> 531
    //   1200: iadd
    //   1201: goto -> 359
    //   1204: ldc_w 1710962875
    //   1207: goto -> 262
    //   1210: ior
    //   1211: goto -> 555
    //   1214: ishr
    //   1215: swap
    //   1216: bipush #9
    //   1218: goto -> 621
    //   1221: ldc_w 933971590
    //   1224: goto -> 1173
    //   1227: aload_0
    //   1228: aload #7
    //   1230: aload #5
    //   1232: aload #6
    //   1234: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1237: goto -> 565
    //   1240: ldc_w 64512
    //   1243: goto -> 875
    //   1246: iand
    //   1247: goto -> 1358
    //   1250: iadd
    //   1251: goto -> 919
    //   1254: isub
    //   1255: goto -> 207
    //   1258: ldc_w 755383095
    //   1261: goto -> 911
    //   1264: ixor
    //   1265: goto -> 617
    //   1268: pop
    //   1269: goto -> 1030
    //   1272: ior
    //   1273: goto -> 1346
    //   1276: iand
    //   1277: goto -> 1286
    //   1280: bipush #16
    //   1282: ishr
    //   1283: goto -> 188
    //   1286: swap
    //   1287: dup
    //   1288: invokevirtual length : ()I
    //   1291: swap
    //   1292: dup_x2
    //   1293: pop
    //   1294: goto -> 481
    //   1297: ixor
    //   1298: goto -> 419
    //   1301: iadd
    //   1302: goto -> 86
    //   1305: iadd
    //   1306: goto -> 778
    //   1309: isub
    //   1310: goto -> 805
    //   1313: if_icmpge -> 211
    //   1316: goto -> 940
    //   1319: sipush #149
    //   1322: iadd
    //   1323: goto -> 637
    //   1326: ldc_w 2113063014
    //   1329: goto -> 391
    //   1332: ixor
    //   1333: goto -> 549
    //   1336: ldc_w 1710962875
    //   1339: goto -> 335
    //   1342: ixor
    //   1343: goto -> 950
    //   1346: sipush #195
    //   1349: goto -> 1254
    //   1352: ldc_w 1113553287
    //   1355: goto -> 696
    //   1358: iadd
    //   1359: goto -> 956
    //   1362: pop
    //   1363: goto -> 101
    //   1366: iadd
    //   1367: goto -> 870
    //   1370: iadd
    //   1371: goto -> 579
    //   1374: isub
    //   1375: goto -> 1105
    //   1378: bipush #10
    //   1380: goto -> 1189
    //   1383: pop
    //   1384: goto -> 689
    //   1387: bipush #9
    //   1389: goto -> 70
    //   1392: new java/lang/UnsupportedOperationException
    //   1395: dup
    //   1396: ldc_w 'Unsupported handle type!'
    //   1399: invokespecial <init> : (Ljava/lang/String;)V
    //   1402: athrow
    //   1403: bipush #57
    //   1405: goto -> 599
    //   1408: dup
    //   1409: goto -> 139
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 299
    //   3: sipush #160
    //   6: isub
    //   7: goto -> 283
    //   10: iand
    //   11: bipush #15
    //   13: goto -> 573
    //   16: dup2
    //   17: goto -> 41
    //   20: ldc 61440
    //   22: goto -> 1326
    //   25: ldc_w 151326818
    //   28: goto -> 1233
    //   31: iadd
    //   32: goto -> 982
    //   35: ldc_w 590507409
    //   38: goto -> 579
    //   41: if_icmpge -> 1178
    //   44: goto -> 772
    //   47: i2c
    //   48: goto -> 707
    //   51: iadd
    //   52: goto -> 1249
    //   55: iand
    //   56: bipush #15
    //   58: goto -> 340
    //   61: new java/lang/UnsupportedOperationException
    //   64: dup
    //   65: ldc_w 'Unsupported handle type!'
    //   68: invokespecial <init> : (Ljava/lang/String;)V
    //   71: athrow
    //   72: dup2
    //   73: invokevirtual charAt : (I)C
    //   76: goto -> 3
    //   79: sipush #134
    //   82: goto -> 1144
    //   85: ishl
    //   86: ior
    //   87: goto -> 1344
    //   90: iand
    //   91: bipush #6
    //   93: goto -> 857
    //   96: iconst_0
    //   97: goto -> 484
    //   100: ishl
    //   101: ior
    //   102: goto -> 701
    //   105: ishr
    //   106: swap
    //   107: iconst_0
    //   108: goto -> 223
    //   111: sipush #156
    //   114: isub
    //   115: goto -> 1174
    //   118: ixor
    //   119: goto -> 891
    //   122: ldc_w 415175951
    //   125: goto -> 213
    //   128: ldc_w 1772175743
    //   131: goto -> 152
    //   134: goto -> 757
    //   137: ixor
    //   138: goto -> 1313
    //   141: ldc_w 3194868
    //   144: goto -> 494
    //   147: bipush #12
    //   149: goto -> 1243
    //   152: isub
    //   153: goto -> 809
    //   156: isub
    //   157: goto -> 743
    //   160: ldc_w 853786191
    //   163: goto -> 874
    //   166: dup
    //   167: dup2_x2
    //   168: pop2
    //   169: dup2_x2
    //   170: dup2_x1
    //   171: pop2
    //   172: invokevirtual setCharAt : (IC)V
    //   175: goto -> 1026
    //   178: goto -> 942
    //   181: pop
    //   182: goto -> 719
    //   185: dup
    //   186: ldc 61440
    //   188: goto -> 776
    //   191: dup
    //   192: ldc_w 65408
    //   195: iand
    //   196: bipush #7
    //   198: ishr
    //   199: swap
    //   200: bipush #9
    //   202: ishl
    //   203: ior
    //   204: goto -> 669
    //   207: sipush #178
    //   210: goto -> 665
    //   213: iadd
    //   214: goto -> 1211
    //   217: if_icmpge -> 1042
    //   220: goto -> 358
    //   223: ishl
    //   224: goto -> 533
    //   227: ldc_w 1401337769
    //   230: iushr
    //   231: goto -> 782
    //   234: dup
    //   235: goto -> 1291
    //   238: ixor
    //   239: goto -> 122
    //   242: sipush #196
    //   245: ixor
    //   246: goto -> 498
    //   249: ior
    //   250: goto -> 25
    //   253: dup2
    //   254: invokevirtual charAt : (I)C
    //   257: goto -> 563
    //   260: ixor
    //   261: goto -> 1030
    //   264: pop
    //   265: goto -> 959
    //   268: sipush #163
    //   271: goto -> 461
    //   274: iand
    //   275: bipush #10
    //   277: goto -> 1319
    //   280: goto -> 1130
    //   283: dup
    //   284: ldc_w 65408
    //   287: iand
    //   288: bipush #7
    //   290: ishr
    //   291: swap
    //   292: bipush #9
    //   294: ishl
    //   295: ior
    //   296: goto -> 191
    //   299: goto -> 648
    //   302: ldc_w 590507409
    //   305: goto -> 559
    //   308: astore_0
    //   309: new java/lang/invoke/MutableCallSite
    //   312: dup
    //   313: aload_0
    //   314: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   317: areturn
    //   318: dup
    //   319: ldc_w 65520
    //   322: iand
    //   323: iconst_4
    //   324: ishr
    //   325: swap
    //   326: bipush #12
    //   328: ishl
    //   329: ior
    //   330: goto -> 1217
    //   333: dup
    //   334: ifnonnull -> 749
    //   337: goto -> 264
    //   340: ishr
    //   341: swap
    //   342: iconst_1
    //   343: goto -> 882
    //   346: ldc_w -783374900
    //   349: goto -> 935
    //   352: nop
    //   353: nop
    //   354: nop
    //   355: nop
    //   356: nop
    //   357: athrow
    //   358: pop
    //   359: goto -> 827
    //   362: ldc_w 913131032
    //   365: goto -> 31
    //   368: ior
    //   369: goto -> 541
    //   372: isub
    //   373: goto -> 569
    //   376: lookupswitch default -> 61, 419056636 -> 1120, 1023510224 -> 1237, 1127750201 -> 737, 2122079295 -> 695
    //   420: iand
    //   421: goto -> 870
    //   424: dup
    //   425: getstatic w.gqc : [Ljava/lang/invoke/MethodHandle;
    //   428: swap
    //   429: iload #10
    //   431: goto -> 488
    //   434: ishr
    //   435: swap
    //   436: iconst_4
    //   437: goto -> 100
    //   440: imul
    //   441: goto -> 96
    //   444: goto -> 627
    //   447: ldc_w 1229440982
    //   450: goto -> 1148
    //   453: ior
    //   454: goto -> 1338
    //   457: isub
    //   458: goto -> 1126
    //   461: ixor
    //   462: goto -> 207
    //   465: pop
    //   466: goto -> 72
    //   469: swap
    //   470: aastore
    //   471: goto -> 1130
    //   474: isub
    //   475: goto -> 976
    //   478: ldc_w 584615915
    //   481: goto -> 118
    //   484: ior
    //   485: goto -> 962
    //   488: ldc_w 1500174967
    //   491: goto -> 537
    //   494: iadd
    //   495: goto -> 302
    //   498: dup
    //   499: ldc_w 64512
    //   502: goto -> 274
    //   505: dup
    //   506: ldc_w 65024
    //   509: iand
    //   510: bipush #9
    //   512: ishr
    //   513: swap
    //   514: bipush #7
    //   516: ishl
    //   517: ior
    //   518: goto -> 1267
    //   521: ldc_w 526077718
    //   524: goto -> 555
    //   527: ldc_w 1409359542
    //   530: goto -> 372
    //   533: ior
    //   534: goto -> 268
    //   537: isub
    //   538: goto -> 128
    //   541: ldc_w 872466441
    //   544: goto -> 420
    //   547: iand
    //   548: goto -> 627
    //   551: iadd
    //   552: goto -> 134
    //   555: isub
    //   556: goto -> 689
    //   559: iadd
    //   560: goto -> 1036
    //   563: bipush #78
    //   565: ixor
    //   566: goto -> 185
    //   569: aaload
    //   570: goto -> 333
    //   573: ishr
    //   574: swap
    //   575: iconst_1
    //   576: goto -> 85
    //   579: iadd
    //   580: goto -> 901
    //   583: isub
    //   584: goto -> 1110
    //   587: ixor
    //   588: goto -> 47
    //   591: ldc_w -2130181881
    //   594: iand
    //   595: goto -> 551
    //   598: pop2
    //   599: invokevirtual toString : ()Ljava/lang/String;
    //   602: ldc w
    //   604: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   607: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   610: invokevirtual returnType : ()Ljava/lang/Class;
    //   613: astore #7
    //   615: aload_0
    //   616: aload #6
    //   618: aload #5
    //   620: aload #7
    //   622: iload #4
    //   624: goto -> 478
    //   627: swap
    //   628: dup
    //   629: invokevirtual length : ()I
    //   632: swap
    //   633: dup_x2
    //   634: pop
    //   635: goto -> 1271
    //   638: iadd
    //   639: goto -> 1022
    //   642: ldc_w -1936228352
    //   645: goto -> 1275
    //   648: iconst_0
    //   649: istore #11
    //   651: aload_3
    //   652: iconst_4
    //   653: aaload
    //   654: checkcast java/lang/Integer
    //   657: invokevirtual intValue : ()I
    //   660: istore #10
    //   662: goto -> 1330
    //   665: isub
    //   666: goto -> 79
    //   669: dup
    //   670: ldc_w 65520
    //   673: iand
    //   674: iconst_4
    //   675: ishr
    //   676: swap
    //   677: bipush #12
    //   679: ishl
    //   680: ior
    //   681: goto -> 913
    //   684: ishl
    //   685: ior
    //   686: goto -> 834
    //   689: ldc_w 981580094
    //   692: goto -> 793
    //   695: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   698: goto -> 749
    //   701: dup
    //   702: ldc 65472
    //   704: goto -> 90
    //   707: dup
    //   708: dup2_x2
    //   709: pop2
    //   710: dup2_x2
    //   711: dup2_x1
    //   712: pop2
    //   713: invokevirtual setCharAt : (IC)V
    //   716: goto -> 181
    //   719: ldc_w -1141328948
    //   722: goto -> 1285
    //   725: bipush #60
    //   727: goto -> 474
    //   730: sipush #221
    //   733: ixor
    //   734: goto -> 1114
    //   737: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   740: goto -> 749
    //   743: ldc_w 1229440982
    //   746: goto -> 137
    //   749: iload #11
    //   751: ifeq -> 424
    //   754: goto -> 280
    //   757: swap
    //   758: dup
    //   759: invokevirtual length : ()I
    //   762: swap
    //   763: dup_x2
    //   764: pop
    //   765: goto -> 16
    //   768: dup
    //   769: goto -> 20
    //   772: pop
    //   773: goto -> 253
    //   776: iand
    //   777: bipush #12
    //   779: goto -> 434
    //   782: iconst_1
    //   783: ior
    //   784: goto -> 802
    //   787: ldc_w 1409359542
    //   790: goto -> 1309
    //   793: ixor
    //   794: goto -> 362
    //   797: bipush #41
    //   799: goto -> 583
    //   802: ldc_w -1156546043
    //   805: iand
    //   806: goto -> 819
    //   809: ldc_w 1190391628
    //   812: goto -> 823
    //   815: isub
    //   816: goto -> 141
    //   819: iadd
    //   820: goto -> 178
    //   823: iadd
    //   824: goto -> 160
    //   827: dup2
    //   828: invokevirtual charAt : (I)C
    //   831: goto -> 1295
    //   834: dup
    //   835: ldc 32768
    //   837: goto -> 10
    //   840: isub
    //   841: goto -> 1156
    //   844: isub
    //   845: goto -> 376
    //   848: bipush #16
    //   850: goto -> 105
    //   853: isub
    //   854: goto -> 1002
    //   857: ishr
    //   858: swap
    //   859: bipush #10
    //   861: goto -> 1262
    //   864: ldc_w 1500174967
    //   867: goto -> 853
    //   870: iadd
    //   871: goto -> 444
    //   874: isub
    //   875: goto -> 1205
    //   878: iconst_0
    //   879: goto -> 1008
    //   882: ishl
    //   883: ior
    //   884: goto -> 111
    //   887: isub
    //   888: goto -> 447
    //   891: ldc_w 176087158
    //   894: goto -> 1012
    //   897: pop
    //   898: goto -> 1016
    //   901: ldc_w 1266001570
    //   904: goto -> 156
    //   907: ldc_w -594841395
    //   910: goto -> 227
    //   913: bipush #115
    //   915: ixor
    //   916: goto -> 1137
    //   919: dup
    //   920: ldc_w 64512
    //   923: iand
    //   924: bipush #10
    //   926: ishr
    //   927: swap
    //   928: bipush #6
    //   930: ishl
    //   931: ior
    //   932: goto -> 318
    //   935: ldc_w 1403973829
    //   938: ishl
    //   939: goto -> 457
    //   942: swap
    //   943: dup
    //   944: invokevirtual length : ()I
    //   947: swap
    //   948: dup_x2
    //   949: pop
    //   950: goto -> 1255
    //   953: ldc_w 1818985745
    //   956: goto -> 440
    //   959: goto -> 1078
    //   962: ldc_w -1610069821
    //   965: goto -> 547
    //   968: iadd
    //   969: goto -> 768
    //   972: ixor
    //   973: goto -> 527
    //   976: sipush #184
    //   979: goto -> 968
    //   982: ldc_w 1080038756
    //   985: goto -> 238
    //   988: ishl
    //   989: goto -> 453
    //   992: iconst_1
    //   993: ior
    //   994: goto -> 591
    //   997: dup
    //   998: imul
    //   999: goto -> 992
    //   1002: ldc_w 1772175743
    //   1005: goto -> 840
    //   1008: iand
    //   1009: goto -> 848
    //   1012: iadd
    //   1013: goto -> 521
    //   1016: ldc_w 1344603309
    //   1019: goto -> 997
    //   1022: iconst_1
    //   1023: goto -> 368
    //   1026: pop
    //   1027: goto -> 907
    //   1030: ldc_w 2051798239
    //   1033: goto -> 844
    //   1036: ldc_w 1266001570
    //   1039: goto -> 887
    //   1042: pop2
    //   1043: invokevirtual toString : ()Ljava/lang/String;
    //   1046: iconst_0
    //   1047: ldc w
    //   1049: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1052: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1055: astore #6
    //   1057: aload_3
    //   1058: iconst_3
    //   1059: aaload
    //   1060: checkcast java/lang/String
    //   1063: new java/lang/StringBuilder
    //   1066: dup
    //   1067: dup2_x1
    //   1068: pop2
    //   1069: invokespecial <init> : (Ljava/lang/String;)V
    //   1072: ldc_w -265443555
    //   1075: goto -> 346
    //   1078: aload_3
    //   1079: iconst_0
    //   1080: aaload
    //   1081: checkcast java/lang/Integer
    //   1084: invokevirtual intValue : ()I
    //   1087: istore #4
    //   1089: aload_3
    //   1090: iconst_1
    //   1091: aaload
    //   1092: checkcast java/lang/String
    //   1095: new java/lang/StringBuilder
    //   1098: dup
    //   1099: dup2_x1
    //   1100: pop2
    //   1101: invokespecial <init> : (Ljava/lang/String;)V
    //   1104: ldc_w -857663185
    //   1107: goto -> 234
    //   1110: dup
    //   1111: goto -> 878
    //   1114: bipush #29
    //   1116: iadd
    //   1117: goto -> 242
    //   1120: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1123: goto -> 749
    //   1126: iconst_0
    //   1127: goto -> 249
    //   1130: aload_2
    //   1131: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1134: goto -> 308
    //   1137: sipush #189
    //   1140: isub
    //   1141: goto -> 919
    //   1144: iadd
    //   1145: goto -> 725
    //   1148: ixor
    //   1149: goto -> 1279
    //   1152: iadd
    //   1153: goto -> 35
    //   1156: ldc_w 1190391628
    //   1159: goto -> 51
    //   1162: dup
    //   1163: dup2_x2
    //   1164: pop2
    //   1165: dup2_x2
    //   1166: dup2_x1
    //   1167: pop2
    //   1168: invokevirtual setCharAt : (IC)V
    //   1171: goto -> 897
    //   1174: i2c
    //   1175: goto -> 1162
    //   1178: pop2
    //   1179: invokevirtual toString : ()Ljava/lang/String;
    //   1182: astore #5
    //   1184: aload_3
    //   1185: iconst_2
    //   1186: aaload
    //   1187: checkcast java/lang/String
    //   1190: new java/lang/StringBuilder
    //   1193: dup
    //   1194: dup2_x1
    //   1195: pop2
    //   1196: invokespecial <init> : (Ljava/lang/String;)V
    //   1199: ldc_w 1602819720
    //   1202: goto -> 953
    //   1205: ldc_w 3194868
    //   1208: goto -> 1152
    //   1211: ldc_w 1514744553
    //   1214: goto -> 1301
    //   1217: dup
    //   1218: ldc_w 64512
    //   1221: iand
    //   1222: bipush #10
    //   1224: ishr
    //   1225: swap
    //   1226: bipush #6
    //   1228: ishl
    //   1229: ior
    //   1230: goto -> 505
    //   1233: iand
    //   1234: goto -> 942
    //   1237: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1240: goto -> 749
    //   1243: ishr
    //   1244: swap
    //   1245: iconst_4
    //   1246: goto -> 988
    //   1249: ldc_w 853786191
    //   1252: goto -> 815
    //   1255: dup2
    //   1256: if_icmpge -> 598
    //   1259: goto -> 465
    //   1262: ishl
    //   1263: ior
    //   1264: goto -> 730
    //   1267: i2c
    //   1268: goto -> 166
    //   1271: dup2
    //   1272: goto -> 217
    //   1275: ixor
    //   1276: goto -> 757
    //   1279: ldc_w 799098408
    //   1282: goto -> 972
    //   1285: ldc_w -1879735464
    //   1288: goto -> 638
    //   1291: ishl
    //   1292: goto -> 642
    //   1295: bipush #77
    //   1297: iadd
    //   1298: goto -> 797
    //   1301: iadd
    //   1302: goto -> 1350
    //   1305: ixor
    //   1306: goto -> 787
    //   1309: isub
    //   1310: goto -> 469
    //   1313: ldc_w 799098408
    //   1316: goto -> 1305
    //   1319: ishr
    //   1320: swap
    //   1321: bipush #6
    //   1323: goto -> 684
    //   1326: iand
    //   1327: goto -> 147
    //   1330: getstatic w.gqc : [Ljava/lang/invoke/MethodHandle;
    //   1333: iload #10
    //   1335: goto -> 864
    //   1338: sipush #220
    //   1341: goto -> 587
    //   1344: dup
    //   1345: ldc 32768
    //   1347: goto -> 55
    //   1350: ldc_w 646823762
    //   1353: goto -> 260
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\w.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */