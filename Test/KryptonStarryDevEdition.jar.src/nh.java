import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public class nh {
  public String qt;
  
  public static final MethodHandle[] cxd = new MethodHandle[(0xCE975FF2 | 0xCE975FF2 | 0x1) & 0x20200001];
  
  public nh(ak paramak, String paramString) {
    this.qt = paramString;
  }
  
  public String vg() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: areturn
    //   10: goto -> 3
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1221
    //   3: ldc -1879570187
    //   5: goto -> 885
    //   8: ixor
    //   9: goto -> 508
    //   12: ixor
    //   13: goto -> 684
    //   16: ldc 1723552065
    //   18: goto -> 371
    //   21: ldc 1515423820
    //   23: goto -> 986
    //   26: dup
    //   27: getstatic nh.cxd : [Ljava/lang/invoke/MethodHandle;
    //   30: swap
    //   31: iload #10
    //   33: goto -> 865
    //   36: ldc 1206632938
    //   38: goto -> 1000
    //   41: iconst_0
    //   42: istore #11
    //   44: aload_3
    //   45: iconst_4
    //   46: aaload
    //   47: checkcast java/lang/Integer
    //   50: invokevirtual intValue : ()I
    //   53: istore #10
    //   55: goto -> 877
    //   58: ldc 946670260
    //   60: goto -> 1078
    //   63: dup
    //   64: goto -> 811
    //   67: sipush #174
    //   70: goto -> 958
    //   73: isub
    //   74: goto -> 326
    //   77: ixor
    //   78: goto -> 718
    //   81: ldc 2123014096
    //   83: goto -> 1315
    //   86: ishr
    //   87: swap
    //   88: iconst_0
    //   89: goto -> 1217
    //   92: ixor
    //   93: goto -> 970
    //   96: ishl
    //   97: ior
    //   98: goto -> 352
    //   101: dup
    //   102: goto -> 1304
    //   105: ishl
    //   106: ior
    //   107: goto -> 1102
    //   110: iand
    //   111: bipush #13
    //   113: goto -> 794
    //   116: isub
    //   117: goto -> 215
    //   120: dup
    //   121: goto -> 707
    //   124: ldc 933844210
    //   126: goto -> 358
    //   129: ixor
    //   130: goto -> 1051
    //   133: isub
    //   134: goto -> 220
    //   137: dup
    //   138: goto -> 829
    //   141: goto -> 262
    //   144: ishr
    //   145: swap
    //   146: bipush #10
    //   148: goto -> 1229
    //   151: ixor
    //   152: goto -> 947
    //   155: sipush #186
    //   158: isub
    //   159: goto -> 857
    //   162: ldc -2147482749
    //   164: iand
    //   165: goto -> 293
    //   168: pop2
    //   169: invokevirtual toString : ()Ljava/lang/String;
    //   172: iconst_0
    //   173: ldc nh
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
    //   198: ldc -733766580
    //   200: goto -> 124
    //   203: ixor
    //   204: goto -> 789
    //   207: ixor
    //   208: goto -> 1009
    //   211: isub
    //   212: goto -> 67
    //   215: ldc 1607449524
    //   217: goto -> 92
    //   220: ldc 1607449524
    //   222: goto -> 728
    //   225: ixor
    //   226: goto -> 942
    //   229: iconst_0
    //   230: goto -> 575
    //   233: iadd
    //   234: goto -> 1224
    //   237: dup
    //   238: goto -> 825
    //   241: iadd
    //   242: goto -> 1282
    //   245: ldc -1879570188
    //   247: goto -> 77
    //   250: isub
    //   251: goto -> 58
    //   254: dup2
    //   255: goto -> 800
    //   258: iand
    //   259: goto -> 1041
    //   262: aload_3
    //   263: iconst_0
    //   264: aaload
    //   265: checkcast java/lang/Integer
    //   268: invokevirtual intValue : ()I
    //   271: istore #4
    //   273: aload_3
    //   274: iconst_1
    //   275: aaload
    //   276: checkcast java/lang/String
    //   279: new java/lang/StringBuilder
    //   282: dup
    //   283: dup2_x1
    //   284: pop2
    //   285: invokespecial <init> : (Ljava/lang/String;)V
    //   288: ldc -2041158031
    //   290: goto -> 237
    //   293: iadd
    //   294: goto -> 389
    //   297: pop2
    //   298: invokevirtual toString : ()Ljava/lang/String;
    //   301: ldc nh
    //   303: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   306: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   309: invokevirtual returnType : ()Ljava/lang/Class;
    //   312: astore #7
    //   314: aload_0
    //   315: aload #6
    //   317: aload #5
    //   319: aload #7
    //   321: iload #4
    //   323: goto -> 1255
    //   326: ldc 1382124928
    //   328: goto -> 1328
    //   331: iand
    //   332: bipush #12
    //   334: goto -> 1124
    //   337: iand
    //   338: goto -> 1200
    //   341: ldc 749740081
    //   343: goto -> 626
    //   346: bipush #81
    //   348: iadd
    //   349: goto -> 851
    //   352: dup
    //   353: ldc 61440
    //   355: goto -> 1157
    //   358: iushr
    //   359: goto -> 620
    //   362: pop
    //   363: goto -> 518
    //   366: dup
    //   367: isub
    //   368: goto -> 1266
    //   371: isub
    //   372: goto -> 426
    //   375: ior
    //   376: goto -> 1135
    //   379: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   382: goto -> 1145
    //   385: i2c
    //   386: goto -> 120
    //   389: goto -> 684
    //   392: if_icmpge -> 168
    //   395: goto -> 616
    //   398: ldc 1049639008
    //   400: goto -> 366
    //   403: astore_0
    //   404: new java/lang/invoke/MutableCallSite
    //   407: dup
    //   408: aload_0
    //   409: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   412: areturn
    //   413: bipush #47
    //   415: isub
    //   416: goto -> 935
    //   419: goto -> 541
    //   422: ishr
    //   423: goto -> 900
    //   426: lookupswitch default -> 531, 233550670 -> 379, 879633692 -> 579, 1089013662 -> 563, 1950797355 -> 1082
    //   468: bipush #67
    //   470: goto -> 211
    //   473: isub
    //   474: goto -> 1140
    //   477: ldc 2100182767
    //   479: goto -> 966
    //   482: pop2
    //   483: invokevirtual toString : ()Ljava/lang/String;
    //   486: astore #5
    //   488: aload_3
    //   489: iconst_2
    //   490: aaload
    //   491: checkcast java/lang/String
    //   494: new java/lang/StringBuilder
    //   497: dup
    //   498: dup2_x1
    //   499: pop2
    //   500: invokespecial <init> : (Ljava/lang/String;)V
    //   503: ldc -2142745484
    //   505: goto -> 995
    //   508: ldc 750037289
    //   510: goto -> 1191
    //   513: ldc 1053323248
    //   515: goto -> 630
    //   518: dup2
    //   519: invokevirtual charAt : (I)C
    //   522: goto -> 63
    //   525: bipush #101
    //   527: ixor
    //   528: goto -> 1211
    //   531: new java/lang/UnsupportedOperationException
    //   534: dup
    //   535: ldc 'Unsupported handle type!'
    //   537: invokespecial <init> : (Ljava/lang/String;)V
    //   540: athrow
    //   541: aload_2
    //   542: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   545: goto -> 403
    //   548: ior
    //   549: goto -> 962
    //   552: i2c
    //   553: goto -> 839
    //   556: ishr
    //   557: swap
    //   558: bipush #15
    //   560: goto -> 1295
    //   563: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   566: goto -> 1145
    //   569: dup
    //   570: ldc 61440
    //   572: goto -> 331
    //   575: iand
    //   576: goto -> 990
    //   579: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   582: goto -> 1145
    //   585: sipush #-15573
    //   588: goto -> 12
    //   591: aaload
    //   592: goto -> 1275
    //   595: iconst_1
    //   596: ior
    //   597: goto -> 162
    //   600: ldc 63488
    //   602: iand
    //   603: goto -> 1072
    //   606: ishr
    //   607: swap
    //   608: iconst_0
    //   609: goto -> 96
    //   612: isub
    //   613: goto -> 1319
    //   616: pop
    //   617: goto -> 665
    //   620: sipush #13584
    //   623: goto -> 151
    //   626: ixor
    //   627: goto -> 81
    //   630: isub
    //   631: goto -> 1046
    //   634: ishr
    //   635: swap
    //   636: bipush #6
    //   638: goto -> 1021
    //   641: sipush #252
    //   644: iadd
    //   645: goto -> 904
    //   648: isub
    //   649: goto -> 21
    //   652: bipush #6
    //   654: goto -> 144
    //   657: iushr
    //   658: goto -> 245
    //   661: iadd
    //   662: goto -> 341
    //   665: dup2
    //   666: invokevirtual charAt : (I)C
    //   669: goto -> 1271
    //   672: ishr
    //   673: swap
    //   674: bipush #6
    //   676: goto -> 1163
    //   679: ldc 224816501
    //   681: goto -> 207
    //   684: swap
    //   685: dup
    //   686: invokevirtual length : ()I
    //   689: swap
    //   690: dup_x2
    //   691: pop
    //   692: goto -> 254
    //   695: swap
    //   696: aastore
    //   697: goto -> 541
    //   700: dup2
    //   701: invokevirtual charAt : (I)C
    //   704: goto -> 758
    //   707: dup2_x2
    //   708: pop2
    //   709: dup2_x2
    //   710: dup2_x1
    //   711: pop2
    //   712: invokevirtual setCharAt : (IC)V
    //   715: goto -> 870
    //   718: iadd
    //   719: goto -> 874
    //   722: bipush #13
    //   724: ixor
    //   725: goto -> 1004
    //   728: ixor
    //   729: goto -> 513
    //   732: ishl
    //   733: goto -> 657
    //   736: ishl
    //   737: ior
    //   738: goto -> 979
    //   741: swap
    //   742: bipush #11
    //   744: ishl
    //   745: ior
    //   746: goto -> 346
    //   749: ldc 224816501
    //   751: goto -> 225
    //   754: ior
    //   755: goto -> 764
    //   758: bipush #62
    //   760: isub
    //   761: goto -> 1037
    //   764: bipush #73
    //   766: goto -> 821
    //   769: iand
    //   770: iconst_2
    //   771: goto -> 923
    //   774: ldc 2100182767
    //   776: goto -> 1153
    //   779: if_icmpge -> 297
    //   782: goto -> 1291
    //   785: ixor
    //   786: goto -> 468
    //   789: ldc 1266278452
    //   791: goto -> 116
    //   794: ishr
    //   795: swap
    //   796: iconst_3
    //   797: goto -> 895
    //   800: if_icmpge -> 482
    //   803: goto -> 362
    //   806: ldc 523632317
    //   808: goto -> 1324
    //   811: ldc 65504
    //   813: iand
    //   814: goto -> 890
    //   817: iadd
    //   818: goto -> 679
    //   821: ixor
    //   822: goto -> 552
    //   825: ishr
    //   826: goto -> 585
    //   829: ldc 65472
    //   831: goto -> 1088
    //   834: ishl
    //   835: ior
    //   836: goto -> 1066
    //   839: dup
    //   840: dup2_x2
    //   841: pop2
    //   842: dup2_x2
    //   843: dup2_x1
    //   844: pop2
    //   845: invokevirtual setCharAt : (IC)V
    //   848: goto -> 919
    //   851: bipush #45
    //   853: iadd
    //   854: goto -> 641
    //   857: i2c
    //   858: goto -> 101
    //   861: dup2
    //   862: goto -> 392
    //   865: ldc 1300728814
    //   867: goto -> 129
    //   870: pop
    //   871: goto -> 1130
    //   874: goto -> 947
    //   877: getstatic nh.cxd : [Ljava/lang/invoke/MethodHandle;
    //   880: iload #10
    //   882: goto -> 1092
    //   885: ldc -1835935043
    //   887: goto -> 1097
    //   890: iconst_5
    //   891: ishr
    //   892: goto -> 741
    //   895: ishl
    //   896: ior
    //   897: goto -> 1249
    //   900: iconst_0
    //   901: goto -> 1187
    //   904: dup
    //   905: ldc 65532
    //   907: goto -> 769
    //   910: iand
    //   911: iconst_1
    //   912: goto -> 556
    //   915: pop
    //   916: goto -> 398
    //   919: pop
    //   920: goto -> 3
    //   923: ishr
    //   924: swap
    //   925: bipush #14
    //   927: goto -> 834
    //   930: bipush #88
    //   932: goto -> 233
    //   935: sipush #242
    //   938: iadd
    //   939: goto -> 385
    //   942: ldc 1134263561
    //   944: goto -> 1178
    //   947: swap
    //   948: dup
    //   949: invokevirtual length : ()I
    //   952: swap
    //   953: dup_x2
    //   954: pop
    //   955: goto -> 975
    //   958: isub
    //   959: goto -> 930
    //   962: dup
    //   963: goto -> 229
    //   966: ixor
    //   967: goto -> 591
    //   970: ldc 1053323248
    //   972: goto -> 473
    //   975: dup2
    //   976: goto -> 779
    //   979: sipush #248
    //   982: ixor
    //   983: goto -> 155
    //   986: ixor
    //   987: goto -> 806
    //   990: bipush #16
    //   992: goto -> 86
    //   995: ldc -1919472452
    //   997: goto -> 422
    //   1000: iadd
    //   1001: goto -> 16
    //   1004: dup
    //   1005: iconst_0
    //   1006: goto -> 1285
    //   1009: ldc 1134263561
    //   1011: goto -> 1300
    //   1014: swap
    //   1015: iconst_5
    //   1016: ishl
    //   1017: ior
    //   1018: goto -> 722
    //   1021: ishl
    //   1022: ior
    //   1023: goto -> 413
    //   1026: ldc 1511732774
    //   1028: goto -> 648
    //   1031: iand
    //   1032: bipush #10
    //   1034: goto -> 634
    //   1037: dup
    //   1038: goto -> 1109
    //   1041: bipush #10
    //   1043: goto -> 672
    //   1046: ldc 777737358
    //   1048: goto -> 73
    //   1051: ldc 750037289
    //   1053: goto -> 203
    //   1056: iadd
    //   1057: goto -> 137
    //   1060: ishr
    //   1061: swap
    //   1062: iconst_4
    //   1063: goto -> 105
    //   1066: dup
    //   1067: ldc 57344
    //   1069: goto -> 110
    //   1072: bipush #11
    //   1074: ishr
    //   1075: goto -> 1014
    //   1078: isub
    //   1079: goto -> 36
    //   1082: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1085: goto -> 1145
    //   1088: iand
    //   1089: goto -> 652
    //   1092: ldc 1300728814
    //   1094: goto -> 8
    //   1097: ldc 1809575994
    //   1099: goto -> 732
    //   1102: sipush #192
    //   1105: iadd
    //   1106: goto -> 569
    //   1109: ldc 64512
    //   1111: goto -> 258
    //   1114: dup
    //   1115: ldc 64512
    //   1117: goto -> 1031
    //   1120: pop
    //   1121: goto -> 141
    //   1124: ishr
    //   1125: swap
    //   1126: iconst_4
    //   1127: goto -> 736
    //   1130: ldc -827272673
    //   1132: goto -> 1172
    //   1135: bipush #68
    //   1137: goto -> 785
    //   1140: ldc 777737358
    //   1142: goto -> 612
    //   1145: iload #11
    //   1147: ifeq -> 26
    //   1150: goto -> 419
    //   1153: ixor
    //   1154: goto -> 695
    //   1157: iand
    //   1158: bipush #12
    //   1160: goto -> 1233
    //   1163: ishl
    //   1164: goto -> 548
    //   1167: ldc 1266278452
    //   1169: goto -> 133
    //   1172: ldc -1335000461
    //   1174: ixor
    //   1175: goto -> 595
    //   1178: ixor
    //   1179: goto -> 477
    //   1182: ishl
    //   1183: ior
    //   1184: goto -> 525
    //   1187: ior
    //   1188: goto -> 1239
    //   1191: ixor
    //   1192: goto -> 1167
    //   1195: ldc 991224142
    //   1197: goto -> 250
    //   1200: swap
    //   1201: dup
    //   1202: invokevirtual length : ()I
    //   1205: swap
    //   1206: dup_x2
    //   1207: pop
    //   1208: goto -> 861
    //   1211: dup
    //   1212: ldc 61440
    //   1214: goto -> 1332
    //   1217: ishl
    //   1218: goto -> 375
    //   1221: goto -> 41
    //   1224: bipush #69
    //   1226: goto -> 1056
    //   1229: ishl
    //   1230: goto -> 754
    //   1233: ishr
    //   1234: swap
    //   1235: iconst_4
    //   1236: goto -> 1182
    //   1239: iconst_0
    //   1240: goto -> 337
    //   1243: ldc 1652009693
    //   1245: iand
    //   1246: goto -> 241
    //   1249: dup
    //   1250: ldc 65534
    //   1252: goto -> 910
    //   1255: ldc 520121261
    //   1257: goto -> 661
    //   1260: nop
    //   1261: nop
    //   1262: nop
    //   1263: nop
    //   1264: nop
    //   1265: athrow
    //   1266: iconst_1
    //   1267: ior
    //   1268: goto -> 1243
    //   1271: dup
    //   1272: goto -> 600
    //   1275: dup
    //   1276: ifnonnull -> 1145
    //   1279: goto -> 1120
    //   1282: goto -> 1200
    //   1285: iand
    //   1286: bipush #16
    //   1288: goto -> 606
    //   1291: pop
    //   1292: goto -> 700
    //   1295: ishl
    //   1296: ior
    //   1297: goto -> 1114
    //   1300: ixor
    //   1301: goto -> 774
    //   1304: dup2_x2
    //   1305: pop2
    //   1306: dup2_x2
    //   1307: dup2_x1
    //   1308: pop2
    //   1309: invokevirtual setCharAt : (IC)V
    //   1312: goto -> 915
    //   1315: isub
    //   1316: goto -> 1026
    //   1319: ldc 1382124928
    //   1321: goto -> 817
    //   1324: isub
    //   1325: goto -> 1195
    //   1328: iadd
    //   1329: goto -> 749
    //   1332: iand
    //   1333: bipush #12
    //   1335: goto -> 1060
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\nh.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */