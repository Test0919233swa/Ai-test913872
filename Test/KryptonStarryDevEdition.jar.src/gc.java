import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_1799;
import net.minecraft.class_5321;

public class gc extends usf {
  public gr rzc;
  
  public gr yg;
  
  public gr kw;
  
  public gr bcu;
  
  public gr ks;
  
  public dc oht;
  
  public boolean at;
  
  public int fd;
  
  public int nm;
  
  public static final MethodHandle[] ozh = new MethodHandle[979783130 << 979783130 ^ 0x6800009A];
  
  public gc() {
    // Byte code:
    //   0: goto -> 75
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: iconst_1
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   15: checkcast gr
    //   18: putfield ks : Lgr;
    //   21: aload_0
    //   22: ldc -1020238305
    //   24: ldc -440195001
    //   26: iadd
    //   27: iconst_0
    //   28: ior
    //   29: ldc 386691096
    //   31: iand
    //   32: ldc '઀ᢀកᤀኀᜀ㌀Āᆀᔀᎀᾀ'
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   39: checkcast java/lang/StringBuilder
    //   42: goto -> 78
    //   45: pop2
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   51: ldc 1003252347
    //   53: ldc -1303970502
    //   55: ldc -2026476718
    //   57: ishr
    //   58: imul
    //   59: ldc -428428373
    //   61: ixor
    //   62: ldc '࢈ૈ২ઘঈ৘নઈ՘ઘੈ՘२՘ઈ੘ন२੸՘ૈ৘নਸ՘२ઘઘ२ঈਈ২ਸৈظ'
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   69: checkcast java/lang/StringBuilder
    //   72: goto -> 866
    //   75: goto -> 712
    //   78: swap
    //   79: ldc 2046566122
    //   81: ldc -1578902873
    //   83: imul
    //   84: bipush #12
    //   86: ior
    //   87: ldc 538087500
    //   89: iand
    //   90: dup2
    //   91: if_icmpge -> 334
    //   94: pop
    //   95: dup2
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   101: dup
    //   102: ldc 65472
    //   104: iand
    //   105: bipush #6
    //   107: ishr
    //   108: swap
    //   109: bipush #10
    //   111: ishl
    //   112: ior
    //   113: dup
    //   114: ldc 65535
    //   116: iand
    //   117: iconst_0
    //   118: ishr
    //   119: swap
    //   120: bipush #16
    //   122: ishl
    //   123: ior
    //   124: dup
    //   125: ldc 65534
    //   127: iand
    //   128: iconst_1
    //   129: ishr
    //   130: swap
    //   131: bipush #15
    //   133: ishl
    //   134: ior
    //   135: sipush #232
    //   138: ixor
    //   139: sipush #174
    //   142: ixor
    //   143: i2c
    //   144: dup
    //   145: dup2_x2
    //   146: pop2
    //   147: dup2_x2
    //   148: dup2_x1
    //   149: pop2
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   155: pop
    //   156: ldc -931198444
    //   158: ldc 203982429
    //   160: ixor
    //   161: iconst_1
    //   162: ior
    //   163: ldc 312488595
    //   165: iand
    //   166: iadd
    //   167: swap
    //   168: goto -> 78
    //   171: swap
    //   172: ldc -1371220235
    //   174: ldc 125805661
    //   176: iadd
    //   177: ldc -1245414565
    //   179: ixor
    //   180: dup2
    //   181: if_icmpge -> 778
    //   184: pop
    //   185: dup2
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   191: dup
    //   192: ldc 64512
    //   194: iand
    //   195: bipush #10
    //   197: ishr
    //   198: swap
    //   199: bipush #6
    //   201: ishl
    //   202: ior
    //   203: sipush #252
    //   206: iadd
    //   207: bipush #99
    //   209: isub
    //   210: sipush #222
    //   213: iadd
    //   214: dup
    //   215: ldc 65024
    //   217: iand
    //   218: bipush #9
    //   220: ishr
    //   221: swap
    //   222: bipush #7
    //   224: ishl
    //   225: ior
    //   226: i2c
    //   227: dup
    //   228: dup2_x2
    //   229: pop2
    //   230: dup2_x2
    //   231: dup2_x1
    //   232: pop2
    //   233: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   238: pop
    //   239: ldc -1165053713
    //   241: dup
    //   242: isub
    //   243: iconst_1
    //   244: ixor
    //   245: iadd
    //   246: swap
    //   247: goto -> 171
    //   250: swap
    //   251: ldc 561326083
    //   253: ldc 1204199120
    //   255: imul
    //   256: ldc 1161059445
    //   258: ixor
    //   259: dup2
    //   260: if_icmpge -> 490
    //   263: pop
    //   264: dup2
    //   265: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   270: bipush #71
    //   272: iadd
    //   273: bipush #59
    //   275: ixor
    //   276: dup
    //   277: ldc 65528
    //   279: iand
    //   280: iconst_3
    //   281: ishr
    //   282: swap
    //   283: bipush #13
    //   285: ishl
    //   286: ior
    //   287: dup
    //   288: ldc 65024
    //   290: iand
    //   291: bipush #9
    //   293: ishr
    //   294: swap
    //   295: bipush #7
    //   297: ishl
    //   298: ior
    //   299: sipush #140
    //   302: iadd
    //   303: i2c
    //   304: dup
    //   305: dup2_x2
    //   306: pop2
    //   307: dup2_x2
    //   308: dup2_x1
    //   309: pop2
    //   310: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   315: pop
    //   316: ldc -451468127
    //   318: ldc -1405062133
    //   320: dup2
    //   321: iand
    //   322: iadd
    //   323: iand
    //   324: iconst_1
    //   325: ior
    //   326: ldc -1632212211
    //   328: iand
    //   329: iadd
    //   330: swap
    //   331: goto -> 250
    //   334: pop2
    //   335: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   340: dconst_0
    //   341: ldc2_w 20.0
    //   344: dconst_1
    //   345: dconst_1
    //   346: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   351: checkcast dc
    //   354: putfield oht : Ldc;
    //   357: aload_0
    //   358: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   363: aload_0
    //   364: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   369: dup
    //   370: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   375: pop
    //   376: <illegal opcode> get : (Lgr;)Ljava/util/function/Supplier;
    //   381: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   386: pop
    //   387: aload_0
    //   388: bipush #6
    //   390: anewarray qee
    //   393: dup
    //   394: iconst_0
    //   395: aload_0
    //   396: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   401: aastore
    //   402: dup
    //   403: iconst_1
    //   404: aload_0
    //   405: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   410: aastore
    //   411: dup
    //   412: iconst_2
    //   413: aload_0
    //   414: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   419: aastore
    //   420: dup
    //   421: iconst_3
    //   422: aload_0
    //   423: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   428: aastore
    //   429: dup
    //   430: iconst_4
    //   431: aload_0
    //   432: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   437: aastore
    //   438: dup
    //   439: iconst_5
    //   440: aload_0
    //   441: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   446: aastore
    //   447: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   452: return
    //   453: pop2
    //   454: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   459: iconst_m1
    //   460: <illegal opcode> JNT : ()Lyb;
    //   465: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   468: aload_0
    //   469: ldc 1705286870
    //   471: ldc 1518019823
    //   473: ishr
    //   474: ldc 52041
    //   476: ixor
    //   477: ldc 'ྀ齾⽾뽿齿'
    //   479: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   484: checkcast java/lang/StringBuilder
    //   487: goto -> 250
    //   490: pop2
    //   491: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   496: iconst_1
    //   497: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   502: checkcast gr
    //   505: putfield rzc : Lgr;
    //   508: aload_0
    //   509: ldc_w 234875412
    //   512: ldc_w 1289078035
    //   515: ldc_w 196937605
    //   518: iand
    //   519: ishr
    //   520: ldc_w 117437706
    //   523: ixor
    //   524: ldc_w '⚒✺✂➊❺❪✢➒➒'
    //   527: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   532: checkcast java/lang/StringBuilder
    //   535: goto -> 171
    //   538: swap
    //   539: ldc_w -1879093537
    //   542: ldc_w 1499032740
    //   545: ixor
    //   546: bipush #11
    //   548: ior
    //   549: ldc_w 692161675
    //   552: iand
    //   553: dup2
    //   554: if_icmpge -> 3
    //   557: pop
    //   558: dup2
    //   559: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   564: sipush #240
    //   567: isub
    //   568: dup
    //   569: ldc 65472
    //   571: iand
    //   572: bipush #6
    //   574: ishr
    //   575: swap
    //   576: bipush #10
    //   578: ishl
    //   579: ior
    //   580: bipush #65
    //   582: iadd
    //   583: sipush #135
    //   586: iadd
    //   587: sipush #135
    //   590: ixor
    //   591: i2c
    //   592: dup
    //   593: dup2_x2
    //   594: pop2
    //   595: dup2_x2
    //   596: dup2_x1
    //   597: pop2
    //   598: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   603: pop
    //   604: ldc_w 500311746
    //   607: ldc_w -8380312
    //   610: ishl
    //   611: iconst_1
    //   612: ior
    //   613: ldc_w 134807863
    //   616: iand
    //   617: iadd
    //   618: swap
    //   619: goto -> 538
    //   622: swap
    //   623: ldc_w -346933072
    //   626: ldc_w 70257849
    //   629: iand
    //   630: ldc_w 1050808
    //   633: ixor
    //   634: dup2
    //   635: if_icmpge -> 822
    //   638: pop
    //   639: dup2
    //   640: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   645: bipush #118
    //   647: iadd
    //   648: sipush #187
    //   651: iadd
    //   652: dup
    //   653: ldc_w 63488
    //   656: iand
    //   657: bipush #11
    //   659: ishr
    //   660: swap
    //   661: iconst_5
    //   662: ishl
    //   663: ior
    //   664: bipush #98
    //   666: isub
    //   667: dup
    //   668: ldc_w 61440
    //   671: iand
    //   672: bipush #12
    //   674: ishr
    //   675: swap
    //   676: iconst_4
    //   677: ishl
    //   678: ior
    //   679: i2c
    //   680: dup
    //   681: dup2_x2
    //   682: pop2
    //   683: dup2_x2
    //   684: dup2_x1
    //   685: pop2
    //   686: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   691: pop
    //   692: ldc_w 1693240025
    //   695: ldc_w 1767318898
    //   698: dup_x1
    //   699: iand
    //   700: ishr
    //   701: iconst_1
    //   702: ior
    //   703: ldc_w -1939733879
    //   706: iand
    //   707: iadd
    //   708: swap
    //   709: goto -> 622
    //   712: aload_0
    //   713: ldc_w 3117267
    //   716: ldc_w -1277997469
    //   719: iushr
    //   720: ldc_w 389658
    //   723: ixor
    //   724: ldc_w 'ڇ嚆ᚆڂ㚇ᚆڇ'
    //   727: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   732: checkcast java/lang/StringBuilder
    //   735: goto -> 974
    //   738: pop2
    //   739: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   744: iconst_0
    //   745: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   750: checkcast gr
    //   753: putfield kw : Lgr;
    //   756: aload_0
    //   757: ldc_w 1592702067
    //   760: dup
    //   761: ixor
    //   762: iconst_0
    //   763: ixor
    //   764: ldc_w '㙒䗒䓒䭒Ồ⽒䫒䅒'
    //   767: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   772: checkcast java/lang/StringBuilder
    //   775: goto -> 622
    //   778: pop2
    //   779: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   784: iconst_0
    //   785: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   790: checkcast gr
    //   793: putfield yg : Lgr;
    //   796: aload_0
    //   797: ldc_w -1288643713
    //   800: dup
    //   801: iadd
    //   802: iconst_0
    //   803: ior
    //   804: ldc_w 411828224
    //   807: iand
    //   808: ldc_w '䀠(耧쀪耔䀡䀪䀨)耥'
    //   811: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   816: checkcast java/lang/StringBuilder
    //   819: goto -> 1072
    //   822: pop2
    //   823: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   828: iconst_0
    //   829: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   834: checkcast gr
    //   837: putfield bcu : Lgr;
    //   840: aload_0
    //   841: ldc_w 101884020
    //   844: ldc_w 1849312018
    //   847: isub
    //   848: ldc_w -1747427998
    //   851: ixor
    //   852: ldc_w 'ϰ૰ੰர߰રoࡰ߰ৰ'
    //   855: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   860: checkcast java/lang/StringBuilder
    //   863: goto -> 538
    //   866: swap
    //   867: ldc_w 1761844593
    //   870: ldc_w 671101832
    //   873: imul
    //   874: ldc_w 709437227
    //   877: ixor
    //   878: dup2
    //   879: if_icmpge -> 453
    //   882: pop
    //   883: dup2
    //   884: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   889: dup
    //   890: ldc 65472
    //   892: iand
    //   893: bipush #6
    //   895: ishr
    //   896: swap
    //   897: bipush #10
    //   899: ishl
    //   900: ior
    //   901: dup
    //   902: ldc_w 61440
    //   905: iand
    //   906: bipush #12
    //   908: ishr
    //   909: swap
    //   910: iconst_4
    //   911: ishl
    //   912: ior
    //   913: sipush #214
    //   916: isub
    //   917: dup
    //   918: ldc_w 49152
    //   921: iand
    //   922: bipush #14
    //   924: ishr
    //   925: swap
    //   926: iconst_2
    //   927: ishl
    //   928: ior
    //   929: dup
    //   930: ldc_w 65520
    //   933: iand
    //   934: iconst_4
    //   935: ishr
    //   936: swap
    //   937: bipush #12
    //   939: ishl
    //   940: ior
    //   941: i2c
    //   942: dup
    //   943: dup2_x2
    //   944: pop2
    //   945: dup2_x2
    //   946: dup2_x1
    //   947: pop2
    //   948: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   953: pop
    //   954: ldc_w 876076959
    //   957: ldc_w 550888901
    //   960: dup_x1
    //   961: ior
    //   962: ior
    //   963: iconst_0
    //   964: ior
    //   965: ldc_w -939524095
    //   968: iand
    //   969: iadd
    //   970: swap
    //   971: goto -> 866
    //   974: swap
    //   975: ldc_w -747718187
    //   978: ldc_w 880285085
    //   981: imul
    //   982: ldc_w 536768683
    //   985: ixor
    //   986: dup2
    //   987: if_icmpge -> 45
    //   990: pop
    //   991: dup2
    //   992: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   997: dup
    //   998: ldc 64512
    //   1000: iand
    //   1001: bipush #10
    //   1003: ishr
    //   1004: swap
    //   1005: bipush #6
    //   1007: ishl
    //   1008: ior
    //   1009: dup
    //   1010: ldc_w 61440
    //   1013: iand
    //   1014: bipush #12
    //   1016: ishr
    //   1017: swap
    //   1018: iconst_4
    //   1019: ishl
    //   1020: ior
    //   1021: sipush #131
    //   1024: iadd
    //   1025: sipush #157
    //   1028: ixor
    //   1029: dup
    //   1030: ldc 65472
    //   1032: iand
    //   1033: bipush #6
    //   1035: ishr
    //   1036: swap
    //   1037: bipush #10
    //   1039: ishl
    //   1040: ior
    //   1041: i2c
    //   1042: dup
    //   1043: dup2_x2
    //   1044: pop2
    //   1045: dup2_x2
    //   1046: dup2_x1
    //   1047: pop2
    //   1048: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1053: pop
    //   1054: ldc_w -1477525586
    //   1057: ldc_w -280520917
    //   1060: ishr
    //   1061: iconst_0
    //   1062: ior
    //   1063: ldc_w 131105
    //   1066: iand
    //   1067: iadd
    //   1068: swap
    //   1069: goto -> 974
    //   1072: swap
    //   1073: ldc_w -1635208508
    //   1076: ldc_w -1183618743
    //   1079: dup2
    //   1080: ixor
    //   1081: iand
    //   1082: iadd
    //   1083: bipush #10
    //   1085: ior
    //   1086: ldc_w 1074005050
    //   1089: iand
    //   1090: dup2
    //   1091: if_icmpge -> 738
    //   1094: pop
    //   1095: dup2
    //   1096: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1101: dup
    //   1102: ldc_w 49152
    //   1105: iand
    //   1106: bipush #14
    //   1108: ishr
    //   1109: swap
    //   1110: iconst_2
    //   1111: ishl
    //   1112: ior
    //   1113: sipush #179
    //   1116: isub
    //   1117: sipush #129
    //   1120: iadd
    //   1121: dup
    //   1122: iconst_0
    //   1123: iand
    //   1124: bipush #16
    //   1126: ishr
    //   1127: swap
    //   1128: iconst_0
    //   1129: ishl
    //   1130: ior
    //   1131: dup
    //   1132: ldc 65535
    //   1134: iand
    //   1135: iconst_0
    //   1136: ishr
    //   1137: swap
    //   1138: bipush #16
    //   1140: ishl
    //   1141: ior
    //   1142: i2c
    //   1143: dup
    //   1144: dup2_x2
    //   1145: pop2
    //   1146: dup2_x2
    //   1147: dup2_x1
    //   1148: pop2
    //   1149: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1154: pop
    //   1155: ldc_w 1544906808
    //   1158: ldc_w 146877723
    //   1161: isub
    //   1162: ldc_w 1398029084
    //   1165: ixor
    //   1166: iadd
    //   1167: swap
    //   1168: goto -> 1072
  }
  
  public void mg() {
    // Byte code:
    //   0: goto -> 16
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: aload_0
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   15: return
    //   16: goto -> 3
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
  public void gd(mk parammk) {
    // Byte code:
    //   0: goto -> 18
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   14: ifnull -> 83
    //   17: return
    //   18: ldc_w -1830747589
    //   21: istore_2
    //   22: goto -> 3
    //   25: aload_0
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   31: goto -> 197
    //   34: ldc_w 456573230
    //   37: dup
    //   38: ixor
    //   39: ldc_w -627809182
    //   42: ior
    //   43: ldc_w -625545885
    //   46: iand
    //   47: istore_2
    //   48: goto -> 100
    //   51: aload_0
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   57: ifeq -> 197
    //   60: aload_0
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   71: ifeq -> 183
    //   74: aload_0
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   80: goto -> 197
    //   83: ldc_w 395864440
    //   86: ldc_w 733875791
    //   89: dup_x1
    //   90: ixor
    //   91: iadd
    //   92: ldc_w -302573993
    //   95: ixor
    //   96: istore_2
    //   97: goto -> 100
    //   100: iload_2
    //   101: ldc_w 29166135
    //   104: isub
    //   105: ldc_w 475833354
    //   108: iadd
    //   109: ldc_w 517793996
    //   112: iadd
    //   113: ldc_w 182885793
    //   116: isub
    //   117: ldc_w 1041046896
    //   120: isub
    //   121: ldc_w 1652819920
    //   124: iadd
    //   125: lookupswitch default -> 51, -723227204 -> 196, -647481777 -> 25, -585092305 -> 168, 765539264 -> 51
    //   168: aload_0
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   179: ifnonnull -> 34
    //   182: return
    //   183: ldc_w 2059533024
    //   186: dup
    //   187: isub
    //   188: ldc_w -2040830223
    //   191: ixor
    //   192: istore_2
    //   193: goto -> 100
    //   196: return
    //   197: ldc_w 841910820
    //   200: ldc_w 2062200240
    //   203: ishl
    //   204: ldc_w 200515166
    //   207: ixor
    //   208: istore_2
    //   209: goto -> 100
  }
  
  @bd
  public void dws(may parammay) {
    // Byte code:
    //   0: goto -> 22
    //   3: ldc_w 1725277610
    //   6: ldc_w 691878058
    //   9: ior
    //   10: ldc_w -788078585
    //   13: ior
    //   14: ldc_w -775495209
    //   17: iand
    //   18: istore_2
    //   19: goto -> 214
    //   22: ldc_w 2137401818
    //   25: istore_2
    //   26: goto -> 323
    //   29: ldc_w 1165119970
    //   32: ldc_w -627351961
    //   35: ishr
    //   36: ldc_w -1900167287
    //   39: ixor
    //   40: istore_2
    //   41: goto -> 214
    //   44: aload_0
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   55: ifeq -> 195
    //   58: aload_0
    //   59: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   69: ifne -> 3
    //   72: aload_0
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   78: goto -> 3
    //   81: aload_0
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   87: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   92: ifeq -> 304
    //   95: aload_0
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   106: ifeq -> 304
    //   109: aload_0
    //   110: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   115: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   120: ifne -> 3
    //   123: aload_0
    //   124: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   129: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   134: ifne -> 3
    //   137: aload_0
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   143: goto -> 3
    //   146: aload_0
    //   147: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   152: iconst_m1
    //   153: if_icmpne -> 369
    //   156: aload_0
    //   157: aload_0
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   163: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   168: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   173: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   178: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   183: goto -> 369
    //   186: aload_0
    //   187: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   192: goto -> 3
    //   195: ldc_w -1202364332
    //   198: ldc_w 2133647471
    //   201: ishl
    //   202: ldc_w 941628532
    //   205: ior
    //   206: ldc_w 1051811837
    //   209: iand
    //   210: istore_2
    //   211: goto -> 214
    //   214: iload_2
    //   215: ldc_w 1246113012
    //   218: iadd
    //   219: ldc_w 77879737
    //   222: ixor
    //   223: ldc_w 1223009667
    //   226: iadd
    //   227: ldc_w 471418239
    //   230: isub
    //   231: ldc_w 2066975271
    //   234: iadd
    //   235: ldc_w 1945915374
    //   238: isub
    //   239: lookupswitch default -> 361, -1499227414 -> 81, -1161450738 -> 399, -1048374888 -> 146, 282946532 -> 186, 631793026 -> 338, 1286402559 -> 361, 1890377730 -> 44
    //   304: ldc_w 2042930797
    //   307: ldc_w -1109183834
    //   310: ishr
    //   311: ldc_w -309924608
    //   314: ior
    //   315: ldc_w -2166804
    //   318: iand
    //   319: istore_2
    //   320: goto -> 214
    //   323: aload_0
    //   324: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   329: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   334: ifnonnull -> 348
    //   337: return
    //   338: aload_0
    //   339: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   344: ifne -> 382
    //   347: return
    //   348: ldc_w -905086496
    //   351: dup
    //   352: iushr
    //   353: ldc_w 1622613992
    //   356: ixor
    //   357: istore_2
    //   358: goto -> 214
    //   361: aload_0
    //   362: iconst_1
    //   363: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   368: return
    //   369: ldc_w -859516008
    //   372: dup
    //   373: ior
    //   374: ldc_w -411369544
    //   377: ixor
    //   378: istore_2
    //   379: goto -> 214
    //   382: ldc_w -982690888
    //   385: ldc_w -1786158209
    //   388: dup_x1
    //   389: ior
    //   390: iand
    //   391: ldc_w -1440980335
    //   394: ixor
    //   395: istore_2
    //   396: goto -> 214
    //   399: aload_0
    //   400: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   405: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   410: ifeq -> 29
    //   413: aload_0
    //   414: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   419: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   424: ifne -> 3
    //   427: aload_0
    //   428: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   433: goto -> 3
  }
  
  public boolean gt(class_5321 paramclass_5321) {
    // Byte code:
    //   0: goto -> 16
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> test : (Lgc;Lnet/minecraft/class_5321;)Ljava/util/function/Predicate;
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   15: ireturn
    //   16: goto -> 3
  }
  
  public void jjk() {
    // Byte code:
    //   0: goto -> 43
    //   3: ldc_w 921897161
    //   6: dup
    //   7: ldc_w 1812004646
    //   10: imul
    //   11: ixor
    //   12: ldc_w 1766482321
    //   15: ior
    //   16: ldc_w -42304103
    //   19: iand
    //   20: istore_1
    //   21: goto -> 93
    //   24: ldc_w -965332679
    //   27: ldc_w -803430551
    //   30: iadd
    //   31: ldc_w 53401353
    //   34: ior
    //   35: ldc_w -2080442595
    //   38: iand
    //   39: istore_1
    //   40: goto -> 93
    //   43: ldc_w -754830065
    //   46: istore_1
    //   47: goto -> 264
    //   50: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   60: pop
    //   61: return
    //   62: ldc_w 1174501240
    //   65: dup
    //   66: ior
    //   67: ldc_w -1515550185
    //   70: ior
    //   71: ldc_w -1107629409
    //   74: iand
    //   75: istore_1
    //   76: goto -> 93
    //   79: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   89: ifeq -> 190
    //   92: return
    //   93: iload_1
    //   94: ldc_w 1672468449
    //   97: iadd
    //   98: ldc_w 451982599
    //   101: isub
    //   102: ldc_w 1265149568
    //   105: ixor
    //   106: ldc_w 1987654863
    //   109: iadd
    //   110: ldc_w 1549054179
    //   113: isub
    //   114: ldc_w 2004463747
    //   117: iadd
    //   118: lookupswitch default -> 176, -1574128579 -> 217, -322885586 -> 176, 414421970 -> 79, 517958498 -> 231, 916512488 -> 203, 1793004823 -> 50
    //   176: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   186: ifeq -> 24
    //   189: return
    //   190: ldc_w 1725524660
    //   193: dup
    //   194: imul
    //   195: ldc_w -1836697372
    //   198: ixor
    //   199: istore_1
    //   200: goto -> 93
    //   203: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   213: ifeq -> 245
    //   216: return
    //   217: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   222: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   227: ifeq -> 3
    //   230: return
    //   231: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   236: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   241: ifeq -> 62
    //   244: return
    //   245: ldc_w -2048589991
    //   248: ldc_w -2124433577
    //   251: iand
    //   252: ldc_w 1214849806
    //   255: ior
    //   256: ldc_w 1500062542
    //   259: iand
    //   260: istore_1
    //   261: goto -> 93
    //   264: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   269: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   274: ifeq -> 278
    //   277: return
    //   278: ldc_w 1054988396
    //   281: ldc_w -718395409
    //   284: ishr
    //   285: ldc_w -947171418
    //   288: ixor
    //   289: istore_1
    //   290: goto -> 93
  }
  
  public boolean gl(class_1799 paramclass_1799) {
    // Byte code:
    //   0: goto -> 132
    //   3: ireturn
    //   4: ldc_w -522756236
    //   7: ldc_w 1171407512
    //   10: ishr
    //   11: ldc_w 335809181
    //   14: ior
    //   15: ldc_w -686531683
    //   18: iand
    //   19: istore_2
    //   20: goto -> 139
    //   23: iconst_0
    //   24: goto -> 3
    //   27: aload_1
    //   28: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   38: ifne -> 4
    //   41: aload_1
    //   42: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   52: ifne -> 4
    //   55: aload_1
    //   56: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   66: ifne -> 4
    //   69: aload_1
    //   70: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   80: ifne -> 4
    //   83: aload_1
    //   84: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   89: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   94: ifne -> 4
    //   97: aload_1
    //   98: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   108: ifne -> 4
    //   111: aload_1
    //   112: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   117: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   122: ifeq -> 192
    //   125: goto -> 4
    //   128: iconst_1
    //   129: goto -> 3
    //   132: ldc_w 548514879
    //   135: istore_2
    //   136: goto -> 27
    //   139: iload_2
    //   140: ldc_w 619692565
    //   143: ixor
    //   144: ldc_w 190209519
    //   147: iadd
    //   148: ldc_w 1793068112
    //   151: isub
    //   152: ldc_w 1532101632
    //   155: isub
    //   156: ldc_w 1827072268
    //   159: ixor
    //   160: ldc_w 1464272828
    //   163: ixor
    //   164: lookupswitch default -> 128, 46008727 -> 128, 239228346 -> 23
    //   192: ldc_w 342646215
    //   195: ldc_w -511809462
    //   198: ior
    //   199: ldc_w 556716721
    //   202: ixor
    //   203: istore_2
    //   204: goto -> 139
  }
  
  public boolean rb() {
    // Byte code:
    //   0: goto -> 148
    //   3: iload_2
    //   4: ldc_w 1421928383
    //   7: isub
    //   8: ldc_w 1060726196
    //   11: iadd
    //   12: ldc_w 286519463
    //   15: ixor
    //   16: ldc_w 768006382
    //   19: iadd
    //   20: ldc_w 198158343
    //   23: iadd
    //   24: ldc_w 1790938075
    //   27: isub
    //   28: lookupswitch default -> 115, -839109797 -> 348, -102408883 -> 426, 161666987 -> 388, 336796523 -> 155, 656148665 -> 115, 837984092 -> 371, 1100543171 -> 236
    //   96: ldc_w -953645027
    //   99: ldc_w 1469461474
    //   102: ior
    //   103: ldc_w 1095472193
    //   106: ior
    //   107: ldc_w 1633653825
    //   110: iand
    //   111: istore_2
    //   112: goto -> 3
    //   115: iconst_0
    //   116: goto -> 407
    //   119: aload_0
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   130: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   135: astore_1
    //   136: aload_0
    //   137: aload_1
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   143: ifeq -> 457
    //   146: iconst_0
    //   147: ireturn
    //   148: ldc_w -1294350291
    //   151: istore_2
    //   152: goto -> 119
    //   155: aload_0
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   166: ifeq -> 315
    //   169: aload_1
    //   170: <illegal opcode> JNT : ()Lnet/minecraft/class_6862;
    //   175: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   180: ifne -> 315
    //   183: iconst_0
    //   184: ireturn
    //   185: ireturn
    //   186: iload_2
    //   187: ldc_w 116988160
    //   190: iadd
    //   191: ldc_w 429816292
    //   194: isub
    //   195: ldc_w 497119425
    //   198: iadd
    //   199: ldc_w 1219856786
    //   202: ixor
    //   203: ldc_w 1587586460
    //   206: ixor
    //   207: ldc_w 1354154953
    //   210: isub
    //   211: lookupswitch default -> 330, -884225631 -> 330, 30279968 -> 185
    //   236: aload_0
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   242: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   247: ifeq -> 295
    //   250: aload_0
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   256: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   261: ifeq -> 295
    //   264: aload_1
    //   265: <illegal opcode> JNT : ()Lnet/minecraft/class_6862;
    //   270: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   275: ifne -> 96
    //   278: aload_1
    //   279: <illegal opcode> JNT : ()Lnet/minecraft/class_6862;
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   289: ifeq -> 392
    //   292: goto -> 96
    //   295: ldc_w -171263127
    //   298: ldc_w -1278628574
    //   301: swap
    //   302: ishr
    //   303: ldc_w 11950337
    //   306: ior
    //   307: ldc_w 1773624065
    //   310: iand
    //   311: istore_2
    //   312: goto -> 3
    //   315: ldc_w -1137314877
    //   318: ldc_w -1111357566
    //   321: iadd
    //   322: ldc_w 911401434
    //   325: ixor
    //   326: istore_2
    //   327: goto -> 3
    //   330: ireturn
    //   331: ldc_w 1827869671
    //   334: dup
    //   335: ior
    //   336: ldc_w 61620336
    //   339: ior
    //   340: ldc_w 62845177
    //   343: iand
    //   344: istore_2
    //   345: goto -> 3
    //   348: iconst_1
    //   349: goto -> 375
    //   352: ldc_w -841297292
    //   355: ldc_w -2019973152
    //   358: isub
    //   359: ldc_w -2087791392
    //   362: ior
    //   363: ldc_w -1213211144
    //   366: iand
    //   367: istore_2
    //   368: goto -> 3
    //   371: iconst_0
    //   372: goto -> 375
    //   375: ldc_w -478281359
    //   378: dup
    //   379: ior
    //   380: ldc_w 476418294
    //   383: ixor
    //   384: istore_2
    //   385: goto -> 186
    //   388: iconst_1
    //   389: goto -> 407
    //   392: ldc_w 1451467996
    //   395: ldc_w -181661869
    //   398: isub
    //   399: ldc_w 1066004682
    //   402: ixor
    //   403: istore_2
    //   404: goto -> 3
    //   407: ldc_w -928919122
    //   410: ldc_w 1632476368
    //   413: ishr
    //   414: ldc_w 948195594
    //   417: ior
    //   418: ldc_w 966120202
    //   421: iand
    //   422: istore_2
    //   423: goto -> 186
    //   426: aload_0
    //   427: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   432: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   437: ifeq -> 331
    //   440: aload_1
    //   441: <illegal opcode> JNT : ()Lnet/minecraft/class_6862;
    //   446: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   451: ifeq -> 352
    //   454: goto -> 331
    //   457: ldc_w -163456549
    //   460: ldc_w -528924626
    //   463: ishl
    //   464: ldc_w 956928281
    //   467: ior
    //   468: ldc_w 2044305405
    //   471: iand
    //   472: istore_2
    //   473: goto -> 3
  }
  
  public void st() {
    // Byte code:
    //   0: goto -> 56
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: aload_0
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   20: if_icmpge -> 38
    //   23: aload_0
    //   24: dup
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   30: iconst_1
    //   31: iadd
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   37: return
    //   38: aload_0
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   44: <illegal opcode> JNT : (I)V
    //   49: aload_0
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   55: return
    //   56: goto -> 3
  }
  
  public void vw() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: iconst_m1
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   13: aload_0
    //   14: iconst_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   20: aload_0
    //   21: iconst_0
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   27: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 50
    //   3: ixor
    //   4: goto -> 211
    //   7: sipush #197
    //   10: goto -> 441
    //   13: ldc_w 122486200
    //   16: goto -> 236
    //   19: bipush #11
    //   21: goto -> 694
    //   24: iadd
    //   25: goto -> 1329
    //   28: dup
    //   29: goto -> 1093
    //   32: iadd
    //   33: goto -> 1114
    //   36: ior
    //   37: goto -> 731
    //   40: ldc_w 249221709
    //   43: goto -> 1361
    //   46: iadd
    //   47: goto -> 597
    //   50: goto -> 427
    //   53: ldc_w 2093285483
    //   56: goto -> 629
    //   59: pop2
    //   60: invokevirtual toString : ()Ljava/lang/String;
    //   63: ldc gc
    //   65: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   68: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   71: astore #6
    //   73: aload_3
    //   74: iconst_3
    //   75: aaload
    //   76: checkcast java/lang/String
    //   79: new java/lang/StringBuilder
    //   82: dup
    //   83: dup2_x1
    //   84: pop2
    //   85: invokespecial <init> : (Ljava/lang/String;)V
    //   88: ldc_w -9434074
    //   91: goto -> 1065
    //   94: ixor
    //   95: goto -> 380
    //   98: iadd
    //   99: goto -> 928
    //   102: ishr
    //   103: swap
    //   104: iconst_3
    //   105: goto -> 194
    //   108: isub
    //   109: goto -> 869
    //   112: swap
    //   113: aastore
    //   114: goto -> 1294
    //   117: ldc_w 641915177
    //   120: goto -> 1290
    //   123: pop2
    //   124: invokevirtual toString : ()Ljava/lang/String;
    //   127: iconst_0
    //   128: ldc gc
    //   130: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   133: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   136: astore #7
    //   138: iload #4
    //   140: goto -> 535
    //   143: i2c
    //   144: goto -> 1204
    //   147: swap
    //   148: dup
    //   149: invokevirtual length : ()I
    //   152: swap
    //   153: dup_x2
    //   154: pop
    //   155: goto -> 774
    //   158: ldc_w 1063892785
    //   161: goto -> 478
    //   164: iand
    //   165: goto -> 1182
    //   168: ldc_w 57344
    //   171: goto -> 1312
    //   174: bipush #25
    //   176: goto -> 988
    //   179: pop
    //   180: goto -> 662
    //   183: sipush #162
    //   186: goto -> 589
    //   189: bipush #66
    //   191: goto -> 248
    //   194: ishl
    //   195: goto -> 954
    //   198: ixor
    //   199: goto -> 1301
    //   202: bipush #39
    //   204: goto -> 1261
    //   207: ixor
    //   208: goto -> 264
    //   211: bipush #88
    //   213: goto -> 306
    //   216: ldc_w 180872265
    //   219: goto -> 474
    //   222: sipush #218
    //   225: goto -> 717
    //   228: ixor
    //   229: goto -> 884
    //   232: iconst_1
    //   233: goto -> 376
    //   236: iadd
    //   237: goto -> 400
    //   240: iand
    //   241: goto -> 470
    //   244: iadd
    //   245: goto -> 53
    //   248: ixor
    //   249: goto -> 919
    //   252: i2c
    //   253: goto -> 1136
    //   256: ixor
    //   257: goto -> 1186
    //   260: iadd
    //   261: goto -> 494
    //   264: ldc_w 551502187
    //   267: goto -> 713
    //   270: swap
    //   271: dup
    //   272: invokevirtual length : ()I
    //   275: swap
    //   276: dup_x2
    //   277: pop
    //   278: goto -> 298
    //   281: ldc_w 1262276891
    //   284: goto -> 423
    //   287: ishr
    //   288: swap
    //   289: bipush #16
    //   291: goto -> 1192
    //   294: iand
    //   295: goto -> 24
    //   298: dup2
    //   299: goto -> 650
    //   302: ixor
    //   303: goto -> 806
    //   306: ixor
    //   307: goto -> 825
    //   310: ior
    //   311: goto -> 411
    //   314: lookupswitch default -> 750, 965741351 -> 785, 1456345571 -> 1316, 1589416338 -> 1316, 1826656178 -> 842, 2007729113 -> 445
    //   364: swap
    //   365: iconst_5
    //   366: ishl
    //   367: goto -> 310
    //   370: ldc_w 1097141148
    //   373: goto -> 256
    //   376: ior
    //   377: goto -> 525
    //   380: ldc_w 560854559
    //   383: goto -> 817
    //   386: iadd
    //   387: goto -> 938
    //   390: ldc_w 298693798
    //   393: goto -> 1233
    //   396: ixor
    //   397: goto -> 765
    //   400: iconst_1
    //   401: goto -> 607
    //   404: sipush #180
    //   407: ixor
    //   408: goto -> 202
    //   411: sipush #182
    //   414: goto -> 108
    //   417: ldc_w 1836981230
    //   420: goto -> 302
    //   423: iadd
    //   424: goto -> 942
    //   427: aload_3
    //   428: iconst_4
    //   429: aaload
    //   430: checkcast java/lang/Integer
    //   433: invokevirtual intValue : ()I
    //   436: istore #10
    //   438: goto -> 980
    //   441: isub
    //   442: goto -> 698
    //   445: aload_0
    //   446: aload #7
    //   448: aload #5
    //   450: aload #6
    //   452: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   455: goto -> 1162
    //   458: iadd
    //   459: goto -> 112
    //   462: pop
    //   463: goto -> 974
    //   466: ishr
    //   467: goto -> 625
    //   470: iadd
    //   471: goto -> 771
    //   474: ixor
    //   475: goto -> 1059
    //   478: iadd
    //   479: goto -> 1101
    //   482: ior
    //   483: goto -> 1146
    //   486: iadd
    //   487: goto -> 222
    //   490: dup
    //   491: goto -> 1043
    //   494: ldc_w 380696248
    //   497: goto -> 1353
    //   500: ishr
    //   501: swap
    //   502: iconst_5
    //   503: goto -> 1121
    //   506: ixor
    //   507: goto -> 158
    //   510: i2c
    //   511: goto -> 1025
    //   514: ldc_w 551502187
    //   517: goto -> 821
    //   520: bipush #16
    //   522: goto -> 656
    //   525: ldc_w 3147077
    //   528: goto -> 294
    //   531: ixor
    //   532: goto -> 174
    //   535: ldc_w 626262099
    //   538: goto -> 244
    //   541: ldc_w 1216522879
    //   544: goto -> 396
    //   547: ldc_w 63488
    //   550: iand
    //   551: goto -> 1152
    //   554: iand
    //   555: goto -> 1248
    //   558: iand
    //   559: goto -> 32
    //   562: pop2
    //   563: invokevirtual toString : ()Ljava/lang/String;
    //   566: astore #5
    //   568: aload_3
    //   569: iconst_2
    //   570: aaload
    //   571: checkcast java/lang/String
    //   574: new java/lang/StringBuilder
    //   577: dup
    //   578: dup2_x1
    //   579: pop2
    //   580: invokespecial <init> : (Ljava/lang/String;)V
    //   583: ldc_w -1258929643
    //   586: goto -> 874
    //   589: iadd
    //   590: goto -> 252
    //   593: pop
    //   594: goto -> 1007
    //   597: sipush #209
    //   600: goto -> 621
    //   603: aaload
    //   604: goto -> 1014
    //   607: ior
    //   608: goto -> 909
    //   611: ldc_w 180872265
    //   614: goto -> 1158
    //   617: pop
    //   618: goto -> 1107
    //   621: isub
    //   622: goto -> 1200
    //   625: iadd
    //   626: goto -> 232
    //   629: ixor
    //   630: goto -> 958
    //   633: ixor
    //   634: goto -> 1285
    //   637: iadd
    //   638: goto -> 708
    //   641: bipush #81
    //   643: goto -> 736
    //   646: pop
    //   647: goto -> 1226
    //   650: if_icmpge -> 123
    //   653: goto -> 646
    //   656: ishr
    //   657: swap
    //   658: iconst_0
    //   659: goto -> 1257
    //   662: aload_3
    //   663: iconst_0
    //   664: aaload
    //   665: checkcast java/lang/Integer
    //   668: invokevirtual intValue : ()I
    //   671: istore #4
    //   673: aload_3
    //   674: iconst_1
    //   675: aaload
    //   676: checkcast java/lang/String
    //   679: new java/lang/StringBuilder
    //   682: dup
    //   683: dup2_x1
    //   684: pop2
    //   685: invokespecial <init> : (Ljava/lang/String;)V
    //   688: ldc_w 918490615
    //   691: goto -> 28
    //   694: ixor
    //   695: goto -> 143
    //   698: dup
    //   699: goto -> 1342
    //   702: sipush #201
    //   705: goto -> 830
    //   708: bipush #113
    //   710: goto -> 1196
    //   713: iadd
    //   714: goto -> 1347
    //   717: iadd
    //   718: goto -> 1265
    //   721: iadd
    //   722: goto -> 898
    //   725: if_icmpge -> 562
    //   728: goto -> 593
    //   731: bipush #78
    //   733: goto -> 633
    //   736: iadd
    //   737: goto -> 183
    //   740: ldc_w 63488
    //   743: goto -> 554
    //   746: iconst_2
    //   747: goto -> 778
    //   750: new java/lang/UnsupportedOperationException
    //   753: dup
    //   754: ldc_w 'Unsupported handle type!'
    //   757: invokespecial <init> : (Ljava/lang/String;)V
    //   760: athrow
    //   761: iadd
    //   762: goto -> 641
    //   765: ldc_w 1647395254
    //   768: goto -> 506
    //   771: goto -> 270
    //   774: dup2
    //   775: goto -> 1279
    //   778: ishr
    //   779: swap
    //   780: bipush #14
    //   782: goto -> 894
    //   785: aload_0
    //   786: aload #7
    //   788: aload #5
    //   790: aload #6
    //   792: ldc gc
    //   794: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   797: goto -> 1162
    //   800: ldc_w 546140614
    //   803: goto -> 915
    //   806: swap
    //   807: dup
    //   808: invokevirtual length : ()I
    //   811: swap
    //   812: dup_x2
    //   813: pop
    //   814: goto -> 838
    //   817: ixor
    //   818: goto -> 514
    //   821: iadd
    //   822: goto -> 281
    //   825: bipush #80
    //   827: goto -> 531
    //   830: iadd
    //   831: goto -> 7
    //   834: ior
    //   835: goto -> 1140
    //   838: dup2
    //   839: goto -> 725
    //   842: aload_0
    //   843: aload #7
    //   845: aload #6
    //   847: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   850: goto -> 1162
    //   853: ldc_w 193096264
    //   856: goto -> 1269
    //   859: astore_0
    //   860: new java/lang/invoke/MutableCallSite
    //   863: dup
    //   864: aload_0
    //   865: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   868: areturn
    //   869: bipush #47
    //   871: goto -> 486
    //   874: ldc_w 577443334
    //   877: goto -> 98
    //   880: iadd
    //   881: goto -> 541
    //   884: ldc_w 1299604028
    //   887: goto -> 198
    //   890: iadd
    //   891: goto -> 903
    //   894: ishl
    //   895: goto -> 36
    //   898: bipush #25
    //   900: goto -> 761
    //   903: ldc_w 1788468573
    //   906: goto -> 997
    //   909: ldc_w 570430337
    //   912: goto -> 558
    //   915: isub
    //   916: goto -> 117
    //   919: bipush #57
    //   921: goto -> 46
    //   924: iconst_0
    //   925: goto -> 1021
    //   928: iconst_0
    //   929: goto -> 482
    //   932: sipush #151
    //   935: goto -> 3
    //   938: dup
    //   939: goto -> 168
    //   942: ldc_w 380696248
    //   945: goto -> 1075
    //   948: ldc_w 65532
    //   951: goto -> 1097
    //   954: ior
    //   955: goto -> 1037
    //   958: ldc_w 1657245142
    //   961: goto -> 880
    //   964: iconst_1
    //   965: goto -> 1253
    //   968: ldc_w 1912652041
    //   971: goto -> 240
    //   974: ldc_w -1995424141
    //   977: goto -> 490
    //   980: getstatic gc.ozh : [Ljava/lang/invoke/MethodHandle;
    //   983: iload #10
    //   985: goto -> 1176
    //   988: ixor
    //   989: goto -> 19
    //   992: bipush #115
    //   994: goto -> 386
    //   997: iadd
    //   998: goto -> 800
    //   1001: ldc_w 249221709
    //   1004: goto -> 1338
    //   1007: dup2
    //   1008: invokevirtual charAt : (I)C
    //   1011: goto -> 1071
    //   1014: dup
    //   1015: ifnonnull -> 1162
    //   1018: goto -> 179
    //   1021: iand
    //   1022: goto -> 520
    //   1025: dup
    //   1026: dup2_x2
    //   1027: pop2
    //   1028: dup2_x2
    //   1029: dup2_x1
    //   1030: pop2
    //   1031: invokevirtual setCharAt : (IC)V
    //   1034: goto -> 1051
    //   1037: sipush #198
    //   1040: goto -> 637
    //   1043: ior
    //   1044: goto -> 964
    //   1047: pop
    //   1048: goto -> 853
    //   1051: pop
    //   1052: goto -> 1220
    //   1055: ior
    //   1056: goto -> 510
    //   1059: ldc_w 298693798
    //   1062: goto -> 458
    //   1065: ldc_w -602447093
    //   1068: goto -> 834
    //   1071: dup
    //   1072: goto -> 547
    //   1075: iadd
    //   1076: goto -> 40
    //   1079: dup
    //   1080: goto -> 466
    //   1083: ldc_w 902773982
    //   1086: goto -> 1357
    //   1089: ior
    //   1090: goto -> 189
    //   1093: iadd
    //   1094: goto -> 417
    //   1097: iand
    //   1098: goto -> 746
    //   1101: ldc_w 1792638891
    //   1104: goto -> 890
    //   1107: dup2
    //   1108: invokevirtual charAt : (I)C
    //   1111: goto -> 1129
    //   1114: goto -> 147
    //   1117: iand
    //   1118: goto -> 147
    //   1121: ishl
    //   1122: goto -> 1089
    //   1125: dup
    //   1126: goto -> 740
    //   1129: sipush #215
    //   1132: iadd
    //   1133: goto -> 992
    //   1136: dup
    //   1137: goto -> 1237
    //   1140: ldc_w -8949969
    //   1143: goto -> 1216
    //   1146: sipush #864
    //   1149: goto -> 1117
    //   1152: bipush #11
    //   1154: ishr
    //   1155: goto -> 364
    //   1158: ixor
    //   1159: goto -> 390
    //   1162: dup
    //   1163: getstatic gc.ozh : [Ljava/lang/invoke/MethodHandle;
    //   1166: swap
    //   1167: iload #10
    //   1169: goto -> 1083
    //   1172: ior
    //   1173: goto -> 932
    //   1176: ldc_w 902773982
    //   1179: goto -> 1275
    //   1182: iconst_0
    //   1183: goto -> 287
    //   1186: ldc_w 1299604028
    //   1189: goto -> 94
    //   1192: ishl
    //   1193: goto -> 1172
    //   1196: isub
    //   1197: goto -> 1125
    //   1200: dup
    //   1201: goto -> 924
    //   1204: dup
    //   1205: dup2_x2
    //   1206: pop2
    //   1207: dup2_x2
    //   1208: dup2_x1
    //   1209: pop2
    //   1210: invokevirtual setCharAt : (IC)V
    //   1213: goto -> 462
    //   1216: ixor
    //   1217: goto -> 270
    //   1220: ldc_w -701331859
    //   1223: goto -> 13
    //   1226: dup2
    //   1227: invokevirtual charAt : (I)C
    //   1230: goto -> 404
    //   1233: iadd
    //   1234: goto -> 603
    //   1237: dup2_x2
    //   1238: pop2
    //   1239: dup2_x2
    //   1240: dup2_x1
    //   1241: pop2
    //   1242: invokevirtual setCharAt : (IC)V
    //   1245: goto -> 1047
    //   1248: bipush #11
    //   1250: goto -> 500
    //   1253: ior
    //   1254: goto -> 968
    //   1257: ishl
    //   1258: goto -> 1055
    //   1261: iadd
    //   1262: goto -> 702
    //   1265: dup
    //   1266: goto -> 948
    //   1269: ldc_w 219036520
    //   1272: goto -> 1079
    //   1275: ixor
    //   1276: goto -> 370
    //   1279: if_icmpge -> 59
    //   1282: goto -> 617
    //   1285: bipush #9
    //   1287: goto -> 721
    //   1290: ixor
    //   1291: goto -> 314
    //   1294: aload_2
    //   1295: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1298: goto -> 859
    //   1301: ldc_w 560854559
    //   1304: goto -> 207
    //   1307: bipush #13
    //   1309: goto -> 102
    //   1312: iand
    //   1313: goto -> 1307
    //   1316: aload_0
    //   1317: aload #7
    //   1319: aload #5
    //   1321: aload #6
    //   1323: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1326: goto -> 1162
    //   1329: goto -> 806
    //   1332: ldc_w 1097141148
    //   1335: goto -> 228
    //   1338: ixor
    //   1339: goto -> 216
    //   1342: ldc 65535
    //   1344: goto -> 164
    //   1347: ldc_w 1262276891
    //   1350: goto -> 260
    //   1353: iadd
    //   1354: goto -> 1001
    //   1357: ixor
    //   1358: goto -> 1332
    //   1361: ixor
    //   1362: goto -> 611
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 930
    //   3: bipush #24
    //   5: ixor
    //   6: goto -> 386
    //   9: ldc_w 824282623
    //   12: goto -> 15
    //   15: ixor
    //   16: goto -> 1216
    //   19: nop
    //   20: nop
    //   21: nop
    //   22: nop
    //   23: nop
    //   24: athrow
    //   25: ishl
    //   26: ior
    //   27: goto -> 3
    //   30: ldc_w -969154459
    //   33: ixor
    //   34: goto -> 951
    //   37: ldc 65534
    //   39: goto -> 976
    //   42: ixor
    //   43: goto -> 834
    //   46: iadd
    //   47: goto -> 1059
    //   50: bipush #64
    //   52: isub
    //   53: goto -> 1090
    //   56: dup2
    //   57: if_icmpge -> 79
    //   60: goto -> 1308
    //   63: if_icmpge -> 1141
    //   66: goto -> 499
    //   69: pop
    //   70: goto -> 1282
    //   73: iand
    //   74: bipush #10
    //   76: goto -> 268
    //   79: pop2
    //   80: invokevirtual toString : ()Ljava/lang/String;
    //   83: ldc gc
    //   85: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   88: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   91: invokevirtual returnType : ()Ljava/lang/Class;
    //   94: astore #7
    //   96: aload_0
    //   97: aload #6
    //   99: aload #5
    //   101: aload #7
    //   103: iload #4
    //   105: goto -> 296
    //   108: iload #11
    //   110: ifeq -> 237
    //   113: goto -> 592
    //   116: ldc_w 1811545324
    //   119: goto -> 838
    //   122: sipush #254
    //   125: iadd
    //   126: goto -> 247
    //   129: ldc_w 1837376313
    //   132: goto -> 1129
    //   135: ior
    //   136: goto -> 756
    //   139: ixor
    //   140: goto -> 653
    //   143: isub
    //   144: goto -> 199
    //   147: astore_0
    //   148: new java/lang/invoke/MutableCallSite
    //   151: dup
    //   152: aload_0
    //   153: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   156: areturn
    //   157: bipush #10
    //   159: goto -> 938
    //   162: swap
    //   163: bipush #11
    //   165: ishl
    //   166: ior
    //   167: goto -> 290
    //   170: ldc_w 738324721
    //   173: goto -> 903
    //   176: dup
    //   177: ifnonnull -> 108
    //   180: goto -> 475
    //   183: ixor
    //   184: goto -> 980
    //   187: bipush #41
    //   189: iadd
    //   190: goto -> 613
    //   193: ldc_w -1938262401
    //   196: goto -> 315
    //   199: ldc_w 1512373351
    //   202: goto -> 721
    //   205: iadd
    //   206: goto -> 1288
    //   209: isub
    //   210: goto -> 262
    //   213: ishl
    //   214: ior
    //   215: goto -> 221
    //   218: goto -> 337
    //   221: bipush #66
    //   223: isub
    //   224: goto -> 451
    //   227: ldc_w 1512373351
    //   230: goto -> 858
    //   233: iconst_1
    //   234: goto -> 308
    //   237: dup
    //   238: getstatic gc.ozh : [Ljava/lang/invoke/MethodHandle;
    //   241: swap
    //   242: iload #10
    //   244: goto -> 709
    //   247: dup
    //   248: ldc_w 61440
    //   251: iand
    //   252: bipush #12
    //   254: ishr
    //   255: swap
    //   256: iconst_4
    //   257: ishl
    //   258: ior
    //   259: goto -> 275
    //   262: ldc_w 997194384
    //   265: goto -> 578
    //   268: ishr
    //   269: swap
    //   270: bipush #6
    //   272: goto -> 213
    //   275: dup
    //   276: ldc_w 65520
    //   279: iand
    //   280: iconst_4
    //   281: ishr
    //   282: swap
    //   283: bipush #12
    //   285: ishl
    //   286: ior
    //   287: goto -> 785
    //   290: bipush #99
    //   292: ixor
    //   293: goto -> 730
    //   296: ldc_w 604565788
    //   299: goto -> 139
    //   302: iand
    //   303: bipush #7
    //   305: goto -> 896
    //   308: ishr
    //   309: swap
    //   310: bipush #15
    //   312: goto -> 620
    //   315: ldc_w -395573082
    //   318: iadd
    //   319: goto -> 1334
    //   322: ldc_w -1650505643
    //   325: ixor
    //   326: goto -> 30
    //   329: dup
    //   330: goto -> 698
    //   333: iadd
    //   334: goto -> 673
    //   337: aload_3
    //   338: iconst_0
    //   339: aaload
    //   340: checkcast java/lang/Integer
    //   343: invokevirtual intValue : ()I
    //   346: istore #4
    //   348: aload_3
    //   349: iconst_1
    //   350: aaload
    //   351: checkcast java/lang/String
    //   354: new java/lang/StringBuilder
    //   357: dup
    //   358: dup2_x1
    //   359: pop2
    //   360: invokespecial <init> : (Ljava/lang/String;)V
    //   363: ldc_w -2029711615
    //   366: goto -> 193
    //   369: dup
    //   370: goto -> 736
    //   373: dup
    //   374: iconst_0
    //   375: iand
    //   376: bipush #16
    //   378: ishr
    //   379: swap
    //   380: iconst_0
    //   381: ishl
    //   382: ior
    //   383: goto -> 961
    //   386: i2c
    //   387: goto -> 819
    //   390: swap
    //   391: dup
    //   392: invokevirtual length : ()I
    //   395: swap
    //   396: dup_x2
    //   397: pop
    //   398: goto -> 503
    //   401: sipush #249
    //   404: iadd
    //   405: goto -> 1222
    //   408: pop2
    //   409: invokevirtual toString : ()Ljava/lang/String;
    //   412: astore #5
    //   414: aload_3
    //   415: iconst_2
    //   416: aaload
    //   417: checkcast java/lang/String
    //   420: new java/lang/StringBuilder
    //   423: dup
    //   424: dup2_x1
    //   425: pop2
    //   426: invokespecial <init> : (Ljava/lang/String;)V
    //   429: ldc_w 1118476773
    //   432: goto -> 1076
    //   435: iadd
    //   436: goto -> 1229
    //   439: getstatic gc.ozh : [Ljava/lang/invoke/MethodHandle;
    //   442: iload #10
    //   444: goto -> 129
    //   447: iand
    //   448: goto -> 157
    //   451: dup
    //   452: ldc 65528
    //   454: goto -> 1198
    //   457: ixor
    //   458: goto -> 918
    //   461: dup2
    //   462: invokevirtual charAt : (I)C
    //   465: goto -> 369
    //   468: ldc_w -1871298956
    //   471: ixor
    //   472: goto -> 781
    //   475: pop
    //   476: goto -> 218
    //   479: ishl
    //   480: ior
    //   481: goto -> 187
    //   484: iconst_2
    //   485: goto -> 457
    //   488: ldc_w 1780589792
    //   491: ixor
    //   492: goto -> 468
    //   495: ixor
    //   496: goto -> 1065
    //   499: pop
    //   500: goto -> 461
    //   503: dup2
    //   504: goto -> 63
    //   507: aload_2
    //   508: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   511: goto -> 147
    //   514: sipush #224
    //   517: isub
    //   518: goto -> 373
    //   521: lookupswitch default -> 1253, 245903724 -> 750, 316289434 -> 1312, 1961092666 -> 775, 2102055160 -> 805
    //   564: isub
    //   565: goto -> 1016
    //   568: ixor
    //   569: goto -> 390
    //   572: ldc 65024
    //   574: iand
    //   575: goto -> 1119
    //   578: iadd
    //   579: goto -> 1035
    //   582: ldc_w 476021233
    //   585: goto -> 659
    //   588: iadd
    //   589: goto -> 725
    //   592: goto -> 507
    //   595: ldc_w 499198096
    //   598: goto -> 1181
    //   601: ixor
    //   602: goto -> 9
    //   605: isub
    //   606: goto -> 521
    //   609: ior
    //   610: goto -> 1030
    //   613: dup
    //   614: ldc_w 65408
    //   617: goto -> 302
    //   620: ishl
    //   621: goto -> 881
    //   624: iadd
    //   625: goto -> 1338
    //   628: ixor
    //   629: goto -> 885
    //   632: iconst_0
    //   633: istore #11
    //   635: aload_3
    //   636: iconst_4
    //   637: aaload
    //   638: checkcast java/lang/Integer
    //   641: invokevirtual intValue : ()I
    //   644: istore #10
    //   646: goto -> 439
    //   649: isub
    //   650: goto -> 1041
    //   653: ldc_w 423508481
    //   656: goto -> 183
    //   659: ixor
    //   660: goto -> 1010
    //   663: iadd
    //   664: goto -> 766
    //   667: ldc_w 1408581405
    //   670: goto -> 866
    //   673: ldc_w 772667392
    //   676: goto -> 205
    //   679: swap
    //   680: dup
    //   681: invokevirtual length : ()I
    //   684: swap
    //   685: dup_x2
    //   686: pop
    //   687: goto -> 56
    //   690: dup2
    //   691: goto -> 1004
    //   694: iadd
    //   695: goto -> 116
    //   698: dup2_x2
    //   699: pop2
    //   700: dup2_x2
    //   701: dup2_x1
    //   702: pop2
    //   703: invokevirtual setCharAt : (IC)V
    //   706: goto -> 1082
    //   709: ldc_w 1837376313
    //   712: goto -> 209
    //   715: ldc_w 1835363431
    //   718: goto -> 811
    //   721: ixor
    //   722: goto -> 715
    //   725: swap
    //   726: aastore
    //   727: goto -> 507
    //   730: dup
    //   731: ldc 64512
    //   733: goto -> 73
    //   736: ldc_w 65504
    //   739: iand
    //   740: goto -> 1114
    //   743: ishr
    //   744: swap
    //   745: bipush #13
    //   747: goto -> 933
    //   750: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   753: goto -> 108
    //   756: dup
    //   757: goto -> 37
    //   760: ldc_w 738324721
    //   763: goto -> 435
    //   766: ldc_w 1359185433
    //   769: goto -> 649
    //   772: goto -> 679
    //   775: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   778: goto -> 108
    //   781: iadd
    //   782: goto -> 772
    //   785: dup
    //   786: ldc_w 65408
    //   789: iand
    //   790: bipush #7
    //   792: ishr
    //   793: swap
    //   794: bipush #9
    //   796: ishl
    //   797: ior
    //   798: goto -> 1125
    //   801: iadd
    //   802: goto -> 484
    //   805: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   808: goto -> 108
    //   811: ixor
    //   812: goto -> 760
    //   815: ixor
    //   816: goto -> 679
    //   819: dup
    //   820: goto -> 870
    //   823: swap
    //   824: bipush #7
    //   826: ishl
    //   827: goto -> 135
    //   830: iand
    //   831: goto -> 1235
    //   834: iadd
    //   835: goto -> 1294
    //   838: ixor
    //   839: goto -> 1302
    //   842: isub
    //   843: goto -> 1322
    //   846: sipush #173
    //   849: goto -> 495
    //   852: ldc_w -1811939328
    //   855: goto -> 568
    //   858: ixor
    //   859: goto -> 1210
    //   862: ixor
    //   863: goto -> 582
    //   866: iadd
    //   867: goto -> 1264
    //   870: dup2_x2
    //   871: pop2
    //   872: dup2_x2
    //   873: dup2_x1
    //   874: pop2
    //   875: invokevirtual setCharAt : (IC)V
    //   878: goto -> 1137
    //   881: ior
    //   882: goto -> 846
    //   885: swap
    //   886: dup
    //   887: invokevirtual length : ()I
    //   890: swap
    //   891: dup_x2
    //   892: pop
    //   893: goto -> 690
    //   896: ishr
    //   897: swap
    //   898: bipush #9
    //   900: goto -> 25
    //   903: iadd
    //   904: goto -> 667
    //   907: dup2
    //   908: invokevirtual charAt : (I)C
    //   911: goto -> 514
    //   914: ixor
    //   915: goto -> 170
    //   918: sipush #128
    //   921: goto -> 1133
    //   924: sipush #130
    //   927: goto -> 801
    //   930: goto -> 632
    //   933: ishl
    //   934: ior
    //   935: goto -> 401
    //   938: ishr
    //   939: swap
    //   940: bipush #6
    //   942: goto -> 1026
    //   945: ldc_w 997194384
    //   948: goto -> 694
    //   951: iadd
    //   952: goto -> 1111
    //   955: ldc_w 2081415568
    //   958: goto -> 830
    //   961: dup
    //   962: ldc_w 57344
    //   965: iand
    //   966: bipush #13
    //   968: ishr
    //   969: swap
    //   970: iconst_3
    //   971: ishl
    //   972: ior
    //   973: goto -> 1185
    //   976: iand
    //   977: goto -> 233
    //   980: ldc_w 1049785532
    //   983: goto -> 46
    //   986: ishr
    //   987: swap
    //   988: iconst_1
    //   989: goto -> 479
    //   992: ldc_w 1479456608
    //   995: swap
    //   996: ishl
    //   997: goto -> 1070
    //   1000: pop
    //   1001: goto -> 1203
    //   1004: if_icmpge -> 408
    //   1007: goto -> 1000
    //   1010: ldc_w 2006500779
    //   1013: goto -> 333
    //   1016: ldc_w 1186386769
    //   1019: goto -> 588
    //   1022: isub
    //   1023: goto -> 924
    //   1026: ishl
    //   1027: goto -> 609
    //   1030: bipush #60
    //   1032: goto -> 842
    //   1035: ldc_w 1811545324
    //   1038: goto -> 1249
    //   1041: ldc_w 1186386769
    //   1044: goto -> 624
    //   1047: ldc_w 1537517617
    //   1050: goto -> 322
    //   1053: ldc_w -1687519693
    //   1056: goto -> 992
    //   1059: ldc_w 748804815
    //   1062: goto -> 862
    //   1065: bipush #72
    //   1067: goto -> 1022
    //   1070: ldc_w -1157627903
    //   1073: goto -> 42
    //   1076: ldc_w -890957926
    //   1079: goto -> 1177
    //   1082: pop
    //   1083: goto -> 1053
    //   1086: i2c
    //   1087: goto -> 329
    //   1090: dup
    //   1091: ldc 65024
    //   1093: iand
    //   1094: bipush #9
    //   1096: ishr
    //   1097: swap
    //   1098: bipush #7
    //   1100: ishl
    //   1101: ior
    //   1102: goto -> 122
    //   1105: ldc_w -203329500
    //   1108: goto -> 628
    //   1111: goto -> 390
    //   1114: iconst_5
    //   1115: ishr
    //   1116: goto -> 162
    //   1119: bipush #9
    //   1121: ishr
    //   1122: goto -> 823
    //   1125: i2c
    //   1126: goto -> 1270
    //   1129: isub
    //   1130: goto -> 945
    //   1133: iadd
    //   1134: goto -> 1245
    //   1137: pop
    //   1138: goto -> 1047
    //   1141: pop2
    //   1142: invokevirtual toString : ()Ljava/lang/String;
    //   1145: iconst_0
    //   1146: ldc gc
    //   1148: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1151: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1154: astore #6
    //   1156: aload_3
    //   1157: iconst_3
    //   1158: aaload
    //   1159: checkcast java/lang/String
    //   1162: new java/lang/StringBuilder
    //   1165: dup
    //   1166: dup2_x1
    //   1167: pop2
    //   1168: invokespecial <init> : (Ljava/lang/String;)V
    //   1171: ldc_w 220261277
    //   1174: goto -> 955
    //   1177: ishl
    //   1178: goto -> 852
    //   1181: isub
    //   1182: goto -> 227
    //   1185: dup
    //   1186: iconst_0
    //   1187: iand
    //   1188: bipush #16
    //   1190: ishr
    //   1191: swap
    //   1192: iconst_0
    //   1193: ishl
    //   1194: ior
    //   1195: goto -> 50
    //   1198: iand
    //   1199: iconst_3
    //   1200: goto -> 743
    //   1203: dup2
    //   1204: invokevirtual charAt : (I)C
    //   1207: goto -> 1318
    //   1210: ldc_w 1835363431
    //   1213: goto -> 914
    //   1216: ldc_w 218098169
    //   1219: goto -> 605
    //   1222: dup
    //   1223: ldc_w 32768
    //   1226: goto -> 1328
    //   1229: ldc_w 1408581405
    //   1232: goto -> 663
    //   1235: ldc_w 201384336
    //   1238: goto -> 815
    //   1241: iadd
    //   1242: goto -> 1086
    //   1245: dup
    //   1246: goto -> 1297
    //   1249: ixor
    //   1250: goto -> 595
    //   1253: new java/lang/UnsupportedOperationException
    //   1256: dup
    //   1257: ldc_w 'Unsupported handle type!'
    //   1260: invokespecial <init> : (Ljava/lang/String;)V
    //   1263: athrow
    //   1264: ldc_w 1359185433
    //   1267: goto -> 564
    //   1270: dup
    //   1271: dup2_x2
    //   1272: pop2
    //   1273: dup2_x2
    //   1274: dup2_x1
    //   1275: pop2
    //   1276: invokevirtual setCharAt : (IC)V
    //   1279: goto -> 69
    //   1282: ldc_w -94922091
    //   1285: goto -> 488
    //   1288: ldc_w 842006460
    //   1291: goto -> 601
    //   1294: goto -> 885
    //   1297: ldc 64512
    //   1299: goto -> 447
    //   1302: ldc_w 499198096
    //   1305: goto -> 143
    //   1308: pop
    //   1309: goto -> 907
    //   1312: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1315: goto -> 108
    //   1318: dup
    //   1319: goto -> 572
    //   1322: sipush #155
    //   1325: goto -> 1241
    //   1328: iand
    //   1329: bipush #15
    //   1331: goto -> 986
    //   1334: ixor
    //   1335: goto -> 1105
    //   1338: aaload
    //   1339: goto -> 176
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\gc.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */