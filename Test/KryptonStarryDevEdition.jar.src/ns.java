import dev.krypton.native.Loader;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_1937;
import net.minecraft.class_2680;
import net.minecraft.class_2791;

public class ns {
  public class_1937 vf;
  
  public class_2791 xqv;
  
  public static final MethodHandle[] svz = new MethodHandle[(-712470017 << -712470017 | 0x19) & 0x400B989B];
  
  public ns() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: invokespecial <init> : ()V
    //   10: aload_0
    //   11: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   16: checkcast net/minecraft/class_310
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   24: putfield vf : Lnet/minecraft/class_1937;
    //   27: return
  }
  
  public class_2680 ux(int paramInt1, int paramInt2, int paramInt3) {
    // Byte code:
    //   0: goto -> 74
    //   3: iload #8
    //   5: ldc 150651141
    //   7: isub
    //   8: ldc 723618207
    //   10: ixor
    //   11: ldc 849454163
    //   13: isub
    //   14: ldc 843190087
    //   16: isub
    //   17: ldc 590211086
    //   19: isub
    //   20: ldc 2029195082
    //   22: ixor
    //   23: lookupswitch default -> 211, -1685273308 -> 169, -1423790259 -> 211
    //   48: aload_0
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1937;
    //   54: iload #4
    //   56: iload #5
    //   58: <illegal opcode> JNT : ()Lnet/minecraft/class_2806;
    //   63: iconst_0
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;IILjava/lang/Object;Z)Lnet/minecraft/class_2791;
    //   69: astore #6
    //   71: goto -> 81
    //   74: ldc -287087952
    //   76: istore #8
    //   78: goto -> 185
    //   81: ldc 636111407
    //   83: ldc -802198996
    //   85: ldc 144700912
    //   87: iadd
    //   88: ishr
    //   89: ldc 1235988620
    //   91: ixor
    //   92: istore #8
    //   94: goto -> 3
    //   97: iload_1
    //   98: iconst_4
    //   99: ishr
    //   100: istore #4
    //   102: iload_3
    //   103: iconst_4
    //   104: ishr
    //   105: istore #5
    //   107: aload_0
    //   108: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2791;
    //   113: ifnull -> 48
    //   116: aload_0
    //   117: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2791;
    //   122: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   132: iload #4
    //   134: if_icmpne -> 48
    //   137: aload_0
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2791;
    //   143: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   153: iload #5
    //   155: if_icmpne -> 48
    //   158: aload_0
    //   159: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2791;
    //   164: astore #6
    //   166: goto -> 81
    //   169: aload #6
    //   171: ifnonnull -> 276
    //   174: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   184: areturn
    //   185: aload_0
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1937;
    //   191: iload_2
    //   192: <illegal opcode> JNT : (Ljava/lang/Object;I)Z
    //   197: ifeq -> 97
    //   200: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   210: areturn
    //   211: aload #6
    //   213: <illegal opcode> JNT : (Ljava/lang/Object;)[Lnet/minecraft/class_2826;
    //   218: checkcast [Lnet/minecraft/class_2826;
    //   221: aload #6
    //   223: iload_2
    //   224: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   229: aaload
    //   230: astore #7
    //   232: aload #7
    //   234: ifnonnull -> 248
    //   237: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   242: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   247: areturn
    //   248: aload_0
    //   249: aload #6
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;Lnet/minecraft/class_2791;)V
    //   256: aload #7
    //   258: iload_1
    //   259: bipush #15
    //   261: iand
    //   262: iload_2
    //   263: bipush #15
    //   265: iand
    //   266: iload_3
    //   267: bipush #15
    //   269: iand
    //   270: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_2680;
    //   275: areturn
    //   276: ldc 777621237
    //   278: ldc -821583974
    //   280: ishl
    //   281: ldc 1774023477
    //   283: ior
    //   284: ldc 2042460023
    //   286: iand
    //   287: istore #8
    //   289: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 257
    //   3: sipush #203
    //   6: goto -> 479
    //   9: iconst_4
    //   10: goto -> 1285
    //   13: ldc 123208193
    //   15: ixor
    //   16: goto -> 1342
    //   19: sipush #197
    //   22: goto -> 467
    //   25: iconst_0
    //   26: goto -> 613
    //   29: isub
    //   30: goto -> 515
    //   33: aload_3
    //   34: iconst_0
    //   35: aaload
    //   36: checkcast java/lang/Integer
    //   39: invokevirtual intValue : ()I
    //   42: istore #4
    //   44: aload_3
    //   45: iconst_1
    //   46: aaload
    //   47: checkcast java/lang/String
    //   50: new java/lang/StringBuilder
    //   53: dup
    //   54: dup2_x1
    //   55: pop2
    //   56: invokespecial <init> : (Ljava/lang/String;)V
    //   59: ldc -1753164663
    //   61: goto -> 451
    //   64: ishr
    //   65: swap
    //   66: iconst_4
    //   67: goto -> 1270
    //   70: ldc 303624194
    //   72: goto -> 1183
    //   75: dup
    //   76: ldc 61440
    //   78: goto -> 723
    //   81: iadd
    //   82: goto -> 410
    //   85: ior
    //   86: goto -> 879
    //   89: isub
    //   90: goto -> 19
    //   93: ldc 1737268108
    //   95: goto -> 926
    //   98: sipush #189
    //   101: iadd
    //   102: goto -> 1400
    //   105: ishl
    //   106: goto -> 894
    //   109: swap
    //   110: dup
    //   111: invokevirtual length : ()I
    //   114: swap
    //   115: dup_x2
    //   116: pop
    //   117: goto -> 688
    //   120: iadd
    //   121: goto -> 139
    //   124: ishl
    //   125: goto -> 85
    //   128: isub
    //   129: goto -> 1382
    //   132: aload_2
    //   133: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   136: goto -> 764
    //   139: ldc 529862561
    //   141: goto -> 552
    //   144: dup
    //   145: goto -> 207
    //   148: ldc 650055766
    //   150: goto -> 128
    //   153: dup
    //   154: ldc_w 32768
    //   157: goto -> 1150
    //   160: ldc_w 1548984926
    //   163: goto -> 1350
    //   166: pop
    //   167: goto -> 1107
    //   170: isub
    //   171: goto -> 1308
    //   174: ishr
    //   175: swap
    //   176: bipush #14
    //   178: goto -> 1338
    //   181: ldc_w 280516537
    //   184: goto -> 631
    //   187: ldc_w 759688188
    //   190: goto -> 1296
    //   193: isub
    //   194: goto -> 729
    //   197: iconst_1
    //   198: goto -> 1160
    //   201: ldc_w 65520
    //   204: goto -> 313
    //   207: ldc_w 65534
    //   210: goto -> 556
    //   213: dup
    //   214: ldc 61440
    //   216: goto -> 607
    //   219: ldc_w 1625079665
    //   222: goto -> 1275
    //   225: ishl
    //   226: goto -> 483
    //   229: pop2
    //   230: invokevirtual toString : ()Ljava/lang/String;
    //   233: iconst_0
    //   234: ldc ns
    //   236: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   239: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   242: astore #7
    //   244: iload #4
    //   246: goto -> 536
    //   249: iand
    //   250: goto -> 1120
    //   253: dup2
    //   254: goto -> 1199
    //   257: goto -> 1256
    //   260: swap
    //   261: iconst_0
    //   262: ishl
    //   263: ior
    //   264: goto -> 1388
    //   267: aload_0
    //   268: aload #7
    //   270: aload #5
    //   272: aload #6
    //   274: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   277: goto -> 390
    //   280: dup
    //   281: dup2_x2
    //   282: pop2
    //   283: dup2_x2
    //   284: dup2_x1
    //   285: pop2
    //   286: invokevirtual setCharAt : (IC)V
    //   289: goto -> 1292
    //   292: dup
    //   293: goto -> 902
    //   296: iand
    //   297: goto -> 109
    //   300: ldc_w 1548984926
    //   303: goto -> 1014
    //   306: iand
    //   307: goto -> 774
    //   310: goto -> 109
    //   313: iand
    //   314: goto -> 9
    //   317: dup
    //   318: goto -> 491
    //   321: i2c
    //   322: goto -> 1222
    //   325: ldc_w 1340302152
    //   328: goto -> 193
    //   331: ixor
    //   332: goto -> 743
    //   335: ixor
    //   336: goto -> 890
    //   339: iushr
    //   340: goto -> 1358
    //   343: iadd
    //   344: goto -> 495
    //   347: ishr
    //   348: swap
    //   349: iconst_1
    //   350: goto -> 1205
    //   353: ior
    //   354: goto -> 920
    //   357: pop
    //   358: goto -> 365
    //   361: ior
    //   362: goto -> 668
    //   365: ldc_w 1734111105
    //   368: goto -> 569
    //   371: iadd
    //   372: goto -> 717
    //   375: ixor
    //   376: goto -> 160
    //   379: sipush #179
    //   382: isub
    //   383: goto -> 75
    //   386: dup2
    //   387: goto -> 1246
    //   390: dup
    //   391: getstatic ns.svz : [Ljava/lang/invoke/MethodHandle;
    //   394: swap
    //   395: iload #10
    //   397: goto -> 1407
    //   400: ishr
    //   401: swap
    //   402: iconst_1
    //   403: goto -> 436
    //   406: ixor
    //   407: goto -> 942
    //   410: ldc_w 853203049
    //   413: goto -> 1187
    //   416: ishr
    //   417: swap
    //   418: iconst_3
    //   419: goto -> 542
    //   422: ishr
    //   423: swap
    //   424: bipush #13
    //   426: goto -> 124
    //   429: dup
    //   430: ifnonnull -> 390
    //   433: goto -> 1191
    //   436: ishl
    //   437: ior
    //   438: goto -> 808
    //   441: iadd
    //   442: goto -> 825
    //   445: bipush #16
    //   447: ishr
    //   448: goto -> 260
    //   451: ldc_w -1241981907
    //   454: goto -> 339
    //   457: isub
    //   458: goto -> 1167
    //   461: ldc_w 65534
    //   464: goto -> 747
    //   467: isub
    //   468: goto -> 144
    //   471: iadd
    //   472: goto -> 148
    //   475: dup
    //   476: goto -> 787
    //   479: iadd
    //   480: goto -> 1030
    //   483: ior
    //   484: goto -> 1210
    //   487: dup
    //   488: goto -> 560
    //   491: ior
    //   492: goto -> 1051
    //   495: ldc_w 1542937578
    //   498: goto -> 938
    //   501: if_icmpge -> 229
    //   504: goto -> 627
    //   507: iadd
    //   508: goto -> 708
    //   511: dup
    //   512: goto -> 1412
    //   515: ldc_w 853228324
    //   518: goto -> 1354
    //   521: ishr
    //   522: swap
    //   523: bipush #6
    //   525: goto -> 1047
    //   528: isub
    //   529: goto -> 187
    //   532: dup
    //   533: goto -> 461
    //   536: ldc_w 1612580712
    //   539: goto -> 576
    //   542: ishl
    //   543: goto -> 756
    //   546: ldc_w 1811010137
    //   549: goto -> 565
    //   552: iadd
    //   553: goto -> 546
    //   556: iand
    //   557: goto -> 197
    //   560: iconst_0
    //   561: iand
    //   562: goto -> 445
    //   565: ixor
    //   566: goto -> 997
    //   569: ldc_w -1621421568
    //   572: iand
    //   573: goto -> 13
    //   576: ixor
    //   577: goto -> 325
    //   580: swap
    //   581: dup
    //   582: invokevirtual length : ()I
    //   585: swap
    //   586: dup_x2
    //   587: pop
    //   588: goto -> 253
    //   591: ldc_w 853203049
    //   594: goto -> 457
    //   597: ishl
    //   598: goto -> 1238
    //   601: dup
    //   602: swap
    //   603: isub
    //   604: goto -> 783
    //   607: iand
    //   608: bipush #12
    //   610: goto -> 64
    //   613: ior
    //   614: goto -> 976
    //   617: ldc_w -1719046642
    //   620: goto -> 1364
    //   623: iand
    //   624: goto -> 1368
    //   627: pop
    //   628: goto -> 1100
    //   631: iadd
    //   632: goto -> 1018
    //   635: pop2
    //   636: invokevirtual toString : ()Ljava/lang/String;
    //   639: astore #5
    //   641: aload_3
    //   642: iconst_2
    //   643: aaload
    //   644: checkcast java/lang/String
    //   647: new java/lang/StringBuilder
    //   650: dup
    //   651: dup2_x1
    //   652: pop2
    //   653: invokespecial <init> : (Ljava/lang/String;)V
    //   656: ldc_w 497340881
    //   659: goto -> 601
    //   662: ldc_w 369210357
    //   665: goto -> 120
    //   668: bipush #71
    //   670: goto -> 898
    //   673: dup
    //   674: goto -> 1125
    //   677: ishr
    //   678: swap
    //   679: bipush #15
    //   681: goto -> 105
    //   684: aaload
    //   685: goto -> 429
    //   688: dup2
    //   689: goto -> 501
    //   692: ldc_w 716413808
    //   695: goto -> 617
    //   698: pop
    //   699: goto -> 1036
    //   702: bipush #12
    //   704: iadd
    //   705: goto -> 98
    //   708: swap
    //   709: aastore
    //   710: goto -> 132
    //   713: iadd
    //   714: goto -> 292
    //   717: sipush #149
    //   720: goto -> 1043
    //   723: iand
    //   724: bipush #12
    //   726: goto -> 1216
    //   729: ldc_w 36731881
    //   732: goto -> 760
    //   735: getstatic ns.svz : [Ljava/lang/invoke/MethodHandle;
    //   738: iload #10
    //   740: goto -> 70
    //   743: iadd
    //   744: goto -> 1135
    //   747: iand
    //   748: goto -> 1179
    //   751: ldc 650055766
    //   753: goto -> 29
    //   756: ior
    //   757: goto -> 475
    //   760: iadd
    //   761: goto -> 662
    //   764: astore_0
    //   765: new java/lang/invoke/MutableCallSite
    //   768: dup
    //   769: aload_0
    //   770: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   773: areturn
    //   774: bipush #10
    //   776: goto -> 521
    //   779: pop
    //   780: goto -> 692
    //   783: iconst_0
    //   784: goto -> 353
    //   787: ldc_w 65528
    //   790: goto -> 623
    //   793: iadd
    //   794: goto -> 673
    //   797: new java/lang/UnsupportedOperationException
    //   800: dup
    //   801: ldc_w 'Unsupported handle type!'
    //   804: invokespecial <init> : (Ljava/lang/String;)V
    //   807: athrow
    //   808: dup
    //   809: ldc_w 32768
    //   812: goto -> 970
    //   815: ixor
    //   816: goto -> 908
    //   819: bipush #64
    //   821: ixor
    //   822: goto -> 3
    //   825: lookupswitch default -> 797, 1369493604 -> 1325, 1593683814 -> 959, 1673026787 -> 267, 1713534517 -> 1325, 2001865932 -> 982
    //   876: goto -> 942
    //   879: bipush #67
    //   881: goto -> 1372
    //   884: ldc_w 1542937578
    //   887: goto -> 375
    //   890: iadd
    //   891: goto -> 876
    //   894: ior
    //   895: goto -> 321
    //   898: iadd
    //   899: goto -> 1114
    //   902: ldc_w 57344
    //   905: goto -> 249
    //   908: sipush #235
    //   911: goto -> 371
    //   914: ldc_w -548355898
    //   917: goto -> 317
    //   920: ldc_w 2094403435
    //   923: goto -> 1195
    //   926: ixor
    //   927: goto -> 181
    //   930: dup
    //   931: goto -> 1003
    //   934: iand
    //   935: goto -> 1304
    //   938: ixor
    //   939: goto -> 300
    //   942: swap
    //   943: dup
    //   944: invokevirtual length : ()I
    //   947: swap
    //   948: dup_x2
    //   949: pop
    //   950: goto -> 386
    //   953: ldc_w 43727
    //   956: goto -> 331
    //   959: aload_0
    //   960: aload #7
    //   962: aload #6
    //   964: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   967: goto -> 390
    //   970: iand
    //   971: bipush #15
    //   973: goto -> 347
    //   976: ldc_w 809503489
    //   979: goto -> 296
    //   982: aload_0
    //   983: aload #7
    //   985: aload #5
    //   987: aload #6
    //   989: ldc ns
    //   991: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   994: goto -> 390
    //   997: ldc_w 1450868584
    //   1000: goto -> 1131
    //   1003: dup2_x2
    //   1004: pop2
    //   1005: dup2_x2
    //   1006: dup2_x1
    //   1007: pop2
    //   1008: invokevirtual setCharAt : (IC)V
    //   1011: goto -> 357
    //   1014: isub
    //   1015: goto -> 1173
    //   1018: ldc_w 549687901
    //   1021: goto -> 441
    //   1024: ldc_w 810579947
    //   1027: goto -> 1300
    //   1030: sipush #223
    //   1033: goto -> 89
    //   1036: dup2
    //   1037: invokevirtual charAt : (I)C
    //   1040: goto -> 819
    //   1043: isub
    //   1044: goto -> 511
    //   1047: ishl
    //   1048: goto -> 1156
    //   1051: ldc_w -548355897
    //   1054: goto -> 335
    //   1057: pop2
    //   1058: invokevirtual toString : ()Ljava/lang/String;
    //   1061: ldc ns
    //   1063: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1066: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1069: astore #6
    //   1071: aload_3
    //   1072: iconst_3
    //   1073: aaload
    //   1074: checkcast java/lang/String
    //   1077: new java/lang/StringBuilder
    //   1080: dup
    //   1081: dup2_x1
    //   1082: pop2
    //   1083: invokespecial <init> : (Ljava/lang/String;)V
    //   1086: ldc_w -1167526979
    //   1089: goto -> 1376
    //   1092: ixor
    //   1093: goto -> 1024
    //   1096: dup
    //   1097: goto -> 201
    //   1100: dup2
    //   1101: invokevirtual charAt : (I)C
    //   1104: goto -> 487
    //   1107: dup2
    //   1108: invokevirtual charAt : (I)C
    //   1111: goto -> 1319
    //   1114: sipush #243
    //   1117: goto -> 713
    //   1120: bipush #13
    //   1122: goto -> 416
    //   1125: ldc_w 64512
    //   1128: goto -> 306
    //   1131: iadd
    //   1132: goto -> 93
    //   1135: goto -> 580
    //   1138: ldc_w 759688188
    //   1141: goto -> 507
    //   1144: ldc_w 2066587395
    //   1147: goto -> 528
    //   1150: iand
    //   1151: bipush #15
    //   1153: goto -> 400
    //   1156: ior
    //   1157: goto -> 532
    //   1160: ishr
    //   1161: swap
    //   1162: bipush #15
    //   1164: goto -> 597
    //   1167: ldc_w 1625079665
    //   1170: goto -> 1092
    //   1173: ldc_w 2066587395
    //   1176: goto -> 1242
    //   1179: iconst_1
    //   1180: goto -> 677
    //   1183: iadd
    //   1184: goto -> 591
    //   1187: isub
    //   1188: goto -> 219
    //   1191: pop
    //   1192: goto -> 33
    //   1195: iand
    //   1196: goto -> 580
    //   1199: if_icmpge -> 1057
    //   1202: goto -> 698
    //   1205: ishl
    //   1206: ior
    //   1207: goto -> 1346
    //   1210: sipush #198
    //   1213: goto -> 170
    //   1216: ishr
    //   1217: swap
    //   1218: iconst_4
    //   1219: goto -> 1395
    //   1222: dup
    //   1223: dup2_x2
    //   1224: pop2
    //   1225: dup2_x2
    //   1226: dup2_x1
    //   1227: pop2
    //   1228: invokevirtual setCharAt : (IC)V
    //   1231: goto -> 779
    //   1234: i2c
    //   1235: goto -> 280
    //   1238: ior
    //   1239: goto -> 1096
    //   1242: isub
    //   1243: goto -> 1138
    //   1246: if_icmpge -> 635
    //   1249: goto -> 166
    //   1252: iadd
    //   1253: goto -> 25
    //   1256: aload_3
    //   1257: iconst_4
    //   1258: aaload
    //   1259: checkcast java/lang/Integer
    //   1262: invokevirtual intValue : ()I
    //   1265: istore #10
    //   1267: goto -> 735
    //   1270: ishl
    //   1271: ior
    //   1272: goto -> 702
    //   1275: ixor
    //   1276: goto -> 1313
    //   1279: sipush #193
    //   1282: goto -> 815
    //   1285: ishr
    //   1286: swap
    //   1287: bipush #12
    //   1289: goto -> 225
    //   1292: pop
    //   1293: goto -> 914
    //   1296: iadd
    //   1297: goto -> 684
    //   1300: iadd
    //   1301: goto -> 751
    //   1304: iconst_2
    //   1305: goto -> 174
    //   1308: bipush #69
    //   1310: goto -> 793
    //   1313: ldc_w 810579947
    //   1316: goto -> 471
    //   1319: bipush #54
    //   1321: iadd
    //   1322: goto -> 1279
    //   1325: aload_0
    //   1326: aload #7
    //   1328: aload #5
    //   1330: aload #6
    //   1332: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1335: goto -> 390
    //   1338: ishl
    //   1339: goto -> 361
    //   1342: iadd
    //   1343: goto -> 310
    //   1346: i2c
    //   1347: goto -> 930
    //   1350: isub
    //   1351: goto -> 1144
    //   1354: iadd
    //   1355: goto -> 884
    //   1358: ldc_w 310278
    //   1361: goto -> 406
    //   1364: ishr
    //   1365: goto -> 953
    //   1368: iconst_3
    //   1369: goto -> 422
    //   1372: isub
    //   1373: goto -> 1234
    //   1376: ldc_w -1831472863
    //   1379: goto -> 1252
    //   1382: ldc_w 853228324
    //   1385: goto -> 343
    //   1388: sipush #140
    //   1391: iadd
    //   1392: goto -> 213
    //   1395: ishl
    //   1396: ior
    //   1397: goto -> 153
    //   1400: sipush #250
    //   1403: iadd
    //   1404: goto -> 379
    //   1407: ldc 303624194
    //   1409: goto -> 81
    //   1412: ldc_w 65532
    //   1415: goto -> 934
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 60
    //   3: iand
    //   4: ior
    //   5: goto -> 707
    //   8: dup2
    //   9: goto -> 482
    //   12: isub
    //   13: goto -> 1328
    //   16: ishl
    //   17: ior
    //   18: goto -> 339
    //   21: ishl
    //   22: ior
    //   23: goto -> 1222
    //   26: swap
    //   27: dup
    //   28: invokevirtual length : ()I
    //   31: swap
    //   32: dup_x2
    //   33: pop
    //   34: goto -> 8
    //   37: dup
    //   38: ldc_w 65472
    //   41: goto -> 884
    //   44: isub
    //   45: goto -> 329
    //   48: ldc_w 508753301
    //   51: goto -> 1155
    //   54: bipush #63
    //   56: ixor
    //   57: goto -> 790
    //   60: goto -> 1062
    //   63: iand
    //   64: goto -> 1175
    //   67: dup
    //   68: goto -> 447
    //   71: bipush #72
    //   73: ixor
    //   74: goto -> 111
    //   77: bipush #36
    //   79: iadd
    //   80: goto -> 37
    //   83: ldc_w -1291955004
    //   86: goto -> 1275
    //   89: ldc_w 991218828
    //   92: goto -> 625
    //   95: ldc_w 272163302
    //   98: goto -> 468
    //   101: ldc_w 369562325
    //   104: goto -> 372
    //   107: i2c
    //   108: goto -> 589
    //   111: dup
    //   112: ldc_w 65528
    //   115: goto -> 239
    //   118: ldc_w -1125553174
    //   121: swap
    //   122: ishl
    //   123: goto -> 912
    //   126: aload_3
    //   127: iconst_0
    //   128: aaload
    //   129: checkcast java/lang/Integer
    //   132: invokevirtual intValue : ()I
    //   135: istore #4
    //   137: aload_3
    //   138: iconst_1
    //   139: aaload
    //   140: checkcast java/lang/String
    //   143: new java/lang/StringBuilder
    //   146: dup
    //   147: dup2_x1
    //   148: pop2
    //   149: invokespecial <init> : (Ljava/lang/String;)V
    //   152: ldc_w -2021357647
    //   155: goto -> 118
    //   158: swap
    //   159: dup
    //   160: invokevirtual length : ()I
    //   163: swap
    //   164: dup_x2
    //   165: pop
    //   166: goto -> 797
    //   169: isub
    //   170: goto -> 202
    //   173: ixor
    //   174: goto -> 212
    //   177: swap
    //   178: iconst_2
    //   179: ishl
    //   180: ior
    //   181: goto -> 1339
    //   184: iadd
    //   185: goto -> 1289
    //   188: getstatic ns.svz : [Ljava/lang/invoke/MethodHandle;
    //   191: iload #10
    //   193: goto -> 1350
    //   196: if_icmpge -> 1027
    //   199: goto -> 389
    //   202: ldc_w 549304092
    //   205: goto -> 608
    //   208: dup
    //   209: goto -> 1295
    //   212: aaload
    //   213: goto -> 983
    //   216: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   219: goto -> 381
    //   222: dup
    //   223: ldc_w 32768
    //   226: goto -> 1092
    //   229: astore_0
    //   230: new java/lang/invoke/MutableCallSite
    //   233: dup
    //   234: aload_0
    //   235: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   238: areturn
    //   239: iand
    //   240: iconst_3
    //   241: goto -> 965
    //   244: sipush #128
    //   247: ixor
    //   248: goto -> 1020
    //   251: ldc_w 1427203431
    //   254: goto -> 12
    //   257: ldc_w 952418628
    //   260: goto -> 1138
    //   263: dup
    //   264: dup_x1
    //   265: goto -> 3
    //   268: pop
    //   269: goto -> 962
    //   272: ldc_w -798330397
    //   275: goto -> 1200
    //   278: pop
    //   279: goto -> 868
    //   282: iadd
    //   283: goto -> 878
    //   286: sipush #136
    //   289: ixor
    //   290: goto -> 801
    //   293: ixor
    //   294: goto -> 701
    //   297: dup
    //   298: goto -> 908
    //   301: sipush #189
    //   304: iadd
    //   305: goto -> 808
    //   308: ishl
    //   309: ior
    //   310: goto -> 54
    //   313: iand
    //   314: iconst_5
    //   315: goto -> 647
    //   318: dup
    //   319: goto -> 972
    //   322: aload_2
    //   323: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   326: goto -> 229
    //   329: ldc_w 991218828
    //   332: goto -> 997
    //   335: ixor
    //   336: goto -> 95
    //   339: bipush #42
    //   341: isub
    //   342: goto -> 411
    //   345: ishr
    //   346: swap
    //   347: bipush #12
    //   349: goto -> 930
    //   352: nop
    //   353: nop
    //   354: nop
    //   355: nop
    //   356: nop
    //   357: athrow
    //   358: iadd
    //   359: goto -> 1124
    //   362: ldc_w 1093805264
    //   365: goto -> 636
    //   368: iconst_0
    //   369: goto -> 1310
    //   372: isub
    //   373: goto -> 762
    //   376: iand
    //   377: iconst_4
    //   378: goto -> 345
    //   381: iload #11
    //   383: ifeq -> 1190
    //   386: goto -> 955
    //   389: pop
    //   390: goto -> 1127
    //   393: swap
    //   394: aastore
    //   395: goto -> 322
    //   398: dup
    //   399: ldc_w 65504
    //   402: goto -> 313
    //   405: ldc_w 943418199
    //   408: goto -> 1233
    //   411: dup
    //   412: ldc_w 65532
    //   415: goto -> 1005
    //   418: ldc_w 272163302
    //   421: goto -> 1264
    //   424: i2c
    //   425: goto -> 318
    //   428: goto -> 1175
    //   431: ldc_w 508753301
    //   434: goto -> 173
    //   437: ldc_w 715701898
    //   440: goto -> 864
    //   443: isub
    //   444: goto -> 1010
    //   447: ldc_w 49152
    //   450: iand
    //   451: goto -> 488
    //   454: ldc_w 1871868833
    //   457: goto -> 169
    //   460: i2c
    //   461: goto -> 208
    //   464: ixor
    //   465: goto -> 454
    //   468: ixor
    //   469: goto -> 619
    //   472: isub
    //   473: goto -> 722
    //   476: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   479: goto -> 381
    //   482: if_icmpge -> 518
    //   485: goto -> 1346
    //   488: bipush #14
    //   490: ishr
    //   491: goto -> 177
    //   494: ishl
    //   495: ior
    //   496: goto -> 1085
    //   499: swap
    //   500: bipush #9
    //   502: ishl
    //   503: ior
    //   504: goto -> 601
    //   507: iand
    //   508: iconst_2
    //   509: goto -> 1215
    //   512: bipush #106
    //   514: ixor
    //   515: goto -> 1237
    //   518: pop2
    //   519: invokevirtual toString : ()Ljava/lang/String;
    //   522: astore #5
    //   524: aload_3
    //   525: iconst_2
    //   526: aaload
    //   527: checkcast java/lang/String
    //   530: new java/lang/StringBuilder
    //   533: dup
    //   534: dup2_x1
    //   535: pop2
    //   536: invokespecial <init> : (Ljava/lang/String;)V
    //   539: ldc_w 199765732
    //   542: goto -> 951
    //   545: pop2
    //   546: invokevirtual toString : ()Ljava/lang/String;
    //   549: iconst_0
    //   550: ldc ns
    //   552: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   555: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   558: astore #6
    //   560: aload_3
    //   561: iconst_3
    //   562: aaload
    //   563: checkcast java/lang/String
    //   566: new java/lang/StringBuilder
    //   569: dup
    //   570: dup2_x1
    //   571: pop2
    //   572: invokespecial <init> : (Ljava/lang/String;)V
    //   575: ldc_w 23942206
    //   578: goto -> 297
    //   581: pop
    //   582: goto -> 83
    //   585: isub
    //   586: goto -> 257
    //   589: dup
    //   590: dup2_x2
    //   591: pop2
    //   592: dup2_x2
    //   593: dup2_x1
    //   594: pop2
    //   595: invokevirtual setCharAt : (IC)V
    //   598: goto -> 581
    //   601: dup
    //   602: ldc_w 65528
    //   605: goto -> 935
    //   608: iadd
    //   609: goto -> 251
    //   612: ldc_w -1272893437
    //   615: iand
    //   616: goto -> 1186
    //   619: ldc_w 1977977977
    //   622: goto -> 44
    //   625: ixor
    //   626: goto -> 431
    //   629: ishr
    //   630: swap
    //   631: bipush #12
    //   633: goto -> 21
    //   636: isub
    //   637: goto -> 437
    //   640: ishr
    //   641: swap
    //   642: bipush #14
    //   644: goto -> 690
    //   647: ishr
    //   648: swap
    //   649: bipush #11
    //   651: goto -> 660
    //   654: ldc_w 1871868833
    //   657: goto -> 856
    //   660: ishl
    //   661: ior
    //   662: goto -> 77
    //   665: sipush #137
    //   668: isub
    //   669: goto -> 1159
    //   672: ishr
    //   673: swap
    //   674: iconst_3
    //   675: goto -> 1334
    //   678: ldc_w 549304092
    //   681: goto -> 282
    //   684: iand
    //   685: bipush #6
    //   687: goto -> 990
    //   690: ishl
    //   691: ior
    //   692: goto -> 301
    //   695: ldc_w 2016399155
    //   698: goto -> 718
    //   701: ldc_w 904353163
    //   704: goto -> 184
    //   707: iconst_0
    //   708: ior
    //   709: goto -> 612
    //   712: ldc_w 1763233621
    //   715: goto -> 585
    //   718: isub
    //   719: goto -> 712
    //   722: ldc_w 715701898
    //   725: goto -> 464
    //   728: isub
    //   729: goto -> 89
    //   732: dup
    //   733: ldc_w 57344
    //   736: goto -> 1318
    //   739: iand
    //   740: goto -> 26
    //   743: ishr
    //   744: swap
    //   745: bipush #10
    //   747: goto -> 16
    //   750: ldc_w 673883488
    //   753: goto -> 739
    //   756: ishr
    //   757: swap
    //   758: iconst_1
    //   759: goto -> 940
    //   762: ldc_w 1127201106
    //   765: goto -> 874
    //   768: if_icmpge -> 545
    //   771: goto -> 779
    //   774: ishl
    //   775: ior
    //   776: goto -> 244
    //   779: pop
    //   780: goto -> 916
    //   783: dup2
    //   784: invokevirtual charAt : (I)C
    //   787: goto -> 67
    //   790: dup
    //   791: ldc_w 65532
    //   794: goto -> 507
    //   797: dup2
    //   798: goto -> 768
    //   801: dup
    //   802: ldc_w 65520
    //   805: goto -> 376
    //   808: sipush #139
    //   811: ixor
    //   812: goto -> 107
    //   815: lookupswitch default -> 1204, 1084874951 -> 1249, 1548266672 -> 1079, 2028304615 -> 216, 2092331185 -> 476
    //   856: isub
    //   857: goto -> 678
    //   860: iadd
    //   861: goto -> 1261
    //   864: ixor
    //   865: goto -> 654
    //   868: ldc_w 1708344646
    //   871: goto -> 903
    //   874: isub
    //   875: goto -> 695
    //   878: ldc_w 1427203431
    //   881: goto -> 443
    //   884: iand
    //   885: bipush #6
    //   887: goto -> 743
    //   890: bipush #7
    //   892: ishr
    //   893: goto -> 499
    //   896: sipush #195
    //   899: iadd
    //   900: goto -> 1282
    //   903: dup
    //   904: iadd
    //   905: goto -> 1103
    //   908: ior
    //   909: goto -> 958
    //   912: iconst_0
    //   913: goto -> 1171
    //   916: dup2
    //   917: invokevirtual charAt : (I)C
    //   920: goto -> 512
    //   923: ishr
    //   924: swap
    //   925: bipush #13
    //   927: goto -> 494
    //   930: ishl
    //   931: ior
    //   932: goto -> 732
    //   935: iand
    //   936: iconst_3
    //   937: goto -> 923
    //   940: ishl
    //   941: ior
    //   942: goto -> 398
    //   945: ldc_w 186306501
    //   948: goto -> 263
    //   951: dup
    //   952: goto -> 1114
    //   955: goto -> 322
    //   958: iconst_0
    //   959: goto -> 1314
    //   962: goto -> 126
    //   965: ishr
    //   966: swap
    //   967: bipush #13
    //   969: goto -> 308
    //   972: dup2_x2
    //   973: pop2
    //   974: dup2_x2
    //   975: dup2_x1
    //   976: pop2
    //   977: invokevirtual setCharAt : (IC)V
    //   980: goto -> 278
    //   983: dup
    //   984: ifnonnull -> 381
    //   987: goto -> 268
    //   990: ishr
    //   991: swap
    //   992: bipush #10
    //   994: goto -> 774
    //   997: ixor
    //   998: goto -> 48
    //   1001: pop
    //   1002: goto -> 945
    //   1005: iand
    //   1006: iconst_2
    //   1007: goto -> 640
    //   1010: ldc_w 467134353
    //   1013: goto -> 335
    //   1016: dup2
    //   1017: goto -> 196
    //   1020: sipush #190
    //   1023: iadd
    //   1024: goto -> 896
    //   1027: pop2
    //   1028: invokevirtual toString : ()Ljava/lang/String;
    //   1031: ldc ns
    //   1033: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1036: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1039: invokevirtual returnType : ()Ljava/lang/Class;
    //   1042: astore #7
    //   1044: aload_0
    //   1045: aload #6
    //   1047: aload #5
    //   1049: aload #7
    //   1051: iload #4
    //   1053: goto -> 1118
    //   1056: ldc_w 842557461
    //   1059: goto -> 1306
    //   1062: iconst_0
    //   1063: istore #11
    //   1065: aload_3
    //   1066: iconst_4
    //   1067: aaload
    //   1068: checkcast java/lang/Integer
    //   1071: invokevirtual intValue : ()I
    //   1074: istore #10
    //   1076: goto -> 188
    //   1079: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1082: goto -> 381
    //   1085: dup
    //   1086: ldc_w 65472
    //   1089: goto -> 684
    //   1092: iand
    //   1093: bipush #15
    //   1095: goto -> 756
    //   1098: iand
    //   1099: iconst_4
    //   1100: goto -> 629
    //   1103: ldc_w -878278003
    //   1106: ixor
    //   1107: goto -> 358
    //   1110: ixor
    //   1111: goto -> 1056
    //   1114: ixor
    //   1115: goto -> 368
    //   1118: ldc_w 665224907
    //   1121: goto -> 293
    //   1124: goto -> 26
    //   1127: dup2
    //   1128: invokevirtual charAt : (I)C
    //   1131: goto -> 1134
    //   1134: dup
    //   1135: goto -> 1268
    //   1138: iadd
    //   1139: goto -> 405
    //   1142: ldc_w 1073741865
    //   1145: iand
    //   1146: goto -> 860
    //   1149: ldc_w 412256576
    //   1152: goto -> 63
    //   1155: ixor
    //   1156: goto -> 393
    //   1159: dup
    //   1160: ldc_w 65520
    //   1163: goto -> 1098
    //   1166: iconst_0
    //   1167: ior
    //   1168: goto -> 1142
    //   1171: ior
    //   1172: goto -> 750
    //   1175: swap
    //   1176: dup
    //   1177: invokevirtual length : ()I
    //   1180: swap
    //   1181: dup_x2
    //   1182: pop
    //   1183: goto -> 1016
    //   1186: iadd
    //   1187: goto -> 428
    //   1190: dup
    //   1191: getstatic ns.svz : [Ljava/lang/invoke/MethodHandle;
    //   1194: swap
    //   1195: iload #10
    //   1197: goto -> 362
    //   1200: iand
    //   1201: goto -> 158
    //   1204: new java/lang/UnsupportedOperationException
    //   1207: dup
    //   1208: ldc_w 'Unsupported handle type!'
    //   1211: invokespecial <init> : (Ljava/lang/String;)V
    //   1214: athrow
    //   1215: ishr
    //   1216: swap
    //   1217: bipush #14
    //   1219: goto -> 1228
    //   1222: bipush #81
    //   1224: iadd
    //   1225: goto -> 460
    //   1228: ishl
    //   1229: ior
    //   1230: goto -> 286
    //   1233: isub
    //   1234: goto -> 815
    //   1237: bipush #62
    //   1239: iadd
    //   1240: goto -> 222
    //   1243: ldc_w 1977977977
    //   1246: goto -> 728
    //   1249: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1252: goto -> 381
    //   1255: bipush #82
    //   1257: isub
    //   1258: goto -> 424
    //   1261: goto -> 158
    //   1264: ixor
    //   1265: goto -> 1243
    //   1268: ldc_w 65408
    //   1271: iand
    //   1272: goto -> 890
    //   1275: ldc_w 143207189
    //   1278: ior
    //   1279: goto -> 1166
    //   1282: sipush #176
    //   1285: ixor
    //   1286: goto -> 665
    //   1289: ldc_w 1423021621
    //   1292: goto -> 1110
    //   1295: dup2_x2
    //   1296: pop2
    //   1297: dup2_x2
    //   1298: dup2_x1
    //   1299: pop2
    //   1300: invokevirtual setCharAt : (IC)V
    //   1303: goto -> 1001
    //   1306: iadd
    //   1307: goto -> 101
    //   1310: ior
    //   1311: goto -> 272
    //   1314: ior
    //   1315: goto -> 1149
    //   1318: iand
    //   1319: bipush #13
    //   1321: goto -> 672
    //   1324: ixor
    //   1325: goto -> 418
    //   1328: ldc_w 467134353
    //   1331: goto -> 1324
    //   1334: ishl
    //   1335: ior
    //   1336: goto -> 1255
    //   1339: sipush #143
    //   1342: ixor
    //   1343: goto -> 71
    //   1346: pop
    //   1347: goto -> 783
    //   1350: ldc_w 1093805264
    //   1353: goto -> 472
  }
  
  public static native void guard();
  
  static {
    Loader.init(ns.class);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ns.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */