import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum hk {
  zumt, rc, xhg, hnt, ntr, gkj, frt;
  
  public static final MethodHandle[] gbv;
  
  static {
    // Byte code:
    //   0: ldc hk
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc 797589432
    //   7: ldc -2095797437
    //   9: swap
    //   10: isub
    //   11: bipush #45
    //   13: ior
    //   14: ldc 674333757
    //   16: iand
    //   17: anewarray java/lang/invoke/MethodHandle
    //   20: putstatic hk.gbv : [Ljava/lang/invoke/MethodHandle;
    //   23: goto -> 672
    //   26: swap
    //   27: ldc 1794390422
    //   29: dup
    //   30: ishr
    //   31: bipush #8
    //   33: ior
    //   34: ldc 201998941
    //   36: iand
    //   37: dup2
    //   38: if_icmpge -> 717
    //   41: pop
    //   42: dup2
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   48: dup
    //   49: ldc 65504
    //   51: iand
    //   52: iconst_5
    //   53: ishr
    //   54: swap
    //   55: bipush #11
    //   57: ishl
    //   58: ior
    //   59: bipush #22
    //   61: iadd
    //   62: bipush #13
    //   64: ixor
    //   65: dup
    //   66: ldc 64512
    //   68: iand
    //   69: bipush #10
    //   71: ishr
    //   72: swap
    //   73: bipush #6
    //   75: ishl
    //   76: ior
    //   77: iconst_2
    //   78: iadd
    //   79: i2c
    //   80: dup
    //   81: dup2_x2
    //   82: pop2
    //   83: dup2_x2
    //   84: dup2_x1
    //   85: pop2
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   91: pop
    //   92: ldc 1637966733
    //   94: ldc -1674444988
    //   96: iadd
    //   97: iconst_1
    //   98: ior
    //   99: ldc 35916843
    //   101: iand
    //   102: iadd
    //   103: swap
    //   104: goto -> 26
    //   107: pop2
    //   108: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   113: iconst_5
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   119: checkcast hk
    //   122: putstatic hk.gkj : Lhk;
    //   125: ldc 596531744
    //   127: ldc 1250972999
    //   129: imul
    //   130: iconst_0
    //   131: ior
    //   132: ldc 672161808
    //   134: iand
    //   135: ldc '읈荈띈轈뭈덈'
    //   137: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   142: checkcast java/lang/StringBuilder
    //   145: goto -> 471
    //   148: swap
    //   149: ldc -2081784807
    //   151: dup
    //   152: ldc 683532851
    //   154: ixor
    //   155: iushr
    //   156: iconst_5
    //   157: ior
    //   158: ldc 1737753671
    //   160: iand
    //   161: dup2
    //   162: if_icmpge -> 107
    //   165: pop
    //   166: dup2
    //   167: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   172: dup
    //   173: ldc 65528
    //   175: iand
    //   176: iconst_3
    //   177: ishr
    //   178: swap
    //   179: bipush #13
    //   181: ishl
    //   182: ior
    //   183: sipush #130
    //   186: ixor
    //   187: sipush #128
    //   190: iadd
    //   191: dup
    //   192: ldc 65408
    //   194: iand
    //   195: bipush #7
    //   197: ishr
    //   198: swap
    //   199: bipush #9
    //   201: ishl
    //   202: ior
    //   203: dup
    //   204: ldc 65535
    //   206: iand
    //   207: iconst_0
    //   208: ishr
    //   209: swap
    //   210: bipush #16
    //   212: ishl
    //   213: ior
    //   214: i2c
    //   215: dup
    //   216: dup2_x2
    //   217: pop2
    //   218: dup2_x2
    //   219: dup2_x1
    //   220: pop2
    //   221: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   226: pop
    //   227: ldc -375585280
    //   229: ldc 1259657136
    //   231: imul
    //   232: iconst_1
    //   233: ior
    //   234: ldc 134335711
    //   236: iand
    //   237: iadd
    //   238: swap
    //   239: goto -> 148
    //   242: swap
    //   243: ldc 1318312093
    //   245: ldc -973498554
    //   247: imul
    //   248: ldc 853988842
    //   250: ixor
    //   251: dup2
    //   252: if_icmpge -> 629
    //   255: pop
    //   256: dup2
    //   257: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   262: dup
    //   263: ldc 57344
    //   265: iand
    //   266: bipush #13
    //   268: ishr
    //   269: swap
    //   270: iconst_3
    //   271: ishl
    //   272: ior
    //   273: dup
    //   274: ldc 32768
    //   276: iand
    //   277: bipush #15
    //   279: ishr
    //   280: swap
    //   281: iconst_1
    //   282: ishl
    //   283: ior
    //   284: dup
    //   285: ldc 64512
    //   287: iand
    //   288: bipush #10
    //   290: ishr
    //   291: swap
    //   292: bipush #6
    //   294: ishl
    //   295: ior
    //   296: dup
    //   297: ldc 65535
    //   299: iand
    //   300: iconst_0
    //   301: ishr
    //   302: swap
    //   303: bipush #16
    //   305: ishl
    //   306: ior
    //   307: sipush #217
    //   310: iadd
    //   311: i2c
    //   312: dup
    //   313: dup2_x2
    //   314: pop2
    //   315: dup2_x2
    //   316: dup2_x1
    //   317: pop2
    //   318: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   323: pop
    //   324: ldc 1857668363
    //   326: ldc -1320316788
    //   328: iadd
    //   329: ldc 537351574
    //   331: ixor
    //   332: iadd
    //   333: swap
    //   334: goto -> 242
    //   337: pop2
    //   338: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   343: bipush #6
    //   345: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   350: checkcast hk
    //   353: putstatic hk.frt : Lhk;
    //   356: <illegal opcode> JNT : ()[Lhk;
    //   361: checkcast [Lhk;
    //   364: putstatic hk.slgr : [Lhk;
    //   367: return
    //   368: ldc 1083992340
    //   370: ldc -1951047764
    //   372: iand
    //   373: ldc 9718020
    //   375: ixor
    //   376: ldc '绑给绐绑ﻕﻘﻗ经ﻔ'
    //   378: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   383: checkcast java/lang/StringBuilder
    //   386: goto -> 26
    //   389: pop2
    //   390: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   395: iconst_4
    //   396: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   401: checkcast hk
    //   404: putstatic hk.ntr : Lhk;
    //   407: ldc -491001398
    //   409: ldc -1061255560
    //   411: iushr
    //   412: iconst_0
    //   413: ior
    //   414: ldc 777923849
    //   416: iand
    //   417: ldc '밑谑鐑萑뀑ꐑ萑'
    //   419: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   424: checkcast java/lang/StringBuilder
    //   427: goto -> 148
    //   430: pop2
    //   431: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   436: iconst_1
    //   437: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   442: checkcast hk
    //   445: putstatic hk.rc : Lhk;
    //   448: ldc -1234136320
    //   450: ldc 408719671
    //   452: isub
    //   453: iconst_0
    //   454: ior
    //   455: ldc 17389604
    //   457: iand
    //   458: ldc ''
    //   460: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   465: checkcast java/lang/StringBuilder
    //   468: goto -> 242
    //   471: swap
    //   472: ldc 1511476696
    //   474: dup
    //   475: swap
    //   476: imul
    //   477: bipush #6
    //   479: ior
    //   480: ldc 25186742
    //   482: iand
    //   483: dup2
    //   484: if_icmpge -> 337
    //   487: pop
    //   488: dup2
    //   489: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   494: sipush #131
    //   497: iadd
    //   498: sipush #141
    //   501: ixor
    //   502: sipush #187
    //   505: iadd
    //   506: dup
    //   507: ldc 65408
    //   509: iand
    //   510: bipush #7
    //   512: ishr
    //   513: swap
    //   514: bipush #9
    //   516: ishl
    //   517: ior
    //   518: dup
    //   519: ldc 65528
    //   521: iand
    //   522: iconst_3
    //   523: ishr
    //   524: swap
    //   525: bipush #13
    //   527: ishl
    //   528: ior
    //   529: i2c
    //   530: dup
    //   531: dup2_x2
    //   532: pop2
    //   533: dup2_x2
    //   534: dup2_x1
    //   535: pop2
    //   536: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   541: pop
    //   542: ldc -1586501873
    //   544: ldc 721137777
    //   546: iushr
    //   547: iconst_0
    //   548: ior
    //   549: ldc -552130807
    //   551: iand
    //   552: iadd
    //   553: swap
    //   554: goto -> 471
    //   557: swap
    //   558: ldc -1395419152
    //   560: ldc 325357591
    //   562: ishr
    //   563: sipush #-163
    //   566: ixor
    //   567: dup2
    //   568: if_icmpge -> 675
    //   571: pop
    //   572: dup2
    //   573: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   578: bipush #16
    //   580: isub
    //   581: sipush #191
    //   584: ixor
    //   585: bipush #67
    //   587: isub
    //   588: sipush #132
    //   591: iadd
    //   592: dup
    //   593: iconst_0
    //   594: iand
    //   595: bipush #16
    //   597: ishr
    //   598: swap
    //   599: iconst_0
    //   600: ishl
    //   601: ior
    //   602: i2c
    //   603: dup
    //   604: dup2_x2
    //   605: pop2
    //   606: dup2_x2
    //   607: dup2_x1
    //   608: pop2
    //   609: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   614: pop
    //   615: ldc_w -4479996
    //   618: dup
    //   619: ishl
    //   620: ldc_w -71679935
    //   623: ixor
    //   624: iadd
    //   625: swap
    //   626: goto -> 557
    //   629: pop2
    //   630: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   635: iconst_2
    //   636: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   641: checkcast hk
    //   644: putstatic hk.xhg : Lhk;
    //   647: ldc_w -329428179
    //   650: ldc_w 1538920969
    //   653: iadd
    //   654: ldc_w 1209492790
    //   657: ixor
    //   658: ldc_w '«'
    //   661: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   666: checkcast java/lang/StringBuilder
    //   669: goto -> 557
    //   672: goto -> 368
    //   675: pop2
    //   676: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   681: iconst_3
    //   682: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   687: checkcast hk
    //   690: putstatic hk.hnt : Lhk;
    //   693: ldc_w -2137704307
    //   696: ldc_w 481330429
    //   699: ishr
    //   700: bipush #-4
    //   702: ixor
    //   703: ldc_w '辞꾟ྟ辞'
    //   706: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   711: checkcast java/lang/StringBuilder
    //   714: goto -> 836
    //   717: pop2
    //   718: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   723: iconst_0
    //   724: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   729: checkcast hk
    //   732: putstatic hk.zumt : Lhk;
    //   735: ldc_w 1948175573
    //   738: ldc_w -1763567769
    //   741: imul
    //   742: ldc_w 517311667
    //   745: ixor
    //   746: ldc_w 'ｯｿﾁｯﾅｾ'
    //   749: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   754: checkcast java/lang/StringBuilder
    //   757: goto -> 760
    //   760: swap
    //   761: ldc_w -391216693
    //   764: ldc_w 1276498970
    //   767: isub
    //   768: ldc_w -1667715657
    //   771: ixor
    //   772: dup2
    //   773: if_icmpge -> 430
    //   776: pop
    //   777: dup2
    //   778: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   783: sipush #210
    //   786: iadd
    //   787: bipush #47
    //   789: ixor
    //   790: bipush #32
    //   792: isub
    //   793: bipush #43
    //   795: ixor
    //   796: dup
    //   797: ldc 65535
    //   799: iand
    //   800: iconst_0
    //   801: ishr
    //   802: swap
    //   803: bipush #16
    //   805: ishl
    //   806: ior
    //   807: i2c
    //   808: dup
    //   809: dup2_x2
    //   810: pop2
    //   811: dup2_x2
    //   812: dup2_x1
    //   813: pop2
    //   814: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   819: pop
    //   820: ldc_w 1096113848
    //   823: ldc_w 2010730167
    //   826: iand
    //   827: ldc_w 1095847601
    //   830: ixor
    //   831: iadd
    //   832: swap
    //   833: goto -> 760
    //   836: swap
    //   837: ldc_w 1791685798
    //   840: ldc_w 580068918
    //   843: dup2
    //   844: isub
    //   845: ior
    //   846: ior
    //   847: iconst_4
    //   848: ior
    //   849: ldc_w -2080374779
    //   852: iand
    //   853: dup2
    //   854: if_icmpge -> 389
    //   857: pop
    //   858: dup2
    //   859: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   864: dup
    //   865: ldc 32768
    //   867: iand
    //   868: bipush #15
    //   870: ishr
    //   871: swap
    //   872: iconst_1
    //   873: ishl
    //   874: ior
    //   875: sipush #207
    //   878: iadd
    //   879: dup
    //   880: ldc 65504
    //   882: iand
    //   883: iconst_5
    //   884: ishr
    //   885: swap
    //   886: bipush #11
    //   888: ishl
    //   889: ior
    //   890: dup
    //   891: ldc 64512
    //   893: iand
    //   894: bipush #10
    //   896: ishr
    //   897: swap
    //   898: bipush #6
    //   900: ishl
    //   901: ior
    //   902: dup
    //   903: ldc_w 49152
    //   906: iand
    //   907: bipush #14
    //   909: ishr
    //   910: swap
    //   911: iconst_2
    //   912: ishl
    //   913: ior
    //   914: i2c
    //   915: dup
    //   916: dup2_x2
    //   917: pop2
    //   918: dup2_x2
    //   919: dup2_x1
    //   920: pop2
    //   921: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   926: pop
    //   927: ldc_w 502105532
    //   930: ldc_w 472661509
    //   933: ishl
    //   934: iconst_1
    //   935: ior
    //   936: ldc_w 657409
    //   939: iand
    //   940: iadd
    //   941: swap
    //   942: goto -> 836
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1180
    //   3: ldc_w -296600112
    //   6: goto -> 414
    //   9: iadd
    //   10: goto -> 1342
    //   13: pop2
    //   14: invokevirtual toString : ()Ljava/lang/String;
    //   17: astore #5
    //   19: aload_3
    //   20: iconst_2
    //   21: aaload
    //   22: checkcast java/lang/String
    //   25: new java/lang/StringBuilder
    //   28: dup
    //   29: dup2_x1
    //   30: pop2
    //   31: invokespecial <init> : (Ljava/lang/String;)V
    //   34: ldc_w -1020263240
    //   37: goto -> 834
    //   40: ior
    //   41: goto -> 1022
    //   44: ishl
    //   45: goto -> 519
    //   48: ldc_w 402282748
    //   51: goto -> 1161
    //   54: ldc_w 704428479
    //   57: goto -> 342
    //   60: ixor
    //   61: goto -> 993
    //   64: imul
    //   65: goto -> 3
    //   68: ldc_w -102387913
    //   71: goto -> 120
    //   74: swap
    //   75: iconst_4
    //   76: ishl
    //   77: goto -> 40
    //   80: isub
    //   81: goto -> 286
    //   84: iand
    //   85: goto -> 1169
    //   88: iadd
    //   89: goto -> 353
    //   92: ixor
    //   93: goto -> 1233
    //   96: iadd
    //   97: goto -> 533
    //   100: ldc_w 1089169735
    //   103: goto -> 1255
    //   106: iand
    //   107: bipush #11
    //   109: goto -> 718
    //   112: iand
    //   113: goto -> 903
    //   116: iadd
    //   117: goto -> 359
    //   120: dup
    //   121: goto -> 64
    //   124: ixor
    //   125: goto -> 1048
    //   128: goto -> 298
    //   131: new java/lang/UnsupportedOperationException
    //   134: dup
    //   135: ldc_w 'Unsupported handle type!'
    //   138: invokespecial <init> : (Ljava/lang/String;)V
    //   141: athrow
    //   142: ldc_w 1900364681
    //   145: goto -> 404
    //   148: ior
    //   149: goto -> 389
    //   152: ior
    //   153: goto -> 1364
    //   156: pop
    //   157: goto -> 855
    //   160: dup2
    //   161: invokevirtual charAt : (I)C
    //   164: goto -> 608
    //   167: iand
    //   168: goto -> 175
    //   171: iconst_0
    //   172: goto -> 84
    //   175: bipush #7
    //   177: goto -> 975
    //   180: astore_0
    //   181: new java/lang/invoke/MutableCallSite
    //   184: dup
    //   185: aload_0
    //   186: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   189: areturn
    //   190: dup2
    //   191: invokevirtual charAt : (I)C
    //   194: goto -> 309
    //   197: lookupswitch default -> 131, 444184678 -> 1031, 1008309742 -> 675, 1516351621 -> 1031, 2034724779 -> 319, 2140342045 -> 1007
    //   248: iand
    //   249: goto -> 298
    //   252: bipush #12
    //   254: ishr
    //   255: goto -> 74
    //   258: pop
    //   259: goto -> 948
    //   262: iadd
    //   263: goto -> 955
    //   266: ldc_w 925815439
    //   269: goto -> 92
    //   272: ishr
    //   273: swap
    //   274: bipush #11
    //   276: goto -> 924
    //   279: ldc_w -929627591
    //   282: ishl
    //   283: goto -> 1192
    //   286: ldc_w 238542753
    //   289: goto -> 624
    //   292: sipush #232
    //   295: goto -> 124
    //   298: swap
    //   299: dup
    //   300: invokevirtual length : ()I
    //   303: swap
    //   304: dup_x2
    //   305: pop
    //   306: goto -> 529
    //   309: dup
    //   310: goto -> 449
    //   313: sipush #208
    //   316: goto -> 1044
    //   319: aload_0
    //   320: aload #7
    //   322: aload #6
    //   324: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   327: goto -> 539
    //   330: ishl
    //   331: ior
    //   332: goto -> 918
    //   335: ishr
    //   336: swap
    //   337: bipush #12
    //   339: goto -> 330
    //   342: isub
    //   343: goto -> 1259
    //   346: goto -> 903
    //   349: ior
    //   350: goto -> 997
    //   353: ldc_w 4506290
    //   356: goto -> 1348
    //   359: dup
    //   360: goto -> 171
    //   363: isub
    //   364: goto -> 891
    //   367: if_icmpge -> 13
    //   370: goto -> 822
    //   373: bipush #124
    //   375: goto -> 1131
    //   378: dup2_x2
    //   379: pop2
    //   380: dup2_x2
    //   381: dup2_x1
    //   382: pop2
    //   383: invokevirtual setCharAt : (IC)V
    //   386: goto -> 515
    //   389: sipush #207
    //   392: goto -> 688
    //   395: bipush #120
    //   397: goto -> 1209
    //   400: pop
    //   401: goto -> 68
    //   404: iadd
    //   405: goto -> 197
    //   408: ldc_w 1089169735
    //   411: goto -> 497
    //   414: ixor
    //   415: goto -> 734
    //   418: iadd
    //   419: goto -> 1249
    //   422: ixor
    //   423: goto -> 1112
    //   426: iadd
    //   427: goto -> 784
    //   430: ishl
    //   431: goto -> 148
    //   434: sipush #161
    //   437: iadd
    //   438: goto -> 1300
    //   441: dup
    //   442: goto -> 692
    //   445: dup
    //   446: goto -> 378
    //   449: ldc_w 61440
    //   452: iand
    //   453: goto -> 252
    //   456: bipush #39
    //   458: goto -> 1157
    //   461: dup2
    //   462: goto -> 1151
    //   465: isub
    //   466: goto -> 961
    //   469: dup
    //   470: ldc_w 63488
    //   473: goto -> 106
    //   476: ixor
    //   477: goto -> 830
    //   480: dup
    //   481: ifnonnull -> 539
    //   484: goto -> 156
    //   487: iadd
    //   488: goto -> 659
    //   491: ldc_w 1876541181
    //   494: goto -> 96
    //   497: isub
    //   498: goto -> 1063
    //   501: ior
    //   502: goto -> 313
    //   505: ldc_w 1196109046
    //   508: goto -> 262
    //   511: i2c
    //   512: goto -> 445
    //   515: pop
    //   516: goto -> 1085
    //   519: ior
    //   520: goto -> 897
    //   523: ldc_w -1556761791
    //   526: goto -> 818
    //   529: dup2
    //   530: goto -> 796
    //   533: ldc_w 650129050
    //   536: goto -> 476
    //   539: dup
    //   540: getstatic hk.gbv : [Ljava/lang/invoke/MethodHandle;
    //   543: swap
    //   544: iload #10
    //   546: goto -> 505
    //   549: pop2
    //   550: invokevirtual toString : ()Ljava/lang/String;
    //   553: ldc hk
    //   555: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   558: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   561: astore #6
    //   563: aload_3
    //   564: iconst_3
    //   565: aaload
    //   566: checkcast java/lang/String
    //   569: new java/lang/StringBuilder
    //   572: dup
    //   573: dup2_x1
    //   574: pop2
    //   575: invokespecial <init> : (Ljava/lang/String;)V
    //   578: ldc_w 345865982
    //   581: goto -> 1199
    //   584: i2c
    //   585: goto -> 1053
    //   588: dup2_x2
    //   589: pop2
    //   590: dup2_x2
    //   591: dup2_x1
    //   592: pop2
    //   593: invokevirtual setCharAt : (IC)V
    //   596: goto -> 400
    //   599: bipush #56
    //   601: goto -> 1310
    //   604: iadd
    //   605: goto -> 100
    //   608: bipush #88
    //   610: iadd
    //   611: goto -> 1270
    //   614: isub
    //   615: goto -> 738
    //   618: ldc_w 920988029
    //   621: goto -> 80
    //   624: isub
    //   625: goto -> 266
    //   628: isub
    //   629: goto -> 728
    //   632: iand
    //   633: bipush #7
    //   635: goto -> 646
    //   638: iconst_5
    //   639: goto -> 272
    //   642: iadd
    //   643: goto -> 1075
    //   646: ishr
    //   647: swap
    //   648: bipush #9
    //   650: goto -> 1187
    //   653: ldc_w 1840081595
    //   656: goto -> 1329
    //   659: ldc_w 500566804
    //   662: goto -> 88
    //   665: i2c
    //   666: goto -> 1139
    //   669: bipush #16
    //   671: ishr
    //   672: goto -> 1274
    //   675: aload_0
    //   676: aload #7
    //   678: aload #5
    //   680: aload #6
    //   682: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   685: goto -> 539
    //   688: isub
    //   689: goto -> 441
    //   692: ldc 65408
    //   694: goto -> 167
    //   697: pop
    //   698: goto -> 523
    //   701: ishr
    //   702: swap
    //   703: iconst_0
    //   704: goto -> 1205
    //   707: sipush #223
    //   710: iadd
    //   711: goto -> 848
    //   714: iand
    //   715: goto -> 1286
    //   718: ishr
    //   719: swap
    //   720: iconst_5
    //   721: goto -> 1281
    //   724: ixor
    //   725: goto -> 1295
    //   728: sipush #224
    //   731: goto -> 844
    //   734: iadd
    //   735: goto -> 128
    //   738: ldc_w 233826362
    //   741: goto -> 1183
    //   744: ldc_w 1181443715
    //   747: goto -> 60
    //   750: ldc_w 1196109046
    //   753: goto -> 840
    //   756: pop
    //   757: goto -> 190
    //   760: swap
    //   761: dup
    //   762: invokevirtual length : ()I
    //   765: swap
    //   766: dup_x2
    //   767: pop
    //   768: goto -> 461
    //   771: ixor
    //   772: goto -> 802
    //   775: dup
    //   776: goto -> 1314
    //   779: bipush #114
    //   781: goto -> 628
    //   784: sipush #159
    //   787: goto -> 1165
    //   790: ldc_w 63488
    //   793: goto -> 714
    //   796: if_icmpge -> 549
    //   799: goto -> 756
    //   802: ldc_w 1520469635
    //   805: goto -> 1223
    //   808: iadd
    //   809: goto -> 142
    //   812: ishr
    //   813: swap
    //   814: iconst_5
    //   815: goto -> 430
    //   818: dup
    //   819: goto -> 1325
    //   822: pop
    //   823: goto -> 160
    //   826: iadd
    //   827: goto -> 456
    //   830: aaload
    //   831: goto -> 480
    //   834: ldc_w 376381694
    //   837: goto -> 1127
    //   840: iadd
    //   841: goto -> 982
    //   844: ixor
    //   845: goto -> 599
    //   848: sipush #209
    //   851: iadd
    //   852: goto -> 1091
    //   855: aload_3
    //   856: iconst_0
    //   857: aaload
    //   858: checkcast java/lang/Integer
    //   861: invokevirtual intValue : ()I
    //   864: istore #4
    //   866: aload_3
    //   867: iconst_1
    //   868: aaload
    //   869: checkcast java/lang/String
    //   872: new java/lang/StringBuilder
    //   875: dup
    //   876: dup2_x1
    //   877: pop2
    //   878: invokespecial <init> : (Ljava/lang/String;)V
    //   881: ldc_w 1287873574
    //   884: goto -> 54
    //   887: ixor
    //   888: goto -> 760
    //   891: ldc_w 829235403
    //   894: goto -> 887
    //   897: sipush #224
    //   900: goto -> 826
    //   903: swap
    //   904: dup
    //   905: invokevirtual length : ()I
    //   908: swap
    //   909: dup_x2
    //   910: pop
    //   911: goto -> 914
    //   914: dup2
    //   915: goto -> 367
    //   918: bipush #103
    //   920: isub
    //   921: goto -> 469
    //   924: ishl
    //   925: goto -> 1123
    //   928: pop2
    //   929: invokevirtual toString : ()Ljava/lang/String;
    //   932: iconst_0
    //   933: ldc hk
    //   935: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   938: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   941: astore #7
    //   943: iload #4
    //   945: goto -> 1069
    //   948: dup2
    //   949: invokevirtual charAt : (I)C
    //   952: goto -> 775
    //   955: ldc_w 1790413805
    //   958: goto -> 604
    //   961: ldc_w 2103829349
    //   964: goto -> 771
    //   967: getstatic hk.gbv : [Ljava/lang/invoke/MethodHandle;
    //   970: iload #10
    //   972: goto -> 750
    //   975: ishr
    //   976: swap
    //   977: bipush #9
    //   979: goto -> 44
    //   982: ldc_w 1790413805
    //   985: goto -> 1081
    //   988: iand
    //   989: iconst_4
    //   990: goto -> 335
    //   993: iadd
    //   994: goto -> 346
    //   997: ldc_w -1675553768
    //   1000: goto -> 112
    //   1003: ixor
    //   1004: goto -> 653
    //   1007: aload_0
    //   1008: aload #7
    //   1010: aload #5
    //   1012: aload #6
    //   1014: ldc hk
    //   1016: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1019: goto -> 539
    //   1022: dup
    //   1023: goto -> 1337
    //   1026: bipush #47
    //   1028: goto -> 116
    //   1031: aload_0
    //   1032: aload #7
    //   1034: aload #5
    //   1036: aload #6
    //   1038: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1041: goto -> 539
    //   1044: ixor
    //   1045: goto -> 779
    //   1048: bipush #109
    //   1050: goto -> 1291
    //   1053: dup
    //   1054: goto -> 588
    //   1057: sipush #206
    //   1060: goto -> 426
    //   1063: ldc_w 402282748
    //   1066: goto -> 1003
    //   1069: ldc_w 721572435
    //   1072: goto -> 1135
    //   1075: ldc_w 1876541181
    //   1078: goto -> 9
    //   1081: iadd
    //   1082: goto -> 408
    //   1085: ldc_w -1707373576
    //   1088: goto -> 279
    //   1091: sipush #147
    //   1094: iadd
    //   1095: goto -> 1239
    //   1098: aload_3
    //   1099: iconst_4
    //   1100: aaload
    //   1101: checkcast java/lang/Integer
    //   1104: invokevirtual intValue : ()I
    //   1107: istore #10
    //   1109: goto -> 967
    //   1112: ldc_w 2027754371
    //   1115: goto -> 465
    //   1118: iand
    //   1119: iconst_3
    //   1120: goto -> 1263
    //   1123: ior
    //   1124: goto -> 395
    //   1127: imul
    //   1128: goto -> 1333
    //   1131: ixor
    //   1132: goto -> 584
    //   1135: iadd
    //   1136: goto -> 618
    //   1139: dup
    //   1140: dup2_x2
    //   1141: pop2
    //   1142: dup2_x2
    //   1143: dup2_x1
    //   1144: pop2
    //   1145: invokevirtual setCharAt : (IC)V
    //   1148: goto -> 697
    //   1151: if_icmpge -> 928
    //   1154: goto -> 258
    //   1157: ixor
    //   1158: goto -> 292
    //   1161: ixor
    //   1162: goto -> 1227
    //   1165: iadd
    //   1166: goto -> 665
    //   1169: bipush #16
    //   1171: goto -> 701
    //   1174: ldc_w 1422290213
    //   1177: goto -> 808
    //   1180: goto -> 1098
    //   1183: iadd
    //   1184: goto -> 491
    //   1187: ishl
    //   1188: ior
    //   1189: goto -> 511
    //   1192: ldc_w -268435455
    //   1195: ixor
    //   1196: goto -> 1219
    //   1199: ldc_w -483369421
    //   1202: goto -> 363
    //   1205: ishl
    //   1206: goto -> 501
    //   1209: ixor
    //   1210: goto -> 1026
    //   1213: ldc_w 500566804
    //   1216: goto -> 418
    //   1219: iadd
    //   1220: goto -> 1307
    //   1223: isub
    //   1224: goto -> 1174
    //   1227: ldc_w 1840081595
    //   1230: goto -> 487
    //   1233: ldc_w 942117203
    //   1236: goto -> 422
    //   1239: dup
    //   1240: ldc 65408
    //   1242: goto -> 632
    //   1245: iand
    //   1246: goto -> 638
    //   1249: ldc_w 4506290
    //   1252: goto -> 614
    //   1255: isub
    //   1256: goto -> 48
    //   1259: iconst_0
    //   1260: goto -> 349
    //   1263: ishr
    //   1264: swap
    //   1265: bipush #13
    //   1267: goto -> 1359
    //   1270: dup
    //   1271: goto -> 790
    //   1274: swap
    //   1275: iconst_0
    //   1276: ishl
    //   1277: ior
    //   1278: goto -> 1370
    //   1281: ishl
    //   1282: ior
    //   1283: goto -> 707
    //   1286: bipush #11
    //   1288: goto -> 812
    //   1291: isub
    //   1292: goto -> 1057
    //   1295: swap
    //   1296: aastore
    //   1297: goto -> 1352
    //   1300: dup
    //   1301: ldc_w 65520
    //   1304: goto -> 988
    //   1307: goto -> 760
    //   1310: isub
    //   1311: goto -> 373
    //   1314: iconst_0
    //   1315: iand
    //   1316: goto -> 669
    //   1319: ldc_w 233826362
    //   1322: goto -> 642
    //   1325: ishl
    //   1326: goto -> 744
    //   1329: iadd
    //   1330: goto -> 1213
    //   1333: iconst_0
    //   1334: goto -> 152
    //   1337: ldc 65504
    //   1339: goto -> 1245
    //   1342: ldc_w 650129050
    //   1345: goto -> 724
    //   1348: isub
    //   1349: goto -> 1319
    //   1352: aload_2
    //   1353: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1356: goto -> 180
    //   1359: ishl
    //   1360: ior
    //   1361: goto -> 434
    //   1364: ldc_w 1747456367
    //   1367: goto -> 248
    //   1370: dup
    //   1371: ldc 65528
    //   1373: goto -> 1118
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 592
    //   3: pop2
    //   4: invokevirtual toString : ()Ljava/lang/String;
    //   7: astore #5
    //   9: aload_3
    //   10: iconst_2
    //   11: aaload
    //   12: checkcast java/lang/String
    //   15: new java/lang/StringBuilder
    //   18: dup
    //   19: dup2_x1
    //   20: pop2
    //   21: invokespecial <init> : (Ljava/lang/String;)V
    //   24: ldc_w -1801574658
    //   27: goto -> 496
    //   30: bipush #49
    //   32: goto -> 479
    //   35: isub
    //   36: goto -> 78
    //   39: goto -> 1077
    //   42: ixor
    //   43: goto -> 375
    //   46: bipush #84
    //   48: goto -> 649
    //   51: dup
    //   52: goto -> 664
    //   55: pop
    //   56: goto -> 502
    //   59: astore_0
    //   60: new java/lang/invoke/MutableCallSite
    //   63: dup
    //   64: aload_0
    //   65: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   68: areturn
    //   69: i2c
    //   70: goto -> 290
    //   73: bipush #11
    //   75: goto -> 331
    //   78: lookupswitch default -> 1207, 746425176 -> 1218, 1602870349 -> 1120, 1816700679 -> 159, 1844121182 -> 884
    //   120: goto -> 919
    //   123: ldc_w 305018383
    //   126: goto -> 1063
    //   129: isub
    //   130: goto -> 315
    //   133: if_icmpge -> 3
    //   136: goto -> 245
    //   139: i2c
    //   140: goto -> 1181
    //   143: iand
    //   144: goto -> 306
    //   147: isub
    //   148: goto -> 184
    //   151: iadd
    //   152: goto -> 39
    //   155: ixor
    //   156: goto -> 151
    //   159: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   162: goto -> 750
    //   165: pop
    //   166: goto -> 1244
    //   169: bipush #127
    //   171: iadd
    //   172: goto -> 1330
    //   175: isub
    //   176: goto -> 1234
    //   179: bipush #7
    //   181: goto -> 613
    //   184: bipush #65
    //   186: goto -> 1162
    //   189: pop
    //   190: goto -> 1132
    //   193: iadd
    //   194: goto -> 600
    //   197: ishl
    //   198: goto -> 302
    //   201: ldc_w 484572081
    //   204: goto -> 679
    //   207: ishl
    //   208: ior
    //   209: goto -> 216
    //   212: ior
    //   213: goto -> 1101
    //   216: bipush #13
    //   218: ixor
    //   219: goto -> 1088
    //   222: dup2
    //   223: invokevirtual charAt : (I)C
    //   226: goto -> 988
    //   229: iadd
    //   230: goto -> 1005
    //   233: ishl
    //   234: ior
    //   235: goto -> 643
    //   238: ishr
    //   239: swap
    //   240: bipush #10
    //   242: goto -> 197
    //   245: pop
    //   246: goto -> 222
    //   249: ishl
    //   250: goto -> 212
    //   253: dup
    //   254: ldc 65528
    //   256: goto -> 983
    //   259: ldc_w -652540920
    //   262: goto -> 459
    //   265: iconst_0
    //   266: iand
    //   267: goto -> 453
    //   270: ldc_w 305018383
    //   273: goto -> 552
    //   276: bipush #99
    //   278: goto -> 391
    //   281: dup2
    //   282: goto -> 133
    //   285: ishl
    //   286: ior
    //   287: goto -> 852
    //   290: dup
    //   291: dup2_x2
    //   292: pop2
    //   293: dup2_x2
    //   294: dup2_x1
    //   295: pop2
    //   296: invokevirtual setCharAt : (IC)V
    //   299: goto -> 582
    //   302: ior
    //   303: goto -> 73
    //   306: bipush #11
    //   308: goto -> 586
    //   311: iand
    //   312: goto -> 179
    //   315: ldc_w 396283728
    //   318: goto -> 155
    //   321: iadd
    //   322: goto -> 270
    //   325: ldc_w 754558205
    //   328: goto -> 421
    //   331: iadd
    //   332: goto -> 858
    //   335: iand
    //   336: bipush #11
    //   338: goto -> 415
    //   341: iadd
    //   342: goto -> 463
    //   345: ldc_w -1429588964
    //   348: goto -> 578
    //   351: iadd
    //   352: goto -> 595
    //   355: ldc_w 1050695429
    //   358: goto -> 1053
    //   361: dup
    //   362: goto -> 469
    //   365: iand
    //   366: goto -> 687
    //   369: ldc_w -181187700
    //   372: goto -> 1347
    //   375: ldc_w 1172944954
    //   378: goto -> 1316
    //   381: ior
    //   382: goto -> 546
    //   385: ldc_w 526222621
    //   388: goto -> 699
    //   391: isub
    //   392: goto -> 139
    //   395: ishl
    //   396: ior
    //   397: goto -> 169
    //   400: ldc_w 283185584
    //   403: goto -> 774
    //   406: goto -> 1155
    //   409: ldc_w 1785983679
    //   412: goto -> 351
    //   415: ishr
    //   416: swap
    //   417: iconst_5
    //   418: goto -> 285
    //   421: iadd
    //   422: goto -> 1337
    //   425: ldc_w 153087002
    //   428: goto -> 620
    //   431: ishr
    //   432: swap
    //   433: bipush #13
    //   435: goto -> 233
    //   438: dup
    //   439: ifnonnull -> 750
    //   442: goto -> 1224
    //   445: iand
    //   446: goto -> 898
    //   449: isub
    //   450: goto -> 1185
    //   453: bipush #16
    //   455: ishr
    //   456: goto -> 961
    //   459: iand
    //   460: goto -> 560
    //   463: ldc_w 202131638
    //   466: goto -> 995
    //   469: ldc_w 63488
    //   472: goto -> 143
    //   475: ior
    //   476: goto -> 276
    //   479: iadd
    //   480: goto -> 46
    //   483: bipush #120
    //   485: goto -> 147
    //   488: dup2
    //   489: goto -> 1021
    //   492: dup
    //   493: goto -> 516
    //   496: ldc_w -1970392697
    //   499: goto -> 691
    //   502: ldc_w -2100289397
    //   505: goto -> 1265
    //   508: getstatic hk.gbv : [Ljava/lang/invoke/MethodHandle;
    //   511: iload #10
    //   513: goto -> 325
    //   516: ldc 65408
    //   518: goto -> 311
    //   521: sipush #245
    //   524: goto -> 1110
    //   527: ldc_w 64876833
    //   530: goto -> 703
    //   533: isub
    //   534: goto -> 355
    //   537: iadd
    //   538: goto -> 1191
    //   541: ishl
    //   542: ior
    //   543: goto -> 1343
    //   546: sipush #146
    //   549: goto -> 1033
    //   552: isub
    //   553: goto -> 1310
    //   556: iadd
    //   557: goto -> 30
    //   560: swap
    //   561: dup
    //   562: invokevirtual length : ()I
    //   565: swap
    //   566: dup_x2
    //   567: pop
    //   568: goto -> 281
    //   571: dup
    //   572: ldc_w 63488
    //   575: goto -> 1351
    //   578: iadd
    //   579: goto -> 1114
    //   582: pop
    //   583: goto -> 1271
    //   586: ishr
    //   587: swap
    //   588: iconst_5
    //   589: goto -> 670
    //   592: goto -> 825
    //   595: swap
    //   596: aastore
    //   597: goto -> 1155
    //   600: goto -> 898
    //   603: ldc_w 4473250
    //   606: goto -> 445
    //   609: ixor
    //   610: goto -> 951
    //   613: ishr
    //   614: swap
    //   615: bipush #9
    //   617: goto -> 249
    //   620: iadd
    //   621: goto -> 201
    //   624: iconst_0
    //   625: goto -> 868
    //   628: pop
    //   629: goto -> 1071
    //   632: bipush #15
    //   634: goto -> 1173
    //   637: ldc_w 754558205
    //   640: goto -> 537
    //   643: dup
    //   644: ldc 65408
    //   646: goto -> 1041
    //   649: ixor
    //   650: goto -> 361
    //   653: dup2_x2
    //   654: pop2
    //   655: dup2_x2
    //   656: dup2_x1
    //   657: pop2
    //   658: invokevirtual setCharAt : (IC)V
    //   661: goto -> 55
    //   664: ldc_w 65472
    //   667: goto -> 1261
    //   670: ishl
    //   671: goto -> 475
    //   674: bipush #62
    //   676: goto -> 683
    //   679: iadd
    //   680: goto -> 1324
    //   683: isub
    //   684: goto -> 51
    //   687: iconst_1
    //   688: goto -> 1177
    //   691: ishr
    //   692: goto -> 695
    //   695: iconst_0
    //   696: goto -> 915
    //   699: iadd
    //   700: goto -> 1057
    //   703: iadd
    //   704: goto -> 878
    //   707: iadd
    //   708: goto -> 123
    //   711: pop2
    //   712: invokevirtual toString : ()Ljava/lang/String;
    //   715: ldc hk
    //   717: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   720: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   723: invokevirtual returnType : ()Ljava/lang/Class;
    //   726: astore #7
    //   728: aload_0
    //   729: aload #6
    //   731: aload #5
    //   733: aload #7
    //   735: iload #4
    //   737: goto -> 400
    //   740: ishr
    //   741: swap
    //   742: bipush #9
    //   744: goto -> 207
    //   747: goto -> 560
    //   750: iload #11
    //   752: ifeq -> 1011
    //   755: goto -> 406
    //   758: isub
    //   759: goto -> 1126
    //   762: ldc_w 763606433
    //   765: goto -> 1197
    //   768: ldc_w 794843685
    //   771: goto -> 321
    //   774: isub
    //   775: goto -> 1255
    //   778: aaload
    //   779: goto -> 438
    //   782: pop2
    //   783: invokevirtual toString : ()Ljava/lang/String;
    //   786: iconst_0
    //   787: ldc hk
    //   789: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   792: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   795: astore #6
    //   797: aload_3
    //   798: iconst_3
    //   799: aaload
    //   800: checkcast java/lang/String
    //   803: new java/lang/StringBuilder
    //   806: dup
    //   807: dup2_x1
    //   808: pop2
    //   809: invokespecial <init> : (Ljava/lang/String;)V
    //   812: ldc_w -144703585
    //   815: goto -> 345
    //   818: ishr
    //   819: swap
    //   820: bipush #14
    //   822: goto -> 541
    //   825: iconst_0
    //   826: istore #11
    //   828: aload_3
    //   829: iconst_4
    //   830: aaload
    //   831: checkcast java/lang/Integer
    //   834: invokevirtual intValue : ()I
    //   837: istore #10
    //   839: goto -> 508
    //   842: dup2
    //   843: goto -> 1095
    //   846: nop
    //   847: nop
    //   848: nop
    //   849: nop
    //   850: nop
    //   851: athrow
    //   852: bipush #26
    //   854: iadd
    //   855: goto -> 253
    //   858: sipush #248
    //   861: goto -> 609
    //   864: ixor
    //   865: goto -> 1047
    //   868: ior
    //   869: goto -> 259
    //   872: ldc_w 781690833
    //   875: goto -> 890
    //   878: ldc_w 228697802
    //   881: goto -> 533
    //   884: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   887: goto -> 750
    //   890: ixor
    //   891: goto -> 385
    //   894: iadd
    //   895: goto -> 409
    //   898: swap
    //   899: dup
    //   900: invokevirtual length : ()I
    //   903: swap
    //   904: dup_x2
    //   905: pop
    //   906: goto -> 842
    //   909: bipush #96
    //   911: isub
    //   912: goto -> 571
    //   915: ior
    //   916: goto -> 603
    //   919: aload_3
    //   920: iconst_0
    //   921: aaload
    //   922: checkcast java/lang/Integer
    //   925: invokevirtual intValue : ()I
    //   928: istore #4
    //   930: aload_3
    //   931: iconst_1
    //   932: aaload
    //   933: checkcast java/lang/String
    //   936: new java/lang/StringBuilder
    //   939: dup
    //   940: dup2_x1
    //   941: pop2
    //   942: invokespecial <init> : (Ljava/lang/String;)V
    //   945: ldc_w 1320842685
    //   948: goto -> 369
    //   951: sipush #241
    //   954: goto -> 758
    //   957: iadd
    //   958: goto -> 967
    //   961: swap
    //   962: iconst_0
    //   963: ishl
    //   964: goto -> 381
    //   967: ldc_w 781690833
    //   970: goto -> 1251
    //   973: ldc_w 1911426745
    //   976: goto -> 1037
    //   979: iadd
    //   980: goto -> 872
    //   983: iand
    //   984: iconst_3
    //   985: goto -> 431
    //   988: sipush #207
    //   991: iadd
    //   992: goto -> 909
    //   995: isub
    //   996: goto -> 768
    //   999: ldc_w 27062475
    //   1002: goto -> 35
    //   1005: ldc_w 484572081
    //   1008: goto -> 894
    //   1011: dup
    //   1012: getstatic hk.gbv : [Ljava/lang/invoke/MethodHandle;
    //   1015: swap
    //   1016: iload #10
    //   1018: goto -> 637
    //   1021: if_icmpge -> 711
    //   1024: goto -> 165
    //   1027: ldc_w 526222621
    //   1030: goto -> 341
    //   1033: iadd
    //   1034: goto -> 521
    //   1037: iadd
    //   1038: goto -> 527
    //   1041: iand
    //   1042: bipush #7
    //   1044: goto -> 740
    //   1047: ldc_w 1691668710
    //   1050: goto -> 42
    //   1053: isub
    //   1054: goto -> 1228
    //   1057: ldc_w 202131638
    //   1060: goto -> 449
    //   1063: isub
    //   1064: goto -> 425
    //   1067: isub
    //   1068: goto -> 483
    //   1071: ldc_w 680999300
    //   1074: goto -> 1144
    //   1077: swap
    //   1078: dup
    //   1079: invokevirtual length : ()I
    //   1082: swap
    //   1083: dup_x2
    //   1084: pop
    //   1085: goto -> 488
    //   1088: dup
    //   1089: ldc_w 65532
    //   1092: goto -> 1139
    //   1095: if_icmpge -> 782
    //   1098: goto -> 189
    //   1101: bipush #75
    //   1103: goto -> 175
    //   1106: ixor
    //   1107: goto -> 1077
    //   1110: isub
    //   1111: goto -> 492
    //   1114: ldc_w -1574292549
    //   1117: goto -> 1106
    //   1120: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1123: goto -> 750
    //   1126: sipush #152
    //   1129: goto -> 1067
    //   1132: dup2
    //   1133: invokevirtual charAt : (I)C
    //   1136: goto -> 1295
    //   1139: iand
    //   1140: iconst_2
    //   1141: goto -> 818
    //   1144: ldc_w 1171539380
    //   1147: iushr
    //   1148: goto -> 1303
    //   1151: iadd
    //   1152: goto -> 778
    //   1155: aload_2
    //   1156: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1159: goto -> 59
    //   1162: isub
    //   1163: goto -> 632
    //   1166: sipush #178
    //   1169: iadd
    //   1170: goto -> 674
    //   1173: isub
    //   1174: goto -> 69
    //   1177: ior
    //   1178: goto -> 762
    //   1181: dup
    //   1182: goto -> 653
    //   1185: ldc_w 794843685
    //   1188: goto -> 707
    //   1191: ldc_w 418513020
    //   1194: goto -> 957
    //   1197: iand
    //   1198: goto -> 193
    //   1201: ldc_w -1574390331
    //   1204: goto -> 129
    //   1207: new java/lang/UnsupportedOperationException
    //   1210: dup
    //   1211: ldc_w 'Unsupported handle type!'
    //   1214: invokespecial <init> : (Ljava/lang/String;)V
    //   1217: athrow
    //   1218: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1221: goto -> 750
    //   1224: pop
    //   1225: goto -> 120
    //   1228: ldc_w 862650894
    //   1231: goto -> 864
    //   1234: bipush #50
    //   1236: goto -> 556
    //   1239: bipush #6
    //   1241: goto -> 238
    //   1244: dup2
    //   1245: invokevirtual charAt : (I)C
    //   1248: goto -> 1166
    //   1251: ixor
    //   1252: goto -> 1027
    //   1255: ldc_w 1103419702
    //   1258: goto -> 1320
    //   1261: iand
    //   1262: goto -> 1239
    //   1265: ldc_w -262824356
    //   1268: goto -> 365
    //   1271: ldc_w -1178106602
    //   1274: goto -> 1201
    //   1277: dup
    //   1278: dup2_x2
    //   1279: pop2
    //   1280: dup2_x2
    //   1281: dup2_x1
    //   1282: pop2
    //   1283: invokevirtual setCharAt : (IC)V
    //   1286: goto -> 628
    //   1289: ishr
    //   1290: swap
    //   1291: iconst_5
    //   1292: goto -> 395
    //   1295: dup
    //   1296: goto -> 265
    //   1299: iadd
    //   1300: goto -> 747
    //   1303: sipush #648
    //   1306: ixor
    //   1307: goto -> 1299
    //   1310: ldc_w 153087002
    //   1313: goto -> 229
    //   1316: iadd
    //   1317: goto -> 999
    //   1320: iadd
    //   1321: goto -> 973
    //   1324: ldc_w 1785983679
    //   1327: goto -> 1151
    //   1330: dup
    //   1331: ldc_w 63488
    //   1334: goto -> 335
    //   1337: ldc_w 418513020
    //   1340: goto -> 979
    //   1343: i2c
    //   1344: goto -> 1277
    //   1347: iushr
    //   1348: goto -> 624
    //   1351: iand
    //   1352: bipush #11
    //   1354: goto -> 1289
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\hk.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */