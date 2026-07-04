import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum dd {
  oio, ma, yx, qrg, jbh, zmw, joe, vtd, pw, cu, dlb, rzw, rah, hif;
  
  public static final MethodHandle[] cdz;
  
  static {
    // Byte code:
    //   0: ldc 47406635
    //   2: ldc -1490325902
    //   4: ixor
    //   5: ldc -1510461426
    //   7: ixor
    //   8: anewarray java/lang/invoke/MethodHandle
    //   11: putstatic dd.cdz : [Ljava/lang/invoke/MethodHandle;
    //   14: goto -> 1237
    //   17: swap
    //   18: ldc -1359254877
    //   20: ldc -917352598
    //   22: imul
    //   23: iconst_3
    //   24: ior
    //   25: ldc 13044103
    //   27: iand
    //   28: dup2
    //   29: if_icmpge -> 1611
    //   32: pop
    //   33: dup2
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   39: dup
    //   40: ldc 65024
    //   42: iand
    //   43: bipush #9
    //   45: ishr
    //   46: swap
    //   47: bipush #7
    //   49: ishl
    //   50: ior
    //   51: sipush #215
    //   54: ixor
    //   55: sipush #160
    //   58: isub
    //   59: sipush #208
    //   62: iadd
    //   63: bipush #119
    //   65: ixor
    //   66: i2c
    //   67: dup
    //   68: dup2_x2
    //   69: pop2
    //   70: dup2_x2
    //   71: dup2_x1
    //   72: pop2
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   78: pop
    //   79: ldc -1940516629
    //   81: dup
    //   82: iand
    //   83: ldc -1940516630
    //   85: ixor
    //   86: iadd
    //   87: swap
    //   88: goto -> 17
    //   91: pop2
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   97: bipush #6
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   104: checkcast dd
    //   107: putstatic dd.joe : Ldd;
    //   110: ldc 1766399785
    //   112: ldc -2113092203
    //   114: ixor
    //   115: ldc -347743556
    //   117: ixor
    //   118: ldc '㱘㥘䍘ㅘᑘ❘ቘၘ'
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   125: checkcast java/lang/StringBuilder
    //   128: goto -> 503
    //   131: pop2
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   137: iconst_3
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   143: checkcast dd
    //   146: putstatic dd.qrg : Ldd;
    //   149: ldc 1922067501
    //   151: ldc -2132143287
    //   153: iadd
    //   154: iconst_0
    //   155: ior
    //   156: ldc 134480001
    //   158: iand
    //   159: ldc '?忲徽㾽?Ά㾴徴뾴뾴'
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   166: checkcast java/lang/StringBuilder
    //   169: goto -> 1761
    //   172: swap
    //   173: ldc 899798609
    //   175: ldc 856326623
    //   177: ishr
    //   178: bipush #8
    //   180: ior
    //   181: ldc 560474281
    //   183: iand
    //   184: dup2
    //   185: if_icmpge -> 991
    //   188: pop
    //   189: dup2
    //   190: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   195: sipush #197
    //   198: ixor
    //   199: bipush #83
    //   201: iadd
    //   202: bipush #11
    //   204: iadd
    //   205: bipush #69
    //   207: ixor
    //   208: bipush #79
    //   210: isub
    //   211: i2c
    //   212: dup
    //   213: dup2_x2
    //   214: pop2
    //   215: dup2_x2
    //   216: dup2_x1
    //   217: pop2
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   223: pop
    //   224: ldc 1856234464
    //   226: dup
    //   227: ior
    //   228: iconst_1
    //   229: ior
    //   230: ldc -2128869359
    //   232: iand
    //   233: iadd
    //   234: swap
    //   235: goto -> 172
    //   238: swap
    //   239: ldc -582578606
    //   241: ldc -513707993
    //   243: ixor
    //   244: iconst_0
    //   245: ior
    //   246: ldc -1073217124
    //   248: iand
    //   249: dup2
    //   250: if_icmpge -> 131
    //   253: pop
    //   254: dup2
    //   255: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   260: dup
    //   261: ldc 32768
    //   263: iand
    //   264: bipush #15
    //   266: ishr
    //   267: swap
    //   268: iconst_1
    //   269: ishl
    //   270: ior
    //   271: dup
    //   272: ldc 57344
    //   274: iand
    //   275: bipush #13
    //   277: ishr
    //   278: swap
    //   279: iconst_3
    //   280: ishl
    //   281: ior
    //   282: bipush #16
    //   284: isub
    //   285: dup
    //   286: ldc 65534
    //   288: iand
    //   289: iconst_1
    //   290: ishr
    //   291: swap
    //   292: bipush #15
    //   294: ishl
    //   295: ior
    //   296: dup
    //   297: ldc 65520
    //   299: iand
    //   300: iconst_4
    //   301: ishr
    //   302: swap
    //   303: bipush #12
    //   305: ishl
    //   306: ior
    //   307: i2c
    //   308: dup
    //   309: dup2_x2
    //   310: pop2
    //   311: dup2_x2
    //   312: dup2_x1
    //   313: pop2
    //   314: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   319: pop
    //   320: ldc 1530021352
    //   322: ldc -1601765794
    //   324: iushr
    //   325: iconst_0
    //   326: ixor
    //   327: iadd
    //   328: swap
    //   329: goto -> 238
    //   332: pop2
    //   333: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   338: bipush #11
    //   340: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   345: checkcast dd
    //   348: putstatic dd.rzw : Ldd;
    //   351: ldc 1128534107
    //   353: ldc -1409104910
    //   355: ixor
    //   356: iconst_0
    //   357: ior
    //   358: ldc 589906
    //   360: iand
    //   361: ldc 'ÎÉÀíîééÍôõ'
    //   363: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   368: checkcast java/lang/StringBuilder
    //   371: goto -> 415
    //   374: pop2
    //   375: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   380: iconst_2
    //   381: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   386: checkcast dd
    //   389: putstatic dd.yx : Ldd;
    //   392: ldc 816762008
    //   394: ldc 210746854
    //   396: ishl
    //   397: ldc_w 733160960
    //   400: ixor
    //   401: ldc_w 'ócak©ßÉÃóçËçéëçÓÇ'
    //   404: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   409: checkcast java/lang/StringBuilder
    //   412: goto -> 238
    //   415: swap
    //   416: ldc_w 537400590
    //   419: ldc_w 1963162366
    //   422: iushr
    //   423: bipush #10
    //   425: ior
    //   426: ldc_w 1217662587
    //   429: iand
    //   430: dup2
    //   431: if_icmpge -> 1347
    //   434: pop
    //   435: dup2
    //   436: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   441: bipush #68
    //   443: ixor
    //   444: dup
    //   445: ldc_w 65535
    //   448: iand
    //   449: iconst_0
    //   450: ishr
    //   451: swap
    //   452: bipush #16
    //   454: ishl
    //   455: ior
    //   456: bipush #45
    //   458: isub
    //   459: bipush #20
    //   461: isub
    //   462: dup
    //   463: ldc_w 65535
    //   466: iand
    //   467: iconst_0
    //   468: ishr
    //   469: swap
    //   470: bipush #16
    //   472: ishl
    //   473: ior
    //   474: i2c
    //   475: dup
    //   476: dup2_x2
    //   477: pop2
    //   478: dup2_x2
    //   479: dup2_x1
    //   480: pop2
    //   481: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   486: pop
    //   487: ldc_w 1670207057
    //   490: ldc_w -1947691921
    //   493: iand
    //   494: ldc_w 59249728
    //   497: ixor
    //   498: iadd
    //   499: swap
    //   500: goto -> 415
    //   503: swap
    //   504: ldc_w 326854643
    //   507: ldc_w -806169096
    //   510: ishr
    //   511: bipush #8
    //   513: ior
    //   514: ldc_w 453873544
    //   517: iand
    //   518: dup2
    //   519: if_icmpge -> 902
    //   522: pop
    //   523: dup2
    //   524: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   529: dup
    //   530: ldc_w 65528
    //   533: iand
    //   534: iconst_3
    //   535: ishr
    //   536: swap
    //   537: bipush #13
    //   539: ishl
    //   540: ior
    //   541: sipush #206
    //   544: ixor
    //   545: bipush #69
    //   547: isub
    //   548: dup
    //   549: ldc_w 65504
    //   552: iand
    //   553: iconst_5
    //   554: ishr
    //   555: swap
    //   556: bipush #11
    //   558: ishl
    //   559: ior
    //   560: bipush #113
    //   562: ixor
    //   563: i2c
    //   564: dup
    //   565: dup2_x2
    //   566: pop2
    //   567: dup2_x2
    //   568: dup2_x1
    //   569: pop2
    //   570: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   575: pop
    //   576: ldc_w -816003032
    //   579: ldc_w -36795961
    //   582: iushr
    //   583: iconst_1
    //   584: ior
    //   585: ldc_w -366935509
    //   588: iand
    //   589: iadd
    //   590: swap
    //   591: goto -> 503
    //   594: pop2
    //   595: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   600: bipush #13
    //   602: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   607: checkcast dd
    //   610: putstatic dd.hif : Ldd;
    //   613: <illegal opcode> JNT : ()[Ldd;
    //   618: checkcast [Ldd;
    //   621: putstatic dd.ubo : [Ldd;
    //   624: return
    //   625: swap
    //   626: ldc_w -998211744
    //   629: ldc_w -29882129
    //   632: iand
    //   633: ldc_w -1006630801
    //   636: ixor
    //   637: dup2
    //   638: if_icmpge -> 948
    //   641: pop
    //   642: dup2
    //   643: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   648: dup
    //   649: ldc_w 65504
    //   652: iand
    //   653: iconst_5
    //   654: ishr
    //   655: swap
    //   656: bipush #11
    //   658: ishl
    //   659: ior
    //   660: dup
    //   661: ldc_w 65408
    //   664: iand
    //   665: bipush #7
    //   667: ishr
    //   668: swap
    //   669: bipush #9
    //   671: ishl
    //   672: ior
    //   673: bipush #38
    //   675: ixor
    //   676: bipush #107
    //   678: isub
    //   679: sipush #169
    //   682: iadd
    //   683: i2c
    //   684: dup
    //   685: dup2_x2
    //   686: pop2
    //   687: dup2_x2
    //   688: dup2_x1
    //   689: pop2
    //   690: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   695: pop
    //   696: ldc_w -1674677628
    //   699: ldc_w 1255981644
    //   702: iadd
    //   703: iconst_1
    //   704: ior
    //   705: ldc_w 297221
    //   708: iand
    //   709: iadd
    //   710: swap
    //   711: goto -> 625
    //   714: swap
    //   715: ldc_w -1111969063
    //   718: dup
    //   719: ixor
    //   720: bipush #17
    //   722: ior
    //   723: ldc_w 1030087153
    //   726: iand
    //   727: dup2
    //   728: if_icmpge -> 332
    //   731: pop
    //   732: dup2
    //   733: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   738: dup
    //   739: iconst_0
    //   740: iand
    //   741: bipush #16
    //   743: ishr
    //   744: swap
    //   745: iconst_0
    //   746: ishl
    //   747: ior
    //   748: bipush #54
    //   750: iadd
    //   751: sipush #197
    //   754: isub
    //   755: sipush #134
    //   758: ixor
    //   759: dup
    //   760: ldc 65520
    //   762: iand
    //   763: iconst_4
    //   764: ishr
    //   765: swap
    //   766: bipush #12
    //   768: ishl
    //   769: ior
    //   770: i2c
    //   771: dup
    //   772: dup2_x2
    //   773: pop2
    //   774: dup2_x2
    //   775: dup2_x1
    //   776: pop2
    //   777: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   782: pop
    //   783: ldc_w 1041892826
    //   786: dup
    //   787: ishl
    //   788: iconst_1
    //   789: ior
    //   790: ldc_w -1794738089
    //   793: iand
    //   794: iadd
    //   795: swap
    //   796: goto -> 714
    //   799: swap
    //   800: ldc_w -1205987125
    //   803: ldc_w 207539746
    //   806: ldc_w -1655052022
    //   809: iand
    //   810: ishr
    //   811: ldc_w -301496770
    //   814: ixor
    //   815: dup2
    //   816: if_icmpge -> 374
    //   819: pop
    //   820: dup2
    //   821: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   826: bipush #8
    //   828: ixor
    //   829: sipush #246
    //   832: ixor
    //   833: dup
    //   834: ldc_w 61440
    //   837: iand
    //   838: bipush #12
    //   840: ishr
    //   841: swap
    //   842: iconst_4
    //   843: ishl
    //   844: ior
    //   845: dup
    //   846: ldc_w 65504
    //   849: iand
    //   850: iconst_5
    //   851: ishr
    //   852: swap
    //   853: bipush #11
    //   855: ishl
    //   856: ior
    //   857: dup
    //   858: ldc_w 49152
    //   861: iand
    //   862: bipush #14
    //   864: ishr
    //   865: swap
    //   866: iconst_2
    //   867: ishl
    //   868: ior
    //   869: i2c
    //   870: dup
    //   871: dup2_x2
    //   872: pop2
    //   873: dup2_x2
    //   874: dup2_x1
    //   875: pop2
    //   876: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   881: pop
    //   882: ldc_w -1266820718
    //   885: ldc_w 1057861368
    //   888: dup_x1
    //   889: ishl
    //   890: ixor
    //   891: iconst_1
    //   892: ior
    //   893: ldc_w 270684165
    //   896: iand
    //   897: iadd
    //   898: swap
    //   899: goto -> 799
    //   902: pop2
    //   903: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   908: bipush #7
    //   910: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   915: checkcast dd
    //   918: putstatic dd.vtd : Ldd;
    //   921: ldc_w 2122056255
    //   924: ldc_w 1228741706
    //   927: iadd
    //   928: iconst_0
    //   929: ior
    //   930: ldc_w 537043042
    //   933: iand
    //   934: ldc_w 'ºE±ZY±XY'
    //   937: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   942: checkcast java/lang/StringBuilder
    //   945: goto -> 172
    //   948: pop2
    //   949: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   954: iconst_5
    //   955: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   960: checkcast dd
    //   963: putstatic dd.zmw : Ldd;
    //   966: ldc_w 1071947342
    //   969: ldc_w 1176491860
    //   972: iushr
    //   973: sipush #1022
    //   976: ixor
    //   977: ldc_w '錻餻ꔻ쌻줻팻?'
    //   980: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   985: checkcast java/lang/StringBuilder
    //   988: goto -> 1525
    //   991: pop2
    //   992: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   997: bipush #8
    //   999: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1004: checkcast dd
    //   1007: putstatic dd.pw : Ldd;
    //   1010: ldc_w -725346202
    //   1013: ldc_w -1556626634
    //   1016: imul
    //   1017: iconst_0
    //   1018: ior
    //   1019: ldc_w -1878914960
    //   1022: iand
    //   1023: ldc_w '믿刁돿먀ሂ돿먀ਂሂ樂舂㨂'
    //   1026: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1031: checkcast java/lang/StringBuilder
    //   1034: goto -> 1391
    //   1037: pop2
    //   1038: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1043: iconst_4
    //   1044: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1049: checkcast dd
    //   1052: putstatic dd.jbh : Ldd;
    //   1055: ldc_w -575514065
    //   1058: ldc_w -205249644
    //   1061: dup
    //   1062: isub
    //   1063: ishl
    //   1064: ldc_w -575514065
    //   1067: ixor
    //   1068: ldc_w '适퀁忽俽´倂耀耀쀀က쀂퀀、'
    //   1071: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1076: checkcast java/lang/StringBuilder
    //   1079: goto -> 625
    //   1082: pop2
    //   1083: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1088: bipush #10
    //   1090: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1095: checkcast dd
    //   1098: putstatic dd.dlb : Ldd;
    //   1101: ldc_w -2072744858
    //   1104: ldc_w -2014030
    //   1107: iadd
    //   1108: ldc_w -2074758888
    //   1111: ixor
    //   1112: ldc_w 'ҥӕٕڕݥօ࠵ݥܥࡕݥࡅࡕҕڥࡕࡅ'
    //   1115: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1120: checkcast java/lang/StringBuilder
    //   1123: goto -> 714
    //   1126: swap
    //   1127: ldc_w 1503793599
    //   1130: ldc_w 1172426144
    //   1133: ishr
    //   1134: iconst_0
    //   1135: ior
    //   1136: ldc_w -2079987704
    //   1139: iand
    //   1140: dup2
    //   1141: if_icmpge -> 1082
    //   1144: pop
    //   1145: dup2
    //   1146: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1151: bipush #53
    //   1153: iadd
    //   1154: bipush #101
    //   1156: iadd
    //   1157: sipush #192
    //   1160: ixor
    //   1161: dup
    //   1162: ldc_w 65504
    //   1165: iand
    //   1166: iconst_5
    //   1167: ishr
    //   1168: swap
    //   1169: bipush #11
    //   1171: ishl
    //   1172: ior
    //   1173: sipush #251
    //   1176: isub
    //   1177: i2c
    //   1178: dup
    //   1179: dup2_x2
    //   1180: pop2
    //   1181: dup2_x2
    //   1182: dup2_x1
    //   1183: pop2
    //   1184: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1189: pop
    //   1190: ldc_w 1770510869
    //   1193: ldc_w 2062102088
    //   1196: ldc_w -530418871
    //   1199: iadd
    //   1200: ishl
    //   1201: iconst_1
    //   1202: ior
    //   1203: ldc_w 198216033
    //   1206: iand
    //   1207: iadd
    //   1208: swap
    //   1209: goto -> 1126
    //   1212: ldc_w -2115015706
    //   1215: ldc_w 2093040087
    //   1218: ishr
    //   1219: sipush #-253
    //   1222: ixor
    //   1223: ldc_w 'ꘁ먁䗾揾槾現翾'
    //   1226: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1231: checkcast java/lang/StringBuilder
    //   1234: goto -> 17
    //   1237: goto -> 1212
    //   1240: swap
    //   1241: ldc_w -1258295275
    //   1244: ldc_w 1490407291
    //   1247: isub
    //   1248: bipush #15
    //   1250: ior
    //   1251: ldc_w -2084564881
    //   1254: iand
    //   1255: dup2
    //   1256: if_icmpge -> 594
    //   1259: pop
    //   1260: dup2
    //   1261: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1266: dup
    //   1267: ldc_w 61440
    //   1270: iand
    //   1271: bipush #12
    //   1273: ishr
    //   1274: swap
    //   1275: iconst_4
    //   1276: ishl
    //   1277: ior
    //   1278: dup
    //   1279: ldc 57344
    //   1281: iand
    //   1282: bipush #13
    //   1284: ishr
    //   1285: swap
    //   1286: iconst_3
    //   1287: ishl
    //   1288: ior
    //   1289: dup
    //   1290: ldc 32768
    //   1292: iand
    //   1293: bipush #15
    //   1295: ishr
    //   1296: swap
    //   1297: iconst_1
    //   1298: ishl
    //   1299: ior
    //   1300: dup
    //   1301: ldc_w 63488
    //   1304: iand
    //   1305: bipush #11
    //   1307: ishr
    //   1308: swap
    //   1309: iconst_5
    //   1310: ishl
    //   1311: ior
    //   1312: sipush #198
    //   1315: isub
    //   1316: i2c
    //   1317: dup
    //   1318: dup2_x2
    //   1319: pop2
    //   1320: dup2_x2
    //   1321: dup2_x1
    //   1322: pop2
    //   1323: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1328: pop
    //   1329: ldc_w 347149006
    //   1332: ldc_w -1540193058
    //   1335: dup
    //   1336: imul
    //   1337: ishl
    //   1338: ldc_w 1259416801
    //   1341: ixor
    //   1342: iadd
    //   1343: swap
    //   1344: goto -> 1240
    //   1347: pop2
    //   1348: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1353: bipush #12
    //   1355: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1360: checkcast dd
    //   1363: putstatic dd.rah : Ldd;
    //   1366: ldc_w 979657135
    //   1369: ldc_w 855870678
    //   1372: iadd
    //   1373: ldc_w 1835527813
    //   1376: ixor
    //   1377: ldc_w 'ࡸ࢐ࡰॸরࡰনর॰ॸৈ৐নী৸'
    //   1380: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1385: checkcast java/lang/StringBuilder
    //   1388: goto -> 1240
    //   1391: swap
    //   1392: ldc_w -280298944
    //   1395: ldc_w -1132739579
    //   1398: dup
    //   1399: isub
    //   1400: ishl
    //   1401: ldc_w -280298932
    //   1404: ixor
    //   1405: dup2
    //   1406: if_icmpge -> 1840
    //   1409: pop
    //   1410: dup2
    //   1411: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1416: dup
    //   1417: ldc 65024
    //   1419: iand
    //   1420: bipush #9
    //   1422: ishr
    //   1423: swap
    //   1424: bipush #7
    //   1426: ishl
    //   1427: ior
    //   1428: bipush #61
    //   1430: iadd
    //   1431: bipush #98
    //   1433: ixor
    //   1434: dup
    //   1435: ldc_w 65532
    //   1438: iand
    //   1439: iconst_2
    //   1440: ishr
    //   1441: swap
    //   1442: bipush #14
    //   1444: ishl
    //   1445: ior
    //   1446: bipush #43
    //   1448: iadd
    //   1449: i2c
    //   1450: dup
    //   1451: dup2_x2
    //   1452: pop2
    //   1453: dup2_x2
    //   1454: dup2_x1
    //   1455: pop2
    //   1456: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1461: pop
    //   1462: ldc_w 25160287
    //   1465: ldc_w 216601545
    //   1468: iadd
    //   1469: iconst_1
    //   1470: ior
    //   1471: ldc_w 285344151
    //   1474: iand
    //   1475: iadd
    //   1476: swap
    //   1477: goto -> 1391
    //   1480: pop2
    //   1481: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1486: iconst_1
    //   1487: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1492: checkcast dd
    //   1495: putstatic dd.ma : Ldd;
    //   1498: ldc_w 1280262928
    //   1501: ldc_w 323064268
    //   1504: ixor
    //   1505: iconst_0
    //   1506: ior
    //   1507: ldc_w 540018944
    //   1510: iand
    //   1511: ldc_w '胘胂胦æ胤ÜÛ×胎Ì胊胉'
    //   1514: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1519: checkcast java/lang/StringBuilder
    //   1522: goto -> 799
    //   1525: swap
    //   1526: ldc_w -392064583
    //   1529: ldc_w 387707535
    //   1532: dup2
    //   1533: ishl
    //   1534: ixor
    //   1535: isub
    //   1536: ldc_w 148512557
    //   1539: ixor
    //   1540: dup2
    //   1541: if_icmpge -> 91
    //   1544: pop
    //   1545: dup2
    //   1546: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1551: sipush #207
    //   1554: isub
    //   1555: sipush #183
    //   1558: ixor
    //   1559: sipush #180
    //   1562: ixor
    //   1563: bipush #111
    //   1565: ixor
    //   1566: dup
    //   1567: ldc 65024
    //   1569: iand
    //   1570: bipush #9
    //   1572: ishr
    //   1573: swap
    //   1574: bipush #7
    //   1576: ishl
    //   1577: ior
    //   1578: i2c
    //   1579: dup
    //   1580: dup2_x2
    //   1581: pop2
    //   1582: dup2_x2
    //   1583: dup2_x1
    //   1584: pop2
    //   1585: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1590: pop
    //   1591: ldc_w -195930183
    //   1594: ldc_w 1247758280
    //   1597: dup_x1
    //   1598: ior
    //   1599: ishl
    //   1600: iconst_1
    //   1601: ior
    //   1602: ldc_w 1663657291
    //   1605: iand
    //   1606: iadd
    //   1607: swap
    //   1608: goto -> 1525
    //   1611: pop2
    //   1612: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1617: iconst_0
    //   1618: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1623: checkcast dd
    //   1626: putstatic dd.oio : Ldd;
    //   1629: ldc_w -387361146
    //   1632: ldc_w 1292329901
    //   1635: imul
    //   1636: iconst_0
    //   1637: ior
    //   1638: ldc_w -1577049040
    //   1641: iand
    //   1642: ldc_w '˨ϰ͠ϐɨϰϘΰ΀'
    //   1645: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1650: checkcast java/lang/StringBuilder
    //   1653: goto -> 1656
    //   1656: swap
    //   1657: ldc_w 442771411
    //   1660: ldc_w -1325839513
    //   1663: iand
    //   1664: ldc_w 274727754
    //   1667: ixor
    //   1668: dup2
    //   1669: if_icmpge -> 1480
    //   1672: pop
    //   1673: dup2
    //   1674: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1679: dup
    //   1680: ldc_w 65408
    //   1683: iand
    //   1684: bipush #7
    //   1686: ishr
    //   1687: swap
    //   1688: bipush #9
    //   1690: ishl
    //   1691: ior
    //   1692: dup
    //   1693: ldc_w 65528
    //   1696: iand
    //   1697: iconst_3
    //   1698: ishr
    //   1699: swap
    //   1700: bipush #13
    //   1702: ishl
    //   1703: ior
    //   1704: dup
    //   1705: ldc 65520
    //   1707: iand
    //   1708: iconst_4
    //   1709: ishr
    //   1710: swap
    //   1711: bipush #12
    //   1713: ishl
    //   1714: ior
    //   1715: dup
    //   1716: ldc_w 65504
    //   1719: iand
    //   1720: iconst_5
    //   1721: ishr
    //   1722: swap
    //   1723: bipush #11
    //   1725: ishl
    //   1726: ior
    //   1727: bipush #31
    //   1729: ixor
    //   1730: i2c
    //   1731: dup
    //   1732: dup2_x2
    //   1733: pop2
    //   1734: dup2_x2
    //   1735: dup2_x1
    //   1736: pop2
    //   1737: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1742: pop
    //   1743: ldc_w 1413199835
    //   1746: ldc_w -1506196165
    //   1749: iadd
    //   1750: iconst_1
    //   1751: ior
    //   1752: ldc_w 25166017
    //   1755: iand
    //   1756: iadd
    //   1757: swap
    //   1758: goto -> 1656
    //   1761: swap
    //   1762: ldc_w -1558222671
    //   1765: ldc_w 1208729768
    //   1768: iand
    //   1769: ldc_w 737450
    //   1772: ixor
    //   1773: dup2
    //   1774: if_icmpge -> 1037
    //   1777: pop
    //   1778: dup2
    //   1779: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1784: bipush #76
    //   1786: iadd
    //   1787: dup
    //   1788: ldc 57344
    //   1790: iand
    //   1791: bipush #13
    //   1793: ishr
    //   1794: swap
    //   1795: iconst_3
    //   1796: ishl
    //   1797: ior
    //   1798: sipush #190
    //   1801: ixor
    //   1802: bipush #76
    //   1804: ixor
    //   1805: sipush #136
    //   1808: isub
    //   1809: i2c
    //   1810: dup
    //   1811: dup2_x2
    //   1812: pop2
    //   1813: dup2_x2
    //   1814: dup2_x1
    //   1815: pop2
    //   1816: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1821: pop
    //   1822: ldc_w 768763819
    //   1825: ldc_w 1334837696
    //   1828: dup
    //   1829: imul
    //   1830: ishl
    //   1831: ldc_w 768763818
    //   1834: ixor
    //   1835: iadd
    //   1836: swap
    //   1837: goto -> 1761
    //   1840: pop2
    //   1841: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1846: bipush #9
    //   1848: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1853: checkcast dd
    //   1856: putstatic dd.cu : Ldd;
    //   1859: ldc_w 1260889805
    //   1862: ldc_w -1934568912
    //   1865: ior
    //   1866: iconst_0
    //   1867: ior
    //   1868: ldc_w 268962048
    //   1871: iand
    //   1872: ldc_w '➦➆⢆ⰆⰦ⡦⸦ⵆ'
    //   1875: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1880: checkcast java/lang/StringBuilder
    //   1883: goto -> 1126
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1332
    //   3: aload_2
    //   4: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   7: goto -> 806
    //   10: iand
    //   11: goto -> 160
    //   14: dup
    //   15: goto -> 1017
    //   18: aload_0
    //   19: aload #7
    //   21: aload #5
    //   23: aload #6
    //   25: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   28: goto -> 330
    //   31: isub
    //   32: goto -> 535
    //   35: bipush #9
    //   37: goto -> 124
    //   40: dup
    //   41: goto -> 1181
    //   44: isub
    //   45: goto -> 601
    //   48: dup
    //   49: ldc 65520
    //   51: goto -> 1230
    //   54: ixor
    //   55: goto -> 1309
    //   58: isub
    //   59: goto -> 461
    //   62: pop2
    //   63: invokevirtual toString : ()Ljava/lang/String;
    //   66: iconst_0
    //   67: ldc dd
    //   69: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   72: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   75: astore #7
    //   77: iload #4
    //   79: goto -> 1303
    //   82: iconst_2
    //   83: iadd
    //   84: goto -> 1084
    //   87: ixor
    //   88: goto -> 529
    //   91: dup2
    //   92: invokevirtual charAt : (I)C
    //   95: goto -> 1100
    //   98: ishl
    //   99: ior
    //   100: goto -> 1077
    //   103: ixor
    //   104: goto -> 1235
    //   107: iconst_1
    //   108: ior
    //   109: goto -> 1123
    //   112: ior
    //   113: goto -> 499
    //   116: i2c
    //   117: goto -> 752
    //   120: ishl
    //   121: goto -> 744
    //   124: ishr
    //   125: swap
    //   126: bipush #7
    //   128: goto -> 120
    //   131: iadd
    //   132: goto -> 1047
    //   135: ldc_w -2073315993
    //   138: iand
    //   139: goto -> 107
    //   142: ldc_w 521962368
    //   145: goto -> 831
    //   148: ior
    //   149: goto -> 725
    //   152: ixor
    //   153: goto -> 445
    //   156: iadd
    //   157: goto -> 906
    //   160: iconst_0
    //   161: goto -> 284
    //   164: iadd
    //   165: goto -> 1158
    //   168: dup
    //   169: ldc_w 63488
    //   172: goto -> 181
    //   175: ldc_w 1099973613
    //   178: goto -> 131
    //   181: iand
    //   182: bipush #11
    //   184: goto -> 1351
    //   187: aload_3
    //   188: iconst_0
    //   189: aaload
    //   190: checkcast java/lang/Integer
    //   193: invokevirtual intValue : ()I
    //   196: istore #4
    //   198: aload_3
    //   199: iconst_1
    //   200: aaload
    //   201: checkcast java/lang/String
    //   204: new java/lang/StringBuilder
    //   207: dup
    //   208: dup2_x1
    //   209: pop2
    //   210: invokespecial <init> : (Ljava/lang/String;)V
    //   213: ldc_w 1069384585
    //   216: goto -> 825
    //   219: iadd
    //   220: goto -> 247
    //   223: iadd
    //   224: goto -> 288
    //   227: ixor
    //   228: goto -> 764
    //   231: ldc_w -1734916592
    //   234: goto -> 849
    //   237: ldc_w 1539120614
    //   240: goto -> 972
    //   243: ixor
    //   244: goto -> 1186
    //   247: sipush #164
    //   250: goto -> 54
    //   253: ishl
    //   254: ior
    //   255: goto -> 565
    //   258: bipush #97
    //   260: isub
    //   261: goto -> 116
    //   264: ixor
    //   265: goto -> 1175
    //   268: iand
    //   269: goto -> 731
    //   272: bipush #12
    //   274: goto -> 1196
    //   277: dup2
    //   278: invokevirtual charAt : (I)C
    //   281: goto -> 942
    //   284: ior
    //   285: goto -> 1257
    //   288: dup
    //   289: goto -> 1327
    //   292: if_icmpge -> 871
    //   295: goto -> 1226
    //   298: ldc_w 38458264
    //   301: goto -> 930
    //   304: ixor
    //   305: goto -> 476
    //   308: ixor
    //   309: goto -> 237
    //   312: ldc_w 507213398
    //   315: goto -> 1021
    //   318: iand
    //   319: goto -> 142
    //   322: isub
    //   323: goto -> 366
    //   326: isub
    //   327: goto -> 1376
    //   330: dup
    //   331: getstatic dd.cdz : [Ljava/lang/invoke/MethodHandle;
    //   334: swap
    //   335: iload #10
    //   337: goto -> 1370
    //   340: iconst_1
    //   341: goto -> 955
    //   344: isub
    //   345: goto -> 508
    //   348: ldc_w 157599483
    //   351: goto -> 308
    //   354: iand
    //   355: iconst_5
    //   356: goto -> 643
    //   359: dup
    //   360: ldc_w 61440
    //   363: goto -> 420
    //   366: ldc_w 1117652367
    //   369: goto -> 1380
    //   372: ishr
    //   373: swap
    //   374: iconst_4
    //   375: goto -> 98
    //   378: ishl
    //   379: ior
    //   380: goto -> 258
    //   383: iadd
    //   384: goto -> 924
    //   387: ior
    //   388: goto -> 619
    //   391: isub
    //   392: goto -> 1152
    //   395: dup
    //   396: ldc_w 65408
    //   399: goto -> 493
    //   402: ior
    //   403: goto -> 1030
    //   406: ishr
    //   407: swap
    //   408: bipush #14
    //   410: goto -> 1281
    //   413: dup
    //   414: ifnonnull -> 330
    //   417: goto -> 1192
    //   420: iand
    //   421: bipush #12
    //   423: goto -> 372
    //   426: aload_3
    //   427: iconst_4
    //   428: aaload
    //   429: checkcast java/lang/Integer
    //   432: invokevirtual intValue : ()I
    //   435: istore #10
    //   437: goto -> 980
    //   440: ldc 65024
    //   442: goto -> 572
    //   445: i2c
    //   446: goto -> 912
    //   449: iadd
    //   450: goto -> 1289
    //   453: i2c
    //   454: goto -> 1202
    //   457: iand
    //   458: goto -> 1061
    //   461: bipush #91
    //   463: goto -> 152
    //   466: pop
    //   467: goto -> 966
    //   470: ldc_w 2038225944
    //   473: goto -> 482
    //   476: sipush #131
    //   479: goto -> 1323
    //   482: isub
    //   483: goto -> 624
    //   486: ishr
    //   487: swap
    //   488: bipush #14
    //   490: goto -> 638
    //   493: iand
    //   494: bipush #7
    //   496: goto -> 1145
    //   499: bipush #25
    //   501: goto -> 58
    //   504: pop
    //   505: goto -> 1339
    //   508: bipush #23
    //   510: goto -> 326
    //   513: ldc_w 1117652367
    //   516: goto -> 31
    //   519: ldc_w 714808973
    //   522: goto -> 525
    //   525: iadd
    //   526: goto -> 1169
    //   529: ldc_w 1539120614
    //   532: goto -> 243
    //   535: ldc_w 157599483
    //   538: goto -> 87
    //   541: ishl
    //   542: goto -> 112
    //   545: isub
    //   546: goto -> 593
    //   549: if_icmpge -> 62
    //   552: goto -> 583
    //   555: ishl
    //   556: goto -> 387
    //   559: ldc_w 65532
    //   562: goto -> 934
    //   565: dup
    //   566: ldc_w 65532
    //   569: goto -> 1036
    //   572: iand
    //   573: goto -> 35
    //   576: dup
    //   577: ldc_w 65504
    //   580: goto -> 354
    //   583: pop
    //   584: goto -> 91
    //   587: ldc_w 61440
    //   590: goto -> 1335
    //   593: iconst_1
    //   594: goto -> 148
    //   597: dup2
    //   598: goto -> 549
    //   601: ldc_w 1041459752
    //   604: goto -> 1315
    //   607: ldc_w 718993103
    //   610: goto -> 976
    //   613: ldc_w 1099973613
    //   616: goto -> 383
    //   619: bipush #6
    //   621: goto -> 304
    //   624: ldc_w 644983459
    //   627: goto -> 44
    //   630: pop
    //   631: goto -> 1345
    //   634: iand
    //   635: goto -> 340
    //   638: ishl
    //   639: ior
    //   640: goto -> 168
    //   643: ishr
    //   644: swap
    //   645: bipush #11
    //   647: goto -> 1072
    //   650: ishr
    //   651: swap
    //   652: bipush #12
    //   654: goto -> 378
    //   657: if_icmpge -> 774
    //   660: goto -> 717
    //   663: lookupswitch default -> 1266, 11288348 -> 18, 190047580 -> 18, 368271882 -> 1357, 1264622115 -> 1112, 1731123235 -> 998
    //   712: bipush #74
    //   714: goto -> 219
    //   717: pop
    //   718: goto -> 277
    //   721: ior
    //   722: goto -> 988
    //   725: ldc_w 34116629
    //   728: goto -> 1013
    //   731: bipush #13
    //   733: goto -> 1106
    //   736: isub
    //   737: goto -> 298
    //   740: isub
    //   741: goto -> 453
    //   744: ior
    //   745: goto -> 40
    //   748: ixor
    //   749: goto -> 1297
    //   752: dup
    //   753: dup2_x2
    //   754: pop2
    //   755: dup2_x2
    //   756: dup2_x1
    //   757: pop2
    //   758: invokevirtual setCharAt : (IC)V
    //   761: goto -> 466
    //   764: ldc_w 1595656951
    //   767: goto -> 1247
    //   770: isub
    //   771: goto -> 712
    //   774: pop2
    //   775: invokevirtual toString : ()Ljava/lang/String;
    //   778: astore #5
    //   780: aload_3
    //   781: iconst_2
    //   782: aaload
    //   783: checkcast java/lang/String
    //   786: new java/lang/StringBuilder
    //   789: dup
    //   790: dup2_x1
    //   791: pop2
    //   792: invokespecial <init> : (Ljava/lang/String;)V
    //   795: ldc_w -106706628
    //   798: goto -> 14
    //   801: ishl
    //   802: ior
    //   803: goto -> 48
    //   806: astore_0
    //   807: new java/lang/invoke/MutableCallSite
    //   810: dup
    //   811: aload_0
    //   812: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   815: areturn
    //   816: ldc_w 1548104007
    //   819: goto -> 156
    //   822: goto -> 1130
    //   825: ldc_w 526317506
    //   828: goto -> 318
    //   831: ixor
    //   832: goto -> 1384
    //   835: ixor
    //   836: goto -> 839
    //   839: dup
    //   840: goto -> 559
    //   843: ldc_w 1726544612
    //   846: goto -> 10
    //   849: ixor
    //   850: goto -> 1130
    //   853: swap
    //   854: aastore
    //   855: goto -> 3
    //   858: iadd
    //   859: goto -> 1220
    //   862: bipush #8
    //   864: goto -> 770
    //   867: iadd
    //   868: goto -> 175
    //   871: pop2
    //   872: invokevirtual toString : ()Ljava/lang/String;
    //   875: ldc dd
    //   877: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   880: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   883: astore #6
    //   885: aload_3
    //   886: iconst_3
    //   887: aaload
    //   888: checkcast java/lang/String
    //   891: new java/lang/StringBuilder
    //   894: dup
    //   895: dup2_x1
    //   896: pop2
    //   897: invokespecial <init> : (Ljava/lang/String;)V
    //   900: ldc_w -1933863584
    //   903: goto -> 843
    //   906: ldc_w 1170118508
    //   909: goto -> 736
    //   912: dup
    //   913: dup2_x2
    //   914: pop2
    //   915: dup2_x2
    //   916: dup2_x1
    //   917: pop2
    //   918: invokevirtual setCharAt : (IC)V
    //   921: goto -> 504
    //   924: ldc_w 1880286387
    //   927: goto -> 322
    //   930: iadd
    //   931: goto -> 853
    //   934: iand
    //   935: goto -> 1161
    //   938: isub
    //   939: goto -> 862
    //   942: bipush #19
    //   944: ixor
    //   945: goto -> 576
    //   948: dup2
    //   949: invokevirtual charAt : (I)C
    //   952: goto -> 82
    //   955: ishr
    //   956: swap
    //   957: bipush #15
    //   959: goto -> 1053
    //   962: iadd
    //   963: goto -> 1263
    //   966: ldc_w -1241281254
    //   969: goto -> 135
    //   972: ixor
    //   973: goto -> 1094
    //   976: iadd
    //   977: goto -> 663
    //   980: getstatic dd.cdz : [Ljava/lang/invoke/MethodHandle;
    //   983: iload #10
    //   985: goto -> 312
    //   988: sipush #231
    //   991: goto -> 223
    //   994: ishr
    //   995: goto -> 1041
    //   998: aload_0
    //   999: aload #7
    //   1001: aload #5
    //   1003: aload #6
    //   1005: ldc dd
    //   1007: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1010: goto -> 330
    //   1013: iand
    //   1014: goto -> 1285
    //   1017: imul
    //   1018: goto -> 231
    //   1021: iadd
    //   1022: goto -> 613
    //   1025: bipush #30
    //   1027: goto -> 938
    //   1030: sipush #251
    //   1033: goto -> 344
    //   1036: iand
    //   1037: iconst_2
    //   1038: goto -> 486
    //   1041: sipush #-10327
    //   1044: goto -> 1057
    //   1047: ldc_w 1880286387
    //   1050: goto -> 1277
    //   1053: ishl
    //   1054: goto -> 402
    //   1057: ixor
    //   1058: goto -> 164
    //   1061: swap
    //   1062: dup
    //   1063: invokevirtual length : ()I
    //   1066: swap
    //   1067: dup_x2
    //   1068: pop
    //   1069: goto -> 597
    //   1072: ishl
    //   1073: ior
    //   1074: goto -> 359
    //   1077: sipush #249
    //   1080: iadd
    //   1081: goto -> 1251
    //   1084: sipush #188
    //   1087: goto -> 835
    //   1090: dup2
    //   1091: goto -> 657
    //   1094: ldc_w 1433745483
    //   1097: goto -> 264
    //   1100: bipush #47
    //   1102: ixor
    //   1103: goto -> 1319
    //   1106: ishr
    //   1107: swap
    //   1108: iconst_3
    //   1109: goto -> 555
    //   1112: aload_0
    //   1113: aload #7
    //   1115: aload #6
    //   1117: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1120: goto -> 330
    //   1123: ldc_w 708338229
    //   1126: iand
    //   1127: goto -> 962
    //   1130: swap
    //   1131: dup
    //   1132: invokevirtual length : ()I
    //   1135: swap
    //   1136: dup_x2
    //   1137: pop
    //   1138: goto -> 1141
    //   1141: dup2
    //   1142: goto -> 292
    //   1145: ishr
    //   1146: swap
    //   1147: bipush #9
    //   1149: goto -> 253
    //   1152: ldc_w 38458264
    //   1155: goto -> 449
    //   1158: goto -> 1061
    //   1161: iconst_2
    //   1162: goto -> 406
    //   1165: iadd
    //   1166: goto -> 519
    //   1169: ldc_w 1301972683
    //   1172: goto -> 103
    //   1175: ldc_w 1548104007
    //   1178: goto -> 858
    //   1181: ldc 57344
    //   1183: goto -> 268
    //   1186: ldc_w 1433745483
    //   1189: goto -> 1293
    //   1192: pop
    //   1193: goto -> 187
    //   1196: ishr
    //   1197: swap
    //   1198: iconst_4
    //   1199: goto -> 541
    //   1202: dup
    //   1203: dup2_x2
    //   1204: pop2
    //   1205: dup2_x2
    //   1206: dup2_x1
    //   1207: pop2
    //   1208: invokevirtual setCharAt : (IC)V
    //   1211: goto -> 630
    //   1214: ldc_w -1660973841
    //   1217: goto -> 994
    //   1220: ldc_w 1170118508
    //   1223: goto -> 391
    //   1226: pop
    //   1227: goto -> 948
    //   1230: iand
    //   1231: iconst_4
    //   1232: goto -> 650
    //   1235: ldc_w 2048740470
    //   1238: goto -> 748
    //   1241: ldc_w -98749777
    //   1244: goto -> 545
    //   1247: iadd
    //   1248: goto -> 470
    //   1251: bipush #22
    //   1253: ixor
    //   1254: goto -> 395
    //   1257: ldc_w -669839861
    //   1260: goto -> 457
    //   1263: goto -> 1384
    //   1266: new java/lang/UnsupportedOperationException
    //   1269: dup
    //   1270: ldc_w 'Unsupported handle type!'
    //   1273: invokespecial <init> : (Ljava/lang/String;)V
    //   1276: athrow
    //   1277: isub
    //   1278: goto -> 513
    //   1281: ishl
    //   1282: goto -> 721
    //   1285: iadd
    //   1286: goto -> 822
    //   1289: aaload
    //   1290: goto -> 413
    //   1293: ixor
    //   1294: goto -> 816
    //   1297: ldc_w 1633145927
    //   1300: goto -> 227
    //   1303: ldc_w 1526781294
    //   1306: goto -> 1165
    //   1309: sipush #248
    //   1312: goto -> 740
    //   1315: iadd
    //   1316: goto -> 607
    //   1319: dup
    //   1320: goto -> 440
    //   1323: ixor
    //   1324: goto -> 1025
    //   1327: ldc 65534
    //   1329: goto -> 634
    //   1332: goto -> 426
    //   1335: iand
    //   1336: goto -> 272
    //   1339: ldc_w -673932430
    //   1342: goto -> 1241
    //   1345: ldc_w -338408435
    //   1348: goto -> 1214
    //   1351: ishr
    //   1352: swap
    //   1353: iconst_5
    //   1354: goto -> 801
    //   1357: aload_0
    //   1358: aload #7
    //   1360: aload #5
    //   1362: aload #6
    //   1364: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1367: goto -> 330
    //   1370: ldc_w 507213398
    //   1373: goto -> 867
    //   1376: dup
    //   1377: goto -> 587
    //   1380: isub
    //   1381: goto -> 348
    //   1384: swap
    //   1385: dup
    //   1386: invokevirtual length : ()I
    //   1389: swap
    //   1390: dup_x2
    //   1391: pop
    //   1392: goto -> 1090
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1142
    //   3: ldc_w 1123689325
    //   6: goto -> 108
    //   9: ldc_w 1234610876
    //   12: goto -> 817
    //   15: ldc_w 316411452
    //   18: goto -> 220
    //   21: bipush #12
    //   23: ishr
    //   24: goto -> 1068
    //   27: ior
    //   28: goto -> 690
    //   31: sipush #159
    //   34: goto -> 608
    //   37: iadd
    //   38: goto -> 489
    //   41: new java/lang/UnsupportedOperationException
    //   44: dup
    //   45: ldc_w 'Unsupported handle type!'
    //   48: invokespecial <init> : (Ljava/lang/String;)V
    //   51: athrow
    //   52: isub
    //   53: goto -> 124
    //   56: ixor
    //   57: goto -> 1265
    //   60: iand
    //   61: goto -> 1080
    //   64: ixor
    //   65: goto -> 424
    //   68: pop
    //   69: goto -> 1166
    //   72: iadd
    //   73: goto -> 718
    //   76: bipush #125
    //   78: ixor
    //   79: goto -> 1132
    //   82: ishr
    //   83: swap
    //   84: bipush #15
    //   86: goto -> 156
    //   89: iadd
    //   90: goto -> 985
    //   93: isub
    //   94: goto -> 671
    //   97: sipush #174
    //   100: ixor
    //   101: goto -> 726
    //   104: iadd
    //   105: goto -> 895
    //   108: ixor
    //   109: goto -> 712
    //   112: ldc_w 65504
    //   115: goto -> 870
    //   118: ldc_w -982507924
    //   121: goto -> 825
    //   124: aaload
    //   125: goto -> 359
    //   128: swap
    //   129: dup
    //   130: invokevirtual length : ()I
    //   133: swap
    //   134: dup_x2
    //   135: pop
    //   136: goto -> 1280
    //   139: iand
    //   140: bipush #9
    //   142: goto -> 732
    //   145: ixor
    //   146: goto -> 583
    //   149: dup2
    //   150: invokevirtual charAt : (I)C
    //   153: goto -> 243
    //   156: ishl
    //   157: goto -> 27
    //   160: bipush #114
    //   162: goto -> 1107
    //   165: goto -> 1179
    //   168: pop2
    //   169: invokevirtual toString : ()Ljava/lang/String;
    //   172: iconst_0
    //   173: ldc dd
    //   175: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   178: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   181: astore #6
    //   183: aload_3
    //   184: iconst_3
    //   185: aaload
    //   186: checkcast java/lang/String
    //   189: new java/lang/StringBuilder
    //   192: dup
    //   193: dup2_x1
    //   194: pop2
    //   195: invokespecial <init> : (Ljava/lang/String;)V
    //   198: ldc_w 1483004057
    //   201: goto -> 1229
    //   204: isub
    //   205: goto -> 957
    //   208: ldc_w 537528609
    //   211: goto -> 1271
    //   214: ldc_w 304916032
    //   217: goto -> 1064
    //   220: ixor
    //   221: goto -> 706
    //   224: dup2
    //   225: goto -> 913
    //   228: imul
    //   229: goto -> 970
    //   232: ishr
    //   233: swap
    //   234: bipush #13
    //   236: goto -> 974
    //   239: ior
    //   240: goto -> 208
    //   243: dup
    //   244: goto -> 407
    //   247: ldc 65534
    //   249: goto -> 1162
    //   252: iadd
    //   253: goto -> 858
    //   256: bipush #48
    //   258: iadd
    //   259: goto -> 1223
    //   262: iconst_5
    //   263: goto -> 601
    //   266: iload #11
    //   268: ifeq -> 767
    //   271: goto -> 1115
    //   274: ldc_w 2064555040
    //   277: goto -> 854
    //   280: dup
    //   281: goto -> 112
    //   284: ishr
    //   285: swap
    //   286: bipush #16
    //   288: goto -> 1214
    //   291: bipush #47
    //   293: goto -> 37
    //   296: ishl
    //   297: ior
    //   298: goto -> 76
    //   301: ixor
    //   302: goto -> 1020
    //   305: isub
    //   306: goto -> 401
    //   309: i2c
    //   310: goto -> 874
    //   313: ldc_w 1116952474
    //   316: goto -> 659
    //   319: ishr
    //   320: swap
    //   321: bipush #15
    //   323: goto -> 821
    //   326: iadd
    //   327: goto -> 559
    //   330: goto -> 648
    //   333: iand
    //   334: goto -> 648
    //   337: iadd
    //   338: goto -> 925
    //   341: dup
    //   342: dup2_x2
    //   343: pop2
    //   344: dup2_x2
    //   345: dup2_x1
    //   346: pop2
    //   347: invokevirtual setCharAt : (IC)V
    //   350: goto -> 68
    //   353: dup
    //   354: ldc 32768
    //   356: goto -> 395
    //   359: dup
    //   360: ifnonnull -> 266
    //   363: goto -> 450
    //   366: pop2
    //   367: invokevirtual toString : ()Ljava/lang/String;
    //   370: ldc dd
    //   372: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   375: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   378: invokevirtual returnType : ()Ljava/lang/Class;
    //   381: astore #7
    //   383: aload_0
    //   384: aload #6
    //   386: aload #5
    //   388: aload #7
    //   390: iload #4
    //   392: goto -> 1299
    //   395: iand
    //   396: bipush #15
    //   398: goto -> 889
    //   401: ldc_w 137163671
    //   404: goto -> 1305
    //   407: ldc_w 61440
    //   410: iand
    //   411: goto -> 21
    //   414: astore_0
    //   415: new java/lang/invoke/MutableCallSite
    //   418: dup
    //   419: aload_0
    //   420: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   423: areturn
    //   424: ldc_w 1116952474
    //   427: goto -> 803
    //   430: iadd
    //   431: goto -> 567
    //   434: ldc_w 365236790
    //   437: goto -> 305
    //   440: dup
    //   441: goto -> 247
    //   444: ldc_w 776022435
    //   447: goto -> 301
    //   450: pop
    //   451: goto -> 931
    //   454: pop2
    //   455: invokevirtual toString : ()Ljava/lang/String;
    //   458: astore #5
    //   460: aload_3
    //   461: iconst_2
    //   462: aaload
    //   463: checkcast java/lang/String
    //   466: new java/lang/StringBuilder
    //   469: dup
    //   470: dup2_x1
    //   471: pop2
    //   472: invokespecial <init> : (Ljava/lang/String;)V
    //   475: ldc_w -20510292
    //   478: goto -> 529
    //   481: pop
    //   482: goto -> 118
    //   485: ixor
    //   486: goto -> 128
    //   489: sipush #235
    //   492: goto -> 942
    //   495: getstatic dd.cdz : [Ljava/lang/invoke/MethodHandle;
    //   498: iload #10
    //   500: goto -> 1194
    //   503: ldc_w -178345789
    //   506: goto -> 1320
    //   509: pop
    //   510: goto -> 1292
    //   513: bipush #21
    //   515: ixor
    //   516: goto -> 683
    //   519: ixor
    //   520: goto -> 444
    //   523: if_icmpge -> 454
    //   526: goto -> 623
    //   529: ldc_w 1630190701
    //   532: swap
    //   533: iand
    //   534: goto -> 612
    //   537: pop
    //   538: goto -> 1309
    //   541: iadd
    //   542: goto -> 9
    //   545: ldc_w -739026254
    //   548: goto -> 1316
    //   551: ixor
    //   552: goto -> 788
    //   555: isub
    //   556: goto -> 434
    //   559: iconst_0
    //   560: goto -> 997
    //   563: dup2
    //   564: goto -> 1126
    //   567: ldc_w 520705677
    //   570: goto -> 252
    //   573: dup
    //   574: goto -> 1005
    //   577: ldc_w 1532996544
    //   580: goto -> 1190
    //   583: ldc_w 467837301
    //   586: goto -> 204
    //   589: iand
    //   590: iconst_0
    //   591: goto -> 284
    //   594: dup
    //   595: ldc_w 65535
    //   598: goto -> 589
    //   601: ishr
    //   602: swap
    //   603: bipush #11
    //   605: goto -> 739
    //   608: ixor
    //   609: goto -> 633
    //   612: ldc_w 1610745900
    //   615: ixor
    //   616: goto -> 1179
    //   619: iadd
    //   620: goto -> 165
    //   623: pop
    //   624: goto -> 149
    //   627: ldc_w 2064555040
    //   630: goto -> 93
    //   633: bipush #82
    //   635: goto -> 1200
    //   638: iadd
    //   639: goto -> 440
    //   642: ldc_w 164259367
    //   645: goto -> 1001
    //   648: swap
    //   649: dup
    //   650: invokevirtual length : ()I
    //   653: swap
    //   654: dup_x2
    //   655: pop
    //   656: goto -> 563
    //   659: isub
    //   660: goto -> 1208
    //   663: isub
    //   664: goto -> 1101
    //   667: iadd
    //   668: goto -> 1158
    //   671: ldc_w 316411452
    //   674: goto -> 1122
    //   677: ldc_w 1532996544
    //   680: goto -> 1149
    //   683: dup
    //   684: ldc_w 65528
    //   687: goto -> 1153
    //   690: sipush #177
    //   693: goto -> 1016
    //   696: iadd
    //   697: goto -> 330
    //   700: ldc_w -740294480
    //   703: goto -> 485
    //   706: ldc_w 304916032
    //   709: goto -> 64
    //   712: ldc_w 1762139279
    //   715: goto -> 104
    //   718: goto -> 128
    //   721: bipush #117
    //   723: goto -> 1288
    //   726: bipush #58
    //   728: iadd
    //   729: goto -> 309
    //   732: ishr
    //   733: swap
    //   734: bipush #7
    //   736: goto -> 1075
    //   739: ishl
    //   740: goto -> 1145
    //   743: dup
    //   744: dup2_x2
    //   745: pop2
    //   746: dup2_x2
    //   747: dup2_x1
    //   748: pop2
    //   749: invokevirtual setCharAt : (IC)V
    //   752: goto -> 481
    //   755: ldc_w 1075068993
    //   758: goto -> 333
    //   761: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   764: goto -> 266
    //   767: dup
    //   768: getstatic dd.cdz : [Ljava/lang/invoke/MethodHandle;
    //   771: swap
    //   772: iload #10
    //   774: goto -> 907
    //   777: bipush #55
    //   779: goto -> 1118
    //   782: ldc_w 1717199368
    //   785: goto -> 56
    //   788: bipush #32
    //   790: goto -> 337
    //   793: bipush #111
    //   795: iadd
    //   796: goto -> 573
    //   799: ixor
    //   800: goto -> 839
    //   803: isub
    //   804: goto -> 642
    //   807: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   810: goto -> 266
    //   813: ior
    //   814: goto -> 845
    //   817: ixor
    //   818: goto -> 274
    //   821: ishl
    //   822: goto -> 813
    //   825: dup
    //   826: goto -> 228
    //   829: ixor
    //   830: goto -> 627
    //   833: nop
    //   834: nop
    //   835: nop
    //   836: nop
    //   837: nop
    //   838: athrow
    //   839: ldc_w 1699708664
    //   842: goto -> 430
    //   845: bipush #81
    //   847: goto -> 850
    //   850: isub
    //   851: goto -> 991
    //   854: isub
    //   855: goto -> 15
    //   858: ldc_w 920094825
    //   861: goto -> 519
    //   864: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   867: goto -> 266
    //   870: iand
    //   871: goto -> 262
    //   874: dup
    //   875: goto -> 946
    //   878: i2c
    //   879: goto -> 743
    //   882: sipush #15702
    //   885: ixor
    //   886: goto -> 72
    //   889: ishr
    //   890: swap
    //   891: iconst_1
    //   892: goto -> 296
    //   895: ldc_w 2097407499
    //   898: goto -> 799
    //   901: ldc_w 1717199368
    //   904: goto -> 145
    //   907: ldc_w 1085754068
    //   910: goto -> 89
    //   913: if_icmpge -> 168
    //   916: goto -> 509
    //   919: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   922: goto -> 266
    //   925: sipush #243
    //   928: goto -> 1284
    //   931: goto -> 1233
    //   934: pop
    //   935: goto -> 503
    //   938: iadd
    //   939: goto -> 160
    //   942: ixor
    //   943: goto -> 1275
    //   946: dup2_x2
    //   947: pop2
    //   948: dup2_x2
    //   949: dup2_x1
    //   950: pop2
    //   951: invokevirtual setCharAt : (IC)V
    //   954: goto -> 934
    //   957: swap
    //   958: aastore
    //   959: goto -> 1172
    //   962: iconst_1
    //   963: goto -> 82
    //   966: ixor
    //   967: goto -> 577
    //   970: iconst_1
    //   971: goto -> 1204
    //   974: ishl
    //   975: ior
    //   976: goto -> 594
    //   979: dup
    //   980: ldc 65024
    //   982: goto -> 139
    //   985: ldc_w 1234610876
    //   988: goto -> 829
    //   991: sipush #231
    //   994: goto -> 938
    //   997: ior
    //   998: goto -> 755
    //   1001: ixor
    //   1002: goto -> 677
    //   1005: ldc 65534
    //   1007: goto -> 60
    //   1010: ldc_w 566362181
    //   1013: goto -> 1219
    //   1016: ixor
    //   1017: goto -> 1111
    //   1020: lookupswitch default -> 41, 342107726 -> 761, 986547369 -> 807, 1738168735 -> 864, 2111088656 -> 919
    //   1064: ixor
    //   1065: goto -> 313
    //   1068: swap
    //   1069: iconst_4
    //   1070: ishl
    //   1071: ior
    //   1072: goto -> 979
    //   1075: ishl
    //   1076: ior
    //   1077: goto -> 353
    //   1080: iconst_1
    //   1081: goto -> 319
    //   1084: iconst_0
    //   1085: istore #11
    //   1087: aload_3
    //   1088: iconst_4
    //   1089: aaload
    //   1090: checkcast java/lang/Integer
    //   1093: invokevirtual intValue : ()I
    //   1096: istore #10
    //   1098: goto -> 495
    //   1101: sipush #152
    //   1104: goto -> 551
    //   1107: isub
    //   1108: goto -> 777
    //   1111: i2c
    //   1112: goto -> 341
    //   1115: goto -> 1172
    //   1118: isub
    //   1119: goto -> 721
    //   1122: ixor
    //   1123: goto -> 214
    //   1126: if_icmpge -> 366
    //   1129: goto -> 537
    //   1132: bipush #14
    //   1134: isub
    //   1135: goto -> 513
    //   1138: dup
    //   1139: goto -> 667
    //   1142: goto -> 1084
    //   1145: ior
    //   1146: goto -> 878
    //   1149: iadd
    //   1150: goto -> 782
    //   1153: iand
    //   1154: iconst_3
    //   1155: goto -> 232
    //   1158: iconst_1
    //   1159: goto -> 239
    //   1162: iand
    //   1163: goto -> 962
    //   1166: ldc_w 1769001583
    //   1169: goto -> 1138
    //   1172: aload_2
    //   1173: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1176: goto -> 414
    //   1179: swap
    //   1180: dup
    //   1181: invokevirtual length : ()I
    //   1184: swap
    //   1185: dup_x2
    //   1186: pop
    //   1187: goto -> 224
    //   1190: iadd
    //   1191: goto -> 901
    //   1194: ldc_w 1085754068
    //   1197: goto -> 541
    //   1200: iadd
    //   1201: goto -> 280
    //   1204: ior
    //   1205: goto -> 1010
    //   1208: ldc_w 164259367
    //   1211: goto -> 966
    //   1214: ishl
    //   1215: ior
    //   1216: goto -> 97
    //   1219: iand
    //   1220: goto -> 696
    //   1223: sipush #235
    //   1226: goto -> 663
    //   1229: dup
    //   1230: goto -> 326
    //   1233: aload_3
    //   1234: iconst_0
    //   1235: aaload
    //   1236: checkcast java/lang/Integer
    //   1239: invokevirtual intValue : ()I
    //   1242: istore #4
    //   1244: aload_3
    //   1245: iconst_1
    //   1246: aaload
    //   1247: checkcast java/lang/String
    //   1250: new java/lang/StringBuilder
    //   1253: dup
    //   1254: dup2_x1
    //   1255: pop2
    //   1256: invokespecial <init> : (Ljava/lang/String;)V
    //   1259: ldc_w -2055952
    //   1262: goto -> 545
    //   1265: ldc_w 467837301
    //   1268: goto -> 52
    //   1271: iand
    //   1272: goto -> 619
    //   1275: bipush #119
    //   1277: goto -> 638
    //   1280: dup2
    //   1281: goto -> 523
    //   1284: ixor
    //   1285: goto -> 291
    //   1288: isub
    //   1289: goto -> 31
    //   1292: dup2
    //   1293: invokevirtual charAt : (I)C
    //   1296: goto -> 256
    //   1299: ldc_w 463059339
    //   1302: goto -> 555
    //   1305: iadd
    //   1306: goto -> 3
    //   1309: dup2
    //   1310: invokevirtual charAt : (I)C
    //   1313: goto -> 793
    //   1316: iand
    //   1317: goto -> 700
    //   1320: ldc_w 1554535570
    //   1323: iushr
    //   1324: goto -> 882
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dd.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */