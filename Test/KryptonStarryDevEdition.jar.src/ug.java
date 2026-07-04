import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum ug {
  apg, xsl, tdc, udj, fvq;
  
  public static ug[] iq;
  
  public static final MethodHandle[] sst;
  
  static {
    // Byte code:
    //   0: ldc -904018277
    //   2: ldc -1114328891
    //   4: iushr
    //   5: bipush #35
    //   7: ior
    //   8: ldc 1747325291
    //   10: iand
    //   11: anewarray java/lang/invoke/MethodHandle
    //   14: putstatic ug.sst : [Ljava/lang/invoke/MethodHandle;
    //   17: goto -> 63
    //   20: pop2
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   26: iconst_2
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   32: checkcast ug
    //   35: putstatic ug.tdc : Lug;
    //   38: ldc 1186453932
    //   40: ldc -1864506710
    //   42: dup_x1
    //   43: ixor
    //   44: ixor
    //   45: iconst_0
    //   46: ior
    //   47: ldc 956302401
    //   49: iand
    //   50: ldc '쀅耉ꀆ'
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   57: checkcast java/lang/StringBuilder
    //   60: goto -> 461
    //   63: goto -> 222
    //   66: swap
    //   67: ldc 266019809
    //   69: ldc -219681300
    //   71: ixor
    //   72: iconst_1
    //   73: ior
    //   74: ldc 42017145
    //   76: iand
    //   77: dup2
    //   78: if_icmpge -> 181
    //   81: pop
    //   82: dup2
    //   83: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   88: bipush #76
    //   90: iadd
    //   91: sipush #249
    //   94: isub
    //   95: dup
    //   96: ldc 64512
    //   98: iand
    //   99: bipush #10
    //   101: ishr
    //   102: swap
    //   103: bipush #6
    //   105: ishl
    //   106: ior
    //   107: bipush #72
    //   109: ixor
    //   110: sipush #182
    //   113: isub
    //   114: i2c
    //   115: dup
    //   116: dup2_x2
    //   117: pop2
    //   118: dup2_x2
    //   119: dup2_x1
    //   120: pop2
    //   121: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   126: pop
    //   127: ldc -1263932342
    //   129: ldc -1486334304
    //   131: ishr
    //   132: ldc -1263932341
    //   134: ixor
    //   135: iadd
    //   136: swap
    //   137: goto -> 66
    //   140: pop2
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   146: iconst_3
    //   147: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   152: checkcast ug
    //   155: putstatic ug.udj : Lug;
    //   158: ldc -420600777
    //   160: ldc -1581116256
    //   162: dup
    //   163: iand
    //   164: isub
    //   165: ldc 1160515479
    //   167: ixor
    //   168: ldc 'ﴅﺉﺍﺩ'
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   175: checkcast java/lang/StringBuilder
    //   178: goto -> 337
    //   181: pop2
    //   182: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   187: iconst_0
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   193: checkcast ug
    //   196: putstatic ug.apg : Lug;
    //   199: ldc -462982588
    //   201: ldc 143162562
    //   203: dup_x1
    //   204: imul
    //   205: iushr
    //   206: ldc 559228
    //   208: ixor
    //   209: ldc '晼♿ᙾ홾噾'
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   216: checkcast java/lang/StringBuilder
    //   219: goto -> 243
    //   222: ldc 1301181596
    //   224: ldc 2124872858
    //   226: ixor
    //   227: ldc 858294278
    //   229: ixor
    //   230: ldc '?粲낲䢲蒲墲粲꒲䲲'
    //   232: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   237: checkcast java/lang/StringBuilder
    //   240: goto -> 66
    //   243: swap
    //   244: ldc 1423461832
    //   246: dup
    //   247: ishr
    //   248: ldc 5560392
    //   250: ixor
    //   251: dup2
    //   252: if_icmpge -> 532
    //   255: pop
    //   256: dup2
    //   257: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   262: dup
    //   263: ldc 65528
    //   265: iand
    //   266: iconst_3
    //   267: ishr
    //   268: swap
    //   269: bipush #13
    //   271: ishl
    //   272: ior
    //   273: sipush #207
    //   276: isub
    //   277: dup
    //   278: ldc 65408
    //   280: iand
    //   281: bipush #7
    //   283: ishr
    //   284: swap
    //   285: bipush #9
    //   287: ishl
    //   288: ior
    //   289: dup
    //   290: ldc 65520
    //   292: iand
    //   293: iconst_4
    //   294: ishr
    //   295: swap
    //   296: bipush #12
    //   298: ishl
    //   299: ior
    //   300: dup
    //   301: ldc 49152
    //   303: iand
    //   304: bipush #14
    //   306: ishr
    //   307: swap
    //   308: iconst_2
    //   309: ishl
    //   310: ior
    //   311: i2c
    //   312: dup
    //   313: dup2_x2
    //   314: pop2
    //   315: dup2_x2
    //   316: dup2_x1
    //   317: pop2
    //   318: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   323: pop
    //   324: ldc -1020229460
    //   326: dup
    //   327: swap
    //   328: ior
    //   329: ldc -1020229459
    //   331: ixor
    //   332: iadd
    //   333: swap
    //   334: goto -> 243
    //   337: swap
    //   338: ldc 2075598439
    //   340: dup
    //   341: ixor
    //   342: iconst_4
    //   343: ior
    //   344: ldc 1883882095
    //   346: iand
    //   347: dup2
    //   348: if_icmpge -> 420
    //   351: pop
    //   352: dup2
    //   353: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   358: sipush #131
    //   361: ixor
    //   362: bipush #109
    //   364: ixor
    //   365: dup
    //   366: ldc 65532
    //   368: iand
    //   369: iconst_2
    //   370: ishr
    //   371: swap
    //   372: bipush #14
    //   374: ishl
    //   375: ior
    //   376: sipush #214
    //   379: iadd
    //   380: dup
    //   381: ldc 65535
    //   383: iand
    //   384: iconst_0
    //   385: ishr
    //   386: swap
    //   387: bipush #16
    //   389: ishl
    //   390: ior
    //   391: i2c
    //   392: dup
    //   393: dup2_x2
    //   394: pop2
    //   395: dup2_x2
    //   396: dup2_x1
    //   397: pop2
    //   398: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   403: pop
    //   404: ldc 1834040937
    //   406: ldc 327385194
    //   408: ldc -2121211386
    //   410: iadd
    //   411: isub
    //   412: ldc -667100168
    //   414: ixor
    //   415: iadd
    //   416: swap
    //   417: goto -> 337
    //   420: pop2
    //   421: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   426: iconst_4
    //   427: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   432: checkcast ug
    //   435: putstatic ug.fvq : Lug;
    //   438: <illegal opcode> JNT : ()[Lug;
    //   443: checkcast [Lug;
    //   446: putstatic ug.zxn : [Lug;
    //   449: <illegal opcode> JNT : ()[Lug;
    //   454: checkcast [Lug;
    //   457: putstatic ug.iq : [Lug;
    //   460: return
    //   461: swap
    //   462: ldc -1267572974
    //   464: ldc 898831579
    //   466: ishl
    //   467: iconst_4
    //   468: ior
    //   469: ldc 243671823
    //   471: iand
    //   472: dup2
    //   473: if_icmpge -> 140
    //   476: pop
    //   477: dup2
    //   478: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   483: bipush #54
    //   485: ixor
    //   486: bipush #55
    //   488: ixor
    //   489: dup
    //   490: ldc 57344
    //   492: iand
    //   493: bipush #13
    //   495: ishr
    //   496: swap
    //   497: iconst_3
    //   498: ishl
    //   499: ior
    //   500: bipush #22
    //   502: isub
    //   503: bipush #64
    //   505: ixor
    //   506: i2c
    //   507: dup
    //   508: dup2_x2
    //   509: pop2
    //   510: dup2_x2
    //   511: dup2_x1
    //   512: pop2
    //   513: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   518: pop
    //   519: ldc -538487642
    //   521: ldc -52884888
    //   523: ior
    //   524: ldc -41233
    //   526: ixor
    //   527: iadd
    //   528: swap
    //   529: goto -> 461
    //   532: pop2
    //   533: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   538: iconst_1
    //   539: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   544: checkcast ug
    //   547: putstatic ug.xsl : Lug;
    //   550: ldc 297134633
    //   552: ldc -37551750
    //   554: ishr
    //   555: iconst_0
    //   556: ior
    //   557: ldc_w -1986975831
    //   560: iand
    //   561: ldc_w '⃅⍕⎅⏅⋥'
    //   564: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   569: checkcast java/lang/StringBuilder
    //   572: goto -> 575
    //   575: swap
    //   576: ldc_w 1580621810
    //   579: ldc_w -1668855052
    //   582: iadd
    //   583: ldc_w -88233245
    //   586: ixor
    //   587: dup2
    //   588: if_icmpge -> 20
    //   591: pop
    //   592: dup2
    //   593: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   598: bipush #69
    //   600: isub
    //   601: dup
    //   602: ldc 65520
    //   604: iand
    //   605: iconst_4
    //   606: ishr
    //   607: swap
    //   608: bipush #12
    //   610: ishl
    //   611: ior
    //   612: sipush #177
    //   615: isub
    //   616: sipush #227
    //   619: isub
    //   620: bipush #49
    //   622: isub
    //   623: i2c
    //   624: dup
    //   625: dup2_x2
    //   626: pop2
    //   627: dup2_x2
    //   628: dup2_x1
    //   629: pop2
    //   630: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   635: pop
    //   636: ldc_w -2092959944
    //   639: ldc_w -954248352
    //   642: iand
    //   643: ldc_w -2095099103
    //   646: ixor
    //   647: iadd
    //   648: swap
    //   649: goto -> 575
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 945
    //   3: imul
    //   4: goto -> 651
    //   7: bipush #74
    //   9: goto -> 929
    //   12: iand
    //   13: iconst_5
    //   14: goto -> 1358
    //   17: iand
    //   18: goto -> 74
    //   21: bipush #99
    //   23: goto -> 366
    //   26: dup2
    //   27: goto -> 1232
    //   30: new java/lang/UnsupportedOperationException
    //   33: dup
    //   34: ldc_w 'Unsupported handle type!'
    //   37: invokespecial <init> : (Ljava/lang/String;)V
    //   40: athrow
    //   41: dup
    //   42: ldc 64512
    //   44: goto -> 765
    //   47: pop
    //   48: goto -> 566
    //   51: ishl
    //   52: ior
    //   53: goto -> 304
    //   56: ishr
    //   57: swap
    //   58: bipush #13
    //   60: goto -> 1242
    //   63: ishr
    //   64: swap
    //   65: iconst_5
    //   66: goto -> 351
    //   69: ldc 65532
    //   71: goto -> 449
    //   74: bipush #9
    //   76: goto -> 1044
    //   79: ldc_w 861834691
    //   82: goto -> 453
    //   85: dup
    //   86: goto -> 214
    //   89: dup
    //   90: ldc_w 63488
    //   93: goto -> 585
    //   96: ishl
    //   97: goto -> 290
    //   100: bipush #42
    //   102: isub
    //   103: goto -> 193
    //   106: dup2
    //   107: goto -> 443
    //   110: iadd
    //   111: goto -> 630
    //   114: ldc_w 1841025727
    //   117: goto -> 1296
    //   120: iand
    //   121: goto -> 1001
    //   124: sipush #244
    //   127: goto -> 321
    //   130: ldc_w -1393176671
    //   133: goto -> 1348
    //   136: isub
    //   137: goto -> 1099
    //   140: ishr
    //   141: swap
    //   142: bipush #10
    //   144: goto -> 789
    //   147: ixor
    //   148: goto -> 1036
    //   151: dup
    //   152: goto -> 1051
    //   155: ixor
    //   156: goto -> 274
    //   159: aload_0
    //   160: aload #7
    //   162: aload #6
    //   164: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   167: goto -> 552
    //   170: dup
    //   171: ifnonnull -> 552
    //   174: goto -> 925
    //   177: bipush #124
    //   179: goto -> 1344
    //   182: ishr
    //   183: swap
    //   184: bipush #13
    //   186: goto -> 777
    //   189: ior
    //   190: goto -> 124
    //   193: dup
    //   194: goto -> 69
    //   197: sipush #147
    //   200: goto -> 347
    //   203: isub
    //   204: goto -> 966
    //   207: ixor
    //   208: goto -> 692
    //   211: goto -> 432
    //   214: dup_x1
    //   215: iushr
    //   216: goto -> 3
    //   219: ldc_w 50725952
    //   222: goto -> 1067
    //   225: iadd
    //   226: goto -> 79
    //   229: ishr
    //   230: swap
    //   231: bipush #9
    //   233: goto -> 841
    //   236: dup
    //   237: goto -> 496
    //   240: pop2
    //   241: invokevirtual toString : ()Ljava/lang/String;
    //   244: astore #5
    //   246: aload_3
    //   247: iconst_2
    //   248: aaload
    //   249: checkcast java/lang/String
    //   252: new java/lang/StringBuilder
    //   255: dup
    //   256: dup2_x1
    //   257: pop2
    //   258: invokespecial <init> : (Ljava/lang/String;)V
    //   261: ldc_w -212221189
    //   264: goto -> 1268
    //   267: dup2
    //   268: invokevirtual charAt : (I)C
    //   271: goto -> 100
    //   274: ldc_w 871010179
    //   277: goto -> 402
    //   280: iadd
    //   281: goto -> 7
    //   284: if_icmpge -> 730
    //   287: goto -> 1115
    //   290: ior
    //   291: goto -> 480
    //   294: iadd
    //   295: goto -> 801
    //   298: ldc_w 318437448
    //   301: goto -> 325
    //   304: dup
    //   305: ldc 65408
    //   307: goto -> 422
    //   310: ishl
    //   311: goto -> 189
    //   314: ishr
    //   315: swap
    //   316: bipush #14
    //   318: goto -> 310
    //   321: iadd
    //   322: goto -> 1005
    //   325: iushr
    //   326: goto -> 1018
    //   329: ishl
    //   330: goto -> 377
    //   333: ior
    //   334: goto -> 948
    //   337: i2c
    //   338: goto -> 151
    //   341: ldc_w 1187076165
    //   344: goto -> 136
    //   347: isub
    //   348: goto -> 607
    //   351: ishl
    //   352: ior
    //   353: goto -> 846
    //   356: ldc_w 2017780311
    //   359: goto -> 1040
    //   362: ixor
    //   363: goto -> 219
    //   366: isub
    //   367: goto -> 177
    //   370: ldc_w 1531877259
    //   373: ior
    //   374: goto -> 669
    //   377: ldc_w 1541406721
    //   380: goto -> 1340
    //   383: ldc_w 1811084623
    //   386: goto -> 428
    //   389: ldc_w 296238568
    //   392: goto -> 362
    //   395: sipush #210
    //   398: ixor
    //   399: goto -> 1075
    //   402: iadd
    //   403: goto -> 490
    //   406: ldc_w 836729691
    //   409: goto -> 294
    //   412: ldc_w -1342177280
    //   415: goto -> 1081
    //   418: dup
    //   419: goto -> 601
    //   422: iand
    //   423: bipush #7
    //   425: goto -> 229
    //   428: isub
    //   429: goto -> 1105
    //   432: swap
    //   433: dup
    //   434: invokevirtual length : ()I
    //   437: swap
    //   438: dup_x2
    //   439: pop
    //   440: goto -> 106
    //   443: if_icmpge -> 240
    //   446: goto -> 1177
    //   449: iand
    //   450: goto -> 1310
    //   453: ixor
    //   454: goto -> 663
    //   457: ldc_w 1995255280
    //   460: goto -> 1278
    //   463: isub
    //   464: goto -> 1062
    //   467: ldc_w 65472
    //   470: goto -> 501
    //   473: ldc_w 1021601058
    //   476: iushr
    //   477: goto -> 486
    //   480: sipush #189
    //   483: goto -> 1071
    //   486: ishl
    //   487: goto -> 412
    //   490: ldc_w 1187076165
    //   493: goto -> 688
    //   496: ldc 65528
    //   498: goto -> 120
    //   501: iand
    //   502: goto -> 679
    //   505: dup
    //   506: dup2_x2
    //   507: pop2
    //   508: dup2_x2
    //   509: dup2_x1
    //   510: pop2
    //   511: invokevirtual setCharAt : (IC)V
    //   514: goto -> 47
    //   517: dup2
    //   518: invokevirtual charAt : (I)C
    //   521: goto -> 1324
    //   524: isub
    //   525: goto -> 657
    //   528: iadd
    //   529: goto -> 1335
    //   532: ixor
    //   533: goto -> 972
    //   536: ldc_w 876270992
    //   539: goto -> 977
    //   542: iadd
    //   543: goto -> 211
    //   546: ldc_w 876270992
    //   549: goto -> 155
    //   552: dup
    //   553: getstatic ug.sst : [Ljava/lang/invoke/MethodHandle;
    //   556: swap
    //   557: iload #10
    //   559: goto -> 546
    //   562: iadd
    //   563: goto -> 1123
    //   566: ldc_w 1861699397
    //   569: goto -> 298
    //   572: ldc_w 359412598
    //   575: goto -> 715
    //   578: ishr
    //   579: swap
    //   580: bipush #6
    //   582: goto -> 1172
    //   585: iand
    //   586: bipush #11
    //   588: goto -> 63
    //   591: ixor
    //   592: goto -> 835
    //   595: ldc_w 63443403
    //   598: goto -> 203
    //   601: ldc_w 65024
    //   604: goto -> 17
    //   607: bipush #96
    //   609: goto -> 528
    //   612: pop
    //   613: goto -> 517
    //   616: pop
    //   617: goto -> 829
    //   620: ldc_w 1811084623
    //   623: goto -> 524
    //   626: isub
    //   627: goto -> 674
    //   630: goto -> 719
    //   633: sipush #248
    //   636: goto -> 1314
    //   639: pop
    //   640: goto -> 457
    //   643: iadd
    //   644: goto -> 114
    //   647: iadd
    //   648: goto -> 418
    //   651: ldc_w 647300626
    //   654: goto -> 825
    //   657: ldc_w 1179309272
    //   660: goto -> 684
    //   663: ldc_w 1235905424
    //   666: goto -> 562
    //   669: iconst_1
    //   670: ior
    //   671: goto -> 1092
    //   674: bipush #39
    //   676: goto -> 463
    //   679: bipush #6
    //   681: goto -> 140
    //   684: ixor
    //   685: goto -> 1029
    //   688: isub
    //   689: goto -> 406
    //   692: bipush #100
    //   694: goto -> 1119
    //   697: dup2
    //   698: goto -> 284
    //   701: iand
    //   702: iconst_3
    //   703: goto -> 182
    //   706: iand
    //   707: iconst_4
    //   708: goto -> 1193
    //   711: isub
    //   712: goto -> 620
    //   715: isub
    //   716: goto -> 383
    //   719: swap
    //   720: dup
    //   721: invokevirtual length : ()I
    //   724: swap
    //   725: dup_x2
    //   726: pop
    //   727: goto -> 697
    //   730: pop2
    //   731: invokevirtual toString : ()Ljava/lang/String;
    //   734: ldc ug
    //   736: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   739: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   742: astore #6
    //   744: aload_3
    //   745: iconst_3
    //   746: aaload
    //   747: checkcast java/lang/String
    //   750: new java/lang/StringBuilder
    //   753: dup
    //   754: dup2_x1
    //   755: pop2
    //   756: invokespecial <init> : (Ljava/lang/String;)V
    //   759: ldc_w 1995788703
    //   762: goto -> 1352
    //   765: iand
    //   766: bipush #10
    //   768: goto -> 578
    //   771: ldc_w 1095552733
    //   774: goto -> 793
    //   777: ishl
    //   778: ior
    //   779: goto -> 1329
    //   782: ldc_w 65504
    //   785: iand
    //   786: goto -> 1009
    //   789: ishl
    //   790: goto -> 1111
    //   793: iadd
    //   794: goto -> 1226
    //   797: ixor
    //   798: goto -> 389
    //   801: ldc_w 1841025727
    //   804: goto -> 797
    //   807: iadd
    //   808: goto -> 341
    //   811: dup
    //   812: goto -> 782
    //   815: astore_0
    //   816: new java/lang/invoke/MutableCallSite
    //   819: dup
    //   820: aload_0
    //   821: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   824: areturn
    //   825: ixor
    //   826: goto -> 432
    //   829: ldc_w -89890322
    //   832: goto -> 370
    //   835: ldc_w 50725952
    //   838: goto -> 933
    //   841: ishl
    //   842: ior
    //   843: goto -> 395
    //   846: dup
    //   847: ldc 65528
    //   849: goto -> 701
    //   852: aload_0
    //   853: aload #7
    //   855: aload #5
    //   857: aload #6
    //   859: ldc ug
    //   861: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   864: goto -> 552
    //   867: aload_3
    //   868: iconst_0
    //   869: aaload
    //   870: checkcast java/lang/Integer
    //   873: invokevirtual intValue : ()I
    //   876: istore #4
    //   878: aload_3
    //   879: iconst_1
    //   880: aaload
    //   881: checkcast java/lang/String
    //   884: new java/lang/StringBuilder
    //   887: dup
    //   888: dup2_x1
    //   889: pop2
    //   890: invokespecial <init> : (Ljava/lang/String;)V
    //   893: ldc_w 556261038
    //   896: goto -> 85
    //   899: aload_0
    //   900: aload #7
    //   902: aload #5
    //   904: aload #6
    //   906: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   909: goto -> 552
    //   912: aload_0
    //   913: aload #7
    //   915: aload #5
    //   917: aload #6
    //   919: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   922: goto -> 552
    //   925: pop
    //   926: goto -> 867
    //   929: ixor
    //   930: goto -> 1024
    //   933: isub
    //   934: goto -> 1300
    //   937: swap
    //   938: bipush #11
    //   940: ishl
    //   941: ior
    //   942: goto -> 41
    //   945: goto -> 1206
    //   948: i2c
    //   949: goto -> 1181
    //   952: getstatic ug.sst : [Ljava/lang/invoke/MethodHandle;
    //   955: iload #10
    //   957: goto -> 536
    //   960: ldc_w 871010179
    //   963: goto -> 807
    //   966: ldc_w 232669855
    //   969: goto -> 1306
    //   972: swap
    //   973: aastore
    //   974: goto -> 1261
    //   977: ixor
    //   978: goto -> 960
    //   981: pop2
    //   982: invokevirtual toString : ()Ljava/lang/String;
    //   985: iconst_0
    //   986: ldc ug
    //   988: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   991: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   994: astore #7
    //   996: iload #4
    //   998: goto -> 771
    //   1001: iconst_3
    //   1002: goto -> 56
    //   1005: dup
    //   1006: goto -> 467
    //   1009: iconst_5
    //   1010: ishr
    //   1011: goto -> 937
    //   1014: isub
    //   1015: goto -> 1318
    //   1018: ldc_w 7272262
    //   1021: goto -> 147
    //   1024: bipush #65
    //   1026: goto -> 626
    //   1029: aaload
    //   1030: goto -> 170
    //   1033: goto -> 1372
    //   1036: iadd
    //   1037: goto -> 1033
    //   1040: isub
    //   1041: goto -> 1220
    //   1044: ishr
    //   1045: swap
    //   1046: bipush #7
    //   1048: goto -> 96
    //   1051: dup2_x2
    //   1052: pop2
    //   1053: dup2_x2
    //   1054: dup2_x1
    //   1055: pop2
    //   1056: invokevirtual setCharAt : (IC)V
    //   1059: goto -> 616
    //   1062: bipush #51
    //   1064: goto -> 647
    //   1067: isub
    //   1068: goto -> 572
    //   1071: isub
    //   1072: goto -> 1274
    //   1075: bipush #34
    //   1077: iadd
    //   1078: goto -> 89
    //   1081: ixor
    //   1082: goto -> 719
    //   1085: dup
    //   1086: ldc_w 65504
    //   1089: goto -> 12
    //   1092: ldc_w 68159489
    //   1095: iand
    //   1096: goto -> 110
    //   1099: ldc_w 836729691
    //   1102: goto -> 643
    //   1105: ldc_w 1179309272
    //   1108: goto -> 532
    //   1111: ior
    //   1112: goto -> 1290
    //   1115: pop
    //   1116: goto -> 1365
    //   1119: iadd
    //   1120: goto -> 21
    //   1123: lookupswitch default -> 30, 117376089 -> 899, 129727560 -> 159, 1628614906 -> 852, 2087694629 -> 912, 2129357685 -> 899
    //   1172: ishl
    //   1173: ior
    //   1174: goto -> 1200
    //   1177: pop
    //   1178: goto -> 267
    //   1181: dup
    //   1182: dup2_x2
    //   1183: pop2
    //   1184: dup2_x2
    //   1185: dup2_x1
    //   1186: pop2
    //   1187: invokevirtual setCharAt : (IC)V
    //   1190: goto -> 639
    //   1193: ishr
    //   1194: swap
    //   1195: bipush #12
    //   1197: goto -> 51
    //   1200: dup
    //   1201: ldc 65520
    //   1203: goto -> 706
    //   1206: aload_3
    //   1207: iconst_4
    //   1208: aaload
    //   1209: checkcast java/lang/Integer
    //   1212: invokevirtual intValue : ()I
    //   1215: istore #10
    //   1217: goto -> 952
    //   1220: ldc_w 1801920830
    //   1223: goto -> 1014
    //   1226: ldc_w 711259634
    //   1229: goto -> 1383
    //   1232: if_icmpge -> 981
    //   1235: goto -> 612
    //   1238: imul
    //   1239: goto -> 130
    //   1242: ishl
    //   1243: goto -> 333
    //   1246: ishl
    //   1247: ior
    //   1248: goto -> 337
    //   1251: ldc_w 296238568
    //   1254: goto -> 591
    //   1257: iadd
    //   1258: goto -> 356
    //   1261: aload_2
    //   1262: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1265: goto -> 815
    //   1268: ldc_w 690168946
    //   1271: goto -> 473
    //   1274: i2c
    //   1275: goto -> 505
    //   1278: ldc_w 630542641
    //   1281: goto -> 329
    //   1284: ldc_w 1861903201
    //   1287: goto -> 1257
    //   1290: sipush #201
    //   1293: goto -> 207
    //   1296: ixor
    //   1297: goto -> 1251
    //   1300: ldc_w 359412598
    //   1303: goto -> 711
    //   1306: isub
    //   1307: goto -> 1284
    //   1310: iconst_2
    //   1311: goto -> 314
    //   1314: isub
    //   1315: goto -> 236
    //   1318: ldc_w 743602673
    //   1321: goto -> 225
    //   1324: iconst_3
    //   1325: isub
    //   1326: goto -> 197
    //   1329: bipush #17
    //   1331: iadd
    //   1332: goto -> 1085
    //   1335: bipush #33
    //   1337: goto -> 280
    //   1340: ixor
    //   1341: goto -> 542
    //   1344: ixor
    //   1345: goto -> 633
    //   1348: ixor
    //   1349: goto -> 1372
    //   1352: ldc_w 1198380735
    //   1355: goto -> 1238
    //   1358: ishr
    //   1359: swap
    //   1360: bipush #11
    //   1362: goto -> 1246
    //   1365: dup2
    //   1366: invokevirtual charAt : (I)C
    //   1369: goto -> 811
    //   1372: swap
    //   1373: dup
    //   1374: invokevirtual length : ()I
    //   1377: swap
    //   1378: dup_x2
    //   1379: pop
    //   1380: goto -> 26
    //   1383: ixor
    //   1384: goto -> 595
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1167
    //   3: isub
    //   4: goto -> 638
    //   7: iconst_0
    //   8: goto -> 95
    //   11: goto -> 1135
    //   14: isub
    //   15: goto -> 691
    //   18: ldc_w 2073198097
    //   21: goto -> 811
    //   24: ishr
    //   25: swap
    //   26: bipush #16
    //   28: goto -> 550
    //   31: ishl
    //   32: ior
    //   33: goto -> 743
    //   36: ishr
    //   37: swap
    //   38: bipush #14
    //   40: goto -> 31
    //   43: isub
    //   44: goto -> 518
    //   47: sipush #130
    //   50: iadd
    //   51: goto -> 876
    //   54: iadd
    //   55: goto -> 749
    //   58: swap
    //   59: aastore
    //   60: goto -> 1028
    //   63: iadd
    //   64: goto -> 819
    //   67: dup2
    //   68: invokevirtual charAt : (I)C
    //   71: goto -> 47
    //   74: if_icmpge -> 461
    //   77: goto -> 735
    //   80: i2c
    //   81: goto -> 1020
    //   84: dup
    //   85: ldc_w 65024
    //   88: goto -> 411
    //   91: iand
    //   92: goto -> 539
    //   95: ixor
    //   96: goto -> 1061
    //   99: ior
    //   100: goto -> 985
    //   103: dup
    //   104: goto -> 326
    //   107: ixor
    //   108: goto -> 1076
    //   111: ior
    //   112: goto -> 272
    //   115: ixor
    //   116: goto -> 278
    //   119: bipush #27
    //   121: goto -> 697
    //   124: ldc_w 1449158788
    //   127: goto -> 63
    //   130: ishr
    //   131: swap
    //   132: bipush #11
    //   134: goto -> 933
    //   137: i2c
    //   138: goto -> 284
    //   141: ldc_w 131604769
    //   144: goto -> 1121
    //   147: dup
    //   148: goto -> 974
    //   151: ishl
    //   152: ior
    //   153: goto -> 567
    //   156: bipush #15
    //   158: goto -> 795
    //   161: sipush #161
    //   164: isub
    //   165: goto -> 312
    //   168: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   171: goto -> 614
    //   174: ldc_w -1006035532
    //   177: goto -> 755
    //   180: ldc_w 1845381422
    //   183: goto -> 453
    //   186: ishl
    //   187: goto -> 705
    //   190: ldc_w 521980907
    //   193: goto -> 890
    //   196: ixor
    //   197: goto -> 524
    //   200: ldc 65408
    //   202: goto -> 1186
    //   205: bipush #9
    //   207: goto -> 1238
    //   210: ixor
    //   211: goto -> 581
    //   214: pop
    //   215: goto -> 67
    //   218: pop2
    //   219: invokevirtual toString : ()Ljava/lang/String;
    //   222: astore #5
    //   224: aload_3
    //   225: iconst_2
    //   226: aaload
    //   227: checkcast java/lang/String
    //   230: new java/lang/StringBuilder
    //   233: dup
    //   234: dup2_x1
    //   235: pop2
    //   236: invokespecial <init> : (Ljava/lang/String;)V
    //   239: ldc_w -900652162
    //   242: goto -> 296
    //   245: ldc_w 570132681
    //   248: goto -> 944
    //   251: iadd
    //   252: goto -> 592
    //   255: isub
    //   256: goto -> 494
    //   259: ldc_w 83886177
    //   262: iand
    //   263: goto -> 1201
    //   266: ldc_w 765405813
    //   269: goto -> 577
    //   272: ldc_w 1109937185
    //   275: goto -> 815
    //   278: ldc_w 1214228443
    //   281: goto -> 425
    //   284: dup
    //   285: dup2_x2
    //   286: pop2
    //   287: dup2_x2
    //   288: dup2_x1
    //   289: pop2
    //   290: invokevirtual setCharAt : (IC)V
    //   293: goto -> 1335
    //   296: dup
    //   297: goto -> 841
    //   300: iadd
    //   301: goto -> 1055
    //   304: getstatic ug.sst : [Ljava/lang/invoke/MethodHandle;
    //   307: iload #10
    //   309: goto -> 954
    //   312: bipush #85
    //   314: isub
    //   315: goto -> 84
    //   318: dup2
    //   319: goto -> 74
    //   322: iushr
    //   323: goto -> 1001
    //   326: ixor
    //   327: goto -> 7
    //   330: isub
    //   331: goto -> 1115
    //   334: ldc_w 1652697718
    //   337: goto -> 846
    //   340: iand
    //   341: goto -> 1245
    //   344: dup
    //   345: goto -> 938
    //   348: ldc_w 505120497
    //   351: goto -> 330
    //   354: ior
    //   355: goto -> 119
    //   358: dup2
    //   359: goto -> 829
    //   362: ldc_w 769943035
    //   365: goto -> 722
    //   368: goto -> 1190
    //   371: isub
    //   372: goto -> 1170
    //   375: pop
    //   376: goto -> 1371
    //   379: goto -> 539
    //   382: ixor
    //   383: goto -> 1211
    //   386: dup2
    //   387: invokevirtual charAt : (I)C
    //   390: goto -> 1310
    //   393: iadd
    //   394: goto -> 58
    //   397: dup
    //   398: ifnonnull -> 614
    //   401: goto -> 1024
    //   404: ishr
    //   405: swap
    //   406: bipush #6
    //   408: goto -> 966
    //   411: iand
    //   412: bipush #9
    //   414: goto -> 780
    //   417: dup
    //   418: goto -> 587
    //   421: ishl
    //   422: goto -> 1327
    //   425: ixor
    //   426: goto -> 18
    //   429: sipush #201
    //   432: goto -> 563
    //   435: ixor
    //   436: goto -> 344
    //   439: bipush #45
    //   441: goto -> 435
    //   444: goto -> 1061
    //   447: sipush #197
    //   450: goto -> 251
    //   453: ixor
    //   454: goto -> 948
    //   457: iand
    //   458: goto -> 156
    //   461: pop2
    //   462: invokevirtual toString : ()Ljava/lang/String;
    //   465: ldc ug
    //   467: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   470: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   473: invokevirtual returnType : ()Ljava/lang/Class;
    //   476: astore #7
    //   478: aload_0
    //   479: aload #6
    //   481: aload #5
    //   483: aload #7
    //   485: iload #4
    //   487: goto -> 856
    //   490: iand
    //   491: goto -> 205
    //   494: dup
    //   495: goto -> 200
    //   498: iadd
    //   499: goto -> 825
    //   502: iand
    //   503: goto -> 1234
    //   506: iadd
    //   507: goto -> 960
    //   510: ishl
    //   511: goto -> 555
    //   514: dup2
    //   515: goto -> 533
    //   518: ldc_w 711075964
    //   521: goto -> 115
    //   524: iconst_0
    //   525: goto -> 99
    //   528: bipush #10
    //   530: goto -> 404
    //   533: if_icmpge -> 655
    //   536: goto -> 923
    //   539: swap
    //   540: dup
    //   541: invokevirtual length : ()I
    //   544: swap
    //   545: dup_x2
    //   546: pop
    //   547: goto -> 514
    //   550: ishl
    //   551: ior
    //   552: goto -> 602
    //   555: ior
    //   556: goto -> 429
    //   559: ixor
    //   560: goto -> 632
    //   563: iadd
    //   564: goto -> 850
    //   567: dup
    //   568: ldc 65532
    //   570: goto -> 1355
    //   573: iand
    //   574: goto -> 528
    //   577: ixor
    //   578: goto -> 334
    //   581: ldc_w 521980907
    //   584: goto -> 506
    //   587: ldc 64512
    //   589: goto -> 573
    //   592: dup
    //   593: goto -> 1343
    //   596: ldc_w 32768
    //   599: goto -> 457
    //   602: i2c
    //   603: goto -> 761
    //   606: ior
    //   607: goto -> 439
    //   610: pop
    //   611: goto -> 1098
    //   614: iload #11
    //   616: ifeq -> 1382
    //   619: goto -> 711
    //   622: isub
    //   623: goto -> 447
    //   626: swap
    //   627: iconst_5
    //   628: ishl
    //   629: goto -> 606
    //   632: ldc_w 1214228443
    //   635: goto -> 1317
    //   638: ldc_w 613902042
    //   641: goto -> 498
    //   644: dup2_x2
    //   645: pop2
    //   646: dup2_x2
    //   647: dup2_x1
    //   648: pop2
    //   649: invokevirtual setCharAt : (IC)V
    //   652: goto -> 610
    //   655: pop2
    //   656: invokevirtual toString : ()Ljava/lang/String;
    //   659: iconst_0
    //   660: ldc ug
    //   662: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   665: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   668: astore #6
    //   670: aload_3
    //   671: iconst_3
    //   672: aaload
    //   673: checkcast java/lang/String
    //   676: new java/lang/StringBuilder
    //   679: dup
    //   680: dup2_x1
    //   681: pop2
    //   682: invokespecial <init> : (Ljava/lang/String;)V
    //   685: ldc_w 195754131
    //   688: goto -> 701
    //   691: ldc_w 613902042
    //   694: goto -> 393
    //   697: iadd
    //   698: goto -> 1005
    //   701: dup
    //   702: goto -> 186
    //   705: ldc_w -996671488
    //   708: goto -> 1339
    //   711: goto -> 1028
    //   714: isub
    //   715: goto -> 180
    //   718: iadd
    //   719: goto -> 368
    //   722: ixor
    //   723: goto -> 894
    //   726: iconst_1
    //   727: goto -> 787
    //   730: iconst_0
    //   731: ior
    //   732: goto -> 259
    //   735: pop
    //   736: goto -> 386
    //   739: iadd
    //   740: goto -> 348
    //   743: bipush #6
    //   745: iadd
    //   746: goto -> 927
    //   749: ldc_w 1993735558
    //   752: goto -> 739
    //   755: ldc_w 1075236068
    //   758: goto -> 322
    //   761: dup
    //   762: dup2_x2
    //   763: pop2
    //   764: dup2_x2
    //   765: dup2_x1
    //   766: pop2
    //   767: invokevirtual setCharAt : (IC)V
    //   770: goto -> 375
    //   773: ishr
    //   774: swap
    //   775: bipush #9
    //   777: goto -> 872
    //   780: ishr
    //   781: swap
    //   782: bipush #7
    //   784: goto -> 151
    //   787: ior
    //   788: goto -> 835
    //   791: isub
    //   792: goto -> 1349
    //   795: ishr
    //   796: swap
    //   797: iconst_1
    //   798: goto -> 421
    //   801: iadd
    //   802: goto -> 917
    //   805: bipush #26
    //   807: iadd
    //   808: goto -> 161
    //   811: ixor
    //   812: goto -> 124
    //   815: iand
    //   816: goto -> 718
    //   819: ldc_w 1105041915
    //   822: goto -> 14
    //   825: aaload
    //   826: goto -> 397
    //   829: if_icmpge -> 218
    //   832: goto -> 214
    //   835: ldc_w 33819677
    //   838: goto -> 340
    //   841: dup_x1
    //   842: iadd
    //   843: goto -> 196
    //   846: ixor
    //   847: goto -> 362
    //   850: sipush #150
    //   853: goto -> 981
    //   856: ldc_w 942006588
    //   859: goto -> 714
    //   862: iadd
    //   863: goto -> 726
    //   866: nop
    //   867: nop
    //   868: nop
    //   869: nop
    //   870: nop
    //   871: athrow
    //   872: ishl
    //   873: goto -> 1360
    //   876: dup
    //   877: ldc_w 65504
    //   880: goto -> 1181
    //   883: dup2
    //   884: invokevirtual charAt : (I)C
    //   887: goto -> 147
    //   890: iadd
    //   891: goto -> 1228
    //   894: ldc_w 1152922110
    //   897: goto -> 54
    //   900: iconst_0
    //   901: istore #11
    //   903: aload_3
    //   904: iconst_4
    //   905: aaload
    //   906: checkcast java/lang/Integer
    //   909: invokevirtual intValue : ()I
    //   912: istore #10
    //   914: goto -> 304
    //   917: ldc_w 570132681
    //   920: goto -> 210
    //   923: pop
    //   924: goto -> 883
    //   927: bipush #41
    //   929: isub
    //   930: goto -> 1253
    //   933: ishl
    //   934: ior
    //   935: goto -> 805
    //   938: ldc_w 65534
    //   941: goto -> 502
    //   944: ixor
    //   945: goto -> 190
    //   948: ldc_w 2059671
    //   951: goto -> 1081
    //   954: ldc_w 131604769
    //   957: goto -> 801
    //   960: ldc_w 921902464
    //   963: goto -> 791
    //   966: ishl
    //   967: goto -> 970
    //   970: ior
    //   971: goto -> 1300
    //   974: ldc_w 63488
    //   977: iand
    //   978: goto -> 1304
    //   981: isub
    //   982: goto -> 80
    //   985: ldc_w 823848
    //   988: goto -> 91
    //   991: astore_0
    //   992: new java/lang/invoke/MutableCallSite
    //   995: dup
    //   996: aload_0
    //   997: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1000: areturn
    //   1001: iconst_1
    //   1002: goto -> 111
    //   1005: bipush #19
    //   1007: goto -> 382
    //   1010: sipush #249
    //   1013: goto -> 371
    //   1016: ixor
    //   1017: goto -> 1377
    //   1020: dup
    //   1021: goto -> 644
    //   1024: pop
    //   1025: goto -> 11
    //   1028: aload_2
    //   1029: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1032: goto -> 991
    //   1035: isub
    //   1036: goto -> 417
    //   1039: bipush #42
    //   1041: goto -> 255
    //   1044: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1047: goto -> 614
    //   1050: bipush #7
    //   1052: goto -> 773
    //   1055: ldc_w 1105041915
    //   1058: goto -> 3
    //   1061: swap
    //   1062: dup
    //   1063: invokevirtual length : ()I
    //   1066: swap
    //   1067: dup_x2
    //   1068: pop
    //   1069: goto -> 358
    //   1072: ixor
    //   1073: goto -> 1321
    //   1076: bipush #49
    //   1078: goto -> 1035
    //   1081: ixor
    //   1082: goto -> 266
    //   1085: ldc_w -364519151
    //   1088: ior
    //   1089: goto -> 730
    //   1092: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1095: goto -> 614
    //   1098: ldc_w 653989552
    //   1101: goto -> 1109
    //   1104: iand
    //   1105: iconst_0
    //   1106: goto -> 24
    //   1109: ldc_w -1358897872
    //   1112: goto -> 862
    //   1115: ldc_w 1556863101
    //   1118: goto -> 1125
    //   1121: iadd
    //   1122: goto -> 245
    //   1125: ixor
    //   1126: goto -> 1259
    //   1129: sipush #191
    //   1132: goto -> 1016
    //   1135: aload_3
    //   1136: iconst_0
    //   1137: aaload
    //   1138: checkcast java/lang/Integer
    //   1141: invokevirtual intValue : ()I
    //   1144: istore #4
    //   1146: aload_3
    //   1147: iconst_1
    //   1148: aaload
    //   1149: checkcast java/lang/String
    //   1152: new java/lang/StringBuilder
    //   1155: dup
    //   1156: dup2_x1
    //   1157: pop2
    //   1158: invokespecial <init> : (Ljava/lang/String;)V
    //   1161: ldc_w -234967648
    //   1164: goto -> 103
    //   1167: goto -> 900
    //   1170: bipush #70
    //   1172: goto -> 107
    //   1175: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1178: goto -> 614
    //   1181: iand
    //   1182: iconst_5
    //   1183: goto -> 130
    //   1186: iand
    //   1187: goto -> 1050
    //   1190: swap
    //   1191: dup
    //   1192: invokevirtual length : ()I
    //   1195: swap
    //   1196: dup_x2
    //   1197: pop
    //   1198: goto -> 318
    //   1201: iadd
    //   1202: goto -> 444
    //   1205: ldc_w 2073198097
    //   1208: goto -> 1072
    //   1211: sipush #194
    //   1214: goto -> 622
    //   1217: new java/lang/UnsupportedOperationException
    //   1220: dup
    //   1221: ldc_w 'Unsupported handle type!'
    //   1224: invokespecial <init> : (Ljava/lang/String;)V
    //   1227: athrow
    //   1228: ldc_w 921902464
    //   1231: goto -> 43
    //   1234: iconst_1
    //   1235: goto -> 1364
    //   1238: ishr
    //   1239: swap
    //   1240: bipush #7
    //   1242: goto -> 510
    //   1245: iadd
    //   1246: goto -> 379
    //   1249: iadd
    //   1250: goto -> 1039
    //   1253: dup
    //   1254: ldc 65535
    //   1256: goto -> 1104
    //   1259: lookupswitch default -> 1217, 45811286 -> 1092, 73112149 -> 168, 220441880 -> 1175, 2104135207 -> 1044
    //   1300: dup
    //   1301: goto -> 596
    //   1304: bipush #11
    //   1306: ishr
    //   1307: goto -> 626
    //   1310: sipush #128
    //   1313: ixor
    //   1314: goto -> 1010
    //   1317: ixor
    //   1318: goto -> 1205
    //   1321: ldc_w 1449158788
    //   1324: goto -> 300
    //   1327: ior
    //   1328: goto -> 1129
    //   1331: ishl
    //   1332: goto -> 354
    //   1335: pop
    //   1336: goto -> 174
    //   1339: ixor
    //   1340: goto -> 1190
    //   1343: ldc_w 65024
    //   1346: goto -> 490
    //   1349: ldc_w 711075964
    //   1352: goto -> 559
    //   1355: iand
    //   1356: iconst_2
    //   1357: goto -> 36
    //   1360: ior
    //   1361: goto -> 137
    //   1364: ishr
    //   1365: swap
    //   1366: bipush #15
    //   1368: goto -> 1331
    //   1371: ldc_w -1695310322
    //   1374: goto -> 1085
    //   1377: bipush #17
    //   1379: goto -> 1249
    //   1382: dup
    //   1383: getstatic ug.sst : [Ljava/lang/invoke/MethodHandle;
    //   1386: swap
    //   1387: iload #10
    //   1389: goto -> 141
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar\\ug.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */