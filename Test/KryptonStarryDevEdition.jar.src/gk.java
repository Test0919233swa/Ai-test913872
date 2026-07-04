import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum gk {
  hja, yck;
  
  public static final MethodHandle[] wfl;
  
  static {
    // Byte code:
    //   0: ldc 980311248
    //   2: ldc -332852692
    //   4: iushr
    //   5: bipush #14
    //   7: ior
    //   8: ldc 961828895
    //   10: iand
    //   11: anewarray java/lang/invoke/MethodHandle
    //   14: putstatic gk.wfl : [Ljava/lang/invoke/MethodHandle;
    //   17: goto -> 209
    //   20: pop2
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   26: iconst_0
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   32: checkcast gk
    //   35: putstatic gk.hja : Lgk;
    //   38: ldc -536305404
    //   40: ldc -203572920
    //   42: dup2
    //   43: iand
    //   44: isub
    //   45: imul
    //   46: iconst_0
    //   47: ior
    //   48: ldc 35934411
    //   50: iand
    //   51: ldc 'ꡳ桳꡷ꡳ'
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   58: checkcast java/lang/StringBuilder
    //   61: goto -> 64
    //   64: swap
    //   65: ldc -379681402
    //   67: dup
    //   68: ishr
    //   69: ldc -5932528
    //   71: ixor
    //   72: dup2
    //   73: if_icmpge -> 158
    //   76: pop
    //   77: dup2
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   83: dup
    //   84: ldc 65024
    //   86: iand
    //   87: bipush #9
    //   89: ishr
    //   90: swap
    //   91: bipush #7
    //   93: ishl
    //   94: ior
    //   95: dup
    //   96: ldc 61440
    //   98: iand
    //   99: bipush #12
    //   101: ishr
    //   102: swap
    //   103: iconst_4
    //   104: ishl
    //   105: ior
    //   106: sipush #189
    //   109: iadd
    //   110: dup
    //   111: iconst_0
    //   112: iand
    //   113: bipush #16
    //   115: ishr
    //   116: swap
    //   117: iconst_0
    //   118: ishl
    //   119: ior
    //   120: dup
    //   121: ldc 65024
    //   123: iand
    //   124: bipush #9
    //   126: ishr
    //   127: swap
    //   128: bipush #7
    //   130: ishl
    //   131: ior
    //   132: i2c
    //   133: dup
    //   134: dup2_x2
    //   135: pop2
    //   136: dup2_x2
    //   137: dup2_x1
    //   138: pop2
    //   139: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   144: pop
    //   145: ldc 965166033
    //   147: ldc 1125298363
    //   149: iand
    //   150: ldc 16908432
    //   152: ixor
    //   153: iadd
    //   154: swap
    //   155: goto -> 64
    //   158: pop2
    //   159: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   164: iconst_1
    //   165: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   170: checkcast gk
    //   173: putstatic gk.yck : Lgk;
    //   176: <illegal opcode> JNT : ()[Lgk;
    //   181: checkcast [Lgk;
    //   184: putstatic gk.yua : [Lgk;
    //   187: return
    //   188: ldc 284434737
    //   190: ldc 894753465
    //   192: iadd
    //   193: ldc 1179188202
    //   195: ixor
    //   196: ldc '舻頻긻舻눻꘻'
    //   198: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   203: checkcast java/lang/StringBuilder
    //   206: goto -> 212
    //   209: goto -> 188
    //   212: swap
    //   213: ldc -1333335876
    //   215: ldc -1048375801
    //   217: iushr
    //   218: bipush #6
    //   220: ior
    //   221: ldc 840704038
    //   223: iand
    //   224: dup2
    //   225: if_icmpge -> 20
    //   228: pop
    //   229: dup2
    //   230: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   235: bipush #72
    //   237: ixor
    //   238: bipush #115
    //   240: ixor
    //   241: dup
    //   242: ldc 65504
    //   244: iand
    //   245: iconst_5
    //   246: ishr
    //   247: swap
    //   248: bipush #11
    //   250: ishl
    //   251: ior
    //   252: dup
    //   253: ldc 65535
    //   255: iand
    //   256: iconst_0
    //   257: ishr
    //   258: swap
    //   259: bipush #16
    //   261: ishl
    //   262: ior
    //   263: dup
    //   264: ldc 65520
    //   266: iand
    //   267: iconst_4
    //   268: ishr
    //   269: swap
    //   270: bipush #12
    //   272: ishl
    //   273: ior
    //   274: i2c
    //   275: dup
    //   276: dup2_x2
    //   277: pop2
    //   278: dup2_x2
    //   279: dup2_x1
    //   280: pop2
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   286: pop
    //   287: ldc -518952900
    //   289: dup
    //   290: iadd
    //   291: iconst_1
    //   292: ior
    //   293: ldc 366019329
    //   295: iand
    //   296: iadd
    //   297: swap
    //   298: goto -> 212
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1266
    //   3: bipush #100
    //   5: isub
    //   6: goto -> 1219
    //   9: ldc 32768
    //   11: goto -> 822
    //   14: if_icmpge -> 238
    //   17: goto -> 555
    //   20: ishr
    //   21: swap
    //   22: bipush #15
    //   24: goto -> 694
    //   27: ixor
    //   28: goto -> 947
    //   31: ldc 553156008
    //   33: goto -> 354
    //   36: dup
    //   37: ifnonnull -> 338
    //   40: goto -> 1020
    //   43: ior
    //   44: goto -> 1255
    //   47: ldc 1101499111
    //   49: goto -> 583
    //   52: iadd
    //   53: goto -> 755
    //   56: dup
    //   57: ldc 64512
    //   59: goto -> 651
    //   62: isub
    //   63: goto -> 850
    //   66: iand
    //   67: bipush #14
    //   69: goto -> 771
    //   72: ldc 65532
    //   74: goto -> 1004
    //   77: aload_0
    //   78: aload #7
    //   80: aload #6
    //   82: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   85: goto -> 338
    //   88: isub
    //   89: goto -> 1368
    //   92: ldc 514923173
    //   94: goto -> 125
    //   97: ldc 120688076
    //   99: goto -> 579
    //   102: iadd
    //   103: goto -> 1057
    //   106: ishr
    //   107: swap
    //   108: bipush #6
    //   110: goto -> 546
    //   113: ldc 1181808700
    //   115: goto -> 264
    //   118: ishr
    //   119: swap
    //   120: bipush #11
    //   122: goto -> 1280
    //   125: ixor
    //   126: goto -> 635
    //   129: aload_0
    //   130: aload #7
    //   132: aload #5
    //   134: aload #6
    //   136: ldc gk
    //   138: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   141: goto -> 338
    //   144: ishr
    //   145: swap
    //   146: iconst_1
    //   147: goto -> 641
    //   150: sipush #128
    //   153: goto -> 88
    //   156: sipush #135
    //   159: goto -> 958
    //   162: aload_3
    //   163: iconst_0
    //   164: aaload
    //   165: checkcast java/lang/Integer
    //   168: invokevirtual intValue : ()I
    //   171: istore #4
    //   173: aload_3
    //   174: iconst_1
    //   175: aaload
    //   176: checkcast java/lang/String
    //   179: new java/lang/StringBuilder
    //   182: dup
    //   183: dup2_x1
    //   184: pop2
    //   185: invokespecial <init> : (Ljava/lang/String;)V
    //   188: ldc 1988343722
    //   190: goto -> 269
    //   193: ixor
    //   194: goto -> 941
    //   197: i2c
    //   198: goto -> 682
    //   201: ishr
    //   202: swap
    //   203: iconst_4
    //   204: goto -> 968
    //   207: aload_2
    //   208: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   211: goto -> 459
    //   214: iadd
    //   215: goto -> 1246
    //   218: iadd
    //   219: goto -> 1289
    //   222: iand
    //   223: goto -> 994
    //   226: ldc 2375684
    //   228: goto -> 922
    //   231: dup2
    //   232: invokevirtual charAt : (I)C
    //   235: goto -> 1340
    //   238: pop2
    //   239: invokevirtual toString : ()Ljava/lang/String;
    //   242: astore #5
    //   244: aload_3
    //   245: iconst_2
    //   246: aaload
    //   247: checkcast java/lang/String
    //   250: new java/lang/StringBuilder
    //   253: dup
    //   254: dup2_x1
    //   255: pop2
    //   256: invokespecial <init> : (Ljava/lang/String;)V
    //   259: ldc -1048575821
    //   261: goto -> 1090
    //   264: dup
    //   265: iand
    //   266: goto -> 274
    //   269: ldc -1386511151
    //   271: goto -> 931
    //   274: iconst_1
    //   275: ior
    //   276: goto -> 428
    //   279: pop
    //   280: goto -> 1076
    //   283: iadd
    //   284: goto -> 998
    //   287: iand
    //   288: bipush #12
    //   290: goto -> 1047
    //   293: dup
    //   294: ldc 65504
    //   296: goto -> 1114
    //   299: ldc -1758022153
    //   301: ldc 2125463251
    //   303: goto -> 372
    //   306: ldc 1219911370
    //   308: goto -> 889
    //   311: ldc 65024
    //   313: goto -> 334
    //   316: isub
    //   317: goto -> 570
    //   320: ldc -432251368
    //   322: swap
    //   323: ixor
    //   324: goto -> 777
    //   327: dup2
    //   328: invokevirtual charAt : (I)C
    //   331: goto -> 788
    //   334: iand
    //   335: goto -> 1119
    //   338: dup
    //   339: getstatic gk.wfl : [Ljava/lang/invoke/MethodHandle;
    //   342: swap
    //   343: iload #10
    //   345: goto -> 1392
    //   348: dup
    //   349: ldc 65408
    //   351: goto -> 952
    //   354: ixor
    //   355: goto -> 525
    //   358: getstatic gk.wfl : [Ljava/lang/invoke/MethodHandle;
    //   361: iload #10
    //   363: goto -> 1139
    //   366: iand
    //   367: bipush #12
    //   369: goto -> 201
    //   372: isub
    //   373: isub
    //   374: goto -> 1181
    //   377: sipush #246
    //   380: isub
    //   381: goto -> 843
    //   384: bipush #32
    //   386: ixor
    //   387: goto -> 856
    //   390: dup
    //   391: goto -> 72
    //   394: pop2
    //   395: invokevirtual toString : ()Ljava/lang/String;
    //   398: ldc gk
    //   400: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   403: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   406: astore #6
    //   408: aload_3
    //   409: iconst_3
    //   410: aaload
    //   411: checkcast java/lang/String
    //   414: new java/lang/StringBuilder
    //   417: dup
    //   418: dup2_x1
    //   419: pop2
    //   420: invokespecial <init> : (Ljava/lang/String;)V
    //   423: ldc 1789665747
    //   425: goto -> 516
    //   428: ldc 696582723
    //   430: iand
    //   431: goto -> 52
    //   434: ixor
    //   435: goto -> 511
    //   438: dup
    //   439: goto -> 311
    //   442: goto -> 973
    //   445: ldc 2143753699
    //   447: goto -> 1388
    //   450: ldc -1610604015
    //   452: goto -> 1208
    //   455: iadd
    //   456: goto -> 92
    //   459: astore_0
    //   460: new java/lang/invoke/MutableCallSite
    //   463: dup
    //   464: aload_0
    //   465: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   468: areturn
    //   469: isub
    //   470: goto -> 705
    //   473: iadd
    //   474: goto -> 477
    //   477: ldc 1464828587
    //   479: goto -> 918
    //   482: dup
    //   483: goto -> 559
    //   486: sipush #155
    //   489: ixor
    //   490: goto -> 384
    //   493: bipush #16
    //   495: goto -> 935
    //   498: if_icmpge -> 394
    //   501: goto -> 1186
    //   504: ishr
    //   505: swap
    //   506: bipush #7
    //   508: goto -> 810
    //   511: ldc 2023454327
    //   513: goto -> 984
    //   516: dup
    //   517: goto -> 1043
    //   520: ldc 524299
    //   522: goto -> 222
    //   525: ldc 901144860
    //   527: goto -> 283
    //   530: ldc 1101499111
    //   532: goto -> 469
    //   535: dup
    //   536: ldc 65534
    //   538: goto -> 1130
    //   541: bipush #15
    //   543: goto -> 144
    //   546: ishl
    //   547: ior
    //   548: goto -> 734
    //   551: i2c
    //   552: goto -> 482
    //   555: pop
    //   556: goto -> 327
    //   559: dup2_x2
    //   560: pop2
    //   561: dup2_x2
    //   562: dup2_x1
    //   563: pop2
    //   564: invokevirtual setCharAt : (IC)V
    //   567: goto -> 279
    //   570: iconst_0
    //   571: goto -> 818
    //   574: ldc 491699068
    //   576: goto -> 473
    //   579: isub
    //   580: goto -> 1233
    //   583: isub
    //   584: goto -> 1082
    //   587: new java/lang/UnsupportedOperationException
    //   590: dup
    //   591: ldc_w 'Unsupported handle type!'
    //   594: invokespecial <init> : (Ljava/lang/String;)V
    //   597: athrow
    //   598: dup2
    //   599: invokevirtual charAt : (I)C
    //   602: goto -> 765
    //   605: pop2
    //   606: invokevirtual toString : ()Ljava/lang/String;
    //   609: iconst_0
    //   610: ldc gk
    //   612: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   615: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   618: astore #7
    //   620: iload #4
    //   622: goto -> 306
    //   625: ior
    //   626: goto -> 438
    //   629: dup
    //   630: ldc 61440
    //   632: goto -> 366
    //   635: ldc_w 436874744
    //   638: goto -> 1063
    //   641: ishl
    //   642: goto -> 625
    //   645: iand
    //   646: bipush #15
    //   648: goto -> 1101
    //   651: iand
    //   652: bipush #10
    //   654: goto -> 106
    //   657: sipush #222
    //   660: isub
    //   661: goto -> 535
    //   664: iadd
    //   665: goto -> 1190
    //   668: aload_3
    //   669: iconst_4
    //   670: aaload
    //   671: checkcast java/lang/Integer
    //   674: invokevirtual intValue : ()I
    //   677: istore #10
    //   679: goto -> 358
    //   682: dup
    //   683: dup2_x2
    //   684: pop2
    //   685: dup2_x2
    //   686: dup2_x1
    //   687: pop2
    //   688: invokevirtual setCharAt : (IC)V
    //   691: goto -> 1171
    //   694: ishl
    //   695: ior
    //   696: goto -> 348
    //   699: ldc_w 1287477633
    //   702: goto -> 796
    //   705: swap
    //   706: aastore
    //   707: goto -> 207
    //   710: ishl
    //   711: ior
    //   712: goto -> 1373
    //   715: ldc 1789665747
    //   717: goto -> 1212
    //   720: iconst_0
    //   721: goto -> 910
    //   724: ldc_w 1756841252
    //   727: goto -> 1225
    //   730: dup
    //   731: goto -> 720
    //   734: dup
    //   735: ldc 32768
    //   737: goto -> 645
    //   740: isub
    //   741: goto -> 926
    //   744: ldc_w 65472
    //   747: iand
    //   748: goto -> 1175
    //   751: dup2
    //   752: goto -> 1157
    //   755: goto -> 1028
    //   758: ishr
    //   759: swap
    //   760: bipush #14
    //   762: goto -> 1039
    //   765: bipush #108
    //   767: isub
    //   768: goto -> 150
    //   771: ishr
    //   772: swap
    //   773: iconst_2
    //   774: goto -> 805
    //   777: iconst_1
    //   778: goto -> 1024
    //   781: sipush #139
    //   784: ixor
    //   785: goto -> 629
    //   788: dup
    //   789: goto -> 744
    //   792: dup
    //   793: goto -> 9
    //   796: ixor
    //   797: goto -> 31
    //   800: ldc 1464828587
    //   802: goto -> 1135
    //   805: ishl
    //   806: ior
    //   807: goto -> 56
    //   810: ishl
    //   811: goto -> 43
    //   814: iadd
    //   815: goto -> 442
    //   818: ior
    //   819: goto -> 450
    //   822: iand
    //   823: goto -> 541
    //   826: i2c
    //   827: goto -> 1145
    //   830: aload_0
    //   831: aload #7
    //   833: aload #5
    //   835: aload #6
    //   837: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   840: goto -> 338
    //   843: sipush #194
    //   846: isub
    //   847: goto -> 988
    //   850: ldc_w 877926552
    //   853: goto -> 214
    //   856: dup
    //   857: ldc_w 57344
    //   860: goto -> 1014
    //   863: iadd
    //   864: goto -> 800
    //   867: ishl
    //   868: ior
    //   869: goto -> 3
    //   872: ldc_w 436874744
    //   875: goto -> 1204
    //   878: swap
    //   879: dup
    //   880: invokevirtual length : ()I
    //   883: swap
    //   884: dup_x2
    //   885: pop
    //   886: goto -> 751
    //   889: iadd
    //   890: goto -> 724
    //   893: pop
    //   894: goto -> 113
    //   897: aload_0
    //   898: aload #7
    //   900: aload #5
    //   902: aload #6
    //   904: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   907: goto -> 338
    //   910: iand
    //   911: goto -> 493
    //   914: dup2
    //   915: goto -> 498
    //   918: iadd
    //   919: goto -> 1379
    //   922: iand
    //   923: goto -> 973
    //   926: ldc 491699068
    //   928: goto -> 863
    //   931: ior
    //   932: goto -> 1053
    //   935: ishr
    //   936: swap
    //   937: iconst_0
    //   938: goto -> 1251
    //   941: ldc_w 990722830
    //   944: goto -> 102
    //   947: ldc 120688076
    //   949: goto -> 62
    //   952: iand
    //   953: bipush #7
    //   955: goto -> 1239
    //   958: iadd
    //   959: goto -> 792
    //   962: ldc_w 1070331368
    //   965: goto -> 320
    //   968: ishl
    //   969: ior
    //   970: goto -> 551
    //   973: swap
    //   974: dup
    //   975: invokevirtual length : ()I
    //   978: swap
    //   979: dup_x2
    //   980: pop
    //   981: goto -> 1167
    //   984: isub
    //   985: goto -> 699
    //   988: dup
    //   989: ldc 61440
    //   991: goto -> 287
    //   994: iadd
    //   995: goto -> 1216
    //   998: ldc_w 1554936347
    //   1001: goto -> 193
    //   1004: iand
    //   1005: goto -> 1163
    //   1008: ldc_w 1199057321
    //   1011: goto -> 434
    //   1014: iand
    //   1015: bipush #13
    //   1017: goto -> 1124
    //   1020: pop
    //   1021: goto -> 162
    //   1024: ior
    //   1025: goto -> 520
    //   1028: swap
    //   1029: dup
    //   1030: invokevirtual length : ()I
    //   1033: swap
    //   1034: dup_x2
    //   1035: pop
    //   1036: goto -> 914
    //   1039: ishl
    //   1040: goto -> 1276
    //   1043: iand
    //   1044: goto -> 715
    //   1047: ishr
    //   1048: swap
    //   1049: iconst_4
    //   1050: goto -> 710
    //   1053: iconst_0
    //   1054: goto -> 1086
    //   1057: ldc_w 1497305639
    //   1060: goto -> 218
    //   1063: ixor
    //   1064: goto -> 530
    //   1067: bipush #108
    //   1069: goto -> 1200
    //   1072: ixor
    //   1073: goto -> 97
    //   1076: ldc_w -1983799408
    //   1079: goto -> 299
    //   1082: aaload
    //   1083: goto -> 36
    //   1086: ior
    //   1087: goto -> 226
    //   1090: ldc_w 1935750089
    //   1093: goto -> 316
    //   1096: ishl
    //   1097: ior
    //   1098: goto -> 377
    //   1101: ishr
    //   1102: swap
    //   1103: iconst_1
    //   1104: goto -> 867
    //   1107: dup
    //   1108: ldc_w 49152
    //   1111: goto -> 66
    //   1114: iand
    //   1115: iconst_5
    //   1116: goto -> 118
    //   1119: bipush #9
    //   1121: goto -> 504
    //   1124: ishr
    //   1125: swap
    //   1126: iconst_3
    //   1127: goto -> 1261
    //   1130: iand
    //   1131: iconst_1
    //   1132: goto -> 20
    //   1135: iadd
    //   1136: goto -> 445
    //   1139: ldc_w 1021405277
    //   1142: goto -> 1285
    //   1145: dup
    //   1146: dup2_x2
    //   1147: pop2
    //   1148: dup2_x2
    //   1149: dup2_x1
    //   1150: pop2
    //   1151: invokevirtual setCharAt : (IC)V
    //   1154: goto -> 893
    //   1157: if_icmpge -> 605
    //   1160: goto -> 1384
    //   1163: iconst_2
    //   1164: goto -> 758
    //   1167: dup2
    //   1168: goto -> 14
    //   1171: pop
    //   1172: goto -> 962
    //   1175: bipush #6
    //   1177: ishr
    //   1178: goto -> 1350
    //   1181: iconst_1
    //   1182: ior
    //   1183: goto -> 1269
    //   1186: pop
    //   1187: goto -> 231
    //   1190: ldc_w 1152075732
    //   1193: goto -> 27
    //   1196: ixor
    //   1197: goto -> 390
    //   1200: ixor
    //   1201: goto -> 197
    //   1204: ixor
    //   1205: goto -> 47
    //   1208: iand
    //   1209: goto -> 1028
    //   1212: ixor
    //   1213: goto -> 878
    //   1216: goto -> 878
    //   1219: bipush #116
    //   1221: isub
    //   1222: goto -> 486
    //   1225: isub
    //   1226: goto -> 1008
    //   1229: ior
    //   1230: goto -> 1067
    //   1233: ldc_w 877926552
    //   1236: goto -> 455
    //   1239: ishr
    //   1240: swap
    //   1241: bipush #9
    //   1243: goto -> 1096
    //   1246: ldc 514923173
    //   1248: goto -> 1358
    //   1251: ishl
    //   1252: goto -> 1229
    //   1255: sipush #190
    //   1258: goto -> 1196
    //   1261: ishl
    //   1262: ior
    //   1263: goto -> 293
    //   1266: goto -> 668
    //   1269: ldc_w 247727107
    //   1272: iand
    //   1273: goto -> 814
    //   1276: ior
    //   1277: goto -> 730
    //   1280: ishl
    //   1281: ior
    //   1282: goto -> 826
    //   1285: isub
    //   1286: goto -> 574
    //   1289: lookupswitch default -> 587, 49914768 -> 77, 271184821 -> 129, 308596546 -> 897, 517539801 -> 830, 1179147960 -> 897
    //   1340: bipush #77
    //   1342: ixor
    //   1343: goto -> 1107
    //   1346: isub
    //   1347: goto -> 156
    //   1350: swap
    //   1351: bipush #10
    //   1353: ishl
    //   1354: ior
    //   1355: goto -> 657
    //   1358: ixor
    //   1359: goto -> 872
    //   1362: ldc_w 1152075732
    //   1365: goto -> 1072
    //   1368: bipush #87
    //   1370: goto -> 1346
    //   1373: bipush #105
    //   1375: iadd
    //   1376: goto -> 781
    //   1379: ldc 2143753699
    //   1381: goto -> 664
    //   1384: pop
    //   1385: goto -> 598
    //   1388: iadd
    //   1389: goto -> 1362
    //   1392: ldc_w 1021405277
    //   1395: goto -> 740
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1348
    //   3: ishl
    //   4: goto -> 952
    //   7: ior
    //   8: goto -> 1271
    //   11: ldc_w 179720004
    //   14: goto -> 1375
    //   17: sipush #195
    //   20: goto -> 1161
    //   23: ldc_w 1095440404
    //   26: goto -> 218
    //   29: isub
    //   30: goto -> 503
    //   33: ldc_w 1578869482
    //   36: goto -> 133
    //   39: swap
    //   40: dup
    //   41: invokevirtual length : ()I
    //   44: swap
    //   45: dup_x2
    //   46: pop
    //   47: goto -> 532
    //   50: isub
    //   51: goto -> 334
    //   54: if_icmpge -> 162
    //   57: goto -> 1294
    //   60: ishr
    //   61: swap
    //   62: iconst_1
    //   63: goto -> 70
    //   66: iconst_5
    //   67: goto -> 1245
    //   70: ishl
    //   71: ior
    //   72: goto -> 681
    //   75: bipush #8
    //   77: isub
    //   78: goto -> 744
    //   81: ldc_w 927722410
    //   84: goto -> 1344
    //   87: ishl
    //   88: goto -> 1073
    //   91: ldc_w 1855513719
    //   94: goto -> 1395
    //   97: iadd
    //   98: goto -> 509
    //   101: iadd
    //   102: goto -> 340
    //   105: ishr
    //   106: swap
    //   107: bipush #11
    //   109: goto -> 1236
    //   112: ldc_w 2101887569
    //   115: goto -> 214
    //   118: sipush #247
    //   121: isub
    //   122: goto -> 75
    //   125: isub
    //   126: goto -> 890
    //   129: ixor
    //   130: goto -> 784
    //   133: isub
    //   134: goto -> 444
    //   137: ishr
    //   138: swap
    //   139: iconst_1
    //   140: goto -> 926
    //   143: ishl
    //   144: goto -> 7
    //   147: bipush #23
    //   149: goto -> 101
    //   152: ldc_w 1415520500
    //   155: goto -> 432
    //   158: pop
    //   159: goto -> 1010
    //   162: pop2
    //   163: invokevirtual toString : ()Ljava/lang/String;
    //   166: ldc gk
    //   168: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   171: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   174: invokevirtual returnType : ()Ljava/lang/Class;
    //   177: astore #7
    //   179: aload_0
    //   180: aload #6
    //   182: aload #5
    //   184: aload #7
    //   186: iload #4
    //   188: goto -> 536
    //   191: dup2
    //   192: goto -> 54
    //   195: iconst_5
    //   196: goto -> 496
    //   199: isub
    //   200: goto -> 112
    //   203: ldc_w 87295414
    //   206: goto -> 636
    //   209: swap
    //   210: aastore
    //   211: goto -> 470
    //   214: ixor
    //   215: goto -> 734
    //   218: iadd
    //   219: goto -> 718
    //   222: ldc_w 2020077996
    //   225: goto -> 523
    //   228: bipush #20
    //   230: goto -> 848
    //   233: iand
    //   234: goto -> 514
    //   237: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   240: goto -> 1263
    //   243: i2c
    //   244: goto -> 693
    //   247: isub
    //   248: goto -> 33
    //   251: ishr
    //   252: swap
    //   253: iconst_1
    //   254: goto -> 352
    //   257: iand
    //   258: bipush #15
    //   260: goto -> 60
    //   263: imul
    //   264: goto -> 657
    //   267: iadd
    //   268: goto -> 801
    //   271: bipush #73
    //   273: ixor
    //   274: goto -> 118
    //   277: dup2
    //   278: goto -> 956
    //   281: ldc_w 1378742383
    //   284: goto -> 814
    //   287: ixor
    //   288: goto -> 1108
    //   291: dup
    //   292: goto -> 552
    //   295: imul
    //   296: goto -> 346
    //   299: i2c
    //   300: goto -> 936
    //   303: ldc_w 1138935841
    //   306: goto -> 852
    //   309: sipush #142
    //   312: ixor
    //   313: goto -> 228
    //   316: sipush #223
    //   319: goto -> 97
    //   322: dup
    //   323: ldc 32768
    //   325: goto -> 1155
    //   328: ldc_w 525498012
    //   331: goto -> 1176
    //   334: ldc_w 525498012
    //   337: goto -> 1190
    //   340: sipush #234
    //   343: goto -> 601
    //   346: ldc_w 369559945
    //   349: goto -> 542
    //   352: ishl
    //   353: ior
    //   354: goto -> 454
    //   357: ldc_w 1112545858
    //   360: goto -> 404
    //   363: pop2
    //   364: invokevirtual toString : ()Ljava/lang/String;
    //   367: astore #5
    //   369: aload_3
    //   370: iconst_2
    //   371: aaload
    //   372: checkcast java/lang/String
    //   375: new java/lang/StringBuilder
    //   378: dup
    //   379: dup2_x1
    //   380: pop2
    //   381: invokespecial <init> : (Ljava/lang/String;)V
    //   384: ldc_w -1444454789
    //   387: goto -> 1351
    //   390: ldc_w 1923311180
    //   393: goto -> 764
    //   396: ior
    //   397: goto -> 643
    //   400: isub
    //   401: goto -> 328
    //   404: iand
    //   405: goto -> 39
    //   408: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   411: goto -> 1263
    //   414: ldc 65408
    //   416: goto -> 1137
    //   419: ldc_w 383985973
    //   422: goto -> 722
    //   425: dup2
    //   426: invokevirtual charAt : (I)C
    //   429: goto -> 1183
    //   432: isub
    //   433: goto -> 589
    //   436: iadd
    //   437: goto -> 81
    //   440: ior
    //   441: goto -> 843
    //   444: ldc_w 1095440404
    //   447: goto -> 918
    //   450: isub
    //   451: goto -> 23
    //   454: dup
    //   455: ldc 65504
    //   457: goto -> 1231
    //   460: ldc_w 1256300181
    //   463: goto -> 726
    //   466: ior
    //   467: goto -> 901
    //   470: aload_2
    //   471: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   474: goto -> 825
    //   477: swap
    //   478: dup
    //   479: invokevirtual length : ()I
    //   482: swap
    //   483: dup_x2
    //   484: pop
    //   485: goto -> 277
    //   488: ixor
    //   489: goto -> 864
    //   492: isub
    //   493: goto -> 790
    //   496: ishr
    //   497: swap
    //   498: bipush #11
    //   500: goto -> 87
    //   503: ldc_w 1218398097
    //   506: goto -> 519
    //   509: bipush #122
    //   511: goto -> 910
    //   514: bipush #15
    //   516: goto -> 1389
    //   519: iadd
    //   520: goto -> 222
    //   523: iadd
    //   524: goto -> 546
    //   527: bipush #15
    //   529: goto -> 137
    //   532: dup2
    //   533: goto -> 647
    //   536: ldc_w 1412256564
    //   539: goto -> 436
    //   542: ixor
    //   543: goto -> 1165
    //   546: ldc_w 1908109889
    //   549: goto -> 1096
    //   552: ldc 32768
    //   554: goto -> 661
    //   557: ishr
    //   558: goto -> 390
    //   561: iconst_0
    //   562: istore #11
    //   564: aload_3
    //   565: iconst_4
    //   566: aaload
    //   567: checkcast java/lang/Integer
    //   570: invokevirtual intValue : ()I
    //   573: istore #10
    //   575: goto -> 968
    //   578: dup2
    //   579: invokevirtual charAt : (I)C
    //   582: goto -> 309
    //   585: ixor
    //   586: goto -> 1145
    //   589: ldc_w 2101887569
    //   592: goto -> 488
    //   595: ishr
    //   596: swap
    //   597: iconst_4
    //   598: goto -> 896
    //   601: ixor
    //   602: goto -> 1122
    //   605: new java/lang/UnsupportedOperationException
    //   608: dup
    //   609: ldc_w 'Unsupported handle type!'
    //   612: invokespecial <init> : (Ljava/lang/String;)V
    //   615: athrow
    //   616: dup
    //   617: ifnonnull -> 1263
    //   620: goto -> 780
    //   623: iadd
    //   624: goto -> 976
    //   627: ldc 32768
    //   629: goto -> 233
    //   632: ixor
    //   633: goto -> 996
    //   636: ldc_w 514722806
    //   639: ishr
    //   640: goto -> 263
    //   643: dup
    //   644: goto -> 414
    //   647: if_icmpge -> 363
    //   650: goto -> 1006
    //   653: iadd
    //   654: goto -> 1180
    //   657: iconst_0
    //   658: goto -> 839
    //   661: iand
    //   662: goto -> 527
    //   665: dup
    //   666: getstatic gk.wfl : [Ljava/lang/invoke/MethodHandle;
    //   669: swap
    //   670: iload #10
    //   672: goto -> 712
    //   675: ldc_w 1578869482
    //   678: goto -> 450
    //   681: dup
    //   682: ldc 65534
    //   684: goto -> 1276
    //   687: ldc_w 1855513719
    //   690: goto -> 247
    //   693: dup
    //   694: dup2_x2
    //   695: pop2
    //   696: dup2_x2
    //   697: dup2_x1
    //   698: pop2
    //   699: invokevirtual setCharAt : (IC)V
    //   702: goto -> 1379
    //   705: dup
    //   706: goto -> 1226
    //   709: goto -> 470
    //   712: ldc_w 1556805665
    //   715: goto -> 1151
    //   718: aaload
    //   719: goto -> 616
    //   722: iadd
    //   723: goto -> 11
    //   726: ixor
    //   727: goto -> 962
    //   730: iand
    //   731: goto -> 66
    //   734: ldc_w 1077976734
    //   737: goto -> 287
    //   740: dup
    //   741: goto -> 859
    //   744: dup
    //   745: ldc 61440
    //   747: goto -> 768
    //   750: ldc_w 1556805665
    //   753: goto -> 125
    //   756: ishl
    //   757: goto -> 440
    //   760: ishl
    //   761: goto -> 557
    //   764: ixor
    //   765: goto -> 623
    //   768: iand
    //   769: bipush #12
    //   771: goto -> 595
    //   774: ldc_w -1652954112
    //   777: goto -> 1133
    //   780: pop
    //   781: goto -> 1016
    //   784: sipush #132
    //   787: goto -> 914
    //   790: dup
    //   791: goto -> 1019
    //   794: sipush #208
    //   797: iadd
    //   798: goto -> 705
    //   801: goto -> 39
    //   804: iand
    //   805: goto -> 882
    //   808: sipush #223
    //   811: goto -> 1002
    //   814: ixor
    //   815: goto -> 653
    //   818: sipush #222
    //   821: isub
    //   822: goto -> 243
    //   825: astore_0
    //   826: new java/lang/invoke/MutableCallSite
    //   829: dup
    //   830: aload_0
    //   831: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   834: areturn
    //   835: dup
    //   836: goto -> 295
    //   839: ior
    //   840: goto -> 357
    //   843: bipush #78
    //   845: goto -> 129
    //   848: iadd
    //   849: goto -> 147
    //   852: ldc_w 1151076198
    //   855: iand
    //   856: goto -> 1024
    //   859: ldc 65504
    //   861: goto -> 730
    //   864: ldc_w 1077976734
    //   867: goto -> 1114
    //   870: dup
    //   871: dup2_x2
    //   872: pop2
    //   873: dup2_x2
    //   874: dup2_x1
    //   875: pop2
    //   876: invokevirtual setCharAt : (IC)V
    //   879: goto -> 948
    //   882: iconst_0
    //   883: goto -> 1256
    //   886: iand
    //   887: goto -> 195
    //   890: ldc_w 1415520500
    //   893: goto -> 199
    //   896: ishl
    //   897: ior
    //   898: goto -> 322
    //   901: bipush #115
    //   903: goto -> 492
    //   906: dup
    //   907: goto -> 627
    //   910: ixor
    //   911: goto -> 808
    //   914: isub
    //   915: goto -> 299
    //   918: iadd
    //   919: goto -> 209
    //   922: isub
    //   923: goto -> 281
    //   926: ishl
    //   927: goto -> 396
    //   930: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   933: goto -> 1263
    //   936: dup
    //   937: dup2_x2
    //   938: pop2
    //   939: dup2_x2
    //   940: dup2_x1
    //   941: pop2
    //   942: invokevirtual setCharAt : (IC)V
    //   945: goto -> 158
    //   948: pop
    //   949: goto -> 1083
    //   952: ior
    //   953: goto -> 17
    //   956: if_icmpge -> 1037
    //   959: goto -> 1340
    //   962: ldc_w 218491798
    //   965: goto -> 400
    //   968: getstatic gk.wfl : [Ljava/lang/invoke/MethodHandle;
    //   971: iload #10
    //   973: goto -> 750
    //   976: goto -> 1165
    //   979: ldc_w -575568018
    //   982: goto -> 760
    //   985: dup
    //   986: ldc 32768
    //   988: goto -> 257
    //   991: ishl
    //   992: ior
    //   993: goto -> 271
    //   996: ldc_w 218491798
    //   999: goto -> 50
    //   1002: isub
    //   1003: goto -> 1252
    //   1006: pop
    //   1007: goto -> 425
    //   1010: ldc_w 1923311181
    //   1013: goto -> 1281
    //   1016: goto -> 1194
    //   1019: ldc 65535
    //   1021: goto -> 804
    //   1024: ldc_w 1082130465
    //   1027: ixor
    //   1028: goto -> 267
    //   1031: ldc_w -1655252654
    //   1034: goto -> 922
    //   1037: pop2
    //   1038: invokevirtual toString : ()Ljava/lang/String;
    //   1041: iconst_0
    //   1042: ldc gk
    //   1044: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1047: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1050: astore #6
    //   1052: aload_3
    //   1053: iconst_3
    //   1054: aaload
    //   1055: checkcast java/lang/String
    //   1058: new java/lang/StringBuilder
    //   1061: dup
    //   1062: dup2_x1
    //   1063: pop2
    //   1064: invokespecial <init> : (Ljava/lang/String;)V
    //   1067: ldc_w 850187331
    //   1070: goto -> 835
    //   1073: ior
    //   1074: goto -> 291
    //   1077: ldc_w 1848453807
    //   1080: goto -> 585
    //   1083: ldc_w -276510272
    //   1086: goto -> 1031
    //   1089: dup2
    //   1090: invokevirtual charAt : (I)C
    //   1093: goto -> 794
    //   1096: isub
    //   1097: goto -> 419
    //   1100: isub
    //   1101: goto -> 740
    //   1104: isub
    //   1105: goto -> 316
    //   1108: ldc_w 1256300181
    //   1111: goto -> 632
    //   1114: ixor
    //   1115: goto -> 460
    //   1118: ishl
    //   1119: goto -> 774
    //   1122: bipush #40
    //   1124: goto -> 1100
    //   1127: ldc_w 1827157703
    //   1130: goto -> 1141
    //   1133: ixor
    //   1134: goto -> 477
    //   1137: iand
    //   1138: goto -> 1357
    //   1141: iadd
    //   1142: goto -> 1077
    //   1145: ldc_w 1555827395
    //   1148: goto -> 29
    //   1151: isub
    //   1152: goto -> 152
    //   1155: iand
    //   1156: bipush #15
    //   1158: goto -> 251
    //   1161: isub
    //   1162: goto -> 906
    //   1165: swap
    //   1166: dup
    //   1167: invokevirtual length : ()I
    //   1170: swap
    //   1171: dup_x2
    //   1172: pop
    //   1173: goto -> 191
    //   1176: isub
    //   1177: goto -> 687
    //   1180: goto -> 477
    //   1183: sipush #247
    //   1186: ixor
    //   1187: goto -> 985
    //   1190: isub
    //   1191: goto -> 91
    //   1194: aload_3
    //   1195: iconst_0
    //   1196: aaload
    //   1197: checkcast java/lang/Integer
    //   1200: invokevirtual intValue : ()I
    //   1203: istore #4
    //   1205: aload_3
    //   1206: iconst_1
    //   1207: aaload
    //   1208: checkcast java/lang/String
    //   1211: new java/lang/StringBuilder
    //   1214: dup
    //   1215: dup2_x1
    //   1216: pop2
    //   1217: invokespecial <init> : (Ljava/lang/String;)V
    //   1220: ldc_w 1003413155
    //   1223: goto -> 203
    //   1226: ldc 65504
    //   1228: goto -> 886
    //   1231: iand
    //   1232: iconst_5
    //   1233: goto -> 105
    //   1236: ishl
    //   1237: ior
    //   1238: goto -> 818
    //   1241: ishl
    //   1242: goto -> 466
    //   1245: ishr
    //   1246: swap
    //   1247: bipush #11
    //   1249: goto -> 1241
    //   1252: i2c
    //   1253: goto -> 870
    //   1256: ishr
    //   1257: swap
    //   1258: bipush #16
    //   1260: goto -> 756
    //   1263: iload #11
    //   1265: ifeq -> 665
    //   1268: goto -> 709
    //   1271: bipush #12
    //   1273: goto -> 1104
    //   1276: iand
    //   1277: iconst_1
    //   1278: goto -> 1287
    //   1281: ldc_w 119070177
    //   1284: goto -> 979
    //   1287: ishr
    //   1288: swap
    //   1289: bipush #15
    //   1291: goto -> 991
    //   1294: pop
    //   1295: goto -> 578
    //   1298: lookupswitch default -> 605, 306570297 -> 408, 365286602 -> 930, 1081172926 -> 237, 1142201776 -> 1383
    //   1340: pop
    //   1341: goto -> 1089
    //   1344: iadd
    //   1345: goto -> 1127
    //   1348: goto -> 561
    //   1351: ldc_w -1505476406
    //   1354: goto -> 1118
    //   1357: bipush #7
    //   1359: goto -> 1362
    //   1362: ishr
    //   1363: swap
    //   1364: bipush #9
    //   1366: goto -> 3
    //   1369: nop
    //   1370: nop
    //   1371: nop
    //   1372: nop
    //   1373: nop
    //   1374: athrow
    //   1375: iadd
    //   1376: goto -> 1298
    //   1379: pop
    //   1380: goto -> 303
    //   1383: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1386: goto -> 1263
    //   1389: ishr
    //   1390: swap
    //   1391: iconst_1
    //   1392: goto -> 143
    //   1395: isub
    //   1396: goto -> 675
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\gk.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */