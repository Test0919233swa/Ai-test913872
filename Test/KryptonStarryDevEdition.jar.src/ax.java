import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_1011;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_7920;
import net.minecraft.class_8685;

public class ax extends usf {
  public kq qc;
  
  public gr lj;
  
  public gr axc;
  
  public class_8685 qq;
  
  public String no;
  
  public static final MethodHandle[] gbm = new MethodHandle[(1667939913 << 1721513284 | 0x124) & 0xC1100125];
  
  public ax() {
    // Byte code:
    //   0: goto -> 521
    //   3: swap
    //   4: ldc 1923308610
    //   6: ldc 764799673
    //   8: ldc 862484661
    //   10: iand
    //   11: ishl
    //   12: bipush #18
    //   14: ior
    //   15: ldc 70951859
    //   17: iand
    //   18: dup2
    //   19: if_icmpge -> 527
    //   22: pop
    //   23: dup2
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   29: dup
    //   30: ldc 49152
    //   32: iand
    //   33: bipush #14
    //   35: ishr
    //   36: swap
    //   37: iconst_2
    //   38: ishl
    //   39: ior
    //   40: sipush #236
    //   43: iadd
    //   44: sipush #190
    //   47: isub
    //   48: dup
    //   49: ldc 63488
    //   51: iand
    //   52: bipush #11
    //   54: ishr
    //   55: swap
    //   56: iconst_5
    //   57: ishl
    //   58: ior
    //   59: dup
    //   60: ldc 49152
    //   62: iand
    //   63: bipush #14
    //   65: ishr
    //   66: swap
    //   67: iconst_2
    //   68: ishl
    //   69: ior
    //   70: i2c
    //   71: dup
    //   72: dup2_x2
    //   73: pop2
    //   74: dup2_x2
    //   75: dup2_x1
    //   76: pop2
    //   77: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   82: pop
    //   83: ldc 583271448
    //   85: dup
    //   86: ldc 1647356174
    //   88: iadd
    //   89: imul
    //   90: ldc -423832687
    //   92: ixor
    //   93: iadd
    //   94: swap
    //   95: goto -> 3
    //   98: swap
    //   99: ldc -381134161
    //   101: ldc 1619108249
    //   103: iand
    //   104: bipush #10
    //   106: ior
    //   107: ldc 328867614
    //   109: iand
    //   110: dup2
    //   111: if_icmpge -> 714
    //   114: pop
    //   115: dup2
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   121: dup
    //   122: ldc 65408
    //   124: iand
    //   125: bipush #7
    //   127: ishr
    //   128: swap
    //   129: bipush #9
    //   131: ishl
    //   132: ior
    //   133: dup
    //   134: ldc 57344
    //   136: iand
    //   137: bipush #13
    //   139: ishr
    //   140: swap
    //   141: iconst_3
    //   142: ishl
    //   143: ior
    //   144: sipush #229
    //   147: ixor
    //   148: bipush #121
    //   150: isub
    //   151: dup
    //   152: ldc 65520
    //   154: iand
    //   155: iconst_4
    //   156: ishr
    //   157: swap
    //   158: bipush #12
    //   160: ishl
    //   161: ior
    //   162: i2c
    //   163: dup
    //   164: dup2_x2
    //   165: pop2
    //   166: dup2_x2
    //   167: dup2_x1
    //   168: pop2
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   174: pop
    //   175: ldc -1518591151
    //   177: ldc 131306148
    //   179: imul
    //   180: ldc 577622501
    //   182: ixor
    //   183: iadd
    //   184: swap
    //   185: goto -> 98
    //   188: swap
    //   189: ldc 639254220
    //   191: ldc -267586200
    //   193: ishr
    //   194: ldc 2497081
    //   196: ixor
    //   197: dup2
    //   198: if_icmpge -> 972
    //   201: pop
    //   202: dup2
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   208: dup
    //   209: ldc 65024
    //   211: iand
    //   212: bipush #9
    //   214: ishr
    //   215: swap
    //   216: bipush #7
    //   218: ishl
    //   219: ior
    //   220: sipush #136
    //   223: ixor
    //   224: iconst_4
    //   225: ixor
    //   226: bipush #67
    //   228: iadd
    //   229: dup
    //   230: ldc 65535
    //   232: iand
    //   233: iconst_0
    //   234: ishr
    //   235: swap
    //   236: bipush #16
    //   238: ishl
    //   239: ior
    //   240: i2c
    //   241: dup
    //   242: dup2_x2
    //   243: pop2
    //   244: dup2_x2
    //   245: dup2_x1
    //   246: pop2
    //   247: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   252: pop
    //   253: ldc -1141238689
    //   255: ldc -1974295931
    //   257: ixor
    //   258: iconst_1
    //   259: ior
    //   260: ldc -1979236063
    //   262: iand
    //   263: iadd
    //   264: swap
    //   265: goto -> 188
    //   268: pop2
    //   269: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   274: iconst_1
    //   275: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   280: checkcast gr
    //   283: ldc 844976412
    //   285: dup
    //   286: iushr
    //   287: iconst_3
    //   288: ixor
    //   289: ldc '⏀⡠➀⤠⡀⠀⧀ὠ⪀⥀⨀⦠ὠ⥀⩀⤠ὠ⧀⣀⢀⤠'
    //   291: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   296: checkcast java/lang/StringBuilder
    //   299: goto -> 1200
    //   302: iload_1
    //   303: ldc 1021249689
    //   305: iadd
    //   306: ldc 2042794624
    //   308: ixor
    //   309: ldc 96115127
    //   311: iadd
    //   312: ldc 1502137700
    //   314: iadd
    //   315: ldc 1440512327
    //   317: iadd
    //   318: ldc 773639323
    //   320: iadd
    //   321: lookupswitch default -> 743, 27102029 -> 1223, 1860563128 -> 743
    //   348: swap
    //   349: ldc 1501997319
    //   351: ldc -1916612277
    //   353: iand
    //   354: bipush #49
    //   356: ior
    //   357: ldc 275783925
    //   359: iand
    //   360: dup2
    //   361: if_icmpge -> 830
    //   364: pop
    //   365: dup2
    //   366: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   371: bipush #85
    //   373: iadd
    //   374: dup
    //   375: ldc 65532
    //   377: iand
    //   378: iconst_2
    //   379: ishr
    //   380: swap
    //   381: bipush #14
    //   383: ishl
    //   384: ior
    //   385: bipush #21
    //   387: ixor
    //   388: dup
    //   389: iconst_0
    //   390: iand
    //   391: bipush #16
    //   393: ishr
    //   394: swap
    //   395: iconst_0
    //   396: ishl
    //   397: ior
    //   398: sipush #254
    //   401: isub
    //   402: i2c
    //   403: dup
    //   404: dup2_x2
    //   405: pop2
    //   406: dup2_x2
    //   407: dup2_x1
    //   408: pop2
    //   409: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   414: pop
    //   415: ldc -891526831
    //   417: ldc -1095567539
    //   419: ishr
    //   420: ldc -108830
    //   422: ixor
    //   423: iadd
    //   424: swap
    //   425: goto -> 348
    //   428: swap
    //   429: ldc 1634880073
    //   431: ldc 1919994782
    //   433: ishr
    //   434: bipush #41
    //   436: ixor
    //   437: dup2
    //   438: if_icmpge -> 1013
    //   441: pop
    //   442: dup2
    //   443: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   448: bipush #39
    //   450: ixor
    //   451: sipush #199
    //   454: isub
    //   455: dup
    //   456: ldc 65520
    //   458: iand
    //   459: iconst_4
    //   460: ishr
    //   461: swap
    //   462: bipush #12
    //   464: ishl
    //   465: ior
    //   466: sipush #186
    //   469: ixor
    //   470: dup
    //   471: ldc 61440
    //   473: iand
    //   474: bipush #12
    //   476: ishr
    //   477: swap
    //   478: iconst_4
    //   479: ishl
    //   480: ior
    //   481: i2c
    //   482: dup
    //   483: dup2_x2
    //   484: pop2
    //   485: dup2_x2
    //   486: dup2_x1
    //   487: pop2
    //   488: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   493: pop
    //   494: ldc -1543980477
    //   496: ldc 1406097824
    //   498: iadd
    //   499: iconst_0
    //   500: ior
    //   501: ldc 137437213
    //   503: iand
    //   504: iadd
    //   505: swap
    //   506: goto -> 428
    //   509: ldc -1215937733
    //   511: ldc -1671899144
    //   513: ishl
    //   514: ldc 569308698
    //   516: ixor
    //   517: istore_1
    //   518: goto -> 1147
    //   521: ldc -1239718806
    //   523: istore_1
    //   524: goto -> 1053
    //   527: pop2
    //   528: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   533: iconst_1
    //   534: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   539: checkcast gr
    //   542: ldc 546087978
    //   544: dup
    //   545: iand
    //   546: ldc 546087978
    //   548: ixor
    //   549: ldc '퍐ፚ単鍛퍙卙퍜ፈ퍛፝ፚ卙鍜ፈ፜፛単卞卙鍜퍜퍉ፈ퍜퍚博鍛퍜'
    //   551: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   556: checkcast java/lang/StringBuilder
    //   559: goto -> 628
    //   562: pop2
    //   563: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   568: ldc 494662230
    //   570: dup
    //   571: dup_x1
    //   572: iadd
    //   573: isub
    //   574: ldc -494662230
    //   576: ixor
    //   577: ldc 'ӻշӓ֏իփԻϗ֧֗ӓԳփԿϗԻ֛ճ֏ԻϗՇ֋ϗӓϗԻ֗փջճկճփևϗ֧֗ӓԳփԿѫԻϗԻ֛ճ֏'
    //   579: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   584: checkcast java/lang/StringBuilder
    //   587: goto -> 348
    //   590: pop2
    //   591: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   596: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   601: putfield lj : Lgr;
    //   604: aload_0
    //   605: ldc -228145414
    //   607: ldc -647900752
    //   609: dup
    //   610: iand
    //   611: ixor
    //   612: ldc 721885002
    //   614: ixor
    //   615: ldc 'ꅴ돴끴뛴덴뉴迴ꝴ맴돴뉴룴르迴ꥴ땴둴뛴'
    //   617: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   622: checkcast java/lang/StringBuilder
    //   625: goto -> 3
    //   628: ldc -1103628012
    //   630: dup
    //   631: iand
    //   632: ldc 12600375
    //   634: ior
    //   635: ldc 1791706815
    //   637: iand
    //   638: istore_1
    //   639: goto -> 302
    //   642: swap
    //   643: ldc -898573859
    //   645: ldc -2065804541
    //   647: iushr
    //   648: bipush #12
    //   650: ior
    //   651: ldc -1533991796
    //   653: iand
    //   654: dup2
    //   655: if_icmpge -> 562
    //   658: pop
    //   659: dup2
    //   660: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   665: dup
    //   666: ldc 65024
    //   668: iand
    //   669: bipush #9
    //   671: ishr
    //   672: swap
    //   673: bipush #7
    //   675: ishl
    //   676: ior
    //   677: bipush #90
    //   679: ixor
    //   680: bipush #44
    //   682: ixor
    //   683: bipush #43
    //   685: ixor
    //   686: bipush #19
    //   688: iadd
    //   689: i2c
    //   690: dup
    //   691: dup2_x2
    //   692: pop2
    //   693: dup2_x2
    //   694: dup2_x1
    //   695: pop2
    //   696: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   701: pop
    //   702: ldc 140498163
    //   704: dup
    //   705: iadd
    //   706: ldc 280996327
    //   708: ixor
    //   709: iadd
    //   710: swap
    //   711: goto -> 642
    //   714: pop2
    //   715: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   720: ldc 2008456368
    //   722: ldc 1433126719
    //   724: ixor
    //   725: iconst_0
    //   726: ior
    //   727: ldc 402817136
    //   729: iand
    //   730: ldc 'ࠁ䘁琁䈁稁䀁丁'
    //   732: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   737: checkcast java/lang/StringBuilder
    //   740: goto -> 188
    //   743: swap
    //   744: ldc 1640321079
    //   746: ldc 1925503157
    //   748: ishr
    //   749: bipush #21
    //   751: ior
    //   752: ldc -785222539
    //   754: iand
    //   755: dup2
    //   756: if_icmpge -> 816
    //   759: pop
    //   760: dup2
    //   761: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   766: dup
    //   767: ldc 65504
    //   769: iand
    //   770: iconst_5
    //   771: ishr
    //   772: swap
    //   773: bipush #11
    //   775: ishl
    //   776: ior
    //   777: bipush #84
    //   779: iadd
    //   780: bipush #23
    //   782: isub
    //   783: sipush #218
    //   786: isub
    //   787: bipush #62
    //   789: isub
    //   790: i2c
    //   791: dup
    //   792: dup2_x2
    //   793: pop2
    //   794: dup2_x2
    //   795: dup2_x1
    //   796: pop2
    //   797: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   802: pop
    //   803: ldc -1446945024
    //   805: ldc -170784795
    //   807: ishl
    //   808: ldc 942399489
    //   810: ixor
    //   811: iadd
    //   812: swap
    //   813: goto -> 1200
    //   816: ldc -2035195237
    //   818: dup
    //   819: ixor
    //   820: ldc 774112788
    //   822: ior
    //   823: ldc -1079527788
    //   825: iand
    //   826: istore_1
    //   827: goto -> 1147
    //   830: pop2
    //   831: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   836: iconst_m1
    //   837: <illegal opcode> JNT : ()Lyb;
    //   842: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   845: aload_0
    //   846: ldc 327148207
    //   848: ldc -1708814239
    //   850: iadd
    //   851: iconst_0
    //   852: ior
    //   853: ldc 1381140622
    //   855: iand
    //   856: ldc '哀糀绀節⧀壀烀節拀矀'
    //   858: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   863: checkcast java/lang/StringBuilder
    //   866: goto -> 98
    //   869: swap
    //   870: ldc -702415214
    //   872: ldc 301651356
    //   874: ior
    //   875: bipush #13
    //   877: ior
    //   878: ldc 262159
    //   880: iand
    //   881: dup2
    //   882: if_icmpge -> 268
    //   885: pop
    //   886: dup2
    //   887: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   892: dup
    //   893: ldc 64512
    //   895: iand
    //   896: bipush #10
    //   898: ishr
    //   899: swap
    //   900: bipush #6
    //   902: ishl
    //   903: ior
    //   904: dup
    //   905: ldc 65472
    //   907: iand
    //   908: bipush #6
    //   910: ishr
    //   911: swap
    //   912: bipush #10
    //   914: ishl
    //   915: ior
    //   916: dup
    //   917: ldc 65504
    //   919: iand
    //   920: iconst_5
    //   921: ishr
    //   922: swap
    //   923: bipush #11
    //   925: ishl
    //   926: ior
    //   927: dup
    //   928: ldc 61440
    //   930: iand
    //   931: bipush #12
    //   933: ishr
    //   934: swap
    //   935: iconst_4
    //   936: ishl
    //   937: ior
    //   938: bipush #61
    //   940: ixor
    //   941: i2c
    //   942: dup
    //   943: dup2_x2
    //   944: pop2
    //   945: dup2_x2
    //   946: dup2_x1
    //   947: pop2
    //   948: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   953: pop
    //   954: ldc 1297226566
    //   956: ldc 593015262
    //   958: dup2
    //   959: iushr
    //   960: imul
    //   961: iand
    //   962: iconst_1
    //   963: ior
    //   964: ldc -56154063
    //   966: iand
    //   967: iadd
    //   968: swap
    //   969: goto -> 869
    //   972: pop2
    //   973: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   978: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   983: checkcast kq
    //   986: ldc_w 5111681
    //   989: ldc_w -468042753
    //   992: ishl
    //   993: iconst_0
    //   994: ior
    //   995: ldc_w 1984979280
    //   998: iand
    //   999: ldc_w 'ಛಽಫಾಲಯಳಫౠಱಪౠ಼ನಫౠರ಴ಯಇಫಾౠಹನಱಽಫౠಽವಷಲౠ಼ಱౠ಻ಽಫ'
    //   1002: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1007: checkcast java/lang/StringBuilder
    //   1010: goto -> 428
    //   1013: pop2
    //   1014: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1019: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lkq;
    //   1024: putfield qc : Lkq;
    //   1027: aload_0
    //   1028: ldc_w 1388653161
    //   1031: ldc_w 1492339209
    //   1034: ixor
    //   1035: ldc_w 171335776
    //   1038: ixor
    //   1039: ldc_w 'üª¸¦´°:ä¦:Ü¬¨¦'
    //   1042: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1047: checkcast java/lang/StringBuilder
    //   1050: goto -> 869
    //   1053: aload_0
    //   1054: ldc_w 94980434
    //   1057: ldc_w 144095733
    //   1060: ldc_w -1837260249
    //   1063: iushr
    //   1064: iushr
    //   1065: sipush #181
    //   1068: ixor
    //   1069: ldc_w '㨀਀ᘀఀꀀ쀀ЀȀ砀Ḁᨀ砀'
    //   1072: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1077: checkcast java/lang/StringBuilder
    //   1080: goto -> 642
    //   1083: pop2
    //   1084: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1089: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   1094: putfield axc : Lgr;
    //   1097: aload_0
    //   1098: aconst_null
    //   1099: putfield qq : Lnet/minecraft/class_8685;
    //   1102: aload_0
    //   1103: ldc_w ''
    //   1106: putfield no : Ljava/lang/String;
    //   1109: aload_0
    //   1110: iconst_3
    //   1111: anewarray qee
    //   1114: dup
    //   1115: iconst_0
    //   1116: aload_0
    //   1117: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   1122: aastore
    //   1123: dup
    //   1124: iconst_1
    //   1125: aload_0
    //   1126: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1131: aastore
    //   1132: dup
    //   1133: iconst_2
    //   1134: aload_0
    //   1135: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1140: aastore
    //   1141: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   1146: return
    //   1147: iload_1
    //   1148: ldc_w 2125100920
    //   1151: iadd
    //   1152: ldc_w 951756059
    //   1155: iadd
    //   1156: ldc_w 783078805
    //   1159: isub
    //   1160: ldc_w 1891564486
    //   1163: isub
    //   1164: ldc_w 511509699
    //   1167: isub
    //   1168: ldc_w 629011843
    //   1171: ixor
    //   1172: lookupswitch default -> 590, 48085258 -> 590, 823576844 -> 1083
    //   1200: ldc_w -1313599253
    //   1203: ldc_w -1448178638
    //   1206: ldc_w -2021882353
    //   1209: ishr
    //   1210: ishl
    //   1211: ldc_w -1785935710
    //   1214: ior
    //   1215: ldc_w -1078076510
    //   1218: iand
    //   1219: istore_1
    //   1220: goto -> 302
    //   1223: swap
    //   1224: ldc_w 927121947
    //   1227: ldc_w 1057285117
    //   1230: iadd
    //   1231: ldc_w 1984407044
    //   1234: ixor
    //   1235: dup2
    //   1236: if_icmpge -> 509
    //   1239: pop
    //   1240: dup2
    //   1241: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1246: dup
    //   1247: ldc 64512
    //   1249: iand
    //   1250: bipush #10
    //   1252: ishr
    //   1253: swap
    //   1254: bipush #6
    //   1256: ishl
    //   1257: ior
    //   1258: dup
    //   1259: ldc 64512
    //   1261: iand
    //   1262: bipush #10
    //   1264: ishr
    //   1265: swap
    //   1266: bipush #6
    //   1268: ishl
    //   1269: ior
    //   1270: sipush #228
    //   1273: isub
    //   1274: bipush #80
    //   1276: ixor
    //   1277: dup
    //   1278: ldc 64512
    //   1280: iand
    //   1281: bipush #10
    //   1283: ishr
    //   1284: swap
    //   1285: bipush #6
    //   1287: ishl
    //   1288: ior
    //   1289: i2c
    //   1290: dup
    //   1291: dup2_x2
    //   1292: pop2
    //   1293: dup2_x2
    //   1294: dup2_x1
    //   1295: pop2
    //   1296: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1301: pop
    //   1302: ldc_w -1044983463
    //   1305: dup
    //   1306: iushr
    //   1307: bipush #97
    //   1309: ixor
    //   1310: iadd
    //   1311: swap
    //   1312: goto -> 628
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
    //   0: goto -> 26
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: aload_0
    //   10: aconst_null
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;Lnet/minecraft/class_8685;)V
    //   16: aload_0
    //   17: ldc_w ''
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   25: return
    //   26: goto -> 3
  }
  
  public void eb() {
    // Byte code:
    //   0: goto -> 102
    //   3: return
    //   4: ldc_w -471144646
    //   7: dup
    //   8: iadd
    //   9: ldc_w 965843260
    //   12: ixor
    //   13: istore_2
    //   14: goto -> 137
    //   17: aload_1
    //   18: aload_0
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   29: ifeq -> 70
    //   32: aload_0
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_8685;
    //   38: ifnull -> 70
    //   41: return
    //   42: aload_0
    //   43: aload_1
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   49: aload_0
    //   50: aconst_null
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;Lnet/minecraft/class_8685;)V
    //   56: aload_0
    //   57: aload_1
    //   58: <illegal opcode> run : (Lax;Ljava/lang/String;)Ljava/lang/Runnable;
    //   63: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;
    //   68: pop
    //   69: return
    //   70: ldc_w 1967362445
    //   73: ldc_w 676341842
    //   76: ishl
    //   77: ldc_w -866590377
    //   80: ixor
    //   81: istore_2
    //   82: goto -> 137
    //   85: ldc_w -2002705997
    //   88: ldc_w -473119586
    //   91: dup
    //   92: ishl
    //   93: ior
    //   94: ldc_w 2112523402
    //   97: ixor
    //   98: istore_2
    //   99: goto -> 137
    //   102: ldc_w -1461408467
    //   105: istore_2
    //   106: goto -> 109
    //   109: aload_0
    //   110: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   115: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   120: astore_1
    //   121: aload_1
    //   122: ifnull -> 85
    //   125: aload_1
    //   126: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   131: ifeq -> 4
    //   134: goto -> 85
    //   137: iload_2
    //   138: ldc_w 1607250514
    //   141: ixor
    //   142: ldc_w 506864274
    //   145: iadd
    //   146: ldc_w 1427767911
    //   149: ixor
    //   150: ldc_w 365364888
    //   153: iadd
    //   154: ldc_w 273253016
    //   157: iadd
    //   158: ldc_w 132370025
    //   161: isub
    //   162: lookupswitch default -> 42, -1143734687 -> 3, -990301513 -> 42, 147964050 -> 17
  }
  
  public class_8685 ty() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 13
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_8685;
    //   12: areturn
    //   13: aload_0
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   24: astore_1
    //   25: aload_1
    //   26: aload_0
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   37: ifne -> 6
    //   40: aload_0
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   46: goto -> 6
  }
  
  public boolean ml() {
    // Byte code:
    //   0: goto -> 15
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   14: ireturn
    //   15: goto -> 3
  }
  
  public boolean rw() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   17: ireturn
  }
  
  public static class_1011 eo(class_1011 paramclass_1011) {
    // Byte code:
    //   0: goto -> 724
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   14: iload #5
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   21: ldc_w 1436770361
    //   24: dup
    //   25: iand
    //   26: iconst_0
    //   27: ior
    //   28: ldc_w 705729734
    //   31: iand
    //   32: ldc_w '￬\\fǌȤǄȔǌʬd'
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   40: checkcast java/lang/StringBuilder
    //   43: goto -> 246
    //   46: iload_1
    //   47: bipush #32
    //   49: if_icmpne -> 226
    //   52: iconst_1
    //   53: goto -> 322
    //   56: ldc_w 955048797
    //   59: ldc_w -1573570459
    //   62: ldc_w -1621379504
    //   65: ixor
    //   66: ior
    //   67: ldc_w -1141639368
    //   70: ixor
    //   71: istore #7
    //   73: goto -> 648
    //   76: aload_0
    //   77: iconst_0
    //   78: bipush #16
    //   80: bipush #64
    //   82: bipush #32
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;IIII)V
    //   89: aload_0
    //   90: bipush #16
    //   92: bipush #48
    //   94: bipush #48
    //   96: bipush #64
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;IIII)V
    //   103: aload_0
    //   104: areturn
    //   105: swap
    //   106: ldc_w 532752340
    //   109: dup
    //   110: iushr
    //   111: sipush #480
    //   114: ixor
    //   115: dup2
    //   116: if_icmpge -> 3
    //   119: pop
    //   120: dup2
    //   121: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   126: dup
    //   127: ldc 65504
    //   129: iand
    //   130: iconst_5
    //   131: ishr
    //   132: swap
    //   133: bipush #11
    //   135: ishl
    //   136: ior
    //   137: bipush #18
    //   139: iadd
    //   140: dup
    //   141: ldc 49152
    //   143: iand
    //   144: bipush #14
    //   146: ishr
    //   147: swap
    //   148: iconst_2
    //   149: ishl
    //   150: ior
    //   151: dup
    //   152: iconst_0
    //   153: iand
    //   154: bipush #16
    //   156: ishr
    //   157: swap
    //   158: iconst_0
    //   159: ishl
    //   160: ior
    //   161: bipush #58
    //   163: ixor
    //   164: i2c
    //   165: dup
    //   166: dup2_x2
    //   167: pop2
    //   168: dup2_x2
    //   169: dup2_x1
    //   170: pop2
    //   171: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   176: pop
    //   177: ldc_w 1654262365
    //   180: dup
    //   181: imul
    //   182: ldc_w -1404082744
    //   185: ixor
    //   186: iadd
    //   187: swap
    //   188: goto -> 105
    //   191: aload_0
    //   192: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   197: istore_1
    //   198: aload_0
    //   199: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   204: istore_2
    //   205: iload_2
    //   206: bipush #64
    //   208: if_icmpne -> 732
    //   211: iload_1
    //   212: bipush #32
    //   214: if_icmpeq -> 56
    //   217: iload_1
    //   218: bipush #64
    //   220: if_icmpeq -> 56
    //   223: goto -> 732
    //   226: ldc_w -1009980461
    //   229: ldc_w 199381067
    //   232: iadd
    //   233: ldc_w -1783634554
    //   236: ixor
    //   237: istore #7
    //   239: goto -> 648
    //   242: iconst_0
    //   243: goto -> 322
    //   246: swap
    //   247: ldc_w 425094070
    //   250: dup
    //   251: isub
    //   252: bipush #9
    //   254: ixor
    //   255: dup2
    //   256: if_icmpge -> 797
    //   259: pop
    //   260: dup2
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   266: bipush #108
    //   268: iadd
    //   269: sipush #229
    //   272: iadd
    //   273: bipush #31
    //   275: ixor
    //   276: bipush #66
    //   278: ixor
    //   279: dup
    //   280: ldc_w 65528
    //   283: iand
    //   284: iconst_3
    //   285: ishr
    //   286: swap
    //   287: bipush #13
    //   289: ishl
    //   290: ior
    //   291: i2c
    //   292: dup
    //   293: dup2_x2
    //   294: pop2
    //   295: dup2_x2
    //   296: dup2_x1
    //   297: pop2
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   303: pop
    //   304: ldc_w 1703802827
    //   307: ldc_w 1552458923
    //   310: ishl
    //   311: iconst_1
    //   312: ior
    //   313: ldc_w 66521
    //   316: iand
    //   317: iadd
    //   318: swap
    //   319: goto -> 246
    //   322: istore_3
    //   323: iload_3
    //   324: ifeq -> 869
    //   327: bipush #64
    //   329: bipush #64
    //   331: iconst_1
    //   332: <illegal opcode> JNT : (IIZ)Ljava/lang/Object;
    //   337: checkcast net/minecraft/class_1011
    //   340: astore #4
    //   342: aload #4
    //   344: aload_0
    //   345: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   350: aload_0
    //   351: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   356: aload #4
    //   358: astore_0
    //   359: aload_0
    //   360: iconst_0
    //   361: bipush #32
    //   363: bipush #64
    //   365: bipush #32
    //   367: iconst_0
    //   368: <illegal opcode> JNT : (Ljava/lang/Object;IIIII)V
    //   373: aload_0
    //   374: iconst_4
    //   375: bipush #16
    //   377: bipush #16
    //   379: bipush #32
    //   381: iconst_4
    //   382: iconst_4
    //   383: iconst_1
    //   384: iconst_0
    //   385: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   390: aload_0
    //   391: bipush #8
    //   393: bipush #16
    //   395: bipush #16
    //   397: bipush #32
    //   399: iconst_4
    //   400: iconst_4
    //   401: iconst_1
    //   402: iconst_0
    //   403: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   408: aload_0
    //   409: iconst_0
    //   410: bipush #20
    //   412: bipush #24
    //   414: bipush #32
    //   416: iconst_4
    //   417: bipush #12
    //   419: iconst_1
    //   420: iconst_0
    //   421: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   426: aload_0
    //   427: iconst_4
    //   428: bipush #20
    //   430: bipush #16
    //   432: bipush #32
    //   434: iconst_4
    //   435: bipush #12
    //   437: iconst_1
    //   438: iconst_0
    //   439: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   444: aload_0
    //   445: bipush #8
    //   447: bipush #20
    //   449: bipush #8
    //   451: bipush #32
    //   453: iconst_4
    //   454: bipush #12
    //   456: iconst_1
    //   457: iconst_0
    //   458: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   463: aload_0
    //   464: bipush #12
    //   466: bipush #20
    //   468: bipush #16
    //   470: bipush #32
    //   472: iconst_4
    //   473: bipush #12
    //   475: iconst_1
    //   476: iconst_0
    //   477: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   482: aload_0
    //   483: bipush #44
    //   485: bipush #16
    //   487: bipush #-8
    //   489: bipush #32
    //   491: iconst_4
    //   492: iconst_4
    //   493: iconst_1
    //   494: iconst_0
    //   495: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   500: aload_0
    //   501: bipush #48
    //   503: bipush #16
    //   505: bipush #-8
    //   507: bipush #32
    //   509: iconst_4
    //   510: iconst_4
    //   511: iconst_1
    //   512: iconst_0
    //   513: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   518: aload_0
    //   519: bipush #40
    //   521: bipush #20
    //   523: iconst_0
    //   524: bipush #32
    //   526: iconst_4
    //   527: bipush #12
    //   529: iconst_1
    //   530: iconst_0
    //   531: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   536: aload_0
    //   537: bipush #44
    //   539: bipush #20
    //   541: bipush #-8
    //   543: bipush #32
    //   545: iconst_4
    //   546: bipush #12
    //   548: iconst_1
    //   549: iconst_0
    //   550: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   555: aload_0
    //   556: bipush #48
    //   558: bipush #20
    //   560: bipush #-16
    //   562: bipush #32
    //   564: iconst_4
    //   565: bipush #12
    //   567: iconst_1
    //   568: iconst_0
    //   569: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   574: aload_0
    //   575: bipush #52
    //   577: bipush #20
    //   579: bipush #-8
    //   581: bipush #32
    //   583: iconst_4
    //   584: bipush #12
    //   586: iconst_1
    //   587: iconst_0
    //   588: <illegal opcode> JNT : (Ljava/lang/Object;IIIIIIZZ)V
    //   593: goto -> 869
    //   596: iload #7
    //   598: ldc_w 797166850
    //   601: isub
    //   602: ldc_w 1503930449
    //   605: isub
    //   606: ldc_w 699251062
    //   609: ixor
    //   610: ldc_w 877231286
    //   613: ixor
    //   614: ldc_w 459229888
    //   617: iadd
    //   618: ldc_w 758510258
    //   621: ixor
    //   622: lookupswitch default -> 76, -365174473 -> 76, 1715044212 -> 837
    //   648: iload #7
    //   650: ldc_w 101546770
    //   653: ixor
    //   654: ldc_w 1253898843
    //   657: isub
    //   658: ldc_w 1585673448
    //   661: isub
    //   662: ldc_w 1558648762
    //   665: ixor
    //   666: ldc_w 1070060698
    //   669: isub
    //   670: ldc_w 1506583471
    //   673: ixor
    //   674: lookupswitch default -> 46, -139529268 -> 242, 330149051 -> 46, 1355894388 -> 752
    //   708: ldc_w -1173506174
    //   711: ldc_w -1536420104
    //   714: iushr
    //   715: ldc_w 1064436450
    //   718: ixor
    //   719: istore #7
    //   721: goto -> 596
    //   724: ldc_w 1675516445
    //   727: istore #7
    //   729: goto -> 191
    //   732: ldc_w -543353334
    //   735: ldc_w -1295245229
    //   738: ldc_w -982300309
    //   741: iand
    //   742: iushr
    //   743: ldc_w -1598186303
    //   746: ixor
    //   747: istore #7
    //   749: goto -> 648
    //   752: aload_0
    //   753: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   758: iload_2
    //   759: iload_1
    //   760: istore #6
    //   762: istore #5
    //   764: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   769: checkcast java/lang/StringBuilder
    //   772: ldc_w -872649342
    //   775: ldc_w -449169083
    //   778: iadd
    //   779: ldc_w -1321818425
    //   782: ixor
    //   783: ldc_w 'ĸ`¸ￏ¸0¸°ﺏ\\bHX`ﺏ\\bX￟¸ﺏ﹏(X°0Pﷷ'
    //   786: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   791: checkcast java/lang/StringBuilder
    //   794: goto -> 105
    //   797: pop2
    //   798: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   803: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   808: iload #6
    //   810: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   815: ldc_w ')'
    //   818: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   823: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   828: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   833: checkcast java/lang/IllegalStateException
    //   836: athrow
    //   837: aload_0
    //   838: iconst_0
    //   839: iconst_0
    //   840: bipush #32
    //   842: bipush #16
    //   844: <illegal opcode> JNT : (Ljava/lang/Object;IIII)V
    //   849: iload_3
    //   850: ifeq -> 708
    //   853: aload_0
    //   854: bipush #32
    //   856: iconst_0
    //   857: bipush #64
    //   859: bipush #32
    //   861: <illegal opcode> JNT : (Ljava/lang/Object;IIII)V
    //   866: goto -> 708
    //   869: ldc_w 646219790
    //   872: ldc_w 300467633
    //   875: iushr
    //   876: ldc_w -1150194663
    //   879: ior
    //   880: ldc_w -1149764419
    //   883: iand
    //   884: istore #7
    //   886: goto -> 596
  }
  
  public static void bv(class_1011 paramclass_1011, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    int j = -1990944490;
    int i = paramInt1;
    label30: while (true) {
      for (j = 1256997724 << -1415497398 << 1256997724 >>> -1415497398 ^ 0xFD74A6C4;; j = (1788839153 * 1419471995 | 0xE5127434) & 0xE5DEF635) {
        switch (j - 1003092297 + 1686420241 ^ 0x33204C31 ^ 0x5C55578C ^ 0x5DF744DA ^ 0x33620709) {
          case 263319443:
            return;
        } 
        if (i < paramInt3) {
          int k = paramInt2;
          while (true) {
            j = 1063412169 << -1724030069 >> 531793760 ^ 0x1D432A00;
            while (true) {
              switch ((j ^ 0x6E88A916 ^ 0x26F0DB27) - 97711439 + 1058175872 - 221563215 - 1458948019) {
                case -1043605400:
                  i++;
                  continue label30;
              } 
            } 
            break;
          } 
          break;
        } 
      } 
      break;
    } 
  }
  
  public static void ci(class_1011 paramclass_1011, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    int j = -1389808253;
    int i = paramInt1;
    while (true) {
      for (j = (-1570152343 >>> 1518303729 | 0xDD158C00) & 0xFD3DFF0A;; j = (1108115250 * (0xF0A779C4 | 0x420C7F32) | 0x27C0C02A) & 0xEFF0CA2B) {
        switch (j - 1940125504 - 338569470 - 940459428 - 1250215839 - 835487147 + 286050189) {
          case -1589137912:
            return;
          default:
            if (i < paramInt3) {
              int k = paramInt2;
              continue;
            } 
            j = 0xEB4D6B62 ^ 0x5826FA3F & 0xF42A1BCC ^ 0x7703E8C9;
            continue;
          case -1130636149:
            i = paramInt1;
            continue;
          case -1309609631:
            break;
        } 
        if (i < paramInt3) {
          int k = paramInt2;
          continue;
        } 
      } 
      break;
    } 
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 707
    //   3: ldc_w 166267521
    //   6: goto -> 589
    //   9: dup
    //   10: goto -> 917
    //   13: iconst_1
    //   14: ior
    //   15: goto -> 323
    //   18: sipush #148
    //   21: isub
    //   22: goto -> 1073
    //   25: ishl
    //   26: goto -> 1046
    //   29: ldc_w 1285152529
    //   32: goto -> 801
    //   35: ixor
    //   36: goto -> 1256
    //   39: isub
    //   40: goto -> 831
    //   43: aload_0
    //   44: aload #7
    //   46: aload #5
    //   48: aload #6
    //   50: ldc ax
    //   52: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   55: goto -> 295
    //   58: dup
    //   59: goto -> 1010
    //   62: swap
    //   63: dup
    //   64: invokevirtual length : ()I
    //   67: swap
    //   68: dup_x2
    //   69: pop
    //   70: goto -> 474
    //   73: iadd
    //   74: goto -> 739
    //   77: dup2
    //   78: invokevirtual charAt : (I)C
    //   81: goto -> 165
    //   84: iand
    //   85: bipush #10
    //   87: goto -> 263
    //   90: if_icmpge -> 1317
    //   93: goto -> 1428
    //   96: ldc_w 1172444705
    //   99: goto -> 986
    //   102: ixor
    //   103: goto -> 848
    //   106: if_icmpge -> 683
    //   109: goto -> 1262
    //   112: dup
    //   113: ldc_w 32768
    //   116: goto -> 317
    //   119: ishl
    //   120: ior
    //   121: goto -> 336
    //   124: ishr
    //   125: swap
    //   126: bipush #16
    //   128: goto -> 1055
    //   131: ishl
    //   132: ior
    //   133: goto -> 626
    //   136: i2c
    //   137: goto -> 1396
    //   140: ldc_w 173815307
    //   143: goto -> 1313
    //   146: ldc_w 417924088
    //   149: goto -> 276
    //   152: ldc_w 362487610
    //   155: goto -> 651
    //   158: ishr
    //   159: swap
    //   160: bipush #7
    //   162: goto -> 1063
    //   165: sipush #186
    //   168: ixor
    //   169: goto -> 968
    //   172: iand
    //   173: goto -> 1126
    //   176: iand
    //   177: goto -> 748
    //   180: ixor
    //   181: goto -> 887
    //   184: iadd
    //   185: goto -> 1163
    //   188: ior
    //   189: goto -> 305
    //   192: ldc_w 1172444705
    //   195: goto -> 280
    //   198: iadd
    //   199: goto -> 1030
    //   202: bipush #9
    //   204: goto -> 158
    //   207: iadd
    //   208: goto -> 1079
    //   211: lookupswitch default -> 765, 145913416 -> 520, 654171316 -> 520, 750541832 -> 776, 1315312200 -> 43, 1537265034 -> 665
    //   260: goto -> 934
    //   263: ishr
    //   264: swap
    //   265: bipush #6
    //   267: goto -> 387
    //   270: ldc_w -1481345422
    //   273: goto -> 478
    //   276: ixor
    //   277: goto -> 3
    //   280: isub
    //   281: goto -> 1192
    //   284: dup
    //   285: ldc 64512
    //   287: goto -> 84
    //   290: iand
    //   291: iconst_0
    //   292: goto -> 1137
    //   295: dup
    //   296: getstatic ax.gbm : [Ljava/lang/invoke/MethodHandle;
    //   299: swap
    //   300: iload #10
    //   302: goto -> 192
    //   305: ldc_w 2097192
    //   308: goto -> 172
    //   311: ldc_w -311413387
    //   314: goto -> 1157
    //   317: iand
    //   318: bipush #15
    //   320: goto -> 1020
    //   323: ldc_w 148901595
    //   326: iand
    //   327: goto -> 353
    //   330: bipush #90
    //   332: isub
    //   333: goto -> 865
    //   336: dup
    //   337: ldc 65535
    //   339: goto -> 290
    //   342: ishr
    //   343: swap
    //   344: bipush #6
    //   346: goto -> 632
    //   349: ixor
    //   350: goto -> 211
    //   353: iadd
    //   354: goto -> 945
    //   357: sipush #206
    //   360: isub
    //   361: goto -> 112
    //   364: ishr
    //   365: swap
    //   366: bipush #7
    //   368: goto -> 1015
    //   371: iand
    //   372: iconst_2
    //   373: goto -> 973
    //   376: dup2
    //   377: invokevirtual charAt : (I)C
    //   380: goto -> 883
    //   383: i2c
    //   384: goto -> 407
    //   387: ishl
    //   388: ior
    //   389: goto -> 383
    //   392: ixor
    //   393: goto -> 62
    //   396: ishr
    //   397: swap
    //   398: bipush #11
    //   400: goto -> 1118
    //   403: pop
    //   404: goto -> 77
    //   407: dup
    //   408: dup2_x2
    //   409: pop2
    //   410: dup2_x2
    //   411: dup2_x1
    //   412: pop2
    //   413: invokevirtual setCharAt : (IC)V
    //   416: goto -> 1184
    //   419: ldc_w 1864457618
    //   422: goto -> 1378
    //   425: ldc_w 1671900720
    //   428: goto -> 39
    //   431: pop2
    //   432: invokevirtual toString : ()Ljava/lang/String;
    //   435: ldc ax
    //   437: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   440: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   443: astore #6
    //   445: aload_3
    //   446: iconst_3
    //   447: aaload
    //   448: checkcast java/lang/String
    //   451: new java/lang/StringBuilder
    //   454: dup
    //   455: dup2_x1
    //   456: pop2
    //   457: invokespecial <init> : (Ljava/lang/String;)V
    //   460: ldc_w 1842630684
    //   463: goto -> 9
    //   466: iadd
    //   467: goto -> 1218
    //   470: iconst_0
    //   471: goto -> 124
    //   474: dup2
    //   475: goto -> 106
    //   478: ixor
    //   479: goto -> 934
    //   482: dup
    //   483: ldc_w 65528
    //   486: goto -> 734
    //   489: bipush #89
    //   491: ixor
    //   492: goto -> 1288
    //   495: swap
    //   496: aastore
    //   497: goto -> 824
    //   500: if_icmpge -> 431
    //   503: goto -> 403
    //   506: sipush #216
    //   509: goto -> 466
    //   512: ior
    //   513: goto -> 1294
    //   516: dup2
    //   517: goto -> 90
    //   520: aload_0
    //   521: aload #7
    //   523: aload #5
    //   525: aload #6
    //   527: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   530: goto -> 295
    //   533: ldc_w -1831239816
    //   536: imul
    //   537: goto -> 579
    //   540: ishr
    //   541: swap
    //   542: bipush #9
    //   544: goto -> 25
    //   547: aload_3
    //   548: iconst_0
    //   549: aaload
    //   550: checkcast java/lang/Integer
    //   553: invokevirtual intValue : ()I
    //   556: istore #4
    //   558: aload_3
    //   559: iconst_1
    //   560: aaload
    //   561: checkcast java/lang/String
    //   564: new java/lang/StringBuilder
    //   567: dup
    //   568: dup2_x1
    //   569: pop2
    //   570: invokespecial <init> : (Ljava/lang/String;)V
    //   573: ldc_w -1876550900
    //   576: goto -> 962
    //   579: imul
    //   580: goto -> 703
    //   583: iand
    //   584: bipush #10
    //   586: goto -> 342
    //   589: iadd
    //   590: goto -> 1108
    //   593: isub
    //   594: goto -> 956
    //   597: pop
    //   598: goto -> 311
    //   601: sipush #237
    //   604: isub
    //   605: goto -> 330
    //   608: ldc_w 289673457
    //   611: goto -> 207
    //   614: ldc_w 1683134063
    //   617: goto -> 1344
    //   620: ldc_w 1364223755
    //   623: goto -> 35
    //   626: dup
    //   627: ldc 64512
    //   629: goto -> 583
    //   632: ishl
    //   633: ior
    //   634: goto -> 136
    //   637: ldc_w 1364223755
    //   640: goto -> 948
    //   643: iadd
    //   644: goto -> 506
    //   647: iadd
    //   648: goto -> 260
    //   651: isub
    //   652: goto -> 1096
    //   655: ixor
    //   656: goto -> 270
    //   659: bipush #14
    //   661: ishr
    //   662: goto -> 1412
    //   665: aload_0
    //   666: aload #7
    //   668: aload #6
    //   670: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   673: goto -> 295
    //   676: ldc_w -267813450
    //   679: ixor
    //   680: goto -> 1144
    //   683: pop2
    //   684: invokevirtual toString : ()Ljava/lang/String;
    //   687: iconst_0
    //   688: ldc ax
    //   690: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   693: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   696: astore #7
    //   698: iload #4
    //   700: goto -> 742
    //   703: iconst_0
    //   704: goto -> 188
    //   707: goto -> 1238
    //   710: ishl
    //   711: ior
    //   712: goto -> 1232
    //   715: iadd
    //   716: goto -> 620
    //   719: ishr
    //   720: swap
    //   721: bipush #13
    //   723: goto -> 924
    //   726: iadd
    //   727: goto -> 637
    //   730: isub
    //   731: goto -> 146
    //   734: iand
    //   735: iconst_3
    //   736: goto -> 719
    //   739: goto -> 62
    //   742: ldc_w 2133703564
    //   745: goto -> 1273
    //   748: bipush #7
    //   750: goto -> 540
    //   753: iand
    //   754: bipush #9
    //   756: goto -> 364
    //   759: bipush #21
    //   761: isub
    //   762: goto -> 1277
    //   765: new java/lang/UnsupportedOperationException
    //   768: dup
    //   769: ldc_w 'Unsupported handle type!'
    //   772: invokespecial <init> : (Ljava/lang/String;)V
    //   775: athrow
    //   776: aload_0
    //   777: aload #7
    //   779: aload #5
    //   781: aload #6
    //   783: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   786: goto -> 295
    //   789: ldc 49152
    //   791: iand
    //   792: goto -> 659
    //   795: iand
    //   796: bipush #7
    //   798: goto -> 990
    //   801: isub
    //   802: goto -> 140
    //   805: dup_x1
    //   806: ixor
    //   807: goto -> 655
    //   810: pop
    //   811: goto -> 547
    //   814: dup
    //   815: goto -> 929
    //   818: dup
    //   819: ldc 65472
    //   821: goto -> 980
    //   824: aload_2
    //   825: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   828: goto -> 1358
    //   831: ldc_w 1557274225
    //   834: goto -> 349
    //   837: ishl
    //   838: ior
    //   839: goto -> 489
    //   842: ldc_w 824253633
    //   845: goto -> 184
    //   848: ldc_w 362487610
    //   851: goto -> 1382
    //   854: dup2_x2
    //   855: pop2
    //   856: dup2_x2
    //   857: dup2_x1
    //   858: pop2
    //   859: invokevirtual setCharAt : (IC)V
    //   862: goto -> 1205
    //   865: sipush #147
    //   868: ixor
    //   869: goto -> 284
    //   872: ldc_w 621063166
    //   875: goto -> 730
    //   878: ishl
    //   879: ior
    //   880: goto -> 601
    //   883: dup
    //   884: goto -> 789
    //   887: dup
    //   888: goto -> 1419
    //   891: iand
    //   892: goto -> 202
    //   895: dup
    //   896: ixor
    //   897: goto -> 13
    //   900: ixor
    //   901: goto -> 58
    //   904: getstatic ax.gbm : [Ljava/lang/invoke/MethodHandle;
    //   907: iload #10
    //   909: goto -> 96
    //   912: ishl
    //   913: ior
    //   914: goto -> 1352
    //   917: ldc_w -207554592
    //   920: isub
    //   921: goto -> 1348
    //   924: ishl
    //   925: ior
    //   926: goto -> 357
    //   929: ldc 65024
    //   931: goto -> 891
    //   934: swap
    //   935: dup
    //   936: invokevirtual length : ()I
    //   939: swap
    //   940: dup_x2
    //   941: pop
    //   942: goto -> 1222
    //   945: goto -> 1126
    //   948: ixor
    //   949: goto -> 608
    //   952: ior
    //   953: goto -> 1050
    //   956: ldc_w 857608204
    //   959: goto -> 1252
    //   962: ldc_w -1213263754
    //   965: goto -> 533
    //   968: bipush #6
    //   970: goto -> 180
    //   973: ishr
    //   974: swap
    //   975: bipush #14
    //   977: goto -> 912
    //   980: iand
    //   981: bipush #6
    //   983: goto -> 1266
    //   986: isub
    //   987: goto -> 842
    //   990: ishr
    //   991: swap
    //   992: bipush #9
    //   994: goto -> 878
    //   997: ixor
    //   998: goto -> 152
    //   1001: iand
    //   1002: goto -> 470
    //   1005: iand
    //   1006: iconst_4
    //   1007: goto -> 1173
    //   1010: ldc 65535
    //   1012: goto -> 1001
    //   1015: ishl
    //   1016: ior
    //   1017: goto -> 759
    //   1020: ishr
    //   1021: swap
    //   1022: iconst_1
    //   1023: goto -> 837
    //   1026: iadd
    //   1027: goto -> 495
    //   1030: ldc_w 1908844069
    //   1033: goto -> 102
    //   1036: ldc_w 297571421
    //   1039: goto -> 726
    //   1042: isub
    //   1043: goto -> 1307
    //   1046: ior
    //   1047: goto -> 814
    //   1050: bipush #114
    //   1052: goto -> 900
    //   1055: ishl
    //   1056: goto -> 512
    //   1059: ixor
    //   1060: goto -> 1432
    //   1063: ishl
    //   1064: goto -> 952
    //   1067: ldc_w 670837225
    //   1070: goto -> 676
    //   1073: dup
    //   1074: ldc 65532
    //   1076: goto -> 371
    //   1079: aaload
    //   1080: goto -> 1198
    //   1083: sipush #128
    //   1086: isub
    //   1087: goto -> 18
    //   1090: ldc_w 172153875
    //   1093: goto -> 895
    //   1096: ldc_w 621063166
    //   1099: goto -> 1042
    //   1102: ldc_w -1538247659
    //   1105: goto -> 1284
    //   1108: ldc_w 297571421
    //   1111: goto -> 715
    //   1114: dup
    //   1115: goto -> 805
    //   1118: ishl
    //   1119: goto -> 1169
    //   1122: isub
    //   1123: goto -> 1390
    //   1126: swap
    //   1127: dup
    //   1128: invokevirtual length : ()I
    //   1131: swap
    //   1132: dup_x2
    //   1133: pop
    //   1134: goto -> 516
    //   1137: ishr
    //   1138: swap
    //   1139: bipush #16
    //   1141: goto -> 710
    //   1144: ldc_w -671787938
    //   1147: ixor
    //   1148: goto -> 73
    //   1151: ldc_w -207554592
    //   1154: goto -> 392
    //   1157: ldc_w -1227735394
    //   1160: goto -> 1180
    //   1163: ldc_w 1908844069
    //   1166: goto -> 997
    //   1169: ior
    //   1170: goto -> 1188
    //   1173: ishr
    //   1174: swap
    //   1175: bipush #12
    //   1177: goto -> 119
    //   1180: iand
    //   1181: goto -> 1102
    //   1184: pop
    //   1185: goto -> 1067
    //   1188: dup
    //   1189: goto -> 1213
    //   1192: ldc_w 824253633
    //   1195: goto -> 198
    //   1198: dup
    //   1199: ifnonnull -> 295
    //   1202: goto -> 810
    //   1205: pop
    //   1206: goto -> 1090
    //   1209: ixor
    //   1210: goto -> 1226
    //   1213: ldc 65408
    //   1215: goto -> 176
    //   1218: i2c
    //   1219: goto -> 1400
    //   1222: dup2
    //   1223: goto -> 500
    //   1226: ldc_w 1511809022
    //   1229: goto -> 593
    //   1232: dup
    //   1233: ldc 65408
    //   1235: goto -> 795
    //   1238: aload_3
    //   1239: iconst_4
    //   1240: aaload
    //   1241: checkcast java/lang/Integer
    //   1244: invokevirtual intValue : ()I
    //   1247: istore #10
    //   1249: goto -> 904
    //   1252: iadd
    //   1253: goto -> 419
    //   1256: ldc_w 289673457
    //   1259: goto -> 1026
    //   1262: pop
    //   1263: goto -> 1300
    //   1266: ishr
    //   1267: swap
    //   1268: bipush #10
    //   1270: goto -> 131
    //   1273: isub
    //   1274: goto -> 614
    //   1277: sipush #239
    //   1280: ixor
    //   1281: goto -> 818
    //   1284: ixor
    //   1285: goto -> 647
    //   1288: dup
    //   1289: ldc 65024
    //   1291: goto -> 753
    //   1294: sipush #244
    //   1297: goto -> 1122
    //   1300: dup2
    //   1301: invokevirtual charAt : (I)C
    //   1304: goto -> 1083
    //   1307: ldc_w 417924088
    //   1310: goto -> 1059
    //   1313: ixor
    //   1314: goto -> 425
    //   1317: pop2
    //   1318: invokevirtual toString : ()Ljava/lang/String;
    //   1321: astore #5
    //   1323: aload_3
    //   1324: iconst_2
    //   1325: aaload
    //   1326: checkcast java/lang/String
    //   1329: new java/lang/StringBuilder
    //   1332: dup
    //   1333: dup2_x1
    //   1334: pop2
    //   1335: invokespecial <init> : (Ljava/lang/String;)V
    //   1338: ldc_w -1481345422
    //   1341: goto -> 1114
    //   1344: isub
    //   1345: goto -> 1372
    //   1348: isub
    //   1349: goto -> 1151
    //   1352: dup
    //   1353: ldc 65520
    //   1355: goto -> 1005
    //   1358: astore_0
    //   1359: new java/lang/invoke/MutableCallSite
    //   1362: dup
    //   1363: aload_0
    //   1364: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1367: areturn
    //   1368: iconst_5
    //   1369: goto -> 396
    //   1372: ldc_w 2094039248
    //   1375: goto -> 1209
    //   1378: isub
    //   1379: goto -> 29
    //   1382: isub
    //   1383: goto -> 872
    //   1386: iadd
    //   1387: goto -> 1036
    //   1390: sipush #160
    //   1393: goto -> 643
    //   1396: dup
    //   1397: goto -> 854
    //   1400: dup
    //   1401: dup2_x2
    //   1402: pop2
    //   1403: dup2_x2
    //   1404: dup2_x1
    //   1405: pop2
    //   1406: invokevirtual setCharAt : (IC)V
    //   1409: goto -> 597
    //   1412: swap
    //   1413: iconst_2
    //   1414: ishl
    //   1415: ior
    //   1416: goto -> 482
    //   1419: ldc 65504
    //   1421: goto -> 1424
    //   1424: iand
    //   1425: goto -> 1368
    //   1428: pop
    //   1429: goto -> 376
    //   1432: ldc_w 166267521
    //   1435: goto -> 1386
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 688
    //   3: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   6: goto -> 73
    //   9: imul
    //   10: goto -> 614
    //   13: ldc_w 401812366
    //   16: goto -> 755
    //   19: getstatic ax.gbm : [Ljava/lang/invoke/MethodHandle;
    //   22: iload #10
    //   24: goto -> 1096
    //   27: iadd
    //   28: goto -> 50
    //   31: ixor
    //   32: goto -> 743
    //   35: dup2
    //   36: goto -> 1236
    //   39: dup2
    //   40: invokevirtual charAt : (I)C
    //   43: goto -> 277
    //   46: iadd
    //   47: goto -> 437
    //   50: ldc_w 1579719593
    //   53: goto -> 341
    //   56: pop
    //   57: goto -> 39
    //   60: bipush #95
    //   62: iadd
    //   63: goto -> 296
    //   66: aload_2
    //   67: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   70: goto -> 1277
    //   73: iload #11
    //   75: ifeq -> 154
    //   78: goto -> 922
    //   81: ishr
    //   82: swap
    //   83: iconst_3
    //   84: goto -> 638
    //   87: ldc 61440
    //   89: goto -> 267
    //   92: iand
    //   93: goto -> 1045
    //   96: i2c
    //   97: goto -> 838
    //   100: ldc_w -72438432
    //   103: goto -> 368
    //   106: ior
    //   107: goto -> 504
    //   110: isub
    //   111: goto -> 1158
    //   114: iadd
    //   115: goto -> 1188
    //   118: ixor
    //   119: goto -> 982
    //   122: pop
    //   123: goto -> 316
    //   126: ishl
    //   127: ior
    //   128: goto -> 395
    //   131: bipush #32
    //   133: ixor
    //   134: goto -> 968
    //   137: bipush #26
    //   139: iadd
    //   140: goto -> 217
    //   143: ldc_w -1092320498
    //   146: goto -> 200
    //   149: ishl
    //   150: ior
    //   151: goto -> 774
    //   154: dup
    //   155: getstatic ax.gbm : [Ljava/lang/invoke/MethodHandle;
    //   158: swap
    //   159: iload #10
    //   161: goto -> 1230
    //   164: iand
    //   165: bipush #15
    //   167: goto -> 378
    //   170: iadd
    //   171: goto -> 1039
    //   174: ldc_w 1702616164
    //   177: goto -> 786
    //   180: iand
    //   181: iconst_2
    //   182: goto -> 681
    //   185: bipush #53
    //   187: goto -> 1026
    //   190: ldc_w 1028687567
    //   193: goto -> 710
    //   196: iadd
    //   197: goto -> 427
    //   200: ldc_w 861940610
    //   203: ldc_w -2005477238
    //   206: goto -> 1030
    //   209: iadd
    //   210: goto -> 13
    //   213: ixor
    //   214: goto -> 384
    //   217: sipush #187
    //   220: isub
    //   221: goto -> 986
    //   224: bipush #112
    //   226: ixor
    //   227: goto -> 800
    //   230: iadd
    //   231: goto -> 174
    //   234: ior
    //   235: goto -> 185
    //   238: nop
    //   239: nop
    //   240: nop
    //   241: nop
    //   242: nop
    //   243: athrow
    //   244: new java/lang/UnsupportedOperationException
    //   247: dup
    //   248: ldc_w 'Unsupported handle type!'
    //   251: invokespecial <init> : (Ljava/lang/String;)V
    //   254: athrow
    //   255: dup
    //   256: goto -> 416
    //   259: ixor
    //   260: goto -> 834
    //   263: pop
    //   264: goto -> 510
    //   267: iand
    //   268: goto -> 331
    //   271: ldc_w 539860889
    //   274: goto -> 1154
    //   277: dup
    //   278: goto -> 704
    //   281: goto -> 384
    //   284: ldc_w 1021331592
    //   287: goto -> 1102
    //   290: ldc_w 1698663281
    //   293: goto -> 196
    //   296: dup
    //   297: ldc 63488
    //   299: iand
    //   300: bipush #11
    //   302: ishr
    //   303: swap
    //   304: iconst_5
    //   305: ishl
    //   306: ior
    //   307: goto -> 478
    //   310: ldc_w 2022109416
    //   313: goto -> 27
    //   316: dup2
    //   317: invokevirtual charAt : (I)C
    //   320: goto -> 1106
    //   323: iadd
    //   324: goto -> 1199
    //   327: ior
    //   328: goto -> 100
    //   331: bipush #12
    //   333: goto -> 813
    //   336: iconst_0
    //   337: ishr
    //   338: goto -> 915
    //   341: ixor
    //   342: goto -> 591
    //   345: sipush #156
    //   348: goto -> 46
    //   351: goto -> 670
    //   354: bipush #85
    //   356: ixor
    //   357: goto -> 60
    //   360: dup
    //   361: goto -> 87
    //   364: i2c
    //   365: goto -> 255
    //   368: iand
    //   369: goto -> 670
    //   372: ldc_w 1828340613
    //   375: goto -> 724
    //   378: ishr
    //   379: swap
    //   380: iconst_1
    //   381: goto -> 1251
    //   384: swap
    //   385: dup
    //   386: invokevirtual length : ()I
    //   389: swap
    //   390: dup_x2
    //   391: pop
    //   392: goto -> 1173
    //   395: sipush #146
    //   398: isub
    //   399: goto -> 224
    //   402: iadd
    //   403: goto -> 410
    //   406: pop
    //   407: goto -> 143
    //   410: ldc_w 375122044
    //   413: goto -> 170
    //   416: dup2_x2
    //   417: pop2
    //   418: dup2_x2
    //   419: dup2_x1
    //   420: pop2
    //   421: invokevirtual setCharAt : (IC)V
    //   424: goto -> 728
    //   427: ldc_w 1569197932
    //   430: goto -> 720
    //   433: iadd
    //   434: goto -> 451
    //   437: sipush #166
    //   440: goto -> 925
    //   443: ixor
    //   444: goto -> 372
    //   447: pop
    //   448: goto -> 701
    //   451: ldc_w 1404504512
    //   454: goto -> 31
    //   457: dup
    //   458: ldc 65024
    //   460: iand
    //   461: bipush #9
    //   463: ishr
    //   464: swap
    //   465: bipush #7
    //   467: ishl
    //   468: ior
    //   469: goto -> 896
    //   472: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   475: goto -> 73
    //   478: dup
    //   479: ldc 64512
    //   481: iand
    //   482: bipush #10
    //   484: ishr
    //   485: swap
    //   486: bipush #6
    //   488: ishl
    //   489: ior
    //   490: goto -> 96
    //   493: iadd
    //   494: goto -> 516
    //   497: ldc_w 4728027
    //   500: ixor
    //   501: goto -> 1256
    //   504: sipush #128
    //   507: goto -> 114
    //   510: ldc_w -1874217870
    //   513: goto -> 1260
    //   516: ldc_w 369076512
    //   519: goto -> 323
    //   522: ldc_w 1702616164
    //   525: goto -> 493
    //   528: lookupswitch default -> 244, 104299368 -> 1138, 872277882 -> 472, 1534202030 -> 3, 1971561982 -> 695
    //   572: ldc_w 369076512
    //   575: goto -> 402
    //   578: ldc_w 366541474
    //   581: goto -> 9
    //   584: dup
    //   585: ldc_w 65528
    //   588: goto -> 1293
    //   591: ldc_w 1224054996
    //   594: goto -> 1222
    //   597: iconst_0
    //   598: istore #11
    //   600: aload_3
    //   601: iconst_4
    //   602: aaload
    //   603: checkcast java/lang/Integer
    //   606: invokevirtual intValue : ()I
    //   609: istore #10
    //   611: goto -> 19
    //   614: ldc_w -155503570
    //   617: goto -> 213
    //   620: iand
    //   621: bipush #13
    //   623: goto -> 81
    //   626: dup
    //   627: dup2_x2
    //   628: pop2
    //   629: dup2_x2
    //   630: dup2_x1
    //   631: pop2
    //   632: invokevirtual setCharAt : (IC)V
    //   635: goto -> 406
    //   638: ishl
    //   639: ior
    //   640: goto -> 714
    //   643: pop2
    //   644: invokevirtual toString : ()Ljava/lang/String;
    //   647: astore #5
    //   649: aload_3
    //   650: iconst_2
    //   651: aaload
    //   652: checkcast java/lang/String
    //   655: new java/lang/StringBuilder
    //   658: dup
    //   659: dup2_x1
    //   660: pop2
    //   661: invokespecial <init> : (Ljava/lang/String;)V
    //   664: ldc_w -170481945
    //   667: goto -> 578
    //   670: swap
    //   671: dup
    //   672: invokevirtual length : ()I
    //   675: swap
    //   676: dup_x2
    //   677: pop
    //   678: goto -> 903
    //   681: ishr
    //   682: swap
    //   683: bipush #14
    //   685: goto -> 149
    //   688: goto -> 597
    //   691: iconst_0
    //   692: goto -> 790
    //   695: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   698: goto -> 73
    //   701: goto -> 994
    //   704: ldc 65535
    //   706: iand
    //   707: goto -> 336
    //   710: ishr
    //   711: goto -> 691
    //   714: dup
    //   715: ldc 65532
    //   717: goto -> 180
    //   720: iadd
    //   721: goto -> 780
    //   724: ixor
    //   725: goto -> 807
    //   728: pop
    //   729: goto -> 1193
    //   732: swap
    //   733: dup
    //   734: invokevirtual length : ()I
    //   737: swap
    //   738: dup_x2
    //   739: pop
    //   740: goto -> 35
    //   743: ldc_w 677151886
    //   746: goto -> 209
    //   749: ldc_w 1712030173
    //   752: goto -> 1212
    //   755: isub
    //   756: goto -> 290
    //   759: dup
    //   760: ldc 65024
    //   762: iand
    //   763: bipush #9
    //   765: ishr
    //   766: swap
    //   767: bipush #7
    //   769: ishl
    //   770: ior
    //   771: goto -> 1123
    //   774: bipush #127
    //   776: iadd
    //   777: goto -> 584
    //   780: ldc_w 564022615
    //   783: goto -> 1226
    //   786: iadd
    //   787: goto -> 572
    //   790: ior
    //   791: goto -> 1167
    //   794: if_icmpge -> 856
    //   797: goto -> 56
    //   800: dup
    //   801: ldc_w 32768
    //   804: goto -> 164
    //   807: ldc_w 1183808039
    //   810: goto -> 433
    //   813: ishr
    //   814: swap
    //   815: iconst_4
    //   816: goto -> 1242
    //   819: bipush #112
    //   821: goto -> 1086
    //   824: iadd
    //   825: goto -> 522
    //   828: ldc_w 1579719593
    //   831: goto -> 1150
    //   834: iconst_0
    //   835: goto -> 327
    //   838: dup
    //   839: dup2_x2
    //   840: pop2
    //   841: dup2_x2
    //   842: dup2_x1
    //   843: pop2
    //   844: invokevirtual setCharAt : (IC)V
    //   847: goto -> 263
    //   850: ldc_w 777130862
    //   853: goto -> 443
    //   856: pop2
    //   857: invokevirtual toString : ()Ljava/lang/String;
    //   860: iconst_0
    //   861: ldc ax
    //   863: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   866: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   869: astore #6
    //   871: aload_3
    //   872: iconst_3
    //   873: aaload
    //   874: checkcast java/lang/String
    //   877: new java/lang/StringBuilder
    //   880: dup
    //   881: dup2_x1
    //   882: pop2
    //   883: invokespecial <init> : (Ljava/lang/String;)V
    //   886: ldc_w 1677152395
    //   889: goto -> 955
    //   892: iadd
    //   893: goto -> 271
    //   896: sipush #146
    //   899: isub
    //   900: goto -> 929
    //   903: dup2
    //   904: if_icmpge -> 643
    //   907: goto -> 122
    //   910: bipush #17
    //   912: goto -> 1119
    //   915: swap
    //   916: bipush #16
    //   918: ishl
    //   919: goto -> 106
    //   922: goto -> 66
    //   925: iadd
    //   926: goto -> 1090
    //   929: dup
    //   930: ldc_w 65528
    //   933: iand
    //   934: iconst_3
    //   935: ishr
    //   936: swap
    //   937: bipush #13
    //   939: ishl
    //   940: ior
    //   941: goto -> 354
    //   944: dup2
    //   945: invokevirtual charAt : (I)C
    //   948: goto -> 131
    //   951: dup
    //   952: goto -> 259
    //   955: dup
    //   956: swap
    //   957: imul
    //   958: goto -> 1112
    //   961: ldc_w 234881025
    //   964: ixor
    //   965: goto -> 1035
    //   968: dup
    //   969: ldc 57344
    //   971: goto -> 620
    //   974: iadd
    //   975: goto -> 284
    //   978: isub
    //   979: goto -> 910
    //   982: aaload
    //   983: goto -> 1205
    //   986: i2c
    //   987: goto -> 626
    //   990: iadd
    //   991: goto -> 828
    //   994: aload_3
    //   995: iconst_0
    //   996: aaload
    //   997: checkcast java/lang/Integer
    //   1000: invokevirtual intValue : ()I
    //   1003: istore #4
    //   1005: aload_3
    //   1006: iconst_1
    //   1007: aaload
    //   1008: checkcast java/lang/String
    //   1011: new java/lang/StringBuilder
    //   1014: dup
    //   1015: dup2_x1
    //   1016: pop2
    //   1017: invokespecial <init> : (Ljava/lang/String;)V
    //   1020: ldc_w 1736575353
    //   1023: goto -> 951
    //   1026: ixor
    //   1027: goto -> 819
    //   1030: isub
    //   1031: ishl
    //   1032: goto -> 961
    //   1035: iadd
    //   1036: goto -> 1164
    //   1039: ldc_w 939258629
    //   1042: goto -> 110
    //   1045: iadd
    //   1046: goto -> 281
    //   1049: pop
    //   1050: goto -> 944
    //   1053: pop2
    //   1054: invokevirtual toString : ()Ljava/lang/String;
    //   1057: ldc ax
    //   1059: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1062: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1065: invokevirtual returnType : ()Ljava/lang/Class;
    //   1068: astore #7
    //   1070: aload_0
    //   1071: aload #6
    //   1073: aload #5
    //   1075: aload #7
    //   1077: iload #4
    //   1079: goto -> 749
    //   1082: iadd
    //   1083: goto -> 1271
    //   1086: ixor
    //   1087: goto -> 345
    //   1090: sipush #219
    //   1093: goto -> 978
    //   1096: ldc_w 607472885
    //   1099: goto -> 230
    //   1102: ixor
    //   1103: goto -> 1246
    //   1106: bipush #65
    //   1108: iadd
    //   1109: goto -> 759
    //   1112: ldc_w 126954361
    //   1115: ixor
    //   1116: goto -> 732
    //   1119: isub
    //   1120: goto -> 364
    //   1123: dup
    //   1124: ldc_w 65528
    //   1127: iand
    //   1128: iconst_3
    //   1129: ishr
    //   1130: swap
    //   1131: bipush #13
    //   1133: ishl
    //   1134: ior
    //   1135: goto -> 457
    //   1138: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1141: goto -> 73
    //   1144: ldc_w 1021331592
    //   1147: goto -> 118
    //   1150: ixor
    //   1151: goto -> 1216
    //   1154: iadd
    //   1155: goto -> 1144
    //   1158: ldc_w 2022109416
    //   1161: goto -> 990
    //   1164: goto -> 732
    //   1167: ldc_w 927606283
    //   1170: goto -> 92
    //   1173: dup2
    //   1174: goto -> 794
    //   1177: ishr
    //   1178: swap
    //   1179: bipush #13
    //   1181: goto -> 126
    //   1184: isub
    //   1185: goto -> 310
    //   1188: bipush #11
    //   1190: goto -> 1298
    //   1193: ldc_w 615043997
    //   1196: goto -> 190
    //   1199: ldc_w 375122044
    //   1202: goto -> 1082
    //   1205: dup
    //   1206: ifnonnull -> 73
    //   1209: goto -> 447
    //   1212: iadd
    //   1213: goto -> 850
    //   1216: ldc_w 1224054996
    //   1219: goto -> 892
    //   1222: iadd
    //   1223: goto -> 1287
    //   1226: isub
    //   1227: goto -> 528
    //   1230: ldc_w 607472885
    //   1233: goto -> 824
    //   1236: if_icmpge -> 1053
    //   1239: goto -> 1049
    //   1242: ishl
    //   1243: goto -> 234
    //   1246: swap
    //   1247: aastore
    //   1248: goto -> 66
    //   1251: ishl
    //   1252: ior
    //   1253: goto -> 137
    //   1256: iadd
    //   1257: goto -> 351
    //   1260: ldc_w -1743810417
    //   1263: ldc_w -1710997990
    //   1266: iadd
    //   1267: iushr
    //   1268: goto -> 497
    //   1271: ldc_w 939258629
    //   1274: goto -> 1184
    //   1277: astore_0
    //   1278: new java/lang/invoke/MutableCallSite
    //   1281: dup
    //   1282: aload_0
    //   1283: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1286: areturn
    //   1287: ldc_w 539860889
    //   1290: goto -> 974
    //   1293: iand
    //   1294: iconst_3
    //   1295: goto -> 1177
    //   1298: ixor
    //   1299: goto -> 360
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ax.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */