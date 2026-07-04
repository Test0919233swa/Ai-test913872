import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2791;
import net.minecraft.class_2919;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import net.minecraft.class_6880;

public class tlk extends usf {
  public Map wa;
  
  public kq xee;
  
  public dc hv;
  
  public gr wy;
  
  public gr rq;
  
  public gr zv;
  
  public pdf tv;
  
  public long tac;
  
  public Map ll;
  
  public static final MethodHandle[] fob = new MethodHandle[0x8FD3578A ^ 0xBED5C4F7 ^ 0x3106922B];
  
  public tlk() {
    // Byte code:
    //   0: goto -> 79
    //   3: swap
    //   4: ldc 1916764624
    //   6: dup
    //   7: imul
    //   8: bipush #13
    //   10: ior
    //   11: ldc -2121751345
    //   13: iand
    //   14: dup2
    //   15: if_icmpge -> 750
    //   18: pop
    //   19: dup2
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   25: sipush #241
    //   28: iadd
    //   29: bipush #98
    //   31: isub
    //   32: sipush #175
    //   35: ixor
    //   36: dup
    //   37: ldc 65535
    //   39: iand
    //   40: iconst_0
    //   41: ishr
    //   42: swap
    //   43: bipush #16
    //   45: ishl
    //   46: ior
    //   47: bipush #74
    //   49: isub
    //   50: i2c
    //   51: dup
    //   52: dup2_x2
    //   53: pop2
    //   54: dup2_x2
    //   55: dup2_x1
    //   56: pop2
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   62: pop
    //   63: ldc -535095814
    //   65: ldc -270769395
    //   67: ldc -1109533404
    //   69: iadd
    //   70: iand
    //   71: ldc -1608908751
    //   73: ixor
    //   74: iadd
    //   75: swap
    //   76: goto -> 3
    //   79: goto -> 727
    //   82: pop2
    //   83: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   88: dconst_1
    //   89: ldc2_w 10.0
    //   92: ldc2_w 5.0
    //   95: dconst_1
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   101: checkcast dc
    //   104: putfield hv : Ldc;
    //   107: aload_0
    //   108: ldc 1658211514
    //   110: ldc -916738896
    //   112: ldc 1136058342
    //   114: isub
    //   115: iadd
    //   116: ldc -394585724
    //   118: ixor
    //   119: ldc ''
    //   121: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   126: checkcast java/lang/StringBuilder
    //   129: goto -> 626
    //   132: pop2
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   138: ldc 1448746677
    //   140: ldc -1323632355
    //   142: ldc -307688207
    //   144: ishl
    //   145: ishl
    //   146: iconst_0
    //   147: ior
    //   148: ldc 25550912
    //   150: iand
    //   151: ldc '뽵ὸ뽸罹ﾁ?㽻齹彻ﾁ齻彻ὸ뽸?ﾁ彻齹㽻뽻齹㽻ﾁ彻齹齹罹'
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   158: checkcast java/lang/StringBuilder
    //   161: goto -> 360
    //   164: swap
    //   165: ldc -77400604
    //   167: dup
    //   168: swap
    //   169: ixor
    //   170: bipush #11
    //   172: ior
    //   173: ldc -600395269
    //   175: iand
    //   176: dup2
    //   177: if_icmpge -> 82
    //   180: pop
    //   181: dup2
    //   182: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   187: bipush #96
    //   189: iadd
    //   190: sipush #137
    //   193: ixor
    //   194: dup
    //   195: ldc 63488
    //   197: iand
    //   198: bipush #11
    //   200: ishr
    //   201: swap
    //   202: iconst_5
    //   203: ishl
    //   204: ior
    //   205: dup
    //   206: ldc 65535
    //   208: iand
    //   209: iconst_0
    //   210: ishr
    //   211: swap
    //   212: bipush #16
    //   214: ishl
    //   215: ior
    //   216: bipush #115
    //   218: isub
    //   219: i2c
    //   220: dup
    //   221: dup2_x2
    //   222: pop2
    //   223: dup2_x2
    //   224: dup2_x1
    //   225: pop2
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   231: pop
    //   232: ldc 1905940224
    //   234: ldc -675838621
    //   236: dup
    //   237: isub
    //   238: iadd
    //   239: ldc 1905940225
    //   241: ixor
    //   242: iadd
    //   243: swap
    //   244: goto -> 164
    //   247: pop2
    //   248: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   253: ldc ''
    //   255: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   260: checkcast kq
    //   263: putfield xee : Lkq;
    //   266: aload_0
    //   267: ldc -669250551
    //   269: dup
    //   270: dup2
    //   271: ior
    //   272: imul
    //   273: ishl
    //   274: iconst_0
    //   275: ior
    //   276: ldc 1619643590
    //   278: iand
    //   279: ldc '뀬?䀮࠮頭⠯ꀯ࠮퀯쀯'
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   286: checkcast java/lang/StringBuilder
    //   289: goto -> 164
    //   292: swap
    //   293: ldc -843910921
    //   295: ldc -378747253
    //   297: dup
    //   298: ixor
    //   299: iadd
    //   300: ldc -843910928
    //   302: ixor
    //   303: dup2
    //   304: if_icmpge -> 132
    //   307: pop
    //   308: dup2
    //   309: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   314: sipush #162
    //   317: iadd
    //   318: sipush #215
    //   321: iadd
    //   322: bipush #24
    //   324: ixor
    //   325: sipush #170
    //   328: iadd
    //   329: bipush #13
    //   331: ixor
    //   332: i2c
    //   333: dup
    //   334: dup2_x2
    //   335: pop2
    //   336: dup2_x2
    //   337: dup2_x1
    //   338: pop2
    //   339: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   344: pop
    //   345: ldc 865640004
    //   347: ldc -153105869
    //   349: iand
    //   350: iconst_1
    //   351: ior
    //   352: ldc -983497707
    //   354: iand
    //   355: iadd
    //   356: swap
    //   357: goto -> 292
    //   360: swap
    //   361: ldc 1172076874
    //   363: ldc -1005063925
    //   365: isub
    //   366: bipush #19
    //   368: ior
    //   369: ldc 303775963
    //   371: iand
    //   372: dup2
    //   373: if_icmpge -> 1060
    //   376: pop
    //   377: dup2
    //   378: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   383: sipush #252
    //   386: iadd
    //   387: bipush #121
    //   389: ixor
    //   390: dup
    //   391: ldc 63488
    //   393: iand
    //   394: bipush #11
    //   396: ishr
    //   397: swap
    //   398: iconst_5
    //   399: ishl
    //   400: ior
    //   401: dup
    //   402: ldc 65520
    //   404: iand
    //   405: iconst_4
    //   406: ishr
    //   407: swap
    //   408: bipush #12
    //   410: ishl
    //   411: ior
    //   412: dup
    //   413: ldc 49152
    //   415: iand
    //   416: bipush #14
    //   418: ishr
    //   419: swap
    //   420: iconst_2
    //   421: ishl
    //   422: ior
    //   423: i2c
    //   424: dup
    //   425: dup2_x2
    //   426: pop2
    //   427: dup2_x2
    //   428: dup2_x1
    //   429: pop2
    //   430: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   435: pop
    //   436: ldc 1392877968
    //   438: dup
    //   439: iand
    //   440: iconst_1
    //   441: ior
    //   442: ldc -1471670743
    //   444: iand
    //   445: iadd
    //   446: swap
    //   447: goto -> 360
    //   450: pop2
    //   451: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   456: iconst_0
    //   457: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   462: checkcast gr
    //   465: putfield zv : Lgr;
    //   468: aload_0
    //   469: ldc -688786999
    //   471: ldc -354682637
    //   473: ishl
    //   474: ldc -1907884032
    //   476: ixor
    //   477: ldc 'ﾣｱﾊｱｳﾂｱｲ6ﾧﾄｱﾃ'
    //   479: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   484: checkcast java/lang/StringBuilder
    //   487: goto -> 3
    //   490: swap
    //   491: ldc -812801534
    //   493: ldc -1585754655
    //   495: dup2
    //   496: ishr
    //   497: iadd
    //   498: iadd
    //   499: iconst_3
    //   500: ior
    //   501: ldc -2096094433
    //   503: iand
    //   504: dup2
    //   505: if_icmpge -> 450
    //   508: pop
    //   509: dup2
    //   510: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   515: dup
    //   516: ldc 49152
    //   518: iand
    //   519: bipush #14
    //   521: ishr
    //   522: swap
    //   523: iconst_2
    //   524: ishl
    //   525: ior
    //   526: sipush #240
    //   529: iadd
    //   530: dup
    //   531: ldc 63488
    //   533: iand
    //   534: bipush #11
    //   536: ishr
    //   537: swap
    //   538: iconst_5
    //   539: ishl
    //   540: ior
    //   541: dup
    //   542: ldc 65408
    //   544: iand
    //   545: bipush #7
    //   547: ishr
    //   548: swap
    //   549: bipush #9
    //   551: ishl
    //   552: ior
    //   553: bipush #50
    //   555: isub
    //   556: i2c
    //   557: dup
    //   558: dup2_x2
    //   559: pop2
    //   560: dup2_x2
    //   561: dup2_x1
    //   562: pop2
    //   563: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   568: pop
    //   569: ldc 903103279
    //   571: ldc -1175872052
    //   573: ishl
    //   574: iconst_1
    //   575: ior
    //   576: ldc -1857224275
    //   578: iand
    //   579: iadd
    //   580: swap
    //   581: goto -> 490
    //   584: pop2
    //   585: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   590: iconst_0
    //   591: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   596: checkcast gr
    //   599: putfield wy : Lgr;
    //   602: aload_0
    //   603: ldc 825632717
    //   605: ldc 34920595
    //   607: iand
    //   608: iconst_0
    //   609: ior
    //   610: ldc 1586133106
    //   612: iand
    //   613: ldc 'Õ·kÑk÷'
    //   615: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   620: checkcast java/lang/StringBuilder
    //   623: goto -> 976
    //   626: swap
    //   627: ldc -67304570
    //   629: ldc 295506054
    //   631: iushr
    //   632: bipush #17
    //   634: ior
    //   635: ldc -134217359
    //   637: iand
    //   638: dup2
    //   639: if_icmpge -> 584
    //   642: pop
    //   643: dup2
    //   644: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   649: dup
    //   650: ldc 65472
    //   652: iand
    //   653: bipush #6
    //   655: ishr
    //   656: swap
    //   657: bipush #10
    //   659: ishl
    //   660: ior
    //   661: sipush #128
    //   664: iadd
    //   665: dup
    //   666: ldc 32768
    //   668: iand
    //   669: bipush #15
    //   671: ishr
    //   672: swap
    //   673: iconst_1
    //   674: ishl
    //   675: ior
    //   676: dup
    //   677: ldc 65535
    //   679: iand
    //   680: iconst_0
    //   681: ishr
    //   682: swap
    //   683: bipush #16
    //   685: ishl
    //   686: ior
    //   687: dup
    //   688: ldc 57344
    //   690: iand
    //   691: bipush #13
    //   693: ishr
    //   694: swap
    //   695: iconst_3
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
    //   711: ldc 795327612
    //   713: ldc 769970092
    //   715: ldc 1997645056
    //   717: ishr
    //   718: ior
    //   719: ldc 803733501
    //   721: ixor
    //   722: iadd
    //   723: swap
    //   724: goto -> 626
    //   727: aload_0
    //   728: ldc 1021202415
    //   730: dup
    //   731: ishl
    //   732: iconst_0
    //   733: ior
    //   734: ldc -670551205
    //   736: iand
    //   737: ldc '︇﹔︭︢︳︩︵'
    //   739: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   744: checkcast java/lang/StringBuilder
    //   747: goto -> 292
    //   750: pop2
    //   751: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   756: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   761: checkcast java/util/HashSet
    //   764: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   769: checkcast pdf
    //   772: putfield tv : Lpdf;
    //   775: aload_0
    //   776: bipush #6
    //   778: anewarray qee
    //   781: dup
    //   782: iconst_0
    //   783: aload_0
    //   784: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   789: aastore
    //   790: dup
    //   791: iconst_1
    //   792: aload_0
    //   793: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   798: aastore
    //   799: dup
    //   800: iconst_2
    //   801: aload_0
    //   802: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   807: aastore
    //   808: dup
    //   809: iconst_3
    //   810: aload_0
    //   811: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   816: aastore
    //   817: dup
    //   818: iconst_4
    //   819: aload_0
    //   820: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   825: aastore
    //   826: dup
    //   827: iconst_5
    //   828: aload_0
    //   829: <illegal opcode> JNT : (Ljava/lang/Object;)Lpdf;
    //   834: aastore
    //   835: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   840: return
    //   841: pop2
    //   842: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   847: iconst_1
    //   848: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   853: checkcast gr
    //   856: putfield rq : Lgr;
    //   859: aload_0
    //   860: ldc_w -296250743
    //   863: ldc_w -165341436
    //   866: ior
    //   867: iconst_0
    //   868: ior
    //   869: ldc_w 8937538
    //   872: iand
    //   873: ldc_w 'JhWY[hi'
    //   876: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   881: checkcast java/lang/StringBuilder
    //   884: goto -> 490
    //   887: swap
    //   888: ldc_w -1126335627
    //   891: ldc_w -1736552026
    //   894: iadd
    //   895: iconst_0
    //   896: ior
    //   897: ldc_w 33824783
    //   900: iand
    //   901: dup2
    //   902: if_icmpge -> 247
    //   905: pop
    //   906: dup2
    //   907: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   912: dup
    //   913: ldc_w 65534
    //   916: iand
    //   917: iconst_1
    //   918: ishr
    //   919: swap
    //   920: bipush #15
    //   922: ishl
    //   923: ior
    //   924: dup
    //   925: ldc 63488
    //   927: iand
    //   928: bipush #11
    //   930: ishr
    //   931: swap
    //   932: iconst_5
    //   933: ishl
    //   934: ior
    //   935: sipush #146
    //   938: isub
    //   939: bipush #33
    //   941: ixor
    //   942: bipush #50
    //   944: iadd
    //   945: i2c
    //   946: dup
    //   947: dup2_x2
    //   948: pop2
    //   949: dup2_x2
    //   950: dup2_x1
    //   951: pop2
    //   952: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   957: pop
    //   958: ldc_w -822734037
    //   961: ldc_w -248517717
    //   964: isub
    //   965: iconst_1
    //   966: ior
    //   967: ldc_w 33622053
    //   970: iand
    //   971: iadd
    //   972: swap
    //   973: goto -> 887
    //   976: swap
    //   977: ldc_w -590292251
    //   980: dup
    //   981: dup
    //   982: iadd
    //   983: iadd
    //   984: ldc_w -1770876738
    //   987: ixor
    //   988: dup2
    //   989: if_icmpge -> 841
    //   992: pop
    //   993: dup2
    //   994: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   999: bipush #11
    //   1001: ixor
    //   1002: dup
    //   1003: ldc 65520
    //   1005: iand
    //   1006: iconst_4
    //   1007: ishr
    //   1008: swap
    //   1009: bipush #12
    //   1011: ishl
    //   1012: ior
    //   1013: dup
    //   1014: ldc 57344
    //   1016: iand
    //   1017: bipush #13
    //   1019: ishr
    //   1020: swap
    //   1021: iconst_3
    //   1022: ishl
    //   1023: ior
    //   1024: sipush #175
    //   1027: ixor
    //   1028: bipush #127
    //   1030: isub
    //   1031: i2c
    //   1032: dup
    //   1033: dup2_x2
    //   1034: pop2
    //   1035: dup2_x2
    //   1036: dup2_x1
    //   1037: pop2
    //   1038: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1043: pop
    //   1044: ldc_w 781974294
    //   1047: ldc_w 125875852
    //   1050: ior
    //   1051: ldc_w 798752671
    //   1054: ixor
    //   1055: iadd
    //   1056: swap
    //   1057: goto -> 976
    //   1060: pop2
    //   1061: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1066: iconst_m1
    //   1067: <illegal opcode> JNT : ()Lyb;
    //   1072: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   1075: aload_0
    //   1076: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1081: checkcast java/util/concurrent/ConcurrentHashMap
    //   1084: putfield wa : Ljava/util/Map;
    //   1087: aload_0
    //   1088: ldc_w -1186020901
    //   1091: ldc_w -1240170372
    //   1094: ldc_w 127641095
    //   1097: imul
    //   1098: imul
    //   1099: iconst_0
    //   1100: ior
    //   1101: ldc_w 272702736
    //   1104: iand
    //   1105: ldc_w ' 䀊』瀏䀊』ဆ 䀊䀊倊'
    //   1108: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1113: checkcast java/lang/StringBuilder
    //   1116: goto -> 887
  }
  
  public void mg() {
    // Byte code:
    //   0: goto -> 122
    //   3: ldc_w 551831917
    //   6: dup
    //   7: ldc_w -1492334560
    //   10: ior
    //   11: isub
    //   12: ldc_w 1624644856
    //   15: ixor
    //   16: istore_2
    //   17: goto -> 180
    //   20: goto -> 79
    //   23: aload_0
    //   24: aload_0
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;J)V
    //   45: goto -> 48
    //   48: ldc_w 1226205348
    //   51: ldc_w -1339284724
    //   54: ldc_w 2019452923
    //   57: iand
    //   58: ishl
    //   59: ldc_w 1238636918
    //   62: ior
    //   63: ldc_w 1775730047
    //   66: iand
    //   67: istore_2
    //   68: goto -> 180
    //   71: aload_0
    //   72: iconst_0
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   78: return
    //   79: ldc_w -1915096906
    //   82: ldc_w -847358057
    //   85: dup
    //   86: ior
    //   87: ixor
    //   88: ldc_w -1873655209
    //   91: ior
    //   92: ldc_w -52540841
    //   95: iand
    //   96: istore_2
    //   97: goto -> 180
    //   100: astore_1
    //   101: aload_0
    //   102: iconst_0
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   108: return
    //   109: aload_0
    //   110: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   115: aload_0
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   121: return
    //   122: ldc_w 715096099
    //   125: istore_2
    //   126: goto -> 129
    //   129: aload_0
    //   130: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   140: ifnull -> 160
    //   143: aload_0
    //   144: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   149: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   154: ifnonnull -> 3
    //   157: goto -> 160
    //   160: ldc_w -1165502464
    //   163: ldc_w 1665803549
    //   166: swap
    //   167: ixor
    //   168: ldc_w 280363248
    //   171: ior
    //   172: ldc_w 2125906682
    //   175: iand
    //   176: istore_2
    //   177: goto -> 180
    //   180: iload_2
    //   181: ldc_w 228736616
    //   184: ixor
    //   185: ldc_w 999670040
    //   188: ixor
    //   189: ldc_w 1274004564
    //   192: ixor
    //   193: ldc_w 1138834203
    //   196: iadd
    //   197: ldc_w 56586436
    //   200: ixor
    //   201: ldc_w 496362560
    //   204: ixor
    //   205: lookupswitch default -> 71, -1223657869 -> 23, -299550710 -> 109, 1764218345 -> 20, 2006622835 -> 71
    // Exception table:
    //   from	to	target	type
    //   3	48	100	java/lang/NumberFormatException
  }
  
  public void q() {
    // Byte code:
    //   0: goto -> 28
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   14: aload_0
    //   15: aconst_null
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/Map;)V
    //   21: aload_0
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   27: return
    //   28: goto -> 3
  }
  
  @bd
  public void jlm(wy paramwy) {
    // Byte code:
    //   0: goto -> 387
    //   3: iload #5
    //   5: iload #4
    //   7: if_icmpgt -> 369
    //   10: iload #5
    //   12: ineg
    //   13: iload_2
    //   14: iadd
    //   15: istore #6
    //   17: goto -> 408
    //   20: iload #7
    //   22: ldc_w 684344927
    //   25: isub
    //   26: ldc_w 1553142691
    //   29: iadd
    //   30: ldc_w 521074600
    //   33: isub
    //   34: ldc_w 1758520471
    //   37: isub
    //   38: ldc_w 1980504833
    //   41: ixor
    //   42: ldc_w 380628542
    //   45: ixor
    //   46: lookupswitch default -> 3, 45025503 -> 407, 324658522 -> 3
    //   72: return
    //   73: iinc #5, 1
    //   76: goto -> 485
    //   79: iload #7
    //   81: ldc_w 176785242
    //   84: isub
    //   85: ldc_w 450617490
    //   88: isub
    //   89: ldc_w 1868175629
    //   92: ixor
    //   93: ldc_w 465743647
    //   96: iadd
    //   97: ldc_w 701586868
    //   100: isub
    //   101: ldc_w 555176949
    //   104: iadd
    //   105: lookupswitch default -> 148, -1138226383 -> 73, 324042718 -> 395, 1522752155 -> 148, 1910862688 -> 316
    //   148: iload #6
    //   150: iload #5
    //   152: iload_2
    //   153: iadd
    //   154: if_icmpgt -> 349
    //   157: aload_0
    //   158: iload #6
    //   160: iload_3
    //   161: iload #5
    //   163: iadd
    //   164: iload #4
    //   166: isub
    //   167: aload_1
    //   168: <illegal opcode> JNT : (Ljava/lang/Object;IILjava/lang/Object;)V
    //   173: iinc #6, 1
    //   176: goto -> 408
    //   179: aload_0
    //   180: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   185: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   190: ifnull -> 225
    //   193: aload_0
    //   194: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   199: ifnonnull -> 502
    //   202: goto -> 225
    //   205: ldc_w 737125582
    //   208: ldc_w 1034576867
    //   211: ior
    //   212: ldc_w -385211328
    //   215: ior
    //   216: ldc_w -340071208
    //   219: iand
    //   220: istore #7
    //   222: goto -> 79
    //   225: ldc_w 363971258
    //   228: dup
    //   229: ior
    //   230: ldc_w 1040595301
    //   233: ior
    //   234: ldc_w -10600585
    //   237: iand
    //   238: istore #7
    //   240: goto -> 263
    //   243: ldc_w 608961413
    //   246: ldc_w -1713176095
    //   249: ishl
    //   250: ldc_w 384580849
    //   253: ior
    //   254: ldc_w 1475116797
    //   257: iand
    //   258: istore #7
    //   260: goto -> 79
    //   263: iload #7
    //   265: ldc_w 55091107
    //   268: isub
    //   269: ldc_w 358183395
    //   272: isub
    //   273: ldc_w 1047809136
    //   276: isub
    //   277: ldc_w 4262916
    //   280: iadd
    //   281: ldc_w 1809405182
    //   284: ixor
    //   285: ldc_w 1717637759
    //   288: isub
    //   289: lookupswitch default -> 72, 490253052 -> 72, 1882852689 -> 422
    //   316: iload #6
    //   318: iload #5
    //   320: iload_2
    //   321: iadd
    //   322: if_icmpge -> 205
    //   325: aload_0
    //   326: iload #6
    //   328: iload_3
    //   329: iload #5
    //   331: isub
    //   332: iload #4
    //   334: iadd
    //   335: iconst_1
    //   336: iadd
    //   337: aload_1
    //   338: <illegal opcode> JNT : (Ljava/lang/Object;IILjava/lang/Object;)V
    //   343: iinc #6, 1
    //   346: goto -> 243
    //   349: ldc_w 1481356683
    //   352: ldc_w -982849707
    //   355: iand
    //   356: ldc_w -1803482530
    //   359: ior
    //   360: ldc_w -1635570849
    //   363: iand
    //   364: istore #7
    //   366: goto -> 79
    //   369: ldc_w -244861761
    //   372: dup
    //   373: iand
    //   374: ldc_w 103024713
    //   377: ior
    //   378: ldc_w -1229697061
    //   381: iand
    //   382: istore #7
    //   384: goto -> 20
    //   387: ldc_w -987492546
    //   390: istore #7
    //   392: goto -> 179
    //   395: iload #5
    //   397: ineg
    //   398: iconst_1
    //   399: iadd
    //   400: iload_2
    //   401: iadd
    //   402: istore #6
    //   404: goto -> 243
    //   407: return
    //   408: ldc_w -2123829387
    //   411: dup
    //   412: ishl
    //   413: ldc_w -1595534302
    //   416: ixor
    //   417: istore #7
    //   419: goto -> 79
    //   422: aload_0
    //   423: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   428: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   433: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   438: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   443: istore_2
    //   444: aload_0
    //   445: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   450: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   455: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   460: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   465: istore_3
    //   466: aload_0
    //   467: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   472: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   477: istore #4
    //   479: iconst_0
    //   480: istore #5
    //   482: goto -> 485
    //   485: ldc_w 1320470883
    //   488: ldc_w -2125513527
    //   491: swap
    //   492: ishr
    //   493: ldc_w 943257849
    //   496: ixor
    //   497: istore #7
    //   499: goto -> 20
    //   502: ldc_w 2043451021
    //   505: ldc_w 814597196
    //   508: iadd
    //   509: ldc_w 336956704
    //   512: ior
    //   513: ldc_w 1438104868
    //   516: iand
    //   517: istore #7
    //   519: goto -> 263
  }
  
  public void ir(int paramInt1, int paramInt2, wy paramwy) {
    // Byte code:
    //   0: goto -> 181
    //   3: aload #9
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   10: astore #11
    //   12: aload #11
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   19: aload #11
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   26: aload #11
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   33: sipush #150
    //   36: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   41: checkcast pw
    //   44: astore #12
    //   46: aload #8
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   53: checkcast java/util/Set
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   61: astore #13
    //   63: goto -> 100
    //   66: ldc_w 1066107875
    //   69: ldc_w 1790170607
    //   72: ldc_w 1048185209
    //   75: imul
    //   76: iadd
    //   77: ldc_w -899216740
    //   80: ixor
    //   81: istore #16
    //   83: goto -> 361
    //   86: ldc_w -918523861
    //   89: dup
    //   90: ixor
    //   91: ldc_w 1449680262
    //   94: ixor
    //   95: istore #16
    //   97: goto -> 630
    //   100: ldc_w -505754724
    //   103: ldc_w -40496944
    //   106: dup2
    //   107: imul
    //   108: ior
    //   109: iadd
    //   110: ldc_w -1087786448
    //   113: ixor
    //   114: istore #16
    //   116: goto -> 361
    //   119: goto -> 86
    //   122: aload #7
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   129: ifeq -> 180
    //   132: aload #7
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   139: checkcast java/util/Map$Entry
    //   142: astore #8
    //   144: aload #8
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   151: checkcast td
    //   154: astore #9
    //   156: iconst_0
    //   157: istore #10
    //   159: aload_0
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;)Lpdf;
    //   165: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   175: astore #11
    //   177: goto -> 86
    //   180: return
    //   181: ldc_w 1788508959
    //   184: istore #16
    //   186: goto -> 213
    //   189: iload #10
    //   191: ifne -> 341
    //   194: goto -> 122
    //   197: ldc_w 503265903
    //   200: ldc_w 917973704
    //   203: ishl
    //   204: ldc_w -1022614060
    //   207: ixor
    //   208: istore #16
    //   210: goto -> 630
    //   213: iload_1
    //   214: iload_2
    //   215: <illegal opcode> JNT : (II)J
    //   220: lstore #4
    //   222: aload_0
    //   223: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   228: lload #4
    //   230: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   235: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   240: ifeq -> 180
    //   243: aload_0
    //   244: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   249: lload #4
    //   251: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   256: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   261: checkcast java/util/Map
    //   264: astore #6
    //   266: aload #6
    //   268: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   273: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   278: astore #7
    //   280: goto -> 122
    //   283: goto -> 100
    //   286: aload #11
    //   288: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   293: ifeq -> 197
    //   296: aload #11
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   303: checkcast dv
    //   306: astore #12
    //   308: aload #9
    //   310: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   320: aload #12
    //   322: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   327: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   332: if_icmpne -> 119
    //   335: iconst_1
    //   336: istore #10
    //   338: goto -> 197
    //   341: ldc_w 886552994
    //   344: ldc_w -741628771
    //   347: imul
    //   348: ldc_w -1332441979
    //   351: ior
    //   352: ldc_w -220881171
    //   355: iand
    //   356: istore #16
    //   358: goto -> 630
    //   361: iload #16
    //   363: ldc_w 268381224
    //   366: ixor
    //   367: ldc_w 1910207629
    //   370: iadd
    //   371: ldc_w 1890177865
    //   374: isub
    //   375: ldc_w 537607978
    //   378: iadd
    //   379: ldc_w 331012168
    //   382: ixor
    //   383: ldc_w 1258907136
    //   386: isub
    //   387: lookupswitch default -> 692, -603098988 -> 692, 384976554 -> 412
    //   412: aload #13
    //   414: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   419: ifeq -> 66
    //   422: aload #13
    //   424: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   429: checkcast net/minecraft/class_243
    //   432: astore #14
    //   434: aload_3
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   440: aload #14
    //   442: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   447: aload #14
    //   449: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   454: aload #14
    //   456: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   461: aload #14
    //   463: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   468: dconst_1
    //   469: dadd
    //   470: aload #14
    //   472: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   477: dconst_1
    //   478: dadd
    //   479: aload #14
    //   481: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   486: dconst_1
    //   487: dadd
    //   488: aload #12
    //   490: aload #12
    //   492: <illegal opcode> JNT : ()Ltt;
    //   497: iconst_0
    //   498: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   503: aload_0
    //   504: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   509: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   514: ifeq -> 283
    //   517: aload #11
    //   519: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   524: aload #11
    //   526: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   531: aload #11
    //   533: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   538: sipush #255
    //   541: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   546: checkcast pw
    //   549: astore #15
    //   551: aload_3
    //   552: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   557: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   562: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   567: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   572: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   577: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   582: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   587: aload #14
    //   589: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   594: ldc2_w 0.5
    //   597: dadd
    //   598: aload #14
    //   600: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   605: ldc2_w 0.5
    //   608: dadd
    //   609: aload #14
    //   611: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   616: ldc2_w 0.5
    //   619: dadd
    //   620: aload #15
    //   622: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;)V
    //   627: goto -> 283
    //   630: iload #16
    //   632: ldc_w 1896233624
    //   635: iadd
    //   636: ldc_w 284860818
    //   639: ixor
    //   640: ldc_w 1625501844
    //   643: ixor
    //   644: ldc_w 1500201419
    //   647: iadd
    //   648: ldc_w 517616803
    //   651: ixor
    //   652: ldc_w 1126792763
    //   655: iadd
    //   656: lookupswitch default -> 3, -1218565432 -> 3, 1365376123 -> 286, 1802756305 -> 189
    //   692: goto -> 122
  }
  
  @bd
  public void sdw(sgr paramsgr) {
    // Byte code:
    //   0: goto -> 17
    //   3: ldc_w -371312111
    //   6: dup
    //   7: iushr
    //   8: ldc_w -339926005
    //   11: ixor
    //   12: istore #7
    //   14: goto -> 201
    //   17: ldc_w -463860941
    //   20: istore #7
    //   22: goto -> 170
    //   25: aload_1
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   36: checkcast net/minecraft/class_1923
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   44: lstore_2
    //   45: aload_0
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   51: lload_2
    //   52: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   62: ifeq -> 169
    //   65: aload_1
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_243;
    //   76: astore #4
    //   78: aload_0
    //   79: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   84: lload_2
    //   85: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   95: checkcast java/util/Map
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Collection;
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   108: astore #5
    //   110: goto -> 134
    //   113: ldc_w -782477170
    //   116: ldc_w -756779725
    //   119: ior
    //   120: ldc_w 1678968328
    //   123: ior
    //   124: ldc_w 1958676056
    //   127: iand
    //   128: istore #7
    //   130: goto -> 201
    //   133: return
    //   134: aload #5
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   141: ifeq -> 169
    //   144: aload #5
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   151: checkcast java/util/Set
    //   154: astore #6
    //   156: aload #6
    //   158: aload #4
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   165: pop
    //   166: goto -> 134
    //   169: return
    //   170: aload_0
    //   171: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   176: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   181: ifeq -> 113
    //   184: aload_1
    //   185: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   190: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   195: ifeq -> 3
    //   198: goto -> 113
    //   201: iload #7
    //   203: ldc_w 1531933200
    //   206: iadd
    //   207: ldc_w 1263661575
    //   210: isub
    //   211: ldc_w 966686171
    //   214: iadd
    //   215: ldc_w 1947039068
    //   218: iadd
    //   219: ldc_w 2029951162
    //   222: isub
    //   223: ldc_w 1610355824
    //   226: ixor
    //   227: lookupswitch default -> 25, -426390290 -> 133, 1871984410 -> 25
  }
  
  public void tk() {
    // Byte code:
    //   0: goto -> 62
    //   3: return
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   10: ifeq -> 133
    //   13: aload_1
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   19: checkcast net/minecraft/class_2818
    //   22: astore_2
    //   23: aload_0
    //   24: aload_2
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   30: goto -> 120
    //   33: <illegal opcode> JNT : ()Ljava/util/List;
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   43: astore_1
    //   44: goto -> 120
    //   47: aload_0
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   58: ifnonnull -> 33
    //   61: return
    //   62: ldc_w 482401732
    //   65: istore_3
    //   66: goto -> 47
    //   69: iload_3
    //   70: ldc_w 1653774532
    //   73: ixor
    //   74: ldc_w 128956758
    //   77: iadd
    //   78: ldc_w 764261907
    //   81: iadd
    //   82: ldc_w 433036742
    //   85: iadd
    //   86: ldc_w 692791110
    //   89: isub
    //   90: ldc_w 1074690337
    //   93: ixor
    //   94: lookupswitch default -> 4, -1302474264 -> 3, 1429838731 -> 4
    //   120: ldc_w -260335340
    //   123: dup
    //   124: imul
    //   125: ldc_w 2032635285
    //   128: ixor
    //   129: istore_3
    //   130: goto -> 69
    //   133: ldc_w -1763998129
    //   136: ldc_w 1386554382
    //   139: ixor
    //   140: ldc_w 771971108
    //   143: ior
    //   144: ldc_w -1350346058
    //   147: iand
    //   148: istore_3
    //   149: goto -> 69
  }
  
  public void vku() {
    // Byte code:
    //   0: goto -> 60
    //   3: return
    //   4: aload_0
    //   5: <illegal opcode> JNT : ()Ljava/util/Map;
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/Map;)V
    //   15: aload_0
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   26: aload_0
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   37: ifnull -> 3
    //   40: aload_0
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   46: lconst_0
    //   47: lcmp
    //   48: ifeq -> 3
    //   51: aload_0
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   57: goto -> 3
    //   60: goto -> 4
  }
  
  @bd
  public void gfr(rz paramrz) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   17: aload_1
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   28: aload_1
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;II)Lnet/minecraft/class_2818;
    //   44: astore_2
    //   45: aload_0
    //   46: aload_2
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   52: return
  }
  
  public void rqb(class_2791 paramclass_2791) {
    // Byte code:
    //   0: goto -> 566
    //   3: aload #14
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   10: ifeq -> 546
    //   13: aload #14
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   20: checkcast td
    //   23: astore #15
    //   25: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   30: checkcast java/util/HashSet
    //   33: astore #16
    //   35: aload #10
    //   37: lload #11
    //   39: aload #15
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   46: aload #15
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;JII)V
    //   58: aload #15
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6017;
    //   65: aload #10
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   72: istore #17
    //   74: iconst_0
    //   75: istore #18
    //   77: goto -> 469
    //   80: iload #24
    //   82: ldc_w 1650895700
    //   85: isub
    //   86: ldc_w 1076839665
    //   89: iadd
    //   90: ldc_w 1640801974
    //   93: ixor
    //   94: ldc_w 2072039225
    //   97: isub
    //   98: ldc_w 320291309
    //   101: isub
    //   102: ldc_w 1219413482
    //   105: ixor
    //   106: lookupswitch default -> 412, -97434724 -> 878, 86357253 -> 412
    //   132: iload #18
    //   134: iload #17
    //   136: if_icmpge -> 574
    //   139: aload #15
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   146: fconst_1
    //   147: fcmpl
    //   148: ifeq -> 485
    //   151: aload #10
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   158: fconst_1
    //   159: aload #15
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   166: fdiv
    //   167: fcmpl
    //   168: iflt -> 485
    //   171: goto -> 306
    //   174: ldc_w 229077069
    //   177: ldc_w 1874819997
    //   180: swap
    //   181: imul
    //   182: ldc_w -903874776
    //   185: ixor
    //   186: istore #24
    //   188: goto -> 358
    //   191: aload #10
    //   193: bipush #16
    //   195: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   200: iload #8
    //   202: iadd
    //   203: istore #19
    //   205: aload #10
    //   207: bipush #16
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   214: iload #9
    //   216: iadd
    //   217: istore #20
    //   219: aload #15
    //   221: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6122;
    //   226: aload #10
    //   228: aload #15
    //   230: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_5868;
    //   235: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)I
    //   240: istore #21
    //   242: iload #19
    //   244: iload #21
    //   246: iload #20
    //   248: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   253: checkcast net/minecraft/class_2338
    //   256: astore #22
    //   258: aload_1
    //   259: iload #19
    //   261: iload #21
    //   263: iload #20
    //   265: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_6880;
    //   270: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Optional;
    //   275: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   280: checkcast net/minecraft/class_5321
    //   283: astore #23
    //   285: aload_0
    //   286: aload #23
    //   288: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   293: aload #15
    //   295: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   300: ifne -> 449
    //   303: goto -> 306
    //   306: iinc #18, 1
    //   309: goto -> 469
    //   312: ldc_w -1146608919
    //   315: ldc_w 956887266
    //   318: isub
    //   319: ldc_w 1818265162
    //   322: ior
    //   323: ldc_w -59928881
    //   326: iand
    //   327: istore #24
    //   329: goto -> 767
    //   332: return
    //   333: aload #16
    //   335: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   340: ifne -> 505
    //   343: aload #13
    //   345: aload #15
    //   347: aload #16
    //   349: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   354: pop
    //   355: goto -> 505
    //   358: iload #24
    //   360: ldc_w 245094350
    //   363: ixor
    //   364: ldc_w 2025890840
    //   367: iadd
    //   368: ldc_w 908376782
    //   371: isub
    //   372: ldc_w 302519060
    //   375: iadd
    //   376: ldc_w 1853150790
    //   379: iadd
    //   380: ldc_w 1414970521
    //   383: iadd
    //   384: lookupswitch default -> 621, 967255619 -> 332, 1392741916 -> 621
    //   412: aload #16
    //   414: aload_0
    //   415: aload #5
    //   417: aload #10
    //   419: aload #22
    //   421: aload #15
    //   423: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   428: aload #15
    //   430: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IF)Ljava/util/ArrayList;
    //   440: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   445: pop
    //   446: goto -> 306
    //   449: ldc_w 1977630482
    //   452: ldc_w -698740689
    //   455: iadd
    //   456: ldc_w 1126339980
    //   459: ior
    //   460: ldc_w 1408735119
    //   463: iand
    //   464: istore #24
    //   466: goto -> 80
    //   469: ldc_w -1848189714
    //   472: ldc_w 1634809972
    //   475: ishl
    //   476: ldc_w -197751564
    //   479: ixor
    //   480: istore #24
    //   482: goto -> 918
    //   485: ldc_w 772104017
    //   488: ldc_w 1970601903
    //   491: iadd
    //   492: ldc_w -48552762
    //   495: ior
    //   496: ldc_w -44356393
    //   499: iand
    //   500: istore #24
    //   502: goto -> 918
    //   505: ldc_w 1426354482
    //   508: ldc_w -1774884559
    //   511: ior
    //   512: ldc_w -1882553712
    //   515: ior
    //   516: ldc_w -1345681698
    //   519: iand
    //   520: istore #24
    //   522: goto -> 918
    //   525: aload_0
    //   526: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   531: lload_3
    //   532: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   537: aload #13
    //   539: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   544: pop
    //   545: return
    //   546: ldc_w -119791499
    //   549: ldc_w 1519134522
    //   552: ldc_w -270745878
    //   555: ior
    //   556: iadd
    //   557: ldc_w -805191550
    //   560: ixor
    //   561: istore #24
    //   563: goto -> 767
    //   566: ldc_w -1406229686
    //   569: istore #24
    //   571: goto -> 595
    //   574: ldc_w -2108791783
    //   577: ldc_w -1620366980
    //   580: swap
    //   581: ishl
    //   582: ldc_w 120113142
    //   585: ior
    //   586: ldc_w -1746343937
    //   589: iand
    //   590: istore #24
    //   592: goto -> 918
    //   595: aload_0
    //   596: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   601: ifnonnull -> 820
    //   604: return
    //   605: ldc_w -665673997
    //   608: ldc_w -473735805
    //   611: iushr
    //   612: ldc_w -80946984
    //   615: ixor
    //   616: istore #24
    //   618: goto -> 80
    //   621: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   626: checkcast java/util/HashSet
    //   629: astore #6
    //   631: aload_2
    //   632: iconst_1
    //   633: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/util/stream/Stream;
    //   638: aload #5
    //   640: aload #6
    //   642: <illegal opcode> accept : (Lnet/minecraft/class_638;Ljava/util/Set;)Ljava/util/function/Consumer;
    //   647: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   652: aload #6
    //   654: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   659: aload_0
    //   660: <illegal opcode> apply : (Ltlk;)Ljava/util/function/Function;
    //   665: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   670: <illegal opcode> JNT : ()Ljava/util/stream/Collector;
    //   675: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   680: checkcast java/util/Set
    //   683: astore #7
    //   685: aload_2
    //   686: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   691: iconst_4
    //   692: ishl
    //   693: istore #8
    //   695: aload_2
    //   696: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   701: iconst_4
    //   702: ishl
    //   703: istore #9
    //   705: <illegal opcode> JNT : ()Lnet/minecraft/class_2919$class_6675;
    //   710: lconst_0
    //   711: <illegal opcode> JNT : (Ljava/lang/Object;J)Lnet/minecraft/class_5819;
    //   716: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   721: checkcast net/minecraft/class_2919
    //   724: astore #10
    //   726: aload #10
    //   728: aload_0
    //   729: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   734: iload #8
    //   736: iload #9
    //   738: <illegal opcode> JNT : (Ljava/lang/Object;JII)J
    //   743: lstore #11
    //   745: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   750: checkcast java/util/HashMap
    //   753: astore #13
    //   755: aload #7
    //   757: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   762: astore #14
    //   764: goto -> 312
    //   767: iload #24
    //   769: ldc_w 679322912
    //   772: iadd
    //   773: ldc_w 2142205391
    //   776: ixor
    //   777: ldc_w 1940294631
    //   780: isub
    //   781: ldc_w 89943682
    //   784: ixor
    //   785: ldc_w 2104045881
    //   788: isub
    //   789: ldc_w 800420559
    //   792: isub
    //   793: lookupswitch default -> 525, 311469393 -> 525, 1168316467 -> 3
    //   820: aload_1
    //   821: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   826: astore_2
    //   827: aload_2
    //   828: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   833: lstore_3
    //   834: aload_0
    //   835: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   840: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   845: astore #5
    //   847: aload_0
    //   848: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   853: lload_3
    //   854: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   859: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   864: ifne -> 988
    //   867: aload #5
    //   869: ifnonnull -> 174
    //   872: goto -> 988
    //   875: goto -> 312
    //   878: aload #15
    //   880: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   885: ifeq -> 605
    //   888: aload #16
    //   890: aload_0
    //   891: aload #5
    //   893: aload #10
    //   895: aload #22
    //   897: aload #15
    //   899: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   904: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)Ljava/util/ArrayList;
    //   909: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   914: pop
    //   915: goto -> 306
    //   918: iload #24
    //   920: ldc_w 553060784
    //   923: ixor
    //   924: ldc_w 268362645
    //   927: isub
    //   928: ldc_w 27143418
    //   931: ixor
    //   932: ldc_w 118642349
    //   935: ixor
    //   936: ldc_w 1379797275
    //   939: iadd
    //   940: ldc_w 1855701324
    //   943: iadd
    //   944: lookupswitch default -> 875, -1946483171 -> 191, -846682529 -> 132, 1519167553 -> 875, 1648778061 -> 333
    //   988: ldc_w 1082068194
    //   991: ldc_w -1614297742
    //   994: ishr
    //   995: ldc_w 749490391
    //   998: ixor
    //   999: istore #24
    //   1001: goto -> 358
  }
  
  public List vh(class_5321 paramclass_5321) {
    // Byte code:
    //   0: goto -> 64
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   9: aload_1
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   15: ifeq -> 34
    //   18: aload_0
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   24: aload_1
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   30: checkcast java/util/List
    //   33: areturn
    //   34: aload_0
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Collection;
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Optional;
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   60: checkcast java/util/List
    //   63: areturn
    //   64: goto -> 3
  }
  
  public ArrayList uf(class_638 paramclass_638, class_2919 paramclass_2919, class_2338 paramclass_2338, int paramInt, float paramFloat) {
    // Byte code:
    //   0: goto -> 78
    //   3: iload #28
    //   5: ldc_w 1012691690
    //   8: iadd
    //   9: ldc_w 514645950
    //   12: iadd
    //   13: ldc_w 802086738
    //   16: ixor
    //   17: ldc_w 710278357
    //   20: ixor
    //   21: ldc_w 462766513
    //   24: ixor
    //   25: ldc_w 1770693632
    //   28: ixor
    //   29: lookupswitch default -> 167, 363917321 -> 167, 1188557924 -> 222
    //   56: ldc_w -2132428979
    //   59: dup
    //   60: ldc_w 1283704144
    //   63: ixor
    //   64: iand
    //   65: ldc_w -704000086
    //   68: ior
    //   69: ldc_w -547627094
    //   72: iand
    //   73: istore #28
    //   75: goto -> 3
    //   78: ldc_w 587398068
    //   81: istore #28
    //   83: goto -> 231
    //   86: ldc_w -1811581133
    //   89: ldc_w -1552634461
    //   92: ishr
    //   93: ldc_w -1195409955
    //   96: ixor
    //   97: istore #28
    //   99: goto -> 504
    //   102: iload #27
    //   104: iload #23
    //   106: iload #24
    //   108: iadd
    //   109: if_icmpgt -> 184
    //   112: iload #22
    //   114: aload_1
    //   115: <illegal opcode> JNT : ()Lnet/minecraft/class_2902$class_2903;
    //   120: iload #26
    //   122: iload #27
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;II)I
    //   129: if_icmpgt -> 86
    //   132: aload_0
    //   133: aload_1
    //   134: aload_2
    //   135: iload #4
    //   137: dload #9
    //   139: dload #11
    //   141: dload #13
    //   143: dload #15
    //   145: dload #17
    //   147: dload #19
    //   149: iload #21
    //   151: iload #22
    //   153: iload #23
    //   155: iload #24
    //   157: iload #25
    //   159: fload #5
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IDDDDDDIIIIIF)Ljava/util/ArrayList;
    //   166: areturn
    //   167: iload #26
    //   169: iload #21
    //   171: iload #24
    //   173: iadd
    //   174: if_icmpgt -> 56
    //   177: iload #23
    //   179: istore #27
    //   181: goto -> 202
    //   184: ldc_w -645973382
    //   187: dup
    //   188: imul
    //   189: ldc_w 14207433
    //   192: ior
    //   193: ldc_w -2133263909
    //   196: iand
    //   197: istore #28
    //   199: goto -> 504
    //   202: ldc_w 2101665513
    //   205: ldc_w -460355774
    //   208: ixor
    //   209: ldc_w 1629518374
    //   212: ior
    //   213: ldc_w -403375570
    //   216: iand
    //   217: istore #28
    //   219: goto -> 504
    //   222: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   227: checkcast java/util/ArrayList
    //   230: areturn
    //   231: aload_2
    //   232: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   237: ldc_w 3.1415927
    //   240: fmul
    //   241: fstore #6
    //   243: iload #4
    //   245: i2f
    //   246: ldc_w 8.0
    //   249: fdiv
    //   250: fstore #7
    //   252: iload #4
    //   254: i2f
    //   255: ldc_w 16.0
    //   258: fdiv
    //   259: fconst_2
    //   260: fmul
    //   261: fconst_1
    //   262: fadd
    //   263: fconst_2
    //   264: fdiv
    //   265: <illegal opcode> JNT : (F)I
    //   270: istore #8
    //   272: aload_3
    //   273: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   278: i2d
    //   279: fload #6
    //   281: f2d
    //   282: <illegal opcode> JNT : (D)D
    //   287: fload #7
    //   289: f2d
    //   290: dmul
    //   291: dadd
    //   292: dstore #9
    //   294: aload_3
    //   295: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   300: i2d
    //   301: fload #6
    //   303: f2d
    //   304: <illegal opcode> JNT : (D)D
    //   309: fload #7
    //   311: f2d
    //   312: dmul
    //   313: dsub
    //   314: dstore #11
    //   316: aload_3
    //   317: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   322: i2d
    //   323: fload #6
    //   325: f2d
    //   326: <illegal opcode> JNT : (D)D
    //   331: fload #7
    //   333: f2d
    //   334: dmul
    //   335: dadd
    //   336: dstore #13
    //   338: aload_3
    //   339: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   344: i2d
    //   345: fload #6
    //   347: f2d
    //   348: <illegal opcode> JNT : (D)D
    //   353: fload #7
    //   355: f2d
    //   356: dmul
    //   357: dsub
    //   358: dstore #15
    //   360: aload_3
    //   361: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   366: aload_2
    //   367: iconst_3
    //   368: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   373: iadd
    //   374: iconst_2
    //   375: isub
    //   376: i2d
    //   377: dstore #17
    //   379: aload_3
    //   380: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   385: aload_2
    //   386: iconst_3
    //   387: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   392: iadd
    //   393: iconst_2
    //   394: isub
    //   395: i2d
    //   396: dstore #19
    //   398: aload_3
    //   399: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   404: fload #7
    //   406: <illegal opcode> JNT : (F)I
    //   411: isub
    //   412: iload #8
    //   414: isub
    //   415: istore #21
    //   417: aload_3
    //   418: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   423: iconst_2
    //   424: isub
    //   425: iload #8
    //   427: isub
    //   428: istore #22
    //   430: aload_3
    //   431: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   436: fload #7
    //   438: <illegal opcode> JNT : (F)I
    //   443: isub
    //   444: iload #8
    //   446: isub
    //   447: istore #23
    //   449: iconst_2
    //   450: fload #7
    //   452: <illegal opcode> JNT : (F)I
    //   457: iload #8
    //   459: iadd
    //   460: imul
    //   461: istore #24
    //   463: iconst_2
    //   464: iconst_2
    //   465: iload #8
    //   467: iadd
    //   468: imul
    //   469: istore #25
    //   471: iload #21
    //   473: istore #26
    //   475: goto -> 478
    //   478: ldc_w 177074392
    //   481: ldc_w 440812272
    //   484: ior
    //   485: ldc_w 120079111
    //   488: ior
    //   489: ldc_w 1731914647
    //   492: iand
    //   493: istore #28
    //   495: goto -> 3
    //   498: iinc #27, 1
    //   501: goto -> 202
    //   504: iload #28
    //   506: ldc_w 1840749090
    //   509: isub
    //   510: ldc_w 1460681442
    //   513: iadd
    //   514: ldc_w 946688412
    //   517: ixor
    //   518: ldc_w 1778258605
    //   521: ixor
    //   522: ldc_w 545885772
    //   525: isub
    //   526: ldc_w 180767508
    //   529: ixor
    //   530: lookupswitch default -> 564, 299815032 -> 564, 1263004010 -> 498, 1894154375 -> 102
    //   564: iinc #26, 1
    //   567: goto -> 478
  }
  
  public ArrayList kfg(class_638 paramclass_638, class_2919 paramclass_2919, int paramInt1, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, float paramFloat) {
    // Byte code:
    //   0: goto -> 1201
    //   3: aload #25
    //   5: areturn
    //   6: istore #59
    //   8: iload #52
    //   10: aload_1
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   16: if_icmplt -> 93
    //   19: iload #52
    //   21: aload_1
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   27: aload_1
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   33: iadd
    //   34: if_icmpge -> 93
    //   37: iload #59
    //   39: ifne -> 876
    //   42: aload_1
    //   43: aload #23
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   55: ifeq -> 93
    //   58: goto -> 876
    //   61: iconst_0
    //   62: istore #26
    //   64: goto -> 673
    //   67: iinc #26, 1
    //   70: goto -> 622
    //   73: ldc_w -1777860505
    //   76: ldc_w 172492298
    //   79: isub
    //   80: ldc_w -792705902
    //   83: ior
    //   84: ldc_w -724278029
    //   87: iand
    //   88: istore #60
    //   90: goto -> 295
    //   93: iinc #55, 1
    //   96: goto -> 458
    //   99: iload #26
    //   101: iload_3
    //   102: if_icmpge -> 919
    //   105: iload #26
    //   107: i2f
    //   108: iload_3
    //   109: i2f
    //   110: fdiv
    //   111: fstore #35
    //   113: fload #35
    //   115: f2d
    //   116: dload #4
    //   118: dload #6
    //   120: <illegal opcode> JNT : (DDD)D
    //   125: dstore #27
    //   127: fload #35
    //   129: f2d
    //   130: dload #12
    //   132: dload #14
    //   134: <illegal opcode> JNT : (DDD)D
    //   139: dstore #29
    //   141: fload #35
    //   143: f2d
    //   144: dload #8
    //   146: dload #10
    //   148: <illegal opcode> JNT : (DDD)D
    //   153: dstore #31
    //   155: aload_2
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   161: iload_3
    //   162: i2d
    //   163: dmul
    //   164: ldc2_w 16.0
    //   167: ddiv
    //   168: dstore #33
    //   170: ldc_w 3.1415927
    //   173: fload #35
    //   175: fmul
    //   176: f2d
    //   177: <illegal opcode> JNT : (D)F
    //   182: fconst_1
    //   183: fadd
    //   184: f2d
    //   185: dload #33
    //   187: dmul
    //   188: dconst_1
    //   189: dadd
    //   190: ldc2_w 2.0
    //   193: ddiv
    //   194: dstore #36
    //   196: aload #24
    //   198: iload #26
    //   200: iconst_4
    //   201: imul
    //   202: dload #27
    //   204: dastore
    //   205: aload #24
    //   207: iload #26
    //   209: iconst_4
    //   210: imul
    //   211: iconst_1
    //   212: iadd
    //   213: dload #29
    //   215: dastore
    //   216: aload #24
    //   218: iload #26
    //   220: iconst_4
    //   221: imul
    //   222: iconst_2
    //   223: iadd
    //   224: dload #31
    //   226: dastore
    //   227: aload #24
    //   229: iload #26
    //   231: iconst_4
    //   232: imul
    //   233: iconst_3
    //   234: iadd
    //   235: dload #36
    //   237: dastore
    //   238: iinc #26, 1
    //   241: goto -> 440
    //   244: iload #26
    //   246: iload_3
    //   247: iconst_1
    //   248: isub
    //   249: if_icmpge -> 275
    //   252: aload #24
    //   254: iload #26
    //   256: iconst_4
    //   257: imul
    //   258: iconst_3
    //   259: iadd
    //   260: daload
    //   261: dconst_0
    //   262: dcmpg
    //   263: ifle -> 1215
    //   266: iload #26
    //   268: iconst_1
    //   269: iadd
    //   270: istore #35
    //   272: goto -> 1177
    //   275: ldc_w -1510227886
    //   278: ldc_w 1707724318
    //   281: iadd
    //   282: ldc_w -1265888051
    //   285: ior
    //   286: ldc_w -1243858995
    //   289: iand
    //   290: istore #60
    //   292: goto -> 348
    //   295: iload #60
    //   297: ldc_w 1783327279
    //   300: isub
    //   301: ldc_w 1026768393
    //   304: iadd
    //   305: ldc_w 410585677
    //   308: isub
    //   309: ldc_w 1963884507
    //   312: iadd
    //   313: ldc_w 520769941
    //   316: isub
    //   317: ldc_w 999921119
    //   320: ixor
    //   321: lookupswitch default -> 667, -2136203926 -> 984, -622933639 -> 667
    //   348: iload #60
    //   350: ldc_w 1077213633
    //   353: ixor
    //   354: ldc_w 1352433541
    //   357: iadd
    //   358: ldc_w 1578543804
    //   361: iadd
    //   362: ldc_w 511342625
    //   365: iadd
    //   366: ldc_w 943368564
    //   369: ixor
    //   370: ldc_w 1276200285
    //   373: isub
    //   374: lookupswitch default -> 3, -1795148506 -> 99, -1633620513 -> 3, -1358236995 -> 694, 352248200 -> 61, 1219554760 -> 1209, 1379422773 -> 700, 1866398350 -> 244
    //   440: ldc_w 401531215
    //   443: ldc_w 304343183
    //   446: dup
    //   447: iand
    //   448: iushr
    //   449: ldc_w 1271588745
    //   452: ixor
    //   453: istore #60
    //   455: goto -> 348
    //   458: iload #55
    //   460: iload #48
    //   462: if_icmpgt -> 1195
    //   465: iload #55
    //   467: i2d
    //   468: ldc2_w 0.5
    //   471: dadd
    //   472: dload #41
    //   474: dsub
    //   475: dload #35
    //   477: ddiv
    //   478: dstore #56
    //   480: dload #50
    //   482: dload #50
    //   484: dmul
    //   485: dload #53
    //   487: dload #53
    //   489: dmul
    //   490: dadd
    //   491: dload #56
    //   493: dload #56
    //   495: dmul
    //   496: dadd
    //   497: dconst_1
    //   498: dcmpg
    //   499: ifge -> 93
    //   502: iload #49
    //   504: iload #16
    //   506: isub
    //   507: iload #52
    //   509: iload #17
    //   511: isub
    //   512: iload #19
    //   514: imul
    //   515: iadd
    //   516: iload #55
    //   518: iload #18
    //   520: isub
    //   521: iload #19
    //   523: imul
    //   524: iload #20
    //   526: imul
    //   527: iadd
    //   528: istore #58
    //   530: aload #22
    //   532: iload #58
    //   534: <illegal opcode> JNT : (Ljava/lang/Object;I)Z
    //   539: ifne -> 93
    //   542: aload #22
    //   544: iload #58
    //   546: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   551: aload #23
    //   553: iload #49
    //   555: iload #52
    //   557: iload #55
    //   559: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_2338$class_2339;
    //   564: pop
    //   565: aload_0
    //   566: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   571: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   576: ifne -> 663
    //   579: iconst_1
    //   580: goto -> 6
    //   583: iload #49
    //   585: iload #46
    //   587: if_icmpgt -> 67
    //   590: iload #49
    //   592: i2d
    //   593: ldc2_w 0.5
    //   596: dadd
    //   597: dload #37
    //   599: dsub
    //   600: dload #35
    //   602: ddiv
    //   603: dstore #50
    //   605: dload #50
    //   607: dload #50
    //   609: dmul
    //   610: dconst_1
    //   611: dcmpg
    //   612: ifge -> 642
    //   615: iload #44
    //   617: istore #52
    //   619: goto -> 1132
    //   622: ldc_w 41772135
    //   625: ldc_w -803103831
    //   628: isub
    //   629: ldc_w -1989122747
    //   632: ior
    //   633: ldc_w -1711966395
    //   636: iand
    //   637: istore #60
    //   639: goto -> 348
    //   642: iinc #49, 1
    //   645: goto -> 583
    //   648: aload #24
    //   650: iload #26
    //   652: iconst_4
    //   653: imul
    //   654: iconst_3
    //   655: iadd
    //   656: ldc2_w -1.0
    //   659: dastore
    //   660: goto -> 73
    //   663: iconst_0
    //   664: goto -> 6
    //   667: iinc #35, 1
    //   670: goto -> 1177
    //   673: ldc_w 1153154669
    //   676: ldc_w 1659142098
    //   679: swap
    //   680: iand
    //   681: ldc_w -167246404
    //   684: ior
    //   685: ldc_w -10908164
    //   688: iand
    //   689: istore #60
    //   691: goto -> 348
    //   694: iconst_0
    //   695: istore #26
    //   697: goto -> 622
    //   700: iload #26
    //   702: iload_3
    //   703: if_icmpge -> 1239
    //   706: aload #24
    //   708: iload #26
    //   710: iconst_4
    //   711: imul
    //   712: iconst_3
    //   713: iadd
    //   714: daload
    //   715: dstore #35
    //   717: dload #35
    //   719: dconst_0
    //   720: dcmpg
    //   721: iflt -> 67
    //   724: aload #24
    //   726: iload #26
    //   728: iconst_4
    //   729: imul
    //   730: daload
    //   731: dstore #37
    //   733: aload #24
    //   735: iload #26
    //   737: iconst_4
    //   738: imul
    //   739: iconst_1
    //   740: iadd
    //   741: daload
    //   742: dstore #39
    //   744: aload #24
    //   746: iload #26
    //   748: iconst_4
    //   749: imul
    //   750: iconst_2
    //   751: iadd
    //   752: daload
    //   753: dstore #41
    //   755: dload #37
    //   757: dload #35
    //   759: dsub
    //   760: <illegal opcode> JNT : (D)I
    //   765: iload #16
    //   767: <illegal opcode> JNT : (II)I
    //   772: istore #43
    //   774: dload #39
    //   776: dload #35
    //   778: dsub
    //   779: <illegal opcode> JNT : (D)I
    //   784: iload #17
    //   786: <illegal opcode> JNT : (II)I
    //   791: istore #44
    //   793: dload #41
    //   795: dload #35
    //   797: dsub
    //   798: <illegal opcode> JNT : (D)I
    //   803: iload #18
    //   805: <illegal opcode> JNT : (II)I
    //   810: istore #45
    //   812: dload #37
    //   814: dload #35
    //   816: dadd
    //   817: <illegal opcode> JNT : (D)I
    //   822: iload #43
    //   824: <illegal opcode> JNT : (II)I
    //   829: istore #46
    //   831: dload #39
    //   833: dload #35
    //   835: dadd
    //   836: <illegal opcode> JNT : (D)I
    //   841: iload #44
    //   843: <illegal opcode> JNT : (II)I
    //   848: istore #47
    //   850: dload #41
    //   852: dload #35
    //   854: dadd
    //   855: <illegal opcode> JNT : (D)I
    //   860: iload #45
    //   862: <illegal opcode> JNT : (II)I
    //   867: istore #48
    //   869: iload #43
    //   871: istore #49
    //   873: goto -> 583
    //   876: aload_0
    //   877: aload_1
    //   878: aload #23
    //   880: fload #21
    //   882: aload_2
    //   883: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;)Z
    //   888: ifeq -> 93
    //   891: aload #25
    //   893: iload #49
    //   895: i2d
    //   896: iload #52
    //   898: i2d
    //   899: iload #55
    //   901: i2d
    //   902: <illegal opcode> JNT : (DDD)Ljava/lang/Object;
    //   907: checkcast net/minecraft/class_243
    //   910: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   915: pop
    //   916: goto -> 93
    //   919: ldc_w -158712543
    //   922: dup
    //   923: ixor
    //   924: ldc_w -876079890
    //   927: ixor
    //   928: istore #60
    //   930: goto -> 348
    //   933: iload #19
    //   935: iload #20
    //   937: imul
    //   938: iload #19
    //   940: imul
    //   941: <illegal opcode> JNT : (I)Ljava/lang/Object;
    //   946: checkcast java/util/BitSet
    //   949: astore #22
    //   951: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   956: checkcast net/minecraft/class_2338$class_2339
    //   959: astore #23
    //   961: iload_3
    //   962: iconst_4
    //   963: imul
    //   964: newarray double
    //   966: astore #24
    //   968: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   973: checkcast java/util/ArrayList
    //   976: astore #25
    //   978: iconst_0
    //   979: istore #26
    //   981: goto -> 440
    //   984: iload #35
    //   986: iload_3
    //   987: if_icmpge -> 1215
    //   990: aload #24
    //   992: iload #35
    //   994: iconst_4
    //   995: imul
    //   996: iconst_3
    //   997: iadd
    //   998: daload
    //   999: dconst_0
    //   1000: dcmpg
    //   1001: ifle -> 73
    //   1004: aload #24
    //   1006: iload #26
    //   1008: iconst_4
    //   1009: imul
    //   1010: daload
    //   1011: aload #24
    //   1013: iload #35
    //   1015: iconst_4
    //   1016: imul
    //   1017: daload
    //   1018: dsub
    //   1019: dstore #27
    //   1021: aload #24
    //   1023: iload #26
    //   1025: iconst_4
    //   1026: imul
    //   1027: iconst_1
    //   1028: iadd
    //   1029: daload
    //   1030: aload #24
    //   1032: iload #35
    //   1034: iconst_4
    //   1035: imul
    //   1036: iconst_1
    //   1037: iadd
    //   1038: daload
    //   1039: dsub
    //   1040: dstore #29
    //   1042: aload #24
    //   1044: iload #26
    //   1046: iconst_4
    //   1047: imul
    //   1048: iconst_2
    //   1049: iadd
    //   1050: daload
    //   1051: aload #24
    //   1053: iload #35
    //   1055: iconst_4
    //   1056: imul
    //   1057: iconst_2
    //   1058: iadd
    //   1059: daload
    //   1060: dsub
    //   1061: dstore #31
    //   1063: aload #24
    //   1065: iload #26
    //   1067: iconst_4
    //   1068: imul
    //   1069: iconst_3
    //   1070: iadd
    //   1071: daload
    //   1072: aload #24
    //   1074: iload #35
    //   1076: iconst_4
    //   1077: imul
    //   1078: iconst_3
    //   1079: iadd
    //   1080: daload
    //   1081: dsub
    //   1082: dstore #33
    //   1084: dload #33
    //   1086: dload #33
    //   1088: dmul
    //   1089: dload #27
    //   1091: dload #27
    //   1093: dmul
    //   1094: dload #29
    //   1096: dload #29
    //   1098: dmul
    //   1099: dadd
    //   1100: dload #31
    //   1102: dload #31
    //   1104: dmul
    //   1105: dadd
    //   1106: dcmpl
    //   1107: ifle -> 73
    //   1110: dload #33
    //   1112: dconst_0
    //   1113: dcmpl
    //   1114: ifle -> 648
    //   1117: aload #24
    //   1119: iload #35
    //   1121: iconst_4
    //   1122: imul
    //   1123: iconst_3
    //   1124: iadd
    //   1125: ldc2_w -1.0
    //   1128: dastore
    //   1129: goto -> 73
    //   1132: iload #52
    //   1134: iload #47
    //   1136: if_icmpgt -> 642
    //   1139: iload #52
    //   1141: i2d
    //   1142: ldc2_w 0.5
    //   1145: dadd
    //   1146: dload #39
    //   1148: dsub
    //   1149: dload #35
    //   1151: ddiv
    //   1152: dstore #53
    //   1154: dload #50
    //   1156: dload #50
    //   1158: dmul
    //   1159: dload #53
    //   1161: dload #53
    //   1163: dmul
    //   1164: dadd
    //   1165: dconst_1
    //   1166: dcmpg
    //   1167: ifge -> 1195
    //   1170: iload #45
    //   1172: istore #55
    //   1174: goto -> 458
    //   1177: ldc_w 1613559327
    //   1180: dup
    //   1181: ishr
    //   1182: ldc_w -1430089502
    //   1185: ior
    //   1186: ldc_w -1343581717
    //   1189: iand
    //   1190: istore #60
    //   1192: goto -> 295
    //   1195: iinc #52, 1
    //   1198: goto -> 1132
    //   1201: ldc_w -707038895
    //   1204: istore #60
    //   1206: goto -> 933
    //   1209: iinc #26, 1
    //   1212: goto -> 673
    //   1215: ldc_w -342419302
    //   1218: ldc_w 1761290789
    //   1221: ldc_w 1764613893
    //   1224: ixor
    //   1225: iadd
    //   1226: ldc_w -1611529684
    //   1229: ior
    //   1230: ldc_w -1610686929
    //   1233: iand
    //   1234: istore #60
    //   1236: goto -> 348
    //   1239: ldc_w -302765459
    //   1242: ldc_w 488410010
    //   1245: ixor
    //   1246: ldc_w 1158549031
    //   1249: ior
    //   1250: ldc_w 1333665327
    //   1253: iand
    //   1254: istore #60
    //   1256: goto -> 348
  }
  
  public boolean yjp(class_638 paramclass_638, class_2338 paramclass_2338, float paramFloat, class_2919 paramclass_2919) {
    // Byte code:
    //   0: goto -> 72
    //   3: ldc_w -459259468
    //   6: ldc_w 1270007748
    //   9: iand
    //   10: ldc_w 72589241
    //   13: ixor
    //   14: istore #9
    //   16: goto -> 104
    //   19: iload #9
    //   21: ldc_w 479810962
    //   24: iadd
    //   25: ldc_w 772209412
    //   28: iadd
    //   29: ldc_w 739427718
    //   32: iadd
    //   33: ldc_w 1614489660
    //   36: ixor
    //   37: ldc_w 641827060
    //   40: ixor
    //   41: ldc_w 1484664143
    //   44: iadd
    //   45: lookupswitch default -> 80, -1292086362 -> 80, -1159485054 -> 205
    //   72: ldc_w 649617235
    //   75: istore #9
    //   77: goto -> 267
    //   80: iconst_1
    //   81: ireturn
    //   82: iconst_1
    //   83: ireturn
    //   84: ldc_w 1619950704
    //   87: ldc_w -1495874071
    //   90: isub
    //   91: ldc_w 609253379
    //   94: ior
    //   95: ldc_w -1521387317
    //   98: iand
    //   99: istore #9
    //   101: goto -> 19
    //   104: iload #9
    //   106: ldc_w 73346445
    //   109: isub
    //   110: ldc_w 1295802553
    //   113: isub
    //   114: ldc_w 1093970515
    //   117: ixor
    //   118: ldc_w 684972372
    //   121: ixor
    //   122: ldc_w 348341091
    //   125: iadd
    //   126: ldc_w 1747251959
    //   129: isub
    //   130: lookupswitch default -> 156, 1117382789 -> 82, 1197313372 -> 156
    //   156: iload #7
    //   158: iload #6
    //   160: if_icmpge -> 226
    //   163: aload #5
    //   165: iload #7
    //   167: aaload
    //   168: astore #8
    //   170: aload_1
    //   171: aload_2
    //   172: aload #8
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2382;
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   184: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   189: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   194: ifne -> 241
    //   197: fload_3
    //   198: fconst_1
    //   199: fcmpl
    //   200: ifeq -> 241
    //   203: iconst_0
    //   204: ireturn
    //   205: <illegal opcode> JNT : ()[Lnet/minecraft/class_2350;
    //   210: checkcast [Lnet/minecraft/class_2350;
    //   213: astore #5
    //   215: aload #5
    //   217: arraylength
    //   218: istore #6
    //   220: iconst_0
    //   221: istore #7
    //   223: goto -> 3
    //   226: ldc_w 968552865
    //   229: dup
    //   230: swap
    //   231: iushr
    //   232: ldc_w 1365574068
    //   235: ixor
    //   236: istore #9
    //   238: goto -> 104
    //   241: iinc #7, 1
    //   244: goto -> 3
    //   247: ldc_w 401828495
    //   250: ldc_w 1937459362
    //   253: iand
    //   254: ldc_w -1402161441
    //   257: ior
    //   258: ldc_w -1376993569
    //   261: iand
    //   262: istore #9
    //   264: goto -> 19
    //   267: fload_3
    //   268: fconst_0
    //   269: fcmpl
    //   270: ifeq -> 84
    //   273: fload_3
    //   274: fconst_1
    //   275: fcmpl
    //   276: ifeq -> 247
    //   279: aload #4
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   286: fload_3
    //   287: fcmpl
    //   288: iflt -> 247
    //   291: goto -> 84
  }
  
  public ArrayList ky(class_638 paramclass_638, class_2919 paramclass_2919, class_2338 paramclass_2338, int paramInt) {
    // Byte code:
    //   0: goto -> 162
    //   3: iload #12
    //   5: ldc_w 1324783181
    //   8: iadd
    //   9: ldc_w 1346365525
    //   12: ixor
    //   13: ldc_w 1976717418
    //   16: isub
    //   17: ldc_w 820608897
    //   20: ixor
    //   21: ldc_w 172845334
    //   24: iadd
    //   25: ldc_w 309480442
    //   28: iadd
    //   29: lookupswitch default -> 248, 399288293 -> 248, 1030594829 -> 368
    //   56: iload #7
    //   58: iload #6
    //   60: if_icmpge -> 292
    //   63: iload #7
    //   65: bipush #7
    //   67: <illegal opcode> JNT : (II)I
    //   72: istore #4
    //   74: aload_0
    //   75: aload_2
    //   76: iload #4
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)I
    //   83: aload_3
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   89: iadd
    //   90: istore #8
    //   92: aload_0
    //   93: aload_2
    //   94: iload #4
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)I
    //   101: aload_3
    //   102: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   107: iadd
    //   108: istore #9
    //   110: aload_0
    //   111: aload_2
    //   112: iload #4
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)I
    //   119: aload_3
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   125: iadd
    //   126: istore #10
    //   128: aload_0
    //   129: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   139: ifne -> 312
    //   142: iconst_1
    //   143: goto -> 254
    //   146: ldc_w 177751758
    //   149: ldc_w 1778058840
    //   152: ixor
    //   153: ldc_w -1577918712
    //   156: ixor
    //   157: istore #12
    //   159: goto -> 3
    //   162: ldc_w 2055787138
    //   165: istore #12
    //   167: goto -> 316
    //   170: ldc_w -2048807957
    //   173: ldc_w 1476210258
    //   176: dup
    //   177: ior
    //   178: iand
    //   179: ldc_w -2110622684
    //   182: ior
    //   183: ldc_w -147425418
    //   186: iand
    //   187: istore #12
    //   189: goto -> 3
    //   192: aload #5
    //   194: areturn
    //   195: iload #12
    //   197: ldc_w 1303214171
    //   200: isub
    //   201: ldc_w 1501949173
    //   204: isub
    //   205: ldc_w 1978364594
    //   208: iadd
    //   209: ldc_w 1396021568
    //   212: ixor
    //   213: ldc_w 263044782
    //   216: iadd
    //   217: ldc_w 972617779
    //   220: ixor
    //   221: lookupswitch default -> 56, -1762141402 -> 56, -588846915 -> 192
    //   248: iinc #7, 1
    //   251: goto -> 344
    //   254: istore #11
    //   256: iload #11
    //   258: ifne -> 170
    //   261: aload_1
    //   262: iload #8
    //   264: iload #9
    //   266: iload #10
    //   268: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   273: checkcast net/minecraft/class_2338
    //   276: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   286: ifeq -> 146
    //   289: goto -> 170
    //   292: ldc_w 857988828
    //   295: ldc_w 112672095
    //   298: iushr
    //   299: ldc_w -1215448258
    //   302: ior
    //   303: ldc_w -139609153
    //   306: iand
    //   307: istore #12
    //   309: goto -> 195
    //   312: iconst_0
    //   313: goto -> 254
    //   316: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   321: checkcast java/util/ArrayList
    //   324: astore #5
    //   326: aload_2
    //   327: iload #4
    //   329: iconst_1
    //   330: iadd
    //   331: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   336: istore #6
    //   338: iconst_0
    //   339: istore #7
    //   341: goto -> 344
    //   344: ldc_w 1151330236
    //   347: ldc_w -1240407269
    //   350: ldc_w 295212025
    //   353: ior
    //   354: iadd
    //   355: ldc_w 1100754629
    //   358: ior
    //   359: ldc_w -39981107
    //   362: iand
    //   363: istore #12
    //   365: goto -> 195
    //   368: aload_0
    //   369: aload_1
    //   370: iload #8
    //   372: iload #9
    //   374: iload #10
    //   376: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   381: checkcast net/minecraft/class_2338
    //   384: fconst_1
    //   385: aload_2
    //   386: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;)Z
    //   391: ifeq -> 146
    //   394: aload #5
    //   396: iload #8
    //   398: i2d
    //   399: iload #9
    //   401: i2d
    //   402: iload #10
    //   404: i2d
    //   405: <illegal opcode> JNT : (DDD)Ljava/lang/Object;
    //   410: checkcast net/minecraft/class_243
    //   413: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   418: pop
    //   419: goto -> 146
  }
  
  public int fuf(class_2919 paramclass_2919, int paramInt) {
    // Byte code:
    //   0: goto -> 25
    //   3: aload_1
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   9: aload_1
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   15: fsub
    //   16: iload_2
    //   17: i2f
    //   18: fmul
    //   19: <illegal opcode> JNT : (F)I
    //   24: ireturn
    //   25: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 104
    //   3: ldc_w -2137101465
    //   6: goto -> 636
    //   9: sipush #252
    //   12: goto -> 954
    //   15: ldc_w 206685815
    //   18: goto -> 753
    //   21: ldc_w 1378039799
    //   24: goto -> 658
    //   27: ior
    //   28: goto -> 310
    //   31: ldc_w 1002644949
    //   34: goto -> 1120
    //   37: isub
    //   38: goto -> 73
    //   41: ishl
    //   42: ior
    //   43: goto -> 776
    //   46: ldc_w 1082056421
    //   49: goto -> 1266
    //   52: swap
    //   53: aastore
    //   54: goto -> 1138
    //   57: ldc_w 1079572158
    //   60: goto -> 596
    //   63: ldc_w 1079572158
    //   66: goto -> 316
    //   69: isub
    //   70: goto -> 1277
    //   73: ldc_w 1645167369
    //   76: goto -> 1356
    //   79: ixor
    //   80: goto -> 552
    //   83: iand
    //   84: goto -> 1124
    //   87: getstatic tlk.fob : [Ljava/lang/invoke/MethodHandle;
    //   90: iload #10
    //   92: goto -> 15
    //   95: ishl
    //   96: ior
    //   97: goto -> 600
    //   100: iadd
    //   101: goto -> 1051
    //   104: goto -> 894
    //   107: goto -> 862
    //   110: isub
    //   111: goto -> 976
    //   114: isub
    //   115: goto -> 183
    //   118: if_icmpge -> 253
    //   121: goto -> 140
    //   124: ldc_w 764285403
    //   127: goto -> 179
    //   130: ldc_w 1378039799
    //   133: goto -> 873
    //   136: ishl
    //   137: goto -> 278
    //   140: pop
    //   141: goto -> 619
    //   144: pop2
    //   145: invokevirtual toString : ()Ljava/lang/String;
    //   148: ldc tlk
    //   150: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   153: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   156: astore #6
    //   158: aload_3
    //   159: iconst_3
    //   160: aaload
    //   161: checkcast java/lang/String
    //   164: new java/lang/StringBuilder
    //   167: dup
    //   168: dup2_x1
    //   169: pop2
    //   170: invokespecial <init> : (Ljava/lang/String;)V
    //   173: ldc_w 965875293
    //   176: goto -> 46
    //   179: ixor
    //   180: goto -> 569
    //   183: ldc_w 1784967342
    //   186: goto -> 729
    //   189: iadd
    //   190: goto -> 794
    //   193: bipush #6
    //   195: goto -> 757
    //   198: ixor
    //   199: goto -> 496
    //   202: ldc 65472
    //   204: goto -> 464
    //   207: iconst_3
    //   208: goto -> 969
    //   211: ldc_w 1955849508
    //   214: goto -> 632
    //   217: dup
    //   218: ldc_w 64512
    //   221: goto -> 626
    //   224: iconst_2
    //   225: goto -> 408
    //   228: i2c
    //   229: goto -> 850
    //   232: ldc_w 65528
    //   235: goto -> 242
    //   238: pop
    //   239: goto -> 539
    //   242: iand
    //   243: goto -> 207
    //   246: sipush #160
    //   249: ixor
    //   250: goto -> 1061
    //   253: pop2
    //   254: invokevirtual toString : ()Ljava/lang/String;
    //   257: iconst_0
    //   258: ldc tlk
    //   260: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   263: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   266: astore #7
    //   268: iload #4
    //   270: goto -> 665
    //   273: iconst_1
    //   274: ior
    //   275: goto -> 390
    //   278: ior
    //   279: goto -> 1001
    //   282: ldc_w 624522319
    //   285: goto -> 37
    //   288: ldc_w 128619412
    //   291: goto -> 1057
    //   294: sipush #201
    //   297: goto -> 1016
    //   300: ldc_w 1717122141
    //   303: goto -> 1286
    //   306: iadd
    //   307: goto -> 1296
    //   310: ldc_w 306708633
    //   313: goto -> 83
    //   316: iadd
    //   317: goto -> 1006
    //   320: ishl
    //   321: ior
    //   322: goto -> 1036
    //   325: isub
    //   326: goto -> 300
    //   329: ldc_w 1860031783
    //   332: goto -> 1020
    //   335: dup
    //   336: goto -> 1067
    //   339: iadd
    //   340: goto -> 329
    //   343: dup2
    //   344: goto -> 118
    //   347: aload_0
    //   348: aload #7
    //   350: aload #6
    //   352: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   355: goto -> 733
    //   358: ldc_w 1717122141
    //   361: goto -> 79
    //   364: iand
    //   365: goto -> 927
    //   368: dup
    //   369: dup2_x2
    //   370: pop2
    //   371: dup2_x2
    //   372: dup2_x1
    //   373: pop2
    //   374: invokevirtual setCharAt : (IC)V
    //   377: goto -> 749
    //   380: dup
    //   381: goto -> 581
    //   384: sipush #227
    //   387: goto -> 573
    //   390: sipush #177
    //   393: iand
    //   394: goto -> 1233
    //   397: bipush #97
    //   399: goto -> 110
    //   402: dup
    //   403: ldc 65535
    //   405: goto -> 642
    //   408: iadd
    //   409: goto -> 831
    //   412: sipush #217
    //   415: goto -> 1032
    //   418: astore_0
    //   419: new java/lang/invoke/MutableCallSite
    //   422: dup
    //   423: aload_0
    //   424: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   427: areturn
    //   428: ior
    //   429: goto -> 384
    //   432: i2c
    //   433: goto -> 368
    //   436: bipush #89
    //   438: ixor
    //   439: goto -> 1270
    //   442: goto -> 496
    //   445: ldc_w 1197426620
    //   448: goto -> 804
    //   451: sipush #245
    //   454: iadd
    //   455: goto -> 1093
    //   458: iand
    //   459: bipush #11
    //   461: goto -> 490
    //   464: iand
    //   465: goto -> 193
    //   468: bipush #89
    //   470: goto -> 1352
    //   473: bipush #42
    //   475: iadd
    //   476: goto -> 908
    //   479: swap
    //   480: dup
    //   481: invokevirtual length : ()I
    //   484: swap
    //   485: dup_x2
    //   486: pop
    //   487: goto -> 932
    //   490: ishr
    //   491: swap
    //   492: iconst_5
    //   493: goto -> 982
    //   496: swap
    //   497: dup
    //   498: invokevirtual length : ()I
    //   501: swap
    //   502: dup_x2
    //   503: pop
    //   504: goto -> 343
    //   507: aload_3
    //   508: iconst_0
    //   509: aaload
    //   510: checkcast java/lang/Integer
    //   513: invokevirtual intValue : ()I
    //   516: istore #4
    //   518: aload_3
    //   519: iconst_1
    //   520: aaload
    //   521: checkcast java/lang/String
    //   524: new java/lang/StringBuilder
    //   527: dup
    //   528: dup2_x1
    //   529: pop2
    //   530: invokespecial <init> : (Ljava/lang/String;)V
    //   533: ldc_w -1042273886
    //   536: goto -> 1047
    //   539: dup2
    //   540: invokevirtual charAt : (I)C
    //   543: goto -> 451
    //   546: ldc_w 726667999
    //   549: goto -> 306
    //   552: ldc_w 128619412
    //   555: goto -> 577
    //   558: ishl
    //   559: goto -> 1348
    //   562: dup
    //   563: ifnonnull -> 733
    //   566: goto -> 823
    //   569: iadd
    //   570: goto -> 107
    //   573: ixor
    //   574: goto -> 1172
    //   577: isub
    //   578: goto -> 1255
    //   581: dup2_x2
    //   582: pop2
    //   583: dup2_x2
    //   584: dup2_x1
    //   585: pop2
    //   586: invokevirtual setCharAt : (IC)V
    //   589: goto -> 1149
    //   592: isub
    //   593: goto -> 31
    //   596: iadd
    //   597: goto -> 647
    //   600: dup
    //   601: ldc_w 65534
    //   604: goto -> 714
    //   607: iadd
    //   608: goto -> 124
    //   611: pop
    //   612: goto -> 1243
    //   615: ixor
    //   616: goto -> 708
    //   619: dup2
    //   620: invokevirtual charAt : (I)C
    //   623: goto -> 335
    //   626: iand
    //   627: bipush #10
    //   629: goto -> 1218
    //   632: iadd
    //   633: goto -> 282
    //   636: ldc_w -1393580429
    //   639: goto -> 607
    //   642: iand
    //   643: iconst_0
    //   644: goto -> 1040
    //   647: ldc_w 707246831
    //   650: goto -> 1105
    //   653: iand
    //   654: iconst_2
    //   655: goto -> 783
    //   658: isub
    //   659: goto -> 63
    //   662: goto -> 479
    //   665: ldc_w 331190833
    //   668: goto -> 615
    //   671: ldc_w 2126965866
    //   674: goto -> 1089
    //   677: ior
    //   678: goto -> 725
    //   681: pop2
    //   682: invokevirtual toString : ()Ljava/lang/String;
    //   685: astore #5
    //   687: aload_3
    //   688: iconst_2
    //   689: aaload
    //   690: checkcast java/lang/String
    //   693: new java/lang/StringBuilder
    //   696: dup
    //   697: dup2_x1
    //   698: pop2
    //   699: invokespecial <init> : (Ljava/lang/String;)V
    //   702: ldc_w -447696616
    //   705: goto -> 846
    //   708: ldc_w 1380409920
    //   711: goto -> 339
    //   714: iand
    //   715: iconst_1
    //   716: goto -> 839
    //   719: if_icmpge -> 681
    //   722: goto -> 238
    //   725: dup
    //   726: goto -> 798
    //   729: ixor
    //   730: goto -> 130
    //   733: dup
    //   734: getstatic tlk.fob : [Ljava/lang/invoke/MethodHandle;
    //   737: swap
    //   738: iload #10
    //   740: goto -> 1189
    //   743: ldc_w 2015328121
    //   746: goto -> 991
    //   749: pop
    //   750: goto -> 3
    //   753: isub
    //   754: goto -> 1290
    //   757: ishr
    //   758: swap
    //   759: bipush #10
    //   761: goto -> 987
    //   764: ishr
    //   765: swap
    //   766: iconst_3
    //   767: goto -> 1364
    //   770: ldc_w 1187089902
    //   773: goto -> 1012
    //   776: sipush #254
    //   779: ixor
    //   780: goto -> 473
    //   783: ishr
    //   784: swap
    //   785: bipush #14
    //   787: goto -> 320
    //   790: ixor
    //   791: goto -> 21
    //   794: aaload
    //   795: goto -> 562
    //   798: ldc_w 64512
    //   801: goto -> 1360
    //   804: ixor
    //   805: goto -> 770
    //   808: aload_0
    //   809: aload #7
    //   811: aload #5
    //   813: aload #6
    //   815: ldc tlk
    //   817: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   820: goto -> 733
    //   823: pop
    //   824: goto -> 507
    //   827: iadd
    //   828: goto -> 997
    //   831: dup
    //   832: goto -> 232
    //   835: iconst_0
    //   836: goto -> 1199
    //   839: ishr
    //   840: swap
    //   841: bipush #15
    //   843: goto -> 1250
    //   846: dup
    //   847: goto -> 1168
    //   850: dup
    //   851: dup2_x2
    //   852: pop2
    //   853: dup2_x2
    //   854: dup2_x1
    //   855: pop2
    //   856: invokevirtual setCharAt : (IC)V
    //   859: goto -> 1024
    //   862: swap
    //   863: dup
    //   864: invokevirtual length : ()I
    //   867: swap
    //   868: dup_x2
    //   869: pop
    //   870: goto -> 1153
    //   873: isub
    //   874: goto -> 57
    //   877: ixor
    //   878: goto -> 835
    //   881: ldc_w -447696616
    //   884: goto -> 1282
    //   887: dup
    //   888: ldc_w 65532
    //   891: goto -> 653
    //   894: aload_3
    //   895: iconst_4
    //   896: aaload
    //   897: checkcast java/lang/Integer
    //   900: invokevirtual intValue : ()I
    //   903: istore #10
    //   905: goto -> 87
    //   908: dup
    //   909: ldc 63488
    //   911: goto -> 458
    //   914: aload_0
    //   915: aload #7
    //   917: aload #5
    //   919: aload #6
    //   921: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   924: goto -> 733
    //   927: bipush #13
    //   929: goto -> 764
    //   932: dup2
    //   933: goto -> 719
    //   936: aload_0
    //   937: aload #7
    //   939: aload #5
    //   941: aload #6
    //   943: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   946: goto -> 733
    //   949: dup
    //   950: ishr
    //   951: goto -> 273
    //   954: iadd
    //   955: goto -> 1083
    //   958: new java/lang/UnsupportedOperationException
    //   961: dup
    //   962: ldc_w 'Unsupported handle type!'
    //   965: invokespecial <init> : (Ljava/lang/String;)V
    //   968: athrow
    //   969: ishr
    //   970: swap
    //   971: bipush #13
    //   973: goto -> 558
    //   976: sipush #175
    //   979: goto -> 69
    //   982: ishl
    //   983: ior
    //   984: goto -> 402
    //   987: ishl
    //   988: goto -> 677
    //   991: ldc_w 912908927
    //   994: goto -> 1134
    //   997: dup
    //   998: goto -> 202
    //   1001: bipush #119
    //   1003: goto -> 1145
    //   1006: ldc_w 707246831
    //   1009: goto -> 100
    //   1012: ixor
    //   1013: goto -> 671
    //   1016: isub
    //   1017: goto -> 228
    //   1020: ixor
    //   1021: goto -> 445
    //   1024: pop
    //   1025: goto -> 743
    //   1028: iadd
    //   1029: goto -> 432
    //   1032: ixor
    //   1033: goto -> 468
    //   1036: i2c
    //   1037: goto -> 380
    //   1040: ishr
    //   1041: swap
    //   1042: bipush #16
    //   1044: goto -> 95
    //   1047: dup
    //   1048: goto -> 877
    //   1051: ldc_w 90110743
    //   1054: goto -> 189
    //   1057: isub
    //   1058: goto -> 1177
    //   1061: sipush #218
    //   1064: goto -> 1229
    //   1067: ldc 63488
    //   1069: iand
    //   1070: goto -> 1162
    //   1073: ldc_w 30183602
    //   1076: goto -> 198
    //   1079: isub
    //   1080: goto -> 412
    //   1083: sipush #155
    //   1086: goto -> 827
    //   1089: iadd
    //   1090: goto -> 211
    //   1093: sipush #218
    //   1096: goto -> 1207
    //   1099: if_icmpge -> 144
    //   1102: goto -> 611
    //   1105: iadd
    //   1106: goto -> 1183
    //   1109: isub
    //   1110: goto -> 1128
    //   1113: ishr
    //   1114: swap
    //   1115: bipush #6
    //   1117: goto -> 136
    //   1120: isub
    //   1121: goto -> 358
    //   1124: iadd
    //   1125: goto -> 662
    //   1128: ldc_w 1784967342
    //   1131: goto -> 790
    //   1134: imul
    //   1135: goto -> 1203
    //   1138: aload_2
    //   1139: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1142: goto -> 418
    //   1145: isub
    //   1146: goto -> 397
    //   1149: pop
    //   1150: goto -> 1237
    //   1153: dup2
    //   1154: goto -> 1099
    //   1157: ldc 57344
    //   1159: goto -> 364
    //   1162: bipush #11
    //   1164: ishr
    //   1165: goto -> 1211
    //   1168: iand
    //   1169: goto -> 881
    //   1172: bipush #113
    //   1174: goto -> 1079
    //   1177: ldc_w 895282134
    //   1180: goto -> 1109
    //   1183: ldc_w 90110743
    //   1186: goto -> 1195
    //   1189: ldc_w 206685815
    //   1192: goto -> 592
    //   1195: iadd
    //   1196: goto -> 52
    //   1199: ixor
    //   1200: goto -> 479
    //   1203: iconst_1
    //   1204: goto -> 27
    //   1207: iadd
    //   1208: goto -> 1225
    //   1211: swap
    //   1212: iconst_5
    //   1213: ishl
    //   1214: ior
    //   1215: goto -> 436
    //   1218: ishr
    //   1219: swap
    //   1220: bipush #6
    //   1222: goto -> 41
    //   1225: dup
    //   1226: goto -> 1157
    //   1229: iadd
    //   1230: goto -> 9
    //   1233: iadd
    //   1234: goto -> 442
    //   1237: ldc_w -1560932969
    //   1240: goto -> 949
    //   1243: dup2
    //   1244: invokevirtual charAt : (I)C
    //   1247: goto -> 246
    //   1250: ishl
    //   1251: ior
    //   1252: goto -> 887
    //   1255: ldc_w 895282134
    //   1258: goto -> 114
    //   1261: bipush #10
    //   1263: goto -> 1113
    //   1266: ishr
    //   1267: goto -> 1073
    //   1270: sipush #216
    //   1273: isub
    //   1274: goto -> 217
    //   1277: bipush #27
    //   1279: goto -> 1028
    //   1282: ixor
    //   1283: goto -> 862
    //   1286: ixor
    //   1287: goto -> 288
    //   1290: ldc_w 1002644949
    //   1293: goto -> 325
    //   1296: lookupswitch default -> 958, 153965131 -> 347, 726467606 -> 936, 1023117165 -> 914, 1441023717 -> 936, 2061699189 -> 808
    //   1348: ior
    //   1349: goto -> 294
    //   1352: ixor
    //   1353: goto -> 224
    //   1356: ixor
    //   1357: goto -> 546
    //   1360: iand
    //   1361: goto -> 1261
    //   1364: ishl
    //   1365: goto -> 428
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1291
    //   3: dup
    //   4: ldc 57344
    //   6: goto -> 635
    //   9: ishr
    //   10: swap
    //   11: iconst_2
    //   12: goto -> 1271
    //   15: pop
    //   16: goto -> 305
    //   19: swap
    //   20: aastore
    //   21: goto -> 172
    //   24: pop2
    //   25: invokevirtual toString : ()Ljava/lang/String;
    //   28: iconst_0
    //   29: ldc tlk
    //   31: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   34: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   37: astore #6
    //   39: aload_3
    //   40: iconst_3
    //   41: aaload
    //   42: checkcast java/lang/String
    //   45: new java/lang/StringBuilder
    //   48: dup
    //   49: dup2_x1
    //   50: pop2
    //   51: invokespecial <init> : (Ljava/lang/String;)V
    //   54: ldc_w 1827108203
    //   57: goto -> 835
    //   60: sipush #222
    //   63: isub
    //   64: goto -> 179
    //   67: bipush #73
    //   69: iadd
    //   70: goto -> 739
    //   73: ishr
    //   74: swap
    //   75: iconst_3
    //   76: goto -> 498
    //   79: ldc 57344
    //   81: goto -> 703
    //   84: bipush #45
    //   86: goto -> 1206
    //   89: dup
    //   90: goto -> 793
    //   93: ishr
    //   94: swap
    //   95: bipush #11
    //   97: goto -> 159
    //   100: iand
    //   101: bipush #16
    //   103: goto -> 686
    //   106: ldc_w -1130666360
    //   109: goto -> 1233
    //   112: aload_3
    //   113: iconst_0
    //   114: aaload
    //   115: checkcast java/lang/Integer
    //   118: invokevirtual intValue : ()I
    //   121: istore #4
    //   123: aload_3
    //   124: iconst_1
    //   125: aaload
    //   126: checkcast java/lang/String
    //   129: new java/lang/StringBuilder
    //   132: dup
    //   133: dup2_x1
    //   134: pop2
    //   135: invokespecial <init> : (Ljava/lang/String;)V
    //   138: ldc_w 403486994
    //   141: goto -> 506
    //   144: iand
    //   145: goto -> 824
    //   148: swap
    //   149: dup
    //   150: invokevirtual length : ()I
    //   153: swap
    //   154: dup_x2
    //   155: pop
    //   156: goto -> 966
    //   159: ishl
    //   160: ior
    //   161: goto -> 1280
    //   164: dup2
    //   165: goto -> 330
    //   168: ior
    //   169: goto -> 356
    //   172: aload_2
    //   173: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   176: goto -> 468
    //   179: sipush #217
    //   182: ixor
    //   183: goto -> 3
    //   186: new java/lang/UnsupportedOperationException
    //   189: dup
    //   190: ldc_w 'Unsupported handle type!'
    //   193: invokespecial <init> : (Ljava/lang/String;)V
    //   196: athrow
    //   197: ishl
    //   198: ior
    //   199: goto -> 1013
    //   202: iadd
    //   203: goto -> 1195
    //   206: ldc_w 1870569439
    //   209: goto -> 387
    //   212: ishr
    //   213: swap
    //   214: iconst_3
    //   215: goto -> 565
    //   218: pop
    //   219: goto -> 435
    //   222: iand
    //   223: iconst_3
    //   224: goto -> 1174
    //   227: ishl
    //   228: ior
    //   229: goto -> 1321
    //   232: ldc_w 1685734660
    //   235: goto -> 992
    //   238: ishl
    //   239: goto -> 661
    //   242: ldc_w -34638341
    //   245: goto -> 1276
    //   248: swap
    //   249: iconst_2
    //   250: ishl
    //   251: ior
    //   252: goto -> 570
    //   255: pop2
    //   256: invokevirtual toString : ()Ljava/lang/String;
    //   259: ldc tlk
    //   261: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   264: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   267: invokevirtual returnType : ()Ljava/lang/Class;
    //   270: astore #7
    //   272: aload_0
    //   273: aload #6
    //   275: aload #5
    //   277: aload #7
    //   279: iload #4
    //   281: goto -> 616
    //   284: ixor
    //   285: goto -> 1257
    //   288: ldc 32768
    //   290: goto -> 728
    //   293: ldc_w 171137645
    //   296: goto -> 1377
    //   299: nop
    //   300: nop
    //   301: nop
    //   302: nop
    //   303: nop
    //   304: athrow
    //   305: dup2
    //   306: invokevirtual charAt : (I)C
    //   309: goto -> 383
    //   312: iadd
    //   313: goto -> 732
    //   316: ishr
    //   317: swap
    //   318: iconst_1
    //   319: goto -> 238
    //   322: pop
    //   323: goto -> 106
    //   326: dup
    //   327: goto -> 665
    //   330: if_icmpge -> 1042
    //   333: goto -> 962
    //   336: ldc_w -1084776032
    //   339: dup_x1
    //   340: goto -> 512
    //   343: dup2
    //   344: invokevirtual charAt : (I)C
    //   347: goto -> 773
    //   350: dup
    //   351: ldc 65408
    //   353: goto -> 484
    //   356: dup
    //   357: goto -> 425
    //   360: iadd
    //   361: goto -> 1332
    //   364: iadd
    //   365: goto -> 84
    //   368: dup
    //   369: goto -> 79
    //   372: iconst_0
    //   373: goto -> 982
    //   376: sipush #146
    //   379: iadd
    //   380: goto -> 924
    //   383: dup
    //   384: goto -> 951
    //   387: iadd
    //   388: goto -> 841
    //   391: bipush #15
    //   393: goto -> 316
    //   396: dup
    //   397: goto -> 527
    //   400: sipush #190
    //   403: goto -> 360
    //   406: ldc_w 88047445
    //   409: isub
    //   410: goto -> 1009
    //   413: if_icmpge -> 255
    //   416: goto -> 15
    //   419: ldc_w 211788000
    //   422: goto -> 889
    //   425: ldc 57344
    //   427: goto -> 144
    //   430: ishl
    //   431: ior
    //   432: goto -> 67
    //   435: ldc_w -2016288996
    //   438: goto -> 336
    //   441: ixor
    //   442: goto -> 986
    //   445: ldc_w 997618660
    //   448: goto -> 735
    //   451: ishr
    //   452: swap
    //   453: bipush #15
    //   455: goto -> 645
    //   458: dup
    //   459: ldc 49152
    //   461: goto -> 552
    //   464: dup
    //   465: goto -> 288
    //   468: astore_0
    //   469: new java/lang/invoke/MutableCallSite
    //   472: dup
    //   473: aload_0
    //   474: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   477: areturn
    //   478: ldc_w 1381439495
    //   481: goto -> 820
    //   484: iand
    //   485: bipush #7
    //   487: goto -> 628
    //   490: ixor
    //   491: goto -> 1168
    //   494: pop
    //   495: goto -> 1246
    //   498: ishl
    //   499: goto -> 724
    //   502: ixor
    //   503: goto -> 1144
    //   506: ldc_w 1536282610
    //   509: goto -> 765
    //   512: iadd
    //   513: ishl
    //   514: goto -> 692
    //   517: ldc_w 1623175789
    //   520: goto -> 1000
    //   523: ior
    //   524: goto -> 1150
    //   527: dup2_x2
    //   528: pop2
    //   529: dup2_x2
    //   530: dup2_x1
    //   531: pop2
    //   532: invokevirtual setCharAt : (IC)V
    //   535: goto -> 494
    //   538: ishr
    //   539: goto -> 1216
    //   542: ldc_w 1032401324
    //   545: goto -> 577
    //   548: ixor
    //   549: goto -> 611
    //   552: iand
    //   553: bipush #14
    //   555: goto -> 9
    //   558: dup2
    //   559: invokevirtual charAt : (I)C
    //   562: goto -> 89
    //   565: ishl
    //   566: ior
    //   567: goto -> 1299
    //   570: sipush #190
    //   573: isub
    //   574: goto -> 458
    //   577: isub
    //   578: goto -> 232
    //   581: isub
    //   582: goto -> 718
    //   585: pop
    //   586: goto -> 558
    //   589: goto -> 893
    //   592: goto -> 172
    //   595: iadd
    //   596: goto -> 445
    //   599: ldc_w 408977689
    //   602: goto -> 996
    //   605: ishr
    //   606: swap
    //   607: iconst_3
    //   608: goto -> 430
    //   611: bipush #91
    //   613: goto -> 910
    //   616: ldc_w 552305246
    //   619: goto -> 1328
    //   622: ldc_w 430860042
    //   625: goto -> 914
    //   628: ishr
    //   629: swap
    //   630: bipush #9
    //   632: goto -> 713
    //   635: iand
    //   636: bipush #13
    //   638: goto -> 212
    //   641: iadd
    //   642: goto -> 478
    //   645: ishl
    //   646: ior
    //   647: goto -> 845
    //   650: ldc_w 171137645
    //   653: goto -> 1020
    //   656: bipush #26
    //   658: goto -> 548
    //   661: ior
    //   662: goto -> 1385
    //   665: dup2_x2
    //   666: pop2
    //   667: dup2_x2
    //   668: dup2_x1
    //   669: pop2
    //   670: invokevirtual setCharAt : (IC)V
    //   673: goto -> 218
    //   676: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   679: goto -> 1028
    //   682: iadd
    //   683: goto -> 1371
    //   686: ishr
    //   687: swap
    //   688: iconst_0
    //   689: goto -> 227
    //   692: iconst_1
    //   693: ior
    //   694: goto -> 930
    //   697: ldc_w 1080995290
    //   700: goto -> 502
    //   703: iand
    //   704: goto -> 849
    //   707: ldc_w 430860042
    //   710: goto -> 490
    //   713: ishl
    //   714: ior
    //   715: goto -> 376
    //   718: ldc_w 1498445013
    //   721: goto -> 1342
    //   724: ior
    //   725: goto -> 656
    //   728: iand
    //   729: goto -> 391
    //   732: goto -> 148
    //   735: ixor
    //   736: goto -> 918
    //   739: i2c
    //   740: goto -> 326
    //   743: bipush #9
    //   745: ishr
    //   746: goto -> 1181
    //   749: isub
    //   750: goto -> 904
    //   753: bipush #14
    //   755: ishr
    //   756: goto -> 248
    //   759: ldc_w 1024667799
    //   762: goto -> 1305
    //   765: ixor
    //   766: goto -> 372
    //   769: iadd
    //   770: goto -> 19
    //   773: bipush #11
    //   775: iadd
    //   776: goto -> 60
    //   779: iadd
    //   780: goto -> 589
    //   783: isub
    //   784: goto -> 542
    //   787: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   790: goto -> 1028
    //   793: ldc 49152
    //   795: iand
    //   796: goto -> 753
    //   799: dup
    //   800: iconst_0
    //   801: goto -> 100
    //   804: ldc_w 881219114
    //   807: goto -> 538
    //   810: dup
    //   811: goto -> 406
    //   814: ldc_w 1188262310
    //   817: goto -> 682
    //   820: ixor
    //   821: goto -> 976
    //   824: bipush #13
    //   826: goto -> 73
    //   829: bipush #39
    //   831: iadd
    //   832: goto -> 1336
    //   835: ldc_w -1180097070
    //   838: goto -> 1267
    //   841: aaload
    //   842: goto -> 1346
    //   845: i2c
    //   846: goto -> 1353
    //   849: bipush #13
    //   851: goto -> 1210
    //   854: swap
    //   855: dup
    //   856: invokevirtual length : ()I
    //   859: swap
    //   860: dup_x2
    //   861: pop
    //   862: goto -> 164
    //   865: getstatic tlk.fob : [Ljava/lang/invoke/MethodHandle;
    //   868: iload #10
    //   870: goto -> 707
    //   873: iand
    //   874: bipush #13
    //   876: goto -> 605
    //   879: dup2
    //   880: goto -> 413
    //   883: ldc_w 1685734660
    //   886: goto -> 641
    //   889: iadd
    //   890: goto -> 650
    //   893: swap
    //   894: dup
    //   895: invokevirtual length : ()I
    //   898: swap
    //   899: dup_x2
    //   900: pop
    //   901: goto -> 879
    //   904: ldc_w 1285010726
    //   907: goto -> 958
    //   910: isub
    //   911: goto -> 464
    //   914: ixor
    //   915: goto -> 517
    //   918: ldc_w 211788000
    //   921: goto -> 1202
    //   924: dup
    //   925: ldc 57344
    //   927: goto -> 873
    //   930: ldc_w -67159331
    //   933: iand
    //   934: goto -> 312
    //   937: ldc_w 622012237
    //   940: goto -> 1024
    //   943: isub
    //   944: goto -> 883
    //   947: iadd
    //   948: goto -> 1309
    //   951: ldc_w 65024
    //   954: iand
    //   955: goto -> 743
    //   958: isub
    //   959: goto -> 937
    //   962: pop
    //   963: goto -> 343
    //   966: dup2
    //   967: goto -> 1069
    //   970: ldc_w 740982
    //   973: goto -> 1287
    //   976: ldc_w 581077620
    //   979: goto -> 595
    //   982: ior
    //   983: goto -> 599
    //   986: ldc_w 581077620
    //   989: goto -> 947
    //   992: iadd
    //   993: goto -> 1162
    //   996: iand
    //   997: goto -> 854
    //   1000: isub
    //   1001: goto -> 1365
    //   1004: iand
    //   1005: iconst_5
    //   1006: goto -> 93
    //   1009: iushr
    //   1010: goto -> 970
    //   1013: sipush #200
    //   1016: ixor
    //   1017: goto -> 1226
    //   1020: iadd
    //   1021: goto -> 206
    //   1024: ixor
    //   1025: goto -> 759
    //   1028: iload #11
    //   1030: ifeq -> 1092
    //   1033: goto -> 592
    //   1036: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1039: goto -> 1028
    //   1042: pop2
    //   1043: invokevirtual toString : ()Ljava/lang/String;
    //   1046: astore #5
    //   1048: aload_3
    //   1049: iconst_2
    //   1050: aaload
    //   1051: checkcast java/lang/String
    //   1054: new java/lang/StringBuilder
    //   1057: dup
    //   1058: dup2_x1
    //   1059: pop2
    //   1060: invokespecial <init> : (Ljava/lang/String;)V
    //   1063: ldc_w -1259902943
    //   1066: goto -> 810
    //   1069: if_icmpge -> 24
    //   1072: goto -> 585
    //   1075: iconst_0
    //   1076: istore #11
    //   1078: aload_3
    //   1079: iconst_4
    //   1080: aaload
    //   1081: checkcast java/lang/Integer
    //   1084: invokevirtual intValue : ()I
    //   1087: istore #10
    //   1089: goto -> 865
    //   1092: dup
    //   1093: getstatic tlk.fob : [Ljava/lang/invoke/MethodHandle;
    //   1096: swap
    //   1097: iload #10
    //   1099: goto -> 622
    //   1102: lookupswitch default -> 186, 20142974 -> 1156, 933204179 -> 1036, 1183392659 -> 787, 1512828328 -> 676
    //   1144: ldc_w 821579651
    //   1147: goto -> 581
    //   1150: sipush #188
    //   1153: goto -> 364
    //   1156: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1159: goto -> 1028
    //   1162: ldc_w 1381439495
    //   1165: goto -> 441
    //   1168: ldc_w 1623175789
    //   1171: goto -> 783
    //   1174: ishr
    //   1175: swap
    //   1176: bipush #13
    //   1178: goto -> 197
    //   1181: swap
    //   1182: bipush #7
    //   1184: ishl
    //   1185: goto -> 523
    //   1188: goto -> 112
    //   1191: ishl
    //   1192: goto -> 168
    //   1195: goto -> 854
    //   1198: iadd
    //   1199: goto -> 400
    //   1202: iadd
    //   1203: goto -> 293
    //   1206: isub
    //   1207: goto -> 368
    //   1210: ishr
    //   1211: swap
    //   1212: iconst_3
    //   1213: goto -> 1191
    //   1216: ldc_w 51071
    //   1219: goto -> 1381
    //   1222: pop
    //   1223: goto -> 1188
    //   1226: dup
    //   1227: ldc_w 65534
    //   1230: goto -> 1294
    //   1233: ldc_w -1409907141
    //   1236: iushr
    //   1237: goto -> 1240
    //   1240: bipush #22
    //   1242: ixor
    //   1243: goto -> 202
    //   1246: ldc_w 52296240
    //   1249: goto -> 804
    //   1252: iconst_1
    //   1253: isub
    //   1254: goto -> 350
    //   1257: ldc_w 1256588403
    //   1260: goto -> 749
    //   1263: ixor
    //   1264: goto -> 419
    //   1267: ior
    //   1268: goto -> 242
    //   1271: ishl
    //   1272: ior
    //   1273: goto -> 829
    //   1276: ixor
    //   1277: goto -> 893
    //   1280: dup
    //   1281: ldc_w 65528
    //   1284: goto -> 222
    //   1287: ixor
    //   1288: goto -> 148
    //   1291: goto -> 1075
    //   1294: iand
    //   1295: iconst_1
    //   1296: goto -> 451
    //   1299: bipush #116
    //   1301: isub
    //   1302: goto -> 799
    //   1305: isub
    //   1306: goto -> 1102
    //   1309: ldc_w 997618660
    //   1312: goto -> 1263
    //   1315: ldc_w 1870569439
    //   1318: goto -> 769
    //   1321: dup
    //   1322: ldc_w 65504
    //   1325: goto -> 1004
    //   1328: ixor
    //   1329: goto -> 697
    //   1332: i2c
    //   1333: goto -> 396
    //   1336: bipush #37
    //   1338: iadd
    //   1339: goto -> 1252
    //   1342: ixor
    //   1343: goto -> 814
    //   1346: dup
    //   1347: ifnonnull -> 1028
    //   1350: goto -> 1222
    //   1353: dup
    //   1354: dup2_x2
    //   1355: pop2
    //   1356: dup2_x2
    //   1357: dup2_x1
    //   1358: pop2
    //   1359: invokevirtual setCharAt : (IC)V
    //   1362: goto -> 322
    //   1365: ldc_w 1032401324
    //   1368: goto -> 943
    //   1371: ldc_w 1604334719
    //   1374: goto -> 284
    //   1377: iadd
    //   1378: goto -> 1315
    //   1381: ixor
    //   1382: goto -> 779
    //   1385: bipush #6
    //   1387: goto -> 1198
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\tlk.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */