import com.google.gson.JsonElement;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import net.minecraft.class_1792;

public class mo extends qee {
  public class_1792 hgz;
  
  public List hpc;
  
  public class_1792 lp;
  
  public static final MethodHandle[] gry = new MethodHandle[(-740341468 >> -740341468 | 0x4) & 0xC20814];
  
  public mo(String paramString, class_1792 paramclass_1792) {
    this(paramString, paramclass_1792, null);
  }
  
  public mo(String paramString, class_1792 paramclass_1792, List paramList) {
    super(paramString);
    this.lp = paramclass_1792;
    this.hgz = paramclass_1792;
    this.hpc = paramList;
  }
  
  public List sb() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   9: areturn
    //   10: goto -> 3
  }
  
  public class_1792 lpw() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   9: areturn
    //   10: goto -> 3
  }
  
  public void bpr(class_1792 paramclass_1792) {
    // Byte code:
    //   0: goto -> 17
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;Lnet/minecraft/class_1792;)V
    //   10: aload_0
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   16: return
    //   17: goto -> 3
  }
  
  public class_1792 rlg() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   12: areturn
  }
  
  public void l() {
    // Byte code:
    //   0: goto -> 16
    //   3: aload_0
    //   4: aload_0
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   15: return
    //   16: goto -> 3
  }
  
  public boolean s() {
    // Byte code:
    //   0: goto -> 27
    //   3: ireturn
    //   4: aload_0
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   10: aload_0
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   16: if_acmpne -> 23
    //   19: iconst_1
    //   20: goto -> 3
    //   23: iconst_0
    //   24: goto -> 3
    //   27: goto -> 4
  }
  
  public JsonElement r() {
    // Byte code:
    //   0: goto -> 33
    //   3: <illegal opcode> JNT : ()Lnet/minecraft/class_7922;
    //   8: aload_0
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2960;
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   29: checkcast com/google/gson/JsonPrimitive
    //   32: areturn
    //   33: goto -> 3
  }
  
  public void vz(JsonElement paramJsonElement) {
    // Byte code:
    //   0: goto -> 4
    //   3: return
    //   4: goto -> 7
    //   7: aload_1
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   13: ifeq -> 3
    //   16: aload_0
    //   17: <illegal opcode> JNT : ()Lnet/minecraft/class_7922;
    //   22: aload_1
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2960;
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   38: checkcast net/minecraft/class_1792
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   46: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1073
    //   3: iconst_1
    //   4: ior
    //   5: goto -> 680
    //   8: ior
    //   9: goto -> 1241
    //   12: dup
    //   13: goto -> 615
    //   16: iconst_0
    //   17: goto -> 719
    //   20: ishr
    //   21: swap
    //   22: bipush #13
    //   24: goto -> 900
    //   27: ldc 1189651596
    //   29: goto -> 611
    //   32: iand
    //   33: bipush #12
    //   35: goto -> 371
    //   38: dup
    //   39: ldc 65532
    //   41: goto -> 284
    //   44: dup
    //   45: ldc 57344
    //   47: goto -> 905
    //   50: dup2
    //   51: invokevirtual charAt : (I)C
    //   54: goto -> 1082
    //   57: iand
    //   58: bipush #6
    //   60: goto -> 1088
    //   63: ior
    //   64: goto -> 1165
    //   67: aload_3
    //   68: iconst_4
    //   69: aaload
    //   70: checkcast java/lang/Integer
    //   73: invokevirtual intValue : ()I
    //   76: istore #10
    //   78: goto -> 823
    //   81: pop2
    //   82: invokevirtual toString : ()Ljava/lang/String;
    //   85: ldc mo
    //   87: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   90: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   93: astore #6
    //   95: aload_3
    //   96: iconst_3
    //   97: aaload
    //   98: checkcast java/lang/String
    //   101: new java/lang/StringBuilder
    //   104: dup
    //   105: dup2_x1
    //   106: pop2
    //   107: invokespecial <init> : (Ljava/lang/String;)V
    //   110: ldc 741710181
    //   112: goto -> 1193
    //   115: bipush #120
    //   117: goto -> 161
    //   120: ishl
    //   121: ior
    //   122: goto -> 318
    //   125: ldc 1353620597
    //   127: goto -> 843
    //   130: ldc 65535
    //   132: goto -> 1296
    //   135: dup2
    //   136: invokevirtual charAt : (I)C
    //   139: goto -> 600
    //   142: ishl
    //   143: ior
    //   144: goto -> 404
    //   147: ishl
    //   148: ior
    //   149: goto -> 893
    //   152: ishl
    //   153: ior
    //   154: goto -> 560
    //   157: ixor
    //   158: goto -> 1341
    //   161: iadd
    //   162: goto -> 953
    //   165: pop
    //   166: goto -> 795
    //   169: isub
    //   170: goto -> 313
    //   173: ldc 2023966260
    //   175: goto -> 957
    //   178: if_icmpge -> 920
    //   181: goto -> 801
    //   184: iadd
    //   185: goto -> 1062
    //   188: sipush #134
    //   191: isub
    //   192: goto -> 772
    //   195: astore_0
    //   196: new java/lang/invoke/MutableCallSite
    //   199: dup
    //   200: aload_0
    //   201: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   204: areturn
    //   205: ldc 649455184
    //   207: goto -> 676
    //   210: ishl
    //   211: goto -> 63
    //   214: iand
    //   215: goto -> 1170
    //   218: aload_0
    //   219: aload #7
    //   221: aload #5
    //   223: aload #6
    //   225: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   228: goto -> 1201
    //   231: pop
    //   232: goto -> 248
    //   235: ldc 1486067496
    //   237: goto -> 748
    //   240: dup2
    //   241: goto -> 1025
    //   244: iadd
    //   245: goto -> 398
    //   248: aload_3
    //   249: iconst_0
    //   250: aaload
    //   251: checkcast java/lang/Integer
    //   254: invokevirtual intValue : ()I
    //   257: istore #4
    //   259: aload_3
    //   260: iconst_1
    //   261: aaload
    //   262: checkcast java/lang/String
    //   265: new java/lang/StringBuilder
    //   268: dup
    //   269: dup2_x1
    //   270: pop2
    //   271: invokespecial <init> : (Ljava/lang/String;)V
    //   274: ldc -814608848
    //   276: goto -> 1099
    //   279: ldc -366091686
    //   281: goto -> 1031
    //   284: iand
    //   285: iconst_2
    //   286: goto -> 712
    //   289: isub
    //   290: goto -> 1095
    //   293: dup
    //   294: ldc 65472
    //   296: goto -> 57
    //   299: pop
    //   300: goto -> 135
    //   303: dup
    //   304: goto -> 419
    //   307: ishr
    //   308: swap
    //   309: iconst_1
    //   310: goto -> 911
    //   313: ldc 1598596414
    //   315: goto -> 1225
    //   318: dup
    //   319: ldc 65528
    //   321: goto -> 1068
    //   324: ishr
    //   325: swap
    //   326: bipush #12
    //   328: goto -> 331
    //   331: ishl
    //   332: goto -> 8
    //   335: dup
    //   336: goto -> 992
    //   339: ldc 1486067496
    //   341: goto -> 737
    //   344: swap
    //   345: dup
    //   346: invokevirtual length : ()I
    //   349: swap
    //   350: dup_x2
    //   351: pop
    //   352: goto -> 240
    //   355: dup
    //   356: dup2_x2
    //   357: pop2
    //   358: dup2_x2
    //   359: dup2_x1
    //   360: pop2
    //   361: invokevirtual setCharAt : (IC)V
    //   364: goto -> 165
    //   367: iadd
    //   368: goto -> 115
    //   371: ishr
    //   372: swap
    //   373: iconst_4
    //   374: goto -> 967
    //   377: i2c
    //   378: goto -> 335
    //   381: ishl
    //   382: goto -> 1300
    //   385: ishr
    //   386: swap
    //   387: bipush #13
    //   389: goto -> 381
    //   392: ldc_w 892928583
    //   395: goto -> 491
    //   398: ldc_w 1264952651
    //   401: goto -> 184
    //   404: dup
    //   405: ldc_w 32768
    //   408: goto -> 706
    //   411: pop
    //   412: goto -> 279
    //   415: iconst_0
    //   416: goto -> 1109
    //   419: iconst_0
    //   420: iand
    //   421: goto -> 1304
    //   424: aload_0
    //   425: aload #7
    //   427: aload #5
    //   429: aload #6
    //   431: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   434: goto -> 1201
    //   437: iand
    //   438: goto -> 344
    //   441: iadd
    //   442: goto -> 691
    //   445: swap
    //   446: dup
    //   447: invokevirtual length : ()I
    //   450: swap
    //   451: dup_x2
    //   452: pop
    //   453: goto -> 1217
    //   456: iand
    //   457: bipush #14
    //   459: goto -> 621
    //   462: ldc_w 1482165208
    //   465: goto -> 988
    //   468: ishr
    //   469: swap
    //   470: bipush #10
    //   472: goto -> 555
    //   475: iconst_0
    //   476: goto -> 528
    //   479: sipush #151
    //   482: iadd
    //   483: goto -> 44
    //   486: swap
    //   487: aastore
    //   488: goto -> 1322
    //   491: ixor
    //   492: goto -> 567
    //   495: ixor
    //   496: goto -> 1370
    //   499: dup2
    //   500: goto -> 178
    //   503: dup2
    //   504: invokevirtual charAt : (I)C
    //   507: goto -> 303
    //   510: iconst_4
    //   511: goto -> 324
    //   514: isub
    //   515: goto -> 947
    //   518: iand
    //   519: goto -> 510
    //   522: ldc_w 1990665373
    //   525: goto -> 514
    //   528: ishr
    //   529: swap
    //   530: bipush #16
    //   532: goto -> 210
    //   535: ldc 1598596414
    //   537: goto -> 791
    //   540: aload_0
    //   541: aload #7
    //   543: aload #5
    //   545: aload #6
    //   547: ldc mo
    //   549: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   552: goto -> 1201
    //   555: ishl
    //   556: ior
    //   557: goto -> 293
    //   560: dup
    //   561: ldc_w 49152
    //   564: goto -> 456
    //   567: ldc 2023966260
    //   569: goto -> 1140
    //   572: ldc_w 592218418
    //   575: goto -> 916
    //   578: goto -> 344
    //   581: ldc_w 1428429269
    //   584: goto -> 1384
    //   587: bipush #107
    //   589: iadd
    //   590: goto -> 377
    //   593: dup
    //   594: ifnonnull -> 1201
    //   597: goto -> 231
    //   600: sipush #197
    //   603: ixor
    //   604: goto -> 188
    //   607: iconst_0
    //   608: goto -> 1314
    //   611: ixor
    //   612: goto -> 581
    //   615: ldc_w 65520
    //   618: goto -> 518
    //   621: ishr
    //   622: swap
    //   623: iconst_2
    //   624: goto -> 786
    //   627: lookupswitch default -> 1388, 841758722 -> 218, 1173062515 -> 424, 1736322053 -> 540, 1938086977 -> 1280, 2062773278 -> 218
    //   676: isub
    //   677: goto -> 462
    //   680: ldc_w -2000676863
    //   683: iand
    //   684: goto -> 778
    //   687: iadd
    //   688: goto -> 1277
    //   691: ldc 1189651596
    //   693: goto -> 702
    //   696: ldc_w 1268687171
    //   699: goto -> 169
    //   702: ixor
    //   703: goto -> 831
    //   706: iand
    //   707: bipush #15
    //   709: goto -> 307
    //   712: ishr
    //   713: swap
    //   714: bipush #14
    //   716: goto -> 142
    //   719: ixor
    //   720: goto -> 445
    //   723: i2c
    //   724: goto -> 1329
    //   727: isub
    //   728: goto -> 486
    //   731: ldc_w 1802024523
    //   734: goto -> 289
    //   737: iadd
    //   738: goto -> 760
    //   741: ishr
    //   742: swap
    //   743: bipush #10
    //   745: goto -> 120
    //   748: iadd
    //   749: goto -> 1076
    //   752: pop
    //   753: goto -> 1003
    //   756: iadd
    //   757: goto -> 961
    //   760: ldc_w 417809925
    //   763: goto -> 441
    //   766: ldc_w 6829144
    //   769: goto -> 214
    //   772: bipush #104
    //   774: ixor
    //   775: goto -> 805
    //   778: iadd
    //   779: goto -> 578
    //   782: ior
    //   783: goto -> 1187
    //   786: ishl
    //   787: ior
    //   788: goto -> 1048
    //   791: iadd
    //   792: goto -> 572
    //   795: ldc_w 1991447262
    //   798: goto -> 1144
    //   801: pop
    //   802: goto -> 50
    //   805: dup
    //   806: ldc 65472
    //   808: goto -> 1211
    //   811: sipush #217
    //   814: goto -> 1310
    //   817: ldc_w 1373066885
    //   820: goto -> 1318
    //   823: getstatic mo.gry : [Ljava/lang/invoke/MethodHandle;
    //   826: iload #10
    //   828: goto -> 696
    //   831: ldc_w 1428429269
    //   834: goto -> 1221
    //   837: ldc_w 531133851
    //   840: goto -> 1347
    //   843: ixor
    //   844: goto -> 1181
    //   847: iand
    //   848: bipush #6
    //   850: goto -> 867
    //   853: dup
    //   854: ldc 65472
    //   856: goto -> 847
    //   859: i2c
    //   860: goto -> 355
    //   863: iadd
    //   864: goto -> 837
    //   867: ishr
    //   868: swap
    //   869: bipush #10
    //   871: goto -> 147
    //   874: bipush #90
    //   876: ixor
    //   877: goto -> 1113
    //   880: dup
    //   881: ldc 65472
    //   883: goto -> 972
    //   886: sipush #212
    //   889: ixor
    //   890: goto -> 479
    //   893: sipush #241
    //   896: ixor
    //   897: goto -> 880
    //   900: ishl
    //   901: ior
    //   902: goto -> 886
    //   905: iand
    //   906: bipush #13
    //   908: goto -> 982
    //   911: ishl
    //   912: ior
    //   913: goto -> 587
    //   916: iadd
    //   917: goto -> 392
    //   920: pop2
    //   921: invokevirtual toString : ()Ljava/lang/String;
    //   924: astore #5
    //   926: aload_3
    //   927: iconst_2
    //   928: aaload
    //   929: checkcast java/lang/String
    //   932: new java/lang/StringBuilder
    //   935: dup
    //   936: dup2_x1
    //   937: pop2
    //   938: invokespecial <init> : (Ljava/lang/String;)V
    //   941: ldc_w 1421587538
    //   944: goto -> 817
    //   947: ldc_w 1509285965
    //   950: goto -> 863
    //   953: dup
    //   954: goto -> 130
    //   957: isub
    //   958: goto -> 339
    //   961: ldc_w 892928583
    //   964: goto -> 1197
    //   967: ishl
    //   968: ior
    //   969: goto -> 853
    //   972: iand
    //   973: bipush #6
    //   975: goto -> 468
    //   978: ixor
    //   979: goto -> 16
    //   982: ishr
    //   983: swap
    //   984: iconst_3
    //   985: goto -> 152
    //   988: ixor
    //   989: goto -> 522
    //   992: dup2_x2
    //   993: pop2
    //   994: dup2_x2
    //   995: dup2_x1
    //   996: pop2
    //   997: invokevirtual setCharAt : (IC)V
    //   1000: goto -> 752
    //   1003: ldc_w 892789994
    //   1006: goto -> 1365
    //   1009: ldc_w 1268687171
    //   1012: goto -> 1120
    //   1015: ldc_w 1802024523
    //   1018: goto -> 727
    //   1021: iadd
    //   1022: goto -> 607
    //   1025: if_icmpge -> 81
    //   1028: goto -> 1273
    //   1031: ldc_w 517288262
    //   1034: goto -> 782
    //   1037: goto -> 445
    //   1040: ixor
    //   1041: goto -> 687
    //   1044: iadd
    //   1045: goto -> 205
    //   1048: bipush #16
    //   1050: ixor
    //   1051: goto -> 859
    //   1054: iconst_3
    //   1055: goto -> 385
    //   1058: iand
    //   1059: goto -> 1054
    //   1062: ldc_w 1246140548
    //   1065: goto -> 1380
    //   1068: iand
    //   1069: iconst_3
    //   1070: goto -> 20
    //   1073: goto -> 67
    //   1076: ldc_w 417809925
    //   1079: goto -> 1357
    //   1082: bipush #20
    //   1084: iadd
    //   1085: goto -> 12
    //   1088: ishr
    //   1089: swap
    //   1090: bipush #10
    //   1092: goto -> 1129
    //   1095: aaload
    //   1096: goto -> 593
    //   1099: ldc_w 336870230
    //   1102: goto -> 1021
    //   1105: ixor
    //   1106: goto -> 1351
    //   1109: ior
    //   1110: goto -> 1229
    //   1113: dup
    //   1114: ldc_w 61440
    //   1117: goto -> 32
    //   1120: isub
    //   1121: goto -> 535
    //   1124: ldc 65528
    //   1126: goto -> 1058
    //   1129: ishl
    //   1130: ior
    //   1131: goto -> 38
    //   1134: ldc_w 592218418
    //   1137: goto -> 756
    //   1140: isub
    //   1141: goto -> 235
    //   1144: ldc_w 778093789
    //   1147: iand
    //   1148: goto -> 1291
    //   1151: swap
    //   1152: iconst_0
    //   1153: ishl
    //   1154: ior
    //   1155: goto -> 874
    //   1158: ldc_w -908244223
    //   1161: iand
    //   1162: goto -> 1361
    //   1165: bipush #12
    //   1167: goto -> 495
    //   1170: swap
    //   1171: dup
    //   1172: invokevirtual length : ()I
    //   1175: swap
    //   1176: dup_x2
    //   1177: pop
    //   1178: goto -> 499
    //   1181: ldc_w 1196937749
    //   1184: goto -> 244
    //   1187: ldc_w -16911521
    //   1190: goto -> 1040
    //   1193: dup
    //   1194: goto -> 1246
    //   1197: ixor
    //   1198: goto -> 173
    //   1201: dup
    //   1202: getstatic mo.gry : [Ljava/lang/invoke/MethodHandle;
    //   1205: swap
    //   1206: iload #10
    //   1208: goto -> 1009
    //   1211: iand
    //   1212: bipush #6
    //   1214: goto -> 741
    //   1217: dup2
    //   1218: goto -> 1235
    //   1221: isub
    //   1222: goto -> 731
    //   1225: iadd
    //   1226: goto -> 1134
    //   1229: ldc_w 671158444
    //   1232: goto -> 437
    //   1235: if_icmpge -> 1253
    //   1238: goto -> 299
    //   1241: bipush #42
    //   1243: goto -> 157
    //   1246: ldc_w -106562208
    //   1249: iushr
    //   1250: goto -> 978
    //   1253: pop2
    //   1254: invokevirtual toString : ()Ljava/lang/String;
    //   1257: iconst_0
    //   1258: ldc mo
    //   1260: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1263: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1266: astore #7
    //   1268: iload #4
    //   1270: goto -> 1374
    //   1273: pop
    //   1274: goto -> 503
    //   1277: goto -> 1170
    //   1280: aload_0
    //   1281: aload #7
    //   1283: aload #6
    //   1285: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1288: goto -> 1201
    //   1291: iconst_1
    //   1292: ior
    //   1293: goto -> 1158
    //   1296: iand
    //   1297: goto -> 475
    //   1300: ior
    //   1301: goto -> 811
    //   1304: bipush #16
    //   1306: ishr
    //   1307: goto -> 1151
    //   1310: ixor
    //   1311: goto -> 723
    //   1314: ior
    //   1315: goto -> 766
    //   1318: ishl
    //   1319: goto -> 415
    //   1322: aload_2
    //   1323: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1326: goto -> 195
    //   1329: dup
    //   1330: dup2_x2
    //   1331: pop2
    //   1332: dup2_x2
    //   1333: dup2_x1
    //   1334: pop2
    //   1335: invokevirtual setCharAt : (IC)V
    //   1338: goto -> 411
    //   1341: sipush #191
    //   1344: goto -> 1105
    //   1347: isub
    //   1348: goto -> 125
    //   1351: sipush #129
    //   1354: goto -> 367
    //   1357: iadd
    //   1358: goto -> 27
    //   1361: iadd
    //   1362: goto -> 1037
    //   1365: dup
    //   1366: ior
    //   1367: goto -> 3
    //   1370: dup
    //   1371: goto -> 1124
    //   1374: ldc_w 627839738
    //   1377: goto -> 1044
    //   1380: ixor
    //   1381: goto -> 627
    //   1384: isub
    //   1385: goto -> 1015
    //   1388: new java/lang/UnsupportedOperationException
    //   1391: dup
    //   1392: ldc_w 'Unsupported handle type!'
    //   1395: invokespecial <init> : (Ljava/lang/String;)V
    //   1398: athrow
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 710
    //   3: ishr
    //   4: swap
    //   5: bipush #11
    //   7: goto -> 28
    //   10: isub
    //   11: goto -> 1341
    //   14: swap
    //   15: bipush #10
    //   17: ishl
    //   18: goto -> 642
    //   21: goto -> 1012
    //   24: pop
    //   25: goto -> 814
    //   28: ishl
    //   29: ior
    //   30: goto -> 959
    //   33: ishl
    //   34: goto -> 836
    //   37: iadd
    //   38: goto -> 1359
    //   41: aload_2
    //   42: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   45: goto -> 575
    //   48: dup
    //   49: goto -> 513
    //   52: ldc_w 65408
    //   55: goto -> 904
    //   58: ixor
    //   59: goto -> 451
    //   62: bipush #82
    //   64: isub
    //   65: goto -> 429
    //   68: dup
    //   69: ldc_w 61440
    //   72: goto -> 1382
    //   75: bipush #95
    //   77: goto -> 1290
    //   80: sipush #196
    //   83: goto -> 677
    //   86: ldc_w 449201801
    //   89: goto -> 211
    //   92: ishr
    //   93: swap
    //   94: bipush #6
    //   96: goto -> 33
    //   99: ixor
    //   100: goto -> 939
    //   103: iadd
    //   104: goto -> 86
    //   107: isub
    //   108: goto -> 1170
    //   111: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   114: goto -> 1121
    //   117: ldc_w -1604839013
    //   120: goto -> 1008
    //   123: ldc_w 618500823
    //   126: goto -> 846
    //   129: dup
    //   130: goto -> 502
    //   133: pop
    //   134: goto -> 1346
    //   137: bipush #112
    //   139: goto -> 441
    //   142: ldc_w -756790313
    //   145: goto -> 1236
    //   148: ishl
    //   149: goto -> 455
    //   152: ishl
    //   153: ior
    //   154: goto -> 981
    //   157: ldc 65472
    //   159: iand
    //   160: goto -> 445
    //   163: ixor
    //   164: goto -> 413
    //   167: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   170: goto -> 1121
    //   173: aload_3
    //   174: iconst_0
    //   175: aaload
    //   176: checkcast java/lang/Integer
    //   179: invokevirtual intValue : ()I
    //   182: istore #4
    //   184: aload_3
    //   185: iconst_1
    //   186: aaload
    //   187: checkcast java/lang/String
    //   190: new java/lang/StringBuilder
    //   193: dup
    //   194: dup2_x1
    //   195: pop2
    //   196: invokespecial <init> : (Ljava/lang/String;)V
    //   199: ldc_w 1322383533
    //   202: goto -> 117
    //   205: ldc_w 1699421016
    //   208: goto -> 1108
    //   211: iadd
    //   212: goto -> 1312
    //   215: sipush #236
    //   218: goto -> 667
    //   221: ldc_w 1781252556
    //   224: goto -> 908
    //   227: ixor
    //   228: goto -> 1265
    //   231: ldc_w 780196145
    //   234: goto -> 298
    //   237: pop
    //   238: goto -> 1218
    //   241: iand
    //   242: goto -> 1012
    //   245: bipush #7
    //   247: goto -> 309
    //   250: ishr
    //   251: swap
    //   252: bipush #13
    //   254: goto -> 350
    //   257: pop2
    //   258: invokevirtual toString : ()Ljava/lang/String;
    //   261: astore #5
    //   263: aload_3
    //   264: iconst_2
    //   265: aaload
    //   266: checkcast java/lang/String
    //   269: new java/lang/StringBuilder
    //   272: dup
    //   273: dup2_x1
    //   274: pop2
    //   275: invokespecial <init> : (Ljava/lang/String;)V
    //   278: ldc_w -2124100421
    //   281: goto -> 344
    //   284: iadd
    //   285: goto -> 879
    //   288: iadd
    //   289: goto -> 1394
    //   292: ldc_w 1196533220
    //   295: goto -> 284
    //   298: iadd
    //   299: goto -> 744
    //   302: ldc_w 2089360597
    //   305: iushr
    //   306: goto -> 966
    //   309: ishr
    //   310: swap
    //   311: bipush #9
    //   313: goto -> 988
    //   316: i2c
    //   317: goto -> 797
    //   320: isub
    //   321: goto -> 1084
    //   324: ixor
    //   325: goto -> 885
    //   328: ishr
    //   329: swap
    //   330: iconst_1
    //   331: goto -> 152
    //   334: bipush #37
    //   336: goto -> 793
    //   339: iand
    //   340: iconst_5
    //   341: goto -> 3
    //   344: ldc_w 1752392237
    //   347: goto -> 973
    //   350: ishl
    //   351: goto -> 1257
    //   354: ldc_w 32768
    //   357: goto -> 721
    //   360: ldc_w 1599657259
    //   363: goto -> 890
    //   366: ldc 65528
    //   368: goto -> 681
    //   371: ishr
    //   372: swap
    //   373: bipush #13
    //   375: goto -> 646
    //   378: ishr
    //   379: swap
    //   380: iconst_4
    //   381: goto -> 1371
    //   384: new java/lang/UnsupportedOperationException
    //   387: dup
    //   388: ldc_w 'Unsupported handle type!'
    //   391: invokespecial <init> : (Ljava/lang/String;)V
    //   394: athrow
    //   395: i2c
    //   396: goto -> 691
    //   399: iadd
    //   400: goto -> 486
    //   403: dup
    //   404: ldc 65528
    //   406: goto -> 1112
    //   409: pop
    //   410: goto -> 1038
    //   413: ldc_w 1909858216
    //   416: goto -> 522
    //   419: dup
    //   420: goto -> 1298
    //   423: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   426: goto -> 1121
    //   429: dup
    //   430: goto -> 52
    //   433: isub
    //   434: goto -> 595
    //   437: ixor
    //   438: goto -> 840
    //   441: iadd
    //   442: goto -> 1149
    //   445: bipush #6
    //   447: ishr
    //   448: goto -> 14
    //   451: dup
    //   452: goto -> 354
    //   455: ior
    //   456: goto -> 809
    //   459: iadd
    //   460: goto -> 526
    //   463: dup
    //   464: ifnonnull -> 1121
    //   467: goto -> 133
    //   470: iconst_3
    //   471: goto -> 250
    //   474: aaload
    //   475: goto -> 463
    //   478: iand
    //   479: goto -> 740
    //   482: pop
    //   483: goto -> 925
    //   486: iconst_1
    //   487: goto -> 10
    //   490: ixor
    //   491: goto -> 655
    //   494: ior
    //   495: goto -> 1328
    //   498: ixor
    //   499: goto -> 221
    //   502: dup2_x2
    //   503: pop2
    //   504: dup2_x2
    //   505: dup2_x1
    //   506: pop2
    //   507: invokevirtual setCharAt : (IC)V
    //   510: goto -> 24
    //   513: dup
    //   514: goto -> 606
    //   517: bipush #10
    //   519: goto -> 92
    //   522: ixor
    //   523: goto -> 205
    //   526: bipush #40
    //   528: goto -> 490
    //   531: getstatic mo.gry : [Ljava/lang/invoke/MethodHandle;
    //   534: iload #10
    //   536: goto -> 292
    //   539: pop2
    //   540: invokevirtual toString : ()Ljava/lang/String;
    //   543: iconst_0
    //   544: ldc mo
    //   546: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   549: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   552: astore #6
    //   554: aload_3
    //   555: iconst_3
    //   556: aaload
    //   557: checkcast java/lang/String
    //   560: new java/lang/StringBuilder
    //   563: dup
    //   564: dup2_x1
    //   565: pop2
    //   566: invokespecial <init> : (Ljava/lang/String;)V
    //   569: ldc_w -1246679336
    //   572: goto -> 142
    //   575: astore_0
    //   576: new java/lang/invoke/MutableCallSite
    //   579: dup
    //   580: aload_0
    //   581: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   584: areturn
    //   585: iand
    //   586: goto -> 912
    //   589: ldc_w 156476464
    //   592: goto -> 498
    //   595: dup
    //   596: goto -> 366
    //   599: sipush #168
    //   602: iadd
    //   603: goto -> 703
    //   606: isub
    //   607: goto -> 478
    //   610: sipush #167
    //   613: isub
    //   614: goto -> 1031
    //   617: ishl
    //   618: ior
    //   619: goto -> 68
    //   622: if_icmpge -> 539
    //   625: goto -> 237
    //   628: ldc_w -292953802
    //   631: goto -> 99
    //   634: dup2
    //   635: goto -> 622
    //   638: iand
    //   639: goto -> 1225
    //   642: ior
    //   643: goto -> 137
    //   646: ishl
    //   647: ior
    //   648: goto -> 1244
    //   651: isub
    //   652: goto -> 1365
    //   655: sipush #171
    //   658: goto -> 1135
    //   661: iand
    //   662: bipush #15
    //   664: goto -> 328
    //   667: iadd
    //   668: goto -> 395
    //   671: ldc_w 268566528
    //   674: goto -> 241
    //   677: iadd
    //   678: goto -> 75
    //   681: iand
    //   682: goto -> 470
    //   685: ldc_w 64512
    //   688: goto -> 1294
    //   691: dup
    //   692: dup2_x2
    //   693: pop2
    //   694: dup2_x2
    //   695: dup2_x1
    //   696: pop2
    //   697: invokevirtual setCharAt : (IC)V
    //   700: goto -> 992
    //   703: sipush #167
    //   706: ixor
    //   707: goto -> 403
    //   710: goto -> 764
    //   713: iadd
    //   714: goto -> 1074
    //   717: iadd
    //   718: goto -> 781
    //   721: iand
    //   722: goto -> 954
    //   725: iconst_0
    //   726: goto -> 494
    //   729: dup2
    //   730: invokevirtual charAt : (I)C
    //   733: goto -> 62
    //   736: dup2
    //   737: goto -> 826
    //   740: iconst_1
    //   741: goto -> 1023
    //   744: ldc_w 1764106695
    //   747: goto -> 37
    //   750: ldc_w 1847456759
    //   753: goto -> 651
    //   756: pop
    //   757: goto -> 729
    //   760: iadd
    //   761: goto -> 1275
    //   764: iconst_0
    //   765: istore #11
    //   767: aload_3
    //   768: iconst_4
    //   769: aaload
    //   770: checkcast java/lang/Integer
    //   773: invokevirtual intValue : ()I
    //   776: istore #10
    //   778: goto -> 531
    //   781: ldc_w 449201801
    //   784: goto -> 977
    //   787: nop
    //   788: nop
    //   789: nop
    //   790: nop
    //   791: nop
    //   792: athrow
    //   793: isub
    //   794: goto -> 1281
    //   797: dup
    //   798: dup2_x2
    //   799: pop2
    //   800: dup2_x2
    //   801: dup2_x1
    //   802: pop2
    //   803: invokevirtual setCharAt : (IC)V
    //   806: goto -> 409
    //   809: bipush #45
    //   811: goto -> 459
    //   814: ldc_w -1830732713
    //   817: goto -> 360
    //   820: ishr
    //   821: swap
    //   822: iconst_5
    //   823: goto -> 148
    //   826: if_icmpge -> 850
    //   829: goto -> 756
    //   832: iadd
    //   833: goto -> 21
    //   836: ior
    //   837: goto -> 334
    //   840: ldc_w 916924992
    //   843: goto -> 1349
    //   846: isub
    //   847: goto -> 1322
    //   850: pop2
    //   851: invokevirtual toString : ()Ljava/lang/String;
    //   854: ldc mo
    //   856: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   859: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   862: invokevirtual returnType : ()Ljava/lang/Class;
    //   865: astore #7
    //   867: aload_0
    //   868: aload #6
    //   870: aload #5
    //   872: aload #7
    //   874: iload #4
    //   876: goto -> 589
    //   879: ldc_w 667457393
    //   882: goto -> 713
    //   885: swap
    //   886: aastore
    //   887: goto -> 41
    //   890: ishr
    //   891: goto -> 898
    //   894: ior
    //   895: goto -> 1053
    //   898: ldc_w -893914
    //   901: goto -> 1304
    //   904: iand
    //   905: goto -> 245
    //   908: ixor
    //   909: goto -> 123
    //   912: bipush #11
    //   914: goto -> 820
    //   917: i2c
    //   918: goto -> 129
    //   921: iadd
    //   922: goto -> 1212
    //   925: dup2
    //   926: invokevirtual charAt : (I)C
    //   929: goto -> 1163
    //   932: ishr
    //   933: swap
    //   934: bipush #9
    //   936: goto -> 617
    //   939: swap
    //   940: dup
    //   941: invokevirtual length : ()I
    //   944: swap
    //   945: dup_x2
    //   946: pop
    //   947: goto -> 1308
    //   950: isub
    //   951: goto -> 1143
    //   954: bipush #15
    //   956: goto -> 1353
    //   959: sipush #160
    //   962: isub
    //   963: goto -> 316
    //   966: sipush #405
    //   969: ixor
    //   970: goto -> 832
    //   973: iadd
    //   974: goto -> 1117
    //   977: iadd
    //   978: goto -> 231
    //   981: dup
    //   982: ldc_w 65504
    //   985: goto -> 339
    //   988: ishl
    //   989: goto -> 1240
    //   992: pop
    //   993: goto -> 1044
    //   996: ldc_w 1196533220
    //   999: goto -> 1027
    //   1002: if_icmpge -> 257
    //   1005: goto -> 482
    //   1008: ixor
    //   1009: goto -> 628
    //   1012: swap
    //   1013: dup
    //   1014: invokevirtual length : ()I
    //   1017: swap
    //   1018: dup_x2
    //   1019: pop
    //   1020: goto -> 634
    //   1023: ixor
    //   1024: goto -> 1139
    //   1027: iadd
    //   1028: goto -> 1388
    //   1031: dup
    //   1032: ldc_w 65408
    //   1035: goto -> 1129
    //   1038: ldc_w 848861388
    //   1041: goto -> 302
    //   1044: ldc_w 1248471297
    //   1047: goto -> 48
    //   1050: goto -> 1225
    //   1053: bipush #34
    //   1055: goto -> 1090
    //   1058: ldc_w 1460881482
    //   1061: goto -> 950
    //   1064: ior
    //   1065: goto -> 671
    //   1068: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1071: goto -> 1121
    //   1074: ldc_w 1853050763
    //   1077: goto -> 437
    //   1080: ishl
    //   1081: goto -> 894
    //   1084: ldc_w 412361716
    //   1087: goto -> 107
    //   1090: iadd
    //   1091: goto -> 215
    //   1094: goto -> 939
    //   1097: bipush #122
    //   1099: goto -> 399
    //   1102: ldc_w 1853050763
    //   1105: goto -> 227
    //   1108: isub
    //   1109: goto -> 1058
    //   1112: iand
    //   1113: iconst_3
    //   1114: goto -> 371
    //   1117: iconst_0
    //   1118: goto -> 1064
    //   1121: iload #11
    //   1123: ifeq -> 1153
    //   1126: goto -> 1167
    //   1129: iand
    //   1130: bipush #7
    //   1132: goto -> 932
    //   1135: iadd
    //   1136: goto -> 917
    //   1139: iadd
    //   1140: goto -> 1050
    //   1143: ldc_w 811340825
    //   1146: goto -> 1261
    //   1149: dup
    //   1150: goto -> 685
    //   1153: dup
    //   1154: getstatic mo.gry : [Ljava/lang/invoke/MethodHandle;
    //   1157: swap
    //   1158: iload #10
    //   1160: goto -> 996
    //   1163: dup
    //   1164: goto -> 157
    //   1167: goto -> 41
    //   1170: lookupswitch default -> 384, 16271985 -> 167, 241745253 -> 111, 902884519 -> 423, 1592795693 -> 1068
    //   1212: ldc_w 1764106695
    //   1215: goto -> 760
    //   1218: dup2
    //   1219: invokevirtual charAt : (I)C
    //   1222: goto -> 599
    //   1225: swap
    //   1226: dup
    //   1227: invokevirtual length : ()I
    //   1230: swap
    //   1231: dup_x2
    //   1232: pop
    //   1233: goto -> 736
    //   1236: isub
    //   1237: goto -> 725
    //   1240: ior
    //   1241: goto -> 80
    //   1244: sipush #161
    //   1247: isub
    //   1248: goto -> 610
    //   1251: ldc_w 354218113
    //   1254: goto -> 717
    //   1257: ior
    //   1258: goto -> 419
    //   1261: iadd
    //   1262: goto -> 1376
    //   1265: ldc_w 916924992
    //   1268: goto -> 288
    //   1271: iadd
    //   1272: goto -> 1102
    //   1275: ldc_w 849504687
    //   1278: goto -> 1286
    //   1281: bipush #12
    //   1283: goto -> 433
    //   1286: ixor
    //   1287: goto -> 474
    //   1290: iadd
    //   1291: goto -> 1097
    //   1294: iand
    //   1295: goto -> 517
    //   1298: ldc_w 63488
    //   1301: goto -> 585
    //   1304: ixor
    //   1305: goto -> 1400
    //   1308: dup2
    //   1309: goto -> 1002
    //   1312: ldc_w 780196145
    //   1315: goto -> 921
    //   1318: isub
    //   1319: goto -> 1251
    //   1322: ldc_w 1001994879
    //   1325: goto -> 163
    //   1328: ldc_w 154146836
    //   1331: goto -> 638
    //   1334: dup
    //   1335: ldc_w 32768
    //   1338: goto -> 661
    //   1341: bipush #104
    //   1343: goto -> 58
    //   1346: goto -> 173
    //   1349: iadd
    //   1350: goto -> 750
    //   1353: ishr
    //   1354: swap
    //   1355: iconst_1
    //   1356: goto -> 1080
    //   1359: ldc_w 849504687
    //   1362: goto -> 324
    //   1365: ldc_w 354218113
    //   1368: goto -> 103
    //   1371: ishl
    //   1372: ior
    //   1373: goto -> 1334
    //   1376: ldc_w 784973957
    //   1379: goto -> 320
    //   1382: iand
    //   1383: bipush #12
    //   1385: goto -> 378
    //   1388: ldc_w 667457393
    //   1391: goto -> 1271
    //   1394: ldc_w 1847456759
    //   1397: goto -> 1318
    //   1400: iadd
    //   1401: goto -> 1094
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\mo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */