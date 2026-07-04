import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_1792;

public class gy extends usf {
  public hq rd;
  
  public dc wb;
  
  public gr ks;
  
  public dc oht;
  
  public gr wxi;
  
  public dc va;
  
  public boolean at;
  
  public boolean tg;
  
  public boolean li;
  
  public int dk;
  
  public int nm;
  
  public int fjh;
  
  public int fd;
  
  public static final MethodHandle[] zmg = new MethodHandle[(0x704D73BF & 0xC1CF6091 | 0xA) & 0x10B29BFF];
  
  public gy() {
    // Byte code:
    //   0: goto -> 903
    //   3: swap
    //   4: ldc -368592397
    //   6: ldc -1309620222
    //   8: ldc 874948131
    //   10: iand
    //   11: ishl
    //   12: iconst_3
    //   13: ior
    //   14: ldc 1350637579
    //   16: iand
    //   17: dup2
    //   18: if_icmpge -> 998
    //   21: pop
    //   22: dup2
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   28: iconst_1
    //   29: iadd
    //   30: dup
    //   31: ldc 61440
    //   33: iand
    //   34: bipush #12
    //   36: ishr
    //   37: swap
    //   38: iconst_4
    //   39: ishl
    //   40: ior
    //   41: sipush #178
    //   44: isub
    //   45: sipush #191
    //   48: iadd
    //   49: dup
    //   50: ldc 65528
    //   52: iand
    //   53: iconst_3
    //   54: ishr
    //   55: swap
    //   56: bipush #13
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
    //   73: ldc 585418472
    //   75: dup
    //   76: iand
    //   77: iconst_1
    //   78: ior
    //   79: ldc -671008767
    //   81: iand
    //   82: iadd
    //   83: swap
    //   84: goto -> 3
    //   87: pop2
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   98: putfield wxi : Lgr;
    //   101: aload_0
    //   102: ldc 816861598
    //   104: ldc -1302321227
    //   106: iushr
    //   107: sipush #389
    //   110: ixor
    //   111: ldc '㭜啜䭜䝜╜ꍟड़㭜䅜䭜'
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   118: checkcast java/lang/StringBuilder
    //   121: goto -> 664
    //   124: swap
    //   125: ldc -468162770
    //   127: ldc -2010876979
    //   129: isub
    //   130: bipush #12
    //   132: ior
    //   133: ldc 537658524
    //   135: iand
    //   136: dup2
    //   137: if_icmpge -> 1131
    //   140: pop
    //   141: dup2
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   147: bipush #30
    //   149: isub
    //   150: dup
    //   151: ldc 65528
    //   153: iand
    //   154: iconst_3
    //   155: ishr
    //   156: swap
    //   157: bipush #13
    //   159: ishl
    //   160: ior
    //   161: bipush #51
    //   163: isub
    //   164: dup
    //   165: ldc 65024
    //   167: iand
    //   168: bipush #9
    //   170: ishr
    //   171: swap
    //   172: bipush #7
    //   174: ishl
    //   175: ior
    //   176: sipush #208
    //   179: iadd
    //   180: i2c
    //   181: dup
    //   182: dup2_x2
    //   183: pop2
    //   184: dup2_x2
    //   185: dup2_x1
    //   186: pop2
    //   187: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   192: pop
    //   193: ldc -196836167
    //   195: ldc -1870550887
    //   197: ldc 240160332
    //   199: imul
    //   200: ior
    //   201: iconst_1
    //   202: ior
    //   203: ldc 2097153
    //   205: iand
    //   206: iadd
    //   207: swap
    //   208: goto -> 124
    //   211: swap
    //   212: ldc 133686486
    //   214: ldc -1802766796
    //   216: iushr
    //   217: bipush #115
    //   219: ixor
    //   220: dup2
    //   221: if_icmpge -> 857
    //   224: pop
    //   225: dup2
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   231: bipush #22
    //   233: isub
    //   234: dup
    //   235: ldc 65024
    //   237: iand
    //   238: bipush #9
    //   240: ishr
    //   241: swap
    //   242: bipush #7
    //   244: ishl
    //   245: ior
    //   246: sipush #215
    //   249: iadd
    //   250: bipush #25
    //   252: iadd
    //   253: sipush #158
    //   256: ixor
    //   257: i2c
    //   258: dup
    //   259: dup2_x2
    //   260: pop2
    //   261: dup2_x2
    //   262: dup2_x1
    //   263: pop2
    //   264: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   269: pop
    //   270: ldc 1146046337
    //   272: ldc 1974622762
    //   274: isub
    //   275: iconst_1
    //   276: ior
    //   277: ldc 6422665
    //   279: iand
    //   280: iadd
    //   281: swap
    //   282: goto -> 211
    //   285: aload_0
    //   286: ldc -941786736
    //   288: ldc 751122878
    //   290: iand
    //   291: iconst_0
    //   292: ior
    //   293: ldc 1627914848
    //   295: iand
    //   296: ldc '࠭഍ྭญໍಭҍ૭๭ಭຍ'
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   303: checkcast java/lang/StringBuilder
    //   306: goto -> 478
    //   309: swap
    //   310: ldc 704497869
    //   312: dup
    //   313: ixor
    //   314: bipush #75
    //   316: ixor
    //   317: dup2
    //   318: if_icmpge -> 87
    //   321: pop
    //   322: dup2
    //   323: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   328: dup
    //   329: ldc 65504
    //   331: iand
    //   332: iconst_5
    //   333: ishr
    //   334: swap
    //   335: bipush #11
    //   337: ishl
    //   338: ior
    //   339: sipush #174
    //   342: isub
    //   343: dup
    //   344: ldc 65024
    //   346: iand
    //   347: bipush #9
    //   349: ishr
    //   350: swap
    //   351: bipush #7
    //   353: ishl
    //   354: ior
    //   355: bipush #77
    //   357: ixor
    //   358: sipush #210
    //   361: ixor
    //   362: i2c
    //   363: dup
    //   364: dup2_x2
    //   365: pop2
    //   366: dup2_x2
    //   367: dup2_x1
    //   368: pop2
    //   369: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   374: pop
    //   375: ldc -1155589161
    //   377: ldc -1428215038
    //   379: dup
    //   380: ishl
    //   381: ishl
    //   382: iconst_1
    //   383: ior
    //   384: ldc 536881331
    //   386: iand
    //   387: iadd
    //   388: swap
    //   389: goto -> 309
    //   392: pop2
    //   393: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   398: dconst_0
    //   399: ldc2_w 20.0
    //   402: dconst_0
    //   403: dconst_1
    //   404: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   409: checkcast dc
    //   412: putfield wb : Ldc;
    //   415: aload_0
    //   416: ldc -188971431
    //   418: ldc -908969877
    //   420: iand
    //   421: ldc -1064304567
    //   423: ixor
    //   424: ldc '뀧뀹뀲〸뀯〲『〟뀮뀯뀳'
    //   426: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   431: checkcast java/lang/StringBuilder
    //   434: goto -> 3
    //   437: pop2
    //   438: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   443: dconst_1
    //   444: ldc2_w 9.0
    //   447: ldc2_w 9.0
    //   450: dconst_1
    //   451: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   456: checkcast dc
    //   459: ldc 1846473479
    //   461: dup
    //   462: ixor
    //   463: iconst_0
    //   464: ixor
    //   465: ldc '݌ӴӜӠިӨӠҜҐҜӠӠҜҘިҜӸӌӘӠҬިӤӸӴӘ'
    //   467: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   472: checkcast java/lang/StringBuilder
    //   475: goto -> 906
    //   478: swap
    //   479: ldc 2068131529
    //   481: ldc -1306232596
    //   483: iushr
    //   484: ldc 504921
    //   486: ixor
    //   487: dup2
    //   488: if_icmpge -> 1310
    //   491: pop
    //   492: dup2
    //   493: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   498: sipush #162
    //   501: ixor
    //   502: sipush #174
    //   505: ixor
    //   506: sipush #212
    //   509: ixor
    //   510: bipush #85
    //   512: ixor
    //   513: dup
    //   514: ldc 65504
    //   516: iand
    //   517: iconst_5
    //   518: ishr
    //   519: swap
    //   520: bipush #11
    //   522: ishl
    //   523: ior
    //   524: i2c
    //   525: dup
    //   526: dup2_x2
    //   527: pop2
    //   528: dup2_x2
    //   529: dup2_x1
    //   530: pop2
    //   531: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   536: pop
    //   537: ldc -1631574530
    //   539: dup
    //   540: ior
    //   541: iconst_1
    //   542: ior
    //   543: ldc 555143681
    //   545: iand
    //   546: iadd
    //   547: swap
    //   548: goto -> 478
    //   551: pop2
    //   552: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   557: iconst_m1
    //   558: <illegal opcode> JNT : ()Lyb;
    //   563: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   566: aload_0
    //   567: ldc 1060814183
    //   569: ldc -568246069
    //   571: ldc -414907767
    //   573: imul
    //   574: ishr
    //   575: ldc 132601772
    //   577: ixor
    //   578: ldc 'ᨖถḖᘖ鸕찕ᘖ'
    //   580: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   585: checkcast java/lang/StringBuilder
    //   588: goto -> 211
    //   591: swap
    //   592: ldc -512093833
    //   594: dup
    //   595: iushr
    //   596: bipush #12
    //   598: ior
    //   599: ldc 1066531389
    //   601: iand
    //   602: dup2
    //   603: if_icmpge -> 741
    //   606: pop
    //   607: dup2
    //   608: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   613: sipush #241
    //   616: iadd
    //   617: sipush #214
    //   620: iadd
    //   621: dup
    //   622: ldc 65532
    //   624: iand
    //   625: iconst_2
    //   626: ishr
    //   627: swap
    //   628: bipush #14
    //   630: ishl
    //   631: ior
    //   632: bipush #18
    //   634: isub
    //   635: bipush #57
    //   637: iadd
    //   638: i2c
    //   639: dup
    //   640: dup2_x2
    //   641: pop2
    //   642: dup2_x2
    //   643: dup2_x1
    //   644: pop2
    //   645: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   650: pop
    //   651: ldc -276305770
    //   653: ldc 1087395392
    //   655: iadd
    //   656: ldc 811089623
    //   658: ixor
    //   659: iadd
    //   660: swap
    //   661: goto -> 591
    //   664: swap
    //   665: ldc -552901239
    //   667: dup
    //   668: iushr
    //   669: bipush #11
    //   671: ior
    //   672: ldc -327139249
    //   674: iand
    //   675: dup2
    //   676: if_icmpge -> 437
    //   679: pop
    //   680: dup2
    //   681: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   686: sipush #154
    //   689: ixor
    //   690: bipush #116
    //   692: isub
    //   693: sipush #175
    //   696: iadd
    //   697: dup
    //   698: ldc 65024
    //   700: iand
    //   701: bipush #9
    //   703: ishr
    //   704: swap
    //   705: bipush #7
    //   707: ishl
    //   708: ior
    //   709: bipush #50
    //   711: isub
    //   712: i2c
    //   713: dup
    //   714: dup2_x2
    //   715: pop2
    //   716: dup2_x2
    //   717: dup2_x1
    //   718: pop2
    //   719: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   724: pop
    //   725: ldc -1555837680
    //   727: ldc -986701058
    //   729: ldc -447807351
    //   731: ior
    //   732: imul
    //   733: ldc -1397398799
    //   735: ixor
    //   736: iadd
    //   737: swap
    //   738: goto -> 664
    //   741: pop2
    //   742: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   747: dconst_0
    //   748: ldc2_w 20.0
    //   751: dconst_0
    //   752: dconst_1
    //   753: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   758: checkcast dc
    //   761: putfield oht : Ldc;
    //   764: aload_0
    //   765: ldc -521353322
    //   767: dup
    //   768: iushr
    //   769: iconst_0
    //   770: ior
    //   771: ldc 884720656
    //   773: iand
    //   774: ldc 'ư熰憯ᆫ冰ưᆫ䆰톯ư冰'
    //   776: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   781: checkcast java/lang/StringBuilder
    //   784: goto -> 124
    //   787: swap
    //   788: ldc -109654100
    //   790: ldc 1436080223
    //   792: iushr
    //   793: bipush #80
    //   795: ixor
    //   796: dup2
    //   797: if_icmpge -> 551
    //   800: pop
    //   801: dup2
    //   802: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   807: iconst_0
    //   808: iadd
    //   809: bipush #118
    //   811: isub
    //   812: sipush #229
    //   815: isub
    //   816: dup
    //   817: ldc 57344
    //   819: iand
    //   820: bipush #13
    //   822: ishr
    //   823: swap
    //   824: iconst_3
    //   825: ishl
    //   826: ior
    //   827: bipush #13
    //   829: ixor
    //   830: i2c
    //   831: dup
    //   832: dup2_x2
    //   833: pop2
    //   834: dup2_x2
    //   835: dup2_x1
    //   836: pop2
    //   837: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   842: pop
    //   843: ldc 1715618358
    //   845: dup
    //   846: ixor
    //   847: iconst_1
    //   848: ior
    //   849: ldc 1814442519
    //   851: iand
    //   852: iadd
    //   853: swap
    //   854: goto -> 787
    //   857: pop2
    //   858: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   863: bipush #71
    //   865: iconst_0
    //   866: <illegal opcode> JNT : (Ljava/lang/Object;IZ)Ljava/lang/Object;
    //   871: checkcast hq
    //   874: putfield rd : Lhq;
    //   877: aload_0
    //   878: ldc_w -983010151
    //   881: ldc_w -2103097345
    //   884: iadd
    //   885: ldc_w 1208859800
    //   888: ixor
    //   889: ldc_w '࿵ᠵ᧵᜵ᴵ'
    //   892: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   897: checkcast java/lang/StringBuilder
    //   900: goto -> 1043
    //   903: goto -> 285
    //   906: swap
    //   907: ldc_w 1008700449
    //   910: dup
    //   911: ixor
    //   912: bipush #26
    //   914: ixor
    //   915: dup2
    //   916: if_icmpge -> 1170
    //   919: pop
    //   920: dup2
    //   921: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   926: dup
    //   927: ldc_w 65520
    //   930: iand
    //   931: iconst_4
    //   932: ishr
    //   933: swap
    //   934: bipush #12
    //   936: ishl
    //   937: ior
    //   938: dup
    //   939: ldc_w 32768
    //   942: iand
    //   943: bipush #15
    //   945: ishr
    //   946: swap
    //   947: iconst_1
    //   948: ishl
    //   949: ior
    //   950: sipush #215
    //   953: ixor
    //   954: dup
    //   955: ldc_w 32768
    //   958: iand
    //   959: bipush #15
    //   961: ishr
    //   962: swap
    //   963: iconst_1
    //   964: ishl
    //   965: ior
    //   966: bipush #36
    //   968: isub
    //   969: i2c
    //   970: dup
    //   971: dup2_x2
    //   972: pop2
    //   973: dup2_x2
    //   974: dup2_x1
    //   975: pop2
    //   976: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   981: pop
    //   982: ldc_w 2057746028
    //   985: ldc_w -241927830
    //   988: imul
    //   989: ldc_w -1213164359
    //   992: ixor
    //   993: iadd
    //   994: swap
    //   995: goto -> 906
    //   998: pop2
    //   999: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1004: iconst_1
    //   1005: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1010: checkcast gr
    //   1013: putfield ks : Lgr;
    //   1016: aload_0
    //   1017: ldc_w -754198291
    //   1020: dup
    //   1021: ldc_w 936357484
    //   1024: iushr
    //   1025: ishr
    //   1026: bipush #-2
    //   1028: ixor
    //   1029: ldc_w 'ﻩｹａｭＩ］︠ﺭＱｍＡﾁ'
    //   1032: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1037: checkcast java/lang/StringBuilder
    //   1040: goto -> 591
    //   1043: swap
    //   1044: ldc_w -1123552941
    //   1047: ldc_w 1656882514
    //   1050: iand
    //   1051: ldc_w 537002327
    //   1054: ixor
    //   1055: dup2
    //   1056: if_icmpge -> 392
    //   1059: pop
    //   1060: dup2
    //   1061: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1066: bipush #99
    //   1068: isub
    //   1069: dup
    //   1070: iconst_0
    //   1071: iand
    //   1072: bipush #16
    //   1074: ishr
    //   1075: swap
    //   1076: iconst_0
    //   1077: ishl
    //   1078: ior
    //   1079: sipush #229
    //   1082: iadd
    //   1083: sipush #137
    //   1086: iadd
    //   1087: dup
    //   1088: ldc_w 65472
    //   1091: iand
    //   1092: bipush #6
    //   1094: ishr
    //   1095: swap
    //   1096: bipush #10
    //   1098: ishl
    //   1099: ior
    //   1100: i2c
    //   1101: dup
    //   1102: dup2_x2
    //   1103: pop2
    //   1104: dup2_x2
    //   1105: dup2_x1
    //   1106: pop2
    //   1107: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1112: pop
    //   1113: ldc_w 1122178970
    //   1116: ldc_w -1717001636
    //   1119: iand
    //   1120: iconst_1
    //   1121: ior
    //   1122: ldc_w 1111581955
    //   1125: iand
    //   1126: iadd
    //   1127: swap
    //   1128: goto -> 1043
    //   1131: pop2
    //   1132: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1137: iconst_1
    //   1138: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1143: checkcast gr
    //   1146: ldc_w 1196724301
    //   1149: ldc_w 947532475
    //   1152: iushr
    //   1153: bipush #8
    //   1155: ixor
    //   1156: ldc_w '闵嗾헯闾헼闹헺嗻闿헯闽ᗻ헯嗼ᗼ헺헯闽嗼헯헽ᗼ헺嗿闿嗻헯闽헺헯ᗺ闽헼헼헯闼ᗼ嗺闾헯闽헺헯嗾嗻ᗼ闼헯闽嗼嗺闾嗼헺ᗼ嗻闹헯헺ᗼ헯헻嗻闾嗾闾嗻嗻闾헾헯ᗻ헼ᗼ헺'
    //   1159: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1164: checkcast java/lang/StringBuilder
    //   1167: goto -> 309
    //   1170: pop2
    //   1171: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1176: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   1181: putfield va : Ldc;
    //   1184: aload_0
    //   1185: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1190: aload_0
    //   1191: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1196: dup
    //   1197: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1202: pop
    //   1203: <illegal opcode> get : (Lgr;)Ljava/util/function/Supplier;
    //   1208: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   1213: pop
    //   1214: aload_0
    //   1215: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1220: aload_0
    //   1221: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1226: dup
    //   1227: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1232: pop
    //   1233: <illegal opcode> get : (Lgr;)Ljava/util/function/Supplier;
    //   1238: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   1243: pop
    //   1244: aload_0
    //   1245: bipush #6
    //   1247: anewarray qee
    //   1250: dup
    //   1251: iconst_0
    //   1252: aload_0
    //   1253: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   1258: aastore
    //   1259: dup
    //   1260: iconst_1
    //   1261: aload_0
    //   1262: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1267: aastore
    //   1268: dup
    //   1269: iconst_2
    //   1270: aload_0
    //   1271: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1276: aastore
    //   1277: dup
    //   1278: iconst_3
    //   1279: aload_0
    //   1280: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1285: aastore
    //   1286: dup
    //   1287: iconst_4
    //   1288: aload_0
    //   1289: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1294: aastore
    //   1295: dup
    //   1296: iconst_5
    //   1297: aload_0
    //   1298: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1303: aastore
    //   1304: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   1309: return
    //   1310: pop2
    //   1311: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1316: ldc_w 2039042279
    //   1319: ldc_w -579632770
    //   1322: ixor
    //   1323: iconst_0
    //   1324: ior
    //   1325: ldc_w 1392848388
    //   1328: iand
    //   1329: ldc_w '셦Ũ腨ŧⅧŨ셪셪Ⅷ腩ꅠ셪䅪腨ꅪꅠŨⅪ䅪ŨŨ慧ꅠ腨慧ꅠŤⅧ腩Ⅺ腨ꅠ腨慧Ⅸꅠ腨ꅠ셤ꅧŨ셪ⅪꅪⅧ腨ⅪŨꅠ䅪腧Ⅺꅧꅠ腨ꅠ셨䅧慧慨腧䅨Ū腨ⅧŨꅠ셧Ũ腩腧慧Ⅸ腧慧䅨'
    //   1332: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1337: checkcast java/lang/StringBuilder
    //   1340: goto -> 787
  }
  
  public void mg() {
    // Byte code:
    //   0: goto -> 16
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: aload_0
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   15: return
    //   16: goto -> 3
  }
  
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
    //   0: goto -> 854
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lhq;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   14: <illegal opcode> JNT : (I)Z
    //   19: ifeq -> 701
    //   22: aload_0
    //   23: iconst_1
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   29: aload_0
    //   30: iconst_4
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   36: goto -> 701
    //   39: iload #6
    //   41: ldc_w 2081069271
    //   44: ixor
    //   45: ldc_w 2033252864
    //   48: ixor
    //   49: ldc_w 1293901696
    //   52: ixor
    //   53: ldc_w 730105725
    //   56: ixor
    //   57: ldc_w 924977447
    //   60: ixor
    //   61: ldc_w 141141717
    //   64: ixor
    //   65: lookupswitch default -> 1027, -1391298153 -> 788, 102389464 -> 657, 503350213 -> 1027, 1066840359 -> 3, 1107365575 -> 199, 1263401793 -> 1026, 1273782832 -> 132
    //   132: aload_0
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   143: ifnonnull -> 234
    //   146: return
    //   147: ldc_w 1452641973
    //   150: ldc_w 1785736547
    //   153: dup
    //   154: iadd
    //   155: iadd
    //   156: ldc_w 336813768
    //   159: ior
    //   160: ldc_w 343670472
    //   163: iand
    //   164: istore #6
    //   166: goto -> 328
    //   169: ldc_w -1613825798
    //   172: ldc_w -1470594941
    //   175: ldc_w 1218049446
    //   178: imul
    //   179: ixor
    //   180: ldc_w 1706982855
    //   183: ixor
    //   184: istore #6
    //   186: goto -> 328
    //   189: aload_0
    //   190: iconst_1
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   196: goto -> 493
    //   199: aload_0
    //   200: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   205: aload_0
    //   206: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   216: if_icmpge -> 529
    //   219: aload_0
    //   220: dup
    //   221: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   226: iconst_1
    //   227: iadd
    //   228: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   233: return
    //   234: ldc_w 2020850681
    //   237: dup
    //   238: ishr
    //   239: ldc_w 1122670101
    //   242: ior
    //   243: ldc_w 1861941023
    //   246: iand
    //   247: istore #6
    //   249: goto -> 39
    //   252: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   257: goto -> 559
    //   260: iload #6
    //   262: ldc_w 1305145698
    //   265: ixor
    //   266: ldc_w 2101266581
    //   269: ixor
    //   270: ldc_w 1673709414
    //   273: ixor
    //   274: ldc_w 1335038791
    //   277: isub
    //   278: ldc_w 1007942651
    //   281: iadd
    //   282: ldc_w 734347047
    //   285: iadd
    //   286: lookupswitch default -> 404, -1844632891 -> 404, -1493595813 -> 417, 1766257905 -> 599, 1847085312 -> 891
    //   328: iload #6
    //   330: ldc_w 2110267441
    //   333: iadd
    //   334: ldc_w 1949474134
    //   337: iadd
    //   338: ldc_w 990367218
    //   341: iadd
    //   342: ldc_w 645206622
    //   345: iadd
    //   346: ldc_w 736318134
    //   349: iadd
    //   350: ldc_w 1839732745
    //   353: ixor
    //   354: lookupswitch default -> 549, -1784791211 -> 189, -1687606053 -> 988, -1197493191 -> 715, -26806436 -> 549, 565760200 -> 882
    //   404: iload #4
    //   406: iconst_m1
    //   407: if_icmpne -> 635
    //   410: aload_0
    //   411: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   416: return
    //   417: aload_0
    //   418: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   423: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   428: aload_0
    //   429: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   434: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   439: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   444: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   449: iload #4
    //   451: aload_0
    //   452: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   457: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   462: iconst_1
    //   463: isub
    //   464: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   469: aload_0
    //   470: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   475: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   480: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   485: aload_0
    //   486: iconst_0
    //   487: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   492: return
    //   493: ldc_w 978021784
    //   496: ldc_w -116015365
    //   499: ixor
    //   500: ldc_w 1421912450
    //   503: ior
    //   504: ldc_w 1977466803
    //   507: iand
    //   508: istore #6
    //   510: goto -> 328
    //   513: ldc_w -1509351123
    //   516: ldc_w -1671268087
    //   519: ishl
    //   520: ldc_w 212418847
    //   523: ixor
    //   524: istore #6
    //   526: goto -> 39
    //   529: ldc_w 1698353120
    //   532: ldc_w -1986242115
    //   535: iadd
    //   536: ldc_w 1377846016
    //   539: ior
    //   540: ldc_w 1542509376
    //   543: iand
    //   544: istore #6
    //   546: goto -> 39
    //   549: iconst_m1
    //   550: istore #4
    //   552: bipush #9
    //   554: istore #5
    //   556: goto -> 972
    //   559: astore_3
    //   560: aload_0
    //   561: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   566: ifne -> 493
    //   569: aload_3
    //   570: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   575: ifne -> 169
    //   578: aload_0
    //   579: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   584: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   589: ifne -> 147
    //   592: aload_0
    //   593: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   598: return
    //   599: iinc #5, 1
    //   602: goto -> 972
    //   605: ldc_w -623640877
    //   608: dup
    //   609: ior
    //   610: ldc_w 375793383
    //   613: ixor
    //   614: istore #6
    //   616: goto -> 328
    //   619: ldc_w -1932130681
    //   622: ldc_w 933275354
    //   625: ishr
    //   626: ldc_w -2003190874
    //   629: ixor
    //   630: istore #6
    //   632: goto -> 328
    //   635: ldc_w 1002602278
    //   638: dup
    //   639: ldc_w 651552329
    //   642: iushr
    //   643: ior
    //   644: ldc_w -981465840
    //   647: ior
    //   648: ldc_w -578445551
    //   651: iand
    //   652: istore #6
    //   654: goto -> 260
    //   657: aload_0
    //   658: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   663: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   668: <illegal opcode> JNT : ()Lnet/minecraft/class_1304;
    //   673: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   678: astore_2
    //   679: aload_2
    //   680: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   685: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   690: ifeq -> 252
    //   693: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   698: goto -> 559
    //   701: ldc_w -1396743171
    //   704: dup
    //   705: isub
    //   706: ldc_w -235377585
    //   709: ixor
    //   710: istore #6
    //   712: goto -> 39
    //   715: aload_0
    //   716: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   721: ifne -> 619
    //   724: aload_0
    //   725: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   730: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   735: aload_0
    //   736: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   741: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   746: <illegal opcode> JNT : ()Lnet/minecraft/class_1268;
    //   751: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_1269;
    //   756: pop
    //   757: aload_0
    //   758: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   763: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   768: <illegal opcode> JNT : ()Lnet/minecraft/class_1268;
    //   773: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   778: aload_0
    //   779: iconst_1
    //   780: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   785: goto -> 619
    //   788: aload_0
    //   789: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   794: ifeq -> 1053
    //   797: aload_0
    //   798: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   803: iconst_m1
    //   804: if_icmpne -> 513
    //   807: aload_0
    //   808: aload_0
    //   809: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   814: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   819: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   824: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   829: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   834: goto -> 513
    //   837: ldc_w 770896622
    //   840: ldc_w 1911916798
    //   843: swap
    //   844: ior
    //   845: ldc_w 2143406457
    //   848: ixor
    //   849: istore #6
    //   851: goto -> 260
    //   854: ldc_w -1274020741
    //   857: istore #6
    //   859: goto -> 1011
    //   862: ldc_w -1647199942
    //   865: ldc_w 1307342725
    //   868: iand
    //   869: ldc_w 369510376
    //   872: ior
    //   873: ldc_w -1758494743
    //   876: iand
    //   877: istore #6
    //   879: goto -> 39
    //   882: aload_0
    //   883: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   888: goto -> 1053
    //   891: iload #5
    //   893: bipush #35
    //   895: if_icmpge -> 942
    //   898: aload_3
    //   899: aload_0
    //   900: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   905: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   910: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   915: iload #5
    //   917: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   922: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   927: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   932: ifeq -> 837
    //   935: iload #5
    //   937: istore #4
    //   939: goto -> 942
    //   942: ldc_w -1937119722
    //   945: ldc_w -268633864
    //   948: iushr
    //   949: ldc_w 720372983
    //   952: ixor
    //   953: istore #6
    //   955: goto -> 260
    //   958: ldc_w -1289655287
    //   961: dup
    //   962: iand
    //   963: ldc_w -799160074
    //   966: ixor
    //   967: istore #6
    //   969: goto -> 39
    //   972: ldc_w 1621503143
    //   975: ldc_w 548516474
    //   978: isub
    //   979: ldc_w 957392281
    //   982: ixor
    //   983: istore #6
    //   985: goto -> 260
    //   988: aload_0
    //   989: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   994: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   999: ifeq -> 605
    //   1002: aload_0
    //   1003: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   1008: goto -> 1053
    //   1011: aload_0
    //   1012: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1017: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   1022: ifnull -> 862
    //   1025: return
    //   1026: return
    //   1027: aload_0
    //   1028: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1033: ifle -> 958
    //   1036: aload_0
    //   1037: dup
    //   1038: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1043: iconst_1
    //   1044: isub
    //   1045: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1050: goto -> 701
    //   1053: ldc_w 535040361
    //   1056: ldc_w -104333028
    //   1059: imul
    //   1060: ldc_w 128315025
    //   1063: ior
    //   1064: ldc_w 1470623385
    //   1067: iand
    //   1068: istore #6
    //   1070: goto -> 39
  }
  
  public void st() {
    // Byte code:
    //   0: goto -> 56
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: <illegal opcode> JNT : (I)V
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   20: return
    //   21: aload_0
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   27: aload_0
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   38: if_icmpge -> 3
    //   41: aload_0
    //   42: dup
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   48: iconst_1
    //   49: iadd
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   55: return
    //   56: goto -> 21
  }
  
  public void vw() {
    // Byte code:
    //   0: goto -> 46
    //   3: aload_0
    //   4: iconst_m1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   10: aload_0
    //   11: iconst_0
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   17: aload_0
    //   18: iconst_0
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   24: aload_0
    //   25: iconst_0
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   31: aload_0
    //   32: iconst_0
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   38: aload_0
    //   39: iconst_0
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   45: return
    //   46: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 810
    //   3: ishr
    //   4: swap
    //   5: iconst_5
    //   6: goto -> 1107
    //   9: iadd
    //   10: goto -> 601
    //   13: ldc_w 482445841
    //   16: goto -> 497
    //   19: ldc_w 65408
    //   22: goto -> 406
    //   25: aload_0
    //   26: aload #7
    //   28: aload #5
    //   30: aload #6
    //   32: ldc gy
    //   34: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   37: goto -> 1234
    //   40: ldc_w 659017220
    //   43: goto -> 204
    //   46: iadd
    //   47: goto -> 393
    //   50: sipush #138
    //   53: goto -> 349
    //   56: ior
    //   57: goto -> 955
    //   60: dup
    //   61: ifnonnull -> 1234
    //   64: goto -> 245
    //   67: ixor
    //   68: goto -> 634
    //   71: isub
    //   72: goto -> 1333
    //   75: swap
    //   76: dup
    //   77: invokevirtual length : ()I
    //   80: swap
    //   81: dup_x2
    //   82: pop
    //   83: goto -> 1074
    //   86: iconst_0
    //   87: goto -> 90
    //   90: ishr
    //   91: swap
    //   92: bipush #16
    //   94: goto -> 874
    //   97: ldc_w 1285543571
    //   100: goto -> 550
    //   103: ior
    //   104: goto -> 1310
    //   107: aload_2
    //   108: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   111: goto -> 1277
    //   114: bipush #16
    //   116: ishr
    //   117: goto -> 804
    //   120: sipush #219
    //   123: goto -> 1297
    //   126: ior
    //   127: goto -> 853
    //   130: lookupswitch default -> 1378, 216540519 -> 617, 679633743 -> 617, 1609781806 -> 25, 1743565283 -> 1203, 1839517984 -> 885
    //   180: pop
    //   181: goto -> 1078
    //   184: ldc_w -1352981112
    //   187: goto -> 338
    //   190: aaload
    //   191: goto -> 60
    //   194: ldc_w 361605644
    //   197: goto -> 427
    //   200: ixor
    //   201: goto -> 1171
    //   204: ixor
    //   205: goto -> 1220
    //   208: ixor
    //   209: goto -> 727
    //   212: bipush #98
    //   214: goto -> 942
    //   217: ldc_w 659017220
    //   220: goto -> 200
    //   223: iand
    //   224: goto -> 46
    //   227: ishl
    //   228: goto -> 1339
    //   231: ixor
    //   232: goto -> 400
    //   235: ldc_w -1782190428
    //   238: goto -> 184
    //   241: iand
    //   242: goto -> 1181
    //   245: pop
    //   246: goto -> 1036
    //   249: ldc_w 1276148007
    //   252: goto -> 976
    //   255: iand
    //   256: goto -> 374
    //   259: sipush #171
    //   262: goto -> 575
    //   265: ldc_w 34194021
    //   268: goto -> 921
    //   271: pop2
    //   272: invokevirtual toString : ()Ljava/lang/String;
    //   275: astore #5
    //   277: aload_3
    //   278: iconst_2
    //   279: aaload
    //   280: checkcast java/lang/String
    //   283: new java/lang/StringBuilder
    //   286: dup
    //   287: dup2_x1
    //   288: pop2
    //   289: invokespecial <init> : (Ljava/lang/String;)V
    //   292: ldc_w -28585227
    //   295: goto -> 1165
    //   298: ishl
    //   299: goto -> 511
    //   302: ior
    //   303: goto -> 933
    //   306: iadd
    //   307: goto -> 322
    //   310: i2c
    //   311: goto -> 858
    //   314: isub
    //   315: goto -> 989
    //   318: iadd
    //   319: goto -> 1400
    //   322: ldc_w 1133873767
    //   325: goto -> 318
    //   328: isub
    //   329: goto -> 332
    //   332: ldc_w 1285543571
    //   335: goto -> 306
    //   338: iand
    //   339: goto -> 1001
    //   342: ishl
    //   343: goto -> 56
    //   346: goto -> 378
    //   349: ixor
    //   350: goto -> 120
    //   353: iadd
    //   354: goto -> 194
    //   357: ishl
    //   358: goto -> 1185
    //   361: iand
    //   362: goto -> 961
    //   365: i2c
    //   366: goto -> 694
    //   369: ldc 65024
    //   371: goto -> 738
    //   374: iadd
    //   375: goto -> 346
    //   378: swap
    //   379: dup
    //   380: invokevirtual length : ()I
    //   383: swap
    //   384: dup_x2
    //   385: pop
    //   386: goto -> 389
    //   389: dup2
    //   390: goto -> 898
    //   393: goto -> 727
    //   396: dup
    //   397: goto -> 1154
    //   400: sipush #185
    //   403: goto -> 1444
    //   406: iand
    //   407: goto -> 950
    //   410: ixor
    //   411: goto -> 40
    //   414: iand
    //   415: goto -> 689
    //   418: iconst_1
    //   419: ishr
    //   420: goto -> 824
    //   423: dup
    //   424: goto -> 1305
    //   427: iadd
    //   428: goto -> 995
    //   431: pop
    //   432: goto -> 910
    //   435: ixor
    //   436: goto -> 530
    //   439: ldc_w 63488
    //   442: goto -> 1411
    //   445: ishr
    //   446: swap
    //   447: bipush #7
    //   449: goto -> 227
    //   452: iconst_1
    //   453: goto -> 542
    //   456: dup
    //   457: goto -> 649
    //   460: ishl
    //   461: goto -> 1425
    //   464: isub
    //   465: goto -> 212
    //   468: iand
    //   469: goto -> 378
    //   472: iadd
    //   473: goto -> 1103
    //   476: i2c
    //   477: goto -> 593
    //   480: iadd
    //   481: goto -> 1085
    //   484: ishl
    //   485: goto -> 493
    //   488: bipush #117
    //   490: goto -> 1226
    //   493: ior
    //   494: goto -> 50
    //   497: iadd
    //   498: goto -> 501
    //   501: ldc_w 1860496315
    //   504: goto -> 613
    //   507: isub
    //   508: goto -> 1248
    //   511: ior
    //   512: goto -> 1395
    //   515: sipush #189
    //   518: goto -> 1329
    //   521: ishl
    //   522: goto -> 302
    //   525: bipush #91
    //   527: goto -> 1415
    //   530: dup
    //   531: goto -> 1323
    //   534: isub
    //   535: goto -> 554
    //   538: pop
    //   539: goto -> 642
    //   542: ior
    //   543: goto -> 1291
    //   546: isub
    //   547: goto -> 365
    //   550: iadd
    //   551: goto -> 760
    //   554: ldc_w 1920515537
    //   557: goto -> 480
    //   560: ixor
    //   561: goto -> 1189
    //   564: ldc_w 1342247157
    //   567: goto -> 255
    //   570: bipush #36
    //   572: goto -> 546
    //   575: ixor
    //   576: goto -> 1287
    //   579: aload_3
    //   580: iconst_4
    //   581: aaload
    //   582: checkcast java/lang/Integer
    //   585: invokevirtual intValue : ()I
    //   588: istore #10
    //   590: goto -> 792
    //   593: dup
    //   594: goto -> 698
    //   597: iconst_0
    //   598: goto -> 414
    //   601: ldc_w 361605644
    //   604: goto -> 985
    //   607: ldc_w 616844000
    //   610: goto -> 468
    //   613: ixor
    //   614: goto -> 249
    //   617: aload_0
    //   618: aload #7
    //   620: aload #5
    //   622: aload #6
    //   624: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   627: goto -> 1234
    //   630: iand
    //   631: goto -> 86
    //   634: dup
    //   635: goto -> 19
    //   638: iand
    //   639: goto -> 1160
    //   642: dup2
    //   643: invokevirtual charAt : (I)C
    //   646: goto -> 966
    //   649: ldc_w 63488
    //   652: goto -> 361
    //   655: isub
    //   656: goto -> 1117
    //   659: iadd
    //   660: goto -> 970
    //   663: ishr
    //   664: swap
    //   665: iconst_0
    //   666: goto -> 298
    //   669: dup
    //   670: goto -> 1214
    //   673: bipush #9
    //   675: goto -> 445
    //   678: bipush #11
    //   680: goto -> 3
    //   683: ldc_w 948599915
    //   686: goto -> 1254
    //   689: bipush #16
    //   691: goto -> 1419
    //   694: dup
    //   695: goto -> 1429
    //   698: dup2_x2
    //   699: pop2
    //   700: dup2_x2
    //   701: dup2_x1
    //   702: pop2
    //   703: invokevirtual setCharAt : (IC)V
    //   706: goto -> 715
    //   709: ldc_w 1274590122
    //   712: goto -> 723
    //   715: pop
    //   716: goto -> 265
    //   719: ior
    //   720: goto -> 607
    //   723: ixor
    //   724: goto -> 13
    //   727: swap
    //   728: dup
    //   729: invokevirtual length : ()I
    //   732: swap
    //   733: dup_x2
    //   734: pop
    //   735: goto -> 917
    //   738: iand
    //   739: goto -> 673
    //   742: iadd
    //   743: goto -> 1470
    //   746: isub
    //   747: goto -> 570
    //   750: ldc_w -1606683678
    //   753: goto -> 1269
    //   756: dup
    //   757: goto -> 870
    //   760: ldc_w 1133873767
    //   763: goto -> 820
    //   766: ldc_w 1141718191
    //   769: goto -> 1140
    //   772: pop2
    //   773: invokevirtual toString : ()Ljava/lang/String;
    //   776: iconst_0
    //   777: ldc gy
    //   779: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   782: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   785: astore #7
    //   787: iload #4
    //   789: goto -> 709
    //   792: getstatic gy.zmg : [Ljava/lang/invoke/MethodHandle;
    //   795: iload #10
    //   797: goto -> 1405
    //   800: ixor
    //   801: goto -> 75
    //   804: swap
    //   805: iconst_0
    //   806: ishl
    //   807: goto -> 1476
    //   810: goto -> 579
    //   813: ldc_w 65534
    //   816: iand
    //   817: goto -> 418
    //   820: iadd
    //   821: goto -> 190
    //   824: swap
    //   825: bipush #15
    //   827: ishl
    //   828: goto -> 103
    //   831: iconst_0
    //   832: goto -> 719
    //   835: dup
    //   836: goto -> 369
    //   839: if_icmpge -> 1343
    //   842: goto -> 538
    //   845: isub
    //   846: goto -> 97
    //   849: ishl
    //   850: goto -> 1024
    //   853: bipush #36
    //   855: goto -> 1014
    //   858: dup
    //   859: dup2_x2
    //   860: pop2
    //   861: dup2_x2
    //   862: dup2_x1
    //   863: pop2
    //   864: invokevirtual setCharAt : (IC)V
    //   867: goto -> 938
    //   870: iconst_0
    //   871: goto -> 1005
    //   874: ishl
    //   875: goto -> 1150
    //   878: ishr
    //   879: swap
    //   880: bipush #9
    //   882: goto -> 484
    //   885: aload_0
    //   886: aload #7
    //   888: aload #5
    //   890: aload #6
    //   892: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   895: goto -> 1234
    //   898: if_icmpge -> 772
    //   901: goto -> 180
    //   904: ldc_w 1568967536
    //   907: goto -> 655
    //   910: dup2
    //   911: invokevirtual charAt : (I)C
    //   914: goto -> 1127
    //   917: dup2
    //   918: goto -> 839
    //   921: ldc_w 1398421659
    //   924: goto -> 1230
    //   927: if_icmpge -> 271
    //   930: goto -> 431
    //   933: bipush #55
    //   935: goto -> 746
    //   938: pop
    //   939: goto -> 235
    //   942: isub
    //   943: goto -> 259
    //   946: ixor
    //   947: goto -> 217
    //   950: bipush #7
    //   952: goto -> 878
    //   955: sipush #237
    //   958: goto -> 464
    //   961: bipush #11
    //   963: goto -> 1030
    //   966: dup
    //   967: goto -> 813
    //   970: ldc_w 1513030943
    //   973: goto -> 534
    //   976: ixor
    //   977: goto -> 683
    //   980: bipush #57
    //   982: goto -> 231
    //   985: iadd
    //   986: goto -> 766
    //   989: ldc_w 197262057
    //   992: goto -> 946
    //   995: ldc_w 1141718191
    //   998: goto -> 314
    //   1001: iconst_1
    //   1002: goto -> 1319
    //   1005: iand
    //   1006: goto -> 1198
    //   1009: bipush #64
    //   1011: goto -> 1244
    //   1014: iadd
    //   1015: goto -> 456
    //   1018: ldc_w -1436146619
    //   1021: goto -> 472
    //   1024: ldc_w -1073741824
    //   1027: goto -> 800
    //   1030: ishr
    //   1031: swap
    //   1032: iconst_5
    //   1033: goto -> 521
    //   1036: aload_3
    //   1037: iconst_0
    //   1038: aaload
    //   1039: checkcast java/lang/Integer
    //   1042: invokevirtual intValue : ()I
    //   1045: istore #4
    //   1047: aload_3
    //   1048: iconst_1
    //   1049: aaload
    //   1050: checkcast java/lang/String
    //   1053: new java/lang/StringBuilder
    //   1056: dup
    //   1057: dup2_x1
    //   1058: pop2
    //   1059: invokespecial <init> : (Ljava/lang/String;)V
    //   1062: ldc_w 833378859
    //   1065: goto -> 1091
    //   1068: sipush #162
    //   1071: goto -> 67
    //   1074: dup2
    //   1075: goto -> 927
    //   1078: dup2
    //   1079: invokevirtual charAt : (I)C
    //   1082: goto -> 423
    //   1085: ldc_w 269946901
    //   1088: goto -> 1315
    //   1091: ldc_w -800086594
    //   1094: goto -> 849
    //   1097: ldc_w 2136582648
    //   1100: goto -> 71
    //   1103: iconst_1
    //   1104: goto -> 1258
    //   1107: ishl
    //   1108: goto -> 126
    //   1111: ldc_w 599054121
    //   1114: goto -> 742
    //   1117: ldc_w 2136582648
    //   1120: goto -> 1301
    //   1123: iand
    //   1124: goto -> 1465
    //   1127: sipush #134
    //   1130: ixor
    //   1131: goto -> 756
    //   1134: ldc_w 51946950
    //   1137: goto -> 1018
    //   1140: isub
    //   1141: goto -> 1144
    //   1144: ldc_w 197262057
    //   1147: goto -> 410
    //   1150: ior
    //   1151: goto -> 980
    //   1154: ldc_w 65535
    //   1157: goto -> 630
    //   1160: bipush #10
    //   1162: goto -> 1452
    //   1165: ldc_w -1750707088
    //   1168: goto -> 507
    //   1171: ldc_w 1457169583
    //   1174: goto -> 845
    //   1177: isub
    //   1178: goto -> 1097
    //   1181: iadd
    //   1182: goto -> 1195
    //   1185: ior
    //   1186: goto -> 515
    //   1189: sipush #136
    //   1192: goto -> 435
    //   1195: goto -> 75
    //   1198: bipush #16
    //   1200: goto -> 663
    //   1203: aload_0
    //   1204: aload #7
    //   1206: aload #6
    //   1208: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1211: goto -> 1234
    //   1214: ldc_w 64512
    //   1217: goto -> 638
    //   1220: ldc_w 1457169583
    //   1223: goto -> 328
    //   1226: isub
    //   1227: goto -> 476
    //   1230: iushr
    //   1231: goto -> 452
    //   1234: dup
    //   1235: getstatic gy.zmg : [Ljava/lang/invoke/MethodHandle;
    //   1238: swap
    //   1239: iload #10
    //   1241: goto -> 904
    //   1244: iadd
    //   1245: goto -> 1448
    //   1248: ldc_w 1722121861
    //   1251: goto -> 208
    //   1254: iadd
    //   1255: goto -> 1111
    //   1258: ior
    //   1259: goto -> 564
    //   1262: ishr
    //   1263: swap
    //   1264: bipush #9
    //   1266: goto -> 460
    //   1269: iushr
    //   1270: goto -> 831
    //   1273: pop
    //   1274: goto -> 1134
    //   1277: astore_0
    //   1278: new java/lang/invoke/MutableCallSite
    //   1281: dup
    //   1282: aload_0
    //   1283: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1286: areturn
    //   1287: dup
    //   1288: goto -> 439
    //   1291: ldc_w -279938419
    //   1294: goto -> 223
    //   1297: iadd
    //   1298: goto -> 310
    //   1301: isub
    //   1302: goto -> 1459
    //   1305: iconst_0
    //   1306: iand
    //   1307: goto -> 114
    //   1310: bipush #64
    //   1312: goto -> 560
    //   1315: iadd
    //   1316: goto -> 130
    //   1319: ior
    //   1320: goto -> 1389
    //   1323: ldc_w 65408
    //   1326: goto -> 1123
    //   1329: isub
    //   1330: goto -> 525
    //   1333: ldc_w 283952193
    //   1336: goto -> 353
    //   1339: ior
    //   1340: goto -> 1009
    //   1343: pop2
    //   1344: invokevirtual toString : ()Ljava/lang/String;
    //   1347: ldc gy
    //   1349: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1352: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1355: astore #6
    //   1357: aload_3
    //   1358: iconst_3
    //   1359: aaload
    //   1360: checkcast java/lang/String
    //   1363: new java/lang/StringBuilder
    //   1366: dup
    //   1367: dup2_x1
    //   1368: pop2
    //   1369: invokespecial <init> : (Ljava/lang/String;)V
    //   1372: ldc_w 1824969853
    //   1375: goto -> 750
    //   1378: new java/lang/UnsupportedOperationException
    //   1381: dup
    //   1382: ldc_w 'Unsupported handle type!'
    //   1385: invokespecial <init> : (Ljava/lang/String;)V
    //   1388: athrow
    //   1389: ldc_w 1754677265
    //   1392: goto -> 241
    //   1395: bipush #17
    //   1397: goto -> 1440
    //   1400: swap
    //   1401: aastore
    //   1402: goto -> 107
    //   1405: ldc_w 1568967536
    //   1408: goto -> 1177
    //   1411: iand
    //   1412: goto -> 678
    //   1415: ixor
    //   1416: goto -> 488
    //   1419: ishr
    //   1420: swap
    //   1421: iconst_0
    //   1422: goto -> 357
    //   1425: ior
    //   1426: goto -> 835
    //   1429: dup2_x2
    //   1430: pop2
    //   1431: dup2_x2
    //   1432: dup2_x1
    //   1433: pop2
    //   1434: invokevirtual setCharAt : (IC)V
    //   1437: goto -> 1273
    //   1440: ixor
    //   1441: goto -> 396
    //   1444: ixor
    //   1445: goto -> 1068
    //   1448: dup
    //   1449: goto -> 597
    //   1452: ishr
    //   1453: swap
    //   1454: bipush #6
    //   1456: goto -> 342
    //   1459: ldc_w 283952193
    //   1462: goto -> 9
    //   1465: bipush #7
    //   1467: goto -> 1262
    //   1470: ldc_w 1072359674
    //   1473: goto -> 659
    //   1476: ior
    //   1477: goto -> 669
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1332
    //   3: ishr
    //   4: goto -> 1321
    //   7: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   10: goto -> 1048
    //   13: ldc_w -1229682604
    //   16: goto -> 385
    //   19: ishr
    //   20: swap
    //   21: iconst_0
    //   22: goto -> 166
    //   25: ishr
    //   26: swap
    //   27: iconst_2
    //   28: goto -> 1243
    //   31: ldc_w 1507074783
    //   34: goto -> 790
    //   37: ishl
    //   38: ior
    //   39: goto -> 945
    //   42: ixor
    //   43: goto -> 500
    //   46: ishr
    //   47: swap
    //   48: iconst_4
    //   49: goto -> 584
    //   52: iadd
    //   53: goto -> 1079
    //   56: iand
    //   57: bipush #12
    //   59: goto -> 1361
    //   62: ishl
    //   63: ior
    //   64: goto -> 378
    //   67: iconst_0
    //   68: goto -> 565
    //   71: iadd
    //   72: goto -> 1038
    //   75: ixor
    //   76: goto -> 31
    //   79: iand
    //   80: iconst_3
    //   81: goto -> 990
    //   84: iadd
    //   85: goto -> 951
    //   88: iadd
    //   89: goto -> 1265
    //   92: ldc_w 1157148915
    //   95: goto -> 483
    //   98: dup
    //   99: ldc 65504
    //   101: goto -> 1299
    //   104: iadd
    //   105: goto -> 471
    //   108: ishr
    //   109: swap
    //   110: iconst_2
    //   111: goto -> 177
    //   114: dup
    //   115: ldc 57344
    //   117: goto -> 1150
    //   120: ishl
    //   121: ior
    //   122: goto -> 1129
    //   125: swap
    //   126: aastore
    //   127: goto -> 683
    //   130: pop2
    //   131: invokevirtual toString : ()Ljava/lang/String;
    //   134: iconst_0
    //   135: ldc gy
    //   137: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   140: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   143: astore #6
    //   145: aload_3
    //   146: iconst_3
    //   147: aaload
    //   148: checkcast java/lang/String
    //   151: new java/lang/StringBuilder
    //   154: dup
    //   155: dup2_x1
    //   156: pop2
    //   157: invokespecial <init> : (Ljava/lang/String;)V
    //   160: ldc_w -933505302
    //   163: goto -> 753
    //   166: ishl
    //   167: ior
    //   168: goto -> 248
    //   171: ldc_w 762756488
    //   174: goto -> 454
    //   177: ishl
    //   178: ior
    //   179: goto -> 1288
    //   182: sipush #130
    //   185: ixor
    //   186: goto -> 635
    //   189: ldc_w 65535
    //   192: iand
    //   193: goto -> 449
    //   196: ishl
    //   197: ior
    //   198: goto -> 976
    //   201: iand
    //   202: iconst_0
    //   203: goto -> 323
    //   206: iand
    //   207: goto -> 268
    //   210: dup
    //   211: ldc_w 65472
    //   214: goto -> 910
    //   217: dup
    //   218: goto -> 882
    //   221: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   224: goto -> 1048
    //   227: iand
    //   228: iconst_2
    //   229: goto -> 1310
    //   232: ixor
    //   233: goto -> 612
    //   236: ixor
    //   237: goto -> 171
    //   240: getstatic gy.zmg : [Ljava/lang/invoke/MethodHandle;
    //   243: iload #10
    //   245: goto -> 1293
    //   248: dup
    //   249: ldc 61440
    //   251: goto -> 773
    //   254: iadd
    //   255: goto -> 928
    //   258: iand
    //   259: bipush #16
    //   261: goto -> 347
    //   264: iand
    //   265: goto -> 1248
    //   268: swap
    //   269: dup
    //   270: invokevirtual length : ()I
    //   273: swap
    //   274: dup_x2
    //   275: pop
    //   276: goto -> 916
    //   279: ldc_w 1153905553
    //   282: goto -> 1103
    //   285: if_icmpge -> 130
    //   288: goto -> 986
    //   291: ishr
    //   292: swap
    //   293: bipush #12
    //   295: goto -> 196
    //   298: sipush #3227
    //   301: ixor
    //   302: goto -> 84
    //   305: iadd
    //   306: goto -> 767
    //   309: ldc_w 1153905553
    //   312: goto -> 779
    //   315: iadd
    //   316: goto -> 1008
    //   319: ixor
    //   320: goto -> 477
    //   323: ishr
    //   324: swap
    //   325: bipush #16
    //   327: goto -> 62
    //   330: iconst_0
    //   331: istore #11
    //   333: aload_3
    //   334: iconst_4
    //   335: aaload
    //   336: checkcast java/lang/Integer
    //   339: invokevirtual intValue : ()I
    //   342: istore #10
    //   344: goto -> 240
    //   347: ishr
    //   348: swap
    //   349: iconst_0
    //   350: goto -> 623
    //   353: iadd
    //   354: goto -> 506
    //   357: ixor
    //   358: goto -> 1062
    //   361: iand
    //   362: iconst_5
    //   363: goto -> 464
    //   366: ldc_w 1184911803
    //   369: goto -> 1025
    //   372: bipush #6
    //   374: isub
    //   375: goto -> 783
    //   378: dup
    //   379: ldc_w 65520
    //   382: goto -> 733
    //   385: ldc_w 602912889
    //   388: ishr
    //   389: goto -> 727
    //   392: ldc_w -197338284
    //   395: goto -> 1172
    //   398: ior
    //   399: goto -> 67
    //   402: pop
    //   403: goto -> 1236
    //   406: ishl
    //   407: ior
    //   408: goto -> 1304
    //   411: pop2
    //   412: invokevirtual toString : ()Ljava/lang/String;
    //   415: astore #5
    //   417: aload_3
    //   418: iconst_2
    //   419: aaload
    //   420: checkcast java/lang/String
    //   423: new java/lang/StringBuilder
    //   426: dup
    //   427: dup2_x1
    //   428: pop2
    //   429: invokespecial <init> : (Ljava/lang/String;)V
    //   432: ldc_w 1138022481
    //   435: goto -> 817
    //   438: ishl
    //   439: ior
    //   440: goto -> 628
    //   443: ldc_w 1184911803
    //   446: goto -> 742
    //   449: iconst_0
    //   450: ishr
    //   451: goto -> 920
    //   454: iadd
    //   455: goto -> 876
    //   458: ldc_w 1885718429
    //   461: goto -> 705
    //   464: ishr
    //   465: swap
    //   466: bipush #11
    //   468: goto -> 37
    //   471: ldc_w 2112718637
    //   474: goto -> 1353
    //   477: ldc_w 1598775160
    //   480: goto -> 75
    //   483: ixor
    //   484: goto -> 1123
    //   487: ldc_w -880359487
    //   490: goto -> 264
    //   493: sipush #162
    //   496: isub
    //   497: goto -> 761
    //   500: ldc_w 517992190
    //   503: goto -> 757
    //   506: lookupswitch default -> 806, 1366356839 -> 1085, 1764508592 -> 221, 1766047572 -> 1220, 1979044594 -> 7
    //   548: ixor
    //   549: goto -> 279
    //   552: goto -> 612
    //   555: i2c
    //   556: goto -> 217
    //   559: ldc_w 308016277
    //   562: goto -> 972
    //   565: ior
    //   566: goto -> 715
    //   569: ishl
    //   570: ior
    //   571: goto -> 851
    //   574: astore_0
    //   575: new java/lang/invoke/MutableCallSite
    //   578: dup
    //   579: aload_0
    //   580: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   583: areturn
    //   584: ishl
    //   585: ior
    //   586: goto -> 98
    //   589: ishr
    //   590: swap
    //   591: bipush #10
    //   593: goto -> 967
    //   596: dup
    //   597: ldc 65504
    //   599: goto -> 1029
    //   602: goto -> 641
    //   605: sipush #182
    //   608: iadd
    //   609: goto -> 1056
    //   612: swap
    //   613: dup
    //   614: invokevirtual length : ()I
    //   617: swap
    //   618: dup_x2
    //   619: pop
    //   620: goto -> 1378
    //   623: ishl
    //   624: ior
    //   625: goto -> 1325
    //   628: dup
    //   629: ldc_w 64512
    //   632: goto -> 1117
    //   635: dup
    //   636: ldc 65532
    //   638: goto -> 227
    //   641: aload_3
    //   642: iconst_0
    //   643: aaload
    //   644: checkcast java/lang/Integer
    //   647: invokevirtual intValue : ()I
    //   650: istore #4
    //   652: aload_3
    //   653: iconst_1
    //   654: aaload
    //   655: checkcast java/lang/String
    //   658: new java/lang/StringBuilder
    //   661: dup
    //   662: dup2_x1
    //   663: pop2
    //   664: invokespecial <init> : (Ljava/lang/String;)V
    //   667: ldc_w 90748246
    //   670: goto -> 1335
    //   673: pop
    //   674: goto -> 1339
    //   677: ishr
    //   678: swap
    //   679: iconst_3
    //   680: goto -> 690
    //   683: aload_2
    //   684: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   687: goto -> 574
    //   690: ishl
    //   691: ior
    //   692: goto -> 555
    //   695: ior
    //   696: goto -> 487
    //   699: iand
    //   700: bipush #14
    //   702: goto -> 25
    //   705: iadd
    //   706: goto -> 838
    //   709: bipush #82
    //   711: iadd
    //   712: goto -> 114
    //   715: ldc_w -1876353022
    //   718: goto -> 206
    //   721: if_icmpge -> 1179
    //   724: goto -> 673
    //   727: bipush #-38
    //   729: ixor
    //   730: goto -> 71
    //   733: iand
    //   734: iconst_4
    //   735: goto -> 291
    //   738: ixor
    //   739: goto -> 1156
    //   742: ixor
    //   743: goto -> 559
    //   746: dup
    //   747: ifnonnull -> 1048
    //   750: goto -> 1140
    //   753: dup
    //   754: goto -> 934
    //   757: iadd
    //   758: goto -> 92
    //   761: dup
    //   762: ldc 65528
    //   764: goto -> 79
    //   767: ldc_w 1164493988
    //   770: goto -> 357
    //   773: iand
    //   774: bipush #12
    //   776: goto -> 46
    //   779: iadd
    //   780: goto -> 443
    //   783: dup
    //   784: ldc_w 49152
    //   787: goto -> 893
    //   790: iadd
    //   791: goto -> 1411
    //   794: dup
    //   795: dup2_x2
    //   796: pop2
    //   797: dup2_x2
    //   798: dup2_x1
    //   799: pop2
    //   800: invokevirtual setCharAt : (IC)V
    //   803: goto -> 834
    //   806: new java/lang/UnsupportedOperationException
    //   809: dup
    //   810: ldc_w 'Unsupported handle type!'
    //   813: invokespecial <init> : (Ljava/lang/String;)V
    //   816: athrow
    //   817: ldc_w 554851677
    //   820: goto -> 398
    //   823: ishl
    //   824: ior
    //   825: goto -> 903
    //   828: ldc_w 1467707771
    //   831: goto -> 236
    //   834: pop
    //   835: goto -> 1107
    //   838: ldc_w 1750225442
    //   841: goto -> 1162
    //   844: sipush #184
    //   847: ixor
    //   848: goto -> 210
    //   851: sipush #165
    //   854: ixor
    //   855: goto -> 864
    //   858: ldc_w -933505302
    //   861: goto -> 232
    //   864: bipush #45
    //   866: iadd
    //   867: goto -> 1034
    //   870: ldc_w 2112718637
    //   873: goto -> 1357
    //   876: ldc_w 1041780978
    //   879: goto -> 315
    //   882: dup2_x2
    //   883: pop2
    //   884: dup2_x2
    //   885: dup2_x1
    //   886: pop2
    //   887: invokevirtual setCharAt : (IC)V
    //   890: goto -> 1385
    //   893: iand
    //   894: bipush #14
    //   896: goto -> 108
    //   899: aaload
    //   900: goto -> 746
    //   903: sipush #204
    //   906: ixor
    //   907: goto -> 493
    //   910: iand
    //   911: bipush #6
    //   913: goto -> 589
    //   916: dup2
    //   917: goto -> 285
    //   920: swap
    //   921: bipush #16
    //   923: ishl
    //   924: ior
    //   925: goto -> 844
    //   928: ldc_w 1668098168
    //   931: goto -> 42
    //   934: ior
    //   935: goto -> 858
    //   938: dup
    //   939: ldc_w 65535
    //   942: goto -> 201
    //   945: dup
    //   946: ldc 61440
    //   948: goto -> 56
    //   951: goto -> 268
    //   954: bipush #58
    //   956: isub
    //   957: goto -> 605
    //   960: dup
    //   961: ldc_w 49152
    //   964: goto -> 699
    //   967: ishl
    //   968: ior
    //   969: goto -> 960
    //   972: iadd
    //   973: goto -> 870
    //   976: i2c
    //   977: goto -> 1091
    //   980: ldc_w 1632064573
    //   983: goto -> 305
    //   986: pop
    //   987: goto -> 1072
    //   990: ishr
    //   991: swap
    //   992: bipush #13
    //   994: goto -> 1020
    //   997: ishr
    //   998: swap
    //   999: bipush #6
    //   1001: goto -> 120
    //   1004: iadd
    //   1005: goto -> 552
    //   1008: ldc_w 2109147710
    //   1011: goto -> 254
    //   1014: dup
    //   1015: ldc 61440
    //   1017: goto -> 1405
    //   1020: ishl
    //   1021: ior
    //   1022: goto -> 709
    //   1025: ixor
    //   1026: goto -> 1144
    //   1029: iand
    //   1030: iconst_5
    //   1031: goto -> 1346
    //   1034: i2c
    //   1035: goto -> 794
    //   1038: goto -> 1248
    //   1041: ldc_w -637174059
    //   1044: ixor
    //   1045: goto -> 1004
    //   1048: iload #11
    //   1050: ifeq -> 1395
    //   1053: goto -> 1382
    //   1056: dup
    //   1057: ldc 65504
    //   1059: goto -> 361
    //   1062: ldc_w 1598775160
    //   1065: goto -> 738
    //   1068: pop
    //   1069: goto -> 13
    //   1072: dup2
    //   1073: invokevirtual charAt : (I)C
    //   1076: goto -> 182
    //   1079: ldc_w 1224043328
    //   1082: goto -> 88
    //   1085: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1088: goto -> 1048
    //   1091: dup
    //   1092: dup2_x2
    //   1093: pop2
    //   1094: dup2_x2
    //   1095: dup2_x1
    //   1096: pop2
    //   1097: invokevirtual setCharAt : (IC)V
    //   1100: goto -> 1068
    //   1103: iadd
    //   1104: goto -> 366
    //   1107: ldc_w -911293918
    //   1110: goto -> 1213
    //   1113: ixor
    //   1114: goto -> 309
    //   1117: iand
    //   1118: bipush #10
    //   1120: goto -> 997
    //   1123: ldc_w 732636392
    //   1126: goto -> 353
    //   1129: dup
    //   1130: iconst_0
    //   1131: goto -> 1166
    //   1134: ldc_w 1527216285
    //   1137: goto -> 548
    //   1140: pop
    //   1141: goto -> 602
    //   1144: ldc_w 308016277
    //   1147: goto -> 104
    //   1150: iand
    //   1151: bipush #13
    //   1153: goto -> 677
    //   1156: ldc_w 1507074783
    //   1159: goto -> 52
    //   1162: ixor
    //   1163: goto -> 828
    //   1166: iand
    //   1167: bipush #16
    //   1169: goto -> 19
    //   1172: ldc_w 439835776
    //   1175: isub
    //   1176: goto -> 1041
    //   1179: pop2
    //   1180: invokevirtual toString : ()Ljava/lang/String;
    //   1183: ldc gy
    //   1185: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1188: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1191: invokevirtual returnType : ()Ljava/lang/Class;
    //   1194: astore #7
    //   1196: aload_0
    //   1197: aload #6
    //   1199: aload #5
    //   1201: aload #7
    //   1203: iload #4
    //   1205: goto -> 458
    //   1208: ishl
    //   1209: ior
    //   1210: goto -> 372
    //   1213: ldc_w 1314919956
    //   1216: iushr
    //   1217: goto -> 298
    //   1220: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1223: goto -> 1048
    //   1226: iadd
    //   1227: goto -> 1134
    //   1230: if_icmpge -> 411
    //   1233: goto -> 402
    //   1236: dup2
    //   1237: invokevirtual charAt : (I)C
    //   1240: goto -> 954
    //   1243: ishl
    //   1244: ior
    //   1245: goto -> 1014
    //   1248: swap
    //   1249: dup
    //   1250: invokevirtual length : ()I
    //   1253: swap
    //   1254: dup_x2
    //   1255: pop
    //   1256: goto -> 1284
    //   1259: ishr
    //   1260: swap
    //   1261: iconst_4
    //   1262: goto -> 823
    //   1265: ldc_w 1527216285
    //   1268: goto -> 1113
    //   1271: ldc_w 482175656
    //   1274: iadd
    //   1275: goto -> 3
    //   1278: ldc_w 1164493988
    //   1281: goto -> 319
    //   1284: dup2
    //   1285: goto -> 1230
    //   1288: dup
    //   1289: iconst_0
    //   1290: goto -> 258
    //   1293: ldc_w 1632064573
    //   1296: goto -> 1317
    //   1299: iand
    //   1300: iconst_5
    //   1301: goto -> 1367
    //   1304: bipush #13
    //   1306: ixor
    //   1307: goto -> 596
    //   1310: ishr
    //   1311: swap
    //   1312: bipush #14
    //   1314: goto -> 406
    //   1317: iadd
    //   1318: goto -> 1278
    //   1321: iconst_0
    //   1322: goto -> 695
    //   1325: sipush #140
    //   1328: isub
    //   1329: goto -> 938
    //   1332: goto -> 330
    //   1335: dup
    //   1336: goto -> 1271
    //   1339: dup2
    //   1340: invokevirtual charAt : (I)C
    //   1343: goto -> 1374
    //   1346: ishr
    //   1347: swap
    //   1348: bipush #11
    //   1350: goto -> 438
    //   1353: iadd
    //   1354: goto -> 899
    //   1357: iadd
    //   1358: goto -> 125
    //   1361: ishr
    //   1362: swap
    //   1363: iconst_4
    //   1364: goto -> 1208
    //   1367: ishr
    //   1368: swap
    //   1369: bipush #11
    //   1371: goto -> 569
    //   1374: dup
    //   1375: goto -> 189
    //   1378: dup2
    //   1379: goto -> 721
    //   1382: goto -> 683
    //   1385: pop
    //   1386: goto -> 392
    //   1389: nop
    //   1390: nop
    //   1391: nop
    //   1392: nop
    //   1393: nop
    //   1394: athrow
    //   1395: dup
    //   1396: getstatic gy.zmg : [Ljava/lang/invoke/MethodHandle;
    //   1399: swap
    //   1400: iload #10
    //   1402: goto -> 980
    //   1405: iand
    //   1406: bipush #12
    //   1408: goto -> 1259
    //   1411: ldc_w 1224043328
    //   1414: goto -> 1226
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\gy.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */