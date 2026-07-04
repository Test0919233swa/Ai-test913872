import dev.krypton.native.Loader;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;

public class zr extends usf {
  public dc fhs;
  
  public dc iaa;
  
  public dc tge;
  
  public gr kk;
  
  public gr byk;
  
  public gr pu;
  
  public gr txe;
  
  public gr yis;
  
  public gr nuq;
  
  public gr fjd;
  
  public ConcurrentHashMap qho;
  
  public ConcurrentHashMap xin;
  
  public Set tz;
  
  public Set nds;
  
  public ConcurrentHashMap vse;
  
  public ConcurrentHashMap eqd;
  
  public ConcurrentHashMap iyb;
  
  public ExecutorService hmv;
  
  public static final MethodHandle[] ewb = new MethodHandle[0xEC6DB9EE & 0x5C06CE33 ^ 0x4C048992];
  
  public zr() {
    // Byte code:
    //   0: goto -> 2198
    //   3: swap
    //   4: ldc -2001086841
    //   6: ldc 1065891744
    //   8: iadd
    //   9: iconst_2
    //   10: ior
    //   11: ldc 581972038
    //   13: iand
    //   14: dup2
    //   15: if_icmpge -> 2205
    //   18: pop
    //   19: dup2
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   25: sipush #210
    //   28: ixor
    //   29: sipush #161
    //   32: iadd
    //   33: sipush #161
    //   36: isub
    //   37: dup
    //   38: ldc 32768
    //   40: iand
    //   41: bipush #15
    //   43: ishr
    //   44: swap
    //   45: iconst_1
    //   46: ishl
    //   47: ior
    //   48: bipush #76
    //   50: ixor
    //   51: i2c
    //   52: dup
    //   53: dup2_x2
    //   54: pop2
    //   55: dup2_x2
    //   56: dup2_x1
    //   57: pop2
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   63: pop
    //   64: ldc -1722043170
    //   66: ldc -900822168
    //   68: isub
    //   69: ldc -821221001
    //   71: ixor
    //   72: iadd
    //   73: swap
    //   74: goto -> 3
    //   77: swap
    //   78: ldc 479746011
    //   80: ldc -1981289925
    //   82: iadd
    //   83: ldc -1501543931
    //   85: ixor
    //   86: dup2
    //   87: if_icmpge -> 1244
    //   90: pop
    //   91: dup2
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   97: bipush #118
    //   99: isub
    //   100: bipush #10
    //   102: isub
    //   103: dup
    //   104: ldc 32768
    //   106: iand
    //   107: bipush #15
    //   109: ishr
    //   110: swap
    //   111: iconst_1
    //   112: ishl
    //   113: ior
    //   114: dup
    //   115: ldc 65534
    //   117: iand
    //   118: iconst_1
    //   119: ishr
    //   120: swap
    //   121: bipush #15
    //   123: ishl
    //   124: ior
    //   125: sipush #162
    //   128: iadd
    //   129: i2c
    //   130: dup
    //   131: dup2_x2
    //   132: pop2
    //   133: dup2_x2
    //   134: dup2_x1
    //   135: pop2
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   141: pop
    //   142: ldc 1770406793
    //   144: ldc -1076589115
    //   146: ixor
    //   147: ldc -699216307
    //   149: ixor
    //   150: iadd
    //   151: swap
    //   152: goto -> 77
    //   155: swap
    //   156: ldc -1566479367
    //   158: ldc -1288194218
    //   160: iadd
    //   161: ldc 1440293726
    //   163: ixor
    //   164: dup2
    //   165: if_icmpge -> 1443
    //   168: pop
    //   169: dup2
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   175: dup
    //   176: ldc 64512
    //   178: iand
    //   179: bipush #10
    //   181: ishr
    //   182: swap
    //   183: bipush #6
    //   185: ishl
    //   186: ior
    //   187: sipush #214
    //   190: iadd
    //   191: sipush #154
    //   194: isub
    //   195: dup
    //   196: ldc 61440
    //   198: iand
    //   199: bipush #12
    //   201: ishr
    //   202: swap
    //   203: iconst_4
    //   204: ishl
    //   205: ior
    //   206: bipush #78
    //   208: isub
    //   209: i2c
    //   210: dup
    //   211: dup2_x2
    //   212: pop2
    //   213: dup2_x2
    //   214: dup2_x1
    //   215: pop2
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   221: pop
    //   222: ldc 1587625680
    //   224: ldc -1931633797
    //   226: imul
    //   227: ldc 303111665
    //   229: ixor
    //   230: iadd
    //   231: swap
    //   232: goto -> 155
    //   235: ldc -348307961
    //   237: ldc -257311294
    //   239: ishl
    //   240: ldc -1023166627
    //   242: ixor
    //   243: istore_1
    //   244: goto -> 270
    //   247: aload_0
    //   248: ldc 81645832
    //   250: ldc -948210894
    //   252: ishr
    //   253: sipush #311
    //   256: ixor
    //   257: ldc '쮝䮔쮕஁쮙ஓ䮔讒쮓஁讘䮓讒ஐ䮐讕'
    //   259: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   264: checkcast java/lang/StringBuilder
    //   267: goto -> 1577
    //   270: iload_1
    //   271: ldc 1285296253
    //   273: isub
    //   274: ldc 2128856979
    //   276: isub
    //   277: ldc 863923990
    //   279: ixor
    //   280: ldc 1106106985
    //   282: iadd
    //   283: ldc 656775495
    //   285: isub
    //   286: ldc 671358259
    //   288: iadd
    //   289: lookupswitch default -> 1330, -640321924 -> 1330, 1772664349 -> 316
    //   316: swap
    //   317: ldc -814535634
    //   319: ldc 854499350
    //   321: imul
    //   322: ldc -565802041
    //   324: ixor
    //   325: dup2
    //   326: if_icmpge -> 733
    //   329: pop
    //   330: dup2
    //   331: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   336: dup
    //   337: ldc 65532
    //   339: iand
    //   340: iconst_2
    //   341: ishr
    //   342: swap
    //   343: bipush #14
    //   345: ishl
    //   346: ior
    //   347: bipush #110
    //   349: iadd
    //   350: sipush #219
    //   353: isub
    //   354: sipush #199
    //   357: isub
    //   358: dup
    //   359: ldc 65024
    //   361: iand
    //   362: bipush #9
    //   364: ishr
    //   365: swap
    //   366: bipush #7
    //   368: ishl
    //   369: ior
    //   370: i2c
    //   371: dup
    //   372: dup2_x2
    //   373: pop2
    //   374: dup2_x2
    //   375: dup2_x1
    //   376: pop2
    //   377: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   382: pop
    //   383: ldc 1483801647
    //   385: dup
    //   386: ldc -1201898448
    //   388: iadd
    //   389: ishr
    //   390: iconst_1
    //   391: ixor
    //   392: iadd
    //   393: swap
    //   394: goto -> 1180
    //   397: swap
    //   398: ldc 169898327
    //   400: dup
    //   401: ixor
    //   402: bipush #10
    //   404: ior
    //   405: ldc -732590321
    //   407: iand
    //   408: dup2
    //   409: if_icmpge -> 1199
    //   412: pop
    //   413: dup2
    //   414: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   419: dup
    //   420: ldc 65520
    //   422: iand
    //   423: iconst_4
    //   424: ishr
    //   425: swap
    //   426: bipush #12
    //   428: ishl
    //   429: ior
    //   430: dup
    //   431: ldc 65472
    //   433: iand
    //   434: bipush #6
    //   436: ishr
    //   437: swap
    //   438: bipush #10
    //   440: ishl
    //   441: ior
    //   442: sipush #241
    //   445: iadd
    //   446: sipush #146
    //   449: ixor
    //   450: dup
    //   451: ldc 63488
    //   453: iand
    //   454: bipush #11
    //   456: ishr
    //   457: swap
    //   458: iconst_5
    //   459: ishl
    //   460: ior
    //   461: i2c
    //   462: dup
    //   463: dup2_x2
    //   464: pop2
    //   465: dup2_x2
    //   466: dup2_x1
    //   467: pop2
    //   468: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   473: pop
    //   474: ldc -1841551289
    //   476: ldc -392083149
    //   478: iand
    //   479: ldc -2145384446
    //   481: ixor
    //   482: iadd
    //   483: swap
    //   484: goto -> 397
    //   487: swap
    //   488: ldc 291088795
    //   490: ldc 1259900670
    //   492: ldc -2116224447
    //   494: ishr
    //   495: iushr
    //   496: bipush #48
    //   498: ior
    //   499: ldc 1170600438
    //   501: iand
    //   502: dup2
    //   503: if_icmpge -> 1960
    //   506: pop
    //   507: dup2
    //   508: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   513: dup
    //   514: ldc 65504
    //   516: iand
    //   517: iconst_5
    //   518: ishr
    //   519: swap
    //   520: bipush #11
    //   522: ishl
    //   523: ior
    //   524: sipush #247
    //   527: iadd
    //   528: bipush #11
    //   530: isub
    //   531: bipush #124
    //   533: iadd
    //   534: bipush #9
    //   536: ixor
    //   537: i2c
    //   538: dup
    //   539: dup2_x2
    //   540: pop2
    //   541: dup2_x2
    //   542: dup2_x1
    //   543: pop2
    //   544: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   549: pop
    //   550: ldc 1564877385
    //   552: ldc -408942308
    //   554: ior
    //   555: iconst_1
    //   556: ior
    //   557: ldc 528387
    //   559: iand
    //   560: iadd
    //   561: swap
    //   562: goto -> 487
    //   565: swap
    //   566: ldc -154347245
    //   568: dup
    //   569: ishr
    //   570: sipush #-303
    //   573: ixor
    //   574: dup2
    //   575: if_icmpge -> 1046
    //   578: pop
    //   579: dup2
    //   580: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   585: bipush #103
    //   587: ixor
    //   588: sipush #201
    //   591: ixor
    //   592: sipush #252
    //   595: ixor
    //   596: dup
    //   597: ldc 65472
    //   599: iand
    //   600: bipush #6
    //   602: ishr
    //   603: swap
    //   604: bipush #10
    //   606: ishl
    //   607: ior
    //   608: sipush #179
    //   611: isub
    //   612: i2c
    //   613: dup
    //   614: dup2_x2
    //   615: pop2
    //   616: dup2_x2
    //   617: dup2_x1
    //   618: pop2
    //   619: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   624: pop
    //   625: ldc -1228680480
    //   627: dup
    //   628: imul
    //   629: iconst_1
    //   630: ior
    //   631: ldc 285880935
    //   633: iand
    //   634: iadd
    //   635: swap
    //   636: goto -> 565
    //   639: swap
    //   640: ldc 428527173
    //   642: ldc 1244239304
    //   644: iadd
    //   645: iconst_1
    //   646: ior
    //   647: ldc 202086517
    //   649: iand
    //   650: dup2
    //   651: if_icmpge -> 748
    //   654: pop
    //   655: dup2
    //   656: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   661: sipush #135
    //   664: iadd
    //   665: dup
    //   666: ldc 64512
    //   668: iand
    //   669: bipush #10
    //   671: ishr
    //   672: swap
    //   673: bipush #6
    //   675: ishl
    //   676: ior
    //   677: dup
    //   678: ldc 65535
    //   680: iand
    //   681: iconst_0
    //   682: ishr
    //   683: swap
    //   684: bipush #16
    //   686: ishl
    //   687: ior
    //   688: dup
    //   689: iconst_0
    //   690: iand
    //   691: bipush #16
    //   693: ishr
    //   694: swap
    //   695: iconst_0
    //   696: ishl
    //   697: ior
    //   698: sipush #171
    //   701: isub
    //   702: i2c
    //   703: dup
    //   704: dup2_x2
    //   705: pop2
    //   706: dup2_x2
    //   707: dup2_x1
    //   708: pop2
    //   709: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   714: pop
    //   715: ldc -2006363123
    //   717: ldc 778122917
    //   719: ldc -1200782641
    //   721: isub
    //   722: ior
    //   723: iconst_1
    //   724: ior
    //   725: ldc 264225
    //   727: iand
    //   728: iadd
    //   729: swap
    //   730: goto -> 639
    //   733: ldc -925749225
    //   735: ldc 1636265855
    //   737: ldc -1588827600
    //   739: isub
    //   740: iadd
    //   741: ldc 1019135535
    //   743: ixor
    //   744: istore_1
    //   745: goto -> 1771
    //   748: pop2
    //   749: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   754: ldc2_w 10.0
    //   757: ldc2_w 255.0
    //   760: ldc2_w 80.0
    //   763: dconst_1
    //   764: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   769: checkcast dc
    //   772: putfield tge : Ldc;
    //   775: aload_0
    //   776: ldc -986839828
    //   778: ldc -726831481
    //   780: dup2
    //   781: ishr
    //   782: iushr
    //   783: iadd
    //   784: ldc -979870813
    //   786: ixor
    //   787: ldc '￭￷\\f '
    //   789: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   794: checkcast java/lang/StringBuilder
    //   797: goto -> 1687
    //   800: pop2
    //   801: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   806: iconst_1
    //   807: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   812: checkcast gr
    //   815: putfield pu : Lgr;
    //   818: aload_0
    //   819: ldc -1804527990
    //   821: dup
    //   822: iadd
    //   823: ldc 685911316
    //   825: ixor
    //   826: ldc '㵒䡒䙒䦒䚒䭒䧒䦒'
    //   828: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   833: checkcast java/lang/StringBuilder
    //   836: goto -> 565
    //   839: pop2
    //   840: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   845: iconst_1
    //   846: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   851: checkcast gr
    //   854: ldc 296198396
    //   856: ldc -1083905252
    //   858: isub
    //   859: ldc 1380103648
    //   861: ixor
    //   862: ldc 'ᓒⳓⳓӑ瓓ⳓ鳓ꓓ鳓ӑ볓䳓ꓓ䓓ӑ䓓糓瓓ⳓ쳓ӑ泓ⳓ೓瓓鳓ӑ鳓糓泓ⳓ糓瓓ⳓӑ擓糓೓ⓓⳓⓓӑꓓ䓓ⳓӑ᳓䓓곓瓓峓'
    //   864: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   869: checkcast java/lang/StringBuilder
    //   872: goto -> 1180
    //   875: pop2
    //   876: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   881: dconst_1
    //   882: ldc2_w 20.0
    //   885: ldc2_w 3.0
    //   888: dconst_1
    //   889: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   894: checkcast dc
    //   897: ldc -1764909953
    //   899: ldc -675119786
    //   901: iadd
    //   902: iconst_0
    //   903: ior
    //   904: ldc -1872027136
    //   906: iand
    //   907: ldc '󷼟???????????🿿??🾟???????'
    //   909: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   914: checkcast java/lang/StringBuilder
    //   917: goto -> 487
    //   920: pop2
    //   921: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   926: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   931: putfield nuq : Lgr;
    //   934: aload_0
    //   935: ldc_w -1756711334
    //   938: ldc_w -2080598043
    //   941: iadd
    //   942: ldc_w 457657919
    //   945: ixor
    //   946: ldc_w '㯿㼿䁿㮿䁿㲿㱿⭿㑿㲿㲿㽿䀿㹿㮿䁿㲿'
    //   949: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   954: checkcast java/lang/StringBuilder
    //   957: goto -> 155
    //   960: swap
    //   961: ldc_w 1749581169
    //   964: ldc_w -1702234186
    //   967: iushr
    //   968: sipush #494
    //   971: ixor
    //   972: dup2
    //   973: if_icmpge -> 1402
    //   976: pop
    //   977: dup2
    //   978: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   983: sipush #164
    //   986: isub
    //   987: dup
    //   988: ldc 63488
    //   990: iand
    //   991: bipush #11
    //   993: ishr
    //   994: swap
    //   995: iconst_5
    //   996: ishl
    //   997: ior
    //   998: sipush #208
    //   1001: isub
    //   1002: dup
    //   1003: ldc 65472
    //   1005: iand
    //   1006: bipush #6
    //   1008: ishr
    //   1009: swap
    //   1010: bipush #10
    //   1012: ishl
    //   1013: ior
    //   1014: bipush #50
    //   1016: ixor
    //   1017: i2c
    //   1018: dup
    //   1019: dup2_x2
    //   1020: pop2
    //   1021: dup2_x2
    //   1022: dup2_x1
    //   1023: pop2
    //   1024: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1029: pop
    //   1030: ldc_w 1252701591
    //   1033: ldc_w 37770128
    //   1036: iadd
    //   1037: ldc_w 1290471718
    //   1040: ixor
    //   1041: iadd
    //   1042: swap
    //   1043: goto -> 960
    //   1046: pop2
    //   1047: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1052: iconst_1
    //   1053: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1058: checkcast gr
    //   1061: putfield txe : Lgr;
    //   1064: aload_0
    //   1065: ldc_w 340758110
    //   1068: ldc_w -62397353
    //   1071: ishr
    //   1072: iconst_0
    //   1073: ior
    //   1074: ldc_w 1690272578
    //   1077: iand
    //   1078: ldc_w 'Õ胄胂Å胃胃'
    //   1081: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1086: checkcast java/lang/StringBuilder
    //   1089: goto -> 3
    //   1092: swap
    //   1093: ldc_w -805035777
    //   1096: ldc_w -1737639126
    //   1099: iand
    //   1100: iconst_3
    //   1101: ior
    //   1102: ldc_w 228774303
    //   1105: iand
    //   1106: dup2
    //   1107: if_icmpge -> 875
    //   1110: pop
    //   1111: dup2
    //   1112: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1117: bipush #65
    //   1119: iadd
    //   1120: sipush #221
    //   1123: isub
    //   1124: sipush #161
    //   1127: isub
    //   1128: dup
    //   1129: ldc_w 49152
    //   1132: iand
    //   1133: bipush #14
    //   1135: ishr
    //   1136: swap
    //   1137: iconst_2
    //   1138: ishl
    //   1139: ior
    //   1140: dup
    //   1141: ldc 65504
    //   1143: iand
    //   1144: iconst_5
    //   1145: ishr
    //   1146: swap
    //   1147: bipush #11
    //   1149: ishl
    //   1150: ior
    //   1151: i2c
    //   1152: dup
    //   1153: dup2_x2
    //   1154: pop2
    //   1155: dup2_x2
    //   1156: dup2_x1
    //   1157: pop2
    //   1158: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1163: pop
    //   1164: ldc_w 1158983010
    //   1167: ldc_w -20791370
    //   1170: ishl
    //   1171: ldc_w 1484783617
    //   1174: ixor
    //   1175: iadd
    //   1176: swap
    //   1177: goto -> 1092
    //   1180: ldc_w 1830084762
    //   1183: ldc_w -2014192455
    //   1186: ishl
    //   1187: ldc_w -1054732050
    //   1190: ior
    //   1191: ldc_w -341577217
    //   1194: iand
    //   1195: istore_1
    //   1196: goto -> 270
    //   1199: pop2
    //   1200: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1205: iconst_1
    //   1206: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1211: checkcast gr
    //   1214: putfield byk : Lgr;
    //   1217: aload_0
    //   1218: ldc_w -667930974
    //   1221: ldc_w -217154635
    //   1224: ishr
    //   1225: iconst_0
    //   1226: ior
    //   1227: bipush #54
    //   1229: iand
    //   1230: ldc_w '弫輨?伨⼩'
    //   1233: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1238: checkcast java/lang/StringBuilder
    //   1241: goto -> 1483
    //   1244: pop2
    //   1245: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1250: ldc2_w 2.0
    //   1253: ldc2_w 16.0
    //   1256: ldc2_w 4.0
    //   1259: dconst_1
    //   1260: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   1265: checkcast dc
    //   1268: putfield fhs : Ldc;
    //   1271: aload_0
    //   1272: ldc_w -233327747
    //   1275: ldc_w -1978976343
    //   1278: ixor
    //   1279: ldc_w 2015134932
    //   1282: ixor
    //   1283: ldc_w 'ϕѥҭӕ҅ӝ҅ӭ҅ӝԅ'
    //   1286: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1291: checkcast java/lang/StringBuilder
    //   1294: goto -> 1092
    //   1297: pop2
    //   1298: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1303: ldc_w -600113998
    //   1306: ldc_w -1557711316
    //   1309: ixor
    //   1310: iconst_0
    //   1311: ior
    //   1312: ldc_w -2134899616
    //   1315: iand
    //   1316: ldc_w '膒腠腢腖脬胎脮脪腤腊腐腊腦腘胎腊腐脬腘胎腦腤腌腐脶腠腤腢脬胎脸脬腠腢腔胎脮腦腐腢脶胤腐腨腘脶腞腀脬脶胎腔脪腤脴脶腞胎腐腢腖胎脪腤脶腐脶腘腖胎腖腘腘脮脬腦腐脶腘'
    //   1319: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1324: checkcast java/lang/StringBuilder
    //   1327: goto -> 960
    //   1330: swap
    //   1331: ldc_w 534062175
    //   1334: ldc_w 206777495
    //   1337: ior
    //   1338: bipush #38
    //   1340: ior
    //   1341: ldc_w 1076400686
    //   1344: iand
    //   1345: dup2
    //   1346: if_icmpge -> 1670
    //   1349: pop
    //   1350: dup2
    //   1351: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1356: sipush #158
    //   1359: isub
    //   1360: bipush #86
    //   1362: isub
    //   1363: bipush #121
    //   1365: isub
    //   1366: bipush #9
    //   1368: iadd
    //   1369: sipush #244
    //   1372: isub
    //   1373: i2c
    //   1374: dup
    //   1375: dup2_x2
    //   1376: pop2
    //   1377: dup2_x2
    //   1378: dup2_x1
    //   1379: pop2
    //   1380: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1385: pop
    //   1386: ldc_w 790516076
    //   1389: ldc_w 610611387
    //   1392: ior
    //   1393: ldc_w 796881406
    //   1396: ixor
    //   1397: iadd
    //   1398: swap
    //   1399: goto -> 235
    //   1402: pop2
    //   1403: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1408: iconst_m1
    //   1409: <illegal opcode> JNT : ()Lyb;
    //   1414: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   1417: aload_0
    //   1418: ldc_w 1349480668
    //   1421: dup
    //   1422: imul
    //   1423: iconst_0
    //   1424: ior
    //   1425: ldc_w 1813299879
    //   1428: iand
    //   1429: ldc_w '1GKSJ?RGML￾"GQR?LAC'
    //   1432: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1437: checkcast java/lang/StringBuilder
    //   1440: goto -> 77
    //   1443: pop2
    //   1444: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1449: iconst_1
    //   1450: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1455: checkcast gr
    //   1458: ldc_w 1996647474
    //   1461: dup
    //   1462: isub
    //   1463: iconst_0
    //   1464: ior
    //   1465: ldc_w 2071140373
    //   1468: iand
    //   1469: ldc_w 'ʜʽˌʽʻˌɸˊˇˌʹˌʽʼɸʼʽʽˈˋ˄ʹˌʽɸʺˍˊˁʽʼɸʺʽˌˏʽʽˆɸʱɸʈʅʎʈ'
    //   1472: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1477: checkcast java/lang/StringBuilder
    //   1480: goto -> 235
    //   1483: swap
    //   1484: ldc_w -618103638
    //   1487: ldc_w 1265712633
    //   1490: ixor
    //   1491: ldc_w -1873198762
    //   1494: ixor
    //   1495: dup2
    //   1496: if_icmpge -> 800
    //   1499: pop
    //   1500: dup2
    //   1501: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1506: bipush #34
    //   1508: ixor
    //   1509: sipush #252
    //   1512: iadd
    //   1513: dup
    //   1514: ldc_w 49152
    //   1517: iand
    //   1518: bipush #14
    //   1520: ishr
    //   1521: swap
    //   1522: iconst_2
    //   1523: ishl
    //   1524: ior
    //   1525: dup
    //   1526: ldc 61440
    //   1528: iand
    //   1529: bipush #12
    //   1531: ishr
    //   1532: swap
    //   1533: iconst_4
    //   1534: ishl
    //   1535: ior
    //   1536: dup
    //   1537: ldc 65532
    //   1539: iand
    //   1540: iconst_2
    //   1541: ishr
    //   1542: swap
    //   1543: bipush #14
    //   1545: ishl
    //   1546: ior
    //   1547: i2c
    //   1548: dup
    //   1549: dup2_x2
    //   1550: pop2
    //   1551: dup2_x2
    //   1552: dup2_x1
    //   1553: pop2
    //   1554: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1559: pop
    //   1560: ldc_w -2010343991
    //   1563: ldc_w 2074081942
    //   1566: swap
    //   1567: ixor
    //   1568: ldc_w -206344354
    //   1571: ixor
    //   1572: iadd
    //   1573: swap
    //   1574: goto -> 1483
    //   1577: swap
    //   1578: ldc_w 2054603875
    //   1581: ldc_w -1983933262
    //   1584: ldc_w 759803661
    //   1587: iushr
    //   1588: iushr
    //   1589: bipush #16
    //   1591: ior
    //   1592: ldc_w -1918004336
    //   1595: iand
    //   1596: dup2
    //   1597: if_icmpge -> 1297
    //   1600: pop
    //   1601: dup2
    //   1602: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1607: dup
    //   1608: ldc_w 65408
    //   1611: iand
    //   1612: bipush #7
    //   1614: ishr
    //   1615: swap
    //   1616: bipush #9
    //   1618: ishl
    //   1619: ior
    //   1620: bipush #8
    //   1622: ixor
    //   1623: sipush #159
    //   1626: ixor
    //   1627: dup
    //   1628: ldc_w 65408
    //   1631: iand
    //   1632: bipush #7
    //   1634: ishr
    //   1635: swap
    //   1636: bipush #9
    //   1638: ishl
    //   1639: ior
    //   1640: bipush #37
    //   1642: ixor
    //   1643: i2c
    //   1644: dup
    //   1645: dup2_x2
    //   1646: pop2
    //   1647: dup2_x2
    //   1648: dup2_x1
    //   1649: pop2
    //   1650: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1655: pop
    //   1656: ldc_w -1252227506
    //   1659: dup
    //   1660: iushr
    //   1661: ldc_w 185715
    //   1664: ixor
    //   1665: iadd
    //   1666: swap
    //   1667: goto -> 1577
    //   1670: ldc_w -1386119803
    //   1673: dup
    //   1674: ishr
    //   1675: ldc_w 142986264
    //   1678: ior
    //   1679: ldc_w 182451288
    //   1682: iand
    //   1683: istore_1
    //   1684: goto -> 1771
    //   1687: swap
    //   1688: ldc_w 1398585955
    //   1691: ldc_w -1425251116
    //   1694: ldc_w -2051501434
    //   1697: ishr
    //   1698: ixor
    //   1699: iconst_4
    //   1700: ior
    //   1701: ldc_w 1107582980
    //   1704: iand
    //   1705: dup2
    //   1706: if_icmpge -> 1824
    //   1709: pop
    //   1710: dup2
    //   1711: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1716: bipush #9
    //   1718: ixor
    //   1719: bipush #25
    //   1721: isub
    //   1722: dup
    //   1723: ldc 65535
    //   1725: iand
    //   1726: iconst_0
    //   1727: ishr
    //   1728: swap
    //   1729: bipush #16
    //   1731: ishl
    //   1732: ior
    //   1733: bipush #67
    //   1735: isub
    //   1736: sipush #195
    //   1739: iadd
    //   1740: i2c
    //   1741: dup
    //   1742: dup2_x2
    //   1743: pop2
    //   1744: dup2_x2
    //   1745: dup2_x1
    //   1746: pop2
    //   1747: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1752: pop
    //   1753: ldc_w 875924797
    //   1756: ldc_w -367805318
    //   1759: ishl
    //   1760: iconst_1
    //   1761: ior
    //   1762: ldc_w 37892537
    //   1765: iand
    //   1766: iadd
    //   1767: swap
    //   1768: goto -> 1687
    //   1771: iload_1
    //   1772: ldc_w 1482007318
    //   1775: iadd
    //   1776: ldc_w 361163402
    //   1779: iadd
    //   1780: ldc_w 818249225
    //   1783: iadd
    //   1784: ldc_w 1644046226
    //   1787: isub
    //   1788: ldc_w 1532868280
    //   1791: iadd
    //   1792: ldc_w 1349754693
    //   1795: iadd
    //   1796: lookupswitch default -> 920, -1641468579 -> 920, -247134612 -> 2000
    //   1824: pop2
    //   1825: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1830: iconst_1
    //   1831: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1836: checkcast gr
    //   1839: putfield kk : Lgr;
    //   1842: aload_0
    //   1843: ldc_w 211001277
    //   1846: ldc_w -1799908065
    //   1849: ldc_w -373494851
    //   1852: imul
    //   1853: ishr
    //   1854: ldc_w 26375159
    //   1857: ixor
    //   1858: ldc_w '籞耞芾肞课纾脞膾肞艞'
    //   1861: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1866: checkcast java/lang/StringBuilder
    //   1869: goto -> 397
    //   1872: swap
    //   1873: ldc_w 1804172144
    //   1876: ldc_w 1970353376
    //   1879: imul
    //   1880: bipush #8
    //   1882: ior
    //   1883: ldc_w 1277232570
    //   1886: iand
    //   1887: dup2
    //   1888: if_icmpge -> 839
    //   1891: pop
    //   1892: dup2
    //   1893: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1898: dup
    //   1899: ldc 63488
    //   1901: iand
    //   1902: bipush #11
    //   1904: ishr
    //   1905: swap
    //   1906: iconst_5
    //   1907: ishl
    //   1908: ior
    //   1909: bipush #118
    //   1911: ixor
    //   1912: sipush #219
    //   1915: isub
    //   1916: bipush #114
    //   1918: iadd
    //   1919: dup
    //   1920: ldc 64512
    //   1922: iand
    //   1923: bipush #10
    //   1925: ishr
    //   1926: swap
    //   1927: bipush #6
    //   1929: ishl
    //   1930: ior
    //   1931: i2c
    //   1932: dup
    //   1933: dup2_x2
    //   1934: pop2
    //   1935: dup2_x2
    //   1936: dup2_x1
    //   1937: pop2
    //   1938: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1943: pop
    //   1944: ldc_w -254393535
    //   1947: ldc_w -1912870925
    //   1950: isub
    //   1951: ldc_w 1658477391
    //   1954: ixor
    //   1955: iadd
    //   1956: swap
    //   1957: goto -> 1872
    //   1960: pop2
    //   1961: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1966: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   1971: putfield iaa : Ldc;
    //   1974: aload_0
    //   1975: ldc_w 207157116
    //   1978: ldc_w -1377376432
    //   1981: ishl
    //   1982: ldc_w -142868480
    //   1985: ixor
    //   1986: ldc_w '꽼孽歽䭽⽽'
    //   1989: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1994: checkcast java/lang/StringBuilder
    //   1997: goto -> 639
    //   2000: pop2
    //   2001: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2006: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   2011: putfield fjd : Lgr;
    //   2014: aload_0
    //   2015: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2020: checkcast java/util/concurrent/ConcurrentHashMap
    //   2023: putfield qho : Ljava/util/concurrent/ConcurrentHashMap;
    //   2026: aload_0
    //   2027: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2032: checkcast java/util/concurrent/ConcurrentHashMap
    //   2035: putfield xin : Ljava/util/concurrent/ConcurrentHashMap;
    //   2038: aload_0
    //   2039: <illegal opcode> JNT : ()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
    //   2044: putfield tz : Ljava/util/Set;
    //   2047: aload_0
    //   2048: <illegal opcode> JNT : ()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
    //   2053: putfield nds : Ljava/util/Set;
    //   2056: aload_0
    //   2057: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2062: checkcast java/util/concurrent/ConcurrentHashMap
    //   2065: putfield vse : Ljava/util/concurrent/ConcurrentHashMap;
    //   2068: aload_0
    //   2069: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2074: checkcast java/util/concurrent/ConcurrentHashMap
    //   2077: putfield eqd : Ljava/util/concurrent/ConcurrentHashMap;
    //   2080: aload_0
    //   2081: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2086: checkcast java/util/concurrent/ConcurrentHashMap
    //   2089: putfield iyb : Ljava/util/concurrent/ConcurrentHashMap;
    //   2092: aload_0
    //   2093: bipush #10
    //   2095: anewarray qee
    //   2098: dup
    //   2099: iconst_0
    //   2100: aload_0
    //   2101: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   2106: aastore
    //   2107: dup
    //   2108: iconst_1
    //   2109: aload_0
    //   2110: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   2115: aastore
    //   2116: dup
    //   2117: iconst_2
    //   2118: aload_0
    //   2119: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   2124: aastore
    //   2125: dup
    //   2126: iconst_3
    //   2127: aload_0
    //   2128: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2133: aastore
    //   2134: dup
    //   2135: iconst_4
    //   2136: aload_0
    //   2137: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2142: aastore
    //   2143: dup
    //   2144: iconst_5
    //   2145: aload_0
    //   2146: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2151: aastore
    //   2152: dup
    //   2153: bipush #6
    //   2155: aload_0
    //   2156: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2161: aastore
    //   2162: dup
    //   2163: bipush #7
    //   2165: aload_0
    //   2166: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2171: aastore
    //   2172: dup
    //   2173: bipush #8
    //   2175: aload_0
    //   2176: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2181: aastore
    //   2182: dup
    //   2183: bipush #9
    //   2185: aload_0
    //   2186: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2191: aastore
    //   2192: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   2197: return
    //   2198: ldc_w -1741731261
    //   2201: istore_1
    //   2202: goto -> 247
    //   2205: pop2
    //   2206: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2211: iconst_1
    //   2212: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   2217: checkcast gr
    //   2220: putfield yis : Lgr;
    //   2223: aload_0
    //   2224: ldc_w 890306955
    //   2227: dup
    //   2228: imul
    //   2229: ldc_w -1032298119
    //   2232: ixor
    //   2233: ldc_w 'ﰀ'
    //   2236: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2241: checkcast java/lang/StringBuilder
    //   2244: goto -> 1872
  }
  
  public native void mg();
  
  public void q() {
    // Byte code:
    //   0: goto -> 47
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: aload_0
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   15: ifnull -> 50
    //   18: aload_0
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   29: ifne -> 50
    //   32: aload_0
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   43: pop
    //   44: goto -> 50
    //   47: goto -> 3
    //   50: aload_0
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   61: aload_0
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   72: aload_0
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   83: aload_0
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   89: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   94: aload_0
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   105: aload_0
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   116: aload_0
    //   117: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   122: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   127: return
  }
  
  @bd
  public void gfr(rz paramrz) {
    // Byte code:
    //   0: goto -> 71
    //   3: aload_1
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   14: aload_1
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   25: <illegal opcode> JNT : (II)Ljava/lang/Object;
    //   30: checkcast net/minecraft/class_1923
    //   33: astore_2
    //   34: aload_0
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   45: aload_2
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   51: aload_2
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;II)Lnet/minecraft/class_2818;
    //   62: astore_3
    //   63: aload_0
    //   64: aload_3
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   70: return
    //   71: goto -> 74
    //   74: aload_0
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   85: ifnonnull -> 3
    //   88: return
  }
  
  public void ptb(class_2818 paramclass_2818) {
    // Byte code:
    //   0: goto -> 33
    //   3: ldc_w 1910934421
    //   6: ldc_w -865521798
    //   9: ior
    //   10: ldc_w 825539260
    //   13: ixor
    //   14: istore_2
    //   15: goto -> 76
    //   18: ldc_w -782345677
    //   21: ldc_w -1345962128
    //   24: ishl
    //   25: ldc_w 1578922538
    //   28: ixor
    //   29: istore_2
    //   30: goto -> 76
    //   33: ldc_w 1744718602
    //   36: istore_2
    //   37: goto -> 141
    //   40: ldc_w -1551790597
    //   43: ldc_w 1773866899
    //   46: iand
    //   47: ldc_w 1392466083
    //   50: ixor
    //   51: istore_2
    //   52: goto -> 76
    //   55: aload_0
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   61: aload_0
    //   62: aload_1
    //   63: <illegal opcode> run : (Lzr;Lnet/minecraft/class_2818;)Ljava/lang/Runnable;
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    //   73: pop
    //   74: return
    //   75: return
    //   76: iload_2
    //   77: ldc_w 284056453
    //   80: isub
    //   81: ldc_w 1738532611
    //   84: isub
    //   85: ldc_w 1140682128
    //   88: isub
    //   89: ldc_w 1815331841
    //   92: iadd
    //   93: ldc_w 413448465
    //   96: isub
    //   97: ldc_w 477051294
    //   100: isub
    //   101: lookupswitch default -> 136, -300779926 -> 136, 1198470781 -> 55, 2126746468 -> 75
    //   136: aload_1
    //   137: ifnonnull -> 3
    //   140: return
    //   141: aload_0
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   147: ifnull -> 18
    //   150: aload_0
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   161: ifeq -> 40
    //   164: goto -> 18
  }
  
  public void ogr(class_1923 paramclass_1923, class_2818 paramclass_2818) {
    // Byte code:
    //   0: goto -> 680
    //   3: aload #7
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   10: ifle -> 20
    //   13: iload_3
    //   14: ineg
    //   15: istore #8
    //   17: goto -> 740
    //   20: ldc_w -1070862656
    //   23: ldc_w 1514556876
    //   26: ior
    //   27: ldc_w 689331555
    //   30: ior
    //   31: ldc_w 764895091
    //   34: iand
    //   35: istore #11
    //   37: goto -> 576
    //   40: aload #7
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   52: ifne -> 818
    //   55: aload_0
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   61: aload_1
    //   62: aload #7
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   69: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   74: pop
    //   75: aload_0
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   81: aload #7
    //   83: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   93: pop
    //   94: goto -> 818
    //   97: iload #8
    //   99: iload_3
    //   100: if_icmpgt -> 904
    //   103: aload_1
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   109: iload #7
    //   111: iadd
    //   112: aload_1
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   118: iload #8
    //   120: iadd
    //   121: <illegal opcode> JNT : (II)Ljava/lang/Object;
    //   126: checkcast net/minecraft/class_1923
    //   129: astore #9
    //   131: aload_0
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   137: aload #9
    //   139: iload #4
    //   141: <illegal opcode> apply : (I)Ljava/util/function/BiFunction;
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   151: pop
    //   152: iinc #8, 1
    //   155: goto -> 1259
    //   158: iload #11
    //   160: ldc_w 651754239
    //   163: ixor
    //   164: ldc_w 2021531645
    //   167: iadd
    //   168: ldc_w 949499341
    //   171: iadd
    //   172: ldc_w 1140731086
    //   175: isub
    //   176: ldc_w 1377241307
    //   179: ixor
    //   180: ldc_w 2029126114
    //   183: ixor
    //   184: lookupswitch default -> 986, -1905424508 -> 773, -839064252 -> 958, -308754394 -> 986
    //   220: return
    //   221: ldc_w -95598329
    //   224: ldc_w 119016966
    //   227: iand
    //   228: ldc_w -1280251932
    //   231: ior
    //   232: ldc_w -395284
    //   235: iand
    //   236: istore #11
    //   238: goto -> 834
    //   241: iload #7
    //   243: iload_3
    //   244: if_icmpgt -> 552
    //   247: iload_3
    //   248: ineg
    //   249: istore #8
    //   251: goto -> 1152
    //   254: aload_0
    //   255: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   260: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   265: istore_3
    //   266: aload_0
    //   267: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   272: aload_1
    //   273: iconst_0
    //   274: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   279: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   284: checkcast java/lang/Integer
    //   287: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   292: istore #4
    //   294: <illegal opcode> JNT : ()Ljava/lang/Boolean;
    //   299: aload_0
    //   300: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   305: aload_1
    //   306: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   311: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   316: istore #5
    //   318: aload_0
    //   319: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   324: aload_1
    //   325: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   330: checkcast java/util/Set
    //   333: astore #6
    //   335: iload #4
    //   337: ifle -> 940
    //   340: iload_3
    //   341: ineg
    //   342: istore #7
    //   344: goto -> 757
    //   347: ldc_w 824894094
    //   350: ldc_w -990760698
    //   353: iadd
    //   354: ldc_w 1990495888
    //   357: ixor
    //   358: istore #11
    //   360: goto -> 1172
    //   363: iload #11
    //   365: ldc_w 866207650
    //   368: ixor
    //   369: ldc_w 552518325
    //   372: iadd
    //   373: ldc_w 2038138159
    //   376: isub
    //   377: ldc_w 1494570821
    //   380: iadd
    //   381: ldc_w 1013550768
    //   384: isub
    //   385: ldc_w 605369259
    //   388: ixor
    //   389: lookupswitch default -> 446, -1358602406 -> 446, -534134122 -> 805
    //   416: iinc #7, 1
    //   419: goto -> 757
    //   422: iinc #8, 1
    //   425: goto -> 740
    //   428: ldc_w -916130250
    //   431: dup
    //   432: ldc_w 397297846
    //   435: ixor
    //   436: ior
    //   437: ldc_w -1455944162
    //   440: ixor
    //   441: istore #11
    //   443: goto -> 1172
    //   446: iload #8
    //   448: iload_3
    //   449: if_icmpgt -> 532
    //   452: iload_3
    //   453: ineg
    //   454: istore #9
    //   456: goto -> 428
    //   459: iload #8
    //   461: iload_3
    //   462: if_icmpgt -> 221
    //   465: aload_0
    //   466: aload_1
    //   467: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   472: iload #7
    //   474: iadd
    //   475: aload_1
    //   476: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   481: iload #8
    //   483: iadd
    //   484: <illegal opcode> JNT : (II)Ljava/lang/Object;
    //   489: checkcast net/minecraft/class_1923
    //   492: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   497: iinc #8, 1
    //   500: goto -> 1152
    //   503: iload #7
    //   505: iload_3
    //   506: if_icmpgt -> 940
    //   509: iload_3
    //   510: ineg
    //   511: istore #8
    //   513: goto -> 1259
    //   516: ldc_w -875909271
    //   519: ldc_w -1172183932
    //   522: iushr
    //   523: ldc_w 1879164970
    //   526: ixor
    //   527: istore #11
    //   529: goto -> 158
    //   532: ldc_w 1681630002
    //   535: ldc_w 649945589
    //   538: isub
    //   539: ldc_w -2105068412
    //   542: ior
    //   543: ldc_w -762841938
    //   546: iand
    //   547: istore #11
    //   549: goto -> 576
    //   552: ldc_w -1343263428
    //   555: dup
    //   556: iadd
    //   557: ldc_w 10489102
    //   560: ior
    //   561: ldc_w -1851220161
    //   564: iand
    //   565: istore #11
    //   567: goto -> 158
    //   570: iinc #8, 1
    //   573: goto -> 1063
    //   576: iload #11
    //   578: ldc_w 1644640716
    //   581: iadd
    //   582: ldc_w 187033759
    //   585: isub
    //   586: ldc_w 78382977
    //   589: isub
    //   590: ldc_w 1771344331
    //   593: ixor
    //   594: ldc_w 821535679
    //   597: iadd
    //   598: ldc_w 1772529229
    //   601: ixor
    //   602: lookupswitch default -> 40, -758717166 -> 220, -675711713 -> 3, 711555790 -> 40
    //   636: iload #9
    //   638: iload_3
    //   639: if_icmpgt -> 924
    //   642: aload_0
    //   643: aload_1
    //   644: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   649: iload #8
    //   651: iadd
    //   652: aload_1
    //   653: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   658: iload #9
    //   660: iadd
    //   661: <illegal opcode> JNT : (II)Ljava/lang/Object;
    //   666: checkcast net/minecraft/class_1923
    //   669: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   674: iinc #9, 1
    //   677: goto -> 428
    //   680: ldc_w -1063028032
    //   683: istore #11
    //   685: goto -> 254
    //   688: iload #11
    //   690: ldc_w 1704776938
    //   693: ixor
    //   694: ldc_w 1384737216
    //   697: ixor
    //   698: ldc_w 1837052295
    //   701: isub
    //   702: ldc_w 1295650881
    //   705: ixor
    //   706: ldc_w 1933694088
    //   709: iadd
    //   710: ldc_w 141693220
    //   713: ixor
    //   714: lookupswitch default -> 503, 549500612 -> 503, 716198594 -> 241
    //   740: ldc_w 2062132176
    //   743: ldc_w 1184230294
    //   746: swap
    //   747: iushr
    //   748: ldc_w 868018709
    //   751: ixor
    //   752: istore #11
    //   754: goto -> 363
    //   757: ldc_w 486013035
    //   760: ldc_w 1560330230
    //   763: ior
    //   764: ldc_w 254522997
    //   767: ixor
    //   768: istore #11
    //   770: goto -> 688
    //   773: aload #6
    //   775: ifnull -> 516
    //   778: aload #6
    //   780: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   785: ifne -> 516
    //   788: aload_0
    //   789: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   794: aload #6
    //   796: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   801: pop
    //   802: goto -> 516
    //   805: iload #8
    //   807: iload_3
    //   808: if_icmpgt -> 20
    //   811: iload_3
    //   812: ineg
    //   813: istore #9
    //   815: goto -> 347
    //   818: ldc_w -697837757
    //   821: ldc_w -78129234
    //   824: iushr
    //   825: ldc_w -1849320160
    //   828: ixor
    //   829: istore #11
    //   831: goto -> 576
    //   834: iload #11
    //   836: ldc_w 1427023366
    //   839: isub
    //   840: ldc_w 1619923583
    //   843: isub
    //   844: ldc_w 759272089
    //   847: iadd
    //   848: ldc_w 614018323
    //   851: ixor
    //   852: ldc_w 487971789
    //   855: isub
    //   856: ldc_w 830582178
    //   859: ixor
    //   860: lookupswitch default -> 1275, -1963661053 -> 459, -1020347204 -> 1275, -792555344 -> 416, 895959236 -> 97
    //   904: ldc_w 137586954
    //   907: ldc_w -1337846536
    //   910: ishr
    //   911: ldc_w 1662737328
    //   914: ior
    //   915: ldc_w 1809800121
    //   918: iand
    //   919: istore #11
    //   921: goto -> 834
    //   924: ldc_w -1312739849
    //   927: ldc_w 2143203766
    //   930: iadd
    //   931: ldc_w 1979379374
    //   934: ixor
    //   935: istore #11
    //   937: goto -> 1172
    //   940: ldc_w 980581951
    //   943: ldc_w 1505141285
    //   946: dup_x1
    //   947: iand
    //   948: ixor
    //   949: ldc_w 492681598
    //   952: ixor
    //   953: istore #11
    //   955: goto -> 158
    //   958: iload #5
    //   960: ifeq -> 552
    //   963: iload_3
    //   964: ineg
    //   965: istore #7
    //   967: goto -> 1240
    //   970: ldc_w 355739431
    //   973: ldc_w -1711164323
    //   976: ishl
    //   977: ldc_w 232153148
    //   980: ixor
    //   981: istore #11
    //   983: goto -> 1172
    //   986: aload_0
    //   987: aload_1
    //   988: aload_2
    //   989: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lvq;
    //   994: astore #7
    //   996: aload_0
    //   997: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   1002: aload_1
    //   1003: aload #7
    //   1005: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1010: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   1015: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1020: pop
    //   1021: aload_0
    //   1022: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   1027: aload_1
    //   1028: aload #7
    //   1030: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1035: <illegal opcode> JNT : (Z)Ljava/lang/Boolean;
    //   1040: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1045: pop
    //   1046: aload #7
    //   1048: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1053: ifeq -> 532
    //   1056: iload_3
    //   1057: ineg
    //   1058: istore #8
    //   1060: goto -> 1063
    //   1063: ldc_w 1418809397
    //   1066: dup
    //   1067: ixor
    //   1068: ldc_w -179297932
    //   1071: ior
    //   1072: ldc_w -134729730
    //   1075: iand
    //   1076: istore #11
    //   1078: goto -> 363
    //   1081: iload #9
    //   1083: iload_3
    //   1084: if_icmpgt -> 970
    //   1087: aload_1
    //   1088: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1093: iload #8
    //   1095: iadd
    //   1096: aload_1
    //   1097: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1102: iload #9
    //   1104: iadd
    //   1105: <illegal opcode> JNT : (II)Ljava/lang/Object;
    //   1110: checkcast net/minecraft/class_1923
    //   1113: astore #10
    //   1115: aload_0
    //   1116: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   1121: aload #10
    //   1123: aload #7
    //   1125: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1130: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   1135: <illegal opcode> apply : ()Ljava/util/function/BiFunction;
    //   1140: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1145: pop
    //   1146: iinc #9, 1
    //   1149: goto -> 347
    //   1152: ldc_w -298468867
    //   1155: dup
    //   1156: dup
    //   1157: ixor
    //   1158: iand
    //   1159: ldc_w -2073218199
    //   1162: ior
    //   1163: ldc_w -1929412611
    //   1166: iand
    //   1167: istore #11
    //   1169: goto -> 834
    //   1172: iload #11
    //   1174: ldc_w 1889050957
    //   1177: ixor
    //   1178: ldc_w 266334348
    //   1181: ixor
    //   1182: ldc_w 151611369
    //   1185: ixor
    //   1186: ldc_w 324220468
    //   1189: ixor
    //   1190: ldc_w 1366287517
    //   1193: ixor
    //   1194: ldc_w 1401967014
    //   1197: iadd
    //   1198: lookupswitch default -> 1081, -1774950961 -> 636, -997710040 -> 570, 140233515 -> 1081, 758437475 -> 422
    //   1240: ldc_w 1680359757
    //   1243: dup
    //   1244: swap
    //   1245: ixor
    //   1246: ldc_w 1730940300
    //   1249: ior
    //   1250: ldc_w -406978580
    //   1253: iand
    //   1254: istore #11
    //   1256: goto -> 688
    //   1259: ldc_w -96963470
    //   1262: ldc_w -1993044517
    //   1265: ishl
    //   1266: ldc_w 499190284
    //   1269: ixor
    //   1270: istore #11
    //   1272: goto -> 834
    //   1275: iinc #7, 1
    //   1278: goto -> 1240
  }
  
  public void wmf(class_1923 paramclass_1923) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   12: aload_1
    //   13: iconst_1
    //   14: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   19: <illegal opcode> apply : ()Ljava/util/function/BiFunction;
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   29: pop
    //   30: return
  }
  
  public void xjb(class_1923 paramclass_1923) {
    // Byte code:
    //   0: goto -> 22
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   9: aload_1
    //   10: <illegal opcode> apply : ()Ljava/util/function/BiFunction;
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   20: pop
    //   21: return
    //   22: goto -> 3
  }
  
  public boolean qsgf(class_1923 paramclass_1923) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   12: aload_1
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   18: ireturn
  }
  
  public vq fet(class_1923 paramclass_1923, class_2818 paramclass_2818) {
    // Byte code:
    //   0: goto -> 3307
    //   3: ldc_w 343600626
    //   6: dup
    //   7: ixor
    //   8: ldc_w -1223202680
    //   11: ior
    //   12: ldc_w -140547441
    //   15: iand
    //   16: istore #39
    //   18: goto -> 1928
    //   21: iconst_0
    //   22: goto -> 2694
    //   25: iconst_0
    //   26: goto -> 70
    //   29: ldc_w -703053407
    //   32: dup
    //   33: dup2
    //   34: iadd
    //   35: ixor
    //   36: iand
    //   37: ldc_w 1238730220
    //   40: ior
    //   41: ldc_w 1844811244
    //   44: iand
    //   45: istore #39
    //   47: goto -> 1509
    //   50: ldc_w -1860240459
    //   53: ldc_w 692903433
    //   56: ishl
    //   57: ldc_w 43586309
    //   60: ior
    //   61: ldc_w -2101488771
    //   64: iand
    //   65: istore #39
    //   67: goto -> 2777
    //   70: ldc_w 2119259882
    //   73: ldc_w -1735405076
    //   76: ldc_w -1059093677
    //   79: iushr
    //   80: ior
    //   81: ldc_w 673703976
    //   84: ixor
    //   85: istore #39
    //   87: goto -> 2777
    //   90: iload #26
    //   92: bipush #16
    //   94: if_icmpge -> 3485
    //   97: iconst_0
    //   98: istore #27
    //   100: goto -> 3
    //   103: iload #21
    //   105: ifeq -> 3291
    //   108: iinc #13, 1
    //   111: goto -> 3291
    //   114: iconst_0
    //   115: goto -> 2676
    //   118: iconst_0
    //   119: goto -> 1880
    //   122: iconst_0
    //   123: istore #26
    //   125: goto -> 90
    //   128: iload #4
    //   130: iload #23
    //   132: iadd
    //   133: iconst_4
    //   134: ishl
    //   135: istore #25
    //   137: iload #19
    //   139: ifeq -> 624
    //   142: iload #20
    //   144: ifne -> 1590
    //   147: aload #24
    //   149: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   154: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   159: ifeq -> 1590
    //   162: iconst_1
    //   163: istore #20
    //   165: goto -> 1590
    //   168: iinc #37, 1
    //   171: goto -> 1034
    //   174: ldc_w -124626934
    //   177: ldc_w -1818997345
    //   180: ixor
    //   181: ldc_w 81397960
    //   184: ior
    //   185: ldc_w -1378149687
    //   188: iand
    //   189: istore #39
    //   191: goto -> 1165
    //   194: ldc_w -1952169761
    //   197: ldc_w -766933126
    //   200: ishl
    //   201: ldc_w -253143452
    //   204: ixor
    //   205: istore #39
    //   207: goto -> 1509
    //   210: iadd
    //   211: aload_0
    //   212: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   217: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   222: ifeq -> 2953
    //   225: iload #13
    //   227: goto -> 674
    //   230: aload_0
    //   231: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   236: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   241: ifeq -> 596
    //   244: aload #29
    //   246: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   256: ifeq -> 596
    //   259: aload #29
    //   261: <illegal opcode> JNT : ()Lnet/minecraft/class_2754;
    //   266: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   271: ifeq -> 596
    //   274: aload #29
    //   276: <illegal opcode> JNT : ()Lnet/minecraft/class_2754;
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   286: <illegal opcode> JNT : ()Lnet/minecraft/class_2350$class_2351;
    //   291: if_acmpeq -> 596
    //   294: iload #31
    //   296: iflt -> 596
    //   299: iload #31
    //   301: bipush #60
    //   303: if_icmpgt -> 596
    //   306: iload #30
    //   308: iload #31
    //   310: iload #32
    //   312: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   317: checkcast net/minecraft/class_2338
    //   320: astore #33
    //   322: iconst_1
    //   323: istore #34
    //   325: <illegal opcode> JNT : ()[Lnet/minecraft/class_2350;
    //   330: checkcast [Lnet/minecraft/class_2350;
    //   333: astore #35
    //   335: aload #35
    //   337: arraylength
    //   338: istore #36
    //   340: iconst_0
    //   341: istore #37
    //   343: goto -> 1034
    //   346: iadd
    //   347: aload_0
    //   348: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   353: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   358: ifeq -> 174
    //   361: iload #18
    //   363: goto -> 2676
    //   366: ldc_w 802099854
    //   369: dup
    //   370: ishr
    //   371: ldc_w -1263514168
    //   374: ixor
    //   375: istore #39
    //   377: goto -> 1335
    //   380: iinc #9, 1
    //   383: goto -> 3628
    //   386: aload_0
    //   387: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   392: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   397: ifeq -> 2186
    //   400: aload #29
    //   402: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   407: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   412: ifeq -> 2186
    //   415: iload #30
    //   417: iload #31
    //   419: iload #32
    //   421: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   426: checkcast net/minecraft/class_2338
    //   429: astore #33
    //   431: aload_0
    //   432: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   437: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   442: aload #33
    //   444: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   449: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   454: astore #34
    //   456: aload #34
    //   458: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   463: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   468: ifeq -> 2084
    //   471: goto -> 2186
    //   474: aload_0
    //   475: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   480: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   485: ifeq -> 2213
    //   488: iload #19
    //   490: ifne -> 2213
    //   493: aload #29
    //   495: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   500: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   505: ifeq -> 2554
    //   508: iinc #13, 1
    //   511: goto -> 2213
    //   514: iconst_0
    //   515: goto -> 3471
    //   518: aload_0
    //   519: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   524: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   529: ifeq -> 1696
    //   532: aload #29
    //   534: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   539: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   544: ifeq -> 1696
    //   547: aload #29
    //   549: <illegal opcode> JNT : ()Lnet/minecraft/class_2758;
    //   554: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   559: ifeq -> 1696
    //   562: aload #29
    //   564: <illegal opcode> JNT : ()Lnet/minecraft/class_2758;
    //   569: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   574: checkcast java/lang/Integer
    //   577: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   582: istore #33
    //   584: iload #33
    //   586: iconst_5
    //   587: if_icmpne -> 2180
    //   590: iinc #17, 1
    //   593: goto -> 1696
    //   596: ldc_w 700498698
    //   599: ldc_w 90408081
    //   602: ishl
    //   603: ldc_w 2121449939
    //   606: ixor
    //   607: istore #39
    //   609: goto -> 2568
    //   612: iinc #27, 1
    //   615: goto -> 3
    //   618: iinc #11, 1
    //   621: goto -> 194
    //   624: ldc_w 1418245521
    //   627: dup
    //   628: imul
    //   629: ldc_w 740942490
    //   632: ior
    //   633: ldc_w -63314977
    //   636: iand
    //   637: istore #39
    //   639: goto -> 2973
    //   642: ldc_w 1249234199
    //   645: ldc_w -1589729111
    //   648: ior
    //   649: ldc_w 440171186
    //   652: ixor
    //   653: istore #39
    //   655: goto -> 1639
    //   658: aload #34
    //   660: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   665: ifeq -> 2106
    //   668: iinc #16, 1
    //   671: goto -> 2106
    //   674: ldc_w -1488059558
    //   677: dup
    //   678: iand
    //   679: ldc_w 143809617
    //   682: ior
    //   683: ldc_w 965959283
    //   686: iand
    //   687: istore #39
    //   689: goto -> 2777
    //   692: ldc_w -994260880
    //   695: dup
    //   696: ldc_w -1400505514
    //   699: ixor
    //   700: iushr
    //   701: ldc_w -791409582
    //   704: ixor
    //   705: istore #39
    //   707: goto -> 1165
    //   710: ldc_w -826717560
    //   713: ldc_w 2007546925
    //   716: ldc_w -886927775
    //   719: ior
    //   720: ixor
    //   721: ldc_w -1377348061
    //   724: ixor
    //   725: istore #39
    //   727: goto -> 2015
    //   730: iload #39
    //   732: ldc_w 157300809
    //   735: iadd
    //   736: ldc_w 1203772084
    //   739: isub
    //   740: ldc_w 2025846783
    //   743: isub
    //   744: ldc_w 1655066311
    //   747: ixor
    //   748: ldc_w 1071180862
    //   751: ixor
    //   752: ldc_w 1694717092
    //   755: ixor
    //   756: lookupswitch default -> 514, -1010468203 -> 3433, -74638156 -> 1109, 119151934 -> 514, 277967851 -> 2416, 987329248 -> 2892, 1707880588 -> 103
    //   816: iadd
    //   817: aload_0
    //   818: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   823: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   828: ifeq -> 1054
    //   831: iload #16
    //   833: goto -> 1880
    //   836: ldc_w -2087669541
    //   839: ldc_w 1533782933
    //   842: imul
    //   843: ldc_w 1828707993
    //   846: ixor
    //   847: istore #39
    //   849: goto -> 1509
    //   852: iload #28
    //   854: bipush #16
    //   856: if_icmpge -> 3437
    //   859: aload #24
    //   861: iload #26
    //   863: iload #27
    //   865: iload #28
    //   867: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_2680;
    //   872: astore #29
    //   874: iload #5
    //   876: iload #26
    //   878: iadd
    //   879: istore #30
    //   881: iload #25
    //   883: iload #27
    //   885: iadd
    //   886: istore #31
    //   888: iload #6
    //   890: iload #28
    //   892: iadd
    //   893: istore #32
    //   895: aload_0
    //   896: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   901: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   906: ifeq -> 3239
    //   909: aload #29
    //   911: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   916: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   921: ifeq -> 3239
    //   924: aload #29
    //   926: <illegal opcode> JNT : ()Lnet/minecraft/class_2758;
    //   931: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   936: ifeq -> 3239
    //   939: aload #29
    //   941: <illegal opcode> JNT : ()Lnet/minecraft/class_2758;
    //   946: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   951: checkcast java/lang/Integer
    //   954: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   959: istore #33
    //   961: iload #30
    //   963: iload #31
    //   965: iconst_1
    //   966: iadd
    //   967: iload #32
    //   969: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   974: checkcast net/minecraft/class_2338
    //   977: astore #34
    //   979: aload_0
    //   980: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   985: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   990: aload #34
    //   992: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   997: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   1002: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1007: istore #35
    //   1009: iload #33
    //   1011: bipush #25
    //   1013: if_icmpeq -> 366
    //   1016: iload #35
    //   1018: ifne -> 2532
    //   1021: goto -> 366
    //   1024: iconst_0
    //   1025: goto -> 674
    //   1028: iinc #10, 1
    //   1031: goto -> 3628
    //   1034: ldc_w 1925687494
    //   1037: ldc_w -186007574
    //   1040: isub
    //   1041: ldc_w 1308919599
    //   1044: ior
    //   1045: ldc_w 1579652975
    //   1048: iand
    //   1049: istore #39
    //   1051: goto -> 2126
    //   1054: ldc_w -113834067
    //   1057: ldc_w -394915944
    //   1060: isub
    //   1061: ldc_w 2101810097
    //   1064: ixor
    //   1065: istore #39
    //   1067: goto -> 1165
    //   1070: iload #27
    //   1072: bipush #16
    //   1074: if_icmpge -> 2730
    //   1077: iconst_0
    //   1078: istore #28
    //   1080: goto -> 2937
    //   1083: iinc #26, 1
    //   1086: goto -> 90
    //   1089: ldc_w -1152418045
    //   1092: ldc_w -852564006
    //   1095: iadd
    //   1096: ldc_w 345080106
    //   1099: ior
    //   1100: ldc_w 1456582971
    //   1103: iand
    //   1104: istore #39
    //   1106: goto -> 730
    //   1109: iload #19
    //   1111: ifeq -> 3291
    //   1114: iload #20
    //   1116: ifeq -> 1089
    //   1119: iinc #14, 1
    //   1122: goto -> 3291
    //   1125: ldc_w 1918540562
    //   1128: dup
    //   1129: ldc_w -1751999867
    //   1132: iushr
    //   1133: ishl
    //   1134: ldc_w 1758772059
    //   1137: ior
    //   1138: ldc_w 2046099455
    //   1141: iand
    //   1142: istore #39
    //   1144: goto -> 2015
    //   1147: ldc_w 1931069425
    //   1150: dup
    //   1151: isub
    //   1152: ldc_w -1419335848
    //   1155: ior
    //   1156: ldc_w -67637286
    //   1159: iand
    //   1160: istore #39
    //   1162: goto -> 2777
    //   1165: iload #39
    //   1167: ldc_w 2063918739
    //   1170: ixor
    //   1171: ldc_w 1323329557
    //   1174: isub
    //   1175: ldc_w 1320040663
    //   1178: isub
    //   1179: ldc_w 1094435796
    //   1182: isub
    //   1183: ldc_w 1249273765
    //   1186: iadd
    //   1187: ldc_w 774602549
    //   1190: ixor
    //   1191: lookupswitch default -> 114, -1516702513 -> 2690, -1408995543 -> 118, -1118256439 -> 25, -1088731840 -> 1996, -1072874107 -> 1296, -325026294 -> 114, 315876581 -> 3453, 328810882 -> 3358, 536361763 -> 21, 744309169 -> 1024, 977626096 -> 2209, 1205278981 -> 1404
    //   1296: aload_0
    //   1297: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1302: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1307: ifeq -> 692
    //   1310: iload #10
    //   1312: goto -> 3255
    //   1315: iinc #23, 1
    //   1318: goto -> 3223
    //   1321: iadd
    //   1322: istore #24
    //   1324: iload #24
    //   1326: iload #23
    //   1328: ifle -> 3287
    //   1331: iconst_1
    //   1332: goto -> 2766
    //   1335: iload #39
    //   1337: ldc_w 2094558233
    //   1340: iadd
    //   1341: ldc_w 1248959972
    //   1344: ixor
    //   1345: ldc_w 924122928
    //   1348: isub
    //   1349: ldc_w 1457512520
    //   1352: iadd
    //   1353: ldc_w 1412369100
    //   1356: iadd
    //   1357: ldc_w 99860351
    //   1360: isub
    //   1361: lookupswitch default -> 3315, -369168562 -> 3315, 1134166976 -> 380, 1185170006 -> 1028, 1569225636 -> 3642
    //   1404: iconst_0
    //   1405: goto -> 1980
    //   1408: aload #29
    //   1410: <illegal opcode> JNT : ()Lnet/minecraft/class_2754;
    //   1415: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1420: ifeq -> 2213
    //   1423: aload #29
    //   1425: <illegal opcode> JNT : ()Lnet/minecraft/class_2754;
    //   1430: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   1435: checkcast net/minecraft/class_2350
    //   1438: astore #33
    //   1440: iload #30
    //   1442: iload #31
    //   1444: iload #32
    //   1446: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1451: checkcast net/minecraft/class_2338
    //   1454: aload #33
    //   1456: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2350;
    //   1461: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   1466: astore #34
    //   1468: aload_0
    //   1469: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1474: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   1479: aload #34
    //   1481: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   1486: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   1491: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1496: istore #35
    //   1498: iload #35
    //   1500: ifeq -> 1568
    //   1503: iinc #14, 1
    //   1506: goto -> 2213
    //   1509: iload #39
    //   1511: ldc_w 1242140193
    //   1514: iadd
    //   1515: ldc_w 508912756
    //   1518: iadd
    //   1519: ldc_w 1805358511
    //   1522: ixor
    //   1523: ldc_w 419791493
    //   1526: ixor
    //   1527: ldc_w 2134443242
    //   1530: ixor
    //   1531: ldc_w 69178430
    //   1534: isub
    //   1535: lookupswitch default -> 618, -1150036221 -> 658, -256100859 -> 618, -187709701 -> 1636
    //   1568: iinc #13, 1
    //   1571: goto -> 2213
    //   1574: ldc_w 1069546168
    //   1577: ldc_w 1680425052
    //   1580: ishl
    //   1581: ldc_w -535053099
    //   1584: ixor
    //   1585: istore #39
    //   1587: goto -> 2777
    //   1590: ldc_w -1225145658
    //   1593: ldc_w -843825694
    //   1596: ldc_w -567814787
    //   1599: ishl
    //   1600: ixor
    //   1601: ldc_w 680001592
    //   1604: ior
    //   1605: ldc_w 965488701
    //   1608: iand
    //   1609: istore #39
    //   1611: goto -> 2973
    //   1614: iadd
    //   1615: istore #23
    //   1617: aload_0
    //   1618: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1623: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1628: ifeq -> 1912
    //   1631: iload #7
    //   1633: goto -> 3686
    //   1636: goto -> 2186
    //   1639: iload #39
    //   1641: ldc_w 1211580887
    //   1644: isub
    //   1645: ldc_w 268098601
    //   1648: isub
    //   1649: ldc_w 279758651
    //   1652: isub
    //   1653: ldc_w 1194706566
    //   1656: ixor
    //   1657: ldc_w 1203200014
    //   1660: ixor
    //   1661: ldc_w 690667333
    //   1664: iadd
    //   1665: lookupswitch default -> 128, -1307519329 -> 128, 1567796037 -> 1315
    //   1692: iconst_0
    //   1693: goto -> 3513
    //   1696: ldc_w -2122405903
    //   1699: ldc_w 959387815
    //   1702: iadd
    //   1703: ldc_w -530699486
    //   1706: ior
    //   1707: ldc_w -327238658
    //   1710: iand
    //   1711: istore #39
    //   1713: goto -> 2568
    //   1716: iadd
    //   1717: aload_0
    //   1718: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1723: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1728: ifeq -> 3415
    //   1731: iload #11
    //   1733: goto -> 1574
    //   1736: aload_0
    //   1737: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1742: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1747: ifeq -> 3628
    //   1750: aload #29
    //   1752: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   1757: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1762: ifeq -> 3628
    //   1765: aload #29
    //   1767: <illegal opcode> JNT : ()Lnet/minecraft/class_2758;
    //   1772: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1777: ifeq -> 3628
    //   1780: aload #29
    //   1782: <illegal opcode> JNT : ()Lnet/minecraft/class_2758;
    //   1787: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   1792: checkcast java/lang/Integer
    //   1795: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1800: istore #33
    //   1802: iload #30
    //   1804: iload #31
    //   1806: iconst_1
    //   1807: isub
    //   1808: iload #32
    //   1810: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1815: checkcast net/minecraft/class_2338
    //   1818: astore #34
    //   1820: aload_0
    //   1821: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1826: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   1831: aload #34
    //   1833: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   1838: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1843: istore #35
    //   1845: iload #33
    //   1847: bipush #25
    //   1849: if_icmpeq -> 2923
    //   1852: iload #35
    //   1854: ifne -> 2227
    //   1857: goto -> 2923
    //   1860: ldc_w 265609720
    //   1863: ldc_w -1572359629
    //   1866: imul
    //   1867: ldc_w 461379871
    //   1870: ior
    //   1871: ldc_w -1686069441
    //   1874: iand
    //   1875: istore #39
    //   1877: goto -> 2568
    //   1880: ldc_w -561098397
    //   1883: ldc_w 1514742981
    //   1886: ior
    //   1887: ldc_w -93419086
    //   1890: ixor
    //   1891: istore #39
    //   1893: goto -> 2777
    //   1896: ldc_w 1871710725
    //   1899: ldc_w -208709078
    //   1902: isub
    //   1903: ldc_w -1054668679
    //   1906: ixor
    //   1907: istore #39
    //   1909: goto -> 1165
    //   1912: ldc_w -364396431
    //   1915: ldc_w -1613932284
    //   1918: ishr
    //   1919: ldc_w 1283201845
    //   1922: ixor
    //   1923: istore #39
    //   1925: goto -> 730
    //   1928: iload #39
    //   1930: ldc_w 784937071
    //   1933: isub
    //   1934: ldc_w 1313190798
    //   1937: isub
    //   1938: ldc_w 197289975
    //   1941: isub
    //   1942: ldc_w 365287993
    //   1945: isub
    //   1946: ldc_w 8399165
    //   1949: iadd
    //   1950: ldc_w 88424353
    //   1953: iadd
    //   1954: lookupswitch default -> 1083, 333739432 -> 1083, 507882297 -> 1070
    //   1980: ldc_w 1441151041
    //   1983: ldc_w -1551829785
    //   1986: iushr
    //   1987: ldc_w -670369020
    //   1990: ixor
    //   1991: istore #39
    //   1993: goto -> 2777
    //   1996: aload_0
    //   1997: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2002: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2007: ifeq -> 2746
    //   2010: iload #9
    //   2012: goto -> 1147
    //   2015: iload #39
    //   2017: ldc_w 189056128
    //   2020: iadd
    //   2021: ldc_w 1905388452
    //   2024: iadd
    //   2025: ldc_w 193952696
    //   2028: ixor
    //   2029: ldc_w 404888489
    //   2032: ixor
    //   2033: ldc_w 483233224
    //   2036: ixor
    //   2037: ldc_w 941919959
    //   2040: iadd
    //   2041: lookupswitch default -> 2249, -759098911 -> 2249, 854594941 -> 3588, 1322274314 -> 3321, 1466369232 -> 2243
    //   2084: ldc_w -861653654
    //   2087: dup
    //   2088: ldc_w -1119892977
    //   2091: isub
    //   2092: ixor
    //   2093: ldc_w 421898894
    //   2096: ior
    //   2097: ldc_w 1026408175
    //   2100: iand
    //   2101: istore #39
    //   2103: goto -> 2015
    //   2106: ldc_w 2103987194
    //   2109: ldc_w 1019684176
    //   2112: isub
    //   2113: ldc_w 240257148
    //   2116: ior
    //   2117: ldc_w -1084810114
    //   2120: iand
    //   2121: istore #39
    //   2123: goto -> 2568
    //   2126: iload #39
    //   2128: ldc_w 993892364
    //   2131: ixor
    //   2132: ldc_w 1015920323
    //   2135: iadd
    //   2136: ldc_w 1742857910
    //   2139: isub
    //   2140: ldc_w 77558084
    //   2143: iadd
    //   2144: ldc_w 201543031
    //   2147: isub
    //   2148: ldc_w 1299606115
    //   2151: ixor
    //   2152: lookupswitch default -> 3668, 682950846 -> 3668, 2146859358 -> 3362
    //   2180: iinc #18, 1
    //   2183: goto -> 1696
    //   2186: ldc_w 1507518670
    //   2189: ldc_w -225969060
    //   2192: dup2
    //   2193: imul
    //   2194: imul
    //   2195: iushr
    //   2196: ldc_w 643859472
    //   2199: ior
    //   2200: ldc_w 645525008
    //   2203: iand
    //   2204: istore #39
    //   2206: goto -> 2568
    //   2209: iconst_0
    //   2210: goto -> 3255
    //   2213: ldc_w -187308751
    //   2216: dup
    //   2217: iand
    //   2218: ldc_w 1021685434
    //   2221: ixor
    //   2222: istore #39
    //   2224: goto -> 2568
    //   2227: ldc_w 1183575279
    //   2230: ldc_w -1180391579
    //   2233: ishr
    //   2234: ldc_w 337855643
    //   2237: ixor
    //   2238: istore #39
    //   2240: goto -> 1335
    //   2243: iinc #11, 1
    //   2246: goto -> 2186
    //   2249: aload #34
    //   2251: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2256: ifeq -> 3325
    //   2259: aload #29
    //   2261: <illegal opcode> JNT : ()Lnet/minecraft/class_2746;
    //   2266: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   2271: checkcast java/lang/Boolean
    //   2274: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2279: ifne -> 710
    //   2282: aload #29
    //   2284: <illegal opcode> JNT : ()Lnet/minecraft/class_2746;
    //   2289: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   2294: checkcast java/lang/Boolean
    //   2297: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2302: ifne -> 710
    //   2305: aload #29
    //   2307: <illegal opcode> JNT : ()Lnet/minecraft/class_2746;
    //   2312: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   2317: checkcast java/lang/Boolean
    //   2320: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2325: ifne -> 710
    //   2328: aload #29
    //   2330: <illegal opcode> JNT : ()Lnet/minecraft/class_2746;
    //   2335: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   2340: checkcast java/lang/Boolean
    //   2343: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2348: ifeq -> 1125
    //   2351: goto -> 710
    //   2354: ldc_w 746839720
    //   2357: ldc_w 1870507723
    //   2360: isub
    //   2361: ldc_w 507560146
    //   2364: ixor
    //   2365: istore #39
    //   2367: goto -> 2126
    //   2370: iadd
    //   2371: aload_0
    //   2372: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2377: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2382: ifeq -> 3024
    //   2385: iload #17
    //   2387: goto -> 70
    //   2390: iload #21
    //   2392: ifne -> 624
    //   2395: aload #24
    //   2397: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   2402: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   2407: ifeq -> 624
    //   2410: iconst_1
    //   2411: istore #21
    //   2413: goto -> 624
    //   2416: aload_0
    //   2417: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2422: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2427: ifeq -> 3592
    //   2430: iload #8
    //   2432: goto -> 3471
    //   2435: aload_2
    //   2436: <illegal opcode> JNT : (Ljava/lang/Object;)[Lnet/minecraft/class_2826;
    //   2441: checkcast [Lnet/minecraft/class_2826;
    //   2444: astore_3
    //   2445: aload_2
    //   2446: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2451: istore #4
    //   2453: aload_1
    //   2454: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2459: istore #5
    //   2461: aload_1
    //   2462: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2467: istore #6
    //   2469: iconst_0
    //   2470: istore #7
    //   2472: iconst_0
    //   2473: istore #8
    //   2475: iconst_0
    //   2476: istore #9
    //   2478: iconst_0
    //   2479: istore #10
    //   2481: iconst_0
    //   2482: istore #11
    //   2484: iconst_0
    //   2485: istore #12
    //   2487: iconst_0
    //   2488: istore #13
    //   2490: iconst_0
    //   2491: istore #14
    //   2493: iconst_0
    //   2494: istore #15
    //   2496: iconst_0
    //   2497: istore #16
    //   2499: iconst_0
    //   2500: istore #17
    //   2502: iconst_0
    //   2503: istore #18
    //   2505: aload_0
    //   2506: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2511: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2516: ifeq -> 1692
    //   2519: aload_0
    //   2520: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2525: ifeq -> 1692
    //   2528: iconst_1
    //   2529: goto -> 3513
    //   2532: ldc_w -967598712
    //   2535: ldc_w 1683828860
    //   2538: ishl
    //   2539: ldc_w -1457822014
    //   2542: ixor
    //   2543: istore #39
    //   2545: goto -> 1335
    //   2548: iinc #28, 1
    //   2551: goto -> 2937
    //   2554: ldc_w -1051896418
    //   2557: dup
    //   2558: ixor
    //   2559: ldc_w 1428410904
    //   2562: ixor
    //   2563: istore #39
    //   2565: goto -> 2568
    //   2568: iload #39
    //   2570: ldc_w 727655210
    //   2573: ixor
    //   2574: ldc_w 2108470147
    //   2577: ixor
    //   2578: ldc_w 1653305631
    //   2581: ixor
    //   2582: ldc_w 737056649
    //   2585: ixor
    //   2586: ldc_w 1816588752
    //   2589: isub
    //   2590: ldc_w 2136651720
    //   2593: isub
    //   2594: lookupswitch default -> 1736, -1737178776 -> 1408, -1326229005 -> 1736, -335244260 -> 3092, -61927852 -> 2548, 205992941 -> 230, 639881385 -> 518, 1313665175 -> 474, 1547596502 -> 386, 1595144847 -> 3044
    //   2676: ldc_w 963391011
    //   2679: dup
    //   2680: ishr
    //   2681: ldc_w -1925497838
    //   2684: ixor
    //   2685: istore #39
    //   2687: goto -> 2777
    //   2690: iconst_0
    //   2691: goto -> 1147
    //   2694: ldc_w 1236677083
    //   2697: ldc_w 356564594
    //   2700: ixor
    //   2701: ldc_w 255851659
    //   2704: ixor
    //   2705: istore #39
    //   2707: goto -> 2777
    //   2710: iadd
    //   2711: aload_0
    //   2712: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2717: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2722: ifeq -> 3269
    //   2725: iload #15
    //   2727: goto -> 1980
    //   2730: ldc_w 221598979
    //   2733: ldc_w -475118094
    //   2736: ishr
    //   2737: ldc_w -1397345862
    //   2740: ixor
    //   2741: istore #39
    //   2743: goto -> 1928
    //   2746: ldc_w 801191360
    //   2749: ldc_w -1899975632
    //   2752: ishl
    //   2753: ldc_w 1241739142
    //   2756: ior
    //   2757: ldc_w 1527476222
    //   2760: iand
    //   2761: istore #39
    //   2763: goto -> 1165
    //   2766: aload #22
    //   2768: <illegal opcode> JNT : (IZLjava/lang/Object;)Ljava/lang/Object;
    //   2773: checkcast vq
    //   2776: areturn
    //   2777: iload #39
    //   2779: ldc_w 787922996
    //   2782: iadd
    //   2783: ldc_w 667032466
    //   2786: isub
    //   2787: ldc_w 2137763759
    //   2790: ixor
    //   2791: ldc_w 140914945
    //   2794: ixor
    //   2795: ldc_w 1888339404
    //   2798: ixor
    //   2799: ldc_w 1577295185
    //   2802: iadd
    //   2803: lookupswitch default -> 3608, -1973774106 -> 346, -1790249240 -> 2710, -1204888472 -> 1321, -1149113865 -> 3608, -1093413018 -> 210, -732745667 -> 3648, -187784597 -> 1614, 320777705 -> 1716, 911811781 -> 2370, 1819626006 -> 816
    //   2892: iload #23
    //   2894: aload_3
    //   2895: arraylength
    //   2896: if_icmpge -> 3499
    //   2899: aload_3
    //   2900: iload #23
    //   2902: aaload
    //   2903: astore #24
    //   2905: aload #24
    //   2907: ifnull -> 3485
    //   2910: aload #24
    //   2912: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2917: ifeq -> 642
    //   2920: goto -> 3485
    //   2923: ldc_w 428412731
    //   2926: dup
    //   2927: isub
    //   2928: ldc_w 587849382
    //   2931: ixor
    //   2932: istore #39
    //   2934: goto -> 1335
    //   2937: ldc_w -427759187
    //   2940: ldc_w -1453322592
    //   2943: iushr
    //   2944: ldc_w -1637007416
    //   2947: ixor
    //   2948: istore #39
    //   2950: goto -> 3534
    //   2953: ldc_w -1128739038
    //   2956: ldc_w -1877953543
    //   2959: ldc_w -444451972
    //   2962: ishr
    //   2963: imul
    //   2964: ldc_w 993823518
    //   2967: ixor
    //   2968: istore #39
    //   2970: goto -> 1165
    //   2973: iload #39
    //   2975: ldc_w 461889576
    //   2978: iadd
    //   2979: ldc_w 2040769802
    //   2982: ixor
    //   2983: ldc_w 1371308699
    //   2986: ixor
    //   2987: ldc_w 1553378509
    //   2990: isub
    //   2991: ldc_w 1007803795
    //   2994: iadd
    //   2995: ldc_w 871897253
    //   2998: iadd
    //   2999: lookupswitch default -> 122, -1887168160 -> 2390, 324155069 -> 122
    //   3024: ldc_w -1480975764
    //   3027: ldc_w -750927827
    //   3030: ishr
    //   3031: ldc_w 1141065732
    //   3034: ior
    //   3035: ldc_w 1556307855
    //   3038: iand
    //   3039: istore #39
    //   3041: goto -> 1165
    //   3044: aload #29
    //   3046: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   3051: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   3056: ifne -> 1860
    //   3059: aload #29
    //   3061: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   3066: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   3071: ifne -> 1860
    //   3074: aload #29
    //   3076: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   3081: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   3086: ifeq -> 2213
    //   3089: goto -> 1860
    //   3092: aload_0
    //   3093: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   3098: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   3103: ifeq -> 2106
    //   3106: aload #29
    //   3108: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   3113: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   3118: ifeq -> 2106
    //   3121: aload #29
    //   3123: <illegal opcode> JNT : ()Lnet/minecraft/class_2758;
    //   3128: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   3133: ifeq -> 2106
    //   3136: iload #30
    //   3138: iload #31
    //   3140: iconst_1
    //   3141: iadd
    //   3142: iload #32
    //   3144: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   3149: checkcast net/minecraft/class_2338
    //   3152: astore #33
    //   3154: aload_0
    //   3155: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3160: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   3165: aload #33
    //   3167: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   3172: astore #34
    //   3174: aload #34
    //   3176: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   3181: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   3186: ifne -> 2106
    //   3189: aload #29
    //   3191: <illegal opcode> JNT : ()Lnet/minecraft/class_2758;
    //   3196: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   3201: checkcast java/lang/Integer
    //   3204: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   3209: istore #35
    //   3211: iload #35
    //   3213: iconst_1
    //   3214: if_icmpne -> 29
    //   3217: iinc #15, 1
    //   3220: goto -> 2106
    //   3223: ldc_w -543535592
    //   3226: ldc_w 1612606054
    //   3229: ishl
    //   3230: ldc_w 1599592743
    //   3233: ixor
    //   3234: istore #39
    //   3236: goto -> 730
    //   3239: ldc_w -760385017
    //   3242: ldc_w 820280769
    //   3245: ior
    //   3246: ldc_w 1911425651
    //   3249: ixor
    //   3250: istore #39
    //   3252: goto -> 2568
    //   3255: ldc_w -551945003
    //   3258: dup
    //   3259: iadd
    //   3260: ldc_w -727130810
    //   3263: ixor
    //   3264: istore #39
    //   3266: goto -> 2777
    //   3269: ldc_w -1412234985
    //   3272: dup
    //   3273: iand
    //   3274: ldc_w -2075884088
    //   3277: ior
    //   3278: ldc_w -2058035720
    //   3281: iand
    //   3282: istore #39
    //   3284: goto -> 1165
    //   3287: iconst_0
    //   3288: goto -> 2766
    //   3291: ldc_w 2109824518
    //   3294: ldc_w 76321074
    //   3297: ior
    //   3298: ldc_w -1648247018
    //   3301: ixor
    //   3302: istore #39
    //   3304: goto -> 730
    //   3307: ldc_w -182511216
    //   3310: istore #39
    //   3312: goto -> 2435
    //   3315: iinc #7, 1
    //   3318: goto -> 3239
    //   3321: iconst_1
    //   3322: goto -> 3345
    //   3325: ldc_w 194368370
    //   3328: ldc_w 136934923
    //   3331: ishr
    //   3332: ldc_w -1823824436
    //   3335: ior
    //   3336: ldc_w -1085280259
    //   3339: iand
    //   3340: istore #39
    //   3342: goto -> 2015
    //   3345: istore #35
    //   3347: iload #35
    //   3349: ifeq -> 836
    //   3352: iinc #12, 1
    //   3355: goto -> 194
    //   3358: iconst_0
    //   3359: goto -> 1574
    //   3362: iload #37
    //   3364: iload #36
    //   3366: if_icmpge -> 2354
    //   3369: aload #35
    //   3371: iload #37
    //   3373: aaload
    //   3374: astore #38
    //   3376: aload_0
    //   3377: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   3382: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   3387: aload #33
    //   3389: aload #38
    //   3391: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   3396: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   3401: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   3406: ifeq -> 168
    //   3409: iconst_0
    //   3410: istore #34
    //   3412: goto -> 2354
    //   3415: ldc_w 1935564936
    //   3418: dup
    //   3419: imul
    //   3420: ldc_w -1459579647
    //   3423: ior
    //   3424: ldc_w -274989731
    //   3427: iand
    //   3428: istore #39
    //   3430: goto -> 1165
    //   3433: iconst_0
    //   3434: goto -> 3686
    //   3437: ldc_w -531692408
    //   3440: ldc_w 412953963
    //   3443: isub
    //   3444: ldc_w -716605413
    //   3447: ixor
    //   3448: istore #39
    //   3450: goto -> 3534
    //   3453: iconst_0
    //   3454: goto -> 50
    //   3457: ldc_w -1035866479
    //   3460: dup
    //   3461: ixor
    //   3462: ldc_w -1438089608
    //   3465: ixor
    //   3466: istore #39
    //   3468: goto -> 1165
    //   3471: ldc_w 1471405345
    //   3474: dup
    //   3475: ixor
    //   3476: ldc_w -109127336
    //   3479: ixor
    //   3480: istore #39
    //   3482: goto -> 1165
    //   3485: ldc_w -842608717
    //   3488: dup
    //   3489: ishl
    //   3490: ldc_w -532926525
    //   3493: ixor
    //   3494: istore #39
    //   3496: goto -> 1639
    //   3499: ldc_w 706392441
    //   3502: dup
    //   3503: iushr
    //   3504: ldc_w 2064696646
    //   3507: ixor
    //   3508: istore #39
    //   3510: goto -> 730
    //   3513: istore #19
    //   3515: iconst_0
    //   3516: istore #20
    //   3518: iconst_0
    //   3519: istore #21
    //   3521: <illegal opcode> JNT : ()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
    //   3526: astore #22
    //   3528: iconst_0
    //   3529: istore #23
    //   3531: goto -> 3223
    //   3534: iload #39
    //   3536: ldc_w 1211997766
    //   3539: isub
    //   3540: ldc_w 1074637261
    //   3543: isub
    //   3544: ldc_w 244759469
    //   3547: isub
    //   3548: ldc_w 3124025
    //   3551: ixor
    //   3552: ldc_w 754941528
    //   3555: isub
    //   3556: ldc_w 1868323487
    //   3559: ixor
    //   3560: lookupswitch default -> 612, -629628453 -> 852, 543545528 -> 612
    //   3588: iconst_0
    //   3589: goto -> 3345
    //   3592: ldc_w -1154877373
    //   3595: ldc_w 1157582173
    //   3598: ishr
    //   3599: ldc_w 158874160
    //   3602: ixor
    //   3603: istore #39
    //   3605: goto -> 730
    //   3608: iadd
    //   3609: aload_0
    //   3610: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   3615: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   3620: ifeq -> 3457
    //   3623: iload #14
    //   3625: goto -> 50
    //   3628: ldc_w -1423334799
    //   3631: dup
    //   3632: iushr
    //   3633: ldc_w 1484144581
    //   3636: ixor
    //   3637: istore #39
    //   3639: goto -> 2568
    //   3642: iinc #8, 1
    //   3645: goto -> 3239
    //   3648: iadd
    //   3649: aload_0
    //   3650: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   3655: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   3660: ifeq -> 1896
    //   3663: iload #12
    //   3665: goto -> 2694
    //   3668: iload #34
    //   3670: ifeq -> 596
    //   3673: aload #22
    //   3675: aload #33
    //   3677: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   3682: pop
    //   3683: goto -> 596
    //   3686: ldc_w 739215987
    //   3689: ldc_w -177991239
    //   3692: ldc_w 1698940440
    //   3695: ior
    //   3696: iand
    //   3697: ldc_w 1585467651
    //   3700: ior
    //   3701: ldc_w -554107581
    //   3704: iand
    //   3705: istore #39
    //   3707: goto -> 1165
  }
  
  @bd
  public void jlm(wy paramwy) {
    // Byte code:
    //   0: goto -> 708
    //   3: return
    //   4: iload #12
    //   6: ldc_w 1830237780
    //   9: ixor
    //   10: ldc_w 1927767121
    //   13: iadd
    //   14: ldc_w 1291217645
    //   17: iadd
    //   18: ldc_w 983681495
    //   21: ixor
    //   22: ldc_w 296494845
    //   25: iadd
    //   26: ldc_w 654934012
    //   29: ixor
    //   30: lookupswitch default -> 870, -1551266434 -> 650, 709838252 -> 84, 1757329668 -> 870, 1901468370 -> 926
    //   72: iload #10
    //   74: iconst_1
    //   75: if_icmpgt -> 384
    //   78: iconst_m1
    //   79: istore #11
    //   81: goto -> 889
    //   84: iinc #11, 1
    //   87: goto -> 889
    //   90: ldc_w -775794577
    //   93: ldc_w -1386836720
    //   96: imul
    //   97: ldc_w 276004874
    //   100: ior
    //   101: ldc_w 1433912238
    //   104: iand
    //   105: istore #12
    //   107: goto -> 1053
    //   110: aload #5
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   117: ifeq -> 1036
    //   120: aload #5
    //   122: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   127: checkcast net/minecraft/class_2338
    //   130: astore #6
    //   132: aload_1
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   138: aload #6
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   145: i2d
    //   146: aload #6
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   153: i2d
    //   154: aload #6
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   161: i2d
    //   162: aload #6
    //   164: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   169: iconst_1
    //   170: iadd
    //   171: i2d
    //   172: aload #6
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   179: iconst_1
    //   180: iadd
    //   181: i2d
    //   182: aload #6
    //   184: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   189: iconst_1
    //   190: iadd
    //   191: i2d
    //   192: aload #4
    //   194: aload #4
    //   196: <illegal opcode> JNT : ()Ltt;
    //   201: iconst_0
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   207: goto -> 346
    //   210: ldc_w 1167916309
    //   213: dup
    //   214: dup2
    //   215: ishl
    //   216: ixor
    //   217: ishr
    //   218: ldc_w -444594880
    //   221: ior
    //   222: ldc_w -443427389
    //   225: iand
    //   226: istore #12
    //   228: goto -> 4
    //   231: ldc_w -2106463480
    //   234: ldc_w 915625304
    //   237: swap
    //   238: iand
    //   239: ldc_w 1816673554
    //   242: ior
    //   243: ldc_w 2102214450
    //   246: iand
    //   247: istore #12
    //   249: goto -> 4
    //   252: ldc_w 1986913737
    //   255: ldc_w -782784992
    //   258: imul
    //   259: ldc_w -340984307
    //   262: ixor
    //   263: istore #12
    //   265: goto -> 974
    //   268: iload #12
    //   270: ldc_w 977045852
    //   273: isub
    //   274: ldc_w 878700685
    //   277: iadd
    //   278: ldc_w 907029230
    //   281: iadd
    //   282: ldc_w 361919128
    //   285: ixor
    //   286: ldc_w 50822076
    //   289: ixor
    //   290: ldc_w 167940943
    //   293: iadd
    //   294: lookupswitch default -> 672, -1593908337 -> 360, 1643185959 -> 672, 2114090278 -> 856
    //   328: ldc_w -687040297
    //   331: dup
    //   332: ixor
    //   333: ldc_w -752738564
    //   336: ior
    //   337: ldc_w -72458244
    //   340: iand
    //   341: istore #12
    //   343: goto -> 4
    //   346: ldc_w 145465628
    //   349: dup
    //   350: isub
    //   351: ldc_w -1651235375
    //   354: ixor
    //   355: istore #12
    //   357: goto -> 736
    //   360: iconst_0
    //   361: istore #9
    //   363: iconst_m1
    //   364: istore #10
    //   366: goto -> 716
    //   369: aload_0
    //   370: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   375: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   380: ifnonnull -> 575
    //   383: return
    //   384: ldc_w -993335997
    //   387: ldc_w -358034993
    //   390: ishr
    //   391: ldc_w -316556320
    //   394: ixor
    //   395: istore #12
    //   397: goto -> 974
    //   400: ldc_w 1633795020
    //   403: ldc_w -143932336
    //   406: ldc_w -637124731
    //   409: iadd
    //   410: ishr
    //   411: ldc_w 275382625
    //   414: ixor
    //   415: istore #12
    //   417: goto -> 736
    //   420: iload #9
    //   422: iconst_3
    //   423: if_icmpge -> 252
    //   426: goto -> 400
    //   429: aload #5
    //   431: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   436: ifeq -> 90
    //   439: aload #5
    //   441: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   446: checkcast java/util/Map$Entry
    //   449: astore #6
    //   451: aload #6
    //   453: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   458: checkcast net/minecraft/class_1923
    //   461: astore #7
    //   463: aload #6
    //   465: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   470: checkcast java/lang/Integer
    //   473: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   478: istore #8
    //   480: iload #8
    //   482: iload_3
    //   483: if_icmpge -> 656
    //   486: goto -> 400
    //   489: aload_0
    //   490: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   495: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   500: ifne -> 1036
    //   503: iconst_0
    //   504: sipush #255
    //   507: sipush #255
    //   510: iload_2
    //   511: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   516: checkcast pw
    //   519: astore #4
    //   521: aload_0
    //   522: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   527: aload_0
    //   528: <illegal opcode> test : (Lzr;)Ljava/util/function/Predicate;
    //   533: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   538: pop
    //   539: aload_0
    //   540: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   545: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   550: astore #5
    //   552: goto -> 346
    //   555: ldc_w 1570976319
    //   558: ldc_w 737735132
    //   561: iand
    //   562: ldc_w 289923265
    //   565: ior
    //   566: ldc_w 928510717
    //   569: iand
    //   570: istore #12
    //   572: goto -> 268
    //   575: aload_0
    //   576: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   581: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   586: istore_2
    //   587: aload_0
    //   588: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   593: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   598: istore_3
    //   599: aload_0
    //   600: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   605: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   610: ifne -> 90
    //   613: sipush #255
    //   616: iconst_0
    //   617: iconst_0
    //   618: iload_2
    //   619: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   624: checkcast pw
    //   627: astore #4
    //   629: aload_0
    //   630: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentHashMap;
    //   635: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   640: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   645: astore #5
    //   647: goto -> 400
    //   650: iinc #10, 1
    //   653: goto -> 716
    //   656: ldc_w -553144169
    //   659: ldc_w -1274096135
    //   662: ior
    //   663: ldc_w -902255829
    //   666: ixor
    //   667: istore #12
    //   669: goto -> 268
    //   672: aload_0
    //   673: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   678: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   683: aload #7
    //   685: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   690: aload #7
    //   692: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   697: <illegal opcode> JNT : (Ljava/lang/Object;II)Z
    //   702: ifne -> 910
    //   705: goto -> 400
    //   708: ldc_w 1995080981
    //   711: istore #12
    //   713: goto -> 369
    //   716: ldc_w -1995519108
    //   719: dup
    //   720: dup_x1
    //   721: iadd
    //   722: ishr
    //   723: ldc_w -2146864057
    //   726: ior
    //   727: ldc_w -2103870337
    //   730: iand
    //   731: istore #12
    //   733: goto -> 974
    //   736: iload #12
    //   738: ldc_w 1030832942
    //   741: isub
    //   742: ldc_w 1699938781
    //   745: ixor
    //   746: ldc_w 2670843
    //   749: isub
    //   750: ldc_w 2054203499
    //   753: ixor
    //   754: ldc_w 1922282717
    //   757: ixor
    //   758: ldc_w 1214721717
    //   761: ixor
    //   762: lookupswitch default -> 110, -150548507 -> 429, 1171067008 -> 110
    //   788: aload_1
    //   789: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   794: aload #7
    //   796: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   801: i2d
    //   802: ldc2_w 63.0
    //   805: aload #7
    //   807: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   812: i2d
    //   813: aload #7
    //   815: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   820: bipush #16
    //   822: iadd
    //   823: i2d
    //   824: ldc2_w 63.1
    //   827: aload #7
    //   829: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   834: bipush #16
    //   836: iadd
    //   837: i2d
    //   838: aload #4
    //   840: aload #4
    //   842: <illegal opcode> JNT : ()Ltt;
    //   847: iconst_0
    //   848: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   853: goto -> 400
    //   856: aload_0
    //   857: aload #7
    //   859: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   864: ifeq -> 555
    //   867: goto -> 400
    //   870: iload #11
    //   872: iconst_1
    //   873: if_icmpgt -> 210
    //   876: iload #10
    //   878: ifne -> 328
    //   881: iload #11
    //   883: ifne -> 328
    //   886: goto -> 231
    //   889: ldc_w -1913570208
    //   892: dup
    //   893: dup2
    //   894: ixor
    //   895: iadd
    //   896: ishr
    //   897: ldc_w 693809338
    //   900: ior
    //   901: ldc_w 2077995707
    //   904: iand
    //   905: istore #12
    //   907: goto -> 4
    //   910: ldc_w 1510760114
    //   913: dup
    //   914: dup_x1
    //   915: isub
    //   916: ixor
    //   917: ldc_w 171545079
    //   920: ixor
    //   921: istore #12
    //   923: goto -> 268
    //   926: aload_0
    //   927: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   932: aload #7
    //   934: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   939: iload #10
    //   941: iadd
    //   942: aload #7
    //   944: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   949: iload #11
    //   951: iadd
    //   952: <illegal opcode> JNT : (II)Ljava/lang/Object;
    //   957: checkcast net/minecraft/class_1923
    //   960: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   965: ifeq -> 231
    //   968: iinc #9, 1
    //   971: goto -> 231
    //   974: iload #12
    //   976: ldc_w 1604701246
    //   979: iadd
    //   980: ldc_w 1416884827
    //   983: iadd
    //   984: ldc_w 509161816
    //   987: iadd
    //   988: ldc_w 1920032442
    //   991: ixor
    //   992: ldc_w 1749553458
    //   995: iadd
    //   996: ldc_w 928983451
    //   999: iadd
    //   1000: lookupswitch default -> 420, -1358300559 -> 788, -953913913 -> 72, 919058345 -> 420
    //   1036: ldc_w 965076514
    //   1039: ldc_w -866907226
    //   1042: swap
    //   1043: imul
    //   1044: ldc_w -1657316227
    //   1047: ixor
    //   1048: istore #12
    //   1050: goto -> 1053
    //   1053: iload #12
    //   1055: ldc_w 103759736
    //   1058: isub
    //   1059: ldc_w 1354245990
    //   1062: ixor
    //   1063: ldc_w 1032570863
    //   1066: iadd
    //   1067: ldc_w 1451743581
    //   1070: ixor
    //   1071: ldc_w 2113983423
    //   1074: iadd
    //   1075: ldc_w 2055260508
    //   1078: iadd
    //   1079: lookupswitch default -> 3, -948072135 -> 489, -494196754 -> 3
  }
  
  public boolean ryb() {
    // Byte code:
    //   0: goto -> 71
    //   3: ireturn
    //   4: iconst_0
    //   5: goto -> 3
    //   8: aload_0
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_634;
    //   19: ifnonnull -> 24
    //   22: iconst_0
    //   23: ireturn
    //   24: aload_0
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_634;
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   40: astore_1
    //   41: aload_1
    //   42: ifnull -> 4
    //   45: aload_1
    //   46: ldc_w 142479988
    //   49: ldc_w -243138968
    //   52: isub
    //   53: ldc_w 385618956
    //   56: ixor
    //   57: ldc_w 'khw'
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   65: checkcast java/lang/StringBuilder
    //   68: goto -> 92
    //   71: goto -> 8
    //   74: pop2
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   85: ifeq -> 4
    //   88: iconst_1
    //   89: goto -> 3
    //   92: swap
    //   93: ldc_w -1879135752
    //   96: dup
    //   97: dup
    //   98: iadd
    //   99: ior
    //   100: ldc_w -1610613774
    //   103: ixor
    //   104: dup2
    //   105: if_icmpge -> 74
    //   108: pop
    //   109: dup2
    //   110: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   115: iconst_5
    //   116: isub
    //   117: bipush #49
    //   119: isub
    //   120: bipush #70
    //   122: ixor
    //   123: bipush #55
    //   125: ixor
    //   126: bipush #49
    //   128: iadd
    //   129: i2c
    //   130: dup
    //   131: dup2_x2
    //   132: pop2
    //   133: dup2_x2
    //   134: dup2_x1
    //   135: pop2
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   141: pop
    //   142: ldc_w -431592528
    //   145: ldc_w -744049735
    //   148: ixor
    //   149: iconst_1
    //   150: ior
    //   151: ldc_w 135276247
    //   154: iand
    //   155: iadd
    //   156: swap
    //   157: goto -> 92
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1280
    //   3: iadd
    //   4: goto -> 616
    //   7: iconst_1
    //   8: goto -> 746
    //   11: bipush #56
    //   13: iadd
    //   14: goto -> 492
    //   17: iand
    //   18: goto -> 1248
    //   21: if_icmpge -> 185
    //   24: goto -> 1325
    //   27: dup
    //   28: goto -> 499
    //   31: ishl
    //   32: ior
    //   33: goto -> 636
    //   36: iadd
    //   37: goto -> 1019
    //   40: iadd
    //   41: goto -> 870
    //   44: isub
    //   45: goto -> 296
    //   48: aload_3
    //   49: iconst_4
    //   50: aaload
    //   51: checkcast java/lang/Integer
    //   54: invokevirtual intValue : ()I
    //   57: istore #10
    //   59: goto -> 395
    //   62: ior
    //   63: goto -> 365
    //   66: ior
    //   67: goto -> 280
    //   70: dup
    //   71: ldc 65535
    //   73: goto -> 419
    //   76: ldc 64512
    //   78: goto -> 649
    //   81: iadd
    //   82: goto -> 274
    //   85: ldc_w 601807783
    //   88: goto -> 1025
    //   91: ldc_w 752813838
    //   94: goto -> 391
    //   97: ior
    //   98: goto -> 335
    //   101: iadd
    //   102: goto -> 530
    //   105: dup
    //   106: dup2_x2
    //   107: pop2
    //   108: dup2_x2
    //   109: dup2_x1
    //   110: pop2
    //   111: invokevirtual setCharAt : (IC)V
    //   114: goto -> 916
    //   117: sipush #149
    //   120: goto -> 1350
    //   123: bipush #76
    //   125: goto -> 935
    //   128: ishl
    //   129: ior
    //   130: goto -> 1229
    //   133: ldc_w 562266726
    //   136: goto -> 258
    //   139: swap
    //   140: bipush #9
    //   142: ishl
    //   143: goto -> 66
    //   146: dup2
    //   147: goto -> 300
    //   150: ldc_w 752813838
    //   153: goto -> 1165
    //   156: isub
    //   157: goto -> 610
    //   160: ldc_w 398302412
    //   163: goto -> 156
    //   166: iadd
    //   167: goto -> 326
    //   170: iadd
    //   171: goto -> 150
    //   174: dup
    //   175: ifnonnull -> 693
    //   178: goto -> 602
    //   181: ishl
    //   182: goto -> 793
    //   185: pop2
    //   186: invokevirtual toString : ()Ljava/lang/String;
    //   189: astore #5
    //   191: aload_3
    //   192: iconst_2
    //   193: aaload
    //   194: checkcast java/lang/String
    //   197: new java/lang/StringBuilder
    //   200: dup
    //   201: dup2_x1
    //   202: pop2
    //   203: invokespecial <init> : (Ljava/lang/String;)V
    //   206: ldc_w 54199124
    //   209: goto -> 27
    //   212: bipush #13
    //   214: goto -> 320
    //   217: aload_0
    //   218: aload #7
    //   220: aload #6
    //   222: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   225: goto -> 693
    //   228: iand
    //   229: goto -> 1303
    //   232: ldc_w 762821197
    //   235: goto -> 347
    //   238: isub
    //   239: goto -> 441
    //   242: dup
    //   243: dup2_x2
    //   244: pop2
    //   245: dup2_x2
    //   246: dup2_x1
    //   247: pop2
    //   248: invokevirtual setCharAt : (IC)V
    //   251: goto -> 1380
    //   254: isub
    //   255: goto -> 850
    //   258: isub
    //   259: goto -> 85
    //   262: iand
    //   263: bipush #14
    //   265: goto -> 886
    //   268: ldc_w 1340380416
    //   271: goto -> 36
    //   274: ldc_w 512274226
    //   277: goto -> 3
    //   280: sipush #146
    //   283: goto -> 331
    //   286: iconst_4
    //   287: goto -> 1142
    //   290: ldc_w -937164629
    //   293: goto -> 17
    //   296: iconst_0
    //   297: goto -> 763
    //   300: if_icmpge -> 1360
    //   303: goto -> 357
    //   306: isub
    //   307: goto -> 590
    //   310: ldc_w 398302412
    //   313: goto -> 1149
    //   316: pop
    //   317: goto -> 896
    //   320: ishr
    //   321: swap
    //   322: iconst_3
    //   323: goto -> 1084
    //   326: bipush #34
    //   328: goto -> 713
    //   331: isub
    //   332: goto -> 341
    //   335: ldc_w 926942786
    //   338: goto -> 598
    //   341: sipush #189
    //   344: goto -> 238
    //   347: iadd
    //   348: goto -> 133
    //   351: ldc_w 20880651
    //   354: goto -> 514
    //   357: pop
    //   358: goto -> 642
    //   361: ixor
    //   362: goto -> 575
    //   365: dup
    //   366: goto -> 1320
    //   369: aload_0
    //   370: aload #7
    //   372: aload #5
    //   374: aload #6
    //   376: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   379: goto -> 693
    //   382: bipush #11
    //   384: goto -> 1197
    //   387: iadd
    //   388: goto -> 1274
    //   391: isub
    //   392: goto -> 435
    //   395: getstatic zr.ewb : [Ljava/lang/invoke/MethodHandle;
    //   398: iload #10
    //   400: goto -> 771
    //   403: iadd
    //   404: goto -> 351
    //   407: goto -> 1388
    //   410: iand
    //   411: goto -> 382
    //   414: iand
    //   415: iconst_1
    //   416: goto -> 568
    //   419: iand
    //   420: iconst_0
    //   421: goto -> 1313
    //   424: bipush #106
    //   426: goto -> 460
    //   429: ldc_w 255118338
    //   432: goto -> 673
    //   435: ldc_w 2142327179
    //   438: goto -> 1294
    //   441: bipush #86
    //   443: goto -> 254
    //   446: ldc_w 601807783
    //   449: goto -> 170
    //   452: iand
    //   453: goto -> 750
    //   456: pop
    //   457: goto -> 548
    //   460: ixor
    //   461: goto -> 524
    //   464: aload_0
    //   465: aload #7
    //   467: aload #5
    //   469: aload #6
    //   471: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   474: goto -> 693
    //   477: ldc_w -1505322424
    //   480: goto -> 1287
    //   483: ishl
    //   484: ior
    //   485: goto -> 662
    //   488: dup
    //   489: goto -> 1130
    //   492: sipush #250
    //   495: ixor
    //   496: goto -> 1190
    //   499: imul
    //   500: goto -> 1161
    //   503: dup2_x2
    //   504: pop2
    //   505: dup2_x2
    //   506: dup2_x1
    //   507: pop2
    //   508: invokevirtual setCharAt : (IC)V
    //   511: goto -> 456
    //   514: ixor
    //   515: goto -> 160
    //   518: ldc_w 1441303218
    //   521: goto -> 40
    //   524: sipush #229
    //   527: goto -> 924
    //   530: iconst_0
    //   531: goto -> 97
    //   534: ldc_w 562266726
    //   537: goto -> 1138
    //   540: iadd
    //   541: goto -> 534
    //   544: iadd
    //   545: goto -> 829
    //   548: ldc_w 937906060
    //   551: goto -> 1207
    //   554: iadd
    //   555: goto -> 883
    //   558: bipush #57
    //   560: isub
    //   561: goto -> 910
    //   564: dup2
    //   565: goto -> 21
    //   568: ishr
    //   569: swap
    //   570: bipush #15
    //   572: goto -> 128
    //   575: ldc_w 1340380416
    //   578: goto -> 403
    //   581: dup2
    //   582: goto -> 1329
    //   585: ldc 65520
    //   587: goto -> 825
    //   590: dup
    //   591: goto -> 1399
    //   594: isub
    //   595: goto -> 657
    //   598: iand
    //   599: goto -> 735
    //   602: pop
    //   603: goto -> 987
    //   606: iadd
    //   607: goto -> 727
    //   610: ldc_w 762821197
    //   613: goto -> 540
    //   616: ldc_w 526942997
    //   619: goto -> 653
    //   622: iadd
    //   623: goto -> 1405
    //   626: astore_0
    //   627: new java/lang/invoke/MutableCallSite
    //   630: dup
    //   631: aload_0
    //   632: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   635: areturn
    //   636: dup
    //   637: ldc 65532
    //   639: goto -> 1178
    //   642: dup2
    //   643: invokevirtual charAt : (I)C
    //   646: goto -> 11
    //   649: iand
    //   650: goto -> 758
    //   653: isub
    //   654: goto -> 721
    //   657: swap
    //   658: aastore
    //   659: goto -> 797
    //   662: dup
    //   663: ldc_w 49152
    //   666: goto -> 262
    //   669: aaload
    //   670: goto -> 174
    //   673: iand
    //   674: goto -> 1388
    //   677: ldc_w 335749137
    //   680: goto -> 452
    //   683: goto -> 1248
    //   686: ldc_w 18882849
    //   689: iand
    //   690: goto -> 554
    //   693: dup
    //   694: getstatic zr.ewb : [Ljava/lang/invoke/MethodHandle;
    //   697: swap
    //   698: iload #10
    //   700: goto -> 1242
    //   703: iand
    //   704: bipush #7
    //   706: goto -> 1119
    //   709: ishl
    //   710: goto -> 920
    //   713: isub
    //   714: goto -> 1259
    //   717: iadd
    //   718: goto -> 864
    //   721: ldc_w 1083322738
    //   724: goto -> 717
    //   727: iconst_0
    //   728: goto -> 1109
    //   731: ixor
    //   732: goto -> 310
    //   735: swap
    //   736: dup
    //   737: invokevirtual length : ()I
    //   740: swap
    //   741: dup_x2
    //   742: pop
    //   743: goto -> 146
    //   746: ixor
    //   747: goto -> 892
    //   750: iadd
    //   751: goto -> 407
    //   754: isub
    //   755: goto -> 1035
    //   758: bipush #10
    //   760: goto -> 1263
    //   763: ior
    //   764: goto -> 290
    //   767: ishl
    //   768: goto -> 1126
    //   771: ldc_w 43041127
    //   774: goto -> 860
    //   777: ior
    //   778: goto -> 1113
    //   781: bipush #7
    //   783: ishr
    //   784: goto -> 139
    //   787: bipush #12
    //   789: ixor
    //   790: goto -> 70
    //   793: ior
    //   794: goto -> 424
    //   797: aload_2
    //   798: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   801: goto -> 626
    //   804: dup2
    //   805: invokevirtual charAt : (I)C
    //   808: goto -> 1183
    //   811: i2c
    //   812: goto -> 1157
    //   815: sipush #133
    //   818: goto -> 306
    //   821: isub
    //   822: goto -> 1236
    //   825: iand
    //   826: goto -> 286
    //   829: ldc_w 1330757634
    //   832: goto -> 754
    //   835: new java/lang/UnsupportedOperationException
    //   838: dup
    //   839: ldc_w 'Unsupported handle type!'
    //   842: invokespecial <init> : (Ljava/lang/String;)V
    //   845: athrow
    //   846: ishl
    //   847: goto -> 777
    //   850: dup
    //   851: goto -> 585
    //   854: ldc_w 738622172
    //   857: goto -> 978
    //   860: iadd
    //   861: goto -> 854
    //   864: ldc_w 1414849034
    //   867: goto -> 544
    //   870: ldc_w 817420365
    //   873: goto -> 1088
    //   876: ishr
    //   877: swap
    //   878: bipush #14
    //   880: goto -> 1169
    //   883: goto -> 735
    //   886: ishr
    //   887: swap
    //   888: iconst_2
    //   889: goto -> 31
    //   892: iadd
    //   893: goto -> 683
    //   896: dup2
    //   897: invokevirtual charAt : (I)C
    //   900: goto -> 1203
    //   903: ishr
    //   904: swap
    //   905: bipush #14
    //   907: goto -> 181
    //   910: dup
    //   911: ldc 65534
    //   913: goto -> 414
    //   916: pop
    //   917: goto -> 1307
    //   920: ior
    //   921: goto -> 811
    //   924: ixor
    //   925: goto -> 1217
    //   928: ldc_w 65408
    //   931: iand
    //   932: goto -> 781
    //   935: isub
    //   936: goto -> 1223
    //   939: pop2
    //   940: invokevirtual toString : ()Ljava/lang/String;
    //   943: ldc zr
    //   945: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   948: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   951: astore #6
    //   953: aload_3
    //   954: iconst_3
    //   955: aaload
    //   956: checkcast java/lang/String
    //   959: new java/lang/StringBuilder
    //   962: dup
    //   963: dup2_x1
    //   964: pop2
    //   965: invokespecial <init> : (Ljava/lang/String;)V
    //   968: ldc_w 1679287510
    //   971: goto -> 1213
    //   974: ior
    //   975: goto -> 429
    //   978: ixor
    //   979: goto -> 268
    //   982: iconst_1
    //   983: ior
    //   984: goto -> 686
    //   987: aload_3
    //   988: iconst_0
    //   989: aaload
    //   990: checkcast java/lang/Integer
    //   993: invokevirtual intValue : ()I
    //   996: istore #4
    //   998: aload_3
    //   999: iconst_1
    //   1000: aaload
    //   1001: checkcast java/lang/String
    //   1004: new java/lang/StringBuilder
    //   1007: dup
    //   1008: dup2_x1
    //   1009: pop2
    //   1010: invokespecial <init> : (Ljava/lang/String;)V
    //   1013: ldc_w 1817946978
    //   1016: goto -> 1103
    //   1019: ldc_w 20880651
    //   1022: goto -> 731
    //   1025: iadd
    //   1026: goto -> 91
    //   1029: ldc_w 850199228
    //   1032: goto -> 387
    //   1035: lookupswitch default -> 835, 213540359 -> 369, 229431459 -> 217, 703604809 -> 464, 772028536 -> 369, 896495630 -> 1335
    //   1084: ishl
    //   1085: goto -> 62
    //   1088: ixor
    //   1089: goto -> 1029
    //   1092: ldc_w 738622172
    //   1095: goto -> 361
    //   1098: ldc 63488
    //   1100: goto -> 410
    //   1103: ldc_w 1419293714
    //   1106: goto -> 44
    //   1109: ior
    //   1110: goto -> 677
    //   1113: sipush #250
    //   1116: goto -> 622
    //   1119: ishr
    //   1120: swap
    //   1121: bipush #9
    //   1123: goto -> 1298
    //   1126: ior
    //   1127: goto -> 1384
    //   1130: isub
    //   1131: goto -> 7
    //   1134: iand
    //   1135: goto -> 212
    //   1138: isub
    //   1139: goto -> 446
    //   1142: ishr
    //   1143: swap
    //   1144: bipush #12
    //   1146: goto -> 846
    //   1149: isub
    //   1150: goto -> 232
    //   1153: ixor
    //   1154: goto -> 123
    //   1157: dup
    //   1158: goto -> 503
    //   1161: iconst_0
    //   1162: goto -> 974
    //   1165: isub
    //   1166: goto -> 1354
    //   1169: ishl
    //   1170: ior
    //   1171: goto -> 1283
    //   1174: i2c
    //   1175: goto -> 105
    //   1178: iand
    //   1179: iconst_2
    //   1180: goto -> 876
    //   1183: sipush #185
    //   1186: ixor
    //   1187: goto -> 815
    //   1190: sipush #168
    //   1193: iadd
    //   1194: goto -> 558
    //   1197: ishr
    //   1198: swap
    //   1199: iconst_5
    //   1200: goto -> 709
    //   1203: dup
    //   1204: goto -> 928
    //   1207: ldc_w 1259124707
    //   1210: goto -> 606
    //   1213: dup
    //   1214: goto -> 101
    //   1217: sipush #171
    //   1220: goto -> 1153
    //   1223: sipush #140
    //   1226: goto -> 1411
    //   1229: dup
    //   1230: ldc_w 65408
    //   1233: goto -> 703
    //   1236: ldc_w 343872851
    //   1239: goto -> 81
    //   1242: ldc_w 43041127
    //   1245: goto -> 1270
    //   1248: swap
    //   1249: dup
    //   1250: invokevirtual length : ()I
    //   1253: swap
    //   1254: dup_x2
    //   1255: pop
    //   1256: goto -> 564
    //   1259: dup
    //   1260: goto -> 76
    //   1263: ishr
    //   1264: swap
    //   1265: bipush #6
    //   1267: goto -> 767
    //   1270: iadd
    //   1271: goto -> 1092
    //   1274: ldc_w 1033638930
    //   1277: goto -> 821
    //   1280: goto -> 48
    //   1283: i2c
    //   1284: goto -> 242
    //   1287: ldc_w 1447710365
    //   1290: ior
    //   1291: goto -> 982
    //   1294: isub
    //   1295: goto -> 669
    //   1298: ishl
    //   1299: ior
    //   1300: goto -> 787
    //   1303: iconst_2
    //   1304: goto -> 903
    //   1307: ldc_w 684027736
    //   1310: goto -> 488
    //   1313: ishr
    //   1314: swap
    //   1315: bipush #16
    //   1317: goto -> 483
    //   1320: ldc 65532
    //   1322: goto -> 228
    //   1325: pop
    //   1326: goto -> 804
    //   1329: if_icmpge -> 939
    //   1332: goto -> 316
    //   1335: aload_0
    //   1336: aload #7
    //   1338: aload #5
    //   1340: aload #6
    //   1342: ldc zr
    //   1344: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1347: goto -> 693
    //   1350: isub
    //   1351: goto -> 1174
    //   1354: ldc_w 2142327179
    //   1357: goto -> 594
    //   1360: pop2
    //   1361: invokevirtual toString : ()Ljava/lang/String;
    //   1364: iconst_0
    //   1365: ldc zr
    //   1367: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1370: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1373: astore #7
    //   1375: iload #4
    //   1377: goto -> 518
    //   1380: pop
    //   1381: goto -> 477
    //   1384: dup
    //   1385: goto -> 1098
    //   1388: swap
    //   1389: dup
    //   1390: invokevirtual length : ()I
    //   1393: swap
    //   1394: dup_x2
    //   1395: pop
    //   1396: goto -> 581
    //   1399: ldc_w 57344
    //   1402: goto -> 1134
    //   1405: sipush #163
    //   1408: goto -> 166
    //   1411: iadd
    //   1412: goto -> 117
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 660
    //   3: ldc_w 57344
    //   6: goto -> 417
    //   9: ior
    //   10: goto -> 442
    //   13: isub
    //   14: goto -> 475
    //   17: dup
    //   18: goto -> 1382
    //   21: bipush #13
    //   23: goto -> 1199
    //   26: dup2
    //   27: goto -> 703
    //   30: iadd
    //   31: goto -> 652
    //   34: ishr
    //   35: swap
    //   36: bipush #14
    //   38: goto -> 1339
    //   41: ishl
    //   42: goto -> 335
    //   45: isub
    //   46: goto -> 897
    //   49: ldc_w 1037571511
    //   52: goto -> 393
    //   55: bipush #28
    //   57: goto -> 856
    //   60: bipush #109
    //   62: goto -> 889
    //   65: ixor
    //   66: goto -> 1085
    //   69: bipush #39
    //   71: goto -> 1097
    //   74: pop
    //   75: goto -> 1360
    //   78: ixor
    //   79: goto -> 313
    //   82: goto -> 557
    //   85: bipush #118
    //   87: goto -> 1366
    //   90: ishr
    //   91: swap
    //   92: bipush #7
    //   94: goto -> 527
    //   97: dup
    //   98: goto -> 518
    //   101: isub
    //   102: goto -> 236
    //   105: iadd
    //   106: goto -> 1136
    //   109: ior
    //   110: goto -> 820
    //   113: bipush #7
    //   115: goto -> 813
    //   118: iload #11
    //   120: ifeq -> 971
    //   123: goto -> 247
    //   126: swap
    //   127: dup
    //   128: invokevirtual length : ()I
    //   131: swap
    //   132: dup_x2
    //   133: pop
    //   134: goto -> 331
    //   137: iadd
    //   138: goto -> 850
    //   141: isub
    //   142: goto -> 549
    //   145: ior
    //   146: goto -> 319
    //   149: dup2
    //   150: goto -> 687
    //   153: ixor
    //   154: goto -> 60
    //   157: ldc_w 1624304462
    //   160: goto -> 1406
    //   163: iadd
    //   164: goto -> 719
    //   167: pop2
    //   168: invokevirtual toString : ()Ljava/lang/String;
    //   171: iconst_0
    //   172: ldc zr
    //   174: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   177: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   180: astore #6
    //   182: aload_3
    //   183: iconst_3
    //   184: aaload
    //   185: checkcast java/lang/String
    //   188: new java/lang/StringBuilder
    //   191: dup
    //   192: dup2_x1
    //   193: pop2
    //   194: invokespecial <init> : (Ljava/lang/String;)V
    //   197: ldc_w -906683201
    //   200: goto -> 831
    //   203: ior
    //   204: goto -> 250
    //   207: sipush #235
    //   210: goto -> 981
    //   213: iand
    //   214: goto -> 275
    //   217: iand
    //   218: goto -> 471
    //   221: bipush #15
    //   223: goto -> 620
    //   226: ldc_w 49152
    //   229: goto -> 1052
    //   232: isub
    //   233: goto -> 270
    //   236: ldc_w 914015978
    //   239: goto -> 523
    //   242: bipush #76
    //   244: goto -> 141
    //   247: goto -> 1111
    //   250: dup
    //   251: goto -> 226
    //   254: iushr
    //   255: goto -> 1238
    //   258: ldc_w -1084953258
    //   261: goto -> 297
    //   264: ldc_w 472454976
    //   267: goto -> 303
    //   270: bipush #33
    //   272: goto -> 780
    //   275: swap
    //   276: dup
    //   277: invokevirtual length : ()I
    //   280: swap
    //   281: dup_x2
    //   282: pop
    //   283: goto -> 26
    //   286: ishr
    //   287: swap
    //   288: iconst_1
    //   289: goto -> 541
    //   292: ldc 32768
    //   294: goto -> 1314
    //   297: ldc_w 98605907
    //   300: goto -> 30
    //   303: isub
    //   304: goto -> 1308
    //   307: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   310: goto -> 118
    //   313: ldc_w 1997361079
    //   316: goto -> 545
    //   319: sipush #222
    //   322: goto -> 514
    //   325: ldc_w -1832736899
    //   328: goto -> 1077
    //   331: dup2
    //   332: goto -> 531
    //   335: ior
    //   336: goto -> 97
    //   339: iand
    //   340: goto -> 1150
    //   343: ldc_w 936022478
    //   346: goto -> 1118
    //   349: getstatic zr.ewb : [Ljava/lang/invoke/MethodHandle;
    //   352: iload #10
    //   354: goto -> 1101
    //   357: goto -> 126
    //   360: ishl
    //   361: goto -> 553
    //   364: iadd
    //   365: goto -> 1062
    //   368: ixor
    //   369: goto -> 801
    //   372: ldc 65532
    //   374: goto -> 217
    //   377: ior
    //   378: goto -> 1391
    //   381: dup
    //   382: dup2_x2
    //   383: pop2
    //   384: dup2_x2
    //   385: dup2_x1
    //   386: pop2
    //   387: invokevirtual setCharAt : (IC)V
    //   390: goto -> 74
    //   393: isub
    //   394: goto -> 795
    //   397: ldc_w 1882671091
    //   400: goto -> 13
    //   403: iadd
    //   404: goto -> 82
    //   407: iconst_1
    //   408: goto -> 9
    //   411: sipush #166
    //   414: goto -> 604
    //   417: iand
    //   418: goto -> 21
    //   421: ior
    //   422: goto -> 1376
    //   425: nop
    //   426: nop
    //   427: nop
    //   428: nop
    //   429: nop
    //   430: athrow
    //   431: bipush #80
    //   433: ixor
    //   434: goto -> 1226
    //   437: bipush #11
    //   439: goto -> 637
    //   442: ldc_w 1073844889
    //   445: goto -> 339
    //   448: i2c
    //   449: goto -> 1205
    //   452: sipush #130
    //   455: goto -> 578
    //   458: iadd
    //   459: goto -> 684
    //   462: bipush #70
    //   464: goto -> 153
    //   467: isub
    //   468: goto -> 437
    //   471: iconst_2
    //   472: goto -> 34
    //   475: ldc_w 914015978
    //   478: goto -> 1234
    //   481: dup2
    //   482: invokevirtual charAt : (I)C
    //   485: goto -> 860
    //   488: ixor
    //   489: goto -> 945
    //   492: ior
    //   493: goto -> 841
    //   496: swap
    //   497: bipush #13
    //   499: ishl
    //   500: goto -> 837
    //   503: bipush #11
    //   505: goto -> 693
    //   508: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   511: goto -> 118
    //   514: iadd
    //   515: goto -> 448
    //   518: ldc 63488
    //   520: goto -> 699
    //   523: iadd
    //   524: goto -> 872
    //   527: ishl
    //   528: goto -> 492
    //   531: if_icmpge -> 985
    //   534: goto -> 608
    //   537: i2c
    //   538: goto -> 381
    //   541: ishl
    //   542: goto -> 145
    //   545: iadd
    //   546: goto -> 1322
    //   549: dup
    //   550: goto -> 372
    //   553: ior
    //   554: goto -> 1056
    //   557: swap
    //   558: dup
    //   559: invokevirtual length : ()I
    //   562: swap
    //   563: dup_x2
    //   564: pop
    //   565: goto -> 149
    //   568: ldc_w 1427930382
    //   571: goto -> 725
    //   574: iand
    //   575: goto -> 458
    //   578: iadd
    //   579: goto -> 69
    //   582: isub
    //   583: goto -> 1252
    //   586: iadd
    //   587: goto -> 1395
    //   590: dup
    //   591: goto -> 1242
    //   594: ishr
    //   595: swap
    //   596: iconst_2
    //   597: goto -> 1335
    //   600: ishr
    //   601: goto -> 631
    //   604: ixor
    //   605: goto -> 940
    //   608: pop
    //   609: goto -> 1219
    //   612: ixor
    //   613: goto -> 452
    //   616: iadd
    //   617: goto -> 1354
    //   620: ishr
    //   621: swap
    //   622: iconst_1
    //   623: goto -> 41
    //   626: ldc 65024
    //   628: goto -> 1142
    //   631: ldc_w 1042113
    //   634: goto -> 1300
    //   637: iadd
    //   638: goto -> 675
    //   641: dup2_x2
    //   642: pop2
    //   643: dup2_x2
    //   644: dup2_x1
    //   645: pop2
    //   646: invokevirtual setCharAt : (IC)V
    //   649: goto -> 846
    //   652: iconst_1
    //   653: goto -> 1387
    //   656: iadd
    //   657: goto -> 1213
    //   660: goto -> 1271
    //   663: ishl
    //   664: goto -> 203
    //   667: iand
    //   668: goto -> 1190
    //   671: pop
    //   672: goto -> 481
    //   675: bipush #37
    //   677: goto -> 612
    //   680: iand
    //   681: goto -> 113
    //   684: goto -> 275
    //   687: if_icmpge -> 753
    //   690: goto -> 864
    //   693: ishr
    //   694: swap
    //   695: iconst_5
    //   696: goto -> 663
    //   699: iand
    //   700: goto -> 503
    //   703: if_icmpge -> 167
    //   706: goto -> 671
    //   709: ldc_w 708969239
    //   712: goto -> 574
    //   715: isub
    //   716: goto -> 1318
    //   719: ldc_w 1614901801
    //   722: goto -> 364
    //   725: isub
    //   726: goto -> 264
    //   729: iadd
    //   730: goto -> 1014
    //   733: aaload
    //   734: goto -> 1264
    //   737: ixor
    //   738: goto -> 1422
    //   741: ldc_w 936022478
    //   744: goto -> 105
    //   747: ldc_w 134225956
    //   750: goto -> 213
    //   753: pop2
    //   754: invokevirtual toString : ()Ljava/lang/String;
    //   757: astore #5
    //   759: aload_3
    //   760: iconst_2
    //   761: aaload
    //   762: checkcast java/lang/String
    //   765: new java/lang/StringBuilder
    //   768: dup
    //   769: dup2_x1
    //   770: pop2
    //   771: invokespecial <init> : (Ljava/lang/String;)V
    //   774: ldc_w 1230748999
    //   777: goto -> 325
    //   780: isub
    //   781: goto -> 411
    //   784: new java/lang/UnsupportedOperationException
    //   787: dup
    //   788: ldc_w 'Unsupported handle type!'
    //   791: invokespecial <init> : (Ljava/lang/String;)V
    //   794: athrow
    //   795: ldc_w 1170115415
    //   798: goto -> 45
    //   801: ldc_w 1997361079
    //   804: goto -> 586
    //   807: ldc_w 863144841
    //   810: goto -> 600
    //   813: ishr
    //   814: swap
    //   815: bipush #9
    //   817: goto -> 1041
    //   820: ldc_w 1534739209
    //   823: goto -> 1107
    //   826: bipush #9
    //   828: goto -> 90
    //   831: ldc_w -977503465
    //   834: goto -> 377
    //   837: ior
    //   838: goto -> 1020
    //   841: bipush #116
    //   843: goto -> 1073
    //   846: pop
    //   847: goto -> 258
    //   850: ldc_w 1235782936
    //   853: goto -> 1209
    //   856: iadd
    //   857: goto -> 1081
    //   860: dup
    //   861: goto -> 1347
    //   864: pop
    //   865: goto -> 1045
    //   868: ior
    //   869: goto -> 1035
    //   872: ldc_w 2092029404
    //   875: goto -> 1260
    //   878: swap
    //   879: aastore
    //   880: goto -> 1111
    //   883: ldc_w 2074925979
    //   886: goto -> 65
    //   889: iadd
    //   890: goto -> 1370
    //   893: pop
    //   894: goto -> 1410
    //   897: lookupswitch default -> 784, 84445085 -> 1428, 265807399 -> 965, 1148563733 -> 508, 1224968177 -> 307
    //   940: bipush #82
    //   942: goto -> 1304
    //   945: ldc_w 45046022
    //   948: goto -> 1195
    //   951: astore_0
    //   952: new java/lang/invoke/MutableCallSite
    //   955: dup
    //   956: aload_0
    //   957: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   960: areturn
    //   961: iadd
    //   962: goto -> 733
    //   965: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   968: goto -> 118
    //   971: dup
    //   972: getstatic zr.ewb : [Ljava/lang/invoke/MethodHandle;
    //   975: swap
    //   976: iload #10
    //   978: goto -> 397
    //   981: isub
    //   982: goto -> 537
    //   985: pop2
    //   986: invokevirtual toString : ()Ljava/lang/String;
    //   989: ldc zr
    //   991: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   994: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   997: invokevirtual returnType : ()Ljava/lang/Class;
    //   1000: astore #7
    //   1002: aload_0
    //   1003: aload #6
    //   1005: aload #5
    //   1007: aload #7
    //   1009: iload #4
    //   1011: goto -> 568
    //   1014: ldc_w 43448918
    //   1017: goto -> 368
    //   1020: bipush #90
    //   1022: goto -> 232
    //   1025: ior
    //   1026: goto -> 747
    //   1029: bipush #16
    //   1031: iadd
    //   1032: goto -> 590
    //   1035: sipush #242
    //   1038: goto -> 467
    //   1041: ishl
    //   1042: goto -> 1230
    //   1045: dup2
    //   1046: invokevirtual charAt : (I)C
    //   1049: goto -> 431
    //   1052: iand
    //   1053: goto -> 1401
    //   1056: sipush #156
    //   1059: goto -> 582
    //   1062: ldc_w 1235782936
    //   1065: goto -> 961
    //   1068: iconst_3
    //   1069: ishr
    //   1070: goto -> 496
    //   1073: iadd
    //   1074: goto -> 207
    //   1077: isub
    //   1078: goto -> 1128
    //   1081: i2c
    //   1082: goto -> 1288
    //   1085: ldc_w 295289614
    //   1088: goto -> 1154
    //   1091: ldc_w -1057417684
    //   1094: goto -> 254
    //   1097: ixor
    //   1098: goto -> 55
    //   1101: ldc_w 1882671091
    //   1104: goto -> 101
    //   1107: iand
    //   1108: goto -> 403
    //   1111: aload_2
    //   1112: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1115: goto -> 951
    //   1118: iadd
    //   1119: goto -> 1122
    //   1122: ldc_w 135194098
    //   1125: goto -> 729
    //   1128: iconst_0
    //   1129: goto -> 1025
    //   1132: ior
    //   1133: goto -> 17
    //   1136: ldc_w 135194098
    //   1139: goto -> 616
    //   1142: iand
    //   1143: goto -> 826
    //   1146: pop
    //   1147: goto -> 1328
    //   1150: iadd
    //   1151: goto -> 357
    //   1154: iadd
    //   1155: goto -> 157
    //   1158: aload_3
    //   1159: iconst_0
    //   1160: aaload
    //   1161: checkcast java/lang/Integer
    //   1164: invokevirtual intValue : ()I
    //   1167: istore #4
    //   1169: aload_3
    //   1170: iconst_1
    //   1171: aaload
    //   1172: checkcast java/lang/String
    //   1175: new java/lang/StringBuilder
    //   1178: dup
    //   1179: dup2_x1
    //   1180: pop2
    //   1181: invokespecial <init> : (Ljava/lang/String;)V
    //   1184: ldc_w 533562292
    //   1187: goto -> 807
    //   1190: bipush #15
    //   1192: goto -> 286
    //   1195: iadd
    //   1196: goto -> 883
    //   1199: ishr
    //   1200: swap
    //   1201: iconst_3
    //   1202: goto -> 360
    //   1205: dup
    //   1206: goto -> 641
    //   1209: iadd
    //   1210: goto -> 878
    //   1213: ldc_w 1614901801
    //   1216: goto -> 137
    //   1219: dup2
    //   1220: invokevirtual charAt : (I)C
    //   1223: goto -> 1029
    //   1226: dup
    //   1227: goto -> 292
    //   1230: ior
    //   1231: goto -> 462
    //   1234: iadd
    //   1235: goto -> 1416
    //   1238: iconst_1
    //   1239: goto -> 109
    //   1242: ldc_w 65408
    //   1245: goto -> 680
    //   1248: iand
    //   1249: goto -> 126
    //   1252: dup
    //   1253: goto -> 626
    //   1256: isub
    //   1257: goto -> 343
    //   1260: isub
    //   1261: goto -> 741
    //   1264: dup
    //   1265: ifnonnull -> 118
    //   1268: goto -> 1146
    //   1271: iconst_0
    //   1272: istore #11
    //   1274: aload_3
    //   1275: iconst_4
    //   1276: aaload
    //   1277: checkcast java/lang/Integer
    //   1280: invokevirtual intValue : ()I
    //   1283: istore #10
    //   1285: goto -> 349
    //   1288: dup
    //   1289: dup2_x2
    //   1290: pop2
    //   1291: dup2_x2
    //   1292: dup2_x1
    //   1293: pop2
    //   1294: invokevirtual setCharAt : (IC)V
    //   1297: goto -> 893
    //   1300: ixor
    //   1301: goto -> 557
    //   1304: ixor
    //   1305: goto -> 85
    //   1308: ldc_w 711099518
    //   1311: goto -> 737
    //   1314: iand
    //   1315: goto -> 221
    //   1318: dup
    //   1319: goto -> 3
    //   1322: ldc_w 1538552491
    //   1325: goto -> 163
    //   1328: goto -> 1158
    //   1331: dup
    //   1332: goto -> 1343
    //   1335: ishl
    //   1336: goto -> 868
    //   1339: ishl
    //   1340: goto -> 1132
    //   1343: iadd
    //   1344: goto -> 407
    //   1347: ldc_w 65528
    //   1350: iand
    //   1351: goto -> 1068
    //   1354: ldc_w 43448918
    //   1357: goto -> 78
    //   1360: ldc_w -1611975629
    //   1363: goto -> 1331
    //   1366: iadd
    //   1367: goto -> 242
    //   1370: sipush #152
    //   1373: goto -> 715
    //   1376: ldc_w 570589248
    //   1379: goto -> 1248
    //   1382: ldc 32768
    //   1384: goto -> 667
    //   1387: ior
    //   1388: goto -> 709
    //   1391: iconst_0
    //   1392: goto -> 421
    //   1395: ldc_w 1538552491
    //   1398: goto -> 656
    //   1401: bipush #14
    //   1403: goto -> 594
    //   1406: isub
    //   1407: goto -> 49
    //   1410: ldc_w 1405835959
    //   1413: goto -> 1091
    //   1416: ldc_w 2092029404
    //   1419: goto -> 1256
    //   1422: ldc_w 1825132525
    //   1425: goto -> 488
    //   1428: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1431: goto -> 118
  }
  
  public static native void guard();
  
  static {
    Loader.init(zr.class);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\zr.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */