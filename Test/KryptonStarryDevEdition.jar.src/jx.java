import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class jx extends wj {
  public to ojf;
  
  public pw gm;
  
  public float km = 4.0F;
  
  public float zmv = 2.0F;
  
  public float qze = 0.15F;
  
  public float fx;
  
  public float xc;
  
  public boolean bd;
  
  public static final MethodHandle[] zse = new MethodHandle[(1482826498 >>> 88813298 | 0x67) & 0xDBF9A9E7];
  
  public jx(mb parammb, qee paramqee, int paramInt) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: aload_1
    //   8: aload_2
    //   9: iload_3
    //   10: invokespecial <init> : (Lmb;Lqee;I)V
    //   13: aload_0
    //   14: bipush #40
    //   16: bipush #40
    //   18: bipush #45
    //   20: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   25: checkcast pw
    //   28: putfield gm : Lpw;
    //   31: aload_0
    //   32: ldc 4.0
    //   34: putfield km : F
    //   37: aload_0
    //   38: fconst_2
    //   39: putfield zmv : F
    //   42: aload_0
    //   43: ldc 0.15
    //   45: putfield qze : F
    //   48: aload_0
    //   49: fconst_0
    //   50: putfield fx : F
    //   53: aload_0
    //   54: fconst_0
    //   55: putfield xc : F
    //   58: aload_0
    //   59: iconst_0
    //   60: putfield bd : Z
    //   63: aload_0
    //   64: aload_2
    //   65: checkcast to
    //   68: putfield ojf : Lto;
    //   71: return
  }
  
  public void vk(mv parammv, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 663
    //   3: ldc -1021607653
    //   5: dup
    //   6: isub
    //   7: ldc 853159218
    //   9: ior
    //   10: ldc 2077962038
    //   12: iand
    //   13: istore #24
    //   15: goto -> 730
    //   18: pop2
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   39: dadd
    //   40: ldc2_w 8.0
    //   43: dadd
    //   44: dstore #11
    //   46: aload_1
    //   47: aload_0
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Enum;
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   63: dload #11
    //   65: iload #10
    //   67: i2d
    //   68: aload_0
    //   69: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   74: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   79: pop2
    //   80: aload_0
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   86: aload_0
    //   87: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   92: iadd
    //   93: aload_0
    //   94: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   99: iadd
    //   100: bipush #25
    //   102: iadd
    //   103: istore #13
    //   105: aload_0
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   111: iconst_5
    //   112: iadd
    //   113: istore #14
    //   115: aload_0
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   121: bipush #10
    //   123: isub
    //   124: istore #15
    //   126: aload_1
    //   127: aload_0
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   133: iload #14
    //   135: i2d
    //   136: iload #13
    //   138: i2d
    //   139: iload #14
    //   141: iload #15
    //   143: iadd
    //   144: i2d
    //   145: iload #13
    //   147: i2f
    //   148: ldc 4.0
    //   150: fadd
    //   151: f2d
    //   152: ldc2_w 2.0
    //   155: ldc2_w 2.0
    //   158: ldc2_w 2.0
    //   161: ldc2_w 2.0
    //   164: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   169: iload #6
    //   171: iconst_1
    //   172: isub
    //   173: i2f
    //   174: fstore #16
    //   176: fload #16
    //   178: fconst_0
    //   179: fcmpg
    //   180: ifge -> 823
    //   183: iload #7
    //   185: iconst_1
    //   186: isub
    //   187: i2f
    //   188: fstore #16
    //   190: goto -> 823
    //   193: aload_1
    //   194: aload_0
    //   195: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   200: fload #19
    //   202: f2d
    //   203: iload #13
    //   205: i2d
    //   206: fload #19
    //   208: fload #18
    //   210: fadd
    //   211: f2d
    //   212: iload #13
    //   214: i2f
    //   215: ldc 4.0
    //   217: fadd
    //   218: f2d
    //   219: ldc2_w 2.0
    //   222: ldc2_w 2.0
    //   225: ldc2_w 2.0
    //   228: ldc2_w 2.0
    //   231: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   236: aload_0
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   242: ifeq -> 845
    //   245: aload_0
    //   246: iconst_0
    //   247: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   252: aload_0
    //   253: fconst_0
    //   254: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   259: aload_0
    //   260: ldc 0.01
    //   262: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   267: goto -> 845
    //   270: return
    //   271: ldc -1538900763
    //   273: ldc -1471346110
    //   275: ior
    //   276: ldc -1869299712
    //   278: ior
    //   279: ldc -71512856
    //   281: iand
    //   282: istore #24
    //   284: goto -> 963
    //   287: fload #4
    //   289: ldc 0.05
    //   291: fmul
    //   292: fstore #5
    //   294: aload_0
    //   295: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   300: ldc 0.01
    //   302: fcmpl
    //   303: ifle -> 860
    //   306: aload_0
    //   307: aload_0
    //   308: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   313: f2d
    //   314: dconst_0
    //   315: ldc2_w 0.15000000596046448
    //   318: fload #5
    //   320: f2d
    //   321: <illegal opcode> JNT : (DDDD)D
    //   326: d2f
    //   327: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   332: aload_0
    //   333: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   338: ldc 0.01
    //   340: fcmpg
    //   341: ifge -> 860
    //   344: aload_0
    //   345: ldc 0.99
    //   347: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   352: goto -> 860
    //   355: aload_0
    //   356: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   361: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   366: aload_0
    //   367: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   372: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Enum;
    //   377: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   382: istore #6
    //   384: aload_0
    //   385: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   390: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   395: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   400: istore #7
    //   402: aload_0
    //   403: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   408: i2f
    //   409: iload #7
    //   411: i2f
    //   412: fdiv
    //   413: fstore #8
    //   415: aload_0
    //   416: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   421: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   426: astore #22
    //   428: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   433: checkcast java/lang/StringBuilder
    //   436: aload #22
    //   438: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   443: ldc_w ':'
    //   446: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   451: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   456: astore #9
    //   458: aload_0
    //   459: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   464: aload_0
    //   465: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   470: iadd
    //   471: aload_0
    //   472: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   477: iadd
    //   478: bipush #9
    //   480: iadd
    //   481: istore #10
    //   483: aload_1
    //   484: aload #9
    //   486: aload_0
    //   487: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   492: iconst_5
    //   493: iadd
    //   494: i2d
    //   495: iload #10
    //   497: i2d
    //   498: <illegal opcode> JNT : ()Lpw;
    //   503: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   508: pop2
    //   509: aload_0
    //   510: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   515: i2d
    //   516: aload_1
    //   517: aload_0
    //   518: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   523: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   528: astore #23
    //   530: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   535: checkcast java/lang/StringBuilder
    //   538: aload #23
    //   540: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   545: ldc_w 754684370
    //   548: ldc_w 1901932348
    //   551: dup2
    //   552: iadd
    //   553: imul
    //   554: isub
    //   555: iconst_0
    //   556: ior
    //   557: ldc_w -2007491820
    //   560: iand
    //   561: ldc_w '먙ꀙ'
    //   564: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   569: checkcast java/lang/StringBuilder
    //   572: goto -> 575
    //   575: swap
    //   576: ldc_w -370695285
    //   579: dup
    //   580: iushr
    //   581: ldc_w 1916150
    //   584: ixor
    //   585: dup2
    //   586: if_icmpge -> 18
    //   589: pop
    //   590: dup2
    //   591: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   596: dup
    //   597: ldc_w 49152
    //   600: iand
    //   601: bipush #14
    //   603: ishr
    //   604: swap
    //   605: iconst_2
    //   606: ishl
    //   607: ior
    //   608: sipush #159
    //   611: ixor
    //   612: sipush #170
    //   615: isub
    //   616: bipush #79
    //   618: isub
    //   619: dup
    //   620: ldc_w 64512
    //   623: iand
    //   624: bipush #10
    //   626: ishr
    //   627: swap
    //   628: bipush #6
    //   630: ishl
    //   631: ior
    //   632: i2c
    //   633: dup
    //   634: dup2_x2
    //   635: pop2
    //   636: dup2_x2
    //   637: dup2_x1
    //   638: pop2
    //   639: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   644: pop
    //   645: ldc_w 1308320449
    //   648: dup
    //   649: ldc_w -685115178
    //   652: iadd
    //   653: ior
    //   654: ldc_w 1845459926
    //   657: ixor
    //   658: iadd
    //   659: swap
    //   660: goto -> 575
    //   663: ldc_w -732761938
    //   666: istore #24
    //   668: goto -> 287
    //   671: aload_0
    //   672: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   677: ldc 0.01
    //   679: fcmpl
    //   680: ifle -> 784
    //   683: iload #14
    //   685: i2f
    //   686: iload #6
    //   688: i2f
    //   689: fload #18
    //   691: fmul
    //   692: fadd
    //   693: fstore #20
    //   695: iload #14
    //   697: i2f
    //   698: fload #17
    //   700: fload #18
    //   702: fmul
    //   703: fadd
    //   704: fstore #21
    //   706: fload #20
    //   708: f2d
    //   709: fload #21
    //   711: f2d
    //   712: aload_0
    //   713: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   718: f2d
    //   719: <illegal opcode> JNT : (DDD)D
    //   724: d2f
    //   725: fstore #19
    //   727: goto -> 271
    //   730: iload #24
    //   732: ldc_w 995936857
    //   735: ixor
    //   736: ldc_w 1490527859
    //   739: isub
    //   740: ldc_w 1661226263
    //   743: ixor
    //   744: ldc_w 1984407604
    //   747: isub
    //   748: ldc_w 268702491
    //   751: ixor
    //   752: ldc_w 1587228105
    //   755: iadd
    //   756: lookupswitch default -> 671, -1409112983 -> 671, 1145199366 -> 808
    //   784: ldc_w 1232794154
    //   787: ldc_w 1656519977
    //   790: ldc_w -1854785105
    //   793: ixor
    //   794: ixor
    //   795: ldc_w 1520048537
    //   798: ior
    //   799: ldc_w 1520163803
    //   802: iand
    //   803: istore #24
    //   805: goto -> 730
    //   808: iload #14
    //   810: i2f
    //   811: iload #6
    //   813: i2f
    //   814: fload #18
    //   816: fmul
    //   817: fadd
    //   818: fstore #19
    //   820: goto -> 271
    //   823: iload #6
    //   825: iconst_1
    //   826: iadd
    //   827: i2f
    //   828: fstore #17
    //   830: fload #17
    //   832: iload #7
    //   834: i2f
    //   835: fcmpl
    //   836: iflt -> 894
    //   839: fconst_0
    //   840: fstore #17
    //   842: goto -> 894
    //   845: ldc_w 84713507
    //   848: dup
    //   849: swap
    //   850: ior
    //   851: ldc_w -441852313
    //   854: ixor
    //   855: istore #24
    //   857: goto -> 963
    //   860: ldc_w 1042402620
    //   863: ldc_w -1795136927
    //   866: iand
    //   867: ldc_w -2090498048
    //   870: ior
    //   871: ldc_w -1276794030
    //   874: iand
    //   875: istore #24
    //   877: goto -> 1016
    //   880: ldc_w 324078959
    //   883: dup
    //   884: isub
    //   885: ldc_w 897330689
    //   888: ixor
    //   889: istore #24
    //   891: goto -> 1016
    //   894: iload #15
    //   896: iload #7
    //   898: idiv
    //   899: i2f
    //   900: fstore #18
    //   902: aload_0
    //   903: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   908: ldc 0.01
    //   910: fcmpl
    //   911: ifle -> 3
    //   914: iload #14
    //   916: i2f
    //   917: fload #16
    //   919: fload #18
    //   921: fmul
    //   922: fadd
    //   923: fstore #20
    //   925: iload #14
    //   927: i2f
    //   928: iload #6
    //   930: i2f
    //   931: fload #18
    //   933: fmul
    //   934: fadd
    //   935: fstore #21
    //   937: fload #20
    //   939: f2d
    //   940: fload #21
    //   942: f2d
    //   943: fconst_1
    //   944: aload_0
    //   945: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   950: fsub
    //   951: f2d
    //   952: <illegal opcode> JNT : (DDD)D
    //   957: d2f
    //   958: fstore #19
    //   960: goto -> 271
    //   963: iload #24
    //   965: ldc_w 1452839695
    //   968: isub
    //   969: ldc_w 1258647643
    //   972: ixor
    //   973: ldc_w 1373975310
    //   976: ixor
    //   977: ldc_w 1448075502
    //   980: ixor
    //   981: ldc_w 2063570685
    //   984: ixor
    //   985: ldc_w 1488713584
    //   988: isub
    //   989: lookupswitch default -> 193, -73919193 -> 193, 1671489283 -> 270
    //   1016: iload #24
    //   1018: ldc_w 1430512685
    //   1021: isub
    //   1022: ldc_w 1066439369
    //   1025: isub
    //   1026: ldc_w 1804577837
    //   1029: iadd
    //   1030: ldc_w 781338914
    //   1033: ixor
    //   1034: ldc_w 1568161989
    //   1037: isub
    //   1038: ldc_w 1643743143
    //   1041: ixor
    //   1042: lookupswitch default -> 355, -2034027273 -> 1068, -1529516302 -> 355
    //   1068: aload_0
    //   1069: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   1074: ldc 0.01
    //   1076: fcmpl
    //   1077: ifle -> 880
    //   1080: aload_0
    //   1081: aload_0
    //   1082: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   1087: f2d
    //   1088: dconst_0
    //   1089: ldc2_w 0.15000000596046448
    //   1092: fload #5
    //   1094: f2d
    //   1095: <illegal opcode> JNT : (DDDD)D
    //   1100: d2f
    //   1101: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   1106: goto -> 880
  }
  
  public void yz(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 3
    //   3: ldc_w -725819691
    //   6: istore_2
    //   7: goto -> 104
    //   10: iload_2
    //   11: ldc_w 1664307542
    //   14: iadd
    //   15: ldc_w 1177974326
    //   18: isub
    //   19: ldc_w 123721763
    //   22: ixor
    //   23: ldc_w 323107848
    //   26: isub
    //   27: ldc_w 630537433
    //   30: iadd
    //   31: ldc_w 788386106
    //   34: isub
    //   35: lookupswitch default -> 185, -714168465 -> 68, -284010928 -> 193, 900705861 -> 185
    //   68: aload_1
    //   69: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   74: sipush #262
    //   77: if_icmpne -> 214
    //   80: aload_0
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   86: goto -> 89
    //   89: ldc_w -429771352
    //   92: ldc_w 614968333
    //   95: ior
    //   96: ldc_w -554731840
    //   99: ixor
    //   100: istore_2
    //   101: goto -> 10
    //   104: aload_0
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   110: ifeq -> 89
    //   113: aload_0
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;)Lmb;
    //   119: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   124: ifeq -> 89
    //   127: aload_1
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   133: sipush #259
    //   136: if_icmpne -> 164
    //   139: aload_0
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   145: aload_0
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   161: goto -> 89
    //   164: ldc_w 2111811071
    //   167: ldc_w 1851561116
    //   170: dup
    //   171: iadd
    //   172: imul
    //   173: ldc_w -666251245
    //   176: ior
    //   177: ldc_w -657597185
    //   180: iand
    //   181: istore_2
    //   182: goto -> 10
    //   185: aload_0
    //   186: aload_1
    //   187: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   192: return
    //   193: aload_1
    //   194: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   199: sipush #263
    //   202: if_icmpne -> 89
    //   205: aload_0
    //   206: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   211: goto -> 89
    //   214: ldc_w -746674891
    //   217: ldc_w -905192138
    //   220: ior
    //   221: ldc_w 635839304
    //   224: ior
    //   225: ldc_w -270130310
    //   228: iand
    //   229: istore_2
    //   230: goto -> 10
  }
  
  public void pe() {
    // Byte code:
    //   0: goto -> 22
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   14: aload_0
    //   15: iconst_1
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   21: return
    //   22: goto -> 3
  }
  
  public void ntb() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   17: aload_0
    //   18: iconst_1
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   24: return
  }
  
  public void yr(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 187
    //   3: ldc_w 907567321
    //   6: ldc_w -2063892174
    //   9: isub
    //   10: ldc_w 1786047201
    //   13: ixor
    //   14: istore_3
    //   15: goto -> 109
    //   18: ldc_w -394769874
    //   21: dup
    //   22: ixor
    //   23: ldc_w 1465345792
    //   26: ior
    //   27: ldc_w -680036461
    //   30: iand
    //   31: istore_3
    //   32: goto -> 109
    //   35: aload_0
    //   36: aload_1
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   42: aload_1
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;DD)Z
    //   53: ifeq -> 3
    //   56: aload_1
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   62: ifne -> 203
    //   65: aload_0
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   71: goto -> 3
    //   74: aload_1
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   80: iconst_2
    //   81: if_icmpne -> 3
    //   84: aload_0
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   90: aload_0
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   106: goto -> 3
    //   109: iload_3
    //   110: ldc_w 877810858
    //   113: iadd
    //   114: ldc_w 578760395
    //   117: ixor
    //   118: ldc_w 292338783
    //   121: isub
    //   122: ldc_w 1889828523
    //   125: isub
    //   126: ldc_w 1902503375
    //   129: iadd
    //   130: ldc_w 1918656212
    //   133: iadd
    //   134: lookupswitch default -> 168, -1888046892 -> 194, -210107434 -> 168, 193437434 -> 74
    //   168: aload_1
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   174: iconst_1
    //   175: if_icmpne -> 18
    //   178: aload_0
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   184: goto -> 3
    //   187: ldc_w -954054402
    //   190: istore_3
    //   191: goto -> 35
    //   194: aload_0
    //   195: aload_1
    //   196: iload_2
    //   197: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   202: return
    //   203: ldc_w -222829362
    //   206: ldc_w 487537179
    //   209: ishr
    //   210: ldc_w 1713668096
    //   213: ior
    //   214: ldc_w 2137358413
    //   217: iand
    //   218: istore_3
    //   219: goto -> 109
  }
  
  public void zxs() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: fconst_0
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   13: aload_0
    //   14: fconst_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   20: aload_0
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   26: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 814
    //   3: ldc_w 2012321016
    //   6: goto -> 230
    //   9: dup2
    //   10: invokevirtual charAt : (I)C
    //   13: goto -> 496
    //   16: isub
    //   17: goto -> 695
    //   20: iconst_2
    //   21: goto -> 307
    //   24: dup
    //   25: goto -> 466
    //   28: aload_0
    //   29: aload #7
    //   31: aload #5
    //   33: aload #6
    //   35: ldc jx
    //   37: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   40: goto -> 668
    //   43: ior
    //   44: goto -> 90
    //   47: bipush #13
    //   49: goto -> 56
    //   52: dup
    //   53: goto -> 160
    //   56: ishr
    //   57: swap
    //   58: iconst_3
    //   59: goto -> 368
    //   62: ixor
    //   63: goto -> 1405
    //   66: iand
    //   67: goto -> 594
    //   70: ixor
    //   71: goto -> 322
    //   74: ldc_w 31420402
    //   77: goto -> 615
    //   80: dup
    //   81: goto -> 632
    //   84: ishr
    //   85: swap
    //   86: iconst_2
    //   87: goto -> 1005
    //   90: sipush #195
    //   93: goto -> 1253
    //   96: ldc_w -1032976937
    //   99: ior
    //   100: goto -> 176
    //   103: iand
    //   104: goto -> 454
    //   107: isub
    //   108: goto -> 279
    //   111: lookupswitch default -> 1232, 198047670 -> 1272, 1095110423 -> 28, 1259374730 -> 1178, 1441414540 -> 1201, 1939890828 -> 1272
    //   160: iconst_0
    //   161: goto -> 1386
    //   164: ixor
    //   165: goto -> 242
    //   168: isub
    //   169: goto -> 1316
    //   172: i2c
    //   173: goto -> 817
    //   176: ixor
    //   177: goto -> 257
    //   180: iand
    //   181: goto -> 353
    //   184: isub
    //   185: goto -> 1340
    //   188: ixor
    //   189: goto -> 443
    //   192: ldc_w 600752196
    //   195: goto -> 992
    //   198: ldc_w 335411125
    //   201: goto -> 462
    //   204: ishl
    //   205: goto -> 43
    //   208: ldc_w 1319082792
    //   211: goto -> 1031
    //   214: pop
    //   215: goto -> 619
    //   218: ldc_w 1977340937
    //   221: goto -> 70
    //   224: iand
    //   225: bipush #16
    //   227: goto -> 1168
    //   230: isub
    //   231: goto -> 1374
    //   234: ior
    //   235: goto -> 1016
    //   238: iand
    //   239: goto -> 1243
    //   242: swap
    //   243: aastore
    //   244: goto -> 1261
    //   247: ixor
    //   248: goto -> 763
    //   251: if_icmpge -> 968
    //   254: goto -> 385
    //   257: iconst_0
    //   258: goto -> 372
    //   261: ixor
    //   262: goto -> 529
    //   265: ldc_w -2116598998
    //   268: goto -> 289
    //   271: getstatic jx.zse : [Ljava/lang/invoke/MethodHandle;
    //   274: iload #10
    //   276: goto -> 654
    //   279: ldc_w 1053160615
    //   282: goto -> 328
    //   285: isub
    //   286: goto -> 208
    //   289: ldc_w 1934238172
    //   292: isub
    //   293: goto -> 950
    //   296: ixor
    //   297: goto -> 1247
    //   300: goto -> 506
    //   303: ixor
    //   304: goto -> 1214
    //   307: ishr
    //   308: swap
    //   309: bipush #14
    //   311: goto -> 845
    //   314: iadd
    //   315: goto -> 884
    //   318: isub
    //   319: goto -> 874
    //   322: ldc_w 629645886
    //   325: goto -> 314
    //   328: isub
    //   329: goto -> 1321
    //   332: iadd
    //   333: goto -> 1010
    //   336: ldc_w 233434051
    //   339: goto -> 1149
    //   342: ldc_w 2007857310
    //   345: goto -> 16
    //   348: ishl
    //   349: ior
    //   350: goto -> 1226
    //   353: swap
    //   354: dup
    //   355: invokevirtual length : ()I
    //   358: swap
    //   359: dup_x2
    //   360: pop
    //   361: goto -> 833
    //   364: iadd
    //   365: goto -> 300
    //   368: ishl
    //   369: goto -> 234
    //   372: ior
    //   373: goto -> 757
    //   376: ixor
    //   377: goto -> 506
    //   380: ishl
    //   381: ior
    //   382: goto -> 827
    //   385: pop
    //   386: goto -> 1142
    //   389: isub
    //   390: goto -> 500
    //   393: dup
    //   394: goto -> 880
    //   397: aload_3
    //   398: iconst_0
    //   399: aaload
    //   400: checkcast java/lang/Integer
    //   403: invokevirtual intValue : ()I
    //   406: istore #4
    //   408: aload_3
    //   409: iconst_1
    //   410: aaload
    //   411: checkcast java/lang/String
    //   414: new java/lang/StringBuilder
    //   417: dup
    //   418: dup2_x1
    //   419: pop2
    //   420: invokespecial <init> : (Ljava/lang/String;)V
    //   423: ldc_w -2139471753
    //   426: goto -> 393
    //   429: ixor
    //   430: goto -> 111
    //   433: ior
    //   434: goto -> 849
    //   437: sipush #181
    //   440: goto -> 476
    //   443: ldc_w 708409008
    //   446: goto -> 660
    //   449: ishl
    //   450: ior
    //   451: goto -> 603
    //   454: iconst_4
    //   455: goto -> 688
    //   458: isub
    //   459: goto -> 808
    //   462: iadd
    //   463: goto -> 701
    //   466: ldc_w 65520
    //   469: goto -> 103
    //   472: dup
    //   473: goto -> 1085
    //   476: ixor
    //   477: goto -> 988
    //   480: ixor
    //   481: goto -> 364
    //   484: ldc_w 1726599401
    //   487: goto -> 188
    //   490: ldc_w 1245555935
    //   493: goto -> 389
    //   496: dup
    //   497: goto -> 1125
    //   500: ldc_w 467438739
    //   503: goto -> 579
    //   506: swap
    //   507: dup
    //   508: invokevirtual length : ()I
    //   511: swap
    //   512: dup_x2
    //   513: pop
    //   514: goto -> 684
    //   517: ldc_w 452877377
    //   520: goto -> 1401
    //   523: sipush #190
    //   526: goto -> 184
    //   529: bipush #74
    //   531: goto -> 1174
    //   534: iand
    //   535: bipush #14
    //   537: goto -> 84
    //   540: ldc_w 34105647
    //   543: goto -> 429
    //   546: ishr
    //   547: swap
    //   548: bipush #6
    //   550: goto -> 204
    //   553: isub
    //   554: goto -> 1103
    //   557: dup2_x2
    //   558: pop2
    //   559: dup2_x2
    //   560: dup2_x1
    //   561: pop2
    //   562: invokevirtual setCharAt : (IC)V
    //   565: goto -> 599
    //   568: ishr
    //   569: swap
    //   570: bipush #15
    //   572: goto -> 1039
    //   575: ior
    //   576: goto -> 1327
    //   579: ixor
    //   580: goto -> 517
    //   583: sipush #183
    //   586: ixor
    //   587: goto -> 1346
    //   590: pop
    //   591: goto -> 336
    //   594: bipush #10
    //   596: goto -> 546
    //   599: pop
    //   600: goto -> 265
    //   603: bipush #11
    //   605: isub
    //   606: goto -> 1305
    //   609: ldc_w 467438739
    //   612: goto -> 1351
    //   615: ixor
    //   616: goto -> 785
    //   619: dup2
    //   620: invokevirtual charAt : (I)C
    //   623: goto -> 1195
    //   626: ldc_w 1374893266
    //   629: goto -> 777
    //   632: ldc_w 57344
    //   635: goto -> 1257
    //   638: pop
    //   639: goto -> 9
    //   642: dup
    //   643: dup2_x2
    //   644: pop2
    //   645: dup2_x2
    //   646: dup2_x1
    //   647: pop2
    //   648: invokevirtual setCharAt : (IC)V
    //   651: goto -> 890
    //   654: ldc_w 2012321016
    //   657: goto -> 107
    //   660: isub
    //   661: goto -> 74
    //   664: ixor
    //   665: goto -> 540
    //   668: dup
    //   669: getstatic jx.zse : [Ljava/lang/invoke/MethodHandle;
    //   672: swap
    //   673: iload #10
    //   675: goto -> 3
    //   678: ldc_w -211230271
    //   681: goto -> 480
    //   684: dup2
    //   685: goto -> 868
    //   688: ishr
    //   689: swap
    //   690: bipush #12
    //   692: goto -> 1291
    //   695: ldc_w 734109895
    //   698: goto -> 332
    //   701: ldc_w 150615824
    //   704: goto -> 285
    //   707: bipush #16
    //   709: goto -> 1380
    //   712: bipush #14
    //   714: ishr
    //   715: goto -> 894
    //   718: pop2
    //   719: invokevirtual toString : ()Ljava/lang/String;
    //   722: ldc jx
    //   724: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   727: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   730: astore #6
    //   732: aload_3
    //   733: iconst_3
    //   734: aaload
    //   735: checkcast java/lang/String
    //   738: new java/lang/StringBuilder
    //   741: dup
    //   742: dup2_x1
    //   743: pop2
    //   744: invokespecial <init> : (Ljava/lang/String;)V
    //   747: ldc_w -1343759169
    //   750: goto -> 1368
    //   753: i2c
    //   754: goto -> 1109
    //   757: ldc_w -1541202812
    //   760: goto -> 769
    //   763: ldc_w 330054578
    //   766: goto -> 553
    //   769: iand
    //   770: goto -> 1390
    //   773: ior
    //   774: goto -> 942
    //   777: ishr
    //   778: goto -> 998
    //   781: ior
    //   782: goto -> 753
    //   785: ldc_w 330054578
    //   788: goto -> 837
    //   791: ldc_w 600752197
    //   794: goto -> 62
    //   797: isub
    //   798: goto -> 198
    //   801: ishr
    //   802: swap
    //   803: bipush #7
    //   805: goto -> 348
    //   808: ldc_w 31420402
    //   811: goto -> 247
    //   814: goto -> 901
    //   817: dup
    //   818: goto -> 557
    //   821: ldc_w 65534
    //   824: goto -> 238
    //   827: bipush #108
    //   829: isub
    //   830: goto -> 955
    //   833: dup2
    //   834: goto -> 1043
    //   837: isub
    //   838: goto -> 490
    //   841: isub
    //   842: goto -> 609
    //   845: ishl
    //   846: goto -> 781
    //   849: ldc_w -1035156152
    //   852: goto -> 180
    //   855: sipush #189
    //   858: ixor
    //   859: goto -> 1157
    //   862: ldc_w 423099990
    //   865: goto -> 164
    //   868: if_icmpge -> 1058
    //   871: goto -> 214
    //   874: sipush #135
    //   877: goto -> 296
    //   880: iushr
    //   881: goto -> 1355
    //   884: ldc_w 1368234703
    //   887: goto -> 664
    //   890: pop
    //   891: goto -> 192
    //   894: swap
    //   895: iconst_2
    //   896: ishl
    //   897: ior
    //   898: goto -> 583
    //   901: aload_3
    //   902: iconst_4
    //   903: aaload
    //   904: checkcast java/lang/Integer
    //   907: invokevirtual intValue : ()I
    //   910: istore #10
    //   912: goto -> 271
    //   915: sipush #132
    //   918: goto -> 1121
    //   921: iand
    //   922: bipush #12
    //   924: goto -> 1220
    //   927: ldc_w -1591734639
    //   930: iand
    //   931: goto -> 1268
    //   934: aaload
    //   935: goto -> 1361
    //   938: ior
    //   939: goto -> 1312
    //   942: dup
    //   943: goto -> 1049
    //   946: pop
    //   947: goto -> 397
    //   950: iconst_1
    //   951: ior
    //   952: goto -> 927
    //   955: dup
    //   956: ldc_w 61440
    //   959: goto -> 921
    //   962: bipush #19
    //   964: iadd
    //   965: goto -> 1132
    //   968: pop2
    //   969: invokevirtual toString : ()Ljava/lang/String;
    //   972: iconst_0
    //   973: ldc jx
    //   975: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   978: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   981: astore #7
    //   983: iload #4
    //   985: goto -> 342
    //   988: dup
    //   989: goto -> 821
    //   992: dup
    //   993: swap
    //   994: ior
    //   995: goto -> 791
    //   998: iconst_0
    //   999: goto -> 433
    //   1002: goto -> 353
    //   1005: ishl
    //   1006: ior
    //   1007: goto -> 172
    //   1010: ldc_w 1182153252
    //   1013: goto -> 797
    //   1016: bipush #18
    //   1018: goto -> 1027
    //   1021: ldc_w 423099990
    //   1024: goto -> 1164
    //   1027: ixor
    //   1028: goto -> 24
    //   1031: iadd
    //   1032: goto -> 218
    //   1035: isub
    //   1036: goto -> 484
    //   1039: ishl
    //   1040: goto -> 938
    //   1043: if_icmpge -> 718
    //   1046: goto -> 638
    //   1049: ldc_w 65532
    //   1052: goto -> 1099
    //   1055: goto -> 1390
    //   1058: pop2
    //   1059: invokevirtual toString : ()Ljava/lang/String;
    //   1062: astore #5
    //   1064: aload_3
    //   1065: iconst_2
    //   1066: aaload
    //   1067: checkcast java/lang/String
    //   1070: new java/lang/StringBuilder
    //   1073: dup
    //   1074: dup2_x1
    //   1075: pop2
    //   1076: invokespecial <init> : (Ljava/lang/String;)V
    //   1079: ldc_w 1217142435
    //   1082: goto -> 626
    //   1085: ldc_w 64512
    //   1088: goto -> 66
    //   1091: iadd
    //   1092: goto -> 1021
    //   1095: ishl
    //   1096: goto -> 575
    //   1099: iand
    //   1100: goto -> 20
    //   1103: ldc_w 1245555935
    //   1106: goto -> 841
    //   1109: dup
    //   1110: dup2_x2
    //   1111: pop2
    //   1112: dup2_x2
    //   1113: dup2_x1
    //   1114: pop2
    //   1115: invokevirtual setCharAt : (IC)V
    //   1118: goto -> 590
    //   1121: isub
    //   1122: goto -> 80
    //   1125: ldc_w 49152
    //   1128: iand
    //   1129: goto -> 712
    //   1132: sipush #147
    //   1135: goto -> 318
    //   1138: isub
    //   1139: goto -> 472
    //   1142: dup2
    //   1143: invokevirtual charAt : (I)C
    //   1146: goto -> 962
    //   1149: ldc_w -1689842175
    //   1152: swap
    //   1153: ishr
    //   1154: goto -> 678
    //   1157: dup
    //   1158: ldc_w 49152
    //   1161: goto -> 534
    //   1164: ixor
    //   1165: goto -> 934
    //   1168: ishr
    //   1169: swap
    //   1170: iconst_0
    //   1171: goto -> 380
    //   1174: iadd
    //   1175: goto -> 915
    //   1178: aload_0
    //   1179: aload #7
    //   1181: aload #6
    //   1183: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1186: goto -> 668
    //   1189: iand
    //   1190: bipush #9
    //   1192: goto -> 801
    //   1195: bipush #95
    //   1197: iadd
    //   1198: goto -> 52
    //   1201: aload_0
    //   1202: aload #7
    //   1204: aload #5
    //   1206: aload #6
    //   1208: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1211: goto -> 668
    //   1214: ldc_w 708409008
    //   1217: goto -> 458
    //   1220: ishr
    //   1221: swap
    //   1222: iconst_4
    //   1223: goto -> 449
    //   1226: bipush #51
    //   1228: iadd
    //   1229: goto -> 855
    //   1232: new java/lang/UnsupportedOperationException
    //   1235: dup
    //   1236: ldc_w 'Unsupported handle type!'
    //   1239: invokespecial <init> : (Ljava/lang/String;)V
    //   1242: athrow
    //   1243: iconst_1
    //   1244: goto -> 568
    //   1247: sipush #248
    //   1250: goto -> 1336
    //   1253: ixor
    //   1254: goto -> 437
    //   1257: iand
    //   1258: goto -> 47
    //   1261: aload_2
    //   1262: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1265: goto -> 1295
    //   1268: iadd
    //   1269: goto -> 1002
    //   1272: aload_0
    //   1273: aload #7
    //   1275: aload #5
    //   1277: aload #6
    //   1279: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1282: goto -> 668
    //   1285: ldc_w 452877377
    //   1288: goto -> 1091
    //   1291: ishl
    //   1292: goto -> 773
    //   1295: astore_0
    //   1296: new java/lang/invoke/MutableCallSite
    //   1299: dup
    //   1300: aload_0
    //   1301: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1304: areturn
    //   1305: dup
    //   1306: ldc_w 65024
    //   1309: goto -> 1189
    //   1312: i2c
    //   1313: goto -> 642
    //   1316: bipush #103
    //   1318: goto -> 261
    //   1321: ldc_w 1726599401
    //   1324: goto -> 303
    //   1327: bipush #21
    //   1329: goto -> 168
    //   1332: dup2
    //   1333: goto -> 251
    //   1336: isub
    //   1337: goto -> 523
    //   1340: sipush #175
    //   1343: goto -> 1138
    //   1346: dup
    //   1347: iconst_0
    //   1348: goto -> 224
    //   1351: ixor
    //   1352: goto -> 1285
    //   1355: sipush #256
    //   1358: goto -> 376
    //   1361: dup
    //   1362: ifnonnull -> 668
    //   1365: goto -> 946
    //   1368: ldc_w 637877876
    //   1371: goto -> 96
    //   1374: ldc_w 1053160615
    //   1377: goto -> 1035
    //   1380: ishr
    //   1381: swap
    //   1382: iconst_0
    //   1383: goto -> 1095
    //   1386: iand
    //   1387: goto -> 707
    //   1390: swap
    //   1391: dup
    //   1392: invokevirtual length : ()I
    //   1395: swap
    //   1396: dup_x2
    //   1397: pop
    //   1398: goto -> 1332
    //   1401: iadd
    //   1402: goto -> 862
    //   1405: iadd
    //   1406: goto -> 1055
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 538
    //   3: ldc_w 505361645
    //   6: goto -> 604
    //   9: iadd
    //   10: goto -> 282
    //   13: dup
    //   14: getstatic jx.zse : [Ljava/lang/invoke/MethodHandle;
    //   17: swap
    //   18: iload #10
    //   20: goto -> 71
    //   23: dup2
    //   24: goto -> 1336
    //   27: new java/lang/UnsupportedOperationException
    //   30: dup
    //   31: ldc_w 'Unsupported handle type!'
    //   34: invokespecial <init> : (Ljava/lang/String;)V
    //   37: athrow
    //   38: dup
    //   39: ldc_w 65024
    //   42: goto -> 932
    //   45: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   48: goto -> 689
    //   51: sipush #167
    //   54: ixor
    //   55: goto -> 1278
    //   58: isub
    //   59: goto -> 268
    //   62: iand
    //   63: iconst_4
    //   64: goto -> 869
    //   67: ixor
    //   68: goto -> 481
    //   71: ldc_w 94744591
    //   74: goto -> 1199
    //   77: iadd
    //   78: goto -> 969
    //   81: bipush #86
    //   83: goto -> 997
    //   86: ldc_w 1430387121
    //   89: ixor
    //   90: goto -> 1033
    //   93: iand
    //   94: bipush #9
    //   96: goto -> 109
    //   99: ldc_w 1339195522
    //   102: goto -> 1293
    //   105: iand
    //   106: goto -> 334
    //   109: ishr
    //   110: swap
    //   111: bipush #7
    //   113: goto -> 116
    //   116: ishl
    //   117: ior
    //   118: goto -> 251
    //   121: swap
    //   122: bipush #15
    //   124: ishl
    //   125: ior
    //   126: goto -> 1157
    //   129: ixor
    //   130: goto -> 81
    //   133: dup2
    //   134: invokevirtual charAt : (I)C
    //   137: goto -> 140
    //   140: bipush #91
    //   142: isub
    //   143: goto -> 1016
    //   146: dup2
    //   147: invokevirtual charAt : (I)C
    //   150: goto -> 1047
    //   153: iand
    //   154: iconst_2
    //   155: goto -> 1051
    //   158: dup
    //   159: ldc_w 64512
    //   162: goto -> 401
    //   165: bipush #60
    //   167: iadd
    //   168: goto -> 397
    //   171: nop
    //   172: nop
    //   173: nop
    //   174: nop
    //   175: nop
    //   176: athrow
    //   177: goto -> 805
    //   180: ldc_w 919100300
    //   183: goto -> 1067
    //   186: ldc_w 255801546
    //   189: goto -> 58
    //   192: ior
    //   193: goto -> 919
    //   196: getstatic jx.zse : [Ljava/lang/invoke/MethodHandle;
    //   199: iload #10
    //   201: goto -> 541
    //   204: iadd
    //   205: goto -> 524
    //   208: goto -> 1164
    //   211: isub
    //   212: goto -> 1235
    //   215: pop2
    //   216: invokevirtual toString : ()Ljava/lang/String;
    //   219: ldc jx
    //   221: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   224: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   227: invokevirtual returnType : ()Ljava/lang/Class;
    //   230: astore #7
    //   232: aload_0
    //   233: aload #6
    //   235: aload #5
    //   237: aload #7
    //   239: iload #4
    //   241: goto -> 697
    //   244: ixor
    //   245: goto -> 1090
    //   248: goto -> 334
    //   251: dup
    //   252: iconst_0
    //   253: goto -> 532
    //   256: pop
    //   257: goto -> 133
    //   260: isub
    //   261: goto -> 465
    //   264: pop
    //   265: goto -> 177
    //   268: ldc_w 104593844
    //   271: goto -> 1001
    //   274: iadd
    //   275: goto -> 837
    //   278: iadd
    //   279: goto -> 1317
    //   282: ldc_w 1250819553
    //   285: goto -> 848
    //   288: dup
    //   289: ldc_w 63488
    //   292: goto -> 945
    //   295: isub
    //   296: goto -> 501
    //   299: isub
    //   300: goto -> 895
    //   303: pop
    //   304: goto -> 146
    //   307: ishl
    //   308: ior
    //   309: goto -> 1268
    //   312: ishl
    //   313: ior
    //   314: goto -> 1104
    //   317: iconst_0
    //   318: istore #11
    //   320: aload_3
    //   321: iconst_4
    //   322: aaload
    //   323: checkcast java/lang/Integer
    //   326: invokevirtual intValue : ()I
    //   329: istore #10
    //   331: goto -> 196
    //   334: swap
    //   335: dup
    //   336: invokevirtual length : ()I
    //   339: swap
    //   340: dup_x2
    //   341: pop
    //   342: goto -> 840
    //   345: ldc_w 1888302814
    //   348: goto -> 1096
    //   351: dup
    //   352: dup2_x2
    //   353: pop2
    //   354: dup2_x2
    //   355: dup2_x1
    //   356: pop2
    //   357: invokevirtual setCharAt : (IC)V
    //   360: goto -> 1186
    //   363: iadd
    //   364: goto -> 248
    //   367: ldc_w 65534
    //   370: iand
    //   371: goto -> 384
    //   374: ior
    //   375: goto -> 1148
    //   378: sipush #155
    //   381: goto -> 1063
    //   384: iconst_1
    //   385: ishr
    //   386: goto -> 121
    //   389: ixor
    //   390: goto -> 778
    //   393: ior
    //   394: goto -> 378
    //   397: i2c
    //   398: goto -> 477
    //   401: iand
    //   402: bipush #10
    //   404: goto -> 1071
    //   407: dup
    //   408: ldc_w 65024
    //   411: goto -> 93
    //   414: ldc_w 919100300
    //   417: goto -> 660
    //   420: ishl
    //   421: ior
    //   422: goto -> 288
    //   425: iadd
    //   426: goto -> 471
    //   429: ixor
    //   430: goto -> 669
    //   433: ldc_w 374559423
    //   436: goto -> 9
    //   439: bipush #55
    //   441: goto -> 1135
    //   444: ldc_w -536344251
    //   447: iand
    //   448: goto -> 274
    //   451: dup
    //   452: goto -> 721
    //   455: bipush #84
    //   457: iadd
    //   458: goto -> 407
    //   461: ishl
    //   462: goto -> 393
    //   465: ldc_w -1469131631
    //   468: goto -> 389
    //   471: ldc_w 601265785
    //   474: goto -> 77
    //   477: dup
    //   478: goto -> 703
    //   481: ldc_w 167511244
    //   484: goto -> 211
    //   487: sipush #130
    //   490: iadd
    //   491: goto -> 165
    //   494: ishr
    //   495: swap
    //   496: bipush #15
    //   498: goto -> 759
    //   501: ldc_w 1230089079
    //   504: goto -> 614
    //   507: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   510: goto -> 689
    //   513: i2c
    //   514: goto -> 351
    //   517: dup2
    //   518: invokevirtual charAt : (I)C
    //   521: goto -> 731
    //   524: iconst_0
    //   525: goto -> 192
    //   528: pop
    //   529: goto -> 907
    //   532: iand
    //   533: bipush #16
    //   535: goto -> 951
    //   538: goto -> 317
    //   541: ldc_w 94744591
    //   544: goto -> 244
    //   547: pop2
    //   548: invokevirtual toString : ()Ljava/lang/String;
    //   551: iconst_0
    //   552: ldc jx
    //   554: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   557: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   560: astore #6
    //   562: aload_3
    //   563: iconst_3
    //   564: aaload
    //   565: checkcast java/lang/String
    //   568: new java/lang/StringBuilder
    //   571: dup
    //   572: dup2_x1
    //   573: pop2
    //   574: invokespecial <init> : (Ljava/lang/String;)V
    //   577: ldc_w 391177708
    //   580: goto -> 1010
    //   583: iushr
    //   584: goto -> 1022
    //   587: bipush #43
    //   589: goto -> 793
    //   592: iadd
    //   593: goto -> 1058
    //   596: ixor
    //   597: goto -> 433
    //   600: ixor
    //   601: goto -> 1124
    //   604: ixor
    //   605: goto -> 852
    //   608: ldc_w 2059683230
    //   611: goto -> 1285
    //   614: iadd
    //   615: goto -> 99
    //   618: lookupswitch default -> 27, 106677294 -> 45, 251580385 -> 507, 449637475 -> 675, 1800252600 -> 1297
    //   660: iadd
    //   661: goto -> 1171
    //   664: ishl
    //   665: ior
    //   666: goto -> 938
    //   669: ldc_w 374559423
    //   672: goto -> 278
    //   675: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   678: goto -> 689
    //   681: iand
    //   682: goto -> 864
    //   685: aaload
    //   686: goto -> 1329
    //   689: iload #11
    //   691: ifeq -> 13
    //   694: goto -> 208
    //   697: ldc_w 1943677913
    //   700: goto -> 425
    //   703: dup2_x2
    //   704: pop2
    //   705: dup2_x2
    //   706: dup2_x1
    //   707: pop2
    //   708: invokevirtual setCharAt : (IC)V
    //   711: goto -> 528
    //   714: dup
    //   715: ldc_w 65532
    //   718: goto -> 153
    //   721: iconst_0
    //   722: goto -> 681
    //   725: ldc_w 1469982399
    //   728: goto -> 429
    //   731: bipush #89
    //   733: ixor
    //   734: goto -> 38
    //   737: sipush #192
    //   740: goto -> 988
    //   743: ldc_w 1888302814
    //   746: goto -> 67
    //   749: ixor
    //   750: goto -> 618
    //   753: ldc_w 1552672177
    //   756: goto -> 1040
    //   759: ishl
    //   760: ior
    //   761: goto -> 51
    //   764: i2c
    //   765: goto -> 957
    //   768: ldc_w 1970189144
    //   771: goto -> 789
    //   774: pop
    //   775: goto -> 517
    //   778: iadd
    //   779: goto -> 1154
    //   782: ishr
    //   783: swap
    //   784: bipush #11
    //   786: goto -> 312
    //   789: iadd
    //   790: goto -> 1139
    //   793: iadd
    //   794: goto -> 439
    //   797: isub
    //   798: goto -> 180
    //   801: iand
    //   802: goto -> 1247
    //   805: aload_3
    //   806: iconst_0
    //   807: aaload
    //   808: checkcast java/lang/Integer
    //   811: invokevirtual intValue : ()I
    //   814: istore #4
    //   816: aload_3
    //   817: iconst_1
    //   818: aaload
    //   819: checkcast java/lang/String
    //   822: new java/lang/StringBuilder
    //   825: dup
    //   826: dup2_x1
    //   827: pop2
    //   828: invokespecial <init> : (Ljava/lang/String;)V
    //   831: ldc_w 1596752051
    //   834: goto -> 889
    //   837: goto -> 1124
    //   840: dup2
    //   841: goto -> 1323
    //   844: iadd
    //   845: goto -> 685
    //   848: isub
    //   849: goto -> 1118
    //   852: ldc_w 1737273124
    //   855: goto -> 885
    //   858: if_icmpge -> 1208
    //   861: goto -> 256
    //   864: bipush #16
    //   866: goto -> 982
    //   869: ishr
    //   870: swap
    //   871: bipush #12
    //   873: goto -> 664
    //   876: dup
    //   877: goto -> 583
    //   880: iconst_1
    //   881: ior
    //   882: goto -> 444
    //   885: ixor
    //   886: goto -> 186
    //   889: ldc_w -1010515992
    //   892: goto -> 204
    //   895: ldc_w 1328135631
    //   898: goto -> 797
    //   901: ldc_w 1733108069
    //   904: goto -> 749
    //   907: ldc_w -2060677150
    //   910: goto -> 86
    //   913: bipush #107
    //   915: isub
    //   916: goto -> 487
    //   919: ldc_w 1074407744
    //   922: goto -> 801
    //   925: sipush #205
    //   928: iadd
    //   929: goto -> 455
    //   932: iand
    //   933: bipush #9
    //   935: goto -> 975
    //   938: dup
    //   939: ldc_w 65534
    //   942: goto -> 1028
    //   945: iand
    //   946: bipush #11
    //   948: goto -> 1262
    //   951: ishr
    //   952: swap
    //   953: iconst_0
    //   954: goto -> 1203
    //   957: dup
    //   958: dup2_x2
    //   959: pop2
    //   960: dup2_x2
    //   961: dup2_x1
    //   962: pop2
    //   963: invokevirtual setCharAt : (IC)V
    //   966: goto -> 1313
    //   969: ldc_w 476263143
    //   972: goto -> 295
    //   975: ishr
    //   976: swap
    //   977: bipush #7
    //   979: goto -> 992
    //   982: ishr
    //   983: swap
    //   984: iconst_0
    //   985: goto -> 461
    //   988: ixor
    //   989: goto -> 451
    //   992: ishl
    //   993: ior
    //   994: goto -> 925
    //   997: iadd
    //   998: goto -> 587
    //   1001: ixor
    //   1002: goto -> 901
    //   1005: bipush #60
    //   1007: goto -> 592
    //   1010: ldc_w -2082488966
    //   1013: goto -> 1190
    //   1016: sipush #186
    //   1019: goto -> 1258
    //   1022: ldc_w 117477993
    //   1025: goto -> 600
    //   1028: iand
    //   1029: iconst_1
    //   1030: goto -> 494
    //   1033: ldc_w -798132654
    //   1036: ixor
    //   1037: goto -> 363
    //   1040: ldc_w -1697460042
    //   1043: iand
    //   1044: goto -> 880
    //   1047: dup
    //   1048: goto -> 367
    //   1051: ishr
    //   1052: swap
    //   1053: bipush #14
    //   1055: goto -> 420
    //   1058: bipush #25
    //   1060: goto -> 129
    //   1063: iadd
    //   1064: goto -> 1005
    //   1067: iadd
    //   1068: goto -> 725
    //   1071: ishr
    //   1072: swap
    //   1073: bipush #6
    //   1075: goto -> 1177
    //   1078: ldc_w -316683351
    //   1081: goto -> 1084
    //   1084: ldc_w 1152448281
    //   1087: goto -> 260
    //   1090: ldc_w 2059683230
    //   1093: goto -> 1100
    //   1096: ixor
    //   1097: goto -> 1241
    //   1100: iadd
    //   1101: goto -> 743
    //   1104: sipush #222
    //   1107: isub
    //   1108: goto -> 714
    //   1111: dup
    //   1112: ldc_w 65520
    //   1115: goto -> 62
    //   1118: ldc_w 1970189144
    //   1121: goto -> 844
    //   1124: swap
    //   1125: dup
    //   1126: invokevirtual length : ()I
    //   1129: swap
    //   1130: dup_x2
    //   1131: pop
    //   1132: goto -> 23
    //   1135: isub
    //   1136: goto -> 764
    //   1139: swap
    //   1140: aastore
    //   1141: goto -> 1164
    //   1144: isub
    //   1145: goto -> 414
    //   1148: ldc_w 76043916
    //   1151: goto -> 105
    //   1154: goto -> 1247
    //   1157: dup
    //   1158: ldc_w 65504
    //   1161: goto -> 1194
    //   1164: aload_2
    //   1165: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1168: goto -> 1303
    //   1171: ldc_w 1469982399
    //   1174: goto -> 596
    //   1177: ishl
    //   1178: ior
    //   1179: goto -> 913
    //   1182: dup2
    //   1183: goto -> 858
    //   1186: pop
    //   1187: goto -> 753
    //   1190: isub
    //   1191: goto -> 1274
    //   1194: iand
    //   1195: iconst_5
    //   1196: goto -> 782
    //   1199: ixor
    //   1200: goto -> 608
    //   1203: ishl
    //   1204: ior
    //   1205: goto -> 1111
    //   1208: pop2
    //   1209: invokevirtual toString : ()Ljava/lang/String;
    //   1212: astore #5
    //   1214: aload_3
    //   1215: iconst_2
    //   1216: aaload
    //   1217: checkcast java/lang/String
    //   1220: new java/lang/StringBuilder
    //   1223: dup
    //   1224: dup2_x1
    //   1225: pop2
    //   1226: invokespecial <init> : (Ljava/lang/String;)V
    //   1229: ldc_w -535671515
    //   1232: goto -> 876
    //   1235: ldc_w 1328135631
    //   1238: goto -> 1144
    //   1241: ldc_w 167511244
    //   1244: goto -> 299
    //   1247: swap
    //   1248: dup
    //   1249: invokevirtual length : ()I
    //   1252: swap
    //   1253: dup_x2
    //   1254: pop
    //   1255: goto -> 1182
    //   1258: ixor
    //   1259: goto -> 737
    //   1262: ishr
    //   1263: swap
    //   1264: iconst_5
    //   1265: goto -> 307
    //   1268: bipush #42
    //   1270: ixor
    //   1271: goto -> 158
    //   1274: iconst_0
    //   1275: goto -> 374
    //   1278: sipush #251
    //   1281: ixor
    //   1282: goto -> 513
    //   1285: iadd
    //   1286: goto -> 345
    //   1289: isub
    //   1290: goto -> 768
    //   1293: isub
    //   1294: goto -> 3
    //   1297: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1300: goto -> 689
    //   1303: astore_0
    //   1304: new java/lang/invoke/MutableCallSite
    //   1307: dup
    //   1308: aload_0
    //   1309: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1312: areturn
    //   1313: pop
    //   1314: goto -> 1078
    //   1317: ldc_w 1250819553
    //   1320: goto -> 1289
    //   1323: if_icmpge -> 215
    //   1326: goto -> 303
    //   1329: dup
    //   1330: ifnonnull -> 689
    //   1333: goto -> 264
    //   1336: if_icmpge -> 547
    //   1339: goto -> 774
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\jx.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */