import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_1799;

public enum hy {
  txk, ypa, eez;
  
  public String dqv;
  
  public String uyr;
  
  public class_1799 jbp;
  
  public pw eoq;
  
  public static final MethodHandle[] zmm;
  
  hy(String paramString1, String paramString2, class_1799 paramclass_1799, pw parampw) {
    this.dqv = paramString1;
    this.uyr = paramString2;
    this.jbp = paramclass_1799;
    this.eoq = parampw;
  }
  
  static {
    // Byte code:
    //   0: ldc 1968455340
    //   2: ldc -298847472
    //   4: ixor
    //   5: ldc -1686385270
    //   7: ixor
    //   8: anewarray java/lang/invoke/MethodHandle
    //   11: putstatic hy.zmm : [Ljava/lang/invoke/MethodHandle;
    //   14: goto -> 146
    //   17: pop2
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   23: ldc -1166380831
    //   25: ldc -1112899611
    //   27: ishl
    //   28: iconst_0
    //   29: ior
    //   30: ldc 33741
    //   32: iand
    //   33: ldc 'ʗѯַׇֿ֧֟̏ԗַׇֿ֧׷'
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   40: checkcast java/lang/StringBuilder
    //   43: goto -> 237
    //   46: ldc 540287373
    //   48: dup
    //   49: dup_x1
    //   50: imul
    //   51: iushr
    //   52: iconst_0
    //   53: ior
    //   54: ldc -1204910742
    //   56: iand
    //   57: ldc '疤֤얣햤'
    //   59: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   64: checkcast java/lang/StringBuilder
    //   67: goto -> 953
    //   70: swap
    //   71: ldc -824872295
    //   73: ldc -1213332826
    //   75: ldc -1825794649
    //   77: imul
    //   78: ior
    //   79: iconst_4
    //   80: ior
    //   81: ldc 287311148
    //   83: iand
    //   84: dup2
    //   85: if_icmpge -> 402
    //   88: pop
    //   89: dup2
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   95: bipush #66
    //   97: isub
    //   98: sipush #199
    //   101: isub
    //   102: bipush #59
    //   104: iadd
    //   105: dup
    //   106: ldc 65520
    //   108: iand
    //   109: iconst_4
    //   110: ishr
    //   111: swap
    //   112: bipush #12
    //   114: ishl
    //   115: ior
    //   116: iconst_5
    //   117: iadd
    //   118: i2c
    //   119: dup
    //   120: dup2_x2
    //   121: pop2
    //   122: dup2_x2
    //   123: dup2_x1
    //   124: pop2
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   130: pop
    //   131: ldc 126381589
    //   133: ldc -570509660
    //   135: imul
    //   136: iconst_1
    //   137: ior
    //   138: ldc -729806845
    //   140: iand
    //   141: iadd
    //   142: swap
    //   143: goto -> 70
    //   146: goto -> 46
    //   149: pop2
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   155: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   165: checkcast net/minecraft/class_1799
    //   168: sipush #220
    //   171: bipush #80
    //   173: bipush #80
    //   175: sipush #255
    //   178: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   183: checkcast pw
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   191: checkcast hy
    //   194: putstatic hy.eez : Lhy;
    //   197: <illegal opcode> JNT : ()[Lhy;
    //   202: checkcast [Lhy;
    //   205: putstatic hy.wh : [Lhy;
    //   208: return
    //   209: pop2
    //   210: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   215: ldc 1637315070
    //   217: dup
    //   218: imul
    //   219: iconst_0
    //   220: ior
    //   221: ldc -703035552
    //   223: iand
    //   224: ldc ''
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   231: checkcast java/lang/StringBuilder
    //   234: goto -> 1044
    //   237: swap
    //   238: ldc -1544781826
    //   240: ldc 981698853
    //   242: ior
    //   243: ldc -1141899279
    //   245: ixor
    //   246: dup2
    //   247: if_icmpge -> 149
    //   250: pop
    //   251: dup2
    //   252: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   257: sipush #167
    //   260: ixor
    //   261: dup
    //   262: ldc 32768
    //   264: iand
    //   265: bipush #15
    //   267: ishr
    //   268: swap
    //   269: iconst_1
    //   270: ishl
    //   271: ior
    //   272: dup
    //   273: ldc 65520
    //   275: iand
    //   276: iconst_4
    //   277: ishr
    //   278: swap
    //   279: bipush #12
    //   281: ishl
    //   282: ior
    //   283: bipush #57
    //   285: ixor
    //   286: bipush #44
    //   288: isub
    //   289: i2c
    //   290: dup
    //   291: dup2_x2
    //   292: pop2
    //   293: dup2_x2
    //   294: dup2_x1
    //   295: pop2
    //   296: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   301: pop
    //   302: ldc -466832080
    //   304: dup
    //   305: iand
    //   306: iconst_1
    //   307: ior
    //   308: ldc 198378115
    //   310: iand
    //   311: iadd
    //   312: swap
    //   313: goto -> 237
    //   316: pop2
    //   317: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   322: iconst_2
    //   323: ldc -1180205234
    //   325: dup
    //   326: iand
    //   327: iconst_0
    //   328: ior
    //   329: ldc 1112047744
    //   331: iand
    //   332: ldc '陾飾骞馾顾颞騾驞驾駞騾馞'
    //   334: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   339: checkcast java/lang/StringBuilder
    //   342: goto -> 478
    //   345: pop2
    //   346: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   351: iconst_0
    //   352: ldc -1960309002
    //   354: ldc 1248316030
    //   356: iushr
    //   357: iconst_2
    //   358: ixor
    //   359: ldc '᝵潴❴ݴ齴ྲྀ靵坴䝴❴靴'
    //   361: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   366: checkcast java/lang/StringBuilder
    //   369: goto -> 855
    //   372: pop2
    //   373: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   378: ldc 1456422433
    //   380: ldc 1312773791
    //   382: swap
    //   383: ishl
    //   384: iconst_0
    //   385: ior
    //   386: ldc 1107361921
    //   388: iand
    //   389: ldc '֞ڎ܎ݞɾޮ޾ݮݾݾێھ'
    //   391: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   396: checkcast java/lang/StringBuilder
    //   399: goto -> 70
    //   402: pop2
    //   403: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   408: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   413: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   418: checkcast net/minecraft/class_1799
    //   421: sipush #255
    //   424: sipush #200
    //   427: bipush #60
    //   429: sipush #255
    //   432: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   437: checkcast pw
    //   440: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   445: checkcast hy
    //   448: putstatic hy.txk : Lhy;
    //   451: ldc_w 855429944
    //   454: ldc_w 1052835636
    //   457: imul
    //   458: iconst_0
    //   459: ior
    //   460: ldc_w 268439556
    //   463: iand
    //   464: ldc_w '﵋ﲣﵣﵫ'
    //   467: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   472: checkcast java/lang/StringBuilder
    //   475: goto -> 1133
    //   478: swap
    //   479: ldc_w -113109982
    //   482: ldc_w 1537115217
    //   485: iadd
    //   486: ldc_w 1424005247
    //   489: ixor
    //   490: dup2
    //   491: if_icmpge -> 17
    //   494: pop
    //   495: dup2
    //   496: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   501: dup
    //   502: ldc_w 65024
    //   505: iand
    //   506: bipush #9
    //   508: ishr
    //   509: swap
    //   510: bipush #7
    //   512: ishl
    //   513: ior
    //   514: sipush #230
    //   517: iadd
    //   518: bipush #44
    //   520: isub
    //   521: dup
    //   522: ldc_w 65528
    //   525: iand
    //   526: iconst_3
    //   527: ishr
    //   528: swap
    //   529: bipush #13
    //   531: ishl
    //   532: ior
    //   533: dup
    //   534: ldc_w 65024
    //   537: iand
    //   538: bipush #9
    //   540: ishr
    //   541: swap
    //   542: bipush #7
    //   544: ishl
    //   545: ior
    //   546: i2c
    //   547: dup
    //   548: dup2_x2
    //   549: pop2
    //   550: dup2_x2
    //   551: dup2_x1
    //   552: pop2
    //   553: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   558: pop
    //   559: ldc_w 1975435788
    //   562: dup
    //   563: ishl
    //   564: iconst_1
    //   565: ior
    //   566: ldc_w 324219709
    //   569: iand
    //   570: iadd
    //   571: swap
    //   572: goto -> 478
    //   575: swap
    //   576: ldc_w -332407334
    //   579: dup
    //   580: ldc_w -1394348153
    //   583: iushr
    //   584: iand
    //   585: ldc_w 548253
    //   588: ixor
    //   589: dup2
    //   590: if_icmpge -> 316
    //   593: pop
    //   594: dup2
    //   595: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   600: dup
    //   601: ldc 32768
    //   603: iand
    //   604: bipush #15
    //   606: ishr
    //   607: swap
    //   608: iconst_1
    //   609: ishl
    //   610: ior
    //   611: bipush #83
    //   613: iadd
    //   614: bipush #80
    //   616: iadd
    //   617: bipush #125
    //   619: isub
    //   620: sipush #235
    //   623: iadd
    //   624: i2c
    //   625: dup
    //   626: dup2_x2
    //   627: pop2
    //   628: dup2_x2
    //   629: dup2_x1
    //   630: pop2
    //   631: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   636: pop
    //   637: ldc_w -306190860
    //   640: dup
    //   641: imul
    //   642: ldc_w -1197051759
    //   645: ixor
    //   646: iadd
    //   647: swap
    //   648: goto -> 575
    //   651: swap
    //   652: ldc_w -1556481024
    //   655: ldc_w -18125178
    //   658: swap
    //   659: isub
    //   660: ldc_w 1538355842
    //   663: ixor
    //   664: dup2
    //   665: if_icmpge -> 209
    //   668: pop
    //   669: dup2
    //   670: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   675: sipush #226
    //   678: isub
    //   679: sipush #205
    //   682: iadd
    //   683: sipush #212
    //   686: ixor
    //   687: dup
    //   688: ldc_w 65024
    //   691: iand
    //   692: bipush #9
    //   694: ishr
    //   695: swap
    //   696: bipush #7
    //   698: ishl
    //   699: ior
    //   700: dup
    //   701: ldc_w 49152
    //   704: iand
    //   705: bipush #14
    //   707: ishr
    //   708: swap
    //   709: iconst_2
    //   710: ishl
    //   711: ior
    //   712: i2c
    //   713: dup
    //   714: dup2_x2
    //   715: pop2
    //   716: dup2_x2
    //   717: dup2_x1
    //   718: pop2
    //   719: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   724: pop
    //   725: ldc_w 591369526
    //   728: ldc_w 2087564089
    //   731: iand
    //   732: iconst_1
    //   733: ior
    //   734: ldc_w 1586506381
    //   737: iand
    //   738: iadd
    //   739: swap
    //   740: goto -> 651
    //   743: pop2
    //   744: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   749: iconst_1
    //   750: ldc_w 2124112988
    //   753: ldc_w 2069336530
    //   756: dup2
    //   757: ixor
    //   758: iadd
    //   759: ixor
    //   760: iconst_0
    //   761: ior
    //   762: sipush #6146
    //   765: iand
    //   766: ldc_w '⧩ど㑩㟩'
    //   769: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   774: checkcast java/lang/StringBuilder
    //   777: goto -> 651
    //   780: pop2
    //   781: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   786: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   791: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   796: checkcast net/minecraft/class_1799
    //   799: bipush #80
    //   801: sipush #150
    //   804: sipush #230
    //   807: sipush #255
    //   810: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   815: checkcast pw
    //   818: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   823: checkcast hy
    //   826: putstatic hy.ypa : Lhy;
    //   829: ldc_w -1486939953
    //   832: ldc_w 4166819
    //   835: swap
    //   836: imul
    //   837: ldc_w -1495959603
    //   840: ixor
    //   841: ldc_w 'ﾡﾛ羢ﾞﾙ羚ﾠ'
    //   844: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   849: checkcast java/lang/StringBuilder
    //   852: goto -> 575
    //   855: swap
    //   856: ldc_w -2059033964
    //   859: dup
    //   860: swap
    //   861: ishr
    //   862: bipush #11
    //   864: ior
    //   865: sipush #1963
    //   868: iand
    //   869: dup2
    //   870: if_icmpge -> 372
    //   873: pop
    //   874: dup2
    //   875: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   880: dup
    //   881: ldc 65520
    //   883: iand
    //   884: iconst_4
    //   885: ishr
    //   886: swap
    //   887: bipush #12
    //   889: ishl
    //   890: ior
    //   891: sipush #243
    //   894: ixor
    //   895: dup
    //   896: ldc_w 61440
    //   899: iand
    //   900: bipush #12
    //   902: ishr
    //   903: swap
    //   904: iconst_4
    //   905: ishl
    //   906: ior
    //   907: bipush #71
    //   909: ixor
    //   910: dup
    //   911: ldc_w 63488
    //   914: iand
    //   915: bipush #11
    //   917: ishr
    //   918: swap
    //   919: iconst_5
    //   920: ishl
    //   921: ior
    //   922: i2c
    //   923: dup
    //   924: dup2_x2
    //   925: pop2
    //   926: dup2_x2
    //   927: dup2_x1
    //   928: pop2
    //   929: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   934: pop
    //   935: ldc_w 654975254
    //   938: ldc_w 1714264743
    //   941: dup
    //   942: ishr
    //   943: ixor
    //   944: ldc_w 667318818
    //   947: ixor
    //   948: iadd
    //   949: swap
    //   950: goto -> 855
    //   953: swap
    //   954: ldc_w 1735114650
    //   957: ldc_w -647812296
    //   960: dup2
    //   961: ixor
    //   962: ior
    //   963: imul
    //   964: ldc_w 60496865
    //   967: ixor
    //   968: dup2
    //   969: if_icmpge -> 345
    //   972: pop
    //   973: dup2
    //   974: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   979: dup
    //   980: ldc_w 65504
    //   983: iand
    //   984: iconst_5
    //   985: ishr
    //   986: swap
    //   987: bipush #11
    //   989: ishl
    //   990: ior
    //   991: sipush #245
    //   994: iadd
    //   995: bipush #120
    //   997: iadd
    //   998: sipush #230
    //   1001: iadd
    //   1002: dup
    //   1003: ldc_w 65408
    //   1006: iand
    //   1007: bipush #7
    //   1009: ishr
    //   1010: swap
    //   1011: bipush #9
    //   1013: ishl
    //   1014: ior
    //   1015: i2c
    //   1016: dup
    //   1017: dup2_x2
    //   1018: pop2
    //   1019: dup2_x2
    //   1020: dup2_x1
    //   1021: pop2
    //   1022: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1027: pop
    //   1028: ldc_w 449967770
    //   1031: dup
    //   1032: ior
    //   1033: iconst_1
    //   1034: ior
    //   1035: ldc_w 1159727361
    //   1038: iand
    //   1039: iadd
    //   1040: swap
    //   1041: goto -> 953
    //   1044: swap
    //   1045: ldc_w -1041015816
    //   1048: dup
    //   1049: ixor
    //   1050: bipush #15
    //   1052: ior
    //   1053: ldc_w 1403867727
    //   1056: iand
    //   1057: dup2
    //   1058: if_icmpge -> 780
    //   1061: pop
    //   1062: dup2
    //   1063: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1068: dup
    //   1069: ldc_w 65024
    //   1072: iand
    //   1073: bipush #9
    //   1075: ishr
    //   1076: swap
    //   1077: bipush #7
    //   1079: ishl
    //   1080: ior
    //   1081: dup
    //   1082: ldc_w 63488
    //   1085: iand
    //   1086: bipush #11
    //   1088: ishr
    //   1089: swap
    //   1090: iconst_5
    //   1091: ishl
    //   1092: ior
    //   1093: sipush #138
    //   1096: ixor
    //   1097: bipush #28
    //   1099: isub
    //   1100: sipush #173
    //   1103: iadd
    //   1104: i2c
    //   1105: dup
    //   1106: dup2_x2
    //   1107: pop2
    //   1108: dup2_x2
    //   1109: dup2_x1
    //   1110: pop2
    //   1111: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1116: pop
    //   1117: ldc_w 369813007
    //   1120: ldc_w -778588386
    //   1123: ior
    //   1124: ldc_w -677384418
    //   1127: ixor
    //   1128: iadd
    //   1129: swap
    //   1130: goto -> 1044
    //   1133: swap
    //   1134: ldc_w 1675347088
    //   1137: ldc_w -636654944
    //   1140: ior
    //   1141: ldc_w -69210444
    //   1144: ixor
    //   1145: dup2
    //   1146: if_icmpge -> 743
    //   1149: pop
    //   1150: dup2
    //   1151: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1156: bipush #97
    //   1158: ixor
    //   1159: bipush #117
    //   1161: iadd
    //   1162: dup
    //   1163: ldc_w 65528
    //   1166: iand
    //   1167: iconst_3
    //   1168: ishr
    //   1169: swap
    //   1170: bipush #13
    //   1172: ishl
    //   1173: ior
    //   1174: bipush #125
    //   1176: iadd
    //   1177: bipush #98
    //   1179: ixor
    //   1180: i2c
    //   1181: dup
    //   1182: dup2_x2
    //   1183: pop2
    //   1184: dup2_x2
    //   1185: dup2_x1
    //   1186: pop2
    //   1187: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1192: pop
    //   1193: ldc_w 452223845
    //   1196: ldc_w -717797149
    //   1199: ishl
    //   1200: iconst_1
    //   1201: ior
    //   1202: ldc_w 5530769
    //   1205: iand
    //   1206: iadd
    //   1207: swap
    //   1208: goto -> 1133
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 275
    //   3: ldc_w 2025033678
    //   6: ldc_w -1950168948
    //   9: goto -> 1183
    //   12: bipush #14
    //   14: goto -> 131
    //   17: ixor
    //   18: goto -> 213
    //   21: pop
    //   22: goto -> 401
    //   25: ior
    //   26: goto -> 601
    //   29: pop
    //   30: goto -> 119
    //   33: ldc_w 49152
    //   36: goto -> 475
    //   39: pop
    //   40: goto -> 281
    //   43: ldc_w 682503245
    //   46: goto -> 976
    //   49: ishl
    //   50: ior
    //   51: goto -> 980
    //   54: dup
    //   55: goto -> 186
    //   58: swap
    //   59: dup
    //   60: invokevirtual length : ()I
    //   63: swap
    //   64: dup_x2
    //   65: pop
    //   66: goto -> 872
    //   69: dup2_x2
    //   70: pop2
    //   71: dup2_x2
    //   72: dup2_x1
    //   73: pop2
    //   74: invokevirtual setCharAt : (IC)V
    //   77: goto -> 29
    //   80: goto -> 58
    //   83: iadd
    //   84: goto -> 327
    //   87: ixor
    //   88: goto -> 423
    //   91: iconst_0
    //   92: goto -> 159
    //   95: pop
    //   96: goto -> 579
    //   99: ixor
    //   100: goto -> 1075
    //   103: i2c
    //   104: goto -> 1273
    //   107: iadd
    //   108: goto -> 335
    //   111: ior
    //   112: goto -> 531
    //   115: iadd
    //   116: goto -> 573
    //   119: ldc_w 808536881
    //   122: goto -> 503
    //   125: ldc_w 1482691010
    //   128: goto -> 1225
    //   131: ishr
    //   132: swap
    //   133: iconst_2
    //   134: goto -> 1417
    //   137: ixor
    //   138: goto -> 609
    //   141: ldc_w 63488
    //   144: goto -> 499
    //   147: isub
    //   148: goto -> 1351
    //   151: pop
    //   152: goto -> 509
    //   155: ior
    //   156: goto -> 1441
    //   159: ior
    //   160: goto -> 1234
    //   163: aload_0
    //   164: aload #7
    //   166: aload #5
    //   168: aload #6
    //   170: ldc hy
    //   172: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   175: goto -> 1081
    //   178: ixor
    //   179: goto -> 339
    //   182: ishl
    //   183: goto -> 91
    //   186: dup2_x2
    //   187: pop2
    //   188: dup2_x2
    //   189: dup2_x1
    //   190: pop2
    //   191: invokevirtual setCharAt : (IC)V
    //   194: goto -> 972
    //   197: goto -> 260
    //   200: swap
    //   201: bipush #9
    //   203: ishl
    //   204: ior
    //   205: goto -> 383
    //   208: ldc 65520
    //   210: goto -> 1017
    //   213: swap
    //   214: aastore
    //   215: goto -> 1338
    //   218: iconst_2
    //   219: goto -> 1359
    //   222: ixor
    //   223: goto -> 389
    //   226: dup
    //   227: goto -> 412
    //   230: ior
    //   231: goto -> 862
    //   234: ishr
    //   235: swap
    //   236: bipush #11
    //   238: goto -> 49
    //   241: ishl
    //   242: ior
    //   243: goto -> 758
    //   246: i2c
    //   247: goto -> 226
    //   250: ldc_w 1659881238
    //   253: goto -> 495
    //   256: dup
    //   257: goto -> 1194
    //   260: swap
    //   261: dup
    //   262: invokevirtual length : ()I
    //   265: swap
    //   266: dup_x2
    //   267: pop
    //   268: goto -> 1405
    //   271: ior
    //   272: goto -> 103
    //   275: goto -> 1317
    //   278: goto -> 440
    //   281: dup2
    //   282: invokevirtual charAt : (I)C
    //   285: goto -> 521
    //   288: sipush #254
    //   291: goto -> 1431
    //   294: ldc_w 1647445758
    //   297: goto -> 99
    //   300: ixor
    //   301: goto -> 58
    //   304: isub
    //   305: goto -> 1096
    //   308: ishr
    //   309: swap
    //   310: bipush #12
    //   312: goto -> 795
    //   315: bipush #7
    //   317: ishr
    //   318: goto -> 200
    //   321: ldc_w 394305897
    //   324: goto -> 854
    //   327: dup
    //   328: goto -> 1211
    //   331: ixor
    //   332: goto -> 440
    //   335: dup
    //   336: goto -> 1263
    //   339: ldc_w 1647445758
    //   342: goto -> 1421
    //   345: ixor
    //   346: goto -> 605
    //   349: getstatic hy.zmm : [Ljava/lang/invoke/MethodHandle;
    //   352: iload #10
    //   354: goto -> 1267
    //   357: iand
    //   358: bipush #16
    //   360: goto -> 1372
    //   363: ldc_w 65472
    //   366: iand
    //   367: goto -> 1037
    //   370: dup2
    //   371: goto -> 1188
    //   374: iadd
    //   375: goto -> 1392
    //   378: bipush #111
    //   380: goto -> 107
    //   383: bipush #17
    //   385: ixor
    //   386: goto -> 1204
    //   389: ldc_w -1414742528
    //   392: goto -> 300
    //   395: ldc_w 1442567971
    //   398: goto -> 87
    //   401: ldc_w 613385217
    //   404: goto -> 3
    //   407: bipush #8
    //   409: goto -> 876
    //   412: dup2_x2
    //   413: pop2
    //   414: dup2_x2
    //   415: dup2_x1
    //   416: pop2
    //   417: invokevirtual setCharAt : (IC)V
    //   420: goto -> 21
    //   423: ldc_w 1442844248
    //   426: goto -> 613
    //   429: ishl
    //   430: goto -> 111
    //   433: dup
    //   434: ldc_w 65504
    //   437: goto -> 691
    //   440: swap
    //   441: dup
    //   442: invokevirtual length : ()I
    //   445: swap
    //   446: dup_x2
    //   447: pop
    //   448: goto -> 370
    //   451: bipush #39
    //   453: iadd
    //   454: goto -> 1331
    //   457: bipush #16
    //   459: goto -> 1300
    //   462: aload_0
    //   463: aload #7
    //   465: aload #5
    //   467: aload #6
    //   469: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   472: goto -> 1081
    //   475: iand
    //   476: goto -> 12
    //   479: ldc_w 1482691010
    //   482: goto -> 726
    //   485: ior
    //   486: goto -> 288
    //   489: ldc_w 320664775
    //   492: goto -> 784
    //   495: isub
    //   496: goto -> 730
    //   499: iand
    //   500: goto -> 961
    //   503: ldc_w 85950679
    //   506: goto -> 780
    //   509: dup2
    //   510: invokevirtual charAt : (I)C
    //   513: goto -> 750
    //   516: dup_x1
    //   517: iadd
    //   518: goto -> 222
    //   521: dup
    //   522: goto -> 586
    //   525: ldc_w 921160079
    //   528: goto -> 516
    //   531: bipush #115
    //   533: goto -> 345
    //   536: iadd
    //   537: goto -> 43
    //   540: iand
    //   541: goto -> 218
    //   544: ldc_w 2094651575
    //   547: goto -> 1288
    //   550: aload_0
    //   551: aload #7
    //   553: aload #5
    //   555: aload #6
    //   557: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   560: goto -> 1081
    //   563: isub
    //   564: goto -> 1355
    //   567: ldc_w 219646713
    //   570: goto -> 746
    //   573: ldc_w 682503245
    //   576: goto -> 880
    //   579: dup2
    //   580: invokevirtual charAt : (I)C
    //   583: goto -> 1163
    //   586: ldc_w 65408
    //   589: iand
    //   590: goto -> 315
    //   593: isub
    //   594: goto -> 395
    //   597: isub
    //   598: goto -> 799
    //   601: dup
    //   602: goto -> 33
    //   605: dup
    //   606: goto -> 208
    //   609: iadd
    //   610: goto -> 80
    //   613: iadd
    //   614: goto -> 617
    //   617: lookupswitch default -> 672, 167450742 -> 1306, 201791861 -> 462, 401117069 -> 462, 1351306707 -> 550, 1614058757 -> 163
    //   668: iand
    //   669: goto -> 754
    //   672: new java/lang/UnsupportedOperationException
    //   675: dup
    //   676: ldc_w 'Unsupported handle type!'
    //   679: invokespecial <init> : (Ljava/lang/String;)V
    //   682: athrow
    //   683: ixor
    //   684: goto -> 1217
    //   687: iadd
    //   688: goto -> 197
    //   691: iand
    //   692: iconst_5
    //   693: goto -> 234
    //   696: ldc_w 75206735
    //   699: goto -> 147
    //   702: ixor
    //   703: goto -> 1277
    //   706: ldc_w 1344573824
    //   709: goto -> 716
    //   712: ior
    //   713: goto -> 1447
    //   716: ixor
    //   717: goto -> 544
    //   720: ldc_w 1856487410
    //   723: goto -> 987
    //   726: iadd
    //   727: goto -> 1177
    //   730: ldc_w 338012075
    //   733: goto -> 821
    //   736: iconst_1
    //   737: ior
    //   738: goto -> 1102
    //   741: iconst_2
    //   742: ishr
    //   743: goto -> 1252
    //   746: isub
    //   747: goto -> 764
    //   750: dup
    //   751: goto -> 363
    //   754: iadd
    //   755: goto -> 278
    //   758: bipush #40
    //   760: isub
    //   761: goto -> 433
    //   764: ldc_w 239046342
    //   767: goto -> 115
    //   770: astore_0
    //   771: new java/lang/invoke/MutableCallSite
    //   774: dup
    //   775: aload_0
    //   776: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   779: areturn
    //   780: imul
    //   781: goto -> 966
    //   784: ixor
    //   785: goto -> 916
    //   788: ldc_w 65532
    //   791: iand
    //   792: goto -> 741
    //   795: ishl
    //   796: goto -> 712
    //   799: ldc_w 239046342
    //   802: goto -> 536
    //   805: ldc_w 528921313
    //   808: goto -> 841
    //   811: ldc_w 1279970597
    //   814: goto -> 593
    //   817: ixor
    //   818: goto -> 805
    //   821: isub
    //   822: goto -> 811
    //   825: ldc_w 682184508
    //   828: goto -> 696
    //   831: ior
    //   832: goto -> 1091
    //   835: if_icmpge -> 1109
    //   838: goto -> 95
    //   841: isub
    //   842: goto -> 125
    //   845: bipush #7
    //   847: goto -> 1398
    //   850: pop
    //   851: goto -> 1043
    //   854: iadd
    //   855: goto -> 720
    //   858: ishl
    //   859: goto -> 271
    //   862: sipush #236
    //   865: goto -> 83
    //   868: dup
    //   869: goto -> 141
    //   872: dup2
    //   873: goto -> 835
    //   876: iadd
    //   877: goto -> 1027
    //   880: ixor
    //   881: goto -> 489
    //   884: dup
    //   885: iconst_0
    //   886: goto -> 357
    //   889: swap
    //   890: bipush #10
    //   892: ishl
    //   893: goto -> 485
    //   896: pop2
    //   897: invokevirtual toString : ()Ljava/lang/String;
    //   900: iconst_0
    //   901: ldc hy
    //   903: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   906: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   909: astore #7
    //   911: iload #4
    //   913: goto -> 1282
    //   916: ldc_w 528921313
    //   919: goto -> 1259
    //   922: dup
    //   923: ifnonnull -> 1081
    //   926: goto -> 850
    //   929: bipush #19
    //   931: goto -> 304
    //   934: pop2
    //   935: invokevirtual toString : ()Ljava/lang/String;
    //   938: astore #5
    //   940: aload_3
    //   941: iconst_2
    //   942: aaload
    //   943: checkcast java/lang/String
    //   946: new java/lang/StringBuilder
    //   949: dup
    //   950: dup2_x1
    //   951: pop2
    //   952: invokespecial <init> : (Ljava/lang/String;)V
    //   955: ldc_w 1717808640
    //   958: goto -> 525
    //   961: bipush #11
    //   963: goto -> 1345
    //   966: ldc_w 787326502
    //   969: goto -> 137
    //   972: pop
    //   973: goto -> 825
    //   976: ixor
    //   977: goto -> 1021
    //   980: sipush #163
    //   983: iadd
    //   984: goto -> 246
    //   987: ixor
    //   988: goto -> 250
    //   991: ishr
    //   992: swap
    //   993: iconst_5
    //   994: goto -> 241
    //   997: if_icmpge -> 896
    //   1000: goto -> 39
    //   1003: iand
    //   1004: goto -> 457
    //   1007: isub
    //   1008: goto -> 567
    //   1011: ldc_w 219646713
    //   1014: goto -> 597
    //   1017: iand
    //   1018: goto -> 1296
    //   1021: ldc_w 320664775
    //   1024: goto -> 817
    //   1027: sipush #154
    //   1030: goto -> 1378
    //   1033: isub
    //   1034: goto -> 929
    //   1037: bipush #6
    //   1039: ishr
    //   1040: goto -> 889
    //   1043: aload_3
    //   1044: iconst_0
    //   1045: aaload
    //   1046: checkcast java/lang/Integer
    //   1049: invokevirtual intValue : ()I
    //   1052: istore #4
    //   1054: aload_3
    //   1055: iconst_1
    //   1056: aaload
    //   1057: checkcast java/lang/String
    //   1060: new java/lang/StringBuilder
    //   1063: dup
    //   1064: dup2_x1
    //   1065: pop2
    //   1066: invokespecial <init> : (Ljava/lang/String;)V
    //   1069: ldc_w -1799486227
    //   1072: goto -> 256
    //   1075: ldc_w 754509136
    //   1078: goto -> 683
    //   1081: dup
    //   1082: getstatic hy.zmm : [Ljava/lang/invoke/MethodHandle;
    //   1085: swap
    //   1086: iload #10
    //   1088: goto -> 1198
    //   1091: bipush #18
    //   1093: goto -> 1033
    //   1096: sipush #201
    //   1099: goto -> 374
    //   1102: ldc_w -651740999
    //   1105: iand
    //   1106: goto -> 687
    //   1109: pop2
    //   1110: invokevirtual toString : ()Ljava/lang/String;
    //   1113: ldc hy
    //   1115: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1118: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1121: astore #6
    //   1123: aload_3
    //   1124: iconst_3
    //   1125: aaload
    //   1126: checkcast java/lang/String
    //   1129: new java/lang/StringBuilder
    //   1132: dup
    //   1133: dup2_x1
    //   1134: pop2
    //   1135: invokespecial <init> : (Ljava/lang/String;)V
    //   1138: ldc_w 1634017328
    //   1141: goto -> 1435
    //   1144: iand
    //   1145: bipush #11
    //   1147: goto -> 991
    //   1150: ldc_w 29360401
    //   1153: goto -> 668
    //   1156: sipush #239
    //   1159: iadd
    //   1160: goto -> 884
    //   1163: dup
    //   1164: goto -> 788
    //   1167: iand
    //   1168: goto -> 260
    //   1171: ldc_w 1474577257
    //   1174: goto -> 331
    //   1177: ldc_w 946326113
    //   1180: goto -> 178
    //   1183: isub
    //   1184: iand
    //   1185: goto -> 736
    //   1188: if_icmpge -> 934
    //   1191: goto -> 151
    //   1194: imul
    //   1195: goto -> 1171
    //   1198: ldc_w 595554880
    //   1201: goto -> 1007
    //   1204: sipush #160
    //   1207: isub
    //   1208: goto -> 1156
    //   1211: ldc_w 65408
    //   1214: goto -> 1292
    //   1217: aaload
    //   1218: goto -> 922
    //   1221: ixor
    //   1222: goto -> 868
    //   1225: iadd
    //   1226: goto -> 1425
    //   1229: ishl
    //   1230: ior
    //   1231: goto -> 451
    //   1234: ldc_w 276844614
    //   1237: goto -> 1167
    //   1240: ishl
    //   1241: goto -> 831
    //   1244: ixor
    //   1245: goto -> 294
    //   1248: ior
    //   1249: goto -> 1150
    //   1252: swap
    //   1253: bipush #14
    //   1255: ishl
    //   1256: goto -> 25
    //   1259: isub
    //   1260: goto -> 479
    //   1263: iconst_0
    //   1264: goto -> 1003
    //   1267: ldc_w 595554880
    //   1270: goto -> 1388
    //   1273: dup
    //   1274: goto -> 69
    //   1277: bipush #30
    //   1279: goto -> 1221
    //   1282: ldc_w 1752748597
    //   1285: goto -> 1413
    //   1288: isub
    //   1289: goto -> 321
    //   1292: iand
    //   1293: goto -> 845
    //   1296: iconst_4
    //   1297: goto -> 308
    //   1300: ishr
    //   1301: swap
    //   1302: iconst_0
    //   1303: goto -> 1409
    //   1306: aload_0
    //   1307: aload #7
    //   1309: aload #6
    //   1311: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1314: goto -> 1081
    //   1317: aload_3
    //   1318: iconst_4
    //   1319: aaload
    //   1320: checkcast java/lang/Integer
    //   1323: invokevirtual intValue : ()I
    //   1326: istore #10
    //   1328: goto -> 349
    //   1331: dup
    //   1332: ldc_w 63488
    //   1335: goto -> 1144
    //   1338: aload_2
    //   1339: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1342: goto -> 770
    //   1345: ishr
    //   1346: swap
    //   1347: iconst_5
    //   1348: goto -> 858
    //   1351: iconst_1
    //   1352: goto -> 1248
    //   1355: dup
    //   1356: goto -> 1382
    //   1359: ishr
    //   1360: swap
    //   1361: bipush #14
    //   1363: goto -> 1240
    //   1366: ldc_w 754509136
    //   1369: goto -> 17
    //   1372: ishr
    //   1373: swap
    //   1374: iconst_0
    //   1375: goto -> 1229
    //   1378: ixor
    //   1379: goto -> 378
    //   1382: ldc_w 65532
    //   1385: goto -> 540
    //   1388: isub
    //   1389: goto -> 1011
    //   1392: sipush #157
    //   1395: goto -> 702
    //   1398: ishr
    //   1399: swap
    //   1400: bipush #9
    //   1402: goto -> 429
    //   1405: dup2
    //   1406: goto -> 997
    //   1409: ishl
    //   1410: goto -> 230
    //   1413: isub
    //   1414: goto -> 706
    //   1417: ishl
    //   1418: goto -> 155
    //   1421: ixor
    //   1422: goto -> 1366
    //   1425: ldc_w 946326113
    //   1428: goto -> 1244
    //   1431: isub
    //   1432: goto -> 407
    //   1435: ldc_w -2052559040
    //   1438: goto -> 182
    //   1441: sipush #219
    //   1444: goto -> 563
    //   1447: i2c
    //   1448: goto -> 54
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 540
    //   3: isub
    //   4: goto -> 840
    //   7: isub
    //   8: goto -> 549
    //   11: ldc_w 1052845860
    //   14: goto -> 1112
    //   17: dup
    //   18: goto -> 660
    //   21: ishl
    //   22: goto -> 876
    //   25: isub
    //   26: goto -> 598
    //   29: ldc_w 885129452
    //   32: goto -> 559
    //   35: ior
    //   36: goto -> 150
    //   39: iadd
    //   40: goto -> 934
    //   43: astore_0
    //   44: new java/lang/invoke/MutableCallSite
    //   47: dup
    //   48: aload_0
    //   49: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   52: areturn
    //   53: dup
    //   54: goto -> 1406
    //   57: ishr
    //   58: swap
    //   59: bipush #9
    //   61: goto -> 1191
    //   64: pop
    //   65: goto -> 358
    //   68: ishr
    //   69: swap
    //   70: bipush #14
    //   72: goto -> 194
    //   75: ishl
    //   76: ior
    //   77: goto -> 168
    //   80: ixor
    //   81: goto -> 502
    //   84: iand
    //   85: goto -> 820
    //   88: isub
    //   89: goto -> 1201
    //   92: sipush #234
    //   95: goto -> 474
    //   98: ldc_w 175184507
    //   101: goto -> 792
    //   104: dup
    //   105: dup2_x2
    //   106: pop2
    //   107: dup2_x2
    //   108: dup2_x1
    //   109: pop2
    //   110: invokevirtual setCharAt : (IC)V
    //   113: goto -> 1152
    //   116: isub
    //   117: goto -> 796
    //   120: isub
    //   121: goto -> 17
    //   124: swap
    //   125: dup
    //   126: invokevirtual length : ()I
    //   129: swap
    //   130: dup_x2
    //   131: pop
    //   132: goto -> 656
    //   135: iand
    //   136: goto -> 178
    //   139: dup
    //   140: ldc_w 65472
    //   143: goto -> 718
    //   146: isub
    //   147: goto -> 1040
    //   150: ldc_w 1336823812
    //   153: goto -> 198
    //   156: iand
    //   157: bipush #6
    //   159: goto -> 1062
    //   162: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   165: goto -> 1095
    //   168: bipush #13
    //   170: iadd
    //   171: goto -> 747
    //   174: iadd
    //   175: goto -> 183
    //   178: bipush #9
    //   180: goto -> 439
    //   183: i2c
    //   184: goto -> 104
    //   187: sipush #190
    //   190: ixor
    //   191: goto -> 768
    //   194: ishl
    //   195: goto -> 775
    //   198: iand
    //   199: goto -> 670
    //   202: iadd
    //   203: goto -> 320
    //   206: dup2
    //   207: invokevirtual charAt : (I)C
    //   210: goto -> 622
    //   213: iand
    //   214: goto -> 1279
    //   217: dup
    //   218: swap
    //   219: iushr
    //   220: goto -> 581
    //   223: iand
    //   224: iconst_1
    //   225: goto -> 779
    //   228: ldc_w 1312742024
    //   231: goto -> 1218
    //   234: pop
    //   235: goto -> 1337
    //   238: iadd
    //   239: goto -> 1354
    //   242: ldc_w 715248081
    //   245: goto -> 341
    //   248: new java/lang/UnsupportedOperationException
    //   251: dup
    //   252: ldc_w 'Unsupported handle type!'
    //   255: invokespecial <init> : (Ljava/lang/String;)V
    //   258: athrow
    //   259: iadd
    //   260: goto -> 1103
    //   263: ldc_w -1095986738
    //   266: iushr
    //   267: goto -> 699
    //   270: ixor
    //   271: goto -> 274
    //   274: lookupswitch default -> 248, 520379018 -> 478, 1890399390 -> 834, 1993505264 -> 376, 2020672879 -> 162
    //   316: isub
    //   317: goto -> 729
    //   320: ldc_w 1288405524
    //   323: goto -> 1023
    //   326: iadd
    //   327: goto -> 938
    //   330: dup
    //   331: ldc_w 65532
    //   334: goto -> 977
    //   337: iadd
    //   338: goto -> 971
    //   341: isub
    //   342: goto -> 29
    //   345: ldc_w 2128940476
    //   348: goto -> 116
    //   351: sipush #224
    //   354: ixor
    //   355: goto -> 330
    //   358: dup2
    //   359: invokevirtual charAt : (I)C
    //   362: goto -> 351
    //   365: isub
    //   366: ior
    //   367: goto -> 1259
    //   370: ldc_w 506262612
    //   373: goto -> 316
    //   376: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   379: goto -> 1095
    //   382: iadd
    //   383: goto -> 242
    //   386: ior
    //   387: goto -> 724
    //   390: iadd
    //   391: goto -> 1383
    //   394: getstatic hy.zmm : [Ljava/lang/invoke/MethodHandle;
    //   397: iload #10
    //   399: goto -> 98
    //   402: dup
    //   403: dup2_x2
    //   404: pop2
    //   405: dup2_x2
    //   406: dup2_x1
    //   407: pop2
    //   408: invokevirtual setCharAt : (IC)V
    //   411: goto -> 610
    //   414: iand
    //   415: goto -> 326
    //   418: ixor
    //   419: goto -> 124
    //   422: dup
    //   423: getstatic hy.zmm : [Ljava/lang/invoke/MethodHandle;
    //   426: swap
    //   427: iload #10
    //   429: goto -> 456
    //   432: iand
    //   433: goto -> 1264
    //   436: goto -> 124
    //   439: ishr
    //   440: swap
    //   441: bipush #7
    //   443: goto -> 941
    //   446: isub
    //   447: goto -> 370
    //   450: sipush #235
    //   453: goto -> 174
    //   456: ldc_w 175184507
    //   459: goto -> 146
    //   462: ldc_w 1654854654
    //   465: goto -> 1148
    //   468: if_icmpge -> 1222
    //   471: goto -> 922
    //   474: iadd
    //   475: goto -> 786
    //   478: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   481: goto -> 1095
    //   484: ldc 65520
    //   486: goto -> 432
    //   489: ldc_w -1616358171
    //   492: goto -> 569
    //   495: dup2
    //   496: invokevirtual charAt : (I)C
    //   499: goto -> 527
    //   502: iadd
    //   503: goto -> 1397
    //   506: iconst_0
    //   507: istore #11
    //   509: aload_3
    //   510: iconst_4
    //   511: aaload
    //   512: checkcast java/lang/Integer
    //   515: invokevirtual intValue : ()I
    //   518: istore #10
    //   520: goto -> 394
    //   523: dup
    //   524: goto -> 1340
    //   527: sipush #225
    //   530: ixor
    //   531: goto -> 648
    //   534: ldc_w 607364652
    //   537: goto -> 614
    //   540: goto -> 506
    //   543: ldc_w -91630658
    //   546: goto -> 825
    //   549: ldc_w 1052845860
    //   552: goto -> 945
    //   555: iadd
    //   556: goto -> 629
    //   559: iadd
    //   560: goto -> 462
    //   563: ldc_w -1754089534
    //   566: goto -> 949
    //   569: ixor
    //   570: goto -> 707
    //   573: iadd
    //   574: goto -> 92
    //   577: isub
    //   578: goto -> 1050
    //   581: iconst_1
    //   582: goto -> 810
    //   585: ldc_w 1210834947
    //   588: ishl
    //   589: goto -> 802
    //   592: ldc_w 65528
    //   595: goto -> 213
    //   598: ldc_w 1498112532
    //   601: goto -> 1393
    //   604: ldc_w -671154217
    //   607: goto -> 80
    //   610: pop
    //   611: goto -> 1324
    //   614: isub
    //   615: goto -> 1017
    //   618: iconst_0
    //   619: goto -> 35
    //   622: sipush #149
    //   625: isub
    //   626: goto -> 688
    //   629: ldc_w 424084918
    //   632: goto -> 270
    //   635: sipush #147
    //   638: ixor
    //   639: goto -> 187
    //   642: sipush #161
    //   645: goto -> 1251
    //   648: dup
    //   649: goto -> 484
    //   652: iadd
    //   653: goto -> 436
    //   656: dup2
    //   657: goto -> 1073
    //   660: ldc_w 65024
    //   663: goto -> 135
    //   666: iadd
    //   667: goto -> 735
    //   670: swap
    //   671: dup
    //   672: invokevirtual length : ()I
    //   675: swap
    //   676: dup_x2
    //   677: pop
    //   678: goto -> 1128
    //   681: ishr
    //   682: swap
    //   683: bipush #13
    //   685: goto -> 926
    //   688: dup
    //   689: goto -> 592
    //   692: ldc_w 20973569
    //   695: iand
    //   696: goto -> 652
    //   699: iadd
    //   700: goto -> 489
    //   703: ior
    //   704: goto -> 1287
    //   707: swap
    //   708: dup
    //   709: invokevirtual length : ()I
    //   712: swap
    //   713: dup_x2
    //   714: pop
    //   715: goto -> 1132
    //   718: iand
    //   719: bipush #6
    //   721: goto -> 1033
    //   724: bipush #111
    //   726: goto -> 573
    //   729: ldc_w 1498112532
    //   732: goto -> 1350
    //   735: ldc_w 408551171
    //   738: goto -> 390
    //   741: ldc_w 1748903266
    //   744: goto -> 856
    //   747: i2c
    //   748: goto -> 844
    //   751: ior
    //   752: goto -> 759
    //   755: ior
    //   756: goto -> 523
    //   759: bipush #120
    //   761: goto -> 930
    //   764: pop
    //   765: goto -> 206
    //   768: sipush #251
    //   771: isub
    //   772: goto -> 139
    //   775: ior
    //   776: goto -> 1274
    //   779: ishr
    //   780: swap
    //   781: bipush #15
    //   783: goto -> 1136
    //   786: sipush #249
    //   789: goto -> 337
    //   792: isub
    //   793: goto -> 534
    //   796: ldc_w 884231024
    //   799: goto -> 806
    //   802: iushr
    //   803: goto -> 618
    //   806: iadd
    //   807: goto -> 1179
    //   810: ior
    //   811: goto -> 1160
    //   814: if_icmpge -> 886
    //   817: goto -> 764
    //   820: bipush #7
    //   822: goto -> 57
    //   825: ldc_w 1851366912
    //   828: ldc_w 2040482822
    //   831: goto -> 365
    //   834: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   837: goto -> 1095
    //   840: i2c
    //   841: goto -> 402
    //   844: dup
    //   845: dup2_x2
    //   846: pop2
    //   847: dup2_x2
    //   848: dup2_x1
    //   849: pop2
    //   850: invokevirtual setCharAt : (IC)V
    //   853: goto -> 1346
    //   856: iadd
    //   857: goto -> 345
    //   860: ishr
    //   861: swap
    //   862: bipush #14
    //   864: goto -> 1084
    //   867: bipush #15
    //   869: goto -> 1367
    //   872: ishl
    //   873: goto -> 751
    //   876: ior
    //   877: goto -> 642
    //   880: ldc_w 65408
    //   883: goto -> 84
    //   886: pop2
    //   887: invokevirtual toString : ()Ljava/lang/String;
    //   890: iconst_0
    //   891: ldc hy
    //   893: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   896: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   899: astore #6
    //   901: aload_3
    //   902: iconst_3
    //   903: aaload
    //   904: checkcast java/lang/String
    //   907: new java/lang/StringBuilder
    //   910: dup
    //   911: dup2_x1
    //   912: pop2
    //   913: invokespecial <init> : (Ljava/lang/String;)V
    //   916: ldc_w -1483129333
    //   919: goto -> 958
    //   922: pop
    //   923: goto -> 495
    //   926: ishl
    //   927: goto -> 755
    //   930: iadd
    //   931: goto -> 1206
    //   934: dup
    //   935: goto -> 880
    //   938: goto -> 670
    //   941: ishl
    //   942: goto -> 386
    //   945: ixor
    //   946: goto -> 228
    //   949: ldc_w -693182634
    //   952: goto -> 1108
    //   955: goto -> 1141
    //   958: ldc_w 2143917594
    //   961: goto -> 585
    //   964: dup
    //   965: ifnonnull -> 1095
    //   968: goto -> 234
    //   971: sipush #185
    //   974: goto -> 1156
    //   977: iand
    //   978: iconst_2
    //   979: goto -> 860
    //   982: iand
    //   983: goto -> 1069
    //   986: pop2
    //   987: invokevirtual toString : ()Ljava/lang/String;
    //   990: astore #5
    //   992: aload_3
    //   993: iconst_2
    //   994: aaload
    //   995: checkcast java/lang/String
    //   998: new java/lang/StringBuilder
    //   1001: dup
    //   1002: dup2_x1
    //   1003: pop2
    //   1004: invokespecial <init> : (Ljava/lang/String;)V
    //   1007: ldc_w -1616392776
    //   1010: goto -> 1166
    //   1013: isub
    //   1014: goto -> 1400
    //   1017: ldc_w 783164346
    //   1020: goto -> 666
    //   1023: isub
    //   1024: goto -> 11
    //   1027: ldc_w 1534842508
    //   1030: goto -> 577
    //   1033: ishr
    //   1034: swap
    //   1035: bipush #10
    //   1037: goto -> 75
    //   1040: ldc_w 607364652
    //   1043: goto -> 1013
    //   1046: iadd
    //   1047: goto -> 1283
    //   1050: ldc_w 1840604480
    //   1053: goto -> 555
    //   1056: nop
    //   1057: nop
    //   1058: nop
    //   1059: nop
    //   1060: nop
    //   1061: athrow
    //   1062: ishr
    //   1063: swap
    //   1064: bipush #10
    //   1066: goto -> 1079
    //   1069: iconst_2
    //   1070: goto -> 68
    //   1073: if_icmpge -> 986
    //   1076: goto -> 64
    //   1079: ishl
    //   1080: ior
    //   1081: goto -> 635
    //   1084: ishl
    //   1085: ior
    //   1086: goto -> 1172
    //   1089: ldc_w 1526291663
    //   1092: goto -> 259
    //   1095: iload #11
    //   1097: ifeq -> 422
    //   1100: goto -> 955
    //   1103: swap
    //   1104: aastore
    //   1105: goto -> 1141
    //   1108: ior
    //   1109: goto -> 604
    //   1112: ixor
    //   1113: goto -> 1373
    //   1116: bipush #60
    //   1118: iadd
    //   1119: goto -> 1330
    //   1122: ldc_w 506262612
    //   1125: goto -> 25
    //   1128: dup2
    //   1129: goto -> 468
    //   1132: dup2
    //   1133: goto -> 814
    //   1136: ishl
    //   1137: ior
    //   1138: goto -> 1116
    //   1141: aload_2
    //   1142: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1145: goto -> 43
    //   1148: isub
    //   1149: goto -> 1027
    //   1152: pop
    //   1153: goto -> 563
    //   1156: isub
    //   1157: goto -> 450
    //   1160: ldc_w -1701441487
    //   1163: goto -> 414
    //   1166: ldc_w 566972416
    //   1169: goto -> 263
    //   1172: dup
    //   1173: ldc_w 65534
    //   1176: goto -> 223
    //   1179: ldc_w 644784535
    //   1182: goto -> 382
    //   1185: ldc_w -1770658622
    //   1188: goto -> 1379
    //   1191: ishl
    //   1192: goto -> 703
    //   1195: sipush #176
    //   1198: goto -> 3
    //   1201: bipush #121
    //   1203: goto -> 1389
    //   1206: sipush #174
    //   1209: goto -> 39
    //   1212: ldc_w 1266029543
    //   1215: goto -> 418
    //   1218: isub
    //   1219: goto -> 1122
    //   1222: pop2
    //   1223: invokevirtual toString : ()Ljava/lang/String;
    //   1226: ldc hy
    //   1228: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1231: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1234: invokevirtual returnType : ()Ljava/lang/Class;
    //   1237: astore #7
    //   1239: aload_0
    //   1240: aload #6
    //   1242: aload #5
    //   1244: aload #7
    //   1246: iload #4
    //   1248: goto -> 741
    //   1251: ixor
    //   1252: goto -> 1195
    //   1255: iand
    //   1256: goto -> 867
    //   1259: iconst_1
    //   1260: ior
    //   1261: goto -> 692
    //   1264: iconst_4
    //   1265: goto -> 1360
    //   1268: ldc_w 1526291663
    //   1271: goto -> 1046
    //   1274: bipush #52
    //   1276: goto -> 120
    //   1279: iconst_3
    //   1280: goto -> 681
    //   1283: aaload
    //   1284: goto -> 964
    //   1287: bipush #68
    //   1289: goto -> 88
    //   1292: aload_3
    //   1293: iconst_0
    //   1294: aaload
    //   1295: checkcast java/lang/Integer
    //   1298: invokevirtual intValue : ()I
    //   1301: istore #4
    //   1303: aload_3
    //   1304: iconst_1
    //   1305: aaload
    //   1306: checkcast java/lang/String
    //   1309: new java/lang/StringBuilder
    //   1312: dup
    //   1313: dup2_x1
    //   1314: pop2
    //   1315: invokespecial <init> : (Ljava/lang/String;)V
    //   1318: ldc_w -586942683
    //   1321: goto -> 1185
    //   1324: ldc_w 1677162359
    //   1327: goto -> 217
    //   1330: dup
    //   1331: ldc_w 65472
    //   1334: goto -> 156
    //   1337: goto -> 1292
    //   1340: ldc_w 65532
    //   1343: goto -> 982
    //   1346: pop
    //   1347: goto -> 543
    //   1350: ixor
    //   1351: goto -> 1089
    //   1354: ldc_w 408551171
    //   1357: goto -> 202
    //   1360: ishr
    //   1361: swap
    //   1362: bipush #12
    //   1364: goto -> 872
    //   1367: ishr
    //   1368: swap
    //   1369: iconst_1
    //   1370: goto -> 21
    //   1373: ldc_w 1312742024
    //   1376: goto -> 446
    //   1379: ixor
    //   1380: goto -> 1212
    //   1383: ldc_w 1288405524
    //   1386: goto -> 7
    //   1389: ixor
    //   1390: goto -> 53
    //   1393: ixor
    //   1394: goto -> 1268
    //   1397: goto -> 707
    //   1400: ldc_w 783164346
    //   1403: goto -> 238
    //   1406: ldc 32768
    //   1408: goto -> 1255
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\hy.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */