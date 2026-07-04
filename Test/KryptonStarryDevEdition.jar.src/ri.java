import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_3414;

public enum ri {
  ivus, yh, wkz, al;
  
  public String vc;
  
  public pw eoq;
  
  public class_1792 ate;
  
  public class_3414 sif;
  
  public static final MethodHandle[] fok;
  
  ri(String paramString1, pw parampw, class_1792 paramclass_1792, class_3414 paramclass_3414) {
    this.vc = paramString1;
    this.eoq = parampw;
    this.ate = paramclass_1792;
    this.sif = paramclass_3414;
  }
  
  public String jsr() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: areturn
  }
  
  public pw cmc() {
    // Byte code:
    //   0: goto -> 56
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   25: aload_0
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   36: aload_0
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   47: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   52: checkcast pw
    //   55: areturn
    //   56: goto -> 3
  }
  
  public class_1799 lnd() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   17: checkcast net/minecraft/class_1799
    //   20: areturn
  }
  
  public class_3414 gj() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_3414;
    //   9: areturn
    //   10: goto -> 3
  }
  
  static {
    // Byte code:
    //   0: ldc -1890019155
    //   2: ldc 54174956
    //   4: iand
    //   5: ldc 51937515
    //   7: ixor
    //   8: anewarray java/lang/invoke/MethodHandle
    //   11: putstatic ri.fok : [Ljava/lang/invoke/MethodHandle;
    //   14: goto -> 251
    //   17: swap
    //   18: ldc -1505487094
    //   20: ldc 1191311885
    //   22: iand
    //   23: iconst_4
    //   24: ior
    //   25: ldc -1742135065
    //   27: iand
    //   28: dup2
    //   29: if_icmpge -> 187
    //   32: pop
    //   33: dup2
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   39: sipush #179
    //   42: isub
    //   43: bipush #107
    //   45: ixor
    //   46: dup
    //   47: ldc 61440
    //   49: iand
    //   50: bipush #12
    //   52: ishr
    //   53: swap
    //   54: iconst_4
    //   55: ishl
    //   56: ior
    //   57: dup
    //   58: ldc 57344
    //   60: iand
    //   61: bipush #13
    //   63: ishr
    //   64: swap
    //   65: iconst_3
    //   66: ishl
    //   67: ior
    //   68: sipush #198
    //   71: ixor
    //   72: i2c
    //   73: dup
    //   74: dup2_x2
    //   75: pop2
    //   76: dup2_x2
    //   77: dup2_x1
    //   78: pop2
    //   79: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   84: pop
    //   85: ldc 1682076782
    //   87: dup
    //   88: iand
    //   89: ldc 1682076783
    //   91: ixor
    //   92: iadd
    //   93: swap
    //   94: goto -> 17
    //   97: swap
    //   98: ldc 1133318323
    //   100: ldc -2091226074
    //   102: ixor
    //   103: ldc -1059619694
    //   105: ixor
    //   106: dup2
    //   107: if_icmpge -> 453
    //   110: pop
    //   111: dup2
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   117: dup
    //   118: ldc 65528
    //   120: iand
    //   121: iconst_3
    //   122: ishr
    //   123: swap
    //   124: bipush #13
    //   126: ishl
    //   127: ior
    //   128: dup
    //   129: ldc 65024
    //   131: iand
    //   132: bipush #9
    //   134: ishr
    //   135: swap
    //   136: bipush #7
    //   138: ishl
    //   139: ior
    //   140: sipush #145
    //   143: isub
    //   144: dup
    //   145: ldc 65520
    //   147: iand
    //   148: iconst_4
    //   149: ishr
    //   150: swap
    //   151: bipush #12
    //   153: ishl
    //   154: ior
    //   155: sipush #195
    //   158: ixor
    //   159: i2c
    //   160: dup
    //   161: dup2_x2
    //   162: pop2
    //   163: dup2_x2
    //   164: dup2_x1
    //   165: pop2
    //   166: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   171: pop
    //   172: ldc 1603925244
    //   174: ldc -1770932324
    //   176: ishl
    //   177: iconst_1
    //   178: ior
    //   179: ldc 837100745
    //   181: iand
    //   182: iadd
    //   183: swap
    //   184: goto -> 97
    //   187: pop2
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   193: iconst_0
    //   194: ldc -1762681717
    //   196: ldc 289715000
    //   198: dup_x1
    //   199: isub
    //   200: ixor
    //   201: ldc -1796318613
    //   203: ixor
    //   204: ldc '⦀㋀ダ㌀'
    //   206: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   211: checkcast java/lang/StringBuilder
    //   214: goto -> 702
    //   217: pop2
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   223: iconst_1
    //   224: ldc_w 478043521
    //   227: ldc_w 988247539
    //   230: iand
    //   231: iconst_0
    //   232: ior
    //   233: ldc_w -1030184378
    //   236: iand
    //   237: ldc_w '׫ދ۫۫ڋ߫߫'
    //   240: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   245: checkcast java/lang/StringBuilder
    //   248: goto -> 367
    //   251: goto -> 959
    //   254: pop2
    //   255: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   260: iconst_3
    //   261: ldc_w 589225474
    //   264: ldc_w -702202456
    //   267: ishl
    //   268: iconst_0
    //   269: ior
    //   270: ldc_w 539054229
    //   273: iand
    //   274: ldc_w '켱헱헱햱헱'
    //   277: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   282: checkcast java/lang/StringBuilder
    //   285: goto -> 288
    //   288: swap
    //   289: ldc_w 16865394
    //   292: ldc_w 186835402
    //   295: ixor
    //   296: ldc_w 170113469
    //   299: ixor
    //   300: dup2
    //   301: if_icmpge -> 532
    //   304: pop
    //   305: dup2
    //   306: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   311: bipush #50
    //   313: isub
    //   314: dup
    //   315: ldc_w 65472
    //   318: iand
    //   319: bipush #6
    //   321: ishr
    //   322: swap
    //   323: bipush #10
    //   325: ishl
    //   326: ior
    //   327: bipush #9
    //   329: ixor
    //   330: sipush #140
    //   333: iadd
    //   334: sipush #135
    //   337: iadd
    //   338: i2c
    //   339: dup
    //   340: dup2_x2
    //   341: pop2
    //   342: dup2_x2
    //   343: dup2_x1
    //   344: pop2
    //   345: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   350: pop
    //   351: ldc_w -2086773762
    //   354: ldc_w 1700222514
    //   357: imul
    //   358: ldc_w 1629965213
    //   361: ixor
    //   362: iadd
    //   363: swap
    //   364: goto -> 288
    //   367: swap
    //   368: ldc_w 2099232518
    //   371: dup
    //   372: isub
    //   373: bipush #7
    //   375: ior
    //   376: ldc_w -1372813545
    //   379: iand
    //   380: dup2
    //   381: if_icmpge -> 794
    //   384: pop
    //   385: dup2
    //   386: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   391: bipush #79
    //   393: ixor
    //   394: sipush #140
    //   397: isub
    //   398: bipush #24
    //   400: iadd
    //   401: dup
    //   402: ldc 65520
    //   404: iand
    //   405: iconst_4
    //   406: ishr
    //   407: swap
    //   408: bipush #12
    //   410: ishl
    //   411: ior
    //   412: dup
    //   413: iconst_0
    //   414: iand
    //   415: bipush #16
    //   417: ishr
    //   418: swap
    //   419: iconst_0
    //   420: ishl
    //   421: ior
    //   422: i2c
    //   423: dup
    //   424: dup2_x2
    //   425: pop2
    //   426: dup2_x2
    //   427: dup2_x1
    //   428: pop2
    //   429: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   434: pop
    //   435: ldc_w 2073482320
    //   438: ldc_w -1602997980
    //   441: iushr
    //   442: iconst_1
    //   443: ior
    //   444: ldc_w -402517973
    //   447: iand
    //   448: iadd
    //   449: swap
    //   450: goto -> 367
    //   453: pop2
    //   454: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   459: sipush #245
    //   462: sipush #200
    //   465: bipush #80
    //   467: sipush #255
    //   470: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   475: checkcast pw
    //   478: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   483: <illegal opcode> JNT : ()Lnet/minecraft/class_6880$class_6883;
    //   488: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   493: checkcast net/minecraft/class_3414
    //   496: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   501: checkcast ri
    //   504: putstatic ri.wkz : Lri;
    //   507: ldc_w -1063499176
    //   510: dup
    //   511: imul
    //   512: iconst_0
    //   513: ior
    //   514: ldc_w 83951748
    //   517: iand
    //   518: ldc_w 'úÉÉÄÉ'
    //   521: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   526: checkcast java/lang/StringBuilder
    //   529: goto -> 1063
    //   532: pop2
    //   533: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   538: sipush #240
    //   541: bipush #90
    //   543: bipush #90
    //   545: sipush #255
    //   548: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   553: checkcast pw
    //   556: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   561: <illegal opcode> JNT : ()Lnet/minecraft/class_3414;
    //   566: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   571: checkcast ri
    //   574: putstatic ri.al : Lri;
    //   577: <illegal opcode> JNT : ()[Lri;
    //   582: checkcast [Lri;
    //   585: putstatic ri.ehp : [Lri;
    //   588: return
    //   589: pop2
    //   590: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   595: bipush #120
    //   597: sipush #170
    //   600: sipush #255
    //   603: sipush #255
    //   606: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   611: checkcast pw
    //   614: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   619: <illegal opcode> JNT : ()Lnet/minecraft/class_6880$class_6883;
    //   624: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   629: checkcast net/minecraft/class_3414
    //   632: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   637: checkcast ri
    //   640: putstatic ri.ivus : Lri;
    //   643: ldc_w -943411261
    //   646: ldc_w -358320037
    //   649: iadd
    //   650: ldc_w -1301731298
    //   653: ixor
    //   654: ldc_w 'ŘŖĨĨĦŘŘ'
    //   657: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   662: checkcast java/lang/StringBuilder
    //   665: goto -> 984
    //   668: pop2
    //   669: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   674: iconst_2
    //   675: ldc_w -440282873
    //   678: ldc_w -1307113038
    //   681: dup
    //   682: ior
    //   683: iand
    //   684: ldc_w -1610546942
    //   687: ixor
    //   688: ldc_w 'ႝႫႺႶႳႶႭ'
    //   691: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   696: checkcast java/lang/StringBuilder
    //   699: goto -> 97
    //   702: swap
    //   703: ldc_w 1734052889
    //   706: dup
    //   707: iadd
    //   708: ldc_w -826861514
    //   711: ixor
    //   712: dup2
    //   713: if_icmpge -> 589
    //   716: pop
    //   717: dup2
    //   718: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   723: dup
    //   724: ldc 65520
    //   726: iand
    //   727: iconst_4
    //   728: ishr
    //   729: swap
    //   730: bipush #12
    //   732: ishl
    //   733: ior
    //   734: dup
    //   735: ldc_w 65535
    //   738: iand
    //   739: iconst_0
    //   740: ishr
    //   741: swap
    //   742: bipush #16
    //   744: ishl
    //   745: ior
    //   746: dup
    //   747: ldc_w 65532
    //   750: iand
    //   751: iconst_2
    //   752: ishr
    //   753: swap
    //   754: bipush #14
    //   756: ishl
    //   757: ior
    //   758: iconst_2
    //   759: isub
    //   760: bipush #91
    //   762: isub
    //   763: i2c
    //   764: dup
    //   765: dup2_x2
    //   766: pop2
    //   767: dup2_x2
    //   768: dup2_x1
    //   769: pop2
    //   770: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   775: pop
    //   776: ldc_w 1558869
    //   779: ldc_w -639121793
    //   782: iand
    //   783: iconst_0
    //   784: ior
    //   785: ldc_w -275762399
    //   788: iand
    //   789: iadd
    //   790: swap
    //   791: goto -> 702
    //   794: pop2
    //   795: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   800: bipush #90
    //   802: sipush #210
    //   805: bipush #120
    //   807: sipush #255
    //   810: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   815: checkcast pw
    //   818: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   823: <illegal opcode> JNT : ()Lnet/minecraft/class_6880$class_6883;
    //   828: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   833: checkcast net/minecraft/class_3414
    //   836: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   841: checkcast ri
    //   844: putstatic ri.yh : Lri;
    //   847: ldc_w 649375796
    //   850: ldc_w -2106980733
    //   853: ior
    //   854: ldc_w -1493256521
    //   857: ixor
    //   858: ldc_w '̯˗̛̋'
    //   861: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   866: checkcast java/lang/StringBuilder
    //   869: goto -> 872
    //   872: swap
    //   873: ldc_w -1975639476
    //   876: ldc_w 1126135643
    //   879: imul
    //   880: iconst_4
    //   881: ior
    //   882: ldc_w -423624580
    //   885: iand
    //   886: dup2
    //   887: if_icmpge -> 668
    //   890: pop
    //   891: dup2
    //   892: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   897: bipush #93
    //   899: iadd
    //   900: dup
    //   901: ldc_w 65532
    //   904: iand
    //   905: iconst_2
    //   906: ishr
    //   907: swap
    //   908: bipush #14
    //   910: ishl
    //   911: ior
    //   912: bipush #89
    //   914: isub
    //   915: bipush #51
    //   917: isub
    //   918: dup
    //   919: iconst_0
    //   920: iand
    //   921: bipush #16
    //   923: ishr
    //   924: swap
    //   925: iconst_0
    //   926: ishl
    //   927: ior
    //   928: i2c
    //   929: dup
    //   930: dup2_x2
    //   931: pop2
    //   932: dup2_x2
    //   933: dup2_x1
    //   934: pop2
    //   935: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   940: pop
    //   941: ldc_w 940442308
    //   944: ldc_w -265001173
    //   947: ishl
    //   948: iconst_1
    //   949: ior
    //   950: ldc_w -1930837079
    //   953: iand
    //   954: iadd
    //   955: swap
    //   956: goto -> 872
    //   959: ldc_w -358082941
    //   962: ldc_w -32357366
    //   965: iand
    //   966: ldc_w -369097726
    //   969: ixor
    //   970: ldc_w 'Ἕᄝĝጝ'
    //   973: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   978: checkcast java/lang/StringBuilder
    //   981: goto -> 17
    //   984: swap
    //   985: ldc_w 1650355057
    //   988: ldc_w 2030236419
    //   991: ior
    //   992: iconst_5
    //   993: ior
    //   994: ldc_w -2145386361
    //   997: iand
    //   998: dup2
    //   999: if_icmpge -> 217
    //   1002: pop
    //   1003: dup2
    //   1004: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1009: bipush #61
    //   1011: ixor
    //   1012: bipush #35
    //   1014: ixor
    //   1015: dup
    //   1016: ldc_w 65535
    //   1019: iand
    //   1020: iconst_0
    //   1021: ishr
    //   1022: swap
    //   1023: bipush #16
    //   1025: ishl
    //   1026: ior
    //   1027: bipush #71
    //   1029: isub
    //   1030: sipush #172
    //   1033: isub
    //   1034: i2c
    //   1035: dup
    //   1036: dup2_x2
    //   1037: pop2
    //   1038: dup2_x2
    //   1039: dup2_x1
    //   1040: pop2
    //   1041: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1046: pop
    //   1047: ldc_w -587619348
    //   1050: ldc_w 1864942791
    //   1053: imul
    //   1054: ldc_w -663806859
    //   1057: ixor
    //   1058: iadd
    //   1059: swap
    //   1060: goto -> 984
    //   1063: swap
    //   1064: ldc_w -1841606298
    //   1067: ldc_w 1830637541
    //   1070: ldc_w 364857393
    //   1073: ior
    //   1074: ior
    //   1075: ldc_w -4235278
    //   1078: ixor
    //   1079: dup2
    //   1080: if_icmpge -> 254
    //   1083: pop
    //   1084: dup2
    //   1085: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1090: sipush #131
    //   1093: ixor
    //   1094: sipush #226
    //   1097: ixor
    //   1098: bipush #76
    //   1100: iadd
    //   1101: bipush #72
    //   1103: ixor
    //   1104: bipush #106
    //   1106: isub
    //   1107: i2c
    //   1108: dup
    //   1109: dup2_x2
    //   1110: pop2
    //   1111: dup2_x2
    //   1112: dup2_x1
    //   1113: pop2
    //   1114: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1119: pop
    //   1120: ldc_w -1271069262
    //   1123: ldc_w 762999056
    //   1126: imul
    //   1127: ldc_w 875031841
    //   1130: ixor
    //   1131: iadd
    //   1132: swap
    //   1133: goto -> 1063
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 838
    //   3: bipush #15
    //   5: goto -> 572
    //   8: ldc_w 620687469
    //   11: goto -> 163
    //   14: ldc_w 280180319
    //   17: goto -> 414
    //   20: iadd
    //   21: goto -> 1232
    //   24: iadd
    //   25: goto -> 1238
    //   28: isub
    //   29: goto -> 1085
    //   32: iadd
    //   33: goto -> 394
    //   36: ldc_w 1469906723
    //   39: goto -> 783
    //   42: isub
    //   43: goto -> 308
    //   46: ldc_w 1798422153
    //   49: goto -> 578
    //   52: ior
    //   53: goto -> 424
    //   56: ldc_w 65535
    //   59: goto -> 82
    //   62: iadd
    //   63: goto -> 46
    //   66: sipush #146
    //   69: goto -> 768
    //   72: iushr
    //   73: goto -> 287
    //   76: ldc_w 32768
    //   79: goto -> 1403
    //   82: iand
    //   83: goto -> 1127
    //   86: iadd
    //   87: goto -> 1306
    //   90: ishr
    //   91: swap
    //   92: bipush #9
    //   94: goto -> 1228
    //   97: ldc_w 1232824986
    //   100: goto -> 1242
    //   103: dup2
    //   104: invokevirtual charAt : (I)C
    //   107: goto -> 291
    //   110: ldc_w 1874218060
    //   113: goto -> 1254
    //   116: ldc_w 65504
    //   119: goto -> 740
    //   122: sipush #158
    //   125: goto -> 1081
    //   128: swap
    //   129: dup
    //   130: invokevirtual length : ()I
    //   133: swap
    //   134: dup_x2
    //   135: pop
    //   136: goto -> 1031
    //   139: ixor
    //   140: goto -> 1111
    //   143: ldc_w 65408
    //   146: goto -> 1440
    //   149: ldc_w 7491490
    //   152: goto -> 834
    //   155: bipush #7
    //   157: goto -> 664
    //   160: goto -> 128
    //   163: isub
    //   164: goto -> 703
    //   167: sipush #131
    //   170: goto -> 1011
    //   173: ldc_w 129764444
    //   176: goto -> 42
    //   179: ixor
    //   180: goto -> 596
    //   183: dup2
    //   184: goto -> 470
    //   187: iadd
    //   188: goto -> 1103
    //   191: ixor
    //   192: goto -> 214
    //   195: iconst_5
    //   196: goto -> 917
    //   199: ldc_w -867353531
    //   202: iushr
    //   203: goto -> 24
    //   206: iconst_1
    //   207: goto -> 1046
    //   210: dup
    //   211: goto -> 72
    //   214: ldc_w 2027413717
    //   217: goto -> 1182
    //   220: if_icmpge -> 356
    //   223: goto -> 1115
    //   226: ior
    //   227: goto -> 266
    //   230: pop
    //   231: goto -> 713
    //   234: ishr
    //   235: swap
    //   236: iconst_1
    //   237: goto -> 1407
    //   240: bipush #99
    //   242: goto -> 298
    //   245: ixor
    //   246: goto -> 748
    //   249: iconst_0
    //   250: goto -> 1024
    //   253: dup2
    //   254: invokevirtual charAt : (I)C
    //   257: goto -> 349
    //   260: ldc_w 280679454
    //   263: goto -> 62
    //   266: bipush #60
    //   268: goto -> 491
    //   271: ldc_w -1595883155
    //   274: goto -> 340
    //   277: ixor
    //   278: goto -> 8
    //   281: ldc_w 600497306
    //   284: goto -> 1201
    //   287: iconst_0
    //   288: goto -> 1107
    //   291: sipush #229
    //   294: isub
    //   295: goto -> 1337
    //   298: ixor
    //   299: goto -> 1135
    //   302: ldc_w 337548341
    //   305: goto -> 1451
    //   308: ldc_w 1047440222
    //   311: goto -> 1162
    //   314: iadd
    //   315: goto -> 160
    //   318: pop
    //   319: goto -> 607
    //   322: ior
    //   323: goto -> 66
    //   326: aload_3
    //   327: iconst_4
    //   328: aaload
    //   329: checkcast java/lang/Integer
    //   332: invokevirtual intValue : ()I
    //   335: istore #10
    //   337: goto -> 975
    //   340: dup
    //   341: goto -> 903
    //   344: bipush #15
    //   346: goto -> 234
    //   349: sipush #166
    //   352: iadd
    //   353: goto -> 618
    //   356: pop2
    //   357: invokevirtual toString : ()Ljava/lang/String;
    //   360: iconst_0
    //   361: ldc ri
    //   363: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   366: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   369: astore #7
    //   371: iload #4
    //   373: goto -> 14
    //   376: ldc_w 1967149285
    //   379: goto -> 1342
    //   382: sipush #143
    //   385: goto -> 1455
    //   388: ldc_w 337548341
    //   391: goto -> 1139
    //   394: dup
    //   395: goto -> 116
    //   398: ldc_w 60245716
    //   401: goto -> 1333
    //   404: iadd
    //   405: goto -> 167
    //   408: ldc_w 65535
    //   411: goto -> 1361
    //   414: ixor
    //   415: goto -> 376
    //   418: sipush #-1878
    //   421: goto -> 179
    //   424: sipush #158
    //   427: goto -> 1276
    //   430: ixor
    //   431: goto -> 398
    //   434: ior
    //   435: goto -> 930
    //   438: ishl
    //   439: goto -> 226
    //   442: ior
    //   443: goto -> 744
    //   446: iadd
    //   447: goto -> 831
    //   450: ldc_w 386699651
    //   453: goto -> 245
    //   456: ior
    //   457: goto -> 1186
    //   460: i2c
    //   461: goto -> 1166
    //   464: sipush #143
    //   467: goto -> 404
    //   470: if_icmpge -> 864
    //   473: goto -> 230
    //   476: ishl
    //   477: goto -> 322
    //   480: aload_2
    //   481: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   484: goto -> 1415
    //   487: dup2
    //   488: goto -> 220
    //   491: ixor
    //   492: goto -> 382
    //   495: dup
    //   496: goto -> 1444
    //   499: aload_0
    //   500: aload #7
    //   502: aload #5
    //   504: aload #6
    //   506: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   509: goto -> 940
    //   512: swap
    //   513: bipush #6
    //   515: ishl
    //   516: goto -> 823
    //   519: lookupswitch default -> 772, 649947035 -> 499, 909023323 -> 499, 1747297572 -> 1063, 2042303657 -> 1000, 2146024082 -> 845
    //   568: dup
    //   569: goto -> 408
    //   572: ishr
    //   573: swap
    //   574: iconst_1
    //   575: goto -> 860
    //   578: ixor
    //   579: goto -> 450
    //   582: ishl
    //   583: goto -> 1357
    //   586: ldc_w 1874218060
    //   589: goto -> 907
    //   592: ixor
    //   593: goto -> 173
    //   596: swap
    //   597: dup
    //   598: invokevirtual length : ()I
    //   601: swap
    //   602: dup_x2
    //   603: pop
    //   604: goto -> 183
    //   607: ldc_w 339644909
    //   610: goto -> 1351
    //   613: bipush #111
    //   615: goto -> 754
    //   618: dup
    //   619: goto -> 56
    //   622: ior
    //   623: goto -> 568
    //   626: dup2_x2
    //   627: pop2
    //   628: dup2_x2
    //   629: dup2_x1
    //   630: pop2
    //   631: invokevirtual setCharAt : (IC)V
    //   634: goto -> 990
    //   637: pop2
    //   638: invokevirtual toString : ()Ljava/lang/String;
    //   641: astore #5
    //   643: aload_3
    //   644: iconst_2
    //   645: aaload
    //   646: checkcast java/lang/String
    //   649: new java/lang/StringBuilder
    //   652: dup
    //   653: dup2_x1
    //   654: pop2
    //   655: invokespecial <init> : (Ljava/lang/String;)V
    //   658: ldc_w -1968401216
    //   661: goto -> 1258
    //   664: ishr
    //   665: swap
    //   666: bipush #9
    //   668: goto -> 438
    //   671: aload_3
    //   672: iconst_0
    //   673: aaload
    //   674: checkcast java/lang/Integer
    //   677: invokevirtual intValue : ()I
    //   680: istore #4
    //   682: aload_3
    //   683: iconst_1
    //   684: aaload
    //   685: checkcast java/lang/String
    //   688: new java/lang/StringBuilder
    //   691: dup
    //   692: dup2_x1
    //   693: pop2
    //   694: invokespecial <init> : (Ljava/lang/String;)V
    //   697: ldc_w 827941352
    //   700: goto -> 1250
    //   703: swap
    //   704: aastore
    //   705: goto -> 480
    //   708: bipush #12
    //   710: goto -> 728
    //   713: dup2
    //   714: invokevirtual charAt : (I)C
    //   717: goto -> 495
    //   720: pop
    //   721: goto -> 103
    //   724: ishl
    //   725: goto -> 1035
    //   728: ishr
    //   729: swap
    //   730: iconst_4
    //   731: goto -> 1325
    //   734: ldc_w 33281
    //   737: goto -> 1246
    //   740: iand
    //   741: goto -> 195
    //   744: dup
    //   745: goto -> 1477
    //   748: ldc_w 1797118846
    //   751: goto -> 592
    //   754: ixor
    //   755: goto -> 1131
    //   758: ixor
    //   759: goto -> 36
    //   762: ldc_w 32768
    //   765: goto -> 950
    //   768: isub
    //   769: goto -> 1272
    //   772: new java/lang/UnsupportedOperationException
    //   775: dup
    //   776: ldc_w 'Unsupported handle type!'
    //   779: invokespecial <init> : (Ljava/lang/String;)V
    //   782: athrow
    //   783: iadd
    //   784: goto -> 388
    //   787: iand
    //   788: goto -> 249
    //   791: dup
    //   792: dup2_x2
    //   793: pop2
    //   794: dup2_x2
    //   795: dup2_x1
    //   796: pop2
    //   797: invokevirtual setCharAt : (IC)V
    //   800: goto -> 899
    //   803: ldc_w 7491490
    //   806: goto -> 430
    //   809: aaload
    //   810: goto -> 1310
    //   813: iadd
    //   814: goto -> 1020
    //   817: sipush #139
    //   820: goto -> 827
    //   823: ior
    //   824: goto -> 924
    //   827: iadd
    //   828: goto -> 1346
    //   831: goto -> 1425
    //   834: ixor
    //   835: goto -> 1097
    //   838: goto -> 326
    //   841: isub
    //   842: goto -> 122
    //   845: aload_0
    //   846: aload #7
    //   848: aload #5
    //   850: aload #6
    //   852: ldc ri
    //   854: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   857: goto -> 940
    //   860: ishl
    //   861: goto -> 52
    //   864: pop2
    //   865: invokevirtual toString : ()Ljava/lang/String;
    //   868: ldc ri
    //   870: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   873: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   876: astore #6
    //   878: aload_3
    //   879: iconst_3
    //   880: aaload
    //   881: checkcast java/lang/String
    //   884: new java/lang/StringBuilder
    //   887: dup
    //   888: dup2_x1
    //   889: pop2
    //   890: invokespecial <init> : (Ljava/lang/String;)V
    //   893: ldc_w -1936038566
    //   896: goto -> 210
    //   899: pop
    //   900: goto -> 271
    //   903: imul
    //   904: goto -> 1091
    //   907: ixor
    //   908: goto -> 97
    //   911: if_icmpge -> 637
    //   914: goto -> 720
    //   917: ishr
    //   918: swap
    //   919: bipush #11
    //   921: goto -> 1411
    //   924: sipush #226
    //   927: goto -> 32
    //   930: ldc_w -939486976
    //   933: goto -> 1197
    //   936: ixor
    //   937: goto -> 446
    //   940: dup
    //   941: getstatic ri.fok : [Ljava/lang/invoke/MethodHandle;
    //   944: swap
    //   945: iload #10
    //   947: goto -> 110
    //   950: iand
    //   951: goto -> 3
    //   954: ixor
    //   955: goto -> 149
    //   958: bipush #65
    //   960: goto -> 1473
    //   963: ldc_w 485366194
    //   966: goto -> 28
    //   969: ldc_w 65408
    //   972: goto -> 1393
    //   975: getstatic ri.fok : [Ljava/lang/invoke/MethodHandle;
    //   978: iload #10
    //   980: goto -> 586
    //   983: ishr
    //   984: swap
    //   985: bipush #16
    //   987: goto -> 476
    //   990: pop
    //   991: goto -> 1377
    //   994: ldc_w 1490912059
    //   997: goto -> 20
    //   1000: aload_0
    //   1001: aload #7
    //   1003: aload #6
    //   1005: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1008: goto -> 940
    //   1011: isub
    //   1012: goto -> 460
    //   1015: ldc 61440
    //   1017: goto -> 1059
    //   1020: i2c
    //   1021: goto -> 1224
    //   1024: ishr
    //   1025: swap
    //   1026: bipush #16
    //   1028: goto -> 582
    //   1031: dup2
    //   1032: goto -> 911
    //   1035: ior
    //   1036: goto -> 1280
    //   1039: ishr
    //   1040: swap
    //   1041: bipush #16
    //   1043: goto -> 724
    //   1046: ior
    //   1047: goto -> 1371
    //   1050: pop
    //   1051: goto -> 671
    //   1054: bipush #12
    //   1056: goto -> 1397
    //   1059: iand
    //   1060: goto -> 708
    //   1063: aload_0
    //   1064: aload #7
    //   1066: aload #5
    //   1068: aload #6
    //   1070: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1073: goto -> 940
    //   1076: bipush #7
    //   1078: goto -> 90
    //   1081: isub
    //   1082: goto -> 613
    //   1085: ldc_w 260096473
    //   1088: goto -> 1119
    //   1091: ldc_w 1357219944
    //   1094: goto -> 936
    //   1097: ldc_w 60245716
    //   1100: goto -> 277
    //   1103: dup
    //   1104: goto -> 1205
    //   1107: ior
    //   1108: goto -> 1365
    //   1111: iconst_0
    //   1112: goto -> 1483
    //   1115: pop
    //   1116: goto -> 253
    //   1119: iadd
    //   1120: goto -> 519
    //   1123: ior
    //   1124: goto -> 1192
    //   1127: iconst_0
    //   1128: goto -> 1039
    //   1131: i2c
    //   1132: goto -> 791
    //   1135: dup
    //   1136: goto -> 969
    //   1139: iadd
    //   1140: goto -> 1383
    //   1143: iadd
    //   1144: goto -> 302
    //   1147: bipush #10
    //   1149: ishr
    //   1150: goto -> 512
    //   1153: ldc_w 2027413717
    //   1156: goto -> 954
    //   1159: goto -> 596
    //   1162: ixor
    //   1163: goto -> 963
    //   1166: dup
    //   1167: dup2_x2
    //   1168: pop2
    //   1169: dup2_x2
    //   1170: dup2_x1
    //   1171: pop2
    //   1172: invokevirtual setCharAt : (IC)V
    //   1175: goto -> 318
    //   1178: dup
    //   1179: goto -> 143
    //   1182: ixor
    //   1183: goto -> 803
    //   1186: sipush #156
    //   1189: goto -> 86
    //   1192: bipush #125
    //   1194: goto -> 841
    //   1197: iand
    //   1198: goto -> 128
    //   1201: ixor
    //   1202: goto -> 1153
    //   1205: ldc 61440
    //   1207: goto -> 1459
    //   1210: iand
    //   1211: goto -> 314
    //   1214: ldc_w 1469906723
    //   1217: goto -> 1143
    //   1220: ior
    //   1221: goto -> 958
    //   1224: dup
    //   1225: goto -> 626
    //   1228: ishl
    //   1229: goto -> 442
    //   1232: ldc_w 600497306
    //   1235: goto -> 191
    //   1238: iconst_0
    //   1239: goto -> 434
    //   1242: ixor
    //   1243: goto -> 1214
    //   1246: iand
    //   1247: goto -> 1469
    //   1250: dup
    //   1251: goto -> 199
    //   1254: ixor
    //   1255: goto -> 1296
    //   1258: ldc_w -1092948332
    //   1261: goto -> 1302
    //   1264: dup
    //   1265: goto -> 1015
    //   1268: iconst_0
    //   1269: goto -> 983
    //   1272: dup
    //   1273: goto -> 76
    //   1276: isub
    //   1277: goto -> 1264
    //   1280: sipush #177
    //   1283: goto -> 187
    //   1286: ldc_w 795269602
    //   1289: goto -> 139
    //   1292: iadd
    //   1293: goto -> 281
    //   1296: ldc_w 1232824986
    //   1299: goto -> 758
    //   1302: ishr
    //   1303: goto -> 418
    //   1306: dup
    //   1307: goto -> 762
    //   1310: dup
    //   1311: ifnonnull -> 940
    //   1314: goto -> 1050
    //   1317: iand
    //   1318: goto -> 1425
    //   1321: ishl
    //   1322: goto -> 622
    //   1325: ishl
    //   1326: goto -> 1220
    //   1329: ixor
    //   1330: goto -> 206
    //   1333: ixor
    //   1334: goto -> 1463
    //   1337: bipush #95
    //   1339: goto -> 1436
    //   1342: isub
    //   1343: goto -> 260
    //   1346: bipush #114
    //   1348: goto -> 813
    //   1351: ldc_w 1863466549
    //   1354: goto -> 1329
    //   1357: ior
    //   1358: goto -> 1178
    //   1361: iand
    //   1362: goto -> 1268
    //   1365: ldc_w 1163732928
    //   1368: goto -> 1317
    //   1371: ldc_w 79757351
    //   1374: goto -> 1210
    //   1377: ldc_w -233327611
    //   1380: goto -> 1286
    //   1383: ldc_w 1490912059
    //   1386: goto -> 1292
    //   1389: isub
    //   1390: goto -> 809
    //   1393: iand
    //   1394: goto -> 1076
    //   1397: ishr
    //   1398: swap
    //   1399: iconst_4
    //   1400: goto -> 1321
    //   1403: iand
    //   1404: goto -> 344
    //   1407: ishl
    //   1408: goto -> 1123
    //   1411: ishl
    //   1412: goto -> 456
    //   1415: astore_0
    //   1416: new java/lang/invoke/MutableCallSite
    //   1419: dup
    //   1420: aload_0
    //   1421: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1424: areturn
    //   1425: swap
    //   1426: dup
    //   1427: invokevirtual length : ()I
    //   1430: swap
    //   1431: dup_x2
    //   1432: pop
    //   1433: goto -> 487
    //   1436: isub
    //   1437: goto -> 240
    //   1440: iand
    //   1441: goto -> 155
    //   1444: ldc_w 64512
    //   1447: iand
    //   1448: goto -> 1147
    //   1451: iadd
    //   1452: goto -> 994
    //   1455: ixor
    //   1456: goto -> 464
    //   1459: iand
    //   1460: goto -> 1054
    //   1463: ldc_w 620687469
    //   1466: goto -> 1389
    //   1469: iadd
    //   1470: goto -> 1159
    //   1473: iadd
    //   1474: goto -> 817
    //   1477: ldc_w 65535
    //   1480: goto -> 787
    //   1483: ior
    //   1484: goto -> 734
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 986
    //   3: iadd
    //   4: goto -> 1081
    //   7: ishl
    //   8: goto -> 903
    //   11: isub
    //   12: goto -> 1013
    //   15: dup2_x2
    //   16: pop2
    //   17: dup2_x2
    //   18: dup2_x1
    //   19: pop2
    //   20: invokevirtual setCharAt : (IC)V
    //   23: goto -> 458
    //   26: ixor
    //   27: goto -> 1132
    //   30: isub
    //   31: goto -> 1331
    //   34: ishl
    //   35: goto -> 255
    //   38: pop2
    //   39: invokevirtual toString : ()Ljava/lang/String;
    //   42: ldc ri
    //   44: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   47: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   50: invokevirtual returnType : ()Ljava/lang/Class;
    //   53: astore #7
    //   55: aload_0
    //   56: aload #6
    //   58: aload #5
    //   60: aload #7
    //   62: iload #4
    //   64: goto -> 1262
    //   67: ldc_w 2054601813
    //   70: goto -> 1005
    //   73: goto -> 501
    //   76: ldc_w 1318606486
    //   79: goto -> 1104
    //   82: ior
    //   83: goto -> 641
    //   86: iadd
    //   87: goto -> 635
    //   90: if_icmpge -> 804
    //   93: goto -> 1142
    //   96: sipush #226
    //   99: goto -> 11
    //   102: ldc_w 32768
    //   105: goto -> 873
    //   108: ishr
    //   109: goto -> 277
    //   112: ldc_w 65532
    //   115: iand
    //   116: goto -> 1402
    //   119: iconst_1
    //   120: goto -> 718
    //   123: dup
    //   124: goto -> 1256
    //   127: ixor
    //   128: goto -> 96
    //   131: ldc_w -2139044888
    //   134: goto -> 1050
    //   137: dup
    //   138: goto -> 957
    //   141: ldc_w 1813579945
    //   144: goto -> 982
    //   147: ldc_w 1318606486
    //   150: goto -> 1085
    //   153: ldc_w 1629334638
    //   156: goto -> 1077
    //   159: lookupswitch default -> 537, 131113314 -> 999, 531847576 -> 1197, 1643180082 -> 399, 1724368448 -> 561
    //   200: iadd
    //   201: goto -> 656
    //   204: bipush #21
    //   206: goto -> 127
    //   209: iand
    //   210: goto -> 707
    //   213: ixor
    //   214: goto -> 603
    //   217: swap
    //   218: dup
    //   219: invokevirtual length : ()I
    //   222: swap
    //   223: dup_x2
    //   224: pop
    //   225: goto -> 831
    //   228: iconst_0
    //   229: goto -> 733
    //   232: ldc_w 1014517624
    //   235: goto -> 599
    //   238: ldc 65528
    //   240: iand
    //   241: goto -> 431
    //   244: iand
    //   245: goto -> 217
    //   248: ldc_w 65472
    //   251: iand
    //   252: goto -> 1058
    //   255: ior
    //   256: goto -> 474
    //   259: isub
    //   260: goto -> 147
    //   263: iand
    //   264: goto -> 1170
    //   267: iand
    //   268: goto -> 849
    //   271: ldc_w 961679609
    //   274: goto -> 26
    //   277: sipush #2690
    //   280: goto -> 548
    //   283: ixor
    //   284: goto -> 291
    //   287: dup2
    //   288: goto -> 90
    //   291: sipush #146
    //   294: goto -> 1336
    //   297: bipush #106
    //   299: goto -> 283
    //   302: dup2
    //   303: goto -> 993
    //   306: ldc_w -1236681445
    //   309: goto -> 786
    //   312: dup2
    //   313: invokevirtual charAt : (I)C
    //   316: goto -> 1219
    //   319: pop
    //   320: goto -> 1125
    //   323: ldc_w 49152
    //   326: goto -> 1025
    //   329: bipush #62
    //   331: goto -> 1117
    //   334: dup
    //   335: goto -> 112
    //   338: ixor
    //   339: goto -> 1044
    //   342: iadd
    //   343: goto -> 1275
    //   346: ishr
    //   347: swap
    //   348: bipush #7
    //   350: goto -> 34
    //   353: dup
    //   354: goto -> 443
    //   357: aload_2
    //   358: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   361: goto -> 859
    //   364: bipush #106
    //   366: goto -> 989
    //   369: ldc_w 961679609
    //   372: goto -> 1327
    //   375: ixor
    //   376: goto -> 1146
    //   379: isub
    //   380: goto -> 1389
    //   383: ldc_w 919215313
    //   386: goto -> 375
    //   389: isub
    //   390: goto -> 897
    //   393: sipush #157
    //   396: goto -> 1323
    //   399: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   402: goto -> 493
    //   405: ldc_w 172901507
    //   408: goto -> 306
    //   411: ldc_w 162762016
    //   414: goto -> 1215
    //   417: pop
    //   418: goto -> 73
    //   421: dup
    //   422: getstatic ri.fok : [Ljava/lang/invoke/MethodHandle;
    //   425: swap
    //   426: iload #10
    //   428: goto -> 968
    //   431: iconst_3
    //   432: ishr
    //   433: goto -> 1268
    //   436: swap
    //   437: bipush #10
    //   439: ishl
    //   440: goto -> 1073
    //   443: dup2_x2
    //   444: pop2
    //   445: dup2_x2
    //   446: dup2_x1
    //   447: pop2
    //   448: invokevirtual setCharAt : (IC)V
    //   451: goto -> 1033
    //   454: dup
    //   455: goto -> 1300
    //   458: pop
    //   459: goto -> 131
    //   462: iconst_1
    //   463: goto -> 1411
    //   466: isub
    //   467: goto -> 383
    //   470: ixor
    //   471: goto -> 411
    //   474: bipush #25
    //   476: goto -> 1179
    //   479: ldc_w 263971909
    //   482: goto -> 800
    //   485: iadd
    //   486: goto -> 329
    //   489: isub
    //   490: goto -> 614
    //   493: iload #11
    //   495: ifeq -> 421
    //   498: goto -> 1064
    //   501: aload_3
    //   502: iconst_0
    //   503: aaload
    //   504: checkcast java/lang/Integer
    //   507: invokevirtual intValue : ()I
    //   510: istore #4
    //   512: aload_3
    //   513: iconst_1
    //   514: aaload
    //   515: checkcast java/lang/String
    //   518: new java/lang/StringBuilder
    //   521: dup
    //   522: dup2_x1
    //   523: pop2
    //   524: invokespecial <init> : (Ljava/lang/String;)V
    //   527: ldc_w 1410531311
    //   530: goto -> 1305
    //   533: iconst_0
    //   534: goto -> 200
    //   537: new java/lang/UnsupportedOperationException
    //   540: dup
    //   541: ldc_w 'Unsupported handle type!'
    //   544: invokespecial <init> : (Ljava/lang/String;)V
    //   547: athrow
    //   548: ixor
    //   549: goto -> 1245
    //   552: bipush #80
    //   554: goto -> 30
    //   557: ishl
    //   558: goto -> 1355
    //   561: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   564: goto -> 493
    //   567: iadd
    //   568: goto -> 773
    //   571: bipush #49
    //   573: goto -> 1398
    //   576: ishl
    //   577: goto -> 881
    //   580: swap
    //   581: bipush #14
    //   583: ishl
    //   584: goto -> 1183
    //   587: ldc_w 2139054771
    //   590: goto -> 1394
    //   593: ldc_w 1218405621
    //   596: goto -> 779
    //   599: iadd
    //   600: goto -> 479
    //   603: sipush #172
    //   606: goto -> 3
    //   609: bipush #15
    //   611: goto -> 885
    //   614: ldc_w 851366415
    //   617: goto -> 259
    //   620: dup
    //   621: goto -> 1187
    //   624: goto -> 1245
    //   627: ixor
    //   628: goto -> 1207
    //   631: iand
    //   632: goto -> 1121
    //   635: ldc_w 1476886342
    //   638: goto -> 932
    //   641: ldc_w -1072676702
    //   644: goto -> 244
    //   647: ior
    //   648: goto -> 1290
    //   651: ldc 65024
    //   653: goto -> 263
    //   656: bipush #123
    //   658: goto -> 379
    //   661: iconst_0
    //   662: istore #11
    //   664: aload_3
    //   665: iconst_4
    //   666: aaload
    //   667: checkcast java/lang/Integer
    //   670: invokevirtual intValue : ()I
    //   673: istore #10
    //   675: goto -> 1152
    //   678: ixor
    //   679: goto -> 1093
    //   682: ldc_w 409659991
    //   685: goto -> 1311
    //   688: ldc_w 2117495818
    //   691: goto -> 470
    //   694: dup
    //   695: ifnonnull -> 493
    //   698: goto -> 417
    //   701: ldc_w -1321578463
    //   704: goto -> 845
    //   707: swap
    //   708: dup
    //   709: invokevirtual length : ()I
    //   712: swap
    //   713: dup_x2
    //   714: pop
    //   715: goto -> 302
    //   718: ior
    //   719: goto -> 701
    //   722: bipush #30
    //   724: goto -> 485
    //   727: ldc_w 2081252890
    //   730: goto -> 1009
    //   733: ior
    //   734: goto -> 891
    //   737: pop2
    //   738: invokevirtual toString : ()Ljava/lang/String;
    //   741: iconst_0
    //   742: ldc ri
    //   744: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   747: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   750: astore #6
    //   752: aload_3
    //   753: iconst_3
    //   754: aaload
    //   755: checkcast java/lang/String
    //   758: new java/lang/StringBuilder
    //   761: dup
    //   762: dup2_x1
    //   763: pop2
    //   764: invokespecial <init> : (Ljava/lang/String;)V
    //   767: ldc_w -329173794
    //   770: goto -> 620
    //   773: ldc_w 576590880
    //   776: goto -> 1315
    //   779: iadd
    //   780: goto -> 159
    //   783: goto -> 707
    //   786: iushr
    //   787: goto -> 1089
    //   790: iadd
    //   791: goto -> 624
    //   794: ldc_w -529638654
    //   797: goto -> 405
    //   800: ixor
    //   801: goto -> 141
    //   804: pop2
    //   805: invokevirtual toString : ()Ljava/lang/String;
    //   808: astore #5
    //   810: aload_3
    //   811: iconst_2
    //   812: aaload
    //   813: checkcast java/lang/String
    //   816: new java/lang/StringBuilder
    //   819: dup
    //   820: dup2_x1
    //   821: pop2
    //   822: invokespecial <init> : (Ljava/lang/String;)V
    //   825: ldc_w 1005563213
    //   828: goto -> 974
    //   831: dup2
    //   832: goto -> 1239
    //   835: ldc_w 851366415
    //   838: goto -> 1211
    //   841: ixor
    //   842: goto -> 571
    //   845: iand
    //   846: goto -> 790
    //   849: iadd
    //   850: goto -> 783
    //   853: ldc_w 218211381
    //   856: goto -> 1138
    //   859: astore_0
    //   860: new java/lang/invoke/MutableCallSite
    //   863: dup
    //   864: aload_0
    //   865: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   868: areturn
    //   869: iushr
    //   870: goto -> 119
    //   873: iand
    //   874: goto -> 609
    //   877: ior
    //   878: goto -> 297
    //   881: ior
    //   882: goto -> 1099
    //   885: ishr
    //   886: swap
    //   887: iconst_1
    //   888: goto -> 1296
    //   891: ldc_w 909785341
    //   894: goto -> 209
    //   897: sipush #170
    //   900: goto -> 978
    //   903: ior
    //   904: goto -> 533
    //   907: iconst_0
    //   908: goto -> 82
    //   911: ishr
    //   912: swap
    //   913: bipush #13
    //   915: goto -> 7
    //   918: iadd
    //   919: goto -> 1233
    //   922: ldc_w 919215313
    //   925: goto -> 338
    //   928: i2c
    //   929: goto -> 1166
    //   932: isub
    //   933: goto -> 835
    //   936: imul
    //   937: goto -> 1108
    //   940: dup
    //   941: goto -> 323
    //   944: iadd
    //   945: goto -> 364
    //   948: pop
    //   949: goto -> 794
    //   952: bipush #100
    //   954: goto -> 1040
    //   957: dup2_x2
    //   958: pop2
    //   959: dup2_x2
    //   960: dup2_x1
    //   961: pop2
    //   962: invokevirtual setCharAt : (IC)V
    //   965: goto -> 948
    //   968: ldc_w 1940272473
    //   971: goto -> 918
    //   974: dup
    //   975: goto -> 1029
    //   978: iadd
    //   979: goto -> 454
    //   982: ixor
    //   983: goto -> 682
    //   986: goto -> 661
    //   989: iadd
    //   990: goto -> 123
    //   993: if_icmpge -> 38
    //   996: goto -> 319
    //   999: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1002: goto -> 493
    //   1005: iadd
    //   1006: goto -> 1340
    //   1009: ixor
    //   1010: goto -> 593
    //   1013: sipush #193
    //   1016: goto -> 389
    //   1019: nop
    //   1020: nop
    //   1021: nop
    //   1022: nop
    //   1023: nop
    //   1024: athrow
    //   1025: iand
    //   1026: goto -> 1112
    //   1029: ior
    //   1030: goto -> 907
    //   1033: pop
    //   1034: goto -> 1345
    //   1037: goto -> 217
    //   1040: iadd
    //   1041: goto -> 393
    //   1044: ldc_w 1989993037
    //   1047: goto -> 678
    //   1050: dup
    //   1051: goto -> 869
    //   1054: iand
    //   1055: goto -> 1286
    //   1058: bipush #6
    //   1060: ishr
    //   1061: goto -> 436
    //   1064: goto -> 357
    //   1067: ishr
    //   1068: swap
    //   1069: iconst_2
    //   1070: goto -> 576
    //   1073: ior
    //   1074: goto -> 204
    //   1077: iadd
    //   1078: goto -> 1363
    //   1081: dup
    //   1082: goto -> 102
    //   1085: iadd
    //   1086: goto -> 369
    //   1089: isub
    //   1090: goto -> 462
    //   1093: ldc_w 1629334638
    //   1096: goto -> 86
    //   1099: bipush #99
    //   1101: goto -> 627
    //   1104: iadd
    //   1105: goto -> 271
    //   1108: iconst_1
    //   1109: goto -> 647
    //   1112: bipush #14
    //   1114: goto -> 1067
    //   1117: iadd
    //   1118: goto -> 1369
    //   1121: iconst_3
    //   1122: goto -> 911
    //   1125: dup2
    //   1126: invokevirtual charAt : (I)C
    //   1129: goto -> 1385
    //   1132: ldc_w 2054601813
    //   1135: goto -> 342
    //   1138: iand
    //   1139: goto -> 1319
    //   1142: pop
    //   1143: goto -> 312
    //   1146: ldc_w 1989993037
    //   1149: goto -> 1359
    //   1152: getstatic ri.fok : [Ljava/lang/invoke/MethodHandle;
    //   1155: iload #10
    //   1157: goto -> 1191
    //   1160: sipush #186
    //   1163: goto -> 213
    //   1166: dup
    //   1167: goto -> 15
    //   1170: bipush #9
    //   1172: goto -> 346
    //   1175: i2c
    //   1176: goto -> 137
    //   1179: isub
    //   1180: goto -> 1175
    //   1183: ior
    //   1184: goto -> 1160
    //   1187: ishl
    //   1188: goto -> 228
    //   1191: ldc_w 1940272473
    //   1194: goto -> 567
    //   1197: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1200: goto -> 493
    //   1203: iadd
    //   1204: goto -> 688
    //   1207: i2c
    //   1208: goto -> 353
    //   1211: isub
    //   1212: goto -> 76
    //   1215: isub
    //   1216: goto -> 587
    //   1219: dup
    //   1220: goto -> 248
    //   1223: iadd
    //   1224: goto -> 940
    //   1227: ldc_w -1680739914
    //   1230: goto -> 936
    //   1233: ldc_w 576590880
    //   1236: goto -> 466
    //   1239: if_icmpge -> 737
    //   1242: goto -> 1351
    //   1245: swap
    //   1246: dup
    //   1247: invokevirtual length : ()I
    //   1250: swap
    //   1251: dup_x2
    //   1252: pop
    //   1253: goto -> 287
    //   1256: ldc_w 65535
    //   1259: goto -> 1054
    //   1262: ldc_w 1483294075
    //   1265: goto -> 1203
    //   1268: swap
    //   1269: bipush #13
    //   1271: ishl
    //   1272: goto -> 877
    //   1275: aaload
    //   1276: goto -> 694
    //   1279: dup2
    //   1280: invokevirtual charAt : (I)C
    //   1283: goto -> 334
    //   1286: iconst_0
    //   1287: goto -> 1373
    //   1290: ldc_w 100827297
    //   1293: goto -> 267
    //   1296: ishl
    //   1297: goto -> 1407
    //   1300: ldc 65528
    //   1302: goto -> 631
    //   1305: ldc_w 77143059
    //   1308: goto -> 108
    //   1311: iadd
    //   1312: goto -> 727
    //   1315: isub
    //   1316: goto -> 922
    //   1319: iadd
    //   1320: goto -> 1037
    //   1323: isub
    //   1324: goto -> 722
    //   1327: ixor
    //   1328: goto -> 67
    //   1331: bipush #17
    //   1333: goto -> 1223
    //   1336: iadd
    //   1337: goto -> 1380
    //   1340: swap
    //   1341: aastore
    //   1342: goto -> 357
    //   1345: ldc_w 466357701
    //   1348: goto -> 1227
    //   1351: pop
    //   1352: goto -> 1279
    //   1355: ior
    //   1356: goto -> 552
    //   1359: ixor
    //   1360: goto -> 153
    //   1363: ldc_w 1476886342
    //   1366: goto -> 489
    //   1369: dup
    //   1370: goto -> 651
    //   1373: ishr
    //   1374: swap
    //   1375: bipush #16
    //   1377: goto -> 557
    //   1380: bipush #13
    //   1382: goto -> 944
    //   1385: dup
    //   1386: goto -> 238
    //   1389: bipush #61
    //   1391: goto -> 841
    //   1394: iadd
    //   1395: goto -> 232
    //   1398: ixor
    //   1399: goto -> 928
    //   1402: iconst_2
    //   1403: ishr
    //   1404: goto -> 580
    //   1407: ior
    //   1408: goto -> 952
    //   1411: ior
    //   1412: goto -> 853
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ri.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */