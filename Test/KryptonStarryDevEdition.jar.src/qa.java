import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum qa {
  slo, zdr, xoj, npv;
  
  public static final MethodHandle[] oil;
  
  static {
    // Byte code:
    //   0: ldc 717721131
    //   2: ldc 1802315145
    //   4: imul
    //   5: bipush #26
    //   7: ior
    //   8: ldc -2109636161
    //   10: iand
    //   11: anewarray java/lang/invoke/MethodHandle
    //   14: putstatic qa.oil : [Ljava/lang/invoke/MethodHandle;
    //   17: goto -> 41
    //   20: ldc -341475354
    //   22: ldc 650431020
    //   24: iand
    //   25: ldc 579095076
    //   27: ixor
    //   28: ldc 'Ô胔胔Þ胟Ð胖Ü胔'
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   35: checkcast java/lang/StringBuilder
    //   38: goto -> 377
    //   41: goto -> 20
    //   44: pop2
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   50: iconst_1
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   56: checkcast qa
    //   59: putstatic qa.zdr : Lqa;
    //   62: ldc -326276582
    //   64: ldc 1125598693
    //   66: ishr
    //   67: iconst_0
    //   68: ior
    //   69: ldc 33920
    //   71: iand
    //   72: ldc '阉⸉嘉ฉ'
    //   74: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   79: checkcast java/lang/StringBuilder
    //   82: goto -> 85
    //   85: swap
    //   86: ldc -1902588583
    //   88: ldc 1381238820
    //   90: iand
    //   91: ldc 34605060
    //   93: ixor
    //   94: dup2
    //   95: if_icmpge -> 454
    //   98: pop
    //   99: dup2
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   105: bipush #57
    //   107: iadd
    //   108: dup
    //   109: ldc 65504
    //   111: iand
    //   112: iconst_5
    //   113: ishr
    //   114: swap
    //   115: bipush #11
    //   117: ishl
    //   118: ior
    //   119: sipush #206
    //   122: iadd
    //   123: dup
    //   124: ldc 65535
    //   126: iand
    //   127: iconst_0
    //   128: ishr
    //   129: swap
    //   130: bipush #16
    //   132: ishl
    //   133: ior
    //   134: dup
    //   135: ldc 65472
    //   137: iand
    //   138: bipush #6
    //   140: ishr
    //   141: swap
    //   142: bipush #10
    //   144: ishl
    //   145: ior
    //   146: i2c
    //   147: dup
    //   148: dup2_x2
    //   149: pop2
    //   150: dup2_x2
    //   151: dup2_x1
    //   152: pop2
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   158: pop
    //   159: ldc -1104280996
    //   161: dup
    //   162: iadd
    //   163: iconst_1
    //   164: ior
    //   165: ldc -2120052731
    //   167: iand
    //   168: iadd
    //   169: swap
    //   170: goto -> 85
    //   173: pop2
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   179: iconst_3
    //   180: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   185: checkcast qa
    //   188: putstatic qa.npv : Lqa;
    //   191: <illegal opcode> JNT : ()[Lqa;
    //   196: checkcast [Lqa;
    //   199: putstatic qa.kbf : [Lqa;
    //   202: return
    //   203: swap
    //   204: ldc 2099642233
    //   206: ldc 1145809372
    //   208: imul
    //   209: ldc -1631490835
    //   211: ixor
    //   212: dup2
    //   213: if_icmpge -> 44
    //   216: pop
    //   217: dup2
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   223: bipush #59
    //   225: ixor
    //   226: dup
    //   227: ldc 65535
    //   229: iand
    //   230: iconst_0
    //   231: ishr
    //   232: swap
    //   233: bipush #16
    //   235: ishl
    //   236: ior
    //   237: bipush #83
    //   239: isub
    //   240: sipush #191
    //   243: iadd
    //   244: sipush #194
    //   247: ixor
    //   248: i2c
    //   249: dup
    //   250: dup2_x2
    //   251: pop2
    //   252: dup2_x2
    //   253: dup2_x1
    //   254: pop2
    //   255: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   260: pop
    //   261: ldc -1929329901
    //   263: dup
    //   264: iand
    //   265: ldc -1929329902
    //   267: ixor
    //   268: iadd
    //   269: swap
    //   270: goto -> 203
    //   273: swap
    //   274: ldc -749072640
    //   276: dup
    //   277: iand
    //   278: ldc -749072624
    //   280: ixor
    //   281: dup2
    //   282: if_icmpge -> 173
    //   285: pop
    //   286: dup2
    //   287: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   292: sipush #205
    //   295: ixor
    //   296: bipush #92
    //   298: isub
    //   299: bipush #31
    //   301: isub
    //   302: bipush #121
    //   304: ixor
    //   305: sipush #229
    //   308: isub
    //   309: i2c
    //   310: dup
    //   311: dup2_x2
    //   312: pop2
    //   313: dup2_x2
    //   314: dup2_x1
    //   315: pop2
    //   316: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   321: pop
    //   322: ldc 515296568
    //   324: ldc -180174626
    //   326: isub
    //   327: iconst_1
    //   328: ior
    //   329: ldc 1082257541
    //   331: iand
    //   332: iadd
    //   333: swap
    //   334: goto -> 273
    //   337: pop2
    //   338: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   343: iconst_0
    //   344: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   349: checkcast qa
    //   352: putstatic qa.slo : Lqa;
    //   355: ldc 490849923
    //   357: ldc -779815378
    //   359: iushr
    //   360: sipush #29959
    //   363: ixor
    //   364: ldc ', !\\n!  , '
    //   366: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   371: checkcast java/lang/StringBuilder
    //   374: goto -> 203
    //   377: swap
    //   378: ldc 730271969
    //   380: dup
    //   381: iand
    //   382: bipush #8
    //   384: ior
    //   385: ldc -2141140979
    //   387: iand
    //   388: dup2
    //   389: if_icmpge -> 337
    //   392: pop
    //   393: dup2
    //   394: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   399: bipush #91
    //   401: ixor
    //   402: sipush #239
    //   405: ixor
    //   406: dup
    //   407: ldc 32768
    //   409: iand
    //   410: bipush #15
    //   412: ishr
    //   413: swap
    //   414: iconst_1
    //   415: ishl
    //   416: ior
    //   417: sipush #247
    //   420: ixor
    //   421: bipush #115
    //   423: ixor
    //   424: i2c
    //   425: dup
    //   426: dup2_x2
    //   427: pop2
    //   428: dup2_x2
    //   429: dup2_x1
    //   430: pop2
    //   431: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   436: pop
    //   437: ldc 1163443091
    //   439: ldc 1713523060
    //   441: dup2
    //   442: ixor
    //   443: ixor
    //   444: iushr
    //   445: sipush #2218
    //   448: ixor
    //   449: iadd
    //   450: swap
    //   451: goto -> 377
    //   454: pop2
    //   455: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   460: iconst_2
    //   461: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   466: checkcast qa
    //   469: putstatic qa.xoj : Lqa;
    //   472: ldc 1773747993
    //   474: ldc 1019041490
    //   476: dup
    //   477: ixor
    //   478: ishr
    //   479: ldc 1773747993
    //   481: ixor
    //   482: ldc 'ėċăŶĂďűŶŵāĎųűŶăĄ'
    //   484: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   489: checkcast java/lang/StringBuilder
    //   492: goto -> 273
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 431
    //   3: if_icmpge -> 699
    //   6: goto -> 725
    //   9: dup
    //   10: goto -> 745
    //   13: dup
    //   14: ldc 61440
    //   16: goto -> 1186
    //   19: ldc -1827111562
    //   21: goto -> 977
    //   24: ishr
    //   25: swap
    //   26: bipush #13
    //   28: goto -> 86
    //   31: ldc 643617901
    //   33: goto -> 1291
    //   36: iadd
    //   37: goto -> 451
    //   40: isub
    //   41: goto -> 1171
    //   44: ishr
    //   45: swap
    //   46: bipush #16
    //   48: goto -> 489
    //   51: dup2_x2
    //   52: pop2
    //   53: dup2_x2
    //   54: dup2_x1
    //   55: pop2
    //   56: invokevirtual setCharAt : (IC)V
    //   59: goto -> 156
    //   62: bipush #7
    //   64: goto -> 1101
    //   67: imul
    //   68: goto -> 827
    //   71: ishr
    //   72: swap
    //   73: bipush #7
    //   75: goto -> 1142
    //   78: i2c
    //   79: goto -> 729
    //   82: ishl
    //   83: goto -> 1063
    //   86: ishl
    //   87: ior
    //   88: goto -> 1071
    //   91: dup2
    //   92: invokevirtual charAt : (I)C
    //   95: goto -> 212
    //   98: iadd
    //   99: goto -> 457
    //   102: dup2
    //   103: goto -> 3
    //   106: ishl
    //   107: ior
    //   108: goto -> 927
    //   111: iadd
    //   112: goto -> 888
    //   115: ixor
    //   116: goto -> 333
    //   119: pop
    //   120: goto -> 595
    //   123: ldc 375261446
    //   125: goto -> 519
    //   128: i2c
    //   129: goto -> 1049
    //   132: isub
    //   133: goto -> 797
    //   136: iand
    //   137: bipush #16
    //   139: goto -> 1043
    //   142: iadd
    //   143: goto -> 635
    //   146: ldc 2009873940
    //   148: goto -> 440
    //   151: iconst_1
    //   152: ior
    //   153: goto -> 1175
    //   156: pop
    //   157: goto -> 1057
    //   160: astore_0
    //   161: new java/lang/invoke/MutableCallSite
    //   164: dup
    //   165: aload_0
    //   166: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   169: areturn
    //   170: ixor
    //   171: goto -> 31
    //   174: pop
    //   175: goto -> 91
    //   178: isub
    //   179: goto -> 1204
    //   182: ishr
    //   183: swap
    //   184: iconst_1
    //   185: goto -> 106
    //   188: sipush #199
    //   191: ixor
    //   192: goto -> 353
    //   195: ldc 1213131640
    //   197: goto -> 689
    //   200: isub
    //   201: goto -> 1158
    //   204: isub
    //   205: goto -> 272
    //   208: iand
    //   209: goto -> 803
    //   212: sipush #239
    //   215: isub
    //   216: goto -> 992
    //   219: iand
    //   220: iconst_3
    //   221: goto -> 24
    //   224: ixor
    //   225: goto -> 962
    //   228: ldc -1911656622
    //   230: goto -> 755
    //   233: ixor
    //   234: goto -> 263
    //   237: iand
    //   238: bipush #6
    //   240: goto -> 1244
    //   243: ixor
    //   244: goto -> 1023
    //   247: iand
    //   248: bipush #11
    //   250: goto -> 761
    //   253: ldc 1418963576
    //   255: goto -> 1108
    //   258: swap
    //   259: aastore
    //   260: goto -> 820
    //   263: ldc 323692477
    //   265: goto -> 741
    //   268: isub
    //   269: goto -> 693
    //   272: sipush #192
    //   275: goto -> 1027
    //   278: new java/lang/UnsupportedOperationException
    //   281: dup
    //   282: ldc 'Unsupported handle type!'
    //   284: invokespecial <init> : (Ljava/lang/String;)V
    //   287: athrow
    //   288: dup
    //   289: ldc 65520
    //   291: goto -> 922
    //   294: swap
    //   295: dup
    //   296: invokevirtual length : ()I
    //   299: swap
    //   300: dup_x2
    //   301: pop
    //   302: goto -> 1275
    //   305: dup
    //   306: swap
    //   307: imul
    //   308: goto -> 151
    //   311: ldc 375261446
    //   313: goto -> 115
    //   316: iand
    //   317: iconst_0
    //   318: goto -> 44
    //   321: ldc_w 1227167971
    //   324: goto -> 958
    //   327: if_icmpge -> 837
    //   330: goto -> 119
    //   333: ldc_w 1227167971
    //   336: goto -> 36
    //   339: iadd
    //   340: goto -> 1122
    //   343: bipush #97
    //   345: ixor
    //   346: goto -> 897
    //   349: iadd
    //   350: goto -> 1342
    //   353: sipush #134
    //   356: iadd
    //   357: goto -> 1315
    //   360: lookupswitch default -> 278, 61564643 -> 1081, 941100610 -> 1081, 980934162 -> 1327, 1264821952 -> 498, 1411310095 -> 938
    //   412: ldc_w 573166810
    //   415: goto -> 1125
    //   418: ishl
    //   419: ior
    //   420: goto -> 1262
    //   423: swap
    //   424: bipush #11
    //   426: ishl
    //   427: ior
    //   428: goto -> 882
    //   431: goto -> 460
    //   434: ldc_w -1259047857
    //   437: goto -> 67
    //   440: isub
    //   441: goto -> 1017
    //   444: dup
    //   445: ldc_w 65024
    //   448: goto -> 1037
    //   451: ldc_w 593850796
    //   454: goto -> 981
    //   457: goto -> 803
    //   460: aload_3
    //   461: iconst_4
    //   462: aaload
    //   463: checkcast java/lang/Integer
    //   466: invokevirtual intValue : ()I
    //   469: istore #10
    //   471: goto -> 914
    //   474: iadd
    //   475: goto -> 902
    //   478: swap
    //   479: dup
    //   480: invokevirtual length : ()I
    //   483: swap
    //   484: dup_x2
    //   485: pop
    //   486: goto -> 767
    //   489: ishl
    //   490: ior
    //   491: goto -> 188
    //   494: pop
    //   495: goto -> 1198
    //   498: aload_0
    //   499: aload #7
    //   501: aload #5
    //   503: aload #6
    //   505: ldc qa
    //   507: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   510: goto -> 997
    //   513: ldc_w -595968696
    //   516: goto -> 1311
    //   519: ixor
    //   520: goto -> 321
    //   523: ldc 65504
    //   525: iand
    //   526: goto -> 1129
    //   529: iadd
    //   530: goto -> 894
    //   533: isub
    //   534: goto -> 146
    //   537: iadd
    //   538: goto -> 646
    //   541: aload_3
    //   542: iconst_0
    //   543: aaload
    //   544: checkcast java/lang/Integer
    //   547: invokevirtual intValue : ()I
    //   550: istore #4
    //   552: aload_3
    //   553: iconst_1
    //   554: aaload
    //   555: checkcast java/lang/String
    //   558: new java/lang/StringBuilder
    //   561: dup
    //   562: dup2_x1
    //   563: pop2
    //   564: invokespecial <init> : (Ljava/lang/String;)V
    //   567: ldc_w 1331839038
    //   570: goto -> 19
    //   573: iand
    //   574: bipush #13
    //   576: goto -> 908
    //   579: dup
    //   580: dup2_x2
    //   581: pop2
    //   582: dup2_x2
    //   583: dup2_x1
    //   584: pop2
    //   585: invokevirtual setCharAt : (IC)V
    //   588: goto -> 675
    //   591: iadd
    //   592: goto -> 967
    //   595: dup2
    //   596: invokevirtual charAt : (I)C
    //   599: goto -> 685
    //   602: ishl
    //   603: ior
    //   604: goto -> 679
    //   607: ishr
    //   608: swap
    //   609: iconst_4
    //   610: goto -> 602
    //   613: ldc_w 1307936978
    //   616: goto -> 1134
    //   619: ldc 2009873940
    //   621: goto -> 671
    //   624: ishl
    //   625: ior
    //   626: goto -> 1268
    //   629: ldc_w 565889345
    //   632: goto -> 1053
    //   635: sipush #231
    //   638: goto -> 872
    //   641: ishl
    //   642: ior
    //   643: goto -> 1256
    //   646: ldc_w 1038176448
    //   649: goto -> 200
    //   652: if_icmpge -> 1210
    //   655: goto -> 174
    //   658: ishl
    //   659: ior
    //   660: goto -> 444
    //   663: ixor
    //   664: goto -> 831
    //   667: ior
    //   668: goto -> 876
    //   671: isub
    //   672: goto -> 613
    //   675: pop
    //   676: goto -> 228
    //   679: dup
    //   680: ldc 32768
    //   682: goto -> 780
    //   685: dup
    //   686: goto -> 523
    //   689: ixor
    //   690: goto -> 311
    //   693: ldc_w 1335884922
    //   696: goto -> 178
    //   699: pop2
    //   700: invokevirtual toString : ()Ljava/lang/String;
    //   703: iconst_0
    //   704: ldc qa
    //   706: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   709: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   712: astore #7
    //   714: iload #4
    //   716: goto -> 791
    //   719: dup2
    //   720: ishr
    //   721: ishl
    //   722: goto -> 776
    //   725: pop
    //   726: goto -> 1300
    //   729: dup
    //   730: dup2_x2
    //   731: pop2
    //   732: dup2_x2
    //   733: dup2_x1
    //   734: pop2
    //   735: invokevirtual setCharAt : (IC)V
    //   738: goto -> 494
    //   741: isub
    //   742: goto -> 258
    //   745: ldc_w 65408
    //   748: goto -> 1138
    //   751: isub
    //   752: goto -> 9
    //   755: ldc_w -578566032
    //   758: goto -> 474
    //   761: ishr
    //   762: swap
    //   763: iconst_5
    //   764: goto -> 418
    //   767: dup2
    //   768: goto -> 652
    //   771: bipush #98
    //   773: goto -> 1355
    //   776: imul
    //   777: goto -> 1067
    //   780: iand
    //   781: bipush #15
    //   783: goto -> 182
    //   786: ishl
    //   787: ior
    //   788: goto -> 1164
    //   791: ldc_w 751311151
    //   794: goto -> 132
    //   797: ldc_w 380864870
    //   800: goto -> 268
    //   803: swap
    //   804: dup
    //   805: invokevirtual length : ()I
    //   808: swap
    //   809: dup_x2
    //   810: pop
    //   811: goto -> 102
    //   814: iand
    //   815: bipush #15
    //   817: goto -> 1112
    //   820: aload_2
    //   821: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   824: goto -> 160
    //   827: iconst_0
    //   828: goto -> 667
    //   831: ldc_w 1973986224
    //   834: goto -> 934
    //   837: pop2
    //   838: invokevirtual toString : ()Ljava/lang/String;
    //   841: ldc qa
    //   843: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   846: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   849: astore #6
    //   851: aload_3
    //   852: iconst_3
    //   853: aaload
    //   854: checkcast java/lang/String
    //   857: new java/lang/StringBuilder
    //   860: dup
    //   861: dup2_x1
    //   862: pop2
    //   863: invokespecial <init> : (Ljava/lang/String;)V
    //   866: ldc_w 1482473999
    //   869: goto -> 434
    //   872: iadd
    //   873: goto -> 771
    //   876: ldc_w 16843036
    //   879: goto -> 208
    //   882: dup
    //   883: ldc 32768
    //   885: goto -> 814
    //   888: ldc_w 565889345
    //   891: goto -> 170
    //   894: goto -> 478
    //   897: bipush #25
    //   899: goto -> 224
    //   902: ldc_w 1804744643
    //   905: goto -> 1182
    //   908: ishr
    //   909: swap
    //   910: iconst_3
    //   911: goto -> 624
    //   914: getstatic qa.oil : [Ljava/lang/invoke/MethodHandle;
    //   917: iload #10
    //   919: goto -> 972
    //   922: iand
    //   923: iconst_4
    //   924: goto -> 951
    //   927: dup
    //   928: ldc_w 57344
    //   931: goto -> 573
    //   934: isub
    //   935: goto -> 360
    //   938: aload_0
    //   939: aload #7
    //   941: aload #5
    //   943: aload #6
    //   945: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   948: goto -> 997
    //   951: ishr
    //   952: swap
    //   953: bipush #12
    //   955: goto -> 786
    //   958: iadd
    //   959: goto -> 1192
    //   962: bipush #18
    //   964: goto -> 204
    //   967: ldc 1213131640
    //   969: goto -> 1013
    //   972: ldc 1418963576
    //   974: goto -> 111
    //   977: ixor
    //   978: goto -> 513
    //   981: isub
    //   982: goto -> 619
    //   985: ldc_w 99081525
    //   988: ixor
    //   989: goto -> 1147
    //   992: dup
    //   993: iconst_0
    //   994: goto -> 136
    //   997: dup
    //   998: getstatic qa.oil : [Ljava/lang/invoke/MethodHandle;
    //   1001: swap
    //   1002: iload #10
    //   1004: goto -> 253
    //   1007: sipush #154
    //   1010: goto -> 751
    //   1013: ixor
    //   1014: goto -> 123
    //   1017: ldc_w 1307936978
    //   1020: goto -> 233
    //   1023: i2c
    //   1024: goto -> 579
    //   1027: ixor
    //   1028: goto -> 1007
    //   1031: sipush #204
    //   1034: goto -> 243
    //   1037: iand
    //   1038: bipush #9
    //   1040: goto -> 71
    //   1043: ishr
    //   1044: swap
    //   1045: iconst_0
    //   1046: goto -> 1295
    //   1049: dup
    //   1050: goto -> 51
    //   1053: ixor
    //   1054: goto -> 1279
    //   1057: ldc_w -1695052541
    //   1060: goto -> 985
    //   1063: ior
    //   1064: goto -> 1077
    //   1067: iconst_0
    //   1068: goto -> 1307
    //   1071: bipush #64
    //   1073: iadd
    //   1074: goto -> 1237
    //   1077: iconst_3
    //   1078: goto -> 142
    //   1081: aload_0
    //   1082: aload #7
    //   1084: aload #5
    //   1086: aload #6
    //   1088: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1091: goto -> 997
    //   1094: dup
    //   1095: ifnonnull -> 997
    //   1098: goto -> 1338
    //   1101: ishr
    //   1102: swap
    //   1103: bipush #9
    //   1105: goto -> 82
    //   1108: iadd
    //   1109: goto -> 629
    //   1112: ishr
    //   1113: swap
    //   1114: iconst_1
    //   1115: goto -> 641
    //   1118: iadd
    //   1119: goto -> 412
    //   1122: goto -> 294
    //   1125: ixor
    //   1126: goto -> 1321
    //   1129: iconst_5
    //   1130: ishr
    //   1131: goto -> 423
    //   1134: ixor
    //   1135: goto -> 1251
    //   1138: iand
    //   1139: goto -> 62
    //   1142: ishl
    //   1143: ior
    //   1144: goto -> 288
    //   1147: ldc_w -1626320841
    //   1150: ixor
    //   1151: goto -> 339
    //   1154: dup
    //   1155: goto -> 719
    //   1158: ldc_w 1452691999
    //   1161: goto -> 1118
    //   1164: dup
    //   1165: ldc_w 63488
    //   1168: goto -> 247
    //   1171: aaload
    //   1172: goto -> 1094
    //   1175: ldc_w 338198543
    //   1178: iand
    //   1179: goto -> 529
    //   1182: ixor
    //   1183: goto -> 98
    //   1186: iand
    //   1187: bipush #12
    //   1189: goto -> 607
    //   1192: ldc_w 593850796
    //   1195: goto -> 533
    //   1198: ldc_w 544023316
    //   1201: goto -> 305
    //   1204: ldc_w 1080749965
    //   1207: goto -> 349
    //   1210: pop2
    //   1211: invokevirtual toString : ()Ljava/lang/String;
    //   1214: astore #5
    //   1216: aload_3
    //   1217: iconst_2
    //   1218: aaload
    //   1219: checkcast java/lang/String
    //   1222: new java/lang/StringBuilder
    //   1225: dup
    //   1226: dup2_x1
    //   1227: pop2
    //   1228: invokespecial <init> : (Ljava/lang/String;)V
    //   1231: ldc_w 2140735672
    //   1234: goto -> 1154
    //   1237: sipush #189
    //   1240: iadd
    //   1241: goto -> 78
    //   1244: ishr
    //   1245: swap
    //   1246: bipush #10
    //   1248: goto -> 658
    //   1251: ldc 323692477
    //   1253: goto -> 40
    //   1256: dup
    //   1257: ldc 65472
    //   1259: goto -> 237
    //   1262: dup
    //   1263: ldc 65535
    //   1265: goto -> 316
    //   1268: sipush #196
    //   1271: iadd
    //   1272: goto -> 1284
    //   1275: dup2
    //   1276: goto -> 327
    //   1279: ldc 643617901
    //   1281: goto -> 591
    //   1284: dup
    //   1285: ldc_w 65528
    //   1288: goto -> 219
    //   1291: iadd
    //   1292: goto -> 195
    //   1295: ishl
    //   1296: ior
    //   1297: goto -> 1348
    //   1300: dup2
    //   1301: invokevirtual charAt : (I)C
    //   1304: goto -> 343
    //   1307: ixor
    //   1308: goto -> 294
    //   1311: ixor
    //   1312: goto -> 478
    //   1315: bipush #116
    //   1317: iadd
    //   1318: goto -> 128
    //   1321: ldc_w 2133075234
    //   1324: goto -> 663
    //   1327: aload_0
    //   1328: aload #7
    //   1330: aload #6
    //   1332: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1335: goto -> 997
    //   1338: pop
    //   1339: goto -> 541
    //   1342: ldc_w 741386757
    //   1345: goto -> 537
    //   1348: sipush #236
    //   1351: ixor
    //   1352: goto -> 13
    //   1355: iadd
    //   1356: goto -> 1031
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 171
    //   3: iconst_3
    //   4: goto -> 671
    //   7: ishr
    //   8: swap
    //   9: bipush #10
    //   11: goto -> 829
    //   14: ishl
    //   15: ior
    //   16: goto -> 134
    //   19: ixor
    //   20: goto -> 1229
    //   23: isub
    //   24: goto -> 1169
    //   27: ldc_w 785601187
    //   30: ishl
    //   31: goto -> 818
    //   34: sipush #224
    //   37: iadd
    //   38: goto -> 578
    //   41: ldc_w 1899399721
    //   44: goto -> 415
    //   47: goto -> 753
    //   50: nop
    //   51: nop
    //   52: nop
    //   53: nop
    //   54: nop
    //   55: athrow
    //   56: ldc_w 761532967
    //   59: goto -> 839
    //   62: dup
    //   63: ifnonnull -> 887
    //   66: goto -> 1396
    //   69: iand
    //   70: bipush #13
    //   72: goto -> 1189
    //   75: pop2
    //   76: invokevirtual toString : ()Ljava/lang/String;
    //   79: ldc qa
    //   81: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   84: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   87: invokevirtual returnType : ()Ljava/lang/Class;
    //   90: astore #7
    //   92: aload_0
    //   93: aload #6
    //   95: aload #5
    //   97: aload #7
    //   99: iload #4
    //   101: goto -> 708
    //   104: iadd
    //   105: goto -> 56
    //   108: iand
    //   109: bipush #15
    //   111: goto -> 146
    //   114: iand
    //   115: goto -> 794
    //   118: iand
    //   119: bipush #15
    //   121: goto -> 140
    //   124: isub
    //   125: goto -> 369
    //   128: if_icmpge -> 75
    //   131: goto -> 1136
    //   134: dup
    //   135: ldc 32768
    //   137: goto -> 108
    //   140: ishr
    //   141: swap
    //   142: iconst_1
    //   143: goto -> 14
    //   146: ishr
    //   147: swap
    //   148: iconst_1
    //   149: goto -> 484
    //   152: ldc_w 1838621801
    //   155: goto -> 1117
    //   158: dup
    //   159: iconst_0
    //   160: goto -> 913
    //   163: ishl
    //   164: goto -> 1205
    //   167: iadd
    //   168: goto -> 291
    //   171: goto -> 542
    //   174: sipush #152
    //   177: goto -> 1286
    //   180: iadd
    //   181: goto -> 643
    //   184: iadd
    //   185: goto -> 695
    //   188: iand
    //   189: goto -> 862
    //   192: if_icmpge -> 1235
    //   195: goto -> 354
    //   198: goto -> 990
    //   201: ixor
    //   202: goto -> 252
    //   205: dup
    //   206: goto -> 395
    //   209: dup
    //   210: ldc 32768
    //   212: goto -> 118
    //   215: ldc_w 297772836
    //   218: goto -> 1161
    //   221: ldc 65472
    //   223: goto -> 980
    //   226: ldc_w -1377339474
    //   229: goto -> 271
    //   232: iadd
    //   233: goto -> 1348
    //   236: ior
    //   237: goto -> 770
    //   240: ldc_w 1841622183
    //   243: goto -> 899
    //   246: ldc_w 1444906552
    //   249: goto -> 232
    //   252: dup
    //   253: goto -> 764
    //   256: aload_2
    //   257: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   260: goto -> 784
    //   263: ixor
    //   264: goto -> 310
    //   267: iadd
    //   268: goto -> 281
    //   271: iand
    //   272: goto -> 718
    //   275: ldc_w 1899399721
    //   278: goto -> 180
    //   281: ldc_w 1982434053
    //   284: goto -> 332
    //   287: isub
    //   288: goto -> 1022
    //   291: dup
    //   292: goto -> 833
    //   295: isub
    //   296: goto -> 919
    //   299: dup2_x2
    //   300: pop2
    //   301: dup2_x2
    //   302: dup2_x1
    //   303: pop2
    //   304: invokevirtual setCharAt : (IC)V
    //   307: goto -> 588
    //   310: ldc_w 1402286822
    //   313: goto -> 19
    //   316: iadd
    //   317: goto -> 934
    //   320: ldc_w 1402286822
    //   323: goto -> 344
    //   326: ldc_w 79109781
    //   329: goto -> 1209
    //   332: isub
    //   333: goto -> 582
    //   336: iadd
    //   337: goto -> 984
    //   340: ixor
    //   341: goto -> 649
    //   344: ixor
    //   345: goto -> 567
    //   348: bipush #27
    //   350: iadd
    //   351: goto -> 1063
    //   354: pop
    //   355: goto -> 684
    //   358: bipush #95
    //   360: goto -> 201
    //   363: ldc_w 1885042517
    //   366: goto -> 423
    //   369: bipush #45
    //   371: goto -> 167
    //   374: swap
    //   375: dup
    //   376: invokevirtual length : ()I
    //   379: swap
    //   380: dup_x2
    //   381: pop
    //   382: goto -> 858
    //   385: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   388: goto -> 887
    //   391: iadd
    //   392: goto -> 1045
    //   395: ldc 65472
    //   397: goto -> 188
    //   400: dup2
    //   401: invokevirtual charAt : (I)C
    //   404: goto -> 1103
    //   407: ixor
    //   408: goto -> 1266
    //   411: dup
    //   412: goto -> 221
    //   415: iadd
    //   416: goto -> 678
    //   419: ior
    //   420: goto -> 1076
    //   423: ixor
    //   424: goto -> 1307
    //   427: iand
    //   428: goto -> 374
    //   431: sipush #189
    //   434: goto -> 895
    //   437: iand
    //   438: goto -> 1092
    //   441: bipush #37
    //   443: ixor
    //   444: goto -> 1111
    //   447: i2c
    //   448: goto -> 1274
    //   451: ldc_w -800366320
    //   454: goto -> 437
    //   457: dup2
    //   458: invokevirtual charAt : (I)C
    //   461: goto -> 34
    //   464: ldc 65520
    //   466: iand
    //   467: goto -> 1358
    //   470: isub
    //   471: goto -> 411
    //   474: new java/lang/UnsupportedOperationException
    //   477: dup
    //   478: ldc 'Unsupported handle type!'
    //   480: invokespecial <init> : (Ljava/lang/String;)V
    //   483: athrow
    //   484: ishl
    //   485: ior
    //   486: goto -> 1213
    //   489: ldc_w 1841622183
    //   492: goto -> 104
    //   495: lookupswitch default -> 474, 611879170 -> 1144, 1319117993 -> 1335, 1411406118 -> 385, 1937036991 -> 1379
    //   536: ldc_w -1377659287
    //   539: goto -> 883
    //   542: iconst_0
    //   543: istore #11
    //   545: aload_3
    //   546: iconst_4
    //   547: aaload
    //   548: checkcast java/lang/Integer
    //   551: invokevirtual intValue : ()I
    //   554: istore #10
    //   556: goto -> 659
    //   559: ixor
    //   560: goto -> 320
    //   563: iushr
    //   564: goto -> 573
    //   567: ldc_w 1075646586
    //   570: goto -> 1375
    //   573: bipush #99
    //   575: goto -> 340
    //   578: dup
    //   579: goto -> 1040
    //   582: ldc_w 99114747
    //   585: goto -> 1195
    //   588: pop
    //   589: goto -> 843
    //   592: iand
    //   593: iconst_4
    //   594: goto -> 1069
    //   597: sipush #237
    //   600: goto -> 903
    //   603: dup
    //   604: goto -> 299
    //   607: i2c
    //   608: goto -> 603
    //   611: sipush #140
    //   614: ixor
    //   615: goto -> 209
    //   618: isub
    //   619: goto -> 489
    //   622: dup
    //   623: ldc_w 57344
    //   626: goto -> 69
    //   629: ishl
    //   630: ior
    //   631: goto -> 611
    //   634: sipush #234
    //   637: goto -> 1219
    //   640: goto -> 1092
    //   643: ldc_w 915474582
    //   646: goto -> 1296
    //   649: iadd
    //   650: goto -> 640
    //   653: ldc_w -1788576778
    //   656: goto -> 27
    //   659: getstatic qa.oil : [Ljava/lang/invoke/MethodHandle;
    //   662: iload #10
    //   664: goto -> 275
    //   667: pop
    //   668: goto -> 400
    //   671: ishr
    //   672: swap
    //   673: bipush #13
    //   675: goto -> 780
    //   678: ldc_w 915474582
    //   681: goto -> 184
    //   684: dup2
    //   685: invokevirtual charAt : (I)C
    //   688: goto -> 348
    //   691: ior
    //   692: goto -> 634
    //   695: ldc_w 953461294
    //   698: goto -> 559
    //   701: ishr
    //   702: swap
    //   703: bipush #6
    //   705: goto -> 163
    //   708: ldc_w 2146457047
    //   711: goto -> 1270
    //   714: ior
    //   715: goto -> 607
    //   718: ldc_w -1522437330
    //   721: goto -> 814
    //   724: ldc_w 761532967
    //   727: goto -> 391
    //   730: ior
    //   731: goto -> 174
    //   734: isub
    //   735: goto -> 747
    //   738: ishl
    //   739: ior
    //   740: goto -> 441
    //   743: iconst_4
    //   744: goto -> 1300
    //   747: sipush #154
    //   750: goto -> 23
    //   753: swap
    //   754: dup
    //   755: invokevirtual length : ()I
    //   758: swap
    //   759: dup_x2
    //   760: pop
    //   761: goto -> 1030
    //   764: ldc_w 64512
    //   767: goto -> 1140
    //   770: ldc_w 1930122230
    //   773: goto -> 427
    //   776: ishl
    //   777: goto -> 691
    //   780: ishl
    //   781: goto -> 730
    //   784: astore_0
    //   785: new java/lang/invoke/MutableCallSite
    //   788: dup
    //   789: aload_0
    //   790: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   793: areturn
    //   794: iconst_1
    //   795: goto -> 419
    //   798: swap
    //   799: bipush #12
    //   801: ishl
    //   802: goto -> 1051
    //   805: bipush #10
    //   807: goto -> 701
    //   810: ishl
    //   811: goto -> 976
    //   814: ixor
    //   815: goto -> 753
    //   818: ldc_w -1423712335
    //   821: ixor
    //   822: goto -> 1319
    //   825: iand
    //   826: goto -> 1126
    //   829: ishl
    //   830: goto -> 714
    //   833: ldc_w 65528
    //   836: goto -> 1331
    //   839: iadd
    //   840: goto -> 152
    //   843: ldc_w -999729313
    //   846: goto -> 1313
    //   849: ixor
    //   850: goto -> 1082
    //   853: bipush #93
    //   855: goto -> 407
    //   858: dup2
    //   859: goto -> 1034
    //   862: bipush #6
    //   864: goto -> 7
    //   867: ldc_w 1784567991
    //   870: goto -> 563
    //   873: dup
    //   874: getstatic qa.oil : [Ljava/lang/invoke/MethodHandle;
    //   877: swap
    //   878: iload #10
    //   880: goto -> 41
    //   883: iand
    //   884: goto -> 1088
    //   887: iload #11
    //   889: ifeq -> 873
    //   892: goto -> 1027
    //   895: ixor
    //   896: goto -> 853
    //   899: iadd
    //   900: goto -> 724
    //   903: isub
    //   904: goto -> 1183
    //   907: ldc_w 1941165451
    //   910: goto -> 287
    //   913: iand
    //   914: bipush #16
    //   916: goto -> 1223
    //   919: aaload
    //   920: goto -> 62
    //   923: ishr
    //   924: swap
    //   925: bipush #10
    //   927: goto -> 930
    //   930: ishl
    //   931: goto -> 1327
    //   934: ldc_w 297772836
    //   937: goto -> 618
    //   940: pop2
    //   941: invokevirtual toString : ()Ljava/lang/String;
    //   944: iconst_0
    //   945: ldc qa
    //   947: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   950: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   953: astore #6
    //   955: aload_3
    //   956: iconst_3
    //   957: aaload
    //   958: checkcast java/lang/String
    //   961: new java/lang/StringBuilder
    //   964: dup
    //   965: dup2_x1
    //   966: pop2
    //   967: invokespecial <init> : (Ljava/lang/String;)V
    //   970: ldc_w 816163584
    //   973: goto -> 536
    //   976: iconst_0
    //   977: goto -> 236
    //   980: iand
    //   981: goto -> 1156
    //   984: ldc_w 8241208
    //   987: goto -> 267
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
    //   1016: ldc_w -180227217
    //   1019: goto -> 226
    //   1022: swap
    //   1023: aastore
    //   1024: goto -> 256
    //   1027: goto -> 256
    //   1030: dup2
    //   1031: goto -> 192
    //   1034: if_icmpge -> 940
    //   1037: goto -> 667
    //   1040: ldc 65520
    //   1042: goto -> 1344
    //   1045: ldc_w 1838621801
    //   1048: goto -> 1354
    //   1051: ior
    //   1052: goto -> 1174
    //   1055: dup2
    //   1056: goto -> 128
    //   1059: pop
    //   1060: goto -> 653
    //   1063: dup
    //   1064: ldc 65520
    //   1066: goto -> 592
    //   1069: ishr
    //   1070: swap
    //   1071: bipush #12
    //   1073: goto -> 1385
    //   1076: ldc_w -1467702399
    //   1079: goto -> 825
    //   1082: ldc_w 1472887207
    //   1085: goto -> 336
    //   1088: iconst_0
    //   1089: goto -> 1323
    //   1092: swap
    //   1093: dup
    //   1094: invokevirtual length : ()I
    //   1097: swap
    //   1098: dup_x2
    //   1099: pop
    //   1100: goto -> 1055
    //   1103: dup
    //   1104: goto -> 464
    //   1107: isub
    //   1108: goto -> 597
    //   1111: bipush #8
    //   1113: iadd
    //   1114: goto -> 622
    //   1117: ixor
    //   1118: goto -> 1199
    //   1121: bipush #121
    //   1123: goto -> 734
    //   1126: iadd
    //   1127: goto -> 1341
    //   1130: ldc_w 824593805
    //   1133: goto -> 867
    //   1136: pop
    //   1137: goto -> 457
    //   1140: iand
    //   1141: goto -> 805
    //   1144: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1147: goto -> 887
    //   1150: ldc_w -2019765185
    //   1153: goto -> 810
    //   1156: bipush #6
    //   1158: goto -> 923
    //   1161: isub
    //   1162: goto -> 240
    //   1165: ixor
    //   1166: goto -> 358
    //   1169: bipush #81
    //   1171: goto -> 1165
    //   1174: bipush #98
    //   1176: goto -> 1107
    //   1179: ixor
    //   1180: goto -> 246
    //   1183: sipush #248
    //   1186: goto -> 124
    //   1189: ishr
    //   1190: swap
    //   1191: iconst_3
    //   1192: goto -> 629
    //   1195: iadd
    //   1196: goto -> 326
    //   1199: ldc_w 1941165451
    //   1202: goto -> 295
    //   1205: ior
    //   1206: goto -> 431
    //   1209: ixor
    //   1210: goto -> 495
    //   1213: bipush #80
    //   1215: iadd
    //   1216: goto -> 447
    //   1219: iadd
    //   1220: goto -> 1121
    //   1223: ishr
    //   1224: swap
    //   1225: iconst_0
    //   1226: goto -> 738
    //   1229: ldc_w 1075646586
    //   1232: goto -> 316
    //   1235: pop2
    //   1236: invokevirtual toString : ()Ljava/lang/String;
    //   1239: astore #5
    //   1241: aload_3
    //   1242: iconst_2
    //   1243: aaload
    //   1244: checkcast java/lang/String
    //   1247: new java/lang/StringBuilder
    //   1250: dup
    //   1251: dup2_x1
    //   1252: pop2
    //   1253: invokespecial <init> : (Ljava/lang/String;)V
    //   1256: ldc_w -504305051
    //   1259: goto -> 1150
    //   1262: pop
    //   1263: goto -> 1130
    //   1266: i2c
    //   1267: goto -> 1363
    //   1270: isub
    //   1271: goto -> 363
    //   1274: dup
    //   1275: dup2_x2
    //   1276: pop2
    //   1277: dup2_x2
    //   1278: dup2_x1
    //   1279: pop2
    //   1280: invokevirtual setCharAt : (IC)V
    //   1283: goto -> 1059
    //   1286: iadd
    //   1287: goto -> 1390
    //   1290: ldc_w 953461294
    //   1293: goto -> 263
    //   1296: iadd
    //   1297: goto -> 1290
    //   1300: ishr
    //   1301: swap
    //   1302: bipush #12
    //   1304: goto -> 776
    //   1307: ldc_w 983866078
    //   1310: goto -> 1179
    //   1313: ldc_w 119430285
    //   1316: goto -> 114
    //   1319: iadd
    //   1320: goto -> 47
    //   1323: ior
    //   1324: goto -> 451
    //   1327: ior
    //   1328: goto -> 205
    //   1331: iand
    //   1332: goto -> 3
    //   1335: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1338: goto -> 887
    //   1341: goto -> 374
    //   1344: iand
    //   1345: goto -> 743
    //   1348: ldc_w 615553409
    //   1351: goto -> 849
    //   1354: ixor
    //   1355: goto -> 907
    //   1358: iconst_4
    //   1359: ishr
    //   1360: goto -> 798
    //   1363: dup
    //   1364: dup2_x2
    //   1365: pop2
    //   1366: dup2_x2
    //   1367: dup2_x1
    //   1368: pop2
    //   1369: invokevirtual setCharAt : (IC)V
    //   1372: goto -> 1262
    //   1375: iadd
    //   1376: goto -> 215
    //   1379: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1382: goto -> 887
    //   1385: ishl
    //   1386: ior
    //   1387: goto -> 158
    //   1390: sipush #198
    //   1393: goto -> 470
    //   1396: pop
    //   1397: goto -> 198
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\qa.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */