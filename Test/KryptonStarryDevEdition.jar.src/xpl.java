import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1707;
import net.minecraft.class_1792;

public class xpl extends usf {
  public static Map tf;
  
  public static List pv;
  
  public mo mr;
  
  public to fz;
  
  public dc qv;
  
  public dc wb;
  
  public dc iv;
  
  public int hb;
  
  public int th;
  
  public boolean nh;
  
  public boolean is;
  
  public boolean ho;
  
  public int ua;
  
  public int ff;
  
  public static final MethodHandle[] inm;
  
  public xpl() {
    // Byte code:
    //   0: goto -> 275
    //   3: swap
    //   4: ldc 1016750791
    //   6: ldc 1835782704
    //   8: iand
    //   9: bipush #28
    //   11: ior
    //   12: ldc -1010751235
    //   14: iand
    //   15: dup2
    //   16: if_icmpge -> 865
    //   19: pop
    //   20: dup2
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   26: sipush #140
    //   29: isub
    //   30: sipush #207
    //   33: isub
    //   34: bipush #52
    //   36: iadd
    //   37: dup
    //   38: ldc 65408
    //   40: iand
    //   41: bipush #7
    //   43: ishr
    //   44: swap
    //   45: bipush #9
    //   47: ishl
    //   48: ior
    //   49: dup
    //   50: ldc 65535
    //   52: iand
    //   53: iconst_0
    //   54: ishr
    //   55: swap
    //   56: bipush #16
    //   58: ishl
    //   59: ior
    //   60: i2c
    //   61: dup
    //   62: dup2_x2
    //   63: pop2
    //   64: dup2_x2
    //   65: dup2_x1
    //   66: pop2
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   72: pop
    //   73: ldc -1198143128
    //   75: dup
    //   76: imul
    //   77: ldc -1853588927
    //   79: ixor
    //   80: iadd
    //   81: swap
    //   82: goto -> 1006
    //   85: pop2
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   96: putfield wb : Ldc;
    //   99: aload_0
    //   100: ldc -1669254272
    //   102: ldc -534717722
    //   104: ldc -2054596942
    //   106: ishr
    //   107: imul
    //   108: iconst_0
    //   109: ior
    //   110: ldc 629302043
    //   112: iand
    //   113: ldc 'Ҧ꒦咧쒦쒣Ҧ蒧뒧㒦'
    //   115: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   120: checkcast java/lang/StringBuilder
    //   123: goto -> 1021
    //   126: iload_1
    //   127: ldc 643982975
    //   129: isub
    //   130: ldc 1007463740
    //   132: isub
    //   133: ldc 1554325232
    //   135: iadd
    //   136: ldc 601397841
    //   138: ixor
    //   139: ldc 1168827474
    //   141: isub
    //   142: ldc 564045349
    //   144: isub
    //   145: lookupswitch default -> 742, -2099978260 -> 85, -1870357102 -> 516, 203248051 -> 742
    //   180: ldc -1651382438
    //   182: ldc -649695620
    //   184: ior
    //   185: ldc 562043267
    //   187: ior
    //   188: ldc 1036525483
    //   190: iand
    //   191: istore_1
    //   192: goto -> 1184
    //   195: swap
    //   196: ldc 637478400
    //   198: ldc -309715262
    //   200: ishl
    //   201: ldc -1745053692
    //   203: ixor
    //   204: dup2
    //   205: if_icmpge -> 597
    //   208: pop
    //   209: dup2
    //   210: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   215: sipush #192
    //   218: iadd
    //   219: dup
    //   220: ldc 65532
    //   222: iand
    //   223: iconst_2
    //   224: ishr
    //   225: swap
    //   226: bipush #14
    //   228: ishl
    //   229: ior
    //   230: dup
    //   231: ldc 64512
    //   233: iand
    //   234: bipush #10
    //   236: ishr
    //   237: swap
    //   238: bipush #6
    //   240: ishl
    //   241: ior
    //   242: sipush #212
    //   245: iadd
    //   246: sipush #141
    //   249: ixor
    //   250: i2c
    //   251: dup
    //   252: dup2_x2
    //   253: pop2
    //   254: dup2_x2
    //   255: dup2_x1
    //   256: pop2
    //   257: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   262: pop
    //   263: ldc 1116213830
    //   265: dup
    //   266: ishr
    //   267: ldc 17440840
    //   269: ixor
    //   270: iadd
    //   271: swap
    //   272: goto -> 195
    //   275: ldc -2118235510
    //   277: istore_1
    //   278: goto -> 1107
    //   281: swap
    //   282: ldc 1735203490
    //   284: ldc -68486404
    //   286: swap
    //   287: ishl
    //   288: bipush #41
    //   290: ior
    //   291: ldc 5509167
    //   293: iand
    //   294: dup2
    //   295: if_icmpge -> 396
    //   298: pop
    //   299: dup2
    //   300: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   305: dup
    //   306: ldc 65532
    //   308: iand
    //   309: iconst_2
    //   310: ishr
    //   311: swap
    //   312: bipush #14
    //   314: ishl
    //   315: ior
    //   316: bipush #105
    //   318: ixor
    //   319: dup
    //   320: ldc 65532
    //   322: iand
    //   323: iconst_2
    //   324: ishr
    //   325: swap
    //   326: bipush #14
    //   328: ishl
    //   329: ior
    //   330: dup
    //   331: ldc 61440
    //   333: iand
    //   334: bipush #12
    //   336: ishr
    //   337: swap
    //   338: iconst_4
    //   339: ishl
    //   340: ior
    //   341: dup
    //   342: ldc 65024
    //   344: iand
    //   345: bipush #9
    //   347: ishr
    //   348: swap
    //   349: bipush #7
    //   351: ishl
    //   352: ior
    //   353: i2c
    //   354: dup
    //   355: dup2_x2
    //   356: pop2
    //   357: dup2_x2
    //   358: dup2_x1
    //   359: pop2
    //   360: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   365: pop
    //   366: ldc -1008495358
    //   368: ldc -1769807042
    //   370: dup
    //   371: ixor
    //   372: iushr
    //   373: ldc -1008495357
    //   375: ixor
    //   376: iadd
    //   377: swap
    //   378: goto -> 281
    //   381: ldc 433692561
    //   383: ldc 1567630123
    //   385: ishl
    //   386: ldc 50357501
    //   388: ior
    //   389: ldc -7080451
    //   391: iand
    //   392: istore_1
    //   393: goto -> 126
    //   396: pop2
    //   397: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   402: iconst_m1
    //   403: <illegal opcode> JNT : ()Lyb;
    //   408: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   411: aload_0
    //   412: ldc 333178850
    //   414: ldc 2033809409
    //   416: ldc -493679714
    //   418: ixor
    //   419: iadd
    //   420: ldc -1350149247
    //   422: ixor
    //   423: ldc '䁳恱恲'
    //   425: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   430: checkcast java/lang/StringBuilder
    //   433: goto -> 1244
    //   436: swap
    //   437: ldc -1915330316
    //   439: ldc 810022891
    //   441: imul
    //   442: ldc -1358795787
    //   444: ixor
    //   445: dup2
    //   446: if_icmpge -> 1430
    //   449: pop
    //   450: dup2
    //   451: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   456: sipush #253
    //   459: isub
    //   460: dup
    //   461: ldc 65535
    //   463: iand
    //   464: iconst_0
    //   465: ishr
    //   466: swap
    //   467: bipush #16
    //   469: ishl
    //   470: ior
    //   471: bipush #9
    //   473: ixor
    //   474: bipush #51
    //   476: isub
    //   477: dup
    //   478: ldc 65528
    //   480: iand
    //   481: iconst_3
    //   482: ishr
    //   483: swap
    //   484: bipush #13
    //   486: ishl
    //   487: ior
    //   488: i2c
    //   489: dup
    //   490: dup2_x2
    //   491: pop2
    //   492: dup2_x2
    //   493: dup2_x1
    //   494: pop2
    //   495: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   500: pop
    //   501: ldc -1190685357
    //   503: ldc -1823089731
    //   505: iadd
    //   506: iconst_1
    //   507: ior
    //   508: ldc 564300847
    //   510: iand
    //   511: iadd
    //   512: swap
    //   513: goto -> 436
    //   516: pop2
    //   517: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   522: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   527: putfield qv : Ldc;
    //   530: aload_0
    //   531: ldc -543015036
    //   533: ldc 1914665998
    //   535: ishl
    //   536: iconst_0
    //   537: ior
    //   538: ldc 1881047966
    //   540: iand
    //   541: ldc '䒡䚱䘡䛱䝱'
    //   543: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   548: checkcast java/lang/StringBuilder
    //   551: goto -> 1342
    //   554: pop2
    //   555: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   560: dconst_0
    //   561: ldc2_w 20.0
    //   564: dconst_1
    //   565: dconst_1
    //   566: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   571: checkcast dc
    //   574: ldc 1487209310
    //   576: ldc 427645431
    //   578: iushr
    //   579: iconst_0
    //   580: ior
    //   581: ldc 1512775752
    //   583: iand
    //   584: ldc '⌧㎧㜧ㆧ㶧ᄧ㖧㠧ᄧ㬧㖧㊧㚧㪧ᄧ㈧㎧㬧㲧㎧㎧㠧ᄧ㌧㨧㢧㤧㪧'
    //   586: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   591: checkcast java/lang/StringBuilder
    //   594: goto -> 1006
    //   597: pop2
    //   598: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   603: <illegal opcode> JNT : ()Lnp;
    //   608: ldc np
    //   610: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   615: checkcast to
    //   618: putfield fz : Lto;
    //   621: aload_0
    //   622: ldc 1183326455
    //   624: ldc 1282587758
    //   626: imul
    //   627: iconst_0
    //   628: ior
    //   629: ldc -2046271220
    //   631: iand
    //   632: ldc 'ࠩש؉թؙչ'
    //   634: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   639: checkcast java/lang/StringBuilder
    //   642: goto -> 1526
    //   645: swap
    //   646: ldc 1395184361
    //   648: ldc 1828175596
    //   650: swap
    //   651: ishl
    //   652: ldc -276965346
    //   654: ixor
    //   655: dup2
    //   656: if_icmpge -> 381
    //   659: pop
    //   660: dup2
    //   661: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   666: bipush #12
    //   668: iadd
    //   669: dup
    //   670: ldc 57344
    //   672: iand
    //   673: bipush #13
    //   675: ishr
    //   676: swap
    //   677: iconst_3
    //   678: ishl
    //   679: ior
    //   680: sipush #195
    //   683: ixor
    //   684: bipush #39
    //   686: iadd
    //   687: dup
    //   688: ldc 65528
    //   690: iand
    //   691: iconst_3
    //   692: ishr
    //   693: swap
    //   694: bipush #13
    //   696: ishl
    //   697: ior
    //   698: i2c
    //   699: dup
    //   700: dup2_x2
    //   701: pop2
    //   702: dup2_x2
    //   703: dup2_x1
    //   704: pop2
    //   705: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   710: pop
    //   711: ldc -877401275
    //   713: ldc -869871057
    //   715: dup_x1
    //   716: ior
    //   717: imul
    //   718: ldc -712886432
    //   720: ixor
    //   721: iadd
    //   722: swap
    //   723: goto -> 180
    //   726: ldc 906764037
    //   728: ldc 587241809
    //   730: swap
    //   731: iushr
    //   732: ldc 268627771
    //   734: ior
    //   735: ldc -1807552517
    //   737: iand
    //   738: istore_1
    //   739: goto -> 1184
    //   742: pop2
    //   743: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   748: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   753: putfield iv : Ldc;
    //   756: aload_0
    //   757: iconst_0
    //   758: putfield hb : I
    //   761: aload_0
    //   762: iconst_0
    //   763: putfield th : I
    //   766: aload_0
    //   767: iconst_0
    //   768: putfield nh : Z
    //   771: aload_0
    //   772: iconst_0
    //   773: putfield is : Z
    //   776: aload_0
    //   777: iconst_0
    //   778: putfield ho : Z
    //   781: aload_0
    //   782: iconst_m1
    //   783: putfield ua : I
    //   786: aload_0
    //   787: iconst_m1
    //   788: putfield ff : I
    //   791: aload_0
    //   792: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   797: aload_0
    //   798: <illegal opcode> get : (Lxpl;)Ljava/util/function/Supplier;
    //   803: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   808: pop
    //   809: aload_0
    //   810: iconst_5
    //   811: anewarray qee
    //   814: dup
    //   815: iconst_0
    //   816: aload_0
    //   817: <illegal opcode> JNT : (Ljava/lang/Object;)Lmo;
    //   822: aastore
    //   823: dup
    //   824: iconst_1
    //   825: aload_0
    //   826: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   831: aastore
    //   832: dup
    //   833: iconst_2
    //   834: aload_0
    //   835: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   840: aastore
    //   841: dup
    //   842: iconst_3
    //   843: aload_0
    //   844: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   849: aastore
    //   850: dup
    //   851: iconst_4
    //   852: aload_0
    //   853: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   858: aastore
    //   859: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   864: return
    //   865: ldc_w -176307270
    //   868: ldc_w -1590870439
    //   871: ior
    //   872: ldc_w -1544174403
    //   875: ixor
    //   876: istore_1
    //   877: goto -> 126
    //   880: pop2
    //   881: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   886: dconst_0
    //   887: ldc2_w 20.0
    //   890: ldc2_w 2.0
    //   893: dconst_1
    //   894: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   899: checkcast dc
    //   902: ldc_w -1824287330
    //   905: ldc_w -470102004
    //   908: swap
    //   909: iadd
    //   910: ldc_w 2000577962
    //   913: ixor
    //   914: ldc_w '䀛䁬䁳䀸䁠㿷䁰䁥㿷䁫䁰䀺䁲䁪㿷䀹䁬䁫䁞䁬䁬䁥㿷䀸䀺䁫䁰䁦䁥䁪'
    //   917: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   922: checkcast java/lang/StringBuilder
    //   925: goto -> 180
    //   928: swap
    //   929: ldc_w -573481501
    //   932: ldc_w 13061792
    //   935: iushr
    //   936: bipush #62
    //   938: ior
    //   939: ldc_w 539755070
    //   942: iand
    //   943: dup2
    //   944: if_icmpge -> 1512
    //   947: pop
    //   948: dup2
    //   949: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   954: dup
    //   955: ldc 65535
    //   957: iand
    //   958: iconst_0
    //   959: ishr
    //   960: swap
    //   961: bipush #16
    //   963: ishl
    //   964: ior
    //   965: bipush #49
    //   967: iadd
    //   968: bipush #113
    //   970: iadd
    //   971: bipush #55
    //   973: ixor
    //   974: bipush #77
    //   976: isub
    //   977: i2c
    //   978: dup
    //   979: dup2_x2
    //   980: pop2
    //   981: dup2_x2
    //   982: dup2_x1
    //   983: pop2
    //   984: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   989: pop
    //   990: ldc_w -1963379909
    //   993: ldc_w 1227958386
    //   996: iadd
    //   997: ldc_w -735421524
    //   1000: ixor
    //   1001: iadd
    //   1002: swap
    //   1003: goto -> 726
    //   1006: ldc_w -762866972
    //   1009: ldc_w 50949505
    //   1012: iand
    //   1013: ldc_w 326594617
    //   1016: ixor
    //   1017: istore_1
    //   1018: goto -> 1184
    //   1021: swap
    //   1022: ldc_w -950975232
    //   1025: ldc_w -453480630
    //   1028: imul
    //   1029: ldc_w -1301745142
    //   1032: ixor
    //   1033: dup2
    //   1034: if_icmpge -> 554
    //   1037: pop
    //   1038: dup2
    //   1039: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1044: dup
    //   1045: ldc_w 65504
    //   1048: iand
    //   1049: iconst_5
    //   1050: ishr
    //   1051: swap
    //   1052: bipush #11
    //   1054: ishl
    //   1055: ior
    //   1056: bipush #24
    //   1058: iadd
    //   1059: sipush #189
    //   1062: isub
    //   1063: dup
    //   1064: ldc 65408
    //   1066: iand
    //   1067: bipush #7
    //   1069: ishr
    //   1070: swap
    //   1071: bipush #9
    //   1073: ishl
    //   1074: ior
    //   1075: bipush #27
    //   1077: ixor
    //   1078: i2c
    //   1079: dup
    //   1080: dup2_x2
    //   1081: pop2
    //   1082: dup2_x2
    //   1083: dup2_x1
    //   1084: pop2
    //   1085: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1090: pop
    //   1091: ldc_w -1061900203
    //   1094: ldc_w -1852660955
    //   1097: iadd
    //   1098: ldc_w 1380406139
    //   1101: ixor
    //   1102: iadd
    //   1103: swap
    //   1104: goto -> 1021
    //   1107: aload_0
    //   1108: ldc_w 908795496
    //   1111: ldc_w -831875590
    //   1114: ishl
    //   1115: iconst_0
    //   1116: ior
    //   1117: ldc_w 1505892862
    //   1120: iand
    //   1121: ldc_w '̯ӏӗҟȷοѷҟҷ'
    //   1124: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1129: checkcast java/lang/StringBuilder
    //   1132: goto -> 436
    //   1135: pop2
    //   1136: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1141: dconst_1
    //   1142: ldc2_w 36.0
    //   1145: ldc2_w 36.0
    //   1148: dconst_1
    //   1149: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   1154: checkcast dc
    //   1157: ldc_w -1326513885
    //   1160: ldc_w 1768340560
    //   1163: ior
    //   1164: iconst_0
    //   1165: ior
    //   1166: ldc_w 68174468
    //   1169: iand
    //   1170: ldc_w ' ￩Qﾸ￫￷￪OﾸUT￷￥￭Uﾸ￩￢ﾸﾸT￩ﾸ￶SOﾸ￶￣￢￩￦￣ﾸ￥￬￣￷￦￟￪￡ﾸﾠ￣ﾪ￡ﾪﾸﾦﾸﾸPﾦﾟ'
    //   1173: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1178: checkcast java/lang/StringBuilder
    //   1181: goto -> 726
    //   1184: iload_1
    //   1185: ldc_w 1115505965
    //   1188: isub
    //   1189: ldc_w 2115860205
    //   1192: iadd
    //   1193: ldc_w 45976818
    //   1196: iadd
    //   1197: ldc_w 1498097647
    //   1200: isub
    //   1201: ldc_w 1722922797
    //   1204: ixor
    //   1205: ldc_w 2013584720
    //   1208: iadd
    //   1209: lookupswitch default -> 3, -1134043501 -> 645, 138251681 -> 3, 195628771 -> 928
    //   1244: swap
    //   1245: ldc_w 1019803247
    //   1248: ldc_w -325918310
    //   1251: imul
    //   1252: iconst_0
    //   1253: ior
    //   1254: ldc_w 1141911612
    //   1257: iand
    //   1258: dup2
    //   1259: if_icmpge -> 1459
    //   1262: pop
    //   1263: dup2
    //   1264: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1269: bipush #84
    //   1271: isub
    //   1272: dup
    //   1273: ldc_w 49152
    //   1276: iand
    //   1277: bipush #14
    //   1279: ishr
    //   1280: swap
    //   1281: iconst_2
    //   1282: ishl
    //   1283: ior
    //   1284: dup
    //   1285: ldc_w 65472
    //   1288: iand
    //   1289: bipush #6
    //   1291: ishr
    //   1292: swap
    //   1293: bipush #10
    //   1295: ishl
    //   1296: ior
    //   1297: dup
    //   1298: ldc 65024
    //   1300: iand
    //   1301: bipush #9
    //   1303: ishr
    //   1304: swap
    //   1305: bipush #7
    //   1307: ishl
    //   1308: ior
    //   1309: sipush #134
    //   1312: isub
    //   1313: i2c
    //   1314: dup
    //   1315: dup2_x2
    //   1316: pop2
    //   1317: dup2_x2
    //   1318: dup2_x1
    //   1319: pop2
    //   1320: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1325: pop
    //   1326: ldc_w 1600670540
    //   1329: ldc_w -1693266714
    //   1332: ishl
    //   1333: ldc_w -636300543
    //   1336: ixor
    //   1337: iadd
    //   1338: swap
    //   1339: goto -> 1244
    //   1342: swap
    //   1343: ldc_w -1337800321
    //   1346: ldc_w 2146205430
    //   1349: dup_x1
    //   1350: imul
    //   1351: ishr
    //   1352: ldc_w 2095898
    //   1355: ixor
    //   1356: dup2
    //   1357: if_icmpge -> 880
    //   1360: pop
    //   1361: dup2
    //   1362: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1367: sipush #146
    //   1370: ixor
    //   1371: bipush #115
    //   1373: ixor
    //   1374: dup
    //   1375: ldc 65408
    //   1377: iand
    //   1378: bipush #7
    //   1380: ishr
    //   1381: swap
    //   1382: bipush #9
    //   1384: ishl
    //   1385: ior
    //   1386: sipush #128
    //   1389: isub
    //   1390: dup
    //   1391: ldc 57344
    //   1393: iand
    //   1394: bipush #13
    //   1396: ishr
    //   1397: swap
    //   1398: iconst_3
    //   1399: ishl
    //   1400: ior
    //   1401: i2c
    //   1402: dup
    //   1403: dup2_x2
    //   1404: pop2
    //   1405: dup2_x2
    //   1406: dup2_x1
    //   1407: pop2
    //   1408: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1413: pop
    //   1414: ldc_w 310915973
    //   1417: dup
    //   1418: iushr
    //   1419: iconst_1
    //   1420: ior
    //   1421: ldc_w -1370776511
    //   1424: iand
    //   1425: iadd
    //   1426: swap
    //   1427: goto -> 1342
    //   1430: pop2
    //   1431: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1436: ldc_w 408708782
    //   1439: dup
    //   1440: ior
    //   1441: ldc_w 408708782
    //   1444: ixor
    //   1445: ldc_w '莤??쎤펤잤쎤??䆤얤䆤잤톤?쮤?䆤펤쮤?䆤춤??䆤徤톤?'
    //   1448: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1453: checkcast java/lang/StringBuilder
    //   1456: goto -> 281
    //   1459: pop2
    //   1460: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1465: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   1470: <illegal opcode> JNT : ()Ljava/util/List;
    //   1475: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1480: checkcast mo
    //   1483: putfield mr : Lmo;
    //   1486: aload_0
    //   1487: ldc_w 1242503602
    //   1490: ldc_w 1941035435
    //   1493: ishr
    //   1494: ldc_w 606691
    //   1497: ixor
    //   1498: ldc_w '켾?佁㽁'
    //   1501: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1506: checkcast java/lang/StringBuilder
    //   1509: goto -> 195
    //   1512: ldc_w 29829281
    //   1515: dup
    //   1516: swap
    //   1517: imul
    //   1518: ldc_w -1423961502
    //   1521: ixor
    //   1522: istore_1
    //   1523: goto -> 126
    //   1526: swap
    //   1527: ldc_w 1720102142
    //   1530: dup
    //   1531: ior
    //   1532: iconst_2
    //   1533: ior
    //   1534: ldc_w -1871163385
    //   1537: iand
    //   1538: dup2
    //   1539: if_icmpge -> 1135
    //   1542: pop
    //   1543: dup2
    //   1544: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1549: dup
    //   1550: ldc 65535
    //   1552: iand
    //   1553: iconst_0
    //   1554: ishr
    //   1555: swap
    //   1556: bipush #16
    //   1558: ishl
    //   1559: ior
    //   1560: sipush #169
    //   1563: isub
    //   1564: dup
    //   1565: ldc_w 49152
    //   1568: iand
    //   1569: bipush #14
    //   1571: ishr
    //   1572: swap
    //   1573: iconst_2
    //   1574: ishl
    //   1575: ior
    //   1576: dup
    //   1577: ldc_w 65472
    //   1580: iand
    //   1581: bipush #6
    //   1583: ishr
    //   1584: swap
    //   1585: bipush #10
    //   1587: ishl
    //   1588: ior
    //   1589: bipush #57
    //   1591: ixor
    //   1592: i2c
    //   1593: dup
    //   1594: dup2_x2
    //   1595: pop2
    //   1596: dup2_x2
    //   1597: dup2_x1
    //   1598: pop2
    //   1599: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1604: pop
    //   1605: ldc_w -232017001
    //   1608: dup
    //   1609: iand
    //   1610: ldc_w -232017002
    //   1613: ixor
    //   1614: iadd
    //   1615: swap
    //   1616: goto -> 1526
  }
  
  public native void mg();
  
  public void q() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   12: return
  }
  
  @bd
  public void gd(mk parammk) {
    // Byte code:
    //   0: goto -> 1128
    //   3: ldc_w -2082560643
    //   6: ldc_w -1981484536
    //   9: ishl
    //   10: ldc_w -1189870123
    //   13: ior
    //   14: ldc_w -115881995
    //   17: iand
    //   18: istore #6
    //   20: goto -> 23
    //   23: iload #6
    //   25: ldc_w 1422239270
    //   28: iadd
    //   29: ldc_w 193858040
    //   32: ixor
    //   33: ldc_w 1134269059
    //   36: ixor
    //   37: ldc_w 1131245874
    //   40: ixor
    //   41: ldc_w 294128591
    //   44: iadd
    //   45: ldc_w 970385115
    //   48: isub
    //   49: lookupswitch default -> 379, -628853183 -> 90, 508765862 -> 379
    //   76: ldc_w 2144019685
    //   79: dup
    //   80: ior
    //   81: ldc_w -1345107289
    //   84: ixor
    //   85: istore #6
    //   87: goto -> 440
    //   90: pop2
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   101: ifeq -> 1736
    //   104: goto -> 1400
    //   107: ldc_w -2040128294
    //   110: ldc_w -1040828878
    //   113: imul
    //   114: ldc_w 309202250
    //   117: ior
    //   118: ldc_w 1384001391
    //   121: iand
    //   122: istore #6
    //   124: goto -> 1154
    //   127: aload_0
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;)Lmo;
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   138: astore_2
    //   139: <illegal opcode> JNT : ()Ljava/util/Map;
    //   144: aload_2
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   150: checkcast [I
    //   153: astore_3
    //   154: aload_3
    //   155: ifnonnull -> 76
    //   158: return
    //   159: aload_0
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   165: ifeq -> 1736
    //   168: aload_0
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   174: <illegal opcode> JNT : ()Lnp;
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   184: ifeq -> 1736
    //   187: aload_0
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   193: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   198: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   203: astore #5
    //   205: aload #5
    //   207: instanceof net/minecraft/class_1707
    //   210: ifeq -> 1736
    //   213: aload #5
    //   215: checkcast net/minecraft/class_1707
    //   218: astore #4
    //   220: aload #4
    //   222: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   227: iconst_3
    //   228: if_icmpne -> 1736
    //   231: aload_0
    //   232: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   242: ifnull -> 1736
    //   245: aload_0
    //   246: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   256: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2561;
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   266: astore #5
    //   268: aload #5
    //   270: ldc_w -1339938626
    //   273: ldc_w -1943072893
    //   276: ishl
    //   277: iconst_0
    //   278: ior
    //   279: ldc_w 713167362
    //   282: iand
    //   283: ldc_w 'ￍﾙﾘﾠﾧﾜﾛ'
    //   286: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   291: checkcast java/lang/StringBuilder
    //   294: goto -> 950
    //   297: iload #6
    //   299: ldc_w 1941013260
    //   302: isub
    //   303: ldc_w 180154849
    //   306: iadd
    //   307: ldc_w 974731497
    //   310: iadd
    //   311: ldc_w 1470945127
    //   314: isub
    //   315: ldc_w 529947832
    //   318: iadd
    //   319: ldc_w 696527294
    //   322: isub
    //   323: lookupswitch default -> 127, -114109475 -> 1824, 1113754171 -> 127
    //   348: ldc_w 1606170014
    //   351: ldc_w -1503157265
    //   354: ishr
    //   355: ldc_w -1948124441
    //   358: ixor
    //   359: istore #6
    //   361: goto -> 1154
    //   364: aload_0
    //   365: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   370: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   375: ifnonnull -> 930
    //   378: return
    //   379: pop2
    //   380: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   385: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   390: ifne -> 1400
    //   393: aload #5
    //   395: ldc_w -827481092
    //   398: ldc_w 119455166
    //   401: iadd
    //   402: iconst_0
    //   403: ior
    //   404: ldc_w 33755205
    //   407: iand
    //   408: ldc_w '沾烞熾煞狾烞牾獞'
    //   411: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   416: checkcast java/lang/StringBuilder
    //   419: goto -> 1256
    //   422: ldc_w -2029287580
    //   425: dup
    //   426: ixor
    //   427: ldc_w -1189713469
    //   430: ior
    //   431: ldc_w -78217241
    //   434: iand
    //   435: istore #6
    //   437: goto -> 1154
    //   440: iload #6
    //   442: ldc_w 1690167068
    //   445: iadd
    //   446: ldc_w 2145743421
    //   449: ixor
    //   450: ldc_w 764260819
    //   453: ixor
    //   454: ldc_w 1354998424
    //   457: isub
    //   458: ldc_w 485518525
    //   461: iadd
    //   462: ldc_w 1343127204
    //   465: isub
    //   466: lookupswitch default -> 159, -488840655 -> 1410, -30869980 -> 159, 260619205 -> 1611, 1330191238 -> 1848
    //   508: ldc_w -708319798
    //   511: ldc_w 957080840
    //   514: ishr
    //   515: ldc_w 335555727
    //   518: ior
    //   519: ldc_w 478555359
    //   522: iand
    //   523: istore #6
    //   525: goto -> 440
    //   528: aload_0
    //   529: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   534: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   539: aload #4
    //   541: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   546: bipush #17
    //   548: iconst_0
    //   549: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   554: aload_0
    //   555: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   560: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   565: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   570: aload_0
    //   571: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   576: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   581: aload #4
    //   583: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   588: bipush #23
    //   590: iconst_0
    //   591: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   596: aload_0
    //   597: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   602: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   607: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   612: aload_0
    //   613: dup
    //   614: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   619: iconst_1
    //   620: iadd
    //   621: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   626: aload_0
    //   627: aload_0
    //   628: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   633: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   638: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   643: aload_0
    //   644: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   649: aload_0
    //   650: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   655: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   660: if_icmplt -> 1591
    //   663: aload_0
    //   664: iconst_0
    //   665: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   670: aload_0
    //   671: iconst_0
    //   672: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   677: aload_0
    //   678: iconst_1
    //   679: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   684: goto -> 1591
    //   687: aload #4
    //   689: aload_3
    //   690: iconst_1
    //   691: iaload
    //   692: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   697: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   702: aload_2
    //   703: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   708: ifeq -> 107
    //   711: aload_0
    //   712: iconst_0
    //   713: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   718: aload_0
    //   719: iconst_0
    //   720: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   725: return
    //   726: aload #4
    //   728: aload_3
    //   729: iconst_1
    //   730: iaload
    //   731: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   736: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   741: aload_2
    //   742: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   747: ifeq -> 1088
    //   750: aload_0
    //   751: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   756: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   761: aload #4
    //   763: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   768: aload_3
    //   769: iconst_1
    //   770: iaload
    //   771: iconst_0
    //   772: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   777: aload_0
    //   778: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   783: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   788: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   793: aload_0
    //   794: iconst_1
    //   795: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   800: aload_0
    //   801: iconst_0
    //   802: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   807: aload_0
    //   808: aload #4
    //   810: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   815: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   820: aload_0
    //   821: aload_0
    //   822: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   827: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   832: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   837: return
    //   838: swap
    //   839: ldc_w 263734140
    //   842: ldc_w 643688147
    //   845: isub
    //   846: bipush #6
    //   848: ior
    //   849: ldc_w 310673415
    //   852: iand
    //   853: dup2
    //   854: if_icmpge -> 3
    //   857: pop
    //   858: dup2
    //   859: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   864: bipush #122
    //   866: ixor
    //   867: bipush #104
    //   869: iadd
    //   870: bipush #36
    //   872: iadd
    //   873: dup
    //   874: ldc_w 63488
    //   877: iand
    //   878: bipush #11
    //   880: ishr
    //   881: swap
    //   882: iconst_5
    //   883: ishl
    //   884: ior
    //   885: dup
    //   886: ldc_w 65504
    //   889: iand
    //   890: iconst_5
    //   891: ishr
    //   892: swap
    //   893: bipush #11
    //   895: ishl
    //   896: ior
    //   897: i2c
    //   898: dup
    //   899: dup2_x2
    //   900: pop2
    //   901: dup2_x2
    //   902: dup2_x1
    //   903: pop2
    //   904: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   909: pop
    //   910: ldc_w -944837314
    //   913: ldc_w -94650494
    //   916: dup
    //   917: imul
    //   918: ixor
    //   919: iconst_1
    //   920: ior
    //   921: ldc_w -2125460287
    //   924: iand
    //   925: iadd
    //   926: swap
    //   927: goto -> 950
    //   930: ldc_w -980323588
    //   933: ldc_w 1434181899
    //   936: ldc_w -1341990632
    //   939: imul
    //   940: imul
    //   941: ldc_w 865154924
    //   944: ixor
    //   945: istore #6
    //   947: goto -> 297
    //   950: ldc_w -411230761
    //   953: ldc_w 266960142
    //   956: iadd
    //   957: ldc_w 1662085831
    //   960: ixor
    //   961: istore #6
    //   963: goto -> 1772
    //   966: aload_0
    //   967: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   972: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   977: aload #4
    //   979: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   984: aload_3
    //   985: iconst_0
    //   986: iaload
    //   987: iconst_0
    //   988: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   993: aload_0
    //   994: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   999: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1004: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   1009: aload_0
    //   1010: aload_0
    //   1011: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1016: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1021: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1026: return
    //   1027: aload_0
    //   1028: iconst_0
    //   1029: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1034: aload_0
    //   1035: iconst_0
    //   1036: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1041: aload_0
    //   1042: iconst_m1
    //   1043: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1048: aload_0
    //   1049: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1054: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_634;
    //   1059: ldc_w 1954856382
    //   1062: ldc_w -2008436633
    //   1065: dup
    //   1066: ishl
    //   1067: ishl
    //   1068: iconst_0
    //   1069: ior
    //   1070: ldc_w -2091318719
    //   1073: iand
    //   1074: ldc_w '粏爏犏縏'
    //   1077: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1082: checkcast java/lang/StringBuilder
    //   1085: goto -> 1629
    //   1088: ldc_w -264237438
    //   1091: ldc_w -183269280
    //   1094: ishl
    //   1095: ldc_w -1933892079
    //   1098: ior
    //   1099: ldc_w -1615118767
    //   1102: iand
    //   1103: istore #6
    //   1105: goto -> 1154
    //   1108: ldc_w -421861782
    //   1111: ldc_w -1165580440
    //   1114: ixor
    //   1115: ldc_w 597983793
    //   1118: ior
    //   1119: ldc_w 1806151217
    //   1122: iand
    //   1123: istore #6
    //   1125: goto -> 440
    //   1128: ldc_w 1042287237
    //   1131: istore #6
    //   1133: goto -> 364
    //   1136: ldc_w -2054905010
    //   1139: dup
    //   1140: imul
    //   1141: ldc_w 623936837
    //   1144: ior
    //   1145: ldc_w 897160527
    //   1148: iand
    //   1149: istore #6
    //   1151: goto -> 1154
    //   1154: iload #6
    //   1156: ldc_w 1223851371
    //   1159: isub
    //   1160: ldc_w 1959565415
    //   1163: ixor
    //   1164: ldc_w 961559068
    //   1167: iadd
    //   1168: ldc_w 1793428548
    //   1171: ixor
    //   1172: ldc_w 1489532633
    //   1175: ixor
    //   1176: ldc_w 1504050888
    //   1179: isub
    //   1180: lookupswitch default -> 726, -1974393732 -> 687, -1946917979 -> 1628, -1301522946 -> 1544, -917816575 -> 726, -366366904 -> 1508, -120350344 -> 966, 62485034 -> 1706, 730118773 -> 528
    //   1256: ldc_w 1020340957
    //   1259: ldc_w 1719708420
    //   1262: ishl
    //   1263: ldc_w 1212334130
    //   1266: ixor
    //   1267: istore #6
    //   1269: goto -> 1772
    //   1272: ldc_w -1500499428
    //   1275: ldc_w -541485834
    //   1278: ixor
    //   1279: ldc_w -1793382368
    //   1282: ixor
    //   1283: istore #6
    //   1285: goto -> 1154
    //   1288: ldc_w -1616034735
    //   1291: ldc_w 864992505
    //   1294: imul
    //   1295: ldc_w 1199073315
    //   1298: ixor
    //   1299: istore #6
    //   1301: goto -> 297
    //   1304: swap
    //   1305: ldc_w -23096497
    //   1308: ldc_w -334058253
    //   1311: iushr
    //   1312: sipush #8155
    //   1315: ixor
    //   1316: dup2
    //   1317: if_icmpge -> 1577
    //   1320: pop
    //   1321: dup2
    //   1322: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1327: dup
    //   1328: ldc_w 65472
    //   1331: iand
    //   1332: bipush #6
    //   1334: ishr
    //   1335: swap
    //   1336: bipush #10
    //   1338: ishl
    //   1339: ior
    //   1340: dup
    //   1341: ldc 65528
    //   1343: iand
    //   1344: iconst_3
    //   1345: ishr
    //   1346: swap
    //   1347: bipush #13
    //   1349: ishl
    //   1350: ior
    //   1351: sipush #203
    //   1354: iadd
    //   1355: dup
    //   1356: ldc 61440
    //   1358: iand
    //   1359: bipush #12
    //   1361: ishr
    //   1362: swap
    //   1363: iconst_4
    //   1364: ishl
    //   1365: ior
    //   1366: bipush #46
    //   1368: iadd
    //   1369: i2c
    //   1370: dup
    //   1371: dup2_x2
    //   1372: pop2
    //   1373: dup2_x2
    //   1374: dup2_x1
    //   1375: pop2
    //   1376: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1381: pop
    //   1382: ldc_w -33691625
    //   1385: ldc_w 1766310429
    //   1388: iadd
    //   1389: iconst_1
    //   1390: ior
    //   1391: ldc_w 143283659
    //   1394: iand
    //   1395: iadd
    //   1396: swap
    //   1397: goto -> 1256
    //   1400: aload_0
    //   1401: aload #4
    //   1403: aload_2
    //   1404: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    //   1409: return
    //   1410: aload_0
    //   1411: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1416: ifeq -> 1108
    //   1419: aload_0
    //   1420: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   1425: <illegal opcode> JNT : ()Lnp;
    //   1430: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1435: ifeq -> 1108
    //   1438: aload_0
    //   1439: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1444: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1449: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   1454: astore #5
    //   1456: aload #5
    //   1458: instanceof net/minecraft/class_1707
    //   1461: ifeq -> 1108
    //   1464: aload #5
    //   1466: checkcast net/minecraft/class_1707
    //   1469: astore #4
    //   1471: aload #4
    //   1473: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1478: iconst_3
    //   1479: if_icmpeq -> 1108
    //   1482: aload #4
    //   1484: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1489: bipush #6
    //   1491: if_icmpeq -> 348
    //   1494: aload #4
    //   1496: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1501: iconst_4
    //   1502: if_icmpne -> 1108
    //   1505: goto -> 348
    //   1508: aload #4
    //   1510: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1515: iconst_3
    //   1516: if_icmpeq -> 422
    //   1519: aload_0
    //   1520: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1525: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1530: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   1535: aload_0
    //   1536: bipush #10
    //   1538: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1543: return
    //   1544: aload_0
    //   1545: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1550: ifeq -> 1272
    //   1553: aload #4
    //   1555: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1560: aload_0
    //   1561: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1566: if_icmpne -> 1136
    //   1569: aload_0
    //   1570: iconst_1
    //   1571: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1576: return
    //   1577: ldc_w -904721892
    //   1580: dup
    //   1581: isub
    //   1582: ldc_w -1259989794
    //   1585: ixor
    //   1586: istore #6
    //   1588: goto -> 23
    //   1591: ldc_w 1159061971
    //   1594: ldc_w -95574447
    //   1597: ldc_w 1248813209
    //   1600: imul
    //   1601: ishl
    //   1602: ldc_w 408805918
    //   1605: ixor
    //   1606: istore #6
    //   1608: goto -> 1154
    //   1611: aload_0
    //   1612: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1617: ifeq -> 508
    //   1620: aload_0
    //   1621: aload_2
    //   1622: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1627: return
    //   1628: return
    //   1629: swap
    //   1630: ldc_w -60716937
    //   1633: dup
    //   1634: ior
    //   1635: iconst_0
    //   1636: ior
    //   1637: ldc_w 8528268
    //   1640: iand
    //   1641: dup2
    //   1642: if_icmpge -> 1716
    //   1645: pop
    //   1646: dup2
    //   1647: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1652: bipush #112
    //   1654: isub
    //   1655: sipush #149
    //   1658: isub
    //   1659: bipush #118
    //   1661: iadd
    //   1662: dup
    //   1663: ldc 65408
    //   1665: iand
    //   1666: bipush #7
    //   1668: ishr
    //   1669: swap
    //   1670: bipush #9
    //   1672: ishl
    //   1673: ior
    //   1674: sipush #139
    //   1677: ixor
    //   1678: i2c
    //   1679: dup
    //   1680: dup2_x2
    //   1681: pop2
    //   1682: dup2_x2
    //   1683: dup2_x1
    //   1684: pop2
    //   1685: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1690: pop
    //   1691: ldc_w -361104204
    //   1694: ldc_w 1686510749
    //   1697: ishr
    //   1698: bipush #-2
    //   1700: ixor
    //   1701: iadd
    //   1702: swap
    //   1703: goto -> 1629
    //   1706: aload_0
    //   1707: aload #4
    //   1709: aload_2
    //   1710: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    //   1715: return
    //   1716: pop2
    //   1717: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1722: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1727: aload_0
    //   1728: bipush #20
    //   1730: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1735: return
    //   1736: ldc_w -2108421796
    //   1739: ldc_w -1737253881
    //   1742: ishl
    //   1743: ldc_w 1413530766
    //   1746: ior
    //   1747: ldc_w -571089426
    //   1750: iand
    //   1751: istore #6
    //   1753: goto -> 440
    //   1756: ldc_w 943952086
    //   1759: ldc_w -961296211
    //   1762: iadd
    //   1763: ldc_w 1806149122
    //   1766: ixor
    //   1767: istore #6
    //   1769: goto -> 1154
    //   1772: iload #6
    //   1774: ldc_w 581309138
    //   1777: isub
    //   1778: ldc_w 145649326
    //   1781: ixor
    //   1782: ldc_w 2147284019
    //   1785: ixor
    //   1786: ldc_w 1950641214
    //   1789: iadd
    //   1790: ldc_w 1480209763
    //   1793: iadd
    //   1794: ldc_w 1957311876
    //   1797: ixor
    //   1798: lookupswitch default -> 1304, -1763879254 -> 1304, -1481909014 -> 838
    //   1824: aload_0
    //   1825: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1830: ifle -> 1288
    //   1833: aload_0
    //   1834: dup
    //   1835: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1840: iconst_1
    //   1841: isub
    //   1842: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1847: return
    //   1848: aload_0
    //   1849: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1854: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1859: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   1864: astore #5
    //   1866: aload #5
    //   1868: instanceof net/minecraft/class_1707
    //   1871: ifeq -> 1027
    //   1874: aload #5
    //   1876: checkcast net/minecraft/class_1707
    //   1879: astore #4
    //   1881: goto -> 1756
  }
  
  public void id(class_1792 paramclass_1792) {
    // Byte code:
    //   0: goto -> 751
    //   3: aload_0
    //   4: iconst_0
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   10: return
    //   11: ldc_w -1676085396
    //   14: ldc_w -431201949
    //   17: iadd
    //   18: ldc_w -48601692
    //   21: ixor
    //   22: istore #6
    //   24: goto -> 295
    //   27: pop2
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   38: aload #5
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   55: aload_0
    //   56: bipush #20
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   63: return
    //   64: ldc_w -2136446146
    //   67: ldc_w 1085620553
    //   70: imul
    //   71: ldc_w -607052370
    //   74: ixor
    //   75: istore #6
    //   77: goto -> 295
    //   80: iload_3
    //   81: bipush #36
    //   83: if_icmpge -> 191
    //   86: aload_0
    //   87: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   102: iload_3
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   108: aload_1
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   114: ifeq -> 557
    //   117: iload_3
    //   118: bipush #9
    //   120: if_icmpge -> 537
    //   123: iload_3
    //   124: bipush #36
    //   126: iadd
    //   127: goto -> 386
    //   130: aload_0
    //   131: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_634;
    //   141: aload_1
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2561;
    //   147: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   152: astore #5
    //   154: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   159: checkcast java/lang/StringBuilder
    //   162: ldc_w 644907798
    //   165: ldc_w 797551969
    //   168: iand
    //   169: ldc_w 637567232
    //   172: ixor
    //   173: ldc_w '«¦°±¦ô'
    //   176: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   181: checkcast java/lang/StringBuilder
    //   184: goto -> 205
    //   187: iload_3
    //   188: goto -> 386
    //   191: ldc_w -1253846687
    //   194: dup
    //   195: ixor
    //   196: ldc_w 724330864
    //   199: ixor
    //   200: istore #6
    //   202: goto -> 759
    //   205: swap
    //   206: ldc_w -195186854
    //   209: dup
    //   210: iadd
    //   211: ldc_w -390373710
    //   214: ixor
    //   215: dup2
    //   216: if_icmpge -> 27
    //   219: pop
    //   220: dup2
    //   221: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   226: sipush #196
    //   229: isub
    //   230: bipush #76
    //   232: iadd
    //   233: bipush #92
    //   235: ixor
    //   236: dup
    //   237: ldc 64512
    //   239: iand
    //   240: bipush #10
    //   242: ishr
    //   243: swap
    //   244: bipush #6
    //   246: ishl
    //   247: ior
    //   248: dup
    //   249: ldc_w 65472
    //   252: iand
    //   253: bipush #6
    //   255: ishr
    //   256: swap
    //   257: bipush #10
    //   259: ishl
    //   260: ior
    //   261: i2c
    //   262: dup
    //   263: dup2_x2
    //   264: pop2
    //   265: dup2_x2
    //   266: dup2_x1
    //   267: pop2
    //   268: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   273: pop
    //   274: ldc_w 143557679
    //   277: ldc_w 516515606
    //   280: dup2
    //   281: iand
    //   282: ior
    //   283: iand
    //   284: iconst_1
    //   285: ior
    //   286: ldc_w 1110504017
    //   289: iand
    //   290: iadd
    //   291: swap
    //   292: goto -> 205
    //   295: iload #6
    //   297: ldc_w 1987482312
    //   300: ixor
    //   301: ldc_w 115012754
    //   304: ixor
    //   305: ldc_w 1404774924
    //   308: ixor
    //   309: ldc_w 367540129
    //   312: isub
    //   313: ldc_w 1784695556
    //   316: ixor
    //   317: ldc_w 641471383
    //   320: isub
    //   321: lookupswitch default -> 3, 105373687 -> 595, 111435521 -> 3, 198434621 -> 504, 474770714 -> 130, 1986908791 -> 452
    //   372: ldc_w 1126972648
    //   375: dup
    //   376: iand
    //   377: ldc_w 241992143
    //   380: ixor
    //   381: istore #6
    //   383: goto -> 295
    //   386: istore #4
    //   388: aload_0
    //   389: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   394: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   399: iconst_0
    //   400: iload #4
    //   402: iconst_1
    //   403: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   408: aload_0
    //   409: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   414: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   419: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   424: iload_2
    //   425: ifle -> 557
    //   428: aload_0
    //   429: iload_2
    //   430: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   435: return
    //   436: ldc_w 2038516483
    //   439: ldc_w 1116476326
    //   442: ixor
    //   443: ldc_w 597308154
    //   446: ixor
    //   447: istore #6
    //   449: goto -> 759
    //   452: aload_0
    //   453: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   458: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   463: ifnonnull -> 372
    //   466: aload_0
    //   467: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   472: aload_0
    //   473: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   478: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   483: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   488: checkcast net/minecraft/class_490
    //   491: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   496: aload_0
    //   497: iconst_1
    //   498: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   503: return
    //   504: aload_0
    //   505: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   510: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   515: istore_2
    //   516: iconst_0
    //   517: istore_3
    //   518: goto -> 436
    //   521: ldc_w 979453855
    //   524: ldc_w -1073469162
    //   527: ixor
    //   528: ldc_w -2051419404
    //   531: ixor
    //   532: istore #6
    //   534: goto -> 295
    //   537: ldc_w -862824392
    //   540: ldc_w 1872844025
    //   543: ishl
    //   544: ldc_w -892478866
    //   547: ior
    //   548: ldc_w -890380433
    //   551: iand
    //   552: istore #6
    //   554: goto -> 759
    //   557: ldc_w -1850904519
    //   560: ldc_w 2070946691
    //   563: ldc_w -1368355649
    //   566: ior
    //   567: ishl
    //   568: ldc_w 2049789266
    //   571: ixor
    //   572: istore #6
    //   574: goto -> 759
    //   577: ldc_w -283274252
    //   580: dup
    //   581: iushr
    //   582: ldc_w 799449340
    //   585: ior
    //   586: ldc_w -1079576067
    //   589: iand
    //   590: istore #6
    //   592: goto -> 295
    //   595: aload_0
    //   596: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   601: <illegal opcode> JNT : ()Lnp;
    //   606: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   611: ifeq -> 11
    //   614: aload_0
    //   615: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   620: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   625: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   630: instanceof net/minecraft/class_1707
    //   633: ifeq -> 64
    //   636: aload_0
    //   637: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   642: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   647: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   652: aload_0
    //   653: iconst_5
    //   654: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   659: return
    //   660: aload_0
    //   661: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   666: <illegal opcode> JNT : ()Lnp;
    //   671: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   676: ifeq -> 521
    //   679: aload_0
    //   680: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   685: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   690: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   695: instanceof net/minecraft/class_1707
    //   698: ifeq -> 577
    //   701: aload_0
    //   702: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   707: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   712: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   717: aload_0
    //   718: iconst_3
    //   719: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   724: return
    //   725: iinc #3, 1
    //   728: goto -> 436
    //   731: aload_0
    //   732: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   737: aconst_null
    //   738: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   743: aload_0
    //   744: iconst_0
    //   745: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   750: return
    //   751: ldc_w 1537581221
    //   754: istore #6
    //   756: goto -> 660
    //   759: iload #6
    //   761: ldc_w 1771083836
    //   764: ixor
    //   765: ldc_w 145006392
    //   768: iadd
    //   769: ldc_w 531196495
    //   772: isub
    //   773: ldc_w 491716176
    //   776: ixor
    //   777: ldc_w 1861724633
    //   780: iadd
    //   781: ldc_w 621722914
    //   784: isub
    //   785: lookupswitch default -> 187, -2132818660 -> 731, -1858681389 -> 80, -1411325762 -> 725, -620792286 -> 187
  }
  
  public void i(class_1707 paramclass_1707, class_1792 paramclass_1792) {
    // Byte code:
    //   0: goto -> 414
    //   3: goto -> 832
    //   6: ldc_w 1908648215
    //   9: ldc_w 174493853
    //   12: ior
    //   13: ldc_w -993704561
    //   16: ixor
    //   17: istore #9
    //   19: goto -> 1476
    //   22: aload_0
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   38: aload_0
    //   39: bipush #10
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   46: aload_0
    //   47: iconst_0
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   53: return
    //   54: ldc_w 2040812106
    //   57: ldc_w 248441641
    //   60: ior
    //   61: ldc_w -1317086351
    //   64: ixor
    //   65: istore #9
    //   67: goto -> 921
    //   70: swap
    //   71: ldc_w -1101097465
    //   74: ldc_w -1651105116
    //   77: ior
    //   78: ldc_w -1075923276
    //   81: ixor
    //   82: dup2
    //   83: if_icmpge -> 1212
    //   86: pop
    //   87: dup2
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   93: sipush #129
    //   96: iadd
    //   97: sipush #173
    //   100: isub
    //   101: bipush #12
    //   103: ixor
    //   104: dup
    //   105: ldc_w 65520
    //   108: iand
    //   109: iconst_4
    //   110: ishr
    //   111: swap
    //   112: bipush #12
    //   114: ishl
    //   115: ior
    //   116: sipush #169
    //   119: isub
    //   120: i2c
    //   121: dup
    //   122: dup2_x2
    //   123: pop2
    //   124: dup2_x2
    //   125: dup2_x1
    //   126: pop2
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   132: pop
    //   133: ldc_w 1146951696
    //   136: ldc_w -1942858081
    //   139: ishl
    //   140: iconst_1
    //   141: ior
    //   142: ldc_w 1735265641
    //   145: iand
    //   146: iadd
    //   147: swap
    //   148: goto -> 490
    //   151: aload_0
    //   152: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   157: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   162: ifnonnull -> 474
    //   165: return
    //   166: aload #6
    //   168: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   173: ifeq -> 549
    //   176: aload #6
    //   178: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   183: checkcast net/minecraft/class_2561
    //   186: astore #7
    //   188: aload #7
    //   190: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   195: astore #8
    //   197: aload #8
    //   199: ldc_w -1906952571
    //   202: ldc_w -462379698
    //   205: dup2
    //   206: isub
    //   207: iand
    //   208: iadd
    //   209: iconst_0
    //   210: ior
    //   211: ldc_w -804779996
    //   214: iand
    //   215: ldc_w '྘ᆸᇸለೈ྘ᆸᆨᄘቘೈ࿈ᄘᇨೈམለᄘᆘ'
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   223: checkcast java/lang/StringBuilder
    //   226: goto -> 490
    //   229: iload #9
    //   231: ldc_w 1464326664
    //   234: isub
    //   235: ldc_w 619723132
    //   238: isub
    //   239: ldc_w 1890684362
    //   242: isub
    //   243: ldc_w 1126298674
    //   246: isub
    //   247: ldc_w 366170886
    //   250: isub
    //   251: ldc_w 1535084044
    //   254: ixor
    //   255: lookupswitch default -> 70, -2141442892 -> 1129, -932018622 -> 1350, 1841302173 -> 70
    //   288: aload_0
    //   289: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   294: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   299: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   304: aload_0
    //   305: bipush #10
    //   307: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   312: return
    //   313: pop2
    //   314: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   319: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   324: ifeq -> 366
    //   327: aload #7
    //   329: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   334: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   339: ldc_w -157369536
    //   342: ldc_w -1481337956
    //   345: dup_x1
    //   346: iushr
    //   347: ixor
    //   348: ldc_w -1481337965
    //   351: ixor
    //   352: ldc_w 'âåîá'
    //   355: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   360: checkcast java/lang/StringBuilder
    //   363: goto -> 1680
    //   366: ldc_w -2144915047
    //   369: ldc_w 1775378316
    //   372: iand
    //   373: ldc_w 1420410535
    //   376: ixor
    //   377: istore #9
    //   379: goto -> 610
    //   382: iload #6
    //   384: bipush #44
    //   386: if_icmpge -> 54
    //   389: aload_1
    //   390: iload #6
    //   392: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   397: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   402: aload_2
    //   403: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   408: ifne -> 664
    //   411: goto -> 422
    //   414: ldc_w 473721203
    //   417: istore #9
    //   419: goto -> 151
    //   422: ldc_w -569294733
    //   425: ldc_w 832204862
    //   428: iushr
    //   429: ldc_w 183245550
    //   432: ixor
    //   433: istore #9
    //   435: goto -> 921
    //   438: ldc_w -650326014
    //   441: ldc_w -204578554
    //   444: ishl
    //   445: ldc_w -2142280591
    //   448: ior
    //   449: ldc_w -1811942285
    //   452: iand
    //   453: istore #9
    //   455: goto -> 1476
    //   458: ldc_w 2086595193
    //   461: ldc_w -937080892
    //   464: imul
    //   465: ldc_w -1166178292
    //   468: ixor
    //   469: istore #9
    //   471: goto -> 921
    //   474: ldc_w 277789166
    //   477: ldc_w -793920753
    //   480: ixor
    //   481: ldc_w 1973524407
    //   484: ixor
    //   485: istore #9
    //   487: goto -> 1476
    //   490: ldc_w -1435058257
    //   493: ldc_w -375705991
    //   496: isub
    //   497: ldc_w 1007051799
    //   500: ior
    //   501: ldc_w 2090759583
    //   504: iand
    //   505: istore #9
    //   507: goto -> 229
    //   510: aload_0
    //   511: iconst_m1
    //   512: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   517: aload_0
    //   518: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   523: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   528: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   533: aload_0
    //   534: bipush #10
    //   536: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   541: aload_0
    //   542: iconst_0
    //   543: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   548: return
    //   549: ldc_w -1010576778
    //   552: ldc_w -1379259599
    //   555: imul
    //   556: ldc_w 383660177
    //   559: ior
    //   560: ldc_w 1459532497
    //   563: iand
    //   564: istore #9
    //   566: goto -> 848
    //   569: pop2
    //   570: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   575: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   580: ifne -> 1846
    //   583: aload #8
    //   585: ldc_w 456656076
    //   588: ldc_w 1417632557
    //   591: imul
    //   592: ldc_w 63003612
    //   595: ixor
    //   596: ldc_w 'ບ๺๚໺೚'
    //   599: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   604: checkcast java/lang/StringBuilder
    //   607: goto -> 1330
    //   610: iload #9
    //   612: ldc_w 774005332
    //   615: ixor
    //   616: ldc_w 1441422004
    //   619: ixor
    //   620: ldc_w 2138638586
    //   623: isub
    //   624: ldc_w 1217229859
    //   627: ixor
    //   628: ldc_w 235795894
    //   631: ixor
    //   632: ldc_w 1027396220
    //   635: isub
    //   636: lookupswitch default -> 1068, -1406321468 -> 3, 1415909765 -> 1068
    //   664: ldc_w 1838856529
    //   667: ldc_w -1602309546
    //   670: imul
    //   671: ldc_w -949784964
    //   674: ixor
    //   675: istore #9
    //   677: goto -> 921
    //   680: aload_0
    //   681: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   686: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   691: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792$class_9635;
    //   696: astore #4
    //   698: aload_3
    //   699: aload #4
    //   701: aload_0
    //   702: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   707: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   712: <illegal opcode> JNT : ()Lnet/minecraft/class_1836$class_1837;
    //   717: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   722: astore #5
    //   724: aload #5
    //   726: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   731: astore #6
    //   733: goto -> 832
    //   736: ldc_w 997703267
    //   739: ldc_w 83016159
    //   742: ldc_w -461891711
    //   745: iushr
    //   746: isub
    //   747: ldc_w -1375660432
    //   750: ior
    //   751: ldc_w -275138567
    //   754: iand
    //   755: istore #9
    //   757: goto -> 1700
    //   760: ldc_w -32492931
    //   763: ldc_w -680808207
    //   766: ixor
    //   767: ldc_w 1745027711
    //   770: ixor
    //   771: istore #9
    //   773: goto -> 1476
    //   776: aload_1
    //   777: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   782: iconst_4
    //   783: if_icmpne -> 760
    //   786: aload_1
    //   787: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   792: bipush #9
    //   794: imul
    //   795: istore_3
    //   796: aload_1
    //   797: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   802: iconst_4
    //   803: iadd
    //   804: bipush #9
    //   806: imul
    //   807: istore #4
    //   809: iload_3
    //   810: istore #5
    //   812: goto -> 1870
    //   815: pop2
    //   816: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   821: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   826: ifeq -> 366
    //   829: goto -> 1846
    //   832: ldc_w -626677019
    //   835: ldc_w -1550290032
    //   838: ior
    //   839: ldc_w 2082607566
    //   842: ixor
    //   843: istore #9
    //   845: goto -> 848
    //   848: iload #9
    //   850: ldc_w 1569187487
    //   853: iadd
    //   854: ldc_w 1243619316
    //   857: isub
    //   858: ldc_w 752833996
    //   861: isub
    //   862: ldc_w 2100225041
    //   865: isub
    //   866: ldc_w 2018528448
    //   869: iadd
    //   870: ldc_w 861511673
    //   873: iadd
    //   874: lookupswitch default -> 166, -1667013694 -> 166, 738307096 -> 1834
    //   900: ldc_w -333695615
    //   903: dup
    //   904: dup2
    //   905: ior
    //   906: iand
    //   907: isub
    //   908: ldc_w 2091961913
    //   911: ior
    //   912: ldc_w -33763521
    //   915: iand
    //   916: istore #9
    //   918: goto -> 1476
    //   921: iload #9
    //   923: ldc_w 1211895700
    //   926: ixor
    //   927: ldc_w 988650997
    //   930: iadd
    //   931: ldc_w 833442495
    //   934: isub
    //   935: ldc_w 120242405
    //   938: isub
    //   939: ldc_w 1084501878
    //   942: iadd
    //   943: ldc_w 1099531482
    //   946: iadd
    //   947: lookupswitch default -> 1840, -1984638243 -> 382, -955034598 -> 1840, 183463471 -> 510, 942748031 -> 1415
    //   988: ldc_w -1970936739
    //   991: ldc_w -397281665
    //   994: ior
    //   995: ldc_w 73215620
    //   998: ior
    //   999: ldc_w 75329468
    //   1002: iand
    //   1003: istore #9
    //   1005: goto -> 1008
    //   1008: iload #9
    //   1010: ldc_w 255608299
    //   1013: ixor
    //   1014: ldc_w 1026131236
    //   1017: iadd
    //   1018: ldc_w 370413223
    //   1021: isub
    //   1022: ldc_w 1405202283
    //   1025: isub
    //   1026: ldc_w 598501698
    //   1029: ixor
    //   1030: ldc_w 1334610031
    //   1033: iadd
    //   1034: lookupswitch default -> 1608, 1285890970 -> 1608, 1398374814 -> 1242, 1786532555 -> 288
    //   1068: aload_0
    //   1069: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1074: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   1079: aload_1
    //   1080: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1085: bipush #47
    //   1087: iconst_1
    //   1088: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   1093: aload_0
    //   1094: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1099: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1104: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   1109: aload_0
    //   1110: aload_1
    //   1111: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1116: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1121: aload_0
    //   1122: iconst_2
    //   1123: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1128: return
    //   1129: swap
    //   1130: ldc_w 1829120485
    //   1133: ldc_w -2069974209
    //   1136: ldc_w -1632177695
    //   1139: ior
    //   1140: iand
    //   1141: iconst_4
    //   1142: ior
    //   1143: ldc_w -231206891
    //   1146: iand
    //   1147: dup2
    //   1148: if_icmpge -> 736
    //   1151: pop
    //   1152: dup2
    //   1153: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1158: bipush #123
    //   1160: isub
    //   1161: iconst_4
    //   1162: isub
    //   1163: bipush #83
    //   1165: ixor
    //   1166: sipush #168
    //   1169: ixor
    //   1170: dup
    //   1171: ldc_w 65504
    //   1174: iand
    //   1175: iconst_5
    //   1176: ishr
    //   1177: swap
    //   1178: bipush #11
    //   1180: ishl
    //   1181: ior
    //   1182: i2c
    //   1183: dup
    //   1184: dup2_x2
    //   1185: pop2
    //   1186: dup2_x2
    //   1187: dup2_x1
    //   1188: pop2
    //   1189: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1194: pop
    //   1195: ldc_w -1607712521
    //   1198: dup
    //   1199: dup2
    //   1200: ishl
    //   1201: ishr
    //   1202: ior
    //   1203: ldc_w -1607712522
    //   1206: ixor
    //   1207: iadd
    //   1208: swap
    //   1209: goto -> 1330
    //   1212: ldc_w -2063667739
    //   1215: ldc_w -758407016
    //   1218: iadd
    //   1219: ldc_w 606639733
    //   1222: ixor
    //   1223: istore #9
    //   1225: goto -> 1700
    //   1228: ldc_w -1116789684
    //   1231: dup
    //   1232: iadd
    //   1233: ldc_w 269341055
    //   1236: ixor
    //   1237: istore #9
    //   1239: goto -> 1008
    //   1242: iload #5
    //   1244: iload #4
    //   1246: if_icmpge -> 1228
    //   1249: aload_1
    //   1250: iload #5
    //   1252: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   1257: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   1262: aload_2
    //   1263: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1268: ifeq -> 988
    //   1271: aload_0
    //   1272: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1277: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   1282: aload_1
    //   1283: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1288: iload #5
    //   1290: iconst_1
    //   1291: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   1296: aload_0
    //   1297: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1302: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1307: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   1312: aload_0
    //   1313: aload_0
    //   1314: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1319: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1324: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1329: return
    //   1330: ldc_w -1465493310
    //   1333: ldc_w 2111793584
    //   1336: ishr
    //   1337: sipush #4924
    //   1340: ior
    //   1341: ldc_w 553833278
    //   1344: iand
    //   1345: istore #9
    //   1347: goto -> 229
    //   1350: swap
    //   1351: ldc_w 1994577606
    //   1354: ldc_w -1269425555
    //   1357: ishl
    //   1358: ldc_w 1524154373
    //   1361: ixor
    //   1362: dup2
    //   1363: if_icmpge -> 1586
    //   1366: pop
    //   1367: dup2
    //   1368: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1373: iconst_0
    //   1374: iadd
    //   1375: bipush #81
    //   1377: ixor
    //   1378: bipush #43
    //   1380: isub
    //   1381: bipush #97
    //   1383: ixor
    //   1384: sipush #129
    //   1387: ixor
    //   1388: i2c
    //   1389: dup
    //   1390: dup2_x2
    //   1391: pop2
    //   1392: dup2_x2
    //   1393: dup2_x1
    //   1394: pop2
    //   1395: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1400: pop
    //   1401: ldc_w -1401962826
    //   1404: dup
    //   1405: ishr
    //   1406: sipush #-336
    //   1409: ixor
    //   1410: iadd
    //   1411: swap
    //   1412: goto -> 1680
    //   1415: aload_0
    //   1416: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1421: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   1426: aload_1
    //   1427: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1432: iload #6
    //   1434: iconst_1
    //   1435: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   1440: aload_0
    //   1441: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1446: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1451: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   1456: aload_0
    //   1457: aload_1
    //   1458: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1463: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1468: aload_0
    //   1469: iconst_2
    //   1470: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1475: return
    //   1476: iload #9
    //   1478: ldc_w 1508428707
    //   1481: ixor
    //   1482: ldc_w 1787751937
    //   1485: ixor
    //   1486: ldc_w 1761579578
    //   1489: iadd
    //   1490: ldc_w 542669929
    //   1493: ixor
    //   1494: ldc_w 576610137
    //   1497: isub
    //   1498: ldc_w 537804243
    //   1501: isub
    //   1502: lookupswitch default -> 1552, -1924160997 -> 1552, -1833993639 -> 22, -1193693514 -> 1760, -153875656 -> 776, 1445029008 -> 1614
    //   1552: aload_1
    //   1553: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1558: bipush #6
    //   1560: if_icmpne -> 438
    //   1563: aload_1
    //   1564: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1569: aload_0
    //   1570: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1575: if_icmpne -> 900
    //   1578: aload_0
    //   1579: iconst_2
    //   1580: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1585: return
    //   1586: ldc_w -1013520243
    //   1589: dup
    //   1590: ldc_w 1277422616
    //   1593: imul
    //   1594: ishl
    //   1595: ldc_w 814895355
    //   1598: ior
    //   1599: ldc_w -224493573
    //   1602: iand
    //   1603: istore #9
    //   1605: goto -> 1700
    //   1608: iinc #5, 1
    //   1611: goto -> 1870
    //   1614: aload_1
    //   1615: bipush #47
    //   1617: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   1622: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   1627: astore_3
    //   1628: aload_3
    //   1629: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   1634: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1639: ifeq -> 680
    //   1642: aload_0
    //   1643: iconst_m1
    //   1644: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1649: aload_0
    //   1650: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1655: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1660: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   1665: aload_0
    //   1666: iconst_5
    //   1667: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1672: aload_0
    //   1673: iconst_0
    //   1674: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1679: return
    //   1680: ldc_w 1752046835
    //   1683: ldc_w 501282975
    //   1686: ldc_w 1742583406
    //   1689: imul
    //   1690: isub
    //   1691: ldc_w -564865419
    //   1694: ixor
    //   1695: istore #9
    //   1697: goto -> 229
    //   1700: iload #9
    //   1702: ldc_w 467741070
    //   1705: ixor
    //   1706: ldc_w 488361405
    //   1709: isub
    //   1710: ldc_w 1049399584
    //   1713: isub
    //   1714: ldc_w 1431948460
    //   1717: iadd
    //   1718: ldc_w 1754195451
    //   1721: isub
    //   1722: ldc_w 1875438895
    //   1725: isub
    //   1726: lookupswitch default -> 569, -1990407125 -> 313, -858975206 -> 569, -690898525 -> 815
    //   1760: aload_1
    //   1761: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1766: iconst_3
    //   1767: if_icmpne -> 6
    //   1770: aload_0
    //   1771: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1776: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   1781: aload_1
    //   1782: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1787: bipush #15
    //   1789: iconst_0
    //   1790: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   1795: aload_0
    //   1796: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1801: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1806: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   1811: aload_0
    //   1812: bipush #10
    //   1814: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1819: aload_0
    //   1820: iconst_0
    //   1821: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1826: aload_0
    //   1827: iconst_m1
    //   1828: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1833: return
    //   1834: iconst_0
    //   1835: istore #6
    //   1837: goto -> 458
    //   1840: iinc #6, 1
    //   1843: goto -> 458
    //   1846: ldc_w 175832646
    //   1849: ldc_w -1951715482
    //   1852: ldc_w 51542902
    //   1855: ior
    //   1856: iand
    //   1857: ldc_w 760353384
    //   1860: ior
    //   1861: ldc_w -44935569
    //   1864: iand
    //   1865: istore #9
    //   1867: goto -> 610
    //   1870: ldc_w 1534613468
    //   1873: ldc_w 1268211257
    //   1876: ldc_w -818429319
    //   1879: isub
    //   1880: iadd
    //   1881: ldc_w 3148960
    //   1884: ior
    //   1885: ldc_w 1110478002
    //   1888: iand
    //   1889: istore #9
    //   1891: goto -> 1008
  }
  
  public void vw() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: iconst_0
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   13: aload_0
    //   14: iconst_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   20: aload_0
    //   21: iconst_0
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   27: aload_0
    //   28: iconst_0
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   34: aload_0
    //   35: iconst_0
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   41: aload_0
    //   42: iconst_m1
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   48: aload_0
    //   49: iconst_m1
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   55: return
  }
  
  static {
    // Byte code:
    //   0: ldc xpl
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc_w -2023751725
    //   8: dup
    //   9: ixor
    //   10: sipush #477
    //   13: ixor
    //   14: anewarray java/lang/invoke/MethodHandle
    //   17: putstatic xpl.inm : [Ljava/lang/invoke/MethodHandle;
    //   20: goto -> 1068
    //   23: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   28: checkcast java/util/LinkedHashMap
    //   31: putstatic xpl.tf : Ljava/util/Map;
    //   34: <illegal opcode> JNT : ()Ljava/util/Map;
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   49: putstatic xpl.pv : Ljava/util/List;
    //   52: <illegal opcode> JNT : ()Ljava/util/Map;
    //   57: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   62: iconst_2
    //   63: newarray int
    //   65: dup
    //   66: iconst_0
    //   67: bipush #11
    //   69: iastore
    //   70: dup
    //   71: iconst_1
    //   72: bipush #9
    //   74: iastore
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   80: pop
    //   81: <illegal opcode> JNT : ()Ljava/util/Map;
    //   86: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   91: iconst_2
    //   92: newarray int
    //   94: dup
    //   95: iconst_0
    //   96: bipush #11
    //   98: iastore
    //   99: dup
    //   100: iconst_1
    //   101: bipush #10
    //   103: iastore
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   109: pop
    //   110: <illegal opcode> JNT : ()Ljava/util/Map;
    //   115: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   120: iconst_2
    //   121: newarray int
    //   123: dup
    //   124: iconst_0
    //   125: bipush #11
    //   127: iastore
    //   128: dup
    //   129: iconst_1
    //   130: bipush #11
    //   132: iastore
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   138: pop
    //   139: <illegal opcode> JNT : ()Ljava/util/Map;
    //   144: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   149: iconst_2
    //   150: newarray int
    //   152: dup
    //   153: iconst_0
    //   154: bipush #11
    //   156: iastore
    //   157: dup
    //   158: iconst_1
    //   159: bipush #12
    //   161: iastore
    //   162: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   167: pop
    //   168: <illegal opcode> JNT : ()Ljava/util/Map;
    //   173: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   178: iconst_2
    //   179: newarray int
    //   181: dup
    //   182: iconst_0
    //   183: bipush #11
    //   185: iastore
    //   186: dup
    //   187: iconst_1
    //   188: bipush #13
    //   190: iastore
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   196: pop
    //   197: <illegal opcode> JNT : ()Ljava/util/Map;
    //   202: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   207: iconst_2
    //   208: newarray int
    //   210: dup
    //   211: iconst_0
    //   212: bipush #11
    //   214: iastore
    //   215: dup
    //   216: iconst_1
    //   217: bipush #14
    //   219: iastore
    //   220: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   225: pop
    //   226: <illegal opcode> JNT : ()Ljava/util/Map;
    //   231: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   236: iconst_2
    //   237: newarray int
    //   239: dup
    //   240: iconst_0
    //   241: bipush #11
    //   243: iastore
    //   244: dup
    //   245: iconst_1
    //   246: bipush #15
    //   248: iastore
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   254: pop
    //   255: <illegal opcode> JNT : ()Ljava/util/Map;
    //   260: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   265: iconst_2
    //   266: newarray int
    //   268: dup
    //   269: iconst_0
    //   270: bipush #11
    //   272: iastore
    //   273: dup
    //   274: iconst_1
    //   275: bipush #16
    //   277: iastore
    //   278: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   283: pop
    //   284: <illegal opcode> JNT : ()Ljava/util/Map;
    //   289: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   294: iconst_2
    //   295: newarray int
    //   297: dup
    //   298: iconst_0
    //   299: bipush #11
    //   301: iastore
    //   302: dup
    //   303: iconst_1
    //   304: bipush #17
    //   306: iastore
    //   307: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   312: pop
    //   313: <illegal opcode> JNT : ()Ljava/util/Map;
    //   318: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   323: iconst_2
    //   324: newarray int
    //   326: dup
    //   327: iconst_0
    //   328: bipush #12
    //   330: iastore
    //   331: dup
    //   332: iconst_1
    //   333: bipush #9
    //   335: iastore
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   341: pop
    //   342: <illegal opcode> JNT : ()Ljava/util/Map;
    //   347: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   352: iconst_2
    //   353: newarray int
    //   355: dup
    //   356: iconst_0
    //   357: bipush #12
    //   359: iastore
    //   360: dup
    //   361: iconst_1
    //   362: bipush #10
    //   364: iastore
    //   365: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   370: pop
    //   371: <illegal opcode> JNT : ()Ljava/util/Map;
    //   376: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   381: iconst_2
    //   382: newarray int
    //   384: dup
    //   385: iconst_0
    //   386: bipush #12
    //   388: iastore
    //   389: dup
    //   390: iconst_1
    //   391: bipush #11
    //   393: iastore
    //   394: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   399: pop
    //   400: <illegal opcode> JNT : ()Ljava/util/Map;
    //   405: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   410: iconst_2
    //   411: newarray int
    //   413: dup
    //   414: iconst_0
    //   415: bipush #12
    //   417: iastore
    //   418: dup
    //   419: iconst_1
    //   420: bipush #12
    //   422: iastore
    //   423: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   428: pop
    //   429: <illegal opcode> JNT : ()Ljava/util/Map;
    //   434: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   439: iconst_2
    //   440: newarray int
    //   442: dup
    //   443: iconst_0
    //   444: bipush #12
    //   446: iastore
    //   447: dup
    //   448: iconst_1
    //   449: bipush #13
    //   451: iastore
    //   452: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   457: pop
    //   458: <illegal opcode> JNT : ()Ljava/util/Map;
    //   463: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   468: iconst_2
    //   469: newarray int
    //   471: dup
    //   472: iconst_0
    //   473: bipush #12
    //   475: iastore
    //   476: dup
    //   477: iconst_1
    //   478: bipush #14
    //   480: iastore
    //   481: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   486: pop
    //   487: <illegal opcode> JNT : ()Ljava/util/Map;
    //   492: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   497: iconst_2
    //   498: newarray int
    //   500: dup
    //   501: iconst_0
    //   502: bipush #12
    //   504: iastore
    //   505: dup
    //   506: iconst_1
    //   507: bipush #15
    //   509: iastore
    //   510: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   515: pop
    //   516: <illegal opcode> JNT : ()Ljava/util/Map;
    //   521: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   526: iconst_2
    //   527: newarray int
    //   529: dup
    //   530: iconst_0
    //   531: bipush #12
    //   533: iastore
    //   534: dup
    //   535: iconst_1
    //   536: bipush #16
    //   538: iastore
    //   539: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   544: pop
    //   545: <illegal opcode> JNT : ()Ljava/util/Map;
    //   550: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   555: iconst_2
    //   556: newarray int
    //   558: dup
    //   559: iconst_0
    //   560: bipush #12
    //   562: iastore
    //   563: dup
    //   564: iconst_1
    //   565: bipush #17
    //   567: iastore
    //   568: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   573: pop
    //   574: <illegal opcode> JNT : ()Ljava/util/Map;
    //   579: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   584: iconst_2
    //   585: newarray int
    //   587: dup
    //   588: iconst_0
    //   589: bipush #13
    //   591: iastore
    //   592: dup
    //   593: iconst_1
    //   594: bipush #9
    //   596: iastore
    //   597: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   602: pop
    //   603: <illegal opcode> JNT : ()Ljava/util/Map;
    //   608: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   613: iconst_2
    //   614: newarray int
    //   616: dup
    //   617: iconst_0
    //   618: bipush #13
    //   620: iastore
    //   621: dup
    //   622: iconst_1
    //   623: bipush #10
    //   625: iastore
    //   626: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   631: pop
    //   632: <illegal opcode> JNT : ()Ljava/util/Map;
    //   637: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   642: iconst_2
    //   643: newarray int
    //   645: dup
    //   646: iconst_0
    //   647: bipush #13
    //   649: iastore
    //   650: dup
    //   651: iconst_1
    //   652: bipush #11
    //   654: iastore
    //   655: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   660: pop
    //   661: <illegal opcode> JNT : ()Ljava/util/Map;
    //   666: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   671: iconst_2
    //   672: newarray int
    //   674: dup
    //   675: iconst_0
    //   676: bipush #13
    //   678: iastore
    //   679: dup
    //   680: iconst_1
    //   681: bipush #12
    //   683: iastore
    //   684: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   689: pop
    //   690: <illegal opcode> JNT : ()Ljava/util/Map;
    //   695: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   700: iconst_2
    //   701: newarray int
    //   703: dup
    //   704: iconst_0
    //   705: bipush #13
    //   707: iastore
    //   708: dup
    //   709: iconst_1
    //   710: bipush #13
    //   712: iastore
    //   713: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   718: pop
    //   719: <illegal opcode> JNT : ()Ljava/util/Map;
    //   724: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   729: iconst_2
    //   730: newarray int
    //   732: dup
    //   733: iconst_0
    //   734: bipush #13
    //   736: iastore
    //   737: dup
    //   738: iconst_1
    //   739: bipush #15
    //   741: iastore
    //   742: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   747: pop
    //   748: <illegal opcode> JNT : ()Ljava/util/Map;
    //   753: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   758: iconst_2
    //   759: newarray int
    //   761: dup
    //   762: iconst_0
    //   763: bipush #13
    //   765: iastore
    //   766: dup
    //   767: iconst_1
    //   768: bipush #16
    //   770: iastore
    //   771: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   776: pop
    //   777: <illegal opcode> JNT : ()Ljava/util/Map;
    //   782: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   787: iconst_2
    //   788: newarray int
    //   790: dup
    //   791: iconst_0
    //   792: bipush #13
    //   794: iastore
    //   795: dup
    //   796: iconst_1
    //   797: bipush #17
    //   799: iastore
    //   800: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   805: pop
    //   806: <illegal opcode> JNT : ()Ljava/util/Map;
    //   811: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   816: iconst_2
    //   817: newarray int
    //   819: dup
    //   820: iconst_0
    //   821: bipush #14
    //   823: iastore
    //   824: dup
    //   825: iconst_1
    //   826: bipush #9
    //   828: iastore
    //   829: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   834: pop
    //   835: <illegal opcode> JNT : ()Ljava/util/Map;
    //   840: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   845: iconst_2
    //   846: newarray int
    //   848: dup
    //   849: iconst_0
    //   850: bipush #14
    //   852: iastore
    //   853: dup
    //   854: iconst_1
    //   855: bipush #10
    //   857: iastore
    //   858: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   863: pop
    //   864: <illegal opcode> JNT : ()Ljava/util/Map;
    //   869: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   874: iconst_2
    //   875: newarray int
    //   877: dup
    //   878: iconst_0
    //   879: bipush #14
    //   881: iastore
    //   882: dup
    //   883: iconst_1
    //   884: bipush #11
    //   886: iastore
    //   887: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   892: pop
    //   893: <illegal opcode> JNT : ()Ljava/util/Map;
    //   898: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   903: iconst_2
    //   904: newarray int
    //   906: dup
    //   907: iconst_0
    //   908: bipush #14
    //   910: iastore
    //   911: dup
    //   912: iconst_1
    //   913: bipush #12
    //   915: iastore
    //   916: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   921: pop
    //   922: <illegal opcode> JNT : ()Ljava/util/Map;
    //   927: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   932: iconst_2
    //   933: newarray int
    //   935: dup
    //   936: iconst_0
    //   937: bipush #14
    //   939: iastore
    //   940: dup
    //   941: iconst_1
    //   942: bipush #13
    //   944: iastore
    //   945: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   950: pop
    //   951: <illegal opcode> JNT : ()Ljava/util/Map;
    //   956: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   961: iconst_2
    //   962: newarray int
    //   964: dup
    //   965: iconst_0
    //   966: bipush #14
    //   968: iastore
    //   969: dup
    //   970: iconst_1
    //   971: bipush #14
    //   973: iastore
    //   974: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   979: pop
    //   980: <illegal opcode> JNT : ()Ljava/util/Map;
    //   985: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   990: iconst_2
    //   991: newarray int
    //   993: dup
    //   994: iconst_0
    //   995: bipush #14
    //   997: iastore
    //   998: dup
    //   999: iconst_1
    //   1000: bipush #15
    //   1002: iastore
    //   1003: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1008: pop
    //   1009: <illegal opcode> JNT : ()Ljava/util/Map;
    //   1014: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   1019: iconst_2
    //   1020: newarray int
    //   1022: dup
    //   1023: iconst_0
    //   1024: bipush #14
    //   1026: iastore
    //   1027: dup
    //   1028: iconst_1
    //   1029: bipush #16
    //   1031: iastore
    //   1032: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1037: pop
    //   1038: <illegal opcode> JNT : ()Ljava/util/Map;
    //   1043: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   1048: iconst_2
    //   1049: newarray int
    //   1051: dup
    //   1052: iconst_0
    //   1053: bipush #14
    //   1055: iastore
    //   1056: dup
    //   1057: iconst_1
    //   1058: bipush #17
    //   1060: iastore
    //   1061: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1066: pop
    //   1067: return
    //   1068: goto -> 23
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1223
    //   3: iadd
    //   4: goto -> 57
    //   7: ldc_w 2142257500
    //   10: goto -> 1150
    //   13: sipush #170
    //   16: isub
    //   17: goto -> 1262
    //   20: ldc_w 1508345858
    //   23: swap
    //   24: ixor
    //   25: goto -> 7
    //   28: dup2
    //   29: invokevirtual charAt : (I)C
    //   32: goto -> 767
    //   35: isub
    //   36: goto -> 1217
    //   39: isub
    //   40: goto -> 700
    //   43: isub
    //   44: goto -> 370
    //   47: ldc_w 698098417
    //   50: goto -> 479
    //   53: ior
    //   54: goto -> 619
    //   57: bipush #108
    //   59: goto -> 328
    //   62: pop
    //   63: goto -> 998
    //   66: ldc_w 522295812
    //   69: goto -> 226
    //   72: bipush #7
    //   74: ishr
    //   75: goto -> 878
    //   78: dup
    //   79: goto -> 43
    //   82: ldc 65408
    //   84: iand
    //   85: goto -> 72
    //   88: if_icmpge -> 142
    //   91: goto -> 913
    //   94: sipush #153
    //   97: goto -> 378
    //   100: iadd
    //   101: goto -> 575
    //   104: iconst_0
    //   105: goto -> 53
    //   108: ldc_w 1369768701
    //   111: goto -> 1252
    //   114: dup
    //   115: goto -> 388
    //   118: ldc_w 1972509228
    //   121: goto -> 1154
    //   124: swap
    //   125: iconst_5
    //   126: ishl
    //   127: ior
    //   128: goto -> 445
    //   131: swap
    //   132: dup
    //   133: invokevirtual length : ()I
    //   136: swap
    //   137: dup_x2
    //   138: pop
    //   139: goto -> 778
    //   142: pop2
    //   143: invokevirtual toString : ()Ljava/lang/String;
    //   146: ldc xpl
    //   148: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   151: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   154: astore #6
    //   156: aload_3
    //   157: iconst_3
    //   158: aaload
    //   159: checkcast java/lang/String
    //   162: new java/lang/StringBuilder
    //   165: dup
    //   166: dup2_x1
    //   167: pop2
    //   168: invokespecial <init> : (Ljava/lang/String;)V
    //   171: ldc_w -1530174445
    //   174: goto -> 1140
    //   177: aload_3
    //   178: iconst_4
    //   179: aaload
    //   180: checkcast java/lang/Integer
    //   183: invokevirtual intValue : ()I
    //   186: istore #10
    //   188: goto -> 782
    //   191: iand
    //   192: goto -> 917
    //   195: ishr
    //   196: swap
    //   197: iconst_3
    //   198: goto -> 323
    //   201: pop
    //   202: goto -> 751
    //   205: bipush #6
    //   207: isub
    //   208: goto -> 1133
    //   211: iand
    //   212: bipush #13
    //   214: goto -> 195
    //   217: iadd
    //   218: goto -> 1119
    //   221: swap
    //   222: aastore
    //   223: goto -> 801
    //   226: iadd
    //   227: goto -> 546
    //   230: aload_3
    //   231: iconst_0
    //   232: aaload
    //   233: checkcast java/lang/Integer
    //   236: invokevirtual intValue : ()I
    //   239: istore #4
    //   241: aload_3
    //   242: iconst_1
    //   243: aaload
    //   244: checkcast java/lang/String
    //   247: new java/lang/StringBuilder
    //   250: dup
    //   251: dup2_x1
    //   252: pop2
    //   253: invokespecial <init> : (Ljava/lang/String;)V
    //   256: ldc_w -469340711
    //   259: goto -> 78
    //   262: iadd
    //   263: goto -> 816
    //   266: ixor
    //   267: goto -> 988
    //   270: i2c
    //   271: goto -> 600
    //   274: ldc_w 77593586
    //   277: goto -> 408
    //   280: ishl
    //   281: goto -> 685
    //   284: ldc_w 1321439050
    //   287: goto -> 590
    //   290: dup2
    //   291: invokevirtual charAt : (I)C
    //   294: goto -> 366
    //   297: ldc_w 934234670
    //   300: goto -> 681
    //   303: ishl
    //   304: ior
    //   305: goto -> 451
    //   308: bipush #43
    //   310: goto -> 393
    //   313: astore_0
    //   314: new java/lang/invoke/MutableCallSite
    //   317: dup
    //   318: aload_0
    //   319: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   322: areturn
    //   323: ishl
    //   324: ior
    //   325: goto -> 977
    //   328: isub
    //   329: goto -> 1246
    //   332: ldc_w 107285232
    //   335: goto -> 1063
    //   338: iand
    //   339: bipush #13
    //   341: goto -> 402
    //   344: isub
    //   345: goto -> 332
    //   348: ishr
    //   349: swap
    //   350: iconst_2
    //   351: goto -> 705
    //   354: iand
    //   355: bipush #10
    //   357: goto -> 928
    //   360: ldc_w 1369768701
    //   363: goto -> 608
    //   366: dup
    //   367: goto -> 82
    //   370: iconst_0
    //   371: goto -> 648
    //   374: pop
    //   375: goto -> 28
    //   378: iadd
    //   379: goto -> 872
    //   382: ldc_w 1541337231
    //   385: goto -> 747
    //   388: ldc 65532
    //   390: goto -> 191
    //   393: isub
    //   394: goto -> 741
    //   397: ishl
    //   398: ior
    //   399: goto -> 967
    //   402: ishr
    //   403: swap
    //   404: iconst_3
    //   405: goto -> 1320
    //   408: ixor
    //   409: goto -> 382
    //   412: isub
    //   413: goto -> 677
    //   416: iadd
    //   417: goto -> 489
    //   420: iadd
    //   421: goto -> 652
    //   424: dup2
    //   425: goto -> 1113
    //   428: iand
    //   429: bipush #12
    //   431: goto -> 1028
    //   434: ixor
    //   435: goto -> 308
    //   438: dup
    //   439: ldc_w 65520
    //   442: goto -> 484
    //   445: bipush #97
    //   447: iadd
    //   448: goto -> 960
    //   451: dup
    //   452: ldc 65408
    //   454: goto -> 1268
    //   457: ldc_w 648190687
    //   460: goto -> 763
    //   463: dup
    //   464: getstatic xpl.inm : [Ljava/lang/invoke/MethodHandle;
    //   467: swap
    //   468: iload #10
    //   470: goto -> 848
    //   473: if_icmpge -> 710
    //   476: goto -> 374
    //   479: dup
    //   480: ior
    //   481: goto -> 562
    //   484: iand
    //   485: iconst_4
    //   486: goto -> 921
    //   489: lookupswitch default -> 1309, 361326044 -> 1198, 906844975 -> 1041, 1146628734 -> 1096, 1173556960 -> 1096, 1841768976 -> 819
    //   540: ldc_w 1443574099
    //   543: goto -> 344
    //   546: ldc_w 526612814
    //   549: goto -> 662
    //   552: iadd
    //   553: goto -> 1191
    //   556: ldc_w 1443574099
    //   559: goto -> 1288
    //   562: ldc_w 698098416
    //   565: ixor
    //   566: goto -> 552
    //   569: ldc_w 107285232
    //   572: goto -> 1194
    //   575: goto -> 131
    //   578: ldc_w 77593586
    //   581: goto -> 844
    //   584: dup
    //   585: ldc 61440
    //   587: goto -> 428
    //   590: iadd
    //   591: goto -> 66
    //   594: ldc_w 243355922
    //   597: goto -> 1171
    //   600: dup
    //   601: goto -> 861
    //   604: isub
    //   605: goto -> 1123
    //   608: isub
    //   609: goto -> 973
    //   612: sipush #212
    //   615: ixor
    //   616: goto -> 584
    //   619: ldc_w -2145037228
    //   622: goto -> 1092
    //   625: dup
    //   626: dup2_x2
    //   627: pop2
    //   628: dup2_x2
    //   629: dup2_x1
    //   630: pop2
    //   631: invokevirtual setCharAt : (IC)V
    //   634: goto -> 201
    //   637: dup2_x2
    //   638: pop2
    //   639: dup2_x2
    //   640: dup2_x1
    //   641: pop2
    //   642: invokevirtual setCharAt : (IC)V
    //   645: goto -> 840
    //   648: ixor
    //   649: goto -> 898
    //   652: ldc_w 243355922
    //   655: goto -> 691
    //   658: ixor
    //   659: goto -> 131
    //   662: ixor
    //   663: goto -> 795
    //   666: dup
    //   667: ishl
    //   668: goto -> 1292
    //   671: bipush #122
    //   673: isub
    //   674: goto -> 940
    //   677: i2c
    //   678: goto -> 625
    //   681: iadd
    //   682: goto -> 1158
    //   685: ldc_w -1610612736
    //   688: goto -> 658
    //   691: iadd
    //   692: goto -> 556
    //   695: ishl
    //   696: ior
    //   697: goto -> 612
    //   700: bipush #119
    //   702: goto -> 217
    //   705: ishl
    //   706: ior
    //   707: goto -> 1010
    //   710: pop2
    //   711: invokevirtual toString : ()Ljava/lang/String;
    //   714: astore #5
    //   716: aload_3
    //   717: iconst_2
    //   718: aaload
    //   719: checkcast java/lang/String
    //   722: new java/lang/StringBuilder
    //   725: dup
    //   726: dup2_x1
    //   727: pop2
    //   728: invokespecial <init> : (Ljava/lang/String;)V
    //   731: ldc_w -1738277883
    //   734: goto -> 1185
    //   737: dup
    //   738: goto -> 637
    //   741: sipush #212
    //   744: goto -> 3
    //   747: ixor
    //   748: goto -> 108
    //   751: ldc_w 643287391
    //   754: goto -> 20
    //   757: ldc_w 934234670
    //   760: goto -> 1181
    //   763: isub
    //   764: goto -> 118
    //   767: dup
    //   768: goto -> 1164
    //   771: ishr
    //   772: swap
    //   773: bipush #9
    //   775: goto -> 935
    //   778: dup2
    //   779: goto -> 88
    //   782: getstatic xpl.inm : [Ljava/lang/invoke/MethodHandle;
    //   785: iload #10
    //   787: goto -> 1086
    //   790: ishl
    //   791: ior
    //   792: goto -> 1337
    //   795: ldc_w 1891218988
    //   798: goto -> 266
    //   801: aload_2
    //   802: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   805: goto -> 313
    //   808: ixor
    //   809: goto -> 104
    //   812: isub
    //   813: goto -> 457
    //   816: goto -> 898
    //   819: aload_0
    //   820: aload #7
    //   822: aload #5
    //   824: aload #6
    //   826: ldc xpl
    //   828: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   831: goto -> 463
    //   834: iand
    //   835: bipush #13
    //   837: goto -> 1004
    //   840: pop
    //   841: goto -> 47
    //   844: ixor
    //   845: goto -> 1331
    //   848: ldc_w 476754006
    //   851: goto -> 1109
    //   854: ishr
    //   855: swap
    //   856: bipush #14
    //   858: goto -> 1129
    //   861: dup2_x2
    //   862: pop2
    //   863: dup2_x2
    //   864: dup2_x1
    //   865: pop2
    //   866: invokevirtual setCharAt : (IC)V
    //   869: goto -> 62
    //   872: sipush #153
    //   875: goto -> 434
    //   878: swap
    //   879: bipush #9
    //   881: ishl
    //   882: ior
    //   883: goto -> 671
    //   886: dup
    //   887: ldc 64512
    //   889: goto -> 354
    //   892: bipush #91
    //   894: ixor
    //   895: goto -> 114
    //   898: swap
    //   899: dup
    //   900: invokevirtual length : ()I
    //   903: swap
    //   904: dup_x2
    //   905: pop
    //   906: goto -> 1284
    //   909: pop
    //   910: goto -> 290
    //   913: pop
    //   914: goto -> 1021
    //   917: iconst_2
    //   918: goto -> 854
    //   921: ishr
    //   922: swap
    //   923: bipush #12
    //   925: goto -> 303
    //   928: ishr
    //   929: swap
    //   930: bipush #6
    //   932: goto -> 695
    //   935: ishl
    //   936: ior
    //   937: goto -> 270
    //   940: dup
    //   941: ldc_w 49152
    //   944: goto -> 1211
    //   947: dup
    //   948: ldc 57344
    //   950: goto -> 338
    //   953: ishr
    //   954: swap
    //   955: bipush #14
    //   957: goto -> 1016
    //   960: sipush #193
    //   963: ixor
    //   964: goto -> 13
    //   967: dup
    //   968: ldc 65532
    //   970: goto -> 1071
    //   973: aaload
    //   974: goto -> 1034
    //   977: sipush #152
    //   980: iadd
    //   981: goto -> 1278
    //   984: ixor
    //   985: goto -> 297
    //   988: ldc_w 1660728591
    //   991: goto -> 416
    //   994: iadd
    //   995: goto -> 594
    //   998: ldc_w -1178592977
    //   1001: goto -> 666
    //   1004: ishr
    //   1005: swap
    //   1006: iconst_3
    //   1007: goto -> 397
    //   1010: bipush #127
    //   1012: ixor
    //   1013: goto -> 947
    //   1016: ishl
    //   1017: ior
    //   1018: goto -> 438
    //   1021: dup2
    //   1022: invokevirtual charAt : (I)C
    //   1025: goto -> 892
    //   1028: ishr
    //   1029: swap
    //   1030: iconst_4
    //   1031: goto -> 790
    //   1034: dup
    //   1035: ifnonnull -> 463
    //   1038: goto -> 1146
    //   1041: aload_0
    //   1042: aload #7
    //   1044: aload #6
    //   1046: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1049: goto -> 463
    //   1052: swap
    //   1053: dup
    //   1054: invokevirtual length : ()I
    //   1057: swap
    //   1058: dup_x2
    //   1059: pop
    //   1060: goto -> 424
    //   1063: iadd
    //   1064: goto -> 578
    //   1067: ixor
    //   1068: goto -> 757
    //   1071: iand
    //   1072: iconst_2
    //   1073: goto -> 953
    //   1076: ixor
    //   1077: goto -> 360
    //   1080: ldc_w 1750872010
    //   1083: goto -> 812
    //   1086: ldc_w 476754006
    //   1089: goto -> 35
    //   1092: iand
    //   1093: goto -> 1052
    //   1096: aload_0
    //   1097: aload #7
    //   1099: aload #5
    //   1101: aload #6
    //   1103: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1106: goto -> 463
    //   1109: isub
    //   1110: goto -> 1303
    //   1113: if_icmpge -> 1226
    //   1116: goto -> 909
    //   1119: iconst_5
    //   1120: goto -> 412
    //   1123: ldc_w 1953209754
    //   1126: goto -> 1299
    //   1129: ishl
    //   1130: goto -> 1274
    //   1133: sipush #210
    //   1136: ixor
    //   1137: goto -> 886
    //   1140: ldc_w -100446662
    //   1143: goto -> 808
    //   1146: pop
    //   1147: goto -> 230
    //   1150: ixor
    //   1151: goto -> 100
    //   1154: isub
    //   1155: goto -> 1325
    //   1158: ldc_w 129953719
    //   1161: goto -> 994
    //   1164: ldc_w 63488
    //   1167: iand
    //   1168: goto -> 1175
    //   1171: iadd
    //   1172: goto -> 540
    //   1175: bipush #11
    //   1177: ishr
    //   1178: goto -> 124
    //   1181: iadd
    //   1182: goto -> 1256
    //   1185: ldc_w 1770187197
    //   1188: goto -> 280
    //   1191: goto -> 1052
    //   1194: iadd
    //   1195: goto -> 274
    //   1198: aload_0
    //   1199: aload #7
    //   1201: aload #5
    //   1203: aload #6
    //   1205: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1208: goto -> 463
    //   1211: iand
    //   1212: bipush #14
    //   1214: goto -> 348
    //   1217: ldc_w 1448017606
    //   1220: goto -> 984
    //   1223: goto -> 177
    //   1226: pop2
    //   1227: invokevirtual toString : ()Ljava/lang/String;
    //   1230: iconst_0
    //   1231: ldc xpl
    //   1233: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1236: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1239: astore #7
    //   1241: iload #4
    //   1243: goto -> 1080
    //   1246: sipush #225
    //   1249: goto -> 39
    //   1252: isub
    //   1253: goto -> 221
    //   1256: ldc_w 129953719
    //   1259: goto -> 420
    //   1262: dup
    //   1263: ldc 57344
    //   1265: goto -> 211
    //   1268: iand
    //   1269: bipush #7
    //   1271: goto -> 771
    //   1274: ior
    //   1275: goto -> 94
    //   1278: dup
    //   1279: ldc 57344
    //   1281: goto -> 834
    //   1284: dup2
    //   1285: goto -> 473
    //   1288: isub
    //   1289: goto -> 569
    //   1292: ldc_w 211255297
    //   1295: ixor
    //   1296: goto -> 262
    //   1299: iadd
    //   1300: goto -> 284
    //   1303: ldc_w 1448017606
    //   1306: goto -> 1067
    //   1309: new java/lang/UnsupportedOperationException
    //   1312: dup
    //   1313: ldc_w 'Unsupported handle type!'
    //   1316: invokespecial <init> : (Ljava/lang/String;)V
    //   1319: athrow
    //   1320: ishl
    //   1321: ior
    //   1322: goto -> 205
    //   1325: ldc_w 1360688196
    //   1328: goto -> 604
    //   1331: ldc_w 1541337231
    //   1334: goto -> 1076
    //   1337: i2c
    //   1338: goto -> 737
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1341
    //   3: ldc_w 1487597784
    //   6: goto -> 1217
    //   9: iadd
    //   10: goto -> 386
    //   13: ishr
    //   14: swap
    //   15: bipush #15
    //   17: goto -> 1358
    //   20: iadd
    //   21: goto -> 831
    //   24: iand
    //   25: goto -> 171
    //   28: ishl
    //   29: goto -> 819
    //   32: ishr
    //   33: swap
    //   34: iconst_4
    //   35: goto -> 422
    //   38: dup
    //   39: getstatic xpl.inm : [Ljava/lang/invoke/MethodHandle;
    //   42: swap
    //   43: iload #10
    //   45: goto -> 159
    //   48: ldc_w 1106538067
    //   51: goto -> 1207
    //   54: sipush #176
    //   57: isub
    //   58: goto -> 392
    //   61: ixor
    //   62: goto -> 243
    //   65: i2c
    //   66: goto -> 291
    //   69: ldc_w 1897706455
    //   72: goto -> 176
    //   75: ishl
    //   76: ior
    //   77: goto -> 545
    //   80: sipush #164
    //   83: ixor
    //   84: goto -> 1019
    //   87: ixor
    //   88: goto -> 380
    //   91: ishr
    //   92: swap
    //   93: iconst_5
    //   94: goto -> 954
    //   97: iadd
    //   98: goto -> 508
    //   101: dup2
    //   102: invokevirtual charAt : (I)C
    //   105: goto -> 1254
    //   108: isub
    //   109: goto -> 796
    //   112: isub
    //   113: goto -> 1306
    //   116: ldc_w 1465730455
    //   119: goto -> 1051
    //   122: iconst_0
    //   123: iand
    //   124: goto -> 306
    //   127: ldc_w 1826543946
    //   130: goto -> 1230
    //   133: ishr
    //   134: swap
    //   135: bipush #13
    //   137: goto -> 417
    //   140: bipush #27
    //   142: goto -> 827
    //   145: sipush #145
    //   148: goto -> 834
    //   151: iconst_3
    //   152: goto -> 318
    //   155: iand
    //   156: goto -> 182
    //   159: ldc_w 598920450
    //   162: goto -> 1234
    //   165: ldc_w 801220996
    //   168: goto -> 108
    //   171: bipush #9
    //   173: goto -> 914
    //   176: ldc_w -101292928
    //   179: goto -> 514
    //   182: bipush #15
    //   184: goto -> 407
    //   187: ldc_w 1106538067
    //   190: goto -> 1344
    //   193: isub
    //   194: goto -> 116
    //   197: dup
    //   198: goto -> 358
    //   201: isub
    //   202: goto -> 48
    //   205: dup
    //   206: ifnonnull -> 212
    //   209: goto -> 669
    //   212: iload #11
    //   214: ifeq -> 38
    //   217: goto -> 1081
    //   220: isub
    //   221: goto -> 224
    //   224: ldc_w 1496014596
    //   227: goto -> 413
    //   230: ldc_w 1651609569
    //   233: goto -> 1337
    //   236: ishr
    //   237: swap
    //   238: bipush #15
    //   240: goto -> 1095
    //   243: lookupswitch default -> 466, 81820288 -> 635, 423255394 -> 1009, 1394591716 -> 761, 1839344430 -> 663
    //   284: ishr
    //   285: swap
    //   286: bipush #14
    //   288: goto -> 551
    //   291: dup
    //   292: goto -> 1363
    //   295: swap
    //   296: dup
    //   297: invokevirtual length : ()I
    //   300: swap
    //   301: dup_x2
    //   302: pop
    //   303: goto -> 1123
    //   306: bipush #16
    //   308: ishr
    //   309: goto -> 802
    //   312: if_icmpge -> 1178
    //   315: goto -> 572
    //   318: iadd
    //   319: goto -> 687
    //   322: pop2
    //   323: invokevirtual toString : ()Ljava/lang/String;
    //   326: iconst_0
    //   327: ldc xpl
    //   329: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   332: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   335: astore #6
    //   337: aload_3
    //   338: iconst_3
    //   339: aaload
    //   340: checkcast java/lang/String
    //   343: new java/lang/StringBuilder
    //   346: dup
    //   347: dup2_x1
    //   348: pop2
    //   349: invokespecial <init> : (Ljava/lang/String;)V
    //   352: ldc_w -676756691
    //   355: goto -> 1315
    //   358: ldc_w 63488
    //   361: goto -> 868
    //   364: ior
    //   365: goto -> 615
    //   368: ldc_w 1925884670
    //   371: goto -> 1100
    //   374: ldc_w 2138707963
    //   377: goto -> 87
    //   380: ldc_w 1687122567
    //   383: goto -> 702
    //   386: ldc_w 995620237
    //   389: goto -> 1333
    //   392: dup
    //   393: ldc_w 65504
    //   396: goto -> 1059
    //   399: isub
    //   400: goto -> 696
    //   403: pop
    //   404: goto -> 3
    //   407: ishr
    //   408: swap
    //   409: iconst_1
    //   410: goto -> 625
    //   413: iadd
    //   414: goto -> 1172
    //   417: ishl
    //   418: ior
    //   419: goto -> 975
    //   422: ishl
    //   423: ior
    //   424: goto -> 1127
    //   427: swap
    //   428: aastore
    //   429: goto -> 789
    //   432: isub
    //   433: goto -> 851
    //   436: dup
    //   437: dup2_x2
    //   438: pop2
    //   439: dup2_x2
    //   440: dup2_x1
    //   441: pop2
    //   442: invokevirtual setCharAt : (IC)V
    //   445: goto -> 403
    //   448: sipush #205
    //   451: goto -> 1055
    //   454: dup
    //   455: ldc 65408
    //   457: goto -> 1248
    //   460: ldc_w 194696542
    //   463: goto -> 61
    //   466: new java/lang/UnsupportedOperationException
    //   469: dup
    //   470: ldc_w 'Unsupported handle type!'
    //   473: invokespecial <init> : (Ljava/lang/String;)V
    //   476: athrow
    //   477: nop
    //   478: nop
    //   479: nop
    //   480: nop
    //   481: nop
    //   482: athrow
    //   483: dup
    //   484: ldc 65528
    //   486: goto -> 945
    //   489: swap
    //   490: bipush #14
    //   492: ishl
    //   493: ior
    //   494: goto -> 1116
    //   497: dup2_x2
    //   498: pop2
    //   499: dup2_x2
    //   500: dup2_x1
    //   501: pop2
    //   502: invokevirtual setCharAt : (IC)V
    //   505: goto -> 562
    //   508: ldc_w 299174116
    //   511: goto -> 1150
    //   514: isub
    //   515: goto -> 651
    //   518: ldc_w 905715459
    //   521: goto -> 757
    //   524: ixor
    //   525: goto -> 813
    //   528: ldc_w -1535951727
    //   531: ixor
    //   532: goto -> 20
    //   535: bipush #71
    //   537: iadd
    //   538: goto -> 844
    //   541: ixor
    //   542: goto -> 165
    //   545: dup
    //   546: ldc 65532
    //   548: goto -> 706
    //   551: ishl
    //   552: ior
    //   553: goto -> 535
    //   556: ldc_w 1188685173
    //   559: goto -> 673
    //   562: pop
    //   563: goto -> 69
    //   566: ldc_w 1906681818
    //   569: goto -> 97
    //   572: pop
    //   573: goto -> 782
    //   576: ishl
    //   577: ior
    //   578: goto -> 65
    //   581: pop2
    //   582: invokevirtual toString : ()Ljava/lang/String;
    //   585: astore #5
    //   587: aload_3
    //   588: iconst_2
    //   589: aaload
    //   590: checkcast java/lang/String
    //   593: new java/lang/StringBuilder
    //   596: dup
    //   597: dup2_x1
    //   598: pop2
    //   599: invokespecial <init> : (Ljava/lang/String;)V
    //   602: ldc_w -790991963
    //   605: goto -> 1276
    //   608: goto -> 878
    //   611: iadd
    //   612: goto -> 725
    //   615: i2c
    //   616: goto -> 992
    //   619: bipush #39
    //   621: ixor
    //   622: goto -> 454
    //   625: ishl
    //   626: goto -> 1282
    //   629: ldc_w -1901600030
    //   632: goto -> 9
    //   635: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   638: goto -> 212
    //   641: ldc_w 1480097351
    //   644: goto -> 1226
    //   647: pop
    //   648: goto -> 101
    //   651: ldc_w 1998999382
    //   654: goto -> 1157
    //   657: dup
    //   658: ldc 61440
    //   660: goto -> 1045
    //   663: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   666: goto -> 212
    //   669: pop
    //   670: goto -> 608
    //   673: ldc_w 952223029
    //   676: ldc_w 1378329673
    //   679: goto -> 1290
    //   682: bipush #109
    //   684: goto -> 950
    //   687: dup
    //   688: goto -> 747
    //   691: iand
    //   692: iconst_1
    //   693: goto -> 236
    //   696: ldc_w 426322994
    //   699: goto -> 541
    //   702: isub
    //   703: goto -> 1161
    //   706: iand
    //   707: iconst_2
    //   708: goto -> 284
    //   711: if_icmpge -> 322
    //   714: goto -> 647
    //   717: ixor
    //   718: goto -> 857
    //   721: ior
    //   722: goto -> 140
    //   725: ldc_w -1480451619
    //   728: goto -> 717
    //   731: if_icmpge -> 581
    //   734: goto -> 823
    //   737: ixor
    //   738: goto -> 368
    //   741: sipush #197
    //   744: goto -> 1286
    //   747: ldc_w 32768
    //   750: goto -> 155
    //   753: dup
    //   754: goto -> 1026
    //   757: isub
    //   758: goto -> 1104
    //   761: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   764: goto -> 212
    //   767: iconst_1
    //   768: ior
    //   769: goto -> 1038
    //   772: ldc_w 598920450
    //   775: goto -> 201
    //   778: dup2
    //   779: goto -> 312
    //   782: dup2
    //   783: invokevirtual charAt : (I)C
    //   786: goto -> 1244
    //   789: aload_2
    //   790: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   793: goto -> 1071
    //   796: ldc_w 1496014596
    //   799: goto -> 979
    //   802: swap
    //   803: iconst_0
    //   804: ishl
    //   805: goto -> 721
    //   808: bipush #11
    //   810: goto -> 91
    //   813: ldc_w 990172146
    //   816: goto -> 1084
    //   819: ior
    //   820: goto -> 145
    //   823: pop
    //   824: goto -> 996
    //   827: iadd
    //   828: goto -> 753
    //   831: goto -> 921
    //   834: iadd
    //   835: goto -> 448
    //   838: ldc_w 426322994
    //   841: goto -> 1354
    //   844: sipush #152
    //   847: ixor
    //   848: goto -> 932
    //   851: ldc_w -1171432141
    //   854: goto -> 983
    //   857: swap
    //   858: dup
    //   859: invokevirtual length : ()I
    //   862: swap
    //   863: dup_x2
    //   864: pop
    //   865: goto -> 778
    //   868: iand
    //   869: goto -> 808
    //   872: ldc_w 1651609569
    //   875: goto -> 1321
    //   878: aload_3
    //   879: iconst_0
    //   880: aaload
    //   881: checkcast java/lang/Integer
    //   884: invokevirtual intValue : ()I
    //   887: istore #4
    //   889: aload_3
    //   890: iconst_1
    //   891: aaload
    //   892: checkcast java/lang/String
    //   895: new java/lang/StringBuilder
    //   898: dup
    //   899: dup2_x1
    //   900: pop2
    //   901: invokespecial <init> : (Ljava/lang/String;)V
    //   904: ldc_w -1397747029
    //   907: goto -> 629
    //   910: isub
    //   911: goto -> 1003
    //   914: ishr
    //   915: swap
    //   916: bipush #7
    //   918: goto -> 28
    //   921: swap
    //   922: dup
    //   923: invokevirtual length : ()I
    //   926: swap
    //   927: dup_x2
    //   928: pop
    //   929: goto -> 1015
    //   932: sipush #253
    //   935: ixor
    //   936: goto -> 1064
    //   939: ldc_w 1480097351
    //   942: goto -> 910
    //   945: iand
    //   946: iconst_3
    //   947: goto -> 133
    //   950: iadd
    //   951: goto -> 151
    //   954: ishl
    //   955: goto -> 364
    //   958: ishr
    //   959: swap
    //   960: bipush #9
    //   962: goto -> 576
    //   965: iadd
    //   966: goto -> 1295
    //   969: ldc 65532
    //   971: iand
    //   972: goto -> 987
    //   975: i2c
    //   976: goto -> 436
    //   979: iadd
    //   980: goto -> 566
    //   983: ixor
    //   984: goto -> 295
    //   987: iconst_2
    //   988: ishr
    //   989: goto -> 489
    //   992: dup
    //   993: goto -> 497
    //   996: dup2
    //   997: invokevirtual charAt : (I)C
    //   1000: goto -> 54
    //   1003: ldc_w 1826543946
    //   1006: goto -> 399
    //   1009: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1012: goto -> 212
    //   1015: dup2
    //   1016: goto -> 731
    //   1019: sipush #182
    //   1022: iadd
    //   1023: goto -> 1258
    //   1026: ldc 65024
    //   1028: goto -> 24
    //   1031: dup
    //   1032: ldc_w 65534
    //   1035: goto -> 691
    //   1038: ldc_w 201752609
    //   1041: iand
    //   1042: goto -> 1329
    //   1045: iand
    //   1046: bipush #12
    //   1048: goto -> 32
    //   1051: ixor
    //   1052: goto -> 518
    //   1055: iadd
    //   1056: goto -> 741
    //   1059: iand
    //   1060: iconst_5
    //   1061: goto -> 1088
    //   1064: sipush #154
    //   1067: ixor
    //   1068: goto -> 657
    //   1071: astore_0
    //   1072: new java/lang/invoke/MutableCallSite
    //   1075: dup
    //   1076: aload_0
    //   1077: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1080: areturn
    //   1081: goto -> 789
    //   1084: iadd
    //   1085: goto -> 374
    //   1088: ishr
    //   1089: swap
    //   1090: bipush #11
    //   1092: goto -> 75
    //   1095: ishl
    //   1096: ior
    //   1097: goto -> 619
    //   1100: iadd
    //   1101: goto -> 460
    //   1104: ldc_w 659604112
    //   1107: goto -> 737
    //   1110: ldc_w 1538532474
    //   1113: goto -> 524
    //   1116: sipush #221
    //   1119: isub
    //   1120: goto -> 80
    //   1123: dup2
    //   1124: goto -> 711
    //   1127: bipush #77
    //   1129: ixor
    //   1130: goto -> 483
    //   1133: iconst_0
    //   1134: istore #11
    //   1136: aload_3
    //   1137: iconst_4
    //   1138: aaload
    //   1139: checkcast java/lang/Integer
    //   1142: invokevirtual intValue : ()I
    //   1145: istore #10
    //   1147: goto -> 1298
    //   1150: isub
    //   1151: goto -> 427
    //   1154: goto -> 295
    //   1157: ixor
    //   1158: goto -> 965
    //   1161: ldc_w 257990702
    //   1164: goto -> 193
    //   1167: iand
    //   1168: iconst_1
    //   1169: goto -> 13
    //   1172: ldc_w 1906681818
    //   1175: goto -> 1325
    //   1178: pop2
    //   1179: invokevirtual toString : ()Ljava/lang/String;
    //   1182: ldc xpl
    //   1184: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1187: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1190: invokevirtual returnType : ()Ljava/lang/Class;
    //   1193: astore #7
    //   1195: aload_0
    //   1196: aload #6
    //   1198: aload #5
    //   1200: aload #7
    //   1202: iload #4
    //   1204: goto -> 1110
    //   1207: iadd
    //   1208: goto -> 872
    //   1211: bipush #90
    //   1213: iadd
    //   1214: goto -> 1031
    //   1217: ldc_w -795434532
    //   1220: ldc_w 131835402
    //   1223: goto -> 1310
    //   1226: isub
    //   1227: goto -> 127
    //   1230: isub
    //   1231: goto -> 838
    //   1234: isub
    //   1235: goto -> 187
    //   1238: ldc_w 299174116
    //   1241: goto -> 112
    //   1244: dup
    //   1245: goto -> 122
    //   1248: iand
    //   1249: bipush #7
    //   1251: goto -> 958
    //   1254: dup
    //   1255: goto -> 969
    //   1258: dup
    //   1259: ldc_w 65534
    //   1262: goto -> 1167
    //   1265: sipush #140
    //   1268: iadd
    //   1269: goto -> 1211
    //   1272: pop
    //   1273: goto -> 556
    //   1276: ldc_w 380440178
    //   1279: goto -> 432
    //   1282: ior
    //   1283: goto -> 197
    //   1286: ixor
    //   1287: goto -> 682
    //   1290: isub
    //   1291: imul
    //   1292: goto -> 767
    //   1295: goto -> 857
    //   1298: getstatic xpl.inm : [Ljava/lang/invoke/MethodHandle;
    //   1301: iload #10
    //   1303: goto -> 772
    //   1306: aaload
    //   1307: goto -> 205
    //   1310: ixor
    //   1311: imul
    //   1312: goto -> 528
    //   1315: ldc_w -803694928
    //   1318: goto -> 611
    //   1321: iadd
    //   1322: goto -> 641
    //   1325: iadd
    //   1326: goto -> 1238
    //   1329: iadd
    //   1330: goto -> 1154
    //   1333: ixor
    //   1334: goto -> 921
    //   1337: iadd
    //   1338: goto -> 939
    //   1341: goto -> 1133
    //   1344: iadd
    //   1345: goto -> 230
    //   1348: ldc_w 801220996
    //   1351: goto -> 220
    //   1354: ixor
    //   1355: goto -> 1348
    //   1358: ishl
    //   1359: ior
    //   1360: goto -> 1265
    //   1363: dup2_x2
    //   1364: pop2
    //   1365: dup2_x2
    //   1366: dup2_x1
    //   1367: pop2
    //   1368: invokevirtual setCharAt : (IC)V
    //   1371: goto -> 1272
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\xpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */