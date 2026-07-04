import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.regex.Pattern;
import net.minecraft.class_1707;
import net.minecraft.class_1792;
import net.minecraft.class_1799;

public class vb extends usf {
  public static Pattern lbz;
  
  public mo hi;
  
  public dc iv;
  
  public dc iub;
  
  public dc jk;
  
  public dc lv;
  
  public kq rcc;
  
  public kq nue;
  
  public gr aql;
  
  public dc fdm;
  
  public gr jc;
  
  public int hb;
  
  public int nyn;
  
  public boolean ax;
  
  public boolean hn;
  
  public boolean su;
  
  public boolean nh;
  
  public boolean sk;
  
  public int yo;
  
  public static final MethodHandle[] xdc;
  
  public vb() {
    // Byte code:
    //   0: goto -> 612
    //   3: ldc 1728630867
    //   5: ldc -394547254
    //   7: iushr
    //   8: ldc -1085260002
    //   10: ixor
    //   11: istore_1
    //   12: goto -> 2865
    //   15: ldc -304811896
    //   17: ldc 1945088249
    //   19: iadd
    //   20: ldc 1148923781
    //   22: ixor
    //   23: istore_1
    //   24: goto -> 2865
    //   27: pop2
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   33: iconst_1
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   39: checkcast gr
    //   42: ldc 1586261746
    //   44: dup
    //   45: dup2
    //   46: ishl
    //   47: iadd
    //   48: ishr
    //   49: iconst_0
    //   50: ior
    //   51: ldc 1631797260
    //   53: iand
    //   54: ldc '↉ꆏ膏ꆎ↍膏↎憍↍膎膎←ƅ憍膎ꆍ↍䆏ƅ憏Ə↍솎ꆍ䆏ƅƎꆍ솎ƅ↎膏ƅ䆏ꆍ↍憍Ǝꆍ憏ƅ膏Ǝ䆏ꆍ憏Ǝ膎膍'
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   61: checkcast java/lang/StringBuilder
    //   64: goto -> 3452
    //   67: swap
    //   68: ldc 1159285700
    //   70: ldc -493886156
    //   72: ishr
    //   73: bipush #12
    //   75: ior
    //   76: ldc 943113103
    //   78: iand
    //   79: dup2
    //   80: if_icmpge -> 852
    //   83: pop
    //   84: dup2
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   90: bipush #125
    //   92: iadd
    //   93: sipush #149
    //   96: iadd
    //   97: sipush #154
    //   100: isub
    //   101: sipush #250
    //   104: iadd
    //   105: dup
    //   106: ldc 65534
    //   108: iand
    //   109: iconst_1
    //   110: ishr
    //   111: swap
    //   112: bipush #15
    //   114: ishl
    //   115: ior
    //   116: i2c
    //   117: dup
    //   118: dup2_x2
    //   119: pop2
    //   120: dup2_x2
    //   121: dup2_x1
    //   122: pop2
    //   123: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   128: pop
    //   129: ldc -1541831109
    //   131: ldc -1463621073
    //   133: iand
    //   134: iconst_0
    //   135: ior
    //   136: ldc 1121723585
    //   138: iand
    //   139: iadd
    //   140: swap
    //   141: goto -> 67
    //   144: pop2
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   155: putfield jk : Ldc;
    //   158: aload_0
    //   159: ldc -1326350215
    //   161: dup
    //   162: ldc 63363324
    //   164: iand
    //   165: imul
    //   166: ldc 204519608
    //   168: ixor
    //   169: ldc '螀蜀莀褀贀'
    //   171: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   176: checkcast java/lang/StringBuilder
    //   179: goto -> 2085
    //   182: pop2
    //   183: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   193: putfield aql : Lgr;
    //   196: aload_0
    //   197: ldc 499382972
    //   199: ldc -1911924118
    //   201: imul
    //   202: ldc 1285810648
    //   204: ixor
    //   205: ldc 'ｧｐｙｅﺶ＄ｨ｜ﺶｙﺷ｜ｓｐｘ'
    //   207: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   212: checkcast java/lang/StringBuilder
    //   215: goto -> 894
    //   218: swap
    //   219: ldc -60102824
    //   221: ldc 1073896727
    //   223: imul
    //   224: ldc 1381351651
    //   226: ixor
    //   227: dup2
    //   228: if_icmpge -> 3138
    //   231: pop
    //   232: dup2
    //   233: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   238: bipush #90
    //   240: iadd
    //   241: dup
    //   242: ldc 65528
    //   244: iand
    //   245: iconst_3
    //   246: ishr
    //   247: swap
    //   248: bipush #13
    //   250: ishl
    //   251: ior
    //   252: sipush #136
    //   255: iadd
    //   256: bipush #10
    //   258: iadd
    //   259: sipush #242
    //   262: ixor
    //   263: i2c
    //   264: dup
    //   265: dup2_x2
    //   266: pop2
    //   267: dup2_x2
    //   268: dup2_x1
    //   269: pop2
    //   270: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   275: pop
    //   276: ldc -1328573743
    //   278: ldc -329547617
    //   280: iushr
    //   281: iconst_0
    //   282: ixor
    //   283: iadd
    //   284: swap
    //   285: goto -> 218
    //   288: swap
    //   289: ldc -1080769711
    //   291: ldc -429807107
    //   293: iand
    //   294: bipush #33
    //   296: ior
    //   297: ldc 1076171811
    //   299: iand
    //   300: dup2
    //   301: if_icmpge -> 2347
    //   304: pop
    //   305: dup2
    //   306: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   311: bipush #43
    //   313: isub
    //   314: dup
    //   315: ldc 65504
    //   317: iand
    //   318: iconst_5
    //   319: ishr
    //   320: swap
    //   321: bipush #11
    //   323: ishl
    //   324: ior
    //   325: dup
    //   326: ldc 65535
    //   328: iand
    //   329: iconst_0
    //   330: ishr
    //   331: swap
    //   332: bipush #16
    //   334: ishl
    //   335: ior
    //   336: dup
    //   337: ldc 57344
    //   339: iand
    //   340: bipush #13
    //   342: ishr
    //   343: swap
    //   344: iconst_3
    //   345: ishl
    //   346: ior
    //   347: bipush #55
    //   349: ixor
    //   350: i2c
    //   351: dup
    //   352: dup2_x2
    //   353: pop2
    //   354: dup2_x2
    //   355: dup2_x1
    //   356: pop2
    //   357: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   362: pop
    //   363: ldc -2004470360
    //   365: ldc 840469171
    //   367: swap
    //   368: ishl
    //   369: ldc 411742977
    //   371: ixor
    //   372: iadd
    //   373: swap
    //   374: goto -> 1250
    //   377: pop2
    //   378: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   383: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   388: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   393: checkcast mo
    //   396: putfield hi : Lmo;
    //   399: aload_0
    //   400: ldc 1715876957
    //   402: ldc 950454143
    //   404: iand
    //   405: iconst_0
    //   406: ior
    //   407: ldc -649051774
    //   409: iand
    //   410: ldc '¯¬­]¢©¶'
    //   412: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   417: checkcast java/lang/StringBuilder
    //   420: goto -> 1383
    //   423: ldc -802978516
    //   425: ldc 1205041968
    //   427: iushr
    //   428: ldc -1310644908
    //   430: ior
    //   431: ldc -201464484
    //   433: iand
    //   434: istore_1
    //   435: goto -> 2505
    //   438: swap
    //   439: ldc -1066906698
    //   441: ldc 1172369202
    //   443: ishr
    //   444: sipush #-4080
    //   447: ixor
    //   448: dup2
    //   449: if_icmpge -> 2580
    //   452: pop
    //   453: dup2
    //   454: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   459: bipush #76
    //   461: ixor
    //   462: sipush #246
    //   465: ixor
    //   466: sipush #148
    //   469: isub
    //   470: dup
    //   471: ldc 49152
    //   473: iand
    //   474: bipush #14
    //   476: ishr
    //   477: swap
    //   478: iconst_2
    //   479: ishl
    //   480: ior
    //   481: sipush #226
    //   484: ixor
    //   485: i2c
    //   486: dup
    //   487: dup2_x2
    //   488: pop2
    //   489: dup2_x2
    //   490: dup2_x1
    //   491: pop2
    //   492: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   497: pop
    //   498: ldc -1008645406
    //   500: ldc 255583623
    //   502: imul
    //   503: iconst_1
    //   504: ior
    //   505: ldc 739706961
    //   507: iand
    //   508: iadd
    //   509: swap
    //   510: goto -> 438
    //   513: ldc 1002343061
    //   515: dup
    //   516: ior
    //   517: ldc -1191660663
    //   519: ixor
    //   520: istore_1
    //   521: goto -> 2505
    //   524: swap
    //   525: ldc -164133634
    //   527: ldc -856029681
    //   529: isub
    //   530: bipush #17
    //   532: ior
    //   533: ldc -1073610479
    //   535: iand
    //   536: dup2
    //   537: if_icmpge -> 3289
    //   540: pop
    //   541: dup2
    //   542: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   547: dup
    //   548: ldc 63488
    //   550: iand
    //   551: bipush #11
    //   553: ishr
    //   554: swap
    //   555: iconst_5
    //   556: ishl
    //   557: ior
    //   558: sipush #191
    //   561: ixor
    //   562: dup
    //   563: ldc 49152
    //   565: iand
    //   566: bipush #14
    //   568: ishr
    //   569: swap
    //   570: iconst_2
    //   571: ishl
    //   572: ior
    //   573: sipush #239
    //   576: isub
    //   577: dup
    //   578: ldc 32768
    //   580: iand
    //   581: bipush #15
    //   583: ishr
    //   584: swap
    //   585: iconst_1
    //   586: ishl
    //   587: ior
    //   588: i2c
    //   589: dup
    //   590: dup2_x2
    //   591: pop2
    //   592: dup2_x2
    //   593: dup2_x1
    //   594: pop2
    //   595: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   600: pop
    //   601: ldc -888189636
    //   603: dup
    //   604: isub
    //   605: iconst_1
    //   606: ixor
    //   607: iadd
    //   608: swap
    //   609: goto -> 524
    //   612: ldc 1069138019
    //   614: istore_1
    //   615: goto -> 3331
    //   618: iload_1
    //   619: ldc 91888150
    //   621: isub
    //   622: ldc 344547982
    //   624: iadd
    //   625: ldc 1193989404
    //   627: iadd
    //   628: ldc 1893572478
    //   630: ixor
    //   631: ldc 973406290
    //   633: iadd
    //   634: ldc 232813517
    //   636: isub
    //   637: lookupswitch default -> 2402, -391898400 -> 2402, 1653017496 -> 288
    //   664: swap
    //   665: ldc 2043380570
    //   667: ldc -165982920
    //   669: dup2
    //   670: iushr
    //   671: iand
    //   672: iadd
    //   673: bipush #44
    //   675: ior
    //   676: ldc 68442236
    //   678: iand
    //   679: dup2
    //   680: if_icmpge -> 2000
    //   683: pop
    //   684: dup2
    //   685: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   690: sipush #212
    //   693: iadd
    //   694: dup
    //   695: ldc 65532
    //   697: iand
    //   698: iconst_2
    //   699: ishr
    //   700: swap
    //   701: bipush #14
    //   703: ishl
    //   704: ior
    //   705: bipush #95
    //   707: isub
    //   708: sipush #172
    //   711: isub
    //   712: dup
    //   713: ldc 65024
    //   715: iand
    //   716: bipush #9
    //   718: ishr
    //   719: swap
    //   720: bipush #7
    //   722: ishl
    //   723: ior
    //   724: i2c
    //   725: dup
    //   726: dup2_x2
    //   727: pop2
    //   728: dup2_x2
    //   729: dup2_x1
    //   730: pop2
    //   731: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   736: pop
    //   737: ldc -68715579
    //   739: ldc 172751881
    //   741: iand
    //   742: iconst_1
    //   743: ior
    //   744: ldc 26248693
    //   746: iand
    //   747: iadd
    //   748: swap
    //   749: goto -> 664
    //   752: ldc 1904318475
    //   754: ldc -1896636103
    //   756: iand
    //   757: ldc 1994814360
    //   759: ixor
    //   760: istore_1
    //   761: goto -> 618
    //   764: swap
    //   765: ldc 1658474020
    //   767: ldc 818480343
    //   769: imul
    //   770: ldc -1999359985
    //   772: ixor
    //   773: dup2
    //   774: if_icmpge -> 513
    //   777: pop
    //   778: dup2
    //   779: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   784: sipush #233
    //   787: isub
    //   788: sipush #214
    //   791: isub
    //   792: dup
    //   793: ldc_w 65472
    //   796: iand
    //   797: bipush #6
    //   799: ishr
    //   800: swap
    //   801: bipush #10
    //   803: ishl
    //   804: ior
    //   805: dup
    //   806: ldc 49152
    //   808: iand
    //   809: bipush #14
    //   811: ishr
    //   812: swap
    //   813: iconst_2
    //   814: ishl
    //   815: ior
    //   816: bipush #55
    //   818: ixor
    //   819: i2c
    //   820: dup
    //   821: dup2_x2
    //   822: pop2
    //   823: dup2_x2
    //   824: dup2_x1
    //   825: pop2
    //   826: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   831: pop
    //   832: ldc_w -1792806643
    //   835: ldc_w 195739197
    //   838: dup_x1
    //   839: ishr
    //   840: ixor
    //   841: iconst_0
    //   842: ior
    //   843: ldc_w 142618661
    //   846: iand
    //   847: iadd
    //   848: swap
    //   849: goto -> 3
    //   852: pop2
    //   853: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   858: iconst_1
    //   859: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   864: checkcast gr
    //   867: ldc_w -1095431646
    //   870: ldc_w -138626238
    //   873: iadd
    //   874: iconst_0
    //   875: ior
    //   876: ldc_w 927770
    //   879: iand
    //   880: ldc_w '$䀨 '怞耦怞(耦쀦性耧 䀧怞耧'(쀨怞耦怞䀨 쀦'怞)쀨耧 䀧怞 耦 耧耦怞쀨性耧‧ 䀨)ꀦ' 쀦耧쀦쀧怞怨耦'ꀨ '
    //   883: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   888: checkcast java/lang/StringBuilder
    //   891: goto -> 1783
    //   894: swap
    //   895: ldc_w -784576428
    //   898: dup
    //   899: ior
    //   900: ldc_w -784576421
    //   903: ixor
    //   904: dup2
    //   905: if_icmpge -> 1091
    //   908: pop
    //   909: dup2
    //   910: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   915: dup
    //   916: ldc 65535
    //   918: iand
    //   919: iconst_0
    //   920: ishr
    //   921: swap
    //   922: bipush #16
    //   924: ishl
    //   925: ior
    //   926: bipush #75
    //   928: ixor
    //   929: bipush #100
    //   931: iadd
    //   932: sipush #243
    //   935: ixor
    //   936: sipush #224
    //   939: iadd
    //   940: i2c
    //   941: dup
    //   942: dup2_x2
    //   943: pop2
    //   944: dup2_x2
    //   945: dup2_x1
    //   946: pop2
    //   947: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   952: pop
    //   953: ldc_w 1687508508
    //   956: ldc_w -707278392
    //   959: ior
    //   960: ldc_w -170401827
    //   963: ixor
    //   964: iadd
    //   965: swap
    //   966: goto -> 894
    //   969: swap
    //   970: ldc_w -1238848849
    //   973: ldc_w -1488983048
    //   976: iadd
    //   977: ldc_w 1567135378
    //   980: ixor
    //   981: dup2
    //   982: if_icmpge -> 3121
    //   985: pop
    //   986: dup2
    //   987: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   992: sipush #182
    //   995: isub
    //   996: iconst_0
    //   997: isub
    //   998: dup
    //   999: ldc 32768
    //   1001: iand
    //   1002: bipush #15
    //   1004: ishr
    //   1005: swap
    //   1006: iconst_1
    //   1007: ishl
    //   1008: ior
    //   1009: dup
    //   1010: ldc 49152
    //   1012: iand
    //   1013: bipush #14
    //   1015: ishr
    //   1016: swap
    //   1017: iconst_2
    //   1018: ishl
    //   1019: ior
    //   1020: sipush #196
    //   1023: isub
    //   1024: i2c
    //   1025: dup
    //   1026: dup2_x2
    //   1027: pop2
    //   1028: dup2_x2
    //   1029: dup2_x1
    //   1030: pop2
    //   1031: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1036: pop
    //   1037: ldc_w -2012505842
    //   1040: ldc_w -2039538656
    //   1043: ishr
    //   1044: ldc_w -2012505841
    //   1047: ixor
    //   1048: iadd
    //   1049: swap
    //   1050: goto -> 1687
    //   1053: pop2
    //   1054: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1059: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   1064: putfield fdm : Ldc;
    //   1067: aload_0
    //   1068: ldc_w -15696471
    //   1071: ldc_w 1153287352
    //   1074: ishr
    //   1075: iconst_m1
    //   1076: ixor
    //   1077: ldc_w 'Ｐｸ｠ｔ､ﻎ６ｘｦ｠ｺｘｲ'
    //   1080: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1085: checkcast java/lang/StringBuilder
    //   1088: goto -> 67
    //   1091: pop2
    //   1092: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1097: dconst_1
    //   1098: ldc2_w 100.0
    //   1101: ldc2_w 80.0
    //   1104: dconst_1
    //   1105: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   1110: checkcast dc
    //   1113: ldc_w 239963809
    //   1116: ldc_w 1981034909
    //   1119: dup_x1
    //   1120: ior
    //   1121: ior
    //   1122: iconst_0
    //   1123: ior
    //   1124: ldc_w 147520
    //   1127: iand
    //   1128: ldc_w 'Ü⃛ꃚ샜胒胜ꃚ惝䃜⃛샜胒惝胛⃛䃜胒䃛ꃛÜÜ胒胜⃛샜⃛䃜Ýꃚ惛⃛胒⃛胝⃛⃛Û胒Ý胛ꃛ胒䃝ꃚÜ⃝⃛'
    //   1131: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1136: checkcast java/lang/StringBuilder
    //   1139: goto -> 1687
    //   1142: swap
    //   1143: ldc_w 802446926
    //   1146: dup
    //   1147: iand
    //   1148: ldc_w 802446943
    //   1151: ixor
    //   1152: dup2
    //   1153: if_icmpge -> 2940
    //   1156: pop
    //   1157: dup2
    //   1158: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1163: dup
    //   1164: ldc 65535
    //   1166: iand
    //   1167: iconst_0
    //   1168: ishr
    //   1169: swap
    //   1170: bipush #16
    //   1172: ishl
    //   1173: ior
    //   1174: dup
    //   1175: ldc_w 65408
    //   1178: iand
    //   1179: bipush #7
    //   1181: ishr
    //   1182: swap
    //   1183: bipush #9
    //   1185: ishl
    //   1186: ior
    //   1187: dup
    //   1188: ldc 65532
    //   1190: iand
    //   1191: iconst_2
    //   1192: ishr
    //   1193: swap
    //   1194: bipush #14
    //   1196: ishl
    //   1197: ior
    //   1198: dup
    //   1199: ldc 32768
    //   1201: iand
    //   1202: bipush #15
    //   1204: ishr
    //   1205: swap
    //   1206: iconst_1
    //   1207: ishl
    //   1208: ior
    //   1209: dup
    //   1210: ldc 65024
    //   1212: iand
    //   1213: bipush #9
    //   1215: ishr
    //   1216: swap
    //   1217: bipush #7
    //   1219: ishl
    //   1220: ior
    //   1221: i2c
    //   1222: dup
    //   1223: dup2_x2
    //   1224: pop2
    //   1225: dup2_x2
    //   1226: dup2_x1
    //   1227: pop2
    //   1228: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1233: pop
    //   1234: ldc_w -533663314
    //   1237: ldc_w 1750210862
    //   1240: iushr
    //   1241: ldc_w 229570
    //   1244: ixor
    //   1245: iadd
    //   1246: swap
    //   1247: goto -> 1142
    //   1250: ldc_w 698245231
    //   1253: ldc_w 503284182
    //   1256: isub
    //   1257: ldc_w -268058032
    //   1260: ior
    //   1261: ldc_w -259660803
    //   1264: iand
    //   1265: istore_1
    //   1266: goto -> 618
    //   1269: ldc_w -2056088155
    //   1272: ldc_w -2028883308
    //   1275: iushr
    //   1276: ldc_w -94917653
    //   1279: ixor
    //   1280: istore_1
    //   1281: goto -> 2505
    //   1284: swap
    //   1285: ldc_w 1591735367
    //   1288: ldc_w 1292243331
    //   1291: ior
    //   1292: bipush #10
    //   1294: ior
    //   1295: ldc_w 2097162
    //   1298: iand
    //   1299: dup2
    //   1300: if_icmpge -> 27
    //   1303: pop
    //   1304: dup2
    //   1305: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1310: dup
    //   1311: ldc_w 65520
    //   1314: iand
    //   1315: iconst_4
    //   1316: ishr
    //   1317: swap
    //   1318: bipush #12
    //   1320: ishl
    //   1321: ior
    //   1322: dup
    //   1323: ldc_w 65520
    //   1326: iand
    //   1327: iconst_4
    //   1328: ishr
    //   1329: swap
    //   1330: bipush #12
    //   1332: ishl
    //   1333: ior
    //   1334: bipush #68
    //   1336: isub
    //   1337: dup
    //   1338: ldc 65535
    //   1340: iand
    //   1341: iconst_0
    //   1342: ishr
    //   1343: swap
    //   1344: bipush #16
    //   1346: ishl
    //   1347: ior
    //   1348: sipush #167
    //   1351: iadd
    //   1352: i2c
    //   1353: dup
    //   1354: dup2_x2
    //   1355: pop2
    //   1356: dup2_x2
    //   1357: dup2_x1
    //   1358: pop2
    //   1359: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1364: pop
    //   1365: ldc_w -1997316294
    //   1368: ldc_w 1319468001
    //   1371: iand
    //   1372: iconst_1
    //   1373: ior
    //   1374: ldc_w 17081539
    //   1377: iand
    //   1378: iadd
    //   1379: swap
    //   1380: goto -> 1284
    //   1383: swap
    //   1384: ldc_w -1546788983
    //   1387: ldc_w 462683991
    //   1390: ishl
    //   1391: bipush #10
    //   1393: ior
    //   1394: ldc_w 828244795
    //   1397: iand
    //   1398: dup2
    //   1399: if_icmpge -> 1621
    //   1402: pop
    //   1403: dup2
    //   1404: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1409: bipush #58
    //   1411: iadd
    //   1412: bipush #44
    //   1414: iadd
    //   1415: bipush #36
    //   1417: isub
    //   1418: bipush #28
    //   1420: isub
    //   1421: bipush #99
    //   1423: isub
    //   1424: i2c
    //   1425: dup
    //   1426: dup2_x2
    //   1427: pop2
    //   1428: dup2_x2
    //   1429: dup2_x1
    //   1430: pop2
    //   1431: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1436: pop
    //   1437: ldc_w 2093515853
    //   1440: dup
    //   1441: iand
    //   1442: iconst_0
    //   1443: ior
    //   1444: ldc_w -2146080349
    //   1447: iand
    //   1448: iadd
    //   1449: swap
    //   1450: goto -> 1383
    //   1453: swap
    //   1454: ldc_w -1154154487
    //   1457: ldc_w -147396843
    //   1460: ishr
    //   1461: bipush #44
    //   1463: ior
    //   1464: bipush #46
    //   1466: iand
    //   1467: dup2
    //   1468: if_icmpge -> 1668
    //   1471: pop
    //   1472: dup2
    //   1473: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1478: bipush #57
    //   1480: ixor
    //   1481: dup
    //   1482: iconst_0
    //   1483: iand
    //   1484: bipush #16
    //   1486: ishr
    //   1487: swap
    //   1488: iconst_0
    //   1489: ishl
    //   1490: ior
    //   1491: bipush #52
    //   1493: ixor
    //   1494: dup
    //   1495: ldc_w 65408
    //   1498: iand
    //   1499: bipush #7
    //   1501: ishr
    //   1502: swap
    //   1503: bipush #9
    //   1505: ishl
    //   1506: ior
    //   1507: sipush #192
    //   1510: ixor
    //   1511: i2c
    //   1512: dup
    //   1513: dup2_x2
    //   1514: pop2
    //   1515: dup2_x2
    //   1516: dup2_x1
    //   1517: pop2
    //   1518: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1523: pop
    //   1524: ldc_w -1455946249
    //   1527: dup
    //   1528: imul
    //   1529: ldc_w -1171024816
    //   1532: ixor
    //   1533: iadd
    //   1534: swap
    //   1535: goto -> 2171
    //   1538: iload_1
    //   1539: ldc_w 1263653061
    //   1542: isub
    //   1543: ldc_w 1588361274
    //   1546: isub
    //   1547: ldc_w 677890276
    //   1550: iadd
    //   1551: ldc_w 156556649
    //   1554: ixor
    //   1555: ldc_w 515951369
    //   1558: iadd
    //   1559: ldc_w 2051775467
    //   1562: ixor
    //   1563: lookupswitch default -> 182, -1989921395 -> 2700, 1088600365 -> 182
    //   1588: pop2
    //   1589: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1594: ldc_w 466049038
    //   1597: ldc_w 1819336058
    //   1600: ishr
    //   1601: iconst_0
    //   1602: ior
    //   1603: ldc_w -18555807
    //   1606: iand
    //   1607: ldc_w '୚꭛ꍛ筛歛୛ꍛ䭛᭛୛捛捛쭛͙⍛鍛筛荛魛͙᭛䍛筛魛⭛獛͙䭛ꍛ⭛歛魛͙㍛鍛筛歛͙魛荛୛뭛獛⭛鍛͙୛獛⍛͙魛⭛捛捛魛͙ꍛ䍛⭛歛'
    //   1610: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1615: checkcast java/lang/StringBuilder
    //   1618: goto -> 664
    //   1621: pop2
    //   1622: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1627: dconst_0
    //   1628: ldc2_w 120.0
    //   1631: ldc2_w 30.0
    //   1634: dconst_1
    //   1635: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   1640: checkcast dc
    //   1643: ldc_w -1338604238
    //   1646: ldc_w 1491815200
    //   1649: ior
    //   1650: ldc_w -117453006
    //   1653: ixor
    //   1654: ldc_w 'যֿ̯ܿܿۏׯ۟ݏ̯ޟׯ̯׿ޯܿןݯۯ̯׿ׯܟ؏ׯ̯ۯ؏ܿددޟݏڿ̯ޟׯ۟ݟ׿̯ޟݏ̯ݟޟݏןׯ۟׿'
    //   1657: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1662: checkcast java/lang/StringBuilder
    //   1665: goto -> 3
    //   1668: ldc_w 1114996978
    //   1671: ldc_w 1484901274
    //   1674: imul
    //   1675: ldc_w -746518490
    //   1678: ior
    //   1679: ldc_w -605955609
    //   1682: iand
    //   1683: istore_1
    //   1684: goto -> 2505
    //   1687: ldc_w 1752282737
    //   1690: ldc_w -107360543
    //   1693: imul
    //   1694: ldc_w -1063212148
    //   1697: ior
    //   1698: ldc_w -927793155
    //   1701: iand
    //   1702: istore_1
    //   1703: goto -> 2865
    //   1706: swap
    //   1707: ldc_w -1728458701
    //   1710: ldc_w -546412670
    //   1713: ishl
    //   1714: ldc_w 1676099784
    //   1717: ixor
    //   1718: dup2
    //   1719: if_icmpge -> 377
    //   1722: pop
    //   1723: dup2
    //   1724: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1729: sipush #183
    //   1732: ixor
    //   1733: dup
    //   1734: ldc_w 65520
    //   1737: iand
    //   1738: iconst_4
    //   1739: ishr
    //   1740: swap
    //   1741: bipush #12
    //   1743: ishl
    //   1744: ior
    //   1745: bipush #112
    //   1747: isub
    //   1748: sipush #178
    //   1751: iadd
    //   1752: sipush #227
    //   1755: ixor
    //   1756: i2c
    //   1757: dup
    //   1758: dup2_x2
    //   1759: pop2
    //   1760: dup2_x2
    //   1761: dup2_x1
    //   1762: pop2
    //   1763: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1768: pop
    //   1769: ldc_w 321495789
    //   1772: dup
    //   1773: ishr
    //   1774: ldc_w 39244
    //   1777: ixor
    //   1778: iadd
    //   1779: swap
    //   1780: goto -> 1706
    //   1783: ldc_w -344487136
    //   1786: dup
    //   1787: dup_x1
    //   1788: ior
    //   1789: ishr
    //   1790: ldc_w 121154707
    //   1793: ixor
    //   1794: istore_1
    //   1795: goto -> 3399
    //   1798: iload_1
    //   1799: ldc_w 847819904
    //   1802: iadd
    //   1803: ldc_w 842455729
    //   1806: ixor
    //   1807: ldc_w 985696330
    //   1810: iadd
    //   1811: ldc_w 1931078548
    //   1814: isub
    //   1815: ldc_w 1992956015
    //   1818: iadd
    //   1819: ldc_w 981444136
    //   1822: isub
    //   1823: lookupswitch default -> 2041, -742316551 -> 3359, 256777550 -> 2041
    //   1848: swap
    //   1849: ldc_w 1050955852
    //   1852: ldc_w -961694993
    //   1855: iand
    //   1856: ldc_w 111415389
    //   1859: ixor
    //   1860: dup2
    //   1861: if_icmpge -> 1588
    //   1864: pop
    //   1865: dup2
    //   1866: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1871: dup
    //   1872: ldc 49152
    //   1874: iand
    //   1875: bipush #14
    //   1877: ishr
    //   1878: swap
    //   1879: iconst_2
    //   1880: ishl
    //   1881: ior
    //   1882: bipush #19
    //   1884: ixor
    //   1885: sipush #158
    //   1888: ixor
    //   1889: dup
    //   1890: ldc_w 65520
    //   1893: iand
    //   1894: iconst_4
    //   1895: ishr
    //   1896: swap
    //   1897: bipush #12
    //   1899: ishl
    //   1900: ior
    //   1901: sipush #171
    //   1904: isub
    //   1905: i2c
    //   1906: dup
    //   1907: dup2_x2
    //   1908: pop2
    //   1909: dup2_x2
    //   1910: dup2_x1
    //   1911: pop2
    //   1912: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1917: pop
    //   1918: ldc_w -1562874363
    //   1921: ldc_w 1475625888
    //   1924: ishl
    //   1925: iconst_1
    //   1926: ior
    //   1927: ldc_w 1562836995
    //   1930: iand
    //   1931: iadd
    //   1932: swap
    //   1933: goto -> 1848
    //   1936: ldc_w -2105966439
    //   1939: ldc_w 140618065
    //   1942: dup
    //   1943: imul
    //   1944: ior
    //   1945: ldc_w 1890252876
    //   1948: ior
    //   1949: ldc_w -89391762
    //   1952: iand
    //   1953: istore_1
    //   1954: goto -> 2865
    //   1957: pop2
    //   1958: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1963: dconst_0
    //   1964: ldc2_w 20.0
    //   1967: dconst_1
    //   1968: dconst_1
    //   1969: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   1974: checkcast dc
    //   1977: ldc_w 636714442
    //   1980: dup
    //   1981: ishl
    //   1982: ldc_w -839440384
    //   1985: ixor
    //   1986: ldc_w '?Ἑ弟ἚἏ?Ἑ?弚Ἐ἞Ἇ鼟弞Ἇ἞弞Ἐ弟彥Ἇ弙鼘ἏἚ弙???'
    //   1989: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1994: checkcast java/lang/StringBuilder
    //   1997: goto -> 1936
    //   2000: pop2
    //   2001: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2006: iconst_m1
    //   2007: <illegal opcode> JNT : ()Lyb;
    //   2012: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   2015: aload_0
    //   2016: ldc_w -1955177013
    //   2019: ldc_w 1149120323
    //   2022: ixor
    //   2023: ldc_w -821529976
    //   2026: ixor
    //   2027: ldc_w 'طקӷѷ'
    //   2030: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2035: checkcast java/lang/StringBuilder
    //   2038: goto -> 1706
    //   2041: pop2
    //   2042: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2047: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lkq;
    //   2052: putfield nue : Lkq;
    //   2055: aload_0
    //   2056: ldc_w 261852745
    //   2059: ldc_w -780794328
    //   2062: dup
    //   2063: isub
    //   2064: iushr
    //   2065: iconst_0
    //   2066: ior
    //   2067: ldc_w -532389470
    //   2070: iand
    //   2071: ldc_w '?ሀᄀఀ뷿ऀȀ﻿ༀ'
    //   2074: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2079: checkcast java/lang/StringBuilder
    //   2082: goto -> 1284
    //   2085: swap
    //   2086: ldc_w -858426399
    //   2089: ldc_w -1265364656
    //   2092: ishl
    //   2093: iconst_5
    //   2094: ior
    //   2095: ldc_w 68722317
    //   2098: iand
    //   2099: dup2
    //   2100: if_icmpge -> 1957
    //   2103: pop
    //   2104: dup2
    //   2105: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2110: dup
    //   2111: ldc_w 65408
    //   2114: iand
    //   2115: bipush #7
    //   2117: ishr
    //   2118: swap
    //   2119: bipush #9
    //   2121: ishl
    //   2122: ior
    //   2123: bipush #102
    //   2125: isub
    //   2126: sipush #215
    //   2129: ixor
    //   2130: dup
    //   2131: ldc 65535
    //   2133: iand
    //   2134: iconst_0
    //   2135: ishr
    //   2136: swap
    //   2137: bipush #16
    //   2139: ishl
    //   2140: ior
    //   2141: bipush #26
    //   2143: ixor
    //   2144: i2c
    //   2145: dup
    //   2146: dup2_x2
    //   2147: pop2
    //   2148: dup2_x2
    //   2149: dup2_x1
    //   2150: pop2
    //   2151: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2156: pop
    //   2157: ldc_w -1906499776
    //   2160: dup
    //   2161: iadd
    //   2162: ldc_w 481967745
    //   2165: ixor
    //   2166: iadd
    //   2167: swap
    //   2168: goto -> 2085
    //   2171: ldc_w -1476942323
    //   2174: ldc_w -1152897178
    //   2177: ishl
    //   2178: ldc_w 522185845
    //   2181: ixor
    //   2182: istore_1
    //   2183: goto -> 2865
    //   2186: swap
    //   2187: ldc_w -1027082855
    //   2190: ldc_w -2099934034
    //   2193: swap
    //   2194: iushr
    //   2195: bipush #72
    //   2197: ior
    //   2198: ldc_w -1065988114
    //   2201: iand
    //   2202: dup2
    //   2203: if_icmpge -> 2286
    //   2206: pop
    //   2207: dup2
    //   2208: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2213: dup
    //   2214: ldc_w 61440
    //   2217: iand
    //   2218: bipush #12
    //   2220: ishr
    //   2221: swap
    //   2222: iconst_4
    //   2223: ishl
    //   2224: ior
    //   2225: bipush #72
    //   2227: isub
    //   2228: dup
    //   2229: ldc_w 65520
    //   2232: iand
    //   2233: iconst_4
    //   2234: ishr
    //   2235: swap
    //   2236: bipush #12
    //   2238: ishl
    //   2239: ior
    //   2240: dup
    //   2241: ldc 57344
    //   2243: iand
    //   2244: bipush #13
    //   2246: ishr
    //   2247: swap
    //   2248: iconst_3
    //   2249: ishl
    //   2250: ior
    //   2251: sipush #175
    //   2254: isub
    //   2255: i2c
    //   2256: dup
    //   2257: dup2_x2
    //   2258: pop2
    //   2259: dup2_x2
    //   2260: dup2_x1
    //   2261: pop2
    //   2262: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2267: pop
    //   2268: ldc_w -1407435673
    //   2271: ldc_w -1809965929
    //   2274: isub
    //   2275: iconst_1
    //   2276: ior
    //   2277: ldc_w 1073840161
    //   2280: iand
    //   2281: iadd
    //   2282: swap
    //   2283: goto -> 1783
    //   2286: ldc_w 1791784931
    //   2289: ldc_w -2045885424
    //   2292: ishr
    //   2293: ldc_w 1590728203
    //   2296: ior
    //   2297: ldc_w -802977
    //   2300: iand
    //   2301: istore_1
    //   2302: goto -> 1538
    //   2305: pop2
    //   2306: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2311: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   2316: putfield iv : Ldc;
    //   2319: aload_0
    //   2320: ldc_w 249609416
    //   2323: dup
    //   2324: dup
    //   2325: ishl
    //   2326: isub
    //   2327: iconst_0
    //   2328: ior
    //   2329: ldc_w 1350830100
    //   2332: iand
    //   2333: ldc_w '&ﾮﾾￎƦ®￾ｕ￶ｍ'
    //   2336: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2341: checkcast java/lang/StringBuilder
    //   2344: goto -> 218
    //   2347: ldc_w -879113745
    //   2350: dup
    //   2351: iushr
    //   2352: ldc_w -882933506
    //   2355: ixor
    //   2356: istore_1
    //   2357: goto -> 1798
    //   2360: pop2
    //   2361: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2366: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   2371: putfield iub : Ldc;
    //   2374: aload_0
    //   2375: ldc_w -351755354
    //   2378: ldc_w 2886981
    //   2381: ishl
    //   2382: iconst_0
    //   2383: ior
    //   2384: ldc_w -1876328175
    //   2387: iand
    //   2388: ldc_w ' ÂÎÊ@¦îÒèÆÐ@ÊØÂò'
    //   2391: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2396: checkcast java/lang/StringBuilder
    //   2399: goto -> 1142
    //   2402: swap
    //   2403: ldc_w 561687590
    //   2406: ldc_w -1191194061
    //   2409: ixor
    //   2410: bipush #84
    //   2412: ior
    //   2413: ldc_w 1649934580
    //   2416: iand
    //   2417: dup2
    //   2418: if_icmpge -> 3467
    //   2421: pop
    //   2422: dup2
    //   2423: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2428: dup
    //   2429: ldc_w 65520
    //   2432: iand
    //   2433: iconst_4
    //   2434: ishr
    //   2435: swap
    //   2436: bipush #12
    //   2438: ishl
    //   2439: ior
    //   2440: dup
    //   2441: ldc 57344
    //   2443: iand
    //   2444: bipush #13
    //   2446: ishr
    //   2447: swap
    //   2448: iconst_3
    //   2449: ishl
    //   2450: ior
    //   2451: dup
    //   2452: ldc 65535
    //   2454: iand
    //   2455: iconst_0
    //   2456: ishr
    //   2457: swap
    //   2458: bipush #16
    //   2460: ishl
    //   2461: ior
    //   2462: sipush #139
    //   2465: ixor
    //   2466: dup
    //   2467: ldc 57344
    //   2469: iand
    //   2470: bipush #13
    //   2472: ishr
    //   2473: swap
    //   2474: iconst_3
    //   2475: ishl
    //   2476: ior
    //   2477: i2c
    //   2478: dup
    //   2479: dup2_x2
    //   2480: pop2
    //   2481: dup2_x2
    //   2482: dup2_x1
    //   2483: pop2
    //   2484: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2489: pop
    //   2490: ldc_w 1466032564
    //   2493: ldc_w 1683401594
    //   2496: iushr
    //   2497: bipush #20
    //   2499: ixor
    //   2500: iadd
    //   2501: swap
    //   2502: goto -> 752
    //   2505: iload_1
    //   2506: ldc_w 1928912560
    //   2509: iadd
    //   2510: ldc_w 1024712642
    //   2513: isub
    //   2514: ldc_w 1834936906
    //   2517: ixor
    //   2518: ldc_w 2058565120
    //   2521: isub
    //   2522: ldc_w 285081462
    //   2525: iadd
    //   2526: ldc_w 1462632301
    //   2529: ixor
    //   2530: lookupswitch default -> 2305, -1535054533 -> 144, -1378974919 -> 2360, 1038968027 -> 2305, 1878231728 -> 1053, 2010064915 -> 3079
    //   2580: pop2
    //   2581: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2586: ldc_w ''
    //   2589: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   2594: checkcast kq
    //   2597: ldc_w 1775956668
    //   2600: ldc_w -1934649072
    //   2603: ldc_w -1461911879
    //   2606: isub
    //   2607: iushr
    //   2608: iconst_0
    //   2609: ior
    //   2610: ldc_w -1604594936
    //   2613: iand
    //   2614: ldc_w 'ƫƧƋķƋŷųƗƣįųĿķƧųſƋƏųĻƋŇķƣƋƏƃƗ'
    //   2617: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2622: checkcast java/lang/StringBuilder
    //   2625: goto -> 1250
    //   2628: swap
    //   2629: ldc_w 1226376478
    //   2632: dup
    //   2633: ldc_w -1057737995
    //   2636: iand
    //   2637: ishl
    //   2638: ldc_w 1373634603
    //   2641: ixor
    //   2642: dup2
    //   2643: if_icmpge -> 1269
    //   2646: pop
    //   2647: dup2
    //   2648: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2653: sipush #148
    //   2656: ixor
    //   2657: bipush #24
    //   2659: isub
    //   2660: sipush #217
    //   2663: iadd
    //   2664: sipush #149
    //   2667: ixor
    //   2668: bipush #61
    //   2670: isub
    //   2671: i2c
    //   2672: dup
    //   2673: dup2_x2
    //   2674: pop2
    //   2675: dup2_x2
    //   2676: dup2_x1
    //   2677: pop2
    //   2678: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2683: pop
    //   2684: ldc_w 165518375
    //   2687: dup
    //   2688: isub
    //   2689: iconst_1
    //   2690: ior
    //   2691: ldc_w 2126862643
    //   2694: iand
    //   2695: iadd
    //   2696: swap
    //   2697: goto -> 15
    //   2700: pop2
    //   2701: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2706: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   2711: putfield jc : Lgr;
    //   2714: aload_0
    //   2715: iconst_0
    //   2716: putfield nh : Z
    //   2719: aload_0
    //   2720: iconst_0
    //   2721: putfield sk : Z
    //   2724: aload_0
    //   2725: iconst_0
    //   2726: putfield yo : I
    //   2729: aload_0
    //   2730: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   2735: aload_0
    //   2736: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2741: dup
    //   2742: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2747: pop
    //   2748: <illegal opcode> get : (Lgr;)Ljava/util/function/Supplier;
    //   2753: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   2758: pop
    //   2759: aload_0
    //   2760: bipush #10
    //   2762: anewarray qee
    //   2765: dup
    //   2766: iconst_0
    //   2767: aload_0
    //   2768: <illegal opcode> JNT : (Ljava/lang/Object;)Lmo;
    //   2773: aastore
    //   2774: dup
    //   2775: iconst_1
    //   2776: aload_0
    //   2777: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   2782: aastore
    //   2783: dup
    //   2784: iconst_2
    //   2785: aload_0
    //   2786: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   2791: aastore
    //   2792: dup
    //   2793: iconst_3
    //   2794: aload_0
    //   2795: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   2800: aastore
    //   2801: dup
    //   2802: iconst_4
    //   2803: aload_0
    //   2804: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   2809: aastore
    //   2810: dup
    //   2811: iconst_5
    //   2812: aload_0
    //   2813: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   2818: aastore
    //   2819: dup
    //   2820: bipush #6
    //   2822: aload_0
    //   2823: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   2828: aastore
    //   2829: dup
    //   2830: bipush #7
    //   2832: aload_0
    //   2833: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2838: aastore
    //   2839: dup
    //   2840: bipush #8
    //   2842: aload_0
    //   2843: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   2848: aastore
    //   2849: dup
    //   2850: bipush #9
    //   2852: aload_0
    //   2853: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2858: aastore
    //   2859: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   2864: return
    //   2865: iload_1
    //   2866: ldc_w 2084714933
    //   2869: iadd
    //   2870: ldc_w 1891836979
    //   2873: iadd
    //   2874: ldc_w 1735145341
    //   2877: isub
    //   2878: ldc_w 1146502900
    //   2881: isub
    //   2882: ldc_w 1698568807
    //   2885: isub
    //   2886: ldc_w 1793746798
    //   2889: ixor
    //   2890: lookupswitch default -> 2628, -1134911214 -> 2988, -833627261 -> 969, -737060053 -> 1453, -240865964 -> 764, 1798192250 -> 2628
    //   2940: pop2
    //   2941: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2946: dconst_0
    //   2947: ldc2_w 720.0
    //   2950: ldc2_w 4.0
    //   2953: dconst_1
    //   2954: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   2959: checkcast dc
    //   2962: ldc_w 1182262546
    //   2965: dup
    //   2966: swap
    //   2967: iushr
    //   2968: iconst_0
    //   2969: ior
    //   2970: ldc_w 302951936
    //   2973: iand
    //   2974: ldc_w 'ￛ￬￴￬￡￷￢￩￦￷￰￻￬￲￯￧￰￴￦￷￠￻￣￞￤￢￰￦￩￰￢￠￬￩￧￰'
    //   2977: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2982: checkcast java/lang/StringBuilder
    //   2985: goto -> 15
    //   2988: swap
    //   2989: ldc_w 478177428
    //   2992: ldc_w 170065259
    //   2995: iadd
    //   2996: bipush #21
    //   2998: ior
    //   2999: ldc_w 425464349
    //   3002: iand
    //   3003: dup2
    //   3004: if_icmpge -> 423
    //   3007: pop
    //   3008: dup2
    //   3009: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3014: sipush #165
    //   3017: ixor
    //   3018: bipush #94
    //   3020: iadd
    //   3021: dup
    //   3022: ldc_w 65408
    //   3025: iand
    //   3026: bipush #7
    //   3028: ishr
    //   3029: swap
    //   3030: bipush #9
    //   3032: ishl
    //   3033: ior
    //   3034: bipush #64
    //   3036: ixor
    //   3037: dup
    //   3038: ldc_w 65408
    //   3041: iand
    //   3042: bipush #7
    //   3044: ishr
    //   3045: swap
    //   3046: bipush #9
    //   3048: ishl
    //   3049: ior
    //   3050: i2c
    //   3051: dup
    //   3052: dup2_x2
    //   3053: pop2
    //   3054: dup2_x2
    //   3055: dup2_x1
    //   3056: pop2
    //   3057: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3062: pop
    //   3063: ldc_w 430981296
    //   3066: dup
    //   3067: ishr
    //   3068: iconst_1
    //   3069: ior
    //   3070: ldc_w -1018716157
    //   3073: iand
    //   3074: iadd
    //   3075: swap
    //   3076: goto -> 1936
    //   3079: pop2
    //   3080: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3085: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   3090: putfield lv : Ldc;
    //   3093: aload_0
    //   3094: ldc_w 2098034975
    //   3097: ldc_w 905345788
    //   3100: ixor
    //   3101: iconst_0
    //   3102: ior
    //   3103: ldc_w 570447876
    //   3106: iand
    //   3107: ldc_w '耇쀏耍쀌쀏聾聻䀍'
    //   3110: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3115: checkcast java/lang/StringBuilder
    //   3118: goto -> 438
    //   3121: ldc_w -1424687611
    //   3124: dup
    //   3125: iadd
    //   3126: ldc_w -1981807819
    //   3129: ior
    //   3130: ldc_w -1174910977
    //   3133: iand
    //   3134: istore_1
    //   3135: goto -> 2505
    //   3138: pop2
    //   3139: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3144: dconst_1
    //   3145: ldc2_w 10.0
    //   3148: ldc2_w 2.0
    //   3151: dconst_1
    //   3152: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   3157: checkcast dc
    //   3160: ldc_w 350636496
    //   3163: ldc_w 2093273086
    //   3166: imul
    //   3167: ldc_w 896298080
    //   3170: ixor
    //   3171: ldc_w '䐍垍宍瀍嚍傍圍岍瀍堍傍厍劍妍瀍妍名垍媍嘍刍瀍咍娍瀍刍复垍堍瀍儍劍匍垍复劍瀍妍劍嘍嘍咍圍厍'
    //   3174: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3179: checkcast java/lang/StringBuilder
    //   3182: goto -> 2171
    //   3185: ldc_w -1429522435
    //   3188: ldc_w -1546841036
    //   3191: imul
    //   3192: ldc_w -2074933077
    //   3195: ior
    //   3196: ldc_w -1778410753
    //   3199: iand
    //   3200: istore_1
    //   3201: goto -> 1538
    //   3204: swap
    //   3205: ldc_w -1778160406
    //   3208: ldc_w -960469367
    //   3211: iand
    //   3212: ldc_w -2046794563
    //   3215: ixor
    //   3216: dup2
    //   3217: if_icmpge -> 3185
    //   3220: pop
    //   3221: dup2
    //   3222: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3227: bipush #62
    //   3229: isub
    //   3230: bipush #106
    //   3232: isub
    //   3233: sipush #217
    //   3236: isub
    //   3237: dup
    //   3238: ldc 65534
    //   3240: iand
    //   3241: iconst_1
    //   3242: ishr
    //   3243: swap
    //   3244: bipush #15
    //   3246: ishl
    //   3247: ior
    //   3248: dup
    //   3249: ldc_w 61440
    //   3252: iand
    //   3253: bipush #12
    //   3255: ishr
    //   3256: swap
    //   3257: iconst_4
    //   3258: ishl
    //   3259: ior
    //   3260: i2c
    //   3261: dup
    //   3262: dup2_x2
    //   3263: pop2
    //   3264: dup2_x2
    //   3265: dup2_x1
    //   3266: pop2
    //   3267: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3272: pop
    //   3273: ldc_w -1370571385
    //   3276: ldc_w -480590240
    //   3279: ishr
    //   3280: ldc_w -1370571386
    //   3283: ixor
    //   3284: iadd
    //   3285: swap
    //   3286: goto -> 3452
    //   3289: pop2
    //   3290: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3295: ldc_w '0'
    //   3298: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   3303: checkcast kq
    //   3306: ldc_w 1521224899
    //   3309: ldc_w 1827502256
    //   3312: iadd
    //   3313: ldc_w -946240141
    //   3316: ixor
    //   3317: ldc_w '䄅䄌脍䄌䄍䄋䄍Ğ脊䄏䄍䄎䄌脍䄌脍섏Ğď䄏č䄌脋䄏脊䄈Ğ䄎䄍섍䄋脍ċĞċ섍Ğ䄎섎섎䄏ĊċĞ䄎脍Ğ섍脊ď䄏脊ĞĜ섊䄋ĊĊ섍脊ċ섊Ğ섄석䄅석脆ĝĞĚĞ䄙Ğ脍섍Ğ脏䄌čċ䄏脊䄜'
    //   3320: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3325: checkcast java/lang/StringBuilder
    //   3328: goto -> 752
    //   3331: aload_0
    //   3332: ldc_w -922609239
    //   3335: ldc_w -327365346
    //   3338: isub
    //   3339: iconst_0
    //   3340: ior
    //   3341: ldc_w 570958624
    //   3344: iand
    //   3345: ldc_w '䎓䒣䑟䑋䌏䏛䑏䐓䒫䑇䑣䑗䌏䏛䑣䑿䑿'
    //   3348: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3353: checkcast java/lang/StringBuilder
    //   3356: goto -> 1848
    //   3359: pop2
    //   3360: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3365: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lkq;
    //   3370: putfield rcc : Lkq;
    //   3373: aload_0
    //   3374: ldc_w -2140827928
    //   3377: ldc_w 419263318
    //   3380: ior
    //   3381: ldc_w -1728184322
    //   3384: ixor
    //   3385: ldc_w '팇뼇됇؄?묇눇뼇갇묇ꠇ꼇؄툇묇밇ꨇ'
    //   3388: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3393: checkcast java/lang/StringBuilder
    //   3396: goto -> 524
    //   3399: iload_1
    //   3400: ldc_w 574372104
    //   3403: ixor
    //   3404: ldc_w 1532221419
    //   3407: ixor
    //   3408: ldc_w 1559577133
    //   3411: ixor
    //   3412: ldc_w 816869300
    //   3415: isub
    //   3416: ldc_w 1511151276
    //   3419: isub
    //   3420: ldc_w 949212680
    //   3423: iadd
    //   3424: lookupswitch default -> 3204, -1531953338 -> 3204, 2007407397 -> 2186
    //   3452: ldc_w 1606160520
    //   3455: ldc_w 637852909
    //   3458: imul
    //   3459: ldc_w 1647685304
    //   3462: ixor
    //   3463: istore_1
    //   3464: goto -> 3399
    //   3467: ldc_w -1874023037
    //   3470: dup
    //   3471: isub
    //   3472: ldc_w 115548256
    //   3475: ixor
    //   3476: istore_1
    //   3477: goto -> 1798
  }
  
  public native void mg();
  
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
    //   0: goto -> 1120
    //   3: ldc_w -290126785
    //   6: ldc_w 2070665503
    //   9: iadd
    //   10: ldc_w -1698094200
    //   13: ior
    //   14: ldc_w -540198934
    //   17: iand
    //   18: istore #12
    //   20: goto -> 23
    //   23: iload #12
    //   25: ldc_w 238747809
    //   28: isub
    //   29: ldc_w 1124396970
    //   32: iadd
    //   33: ldc_w 1102383680
    //   36: iadd
    //   37: ldc_w 1654091460
    //   40: iadd
    //   41: ldc_w 512308418
    //   44: isub
    //   45: ldc_w 1697173149
    //   48: isub
    //   49: lookupswitch default -> 367, -1654230993 -> 2586, -867897264 -> 2316, -121731325 -> 367, 356972077 -> 4524, 808295544 -> 3673, 1575184771 -> 3565
    //   108: pop2
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   119: ifne -> 3501
    //   122: aload #8
    //   124: ldc_w 1846266331
    //   127: ldc_w 970549426
    //   130: iand
    //   131: ldc_w 671697042
    //   134: ixor
    //   135: ldc_w '8ef9j'
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   143: checkcast java/lang/StringBuilder
    //   146: goto -> 1128
    //   149: ldc_w -1047523740
    //   152: ldc_w -55407287
    //   155: ishr
    //   156: ldc_w -828965083
    //   159: ixor
    //   160: istore #12
    //   162: goto -> 2004
    //   165: ldc_w -610439231
    //   168: dup
    //   169: ixor
    //   170: ldc_w 621068356
    //   173: ixor
    //   174: istore #12
    //   176: goto -> 1390
    //   179: iload #5
    //   181: bipush #45
    //   183: if_icmpge -> 4131
    //   186: aload_0
    //   187: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   192: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   197: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   202: iload #5
    //   204: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   214: aload_0
    //   215: <illegal opcode> JNT : (Ljava/lang/Object;)Lmo;
    //   220: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   225: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   230: ifeq -> 1483
    //   233: iinc #4, 1
    //   236: goto -> 2913
    //   239: aload #6
    //   241: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   246: ifne -> 3419
    //   249: aload_0
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   255: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   260: ifeq -> 3469
    //   263: aload #6
    //   265: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   270: iconst_1
    //   271: if_icmple -> 3469
    //   274: aload #6
    //   276: iconst_0
    //   277: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   282: checkcast java/lang/Integer
    //   285: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   290: istore #8
    //   292: aload_0
    //   293: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   303: iload #5
    //   305: iload #8
    //   307: iconst_0
    //   308: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   313: aload_0
    //   314: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   319: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   324: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   329: iconst_1
    //   330: istore #9
    //   332: goto -> 2130
    //   335: aload #7
    //   337: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   342: ifeq -> 3113
    //   345: aload #9
    //   347: astore #7
    //   349: aload #6
    //   351: iload #8
    //   353: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   358: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   363: pop
    //   364: goto -> 4821
    //   367: aload_0
    //   368: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   373: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   378: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   383: astore_3
    //   384: aload_3
    //   385: instanceof net/minecraft/class_1707
    //   388: ifeq -> 2754
    //   391: aload_3
    //   392: checkcast net/minecraft/class_1707
    //   395: astore_2
    //   396: goto -> 468
    //   399: pop2
    //   400: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   405: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   410: ifeq -> 585
    //   413: aload #7
    //   415: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   420: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   425: astore #9
    //   427: aload #9
    //   429: ldc_w -1472823164
    //   432: ldc_w -1162403154
    //   435: iadd
    //   436: iconst_0
    //   437: ior
    //   438: ldc_w -2062526395
    //   441: iand
    //   442: ldc_w '逃吂堂ꐃ栂'
    //   445: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   450: checkcast java/lang/StringBuilder
    //   453: goto -> 3007
    //   456: aload #6
    //   458: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   463: astore #8
    //   465: goto -> 1698
    //   468: ldc_w -1934615568
    //   471: ldc_w 611833670
    //   474: dup_x1
    //   475: ishl
    //   476: imul
    //   477: ldc_w 1075196396
    //   480: ior
    //   481: ldc_w 1417065966
    //   484: iand
    //   485: istore #12
    //   487: goto -> 812
    //   490: aload_0
    //   491: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   496: astore #4
    //   498: aload_0
    //   499: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   504: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   509: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   514: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   519: istore #5
    //   521: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   526: checkcast java/util/ArrayList
    //   529: astore #6
    //   531: <illegal opcode> JNT : ()Lnet/minecraft/class_1799;
    //   536: astore #7
    //   538: bipush #36
    //   540: istore #8
    //   542: goto -> 2804
    //   545: ldc_w -436524283
    //   548: ldc_w 565044022
    //   551: iushr
    //   552: ldc_w 374028012
    //   555: ixor
    //   556: istore #12
    //   558: goto -> 1066
    //   561: ldc_w -144291067
    //   564: ldc_w -868158858
    //   567: ldc_w 177151965
    //   570: iushr
    //   571: ixor
    //   572: ldc_w 876683310
    //   575: ior
    //   576: ldc_w 1022963758
    //   579: iand
    //   580: istore #12
    //   582: goto -> 2256
    //   585: goto -> 545
    //   588: iload #12
    //   590: ldc_w 480622017
    //   593: isub
    //   594: ldc_w 65563094
    //   597: iadd
    //   598: ldc_w 403872130
    //   601: iadd
    //   602: ldc_w 1391160889
    //   605: isub
    //   606: ldc_w 241348284
    //   609: ixor
    //   610: ldc_w 365674418
    //   613: ixor
    //   614: lookupswitch default -> 2836, -1388905838 -> 2836, -841207429 -> 3037
    //   640: ldc_w 1334422961
    //   643: ldc_w 1943935816
    //   646: ldc_w -1345863524
    //   649: ior
    //   650: ixor
    //   651: ldc_w -458684366
    //   654: ior
    //   655: ldc_w -457340617
    //   658: iand
    //   659: istore #12
    //   661: goto -> 812
    //   664: ldc_w -1893488742
    //   667: ldc_w 2025479151
    //   670: ishr
    //   671: ldc_w 137363600
    //   674: ior
    //   675: ldc_w 142599381
    //   678: iand
    //   679: istore #12
    //   681: goto -> 23
    //   684: iload_3
    //   685: ifeq -> 3734
    //   688: aload_0
    //   689: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   694: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   699: aload_0
    //   700: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   705: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   710: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   715: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   720: bipush #50
    //   722: iconst_1
    //   723: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   728: aload_0
    //   729: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   734: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   739: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   744: aload_0
    //   745: iconst_1
    //   746: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   751: aload_0
    //   752: dup
    //   753: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   758: iconst_1
    //   759: iadd
    //   760: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   765: aload_0
    //   766: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   771: aload_0
    //   772: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   777: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   782: if_icmplt -> 2433
    //   785: aload_0
    //   786: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   791: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   796: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   801: aload_0
    //   802: bipush #40
    //   804: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   809: goto -> 3904
    //   812: iload #12
    //   814: ldc_w 894706620
    //   817: ixor
    //   818: ldc_w 1291561828
    //   821: ixor
    //   822: ldc_w 1028268106
    //   825: isub
    //   826: ldc_w 1046806928
    //   829: iadd
    //   830: ldc_w 542863870
    //   833: iadd
    //   834: ldc_w 800166136
    //   837: iadd
    //   838: lookupswitch default -> 3977, -1964958352 -> 1148, -1702003720 -> 1635, -1115492437 -> 3977, -607728650 -> 4342, -396192130 -> 4737, -298162901 -> 4988, 1611050583 -> 1814, 1783755389 -> 4884
    //   912: iload #4
    //   914: bipush #45
    //   916: if_icmpeq -> 4968
    //   919: iconst_0
    //   920: istore_3
    //   921: goto -> 4968
    //   924: iinc #5, 1
    //   927: goto -> 1300
    //   930: pop2
    //   931: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   936: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   941: ifeq -> 585
    //   944: goto -> 3501
    //   947: iconst_0
    //   948: istore #6
    //   950: goto -> 3326
    //   953: swap
    //   954: ldc_w -1848726563
    //   957: ldc_w 2072242119
    //   960: dup_x1
    //   961: iadd
    //   962: iadd
    //   963: iconst_2
    //   964: ior
    //   965: ldc_w 1914765447
    //   968: iand
    //   969: dup2
    //   970: if_icmpge -> 2774
    //   973: pop
    //   974: dup2
    //   975: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   980: dup
    //   981: ldc_w 61440
    //   984: iand
    //   985: bipush #12
    //   987: ishr
    //   988: swap
    //   989: iconst_4
    //   990: ishl
    //   991: ior
    //   992: sipush #173
    //   995: ixor
    //   996: bipush #43
    //   998: isub
    //   999: bipush #105
    //   1001: isub
    //   1002: sipush #251
    //   1005: ixor
    //   1006: i2c
    //   1007: dup
    //   1008: dup2_x2
    //   1009: pop2
    //   1010: dup2_x2
    //   1011: dup2_x1
    //   1012: pop2
    //   1013: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1018: pop
    //   1019: ldc_w -374581928
    //   1022: ldc_w -175891713
    //   1025: ixor
    //   1026: iconst_0
    //   1027: ior
    //   1028: ldc_w -1547698167
    //   1031: iand
    //   1032: iadd
    //   1033: swap
    //   1034: goto -> 953
    //   1037: aload_0
    //   1038: iconst_0
    //   1039: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1044: aload_0
    //   1045: bipush #20
    //   1047: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1052: goto -> 4187
    //   1055: iconst_1
    //   1056: istore_3
    //   1057: iconst_0
    //   1058: istore #4
    //   1060: iconst_0
    //   1061: istore #5
    //   1063: goto -> 1300
    //   1066: iload #12
    //   1068: ldc_w 1564847077
    //   1071: iadd
    //   1072: ldc_w 284261798
    //   1075: ixor
    //   1076: ldc_w 20247946
    //   1079: isub
    //   1080: ldc_w 1232272417
    //   1083: iadd
    //   1084: ldc_w 365952999
    //   1087: iadd
    //   1088: ldc_w 141623816
    //   1091: ixor
    //   1092: lookupswitch default -> 947, -920739508 -> 4284, 1920543335 -> 947
    //   1120: ldc_w 48420672
    //   1123: istore #12
    //   1125: goto -> 1980
    //   1128: ldc_w 1302391953
    //   1131: ldc_w 1418294199
    //   1134: isub
    //   1135: ldc_w 24565541
    //   1138: ior
    //   1139: ldc_w 603379493
    //   1142: iand
    //   1143: istore #12
    //   1145: goto -> 3800
    //   1148: aload_2
    //   1149: bipush #15
    //   1151: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   1156: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   1161: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   1166: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1171: ifeq -> 640
    //   1174: aload_0
    //   1175: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1180: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   1185: aload_0
    //   1186: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1191: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1196: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   1201: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1206: bipush #15
    //   1208: iconst_1
    //   1209: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   1214: aload_0
    //   1215: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1220: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1225: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   1230: aload_0
    //   1231: bipush #10
    //   1233: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1238: return
    //   1239: ldc_w -2025152035
    //   1242: ldc_w -1541316695
    //   1245: iushr
    //   1246: ldc_w 1994394530
    //   1249: ior
    //   1250: ldc_w 2145438639
    //   1253: iand
    //   1254: istore #12
    //   1256: goto -> 23
    //   1259: ldc_w 2060929686
    //   1262: ldc_w 48966384
    //   1265: ixor
    //   1266: ldc_w 256713381
    //   1269: ixor
    //   1270: istore #12
    //   1272: goto -> 812
    //   1275: aload_0
    //   1276: bipush #40
    //   1278: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1283: aload_0
    //   1284: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1289: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1294: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   1299: return
    //   1300: ldc_w 438164386
    //   1303: ldc_w 1247988001
    //   1306: iand
    //   1307: ldc_w 1227532524
    //   1310: ixor
    //   1311: istore #12
    //   1313: goto -> 2449
    //   1316: iload #12
    //   1318: ldc_w 928576888
    //   1321: ixor
    //   1322: ldc_w 1409510153
    //   1325: isub
    //   1326: ldc_w 1292327990
    //   1329: isub
    //   1330: ldc_w 599272068
    //   1333: iadd
    //   1334: ldc_w 1254482308
    //   1337: isub
    //   1338: ldc_w 2075928059
    //   1341: ixor
    //   1342: lookupswitch default -> 3439, -1206534475 -> 1499, -498878289 -> 3439, 477294572 -> 335
    //   1376: ldc_w 1480173605
    //   1379: dup
    //   1380: iadd
    //   1381: ldc_w -2135339218
    //   1384: ixor
    //   1385: istore #12
    //   1387: goto -> 812
    //   1390: iload #12
    //   1392: ldc_w 880717009
    //   1395: ixor
    //   1396: ldc_w 1618574966
    //   1399: isub
    //   1400: ldc_w 1349614586
    //   1403: isub
    //   1404: ldc_w 785607469
    //   1407: isub
    //   1408: ldc_w 1247397133
    //   1411: isub
    //   1412: ldc_w 841046956
    //   1415: isub
    //   1416: lookupswitch default -> 2056, -1254037953 -> 3279, -400006263 -> 2056
    //   1444: aload_0
    //   1445: aload_0
    //   1446: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1451: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1456: bipush #20
    //   1458: imul
    //   1459: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1464: goto -> 3904
    //   1467: ldc_w 546393978
    //   1470: ldc_w 833825787
    //   1473: ishr
    //   1474: ldc_w -1312067356
    //   1477: ixor
    //   1478: istore #12
    //   1480: goto -> 3748
    //   1483: ldc_w 1521893625
    //   1486: ldc_w -1407964038
    //   1489: ishr
    //   1490: ldc_w 1584281500
    //   1493: ixor
    //   1494: istore #12
    //   1496: goto -> 2449
    //   1499: iinc #8, 1
    //   1502: goto -> 2804
    //   1505: aload_0
    //   1506: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1511: ifeq -> 3021
    //   1514: aload_0
    //   1515: iconst_0
    //   1516: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1521: aload_0
    //   1522: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1527: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   1532: aload_0
    //   1533: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1538: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1543: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   1548: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1553: bipush #53
    //   1555: iconst_0
    //   1556: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   1561: aload_0
    //   1562: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1567: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1572: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   1577: aload_0
    //   1578: bipush #20
    //   1580: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1585: goto -> 3904
    //   1588: aload_0
    //   1589: iconst_0
    //   1590: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1595: aload_0
    //   1596: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1601: ifeq -> 2722
    //   1604: aload_0
    //   1605: iconst_0
    //   1606: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1611: aload_0
    //   1612: iconst_1
    //   1613: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1618: aload_0
    //   1619: bipush #40
    //   1621: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1626: return
    //   1627: aload_0
    //   1628: iconst_5
    //   1629: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1634: return
    //   1635: aload_2
    //   1636: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1641: bipush #6
    //   1643: if_icmpne -> 1948
    //   1646: aload_2
    //   1647: bipush #47
    //   1649: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   1654: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   1659: astore_3
    //   1660: aload_3
    //   1661: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   1666: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1671: ifeq -> 3921
    //   1674: aload_0
    //   1675: iconst_2
    //   1676: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1681: aload_0
    //   1682: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1687: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1692: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   1697: return
    //   1698: aload #8
    //   1700: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1705: ifeq -> 1939
    //   1708: aload #8
    //   1710: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1715: checkcast java/lang/Integer
    //   1718: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1723: istore #9
    //   1725: aload_0
    //   1726: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1731: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   1736: iload #5
    //   1738: iload #9
    //   1740: iconst_1
    //   1741: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   1746: aload_0
    //   1747: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1752: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1757: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   1762: aload_0
    //   1763: aload_0
    //   1764: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1769: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1774: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1779: aload_0
    //   1780: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1785: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1790: ifeq -> 4128
    //   1793: return
    //   1794: ldc_w -2078595175
    //   1797: ldc_w 235068047
    //   1800: iand
    //   1801: ldc_w -1827319566
    //   1804: ior
    //   1805: ldc_w -740854794
    //   1808: iand
    //   1809: istore #12
    //   1811: goto -> 4205
    //   1814: goto -> 3904
    //   1817: ldc_w -1871205375
    //   1820: ldc_w 1105018252
    //   1823: isub
    //   1824: ldc_w 321329216
    //   1827: ior
    //   1828: ldc_w 2007997931
    //   1831: iand
    //   1832: istore #12
    //   1834: goto -> 4205
    //   1837: iload #8
    //   1839: bipush #72
    //   1841: if_icmpge -> 3485
    //   1844: aload_0
    //   1845: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1850: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1855: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   1860: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2371;
    //   1865: iload #8
    //   1867: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1872: checkcast net/minecraft/class_1799
    //   1875: astore #9
    //   1877: aload #9
    //   1879: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1884: ifne -> 4821
    //   1887: aload #9
    //   1889: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   1894: aload #4
    //   1896: if_acmpeq -> 4167
    //   1899: goto -> 4821
    //   1902: pop2
    //   1903: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1908: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1913: aload #11
    //   1915: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1920: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1925: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1930: aload_0
    //   1931: bipush #20
    //   1933: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1938: return
    //   1939: aload_0
    //   1940: bipush #20
    //   1942: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1947: return
    //   1948: ldc_w 118487523
    //   1951: ldc_w -813447488
    //   1954: isub
    //   1955: ldc_w 1460254138
    //   1958: ixor
    //   1959: istore #12
    //   1961: goto -> 812
    //   1964: ldc_w -468552253
    //   1967: ldc_w -1182002597
    //   1970: ishl
    //   1971: ldc_w -349081758
    //   1974: ixor
    //   1975: istore #12
    //   1977: goto -> 812
    //   1980: aload_0
    //   1981: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1986: ifle -> 664
    //   1989: aload_0
    //   1990: dup
    //   1991: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1996: iconst_1
    //   1997: isub
    //   1998: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   2003: return
    //   2004: iload #12
    //   2006: ldc_w 1812479006
    //   2009: isub
    //   2010: ldc_w 536889022
    //   2013: isub
    //   2014: ldc_w 1279343163
    //   2017: isub
    //   2018: ldc_w 467467596
    //   2021: iadd
    //   2022: ldc_w 1151609840
    //   2025: iadd
    //   2026: ldc_w 147057498
    //   2029: ixor
    //   2030: lookupswitch default -> 108, -1318172643 -> 930, -124575001 -> 108
    //   2056: aload_0
    //   2057: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   2062: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2067: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2072: ifne -> 165
    //   2075: aload_3
    //   2076: aload_0
    //   2077: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   2082: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2087: astore #11
    //   2089: astore #10
    //   2091: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2096: checkcast java/lang/StringBuilder
    //   2099: aload #10
    //   2101: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   2106: ldc_w ' '
    //   2109: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   2114: aload #11
    //   2116: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   2121: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2126: astore_3
    //   2127: goto -> 165
    //   2130: ldc_w -1615555760
    //   2133: ldc_w -557796247
    //   2136: ixor
    //   2137: ldc_w 705380631
    //   2140: ior
    //   2141: ldc_w -1106556649
    //   2144: iand
    //   2145: istore #12
    //   2147: goto -> 588
    //   2150: aload_0
    //   2151: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2156: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2161: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   2166: bipush #45
    //   2168: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   2173: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   2178: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   2183: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   2188: ifeq -> 2556
    //   2191: aload_0
    //   2192: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2197: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   2202: aload_0
    //   2203: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2208: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2213: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   2218: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2223: bipush #45
    //   2225: iconst_0
    //   2226: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   2231: aload_0
    //   2232: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2237: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2242: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   2247: aload_0
    //   2248: bipush #20
    //   2250: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   2255: return
    //   2256: iload #12
    //   2258: ldc_w 415836083
    //   2261: isub
    //   2262: ldc_w 761070993
    //   2265: iadd
    //   2266: ldc_w 260706223
    //   2269: ixor
    //   2270: ldc_w 1234942398
    //   2273: isub
    //   2274: ldc_w 1141826380
    //   2277: isub
    //   2278: ldc_w 1994223037
    //   2281: iadd
    //   2282: lookupswitch default -> 4006, -1063558330 -> 3107, -667130655 -> 4006, 816955990 -> 4672
    //   2316: aload_0
    //   2317: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2322: ifeq -> 4264
    //   2325: aload_0
    //   2326: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2331: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2336: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   2341: astore_3
    //   2342: aload_3
    //   2343: instanceof net/minecraft/class_1707
    //   2346: ifeq -> 1794
    //   2349: aload_3
    //   2350: checkcast net/minecraft/class_1707
    //   2353: astore_2
    //   2354: goto -> 1376
    //   2357: swap
    //   2358: ldc_w -279726003
    //   2361: ldc_w 348161810
    //   2364: swap
    //   2365: ishr
    //   2366: iconst_5
    //   2367: ior
    //   2368: ldc_w 290586861
    //   2371: iand
    //   2372: dup2
    //   2373: if_icmpge -> 149
    //   2376: pop
    //   2377: dup2
    //   2378: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2383: bipush #85
    //   2385: iadd
    //   2386: sipush #238
    //   2389: ixor
    //   2390: bipush #68
    //   2392: isub
    //   2393: sipush #133
    //   2396: iadd
    //   2397: bipush #45
    //   2399: isub
    //   2400: i2c
    //   2401: dup
    //   2402: dup2_x2
    //   2403: pop2
    //   2404: dup2_x2
    //   2405: dup2_x1
    //   2406: pop2
    //   2407: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2412: pop
    //   2413: ldc_w -1620464446
    //   2416: ldc_w 1522697894
    //   2419: dup_x1
    //   2420: imul
    //   2421: imul
    //   2422: iconst_1
    //   2423: ior
    //   2424: ldc_w -2112969721
    //   2427: iand
    //   2428: iadd
    //   2429: swap
    //   2430: goto -> 1128
    //   2433: ldc_w -1853871559
    //   2436: ldc_w 649307542
    //   2439: ior
    //   2440: ldc_w -339776761
    //   2443: ixor
    //   2444: istore #12
    //   2446: goto -> 2449
    //   2449: iload #12
    //   2451: ldc_w 1563457323
    //   2454: isub
    //   2455: ldc_w 2053655692
    //   2458: ixor
    //   2459: ldc_w 1787601795
    //   2462: ixor
    //   2463: ldc_w 1706575176
    //   2466: ixor
    //   2467: ldc_w 932795449
    //   2470: isub
    //   2471: ldc_w 42005179
    //   2474: iadd
    //   2475: lookupswitch default -> 924, -1456315402 -> 3379, -1044438525 -> 1505, -62167294 -> 684, 976287927 -> 1588, 1061750938 -> 3127, 1234725682 -> 912, 1449690700 -> 1444, 1535958888 -> 179, 2001145839 -> 924
    //   2556: ldc_w 935408566
    //   2559: dup
    //   2560: ishr
    //   2561: ldc_w 96190203
    //   2564: ixor
    //   2565: istore #12
    //   2567: goto -> 3580
    //   2570: ldc_w 1579524572
    //   2573: ldc_w 2101806866
    //   2576: ior
    //   2577: ldc_w 929410143
    //   2580: ixor
    //   2581: istore #12
    //   2583: goto -> 23
    //   2586: aload_0
    //   2587: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2592: ifeq -> 3363
    //   2595: aload_0
    //   2596: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2601: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2606: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   2611: astore_3
    //   2612: aload_3
    //   2613: instanceof net/minecraft/class_1707
    //   2616: ifeq -> 1817
    //   2619: aload_3
    //   2620: checkcast net/minecraft/class_1707
    //   2623: astore_2
    //   2624: aload_2
    //   2625: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2630: iconst_3
    //   2631: if_icmpne -> 1817
    //   2634: aload_0
    //   2635: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2640: iconst_2
    //   2641: if_icmpge -> 3905
    //   2644: aload_0
    //   2645: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2650: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   2655: aload_0
    //   2656: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2661: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2666: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   2671: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2676: bipush #15
    //   2678: iconst_0
    //   2679: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   2684: aload_0
    //   2685: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2690: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2695: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   2700: aload_0
    //   2701: dup
    //   2702: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2707: iconst_1
    //   2708: iadd
    //   2709: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   2714: aload_0
    //   2715: iconst_5
    //   2716: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   2721: return
    //   2722: ldc_w 1580045146
    //   2725: ldc_w -231507674
    //   2728: iushr
    //   2729: ldc_w 155078675
    //   2732: ixor
    //   2733: istore #12
    //   2735: goto -> 2449
    //   2738: ldc_w 1944099445
    //   2741: ldc_w 969433575
    //   2744: ior
    //   2745: ldc_w -1786920595
    //   2748: ixor
    //   2749: istore #12
    //   2751: goto -> 812
    //   2754: ldc_w -1927193765
    //   2757: ldc_w -60086694
    //   2760: iushr
    //   2761: ldc_w 86682792
    //   2764: ior
    //   2765: ldc_w -1476722692
    //   2768: iand
    //   2769: istore #12
    //   2771: goto -> 4205
    //   2774: pop2
    //   2775: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2780: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   2785: ifeq -> 2820
    //   2788: aload_0
    //   2789: bipush #20
    //   2791: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   2796: aload_0
    //   2797: iconst_0
    //   2798: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   2803: return
    //   2804: ldc_w 321077458
    //   2807: ldc_w -151989561
    //   2810: ixor
    //   2811: ldc_w 391022945
    //   2814: ixor
    //   2815: istore #12
    //   2817: goto -> 4457
    //   2820: ldc_w 841145698
    //   2823: ldc_w 1315429273
    //   2826: ior
    //   2827: ldc_w 242785013
    //   2830: ixor
    //   2831: istore #12
    //   2833: goto -> 1390
    //   2836: aload_0
    //   2837: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2842: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   2847: iload #5
    //   2849: iload #8
    //   2851: iconst_0
    //   2852: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   2857: aload_0
    //   2858: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2863: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2868: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   2873: aload_0
    //   2874: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2879: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   2884: iload #5
    //   2886: iload #8
    //   2888: iconst_0
    //   2889: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   2894: aload_0
    //   2895: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2900: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2905: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   2910: goto -> 1939
    //   2913: ldc_w 440254851
    //   2916: ldc_w -1447424979
    //   2919: ldc_w 1496145116
    //   2922: ishr
    //   2923: ishl
    //   2924: ldc_w 909398613
    //   2927: ior
    //   2928: ldc_w -155887659
    //   2931: iand
    //   2932: istore #12
    //   2934: goto -> 2449
    //   2937: ldc_w -958449215
    //   2940: ldc_w 1255078787
    //   2943: ishr
    //   2944: ldc_w 1428051786
    //   2947: ixor
    //   2948: istore #12
    //   2950: goto -> 1066
    //   2953: aload_0
    //   2954: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2959: astore_3
    //   2960: aload_3
    //   2961: ldc_w -2000599296
    //   2964: dup
    //   2965: isub
    //   2966: iconst_0
    //   2967: ixor
    //   2968: ldc_w '〞뀘'
    //   2971: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2976: checkcast java/lang/StringBuilder
    //   2979: goto -> 953
    //   2982: aload_0
    //   2983: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2988: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2993: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   2998: aload_0
    //   2999: bipush #10
    //   3001: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   3006: return
    //   3007: ldc_w 653684780
    //   3010: dup
    //   3011: ishr
    //   3012: ldc_w -458387367
    //   3015: ixor
    //   3016: istore #12
    //   3018: goto -> 3800
    //   3021: ldc_w -2141474467
    //   3024: ldc_w 2051524799
    //   3027: ior
    //   3028: ldc_w -1927700894
    //   3031: ixor
    //   3032: istore #12
    //   3034: goto -> 2449
    //   3037: iload #9
    //   3039: aload #6
    //   3041: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   3046: if_icmpge -> 5054
    //   3049: aload_0
    //   3050: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3055: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   3060: iload #5
    //   3062: aload #6
    //   3064: iload #9
    //   3066: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   3071: checkcast java/lang/Integer
    //   3074: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   3079: iconst_0
    //   3080: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   3085: aload_0
    //   3086: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3091: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   3096: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   3101: iinc #9, 1
    //   3104: goto -> 2130
    //   3107: iinc #6, 1
    //   3110: goto -> 3326
    //   3113: ldc_w -542027554
    //   3116: dup
    //   3117: iadd
    //   3118: ldc_w -366850217
    //   3121: ixor
    //   3122: istore #12
    //   3124: goto -> 1316
    //   3127: aload_0
    //   3128: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3133: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   3138: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   3143: iload #5
    //   3145: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   3150: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   3155: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   3160: ifne -> 2913
    //   3163: iconst_0
    //   3164: istore_3
    //   3165: goto -> 4131
    //   3168: swap
    //   3169: ldc_w -588491367
    //   3172: ldc_w 958405253
    //   3175: imul
    //   3176: bipush #6
    //   3178: ior
    //   3179: ldc_w 1075856518
    //   3182: iand
    //   3183: dup2
    //   3184: if_icmpge -> 1902
    //   3187: pop
    //   3188: dup2
    //   3189: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3194: sipush #142
    //   3197: ixor
    //   3198: bipush #76
    //   3200: iadd
    //   3201: sipush #138
    //   3204: iadd
    //   3205: dup
    //   3206: ldc 32768
    //   3208: iand
    //   3209: bipush #15
    //   3211: ishr
    //   3212: swap
    //   3213: iconst_1
    //   3214: ishl
    //   3215: ior
    //   3216: dup
    //   3217: ldc_w 65520
    //   3220: iand
    //   3221: iconst_4
    //   3222: ishr
    //   3223: swap
    //   3224: bipush #12
    //   3226: ishl
    //   3227: ior
    //   3228: i2c
    //   3229: dup
    //   3230: dup2_x2
    //   3231: pop2
    //   3232: dup2_x2
    //   3233: dup2_x1
    //   3234: pop2
    //   3235: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3240: pop
    //   3241: ldc_w 424330020
    //   3244: ldc_w -208151560
    //   3247: iushr
    //   3248: iconst_0
    //   3249: ior
    //   3250: ldc_w 1254410279
    //   3253: iand
    //   3254: iadd
    //   3255: swap
    //   3256: goto -> 3168
    //   3259: ldc_w -1342079434
    //   3262: ldc_w 435236159
    //   3265: iushr
    //   3266: ldc_w 1746492824
    //   3269: ior
    //   3270: ldc_w 1855676414
    //   3273: iand
    //   3274: istore #12
    //   3276: goto -> 2004
    //   3279: aload_0
    //   3280: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3285: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_634;
    //   3290: aload_3
    //   3291: astore #11
    //   3293: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   3298: checkcast java/lang/StringBuilder
    //   3301: ldc_w 272030181
    //   3304: ldc_w -1620152949
    //   3307: ishl
    //   3308: ldc_w -1227937792
    //   3311: ixor
    //   3312: ldc_w 'Ȭȴ˄˜ȴ¤'
    //   3315: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3320: checkcast java/lang/StringBuilder
    //   3323: goto -> 3168
    //   3326: ldc_w 770017001
    //   3329: dup
    //   3330: imul
    //   3331: ldc_w -241636090
    //   3334: ixor
    //   3335: istore #12
    //   3337: goto -> 3748
    //   3340: ldc_w -1796037033
    //   3343: ldc_w -1594958801
    //   3346: dup2
    //   3347: imul
    //   3348: ixor
    //   3349: ior
    //   3350: ldc_w 1264721186
    //   3353: ior
    //   3354: ldc_w -873464405
    //   3357: iand
    //   3358: istore #12
    //   3360: goto -> 2256
    //   3363: ldc_w 1343254131
    //   3366: ldc_w 633189249
    //   3369: ishl
    //   3370: ldc_w 532827545
    //   3373: ixor
    //   3374: istore #12
    //   3376: goto -> 23
    //   3379: aload_0
    //   3380: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3385: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   3390: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   3395: aload_0
    //   3396: sipush #1200
    //   3399: aload_0
    //   3400: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   3405: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   3410: imul
    //   3411: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   3416: goto -> 3904
    //   3419: ldc_w -1826423947
    //   3422: ldc_w -474883198
    //   3425: ldc_w -449627088
    //   3428: ishl
    //   3429: ixor
    //   3430: ldc_w 1450871367
    //   3433: ixor
    //   3434: istore #12
    //   3436: goto -> 4457
    //   3439: aload #7
    //   3441: aload #9
    //   3443: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   3448: ifeq -> 4821
    //   3451: aload #6
    //   3453: iload #8
    //   3455: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   3460: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   3465: pop
    //   3466: goto -> 4821
    //   3469: ldc_w 2180867
    //   3472: ldc_w -868119383
    //   3475: isub
    //   3476: ldc_w 455441887
    //   3479: ixor
    //   3480: istore #12
    //   3482: goto -> 4457
    //   3485: ldc_w -1015150759
    //   3488: ldc_w -202653304
    //   3491: iand
    //   3492: ldc_w -1235247276
    //   3495: ixor
    //   3496: istore #12
    //   3498: goto -> 4457
    //   3501: aload_0
    //   3502: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3507: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   3512: aload_0
    //   3513: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3518: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   3523: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   3528: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   3533: bipush #47
    //   3535: iconst_1
    //   3536: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   3541: aload_0
    //   3542: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3547: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   3552: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   3557: aload_0
    //   3558: iconst_5
    //   3559: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   3564: return
    //   3565: aload_0
    //   3566: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3571: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   3576: ifnonnull -> 3
    //   3579: return
    //   3580: iload #12
    //   3582: ldc_w 553194977
    //   3585: iadd
    //   3586: ldc_w 2065622309
    //   3589: isub
    //   3590: ldc_w 445570177
    //   3593: isub
    //   3594: ldc_w 1381244840
    //   3597: iadd
    //   3598: ldc_w 2110904819
    //   3601: ixor
    //   3602: ldc_w 939613615
    //   3605: ixor
    //   3606: lookupswitch default -> 2150, -1500793253 -> 1055, 844226329 -> 2150
    //   3632: iload #6
    //   3634: bipush #44
    //   3636: if_icmpge -> 1467
    //   3639: aload_2
    //   3640: iload #6
    //   3642: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   3647: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   3652: astore #7
    //   3654: aload #7
    //   3656: aload_0
    //   3657: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   3662: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   3667: ifne -> 3340
    //   3670: goto -> 4839
    //   3673: aload_0
    //   3674: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   3679: ifeq -> 2570
    //   3682: aload_0
    //   3683: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3688: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   3693: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   3698: instanceof net/minecraft/class_1707
    //   3701: ifne -> 2570
    //   3704: aload_0
    //   3705: iconst_0
    //   3706: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   3711: aload_0
    //   3712: iconst_0
    //   3713: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   3718: aload_0
    //   3719: iconst_0
    //   3720: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   3725: aload_0
    //   3726: bipush #40
    //   3728: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   3733: return
    //   3734: ldc_w -1986910376
    //   3737: dup
    //   3738: iushr
    //   3739: ldc_w -524574600
    //   3742: ixor
    //   3743: istore #12
    //   3745: goto -> 2449
    //   3748: iload #12
    //   3750: ldc_w 476977994
    //   3753: isub
    //   3754: ldc_w 1174408657
    //   3757: isub
    //   3758: ldc_w 285933439
    //   3761: iadd
    //   3762: ldc_w 997298506
    //   3765: ixor
    //   3766: ldc_w 1248452699
    //   3769: iadd
    //   3770: ldc_w 528930623
    //   3773: ixor
    //   3774: lookupswitch default -> 1275, -1174052522 -> 1275, 1164354995 -> 3632
    //   3800: iload #12
    //   3802: ldc_w 1413834295
    //   3805: isub
    //   3806: ldc_w 1065308841
    //   3809: ixor
    //   3810: ldc_w 2045822817
    //   3813: isub
    //   3814: ldc_w 1537821867
    //   3817: ixor
    //   3818: ldc_w 1282771968
    //   3821: isub
    //   3822: ldc_w 1754476554
    //   3825: isub
    //   3826: lookupswitch default -> 2357, -1182561060 -> 4041, 1860917827 -> 2357
    //   3852: iload #12
    //   3854: ldc_w 1214463836
    //   3857: ixor
    //   3858: ldc_w 1391877606
    //   3861: ixor
    //   3862: ldc_w 1438559124
    //   3865: iadd
    //   3866: ldc_w 1197524481
    //   3869: isub
    //   3870: ldc_w 70844005
    //   3873: iadd
    //   3874: ldc_w 1015764712
    //   3877: isub
    //   3878: lookupswitch default -> 490, -2111416995 -> 490, 1401886300 -> 2982
    //   3904: return
    //   3905: ldc_w 732868033
    //   3908: ldc_w 839102455
    //   3911: ixor
    //   3912: ldc_w 207192449
    //   3915: ixor
    //   3916: istore #12
    //   3918: goto -> 812
    //   3921: aload_0
    //   3922: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3927: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   3932: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792$class_9635;
    //   3937: astore #4
    //   3939: aload_3
    //   3940: aload #4
    //   3942: aload_0
    //   3943: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3948: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   3953: <illegal opcode> JNT : ()Lnet/minecraft/class_1836$class_1837;
    //   3958: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   3963: astore #5
    //   3965: aload #5
    //   3967: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   3972: astore #6
    //   3974: goto -> 545
    //   3977: aload_0
    //   3978: iconst_1
    //   3979: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   3984: aload_0
    //   3985: iconst_0
    //   3986: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   3991: aload_0
    //   3992: iconst_0
    //   3993: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   3998: aload_0
    //   3999: iconst_5
    //   4000: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   4005: return
    //   4006: aload_0
    //   4007: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   4012: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   4017: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   4022: dconst_0
    //   4023: dcmpl
    //   4024: ifle -> 561
    //   4027: aload_0
    //   4028: aload #7
    //   4030: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   4035: ifne -> 561
    //   4038: goto -> 4839
    //   4041: swap
    //   4042: ldc_w -1854104960
    //   4045: ldc_w -545565380
    //   4048: iand
    //   4049: ldc_w -1854402555
    //   4052: ixor
    //   4053: dup2
    //   4054: if_icmpge -> 3259
    //   4057: pop
    //   4058: dup2
    //   4059: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   4064: dup
    //   4065: ldc_w 65408
    //   4068: iand
    //   4069: bipush #7
    //   4071: ishr
    //   4072: swap
    //   4073: bipush #9
    //   4075: ishl
    //   4076: ior
    //   4077: dup
    //   4078: ldc 65528
    //   4080: iand
    //   4081: iconst_3
    //   4082: ishr
    //   4083: swap
    //   4084: bipush #13
    //   4086: ishl
    //   4087: ior
    //   4088: sipush #172
    //   4091: ixor
    //   4092: bipush #85
    //   4094: isub
    //   4095: sipush #132
    //   4098: iadd
    //   4099: i2c
    //   4100: dup
    //   4101: dup2_x2
    //   4102: pop2
    //   4103: dup2_x2
    //   4104: dup2_x1
    //   4105: pop2
    //   4106: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   4111: pop
    //   4112: ldc_w 2073107372
    //   4115: dup
    //   4116: iushr
    //   4117: iconst_0
    //   4118: ior
    //   4119: ldc_w 2133345801
    //   4122: iand
    //   4123: iadd
    //   4124: swap
    //   4125: goto -> 3007
    //   4128: goto -> 1698
    //   4131: ldc_w 731976660
    //   4134: ldc_w 1410329391
    //   4137: isub
    //   4138: ldc_w -1097992569
    //   4141: ixor
    //   4142: istore #12
    //   4144: goto -> 2449
    //   4147: ldc_w 1126139661
    //   4150: ldc_w 1419067740
    //   4153: ixor
    //   4154: ldc_w -1990122142
    //   4157: ior
    //   4158: ldc_w -639242262
    //   4161: iand
    //   4162: istore #12
    //   4164: goto -> 3580
    //   4167: ldc_w 143615516
    //   4170: ldc_w -170469203
    //   4173: isub
    //   4174: ldc_w 143637514
    //   4177: ior
    //   4178: ldc_w 1019198910
    //   4181: iand
    //   4182: istore #12
    //   4184: goto -> 1316
    //   4187: ldc_w -2122286542
    //   4190: dup
    //   4191: iushr
    //   4192: ldc_w 1729555382
    //   4195: ior
    //   4196: ldc_w 2000677879
    //   4199: iand
    //   4200: istore #12
    //   4202: goto -> 3852
    //   4205: iload #12
    //   4207: ldc_w 1460513918
    //   4210: ixor
    //   4211: ldc_w 2121416187
    //   4214: ixor
    //   4215: ldc_w 1032736873
    //   4218: ixor
    //   4219: ldc_w 46667132
    //   4222: iadd
    //   4223: ldc_w 182220530
    //   4226: ixor
    //   4227: ldc_w 1835721775
    //   4230: ixor
    //   4231: lookupswitch default -> 2953, -317179321 -> 2953, 563110356 -> 1627, 1930760221 -> 4859
    //   4264: ldc_w -757657240
    //   4267: ldc_w -1807085124
    //   4270: ishl
    //   4271: ldc_w 593109589
    //   4274: ior
    //   4275: ldc_w -1487145385
    //   4278: iand
    //   4279: istore #12
    //   4281: goto -> 23
    //   4284: aload #6
    //   4286: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   4291: ifeq -> 2937
    //   4294: aload #6
    //   4296: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   4301: checkcast net/minecraft/class_2561
    //   4304: astore #7
    //   4306: aload #7
    //   4308: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   4313: astore #8
    //   4315: aload #8
    //   4317: ldc_w 2078440359
    //   4320: ldc_w -1636856897
    //   4323: imul
    //   4324: ldc_w 377941657
    //   4327: ixor
    //   4328: ldc_w 'ࢼ೼ർග̜ࢼ೼೜஼฼̜ज஼൜̜࠼ග஼಼'
    //   4331: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   4336: checkcast java/lang/StringBuilder
    //   4339: goto -> 4567
    //   4342: aload_0
    //   4343: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   4348: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   4353: ifeq -> 4147
    //   4356: aload_0
    //   4357: aload_2
    //   4358: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   4363: istore_3
    //   4364: iload_3
    //   4365: aload_0
    //   4366: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   4371: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   4376: if_icmplt -> 4147
    //   4379: aload_0
    //   4380: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   4385: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   4390: aload_0
    //   4391: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   4396: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   4401: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   4406: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   4411: bipush #48
    //   4413: iconst_0
    //   4414: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   4419: aload_0
    //   4420: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   4425: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   4430: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   4435: aload_0
    //   4436: iconst_1
    //   4437: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   4442: aload_0
    //   4443: iconst_0
    //   4444: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   4449: aload_0
    //   4450: iconst_5
    //   4451: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   4456: return
    //   4457: iload #12
    //   4459: ldc_w 222791734
    //   4462: ixor
    //   4463: ldc_w 1092596750
    //   4466: iadd
    //   4467: ldc_w 444248625
    //   4470: ixor
    //   4471: ldc_w 1694739653
    //   4474: ixor
    //   4475: ldc_w 681405785
    //   4478: ixor
    //   4479: ldc_w 2112100422
    //   4482: isub
    //   4483: lookupswitch default -> 1837, -2055879047 -> 1037, -1724244809 -> 1837, -1286252506 -> 456, 1888592271 -> 239
    //   4524: aload_0
    //   4525: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   4530: aload_0
    //   4531: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   4536: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   4541: if_icmplt -> 1239
    //   4544: aload_0
    //   4545: iconst_1
    //   4546: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   4551: aload_0
    //   4552: iconst_0
    //   4553: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   4558: aload_0
    //   4559: bipush #40
    //   4561: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   4566: return
    //   4567: swap
    //   4568: ldc_w 1421462506
    //   4571: ldc_w -2111728351
    //   4574: dup2
    //   4575: iushr
    //   4576: iand
    //   4577: iadd
    //   4578: bipush #18
    //   4580: ior
    //   4581: ldc_w 671090391
    //   4584: iand
    //   4585: dup2
    //   4586: if_icmpge -> 399
    //   4589: pop
    //   4590: dup2
    //   4591: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   4596: dup
    //   4597: ldc 65528
    //   4599: iand
    //   4600: iconst_3
    //   4601: ishr
    //   4602: swap
    //   4603: bipush #13
    //   4605: ishl
    //   4606: ior
    //   4607: dup
    //   4608: ldc 32768
    //   4610: iand
    //   4611: bipush #15
    //   4613: ishr
    //   4614: swap
    //   4615: iconst_1
    //   4616: ishl
    //   4617: ior
    //   4618: bipush #57
    //   4620: iadd
    //   4621: dup
    //   4622: ldc 65535
    //   4624: iand
    //   4625: iconst_0
    //   4626: ishr
    //   4627: swap
    //   4628: bipush #16
    //   4630: ishl
    //   4631: ior
    //   4632: dup
    //   4633: ldc 65528
    //   4635: iand
    //   4636: iconst_3
    //   4637: ishr
    //   4638: swap
    //   4639: bipush #13
    //   4641: ishl
    //   4642: ior
    //   4643: i2c
    //   4644: dup
    //   4645: dup2_x2
    //   4646: pop2
    //   4647: dup2_x2
    //   4648: dup2_x1
    //   4649: pop2
    //   4650: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   4655: pop
    //   4656: ldc_w -359748768
    //   4659: ldc_w 729579012
    //   4662: ishl
    //   4663: ldc_w -1461012991
    //   4666: ixor
    //   4667: iadd
    //   4668: swap
    //   4669: goto -> 4567
    //   4672: aload_0
    //   4673: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   4678: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   4683: aload_0
    //   4684: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   4689: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   4694: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   4699: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   4704: iload #6
    //   4706: iconst_1
    //   4707: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   4712: aload_0
    //   4713: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   4718: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   4723: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   4728: aload_0
    //   4729: bipush #10
    //   4731: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   4736: return
    //   4737: aload_2
    //   4738: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   4743: iconst_3
    //   4744: if_icmpne -> 1259
    //   4747: aload_0
    //   4748: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   4753: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   4758: aload_0
    //   4759: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   4764: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   4769: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   4774: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   4779: bipush #15
    //   4781: iconst_1
    //   4782: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   4787: aload_0
    //   4788: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   4793: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   4798: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   4803: aload_0
    //   4804: iconst_1
    //   4805: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   4810: aload_0
    //   4811: bipush #10
    //   4813: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   4818: goto -> 1259
    //   4821: ldc_w 2121976228
    //   4824: dup
    //   4825: isub
    //   4826: ldc_w -1130697483
    //   4829: ior
    //   4830: ldc_w -1113919755
    //   4833: iand
    //   4834: istore #12
    //   4836: goto -> 1316
    //   4839: ldc_w 1502619272
    //   4842: ldc_w 262145340
    //   4845: ishr
    //   4846: ldc_w -1001472166
    //   4849: ior
    //   4850: ldc_w -940589218
    //   4853: iand
    //   4854: istore #12
    //   4856: goto -> 2256
    //   4859: <illegal opcode> JNT : ()Lnet/minecraft/class_3675$class_307;
    //   4864: iconst_1
    //   4865: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_3675$class_306;
    //   4870: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   4875: aload_0
    //   4876: bipush #20
    //   4878: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   4883: return
    //   4884: aload_2
    //   4885: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   4890: iconst_4
    //   4891: if_icmpne -> 2738
    //   4894: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   4899: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   4904: istore_3
    //   4905: iload_3
    //   4906: ifle -> 4187
    //   4909: aload_0
    //   4910: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   4915: ifeq -> 4948
    //   4918: iload_3
    //   4919: bipush #36
    //   4921: if_icmpne -> 4948
    //   4924: aload_0
    //   4925: iconst_0
    //   4926: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   4931: aload_0
    //   4932: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   4937: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   4942: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   4947: return
    //   4948: ldc_w 356254905
    //   4951: ldc_w 72705148
    //   4954: iushr
    //   4955: ldc_w -1232098570
    //   4958: ior
    //   4959: ldc_w -4211721
    //   4962: iand
    //   4963: istore #12
    //   4965: goto -> 3852
    //   4968: ldc_w 424656262
    //   4971: ldc_w 1680047402
    //   4974: iushr
    //   4975: ldc_w -1586784144
    //   4978: ior
    //   4979: ldc_w -403703310
    //   4982: iand
    //   4983: istore #12
    //   4985: goto -> 2449
    //   4988: aload_0
    //   4989: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   4994: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   4999: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   5004: bipush #48
    //   5006: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   5011: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   5016: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   5021: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   5026: ifne -> 1964
    //   5029: aload_0
    //   5030: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   5035: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   5040: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   5045: aload_0
    //   5046: bipush #20
    //   5048: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   5053: return
    //   5054: ldc_w -1495785011
    //   5057: ldc_w -1975675511
    //   5060: dup2
    //   5061: iadd
    //   5062: ior
    //   5063: ixor
    //   5064: ldc_w 171051052
    //   5067: ior
    //   5068: ldc_w 1782468030
    //   5071: iand
    //   5072: istore #12
    //   5074: goto -> 588
  }
  
  public int as(class_1707 paramclass_1707) {
    // Byte code:
    //   0: goto -> 126
    //   3: iload #9
    //   5: ldc_w 693916877
    //   8: isub
    //   9: ldc_w 749455249
    //   12: iadd
    //   13: ldc_w 1792226752
    //   16: isub
    //   17: ldc_w 1569708995
    //   20: ixor
    //   21: ldc_w 1988966773
    //   24: isub
    //   25: ldc_w 1506231131
    //   28: isub
    //   29: lookupswitch default -> 148, -1697335610 -> 148, -371250334 -> 150
    //   56: aload_0
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792$class_9635;
    //   72: astore_3
    //   73: aload_2
    //   74: aload_3
    //   75: aload_0
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   86: <illegal opcode> JNT : ()Lnet/minecraft/class_1836$class_1837;
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   96: astore #4
    //   98: aload #4
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   105: astore #5
    //   107: goto -> 110
    //   110: ldc_w 1928012303
    //   113: ldc_w 1940241892
    //   116: ishr
    //   117: ldc_w 1215202509
    //   120: ixor
    //   121: istore #9
    //   123: goto -> 3
    //   126: ldc_w -1450832885
    //   129: istore #9
    //   131: goto -> 205
    //   134: ldc_w -1620312449
    //   137: dup
    //   138: iushr
    //   139: ldc_w -1641370800
    //   142: ixor
    //   143: istore #9
    //   145: goto -> 3
    //   148: iconst_m1
    //   149: ireturn
    //   150: aload #5
    //   152: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   157: ifeq -> 134
    //   160: aload #5
    //   162: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   167: checkcast net/minecraft/class_2561
    //   170: astore #6
    //   172: aload_0
    //   173: aload #6
    //   175: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   180: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    //   185: astore #7
    //   187: aload_0
    //   188: aload #7
    //   190: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   195: istore #8
    //   197: iload #8
    //   199: iflt -> 235
    //   202: iload #8
    //   204: ireturn
    //   205: aload_1
    //   206: bipush #49
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   213: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   218: astore_2
    //   219: aload_2
    //   220: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   225: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   230: ifeq -> 56
    //   233: iconst_m1
    //   234: ireturn
    //   235: goto -> 110
  }
  
  public String ptv(String paramString) {
    // Byte code:
    //   0: goto -> 56
    //   3: iload_2
    //   4: ldc_w 1156242608
    //   7: isub
    //   8: ldc_w 820349235
    //   11: isub
    //   12: ldc_w 85880489
    //   15: iadd
    //   16: ldc_w 812615256
    //   19: iadd
    //   20: ldc_w 739446423
    //   23: ixor
    //   24: ldc_w 2004538305
    //   27: iadd
    //   28: lookupswitch default -> 196, -1750639600 -> 63, -75317669 -> 196
    //   56: ldc_w 199230952
    //   59: istore_2
    //   60: goto -> 371
    //   63: swap
    //   64: ldc_w -208841532
    //   67: ldc_w 1875430188
    //   70: iand
    //   71: ldc_w 1669873686
    //   74: ixor
    //   75: dup2
    //   76: if_icmpge -> 379
    //   79: pop
    //   80: dup2
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   86: sipush #143
    //   89: ixor
    //   90: dup
    //   91: ldc 65528
    //   93: iand
    //   94: iconst_3
    //   95: ishr
    //   96: swap
    //   97: bipush #13
    //   99: ishl
    //   100: ior
    //   101: sipush #143
    //   104: isub
    //   105: sipush #155
    //   108: ixor
    //   109: dup
    //   110: ldc 65534
    //   112: iand
    //   113: iconst_1
    //   114: ishr
    //   115: swap
    //   116: bipush #15
    //   118: ishl
    //   119: ior
    //   120: i2c
    //   121: dup
    //   122: dup2_x2
    //   123: pop2
    //   124: dup2_x2
    //   125: dup2_x1
    //   126: pop2
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   132: pop
    //   133: ldc_w 1071946184
    //   136: ldc_w 1340561076
    //   139: ldc_w 1834363345
    //   142: ishr
    //   143: imul
    //   144: iconst_1
    //   145: ior
    //   146: ldc_w 67111207
    //   149: iand
    //   150: iadd
    //   151: swap
    //   152: goto -> 409
    //   155: pop2
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   161: ldc_w ''
    //   164: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    //   169: areturn
    //   170: aload_1
    //   171: ldc_w -1286847317
    //   174: ldc_w -342375393
    //   177: ixor
    //   178: ldc_w 1490780340
    //   181: ixor
    //   182: ldc_w '쀩쀖\\f䀋䀎䀘䀋耙쀚䀋쀛耜䀗'
    //   185: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   190: checkcast java/lang/StringBuilder
    //   193: goto -> 356
    //   196: swap
    //   197: ldc_w -634637246
    //   200: dup
    //   201: dup
    //   202: ior
    //   203: ior
    //   204: ldc_w -634637233
    //   207: ixor
    //   208: dup2
    //   209: if_icmpge -> 394
    //   212: pop
    //   213: dup2
    //   214: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   219: dup
    //   220: ldc_w 61440
    //   223: iand
    //   224: bipush #12
    //   226: ishr
    //   227: swap
    //   228: iconst_4
    //   229: ishl
    //   230: ior
    //   231: dup
    //   232: ldc 57344
    //   234: iand
    //   235: bipush #13
    //   237: ishr
    //   238: swap
    //   239: iconst_3
    //   240: ishl
    //   241: ior
    //   242: dup
    //   243: ldc 57344
    //   245: iand
    //   246: bipush #13
    //   248: ishr
    //   249: swap
    //   250: iconst_3
    //   251: ishl
    //   252: ior
    //   253: dup
    //   254: ldc 65532
    //   256: iand
    //   257: iconst_2
    //   258: ishr
    //   259: swap
    //   260: bipush #14
    //   262: ishl
    //   263: ior
    //   264: dup
    //   265: ldc_w 65472
    //   268: iand
    //   269: bipush #6
    //   271: ishr
    //   272: swap
    //   273: bipush #10
    //   275: ishl
    //   276: ior
    //   277: i2c
    //   278: dup
    //   279: dup2_x2
    //   280: pop2
    //   281: dup2_x2
    //   282: dup2_x1
    //   283: pop2
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   289: pop
    //   290: ldc_w 483026757
    //   293: ldc_w -1237099708
    //   296: ishl
    //   297: ldc_w -861506479
    //   300: ixor
    //   301: iadd
    //   302: swap
    //   303: goto -> 356
    //   306: iload_2
    //   307: ldc_w 850611343
    //   310: iadd
    //   311: ldc_w 698837217
    //   314: iadd
    //   315: ldc_w 1138611310
    //   318: isub
    //   319: ldc_w 408853674
    //   322: isub
    //   323: ldc_w 585560926
    //   326: isub
    //   327: ldc_w 1528326110
    //   330: isub
    //   331: lookupswitch default -> 155, 1202277043 -> 155, 1866843849 -> 424
    //   356: ldc_w -998570199
    //   359: ldc_w 1344673836
    //   362: isub
    //   363: ldc_w -1677477358
    //   366: ixor
    //   367: istore_2
    //   368: goto -> 3
    //   371: aload_1
    //   372: ifnonnull -> 170
    //   375: ldc_w ''
    //   378: areturn
    //   379: ldc_w 512670962
    //   382: ldc_w 2112194821
    //   385: iushr
    //   386: ldc_w -981592976
    //   389: ixor
    //   390: istore_2
    //   391: goto -> 306
    //   394: ldc_w 561197169
    //   397: ldc_w -1069923417
    //   400: ixor
    //   401: ldc_w 208645755
    //   404: ixor
    //   405: istore_2
    //   406: goto -> 306
    //   409: ldc_w 2091675133
    //   412: ldc_w -1889181934
    //   415: ishl
    //   416: ldc_w -76154950
    //   419: ixor
    //   420: istore_2
    //   421: goto -> 3
    //   424: pop2
    //   425: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   430: ldc_w ''
    //   433: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    //   438: ldc_w -964291463
    //   441: ldc_w 1621568551
    //   444: dup
    //   445: ixor
    //   446: ior
    //   447: ldc_w -964291463
    //   450: ixor
    //   451: ldc_w 'ԟ࢏೟೟׏ಯկ೟ਏ୏ߏਏ޿ٯਏدࣿԏ'
    //   454: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   459: checkcast java/lang/StringBuilder
    //   462: goto -> 409
  }
  
  public int tb(String paramString) {
    // Byte code:
    //   0: goto -> 267
    //   3: ldc_w 2054220807
    //   6: ldc_w 1701278694
    //   9: ldc_w 1605226549
    //   12: ixor
    //   13: ixor
    //   14: ldc_w -1281359864
    //   17: ior
    //   18: ldc_w -1279700610
    //   21: iand
    //   22: istore #5
    //   24: goto -> 182
    //   27: aload_3
    //   28: iconst_1
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/String;
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   39: goto -> 42
    //   42: ireturn
    //   43: iconst_m1
    //   44: ireturn
    //   45: astore #4
    //   47: iconst_m1
    //   48: ireturn
    //   49: pop2
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/regex/Pattern;
    //   60: astore_2
    //   61: aload_2
    //   62: aload_1
    //   63: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/regex/Matcher;
    //   68: astore_3
    //   69: aload_3
    //   70: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   75: ifeq -> 81
    //   78: goto -> 3
    //   81: ldc_w -1520236339
    //   84: ldc_w 107386176
    //   87: iushr
    //   88: ldc_w 1354838741
    //   91: ixor
    //   92: istore #5
    //   94: goto -> 182
    //   97: swap
    //   98: ldc_w 1294322622
    //   101: ldc_w 77491687
    //   104: ishl
    //   105: ldc_w -1830428922
    //   108: ixor
    //   109: dup2
    //   110: if_icmpge -> 49
    //   113: pop
    //   114: dup2
    //   115: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   120: sipush #254
    //   123: ixor
    //   124: sipush #129
    //   127: ixor
    //   128: dup
    //   129: ldc 57344
    //   131: iand
    //   132: bipush #13
    //   134: ishr
    //   135: swap
    //   136: iconst_3
    //   137: ishl
    //   138: ior
    //   139: bipush #101
    //   141: iadd
    //   142: dup
    //   143: ldc 65528
    //   145: iand
    //   146: iconst_3
    //   147: ishr
    //   148: swap
    //   149: bipush #13
    //   151: ishl
    //   152: ior
    //   153: i2c
    //   154: dup
    //   155: dup2_x2
    //   156: pop2
    //   157: dup2_x2
    //   158: dup2_x1
    //   159: pop2
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   165: pop
    //   166: ldc_w 455160334
    //   169: ldc_w -1946399029
    //   172: ior
    //   173: ldc_w -1677885746
    //   176: ixor
    //   177: iadd
    //   178: swap
    //   179: goto -> 97
    //   182: iload #5
    //   184: ldc_w 466638575
    //   187: iadd
    //   188: ldc_w 1180954329
    //   191: iadd
    //   192: ldc_w 461649510
    //   195: iadd
    //   196: ldc_w 1559079684
    //   199: ixor
    //   200: ldc_w 654027040
    //   203: ixor
    //   204: ldc_w 583921530
    //   207: iadd
    //   208: lookupswitch default -> 27, 739943388 -> 43, 1848946472 -> 27
    //   236: ldc_w -2121084833
    //   239: ldc_w -474328621
    //   242: isub
    //   243: ldc_w -1646756212
    //   246: ixor
    //   247: ldc_w '恤怰怨恡恣恧'
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   255: checkcast java/lang/StringBuilder
    //   258: goto -> 97
    //   261: aload_1
    //   262: ifnonnull -> 236
    //   265: iconst_m1
    //   266: ireturn
    //   267: ldc_w 954557662
    //   270: istore #5
    //   272: goto -> 261
    // Exception table:
    //   from	to	target	type
    //   3	42	45	java/lang/NumberFormatException
  }
  
  public boolean ckz(class_1799 paramclass_1799) {
    // Byte code:
    //   0: goto -> 64
    //   3: goto -> 270
    //   6: iconst_0
    //   7: goto -> 10
    //   10: ireturn
    //   11: iload #14
    //   13: ldc_w 393705963
    //   16: iadd
    //   17: ldc_w 832778940
    //   20: iadd
    //   21: ldc_w 1761424202
    //   24: iadd
    //   25: ldc_w 1248809197
    //   28: isub
    //   29: ldc_w 431422479
    //   32: iadd
    //   33: ldc_w 181606862
    //   36: iadd
    //   37: lookupswitch default -> 72, -1850135695 -> 72, -779842665 -> 216
    //   64: ldc_w -527690317
    //   67: istore #14
    //   69: goto -> 218
    //   72: aload #4
    //   74: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   79: ifeq -> 196
    //   82: aload #4
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   89: checkcast net/minecraft/class_2561
    //   92: astore #5
    //   94: aload_0
    //   95: aload #5
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   102: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    //   107: astore #6
    //   109: <illegal opcode> JNT : ()Ljava/util/regex/Pattern;
    //   114: aload #6
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/regex/Matcher;
    //   121: astore #7
    //   123: aload #7
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   130: ifeq -> 3
    //   133: aload #7
    //   135: iconst_1
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/String;
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   146: dstore #8
    //   148: aload #7
    //   150: iconst_2
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/String;
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   161: dstore #10
    //   163: dload #10
    //   165: dload #8
    //   167: dsub
    //   168: dstore #12
    //   170: dload #12
    //   172: aload_0
    //   173: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   178: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   183: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   188: dcmpl
    //   189: iflt -> 6
    //   192: iconst_1
    //   193: goto -> 10
    //   196: ldc_w -1860703146
    //   199: ldc_w -1665670913
    //   202: ishl
    //   203: ldc_w 1162995382
    //   206: ior
    //   207: ldc_w 1867902711
    //   210: iand
    //   211: istore #14
    //   213: goto -> 11
    //   216: iconst_1
    //   217: ireturn
    //   218: aload_0
    //   219: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   224: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   229: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792$class_9635;
    //   234: astore_2
    //   235: aload_1
    //   236: aload_2
    //   237: aload_0
    //   238: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   243: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   248: <illegal opcode> JNT : ()Lnet/minecraft/class_1836$class_1837;
    //   253: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   258: astore_3
    //   259: aload_3
    //   260: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   265: astore #4
    //   267: goto -> 270
    //   270: ldc_w -255486806
    //   273: ldc_w -1761189723
    //   276: imul
    //   277: ldc_w 75630208
    //   280: ior
    //   281: ldc_w 401526460
    //   284: iand
    //   285: istore #14
    //   287: goto -> 11
  }
  
  public class_1792 zt() {
    // Byte code:
    //   0: goto -> 15
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lmo;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   14: areturn
    //   15: goto -> 3
  }
  
  public String oy() {
    // Byte code:
    //   0: goto -> 154
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: areturn
    //   10: aload_0
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   16: astore_1
    //   17: aload_1
    //   18: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   28: ifeq -> 58
    //   31: ldc_w -60390295
    //   34: ldc_w 1266634746
    //   37: ishl
    //   38: iconst_0
    //   39: ior
    //   40: ldc_w 402675848
    //   43: iand
    //   44: ldc_w 'ￏ㿚ￚ뿗㿛'
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   52: checkcast java/lang/StringBuilder
    //   55: goto -> 70
    //   58: aload_1
    //   59: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2561;
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   69: areturn
    //   70: swap
    //   71: ldc_w -1786930288
    //   74: dup
    //   75: ior
    //   76: iconst_5
    //   77: ior
    //   78: ldc_w 1744970791
    //   81: iand
    //   82: dup2
    //   83: if_icmpge -> 3
    //   86: pop
    //   87: dup2
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   93: sipush #136
    //   96: iadd
    //   97: dup
    //   98: ldc 49152
    //   100: iand
    //   101: bipush #14
    //   103: ishr
    //   104: swap
    //   105: iconst_2
    //   106: ishl
    //   107: ior
    //   108: sipush #228
    //   111: isub
    //   112: dup
    //   113: iconst_0
    //   114: iand
    //   115: bipush #16
    //   117: ishr
    //   118: swap
    //   119: iconst_0
    //   120: ishl
    //   121: ior
    //   122: bipush #54
    //   124: isub
    //   125: i2c
    //   126: dup
    //   127: dup2_x2
    //   128: pop2
    //   129: dup2_x2
    //   130: dup2_x1
    //   131: pop2
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   137: pop
    //   138: ldc_w -2031840616
    //   141: ldc_w 1365190124
    //   144: isub
    //   145: ldc_w 897936557
    //   148: ixor
    //   149: iadd
    //   150: swap
    //   151: goto -> 70
    //   154: goto -> 10
  }
  
  static {
    // Byte code:
    //   0: ldc vb
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc_w -1728178523
    //   8: dup
    //   9: ior
    //   10: ldc_w -1728179044
    //   13: ixor
    //   14: anewarray java/lang/invoke/MethodHandle
    //   17: putstatic vb.xdc : [Ljava/lang/invoke/MethodHandle;
    //   20: goto -> 48
    //   23: ldc_w 1876149172
    //   26: ldc_w -711830727
    //   29: iadd
    //   30: ldc_w 1164318445
    //   33: ixor
    //   34: ldc_w '痒ꗕ뗕㗖헒뗒엕ꗒꗕꗔꗖ엔엖ᗔᗖ엕藒痒ꗕ뗕㗖헒뗒엕ꗒꗕꗔꗖ엔엖ᗔᗖ엕藒뗕◗闒㗔䗖뗖藖嗗䗖ᗗ䗖㗖'
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   42: checkcast java/lang/StringBuilder
    //   45: goto -> 51
    //   48: goto -> 23
    //   51: swap
    //   52: ldc_w 957630920
    //   55: ldc_w -2080491132
    //   58: ior
    //   59: ldc_w -1140950531
    //   62: ixor
    //   63: dup2
    //   64: if_icmpge -> 144
    //   67: pop
    //   68: dup2
    //   69: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   74: dup
    //   75: ldc_w 65520
    //   78: iand
    //   79: iconst_4
    //   80: ishr
    //   81: swap
    //   82: bipush #12
    //   84: ishl
    //   85: ior
    //   86: sipush #204
    //   89: iadd
    //   90: bipush #41
    //   92: isub
    //   93: dup
    //   94: ldc_w 61440
    //   97: iand
    //   98: bipush #12
    //   100: ishr
    //   101: swap
    //   102: iconst_4
    //   103: ishl
    //   104: ior
    //   105: dup
    //   106: ldc_w 61440
    //   109: iand
    //   110: bipush #12
    //   112: ishr
    //   113: swap
    //   114: iconst_4
    //   115: ishl
    //   116: ior
    //   117: i2c
    //   118: dup
    //   119: dup2_x2
    //   120: pop2
    //   121: dup2_x2
    //   122: dup2_x1
    //   123: pop2
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   129: pop
    //   130: ldc_w 1641254566
    //   133: dup
    //   134: iand
    //   135: ldc_w 1641254567
    //   138: ixor
    //   139: iadd
    //   140: swap
    //   141: goto -> 51
    //   144: pop2
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/regex/Pattern;
    //   155: putstatic vb.lbz : Ljava/util/regex/Pattern;
    //   158: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 747
    //   3: ishr
    //   4: swap
    //   5: bipush #10
    //   7: goto -> 414
    //   10: ishr
    //   11: swap
    //   12: bipush #13
    //   14: goto -> 622
    //   17: ldc_w 1034214411
    //   20: goto -> 683
    //   23: dup
    //   24: getstatic vb.xdc : [Ljava/lang/invoke/MethodHandle;
    //   27: swap
    //   28: iload #10
    //   30: goto -> 1135
    //   33: goto -> 974
    //   36: isub
    //   37: goto -> 344
    //   40: bipush #69
    //   42: goto -> 520
    //   45: ldc_w 1580131640
    //   48: goto -> 1061
    //   51: ldc_w 1173484890
    //   54: goto -> 778
    //   57: dup
    //   58: ldc 65528
    //   60: goto -> 264
    //   63: ldc_w 1642326588
    //   66: goto -> 323
    //   69: bipush #31
    //   71: isub
    //   72: goto -> 542
    //   75: iadd
    //   76: goto -> 775
    //   79: bipush #73
    //   81: goto -> 106
    //   84: ldc_w 1074281682
    //   87: goto -> 171
    //   90: ishl
    //   91: ior
    //   92: goto -> 687
    //   95: dup
    //   96: ldc_w 65472
    //   99: goto -> 209
    //   102: pop
    //   103: goto -> 1105
    //   106: ixor
    //   107: goto -> 1082
    //   110: ldc_w 1795213791
    //   113: goto -> 1360
    //   116: isub
    //   117: goto -> 254
    //   120: iconst_4
    //   121: ishr
    //   122: goto -> 139
    //   125: ldc_w 210679211
    //   128: goto -> 1034
    //   131: iadd
    //   132: goto -> 1169
    //   135: i2c
    //   136: goto -> 1208
    //   139: swap
    //   140: bipush #12
    //   142: ishl
    //   143: ior
    //   144: goto -> 786
    //   147: pop2
    //   148: invokevirtual toString : ()Ljava/lang/String;
    //   151: iconst_0
    //   152: ldc vb
    //   154: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   157: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   160: astore #7
    //   162: iload #4
    //   164: goto -> 63
    //   167: iadd
    //   168: goto -> 1070
    //   171: isub
    //   172: goto -> 189
    //   175: ixor
    //   176: goto -> 796
    //   179: isub
    //   180: goto -> 1370
    //   183: if_icmpge -> 485
    //   186: goto -> 1299
    //   189: ldc_w 1976370870
    //   192: goto -> 1394
    //   195: ishl
    //   196: goto -> 845
    //   199: iadd
    //   200: goto -> 219
    //   203: dup
    //   204: ldc 65532
    //   206: goto -> 985
    //   209: iand
    //   210: bipush #6
    //   212: goto -> 3
    //   215: iadd
    //   216: goto -> 400
    //   219: ldc_w 716891293
    //   222: goto -> 179
    //   225: ior
    //   226: goto -> 269
    //   229: aload_3
    //   230: iconst_4
    //   231: aaload
    //   232: checkcast java/lang/Integer
    //   235: invokevirtual intValue : ()I
    //   238: istore #10
    //   240: goto -> 853
    //   243: ishl
    //   244: ior
    //   245: goto -> 1409
    //   248: ldc_w 515005086
    //   251: goto -> 959
    //   254: ldc_w 459116040
    //   257: goto -> 384
    //   260: isub
    //   261: goto -> 693
    //   264: iand
    //   265: iconst_3
    //   266: goto -> 440
    //   269: dup
    //   270: goto -> 1376
    //   273: dup
    //   274: ldc 65528
    //   276: goto -> 1355
    //   279: bipush #116
    //   281: ixor
    //   282: goto -> 40
    //   285: i2c
    //   286: goto -> 406
    //   289: ishr
    //   290: swap
    //   291: bipush #6
    //   293: goto -> 243
    //   296: iand
    //   297: iconst_5
    //   298: goto -> 882
    //   301: dup2_x2
    //   302: pop2
    //   303: dup2_x2
    //   304: dup2_x1
    //   305: pop2
    //   306: invokevirtual setCharAt : (IC)V
    //   309: goto -> 1295
    //   312: dup
    //   313: ifnonnull -> 23
    //   316: goto -> 1382
    //   319: ixor
    //   320: goto -> 849
    //   323: iadd
    //   324: goto -> 646
    //   327: ldc_w -268262422
    //   330: goto -> 662
    //   333: sipush #242
    //   336: ixor
    //   337: goto -> 865
    //   340: ior
    //   341: goto -> 1450
    //   344: ldc_w 1173484890
    //   347: goto -> 815
    //   350: ldc_w 1675224635
    //   353: goto -> 327
    //   356: ishr
    //   357: swap
    //   358: bipush #12
    //   360: goto -> 195
    //   363: ishl
    //   364: ior
    //   365: goto -> 69
    //   368: iand
    //   369: iconst_2
    //   370: goto -> 1128
    //   373: swap
    //   374: aastore
    //   375: goto -> 1226
    //   378: ldc_w 1946240610
    //   381: goto -> 1002
    //   384: iadd
    //   385: goto -> 1254
    //   388: isub
    //   389: goto -> 916
    //   392: iand
    //   393: goto -> 614
    //   396: dup2
    //   397: goto -> 183
    //   400: ldc_w 1443268275
    //   403: goto -> 717
    //   406: dup
    //   407: goto -> 301
    //   410: ixor
    //   411: goto -> 699
    //   414: ishl
    //   415: ior
    //   416: goto -> 57
    //   419: ldc_w -599149186
    //   422: iushr
    //   423: goto -> 1111
    //   426: dup
    //   427: ldc_w 64512
    //   430: goto -> 1433
    //   433: sipush #170
    //   436: iadd
    //   437: goto -> 474
    //   440: ishr
    //   441: swap
    //   442: bipush #13
    //   444: goto -> 1212
    //   447: ldc_w 1034214411
    //   450: goto -> 131
    //   453: bipush #102
    //   455: goto -> 388
    //   458: swap
    //   459: bipush #11
    //   461: ishl
    //   462: ior
    //   463: goto -> 632
    //   466: iand
    //   467: goto -> 871
    //   470: ixor
    //   471: goto -> 447
    //   474: sipush #241
    //   477: ixor
    //   478: goto -> 285
    //   481: dup
    //   482: goto -> 819
    //   485: pop2
    //   486: invokevirtual toString : ()Ljava/lang/String;
    //   489: ldc vb
    //   491: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   494: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   497: astore #6
    //   499: aload_3
    //   500: iconst_3
    //   501: aaload
    //   502: checkcast java/lang/String
    //   505: new java/lang/StringBuilder
    //   508: dup
    //   509: dup2_x1
    //   510: pop2
    //   511: invokespecial <init> : (Ljava/lang/String;)V
    //   514: ldc_w 1559570860
    //   517: goto -> 481
    //   520: isub
    //   521: goto -> 679
    //   524: iand
    //   525: goto -> 538
    //   528: ldc_w 526938834
    //   531: goto -> 534
    //   534: ishl
    //   535: goto -> 721
    //   538: iadd
    //   539: goto -> 1116
    //   542: dup
    //   543: ldc 65504
    //   545: goto -> 296
    //   548: ishl
    //   549: ior
    //   550: goto -> 135
    //   553: isub
    //   554: goto -> 51
    //   557: lookupswitch default -> 1243, 149158653 -> 666, 538817192 -> 1050, 586037340 -> 1092, 897574765 -> 1013, 1897072994 -> 1092
    //   608: ldc 65504
    //   610: iand
    //   611: goto -> 1065
    //   614: iconst_4
    //   615: goto -> 763
    //   618: iand
    //   619: goto -> 1197
    //   622: ishl
    //   623: ior
    //   624: goto -> 433
    //   627: bipush #7
    //   629: goto -> 639
    //   632: dup
    //   633: ldc_w 65472
    //   636: goto -> 1419
    //   639: ishr
    //   640: swap
    //   641: bipush #9
    //   643: goto -> 1285
    //   646: ldc_w 69544622
    //   649: goto -> 199
    //   652: ldc_w 1580131640
    //   655: goto -> 260
    //   658: ior
    //   659: goto -> 378
    //   662: iadd
    //   663: goto -> 1415
    //   666: aload_0
    //   667: aload #7
    //   669: aload #5
    //   671: aload #6
    //   673: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   676: goto -> 23
    //   679: dup
    //   680: goto -> 1456
    //   683: iadd
    //   684: goto -> 1076
    //   687: bipush #69
    //   689: ixor
    //   690: goto -> 273
    //   693: ldc_w 1795213791
    //   696: goto -> 1271
    //   699: swap
    //   700: dup
    //   701: invokevirtual length : ()I
    //   704: swap
    //   705: dup_x2
    //   706: pop
    //   707: goto -> 1160
    //   710: ldc_w 188749
    //   713: ixor
    //   714: goto -> 75
    //   717: ixor
    //   718: goto -> 248
    //   721: ldc_w -300679168
    //   724: goto -> 410
    //   727: ldc_w 1976370870
    //   730: goto -> 1425
    //   733: pop
    //   734: goto -> 1260
    //   737: ldc_w 908534479
    //   740: goto -> 116
    //   743: iadd
    //   744: goto -> 33
    //   747: goto -> 229
    //   750: iand
    //   751: bipush #12
    //   753: goto -> 839
    //   756: ldc_w 65520
    //   759: iand
    //   760: goto -> 120
    //   763: ishr
    //   764: swap
    //   765: bipush #12
    //   767: goto -> 970
    //   770: ishl
    //   771: ior
    //   772: goto -> 1006
    //   775: goto -> 871
    //   778: iadd
    //   779: goto -> 652
    //   782: ixor
    //   783: goto -> 453
    //   786: bipush #47
    //   788: isub
    //   789: goto -> 1201
    //   792: dup
    //   793: goto -> 608
    //   796: ldc_w 1045502081
    //   799: goto -> 215
    //   802: ldc_w 1546227309
    //   805: goto -> 922
    //   808: dup2
    //   809: invokevirtual charAt : (I)C
    //   812: goto -> 994
    //   815: iadd
    //   816: goto -> 45
    //   819: ixor
    //   820: goto -> 1267
    //   823: dup2
    //   824: goto -> 1364
    //   827: ldc_w 1044719533
    //   830: goto -> 167
    //   833: ldc_w 705327805
    //   836: goto -> 1390
    //   839: ishr
    //   840: swap
    //   841: iconst_4
    //   842: goto -> 939
    //   845: ior
    //   846: goto -> 79
    //   849: i2c
    //   850: goto -> 1148
    //   853: getstatic vb.xdc : [Ljava/lang/invoke/MethodHandle;
    //   856: iload #10
    //   858: goto -> 84
    //   861: aaload
    //   862: goto -> 312
    //   865: dup
    //   866: ldc 65528
    //   868: goto -> 1217
    //   871: swap
    //   872: dup
    //   873: invokevirtual length : ()I
    //   876: swap
    //   877: dup_x2
    //   878: pop
    //   879: goto -> 396
    //   882: ishr
    //   883: swap
    //   884: bipush #11
    //   886: goto -> 770
    //   889: pop2
    //   890: invokevirtual toString : ()Ljava/lang/String;
    //   893: astore #5
    //   895: aload_3
    //   896: iconst_2
    //   897: aaload
    //   898: checkcast java/lang/String
    //   901: new java/lang/StringBuilder
    //   904: dup
    //   905: dup2_x1
    //   906: pop2
    //   907: invokespecial <init> : (Ljava/lang/String;)V
    //   910: ldc_w -270393990
    //   913: goto -> 833
    //   916: sipush #142
    //   919: goto -> 319
    //   922: dup
    //   923: iushr
    //   924: goto -> 710
    //   927: if_icmpge -> 889
    //   930: goto -> 1124
    //   933: ldc_w -1429833267
    //   936: goto -> 419
    //   939: ishl
    //   940: ior
    //   941: goto -> 203
    //   944: pop
    //   945: goto -> 802
    //   948: isub
    //   949: goto -> 727
    //   952: ldc_w -1887046251
    //   955: iand
    //   956: goto -> 743
    //   959: iadd
    //   960: goto -> 557
    //   963: ishr
    //   964: swap
    //   965: bipush #14
    //   967: goto -> 1439
    //   970: ishl
    //   971: goto -> 225
    //   974: swap
    //   975: dup
    //   976: invokevirtual length : ()I
    //   979: swap
    //   980: dup_x2
    //   981: pop
    //   982: goto -> 823
    //   985: iand
    //   986: iconst_2
    //   987: goto -> 1038
    //   990: iadd
    //   991: goto -> 125
    //   994: dup
    //   995: goto -> 756
    //   998: iadd
    //   999: goto -> 1088
    //   1002: iand
    //   1003: goto -> 974
    //   1006: dup
    //   1007: ldc_w 61440
    //   1010: goto -> 750
    //   1013: aload_0
    //   1014: aload #7
    //   1016: aload #5
    //   1018: aload #6
    //   1020: ldc vb
    //   1022: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1025: goto -> 23
    //   1028: ldc_w 65520
    //   1031: goto -> 392
    //   1034: ixor
    //   1035: goto -> 17
    //   1038: ishr
    //   1039: swap
    //   1040: bipush #14
    //   1042: goto -> 1119
    //   1045: bipush #68
    //   1047: goto -> 782
    //   1050: aload_0
    //   1051: aload #7
    //   1053: aload #6
    //   1055: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1058: goto -> 23
    //   1061: isub
    //   1062: goto -> 110
    //   1065: iconst_5
    //   1066: ishr
    //   1067: goto -> 458
    //   1070: ldc_w 1451887065
    //   1073: goto -> 1341
    //   1076: ldc_w 941072874
    //   1079: goto -> 553
    //   1082: sipush #151
    //   1085: goto -> 998
    //   1088: dup
    //   1089: goto -> 1028
    //   1092: aload_0
    //   1093: aload #7
    //   1095: aload #5
    //   1097: aload #6
    //   1099: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1102: goto -> 23
    //   1105: ldc_w 886121286
    //   1108: goto -> 350
    //   1111: iconst_1
    //   1112: ior
    //   1113: goto -> 952
    //   1116: goto -> 699
    //   1119: ishl
    //   1120: ior
    //   1121: goto -> 333
    //   1124: pop
    //   1125: goto -> 1186
    //   1128: ishr
    //   1129: swap
    //   1130: bipush #14
    //   1132: goto -> 90
    //   1135: ldc_w 1074281682
    //   1138: goto -> 948
    //   1141: ishr
    //   1142: swap
    //   1143: bipush #10
    //   1145: goto -> 363
    //   1148: dup
    //   1149: dup2_x2
    //   1150: pop2
    //   1151: dup2_x2
    //   1152: dup2_x1
    //   1153: pop2
    //   1154: invokevirtual setCharAt : (IC)V
    //   1157: goto -> 102
    //   1160: dup2
    //   1161: goto -> 927
    //   1164: iand
    //   1165: iconst_2
    //   1166: goto -> 963
    //   1169: ldc_w 941072874
    //   1172: goto -> 36
    //   1175: ior
    //   1176: goto -> 1289
    //   1179: ishr
    //   1180: swap
    //   1181: bipush #13
    //   1183: goto -> 548
    //   1186: dup2
    //   1187: invokevirtual charAt : (I)C
    //   1190: goto -> 279
    //   1193: iconst_0
    //   1194: goto -> 1175
    //   1197: iconst_4
    //   1198: goto -> 356
    //   1201: sipush #211
    //   1204: isub
    //   1205: goto -> 426
    //   1208: dup
    //   1209: goto -> 1398
    //   1212: ishl
    //   1213: ior
    //   1214: goto -> 1444
    //   1217: iand
    //   1218: iconst_3
    //   1219: goto -> 10
    //   1222: isub
    //   1223: goto -> 1345
    //   1226: aload_2
    //   1227: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1230: goto -> 1233
    //   1233: astore_0
    //   1234: new java/lang/invoke/MutableCallSite
    //   1237: dup
    //   1238: aload_0
    //   1239: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1242: areturn
    //   1243: new java/lang/UnsupportedOperationException
    //   1246: dup
    //   1247: ldc_w 'Unsupported handle type!'
    //   1250: invokespecial <init> : (Ljava/lang/String;)V
    //   1253: athrow
    //   1254: ldc_w 210679211
    //   1257: goto -> 470
    //   1260: dup2
    //   1261: invokevirtual charAt : (I)C
    //   1264: goto -> 792
    //   1267: iconst_0
    //   1268: goto -> 658
    //   1271: iadd
    //   1272: goto -> 373
    //   1275: ldc_w 908534479
    //   1278: goto -> 1222
    //   1281: ior
    //   1282: goto -> 1045
    //   1285: ishl
    //   1286: goto -> 1281
    //   1289: ldc_w 138434061
    //   1292: goto -> 524
    //   1295: pop
    //   1296: goto -> 933
    //   1299: pop
    //   1300: goto -> 808
    //   1303: aload_3
    //   1304: iconst_0
    //   1305: aaload
    //   1306: checkcast java/lang/Integer
    //   1309: invokevirtual intValue : ()I
    //   1312: istore #4
    //   1314: aload_3
    //   1315: iconst_1
    //   1316: aaload
    //   1317: checkcast java/lang/String
    //   1320: new java/lang/StringBuilder
    //   1323: dup
    //   1324: dup2_x1
    //   1325: pop2
    //   1326: invokespecial <init> : (Ljava/lang/String;)V
    //   1329: ldc_w -1529742459
    //   1332: goto -> 528
    //   1335: ldc_w 665272165
    //   1338: goto -> 175
    //   1341: ixor
    //   1342: goto -> 1335
    //   1345: ldc_w 459116040
    //   1348: goto -> 990
    //   1351: ixor
    //   1352: goto -> 827
    //   1355: iand
    //   1356: iconst_3
    //   1357: goto -> 1179
    //   1360: iadd
    //   1361: goto -> 861
    //   1364: if_icmpge -> 147
    //   1367: goto -> 733
    //   1370: ldc_w 507277437
    //   1373: goto -> 1351
    //   1376: ldc_w 65408
    //   1379: goto -> 1429
    //   1382: pop
    //   1383: goto -> 1303
    //   1386: iconst_0
    //   1387: goto -> 340
    //   1390: ior
    //   1391: goto -> 1386
    //   1394: ixor
    //   1395: goto -> 737
    //   1398: dup2_x2
    //   1399: pop2
    //   1400: dup2_x2
    //   1401: dup2_x1
    //   1402: pop2
    //   1403: invokevirtual setCharAt : (IC)V
    //   1406: goto -> 944
    //   1409: dup
    //   1410: ldc 65532
    //   1412: goto -> 1164
    //   1415: ixor
    //   1416: goto -> 1193
    //   1419: iand
    //   1420: bipush #6
    //   1422: goto -> 1141
    //   1425: ixor
    //   1426: goto -> 1275
    //   1429: iand
    //   1430: goto -> 627
    //   1433: iand
    //   1434: bipush #10
    //   1436: goto -> 289
    //   1439: ishl
    //   1440: ior
    //   1441: goto -> 95
    //   1444: dup
    //   1445: ldc 65532
    //   1447: goto -> 368
    //   1450: ldc_w 294912
    //   1453: goto -> 466
    //   1456: ldc_w 65520
    //   1459: goto -> 618
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 819
    //   3: bipush #60
    //   5: isub
    //   6: goto -> 151
    //   9: iadd
    //   10: goto -> 138
    //   13: bipush #104
    //   15: goto -> 1377
    //   18: ishl
    //   19: goto -> 893
    //   22: dup
    //   23: goto -> 488
    //   26: iconst_0
    //   27: istore #11
    //   29: aload_3
    //   30: iconst_4
    //   31: aaload
    //   32: checkcast java/lang/Integer
    //   35: invokevirtual intValue : ()I
    //   38: istore #10
    //   40: goto -> 897
    //   43: ior
    //   44: goto -> 1107
    //   47: iadd
    //   48: goto -> 169
    //   51: i2c
    //   52: goto -> 370
    //   55: iadd
    //   56: goto -> 517
    //   59: dup2_x2
    //   60: pop2
    //   61: dup2_x2
    //   62: dup2_x1
    //   63: pop2
    //   64: invokevirtual setCharAt : (IC)V
    //   67: goto -> 349
    //   70: dup
    //   71: goto -> 132
    //   74: isub
    //   75: goto -> 111
    //   78: sipush #220
    //   81: iadd
    //   82: goto -> 1116
    //   85: ior
    //   86: goto -> 1052
    //   89: dup
    //   90: ldc_w 61440
    //   93: goto -> 318
    //   96: iadd
    //   97: goto -> 734
    //   100: ldc_w 2067320821
    //   103: goto -> 47
    //   106: ldc 65528
    //   108: goto -> 1137
    //   111: dup
    //   112: goto -> 175
    //   115: ishr
    //   116: swap
    //   117: iconst_4
    //   118: goto -> 1390
    //   121: bipush #6
    //   123: goto -> 248
    //   126: ldc_w 65472
    //   129: goto -> 468
    //   132: ldc 65528
    //   134: iand
    //   135: goto -> 521
    //   138: goto -> 754
    //   141: ishr
    //   142: swap
    //   143: iconst_3
    //   144: goto -> 18
    //   147: i2c
    //   148: goto -> 549
    //   151: dup
    //   152: ldc 65528
    //   154: goto -> 973
    //   157: ixor
    //   158: goto -> 526
    //   161: ishl
    //   162: goto -> 446
    //   165: dup
    //   166: goto -> 1343
    //   169: ldc_w 568233852
    //   172: goto -> 686
    //   175: ldc 63488
    //   177: goto -> 706
    //   180: ldc_w 1561767602
    //   183: goto -> 1403
    //   186: ldc_w 841896406
    //   189: goto -> 868
    //   192: iconst_1
    //   193: goto -> 915
    //   196: if_icmpge -> 202
    //   199: goto -> 1249
    //   202: pop2
    //   203: invokevirtual toString : ()Ljava/lang/String;
    //   206: iconst_0
    //   207: ldc vb
    //   209: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   212: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   215: astore #6
    //   217: aload_3
    //   218: iconst_3
    //   219: aaload
    //   220: checkcast java/lang/String
    //   223: new java/lang/StringBuilder
    //   226: dup
    //   227: dup2_x1
    //   228: pop2
    //   229: invokespecial <init> : (Ljava/lang/String;)V
    //   232: ldc_w 1484609784
    //   235: goto -> 1101
    //   238: ldc_w 999952363
    //   241: goto -> 858
    //   244: ior
    //   245: goto -> 472
    //   248: ishr
    //   249: swap
    //   250: bipush #10
    //   252: goto -> 1386
    //   255: dup2
    //   256: invokevirtual charAt : (I)C
    //   259: goto -> 165
    //   262: iand
    //   263: bipush #11
    //   265: goto -> 1131
    //   268: iand
    //   269: goto -> 1262
    //   272: bipush #76
    //   274: goto -> 978
    //   277: bipush #46
    //   279: goto -> 1230
    //   282: isub
    //   283: goto -> 1278
    //   286: ldc 65534
    //   288: goto -> 1399
    //   291: ldc_w 1447084340
    //   294: goto -> 55
    //   297: isub
    //   298: goto -> 659
    //   301: ldc_w 1561767602
    //   304: goto -> 1395
    //   307: new java/lang/UnsupportedOperationException
    //   310: dup
    //   311: ldc_w 'Unsupported handle type!'
    //   314: invokespecial <init> : (Ljava/lang/String;)V
    //   317: athrow
    //   318: iand
    //   319: bipush #12
    //   321: goto -> 998
    //   324: ldc_w 1386503193
    //   327: goto -> 822
    //   330: dup
    //   331: ldc 63488
    //   333: goto -> 262
    //   336: goto -> 962
    //   339: ishr
    //   340: goto -> 724
    //   343: ldc_w 999952363
    //   346: goto -> 1009
    //   349: pop
    //   350: goto -> 775
    //   353: ishr
    //   354: swap
    //   355: bipush #15
    //   357: goto -> 882
    //   360: ldc_w 579246322
    //   363: goto -> 1127
    //   366: isub
    //   367: goto -> 1205
    //   370: dup
    //   371: goto -> 59
    //   374: swap
    //   375: aastore
    //   376: goto -> 626
    //   379: pop2
    //   380: invokevirtual toString : ()Ljava/lang/String;
    //   383: ldc vb
    //   385: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   388: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   391: invokevirtual returnType : ()Ljava/lang/Class;
    //   394: astore #7
    //   396: aload_0
    //   397: aload #6
    //   399: aload #5
    //   401: aload #7
    //   403: iload #4
    //   405: goto -> 604
    //   408: ldc_w -368749744
    //   411: goto -> 1091
    //   414: aload_3
    //   415: iconst_0
    //   416: aaload
    //   417: checkcast java/lang/Integer
    //   420: invokevirtual intValue : ()I
    //   423: istore #4
    //   425: aload_3
    //   426: iconst_1
    //   427: aaload
    //   428: checkcast java/lang/String
    //   431: new java/lang/StringBuilder
    //   434: dup
    //   435: dup2_x1
    //   436: pop2
    //   437: invokespecial <init> : (Ljava/lang/String;)V
    //   440: ldc_w 2029487916
    //   443: goto -> 1013
    //   446: ior
    //   447: goto -> 277
    //   450: ldc_w -943170639
    //   453: ixor
    //   454: goto -> 1257
    //   457: goto -> 414
    //   460: dup2
    //   461: goto -> 1337
    //   464: pop
    //   465: goto -> 593
    //   468: iand
    //   469: goto -> 121
    //   472: ldc_w 31944257
    //   475: goto -> 1179
    //   478: sipush #171
    //   481: ixor
    //   482: goto -> 13
    //   485: goto -> 626
    //   488: ixor
    //   489: goto -> 192
    //   492: dup
    //   493: goto -> 665
    //   496: ishr
    //   497: swap
    //   498: iconst_5
    //   499: goto -> 161
    //   502: bipush #9
    //   504: goto -> 1359
    //   507: ixor
    //   508: goto -> 781
    //   511: ldc_w 390797794
    //   514: goto -> 710
    //   517: aaload
    //   518: goto -> 1041
    //   521: iconst_3
    //   522: ishr
    //   523: goto -> 1166
    //   526: ldc_w 1876711125
    //   529: goto -> 982
    //   532: ldc_w 641277095
    //   535: goto -> 986
    //   538: ldc_w 844244485
    //   541: iand
    //   542: goto -> 797
    //   545: ishl
    //   546: goto -> 990
    //   549: dup
    //   550: dup2_x2
    //   551: pop2
    //   552: dup2_x2
    //   553: dup2_x1
    //   554: pop2
    //   555: invokevirtual setCharAt : (IC)V
    //   558: goto -> 1056
    //   561: iadd
    //   562: goto -> 186
    //   565: ishl
    //   566: ior
    //   567: goto -> 78
    //   570: bipush #11
    //   572: goto -> 496
    //   575: ldc_w 598138733
    //   578: goto -> 339
    //   581: ldc_w 599149719
    //   584: goto -> 698
    //   587: iand
    //   588: bipush #12
    //   590: goto -> 1079
    //   593: ldc_w 241994699
    //   596: goto -> 450
    //   599: ldc 65024
    //   601: goto -> 815
    //   604: ldc_w 34449601
    //   607: goto -> 832
    //   610: sipush #4241
    //   613: goto -> 682
    //   616: ldc_w 1876711125
    //   619: goto -> 935
    //   622: dup
    //   623: goto -> 286
    //   626: aload_2
    //   627: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   630: goto -> 836
    //   633: if_icmpge -> 379
    //   636: goto -> 765
    //   639: ixor
    //   640: goto -> 962
    //   643: dup2
    //   644: goto -> 196
    //   647: sipush #2831
    //   650: goto -> 639
    //   653: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   656: goto -> 1241
    //   659: ldc_w 1292730989
    //   662: goto -> 561
    //   665: dup2_x2
    //   666: pop2
    //   667: dup2_x2
    //   668: dup2_x1
    //   669: pop2
    //   670: invokevirtual setCharAt : (IC)V
    //   673: goto -> 464
    //   676: ldc_w -1522718183
    //   679: goto -> 22
    //   682: iand
    //   683: goto -> 9
    //   686: ixor
    //   687: goto -> 616
    //   690: ixor
    //   691: goto -> 1174
    //   694: iconst_0
    //   695: goto -> 1267
    //   698: iadd
    //   699: goto -> 511
    //   702: iushr
    //   703: goto -> 647
    //   706: iand
    //   707: goto -> 570
    //   710: isub
    //   711: goto -> 826
    //   714: isub
    //   715: goto -> 694
    //   718: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   721: goto -> 1241
    //   724: iconst_1
    //   725: goto -> 1123
    //   728: nop
    //   729: nop
    //   730: nop
    //   731: nop
    //   732: nop
    //   733: athrow
    //   734: ldc_w 1057872376
    //   737: goto -> 801
    //   740: ldc_w 533404958
    //   743: goto -> 1152
    //   746: i2c
    //   747: goto -> 492
    //   750: dup
    //   751: goto -> 599
    //   754: swap
    //   755: dup
    //   756: invokevirtual length : ()I
    //   759: swap
    //   760: dup_x2
    //   761: pop
    //   762: goto -> 643
    //   765: pop
    //   766: goto -> 928
    //   769: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   772: goto -> 1241
    //   775: ldc_w -36941555
    //   778: goto -> 575
    //   781: ldc_w 641277095
    //   784: goto -> 1209
    //   787: ldc 57344
    //   789: goto -> 268
    //   792: ishl
    //   793: ior
    //   794: goto -> 1324
    //   797: iadd
    //   798: goto -> 336
    //   801: ixor
    //   802: goto -> 532
    //   805: iadd
    //   806: goto -> 1065
    //   809: iand
    //   810: bipush #12
    //   812: goto -> 115
    //   815: iand
    //   816: goto -> 502
    //   819: goto -> 26
    //   822: isub
    //   823: goto -> 343
    //   826: ldc_w 693484582
    //   829: goto -> 1320
    //   832: ixor
    //   833: goto -> 581
    //   836: astore_0
    //   837: new java/lang/invoke/MutableCallSite
    //   840: dup
    //   841: aload_0
    //   842: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   845: areturn
    //   846: sipush #200
    //   849: iadd
    //   850: goto -> 330
    //   853: bipush #77
    //   855: goto -> 714
    //   858: iadd
    //   859: goto -> 180
    //   862: ldc_w 1386503193
    //   865: goto -> 1075
    //   868: ixor
    //   869: goto -> 740
    //   872: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   875: goto -> 1241
    //   878: iconst_3
    //   879: goto -> 1213
    //   882: ishl
    //   883: goto -> 958
    //   886: sipush #200
    //   889: isub
    //   890: goto -> 846
    //   893: ior
    //   894: goto -> 750
    //   897: getstatic vb.xdc : [Ljava/lang/invoke/MethodHandle;
    //   900: iload #10
    //   902: goto -> 909
    //   905: iand
    //   906: goto -> 1019
    //   909: ldc_w 1706291202
    //   912: goto -> 96
    //   915: ixor
    //   916: goto -> 1048
    //   919: pop
    //   920: goto -> 1234
    //   923: bipush #52
    //   925: goto -> 1220
    //   928: dup2
    //   929: invokevirtual charAt : (I)C
    //   932: goto -> 70
    //   935: iadd
    //   936: goto -> 862
    //   939: pop
    //   940: goto -> 457
    //   943: ior
    //   944: goto -> 947
    //   947: dup
    //   948: goto -> 106
    //   951: ishr
    //   952: swap
    //   953: bipush #13
    //   955: goto -> 565
    //   958: ior
    //   959: goto -> 272
    //   962: swap
    //   963: dup
    //   964: invokevirtual length : ()I
    //   967: swap
    //   968: dup_x2
    //   969: pop
    //   970: goto -> 1027
    //   973: iand
    //   974: iconst_3
    //   975: goto -> 951
    //   978: isub
    //   979: goto -> 1060
    //   982: iadd
    //   983: goto -> 324
    //   986: isub
    //   987: goto -> 100
    //   990: ior
    //   991: goto -> 1381
    //   994: dup
    //   995: goto -> 787
    //   998: ishr
    //   999: swap
    //   1000: iconst_4
    //   1001: goto -> 792
    //   1004: ishl
    //   1005: ior
    //   1006: goto -> 3
    //   1009: iadd
    //   1010: goto -> 301
    //   1013: ldc_w 1829288236
    //   1016: goto -> 905
    //   1019: iconst_0
    //   1020: goto -> 244
    //   1023: ixor
    //   1024: goto -> 147
    //   1027: dup2
    //   1028: goto -> 633
    //   1031: dup
    //   1032: getstatic vb.xdc : [Ljava/lang/invoke/MethodHandle;
    //   1035: swap
    //   1036: iload #10
    //   1038: goto -> 1199
    //   1041: dup
    //   1042: ifnonnull -> 1241
    //   1045: goto -> 939
    //   1048: iadd
    //   1049: goto -> 1275
    //   1052: dup
    //   1053: goto -> 126
    //   1056: pop
    //   1057: goto -> 676
    //   1060: bipush #114
    //   1062: goto -> 1071
    //   1065: ldc_w 1057872376
    //   1068: goto -> 507
    //   1071: isub
    //   1072: goto -> 923
    //   1075: isub
    //   1076: goto -> 238
    //   1079: ishr
    //   1080: swap
    //   1081: iconst_4
    //   1082: goto -> 1354
    //   1085: ldc_w 1447084340
    //   1088: goto -> 1112
    //   1091: ior
    //   1092: goto -> 1224
    //   1095: ldc_w 2067320821
    //   1098: goto -> 1141
    //   1101: ldc_w -1055550221
    //   1104: goto -> 702
    //   1107: bipush #15
    //   1109: goto -> 74
    //   1112: iadd
    //   1113: goto -> 374
    //   1116: dup
    //   1117: ldc_w 61440
    //   1120: goto -> 587
    //   1123: ior
    //   1124: goto -> 610
    //   1127: iadd
    //   1128: goto -> 1366
    //   1131: ishr
    //   1132: swap
    //   1133: iconst_5
    //   1134: goto -> 1004
    //   1137: iand
    //   1138: goto -> 878
    //   1141: iadd
    //   1142: goto -> 1160
    //   1145: swap
    //   1146: bipush #12
    //   1148: ishl
    //   1149: goto -> 43
    //   1152: ixor
    //   1153: goto -> 1331
    //   1156: ishl
    //   1157: goto -> 85
    //   1160: ldc_w 568233852
    //   1163: goto -> 157
    //   1166: swap
    //   1167: bipush #13
    //   1169: ishl
    //   1170: ior
    //   1171: goto -> 89
    //   1174: bipush #84
    //   1176: goto -> 1253
    //   1179: iand
    //   1180: goto -> 1183
    //   1183: swap
    //   1184: dup
    //   1185: invokevirtual length : ()I
    //   1188: swap
    //   1189: dup_x2
    //   1190: pop
    //   1191: goto -> 460
    //   1194: bipush #70
    //   1196: goto -> 366
    //   1199: ldc_w 1706291202
    //   1202: goto -> 805
    //   1205: iconst_5
    //   1206: goto -> 1023
    //   1209: isub
    //   1210: goto -> 1095
    //   1213: ishr
    //   1214: swap
    //   1215: bipush #13
    //   1217: goto -> 545
    //   1220: ixor
    //   1221: goto -> 51
    //   1224: ldc_w -356679681
    //   1227: goto -> 1350
    //   1230: ixor
    //   1231: goto -> 853
    //   1234: dup2
    //   1235: invokevirtual charAt : (I)C
    //   1238: goto -> 478
    //   1241: iload #11
    //   1243: ifeq -> 1031
    //   1246: goto -> 485
    //   1249: pop
    //   1250: goto -> 255
    //   1253: isub
    //   1254: goto -> 1194
    //   1257: iconst_1
    //   1258: ior
    //   1259: goto -> 538
    //   1262: bipush #13
    //   1264: goto -> 141
    //   1267: ixor
    //   1268: goto -> 622
    //   1271: iconst_1
    //   1272: goto -> 353
    //   1275: goto -> 1183
    //   1278: lookupswitch default -> 307, 89084149 -> 769, 1052952137 -> 872, 1175535913 -> 653, 1296136012 -> 718
    //   1320: iadd
    //   1321: goto -> 360
    //   1324: dup
    //   1325: ldc_w 61440
    //   1328: goto -> 809
    //   1331: ldc_w 1446539555
    //   1334: goto -> 282
    //   1337: if_icmpge -> 1407
    //   1340: goto -> 919
    //   1343: ldc_w 65520
    //   1346: iand
    //   1347: goto -> 1372
    //   1350: ixor
    //   1351: goto -> 754
    //   1354: ishl
    //   1355: ior
    //   1356: goto -> 746
    //   1359: ishr
    //   1360: swap
    //   1361: bipush #7
    //   1363: goto -> 1156
    //   1366: ldc_w 1611931280
    //   1369: goto -> 297
    //   1372: iconst_4
    //   1373: ishr
    //   1374: goto -> 1145
    //   1377: ixor
    //   1378: goto -> 994
    //   1381: bipush #119
    //   1383: goto -> 690
    //   1386: ishl
    //   1387: goto -> 943
    //   1390: ishl
    //   1391: ior
    //   1392: goto -> 886
    //   1395: iadd
    //   1396: goto -> 1085
    //   1399: iand
    //   1400: goto -> 1271
    //   1403: iadd
    //   1404: goto -> 291
    //   1407: pop2
    //   1408: invokevirtual toString : ()Ljava/lang/String;
    //   1411: astore #5
    //   1413: aload_3
    //   1414: iconst_2
    //   1415: aaload
    //   1416: checkcast java/lang/String
    //   1419: new java/lang/StringBuilder
    //   1422: dup
    //   1423: dup2_x1
    //   1424: pop2
    //   1425: invokespecial <init> : (Ljava/lang/String;)V
    //   1428: ldc_w 1220308927
    //   1431: goto -> 408
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\vb.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */