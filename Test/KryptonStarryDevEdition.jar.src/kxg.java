import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum kxg {
  qsu, gxu, kdj;
  
  public static final MethodHandle[] uer;
  
  static {
    // Byte code:
    //   0: ldc -1369687483
    //   2: ldc 1602847
    //   4: ishr
    //   5: bipush #-22
    //   7: ixor
    //   8: anewarray java/lang/invoke/MethodHandle
    //   11: putstatic kxg.uer : [Ljava/lang/invoke/MethodHandle;
    //   14: goto -> 374
    //   17: ldc -1809652927
    //   19: ldc 2062087835
    //   21: isub
    //   22: iconst_0
    //   23: ior
    //   24: ldc 1178599960
    //   26: iand
    //   27: ldc '胻弄㼄朄'
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   34: checkcast java/lang/StringBuilder
    //   37: goto -> 291
    //   40: pop2
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   46: iconst_2
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   52: checkcast kxg
    //   55: putstatic kxg.kdj : Lkxg;
    //   58: <illegal opcode> JNT : ()[Lkxg;
    //   63: checkcast [Lkxg;
    //   66: putstatic kxg.obx : [Lkxg;
    //   69: return
    //   70: swap
    //   71: ldc 1947270911
    //   73: ldc -1507993588
    //   75: iand
    //   76: ldc 605083656
    //   78: ixor
    //   79: dup2
    //   80: if_icmpge -> 40
    //   83: pop
    //   84: dup2
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   90: dup
    //   91: ldc 65408
    //   93: iand
    //   94: bipush #7
    //   96: ishr
    //   97: swap
    //   98: bipush #9
    //   100: ishl
    //   101: ior
    //   102: sipush #133
    //   105: isub
    //   106: sipush #246
    //   109: ixor
    //   110: dup
    //   111: ldc 63488
    //   113: iand
    //   114: bipush #11
    //   116: ishr
    //   117: swap
    //   118: iconst_5
    //   119: ishl
    //   120: ior
    //   121: bipush #121
    //   123: iadd
    //   124: i2c
    //   125: dup
    //   126: dup2_x2
    //   127: pop2
    //   128: dup2_x2
    //   129: dup2_x1
    //   130: pop2
    //   131: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   136: pop
    //   137: ldc 887315395
    //   139: ldc -49168737
    //   141: ishl
    //   142: ldc -2147483647
    //   144: ixor
    //   145: iadd
    //   146: swap
    //   147: goto -> 70
    //   150: pop2
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   156: iconst_1
    //   157: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   162: checkcast kxg
    //   165: putstatic kxg.gxu : Lkxg;
    //   168: ldc 877141717
    //   170: ldc 1906707398
    //   172: ishr
    //   173: ldc 13705339
    //   175: ixor
    //   176: ldc '웏윳윻읫'
    //   178: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   183: checkcast java/lang/StringBuilder
    //   186: goto -> 70
    //   189: pop2
    //   190: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   195: iconst_0
    //   196: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   201: checkcast kxg
    //   204: putstatic kxg.qsu : Lkxg;
    //   207: ldc 1844373379
    //   209: ldc 1946268826
    //   211: iand
    //   212: ldc 1677763714
    //   214: ixor
    //   215: ldc 'ￗￎ￹￧￪'
    //   217: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   222: checkcast java/lang/StringBuilder
    //   225: goto -> 228
    //   228: swap
    //   229: ldc -1283652544
    //   231: ldc 1119980892
    //   233: ishl
    //   234: iconst_5
    //   235: ior
    //   236: ldc 1400295109
    //   238: iand
    //   239: dup2
    //   240: if_icmpge -> 150
    //   243: pop
    //   244: dup2
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   250: bipush #80
    //   252: ixor
    //   253: bipush #88
    //   255: isub
    //   256: sipush #234
    //   259: iadd
    //   260: bipush #49
    //   262: iadd
    //   263: bipush #9
    //   265: ixor
    //   266: i2c
    //   267: dup
    //   268: dup2_x2
    //   269: pop2
    //   270: dup2_x2
    //   271: dup2_x1
    //   272: pop2
    //   273: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   278: pop
    //   279: ldc -998536423
    //   281: dup
    //   282: iadd
    //   283: ldc -1997072845
    //   285: ixor
    //   286: iadd
    //   287: swap
    //   288: goto -> 228
    //   291: swap
    //   292: ldc 1402173745
    //   294: ldc -113954853
    //   296: ishr
    //   297: bipush #14
    //   299: ixor
    //   300: dup2
    //   301: if_icmpge -> 189
    //   304: pop
    //   305: dup2
    //   306: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   311: sipush #251
    //   314: ixor
    //   315: dup
    //   316: ldc 65534
    //   318: iand
    //   319: iconst_1
    //   320: ishr
    //   321: swap
    //   322: bipush #15
    //   324: ishl
    //   325: ior
    //   326: dup
    //   327: ldc 64512
    //   329: iand
    //   330: bipush #10
    //   332: ishr
    //   333: swap
    //   334: bipush #6
    //   336: ishl
    //   337: ior
    //   338: sipush #235
    //   341: iadd
    //   342: sipush #179
    //   345: ixor
    //   346: i2c
    //   347: dup
    //   348: dup2_x2
    //   349: pop2
    //   350: dup2_x2
    //   351: dup2_x1
    //   352: pop2
    //   353: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   358: pop
    //   359: ldc -907556970
    //   361: ldc 767868050
    //   363: ior
    //   364: iconst_1
    //   365: ior
    //   366: ldc 268959817
    //   368: iand
    //   369: iadd
    //   370: swap
    //   371: goto -> 291
    //   374: goto -> 17
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 294
    //   3: iand
    //   4: iconst_4
    //   5: goto -> 184
    //   8: dup
    //   9: ldc 61440
    //   11: goto -> 1213
    //   14: dup
    //   15: iconst_0
    //   16: goto -> 1304
    //   19: ixor
    //   20: goto -> 86
    //   23: ldc 57344
    //   25: goto -> 601
    //   28: isub
    //   29: goto -> 1121
    //   32: ishl
    //   33: ior
    //   34: goto -> 869
    //   37: ldc 788670539
    //   39: goto -> 1132
    //   42: ldc 6318085
    //   44: goto -> 1335
    //   47: ldc 1491196051
    //   49: goto -> 1032
    //   52: aload_0
    //   53: aload #7
    //   55: aload #5
    //   57: aload #6
    //   59: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   62: goto -> 678
    //   65: ldc 1776941215
    //   67: goto -> 317
    //   70: dup
    //   71: ldc 65024
    //   73: goto -> 1245
    //   76: iconst_1
    //   77: ior
    //   78: goto -> 1297
    //   81: ldc 964989652
    //   83: goto -> 664
    //   86: iadd
    //   87: goto -> 760
    //   90: dup
    //   91: dup2_x2
    //   92: pop2
    //   93: dup2_x2
    //   94: dup2_x1
    //   95: pop2
    //   96: invokevirtual setCharAt : (IC)V
    //   99: goto -> 1161
    //   102: iadd
    //   103: goto -> 545
    //   106: ishl
    //   107: goto -> 196
    //   110: pop2
    //   111: invokevirtual toString : ()Ljava/lang/String;
    //   114: astore #5
    //   116: aload_3
    //   117: iconst_2
    //   118: aaload
    //   119: checkcast java/lang/String
    //   122: new java/lang/StringBuilder
    //   125: dup
    //   126: dup2_x1
    //   127: pop2
    //   128: invokespecial <init> : (Ljava/lang/String;)V
    //   131: ldc -1878868985
    //   133: goto -> 790
    //   136: pop2
    //   137: invokevirtual toString : ()Ljava/lang/String;
    //   140: ldc kxg
    //   142: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   145: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   148: astore #6
    //   150: aload_3
    //   151: iconst_3
    //   152: aaload
    //   153: checkcast java/lang/String
    //   156: new java/lang/StringBuilder
    //   159: dup
    //   160: dup2_x1
    //   161: pop2
    //   162: invokespecial <init> : (Ljava/lang/String;)V
    //   165: ldc 68264319
    //   167: goto -> 438
    //   170: iadd
    //   171: goto -> 264
    //   174: bipush #41
    //   176: isub
    //   177: goto -> 884
    //   180: ixor
    //   181: goto -> 81
    //   184: ishr
    //   185: swap
    //   186: bipush #12
    //   188: goto -> 273
    //   191: ldc 1485283418
    //   193: goto -> 230
    //   196: ior
    //   197: goto -> 326
    //   200: pop
    //   201: goto -> 688
    //   204: ishl
    //   205: goto -> 503
    //   208: ldc 837883018
    //   210: goto -> 647
    //   213: pop
    //   214: goto -> 651
    //   217: ixor
    //   218: goto -> 339
    //   221: iadd
    //   222: goto -> 208
    //   225: ldc 788670539
    //   227: goto -> 1209
    //   230: isub
    //   231: goto -> 464
    //   234: bipush #10
    //   236: goto -> 556
    //   239: sipush #203
    //   242: isub
    //   243: goto -> 794
    //   246: iadd
    //   247: goto -> 476
    //   250: if_icmpge -> 1065
    //   253: goto -> 213
    //   256: ixor
    //   257: goto -> 898
    //   260: ishl
    //   261: goto -> 427
    //   264: aaload
    //   265: goto -> 368
    //   268: ldc 2058272920
    //   270: goto -> 1256
    //   273: ishl
    //   274: ior
    //   275: goto -> 8
    //   278: isub
    //   279: goto -> 1235
    //   282: ishl
    //   283: ior
    //   284: goto -> 817
    //   287: sipush #251
    //   290: iadd
    //   291: goto -> 70
    //   294: goto -> 450
    //   297: ldc 1211561876
    //   299: goto -> 278
    //   302: isub
    //   303: goto -> 773
    //   306: swap
    //   307: dup
    //   308: invokevirtual length : ()I
    //   311: swap
    //   312: dup_x2
    //   313: pop
    //   314: goto -> 526
    //   317: isub
    //   318: goto -> 1219
    //   321: ldc 1896267978
    //   323: goto -> 1000
    //   326: bipush #70
    //   328: goto -> 915
    //   331: isub
    //   332: goto -> 763
    //   335: isub
    //   336: goto -> 515
    //   339: swap
    //   340: dup
    //   341: invokevirtual length : ()I
    //   344: swap
    //   345: dup_x2
    //   346: pop
    //   347: goto -> 1146
    //   350: ishr
    //   351: swap
    //   352: iconst_5
    //   353: goto -> 282
    //   356: ldc -1249712634
    //   358: goto -> 1190
    //   361: ishr
    //   362: swap
    //   363: bipush #7
    //   365: goto -> 32
    //   368: dup
    //   369: ifnonnull -> 678
    //   372: goto -> 482
    //   375: dup2
    //   376: goto -> 1165
    //   379: iadd
    //   380: goto -> 751
    //   383: ixor
    //   384: goto -> 717
    //   387: ldc 665325527
    //   389: goto -> 1028
    //   392: ldc 188813079
    //   394: imul
    //   395: goto -> 335
    //   398: ixor
    //   399: goto -> 1184
    //   402: aload_0
    //   403: aload #7
    //   405: aload #6
    //   407: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   410: goto -> 678
    //   413: iand
    //   414: goto -> 779
    //   417: ldc 837883018
    //   419: goto -> 170
    //   422: bipush #13
    //   424: goto -> 1279
    //   427: ior
    //   428: goto -> 743
    //   431: sipush #239
    //   434: iadd
    //   435: goto -> 239
    //   438: ldc_w 1547887091
    //   441: goto -> 392
    //   444: ishr
    //   445: swap
    //   446: iconst_4
    //   447: goto -> 701
    //   450: aload_3
    //   451: iconst_4
    //   452: aaload
    //   453: checkcast java/lang/Integer
    //   456: invokevirtual intValue : ()I
    //   459: istore #10
    //   461: goto -> 617
    //   464: ldc_w 1518215673
    //   467: goto -> 1117
    //   470: if_icmpge -> 110
    //   473: goto -> 200
    //   476: sipush #179
    //   479: goto -> 859
    //   482: pop
    //   483: goto -> 1085
    //   486: aload_0
    //   487: aload #7
    //   489: aload #5
    //   491: aload #6
    //   493: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   496: goto -> 678
    //   499: ixor
    //   500: goto -> 387
    //   503: ior
    //   504: goto -> 591
    //   507: isub
    //   508: goto -> 1171
    //   511: dup
    //   512: goto -> 23
    //   515: iconst_0
    //   516: goto -> 996
    //   519: dup
    //   520: ldc_w 65520
    //   523: goto -> 3
    //   526: dup2
    //   527: goto -> 250
    //   530: iand
    //   531: iconst_5
    //   532: goto -> 904
    //   535: iadd
    //   536: goto -> 748
    //   539: ldc_w 1626688862
    //   542: goto -> 102
    //   545: ldc_w 1264797753
    //   548: goto -> 729
    //   551: bipush #127
    //   553: goto -> 1327
    //   556: ishr
    //   557: swap
    //   558: bipush #6
    //   560: goto -> 106
    //   563: ldc_w 1378820516
    //   566: goto -> 302
    //   569: sipush #171
    //   572: ixor
    //   573: goto -> 519
    //   576: goto -> 306
    //   579: ldc 64512
    //   581: goto -> 739
    //   584: sipush #238
    //   587: isub
    //   588: goto -> 14
    //   591: bipush #95
    //   593: goto -> 1024
    //   596: iconst_1
    //   597: ior
    //   598: goto -> 891
    //   601: iand
    //   602: goto -> 422
    //   605: ixor
    //   606: goto -> 539
    //   609: i2c
    //   610: goto -> 928
    //   613: iadd
    //   614: goto -> 417
    //   617: getstatic kxg.uer : [Ljava/lang/invoke/MethodHandle;
    //   620: iload #10
    //   622: goto -> 225
    //   625: ishl
    //   626: ior
    //   627: goto -> 1229
    //   630: i2c
    //   631: goto -> 1197
    //   634: sipush #206
    //   637: iadd
    //   638: goto -> 551
    //   641: ldc_w 378843581
    //   644: goto -> 605
    //   647: iadd
    //   648: goto -> 1251
    //   651: dup2
    //   652: invokevirtual charAt : (I)C
    //   655: goto -> 584
    //   658: dup
    //   659: ldc 61440
    //   661: goto -> 1316
    //   664: ixor
    //   665: goto -> 923
    //   668: ishl
    //   669: ior
    //   670: goto -> 1285
    //   673: iand
    //   674: imul
    //   675: goto -> 596
    //   678: dup
    //   679: getstatic kxg.uer : [Ljava/lang/invoke/MethodHandle;
    //   682: swap
    //   683: iload #10
    //   685: goto -> 37
    //   688: dup2
    //   689: invokevirtual charAt : (I)C
    //   692: goto -> 1272
    //   695: ldc_w 183490979
    //   698: goto -> 613
    //   701: ishl
    //   702: ior
    //   703: goto -> 431
    //   706: new java/lang/UnsupportedOperationException
    //   709: dup
    //   710: ldc_w 'Unsupported handle type!'
    //   713: invokespecial <init> : (Ljava/lang/String;)V
    //   716: athrow
    //   717: ldc_w 721413500
    //   720: goto -> 1036
    //   723: ishr
    //   724: swap
    //   725: iconst_0
    //   726: goto -> 668
    //   729: ixor
    //   730: goto -> 1059
    //   733: ishr
    //   734: swap
    //   735: iconst_1
    //   736: goto -> 1322
    //   739: iand
    //   740: goto -> 234
    //   743: bipush #122
    //   745: goto -> 331
    //   748: goto -> 339
    //   751: ldc 2058272920
    //   753: goto -> 1331
    //   756: iconst_0
    //   757: goto -> 1010
    //   760: goto -> 779
    //   763: bipush #61
    //   765: goto -> 246
    //   768: ishl
    //   769: ior
    //   770: goto -> 287
    //   773: ldc_w 966039465
    //   776: goto -> 507
    //   779: swap
    //   780: dup
    //   781: invokevirtual length : ()I
    //   784: swap
    //   785: dup_x2
    //   786: pop
    //   787: goto -> 375
    //   790: dup
    //   791: goto -> 880
    //   794: dup
    //   795: ldc_w 65504
    //   798: goto -> 530
    //   801: ishr
    //   802: swap
    //   803: iconst_4
    //   804: goto -> 768
    //   807: ldc_w -1037974485
    //   810: goto -> 413
    //   813: iadd
    //   814: goto -> 576
    //   817: bipush #12
    //   819: isub
    //   820: goto -> 658
    //   823: bipush #16
    //   825: goto -> 863
    //   828: ldc_w 590591744
    //   831: goto -> 217
    //   834: pop
    //   835: goto -> 1004
    //   838: ldc 1211561876
    //   840: goto -> 28
    //   843: aload_2
    //   844: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   847: goto -> 1014
    //   850: ixor
    //   851: goto -> 321
    //   854: ldc 1491196051
    //   856: goto -> 180
    //   859: ixor
    //   860: goto -> 919
    //   863: ishr
    //   864: swap
    //   865: iconst_0
    //   866: goto -> 204
    //   869: dup
    //   870: ldc_w 32768
    //   873: goto -> 1266
    //   876: pop
    //   877: goto -> 1140
    //   880: ishl
    //   881: goto -> 1241
    //   884: sipush #236
    //   887: isub
    //   888: goto -> 569
    //   891: ldc_w 1095255073
    //   894: iand
    //   895: goto -> 813
    //   898: ldc_w 183490979
    //   901: goto -> 221
    //   904: ishr
    //   905: swap
    //   906: bipush #11
    //   908: goto -> 625
    //   911: isub
    //   912: goto -> 828
    //   915: isub
    //   916: goto -> 630
    //   919: dup
    //   920: goto -> 756
    //   923: ldc 1896267978
    //   925: goto -> 379
    //   928: dup
    //   929: dup2_x2
    //   930: pop2
    //   931: dup2_x2
    //   932: dup2_x1
    //   933: pop2
    //   934: invokevirtual setCharAt : (IC)V
    //   937: goto -> 834
    //   940: lookupswitch default -> 706, 228812716 -> 52, 564997362 -> 402, 944061274 -> 486, 1630111881 -> 1044, 1890011735 -> 52
    //   992: pop
    //   993: goto -> 1177
    //   996: ior
    //   997: goto -> 42
    //   1000: iadd
    //   1001: goto -> 268
    //   1004: ldc_w 1416751546
    //   1007: goto -> 1150
    //   1010: iand
    //   1011: goto -> 823
    //   1014: astore_0
    //   1015: new java/lang/invoke/MutableCallSite
    //   1018: dup
    //   1019: aload_0
    //   1020: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1023: areturn
    //   1024: ixor
    //   1025: goto -> 1225
    //   1028: iadd
    //   1029: goto -> 191
    //   1032: ixor
    //   1033: goto -> 1127
    //   1036: ixor
    //   1037: goto -> 695
    //   1040: isub
    //   1041: goto -> 940
    //   1044: aload_0
    //   1045: aload #7
    //   1047: aload #5
    //   1049: aload #6
    //   1051: ldc kxg
    //   1053: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1056: goto -> 678
    //   1059: ldc_w 1173329103
    //   1062: goto -> 499
    //   1065: pop2
    //   1066: invokevirtual toString : ()Ljava/lang/String;
    //   1069: iconst_0
    //   1070: ldc kxg
    //   1072: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1075: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1078: astore #7
    //   1080: iload #4
    //   1082: goto -> 641
    //   1085: aload_3
    //   1086: iconst_0
    //   1087: aaload
    //   1088: checkcast java/lang/Integer
    //   1091: invokevirtual intValue : ()I
    //   1094: istore #4
    //   1096: aload_3
    //   1097: iconst_1
    //   1098: aaload
    //   1099: checkcast java/lang/String
    //   1102: new java/lang/StringBuilder
    //   1105: dup
    //   1106: dup2_x1
    //   1107: pop2
    //   1108: invokespecial <init> : (Ljava/lang/String;)V
    //   1111: ldc_w -630267265
    //   1114: goto -> 1291
    //   1117: iadd
    //   1118: goto -> 563
    //   1121: ldc_w 480902156
    //   1124: goto -> 383
    //   1127: ldc 964989652
    //   1129: goto -> 850
    //   1132: iadd
    //   1133: goto -> 854
    //   1136: i2c
    //   1137: goto -> 90
    //   1140: ldc_w 1125566084
    //   1143: goto -> 65
    //   1146: dup2
    //   1147: goto -> 470
    //   1150: dup
    //   1151: ishl
    //   1152: goto -> 76
    //   1155: iand
    //   1156: bipush #11
    //   1158: goto -> 350
    //   1161: pop
    //   1162: goto -> 356
    //   1165: if_icmpge -> 136
    //   1168: goto -> 992
    //   1171: ldc_w 970168401
    //   1174: goto -> 1040
    //   1177: dup2
    //   1178: invokevirtual charAt : (I)C
    //   1181: goto -> 634
    //   1184: ldc_w 721413500
    //   1187: goto -> 256
    //   1190: ldc_w -1107582444
    //   1193: dup_x1
    //   1194: goto -> 673
    //   1197: dup
    //   1198: dup2_x2
    //   1199: pop2
    //   1200: dup2_x2
    //   1201: dup2_x1
    //   1202: pop2
    //   1203: invokevirtual setCharAt : (IC)V
    //   1206: goto -> 876
    //   1209: iadd
    //   1210: goto -> 47
    //   1213: iand
    //   1214: bipush #12
    //   1216: goto -> 801
    //   1219: ldc_w -651375132
    //   1222: goto -> 19
    //   1225: dup
    //   1226: goto -> 579
    //   1229: bipush #20
    //   1231: iadd
    //   1232: goto -> 1310
    //   1235: ldc_w 480902156
    //   1238: goto -> 398
    //   1241: iconst_0
    //   1242: goto -> 1339
    //   1245: iand
    //   1246: bipush #9
    //   1248: goto -> 361
    //   1251: swap
    //   1252: aastore
    //   1253: goto -> 843
    //   1256: iadd
    //   1257: goto -> 838
    //   1260: bipush #57
    //   1262: isub
    //   1263: goto -> 609
    //   1266: iand
    //   1267: bipush #15
    //   1269: goto -> 733
    //   1272: sipush #159
    //   1275: isub
    //   1276: goto -> 174
    //   1279: ishr
    //   1280: swap
    //   1281: iconst_3
    //   1282: goto -> 260
    //   1285: dup
    //   1286: ldc 63488
    //   1288: goto -> 1155
    //   1291: ldc_w -1220859009
    //   1294: goto -> 911
    //   1297: ldc_w 106589747
    //   1300: iand
    //   1301: goto -> 535
    //   1304: iand
    //   1305: bipush #16
    //   1307: goto -> 723
    //   1310: bipush #88
    //   1312: isub
    //   1313: goto -> 1136
    //   1316: iand
    //   1317: bipush #12
    //   1319: goto -> 444
    //   1322: ishl
    //   1323: ior
    //   1324: goto -> 1260
    //   1327: isub
    //   1328: goto -> 511
    //   1331: iadd
    //   1332: goto -> 297
    //   1335: iand
    //   1336: goto -> 306
    //   1339: ior
    //   1340: goto -> 807
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 745
    //   3: bipush #30
    //   5: goto -> 228
    //   8: sipush #172
    //   11: goto -> 1389
    //   14: ldc_w 1699137363
    //   17: goto -> 1401
    //   20: goto -> 899
    //   23: ior
    //   24: goto -> 1244
    //   27: aload_3
    //   28: iconst_0
    //   29: aaload
    //   30: checkcast java/lang/Integer
    //   33: invokevirtual intValue : ()I
    //   36: istore #4
    //   38: aload_3
    //   39: iconst_1
    //   40: aaload
    //   41: checkcast java/lang/String
    //   44: new java/lang/StringBuilder
    //   47: dup
    //   48: dup2_x1
    //   49: pop2
    //   50: invokespecial <init> : (Ljava/lang/String;)V
    //   53: ldc_w -1622943708
    //   56: goto -> 854
    //   59: iconst_3
    //   60: ishr
    //   61: goto -> 1393
    //   64: dup2
    //   65: goto -> 364
    //   68: iand
    //   69: goto -> 667
    //   72: isub
    //   73: goto -> 552
    //   76: ishr
    //   77: swap
    //   78: iconst_5
    //   79: goto -> 1351
    //   82: ixor
    //   83: goto -> 8
    //   86: dup
    //   87: iand
    //   88: goto -> 686
    //   91: iadd
    //   92: goto -> 925
    //   95: bipush #112
    //   97: goto -> 780
    //   100: ixor
    //   101: goto -> 506
    //   104: ldc_w 32768
    //   107: goto -> 196
    //   110: bipush #125
    //   112: goto -> 82
    //   115: dup
    //   116: goto -> 177
    //   119: iadd
    //   120: goto -> 759
    //   123: ixor
    //   124: goto -> 790
    //   127: dup2
    //   128: goto -> 1300
    //   131: ior
    //   132: goto -> 1138
    //   135: astore_0
    //   136: new java/lang/invoke/MutableCallSite
    //   139: dup
    //   140: aload_0
    //   141: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   144: areturn
    //   145: ixor
    //   146: goto -> 1117
    //   149: ldc_w -1992615275
    //   152: iand
    //   153: goto -> 1276
    //   156: iadd
    //   157: goto -> 910
    //   160: isub
    //   161: goto -> 1221
    //   164: iadd
    //   165: goto -> 387
    //   168: bipush #6
    //   170: goto -> 1208
    //   173: dup
    //   174: goto -> 1001
    //   177: dup2_x2
    //   178: pop2
    //   179: dup2_x2
    //   180: dup2_x1
    //   181: pop2
    //   182: invokevirtual setCharAt : (IC)V
    //   185: goto -> 440
    //   188: isub
    //   189: goto -> 620
    //   192: ixor
    //   193: goto -> 434
    //   196: iand
    //   197: goto -> 1239
    //   200: ixor
    //   201: goto -> 232
    //   204: aaload
    //   205: goto -> 1010
    //   208: ior
    //   209: goto -> 591
    //   212: bipush #16
    //   214: ishr
    //   215: goto -> 733
    //   218: ldc_w 2011247917
    //   221: goto -> 1078
    //   224: ishl
    //   225: goto -> 602
    //   228: ixor
    //   229: goto -> 722
    //   232: ldc_w 910128153
    //   235: goto -> 156
    //   238: ldc_w 74415967
    //   241: goto -> 486
    //   244: ldc_w 1822055585
    //   247: goto -> 192
    //   250: pop2
    //   251: invokevirtual toString : ()Ljava/lang/String;
    //   254: astore #5
    //   256: aload_3
    //   257: iconst_2
    //   258: aaload
    //   259: checkcast java/lang/String
    //   262: new java/lang/StringBuilder
    //   265: dup
    //   266: dup2_x1
    //   267: pop2
    //   268: invokespecial <init> : (Ljava/lang/String;)V
    //   271: ldc_w -955995311
    //   274: goto -> 1370
    //   277: ixor
    //   278: goto -> 872
    //   281: pop2
    //   282: invokevirtual toString : ()Ljava/lang/String;
    //   285: iconst_0
    //   286: ldc kxg
    //   288: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   291: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   294: astore #6
    //   296: aload_3
    //   297: iconst_3
    //   298: aaload
    //   299: checkcast java/lang/String
    //   302: new java/lang/StringBuilder
    //   305: dup
    //   306: dup2_x1
    //   307: pop2
    //   308: invokespecial <init> : (Ljava/lang/String;)V
    //   311: ldc_w -1163746151
    //   314: goto -> 448
    //   317: iadd
    //   318: goto -> 998
    //   321: swap
    //   322: dup
    //   323: invokevirtual length : ()I
    //   326: swap
    //   327: dup_x2
    //   328: pop
    //   329: goto -> 64
    //   332: goto -> 27
    //   335: ixor
    //   336: goto -> 14
    //   339: dup
    //   340: ldc_w 65472
    //   343: goto -> 866
    //   346: imul
    //   347: goto -> 739
    //   350: getstatic kxg.uer : [Ljava/lang/invoke/MethodHandle;
    //   353: iload #10
    //   355: goto -> 238
    //   358: ldc_w 1984295285
    //   361: goto -> 100
    //   364: if_icmpge -> 281
    //   367: goto -> 718
    //   370: pop
    //   371: goto -> 1127
    //   374: swap
    //   375: bipush #11
    //   377: ishl
    //   378: goto -> 208
    //   381: ldc_w 65472
    //   384: goto -> 832
    //   387: bipush #123
    //   389: goto -> 1249
    //   392: ixor
    //   393: goto -> 358
    //   396: ldc_w 555638065
    //   399: goto -> 444
    //   402: sipush #250
    //   405: goto -> 1359
    //   408: bipush #69
    //   410: goto -> 1173
    //   413: ldc_w 1213202753
    //   416: goto -> 68
    //   419: ixor
    //   420: goto -> 455
    //   423: ldc_w 542134410
    //   426: goto -> 1385
    //   429: ishl
    //   430: ior
    //   431: goto -> 1162
    //   434: ldc_w 293240674
    //   437: goto -> 850
    //   440: pop
    //   441: goto -> 1270
    //   444: ixor
    //   445: goto -> 1194
    //   448: dup
    //   449: goto -> 478
    //   452: goto -> 321
    //   455: sipush #159
    //   458: goto -> 691
    //   461: bipush #31
    //   463: isub
    //   464: goto -> 643
    //   467: swap
    //   468: dup
    //   469: invokevirtual length : ()I
    //   472: swap
    //   473: dup_x2
    //   474: pop
    //   475: goto -> 548
    //   478: ishr
    //   479: goto -> 1316
    //   482: dup
    //   483: goto -> 381
    //   486: ixor
    //   487: goto -> 784
    //   490: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   493: goto -> 1329
    //   496: ldc_w 806705055
    //   499: goto -> 119
    //   502: ior
    //   503: goto -> 402
    //   506: lookupswitch default -> 671, 4609672 -> 1264, 763071459 -> 490, 1091670613 -> 765, 1711451570 -> 1095
    //   548: dup2
    //   549: goto -> 1341
    //   552: ldc_w 245367033
    //   555: goto -> 906
    //   558: ishr
    //   559: swap
    //   560: iconst_1
    //   561: goto -> 755
    //   564: iconst_0
    //   565: goto -> 632
    //   568: dup2_x2
    //   569: pop2
    //   570: dup2_x2
    //   571: dup2_x1
    //   572: pop2
    //   573: invokevirtual setCharAt : (IC)V
    //   576: goto -> 836
    //   579: pop
    //   580: goto -> 332
    //   583: isub
    //   584: goto -> 204
    //   587: dup
    //   588: goto -> 840
    //   591: bipush #69
    //   593: goto -> 419
    //   596: ldc_w 801971364
    //   599: goto -> 413
    //   602: ldc_w 2114363113
    //   605: goto -> 1049
    //   608: ldc_w 316880216
    //   611: goto -> 1374
    //   614: ldc_w 1440672061
    //   617: goto -> 72
    //   620: i2c
    //   621: goto -> 115
    //   624: iadd
    //   625: goto -> 701
    //   628: ishl
    //   629: goto -> 1405
    //   632: ior
    //   633: goto -> 423
    //   636: ldc_w 65504
    //   639: iand
    //   640: goto -> 1259
    //   643: sipush #206
    //   646: iadd
    //   647: goto -> 987
    //   650: sipush #247
    //   653: goto -> 916
    //   656: isub
    //   657: goto -> 608
    //   660: sipush #195
    //   663: iadd
    //   664: goto -> 339
    //   667: iconst_1
    //   668: goto -> 131
    //   671: new java/lang/UnsupportedOperationException
    //   674: dup
    //   675: ldc_w 'Unsupported handle type!'
    //   678: invokespecial <init> : (Ljava/lang/String;)V
    //   681: athrow
    //   682: iadd
    //   683: goto -> 1215
    //   686: iconst_0
    //   687: ior
    //   688: goto -> 149
    //   691: ixor
    //   692: goto -> 110
    //   695: ldc_w -1429590092
    //   698: goto -> 895
    //   701: ldc_w 1601616583
    //   704: goto -> 160
    //   707: i2c
    //   708: goto -> 1355
    //   711: ishr
    //   712: swap
    //   713: bipush #11
    //   715: goto -> 890
    //   718: pop
    //   719: goto -> 1378
    //   722: bipush #88
    //   724: goto -> 188
    //   727: ldc_w 1123107933
    //   730: goto -> 392
    //   733: swap
    //   734: iconst_0
    //   735: ishl
    //   736: goto -> 1091
    //   739: ldc_w 2113642972
    //   742: goto -> 1321
    //   745: goto -> 1177
    //   748: dup2
    //   749: invokevirtual charAt : (I)C
    //   752: goto -> 587
    //   755: ishl
    //   756: goto -> 502
    //   759: ldc_w 1601616583
    //   762: goto -> 1123
    //   765: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   768: goto -> 1329
    //   771: iand
    //   772: iconst_1
    //   773: goto -> 1028
    //   776: dup
    //   777: goto -> 931
    //   780: ixor
    //   781: goto -> 408
    //   784: ldc_w 910128153
    //   787: goto -> 682
    //   790: ldc_w 1749295140
    //   793: goto -> 1113
    //   796: ldc_w 1534405941
    //   799: goto -> 695
    //   802: ldc_w 1749295140
    //   805: goto -> 145
    //   808: bipush #11
    //   810: goto -> 76
    //   813: ior
    //   814: goto -> 860
    //   817: ishr
    //   818: swap
    //   819: iconst_2
    //   820: goto -> 429
    //   823: ishl
    //   824: ior
    //   825: goto -> 1280
    //   828: ixor
    //   829: goto -> 802
    //   832: iand
    //   833: goto -> 168
    //   836: pop
    //   837: goto -> 596
    //   840: iconst_0
    //   841: iand
    //   842: goto -> 212
    //   845: bipush #57
    //   847: goto -> 1169
    //   850: ixor
    //   851: goto -> 1059
    //   854: ldc_w -711685505
    //   857: goto -> 346
    //   860: sipush #214
    //   863: goto -> 164
    //   866: iand
    //   867: bipush #6
    //   869: goto -> 1363
    //   872: swap
    //   873: dup
    //   874: invokevirtual length : ()I
    //   877: swap
    //   878: dup_x2
    //   879: pop
    //   880: goto -> 127
    //   883: ldc_w 160329313
    //   886: ior
    //   887: goto -> 1286
    //   890: ishl
    //   891: ior
    //   892: goto -> 461
    //   895: ixor
    //   896: goto -> 224
    //   899: aload_2
    //   900: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   903: goto -> 135
    //   906: ixor
    //   907: goto -> 218
    //   910: ldc_w 1722935697
    //   913: goto -> 123
    //   916: isub
    //   917: goto -> 983
    //   920: iand
    //   921: iconst_5
    //   922: goto -> 711
    //   925: ldc_w 1456646275
    //   928: goto -> 994
    //   931: ldc_w 32768
    //   934: goto -> 972
    //   937: ldc_w 1447329825
    //   940: goto -> 86
    //   943: pop2
    //   944: invokevirtual toString : ()Ljava/lang/String;
    //   947: ldc kxg
    //   949: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   952: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   955: invokevirtual returnType : ()Ljava/lang/Class;
    //   958: astore #7
    //   960: aload_0
    //   961: aload #6
    //   963: aload #5
    //   965: aload #7
    //   967: iload #4
    //   969: goto -> 244
    //   972: iand
    //   973: goto -> 1148
    //   976: dup
    //   977: ldc_w 49152
    //   980: goto -> 1227
    //   983: dup
    //   984: goto -> 104
    //   987: sipush #168
    //   990: iadd
    //   991: goto -> 660
    //   994: ixor
    //   995: goto -> 1107
    //   998: goto -> 872
    //   1001: ldc 63488
    //   1003: goto -> 1144
    //   1006: isub
    //   1007: goto -> 650
    //   1010: dup
    //   1011: ifnonnull -> 1329
    //   1014: goto -> 579
    //   1017: dup2_x2
    //   1018: pop2
    //   1019: dup2_x2
    //   1020: dup2_x1
    //   1021: pop2
    //   1022: invokevirtual setCharAt : (IC)V
    //   1025: goto -> 1347
    //   1028: ishr
    //   1029: swap
    //   1030: bipush #15
    //   1032: goto -> 1065
    //   1035: ixor
    //   1036: goto -> 396
    //   1039: ldc_w 1687505846
    //   1042: goto -> 91
    //   1045: ishl
    //   1046: goto -> 813
    //   1049: ixor
    //   1050: goto -> 317
    //   1053: nop
    //   1054: nop
    //   1055: nop
    //   1056: nop
    //   1057: nop
    //   1058: athrow
    //   1059: ldc_w 1759569836
    //   1062: goto -> 1204
    //   1065: ishl
    //   1066: ior
    //   1067: goto -> 976
    //   1070: pop
    //   1071: goto -> 748
    //   1074: dup
    //   1075: goto -> 568
    //   1078: ixor
    //   1079: goto -> 1253
    //   1082: ldc_w 1456646275
    //   1085: goto -> 1035
    //   1088: goto -> 467
    //   1091: ior
    //   1092: goto -> 776
    //   1095: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1098: goto -> 1329
    //   1101: ldc_w 74415967
    //   1104: goto -> 200
    //   1107: ldc_w 555638065
    //   1110: goto -> 335
    //   1113: ixor
    //   1114: goto -> 496
    //   1117: ldc_w 806705055
    //   1120: goto -> 624
    //   1123: isub
    //   1124: goto -> 1039
    //   1127: dup2
    //   1128: invokevirtual charAt : (I)C
    //   1131: goto -> 1134
    //   1134: dup
    //   1135: goto -> 636
    //   1138: ldc_w 1973122845
    //   1141: goto -> 1153
    //   1144: iand
    //   1145: goto -> 808
    //   1148: bipush #15
    //   1150: goto -> 1294
    //   1153: iand
    //   1154: goto -> 1290
    //   1157: swap
    //   1158: aastore
    //   1159: goto -> 899
    //   1162: dup
    //   1163: ldc_w 65504
    //   1166: goto -> 920
    //   1169: iadd
    //   1170: goto -> 95
    //   1173: iadd
    //   1174: goto -> 3
    //   1177: iconst_0
    //   1178: istore #11
    //   1180: aload_3
    //   1181: iconst_4
    //   1182: aaload
    //   1183: checkcast java/lang/Integer
    //   1186: invokevirtual intValue : ()I
    //   1189: istore #10
    //   1191: goto -> 350
    //   1194: ldc_w 1699137363
    //   1197: goto -> 583
    //   1200: i2c
    //   1201: goto -> 1074
    //   1204: ixor
    //   1205: goto -> 614
    //   1208: ishr
    //   1209: swap
    //   1210: bipush #10
    //   1212: goto -> 1045
    //   1215: ldc_w 1722935697
    //   1218: goto -> 828
    //   1221: ldc_w 1687505846
    //   1224: goto -> 1337
    //   1227: iand
    //   1228: bipush #14
    //   1230: goto -> 817
    //   1233: dup
    //   1234: ldc 65534
    //   1236: goto -> 771
    //   1239: bipush #15
    //   1241: goto -> 558
    //   1244: bipush #92
    //   1246: goto -> 1006
    //   1249: isub
    //   1250: goto -> 845
    //   1253: ldc_w 104717519
    //   1256: goto -> 656
    //   1259: iconst_5
    //   1260: ishr
    //   1261: goto -> 374
    //   1264: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1267: goto -> 1329
    //   1270: ldc_w 1057181556
    //   1273: goto -> 796
    //   1276: iadd
    //   1277: goto -> 452
    //   1280: bipush #118
    //   1282: isub
    //   1283: goto -> 707
    //   1286: iand
    //   1287: goto -> 564
    //   1290: iadd
    //   1291: goto -> 1088
    //   1294: ishr
    //   1295: swap
    //   1296: iconst_1
    //   1297: goto -> 628
    //   1300: if_icmpge -> 943
    //   1303: goto -> 1070
    //   1306: dup
    //   1307: getstatic kxg.uer : [Ljava/lang/invoke/MethodHandle;
    //   1310: swap
    //   1311: iload #10
    //   1313: goto -> 1101
    //   1316: bipush #-35
    //   1318: goto -> 277
    //   1321: ixor
    //   1322: goto -> 467
    //   1325: dup
    //   1326: goto -> 1409
    //   1329: iload #11
    //   1331: ifeq -> 1306
    //   1334: goto -> 20
    //   1337: iadd
    //   1338: goto -> 1082
    //   1341: if_icmpge -> 250
    //   1344: goto -> 370
    //   1347: pop
    //   1348: goto -> 937
    //   1351: ishl
    //   1352: goto -> 23
    //   1355: dup
    //   1356: goto -> 1017
    //   1359: ixor
    //   1360: goto -> 1200
    //   1363: ishr
    //   1364: swap
    //   1365: bipush #10
    //   1367: goto -> 823
    //   1370: dup
    //   1371: goto -> 883
    //   1374: isub
    //   1375: goto -> 727
    //   1378: dup2
    //   1379: invokevirtual charAt : (I)C
    //   1382: goto -> 1325
    //   1385: iand
    //   1386: goto -> 321
    //   1389: iadd
    //   1390: goto -> 173
    //   1393: swap
    //   1394: bipush #13
    //   1396: ishl
    //   1397: ior
    //   1398: goto -> 1233
    //   1401: isub
    //   1402: goto -> 1157
    //   1405: ior
    //   1406: goto -> 482
    //   1409: ldc_w 65528
    //   1412: iand
    //   1413: goto -> 59
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\kxg.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */