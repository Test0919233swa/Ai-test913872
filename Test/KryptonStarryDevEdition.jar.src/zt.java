import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_243;

public class zt extends usf {
  public static double fm;
  
  public static double gy;
  
  public static double uu;
  
  public static int eq;
  
  public zf qo;
  
  public zf ylq;
  
  public gr gxt;
  
  public gr ha;
  
  public gr ovf;
  
  public gr tgx;
  
  public dc ydr;
  
  public gr zjf;
  
  public gr zui;
  
  public gr owc;
  
  public static final MethodHandle[] dqb = new MethodHandle[24442447 + -1238259242 ^ 0xB7A6A17B];
  
  public zt() {
    // Byte code:
    //   0: goto -> 397
    //   3: iload_1
    //   4: ldc 72912744
    //   6: ixor
    //   7: ldc 1812428825
    //   9: iadd
    //   10: ldc 504636409
    //   12: isub
    //   13: ldc 1179240588
    //   15: ixor
    //   16: ldc 1721561187
    //   18: iadd
    //   19: ldc 59659036
    //   21: ixor
    //   22: lookupswitch default -> 2410, -1855901742 -> 1947, -1522079439 -> 1050, 105764616 -> 2410, 241734128 -> 2454, 283107717 -> 745, 1153449193 -> 1987, 1460437726 -> 1333
    //   88: swap
    //   89: ldc -1970557276
    //   91: ldc -1353582284
    //   93: dup_x1
    //   94: iadd
    //   95: ior
    //   96: ldc -1075970058
    //   98: ixor
    //   99: dup2
    //   100: if_icmpge -> 2614
    //   103: pop
    //   104: dup2
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   110: bipush #112
    //   112: isub
    //   113: sipush #130
    //   116: ixor
    //   117: sipush #150
    //   120: isub
    //   121: bipush #43
    //   123: iadd
    //   124: dup
    //   125: ldc 65534
    //   127: iand
    //   128: iconst_1
    //   129: ishr
    //   130: swap
    //   131: bipush #15
    //   133: ishl
    //   134: ior
    //   135: i2c
    //   136: dup
    //   137: dup2_x2
    //   138: pop2
    //   139: dup2_x2
    //   140: dup2_x1
    //   141: pop2
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   147: pop
    //   148: ldc 735754405
    //   150: dup
    //   151: iand
    //   152: iconst_0
    //   153: ior
    //   154: ldc -2145303021
    //   156: iand
    //   157: iadd
    //   158: swap
    //   159: goto -> 88
    //   162: swap
    //   163: ldc -1222909592
    //   165: ldc 2047310051
    //   167: imul
    //   168: ldc 691642152
    //   170: ixor
    //   171: dup2
    //   172: if_icmpge -> 2364
    //   175: pop
    //   176: dup2
    //   177: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   182: bipush #69
    //   184: isub
    //   185: bipush #23
    //   187: iadd
    //   188: sipush #229
    //   191: isub
    //   192: dup
    //   193: ldc 64512
    //   195: iand
    //   196: bipush #10
    //   198: ishr
    //   199: swap
    //   200: bipush #6
    //   202: ishl
    //   203: ior
    //   204: sipush #167
    //   207: iadd
    //   208: i2c
    //   209: dup
    //   210: dup2_x2
    //   211: pop2
    //   212: dup2_x2
    //   213: dup2_x1
    //   214: pop2
    //   215: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   220: pop
    //   221: ldc 2087035680
    //   223: ldc 43448550
    //   225: iushr
    //   226: iconst_1
    //   227: ior
    //   228: ldc -200923053
    //   230: iand
    //   231: iadd
    //   232: swap
    //   233: goto -> 162
    //   236: ldc -623977291
    //   238: ldc 1593631921
    //   240: ixor
    //   241: ldc -2062132446
    //   243: ixor
    //   244: istore_1
    //   245: goto -> 2274
    //   248: swap
    //   249: ldc -382464786
    //   251: ldc 447178311
    //   253: iand
    //   254: bipush #40
    //   256: ior
    //   257: ldc -242736598
    //   259: iand
    //   260: dup2
    //   261: if_icmpge -> 556
    //   264: pop
    //   265: dup2
    //   266: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   271: dup
    //   272: ldc 64512
    //   274: iand
    //   275: bipush #10
    //   277: ishr
    //   278: swap
    //   279: bipush #6
    //   281: ishl
    //   282: ior
    //   283: bipush #86
    //   285: ixor
    //   286: bipush #95
    //   288: iadd
    //   289: bipush #22
    //   291: isub
    //   292: sipush #181
    //   295: isub
    //   296: i2c
    //   297: dup
    //   298: dup2_x2
    //   299: pop2
    //   300: dup2_x2
    //   301: dup2_x1
    //   302: pop2
    //   303: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   308: pop
    //   309: ldc -1046618430
    //   311: ldc -762369041
    //   313: imul
    //   314: iconst_1
    //   315: ior
    //   316: ldc 545288769
    //   318: iand
    //   319: iadd
    //   320: swap
    //   321: goto -> 236
    //   324: swap
    //   325: ldc -1074863484
    //   327: ldc -1544256879
    //   329: iushr
    //   330: sipush #24551
    //   333: ixor
    //   334: dup2
    //   335: if_icmpge -> 2583
    //   338: pop
    //   339: dup2
    //   340: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   345: bipush #59
    //   347: iadd
    //   348: bipush #112
    //   350: ixor
    //   351: sipush #181
    //   354: ixor
    //   355: dup
    //   356: ldc 65534
    //   358: iand
    //   359: iconst_1
    //   360: ishr
    //   361: swap
    //   362: bipush #15
    //   364: ishl
    //   365: ior
    //   366: bipush #95
    //   368: ixor
    //   369: i2c
    //   370: dup
    //   371: dup2_x2
    //   372: pop2
    //   373: dup2_x2
    //   374: dup2_x1
    //   375: pop2
    //   376: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   381: pop
    //   382: ldc -1729436658
    //   384: ldc -641601361
    //   386: iadd
    //   387: iconst_1
    //   388: ior
    //   389: ldc 22086467
    //   391: iand
    //   392: iadd
    //   393: swap
    //   394: goto -> 324
    //   397: ldc -310941262
    //   399: istore_1
    //   400: goto -> 1540
    //   403: swap
    //   404: ldc 927125967
    //   406: ldc -246377717
    //   408: ixor
    //   409: bipush #34
    //   411: ior
    //   412: ldc 151783463
    //   414: iand
    //   415: dup2
    //   416: if_icmpge -> 1761
    //   419: pop
    //   420: dup2
    //   421: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   426: sipush #222
    //   429: iadd
    //   430: bipush #20
    //   432: isub
    //   433: bipush #49
    //   435: ixor
    //   436: bipush #34
    //   438: ixor
    //   439: sipush #133
    //   442: ixor
    //   443: i2c
    //   444: dup
    //   445: dup2_x2
    //   446: pop2
    //   447: dup2_x2
    //   448: dup2_x1
    //   449: pop2
    //   450: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   455: pop
    //   456: ldc 818033451
    //   458: ldc 1011120673
    //   460: ixor
    //   461: iconst_1
    //   462: ior
    //   463: ldc -215972175
    //   465: iand
    //   466: iadd
    //   467: swap
    //   468: goto -> 483
    //   471: ldc 807637803
    //   473: ldc 1101950405
    //   475: iand
    //   476: ldc 1801515123
    //   478: ixor
    //   479: istore_1
    //   480: goto -> 2274
    //   483: ldc 1586230230
    //   485: ldc -932405868
    //   487: iand
    //   488: ldc -1747834563
    //   490: ixor
    //   491: istore_1
    //   492: goto -> 2274
    //   495: pop2
    //   496: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   501: iconst_1
    //   502: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   507: checkcast gr
    //   510: ldc 1397578561
    //   512: ldc -1605846680
    //   514: ior
    //   515: iconst_0
    //   516: ior
    //   517: ldc 203554960
    //   519: iand
    //   520: ldc '逃氂᠂ᰂ栃?ࠂᰂ栃? 氂ᰂ搂?㐂 찂栃㐂⠂氂搂ం?찂栃氂㠂㐂。ᐂ栃?ࠂᰂ栃⠂氂?ࠂ'
    //   522: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   527: checkcast java/lang/StringBuilder
    //   530: goto -> 236
    //   533: ldc 2029617509
    //   535: dup
    //   536: isub
    //   537: ldc -877738428
    //   539: ixor
    //   540: istore_1
    //   541: goto -> 2274
    //   544: ldc -105531077
    //   546: ldc 1971033150
    //   548: iushr
    //   549: ldc 411008940
    //   551: ixor
    //   552: istore_1
    //   553: goto -> 3
    //   556: ldc -1289983950
    //   558: dup
    //   559: iand
    //   560: ldc 156307906
    //   562: ior
    //   563: ldc -1720500741
    //   565: iand
    //   566: istore_1
    //   567: goto -> 3
    //   570: swap
    //   571: ldc 1676184213
    //   573: ldc 539731146
    //   575: ishl
    //   576: bipush #9
    //   578: ior
    //   579: ldc 164891071
    //   581: iand
    //   582: dup2
    //   583: if_icmpge -> 2670
    //   586: pop
    //   587: dup2
    //   588: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   593: dup
    //   594: ldc 65024
    //   596: iand
    //   597: bipush #9
    //   599: ishr
    //   600: swap
    //   601: bipush #7
    //   603: ishl
    //   604: ior
    //   605: iconst_1
    //   606: iadd
    //   607: bipush #27
    //   609: isub
    //   610: bipush #24
    //   612: ixor
    //   613: sipush #211
    //   616: iadd
    //   617: i2c
    //   618: dup
    //   619: dup2_x2
    //   620: pop2
    //   621: dup2_x2
    //   622: dup2_x1
    //   623: pop2
    //   624: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   629: pop
    //   630: ldc 514768888
    //   632: ldc -1702376783
    //   634: ixor
    //   635: iconst_1
    //   636: ior
    //   637: ldc 1895828023
    //   639: iand
    //   640: iadd
    //   641: swap
    //   642: goto -> 570
    //   645: swap
    //   646: ldc -1120627248
    //   648: dup
    //   649: ishr
    //   650: bipush #42
    //   652: ior
    //   653: sipush #238
    //   656: iand
    //   657: dup2
    //   658: if_icmpge -> 2849
    //   661: pop
    //   662: dup2
    //   663: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   668: dup
    //   669: ldc 65504
    //   671: iand
    //   672: iconst_5
    //   673: ishr
    //   674: swap
    //   675: bipush #11
    //   677: ishl
    //   678: ior
    //   679: dup
    //   680: ldc 57344
    //   682: iand
    //   683: bipush #13
    //   685: ishr
    //   686: swap
    //   687: iconst_3
    //   688: ishl
    //   689: ior
    //   690: dup
    //   691: ldc 65528
    //   693: iand
    //   694: iconst_3
    //   695: ishr
    //   696: swap
    //   697: bipush #13
    //   699: ishl
    //   700: ior
    //   701: dup
    //   702: ldc 65408
    //   704: iand
    //   705: bipush #7
    //   707: ishr
    //   708: swap
    //   709: bipush #9
    //   711: ishl
    //   712: ior
    //   713: bipush #83
    //   715: ixor
    //   716: i2c
    //   717: dup
    //   718: dup2_x2
    //   719: pop2
    //   720: dup2_x2
    //   721: dup2_x1
    //   722: pop2
    //   723: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   728: pop
    //   729: ldc -1206761543
    //   731: ldc -1292709271
    //   733: ldc -714861764
    //   735: ishl
    //   736: ishr
    //   737: ldc -1206761544
    //   739: ixor
    //   740: iadd
    //   741: swap
    //   742: goto -> 533
    //   745: pop2
    //   746: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   751: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   756: putfield zjf : Lgr;
    //   759: aload_0
    //   760: ldc -694059733
    //   762: dup
    //   763: ishl
    //   764: ldc 199841792
    //   766: ixor
    //   767: ldc '紑ℒ㤒ഒ㤒䴒礑ﴑ㤒ﴑ㤒ഒ┒ℒ'
    //   769: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   774: checkcast java/lang/StringBuilder
    //   777: goto -> 162
    //   780: ldc 1722663622
    //   782: ldc 1908909949
    //   784: iadd
    //   785: ldc 630917033
    //   787: ior
    //   788: ldc -1210323025
    //   790: iand
    //   791: istore_1
    //   792: goto -> 2274
    //   795: swap
    //   796: ldc 1962495073
    //   798: ldc 448073509
    //   800: isub
    //   801: iconst_0
    //   802: ior
    //   803: ldc -1516765111
    //   805: iand
    //   806: dup2
    //   807: if_icmpge -> 495
    //   810: pop
    //   811: dup2
    //   812: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   817: sipush #168
    //   820: ixor
    //   821: sipush #213
    //   824: ixor
    //   825: sipush #228
    //   828: ixor
    //   829: sipush #193
    //   832: ixor
    //   833: bipush #102
    //   835: ixor
    //   836: i2c
    //   837: dup
    //   838: dup2_x2
    //   839: pop2
    //   840: dup2_x2
    //   841: dup2_x1
    //   842: pop2
    //   843: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   848: pop
    //   849: ldc -1889176323
    //   851: dup
    //   852: ixor
    //   853: iconst_1
    //   854: ixor
    //   855: iadd
    //   856: swap
    //   857: goto -> 795
    //   860: swap
    //   861: ldc 1706333254
    //   863: ldc 367339239
    //   865: imul
    //   866: iconst_1
    //   867: ior
    //   868: ldc 157810907
    //   870: iand
    //   871: dup2
    //   872: if_icmpge -> 1180
    //   875: pop
    //   876: dup2
    //   877: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   882: bipush #13
    //   884: ixor
    //   885: bipush #106
    //   887: isub
    //   888: dup
    //   889: iconst_0
    //   890: iand
    //   891: bipush #16
    //   893: ishr
    //   894: swap
    //   895: iconst_0
    //   896: ishl
    //   897: ior
    //   898: dup
    //   899: ldc 65532
    //   901: iand
    //   902: iconst_2
    //   903: ishr
    //   904: swap
    //   905: bipush #14
    //   907: ishl
    //   908: ior
    //   909: sipush #202
    //   912: isub
    //   913: i2c
    //   914: dup
    //   915: dup2_x2
    //   916: pop2
    //   917: dup2_x2
    //   918: dup2_x1
    //   919: pop2
    //   920: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   925: pop
    //   926: ldc -119713083
    //   928: ldc 333940023
    //   930: ldc 1979461538
    //   932: iushr
    //   933: iushr
    //   934: iconst_1
    //   935: ior
    //   936: ldc 334504197
    //   938: iand
    //   939: iadd
    //   940: swap
    //   941: goto -> 860
    //   944: ldc -1109066140
    //   946: ldc 1291575928
    //   948: iushr
    //   949: ldc -114632966
    //   951: ixor
    //   952: istore_1
    //   953: goto -> 2274
    //   956: ldc -2001722574
    //   958: ldc -460687266
    //   960: iushr
    //   961: ldc -1893431177
    //   963: ixor
    //   964: istore_1
    //   965: goto -> 3
    //   968: swap
    //   969: ldc -928313139
    //   971: ldc 2095981555
    //   973: dup
    //   974: iushr
    //   975: imul
    //   976: iconst_4
    //   977: ior
    //   978: ldc -2130172604
    //   980: iand
    //   981: dup2
    //   982: if_icmpge -> 2713
    //   985: pop
    //   986: dup2
    //   987: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   992: sipush #212
    //   995: isub
    //   996: bipush #87
    //   998: isub
    //   999: bipush #72
    //   1001: iadd
    //   1002: dup
    //   1003: ldc 32768
    //   1005: iand
    //   1006: bipush #15
    //   1008: ishr
    //   1009: swap
    //   1010: iconst_1
    //   1011: ishl
    //   1012: ior
    //   1013: dup
    //   1014: ldc 65472
    //   1016: iand
    //   1017: bipush #6
    //   1019: ishr
    //   1020: swap
    //   1021: bipush #10
    //   1023: ishl
    //   1024: ior
    //   1025: i2c
    //   1026: dup
    //   1027: dup2_x2
    //   1028: pop2
    //   1029: dup2_x2
    //   1030: dup2_x1
    //   1031: pop2
    //   1032: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1037: pop
    //   1038: ldc 699974016
    //   1040: dup
    //   1041: ishr
    //   1042: ldc 699974017
    //   1044: ixor
    //   1045: iadd
    //   1046: swap
    //   1047: goto -> 968
    //   1050: pop2
    //   1051: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1056: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   1061: putfield ha : Lgr;
    //   1064: aload_0
    //   1065: ldc 494152136
    //   1067: ldc 321984084
    //   1069: iand
    //   1070: ldc 288358464
    //   1072: ixor
    //   1073: ldc '׿䏿㷿ꗿꗿ俿懿凿䏿'
    //   1075: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1080: checkcast java/lang/StringBuilder
    //   1083: goto -> 570
    //   1086: ldc 1376817080
    //   1088: ldc -1013935643
    //   1090: iadd
    //   1091: ldc 1220565570
    //   1093: ior
    //   1094: ldc_w -101426469
    //   1097: iand
    //   1098: istore_1
    //   1099: goto -> 3
    //   1102: swap
    //   1103: ldc_w -1185448544
    //   1106: ldc_w -709850702
    //   1109: ishr
    //   1110: sipush #-4491
    //   1113: ixor
    //   1114: dup2
    //   1115: if_icmpge -> 956
    //   1118: pop
    //   1119: dup2
    //   1120: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1125: sipush #143
    //   1128: iadd
    //   1129: bipush #110
    //   1131: iadd
    //   1132: dup
    //   1133: ldc 65532
    //   1135: iand
    //   1136: iconst_2
    //   1137: ishr
    //   1138: swap
    //   1139: bipush #14
    //   1141: ishl
    //   1142: ior
    //   1143: sipush #213
    //   1146: ixor
    //   1147: sipush #156
    //   1150: iadd
    //   1151: i2c
    //   1152: dup
    //   1153: dup2_x2
    //   1154: pop2
    //   1155: dup2_x2
    //   1156: dup2_x1
    //   1157: pop2
    //   1158: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1163: pop
    //   1164: ldc_w 603016469
    //   1167: ldc_w -1550678637
    //   1170: iadd
    //   1171: ldc_w -947662167
    //   1174: ixor
    //   1175: iadd
    //   1176: swap
    //   1177: goto -> 944
    //   1180: pop2
    //   1181: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1186: dconst_1
    //   1187: ldc2_w 20.0
    //   1190: ldc2_w 6.0
    //   1193: dconst_1
    //   1194: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   1199: checkcast dc
    //   1202: putfield ydr : Ldc;
    //   1205: aload_0
    //   1206: ldc_w 1319016474
    //   1209: ldc_w -579974395
    //   1212: swap
    //   1213: iadd
    //   1214: iconst_0
    //   1215: ior
    //   1216: ldc_w -762249120
    //   1219: iand
    //   1220: ldc_w 'yL_ZW[PJ'
    //   1223: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1228: checkcast java/lang/StringBuilder
    //   1231: goto -> 795
    //   1234: swap
    //   1235: ldc_w -179916458
    //   1238: ldc_w -821358006
    //   1241: dup
    //   1242: iand
    //   1243: iushr
    //   1244: bipush #8
    //   1246: ior
    //   1247: ldc_w -1082096036
    //   1250: iand
    //   1251: dup2
    //   1252: if_icmpge -> 1583
    //   1255: pop
    //   1256: dup2
    //   1257: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1262: bipush #19
    //   1264: ixor
    //   1265: dup
    //   1266: ldc 64512
    //   1268: iand
    //   1269: bipush #10
    //   1271: ishr
    //   1272: swap
    //   1273: bipush #6
    //   1275: ishl
    //   1276: ior
    //   1277: dup
    //   1278: ldc 32768
    //   1280: iand
    //   1281: bipush #15
    //   1283: ishr
    //   1284: swap
    //   1285: iconst_1
    //   1286: ishl
    //   1287: ior
    //   1288: sipush #165
    //   1291: isub
    //   1292: dup
    //   1293: iconst_0
    //   1294: iand
    //   1295: bipush #16
    //   1297: ishr
    //   1298: swap
    //   1299: iconst_0
    //   1300: ishl
    //   1301: ior
    //   1302: i2c
    //   1303: dup
    //   1304: dup2_x2
    //   1305: pop2
    //   1306: dup2_x2
    //   1307: dup2_x1
    //   1308: pop2
    //   1309: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1314: pop
    //   1315: ldc_w -983441921
    //   1318: ldc_w -1361950191
    //   1321: iand
    //   1322: iconst_0
    //   1323: ior
    //   1324: ldc_w 1647449421
    //   1327: iand
    //   1328: iadd
    //   1329: swap
    //   1330: goto -> 1234
    //   1333: pop2
    //   1334: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1339: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   1344: putfield owc : Lgr;
    //   1347: aload_0
    //   1348: bipush #10
    //   1350: anewarray qee
    //   1353: dup
    //   1354: iconst_0
    //   1355: aload_0
    //   1356: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   1361: aastore
    //   1362: dup
    //   1363: iconst_1
    //   1364: aload_0
    //   1365: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   1370: aastore
    //   1371: dup
    //   1372: iconst_2
    //   1373: aload_0
    //   1374: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1379: aastore
    //   1380: dup
    //   1381: iconst_3
    //   1382: aload_0
    //   1383: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1388: aastore
    //   1389: dup
    //   1390: iconst_4
    //   1391: aload_0
    //   1392: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1397: aastore
    //   1398: dup
    //   1399: iconst_5
    //   1400: aload_0
    //   1401: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1406: aastore
    //   1407: dup
    //   1408: bipush #6
    //   1410: aload_0
    //   1411: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1416: aastore
    //   1417: dup
    //   1418: bipush #7
    //   1420: aload_0
    //   1421: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1426: aastore
    //   1427: dup
    //   1428: bipush #8
    //   1430: aload_0
    //   1431: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1436: aastore
    //   1437: dup
    //   1438: bipush #9
    //   1440: aload_0
    //   1441: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1446: aastore
    //   1447: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   1452: return
    //   1453: swap
    //   1454: ldc_w 111062672
    //   1457: ldc_w -1813237946
    //   1460: ldc_w -1210107251
    //   1463: ixor
    //   1464: iushr
    //   1465: bipush #12
    //   1467: ior
    //   1468: ldc_w -24172497
    //   1471: iand
    //   1472: dup2
    //   1473: if_icmpge -> 2125
    //   1476: pop
    //   1477: dup2
    //   1478: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1483: sipush #198
    //   1486: iadd
    //   1487: dup
    //   1488: ldc 65532
    //   1490: iand
    //   1491: iconst_2
    //   1492: ishr
    //   1493: swap
    //   1494: bipush #14
    //   1496: ishl
    //   1497: ior
    //   1498: bipush #48
    //   1500: ixor
    //   1501: sipush #165
    //   1504: ixor
    //   1505: sipush #156
    //   1508: iadd
    //   1509: i2c
    //   1510: dup
    //   1511: dup2_x2
    //   1512: pop2
    //   1513: dup2_x2
    //   1514: dup2_x1
    //   1515: pop2
    //   1516: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1521: pop
    //   1522: ldc_w -1055238234
    //   1525: ldc_w 1855916224
    //   1528: iadd
    //   1529: iconst_1
    //   1530: ior
    //   1531: ldc_w 1342313753
    //   1534: iand
    //   1535: iadd
    //   1536: swap
    //   1537: goto -> 1453
    //   1540: aload_0
    //   1541: ldc_w -1812770228
    //   1544: dup
    //   1545: iushr
    //   1546: ldc_w 606005
    //   1549: ixor
    //   1550: ldc_w ' v~dh d~tvXjdN'
    //   1553: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1558: checkcast java/lang/StringBuilder
    //   1561: goto -> 324
    //   1564: ldc_w -218146810
    //   1567: ldc_w -7808957
    //   1570: ishl
    //   1571: ldc_w 152055108
    //   1574: ior
    //   1575: ldc_w 1527807822
    //   1578: iand
    //   1579: istore_1
    //   1580: goto -> 2274
    //   1583: pop2
    //   1584: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1589: iconst_0
    //   1590: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1595: checkcast gr
    //   1598: ldc_w -1592596213
    //   1601: dup
    //   1602: ior
    //   1603: iconst_0
    //   1604: ior
    //   1605: ldc_w 1119880932
    //   1608: iand
    //   1609: ldc_w 'sUCRNCEJOCHRGEECHREIJITOHURCGB'
    //   1612: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1617: checkcast java/lang/StringBuilder
    //   1620: goto -> 1564
    //   1623: pop2
    //   1624: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1629: iconst_1
    //   1630: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1635: checkcast gr
    //   1638: ldc_w 1763922048
    //   1641: ldc_w 939769673
    //   1644: ior
    //   1645: iconst_0
    //   1646: ior
    //   1647: ldc_w 524310
    //   1650: iand
    //   1651: ldc_w '뀁ꀃ䀃뀃ꀃ䀃뀃瀂〇瀂뀃怃〇ဃ쀃考〇䀂뀃怃ဂ怃〇瀂뀃怃〇。ဂ쀃逃怃瀂ꀃ怃〇 퀃瀃'
    //   1654: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1659: checkcast java/lang/StringBuilder
    //   1662: goto -> 533
    //   1665: swap
    //   1666: ldc_w 1523888233
    //   1669: ldc_w -1479025981
    //   1672: ixor
    //   1673: bipush #37
    //   1675: ior
    //   1676: ldc_w 43816053
    //   1679: iand
    //   1680: dup2
    //   1681: if_icmpge -> 2163
    //   1684: pop
    //   1685: dup2
    //   1686: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1691: dup
    //   1692: ldc_w 65520
    //   1695: iand
    //   1696: iconst_4
    //   1697: ishr
    //   1698: swap
    //   1699: bipush #12
    //   1701: ishl
    //   1702: ior
    //   1703: sipush #224
    //   1706: ixor
    //   1707: bipush #107
    //   1709: ixor
    //   1710: dup
    //   1711: ldc_w 65535
    //   1714: iand
    //   1715: iconst_0
    //   1716: ishr
    //   1717: swap
    //   1718: bipush #16
    //   1720: ishl
    //   1721: ior
    //   1722: dup
    //   1723: ldc_w 65535
    //   1726: iand
    //   1727: iconst_0
    //   1728: ishr
    //   1729: swap
    //   1730: bipush #16
    //   1732: ishl
    //   1733: ior
    //   1734: i2c
    //   1735: dup
    //   1736: dup2_x2
    //   1737: pop2
    //   1738: dup2_x2
    //   1739: dup2_x1
    //   1740: pop2
    //   1741: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1746: pop
    //   1747: ldc_w 1335335590
    //   1750: dup
    //   1751: iadd
    //   1752: ldc_w -1624296115
    //   1755: ixor
    //   1756: iadd
    //   1757: swap
    //   1758: goto -> 780
    //   1761: ldc_w 277968127
    //   1764: dup
    //   1765: ldc_w -1828580969
    //   1768: ishl
    //   1769: ixor
    //   1770: ldc_w 843880809
    //   1773: ixor
    //   1774: istore_1
    //   1775: goto -> 3
    //   1778: swap
    //   1779: ldc_w -1636767015
    //   1782: ldc_w -1330927598
    //   1785: ishl
    //   1786: ldc_w -1419509749
    //   1789: ixor
    //   1790: dup2
    //   1791: if_icmpge -> 1623
    //   1794: pop
    //   1795: dup2
    //   1796: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1801: bipush #74
    //   1803: iadd
    //   1804: bipush #103
    //   1806: iadd
    //   1807: dup
    //   1808: ldc 65532
    //   1810: iand
    //   1811: iconst_2
    //   1812: ishr
    //   1813: swap
    //   1814: bipush #14
    //   1816: ishl
    //   1817: ior
    //   1818: dup
    //   1819: iconst_0
    //   1820: iand
    //   1821: bipush #16
    //   1823: ishr
    //   1824: swap
    //   1825: iconst_0
    //   1826: ishl
    //   1827: ior
    //   1828: dup
    //   1829: iconst_0
    //   1830: iand
    //   1831: bipush #16
    //   1833: ishr
    //   1834: swap
    //   1835: iconst_0
    //   1836: ishl
    //   1837: ior
    //   1838: i2c
    //   1839: dup
    //   1840: dup2_x2
    //   1841: pop2
    //   1842: dup2_x2
    //   1843: dup2_x1
    //   1844: pop2
    //   1845: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1850: pop
    //   1851: ldc_w -693567762
    //   1854: ldc_w 1602086766
    //   1857: ishr
    //   1858: ldc_w -42334
    //   1861: ixor
    //   1862: iadd
    //   1863: swap
    //   1864: goto -> 1778
    //   1867: swap
    //   1868: ldc_w 1084574987
    //   1871: ldc_w 1451772141
    //   1874: ldc_w -240754960
    //   1877: ior
    //   1878: ishl
    //   1879: ldc_w 1610612790
    //   1882: ixor
    //   1883: dup2
    //   1884: if_icmpge -> 1086
    //   1887: pop
    //   1888: dup2
    //   1889: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1894: bipush #110
    //   1896: ixor
    //   1897: bipush #83
    //   1899: ixor
    //   1900: iconst_0
    //   1901: iadd
    //   1902: dup
    //   1903: ldc 57344
    //   1905: iand
    //   1906: bipush #13
    //   1908: ishr
    //   1909: swap
    //   1910: iconst_3
    //   1911: ishl
    //   1912: ior
    //   1913: bipush #71
    //   1915: isub
    //   1916: i2c
    //   1917: dup
    //   1918: dup2_x2
    //   1919: pop2
    //   1920: dup2_x2
    //   1921: dup2_x1
    //   1922: pop2
    //   1923: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1928: pop
    //   1929: ldc_w 783809495
    //   1932: ldc_w 1088270246
    //   1935: ixor
    //   1936: iconst_1
    //   1937: ior
    //   1938: ldc_w 293609473
    //   1941: iand
    //   1942: iadd
    //   1943: swap
    //   1944: goto -> 471
    //   1947: pop2
    //   1948: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1953: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   1958: putfield gxt : Lgr;
    //   1961: aload_0
    //   1962: ldc_w -1861581028
    //   1965: ldc_w 1154286840
    //   1968: iushr
    //   1969: sipush #145
    //   1972: ixor
    //   1973: ldc_w 'ÓćßóćëￏWċį'
    //   1976: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1981: checkcast java/lang/StringBuilder
    //   1984: goto -> 1778
    //   1987: pop2
    //   1988: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1993: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   1998: putfield ovf : Lgr;
    //   2001: aload_0
    //   2002: ldc_w -671201175
    //   2005: ldc_w -663662598
    //   2008: isub
    //   2009: iconst_0
    //   2010: ior
    //   2011: ldc_w 2097280
    //   2014: iand
    //   2015: ldc_w 'णඃഃ຃'
    //   2018: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2023: checkcast java/lang/StringBuilder
    //   2026: goto -> 968
    //   2029: swap
    //   2030: ldc_w 1027269608
    //   2033: dup
    //   2034: ishr
    //   2035: bipush #12
    //   2037: ior
    //   2038: ldc_w -1467826163
    //   2041: iand
    //   2042: dup2
    //   2043: if_icmpge -> 2215
    //   2046: pop
    //   2047: dup2
    //   2048: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2053: bipush #94
    //   2055: ixor
    //   2056: dup
    //   2057: ldc_w 49152
    //   2060: iand
    //   2061: bipush #14
    //   2063: ishr
    //   2064: swap
    //   2065: iconst_2
    //   2066: ishl
    //   2067: ior
    //   2068: dup
    //   2069: ldc 65472
    //   2071: iand
    //   2072: bipush #6
    //   2074: ishr
    //   2075: swap
    //   2076: bipush #10
    //   2078: ishl
    //   2079: ior
    //   2080: dup
    //   2081: ldc 64512
    //   2083: iand
    //   2084: bipush #10
    //   2086: ishr
    //   2087: swap
    //   2088: bipush #6
    //   2090: ishl
    //   2091: ior
    //   2092: sipush #193
    //   2095: iadd
    //   2096: i2c
    //   2097: dup
    //   2098: dup2_x2
    //   2099: pop2
    //   2100: dup2_x2
    //   2101: dup2_x1
    //   2102: pop2
    //   2103: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2108: pop
    //   2109: ldc_w -2037686659
    //   2112: ldc_w 1971862730
    //   2115: ior
    //   2116: ldc_w -141852930
    //   2119: ixor
    //   2120: iadd
    //   2121: swap
    //   2122: goto -> 2029
    //   2125: pop2
    //   2126: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2131: iconst_0
    //   2132: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   2137: checkcast gr
    //   2140: ldc_w 1667980362
    //   2143: dup
    //   2144: iand
    //   2145: ldc_w 1667980362
    //   2148: ixor
    //   2149: ldc_w '䀮쀫쀪怪‪(‫耨䀨怪쀫‪+耨䀪ꀨ쀫‪쀫怪耨‪怫(%耨‪䀪쀫怫怨+ꀫ쀨怪‪쀫쀪( 怫耨䀪'
    //   2152: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2157: checkcast java/lang/StringBuilder
    //   2160: goto -> 471
    //   2163: ldc_w 735921504
    //   2166: ldc_w -1285081786
    //   2169: isub
    //   2170: ldc_w -282961257
    //   2173: ixor
    //   2174: istore_1
    //   2175: goto -> 3
    //   2178: pop2
    //   2179: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2184: iconst_m1
    //   2185: <illegal opcode> JNT : ()Lyb;
    //   2190: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   2193: aload_0
    //   2194: ldc_w -1863132834
    //   2197: dup
    //   2198: isub
    //   2199: iconst_0
    //   2200: ixor
    //   2201: ldc_w 'ǱȯȵȧãȻȱȻȽ'
    //   2204: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2209: checkcast java/lang/StringBuilder
    //   2212: goto -> 88
    //   2215: pop2
    //   2216: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2221: sipush #130
    //   2224: bipush #100
    //   2226: sipush #255
    //   2229: bipush #60
    //   2231: <illegal opcode> JNT : (Ljava/lang/Object;IIII)Ljava/lang/Object;
    //   2236: checkcast zf
    //   2239: putfield ylq : Lzf;
    //   2242: aload_0
    //   2243: ldc_w 2036931765
    //   2246: ldc_w 603114228
    //   2249: ldc_w 1086763428
    //   2252: imul
    //   2253: ishr
    //   2254: iconst_0
    //   2255: ior
    //   2256: ldc_w 1207108738
    //   2259: iand
    //   2260: ldc_w '찒ထထᐑ☑㈑訒퀒⠑∑⠑⸑'
    //   2263: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2268: checkcast java/lang/StringBuilder
    //   2271: goto -> 1234
    //   2274: iload_1
    //   2275: ldc_w 1522321853
    //   2278: ixor
    //   2279: ldc_w 86560016
    //   2282: iadd
    //   2283: ldc_w 481423253
    //   2286: iadd
    //   2287: ldc_w 557218851
    //   2290: ixor
    //   2291: ldc_w 633836249
    //   2294: ixor
    //   2295: ldc_w 1844316942
    //   2298: isub
    //   2299: lookupswitch default -> 248, -1480228557 -> 1665, -382005120 -> 1867, -108493738 -> 2494, 194281132 -> 248, 901953589 -> 403, 1211045718 -> 645, 1402152791 -> 1102
    //   2364: pop2
    //   2365: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2370: iconst_1
    //   2371: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   2376: checkcast gr
    //   2379: ldc_w 339001347
    //   2382: ldc_w -428955804
    //   2385: ldc_w -500064425
    //   2388: isub
    //   2389: ixor
    //   2390: iconst_0
    //   2391: ior
    //   2392: ldc_w -860741391
    //   2395: iand
    //   2396: ldc_w 'ﳺﭶךּﭶפֿךּﱊצּﬢﭺﱊﭪﭦﭾﭪ﬚ﭦﭾﭪךּﱊﭶﬢךּﭦךּﬦﱊﭪﭦךּ﬎'
    //   2399: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2404: checkcast java/lang/StringBuilder
    //   2407: goto -> 944
    //   2410: pop2
    //   2411: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2416: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   2421: putfield zui : Lgr;
    //   2424: aload_0
    //   2425: ldc_w 2039419339
    //   2428: ldc_w 284764456
    //   2431: dup_x1
    //   2432: imul
    //   2433: iushr
    //   2434: iconst_0
    //   2435: ior
    //   2436: ldc_w -400045427
    //   2439: iand
    //   2440: ldc_w 'ﯕﱱﲡﲭﱉﮁ﯁ﱑﱽﱝﲭﱉﱅ'
    //   2443: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2448: checkcast java/lang/StringBuilder
    //   2451: goto -> 1453
    //   2454: pop2
    //   2455: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2460: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   2465: putfield tgx : Lgr;
    //   2468: aload_0
    //   2469: ldc_w -98366314
    //   2472: ldc_w -413677434
    //   2475: iushr
    //   2476: ldc_w 65571890
    //   2479: ixor
    //   2480: ldc_w 'җԫԛՋПҿԫԻԣԿկ'
    //   2483: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2488: checkcast java/lang/StringBuilder
    //   2491: goto -> 860
    //   2494: swap
    //   2495: ldc_w 1126137302
    //   2498: ldc_w -1965752786
    //   2501: ishl
    //   2502: ldc_w -545947613
    //   2505: ixor
    //   2506: dup2
    //   2507: if_icmpge -> 544
    //   2510: pop
    //   2511: dup2
    //   2512: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2517: bipush #14
    //   2519: ixor
    //   2520: bipush #75
    //   2522: ixor
    //   2523: dup
    //   2524: ldc_w 65520
    //   2527: iand
    //   2528: iconst_4
    //   2529: ishr
    //   2530: swap
    //   2531: bipush #12
    //   2533: ishl
    //   2534: ior
    //   2535: dup
    //   2536: ldc_w 61440
    //   2539: iand
    //   2540: bipush #12
    //   2542: ishr
    //   2543: swap
    //   2544: iconst_4
    //   2545: ishl
    //   2546: ior
    //   2547: bipush #99
    //   2549: ixor
    //   2550: i2c
    //   2551: dup
    //   2552: dup2_x2
    //   2553: pop2
    //   2554: dup2_x2
    //   2555: dup2_x1
    //   2556: pop2
    //   2557: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2562: pop
    //   2563: ldc_w 100042406
    //   2566: ldc_w -1519030076
    //   2569: ldc_w -210702659
    //   2572: imul
    //   2573: imul
    //   2574: ldc_w -59736903
    //   2577: ixor
    //   2578: iadd
    //   2579: swap
    //   2580: goto -> 1564
    //   2583: pop2
    //   2584: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2589: ldc_w 573141266
    //   2592: ldc_w 223436895
    //   2595: isub
    //   2596: ldc_w 349704371
    //   2599: ixor
    //   2600: ldc_w '缕輖✖἖䜖᜖鼖霖４编輖眖伖✖᜖鼖䜖弖✖４鼖輖ܖ伖✖᜖鼖眖輖윖４뜖䜖鼖㼖４弖ܖ漖἖䜖漖㜖４䜖漖἖䜖᜖ܖ鼖眖輖'
    //   2603: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2608: checkcast java/lang/StringBuilder
    //   2611: goto -> 2755
    //   2614: pop2
    //   2615: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2620: sipush #130
    //   2623: bipush #100
    //   2625: sipush #255
    //   2628: sipush #220
    //   2631: <illegal opcode> JNT : (Ljava/lang/Object;IIII)Ljava/lang/Object;
    //   2636: checkcast zf
    //   2639: putfield qo : Lzf;
    //   2642: aload_0
    //   2643: ldc_w 1600951543
    //   2646: dup
    //   2647: ldc_w -629547777
    //   2650: iand
    //   2651: ixor
    //   2652: ldc_w 84148224
    //   2655: ixor
    //   2656: ldc_w 'ﾼ㾶羵ﾶ㾴羵뾷ﾉ뾾뾵ﾴ뾵羲'
    //   2659: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2664: checkcast java/lang/StringBuilder
    //   2667: goto -> 2029
    //   2670: pop2
    //   2671: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2676: iconst_1
    //   2677: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   2682: checkcast gr
    //   2685: ldc_w 937284104
    //   2688: ldc_w -635350720
    //   2691: swap
    //   2692: iushr
    //   2693: iconst_0
    //   2694: ior
    //   2695: ldc_w 352361478
    //   2698: iand
    //   2699: ldc_w 'ￛ\\b￬+/4-5￬-￬4)￬)$-+￬51-+￬/5.'
    //   2702: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2707: checkcast java/lang/StringBuilder
    //   2710: goto -> 483
    //   2713: pop2
    //   2714: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2719: iconst_1
    //   2720: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   2725: checkcast gr
    //   2728: ldc_w 149454819
    //   2731: ldc_w 1934303682
    //   2734: iushr
    //   2735: iconst_0
    //   2736: ior
    //   2737: ldc_w -1195352063
    //   2740: iand
    //   2741: ldc_w 'ැ໠ྐ࿰ภ຀ຠ๰રຐ໠ຠ๠રຠ࿰ર࿰ะ໠ર๰ຠ๐໰ภ๐ເરྰเྀภ࿰ภเ๐'
    //   2744: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2749: checkcast java/lang/StringBuilder
    //   2752: goto -> 780
    //   2755: swap
    //   2756: ldc_w -612855294
    //   2759: ldc_w 1962006620
    //   2762: isub
    //   2763: bipush #49
    //   2765: ior
    //   2766: ldc_w -2127494091
    //   2769: iand
    //   2770: dup2
    //   2771: if_icmpge -> 2178
    //   2774: pop
    //   2775: dup2
    //   2776: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2781: bipush #64
    //   2783: ixor
    //   2784: sipush #173
    //   2787: iadd
    //   2788: dup
    //   2789: ldc 65408
    //   2791: iand
    //   2792: bipush #7
    //   2794: ishr
    //   2795: swap
    //   2796: bipush #9
    //   2798: ishl
    //   2799: ior
    //   2800: dup
    //   2801: ldc 64512
    //   2803: iand
    //   2804: bipush #10
    //   2806: ishr
    //   2807: swap
    //   2808: bipush #6
    //   2810: ishl
    //   2811: ior
    //   2812: dup
    //   2813: ldc 64512
    //   2815: iand
    //   2816: bipush #10
    //   2818: ishr
    //   2819: swap
    //   2820: bipush #6
    //   2822: ishl
    //   2823: ior
    //   2824: i2c
    //   2825: dup
    //   2826: dup2_x2
    //   2827: pop2
    //   2828: dup2_x2
    //   2829: dup2_x1
    //   2830: pop2
    //   2831: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2836: pop
    //   2837: ldc_w -685037752
    //   2840: dup
    //   2841: isub
    //   2842: iconst_1
    //   2843: ixor
    //   2844: iadd
    //   2845: swap
    //   2846: goto -> 2755
    //   2849: ldc_w 49160917
    //   2852: ldc_w -94186380
    //   2855: dup
    //   2856: ishl
    //   2857: ishl
    //   2858: ldc_w -1093140325
    //   2861: ixor
    //   2862: istore_1
    //   2863: goto -> 3
  }
  
  public void mg() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   12: return
  }
  
  public void q() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: return
    //   10: goto -> 3
  }
  
  @bd
  public void jw(wy paramwy) {
    // Byte code:
    //   0: goto -> 51
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   14: ifnull -> 225
    //   17: aload_0
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   28: ifnonnull -> 35
    //   31: goto -> 225
    //   34: return
    //   35: ldc_w -1900365487
    //   38: ldc_w 1447503285
    //   41: imul
    //   42: ldc_w -628027002
    //   45: ixor
    //   46: istore #4
    //   48: goto -> 164
    //   51: ldc_w -1735142789
    //   54: istore #4
    //   56: goto -> 3
    //   59: aload_2
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   65: ifeq -> 245
    //   68: aload_2
    //   69: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   74: checkcast net/minecraft/class_1657
    //   77: astore_3
    //   78: aload_3
    //   79: aload_0
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   90: if_acmpeq -> 104
    //   93: aload_0
    //   94: aload_3
    //   95: aload_1
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    //   101: goto -> 104
    //   104: goto -> 59
    //   107: aload_0
    //   108: aload_0
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   119: aload_1
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    //   125: aload_0
    //   126: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   131: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   136: ifeq -> 245
    //   139: aload_0
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   155: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   160: astore_2
    //   161: goto -> 59
    //   164: iload #4
    //   166: ldc_w 1676621744
    //   169: isub
    //   170: ldc_w 1662145398
    //   173: isub
    //   174: ldc_w 275452861
    //   177: ixor
    //   178: ldc_w 1604019862
    //   181: isub
    //   182: ldc_w 80058129
    //   185: iadd
    //   186: ldc_w 1455817248
    //   189: isub
    //   190: lookupswitch default -> 107, -1353686238 -> 34, -802997637 -> 107, 300573840 -> 224
    //   224: return
    //   225: ldc_w 1509162799
    //   228: ldc_w -324260311
    //   231: ldc_w 1596585239
    //   234: ishr
    //   235: ior
    //   236: ldc_w 1695633233
    //   239: ixor
    //   240: istore #4
    //   242: goto -> 164
    //   245: ldc_w -467848170
    //   248: ldc_w -1294940161
    //   251: iand
    //   252: ldc_w 394834592
    //   255: ior
    //   256: ldc_w 2005662625
    //   259: iand
    //   260: istore #4
    //   262: goto -> 164
  }
  
  public void fn(class_1657 paramclass_1657, wy paramwy) {
    // Byte code:
    //   0: goto -> 50
    //   3: aload_1
    //   4: <illegal opcode> JNT : ()Lnet/minecraft/class_1268;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   14: astore_3
    //   15: aload_1
    //   16: <illegal opcode> JNT : ()Lnet/minecraft/class_1268;
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   26: astore #4
    //   28: aload_0
    //   29: aload_3
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   35: ifne -> 53
    //   38: aload_0
    //   39: aload #4
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   46: ifne -> 53
    //   49: return
    //   50: goto -> 3
    //   53: aload_0
    //   54: aload_1
    //   55: aload_2
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    //   61: return
  }
  
  public boolean dt(class_1799 paramclass_1799) {
    // Byte code:
    //   0: goto -> 11
    //   3: iconst_1
    //   4: goto -> 18
    //   7: iconst_0
    //   8: goto -> 18
    //   11: ldc_w -1884465593
    //   14: istore_2
    //   15: goto -> 161
    //   18: ireturn
    //   19: aload_1
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   25: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   30: if_acmpeq -> 172
    //   33: aload_1
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   39: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   44: if_acmpeq -> 172
    //   47: aload_1
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   53: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   58: if_acmpne -> 124
    //   61: goto -> 172
    //   64: iload_2
    //   65: ldc_w 799359393
    //   68: isub
    //   69: ldc_w 1134691869
    //   72: isub
    //   73: ldc_w 1424580763
    //   76: iadd
    //   77: ldc_w 1440451452
    //   80: isub
    //   81: ldc_w 602333087
    //   84: iadd
    //   85: ldc_w 917567604
    //   88: isub
    //   89: lookupswitch default -> 19, -2113149611 -> 7, 294227200 -> 3, 1152923385 -> 19
    //   124: ldc_w 728566504
    //   127: ldc_w 427427499
    //   130: iand
    //   131: ldc_w 134705353
    //   134: ior
    //   135: ldc_w -1457523251
    //   138: iand
    //   139: istore_2
    //   140: goto -> 64
    //   143: ldc_w 969296488
    //   146: ldc_w 2259871
    //   149: dup2
    //   150: ishr
    //   151: isub
    //   152: iand
    //   153: ldc_w -877033371
    //   156: ixor
    //   157: istore_2
    //   158: goto -> 64
    //   161: aload_1
    //   162: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   167: ifeq -> 143
    //   170: iconst_0
    //   171: ireturn
    //   172: ldc_w -1526259708
    //   175: dup
    //   176: ishr
    //   177: ldc_w 143464564
    //   180: ior
    //   181: ldc_w -1666245131
    //   184: iand
    //   185: istore_2
    //   186: goto -> 64
  }
  
  public void ttp(class_1657 paramclass_1657, wy paramwy) {
    // Byte code:
    //   0: goto -> 551
    //   3: ldc_w -212413144
    //   6: ldc_w 875895613
    //   9: iadd
    //   10: ldc_w -502953501
    //   13: ixor
    //   14: istore #51
    //   16: goto -> 959
    //   19: aload #26
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   26: aload #26
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   33: aload #26
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   40: sipush #255
    //   43: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   48: checkcast pw
    //   51: goto -> 506
    //   54: aload_0
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   65: goto -> 1596
    //   68: iload #51
    //   70: ldc_w 113745893
    //   73: isub
    //   74: ldc_w 995724950
    //   77: iadd
    //   78: ldc_w 948710535
    //   81: isub
    //   82: ldc_w 1066587793
    //   85: isub
    //   86: ldc_w 2016642744
    //   89: iadd
    //   90: ldc_w 254343294
    //   93: ixor
    //   94: lookupswitch default -> 952, 243129205 -> 952, 1431672891 -> 19
    //   120: ldc_w -20911071
    //   123: ldc_w -911919867
    //   126: isub
    //   127: ldc_w -371224625
    //   130: ixor
    //   131: istore #51
    //   133: goto -> 1465
    //   136: aload #45
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   143: ifeq -> 3
    //   146: aload #45
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   153: checkcast net/minecraft/class_1297
    //   156: astore #46
    //   158: aload #46
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_238;
    //   165: ldc2_w 0.3
    //   168: <illegal opcode> JNT : (Ljava/lang/Object;D)Lnet/minecraft/class_238;
    //   173: astore #47
    //   175: aload #47
    //   177: aload #40
    //   179: aload #41
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Optional;
    //   186: astore #48
    //   188: aload #48
    //   190: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   195: ifeq -> 475
    //   198: aload #40
    //   200: aload #48
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   207: checkcast net/minecraft/class_243
    //   210: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   215: dstore #49
    //   217: dload #49
    //   219: dload #42
    //   221: dcmpg
    //   222: ifge -> 475
    //   225: dload #49
    //   227: dstore #42
    //   229: aload #48
    //   231: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   236: checkcast net/minecraft/class_243
    //   239: astore #44
    //   241: goto -> 475
    //   244: iconst_0
    //   245: istore #25
    //   247: aload_0
    //   248: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   253: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   258: ifeq -> 849
    //   261: aload #22
    //   263: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   268: iconst_2
    //   269: if_icmplt -> 849
    //   272: ldc2_w 1.7976931348623157E308
    //   275: dstore #26
    //   277: ldc2_w 1.7976931348623157E308
    //   280: dstore #28
    //   282: ldc2_w 1.7976931348623157E308
    //   285: dstore #30
    //   287: ldc2_w -1.7976931348623157E308
    //   290: dstore #32
    //   292: ldc2_w -1.7976931348623157E308
    //   295: dstore #34
    //   297: ldc2_w -1.7976931348623157E308
    //   300: dstore #36
    //   302: aload #22
    //   304: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   309: astore #38
    //   311: goto -> 1413
    //   314: dload #26
    //   316: dstore #16
    //   318: dload #28
    //   320: dstore #18
    //   322: dload #30
    //   324: dstore #20
    //   326: aload #22
    //   328: dload #16
    //   330: dload #18
    //   332: dload #20
    //   334: <illegal opcode> JNT : (DDD)Ljava/lang/Object;
    //   339: checkcast net/minecraft/class_243
    //   342: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   347: pop
    //   348: iinc #25, 1
    //   351: goto -> 1821
    //   354: aload #38
    //   356: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   361: ifeq -> 120
    //   364: aload #38
    //   366: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   371: checkcast net/minecraft/class_243
    //   374: astore #39
    //   376: dload #26
    //   378: aload #39
    //   380: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   385: <illegal opcode> JNT : (DD)D
    //   390: dstore #26
    //   392: dload #28
    //   394: aload #39
    //   396: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   401: <illegal opcode> JNT : (DD)D
    //   406: dstore #28
    //   408: dload #30
    //   410: aload #39
    //   412: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   417: <illegal opcode> JNT : (DD)D
    //   422: dstore #30
    //   424: dload #32
    //   426: aload #39
    //   428: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   433: <illegal opcode> JNT : (DD)D
    //   438: dstore #32
    //   440: dload #34
    //   442: aload #39
    //   444: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   449: <illegal opcode> JNT : (DD)D
    //   454: dstore #34
    //   456: dload #36
    //   458: aload #39
    //   460: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   465: <illegal opcode> JNT : (DD)D
    //   470: dstore #36
    //   472: goto -> 1413
    //   475: goto -> 1238
    //   478: aload_0
    //   479: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   484: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   489: ifeq -> 533
    //   492: aload_0
    //   493: aload #23
    //   495: aload #28
    //   497: aload_2
    //   498: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    //   503: goto -> 533
    //   506: astore #28
    //   508: iload #25
    //   510: ifeq -> 1787
    //   513: sipush #255
    //   516: bipush #60
    //   518: bipush #60
    //   520: bipush #120
    //   522: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   527: checkcast pw
    //   530: goto -> 1640
    //   533: ldc_w 1028682588
    //   536: dup
    //   537: ixor
    //   538: ldc_w 782668092
    //   541: ior
    //   542: ldc_w 1056895487
    //   545: iand
    //   546: istore #51
    //   548: goto -> 893
    //   551: ldc_w 1700321876
    //   554: istore #51
    //   556: goto -> 559
    //   559: aload_2
    //   560: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   565: fstore_3
    //   566: aload_1
    //   567: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   572: fstore #4
    //   574: aload_1
    //   575: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   580: fstore #5
    //   582: fload #4
    //   584: f2d
    //   585: <illegal opcode> JNT : (D)D
    //   590: d2f
    //   591: fstore #6
    //   593: fload #5
    //   595: f2d
    //   596: <illegal opcode> JNT : (D)D
    //   601: d2f
    //   602: fstore #7
    //   604: fload #7
    //   606: f2d
    //   607: <illegal opcode> JNT : (D)D
    //   612: dneg
    //   613: fload #6
    //   615: f2d
    //   616: <illegal opcode> JNT : (D)D
    //   621: dmul
    //   622: ldc2_w 1.5
    //   625: dmul
    //   626: dstore #8
    //   628: fload #6
    //   630: f2d
    //   631: <illegal opcode> JNT : (D)D
    //   636: dneg
    //   637: ldc2_w 1.5
    //   640: dmul
    //   641: dstore #10
    //   643: fload #7
    //   645: f2d
    //   646: <illegal opcode> JNT : (D)D
    //   651: fload #6
    //   653: f2d
    //   654: <illegal opcode> JNT : (D)D
    //   659: dmul
    //   660: ldc2_w 1.5
    //   663: dmul
    //   664: dstore #12
    //   666: aload_1
    //   667: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   672: aload_1
    //   673: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   678: dsub
    //   679: dstore #14
    //   681: fload_3
    //   682: f2d
    //   683: aload_1
    //   684: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   689: aload_1
    //   690: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   695: <illegal opcode> JNT : (DDD)D
    //   700: dstore #16
    //   702: fload_3
    //   703: f2d
    //   704: aload_1
    //   705: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   710: aload_1
    //   711: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   716: <illegal opcode> JNT : (DDD)D
    //   721: dload #14
    //   723: dadd
    //   724: ldc2_w 0.1
    //   727: dsub
    //   728: dstore #18
    //   730: fload_3
    //   731: f2d
    //   732: aload_1
    //   733: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   738: aload_1
    //   739: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   744: <illegal opcode> JNT : (DDD)D
    //   749: dstore #20
    //   751: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   756: checkcast java/util/ArrayList
    //   759: astore #22
    //   761: aload #22
    //   763: dload #16
    //   765: dload #18
    //   767: dload #20
    //   769: <illegal opcode> JNT : (DDD)Ljava/lang/Object;
    //   774: checkcast net/minecraft/class_243
    //   777: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   782: pop
    //   783: aconst_null
    //   784: astore #23
    //   786: aconst_null
    //   787: astore #24
    //   789: iconst_0
    //   790: istore #25
    //   792: goto -> 1821
    //   795: aload #44
    //   797: ifnull -> 874
    //   800: aload #22
    //   802: iconst_0
    //   803: iload #39
    //   805: iconst_1
    //   806: iadd
    //   807: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/util/List;
    //   812: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   817: checkcast java/util/ArrayList
    //   820: astore #45
    //   822: aload #45
    //   824: aload #44
    //   826: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   831: pop
    //   832: aload #45
    //   834: astore #22
    //   836: aload #44
    //   838: astore #23
    //   840: aconst_null
    //   841: astore #24
    //   843: iconst_1
    //   844: istore #25
    //   846: goto -> 849
    //   849: ldc_w 1150781121
    //   852: ldc_w 755048898
    //   855: ishr
    //   856: ldc_w 1791645766
    //   859: ior
    //   860: ldc_w -287572881
    //   863: iand
    //   864: istore #51
    //   866: goto -> 1516
    //   869: aload #27
    //   871: goto -> 1254
    //   874: ldc_w 1182605265
    //   877: ldc_w 790286892
    //   880: dup2
    //   881: iushr
    //   882: ior
    //   883: ixor
    //   884: ldc_w 992804881
    //   887: ixor
    //   888: istore #51
    //   890: goto -> 959
    //   893: iload #51
    //   895: ldc_w 1470058106
    //   898: isub
    //   899: ldc_w 869347858
    //   902: iadd
    //   903: ldc_w 1674742181
    //   906: ixor
    //   907: ldc_w 623736384
    //   910: ixor
    //   911: ldc_w 679005085
    //   914: isub
    //   915: ldc_w 1589132120
    //   918: ixor
    //   919: lookupswitch default -> 869, -1646308946 -> 478, -289460128 -> 869, 2098627788 -> 1192
    //   952: return
    //   953: iinc #39, 1
    //   956: goto -> 1020
    //   959: iload #51
    //   961: ldc_w 2012611654
    //   964: ixor
    //   965: ldc_w 2124888075
    //   968: ixor
    //   969: ldc_w 1934813529
    //   972: isub
    //   973: ldc_w 309648424
    //   976: isub
    //   977: ldc_w 1908343132
    //   980: ixor
    //   981: ldc_w 2106535675
    //   984: isub
    //   985: lookupswitch default -> 136, -1774660659 -> 136, -1189522917 -> 795, 660070584 -> 953
    //   1020: iload #39
    //   1022: aload #22
    //   1024: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1029: iconst_1
    //   1030: isub
    //   1031: if_icmpge -> 849
    //   1034: aload #22
    //   1036: iload #39
    //   1038: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1043: checkcast net/minecraft/class_243
    //   1046: astore #40
    //   1048: aload #22
    //   1050: iload #39
    //   1052: iconst_1
    //   1053: iadd
    //   1054: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1059: checkcast net/minecraft/class_243
    //   1062: astore #41
    //   1064: ldc2_w 1.7976931348623157E308
    //   1067: dstore #42
    //   1069: aconst_null
    //   1070: astore #44
    //   1072: aload #38
    //   1074: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   1079: astore #45
    //   1081: goto -> 1238
    //   1084: aload_0
    //   1085: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1090: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1095: ifeq -> 1911
    //   1098: aload_0
    //   1099: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   1104: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1109: iconst_1
    //   1110: <illegal opcode> JNT : (II)Lpw;
    //   1115: goto -> 1596
    //   1118: astore #31
    //   1120: aload_2
    //   1121: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   1126: aload #24
    //   1128: aload #30
    //   1130: aload #31
    //   1132: <illegal opcode> JNT : ()Ltt;
    //   1137: iconst_0
    //   1138: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   1143: goto -> 1691
    //   1146: astore #27
    //   1148: aload_0
    //   1149: aload #22
    //   1151: aload #26
    //   1153: iload #25
    //   1155: aload_2
    //   1156: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;)V
    //   1161: aload #23
    //   1163: ifnull -> 1220
    //   1166: iload #25
    //   1168: ifeq -> 1576
    //   1171: sipush #255
    //   1174: bipush #70
    //   1176: bipush #70
    //   1178: sipush #255
    //   1181: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1186: checkcast pw
    //   1189: goto -> 506
    //   1192: aload_0
    //   1193: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1198: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1203: ifeq -> 1220
    //   1206: aload_0
    //   1207: aload #23
    //   1209: aload #29
    //   1211: aload_2
    //   1212: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    //   1217: goto -> 1220
    //   1220: ldc_w 1036195942
    //   1223: dup
    //   1224: imul
    //   1225: ldc_w 1284157466
    //   1228: ior
    //   1229: ldc_w -290540549
    //   1232: iand
    //   1233: istore #51
    //   1235: goto -> 68
    //   1238: ldc_w -1883081462
    //   1241: dup
    //   1242: dup
    //   1243: iushr
    //   1244: ishr
    //   1245: ldc_w 512756388
    //   1248: ixor
    //   1249: istore #51
    //   1251: goto -> 959
    //   1254: astore #30
    //   1256: iload #25
    //   1258: ifeq -> 1943
    //   1261: sipush #255
    //   1264: bipush #80
    //   1266: bipush #80
    //   1268: aload #27
    //   1270: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1275: bipush #120
    //   1277: iadd
    //   1278: sipush #255
    //   1281: <illegal opcode> JNT : (II)I
    //   1286: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1291: checkcast pw
    //   1294: goto -> 1118
    //   1297: aload_0
    //   1298: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1303: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   1308: dload #16
    //   1310: dload #18
    //   1312: dload #20
    //   1314: <illegal opcode> JNT : (DDD)Ljava/lang/Object;
    //   1319: checkcast net/minecraft/class_243
    //   1322: dload #26
    //   1324: dload #28
    //   1326: dload #30
    //   1328: <illegal opcode> JNT : (DDD)Ljava/lang/Object;
    //   1333: checkcast net/minecraft/class_243
    //   1336: <illegal opcode> JNT : ()Lnet/minecraft/class_3959$class_3960;
    //   1341: <illegal opcode> JNT : ()Lnet/minecraft/class_3959$class_242;
    //   1346: aload_1
    //   1347: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1352: checkcast net/minecraft/class_3959
    //   1355: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_3965;
    //   1360: astore #32
    //   1362: aload #32
    //   1364: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_239$class_240;
    //   1369: <illegal opcode> JNT : ()Lnet/minecraft/class_239$class_240;
    //   1374: if_acmpne -> 314
    //   1377: aload #22
    //   1379: aload #32
    //   1381: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_243;
    //   1386: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1391: pop
    //   1392: aload #32
    //   1394: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_243;
    //   1399: astore #23
    //   1401: aload #32
    //   1403: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   1408: astore #24
    //   1410: goto -> 1431
    //   1413: ldc_w -1912223269
    //   1416: dup
    //   1417: isub
    //   1418: ldc_w -2051687509
    //   1421: ior
    //   1422: ldc_w -403193921
    //   1425: iand
    //   1426: istore #51
    //   1428: goto -> 1465
    //   1431: ldc_w 926607923
    //   1434: ldc_w -1126400076
    //   1437: iadd
    //   1438: ldc_w 44732721
    //   1441: ior
    //   1442: ldc_w 2074776885
    //   1445: iand
    //   1446: istore #51
    //   1448: goto -> 1516
    //   1451: aload_0
    //   1452: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   1457: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   1462: goto -> 1146
    //   1465: iload #51
    //   1467: ldc_w 580069331
    //   1470: ixor
    //   1471: ldc_w 902024781
    //   1474: isub
    //   1475: ldc_w 12953192
    //   1478: isub
    //   1479: ldc_w 636089854
    //   1482: iadd
    //   1483: ldc_w 1015638149
    //   1486: isub
    //   1487: ldc_w 555736539
    //   1490: ixor
    //   1491: lookupswitch default -> 354, -1875776993 -> 1715, 2028103911 -> 354
    //   1516: iload #51
    //   1518: ldc_w 585599552
    //   1521: iadd
    //   1522: ldc_w 225092862
    //   1525: iadd
    //   1526: ldc_w 1535213090
    //   1529: ixor
    //   1530: ldc_w 1960700357
    //   1533: iadd
    //   1534: ldc_w 1536962761
    //   1537: isub
    //   1538: ldc_w 96911523
    //   1541: iadd
    //   1542: lookupswitch default -> 244, -945375873 -> 54, -542649563 -> 1084, 411449328 -> 244
    //   1576: ldc_w -2126768821
    //   1579: ldc_w 126660563
    //   1582: iushr
    //   1583: ldc_w 634842580
    //   1586: ior
    //   1587: ldc_w -1476923916
    //   1590: iand
    //   1591: istore #51
    //   1593: goto -> 68
    //   1596: astore #26
    //   1598: aload_0
    //   1599: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1604: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1609: ifeq -> 1451
    //   1612: aload_0
    //   1613: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   1618: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1623: iconst_1
    //   1624: <illegal opcode> JNT : (II)Lpw;
    //   1629: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1634: checkcast pw
    //   1637: goto -> 1146
    //   1640: astore #29
    //   1642: aload_0
    //   1643: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1648: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1653: ifeq -> 1691
    //   1656: aload #24
    //   1658: ifnull -> 1691
    //   1661: iload #25
    //   1663: ifeq -> 1929
    //   1666: sipush #255
    //   1669: bipush #60
    //   1671: bipush #60
    //   1673: aload #27
    //   1675: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1680: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1685: checkcast pw
    //   1688: goto -> 1254
    //   1691: ldc_w -568584851
    //   1694: ldc_w -1465826189
    //   1697: ldc_w -324036626
    //   1700: ishl
    //   1701: ior
    //   1702: ldc_w 284009886
    //   1705: ior
    //   1706: ldc_w -789583906
    //   1709: iand
    //   1710: istore #51
    //   1712: goto -> 893
    //   1715: aload_0
    //   1716: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1721: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   1726: aload_1
    //   1727: dload #26
    //   1729: dconst_1
    //   1730: dsub
    //   1731: dload #28
    //   1733: dconst_1
    //   1734: dsub
    //   1735: dload #30
    //   1737: dconst_1
    //   1738: dsub
    //   1739: dload #32
    //   1741: dconst_1
    //   1742: dadd
    //   1743: dload #34
    //   1745: dconst_1
    //   1746: dadd
    //   1747: dload #36
    //   1749: dconst_1
    //   1750: dadd
    //   1751: <illegal opcode> JNT : (DDDDDD)Ljava/lang/Object;
    //   1756: checkcast net/minecraft/class_238
    //   1759: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   1764: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   1769: astore #38
    //   1771: aload #38
    //   1773: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1778: ifne -> 849
    //   1781: iconst_0
    //   1782: istore #39
    //   1784: goto -> 1020
    //   1787: aload #26
    //   1789: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1794: aload #26
    //   1796: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1801: aload #26
    //   1803: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1808: bipush #80
    //   1810: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1815: checkcast pw
    //   1818: goto -> 1640
    //   1821: iload #25
    //   1823: sipush #300
    //   1826: if_icmpge -> 1431
    //   1829: dload #10
    //   1831: ldc2_w 0.03
    //   1834: dsub
    //   1835: dstore #10
    //   1837: dload #8
    //   1839: ldc2_w 0.99
    //   1842: dmul
    //   1843: dstore #8
    //   1845: dload #10
    //   1847: ldc2_w 0.99
    //   1850: dmul
    //   1851: dstore #10
    //   1853: dload #12
    //   1855: ldc2_w 0.99
    //   1858: dmul
    //   1859: dstore #12
    //   1861: dload #16
    //   1863: dload #8
    //   1865: dadd
    //   1866: dstore #26
    //   1868: dload #18
    //   1870: dload #10
    //   1872: dadd
    //   1873: dstore #28
    //   1875: dload #20
    //   1877: dload #12
    //   1879: dadd
    //   1880: dstore #30
    //   1882: dload #28
    //   1884: aload_0
    //   1885: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1890: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   1895: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1900: bipush #64
    //   1902: isub
    //   1903: i2d
    //   1904: dcmpg
    //   1905: ifge -> 1297
    //   1908: goto -> 1431
    //   1911: ldc_w 1697756224
    //   1914: dup
    //   1915: ior
    //   1916: ldc_w -1026817404
    //   1919: ior
    //   1920: ldc_w -1026730049
    //   1923: iand
    //   1924: istore #51
    //   1926: goto -> 1516
    //   1929: ldc_w 550738189
    //   1932: dup
    //   1933: ior
    //   1934: ldc_w -492970859
    //   1937: ixor
    //   1938: istore #51
    //   1940: goto -> 893
    //   1943: aload #27
    //   1945: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1950: aload #27
    //   1952: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1957: aload #27
    //   1959: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1964: aload #27
    //   1966: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1971: bipush #120
    //   1973: iadd
    //   1974: sipush #255
    //   1977: <illegal opcode> JNT : (II)I
    //   1982: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1987: checkcast pw
    //   1990: goto -> 1118
  }
  
  public void qyq(List paramList, pw parampw, boolean paramBoolean, wy paramwy) {
    // Byte code:
    //   0: goto -> 289
    //   3: iload_3
    //   4: ifeq -> 306
    //   7: aload_0
    //   8: aload_2
    //   9: aload #6
    //   11: fload #10
    //   13: fconst_1
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FF)Lpw;
    //   19: astore #12
    //   21: aload_0
    //   22: aload_2
    //   23: aload #6
    //   25: fload #11
    //   27: fconst_1
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FF)Lpw;
    //   33: astore #13
    //   35: goto -> 187
    //   38: iload #16
    //   40: ldc_w 1168241527
    //   43: iadd
    //   44: ldc_w 26116471
    //   47: ixor
    //   48: ldc_w 277484488
    //   51: ixor
    //   52: ldc_w 1465693966
    //   55: ixor
    //   56: ldc_w 158185038
    //   59: isub
    //   60: ldc_w 300075330
    //   63: isub
    //   64: lookupswitch default -> 297, 868473133 -> 3, 1540234448 -> 297
    //   92: aload_2
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   98: aload_2
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   104: aload_2
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   110: aload_2
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   116: i2f
    //   117: fload #14
    //   119: fmul
    //   120: f2i
    //   121: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   126: checkcast pw
    //   129: astore #12
    //   131: aload_2
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   137: aload_2
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   143: aload_2
    //   144: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   149: aload_2
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   155: i2f
    //   156: fload #15
    //   158: fmul
    //   159: f2i
    //   160: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   165: checkcast pw
    //   168: astore #13
    //   170: goto -> 184
    //   173: aload_1
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   179: iconst_2
    //   180: if_icmpge -> 392
    //   183: return
    //   184: goto -> 187
    //   187: aload #4
    //   189: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   194: aload #8
    //   196: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   201: aload #8
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   208: aload #8
    //   210: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   215: aload #9
    //   217: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   222: aload #9
    //   224: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   229: aload #9
    //   231: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   236: aload #12
    //   238: aload #13
    //   240: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;)V
    //   245: iinc #7, 1
    //   248: goto -> 271
    //   251: ldc_w 676715479
    //   254: ldc_w -1473333229
    //   257: ixor
    //   258: ldc_w 329292356
    //   261: ior
    //   262: ldc_w 2141248212
    //   265: iand
    //   266: istore #16
    //   268: goto -> 320
    //   271: ldc_w 596958760
    //   274: dup
    //   275: ixor
    //   276: ldc_w -2108817056
    //   279: ior
    //   280: ldc_w -296759948
    //   283: iand
    //   284: istore #16
    //   286: goto -> 320
    //   289: ldc_w 1800611121
    //   292: istore #16
    //   294: goto -> 173
    //   297: aload_2
    //   298: astore #12
    //   300: aload_2
    //   301: astore #13
    //   303: goto -> 187
    //   306: ldc_w -260658641
    //   309: dup
    //   310: imul
    //   311: ldc_w -1613581573
    //   314: ixor
    //   315: istore #16
    //   317: goto -> 38
    //   320: iload #16
    //   322: ldc_w 141316796
    //   325: iadd
    //   326: ldc_w 66556321
    //   329: ixor
    //   330: ldc_w 2146187389
    //   333: iadd
    //   334: ldc_w 1260434051
    //   337: ixor
    //   338: ldc_w 961210728
    //   341: ixor
    //   342: ldc_w 1083029221
    //   345: isub
    //   346: lookupswitch default -> 432, -1392576368 -> 431, 986050284 -> 432
    //   372: ldc_w 1429513710
    //   375: ldc_w -1732552325
    //   378: isub
    //   379: ldc_w 1133152660
    //   382: ior
    //   383: ldc_w -1011959403
    //   386: iand
    //   387: istore #16
    //   389: goto -> 38
    //   392: aload_1
    //   393: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   398: iconst_1
    //   399: isub
    //   400: istore #5
    //   402: sipush #255
    //   405: bipush #60
    //   407: bipush #60
    //   409: aload_2
    //   410: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   415: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   420: checkcast pw
    //   423: astore #6
    //   425: iconst_0
    //   426: istore #7
    //   428: goto -> 271
    //   431: return
    //   432: iload #7
    //   434: iload #5
    //   436: if_icmpge -> 251
    //   439: aload_1
    //   440: iload #7
    //   442: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   447: checkcast net/minecraft/class_243
    //   450: astore #8
    //   452: aload_1
    //   453: iload #7
    //   455: iconst_1
    //   456: iadd
    //   457: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   462: checkcast net/minecraft/class_243
    //   465: astore #9
    //   467: iload #7
    //   469: i2f
    //   470: iload #5
    //   472: i2f
    //   473: fdiv
    //   474: fstore #10
    //   476: iload #7
    //   478: iconst_1
    //   479: iadd
    //   480: i2f
    //   481: iload #5
    //   483: i2f
    //   484: fdiv
    //   485: fstore #11
    //   487: aload_0
    //   488: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   493: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   498: ifeq -> 372
    //   501: fconst_1
    //   502: fload #10
    //   504: ldc_w 0.75
    //   507: fmul
    //   508: fsub
    //   509: fstore #14
    //   511: fconst_1
    //   512: fload #11
    //   514: ldc_w 0.75
    //   517: fmul
    //   518: fsub
    //   519: fstore #15
    //   521: iload_3
    //   522: ifeq -> 92
    //   525: aload_0
    //   526: aload_2
    //   527: aload #6
    //   529: fload #10
    //   531: fload #14
    //   533: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FF)Lpw;
    //   538: astore #12
    //   540: aload_0
    //   541: aload_2
    //   542: aload #6
    //   544: fload #11
    //   546: fload #15
    //   548: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FF)Lpw;
    //   553: astore #13
    //   555: goto -> 184
  }
  
  public pw lss(pw parampw1, pw parampw2, float paramFloat1, float paramFloat2) {
    // Byte code:
    //   0: goto -> 115
    //   3: aload_1
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: i2f
    //   10: aload_2
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   16: aload_1
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   22: isub
    //   23: i2f
    //   24: fload_3
    //   25: fmul
    //   26: fadd
    //   27: f2i
    //   28: aload_1
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   34: i2f
    //   35: aload_2
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   41: aload_1
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   47: isub
    //   48: i2f
    //   49: fload_3
    //   50: fmul
    //   51: fadd
    //   52: f2i
    //   53: aload_1
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   59: i2f
    //   60: aload_2
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   66: aload_1
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   72: isub
    //   73: i2f
    //   74: fload_3
    //   75: fmul
    //   76: fadd
    //   77: f2i
    //   78: aload_1
    //   79: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   84: i2f
    //   85: aload_2
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   91: aload_1
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   97: isub
    //   98: i2f
    //   99: fload_3
    //   100: fmul
    //   101: fadd
    //   102: fload #4
    //   104: fmul
    //   105: f2i
    //   106: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   111: checkcast pw
    //   114: areturn
    //   115: goto -> 3
  }
  
  public void enh(class_243 paramclass_243, pw parampw, wy paramwy) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: ldc2_w 0.25
    //   9: dstore #4
    //   11: aload_3
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   17: aload_1
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   23: dload #4
    //   25: dsub
    //   26: aload_1
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   32: aload_1
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   38: aload_1
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   44: dload #4
    //   46: dadd
    //   47: aload_1
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   53: aload_1
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   59: aload_2
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;)V
    //   65: aload_3
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   71: aload_1
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   77: aload_1
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   83: dload #4
    //   85: dsub
    //   86: aload_1
    //   87: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   92: aload_1
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   98: aload_1
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   104: dload #4
    //   106: dadd
    //   107: aload_1
    //   108: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   113: aload_2
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;)V
    //   119: aload_3
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   125: aload_1
    //   126: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   131: aload_1
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   137: aload_1
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   143: dload #4
    //   145: dsub
    //   146: aload_1
    //   147: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   152: aload_1
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   158: aload_1
    //   159: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   164: dload #4
    //   166: dadd
    //   167: aload_2
    //   168: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;)V
    //   173: return
  }
  
  public void rh(class_243 paramclass_243, pw parampw, wy paramwy) {
    // Byte code:
    //   0: goto -> 100
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   14: istore #4
    //   16: aload_2
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   22: aload_2
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   28: aload_2
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   34: iconst_0
    //   35: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   40: checkcast pw
    //   43: astore #5
    //   45: aload_3
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   51: aload_1
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   57: aload_1
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   63: aload_1
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   69: aload_1
    //   70: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   75: aload_1
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   81: iload #4
    //   83: i2d
    //   84: dadd
    //   85: aload_1
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   91: aload_2
    //   92: aload #5
    //   94: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;)V
    //   99: return
    //   100: goto -> 3
  }
  
  static {
    eq = 300;
    uu = 1.5D;
    gy = 0.99D;
    fm = 0.03D;
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1048
    //   3: getstatic zt.dqb : [Ljava/lang/invoke/MethodHandle;
    //   6: iload #10
    //   8: goto -> 391
    //   11: ldc_w 689280822
    //   14: goto -> 1044
    //   17: ixor
    //   18: goto -> 845
    //   21: ishr
    //   22: swap
    //   23: iconst_2
    //   24: goto -> 1283
    //   27: dup
    //   28: goto -> 780
    //   31: aload_3
    //   32: iconst_4
    //   33: aaload
    //   34: checkcast java/lang/Integer
    //   37: invokevirtual intValue : ()I
    //   40: istore #10
    //   42: goto -> 3
    //   45: aload_0
    //   46: aload #7
    //   48: aload #5
    //   50: aload #6
    //   52: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   55: goto -> 1194
    //   58: ldc 65534
    //   60: goto -> 1073
    //   63: dup
    //   64: ldc 65532
    //   66: iand
    //   67: iconst_2
    //   68: ishr
    //   69: swap
    //   70: bipush #14
    //   72: ishl
    //   73: ior
    //   74: goto -> 987
    //   77: ldc_w 1260208327
    //   80: goto -> 761
    //   83: ior
    //   84: goto -> 1034
    //   87: isub
    //   88: goto -> 119
    //   91: if_icmpge -> 590
    //   94: goto -> 419
    //   97: iand
    //   98: goto -> 527
    //   101: i2c
    //   102: goto -> 222
    //   105: ixor
    //   106: goto -> 164
    //   109: ldc_w 2125076848
    //   112: goto -> 956
    //   115: ishl
    //   116: goto -> 833
    //   119: ldc_w 1764120078
    //   122: goto -> 793
    //   125: dup
    //   126: ldc 65472
    //   128: iand
    //   129: bipush #6
    //   131: ishr
    //   132: swap
    //   133: bipush #10
    //   135: ishl
    //   136: ior
    //   137: goto -> 765
    //   140: ldc_w 888168846
    //   143: goto -> 903
    //   146: dup
    //   147: ldc 57344
    //   149: iand
    //   150: bipush #13
    //   152: ishr
    //   153: swap
    //   154: iconst_3
    //   155: ishl
    //   156: ior
    //   157: goto -> 1083
    //   160: iand
    //   161: goto -> 307
    //   164: ldc_w 1497159440
    //   167: goto -> 17
    //   170: ldc_w 1857654670
    //   173: goto -> 205
    //   176: ishl
    //   177: goto -> 789
    //   180: dup
    //   181: ldc_w 63488
    //   184: iand
    //   185: bipush #11
    //   187: ishr
    //   188: swap
    //   189: iconst_5
    //   190: ishl
    //   191: ior
    //   192: goto -> 739
    //   195: iadd
    //   196: goto -> 712
    //   199: sipush #172
    //   202: goto -> 997
    //   205: iadd
    //   206: goto -> 401
    //   209: aload_2
    //   210: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   213: goto -> 337
    //   216: ldc_w -1803199755
    //   219: goto -> 115
    //   222: dup
    //   223: dup2_x2
    //   224: pop2
    //   225: dup2_x2
    //   226: dup2_x1
    //   227: pop2
    //   228: invokevirtual setCharAt : (IC)V
    //   231: goto -> 807
    //   234: bipush #43
    //   236: goto -> 1166
    //   239: ixor
    //   240: goto -> 1040
    //   243: isub
    //   244: goto -> 1235
    //   247: new java/lang/UnsupportedOperationException
    //   250: dup
    //   251: ldc_w 'Unsupported handle type!'
    //   254: invokespecial <init> : (Ljava/lang/String;)V
    //   257: athrow
    //   258: ishl
    //   259: goto -> 1298
    //   262: aload_0
    //   263: aload #7
    //   265: aload #5
    //   267: aload #6
    //   269: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   272: goto -> 1194
    //   275: ldc_w 1763043898
    //   278: goto -> 616
    //   281: dup
    //   282: ldc 65532
    //   284: iand
    //   285: iconst_2
    //   286: ishr
    //   287: swap
    //   288: bipush #14
    //   290: ishl
    //   291: ior
    //   292: goto -> 1313
    //   295: pop
    //   296: goto -> 532
    //   299: iand
    //   300: goto -> 978
    //   303: dup2
    //   304: goto -> 91
    //   307: swap
    //   308: dup
    //   309: invokevirtual length : ()I
    //   312: swap
    //   313: dup_x2
    //   314: pop
    //   315: goto -> 1224
    //   318: iconst_1
    //   319: ior
    //   320: goto -> 1291
    //   323: iadd
    //   324: goto -> 827
    //   327: iadd
    //   328: goto -> 1184
    //   331: ldc_w 1954628084
    //   334: goto -> 666
    //   337: astore_0
    //   338: new java/lang/invoke/MutableCallSite
    //   341: dup
    //   342: aload_0
    //   343: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   346: areturn
    //   347: ldc_w 1450474621
    //   350: goto -> 753
    //   353: iconst_1
    //   354: goto -> 1187
    //   357: dup
    //   358: ldc_w 65520
    //   361: iand
    //   362: iconst_4
    //   363: ishr
    //   364: swap
    //   365: bipush #12
    //   367: ishl
    //   368: ior
    //   369: goto -> 715
    //   372: aload_0
    //   373: aload #7
    //   375: aload #6
    //   377: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   380: goto -> 1194
    //   383: ior
    //   384: goto -> 1028
    //   387: ixor
    //   388: goto -> 407
    //   391: ldc_w 200607958
    //   394: goto -> 1220
    //   397: i2c
    //   398: goto -> 495
    //   401: ldc_w 2083193778
    //   404: goto -> 1018
    //   407: ldc_w 1873645607
    //   410: goto -> 1231
    //   413: ldc_w 1873645607
    //   416: goto -> 1069
    //   419: pop
    //   420: goto -> 1342
    //   423: ldc_w 1734705153
    //   426: ixor
    //   427: goto -> 1328
    //   430: aload_3
    //   431: iconst_0
    //   432: aaload
    //   433: checkcast java/lang/Integer
    //   436: invokevirtual intValue : ()I
    //   439: istore #4
    //   441: aload_3
    //   442: iconst_1
    //   443: aaload
    //   444: checkcast java/lang/String
    //   447: new java/lang/StringBuilder
    //   450: dup
    //   451: dup2_x1
    //   452: pop2
    //   453: invokespecial <init> : (Ljava/lang/String;)V
    //   456: ldc_w 966364657
    //   459: goto -> 1077
    //   462: pop2
    //   463: invokevirtual toString : ()Ljava/lang/String;
    //   466: astore #5
    //   468: aload_3
    //   469: iconst_2
    //   470: aaload
    //   471: checkcast java/lang/String
    //   474: new java/lang/StringBuilder
    //   477: dup
    //   478: dup2_x1
    //   479: pop2
    //   480: invokespecial <init> : (Ljava/lang/String;)V
    //   483: ldc_w 1879860814
    //   486: goto -> 1012
    //   489: ldc_w -1828457322
    //   492: goto -> 243
    //   495: dup
    //   496: dup2_x2
    //   497: pop2
    //   498: dup2_x2
    //   499: dup2_x1
    //   500: pop2
    //   501: invokevirtual setCharAt : (IC)V
    //   504: goto -> 670
    //   507: ldc_w 791344253
    //   510: goto -> 1287
    //   513: dup
    //   514: ldc 65528
    //   516: iand
    //   517: iconst_3
    //   518: ishr
    //   519: swap
    //   520: bipush #13
    //   522: ishl
    //   523: ior
    //   524: goto -> 63
    //   527: bipush #16
    //   529: goto -> 700
    //   532: dup2
    //   533: invokevirtual charAt : (I)C
    //   536: goto -> 27
    //   539: pop
    //   540: goto -> 430
    //   543: sipush #164
    //   546: isub
    //   547: goto -> 1245
    //   550: ldc_w 1957061324
    //   553: goto -> 970
    //   556: ldc_w 540954436
    //   559: goto -> 323
    //   562: ldc_w 888168846
    //   565: goto -> 857
    //   568: dup
    //   569: goto -> 1250
    //   572: iadd
    //   573: goto -> 1214
    //   576: ldc_w 200607958
    //   579: goto -> 586
    //   582: pop
    //   583: goto -> 1001
    //   586: iadd
    //   587: goto -> 562
    //   590: pop2
    //   591: invokevirtual toString : ()Ljava/lang/String;
    //   594: iconst_0
    //   595: ldc zt
    //   597: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   600: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   603: astore #7
    //   605: iload #4
    //   607: goto -> 77
    //   610: ldc_w -1403976817
    //   613: goto -> 1275
    //   616: isub
    //   617: goto -> 550
    //   620: aaload
    //   621: goto -> 850
    //   624: dup
    //   625: ldc_w 65535
    //   628: iand
    //   629: iconst_0
    //   630: ishr
    //   631: swap
    //   632: bipush #16
    //   634: ishl
    //   635: ior
    //   636: goto -> 281
    //   639: dup
    //   640: ldc 65024
    //   642: iand
    //   643: bipush #9
    //   645: ishr
    //   646: swap
    //   647: bipush #7
    //   649: ishl
    //   650: ior
    //   651: goto -> 180
    //   654: ldc_w 49152
    //   657: goto -> 299
    //   660: ldc_w 1450474621
    //   663: goto -> 785
    //   666: isub
    //   667: goto -> 170
    //   670: pop
    //   671: goto -> 821
    //   674: isub
    //   675: goto -> 706
    //   678: swap
    //   679: iconst_0
    //   680: ishl
    //   681: ior
    //   682: goto -> 878
    //   685: aload_0
    //   686: aload #7
    //   688: aload #5
    //   690: aload #6
    //   692: ldc zt
    //   694: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   697: goto -> 1194
    //   700: ishr
    //   701: swap
    //   702: iconst_0
    //   703: goto -> 176
    //   706: ldc_w 625614466
    //   709: goto -> 837
    //   712: goto -> 1254
    //   715: dup
    //   716: ldc 65408
    //   718: iand
    //   719: bipush #7
    //   721: ishr
    //   722: swap
    //   723: bipush #9
    //   725: ishl
    //   726: ior
    //   727: goto -> 101
    //   730: iushr
    //   731: goto -> 964
    //   734: bipush #57
    //   736: goto -> 797
    //   739: dup
    //   740: ldc 65532
    //   742: iand
    //   743: iconst_2
    //   744: ishr
    //   745: swap
    //   746: bipush #14
    //   748: ishl
    //   749: ior
    //   750: goto -> 1022
    //   753: iadd
    //   754: goto -> 109
    //   757: isub
    //   758: goto -> 1170
    //   761: isub
    //   762: goto -> 1349
    //   765: dup
    //   766: ldc 65024
    //   768: iand
    //   769: bipush #9
    //   771: ishr
    //   772: swap
    //   773: bipush #7
    //   775: ishl
    //   776: ior
    //   777: goto -> 1090
    //   780: iconst_0
    //   781: iand
    //   782: goto -> 946
    //   785: iadd
    //   786: goto -> 897
    //   789: ior
    //   790: goto -> 801
    //   793: ixor
    //   794: goto -> 556
    //   797: ixor
    //   798: goto -> 397
    //   801: sipush #243
    //   804: goto -> 952
    //   807: pop
    //   808: goto -> 1178
    //   811: bipush #89
    //   813: goto -> 239
    //   816: dup
    //   817: ior
    //   818: goto -> 318
    //   821: ldc_w -1938801360
    //   824: goto -> 216
    //   827: ldc_w 1656706051
    //   830: goto -> 674
    //   833: iconst_1
    //   834: goto -> 383
    //   837: isub
    //   838: goto -> 1110
    //   841: iand
    //   842: goto -> 195
    //   845: swap
    //   846: aastore
    //   847: goto -> 209
    //   850: dup
    //   851: ifnonnull -> 1194
    //   854: goto -> 539
    //   857: iadd
    //   858: goto -> 1204
    //   861: iconst_0
    //   862: goto -> 974
    //   865: ixor
    //   866: goto -> 1051
    //   869: bipush #66
    //   871: ixor
    //   872: goto -> 125
    //   875: goto -> 307
    //   878: dup
    //   879: ldc_w 49152
    //   882: iand
    //   883: bipush #14
    //   885: ishr
    //   886: swap
    //   887: iconst_2
    //   888: ishl
    //   889: ior
    //   890: goto -> 624
    //   893: isub
    //   894: goto -> 991
    //   897: ldc_w 2125076848
    //   900: goto -> 105
    //   903: iadd
    //   904: goto -> 11
    //   907: pop2
    //   908: invokevirtual toString : ()Ljava/lang/String;
    //   911: ldc zt
    //   913: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   916: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   919: astore #6
    //   921: aload_3
    //   922: iconst_3
    //   923: aaload
    //   924: checkcast java/lang/String
    //   927: new java/lang/StringBuilder
    //   930: dup
    //   931: dup2_x1
    //   932: pop2
    //   933: invokespecial <init> : (Ljava/lang/String;)V
    //   936: ldc_w 812997386
    //   939: goto -> 489
    //   942: dup
    //   943: goto -> 1302
    //   946: bipush #16
    //   948: ishr
    //   949: goto -> 678
    //   952: iadd
    //   953: goto -> 811
    //   956: ixor
    //   957: goto -> 1239
    //   960: iand
    //   961: goto -> 1254
    //   964: ldc_w 939930407
    //   967: goto -> 865
    //   970: ixor
    //   971: goto -> 413
    //   974: ior
    //   975: goto -> 1160
    //   978: bipush #14
    //   980: goto -> 21
    //   983: iadd
    //   984: goto -> 331
    //   987: i2c
    //   988: goto -> 942
    //   991: ldc_w 1957061324
    //   994: goto -> 387
    //   997: isub
    //   998: goto -> 734
    //   1001: dup2
    //   1002: invokevirtual charAt : (I)C
    //   1005: goto -> 869
    //   1008: ixor
    //   1009: goto -> 620
    //   1012: ldc_w 497764225
    //   1015: goto -> 730
    //   1018: iadd
    //   1019: goto -> 1332
    //   1022: bipush #69
    //   1024: isub
    //   1025: goto -> 357
    //   1028: ldc_w 18057725
    //   1031: goto -> 841
    //   1034: ldc_w 537297291
    //   1037: goto -> 960
    //   1040: dup
    //   1041: goto -> 58
    //   1044: iadd
    //   1045: goto -> 275
    //   1048: goto -> 31
    //   1051: swap
    //   1052: dup
    //   1053: invokevirtual length : ()I
    //   1056: swap
    //   1057: dup_x2
    //   1058: pop
    //   1059: goto -> 1062
    //   1062: dup2
    //   1063: if_icmpge -> 907
    //   1066: goto -> 582
    //   1069: iadd
    //   1070: goto -> 507
    //   1073: iand
    //   1074: goto -> 353
    //   1077: ldc_w -1199452907
    //   1080: goto -> 1210
    //   1083: sipush #209
    //   1086: ixor
    //   1087: goto -> 1103
    //   1090: dup
    //   1091: iconst_0
    //   1092: iand
    //   1093: bipush #16
    //   1095: ishr
    //   1096: swap
    //   1097: iconst_0
    //   1098: ishl
    //   1099: ior
    //   1100: goto -> 639
    //   1103: sipush #217
    //   1106: iadd
    //   1107: goto -> 513
    //   1110: lookupswitch default -> 247, 51380764 -> 45, 682316201 -> 685, 797492707 -> 372, 1926273472 -> 262, 2144153638 -> 45
    //   1160: sipush #16442
    //   1163: goto -> 160
    //   1166: ixor
    //   1167: goto -> 199
    //   1170: dup
    //   1171: goto -> 654
    //   1174: iadd
    //   1175: goto -> 660
    //   1178: ldc_w 1684863092
    //   1181: goto -> 816
    //   1184: goto -> 1051
    //   1187: ishr
    //   1188: swap
    //   1189: bipush #15
    //   1191: goto -> 258
    //   1194: dup
    //   1195: getstatic zt.dqb : [Ljava/lang/invoke/MethodHandle;
    //   1198: swap
    //   1199: iload #10
    //   1201: goto -> 576
    //   1204: ldc_w 689280822
    //   1207: goto -> 572
    //   1210: imul
    //   1211: goto -> 861
    //   1214: ldc_w 1763043898
    //   1217: goto -> 893
    //   1220: iadd
    //   1221: goto -> 140
    //   1224: dup2
    //   1225: if_icmpge -> 462
    //   1228: goto -> 295
    //   1231: iadd
    //   1232: goto -> 1269
    //   1235: iconst_0
    //   1236: goto -> 83
    //   1239: ldc_w 1497159440
    //   1242: goto -> 1008
    //   1245: bipush #116
    //   1247: goto -> 757
    //   1250: iconst_0
    //   1251: goto -> 97
    //   1254: swap
    //   1255: dup
    //   1256: invokevirtual length : ()I
    //   1259: swap
    //   1260: dup_x2
    //   1261: pop
    //   1262: goto -> 303
    //   1265: pop
    //   1266: goto -> 610
    //   1269: ldc_w 791344253
    //   1272: goto -> 1174
    //   1275: ldc_w -2013475125
    //   1278: swap
    //   1279: ishl
    //   1280: goto -> 423
    //   1283: ishl
    //   1284: goto -> 1338
    //   1287: iadd
    //   1288: goto -> 347
    //   1291: ldc_w 25363083
    //   1294: iand
    //   1295: goto -> 327
    //   1298: ior
    //   1299: goto -> 234
    //   1302: dup2_x2
    //   1303: pop2
    //   1304: dup2_x2
    //   1305: dup2_x1
    //   1306: pop2
    //   1307: invokevirtual setCharAt : (IC)V
    //   1310: goto -> 1265
    //   1313: dup
    //   1314: ldc 64512
    //   1316: iand
    //   1317: bipush #10
    //   1319: ishr
    //   1320: swap
    //   1321: bipush #6
    //   1323: ishl
    //   1324: ior
    //   1325: goto -> 146
    //   1328: iadd
    //   1329: goto -> 875
    //   1332: ldc_w 1831280902
    //   1335: goto -> 87
    //   1338: ior
    //   1339: goto -> 568
    //   1342: dup2
    //   1343: invokevirtual charAt : (I)C
    //   1346: goto -> 543
    //   1349: ldc_w 1582632344
    //   1352: goto -> 983
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1019
    //   3: isub
    //   4: goto -> 1105
    //   7: sipush #157
    //   10: goto -> 1352
    //   13: if_icmpge -> 292
    //   16: goto -> 632
    //   19: ldc_w 1353994864
    //   22: goto -> 105
    //   25: ishl
    //   26: ior
    //   27: goto -> 1026
    //   30: sipush #221
    //   33: isub
    //   34: goto -> 452
    //   37: ixor
    //   38: goto -> 7
    //   41: iand
    //   42: goto -> 199
    //   45: ishl
    //   46: ior
    //   47: goto -> 268
    //   50: ishl
    //   51: ior
    //   52: goto -> 1267
    //   55: iadd
    //   56: goto -> 1044
    //   59: isub
    //   60: goto -> 1324
    //   63: ldc_w 758710652
    //   66: goto -> 355
    //   69: ixor
    //   70: goto -> 55
    //   73: iand
    //   74: goto -> 1022
    //   77: swap
    //   78: dup
    //   79: invokevirtual length : ()I
    //   82: swap
    //   83: dup_x2
    //   84: pop
    //   85: goto -> 444
    //   88: iconst_0
    //   89: istore #11
    //   91: aload_3
    //   92: iconst_4
    //   93: aaload
    //   94: checkcast java/lang/Integer
    //   97: invokevirtual intValue : ()I
    //   100: istore #10
    //   102: goto -> 160
    //   105: isub
    //   106: goto -> 363
    //   109: iadd
    //   110: goto -> 616
    //   113: isub
    //   114: goto -> 720
    //   117: iand
    //   118: iconst_4
    //   119: goto -> 861
    //   122: swap
    //   123: iconst_0
    //   124: ishl
    //   125: goto -> 347
    //   128: ixor
    //   129: goto -> 384
    //   132: ishr
    //   133: swap
    //   134: bipush #13
    //   136: goto -> 45
    //   139: iand
    //   140: goto -> 1292
    //   143: bipush #120
    //   145: isub
    //   146: goto -> 768
    //   149: sipush #221
    //   152: ixor
    //   153: goto -> 953
    //   156: dup2
    //   157: goto -> 239
    //   160: getstatic zt.dqb : [Ljava/lang/invoke/MethodHandle;
    //   163: iload #10
    //   165: goto -> 588
    //   168: ishl
    //   169: goto -> 1030
    //   172: aload_2
    //   173: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   176: goto -> 851
    //   179: isub
    //   180: goto -> 1304
    //   183: isub
    //   184: goto -> 780
    //   187: ldc_w 286796577
    //   190: goto -> 59
    //   193: ldc_w 2019563664
    //   196: goto -> 3
    //   199: swap
    //   200: dup
    //   201: invokevirtual length : ()I
    //   204: swap
    //   205: dup_x2
    //   206: pop
    //   207: goto -> 1399
    //   210: ishr
    //   211: swap
    //   212: bipush #11
    //   214: goto -> 484
    //   217: iadd
    //   218: goto -> 1066
    //   221: iadd
    //   222: goto -> 1393
    //   225: isub
    //   226: goto -> 459
    //   229: isub
    //   230: goto -> 636
    //   233: ishr
    //   234: swap
    //   235: iconst_3
    //   236: goto -> 948
    //   239: if_icmpge -> 912
    //   242: goto -> 264
    //   245: ldc_w 766933988
    //   248: goto -> 1403
    //   251: dup
    //   252: ldc_w 65520
    //   255: goto -> 1381
    //   258: ldc_w 1825570127
    //   261: goto -> 1356
    //   264: pop
    //   265: goto -> 594
    //   268: sipush #188
    //   271: ixor
    //   272: goto -> 1075
    //   275: isub
    //   276: goto -> 63
    //   279: dup
    //   280: goto -> 836
    //   283: pop
    //   284: goto -> 648
    //   287: dup
    //   288: iadd
    //   289: goto -> 1297
    //   292: pop2
    //   293: invokevirtual toString : ()Ljava/lang/String;
    //   296: astore #5
    //   298: aload_3
    //   299: iconst_2
    //   300: aaload
    //   301: checkcast java/lang/String
    //   304: new java/lang/StringBuilder
    //   307: dup
    //   308: dup2_x1
    //   309: pop2
    //   310: invokespecial <init> : (Ljava/lang/String;)V
    //   313: ldc_w 973700496
    //   316: goto -> 1220
    //   319: ldc_w 1968267424
    //   322: goto -> 333
    //   325: ixor
    //   326: goto -> 1052
    //   329: iconst_0
    //   330: goto -> 476
    //   333: iand
    //   334: goto -> 739
    //   337: dup
    //   338: getstatic zt.dqb : [Ljava/lang/invoke/MethodHandle;
    //   341: swap
    //   342: iload #10
    //   344: goto -> 642
    //   347: ior
    //   348: goto -> 578
    //   351: iadd
    //   352: goto -> 1209
    //   355: iadd
    //   356: goto -> 817
    //   359: isub
    //   360: goto -> 774
    //   363: ldc_w 817624820
    //   366: goto -> 448
    //   369: ldc_w -1748575205
    //   372: goto -> 287
    //   375: iand
    //   376: iconst_3
    //   377: goto -> 132
    //   380: pop
    //   381: goto -> 750
    //   384: ldc_w 956781651
    //   387: goto -> 1234
    //   390: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   393: goto -> 688
    //   396: dup
    //   397: ldc 65472
    //   399: goto -> 531
    //   402: ixor
    //   403: goto -> 1274
    //   406: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   409: goto -> 688
    //   412: ldc_w 127639201
    //   415: goto -> 1373
    //   418: iadd
    //   419: goto -> 19
    //   422: ishr
    //   423: goto -> 726
    //   426: ldc_w 568383615
    //   429: goto -> 275
    //   432: ishr
    //   433: swap
    //   434: bipush #6
    //   436: goto -> 50
    //   439: iconst_1
    //   440: ior
    //   441: goto -> 1172
    //   444: dup2
    //   445: goto -> 13
    //   448: iadd
    //   449: goto -> 1199
    //   452: sipush #157
    //   455: isub
    //   456: goto -> 502
    //   459: ldc_w 511673601
    //   462: goto -> 1230
    //   465: ldc_w 65535
    //   468: goto -> 516
    //   471: iand
    //   472: iconst_3
    //   473: goto -> 964
    //   476: ior
    //   477: goto -> 319
    //   480: ixor
    //   481: goto -> 1120
    //   484: ishl
    //   485: ior
    //   486: goto -> 1189
    //   489: nop
    //   490: nop
    //   491: nop
    //   492: nop
    //   493: nop
    //   494: athrow
    //   495: dup2
    //   496: invokevirtual charAt : (I)C
    //   499: goto -> 1226
    //   502: dup
    //   503: ldc 65504
    //   505: goto -> 1070
    //   508: ior
    //   509: goto -> 799
    //   512: pop
    //   513: goto -> 369
    //   516: iand
    //   517: goto -> 1195
    //   520: dup
    //   521: ldc 65528
    //   523: goto -> 471
    //   526: ishl
    //   527: ior
    //   528: goto -> 1058
    //   531: iand
    //   532: bipush #6
    //   534: goto -> 988
    //   537: iadd
    //   538: goto -> 258
    //   541: dup2_x2
    //   542: pop2
    //   543: dup2_x2
    //   544: dup2_x1
    //   545: pop2
    //   546: invokevirtual setCharAt : (IC)V
    //   549: goto -> 380
    //   552: bipush #25
    //   554: goto -> 217
    //   557: ldc_w 5454948
    //   560: goto -> 128
    //   563: ldc_w -355788325
    //   566: goto -> 1088
    //   569: bipush #14
    //   571: ishr
    //   572: goto -> 713
    //   575: goto -> 77
    //   578: dup
    //   579: goto -> 1134
    //   582: ldc_w 842694387
    //   585: goto -> 1130
    //   588: ldc_w 1885588950
    //   591: goto -> 756
    //   594: dup2
    //   595: invokevirtual charAt : (I)C
    //   598: goto -> 279
    //   601: goto -> 199
    //   604: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   607: goto -> 688
    //   610: ldc_w 631574962
    //   613: goto -> 1179
    //   616: dup
    //   617: goto -> 696
    //   620: if_icmpge -> 1238
    //   623: goto -> 841
    //   626: ldc_w 965616850
    //   629: goto -> 402
    //   632: pop
    //   633: goto -> 1285
    //   636: ldc_w 817624820
    //   639: goto -> 1040
    //   642: ldc_w 1885588950
    //   645: goto -> 418
    //   648: goto -> 1140
    //   651: bipush #35
    //   653: goto -> 37
    //   656: ixor
    //   657: goto -> 651
    //   660: dup
    //   661: dup2_x2
    //   662: pop2
    //   663: dup2_x2
    //   664: dup2_x1
    //   665: pop2
    //   666: invokevirtual setCharAt : (IC)V
    //   669: goto -> 512
    //   672: ishr
    //   673: swap
    //   674: bipush #16
    //   676: goto -> 168
    //   679: ixor
    //   680: goto -> 977
    //   683: ishl
    //   684: ior
    //   685: goto -> 251
    //   688: iload #11
    //   690: ifeq -> 337
    //   693: goto -> 730
    //   696: ldc_w 63488
    //   699: goto -> 139
    //   702: new java/lang/UnsupportedOperationException
    //   705: dup
    //   706: ldc_w 'Unsupported handle type!'
    //   709: invokespecial <init> : (Ljava/lang/String;)V
    //   712: athrow
    //   713: swap
    //   714: iconst_2
    //   715: ishl
    //   716: ior
    //   717: goto -> 30
    //   720: ldc_w 758710652
    //   723: goto -> 351
    //   726: iconst_0
    //   727: goto -> 508
    //   730: goto -> 172
    //   733: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   736: goto -> 688
    //   739: swap
    //   740: dup
    //   741: invokevirtual length : ()I
    //   744: swap
    //   745: dup_x2
    //   746: pop
    //   747: goto -> 156
    //   750: ldc_w -1412003965
    //   753: goto -> 187
    //   756: iadd
    //   757: goto -> 845
    //   760: dup
    //   761: goto -> 821
    //   764: pop
    //   765: goto -> 1034
    //   768: bipush #41
    //   770: ixor
    //   771: goto -> 805
    //   774: ldc_w 2019563664
    //   777: goto -> 1377
    //   780: sipush #151
    //   783: goto -> 656
    //   786: ldc_w 49152
    //   789: iand
    //   790: goto -> 569
    //   793: ldc_w 511673601
    //   796: goto -> 325
    //   799: sipush #336
    //   802: goto -> 41
    //   805: sipush #141
    //   808: iadd
    //   809: goto -> 149
    //   812: iand
    //   813: iconst_5
    //   814: goto -> 1081
    //   817: aaload
    //   818: goto -> 1386
    //   821: dup2_x2
    //   822: pop2
    //   823: dup2_x2
    //   824: dup2_x1
    //   825: pop2
    //   826: invokevirtual setCharAt : (IC)V
    //   829: goto -> 764
    //   832: dup
    //   833: goto -> 422
    //   836: iconst_0
    //   837: iand
    //   838: goto -> 1336
    //   841: pop
    //   842: goto -> 495
    //   845: ldc_w 1353994864
    //   848: goto -> 229
    //   851: astore_0
    //   852: new java/lang/invoke/MutableCallSite
    //   855: dup
    //   856: aload_0
    //   857: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   860: areturn
    //   861: ishr
    //   862: swap
    //   863: bipush #12
    //   865: goto -> 1280
    //   868: lookupswitch default -> 702, 206923047 -> 733, 615480717 -> 406, 1195188012 -> 604, 1798827105 -> 390
    //   912: pop2
    //   913: invokevirtual toString : ()Ljava/lang/String;
    //   916: iconst_0
    //   917: ldc zt
    //   919: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   922: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   925: astore #6
    //   927: aload_3
    //   928: iconst_3
    //   929: aaload
    //   930: checkcast java/lang/String
    //   933: new java/lang/StringBuilder
    //   936: dup
    //   937: dup2_x1
    //   938: pop2
    //   939: invokespecial <init> : (Ljava/lang/String;)V
    //   942: ldc_w -529103149
    //   945: goto -> 832
    //   948: ishl
    //   949: ior
    //   950: goto -> 971
    //   953: dup
    //   954: ldc_w 65520
    //   957: goto -> 117
    //   960: dup
    //   961: goto -> 465
    //   964: ishr
    //   965: swap
    //   966: bipush #13
    //   968: goto -> 683
    //   971: dup
    //   972: ldc 65504
    //   974: goto -> 812
    //   977: ldc_w 452768820
    //   980: goto -> 179
    //   983: ishl
    //   984: ior
    //   985: goto -> 520
    //   988: ishr
    //   989: swap
    //   990: bipush #10
    //   992: goto -> 526
    //   995: ixor
    //   996: goto -> 563
    //   999: dup
    //   1000: goto -> 541
    //   1003: sipush #189
    //   1006: goto -> 183
    //   1009: dup
    //   1010: ldc 64512
    //   1012: goto -> 1330
    //   1015: ishl
    //   1016: goto -> 1342
    //   1019: goto -> 88
    //   1022: iconst_0
    //   1023: goto -> 672
    //   1026: i2c
    //   1027: goto -> 660
    //   1030: ior
    //   1031: goto -> 960
    //   1034: ldc_w -2084041160
    //   1037: goto -> 1047
    //   1040: iadd
    //   1041: goto -> 610
    //   1044: goto -> 739
    //   1047: dup
    //   1048: ixor
    //   1049: goto -> 439
    //   1052: ldc_w 568383615
    //   1055: goto -> 113
    //   1058: i2c
    //   1059: goto -> 760
    //   1062: ishl
    //   1063: goto -> 1316
    //   1066: i2c
    //   1067: goto -> 999
    //   1070: iand
    //   1071: iconst_5
    //   1072: goto -> 210
    //   1075: bipush #58
    //   1077: ixor
    //   1078: goto -> 1009
    //   1081: ishr
    //   1082: swap
    //   1083: bipush #11
    //   1085: goto -> 983
    //   1088: ixor
    //   1089: goto -> 77
    //   1092: ldc_w 893947976
    //   1095: goto -> 679
    //   1098: ishr
    //   1099: swap
    //   1100: bipush #12
    //   1102: goto -> 25
    //   1105: ldc_w 766933988
    //   1108: goto -> 225
    //   1111: iadd
    //   1112: goto -> 868
    //   1115: bipush #59
    //   1117: goto -> 109
    //   1120: ldc_w 127639201
    //   1123: goto -> 359
    //   1126: iadd
    //   1127: goto -> 601
    //   1130: ixor
    //   1131: goto -> 1092
    //   1134: ldc_w 65535
    //   1137: goto -> 73
    //   1140: aload_3
    //   1141: iconst_0
    //   1142: aaload
    //   1143: checkcast java/lang/Integer
    //   1146: invokevirtual intValue : ()I
    //   1149: istore #4
    //   1151: aload_3
    //   1152: iconst_1
    //   1153: aaload
    //   1154: checkcast java/lang/String
    //   1157: new java/lang/StringBuilder
    //   1160: dup
    //   1161: dup2_x1
    //   1162: pop2
    //   1163: invokespecial <init> : (Ljava/lang/String;)V
    //   1166: ldc_w -1575190916
    //   1169: goto -> 1183
    //   1172: ldc_w 1732392693
    //   1175: iand
    //   1176: goto -> 1126
    //   1179: ixor
    //   1180: goto -> 412
    //   1183: ldc_w 1222076327
    //   1186: goto -> 995
    //   1189: dup
    //   1190: ldc 65528
    //   1192: goto -> 375
    //   1195: iconst_0
    //   1196: goto -> 1360
    //   1199: ldc_w 631574962
    //   1202: goto -> 480
    //   1205: iadd
    //   1206: goto -> 575
    //   1209: swap
    //   1210: aastore
    //   1211: goto -> 172
    //   1214: dup
    //   1215: ldc 57344
    //   1217: goto -> 1346
    //   1220: ldc_w -1829574966
    //   1223: goto -> 1320
    //   1226: dup
    //   1227: goto -> 786
    //   1230: ixor
    //   1231: goto -> 426
    //   1234: ixor
    //   1235: goto -> 582
    //   1238: pop2
    //   1239: invokevirtual toString : ()Ljava/lang/String;
    //   1242: ldc zt
    //   1244: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1247: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1250: invokevirtual returnType : ()Ljava/lang/Class;
    //   1253: astore #7
    //   1255: aload_0
    //   1256: aload #6
    //   1258: aload #5
    //   1260: aload #7
    //   1262: iload #4
    //   1264: goto -> 626
    //   1267: sipush #203
    //   1270: iadd
    //   1271: goto -> 396
    //   1274: ldc_w 1904749085
    //   1277: goto -> 537
    //   1280: ishl
    //   1281: ior
    //   1282: goto -> 1214
    //   1285: dup2
    //   1286: invokevirtual charAt : (I)C
    //   1289: goto -> 1310
    //   1292: bipush #11
    //   1294: goto -> 1367
    //   1297: ldc_w 797816887
    //   1300: ixor
    //   1301: goto -> 1205
    //   1304: ldc_w 249195032
    //   1307: goto -> 221
    //   1310: bipush #69
    //   1312: iadd
    //   1313: goto -> 143
    //   1316: ior
    //   1317: goto -> 1003
    //   1320: ishr
    //   1321: goto -> 329
    //   1324: ldc_w -1698800541
    //   1327: goto -> 69
    //   1330: iand
    //   1331: bipush #10
    //   1333: goto -> 432
    //   1336: bipush #16
    //   1338: ishr
    //   1339: goto -> 122
    //   1342: ior
    //   1343: goto -> 552
    //   1346: iand
    //   1347: bipush #13
    //   1349: goto -> 233
    //   1352: ixor
    //   1353: goto -> 1115
    //   1356: ixor
    //   1357: goto -> 557
    //   1360: ishr
    //   1361: swap
    //   1362: bipush #16
    //   1364: goto -> 1062
    //   1367: ishr
    //   1368: swap
    //   1369: iconst_5
    //   1370: goto -> 1015
    //   1373: isub
    //   1374: goto -> 193
    //   1377: isub
    //   1378: goto -> 245
    //   1381: iand
    //   1382: iconst_4
    //   1383: goto -> 1098
    //   1386: dup
    //   1387: ifnonnull -> 688
    //   1390: goto -> 283
    //   1393: ldc_w 1144312896
    //   1396: goto -> 1111
    //   1399: dup2
    //   1400: goto -> 620
    //   1403: isub
    //   1404: goto -> 793
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\zt.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */