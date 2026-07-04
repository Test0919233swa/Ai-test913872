import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum ou {
  bq, gd, co, nx;
  
  public String vc;
  
  public static final MethodHandle[] asw;
  
  ou(String paramString1) {
    this.vc = paramString1;
  }
  
  public String toString() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: areturn
    //   10: goto -> 3
  }
  
  static {
    // Byte code:
    //   0: ldc -916525345
    //   2: dup
    //   3: imul
    //   4: bipush #44
    //   6: ior
    //   7: ldc -2062511938
    //   9: iand
    //   10: anewarray java/lang/invoke/MethodHandle
    //   13: putstatic ou.asw : [Ljava/lang/invoke/MethodHandle;
    //   16: goto -> 269
    //   19: ldc 9511340
    //   21: dup
    //   22: isub
    //   23: iconst_0
    //   24: ior
    //   25: ldc 771463306
    //   27: iand
    //   28: ldc 'ￍﾶﾹￆﾵﾼ﾿ￍ'
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   35: checkcast java/lang/StringBuilder
    //   38: goto -> 41
    //   41: swap
    //   42: ldc -1076412654
    //   44: dup
    //   45: ishl
    //   46: bipush #8
    //   48: ior
    //   49: ldc 28526793
    //   51: iand
    //   52: dup2
    //   53: if_icmpge -> 384
    //   56: pop
    //   57: dup2
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   63: sipush #180
    //   66: isub
    //   67: sipush #201
    //   70: ixor
    //   71: sipush #218
    //   74: iadd
    //   75: sipush #165
    //   78: isub
    //   79: bipush #79
    //   81: iadd
    //   82: i2c
    //   83: dup
    //   84: dup2_x2
    //   85: pop2
    //   86: dup2_x2
    //   87: dup2_x1
    //   88: pop2
    //   89: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   94: pop
    //   95: ldc -1874237348
    //   97: ldc 1638413391
    //   99: isub
    //   100: ldc 782316556
    //   102: ixor
    //   103: iadd
    //   104: swap
    //   105: goto -> 41
    //   108: swap
    //   109: ldc -1173706315
    //   111: ldc 668277579
    //   113: ishr
    //   114: bipush #12
    //   116: ior
    //   117: ldc 530604
    //   119: iand
    //   120: dup2
    //   121: if_icmpge -> 355
    //   124: pop
    //   125: dup2
    //   126: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   131: dup
    //   132: ldc 65534
    //   134: iand
    //   135: iconst_1
    //   136: ishr
    //   137: swap
    //   138: bipush #15
    //   140: ishl
    //   141: ior
    //   142: iconst_0
    //   143: iadd
    //   144: dup
    //   145: ldc 63488
    //   147: iand
    //   148: bipush #11
    //   150: ishr
    //   151: swap
    //   152: iconst_5
    //   153: ishl
    //   154: ior
    //   155: dup
    //   156: ldc 64512
    //   158: iand
    //   159: bipush #10
    //   161: ishr
    //   162: swap
    //   163: bipush #6
    //   165: ishl
    //   166: ior
    //   167: bipush #90
    //   169: iadd
    //   170: i2c
    //   171: dup
    //   172: dup2_x2
    //   173: pop2
    //   174: dup2_x2
    //   175: dup2_x1
    //   176: pop2
    //   177: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   182: pop
    //   183: ldc 1660814894
    //   185: ldc -2008048017
    //   187: iushr
    //   188: iconst_1
    //   189: ior
    //   190: ldc 1561733123
    //   192: iand
    //   193: iadd
    //   194: swap
    //   195: goto -> 108
    //   198: pop2
    //   199: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   204: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
    //   209: checkcast ou
    //   212: putstatic ou.gd : Lou;
    //   215: ldc 1357702138
    //   217: dup
    //   218: ixor
    //   219: iconst_0
    //   220: ior
    //   221: ldc -1249253621
    //   223: iand
    //   224: ldc '嗀礼﨟﨟礼猪﨨益﨎﨑﨟'
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   231: checkcast java/lang/StringBuilder
    //   234: goto -> 727
    //   237: pop2
    //   238: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   243: iconst_2
    //   244: ldc 1667860443
    //   246: ldc -245739093
    //   248: dup_x1
    //   249: iadd
    //   250: iand
    //   251: iconst_0
    //   252: ior
    //   253: ldc 194347572
    //   255: iand
    //   256: ldc '␄縄蠄蠄縄稄㠄樄氄蠄'
    //   258: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   263: checkcast java/lang/StringBuilder
    //   266: goto -> 888
    //   269: goto -> 19
    //   272: swap
    //   273: ldc 763371969
    //   275: ldc -1502382513
    //   277: ior
    //   278: iconst_0
    //   279: ior
    //   280: ldc 262169
    //   282: iand
    //   283: dup2
    //   284: if_icmpge -> 198
    //   287: pop
    //   288: dup2
    //   289: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   294: sipush #180
    //   297: iadd
    //   298: dup
    //   299: ldc 49152
    //   301: iand
    //   302: bipush #14
    //   304: ishr
    //   305: swap
    //   306: iconst_2
    //   307: ishl
    //   308: ior
    //   309: dup
    //   310: iconst_0
    //   311: iand
    //   312: bipush #16
    //   314: ishr
    //   315: swap
    //   316: iconst_0
    //   317: ishl
    //   318: ior
    //   319: sipush #231
    //   322: ixor
    //   323: sipush #211
    //   326: ixor
    //   327: i2c
    //   328: dup
    //   329: dup2_x2
    //   330: pop2
    //   331: dup2_x2
    //   332: dup2_x1
    //   333: pop2
    //   334: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   339: pop
    //   340: ldc 531539570
    //   342: ldc 2054746342
    //   344: ior
    //   345: iconst_1
    //   346: ior
    //   347: ldc -2147481591
    //   349: iand
    //   350: iadd
    //   351: swap
    //   352: goto -> 272
    //   355: pop2
    //   356: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   361: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
    //   366: checkcast ou
    //   369: putstatic ou.nx : Lou;
    //   372: <illegal opcode> JNT : ()[Lou;
    //   377: checkcast [Lou;
    //   380: putstatic ou.wd : [Lou;
    //   383: return
    //   384: pop2
    //   385: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   390: iconst_0
    //   391: ldc 439342244
    //   393: ldc 114699635
    //   395: iadd
    //   396: iconst_0
    //   397: ior
    //   398: ldc 518075776
    //   400: iand
    //   401: ldc 'ᕺዚዺჺᙺរឺᅺ'
    //   403: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   408: checkcast java/lang/StringBuilder
    //   411: goto -> 447
    //   414: pop2
    //   415: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   420: iconst_1
    //   421: ldc -1719185498
    //   423: ldc -581786387
    //   425: ldc -1190157085
    //   427: ixor
    //   428: iushr
    //   429: iconst_0
    //   430: ior
    //   431: ldc -1576202078
    //   433: iand
    //   434: ldc '､뽢｝ｑ罥㽣뽠｣｜'
    //   436: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   441: checkcast java/lang/StringBuilder
    //   444: goto -> 272
    //   447: swap
    //   448: ldc -1927078336
    //   450: ldc 925458422
    //   452: iushr
    //   453: bipush #8
    //   455: ior
    //   456: ldc 642699720
    //   458: iand
    //   459: dup2
    //   460: if_icmpge -> 519
    //   463: pop
    //   464: dup2
    //   465: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   470: bipush #6
    //   472: iadd
    //   473: dup
    //   474: ldc 65504
    //   476: iand
    //   477: iconst_5
    //   478: ishr
    //   479: swap
    //   480: bipush #11
    //   482: ishl
    //   483: ior
    //   484: bipush #9
    //   486: isub
    //   487: bipush #40
    //   489: ixor
    //   490: bipush #55
    //   492: isub
    //   493: i2c
    //   494: dup
    //   495: dup2_x2
    //   496: pop2
    //   497: dup2_x2
    //   498: dup2_x1
    //   499: pop2
    //   500: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   505: pop
    //   506: ldc -1742447032
    //   508: ldc 399640184
    //   510: ishr
    //   511: bipush #-103
    //   513: ixor
    //   514: iadd
    //   515: swap
    //   516: goto -> 447
    //   519: pop2
    //   520: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   525: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
    //   530: checkcast ou
    //   533: putstatic ou.bq : Lou;
    //   536: ldc 1989110999
    //   538: ldc 478652064
    //   540: ldc -439502844
    //   542: iushr
    //   543: ior
    //   544: ldc 2010087167
    //   546: ixor
    //   547: ldc 'ʁȺʅʊʃȠȲȝʁ'
    //   549: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   554: checkcast java/lang/StringBuilder
    //   557: goto -> 816
    //   560: pop2
    //   561: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   566: iconst_3
    //   567: ldc_w -1310166386
    //   570: ldc_w -1473655608
    //   573: iushr
    //   574: iconst_0
    //   575: ior
    //   576: ldc_w -771222012
    //   579: iand
    //   580: ldc_w '憎ՀڀڀՀӀ︿π̀΀ڀ'
    //   583: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   588: checkcast java/lang/StringBuilder
    //   591: goto -> 108
    //   594: swap
    //   595: ldc_w 1842932875
    //   598: dup
    //   599: ixor
    //   600: bipush #12
    //   602: ixor
    //   603: dup2
    //   604: if_icmpge -> 560
    //   607: pop
    //   608: dup2
    //   609: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   614: dup
    //   615: ldc_w 57344
    //   618: iand
    //   619: bipush #13
    //   621: ishr
    //   622: swap
    //   623: iconst_3
    //   624: ishl
    //   625: ior
    //   626: sipush #250
    //   629: ixor
    //   630: dup
    //   631: ldc_w 65408
    //   634: iand
    //   635: bipush #7
    //   637: ishr
    //   638: swap
    //   639: bipush #9
    //   641: ishl
    //   642: ior
    //   643: sipush #237
    //   646: ixor
    //   647: bipush #76
    //   649: ixor
    //   650: i2c
    //   651: dup
    //   652: dup2_x2
    //   653: pop2
    //   654: dup2_x2
    //   655: dup2_x1
    //   656: pop2
    //   657: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   662: pop
    //   663: ldc_w -1858057580
    //   666: ldc_w 255231890
    //   669: ldc_w 650652331
    //   672: iadd
    //   673: imul
    //   674: iconst_1
    //   675: ior
    //   676: ldc_w 76223121
    //   679: iand
    //   680: iadd
    //   681: swap
    //   682: goto -> 594
    //   685: pop2
    //   686: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   691: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
    //   696: checkcast ou
    //   699: putstatic ou.co : Lou;
    //   702: ldc_w -43471313
    //   705: ldc_w 1527276733
    //   708: iadd
    //   709: ldc_w 1483805420
    //   712: ixor
    //   713: ldc_w '丯仿住住仿仟俿伯亟乿亏住'
    //   716: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   721: checkcast java/lang/StringBuilder
    //   724: goto -> 594
    //   727: swap
    //   728: ldc_w 1946862430
    //   731: ldc_w -365031900
    //   734: ishl
    //   735: bipush #11
    //   737: ior
    //   738: ldc_w 739426315
    //   741: iand
    //   742: dup2
    //   743: if_icmpge -> 237
    //   746: pop
    //   747: dup2
    //   748: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   753: bipush #97
    //   755: ixor
    //   756: dup
    //   757: ldc_w 65528
    //   760: iand
    //   761: iconst_3
    //   762: ishr
    //   763: swap
    //   764: bipush #13
    //   766: ishl
    //   767: ior
    //   768: sipush #180
    //   771: ixor
    //   772: dup
    //   773: ldc_w 57344
    //   776: iand
    //   777: bipush #13
    //   779: ishr
    //   780: swap
    //   781: iconst_3
    //   782: ishl
    //   783: ior
    //   784: bipush #118
    //   786: iadd
    //   787: i2c
    //   788: dup
    //   789: dup2_x2
    //   790: pop2
    //   791: dup2_x2
    //   792: dup2_x1
    //   793: pop2
    //   794: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   799: pop
    //   800: ldc_w -2119254926
    //   803: ldc_w 1335812421
    //   806: imul
    //   807: ldc_w 68484283
    //   810: ixor
    //   811: iadd
    //   812: swap
    //   813: goto -> 727
    //   816: swap
    //   817: ldc_w -1091088544
    //   820: ldc_w -1431806826
    //   823: iand
    //   824: ldc_w -1432335351
    //   827: ixor
    //   828: dup2
    //   829: if_icmpge -> 414
    //   832: pop
    //   833: dup2
    //   834: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   839: sipush #155
    //   842: isub
    //   843: sipush #228
    //   846: ixor
    //   847: sipush #181
    //   850: ixor
    //   851: sipush #245
    //   854: isub
    //   855: sipush #150
    //   858: ixor
    //   859: i2c
    //   860: dup
    //   861: dup2_x2
    //   862: pop2
    //   863: dup2_x2
    //   864: dup2_x1
    //   865: pop2
    //   866: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   871: pop
    //   872: ldc_w -1565399945
    //   875: ldc_w 1131871061
    //   878: iushr
    //   879: sipush #1300
    //   882: ixor
    //   883: iadd
    //   884: swap
    //   885: goto -> 816
    //   888: swap
    //   889: ldc_w 1004225589
    //   892: ldc_w -952854976
    //   895: iushr
    //   896: ldc_w 1004225598
    //   899: ixor
    //   900: dup2
    //   901: if_icmpge -> 685
    //   904: pop
    //   905: dup2
    //   906: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   911: dup
    //   912: ldc 64512
    //   914: iand
    //   915: bipush #10
    //   917: ishr
    //   918: swap
    //   919: bipush #6
    //   921: ishl
    //   922: ior
    //   923: sipush #252
    //   926: isub
    //   927: bipush #64
    //   929: iadd
    //   930: bipush #44
    //   932: isub
    //   933: dup
    //   934: ldc_w 32768
    //   937: iand
    //   938: bipush #15
    //   940: ishr
    //   941: swap
    //   942: iconst_1
    //   943: ishl
    //   944: ior
    //   945: i2c
    //   946: dup
    //   947: dup2_x2
    //   948: pop2
    //   949: dup2_x2
    //   950: dup2_x1
    //   951: pop2
    //   952: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   957: pop
    //   958: ldc_w -1398944230
    //   961: ldc_w 2006925026
    //   964: dup2
    //   965: ior
    //   966: isub
    //   967: ixor
    //   968: ldc_w -614272525
    //   971: ixor
    //   972: iadd
    //   973: swap
    //   974: goto -> 888
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 76
    //   3: aaload
    //   4: goto -> 694
    //   7: iadd
    //   8: goto -> 491
    //   11: ldc_w 1357044831
    //   14: goto -> 765
    //   17: ixor
    //   18: goto -> 127
    //   21: ior
    //   22: goto -> 1268
    //   25: ldc_w 730585388
    //   28: goto -> 583
    //   31: ldc_w -1778380789
    //   34: iand
    //   35: goto -> 1155
    //   38: iand
    //   39: bipush #12
    //   41: goto -> 1096
    //   44: ishr
    //   45: swap
    //   46: iconst_1
    //   47: goto -> 608
    //   50: bipush #57
    //   52: goto -> 66
    //   55: ldc_w 769497416
    //   58: goto -> 275
    //   61: bipush #57
    //   63: goto -> 532
    //   66: iadd
    //   67: goto -> 376
    //   70: ishr
    //   71: swap
    //   72: iconst_3
    //   73: goto -> 1041
    //   76: goto -> 962
    //   79: ixor
    //   80: goto -> 336
    //   83: iadd
    //   84: goto -> 792
    //   87: ldc_w 391741480
    //   90: goto -> 761
    //   93: isub
    //   94: goto -> 1311
    //   97: ldc_w 2052772959
    //   100: goto -> 1393
    //   103: ior
    //   104: goto -> 327
    //   107: ldc_w 2065404468
    //   110: goto -> 1356
    //   113: pop
    //   114: goto -> 501
    //   117: ixor
    //   118: goto -> 1149
    //   121: ldc_w 1841911815
    //   124: goto -> 938
    //   127: ldc_w 1100240043
    //   130: goto -> 612
    //   133: iadd
    //   134: goto -> 61
    //   137: dup
    //   138: ldc_w 65532
    //   141: goto -> 159
    //   144: isub
    //   145: goto -> 833
    //   148: iand
    //   149: iconst_1
    //   150: goto -> 1187
    //   153: ldc_w 234447353
    //   156: goto -> 1198
    //   159: iand
    //   160: iconst_2
    //   161: goto -> 1382
    //   164: ldc_w 234447353
    //   167: goto -> 1317
    //   170: iand
    //   171: goto -> 1159
    //   174: lookupswitch default -> 404, 30812439 -> 1045, 33989241 -> 342, 421624417 -> 342, 1499980648 -> 260, 1760078602 -> 359
    //   224: bipush #72
    //   226: goto -> 1115
    //   229: iadd
    //   230: goto -> 1035
    //   233: bipush #45
    //   235: goto -> 1003
    //   238: dup
    //   239: dup2_x2
    //   240: pop2
    //   241: dup2_x2
    //   242: dup2_x1
    //   243: pop2
    //   244: invokevirtual setCharAt : (IC)V
    //   247: goto -> 869
    //   250: iadd
    //   251: goto -> 717
    //   254: sipush #220
    //   257: goto -> 7
    //   260: aload_0
    //   261: aload #7
    //   263: aload #5
    //   265: aload #6
    //   267: ldc ou
    //   269: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   272: goto -> 508
    //   275: iadd
    //   276: goto -> 398
    //   279: pop2
    //   280: invokevirtual toString : ()Ljava/lang/String;
    //   283: iconst_0
    //   284: ldc ou
    //   286: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   289: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   292: astore #7
    //   294: iload #4
    //   296: goto -> 616
    //   299: sipush #154
    //   302: ixor
    //   303: goto -> 818
    //   306: sipush #137
    //   309: goto -> 912
    //   312: bipush #16
    //   314: goto -> 889
    //   317: iadd
    //   318: goto -> 906
    //   321: ldc_w 10028670
    //   324: goto -> 1229
    //   327: ldc_w -686553338
    //   330: goto -> 1111
    //   333: goto -> 895
    //   336: ldc_w 1942830222
    //   339: goto -> 1321
    //   342: aload_0
    //   343: aload #7
    //   345: aload #5
    //   347: aload #6
    //   349: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   352: goto -> 508
    //   355: ishl
    //   356: goto -> 1264
    //   359: aload_0
    //   360: aload #7
    //   362: aload #6
    //   364: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   367: goto -> 508
    //   370: if_icmpge -> 1233
    //   373: goto -> 595
    //   376: dup
    //   377: goto -> 980
    //   380: ldc_w -1466572411
    //   383: goto -> 170
    //   386: ldc_w 94997743
    //   389: goto -> 721
    //   392: ldc_w 32768
    //   395: goto -> 999
    //   398: ldc_w 2062040733
    //   401: goto -> 579
    //   404: new java/lang/UnsupportedOperationException
    //   407: dup
    //   408: ldc_w 'Unsupported handle type!'
    //   411: invokespecial <init> : (Ljava/lang/String;)V
    //   414: athrow
    //   415: iadd
    //   416: goto -> 1029
    //   419: if_icmpge -> 279
    //   422: goto -> 113
    //   425: ishl
    //   426: ior
    //   427: goto -> 299
    //   430: iconst_0
    //   431: goto -> 680
    //   434: iconst_1
    //   435: goto -> 1177
    //   438: swap
    //   439: dup
    //   440: invokevirtual length : ()I
    //   443: swap
    //   444: dup_x2
    //   445: pop
    //   446: goto -> 632
    //   449: bipush #13
    //   451: goto -> 70
    //   454: dup
    //   455: goto -> 651
    //   458: ixor
    //   459: goto -> 735
    //   462: iconst_1
    //   463: ior
    //   464: goto -> 31
    //   467: ldc_w -2141981842
    //   470: goto -> 107
    //   473: dup
    //   474: goto -> 1215
    //   477: dup2
    //   478: goto -> 370
    //   481: ior
    //   482: goto -> 1058
    //   485: ldc_w 1674764791
    //   488: goto -> 788
    //   491: sipush #135
    //   494: goto -> 250
    //   497: iadd
    //   498: goto -> 1119
    //   501: dup2
    //   502: invokevirtual charAt : (I)C
    //   505: goto -> 473
    //   508: dup
    //   509: getstatic ou.asw : [Ljava/lang/invoke/MethodHandle;
    //   512: swap
    //   513: iload #10
    //   515: goto -> 1376
    //   518: iand
    //   519: goto -> 312
    //   522: isub
    //   523: goto -> 306
    //   526: ldc_w 1942830222
    //   529: goto -> 802
    //   532: iadd
    //   533: goto -> 50
    //   536: dup
    //   537: goto -> 781
    //   540: pop2
    //   541: invokevirtual toString : ()Ljava/lang/String;
    //   544: ldc ou
    //   546: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   549: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   552: astore #6
    //   554: aload_3
    //   555: iconst_3
    //   556: aaload
    //   557: checkcast java/lang/String
    //   560: new java/lang/StringBuilder
    //   563: dup
    //   564: dup2_x1
    //   565: pop2
    //   566: invokespecial <init> : (Ljava/lang/String;)V
    //   569: ldc_w 18109043
    //   572: goto -> 883
    //   575: pop
    //   576: goto -> 932
    //   579: ixor
    //   580: goto -> 485
    //   583: isub
    //   584: goto -> 952
    //   587: iadd
    //   588: goto -> 153
    //   591: isub
    //   592: goto -> 11
    //   595: pop
    //   596: goto -> 769
    //   599: isub
    //   600: goto -> 25
    //   603: swap
    //   604: aastore
    //   605: goto -> 1062
    //   608: ishl
    //   609: goto -> 481
    //   612: ixor
    //   613: goto -> 87
    //   616: ldc_w 680782016
    //   619: goto -> 1332
    //   622: ldc_w 218539408
    //   625: goto -> 1225
    //   628: ixor
    //   629: goto -> 55
    //   632: dup2
    //   633: goto -> 1019
    //   636: swap
    //   637: dup
    //   638: invokevirtual length : ()I
    //   641: swap
    //   642: dup_x2
    //   643: pop
    //   644: goto -> 1389
    //   647: ishr
    //   648: goto -> 321
    //   651: dup2_x2
    //   652: pop2
    //   653: dup2_x2
    //   654: dup2_x1
    //   655: pop2
    //   656: invokevirtual setCharAt : (IC)V
    //   659: goto -> 575
    //   662: ldc_w 1702499675
    //   665: goto -> 628
    //   668: ixor
    //   669: goto -> 1260
    //   672: dup
    //   673: goto -> 798
    //   676: isub
    //   677: goto -> 725
    //   680: ishr
    //   681: swap
    //   682: bipush #16
    //   684: goto -> 355
    //   687: sipush #225
    //   690: isub
    //   691: goto -> 1202
    //   694: dup
    //   695: ifnonnull -> 508
    //   698: goto -> 976
    //   701: iand
    //   702: goto -> 430
    //   705: swap
    //   706: iconst_2
    //   707: ishl
    //   708: goto -> 1015
    //   711: ishr
    //   712: swap
    //   713: iconst_0
    //   714: goto -> 845
    //   717: dup
    //   718: goto -> 392
    //   721: imul
    //   722: goto -> 1325
    //   725: sipush #244
    //   728: goto -> 497
    //   731: isub
    //   732: goto -> 224
    //   735: ldc_w 769497416
    //   738: goto -> 229
    //   741: ldc_w 57344
    //   744: goto -> 1086
    //   747: swap
    //   748: bipush #16
    //   750: ishl
    //   751: ior
    //   752: goto -> 1105
    //   755: ldc_w 2106214196
    //   758: goto -> 93
    //   761: ixor
    //   762: goto -> 622
    //   765: ixor
    //   766: goto -> 526
    //   769: dup2
    //   770: invokevirtual charAt : (I)C
    //   773: goto -> 812
    //   776: bipush #40
    //   778: goto -> 676
    //   781: ldc_w 65535
    //   784: iand
    //   785: goto -> 828
    //   788: iadd
    //   789: goto -> 164
    //   792: ldc_w 657282045
    //   795: goto -> 17
    //   798: iconst_0
    //   799: goto -> 1352
    //   802: isub
    //   803: goto -> 603
    //   806: ishr
    //   807: swap
    //   808: iconst_0
    //   809: goto -> 1078
    //   812: bipush #78
    //   814: isub
    //   815: goto -> 1069
    //   818: dup
    //   819: ldc 65534
    //   821: goto -> 148
    //   824: ixor
    //   825: goto -> 434
    //   828: iconst_0
    //   829: ishr
    //   830: goto -> 747
    //   833: sipush #144
    //   836: goto -> 133
    //   839: iand
    //   840: bipush #11
    //   842: goto -> 1137
    //   845: ishl
    //   846: ior
    //   847: goto -> 1171
    //   850: dup2
    //   851: invokevirtual charAt : (I)C
    //   854: goto -> 536
    //   857: ishl
    //   858: ior
    //   859: goto -> 137
    //   862: ldc_w -77150052
    //   865: imul
    //   866: goto -> 462
    //   869: pop
    //   870: goto -> 97
    //   873: ishl
    //   874: goto -> 1372
    //   877: ldc_w 1841911815
    //   880: goto -> 1194
    //   883: ldc_w 767935146
    //   886: goto -> 317
    //   889: ishr
    //   890: swap
    //   891: iconst_0
    //   892: goto -> 873
    //   895: swap
    //   896: dup
    //   897: invokevirtual length : ()I
    //   900: swap
    //   901: dup_x2
    //   902: pop
    //   903: goto -> 477
    //   906: ldc_w 786044189
    //   909: goto -> 942
    //   912: isub
    //   913: goto -> 927
    //   916: ldc_w 464552222
    //   919: goto -> 599
    //   922: iconst_3
    //   923: ixor
    //   924: goto -> 1125
    //   927: bipush #47
    //   929: goto -> 731
    //   932: ldc_w 1097091947
    //   935: goto -> 862
    //   938: iadd
    //   939: goto -> 1181
    //   942: ixor
    //   943: goto -> 636
    //   946: ldc_w 1936031582
    //   949: goto -> 1011
    //   952: ldc_w 1357044831
    //   955: goto -> 79
    //   958: isub
    //   959: goto -> 1336
    //   962: aload_3
    //   963: iconst_4
    //   964: aaload
    //   965: checkcast java/lang/Integer
    //   968: invokevirtual intValue : ()I
    //   971: istore #10
    //   973: goto -> 1163
    //   976: pop
    //   977: goto -> 1279
    //   980: iconst_0
    //   981: goto -> 518
    //   984: ior
    //   985: goto -> 233
    //   988: dup2_x2
    //   989: pop2
    //   990: dup2_x2
    //   991: dup2_x1
    //   992: pop2
    //   993: invokevirtual setCharAt : (IC)V
    //   996: goto -> 1211
    //   999: iand
    //   1000: goto -> 1132
    //   1003: iadd
    //   1004: goto -> 1221
    //   1007: iadd
    //   1008: goto -> 946
    //   1011: ixor
    //   1012: goto -> 174
    //   1015: ior
    //   1016: goto -> 776
    //   1019: if_icmpge -> 540
    //   1022: goto -> 1207
    //   1025: dup
    //   1026: goto -> 988
    //   1029: ldc_w 2092773401
    //   1032: goto -> 83
    //   1035: ldc_w 2062040733
    //   1038: goto -> 117
    //   1041: ishl
    //   1042: goto -> 21
    //   1045: aload_0
    //   1046: aload #7
    //   1048: aload #5
    //   1050: aload #6
    //   1052: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1055: goto -> 508
    //   1058: i2c
    //   1059: goto -> 238
    //   1062: aload_2
    //   1063: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1066: goto -> 1408
    //   1069: dup
    //   1070: goto -> 1143
    //   1073: bipush #16
    //   1075: goto -> 806
    //   1078: ishl
    //   1079: goto -> 984
    //   1082: i2c
    //   1083: goto -> 454
    //   1086: iand
    //   1087: goto -> 449
    //   1090: ldc_w 2136366652
    //   1093: goto -> 415
    //   1096: ishr
    //   1097: swap
    //   1098: iconst_4
    //   1099: goto -> 1397
    //   1102: goto -> 636
    //   1105: dup
    //   1106: ldc 63488
    //   1108: goto -> 839
    //   1111: iand
    //   1112: goto -> 438
    //   1115: ixor
    //   1116: goto -> 254
    //   1119: sipush #129
    //   1122: goto -> 144
    //   1125: dup
    //   1126: ldc_w 61440
    //   1129: goto -> 38
    //   1132: bipush #15
    //   1134: goto -> 44
    //   1137: ishr
    //   1138: swap
    //   1139: iconst_5
    //   1140: goto -> 425
    //   1143: ldc_w 65535
    //   1146: goto -> 701
    //   1149: ldc_w 1674764791
    //   1152: goto -> 587
    //   1155: iadd
    //   1156: goto -> 1329
    //   1159: iadd
    //   1160: goto -> 333
    //   1163: getstatic ou.asw : [Ljava/lang/invoke/MethodHandle;
    //   1166: iload #10
    //   1168: goto -> 662
    //   1171: bipush #34
    //   1173: iadd
    //   1174: goto -> 1082
    //   1177: ior
    //   1178: goto -> 380
    //   1181: ldc_w 464552222
    //   1184: goto -> 958
    //   1187: ishr
    //   1188: swap
    //   1189: bipush #15
    //   1191: goto -> 857
    //   1194: iadd
    //   1195: goto -> 916
    //   1198: ixor
    //   1199: goto -> 121
    //   1202: dup
    //   1203: iconst_0
    //   1204: goto -> 1360
    //   1207: pop
    //   1208: goto -> 850
    //   1211: pop
    //   1212: goto -> 467
    //   1215: ldc 49152
    //   1217: iand
    //   1218: goto -> 1402
    //   1221: i2c
    //   1222: goto -> 1025
    //   1225: ixor
    //   1226: goto -> 755
    //   1229: ixor
    //   1230: goto -> 895
    //   1233: pop2
    //   1234: invokevirtual toString : ()Ljava/lang/String;
    //   1237: astore #5
    //   1239: aload_3
    //   1240: iconst_2
    //   1241: aaload
    //   1242: checkcast java/lang/String
    //   1245: new java/lang/StringBuilder
    //   1248: dup
    //   1249: dup2_x1
    //   1250: pop2
    //   1251: invokespecial <init> : (Ljava/lang/String;)V
    //   1254: ldc_w 1513915920
    //   1257: goto -> 386
    //   1260: iadd
    //   1261: goto -> 1102
    //   1264: ior
    //   1265: goto -> 1348
    //   1268: sipush #222
    //   1271: goto -> 522
    //   1274: ishl
    //   1275: ior
    //   1276: goto -> 922
    //   1279: aload_3
    //   1280: iconst_0
    //   1281: aaload
    //   1282: checkcast java/lang/Integer
    //   1285: invokevirtual intValue : ()I
    //   1288: istore #4
    //   1290: aload_3
    //   1291: iconst_1
    //   1292: aaload
    //   1293: checkcast java/lang/String
    //   1296: new java/lang/StringBuilder
    //   1299: dup
    //   1300: dup2_x1
    //   1301: pop2
    //   1302: invokespecial <init> : (Ljava/lang/String;)V
    //   1305: ldc_w 641834922
    //   1308: goto -> 1342
    //   1311: ldc_w 683282712
    //   1314: goto -> 1007
    //   1317: ixor
    //   1318: goto -> 877
    //   1321: isub
    //   1322: goto -> 3
    //   1325: iconst_0
    //   1326: goto -> 103
    //   1329: goto -> 438
    //   1332: iadd
    //   1333: goto -> 1090
    //   1336: ldc_w 730585388
    //   1339: goto -> 591
    //   1342: ldc_w -627984890
    //   1345: goto -> 647
    //   1348: dup
    //   1349: goto -> 741
    //   1352: iand
    //   1353: goto -> 1073
    //   1356: iushr
    //   1357: goto -> 1366
    //   1360: iand
    //   1361: bipush #16
    //   1363: goto -> 711
    //   1366: sipush #2052
    //   1369: goto -> 668
    //   1372: ior
    //   1373: goto -> 672
    //   1376: ldc_w 1702499675
    //   1379: goto -> 458
    //   1382: ishr
    //   1383: swap
    //   1384: bipush #14
    //   1386: goto -> 1274
    //   1389: dup2
    //   1390: goto -> 419
    //   1393: dup
    //   1394: goto -> 824
    //   1397: ishl
    //   1398: ior
    //   1399: goto -> 687
    //   1402: bipush #14
    //   1404: ishr
    //   1405: goto -> 705
    //   1408: astore_0
    //   1409: new java/lang/invoke/MutableCallSite
    //   1412: dup
    //   1413: aload_0
    //   1414: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1417: areturn
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 934
    //   3: goto -> 197
    //   6: iconst_1
    //   7: ior
    //   8: goto -> 1265
    //   11: aload_3
    //   12: iconst_0
    //   13: aaload
    //   14: checkcast java/lang/Integer
    //   17: invokevirtual intValue : ()I
    //   20: istore #4
    //   22: aload_3
    //   23: iconst_1
    //   24: aaload
    //   25: checkcast java/lang/String
    //   28: new java/lang/StringBuilder
    //   31: dup
    //   32: dup2_x1
    //   33: pop2
    //   34: invokespecial <init> : (Ljava/lang/String;)V
    //   37: ldc_w 801400424
    //   40: goto -> 327
    //   43: ldc_w 65472
    //   46: goto -> 168
    //   49: dup
    //   50: goto -> 43
    //   53: swap
    //   54: dup
    //   55: invokevirtual length : ()I
    //   58: swap
    //   59: dup_x2
    //   60: pop
    //   61: goto -> 1094
    //   64: bipush #43
    //   66: goto -> 1021
    //   69: iadd
    //   70: goto -> 455
    //   73: dup
    //   74: ifnonnull -> 808
    //   77: goto -> 1251
    //   80: isub
    //   81: goto -> 568
    //   84: ishr
    //   85: swap
    //   86: bipush #16
    //   88: goto -> 804
    //   91: ldc_w 1804518888
    //   94: goto -> 800
    //   97: bipush #9
    //   99: goto -> 909
    //   102: ixor
    //   103: goto -> 527
    //   106: iadd
    //   107: goto -> 424
    //   110: ixor
    //   111: goto -> 691
    //   114: pop2
    //   115: invokevirtual toString : ()Ljava/lang/String;
    //   118: astore #5
    //   120: aload_3
    //   121: iconst_2
    //   122: aaload
    //   123: checkcast java/lang/String
    //   126: new java/lang/StringBuilder
    //   129: dup
    //   130: dup2_x1
    //   131: pop2
    //   132: invokespecial <init> : (Ljava/lang/String;)V
    //   135: ldc_w 937499277
    //   138: goto -> 947
    //   141: iadd
    //   142: goto -> 3
    //   145: ishr
    //   146: goto -> 1261
    //   149: sipush #169
    //   152: goto -> 80
    //   155: ldc_w -523064210
    //   158: goto -> 511
    //   161: goto -> 289
    //   164: iadd
    //   165: goto -> 1122
    //   168: iand
    //   169: goto -> 300
    //   172: imul
    //   173: goto -> 820
    //   176: pop
    //   177: goto -> 155
    //   180: astore_0
    //   181: new java/lang/invoke/MutableCallSite
    //   184: dup
    //   185: aload_0
    //   186: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   189: areturn
    //   190: goto -> 656
    //   193: dup2
    //   194: goto -> 893
    //   197: swap
    //   198: dup
    //   199: invokevirtual length : ()I
    //   202: swap
    //   203: dup_x2
    //   204: pop
    //   205: goto -> 193
    //   208: pop2
    //   209: invokevirtual toString : ()Ljava/lang/String;
    //   212: ldc ou
    //   214: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   217: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   220: invokevirtual returnType : ()Ljava/lang/Class;
    //   223: astore #7
    //   225: aload_0
    //   226: aload #6
    //   228: aload #5
    //   230: aload #7
    //   232: iload #4
    //   234: goto -> 718
    //   237: ldc_w 1111527569
    //   240: goto -> 1326
    //   243: pop2
    //   244: invokevirtual toString : ()Ljava/lang/String;
    //   247: iconst_0
    //   248: ldc ou
    //   250: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   253: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   256: astore #6
    //   258: aload_3
    //   259: iconst_3
    //   260: aaload
    //   261: checkcast java/lang/String
    //   264: new java/lang/StringBuilder
    //   267: dup
    //   268: dup2_x1
    //   269: pop2
    //   270: invokespecial <init> : (Ljava/lang/String;)V
    //   273: ldc_w -264532604
    //   276: goto -> 953
    //   279: iconst_3
    //   280: goto -> 1029
    //   283: ldc_w 977920313
    //   286: goto -> 1132
    //   289: swap
    //   290: dup
    //   291: invokevirtual length : ()I
    //   294: swap
    //   295: dup_x2
    //   296: pop
    //   297: goto -> 889
    //   300: bipush #6
    //   302: goto -> 432
    //   305: sipush #198
    //   308: goto -> 106
    //   311: bipush #9
    //   313: goto -> 850
    //   316: ldc_w 65472
    //   319: iand
    //   320: goto -> 1041
    //   323: ior
    //   324: goto -> 624
    //   327: dup
    //   328: goto -> 393
    //   331: ixor
    //   332: goto -> 1346
    //   335: isub
    //   336: goto -> 937
    //   339: iadd
    //   340: goto -> 778
    //   343: ixor
    //   344: goto -> 987
    //   347: isub
    //   348: goto -> 1241
    //   351: ldc_w -2136394384
    //   354: goto -> 667
    //   357: iand
    //   358: iconst_5
    //   359: goto -> 1077
    //   362: ixor
    //   363: goto -> 1176
    //   366: bipush #112
    //   368: isub
    //   369: goto -> 857
    //   372: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   375: goto -> 808
    //   378: ishl
    //   379: goto -> 733
    //   382: ldc_w 2135032154
    //   385: goto -> 339
    //   388: iand
    //   389: iconst_4
    //   390: goto -> 927
    //   393: imul
    //   394: goto -> 1218
    //   397: ldc_w 65024
    //   400: goto -> 414
    //   403: dup
    //   404: ldc_w 65520
    //   407: goto -> 388
    //   410: iand
    //   411: goto -> 97
    //   414: iand
    //   415: goto -> 311
    //   418: ldc_w 1074693149
    //   421: goto -> 587
    //   424: bipush #6
    //   426: goto -> 476
    //   429: goto -> 11
    //   432: ishr
    //   433: swap
    //   434: bipush #10
    //   436: goto -> 671
    //   439: ior
    //   440: goto -> 824
    //   443: ldc_w 1221542820
    //   446: goto -> 1370
    //   449: nop
    //   450: nop
    //   451: nop
    //   452: nop
    //   453: nop
    //   454: athrow
    //   455: ldc_w 1868908854
    //   458: goto -> 331
    //   461: ixor
    //   462: goto -> 581
    //   465: iadd
    //   466: goto -> 161
    //   469: ishr
    //   470: swap
    //   471: bipush #15
    //   473: goto -> 997
    //   476: isub
    //   477: goto -> 1376
    //   480: iand
    //   481: bipush #10
    //   483: goto -> 504
    //   486: ldc_w 807891315
    //   489: goto -> 695
    //   492: ldc_w 530379832
    //   495: dup
    //   496: goto -> 773
    //   499: ishl
    //   500: ior
    //   501: goto -> 1025
    //   504: ishr
    //   505: swap
    //   506: bipush #6
    //   508: goto -> 1002
    //   511: ldc_w -1481137790
    //   514: goto -> 145
    //   517: bipush #77
    //   519: iadd
    //   520: goto -> 1170
    //   523: iconst_0
    //   524: goto -> 84
    //   527: lookupswitch default -> 613, 461412584 -> 830, 599366819 -> 372, 721905408 -> 903, 1514751222 -> 1064
    //   568: dup
    //   569: goto -> 397
    //   572: dup
    //   573: goto -> 1051
    //   576: bipush #61
    //   578: goto -> 461
    //   581: sipush #238
    //   584: goto -> 881
    //   587: iand
    //   588: goto -> 465
    //   591: iadd
    //   592: goto -> 1163
    //   595: bipush #15
    //   597: goto -> 630
    //   600: sipush #252
    //   603: ixor
    //   604: goto -> 517
    //   607: dup
    //   608: ldc 64512
    //   610: goto -> 480
    //   613: new java/lang/UnsupportedOperationException
    //   616: dup
    //   617: ldc_w 'Unsupported handle type!'
    //   620: invokespecial <init> : (Ljava/lang/String;)V
    //   623: athrow
    //   624: sipush #142
    //   627: goto -> 110
    //   630: ishr
    //   631: swap
    //   632: iconst_1
    //   633: goto -> 1342
    //   636: if_icmpge -> 243
    //   639: goto -> 993
    //   642: iadd
    //   643: goto -> 382
    //   646: dup
    //   647: goto -> 316
    //   650: dup
    //   651: ldc 65504
    //   653: goto -> 357
    //   656: aload_2
    //   657: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   660: goto -> 180
    //   663: dup
    //   664: goto -> 916
    //   667: ixor
    //   668: goto -> 289
    //   671: ishl
    //   672: goto -> 323
    //   675: ixor
    //   676: goto -> 712
    //   679: dup
    //   680: goto -> 1147
    //   683: isub
    //   684: goto -> 981
    //   687: ior
    //   688: goto -> 703
    //   691: i2c
    //   692: goto -> 663
    //   695: ixor
    //   696: goto -> 1304
    //   699: ixor
    //   700: goto -> 795
    //   703: bipush #28
    //   705: goto -> 1017
    //   708: ixor
    //   709: goto -> 1104
    //   712: ldc_w 463630014
    //   715: goto -> 102
    //   718: ldc_w 1610316257
    //   721: goto -> 1202
    //   724: iand
    //   725: iconst_1
    //   726: goto -> 469
    //   729: ixor
    //   730: goto -> 305
    //   733: ior
    //   734: goto -> 1290
    //   737: ixor
    //   738: goto -> 149
    //   741: dup
    //   742: getstatic ou.asw : [Ljava/lang/invoke/MethodHandle;
    //   745: swap
    //   746: iload #10
    //   748: goto -> 767
    //   751: pop
    //   752: goto -> 443
    //   755: ldc_w 76179523
    //   758: goto -> 1033
    //   761: ldc_w 320101340
    //   764: goto -> 1282
    //   767: ldc_w 1535314463
    //   770: goto -> 1300
    //   773: iushr
    //   774: imul
    //   775: goto -> 6
    //   778: ldc_w 118642598
    //   781: goto -> 675
    //   784: dup2
    //   785: invokevirtual charAt : (I)C
    //   788: goto -> 1070
    //   791: iand
    //   792: goto -> 141
    //   795: bipush #117
    //   797: goto -> 1166
    //   800: isub
    //   801: goto -> 1272
    //   804: ishl
    //   805: goto -> 846
    //   808: iload #11
    //   810: ifeq -> 741
    //   813: goto -> 190
    //   816: ior
    //   817: goto -> 1157
    //   820: iconst_1
    //   821: goto -> 864
    //   824: ldc_w 130175077
    //   827: goto -> 791
    //   830: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   833: goto -> 808
    //   836: ixor
    //   837: goto -> 197
    //   840: ldc_w 1868908854
    //   843: goto -> 1278
    //   846: ior
    //   847: goto -> 49
    //   850: ishr
    //   851: swap
    //   852: bipush #7
    //   854: goto -> 378
    //   857: sipush #135
    //   860: iadd
    //   861: goto -> 403
    //   864: ior
    //   865: goto -> 418
    //   868: dup2
    //   869: invokevirtual charAt : (I)C
    //   872: goto -> 1319
    //   875: sipush #163
    //   878: goto -> 699
    //   881: ixor
    //   882: goto -> 1295
    //   885: iadd
    //   886: goto -> 1182
    //   889: dup2
    //   890: goto -> 1192
    //   893: if_icmpge -> 114
    //   896: goto -> 1007
    //   899: iadd
    //   900: goto -> 1286
    //   903: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   906: goto -> 808
    //   909: ishr
    //   910: swap
    //   911: bipush #7
    //   913: goto -> 1153
    //   916: dup2_x2
    //   917: pop2
    //   918: dup2_x2
    //   919: dup2_x1
    //   920: pop2
    //   921: invokevirtual setCharAt : (IC)V
    //   924: goto -> 176
    //   927: ishr
    //   928: swap
    //   929: bipush #12
    //   931: goto -> 1310
    //   934: goto -> 1224
    //   937: ldc_w 1804518888
    //   940: goto -> 347
    //   943: ior
    //   944: goto -> 576
    //   947: ldc_w 1433544924
    //   950: goto -> 1380
    //   953: ldc_w 1871861780
    //   956: goto -> 1084
    //   959: dup
    //   960: dup2_x2
    //   961: pop2
    //   962: dup2_x2
    //   963: dup2_x1
    //   964: pop2
    //   965: invokevirtual setCharAt : (IC)V
    //   968: goto -> 1247
    //   971: ldc_w 846870682
    //   974: goto -> 164
    //   977: ixor
    //   978: goto -> 1011
    //   981: ldc_w 1825020537
    //   984: goto -> 1047
    //   987: ldc_w 63218602
    //   990: goto -> 683
    //   993: pop
    //   994: goto -> 868
    //   997: ishl
    //   998: ior
    //   999: goto -> 607
    //   1002: ishl
    //   1003: ior
    //   1004: goto -> 1057
    //   1007: pop
    //   1008: goto -> 1140
    //   1011: ldc_w 320101340
    //   1014: goto -> 343
    //   1017: isub
    //   1018: goto -> 64
    //   1021: isub
    //   1022: goto -> 875
    //   1025: i2c
    //   1026: goto -> 959
    //   1029: ixor
    //   1030: goto -> 53
    //   1033: ixor
    //   1034: goto -> 761
    //   1037: pop
    //   1038: goto -> 784
    //   1041: bipush #6
    //   1043: ishr
    //   1044: goto -> 1363
    //   1047: isub
    //   1048: goto -> 91
    //   1051: ldc_w 32768
    //   1054: goto -> 1188
    //   1057: sipush #174
    //   1060: isub
    //   1061: goto -> 366
    //   1064: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1067: goto -> 808
    //   1070: sipush #171
    //   1073: iadd
    //   1074: goto -> 572
    //   1077: ishr
    //   1078: swap
    //   1079: bipush #11
    //   1081: goto -> 499
    //   1084: isub
    //   1085: goto -> 351
    //   1088: ldc_w 1825020537
    //   1091: goto -> 335
    //   1094: dup2
    //   1095: goto -> 636
    //   1098: ldc_w 63218602
    //   1101: goto -> 1128
    //   1104: ldc_w 1847744274
    //   1107: goto -> 642
    //   1110: ldc_w 977920313
    //   1113: goto -> 69
    //   1116: ldc_w 65024
    //   1119: goto -> 410
    //   1122: ldc_w 495142763
    //   1125: goto -> 708
    //   1128: isub
    //   1129: goto -> 1088
    //   1132: iadd
    //   1133: goto -> 840
    //   1136: ixor
    //   1137: goto -> 971
    //   1140: dup2
    //   1141: invokevirtual charAt : (I)C
    //   1144: goto -> 646
    //   1147: ldc_w 65535
    //   1150: goto -> 1198
    //   1153: ishl
    //   1154: goto -> 687
    //   1157: sipush #205
    //   1160: goto -> 899
    //   1163: goto -> 53
    //   1166: ixor
    //   1167: goto -> 679
    //   1170: dup
    //   1171: ldc 65534
    //   1173: goto -> 724
    //   1176: ldc_w 1839917646
    //   1179: goto -> 1136
    //   1182: ldc_w 76179523
    //   1185: goto -> 977
    //   1188: iand
    //   1189: goto -> 595
    //   1192: if_icmpge -> 208
    //   1195: goto -> 1037
    //   1198: iand
    //   1199: goto -> 523
    //   1202: iadd
    //   1203: goto -> 486
    //   1206: getstatic ou.asw : [Ljava/lang/invoke/MethodHandle;
    //   1209: iload #10
    //   1211: goto -> 1255
    //   1214: ixor
    //   1215: goto -> 283
    //   1218: ldc_w 674695744
    //   1221: goto -> 836
    //   1224: iconst_0
    //   1225: istore #11
    //   1227: aload_3
    //   1228: iconst_4
    //   1229: aaload
    //   1230: checkcast java/lang/Integer
    //   1233: invokevirtual intValue : ()I
    //   1236: istore #10
    //   1238: goto -> 1206
    //   1241: ldc_w 1192039232
    //   1244: goto -> 1388
    //   1247: pop
    //   1248: goto -> 1336
    //   1251: pop
    //   1252: goto -> 429
    //   1255: ldc_w 1535314463
    //   1258: goto -> 885
    //   1261: iconst_0
    //   1262: goto -> 439
    //   1265: ldc_w 50529033
    //   1268: iand
    //   1269: goto -> 591
    //   1272: ldc_w 1192039232
    //   1275: goto -> 1384
    //   1278: ixor
    //   1279: goto -> 1315
    //   1282: ixor
    //   1283: goto -> 1098
    //   1286: dup
    //   1287: goto -> 1116
    //   1290: bipush #38
    //   1292: goto -> 729
    //   1295: bipush #6
    //   1297: goto -> 737
    //   1300: iadd
    //   1301: goto -> 755
    //   1304: ldc_w 445921008
    //   1307: goto -> 362
    //   1310: ishl
    //   1311: ior
    //   1312: goto -> 650
    //   1315: aaload
    //   1316: goto -> 73
    //   1319: sipush #174
    //   1322: isub
    //   1323: goto -> 600
    //   1326: ixor
    //   1327: goto -> 1110
    //   1330: ldc_w 1111527569
    //   1333: goto -> 1214
    //   1336: ldc_w -486824754
    //   1339: goto -> 492
    //   1342: ishl
    //   1343: goto -> 943
    //   1346: swap
    //   1347: aastore
    //   1348: goto -> 656
    //   1351: dup
    //   1352: dup2_x2
    //   1353: pop2
    //   1354: dup2_x2
    //   1355: dup2_x1
    //   1356: pop2
    //   1357: invokevirtual setCharAt : (IC)V
    //   1360: goto -> 751
    //   1363: swap
    //   1364: bipush #10
    //   1366: ishl
    //   1367: goto -> 816
    //   1370: ldc_w 99816888
    //   1373: goto -> 172
    //   1376: i2c
    //   1377: goto -> 1351
    //   1380: ishr
    //   1381: goto -> 279
    //   1384: ixor
    //   1385: goto -> 1330
    //   1388: ixor
    //   1389: goto -> 237
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ou.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */