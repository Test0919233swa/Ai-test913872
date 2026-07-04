import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import net.minecraft.class_1923;
import net.minecraft.class_2248;
import net.minecraft.class_2680;
import net.minecraft.class_2818;

public class aj extends usf {
  public static int xkm;
  
  public gr wlg;
  
  public gr rs;
  
  public gr mmz;
  
  public gr nuv;
  
  public gr ynd;
  
  public gr fjd;
  
  public gr pu;
  
  public gr kk;
  
  public gr wuf;
  
  public dc jv;
  
  public gr zv;
  
  public dc zjv;
  
  public dc zfv;
  
  public Map kfs;
  
  public Set hfi;
  
  public Set dtp;
  
  public ExecutorService ur;
  
  public static final MethodHandle[] fyj = new MethodHandle[(1317905486 + 158409646 | 0x12) & 0xA0011993];
  
  public aj() {
    // Byte code:
    //   0: goto -> 2183
    //   3: swap
    //   4: ldc 599126485
    //   6: ldc -1203248267
    //   8: iushr
    //   9: sipush #282
    //   12: ixor
    //   13: dup2
    //   14: if_icmpge -> 2011
    //   17: pop
    //   18: dup2
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   24: bipush #62
    //   26: isub
    //   27: sipush #161
    //   30: isub
    //   31: bipush #44
    //   33: iadd
    //   34: sipush #183
    //   37: iadd
    //   38: dup
    //   39: ldc 65408
    //   41: iand
    //   42: bipush #7
    //   44: ishr
    //   45: swap
    //   46: bipush #9
    //   48: ishl
    //   49: ior
    //   50: i2c
    //   51: dup
    //   52: dup2_x2
    //   53: pop2
    //   54: dup2_x2
    //   55: dup2_x1
    //   56: pop2
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   62: pop
    //   63: ldc -412254045
    //   65: dup
    //   66: isub
    //   67: iconst_1
    //   68: ior
    //   69: ldc -1559102891
    //   71: iand
    //   72: iadd
    //   73: swap
    //   74: goto -> 3
    //   77: pop2
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   83: ldc2_w -64.0
    //   86: ldc2_w 320.0
    //   89: ldc2_w 128.0
    //   92: dconst_1
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   98: checkcast dc
    //   101: putfield zfv : Ldc;
    //   104: aload_0
    //   105: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   110: checkcast java/util/concurrent/ConcurrentHashMap
    //   113: putfield kfs : Ljava/util/Map;
    //   116: aload_0
    //   117: <illegal opcode> JNT : ()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
    //   122: putfield hfi : Ljava/util/Set;
    //   125: aload_0
    //   126: <illegal opcode> JNT : ()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
    //   131: putfield dtp : Ljava/util/Set;
    //   134: aload_0
    //   135: iconst_2
    //   136: <illegal opcode> JNT : (I)Ljava/util/concurrent/ExecutorService;
    //   141: putfield ur : Ljava/util/concurrent/ExecutorService;
    //   144: aload_0
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   150: aload_0
    //   151: <illegal opcode> get : (Laj;)Ljava/util/function/Supplier;
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   161: pop
    //   162: aload_0
    //   163: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   168: aload_0
    //   169: <illegal opcode> get : (Laj;)Ljava/util/function/Supplier;
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   179: pop
    //   180: aload_0
    //   181: bipush #13
    //   183: anewarray qee
    //   186: dup
    //   187: iconst_0
    //   188: aload_0
    //   189: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   194: aastore
    //   195: dup
    //   196: iconst_1
    //   197: aload_0
    //   198: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   203: aastore
    //   204: dup
    //   205: iconst_2
    //   206: aload_0
    //   207: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   212: aastore
    //   213: dup
    //   214: iconst_3
    //   215: aload_0
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   221: aastore
    //   222: dup
    //   223: iconst_4
    //   224: aload_0
    //   225: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   230: aastore
    //   231: dup
    //   232: iconst_5
    //   233: aload_0
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   239: aastore
    //   240: dup
    //   241: bipush #6
    //   243: aload_0
    //   244: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   249: aastore
    //   250: dup
    //   251: bipush #7
    //   253: aload_0
    //   254: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   259: aastore
    //   260: dup
    //   261: bipush #8
    //   263: aload_0
    //   264: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   269: aastore
    //   270: dup
    //   271: bipush #9
    //   273: aload_0
    //   274: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   279: aastore
    //   280: dup
    //   281: bipush #10
    //   283: aload_0
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   289: aastore
    //   290: dup
    //   291: bipush #11
    //   293: aload_0
    //   294: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   299: aastore
    //   300: dup
    //   301: bipush #12
    //   303: aload_0
    //   304: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   309: aastore
    //   310: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   315: return
    //   316: swap
    //   317: ldc 1233440514
    //   319: ldc -1765310036
    //   321: iadd
    //   322: ldc -531869505
    //   324: ixor
    //   325: dup2
    //   326: if_icmpge -> 932
    //   329: pop
    //   330: dup2
    //   331: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   336: bipush #44
    //   338: iadd
    //   339: bipush #69
    //   341: isub
    //   342: dup
    //   343: ldc 65472
    //   345: iand
    //   346: bipush #6
    //   348: ishr
    //   349: swap
    //   350: bipush #10
    //   352: ishl
    //   353: ior
    //   354: bipush #100
    //   356: iadd
    //   357: bipush #41
    //   359: ixor
    //   360: i2c
    //   361: dup
    //   362: dup2_x2
    //   363: pop2
    //   364: dup2_x2
    //   365: dup2_x1
    //   366: pop2
    //   367: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   372: pop
    //   373: ldc 2070456285
    //   375: ldc -1485780365
    //   377: iand
    //   378: iconst_0
    //   379: ior
    //   380: ldc_w 136000907
    //   383: iand
    //   384: iadd
    //   385: swap
    //   386: goto -> 316
    //   389: swap
    //   390: ldc_w 680241680
    //   393: ldc_w 1021631436
    //   396: dup
    //   397: iadd
    //   398: ishl
    //   399: iconst_4
    //   400: ior
    //   401: ldc_w 1657034725
    //   404: iand
    //   405: dup2
    //   406: if_icmpge -> 1739
    //   409: pop
    //   410: dup2
    //   411: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   416: bipush #59
    //   418: iadd
    //   419: dup
    //   420: ldc_w 65534
    //   423: iand
    //   424: iconst_1
    //   425: ishr
    //   426: swap
    //   427: bipush #15
    //   429: ishl
    //   430: ior
    //   431: sipush #184
    //   434: iadd
    //   435: dup
    //   436: ldc_w 32768
    //   439: iand
    //   440: bipush #15
    //   442: ishr
    //   443: swap
    //   444: iconst_1
    //   445: ishl
    //   446: ior
    //   447: sipush #135
    //   450: isub
    //   451: i2c
    //   452: dup
    //   453: dup2_x2
    //   454: pop2
    //   455: dup2_x2
    //   456: dup2_x1
    //   457: pop2
    //   458: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   463: pop
    //   464: ldc_w 1071809260
    //   467: ldc_w -861434879
    //   470: ldc_w -1244168358
    //   473: ior
    //   474: ior
    //   475: iconst_1
    //   476: ior
    //   477: iconst_1
    //   478: iand
    //   479: iadd
    //   480: swap
    //   481: goto -> 389
    //   484: aload_0
    //   485: ldc_w -659325482
    //   488: ldc_w 1319885161
    //   491: ldc_w 1111892673
    //   494: ior
    //   495: ishr
    //   496: iconst_0
    //   497: ior
    //   498: ldc_w 42561
    //   501: iand
    //   502: ldc_w 'ﻩܮڮ׮ЮʮЮ֮ܮڮﭩﻩ︩'
    //   505: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   510: checkcast java/lang/StringBuilder
    //   513: goto -> 1886
    //   516: swap
    //   517: ldc_w 143405756
    //   520: ldc_w -162729730
    //   523: ldc_w 2095521804
    //   526: iadd
    //   527: imul
    //   528: iconst_1
    //   529: ior
    //   530: ldc_w 279052337
    //   533: iand
    //   534: dup2
    //   535: if_icmpge -> 1339
    //   538: pop
    //   539: dup2
    //   540: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   545: dup
    //   546: iconst_0
    //   547: iand
    //   548: bipush #16
    //   550: ishr
    //   551: swap
    //   552: iconst_0
    //   553: ishl
    //   554: ior
    //   555: sipush #200
    //   558: ixor
    //   559: bipush #18
    //   561: ixor
    //   562: sipush #202
    //   565: iadd
    //   566: bipush #34
    //   568: iadd
    //   569: i2c
    //   570: dup
    //   571: dup2_x2
    //   572: pop2
    //   573: dup2_x2
    //   574: dup2_x1
    //   575: pop2
    //   576: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   581: pop
    //   582: ldc_w -595547337
    //   585: ldc_w 1673718379
    //   588: ixor
    //   589: ldc_w -1086176931
    //   592: ixor
    //   593: iadd
    //   594: swap
    //   595: goto -> 516
    //   598: pop2
    //   599: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   604: ldc_w 2085075107
    //   607: ldc_w 809265256
    //   610: swap
    //   611: ishr
    //   612: ldc_w 101158157
    //   615: ixor
    //   616: ldc_w '忺Ώ?Ώ᯻쿹᯻⏻᯻࿻?௻⏻᯻쿹߻ΏΏ᯻쿹폺߻?쿹ퟺ￺௻?ﯺ᯻'
    //   619: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   624: checkcast java/lang/StringBuilder
    //   627: goto -> 1250
    //   630: swap
    //   631: ldc_w 1641040337
    //   634: ldc_w -506283869
    //   637: ixor
    //   638: ldc_w -2147290755
    //   641: ixor
    //   642: dup2
    //   643: if_icmpge -> 77
    //   646: pop
    //   647: dup2
    //   648: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   653: bipush #126
    //   655: ixor
    //   656: sipush #232
    //   659: ixor
    //   660: sipush #210
    //   663: iadd
    //   664: dup
    //   665: ldc_w 65534
    //   668: iand
    //   669: iconst_1
    //   670: ishr
    //   671: swap
    //   672: bipush #15
    //   674: ishl
    //   675: ior
    //   676: bipush #121
    //   678: ixor
    //   679: i2c
    //   680: dup
    //   681: dup2_x2
    //   682: pop2
    //   683: dup2_x2
    //   684: dup2_x1
    //   685: pop2
    //   686: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   691: pop
    //   692: ldc_w -1817676688
    //   695: ldc_w -988043026
    //   698: iushr
    //   699: iconst_1
    //   700: ior
    //   701: ldc_w -721350635
    //   704: iand
    //   705: iadd
    //   706: swap
    //   707: goto -> 630
    //   710: swap
    //   711: ldc_w -364023758
    //   714: ldc_w 711061374
    //   717: ldc_w 1515737715
    //   720: iushr
    //   721: ixor
    //   722: iconst_1
    //   723: ior
    //   724: ldc_w 92438665
    //   727: iand
    //   728: dup2
    //   729: if_icmpge -> 1965
    //   732: pop
    //   733: dup2
    //   734: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   739: sipush #189
    //   742: ixor
    //   743: dup
    //   744: ldc_w 57344
    //   747: iand
    //   748: bipush #13
    //   750: ishr
    //   751: swap
    //   752: iconst_3
    //   753: ishl
    //   754: ior
    //   755: sipush #185
    //   758: iadd
    //   759: dup
    //   760: ldc_w 64512
    //   763: iand
    //   764: bipush #10
    //   766: ishr
    //   767: swap
    //   768: bipush #6
    //   770: ishl
    //   771: ior
    //   772: dup
    //   773: ldc_w 65504
    //   776: iand
    //   777: iconst_5
    //   778: ishr
    //   779: swap
    //   780: bipush #11
    //   782: ishl
    //   783: ior
    //   784: i2c
    //   785: dup
    //   786: dup2_x2
    //   787: pop2
    //   788: dup2_x2
    //   789: dup2_x1
    //   790: pop2
    //   791: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   796: pop
    //   797: ldc_w -770045984
    //   800: ldc_w 859580476
    //   803: ishl
    //   804: iconst_1
    //   805: ixor
    //   806: iadd
    //   807: swap
    //   808: goto -> 710
    //   811: pop2
    //   812: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   817: iconst_1
    //   818: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   823: checkcast gr
    //   826: putfield rs : Lgr;
    //   829: aload_0
    //   830: ldc_w 1289720884
    //   833: ldc_w -1847961565
    //   836: isub
    //   837: iconst_0
    //   838: ior
    //   839: ldc_w 73433442
    //   842: iand
    //   843: ldc_w '䞅䞄ﾄ径ﾄ辂'
    //   846: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   851: checkcast java/lang/StringBuilder
    //   854: goto -> 857
    //   857: swap
    //   858: ldc_w -1614839201
    //   861: dup
    //   862: ishl
    //   863: ldc_w -2147483642
    //   866: ixor
    //   867: dup2
    //   868: if_icmpge -> 1789
    //   871: pop
    //   872: dup2
    //   873: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   878: sipush #134
    //   881: iadd
    //   882: dup
    //   883: ldc_w 63488
    //   886: iand
    //   887: bipush #11
    //   889: ishr
    //   890: swap
    //   891: iconst_5
    //   892: ishl
    //   893: ior
    //   894: bipush #111
    //   896: isub
    //   897: bipush #97
    //   899: ixor
    //   900: bipush #79
    //   902: isub
    //   903: i2c
    //   904: dup
    //   905: dup2_x2
    //   906: pop2
    //   907: dup2_x2
    //   908: dup2_x1
    //   909: pop2
    //   910: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   915: pop
    //   916: ldc_w 104319453
    //   919: ldc_w 1071893221
    //   922: iand
    //   923: ldc_w 103008452
    //   926: ixor
    //   927: iadd
    //   928: swap
    //   929: goto -> 857
    //   932: pop2
    //   933: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   938: iconst_1
    //   939: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   944: checkcast gr
    //   947: putfield wlg : Lgr;
    //   950: aload_0
    //   951: ldc_w -2061969787
    //   954: ldc_w 1248559314
    //   957: isub
    //   958: ldc_w 984438195
    //   961: ixor
    //   962: ldc_w '㾛ﾖ뾖뾖ﾘ羗ﾗ㾔羔'
    //   965: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   970: checkcast java/lang/StringBuilder
    //   973: goto -> 1067
    //   976: swap
    //   977: ldc_w -1220247957
    //   980: ldc_w -759239866
    //   983: ishr
    //   984: bipush #17
    //   986: ior
    //   987: ldc_w 19022865
    //   990: iand
    //   991: dup2
    //   992: if_icmpge -> 2135
    //   995: pop
    //   996: dup2
    //   997: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1002: dup
    //   1003: ldc 65472
    //   1005: iand
    //   1006: bipush #6
    //   1008: ishr
    //   1009: swap
    //   1010: bipush #10
    //   1012: ishl
    //   1013: ior
    //   1014: sipush #238
    //   1017: ixor
    //   1018: dup
    //   1019: ldc_w 65534
    //   1022: iand
    //   1023: iconst_1
    //   1024: ishr
    //   1025: swap
    //   1026: bipush #15
    //   1028: ishl
    //   1029: ior
    //   1030: bipush #76
    //   1032: iadd
    //   1033: bipush #101
    //   1035: iadd
    //   1036: i2c
    //   1037: dup
    //   1038: dup2_x2
    //   1039: pop2
    //   1040: dup2_x2
    //   1041: dup2_x1
    //   1042: pop2
    //   1043: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1048: pop
    //   1049: ldc_w -1188817147
    //   1052: ldc_w -337687883
    //   1055: isub
    //   1056: iconst_1
    //   1057: ior
    //   1058: ldc_w 806563873
    //   1061: iand
    //   1062: iadd
    //   1063: swap
    //   1064: goto -> 976
    //   1067: swap
    //   1068: ldc_w 847489794
    //   1071: dup
    //   1072: iushr
    //   1073: bipush #9
    //   1075: ior
    //   1076: ldc_w 1645942031
    //   1079: iand
    //   1080: dup2
    //   1081: if_icmpge -> 811
    //   1084: pop
    //   1085: dup2
    //   1086: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1091: sipush #224
    //   1094: iadd
    //   1095: dup
    //   1096: ldc_w 65535
    //   1099: iand
    //   1100: iconst_0
    //   1101: ishr
    //   1102: swap
    //   1103: bipush #16
    //   1105: ishl
    //   1106: ior
    //   1107: bipush #111
    //   1109: ixor
    //   1110: dup
    //   1111: ldc_w 49152
    //   1114: iand
    //   1115: bipush #14
    //   1117: ishr
    //   1118: swap
    //   1119: iconst_2
    //   1120: ishl
    //   1121: ior
    //   1122: iconst_5
    //   1123: iadd
    //   1124: i2c
    //   1125: dup
    //   1126: dup2_x2
    //   1127: pop2
    //   1128: dup2_x2
    //   1129: dup2_x1
    //   1130: pop2
    //   1131: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1136: pop
    //   1137: ldc_w -1605544840
    //   1140: ldc_w -1857430196
    //   1143: iushr
    //   1144: ldc_w 656596
    //   1147: ixor
    //   1148: iadd
    //   1149: swap
    //   1150: goto -> 1067
    //   1153: swap
    //   1154: ldc_w 519735590
    //   1157: ldc_w -807098465
    //   1160: ior
    //   1161: ldc_w -536957008
    //   1164: ixor
    //   1165: dup2
    //   1166: if_icmpge -> 1835
    //   1169: pop
    //   1170: dup2
    //   1171: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1176: sipush #178
    //   1179: isub
    //   1180: dup
    //   1181: iconst_0
    //   1182: iand
    //   1183: bipush #16
    //   1185: ishr
    //   1186: swap
    //   1187: iconst_0
    //   1188: ishl
    //   1189: ior
    //   1190: dup
    //   1191: ldc_w 57344
    //   1194: iand
    //   1195: bipush #13
    //   1197: ishr
    //   1198: swap
    //   1199: iconst_3
    //   1200: ishl
    //   1201: ior
    //   1202: dup
    //   1203: ldc_w 61440
    //   1206: iand
    //   1207: bipush #12
    //   1209: ishr
    //   1210: swap
    //   1211: iconst_4
    //   1212: ishl
    //   1213: ior
    //   1214: sipush #145
    //   1217: isub
    //   1218: i2c
    //   1219: dup
    //   1220: dup2_x2
    //   1221: pop2
    //   1222: dup2_x2
    //   1223: dup2_x1
    //   1224: pop2
    //   1225: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1230: pop
    //   1231: ldc_w -1919365986
    //   1234: ldc_w -1927763080
    //   1237: dup2
    //   1238: ior
    //   1239: imul
    //   1240: iushr
    //   1241: ldc_w 36249
    //   1244: ixor
    //   1245: iadd
    //   1246: swap
    //   1247: goto -> 1153
    //   1250: swap
    //   1251: ldc_w 2071585297
    //   1254: ldc_w -1954502558
    //   1257: ishl
    //   1258: ldc_w -303593374
    //   1261: ixor
    //   1262: dup2
    //   1263: if_icmpge -> 1528
    //   1266: pop
    //   1267: dup2
    //   1268: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1273: dup
    //   1274: ldc_w 63488
    //   1277: iand
    //   1278: bipush #11
    //   1280: ishr
    //   1281: swap
    //   1282: iconst_5
    //   1283: ishl
    //   1284: ior
    //   1285: dup
    //   1286: ldc_w 32768
    //   1289: iand
    //   1290: bipush #15
    //   1292: ishr
    //   1293: swap
    //   1294: iconst_1
    //   1295: ishl
    //   1296: ior
    //   1297: bipush #45
    //   1299: iadd
    //   1300: sipush #228
    //   1303: iadd
    //   1304: sipush #156
    //   1307: iadd
    //   1308: i2c
    //   1309: dup
    //   1310: dup2_x2
    //   1311: pop2
    //   1312: dup2_x2
    //   1313: dup2_x1
    //   1314: pop2
    //   1315: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1320: pop
    //   1321: ldc_w 1853625634
    //   1324: ldc_w 787273541
    //   1327: imul
    //   1328: iconst_1
    //   1329: ior
    //   1330: ldc_w 1075188821
    //   1333: iand
    //   1334: iadd
    //   1335: swap
    //   1336: goto -> 1250
    //   1339: pop2
    //   1340: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1345: iconst_1
    //   1346: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1351: checkcast gr
    //   1354: putfield fjd : Lgr;
    //   1357: aload_0
    //   1358: ldc_w 2096031762
    //   1361: dup
    //   1362: iadd
    //   1363: ldc_w -102903772
    //   1366: ixor
    //   1367: ldc_w '遼롼灼'
    //   1370: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1375: checkcast java/lang/StringBuilder
    //   1378: goto -> 1661
    //   1381: pop2
    //   1382: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1387: dconst_1
    //   1388: ldc2_w 255.0
    //   1391: ldc2_w 100.0
    //   1394: dconst_1
    //   1395: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   1400: checkcast dc
    //   1403: putfield jv : Ldc;
    //   1406: aload_0
    //   1407: ldc_w -1665749767
    //   1410: dup
    //   1411: iadd
    //   1412: ldc_w 963467762
    //   1415: ixor
    //   1416: ldc_w '⧼㣼ぼㅼ㉼㣼㥼'
    //   1419: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1424: checkcast java/lang/StringBuilder
    //   1427: goto -> 3
    //   1430: swap
    //   1431: ldc_w -1033324654
    //   1434: ldc_w 682080804
    //   1437: iand
    //   1438: ldc_w 2142725
    //   1441: ixor
    //   1442: dup2
    //   1443: if_icmpge -> 1381
    //   1446: pop
    //   1447: dup2
    //   1448: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1453: dup
    //   1454: ldc_w 64512
    //   1457: iand
    //   1458: bipush #10
    //   1460: ishr
    //   1461: swap
    //   1462: bipush #6
    //   1464: ishl
    //   1465: ior
    //   1466: sipush #222
    //   1469: iadd
    //   1470: bipush #71
    //   1472: ixor
    //   1473: dup
    //   1474: ldc 65472
    //   1476: iand
    //   1477: bipush #6
    //   1479: ishr
    //   1480: swap
    //   1481: bipush #10
    //   1483: ishl
    //   1484: ior
    //   1485: dup
    //   1486: ldc_w 65535
    //   1489: iand
    //   1490: iconst_0
    //   1491: ishr
    //   1492: swap
    //   1493: bipush #16
    //   1495: ishl
    //   1496: ior
    //   1497: i2c
    //   1498: dup
    //   1499: dup2_x2
    //   1500: pop2
    //   1501: dup2_x2
    //   1502: dup2_x1
    //   1503: pop2
    //   1504: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1509: pop
    //   1510: ldc_w 1552264210
    //   1513: ldc_w -729511893
    //   1516: iushr
    //   1517: iconst_0
    //   1518: ior
    //   1519: ldc_w -1893446327
    //   1522: iand
    //   1523: iadd
    //   1524: swap
    //   1525: goto -> 1430
    //   1528: pop2
    //   1529: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1534: iconst_m1
    //   1535: <illegal opcode> JNT : ()Lyb;
    //   1540: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   1543: aload_0
    //   1544: ldc_w -1877670227
    //   1547: ldc_w 371286042
    //   1550: iadd
    //   1551: iconst_0
    //   1552: ior
    //   1553: ldc_w 272699696
    //   1556: iand
    //   1557: ldc_w 'ڙ菱落滛縉︘落齃ٙ︘菱滛縉︘﷘'
    //   1560: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1565: checkcast java/lang/StringBuilder
    //   1568: goto -> 316
    //   1571: pop2
    //   1572: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1577: iconst_1
    //   1578: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1583: checkcast gr
    //   1586: putfield pu : Lgr;
    //   1589: aload_0
    //   1590: ldc_w 923103429
    //   1593: ldc_w 337010650
    //   1596: imul
    //   1597: ldc_w -194436414
    //   1600: ixor
    //   1601: ldc_w 'Ｈｂｇｋ'
    //   1604: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1609: checkcast java/lang/StringBuilder
    //   1612: goto -> 389
    //   1615: pop2
    //   1616: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1621: iconst_1
    //   1622: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1627: checkcast gr
    //   1630: putfield ynd : Lgr;
    //   1633: aload_0
    //   1634: ldc_w -258760236
    //   1637: ldc_w -1327920399
    //   1640: iadd
    //   1641: iconst_0
    //   1642: ior
    //   1643: ldc_w 1585463586
    //   1646: iand
    //   1647: ldc_w 'ﾼｙｒﾯｒﾣﾢ￮ﾂﾣﾣ～｝ｚﾯｒﾣ'
    //   1650: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1655: checkcast java/lang/StringBuilder
    //   1658: goto -> 516
    //   1661: swap
    //   1662: ldc_w 165125417
    //   1665: ldc_w -147985905
    //   1668: ishl
    //   1669: ldc_w -829128699
    //   1672: ixor
    //   1673: dup2
    //   1674: if_icmpge -> 1571
    //   1677: pop
    //   1678: dup2
    //   1679: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1684: bipush #118
    //   1686: isub
    //   1687: dup
    //   1688: ldc_w 63488
    //   1691: iand
    //   1692: bipush #11
    //   1694: ishr
    //   1695: swap
    //   1696: iconst_5
    //   1697: ishl
    //   1698: ior
    //   1699: sipush #227
    //   1702: isub
    //   1703: bipush #12
    //   1705: isub
    //   1706: sipush #134
    //   1709: iadd
    //   1710: i2c
    //   1711: dup
    //   1712: dup2_x2
    //   1713: pop2
    //   1714: dup2_x2
    //   1715: dup2_x1
    //   1716: pop2
    //   1717: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1722: pop
    //   1723: ldc_w -1509330007
    //   1726: ldc_w 1135869673
    //   1729: ishr
    //   1730: ldc_w -2947912
    //   1733: ixor
    //   1734: iadd
    //   1735: swap
    //   1736: goto -> 1661
    //   1739: pop2
    //   1740: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1745: iconst_1
    //   1746: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1751: checkcast gr
    //   1754: putfield kk : Lgr;
    //   1757: aload_0
    //   1758: ldc_w 1000859615
    //   1761: ldc_w 896818291
    //   1764: ldc_w -1485403639
    //   1767: ior
    //   1768: ior
    //   1769: iconst_0
    //   1770: ior
    //   1771: ldc_w 1073741824
    //   1774: iand
    //   1775: ldc_w '????豿?????'
    //   1778: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1783: checkcast java/lang/StringBuilder
    //   1786: goto -> 976
    //   1789: pop2
    //   1790: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1795: iconst_1
    //   1796: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1801: checkcast gr
    //   1804: putfield mmz : Lgr;
    //   1807: aload_0
    //   1808: ldc_w -958086795
    //   1811: ldc_w -1699079977
    //   1814: ior
    //   1815: iconst_0
    //   1816: ior
    //   1817: ldc_w 536879616
    //   1820: iand
    //   1821: ldc_w 'ｐ潒뽒뽒佒⽒Ὅཌྷ'
    //   1824: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1829: checkcast java/lang/StringBuilder
    //   1832: goto -> 710
    //   1835: pop2
    //   1836: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1841: ldc2_w -64.0
    //   1844: ldc2_w 128.0
    //   1847: ldc2_w 16.0
    //   1850: dconst_1
    //   1851: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   1856: checkcast dc
    //   1859: putfield zjv : Ldc;
    //   1862: aload_0
    //   1863: ldc_w 67706857
    //   1866: dup
    //   1867: ishl
    //   1868: ldc_w 306172416
    //   1871: ixor
    //   1872: ldc_w '＾￰￰ￖￔￎ￈￞￰ｶ＀￈ﾦｶ￸'
    //   1875: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1880: checkcast java/lang/StringBuilder
    //   1883: goto -> 630
    //   1886: swap
    //   1887: ldc_w 1977823462
    //   1890: ldc_w -611856811
    //   1893: iadd
    //   1894: bipush #12
    //   1896: ior
    //   1897: ldc_w 176488462
    //   1900: iand
    //   1901: dup2
    //   1902: if_icmpge -> 598
    //   1905: pop
    //   1906: dup2
    //   1907: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1912: iconst_2
    //   1913: ixor
    //   1914: bipush #51
    //   1916: isub
    //   1917: sipush #185
    //   1920: isub
    //   1921: dup
    //   1922: ldc 65472
    //   1924: iand
    //   1925: bipush #6
    //   1927: ishr
    //   1928: swap
    //   1929: bipush #10
    //   1931: ishl
    //   1932: ior
    //   1933: bipush #92
    //   1935: iadd
    //   1936: i2c
    //   1937: dup
    //   1938: dup2_x2
    //   1939: pop2
    //   1940: dup2_x2
    //   1941: dup2_x1
    //   1942: pop2
    //   1943: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1948: pop
    //   1949: ldc_w 1753741117
    //   1952: ldc_w -155515231
    //   1955: ior
    //   1956: ldc_w -20973636
    //   1959: ixor
    //   1960: iadd
    //   1961: swap
    //   1962: goto -> 1886
    //   1965: pop2
    //   1966: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1971: iconst_1
    //   1972: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1977: checkcast gr
    //   1980: putfield nuv : Lgr;
    //   1983: aload_0
    //   1984: ldc_w -2143913207
    //   1987: ldc_w 1830037536
    //   1990: ior
    //   1991: iconst_0
    //   1992: ior
    //   1993: ldc_w 306282582
    //   1996: iand
    //   1997: ldc_w 'ᣲ鳲鳲죲쓲룲賲?鳲'
    //   2000: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2005: checkcast java/lang/StringBuilder
    //   2008: goto -> 2055
    //   2011: pop2
    //   2012: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2017: iconst_0
    //   2018: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   2023: checkcast gr
    //   2026: putfield zv : Lgr;
    //   2029: aload_0
    //   2030: ldc_w 471077037
    //   2033: dup
    //   2034: ishr
    //   2035: iconst_0
    //   2036: ior
    //   2037: ldc_w -66780328
    //   2040: iand
    //   2041: ldc_w 'ꪳʴࢴ荒઴抳벳ﺳ抳풳'
    //   2044: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2049: checkcast java/lang/StringBuilder
    //   2052: goto -> 1153
    //   2055: swap
    //   2056: ldc_w 572829174
    //   2059: ldc_w 812852247
    //   2062: iadd
    //   2063: ldc_w 1385681412
    //   2066: ixor
    //   2067: dup2
    //   2068: if_icmpge -> 1615
    //   2071: pop
    //   2072: dup2
    //   2073: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2078: sipush #218
    //   2081: ixor
    //   2082: bipush #39
    //   2084: isub
    //   2085: dup
    //   2086: ldc_w 64512
    //   2089: iand
    //   2090: bipush #10
    //   2092: ishr
    //   2093: swap
    //   2094: bipush #6
    //   2096: ishl
    //   2097: ior
    //   2098: bipush #78
    //   2100: ixor
    //   2101: bipush #76
    //   2103: ixor
    //   2104: i2c
    //   2105: dup
    //   2106: dup2_x2
    //   2107: pop2
    //   2108: dup2_x2
    //   2109: dup2_x1
    //   2110: pop2
    //   2111: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2116: pop
    //   2117: ldc_w 1889962097
    //   2120: ldc_w 155401215
    //   2123: imul
    //   2124: iconst_1
    //   2125: ior
    //   2126: ldc_w 33556593
    //   2129: iand
    //   2130: iadd
    //   2131: swap
    //   2132: goto -> 2055
    //   2135: pop2
    //   2136: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2141: iconst_1
    //   2142: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   2147: checkcast gr
    //   2150: putfield wuf : Lgr;
    //   2153: aload_0
    //   2154: ldc_w -1827010552
    //   2157: ldc_w 1005479137
    //   2160: dup
    //   2161: ixor
    //   2162: ior
    //   2163: iconst_0
    //   2164: ior
    //   2165: ldc_w 147108196
    //   2168: iand
    //   2169: ldc_w 'ꐼꑩꑭꑥꑜ'
    //   2172: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2177: checkcast java/lang/StringBuilder
    //   2180: goto -> 1430
    //   2183: goto -> 484
  }
  
  public void mg() {
    // Byte code:
    //   0: goto -> 50
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   25: aload_0
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   36: <illegal opcode> JNT : ()Ljava/util/List;
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   46: astore_1
    //   47: goto -> 57
    //   50: ldc_w 928527992
    //   53: istore_3
    //   54: goto -> 274
    //   57: ldc_w -1392084258
    //   60: ldc_w 504033071
    //   63: ixor
    //   64: ldc_w -1787170044
    //   67: ixor
    //   68: istore_3
    //   69: goto -> 72
    //   72: iload_3
    //   73: ldc_w 1723544592
    //   76: ixor
    //   77: ldc_w 1330929330
    //   80: isub
    //   81: ldc_w 1271382227
    //   84: iadd
    //   85: ldc_w 1629270439
    //   88: iadd
    //   89: ldc_w 161882382
    //   92: ixor
    //   93: ldc_w 1826605613
    //   96: iadd
    //   97: lookupswitch default -> 140, -828811614 -> 232, 81269200 -> 140
    //   124: ldc_w 1065870759
    //   127: ldc_w 1282121636
    //   130: iadd
    //   131: ldc_w 532026264
    //   134: ixor
    //   135: istore_3
    //   136: goto -> 181
    //   139: return
    //   140: aload_1
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   146: ifeq -> 258
    //   149: aload_1
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   155: checkcast net/minecraft/class_2818
    //   158: astore_2
    //   159: aload_0
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   165: aload_0
    //   166: aload_2
    //   167: <illegal opcode> run : (Laj;Lnet/minecraft/class_2818;)Ljava/lang/Runnable;
    //   172: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    //   177: pop
    //   178: goto -> 57
    //   181: iload_3
    //   182: ldc_w 1761157195
    //   185: iadd
    //   186: ldc_w 17719749
    //   189: iadd
    //   190: ldc_w 603039687
    //   193: isub
    //   194: ldc_w 129198903
    //   197: ixor
    //   198: ldc_w 807556834
    //   201: iadd
    //   202: ldc_w 842185476
    //   205: isub
    //   206: lookupswitch default -> 3, -1021183615 -> 139, -606620151 -> 3
    //   232: aload_0
    //   233: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   238: return
    //   239: ldc_w -1127716729
    //   242: ldc_w 268603602
    //   245: iushr
    //   246: ldc_w 2087409737
    //   249: ior
    //   250: ldc_w 2121260235
    //   253: iand
    //   254: istore_3
    //   255: goto -> 181
    //   258: ldc_w 2011521718
    //   261: ldc_w -842994529
    //   264: swap
    //   265: imul
    //   266: ldc_w -657671511
    //   269: ixor
    //   270: istore_3
    //   271: goto -> 72
    //   274: aload_0
    //   275: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   280: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   285: ifnull -> 239
    //   288: aload_0
    //   289: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   294: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   299: ifnonnull -> 124
    //   302: goto -> 239
  }
  
  public void q() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   17: aload_0
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   28: aload_0
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   39: aload_0
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   45: return
  }
  
  @bd
  public void lg(rz paramrz) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   17: ifnonnull -> 21
    //   20: return
    //   21: aload_0
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   32: aload_1
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   43: aload_1
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;II)Lnet/minecraft/class_2818;
    //   59: astore_2
    //   60: aload_0
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   66: aload_0
    //   67: aload_2
    //   68: <illegal opcode> run : (Laj;Lnet/minecraft/class_2818;)Ljava/lang/Runnable;
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    //   78: pop
    //   79: return
  }
  
  @bd
  public void sdw(sgr paramsgr) {
    // Byte code:
    //   0: goto -> 97
    //   3: aload_1
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   14: astore_2
    //   15: aload_1
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   21: astore_3
    //   22: aload_3
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   28: astore #4
    //   30: aload_0
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   41: ifeq -> 272
    //   44: aload #4
    //   46: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   51: if_acmpne -> 272
    //   54: aload_0
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   60: aload_2
    //   61: <illegal opcode> JNT : ()Lqa;
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   71: pop
    //   72: return
    //   73: ldc_w -941552755
    //   76: ldc_w -1200235006
    //   79: ldc_w 1656644768
    //   82: ishr
    //   83: ixor
    //   84: ldc_w -1998510064
    //   87: ior
    //   88: ldc_w -840204688
    //   91: iand
    //   92: istore #6
    //   94: goto -> 342
    //   97: ldc_w 743587564
    //   100: istore #6
    //   102: goto -> 412
    //   105: ldc_w 936035415
    //   108: ldc_w 334490711
    //   111: imul
    //   112: ldc_w 1926890207
    //   115: ior
    //   116: ldc_w 1928991487
    //   119: iand
    //   120: istore #6
    //   122: goto -> 342
    //   125: ldc_w -671423017
    //   128: ldc_w 1931657492
    //   131: imul
    //   132: ldc_w 8515737
    //   135: ior
    //   136: ldc_w 1588460955
    //   139: iand
    //   140: istore #6
    //   142: goto -> 342
    //   145: aload_0
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   156: ifeq -> 73
    //   159: aload #4
    //   161: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   166: if_acmpne -> 73
    //   169: aload_2
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   175: istore #5
    //   177: iload #5
    //   179: aload_0
    //   180: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   185: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   190: if_icmplt -> 73
    //   193: iload #5
    //   195: aload_0
    //   196: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   201: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   206: if_icmpgt -> 73
    //   209: aload_0
    //   210: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   215: aload_2
    //   216: <illegal opcode> JNT : ()Lqa;
    //   221: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   226: pop
    //   227: return
    //   228: aload_0
    //   229: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   239: ifeq -> 125
    //   242: aload_0
    //   243: aload #4
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   250: ifeq -> 125
    //   253: aload_0
    //   254: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   259: aload_2
    //   260: <illegal opcode> JNT : ()Lqa;
    //   265: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   270: pop
    //   271: return
    //   272: ldc_w -199397526
    //   275: ldc_w -767134803
    //   278: swap
    //   279: iadd
    //   280: ldc_w 1217153770
    //   283: ior
    //   284: ldc_w 1569549038
    //   287: iand
    //   288: istore #6
    //   290: goto -> 342
    //   293: aload_0
    //   294: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   299: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   304: ifeq -> 105
    //   307: aload_0
    //   308: aload_3
    //   309: aload_2
    //   310: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Z
    //   320: ifeq -> 105
    //   323: aload_0
    //   324: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   329: aload_2
    //   330: <illegal opcode> JNT : ()Lqa;
    //   335: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   340: pop
    //   341: return
    //   342: iload #6
    //   344: ldc_w 280255325
    //   347: iadd
    //   348: ldc_w 145913586
    //   351: ixor
    //   352: ldc_w 1548016453
    //   355: ixor
    //   356: ldc_w 401894987
    //   359: iadd
    //   360: ldc_w 180537002
    //   363: ixor
    //   364: ldc_w 923851208
    //   367: isub
    //   368: lookupswitch default -> 228, -1367421516 -> 228, -195542235 -> 145, 507168606 -> 427, 1904498119 -> 293
    //   412: aload_0
    //   413: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   418: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   423: ifnonnull -> 3
    //   426: return
    //   427: aload_0
    //   428: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   433: aload_2
    //   434: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   439: pop
    //   440: return
  }
  
  @bd
  public void jw(wy paramwy) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: aload_1
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   13: aload_0
    //   14: aload_1
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   20: return
  }
  
  public void su(class_2818 paramclass_2818) {
    // Byte code:
    //   0: goto -> 78
    //   3: iload #12
    //   5: bipush #16
    //   7: if_icmpge -> 781
    //   10: iconst_0
    //   11: istore #13
    //   13: goto -> 303
    //   16: iinc #9, 1
    //   19: goto -> 765
    //   22: iload_3
    //   23: iload #9
    //   25: iadd
    //   26: iconst_4
    //   27: ishl
    //   28: istore #11
    //   30: iconst_0
    //   31: istore #12
    //   33: goto -> 3
    //   36: ldc_w -898716399
    //   39: ldc_w -1980935846
    //   42: iadd
    //   43: ldc_w -1997654899
    //   46: ixor
    //   47: istore #19
    //   49: goto -> 524
    //   52: ldc_w -1232113858
    //   55: ldc_w -2131318376
    //   58: ishr
    //   59: ldc_w -1878910975
    //   62: ior
    //   63: ldc_w -1611252343
    //   66: iand
    //   67: istore #19
    //   69: goto -> 448
    //   72: iinc #14, 1
    //   75: goto -> 36
    //   78: ldc_w 444709249
    //   81: istore #19
    //   83: goto -> 644
    //   86: ldc_w 704745880
    //   89: ldc_w 1972869223
    //   92: swap
    //   93: ixor
    //   94: ldc_w -1732852750
    //   97: ixor
    //   98: istore #19
    //   100: goto -> 576
    //   103: aload_0
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   114: ifeq -> 52
    //   117: aload #16
    //   119: instanceof net/minecraft/class_2393
    //   122: ifeq -> 52
    //   125: aload #15
    //   127: <illegal opcode> JNT : ()Lnet/minecraft/class_2758;
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   137: checkcast java/lang/Integer
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   145: bipush #25
    //   147: if_icmpne -> 52
    //   150: iinc #8, 1
    //   153: goto -> 52
    //   156: iload #9
    //   158: aload_2
    //   159: arraylength
    //   160: if_icmpge -> 665
    //   163: aload_2
    //   164: iload #9
    //   166: aaload
    //   167: astore #10
    //   169: aload #10
    //   171: ifnull -> 781
    //   174: aload #10
    //   176: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   181: ifeq -> 1035
    //   184: goto -> 781
    //   187: iinc #12, 1
    //   190: goto -> 3
    //   193: aload_0
    //   194: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   199: aload #6
    //   201: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   206: pop
    //   207: goto -> 86
    //   210: aload_0
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   221: aload #6
    //   223: aload #7
    //   225: <illegal opcode> test : (Lnet/minecraft/class_1923;Ljava/util/Map;)Ljava/util/function/Predicate;
    //   230: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   235: pop
    //   236: aload_0
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   242: aload #7
    //   244: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   249: aload_0
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   255: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   260: ifeq -> 956
    //   263: iload #8
    //   265: bipush #10
    //   267: if_icmplt -> 956
    //   270: aload_0
    //   271: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   276: aload #6
    //   278: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   283: pop
    //   284: goto -> 86
    //   287: ldc_w -863332684
    //   290: ldc_w -342937564
    //   293: iadd
    //   294: ldc_w -860652343
    //   297: ixor
    //   298: istore #19
    //   300: goto -> 1091
    //   303: ldc_w 661310832
    //   306: ldc_w -921318751
    //   309: swap
    //   310: iushr
    //   311: ldc_w -33112294
    //   314: ixor
    //   315: istore #19
    //   317: goto -> 801
    //   320: iload #14
    //   322: bipush #16
    //   324: if_icmpge -> 936
    //   327: aload #10
    //   329: iload #12
    //   331: iload #14
    //   333: iload #13
    //   335: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_2680;
    //   340: astore #15
    //   342: aload #15
    //   344: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   349: astore #16
    //   351: iload #4
    //   353: iload #12
    //   355: iadd
    //   356: iload #11
    //   358: iload #14
    //   360: iadd
    //   361: iload #5
    //   363: iload #13
    //   365: iadd
    //   366: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   371: checkcast net/minecraft/class_2338
    //   374: astore #17
    //   376: aload_0
    //   377: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   382: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   387: ifeq -> 1074
    //   390: aload #16
    //   392: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   397: if_acmpne -> 1074
    //   400: aload #7
    //   402: aload #17
    //   404: <illegal opcode> JNT : ()Lqa;
    //   409: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   414: pop
    //   415: goto -> 1074
    //   418: return
    //   419: iload #13
    //   421: bipush #16
    //   423: if_icmpge -> 432
    //   426: iconst_0
    //   427: istore #14
    //   429: goto -> 36
    //   432: ldc_w -758803446
    //   435: ldc_w 150139664
    //   438: ixor
    //   439: ldc_w 581080686
    //   442: ixor
    //   443: istore #19
    //   445: goto -> 801
    //   448: iload #19
    //   450: ldc_w 809622234
    //   453: isub
    //   454: ldc_w 1873272633
    //   457: ixor
    //   458: ldc_w 1819666031
    //   461: ixor
    //   462: ldc_w 1526557780
    //   465: isub
    //   466: ldc_w 340329445
    //   469: iadd
    //   470: ldc_w 309499152
    //   473: isub
    //   474: lookupswitch default -> 72, -1951448863 -> 972, -746413706 -> 1144, -203254629 -> 682, 322920050 -> 72, 1138258488 -> 103
    //   524: iload #19
    //   526: ldc_w 1121856777
    //   529: iadd
    //   530: ldc_w 658399623
    //   533: iadd
    //   534: ldc_w 2025027985
    //   537: ixor
    //   538: ldc_w 1969571570
    //   541: isub
    //   542: ldc_w 326954675
    //   545: iadd
    //   546: ldc_w 608261248
    //   549: ixor
    //   550: lookupswitch default -> 1029, -1444311955 -> 1029, -130442200 -> 320
    //   576: iload #19
    //   578: ldc_w 783345366
    //   581: ixor
    //   582: ldc_w 2105882721
    //   585: ixor
    //   586: ldc_w 1343002903
    //   589: ixor
    //   590: ldc_w 1733474677
    //   593: isub
    //   594: ldc_w 1789545180
    //   597: isub
    //   598: ldc_w 362826804
    //   601: ixor
    //   602: lookupswitch default -> 210, -1195423445 -> 156, -407059096 -> 418, -32581978 -> 210, 2055461375 -> 193
    //   644: aload_0
    //   645: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   650: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   655: ifnull -> 287
    //   658: aload_1
    //   659: ifnonnull -> 1058
    //   662: goto -> 287
    //   665: ldc_w 133922807
    //   668: ldc_w 1035781271
    //   671: ishl
    //   672: ldc_w 1158863171
    //   675: ixor
    //   676: istore #19
    //   678: goto -> 576
    //   681: return
    //   682: aload_0
    //   683: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   688: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   693: ifeq -> 1015
    //   696: aload #16
    //   698: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   703: if_acmpne -> 1015
    //   706: aload #17
    //   708: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   713: istore #18
    //   715: iload #18
    //   717: aload_0
    //   718: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   723: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   728: if_icmplt -> 1015
    //   731: iload #18
    //   733: aload_0
    //   734: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   739: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   744: if_icmpgt -> 1015
    //   747: aload #7
    //   749: aload #17
    //   751: <illegal opcode> JNT : ()Lqa;
    //   756: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   761: pop
    //   762: goto -> 1015
    //   765: ldc_w -1792705521
    //   768: ldc_w 121983784
    //   771: iushr
    //   772: ldc_w 2091936684
    //   775: ixor
    //   776: istore #19
    //   778: goto -> 576
    //   781: ldc_w -2039132493
    //   784: ldc_w 944446042
    //   787: ishr
    //   788: ldc_w 1476415500
    //   791: ior
    //   792: ldc_w 2013689070
    //   795: iand
    //   796: istore #19
    //   798: goto -> 1208
    //   801: iload #19
    //   803: ldc_w 240962176
    //   806: ixor
    //   807: ldc_w 784301623
    //   810: isub
    //   811: ldc_w 1929652501
    //   814: isub
    //   815: ldc_w 837269978
    //   818: iadd
    //   819: ldc_w 694489709
    //   822: iadd
    //   823: ldc_w 1423784053
    //   826: ixor
    //   827: lookupswitch default -> 187, -460367718 -> 187, -46212609 -> 419
    //   852: ldc_w -2060792017
    //   855: dup
    //   856: ishl
    //   857: ldc_w 1892835856
    //   860: ixor
    //   861: istore #19
    //   863: goto -> 448
    //   866: aload_1
    //   867: <illegal opcode> JNT : (Ljava/lang/Object;)[Lnet/minecraft/class_2826;
    //   872: checkcast [Lnet/minecraft/class_2826;
    //   875: astore_2
    //   876: aload_1
    //   877: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   882: istore_3
    //   883: aload_1
    //   884: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   889: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   894: istore #4
    //   896: aload_1
    //   897: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   902: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   907: istore #5
    //   909: aload_1
    //   910: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   915: astore #6
    //   917: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   922: checkcast java/util/HashMap
    //   925: astore #7
    //   927: iconst_0
    //   928: istore #8
    //   930: iconst_0
    //   931: istore #9
    //   933: goto -> 765
    //   936: ldc_w 1802861051
    //   939: ldc_w 1870934209
    //   942: imul
    //   943: ldc_w 687978541
    //   946: ior
    //   947: ldc_w 755481453
    //   950: iand
    //   951: istore #19
    //   953: goto -> 524
    //   956: ldc_w 2137312255
    //   959: ldc_w -1072361621
    //   962: ishl
    //   963: ldc_w 1682318780
    //   966: ixor
    //   967: istore #19
    //   969: goto -> 576
    //   972: aload_0
    //   973: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   978: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   983: ifeq -> 1194
    //   986: aload_0
    //   987: aload #16
    //   989: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   994: ifeq -> 1194
    //   997: aload #7
    //   999: aload #17
    //   1001: <illegal opcode> JNT : ()Lqa;
    //   1006: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1011: pop
    //   1012: goto -> 1194
    //   1015: ldc_w 1349098327
    //   1018: dup
    //   1019: imul
    //   1020: ldc_w 1948120556
    //   1023: ixor
    //   1024: istore #19
    //   1026: goto -> 448
    //   1029: iinc #13, 1
    //   1032: goto -> 303
    //   1035: ldc_w -1927648138
    //   1038: ldc_w -1653774280
    //   1041: dup2
    //   1042: iadd
    //   1043: ior
    //   1044: iadd
    //   1045: ldc_w -1601432981
    //   1048: ior
    //   1049: ldc_w -440413573
    //   1052: iand
    //   1053: istore #19
    //   1055: goto -> 1208
    //   1058: ldc_w 969453817
    //   1061: ldc_w 869425816
    //   1064: iand
    //   1065: ldc_w 1627841223
    //   1068: ixor
    //   1069: istore #19
    //   1071: goto -> 1091
    //   1074: ldc_w 325961868
    //   1077: dup
    //   1078: dup2
    //   1079: ixor
    //   1080: ishr
    //   1081: ishr
    //   1082: ldc_w 2132586746
    //   1085: ixor
    //   1086: istore #19
    //   1088: goto -> 448
    //   1091: iload #19
    //   1093: ldc_w 1299373738
    //   1096: isub
    //   1097: ldc_w 2036587305
    //   1100: isub
    //   1101: ldc_w 1409536606
    //   1104: iadd
    //   1105: ldc_w 1256612135
    //   1108: isub
    //   1109: ldc_w 1217362244
    //   1112: iadd
    //   1113: ldc_w 693546224
    //   1116: isub
    //   1117: lookupswitch default -> 681, -1304017385 -> 866, -701874743 -> 681
    //   1144: aload_0
    //   1145: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1150: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1155: ifeq -> 852
    //   1158: aload_0
    //   1159: aload #15
    //   1161: aload #17
    //   1163: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1168: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Z
    //   1173: ifeq -> 852
    //   1176: aload #7
    //   1178: aload #17
    //   1180: <illegal opcode> JNT : ()Lqa;
    //   1185: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1190: pop
    //   1191: goto -> 852
    //   1194: ldc_w -361280741
    //   1197: dup
    //   1198: iand
    //   1199: ldc_w 622361248
    //   1202: ixor
    //   1203: istore #19
    //   1205: goto -> 448
    //   1208: iload #19
    //   1210: ldc_w 2133309195
    //   1213: isub
    //   1214: ldc_w 231068290
    //   1217: isub
    //   1218: ldc_w 1175832341
    //   1221: ixor
    //   1222: ldc_w 1401616452
    //   1225: ixor
    //   1226: ldc_w 408284395
    //   1229: iadd
    //   1230: ldc_w 1967001862
    //   1233: iadd
    //   1234: lookupswitch default -> 22, -1944333825 -> 16, -623643216 -> 22
  }
  
  public boolean yh(class_2680 paramclass_2680, int paramInt) {
    // Byte code:
    //   0: goto -> 346
    //   3: aload_1
    //   4: <illegal opcode> JNT : ()Lnet/minecraft/class_2754;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   14: ifne -> 224
    //   17: iconst_0
    //   18: ireturn
    //   19: ldc_w -1945482184
    //   22: ldc_w 309654711
    //   25: iushr
    //   26: ldc_w -1009909595
    //   29: ixor
    //   30: istore #5
    //   32: goto -> 172
    //   35: ireturn
    //   36: ldc_w 1282768936
    //   39: ldc_w 25731976
    //   42: ior
    //   43: ldc_w 437533778
    //   46: ior
    //   47: ldc_w -1172882090
    //   50: iand
    //   51: istore #5
    //   53: goto -> 240
    //   56: ldc_w -1518473068
    //   59: ldc_w 1179662595
    //   62: ixor
    //   63: ldc_w -792411535
    //   66: ixor
    //   67: istore #5
    //   69: goto -> 240
    //   72: iconst_0
    //   73: ireturn
    //   74: aload_1
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   80: astore #4
    //   82: aload #4
    //   84: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   89: if_acmpeq -> 19
    //   92: aload #4
    //   94: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   99: if_acmpeq -> 19
    //   102: aload #4
    //   104: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   109: if_acmpeq -> 19
    //   112: aload #4
    //   114: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   119: if_acmpeq -> 19
    //   122: aload #4
    //   124: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   129: if_acmpne -> 330
    //   132: goto -> 19
    //   135: iload_2
    //   136: aload_0
    //   137: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   147: if_icmplt -> 36
    //   150: iload_2
    //   151: aload_0
    //   152: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   157: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   162: if_icmple -> 56
    //   165: goto -> 36
    //   168: iconst_0
    //   169: goto -> 35
    //   172: iload #5
    //   174: ldc_w 1564415343
    //   177: isub
    //   178: ldc_w 851388532
    //   181: isub
    //   182: ldc_w 1520193220
    //   185: iadd
    //   186: ldc_w 1628893499
    //   189: isub
    //   190: ldc_w 1666918324
    //   193: isub
    //   194: ldc_w 875850248
    //   197: iadd
    //   198: lookupswitch default -> 326, -30514249 -> 326, 105390378 -> 168
    //   224: ldc_w -1507464032
    //   227: ldc_w 361041233
    //   230: isub
    //   231: ldc_w -1009701972
    //   234: ixor
    //   235: istore #5
    //   237: goto -> 240
    //   240: iload #5
    //   242: ldc_w 2057124013
    //   245: ixor
    //   246: ldc_w 578961306
    //   249: isub
    //   250: ldc_w 2071040165
    //   253: iadd
    //   254: ldc_w 62339193
    //   257: ixor
    //   258: ldc_w 860201854
    //   261: isub
    //   262: ldc_w 600929408
    //   265: ixor
    //   266: lookupswitch default -> 3, -1532248203 -> 72, 1298033713 -> 3, 1844770082 -> 300
    //   300: aload_1
    //   301: <illegal opcode> JNT : ()Lnet/minecraft/class_2754;
    //   306: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Comparable;
    //   311: checkcast net/minecraft/class_2350$class_2351
    //   314: astore_3
    //   315: aload_3
    //   316: <illegal opcode> JNT : ()Lnet/minecraft/class_2350$class_2351;
    //   321: if_acmpne -> 74
    //   324: iconst_0
    //   325: ireturn
    //   326: iconst_1
    //   327: goto -> 35
    //   330: ldc_w -777639679
    //   333: ldc_w 1137397951
    //   336: iadd
    //   337: ldc_w -560544016
    //   340: ixor
    //   341: istore #5
    //   343: goto -> 172
    //   346: ldc_w -1862640781
    //   349: istore #5
    //   351: goto -> 135
  }
  
  public boolean cm(class_2248 paramclass_2248) {
    int i = 2106992837;
    if (paramclass_2248 instanceof net.minecraft.class_2541 || paramclass_2248 instanceof net.minecraft.class_4777 || paramclass_2248 instanceof net.minecraft.class_4950 || paramclass_2248 instanceof net.minecraft.class_4776 || paramclass_2248 instanceof net.minecraft.class_4951) {
      i = (0xAEEFB6F7 | 0x3D92D352 | 0xC4462500) & 0xF45737D8;
    } else {
      i = (822993758 >> 38835268 | 0x2CA32228) & 0x3DF777EE;
    } 
    switch (i + 255562682 - 442441572 + 1653245935 ^ 0x37B2177C ^ 0x3CFAC7A5 ^ 0x5AB54094) {
      default:
      
      case 440640600:
        break;
    } 
  }
  
  public pw oib(qa paramqa, int paramInt) {
    // Byte code:
    //   0: goto -> 300
    //   3: iload_3
    //   4: ldc_w 47868859
    //   7: isub
    //   8: ldc_w 1066875330
    //   11: iadd
    //   12: ldc_w 93393818
    //   15: isub
    //   16: ldc_w 647560369
    //   19: isub
    //   20: ldc_w 1668964251
    //   23: isub
    //   24: ldc_w 2082096189
    //   27: ixor
    //   28: lookupswitch default -> 270, -313273527 -> 202, 1189047856 -> 307, 1400709696 -> 252, 1765552904 -> 80, 1873567554 -> 270
    //   80: sipush #180
    //   83: iconst_0
    //   84: sipush #255
    //   87: iload_2
    //   88: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   93: checkcast pw
    //   96: goto -> 269
    //   99: aload_1
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   105: ldc_w 776003377
    //   108: isub
    //   109: ldc_w 280792436
    //   112: isub
    //   113: ldc_w 449946954
    //   116: ixor
    //   117: ldc_w 2069655589
    //   120: iadd
    //   121: ldc_w 426036186
    //   124: isub
    //   125: ldc_w 887434997
    //   128: isub
    //   129: lookupswitch default -> 189, 149269351 -> 172, 149269354 -> 221, 149269356 -> 281, 149269357 -> 238
    //   172: ldc_w -294227326
    //   175: dup
    //   176: ior
    //   177: ldc_w -469685933
    //   180: ior
    //   181: ldc_w -440845993
    //   184: iand
    //   185: istore_3
    //   186: goto -> 3
    //   189: ldc_w -213169827
    //   192: dup
    //   193: iushr
    //   194: ldc_w 1721613657
    //   197: ixor
    //   198: istore_3
    //   199: goto -> 3
    //   202: iconst_0
    //   203: sipush #200
    //   206: sipush #255
    //   209: iload_2
    //   210: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   215: checkcast pw
    //   218: goto -> 269
    //   221: ldc_w -959236187
    //   224: dup
    //   225: ior
    //   226: ldc_w 672008208
    //   229: ior
    //   230: ldc_w 1762564436
    //   233: iand
    //   234: istore_3
    //   235: goto -> 3
    //   238: ldc_w 1702045418
    //   241: dup
    //   242: swap
    //   243: ishr
    //   244: ldc_w -2108271467
    //   247: ixor
    //   248: istore_3
    //   249: goto -> 3
    //   252: iconst_0
    //   253: sipush #255
    //   256: iconst_0
    //   257: iload_2
    //   258: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   263: checkcast pw
    //   266: goto -> 269
    //   269: areturn
    //   270: aconst_null
    //   271: aconst_null
    //   272: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   277: checkcast java/lang/MatchException
    //   280: athrow
    //   281: ldc_w -651669746
    //   284: dup
    //   285: dup_x1
    //   286: iand
    //   287: iushr
    //   288: ldc_w -1918071828
    //   291: ior
    //   292: ldc_w -307438612
    //   295: iand
    //   296: istore_3
    //   297: goto -> 3
    //   300: ldc_w 1991286474
    //   303: istore_3
    //   304: goto -> 99
    //   307: sipush #255
    //   310: iconst_0
    //   311: sipush #255
    //   314: iload_2
    //   315: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   320: checkcast pw
    //   323: goto -> 269
  }
  
  public pw zn(w paramw, int paramInt) {
    // Byte code:
    //   0: goto -> 345
    //   3: ldc_w 1835783444
    //   6: dup
    //   7: iushr
    //   8: ldc_w -1851459073
    //   11: ixor
    //   12: istore_3
    //   13: goto -> 180
    //   16: areturn
    //   17: ldc_w 1355028787
    //   20: dup
    //   21: isub
    //   22: ldc_w -696289149
    //   25: ior
    //   26: ldc_w -33573
    //   29: iand
    //   30: istore_3
    //   31: goto -> 180
    //   34: sipush #255
    //   37: iconst_0
    //   38: iconst_0
    //   39: iload_2
    //   40: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   45: checkcast pw
    //   48: goto -> 16
    //   51: ldc_w -1058805334
    //   54: dup
    //   55: imul
    //   56: ldc_w 711769332
    //   59: ixor
    //   60: istore_3
    //   61: goto -> 180
    //   64: aload_1
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   70: ldc_w 591841155
    //   73: iadd
    //   74: ldc_w 941949742
    //   77: ixor
    //   78: ldc_w 221138464
    //   81: isub
    //   82: ldc_w 30308511
    //   85: ixor
    //   86: ldc_w 223227779
    //   89: iadd
    //   90: ldc_w 985755766
    //   93: isub
    //   94: lookupswitch default -> 330, -494416609 -> 17, -494416607 -> 292, -494416606 -> 311, -494416605 -> 51, -494416604 -> 3
    //   144: sipush #255
    //   147: sipush #165
    //   150: iconst_0
    //   151: iload_2
    //   152: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   157: checkcast pw
    //   160: goto -> 16
    //   163: iconst_0
    //   164: sipush #255
    //   167: iconst_0
    //   168: iload_2
    //   169: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   174: checkcast pw
    //   177: goto -> 16
    //   180: iload_3
    //   181: ldc_w 303885588
    //   184: iadd
    //   185: ldc_w 106944947
    //   188: iadd
    //   189: ldc_w 652625454
    //   192: ixor
    //   193: ldc_w 606495055
    //   196: iadd
    //   197: ldc_w 1615831702
    //   200: isub
    //   201: ldc_w 631693628
    //   204: isub
    //   205: lookupswitch default -> 144, -1701644595 -> 264, -1409468810 -> 34, 591482723 -> 163, 720855387 -> 144, 1285868674 -> 281, 1716147937 -> 352
    //   264: sipush #255
    //   267: iconst_0
    //   268: iconst_0
    //   269: iload_2
    //   270: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   275: checkcast pw
    //   278: goto -> 16
    //   281: aconst_null
    //   282: aconst_null
    //   283: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   288: checkcast java/lang/MatchException
    //   291: athrow
    //   292: ldc_w -762990
    //   295: ldc_w 631767347
    //   298: isub
    //   299: ldc_w 39079
    //   302: ior
    //   303: ldc_w -945047369
    //   306: iand
    //   307: istore_3
    //   308: goto -> 180
    //   311: ldc_w -1802871948
    //   314: ldc_w -1366207941
    //   317: ishr
    //   318: ldc_w 40910849
    //   321: ior
    //   322: ldc_w -1954909951
    //   325: iand
    //   326: istore_3
    //   327: goto -> 180
    //   330: ldc_w -1241705168
    //   333: ldc_w -1750015197
    //   336: iand
    //   337: ldc_w -442113212
    //   340: ixor
    //   341: istore_3
    //   342: goto -> 180
    //   345: ldc_w -537699367
    //   348: istore_3
    //   349: goto -> 64
    //   352: iconst_0
    //   353: sipush #255
    //   356: iconst_0
    //   357: iload_2
    //   358: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   363: checkcast pw
    //   366: goto -> 16
  }
  
  public void vpn(wy paramwy) {
    // Byte code:
    //   0: goto -> 327
    //   3: return
    //   4: ldc_w 212691013
    //   7: ldc_w 1097911705
    //   10: iadd
    //   11: ldc_w 1243016364
    //   14: ixor
    //   15: istore #12
    //   17: goto -> 650
    //   20: ldc_w -70164304
    //   23: dup
    //   24: iand
    //   25: ldc_w -2049046971
    //   28: ior
    //   29: ldc_w -1210165425
    //   32: iand
    //   33: istore #12
    //   35: goto -> 809
    //   38: aload_0
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   49: ifnull -> 704
    //   52: aload_0
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   63: ifnonnull -> 20
    //   66: goto -> 704
    //   69: aload #6
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   76: checkcast qa
    //   79: astore #10
    //   81: aload_0
    //   82: aload #10
    //   84: aload_0
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Lpw;
    //   100: astore #11
    //   102: aload_1
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   108: aload #7
    //   110: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   115: i2f
    //   116: f2d
    //   117: aload #7
    //   119: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   124: i2f
    //   125: f2d
    //   126: aload #7
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   133: i2f
    //   134: f2d
    //   135: aload #7
    //   137: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   142: i2f
    //   143: fconst_1
    //   144: fadd
    //   145: f2d
    //   146: aload #7
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   153: i2f
    //   154: fconst_1
    //   155: fadd
    //   156: f2d
    //   157: aload #7
    //   159: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   164: i2f
    //   165: fconst_1
    //   166: fadd
    //   167: f2d
    //   168: aload #11
    //   170: aload #11
    //   172: <illegal opcode> JNT : ()Ltt;
    //   177: iconst_0
    //   178: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   183: aload_0
    //   184: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   189: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   194: ifeq -> 588
    //   197: aload_1
    //   198: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   203: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   213: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   223: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   228: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   233: aload #7
    //   235: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   240: i2d
    //   241: ldc2_w 0.5
    //   244: dadd
    //   245: d2f
    //   246: f2d
    //   247: aload #7
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   254: i2d
    //   255: ldc2_w 0.5
    //   258: dadd
    //   259: d2f
    //   260: f2d
    //   261: aload #7
    //   263: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   268: i2d
    //   269: ldc2_w 0.5
    //   272: dadd
    //   273: d2f
    //   274: f2d
    //   275: aload_0
    //   276: aload #10
    //   278: sipush #255
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Lpw;
    //   286: aload_0
    //   287: aload #10
    //   289: sipush #255
    //   292: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Lpw;
    //   297: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;)V
    //   302: goto -> 588
    //   305: ldc_w 1485803759
    //   308: ldc_w -227387284
    //   311: dup
    //   312: ixor
    //   313: iand
    //   314: ldc_w 1996724310
    //   317: ior
    //   318: ldc_w -134219042
    //   321: iand
    //   322: istore #12
    //   324: goto -> 650
    //   327: ldc_w -1329569739
    //   330: istore #12
    //   332: goto -> 38
    //   335: aload_0
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   341: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   346: ifeq -> 572
    //   349: aload_0
    //   350: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   355: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   360: ifeq -> 572
    //   363: return
    //   364: aload_1
    //   365: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   370: aload #7
    //   372: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   377: i2d
    //   378: ldc2_w 63.0
    //   381: aload #7
    //   383: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   388: i2d
    //   389: aload #7
    //   391: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   396: bipush #16
    //   398: iadd
    //   399: i2d
    //   400: ldc2_w 63.0
    //   403: aload #7
    //   405: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   410: bipush #16
    //   412: iadd
    //   413: i2d
    //   414: aload #5
    //   416: aload #5
    //   418: <illegal opcode> JNT : ()Ltt;
    //   423: iconst_0
    //   424: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   429: goto -> 432
    //   432: aload #6
    //   434: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   439: ifeq -> 649
    //   442: aload #6
    //   444: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   449: checkcast net/minecraft/class_1923
    //   452: astore #7
    //   454: aload #7
    //   456: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   461: iload_2
    //   462: isub
    //   463: <illegal opcode> JNT : (I)I
    //   468: iload #4
    //   470: if_icmpgt -> 432
    //   473: aload #7
    //   475: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   480: iload_3
    //   481: isub
    //   482: <illegal opcode> JNT : (I)I
    //   487: iload #4
    //   489: if_icmple -> 364
    //   492: goto -> 432
    //   495: aload_0
    //   496: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   501: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   506: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   511: iconst_4
    //   512: ishr
    //   513: istore_2
    //   514: aload_0
    //   515: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   520: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   525: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   530: iconst_4
    //   531: ishr
    //   532: istore_3
    //   533: aload_0
    //   534: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   539: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_315;
    //   544: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   549: istore #4
    //   551: aload_0
    //   552: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   557: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   562: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   567: astore #5
    //   569: goto -> 4
    //   572: ldc_w 226171923
    //   575: ldc_w 2146773368
    //   578: ishr
    //   579: ldc_w 124074207
    //   582: ixor
    //   583: istore #12
    //   585: goto -> 809
    //   588: goto -> 4
    //   591: aload_0
    //   592: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   597: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   602: ifeq -> 649
    //   605: iconst_0
    //   606: sipush #255
    //   609: sipush #255
    //   612: aload_0
    //   613: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   618: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   623: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   628: checkcast pw
    //   631: astore #5
    //   633: aload_0
    //   634: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   639: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   644: astore #6
    //   646: goto -> 432
    //   649: return
    //   650: iload #12
    //   652: ldc_w 1818261247
    //   655: ixor
    //   656: ldc_w 1015927292
    //   659: ixor
    //   660: ldc_w 1590470
    //   663: ixor
    //   664: ldc_w 661536113
    //   667: isub
    //   668: ldc_w 1296643193
    //   671: iadd
    //   672: ldc_w 1151079899
    //   675: ixor
    //   676: lookupswitch default -> 722, 156067648 -> 591, 1044653156 -> 722
    //   704: ldc_w 768473350
    //   707: dup
    //   708: ishr
    //   709: ldc_w 1813119076
    //   712: ior
    //   713: ldc_w 1836223087
    //   716: iand
    //   717: istore #12
    //   719: goto -> 809
    //   722: aload #5
    //   724: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   729: ifeq -> 305
    //   732: aload #5
    //   734: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   739: checkcast java/util/Map$Entry
    //   742: astore #6
    //   744: aload #6
    //   746: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   751: checkcast net/minecraft/class_2338
    //   754: astore #7
    //   756: aload #7
    //   758: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   763: iconst_4
    //   764: ishr
    //   765: istore #8
    //   767: aload #7
    //   769: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   774: iconst_4
    //   775: ishr
    //   776: istore #9
    //   778: iload #8
    //   780: iload_2
    //   781: isub
    //   782: <illegal opcode> JNT : (I)I
    //   787: iload #4
    //   789: if_icmpgt -> 4
    //   792: iload #9
    //   794: iload_3
    //   795: isub
    //   796: <illegal opcode> JNT : (I)I
    //   801: iload #4
    //   803: if_icmple -> 69
    //   806: goto -> 4
    //   809: iload #12
    //   811: ldc_w 715978454
    //   814: ixor
    //   815: ldc_w 270037159
    //   818: isub
    //   819: ldc_w 1737996180
    //   822: ixor
    //   823: ldc_w 1405093239
    //   826: isub
    //   827: ldc_w 1267068045
    //   830: iadd
    //   831: ldc_w 1311168364
    //   834: ixor
    //   835: lookupswitch default -> 335, -1397376798 -> 335, 116510169 -> 3, 1070204595 -> 495
  }
  
  public void zps(wy paramwy) {
    // Byte code:
    //   0: goto -> 825
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Iterable;
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   35: astore_2
    //   36: goto -> 243
    //   39: ldc_w -1769712752
    //   42: dup
    //   43: iushr
    //   44: ldc_w -45743774
    //   47: ior
    //   48: ldc_w -2745989
    //   51: iand
    //   52: istore #8
    //   54: goto -> 631
    //   57: iload #8
    //   59: ldc_w 1531966069
    //   62: isub
    //   63: ldc_w 2033663940
    //   66: iadd
    //   67: ldc_w 140935267
    //   70: iadd
    //   71: ldc_w 912469150
    //   74: isub
    //   75: ldc_w 799275336
    //   78: iadd
    //   79: ldc_w 487894257
    //   82: iadd
    //   83: lookupswitch default -> 212, -1398826116 -> 212, -888878672 -> 833, -596965184 -> 319, 2056873694 -> 127
    //   124: goto -> 243
    //   127: aload_0
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   138: ifeq -> 263
    //   141: aload_3
    //   142: instanceof net/minecraft/class_1604
    //   145: ifeq -> 263
    //   148: <illegal opcode> JNT : ()Lw;
    //   153: astore #4
    //   155: goto -> 263
    //   158: iload #8
    //   160: ldc_w 1120208270
    //   163: ixor
    //   164: ldc_w 394981097
    //   167: iadd
    //   168: ldc_w 941626693
    //   171: ixor
    //   172: ldc_w 466226311
    //   175: iadd
    //   176: ldc_w 1446792775
    //   179: iadd
    //   180: ldc_w 1068546044
    //   183: ixor
    //   184: lookupswitch default -> 3, -1116159789 -> 3, 1435978768 -> 277
    //   212: aload_0
    //   213: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   223: ifeq -> 278
    //   226: aload_3
    //   227: instanceof net/minecraft/class_1646
    //   230: ifeq -> 278
    //   233: <illegal opcode> JNT : ()Lw;
    //   238: astore #4
    //   240: goto -> 263
    //   243: ldc_w -2099784747
    //   246: ldc_w 2141432100
    //   249: iushr
    //   250: ldc_w -509931447
    //   253: ior
    //   254: ldc_w -509628049
    //   257: iand
    //   258: istore #8
    //   260: goto -> 700
    //   263: ldc_w -782025558
    //   266: dup
    //   267: ixor
    //   268: ldc_w 2091285548
    //   271: ixor
    //   272: istore #8
    //   274: goto -> 631
    //   277: return
    //   278: ldc_w 1369981389
    //   281: ldc_w -1946924546
    //   284: ixor
    //   285: ldc_w -1648115391
    //   288: ior
    //   289: ldc_w -1075322369
    //   292: iand
    //   293: istore #8
    //   295: goto -> 57
    //   298: return
    //   299: ldc_w 263011549
    //   302: ldc_w -536048280
    //   305: ixor
    //   306: ldc_w 217859083
    //   309: ior
    //   310: ldc_w 1878809711
    //   313: iand
    //   314: istore #8
    //   316: goto -> 57
    //   319: aload_0
    //   320: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   325: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   330: ifeq -> 864
    //   333: aload_3
    //   334: instanceof net/minecraft/class_1641
    //   337: ifeq -> 864
    //   340: <illegal opcode> JNT : ()Lw;
    //   345: astore #4
    //   347: goto -> 263
    //   350: aload #4
    //   352: ifnull -> 39
    //   355: aload_0
    //   356: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   361: aload_3
    //   362: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   367: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   372: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   377: pop
    //   378: aload_3
    //   379: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_238;
    //   384: astore #5
    //   386: aload_0
    //   387: aload #4
    //   389: aload_0
    //   390: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   395: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   400: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Lpw;
    //   405: astore #6
    //   407: aload_1
    //   408: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   413: aload #5
    //   415: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   420: aload #5
    //   422: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   427: aload #5
    //   429: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   434: aload #5
    //   436: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   441: aload #5
    //   443: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   448: aload #5
    //   450: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   455: aload #6
    //   457: aload #6
    //   459: <illegal opcode> JNT : ()Ltt;
    //   464: iconst_0
    //   465: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   470: aload_0
    //   471: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   476: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   481: ifeq -> 39
    //   484: aload_3
    //   485: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_243;
    //   490: dconst_0
    //   491: aload_3
    //   492: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   497: fconst_2
    //   498: fdiv
    //   499: f2d
    //   500: dconst_0
    //   501: <illegal opcode> JNT : (Ljava/lang/Object;DDD)Lnet/minecraft/class_243;
    //   506: astore #7
    //   508: aload_1
    //   509: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   514: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   519: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   524: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   529: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   534: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   539: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   544: aload #7
    //   546: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   551: aload #7
    //   553: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   558: aload #7
    //   560: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   565: aload_0
    //   566: aload #4
    //   568: sipush #255
    //   571: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Lpw;
    //   576: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;)V
    //   581: goto -> 39
    //   584: aload_0
    //   585: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   590: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   595: ifnull -> 878
    //   598: aload_0
    //   599: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   604: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   609: ifnonnull -> 684
    //   612: goto -> 878
    //   615: ldc_w 1932474045
    //   618: ldc_w 1042822519
    //   621: ishr
    //   622: ldc_w -1236203775
    //   625: ixor
    //   626: istore #8
    //   628: goto -> 700
    //   631: iload #8
    //   633: ldc_w 1871913018
    //   636: isub
    //   637: ldc_w 1798512075
    //   640: iadd
    //   641: ldc_w 1545532987
    //   644: isub
    //   645: ldc_w 110993772
    //   648: iadd
    //   649: ldc_w 8445310
    //   652: isub
    //   653: ldc_w 1505653404
    //   656: ixor
    //   657: lookupswitch default -> 350, -77746630 -> 124, 2079995372 -> 350
    //   684: ldc_w 402451023
    //   687: ldc_w -625541853
    //   690: ior
    //   691: ldc_w -1939021606
    //   694: ixor
    //   695: istore #8
    //   697: goto -> 158
    //   700: iload #8
    //   702: ldc_w 1800100776
    //   705: ixor
    //   706: ldc_w 1115291562
    //   709: ixor
    //   710: ldc_w 1412746179
    //   713: isub
    //   714: ldc_w 2612784
    //   717: isub
    //   718: ldc_w 1199178033
    //   721: isub
    //   722: ldc_w 1318820828
    //   725: isub
    //   726: lookupswitch default -> 298, -1259250459 -> 298, -566538641 -> 772
    //   752: ldc_w 660062725
    //   755: ldc_w -1612489779
    //   758: ldc_w 1621319721
    //   761: ishl
    //   762: isub
    //   763: ldc_w 1565931412
    //   766: ixor
    //   767: istore #8
    //   769: goto -> 57
    //   772: aload_2
    //   773: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   778: ifeq -> 615
    //   781: aload_2
    //   782: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   787: checkcast net/minecraft/class_1297
    //   790: astore_3
    //   791: aconst_null
    //   792: astore #4
    //   794: aload_0
    //   795: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   800: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   805: ifeq -> 299
    //   808: aload_3
    //   809: instanceof net/minecraft/class_3989
    //   812: ifeq -> 299
    //   815: <illegal opcode> JNT : ()Lw;
    //   820: astore #4
    //   822: goto -> 263
    //   825: ldc_w 1174419603
    //   828: istore #8
    //   830: goto -> 584
    //   833: aload_0
    //   834: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   839: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   844: ifeq -> 752
    //   847: aload_3
    //   848: instanceof net/minecraft/class_1501
    //   851: ifeq -> 752
    //   854: <illegal opcode> JNT : ()Lw;
    //   859: astore #4
    //   861: goto -> 263
    //   864: ldc_w -516365271
    //   867: dup
    //   868: imul
    //   869: ldc_w 556305650
    //   872: ixor
    //   873: istore #8
    //   875: goto -> 57
    //   878: ldc_w 1370549315
    //   881: ldc_w 902521538
    //   884: ishl
    //   885: ldc_w -365903620
    //   888: ior
    //   889: ldc_w -88096516
    //   892: iand
    //   893: istore #8
    //   895: goto -> 158
  }
  
  static {
    xkm = 10;
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 375
    //   3: iand
    //   4: goto -> 1104
    //   7: iand
    //   8: goto -> 55
    //   11: getstatic aj.fyj : [Ljava/lang/invoke/MethodHandle;
    //   14: iload #10
    //   16: goto -> 1007
    //   19: ixor
    //   20: goto -> 130
    //   23: pop
    //   24: goto -> 899
    //   27: i2c
    //   28: goto -> 1219
    //   31: iand
    //   32: goto -> 397
    //   35: dup
    //   36: goto -> 1069
    //   39: ldc_w 65024
    //   42: goto -> 248
    //   45: ldc_w 2131209312
    //   48: goto -> 488
    //   51: ixor
    //   52: goto -> 113
    //   55: swap
    //   56: dup
    //   57: invokevirtual length : ()I
    //   60: swap
    //   61: dup_x2
    //   62: pop
    //   63: goto -> 453
    //   66: ldc_w 276103714
    //   69: goto -> 981
    //   72: aload_0
    //   73: aload #7
    //   75: aload #5
    //   77: aload #6
    //   79: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   82: goto -> 427
    //   85: dup
    //   86: ldc_w 64512
    //   89: iand
    //   90: bipush #10
    //   92: ishr
    //   93: swap
    //   94: bipush #6
    //   96: ishl
    //   97: ior
    //   98: goto -> 266
    //   101: ishr
    //   102: goto -> 951
    //   105: ior
    //   106: goto -> 369
    //   109: ishl
    //   110: goto -> 503
    //   113: bipush #124
    //   115: goto -> 1075
    //   118: dup
    //   119: dup2_x2
    //   120: pop2
    //   121: dup2_x2
    //   122: dup2_x1
    //   123: pop2
    //   124: invokevirtual setCharAt : (IC)V
    //   127: goto -> 359
    //   130: swap
    //   131: dup
    //   132: invokevirtual length : ()I
    //   135: swap
    //   136: dup_x2
    //   137: pop
    //   138: goto -> 1209
    //   141: iadd
    //   142: goto -> 1038
    //   145: bipush #89
    //   147: goto -> 1065
    //   150: iadd
    //   151: goto -> 933
    //   154: ior
    //   155: goto -> 856
    //   158: ldc_w 62048678
    //   161: goto -> 895
    //   164: i2c
    //   165: goto -> 347
    //   168: ishl
    //   169: goto -> 977
    //   172: aload_3
    //   173: iconst_0
    //   174: aaload
    //   175: checkcast java/lang/Integer
    //   178: invokevirtual intValue : ()I
    //   181: istore #4
    //   183: aload_3
    //   184: iconst_1
    //   185: aaload
    //   186: checkcast java/lang/String
    //   189: new java/lang/StringBuilder
    //   192: dup
    //   193: dup2_x1
    //   194: pop2
    //   195: invokespecial <init> : (Ljava/lang/String;)V
    //   198: ldc_w -1395784832
    //   201: goto -> 711
    //   204: bipush #56
    //   206: iadd
    //   207: goto -> 862
    //   210: ldc_w -1403932652
    //   213: ixor
    //   214: goto -> 733
    //   217: iconst_1
    //   218: goto -> 105
    //   221: ixor
    //   222: goto -> 1025
    //   225: ixor
    //   226: goto -> 771
    //   229: ixor
    //   230: goto -> 919
    //   233: dup
    //   234: ldc_w 49152
    //   237: iand
    //   238: bipush #14
    //   240: ishr
    //   241: swap
    //   242: iconst_2
    //   243: ishl
    //   244: ior
    //   245: goto -> 764
    //   248: iand
    //   249: goto -> 1351
    //   252: ldc_w 1165525965
    //   255: goto -> 999
    //   258: iconst_1
    //   259: goto -> 885
    //   262: iadd
    //   263: goto -> 1161
    //   266: dup
    //   267: ldc_w 65504
    //   270: iand
    //   271: iconst_5
    //   272: ishr
    //   273: swap
    //   274: bipush #11
    //   276: ishl
    //   277: ior
    //   278: goto -> 1083
    //   281: ixor
    //   282: goto -> 914
    //   285: ldc_w 143173777
    //   288: goto -> 1167
    //   291: aload_3
    //   292: iconst_4
    //   293: aaload
    //   294: checkcast java/lang/Integer
    //   297: invokevirtual intValue : ()I
    //   300: istore #10
    //   302: goto -> 11
    //   305: iconst_0
    //   306: goto -> 154
    //   309: aload_0
    //   310: aload #7
    //   312: aload #5
    //   314: aload #6
    //   316: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   319: goto -> 427
    //   322: iconst_0
    //   323: goto -> 1298
    //   326: sipush #182
    //   329: goto -> 281
    //   332: iadd
    //   333: goto -> 552
    //   336: ishr
    //   337: swap
    //   338: bipush #11
    //   340: goto -> 1100
    //   343: ixor
    //   344: goto -> 678
    //   347: dup
    //   348: dup2_x2
    //   349: pop2
    //   350: dup2_x2
    //   351: dup2_x1
    //   352: pop2
    //   353: invokevirtual setCharAt : (IC)V
    //   356: goto -> 23
    //   359: pop
    //   360: goto -> 363
    //   363: ldc_w -691139553
    //   366: goto -> 210
    //   369: ldc_w 225293
    //   372: goto -> 1057
    //   375: goto -> 291
    //   378: iconst_5
    //   379: goto -> 336
    //   382: isub
    //   383: goto -> 826
    //   386: ixor
    //   387: goto -> 465
    //   390: goto -> 831
    //   393: ishl
    //   394: goto -> 1017
    //   397: iconst_3
    //   398: goto -> 1044
    //   401: goto -> 55
    //   404: iadd
    //   405: goto -> 45
    //   408: iadd
    //   409: goto -> 1268
    //   412: dup
    //   413: ldc 65472
    //   415: iand
    //   416: bipush #6
    //   418: ishr
    //   419: swap
    //   420: bipush #10
    //   422: ishl
    //   423: ior
    //   424: goto -> 558
    //   427: dup
    //   428: getstatic aj.fyj : [Ljava/lang/invoke/MethodHandle;
    //   431: swap
    //   432: iload #10
    //   434: goto -> 482
    //   437: ldc_w 65504
    //   440: goto -> 1327
    //   443: bipush #89
    //   445: goto -> 1171
    //   448: bipush #126
    //   450: goto -> 1231
    //   453: dup2
    //   454: if_icmpge -> 612
    //   457: goto -> 842
    //   460: bipush #14
    //   462: goto -> 408
    //   465: ldc_w 228137161
    //   468: goto -> 939
    //   471: new java/lang/UnsupportedOperationException
    //   474: dup
    //   475: ldc_w 'Unsupported handle type!'
    //   478: invokespecial <init> : (Ljava/lang/String;)V
    //   481: athrow
    //   482: ldc_w 177504422
    //   485: goto -> 1198
    //   488: isub
    //   489: goto -> 562
    //   492: ishr
    //   493: goto -> 217
    //   496: sipush #207
    //   499: ixor
    //   500: goto -> 85
    //   503: ior
    //   504: goto -> 777
    //   507: ldc_w 1007652864
    //   510: goto -> 1274
    //   513: ldc_w 1592521330
    //   516: goto -> 905
    //   519: ldc_w 1594639167
    //   522: goto -> 225
    //   525: ixor
    //   526: goto -> 35
    //   529: pop
    //   530: goto -> 726
    //   533: dup
    //   534: ldc_w 57344
    //   537: iand
    //   538: bipush #13
    //   540: ishr
    //   541: swap
    //   542: iconst_3
    //   543: ishl
    //   544: ior
    //   545: goto -> 412
    //   548: dup
    //   549: goto -> 717
    //   552: ldc_w 1797214029
    //   555: goto -> 141
    //   558: i2c
    //   559: goto -> 118
    //   562: lookupswitch default -> 471, 987679928 -> 309, 1173638375 -> 783, 1511969866 -> 309, 1883396345 -> 1181, 2075067753 -> 72
    //   612: pop2
    //   613: invokevirtual toString : ()Ljava/lang/String;
    //   616: iconst_0
    //   617: ldc aj
    //   619: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   622: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   625: astore #7
    //   627: iload #4
    //   629: goto -> 252
    //   632: ixor
    //   633: goto -> 513
    //   636: iadd
    //   637: goto -> 305
    //   640: ishr
    //   641: swap
    //   642: bipush #9
    //   644: goto -> 168
    //   647: isub
    //   648: goto -> 705
    //   651: pop2
    //   652: invokevirtual toString : ()Ljava/lang/String;
    //   655: astore #5
    //   657: aload_3
    //   658: iconst_2
    //   659: aaload
    //   660: checkcast java/lang/String
    //   663: new java/lang/StringBuilder
    //   666: dup
    //   667: dup2_x1
    //   668: pop2
    //   669: invokespecial <init> : (Ljava/lang/String;)V
    //   672: ldc_w -323851866
    //   675: goto -> 722
    //   678: ldc_w 595278326
    //   681: goto -> 1061
    //   684: isub
    //   685: goto -> 947
    //   688: iadd
    //   689: goto -> 971
    //   692: aload_2
    //   693: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   696: goto -> 1313
    //   699: ldc_w 1029867144
    //   702: goto -> 1309
    //   705: ldc_w 1092067856
    //   708: goto -> 386
    //   711: ldc_w -778583119
    //   714: goto -> 101
    //   717: ldc 65408
    //   719: goto -> 1288
    //   722: dup
    //   723: goto -> 1284
    //   726: dup2
    //   727: invokevirtual charAt : (I)C
    //   730: goto -> 1175
    //   733: ldc_w 2057288714
    //   736: ixor
    //   737: goto -> 1254
    //   740: dup
    //   741: goto -> 322
    //   744: ldc_w -417485511
    //   747: goto -> 699
    //   750: bipush #16
    //   752: goto -> 1235
    //   755: goto -> 130
    //   758: if_icmpge -> 651
    //   761: goto -> 989
    //   764: sipush #237
    //   767: isub
    //   768: goto -> 204
    //   771: ldc_w 1087975767
    //   774: goto -> 688
    //   777: sipush #129
    //   780: goto -> 881
    //   783: aload_0
    //   784: aload #7
    //   786: aload #5
    //   788: aload #6
    //   790: ldc aj
    //   792: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   795: goto -> 427
    //   798: ixor
    //   799: goto -> 285
    //   802: isub
    //   803: goto -> 1143
    //   806: iushr
    //   807: goto -> 258
    //   810: ldc_w -398360501
    //   813: goto -> 3
    //   816: ldc_w 79027430
    //   819: goto -> 492
    //   822: dup
    //   823: goto -> 437
    //   826: swap
    //   827: aastore
    //   828: goto -> 692
    //   831: swap
    //   832: dup
    //   833: invokevirtual length : ()I
    //   836: swap
    //   837: dup_x2
    //   838: pop
    //   839: goto -> 1096
    //   842: pop
    //   843: goto -> 1247
    //   846: isub
    //   847: goto -> 507
    //   850: sipush #217
    //   853: goto -> 1021
    //   856: ldc_w 536941505
    //   859: goto -> 7
    //   862: dup
    //   863: ldc_w 49152
    //   866: iand
    //   867: bipush #14
    //   869: ishr
    //   870: swap
    //   871: iconst_2
    //   872: ishl
    //   873: ior
    //   874: goto -> 533
    //   877: ishl
    //   878: goto -> 1335
    //   881: isub
    //   882: goto -> 740
    //   885: ior
    //   886: goto -> 810
    //   889: ldc_w 276103714
    //   892: goto -> 647
    //   895: ixor
    //   896: goto -> 831
    //   899: ldc_w -16552731
    //   902: goto -> 816
    //   905: iadd
    //   906: goto -> 1292
    //   909: bipush #7
    //   911: goto -> 640
    //   914: bipush #66
    //   916: goto -> 525
    //   919: ldc_w 143173777
    //   922: goto -> 957
    //   925: pop
    //   926: goto -> 172
    //   929: ixor
    //   930: goto -> 965
    //   933: ldc_w 1178911902
    //   936: goto -> 798
    //   939: isub
    //   940: goto -> 1331
    //   943: ior
    //   944: goto -> 850
    //   947: dup
    //   948: goto -> 39
    //   951: sipush #-10649
    //   954: goto -> 19
    //   957: isub
    //   958: goto -> 889
    //   961: ixor
    //   962: goto -> 519
    //   965: ldc_w 228137161
    //   968: goto -> 382
    //   971: ldc_w 609441885
    //   974: goto -> 343
    //   977: ior
    //   978: goto -> 448
    //   981: isub
    //   982: goto -> 1278
    //   985: iadd
    //   986: goto -> 755
    //   989: pop
    //   990: goto -> 1202
    //   993: sipush #131
    //   996: goto -> 1323
    //   999: iadd
    //   1000: goto -> 1345
    //   1003: pop
    //   1004: goto -> 744
    //   1007: ldc_w 177504422
    //   1010: goto -> 1079
    //   1013: ishr
    //   1014: goto -> 806
    //   1017: ior
    //   1018: goto -> 443
    //   1021: isub
    //   1022: goto -> 27
    //   1025: ldc_w 1699348173
    //   1028: goto -> 802
    //   1031: sipush #199
    //   1034: iadd
    //   1035: goto -> 1213
    //   1038: ldc_w 1178911902
    //   1041: goto -> 229
    //   1044: ishr
    //   1045: swap
    //   1046: bipush #13
    //   1048: goto -> 877
    //   1051: ldc_w 1699348173
    //   1054: goto -> 846
    //   1057: iand
    //   1058: goto -> 985
    //   1061: isub
    //   1062: goto -> 1149
    //   1065: iadd
    //   1066: goto -> 822
    //   1069: ldc_w 65528
    //   1072: goto -> 31
    //   1075: iadd
    //   1076: goto -> 326
    //   1079: ixor
    //   1080: goto -> 1155
    //   1083: dup
    //   1084: iconst_0
    //   1085: iand
    //   1086: bipush #16
    //   1088: ishr
    //   1089: swap
    //   1090: iconst_0
    //   1091: ishl
    //   1092: ior
    //   1093: goto -> 233
    //   1096: dup2
    //   1097: goto -> 1192
    //   1100: ishl
    //   1101: goto -> 943
    //   1104: iadd
    //   1105: goto -> 390
    //   1108: pop2
    //   1109: invokevirtual toString : ()Ljava/lang/String;
    //   1112: ldc aj
    //   1114: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1117: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1120: astore #6
    //   1122: aload_3
    //   1123: iconst_3
    //   1124: aaload
    //   1125: checkcast java/lang/String
    //   1128: new java/lang/StringBuilder
    //   1131: dup
    //   1132: dup2_x1
    //   1133: pop2
    //   1134: invokespecial <init> : (Ljava/lang/String;)V
    //   1137: ldc_w -1757318541
    //   1140: goto -> 1262
    //   1143: ldc_w 1007652864
    //   1146: goto -> 332
    //   1149: ldc_w 1421008885
    //   1152: goto -> 404
    //   1155: ldc_w 1877641475
    //   1158: goto -> 221
    //   1161: sipush #249
    //   1164: goto -> 684
    //   1167: isub
    //   1168: goto -> 66
    //   1171: ixor
    //   1172: goto -> 548
    //   1175: bipush #112
    //   1177: ixor
    //   1178: goto -> 460
    //   1181: aload_0
    //   1182: aload #7
    //   1184: aload #6
    //   1186: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1189: goto -> 427
    //   1192: if_icmpge -> 1108
    //   1195: goto -> 529
    //   1198: ixor
    //   1199: goto -> 1241
    //   1202: dup2
    //   1203: invokevirtual charAt : (I)C
    //   1206: goto -> 1031
    //   1209: dup2
    //   1210: goto -> 758
    //   1213: sipush #173
    //   1216: goto -> 262
    //   1219: dup
    //   1220: dup2_x2
    //   1221: pop2
    //   1222: dup2_x2
    //   1223: dup2_x1
    //   1224: pop2
    //   1225: invokevirtual setCharAt : (IC)V
    //   1228: goto -> 1003
    //   1231: ixor
    //   1232: goto -> 993
    //   1235: ishr
    //   1236: swap
    //   1237: iconst_0
    //   1238: goto -> 393
    //   1241: ldc_w 1877641475
    //   1244: goto -> 1258
    //   1247: dup2
    //   1248: invokevirtual charAt : (I)C
    //   1251: goto -> 496
    //   1254: iadd
    //   1255: goto -> 401
    //   1258: ixor
    //   1259: goto -> 1051
    //   1262: ldc_w -21292605
    //   1265: goto -> 636
    //   1268: sipush #235
    //   1271: goto -> 51
    //   1274: iadd
    //   1275: goto -> 1339
    //   1278: ldc_w 1092067856
    //   1281: goto -> 929
    //   1284: iushr
    //   1285: goto -> 158
    //   1288: iand
    //   1289: goto -> 909
    //   1292: ldc_w 981751646
    //   1295: goto -> 961
    //   1298: iand
    //   1299: goto -> 750
    //   1302: ishr
    //   1303: swap
    //   1304: bipush #7
    //   1306: goto -> 109
    //   1309: dup
    //   1310: goto -> 1013
    //   1313: astore_0
    //   1314: new java/lang/invoke/MutableCallSite
    //   1317: dup
    //   1318: aload_0
    //   1319: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1322: areturn
    //   1323: iadd
    //   1324: goto -> 164
    //   1327: iand
    //   1328: goto -> 378
    //   1331: aaload
    //   1332: goto -> 1356
    //   1335: ior
    //   1336: goto -> 145
    //   1339: ldc_w 1797214029
    //   1342: goto -> 150
    //   1345: ldc_w 1833274843
    //   1348: goto -> 632
    //   1351: bipush #9
    //   1353: goto -> 1302
    //   1356: dup
    //   1357: ifnonnull -> 427
    //   1360: goto -> 925
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1364
    //   3: ixor
    //   4: goto -> 298
    //   7: isub
    //   8: goto -> 1187
    //   11: sipush #129
    //   14: goto -> 959
    //   17: iand
    //   18: iconst_2
    //   19: goto -> 1235
    //   22: iand
    //   23: iconst_0
    //   24: goto -> 756
    //   27: ixor
    //   28: goto -> 645
    //   31: bipush #46
    //   33: ixor
    //   34: goto -> 130
    //   37: aaload
    //   38: goto -> 1292
    //   41: iadd
    //   42: goto -> 1003
    //   45: iconst_1
    //   46: ior
    //   47: goto -> 746
    //   50: pop
    //   51: goto -> 1011
    //   54: isub
    //   55: goto -> 1096
    //   58: i2c
    //   59: goto -> 832
    //   62: bipush #38
    //   64: ixor
    //   65: goto -> 274
    //   68: iand
    //   69: iconst_1
    //   70: goto -> 73
    //   73: ishr
    //   74: swap
    //   75: bipush #15
    //   77: goto -> 973
    //   80: isub
    //   81: goto -> 1210
    //   84: ishl
    //   85: ior
    //   86: goto -> 1371
    //   89: iand
    //   90: goto -> 772
    //   93: iand
    //   94: bipush #9
    //   96: goto -> 923
    //   99: iand
    //   100: iconst_5
    //   101: goto -> 850
    //   104: ishl
    //   105: ior
    //   106: goto -> 1065
    //   109: ldc_w 1260892954
    //   112: goto -> 169
    //   115: iconst_1
    //   116: ior
    //   117: goto -> 364
    //   120: dup
    //   121: ldc_w 61440
    //   124: goto -> 245
    //   127: goto -> 234
    //   130: dup
    //   131: goto -> 1038
    //   134: nop
    //   135: nop
    //   136: nop
    //   137: nop
    //   138: nop
    //   139: athrow
    //   140: ldc_w 806809046
    //   143: goto -> 963
    //   146: ixor
    //   147: goto -> 810
    //   150: ldc_w 1122307885
    //   153: goto -> 54
    //   156: aload_2
    //   157: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   160: goto -> 792
    //   163: ldc_w -1528090667
    //   166: goto -> 816
    //   169: ldc_w -1663558865
    //   172: goto -> 942
    //   175: ldc_w 1827862892
    //   178: goto -> 80
    //   181: dup2
    //   182: goto -> 285
    //   185: ishr
    //   186: swap
    //   187: bipush #6
    //   189: goto -> 599
    //   192: ldc_w 1135160834
    //   195: goto -> 1226
    //   198: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   201: goto -> 407
    //   204: ixor
    //   205: goto -> 983
    //   208: dup
    //   209: goto -> 41
    //   212: ishl
    //   213: ior
    //   214: goto -> 1116
    //   217: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   220: goto -> 407
    //   223: ldc_w 873211548
    //   226: iushr
    //   227: goto -> 45
    //   230: ior
    //   231: goto -> 967
    //   234: swap
    //   235: dup
    //   236: invokevirtual length : ()I
    //   239: swap
    //   240: dup_x2
    //   241: pop
    //   242: goto -> 181
    //   245: iand
    //   246: bipush #12
    //   248: goto -> 613
    //   251: ldc_w 1638614221
    //   254: goto -> 768
    //   257: iconst_0
    //   258: istore #11
    //   260: aload_3
    //   261: iconst_4
    //   262: aaload
    //   263: checkcast java/lang/Integer
    //   266: invokevirtual intValue : ()I
    //   269: istore #10
    //   271: goto -> 1252
    //   274: bipush #51
    //   276: ixor
    //   277: goto -> 505
    //   280: bipush #14
    //   282: goto -> 1142
    //   285: if_icmpge -> 421
    //   288: goto -> 399
    //   291: dup2
    //   292: invokevirtual charAt : (I)C
    //   295: goto -> 1102
    //   298: ldc_w 890684634
    //   301: goto -> 951
    //   304: ishr
    //   305: swap
    //   306: iconst_4
    //   307: goto -> 955
    //   310: ixor
    //   311: goto -> 588
    //   314: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   317: goto -> 407
    //   320: sipush #239
    //   323: iadd
    //   324: goto -> 120
    //   327: i2c
    //   328: goto -> 820
    //   331: ldc_w 1830255845
    //   334: goto -> 146
    //   337: dup
    //   338: ldc_w 65535
    //   341: goto -> 1127
    //   344: ldc_w 1109156491
    //   347: goto -> 371
    //   350: isub
    //   351: goto -> 331
    //   354: iand
    //   355: goto -> 280
    //   358: ldc_w 1598455987
    //   361: goto -> 1078
    //   364: ldc_w -2146892415
    //   367: iand
    //   368: goto -> 1306
    //   371: ixor
    //   372: goto -> 651
    //   375: ldc_w 1392914990
    //   378: goto -> 204
    //   381: dup
    //   382: ldc_w 49152
    //   385: goto -> 930
    //   388: iadd
    //   389: goto -> 175
    //   392: dup2
    //   393: invokevirtual charAt : (I)C
    //   396: goto -> 1260
    //   399: pop
    //   400: goto -> 291
    //   403: iand
    //   404: goto -> 1338
    //   407: iload #11
    //   409: ifeq -> 1055
    //   412: goto -> 1355
    //   415: ldc_w 1006644000
    //   418: goto -> 7
    //   421: pop2
    //   422: invokevirtual toString : ()Ljava/lang/String;
    //   425: ldc aj
    //   427: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   430: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   433: invokevirtual returnType : ()Ljava/lang/Class;
    //   436: astore #7
    //   438: aload_0
    //   439: aload #6
    //   441: aload #5
    //   443: aload #7
    //   445: iload #4
    //   447: goto -> 516
    //   450: isub
    //   451: goto -> 251
    //   454: iand
    //   455: goto -> 573
    //   458: ixor
    //   459: goto -> 1176
    //   462: ldc_w 1540991745
    //   465: goto -> 999
    //   468: iand
    //   469: bipush #14
    //   471: goto -> 900
    //   474: ior
    //   475: goto -> 58
    //   478: pop2
    //   479: invokevirtual toString : ()Ljava/lang/String;
    //   482: astore #5
    //   484: aload_3
    //   485: iconst_2
    //   486: aaload
    //   487: checkcast java/lang/String
    //   490: new java/lang/StringBuilder
    //   493: dup
    //   494: dup2_x1
    //   495: pop2
    //   496: invokespecial <init> : (Ljava/lang/String;)V
    //   499: ldc_w -154413597
    //   502: goto -> 163
    //   505: sipush #220
    //   508: ixor
    //   509: goto -> 381
    //   512: dup
    //   513: goto -> 993
    //   516: ldc_w 445706009
    //   519: goto -> 625
    //   522: ior
    //   523: goto -> 1314
    //   526: ldc_w 64512
    //   529: goto -> 1383
    //   532: pop
    //   533: goto -> 781
    //   536: dup2
    //   537: goto -> 1072
    //   540: ishl
    //   541: ior
    //   542: goto -> 1048
    //   545: new java/lang/UnsupportedOperationException
    //   548: dup
    //   549: ldc_w 'Unsupported handle type!'
    //   552: invokespecial <init> : (Ljava/lang/String;)V
    //   555: athrow
    //   556: iadd
    //   557: goto -> 1221
    //   560: iadd
    //   561: goto -> 1032
    //   564: iadd
    //   565: goto -> 844
    //   568: ishl
    //   569: ior
    //   570: goto -> 1299
    //   573: swap
    //   574: dup
    //   575: invokevirtual length : ()I
    //   578: swap
    //   579: dup_x2
    //   580: pop
    //   581: goto -> 536
    //   584: ixor
    //   585: goto -> 140
    //   588: ldc_w 1122307885
    //   591: goto -> 450
    //   594: ishl
    //   595: ior
    //   596: goto -> 1279
    //   599: ishl
    //   600: goto -> 1248
    //   603: iadd
    //   604: goto -> 462
    //   607: ldc_w -674619923
    //   610: goto -> 223
    //   613: ishr
    //   614: swap
    //   615: iconst_4
    //   616: goto -> 1274
    //   619: ldc_w 283013601
    //   622: goto -> 603
    //   625: isub
    //   626: goto -> 344
    //   629: sipush #249
    //   632: goto -> 1138
    //   635: iconst_0
    //   636: goto -> 522
    //   639: ldc_w 283013601
    //   642: goto -> 564
    //   645: ldc_w 113884983
    //   648: goto -> 560
    //   651: ldc_w 353853179
    //   654: goto -> 947
    //   657: lookupswitch default -> 545, 182842569 -> 1215, 226373311 -> 314, 1188222977 -> 217, 1499169754 -> 198
    //   700: ldc_w 1392914990
    //   703: goto -> 3
    //   706: iadd
    //   707: goto -> 1320
    //   710: aload_3
    //   711: iconst_0
    //   712: aaload
    //   713: checkcast java/lang/Integer
    //   716: invokevirtual intValue : ()I
    //   719: istore #4
    //   721: aload_3
    //   722: iconst_1
    //   723: aaload
    //   724: checkcast java/lang/String
    //   727: new java/lang/StringBuilder
    //   730: dup
    //   731: dup2_x1
    //   732: pop2
    //   733: invokespecial <init> : (Ljava/lang/String;)V
    //   736: ldc_w 850553170
    //   739: goto -> 208
    //   742: ixor
    //   743: goto -> 1132
    //   746: ldc_w 861819377
    //   749: iand
    //   750: goto -> 806
    //   753: goto -> 573
    //   756: ishr
    //   757: swap
    //   758: bipush #16
    //   760: goto -> 1230
    //   763: bipush #10
    //   765: goto -> 185
    //   768: iadd
    //   769: goto -> 619
    //   772: bipush #12
    //   774: goto -> 304
    //   777: ishl
    //   778: goto -> 474
    //   781: dup2
    //   782: invokevirtual charAt : (I)C
    //   785: goto -> 31
    //   788: dup
    //   789: goto -> 526
    //   792: astore_0
    //   793: new java/lang/invoke/MutableCallSite
    //   796: dup
    //   797: aload_0
    //   798: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   801: areturn
    //   802: pop
    //   803: goto -> 607
    //   806: iadd
    //   807: goto -> 893
    //   810: ldc_w 113884983
    //   813: goto -> 388
    //   816: iushr
    //   817: goto -> 635
    //   820: dup
    //   821: dup2_x2
    //   822: pop2
    //   823: dup2_x2
    //   824: dup2_x1
    //   825: pop2
    //   826: invokevirtual setCharAt : (IC)V
    //   829: goto -> 1123
    //   832: dup
    //   833: dup2_x2
    //   834: pop2
    //   835: dup2_x2
    //   836: dup2_x1
    //   837: pop2
    //   838: invokevirtual setCharAt : (IC)V
    //   841: goto -> 1391
    //   844: ldc_w 1540991745
    //   847: goto -> 350
    //   850: ishr
    //   851: swap
    //   852: bipush #11
    //   854: goto -> 568
    //   857: pop2
    //   858: invokevirtual toString : ()Ljava/lang/String;
    //   861: iconst_0
    //   862: ldc aj
    //   864: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   867: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   870: astore #6
    //   872: aload_3
    //   873: iconst_3
    //   874: aaload
    //   875: checkcast java/lang/String
    //   878: new java/lang/StringBuilder
    //   881: dup
    //   882: dup2_x1
    //   883: pop2
    //   884: invokespecial <init> : (Ljava/lang/String;)V
    //   887: ldc_w 2056472885
    //   890: goto -> 358
    //   893: goto -> 1338
    //   896: pop
    //   897: goto -> 392
    //   900: ishr
    //   901: swap
    //   902: iconst_2
    //   903: goto -> 594
    //   906: iand
    //   907: goto -> 234
    //   910: ldc_w -1370515478
    //   913: goto -> 458
    //   916: ishr
    //   917: swap
    //   918: bipush #16
    //   920: goto -> 104
    //   923: ishr
    //   924: swap
    //   925: bipush #7
    //   927: goto -> 84
    //   930: iand
    //   931: bipush #14
    //   933: goto -> 1022
    //   936: bipush #31
    //   938: isub
    //   939: goto -> 1180
    //   942: dup2
    //   943: ior
    //   944: goto -> 1014
    //   947: ixor
    //   948: goto -> 1158
    //   951: iadd
    //   952: goto -> 192
    //   955: ishl
    //   956: goto -> 230
    //   959: isub
    //   960: goto -> 1242
    //   963: isub
    //   964: goto -> 1193
    //   967: sipush #210
    //   970: goto -> 1018
    //   973: ishl
    //   974: ior
    //   975: goto -> 1286
    //   978: bipush #109
    //   980: goto -> 556
    //   983: ldc_w 890684634
    //   986: goto -> 1148
    //   989: ior
    //   990: goto -> 1358
    //   993: ldc_w 49152
    //   996: goto -> 354
    //   999: isub
    //   1000: goto -> 1377
    //   1003: iconst_0
    //   1004: goto -> 1082
    //   1007: iadd
    //   1008: goto -> 639
    //   1011: goto -> 710
    //   1014: iand
    //   1015: goto -> 1112
    //   1018: iadd
    //   1019: goto -> 11
    //   1022: ishr
    //   1023: swap
    //   1024: iconst_2
    //   1025: goto -> 540
    //   1028: isub
    //   1029: goto -> 37
    //   1032: ldc_w 1827862892
    //   1035: goto -> 1028
    //   1038: ldc_w 61440
    //   1041: goto -> 89
    //   1044: iconst_0
    //   1045: goto -> 989
    //   1048: dup
    //   1049: ldc_w 49152
    //   1052: goto -> 468
    //   1055: dup
    //   1056: getstatic aj.fyj : [Ljava/lang/invoke/MethodHandle;
    //   1059: swap
    //   1060: iload #10
    //   1062: goto -> 700
    //   1065: dup
    //   1066: ldc_w 65532
    //   1069: goto -> 17
    //   1072: if_icmpge -> 478
    //   1075: goto -> 532
    //   1078: iushr
    //   1079: goto -> 1044
    //   1082: ior
    //   1083: goto -> 1326
    //   1086: ixor
    //   1087: goto -> 415
    //   1090: if_icmpge -> 857
    //   1093: goto -> 896
    //   1096: ldc_w 1638614221
    //   1099: goto -> 1007
    //   1102: bipush #121
    //   1104: iadd
    //   1105: goto -> 62
    //   1108: i2c
    //   1109: goto -> 1164
    //   1112: isub
    //   1113: goto -> 910
    //   1116: dup
    //   1117: ldc_w 65534
    //   1120: goto -> 68
    //   1123: pop
    //   1124: goto -> 1152
    //   1127: iand
    //   1128: iconst_0
    //   1129: goto -> 916
    //   1132: ldc_w 1094136908
    //   1135: goto -> 1086
    //   1138: ixor
    //   1139: goto -> 788
    //   1142: ishr
    //   1143: swap
    //   1144: iconst_2
    //   1145: goto -> 777
    //   1148: iadd
    //   1149: goto -> 1332
    //   1152: ldc_w 933378037
    //   1155: goto -> 1199
    //   1158: ldc_w 124815676
    //   1161: goto -> 584
    //   1164: dup
    //   1165: dup2_x2
    //   1166: pop2
    //   1167: dup2_x2
    //   1168: dup2_x1
    //   1169: pop2
    //   1170: invokevirtual setCharAt : (IC)V
    //   1173: goto -> 802
    //   1176: iadd
    //   1177: goto -> 753
    //   1180: dup
    //   1181: ldc_w 65024
    //   1184: goto -> 93
    //   1187: ldc_w 420400303
    //   1190: goto -> 1206
    //   1193: ldc_w 1670237311
    //   1196: goto -> 706
    //   1199: ldc_w -502503482
    //   1202: imul
    //   1203: goto -> 115
    //   1206: iadd
    //   1207: goto -> 657
    //   1210: swap
    //   1211: aastore
    //   1212: goto -> 156
    //   1215: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1218: goto -> 407
    //   1221: bipush #66
    //   1223: goto -> 1387
    //   1226: ixor
    //   1227: goto -> 150
    //   1230: ishl
    //   1231: ior
    //   1232: goto -> 1349
    //   1235: ishr
    //   1236: swap
    //   1237: bipush #14
    //   1239: goto -> 212
    //   1242: sipush #130
    //   1245: goto -> 1367
    //   1248: ior
    //   1249: goto -> 978
    //   1252: getstatic aj.fyj : [Ljava/lang/invoke/MethodHandle;
    //   1255: iload #10
    //   1257: goto -> 375
    //   1260: sipush #142
    //   1263: ixor
    //   1264: goto -> 936
    //   1267: sipush #179
    //   1270: iadd
    //   1271: goto -> 327
    //   1274: ishl
    //   1275: ior
    //   1276: goto -> 337
    //   1279: dup
    //   1280: ldc_w 65504
    //   1283: goto -> 99
    //   1286: bipush #118
    //   1288: iadd
    //   1289: goto -> 1108
    //   1292: dup
    //   1293: ifnonnull -> 407
    //   1296: goto -> 50
    //   1299: dup
    //   1300: ldc_w 65535
    //   1303: goto -> 22
    //   1306: iadd
    //   1307: goto -> 127
    //   1310: dup2
    //   1311: goto -> 1090
    //   1314: ldc_w -435167224
    //   1317: goto -> 403
    //   1320: ldc_w 1079437091
    //   1323: goto -> 742
    //   1326: ldc_w -1969542144
    //   1329: goto -> 454
    //   1332: ldc_w 1135160834
    //   1335: goto -> 310
    //   1338: swap
    //   1339: dup
    //   1340: invokevirtual length : ()I
    //   1343: swap
    //   1344: dup_x2
    //   1345: pop
    //   1346: goto -> 1310
    //   1349: bipush #12
    //   1351: isub
    //   1352: goto -> 1267
    //   1355: goto -> 156
    //   1358: ldc_w -398225399
    //   1361: goto -> 906
    //   1364: goto -> 257
    //   1367: iadd
    //   1368: goto -> 629
    //   1371: bipush #8
    //   1373: iadd
    //   1374: goto -> 320
    //   1377: ldc_w 1830255845
    //   1380: goto -> 27
    //   1383: iand
    //   1384: goto -> 763
    //   1387: isub
    //   1388: goto -> 512
    //   1391: pop
    //   1392: goto -> 109
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\aj.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */