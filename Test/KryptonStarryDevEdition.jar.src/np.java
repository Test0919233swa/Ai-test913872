import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum np {
  hxt, btf, mns;
  
  public static final MethodHandle[] fnm;
  
  static {
    // Byte code:
    //   0: ldc np
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc -151272648
    //   7: ldc -2060945386
    //   9: ishl
    //   10: bipush #21
    //   12: ior
    //   13: ldc 561785045
    //   15: iand
    //   16: anewarray java/lang/invoke/MethodHandle
    //   19: putstatic np.fnm : [Ljava/lang/invoke/MethodHandle;
    //   22: goto -> 163
    //   25: pop2
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   31: iconst_0
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   37: checkcast np
    //   40: putstatic np.hxt : Lnp;
    //   43: ldc 431510893
    //   45: ldc -480923578
    //   47: isub
    //   48: ldc 912434471
    //   50: ixor
    //   51: ldc '衦?'
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   58: checkcast java/lang/StringBuilder
    //   61: goto -> 325
    //   64: ldc -1404752832
    //   66: ldc -954055602
    //   68: imul
    //   69: ldc 2102688640
    //   71: ixor
    //   72: ldc '㄀܀܀ᨀ'
    //   74: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   79: checkcast java/lang/StringBuilder
    //   82: goto -> 85
    //   85: swap
    //   86: ldc -1620676578
    //   88: ldc -1766918429
    //   90: ishr
    //   91: ldc -202584569
    //   93: ixor
    //   94: dup2
    //   95: if_icmpge -> 25
    //   98: pop
    //   99: dup2
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   105: dup
    //   106: ldc 65520
    //   108: iand
    //   109: iconst_4
    //   110: ishr
    //   111: swap
    //   112: bipush #12
    //   114: ishl
    //   115: ior
    //   116: dup
    //   117: ldc 65520
    //   119: iand
    //   120: iconst_4
    //   121: ishr
    //   122: swap
    //   123: bipush #12
    //   125: ishl
    //   126: ior
    //   127: iconst_3
    //   128: iadd
    //   129: bipush #7
    //   131: isub
    //   132: bipush #102
    //   134: ixor
    //   135: i2c
    //   136: dup
    //   137: dup2_x2
    //   138: pop2
    //   139: dup2_x2
    //   140: dup2_x1
    //   141: pop2
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   147: pop
    //   148: ldc -2141353439
    //   150: dup
    //   151: dup2
    //   152: iadd
    //   153: ishl
    //   154: isub
    //   155: ldc 2129093020
    //   157: ixor
    //   158: iadd
    //   159: swap
    //   160: goto -> 85
    //   163: goto -> 64
    //   166: swap
    //   167: ldc -503053545
    //   169: ldc 1782434388
    //   171: iadd
    //   172: ldc 1279380846
    //   174: ixor
    //   175: dup2
    //   176: if_icmpge -> 295
    //   179: pop
    //   180: dup2
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   186: sipush #232
    //   189: isub
    //   190: sipush #196
    //   193: iadd
    //   194: dup
    //   195: ldc 64512
    //   197: iand
    //   198: bipush #10
    //   200: ishr
    //   201: swap
    //   202: bipush #6
    //   204: ishl
    //   205: ior
    //   206: dup
    //   207: ldc 32768
    //   209: iand
    //   210: bipush #15
    //   212: ishr
    //   213: swap
    //   214: iconst_1
    //   215: ishl
    //   216: ior
    //   217: bipush #38
    //   219: isub
    //   220: i2c
    //   221: dup
    //   222: dup2_x2
    //   223: pop2
    //   224: dup2_x2
    //   225: dup2_x1
    //   226: pop2
    //   227: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   232: pop
    //   233: ldc 2108328426
    //   235: ldc -1137518933
    //   237: ldc 786984958
    //   239: imul
    //   240: iand
    //   241: iconst_1
    //   242: ior
    //   243: ldc -2066226879
    //   245: iand
    //   246: iadd
    //   247: swap
    //   248: goto -> 166
    //   251: pop2
    //   252: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   257: iconst_1
    //   258: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   263: checkcast np
    //   266: putstatic np.btf : Lnp;
    //   269: ldc 2098040378
    //   271: ldc 796321641
    //   273: ldc -425887604
    //   275: ishl
    //   276: iand
    //   277: iconst_0
    //   278: ior
    //   279: ldc 55137555
    //   281: iand
    //   282: ldc '〥ᐥᘥ〥'
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   289: checkcast java/lang/StringBuilder
    //   292: goto -> 166
    //   295: pop2
    //   296: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   301: iconst_2
    //   302: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   307: checkcast np
    //   310: putstatic np.mns : Lnp;
    //   313: <illegal opcode> JNT : ()[Lnp;
    //   318: checkcast [Lnp;
    //   321: putstatic np.xcc : [Lnp;
    //   324: return
    //   325: swap
    //   326: ldc 560074125
    //   328: ldc 507661938
    //   330: iadd
    //   331: iconst_0
    //   332: ior
    //   333: ldc 172036
    //   335: iand
    //   336: dup2
    //   337: if_icmpge -> 251
    //   340: pop
    //   341: dup2
    //   342: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   347: sipush #135
    //   350: ixor
    //   351: dup
    //   352: ldc 65535
    //   354: iand
    //   355: iconst_0
    //   356: ishr
    //   357: swap
    //   358: bipush #16
    //   360: ishl
    //   361: ior
    //   362: sipush #225
    //   365: ixor
    //   366: dup
    //   367: ldc 65024
    //   369: iand
    //   370: bipush #9
    //   372: ishr
    //   373: swap
    //   374: bipush #7
    //   376: ishl
    //   377: ior
    //   378: dup
    //   379: ldc 65535
    //   381: iand
    //   382: iconst_0
    //   383: ishr
    //   384: swap
    //   385: bipush #16
    //   387: ishl
    //   388: ior
    //   389: i2c
    //   390: dup
    //   391: dup2_x2
    //   392: pop2
    //   393: dup2_x2
    //   394: dup2_x1
    //   395: pop2
    //   396: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   401: pop
    //   402: ldc -328753385
    //   404: ldc -1528049436
    //   406: ishr
    //   407: ldc -20547088
    //   409: ixor
    //   410: iadd
    //   411: swap
    //   412: goto -> 325
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 761
    //   3: iadd
    //   4: goto -> 624
    //   7: ixor
    //   8: goto -> 269
    //   11: ldc 907111654
    //   13: goto -> 588
    //   16: isub
    //   17: goto -> 845
    //   20: iadd
    //   21: goto -> 498
    //   24: if_icmpge -> 275
    //   27: goto -> 628
    //   30: ior
    //   31: goto -> 642
    //   34: ldc 1256311802
    //   36: goto -> 704
    //   39: ixor
    //   40: goto -> 1232
    //   43: ldc 1497063614
    //   45: goto -> 452
    //   48: ldc -1102514518
    //   50: goto -> 989
    //   53: iadd
    //   54: goto -> 995
    //   57: ldc 1739308137
    //   59: goto -> 545
    //   62: bipush #59
    //   64: goto -> 494
    //   67: bipush #85
    //   69: goto -> 1244
    //   72: iadd
    //   73: goto -> 1248
    //   76: ior
    //   77: goto -> 698
    //   80: if_icmpge -> 900
    //   83: goto -> 575
    //   86: ixor
    //   87: goto -> 323
    //   90: ldc 1238589105
    //   92: goto -> 975
    //   95: ldc -2075145475
    //   97: goto -> 109
    //   100: ldc 1116734209
    //   102: goto -> 165
    //   105: dup2
    //   106: goto -> 80
    //   109: imul
    //   110: goto -> 242
    //   113: isub
    //   114: goto -> 638
    //   117: iadd
    //   118: goto -> 410
    //   121: isub
    //   122: goto -> 786
    //   125: ixor
    //   126: goto -> 632
    //   129: isub
    //   130: goto -> 770
    //   133: iadd
    //   134: goto -> 1022
    //   137: ldc 65535
    //   139: goto -> 232
    //   142: ldc 1277550281
    //   144: goto -> 1306
    //   147: bipush #63
    //   149: goto -> 133
    //   152: ldc 65504
    //   154: goto -> 1153
    //   157: ishl
    //   158: goto -> 668
    //   161: ixor
    //   162: goto -> 1226
    //   165: iand
    //   166: goto -> 1130
    //   169: ixor
    //   170: goto -> 947
    //   173: isub
    //   174: goto -> 827
    //   177: dup
    //   178: dup2_x2
    //   179: pop2
    //   180: dup2_x2
    //   181: dup2_x1
    //   182: pop2
    //   183: invokevirtual setCharAt : (IC)V
    //   186: goto -> 1286
    //   189: dup
    //   190: ifnonnull -> 604
    //   193: goto -> 927
    //   196: ldc 816576659
    //   198: goto -> 753
    //   201: ixor
    //   202: goto -> 1119
    //   205: ldc 665943464
    //   207: goto -> 121
    //   210: iadd
    //   211: goto -> 585
    //   214: isub
    //   215: goto -> 518
    //   218: ior
    //   219: goto -> 579
    //   222: bipush #65
    //   224: goto -> 3
    //   227: ldc 1343896127
    //   229: goto -> 72
    //   232: iand
    //   233: goto -> 360
    //   236: if_icmpge -> 1157
    //   239: goto -> 939
    //   242: ldc 815559779
    //   244: goto -> 813
    //   247: swap
    //   248: aastore
    //   249: goto -> 479
    //   252: ldc 1266245201
    //   254: goto -> 1113
    //   257: iand
    //   258: goto -> 343
    //   261: iadd
    //   262: goto -> 1101
    //   265: ior
    //   266: goto -> 662
    //   269: sipush #200
    //   272: goto -> 86
    //   275: pop2
    //   276: invokevirtual toString : ()Ljava/lang/String;
    //   279: ldc np
    //   281: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   284: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   287: astore #6
    //   289: aload_3
    //   290: iconst_3
    //   291: aaload
    //   292: checkcast java/lang/String
    //   295: new java/lang/StringBuilder
    //   298: dup
    //   299: dup2_x1
    //   300: pop2
    //   301: invokespecial <init> : (Ljava/lang/String;)V
    //   304: ldc 1123246895
    //   306: goto -> 646
    //   309: ior
    //   310: goto -> 100
    //   313: ldc -1099752506
    //   315: goto -> 1057
    //   318: ldc 65472
    //   320: goto -> 1090
    //   323: sipush #215
    //   326: goto -> 694
    //   329: bipush #71
    //   331: goto -> 563
    //   334: isub
    //   335: goto -> 1107
    //   338: ldc 65472
    //   340: goto -> 690
    //   343: bipush #9
    //   345: goto -> 1050
    //   348: ior
    //   349: goto -> 368
    //   352: iand
    //   353: goto -> 1011
    //   356: iadd
    //   357: goto -> 1061
    //   360: iconst_0
    //   361: goto -> 1034
    //   364: isub
    //   365: goto -> 196
    //   368: ldc -268435598
    //   370: goto -> 712
    //   373: bipush #14
    //   375: goto -> 652
    //   378: dup
    //   379: dup2_x2
    //   380: pop2
    //   381: dup2_x2
    //   382: dup2_x1
    //   383: pop2
    //   384: invokevirtual setCharAt : (IC)V
    //   387: goto -> 1310
    //   390: pop
    //   391: goto -> 48
    //   394: bipush #76
    //   396: goto -> 161
    //   399: dup
    //   400: goto -> 318
    //   403: dup2
    //   404: invokevirtual charAt : (I)C
    //   407: goto -> 968
    //   410: ldc_w 1478625207
    //   413: goto -> 720
    //   416: aload_0
    //   417: aload #7
    //   419: aload #5
    //   421: aload #6
    //   423: ldc np
    //   425: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   428: goto -> 604
    //   431: i2c
    //   432: goto -> 1294
    //   435: bipush #6
    //   437: goto -> 820
    //   440: iadd
    //   441: goto -> 1001
    //   444: isub
    //   445: goto -> 57
    //   448: ishl
    //   449: goto -> 549
    //   452: ixor
    //   453: goto -> 11
    //   456: swap
    //   457: dup
    //   458: invokevirtual length : ()I
    //   461: swap
    //   462: dup_x2
    //   463: pop
    //   464: goto -> 964
    //   467: ldc_w 1772610553
    //   470: goto -> 125
    //   473: ldc_w 547014803
    //   476: goto -> 117
    //   479: aload_2
    //   480: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   483: goto -> 1134
    //   486: iand
    //   487: goto -> 373
    //   490: dup
    //   491: goto -> 152
    //   494: iadd
    //   495: goto -> 490
    //   498: iconst_1
    //   499: goto -> 309
    //   502: ior
    //   503: goto -> 684
    //   506: ldc_w 49152
    //   509: goto -> 486
    //   512: ldc_w -958420854
    //   515: goto -> 95
    //   518: ldc_w 670652188
    //   521: goto -> 716
    //   524: iadd
    //   525: goto -> 781
    //   528: sipush #209
    //   531: goto -> 1149
    //   534: aload_0
    //   535: aload #7
    //   537: aload #6
    //   539: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   542: goto -> 604
    //   545: isub
    //   546: goto -> 1346
    //   549: ior
    //   550: goto -> 431
    //   553: iand
    //   554: goto -> 935
    //   557: sipush #207
    //   560: goto -> 113
    //   563: ixor
    //   564: goto -> 399
    //   567: ixor
    //   568: goto -> 222
    //   571: iadd
    //   572: goto -> 557
    //   575: pop
    //   576: goto -> 403
    //   579: sipush #250
    //   582: goto -> 1007
    //   585: goto -> 1011
    //   588: ixor
    //   589: goto -> 1084
    //   592: iconst_5
    //   593: goto -> 735
    //   596: iadd
    //   597: goto -> 1238
    //   600: aaload
    //   601: goto -> 189
    //   604: dup
    //   605: getstatic np.fnm : [Ljava/lang/invoke/MethodHandle;
    //   608: swap
    //   609: iload #10
    //   611: goto -> 473
    //   614: ldc 65024
    //   616: goto -> 257
    //   619: bipush #77
    //   621: goto -> 1026
    //   624: dup
    //   625: goto -> 614
    //   628: pop
    //   629: goto -> 1094
    //   632: ldc_w 1903332060
    //   635: goto -> 985
    //   638: dup
    //   639: goto -> 338
    //   642: i2c
    //   643: goto -> 177
    //   646: ldc_w -722664084
    //   649: goto -> 76
    //   652: ishr
    //   653: swap
    //   654: iconst_2
    //   655: goto -> 1274
    //   658: iadd
    //   659: goto -> 1177
    //   662: sipush #143
    //   665: goto -> 567
    //   668: ior
    //   669: goto -> 67
    //   672: iadd
    //   673: goto -> 43
    //   676: dup
    //   677: goto -> 775
    //   680: ishl
    //   681: goto -> 1278
    //   684: ldc_w -2147475200
    //   687: goto -> 352
    //   690: iand
    //   691: goto -> 435
    //   694: ixor
    //   695: goto -> 1222
    //   698: ldc_w -687904913
    //   701: goto -> 931
    //   704: isub
    //   705: goto -> 205
    //   708: isub
    //   709: goto -> 528
    //   712: ixor
    //   713: goto -> 658
    //   716: iadd
    //   717: goto -> 34
    //   720: isub
    //   721: goto -> 142
    //   724: ishr
    //   725: swap
    //   726: bipush #14
    //   728: goto -> 680
    //   731: isub
    //   732: goto -> 600
    //   735: ishr
    //   736: swap
    //   737: bipush #11
    //   739: goto -> 448
    //   742: sipush #147
    //   745: iadd
    //   746: goto -> 147
    //   749: isub
    //   750: goto -> 1041
    //   753: isub
    //   754: goto -> 227
    //   757: isub
    //   758: goto -> 467
    //   761: goto -> 1208
    //   764: ldc_w 547014803
    //   767: goto -> 261
    //   770: bipush #57
    //   772: goto -> 571
    //   775: ldc_w 65532
    //   778: goto -> 553
    //   781: bipush #11
    //   783: goto -> 129
    //   786: ldc_w 983443675
    //   789: goto -> 1030
    //   792: ishl
    //   793: goto -> 1282
    //   796: ldc_w 56110237
    //   799: goto -> 596
    //   802: new java/lang/UnsupportedOperationException
    //   805: dup
    //   806: ldc_w 'Unsupported handle type!'
    //   809: invokespecial <init> : (Ljava/lang/String;)V
    //   812: athrow
    //   813: ixor
    //   814: goto -> 210
    //   817: goto -> 1119
    //   820: ishr
    //   821: swap
    //   822: bipush #10
    //   824: goto -> 943
    //   827: ldc 1739308137
    //   829: goto -> 757
    //   832: aload_0
    //   833: aload #7
    //   835: aload #5
    //   837: aload #6
    //   839: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   842: goto -> 604
    //   845: i2c
    //   846: goto -> 378
    //   849: lookupswitch default -> 802, 509898783 -> 1190, 615985071 -> 534, 730372141 -> 832, 1050785833 -> 416, 1784283880 -> 1190
    //   900: pop2
    //   901: invokevirtual toString : ()Ljava/lang/String;
    //   904: astore #5
    //   906: aload_3
    //   907: iconst_2
    //   908: aaload
    //   909: checkcast java/lang/String
    //   912: new java/lang/StringBuilder
    //   915: dup
    //   916: dup2_x1
    //   917: pop2
    //   918: invokespecial <init> : (Ljava/lang/String;)V
    //   921: ldc_w 1958499439
    //   924: goto -> 90
    //   927: pop
    //   928: goto -> 1314
    //   931: ixor
    //   932: goto -> 456
    //   935: iconst_2
    //   936: goto -> 724
    //   939: pop
    //   940: goto -> 952
    //   943: ishl
    //   944: goto -> 30
    //   947: bipush #52
    //   949: goto -> 524
    //   952: dup2
    //   953: invokevirtual charAt : (I)C
    //   956: goto -> 1077
    //   959: ldc 1343896127
    //   961: goto -> 53
    //   964: dup2
    //   965: goto -> 236
    //   968: sipush #246
    //   971: isub
    //   972: goto -> 1203
    //   975: ior
    //   976: goto -> 1180
    //   979: sipush #130
    //   982: goto -> 169
    //   985: isub
    //   986: goto -> 247
    //   989: ldc_w -282657396
    //   992: goto -> 20
    //   995: ldc_w 2090322206
    //   998: goto -> 440
    //   1001: ldc_w 1702383322
    //   1004: goto -> 173
    //   1007: ixor
    //   1008: goto -> 619
    //   1011: swap
    //   1012: dup
    //   1013: invokevirtual length : ()I
    //   1016: swap
    //   1017: dup_x2
    //   1018: pop
    //   1019: goto -> 1067
    //   1022: dup
    //   1023: goto -> 137
    //   1026: iadd
    //   1027: goto -> 1184
    //   1030: iadd
    //   1031: goto -> 849
    //   1034: ishr
    //   1035: swap
    //   1036: bipush #16
    //   1038: goto -> 1046
    //   1041: ldc 1277550281
    //   1043: goto -> 364
    //   1046: ishl
    //   1047: goto -> 218
    //   1050: ishr
    //   1051: swap
    //   1052: bipush #7
    //   1054: goto -> 792
    //   1057: isub
    //   1058: goto -> 1071
    //   1061: ldc_w 1702383322
    //   1064: goto -> 444
    //   1067: dup2
    //   1068: goto -> 24
    //   1071: ldc_w 99454012
    //   1074: goto -> 201
    //   1077: sipush #211
    //   1080: ixor
    //   1081: goto -> 329
    //   1084: ldc_w 1297983940
    //   1087: goto -> 214
    //   1090: iand
    //   1091: goto -> 1144
    //   1094: dup2
    //   1095: invokevirtual charAt : (I)C
    //   1098: goto -> 742
    //   1101: ldc_w 1478625207
    //   1104: goto -> 749
    //   1107: ldc_w 3546979
    //   1110: goto -> 672
    //   1113: ldc_w -269554910
    //   1116: goto -> 348
    //   1119: swap
    //   1120: dup
    //   1121: invokevirtual length : ()I
    //   1124: swap
    //   1125: dup_x2
    //   1126: pop
    //   1127: goto -> 105
    //   1130: iadd
    //   1131: goto -> 817
    //   1134: astore_0
    //   1135: new java/lang/invoke/MutableCallSite
    //   1138: dup
    //   1139: aload_0
    //   1140: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1143: areturn
    //   1144: bipush #6
    //   1146: goto -> 1254
    //   1149: ixor
    //   1150: goto -> 676
    //   1153: iand
    //   1154: goto -> 592
    //   1157: pop2
    //   1158: invokevirtual toString : ()Ljava/lang/String;
    //   1161: iconst_0
    //   1162: ldc np
    //   1164: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1167: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1170: astore #7
    //   1172: iload #4
    //   1174: goto -> 796
    //   1177: goto -> 456
    //   1180: iconst_0
    //   1181: goto -> 502
    //   1184: sipush #228
    //   1187: goto -> 708
    //   1190: aload_0
    //   1191: aload #7
    //   1193: aload #5
    //   1195: aload #6
    //   1197: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1200: goto -> 604
    //   1203: bipush #99
    //   1205: goto -> 7
    //   1208: aload_3
    //   1209: iconst_4
    //   1210: aaload
    //   1211: checkcast java/lang/Integer
    //   1214: invokevirtual intValue : ()I
    //   1217: istore #10
    //   1219: goto -> 1261
    //   1222: dup
    //   1223: goto -> 506
    //   1226: sipush #232
    //   1229: goto -> 16
    //   1232: ldc_w 1903332060
    //   1235: goto -> 731
    //   1238: ldc_w 682566381
    //   1241: goto -> 334
    //   1244: ixor
    //   1245: goto -> 979
    //   1248: ldc_w 2090322206
    //   1251: goto -> 356
    //   1254: ishr
    //   1255: swap
    //   1256: bipush #10
    //   1258: goto -> 157
    //   1261: getstatic np.fnm : [Ljava/lang/invoke/MethodHandle;
    //   1264: iload #10
    //   1266: goto -> 764
    //   1269: ldc 816576659
    //   1271: goto -> 1290
    //   1274: ishl
    //   1275: goto -> 265
    //   1278: ior
    //   1279: goto -> 394
    //   1282: ior
    //   1283: goto -> 62
    //   1286: pop
    //   1287: goto -> 252
    //   1290: isub
    //   1291: goto -> 959
    //   1294: dup
    //   1295: dup2_x2
    //   1296: pop2
    //   1297: dup2_x2
    //   1298: dup2_x1
    //   1299: pop2
    //   1300: invokevirtual setCharAt : (IC)V
    //   1303: goto -> 390
    //   1306: isub
    //   1307: goto -> 1269
    //   1310: pop
    //   1311: goto -> 512
    //   1314: aload_3
    //   1315: iconst_0
    //   1316: aaload
    //   1317: checkcast java/lang/Integer
    //   1320: invokevirtual intValue : ()I
    //   1323: istore #4
    //   1325: aload_3
    //   1326: iconst_1
    //   1327: aaload
    //   1328: checkcast java/lang/String
    //   1331: new java/lang/StringBuilder
    //   1334: dup
    //   1335: dup2_x1
    //   1336: pop2
    //   1337: invokespecial <init> : (Ljava/lang/String;)V
    //   1340: ldc_w -1000298494
    //   1343: goto -> 313
    //   1346: ldc_w 1772610553
    //   1349: goto -> 39
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 728
    //   3: ior
    //   4: goto -> 1319
    //   7: ldc_w 929708701
    //   10: goto -> 1054
    //   13: ldc_w 760347848
    //   16: goto -> 586
    //   19: ior
    //   20: goto -> 960
    //   23: ior
    //   24: goto -> 455
    //   27: pop
    //   28: goto -> 13
    //   31: ixor
    //   32: goto -> 750
    //   35: ldc_w 1189494939
    //   38: goto -> 260
    //   41: swap
    //   42: dup
    //   43: invokevirtual length : ()I
    //   46: swap
    //   47: dup_x2
    //   48: pop
    //   49: goto -> 218
    //   52: dup
    //   53: dup2_x2
    //   54: pop2
    //   55: dup2_x2
    //   56: dup2_x1
    //   57: pop2
    //   58: invokevirtual setCharAt : (IC)V
    //   61: goto -> 342
    //   64: iconst_0
    //   65: goto -> 714
    //   68: ldc_w 1483255929
    //   71: goto -> 945
    //   74: ldc_w 1748232776
    //   77: goto -> 564
    //   80: ior
    //   81: goto -> 1342
    //   84: ldc_w -1914759764
    //   87: goto -> 1371
    //   90: dup
    //   91: goto -> 1149
    //   94: ixor
    //   95: goto -> 322
    //   98: ishl
    //   99: goto -> 19
    //   102: ldc_w 2089779812
    //   105: goto -> 451
    //   108: ishr
    //   109: swap
    //   110: bipush #14
    //   112: goto -> 1131
    //   115: iand
    //   116: goto -> 782
    //   119: ldc_w 391541169
    //   122: goto -> 276
    //   125: iconst_0
    //   126: goto -> 198
    //   129: ldc_w 1223788450
    //   132: goto -> 913
    //   135: ior
    //   136: goto -> 90
    //   139: ldc_w -1102849646
    //   142: imul
    //   143: goto -> 280
    //   146: bipush #101
    //   148: goto -> 1158
    //   151: ixor
    //   152: goto -> 1296
    //   155: dup2
    //   156: invokevirtual charAt : (I)C
    //   159: goto -> 1112
    //   162: dup
    //   163: goto -> 1247
    //   166: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   169: goto -> 1224
    //   172: ior
    //   173: goto -> 843
    //   176: dup
    //   177: goto -> 954
    //   180: iadd
    //   181: goto -> 971
    //   184: i2c
    //   185: goto -> 1062
    //   188: isub
    //   189: goto -> 903
    //   192: ldc_w -382952120
    //   195: goto -> 139
    //   198: iand
    //   199: goto -> 1006
    //   202: ixor
    //   203: goto -> 180
    //   206: iand
    //   207: goto -> 1191
    //   210: isub
    //   211: goto -> 370
    //   214: iadd
    //   215: goto -> 1416
    //   218: dup2
    //   219: goto -> 531
    //   222: aload_3
    //   223: iconst_0
    //   224: aaload
    //   225: checkcast java/lang/Integer
    //   228: invokevirtual intValue : ()I
    //   231: istore #4
    //   233: aload_3
    //   234: iconst_1
    //   235: aaload
    //   236: checkcast java/lang/String
    //   239: new java/lang/StringBuilder
    //   242: dup
    //   243: dup2_x1
    //   244: pop2
    //   245: invokespecial <init> : (Ljava/lang/String;)V
    //   248: ldc_w 1545874869
    //   251: goto -> 680
    //   254: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   257: goto -> 1224
    //   260: isub
    //   261: goto -> 1102
    //   264: bipush #38
    //   266: goto -> 600
    //   269: dup2
    //   270: invokevirtual charAt : (I)C
    //   273: goto -> 897
    //   276: ixor
    //   277: goto -> 554
    //   280: iushr
    //   281: goto -> 64
    //   284: ishr
    //   285: swap
    //   286: iconst_2
    //   287: goto -> 98
    //   290: dup
    //   291: goto -> 1386
    //   294: iadd
    //   295: goto -> 968
    //   298: iand
    //   299: goto -> 612
    //   302: sipush #189
    //   305: goto -> 645
    //   308: iadd
    //   309: goto -> 362
    //   312: ldc_w 1946625836
    //   315: goto -> 1108
    //   318: iand
    //   319: goto -> 1391
    //   322: ldc_w 929708701
    //   325: goto -> 998
    //   328: isub
    //   329: goto -> 1185
    //   332: i2c
    //   333: goto -> 1028
    //   336: sipush #226
    //   339: goto -> 1382
    //   342: pop
    //   343: goto -> 84
    //   346: isub
    //   347: goto -> 302
    //   350: ior
    //   351: goto -> 336
    //   354: isub
    //   355: goto -> 616
    //   358: pop
    //   359: goto -> 1017
    //   362: i2c
    //   363: goto -> 52
    //   366: iadd
    //   367: goto -> 264
    //   370: ldc_w 1832096775
    //   373: goto -> 731
    //   376: lookupswitch default -> 861, 367736547 -> 525, 1818245687 -> 166, 1942871076 -> 254, 2002459405 -> 1175
    //   420: pop2
    //   421: invokevirtual toString : ()Ljava/lang/String;
    //   424: astore #5
    //   426: aload_3
    //   427: iconst_2
    //   428: aaload
    //   429: checkcast java/lang/String
    //   432: new java/lang/StringBuilder
    //   435: dup
    //   436: dup2_x1
    //   437: pop2
    //   438: invokespecial <init> : (Ljava/lang/String;)V
    //   441: ldc_w -178982711
    //   444: goto -> 192
    //   447: dup
    //   448: goto -> 537
    //   451: ixor
    //   452: goto -> 1399
    //   455: bipush #110
    //   457: goto -> 1239
    //   460: ishr
    //   461: swap
    //   462: bipush #15
    //   464: goto -> 1220
    //   467: isub
    //   468: goto -> 925
    //   471: ishl
    //   472: goto -> 80
    //   475: ldc_w -1925431891
    //   478: goto -> 710
    //   481: ishl
    //   482: goto -> 135
    //   485: pop2
    //   486: invokevirtual toString : ()Ljava/lang/String;
    //   489: ldc np
    //   491: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   494: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   497: invokevirtual returnType : ()Ljava/lang/Class;
    //   500: astore #7
    //   502: aload_0
    //   503: aload #6
    //   505: aload #5
    //   507: aload #7
    //   509: iload #4
    //   511: goto -> 102
    //   514: iand
    //   515: goto -> 41
    //   518: dup
    //   519: ifnonnull -> 1224
    //   522: goto -> 696
    //   525: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   528: goto -> 1224
    //   531: if_icmpge -> 420
    //   534: goto -> 872
    //   537: ldc_w 49152
    //   540: goto -> 662
    //   543: isub
    //   544: goto -> 119
    //   547: ishr
    //   548: swap
    //   549: bipush #12
    //   551: goto -> 471
    //   554: aaload
    //   555: goto -> 518
    //   558: ldc_w 810667014
    //   561: goto -> 637
    //   564: ixor
    //   565: goto -> 35
    //   568: ior
    //   569: goto -> 1040
    //   572: ldc_w 501741812
    //   575: goto -> 578
    //   578: ixor
    //   579: goto -> 887
    //   582: iand
    //   583: goto -> 745
    //   586: dup
    //   587: goto -> 354
    //   590: ixor
    //   591: goto -> 1162
    //   594: sipush #219
    //   597: goto -> 1154
    //   600: ixor
    //   601: goto -> 162
    //   604: ior
    //   605: goto -> 332
    //   608: ixor
    //   609: goto -> 7
    //   612: iconst_4
    //   613: goto -> 836
    //   616: iconst_1
    //   617: goto -> 1082
    //   620: iconst_0
    //   621: istore #11
    //   623: aload_3
    //   624: iconst_4
    //   625: aaload
    //   626: checkcast java/lang/Integer
    //   629: invokevirtual intValue : ()I
    //   632: istore #10
    //   634: goto -> 822
    //   637: isub
    //   638: goto -> 68
    //   641: iadd
    //   642: goto -> 1202
    //   645: ixor
    //   646: goto -> 1377
    //   649: iadd
    //   650: goto -> 707
    //   653: ldc_w 1978784622
    //   656: goto -> 3
    //   659: goto -> 222
    //   662: iand
    //   663: goto -> 1325
    //   666: dup
    //   667: getstatic np.fnm : [Ljava/lang/invoke/MethodHandle;
    //   670: swap
    //   671: iload #10
    //   673: goto -> 756
    //   676: iadd
    //   677: goto -> 881
    //   680: ldc_w 1795233364
    //   683: goto -> 1354
    //   686: if_icmpge -> 1260
    //   689: goto -> 358
    //   692: ishl
    //   693: goto -> 778
    //   696: pop
    //   697: goto -> 659
    //   700: pop
    //   701: goto -> 935
    //   704: goto -> 1253
    //   707: goto -> 1191
    //   710: ixor
    //   711: goto -> 649
    //   714: ior
    //   715: goto -> 772
    //   718: ldc_w 1578534767
    //   721: goto -> 909
    //   724: iconst_4
    //   725: goto -> 547
    //   728: goto -> 620
    //   731: iadd
    //   732: goto -> 572
    //   735: ldc_w 564965386
    //   738: goto -> 328
    //   741: ishl
    //   742: goto -> 568
    //   745: bipush #14
    //   747: goto -> 849
    //   750: ldc_w 691431394
    //   753: goto -> 210
    //   756: ldc_w 1946625836
    //   759: goto -> 467
    //   762: sipush #136
    //   765: goto -> 1094
    //   768: dup
    //   769: goto -> 125
    //   772: ldc_w -738000374
    //   775: goto -> 206
    //   778: ior
    //   779: goto -> 1336
    //   782: bipush #10
    //   784: goto -> 1168
    //   787: iadd
    //   788: goto -> 855
    //   791: sipush #192
    //   794: goto -> 964
    //   797: ldc_w 564965386
    //   800: goto -> 188
    //   803: if_icmpge -> 485
    //   806: goto -> 917
    //   809: ldc 64512
    //   811: goto -> 115
    //   814: iconst_0
    //   815: goto -> 172
    //   818: ixor
    //   819: goto -> 1422
    //   822: getstatic np.fnm : [Ljava/lang/invoke/MethodHandle;
    //   825: iload #10
    //   827: goto -> 312
    //   830: ldc_w -313091089
    //   833: goto -> 1135
    //   836: ishr
    //   837: swap
    //   838: bipush #12
    //   840: goto -> 481
    //   843: ldc_w 8945666
    //   846: goto -> 514
    //   849: ishr
    //   850: swap
    //   851: iconst_2
    //   852: goto -> 692
    //   855: sipush #200
    //   858: goto -> 366
    //   861: new java/lang/UnsupportedOperationException
    //   864: dup
    //   865: ldc_w 'Unsupported handle type!'
    //   868: invokespecial <init> : (Ljava/lang/String;)V
    //   871: athrow
    //   872: pop
    //   873: goto -> 269
    //   876: swap
    //   877: aastore
    //   878: goto -> 1253
    //   881: ldc_w -2050402936
    //   884: goto -> 202
    //   887: ldc_w 1890514431
    //   890: goto -> 1078
    //   893: iconst_2
    //   894: goto -> 108
    //   897: bipush #99
    //   899: ixor
    //   900: goto -> 594
    //   903: ldc_w 369483788
    //   906: goto -> 1058
    //   909: iadd
    //   910: goto -> 974
    //   913: imul
    //   914: goto -> 475
    //   917: pop
    //   918: goto -> 155
    //   921: iadd
    //   922: goto -> 176
    //   925: ldc_w 1077760041
    //   928: goto -> 1002
    //   931: isub
    //   932: goto -> 146
    //   935: ldc_w -1166822154
    //   938: goto -> 129
    //   941: dup2
    //   942: goto -> 686
    //   945: isub
    //   946: goto -> 376
    //   949: bipush #77
    //   951: goto -> 787
    //   954: ldc_w 49152
    //   957: goto -> 582
    //   960: dup
    //   961: goto -> 809
    //   964: iadd
    //   965: goto -> 762
    //   968: goto -> 1296
    //   971: goto -> 41
    //   974: ldc_w 1033721478
    //   977: goto -> 31
    //   980: iadd
    //   981: goto -> 74
    //   984: ior
    //   985: goto -> 1358
    //   988: iadd
    //   989: goto -> 290
    //   992: sipush #137
    //   995: goto -> 1050
    //   998: iadd
    //   999: goto -> 1348
    //   1002: iadd
    //   1003: goto -> 735
    //   1006: bipush #16
    //   1008: goto -> 1125
    //   1011: ldc_w 1748232776
    //   1014: goto -> 590
    //   1017: dup2
    //   1018: invokevirtual charAt : (I)C
    //   1021: goto -> 1232
    //   1024: ixor
    //   1025: goto -> 876
    //   1028: dup
    //   1029: dup2_x2
    //   1030: pop2
    //   1031: dup2_x2
    //   1032: dup2_x1
    //   1033: pop2
    //   1034: invokevirtual setCharAt : (IC)V
    //   1037: goto -> 700
    //   1040: sipush #240
    //   1043: goto -> 214
    //   1046: dup
    //   1047: goto -> 1313
    //   1050: isub
    //   1051: goto -> 768
    //   1054: iadd
    //   1055: goto -> 1214
    //   1058: ixor
    //   1059: goto -> 1119
    //   1062: dup
    //   1063: dup2_x2
    //   1064: pop2
    //   1065: dup2_x2
    //   1066: dup2_x1
    //   1067: pop2
    //   1068: invokevirtual setCharAt : (IC)V
    //   1071: goto -> 27
    //   1074: ishl
    //   1075: goto -> 984
    //   1078: iadd
    //   1079: goto -> 558
    //   1082: ior
    //   1083: goto -> 830
    //   1086: iadd
    //   1087: goto -> 797
    //   1090: iadd
    //   1091: goto -> 718
    //   1094: ixor
    //   1095: goto -> 992
    //   1098: iand
    //   1099: goto -> 1210
    //   1102: ldc_w 391541169
    //   1105: goto -> 1024
    //   1108: isub
    //   1109: goto -> 1307
    //   1112: sipush #163
    //   1115: ixor
    //   1116: goto -> 1330
    //   1119: ldc_w 2022380884
    //   1122: goto -> 94
    //   1125: ishr
    //   1126: swap
    //   1127: iconst_0
    //   1128: goto -> 741
    //   1131: ishl
    //   1132: goto -> 23
    //   1135: iand
    //   1136: goto -> 294
    //   1139: astore_0
    //   1140: new java/lang/invoke/MutableCallSite
    //   1143: dup
    //   1144: aload_0
    //   1145: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1148: areturn
    //   1149: ldc 65520
    //   1151: goto -> 1243
    //   1154: isub
    //   1155: goto -> 791
    //   1158: isub
    //   1159: goto -> 184
    //   1162: ldc_w 1189494939
    //   1165: goto -> 543
    //   1168: ishr
    //   1169: swap
    //   1170: bipush #6
    //   1172: goto -> 1428
    //   1175: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1178: goto -> 1224
    //   1181: dup2
    //   1182: goto -> 803
    //   1185: ldc_w 369483788
    //   1188: goto -> 818
    //   1191: swap
    //   1192: dup
    //   1193: invokevirtual length : ()I
    //   1196: swap
    //   1197: dup_x2
    //   1198: pop
    //   1199: goto -> 941
    //   1202: dup
    //   1203: goto -> 1405
    //   1206: iadd
    //   1207: goto -> 1011
    //   1210: iconst_1
    //   1211: goto -> 460
    //   1214: ldc_w 685005281
    //   1217: goto -> 980
    //   1220: ishl
    //   1221: goto -> 604
    //   1224: iload #11
    //   1226: ifeq -> 666
    //   1229: goto -> 704
    //   1232: sipush #239
    //   1235: ixor
    //   1236: goto -> 447
    //   1239: isub
    //   1240: goto -> 949
    //   1243: iand
    //   1244: goto -> 724
    //   1247: ldc_w 65534
    //   1250: goto -> 1098
    //   1253: aload_2
    //   1254: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1257: goto -> 1139
    //   1260: pop2
    //   1261: invokevirtual toString : ()Ljava/lang/String;
    //   1264: iconst_0
    //   1265: ldc np
    //   1267: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1270: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1273: astore #6
    //   1275: aload_3
    //   1276: iconst_3
    //   1277: aaload
    //   1278: checkcast java/lang/String
    //   1281: new java/lang/StringBuilder
    //   1284: dup
    //   1285: dup2_x1
    //   1286: pop2
    //   1287: invokespecial <init> : (Ljava/lang/String;)V
    //   1290: ldc_w -1163715736
    //   1293: goto -> 653
    //   1296: swap
    //   1297: dup
    //   1298: invokevirtual length : ()I
    //   1301: swap
    //   1302: dup_x2
    //   1303: pop
    //   1304: goto -> 1181
    //   1307: ldc_w 1077760041
    //   1310: goto -> 1086
    //   1313: ldc_w 65532
    //   1316: goto -> 1395
    //   1319: ldc_w -795794
    //   1322: goto -> 151
    //   1325: bipush #14
    //   1327: goto -> 284
    //   1330: sipush #211
    //   1333: goto -> 641
    //   1336: sipush #190
    //   1339: goto -> 308
    //   1342: sipush #227
    //   1345: goto -> 931
    //   1348: ldc_w 685005281
    //   1351: goto -> 1206
    //   1354: ior
    //   1355: goto -> 814
    //   1358: sipush #197
    //   1361: goto -> 346
    //   1364: ishr
    //   1365: swap
    //   1366: bipush #16
    //   1368: goto -> 1074
    //   1371: ldc_w -135643171
    //   1374: goto -> 676
    //   1377: bipush #51
    //   1379: goto -> 988
    //   1382: ixor
    //   1383: goto -> 1046
    //   1386: ldc 65520
    //   1388: goto -> 298
    //   1391: iconst_0
    //   1392: goto -> 1364
    //   1395: iand
    //   1396: goto -> 893
    //   1399: ldc_w 1152345703
    //   1402: goto -> 1090
    //   1405: ldc 65535
    //   1407: goto -> 318
    //   1410: nop
    //   1411: nop
    //   1412: nop
    //   1413: nop
    //   1414: nop
    //   1415: athrow
    //   1416: sipush #230
    //   1419: goto -> 921
    //   1422: ldc_w 2022380884
    //   1425: goto -> 608
    //   1428: ishl
    //   1429: goto -> 350
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\np.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */