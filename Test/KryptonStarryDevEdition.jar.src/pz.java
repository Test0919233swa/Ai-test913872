import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum pz {
  ktd, uz;
  
  public static final MethodHandle[] xyu;
  
  public String toString() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: areturn
  }
  
  static {
    // Byte code:
    //   0: ldc -1450381592
    //   2: ldc 1208132955
    //   4: ishr
    //   5: iconst_0
    //   6: ior
    //   7: bipush #18
    //   9: iand
    //   10: anewarray java/lang/invoke/MethodHandle
    //   13: putstatic pz.xyu : [Ljava/lang/invoke/MethodHandle;
    //   16: goto -> 19
    //   19: goto -> 223
    //   22: pop2
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   28: iconst_1
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   34: checkcast pz
    //   37: putstatic pz.uz : Lpz;
    //   40: <illegal opcode> JNT : ()[Lpz;
    //   45: checkcast [Lpz;
    //   48: putstatic pz.et : [Lpz;
    //   51: return
    //   52: swap
    //   53: ldc -1686754932
    //   55: dup
    //   56: ior
    //   57: ldc -1686754934
    //   59: ixor
    //   60: dup2
    //   61: if_icmpge -> 22
    //   64: pop
    //   65: dup2
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   71: bipush #127
    //   73: isub
    //   74: dup
    //   75: ldc 57344
    //   77: iand
    //   78: bipush #13
    //   80: ishr
    //   81: swap
    //   82: iconst_3
    //   83: ishl
    //   84: ior
    //   85: bipush #41
    //   87: ixor
    //   88: dup
    //   89: ldc 65024
    //   91: iand
    //   92: bipush #9
    //   94: ishr
    //   95: swap
    //   96: bipush #7
    //   98: ishl
    //   99: ior
    //   100: dup
    //   101: ldc 65535
    //   103: iand
    //   104: iconst_0
    //   105: ishr
    //   106: swap
    //   107: bipush #16
    //   109: ishl
    //   110: ior
    //   111: i2c
    //   112: dup
    //   113: dup2_x2
    //   114: pop2
    //   115: dup2_x2
    //   116: dup2_x1
    //   117: pop2
    //   118: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   123: pop
    //   124: ldc -2033682740
    //   126: ldc 886772293
    //   128: iushr
    //   129: iconst_1
    //   130: ior
    //   131: ldc -1576428543
    //   133: iand
    //   134: iadd
    //   135: swap
    //   136: goto -> 52
    //   139: swap
    //   140: ldc -340258744
    //   142: ldc 2138999865
    //   144: dup
    //   145: iand
    //   146: ior
    //   147: ldc -91009
    //   149: ixor
    //   150: dup2
    //   151: if_icmpge -> 245
    //   154: pop
    //   155: dup2
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   161: sipush #238
    //   164: isub
    //   165: bipush #100
    //   167: iadd
    //   168: bipush #38
    //   170: ixor
    //   171: dup
    //   172: ldc 61440
    //   174: iand
    //   175: bipush #12
    //   177: ishr
    //   178: swap
    //   179: iconst_4
    //   180: ishl
    //   181: ior
    //   182: dup
    //   183: ldc 65024
    //   185: iand
    //   186: bipush #9
    //   188: ishr
    //   189: swap
    //   190: bipush #7
    //   192: ishl
    //   193: ior
    //   194: i2c
    //   195: dup
    //   196: dup2_x2
    //   197: pop2
    //   198: dup2_x2
    //   199: dup2_x1
    //   200: pop2
    //   201: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   206: pop
    //   207: ldc 1152410156
    //   209: ldc 1601570452
    //   211: swap
    //   212: iadd
    //   213: iconst_1
    //   214: ior
    //   215: ldc 1119949105
    //   217: iand
    //   218: iadd
    //   219: swap
    //   220: goto -> 139
    //   223: ldc 1564950374
    //   225: dup
    //   226: ishr
    //   227: iconst_0
    //   228: ior
    //   229: ldc -99982848
    //   231: iand
    //   232: ldc 'ૐ੐࣐৐ૐܰ'
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   239: checkcast java/lang/StringBuilder
    //   242: goto -> 139
    //   245: pop2
    //   246: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   251: iconst_0
    //   252: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   257: checkcast pz
    //   260: putstatic pz.ktd : Lpz;
    //   263: ldc 31094354
    //   265: dup
    //   266: ldc 1071551293
    //   268: iushr
    //   269: isub
    //   270: ldc 31094354
    //   272: ixor
    //   273: ldc '㕄㑄ㅄ㍄㕄ⷄ'
    //   275: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   280: checkcast java/lang/StringBuilder
    //   283: goto -> 52
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1049
    //   3: ldc 1731014732
    //   5: goto -> 12
    //   8: ixor
    //   9: goto -> 188
    //   12: ixor
    //   13: goto -> 791
    //   16: dup
    //   17: ifnonnull -> 814
    //   20: goto -> 1367
    //   23: iadd
    //   24: goto -> 353
    //   27: ishl
    //   28: goto -> 380
    //   31: pop
    //   32: goto -> 1125
    //   35: isub
    //   36: goto -> 1340
    //   39: sipush #157
    //   42: iadd
    //   43: goto -> 1189
    //   46: i2c
    //   47: goto -> 1168
    //   50: ishr
    //   51: swap
    //   52: bipush #12
    //   54: goto -> 155
    //   57: ixor
    //   58: goto -> 622
    //   61: goto -> 611
    //   64: isub
    //   65: goto -> 332
    //   68: ldc 245027001
    //   70: goto -> 1034
    //   73: ldc 866761513
    //   75: goto -> 787
    //   78: goto -> 1284
    //   81: pop2
    //   82: invokevirtual toString : ()Ljava/lang/String;
    //   85: astore #5
    //   87: aload_3
    //   88: iconst_2
    //   89: aaload
    //   90: checkcast java/lang/String
    //   93: new java/lang/StringBuilder
    //   96: dup
    //   97: dup2_x1
    //   98: pop2
    //   99: invokespecial <init> : (Ljava/lang/String;)V
    //   102: ldc -1380807946
    //   104: goto -> 1304
    //   107: ldc 1847759951
    //   109: goto -> 510
    //   112: sipush #-531
    //   115: ixor
    //   116: goto -> 733
    //   119: iand
    //   120: iconst_4
    //   121: goto -> 1083
    //   124: bipush #10
    //   126: goto -> 1146
    //   129: aload_2
    //   130: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   133: goto -> 865
    //   136: ishr
    //   137: swap
    //   138: bipush #11
    //   140: goto -> 245
    //   143: ldc 64512
    //   145: goto -> 175
    //   148: ishr
    //   149: swap
    //   150: bipush #16
    //   152: goto -> 443
    //   155: ishl
    //   156: ior
    //   157: goto -> 887
    //   160: ishl
    //   161: ior
    //   162: goto -> 46
    //   165: if_icmpge -> 650
    //   168: goto -> 31
    //   171: ior
    //   172: goto -> 292
    //   175: iand
    //   176: goto -> 124
    //   179: ldc 2142183042
    //   181: goto -> 670
    //   184: isub
    //   185: goto -> 796
    //   188: ldc 312203886
    //   190: goto -> 506
    //   193: sipush #213
    //   196: ixor
    //   197: goto -> 200
    //   200: dup
    //   201: ldc 65504
    //   203: goto -> 630
    //   206: iadd
    //   207: goto -> 844
    //   210: ldc 141562905
    //   212: goto -> 1132
    //   215: iconst_1
    //   216: ixor
    //   217: goto -> 278
    //   220: iadd
    //   221: goto -> 210
    //   224: ldc 187842997
    //   226: goto -> 184
    //   229: iand
    //   230: iconst_4
    //   231: goto -> 338
    //   234: dup2_x2
    //   235: pop2
    //   236: dup2_x2
    //   237: dup2_x1
    //   238: pop2
    //   239: invokevirtual setCharAt : (IC)V
    //   242: goto -> 308
    //   245: ishl
    //   246: ior
    //   247: goto -> 264
    //   250: dup2
    //   251: invokevirtual charAt : (I)C
    //   254: goto -> 1371
    //   257: isub
    //   258: goto -> 752
    //   261: goto -> 1329
    //   264: sipush #170
    //   267: isub
    //   268: goto -> 1397
    //   271: ishr
    //   272: swap
    //   273: bipush #10
    //   275: goto -> 1116
    //   278: iadd
    //   279: goto -> 61
    //   282: ldc 400083336
    //   284: goto -> 23
    //   287: ldc 400083336
    //   289: goto -> 206
    //   292: ldc 1679821847
    //   294: goto -> 778
    //   297: ldc 775061128
    //   299: goto -> 1142
    //   302: sipush #198
    //   305: goto -> 1004
    //   308: pop
    //   309: goto -> 1077
    //   312: iand
    //   313: bipush #14
    //   315: goto -> 937
    //   318: ior
    //   319: goto -> 1295
    //   322: ixor
    //   323: goto -> 3
    //   326: bipush #14
    //   328: ishr
    //   329: goto -> 708
    //   332: sipush #207
    //   335: goto -> 257
    //   338: ishr
    //   339: swap
    //   340: bipush #12
    //   342: goto -> 160
    //   345: iadd
    //   346: goto -> 875
    //   349: ior
    //   350: goto -> 860
    //   353: ldc 1836883317
    //   355: goto -> 1178
    //   358: ldc 63488
    //   360: iand
    //   361: goto -> 1021
    //   364: ldc 1847759951
    //   366: goto -> 1321
    //   369: i2c
    //   370: goto -> 989
    //   373: swap
    //   374: iconst_5
    //   375: ishl
    //   376: ior
    //   377: goto -> 193
    //   380: iconst_1
    //   381: goto -> 349
    //   384: iand
    //   385: iconst_4
    //   386: goto -> 50
    //   389: ldc 1955690863
    //   391: goto -> 322
    //   394: ishl
    //   395: goto -> 810
    //   398: ldc 63488
    //   400: iand
    //   401: goto -> 1043
    //   404: isub
    //   405: goto -> 1107
    //   408: iand
    //   409: goto -> 431
    //   412: new java/lang/UnsupportedOperationException
    //   415: dup
    //   416: ldc 'Unsupported handle type!'
    //   418: invokespecial <init> : (Ljava/lang/String;)V
    //   421: athrow
    //   422: ldc 141562905
    //   424: goto -> 1445
    //   427: ishl
    //   428: goto -> 601
    //   431: iconst_2
    //   432: goto -> 930
    //   435: pop
    //   436: goto -> 526
    //   439: isub
    //   440: goto -> 107
    //   443: ishl
    //   444: goto -> 318
    //   447: iand
    //   448: bipush #10
    //   450: goto -> 457
    //   453: ixor
    //   454: goto -> 1329
    //   457: ishr
    //   458: swap
    //   459: bipush #6
    //   461: goto -> 839
    //   464: isub
    //   465: goto -> 547
    //   468: ishl
    //   469: ior
    //   470: goto -> 904
    //   473: dup2
    //   474: goto -> 165
    //   477: ldc 65535
    //   479: goto -> 916
    //   482: dup2
    //   483: goto -> 1090
    //   486: ixor
    //   487: goto -> 1266
    //   490: iconst_0
    //   491: goto -> 148
    //   494: dup
    //   495: ldc 65520
    //   497: goto -> 119
    //   500: swap
    //   501: iconst_5
    //   502: ishl
    //   503: goto -> 1052
    //   506: ixor
    //   507: goto -> 1284
    //   510: isub
    //   511: goto -> 531
    //   514: iand
    //   515: bipush #9
    //   517: goto -> 1360
    //   520: iand
    //   521: bipush #15
    //   523: goto -> 605
    //   526: ldc -500894690
    //   528: goto -> 849
    //   531: ldc 245027001
    //   533: goto -> 704
    //   536: ldc 293596853
    //   538: ishr
    //   539: goto -> 112
    //   542: ishl
    //   543: ior
    //   544: goto -> 570
    //   547: ldc 1207819013
    //   549: goto -> 801
    //   552: ishl
    //   553: ior
    //   554: goto -> 1121
    //   557: isub
    //   558: goto -> 389
    //   561: ixor
    //   562: goto -> 1015
    //   565: ldc 1757078944
    //   567: goto -> 737
    //   570: dup
    //   571: ldc 65472
    //   573: goto -> 1071
    //   576: iand
    //   577: iconst_5
    //   578: goto -> 757
    //   581: ldc 1943263741
    //   583: goto -> 220
    //   586: ishr
    //   587: swap
    //   588: bipush #15
    //   590: goto -> 769
    //   593: iadd
    //   594: goto -> 224
    //   597: dup
    //   598: goto -> 358
    //   601: ior
    //   602: goto -> 369
    //   605: ishr
    //   606: swap
    //   607: iconst_1
    //   608: goto -> 468
    //   611: swap
    //   612: dup
    //   613: invokevirtual length : ()I
    //   616: swap
    //   617: dup_x2
    //   618: pop
    //   619: goto -> 473
    //   622: aaload
    //   623: goto -> 16
    //   626: iconst_0
    //   627: goto -> 171
    //   630: iand
    //   631: iconst_5
    //   632: goto -> 136
    //   635: dup
    //   636: ldc 65520
    //   638: goto -> 384
    //   641: ishl
    //   642: ior
    //   643: goto -> 854
    //   646: iadd
    //   647: goto -> 422
    //   650: pop2
    //   651: invokevirtual toString : ()Ljava/lang/String;
    //   654: iconst_0
    //   655: ldc pz
    //   657: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   660: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   663: astore #7
    //   665: iload #4
    //   667: goto -> 73
    //   670: ixor
    //   671: goto -> 688
    //   674: aload_3
    //   675: iconst_4
    //   676: aaload
    //   677: checkcast java/lang/Integer
    //   680: invokevirtual intValue : ()I
    //   683: istore #10
    //   685: goto -> 1346
    //   688: ldc 840274578
    //   690: goto -> 557
    //   693: sipush #209
    //   696: goto -> 404
    //   699: ldc 1011328752
    //   701: goto -> 1262
    //   704: isub
    //   705: goto -> 983
    //   708: swap
    //   709: iconst_2
    //   710: ishl
    //   711: ior
    //   712: goto -> 494
    //   715: iand
    //   716: iconst_1
    //   717: goto -> 586
    //   720: aload_0
    //   721: aload #7
    //   723: aload #5
    //   725: aload #6
    //   727: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   730: goto -> 814
    //   733: iadd
    //   734: goto -> 78
    //   737: dup
    //   738: ixor
    //   739: goto -> 215
    //   742: dup2
    //   743: goto -> 881
    //   746: dup
    //   747: ldc 65532
    //   749: goto -> 805
    //   752: bipush #127
    //   754: goto -> 1310
    //   757: ishr
    //   758: swap
    //   759: bipush #11
    //   761: goto -> 641
    //   764: ldc -731809309
    //   766: goto -> 453
    //   769: ishl
    //   770: ior
    //   771: goto -> 39
    //   774: dup
    //   775: goto -> 477
    //   778: iand
    //   779: goto -> 611
    //   782: ldc 187842997
    //   784: goto -> 464
    //   787: iadd
    //   788: goto -> 699
    //   791: ldc 1798453220
    //   793: goto -> 561
    //   796: ldc 1207819013
    //   798: goto -> 439
    //   801: isub
    //   802: goto -> 364
    //   805: iand
    //   806: iconst_2
    //   807: goto -> 1100
    //   810: ior
    //   811: goto -> 302
    //   814: dup
    //   815: getstatic pz.xyu : [Ljava/lang/invoke/MethodHandle;
    //   818: swap
    //   819: iload #10
    //   821: goto -> 581
    //   824: dup2_x2
    //   825: pop2
    //   826: dup2_x2
    //   827: dup2_x1
    //   828: pop2
    //   829: invokevirtual setCharAt : (IC)V
    //   832: goto -> 943
    //   835: dup
    //   836: goto -> 234
    //   839: ishl
    //   840: ior
    //   841: goto -> 1196
    //   844: ldc 1836883317
    //   846: goto -> 593
    //   849: ldc -1534847795
    //   851: goto -> 27
    //   854: dup
    //   855: ldc 65024
    //   857: goto -> 514
    //   860: ldc 560993399
    //   862: goto -> 1393
    //   865: astore_0
    //   866: new java/lang/invoke/MutableCallSite
    //   869: dup
    //   870: aload_0
    //   871: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   874: areturn
    //   875: ldc_w 652822802
    //   878: goto -> 35
    //   881: if_icmpge -> 1403
    //   884: goto -> 1258
    //   887: dup
    //   888: ldc 65520
    //   890: goto -> 229
    //   893: aload_0
    //   894: aload #7
    //   896: aload #6
    //   898: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   901: goto -> 814
    //   904: dup
    //   905: ldc 65504
    //   907: goto -> 576
    //   910: bipush #26
    //   912: isub
    //   913: goto -> 1027
    //   916: iand
    //   917: goto -> 490
    //   920: ishl
    //   921: ior
    //   922: goto -> 997
    //   925: ldc 1943263741
    //   927: goto -> 646
    //   930: ishr
    //   931: swap
    //   932: bipush #14
    //   934: goto -> 427
    //   937: ishr
    //   938: swap
    //   939: iconst_2
    //   940: goto -> 920
    //   943: pop
    //   944: goto -> 565
    //   947: aload_3
    //   948: iconst_0
    //   949: aaload
    //   950: checkcast java/lang/Integer
    //   953: invokevirtual intValue : ()I
    //   956: istore #4
    //   958: aload_3
    //   959: iconst_1
    //   960: aaload
    //   961: checkcast java/lang/String
    //   964: new java/lang/StringBuilder
    //   967: dup
    //   968: dup2_x1
    //   969: pop2
    //   970: invokespecial <init> : (Ljava/lang/String;)V
    //   973: ldc_w -378693316
    //   976: goto -> 1252
    //   979: ixor
    //   980: goto -> 1300
    //   983: ldc_w 675987429
    //   986: goto -> 486
    //   989: dup
    //   990: goto -> 1060
    //   993: isub
    //   994: goto -> 287
    //   997: sipush #177
    //   1000: isub
    //   1001: goto -> 1008
    //   1004: iadd
    //   1005: goto -> 774
    //   1008: dup
    //   1009: ldc_w 32768
    //   1012: goto -> 520
    //   1015: ldc_w 1647819149
    //   1018: goto -> 345
    //   1021: bipush #11
    //   1023: ishr
    //   1024: goto -> 500
    //   1027: dup
    //   1028: ldc_w 65534
    //   1031: goto -> 715
    //   1034: isub
    //   1035: goto -> 1383
    //   1038: ishl
    //   1039: ior
    //   1040: goto -> 910
    //   1043: bipush #11
    //   1045: ishr
    //   1046: goto -> 373
    //   1049: goto -> 674
    //   1052: ior
    //   1053: goto -> 1354
    //   1056: dup
    //   1057: goto -> 398
    //   1060: dup2_x2
    //   1061: pop2
    //   1062: dup2_x2
    //   1063: dup2_x1
    //   1064: pop2
    //   1065: invokevirtual setCharAt : (IC)V
    //   1068: goto -> 435
    //   1071: iand
    //   1072: bipush #6
    //   1074: goto -> 271
    //   1077: ldc_w -1114301234
    //   1080: goto -> 536
    //   1083: ishr
    //   1084: swap
    //   1085: bipush #12
    //   1087: goto -> 1038
    //   1090: if_icmpge -> 81
    //   1093: goto -> 1389
    //   1096: isub
    //   1097: goto -> 282
    //   1100: ishr
    //   1101: swap
    //   1102: bipush #14
    //   1104: goto -> 542
    //   1107: dup
    //   1108: goto -> 1111
    //   1111: ldc 65532
    //   1113: goto -> 408
    //   1116: ishl
    //   1117: ior
    //   1118: goto -> 635
    //   1121: i2c
    //   1122: goto -> 835
    //   1125: dup2
    //   1126: invokevirtual charAt : (I)C
    //   1129: goto -> 1056
    //   1132: isub
    //   1133: goto -> 1136
    //   1136: ldc_w 1922840892
    //   1139: goto -> 993
    //   1142: ishl
    //   1143: goto -> 626
    //   1146: ishr
    //   1147: swap
    //   1148: bipush #6
    //   1150: goto -> 394
    //   1153: aload_0
    //   1154: aload #7
    //   1156: aload #5
    //   1158: aload #6
    //   1160: ldc pz
    //   1162: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1165: goto -> 814
    //   1168: dup
    //   1169: goto -> 824
    //   1172: ldc_w 1922840892
    //   1175: goto -> 1096
    //   1178: iadd
    //   1179: goto -> 782
    //   1182: ldc_w 605993856
    //   1185: iadd
    //   1186: goto -> 1379
    //   1189: dup
    //   1190: ldc_w 49152
    //   1193: goto -> 312
    //   1196: bipush #15
    //   1198: iadd
    //   1199: goto -> 746
    //   1202: lookupswitch default -> 412, 532303313 -> 720, 639545821 -> 720, 1199534002 -> 1271, 1219938372 -> 1153, 1245847998 -> 893
    //   1252: ldc_w -67746990
    //   1255: goto -> 8
    //   1258: pop
    //   1259: goto -> 1438
    //   1262: isub
    //   1263: goto -> 179
    //   1266: swap
    //   1267: aastore
    //   1268: goto -> 129
    //   1271: aload_0
    //   1272: aload #7
    //   1274: aload #5
    //   1276: aload #6
    //   1278: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1281: goto -> 814
    //   1284: swap
    //   1285: dup
    //   1286: invokevirtual length : ()I
    //   1289: swap
    //   1290: dup_x2
    //   1291: pop
    //   1292: goto -> 482
    //   1295: bipush #43
    //   1297: goto -> 64
    //   1300: dup
    //   1301: goto -> 143
    //   1304: ldc_w -1254992493
    //   1307: goto -> 1182
    //   1310: iadd
    //   1311: goto -> 693
    //   1314: ldc_w 49152
    //   1317: iand
    //   1318: goto -> 326
    //   1321: isub
    //   1322: goto -> 68
    //   1325: iadd
    //   1326: goto -> 1202
    //   1329: swap
    //   1330: dup
    //   1331: invokevirtual length : ()I
    //   1334: swap
    //   1335: dup_x2
    //   1336: pop
    //   1337: goto -> 742
    //   1340: ldc_w 1348536005
    //   1343: goto -> 1325
    //   1346: getstatic pz.xyu : [Ljava/lang/invoke/MethodHandle;
    //   1349: iload #10
    //   1351: goto -> 925
    //   1354: sipush #136
    //   1357: goto -> 979
    //   1360: ishr
    //   1361: swap
    //   1362: bipush #7
    //   1364: goto -> 552
    //   1367: pop
    //   1368: goto -> 947
    //   1371: dup
    //   1372: goto -> 1314
    //   1375: iadd
    //   1376: goto -> 261
    //   1379: isub
    //   1380: goto -> 764
    //   1383: ldc_w 675987429
    //   1386: goto -> 57
    //   1389: pop
    //   1390: goto -> 250
    //   1393: iand
    //   1394: goto -> 1375
    //   1397: dup
    //   1398: ldc 64512
    //   1400: goto -> 447
    //   1403: pop2
    //   1404: invokevirtual toString : ()Ljava/lang/String;
    //   1407: ldc pz
    //   1409: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1412: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1415: astore #6
    //   1417: aload_3
    //   1418: iconst_3
    //   1419: aaload
    //   1420: checkcast java/lang/String
    //   1423: new java/lang/StringBuilder
    //   1426: dup
    //   1427: dup2_x1
    //   1428: pop2
    //   1429: invokespecial <init> : (Ljava/lang/String;)V
    //   1432: ldc_w -1675912813
    //   1435: goto -> 297
    //   1438: dup2
    //   1439: invokevirtual charAt : (I)C
    //   1442: goto -> 597
    //   1445: isub
    //   1446: goto -> 1172
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 605
    //   3: dup
    //   4: ldc 65532
    //   6: goto -> 913
    //   9: ldc_w 645203387
    //   12: goto -> 1057
    //   15: dup
    //   16: dup2_x2
    //   17: pop2
    //   18: dup2_x2
    //   19: dup2_x1
    //   20: pop2
    //   21: invokevirtual setCharAt : (IC)V
    //   24: goto -> 834
    //   27: ldc_w 858170635
    //   30: goto -> 327
    //   33: iadd
    //   34: goto -> 9
    //   37: lookupswitch default -> 1016, 368479982 -> 1294, 1269030098 -> 996, 1422345951 -> 201, 1867386393 -> 855
    //   80: bipush #10
    //   82: goto -> 1009
    //   85: ldc_w -925841875
    //   88: goto -> 126
    //   91: ldc_w 1677300426
    //   94: goto -> 709
    //   97: ldc_w 373993505
    //   100: goto -> 826
    //   103: pop
    //   104: goto -> 978
    //   107: bipush #104
    //   109: ixor
    //   110: goto -> 668
    //   113: ldc_w -2018783543
    //   116: ishl
    //   117: goto -> 1124
    //   120: if_icmpge -> 1265
    //   123: goto -> 1356
    //   126: ixor
    //   127: goto -> 214
    //   130: iand
    //   131: bipush #15
    //   133: goto -> 550
    //   136: iand
    //   137: iconst_0
    //   138: goto -> 271
    //   141: ldc_w -2057305015
    //   144: goto -> 893
    //   147: iand
    //   148: iconst_5
    //   149: goto -> 921
    //   152: bipush #32
    //   154: iadd
    //   155: goto -> 445
    //   158: dup2
    //   159: goto -> 1255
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
    //   188: ldc_w -1225378750
    //   191: goto -> 1187
    //   194: ldc_w -1061022401
    //   197: iand
    //   198: goto -> 1221
    //   201: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   204: goto -> 652
    //   207: dup
    //   208: ldc_w 65408
    //   211: goto -> 642
    //   214: swap
    //   215: dup
    //   216: invokevirtual length : ()I
    //   219: swap
    //   220: dup_x2
    //   221: pop
    //   222: goto -> 158
    //   225: isub
    //   226: goto -> 1109
    //   229: sipush #194
    //   232: isub
    //   233: goto -> 589
    //   236: bipush #14
    //   238: ishr
    //   239: goto -> 1129
    //   242: iadd
    //   243: goto -> 849
    //   246: ldc_w 2045881701
    //   249: goto -> 472
    //   252: bipush #102
    //   254: goto -> 861
    //   257: iadd
    //   258: goto -> 1181
    //   261: dup
    //   262: goto -> 717
    //   265: ldc_w 2037518557
    //   268: goto -> 713
    //   271: ishr
    //   272: swap
    //   273: bipush #16
    //   275: goto -> 490
    //   278: i2c
    //   279: goto -> 261
    //   282: isub
    //   283: goto -> 539
    //   286: dup
    //   287: ldc 65472
    //   289: goto -> 402
    //   292: astore_0
    //   293: new java/lang/invoke/MutableCallSite
    //   296: dup
    //   297: aload_0
    //   298: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   301: areturn
    //   302: ldc_w 36712585
    //   305: goto -> 1079
    //   308: ishl
    //   309: ior
    //   310: goto -> 152
    //   313: dup
    //   314: goto -> 758
    //   317: ixor
    //   318: goto -> 37
    //   321: ldc_w 977914647
    //   324: goto -> 693
    //   327: ixor
    //   328: goto -> 91
    //   331: ixor
    //   332: goto -> 1139
    //   335: isub
    //   336: goto -> 246
    //   339: ldc 65535
    //   341: goto -> 1237
    //   344: iadd
    //   345: goto -> 486
    //   348: ldc_w 2045881701
    //   351: goto -> 1083
    //   354: ldc_w 1550977403
    //   357: goto -> 1371
    //   360: if_icmpge -> 1313
    //   363: goto -> 1135
    //   366: ixor
    //   367: goto -> 901
    //   370: ldc_w 464450778
    //   373: goto -> 1381
    //   376: bipush #120
    //   378: iadd
    //   379: goto -> 932
    //   382: dup
    //   383: goto -> 518
    //   386: iadd
    //   387: goto -> 943
    //   390: ldc_w 905697420
    //   393: goto -> 282
    //   396: ldc_w 645203387
    //   399: goto -> 225
    //   402: iand
    //   403: bipush #6
    //   405: goto -> 1091
    //   408: iconst_0
    //   409: istore #11
    //   411: aload_3
    //   412: iconst_4
    //   413: aaload
    //   414: checkcast java/lang/Integer
    //   417: invokevirtual intValue : ()I
    //   420: istore #10
    //   422: goto -> 949
    //   425: ldc_w -1703580963
    //   428: ior
    //   429: goto -> 502
    //   432: ishr
    //   433: swap
    //   434: bipush #16
    //   436: goto -> 957
    //   439: ldc_w 1729744
    //   442: goto -> 366
    //   445: sipush #188
    //   448: isub
    //   449: goto -> 838
    //   452: ldc_w 977914647
    //   455: goto -> 33
    //   458: ior
    //   459: goto -> 302
    //   462: bipush #9
    //   464: goto -> 560
    //   467: ishl
    //   468: ior
    //   469: goto -> 207
    //   472: isub
    //   473: goto -> 27
    //   476: bipush #33
    //   478: isub
    //   479: goto -> 697
    //   482: dup
    //   483: goto -> 339
    //   486: iconst_1
    //   487: goto -> 458
    //   490: ishl
    //   491: ior
    //   492: goto -> 703
    //   495: ishr
    //   496: swap
    //   497: bipush #9
    //   499: goto -> 600
    //   502: iconst_1
    //   503: ior
    //   504: goto -> 1098
    //   507: iadd
    //   508: goto -> 354
    //   511: iadd
    //   512: goto -> 85
    //   515: goto -> 615
    //   518: iand
    //   519: goto -> 556
    //   522: dup
    //   523: ldc_w 32768
    //   526: goto -> 130
    //   529: ldc_w 398117785
    //   532: goto -> 1069
    //   535: ixor
    //   536: goto -> 1367
    //   539: ldc_w 2038106298
    //   542: goto -> 386
    //   545: ishl
    //   546: ior
    //   547: goto -> 879
    //   550: ishr
    //   551: swap
    //   552: iconst_1
    //   553: goto -> 1203
    //   556: iconst_0
    //   557: goto -> 1147
    //   560: ishr
    //   561: swap
    //   562: bipush #7
    //   564: goto -> 1105
    //   567: ior
    //   568: goto -> 1198
    //   571: ldc_w 1550977403
    //   574: goto -> 1065
    //   577: iadd
    //   578: goto -> 390
    //   581: ior
    //   582: goto -> 1340
    //   585: iand
    //   586: goto -> 615
    //   589: sipush #141
    //   592: iadd
    //   593: goto -> 1249
    //   596: pop
    //   597: goto -> 728
    //   600: ishl
    //   601: ior
    //   602: goto -> 229
    //   605: goto -> 408
    //   608: sipush #232
    //   611: iadd
    //   612: goto -> 376
    //   615: swap
    //   616: dup
    //   617: invokevirtual length : ()I
    //   620: swap
    //   621: dup_x2
    //   622: pop
    //   623: goto -> 939
    //   626: dup
    //   627: dup2_x2
    //   628: pop2
    //   629: dup2_x2
    //   630: dup2_x1
    //   631: pop2
    //   632: invokevirtual setCharAt : (IC)V
    //   635: goto -> 1087
    //   638: dup
    //   639: goto -> 844
    //   642: iand
    //   643: bipush #7
    //   645: goto -> 495
    //   648: isub
    //   649: goto -> 482
    //   652: iload #11
    //   654: ifeq -> 1300
    //   657: goto -> 1054
    //   660: iadd
    //   661: goto -> 452
    //   664: iconst_0
    //   665: goto -> 432
    //   668: sipush #205
    //   671: ixor
    //   672: goto -> 286
    //   675: ldc_w 161454101
    //   678: goto -> 113
    //   681: ldc_w 395615021
    //   684: goto -> 660
    //   687: ldc_w 1422782647
    //   690: goto -> 577
    //   693: iadd
    //   694: goto -> 396
    //   697: bipush #60
    //   699: iadd
    //   700: goto -> 1225
    //   703: bipush #111
    //   705: ixor
    //   706: goto -> 1261
    //   709: iadd
    //   710: goto -> 571
    //   713: ixor
    //   714: goto -> 439
    //   717: dup2_x2
    //   718: pop2
    //   719: dup2_x2
    //   720: dup2_x1
    //   721: pop2
    //   722: invokevirtual setCharAt : (IC)V
    //   725: goto -> 596
    //   728: ldc_w -2103940718
    //   731: goto -> 799
    //   734: isub
    //   735: goto -> 1118
    //   738: ishr
    //   739: swap
    //   740: bipush #14
    //   742: goto -> 467
    //   745: nop
    //   746: nop
    //   747: nop
    //   748: nop
    //   749: nop
    //   750: athrow
    //   751: dup
    //   752: ifnonnull -> 652
    //   755: goto -> 885
    //   758: ldc 64512
    //   760: goto -> 1026
    //   763: pop2
    //   764: invokevirtual toString : ()Ljava/lang/String;
    //   767: iconst_0
    //   768: ldc pz
    //   770: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   773: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   776: astore #6
    //   778: aload_3
    //   779: iconst_3
    //   780: aaload
    //   781: checkcast java/lang/String
    //   784: new java/lang/StringBuilder
    //   787: dup
    //   788: dup2_x1
    //   789: pop2
    //   790: invokespecial <init> : (Ljava/lang/String;)V
    //   793: ldc_w 1477702320
    //   796: goto -> 382
    //   799: ldc_w 2058706546
    //   802: goto -> 344
    //   805: ldc_w 373993505
    //   808: goto -> 889
    //   811: iadd
    //   812: goto -> 321
    //   815: aload_2
    //   816: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   819: goto -> 292
    //   822: ior
    //   823: goto -> 313
    //   826: iadd
    //   827: goto -> 1175
    //   830: iadd
    //   831: goto -> 1310
    //   834: pop
    //   835: goto -> 675
    //   838: dup
    //   839: ldc 65504
    //   841: goto -> 147
    //   844: ldc 65024
    //   846: goto -> 1352
    //   849: ldc_w 1511942227
    //   852: goto -> 875
    //   855: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   858: goto -> 652
    //   861: ixor
    //   862: goto -> 907
    //   865: iand
    //   866: bipush #9
    //   868: goto -> 989
    //   871: ishl
    //   872: goto -> 567
    //   875: ixor
    //   876: goto -> 1231
    //   879: dup
    //   880: ldc 65535
    //   882: goto -> 136
    //   885: pop
    //   886: goto -> 918
    //   889: iadd
    //   890: goto -> 681
    //   893: iand
    //   894: goto -> 1155
    //   897: ior
    //   898: goto -> 278
    //   901: ldc_w 438365469
    //   904: goto -> 242
    //   907: sipush #213
    //   910: goto -> 965
    //   913: iand
    //   914: iconst_2
    //   915: goto -> 738
    //   918: goto -> 162
    //   921: ishr
    //   922: swap
    //   923: bipush #11
    //   925: goto -> 1113
    //   928: ixor
    //   929: goto -> 1073
    //   932: sipush #128
    //   935: isub
    //   936: goto -> 3
    //   939: dup2
    //   940: goto -> 360
    //   943: ldc_w 847882423
    //   946: goto -> 257
    //   949: getstatic pz.xyu : [Ljava/lang/invoke/MethodHandle;
    //   952: iload #10
    //   954: goto -> 529
    //   957: ishl
    //   958: goto -> 897
    //   961: isub
    //   962: goto -> 687
    //   965: iadd
    //   966: goto -> 638
    //   969: dup2
    //   970: goto -> 120
    //   973: swap
    //   974: aastore
    //   975: goto -> 815
    //   978: dup2
    //   979: invokevirtual charAt : (I)C
    //   982: goto -> 107
    //   985: dup
    //   986: goto -> 1191
    //   989: ishr
    //   990: swap
    //   991: bipush #7
    //   993: goto -> 545
    //   996: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   999: goto -> 652
    //   1002: dup2
    //   1003: invokevirtual charAt : (I)C
    //   1006: goto -> 608
    //   1009: ishr
    //   1010: swap
    //   1011: bipush #6
    //   1013: goto -> 871
    //   1016: new java/lang/UnsupportedOperationException
    //   1019: dup
    //   1020: ldc 'Unsupported handle type!'
    //   1022: invokespecial <init> : (Ljava/lang/String;)V
    //   1025: athrow
    //   1026: iand
    //   1027: goto -> 80
    //   1030: ldc_w 168718164
    //   1033: goto -> 425
    //   1036: ldc_w 858170635
    //   1039: goto -> 928
    //   1042: ldc_w -1132277866
    //   1045: goto -> 511
    //   1048: ldc_w 398117785
    //   1051: goto -> 734
    //   1054: goto -> 815
    //   1057: isub
    //   1058: goto -> 973
    //   1061: ior
    //   1062: goto -> 1346
    //   1065: isub
    //   1066: goto -> 805
    //   1069: isub
    //   1070: goto -> 370
    //   1073: ldc_w 1677300426
    //   1076: goto -> 507
    //   1079: iand
    //   1080: goto -> 830
    //   1083: isub
    //   1084: goto -> 1036
    //   1087: pop
    //   1088: goto -> 1030
    //   1091: ishr
    //   1092: swap
    //   1093: bipush #10
    //   1095: goto -> 1170
    //   1098: ldc_w 36897
    //   1101: iand
    //   1102: goto -> 1245
    //   1105: ishl
    //   1106: goto -> 822
    //   1109: aaload
    //   1110: goto -> 751
    //   1113: ishl
    //   1114: ior
    //   1115: goto -> 522
    //   1118: ldc_w 464450778
    //   1121: goto -> 335
    //   1124: iconst_1
    //   1125: ior
    //   1126: goto -> 194
    //   1129: swap
    //   1130: iconst_2
    //   1131: ishl
    //   1132: goto -> 581
    //   1135: pop
    //   1136: goto -> 1002
    //   1139: bipush #20
    //   1141: goto -> 1166
    //   1144: goto -> 214
    //   1147: ior
    //   1148: goto -> 141
    //   1151: isub
    //   1152: goto -> 1215
    //   1155: swap
    //   1156: dup
    //   1157: invokevirtual length : ()I
    //   1160: swap
    //   1161: dup_x2
    //   1162: pop
    //   1163: goto -> 969
    //   1166: iadd
    //   1167: goto -> 252
    //   1170: ishl
    //   1171: ior
    //   1172: goto -> 476
    //   1175: ldc_w 395615021
    //   1178: goto -> 811
    //   1181: ldc_w 372494339
    //   1184: goto -> 317
    //   1187: dup
    //   1188: goto -> 535
    //   1191: ldc_w 49152
    //   1194: iand
    //   1195: goto -> 236
    //   1198: bipush #75
    //   1200: goto -> 1151
    //   1203: ishl
    //   1204: ior
    //   1205: goto -> 1241
    //   1208: dup2
    //   1209: invokevirtual charAt : (I)C
    //   1212: goto -> 985
    //   1215: sipush #204
    //   1218: goto -> 648
    //   1221: iadd
    //   1222: goto -> 515
    //   1225: dup
    //   1226: ldc 65472
    //   1228: goto -> 1375
    //   1231: ldc_w 1669186119
    //   1234: goto -> 961
    //   1237: iand
    //   1238: goto -> 664
    //   1241: i2c
    //   1242: goto -> 626
    //   1245: iadd
    //   1246: goto -> 1144
    //   1249: dup
    //   1250: ldc 65024
    //   1252: goto -> 865
    //   1255: if_icmpge -> 763
    //   1258: goto -> 103
    //   1261: i2c
    //   1262: goto -> 15
    //   1265: pop2
    //   1266: invokevirtual toString : ()Ljava/lang/String;
    //   1269: ldc pz
    //   1271: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1274: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1277: invokevirtual returnType : ()Ljava/lang/Class;
    //   1280: astore #7
    //   1282: aload_0
    //   1283: aload #6
    //   1285: aload #5
    //   1287: aload #7
    //   1289: iload #4
    //   1291: goto -> 265
    //   1294: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1297: goto -> 652
    //   1300: dup
    //   1301: getstatic pz.xyu : [Ljava/lang/invoke/MethodHandle;
    //   1304: swap
    //   1305: iload #10
    //   1307: goto -> 1048
    //   1310: goto -> 1155
    //   1313: pop2
    //   1314: invokevirtual toString : ()Ljava/lang/String;
    //   1317: astore #5
    //   1319: aload_3
    //   1320: iconst_2
    //   1321: aaload
    //   1322: checkcast java/lang/String
    //   1325: new java/lang/StringBuilder
    //   1328: dup
    //   1329: dup2_x1
    //   1330: pop2
    //   1331: invokespecial <init> : (Ljava/lang/String;)V
    //   1334: ldc_w 206435991
    //   1337: goto -> 1042
    //   1340: sipush #214
    //   1343: goto -> 331
    //   1346: ldc_w 771999237
    //   1349: goto -> 585
    //   1352: iand
    //   1353: goto -> 462
    //   1356: pop
    //   1357: goto -> 1208
    //   1360: ishr
    //   1361: swap
    //   1362: bipush #10
    //   1364: goto -> 308
    //   1367: iconst_0
    //   1368: goto -> 1061
    //   1371: isub
    //   1372: goto -> 97
    //   1375: iand
    //   1376: bipush #6
    //   1378: goto -> 1360
    //   1381: isub
    //   1382: goto -> 348
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\pz.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */