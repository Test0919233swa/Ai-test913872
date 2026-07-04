import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_1937;
import net.minecraft.class_2680;
import net.minecraft.class_2791;

public class gw {
  public class_1937 vf;
  
  public class_2791 xqv;
  
  public static final MethodHandle[] dyu = new MethodHandle[1323714353 << (0x4EE64731 & 0x4EE64731) ^ 0x8E620019];
  
  public gw() {
    // Byte code:
    //   0: goto -> 25
    //   3: aload_0
    //   4: invokespecial <init> : ()V
    //   7: aload_0
    //   8: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   13: checkcast net/minecraft/class_310
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   21: putfield vf : Lnet/minecraft/class_1937;
    //   24: return
    //   25: goto -> 3
  }
  
  public class_2680 uks(int paramInt1, int paramInt2, int paramInt3) {
    // Byte code:
    //   0: goto -> 281
    //   3: iload #8
    //   5: ldc 2012456494
    //   7: isub
    //   8: ldc 216510930
    //   10: ixor
    //   11: ldc 573990615
    //   13: iadd
    //   14: ldc 365604996
    //   16: ixor
    //   17: ldc 1101156969
    //   19: iadd
    //   20: ldc 790913876
    //   22: isub
    //   23: lookupswitch default -> 130, -44351695 -> 146, 1482213193 -> 130
    //   48: ldc -1970734608
    //   50: ldc -327611597
    //   52: iushr
    //   53: ldc 1207598864
    //   55: ixor
    //   56: istore #8
    //   58: goto -> 3
    //   61: aload_0
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1937;
    //   67: iload #4
    //   69: iload #5
    //   71: <illegal opcode> JNT : ()Lnet/minecraft/class_2806;
    //   76: iconst_0
    //   77: <illegal opcode> JNT : (Ljava/lang/Object;IILjava/lang/Object;Z)Lnet/minecraft/class_2791;
    //   82: astore #6
    //   84: goto -> 87
    //   87: ldc -784748371
    //   89: dup
    //   90: ishr
    //   91: ldc 16864816
    //   93: ior
    //   94: ldc -1724819909
    //   96: iand
    //   97: istore #8
    //   99: goto -> 3
    //   102: aload_0
    //   103: aload #6
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;Lnet/minecraft/class_2791;)V
    //   110: aload #7
    //   112: iload_1
    //   113: bipush #15
    //   115: iand
    //   116: iload_2
    //   117: bipush #15
    //   119: iand
    //   120: iload_3
    //   121: bipush #15
    //   123: iand
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_2680;
    //   129: areturn
    //   130: aload #6
    //   132: ifnonnull -> 48
    //   135: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   145: areturn
    //   146: aload #6
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;)[Lnet/minecraft/class_2826;
    //   153: checkcast [Lnet/minecraft/class_2826;
    //   156: aload #6
    //   158: iload_2
    //   159: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   164: aaload
    //   165: astore #7
    //   167: aload #7
    //   169: ifnonnull -> 102
    //   172: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   177: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   182: areturn
    //   183: iload_1
    //   184: iconst_4
    //   185: ishr
    //   186: istore #4
    //   188: iload_3
    //   189: iconst_4
    //   190: ishr
    //   191: istore #5
    //   193: aload_0
    //   194: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2791;
    //   199: ifnull -> 61
    //   202: aload_0
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2791;
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   213: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   218: iload #4
    //   220: if_icmpne -> 61
    //   223: aload_0
    //   224: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2791;
    //   229: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   239: iload #5
    //   241: if_icmpne -> 61
    //   244: aload_0
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2791;
    //   250: astore #6
    //   252: goto -> 87
    //   255: aload_0
    //   256: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1937;
    //   261: iload_2
    //   262: <illegal opcode> JNT : (Ljava/lang/Object;I)Z
    //   267: ifeq -> 183
    //   270: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   275: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   280: areturn
    //   281: ldc 18095560
    //   283: istore #8
    //   285: goto -> 255
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 911
    //   3: sipush #147
    //   6: isub
    //   7: goto -> 501
    //   10: iand
    //   11: goto -> 795
    //   14: aload_3
    //   15: iconst_0
    //   16: aaload
    //   17: checkcast java/lang/Integer
    //   20: invokevirtual intValue : ()I
    //   23: istore #4
    //   25: aload_3
    //   26: iconst_1
    //   27: aaload
    //   28: checkcast java/lang/String
    //   31: new java/lang/StringBuilder
    //   34: dup
    //   35: dup2_x1
    //   36: pop2
    //   37: invokespecial <init> : (Ljava/lang/String;)V
    //   40: ldc 727994201
    //   42: goto -> 1408
    //   45: ior
    //   46: goto -> 178
    //   49: ldc 242036203
    //   51: goto -> 1072
    //   54: ldc 2067177833
    //   56: goto -> 1237
    //   59: iadd
    //   60: goto -> 1420
    //   63: ior
    //   64: goto -> 1349
    //   67: ixor
    //   68: goto -> 762
    //   71: dup
    //   72: goto -> 487
    //   75: ldc 1748022525
    //   77: goto -> 425
    //   80: ishl
    //   81: goto -> 903
    //   84: pop2
    //   85: invokevirtual toString : ()Ljava/lang/String;
    //   88: astore #5
    //   90: aload_3
    //   91: iconst_2
    //   92: aaload
    //   93: checkcast java/lang/String
    //   96: new java/lang/StringBuilder
    //   99: dup
    //   100: dup2_x1
    //   101: pop2
    //   102: invokespecial <init> : (Ljava/lang/String;)V
    //   105: ldc -1195800850
    //   107: goto -> 742
    //   110: bipush #106
    //   112: goto -> 988
    //   115: ishr
    //   116: swap
    //   117: bipush #13
    //   119: goto -> 357
    //   122: pop2
    //   123: invokevirtual toString : ()Ljava/lang/String;
    //   126: ldc gw
    //   128: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   131: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   134: astore #6
    //   136: aload_3
    //   137: iconst_3
    //   138: aaload
    //   139: checkcast java/lang/String
    //   142: new java/lang/StringBuilder
    //   145: dup
    //   146: dup2_x1
    //   147: pop2
    //   148: invokespecial <init> : (Ljava/lang/String;)V
    //   151: ldc 211263129
    //   153: goto -> 54
    //   156: iadd
    //   157: goto -> 409
    //   160: ldc_w 1991508675
    //   163: goto -> 604
    //   166: ldc_w 1883792250
    //   169: goto -> 758
    //   172: ishr
    //   173: swap
    //   174: iconst_1
    //   175: goto -> 278
    //   178: i2c
    //   179: goto -> 771
    //   182: new java/lang/UnsupportedOperationException
    //   185: dup
    //   186: ldc_w 'Unsupported handle type!'
    //   189: invokespecial <init> : (Ljava/lang/String;)V
    //   192: athrow
    //   193: isub
    //   194: goto -> 1332
    //   197: ishl
    //   198: goto -> 817
    //   201: bipush #15
    //   203: goto -> 172
    //   206: ixor
    //   207: goto -> 470
    //   210: ldc_w -431972632
    //   213: goto -> 1107
    //   216: iand
    //   217: goto -> 340
    //   220: iadd
    //   221: goto -> 734
    //   224: ldc_w 819587579
    //   227: goto -> 806
    //   230: ldc_w 503799696
    //   233: goto -> 1371
    //   236: iconst_4
    //   237: goto -> 1092
    //   240: if_icmpge -> 84
    //   243: goto -> 907
    //   246: swap
    //   247: dup
    //   248: invokevirtual length : ()I
    //   251: swap
    //   252: dup_x2
    //   253: pop
    //   254: goto -> 596
    //   257: dup
    //   258: goto -> 1203
    //   261: ldc_w 65528
    //   264: goto -> 1355
    //   267: ldc_w 1991508675
    //   270: goto -> 1195
    //   273: bipush #64
    //   275: goto -> 878
    //   278: ishl
    //   279: goto -> 948
    //   282: ldc_w -95794808
    //   285: goto -> 1175
    //   288: dup2
    //   289: invokevirtual charAt : (I)C
    //   292: goto -> 3
    //   295: sipush #166
    //   298: goto -> 1302
    //   301: ldc_w 57344
    //   304: goto -> 327
    //   307: ldc_w 1935082768
    //   310: goto -> 401
    //   313: ldc_w 407935206
    //   316: goto -> 726
    //   319: dup
    //   320: goto -> 261
    //   323: isub
    //   324: goto -> 573
    //   327: iand
    //   328: goto -> 933
    //   331: bipush #12
    //   333: goto -> 834
    //   336: ishl
    //   337: goto -> 462
    //   340: iconst_3
    //   341: goto -> 115
    //   344: bipush #12
    //   346: goto -> 783
    //   349: iadd
    //   350: goto -> 267
    //   353: iconst_4
    //   354: goto -> 497
    //   357: ishl
    //   358: goto -> 1284
    //   361: iand
    //   362: goto -> 236
    //   365: isub
    //   366: goto -> 257
    //   369: iadd
    //   370: goto -> 689
    //   373: pop
    //   374: goto -> 14
    //   377: bipush #94
    //   379: goto -> 600
    //   382: ldc_w 65528
    //   385: goto -> 216
    //   388: iand
    //   389: goto -> 588
    //   392: swap
    //   393: aastore
    //   394: goto -> 1076
    //   397: ior
    //   398: goto -> 1257
    //   401: ixor
    //   402: goto -> 456
    //   405: iand
    //   406: goto -> 842
    //   409: ldc_w 2141506912
    //   412: goto -> 1199
    //   415: pop
    //   416: goto -> 525
    //   419: ldc_w 1465172401
    //   422: goto -> 622
    //   425: iand
    //   426: goto -> 246
    //   429: ishl
    //   430: goto -> 626
    //   433: ldc_w 1438422033
    //   436: goto -> 1384
    //   439: dup2
    //   440: invokevirtual charAt : (I)C
    //   443: goto -> 1306
    //   446: isub
    //   447: goto -> 450
    //   450: ldc_w 1801008672
    //   453: goto -> 984
    //   456: ldc_w 1465172401
    //   459: goto -> 652
    //   462: ior
    //   463: goto -> 1394
    //   466: ishl
    //   467: goto -> 886
    //   470: bipush #20
    //   472: goto -> 365
    //   475: dup
    //   476: goto -> 1288
    //   479: iconst_3
    //   480: goto -> 1377
    //   483: iadd
    //   484: goto -> 273
    //   487: ldc_w 32768
    //   490: goto -> 738
    //   493: iconst_0
    //   494: goto -> 1103
    //   497: ixor
    //   498: goto -> 539
    //   501: dup
    //   502: goto -> 854
    //   505: ishr
    //   506: swap
    //   507: bipush #10
    //   509: goto -> 80
    //   512: dup2
    //   513: goto -> 240
    //   516: pop
    //   517: goto -> 288
    //   520: bipush #21
    //   522: goto -> 193
    //   525: ldc_w -1276593005
    //   528: goto -> 210
    //   531: ixor
    //   532: goto -> 882
    //   535: ior
    //   536: goto -> 956
    //   539: dup
    //   540: goto -> 301
    //   543: if_icmpge -> 122
    //   546: goto -> 516
    //   549: pop2
    //   550: invokevirtual toString : ()Ljava/lang/String;
    //   553: iconst_0
    //   554: ldc gw
    //   556: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   559: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   562: astore #7
    //   564: iload #4
    //   566: goto -> 938
    //   569: iand
    //   570: goto -> 766
    //   573: bipush #113
    //   575: goto -> 1126
    //   578: sipush #248
    //   581: goto -> 679
    //   584: ixor
    //   585: goto -> 693
    //   588: iadd
    //   589: goto -> 1426
    //   592: ixor
    //   593: goto -> 972
    //   596: dup2
    //   597: goto -> 1316
    //   600: isub
    //   601: goto -> 1328
    //   604: iadd
    //   605: goto -> 1213
    //   608: astore_0
    //   609: new java/lang/invoke/MutableCallSite
    //   612: dup
    //   613: aload_0
    //   614: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   617: areturn
    //   618: iconst_1
    //   619: goto -> 397
    //   622: isub
    //   623: goto -> 978
    //   626: iconst_1
    //   627: goto -> 535
    //   630: ldc_w 44473386
    //   633: goto -> 850
    //   636: imul
    //   637: goto -> 1412
    //   640: ldc_w 11790525
    //   643: goto -> 531
    //   646: ldc_w 1065803943
    //   649: goto -> 1209
    //   652: isub
    //   653: goto -> 166
    //   656: ldc_w 567386803
    //   659: goto -> 156
    //   662: aload_0
    //   663: aload #7
    //   665: aload #5
    //   667: aload #6
    //   669: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   672: goto -> 1267
    //   675: iand
    //   676: goto -> 344
    //   679: ixor
    //   680: goto -> 1322
    //   683: ldc_w 61440
    //   686: goto -> 675
    //   689: dup
    //   690: goto -> 382
    //   693: swap
    //   694: dup
    //   695: invokevirtual length : ()I
    //   698: swap
    //   699: dup_x2
    //   700: pop
    //   701: goto -> 1298
    //   704: bipush #6
    //   706: goto -> 505
    //   709: goto -> 246
    //   712: getstatic gw.dyu : [Ljava/lang/invoke/MethodHandle;
    //   715: iload #10
    //   717: goto -> 646
    //   720: sipush #160
    //   723: goto -> 67
    //   726: iadd
    //   727: goto -> 656
    //   730: ior
    //   731: goto -> 1263
    //   734: aaload
    //   735: goto -> 1342
    //   738: iand
    //   739: goto -> 1087
    //   742: dup
    //   743: goto -> 846
    //   746: sipush #240
    //   749: goto -> 206
    //   752: ldc_w 1065803943
    //   755: goto -> 1416
    //   758: iadd
    //   759: goto -> 789
    //   762: dup
    //   763: goto -> 1247
    //   766: bipush #11
    //   768: goto -> 1014
    //   771: dup
    //   772: dup2_x2
    //   773: pop2
    //   774: dup2_x2
    //   775: dup2_x1
    //   776: pop2
    //   777: invokevirtual setCharAt : (IC)V
    //   780: goto -> 1338
    //   783: ishr
    //   784: swap
    //   785: iconst_4
    //   786: goto -> 197
    //   789: ldc_w 407935206
    //   792: goto -> 992
    //   795: swap
    //   796: dup
    //   797: invokevirtual length : ()I
    //   800: swap
    //   801: dup_x2
    //   802: pop
    //   803: goto -> 512
    //   806: ixor
    //   807: goto -> 630
    //   810: isub
    //   811: goto -> 746
    //   814: goto -> 693
    //   817: ior
    //   818: goto -> 578
    //   821: aload_0
    //   822: aload #7
    //   824: aload #5
    //   826: aload #6
    //   828: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   831: goto -> 1267
    //   834: isub
    //   835: goto -> 720
    //   838: ior
    //   839: goto -> 1231
    //   842: iadd
    //   843: goto -> 709
    //   846: iadd
    //   847: goto -> 1185
    //   850: ixor
    //   851: goto -> 1152
    //   854: ldc_w 65520
    //   857: goto -> 361
    //   860: dup
    //   861: dup2_x2
    //   862: pop2
    //   863: dup2_x2
    //   864: dup2_x1
    //   865: pop2
    //   866: invokevirtual setCharAt : (IC)V
    //   869: goto -> 415
    //   872: ishr
    //   873: swap
    //   874: iconst_3
    //   875: goto -> 466
    //   878: iadd
    //   879: goto -> 331
    //   882: iadd
    //   883: goto -> 814
    //   886: ior
    //   887: goto -> 1130
    //   890: iand
    //   891: goto -> 704
    //   894: ldc 242036203
    //   896: goto -> 349
    //   899: ixor
    //   900: goto -> 419
    //   903: ior
    //   904: goto -> 1140
    //   907: pop
    //   908: goto -> 1277
    //   911: goto -> 1000
    //   914: iadd
    //   915: goto -> 392
    //   918: aload_0
    //   919: aload #7
    //   921: aload #6
    //   923: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   926: goto -> 1267
    //   929: isub
    //   930: goto -> 962
    //   933: bipush #13
    //   935: goto -> 872
    //   938: ldc_w 1514937500
    //   941: goto -> 446
    //   944: iadd
    //   945: goto -> 1388
    //   948: ior
    //   949: goto -> 377
    //   952: iushr
    //   953: goto -> 618
    //   956: ldc_w -1043456659
    //   959: goto -> 405
    //   962: ldc_w 487277379
    //   965: goto -> 592
    //   968: iand
    //   969: goto -> 201
    //   972: ldc_w 1542336217
    //   975: goto -> 1191
    //   978: ldc_w 1883792250
    //   981: goto -> 1294
    //   984: isub
    //   985: goto -> 224
    //   988: iadd
    //   989: goto -> 295
    //   992: iadd
    //   993: goto -> 1225
    //   996: iadd
    //   997: goto -> 433
    //   1000: aload_3
    //   1001: iconst_4
    //   1002: aaload
    //   1003: checkcast java/lang/Integer
    //   1006: invokevirtual intValue : ()I
    //   1009: istore #10
    //   1011: goto -> 712
    //   1014: ishr
    //   1015: swap
    //   1016: iconst_5
    //   1017: goto -> 336
    //   1020: lookupswitch default -> 182, 304204969 -> 1111, 868283900 -> 662, 911297696 -> 662, 1186784131 -> 821, 1820207003 -> 918
    //   1072: iadd
    //   1073: goto -> 160
    //   1076: aload_2
    //   1077: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1080: goto -> 608
    //   1083: pop
    //   1084: goto -> 439
    //   1087: bipush #15
    //   1089: goto -> 1134
    //   1092: ishr
    //   1093: swap
    //   1094: bipush #12
    //   1096: goto -> 1181
    //   1099: ishl
    //   1100: goto -> 730
    //   1103: ior
    //   1104: goto -> 75
    //   1107: iushr
    //   1108: goto -> 640
    //   1111: aload_0
    //   1112: aload #7
    //   1114: aload #5
    //   1116: aload #6
    //   1118: ldc gw
    //   1120: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1123: goto -> 1267
    //   1126: ixor
    //   1127: goto -> 71
    //   1130: i2c
    //   1131: goto -> 860
    //   1134: ishr
    //   1135: swap
    //   1136: iconst_1
    //   1137: goto -> 1253
    //   1140: sipush #128
    //   1143: goto -> 369
    //   1146: ldc_w 1935082768
    //   1149: goto -> 899
    //   1152: ldc_w 821531767
    //   1155: goto -> 996
    //   1158: sipush #185
    //   1161: iadd
    //   1162: goto -> 110
    //   1165: pop
    //   1166: goto -> 230
    //   1169: ldc_w 1904383135
    //   1172: goto -> 59
    //   1175: ldc_w 1544056122
    //   1178: goto -> 429
    //   1181: ishl
    //   1182: goto -> 838
    //   1185: ldc_w 1903365596
    //   1188: goto -> 584
    //   1191: ixor
    //   1192: goto -> 1020
    //   1195: iadd
    //   1196: goto -> 1219
    //   1199: iadd
    //   1200: goto -> 49
    //   1203: ldc_w 65472
    //   1206: goto -> 890
    //   1209: iadd
    //   1210: goto -> 307
    //   1213: ldc_w 1946431675
    //   1216: goto -> 914
    //   1219: ldc_w 1946431675
    //   1222: goto -> 220
    //   1225: ldc_w 567386803
    //   1228: goto -> 944
    //   1231: sipush #229
    //   1234: goto -> 810
    //   1237: iadd
    //   1238: goto -> 493
    //   1241: sipush #135
    //   1244: goto -> 483
    //   1247: ldc_w 63488
    //   1250: goto -> 569
    //   1253: ishl
    //   1254: goto -> 45
    //   1257: ldc_w 554503489
    //   1260: goto -> 388
    //   1263: i2c
    //   1264: goto -> 1359
    //   1267: dup
    //   1268: getstatic gw.dyu : [Ljava/lang/invoke/MethodHandle;
    //   1271: swap
    //   1272: iload #10
    //   1274: goto -> 752
    //   1277: dup2
    //   1278: invokevirtual charAt : (I)C
    //   1281: goto -> 1158
    //   1284: ior
    //   1285: goto -> 353
    //   1288: ldc_w 32768
    //   1291: goto -> 968
    //   1294: iadd
    //   1295: goto -> 313
    //   1298: dup2
    //   1299: goto -> 543
    //   1302: ixor
    //   1303: goto -> 1241
    //   1306: bipush #42
    //   1308: iadd
    //   1309: goto -> 475
    //   1312: iadd
    //   1313: goto -> 894
    //   1316: if_icmpge -> 549
    //   1319: goto -> 1083
    //   1322: sipush #184
    //   1325: goto -> 1400
    //   1328: dup
    //   1329: goto -> 683
    //   1332: sipush #162
    //   1335: goto -> 323
    //   1338: pop
    //   1339: goto -> 282
    //   1342: dup
    //   1343: ifnonnull -> 1267
    //   1346: goto -> 373
    //   1349: ldc_w 4956168
    //   1352: goto -> 10
    //   1355: iand
    //   1356: goto -> 479
    //   1359: dup
    //   1360: dup2_x2
    //   1361: pop2
    //   1362: dup2_x2
    //   1363: dup2_x1
    //   1364: pop2
    //   1365: invokevirtual setCharAt : (IC)V
    //   1368: goto -> 1165
    //   1371: ldc_w -845337459
    //   1374: goto -> 952
    //   1377: ishr
    //   1378: swap
    //   1379: bipush #13
    //   1381: goto -> 1099
    //   1384: iadd
    //   1385: goto -> 1169
    //   1388: ldc_w 2141506912
    //   1391: goto -> 1312
    //   1394: sipush #128
    //   1397: goto -> 1404
    //   1400: iadd
    //   1401: goto -> 520
    //   1404: ixor
    //   1405: goto -> 319
    //   1408: dup
    //   1409: goto -> 636
    //   1412: iconst_0
    //   1413: goto -> 63
    //   1416: iadd
    //   1417: goto -> 1146
    //   1420: ldc_w 1204689709
    //   1423: goto -> 929
    //   1426: goto -> 795
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1265
    //   3: ishl
    //   4: ior
    //   5: goto -> 638
    //   8: dup2
    //   9: invokevirtual charAt : (I)C
    //   12: goto -> 840
    //   15: iadd
    //   16: goto -> 672
    //   19: iand
    //   20: bipush #12
    //   22: goto -> 1161
    //   25: ldc_w 723275991
    //   28: goto -> 962
    //   31: dup
    //   32: ldc_w 65532
    //   35: goto -> 1293
    //   38: isub
    //   39: goto -> 764
    //   42: dup
    //   43: dup2_x2
    //   44: pop2
    //   45: dup2_x2
    //   46: dup2_x1
    //   47: pop2
    //   48: invokevirtual setCharAt : (IC)V
    //   51: goto -> 999
    //   54: ixor
    //   55: goto -> 879
    //   58: ishr
    //   59: swap
    //   60: bipush #12
    //   62: goto -> 919
    //   65: iadd
    //   66: goto -> 289
    //   69: dup
    //   70: getstatic gw.dyu : [Ljava/lang/invoke/MethodHandle;
    //   73: swap
    //   74: iload #10
    //   76: goto -> 309
    //   79: ldc_w 606911768
    //   82: goto -> 38
    //   85: ishl
    //   86: ior
    //   87: goto -> 481
    //   90: iconst_0
    //   91: ixor
    //   92: goto -> 662
    //   95: swap
    //   96: dup
    //   97: invokevirtual length : ()I
    //   100: swap
    //   101: dup_x2
    //   102: pop
    //   103: goto -> 871
    //   106: swap
    //   107: dup
    //   108: invokevirtual length : ()I
    //   111: swap
    //   112: dup_x2
    //   113: pop
    //   114: goto -> 355
    //   117: ishl
    //   118: ior
    //   119: goto -> 1309
    //   122: ixor
    //   123: goto -> 1014
    //   126: ishl
    //   127: ior
    //   128: goto -> 757
    //   131: ishl
    //   132: ior
    //   133: goto -> 983
    //   136: ishr
    //   137: swap
    //   138: bipush #12
    //   140: goto -> 892
    //   143: ldc_w 439932758
    //   146: goto -> 15
    //   149: pop
    //   150: goto -> 924
    //   153: ldc_w 1817119061
    //   156: goto -> 428
    //   159: astore_0
    //   160: new java/lang/invoke/MutableCallSite
    //   163: dup
    //   164: aload_0
    //   165: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   168: areturn
    //   169: iand
    //   170: iconst_3
    //   171: goto -> 857
    //   174: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   177: goto -> 321
    //   180: ishr
    //   181: swap
    //   182: bipush #14
    //   184: goto -> 752
    //   187: ldc_w 409189663
    //   190: goto -> 504
    //   193: dup
    //   194: ldc_w 65504
    //   197: goto -> 575
    //   200: dup2
    //   201: invokevirtual charAt : (I)C
    //   204: goto -> 1042
    //   207: ixor
    //   208: goto -> 793
    //   211: pop
    //   212: goto -> 833
    //   215: ldc_w 689586131
    //   218: goto -> 1241
    //   221: ldc_w 1817119061
    //   224: goto -> 702
    //   227: ixor
    //   228: goto -> 1155
    //   231: dup
    //   232: ifnonnull -> 321
    //   235: goto -> 706
    //   238: ldc_w 768226649
    //   241: goto -> 1326
    //   244: goto -> 1178
    //   247: dup
    //   248: ldc_w 61440
    //   251: goto -> 1330
    //   254: getstatic gw.dyu : [Ljava/lang/invoke/MethodHandle;
    //   257: iload #10
    //   259: goto -> 1276
    //   262: ishr
    //   263: swap
    //   264: bipush #14
    //   266: goto -> 1049
    //   269: ishl
    //   270: ior
    //   271: goto -> 738
    //   274: iconst_0
    //   275: isub
    //   276: goto -> 424
    //   279: ldc_w 315590508
    //   282: goto -> 915
    //   285: iadd
    //   286: goto -> 1088
    //   289: goto -> 793
    //   292: dup
    //   293: ldc_w 65528
    //   296: goto -> 1210
    //   299: ixor
    //   300: goto -> 95
    //   303: sipush #151
    //   306: goto -> 597
    //   309: ldc_w 2060359491
    //   312: goto -> 54
    //   315: ldc_w 1217577916
    //   318: goto -> 1026
    //   321: iload #11
    //   323: ifeq -> 69
    //   326: goto -> 400
    //   329: goto -> 106
    //   332: dup
    //   333: dup2_x2
    //   334: pop2
    //   335: dup2_x2
    //   336: dup2_x1
    //   337: pop2
    //   338: invokevirtual setCharAt : (IC)V
    //   341: goto -> 149
    //   344: isub
    //   345: goto -> 215
    //   348: sipush #129
    //   351: iadd
    //   352: goto -> 1286
    //   355: dup2
    //   356: goto -> 656
    //   359: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   362: goto -> 321
    //   365: iand
    //   366: iconst_4
    //   367: goto -> 58
    //   370: bipush #70
    //   372: isub
    //   373: goto -> 90
    //   376: sipush #229
    //   379: ixor
    //   380: goto -> 897
    //   383: dup
    //   384: ldc_w 65520
    //   387: goto -> 733
    //   390: ixor
    //   391: goto -> 432
    //   394: ldc_w 1349862158
    //   397: goto -> 990
    //   400: goto -> 1234
    //   403: pop
    //   404: goto -> 787
    //   407: dup
    //   408: dup2_x2
    //   409: pop2
    //   410: dup2_x2
    //   411: dup2_x1
    //   412: pop2
    //   413: invokevirtual setCharAt : (IC)V
    //   416: goto -> 403
    //   419: ishl
    //   420: ior
    //   421: goto -> 508
    //   424: i2c
    //   425: goto -> 407
    //   428: iadd
    //   429: goto -> 1020
    //   432: lookupswitch default -> 822, 378442209 -> 359, 1049160710 -> 591, 1898205068 -> 174, 2027922956 -> 851
    //   476: dup
    //   477: ixor
    //   478: goto -> 667
    //   481: sipush #129
    //   484: isub
    //   485: goto -> 1215
    //   488: ixor
    //   489: goto -> 1282
    //   492: ishr
    //   493: swap
    //   494: bipush #6
    //   496: goto -> 3
    //   499: swap
    //   500: aastore
    //   501: goto -> 1234
    //   504: isub
    //   505: goto -> 1070
    //   508: dup
    //   509: ldc_w 65532
    //   512: goto -> 566
    //   515: isub
    //   516: goto -> 153
    //   519: pop2
    //   520: invokevirtual toString : ()Ljava/lang/String;
    //   523: iconst_0
    //   524: ldc gw
    //   526: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   529: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   532: astore #6
    //   534: aload_3
    //   535: iconst_3
    //   536: aaload
    //   537: checkcast java/lang/String
    //   540: new java/lang/StringBuilder
    //   543: dup
    //   544: dup2_x1
    //   545: pop2
    //   546: invokespecial <init> : (Ljava/lang/String;)V
    //   549: ldc_w -1755772872
    //   552: goto -> 1272
    //   555: pop
    //   556: goto -> 8
    //   559: ldc_w 825742081
    //   562: iand
    //   563: goto -> 1003
    //   566: iand
    //   567: iconst_2
    //   568: goto -> 262
    //   571: iadd
    //   572: goto -> 1064
    //   575: iand
    //   576: iconst_5
    //   577: goto -> 972
    //   580: isub
    //   581: goto -> 940
    //   584: ishr
    //   585: swap
    //   586: bipush #13
    //   588: goto -> 1304
    //   591: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   594: goto -> 321
    //   597: ixor
    //   598: goto -> 106
    //   601: ldc_w 59585951
    //   604: goto -> 122
    //   607: pop2
    //   608: invokevirtual toString : ()Ljava/lang/String;
    //   611: astore #5
    //   613: aload_3
    //   614: iconst_2
    //   615: aaload
    //   616: checkcast java/lang/String
    //   619: new java/lang/StringBuilder
    //   622: dup
    //   623: dup2_x1
    //   624: pop2
    //   625: invokespecial <init> : (Ljava/lang/String;)V
    //   628: ldc_w 541889147
    //   631: goto -> 394
    //   634: ixor
    //   635: goto -> 499
    //   638: bipush #76
    //   640: iadd
    //   641: goto -> 727
    //   644: ldc_w 321135681
    //   647: goto -> 952
    //   650: ldc_w 328030173
    //   653: goto -> 571
    //   656: if_icmpge -> 1110
    //   659: goto -> 555
    //   662: iconst_2
    //   663: iadd
    //   664: goto -> 1251
    //   667: iconst_1
    //   668: ixor
    //   669: goto -> 1268
    //   672: ldc_w 438673952
    //   675: goto -> 1167
    //   678: ishr
    //   679: swap
    //   680: iconst_4
    //   681: goto -> 117
    //   684: ldc_w 689586131
    //   687: goto -> 227
    //   690: ldc_w 2114513945
    //   693: goto -> 1316
    //   696: ldc_w 998989836
    //   699: goto -> 515
    //   702: iadd
    //   703: goto -> 315
    //   706: pop
    //   707: goto -> 244
    //   710: isub
    //   711: goto -> 221
    //   714: ishr
    //   715: swap
    //   716: bipush #16
    //   718: goto -> 126
    //   721: ldc_w 309126526
    //   724: goto -> 580
    //   727: bipush #55
    //   729: iadd
    //   730: goto -> 885
    //   733: iand
    //   734: iconst_4
    //   735: goto -> 136
    //   738: sipush #171
    //   741: isub
    //   742: goto -> 274
    //   745: dup
    //   746: ldc_w 63488
    //   749: goto -> 1320
    //   752: ishl
    //   753: ior
    //   754: goto -> 383
    //   757: dup
    //   758: ldc_w 63488
    //   761: goto -> 909
    //   764: ldc_w 998989836
    //   767: goto -> 710
    //   770: iconst_0
    //   771: istore #11
    //   773: aload_3
    //   774: iconst_4
    //   775: aaload
    //   776: checkcast java/lang/Integer
    //   779: invokevirtual intValue : ()I
    //   782: istore #10
    //   784: goto -> 254
    //   787: ldc_w 277456705
    //   790: goto -> 1095
    //   793: swap
    //   794: dup
    //   795: invokevirtual length : ()I
    //   798: swap
    //   799: dup_x2
    //   800: pop
    //   801: goto -> 979
    //   804: ishr
    //   805: swap
    //   806: iconst_5
    //   807: goto -> 131
    //   810: iconst_1
    //   811: ior
    //   812: goto -> 815
    //   815: ldc_w 637534241
    //   818: iand
    //   819: goto -> 65
    //   822: new java/lang/UnsupportedOperationException
    //   825: dup
    //   826: ldc_w 'Unsupported handle type!'
    //   829: invokespecial <init> : (Ljava/lang/String;)V
    //   832: athrow
    //   833: dup2
    //   834: invokevirtual charAt : (I)C
    //   837: goto -> 864
    //   840: sipush #251
    //   843: iadd
    //   844: goto -> 1104
    //   847: isub
    //   848: goto -> 79
    //   851: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   854: goto -> 321
    //   857: ishr
    //   858: swap
    //   859: bipush #13
    //   861: goto -> 269
    //   864: sipush #170
    //   867: iadd
    //   868: goto -> 292
    //   871: dup2
    //   872: goto -> 1342
    //   875: i2c
    //   876: goto -> 42
    //   879: ldc_w 328030173
    //   882: goto -> 1091
    //   885: dup
    //   886: ldc_w 65535
    //   889: goto -> 1054
    //   892: ishl
    //   893: ior
    //   894: goto -> 370
    //   897: i2c
    //   898: goto -> 332
    //   901: iushr
    //   902: goto -> 303
    //   905: pop
    //   906: goto -> 200
    //   909: iand
    //   910: bipush #11
    //   912: goto -> 1036
    //   915: ixor
    //   916: goto -> 1143
    //   919: ishl
    //   920: ior
    //   921: goto -> 193
    //   924: ldc_w 1649439227
    //   927: goto -> 559
    //   930: ldc_w 517354005
    //   933: goto -> 476
    //   936: isub
    //   937: goto -> 696
    //   940: ldc_w 606911768
    //   943: goto -> 936
    //   946: ishr
    //   947: swap
    //   948: iconst_5
    //   949: goto -> 994
    //   952: iadd
    //   953: goto -> 25
    //   956: iand
    //   957: bipush #6
    //   959: goto -> 1227
    //   962: ixor
    //   963: goto -> 143
    //   966: ldc_w 400886474
    //   969: goto -> 634
    //   972: ishr
    //   973: swap
    //   974: bipush #11
    //   976: goto -> 1222
    //   979: dup2
    //   980: goto -> 1245
    //   983: dup
    //   984: ldc_w 63488
    //   987: goto -> 1336
    //   990: ior
    //   991: goto -> 1149
    //   994: ishl
    //   995: ior
    //   996: goto -> 376
    //   999: pop
    //   1000: goto -> 930
    //   1003: ldc_w 537940224
    //   1006: ixor
    //   1007: goto -> 285
    //   1010: isub
    //   1011: goto -> 1030
    //   1014: ldc_w -1256236957
    //   1017: goto -> 299
    //   1020: ldc_w 1217577916
    //   1023: goto -> 344
    //   1026: isub
    //   1027: goto -> 684
    //   1030: ldc_w 309126526
    //   1033: goto -> 847
    //   1036: ishr
    //   1037: swap
    //   1038: iconst_5
    //   1039: goto -> 85
    //   1042: sipush #191
    //   1045: isub
    //   1046: goto -> 348
    //   1049: ishl
    //   1050: ior
    //   1051: goto -> 1171
    //   1054: iand
    //   1055: iconst_0
    //   1056: goto -> 714
    //   1059: ishl
    //   1060: ior
    //   1061: goto -> 247
    //   1064: ldc_w 2114513945
    //   1067: goto -> 1010
    //   1070: ldc_w 1295927096
    //   1073: goto -> 1348
    //   1076: iand
    //   1077: bipush #10
    //   1079: goto -> 492
    //   1082: ldc_w 1223884442
    //   1085: goto -> 390
    //   1088: goto -> 95
    //   1091: iadd
    //   1092: goto -> 690
    //   1095: dup
    //   1096: imul
    //   1097: goto -> 810
    //   1100: ixor
    //   1101: goto -> 650
    //   1104: bipush #93
    //   1106: ixor
    //   1107: goto -> 1258
    //   1110: pop2
    //   1111: invokevirtual toString : ()Ljava/lang/String;
    //   1114: ldc gw
    //   1116: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1119: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1122: invokevirtual returnType : ()Ljava/lang/Class;
    //   1125: astore #7
    //   1127: aload_0
    //   1128: aload #6
    //   1130: aload #5
    //   1132: aload #7
    //   1134: iload #4
    //   1136: goto -> 644
    //   1139: ixor
    //   1140: goto -> 187
    //   1143: ldc_w 1666998097
    //   1146: goto -> 1139
    //   1149: ldc_w 1887294335
    //   1152: goto -> 207
    //   1155: ldc_w 400886474
    //   1158: goto -> 488
    //   1161: ishr
    //   1162: swap
    //   1163: iconst_4
    //   1164: goto -> 419
    //   1167: ixor
    //   1168: goto -> 279
    //   1171: sipush #226
    //   1174: ixor
    //   1175: goto -> 745
    //   1178: aload_3
    //   1179: iconst_0
    //   1180: aaload
    //   1181: checkcast java/lang/Integer
    //   1184: invokevirtual intValue : ()I
    //   1187: istore #4
    //   1189: aload_3
    //   1190: iconst_1
    //   1191: aaload
    //   1192: checkcast java/lang/String
    //   1195: new java/lang/StringBuilder
    //   1198: dup
    //   1199: dup2_x1
    //   1200: pop2
    //   1201: invokespecial <init> : (Ljava/lang/String;)V
    //   1204: ldc_w -1231917572
    //   1207: goto -> 601
    //   1210: iand
    //   1211: iconst_3
    //   1212: goto -> 584
    //   1215: dup
    //   1216: ldc_w 65520
    //   1219: goto -> 365
    //   1222: ishl
    //   1223: ior
    //   1224: goto -> 875
    //   1227: ishr
    //   1228: swap
    //   1229: bipush #10
    //   1231: goto -> 1059
    //   1234: aload_2
    //   1235: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1238: goto -> 159
    //   1241: ixor
    //   1242: goto -> 966
    //   1245: if_icmpge -> 519
    //   1248: goto -> 211
    //   1251: dup
    //   1252: ldc_w 65528
    //   1255: goto -> 169
    //   1258: dup
    //   1259: ldc_w 64512
    //   1262: goto -> 1076
    //   1265: goto -> 770
    //   1268: iadd
    //   1269: goto -> 329
    //   1272: dup
    //   1273: goto -> 901
    //   1276: ldc_w 2060359491
    //   1279: goto -> 1100
    //   1282: aaload
    //   1283: goto -> 231
    //   1286: dup
    //   1287: ldc_w 65472
    //   1290: goto -> 956
    //   1293: iand
    //   1294: iconst_2
    //   1295: goto -> 180
    //   1298: nop
    //   1299: nop
    //   1300: nop
    //   1301: nop
    //   1302: nop
    //   1303: athrow
    //   1304: ishl
    //   1305: ior
    //   1306: goto -> 31
    //   1309: dup
    //   1310: ldc_w 61440
    //   1313: goto -> 19
    //   1316: isub
    //   1317: goto -> 721
    //   1320: iand
    //   1321: bipush #11
    //   1323: goto -> 804
    //   1326: isub
    //   1327: goto -> 1082
    //   1330: iand
    //   1331: bipush #12
    //   1333: goto -> 678
    //   1336: iand
    //   1337: bipush #11
    //   1339: goto -> 946
    //   1342: if_icmpge -> 607
    //   1345: goto -> 905
    //   1348: isub
    //   1349: goto -> 238
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\gw.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */