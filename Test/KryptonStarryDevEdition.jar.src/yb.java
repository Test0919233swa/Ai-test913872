import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum yb {
  yn, gqx, pcw, vas, im, jiu;
  
  public String name;
  
  public String pzn;
  
  public static final MethodHandle[] fso;
  
  yb(String paramString1, String paramString2) {
    this.name = paramString1;
    this.pzn = paramString2;
  }
  
  static {
    // Byte code:
    //   0: ldc 2044403762
    //   2: ldc 1704861680
    //   4: iushr
    //   5: bipush #70
    //   7: ior
    //   8: ldc -439744937
    //   10: iand
    //   11: anewarray java/lang/invoke/MethodHandle
    //   14: putstatic yb.fso : [Ljava/lang/invoke/MethodHandle;
    //   17: goto -> 344
    //   20: swap
    //   21: ldc 219486802
    //   23: ldc -1216743307
    //   25: ldc -408933211
    //   27: ior
    //   28: isub
    //   29: ldc 354098521
    //   31: ixor
    //   32: dup2
    //   33: if_icmpge -> 2175
    //   36: pop
    //   37: dup2
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   43: bipush #64
    //   45: isub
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
    //   58: ldc 63488
    //   60: iand
    //   61: bipush #11
    //   63: ishr
    //   64: swap
    //   65: iconst_5
    //   66: ishl
    //   67: ior
    //   68: dup
    //   69: ldc 49152
    //   71: iand
    //   72: bipush #14
    //   74: ishr
    //   75: swap
    //   76: iconst_2
    //   77: ishl
    //   78: ior
    //   79: dup
    //   80: ldc 65408
    //   82: iand
    //   83: bipush #7
    //   85: ishr
    //   86: swap
    //   87: bipush #9
    //   89: ishl
    //   90: ior
    //   91: i2c
    //   92: dup
    //   93: dup2_x2
    //   94: pop2
    //   95: dup2_x2
    //   96: dup2_x1
    //   97: pop2
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   103: pop
    //   104: ldc -1598894858
    //   106: ldc -985726622
    //   108: ior
    //   109: iconst_1
    //   110: ior
    //   111: ldc 302002185
    //   113: iand
    //   114: iadd
    //   115: swap
    //   116: goto -> 20
    //   119: pop2
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   130: checkcast yb
    //   133: putstatic yb.gqx : Lyb;
    //   136: ldc 1984428480
    //   138: dup
    //   139: iadd
    //   140: iconst_0
    //   141: ior
    //   142: ldc 290456597
    //   144: iand
    //   145: ldc '뿐翕㿒ￓ뿔'
    //   147: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   152: checkcast java/lang/StringBuilder
    //   155: goto -> 269
    //   158: pop2
    //   159: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   164: iconst_4
    //   165: ldc -1216962840
    //   167: ldc -142893724
    //   169: ldc -955159678
    //   171: ixor
    //   172: imul
    //   173: ldc 492156016
    //   175: ixor
    //   176: ldc '䁁聅䁈쁅聅䁉'
    //   178: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   183: checkcast java/lang/StringBuilder
    //   186: goto -> 347
    //   189: swap
    //   190: ldc 649433206
    //   192: dup
    //   193: ior
    //   194: iconst_4
    //   195: ior
    //   196: ldc -666366329
    //   198: iand
    //   199: dup2
    //   200: if_icmpge -> 532
    //   203: pop
    //   204: dup2
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   210: bipush #22
    //   212: isub
    //   213: bipush #88
    //   215: ixor
    //   216: sipush #222
    //   219: isub
    //   220: dup
    //   221: ldc 57344
    //   223: iand
    //   224: bipush #13
    //   226: ishr
    //   227: swap
    //   228: iconst_3
    //   229: ishl
    //   230: ior
    //   231: dup
    //   232: ldc 65528
    //   234: iand
    //   235: iconst_3
    //   236: ishr
    //   237: swap
    //   238: bipush #13
    //   240: ishl
    //   241: ior
    //   242: i2c
    //   243: dup
    //   244: dup2_x2
    //   245: pop2
    //   246: dup2_x2
    //   247: dup2_x1
    //   248: pop2
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   254: pop
    //   255: ldc -1079883642
    //   257: dup
    //   258: dup
    //   259: ishl
    //   260: ixor
    //   261: ldc 1462790407
    //   263: ixor
    //   264: iadd
    //   265: swap
    //   266: goto -> 189
    //   269: swap
    //   270: ldc 216339237
    //   272: ldc -606141571
    //   274: imul
    //   275: iconst_5
    //   276: ior
    //   277: ldc 10560047
    //   279: iand
    //   280: dup2
    //   281: if_icmpge -> 1216
    //   284: pop
    //   285: dup2
    //   286: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   291: dup
    //   292: ldc 49152
    //   294: iand
    //   295: bipush #14
    //   297: ishr
    //   298: swap
    //   299: iconst_2
    //   300: ishl
    //   301: ior
    //   302: sipush #129
    //   305: iadd
    //   306: bipush #24
    //   308: ixor
    //   309: bipush #126
    //   311: ixor
    //   312: sipush #159
    //   315: iadd
    //   316: i2c
    //   317: dup
    //   318: dup2_x2
    //   319: pop2
    //   320: dup2_x2
    //   321: dup2_x1
    //   322: pop2
    //   323: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   328: pop
    //   329: ldc 1500037435
    //   331: ldc -1937419094
    //   333: dup
    //   334: ixor
    //   335: iadd
    //   336: ldc 1500037434
    //   338: ixor
    //   339: iadd
    //   340: swap
    //   341: goto -> 269
    //   344: goto -> 712
    //   347: swap
    //   348: ldc -1223345934
    //   350: ldc 595396335
    //   352: iand
    //   353: ldc 588579044
    //   355: ixor
    //   356: dup2
    //   357: if_icmpge -> 1690
    //   360: pop
    //   361: dup2
    //   362: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   367: dup
    //   368: ldc 49152
    //   370: iand
    //   371: bipush #14
    //   373: ishr
    //   374: swap
    //   375: iconst_2
    //   376: ishl
    //   377: ior
    //   378: sipush #171
    //   381: ixor
    //   382: sipush #235
    //   385: ixor
    //   386: sipush #178
    //   389: isub
    //   390: sipush #193
    //   393: ixor
    //   394: i2c
    //   395: dup
    //   396: dup2_x2
    //   397: pop2
    //   398: dup2_x2
    //   399: dup2_x1
    //   400: pop2
    //   401: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   406: pop
    //   407: ldc -813398587
    //   409: dup
    //   410: ishr
    //   411: ldc -25418705
    //   413: ixor
    //   414: iadd
    //   415: swap
    //   416: goto -> 347
    //   419: swap
    //   420: ldc 551816470
    //   422: dup
    //   423: imul
    //   424: ldc -807715345
    //   426: ixor
    //   427: dup2
    //   428: if_icmpge -> 1758
    //   431: pop
    //   432: dup2
    //   433: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   438: dup
    //   439: ldc 61440
    //   441: iand
    //   442: bipush #12
    //   444: ishr
    //   445: swap
    //   446: iconst_4
    //   447: ishl
    //   448: ior
    //   449: dup
    //   450: ldc 57344
    //   452: iand
    //   453: bipush #13
    //   455: ishr
    //   456: swap
    //   457: iconst_3
    //   458: ishl
    //   459: ior
    //   460: dup
    //   461: ldc 65534
    //   463: iand
    //   464: iconst_1
    //   465: ishr
    //   466: swap
    //   467: bipush #15
    //   469: ishl
    //   470: ior
    //   471: bipush #101
    //   473: ixor
    //   474: bipush #120
    //   476: iadd
    //   477: i2c
    //   478: dup
    //   479: dup2_x2
    //   480: pop2
    //   481: dup2_x2
    //   482: dup2_x1
    //   483: pop2
    //   484: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   489: pop
    //   490: ldc -138868995
    //   492: ldc -178324333
    //   494: isub
    //   495: ldc 39455339
    //   497: ixor
    //   498: iadd
    //   499: swap
    //   500: goto -> 419
    //   503: pop2
    //   504: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   509: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   514: checkcast yb
    //   517: putstatic yb.jiu : Lyb;
    //   520: <illegal opcode> JNT : ()[Lyb;
    //   525: checkcast [Lyb;
    //   528: putstatic yb.luv : [Lyb;
    //   531: return
    //   532: pop2
    //   533: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   538: iconst_0
    //   539: ldc 16256242
    //   541: dup
    //   542: ldc 1309468020
    //   544: ishr
    //   545: iadd
    //   546: ldc 16256257
    //   548: ixor
    //   549: ldc '衮衸衷ࡾ衽ࡳ'
    //   551: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   556: checkcast java/lang/StringBuilder
    //   559: goto -> 928
    //   562: pop2
    //   563: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   568: ldc -22225153
    //   570: ldc -1265741972
    //   572: ixor
    //   573: iconst_0
    //   574: ior
    //   575: ldc -1789115360
    //   577: iand
    //   578: ldc '䃙㼦뼠뼤'
    //   580: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   585: checkcast java/lang/StringBuilder
    //   588: goto -> 1448
    //   591: pop2
    //   592: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   597: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   602: checkcast yb
    //   605: putstatic yb.pcw : Lyb;
    //   608: ldc_w -238280308
    //   611: ldc_w -582394488
    //   614: isub
    //   615: ldc_w 344114180
    //   618: ixor
    //   619: ldc_w '뿾돾ﯾꏾ꿾폾쿾ꟾ폾쿾꯾'
    //   622: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   627: checkcast java/lang/StringBuilder
    //   630: goto -> 419
    //   633: swap
    //   634: ldc_w 1163318701
    //   637: ldc_w 948997870
    //   640: dup
    //   641: ishr
    //   642: ishl
    //   643: ldc_w 358307505
    //   646: ixor
    //   647: dup2
    //   648: if_icmpge -> 591
    //   651: pop
    //   652: dup2
    //   653: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   658: bipush #34
    //   660: ixor
    //   661: sipush #217
    //   664: isub
    //   665: dup
    //   666: ldc_w 65532
    //   669: iand
    //   670: iconst_2
    //   671: ishr
    //   672: swap
    //   673: bipush #14
    //   675: ishl
    //   676: ior
    //   677: sipush #132
    //   680: isub
    //   681: bipush #60
    //   683: iadd
    //   684: i2c
    //   685: dup
    //   686: dup2_x2
    //   687: pop2
    //   688: dup2_x2
    //   689: dup2_x1
    //   690: pop2
    //   691: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   696: pop
    //   697: ldc_w 1066338003
    //   700: ldc_w 1074811511
    //   703: ishr
    //   704: bipush #126
    //   706: ixor
    //   707: iadd
    //   708: swap
    //   709: goto -> 633
    //   712: ldc_w 154155837
    //   715: ldc_w 954415962
    //   718: dup
    //   719: ishr
    //   720: ishr
    //   721: iconst_0
    //   722: ior
    //   723: ldc_w 434540599
    //   726: iand
    //   727: ldc_w 'ƏƋƉƎŝƀ'
    //   730: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   735: checkcast java/lang/StringBuilder
    //   738: goto -> 189
    //   741: swap
    //   742: ldc_w -1322685433
    //   745: ldc_w -990069758
    //   748: ishl
    //   749: ldc_w -995774439
    //   752: ixor
    //   753: dup2
    //   754: if_icmpge -> 1181
    //   757: pop
    //   758: dup2
    //   759: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   764: dup
    //   765: ldc_w 65535
    //   768: iand
    //   769: iconst_0
    //   770: ishr
    //   771: swap
    //   772: bipush #16
    //   774: ishl
    //   775: ior
    //   776: bipush #83
    //   778: iadd
    //   779: sipush #132
    //   782: iadd
    //   783: dup
    //   784: ldc 63488
    //   786: iand
    //   787: bipush #11
    //   789: ishr
    //   790: swap
    //   791: iconst_5
    //   792: ishl
    //   793: ior
    //   794: dup
    //   795: ldc 65528
    //   797: iand
    //   798: iconst_3
    //   799: ishr
    //   800: swap
    //   801: bipush #13
    //   803: ishl
    //   804: ior
    //   805: i2c
    //   806: dup
    //   807: dup2_x2
    //   808: pop2
    //   809: dup2_x2
    //   810: dup2_x1
    //   811: pop2
    //   812: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   817: pop
    //   818: ldc_w 2066059299
    //   821: ldc_w 1789514309
    //   824: ishr
    //   825: ldc_w 64564352
    //   828: ixor
    //   829: iadd
    //   830: swap
    //   831: goto -> 741
    //   834: swap
    //   835: ldc_w 1511271712
    //   838: ldc_w -786100696
    //   841: iand
    //   842: ldc_w 1342442534
    //   845: ixor
    //   846: dup2
    //   847: if_icmpge -> 1534
    //   850: pop
    //   851: dup2
    //   852: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   857: dup
    //   858: ldc_w 65024
    //   861: iand
    //   862: bipush #9
    //   864: ishr
    //   865: swap
    //   866: bipush #7
    //   868: ishl
    //   869: ior
    //   870: sipush #200
    //   873: iadd
    //   874: sipush #182
    //   877: ixor
    //   878: dup
    //   879: ldc 49152
    //   881: iand
    //   882: bipush #14
    //   884: ishr
    //   885: swap
    //   886: iconst_2
    //   887: ishl
    //   888: ior
    //   889: dup
    //   890: iconst_0
    //   891: iand
    //   892: bipush #16
    //   894: ishr
    //   895: swap
    //   896: iconst_0
    //   897: ishl
    //   898: ior
    //   899: i2c
    //   900: dup
    //   901: dup2_x2
    //   902: pop2
    //   903: dup2_x2
    //   904: dup2_x1
    //   905: pop2
    //   906: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   911: pop
    //   912: ldc_w 1350714413
    //   915: ldc_w -1303204943
    //   918: ishl
    //   919: ldc_w -2007367679
    //   922: ixor
    //   923: iadd
    //   924: swap
    //   925: goto -> 834
    //   928: swap
    //   929: ldc_w 227755725
    //   932: ldc_w 275420852
    //   935: ldc_w 2130962943
    //   938: imul
    //   939: iushr
    //   940: iconst_2
    //   941: ior
    //   942: ldc_w -1667562426
    //   945: iand
    //   946: dup2
    //   947: if_icmpge -> 1248
    //   950: pop
    //   951: dup2
    //   952: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   957: bipush #119
    //   959: isub
    //   960: dup
    //   961: ldc 65528
    //   963: iand
    //   964: iconst_3
    //   965: ishr
    //   966: swap
    //   967: bipush #13
    //   969: ishl
    //   970: ior
    //   971: sipush #241
    //   974: isub
    //   975: dup
    //   976: ldc 61440
    //   978: iand
    //   979: bipush #12
    //   981: ishr
    //   982: swap
    //   983: iconst_4
    //   984: ishl
    //   985: ior
    //   986: sipush #156
    //   989: ixor
    //   990: i2c
    //   991: dup
    //   992: dup2_x2
    //   993: pop2
    //   994: dup2_x2
    //   995: dup2_x1
    //   996: pop2
    //   997: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1002: pop
    //   1003: ldc_w -2121707978
    //   1006: ldc_w 1044512123
    //   1009: imul
    //   1010: iconst_1
    //   1011: ior
    //   1012: ldc_w 537133069
    //   1015: iand
    //   1016: iadd
    //   1017: swap
    //   1018: goto -> 928
    //   1021: pop2
    //   1022: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1027: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1032: checkcast yb
    //   1035: putstatic yb.vas : Lyb;
    //   1038: ldc_w -2008998107
    //   1041: ldc_w -2051265159
    //   1044: iushr
    //   1045: bipush #68
    //   1047: ixor
    //   1048: ldc_w 'ᡓ灒롒桒灒ᡓ'
    //   1051: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1056: checkcast java/lang/StringBuilder
    //   1059: goto -> 1582
    //   1062: pop2
    //   1063: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1068: ldc_w -606319003
    //   1071: ldc_w -147508208
    //   1074: ishr
    //   1075: sipush #-9252
    //   1078: ixor
    //   1079: ldc_w '絅﵉絈絆﵊﵍'
    //   1082: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1087: checkcast java/lang/StringBuilder
    //   1090: goto -> 2078
    //   1093: swap
    //   1094: ldc_w -1623677000
    //   1097: ldc_w 2029085918
    //   1100: iand
    //   1101: bipush #6
    //   1103: ior
    //   1104: ldc_w -536374746
    //   1107: iand
    //   1108: dup2
    //   1109: if_icmpge -> 1792
    //   1112: pop
    //   1113: dup2
    //   1114: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1119: sipush #202
    //   1122: iadd
    //   1123: bipush #80
    //   1125: isub
    //   1126: dup
    //   1127: ldc_w 65535
    //   1130: iand
    //   1131: iconst_0
    //   1132: ishr
    //   1133: swap
    //   1134: bipush #16
    //   1136: ishl
    //   1137: ior
    //   1138: dup
    //   1139: ldc_w 64512
    //   1142: iand
    //   1143: bipush #10
    //   1145: ishr
    //   1146: swap
    //   1147: bipush #6
    //   1149: ishl
    //   1150: ior
    //   1151: bipush #39
    //   1153: isub
    //   1154: i2c
    //   1155: dup
    //   1156: dup2_x2
    //   1157: pop2
    //   1158: dup2_x2
    //   1159: dup2_x1
    //   1160: pop2
    //   1161: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1166: pop
    //   1167: ldc_w -373284930
    //   1170: dup
    //   1171: imul
    //   1172: ldc_w 2096075013
    //   1175: ixor
    //   1176: iadd
    //   1177: swap
    //   1178: goto -> 1093
    //   1181: pop2
    //   1182: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1187: ldc_w -1899484296
    //   1190: ldc_w 2064241820
    //   1193: ldc_w -1381730279
    //   1196: iushr
    //   1197: imul
    //   1198: ldc_w 95574936
    //   1201: ixor
    //   1202: ldc_w 'ΫΗΓϯϫ'
    //   1205: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1210: checkcast java/lang/StringBuilder
    //   1213: goto -> 633
    //   1216: pop2
    //   1217: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1222: iconst_2
    //   1223: ldc_w -341716622
    //   1226: ldc_w -2065511860
    //   1229: imul
    //   1230: ldc_w 1374822872
    //   1233: ixor
    //   1234: ldc_w 'Ｚ뽄罄㽆ｆ'
    //   1237: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1242: checkcast java/lang/StringBuilder
    //   1245: goto -> 741
    //   1248: pop2
    //   1249: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1254: ldc_w 1412170661
    //   1257: dup
    //   1258: iand
    //   1259: ldc_w 1412170661
    //   1262: ixor
    //   1263: ldc_w '枈瞈垈授⮈枈'
    //   1266: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1271: checkcast java/lang/StringBuilder
    //   1274: goto -> 1093
    //   1277: swap
    //   1278: ldc_w -1484739132
    //   1281: ldc_w 1943429506
    //   1284: dup_x1
    //   1285: imul
    //   1286: iushr
    //   1287: ldc_w 7591525
    //   1290: ixor
    //   1291: dup2
    //   1292: if_icmpge -> 562
    //   1295: pop
    //   1296: dup2
    //   1297: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1302: bipush #122
    //   1304: iadd
    //   1305: dup
    //   1306: ldc_w 65024
    //   1309: iand
    //   1310: bipush #9
    //   1312: ishr
    //   1313: swap
    //   1314: bipush #7
    //   1316: ishl
    //   1317: ior
    //   1318: bipush #28
    //   1320: isub
    //   1321: dup
    //   1322: ldc 49152
    //   1324: iand
    //   1325: bipush #14
    //   1327: ishr
    //   1328: swap
    //   1329: iconst_2
    //   1330: ishl
    //   1331: ior
    //   1332: sipush #234
    //   1335: iadd
    //   1336: i2c
    //   1337: dup
    //   1338: dup2_x2
    //   1339: pop2
    //   1340: dup2_x2
    //   1341: dup2_x1
    //   1342: pop2
    //   1343: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1348: pop
    //   1349: ldc_w 612594798
    //   1352: dup
    //   1353: dup
    //   1354: ishl
    //   1355: imul
    //   1356: ldc_w -137297919
    //   1359: ixor
    //   1360: iadd
    //   1361: swap
    //   1362: goto -> 1277
    //   1365: swap
    //   1366: ldc_w 1868298715
    //   1369: ldc_w -627031818
    //   1372: ixor
    //   1373: iconst_2
    //   1374: ior
    //   1375: ldc_w 33834570
    //   1378: iand
    //   1379: dup2
    //   1380: if_icmpge -> 1021
    //   1383: pop
    //   1384: dup2
    //   1385: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1390: bipush #38
    //   1392: isub
    //   1393: sipush #184
    //   1396: iadd
    //   1397: dup
    //   1398: ldc_w 65472
    //   1401: iand
    //   1402: bipush #6
    //   1404: ishr
    //   1405: swap
    //   1406: bipush #10
    //   1408: ishl
    //   1409: ior
    //   1410: sipush #197
    //   1413: iadd
    //   1414: bipush #18
    //   1416: isub
    //   1417: i2c
    //   1418: dup
    //   1419: dup2_x2
    //   1420: pop2
    //   1421: dup2_x2
    //   1422: dup2_x1
    //   1423: pop2
    //   1424: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1429: pop
    //   1430: ldc_w -780051916
    //   1433: ldc_w 1300601458
    //   1436: iushr
    //   1437: iconst_1
    //   1438: ior
    //   1439: ldc_w 241615263
    //   1442: iand
    //   1443: iadd
    //   1444: swap
    //   1445: goto -> 1365
    //   1448: swap
    //   1449: ldc_w -1015020918
    //   1452: ldc_w 660148884
    //   1455: ishl
    //   1456: iconst_4
    //   1457: ior
    //   1458: ldc_w 1146458781
    //   1461: iand
    //   1462: dup2
    //   1463: if_icmpge -> 119
    //   1466: pop
    //   1467: dup2
    //   1468: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1473: dup
    //   1474: iconst_0
    //   1475: iand
    //   1476: bipush #16
    //   1478: ishr
    //   1479: swap
    //   1480: iconst_0
    //   1481: ishl
    //   1482: ior
    //   1483: sipush #217
    //   1486: ixor
    //   1487: bipush #15
    //   1489: iadd
    //   1490: dup
    //   1491: ldc 49152
    //   1493: iand
    //   1494: bipush #14
    //   1496: ishr
    //   1497: swap
    //   1498: iconst_2
    //   1499: ishl
    //   1500: ior
    //   1501: bipush #80
    //   1503: ixor
    //   1504: i2c
    //   1505: dup
    //   1506: dup2_x2
    //   1507: pop2
    //   1508: dup2_x2
    //   1509: dup2_x1
    //   1510: pop2
    //   1511: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1516: pop
    //   1517: ldc_w 1976154230
    //   1520: ldc_w 627722166
    //   1523: swap
    //   1524: ior
    //   1525: ldc_w 1978400759
    //   1528: ixor
    //   1529: iadd
    //   1530: swap
    //   1531: goto -> 1448
    //   1534: pop2
    //   1535: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1540: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1545: checkcast yb
    //   1548: putstatic yb.im : Lyb;
    //   1551: ldc_w -1271797340
    //   1554: ldc_w -1016217830
    //   1557: ldc_w 1994022626
    //   1560: iushr
    //   1561: isub
    //   1562: iconst_0
    //   1563: ior
    //   1564: ldc_w 805339680
    //   1567: iand
    //   1568: ldc_w 'ŮŵŴŰŷŽ'
    //   1571: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1576: checkcast java/lang/StringBuilder
    //   1579: goto -> 1927
    //   1582: swap
    //   1583: ldc_w 485202249
    //   1586: ldc_w 1939448271
    //   1589: ior
    //   1590: ldc_w 2147203529
    //   1593: ixor
    //   1594: dup2
    //   1595: if_icmpge -> 158
    //   1598: pop
    //   1599: dup2
    //   1600: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1605: bipush #78
    //   1607: isub
    //   1608: dup
    //   1609: ldc 63488
    //   1611: iand
    //   1612: bipush #11
    //   1614: ishr
    //   1615: swap
    //   1616: iconst_5
    //   1617: ishl
    //   1618: ior
    //   1619: sipush #207
    //   1622: isub
    //   1623: bipush #98
    //   1625: iadd
    //   1626: bipush #100
    //   1628: ixor
    //   1629: i2c
    //   1630: dup
    //   1631: dup2_x2
    //   1632: pop2
    //   1633: dup2_x2
    //   1634: dup2_x1
    //   1635: pop2
    //   1636: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1641: pop
    //   1642: ldc_w -969281682
    //   1645: ldc_w -301358529
    //   1648: iand
    //   1649: iconst_1
    //   1650: ior
    //   1651: ldc_w 148262977
    //   1654: iand
    //   1655: iadd
    //   1656: swap
    //   1657: goto -> 1582
    //   1660: pop2
    //   1661: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1666: iconst_5
    //   1667: ldc_w 774646001
    //   1670: dup
    //   1671: ior
    //   1672: ldc_w 774646001
    //   1675: ixor
    //   1676: ldc_w '(ﾃ｛［ﾓﻃ'
    //   1679: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1684: checkcast java/lang/StringBuilder
    //   1687: goto -> 1838
    //   1690: pop2
    //   1691: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1696: ldc_w -1786487654
    //   1699: ldc_w -1449318946
    //   1702: dup_x1
    //   1703: iadd
    //   1704: iand
    //   1705: iconst_0
    //   1706: ior
    //   1707: ldc_w 1074009732
    //   1710: iand
    //   1711: ldc_w '쓿칿쫿쿿칿쓿'
    //   1714: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1719: checkcast java/lang/StringBuilder
    //   1722: goto -> 834
    //   1725: pop2
    //   1726: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1731: ldc_w 1466246405
    //   1734: dup
    //   1735: ldc_w 227289184
    //   1738: ior
    //   1739: ishr
    //   1740: ldc_w 45820200
    //   1743: ixor
    //   1744: ldc_w ''
    //   1747: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1752: checkcast java/lang/StringBuilder
    //   1755: goto -> 1365
    //   1758: pop2
    //   1759: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1764: iconst_3
    //   1765: ldc_w 246902700
    //   1768: ldc_w -2112032301
    //   1771: imul
    //   1772: iconst_0
    //   1773: ior
    //   1774: ldc_w 12978224
    //   1777: iand
    //   1778: ldc_w '횞??힞??'
    //   1781: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1786: checkcast java/lang/StringBuilder
    //   1789: goto -> 1998
    //   1792: pop2
    //   1793: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1798: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1803: checkcast yb
    //   1806: putstatic yb.yn : Lyb;
    //   1809: ldc_w -1262458454
    //   1812: ldc_w 561492079
    //   1815: ldc_w 1784143312
    //   1818: ishr
    //   1819: iadd
    //   1820: ldc_w -1262449887
    //   1823: ixor
    //   1824: ldc_w '큄遄ぅい'
    //   1827: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1832: checkcast java/lang/StringBuilder
    //   1835: goto -> 20
    //   1838: swap
    //   1839: ldc_w 383876239
    //   1842: dup
    //   1843: iushr
    //   1844: bipush #6
    //   1846: ior
    //   1847: ldc_w 412340230
    //   1850: iand
    //   1851: dup2
    //   1852: if_icmpge -> 1062
    //   1855: pop
    //   1856: dup2
    //   1857: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1862: dup
    //   1863: ldc_w 65532
    //   1866: iand
    //   1867: iconst_2
    //   1868: ishr
    //   1869: swap
    //   1870: bipush #14
    //   1872: ishl
    //   1873: ior
    //   1874: bipush #29
    //   1876: isub
    //   1877: dup
    //   1878: ldc 65534
    //   1880: iand
    //   1881: iconst_1
    //   1882: ishr
    //   1883: swap
    //   1884: bipush #15
    //   1886: ishl
    //   1887: ior
    //   1888: sipush #252
    //   1891: iadd
    //   1892: sipush #177
    //   1895: ixor
    //   1896: i2c
    //   1897: dup
    //   1898: dup2_x2
    //   1899: pop2
    //   1900: dup2_x2
    //   1901: dup2_x1
    //   1902: pop2
    //   1903: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1908: pop
    //   1909: ldc_w 1150574683
    //   1912: ldc_w 1459971545
    //   1915: ishr
    //   1916: iconst_1
    //   1917: ior
    //   1918: ldc_w -1696145279
    //   1921: iand
    //   1922: iadd
    //   1923: swap
    //   1924: goto -> 1838
    //   1927: swap
    //   1928: ldc_w 1484449346
    //   1931: ldc_w 1233020193
    //   1934: isub
    //   1935: ldc_w 251429159
    //   1938: ixor
    //   1939: dup2
    //   1940: if_icmpge -> 1660
    //   1943: pop
    //   1944: dup2
    //   1945: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1950: bipush #90
    //   1952: isub
    //   1953: bipush #112
    //   1955: ixor
    //   1956: sipush #211
    //   1959: isub
    //   1960: bipush #81
    //   1962: ixor
    //   1963: bipush #125
    //   1965: isub
    //   1966: i2c
    //   1967: dup
    //   1968: dup2_x2
    //   1969: pop2
    //   1970: dup2_x2
    //   1971: dup2_x1
    //   1972: pop2
    //   1973: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1978: pop
    //   1979: ldc_w -718269741
    //   1982: ldc_w -1684314540
    //   1985: ldc_w 1905486632
    //   1988: ior
    //   1989: ishr
    //   1990: bipush #-4
    //   1992: ixor
    //   1993: iadd
    //   1994: swap
    //   1995: goto -> 1927
    //   1998: swap
    //   1999: ldc_w 813370650
    //   2002: ldc_w -1205066666
    //   2005: isub
    //   2006: ldc_w 2018437327
    //   2009: ixor
    //   2010: dup2
    //   2011: if_icmpge -> 1725
    //   2014: pop
    //   2015: dup2
    //   2016: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2021: bipush #31
    //   2023: isub
    //   2024: dup
    //   2025: ldc_w 65472
    //   2028: iand
    //   2029: bipush #6
    //   2031: ishr
    //   2032: swap
    //   2033: bipush #10
    //   2035: ishl
    //   2036: ior
    //   2037: bipush #14
    //   2039: iadd
    //   2040: bipush #82
    //   2042: iadd
    //   2043: sipush #137
    //   2046: iadd
    //   2047: i2c
    //   2048: dup
    //   2049: dup2_x2
    //   2050: pop2
    //   2051: dup2_x2
    //   2052: dup2_x1
    //   2053: pop2
    //   2054: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2059: pop
    //   2060: ldc_w -1676839325
    //   2063: ldc_w -1300089481
    //   2066: imul
    //   2067: iconst_0
    //   2068: ior
    //   2069: ldc_w -1310379925
    //   2072: iand
    //   2073: iadd
    //   2074: swap
    //   2075: goto -> 1998
    //   2078: swap
    //   2079: ldc_w -426112804
    //   2082: ldc_w -1079357965
    //   2085: iadd
    //   2086: bipush #6
    //   2088: ior
    //   2089: ldc_w 137003046
    //   2092: iand
    //   2093: dup2
    //   2094: if_icmpge -> 503
    //   2097: pop
    //   2098: dup2
    //   2099: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2104: dup
    //   2105: ldc_w 65532
    //   2108: iand
    //   2109: iconst_2
    //   2110: ishr
    //   2111: swap
    //   2112: bipush #14
    //   2114: ishl
    //   2115: ior
    //   2116: sipush #209
    //   2119: iadd
    //   2120: dup
    //   2121: ldc_w 65024
    //   2124: iand
    //   2125: bipush #9
    //   2127: ishr
    //   2128: swap
    //   2129: bipush #7
    //   2131: ishl
    //   2132: ior
    //   2133: dup
    //   2134: ldc_w 65520
    //   2137: iand
    //   2138: iconst_4
    //   2139: ishr
    //   2140: swap
    //   2141: bipush #12
    //   2143: ishl
    //   2144: ior
    //   2145: sipush #176
    //   2148: isub
    //   2149: i2c
    //   2150: dup
    //   2151: dup2_x2
    //   2152: pop2
    //   2153: dup2_x2
    //   2154: dup2_x1
    //   2155: pop2
    //   2156: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2161: pop
    //   2162: ldc_w 307872887
    //   2165: dup
    //   2166: iushr
    //   2167: bipush #37
    //   2169: ixor
    //   2170: iadd
    //   2171: swap
    //   2172: goto -> 2078
    //   2175: pop2
    //   2176: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2181: iconst_1
    //   2182: ldc_w -2573284
    //   2185: ldc_w -1606325886
    //   2188: imul
    //   2189: ldc_w 340984376
    //   2192: ixor
    //   2193: ldc_w 'ﲅ'
    //   2196: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2201: checkcast java/lang/StringBuilder
    //   2204: goto -> 1277
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 57
    //   3: ldc 61440
    //   5: goto -> 1447
    //   8: ishr
    //   9: swap
    //   10: iconst_1
    //   11: goto -> 681
    //   14: iadd
    //   15: goto -> 1329
    //   18: dup
    //   19: getstatic yb.fso : [Ljava/lang/invoke/MethodHandle;
    //   22: swap
    //   23: iload #10
    //   25: goto -> 455
    //   28: ldc_w 1291399516
    //   31: goto -> 1005
    //   34: aload_0
    //   35: aload #7
    //   37: aload #5
    //   39: aload #6
    //   41: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   44: goto -> 18
    //   47: ior
    //   48: goto -> 636
    //   51: ldc_w -132117
    //   54: goto -> 1215
    //   57: goto -> 936
    //   60: sipush #146
    //   63: goto -> 80
    //   66: iconst_0
    //   67: goto -> 437
    //   70: if_icmpge -> 528
    //   73: goto -> 313
    //   76: isub
    //   77: goto -> 1332
    //   80: ixor
    //   81: goto -> 245
    //   84: aload_0
    //   85: aload #7
    //   87: aload #5
    //   89: aload #6
    //   91: ldc yb
    //   93: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   96: goto -> 18
    //   99: ishr
    //   100: swap
    //   101: iconst_5
    //   102: goto -> 1356
    //   105: dup_x1
    //   106: ishr
    //   107: goto -> 188
    //   110: ixor
    //   111: goto -> 989
    //   114: ishr
    //   115: swap
    //   116: iconst_4
    //   117: goto -> 143
    //   120: dup2
    //   121: invokevirtual charAt : (I)C
    //   124: goto -> 479
    //   127: ldc_w 1609212135
    //   130: goto -> 695
    //   133: ldc_w 2096525238
    //   136: goto -> 715
    //   139: isub
    //   140: goto -> 249
    //   143: ishl
    //   144: goto -> 1036
    //   147: pop2
    //   148: invokevirtual toString : ()Ljava/lang/String;
    //   151: iconst_0
    //   152: ldc yb
    //   154: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   157: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   160: astore #7
    //   162: iload #4
    //   164: goto -> 602
    //   167: ldc_w 522142731
    //   170: goto -> 790
    //   173: ldc 61440
    //   175: goto -> 1032
    //   178: ldc_w 1129769598
    //   181: goto -> 1083
    //   184: iadd
    //   185: goto -> 563
    //   188: ior
    //   189: goto -> 51
    //   192: aaload
    //   193: goto -> 209
    //   196: iadd
    //   197: goto -> 1423
    //   200: bipush #13
    //   202: goto -> 719
    //   205: isub
    //   206: goto -> 662
    //   209: dup
    //   210: ifnonnull -> 18
    //   213: goto -> 1360
    //   216: ldc_w 2007200343
    //   219: goto -> 389
    //   222: isub
    //   223: goto -> 1017
    //   226: ldc_w 1526565736
    //   229: goto -> 1439
    //   232: pop
    //   233: goto -> 844
    //   236: bipush #14
    //   238: goto -> 1407
    //   241: ior
    //   242: goto -> 292
    //   245: dup
    //   246: goto -> 3
    //   249: bipush #12
    //   251: goto -> 1063
    //   254: ishr
    //   255: swap
    //   256: iconst_3
    //   257: goto -> 812
    //   260: bipush #12
    //   262: goto -> 575
    //   265: isub
    //   266: goto -> 60
    //   269: ldc 61440
    //   271: goto -> 780
    //   274: dup
    //   275: dup2_x2
    //   276: pop2
    //   277: dup2_x2
    //   278: dup2_x1
    //   279: pop2
    //   280: invokevirtual setCharAt : (IC)V
    //   283: goto -> 608
    //   286: ldc_w 553421120
    //   289: goto -> 891
    //   292: bipush #86
    //   294: goto -> 648
    //   297: iand
    //   298: goto -> 740
    //   301: ldc_w 1096118383
    //   304: goto -> 1087
    //   307: ldc_w 985561897
    //   310: goto -> 1009
    //   313: pop
    //   314: goto -> 1376
    //   317: ldc_w 1096118383
    //   320: goto -> 594
    //   323: dup
    //   324: dup2_x2
    //   325: pop2
    //   326: dup2_x2
    //   327: dup2_x1
    //   328: pop2
    //   329: invokevirtual setCharAt : (IC)V
    //   332: goto -> 232
    //   335: ldc_w 289618939
    //   338: goto -> 371
    //   341: bipush #10
    //   343: goto -> 870
    //   346: swap
    //   347: dup
    //   348: invokevirtual length : ()I
    //   351: swap
    //   352: dup_x2
    //   353: pop
    //   354: goto -> 1245
    //   357: ixor
    //   358: goto -> 226
    //   361: iadd
    //   362: goto -> 642
    //   365: if_icmpge -> 909
    //   368: goto -> 1181
    //   371: imul
    //   372: goto -> 66
    //   375: ishr
    //   376: goto -> 1129
    //   379: ldc_w 1053916863
    //   382: goto -> 1338
    //   385: iadd
    //   386: goto -> 834
    //   389: ixor
    //   390: goto -> 1249
    //   393: ldc_w 1819189539
    //   396: goto -> 76
    //   399: iand
    //   400: goto -> 518
    //   403: iadd
    //   404: goto -> 216
    //   407: bipush #12
    //   409: goto -> 1185
    //   412: ldc_w 994368447
    //   415: goto -> 447
    //   418: ldc_w -1842059223
    //   421: goto -> 571
    //   424: iadd
    //   425: goto -> 699
    //   428: goto -> 346
    //   431: sipush #130
    //   434: goto -> 222
    //   437: ior
    //   438: goto -> 903
    //   441: sipush #134
    //   444: goto -> 196
    //   447: isub
    //   448: goto -> 1311
    //   451: dup
    //   452: goto -> 1191
    //   455: ldc_w 1129769598
    //   458: goto -> 1171
    //   461: ishl
    //   462: goto -> 840
    //   465: dup
    //   466: goto -> 950
    //   469: ior
    //   470: goto -> 465
    //   473: ldc_w 1376402953
    //   476: goto -> 385
    //   479: bipush #79
    //   481: iadd
    //   482: goto -> 1344
    //   485: astore_0
    //   486: new java/lang/invoke/MutableCallSite
    //   489: dup
    //   490: aload_0
    //   491: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   494: areturn
    //   495: ldc_w 1376402953
    //   498: goto -> 979
    //   501: ior
    //   502: goto -> 828
    //   505: i2c
    //   506: goto -> 323
    //   509: iadd
    //   510: goto -> 633
    //   513: bipush #113
    //   515: goto -> 736
    //   518: bipush #13
    //   520: goto -> 254
    //   523: bipush #15
    //   525: goto -> 8
    //   528: pop2
    //   529: invokevirtual toString : ()Ljava/lang/String;
    //   532: ldc yb
    //   534: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   537: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   540: astore #6
    //   542: aload_3
    //   543: iconst_3
    //   544: aaload
    //   545: checkcast java/lang/String
    //   548: new java/lang/StringBuilder
    //   551: dup
    //   552: dup2_x1
    //   553: pop2
    //   554: invokespecial <init> : (Ljava/lang/String;)V
    //   557: ldc_w -1544185941
    //   560: goto -> 770
    //   563: i2c
    //   564: goto -> 858
    //   567: isub
    //   568: goto -> 1352
    //   571: ixor
    //   572: goto -> 1321
    //   575: ishr
    //   576: swap
    //   577: iconst_4
    //   578: goto -> 975
    //   581: bipush #12
    //   583: goto -> 689
    //   586: ishl
    //   587: goto -> 1200
    //   590: iand
    //   591: goto -> 622
    //   594: isub
    //   595: goto -> 473
    //   598: ixor
    //   599: goto -> 509
    //   602: ldc_w 1188069499
    //   605: goto -> 1055
    //   608: pop
    //   609: goto -> 379
    //   612: ldc_w 763690997
    //   615: goto -> 1372
    //   618: ishl
    //   619: goto -> 1397
    //   622: swap
    //   623: dup
    //   624: invokevirtual length : ()I
    //   627: swap
    //   628: dup_x2
    //   629: pop
    //   630: goto -> 995
    //   633: goto -> 740
    //   636: sipush #156
    //   639: goto -> 1325
    //   642: ldc_w 763690997
    //   645: goto -> 1167
    //   648: isub
    //   649: goto -> 451
    //   652: pop
    //   653: goto -> 1219
    //   656: ldc_w 269945811
    //   659: goto -> 357
    //   662: sipush #236
    //   665: goto -> 139
    //   668: aload_0
    //   669: aload #7
    //   671: aload #5
    //   673: aload #6
    //   675: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   678: goto -> 18
    //   681: ishl
    //   682: goto -> 469
    //   685: ior
    //   686: goto -> 784
    //   689: ishr
    //   690: swap
    //   691: iconst_4
    //   692: goto -> 732
    //   695: iadd
    //   696: goto -> 1175
    //   699: bipush #36
    //   701: goto -> 1364
    //   704: bipush #62
    //   706: goto -> 1419
    //   709: ldc_w 32768
    //   712: goto -> 1163
    //   715: ixor
    //   716: goto -> 418
    //   719: ixor
    //   720: goto -> 441
    //   723: bipush #12
    //   725: goto -> 114
    //   728: isub
    //   729: goto -> 127
    //   732: ishl
    //   733: goto -> 1134
    //   736: ixor
    //   737: goto -> 1317
    //   740: swap
    //   741: dup
    //   742: invokevirtual length : ()I
    //   745: swap
    //   746: dup_x2
    //   747: pop
    //   748: goto -> 1443
    //   751: if_icmpge -> 147
    //   754: goto -> 652
    //   757: sipush #134
    //   760: ixor
    //   761: goto -> 200
    //   764: ishr
    //   765: swap
    //   766: iconst_1
    //   767: goto -> 461
    //   770: ldc_w -1590862871
    //   773: goto -> 105
    //   776: iand
    //   777: goto -> 14
    //   780: iand
    //   781: goto -> 260
    //   784: ldc_w 268959744
    //   787: goto -> 297
    //   790: isub
    //   791: goto -> 983
    //   794: iadd
    //   795: goto -> 192
    //   798: dup
    //   799: goto -> 709
    //   802: swap
    //   803: aastore
    //   804: goto -> 1146
    //   807: bipush #67
    //   809: goto -> 265
    //   812: ishl
    //   813: goto -> 241
    //   816: iand
    //   817: goto -> 341
    //   820: pop
    //   821: goto -> 1123
    //   824: isub
    //   825: goto -> 1300
    //   828: ldc_w 50856129
    //   831: goto -> 776
    //   834: ldc_w 1819189539
    //   837: goto -> 1059
    //   840: ior
    //   841: goto -> 1239
    //   844: ldc_w -289273954
    //   847: goto -> 133
    //   850: iadd
    //   851: goto -> 612
    //   854: dup
    //   855: goto -> 1226
    //   858: dup
    //   859: dup2_x2
    //   860: pop2
    //   861: dup2_x2
    //   862: dup2_x1
    //   863: pop2
    //   864: invokevirtual setCharAt : (IC)V
    //   867: goto -> 820
    //   870: ishr
    //   871: swap
    //   872: bipush #6
    //   874: goto -> 1383
    //   877: iand
    //   878: goto -> 523
    //   881: ldc_w 176668250
    //   884: goto -> 1393
    //   887: iand
    //   888: goto -> 407
    //   891: iadd
    //   892: goto -> 802
    //   895: ixor
    //   896: goto -> 807
    //   899: iand
    //   900: goto -> 960
    //   903: ldc_w 607143443
    //   906: goto -> 590
    //   909: pop2
    //   910: invokevirtual toString : ()Ljava/lang/String;
    //   913: astore #5
    //   915: aload_3
    //   916: iconst_2
    //   917: aaload
    //   918: checkcast java/lang/String
    //   921: new java/lang/StringBuilder
    //   924: dup
    //   925: dup2_x1
    //   926: pop2
    //   927: invokespecial <init> : (Ljava/lang/String;)V
    //   930: ldc_w 342487404
    //   933: goto -> 335
    //   936: aload_3
    //   937: iconst_4
    //   938: aaload
    //   939: checkcast java/lang/Integer
    //   942: invokevirtual intValue : ()I
    //   945: istore #10
    //   947: goto -> 1138
    //   950: ldc_w 64512
    //   953: goto -> 816
    //   956: iand
    //   957: goto -> 236
    //   960: bipush #11
    //   962: goto -> 99
    //   965: bipush #33
    //   967: isub
    //   968: goto -> 1235
    //   971: isub
    //   972: goto -> 286
    //   975: ishl
    //   976: goto -> 1368
    //   979: iadd
    //   980: goto -> 393
    //   983: ldc_w 553421120
    //   986: goto -> 794
    //   989: ldc_w 176668250
    //   992: goto -> 1348
    //   995: dup2
    //   996: goto -> 70
    //   999: ldc_w 589989317
    //   1002: goto -> 586
    //   1005: iadd
    //   1006: goto -> 656
    //   1009: ixor
    //   1010: goto -> 881
    //   1013: dup
    //   1014: goto -> 173
    //   1017: sipush #181
    //   1020: goto -> 205
    //   1023: ixor
    //   1024: goto -> 28
    //   1027: bipush #15
    //   1029: goto -> 764
    //   1032: iand
    //   1033: goto -> 723
    //   1036: ior
    //   1037: goto -> 513
    //   1040: dup
    //   1041: goto -> 269
    //   1044: aload_0
    //   1045: aload #7
    //   1047: aload #6
    //   1049: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1052: goto -> 18
    //   1055: isub
    //   1056: goto -> 1204
    //   1059: isub
    //   1060: goto -> 1413
    //   1063: isub
    //   1064: goto -> 1040
    //   1067: ldc 57344
    //   1069: goto -> 399
    //   1072: new java/lang/UnsupportedOperationException
    //   1075: dup
    //   1076: ldc_w 'Unsupported handle type!'
    //   1079: invokespecial <init> : (Ljava/lang/String;)V
    //   1082: athrow
    //   1083: iadd
    //   1084: goto -> 317
    //   1087: isub
    //   1088: goto -> 495
    //   1091: aload_3
    //   1092: iconst_0
    //   1093: aaload
    //   1094: checkcast java/lang/Integer
    //   1097: invokevirtual intValue : ()I
    //   1100: istore #4
    //   1102: aload_3
    //   1103: iconst_1
    //   1104: aaload
    //   1105: checkcast java/lang/String
    //   1108: new java/lang/StringBuilder
    //   1111: dup
    //   1112: dup2_x1
    //   1113: pop2
    //   1114: invokespecial <init> : (Ljava/lang/String;)V
    //   1117: ldc_w -209778611
    //   1120: goto -> 1401
    //   1123: ldc_w 994556120
    //   1126: goto -> 999
    //   1129: bipush #124
    //   1131: goto -> 598
    //   1134: ior
    //   1135: goto -> 704
    //   1138: getstatic yb.fso : [Ljava/lang/invoke/MethodHandle;
    //   1141: iload #10
    //   1143: goto -> 178
    //   1146: aload_2
    //   1147: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1150: goto -> 485
    //   1153: ior
    //   1154: goto -> 431
    //   1157: ldc_w 32768
    //   1160: goto -> 877
    //   1163: iand
    //   1164: goto -> 1027
    //   1167: ixor
    //   1168: goto -> 307
    //   1171: iadd
    //   1172: goto -> 301
    //   1175: ldc_w 1130560021
    //   1178: goto -> 403
    //   1181: pop
    //   1182: goto -> 120
    //   1185: ishr
    //   1186: swap
    //   1187: iconst_4
    //   1188: goto -> 1435
    //   1191: ldc 63488
    //   1193: goto -> 899
    //   1196: i2c
    //   1197: goto -> 274
    //   1200: iconst_1
    //   1201: goto -> 501
    //   1204: ldc_w 608123770
    //   1207: goto -> 1023
    //   1210: ldc 49152
    //   1212: goto -> 956
    //   1215: ixor
    //   1216: goto -> 346
    //   1219: dup2
    //   1220: invokevirtual charAt : (I)C
    //   1223: goto -> 965
    //   1226: ldc 61440
    //   1228: goto -> 887
    //   1231: ior
    //   1232: goto -> 1305
    //   1235: dup
    //   1236: goto -> 1210
    //   1239: sipush #236
    //   1242: goto -> 184
    //   1245: dup2
    //   1246: goto -> 751
    //   1249: lookupswitch default -> 1072, 375937316 -> 1044, 1208490343 -> 34, 1352066456 -> 668, 1557892301 -> 84, 1803963229 -> 668
    //   1300: bipush #83
    //   1302: goto -> 424
    //   1305: sipush #138
    //   1308: goto -> 824
    //   1311: ldc_w 1832097396
    //   1314: goto -> 728
    //   1317: dup
    //   1318: goto -> 1067
    //   1321: iadd
    //   1322: goto -> 428
    //   1325: ixor
    //   1326: goto -> 854
    //   1329: goto -> 622
    //   1332: ldc_w 367214954
    //   1335: goto -> 850
    //   1338: ldc_w 990961495
    //   1341: goto -> 375
    //   1344: dup
    //   1345: goto -> 1157
    //   1348: iadd
    //   1349: goto -> 1387
    //   1352: iconst_0
    //   1353: goto -> 685
    //   1356: ishl
    //   1357: goto -> 1231
    //   1360: pop
    //   1361: goto -> 1091
    //   1364: iadd
    //   1365: goto -> 505
    //   1368: ior
    //   1369: goto -> 1196
    //   1372: ixor
    //   1373: goto -> 1429
    //   1376: dup2
    //   1377: invokevirtual charAt : (I)C
    //   1380: goto -> 757
    //   1383: ishl
    //   1384: goto -> 47
    //   1387: ldc_w 522142731
    //   1390: goto -> 971
    //   1393: iadd
    //   1394: goto -> 167
    //   1397: ior
    //   1398: goto -> 1013
    //   1401: ldc_w -1880340058
    //   1404: goto -> 567
    //   1407: ishr
    //   1408: swap
    //   1409: iconst_2
    //   1410: goto -> 618
    //   1413: ldc_w 367214954
    //   1416: goto -> 361
    //   1419: iadd
    //   1420: goto -> 798
    //   1423: sipush #194
    //   1426: goto -> 895
    //   1429: ldc_w 985561897
    //   1432: goto -> 110
    //   1435: ishl
    //   1436: goto -> 1153
    //   1439: iadd
    //   1440: goto -> 412
    //   1443: dup2
    //   1444: goto -> 365
    //   1447: iand
    //   1448: goto -> 581
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1010
    //   3: bipush #51
    //   5: goto -> 232
    //   8: iadd
    //   9: goto -> 1267
    //   12: pop
    //   13: goto -> 1326
    //   16: dup
    //   17: goto -> 910
    //   20: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   23: goto -> 361
    //   26: iadd
    //   27: goto -> 389
    //   30: iadd
    //   31: goto -> 937
    //   34: ixor
    //   35: goto -> 1207
    //   38: ldc_w -1478727031
    //   41: imul
    //   42: goto -> 1289
    //   45: ldc_w 65520
    //   48: goto -> 1318
    //   51: iadd
    //   52: goto -> 855
    //   55: ldc_w 5306798
    //   58: goto -> 486
    //   61: dup
    //   62: goto -> 351
    //   65: ldc_w 1393571705
    //   68: goto -> 297
    //   71: iand
    //   72: goto -> 1025
    //   75: ldc_w 725905577
    //   78: goto -> 544
    //   81: isub
    //   82: goto -> 241
    //   85: goto -> 305
    //   88: goto -> 808
    //   91: nop
    //   92: nop
    //   93: nop
    //   94: nop
    //   95: nop
    //   96: athrow
    //   97: iconst_1
    //   98: goto -> 601
    //   101: ixor
    //   102: goto -> 672
    //   105: ishl
    //   106: ior
    //   107: goto -> 954
    //   110: ldc_w 1340059789
    //   113: goto -> 823
    //   116: sipush #133
    //   119: goto -> 30
    //   122: ishr
    //   123: swap
    //   124: bipush #6
    //   126: goto -> 1169
    //   129: lookupswitch default -> 639, 129140877 -> 20, 1457374877 -> 960, 1875472338 -> 291, 2034364385 -> 392
    //   172: ishl
    //   173: ior
    //   174: goto -> 312
    //   177: ldc_w -2062497341
    //   180: goto -> 841
    //   183: ixor
    //   184: goto -> 609
    //   187: ldc_w 651290092
    //   190: goto -> 771
    //   193: isub
    //   194: goto -> 948
    //   197: isub
    //   198: goto -> 1063
    //   201: astore_0
    //   202: new java/lang/invoke/MutableCallSite
    //   205: dup
    //   206: aload_0
    //   207: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   210: areturn
    //   211: ishr
    //   212: swap
    //   213: bipush #11
    //   215: goto -> 172
    //   218: isub
    //   219: goto -> 426
    //   222: iadd
    //   223: goto -> 560
    //   226: sipush #204
    //   229: goto -> 218
    //   232: isub
    //   233: goto -> 398
    //   236: bipush #122
    //   238: goto -> 1376
    //   241: ldc_w 1577098557
    //   244: goto -> 34
    //   247: ior
    //   248: goto -> 116
    //   251: iadd
    //   252: goto -> 88
    //   255: ishl
    //   256: goto -> 707
    //   259: ishr
    //   260: swap
    //   261: bipush #9
    //   263: goto -> 1284
    //   266: dup2
    //   267: goto -> 617
    //   270: pop
    //   271: goto -> 274
    //   274: dup2
    //   275: invokevirtual charAt : (I)C
    //   278: goto -> 711
    //   281: ldc 61440
    //   283: iand
    //   284: goto -> 1312
    //   287: ixor
    //   288: goto -> 1293
    //   291: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   294: goto -> 361
    //   297: isub
    //   298: goto -> 891
    //   301: ixor
    //   302: goto -> 65
    //   305: aload_2
    //   306: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   309: goto -> 201
    //   312: sipush #232
    //   315: iadd
    //   316: goto -> 1109
    //   319: ldc_w 350173178
    //   322: goto -> 1157
    //   325: iconst_1
    //   326: goto -> 1030
    //   329: iadd
    //   330: goto -> 972
    //   333: bipush #14
    //   335: goto -> 570
    //   338: ldc_w 1318686144
    //   341: goto -> 445
    //   344: ldc_w 1511395361
    //   347: iand
    //   348: goto -> 1069
    //   351: ldc_w 64512
    //   354: goto -> 1188
    //   357: ishr
    //   358: goto -> 1004
    //   361: iload #11
    //   363: ifeq -> 1257
    //   366: goto -> 85
    //   369: dup
    //   370: goto -> 465
    //   373: ldc_w -263648485
    //   376: goto -> 845
    //   379: ldc_w 717809669
    //   382: goto -> 287
    //   385: ixor
    //   386: goto -> 16
    //   389: goto -> 533
    //   392: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   395: goto -> 361
    //   398: bipush #97
    //   400: goto -> 51
    //   403: ior
    //   404: goto -> 566
    //   407: ixor
    //   408: goto -> 55
    //   411: ior
    //   412: goto -> 226
    //   415: iconst_1
    //   416: ior
    //   417: goto -> 344
    //   420: ldc_w 468767102
    //   423: goto -> 752
    //   426: dup
    //   427: goto -> 45
    //   430: bipush #69
    //   432: goto -> 385
    //   435: ldc_w 1340265642
    //   438: goto -> 990
    //   441: iconst_1
    //   442: goto -> 1059
    //   445: ixor
    //   446: goto -> 808
    //   449: pop
    //   450: goto -> 480
    //   453: dup
    //   454: dup2_x2
    //   455: pop2
    //   456: dup2_x2
    //   457: dup2_x1
    //   458: pop2
    //   459: invokevirtual setCharAt : (IC)V
    //   462: goto -> 1333
    //   465: ldc 61440
    //   467: goto -> 71
    //   470: bipush #34
    //   472: goto -> 1350
    //   475: isub
    //   476: ishl
    //   477: goto -> 415
    //   480: ldc_w -525523494
    //   483: goto -> 513
    //   486: isub
    //   487: goto -> 319
    //   490: sipush #179
    //   493: ixor
    //   494: goto -> 915
    //   497: swap
    //   498: aastore
    //   499: goto -> 305
    //   502: dup
    //   503: ldc_w 65504
    //   506: goto -> 1173
    //   509: dup
    //   510: goto -> 1037
    //   513: ldc_w 115551323
    //   516: ldc_w -2096721192
    //   519: goto -> 475
    //   522: pop
    //   523: goto -> 650
    //   526: dup
    //   527: ifnonnull -> 361
    //   530: goto -> 933
    //   533: swap
    //   534: dup
    //   535: invokevirtual length : ()I
    //   538: swap
    //   539: dup_x2
    //   540: pop
    //   541: goto -> 266
    //   544: iand
    //   545: goto -> 251
    //   548: dup
    //   549: dup2_x2
    //   550: pop2
    //   551: dup2_x2
    //   552: dup2_x1
    //   553: pop2
    //   554: invokevirtual setCharAt : (IC)V
    //   557: goto -> 902
    //   560: ldc_w 987918733
    //   563: goto -> 657
    //   566: i2c
    //   567: goto -> 453
    //   570: isub
    //   571: goto -> 470
    //   574: ishr
    //   575: swap
    //   576: bipush #12
    //   578: goto -> 1161
    //   581: dup
    //   582: swap
    //   583: iand
    //   584: goto -> 1361
    //   587: dup2
    //   588: goto -> 697
    //   591: ldc_w 70638771
    //   594: goto -> 183
    //   597: isub
    //   598: goto -> 509
    //   601: ior
    //   602: goto -> 75
    //   605: iadd
    //   606: goto -> 873
    //   609: aaload
    //   610: goto -> 526
    //   613: ixor
    //   614: goto -> 942
    //   617: if_icmpge -> 717
    //   620: goto -> 12
    //   623: iand
    //   624: goto -> 692
    //   627: ldc_w 826702655
    //   630: goto -> 101
    //   633: ldc_w 1960798057
    //   636: goto -> 8
    //   639: new java/lang/UnsupportedOperationException
    //   642: dup
    //   643: ldc_w 'Unsupported handle type!'
    //   646: invokespecial <init> : (Ljava/lang/String;)V
    //   649: athrow
    //   650: dup2
    //   651: invokevirtual charAt : (I)C
    //   654: goto -> 1149
    //   657: isub
    //   658: goto -> 1306
    //   661: dup2_x2
    //   662: pop2
    //   663: dup2_x2
    //   664: dup2_x1
    //   665: pop2
    //   666: invokevirtual setCharAt : (IC)V
    //   669: goto -> 449
    //   672: ldc_w 1154670260
    //   675: goto -> 1184
    //   678: getstatic yb.fso : [Ljava/lang/invoke/MethodHandle;
    //   681: iload #10
    //   683: goto -> 1178
    //   686: ldc_w 765332362
    //   689: goto -> 833
    //   692: bipush #12
    //   694: goto -> 1049
    //   697: if_icmpge -> 781
    //   700: goto -> 270
    //   703: dup
    //   704: goto -> 661
    //   707: ior
    //   708: goto -> 1000
    //   711: bipush #119
    //   713: iadd
    //   714: goto -> 369
    //   717: pop2
    //   718: invokevirtual toString : ()Ljava/lang/String;
    //   721: ldc yb
    //   723: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   726: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   729: invokevirtual returnType : ()Ljava/lang/Class;
    //   732: astore #7
    //   734: aload_0
    //   735: aload #6
    //   737: aload #5
    //   739: aload #7
    //   741: iload #4
    //   743: goto -> 420
    //   746: ishr
    //   747: swap
    //   748: iconst_1
    //   749: goto -> 981
    //   752: isub
    //   753: goto -> 379
    //   756: ldc_w 1026791938
    //   759: goto -> 994
    //   762: goto -> 1217
    //   765: iand
    //   766: bipush #7
    //   768: goto -> 259
    //   771: ixor
    //   772: goto -> 849
    //   775: ldc_w -527265498
    //   778: goto -> 38
    //   781: pop2
    //   782: invokevirtual toString : ()Ljava/lang/String;
    //   785: astore #5
    //   787: aload_3
    //   788: iconst_2
    //   789: aaload
    //   790: checkcast java/lang/String
    //   793: new java/lang/StringBuilder
    //   796: dup
    //   797: dup2_x1
    //   798: pop2
    //   799: invokespecial <init> : (Ljava/lang/String;)V
    //   802: ldc_w 392957042
    //   805: goto -> 581
    //   808: swap
    //   809: dup
    //   810: invokevirtual length : ()I
    //   813: swap
    //   814: dup_x2
    //   815: pop
    //   816: goto -> 587
    //   819: ior
    //   820: goto -> 236
    //   823: isub
    //   824: goto -> 627
    //   827: ishr
    //   828: swap
    //   829: iconst_4
    //   830: goto -> 1299
    //   833: iadd
    //   834: goto -> 1115
    //   837: isub
    //   838: goto -> 110
    //   841: iand
    //   842: goto -> 26
    //   845: iand
    //   846: goto -> 97
    //   849: ldc_w 1393571705
    //   852: goto -> 837
    //   855: sipush #175
    //   858: goto -> 1165
    //   861: if_icmpge -> 1073
    //   864: goto -> 522
    //   867: ldc_w 826702655
    //   870: goto -> 613
    //   873: ldc_w 651290092
    //   876: goto -> 301
    //   879: sipush #143
    //   882: goto -> 329
    //   885: ldc_w -720395386
    //   888: goto -> 373
    //   891: ldc_w 1340059789
    //   894: goto -> 986
    //   897: bipush #10
    //   899: goto -> 122
    //   902: pop
    //   903: goto -> 885
    //   906: ixor
    //   907: goto -> 591
    //   910: ldc 61440
    //   912: goto -> 623
    //   915: sipush #170
    //   918: ixor
    //   919: goto -> 1273
    //   922: ishr
    //   923: swap
    //   924: bipush #13
    //   926: goto -> 105
    //   929: iadd
    //   930: goto -> 966
    //   933: pop
    //   934: goto -> 762
    //   937: bipush #38
    //   939: goto -> 977
    //   942: ldc_w 1154670260
    //   945: goto -> 193
    //   948: ldc_w 1960798057
    //   951: goto -> 222
    //   954: dup
    //   955: ldc 65408
    //   957: goto -> 765
    //   960: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   963: goto -> 361
    //   966: ldc_w 450645027
    //   969: goto -> 197
    //   972: bipush #81
    //   974: goto -> 597
    //   977: ixor
    //   978: goto -> 1019
    //   981: ishl
    //   982: ior
    //   983: goto -> 502
    //   986: isub
    //   987: goto -> 867
    //   990: iadd
    //   991: goto -> 187
    //   994: dup
    //   995: swap
    //   996: iadd
    //   997: goto -> 441
    //   1000: i2c
    //   1001: goto -> 548
    //   1004: sipush #-7242
    //   1007: goto -> 1213
    //   1010: goto -> 1121
    //   1013: iand
    //   1014: bipush #15
    //   1016: goto -> 746
    //   1019: sipush #135
    //   1022: goto -> 1280
    //   1025: bipush #12
    //   1027: goto -> 827
    //   1030: ishr
    //   1031: swap
    //   1032: bipush #15
    //   1034: goto -> 1253
    //   1037: ldc 65534
    //   1039: goto -> 1192
    //   1042: swap
    //   1043: iconst_4
    //   1044: ishl
    //   1045: ior
    //   1046: goto -> 1354
    //   1049: ishr
    //   1050: swap
    //   1051: iconst_4
    //   1052: goto -> 255
    //   1055: dup2
    //   1056: goto -> 861
    //   1059: ior
    //   1060: goto -> 177
    //   1063: ldc_w 1893577412
    //   1066: goto -> 407
    //   1069: iadd
    //   1070: goto -> 1303
    //   1073: pop2
    //   1074: invokevirtual toString : ()Ljava/lang/String;
    //   1077: iconst_0
    //   1078: ldc yb
    //   1080: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1083: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1086: astore #6
    //   1088: aload_3
    //   1089: iconst_3
    //   1090: aaload
    //   1091: checkcast java/lang/String
    //   1094: new java/lang/StringBuilder
    //   1097: dup
    //   1098: dup2_x1
    //   1099: pop2
    //   1100: invokespecial <init> : (Ljava/lang/String;)V
    //   1103: ldc_w -949100105
    //   1106: goto -> 1138
    //   1109: dup
    //   1110: ldc 65528
    //   1112: goto -> 1144
    //   1115: ldc_w 1535488685
    //   1118: goto -> 1372
    //   1121: iconst_0
    //   1122: istore #11
    //   1124: aload_3
    //   1125: iconst_4
    //   1126: aaload
    //   1127: checkcast java/lang/Integer
    //   1130: invokevirtual intValue : ()I
    //   1133: istore #10
    //   1135: goto -> 678
    //   1138: ldc_w -1693276047
    //   1141: goto -> 357
    //   1144: iand
    //   1145: iconst_3
    //   1146: goto -> 922
    //   1149: dup
    //   1150: goto -> 281
    //   1153: iconst_4
    //   1154: goto -> 574
    //   1157: iadd
    //   1158: goto -> 129
    //   1161: ishl
    //   1162: goto -> 819
    //   1165: ixor
    //   1166: goto -> 430
    //   1169: ishl
    //   1170: goto -> 247
    //   1173: iand
    //   1174: iconst_5
    //   1175: goto -> 211
    //   1178: ldc_w 1340265642
    //   1181: goto -> 605
    //   1184: isub
    //   1185: goto -> 633
    //   1188: iand
    //   1189: goto -> 897
    //   1192: iand
    //   1193: goto -> 325
    //   1196: swap
    //   1197: dup
    //   1198: invokevirtual length : ()I
    //   1201: swap
    //   1202: dup_x2
    //   1203: pop
    //   1204: goto -> 1055
    //   1207: ldc_w 70638771
    //   1210: goto -> 1368
    //   1213: ixor
    //   1214: goto -> 533
    //   1217: aload_3
    //   1218: iconst_0
    //   1219: aaload
    //   1220: checkcast java/lang/Integer
    //   1223: invokevirtual intValue : ()I
    //   1226: istore #4
    //   1228: aload_3
    //   1229: iconst_1
    //   1230: aaload
    //   1231: checkcast java/lang/String
    //   1234: new java/lang/StringBuilder
    //   1237: dup
    //   1238: dup2_x1
    //   1239: pop2
    //   1240: invokespecial <init> : (Ljava/lang/String;)V
    //   1243: ldc_w 1413190816
    //   1246: goto -> 775
    //   1249: isub
    //   1250: goto -> 686
    //   1253: ishl
    //   1254: goto -> 403
    //   1257: dup
    //   1258: getstatic yb.fso : [Ljava/lang/invoke/MethodHandle;
    //   1261: swap
    //   1262: iload #10
    //   1264: goto -> 435
    //   1267: ldc_w 987918733
    //   1270: goto -> 81
    //   1273: sipush #215
    //   1276: iadd
    //   1277: goto -> 1343
    //   1280: ixor
    //   1281: goto -> 879
    //   1284: ishl
    //   1285: ior
    //   1286: goto -> 490
    //   1289: imul
    //   1290: goto -> 338
    //   1293: ldc_w 637401600
    //   1296: goto -> 1249
    //   1299: ishl
    //   1300: goto -> 411
    //   1303: goto -> 1196
    //   1306: ldc_w 1577098557
    //   1309: goto -> 906
    //   1312: bipush #12
    //   1314: ishr
    //   1315: goto -> 1042
    //   1318: iand
    //   1319: goto -> 1153
    //   1322: i2c
    //   1323: goto -> 703
    //   1326: dup2
    //   1327: invokevirtual charAt : (I)C
    //   1330: goto -> 1380
    //   1333: pop
    //   1334: goto -> 756
    //   1337: ldc_w 1875655210
    //   1340: goto -> 929
    //   1343: sipush #158
    //   1346: ixor
    //   1347: goto -> 1322
    //   1350: iadd
    //   1351: goto -> 61
    //   1354: dup
    //   1355: ldc_w 32768
    //   1358: goto -> 1013
    //   1361: ldc_w 392957042
    //   1364: ixor
    //   1365: goto -> 1196
    //   1368: ixor
    //   1369: goto -> 497
    //   1372: iadd
    //   1373: goto -> 1337
    //   1376: ixor
    //   1377: goto -> 3
    //   1380: sipush #224
    //   1383: ixor
    //   1384: goto -> 333
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\yb.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */