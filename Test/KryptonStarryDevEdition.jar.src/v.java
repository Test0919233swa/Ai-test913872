import java.awt.image.BufferedImage;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import net.minecraft.class_1011;
import net.minecraft.class_1044;
import net.minecraft.class_2960;

public class v extends usf {
  public static class_2960 tm;
  
  public static boolean ow;
  
  public dc bki;
  
  public dc y;
  
  public dc jv;
  
  public dc id;
  
  public gr mxj;
  
  public gr if;
  
  public List zgr;
  
  public boolean ss;
  
  public static final MethodHandle[] mvz;
  
  public v() {
    // Byte code:
    //   0: goto -> 603
    //   3: iload_1
    //   4: ldc 355655452
    //   6: isub
    //   7: ldc 376536588
    //   9: isub
    //   10: ldc 1762665752
    //   12: iadd
    //   13: ldc 1714700249
    //   15: isub
    //   16: ldc 1866407566
    //   18: ixor
    //   19: ldc 263684470
    //   21: iadd
    //   22: lookupswitch default -> 735, -1216539961 -> 735, 2024444539 -> 1586
    //   48: swap
    //   49: ldc -550274464
    //   51: ldc -572247730
    //   53: isub
    //   54: bipush #32
    //   56: ior
    //   57: ldc 1711276576
    //   59: iand
    //   60: dup2
    //   61: if_icmpge -> 472
    //   64: pop
    //   65: dup2
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   71: sipush #240
    //   74: iadd
    //   75: dup
    //   76: ldc 49152
    //   78: iand
    //   79: bipush #14
    //   81: ishr
    //   82: swap
    //   83: iconst_2
    //   84: ishl
    //   85: ior
    //   86: bipush #43
    //   88: isub
    //   89: dup
    //   90: iconst_0
    //   91: iand
    //   92: bipush #16
    //   94: ishr
    //   95: swap
    //   96: iconst_0
    //   97: ishl
    //   98: ior
    //   99: sipush #139
    //   102: isub
    //   103: i2c
    //   104: dup
    //   105: dup2_x2
    //   106: pop2
    //   107: dup2_x2
    //   108: dup2_x1
    //   109: pop2
    //   110: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   115: pop
    //   116: ldc 2034105078
    //   118: ldc 1729003764
    //   120: ishr
    //   121: iconst_0
    //   122: ior
    //   123: ldc -2103865299
    //   125: iand
    //   126: iadd
    //   127: swap
    //   128: goto -> 2025
    //   131: swap
    //   132: ldc 578742905
    //   134: dup
    //   135: ishr
    //   136: bipush #48
    //   138: ixor
    //   139: dup2
    //   140: if_icmpge -> 983
    //   143: pop
    //   144: dup2
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   150: dup
    //   151: ldc 49152
    //   153: iand
    //   154: bipush #14
    //   156: ishr
    //   157: swap
    //   158: iconst_2
    //   159: ishl
    //   160: ior
    //   161: dup
    //   162: ldc 65472
    //   164: iand
    //   165: bipush #6
    //   167: ishr
    //   168: swap
    //   169: bipush #10
    //   171: ishl
    //   172: ior
    //   173: dup
    //   174: ldc 32768
    //   176: iand
    //   177: bipush #15
    //   179: ishr
    //   180: swap
    //   181: iconst_1
    //   182: ishl
    //   183: ior
    //   184: bipush #92
    //   186: iadd
    //   187: dup
    //   188: ldc 65408
    //   190: iand
    //   191: bipush #7
    //   193: ishr
    //   194: swap
    //   195: bipush #9
    //   197: ishl
    //   198: ior
    //   199: i2c
    //   200: dup
    //   201: dup2_x2
    //   202: pop2
    //   203: dup2_x2
    //   204: dup2_x1
    //   205: pop2
    //   206: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   211: pop
    //   212: ldc -374316930
    //   214: ldc -505535478
    //   216: iushr
    //   217: iconst_1
    //   218: ior
    //   219: ldc -1811902299
    //   221: iand
    //   222: iadd
    //   223: swap
    //   224: goto -> 1811
    //   227: swap
    //   228: ldc -414828509
    //   230: ldc 1505475925
    //   232: ior
    //   233: iconst_2
    //   234: ior
    //   235: sipush #163
    //   238: iand
    //   239: dup2
    //   240: if_icmpge -> 1980
    //   243: pop
    //   244: dup2
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   250: dup
    //   251: ldc 65520
    //   253: iand
    //   254: iconst_4
    //   255: ishr
    //   256: swap
    //   257: bipush #12
    //   259: ishl
    //   260: ior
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
    //   273: ldc 65408
    //   275: iand
    //   276: bipush #7
    //   278: ishr
    //   279: swap
    //   280: bipush #9
    //   282: ishl
    //   283: ior
    //   284: sipush #199
    //   287: isub
    //   288: sipush #226
    //   291: iadd
    //   292: i2c
    //   293: dup
    //   294: dup2_x2
    //   295: pop2
    //   296: dup2_x2
    //   297: dup2_x1
    //   298: pop2
    //   299: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   304: pop
    //   305: ldc -1126455587
    //   307: dup
    //   308: ixor
    //   309: iconst_1
    //   310: ior
    //   311: ldc -1824850103
    //   313: iand
    //   314: iadd
    //   315: swap
    //   316: goto -> 227
    //   319: ldc 1330976150
    //   321: ldc -1615227076
    //   323: isub
    //   324: ldc -792723072
    //   326: ior
    //   327: ldc -238614580
    //   329: iand
    //   330: istore_1
    //   331: goto -> 3
    //   334: iload_1
    //   335: ldc 76098200
    //   337: ixor
    //   338: ldc 666448910
    //   340: iadd
    //   341: ldc 1287295185
    //   343: isub
    //   344: ldc 1897615469
    //   346: ixor
    //   347: ldc 1854102855
    //   349: iadd
    //   350: ldc 1936756512
    //   352: isub
    //   353: lookupswitch default -> 48, -1648596539 -> 1130, 347208402 -> 48, 1284324194 -> 647
    //   388: swap
    //   389: ldc 1373425353
    //   391: ldc -1469778207
    //   393: iand
    //   394: bipush #8
    //   396: ior
    //   397: ldc -879615698
    //   399: iand
    //   400: dup2
    //   401: if_icmpge -> 1281
    //   404: pop
    //   405: dup2
    //   406: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   411: sipush #220
    //   414: isub
    //   415: dup
    //   416: ldc 64512
    //   418: iand
    //   419: bipush #10
    //   421: ishr
    //   422: swap
    //   423: bipush #6
    //   425: ishl
    //   426: ior
    //   427: dup
    //   428: ldc 32768
    //   430: iand
    //   431: bipush #15
    //   433: ishr
    //   434: swap
    //   435: iconst_1
    //   436: ishl
    //   437: ior
    //   438: bipush #87
    //   440: ixor
    //   441: bipush #126
    //   443: ixor
    //   444: i2c
    //   445: dup
    //   446: dup2_x2
    //   447: pop2
    //   448: dup2_x2
    //   449: dup2_x1
    //   450: pop2
    //   451: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   456: pop
    //   457: ldc -1565892792
    //   459: ldc -71980459
    //   461: ixor
    //   462: iconst_0
    //   463: ior
    //   464: ldc 574620323
    //   466: iand
    //   467: iadd
    //   468: swap
    //   469: goto -> 388
    //   472: ldc 827374150
    //   474: dup
    //   475: iadd
    //   476: ldc 408660208
    //   478: ior
    //   479: ldc 1012903922
    //   481: iand
    //   482: istore_1
    //   483: goto -> 1826
    //   486: swap
    //   487: ldc -1526396806
    //   489: ldc 911601247
    //   491: ldc 1832078012
    //   493: ior
    //   494: ixor
    //   495: bipush #9
    //   497: ior
    //   498: ldc 629217289
    //   500: iand
    //   501: dup2
    //   502: if_icmpge -> 1475
    //   505: pop
    //   506: dup2
    //   507: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   512: dup
    //   513: ldc 65408
    //   515: iand
    //   516: bipush #7
    //   518: ishr
    //   519: swap
    //   520: bipush #9
    //   522: ishl
    //   523: ior
    //   524: bipush #101
    //   526: isub
    //   527: sipush #254
    //   530: ixor
    //   531: bipush #6
    //   533: isub
    //   534: sipush #183
    //   537: ixor
    //   538: i2c
    //   539: dup
    //   540: dup2_x2
    //   541: pop2
    //   542: dup2_x2
    //   543: dup2_x1
    //   544: pop2
    //   545: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   550: pop
    //   551: ldc -260237895
    //   553: ldc -2117645239
    //   555: isub
    //   556: iconst_1
    //   557: ior
    //   558: ldc -1861737339
    //   560: iand
    //   561: iadd
    //   562: swap
    //   563: goto -> 486
    //   566: ldc 1983683945
    //   568: ldc 432292515
    //   570: iushr
    //   571: ldc -197328378
    //   573: ior
    //   574: ldc -63109506
    //   576: iand
    //   577: istore_1
    //   578: goto -> 334
    //   581: aload_0
    //   582: ldc -266030424
    //   584: dup
    //   585: dup
    //   586: iand
    //   587: isub
    //   588: iconst_0
    //   589: ixor
    //   590: ldc '聄nr聳聛It聰y聵vq'
    //   592: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   597: checkcast java/lang/StringBuilder
    //   600: goto -> 1033
    //   603: ldc 2114619094
    //   605: istore_1
    //   606: goto -> 581
    //   609: pop2
    //   610: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   615: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   620: putfield y : Ldc;
    //   623: aload_0
    //   624: ldc 678283511
    //   626: ldc 1390945896
    //   628: ishr
    //   629: iconst_0
    //   630: ior
    //   631: ldc -103804411
    //   633: iand
    //   634: ldc '̜ʰˠˀʜ'
    //   636: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   641: checkcast java/lang/StringBuilder
    //   644: goto -> 2040
    //   647: swap
    //   648: ldc 1165090756
    //   650: ldc 690372521
    //   652: isub
    //   653: bipush #7
    //   655: ior
    //   656: ldc -2093742377
    //   658: iand
    //   659: dup2
    //   660: if_icmpge -> 1526
    //   663: pop
    //   664: dup2
    //   665: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   670: bipush #28
    //   672: iadd
    //   673: dup
    //   674: iconst_0
    //   675: iand
    //   676: bipush #16
    //   678: ishr
    //   679: swap
    //   680: iconst_0
    //   681: ishl
    //   682: ior
    //   683: bipush #64
    //   685: ixor
    //   686: dup
    //   687: ldc 65535
    //   689: iand
    //   690: iconst_0
    //   691: ishr
    //   692: swap
    //   693: bipush #16
    //   695: ishl
    //   696: ior
    //   697: dup
    //   698: ldc 64512
    //   700: iand
    //   701: bipush #10
    //   703: ishr
    //   704: swap
    //   705: bipush #6
    //   707: ishl
    //   708: ior
    //   709: i2c
    //   710: dup
    //   711: dup2_x2
    //   712: pop2
    //   713: dup2_x2
    //   714: dup2_x1
    //   715: pop2
    //   716: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   721: pop
    //   722: ldc 801302011
    //   724: ldc 385593281
    //   726: ishr
    //   727: ldc 400651004
    //   729: ixor
    //   730: iadd
    //   731: swap
    //   732: goto -> 1266
    //   735: pop2
    //   736: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   741: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   746: putfield if : Lgr;
    //   749: aload_0
    //   750: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   755: checkcast java/util/ArrayList
    //   758: putfield zgr : Ljava/util/List;
    //   761: aload_0
    //   762: iconst_1
    //   763: putfield ss : Z
    //   766: aload_0
    //   767: bipush #6
    //   769: anewarray qee
    //   772: dup
    //   773: iconst_0
    //   774: aload_0
    //   775: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   780: aastore
    //   781: dup
    //   782: iconst_1
    //   783: aload_0
    //   784: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   789: aastore
    //   790: dup
    //   791: iconst_2
    //   792: aload_0
    //   793: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   798: aastore
    //   799: dup
    //   800: iconst_3
    //   801: aload_0
    //   802: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   807: aastore
    //   808: dup
    //   809: iconst_4
    //   810: aload_0
    //   811: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   816: aastore
    //   817: dup
    //   818: iconst_5
    //   819: aload_0
    //   820: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   825: aastore
    //   826: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   831: return
    //   832: swap
    //   833: ldc -222703173
    //   835: ldc_w -1025623325
    //   838: ldc_w 882700426
    //   841: ixor
    //   842: iadd
    //   843: bipush #38
    //   845: ior
    //   846: ldc_w 385876094
    //   849: iand
    //   850: dup2
    //   851: if_icmpge -> 319
    //   854: pop
    //   855: dup2
    //   856: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   861: dup
    //   862: ldc_w 61440
    //   865: iand
    //   866: bipush #12
    //   868: ishr
    //   869: swap
    //   870: iconst_4
    //   871: ishl
    //   872: ior
    //   873: sipush #153
    //   876: ixor
    //   877: bipush #14
    //   879: isub
    //   880: dup
    //   881: iconst_0
    //   882: iand
    //   883: bipush #16
    //   885: ishr
    //   886: swap
    //   887: iconst_0
    //   888: ishl
    //   889: ior
    //   890: dup
    //   891: ldc_w 65024
    //   894: iand
    //   895: bipush #9
    //   897: ishr
    //   898: swap
    //   899: bipush #7
    //   901: ishl
    //   902: ior
    //   903: i2c
    //   904: dup
    //   905: dup2_x2
    //   906: pop2
    //   907: dup2_x2
    //   908: dup2_x1
    //   909: pop2
    //   910: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   915: pop
    //   916: ldc_w 944885131
    //   919: ldc_w -1915964474
    //   922: ior
    //   923: ldc_w -1109524530
    //   926: ixor
    //   927: iadd
    //   928: swap
    //   929: goto -> 1967
    //   932: pop2
    //   933: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   938: dconst_0
    //   939: ldc2_w 200.0
    //   942: ldc2_w 60.0
    //   945: ldc2_w 5.0
    //   948: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   953: checkcast dc
    //   956: ldc_w 518533188
    //   959: ldc_w -1313857235
    //   962: imul
    //   963: iconst_0
    //   964: ior
    //   965: ldc_w 1882488841
    //   968: iand
    //   969: ldc_w 'ġŌĿĺĿĲŌō￻ŀŋĮĮį￻Ĳō￻įĮĴŁĮĮŀ￻ŋĮŁ￻ŀĮİŌōį'
    //   972: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   977: checkcast java/lang/StringBuilder
    //   980: goto -> 566
    //   983: ldc_w 1801024031
    //   986: ldc_w 1453021295
    //   989: ishr
    //   990: ldc_w 815040372
    //   993: ior
    //   994: ldc_w -54554755
    //   997: iand
    //   998: istore_1
    //   999: goto -> 3
    //   1002: pop2
    //   1003: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1008: ldc_w 120322762
    //   1011: ldc_w 261567874
    //   1014: ishl
    //   1015: ldc_w 481291048
    //   1018: ixor
    //   1019: ldc_w '?⠁䰁␁⠁封态᐀搁⠁琁搁᐀封㠁䰁、᐀᠁搁᐀㰁栁䠁吁᐀吁倁态㠁搁㠁倁䰁态'
    //   1022: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1027: checkcast java/lang/StringBuilder
    //   1030: goto -> 227
    //   1033: swap
    //   1034: ldc_w -2000917146
    //   1037: ldc_w -1052616771
    //   1040: dup
    //   1041: ior
    //   1042: iand
    //   1043: ldc_w -2147465944
    //   1046: ixor
    //   1047: dup2
    //   1048: if_icmpge -> 1002
    //   1051: pop
    //   1052: dup2
    //   1053: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1058: dup
    //   1059: iconst_0
    //   1060: iand
    //   1061: bipush #16
    //   1063: ishr
    //   1064: swap
    //   1065: iconst_0
    //   1066: ishl
    //   1067: ior
    //   1068: dup
    //   1069: ldc_w 57344
    //   1072: iand
    //   1073: bipush #13
    //   1075: ishr
    //   1076: swap
    //   1077: iconst_3
    //   1078: ishl
    //   1079: ior
    //   1080: dup
    //   1081: ldc_w 65532
    //   1084: iand
    //   1085: iconst_2
    //   1086: ishr
    //   1087: swap
    //   1088: bipush #14
    //   1090: ishl
    //   1091: ior
    //   1092: sipush #188
    //   1095: ixor
    //   1096: bipush #21
    //   1098: iadd
    //   1099: i2c
    //   1100: dup
    //   1101: dup2_x2
    //   1102: pop2
    //   1103: dup2_x2
    //   1104: dup2_x1
    //   1105: pop2
    //   1106: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1111: pop
    //   1112: ldc_w -2057969064
    //   1115: ldc_w -19377256
    //   1118: ishl
    //   1119: iconst_1
    //   1120: ior
    //   1121: ldc_w -1580927381
    //   1124: iand
    //   1125: iadd
    //   1126: swap
    //   1127: goto -> 1033
    //   1130: swap
    //   1131: ldc_w -1784956087
    //   1134: ldc_w 111858922
    //   1137: iand
    //   1138: ldc_w 76189804
    //   1141: ixor
    //   1142: dup2
    //   1143: if_icmpge -> 2175
    //   1146: pop
    //   1147: dup2
    //   1148: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1153: bipush #126
    //   1155: isub
    //   1156: sipush #139
    //   1159: ixor
    //   1160: dup
    //   1161: iconst_0
    //   1162: iand
    //   1163: bipush #16
    //   1165: ishr
    //   1166: swap
    //   1167: iconst_0
    //   1168: ishl
    //   1169: ior
    //   1170: bipush #42
    //   1172: iadd
    //   1173: dup
    //   1174: ldc 65535
    //   1176: iand
    //   1177: iconst_0
    //   1178: ishr
    //   1179: swap
    //   1180: bipush #16
    //   1182: ishl
    //   1183: ior
    //   1184: i2c
    //   1185: dup
    //   1186: dup2_x2
    //   1187: pop2
    //   1188: dup2_x2
    //   1189: dup2_x1
    //   1190: pop2
    //   1191: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1196: pop
    //   1197: ldc_w -37129573
    //   1200: ldc_w -1521563533
    //   1203: ixor
    //   1204: ldc_w 1485290217
    //   1207: ixor
    //   1208: iadd
    //   1209: swap
    //   1210: goto -> 566
    //   1213: pop2
    //   1214: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1219: dconst_0
    //   1220: ldc2_w 255.0
    //   1223: ldc2_w 150.0
    //   1226: dconst_1
    //   1227: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   1232: checkcast dc
    //   1235: putfield jv : Ldc;
    //   1238: aload_0
    //   1239: ldc_w 759336275
    //   1242: ldc_w -1099213642
    //   1245: dup
    //   1246: ior
    //   1247: iadd
    //   1248: ldc_w -339877367
    //   1251: ixor
    //   1252: ldc_w '⨌⹬ⵌⶬ⑬⨌⹬ⳌⳌⳬ'
    //   1255: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1260: checkcast java/lang/StringBuilder
    //   1263: goto -> 1884
    //   1266: ldc_w -139747253
    //   1269: ldc_w 82711024
    //   1272: ior
    //   1273: ldc_w -1241251462
    //   1276: ixor
    //   1277: istore_1
    //   1278: goto -> 334
    //   1281: pop2
    //   1282: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1287: iconst_1
    //   1288: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1293: checkcast gr
    //   1296: ldc_w 778662504
    //   1299: ldc_w 547437947
    //   1302: iand
    //   1303: iconst_0
    //   1304: ior
    //   1305: ldc_w 1126042519
    //   1308: iand
    //   1309: ldc_w 'ᔡ脡贡鄡素촡鴡鄡素褡ꄡ씡褡괡鄡素뤡픡鄡씡素ꄡ촡줡素괡ꄡ锡鄡촡ꄡ넡鄡'
    //   1312: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1317: checkcast java/lang/StringBuilder
    //   1320: goto -> 1811
    //   1323: iload_1
    //   1324: ldc_w 603070581
    //   1327: ixor
    //   1328: ldc_w 1191848386
    //   1331: isub
    //   1332: ldc_w 280729965
    //   1335: iadd
    //   1336: ldc_w 128664835
    //   1339: iadd
    //   1340: ldc_w 961803144
    //   1343: isub
    //   1344: ldc_w 1557741484
    //   1347: iadd
    //   1348: lookupswitch default -> 832, -2143173305 -> 131, -690484256 -> 832
    //   1376: pop2
    //   1377: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1382: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   1387: putfield id : Ldc;
    //   1390: aload_0
    //   1391: ldc_w -94141028
    //   1394: ldc_w 709489440
    //   1397: ior
    //   1398: iconst_0
    //   1399: ior
    //   1400: ldc_w 67371075
    //   1403: iand
    //   1404: ldc_w '?郜髜飜ዜ쳜룜뫜'
    //   1407: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1412: checkcast java/lang/StringBuilder
    //   1415: goto -> 388
    //   1418: pop2
    //   1419: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1424: ldc2_w 10.0
    //   1427: ldc2_w 150.0
    //   1430: ldc2_w 55.0
    //   1433: ldc2_w 5.0
    //   1436: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   1441: checkcast dc
    //   1444: ldc_w 1990580698
    //   1447: ldc_w -471241629
    //   1450: ldc_w 1064656429
    //   1453: imul
    //   1454: ior
    //   1455: iconst_0
    //   1456: ior
    //   1457: ldc_w 4718592
    //   1460: iand
    //   1461: ldc_w 'థꐥ젥谥뀥鐥耤찥谥营뀥鐥耤쀥鐥젥谥鐥력퀥营鰥鐥'
    //   1464: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1469: checkcast java/lang/StringBuilder
    //   1472: goto -> 1266
    //   1475: pop2
    //   1476: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1481: ldc2_w 0.5
    //   1484: ldc2_w 1.5
    //   1487: dconst_1
    //   1488: ldc2_w 0.1
    //   1491: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   1496: checkcast dc
    //   1499: ldc_w -666358411
    //   1502: dup
    //   1503: ldc_w 1397810960
    //   1506: isub
    //   1507: ishl
    //   1508: ldc_w 151367328
    //   1511: ixor
    //   1512: ldc_w '罏㽙㽛罅罘㽙ｙ㽗罅㽖뽗ｚ㽖罘뽖㽚罅罘뽕㽚罚罅뽗ｙ罅㽚뽖㽖㽙ｙ罖㽚'
    //   1515: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1520: checkcast java/lang/StringBuilder
    //   1523: goto -> 2025
    //   1526: ldc_w -1247359114
    //   1529: dup
    //   1530: isub
    //   1531: ldc_w -1893960946
    //   1534: ior
    //   1535: ldc_w -1346504833
    //   1538: iand
    //   1539: istore_1
    //   1540: goto -> 1826
    //   1543: pop2
    //   1544: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1549: iconst_1
    //   1550: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1555: checkcast gr
    //   1558: ldc_w -1365346332
    //   1561: ldc_w 1233659962
    //   1564: dup2
    //   1565: isub
    //   1566: iushr
    //   1567: isub
    //   1568: ldc_w -1366551078
    //   1571: ixor
    //   1572: ldc_w '穩紉繉紩緉絩琉纉紉粩琉籩紩繉籩綉粩琉籉粩糉緩繉粩琉紩纉琉粉紩繩簩縉縉粩簩繉繩'
    //   1575: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1580: checkcast java/lang/StringBuilder
    //   1583: goto -> 1967
    //   1586: pop2
    //   1587: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1592: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   1597: putfield mxj : Lgr;
    //   1600: aload_0
    //   1601: ldc_w 974810016
    //   1604: ldc_w -200738323
    //   1607: isub
    //   1608: ldc_w 1175548339
    //   1611: ixor
    //   1612: ldc_w '㶳䁓䆓䁳䄓䂳'
    //   1615: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1620: checkcast java/lang/StringBuilder
    //   1623: goto -> 1717
    //   1626: swap
    //   1627: ldc_w -2048264991
    //   1630: ldc_w -466247332
    //   1633: ior
    //   1634: iconst_4
    //   1635: ior
    //   1636: ldc_w 402784263
    //   1639: iand
    //   1640: dup2
    //   1641: if_icmpge -> 1418
    //   1644: pop
    //   1645: dup2
    //   1646: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1651: sipush #223
    //   1654: iadd
    //   1655: sipush #165
    //   1658: ixor
    //   1659: dup
    //   1660: ldc 65535
    //   1662: iand
    //   1663: iconst_0
    //   1664: ishr
    //   1665: swap
    //   1666: bipush #16
    //   1668: ishl
    //   1669: ior
    //   1670: sipush #220
    //   1673: isub
    //   1674: dup
    //   1675: ldc_w 65534
    //   1678: iand
    //   1679: iconst_1
    //   1680: ishr
    //   1681: swap
    //   1682: bipush #15
    //   1684: ishl
    //   1685: ior
    //   1686: i2c
    //   1687: dup
    //   1688: dup2_x2
    //   1689: pop2
    //   1690: dup2_x2
    //   1691: dup2_x1
    //   1692: pop2
    //   1693: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1698: pop
    //   1699: ldc_w -2034073639
    //   1702: ldc_w 2008088554
    //   1705: iadd
    //   1706: iconst_0
    //   1707: ior
    //   1708: ldc_w 557085
    //   1711: iand
    //   1712: iadd
    //   1713: swap
    //   1714: goto -> 1626
    //   1717: swap
    //   1718: ldc_w -1359907646
    //   1721: ldc_w -1914585644
    //   1724: ixor
    //   1725: ldc_w 588302608
    //   1728: ixor
    //   1729: dup2
    //   1730: if_icmpge -> 1543
    //   1733: pop
    //   1734: dup2
    //   1735: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1740: bipush #45
    //   1742: iadd
    //   1743: dup
    //   1744: ldc 65472
    //   1746: iand
    //   1747: bipush #6
    //   1749: ishr
    //   1750: swap
    //   1751: bipush #10
    //   1753: ishl
    //   1754: ior
    //   1755: sipush #206
    //   1758: isub
    //   1759: dup
    //   1760: ldc 32768
    //   1762: iand
    //   1763: bipush #15
    //   1765: ishr
    //   1766: swap
    //   1767: iconst_1
    //   1768: ishl
    //   1769: ior
    //   1770: dup
    //   1771: ldc 65535
    //   1773: iand
    //   1774: iconst_0
    //   1775: ishr
    //   1776: swap
    //   1777: bipush #16
    //   1779: ishl
    //   1780: ior
    //   1781: i2c
    //   1782: dup
    //   1783: dup2_x2
    //   1784: pop2
    //   1785: dup2_x2
    //   1786: dup2_x1
    //   1787: pop2
    //   1788: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1793: pop
    //   1794: ldc_w 2014083473
    //   1797: ldc_w -2111327330
    //   1800: ior
    //   1801: iconst_0
    //   1802: ior
    //   1803: bipush #33
    //   1805: iand
    //   1806: iadd
    //   1807: swap
    //   1808: goto -> 1717
    //   1811: ldc_w 737033568
    //   1814: ldc_w 1638111342
    //   1817: ishl
    //   1818: ldc_w 670426112
    //   1821: ixor
    //   1822: istore_1
    //   1823: goto -> 1323
    //   1826: iload_1
    //   1827: ldc_w 5258776
    //   1830: isub
    //   1831: ldc_w 1426638132
    //   1834: isub
    //   1835: ldc_w 918430155
    //   1838: isub
    //   1839: ldc_w 1742663282
    //   1842: ixor
    //   1843: ldc_w 2053038653
    //   1846: iadd
    //   1847: ldc_w 49907397
    //   1850: isub
    //   1851: lookupswitch default -> 2131, -599720195 -> 609, 867923230 -> 1376, 1124058403 -> 2131
    //   1884: swap
    //   1885: ldc_w 1403081337
    //   1888: ldc_w -1597179981
    //   1891: ixor
    //   1892: iconst_2
    //   1893: ior
    //   1894: ldc_w 1053231
    //   1897: iand
    //   1898: dup2
    //   1899: if_icmpge -> 932
    //   1902: pop
    //   1903: dup2
    //   1904: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1909: bipush #108
    //   1911: ixor
    //   1912: dup
    //   1913: ldc_w 65504
    //   1916: iand
    //   1917: iconst_5
    //   1918: ishr
    //   1919: swap
    //   1920: bipush #11
    //   1922: ishl
    //   1923: ior
    //   1924: sipush #192
    //   1927: iadd
    //   1928: sipush #215
    //   1931: isub
    //   1932: sipush #233
    //   1935: isub
    //   1936: i2c
    //   1937: dup
    //   1938: dup2_x2
    //   1939: pop2
    //   1940: dup2_x2
    //   1941: dup2_x1
    //   1942: pop2
    //   1943: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1948: pop
    //   1949: ldc_w -1508191402
    //   1952: ldc_w -892562314
    //   1955: ishl
    //   1956: iconst_1
    //   1957: ior
    //   1958: ldc_w 171033463
    //   1961: iand
    //   1962: iadd
    //   1963: swap
    //   1964: goto -> 1884
    //   1967: ldc_w -381595442
    //   1970: dup
    //   1971: ixor
    //   1972: ldc_w -1039914117
    //   1975: ixor
    //   1976: istore_1
    //   1977: goto -> 1323
    //   1980: pop2
    //   1981: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1986: iconst_m1
    //   1987: <illegal opcode> JNT : ()Lyb;
    //   1992: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   1995: aload_0
    //   1996: ldc_w -430976055
    //   1999: ldc_w -1223523692
    //   2002: dup
    //   2003: iadd
    //   2004: iand
    //   2005: iconst_0
    //   2006: ior
    //   2007: ldc_w -1744669978
    //   2010: iand
    //   2011: ldc_w '㈁㾀伀䖀搀㸀㾀䆀䖀'
    //   2014: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2019: checkcast java/lang/StringBuilder
    //   2022: goto -> 486
    //   2025: ldc_w 323170602
    //   2028: ldc_w 144240952
    //   2031: iadd
    //   2032: ldc_w -1831808653
    //   2035: ixor
    //   2036: istore_1
    //   2037: goto -> 334
    //   2040: swap
    //   2041: ldc_w 499791778
    //   2044: ldc_w 861023707
    //   2047: ior
    //   2048: ldc_w 1071267838
    //   2051: ixor
    //   2052: dup2
    //   2053: if_icmpge -> 1213
    //   2056: pop
    //   2057: dup2
    //   2058: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2063: dup
    //   2064: iconst_0
    //   2065: iand
    //   2066: bipush #16
    //   2068: ishr
    //   2069: swap
    //   2070: iconst_0
    //   2071: ishl
    //   2072: ior
    //   2073: dup
    //   2074: ldc 49152
    //   2076: iand
    //   2077: bipush #14
    //   2079: ishr
    //   2080: swap
    //   2081: iconst_2
    //   2082: ishl
    //   2083: ior
    //   2084: dup
    //   2085: ldc 65520
    //   2087: iand
    //   2088: iconst_4
    //   2089: ishr
    //   2090: swap
    //   2091: bipush #12
    //   2093: ishl
    //   2094: ior
    //   2095: bipush #29
    //   2097: iadd
    //   2098: sipush #165
    //   2101: ixor
    //   2102: i2c
    //   2103: dup
    //   2104: dup2_x2
    //   2105: pop2
    //   2106: dup2_x2
    //   2107: dup2_x1
    //   2108: pop2
    //   2109: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2114: pop
    //   2115: ldc_w 901185412
    //   2118: ldc_w -1874293387
    //   2121: ior
    //   2122: ldc_w -1241579532
    //   2125: ixor
    //   2126: iadd
    //   2127: swap
    //   2128: goto -> 2040
    //   2131: pop2
    //   2132: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2137: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   2142: putfield bki : Ldc;
    //   2145: aload_0
    //   2146: ldc_w -1059725494
    //   2149: dup
    //   2150: ldc_w 322280348
    //   2153: ishr
    //   2154: isub
    //   2155: iconst_0
    //   2156: ior
    //   2157: ldc_w 237633568
    //   2160: iand
    //   2161: ldc_w 'H(\2$'
    //   2164: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2169: checkcast java/lang/StringBuilder
    //   2172: goto -> 1626
    //   2175: ldc_w 1218970164
    //   2178: ldc_w -1595224821
    //   2181: isub
    //   2182: ldc_w 1730153698
    //   2185: ior
    //   2186: ldc_w 2141199615
    //   2189: iand
    //   2190: istore_1
    //   2191: goto -> 1826
  }
  
  public static BufferedImage cu(String paramString, int paramInt) {
    // Byte code:
    //   0: goto -> 929
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: iconst_1
    //   10: fload #8
    //   12: f2i
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/Object;
    //   18: checkcast java/awt/Font
    //   21: astore #9
    //   23: aload_3
    //   24: aload #9
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   31: aload_3
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/awt/FontMetrics;
    //   37: astore #10
    //   39: ldc_w -397348652
    //   42: ldc_w -1064823967
    //   45: ixor
    //   46: ldc_w 685302709
    //   49: ixor
    //   50: ldc_w 'ﻰﻰỲﻰﻰ'
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   58: checkcast java/lang/StringBuilder
    //   61: goto -> 701
    //   64: aload_3
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   70: aload_2
    //   71: areturn
    //   72: ldc_w 1923410434
    //   75: ldc_w 254390788
    //   78: iadd
    //   79: ldc_w -1137579059
    //   82: ior
    //   83: ldc_w -21369907
    //   86: iand
    //   87: istore #24
    //   89: goto -> 777
    //   92: swap
    //   93: ldc_w 1338594306
    //   96: ldc_w -1880280005
    //   99: iadd
    //   100: iconst_1
    //   101: ior
    //   102: ldc_w 541668103
    //   105: iand
    //   106: dup2
    //   107: if_icmpge -> 3
    //   110: pop
    //   111: dup2
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   117: dup
    //   118: ldc 64512
    //   120: iand
    //   121: bipush #10
    //   123: ishr
    //   124: swap
    //   125: bipush #6
    //   127: ishl
    //   128: ior
    //   129: bipush #102
    //   131: iadd
    //   132: sipush #219
    //   135: isub
    //   136: dup
    //   137: ldc 32768
    //   139: iand
    //   140: bipush #15
    //   142: ishr
    //   143: swap
    //   144: iconst_1
    //   145: ishl
    //   146: ior
    //   147: sipush #221
    //   150: isub
    //   151: i2c
    //   152: dup
    //   153: dup2_x2
    //   154: pop2
    //   155: dup2_x2
    //   156: dup2_x1
    //   157: pop2
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   163: pop
    //   164: ldc_w -432784303
    //   167: ldc_w -130707929
    //   170: ishl
    //   171: ldc_w 438184065
    //   174: ixor
    //   175: iadd
    //   176: swap
    //   177: goto -> 92
    //   180: aload #10
    //   182: aload #12
    //   184: iconst_0
    //   185: iload #14
    //   187: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/String;
    //   192: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   197: i2f
    //   198: aload #10
    //   200: iload #15
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;C)I
    //   207: i2f
    //   208: fconst_2
    //   209: fdiv
    //   210: fadd
    //   211: fstore #16
    //   213: fload #16
    //   215: fload #13
    //   217: fdiv
    //   218: ldc_w 6.2831855
    //   221: fmul
    //   222: ldc_w 1.5707964
    //   225: fsub
    //   226: fstore #17
    //   228: fload #4
    //   230: fload #17
    //   232: f2d
    //   233: <illegal opcode> JNT : (D)D
    //   238: d2f
    //   239: fload #7
    //   241: fmul
    //   242: fadd
    //   243: fstore #18
    //   245: fload #4
    //   247: fload #17
    //   249: f2d
    //   250: <illegal opcode> JNT : (D)D
    //   255: d2f
    //   256: fload #7
    //   258: fmul
    //   259: fadd
    //   260: fstore #19
    //   262: aload_3
    //   263: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/awt/geom/AffineTransform;
    //   268: astore #20
    //   270: aload_3
    //   271: fload #18
    //   273: f2d
    //   274: fload #19
    //   276: f2d
    //   277: <illegal opcode> JNT : (Ljava/lang/Object;DD)V
    //   282: aload_3
    //   283: fload #17
    //   285: f2d
    //   286: ldc2_w 1.5707963267948966
    //   289: dadd
    //   290: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   295: aload #10
    //   297: iload #15
    //   299: <illegal opcode> JNT : (Ljava/lang/Object;C)I
    //   304: i2f
    //   305: fstore #21
    //   307: aload_3
    //   308: iload #15
    //   310: <illegal opcode> JNT : (C)Ljava/lang/String;
    //   315: fload #21
    //   317: fneg
    //   318: fconst_2
    //   319: fdiv
    //   320: fload #8
    //   322: ldc_w 0.35
    //   325: fmul
    //   326: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;FF)V
    //   331: aload_3
    //   332: aload #20
    //   334: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   339: goto -> 771
    //   342: iload_1
    //   343: iload_1
    //   344: iconst_2
    //   345: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   350: checkcast java/awt/image/BufferedImage
    //   353: astore_2
    //   354: aload_2
    //   355: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/awt/Graphics2D;
    //   360: astore_3
    //   361: aload_3
    //   362: <illegal opcode> JNT : ()Ljava/awt/RenderingHints$Key;
    //   367: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   372: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    //   377: aload_3
    //   378: <illegal opcode> JNT : ()Ljava/awt/RenderingHints$Key;
    //   383: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   388: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    //   393: iload_1
    //   394: i2f
    //   395: fconst_2
    //   396: fdiv
    //   397: fstore #4
    //   399: iload_1
    //   400: i2f
    //   401: fconst_2
    //   402: fdiv
    //   403: ldc_w 8.0
    //   406: fsub
    //   407: fstore #5
    //   409: fload #5
    //   411: ldc_w 0.62
    //   414: fmul
    //   415: fstore #6
    //   417: fload #5
    //   419: fload #6
    //   421: fadd
    //   422: fconst_2
    //   423: fdiv
    //   424: fstore #7
    //   426: aload_3
    //   427: <illegal opcode> JNT : ()Ljava/awt/AlphaComposite;
    //   432: ldc_w 0.2
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;F)Ljava/awt/AlphaComposite;
    //   440: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   445: aload_3
    //   446: <illegal opcode> JNT : ()Ljava/awt/Color;
    //   451: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   456: aload_3
    //   457: fload #4
    //   459: fload #5
    //   461: fsub
    //   462: f2i
    //   463: fload #4
    //   465: fload #5
    //   467: fsub
    //   468: f2i
    //   469: fload #5
    //   471: fconst_2
    //   472: fmul
    //   473: f2i
    //   474: fload #5
    //   476: fconst_2
    //   477: fmul
    //   478: f2i
    //   479: <illegal opcode> JNT : (Ljava/lang/Object;IIII)V
    //   484: aload_3
    //   485: <illegal opcode> JNT : ()Ljava/awt/AlphaComposite;
    //   490: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   495: aload_3
    //   496: fload #4
    //   498: fload #6
    //   500: fsub
    //   501: f2i
    //   502: fload #4
    //   504: fload #6
    //   506: fsub
    //   507: f2i
    //   508: fload #6
    //   510: fconst_2
    //   511: fmul
    //   512: f2i
    //   513: fload #6
    //   515: fconst_2
    //   516: fmul
    //   517: f2i
    //   518: <illegal opcode> JNT : (Ljava/lang/Object;IIII)V
    //   523: aload_3
    //   524: <illegal opcode> JNT : ()Ljava/awt/AlphaComposite;
    //   529: ldc_w 0.6
    //   532: <illegal opcode> JNT : (Ljava/lang/Object;F)Ljava/awt/AlphaComposite;
    //   537: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   542: aload_3
    //   543: <illegal opcode> JNT : ()Ljava/awt/Color;
    //   548: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   553: aload_3
    //   554: ldc_w 2.5
    //   557: <illegal opcode> JNT : (F)Ljava/lang/Object;
    //   562: checkcast java/awt/BasicStroke
    //   565: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   570: aload_3
    //   571: fload #4
    //   573: fload #5
    //   575: fsub
    //   576: f2i
    //   577: fload #4
    //   579: fload #5
    //   581: fsub
    //   582: f2i
    //   583: fload #5
    //   585: fconst_2
    //   586: fmul
    //   587: f2i
    //   588: fload #5
    //   590: fconst_2
    //   591: fmul
    //   592: f2i
    //   593: <illegal opcode> JNT : (Ljava/lang/Object;IIII)V
    //   598: aload_3
    //   599: fload #4
    //   601: fload #6
    //   603: fsub
    //   604: f2i
    //   605: fload #4
    //   607: fload #6
    //   609: fsub
    //   610: f2i
    //   611: fload #6
    //   613: fconst_2
    //   614: fmul
    //   615: f2i
    //   616: fload #6
    //   618: fconst_2
    //   619: fmul
    //   620: f2i
    //   621: <illegal opcode> JNT : (Ljava/lang/Object;IIII)V
    //   626: aload_3
    //   627: <illegal opcode> JNT : ()Ljava/awt/AlphaComposite;
    //   632: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   637: aload_3
    //   638: <illegal opcode> JNT : ()Ljava/awt/Color;
    //   643: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   648: iload_1
    //   649: i2f
    //   650: ldc_w 0.09
    //   653: fmul
    //   654: fstore #8
    //   656: ldc_w 203304126
    //   659: ldc_w 748617142
    //   662: dup
    //   663: iushr
    //   664: ior
    //   665: iconst_0
    //   666: ior
    //   667: ldc_w -1327398656
    //   670: iand
    //   671: ldc_w 'င爄怄倄昄'
    //   674: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   679: checkcast java/lang/StringBuilder
    //   682: goto -> 92
    //   685: ldc_w 1905719999
    //   688: ldc_w -251468222
    //   691: ishl
    //   692: ldc_w 2145729199
    //   695: ixor
    //   696: istore #24
    //   698: goto -> 777
    //   701: swap
    //   702: ldc_w -66553869
    //   705: ldc_w -867681398
    //   708: isub
    //   709: ldc_w 801127532
    //   712: ixor
    //   713: dup2
    //   714: if_icmpge -> 861
    //   717: pop
    //   718: dup2
    //   719: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   724: sipush #157
    //   727: iadd
    //   728: sipush #128
    //   731: ixor
    //   732: bipush #30
    //   734: iadd
    //   735: sipush #229
    //   738: iadd
    //   739: bipush #16
    //   741: iadd
    //   742: i2c
    //   743: dup
    //   744: dup2_x2
    //   745: pop2
    //   746: dup2_x2
    //   747: dup2_x1
    //   748: pop2
    //   749: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   754: pop
    //   755: ldc_w -331509585
    //   758: dup
    //   759: ishr
    //   760: iconst_0
    //   761: ior
    //   762: sipush #9605
    //   765: iand
    //   766: iadd
    //   767: swap
    //   768: goto -> 701
    //   771: iinc #14, 1
    //   774: goto -> 685
    //   777: iload #24
    //   779: ldc_w 1214091394
    //   782: isub
    //   783: ldc_w 835319238
    //   786: isub
    //   787: ldc_w 1009749398
    //   790: iadd
    //   791: ldc_w 1379000973
    //   794: isub
    //   795: ldc_w 1990159844
    //   798: isub
    //   799: ldc_w 1723843960
    //   802: ixor
    //   803: lookupswitch default -> 828, -749770798 -> 64, -733330872 -> 828
    //   828: iload #14
    //   830: aload #12
    //   832: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   837: if_icmpge -> 72
    //   840: aload #12
    //   842: iload #14
    //   844: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   849: istore #15
    //   851: iload #15
    //   853: bipush #32
    //   855: if_icmpne -> 180
    //   858: goto -> 771
    //   861: pop2
    //   862: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   867: astore #11
    //   869: aload_0
    //   870: aload #11
    //   872: astore #23
    //   874: astore #22
    //   876: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   881: checkcast java/lang/StringBuilder
    //   884: aload #22
    //   886: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   891: aload #23
    //   893: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   898: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   903: iconst_3
    //   904: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/String;
    //   909: astore #12
    //   911: aload #10
    //   913: aload #12
    //   915: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   920: i2f
    //   921: fstore #13
    //   923: iconst_0
    //   924: istore #14
    //   926: goto -> 685
    //   929: ldc_w 407950464
    //   932: istore #24
    //   934: goto -> 342
  }
  
  public static class_1011 zje(BufferedImage paramBufferedImage) {
    // Byte code:
    //   0: goto -> 37
    //   3: iload #4
    //   5: iload_2
    //   6: if_icmpge -> 17
    //   9: iconst_0
    //   10: istore #5
    //   12: goto -> 256
    //   15: aload_3
    //   16: areturn
    //   17: ldc_w -1360008577
    //   20: ldc_w 2071912760
    //   23: isub
    //   24: ldc_w 537833632
    //   27: ior
    //   28: ldc_w -191892758
    //   31: iand
    //   32: istore #6
    //   34: goto -> 204
    //   37: ldc_w -1578434411
    //   40: istore #6
    //   42: goto -> 136
    //   45: ldc_w 1648428902
    //   48: dup
    //   49: ior
    //   50: ldc_w 67718680
    //   53: ior
    //   54: ldc_w 1018027673
    //   57: iand
    //   58: istore #6
    //   60: goto -> 204
    //   63: iload #6
    //   65: ldc_w 1018502415
    //   68: iadd
    //   69: ldc_w 1417565858
    //   72: iadd
    //   73: ldc_w 634454784
    //   76: iadd
    //   77: ldc_w 794660544
    //   80: ixor
    //   81: ldc_w 1068230843
    //   84: iadd
    //   85: ldc_w 185219465
    //   88: isub
    //   89: lookupswitch default -> 168, 1099216868 -> 276, 1637245406 -> 168
    //   116: ldc_w -920873816
    //   119: ldc_w -1786207759
    //   122: iadd
    //   123: ldc_w 1681526209
    //   126: ior
    //   127: ldc_w 1824165859
    //   130: iand
    //   131: istore #6
    //   133: goto -> 63
    //   136: aload_0
    //   137: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   142: istore_1
    //   143: aload_0
    //   144: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   149: istore_2
    //   150: iload_1
    //   151: iload_2
    //   152: iconst_1
    //   153: <illegal opcode> JNT : (IIZ)Ljava/lang/Object;
    //   158: checkcast net/minecraft/class_1011
    //   161: astore_3
    //   162: iconst_0
    //   163: istore #4
    //   165: goto -> 45
    //   168: iload #5
    //   170: iload_1
    //   171: if_icmpge -> 116
    //   174: aload_3
    //   175: iload_1
    //   176: iconst_1
    //   177: isub
    //   178: iload #5
    //   180: isub
    //   181: iload #4
    //   183: aload_0
    //   184: iload #5
    //   186: iload #4
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;II)I
    //   193: <illegal opcode> JNT : (Ljava/lang/Object;III)V
    //   198: iinc #5, 1
    //   201: goto -> 256
    //   204: iload #6
    //   206: ldc_w 1420700561
    //   209: isub
    //   210: ldc_w 443066710
    //   213: iadd
    //   214: ldc_w 281611307
    //   217: iadd
    //   218: ldc_w 1095641181
    //   221: ixor
    //   222: ldc_w 1293087542
    //   225: iadd
    //   226: ldc_w 1629515084
    //   229: ixor
    //   230: lookupswitch default -> 3, -170891127 -> 15, 1777700551 -> 3
    //   256: ldc_w 1546772625
    //   259: ldc_w 1273462337
    //   262: isub
    //   263: ldc_w 1285866939
    //   266: ior
    //   267: ldc_w 1839521211
    //   270: iand
    //   271: istore #6
    //   273: goto -> 63
    //   276: iinc #4, 1
    //   279: goto -> 45
  }
  
  public void mg() {
    // Byte code:
    //   0: goto -> 34
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: aload_0
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   20: aload_0
    //   21: iconst_1
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   27: aload_0
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   33: return
    //   34: goto -> 3
  }
  
  public void q() {
    // Byte code:
    //   0: goto -> 21
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: aload_0
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   20: return
    //   21: goto -> 3
  }
  
  public void fk() {
    // Byte code:
    //   0: goto -> 189
    //   3: ldc_w -2035144888
    //   6: ldc_w -184539378
    //   9: ishr
    //   10: iconst_0
    //   11: ior
    //   12: ldc_w 75057
    //   15: iand
    //   16: ldc_w '쁪聬䁞lk쁩聩İ쁨i䁪䁧聩k'
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   24: checkcast java/lang/StringBuilder
    //   27: goto -> 30
    //   30: swap
    //   31: ldc_w -222887000
    //   34: ldc_w -1469815413
    //   37: iand
    //   38: ldc_w -1608253050
    //   41: ixor
    //   42: dup2
    //   43: if_icmpge -> 111
    //   46: pop
    //   47: dup2
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   53: sipush #128
    //   56: isub
    //   57: sipush #205
    //   60: isub
    //   61: sipush #153
    //   64: ixor
    //   65: sipush #142
    //   68: iadd
    //   69: dup
    //   70: ldc 49152
    //   72: iand
    //   73: bipush #14
    //   75: ishr
    //   76: swap
    //   77: iconst_2
    //   78: ishl
    //   79: ior
    //   80: i2c
    //   81: dup
    //   82: dup2_x2
    //   83: pop2
    //   84: dup2_x2
    //   85: dup2_x1
    //   86: pop2
    //   87: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   92: pop
    //   93: ldc_w -869010743
    //   96: ldc_w -1971594202
    //   99: dup_x1
    //   100: ishl
    //   101: ishl
    //   102: ldc_w -1971594201
    //   105: ixor
    //   106: iadd
    //   107: swap
    //   108: goto -> 30
    //   111: pop2
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   117: sipush #512
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/awt/image/BufferedImage;
    //   125: astore_1
    //   126: aload_1
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1011;
    //   132: astore_2
    //   133: aload_0
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   139: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1060;
    //   144: <illegal opcode> JNT : ()Lnet/minecraft/class_2960;
    //   149: <illegal opcode> get : ()Ljava/util/function/Supplier;
    //   154: aload_2
    //   155: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   160: checkcast net/minecraft/class_1043
    //   163: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    //   168: iconst_1
    //   169: <illegal opcode> JNT : (Z)V
    //   174: goto -> 177
    //   177: goto -> 192
    //   180: <illegal opcode> JNT : ()Z
    //   185: ifeq -> 3
    //   188: return
    //   189: goto -> 180
    //   192: return
    //   193: astore_1
    //   194: aload_1
    //   195: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   200: goto -> 192
    // Exception table:
    //   from	to	target	type
    //   3	177	193	java/lang/Exception
  }
  
  @bd
  public void gd(mk parammk) {
    // Byte code:
    //   0: goto -> 26
    //   3: aload_0
    //   4: iload_2
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   10: return
    //   11: aload_0
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   22: ifnonnull -> 29
    //   25: return
    //   26: goto -> 11
    //   29: aload_0
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   45: istore_2
    //   46: iload_2
    //   47: ifne -> 3
    //   50: aload_0
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   56: ifeq -> 3
    //   59: aload_0
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_315;
    //   70: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_304;
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   80: ifeq -> 3
    //   83: aload_0
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   89: aload_0
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   95: aload_0
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_243;
    //   111: aload_0
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   117: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   122: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_243;
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   132: <illegal opcode> JNT : ()J
    //   137: <illegal opcode> JNT : (Ljava/lang/Object;DJ)Ljava/lang/Object;
    //   142: checkcast go
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   150: pop
    //   151: goto -> 3
  }
  
  @bd
  public void jw(wy paramwy) {
    // Byte code:
    //   0: goto -> 262
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   14: istore #12
    //   16: iload #12
    //   18: istore #13
    //   20: aload_0
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   31: ifeq -> 603
    //   34: iload #12
    //   36: i2f
    //   37: fconst_1
    //   38: fload #10
    //   40: fsub
    //   41: fmul
    //   42: f2i
    //   43: istore #13
    //   45: goto -> 603
    //   48: iload #22
    //   50: ldc_w 150093064
    //   53: iadd
    //   54: ldc_w 1040129510
    //   57: isub
    //   58: ldc_w 1722927400
    //   61: isub
    //   62: ldc_w 942513108
    //   65: isub
    //   66: ldc_w 57260520
    //   69: ixor
    //   70: ldc_w 42711432
    //   73: ixor
    //   74: lookupswitch default -> 627, -202061413 -> 688, 901666012 -> 627
    //   100: ldc_w -1826578727
    //   103: ldc_w -389532139
    //   106: ior
    //   107: ldc_w 1038856456
    //   110: ixor
    //   111: istore #22
    //   113: goto -> 48
    //   116: ldc_w 1577238518
    //   119: ldc_w 1812625054
    //   122: ishl
    //   123: ldc_w -132689133
    //   126: ixor
    //   127: istore #22
    //   129: goto -> 628
    //   132: return
    //   133: iload #13
    //   135: iconst_1
    //   136: <illegal opcode> JNT : (II)Lpw;
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   146: checkcast pw
    //   149: astore #14
    //   151: aload #8
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_243;
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   163: dstore #15
    //   165: aload #8
    //   167: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_243;
    //   172: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   177: aload #8
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   184: dsub
    //   185: dstore #17
    //   187: aload #8
    //   189: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_243;
    //   194: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   199: dstore #19
    //   201: aload_0
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   207: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   212: <illegal opcode> JNT : (D)D
    //   217: d2f
    //   218: fload #9
    //   220: fmul
    //   221: fstore #21
    //   223: aload_0
    //   224: aload #6
    //   226: dload #15
    //   228: dload #17
    //   230: dload #19
    //   232: fload #11
    //   234: fload #21
    //   236: aload #14
    //   238: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDFFLjava/lang/Object;)V
    //   243: goto -> 100
    //   246: aload_0
    //   247: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   252: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   257: astore #7
    //   259: goto -> 100
    //   262: ldc_w -540506164
    //   265: istore #22
    //   267: goto -> 286
    //   270: ldc_w 1287820486
    //   273: ldc_w -140242535
    //   276: isub
    //   277: ldc_w -832796233
    //   280: ixor
    //   281: istore #22
    //   283: goto -> 881
    //   286: aload_0
    //   287: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   292: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   297: ifnull -> 583
    //   300: aload_0
    //   301: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   306: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   311: ifnonnull -> 845
    //   314: goto -> 583
    //   317: iload #22
    //   319: ldc_w 281509516
    //   322: isub
    //   323: ldc_w 686864715
    //   326: isub
    //   327: ldc_w 1500646646
    //   330: ixor
    //   331: ldc_w 515410726
    //   334: isub
    //   335: ldc_w 1583798585
    //   338: ixor
    //   339: ldc_w 702240361
    //   342: isub
    //   343: lookupswitch default -> 133, 127132068 -> 133, 425163450 -> 792
    //   368: ldc_w 1209883583
    //   371: ldc_w -1292779426
    //   374: isub
    //   375: ldc_w 1262043289
    //   378: ior
    //   379: ldc_w 2067494329
    //   382: iand
    //   383: istore #22
    //   385: goto -> 388
    //   388: iload #22
    //   390: ldc_w 300333573
    //   393: ixor
    //   394: ldc_w 258670348
    //   397: ixor
    //   398: ldc_w 1078272188
    //   401: isub
    //   402: ldc_w 641039992
    //   405: ixor
    //   406: ldc_w 604673831
    //   409: isub
    //   410: ldc_w 1711145543
    //   413: ixor
    //   414: lookupswitch default -> 246, -1698171870 -> 132, 391479194 -> 246
    //   440: aload_0
    //   441: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   446: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   451: d2f
    //   452: fstore_2
    //   453: <illegal opcode> JNT : ()J
    //   458: lstore_3
    //   459: aload_0
    //   460: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   465: lload_3
    //   466: fload_2
    //   467: <illegal opcode> test : (JF)Ljava/util/function/Predicate;
    //   472: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   477: pop
    //   478: aload_0
    //   479: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   484: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   489: ldc2_w 100.0
    //   492: ddiv
    //   493: d2f
    //   494: fstore #5
    //   496: aload_0
    //   497: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   502: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1060;
    //   507: <illegal opcode> JNT : ()Lnet/minecraft/class_2960;
    //   512: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_1044;
    //   517: astore #6
    //   519: aload #6
    //   521: ifnull -> 368
    //   524: aload #6
    //   526: <illegal opcode> JNT : (Ljava/lang/Object;)Lcom/mojang/blaze3d/textures/GpuTexture;
    //   531: ifnonnull -> 865
    //   534: goto -> 368
    //   537: return
    //   538: ldc_w -390263181
    //   541: ldc_w -1100386567
    //   544: ishr
    //   545: ldc_w -138975902
    //   548: ixor
    //   549: istore #22
    //   551: goto -> 48
    //   554: <illegal opcode> JNT : ()Z
    //   559: ifne -> 116
    //   562: return
    //   563: ldc_w -258648597
    //   566: ldc_w 1758992478
    //   569: ixor
    //   570: ldc_w 107517954
    //   573: ior
    //   574: ldc_w 795392651
    //   577: iand
    //   578: istore #22
    //   580: goto -> 317
    //   583: ldc_w 753889687
    //   586: ldc_w -38342033
    //   589: ishl
    //   590: ldc_w 284491752
    //   593: ior
    //   594: ldc_w 1593245693
    //   597: iand
    //   598: istore #22
    //   600: goto -> 628
    //   603: ldc_w -396760105
    //   606: ldc_w 886221841
    //   609: ldc_w 1948573051
    //   612: imul
    //   613: ishr
    //   614: ldc_w -1960388984
    //   617: ior
    //   618: ldc_w -1623795761
    //   621: iand
    //   622: istore #22
    //   624: goto -> 317
    //   627: return
    //   628: iload #22
    //   630: ldc_w 1473277192
    //   633: ixor
    //   634: ldc_w 1998186114
    //   637: isub
    //   638: ldc_w 598221957
    //   641: isub
    //   642: ldc_w 934216005
    //   645: iadd
    //   646: ldc_w 1013584396
    //   649: iadd
    //   650: ldc_w 565629993
    //   653: iadd
    //   654: lookupswitch default -> 537, 477211441 -> 554, 718609038 -> 440, 1244950355 -> 537
    //   688: aload #7
    //   690: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   695: ifeq -> 538
    //   698: aload #7
    //   700: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   705: checkcast go
    //   708: astore #8
    //   710: lload_3
    //   711: aload #8
    //   713: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   718: lsub
    //   719: l2f
    //   720: ldc_w 1000.0
    //   723: fdiv
    //   724: fstore #9
    //   726: fload #9
    //   728: fload_2
    //   729: fdiv
    //   730: fstore #10
    //   732: fload #10
    //   734: ldc_w 3.0
    //   737: fmul
    //   738: fconst_1
    //   739: <illegal opcode> JNT : (FF)F
    //   744: fload #5
    //   746: fmul
    //   747: fstore #11
    //   749: aload_0
    //   750: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   755: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   760: ifeq -> 825
    //   763: fload #10
    //   765: ldc_w 0.7
    //   768: fcmpl
    //   769: ifle -> 825
    //   772: fconst_1
    //   773: fload #10
    //   775: fsub
    //   776: ldc_w 0.3
    //   779: fdiv
    //   780: fstore #12
    //   782: fload #11
    //   784: fload #12
    //   786: fmul
    //   787: fstore #11
    //   789: goto -> 825
    //   792: iload #13
    //   794: iconst_0
    //   795: sipush #255
    //   798: <illegal opcode> JNT : (III)I
    //   803: istore #13
    //   805: iload #13
    //   807: ifgt -> 563
    //   810: goto -> 100
    //   813: fload #11
    //   815: ldc_w 0.01
    //   818: fcmpg
    //   819: ifgt -> 270
    //   822: goto -> 100
    //   825: ldc_w 1630386368
    //   828: ldc_w 304177348
    //   831: ior
    //   832: ldc_w -769744343
    //   835: ior
    //   836: ldc_w -564216193
    //   839: iand
    //   840: istore #22
    //   842: goto -> 881
    //   845: ldc_w 1699103886
    //   848: ldc_w -1892311421
    //   851: iushr
    //   852: ldc_w 1924375462
    //   855: ior
    //   856: ldc_w -135022666
    //   859: iand
    //   860: istore #22
    //   862: goto -> 628
    //   865: ldc_w 430988032
    //   868: ldc_w 1938366949
    //   871: iadd
    //   872: ldc_w 1669182932
    //   875: ixor
    //   876: istore #22
    //   878: goto -> 388
    //   881: iload #22
    //   883: ldc_w 1236113698
    //   886: iadd
    //   887: ldc_w 1309963151
    //   890: isub
    //   891: ldc_w 1210720669
    //   894: ixor
    //   895: ldc_w 1065258479
    //   898: ixor
    //   899: ldc_w 1622833777
    //   902: isub
    //   903: ldc_w 646778504
    //   906: isub
    //   907: lookupswitch default -> 3, 865846137 -> 813, 1514672998 -> 3
  }
  
  public void hgk(class_1044 paramclass_1044, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2, pw parampw) {
    // Byte code:
    //   0: goto -> 609
    //   3: ldc_w -1235297288
    //   6: ldc_w -22012370
    //   9: ldc_w 719300835
    //   12: iadd
    //   13: ishr
    //   14: ldc_w 2054915294
    //   17: ixor
    //   18: istore #21
    //   20: goto -> 617
    //   23: pop2
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   29: aload_1
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   35: aload_1
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_12137;
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lwh;
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   51: return
    //   52: fload #9
    //   54: f2d
    //   55: <illegal opcode> JNT : (D)D
    //   60: d2f
    //   61: fstore #11
    //   63: fload #9
    //   65: f2d
    //   66: <illegal opcode> JNT : (D)D
    //   71: d2f
    //   72: fstore #12
    //   74: iconst_4
    //   75: newarray double
    //   77: astore #13
    //   79: iconst_4
    //   80: newarray double
    //   82: astore #14
    //   84: iconst_4
    //   85: anewarray [F
    //   88: dup
    //   89: iconst_0
    //   90: iconst_2
    //   91: newarray float
    //   93: dup
    //   94: iconst_0
    //   95: fload #8
    //   97: fneg
    //   98: fastore
    //   99: dup
    //   100: iconst_1
    //   101: fload #8
    //   103: fneg
    //   104: fastore
    //   105: aastore
    //   106: dup
    //   107: iconst_1
    //   108: iconst_2
    //   109: newarray float
    //   111: dup
    //   112: iconst_0
    //   113: fload #8
    //   115: fastore
    //   116: dup
    //   117: iconst_1
    //   118: fload #8
    //   120: fneg
    //   121: fastore
    //   122: aastore
    //   123: dup
    //   124: iconst_2
    //   125: iconst_2
    //   126: newarray float
    //   128: dup
    //   129: iconst_0
    //   130: fload #8
    //   132: fastore
    //   133: dup
    //   134: iconst_1
    //   135: fload #8
    //   137: fastore
    //   138: aastore
    //   139: dup
    //   140: iconst_3
    //   141: iconst_2
    //   142: newarray float
    //   144: dup
    //   145: iconst_0
    //   146: fload #8
    //   148: fneg
    //   149: fastore
    //   150: dup
    //   151: iconst_1
    //   152: fload #8
    //   154: fastore
    //   155: aastore
    //   156: astore #15
    //   158: iconst_0
    //   159: istore #16
    //   161: goto -> 587
    //   164: <illegal opcode> JNT : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   174: checkcast xcl
    //   177: astore #16
    //   179: aload #16
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   186: aload #16
    //   188: iconst_4
    //   189: bipush #6
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;II)V
    //   196: aload #16
    //   198: aload #13
    //   200: iconst_0
    //   201: daload
    //   202: dload #4
    //   204: aload #14
    //   206: iconst_0
    //   207: daload
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;DDD)Lxcl;
    //   213: fconst_0
    //   214: fconst_1
    //   215: <illegal opcode> JNT : (Ljava/lang/Object;FF)Lxcl;
    //   220: aload #10
    //   222: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lxcl;
    //   227: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   232: istore #17
    //   234: aload #16
    //   236: aload #13
    //   238: iconst_1
    //   239: daload
    //   240: dload #4
    //   242: aload #14
    //   244: iconst_1
    //   245: daload
    //   246: <illegal opcode> JNT : (Ljava/lang/Object;DDD)Lxcl;
    //   251: fconst_1
    //   252: fconst_1
    //   253: <illegal opcode> JNT : (Ljava/lang/Object;FF)Lxcl;
    //   258: aload #10
    //   260: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lxcl;
    //   265: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   270: istore #18
    //   272: aload #16
    //   274: aload #13
    //   276: iconst_2
    //   277: daload
    //   278: dload #4
    //   280: aload #14
    //   282: iconst_2
    //   283: daload
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;DDD)Lxcl;
    //   289: fconst_1
    //   290: fconst_0
    //   291: <illegal opcode> JNT : (Ljava/lang/Object;FF)Lxcl;
    //   296: aload #10
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lxcl;
    //   303: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   308: istore #19
    //   310: aload #16
    //   312: aload #13
    //   314: iconst_3
    //   315: daload
    //   316: dload #4
    //   318: aload #14
    //   320: iconst_3
    //   321: daload
    //   322: <illegal opcode> JNT : (Ljava/lang/Object;DDD)Lxcl;
    //   327: fconst_0
    //   328: fconst_0
    //   329: <illegal opcode> JNT : (Ljava/lang/Object;FF)Lxcl;
    //   334: aload #10
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lxcl;
    //   341: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   346: istore #20
    //   348: aload #16
    //   350: iload #17
    //   352: iload #18
    //   354: iload #19
    //   356: iload #20
    //   358: <illegal opcode> JNT : (Ljava/lang/Object;IIII)V
    //   363: <illegal opcode> JNT : ()Lwh;
    //   368: aload_0
    //   369: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   374: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_276;
    //   379: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lwh;
    //   384: <illegal opcode> JNT : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   389: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lwh;
    //   394: aload #16
    //   396: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lwh;
    //   401: ldc_w 911098483
    //   404: dup
    //   405: imul
    //   406: ldc_w 324239273
    //   409: ixor
    //   410: ldc_w '⅁愾Ľℿ腁Ł⅁셀ℿ'
    //   413: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   418: checkcast java/lang/StringBuilder
    //   421: goto -> 495
    //   424: iload #16
    //   426: iconst_4
    //   427: if_icmpge -> 3
    //   430: aload #15
    //   432: iload #16
    //   434: aaload
    //   435: iconst_0
    //   436: faload
    //   437: fstore #17
    //   439: aload #15
    //   441: iload #16
    //   443: aaload
    //   444: iconst_1
    //   445: faload
    //   446: fstore #18
    //   448: aload #13
    //   450: iload #16
    //   452: dload_2
    //   453: fload #17
    //   455: fload #11
    //   457: fmul
    //   458: f2d
    //   459: dadd
    //   460: fload #18
    //   462: fload #12
    //   464: fmul
    //   465: f2d
    //   466: dsub
    //   467: dastore
    //   468: aload #14
    //   470: iload #16
    //   472: dload #6
    //   474: fload #17
    //   476: fload #12
    //   478: fmul
    //   479: f2d
    //   480: dadd
    //   481: fload #18
    //   483: fload #11
    //   485: fmul
    //   486: f2d
    //   487: dadd
    //   488: dastore
    //   489: iinc #16, 1
    //   492: goto -> 587
    //   495: swap
    //   496: ldc_w 1009259226
    //   499: ldc_w -1454614976
    //   502: imul
    //   503: bipush #9
    //   505: ior
    //   506: ldc_w 1145570351
    //   509: iand
    //   510: dup2
    //   511: if_icmpge -> 23
    //   514: pop
    //   515: dup2
    //   516: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   521: dup
    //   522: ldc 65535
    //   524: iand
    //   525: iconst_0
    //   526: ishr
    //   527: swap
    //   528: bipush #16
    //   530: ishl
    //   531: ior
    //   532: sipush #254
    //   535: isub
    //   536: dup
    //   537: ldc_w 57344
    //   540: iand
    //   541: bipush #13
    //   543: ishr
    //   544: swap
    //   545: iconst_3
    //   546: ishl
    //   547: ior
    //   548: sipush #166
    //   551: isub
    //   552: sipush #254
    //   555: isub
    //   556: i2c
    //   557: dup
    //   558: dup2_x2
    //   559: pop2
    //   560: dup2_x2
    //   561: dup2_x1
    //   562: pop2
    //   563: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   568: pop
    //   569: ldc_w -504989716
    //   572: dup
    //   573: dup
    //   574: ior
    //   575: iadd
    //   576: iconst_1
    //   577: ior
    //   578: ldc_w 135401479
    //   581: iand
    //   582: iadd
    //   583: swap
    //   584: goto -> 495
    //   587: ldc_w -1514619769
    //   590: ldc_w -968610768
    //   593: dup
    //   594: ior
    //   595: iand
    //   596: ldc_w -1139498534
    //   599: ior
    //   600: ldc_w -34086401
    //   603: iand
    //   604: istore #21
    //   606: goto -> 617
    //   609: ldc_w -1238528697
    //   612: istore #21
    //   614: goto -> 52
    //   617: iload #21
    //   619: ldc_w 1872104075
    //   622: iadd
    //   623: ldc_w 2124413066
    //   626: iadd
    //   627: ldc_w 531072991
    //   630: isub
    //   631: ldc_w 1279726674
    //   634: isub
    //   635: ldc_w 1388448813
    //   638: ixor
    //   639: ldc_w 869365470
    //   642: isub
    //   643: lookupswitch default -> 424, 557339674 -> 164, 952929717 -> 424
  }
  
  static {
    // Byte code:
    //   0: ldc_w -2034579909
    //   3: ldc_w 2030290614
    //   6: iadd
    //   7: sipush #263
    //   10: ior
    //   11: ldc_w 4272927
    //   14: iand
    //   15: anewarray java/lang/invoke/MethodHandle
    //   18: putstatic v.mvz : [Ljava/lang/invoke/MethodHandle;
    //   21: goto -> 105
    //   24: swap
    //   25: ldc_w -26629987
    //   28: ldc_w -470951322
    //   31: imul
    //   32: ldc_w -1475878775
    //   35: ixor
    //   36: dup2
    //   37: if_icmpge -> 135
    //   40: pop
    //   41: dup2
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   47: sipush #193
    //   50: ixor
    //   51: sipush #248
    //   54: iadd
    //   55: sipush #234
    //   58: ixor
    //   59: sipush #142
    //   62: iadd
    //   63: dup
    //   64: ldc 64512
    //   66: iand
    //   67: bipush #10
    //   69: ishr
    //   70: swap
    //   71: bipush #6
    //   73: ishl
    //   74: ior
    //   75: i2c
    //   76: dup
    //   77: dup2_x2
    //   78: pop2
    //   79: dup2_x2
    //   80: dup2_x1
    //   81: pop2
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   87: pop
    //   88: ldc_w -1922814448
    //   91: ldc_w -2021689324
    //   94: swap
    //   95: iand
    //   96: ldc_w -2057033711
    //   99: ixor
    //   100: iadd
    //   101: swap
    //   102: goto -> 24
    //   105: goto -> 108
    //   108: ldc_w 898767565
    //   111: ldc_w 984410055
    //   114: isub
    //   115: iconst_0
    //   116: ior
    //   117: ldc_w 85590168
    //   120: iand
    //   121: ldc_w 'ꩠ왠빠칠멠뙠'
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   129: checkcast java/lang/StringBuilder
    //   132: goto -> 24
    //   135: pop2
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   141: ldc_w 679315720
    //   144: dup
    //   145: isub
    //   146: iconst_0
    //   147: ixor
    //   148: ldc_w '甀础癀皀狀珀畀眀珀疀瑀狀眀畀瘀瓀'
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   156: checkcast java/lang/StringBuilder
    //   159: goto -> 181
    //   162: pop2
    //   163: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   168: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2960;
    //   173: putstatic v.tm : Lnet/minecraft/class_2960;
    //   176: iconst_0
    //   177: putstatic v.ow : Z
    //   180: return
    //   181: swap
    //   182: ldc_w -479621726
    //   185: ldc_w -746222860
    //   188: ixor
    //   189: bipush #16
    //   191: ior
    //   192: ldc_w -971796335
    //   195: iand
    //   196: dup2
    //   197: if_icmpge -> 162
    //   200: pop
    //   201: dup2
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   207: bipush #64
    //   209: ixor
    //   210: dup
    //   211: ldc 65472
    //   213: iand
    //   214: bipush #6
    //   216: ishr
    //   217: swap
    //   218: bipush #10
    //   220: ishl
    //   221: ior
    //   222: sipush #192
    //   225: isub
    //   226: dup
    //   227: iconst_0
    //   228: iand
    //   229: bipush #16
    //   231: ishr
    //   232: swap
    //   233: iconst_0
    //   234: ishl
    //   235: ior
    //   236: sipush #171
    //   239: isub
    //   240: i2c
    //   241: dup
    //   242: dup2_x2
    //   243: pop2
    //   244: dup2_x2
    //   245: dup2_x1
    //   246: pop2
    //   247: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   252: pop
    //   253: ldc_w -1163345743
    //   256: ldc_w -120311090
    //   259: isub
    //   260: ldc_w -1043034654
    //   263: ixor
    //   264: iadd
    //   265: swap
    //   266: goto -> 181
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1073
    //   3: bipush #59
    //   5: ixor
    //   6: goto -> 1350
    //   9: bipush #107
    //   11: goto -> 218
    //   14: ldc_w 765904414
    //   17: goto -> 1337
    //   20: iconst_0
    //   21: goto -> 1275
    //   24: isub
    //   25: goto -> 14
    //   28: isub
    //   29: goto -> 639
    //   32: ixor
    //   33: goto -> 662
    //   36: imul
    //   37: goto -> 606
    //   40: ior
    //   41: goto -> 870
    //   44: ldc_w 1588791659
    //   47: goto -> 710
    //   50: swap
    //   51: aastore
    //   52: goto -> 814
    //   55: ldc_w 1713854443
    //   58: goto -> 393
    //   61: ldc_w 226330090
    //   64: goto -> 737
    //   67: ixor
    //   68: goto -> 1020
    //   71: isub
    //   72: goto -> 167
    //   75: ishl
    //   76: ior
    //   77: goto -> 97
    //   80: iand
    //   81: bipush #9
    //   83: goto -> 1076
    //   86: ldc_w 1561735023
    //   89: goto -> 855
    //   92: ishl
    //   93: ior
    //   94: goto -> 952
    //   97: bipush #118
    //   99: isub
    //   100: goto -> 3
    //   103: goto -> 1020
    //   106: ior
    //   107: goto -> 1269
    //   110: iadd
    //   111: goto -> 103
    //   114: bipush #83
    //   116: goto -> 214
    //   119: ior
    //   120: goto -> 9
    //   123: ixor
    //   124: goto -> 397
    //   127: ixor
    //   128: goto -> 1214
    //   131: ldc_w 757690952
    //   134: goto -> 1290
    //   137: getstatic v.mvz : [Ljava/lang/invoke/MethodHandle;
    //   140: iload #10
    //   142: goto -> 1108
    //   145: ldc_w 139736051
    //   148: goto -> 673
    //   151: dup
    //   152: ldc_w 65024
    //   155: goto -> 80
    //   158: iadd
    //   159: goto -> 145
    //   162: bipush #93
    //   164: goto -> 71
    //   167: i2c
    //   168: goto -> 355
    //   171: aload_3
    //   172: iconst_0
    //   173: aaload
    //   174: checkcast java/lang/Integer
    //   177: invokevirtual intValue : ()I
    //   180: istore #4
    //   182: aload_3
    //   183: iconst_1
    //   184: aaload
    //   185: checkcast java/lang/String
    //   188: new java/lang/StringBuilder
    //   191: dup
    //   192: dup2_x1
    //   193: pop2
    //   194: invokespecial <init> : (Ljava/lang/String;)V
    //   197: ldc_w 1153773653
    //   200: goto -> 1184
    //   203: ishr
    //   204: swap
    //   205: bipush #10
    //   207: goto -> 1322
    //   210: iand
    //   211: goto -> 110
    //   214: iadd
    //   215: goto -> 1008
    //   218: iadd
    //   219: goto -> 571
    //   222: ishr
    //   223: swap
    //   224: iconst_4
    //   225: goto -> 92
    //   228: ldc_w 2071120628
    //   231: goto -> 1286
    //   234: ishr
    //   235: swap
    //   236: bipush #7
    //   238: goto -> 472
    //   241: isub
    //   242: goto -> 295
    //   245: ldc_w 910638424
    //   248: goto -> 324
    //   251: i2c
    //   252: goto -> 1235
    //   255: ldc_w 800666700
    //   258: goto -> 876
    //   261: dup
    //   262: getstatic v.mvz : [Ljava/lang/invoke/MethodHandle;
    //   265: swap
    //   266: iload #10
    //   268: goto -> 458
    //   271: ldc_w 800666700
    //   274: goto -> 158
    //   277: iand
    //   278: goto -> 20
    //   281: ldc_w 1923085298
    //   284: goto -> 1388
    //   287: isub
    //   288: goto -> 343
    //   291: iand
    //   292: goto -> 1047
    //   295: dup
    //   296: goto -> 722
    //   299: iand
    //   300: bipush #10
    //   302: goto -> 575
    //   305: ishr
    //   306: swap
    //   307: bipush #7
    //   309: goto -> 75
    //   312: isub
    //   313: goto -> 281
    //   316: ixor
    //   317: goto -> 600
    //   320: isub
    //   321: goto -> 349
    //   324: isub
    //   325: goto -> 55
    //   328: bipush #14
    //   330: ishr
    //   331: goto -> 1294
    //   334: iconst_1
    //   335: ior
    //   336: goto -> 372
    //   339: dup
    //   340: goto -> 527
    //   343: ldc_w 2071120628
    //   346: goto -> 389
    //   349: sipush #181
    //   352: goto -> 1124
    //   355: dup
    //   356: dup2_x2
    //   357: pop2
    //   358: dup2_x2
    //   359: dup2_x1
    //   360: pop2
    //   361: invokevirtual setCharAt : (IC)V
    //   364: goto -> 468
    //   367: isub
    //   368: iadd
    //   369: goto -> 334
    //   372: ldc_w 1080311937
    //   375: iand
    //   376: goto -> 790
    //   379: ishl
    //   380: goto -> 1104
    //   383: ldc_w 757690952
    //   386: goto -> 312
    //   389: isub
    //   390: goto -> 383
    //   393: iadd
    //   394: goto -> 499
    //   397: dup
    //   398: goto -> 668
    //   401: ior
    //   402: goto -> 505
    //   405: goto -> 884
    //   408: ixor
    //   409: goto -> 612
    //   412: dup_x1
    //   413: ixor
    //   414: goto -> 421
    //   417: ixor
    //   418: goto -> 884
    //   421: iushr
    //   422: goto -> 1300
    //   425: ldc 49152
    //   427: iand
    //   428: goto -> 328
    //   431: aload_0
    //   432: aload #7
    //   434: aload #5
    //   436: aload #6
    //   438: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   441: goto -> 261
    //   444: if_icmpge -> 677
    //   447: goto -> 464
    //   450: isub
    //   451: goto -> 255
    //   454: iadd
    //   455: goto -> 801
    //   458: ldc_w 1837989338
    //   461: goto -> 1306
    //   464: pop
    //   465: goto -> 1315
    //   468: pop
    //   469: goto -> 487
    //   472: ishl
    //   473: goto -> 119
    //   476: ixor
    //   477: goto -> 902
    //   480: dup2
    //   481: invokevirtual charAt : (I)C
    //   484: goto -> 493
    //   487: ldc_w -732013763
    //   490: goto -> 733
    //   493: bipush #116
    //   495: isub
    //   496: goto -> 1341
    //   499: ldc_w 1114117985
    //   502: goto -> 127
    //   505: sipush #186
    //   508: goto -> 1069
    //   511: ixor
    //   512: goto -> 162
    //   515: ldc_w 139736051
    //   518: goto -> 287
    //   521: ldc_w 1683226815
    //   524: goto -> 751
    //   527: dup2_x2
    //   528: pop2
    //   529: dup2_x2
    //   530: dup2_x1
    //   531: pop2
    //   532: invokevirtual setCharAt : (IC)V
    //   535: goto -> 1134
    //   538: iadd
    //   539: goto -> 521
    //   542: aload_0
    //   543: aload #7
    //   545: aload #5
    //   547: aload #6
    //   549: ldc v
    //   551: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   554: goto -> 261
    //   557: ldc_w 226330090
    //   560: goto -> 821
    //   563: iand
    //   564: goto -> 747
    //   567: ior
    //   568: goto -> 704
    //   571: iconst_3
    //   572: goto -> 805
    //   575: ishr
    //   576: swap
    //   577: bipush #6
    //   579: goto -> 628
    //   582: iand
    //   583: goto -> 850
    //   586: iadd
    //   587: goto -> 44
    //   590: ldc_w 65024
    //   593: goto -> 1346
    //   596: iconst_0
    //   597: goto -> 567
    //   600: ldc_w 431215922
    //   603: goto -> 24
    //   606: ldc_w -411264998
    //   609: goto -> 67
    //   612: sipush #198
    //   615: goto -> 320
    //   618: pop
    //   619: goto -> 480
    //   622: ldc_w 143685178
    //   625: goto -> 982
    //   628: ishl
    //   629: ior
    //   630: goto -> 794
    //   633: ldc_w 1588791659
    //   636: goto -> 1360
    //   639: bipush #69
    //   641: goto -> 841
    //   644: ldc_w 1683226815
    //   647: goto -> 586
    //   650: if_icmpge -> 1138
    //   653: goto -> 618
    //   656: sipush #199
    //   659: goto -> 511
    //   662: ldc_w 604235451
    //   665: goto -> 316
    //   668: ldc 65535
    //   670: goto -> 277
    //   673: isub
    //   674: goto -> 228
    //   677: pop2
    //   678: invokevirtual toString : ()Ljava/lang/String;
    //   681: astore #5
    //   683: aload_3
    //   684: iconst_2
    //   685: aaload
    //   686: checkcast java/lang/String
    //   689: new java/lang/StringBuilder
    //   692: dup
    //   693: dup2_x1
    //   694: pop2
    //   695: invokespecial <init> : (Ljava/lang/String;)V
    //   698: ldc_w -232370729
    //   701: goto -> 959
    //   704: ldc_w 33795
    //   707: goto -> 210
    //   710: isub
    //   711: goto -> 769
    //   714: isub
    //   715: goto -> 245
    //   718: dup2
    //   719: goto -> 444
    //   722: ldc_w 61440
    //   725: goto -> 1326
    //   728: ishl
    //   729: ior
    //   730: goto -> 1330
    //   733: dup
    //   734: goto -> 1384
    //   737: ixor
    //   738: goto -> 1098
    //   741: bipush #74
    //   743: isub
    //   744: goto -> 151
    //   747: iconst_0
    //   748: goto -> 40
    //   751: iadd
    //   752: goto -> 633
    //   755: aload_3
    //   756: iconst_4
    //   757: aaload
    //   758: checkcast java/lang/Integer
    //   761: invokevirtual intValue : ()I
    //   764: istore #10
    //   766: goto -> 137
    //   769: aaload
    //   770: goto -> 895
    //   773: astore_0
    //   774: new java/lang/invoke/MutableCallSite
    //   777: dup
    //   778: aload_0
    //   779: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   782: areturn
    //   783: dup2
    //   784: invokevirtual charAt : (I)C
    //   787: goto -> 1094
    //   790: iadd
    //   791: goto -> 405
    //   794: dup
    //   795: ldc_w 65534
    //   798: goto -> 845
    //   801: dup
    //   802: goto -> 590
    //   805: iadd
    //   806: goto -> 1090
    //   809: ishl
    //   810: ior
    //   811: goto -> 1224
    //   814: aload_2
    //   815: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   818: goto -> 773
    //   821: ixor
    //   822: goto -> 86
    //   825: ldc_w 1196353540
    //   828: goto -> 622
    //   831: iand
    //   832: bipush #9
    //   834: goto -> 305
    //   837: ishl
    //   838: goto -> 1265
    //   841: iadd
    //   842: goto -> 656
    //   845: iand
    //   846: iconst_1
    //   847: goto -> 1083
    //   850: bipush #6
    //   852: goto -> 203
    //   855: iadd
    //   856: goto -> 644
    //   859: sipush #163
    //   862: goto -> 241
    //   865: bipush #9
    //   867: goto -> 234
    //   870: ldc_w 1686002057
    //   873: goto -> 291
    //   876: iadd
    //   877: goto -> 515
    //   880: dup2
    //   881: goto -> 650
    //   884: swap
    //   885: dup
    //   886: invokevirtual length : ()I
    //   889: swap
    //   890: dup_x2
    //   891: pop
    //   892: goto -> 718
    //   895: dup
    //   896: ifnonnull -> 261
    //   899: goto -> 1210
    //   902: lookupswitch default -> 1058, 730960780 -> 1247, 755278092 -> 431, 1683558675 -> 431, 1833530915 -> 542, 1834098066 -> 1364
    //   952: dup
    //   953: ldc_w 65024
    //   956: goto -> 831
    //   959: ldc_w 1125392758
    //   962: goto -> 36
    //   965: bipush #16
    //   967: goto -> 1220
    //   970: ldc_w 889001026
    //   973: goto -> 1258
    //   976: iand
    //   977: bipush #12
    //   979: goto -> 222
    //   982: ishr
    //   983: goto -> 965
    //   986: ldc_w 1009645148
    //   989: goto -> 714
    //   992: ldc_w -100588389
    //   995: goto -> 1377
    //   998: ldc_w -1121118284
    //   1001: goto -> 563
    //   1004: pop
    //   1005: goto -> 992
    //   1008: sipush #143
    //   1011: goto -> 454
    //   1014: sipush #159
    //   1017: goto -> 28
    //   1020: swap
    //   1021: dup
    //   1022: invokevirtual length : ()I
    //   1025: swap
    //   1026: dup_x2
    //   1027: pop
    //   1028: goto -> 880
    //   1031: ldc_w 1397246845
    //   1034: goto -> 32
    //   1037: if_icmpge -> 1190
    //   1040: goto -> 1120
    //   1043: dup2
    //   1044: goto -> 1037
    //   1047: swap
    //   1048: dup
    //   1049: invokevirtual length : ()I
    //   1052: swap
    //   1053: dup_x2
    //   1054: pop
    //   1055: goto -> 1043
    //   1058: new java/lang/UnsupportedOperationException
    //   1061: dup
    //   1062: ldc_w 'Unsupported handle type!'
    //   1065: invokespecial <init> : (Ljava/lang/String;)V
    //   1068: athrow
    //   1069: ixor
    //   1070: goto -> 1014
    //   1073: goto -> 755
    //   1076: ishr
    //   1077: swap
    //   1078: bipush #7
    //   1080: goto -> 728
    //   1083: ishr
    //   1084: swap
    //   1085: bipush #15
    //   1087: goto -> 809
    //   1090: i2c
    //   1091: goto -> 339
    //   1094: dup
    //   1095: goto -> 425
    //   1098: ldc_w 1561735023
    //   1101: goto -> 538
    //   1104: ior
    //   1105: goto -> 859
    //   1108: ldc_w 1837989338
    //   1111: goto -> 450
    //   1114: dup
    //   1115: ldc 64512
    //   1117: goto -> 299
    //   1120: pop
    //   1121: goto -> 783
    //   1124: isub
    //   1125: goto -> 1231
    //   1128: ldc_w 1923085298
    //   1131: goto -> 1282
    //   1134: pop
    //   1135: goto -> 825
    //   1138: pop2
    //   1139: invokevirtual toString : ()Ljava/lang/String;
    //   1142: ldc v
    //   1144: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1147: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1150: astore #6
    //   1152: aload_3
    //   1153: iconst_3
    //   1154: aaload
    //   1155: checkcast java/lang/String
    //   1158: new java/lang/StringBuilder
    //   1161: dup
    //   1162: dup2_x1
    //   1163: pop2
    //   1164: invokespecial <init> : (Ljava/lang/String;)V
    //   1167: ldc_w -753867165
    //   1170: goto -> 998
    //   1173: ishr
    //   1174: swap
    //   1175: iconst_4
    //   1176: goto -> 837
    //   1179: ldc 65472
    //   1181: goto -> 582
    //   1184: ldc_w -254760255
    //   1187: goto -> 412
    //   1190: pop2
    //   1191: invokevirtual toString : ()Ljava/lang/String;
    //   1194: iconst_0
    //   1195: ldc v
    //   1197: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1200: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1203: astore #7
    //   1205: iload #4
    //   1207: goto -> 1031
    //   1210: pop
    //   1211: goto -> 171
    //   1214: ldc_w 672511793
    //   1217: goto -> 476
    //   1220: ixor
    //   1221: goto -> 1356
    //   1224: dup
    //   1225: ldc_w 61440
    //   1228: goto -> 976
    //   1231: dup
    //   1232: goto -> 1179
    //   1235: dup
    //   1236: dup2_x2
    //   1237: pop2
    //   1238: dup2_x2
    //   1239: dup2_x1
    //   1240: pop2
    //   1241: invokevirtual setCharAt : (IC)V
    //   1244: goto -> 1004
    //   1247: aload_0
    //   1248: aload #7
    //   1250: aload #6
    //   1252: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1255: goto -> 261
    //   1258: isub
    //   1259: goto -> 986
    //   1262: goto -> 1047
    //   1265: ior
    //   1266: goto -> 114
    //   1269: sipush #148
    //   1272: goto -> 123
    //   1275: ishr
    //   1276: swap
    //   1277: bipush #16
    //   1279: goto -> 379
    //   1282: iadd
    //   1283: goto -> 61
    //   1286: isub
    //   1287: goto -> 131
    //   1290: isub
    //   1291: goto -> 1128
    //   1294: swap
    //   1295: iconst_2
    //   1296: ishl
    //   1297: goto -> 106
    //   1300: sipush #3853
    //   1303: goto -> 417
    //   1306: isub
    //   1307: goto -> 271
    //   1310: bipush #12
    //   1312: goto -> 1173
    //   1315: dup2
    //   1316: invokevirtual charAt : (I)C
    //   1319: goto -> 741
    //   1322: ishl
    //   1323: goto -> 401
    //   1326: iand
    //   1327: goto -> 1310
    //   1330: sipush #133
    //   1333: isub
    //   1334: goto -> 1114
    //   1337: ixor
    //   1338: goto -> 970
    //   1341: bipush #52
    //   1343: goto -> 408
    //   1346: iand
    //   1347: goto -> 865
    //   1350: bipush #59
    //   1352: isub
    //   1353: goto -> 251
    //   1356: iadd
    //   1357: goto -> 1262
    //   1360: isub
    //   1361: goto -> 50
    //   1364: aload_0
    //   1365: aload #7
    //   1367: aload #5
    //   1369: aload #6
    //   1371: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1374: goto -> 261
    //   1377: dup
    //   1378: ldc_w 1701755416
    //   1381: goto -> 367
    //   1384: iand
    //   1385: goto -> 596
    //   1388: iadd
    //   1389: goto -> 557
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 549
    //   3: ldc_w 1202621267
    //   6: goto -> 729
    //   9: ixor
    //   10: goto -> 76
    //   13: new java/lang/UnsupportedOperationException
    //   16: dup
    //   17: ldc_w 'Unsupported handle type!'
    //   20: invokespecial <init> : (Ljava/lang/String;)V
    //   23: athrow
    //   24: isub
    //   25: goto -> 1125
    //   28: goto -> 1159
    //   31: sipush #187
    //   34: goto -> 375
    //   37: ixor
    //   38: goto -> 597
    //   41: iadd
    //   42: goto -> 869
    //   45: ishr
    //   46: swap
    //   47: bipush #15
    //   49: goto -> 780
    //   52: ixor
    //   53: goto -> 41
    //   56: ior
    //   57: goto -> 171
    //   60: ldc_w 1380875015
    //   63: goto -> 101
    //   66: ldc_w 63488
    //   69: goto -> 127
    //   72: isub
    //   73: goto -> 261
    //   76: sipush #221
    //   79: goto -> 72
    //   82: ixor
    //   83: goto -> 1037
    //   86: dup
    //   87: goto -> 558
    //   90: goto -> 1037
    //   93: iand
    //   94: goto -> 842
    //   97: isub
    //   98: goto -> 705
    //   101: iadd
    //   102: goto -> 981
    //   105: ldc_w 65024
    //   108: goto -> 930
    //   111: if_icmpge -> 1372
    //   114: goto -> 488
    //   117: ldc_w -1372979863
    //   120: goto -> 834
    //   123: ishl
    //   124: goto -> 56
    //   127: iand
    //   128: goto -> 909
    //   131: ixor
    //   132: goto -> 454
    //   135: dup2
    //   136: invokevirtual charAt : (I)C
    //   139: goto -> 415
    //   142: isub
    //   143: goto -> 243
    //   146: ishl
    //   147: goto -> 1092
    //   150: ishr
    //   151: swap
    //   152: bipush #7
    //   154: goto -> 973
    //   157: sipush #249
    //   160: goto -> 1104
    //   163: ior
    //   164: goto -> 679
    //   167: ixor
    //   168: goto -> 157
    //   171: sipush #169
    //   174: goto -> 97
    //   177: bipush #7
    //   179: goto -> 1026
    //   182: ishl
    //   183: goto -> 1155
    //   186: dup
    //   187: dup2_x2
    //   188: pop2
    //   189: dup2_x2
    //   190: dup2_x1
    //   191: pop2
    //   192: invokevirtual setCharAt : (IC)V
    //   195: goto -> 1137
    //   198: iadd
    //   199: goto -> 1366
    //   202: isub
    //   203: goto -> 784
    //   206: dup2
    //   207: invokevirtual charAt : (I)C
    //   210: goto -> 351
    //   213: isub
    //   214: goto -> 1020
    //   217: ldc_w 1083397076
    //   220: goto -> 692
    //   223: iadd
    //   224: goto -> 1062
    //   227: iload #11
    //   229: ifeq -> 275
    //   232: goto -> 1227
    //   235: ishl
    //   236: goto -> 872
    //   239: isub
    //   240: goto -> 904
    //   243: ldc_w 1245735210
    //   246: goto -> 994
    //   249: ixor
    //   250: goto -> 217
    //   253: ior
    //   254: goto -> 760
    //   257: ixor
    //   258: goto -> 737
    //   261: i2c
    //   262: goto -> 186
    //   265: iadd
    //   266: goto -> 327
    //   269: ldc_w 764231000
    //   272: goto -> 249
    //   275: dup
    //   276: getstatic v.mvz : [Ljava/lang/invoke/MethodHandle;
    //   279: swap
    //   280: iload #10
    //   282: goto -> 543
    //   285: ldc_w 799108169
    //   288: goto -> 202
    //   291: bipush #43
    //   293: goto -> 37
    //   296: ldc_w 2120476953
    //   299: goto -> 582
    //   302: ldc_w 65504
    //   305: goto -> 1276
    //   308: iand
    //   309: goto -> 1306
    //   312: ldc_w 880481198
    //   315: goto -> 800
    //   318: iadd
    //   319: goto -> 365
    //   322: bipush #9
    //   324: goto -> 150
    //   327: dup
    //   328: goto -> 302
    //   331: isub
    //   332: goto -> 1324
    //   335: iand
    //   336: goto -> 771
    //   339: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   342: goto -> 227
    //   345: ldc_w 60041833
    //   348: goto -> 788
    //   351: bipush #63
    //   353: iadd
    //   354: goto -> 86
    //   357: iconst_0
    //   358: goto -> 1201
    //   361: ixor
    //   362: goto -> 448
    //   365: ldc_w 634851158
    //   368: goto -> 642
    //   371: isub
    //   372: goto -> 269
    //   375: iadd
    //   376: goto -> 865
    //   379: ldc_w 79741667
    //   382: goto -> 331
    //   385: ldc_w -704075519
    //   388: goto -> 335
    //   391: pop
    //   392: goto -> 934
    //   395: ldc_w -2129946112
    //   398: goto -> 856
    //   401: i2c
    //   402: goto -> 431
    //   405: isub
    //   406: goto -> 1318
    //   409: ldc_w 2118327336
    //   412: goto -> 537
    //   415: bipush #12
    //   417: ixor
    //   418: goto -> 1310
    //   421: ishr
    //   422: swap
    //   423: iconst_5
    //   424: goto -> 123
    //   427: ixor
    //   428: goto -> 531
    //   431: dup
    //   432: dup2_x2
    //   433: pop2
    //   434: dup2_x2
    //   435: dup2_x1
    //   436: pop2
    //   437: invokevirtual setCharAt : (IC)V
    //   440: goto -> 391
    //   443: bipush #13
    //   445: goto -> 1002
    //   448: ldc_w 999811642
    //   451: goto -> 914
    //   454: ldc_w 1380875015
    //   457: goto -> 198
    //   460: ldc_w 1245735210
    //   463: goto -> 466
    //   466: ixor
    //   467: goto -> 345
    //   470: ldc_w 328830517
    //   473: goto -> 1422
    //   476: ldc_w 567809402
    //   479: goto -> 223
    //   482: ldc_w -192937984
    //   485: goto -> 82
    //   488: pop
    //   489: goto -> 1215
    //   492: ldc_w 1286833486
    //   495: goto -> 922
    //   498: iconst_0
    //   499: goto -> 602
    //   502: pop2
    //   503: invokevirtual toString : ()Ljava/lang/String;
    //   506: ldc v
    //   508: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   511: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   514: invokevirtual returnType : ()Ljava/lang/Class;
    //   517: astore #7
    //   519: aload_0
    //   520: aload #6
    //   522: aload #5
    //   524: aload #7
    //   526: iload #4
    //   528: goto -> 312
    //   531: sipush #208
    //   534: goto -> 1096
    //   537: ldc_w 507141432
    //   540: goto -> 886
    //   543: ldc_w 79741667
    //   546: goto -> 890
    //   549: goto -> 940
    //   552: sipush #217
    //   555: goto -> 213
    //   558: ldc_w 65534
    //   561: goto -> 1418
    //   564: ldc_w 1780802736
    //   567: goto -> 1118
    //   570: isub
    //   571: goto -> 476
    //   574: iconst_5
    //   575: goto -> 672
    //   578: iand
    //   579: goto -> 443
    //   582: isub
    //   583: goto -> 460
    //   586: swap
    //   587: dup
    //   588: invokevirtual length : ()I
    //   591: swap
    //   592: dup_x2
    //   593: pop
    //   594: goto -> 1114
    //   597: bipush #86
    //   599: goto -> 1230
    //   602: ishr
    //   603: swap
    //   604: bipush #16
    //   606: goto -> 838
    //   609: dup
    //   610: goto -> 66
    //   613: ishl
    //   614: goto -> 253
    //   617: ldc_w 999811642
    //   620: goto -> 405
    //   623: ishr
    //   624: swap
    //   625: bipush #7
    //   627: goto -> 1406
    //   630: if_icmpge -> 502
    //   633: goto -> 926
    //   636: ldc_w 65024
    //   639: goto -> 93
    //   642: ixor
    //   643: goto -> 1209
    //   646: iconst_1
    //   647: goto -> 45
    //   650: ldc_w -255120425
    //   653: goto -> 1293
    //   656: dup
    //   657: goto -> 636
    //   660: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   663: goto -> 227
    //   666: nop
    //   667: nop
    //   668: nop
    //   669: nop
    //   670: nop
    //   671: athrow
    //   672: ishr
    //   673: swap
    //   674: bipush #11
    //   676: goto -> 182
    //   679: sipush #13952
    //   682: goto -> 1302
    //   685: ishr
    //   686: swap
    //   687: bipush #13
    //   689: goto -> 235
    //   692: iadd
    //   693: goto -> 1234
    //   696: bipush #62
    //   698: goto -> 709
    //   701: pop
    //   702: goto -> 470
    //   705: i2c
    //   706: goto -> 717
    //   709: iadd
    //   710: goto -> 1197
    //   713: iand
    //   714: goto -> 498
    //   717: dup
    //   718: dup2_x2
    //   719: pop2
    //   720: dup2_x2
    //   721: dup2_x1
    //   722: pop2
    //   723: invokevirtual setCharAt : (IC)V
    //   726: goto -> 701
    //   729: ixor
    //   730: goto -> 296
    //   733: ishl
    //   734: goto -> 395
    //   737: iconst_1
    //   738: goto -> 52
    //   741: iand
    //   742: goto -> 177
    //   745: ldc_w 2017763880
    //   748: goto -> 1012
    //   751: ldc 65535
    //   753: goto -> 713
    //   756: iand
    //   757: goto -> 1205
    //   760: bipush #81
    //   762: goto -> 1314
    //   765: ldc_w 65528
    //   768: goto -> 756
    //   771: iadd
    //   772: goto -> 853
    //   775: ldc 65408
    //   777: goto -> 741
    //   780: ishl
    //   781: goto -> 1100
    //   784: aaload
    //   785: goto -> 987
    //   788: isub
    //   789: goto -> 1056
    //   792: ior
    //   793: goto -> 1108
    //   796: iconst_1
    //   797: goto -> 792
    //   800: iadd
    //   801: goto -> 963
    //   804: pop
    //   805: goto -> 28
    //   808: swap
    //   809: dup
    //   810: invokevirtual length : ()I
    //   813: swap
    //   814: dup_x2
    //   815: pop
    //   816: goto -> 1145
    //   819: ldc_w 816312896
    //   822: goto -> 570
    //   825: bipush #112
    //   827: goto -> 427
    //   830: ior
    //   831: goto -> 291
    //   834: iushr
    //   835: goto -> 357
    //   838: ishl
    //   839: goto -> 969
    //   842: bipush #9
    //   844: goto -> 623
    //   847: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   850: goto -> 227
    //   853: goto -> 586
    //   856: ixor
    //   857: goto -> 586
    //   860: bipush #90
    //   862: goto -> 265
    //   865: dup
    //   866: goto -> 751
    //   869: goto -> 808
    //   872: ior
    //   873: goto -> 552
    //   876: bipush #102
    //   878: iadd
    //   879: goto -> 977
    //   882: ixor
    //   883: goto -> 860
    //   886: ixor
    //   887: goto -> 796
    //   890: isub
    //   891: goto -> 745
    //   894: astore_0
    //   895: new java/lang/invoke/MutableCallSite
    //   898: dup
    //   899: aload_0
    //   900: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   903: areturn
    //   904: swap
    //   905: aastore
    //   906: goto -> 1399
    //   909: bipush #11
    //   911: goto -> 421
    //   914: isub
    //   915: goto -> 3
    //   918: iconst_0
    //   919: goto -> 163
    //   922: ishr
    //   923: goto -> 918
    //   926: pop
    //   927: goto -> 206
    //   930: iand
    //   931: goto -> 322
    //   934: ldc_w -299515924
    //   937: goto -> 117
    //   940: iconst_0
    //   941: istore #11
    //   943: aload_3
    //   944: iconst_4
    //   945: aaload
    //   946: checkcast java/lang/Integer
    //   949: invokevirtual intValue : ()I
    //   952: istore #10
    //   954: goto -> 1410
    //   957: ldc_w 60041833
    //   960: goto -> 1052
    //   963: ldc_w 1894638922
    //   966: goto -> 1078
    //   969: ior
    //   970: goto -> 1141
    //   973: ishl
    //   974: goto -> 1082
    //   977: dup
    //   978: goto -> 765
    //   981: ldc_w 1733629028
    //   984: goto -> 361
    //   987: dup
    //   988: ifnonnull -> 227
    //   991: goto -> 804
    //   994: ixor
    //   995: goto -> 957
    //   998: ixor
    //   999: goto -> 617
    //   1002: ishr
    //   1003: swap
    //   1004: iconst_3
    //   1005: goto -> 613
    //   1008: ixor
    //   1009: goto -> 1191
    //   1012: ixor
    //   1013: goto -> 60
    //   1016: ixor
    //   1017: goto -> 609
    //   1020: sipush #134
    //   1023: goto -> 882
    //   1026: ishr
    //   1027: swap
    //   1028: bipush #9
    //   1030: goto -> 146
    //   1033: dup2
    //   1034: goto -> 111
    //   1037: swap
    //   1038: dup
    //   1039: invokevirtual length : ()I
    //   1042: swap
    //   1043: dup_x2
    //   1044: pop
    //   1045: goto -> 1033
    //   1048: dup
    //   1049: goto -> 1086
    //   1052: isub
    //   1053: goto -> 285
    //   1056: ldc_w 799108169
    //   1059: goto -> 239
    //   1062: ldc_w 1024975315
    //   1065: goto -> 318
    //   1068: ldc_w 362750168
    //   1071: goto -> 371
    //   1074: pop
    //   1075: goto -> 135
    //   1078: iadd
    //   1079: goto -> 819
    //   1082: ior
    //   1083: goto -> 31
    //   1086: ldc_w 57344
    //   1089: goto -> 578
    //   1092: ior
    //   1093: goto -> 401
    //   1096: iadd
    //   1097: goto -> 1222
    //   1100: ior
    //   1101: goto -> 656
    //   1104: ixor
    //   1105: goto -> 1284
    //   1108: ldc_w 226769935
    //   1111: goto -> 308
    //   1114: dup2
    //   1115: goto -> 1131
    //   1118: ldc_w 298786215
    //   1121: isub
    //   1122: goto -> 733
    //   1125: sipush #222
    //   1128: goto -> 167
    //   1131: if_icmpge -> 1330
    //   1134: goto -> 1074
    //   1137: pop
    //   1138: goto -> 409
    //   1141: dup
    //   1142: goto -> 775
    //   1145: dup2
    //   1146: goto -> 630
    //   1149: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1152: goto -> 227
    //   1155: ior
    //   1156: goto -> 1048
    //   1159: aload_3
    //   1160: iconst_0
    //   1161: aaload
    //   1162: checkcast java/lang/Integer
    //   1165: invokevirtual intValue : ()I
    //   1168: istore #4
    //   1170: aload_3
    //   1171: iconst_1
    //   1172: aaload
    //   1173: checkcast java/lang/String
    //   1176: new java/lang/StringBuilder
    //   1179: dup
    //   1180: dup2_x1
    //   1181: pop2
    //   1182: invokespecial <init> : (Ljava/lang/String;)V
    //   1185: ldc_w 2006889449
    //   1188: goto -> 650
    //   1191: ldc_w 2120476953
    //   1194: goto -> 142
    //   1197: dup
    //   1198: goto -> 105
    //   1201: ior
    //   1202: goto -> 385
    //   1205: iconst_3
    //   1206: goto -> 685
    //   1209: ldc_w 1636078682
    //   1212: goto -> 1289
    //   1215: dup2
    //   1216: invokevirtual charAt : (I)C
    //   1219: goto -> 876
    //   1222: bipush #82
    //   1224: goto -> 1016
    //   1227: goto -> 1399
    //   1230: isub
    //   1231: goto -> 825
    //   1234: lookupswitch default -> 13, 98202596 -> 339, 145954414 -> 847, 552244802 -> 660, 1194263640 -> 1149
    //   1276: iand
    //   1277: goto -> 574
    //   1280: ixor
    //   1281: goto -> 696
    //   1284: bipush #121
    //   1286: goto -> 1280
    //   1289: isub
    //   1290: goto -> 1068
    //   1293: ishl
    //   1294: goto -> 482
    //   1297: bipush #57
    //   1299: goto -> 9
    //   1302: iand
    //   1303: goto -> 808
    //   1306: iadd
    //   1307: goto -> 90
    //   1310: iconst_0
    //   1311: goto -> 24
    //   1314: iadd
    //   1315: goto -> 1297
    //   1318: ldc_w 1202621267
    //   1321: goto -> 1008
    //   1324: ldc_w 2017763880
    //   1327: goto -> 131
    //   1330: pop2
    //   1331: invokevirtual toString : ()Ljava/lang/String;
    //   1334: iconst_0
    //   1335: ldc v
    //   1337: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1340: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1343: astore #6
    //   1345: aload_3
    //   1346: iconst_3
    //   1347: aaload
    //   1348: checkcast java/lang/String
    //   1351: new java/lang/StringBuilder
    //   1354: dup
    //   1355: dup2_x1
    //   1356: pop2
    //   1357: invokespecial <init> : (Ljava/lang/String;)V
    //   1360: ldc_w -765987858
    //   1363: goto -> 492
    //   1366: ldc_w 1733629028
    //   1369: goto -> 998
    //   1372: pop2
    //   1373: invokevirtual toString : ()Ljava/lang/String;
    //   1376: astore #5
    //   1378: aload_3
    //   1379: iconst_2
    //   1380: aaload
    //   1381: checkcast java/lang/String
    //   1384: new java/lang/StringBuilder
    //   1387: dup
    //   1388: dup2_x1
    //   1389: pop2
    //   1390: invokespecial <init> : (Ljava/lang/String;)V
    //   1393: ldc_w -1765767731
    //   1396: goto -> 564
    //   1399: aload_2
    //   1400: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1403: goto -> 894
    //   1406: ishl
    //   1407: goto -> 830
    //   1410: getstatic v.mvz : [Ljava/lang/invoke/MethodHandle;
    //   1413: iload #10
    //   1415: goto -> 379
    //   1418: iand
    //   1419: goto -> 646
    //   1422: dup
    //   1423: goto -> 257
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\v.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */