import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum nnv {
  vd, dv, ea, jwt;
  
  public static final MethodHandle[] mxi;
  
  static {
    // Byte code:
    //   0: ldc nnv
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc -329491988
    //   7: ldc 1529225346
    //   9: imul
    //   10: ldc -819254845
    //   12: ixor
    //   13: anewarray java/lang/invoke/MethodHandle
    //   16: putstatic nnv.mxi : [Ljava/lang/invoke/MethodHandle;
    //   19: goto -> 64
    //   22: pop2
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   28: iconst_2
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   34: checkcast nnv
    //   37: putstatic nnv.ea : Lnnv;
    //   40: ldc -348246762
    //   42: ldc -1568299058
    //   44: ior
    //   45: iconst_0
    //   46: ior
    //   47: sipush #4128
    //   50: iand
    //   51: ldc 'ꀖ耗ꀘ’耖‘耗耖'
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   58: checkcast java/lang/StringBuilder
    //   61: goto -> 438
    //   64: goto -> 416
    //   67: pop2
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   73: iconst_3
    //   74: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   79: checkcast nnv
    //   82: putstatic nnv.jwt : Lnnv;
    //   85: <illegal opcode> JNT : ()[Lnnv;
    //   90: checkcast [Lnnv;
    //   93: putstatic nnv.xx : [Lnnv;
    //   96: return
    //   97: pop2
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   103: iconst_0
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   109: checkcast nnv
    //   112: putstatic nnv.vd : Lnnv;
    //   115: ldc 2146185564
    //   117: ldc 2106958486
    //   119: ixor
    //   120: iconst_0
    //   121: ior
    //   122: ldc 562061345
    //   124: iand
    //   125: ldc 'ﯪ?'
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   132: checkcast java/lang/StringBuilder
    //   135: goto -> 138
    //   138: swap
    //   139: ldc -824874144
    //   141: ldc -2063180118
    //   143: iadd
    //   144: iconst_4
    //   145: ior
    //   146: ldc 203690406
    //   148: iand
    //   149: dup2
    //   150: if_icmpge -> 374
    //   153: pop
    //   154: dup2
    //   155: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   160: dup
    //   161: iconst_0
    //   162: iand
    //   163: bipush #16
    //   165: ishr
    //   166: swap
    //   167: iconst_0
    //   168: ishl
    //   169: ior
    //   170: bipush #24
    //   172: iadd
    //   173: dup
    //   174: ldc 65024
    //   176: iand
    //   177: bipush #9
    //   179: ishr
    //   180: swap
    //   181: bipush #7
    //   183: ishl
    //   184: ior
    //   185: sipush #209
    //   188: isub
    //   189: bipush #53
    //   191: isub
    //   192: i2c
    //   193: dup
    //   194: dup2_x2
    //   195: pop2
    //   196: dup2_x2
    //   197: dup2_x1
    //   198: pop2
    //   199: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   204: pop
    //   205: ldc -2092336212
    //   207: dup
    //   208: ior
    //   209: iconst_1
    //   210: ior
    //   211: ldc 473302017
    //   213: iand
    //   214: iadd
    //   215: swap
    //   216: goto -> 138
    //   219: swap
    //   220: ldc -1827487166
    //   222: ldc 1549961361
    //   224: iadd
    //   225: ldc -277525797
    //   227: ixor
    //   228: dup2
    //   229: if_icmpge -> 22
    //   232: pop
    //   233: dup2
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   239: bipush #7
    //   241: isub
    //   242: bipush #126
    //   244: ixor
    //   245: sipush #254
    //   248: isub
    //   249: sipush #203
    //   252: isub
    //   253: dup
    //   254: iconst_0
    //   255: iand
    //   256: bipush #16
    //   258: ishr
    //   259: swap
    //   260: iconst_0
    //   261: ishl
    //   262: ior
    //   263: i2c
    //   264: dup
    //   265: dup2_x2
    //   266: pop2
    //   267: dup2_x2
    //   268: dup2_x1
    //   269: pop2
    //   270: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   275: pop
    //   276: ldc 606042190
    //   278: ldc 586400782
    //   280: ldc -1501711734
    //   282: isub
    //   283: iadd
    //   284: iconst_1
    //   285: ior
    //   286: ldc 1598697989
    //   288: iand
    //   289: iadd
    //   290: swap
    //   291: goto -> 219
    //   294: swap
    //   295: ldc -92104963
    //   297: ldc -482280318
    //   299: ishl
    //   300: bipush #8
    //   302: ior
    //   303: ldc 298886152
    //   305: iand
    //   306: dup2
    //   307: if_icmpge -> 97
    //   310: pop
    //   311: dup2
    //   312: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   317: dup
    //   318: ldc 49152
    //   320: iand
    //   321: bipush #14
    //   323: ishr
    //   324: swap
    //   325: iconst_2
    //   326: ishl
    //   327: ior
    //   328: sipush #146
    //   331: iadd
    //   332: sipush #243
    //   335: ixor
    //   336: sipush #187
    //   339: iadd
    //   340: sipush #184
    //   343: ixor
    //   344: i2c
    //   345: dup
    //   346: dup2_x2
    //   347: pop2
    //   348: dup2_x2
    //   349: dup2_x1
    //   350: pop2
    //   351: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   356: pop
    //   357: ldc -1827614760
    //   359: ldc -1705279250
    //   361: dup_x1
    //   362: iadd
    //   363: ishl
    //   364: iconst_1
    //   365: ior
    //   366: ldc 1610743843
    //   368: iand
    //   369: iadd
    //   370: swap
    //   371: goto -> 294
    //   374: pop2
    //   375: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   380: iconst_1
    //   381: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   386: checkcast nnv
    //   389: putstatic nnv.dv : Lnnv;
    //   392: ldc -1636599871
    //   394: ldc 1956082276
    //   396: ior
    //   397: iconst_0
    //   398: ior
    //   399: sipush #2048
    //   402: iand
    //   403: ldc 'ɗɇɌɍɎɗɏə'
    //   405: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   410: checkcast java/lang/StringBuilder
    //   413: goto -> 219
    //   416: ldc -1754880807
    //   418: dup
    //   419: dup
    //   420: imul
    //   421: ishl
    //   422: ldc 1236402176
    //   424: ixor
    //   425: ldc '䀗耕쀓䀔쀕'
    //   427: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   432: checkcast java/lang/StringBuilder
    //   435: goto -> 294
    //   438: swap
    //   439: ldc -1233119106
    //   441: ldc 2049046139
    //   443: ldc -1634134426
    //   445: ixor
    //   446: isub
    //   447: bipush #11
    //   449: ior
    //   450: ldc 604521627
    //   452: iand
    //   453: dup2
    //   454: if_icmpge -> 67
    //   457: pop
    //   458: dup2
    //   459: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   464: dup
    //   465: iconst_0
    //   466: iand
    //   467: bipush #16
    //   469: ishr
    //   470: swap
    //   471: iconst_0
    //   472: ishl
    //   473: ior
    //   474: dup
    //   475: ldc 57344
    //   477: iand
    //   478: bipush #13
    //   480: ishr
    //   481: swap
    //   482: iconst_3
    //   483: ishl
    //   484: ior
    //   485: bipush #43
    //   487: isub
    //   488: bipush #96
    //   490: ixor
    //   491: sipush #136
    //   494: isub
    //   495: i2c
    //   496: dup
    //   497: dup2_x2
    //   498: pop2
    //   499: dup2_x2
    //   500: dup2_x1
    //   501: pop2
    //   502: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   507: pop
    //   508: ldc 190531914
    //   510: dup
    //   511: dup2
    //   512: ixor
    //   513: iushr
    //   514: iushr
    //   515: ldc 186067
    //   517: ixor
    //   518: iadd
    //   519: swap
    //   520: goto -> 438
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 398
    //   3: ldc 537005537
    //   5: goto -> 852
    //   8: aload_0
    //   9: aload #7
    //   11: aload #5
    //   13: aload #6
    //   15: ldc nnv
    //   17: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   20: goto -> 592
    //   23: iand
    //   24: goto -> 271
    //   27: if_icmpge -> 181
    //   30: goto -> 346
    //   33: bipush #102
    //   35: goto -> 1105
    //   38: ldc 1149135231
    //   40: goto -> 1176
    //   43: bipush #95
    //   45: goto -> 978
    //   48: ldc 1574943157
    //   50: goto -> 928
    //   53: ldc 1684255289
    //   55: goto -> 514
    //   58: iand
    //   59: goto -> 813
    //   62: isub
    //   63: goto -> 1165
    //   66: dup2
    //   67: invokevirtual charAt : (I)C
    //   70: goto -> 845
    //   73: iadd
    //   74: goto -> 956
    //   77: isub
    //   78: goto -> 275
    //   81: ishl
    //   82: ior
    //   83: goto -> 413
    //   86: aload_2
    //   87: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   90: goto -> 1240
    //   93: isub
    //   94: goto -> 1022
    //   97: ixor
    //   98: goto -> 703
    //   101: isub
    //   102: goto -> 982
    //   105: isub
    //   106: goto -> 905
    //   109: dup
    //   110: ldc 65532
    //   112: goto -> 861
    //   115: ishl
    //   116: ior
    //   117: goto -> 1208
    //   120: sipush #195
    //   123: iadd
    //   124: goto -> 651
    //   127: ishl
    //   128: goto -> 1318
    //   131: ldc 65520
    //   133: goto -> 23
    //   136: ishr
    //   137: swap
    //   138: iconst_1
    //   139: goto -> 602
    //   142: iand
    //   143: bipush #12
    //   145: goto -> 518
    //   148: ishr
    //   149: swap
    //   150: bipush #15
    //   152: goto -> 409
    //   155: ldc 1700855818
    //   157: goto -> 93
    //   160: bipush #11
    //   162: ishr
    //   163: goto -> 1304
    //   166: pop
    //   167: goto -> 988
    //   170: iconst_0
    //   171: goto -> 1322
    //   174: ishr
    //   175: swap
    //   176: bipush #15
    //   178: goto -> 127
    //   181: pop2
    //   182: invokevirtual toString : ()Ljava/lang/String;
    //   185: ldc nnv
    //   187: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   190: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   193: astore #6
    //   195: aload_3
    //   196: iconst_3
    //   197: aaload
    //   198: checkcast java/lang/String
    //   201: new java/lang/StringBuilder
    //   204: dup
    //   205: dup2_x1
    //   206: pop2
    //   207: invokespecial <init> : (Ljava/lang/String;)V
    //   210: ldc_w -632525043
    //   213: goto -> 960
    //   216: ixor
    //   217: goto -> 469
    //   220: bipush #112
    //   222: goto -> 366
    //   225: ldc_w 35417990
    //   228: goto -> 870
    //   231: iadd
    //   232: goto -> 304
    //   235: ldc_w 32768
    //   238: goto -> 58
    //   241: ldc_w 1426947217
    //   244: goto -> 809
    //   247: pop2
    //   248: invokevirtual toString : ()Ljava/lang/String;
    //   251: iconst_0
    //   252: ldc nnv
    //   254: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   257: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   260: astore #7
    //   262: iload #4
    //   264: goto -> 225
    //   267: ior
    //   268: goto -> 220
    //   271: iconst_4
    //   272: goto -> 370
    //   275: ldc 1574943157
    //   277: goto -> 1046
    //   280: iadd
    //   281: goto -> 241
    //   284: dup
    //   285: goto -> 131
    //   288: dup
    //   289: goto -> 755
    //   292: ldc_w -133803648
    //   295: goto -> 678
    //   298: ldc_w 698214052
    //   301: goto -> 1354
    //   304: goto -> 945
    //   307: dup
    //   308: goto -> 1094
    //   311: swap
    //   312: dup
    //   313: invokevirtual length : ()I
    //   316: swap
    //   317: dup_x2
    //   318: pop
    //   319: goto -> 1145
    //   322: dup2
    //   323: invokevirtual charAt : (I)C
    //   326: goto -> 1188
    //   329: ldc_w 37476643
    //   332: goto -> 77
    //   335: swap
    //   336: dup
    //   337: invokevirtual length : ()I
    //   340: swap
    //   341: dup_x2
    //   342: pop
    //   343: goto -> 1101
    //   346: pop
    //   347: goto -> 1227
    //   350: pop
    //   351: goto -> 1027
    //   354: iand
    //   355: bipush #16
    //   357: goto -> 528
    //   360: ldc_w 1841287719
    //   363: goto -> 280
    //   366: isub
    //   367: goto -> 1335
    //   370: ishr
    //   371: swap
    //   372: bipush #12
    //   374: goto -> 841
    //   377: dup
    //   378: goto -> 1358
    //   381: ldc_w 10145793
    //   384: goto -> 730
    //   387: iadd
    //   388: goto -> 170
    //   391: ishr
    //   392: swap
    //   393: bipush #6
    //   395: goto -> 115
    //   398: goto -> 998
    //   401: isub
    //   402: goto -> 430
    //   405: i2c
    //   406: goto -> 377
    //   409: ishl
    //   410: goto -> 1213
    //   413: sipush #198
    //   416: isub
    //   417: goto -> 740
    //   420: iconst_1
    //   421: goto -> 174
    //   424: ldc_w 1575183724
    //   427: goto -> 722
    //   430: ldc_w 789995465
    //   433: goto -> 436
    //   436: iadd
    //   437: goto -> 1234
    //   440: ldc_w 1442865996
    //   443: goto -> 387
    //   446: ldc_w 728265714
    //   449: goto -> 288
    //   452: ixor
    //   453: goto -> 1060
    //   456: ishr
    //   457: swap
    //   458: bipush #11
    //   460: goto -> 577
    //   463: ldc_w 512054870
    //   466: goto -> 805
    //   469: sipush #137
    //   472: goto -> 73
    //   475: ixor
    //   476: goto -> 799
    //   479: iconst_1
    //   480: ior
    //   481: goto -> 932
    //   484: dup
    //   485: ifnonnull -> 592
    //   488: goto -> 1071
    //   491: isub
    //   492: goto -> 639
    //   495: aload_0
    //   496: aload #7
    //   498: aload #6
    //   500: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   503: goto -> 592
    //   506: ixor
    //   507: goto -> 1170
    //   510: ixor
    //   511: goto -> 759
    //   514: ixor
    //   515: goto -> 911
    //   518: ishr
    //   519: swap
    //   520: iconst_4
    //   521: goto -> 1330
    //   524: ixor
    //   525: goto -> 818
    //   528: ishr
    //   529: swap
    //   530: iconst_0
    //   531: goto -> 81
    //   534: aload_3
    //   535: iconst_0
    //   536: aaload
    //   537: checkcast java/lang/Integer
    //   540: invokevirtual intValue : ()I
    //   543: istore #4
    //   545: aload_3
    //   546: iconst_1
    //   547: aaload
    //   548: checkcast java/lang/String
    //   551: new java/lang/StringBuilder
    //   554: dup
    //   555: dup2_x1
    //   556: pop2
    //   557: invokespecial <init> : (Ljava/lang/String;)V
    //   560: ldc_w -1414452442
    //   563: goto -> 440
    //   566: new java/lang/UnsupportedOperationException
    //   569: dup
    //   570: ldc_w 'Unsupported handle type!'
    //   573: invokespecial <init> : (Ljava/lang/String;)V
    //   576: athrow
    //   577: ishl
    //   578: ior
    //   579: goto -> 405
    //   582: ldc_w 1307440988
    //   585: goto -> 726
    //   588: iadd
    //   589: goto -> 919
    //   592: dup
    //   593: getstatic nnv.mxi : [Ljava/lang/invoke/MethodHandle;
    //   596: swap
    //   597: iload #10
    //   599: goto -> 329
    //   602: ishl
    //   603: goto -> 747
    //   606: if_icmpge -> 247
    //   609: goto -> 915
    //   612: pop2
    //   613: invokevirtual toString : ()Ljava/lang/String;
    //   616: astore #5
    //   618: aload_3
    //   619: iconst_2
    //   620: aaload
    //   621: checkcast java/lang/String
    //   624: new java/lang/StringBuilder
    //   627: dup
    //   628: dup2_x1
    //   629: pop2
    //   630: invokespecial <init> : (Ljava/lang/String;)V
    //   633: ldc_w 17276071
    //   636: goto -> 53
    //   639: dup
    //   640: goto -> 1348
    //   643: ixor
    //   644: goto -> 588
    //   647: ixor
    //   648: goto -> 231
    //   651: dup
    //   652: ldc_w 64512
    //   655: goto -> 831
    //   658: sipush #182
    //   661: goto -> 97
    //   664: if_icmpge -> 612
    //   667: goto -> 1012
    //   670: ixor
    //   671: goto -> 311
    //   674: ixor
    //   675: goto -> 38
    //   678: iand
    //   679: goto -> 945
    //   682: ixor
    //   683: goto -> 1065
    //   686: isub
    //   687: goto -> 48
    //   690: goto -> 335
    //   693: sipush #202
    //   696: goto -> 1326
    //   699: dup
    //   700: goto -> 878
    //   703: bipush #76
    //   705: goto -> 510
    //   708: ixor
    //   709: goto -> 939
    //   712: iconst_1
    //   713: goto -> 148
    //   716: sipush #173
    //   719: goto -> 901
    //   722: isub
    //   723: goto -> 155
    //   726: iadd
    //   727: goto -> 3
    //   730: iand
    //   731: goto -> 335
    //   734: ldc_w -1255976763
    //   737: goto -> 643
    //   740: dup
    //   741: ldc_w 61440
    //   744: goto -> 142
    //   747: ior
    //   748: goto -> 716
    //   751: dup2
    //   752: goto -> 664
    //   755: imul
    //   756: goto -> 734
    //   759: sipush #248
    //   762: goto -> 491
    //   765: ldc_w 933073911
    //   768: goto -> 708
    //   771: iadd
    //   772: goto -> 33
    //   775: aload_0
    //   776: aload #7
    //   778: aload #5
    //   780: aload #6
    //   782: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   785: goto -> 592
    //   788: ixor
    //   789: goto -> 1254
    //   792: ishr
    //   793: swap
    //   794: bipush #14
    //   796: goto -> 856
    //   799: ldc_w 774147976
    //   802: goto -> 674
    //   805: ixor
    //   806: goto -> 582
    //   809: iadd
    //   810: goto -> 1054
    //   813: bipush #15
    //   815: goto -> 136
    //   818: bipush #28
    //   820: goto -> 1050
    //   823: getstatic nnv.mxi : [Ljava/lang/invoke/MethodHandle;
    //   826: iload #10
    //   828: goto -> 922
    //   831: iand
    //   832: bipush #10
    //   834: goto -> 391
    //   837: iand
    //   838: goto -> 420
    //   841: ishl
    //   842: goto -> 267
    //   845: sipush #155
    //   848: ixor
    //   849: goto -> 658
    //   852: ixor
    //   853: goto -> 360
    //   856: ishl
    //   857: ior
    //   858: goto -> 1082
    //   861: iand
    //   862: iconst_2
    //   863: goto -> 792
    //   866: iand
    //   867: goto -> 712
    //   870: iadd
    //   871: goto -> 298
    //   874: ixor
    //   875: goto -> 424
    //   878: ldc_w 65534
    //   881: goto -> 837
    //   884: aaload
    //   885: goto -> 484
    //   888: pop
    //   889: goto -> 446
    //   892: bipush #55
    //   894: goto -> 897
    //   897: ixor
    //   898: goto -> 1089
    //   901: ixor
    //   902: goto -> 284
    //   905: ldc_w 933073911
    //   908: goto -> 682
    //   911: iconst_0
    //   912: goto -> 1161
    //   915: pop
    //   916: goto -> 66
    //   919: goto -> 311
    //   922: ldc_w 37476643
    //   925: goto -> 686
    //   928: iadd
    //   929: goto -> 1119
    //   932: sipush #297
    //   935: iand
    //   936: goto -> 1184
    //   939: ldc_w 1136968631
    //   942: goto -> 1109
    //   945: swap
    //   946: dup
    //   947: invokevirtual length : ()I
    //   950: swap
    //   951: dup_x2
    //   952: pop
    //   953: goto -> 751
    //   956: dup
    //   957: goto -> 235
    //   960: ldc_w 545646911
    //   963: goto -> 101
    //   966: dup
    //   967: dup2_x2
    //   968: pop2
    //   969: dup2_x2
    //   970: dup2_x1
    //   971: pop2
    //   972: invokevirtual setCharAt : (IC)V
    //   975: goto -> 350
    //   978: ixor
    //   979: goto -> 699
    //   982: ldc_w -1178171954
    //   985: goto -> 670
    //   988: ldc_w -1511514800
    //   991: goto -> 1195
    //   994: isub
    //   995: goto -> 884
    //   998: aload_3
    //   999: iconst_4
    //   1000: aaload
    //   1001: checkcast java/lang/Integer
    //   1004: invokevirtual intValue : ()I
    //   1007: istore #10
    //   1009: goto -> 823
    //   1012: pop
    //   1013: goto -> 322
    //   1016: ldc_w 535322393
    //   1019: goto -> 1180
    //   1022: swap
    //   1023: aastore
    //   1024: goto -> 86
    //   1027: ldc_w -608045501
    //   1030: goto -> 1130
    //   1033: aload_0
    //   1034: aload #7
    //   1036: aload #5
    //   1038: aload #6
    //   1040: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1043: goto -> 592
    //   1046: iadd
    //   1047: goto -> 1016
    //   1050: isub
    //   1051: goto -> 892
    //   1054: ldc_w 1426685262
    //   1057: goto -> 401
    //   1060: ldc 1149135231
    //   1062: goto -> 1250
    //   1065: ldc_w 1136968631
    //   1068: goto -> 475
    //   1071: pop
    //   1072: goto -> 534
    //   1075: dup
    //   1076: ldc_w 65504
    //   1079: goto -> 1125
    //   1082: sipush #159
    //   1085: isub
    //   1086: goto -> 1311
    //   1089: bipush #32
    //   1091: goto -> 216
    //   1094: ldc_w 63488
    //   1097: iand
    //   1098: goto -> 160
    //   1101: dup2
    //   1102: goto -> 27
    //   1105: iadd
    //   1106: goto -> 43
    //   1109: ixor
    //   1110: goto -> 1202
    //   1113: ldc_w -76005687
    //   1116: goto -> 647
    //   1119: ldc_w 535322393
    //   1122: goto -> 105
    //   1125: iand
    //   1126: iconst_5
    //   1127: goto -> 456
    //   1130: dup
    //   1131: goto -> 1339
    //   1134: bipush #69
    //   1136: goto -> 524
    //   1139: ldc_w 1193879269
    //   1142: goto -> 874
    //   1145: dup2
    //   1146: goto -> 606
    //   1149: dup
    //   1150: dup2_x2
    //   1151: pop2
    //   1152: dup2_x2
    //   1153: dup2_x1
    //   1154: pop2
    //   1155: invokevirtual setCharAt : (IC)V
    //   1158: goto -> 888
    //   1161: ior
    //   1162: goto -> 381
    //   1165: ldc 1700855818
    //   1167: goto -> 994
    //   1170: ldc_w 1575183724
    //   1173: goto -> 62
    //   1176: iadd
    //   1177: goto -> 1221
    //   1180: isub
    //   1181: goto -> 765
    //   1184: iadd
    //   1185: goto -> 690
    //   1188: sipush #155
    //   1191: iadd
    //   1192: goto -> 1134
    //   1195: ldc_w 1645990838
    //   1198: ishr
    //   1199: goto -> 479
    //   1202: ldc_w 774147976
    //   1205: goto -> 452
    //   1208: dup
    //   1209: iconst_0
    //   1210: goto -> 354
    //   1213: ior
    //   1214: goto -> 1343
    //   1217: i2c
    //   1218: goto -> 1149
    //   1221: ldc_w 1193879269
    //   1224: goto -> 506
    //   1227: dup2
    //   1228: invokevirtual charAt : (I)C
    //   1231: goto -> 307
    //   1234: ldc_w 1858540176
    //   1237: goto -> 788
    //   1240: astore_0
    //   1241: new java/lang/invoke/MutableCallSite
    //   1244: dup
    //   1245: aload_0
    //   1246: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1249: areturn
    //   1250: iadd
    //   1251: goto -> 1139
    //   1254: lookupswitch default -> 566, 312766943 -> 775, 1318075034 -> 8, 1384661660 -> 495, 1415718463 -> 775, 2053013220 -> 1033
    //   1304: swap
    //   1305: iconst_5
    //   1306: ishl
    //   1307: ior
    //   1308: goto -> 120
    //   1311: sipush #194
    //   1314: ixor
    //   1315: goto -> 1075
    //   1318: ior
    //   1319: goto -> 693
    //   1322: ior
    //   1323: goto -> 292
    //   1326: ixor
    //   1327: goto -> 1217
    //   1330: ishl
    //   1331: ior
    //   1332: goto -> 109
    //   1335: i2c
    //   1336: goto -> 966
    //   1339: ishr
    //   1340: goto -> 1113
    //   1343: bipush #35
    //   1345: goto -> 771
    //   1348: ldc_w 65534
    //   1351: goto -> 866
    //   1354: iadd
    //   1355: goto -> 463
    //   1358: dup2_x2
    //   1359: pop2
    //   1360: dup2_x2
    //   1361: dup2_x1
    //   1362: pop2
    //   1363: invokevirtual setCharAt : (IC)V
    //   1366: goto -> 166
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 928
    //   3: pop
    //   4: goto -> 1100
    //   7: ishr
    //   8: swap
    //   9: bipush #12
    //   11: goto -> 842
    //   14: ishl
    //   15: goto -> 654
    //   18: iand
    //   19: goto -> 415
    //   22: ldc_w 761731161
    //   25: goto -> 1341
    //   28: dup
    //   29: goto -> 371
    //   32: dup
    //   33: goto -> 62
    //   36: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   39: goto -> 1219
    //   42: i2c
    //   43: goto -> 1203
    //   46: iconst_4
    //   47: goto -> 7
    //   50: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   53: goto -> 1219
    //   56: ldc_w 1272973602
    //   59: goto -> 1349
    //   62: ldc_w 65408
    //   65: goto -> 116
    //   68: dup2
    //   69: invokevirtual charAt : (I)C
    //   72: goto -> 984
    //   75: ldc_w 1217044213
    //   78: goto -> 1096
    //   81: ixor
    //   82: goto -> 1353
    //   85: dup
    //   86: dup2_x2
    //   87: pop2
    //   88: dup2_x2
    //   89: dup2_x1
    //   90: pop2
    //   91: invokevirtual setCharAt : (IC)V
    //   94: goto -> 359
    //   97: ixor
    //   98: goto -> 645
    //   101: iconst_1
    //   102: ishr
    //   103: goto -> 809
    //   106: ldc_w -1269315125
    //   109: goto -> 1029
    //   112: ishl
    //   113: goto -> 1265
    //   116: iand
    //   117: goto -> 410
    //   120: ldc_w 81531691
    //   123: goto -> 744
    //   126: ior
    //   127: goto -> 215
    //   130: iand
    //   131: goto -> 740
    //   134: ldc_w 325587177
    //   137: goto -> 1056
    //   140: sipush #218
    //   143: goto -> 1033
    //   146: ishl
    //   147: goto -> 342
    //   150: i2c
    //   151: goto -> 866
    //   154: ior
    //   155: goto -> 640
    //   158: iadd
    //   159: goto -> 658
    //   162: ixor
    //   163: goto -> 56
    //   166: dup2_x2
    //   167: pop2
    //   168: dup2_x2
    //   169: dup2_x1
    //   170: pop2
    //   171: invokevirtual setCharAt : (IC)V
    //   174: goto -> 892
    //   177: ldc_w 1862676495
    //   180: goto -> 158
    //   183: i2c
    //   184: goto -> 85
    //   187: isub
    //   188: goto -> 1443
    //   191: ixor
    //   192: goto -> 1214
    //   195: goto -> 518
    //   198: ixor
    //   199: goto -> 949
    //   202: ishr
    //   203: swap
    //   204: bipush #16
    //   206: goto -> 995
    //   209: sipush #238
    //   212: goto -> 97
    //   215: ldc_w 159917569
    //   218: goto -> 227
    //   221: ldc_w 1275854993
    //   224: goto -> 691
    //   227: iand
    //   228: goto -> 720
    //   231: ior
    //   232: goto -> 674
    //   235: ior
    //   236: goto -> 1157
    //   239: isub
    //   240: goto -> 1005
    //   243: bipush #52
    //   245: goto -> 1327
    //   248: ldc_w 1813638513
    //   251: goto -> 268
    //   254: iadd
    //   255: goto -> 971
    //   258: ldc_w 29727269
    //   261: goto -> 514
    //   264: iand
    //   265: goto -> 1025
    //   268: ixor
    //   269: goto -> 311
    //   272: pop2
    //   273: invokevirtual toString : ()Ljava/lang/String;
    //   276: astore #5
    //   278: aload_3
    //   279: iconst_2
    //   280: aaload
    //   281: checkcast java/lang/String
    //   284: new java/lang/StringBuilder
    //   287: dup
    //   288: dup2_x1
    //   289: pop2
    //   290: invokespecial <init> : (Ljava/lang/String;)V
    //   293: ldc_w 1860401750
    //   296: goto -> 1163
    //   299: ixor
    //   300: goto -> 1171
    //   303: dup
    //   304: goto -> 1113
    //   307: dup
    //   308: goto -> 709
    //   311: ldc_w 1219513218
    //   314: goto -> 363
    //   317: ldc_w 100452749
    //   320: goto -> 299
    //   323: isub
    //   324: goto -> 1011
    //   327: isub
    //   328: goto -> 974
    //   331: iadd
    //   332: goto -> 404
    //   335: ishr
    //   336: swap
    //   337: bipush #9
    //   339: goto -> 963
    //   342: iconst_0
    //   343: goto -> 1315
    //   346: isub
    //   347: goto -> 1400
    //   350: ldc 65024
    //   352: goto -> 724
    //   355: dup
    //   356: goto -> 1259
    //   359: pop
    //   360: goto -> 823
    //   363: isub
    //   364: goto -> 886
    //   367: ishl
    //   368: goto -> 1037
    //   371: ldc_w 65504
    //   374: goto -> 264
    //   377: new java/lang/UnsupportedOperationException
    //   380: dup
    //   381: ldc_w 'Unsupported handle type!'
    //   384: invokespecial <init> : (Ljava/lang/String;)V
    //   387: athrow
    //   388: sipush #205
    //   391: goto -> 980
    //   394: ldc_w 403274068
    //   397: goto -> 805
    //   400: ior
    //   401: goto -> 42
    //   404: ldc_w 325587177
    //   407: goto -> 191
    //   410: bipush #7
    //   412: goto -> 335
    //   415: bipush #11
    //   417: goto -> 572
    //   420: iadd
    //   421: goto -> 613
    //   424: bipush #9
    //   426: goto -> 816
    //   429: ior
    //   430: goto -> 566
    //   433: ior
    //   434: goto -> 140
    //   437: dup
    //   438: getstatic nnv.mxi : [Ljava/lang/invoke/MethodHandle;
    //   441: swap
    //   442: iload #10
    //   444: goto -> 870
    //   447: ldc_w 65535
    //   450: goto -> 900
    //   453: ldc_w 1887160063
    //   456: goto -> 1331
    //   459: sipush #159
    //   462: goto -> 1052
    //   465: if_icmpge -> 1117
    //   468: goto -> 3
    //   471: pop2
    //   472: invokevirtual toString : ()Ljava/lang/String;
    //   475: ldc nnv
    //   477: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   480: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   483: invokevirtual returnType : ()Ljava/lang/Class;
    //   486: astore #7
    //   488: aload_0
    //   489: aload #6
    //   491: aload #5
    //   493: aload #7
    //   495: iload #4
    //   497: goto -> 248
    //   500: ldc_w 1176940248
    //   503: goto -> 81
    //   506: ixor
    //   507: goto -> 582
    //   510: iushr
    //   511: goto -> 544
    //   514: iadd
    //   515: goto -> 120
    //   518: swap
    //   519: dup
    //   520: invokevirtual length : ()I
    //   523: swap
    //   524: dup_x2
    //   525: pop
    //   526: goto -> 598
    //   529: dup
    //   530: ifnonnull -> 1219
    //   533: goto -> 609
    //   536: iadd
    //   537: goto -> 1279
    //   540: ixor
    //   541: goto -> 1269
    //   544: iconst_0
    //   545: goto -> 429
    //   548: ishl
    //   549: goto -> 846
    //   552: ior
    //   553: goto -> 355
    //   556: isub
    //   557: goto -> 836
    //   560: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   563: goto -> 1219
    //   566: ldc_w 1078067296
    //   569: goto -> 1431
    //   572: ishr
    //   573: swap
    //   574: iconst_5
    //   575: goto -> 367
    //   578: iconst_0
    //   579: goto -> 126
    //   582: swap
    //   583: dup
    //   584: invokevirtual length : ()I
    //   587: swap
    //   588: dup_x2
    //   589: pop
    //   590: goto -> 650
    //   593: bipush #115
    //   595: goto -> 1082
    //   598: dup2
    //   599: goto -> 734
    //   602: goto -> 1242
    //   605: iadd
    //   606: goto -> 904
    //   609: pop
    //   610: goto -> 1041
    //   613: ldc_w 1649711128
    //   616: goto -> 695
    //   619: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   622: goto -> 1219
    //   625: bipush #36
    //   627: goto -> 1300
    //   630: ldc_w -1245798439
    //   633: goto -> 1017
    //   636: dup
    //   637: goto -> 1207
    //   640: bipush #60
    //   642: goto -> 187
    //   645: bipush #26
    //   647: goto -> 1153
    //   650: dup2
    //   651: goto -> 699
    //   654: ior
    //   655: goto -> 593
    //   658: ldc_w 1217044213
    //   661: goto -> 331
    //   664: ldc 49152
    //   666: iand
    //   667: goto -> 1249
    //   670: iadd
    //   671: goto -> 209
    //   674: ldc_w 270027852
    //   677: goto -> 1238
    //   680: iand
    //   681: goto -> 46
    //   684: ishr
    //   685: swap
    //   686: bipush #11
    //   688: goto -> 112
    //   691: iand
    //   692: goto -> 896
    //   695: isub
    //   696: goto -> 728
    //   699: if_icmpge -> 471
    //   702: goto -> 955
    //   705: dup2
    //   706: goto -> 465
    //   709: ldc_w 63488
    //   712: goto -> 18
    //   715: bipush #68
    //   717: goto -> 556
    //   720: iadd
    //   721: goto -> 1068
    //   724: iand
    //   725: goto -> 424
    //   728: ldc_w 1443272777
    //   731: goto -> 769
    //   734: if_icmpge -> 272
    //   737: goto -> 1319
    //   740: iconst_1
    //   741: goto -> 931
    //   744: isub
    //   745: goto -> 453
    //   748: bipush #81
    //   750: goto -> 1449
    //   753: sipush #237
    //   756: goto -> 1044
    //   759: iadd
    //   760: goto -> 763
    //   763: ldc_w 957203149
    //   766: goto -> 239
    //   769: ixor
    //   770: goto -> 999
    //   773: aload_3
    //   774: iconst_0
    //   775: aaload
    //   776: checkcast java/lang/Integer
    //   779: invokevirtual intValue : ()I
    //   782: istore #4
    //   784: aload_3
    //   785: iconst_1
    //   786: aaload
    //   787: checkcast java/lang/String
    //   790: new java/lang/StringBuilder
    //   793: dup
    //   794: dup2_x1
    //   795: pop2
    //   796: invokespecial <init> : (Ljava/lang/String;)V
    //   799: ldc_w 1980070788
    //   802: goto -> 1435
    //   805: ixor
    //   806: goto -> 22
    //   809: swap
    //   810: bipush #15
    //   812: ishl
    //   813: goto -> 154
    //   816: ishr
    //   817: swap
    //   818: bipush #7
    //   820: goto -> 14
    //   823: ldc_w 65087471
    //   826: goto -> 303
    //   829: ldc_w -393279949
    //   832: imul
    //   833: goto -> 510
    //   836: sipush #205
    //   839: goto -> 1396
    //   842: ishl
    //   843: goto -> 1427
    //   846: ior
    //   847: goto -> 388
    //   850: ldc_w -1716717760
    //   853: goto -> 146
    //   856: ldc_w -916879537
    //   859: goto -> 506
    //   862: ixor
    //   863: goto -> 254
    //   866: dup
    //   867: goto -> 166
    //   870: ldc_w 44871721
    //   873: goto -> 759
    //   876: astore_0
    //   877: new java/lang/invoke/MutableCallSite
    //   880: dup
    //   881: aload_0
    //   882: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   885: areturn
    //   886: ldc_w 698341536
    //   889: goto -> 162
    //   892: pop
    //   893: goto -> 1071
    //   896: iadd
    //   897: goto -> 195
    //   900: iand
    //   901: goto -> 1255
    //   904: ldc_w 957203149
    //   907: goto -> 323
    //   910: ixor
    //   911: goto -> 317
    //   914: swap
    //   915: iconst_2
    //   916: ishl
    //   917: goto -> 433
    //   920: getstatic nnv.mxi : [Ljava/lang/invoke/MethodHandle;
    //   923: iload #10
    //   925: goto -> 1090
    //   928: goto -> 1410
    //   931: ishr
    //   932: swap
    //   933: bipush #15
    //   935: goto -> 548
    //   938: dup2
    //   939: invokevirtual charAt : (I)C
    //   942: goto -> 636
    //   945: ixor
    //   946: goto -> 177
    //   949: ldc_w 100452749
    //   952: goto -> 540
    //   955: pop
    //   956: goto -> 68
    //   959: ishl
    //   960: goto -> 552
    //   963: ishl
    //   964: goto -> 235
    //   967: iand
    //   968: goto -> 1048
    //   971: goto -> 1227
    //   974: ldc_w 1443272777
    //   977: goto -> 945
    //   980: iadd
    //   981: goto -> 28
    //   984: dup
    //   985: goto -> 664
    //   988: sipush #177
    //   991: ixor
    //   992: goto -> 1107
    //   995: ishl
    //   996: goto -> 400
    //   999: ldc_w 1862676495
    //   1002: goto -> 1406
    //   1005: ldc_w 161651480
    //   1008: goto -> 198
    //   1011: ldc_w 161651480
    //   1014: goto -> 910
    //   1017: isub
    //   1018: goto -> 856
    //   1021: dup
    //   1022: goto -> 350
    //   1025: iconst_5
    //   1026: goto -> 684
    //   1029: dup
    //   1030: goto -> 1304
    //   1033: ixor
    //   1034: goto -> 1021
    //   1037: ior
    //   1038: goto -> 1199
    //   1041: goto -> 773
    //   1044: isub
    //   1045: goto -> 625
    //   1048: iconst_0
    //   1049: goto -> 202
    //   1052: isub
    //   1053: goto -> 1285
    //   1056: ixor
    //   1057: goto -> 1323
    //   1060: isub
    //   1061: goto -> 1193
    //   1064: ixor
    //   1065: goto -> 459
    //   1068: goto -> 582
    //   1071: ldc_w -2093993171
    //   1074: goto -> 850
    //   1077: ldc 65520
    //   1079: goto -> 680
    //   1082: isub
    //   1083: goto -> 748
    //   1086: iadd
    //   1087: goto -> 753
    //   1090: ldc_w 44871721
    //   1093: goto -> 605
    //   1096: iadd
    //   1097: goto -> 134
    //   1100: dup2
    //   1101: invokevirtual charAt : (I)C
    //   1104: goto -> 988
    //   1107: sipush #250
    //   1110: goto -> 670
    //   1113: ior
    //   1114: goto -> 1177
    //   1117: pop2
    //   1118: invokevirtual toString : ()Ljava/lang/String;
    //   1121: iconst_0
    //   1122: ldc nnv
    //   1124: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1127: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1130: astore #6
    //   1132: aload_3
    //   1133: iconst_3
    //   1134: aaload
    //   1135: checkcast java/lang/String
    //   1138: new java/lang/StringBuilder
    //   1141: dup
    //   1142: dup2_x1
    //   1143: pop2
    //   1144: invokespecial <init> : (Ljava/lang/String;)V
    //   1147: ldc_w 2132289320
    //   1150: goto -> 630
    //   1153: ixor
    //   1154: goto -> 715
    //   1157: sipush #206
    //   1160: goto -> 1189
    //   1163: dup
    //   1164: goto -> 829
    //   1167: dup
    //   1168: goto -> 1077
    //   1171: ldc_w 1208844575
    //   1174: goto -> 420
    //   1177: ldc_w 65087470
    //   1180: goto -> 862
    //   1183: nop
    //   1184: nop
    //   1185: nop
    //   1186: nop
    //   1187: nop
    //   1188: athrow
    //   1189: isub
    //   1190: goto -> 183
    //   1193: sipush #193
    //   1196: goto -> 1086
    //   1199: dup
    //   1200: goto -> 1335
    //   1203: dup
    //   1204: goto -> 1289
    //   1207: ldc_w 65534
    //   1210: iand
    //   1211: goto -> 101
    //   1214: swap
    //   1215: aastore
    //   1216: goto -> 1242
    //   1219: iload #11
    //   1221: ifeq -> 437
    //   1224: goto -> 602
    //   1227: swap
    //   1228: dup
    //   1229: invokevirtual length : ()I
    //   1232: swap
    //   1233: dup_x2
    //   1234: pop
    //   1235: goto -> 705
    //   1238: iand
    //   1239: goto -> 518
    //   1242: aload_2
    //   1243: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1246: goto -> 876
    //   1249: bipush #14
    //   1251: ishr
    //   1252: goto -> 914
    //   1255: iconst_0
    //   1256: goto -> 1308
    //   1259: ldc_w 65535
    //   1262: goto -> 967
    //   1265: ior
    //   1266: goto -> 150
    //   1269: ldc_w 1208844575
    //   1272: goto -> 536
    //   1275: pop
    //   1276: goto -> 106
    //   1279: ldc_w 1649711128
    //   1282: goto -> 327
    //   1285: dup
    //   1286: goto -> 447
    //   1289: dup2_x2
    //   1290: pop2
    //   1291: dup2_x2
    //   1292: dup2_x1
    //   1293: pop2
    //   1294: invokevirtual setCharAt : (IC)V
    //   1297: goto -> 1275
    //   1300: isub
    //   1301: goto -> 307
    //   1304: iand
    //   1305: goto -> 578
    //   1308: ishr
    //   1309: swap
    //   1310: bipush #16
    //   1312: goto -> 959
    //   1315: ior
    //   1316: goto -> 221
    //   1319: pop
    //   1320: goto -> 938
    //   1323: aaload
    //   1324: goto -> 529
    //   1327: iadd
    //   1328: goto -> 1167
    //   1331: isub
    //   1332: goto -> 394
    //   1335: ldc_w 65534
    //   1338: goto -> 130
    //   1341: ixor
    //   1342: goto -> 500
    //   1345: iconst_0
    //   1346: goto -> 231
    //   1349: iadd
    //   1350: goto -> 258
    //   1353: lookupswitch default -> 377, 862361079 -> 36, 1471597287 -> 560, 1587172727 -> 619, 1715190212 -> 50
    //   1396: ixor
    //   1397: goto -> 243
    //   1400: sipush #179
    //   1403: goto -> 1064
    //   1406: iadd
    //   1407: goto -> 75
    //   1410: iconst_0
    //   1411: istore #11
    //   1413: aload_3
    //   1414: iconst_4
    //   1415: aaload
    //   1416: checkcast java/lang/Integer
    //   1419: invokevirtual intValue : ()I
    //   1422: istore #10
    //   1424: goto -> 920
    //   1427: ior
    //   1428: goto -> 32
    //   1431: iand
    //   1432: goto -> 1227
    //   1435: ldc_w 1156058917
    //   1438: swap
    //   1439: isub
    //   1440: goto -> 1345
    //   1443: sipush #131
    //   1446: goto -> 1060
    //   1449: isub
    //   1450: goto -> 1453
    //   1453: bipush #113
    //   1455: goto -> 346
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\nnv.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */