import dev.krypton.native.Loader;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2622;
import net.minecraft.class_2672;

public class qw extends usf {
  public gr yb;
  
  public gr qd;
  
  public gr zv;
  
  public Map df;
  
  public static final MethodHandle[] pxf = new MethodHandle[(0x3853C670 & 0x3853C670 | 0x151) & 0x5AC2153];
  
  public qw() {
    // Byte code:
    //   0: goto -> 742
    //   3: swap
    //   4: ldc 383531813
    //   6: ldc 219810802
    //   8: iushr
    //   9: sipush #1471
    //   12: ixor
    //   13: dup2
    //   14: if_icmpge -> 748
    //   17: pop
    //   18: dup2
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   24: bipush #120
    //   26: iadd
    //   27: dup
    //   28: ldc 65532
    //   30: iand
    //   31: iconst_2
    //   32: ishr
    //   33: swap
    //   34: bipush #14
    //   36: ishl
    //   37: ior
    //   38: bipush #112
    //   40: iadd
    //   41: sipush #195
    //   44: isub
    //   45: bipush #61
    //   47: isub
    //   48: i2c
    //   49: dup
    //   50: dup2_x2
    //   51: pop2
    //   52: dup2_x2
    //   53: dup2_x1
    //   54: pop2
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   60: pop
    //   61: ldc 729143777
    //   63: ldc 733912462
    //   65: iushr
    //   66: iconst_1
    //   67: ior
    //   68: ldc 1389969929
    //   70: iand
    //   71: iadd
    //   72: swap
    //   73: goto -> 3
    //   76: swap
    //   77: ldc -640459607
    //   79: dup
    //   80: iadd
    //   81: bipush #34
    //   83: ior
    //   84: ldc 1142506542
    //   86: iand
    //   87: dup2
    //   88: if_icmpge -> 586
    //   91: pop
    //   92: dup2
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   98: bipush #124
    //   100: iadd
    //   101: bipush #50
    //   103: iadd
    //   104: bipush #86
    //   106: isub
    //   107: dup
    //   108: ldc 65520
    //   110: iand
    //   111: iconst_4
    //   112: ishr
    //   113: swap
    //   114: bipush #12
    //   116: ishl
    //   117: ior
    //   118: dup
    //   119: ldc 64512
    //   121: iand
    //   122: bipush #10
    //   124: ishr
    //   125: swap
    //   126: bipush #6
    //   128: ishl
    //   129: ior
    //   130: i2c
    //   131: dup
    //   132: dup2_x2
    //   133: pop2
    //   134: dup2_x2
    //   135: dup2_x1
    //   136: pop2
    //   137: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   142: pop
    //   143: ldc 1147728110
    //   145: ldc 911722414
    //   147: ishl
    //   148: iconst_1
    //   149: ior
    //   150: ldc 1082153129
    //   152: iand
    //   153: iadd
    //   154: swap
    //   155: goto -> 158
    //   158: ldc -1529408031
    //   160: ldc 803070363
    //   162: ior
    //   163: ldc 725377097
    //   165: ixor
    //   166: istore_1
    //   167: goto -> 1153
    //   170: swap
    //   171: ldc 1118862367
    //   173: ldc -685952458
    //   175: iadd
    //   176: bipush #34
    //   178: ior
    //   179: ldc 1141903522
    //   181: iand
    //   182: dup2
    //   183: if_icmpge -> 408
    //   186: pop
    //   187: dup2
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   193: sipush #223
    //   196: isub
    //   197: sipush #169
    //   200: iadd
    //   201: sipush #210
    //   204: ixor
    //   205: bipush #61
    //   207: isub
    //   208: bipush #113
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
    //   224: ldc 858634415
    //   226: ldc 1077181044
    //   228: isub
    //   229: ldc -218546630
    //   231: ixor
    //   232: iadd
    //   233: swap
    //   234: goto -> 391
    //   237: pop2
    //   238: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   243: iconst_1
    //   244: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   249: checkcast gr
    //   252: ldc 1049925965
    //   254: ldc -1393445649
    //   256: ishr
    //   257: iconst_0
    //   258: ior
    //   259: ldc -1769471984
    //   261: iand
    //   262: ldc '뾻翃ￃ㿆ﾰ㿀ￃ㿁翄ￅﾰ뿃翃뿀㿁ﾰￄ㿁翄ﾰ翀ￃ뿃뿀뿂ﾰￄ뿃뿄㿂ￅ㿂뿃翃'
    //   264: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   269: checkcast java/lang/StringBuilder
    //   272: goto -> 158
    //   275: pop2
    //   276: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   286: putfield qd : Lgr;
    //   289: aload_0
    //   290: ldc -589766480
    //   292: ldc -76070012
    //   294: ior
    //   295: iconst_0
    //   296: ior
    //   297: sipush #1025
    //   300: iand
    //   301: ldc 'ŦŌřśŕŌŋ'
    //   303: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   308: checkcast java/lang/StringBuilder
    //   311: goto -> 424
    //   314: pop2
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   320: iconst_1
    //   321: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   326: checkcast gr
    //   329: ldc -569824345
    //   331: ldc 860668769
    //   333: ldc 931541234
    //   335: ior
    //   336: ior
    //   337: iconst_0
    //   338: ior
    //   339: ldc 3146760
    //   341: iand
    //   342: ldc '爁츁각?⨁툁츁각뀁됁츁⨁숁밁영됁퀁⨁툁적⨁눁됁툁됁뀁툁됁눁⨁긁숁적뀁쀁⨁됁영툁밁툁밁됁퀁'
    //   344: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   349: checkcast java/lang/StringBuilder
    //   352: goto -> 840
    //   355: pop2
    //   356: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   361: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   366: putfield yb : Lgr;
    //   369: aload_0
    //   370: ldc 1443656858
    //   372: ldc -542108129
    //   374: ior
    //   375: ldc -541296993
    //   377: ixor
    //   378: ldc '찄퐅찅吆Ⰶఆ쐅됅䰆퐅'
    //   380: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   385: checkcast java/lang/StringBuilder
    //   388: goto -> 640
    //   391: ldc -1784023319
    //   393: ldc -611947904
    //   395: dup
    //   396: isub
    //   397: ishr
    //   398: ldc 139077778
    //   400: ior
    //   401: ldc 165670067
    //   403: iand
    //   404: istore_1
    //   405: goto -> 1153
    //   408: ldc 1765728180
    //   410: dup
    //   411: dup_x1
    //   412: ishr
    //   413: imul
    //   414: ldc 58937607
    //   416: ior
    //   417: ldc 933975023
    //   419: iand
    //   420: istore_1
    //   421: goto -> 786
    //   424: swap
    //   425: ldc 1413515752
    //   427: ldc 1879689818
    //   429: isub
    //   430: iconst_3
    //   431: ior
    //   432: ldc 432554007
    //   434: iand
    //   435: dup2
    //   436: if_icmpge -> 314
    //   439: pop
    //   440: dup2
    //   441: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   446: sipush #233
    //   449: isub
    //   450: bipush #125
    //   452: ixor
    //   453: bipush #114
    //   455: iadd
    //   456: bipush #80
    //   458: iadd
    //   459: bipush #110
    //   461: isub
    //   462: i2c
    //   463: dup
    //   464: dup2_x2
    //   465: pop2
    //   466: dup2_x2
    //   467: dup2_x1
    //   468: pop2
    //   469: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   474: pop
    //   475: ldc 2008492750
    //   477: ldc -678022030
    //   479: dup_x1
    //   480: ixor
    //   481: imul
    //   482: iconst_1
    //   483: ior
    //   484: ldc 9437189
    //   486: iand
    //   487: iadd
    //   488: swap
    //   489: goto -> 424
    //   492: swap
    //   493: ldc 1710842981
    //   495: dup
    //   496: iushr
    //   497: ldc 53463917
    //   499: ixor
    //   500: dup2
    //   501: if_icmpge -> 601
    //   504: pop
    //   505: dup2
    //   506: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   511: dup
    //   512: iconst_0
    //   513: iand
    //   514: bipush #16
    //   516: ishr
    //   517: swap
    //   518: iconst_0
    //   519: ishl
    //   520: ior
    //   521: dup
    //   522: ldc 63488
    //   524: iand
    //   525: bipush #11
    //   527: ishr
    //   528: swap
    //   529: iconst_5
    //   530: ishl
    //   531: ior
    //   532: dup
    //   533: ldc 32768
    //   535: iand
    //   536: bipush #15
    //   538: ishr
    //   539: swap
    //   540: iconst_1
    //   541: ishl
    //   542: ior
    //   543: sipush #137
    //   546: ixor
    //   547: dup
    //   548: ldc 32768
    //   550: iand
    //   551: bipush #15
    //   553: ishr
    //   554: swap
    //   555: iconst_1
    //   556: ishl
    //   557: ior
    //   558: i2c
    //   559: dup
    //   560: dup2_x2
    //   561: pop2
    //   562: dup2_x2
    //   563: dup2_x1
    //   564: pop2
    //   565: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   570: pop
    //   571: ldc 1081378408
    //   573: dup
    //   574: ldc 1420061398
    //   576: ior
    //   577: ior
    //   578: ldc 1425338111
    //   580: ixor
    //   581: iadd
    //   582: swap
    //   583: goto -> 492
    //   586: ldc -429572261
    //   588: ldc -670177589
    //   590: imul
    //   591: ldc 1180181160
    //   593: ior
    //   594: ldc 1733900985
    //   596: iand
    //   597: istore_1
    //   598: goto -> 786
    //   601: pop2
    //   602: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   607: iconst_m1
    //   608: <illegal opcode> JNT : ()Lyb;
    //   613: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   616: aload_0
    //   617: ldc -1789293901
    //   619: ldc -1362926800
    //   621: ixor
    //   622: iconst_0
    //   623: ior
    //   624: ldc -2143022988
    //   626: iand
    //   627: ldc '̔ͨ΄ΤɈ̀ː̘'
    //   629: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   634: checkcast java/lang/StringBuilder
    //   637: goto -> 3
    //   640: swap
    //   641: ldc 830908184
    //   643: ldc 1922784647
    //   645: iushr
    //   646: ldc 6491461
    //   648: ixor
    //   649: dup2
    //   650: if_icmpge -> 237
    //   653: pop
    //   654: dup2
    //   655: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   660: dup
    //   661: ldc 64512
    //   663: iand
    //   664: bipush #10
    //   666: ishr
    //   667: swap
    //   668: bipush #6
    //   670: ishl
    //   671: ior
    //   672: bipush #106
    //   674: iadd
    //   675: sipush #149
    //   678: isub
    //   679: sipush #128
    //   682: isub
    //   683: dup
    //   684: ldc 65534
    //   686: iand
    //   687: iconst_1
    //   688: ishr
    //   689: swap
    //   690: bipush #15
    //   692: ishl
    //   693: ior
    //   694: i2c
    //   695: dup
    //   696: dup2_x2
    //   697: pop2
    //   698: dup2_x2
    //   699: dup2_x1
    //   700: pop2
    //   701: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   706: pop
    //   707: ldc -1596855790
    //   709: ldc -560907038
    //   711: ior
    //   712: ldc -19792141
    //   714: ixor
    //   715: iadd
    //   716: swap
    //   717: goto -> 640
    //   720: aload_0
    //   721: ldc 1894711533
    //   723: ldc -799500239
    //   725: ior
    //   726: ldc -251684611
    //   728: ixor
    //   729: ldc 'ײַﱯﲇﰧﱧ﨏﬷ﱿﲯﱗﲯﳗ﨏אָﰷﰟﲷﱇ'
    //   731: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   736: checkcast java/lang/StringBuilder
    //   739: goto -> 975
    //   742: ldc 2058081492
    //   744: istore_1
    //   745: goto -> 720
    //   748: pop2
    //   749: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   754: iconst_1
    //   755: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   760: checkcast gr
    //   763: ldc -1712222773
    //   765: ldc -1349574178
    //   767: iushr
    //   768: iconst_0
    //   769: ior
    //   770: ldc 1117659128
    //   772: iand
    //   773: ldc '[ȄǹǾȧǶǷRdXȆRǶȓȦȓRǻȄRȦǺǷRǹǺȓȦRȓǾǷȨȦ'
    //   775: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   780: checkcast java/lang/StringBuilder
    //   783: goto -> 391
    //   786: iload_1
    //   787: ldc 539056668
    //   789: iadd
    //   790: ldc 1880314355
    //   792: iadd
    //   793: ldc 400974299
    //   795: isub
    //   796: ldc 1167610728
    //   798: isub
    //   799: ldc 444042389
    //   801: ixor
    //   802: ldc 1517845918
    //   804: isub
    //   805: lookupswitch default -> 1089, -516127731 -> 1089, -239188240 -> 355, 687882306 -> 275
    //   840: ldc 79787099
    //   842: ldc -1815299212
    //   844: iand
    //   845: ldc -1744427234
    //   847: ior
    //   848: ldc -13228161
    //   850: iand
    //   851: istore_1
    //   852: goto -> 1153
    //   855: pop2
    //   856: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   861: ldc 34338718
    //   863: ldc -1992697797
    //   865: ishl
    //   866: iconst_0
    //   867: ior
    //   868: ldc 184234184
    //   870: iand
    //   871: ldc '갂찂찂숂搂搂쀂쀂숂搂ﰂ拓搂찂찂숂搂ﰂ拓쨂搂搂阂搂찂쀂숂拓ﰂ搂쀂拓︂搂쀂쨂搂숂쀂젂쀂搂쐂찂숂'
    //   873: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   878: checkcast java/lang/StringBuilder
    //   881: goto -> 492
    //   884: swap
    //   885: ldc 1398557382
    //   887: dup
    //   888: dup_x1
    //   889: ixor
    //   890: ior
    //   891: bipush #40
    //   893: ior
    //   894: ldc_w -1946057683
    //   897: iand
    //   898: dup2
    //   899: if_icmpge -> 1074
    //   902: pop
    //   903: dup2
    //   904: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   909: dup
    //   910: ldc_w 65408
    //   913: iand
    //   914: bipush #7
    //   916: ishr
    //   917: swap
    //   918: bipush #9
    //   920: ishl
    //   921: ior
    //   922: dup
    //   923: ldc 65532
    //   925: iand
    //   926: iconst_2
    //   927: ishr
    //   928: swap
    //   929: bipush #14
    //   931: ishl
    //   932: ior
    //   933: sipush #208
    //   936: isub
    //   937: bipush #85
    //   939: isub
    //   940: sipush #176
    //   943: iadd
    //   944: i2c
    //   945: dup
    //   946: dup2_x2
    //   947: pop2
    //   948: dup2_x2
    //   949: dup2_x1
    //   950: pop2
    //   951: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   956: pop
    //   957: ldc_w 686150846
    //   960: ldc_w -2061443192
    //   963: ldc_w -2063853528
    //   966: ishr
    //   967: iushr
    //   968: iconst_1
    //   969: ixor
    //   970: iadd
    //   971: swap
    //   972: goto -> 840
    //   975: swap
    //   976: ldc_w -1160659590
    //   979: dup
    //   980: ldc_w -10824709
    //   983: iushr
    //   984: ior
    //   985: ldc_w -1160659603
    //   988: ixor
    //   989: dup2
    //   990: if_icmpge -> 855
    //   993: pop
    //   994: dup2
    //   995: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1000: dup
    //   1001: ldc_w 61440
    //   1004: iand
    //   1005: bipush #12
    //   1007: ishr
    //   1008: swap
    //   1009: iconst_4
    //   1010: ishl
    //   1011: ior
    //   1012: dup
    //   1013: ldc_w 65535
    //   1016: iand
    //   1017: iconst_0
    //   1018: ishr
    //   1019: swap
    //   1020: bipush #16
    //   1022: ishl
    //   1023: ior
    //   1024: dup
    //   1025: ldc_w 65408
    //   1028: iand
    //   1029: bipush #7
    //   1031: ishr
    //   1032: swap
    //   1033: bipush #9
    //   1035: ishl
    //   1036: ior
    //   1037: bipush #103
    //   1039: iadd
    //   1040: bipush #120
    //   1042: iadd
    //   1043: i2c
    //   1044: dup
    //   1045: dup2_x2
    //   1046: pop2
    //   1047: dup2_x2
    //   1048: dup2_x1
    //   1049: pop2
    //   1050: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1055: pop
    //   1056: ldc_w -2038638798
    //   1059: ldc_w 2048201813
    //   1062: iand
    //   1063: iconst_1
    //   1064: ior
    //   1065: ldc_w 543687559
    //   1068: iand
    //   1069: iadd
    //   1070: swap
    //   1071: goto -> 975
    //   1074: ldc_w -1497491739
    //   1077: ldc_w 1695589898
    //   1080: ior
    //   1081: ldc_w 145891485
    //   1084: ixor
    //   1085: istore_1
    //   1086: goto -> 786
    //   1089: pop2
    //   1090: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1095: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   1100: putfield zv : Lgr;
    //   1103: aload_0
    //   1104: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1109: checkcast java/util/concurrent/ConcurrentHashMap
    //   1112: putfield df : Ljava/util/Map;
    //   1115: aload_0
    //   1116: iconst_3
    //   1117: anewarray qee
    //   1120: dup
    //   1121: iconst_0
    //   1122: aload_0
    //   1123: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1128: aastore
    //   1129: dup
    //   1130: iconst_1
    //   1131: aload_0
    //   1132: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1137: aastore
    //   1138: dup
    //   1139: iconst_2
    //   1140: aload_0
    //   1141: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1146: aastore
    //   1147: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   1152: return
    //   1153: iload_1
    //   1154: ldc_w 578829038
    //   1157: isub
    //   1158: ldc_w 531082376
    //   1161: isub
    //   1162: ldc_w 1532552697
    //   1165: isub
    //   1166: ldc_w 416231267
    //   1169: ixor
    //   1170: ldc_w 846160932
    //   1173: iadd
    //   1174: ldc_w 1633578795
    //   1177: iadd
    //   1178: lookupswitch default -> 884, -1820607889 -> 76, 139592566 -> 170, 1981303259 -> 884
  }
  
  public void q() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   12: aload_0
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   23: return
  }
  
  @bd
  public void jlm(wy paramwy) {
    // Byte code:
    //   0: goto -> 299
    //   3: ldc_w -954026326
    //   6: ldc_w 937850163
    //   9: ishr
    //   10: ldc_w -2049569512
    //   13: ior
    //   14: ldc_w -1779004102
    //   17: iand
    //   18: istore #12
    //   20: goto -> 143
    //   23: aload_0
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_315;
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   39: istore_2
    //   40: aload_0
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   56: iconst_4
    //   57: ishr
    //   58: istore_3
    //   59: aload_0
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   70: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   75: iconst_4
    //   76: ishr
    //   77: istore #4
    //   79: aload_0
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   95: astore #5
    //   97: goto -> 196
    //   100: return
    //   101: ldc_w 1235775411
    //   104: dup
    //   105: isub
    //   106: ldc_w -1713487845
    //   109: ior
    //   110: ldc_w -1174484289
    //   113: iand
    //   114: istore #12
    //   116: goto -> 143
    //   119: ldc_w 1216246711
    //   122: ldc_w 451407548
    //   125: ldc_w 610454959
    //   128: ishr
    //   129: ior
    //   130: ldc_w 536977920
    //   133: ior
    //   134: ldc_w 548662145
    //   137: iand
    //   138: istore #12
    //   140: goto -> 212
    //   143: iload #12
    //   145: ldc_w 1816608214
    //   148: isub
    //   149: ldc_w 1079583049
    //   152: isub
    //   153: ldc_w 1828377295
    //   156: ixor
    //   157: ldc_w 1263314571
    //   160: iadd
    //   161: ldc_w 89021227
    //   164: ixor
    //   165: ldc_w 1108749618
    //   168: iadd
    //   169: lookupswitch default -> 23, 175354055 -> 100, 399385980 -> 23
    //   196: ldc_w 1338855997
    //   199: ldc_w -904526316
    //   202: ior
    //   203: ldc_w -2088093588
    //   206: ixor
    //   207: istore #12
    //   209: goto -> 212
    //   212: iload #12
    //   214: ldc_w 966878128
    //   217: iadd
    //   218: ldc_w 316470290
    //   221: isub
    //   222: ldc_w 891700609
    //   225: iadd
    //   226: ldc_w 1329678124
    //   229: ixor
    //   230: ldc_w 116524469
    //   233: ixor
    //   234: ldc_w 1651817726
    //   237: isub
    //   238: lookupswitch default -> 264, -751231685 -> 264, 2139006187 -> 525
    //   264: return
    //   265: aload_0
    //   266: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   271: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   276: ifnull -> 101
    //   279: aload_0
    //   280: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   285: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   290: ifeq -> 3
    //   293: goto -> 101
    //   296: goto -> 196
    //   299: ldc_w -637750416
    //   302: istore #12
    //   304: goto -> 265
    //   307: aload #6
    //   309: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   314: checkcast java/lang/String
    //   317: bipush #125
    //   319: <illegal opcode> JNT : (Ljava/lang/Object;I)Lpw;
    //   324: astore #10
    //   326: aload #6
    //   328: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   333: checkcast java/lang/String
    //   336: sipush #255
    //   339: <illegal opcode> JNT : (Ljava/lang/Object;I)Lpw;
    //   344: astore #11
    //   346: aload_1
    //   347: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   352: aload #7
    //   354: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   359: i2d
    //   360: aload #7
    //   362: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   367: i2d
    //   368: aload #7
    //   370: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   375: i2d
    //   376: aload #7
    //   378: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   383: iconst_1
    //   384: iadd
    //   385: i2d
    //   386: aload #7
    //   388: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   393: iconst_1
    //   394: iadd
    //   395: i2d
    //   396: aload #7
    //   398: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   403: iconst_1
    //   404: iadd
    //   405: i2d
    //   406: aload #10
    //   408: aload #10
    //   410: <illegal opcode> JNT : ()Ltt;
    //   415: iconst_0
    //   416: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   421: aload_0
    //   422: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   427: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   432: ifeq -> 296
    //   435: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   440: ifnull -> 296
    //   443: aload_1
    //   444: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   449: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   454: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   459: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   464: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   469: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   474: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   479: aload #7
    //   481: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   486: i2d
    //   487: ldc2_w 0.5
    //   490: dadd
    //   491: aload #7
    //   493: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   498: i2d
    //   499: ldc2_w 0.5
    //   502: dadd
    //   503: aload #7
    //   505: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   510: i2d
    //   511: ldc2_w 0.5
    //   514: dadd
    //   515: aload #11
    //   517: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;)V
    //   522: goto -> 296
    //   525: aload #5
    //   527: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   532: ifeq -> 119
    //   535: aload #5
    //   537: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   542: checkcast java/util/Map$Entry
    //   545: astore #6
    //   547: aload #6
    //   549: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   554: checkcast net/minecraft/class_2338
    //   557: astore #7
    //   559: aload #7
    //   561: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   566: iconst_4
    //   567: ishr
    //   568: istore #8
    //   570: aload #7
    //   572: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   577: iconst_4
    //   578: ishr
    //   579: istore #9
    //   581: iload #8
    //   583: iload_3
    //   584: isub
    //   585: <illegal opcode> JNT : (I)I
    //   590: iload_2
    //   591: if_icmpgt -> 196
    //   594: iload #9
    //   596: iload #4
    //   598: isub
    //   599: <illegal opcode> JNT : (I)I
    //   604: iload_2
    //   605: if_icmple -> 307
    //   608: goto -> 196
  }
  
  @bd
  public void wy(fk paramfk) {
    // Byte code:
    //   0: goto -> 116
    //   3: ldc_w 835778299
    //   6: ldc_w 1333654698
    //   9: imul
    //   10: ldc_w 283504143
    //   13: ixor
    //   14: istore #5
    //   16: goto -> 64
    //   19: return
    //   20: aload_1
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2596;
    //   26: astore #4
    //   28: aload #4
    //   30: instanceof net/minecraft/class_2672
    //   33: ifeq -> 156
    //   36: aload #4
    //   38: checkcast net/minecraft/class_2672
    //   41: astore_3
    //   42: aload_0
    //   43: aload_3
    //   44: aload_3
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   50: aload_3
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;II)V
    //   61: goto -> 156
    //   64: iload #5
    //   66: ldc_w 244010837
    //   69: ixor
    //   70: ldc_w 1958994263
    //   73: ixor
    //   74: ldc_w 1662386804
    //   77: iadd
    //   78: ldc_w 2041591064
    //   81: ixor
    //   82: ldc_w 81677476
    //   85: ixor
    //   86: ldc_w 1078740363
    //   89: iadd
    //   90: lookupswitch default -> 20, -1129642069 -> 19, 932199990 -> 20
    //   116: ldc_w -1554197588
    //   119: istore #5
    //   121: goto -> 124
    //   124: aload_1
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2596;
    //   130: astore #4
    //   132: aload #4
    //   134: instanceof net/minecraft/class_2622
    //   137: ifeq -> 3
    //   140: aload #4
    //   142: checkcast net/minecraft/class_2622
    //   145: astore_2
    //   146: aload_0
    //   147: aload_2
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   153: goto -> 156
    //   156: ldc_w -1464101087
    //   159: ldc_w -108767369
    //   162: ior
    //   163: ldc_w 1146097962
    //   166: ior
    //   167: ldc_w -464371926
    //   170: iand
    //   171: istore #5
    //   173: goto -> 64
  }
  
  public void bur(class_2622 paramclass_2622) {
    // Byte code:
    //   0: goto -> 1202
    //   3: swap
    //   4: ldc_w 1061275487
    //   7: ldc_w -1737983380
    //   10: ior
    //   11: ldc_w -1083572358
    //   14: ixor
    //   15: dup2
    //   16: if_icmpge -> 884
    //   19: pop
    //   20: dup2
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   26: sipush #186
    //   29: ixor
    //   30: sipush #130
    //   33: ixor
    //   34: dup
    //   35: ldc_w 65024
    //   38: iand
    //   39: bipush #9
    //   41: ishr
    //   42: swap
    //   43: bipush #7
    //   45: ishl
    //   46: ior
    //   47: dup
    //   48: ldc 32768
    //   50: iand
    //   51: bipush #15
    //   53: ishr
    //   54: swap
    //   55: iconst_1
    //   56: ishl
    //   57: ior
    //   58: dup
    //   59: ldc_w 65472
    //   62: iand
    //   63: bipush #6
    //   65: ishr
    //   66: swap
    //   67: bipush #10
    //   69: ishl
    //   70: ior
    //   71: i2c
    //   72: dup
    //   73: dup2_x2
    //   74: pop2
    //   75: dup2_x2
    //   76: dup2_x1
    //   77: pop2
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   83: pop
    //   84: ldc_w -1692587998
    //   87: ldc_w -505849926
    //   90: swap
    //   91: iadd
    //   92: ldc_w 2096529373
    //   95: ixor
    //   96: iadd
    //   97: swap
    //   98: goto -> 334
    //   101: ldc_w 1063303920
    //   104: ldc_w 326676381
    //   107: imul
    //   108: ldc_w 386593311
    //   111: ixor
    //   112: istore #8
    //   114: goto -> 450
    //   117: swap
    //   118: ldc_w -1902160221
    //   121: ldc_w -2065339649
    //   124: ldc_w -124727814
    //   127: ixor
    //   128: iand
    //   129: bipush #6
    //   131: ior
    //   132: ldc_w 304658511
    //   135: iand
    //   136: dup2
    //   137: if_icmpge -> 441
    //   140: pop
    //   141: dup2
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   147: dup
    //   148: ldc_w 65528
    //   151: iand
    //   152: iconst_3
    //   153: ishr
    //   154: swap
    //   155: bipush #13
    //   157: ishl
    //   158: ior
    //   159: bipush #29
    //   161: iadd
    //   162: bipush #16
    //   164: isub
    //   165: bipush #13
    //   167: isub
    //   168: sipush #131
    //   171: iadd
    //   172: i2c
    //   173: dup
    //   174: dup2_x2
    //   175: pop2
    //   176: dup2_x2
    //   177: dup2_x1
    //   178: pop2
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   184: pop
    //   185: ldc_w -1871642142
    //   188: ldc_w -2105381357
    //   191: iadd
    //   192: iconst_1
    //   193: ior
    //   194: ldc_w 83922953
    //   197: iand
    //   198: iadd
    //   199: swap
    //   200: goto -> 117
    //   203: astore #5
    //   205: aload_0
    //   206: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   216: ifeq -> 957
    //   219: aload_0
    //   220: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   225: aload_2
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   231: ifeq -> 957
    //   234: return
    //   235: pop2
    //   236: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   241: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   246: checkcast java/lang/StringBuilder
    //   249: aload #5
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   256: ldc_w 1119618230
    //   259: ldc_w -495549444
    //   262: ior
    //   263: iconst_0
    //   264: ior
    //   265: ldc_w 67203072
    //   268: iand
    //   269: ldc_w '0䀠%02'
    //   272: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   277: checkcast java/lang/StringBuilder
    //   280: goto -> 334
    //   283: ldc_w -1896619629
    //   286: dup
    //   287: iand
    //   288: iconst_0
    //   289: ior
    //   290: ldc_w 1074269736
    //   293: iand
    //   294: ldc_w 'ﾗ｟ｇ｟ｧﾧ｟'
    //   297: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   302: checkcast java/lang/StringBuilder
    //   305: goto -> 117
    //   308: pop2
    //   309: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   314: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   319: aload_1
    //   320: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2487;
    //   325: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   330: pop
    //   331: goto -> 720
    //   334: ldc_w 1102569581
    //   337: ldc_w -236783296
    //   340: iadd
    //   341: ldc_w 1080034878
    //   344: ior
    //   345: ldc_w 1248093758
    //   348: iand
    //   349: istore #8
    //   351: goto -> 658
    //   354: swap
    //   355: ldc_w 255178145
    //   358: ldc_w 1057821199
    //   361: dup_x1
    //   362: imul
    //   363: isub
    //   364: ldc_w -1141564503
    //   367: ixor
    //   368: dup2
    //   369: if_icmpge -> 235
    //   372: pop
    //   373: dup2
    //   374: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   379: dup
    //   380: ldc_w 61440
    //   383: iand
    //   384: bipush #12
    //   386: ishr
    //   387: swap
    //   388: iconst_4
    //   389: ishl
    //   390: ior
    //   391: iconst_2
    //   392: isub
    //   393: dup
    //   394: ldc 65534
    //   396: iand
    //   397: iconst_1
    //   398: ishr
    //   399: swap
    //   400: bipush #15
    //   402: ishl
    //   403: ior
    //   404: sipush #176
    //   407: ixor
    //   408: sipush #184
    //   411: isub
    //   412: i2c
    //   413: dup
    //   414: dup2_x2
    //   415: pop2
    //   416: dup2_x2
    //   417: dup2_x1
    //   418: pop2
    //   419: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   424: pop
    //   425: ldc_w 2054751378
    //   428: ldc_w 773031054
    //   431: ishl
    //   432: ldc_w 1092911105
    //   435: ixor
    //   436: iadd
    //   437: swap
    //   438: goto -> 354
    //   441: pop2
    //   442: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   447: goto -> 203
    //   450: iload #8
    //   452: ldc_w 970346557
    //   455: iadd
    //   456: ldc_w 1689467074
    //   459: ixor
    //   460: ldc_w 1192927099
    //   463: ixor
    //   464: ldc_w 1534177431
    //   467: ixor
    //   468: ldc_w 1306374170
    //   471: ixor
    //   472: ldc_w 90880496
    //   475: ixor
    //   476: lookupswitch default -> 512, -2096920152 -> 512, -1113866566 -> 816, 1213363075 -> 576
    //   512: pop2
    //   513: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   518: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   523: aload_2
    //   524: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   529: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   534: ldc_w 698584199
    //   537: dup
    //   538: imul
    //   539: iconst_0
    //   540: ior
    //   541: ldc_w -2131619772
    //   544: iand
    //   545: ldc_w '｝ｑ'
    //   548: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   553: checkcast java/lang/StringBuilder
    //   556: goto -> 904
    //   559: ldc_w 2015423829
    //   562: ldc_w 2144732374
    //   565: swap
    //   566: ishr
    //   567: ldc_w -756093259
    //   570: ixor
    //   571: istore #8
    //   573: goto -> 658
    //   576: pop2
    //   577: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   582: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   587: aload_2
    //   588: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   593: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   598: ldc_w ')'
    //   601: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   606: astore #6
    //   608: aload_0
    //   609: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   614: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   619: ifeq -> 720
    //   622: aload_1
    //   623: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2487;
    //   628: ifnull -> 720
    //   631: aload #6
    //   633: ldc_w -300107147
    //   636: ldc_w 350706439
    //   639: ishr
    //   640: ldc_w -2344588
    //   643: ixor
    //   644: ldc_w 'Ƹ8ɸ﮷'
    //   647: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   652: checkcast java/lang/StringBuilder
    //   655: goto -> 997
    //   658: iload #8
    //   660: ldc_w 1175707981
    //   663: iadd
    //   664: ldc_w 1108936817
    //   667: isub
    //   668: ldc_w 422085128
    //   671: iadd
    //   672: ldc_w 1629668822
    //   675: iadd
    //   676: ldc_w 1326266100
    //   679: ixor
    //   680: ldc_w 81112906
    //   683: iadd
    //   684: lookupswitch default -> 749, -2115420978 -> 749, -1803485354 -> 3, 588113979 -> 1090
    //   720: aload #6
    //   722: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   727: astore #7
    //   729: aload_0
    //   730: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   735: aload_0
    //   736: aload #7
    //   738: <illegal opcode> run : (Lqw;Ljava/lang/String;)Ljava/lang/Runnable;
    //   743: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   748: return
    //   749: swap
    //   750: ldc_w 755398039
    //   753: dup
    //   754: ior
    //   755: ldc_w 755398037
    //   758: ixor
    //   759: dup2
    //   760: if_icmpge -> 1182
    //   763: pop
    //   764: dup2
    //   765: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   770: sipush #235
    //   773: iadd
    //   774: bipush #10
    //   776: isub
    //   777: bipush #116
    //   779: isub
    //   780: iconst_4
    //   781: iadd
    //   782: bipush #94
    //   784: iadd
    //   785: i2c
    //   786: dup
    //   787: dup2_x2
    //   788: pop2
    //   789: dup2_x2
    //   790: dup2_x1
    //   791: pop2
    //   792: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   797: pop
    //   798: ldc_w -1679090626
    //   801: ldc_w -1685694034
    //   804: ishr
    //   805: iconst_1
    //   806: ior
    //   807: sipush #4179
    //   810: iand
    //   811: iadd
    //   812: swap
    //   813: goto -> 904
    //   816: pop2
    //   817: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   822: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   827: aload_2
    //   828: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   833: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   838: ldc_w -1909950411
    //   841: ldc_w 1773111418
    //   844: ixor
    //   845: iconst_0
    //   846: ior
    //   847: ldc_w 134220960
    //   850: iand
    //   851: ldc_w 'ꀯ‮'
    //   854: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   859: checkcast java/lang/StringBuilder
    //   862: goto -> 559
    //   865: aload_1
    //   866: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   871: astore_2
    //   872: aload_2
    //   873: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   878: bipush #-10
    //   880: if_icmplt -> 922
    //   883: return
    //   884: ldc_w -184781619
    //   887: ldc_w -690817120
    //   890: ishl
    //   891: ldc_w 1409957888
    //   894: ior
    //   895: ldc_w 1411305585
    //   898: iand
    //   899: istore #8
    //   901: goto -> 450
    //   904: ldc_w -1125665588
    //   907: dup
    //   908: imul
    //   909: ldc_w -1281844554
    //   912: ior
    //   913: ldc_w -1141318658
    //   916: iand
    //   917: istore #8
    //   919: goto -> 658
    //   922: aload_1
    //   923: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2591;
    //   928: astore_3
    //   929: <illegal opcode> JNT : ()Lnet/minecraft/class_2378;
    //   934: aload_3
    //   935: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2960;
    //   940: astore #4
    //   942: aload #4
    //   944: ifnull -> 283
    //   947: aload #4
    //   949: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   954: goto -> 203
    //   957: aload_0
    //   958: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   963: aload_2
    //   964: aload #5
    //   966: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   971: pop
    //   972: ldc_w -1969423755
    //   975: dup
    //   976: dup_x1
    //   977: ior
    //   978: iadd
    //   979: ldc_w 356119786
    //   982: ixor
    //   983: ldc_w '耴쀷″ꀵ䀵ꀳ쀵쀴‍'
    //   986: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   991: checkcast java/lang/StringBuilder
    //   994: goto -> 354
    //   997: swap
    //   998: ldc_w -694116410
    //   1001: ldc_w -1076091253
    //   1004: iushr
    //   1005: ldc_w 1758230
    //   1008: ixor
    //   1009: dup2
    //   1010: if_icmpge -> 308
    //   1013: pop
    //   1014: dup2
    //   1015: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1020: bipush #40
    //   1022: iadd
    //   1023: dup
    //   1024: ldc 63488
    //   1026: iand
    //   1027: bipush #11
    //   1029: ishr
    //   1030: swap
    //   1031: iconst_5
    //   1032: ishl
    //   1033: ior
    //   1034: dup
    //   1035: ldc 65534
    //   1037: iand
    //   1038: iconst_1
    //   1039: ishr
    //   1040: swap
    //   1041: bipush #15
    //   1043: ishl
    //   1044: ior
    //   1045: dup
    //   1046: ldc_w 65024
    //   1049: iand
    //   1050: bipush #9
    //   1052: ishr
    //   1053: swap
    //   1054: bipush #7
    //   1056: ishl
    //   1057: ior
    //   1058: bipush #95
    //   1060: iadd
    //   1061: i2c
    //   1062: dup
    //   1063: dup2_x2
    //   1064: pop2
    //   1065: dup2_x2
    //   1066: dup2_x1
    //   1067: pop2
    //   1068: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1073: pop
    //   1074: ldc_w 211125273
    //   1077: ldc_w 846569415
    //   1080: ixor
    //   1081: ldc_w 1054874591
    //   1084: ixor
    //   1085: iadd
    //   1086: swap
    //   1087: goto -> 997
    //   1090: swap
    //   1091: ldc_w 634708737
    //   1094: dup
    //   1095: ixor
    //   1096: iconst_2
    //   1097: ixor
    //   1098: dup2
    //   1099: if_icmpge -> 101
    //   1102: pop
    //   1103: dup2
    //   1104: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1109: dup
    //   1110: ldc 32768
    //   1112: iand
    //   1113: bipush #15
    //   1115: ishr
    //   1116: swap
    //   1117: iconst_1
    //   1118: ishl
    //   1119: ior
    //   1120: dup
    //   1121: ldc_w 65504
    //   1124: iand
    //   1125: iconst_5
    //   1126: ishr
    //   1127: swap
    //   1128: bipush #11
    //   1130: ishl
    //   1131: ior
    //   1132: dup
    //   1133: ldc_w 65024
    //   1136: iand
    //   1137: bipush #9
    //   1139: ishr
    //   1140: swap
    //   1141: bipush #7
    //   1143: ishl
    //   1144: ior
    //   1145: sipush #171
    //   1148: isub
    //   1149: sipush #166
    //   1152: isub
    //   1153: i2c
    //   1154: dup
    //   1155: dup2_x2
    //   1156: pop2
    //   1157: dup2_x2
    //   1158: dup2_x1
    //   1159: pop2
    //   1160: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1165: pop
    //   1166: ldc_w -1970315063
    //   1169: dup
    //   1170: dup_x1
    //   1171: ior
    //   1172: ishl
    //   1173: ldc_w 516002305
    //   1176: ixor
    //   1177: iadd
    //   1178: swap
    //   1179: goto -> 559
    //   1182: ldc_w -1976788247
    //   1185: ldc_w -1156983699
    //   1188: ior
    //   1189: ldc_w 73604362
    //   1192: ior
    //   1193: ldc_w 2120686874
    //   1196: iand
    //   1197: istore #8
    //   1199: goto -> 450
    //   1202: ldc_w 1401005034
    //   1205: istore #8
    //   1207: goto -> 865
  }
  
  public void jp(class_2672 paramclass_2672, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: goto -> 416
    //   3: aload #6
    //   5: iconst_1
    //   6: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   11: aload #6
    //   13: aload_1
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   19: astore #7
    //   21: goto -> 27
    //   24: goto -> 704
    //   27: ldc_w 1076216222
    //   30: ldc_w 870751659
    //   33: dup_x1
    //   34: imul
    //   35: ixor
    //   36: ldc_w 880407666
    //   39: ixor
    //   40: istore #12
    //   42: goto -> 355
    //   45: ldc_w -807051483
    //   48: ldc_w -91145596
    //   51: ixor
    //   52: ldc_w -1146450939
    //   55: ior
    //   56: ldc_w -68240025
    //   59: iand
    //   60: istore #12
    //   62: goto -> 282
    //   65: goto -> 424
    //   68: aload #7
    //   70: iconst_1
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   76: aload #7
    //   78: aload #4
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   85: checkcast java/util/List
    //   88: astore #5
    //   90: goto -> 93
    //   93: ldc_w -388223896
    //   96: ldc_w -1794383004
    //   99: iand
    //   100: ldc_w -314635524
    //   103: ixor
    //   104: istore #12
    //   106: goto -> 282
    //   109: aload #6
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   116: ifeq -> 160
    //   119: aload #6
    //   121: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   126: astore #7
    //   128: aload_0
    //   129: aload #7
    //   131: iload_2
    //   132: iload_3
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;II)V
    //   138: goto -> 242
    //   141: ldc_w 1014088749
    //   144: dup
    //   145: iushr
    //   146: ldc_w 1130269327
    //   149: ixor
    //   150: istore #12
    //   152: goto -> 976
    //   155: astore #8
    //   157: goto -> 449
    //   160: ldc_w -927976601
    //   163: ldc_w -1095152493
    //   166: imul
    //   167: ldc_w 349017371
    //   170: ixor
    //   171: istore #12
    //   173: goto -> 976
    //   176: ldc_w 6377187
    //   179: ldc_w -579123092
    //   182: ixor
    //   183: ldc_w -731461862
    //   186: ixor
    //   187: istore #12
    //   189: goto -> 355
    //   192: aload #4
    //   194: ifnonnull -> 681
    //   197: return
    //   198: iconst_0
    //   199: istore #8
    //   201: iconst_0
    //   202: istore #9
    //   204: aload #7
    //   206: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   221: astore #10
    //   223: goto -> 262
    //   226: ldc_w -1563378289
    //   229: ldc_w -2132468177
    //   232: ishl
    //   233: ldc_w 738915711
    //   236: ixor
    //   237: istore #12
    //   239: goto -> 465
    //   242: ldc_w -1397971374
    //   245: ldc_w 566802866
    //   248: iand
    //   249: ldc_w -655144319
    //   252: ior
    //   253: ldc_w -604255283
    //   256: iand
    //   257: istore #12
    //   259: goto -> 976
    //   262: ldc_w 1283196194
    //   265: ldc_w -1669972944
    //   268: ishl
    //   269: ldc_w -255808853
    //   272: ior
    //   273: ldc_w -187895893
    //   276: iand
    //   277: istore #12
    //   279: goto -> 465
    //   282: iload #12
    //   284: ldc_w 1767015188
    //   287: ixor
    //   288: ldc_w 1627594196
    //   291: ixor
    //   292: ldc_w 1786396248
    //   295: iadd
    //   296: ldc_w 347873176
    //   299: isub
    //   300: ldc_w 835505366
    //   303: ixor
    //   304: ldc_w 38043656
    //   307: isub
    //   308: lookupswitch default -> 68, -2002542654 -> 65, 913120875 -> 68
    //   336: ldc_w -552193515
    //   339: dup
    //   340: swap
    //   341: isub
    //   342: ldc_w -755377245
    //   345: ior
    //   346: ldc_w -554042381
    //   349: iand
    //   350: istore #12
    //   352: goto -> 570
    //   355: iload #12
    //   357: ldc_w 204502038
    //   360: isub
    //   361: ldc_w 466714454
    //   364: ixor
    //   365: ldc_w 1234381194
    //   368: isub
    //   369: ldc_w 1993508071
    //   372: ixor
    //   373: ldc_w 1150784898
    //   376: ixor
    //   377: ldc_w 803156075
    //   380: ixor
    //   381: lookupswitch default -> 24, -2138035823 -> 198, -1010246572 -> 441, -526886929 -> 24
    //   416: ldc_w -1874090859
    //   419: istore #12
    //   421: goto -> 808
    //   424: ldc_w -281569006
    //   427: ldc_w 1654752469
    //   430: swap
    //   431: ishl
    //   432: ldc_w 1422565013
    //   435: ixor
    //   436: istore #12
    //   438: goto -> 976
    //   441: aload #7
    //   443: ifnonnull -> 176
    //   446: goto -> 744
    //   449: ldc_w -474597740
    //   452: ldc_w 1457868532
    //   455: iand
    //   456: ldc_w -1098405224
    //   459: ixor
    //   460: istore #12
    //   462: goto -> 976
    //   465: iload #12
    //   467: ldc_w 1684788560
    //   470: ixor
    //   471: ldc_w 905039711
    //   474: iadd
    //   475: ldc_w 1231039055
    //   478: isub
    //   479: ldc_w 796126099
    //   482: iadd
    //   483: ldc_w 1564239923
    //   486: isub
    //   487: ldc_w 1250883192
    //   490: isub
    //   491: lookupswitch default -> 640, -1964977625 -> 700, 82162163 -> 640, 1638148824 -> 722
    //   524: aload #5
    //   526: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   531: astore #6
    //   533: goto -> 242
    //   536: aload #5
    //   538: ifnull -> 141
    //   541: aload #5
    //   543: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   548: ifeq -> 832
    //   551: goto -> 141
    //   554: ldc_w -664491521
    //   557: ldc_w -1031393757
    //   560: iand
    //   561: ldc_w 1225131411
    //   564: ixor
    //   565: istore #12
    //   567: goto -> 465
    //   570: iload #12
    //   572: ldc_w 1326826101
    //   575: iadd
    //   576: ldc_w 1522723831
    //   579: ixor
    //   580: ldc_w 1320256024
    //   583: isub
    //   584: ldc_w 1922262689
    //   587: ixor
    //   588: ldc_w 1828226005
    //   591: iadd
    //   592: ldc_w 472650137
    //   595: ixor
    //   596: lookupswitch default -> 697, -785625066 -> 697, -642971438 -> 1060
    //   624: ldc_w 1475543374
    //   627: ldc_w 128791280
    //   630: ixor
    //   631: ldc_w 2103697600
    //   634: ixor
    //   635: istore #12
    //   637: goto -> 855
    //   640: aload #10
    //   642: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   647: ifeq -> 554
    //   650: aload #10
    //   652: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   657: checkcast java/lang/reflect/Field
    //   660: astore #11
    //   662: aload #11
    //   664: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   669: ldc_w [B
    //   672: if_acmpne -> 336
    //   675: iconst_1
    //   676: istore #8
    //   678: goto -> 336
    //   681: ldc_w -2113864568
    //   684: ldc_w 226665033
    //   687: ior
    //   688: ldc_w -1310429298
    //   691: ixor
    //   692: istore #12
    //   694: goto -> 855
    //   697: goto -> 262
    //   700: goto -> 744
    //   703: return
    //   704: ldc_w 464282907
    //   707: dup
    //   708: ishl
    //   709: ldc_w 1214762440
    //   712: ior
    //   713: ldc_w 1752682447
    //   716: iand
    //   717: istore #12
    //   719: goto -> 355
    //   722: iload #8
    //   724: ifeq -> 226
    //   727: iload #9
    //   729: ifeq -> 226
    //   732: aload #7
    //   734: astore #4
    //   736: goto -> 624
    //   739: astore #8
    //   741: goto -> 744
    //   744: aload #5
    //   746: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   751: ifeq -> 624
    //   754: aload #5
    //   756: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   761: checkcast java/lang/reflect/Field
    //   764: astore #6
    //   766: aload #6
    //   768: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   773: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   778: ifeq -> 3
    //   781: goto -> 744
    //   784: ldc_w 1045542810
    //   787: ldc_w 768714542
    //   790: ldc_w 1731308621
    //   793: iand
    //   794: imul
    //   795: ldc_w -999639985
    //   798: ior
    //   799: ldc_w -294716337
    //   802: iand
    //   803: istore #12
    //   805: goto -> 570
    //   808: aconst_null
    //   809: astore #4
    //   811: aload_1
    //   812: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   817: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   822: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   827: astore #5
    //   829: goto -> 744
    //   832: ldc_w 546209317
    //   835: ldc_w -1790131050
    //   838: dup_x1
    //   839: iadd
    //   840: ior
    //   841: ldc_w 1210059152
    //   844: ior
    //   845: ldc_w 2121722291
    //   848: iand
    //   849: istore #12
    //   851: goto -> 976
    //   854: return
    //   855: iload #12
    //   857: ldc_w 881792573
    //   860: isub
    //   861: ldc_w 1956435236
    //   864: isub
    //   865: ldc_w 116556790
    //   868: ixor
    //   869: ldc_w 535215563
    //   872: isub
    //   873: ldc_w 185373245
    //   876: isub
    //   877: ldc_w 1503538719
    //   880: ixor
    //   881: lookupswitch default -> 192, 242103804 -> 192, 826996759 -> 908
    //   908: aconst_null
    //   909: astore #5
    //   911: aload #4
    //   913: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   918: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   923: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   928: astore #6
    //   930: goto -> 449
    //   933: aload #6
    //   935: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   940: ifeq -> 424
    //   943: aload #6
    //   945: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   950: checkcast java/lang/reflect/Field
    //   953: astore #7
    //   955: ldc_w java/util/List
    //   958: aload #7
    //   960: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   965: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   970: ifne -> 45
    //   973: goto -> 449
    //   976: iload #12
    //   978: ldc_w 1692983455
    //   981: ixor
    //   982: ldc_w 1944504806
    //   985: iadd
    //   986: ldc_w 111906590
    //   989: ixor
    //   990: ldc_w 1578713053
    //   993: isub
    //   994: ldc_w 1145139335
    //   997: iadd
    //   998: ldc_w 1905184594
    //   1001: ixor
    //   1002: lookupswitch default -> 536, -2117139133 -> 933, -688118255 -> 703, -221199850 -> 854, 31024100 -> 524, 160446154 -> 536, 2129945750 -> 109
    //   1060: ldc_w java/util/List
    //   1063: aload #11
    //   1065: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   1070: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1075: ifeq -> 784
    //   1078: iconst_1
    //   1079: istore #9
    //   1081: goto -> 784
    // Exception table:
    //   from	to	target	type
    //   3	27	739	java/lang/Exception
    //   45	93	155	java/lang/Exception
  }
  
  public void hp(Object paramObject, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: goto -> 1122
    //   3: ldc_w 2116469785
    //   6: ldc_w 1097195846
    //   9: ishl
    //   10: ldc_w -2004087621
    //   13: ixor
    //   14: istore #16
    //   16: goto -> 866
    //   19: goto -> 53
    //   22: aload #8
    //   24: iconst_1
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   30: goto -> 33
    //   33: ldc_w 2041982602
    //   36: ldc_w -1783613487
    //   39: iushr
    //   40: ldc_w -1506670703
    //   43: ior
    //   44: ldc_w -285292623
    //   47: iand
    //   48: istore #16
    //   50: goto -> 866
    //   53: ldc_w -1097769738
    //   56: ldc_w -1049476719
    //   59: iushr
    //   60: ldc_w 423766304
    //   63: ixor
    //   64: istore #16
    //   66: goto -> 866
    //   69: ldc_w -1655374294
    //   72: ldc_w -1093387799
    //   75: iadd
    //   76: ldc_w -1068485362
    //   79: ior
    //   80: ldc_w -495601873
    //   83: iand
    //   84: istore #16
    //   86: goto -> 866
    //   89: aload #8
    //   91: aload_1
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   97: astore #10
    //   99: aload #10
    //   101: instanceof net/minecraft/class_2487
    //   104: ifeq -> 210
    //   107: aload #10
    //   109: checkcast net/minecraft/class_2487
    //   112: astore #9
    //   114: aload #9
    //   116: astore #6
    //   118: goto -> 210
    //   121: aload #8
    //   123: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   128: <illegal opcode> JNT : ()Ljava/lang/Class;
    //   133: if_acmpne -> 69
    //   136: aload #4
    //   138: aload #8
    //   140: aload_1
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   146: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   156: pop
    //   157: goto -> 210
    //   160: ldc_w net/minecraft/class_2591
    //   163: aload #8
    //   165: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   175: ifeq -> 194
    //   178: aload #8
    //   180: aload_1
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   186: checkcast net/minecraft/class_2591
    //   189: astore #5
    //   191: goto -> 210
    //   194: ldc_w -1021477730
    //   197: ldc_w 1575198047
    //   200: isub
    //   201: ldc_w 483531493
    //   204: ixor
    //   205: istore #16
    //   207: goto -> 866
    //   210: goto -> 213
    //   213: goto -> 603
    //   216: aload #4
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   223: iconst_2
    //   224: if_icmpge -> 617
    //   227: return
    //   228: swap
    //   229: ldc_w -1055151172
    //   232: ldc_w 1179926584
    //   235: ishr
    //   236: bipush #-55
    //   238: ixor
    //   239: dup2
    //   240: if_icmpge -> 1051
    //   243: pop
    //   244: dup2
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   250: sipush #231
    //   253: isub
    //   254: dup
    //   255: ldc 65532
    //   257: iand
    //   258: iconst_2
    //   259: ishr
    //   260: swap
    //   261: bipush #14
    //   263: ishl
    //   264: ior
    //   265: dup
    //   266: ldc_w 61440
    //   269: iand
    //   270: bipush #12
    //   272: ishr
    //   273: swap
    //   274: iconst_4
    //   275: ishl
    //   276: ior
    //   277: dup
    //   278: ldc_w 65504
    //   281: iand
    //   282: iconst_5
    //   283: ishr
    //   284: swap
    //   285: bipush #11
    //   287: ishl
    //   288: ior
    //   289: iconst_3
    //   290: iadd
    //   291: i2c
    //   292: dup
    //   293: dup2_x2
    //   294: pop2
    //   295: dup2_x2
    //   296: dup2_x1
    //   297: pop2
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   303: pop
    //   304: ldc_w -2099985765
    //   307: dup
    //   308: isub
    //   309: iconst_1
    //   310: ixor
    //   311: iadd
    //   312: swap
    //   313: goto -> 228
    //   316: iload #16
    //   318: ldc_w 1592708324
    //   321: ixor
    //   322: ldc_w 1028746041
    //   325: ixor
    //   326: ldc_w 1724078760
    //   329: isub
    //   330: ldc_w 767579520
    //   333: ixor
    //   334: ldc_w 154030708
    //   337: isub
    //   338: ldc_w 625830599
    //   341: isub
    //   342: lookupswitch default -> 1771, -846035966 -> 1771, -164973946 -> 1692, 1214147931 -> 512
    //   376: ldc_w -465704226
    //   379: ldc_w -1736687770
    //   382: imul
    //   383: ldc_w -1056950668
    //   386: ixor
    //   387: ldc_w '㭣㟣㙣㟣㡣㱣㟣'
    //   390: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   395: checkcast java/lang/StringBuilder
    //   398: goto -> 1326
    //   401: pop2
    //   402: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   407: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   412: iload #10
    //   414: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   419: ldc_w ')'
    //   422: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   427: astore #14
    //   429: aload_0
    //   430: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   440: ifeq -> 1022
    //   443: aload #6
    //   445: ifnull -> 1022
    //   448: aload #14
    //   450: ldc_w 59306649
    //   453: ldc_w -2112672203
    //   456: imul
    //   457: iconst_0
    //   458: ior
    //   459: ldc_w 898828306
    //   462: iand
    //   463: ldc_w '腗至臛臿膑'
    //   466: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   471: checkcast java/lang/StringBuilder
    //   474: goto -> 727
    //   477: ldc_w -1816967244
    //   480: dup
    //   481: isub
    //   482: ldc_w -1835493905
    //   485: ior
    //   486: ldc_w -1212312065
    //   489: iand
    //   490: istore #16
    //   492: goto -> 1630
    //   495: astore #12
    //   497: aload #12
    //   499: ifnull -> 376
    //   502: aload #12
    //   504: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   509: goto -> 1273
    //   512: swap
    //   513: ldc_w -136368741
    //   516: ldc_w 1872238061
    //   519: imul
    //   520: iconst_0
    //   521: ior
    //   522: ldc_w -301395963
    //   525: iand
    //   526: dup2
    //   527: if_icmpge -> 1004
    //   530: pop
    //   531: dup2
    //   532: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   537: bipush #105
    //   539: iadd
    //   540: bipush #39
    //   542: iadd
    //   543: dup
    //   544: ldc_w 65528
    //   547: iand
    //   548: iconst_3
    //   549: ishr
    //   550: swap
    //   551: bipush #13
    //   553: ishl
    //   554: ior
    //   555: sipush #239
    //   558: isub
    //   559: dup
    //   560: ldc_w 65024
    //   563: iand
    //   564: bipush #9
    //   566: ishr
    //   567: swap
    //   568: bipush #7
    //   570: ishl
    //   571: ior
    //   572: i2c
    //   573: dup
    //   574: dup2_x2
    //   575: pop2
    //   576: dup2_x2
    //   577: dup2_x1
    //   578: pop2
    //   579: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   584: pop
    //   585: ldc_w -1665944389
    //   588: ldc_w 1229557614
    //   591: ishl
    //   592: iconst_1
    //   593: ior
    //   594: ldc_w 43057289
    //   597: iand
    //   598: iadd
    //   599: swap
    //   600: goto -> 1306
    //   603: ldc_w -1228070466
    //   606: dup
    //   607: ishl
    //   608: ldc_w -943179120
    //   611: ixor
    //   612: istore #16
    //   614: goto -> 944
    //   617: ldc_w -123419446
    //   620: ldc_w -137275103
    //   623: swap
    //   624: ishl
    //   625: ldc_w -2004616904
    //   628: ior
    //   629: ldc_w -1466433540
    //   632: iand
    //   633: istore #16
    //   635: goto -> 944
    //   638: pop2
    //   639: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   644: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   649: iload #8
    //   651: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   656: ldc_w -388503043
    //   659: ldc_w 811019365
    //   662: ishr
    //   663: ldc_w -12140721
    //   666: ixor
    //   667: ldc_w 'ﾬﾠ'
    //   670: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   675: checkcast java/lang/StringBuilder
    //   678: goto -> 1134
    //   681: pop2
    //   682: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   687: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   692: aload #6
    //   694: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   699: pop
    //   700: goto -> 1022
    //   703: ldc_w 825732854
    //   706: ldc_w -2057264993
    //   709: ldc_w 1254766531
    //   712: ishr
    //   713: iand
    //   714: ldc_w -2112154868
    //   717: ior
    //   718: ldc_w -19154068
    //   721: iand
    //   722: istore #16
    //   724: goto -> 1456
    //   727: swap
    //   728: ldc_w 2047348568
    //   731: ldc_w 1862736730
    //   734: imul
    //   735: iconst_5
    //   736: ior
    //   737: ldc_w -2013003763
    //   740: iand
    //   741: dup2
    //   742: if_icmpge -> 681
    //   745: pop
    //   746: dup2
    //   747: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   752: dup
    //   753: ldc 65532
    //   755: iand
    //   756: iconst_2
    //   757: ishr
    //   758: swap
    //   759: bipush #14
    //   761: ishl
    //   762: ior
    //   763: bipush #43
    //   765: isub
    //   766: dup
    //   767: ldc_w 57344
    //   770: iand
    //   771: bipush #13
    //   773: ishr
    //   774: swap
    //   775: iconst_3
    //   776: ishl
    //   777: ior
    //   778: sipush #215
    //   781: isub
    //   782: dup
    //   783: ldc 65532
    //   785: iand
    //   786: iconst_2
    //   787: ishr
    //   788: swap
    //   789: bipush #14
    //   791: ishl
    //   792: ior
    //   793: i2c
    //   794: dup
    //   795: dup2_x2
    //   796: pop2
    //   797: dup2_x2
    //   798: dup2_x1
    //   799: pop2
    //   800: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   805: pop
    //   806: ldc_w 1957332277
    //   809: ldc_w 1883524636
    //   812: isub
    //   813: ldc_w 73807640
    //   816: ixor
    //   817: iadd
    //   818: swap
    //   819: goto -> 727
    //   822: aload #4
    //   824: iconst_0
    //   825: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   830: checkcast java/lang/Integer
    //   833: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   838: istore #7
    //   840: aload #4
    //   842: iconst_1
    //   843: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   848: checkcast java/lang/Integer
    //   851: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   856: istore #8
    //   858: iload #8
    //   860: bipush #-10
    //   862: if_icmplt -> 1211
    //   865: return
    //   866: iload #16
    //   868: ldc_w 2132715942
    //   871: isub
    //   872: ldc_w 1561859507
    //   875: iadd
    //   876: ldc_w 1642085821
    //   879: isub
    //   880: ldc_w 1275667109
    //   883: isub
    //   884: ldc_w 1221478359
    //   887: ixor
    //   888: ldc_w 1413185773
    //   891: iadd
    //   892: lookupswitch default -> 19, -843132322 -> 22, -221784616 -> 19, 210405466 -> 160, 896603967 -> 89, 1440237233 -> 121
    //   944: iload #16
    //   946: ldc_w 662511248
    //   949: isub
    //   950: ldc_w 1317646427
    //   953: ixor
    //   954: ldc_w 404127861
    //   957: iadd
    //   958: ldc_w 919506773
    //   961: ixor
    //   962: ldc_w 1476897780
    //   965: isub
    //   966: ldc_w 785519194
    //   969: ixor
    //   970: lookupswitch default -> 216, 818261120 -> 216, 933078547 -> 822, 1994253771 -> 1097
    //   1004: ldc_w 1165965076
    //   1007: dup
    //   1008: ixor
    //   1009: ldc_w 1504751418
    //   1012: ior
    //   1013: ldc_w -100876417
    //   1016: iand
    //   1017: istore #16
    //   1019: goto -> 1630
    //   1022: aload #14
    //   1024: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1029: astore #15
    //   1031: aload_0
    //   1032: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1037: aload_0
    //   1038: aload #15
    //   1040: <illegal opcode> run : (Lqw;Ljava/lang/String;)Ljava/lang/Runnable;
    //   1045: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1050: return
    //   1051: pop2
    //   1052: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1057: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1062: checkcast java/lang/StringBuilder
    //   1065: aload #13
    //   1067: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1072: ldc_w 1875436748
    //   1075: ldc_w -31469131
    //   1078: iushr
    //   1079: sipush #894
    //   1082: ixor
    //   1083: ldc_w '۪ᛮ䛯۪蛪'
    //   1086: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1091: checkcast java/lang/StringBuilder
    //   1094: goto -> 1306
    //   1097: aload #7
    //   1099: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1104: ifeq -> 1610
    //   1107: aload #7
    //   1109: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1114: checkcast java/lang/reflect/Field
    //   1117: astore #8
    //   1119: goto -> 3
    //   1122: ldc_w -1445803188
    //   1125: istore #16
    //   1127: goto -> 1418
    //   1130: aconst_null
    //   1131: goto -> 495
    //   1134: ldc_w 1233080440
    //   1137: ldc_w -1296312826
    //   1140: iushr
    //   1141: ldc_w 311571252
    //   1144: ior
    //   1145: ldc_w 1537094460
    //   1148: iand
    //   1149: istore #16
    //   1151: goto -> 316
    //   1154: pop2
    //   1155: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1160: goto -> 1273
    //   1163: ldc_w 829306806
    //   1166: ldc_w 655688359
    //   1169: dup_x1
    //   1170: iushr
    //   1171: ishr
    //   1172: ldc_w -69761289
    //   1175: ixor
    //   1176: istore #16
    //   1178: goto -> 1456
    //   1181: astore #9
    //   1183: goto -> 213
    //   1186: astore #9
    //   1188: goto -> 603
    //   1191: ldc_w 1909370935
    //   1194: ldc_w -1038882821
    //   1197: iushr
    //   1198: ldc_w 1791234593
    //   1201: ior
    //   1202: ldc_w -84665421
    //   1205: iand
    //   1206: istore #16
    //   1208: goto -> 1630
    //   1211: iload_2
    //   1212: bipush #16
    //   1214: imul
    //   1215: iload #7
    //   1217: iconst_4
    //   1218: ishr
    //   1219: bipush #15
    //   1221: iand
    //   1222: iadd
    //   1223: istore #9
    //   1225: iload_3
    //   1226: bipush #16
    //   1228: imul
    //   1229: iload #7
    //   1231: bipush #15
    //   1233: iand
    //   1234: iadd
    //   1235: istore #10
    //   1237: iload #9
    //   1239: iload #8
    //   1241: iload #10
    //   1243: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1248: checkcast net/minecraft/class_2338
    //   1251: astore #11
    //   1253: aload #5
    //   1255: ifnull -> 1130
    //   1258: <illegal opcode> JNT : ()Lnet/minecraft/class_2378;
    //   1263: aload #5
    //   1265: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2960;
    //   1270: goto -> 495
    //   1273: astore #13
    //   1275: aload_0
    //   1276: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1281: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1286: ifeq -> 1528
    //   1289: aload_0
    //   1290: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   1295: aload #11
    //   1297: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1302: ifeq -> 1528
    //   1305: return
    //   1306: ldc_w 1357256367
    //   1309: ldc_w -494133197
    //   1312: ixor
    //   1313: ldc_w -2147452317
    //   1316: ior
    //   1317: ldc_w -286065053
    //   1320: iand
    //   1321: istore #16
    //   1323: goto -> 316
    //   1326: swap
    //   1327: ldc_w -1708632090
    //   1330: ldc_w 1367202487
    //   1333: ldc_w 115664140
    //   1336: iadd
    //   1337: imul
    //   1338: bipush #7
    //   1340: ior
    //   1341: ldc_w -1063251641
    //   1344: iand
    //   1345: dup2
    //   1346: if_icmpge -> 1154
    //   1349: pop
    //   1350: dup2
    //   1351: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1356: sipush #158
    //   1359: isub
    //   1360: bipush #86
    //   1362: ixor
    //   1363: sipush #246
    //   1366: isub
    //   1367: sipush #227
    //   1370: iadd
    //   1371: dup
    //   1372: ldc_w 65408
    //   1375: iand
    //   1376: bipush #7
    //   1378: ishr
    //   1379: swap
    //   1380: bipush #9
    //   1382: ishl
    //   1383: ior
    //   1384: i2c
    //   1385: dup
    //   1386: dup2_x2
    //   1387: pop2
    //   1388: dup2_x2
    //   1389: dup2_x1
    //   1390: pop2
    //   1391: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1396: pop
    //   1397: ldc_w 1155026922
    //   1400: ldc_w 408420719
    //   1403: dup2
    //   1404: iadd
    //   1405: imul
    //   1406: isub
    //   1407: iconst_1
    //   1408: ior
    //   1409: ldc_w 33817125
    //   1412: iand
    //   1413: iadd
    //   1414: swap
    //   1415: goto -> 1326
    //   1418: iconst_2
    //   1419: <illegal opcode> JNT : (I)Ljava/lang/Object;
    //   1424: checkcast java/util/ArrayList
    //   1427: astore #4
    //   1429: aconst_null
    //   1430: astore #5
    //   1432: aconst_null
    //   1433: astore #6
    //   1435: aload_1
    //   1436: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   1441: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   1446: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   1451: astore #7
    //   1453: goto -> 603
    //   1456: iload #16
    //   1458: ldc_w 220380210
    //   1461: ixor
    //   1462: ldc_w 324903432
    //   1465: ixor
    //   1466: ldc_w 598216618
    //   1469: ixor
    //   1470: ldc_w 1542058245
    //   1473: isub
    //   1474: ldc_w 1324326660
    //   1477: isub
    //   1478: ldc_w 624829538
    //   1481: iadd
    //   1482: lookupswitch default -> 1181, 170956533 -> 1181, 1080389030 -> 1186
    //   1508: ldc_w 1402691186
    //   1511: ldc_w -405107241
    //   1514: imul
    //   1515: ldc_w 1244317696
    //   1518: ior
    //   1519: ldc_w -617681735
    //   1522: iand
    //   1523: istore #16
    //   1525: goto -> 316
    //   1528: aload_0
    //   1529: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   1534: aload #11
    //   1536: aload #13
    //   1538: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1543: pop
    //   1544: ldc_w -270850669
    //   1547: ldc_w -1365135058
    //   1550: iadd
    //   1551: iconst_0
    //   1552: ior
    //   1553: ldc_w 8595470
    //   1556: iand
    //   1557: ldc_w 'Χ˧ЏѷпЧηǏ'
    //   1560: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1565: checkcast java/lang/StringBuilder
    //   1568: goto -> 228
    //   1571: pop2
    //   1572: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1577: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1582: iload #9
    //   1584: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   1589: ldc_w -371994076
    //   1592: dup
    //   1593: ixor
    //   1594: iconst_0
    //   1595: ixor
    //   1596: ldc_w 'āõ'
    //   1599: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1604: checkcast java/lang/StringBuilder
    //   1607: goto -> 1508
    //   1610: ldc_w 1475096345
    //   1613: ldc_w -994251344
    //   1616: imul
    //   1617: ldc_w -1918241779
    //   1620: ior
    //   1621: ldc_w -1884294065
    //   1624: iand
    //   1625: istore #16
    //   1627: goto -> 944
    //   1630: iload #16
    //   1632: ldc_w 148973975
    //   1635: iadd
    //   1636: ldc_w 153983782
    //   1639: ixor
    //   1640: ldc_w 876932775
    //   1643: iadd
    //   1644: ldc_w 603893929
    //   1647: ixor
    //   1648: ldc_w 1211438226
    //   1651: iadd
    //   1652: ldc_w 1815068982
    //   1655: ixor
    //   1656: lookupswitch default -> 1571, -1608820737 -> 1571, -1186491062 -> 638, 1102281142 -> 401
    //   1692: swap
    //   1693: ldc_w -1903187188
    //   1696: ldc_w 1937397059
    //   1699: ixor
    //   1700: iconst_0
    //   1701: ior
    //   1702: ldc_w 33554722
    //   1705: iand
    //   1706: dup2
    //   1707: if_icmpge -> 477
    //   1710: pop
    //   1711: dup2
    //   1712: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1717: sipush #225
    //   1720: iadd
    //   1721: bipush #64
    //   1723: ixor
    //   1724: dup
    //   1725: iconst_0
    //   1726: iand
    //   1727: bipush #16
    //   1729: ishr
    //   1730: swap
    //   1731: iconst_0
    //   1732: ishl
    //   1733: ior
    //   1734: bipush #100
    //   1736: isub
    //   1737: bipush #61
    //   1739: isub
    //   1740: i2c
    //   1741: dup
    //   1742: dup2_x2
    //   1743: pop2
    //   1744: dup2_x2
    //   1745: dup2_x1
    //   1746: pop2
    //   1747: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1752: pop
    //   1753: ldc_w -1231585244
    //   1756: dup
    //   1757: ldc_w 822054610
    //   1760: imul
    //   1761: ior
    //   1762: ldc_w -1212705363
    //   1765: ixor
    //   1766: iadd
    //   1767: swap
    //   1768: goto -> 1134
    //   1771: swap
    //   1772: ldc_w 1537067387
    //   1775: dup
    //   1776: imul
    //   1777: ldc_w 829448475
    //   1780: ixor
    //   1781: dup2
    //   1782: if_icmpge -> 1191
    //   1785: pop
    //   1786: dup2
    //   1787: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1792: sipush #234
    //   1795: isub
    //   1796: sipush #150
    //   1799: iadd
    //   1800: dup
    //   1801: iconst_0
    //   1802: iand
    //   1803: bipush #16
    //   1805: ishr
    //   1806: swap
    //   1807: iconst_0
    //   1808: ishl
    //   1809: ior
    //   1810: sipush #169
    //   1813: ixor
    //   1814: bipush #40
    //   1816: ixor
    //   1817: i2c
    //   1818: dup
    //   1819: dup2_x2
    //   1820: pop2
    //   1821: dup2_x2
    //   1822: dup2_x1
    //   1823: pop2
    //   1824: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1829: pop
    //   1830: ldc_w 1175683269
    //   1833: ldc_w -755067932
    //   1836: ixor
    //   1837: iconst_1
    //   1838: ior
    //   1839: ldc_w 1645363337
    //   1842: iand
    //   1843: iadd
    //   1844: swap
    //   1845: goto -> 1508
    // Exception table:
    //   from	to	target	type
    //   3	33	1163	java/lang/Exception
    //   53	210	703	java/lang/Exception
  }
  
  public static pw zp(String paramString, int paramInt) {
    // Byte code:
    //   0: goto -> 1309
    //   3: ldc_w 70137087
    //   6: ldc_w -687365909
    //   9: iushr
    //   10: ldc_w 1161059537
    //   13: ixor
    //   14: istore #4
    //   16: goto -> 365
    //   19: pop2
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   30: ifeq -> 2122
    //   33: iconst_1
    //   34: istore_3
    //   35: goto -> 2122
    //   38: ldc_w 95967838
    //   41: ldc_w 508485135
    //   44: isub
    //   45: ldc_w 803998564
    //   48: ixor
    //   49: istore #4
    //   51: goto -> 365
    //   54: pop2
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   65: ifeq -> 2122
    //   68: iconst_3
    //   69: istore_3
    //   70: goto -> 2122
    //   73: ldc_w -927351357
    //   76: ldc_w -335577592
    //   79: iadd
    //   80: ldc_w -1130441158
    //   83: ixor
    //   84: istore #4
    //   86: goto -> 89
    //   89: iload #4
    //   91: ldc_w 1336103350
    //   94: iadd
    //   95: ldc_w 2008853692
    //   98: iadd
    //   99: ldc_w 1124207964
    //   102: isub
    //   103: ldc_w 857418044
    //   106: ixor
    //   107: ldc_w 2028100117
    //   110: isub
    //   111: ldc_w 814870881
    //   114: iadd
    //   115: lookupswitch default -> 818, -1889996618 -> 2578, -1838522049 -> 2394, -1310225176 -> 2734, -903198212 -> 1852, -739807265 -> 2700, -200858652 -> 2421, -137429455 -> 1468, 26208412 -> 1990, 199672105 -> 1335, 227342637 -> 1924, 249514052 -> 2334, 384271492 -> 1672, 398326632 -> 1756, 840794518 -> 2279, 865956472 -> 2055, 940136724 -> 2362, 972111017 -> 1774, 1742972454 -> 818, 2001636743 -> 2011, 2084550417 -> 1728
    //   284: swap
    //   285: ldc_w 1786682764
    //   288: ldc_w -1567373201
    //   291: imul
    //   292: ldc_w 660582318
    //   295: ixor
    //   296: dup2
    //   297: if_icmpge -> 2542
    //   300: pop
    //   301: dup2
    //   302: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   307: sipush #225
    //   310: isub
    //   311: sipush #178
    //   314: isub
    //   315: sipush #159
    //   318: ixor
    //   319: sipush #160
    //   322: isub
    //   323: dup
    //   324: ldc 65532
    //   326: iand
    //   327: iconst_2
    //   328: ishr
    //   329: swap
    //   330: bipush #14
    //   332: ishl
    //   333: ior
    //   334: i2c
    //   335: dup
    //   336: dup2_x2
    //   337: pop2
    //   338: dup2_x2
    //   339: dup2_x1
    //   340: pop2
    //   341: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   346: pop
    //   347: ldc_w 1301666467
    //   350: ldc_w 736157117
    //   353: imul
    //   354: iconst_0
    //   355: ior
    //   356: ldc_w -1597241215
    //   359: iand
    //   360: iadd
    //   361: swap
    //   362: goto -> 1690
    //   365: iload #4
    //   367: ldc_w 1743231883
    //   370: ixor
    //   371: ldc_w 1972633642
    //   374: isub
    //   375: ldc_w 582921160
    //   378: ixor
    //   379: ldc_w 423649187
    //   382: ixor
    //   383: ldc_w 607201596
    //   386: isub
    //   387: ldc_w 1841307786
    //   390: ixor
    //   391: lookupswitch default -> 2142, -2037339997 -> 2602, -1937137252 -> 1056, -1338061205 -> 630, -1159934412 -> 2142, -1061520499 -> 284, 525380695 -> 2442, 1507981543 -> 1145, 1922289815 -> 956, 2135457272 -> 472
    //   472: swap
    //   473: ldc_w -1501461691
    //   476: ldc_w 1106891258
    //   479: imul
    //   480: ldc_w -1983740302
    //   483: ixor
    //   484: dup2
    //   485: if_icmpge -> 566
    //   488: pop
    //   489: dup2
    //   490: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   495: dup
    //   496: ldc 65520
    //   498: iand
    //   499: iconst_4
    //   500: ishr
    //   501: swap
    //   502: bipush #12
    //   504: ishl
    //   505: ior
    //   506: dup
    //   507: ldc 63488
    //   509: iand
    //   510: bipush #11
    //   512: ishr
    //   513: swap
    //   514: iconst_5
    //   515: ishl
    //   516: ior
    //   517: dup
    //   518: ldc_w 65528
    //   521: iand
    //   522: iconst_3
    //   523: ishr
    //   524: swap
    //   525: bipush #13
    //   527: ishl
    //   528: ior
    //   529: bipush #51
    //   531: iadd
    //   532: bipush #100
    //   534: iadd
    //   535: i2c
    //   536: dup
    //   537: dup2_x2
    //   538: pop2
    //   539: dup2_x2
    //   540: dup2_x1
    //   541: pop2
    //   542: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   547: pop
    //   548: ldc_w -1438632154
    //   551: ldc_w 1028005774
    //   554: iand
    //   555: iconst_1
    //   556: ior
    //   557: ldc_w -2019434279
    //   560: iand
    //   561: iadd
    //   562: swap
    //   563: goto -> 2039
    //   566: ldc_w 2073900240
    //   569: ldc_w 36607720
    //   572: ldc_w 874155120
    //   575: ixor
    //   576: isub
    //   577: ldc_w -551062006
    //   580: ixor
    //   581: istore #4
    //   583: goto -> 1562
    //   586: ldc_w -133175409
    //   589: dup
    //   590: ishl
    //   591: ldc_w 296736711
    //   594: ixor
    //   595: istore #4
    //   597: goto -> 89
    //   600: ldc_w -1366552218
    //   603: dup
    //   604: isub
    //   605: ldc_w 806394069
    //   608: ixor
    //   609: istore #4
    //   611: goto -> 1562
    //   614: ldc_w 301519245
    //   617: ldc_w -1821349712
    //   620: imul
    //   621: ldc_w -607492015
    //   624: ixor
    //   625: istore #4
    //   627: goto -> 1562
    //   630: swap
    //   631: ldc_w -476540053
    //   634: ldc_w 1204431395
    //   637: ishl
    //   638: ldc_w 482646861
    //   641: ixor
    //   642: dup2
    //   643: if_icmpge -> 758
    //   646: pop
    //   647: dup2
    //   648: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   653: dup
    //   654: ldc 65520
    //   656: iand
    //   657: iconst_4
    //   658: ishr
    //   659: swap
    //   660: bipush #12
    //   662: ishl
    //   663: ior
    //   664: bipush #122
    //   666: ixor
    //   667: sipush #130
    //   670: isub
    //   671: bipush #62
    //   673: ixor
    //   674: bipush #28
    //   676: iadd
    //   677: i2c
    //   678: dup
    //   679: dup2_x2
    //   680: pop2
    //   681: dup2_x2
    //   682: dup2_x1
    //   683: pop2
    //   684: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   689: pop
    //   690: ldc_w -1674276669
    //   693: dup
    //   694: iushr
    //   695: ldc_w 327586329
    //   698: ixor
    //   699: iadd
    //   700: swap
    //   701: goto -> 38
    //   704: pop2
    //   705: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   710: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   715: ifeq -> 2122
    //   718: iconst_4
    //   719: istore_3
    //   720: goto -> 2122
    //   723: pop2
    //   724: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   729: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   734: ifeq -> 2122
    //   737: iconst_5
    //   738: istore_3
    //   739: goto -> 2122
    //   742: ldc_w -1957484712
    //   745: ldc_w -1370338179
    //   748: ixor
    //   749: ldc_w -510104609
    //   752: ixor
    //   753: istore #4
    //   755: goto -> 89
    //   758: ldc_w 1948771662
    //   761: ldc_w -183888949
    //   764: iand
    //   765: ldc_w 1094787496
    //   768: ior
    //   769: ldc_w 1835644348
    //   772: iand
    //   773: istore #4
    //   775: goto -> 1562
    //   778: ldc_w -305951352
    //   781: ldc_w 49246076
    //   784: iand
    //   785: ldc_w -1606658030
    //   788: ior
    //   789: ldc_w -511706434
    //   792: iand
    //   793: istore #4
    //   795: goto -> 1562
    //   798: ldc_w 1519233610
    //   801: ldc_w -865365522
    //   804: ixor
    //   805: ldc_w 672700747
    //   808: ior
    //   809: ldc_w 1828577099
    //   812: iand
    //   813: istore #4
    //   815: goto -> 89
    //   818: iload_3
    //   819: ldc_w 1746692161
    //   822: isub
    //   823: ldc_w 1463769288
    //   826: isub
    //   827: ldc_w 2000497391
    //   830: ixor
    //   831: ldc_w 602234621
    //   834: iadd
    //   835: ldc_w 767726183
    //   838: isub
    //   839: ldc_w 672544842
    //   842: ixor
    //   843: lookupswitch default -> 2314, 95279328 -> 2086, 95279329 -> 1257, 95279330 -> 2298, 95279331 -> 1546, 95279332 -> 1872, 95279334 -> 798, 95279335 -> 1508, 95279340 -> 1293, 95279341 -> 1243
    //   924: ldc_w -1761120486
    //   927: ldc_w -1570312709
    //   930: iushr
    //   931: ldc_w 1154411416
    //   934: ixor
    //   935: istore #4
    //   937: goto -> 89
    //   940: ldc_w -1378200649
    //   943: ldc_w -927395800
    //   946: ishl
    //   947: ldc_w 162296552
    //   950: ixor
    //   951: istore #4
    //   953: goto -> 365
    //   956: swap
    //   957: ldc_w 1710701324
    //   960: ldc_w 193470455
    //   963: iadd
    //   964: bipush #16
    //   966: ior
    //   967: ldc_w -2038430512
    //   970: iand
    //   971: dup2
    //   972: if_icmpge -> 2562
    //   975: pop
    //   976: dup2
    //   977: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   982: dup
    //   983: iconst_0
    //   984: iand
    //   985: bipush #16
    //   987: ishr
    //   988: swap
    //   989: iconst_0
    //   990: ishl
    //   991: ior
    //   992: dup
    //   993: ldc_w 65024
    //   996: iand
    //   997: bipush #9
    //   999: ishr
    //   1000: swap
    //   1001: bipush #7
    //   1003: ishl
    //   1004: ior
    //   1005: iconst_3
    //   1006: iadd
    //   1007: dup
    //   1008: ldc 32768
    //   1010: iand
    //   1011: bipush #15
    //   1013: ishr
    //   1014: swap
    //   1015: iconst_1
    //   1016: ishl
    //   1017: ior
    //   1018: bipush #89
    //   1020: ixor
    //   1021: i2c
    //   1022: dup
    //   1023: dup2_x2
    //   1024: pop2
    //   1025: dup2_x2
    //   1026: dup2_x1
    //   1027: pop2
    //   1028: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1033: pop
    //   1034: ldc_w 20397672
    //   1037: ldc_w -808920860
    //   1040: ldc_w -2081212186
    //   1043: ishl
    //   1044: ixor
    //   1045: iconst_1
    //   1046: ior
    //   1047: ldc_w 203347991
    //   1050: iand
    //   1051: iadd
    //   1052: swap
    //   1053: goto -> 1952
    //   1056: swap
    //   1057: ldc_w -1890616098
    //   1060: dup
    //   1061: ishr
    //   1062: bipush #15
    //   1064: ior
    //   1065: bipush #15
    //   1067: iand
    //   1068: dup2
    //   1069: if_icmpge -> 1524
    //   1072: pop
    //   1073: dup2
    //   1074: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1079: dup
    //   1080: ldc_w 65504
    //   1083: iand
    //   1084: iconst_5
    //   1085: ishr
    //   1086: swap
    //   1087: bipush #11
    //   1089: ishl
    //   1090: ior
    //   1091: bipush #105
    //   1093: isub
    //   1094: sipush #182
    //   1097: iadd
    //   1098: bipush #48
    //   1100: iadd
    //   1101: dup
    //   1102: ldc_w 65472
    //   1105: iand
    //   1106: bipush #6
    //   1108: ishr
    //   1109: swap
    //   1110: bipush #10
    //   1112: ishl
    //   1113: ior
    //   1114: i2c
    //   1115: dup
    //   1116: dup2_x2
    //   1117: pop2
    //   1118: dup2_x2
    //   1119: dup2_x1
    //   1120: pop2
    //   1121: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1126: pop
    //   1127: ldc_w -1957652484
    //   1130: ldc_w 691664002
    //   1133: dup_x1
    //   1134: ior
    //   1135: ior
    //   1136: ldc_w -1418070017
    //   1139: ixor
    //   1140: iadd
    //   1141: swap
    //   1142: goto -> 940
    //   1145: swap
    //   1146: ldc_w 1005052125
    //   1149: ldc_w -235249779
    //   1152: ishr
    //   1153: bipush #20
    //   1155: ior
    //   1156: ldc_w 2045902997
    //   1159: iand
    //   1160: dup2
    //   1161: if_icmpge -> 614
    //   1164: pop
    //   1165: dup2
    //   1166: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1171: dup
    //   1172: ldc_w 49152
    //   1175: iand
    //   1176: bipush #14
    //   1178: ishr
    //   1179: swap
    //   1180: iconst_2
    //   1181: ishl
    //   1182: ior
    //   1183: dup
    //   1184: ldc 65534
    //   1186: iand
    //   1187: iconst_1
    //   1188: ishr
    //   1189: swap
    //   1190: bipush #15
    //   1192: ishl
    //   1193: ior
    //   1194: bipush #90
    //   1196: isub
    //   1197: sipush #179
    //   1200: isub
    //   1201: dup
    //   1202: ldc 65534
    //   1204: iand
    //   1205: iconst_1
    //   1206: ishr
    //   1207: swap
    //   1208: bipush #15
    //   1210: ishl
    //   1211: ior
    //   1212: i2c
    //   1213: dup
    //   1214: dup2_x2
    //   1215: pop2
    //   1216: dup2_x2
    //   1217: dup2_x1
    //   1218: pop2
    //   1219: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1224: pop
    //   1225: ldc_w 1804115254
    //   1228: ldc_w 832685178
    //   1231: ishr
    //   1232: iconst_1
    //   1233: ior
    //   1234: ldc_w -1951040027
    //   1237: iand
    //   1238: iadd
    //   1239: swap
    //   1240: goto -> 2718
    //   1243: ldc_w -1405829702
    //   1246: dup
    //   1247: ishl
    //   1248: ldc_w 756601440
    //   1251: ixor
    //   1252: istore #4
    //   1254: goto -> 89
    //   1257: ldc_w -1744400383
    //   1260: dup
    //   1261: ishl
    //   1262: ldc_w -1929205132
    //   1265: ior
    //   1266: ldc_w -1612465545
    //   1269: iand
    //   1270: istore #4
    //   1272: goto -> 89
    //   1275: ldc_w 1195012476
    //   1278: dup
    //   1279: ior
    //   1280: ldc_w -1630238546
    //   1283: ior
    //   1284: ldc_w -539578706
    //   1287: iand
    //   1288: istore #4
    //   1290: goto -> 89
    //   1293: ldc_w -1899725303
    //   1296: ldc_w -657441320
    //   1299: iushr
    //   1300: ldc_w -826844028
    //   1303: ixor
    //   1304: istore #4
    //   1306: goto -> 89
    //   1309: ldc_w -150875246
    //   1312: istore #4
    //   1314: goto -> 1353
    //   1317: ldc_w -1234631956
    //   1320: dup
    //   1321: iushr
    //   1322: ldc_w 1111296962
    //   1325: ior
    //   1326: ldc_w 1207929826
    //   1329: iand
    //   1330: istore #4
    //   1332: goto -> 1562
    //   1335: sipush #156
    //   1338: bipush #91
    //   1340: iconst_0
    //   1341: iload_1
    //   1342: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1347: checkcast pw
    //   1350: goto -> 1507
    //   1353: aload_0
    //   1354: astore_2
    //   1355: iconst_m1
    //   1356: istore_3
    //   1357: aload_2
    //   1358: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1363: ldc_w 1121447700
    //   1366: isub
    //   1367: ldc_w 925214489
    //   1370: ixor
    //   1371: ldc_w 1854192014
    //   1374: ixor
    //   1375: ldc_w 555943145
    //   1378: ixor
    //   1379: ldc_w 657821470
    //   1382: isub
    //   1383: ldc_w 1043807489
    //   1386: iadd
    //   1387: lookupswitch default -> 2122, -1903011700 -> 73, -1079121838 -> 1831, -523794023 -> 742, -370212544 -> 1706, 129294479 -> 2263, 388629377 -> 1275, 778025572 -> 586, 978914554 -> 2243, 1160809708 -> 924
    //   1468: sipush #134
    //   1471: iconst_0
    //   1472: sipush #158
    //   1475: iload_1
    //   1476: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1481: checkcast pw
    //   1484: goto -> 1507
    //   1487: ldc_w -1588527784
    //   1490: ldc_w 501971103
    //   1493: imul
    //   1494: ldc_w -848273773
    //   1497: ior
    //   1498: ldc_w -571154761
    //   1501: iand
    //   1502: istore #4
    //   1504: goto -> 365
    //   1507: areturn
    //   1508: ldc_w 146863819
    //   1511: ldc_w -449373029
    //   1514: ior
    //   1515: ldc_w 255455504
    //   1518: ixor
    //   1519: istore #4
    //   1521: goto -> 89
    //   1524: ldc_w -2001119964
    //   1527: dup
    //   1528: ldc_w -470220985
    //   1531: ior
    //   1532: iadd
    //   1533: ldc_w 16812300
    //   1536: ior
    //   1537: ldc_w -1960517746
    //   1540: iand
    //   1541: istore #4
    //   1543: goto -> 1562
    //   1546: ldc_w 1893959864
    //   1549: ldc_w -641745485
    //   1552: ixor
    //   1553: ldc_w 59979154
    //   1556: ixor
    //   1557: istore #4
    //   1559: goto -> 89
    //   1562: iload #4
    //   1564: ldc_w 1470293010
    //   1567: iadd
    //   1568: ldc_w 2026803009
    //   1571: isub
    //   1572: ldc_w 1560344551
    //   1575: iadd
    //   1576: ldc_w 1032866433
    //   1579: iadd
    //   1580: ldc_w 543278922
    //   1583: iadd
    //   1584: ldc_w 233830661
    //   1587: isub
    //   1588: lookupswitch default -> 704, -1929886964 -> 19, -1142423981 -> 54, -837390016 -> 723, -531333333 -> 1904, -250050778 -> 704, 640012720 -> 2102, 708786464 -> 1811, 743882136 -> 1971, 1526896159 -> 1792
    //   1672: sipush #200
    //   1675: bipush #91
    //   1677: iconst_0
    //   1678: iload_1
    //   1679: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1684: checkcast pw
    //   1687: goto -> 1507
    //   1690: ldc_w 1063132466
    //   1693: ldc_w 1310294978
    //   1696: ior
    //   1697: ldc_w 1196520491
    //   1700: ixor
    //   1701: istore #4
    //   1703: goto -> 365
    //   1706: ldc_w 1570948282
    //   1709: dup
    //   1710: ldc_w -1077588328
    //   1713: iadd
    //   1714: ishl
    //   1715: ldc_w 1932346851
    //   1718: ior
    //   1719: ldc_w 2066597867
    //   1722: iand
    //   1723: istore #4
    //   1725: goto -> 89
    //   1728: aload_2
    //   1729: ldc_w -1436166171
    //   1732: ldc_w -1139556543
    //   1735: iand
    //   1736: iconst_0
    //   1737: ior
    //   1738: ldc_w 44042248
    //   1741: iand
    //   1742: ldc_w 'ﾯﾫﾰﾧﾥﾴﾣﾨﾶｼﾶﾴﾣﾲﾲﾧﾦﾡﾥﾪﾧﾵﾶ'
    //   1745: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1750: checkcast java/lang/StringBuilder
    //   1753: goto -> 1888
    //   1756: bipush #35
    //   1758: sipush #226
    //   1761: iconst_0
    //   1762: iload_1
    //   1763: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1768: checkcast pw
    //   1771: goto -> 1507
    //   1774: bipush #117
    //   1776: iconst_0
    //   1777: sipush #255
    //   1780: iload_1
    //   1781: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1786: checkcast pw
    //   1789: goto -> 1507
    //   1792: pop2
    //   1793: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1798: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1803: ifeq -> 2122
    //   1806: iconst_2
    //   1807: istore_3
    //   1808: goto -> 2122
    //   1811: pop2
    //   1812: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1817: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1822: ifeq -> 2122
    //   1825: bipush #7
    //   1827: istore_3
    //   1828: goto -> 2122
    //   1831: ldc_w -1341613279
    //   1834: dup
    //   1835: dup2
    //   1836: ior
    //   1837: ior
    //   1838: imul
    //   1839: ldc_w 1698926008
    //   1842: ior
    //   1843: ldc_w 1875374011
    //   1846: iand
    //   1847: istore #4
    //   1849: goto -> 89
    //   1852: sipush #138
    //   1855: bipush #126
    //   1857: sipush #166
    //   1860: iload_1
    //   1861: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1866: checkcast pw
    //   1869: goto -> 1507
    //   1872: ldc_w -243958949
    //   1875: ldc_w 1331039568
    //   1878: isub
    //   1879: ldc_w 1171373285
    //   1882: ixor
    //   1883: istore #4
    //   1885: goto -> 89
    //   1888: ldc_w 1372285731
    //   1891: ldc_w -2085345243
    //   1894: ior
    //   1895: ldc_w -2107895017
    //   1898: ixor
    //   1899: istore #4
    //   1901: goto -> 365
    //   1904: pop2
    //   1905: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1910: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1915: ifeq -> 2122
    //   1918: bipush #6
    //   1920: istore_3
    //   1921: goto -> 2122
    //   1924: aload_2
    //   1925: ldc_w -1422035430
    //   1928: ldc_w 1550463946
    //   1931: imul
    //   1932: iconst_0
    //   1933: ior
    //   1934: ldc_w 1614086456
    //   1937: iand
    //   1938: ldc_w '⸀⨀㄀㘀㐀─㈀㤀✀崀㔀㈀──㘀⼀'
    //   1941: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1946: checkcast java/lang/StringBuilder
    //   1949: goto -> 1952
    //   1952: ldc_w 1015713365
    //   1955: ldc_w -1715898925
    //   1958: dup2
    //   1959: iand
    //   1960: ishl
    //   1961: imul
    //   1962: ldc_w -604604713
    //   1965: ixor
    //   1966: istore #4
    //   1968: goto -> 365
    //   1971: pop2
    //   1972: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1977: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1982: ifeq -> 2122
    //   1985: iconst_0
    //   1986: istore_3
    //   1987: goto -> 2122
    //   1990: sipush #255
    //   1993: sipush #255
    //   1996: sipush #255
    //   1999: iload_1
    //   2000: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2005: checkcast pw
    //   2008: goto -> 1507
    //   2011: aload_2
    //   2012: ldc_w -967888521
    //   2015: ldc_w -253595864
    //   2018: ishr
    //   2019: iconst_0
    //   2020: ior
    //   2021: ldc_w 3252428
    //   2024: iand
    //   2025: ldc_w 'ࢰࣰी࠰ࠐऀࡰࣀठ඀ऐ࣠रࢠ࢐࠰ऀࡐࠀॐৠ'
    //   2028: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2033: checkcast java/lang/StringBuilder
    //   2036: goto -> 38
    //   2039: ldc_w -1487771113
    //   2042: ldc_w -921797706
    //   2045: imul
    //   2046: ldc_w -1930522562
    //   2049: ixor
    //   2050: istore #4
    //   2052: goto -> 365
    //   2055: aload_2
    //   2056: ldc_w -862896859
    //   2059: ldc_w -921766498
    //   2062: dup2
    //   2063: ishl
    //   2064: iushr
    //   2065: iushr
    //   2066: iconst_0
    //   2067: ior
    //   2068: ldc_w 466288528
    //   2071: iand
    //   2072: ldc_w '韨矨꿨埨䟨쿨㟨濨?࿧韨꟨俨⟨쟨뿨㟨꿨埨쿨'
    //   2075: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2080: checkcast java/lang/StringBuilder
    //   2083: goto -> 3
    //   2086: ldc_w -264543197
    //   2089: ldc_w 335563015
    //   2092: iand
    //   2093: ldc_w -22667584
    //   2096: ixor
    //   2097: istore #4
    //   2099: goto -> 89
    //   2102: pop2
    //   2103: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2108: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   2113: ifeq -> 2122
    //   2116: bipush #8
    //   2118: istore_3
    //   2119: goto -> 2122
    //   2122: ldc_w -605012721
    //   2125: ldc_w 2101602708
    //   2128: imul
    //   2129: ldc_w -422501296
    //   2132: ior
    //   2133: ldc_w -19841328
    //   2136: iand
    //   2137: istore #4
    //   2139: goto -> 89
    //   2142: swap
    //   2143: ldc_w -1539759416
    //   2146: ldc_w -1871120291
    //   2149: ishr
    //   2150: bipush #-22
    //   2152: ixor
    //   2153: dup2
    //   2154: if_icmpge -> 778
    //   2157: pop
    //   2158: dup2
    //   2159: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2164: dup
    //   2165: ldc_w 57344
    //   2168: iand
    //   2169: bipush #13
    //   2171: ishr
    //   2172: swap
    //   2173: iconst_3
    //   2174: ishl
    //   2175: ior
    //   2176: dup
    //   2177: ldc_w 65535
    //   2180: iand
    //   2181: iconst_0
    //   2182: ishr
    //   2183: swap
    //   2184: bipush #16
    //   2186: ishl
    //   2187: ior
    //   2188: dup
    //   2189: ldc 65532
    //   2191: iand
    //   2192: iconst_2
    //   2193: ishr
    //   2194: swap
    //   2195: bipush #14
    //   2197: ishl
    //   2198: ior
    //   2199: dup
    //   2200: ldc 65534
    //   2202: iand
    //   2203: iconst_1
    //   2204: ishr
    //   2205: swap
    //   2206: bipush #15
    //   2208: ishl
    //   2209: ior
    //   2210: sipush #190
    //   2213: iadd
    //   2214: i2c
    //   2215: dup
    //   2216: dup2_x2
    //   2217: pop2
    //   2218: dup2_x2
    //   2219: dup2_x1
    //   2220: pop2
    //   2221: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2226: pop
    //   2227: ldc_w 1954874309
    //   2230: ldc_w 641300664
    //   2233: isub
    //   2234: ldc_w 1313573644
    //   2237: ixor
    //   2238: iadd
    //   2239: swap
    //   2240: goto -> 1888
    //   2243: ldc_w -1163510759
    //   2246: ldc_w 478866931
    //   2249: isub
    //   2250: ldc_w 585429980
    //   2253: ior
    //   2254: ldc_w 1877276638
    //   2257: iand
    //   2258: istore #4
    //   2260: goto -> 89
    //   2263: ldc_w -310373769
    //   2266: ldc_w -754983279
    //   2269: iand
    //   2270: ldc_w -1596691119
    //   2273: ixor
    //   2274: istore #4
    //   2276: goto -> 89
    //   2279: bipush #80
    //   2281: bipush #80
    //   2283: sipush #255
    //   2286: iload_1
    //   2287: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2292: checkcast pw
    //   2295: goto -> 1507
    //   2298: ldc_w 306164963
    //   2301: ldc_w 2023426882
    //   2304: imul
    //   2305: ldc_w -733096184
    //   2308: ixor
    //   2309: istore #4
    //   2311: goto -> 89
    //   2314: ldc_w 446265313
    //   2317: ldc_w -615113824
    //   2320: ishr
    //   2321: ldc_w -167475434
    //   2324: ior
    //   2325: ldc_w -157317282
    //   2328: iand
    //   2329: istore #4
    //   2331: goto -> 89
    //   2334: aload_2
    //   2335: ldc_w -2146999921
    //   2338: ldc_w 1034824940
    //   2341: isub
    //   2342: iconst_0
    //   2343: ior
    //   2344: ldc_w 285376832
    //   2347: iand
    //   2348: ldc_w '塣㡣恣ᡣࡣ聣⁣遣쁡ࡣっᡣ衣遣'
    //   2351: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2356: checkcast java/lang/StringBuilder
    //   2359: goto -> 940
    //   2362: aload_2
    //   2363: ldc_w 914628402
    //   2366: ldc_w -50804857
    //   2369: ldc_w 1151018882
    //   2372: ishr
    //   2373: isub
    //   2374: iconst_0
    //   2375: ior
    //   2376: ldc_w 1076891820
    //   2379: iand
    //   2380: ldc_w '胳胯胴胫胩胸胧胬胺胀胫胴胪胫胸胥胩胮胫胹胺'
    //   2383: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2388: checkcast java/lang/StringBuilder
    //   2391: goto -> 2718
    //   2394: aload_2
    //   2395: ldc_w -1831902075
    //   2398: dup
    //   2399: dup2
    //   2400: iadd
    //   2401: isub
    //   2402: isub
    //   2403: ldc_w 631163146
    //   2406: ixor
    //   2407: ldc_w 'ўѮњоцҊюк҂ʪоњцѲюњ҂ѮњжЖ҂юъѢо'
    //   2410: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2415: checkcast java/lang/StringBuilder
    //   2418: goto -> 1690
    //   2421: sipush #255
    //   2424: sipush #140
    //   2427: sipush #140
    //   2430: iload_1
    //   2431: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2436: checkcast pw
    //   2439: goto -> 1507
    //   2442: swap
    //   2443: ldc_w -1546117984
    //   2446: dup
    //   2447: ishr
    //   2448: bipush #21
    //   2450: ior
    //   2451: ldc_w 1409360471
    //   2454: iand
    //   2455: dup2
    //   2456: if_icmpge -> 600
    //   2459: pop
    //   2460: dup2
    //   2461: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2466: dup
    //   2467: ldc_w 65472
    //   2470: iand
    //   2471: bipush #6
    //   2473: ishr
    //   2474: swap
    //   2475: bipush #10
    //   2477: ishl
    //   2478: ior
    //   2479: dup
    //   2480: ldc_w 65472
    //   2483: iand
    //   2484: bipush #6
    //   2486: ishr
    //   2487: swap
    //   2488: bipush #10
    //   2490: ishl
    //   2491: ior
    //   2492: sipush #184
    //   2495: iadd
    //   2496: sipush #245
    //   2499: iadd
    //   2500: dup
    //   2501: ldc 32768
    //   2503: iand
    //   2504: bipush #15
    //   2506: ishr
    //   2507: swap
    //   2508: iconst_1
    //   2509: ishl
    //   2510: ior
    //   2511: i2c
    //   2512: dup
    //   2513: dup2_x2
    //   2514: pop2
    //   2515: dup2_x2
    //   2516: dup2_x1
    //   2517: pop2
    //   2518: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2523: pop
    //   2524: ldc_w -211885393
    //   2527: ldc_w 1375576363
    //   2530: imul
    //   2531: iconst_1
    //   2532: ior
    //   2533: ldc_w 202131739
    //   2536: iand
    //   2537: iadd
    //   2538: swap
    //   2539: goto -> 3
    //   2542: ldc_w 866407806
    //   2545: ldc_w -687949156
    //   2548: iadd
    //   2549: ldc_w -1673149534
    //   2552: ior
    //   2553: ldc_w -26216477
    //   2556: iand
    //   2557: istore #4
    //   2559: goto -> 1562
    //   2562: ldc_w 334607483
    //   2565: ldc_w 936214882
    //   2568: iushr
    //   2569: ldc_w 1350661299
    //   2572: ixor
    //   2573: istore #4
    //   2575: goto -> 1562
    //   2578: aload_2
    //   2579: ldc_w -38225350
    //   2582: ldc_w 749345340
    //   2585: ishr
    //   2586: iconst_m1
    //   2587: ixor
    //   2588: ldc_w '｛ｋ｟［ＳｯＫ＿ｷﺏｧｋｳｷ｣｟'
    //   2591: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2596: checkcast java/lang/StringBuilder
    //   2599: goto -> 2039
    //   2602: swap
    //   2603: ldc_w -1898373688
    //   2606: dup
    //   2607: iand
    //   2608: bipush #17
    //   2610: ior
    //   2611: ldc_w 1898365463
    //   2614: iand
    //   2615: dup2
    //   2616: if_icmpge -> 1317
    //   2619: pop
    //   2620: dup2
    //   2621: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2626: sipush #188
    //   2629: ixor
    //   2630: bipush #90
    //   2632: isub
    //   2633: dup
    //   2634: ldc_w 49152
    //   2637: iand
    //   2638: bipush #14
    //   2640: ishr
    //   2641: swap
    //   2642: iconst_2
    //   2643: ishl
    //   2644: ior
    //   2645: dup
    //   2646: ldc_w 65504
    //   2649: iand
    //   2650: iconst_5
    //   2651: ishr
    //   2652: swap
    //   2653: bipush #11
    //   2655: ishl
    //   2656: ior
    //   2657: dup
    //   2658: ldc_w 65528
    //   2661: iand
    //   2662: iconst_3
    //   2663: ishr
    //   2664: swap
    //   2665: bipush #13
    //   2667: ishl
    //   2668: ior
    //   2669: i2c
    //   2670: dup
    //   2671: dup2_x2
    //   2672: pop2
    //   2673: dup2_x2
    //   2674: dup2_x1
    //   2675: pop2
    //   2676: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2681: pop
    //   2682: ldc_w 925750853
    //   2685: ldc_w -987527919
    //   2688: imul
    //   2689: iconst_0
    //   2690: ior
    //   2691: ldc_w 2319369
    //   2694: iand
    //   2695: iadd
    //   2696: swap
    //   2697: goto -> 1487
    //   2700: bipush #125
    //   2702: bipush #125
    //   2704: bipush #125
    //   2706: iload_1
    //   2707: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2712: checkcast pw
    //   2715: goto -> 1507
    //   2718: ldc_w -1886337365
    //   2721: ldc_w -1254058363
    //   2724: ixor
    //   2725: ldc_w -2072625591
    //   2728: ixor
    //   2729: istore #4
    //   2731: goto -> 365
    //   2734: aload_2
    //   2735: ldc_w 2028536521
    //   2738: ldc_w 569161118
    //   2741: ior
    //   2742: iconst_0
    //   2743: ior
    //   2744: ldc_w -2113929184
    //   2747: iand
    //   2748: ldc_w 'ᬦᨦ᭦ᤦᦦᱦᠦᥦᷦ๦ᥦᴦᱦ᭦ᠦᦦᤦ'
    //   2751: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2756: checkcast java/lang/StringBuilder
    //   2759: goto -> 1487
  }
  
  public static List hxr(Class paramClass) {
    // Byte code:
    //   0: goto -> 238
    //   3: iload #7
    //   5: ldc_w 600030139
    //   8: ixor
    //   9: ldc_w 1190735795
    //   12: iadd
    //   13: ldc_w 1719253400
    //   16: ixor
    //   17: ldc_w 686974395
    //   20: ixor
    //   21: ldc_w 851855580
    //   24: isub
    //   25: ldc_w 1409758051
    //   28: isub
    //   29: lookupswitch default -> 228, 898970476 -> 228, 1022381714 -> 56
    //   56: iload #5
    //   58: iload #4
    //   60: if_icmpge -> 204
    //   63: aload_3
    //   64: iload #5
    //   66: aaload
    //   67: astore #6
    //   69: aload #6
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   76: <illegal opcode> JNT : (I)Z
    //   81: ifne -> 222
    //   84: aload #6
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   91: ifne -> 222
    //   94: aload_1
    //   95: aload #6
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   102: pop
    //   103: goto -> 222
    //   106: ldc_w 520232100
    //   109: ldc_w -226880441
    //   112: swap
    //   113: iand
    //   114: ldc_w -1630511862
    //   117: ixor
    //   118: istore #7
    //   120: goto -> 137
    //   123: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   128: checkcast java/util/ArrayList
    //   131: astore_1
    //   132: aload_0
    //   133: astore_2
    //   134: goto -> 106
    //   137: iload #7
    //   139: ldc_w 53052960
    //   142: iadd
    //   143: ldc_w 172556833
    //   146: ixor
    //   147: ldc_w 87158747
    //   150: isub
    //   151: ldc_w 832584377
    //   154: iadd
    //   155: ldc_w 1810253349
    //   158: iadd
    //   159: ldc_w 1233365189
    //   162: ixor
    //   163: lookupswitch default -> 268, 1285115119 -> 246, 1468331735 -> 268
    //   188: ldc_w 832993367
    //   191: ldc_w 34931798
    //   194: iushr
    //   195: ldc_w 1711234114
    //   198: ixor
    //   199: istore #7
    //   201: goto -> 3
    //   204: ldc_w -396034727
    //   207: ldc_w -1871347427
    //   210: dup
    //   211: ixor
    //   212: iushr
    //   213: ldc_w 1616315703
    //   216: ixor
    //   217: istore #7
    //   219: goto -> 3
    //   222: iinc #5, 1
    //   225: goto -> 188
    //   228: aload_2
    //   229: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   234: astore_2
    //   235: goto -> 106
    //   238: ldc_w -1656287711
    //   241: istore #7
    //   243: goto -> 123
    //   246: aload_1
    //   247: areturn
    //   248: ldc_w 501116714
    //   251: ldc_w -905747730
    //   254: iadd
    //   255: ldc_w 1613089510
    //   258: ior
    //   259: ldc_w 1937623783
    //   262: iand
    //   263: istore #7
    //   265: goto -> 137
    //   268: aload_2
    //   269: ifnull -> 248
    //   272: aload_2
    //   273: ldc_w java/lang/Object
    //   276: if_acmpeq -> 248
    //   279: aload_2
    //   280: <illegal opcode> JNT : (Ljava/lang/Object;)[Ljava/lang/reflect/Field;
    //   285: checkcast [Ljava/lang/reflect/Field;
    //   288: astore_3
    //   289: aload_3
    //   290: arraylength
    //   291: istore #4
    //   293: iconst_0
    //   294: istore #5
    //   296: goto -> 188
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 762
    //   3: ixor
    //   4: goto -> 216
    //   7: ishr
    //   8: swap
    //   9: bipush #7
    //   11: goto -> 660
    //   14: ldc_w 1215602072
    //   17: goto -> 713
    //   20: iadd
    //   21: goto -> 765
    //   24: ior
    //   25: goto -> 1220
    //   28: iand
    //   29: bipush #14
    //   31: goto -> 802
    //   34: ishl
    //   35: goto -> 999
    //   38: pop2
    //   39: invokevirtual toString : ()Ljava/lang/String;
    //   42: astore #5
    //   44: aload_3
    //   45: iconst_2
    //   46: aaload
    //   47: checkcast java/lang/String
    //   50: new java/lang/StringBuilder
    //   53: dup
    //   54: dup2_x1
    //   55: pop2
    //   56: invokespecial <init> : (Ljava/lang/String;)V
    //   59: ldc_w -1201392922
    //   62: goto -> 226
    //   65: ior
    //   66: isub
    //   67: goto -> 332
    //   70: bipush #47
    //   72: iadd
    //   73: goto -> 289
    //   76: sipush #222
    //   79: goto -> 212
    //   82: ldc_w 2131137583
    //   85: goto -> 976
    //   88: ldc 65532
    //   90: goto -> 367
    //   93: bipush #13
    //   95: goto -> 604
    //   98: ldc_w 1132756031
    //   101: goto -> 317
    //   104: iadd
    //   105: goto -> 440
    //   108: dup
    //   109: getstatic qw.pxf : [Ljava/lang/invoke/MethodHandle;
    //   112: swap
    //   113: iload #10
    //   115: goto -> 14
    //   118: iadd
    //   119: goto -> 1017
    //   122: ldc_w 1215602072
    //   125: goto -> 1024
    //   128: bipush #69
    //   130: isub
    //   131: goto -> 1294
    //   134: ldc_w 1873047853
    //   137: goto -> 166
    //   140: iconst_2
    //   141: goto -> 728
    //   144: i2c
    //   145: goto -> 1138
    //   148: dup
    //   149: goto -> 88
    //   152: isub
    //   153: goto -> 538
    //   156: iand
    //   157: goto -> 905
    //   160: ishr
    //   161: swap
    //   162: iconst_4
    //   163: goto -> 358
    //   166: iadd
    //   167: goto -> 1288
    //   170: iconst_0
    //   171: ior
    //   172: goto -> 371
    //   175: dup
    //   176: ldc_w 65024
    //   179: goto -> 768
    //   182: pop2
    //   183: invokevirtual toString : ()Ljava/lang/String;
    //   186: iconst_0
    //   187: ldc qw
    //   189: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   192: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   195: astore #7
    //   197: iload #4
    //   199: goto -> 922
    //   202: iand
    //   203: goto -> 232
    //   206: iand
    //   207: bipush #12
    //   209: goto -> 160
    //   212: iadd
    //   213: goto -> 938
    //   216: ldc_w 62055433
    //   219: goto -> 901
    //   222: isub
    //   223: goto -> 302
    //   226: ldc_w -48734116
    //   229: goto -> 1259
    //   232: swap
    //   233: dup
    //   234: invokevirtual length : ()I
    //   237: swap
    //   238: dup_x2
    //   239: pop
    //   240: goto -> 1003
    //   243: iconst_2
    //   244: goto -> 619
    //   247: isub
    //   248: goto -> 418
    //   251: iconst_0
    //   252: goto -> 354
    //   255: ldc_w 2038772351
    //   258: goto -> 881
    //   261: ldc_w -1202084411
    //   264: ior
    //   265: goto -> 170
    //   268: ldc_w 1056862456
    //   271: goto -> 1193
    //   274: isub
    //   275: goto -> 452
    //   278: dup
    //   279: goto -> 1007
    //   282: sipush #201
    //   285: ixor
    //   286: goto -> 885
    //   289: bipush #26
    //   291: ixor
    //   292: goto -> 980
    //   295: dup
    //   296: ldc_w 49152
    //   299: goto -> 28
    //   302: ldc_w 1806013234
    //   305: goto -> 544
    //   308: iand
    //   309: goto -> 93
    //   312: swap
    //   313: aastore
    //   314: goto -> 1313
    //   317: iadd
    //   318: goto -> 1088
    //   321: aload_0
    //   322: aload #7
    //   324: aload #6
    //   326: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   329: goto -> 108
    //   332: ldc_w -10650895
    //   335: ixor
    //   336: goto -> 20
    //   339: dup2
    //   340: invokevirtual charAt : (I)C
    //   343: goto -> 707
    //   346: iadd
    //   347: goto -> 1094
    //   350: isub
    //   351: goto -> 98
    //   354: ior
    //   355: goto -> 1187
    //   358: ishl
    //   359: ior
    //   360: goto -> 1134
    //   363: iconst_0
    //   364: goto -> 1020
    //   367: iand
    //   368: goto -> 140
    //   371: ldc_w 19143203
    //   374: iand
    //   375: goto -> 1068
    //   378: ior
    //   379: goto -> 812
    //   382: ixor
    //   383: goto -> 1344
    //   386: aload_3
    //   387: iconst_0
    //   388: aaload
    //   389: checkcast java/lang/Integer
    //   392: invokevirtual intValue : ()I
    //   395: istore #4
    //   397: aload_3
    //   398: iconst_1
    //   399: aaload
    //   400: checkcast java/lang/String
    //   403: new java/lang/StringBuilder
    //   406: dup
    //   407: dup2_x1
    //   408: pop2
    //   409: invokespecial <init> : (Ljava/lang/String;)V
    //   412: ldc_w -801645429
    //   415: goto -> 1366
    //   418: ldc_w 2101326404
    //   421: goto -> 1320
    //   424: ishl
    //   425: ior
    //   426: goto -> 1300
    //   429: bipush #44
    //   431: goto -> 703
    //   434: ishr
    //   435: swap
    //   436: iconst_1
    //   437: goto -> 614
    //   440: ldc_w 1444007093
    //   443: goto -> 691
    //   446: ldc_w 283046389
    //   449: goto -> 346
    //   452: ldc_w 1806013234
    //   455: goto -> 1389
    //   458: pop2
    //   459: invokevirtual toString : ()Ljava/lang/String;
    //   462: ldc qw
    //   464: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   467: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   470: astore #6
    //   472: aload_3
    //   473: iconst_3
    //   474: aaload
    //   475: checkcast java/lang/String
    //   478: new java/lang/StringBuilder
    //   481: dup
    //   482: dup2_x1
    //   483: pop2
    //   484: invokespecial <init> : (Ljava/lang/String;)V
    //   487: ldc_w 1877670119
    //   490: goto -> 82
    //   493: bipush #122
    //   495: ixor
    //   496: goto -> 1056
    //   499: pop
    //   500: goto -> 386
    //   503: iand
    //   504: iconst_1
    //   505: goto -> 785
    //   508: ldc_w 968174449
    //   511: goto -> 247
    //   514: ldc_w 1361553823
    //   517: goto -> 950
    //   520: dup
    //   521: ifnonnull -> 108
    //   524: goto -> 499
    //   527: dup
    //   528: ldc_w 61440
    //   531: goto -> 206
    //   534: ishr
    //   535: goto -> 695
    //   538: ldc_w 1017988884
    //   541: goto -> 864
    //   544: iadd
    //   545: goto -> 312
    //   548: ishr
    //   549: swap
    //   550: bipush #15
    //   552: goto -> 896
    //   555: lookupswitch default -> 1244, 186700095 -> 1376, 285090735 -> 1267, 594094746 -> 321, 807873829 -> 868, 1614297954 -> 1376
    //   604: ishr
    //   605: swap
    //   606: iconst_3
    //   607: goto -> 1230
    //   610: dup2
    //   611: goto -> 1282
    //   614: ishl
    //   615: ior
    //   616: goto -> 1306
    //   619: ixor
    //   620: goto -> 118
    //   623: isub
    //   624: goto -> 1203
    //   627: iadd
    //   628: goto -> 798
    //   631: dup
    //   632: ldc_w 65528
    //   635: goto -> 1215
    //   638: ldc_w 57344
    //   641: goto -> 308
    //   644: ixor
    //   645: goto -> 76
    //   648: dup
    //   649: ldc 65534
    //   651: goto -> 1167
    //   654: dup
    //   655: ldc 65534
    //   657: goto -> 503
    //   660: ishl
    //   661: ior
    //   662: goto -> 282
    //   665: ishr
    //   666: swap
    //   667: iconst_0
    //   668: goto -> 1324
    //   671: ishl
    //   672: goto -> 24
    //   675: if_icmpge -> 182
    //   678: goto -> 1100
    //   681: iand
    //   682: goto -> 780
    //   685: ldc_w 2146347669
    //   688: goto -> 1234
    //   691: isub
    //   692: goto -> 555
    //   695: iconst_0
    //   696: goto -> 928
    //   699: ior
    //   700: goto -> 1224
    //   703: ixor
    //   704: goto -> 1263
    //   707: bipush #74
    //   709: isub
    //   710: goto -> 175
    //   713: isub
    //   714: goto -> 685
    //   717: ishr
    //   718: swap
    //   719: bipush #13
    //   721: goto -> 424
    //   724: iadd
    //   725: goto -> 268
    //   728: ishr
    //   729: swap
    //   730: bipush #14
    //   732: goto -> 671
    //   735: astore_0
    //   736: new java/lang/invoke/MutableCallSite
    //   739: dup
    //   740: aload_0
    //   741: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   744: areturn
    //   745: swap
    //   746: dup
    //   747: invokevirtual length : ()I
    //   750: swap
    //   751: dup_x2
    //   752: pop
    //   753: goto -> 610
    //   756: ldc_w 2101326404
    //   759: goto -> 350
    //   762: goto -> 817
    //   765: goto -> 905
    //   768: iand
    //   769: bipush #9
    //   771: goto -> 7
    //   774: if_icmpge -> 38
    //   777: goto -> 808
    //   780: bipush #6
    //   782: goto -> 1331
    //   785: ishr
    //   786: swap
    //   787: bipush #15
    //   789: goto -> 1083
    //   792: ldc_w 2127571511
    //   795: goto -> 1013
    //   798: i2c
    //   799: goto -> 835
    //   802: ishr
    //   803: swap
    //   804: iconst_2
    //   805: goto -> 891
    //   808: pop
    //   809: goto -> 1172
    //   812: bipush #22
    //   814: goto -> 644
    //   817: aload_3
    //   818: iconst_4
    //   819: aaload
    //   820: checkcast java/lang/Integer
    //   823: invokevirtual intValue : ()I
    //   826: istore #10
    //   828: goto -> 1028
    //   831: isub
    //   832: goto -> 756
    //   835: dup
    //   836: dup2_x2
    //   837: pop2
    //   838: dup2_x2
    //   839: dup2_x1
    //   840: pop2
    //   841: invokevirtual setCharAt : (IC)V
    //   844: goto -> 1183
    //   847: sipush #225
    //   850: isub
    //   851: goto -> 148
    //   854: isub
    //   855: goto -> 514
    //   858: iand
    //   859: bipush #15
    //   861: goto -> 434
    //   864: isub
    //   865: goto -> 134
    //   868: aload_0
    //   869: aload #7
    //   871: aload #5
    //   873: aload #6
    //   875: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   878: goto -> 108
    //   881: isub
    //   882: goto -> 1197
    //   885: dup
    //   886: ldc 32768
    //   888: goto -> 858
    //   891: ishl
    //   892: ior
    //   893: goto -> 527
    //   896: ishl
    //   897: ior
    //   898: goto -> 987
    //   901: isub
    //   902: goto -> 446
    //   905: swap
    //   906: dup
    //   907: invokevirtual length : ()I
    //   910: swap
    //   911: dup_x2
    //   912: pop
    //   913: goto -> 1157
    //   916: ldc_w 415309956
    //   919: goto -> 261
    //   922: ldc_w 1664589619
    //   925: goto -> 3
    //   928: ior
    //   929: goto -> 1209
    //   932: iand
    //   933: bipush #9
    //   935: goto -> 1076
    //   938: sipush #181
    //   941: goto -> 382
    //   944: ldc_w 2146347669
    //   947: goto -> 152
    //   950: iadd
    //   951: goto -> 255
    //   954: ishl
    //   955: ior
    //   956: goto -> 144
    //   959: ldc_w 1981573327
    //   962: dup_x1
    //   963: goto -> 65
    //   966: pop
    //   967: goto -> 1349
    //   970: ldc_w 1702001968
    //   973: goto -> 1372
    //   976: ishr
    //   977: goto -> 1362
    //   980: sipush #128
    //   983: isub
    //   984: goto -> 295
    //   987: dup
    //   988: ldc_w 65024
    //   991: goto -> 932
    //   994: dup_x1
    //   995: iushr
    //   996: goto -> 534
    //   999: ior
    //   1000: goto -> 429
    //   1003: dup2
    //   1004: goto -> 774
    //   1007: ldc_w 65472
    //   1010: goto -> 681
    //   1013: iushr
    //   1014: goto -> 243
    //   1017: goto -> 745
    //   1020: iand
    //   1021: goto -> 1063
    //   1024: isub
    //   1025: goto -> 944
    //   1028: getstatic qw.pxf : [Ljava/lang/invoke/MethodHandle;
    //   1031: iload #10
    //   1033: goto -> 122
    //   1036: pop
    //   1037: goto -> 916
    //   1040: ldc_w 968174449
    //   1043: goto -> 831
    //   1046: ldc_w 1132756031
    //   1049: goto -> 1179
    //   1052: iadd
    //   1053: goto -> 970
    //   1056: sipush #164
    //   1059: isub
    //   1060: goto -> 654
    //   1063: bipush #16
    //   1065: goto -> 665
    //   1068: iadd
    //   1069: goto -> 1328
    //   1072: iand
    //   1073: goto -> 745
    //   1076: ishr
    //   1077: swap
    //   1078: bipush #7
    //   1080: goto -> 954
    //   1083: ishl
    //   1084: ior
    //   1085: goto -> 128
    //   1088: ldc_w 1380402753
    //   1091: goto -> 274
    //   1094: ldc_w 1614474311
    //   1097: goto -> 854
    //   1100: pop
    //   1101: goto -> 339
    //   1104: aaload
    //   1105: goto -> 520
    //   1108: ior
    //   1109: goto -> 278
    //   1112: pop
    //   1113: goto -> 1356
    //   1116: ldc_w 1613603222
    //   1119: goto -> 104
    //   1122: dup
    //   1123: dup2_x2
    //   1124: pop2
    //   1125: dup2_x2
    //   1126: dup2_x1
    //   1127: pop2
    //   1128: invokevirtual setCharAt : (IC)V
    //   1131: goto -> 1112
    //   1134: i2c
    //   1135: goto -> 1122
    //   1138: dup
    //   1139: dup2_x2
    //   1140: pop2
    //   1141: dup2_x2
    //   1142: dup2_x1
    //   1143: pop2
    //   1144: invokevirtual setCharAt : (IC)V
    //   1147: goto -> 1036
    //   1150: sipush #190
    //   1153: ixor
    //   1154: goto -> 648
    //   1157: dup2
    //   1158: goto -> 675
    //   1161: ldc_w 1017988884
    //   1164: goto -> 623
    //   1167: iand
    //   1168: iconst_1
    //   1169: goto -> 548
    //   1172: dup2
    //   1173: invokevirtual charAt : (I)C
    //   1176: goto -> 493
    //   1179: iadd
    //   1180: goto -> 1238
    //   1183: pop
    //   1184: goto -> 1338
    //   1187: ldc_w 42108161
    //   1190: goto -> 1072
    //   1193: ixor
    //   1194: goto -> 508
    //   1197: ldc_w 610533670
    //   1200: goto -> 1052
    //   1203: ldc_w 1873047853
    //   1206: goto -> 724
    //   1209: sipush #1937
    //   1212: goto -> 202
    //   1215: iand
    //   1216: iconst_3
    //   1217: goto -> 717
    //   1220: dup
    //   1221: goto -> 638
    //   1224: ldc_w -1898971126
    //   1227: goto -> 156
    //   1230: ishl
    //   1231: goto -> 1108
    //   1234: isub
    //   1235: goto -> 1161
    //   1238: ldc_w 1380402753
    //   1241: goto -> 222
    //   1244: new java/lang/UnsupportedOperationException
    //   1247: dup
    //   1248: ldc_w 'Unsupported handle type!'
    //   1251: invokespecial <init> : (Ljava/lang/String;)V
    //   1254: athrow
    //   1255: ixor
    //   1256: goto -> 1040
    //   1259: ior
    //   1260: goto -> 251
    //   1263: dup
    //   1264: goto -> 363
    //   1267: aload_0
    //   1268: aload #7
    //   1270: aload #5
    //   1272: aload #6
    //   1274: ldc qw
    //   1276: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1279: goto -> 108
    //   1282: if_icmpge -> 458
    //   1285: goto -> 966
    //   1288: ldc_w 1056862456
    //   1291: goto -> 1255
    //   1294: bipush #16
    //   1296: ixor
    //   1297: goto -> 631
    //   1300: bipush #82
    //   1302: isub
    //   1303: goto -> 1150
    //   1306: sipush #159
    //   1309: iadd
    //   1310: goto -> 70
    //   1313: aload_2
    //   1314: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1317: goto -> 735
    //   1320: isub
    //   1321: goto -> 1046
    //   1324: ishl
    //   1325: goto -> 378
    //   1328: goto -> 232
    //   1331: ishr
    //   1332: swap
    //   1333: bipush #10
    //   1335: goto -> 34
    //   1338: ldc_w 31317472
    //   1341: goto -> 792
    //   1344: bipush #78
    //   1346: goto -> 627
    //   1349: dup2
    //   1350: invokevirtual charAt : (I)C
    //   1353: goto -> 847
    //   1356: ldc_w 112381275
    //   1359: goto -> 959
    //   1362: iconst_0
    //   1363: goto -> 699
    //   1366: ldc_w -2041684358
    //   1369: goto -> 994
    //   1372: iadd
    //   1373: goto -> 1116
    //   1376: aload_0
    //   1377: aload #7
    //   1379: aload #5
    //   1381: aload #6
    //   1383: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1386: goto -> 108
    //   1389: iadd
    //   1390: goto -> 1104
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 671
    //   3: iand
    //   4: goto -> 1352
    //   7: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   10: goto -> 1132
    //   13: ldc_w 1785342722
    //   16: goto -> 371
    //   19: iand
    //   20: goto -> 509
    //   23: ishr
    //   24: swap
    //   25: bipush #15
    //   27: goto -> 461
    //   30: ishr
    //   31: swap
    //   32: iconst_0
    //   33: goto -> 147
    //   36: ldc_w 57344
    //   39: goto -> 19
    //   42: ishr
    //   43: swap
    //   44: bipush #13
    //   46: goto -> 1062
    //   49: ldc_w 1139429156
    //   52: goto -> 980
    //   55: aload_3
    //   56: iconst_0
    //   57: aaload
    //   58: checkcast java/lang/Integer
    //   61: invokevirtual intValue : ()I
    //   64: istore #4
    //   66: aload_3
    //   67: iconst_1
    //   68: aaload
    //   69: checkcast java/lang/String
    //   72: new java/lang/StringBuilder
    //   75: dup
    //   76: dup2_x1
    //   77: pop2
    //   78: invokespecial <init> : (Ljava/lang/String;)V
    //   81: ldc_w 582040346
    //   84: goto -> 691
    //   87: ldc_w 125128952
    //   90: goto -> 285
    //   93: ishl
    //   94: ior
    //   95: goto -> 1363
    //   98: ldc_w 786674468
    //   101: goto -> 404
    //   104: dup
    //   105: goto -> 36
    //   108: ldc_w 36377521
    //   111: goto -> 1207
    //   114: iconst_1
    //   115: goto -> 588
    //   118: ishr
    //   119: swap
    //   120: iconst_2
    //   121: goto -> 93
    //   124: sipush #187
    //   127: ixor
    //   128: goto -> 835
    //   131: ldc_w 1904566158
    //   134: goto -> 1291
    //   137: iand
    //   138: bipush #16
    //   140: goto -> 30
    //   143: aaload
    //   144: goto -> 1046
    //   147: ishl
    //   148: ior
    //   149: goto -> 644
    //   152: ldc_w 745569812
    //   155: goto -> 1321
    //   158: iand
    //   159: iconst_1
    //   160: goto -> 316
    //   163: isub
    //   164: goto -> 785
    //   167: ixor
    //   168: goto -> 555
    //   171: getstatic qw.pxf : [Ljava/lang/invoke/MethodHandle;
    //   174: iload #10
    //   176: goto -> 152
    //   179: ldc_w -1192534549
    //   182: goto -> 1181
    //   185: sipush #250
    //   188: goto -> 438
    //   191: iand
    //   192: goto -> 293
    //   195: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   198: goto -> 1132
    //   201: iand
    //   202: iconst_4
    //   203: goto -> 1087
    //   206: ior
    //   207: goto -> 920
    //   210: ishr
    //   211: swap
    //   212: iconst_3
    //   213: goto -> 762
    //   216: ldc_w 41819649
    //   219: goto -> 1053
    //   222: iand
    //   223: goto -> 584
    //   226: ldc_w 1128619660
    //   229: goto -> 1387
    //   232: iand
    //   233: bipush #13
    //   235: goto -> 210
    //   238: ishr
    //   239: swap
    //   240: bipush #11
    //   242: goto -> 504
    //   245: iadd
    //   246: goto -> 917
    //   249: pop2
    //   250: invokevirtual toString : ()Ljava/lang/String;
    //   253: iconst_0
    //   254: ldc qw
    //   256: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   259: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   262: astore #6
    //   264: aload_3
    //   265: iconst_3
    //   266: aaload
    //   267: checkcast java/lang/String
    //   270: new java/lang/StringBuilder
    //   273: dup
    //   274: dup2_x1
    //   275: pop2
    //   276: invokespecial <init> : (Ljava/lang/String;)V
    //   279: ldc_w -1084470842
    //   282: goto -> 179
    //   285: iadd
    //   286: goto -> 216
    //   289: dup
    //   290: goto -> 873
    //   293: swap
    //   294: dup
    //   295: invokevirtual length : ()I
    //   298: swap
    //   299: dup_x2
    //   300: pop
    //   301: goto -> 866
    //   304: sipush #187
    //   307: goto -> 394
    //   310: ldc_w 1576655057
    //   313: goto -> 1295
    //   316: ishr
    //   317: swap
    //   318: bipush #15
    //   320: goto -> 1249
    //   323: iadd
    //   324: goto -> 98
    //   327: ixor
    //   328: goto -> 1194
    //   331: if_icmpge -> 789
    //   334: goto -> 615
    //   337: ior
    //   338: goto -> 933
    //   341: ishl
    //   342: goto -> 337
    //   345: ixor
    //   346: goto -> 1236
    //   349: dup
    //   350: dup2_x2
    //   351: pop2
    //   352: dup2_x2
    //   353: dup2_x1
    //   354: pop2
    //   355: invokevirtual setCharAt : (IC)V
    //   358: goto -> 913
    //   361: isub
    //   362: goto -> 87
    //   365: ldc_w 894466211
    //   368: goto -> 994
    //   371: isub
    //   372: goto -> 962
    //   375: isub
    //   376: goto -> 289
    //   379: iconst_3
    //   380: goto -> 42
    //   383: new java/lang/UnsupportedOperationException
    //   386: dup
    //   387: ldc_w 'Unsupported handle type!'
    //   390: invokespecial <init> : (Ljava/lang/String;)V
    //   393: athrow
    //   394: iadd
    //   395: goto -> 573
    //   398: dup
    //   399: ldc 65534
    //   401: goto -> 158
    //   404: ixor
    //   405: goto -> 49
    //   408: ldc_w 2128239255
    //   411: goto -> 1008
    //   414: ldc_w -805505307
    //   417: ixor
    //   418: goto -> 816
    //   421: iadd
    //   422: goto -> 408
    //   425: ldc_w 745569812
    //   428: goto -> 885
    //   431: dup2
    //   432: invokevirtual charAt : (I)C
    //   435: goto -> 1122
    //   438: ixor
    //   439: goto -> 104
    //   442: dup
    //   443: ldc_w 49152
    //   446: goto -> 846
    //   449: dup
    //   450: dup2_x2
    //   451: pop2
    //   452: dup2_x2
    //   453: dup2_x1
    //   454: pop2
    //   455: invokevirtual setCharAt : (IC)V
    //   458: goto -> 958
    //   461: ishl
    //   462: ior
    //   463: goto -> 708
    //   466: dup
    //   467: ldc_w 49152
    //   470: goto -> 1116
    //   473: ldc_w 2128239255
    //   476: goto -> 361
    //   479: dup
    //   480: iconst_0
    //   481: goto -> 137
    //   484: ldc_w 1633486431
    //   487: imul
    //   488: goto -> 841
    //   491: ldc 65534
    //   493: goto -> 634
    //   496: goto -> 527
    //   499: ishl
    //   500: ior
    //   501: goto -> 398
    //   504: ishl
    //   505: ior
    //   506: goto -> 651
    //   509: bipush #13
    //   511: goto -> 1100
    //   514: pop
    //   515: goto -> 870
    //   518: iushr
    //   519: goto -> 108
    //   522: dup
    //   523: imul
    //   524: goto -> 414
    //   527: aload_2
    //   528: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   531: goto -> 775
    //   534: ldc_w 2042695134
    //   537: goto -> 569
    //   540: sipush #146
    //   543: iadd
    //   544: goto -> 1335
    //   547: iand
    //   548: iconst_1
    //   549: goto -> 23
    //   552: goto -> 293
    //   555: ldc_w 8371105
    //   558: goto -> 421
    //   561: pop
    //   562: goto -> 310
    //   565: ior
    //   566: goto -> 938
    //   569: iadd
    //   570: goto -> 131
    //   573: bipush #54
    //   575: goto -> 831
    //   578: ldc_w 125128952
    //   581: goto -> 1391
    //   584: iconst_0
    //   585: goto -> 1177
    //   588: ishr
    //   589: swap
    //   590: bipush #15
    //   592: goto -> 341
    //   595: ldc_w 1079777665
    //   598: goto -> 1325
    //   601: dup2
    //   602: goto -> 1301
    //   605: dup
    //   606: ldc 65520
    //   608: goto -> 201
    //   611: isub
    //   612: goto -> 879
    //   615: pop
    //   616: goto -> 1284
    //   619: ldc_w 8371105
    //   622: goto -> 1215
    //   625: ishl
    //   626: ior
    //   627: goto -> 767
    //   630: iand
    //   631: goto -> 899
    //   634: iand
    //   635: goto -> 114
    //   638: ldc_w 2000768042
    //   641: goto -> 522
    //   644: sipush #216
    //   647: isub
    //   648: goto -> 442
    //   651: sipush #181
    //   654: iadd
    //   655: goto -> 1261
    //   658: ldc_w -2099786470
    //   661: goto -> 484
    //   664: dup
    //   665: ldc_w 65504
    //   668: goto -> 820
    //   671: goto -> 1370
    //   674: ldc_w -132703466
    //   677: goto -> 3
    //   680: ishl
    //   681: ior
    //   682: goto -> 466
    //   685: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   688: goto -> 1132
    //   691: ldc_w 165971588
    //   694: goto -> 518
    //   697: isub
    //   698: goto -> 365
    //   701: ishr
    //   702: swap
    //   703: bipush #11
    //   705: goto -> 1189
    //   708: dup
    //   709: ldc_w 57344
    //   712: goto -> 232
    //   715: lookupswitch default -> 383, 4424095 -> 907, 86094424 -> 7, 1556332655 -> 195, 1712384632 -> 685
    //   756: ldc_w 2013583335
    //   759: goto -> 345
    //   762: ishl
    //   763: ior
    //   764: goto -> 664
    //   767: i2c
    //   768: goto -> 349
    //   771: ior
    //   772: goto -> 825
    //   775: astore_0
    //   776: new java/lang/invoke/MutableCallSite
    //   779: dup
    //   780: aload_0
    //   781: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   784: areturn
    //   785: i2c
    //   786: goto -> 946
    //   789: pop2
    //   790: invokevirtual toString : ()Ljava/lang/String;
    //   793: astore #5
    //   795: aload_3
    //   796: iconst_2
    //   797: aaload
    //   798: checkcast java/lang/String
    //   801: new java/lang/StringBuilder
    //   804: dup
    //   805: dup2_x1
    //   806: pop2
    //   807: invokespecial <init> : (Ljava/lang/String;)V
    //   810: ldc_w 2034768302
    //   813: goto -> 1075
    //   816: iadd
    //   817: goto -> 552
    //   820: iand
    //   821: iconst_5
    //   822: goto -> 701
    //   825: ldc_w 101879817
    //   828: goto -> 191
    //   831: iadd
    //   832: goto -> 185
    //   835: bipush #45
    //   837: ixor
    //   838: goto -> 984
    //   841: iconst_1
    //   842: ior
    //   843: goto -> 1242
    //   846: iand
    //   847: bipush #14
    //   849: goto -> 1066
    //   852: iand
    //   853: bipush #15
    //   855: goto -> 974
    //   858: ior
    //   859: goto -> 1329
    //   862: ixor
    //   863: goto -> 143
    //   866: dup2
    //   867: goto -> 1341
    //   870: goto -> 55
    //   873: ldc_w 65528
    //   876: goto -> 1112
    //   879: ldc_w 1383210292
    //   882: goto -> 167
    //   885: isub
    //   886: goto -> 226
    //   889: ldc_w 1114767762
    //   892: goto -> 697
    //   895: ixor
    //   896: goto -> 1094
    //   899: iadd
    //   900: goto -> 1072
    //   903: ixor
    //   904: goto -> 619
    //   907: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   910: goto -> 1132
    //   913: pop
    //   914: goto -> 658
    //   917: goto -> 1352
    //   920: sipush #201
    //   923: goto -> 990
    //   926: dup
    //   927: ldc_w 65472
    //   930: goto -> 1399
    //   933: bipush #72
    //   935: goto -> 163
    //   938: dup
    //   939: goto -> 491
    //   942: iadd
    //   943: goto -> 715
    //   946: dup
    //   947: dup2_x2
    //   948: pop2
    //   949: dup2_x2
    //   950: dup2_x1
    //   951: pop2
    //   952: invokevirtual setCharAt : (IC)V
    //   955: goto -> 561
    //   958: pop
    //   959: goto -> 638
    //   962: ldc_w 107179217
    //   965: goto -> 942
    //   968: ldc_w 1128619660
    //   971: goto -> 1185
    //   974: ishr
    //   975: swap
    //   976: iconst_1
    //   977: goto -> 680
    //   980: isub
    //   981: goto -> 1267
    //   984: bipush #111
    //   986: ixor
    //   987: goto -> 479
    //   990: ixor
    //   991: goto -> 304
    //   994: ixor
    //   995: goto -> 13
    //   998: isub
    //   999: goto -> 1002
    //   1002: ldc_w 1383210292
    //   1005: goto -> 903
    //   1008: isub
    //   1009: goto -> 578
    //   1012: nop
    //   1013: nop
    //   1014: nop
    //   1015: nop
    //   1016: nop
    //   1017: athrow
    //   1018: iadd
    //   1019: goto -> 534
    //   1022: sipush #253
    //   1025: iadd
    //   1026: goto -> 926
    //   1029: dup
    //   1030: ldc 65534
    //   1032: goto -> 547
    //   1035: swap
    //   1036: dup
    //   1037: invokevirtual length : ()I
    //   1040: swap
    //   1041: dup_x2
    //   1042: pop
    //   1043: goto -> 1140
    //   1046: dup
    //   1047: ifnonnull -> 1132
    //   1050: goto -> 514
    //   1053: ixor
    //   1054: goto -> 595
    //   1057: ishl
    //   1058: ior
    //   1059: goto -> 1307
    //   1062: ishl
    //   1063: goto -> 206
    //   1066: ishr
    //   1067: swap
    //   1068: iconst_2
    //   1069: goto -> 1057
    //   1072: goto -> 1035
    //   1075: ldc_w 128853025
    //   1078: goto -> 222
    //   1081: ldc_w 2013583335
    //   1084: goto -> 327
    //   1087: ishr
    //   1088: swap
    //   1089: bipush #12
    //   1091: goto -> 625
    //   1094: ldc_w 1079777665
    //   1097: goto -> 862
    //   1100: ishr
    //   1101: swap
    //   1102: iconst_3
    //   1103: goto -> 1395
    //   1106: ldc_w 41819649
    //   1109: goto -> 895
    //   1112: iand
    //   1113: goto -> 379
    //   1116: iand
    //   1117: bipush #14
    //   1119: goto -> 118
    //   1122: bipush #74
    //   1124: iadd
    //   1125: goto -> 1029
    //   1128: iand
    //   1129: goto -> 1405
    //   1132: iload #11
    //   1134: ifeq -> 1311
    //   1137: goto -> 496
    //   1140: dup2
    //   1141: goto -> 331
    //   1144: pop
    //   1145: goto -> 1254
    //   1148: pop2
    //   1149: invokevirtual toString : ()Ljava/lang/String;
    //   1152: ldc qw
    //   1154: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1157: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1160: invokevirtual returnType : ()Ljava/lang/Class;
    //   1163: astore #7
    //   1165: aload_0
    //   1166: aload #6
    //   1168: aload #5
    //   1170: aload #7
    //   1172: iload #4
    //   1174: goto -> 1230
    //   1177: ior
    //   1178: goto -> 674
    //   1181: iand
    //   1182: goto -> 1226
    //   1185: ixor
    //   1186: goto -> 1081
    //   1189: ishl
    //   1190: ior
    //   1191: goto -> 124
    //   1194: ldc_w 1964275717
    //   1197: goto -> 611
    //   1200: sipush #219
    //   1203: iadd
    //   1204: goto -> 605
    //   1207: ixor
    //   1208: goto -> 1035
    //   1211: pop
    //   1212: goto -> 431
    //   1215: iadd
    //   1216: goto -> 473
    //   1219: ishr
    //   1220: swap
    //   1221: bipush #10
    //   1223: goto -> 499
    //   1226: iconst_0
    //   1227: goto -> 771
    //   1230: ldc_w 1158872092
    //   1233: goto -> 323
    //   1236: ldc_w 1964275717
    //   1239: goto -> 998
    //   1242: ldc_w 35799897
    //   1245: iand
    //   1246: goto -> 245
    //   1249: ishl
    //   1250: ior
    //   1251: goto -> 1273
    //   1254: dup2
    //   1255: invokevirtual charAt : (I)C
    //   1258: goto -> 1022
    //   1261: bipush #28
    //   1263: isub
    //   1264: goto -> 1200
    //   1267: ldc_w 2034748940
    //   1270: goto -> 1018
    //   1273: dup
    //   1274: ldc 32768
    //   1276: goto -> 852
    //   1279: swap
    //   1280: aastore
    //   1281: goto -> 527
    //   1284: dup2
    //   1285: invokevirtual charAt : (I)C
    //   1288: goto -> 540
    //   1291: iadd
    //   1292: goto -> 889
    //   1295: ldc_w 1990866171
    //   1298: goto -> 1128
    //   1301: if_icmpge -> 249
    //   1304: goto -> 1144
    //   1307: i2c
    //   1308: goto -> 449
    //   1311: dup
    //   1312: getstatic qw.pxf : [Ljava/lang/invoke/MethodHandle;
    //   1315: swap
    //   1316: iload #10
    //   1318: goto -> 425
    //   1321: isub
    //   1322: goto -> 968
    //   1325: ixor
    //   1326: goto -> 1279
    //   1329: ldc_w 574645295
    //   1332: goto -> 630
    //   1335: sipush #230
    //   1338: goto -> 375
    //   1341: if_icmpge -> 1148
    //   1344: goto -> 1211
    //   1347: iand
    //   1348: iconst_5
    //   1349: goto -> 238
    //   1352: swap
    //   1353: dup
    //   1354: invokevirtual length : ()I
    //   1357: swap
    //   1358: dup_x2
    //   1359: pop
    //   1360: goto -> 601
    //   1363: dup
    //   1364: ldc_w 65504
    //   1367: goto -> 1347
    //   1370: iconst_0
    //   1371: istore #11
    //   1373: aload_3
    //   1374: iconst_4
    //   1375: aaload
    //   1376: checkcast java/lang/Integer
    //   1379: invokevirtual intValue : ()I
    //   1382: istore #10
    //   1384: goto -> 171
    //   1387: ixor
    //   1388: goto -> 756
    //   1391: iadd
    //   1392: goto -> 1106
    //   1395: ishl
    //   1396: goto -> 565
    //   1399: iand
    //   1400: bipush #6
    //   1402: goto -> 1219
    //   1405: iconst_1
    //   1406: goto -> 858
  }
  
  public static native void guard();
  
  static {
    Loader.init(qw.class);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\qw.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */