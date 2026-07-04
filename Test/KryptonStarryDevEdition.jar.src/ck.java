import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum ck {
  zlh, mki, uiyc;
  
  public static final MethodHandle[] rvq;
  
  static {
    // Byte code:
    //   0: ldc -1388117870
    //   2: ldc 736210286
    //   4: imul
    //   5: iconst_1
    //   6: ior
    //   7: ldc 998311765
    //   9: iand
    //   10: anewarray java/lang/invoke/MethodHandle
    //   13: putstatic ck.rvq : [Ljava/lang/invoke/MethodHandle;
    //   16: goto -> 412
    //   19: swap
    //   20: ldc -613245443
    //   22: ldc 1564982437
    //   24: iushr
    //   25: iconst_0
    //   26: ior
    //   27: ldc -1325119228
    //   29: iand
    //   30: dup2
    //   31: if_icmpge -> 201
    //   34: pop
    //   35: dup2
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   41: dup
    //   42: ldc 65534
    //   44: iand
    //   45: iconst_1
    //   46: ishr
    //   47: swap
    //   48: bipush #15
    //   50: ishl
    //   51: ior
    //   52: sipush #216
    //   55: ixor
    //   56: dup
    //   57: ldc 65024
    //   59: iand
    //   60: bipush #9
    //   62: ishr
    //   63: swap
    //   64: bipush #7
    //   66: ishl
    //   67: ior
    //   68: iconst_3
    //   69: isub
    //   70: dup
    //   71: ldc 32768
    //   73: iand
    //   74: bipush #15
    //   76: ishr
    //   77: swap
    //   78: iconst_1
    //   79: ishl
    //   80: ior
    //   81: i2c
    //   82: dup
    //   83: dup2_x2
    //   84: pop2
    //   85: dup2_x2
    //   86: dup2_x1
    //   87: pop2
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   93: pop
    //   94: ldc -1734130279
    //   96: ldc -1878191123
    //   98: imul
    //   99: iconst_1
    //   100: ior
    //   101: ldc 151060569
    //   103: iand
    //   104: iadd
    //   105: swap
    //   106: goto -> 19
    //   109: swap
    //   110: ldc 1173863318
    //   112: ldc 1627731072
    //   114: iushr
    //   115: iconst_0
    //   116: ior
    //   117: ldc 268451911
    //   119: iand
    //   120: dup2
    //   121: if_icmpge -> 250
    //   124: pop
    //   125: dup2
    //   126: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   131: sipush #153
    //   134: iadd
    //   135: dup
    //   136: ldc 65528
    //   138: iand
    //   139: iconst_3
    //   140: ishr
    //   141: swap
    //   142: bipush #13
    //   144: ishl
    //   145: ior
    //   146: dup
    //   147: ldc 65472
    //   149: iand
    //   150: bipush #6
    //   152: ishr
    //   153: swap
    //   154: bipush #10
    //   156: ishl
    //   157: ior
    //   158: sipush #205
    //   161: iadd
    //   162: dup
    //   163: ldc 65472
    //   165: iand
    //   166: bipush #6
    //   168: ishr
    //   169: swap
    //   170: bipush #10
    //   172: ishl
    //   173: ior
    //   174: i2c
    //   175: dup
    //   176: dup2_x2
    //   177: pop2
    //   178: dup2_x2
    //   179: dup2_x1
    //   180: pop2
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   186: pop
    //   187: ldc 628941851
    //   189: dup
    //   190: ishr
    //   191: iconst_1
    //   192: ior
    //   193: ldc -1782869229
    //   195: iand
    //   196: iadd
    //   197: swap
    //   198: goto -> 109
    //   201: pop2
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   207: iconst_2
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   213: checkcast ck
    //   216: putstatic ck.uiyc : Lck;
    //   219: <illegal opcode> JNT : ()[Lck;
    //   224: checkcast [Lck;
    //   227: putstatic ck.cfz : [Lck;
    //   230: return
    //   231: ldc -1881759557
    //   233: dup
    //   234: isub
    //   235: iconst_0
    //   236: ixor
    //   237: ldc '斝斗'
    //   239: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   244: checkcast java/lang/StringBuilder
    //   247: goto -> 109
    //   250: pop2
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   256: iconst_0
    //   257: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   262: checkcast ck
    //   265: putstatic ck.zlh : Lck;
    //   268: ldc -416311102
    //   270: ldc 1872179598
    //   272: ldc -593201695
    //   274: iand
    //   275: ishl
    //   276: iconst_0
    //   277: ior
    //   278: ldc 146818093
    //   280: iand
    //   281: ldc '飩쫩?컩탩'
    //   283: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   288: checkcast java/lang/StringBuilder
    //   291: goto -> 294
    //   294: swap
    //   295: ldc 765209897
    //   297: dup
    //   298: iadd
    //   299: ldc 1530419796
    //   301: ixor
    //   302: dup2
    //   303: if_icmpge -> 373
    //   306: pop
    //   307: dup2
    //   308: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   313: bipush #6
    //   315: isub
    //   316: sipush #136
    //   319: ixor
    //   320: dup
    //   321: ldc 32768
    //   323: iand
    //   324: bipush #15
    //   326: ishr
    //   327: swap
    //   328: iconst_1
    //   329: ishl
    //   330: ior
    //   331: sipush #214
    //   334: ixor
    //   335: dup
    //   336: ldc 64512
    //   338: iand
    //   339: bipush #10
    //   341: ishr
    //   342: swap
    //   343: bipush #6
    //   345: ishl
    //   346: ior
    //   347: i2c
    //   348: dup
    //   349: dup2_x2
    //   350: pop2
    //   351: dup2_x2
    //   352: dup2_x1
    //   353: pop2
    //   354: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   359: pop
    //   360: ldc -1742339853
    //   362: ldc -1606534942
    //   364: isub
    //   365: ldc -135804912
    //   367: ixor
    //   368: iadd
    //   369: swap
    //   370: goto -> 294
    //   373: pop2
    //   374: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   379: iconst_1
    //   380: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   385: checkcast ck
    //   388: putstatic ck.mki : Lck;
    //   391: ldc -837819437
    //   393: ldc -1899935834
    //   395: ishl
    //   396: ldc -2080836416
    //   398: ixor
    //   399: ldc '閰쾰쾰'
    //   401: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   406: checkcast java/lang/StringBuilder
    //   409: goto -> 19
    //   412: goto -> 231
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 332
    //   3: ldc 107516448
    //   5: goto -> 1310
    //   8: ixor
    //   9: goto -> 778
    //   12: isub
    //   13: goto -> 67
    //   16: iand
    //   17: bipush #15
    //   19: goto -> 1059
    //   22: bipush #82
    //   24: isub
    //   25: goto -> 824
    //   28: imul
    //   29: goto -> 668
    //   32: i2c
    //   33: goto -> 875
    //   36: bipush #27
    //   38: iadd
    //   39: goto -> 353
    //   42: ldc 764323573
    //   44: goto -> 1301
    //   47: ishl
    //   48: ior
    //   49: goto -> 203
    //   52: dup2
    //   53: goto -> 91
    //   56: ldc 205887142
    //   58: goto -> 1017
    //   61: if_icmpge -> 177
    //   64: goto -> 607
    //   67: ldc 1395889836
    //   69: goto -> 1351
    //   72: ldc -1542116974
    //   74: goto -> 125
    //   77: ishr
    //   78: swap
    //   79: iconst_1
    //   80: goto -> 323
    //   83: isub
    //   84: goto -> 141
    //   87: ixor
    //   88: goto -> 42
    //   91: if_icmpge -> 1108
    //   94: goto -> 906
    //   97: dup2
    //   98: invokevirtual charAt : (I)C
    //   101: goto -> 349
    //   104: goto -> 1143
    //   107: ldc -700171087
    //   109: ishr
    //   110: goto -> 1163
    //   113: aload_2
    //   114: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   117: goto -> 805
    //   120: ldc 2145275397
    //   122: goto -> 1088
    //   125: ldc -361144873
    //   127: imul
    //   128: goto -> 564
    //   131: pop
    //   132: goto -> 698
    //   135: dup
    //   136: ldc 65532
    //   138: goto -> 294
    //   141: ldc 1372610091
    //   143: goto -> 161
    //   146: ldc 1248422159
    //   148: goto -> 672
    //   151: i2c
    //   152: goto -> 755
    //   155: iand
    //   156: bipush #12
    //   158: goto -> 1284
    //   161: iadd
    //   162: goto -> 954
    //   165: sipush #245
    //   168: isub
    //   169: goto -> 965
    //   172: ldc -618696178
    //   174: goto -> 28
    //   177: pop2
    //   178: invokevirtual toString : ()Ljava/lang/String;
    //   181: astore #5
    //   183: aload_3
    //   184: iconst_2
    //   185: aaload
    //   186: checkcast java/lang/String
    //   189: new java/lang/StringBuilder
    //   192: dup
    //   193: dup2_x1
    //   194: pop2
    //   195: invokespecial <init> : (Ljava/lang/String;)V
    //   198: ldc -377846369
    //   200: goto -> 172
    //   203: i2c
    //   204: goto -> 682
    //   207: ldc 1923607313
    //   209: goto -> 405
    //   212: ldc 1882336341
    //   214: goto -> 12
    //   217: ldc 1395889836
    //   219: goto -> 401
    //   222: aload_0
    //   223: aload #7
    //   225: aload #5
    //   227: aload #6
    //   229: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   232: goto -> 380
    //   235: dup
    //   236: ldc 61440
    //   238: goto -> 676
    //   241: ishr
    //   242: swap
    //   243: bipush #14
    //   245: goto -> 633
    //   248: iand
    //   249: goto -> 1006
    //   252: ldc 65472
    //   254: iand
    //   255: goto -> 1069
    //   258: iand
    //   259: bipush #10
    //   261: goto -> 264
    //   264: ishr
    //   265: swap
    //   266: bipush #6
    //   268: goto -> 1154
    //   271: pop
    //   272: goto -> 72
    //   275: bipush #77
    //   277: ixor
    //   278: goto -> 1221
    //   281: if_icmpge -> 581
    //   284: goto -> 851
    //   287: dup2
    //   288: invokevirtual charAt : (I)C
    //   291: goto -> 394
    //   294: iand
    //   295: iconst_2
    //   296: goto -> 241
    //   299: ixor
    //   300: goto -> 1196
    //   303: aload_3
    //   304: iconst_4
    //   305: aaload
    //   306: checkcast java/lang/Integer
    //   309: invokevirtual intValue : ()I
    //   312: istore #10
    //   314: goto -> 686
    //   317: ldc 672793697
    //   319: iand
    //   320: goto -> 815
    //   323: ishl
    //   324: ior
    //   325: goto -> 601
    //   328: aaload
    //   329: goto -> 855
    //   332: goto -> 303
    //   335: pop
    //   336: goto -> 1318
    //   339: iadd
    //   340: goto -> 1208
    //   343: bipush #30
    //   345: iadd
    //   346: goto -> 1082
    //   349: dup
    //   350: goto -> 252
    //   353: bipush #101
    //   355: ixor
    //   356: goto -> 836
    //   359: ixor
    //   360: goto -> 328
    //   363: sipush #141
    //   366: iadd
    //   367: goto -> 734
    //   370: iadd
    //   371: goto -> 104
    //   374: iand
    //   375: bipush #15
    //   377: goto -> 1098
    //   380: dup
    //   381: getstatic ck.rvq : [Ljava/lang/invoke/MethodHandle;
    //   384: swap
    //   385: iload #10
    //   387: goto -> 56
    //   390: iadd
    //   391: goto -> 887
    //   394: sipush #162
    //   397: isub
    //   398: goto -> 343
    //   401: isub
    //   402: goto -> 942
    //   405: isub
    //   406: goto -> 800
    //   409: ldc 764323573
    //   411: goto -> 525
    //   414: ldc 671365139
    //   416: goto -> 390
    //   419: ixor
    //   420: goto -> 1143
    //   423: ldc -954562344
    //   425: ixor
    //   426: goto -> 370
    //   429: ldc 205887142
    //   431: goto -> 694
    //   434: lookupswitch default -> 988, 141354210 -> 614, 279234730 -> 222, 677021978 -> 1228, 1489540018 -> 614, 2014071292 -> 926
    //   484: iand
    //   485: bipush #9
    //   487: goto -> 534
    //   490: isub
    //   491: goto -> 434
    //   494: bipush #31
    //   496: iadd
    //   497: goto -> 794
    //   500: isub
    //   501: goto -> 207
    //   504: dup2
    //   505: goto -> 281
    //   508: iand
    //   509: bipush #9
    //   511: goto -> 1046
    //   514: ldc -1189929660
    //   516: goto -> 419
    //   519: dup
    //   520: ldc 32768
    //   522: goto -> 16
    //   525: iadd
    //   526: goto -> 663
    //   529: ldc 1923607313
    //   531: goto -> 83
    //   534: ishr
    //   535: swap
    //   536: bipush #7
    //   538: goto -> 1247
    //   541: dup2_x2
    //   542: pop2
    //   543: dup2_x2
    //   544: dup2_x1
    //   545: pop2
    //   546: invokevirtual setCharAt : (IC)V
    //   549: goto -> 1035
    //   552: dup
    //   553: ldc 65535
    //   555: goto -> 937
    //   558: ldc_w 1146956829
    //   561: goto -> 359
    //   564: iconst_1
    //   565: ior
    //   566: goto -> 317
    //   569: ishl
    //   570: ior
    //   571: goto -> 135
    //   574: ishr
    //   575: swap
    //   576: bipush #6
    //   578: goto -> 750
    //   581: pop2
    //   582: invokevirtual toString : ()Ljava/lang/String;
    //   585: iconst_0
    //   586: ldc ck
    //   588: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   591: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   594: astore #7
    //   596: iload #4
    //   598: goto -> 869
    //   601: dup
    //   602: ldc 65024
    //   604: goto -> 484
    //   607: pop
    //   608: goto -> 97
    //   611: goto -> 1290
    //   614: aload_0
    //   615: aload #7
    //   617: aload #5
    //   619: aload #6
    //   621: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   624: goto -> 380
    //   627: ldc_w 1630376657
    //   630: goto -> 1065
    //   633: ishl
    //   634: ior
    //   635: goto -> 22
    //   638: ishl
    //   639: ior
    //   640: goto -> 552
    //   643: isub
    //   644: goto -> 529
    //   647: ishl
    //   648: ior
    //   649: goto -> 1178
    //   652: dup
    //   653: ldc 64512
    //   655: goto -> 258
    //   658: ishl
    //   659: ior
    //   660: goto -> 1215
    //   663: ldc 1882336341
    //   665: goto -> 910
    //   668: iconst_0
    //   669: goto -> 1243
    //   672: ixor
    //   673: goto -> 948
    //   676: iand
    //   677: bipush #12
    //   679: goto -> 1345
    //   682: dup
    //   683: goto -> 541
    //   686: getstatic ck.rvq : [Ljava/lang/invoke/MethodHandle;
    //   689: iload #10
    //   691: goto -> 429
    //   694: iadd
    //   695: goto -> 120
    //   698: aload_3
    //   699: iconst_0
    //   700: aaload
    //   701: checkcast java/lang/Integer
    //   704: invokevirtual intValue : ()I
    //   707: istore #4
    //   709: aload_3
    //   710: iconst_1
    //   711: aaload
    //   712: checkcast java/lang/String
    //   715: new java/lang/StringBuilder
    //   718: dup
    //   719: dup2_x1
    //   720: pop2
    //   721: invokespecial <init> : (Ljava/lang/String;)V
    //   724: ldc_w -2005846479
    //   727: goto -> 1021
    //   730: dup2
    //   731: goto -> 61
    //   734: dup
    //   735: ldc 65024
    //   737: goto -> 508
    //   740: iand
    //   741: goto -> 1290
    //   744: ldc_w 1883187465
    //   747: goto -> 1104
    //   750: ishl
    //   751: ior
    //   752: goto -> 151
    //   755: dup
    //   756: dup2_x2
    //   757: pop2
    //   758: dup2_x2
    //   759: dup2_x1
    //   760: pop2
    //   761: invokevirtual setCharAt : (IC)V
    //   764: goto -> 271
    //   767: ishr
    //   768: swap
    //   769: bipush #15
    //   771: goto -> 897
    //   774: ixor
    //   775: goto -> 146
    //   778: ldc_w 628692193
    //   781: goto -> 500
    //   784: ldc_w -599587243
    //   787: goto -> 107
    //   790: iadd
    //   791: goto -> 744
    //   794: dup
    //   795: ldc 32768
    //   797: goto -> 374
    //   800: ldc 1372610091
    //   802: goto -> 893
    //   805: astore_0
    //   806: new java/lang/invoke/MutableCallSite
    //   809: dup
    //   810: aload_0
    //   811: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   814: areturn
    //   815: iadd
    //   816: goto -> 611
    //   819: ishl
    //   820: ior
    //   821: goto -> 494
    //   824: dup
    //   825: ldc 61440
    //   827: goto -> 155
    //   830: dup
    //   831: ldc 32768
    //   833: goto -> 1029
    //   836: sipush #164
    //   839: iadd
    //   840: goto -> 1329
    //   843: swap
    //   844: bipush #10
    //   846: ishl
    //   847: ior
    //   848: goto -> 235
    //   851: pop
    //   852: goto -> 1272
    //   855: dup
    //   856: ifnonnull -> 380
    //   859: goto -> 131
    //   862: ishr
    //   863: swap
    //   864: bipush #16
    //   866: goto -> 569
    //   869: ldc_w 513400558
    //   872: goto -> 1341
    //   875: dup
    //   876: dup2_x2
    //   877: pop2
    //   878: dup2_x2
    //   879: dup2_x1
    //   880: pop2
    //   881: invokevirtual setCharAt : (IC)V
    //   884: goto -> 335
    //   887: ldc_w 431479038
    //   890: goto -> 490
    //   893: iadd
    //   894: goto -> 558
    //   897: ishl
    //   898: ior
    //   899: goto -> 1092
    //   902: ior
    //   903: goto -> 914
    //   906: pop
    //   907: goto -> 287
    //   910: isub
    //   911: goto -> 217
    //   914: ldc_w 67117064
    //   917: goto -> 248
    //   920: bipush #52
    //   922: ixor
    //   923: goto -> 519
    //   926: aload_0
    //   927: aload #7
    //   929: aload #6
    //   931: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   934: goto -> 380
    //   937: iand
    //   938: iconst_0
    //   939: goto -> 1265
    //   942: ldc_w 1212034436
    //   945: goto -> 8
    //   948: ldc_w 1424735802
    //   951: goto -> 790
    //   954: ldc_w 1146956829
    //   957: goto -> 1159
    //   960: iand
    //   961: iconst_1
    //   962: goto -> 767
    //   965: dup
    //   966: ldc 65472
    //   968: goto -> 1202
    //   971: ishl
    //   972: ior
    //   973: goto -> 652
    //   976: ldc_w 2021827340
    //   979: goto -> 740
    //   982: ldc_w 1024040236
    //   985: goto -> 1075
    //   988: new java/lang/UnsupportedOperationException
    //   991: dup
    //   992: ldc_w 'Unsupported handle type!'
    //   995: invokespecial <init> : (Ljava/lang/String;)V
    //   998: athrow
    //   999: ldc_w 41943041
    //   1002: iand
    //   1003: goto -> 339
    //   1006: swap
    //   1007: dup
    //   1008: invokevirtual length : ()I
    //   1011: swap
    //   1012: dup_x2
    //   1013: pop
    //   1014: goto -> 730
    //   1017: iadd
    //   1018: goto -> 1173
    //   1021: ldc_w -471998222
    //   1024: swap
    //   1025: ixor
    //   1026: goto -> 1314
    //   1029: iand
    //   1030: bipush #15
    //   1032: goto -> 77
    //   1035: pop
    //   1036: goto -> 982
    //   1039: ldc_w 1715792961
    //   1042: ishr
    //   1043: goto -> 423
    //   1046: ishr
    //   1047: swap
    //   1048: bipush #7
    //   1050: goto -> 1185
    //   1053: iand
    //   1054: bipush #10
    //   1056: goto -> 574
    //   1059: ishr
    //   1060: swap
    //   1061: iconst_1
    //   1062: goto -> 819
    //   1065: isub
    //   1066: goto -> 3
    //   1069: bipush #6
    //   1071: ishr
    //   1072: goto -> 843
    //   1075: ldc_w 1430154766
    //   1078: ior
    //   1079: goto -> 1305
    //   1082: bipush #121
    //   1084: iadd
    //   1085: goto -> 830
    //   1088: ixor
    //   1089: goto -> 409
    //   1092: dup
    //   1093: ldc 64512
    //   1095: goto -> 1053
    //   1098: ishr
    //   1099: swap
    //   1100: iconst_1
    //   1101: goto -> 638
    //   1104: ixor
    //   1105: goto -> 627
    //   1108: pop2
    //   1109: invokevirtual toString : ()Ljava/lang/String;
    //   1112: ldc ck
    //   1114: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1117: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1120: astore #6
    //   1122: aload_3
    //   1123: iconst_3
    //   1124: aaload
    //   1125: checkcast java/lang/String
    //   1128: new java/lang/StringBuilder
    //   1131: dup
    //   1132: dup2_x1
    //   1133: pop2
    //   1134: invokespecial <init> : (Ljava/lang/String;)V
    //   1137: ldc_w 1552518818
    //   1140: goto -> 784
    //   1143: swap
    //   1144: dup
    //   1145: invokevirtual length : ()I
    //   1148: swap
    //   1149: dup_x2
    //   1150: pop
    //   1151: goto -> 504
    //   1154: ishl
    //   1155: ior
    //   1156: goto -> 275
    //   1159: ixor
    //   1160: goto -> 1324
    //   1163: ishl
    //   1164: goto -> 514
    //   1167: ldc_w 2140725436
    //   1170: goto -> 1211
    //   1173: ldc 2145275397
    //   1175: goto -> 87
    //   1178: sipush #229
    //   1181: iadd
    //   1182: goto -> 1190
    //   1185: ishl
    //   1186: ior
    //   1187: goto -> 920
    //   1190: bipush #84
    //   1192: isub
    //   1193: goto -> 165
    //   1196: ldc_w 628692193
    //   1199: goto -> 643
    //   1202: iand
    //   1203: bipush #6
    //   1205: goto -> 1258
    //   1208: goto -> 1006
    //   1211: ixor
    //   1212: goto -> 414
    //   1215: dup
    //   1216: ldc 65535
    //   1218: goto -> 1279
    //   1221: sipush #189
    //   1224: ixor
    //   1225: goto -> 32
    //   1228: aload_0
    //   1229: aload #7
    //   1231: aload #5
    //   1233: aload #6
    //   1235: ldc ck
    //   1237: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1240: goto -> 380
    //   1243: ior
    //   1244: goto -> 976
    //   1247: ishl
    //   1248: ior
    //   1249: goto -> 36
    //   1252: ldc_w 1284056544
    //   1255: goto -> 774
    //   1258: ishr
    //   1259: swap
    //   1260: bipush #10
    //   1262: goto -> 47
    //   1265: ishr
    //   1266: swap
    //   1267: bipush #16
    //   1269: goto -> 971
    //   1272: dup2
    //   1273: invokevirtual charAt : (I)C
    //   1276: goto -> 363
    //   1279: iand
    //   1280: iconst_0
    //   1281: goto -> 862
    //   1284: ishr
    //   1285: swap
    //   1286: iconst_4
    //   1287: goto -> 647
    //   1290: swap
    //   1291: dup
    //   1292: invokevirtual length : ()I
    //   1295: swap
    //   1296: dup_x2
    //   1297: pop
    //   1298: goto -> 52
    //   1301: iadd
    //   1302: goto -> 212
    //   1305: iconst_1
    //   1306: ior
    //   1307: goto -> 999
    //   1310: isub
    //   1311: goto -> 1167
    //   1314: iconst_0
    //   1315: goto -> 902
    //   1318: ldc_w -1909124686
    //   1321: goto -> 1039
    //   1324: swap
    //   1325: aastore
    //   1326: goto -> 113
    //   1329: dup
    //   1330: ldc 65534
    //   1332: goto -> 960
    //   1335: ldc_w 1212034436
    //   1338: goto -> 299
    //   1341: ixor
    //   1342: goto -> 1252
    //   1345: ishr
    //   1346: swap
    //   1347: iconst_4
    //   1348: goto -> 658
    //   1351: isub
    //   1352: goto -> 1335
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 23
    //   3: iand
    //   4: bipush #14
    //   6: goto -> 1369
    //   9: ior
    //   10: goto -> 85
    //   13: dup
    //   14: goto -> 494
    //   17: ldc_w 575356407
    //   20: goto -> 692
    //   23: goto -> 597
    //   26: ixor
    //   27: goto -> 156
    //   30: ldc_w 942271791
    //   33: goto -> 712
    //   36: ixor
    //   37: goto -> 197
    //   40: ldc_w 87505668
    //   43: goto -> 808
    //   46: nop
    //   47: nop
    //   48: nop
    //   49: nop
    //   50: nop
    //   51: athrow
    //   52: ldc_w 528237908
    //   55: goto -> 36
    //   58: ior
    //   59: goto -> 688
    //   62: ldc_w 1594691702
    //   65: goto -> 569
    //   68: iadd
    //   69: goto -> 248
    //   72: bipush #100
    //   74: goto -> 229
    //   77: iadd
    //   78: goto -> 1201
    //   81: iadd
    //   82: goto -> 742
    //   85: sipush #206
    //   88: goto -> 858
    //   91: ixor
    //   92: goto -> 1339
    //   95: ior
    //   96: goto -> 317
    //   99: pop
    //   100: goto -> 145
    //   103: ldc_w -947554048
    //   106: goto -> 772
    //   109: ior
    //   110: goto -> 1269
    //   113: ldc_w 524327
    //   116: goto -> 475
    //   119: sipush #226
    //   122: goto -> 1356
    //   125: swap
    //   126: iconst_4
    //   127: ishl
    //   128: goto -> 746
    //   131: ixor
    //   132: goto -> 1350
    //   135: ishl
    //   136: goto -> 95
    //   139: iand
    //   140: bipush #11
    //   142: goto -> 573
    //   145: goto -> 340
    //   148: dup2
    //   149: goto -> 376
    //   152: ixor
    //   153: goto -> 817
    //   156: ldc_w 1830759183
    //   159: goto -> 436
    //   162: ixor
    //   163: goto -> 983
    //   166: ishl
    //   167: goto -> 58
    //   170: bipush #97
    //   172: goto -> 467
    //   175: ishr
    //   176: swap
    //   177: iconst_1
    //   178: goto -> 236
    //   181: ldc_w 296081389
    //   184: goto -> 1230
    //   187: astore_0
    //   188: new java/lang/invoke/MutableCallSite
    //   191: dup
    //   192: aload_0
    //   193: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   196: areturn
    //   197: ldc_w 1830759183
    //   200: goto -> 1101
    //   203: iand
    //   204: goto -> 620
    //   207: ldc_w 942271791
    //   210: goto -> 416
    //   213: dup
    //   214: ldc 32768
    //   216: goto -> 275
    //   219: iconst_0
    //   220: goto -> 1290
    //   223: bipush #12
    //   225: ishr
    //   226: goto -> 125
    //   229: isub
    //   230: goto -> 528
    //   233: goto -> 1247
    //   236: ishl
    //   237: ior
    //   238: goto -> 264
    //   241: ldc_w 899305263
    //   244: ior
    //   245: goto -> 81
    //   248: dup
    //   249: goto -> 1234
    //   252: iand
    //   253: bipush #14
    //   255: goto -> 614
    //   258: ishr
    //   259: swap
    //   260: iconst_0
    //   261: goto -> 166
    //   264: dup
    //   265: ldc_w 63488
    //   268: goto -> 139
    //   271: isub
    //   272: goto -> 1335
    //   275: iand
    //   276: bipush #15
    //   278: goto -> 175
    //   281: ixor
    //   282: goto -> 181
    //   285: ldc_w 1865536618
    //   288: goto -> 336
    //   291: ldc_w 1439482405
    //   294: goto -> 91
    //   297: i2c
    //   298: goto -> 995
    //   301: sipush #189
    //   304: goto -> 471
    //   307: ldc_w 575356407
    //   310: goto -> 669
    //   313: dup
    //   314: goto -> 219
    //   317: bipush #13
    //   319: goto -> 1077
    //   322: goto -> 1402
    //   325: ldc_w 2082342500
    //   328: goto -> 241
    //   331: ldc 61440
    //   333: goto -> 463
    //   336: iadd
    //   337: goto -> 517
    //   340: aload_3
    //   341: iconst_0
    //   342: aaload
    //   343: checkcast java/lang/Integer
    //   346: invokevirtual intValue : ()I
    //   349: istore #4
    //   351: aload_3
    //   352: iconst_1
    //   353: aaload
    //   354: checkcast java/lang/String
    //   357: new java/lang/StringBuilder
    //   360: dup
    //   361: dup2_x1
    //   362: pop2
    //   363: invokespecial <init> : (Ljava/lang/String;)V
    //   366: ldc_w 890474217
    //   369: goto -> 325
    //   372: ixor
    //   373: goto -> 30
    //   376: if_icmpge -> 779
    //   379: goto -> 406
    //   382: goto -> 939
    //   385: ldc_w 493873478
    //   388: goto -> 162
    //   391: sipush #151
    //   394: goto -> 1286
    //   397: iadd
    //   398: goto -> 17
    //   401: ishl
    //   402: ior
    //   403: goto -> 958
    //   406: pop
    //   407: goto -> 552
    //   410: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   413: goto -> 1013
    //   416: isub
    //   417: goto -> 1389
    //   420: dup
    //   421: dup2_x2
    //   422: pop2
    //   423: dup2_x2
    //   424: dup2_x1
    //   425: pop2
    //   426: invokevirtual setCharAt : (IC)V
    //   429: goto -> 508
    //   432: i2c
    //   433: goto -> 420
    //   436: iadd
    //   437: goto -> 1224
    //   440: iand
    //   441: goto -> 823
    //   444: bipush #11
    //   446: goto -> 591
    //   449: dup
    //   450: ldc_w 49152
    //   453: goto -> 3
    //   456: ishr
    //   457: swap
    //   458: bipush #6
    //   460: goto -> 401
    //   463: iand
    //   464: goto -> 1034
    //   467: ixor
    //   468: goto -> 119
    //   471: ixor
    //   472: goto -> 1105
    //   475: iand
    //   476: goto -> 939
    //   479: iadd
    //   480: goto -> 1345
    //   483: dup2
    //   484: invokevirtual charAt : (I)C
    //   487: goto -> 1425
    //   490: ior
    //   491: goto -> 1039
    //   494: ldc_w 49152
    //   497: goto -> 1415
    //   500: ixor
    //   501: goto -> 1069
    //   504: dup
    //   505: goto -> 655
    //   508: pop
    //   509: goto -> 1007
    //   512: ishl
    //   513: ior
    //   514: goto -> 766
    //   517: ldc_w 1171641212
    //   520: goto -> 831
    //   523: bipush #14
    //   525: goto -> 760
    //   528: dup
    //   529: goto -> 1275
    //   532: dup2
    //   533: goto -> 724
    //   536: dup
    //   537: ldc 64512
    //   539: goto -> 916
    //   542: iadd
    //   543: goto -> 233
    //   546: sipush #171
    //   549: goto -> 479
    //   552: dup2
    //   553: invokevirtual charAt : (I)C
    //   556: goto -> 1110
    //   559: ldc_w 993208874
    //   562: goto -> 1379
    //   565: ior
    //   566: goto -> 301
    //   569: ixor
    //   570: goto -> 559
    //   573: ishr
    //   574: swap
    //   575: iconst_5
    //   576: goto -> 922
    //   579: ldc_w -1065138144
    //   582: goto -> 500
    //   585: ldc_w 421122201
    //   588: goto -> 696
    //   591: ishr
    //   592: swap
    //   593: iconst_5
    //   594: goto -> 135
    //   597: iconst_0
    //   598: istore #11
    //   600: aload_3
    //   601: iconst_4
    //   602: aaload
    //   603: checkcast java/lang/Integer
    //   606: invokevirtual intValue : ()I
    //   609: istore #10
    //   611: goto -> 730
    //   614: ishr
    //   615: swap
    //   616: iconst_2
    //   617: goto -> 1330
    //   620: iconst_2
    //   621: goto -> 1027
    //   624: ixor
    //   625: goto -> 62
    //   628: ixor
    //   629: goto -> 1258
    //   632: ldc_w 742113112
    //   635: goto -> 397
    //   638: dup
    //   639: ldc_w 49152
    //   642: goto -> 252
    //   645: dup
    //   646: getstatic ck.rvq : [Ljava/lang/invoke/MethodHandle;
    //   649: swap
    //   650: iload #10
    //   652: goto -> 848
    //   655: iconst_0
    //   656: goto -> 440
    //   659: ldc_w 1981179383
    //   662: goto -> 579
    //   665: pop
    //   666: goto -> 1164
    //   669: ixor
    //   670: goto -> 52
    //   673: dup2_x2
    //   674: pop2
    //   675: dup2_x2
    //   676: dup2_x1
    //   677: pop2
    //   678: invokevirtual setCharAt : (IC)V
    //   681: goto -> 665
    //   684: pop
    //   685: goto -> 483
    //   688: i2c
    //   689: goto -> 738
    //   692: ixor
    //   693: goto -> 1218
    //   696: ixor
    //   697: goto -> 971
    //   700: iadd
    //   701: goto -> 1116
    //   704: ixor
    //   705: goto -> 285
    //   708: ixor
    //   709: goto -> 873
    //   712: isub
    //   713: goto -> 632
    //   716: iconst_1
    //   717: goto -> 109
    //   720: iadd
    //   721: goto -> 989
    //   724: if_icmpge -> 1128
    //   727: goto -> 684
    //   730: getstatic ck.rvq : [Ljava/lang/invoke/MethodHandle;
    //   733: iload #10
    //   735: goto -> 291
    //   738: dup
    //   739: goto -> 673
    //   742: iconst_0
    //   743: goto -> 1085
    //   746: ior
    //   747: goto -> 72
    //   750: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   753: goto -> 1013
    //   756: pop
    //   757: goto -> 1312
    //   760: ishr
    //   761: swap
    //   762: iconst_2
    //   763: goto -> 1045
    //   766: bipush #98
    //   768: ixor
    //   769: goto -> 213
    //   772: ldc_w -1233855165
    //   775: isub
    //   776: goto -> 1360
    //   779: pop2
    //   780: invokevirtual toString : ()Ljava/lang/String;
    //   783: ldc ck
    //   785: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   788: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   791: invokevirtual returnType : ()Ljava/lang/Class;
    //   794: astore #7
    //   796: aload_0
    //   797: aload #6
    //   799: aload #5
    //   801: aload #7
    //   803: iload #4
    //   805: goto -> 1021
    //   808: iushr
    //   809: goto -> 716
    //   812: bipush #16
    //   814: goto -> 258
    //   817: sipush #254
    //   820: goto -> 271
    //   823: bipush #16
    //   825: goto -> 1280
    //   828: goto -> 1258
    //   831: ixor
    //   832: goto -> 1065
    //   835: iconst_2
    //   836: goto -> 152
    //   839: swap
    //   840: aastore
    //   841: goto -> 1402
    //   844: ishl
    //   845: goto -> 1073
    //   848: ldc_w 1439482405
    //   851: goto -> 131
    //   854: ixor
    //   855: goto -> 1049
    //   858: ixor
    //   859: goto -> 170
    //   862: sipush #151
    //   865: ixor
    //   866: goto -> 297
    //   869: iadd
    //   870: goto -> 382
    //   873: lookupswitch default -> 1207, 359685077 -> 410, 505817165 -> 1294, 1395958660 -> 750, 1921119583 -> 1383
    //   916: iand
    //   917: bipush #10
    //   919: goto -> 456
    //   922: ishl
    //   923: ior
    //   924: goto -> 1409
    //   927: dup
    //   928: goto -> 931
    //   931: ishl
    //   932: goto -> 1055
    //   935: pop
    //   936: goto -> 103
    //   939: swap
    //   940: dup
    //   941: invokevirtual length : ()I
    //   944: swap
    //   945: dup_x2
    //   946: pop
    //   947: goto -> 975
    //   950: isub
    //   951: goto -> 1306
    //   954: iand
    //   955: goto -> 444
    //   958: sipush #240
    //   961: iadd
    //   962: goto -> 449
    //   965: if_icmpge -> 1174
    //   968: goto -> 756
    //   971: iadd
    //   972: goto -> 828
    //   975: dup2
    //   976: goto -> 965
    //   979: ixor
    //   980: goto -> 839
    //   983: ldc_w 719538481
    //   986: goto -> 708
    //   989: ldc_w 1916972791
    //   992: goto -> 624
    //   995: dup
    //   996: dup2_x2
    //   997: pop2
    //   998: dup2_x2
    //   999: dup2_x1
    //   1000: pop2
    //   1001: invokevirtual setCharAt : (IC)V
    //   1004: goto -> 935
    //   1007: ldc_w -1940220516
    //   1010: goto -> 40
    //   1013: iload #11
    //   1015: ifeq -> 645
    //   1018: goto -> 322
    //   1021: ldc_w 1770174915
    //   1024: goto -> 950
    //   1027: ishr
    //   1028: swap
    //   1029: bipush #14
    //   1031: goto -> 1375
    //   1034: bipush #12
    //   1036: goto -> 1095
    //   1039: ldc_w 1207899983
    //   1042: goto -> 1429
    //   1045: ishl
    //   1046: goto -> 565
    //   1049: ldc_w 1865536618
    //   1052: goto -> 77
    //   1055: ldc_w -1265451008
    //   1058: goto -> 628
    //   1061: ishl
    //   1062: goto -> 1326
    //   1065: aaload
    //   1066: goto -> 1240
    //   1069: ixor
    //   1070: goto -> 585
    //   1073: ior
    //   1074: goto -> 313
    //   1077: isub
    //   1078: goto -> 391
    //   1081: isub
    //   1082: goto -> 546
    //   1085: ior
    //   1086: goto -> 113
    //   1089: ldc_w 221800369
    //   1092: goto -> 281
    //   1095: ishr
    //   1096: swap
    //   1097: iconst_4
    //   1098: goto -> 844
    //   1101: iadd
    //   1102: goto -> 1300
    //   1105: bipush #68
    //   1107: goto -> 1081
    //   1110: bipush #126
    //   1112: isub
    //   1113: goto -> 13
    //   1116: ldc_w 941060582
    //   1119: goto -> 720
    //   1122: ldc_w 1170084431
    //   1125: goto -> 490
    //   1128: pop2
    //   1129: invokevirtual toString : ()Ljava/lang/String;
    //   1132: iconst_0
    //   1133: ldc ck
    //   1135: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1138: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1141: astore #6
    //   1143: aload_3
    //   1144: iconst_3
    //   1145: aaload
    //   1146: checkcast java/lang/String
    //   1149: new java/lang/StringBuilder
    //   1152: dup
    //   1153: dup2_x1
    //   1154: pop2
    //   1155: invokespecial <init> : (Ljava/lang/String;)V
    //   1158: ldc_w 1122830157
    //   1161: goto -> 1122
    //   1164: ldc_w -1349714609
    //   1167: goto -> 659
    //   1170: iadd
    //   1171: goto -> 307
    //   1174: pop2
    //   1175: invokevirtual toString : ()Ljava/lang/String;
    //   1178: astore #5
    //   1180: aload_3
    //   1181: iconst_2
    //   1182: aaload
    //   1183: checkcast java/lang/String
    //   1186: new java/lang/StringBuilder
    //   1189: dup
    //   1190: dup2_x1
    //   1191: pop2
    //   1192: invokespecial <init> : (Ljava/lang/String;)V
    //   1195: ldc_w 488327468
    //   1198: goto -> 927
    //   1201: ldc_w 1171641212
    //   1204: goto -> 979
    //   1207: new java/lang/UnsupportedOperationException
    //   1210: dup
    //   1211: ldc_w 'Unsupported handle type!'
    //   1214: invokespecial <init> : (Ljava/lang/String;)V
    //   1217: athrow
    //   1218: ldc_w 528237908
    //   1221: goto -> 26
    //   1224: ldc_w 37616112
    //   1227: goto -> 854
    //   1230: isub
    //   1231: goto -> 385
    //   1234: ldc_w 63488
    //   1237: goto -> 954
    //   1240: dup
    //   1241: ifnonnull -> 1013
    //   1244: goto -> 99
    //   1247: swap
    //   1248: dup
    //   1249: invokevirtual length : ()I
    //   1252: swap
    //   1253: dup_x2
    //   1254: pop
    //   1255: goto -> 148
    //   1258: swap
    //   1259: dup
    //   1260: invokevirtual length : ()I
    //   1263: swap
    //   1264: dup_x2
    //   1265: pop
    //   1266: goto -> 532
    //   1269: ldc_w -1509814105
    //   1272: goto -> 1433
    //   1275: ldc 65532
    //   1277: goto -> 203
    //   1280: ishr
    //   1281: swap
    //   1282: iconst_0
    //   1283: goto -> 1061
    //   1286: ixor
    //   1287: goto -> 504
    //   1290: iand
    //   1291: goto -> 812
    //   1294: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1297: goto -> 1013
    //   1300: ldc_w 37616112
    //   1303: goto -> 704
    //   1306: ldc_w 1639679302
    //   1309: goto -> 700
    //   1312: dup2
    //   1313: invokevirtual charAt : (I)C
    //   1316: goto -> 1319
    //   1319: sipush #157
    //   1322: iadd
    //   1323: goto -> 638
    //   1326: ior
    //   1327: goto -> 432
    //   1330: ishl
    //   1331: ior
    //   1332: goto -> 536
    //   1335: dup
    //   1336: goto -> 331
    //   1339: ldc_w 1837610487
    //   1342: goto -> 1365
    //   1345: bipush #26
    //   1347: goto -> 68
    //   1350: ldc_w 1837610487
    //   1353: goto -> 372
    //   1356: isub
    //   1357: goto -> 835
    //   1360: iconst_0
    //   1361: ior
    //   1362: goto -> 1395
    //   1365: ixor
    //   1366: goto -> 207
    //   1369: ishr
    //   1370: swap
    //   1371: iconst_2
    //   1372: goto -> 512
    //   1375: ishl
    //   1376: goto -> 9
    //   1379: isub
    //   1380: goto -> 1089
    //   1383: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1386: goto -> 1013
    //   1389: ldc_w 742113112
    //   1392: goto -> 1170
    //   1395: ldc_w -1903688639
    //   1398: iand
    //   1399: goto -> 869
    //   1402: aload_2
    //   1403: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1406: goto -> 187
    //   1409: bipush #95
    //   1411: isub
    //   1412: goto -> 862
    //   1415: iand
    //   1416: goto -> 523
    //   1419: ldc 61440
    //   1421: iand
    //   1422: goto -> 223
    //   1425: dup
    //   1426: goto -> 1419
    //   1429: ixor
    //   1430: goto -> 1247
    //   1433: iand
    //   1434: goto -> 542
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ck.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */