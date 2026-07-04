import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_2583;

public class bq extends usf {
  public kq xfp;
  
  public kq fbv;
  
  public hq rd;
  
  public gr qjf;
  
  public static class_2583 xju;
  
  public boolean clp;
  
  public static final MethodHandle[] wxx;
  
  public bq() {
    // Byte code:
    //   0: goto -> 1236
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: ldc ''
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   16: checkcast kq
    //   19: ldc 267734459
    //   21: ldc -100061395
    //   23: iushr
    //   24: iconst_0
    //   25: ior
    //   26: ldc 843120645
    //   28: iand
    //   29: ldc '㽀㑀㒀ɀ㙀㕀㎀⦀㒀㟀ɀ㛀㎀㚀㒀ɀ㝀㘀ɀ㓀㎀㔀㒀ɀ㙀㎀⦀'
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   36: checkcast java/lang/StringBuilder
    //   39: goto -> 1274
    //   42: swap
    //   43: ldc 577147235
    //   45: ldc 490956812
    //   47: ldc 709625384
    //   49: ixor
    //   50: isub
    //   51: ldc -346610889
    //   53: ixor
    //   54: dup2
    //   55: if_icmpge -> 1243
    //   58: pop
    //   59: dup2
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   65: dup
    //   66: ldc 63488
    //   68: iand
    //   69: bipush #11
    //   71: ishr
    //   72: swap
    //   73: iconst_5
    //   74: ishl
    //   75: ior
    //   76: bipush #53
    //   78: ixor
    //   79: iconst_4
    //   80: ixor
    //   81: bipush #32
    //   83: iadd
    //   84: dup
    //   85: ldc 49152
    //   87: iand
    //   88: bipush #14
    //   90: ishr
    //   91: swap
    //   92: iconst_2
    //   93: ishl
    //   94: ior
    //   95: i2c
    //   96: dup
    //   97: dup2_x2
    //   98: pop2
    //   99: dup2_x2
    //   100: dup2_x1
    //   101: pop2
    //   102: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   107: pop
    //   108: ldc 2134980750
    //   110: ldc 718998936
    //   112: isub
    //   113: iconst_1
    //   114: ior
    //   115: ldc 184583169
    //   117: iand
    //   118: iadd
    //   119: swap
    //   120: goto -> 42
    //   123: swap
    //   124: ldc 428203194
    //   126: ldc 1548025643
    //   128: ior
    //   129: iconst_4
    //   130: ior
    //   131: ldc -1606811642
    //   133: iand
    //   134: dup2
    //   135: if_icmpge -> 3
    //   138: pop
    //   139: dup2
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   145: dup
    //   146: ldc 61440
    //   148: iand
    //   149: bipush #12
    //   151: ishr
    //   152: swap
    //   153: iconst_4
    //   154: ishl
    //   155: ior
    //   156: iconst_2
    //   157: ixor
    //   158: bipush #43
    //   160: ixor
    //   161: iconst_4
    //   162: isub
    //   163: dup
    //   164: ldc 65520
    //   166: iand
    //   167: iconst_4
    //   168: ishr
    //   169: swap
    //   170: bipush #12
    //   172: ishl
    //   173: ior
    //   174: i2c
    //   175: dup
    //   176: dup2_x2
    //   177: pop2
    //   178: dup2_x2
    //   179: dup2_x1
    //   180: pop2
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   186: pop
    //   187: ldc 87123484
    //   189: ldc 1171163936
    //   191: iand
    //   192: ldc 83886593
    //   194: ixor
    //   195: iadd
    //   196: swap
    //   197: goto -> 123
    //   200: swap
    //   201: ldc -522082404
    //   203: dup
    //   204: ishl
    //   205: bipush #12
    //   207: ior
    //   208: ldc 652140701
    //   210: iand
    //   211: dup2
    //   212: if_icmpge -> 465
    //   215: pop
    //   216: dup2
    //   217: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   222: sipush #162
    //   225: ixor
    //   226: dup
    //   227: iconst_0
    //   228: iand
    //   229: bipush #16
    //   231: ishr
    //   232: swap
    //   233: iconst_0
    //   234: ishl
    //   235: ior
    //   236: bipush #103
    //   238: ixor
    //   239: dup
    //   240: ldc 65534
    //   242: iand
    //   243: iconst_1
    //   244: ishr
    //   245: swap
    //   246: bipush #15
    //   248: ishl
    //   249: ior
    //   250: sipush #131
    //   253: ixor
    //   254: i2c
    //   255: dup
    //   256: dup2_x2
    //   257: pop2
    //   258: dup2_x2
    //   259: dup2_x1
    //   260: pop2
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   266: pop
    //   267: ldc 491293827
    //   269: dup
    //   270: iadd
    //   271: iconst_1
    //   272: ior
    //   273: ldc 1162003097
    //   275: iand
    //   276: iadd
    //   277: swap
    //   278: goto -> 200
    //   281: pop2
    //   282: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   287: iconst_0
    //   288: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   293: checkcast gr
    //   296: ldc -516018381
    //   298: ldc -533232559
    //   300: dup_x1
    //   301: imul
    //   302: iushr
    //   303: iconst_0
    //   304: ior
    //   305: ldc 42534196
    //   307: iand
    //   308: ldc '￩翹￹翱翶￱ￗ￯翷翫ￗ翷翵翴翱￴￱ￗ￸￮翴翵ￗ￨翷翲翹翞￱翷￱翮ￗ翵翴￴翹翫'
    //   310: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   315: checkcast java/lang/StringBuilder
    //   318: goto -> 1048
    //   321: pop2
    //   322: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   327: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   332: putfield qjf : Lgr;
    //   335: aload_0
    //   336: iconst_4
    //   337: anewarray qee
    //   340: dup
    //   341: iconst_0
    //   342: aload_0
    //   343: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   348: aastore
    //   349: dup
    //   350: iconst_1
    //   351: aload_0
    //   352: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   357: aastore
    //   358: dup
    //   359: iconst_2
    //   360: aload_0
    //   361: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   366: aastore
    //   367: dup
    //   368: iconst_3
    //   369: aload_0
    //   370: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   375: aastore
    //   376: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   381: return
    //   382: ldc 2040745689
    //   384: ldc -2068325714
    //   386: isub
    //   387: ldc -1799073468
    //   389: ixor
    //   390: istore_1
    //   391: goto -> 1183
    //   394: swap
    //   395: ldc -1045642392
    //   397: ldc 240538352
    //   399: iand
    //   400: ldc 279104
    //   402: ixor
    //   403: dup2
    //   404: if_icmpge -> 603
    //   407: pop
    //   408: dup2
    //   409: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   414: bipush #9
    //   416: ixor
    //   417: bipush #52
    //   419: isub
    //   420: iconst_1
    //   421: ixor
    //   422: dup
    //   423: ldc 65408
    //   425: iand
    //   426: bipush #7
    //   428: ishr
    //   429: swap
    //   430: bipush #9
    //   432: ishl
    //   433: ior
    //   434: bipush #39
    //   436: ixor
    //   437: i2c
    //   438: dup
    //   439: dup2_x2
    //   440: pop2
    //   441: dup2_x2
    //   442: dup2_x1
    //   443: pop2
    //   444: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   449: pop
    //   450: ldc 33082824
    //   452: ldc -358323529
    //   454: iand
    //   455: iconst_1
    //   456: ior
    //   457: ldc -1990875563
    //   459: iand
    //   460: iadd
    //   461: swap
    //   462: goto -> 394
    //   465: pop2
    //   466: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   471: iconst_m1
    //   472: iconst_0
    //   473: <illegal opcode> JNT : (Ljava/lang/Object;IZ)Ljava/lang/Object;
    //   478: checkcast hq
    //   481: putfield rd : Lhq;
    //   484: aload_0
    //   485: ldc 1010962270
    //   487: ldc 558156636
    //   489: iadd
    //   490: ldc 1569118906
    //   492: ixor
    //   493: ldc '8#ￒ3\\r'
    //   495: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   500: checkcast java/lang/StringBuilder
    //   503: goto -> 976
    //   506: swap
    //   507: ldc -2026008462
    //   509: dup
    //   510: ishl
    //   511: ldc 1103626262
    //   513: ixor
    //   514: dup2
    //   515: if_icmpge -> 644
    //   518: pop
    //   519: dup2
    //   520: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   525: sipush #229
    //   528: ixor
    //   529: bipush #65
    //   531: isub
    //   532: sipush #141
    //   535: isub
    //   536: dup
    //   537: ldc 32768
    //   539: iand
    //   540: bipush #15
    //   542: ishr
    //   543: swap
    //   544: iconst_1
    //   545: ishl
    //   546: ior
    //   547: sipush #172
    //   550: isub
    //   551: i2c
    //   552: dup
    //   553: dup2_x2
    //   554: pop2
    //   555: dup2_x2
    //   556: dup2_x1
    //   557: pop2
    //   558: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   563: pop
    //   564: ldc -1398404096
    //   566: ldc -939204990
    //   568: ldc -703030200
    //   570: isub
    //   571: iand
    //   572: ldc -1599864831
    //   574: ixor
    //   575: iadd
    //   576: swap
    //   577: goto -> 382
    //   580: aload_0
    //   581: ldc 1460957847
    //   583: dup
    //   584: isub
    //   585: iconst_0
    //   586: ior
    //   587: ldc -1621146964
    //   589: iand
    //   590: ldc 'Ͼ䧾巾䇾쿾⿾䧾秾'
    //   592: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   597: checkcast java/lang/StringBuilder
    //   600: goto -> 42
    //   603: pop2
    //   604: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   609: iconst_m1
    //   610: <illegal opcode> JNT : ()Lyb;
    //   615: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   618: aload_0
    //   619: ldc_w 1875206593
    //   622: dup
    //   623: ixor
    //   624: iconst_0
    //   625: ior
    //   626: ldc_w -415770258
    //   629: iand
    //   630: ldc_w '큒큮큣큻큧큰'
    //   633: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   638: checkcast java/lang/StringBuilder
    //   641: goto -> 123
    //   644: ldc_w 2020313428
    //   647: dup
    //   648: ldc_w -1010744208
    //   651: iushr
    //   652: ishl
    //   653: ldc_w 813792441
    //   656: ior
    //   657: ldc_w -172491331
    //   660: iand
    //   661: istore_1
    //   662: goto -> 923
    //   665: pop2
    //   666: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   671: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lkq;
    //   676: putfield xfp : Lkq;
    //   679: aload_0
    //   680: ldc_w -1339448649
    //   683: dup
    //   684: imul
    //   685: ldc_w 638197457
    //   688: ixor
    //   689: ldc_w 'က倁瀁퀂态쀂'
    //   692: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   697: checkcast java/lang/StringBuilder
    //   700: goto -> 796
    //   703: swap
    //   704: ldc_w 1834561020
    //   707: ldc_w -537200635
    //   710: iadd
    //   711: ldc_w 1297360410
    //   714: ixor
    //   715: dup2
    //   716: if_icmpge -> 1127
    //   719: pop
    //   720: dup2
    //   721: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   726: dup
    //   727: ldc_w 65472
    //   730: iand
    //   731: bipush #6
    //   733: ishr
    //   734: swap
    //   735: bipush #10
    //   737: ishl
    //   738: ior
    //   739: dup
    //   740: ldc 65534
    //   742: iand
    //   743: iconst_1
    //   744: ishr
    //   745: swap
    //   746: bipush #15
    //   748: ishl
    //   749: ior
    //   750: bipush #49
    //   752: ixor
    //   753: dup
    //   754: ldc 32768
    //   756: iand
    //   757: bipush #15
    //   759: ishr
    //   760: swap
    //   761: iconst_1
    //   762: ishl
    //   763: ior
    //   764: bipush #75
    //   766: isub
    //   767: i2c
    //   768: dup
    //   769: dup2_x2
    //   770: pop2
    //   771: dup2_x2
    //   772: dup2_x1
    //   773: pop2
    //   774: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   779: pop
    //   780: ldc_w 1353151801
    //   783: ldc_w 185620246
    //   786: iadd
    //   787: ldc_w 1538772046
    //   790: ixor
    //   791: iadd
    //   792: swap
    //   793: goto -> 1274
    //   796: swap
    //   797: ldc_w -740569798
    //   800: dup
    //   801: iushr
    //   802: bipush #50
    //   804: ixor
    //   805: dup2
    //   806: if_icmpge -> 881
    //   809: pop
    //   810: dup2
    //   811: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   816: dup
    //   817: ldc 63488
    //   819: iand
    //   820: bipush #11
    //   822: ishr
    //   823: swap
    //   824: iconst_5
    //   825: ishl
    //   826: ior
    //   827: sipush #251
    //   830: ixor
    //   831: sipush #153
    //   834: isub
    //   835: sipush #226
    //   838: ixor
    //   839: dup
    //   840: ldc 65534
    //   842: iand
    //   843: iconst_1
    //   844: ishr
    //   845: swap
    //   846: bipush #15
    //   848: ishl
    //   849: ior
    //   850: i2c
    //   851: dup
    //   852: dup2_x2
    //   853: pop2
    //   854: dup2_x2
    //   855: dup2_x1
    //   856: pop2
    //   857: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   862: pop
    //   863: ldc_w -1643051720
    //   866: ldc_w -788558425
    //   869: ixor
    //   870: iconst_1
    //   871: ior
    //   872: ldc_w 538002177
    //   875: iand
    //   876: iadd
    //   877: swap
    //   878: goto -> 796
    //   881: pop2
    //   882: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   887: ldc_w '1'
    //   890: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   895: checkcast kq
    //   898: ldc_w -1334191134
    //   901: ldc_w -1512291515
    //   904: ixor
    //   905: ldc_w 363174055
    //   908: ixor
    //   909: ldc_w 'ƫƽ膳Ǒ膱膿膾膻ƾƻǑƻ膾ǑƲ膱膼膳Ǒƹ膱膅'
    //   912: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   917: checkcast java/lang/StringBuilder
    //   920: goto -> 382
    //   923: iload_1
    //   924: ldc_w 1739342620
    //   927: iadd
    //   928: ldc_w 1055978754
    //   931: iadd
    //   932: ldc_w 944250775
    //   935: ixor
    //   936: ldc_w 1891805643
    //   939: ixor
    //   940: ldc_w 2090725459
    //   943: ixor
    //   944: ldc_w 1932236840
    //   947: ixor
    //   948: lookupswitch default -> 665, 1545464560 -> 1142, 1895163151 -> 665
    //   976: swap
    //   977: ldc_w -44262015
    //   980: ldc_w 252731235
    //   983: iadd
    //   984: bipush #16
    //   986: ior
    //   987: ldc_w 1384186129
    //   990: iand
    //   991: dup2
    //   992: if_icmpge -> 281
    //   995: pop
    //   996: dup2
    //   997: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1002: bipush #117
    //   1004: iadd
    //   1005: bipush #63
    //   1007: ixor
    //   1008: sipush #159
    //   1011: iadd
    //   1012: sipush #241
    //   1015: isub
    //   1016: bipush #6
    //   1018: ixor
    //   1019: i2c
    //   1020: dup
    //   1021: dup2_x2
    //   1022: pop2
    //   1023: dup2_x2
    //   1024: dup2_x1
    //   1025: pop2
    //   1026: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1031: pop
    //   1032: ldc_w -286539864
    //   1035: ldc_w 1225093282
    //   1038: isub
    //   1039: ldc_w -1511633145
    //   1042: ixor
    //   1043: iadd
    //   1044: swap
    //   1045: goto -> 976
    //   1048: swap
    //   1049: ldc_w -1472235813
    //   1052: ldc_w 1339945173
    //   1055: dup
    //   1056: ishl
    //   1057: iand
    //   1058: ldc_w 136314918
    //   1061: ixor
    //   1062: dup2
    //   1063: if_icmpge -> 321
    //   1066: pop
    //   1067: dup2
    //   1068: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1073: bipush #65
    //   1075: ixor
    //   1076: bipush #107
    //   1078: iadd
    //   1079: sipush #219
    //   1082: iadd
    //   1083: sipush #204
    //   1086: ixor
    //   1087: dup
    //   1088: ldc 32768
    //   1090: iand
    //   1091: bipush #15
    //   1093: ishr
    //   1094: swap
    //   1095: iconst_1
    //   1096: ishl
    //   1097: ior
    //   1098: i2c
    //   1099: dup
    //   1100: dup2_x2
    //   1101: pop2
    //   1102: dup2_x2
    //   1103: dup2_x1
    //   1104: pop2
    //   1105: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1110: pop
    //   1111: ldc_w -1477348570
    //   1114: ldc_w 1589700314
    //   1117: ior
    //   1118: ldc_w -919553
    //   1121: ixor
    //   1122: iadd
    //   1123: swap
    //   1124: goto -> 1048
    //   1127: ldc_w -1578282652
    //   1130: ldc_w -1674552198
    //   1133: iand
    //   1134: ldc_w 286020458
    //   1137: ixor
    //   1138: istore_1
    //   1139: goto -> 923
    //   1142: pop2
    //   1143: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1148: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lkq;
    //   1153: putfield fbv : Lkq;
    //   1156: aload_0
    //   1157: ldc_w 1512225582
    //   1160: ldc_w 403577270
    //   1163: swap
    //   1164: imul
    //   1165: ldc_w 92049588
    //   1168: ixor
    //   1169: ldc_w 'Łąīđįāīĉƃŕĉı'
    //   1172: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1177: checkcast java/lang/StringBuilder
    //   1180: goto -> 200
    //   1183: iload_1
    //   1184: ldc_w 932586188
    //   1187: iadd
    //   1188: ldc_w 1325634742
    //   1191: ixor
    //   1192: ldc_w 1521347231
    //   1195: ixor
    //   1196: ldc_w 204919115
    //   1199: iadd
    //   1200: ldc_w 1767139472
    //   1203: isub
    //   1204: ldc_w 152385153
    //   1207: ixor
    //   1208: lookupswitch default -> 703, 744007756 -> 506, 869080381 -> 703
    //   1236: ldc_w 289218399
    //   1239: istore_1
    //   1240: goto -> 580
    //   1243: pop2
    //   1244: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1249: ldc_w -783544388
    //   1252: ldc_w 484714698
    //   1255: ishl
    //   1256: ldc_w 809431040
    //   1259: ixor
    //   1260: ldc_w '㨼ℼⒼ↼⨼μ⌼μ₼⌼☼ℼμ⮼⌼⼼μ┼ℼ⨼⨼⌼‼ℼμ✼Ⓖμ∼➼⌼⦼'
    //   1263: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1268: checkcast java/lang/StringBuilder
    //   1271: goto -> 394
    //   1274: ldc_w -404805823
    //   1277: dup
    //   1278: swap
    //   1279: ixor
    //   1280: ldc_w 1254464092
    //   1283: ior
    //   1284: ldc_w -875585955
    //   1287: iand
    //   1288: istore_1
    //   1289: goto -> 1183
  }
  
  @bd
  public void gd(mk parammk) {
    // Byte code:
    //   0: goto -> 47
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   14: <illegal opcode> JNT : (I)Z
    //   19: ifeq -> 55
    //   22: aload_0
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   28: ifne -> 89
    //   31: aload_0
    //   32: iconst_1
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   38: aload_0
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   44: goto -> 89
    //   47: ldc_w -1318027849
    //   50: istore_2
    //   51: goto -> 112
    //   54: return
    //   55: ldc_w 955371553
    //   58: ldc_w 1748177390
    //   61: ishl
    //   62: ldc_w 407548223
    //   65: ixor
    //   66: istore_2
    //   67: goto -> 137
    //   70: ldc_w 639641525
    //   73: ldc_w 873312875
    //   76: ixor
    //   77: ldc_w 886401648
    //   80: ior
    //   81: ldc_w 2012606074
    //   84: iand
    //   85: istore_2
    //   86: goto -> 137
    //   89: ldc_w -2013975572
    //   92: ldc_w -1422040760
    //   95: ldc_w -2130306965
    //   98: ior
    //   99: iushr
    //   100: ldc_w 1571684733
    //   103: ior
    //   104: ldc_w 1577009535
    //   107: iand
    //   108: istore_2
    //   109: goto -> 137
    //   112: aload_0
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   118: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   123: ifnonnull -> 70
    //   126: return
    //   127: aload_0
    //   128: iconst_0
    //   129: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   134: goto -> 89
    //   137: iload_2
    //   138: ldc_w 1032931120
    //   141: ixor
    //   142: ldc_w 1067225467
    //   145: ixor
    //   146: ldc_w 1352693012
    //   149: iadd
    //   150: ldc_w 2076723559
    //   153: ixor
    //   154: ldc_w 1652302949
    //   157: isub
    //   158: ldc_w 1626173686
    //   161: isub
    //   162: lookupswitch default -> 54, 29245588 -> 127, 137539538 -> 54, 988237511 -> 3
  }
  
  public void frb() {
    // Byte code:
    //   0: goto -> 88
    //   3: swap
    //   4: ldc_w 202904843
    //   7: ldc_w -1611048553
    //   10: isub
    //   11: bipush #9
    //   13: ior
    //   14: ldc_w 52445193
    //   17: iand
    //   18: dup2
    //   19: if_icmpge -> 91
    //   22: pop
    //   23: dup2
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   29: sipush #172
    //   32: isub
    //   33: bipush #46
    //   35: isub
    //   36: dup
    //   37: ldc_w 65024
    //   40: iand
    //   41: bipush #9
    //   43: ishr
    //   44: swap
    //   45: bipush #7
    //   47: ishl
    //   48: ior
    //   49: sipush #228
    //   52: ixor
    //   53: sipush #226
    //   56: iadd
    //   57: i2c
    //   58: dup
    //   59: dup2_x2
    //   60: pop2
    //   61: dup2_x2
    //   62: dup2_x1
    //   63: pop2
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   69: pop
    //   70: ldc_w 1639205729
    //   73: dup
    //   74: dup_x1
    //   75: imul
    //   76: ixor
    //   77: iconst_1
    //   78: ior
    //   79: ldc_w 76548123
    //   82: iand
    //   83: iadd
    //   84: swap
    //   85: goto -> 3
    //   88: goto -> 476
    //   91: pop2
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   102: <illegal opcode> JNT : ()Lnet/minecraft/class_2583;
    //   107: <illegal opcode> JNT : ()Lnet/minecraft/class_124;
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   117: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   122: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   127: aload_1
    //   128: astore #10
    //   130: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   135: checkcast java/lang/StringBuilder
    //   138: aload #10
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   145: ldc_w ' '
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   163: <illegal opcode> JNT : ()Lnet/minecraft/class_2583;
    //   168: ldc_w 42751
    //   171: <illegal opcode> JNT : (I)Lnet/minecraft/class_5251;
    //   176: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   191: aload_2
    //   192: astore #11
    //   194: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   199: checkcast java/lang/StringBuilder
    //   202: ldc_w '$'
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   210: aload #11
    //   212: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   217: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   222: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   227: <illegal opcode> JNT : ()Lnet/minecraft/class_2583;
    //   232: ldc_w 65280
    //   235: <illegal opcode> JNT : (I)Lnet/minecraft/class_5251;
    //   240: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   255: ldc_w '.'
    //   258: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   263: <illegal opcode> JNT : ()Lnet/minecraft/class_2583;
    //   268: <illegal opcode> JNT : ()Lnet/minecraft/class_124;
    //   273: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   278: iconst_0
    //   279: <illegal opcode> JNT : (Z)Ljava/lang/Boolean;
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   289: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   294: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   299: astore #4
    //   301: aload_0
    //   302: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   307: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   312: aload #4
    //   314: iconst_0
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   320: return
    //   321: <illegal opcode> JNT : ()Lnet/minecraft/class_5250;
    //   326: ldc_w -1645877316
    //   329: ldc_w 549918589
    //   332: iushr
    //   333: iconst_4
    //   334: ixor
    //   335: ldc_w '⣙퓘뛙훘㣙죘컘뛙'
    //   338: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   343: checkcast java/lang/StringBuilder
    //   346: goto -> 3
    //   349: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   354: checkcast fa
    //   357: <illegal opcode> JNT : (Ljava/lang/Object;)Lnc;
    //   362: ldc_w xax
    //   365: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lusf;
    //   370: checkcast xax
    //   373: astore_3
    //   374: aload_0
    //   375: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   380: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   385: ifeq -> 321
    //   388: aload_3
    //   389: ifnull -> 321
    //   392: aload_3
    //   393: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   398: ifeq -> 321
    //   401: aload_2
    //   402: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   407: dstore #4
    //   409: aload_3
    //   410: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   415: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   420: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   425: dstore #6
    //   427: dload #4
    //   429: dconst_0
    //   430: dcmpl
    //   431: ifle -> 321
    //   434: dload #6
    //   436: dconst_0
    //   437: dcmpl
    //   438: ifle -> 321
    //   441: dconst_0
    //   442: dload #6
    //   444: dload #4
    //   446: dsub
    //   447: <illegal opcode> JNT : (DD)D
    //   452: dstore #8
    //   454: aload_3
    //   455: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   460: aload_0
    //   461: dload #8
    //   463: <illegal opcode> JNT : (Ljava/lang/Object;D)Ljava/lang/String;
    //   468: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   473: goto -> 321
    //   476: aload_0
    //   477: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   482: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   487: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   492: astore_1
    //   493: aload_0
    //   494: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   499: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   504: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   509: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   514: astore_2
    //   515: aload_1
    //   516: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   521: ifeq -> 349
    //   524: return
  }
  
  public String eye(double paramDouble) {
    // Byte code:
    //   0: goto -> 671
    //   3: ldc_w 690058621
    //   6: ldc_w 110550926
    //   9: iand
    //   10: ldc_w -697890781
    //   13: ixor
    //   14: istore #5
    //   16: goto -> 791
    //   19: ldc_w 624906223
    //   22: ldc_w 1171799201
    //   25: ixor
    //   26: ldc_w 369396920
    //   29: ior
    //   30: ldc_w 913616121
    //   33: iand
    //   34: istore #5
    //   36: goto -> 400
    //   39: ldc_w 51767869
    //   42: ldc_w -1701927979
    //   45: ior
    //   46: ldc_w 204608274
    //   49: ior
    //   50: ldc_w 212998994
    //   53: iand
    //   54: istore #5
    //   56: goto -> 1705
    //   59: pop2
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   65: iconst_1
    //   66: anewarray java/lang/Object
    //   69: dup
    //   70: iconst_0
    //   71: dload_1
    //   72: d2l
    //   73: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   78: aastore
    //   79: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   84: goto -> 758
    //   87: ldc_w 71800677
    //   90: dup
    //   91: iadd
    //   92: ldc_w -1918849020
    //   95: ior
    //   96: ldc_w -1347289578
    //   99: iand
    //   100: istore #5
    //   102: goto -> 1918
    //   105: ldc_w 1963346347
    //   108: ldc_w -877008663
    //   111: swap
    //   112: ishl
    //   113: ldc_w -1876348656
    //   116: ior
    //   117: ldc_w -1867943492
    //   120: iand
    //   121: istore #5
    //   123: goto -> 1705
    //   126: pop2
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   132: iconst_1
    //   133: anewarray java/lang/Object
    //   136: dup
    //   137: iconst_0
    //   138: dload_3
    //   139: d2l
    //   140: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   145: aastore
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   151: goto -> 944
    //   154: ldc_w 1052311562
    //   157: ldc_w 916819651
    //   160: dup2
    //   161: imul
    //   162: imul
    //   163: ixor
    //   164: iconst_0
    //   165: ior
    //   166: ldc_w -2029985785
    //   169: iand
    //   170: ldc_w 'ְܐܰฐੰ'
    //   173: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   178: checkcast java/lang/StringBuilder
    //   181: goto -> 311
    //   184: ldc_w -1634888092
    //   187: ldc_w 2035049342
    //   190: iadd
    //   191: ldc_w -681207274
    //   194: ixor
    //   195: istore #5
    //   197: goto -> 400
    //   200: swap
    //   201: ldc_w -250699722
    //   204: ldc_w -1809745102
    //   207: imul
    //   208: ldc_w -87343985
    //   211: ixor
    //   212: dup2
    //   213: if_icmpge -> 2586
    //   216: pop
    //   217: dup2
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   223: dup
    //   224: ldc 49152
    //   226: iand
    //   227: bipush #14
    //   229: ishr
    //   230: swap
    //   231: iconst_2
    //   232: ishl
    //   233: ior
    //   234: sipush #212
    //   237: iadd
    //   238: dup
    //   239: ldc_w 65535
    //   242: iand
    //   243: iconst_0
    //   244: ishr
    //   245: swap
    //   246: bipush #16
    //   248: ishl
    //   249: ior
    //   250: bipush #19
    //   252: isub
    //   253: sipush #223
    //   256: iadd
    //   257: i2c
    //   258: dup
    //   259: dup2_x2
    //   260: pop2
    //   261: dup2_x2
    //   262: dup2_x1
    //   263: pop2
    //   264: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   269: pop
    //   270: ldc_w -382036354
    //   273: ldc_w -389448160
    //   276: ldc_w 90937626
    //   279: ishr
    //   280: ior
    //   281: iconst_m1
    //   282: ixor
    //   283: iadd
    //   284: swap
    //   285: goto -> 19
    //   288: ldc_w 692277368
    //   291: dup
    //   292: iadd
    //   293: ldc_w 1384554736
    //   296: ixor
    //   297: ldc_w '늏뜏뢏錏訏'
    //   300: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   305: checkcast java/lang/StringBuilder
    //   308: goto -> 1331
    //   311: ldc_w 2110182521
    //   314: ldc_w 951857181
    //   317: ldc_w -50464144
    //   320: ixor
    //   321: ior
    //   322: ldc_w -2088959534
    //   325: ior
    //   326: ldc_w -612424206
    //   329: iand
    //   330: istore #5
    //   332: goto -> 400
    //   335: pop2
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   341: iconst_1
    //   342: anewarray java/lang/Object
    //   345: dup
    //   346: iconst_0
    //   347: dload_3
    //   348: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   353: aastore
    //   354: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   359: goto -> 679
    //   362: ldc_w 2131427924
    //   365: ldc_w 1178060528
    //   368: dup
    //   369: isub
    //   370: isub
    //   371: ldc_w 1785917974
    //   374: ixor
    //   375: istore #5
    //   377: goto -> 1080
    //   380: ldc_w 718147239
    //   383: ldc_w -159562412
    //   386: ishr
    //   387: ldc_w -1602085544
    //   390: ior
    //   391: ldc_w -1528127622
    //   394: iand
    //   395: istore #5
    //   397: goto -> 791
    //   400: iload #5
    //   402: ldc_w 214024205
    //   405: ixor
    //   406: ldc_w 61300453
    //   409: iadd
    //   410: ldc_w 1609257701
    //   413: isub
    //   414: ldc_w 639920466
    //   417: iadd
    //   418: ldc_w 1529757363
    //   421: ixor
    //   422: ldc_w 859819629
    //   425: isub
    //   426: lookupswitch default -> 1992, -1708107381 -> 1798, -1243139951 -> 2497, -948881547 -> 1505, 745279111 -> 200, 1176820259 -> 2410, 1246380647 -> 2236, 1992895678 -> 1395, 2059667596 -> 1992
    //   500: ldc_w -711664725
    //   503: dup
    //   504: ior
    //   505: ldc_w 441083476
    //   508: ior
    //   509: ldc_w 441411412
    //   512: iand
    //   513: istore #5
    //   515: goto -> 1705
    //   518: pop2
    //   519: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   524: iconst_1
    //   525: anewarray java/lang/Object
    //   528: dup
    //   529: iconst_0
    //   530: dload_3
    //   531: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   536: aastore
    //   537: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   542: goto -> 759
    //   545: iload #5
    //   547: ldc_w 1315620322
    //   550: iadd
    //   551: ldc_w 1914946508
    //   554: isub
    //   555: ldc_w 802499716
    //   558: ixor
    //   559: ldc_w 862007018
    //   562: isub
    //   563: ldc_w 42116261
    //   566: isub
    //   567: ldc_w 490293252
    //   570: isub
    //   571: lookupswitch default -> 2642, -1512563061 -> 1035, -1178699880 -> 621, -977234152 -> 2383, -558887168 -> 2318, 792861685 -> 2642
    //   620: areturn
    //   621: dload_1
    //   622: ldc2_w 1000.0
    //   625: dcmpl
    //   626: iflt -> 1685
    //   629: dload_1
    //   630: ldc2_w 1000.0
    //   633: ddiv
    //   634: dstore_3
    //   635: dload_3
    //   636: dload_3
    //   637: d2l
    //   638: l2d
    //   639: dcmpl
    //   640: ifne -> 105
    //   643: ldc_w -1311294468
    //   646: ldc_w 1414610151
    //   649: swap
    //   650: isub
    //   651: iconst_0
    //   652: ior
    //   653: ldc_w 276883716
    //   656: iand
    //   657: ldc_w 'ƐĬ'
    //   660: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   665: checkcast java/lang/StringBuilder
    //   668: goto -> 1148
    //   671: ldc_w -2093692158
    //   674: istore #5
    //   676: goto -> 2189
    //   679: ldc_w -1795726712
    //   682: dup
    //   683: ixor
    //   684: ldc_w -569684941
    //   687: ixor
    //   688: istore #5
    //   690: goto -> 1080
    //   693: pop2
    //   694: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   699: iconst_1
    //   700: anewarray java/lang/Object
    //   703: dup
    //   704: iconst_0
    //   705: dload_3
    //   706: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   711: aastore
    //   712: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   717: goto -> 944
    //   720: ldc_w -1435134779
    //   723: dup
    //   724: ior
    //   725: ldc_w 1411402624
    //   728: ior
    //   729: ldc_w 1965710248
    //   732: iand
    //   733: istore #5
    //   735: goto -> 791
    //   738: ldc_w 62696136
    //   741: ldc_w -1050575328
    //   744: iand
    //   745: ldc_w 1342329112
    //   748: ior
    //   749: ldc_w -623478340
    //   752: iand
    //   753: istore #5
    //   755: goto -> 400
    //   758: areturn
    //   759: ldc_w 1699716240
    //   762: ldc_w -768300749
    //   765: ishr
    //   766: ldc_w 1386932489
    //   769: ixor
    //   770: istore #5
    //   772: goto -> 1080
    //   775: ldc_w -986669474
    //   778: ldc_w -1896859940
    //   781: iand
    //   782: ldc_w 2129199832
    //   785: ixor
    //   786: istore #5
    //   788: goto -> 545
    //   791: iload #5
    //   793: ldc_w 502501348
    //   796: iadd
    //   797: ldc_w 1668203705
    //   800: iadd
    //   801: ldc_w 490112873
    //   804: iadd
    //   805: ldc_w 513665451
    //   808: isub
    //   809: ldc_w 1942500585
    //   812: iadd
    //   813: ldc_w 1955288987
    //   816: isub
    //   817: lookupswitch default -> 2161, -728350104 -> 518, -499181306 -> 1283, -361289763 -> 2117, -212325591 -> 2161, 532279073 -> 693, 871553209 -> 335, 1005962258 -> 126, 1436495064 -> 988
    //   892: iload #5
    //   894: ldc_w 894078572
    //   897: isub
    //   898: ldc_w 888133999
    //   901: iadd
    //   902: ldc_w 1175855216
    //   905: iadd
    //   906: ldc_w 1283729606
    //   909: ixor
    //   910: ldc_w 1552570255
    //   913: isub
    //   914: ldc_w 728350803
    //   917: ixor
    //   918: lookupswitch default -> 1184, -1014392486 -> 1184, -603647552 -> 1596
    //   944: ldc_w 1288961
    //   947: ldc_w 1395125680
    //   950: iand
    //   951: ldc_w -1643249666
    //   954: ixor
    //   955: istore #5
    //   957: goto -> 1080
    //   960: ldc_w -2078650812
    //   963: ldc_w -900002478
    //   966: swap
    //   967: ior
    //   968: iconst_0
    //   969: ior
    //   970: ldc_w 276869152
    //   973: iand
    //   974: ldc_w 'ﺂﺬﺪ︼ﹲ'
    //   977: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   982: checkcast java/lang/StringBuilder
    //   985: goto -> 1972
    //   988: pop2
    //   989: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   994: iconst_1
    //   995: anewarray java/lang/Object
    //   998: dup
    //   999: iconst_0
    //   1000: dload_3
    //   1001: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   1006: aastore
    //   1007: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   1012: goto -> 362
    //   1015: ldc_w 2090021355
    //   1018: ldc_w -1061104365
    //   1021: ishl
    //   1022: ldc_w 1363351798
    //   1025: ior
    //   1026: ldc_w -773621505
    //   1029: iand
    //   1030: istore #5
    //   1032: goto -> 545
    //   1035: dload_1
    //   1036: ldc2_w 1.0E9
    //   1039: dcmpl
    //   1040: iflt -> 1015
    //   1043: dload_1
    //   1044: ldc2_w 1.0E9
    //   1047: ddiv
    //   1048: dstore_3
    //   1049: dload_3
    //   1050: dload_3
    //   1051: d2l
    //   1052: l2d
    //   1053: dcmpl
    //   1054: ifne -> 39
    //   1057: ldc_w -2087045707
    //   1060: dup
    //   1061: iushr
    //   1062: sipush #1052
    //   1065: ixor
    //   1066: ldc_w '䩭졭葭'
    //   1069: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1074: checkcast java/lang/StringBuilder
    //   1077: goto -> 1902
    //   1080: iload #5
    //   1082: ldc_w 698916993
    //   1085: iadd
    //   1086: ldc_w 1340471005
    //   1089: iadd
    //   1090: ldc_w 1731984592
    //   1093: iadd
    //   1094: ldc_w 352301521
    //   1097: isub
    //   1098: ldc_w 923738439
    //   1101: isub
    //   1102: ldc_w 1437428188
    //   1105: iadd
    //   1106: lookupswitch default -> 2146, -2005433872 -> 620, -931891419 -> 2146, -1893580 -> 2145, 1024725138 -> 1504
    //   1148: ldc_w -499979581
    //   1151: ldc_w -28275695
    //   1154: ixor
    //   1155: ldc_w 937817753
    //   1158: ixor
    //   1159: istore #5
    //   1161: goto -> 400
    //   1164: ldc_w 1763593079
    //   1167: ldc_w -526433832
    //   1170: ishr
    //   1171: ldc_w 1522637849
    //   1174: ior
    //   1175: ldc_w -604897383
    //   1178: iand
    //   1179: istore #5
    //   1181: goto -> 545
    //   1184: swap
    //   1185: ldc_w 217983519
    //   1188: ldc_w 1386094413
    //   1191: ldc_w 1991965031
    //   1194: iand
    //   1195: imul
    //   1196: ldc_w -1757126311
    //   1199: ixor
    //   1200: dup2
    //   1201: if_icmpge -> 2604
    //   1204: pop
    //   1205: dup2
    //   1206: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1211: sipush #185
    //   1214: ixor
    //   1215: dup
    //   1216: ldc_w 65504
    //   1219: iand
    //   1220: iconst_5
    //   1221: ishr
    //   1222: swap
    //   1223: bipush #11
    //   1225: ishl
    //   1226: ior
    //   1227: sipush #177
    //   1230: iadd
    //   1231: dup
    //   1232: iconst_0
    //   1233: iand
    //   1234: bipush #16
    //   1236: ishr
    //   1237: swap
    //   1238: iconst_0
    //   1239: ishl
    //   1240: ior
    //   1241: dup
    //   1242: ldc 32768
    //   1244: iand
    //   1245: bipush #15
    //   1247: ishr
    //   1248: swap
    //   1249: iconst_1
    //   1250: ishl
    //   1251: ior
    //   1252: i2c
    //   1253: dup
    //   1254: dup2_x2
    //   1255: pop2
    //   1256: dup2_x2
    //   1257: dup2_x1
    //   1258: pop2
    //   1259: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1264: pop
    //   1265: ldc_w -293475858
    //   1268: dup
    //   1269: dup
    //   1270: iushr
    //   1271: imul
    //   1272: iconst_1
    //   1273: ior
    //   1274: ldc_w 1352695829
    //   1277: iand
    //   1278: iadd
    //   1279: swap
    //   1280: goto -> 2624
    //   1283: pop2
    //   1284: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1289: iconst_1
    //   1290: anewarray java/lang/Object
    //   1293: dup
    //   1294: iconst_0
    //   1295: dload_3
    //   1296: d2l
    //   1297: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   1302: aastore
    //   1303: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   1308: goto -> 362
    //   1311: ldc_w 1179382834
    //   1314: dup
    //   1315: dup
    //   1316: iand
    //   1317: iushr
    //   1318: ldc_w -642283935
    //   1321: ior
    //   1322: sipush #-2435
    //   1325: iand
    //   1326: istore #5
    //   1328: goto -> 892
    //   1331: ldc_w 1675826697
    //   1334: dup
    //   1335: isub
    //   1336: ldc_w 663532277
    //   1339: ior
    //   1340: ldc_w 1741665271
    //   1343: iand
    //   1344: istore #5
    //   1346: goto -> 400
    //   1349: ldc_w -1303992451
    //   1352: ldc_w 464065078
    //   1355: dup
    //   1356: isub
    //   1357: iushr
    //   1358: ldc_w 1262180352
    //   1361: ior
    //   1362: ldc_w 1799313462
    //   1365: iand
    //   1366: istore #5
    //   1368: goto -> 791
    //   1371: ldc_w 1609915374
    //   1374: ldc_w 936219424
    //   1377: ldc_w 1045073666
    //   1380: ior
    //   1381: iand
    //   1382: ldc_w 1078111385
    //   1385: ior
    //   1386: ldc_w -957891107
    //   1389: iand
    //   1390: istore #5
    //   1392: goto -> 545
    //   1395: swap
    //   1396: ldc_w -457342185
    //   1399: ldc_w 1473675757
    //   1402: imul
    //   1403: ldc_w -1464143032
    //   1406: ixor
    //   1407: dup2
    //   1408: if_icmpge -> 1580
    //   1411: pop
    //   1412: dup2
    //   1413: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1418: dup
    //   1419: ldc 49152
    //   1421: iand
    //   1422: bipush #14
    //   1424: ishr
    //   1425: swap
    //   1426: iconst_2
    //   1427: ishl
    //   1428: ior
    //   1429: dup
    //   1430: ldc_w 65528
    //   1433: iand
    //   1434: iconst_3
    //   1435: ishr
    //   1436: swap
    //   1437: bipush #13
    //   1439: ishl
    //   1440: ior
    //   1441: dup
    //   1442: ldc 63488
    //   1444: iand
    //   1445: bipush #11
    //   1447: ishr
    //   1448: swap
    //   1449: iconst_5
    //   1450: ishl
    //   1451: ior
    //   1452: dup
    //   1453: ldc_w 65024
    //   1456: iand
    //   1457: bipush #9
    //   1459: ishr
    //   1460: swap
    //   1461: bipush #7
    //   1463: ishl
    //   1464: ior
    //   1465: dup
    //   1466: ldc_w 57344
    //   1469: iand
    //   1470: bipush #13
    //   1472: ishr
    //   1473: swap
    //   1474: iconst_3
    //   1475: ishl
    //   1476: ior
    //   1477: i2c
    //   1478: dup
    //   1479: dup2_x2
    //   1480: pop2
    //   1481: dup2_x2
    //   1482: dup2_x1
    //   1483: pop2
    //   1484: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1489: pop
    //   1490: ldc_w -1944016975
    //   1493: dup
    //   1494: ishl
    //   1495: ldc_w 1331822593
    //   1498: ixor
    //   1499: iadd
    //   1500: swap
    //   1501: goto -> 1148
    //   1504: areturn
    //   1505: swap
    //   1506: ldc_w 1820480890
    //   1509: dup
    //   1510: iushr
    //   1511: bipush #30
    //   1513: ixor
    //   1514: dup2
    //   1515: if_icmpge -> 380
    //   1518: pop
    //   1519: dup2
    //   1520: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1525: sipush #229
    //   1528: isub
    //   1529: sipush #176
    //   1532: isub
    //   1533: bipush #123
    //   1535: iadd
    //   1536: bipush #54
    //   1538: ixor
    //   1539: dup
    //   1540: ldc_w 65504
    //   1543: iand
    //   1544: iconst_5
    //   1545: ishr
    //   1546: swap
    //   1547: bipush #11
    //   1549: ishl
    //   1550: ior
    //   1551: i2c
    //   1552: dup
    //   1553: dup2_x2
    //   1554: pop2
    //   1555: dup2_x2
    //   1556: dup2_x1
    //   1557: pop2
    //   1558: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1563: pop
    //   1564: ldc_w 773692011
    //   1567: dup
    //   1568: ixor
    //   1569: iconst_1
    //   1570: ior
    //   1571: ldc_w 603712095
    //   1574: iand
    //   1575: iadd
    //   1576: swap
    //   1577: goto -> 311
    //   1580: ldc_w 1014477022
    //   1583: ldc_w -532583353
    //   1586: ixor
    //   1587: ldc_w 1619732720
    //   1590: ixor
    //   1591: istore #5
    //   1593: goto -> 791
    //   1596: swap
    //   1597: ldc_w -1770819373
    //   1600: ldc_w -27696730
    //   1603: ishl
    //   1604: ldc_w -1663290172
    //   1607: ixor
    //   1608: dup2
    //   1609: if_icmpge -> 87
    //   1612: pop
    //   1613: dup2
    //   1614: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1619: iconst_2
    //   1620: iadd
    //   1621: bipush #86
    //   1623: isub
    //   1624: dup
    //   1625: ldc_w 65535
    //   1628: iand
    //   1629: iconst_0
    //   1630: ishr
    //   1631: swap
    //   1632: bipush #16
    //   1634: ishl
    //   1635: ior
    //   1636: sipush #212
    //   1639: isub
    //   1640: dup
    //   1641: ldc 65520
    //   1643: iand
    //   1644: iconst_4
    //   1645: ishr
    //   1646: swap
    //   1647: bipush #12
    //   1649: ishl
    //   1650: ior
    //   1651: i2c
    //   1652: dup
    //   1653: dup2_x2
    //   1654: pop2
    //   1655: dup2_x2
    //   1656: dup2_x1
    //   1657: pop2
    //   1658: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1663: pop
    //   1664: ldc_w -1873029419
    //   1667: ldc_w -2131943754
    //   1670: dup2
    //   1671: ishl
    //   1672: ior
    //   1673: isub
    //   1674: iconst_0
    //   1675: ior
    //   1676: ldc_w 1049697
    //   1679: iand
    //   1680: iadd
    //   1681: swap
    //   1682: goto -> 1311
    //   1685: ldc_w 656259564
    //   1688: ldc_w 1812875170
    //   1691: iushr
    //   1692: ldc_w 1083180032
    //   1695: ior
    //   1696: ldc_w 1475412993
    //   1699: iand
    //   1700: istore #5
    //   1702: goto -> 545
    //   1705: iload #5
    //   1707: ldc_w 488935470
    //   1710: ixor
    //   1711: ldc_w 1702481484
    //   1714: ixor
    //   1715: ldc_w 1382879953
    //   1718: ixor
    //   1719: ldc_w 1830848533
    //   1722: ixor
    //   1723: ldc_w 349715441
    //   1726: ixor
    //   1727: ldc_w 1655078237
    //   1730: isub
    //   1731: lookupswitch default -> 960, -1187076627 -> 288, -421520730 -> 960, -53188952 -> 1772, 1631260906 -> 154
    //   1772: ldc_w -309567045
    //   1775: ldc_w -1562151473
    //   1778: swap
    //   1779: iand
    //   1780: ldc_w -1602199157
    //   1783: ixor
    //   1784: ldc_w 'લઞૢாମ'
    //   1787: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1792: checkcast java/lang/StringBuilder
    //   1795: goto -> 184
    //   1798: swap
    //   1799: ldc_w -568284055
    //   1802: dup
    //   1803: ixor
    //   1804: iconst_5
    //   1805: ior
    //   1806: ldc_w -1275569937
    //   1809: iand
    //   1810: dup2
    //   1811: if_icmpge -> 2101
    //   1814: pop
    //   1815: dup2
    //   1816: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1821: bipush #71
    //   1823: ixor
    //   1824: bipush #113
    //   1826: ixor
    //   1827: dup
    //   1828: ldc 65520
    //   1830: iand
    //   1831: iconst_4
    //   1832: ishr
    //   1833: swap
    //   1834: bipush #12
    //   1836: ishl
    //   1837: ior
    //   1838: sipush #161
    //   1841: ixor
    //   1842: dup
    //   1843: ldc 49152
    //   1845: iand
    //   1846: bipush #14
    //   1848: ishr
    //   1849: swap
    //   1850: iconst_2
    //   1851: ishl
    //   1852: ior
    //   1853: i2c
    //   1854: dup
    //   1855: dup2_x2
    //   1856: pop2
    //   1857: dup2_x2
    //   1858: dup2_x1
    //   1859: pop2
    //   1860: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1865: pop
    //   1866: ldc_w -1955142130
    //   1869: ldc_w -128177299
    //   1872: iadd
    //   1873: ldc_w -2083319430
    //   1876: ixor
    //   1877: iadd
    //   1878: swap
    //   1879: goto -> 184
    //   1882: ldc_w 959592386
    //   1885: ldc_w -742491123
    //   1888: iushr
    //   1889: ldc_w -1262876672
    //   1892: ior
    //   1893: ldc_w -21029064
    //   1896: iand
    //   1897: istore #5
    //   1899: goto -> 791
    //   1902: ldc_w -454327486
    //   1905: ldc_w -1314987258
    //   1908: imul
    //   1909: ldc_w 860689274
    //   1912: ixor
    //   1913: istore #5
    //   1915: goto -> 400
    //   1918: iload #5
    //   1920: ldc_w 258267279
    //   1923: iadd
    //   1924: ldc_w 779341023
    //   1927: iadd
    //   1928: ldc_w 221380881
    //   1931: ixor
    //   1932: ldc_w 287890409
    //   1935: ixor
    //   1936: ldc_w 48877856
    //   1939: iadd
    //   1940: ldc_w 604359770
    //   1943: iadd
    //   1944: lookupswitch default -> 59, -28289274 -> 2356, 2016818745 -> 59
    //   1972: ldc_w 759740143
    //   1975: ldc_w 1024777154
    //   1978: iand
    //   1979: ldc_w 1420550364
    //   1982: ior
    //   1983: ldc_w -693114403
    //   1986: iand
    //   1987: istore #5
    //   1989: goto -> 400
    //   1992: swap
    //   1993: ldc_w -2007906963
    //   1996: dup
    //   1997: ldc_w 421310334
    //   2000: iadd
    //   2001: ishr
    //   2002: iconst_5
    //   2003: ior
    //   2004: ldc_w 193925
    //   2007: iand
    //   2008: dup2
    //   2009: if_icmpge -> 3
    //   2012: pop
    //   2013: dup2
    //   2014: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2019: dup
    //   2020: ldc 65534
    //   2022: iand
    //   2023: iconst_1
    //   2024: ishr
    //   2025: swap
    //   2026: bipush #15
    //   2028: ishl
    //   2029: ior
    //   2030: dup
    //   2031: ldc_w 65024
    //   2034: iand
    //   2035: bipush #9
    //   2037: ishr
    //   2038: swap
    //   2039: bipush #7
    //   2041: ishl
    //   2042: ior
    //   2043: dup
    //   2044: ldc_w 65532
    //   2047: iand
    //   2048: iconst_2
    //   2049: ishr
    //   2050: swap
    //   2051: bipush #14
    //   2053: ishl
    //   2054: ior
    //   2055: sipush #250
    //   2058: ixor
    //   2059: dup
    //   2060: ldc 63488
    //   2062: iand
    //   2063: bipush #11
    //   2065: ishr
    //   2066: swap
    //   2067: iconst_5
    //   2068: ishl
    //   2069: ior
    //   2070: i2c
    //   2071: dup
    //   2072: dup2_x2
    //   2073: pop2
    //   2074: dup2_x2
    //   2075: dup2_x1
    //   2076: pop2
    //   2077: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2082: pop
    //   2083: ldc_w 929155248
    //   2086: ldc_w 1145420413
    //   2089: ixor
    //   2090: iconst_0
    //   2091: ior
    //   2092: ldc_w -1932394189
    //   2095: iand
    //   2096: iadd
    //   2097: swap
    //   2098: goto -> 1331
    //   2101: ldc_w -1961128339
    //   2104: ldc_w -1988785459
    //   2107: isub
    //   2108: ldc_w 1425568031
    //   2111: ixor
    //   2112: istore #5
    //   2114: goto -> 791
    //   2117: pop2
    //   2118: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2123: iconst_1
    //   2124: anewarray java/lang/Object
    //   2127: dup
    //   2128: iconst_0
    //   2129: dload_3
    //   2130: d2l
    //   2131: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   2136: aastore
    //   2137: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   2142: goto -> 679
    //   2145: areturn
    //   2146: areturn
    //   2147: ldc_w 1682022294
    //   2150: dup
    //   2151: iand
    //   2152: ldc_w 745292683
    //   2155: ixor
    //   2156: istore #5
    //   2158: goto -> 1705
    //   2161: pop2
    //   2162: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2167: iconst_1
    //   2168: anewarray java/lang/Object
    //   2171: dup
    //   2172: iconst_0
    //   2173: dload_3
    //   2174: d2l
    //   2175: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   2180: aastore
    //   2181: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   2186: goto -> 759
    //   2189: dload_1
    //   2190: ldc2_w 1.0E12
    //   2193: dcmpl
    //   2194: iflt -> 775
    //   2197: dload_1
    //   2198: ldc2_w 1.0E12
    //   2201: ddiv
    //   2202: dstore_3
    //   2203: dload_3
    //   2204: dload_3
    //   2205: d2l
    //   2206: l2d
    //   2207: dcmpl
    //   2208: ifne -> 2147
    //   2211: ldc_w -1142359245
    //   2214: dup
    //   2215: ishl
    //   2216: iconst_0
    //   2217: ior
    //   2218: ldc_w 639856429
    //   2221: iand
    //   2222: ldc_w '羡㾱㾭'
    //   2225: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2230: checkcast java/lang/StringBuilder
    //   2233: goto -> 19
    //   2236: swap
    //   2237: ldc_w 1784724568
    //   2240: ldc_w 596073847
    //   2243: iushr
    //   2244: iconst_3
    //   2245: ior
    //   2246: ldc_w 553479939
    //   2249: iand
    //   2250: dup2
    //   2251: if_icmpge -> 1349
    //   2254: pop
    //   2255: dup2
    //   2256: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2261: dup
    //   2262: ldc_w 65535
    //   2265: iand
    //   2266: iconst_0
    //   2267: ishr
    //   2268: swap
    //   2269: bipush #16
    //   2271: ishl
    //   2272: ior
    //   2273: sipush #225
    //   2276: isub
    //   2277: bipush #37
    //   2279: iadd
    //   2280: sipush #143
    //   2283: ixor
    //   2284: bipush #55
    //   2286: isub
    //   2287: i2c
    //   2288: dup
    //   2289: dup2_x2
    //   2290: pop2
    //   2291: dup2_x2
    //   2292: dup2_x1
    //   2293: pop2
    //   2294: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2299: pop
    //   2300: ldc_w -1391847196
    //   2303: ldc_w -1123821673
    //   2306: ishl
    //   2307: iconst_1
    //   2308: ior
    //   2309: ldc_w 158653063
    //   2312: iand
    //   2313: iadd
    //   2314: swap
    //   2315: goto -> 738
    //   2318: dload_1
    //   2319: dload_1
    //   2320: d2l
    //   2321: l2d
    //   2322: dcmpl
    //   2323: ifne -> 1164
    //   2326: ldc_w 45830406
    //   2329: ldc_w -1832194239
    //   2332: dup2
    //   2333: ishr
    //   2334: ixor
    //   2335: ior
    //   2336: iconst_0
    //   2337: ior
    //   2338: ldc_w 608217145
    //   2341: iand
    //   2342: ldc_w ''
    //   2345: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2350: checkcast java/lang/StringBuilder
    //   2353: goto -> 2624
    //   2356: pop2
    //   2357: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2362: iconst_1
    //   2363: anewarray java/lang/Object
    //   2366: dup
    //   2367: iconst_0
    //   2368: dload_1
    //   2369: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   2374: aastore
    //   2375: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   2380: goto -> 758
    //   2383: ldc_w -632101513
    //   2386: ldc_w -932692379
    //   2389: ixor
    //   2390: iconst_0
    //   2391: ior
    //   2392: ldc_w -373227488
    //   2395: iand
    //   2396: ldc_w '͸Јиވ'
    //   2399: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2404: checkcast java/lang/StringBuilder
    //   2407: goto -> 1311
    //   2410: swap
    //   2411: ldc_w 1014745699
    //   2414: ldc_w -409274108
    //   2417: iadd
    //   2418: iconst_5
    //   2419: ior
    //   2420: ldc_w -2100809707
    //   2423: iand
    //   2424: dup2
    //   2425: if_icmpge -> 1882
    //   2428: pop
    //   2429: dup2
    //   2430: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2435: dup
    //   2436: iconst_0
    //   2437: iand
    //   2438: bipush #16
    //   2440: ishr
    //   2441: swap
    //   2442: iconst_0
    //   2443: ishl
    //   2444: ior
    //   2445: sipush #220
    //   2448: ixor
    //   2449: sipush #155
    //   2452: iadd
    //   2453: dup
    //   2454: ldc 65534
    //   2456: iand
    //   2457: iconst_1
    //   2458: ishr
    //   2459: swap
    //   2460: bipush #15
    //   2462: ishl
    //   2463: ior
    //   2464: sipush #169
    //   2467: iadd
    //   2468: i2c
    //   2469: dup
    //   2470: dup2_x2
    //   2471: pop2
    //   2472: dup2_x2
    //   2473: dup2_x1
    //   2474: pop2
    //   2475: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2480: pop
    //   2481: ldc_w -1698284281
    //   2484: dup
    //   2485: ior
    //   2486: iconst_0
    //   2487: ior
    //   2488: ldc_w 20480209
    //   2491: iand
    //   2492: iadd
    //   2493: swap
    //   2494: goto -> 1972
    //   2497: swap
    //   2498: ldc_w -864046714
    //   2501: ldc_w 24075124
    //   2504: isub
    //   2505: ldc_w -888121839
    //   2508: ixor
    //   2509: dup2
    //   2510: if_icmpge -> 720
    //   2513: pop
    //   2514: dup2
    //   2515: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2520: sipush #162
    //   2523: isub
    //   2524: sipush #243
    //   2527: ixor
    //   2528: sipush #200
    //   2531: iadd
    //   2532: dup
    //   2533: ldc_w 65535
    //   2536: iand
    //   2537: iconst_0
    //   2538: ishr
    //   2539: swap
    //   2540: bipush #16
    //   2542: ishl
    //   2543: ior
    //   2544: dup
    //   2545: ldc_w 65024
    //   2548: iand
    //   2549: bipush #9
    //   2551: ishr
    //   2552: swap
    //   2553: bipush #7
    //   2555: ishl
    //   2556: ior
    //   2557: i2c
    //   2558: dup
    //   2559: dup2_x2
    //   2560: pop2
    //   2561: dup2_x2
    //   2562: dup2_x1
    //   2563: pop2
    //   2564: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2569: pop
    //   2570: ldc_w 1891182840
    //   2573: ldc_w 2024926538
    //   2576: iand
    //   2577: ldc_w 1890658377
    //   2580: ixor
    //   2581: iadd
    //   2582: swap
    //   2583: goto -> 1902
    //   2586: ldc_w 1172512283
    //   2589: dup
    //   2590: ishr
    //   2591: ldc_w 1661421917
    //   2594: ior
    //   2595: ldc_w 1936195039
    //   2598: iand
    //   2599: istore #5
    //   2601: goto -> 791
    //   2604: ldc_w 1168350094
    //   2607: ldc_w -2060887808
    //   2610: ishr
    //   2611: ldc_w 251731161
    //   2614: ior
    //   2615: ldc_w 265551097
    //   2618: iand
    //   2619: istore #5
    //   2621: goto -> 1918
    //   2624: ldc_w 323469180
    //   2627: ldc_w 353113117
    //   2630: dup
    //   2631: isub
    //   2632: iand
    //   2633: ldc_w -1003279125
    //   2636: ixor
    //   2637: istore #5
    //   2639: goto -> 892
    //   2642: dload_1
    //   2643: ldc2_w 1000000.0
    //   2646: dcmpl
    //   2647: iflt -> 1371
    //   2650: dload_1
    //   2651: ldc2_w 1000000.0
    //   2654: ddiv
    //   2655: dstore_3
    //   2656: dload_3
    //   2657: dload_3
    //   2658: d2l
    //   2659: l2d
    //   2660: dcmpl
    //   2661: ifne -> 500
    //   2664: ldc_w 374967060
    //   2667: ldc_w 523242482
    //   2670: swap
    //   2671: ior
    //   2672: iconst_0
    //   2673: ior
    //   2674: ldc_w 537284616
    //   2677: iand
    //   2678: ldc_w 'ƏÐÇ'
    //   2681: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2686: checkcast java/lang/StringBuilder
    //   2689: goto -> 738
  }
  
  static {
    // Byte code:
    //   0: ldc bq
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc_w 522986039
    //   8: dup
    //   9: isub
    //   10: sipush #193
    //   13: ixor
    //   14: anewarray java/lang/invoke/MethodHandle
    //   17: putstatic bq.wxx : [Ljava/lang/invoke/MethodHandle;
    //   20: goto -> 87
    //   23: <illegal opcode> JNT : ()Lnet/minecraft/class_2583;
    //   28: iconst_0
    //   29: <illegal opcode> JNT : (Z)Ljava/lang/Boolean;
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   39: iconst_0
    //   40: <illegal opcode> JNT : (Z)Ljava/lang/Boolean;
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   50: iconst_0
    //   51: <illegal opcode> JNT : (Z)Ljava/lang/Boolean;
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   61: iconst_0
    //   62: <illegal opcode> JNT : (Z)Ljava/lang/Boolean;
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   72: iconst_0
    //   73: <illegal opcode> JNT : (Z)Ljava/lang/Boolean;
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   83: putstatic bq.xju : Lnet/minecraft/class_2583;
    //   86: return
    //   87: goto -> 23
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1336
    //   3: ixor
    //   4: goto -> 1011
    //   7: ldc_w -32436195
    //   10: goto -> 1332
    //   13: ldc_w 277777543
    //   16: goto -> 153
    //   19: iand
    //   20: bipush #12
    //   22: goto -> 764
    //   25: ishr
    //   26: swap
    //   27: bipush #12
    //   29: goto -> 69
    //   32: iadd
    //   33: goto -> 94
    //   36: pop2
    //   37: invokevirtual toString : ()Ljava/lang/String;
    //   40: astore #5
    //   42: aload_3
    //   43: iconst_2
    //   44: aaload
    //   45: checkcast java/lang/String
    //   48: new java/lang/StringBuilder
    //   51: dup
    //   52: dup2_x1
    //   53: pop2
    //   54: invokespecial <init> : (Ljava/lang/String;)V
    //   57: ldc_w -147639403
    //   60: goto -> 520
    //   63: ishr
    //   64: swap
    //   65: iconst_1
    //   66: goto -> 610
    //   69: ishl
    //   70: goto -> 1022
    //   73: bipush #126
    //   75: goto -> 1383
    //   78: isub
    //   79: goto -> 686
    //   82: ldc_w 1305706615
    //   85: goto -> 1324
    //   88: ldc_w 1333306979
    //   91: goto -> 1188
    //   94: iconst_0
    //   95: goto -> 585
    //   98: ishr
    //   99: swap
    //   100: bipush #13
    //   102: goto -> 1345
    //   105: dup
    //   106: goto -> 1117
    //   109: dup
    //   110: ldc_w 64512
    //   113: goto -> 1156
    //   116: ishl
    //   117: ior
    //   118: goto -> 526
    //   121: iadd
    //   122: goto -> 880
    //   125: iadd
    //   126: goto -> 714
    //   129: if_icmpge -> 1054
    //   132: goto -> 1206
    //   135: iconst_1
    //   136: ior
    //   137: goto -> 146
    //   140: bipush #120
    //   142: iadd
    //   143: goto -> 1089
    //   146: ldc_w -17233755
    //   149: iand
    //   150: goto -> 480
    //   153: iand
    //   154: goto -> 1026
    //   157: i2c
    //   158: goto -> 397
    //   161: iconst_0
    //   162: goto -> 208
    //   165: dup
    //   166: dup2_x2
    //   167: pop2
    //   168: dup2_x2
    //   169: dup2_x1
    //   170: pop2
    //   171: invokevirtual setCharAt : (IC)V
    //   174: goto -> 735
    //   177: ldc_w 2117979316
    //   180: goto -> 937
    //   183: iand
    //   184: bipush #13
    //   186: goto -> 1150
    //   189: isub
    //   190: goto -> 251
    //   193: ior
    //   194: goto -> 1269
    //   197: iadd
    //   198: goto -> 788
    //   201: ishr
    //   202: swap
    //   203: bipush #10
    //   205: goto -> 288
    //   208: ior
    //   209: goto -> 261
    //   212: iconst_4
    //   213: goto -> 25
    //   216: dup
    //   217: ldc_w 57344
    //   220: goto -> 183
    //   223: ixor
    //   224: goto -> 1037
    //   227: ldc_w 1357342310
    //   230: goto -> 642
    //   233: sipush #188
    //   236: isub
    //   237: goto -> 216
    //   240: dup
    //   241: ldc_w 65528
    //   244: goto -> 1213
    //   247: iadd
    //   248: goto -> 835
    //   251: ldc_w 520113876
    //   254: goto -> 125
    //   257: isub
    //   258: goto -> 752
    //   261: ldc_w 885431272
    //   264: goto -> 435
    //   267: aload_2
    //   268: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   271: goto -> 825
    //   274: ldc_w 487123612
    //   277: goto -> 321
    //   280: aaload
    //   281: goto -> 1104
    //   284: dup2
    //   285: goto -> 129
    //   288: ishl
    //   289: ior
    //   290: goto -> 157
    //   293: ldc_w -61624257
    //   296: goto -> 389
    //   299: aload_0
    //   300: aload #7
    //   302: aload #5
    //   304: aload #6
    //   306: ldc bq
    //   308: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   311: goto -> 839
    //   314: sipush #180
    //   317: iadd
    //   318: goto -> 109
    //   321: iadd
    //   322: goto -> 484
    //   325: ldc_w 718253263
    //   328: goto -> 457
    //   331: aload_0
    //   332: aload #7
    //   334: aload #6
    //   336: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   339: goto -> 839
    //   342: bipush #19
    //   344: isub
    //   345: goto -> 474
    //   348: aload_0
    //   349: aload #7
    //   351: aload #5
    //   353: aload #6
    //   355: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   358: goto -> 839
    //   361: sipush #211
    //   364: ixor
    //   365: goto -> 73
    //   368: ixor
    //   369: iushr
    //   370: goto -> 446
    //   373: sipush #136
    //   376: goto -> 223
    //   379: iadd
    //   380: goto -> 758
    //   383: ldc_w 1009983928
    //   386: goto -> 672
    //   389: ldc_w 978774066
    //   392: dup2
    //   393: ishr
    //   394: goto -> 368
    //   397: dup
    //   398: dup2_x2
    //   399: pop2
    //   400: dup2_x2
    //   401: dup2_x1
    //   402: pop2
    //   403: invokevirtual setCharAt : (IC)V
    //   406: goto -> 897
    //   409: pop
    //   410: goto -> 739
    //   413: swap
    //   414: dup
    //   415: invokevirtual length : ()I
    //   418: swap
    //   419: dup_x2
    //   420: pop
    //   421: goto -> 1233
    //   424: i2c
    //   425: goto -> 105
    //   428: sipush #214
    //   431: iadd
    //   432: goto -> 424
    //   435: iand
    //   436: goto -> 720
    //   439: ldc_w 65024
    //   442: iand
    //   443: goto -> 1200
    //   446: iconst_1
    //   447: ior
    //   448: goto -> 856
    //   451: ldc_w 935343776
    //   454: goto -> 78
    //   457: iadd
    //   458: goto -> 227
    //   461: ldc_w -1033923908
    //   464: goto -> 930
    //   467: dup
    //   468: ldc_w 65472
    //   471: goto -> 514
    //   474: dup
    //   475: ldc 32768
    //   477: goto -> 1359
    //   480: iadd
    //   481: goto -> 1210
    //   484: ldc_w 731816266
    //   487: goto -> 704
    //   490: ishl
    //   491: ior
    //   492: goto -> 746
    //   495: iand
    //   496: iconst_5
    //   497: goto -> 917
    //   500: isub
    //   501: goto -> 383
    //   504: ixor
    //   505: goto -> 280
    //   508: ldc_w 775844723
    //   511: goto -> 566
    //   514: iand
    //   515: bipush #6
    //   517: goto -> 201
    //   520: ldc_w -667095365
    //   523: goto -> 32
    //   526: sipush #213
    //   529: iadd
    //   530: goto -> 428
    //   533: ldc_w -1173927544
    //   536: goto -> 863
    //   539: iconst_0
    //   540: goto -> 1265
    //   543: ldc_w -1069392633
    //   546: goto -> 1138
    //   549: iadd
    //   550: goto -> 700
    //   553: dup
    //   554: ldc 61440
    //   556: goto -> 19
    //   559: dup2
    //   560: invokevirtual charAt : (I)C
    //   563: goto -> 314
    //   566: iadd
    //   567: goto -> 88
    //   570: ixor
    //   571: goto -> 651
    //   574: dup
    //   575: ldc_w 65528
    //   578: goto -> 955
    //   581: ixor
    //   582: goto -> 274
    //   585: ior
    //   586: goto -> 13
    //   589: ishr
    //   590: swap
    //   591: bipush #13
    //   593: goto -> 974
    //   596: isub
    //   597: goto -> 1354
    //   600: ixor
    //   601: goto -> 325
    //   604: ldc_w 455749836
    //   607: goto -> 600
    //   610: ishl
    //   611: ior
    //   612: goto -> 140
    //   615: ishl
    //   616: goto -> 161
    //   619: ixor
    //   620: goto -> 1373
    //   623: ldc_w 2026717923
    //   626: goto -> 1128
    //   629: ldc_w 1148808248
    //   632: goto -> 1050
    //   635: ishr
    //   636: swap
    //   637: bipush #6
    //   639: goto -> 1145
    //   642: ixor
    //   643: goto -> 629
    //   646: ishl
    //   647: ior
    //   648: goto -> 553
    //   651: ldc_w 1146706472
    //   654: goto -> 676
    //   657: isub
    //   658: goto -> 604
    //   661: iadd
    //   662: goto -> 1259
    //   665: dup
    //   666: ldc_w 65024
    //   669: goto -> 1162
    //   672: ixor
    //   673: goto -> 1111
    //   676: isub
    //   677: goto -> 924
    //   680: bipush #22
    //   682: ixor
    //   683: goto -> 233
    //   686: ldc_w 1751233628
    //   689: goto -> 121
    //   692: getstatic bq.wxx : [Ljava/lang/invoke/MethodHandle;
    //   695: iload #10
    //   697: goto -> 1178
    //   700: i2c
    //   701: goto -> 165
    //   704: ixor
    //   705: goto -> 941
    //   708: if_icmpge -> 791
    //   711: goto -> 409
    //   714: ldc_w 1260176736
    //   717: goto -> 657
    //   720: swap
    //   721: dup
    //   722: invokevirtual length : ()I
    //   725: swap
    //   726: dup_x2
    //   727: pop
    //   728: goto -> 886
    //   731: pop
    //   732: goto -> 781
    //   735: pop
    //   736: goto -> 1172
    //   739: dup2
    //   740: invokevirtual charAt : (I)C
    //   743: goto -> 361
    //   746: bipush #22
    //   748: isub
    //   749: goto -> 240
    //   752: sipush #138
    //   755: goto -> 247
    //   758: ldc_w 731816266
    //   761: goto -> 1100
    //   764: ishr
    //   765: swap
    //   766: iconst_4
    //   767: goto -> 776
    //   770: ldc_w 786282183
    //   773: goto -> 1328
    //   776: ishl
    //   777: ior
    //   778: goto -> 1043
    //   781: dup2
    //   782: invokevirtual charAt : (I)C
    //   785: goto -> 1218
    //   788: goto -> 1026
    //   791: pop2
    //   792: invokevirtual toString : ()Ljava/lang/String;
    //   795: iconst_0
    //   796: ldc bq
    //   798: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   801: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   804: astore #7
    //   806: iload #4
    //   808: goto -> 623
    //   811: aload_3
    //   812: iconst_4
    //   813: aaload
    //   814: checkcast java/lang/Integer
    //   817: invokevirtual intValue : ()I
    //   820: istore #10
    //   822: goto -> 692
    //   825: astore_0
    //   826: new java/lang/invoke/MutableCallSite
    //   829: dup
    //   830: aload_0
    //   831: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   834: areturn
    //   835: dup
    //   836: goto -> 1222
    //   839: dup
    //   840: getstatic bq.wxx : [Ljava/lang/invoke/MethodHandle;
    //   843: swap
    //   844: iload #10
    //   846: goto -> 177
    //   849: ldc_w -1309146065
    //   852: ior
    //   853: goto -> 615
    //   856: ldc_w -2012597969
    //   859: iand
    //   860: goto -> 197
    //   863: dup2
    //   864: imul
    //   865: goto -> 1350
    //   868: ldc_w -1881419701
    //   871: goto -> 849
    //   874: if_icmpge -> 36
    //   877: goto -> 731
    //   880: ldc_w 1459045609
    //   883: goto -> 189
    //   886: dup2
    //   887: goto -> 708
    //   890: ishr
    //   891: swap
    //   892: bipush #7
    //   894: goto -> 490
    //   897: pop
    //   898: goto -> 293
    //   901: ldc_w 1146706472
    //   904: goto -> 500
    //   907: ldc_w 1333306979
    //   910: goto -> 504
    //   913: ixor
    //   914: goto -> 770
    //   917: ishr
    //   918: swap
    //   919: bipush #11
    //   921: goto -> 116
    //   924: ldc_w 1009983928
    //   927: goto -> 581
    //   930: ldc_w -944155004
    //   933: ior
    //   934: goto -> 193
    //   937: ixor
    //   938: goto -> 1227
    //   941: ldc_w 775844723
    //   944: goto -> 947
    //   947: iadd
    //   948: goto -> 907
    //   951: ixor
    //   952: goto -> 901
    //   955: iand
    //   956: iconst_3
    //   957: goto -> 589
    //   960: new java/lang/UnsupportedOperationException
    //   963: dup
    //   964: ldc_w 'Unsupported handle type!'
    //   967: invokespecial <init> : (Ljava/lang/String;)V
    //   970: athrow
    //   971: goto -> 720
    //   974: ishl
    //   975: ior
    //   976: goto -> 467
    //   979: aload_3
    //   980: iconst_0
    //   981: aaload
    //   982: checkcast java/lang/Integer
    //   985: invokevirtual intValue : ()I
    //   988: istore #4
    //   990: aload_3
    //   991: iconst_1
    //   992: aaload
    //   993: checkcast java/lang/String
    //   996: new java/lang/StringBuilder
    //   999: dup
    //   1000: dup2_x1
    //   1001: pop2
    //   1002: invokespecial <init> : (Ljava/lang/String;)V
    //   1005: ldc_w 506586518
    //   1008: goto -> 461
    //   1011: bipush #40
    //   1013: goto -> 257
    //   1016: ldc_w 871316901
    //   1019: goto -> 951
    //   1022: ior
    //   1023: goto -> 1339
    //   1026: swap
    //   1027: dup
    //   1028: invokevirtual length : ()I
    //   1031: swap
    //   1032: dup_x2
    //   1033: pop
    //   1034: goto -> 284
    //   1037: sipush #177
    //   1040: goto -> 619
    //   1043: sipush #253
    //   1046: ixor
    //   1047: goto -> 1132
    //   1050: ixor
    //   1051: goto -> 1275
    //   1054: pop2
    //   1055: invokevirtual toString : ()Ljava/lang/String;
    //   1058: ldc bq
    //   1060: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1063: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1066: astore #6
    //   1068: aload_3
    //   1069: iconst_3
    //   1070: aaload
    //   1071: checkcast java/lang/String
    //   1074: new java/lang/StringBuilder
    //   1077: dup
    //   1078: dup2_x1
    //   1079: pop2
    //   1080: invokespecial <init> : (Ljava/lang/String;)V
    //   1083: ldc_w -1948151694
    //   1086: goto -> 868
    //   1089: dup
    //   1090: ldc_w 65504
    //   1093: goto -> 495
    //   1096: ixor
    //   1097: goto -> 413
    //   1100: ixor
    //   1101: goto -> 508
    //   1104: dup
    //   1105: ifnonnull -> 839
    //   1108: goto -> 1196
    //   1111: ldc_w 487123612
    //   1114: goto -> 379
    //   1117: dup2_x2
    //   1118: pop2
    //   1119: dup2_x2
    //   1120: dup2_x1
    //   1121: pop2
    //   1122: invokevirtual setCharAt : (IC)V
    //   1125: goto -> 1184
    //   1128: isub
    //   1129: goto -> 451
    //   1132: bipush #123
    //   1134: ixor
    //   1135: goto -> 574
    //   1138: ldc_w 1265215213
    //   1141: iushr
    //   1142: goto -> 135
    //   1145: ishl
    //   1146: ior
    //   1147: goto -> 680
    //   1150: ishr
    //   1151: swap
    //   1152: iconst_3
    //   1153: goto -> 646
    //   1156: iand
    //   1157: bipush #10
    //   1159: goto -> 635
    //   1162: iand
    //   1163: bipush #9
    //   1165: goto -> 890
    //   1168: iand
    //   1169: goto -> 212
    //   1172: ldc_w -1991315773
    //   1175: goto -> 533
    //   1178: ldc_w 2117979316
    //   1181: goto -> 913
    //   1184: pop
    //   1185: goto -> 543
    //   1188: ixor
    //   1189: goto -> 1250
    //   1192: isub
    //   1193: goto -> 539
    //   1196: pop
    //   1197: goto -> 979
    //   1200: bipush #9
    //   1202: ishr
    //   1203: goto -> 1365
    //   1206: pop
    //   1207: goto -> 559
    //   1210: goto -> 413
    //   1213: iand
    //   1214: iconst_3
    //   1215: goto -> 98
    //   1218: dup
    //   1219: goto -> 439
    //   1222: ldc 65520
    //   1224: goto -> 1168
    //   1227: ldc_w 786282183
    //   1230: goto -> 661
    //   1233: dup2
    //   1234: goto -> 874
    //   1237: aload_0
    //   1238: aload #7
    //   1240: aload #5
    //   1242: aload #6
    //   1244: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1247: goto -> 839
    //   1250: swap
    //   1251: aastore
    //   1252: goto -> 267
    //   1255: iadd
    //   1256: goto -> 971
    //   1259: ldc_w 1305706615
    //   1262: goto -> 1379
    //   1265: ior
    //   1266: goto -> 7
    //   1269: ldc_w -536873026
    //   1272: goto -> 1096
    //   1275: lookupswitch default -> 960, 62034238 -> 299, 471624752 -> 348, 1314039692 -> 1237, 1767087422 -> 1237, 1857483110 -> 331
    //   1324: isub
    //   1325: goto -> 1387
    //   1328: iadd
    //   1329: goto -> 82
    //   1332: iand
    //   1333: goto -> 1255
    //   1336: goto -> 811
    //   1339: sipush #192
    //   1342: goto -> 596
    //   1345: ishl
    //   1346: ior
    //   1347: goto -> 342
    //   1350: ishl
    //   1351: goto -> 1192
    //   1354: bipush #29
    //   1356: goto -> 549
    //   1359: iand
    //   1360: bipush #15
    //   1362: goto -> 63
    //   1365: swap
    //   1366: bipush #7
    //   1368: ishl
    //   1369: ior
    //   1370: goto -> 665
    //   1373: sipush #154
    //   1376: goto -> 3
    //   1379: isub
    //   1380: goto -> 1016
    //   1383: ixor
    //   1384: goto -> 373
    //   1387: ldc_w 871316901
    //   1390: goto -> 570
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1242
    //   3: iadd
    //   4: goto -> 98
    //   7: ldc_w 1320129862
    //   10: goto -> 645
    //   13: iand
    //   14: iconst_2
    //   15: goto -> 157
    //   18: ldc 65520
    //   20: goto -> 409
    //   23: ldc_w 1757672508
    //   26: goto -> 495
    //   29: iadd
    //   30: goto -> 649
    //   33: ldc_w -1228468113
    //   36: ldc_w 427312033
    //   39: goto -> 275
    //   42: isub
    //   43: goto -> 1215
    //   46: iadd
    //   47: goto -> 355
    //   50: dup
    //   51: goto -> 316
    //   54: ldc_w 895019600
    //   57: goto -> 369
    //   60: swap
    //   61: dup
    //   62: invokevirtual length : ()I
    //   65: swap
    //   66: dup_x2
    //   67: pop
    //   68: goto -> 1270
    //   71: iconst_2
    //   72: goto -> 561
    //   75: iand
    //   76: bipush #11
    //   78: goto -> 505
    //   81: dup
    //   82: ldc 63488
    //   84: goto -> 75
    //   87: dup
    //   88: ifnonnull -> 473
    //   91: goto -> 221
    //   94: dup
    //   95: goto -> 417
    //   98: ldc_w 1176187901
    //   101: goto -> 557
    //   104: if_icmpge -> 1156
    //   107: goto -> 909
    //   110: pop
    //   111: goto -> 881
    //   114: ldc_w 895992217
    //   117: goto -> 347
    //   120: ishl
    //   121: goto -> 652
    //   124: ldc_w -292302006
    //   127: goto -> 33
    //   130: iadd
    //   131: goto -> 265
    //   134: bipush #56
    //   136: iadd
    //   137: goto -> 305
    //   140: dup
    //   141: ldc 65520
    //   143: goto -> 664
    //   146: bipush #31
    //   148: goto -> 42
    //   151: ishr
    //   152: swap
    //   153: iconst_0
    //   154: goto -> 1033
    //   157: ishr
    //   158: swap
    //   159: bipush #14
    //   161: goto -> 600
    //   164: ishr
    //   165: goto -> 284
    //   168: dup2
    //   169: goto -> 225
    //   172: dup
    //   173: ldc 65408
    //   175: goto -> 1118
    //   178: sipush #223
    //   181: goto -> 130
    //   184: ldc_w 1466007566
    //   187: goto -> 955
    //   190: bipush #7
    //   192: isub
    //   193: goto -> 146
    //   196: imul
    //   197: goto -> 538
    //   200: isub
    //   201: goto -> 811
    //   204: ldc_w 139528768
    //   207: goto -> 261
    //   210: isub
    //   211: goto -> 899
    //   214: dup2
    //   215: invokevirtual charAt : (I)C
    //   218: goto -> 1232
    //   221: pop
    //   222: goto -> 1300
    //   225: if_icmpge -> 850
    //   228: goto -> 679
    //   231: i2c
    //   232: goto -> 1350
    //   235: ixor
    //   236: goto -> 184
    //   239: bipush #44
    //   241: goto -> 312
    //   244: ishr
    //   245: swap
    //   246: bipush #12
    //   248: goto -> 394
    //   251: dup
    //   252: goto -> 481
    //   255: ldc_w 1344821642
    //   258: goto -> 1136
    //   261: iand
    //   262: goto -> 60
    //   265: bipush #25
    //   267: goto -> 1228
    //   270: iconst_1
    //   271: ior
    //   272: goto -> 586
    //   275: ishl
    //   276: iand
    //   277: goto -> 270
    //   280: iadd
    //   281: goto -> 923
    //   284: iconst_m1
    //   285: goto -> 1211
    //   288: ldc_w 744928639
    //   291: goto -> 336
    //   294: ldc_w 777122814
    //   297: goto -> 164
    //   300: bipush #80
    //   302: goto -> 998
    //   305: dup
    //   306: ldc_w 65532
    //   309: goto -> 13
    //   312: ixor
    //   313: goto -> 977
    //   316: ldc_w 65532
    //   319: goto -> 1224
    //   322: ishl
    //   323: goto -> 629
    //   326: ishl
    //   327: goto -> 1258
    //   330: ldc_w 1412919968
    //   333: goto -> 200
    //   336: iadd
    //   337: goto -> 54
    //   340: ior
    //   341: goto -> 204
    //   344: goto -> 1245
    //   347: isub
    //   348: goto -> 1274
    //   351: iand
    //   352: goto -> 1286
    //   355: dup
    //   356: goto -> 18
    //   359: ior
    //   360: goto -> 698
    //   363: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   366: goto -> 473
    //   369: iadd
    //   370: goto -> 114
    //   373: goto -> 60
    //   376: isub
    //   377: goto -> 288
    //   380: ixor
    //   381: goto -> 756
    //   384: isub
    //   385: goto -> 799
    //   388: ldc_w 548181428
    //   391: goto -> 582
    //   394: ishl
    //   395: ior
    //   396: goto -> 788
    //   399: ixor
    //   400: goto -> 29
    //   403: ldc_w -944761842
    //   406: goto -> 1280
    //   409: iand
    //   410: goto -> 1104
    //   413: dup2
    //   414: goto -> 1038
    //   417: ldc_w 64512
    //   420: goto -> 641
    //   423: swap
    //   424: dup
    //   425: invokevirtual length : ()I
    //   428: swap
    //   429: dup_x2
    //   430: pop
    //   431: goto -> 413
    //   434: sipush #156
    //   437: goto -> 1140
    //   440: bipush #17
    //   442: isub
    //   443: goto -> 134
    //   446: ldc_w 1412919968
    //   449: goto -> 210
    //   452: iconst_0
    //   453: istore #11
    //   455: aload_3
    //   456: iconst_4
    //   457: aaload
    //   458: checkcast java/lang/Integer
    //   461: invokevirtual intValue : ()I
    //   464: istore #10
    //   466: goto -> 1124
    //   469: ixor
    //   470: goto -> 231
    //   473: iload #11
    //   475: ifeq -> 522
    //   478: goto -> 344
    //   481: ldc_w 65535
    //   484: goto -> 351
    //   487: iand
    //   488: goto -> 683
    //   491: ior
    //   492: goto -> 552
    //   495: isub
    //   496: goto -> 1112
    //   499: ldc_w 794104463
    //   502: goto -> 376
    //   505: ishr
    //   506: swap
    //   507: iconst_5
    //   508: goto -> 894
    //   511: new java/lang/UnsupportedOperationException
    //   514: dup
    //   515: ldc_w 'Unsupported handle type!'
    //   518: invokespecial <init> : (Ljava/lang/String;)V
    //   521: athrow
    //   522: dup
    //   523: getstatic bq.wxx : [Ljava/lang/invoke/MethodHandle;
    //   526: swap
    //   527: iload #10
    //   529: goto -> 532
    //   532: ldc_w 1104893514
    //   535: goto -> 1132
    //   538: ldc_w 519250271
    //   541: goto -> 399
    //   544: i2c
    //   545: goto -> 1319
    //   548: ishl
    //   549: goto -> 491
    //   552: bipush #26
    //   554: goto -> 384
    //   557: ixor
    //   558: goto -> 330
    //   561: ishr
    //   562: swap
    //   563: bipush #14
    //   565: goto -> 326
    //   568: i2c
    //   569: goto -> 1048
    //   572: iadd
    //   573: goto -> 499
    //   576: ldc_w 34185218
    //   579: goto -> 487
    //   582: ixor
    //   583: goto -> 1252
    //   586: ldc_w 55441301
    //   589: iand
    //   590: goto -> 983
    //   593: ishr
    //   594: swap
    //   595: bipush #12
    //   597: goto -> 120
    //   600: ishl
    //   601: ior
    //   602: goto -> 140
    //   605: iconst_0
    //   606: goto -> 1220
    //   609: astore_0
    //   610: new java/lang/invoke/MutableCallSite
    //   613: dup
    //   614: aload_0
    //   615: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   618: areturn
    //   619: pop
    //   620: goto -> 124
    //   623: ldc_w 1757672508
    //   626: goto -> 1108
    //   629: ior
    //   630: goto -> 251
    //   633: iconst_0
    //   634: goto -> 1204
    //   637: isub
    //   638: goto -> 840
    //   641: iand
    //   642: goto -> 965
    //   645: isub
    //   646: goto -> 255
    //   649: goto -> 423
    //   652: ior
    //   653: goto -> 94
    //   656: ixor
    //   657: goto -> 446
    //   660: iadd
    //   661: goto -> 605
    //   664: iand
    //   665: iconst_4
    //   666: goto -> 244
    //   669: iadd
    //   670: goto -> 733
    //   673: ldc_w 562936258
    //   676: goto -> 836
    //   679: pop
    //   680: goto -> 214
    //   683: swap
    //   684: dup
    //   685: invokevirtual length : ()I
    //   688: swap
    //   689: dup_x2
    //   690: pop
    //   691: goto -> 168
    //   694: ixor
    //   695: goto -> 434
    //   698: ldc_w 681650885
    //   701: goto -> 846
    //   704: pop2
    //   705: invokevirtual toString : ()Ljava/lang/String;
    //   708: ldc bq
    //   710: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   713: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   716: invokevirtual returnType : ()Ljava/lang/Class;
    //   719: astore #7
    //   721: aload_0
    //   722: aload #6
    //   724: aload #5
    //   726: aload #7
    //   728: iload #4
    //   730: goto -> 673
    //   733: ldc_w 1186659435
    //   736: goto -> 3
    //   739: ishr
    //   740: swap
    //   741: bipush #9
    //   743: goto -> 1341
    //   746: nop
    //   747: nop
    //   748: nop
    //   749: nop
    //   750: nop
    //   751: athrow
    //   752: ixor
    //   753: goto -> 1307
    //   756: ldc_w 1335955143
    //   759: goto -> 877
    //   762: ldc_w -300310197
    //   765: iadd
    //   766: goto -> 660
    //   769: iadd
    //   770: goto -> 373
    //   773: ior
    //   774: goto -> 987
    //   777: sipush #136
    //   780: isub
    //   781: goto -> 50
    //   784: ixor
    //   785: goto -> 1027
    //   788: sipush #225
    //   791: isub
    //   792: goto -> 568
    //   795: isub
    //   796: goto -> 1063
    //   799: bipush #94
    //   801: goto -> 694
    //   804: ishr
    //   805: swap
    //   806: bipush #16
    //   808: goto -> 929
    //   811: swap
    //   812: aastore
    //   813: goto -> 1245
    //   816: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   819: goto -> 473
    //   822: ixor
    //   823: goto -> 300
    //   826: sipush #203
    //   829: goto -> 280
    //   832: iadd
    //   833: goto -> 1144
    //   836: isub
    //   837: goto -> 913
    //   840: ldc_w 1344821642
    //   843: goto -> 1337
    //   846: iand
    //   847: goto -> 769
    //   850: pop2
    //   851: invokevirtual toString : ()Ljava/lang/String;
    //   854: astore #5
    //   856: aload_3
    //   857: iconst_2
    //   858: aaload
    //   859: checkcast java/lang/String
    //   862: new java/lang/StringBuilder
    //   865: dup
    //   866: dup2_x1
    //   867: pop2
    //   868: invokespecial <init> : (Ljava/lang/String;)V
    //   871: ldc_w -475339339
    //   874: goto -> 1192
    //   877: isub
    //   878: goto -> 903
    //   881: dup2
    //   882: invokevirtual charAt : (I)C
    //   885: goto -> 190
    //   888: ldc_w -1768074862
    //   891: goto -> 933
    //   894: ishl
    //   895: ior
    //   896: goto -> 1015
    //   899: aaload
    //   900: goto -> 87
    //   903: ldc_w 2087196654
    //   906: goto -> 795
    //   909: pop
    //   910: goto -> 1020
    //   913: ldc_w 1059584305
    //   916: goto -> 572
    //   919: iadd
    //   920: goto -> 1313
    //   923: sipush #132
    //   926: goto -> 822
    //   929: ishl
    //   930: goto -> 773
    //   933: ldc_w 1310007735
    //   936: goto -> 196
    //   939: ixor
    //   940: goto -> 1262
    //   943: ldc_w 1176187901
    //   946: goto -> 656
    //   949: ldc_w 1104893514
    //   952: goto -> 235
    //   955: ixor
    //   956: goto -> 7
    //   959: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   962: goto -> 473
    //   965: bipush #10
    //   967: goto -> 970
    //   970: ishr
    //   971: swap
    //   972: bipush #6
    //   974: goto -> 322
    //   977: sipush #236
    //   980: goto -> 469
    //   983: iadd
    //   984: goto -> 1060
    //   987: bipush #55
    //   989: goto -> 1303
    //   992: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   995: goto -> 473
    //   998: isub
    //   999: goto -> 544
    //   1002: ldc_w 65535
    //   1005: goto -> 1238
    //   1008: sipush #252
    //   1011: isub
    //   1012: goto -> 440
    //   1015: dup
    //   1016: iconst_0
    //   1017: goto -> 1150
    //   1020: dup2
    //   1021: invokevirtual charAt : (I)C
    //   1024: goto -> 777
    //   1027: ldc_w 500041845
    //   1030: goto -> 669
    //   1033: ishl
    //   1034: ior
    //   1035: goto -> 1008
    //   1038: if_icmpge -> 704
    //   1041: goto -> 110
    //   1044: dup
    //   1045: goto -> 1002
    //   1048: dup
    //   1049: dup2_x2
    //   1050: pop2
    //   1051: dup2_x2
    //   1052: dup2_x1
    //   1053: pop2
    //   1054: invokevirtual setCharAt : (IC)V
    //   1057: goto -> 619
    //   1060: goto -> 683
    //   1063: lookupswitch default -> 511, 917115386 -> 816, 979144945 -> 992, 1274430768 -> 959, 1800534122 -> 363
    //   1104: iconst_4
    //   1105: goto -> 593
    //   1108: isub
    //   1109: goto -> 388
    //   1112: ldc_w 548181428
    //   1115: goto -> 784
    //   1118: iand
    //   1119: bipush #7
    //   1121: goto -> 739
    //   1124: getstatic bq.wxx : [Ljava/lang/invoke/MethodHandle;
    //   1127: iload #10
    //   1129: goto -> 949
    //   1132: ixor
    //   1133: goto -> 1331
    //   1136: ixor
    //   1137: goto -> 623
    //   1140: iadd
    //   1141: goto -> 239
    //   1144: ldc_w 1186659435
    //   1147: goto -> 1266
    //   1150: iand
    //   1151: bipush #16
    //   1153: goto -> 151
    //   1156: pop2
    //   1157: invokevirtual toString : ()Ljava/lang/String;
    //   1160: iconst_0
    //   1161: ldc bq
    //   1163: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1166: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1169: astore #6
    //   1171: aload_3
    //   1172: iconst_3
    //   1173: aaload
    //   1174: checkcast java/lang/String
    //   1177: new java/lang/StringBuilder
    //   1180: dup
    //   1181: dup2_x1
    //   1182: pop2
    //   1183: invokespecial <init> : (Ljava/lang/String;)V
    //   1186: ldc_w -728392095
    //   1189: goto -> 294
    //   1192: dup
    //   1193: goto -> 1200
    //   1196: iconst_0
    //   1197: goto -> 340
    //   1200: iand
    //   1201: goto -> 1196
    //   1204: ishr
    //   1205: swap
    //   1206: bipush #16
    //   1208: goto -> 548
    //   1211: ixor
    //   1212: goto -> 423
    //   1215: bipush #35
    //   1217: goto -> 46
    //   1220: ior
    //   1221: goto -> 576
    //   1224: iand
    //   1225: goto -> 71
    //   1228: ixor
    //   1229: goto -> 1044
    //   1232: bipush #27
    //   1234: iadd
    //   1235: goto -> 172
    //   1238: iand
    //   1239: goto -> 633
    //   1242: goto -> 452
    //   1245: aload_2
    //   1246: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1249: goto -> 609
    //   1252: ldc_w 500041845
    //   1255: goto -> 832
    //   1258: ior
    //   1259: goto -> 178
    //   1262: iconst_1
    //   1263: goto -> 359
    //   1266: iadd
    //   1267: goto -> 943
    //   1270: dup2
    //   1271: goto -> 104
    //   1274: ldc_w 347389788
    //   1277: goto -> 919
    //   1280: ldc_w -2064726980
    //   1283: goto -> 939
    //   1286: iconst_0
    //   1287: goto -> 804
    //   1290: ldc_w 918071095
    //   1293: goto -> 762
    //   1296: pop
    //   1297: goto -> 403
    //   1300: goto -> 1362
    //   1303: ixor
    //   1304: goto -> 826
    //   1307: ldc_w 1320129862
    //   1310: goto -> 637
    //   1313: ldc_w 1441957119
    //   1316: goto -> 380
    //   1319: dup
    //   1320: dup2_x2
    //   1321: pop2
    //   1322: dup2_x2
    //   1323: dup2_x1
    //   1324: pop2
    //   1325: invokevirtual setCharAt : (IC)V
    //   1328: goto -> 1346
    //   1331: ldc_w 1466007566
    //   1334: goto -> 752
    //   1337: ixor
    //   1338: goto -> 23
    //   1341: ishl
    //   1342: ior
    //   1343: goto -> 81
    //   1346: pop
    //   1347: goto -> 888
    //   1350: dup
    //   1351: dup2_x2
    //   1352: pop2
    //   1353: dup2_x2
    //   1354: dup2_x1
    //   1355: pop2
    //   1356: invokevirtual setCharAt : (IC)V
    //   1359: goto -> 1296
    //   1362: aload_3
    //   1363: iconst_0
    //   1364: aaload
    //   1365: checkcast java/lang/Integer
    //   1368: invokevirtual intValue : ()I
    //   1371: istore #4
    //   1373: aload_3
    //   1374: iconst_1
    //   1375: aaload
    //   1376: checkcast java/lang/String
    //   1379: new java/lang/StringBuilder
    //   1382: dup
    //   1383: dup2_x1
    //   1384: pop2
    //   1385: invokespecial <init> : (Ljava/lang/String;)V
    //   1388: ldc_w -744221830
    //   1391: goto -> 1290
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\bq.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */