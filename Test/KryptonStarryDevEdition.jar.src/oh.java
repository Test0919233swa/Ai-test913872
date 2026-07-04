import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class oh extends wj {
  public dc lo;
  
  public pw yc;
  
  public float um = 4.0F;
  
  public float lt = 2.0F;
  
  public boolean hw;
  
  public double fhb;
  
  public double rl;
  
  public static final MethodHandle[] jpa = new MethodHandle[(994128644 - 2112417257 | 0x70) & 0x2820877];
  
  public oh(mb parammb, qee paramqee, int paramInt) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: aload_1
    //   8: aload_2
    //   9: iload_3
    //   10: invokespecial <init> : (Lmb;Lqee;I)V
    //   13: aload_0
    //   14: bipush #60
    //   16: bipush #60
    //   18: bipush #65
    //   20: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   25: checkcast pw
    //   28: putfield yc : Lpw;
    //   31: aload_0
    //   32: ldc 4.0
    //   34: putfield um : F
    //   37: aload_0
    //   38: fconst_2
    //   39: putfield lt : F
    //   42: aload_0
    //   43: dconst_0
    //   44: putfield rl : D
    //   47: aload_0
    //   48: aload_2
    //   49: checkcast dc
    //   52: putfield lo : Ldc;
    //   55: return
  }
  
  public void vk(mv parammv, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: aload_0
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   18: aload_0
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   29: dsub
    //   30: aload_0
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   41: aload_0
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   52: dsub
    //   53: ddiv
    //   54: aload_0
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   60: i2d
    //   61: dmul
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   67: aload_0
    //   68: ldc2_w 0.5
    //   71: fload #4
    //   73: f2d
    //   74: dmul
    //   75: d2f
    //   76: aload_0
    //   77: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   82: aload_0
    //   83: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   88: <illegal opcode> JNT : (FDD)D
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   98: aload_0
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   104: aload_0
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   110: iadd
    //   111: aload_0
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   117: iadd
    //   118: bipush #25
    //   120: iadd
    //   121: istore #5
    //   123: aload_0
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   129: iconst_5
    //   130: iadd
    //   131: istore #6
    //   133: aload_0
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   139: bipush #10
    //   141: isub
    //   142: istore #7
    //   144: aload_1
    //   145: aload_0
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   151: iload #6
    //   153: i2d
    //   154: iload #5
    //   156: i2d
    //   157: iload #6
    //   159: iload #7
    //   161: iadd
    //   162: i2d
    //   163: iload #5
    //   165: i2f
    //   166: ldc 4.0
    //   168: fadd
    //   169: f2d
    //   170: ldc2_w 2.0
    //   173: ldc2_w 2.0
    //   176: ldc2_w 2.0
    //   179: ldc2_w 2.0
    //   182: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   187: aload_0
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   193: ldc2_w 2.5
    //   196: dcmpl
    //   197: ifle -> 260
    //   200: aload_1
    //   201: aload_0
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   207: iload #6
    //   209: i2d
    //   210: iload #5
    //   212: i2d
    //   213: iload #6
    //   215: i2d
    //   216: aload_0
    //   217: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   222: ldc2_w 5.0
    //   225: dsub
    //   226: dconst_0
    //   227: <illegal opcode> JNT : (DD)D
    //   232: dadd
    //   233: iload #5
    //   235: i2f
    //   236: ldc 4.0
    //   238: fadd
    //   239: f2d
    //   240: ldc2_w 2.0
    //   243: ldc2_w 2.0
    //   246: ldc2_w 2.0
    //   249: ldc2_w 2.0
    //   252: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   257: goto -> 260
    //   260: aload_0
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   266: astore #8
    //   268: aload_0
    //   269: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   274: aload_0
    //   275: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   280: iadd
    //   281: aload_0
    //   282: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   287: iadd
    //   288: bipush #9
    //   290: iadd
    //   291: istore #9
    //   293: aload_1
    //   294: aload_0
    //   295: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   300: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   305: aload_0
    //   306: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   311: iconst_5
    //   312: iadd
    //   313: i2d
    //   314: iload #9
    //   316: i2d
    //   317: <illegal opcode> JNT : ()Lpw;
    //   322: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   327: pop2
    //   328: aload_1
    //   329: aload #8
    //   331: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   336: dstore #10
    //   338: aload_0
    //   339: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   344: aload_0
    //   345: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   350: iadd
    //   351: i2d
    //   352: dload #10
    //   354: dsub
    //   355: ldc2_w 5.0
    //   358: dsub
    //   359: d2i
    //   360: istore #12
    //   362: aload_1
    //   363: aload #8
    //   365: iload #12
    //   367: i2d
    //   368: iload #9
    //   370: i2d
    //   371: aload_0
    //   372: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   377: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   382: pop2
    //   383: return
  }
  
  public String ca() {
    // Byte code:
    //   0: goto -> 43
    //   3: ldc_w -1301522289
    //   6: ldc_w 2083052124
    //   9: dup_x1
    //   10: isub
    //   11: iand
    //   12: ldc_w -1050238904
    //   15: ior
    //   16: ldc_w -503384723
    //   19: iand
    //   20: istore #5
    //   22: goto -> 51
    //   25: ldc_w -511977833
    //   28: dup
    //   29: isub
    //   30: ldc_w -481281862
    //   33: ior
    //   34: ldc_w -343951170
    //   37: iand
    //   38: istore #5
    //   40: goto -> 51
    //   43: ldc_w 1663293335
    //   46: istore #5
    //   48: goto -> 996
    //   51: iload #5
    //   53: ldc_w 71905439
    //   56: iadd
    //   57: ldc_w 1605242076
    //   60: iadd
    //   61: ldc_w 1924393816
    //   64: isub
    //   65: ldc_w 78221868
    //   68: ixor
    //   69: ldc_w 122260754
    //   72: isub
    //   73: ldc_w 1350874953
    //   76: iadd
    //   77: lookupswitch default -> 428, -1709936061 -> 1077, -913959327 -> 463, -443702662 -> 1070, 427115304 -> 428, 524221054 -> 1149
    //   128: iload #5
    //   130: ldc_w 1465252465
    //   133: ixor
    //   134: ldc_w 1740900839
    //   137: ixor
    //   138: ldc_w 1843792834
    //   141: iadd
    //   142: ldc_w 106244688
    //   145: ixor
    //   146: ldc_w 295290809
    //   149: iadd
    //   150: ldc_w 1006362444
    //   153: ixor
    //   154: lookupswitch default -> 204, -1201178859 -> 1124, 640639085 -> 363, 736130275 -> 874, 867478530 -> 204, 1623668013 -> 971
    //   204: pop2
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   210: iconst_1
    //   211: anewarray java/lang/Object
    //   214: dup
    //   215: iconst_0
    //   216: dload_1
    //   217: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   222: aastore
    //   223: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   228: areturn
    //   229: ldc_w 1798579400
    //   232: ldc_w -866829227
    //   235: iadd
    //   236: ldc_w -1913245841
    //   239: ixor
    //   240: istore #5
    //   242: goto -> 128
    //   245: swap
    //   246: ldc_w -1929144373
    //   249: ldc_w -409009752
    //   252: dup_x1
    //   253: iushr
    //   254: iand
    //   255: ldc_w 9240964
    //   258: ixor
    //   259: dup2
    //   260: if_icmpge -> 229
    //   263: pop
    //   264: dup2
    //   265: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   270: dup
    //   271: ldc_w 65528
    //   274: iand
    //   275: iconst_3
    //   276: ishr
    //   277: swap
    //   278: bipush #13
    //   280: ishl
    //   281: ior
    //   282: bipush #104
    //   284: ixor
    //   285: bipush #93
    //   287: iadd
    //   288: sipush #218
    //   291: isub
    //   292: bipush #90
    //   294: iadd
    //   295: i2c
    //   296: dup
    //   297: dup2_x2
    //   298: pop2
    //   299: dup2_x2
    //   300: dup2_x1
    //   301: pop2
    //   302: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   307: pop
    //   308: ldc_w -1334308855
    //   311: ldc_w -717437049
    //   314: dup
    //   315: ishr
    //   316: ixor
    //   317: ldc_w 1339189639
    //   320: ixor
    //   321: iadd
    //   322: swap
    //   323: goto -> 408
    //   326: ldc_w 827778836
    //   329: ldc_w 1332845757
    //   332: swap
    //   333: ixor
    //   334: ldc_w 13108548
    //   337: ior
    //   338: ldc_w 30969198
    //   341: iand
    //   342: istore #5
    //   344: goto -> 778
    //   347: ldc_w 1204505931
    //   350: ldc_w 476621634
    //   353: isub
    //   354: ldc_w -1195210262
    //   357: ixor
    //   358: istore #5
    //   360: goto -> 51
    //   363: pop2
    //   364: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   369: iconst_1
    //   370: anewarray java/lang/Object
    //   373: dup
    //   374: iconst_0
    //   375: dload_1
    //   376: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   381: aastore
    //   382: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   387: areturn
    //   388: ldc_w 964702340
    //   391: ldc_w -1850054018
    //   394: ixor
    //   395: ldc_w 383798408
    //   398: ior
    //   399: ldc_w 2011221437
    //   402: iand
    //   403: istore #5
    //   405: goto -> 128
    //   408: ldc_w 365249505
    //   411: ldc_w 1168630497
    //   414: isub
    //   415: ldc_w 59284707
    //   418: ior
    //   419: ldc_w 938130671
    //   422: iand
    //   423: istore #5
    //   425: goto -> 778
    //   428: dload_3
    //   429: ldc2_w 0.1
    //   432: dcmpl
    //   433: iflt -> 3
    //   436: ldc_w -95455380
    //   439: ldc_w -524146798
    //   442: ior
    //   443: iconst_0
    //   444: ior
    //   445: ldc_w 87064577
    //   448: iand
    //   449: ldc_w '◪⻪㇪曪'
    //   452: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   457: checkcast java/lang/StringBuilder
    //   460: goto -> 1110
    //   463: dload_3
    //   464: ldc2_w 0.001
    //   467: dcmpl
    //   468: iflt -> 953
    //   471: ldc_w 871186578
    //   474: ldc_w -825458369
    //   477: iand
    //   478: ldc_w 46923794
    //   481: ixor
    //   482: ldc_w '쀁怂῿翹'
    //   485: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   490: checkcast java/lang/StringBuilder
    //   493: goto -> 915
    //   496: swap
    //   497: ldc_w -1467171992
    //   500: dup
    //   501: iadd
    //   502: iconst_4
    //   503: ior
    //   504: ldc_w -1364850394
    //   507: iand
    //   508: dup2
    //   509: if_icmpge -> 388
    //   512: pop
    //   513: dup2
    //   514: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   519: sipush #203
    //   522: ixor
    //   523: bipush #33
    //   525: ixor
    //   526: dup
    //   527: ldc_w 65408
    //   530: iand
    //   531: bipush #7
    //   533: ishr
    //   534: swap
    //   535: bipush #9
    //   537: ishl
    //   538: ior
    //   539: dup
    //   540: ldc_w 65408
    //   543: iand
    //   544: bipush #7
    //   546: ishr
    //   547: swap
    //   548: bipush #9
    //   550: ishl
    //   551: ior
    //   552: dup
    //   553: ldc_w 64512
    //   556: iand
    //   557: bipush #10
    //   559: ishr
    //   560: swap
    //   561: bipush #6
    //   563: ishl
    //   564: ior
    //   565: i2c
    //   566: dup
    //   567: dup2_x2
    //   568: pop2
    //   569: dup2_x2
    //   570: dup2_x1
    //   571: pop2
    //   572: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   577: pop
    //   578: ldc_w 1489307568
    //   581: ldc_w 1605181387
    //   584: iadd
    //   585: iconst_1
    //   586: ior
    //   587: ldc_w 1199919105
    //   590: iand
    //   591: iadd
    //   592: swap
    //   593: goto -> 1110
    //   596: ldc_w -1664661289
    //   599: dup
    //   600: iushr
    //   601: ldc_w -1301576532
    //   604: ixor
    //   605: istore #5
    //   607: goto -> 128
    //   610: swap
    //   611: ldc_w 472778297
    //   614: dup
    //   615: isub
    //   616: iconst_4
    //   617: ixor
    //   618: dup2
    //   619: if_icmpge -> 856
    //   622: pop
    //   623: dup2
    //   624: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   629: sipush #245
    //   632: isub
    //   633: bipush #29
    //   635: iadd
    //   636: sipush #204
    //   639: ixor
    //   640: dup
    //   641: ldc_w 32768
    //   644: iand
    //   645: bipush #15
    //   647: ishr
    //   648: swap
    //   649: iconst_1
    //   650: ishl
    //   651: ior
    //   652: sipush #239
    //   655: ixor
    //   656: i2c
    //   657: dup
    //   658: dup2_x2
    //   659: pop2
    //   660: dup2_x2
    //   661: dup2_x1
    //   662: pop2
    //   663: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   668: pop
    //   669: ldc_w 1416257832
    //   672: ldc_w -1083769611
    //   675: iadd
    //   676: iconst_0
    //   677: ior
    //   678: ldc_w -2012602205
    //   681: iand
    //   682: iadd
    //   683: swap
    //   684: goto -> 326
    //   687: swap
    //   688: ldc_w -2075140277
    //   691: ldc_w -1501098899
    //   694: dup_x1
    //   695: imul
    //   696: imul
    //   697: iconst_4
    //   698: ior
    //   699: ldc_w 1342212148
    //   702: iand
    //   703: dup2
    //   704: if_icmpge -> 596
    //   707: pop
    //   708: dup2
    //   709: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   714: dup
    //   715: ldc_w 65472
    //   718: iand
    //   719: bipush #6
    //   721: ishr
    //   722: swap
    //   723: bipush #10
    //   725: ishl
    //   726: ior
    //   727: dup
    //   728: ldc_w 65408
    //   731: iand
    //   732: bipush #7
    //   734: ishr
    //   735: swap
    //   736: bipush #9
    //   738: ishl
    //   739: ior
    //   740: sipush #222
    //   743: iadd
    //   744: bipush #21
    //   746: isub
    //   747: sipush #242
    //   750: ixor
    //   751: i2c
    //   752: dup
    //   753: dup2_x2
    //   754: pop2
    //   755: dup2_x2
    //   756: dup2_x1
    //   757: pop2
    //   758: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   763: pop
    //   764: ldc_w -1698206524
    //   767: ldc_w -678214850
    //   770: iushr
    //   771: iconst_3
    //   772: ixor
    //   773: iadd
    //   774: swap
    //   775: goto -> 915
    //   778: iload #5
    //   780: ldc_w 1339746753
    //   783: ixor
    //   784: ldc_w 1237024252
    //   787: iadd
    //   788: ldc_w 455884814
    //   791: iadd
    //   792: ldc_w 1883062286
    //   795: ixor
    //   796: ldc_w 2106477952
    //   799: isub
    //   800: ldc_w 671519274
    //   803: ixor
    //   804: lookupswitch default -> 1182, -937030963 -> 1182, -754174426 -> 496, 461346696 -> 245, 1487459528 -> 687, 1849624339 -> 610
    //   856: ldc_w -567029961
    //   859: dup
    //   860: iand
    //   861: ldc_w 671621856
    //   864: ior
    //   865: ldc_w -1390664992
    //   868: iand
    //   869: istore #5
    //   871: goto -> 128
    //   874: pop2
    //   875: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   880: iconst_1
    //   881: anewarray java/lang/Object
    //   884: dup
    //   885: iconst_0
    //   886: dload_1
    //   887: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   892: aastore
    //   893: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   898: areturn
    //   899: ldc_w 225859945
    //   902: ldc_w -328206692
    //   905: ishl
    //   906: ldc_w 393281950
    //   909: ixor
    //   910: istore #5
    //   912: goto -> 778
    //   915: ldc_w -1822202720
    //   918: ldc_w -2020269471
    //   921: dup
    //   922: ishl
    //   923: ishl
    //   924: ldc_w 994929955
    //   927: ixor
    //   928: istore #5
    //   930: goto -> 778
    //   933: ldc_w -1759222082
    //   936: ldc_w -1146739824
    //   939: iadd
    //   940: ldc_w -1869214560
    //   943: ior
    //   944: ldc_w -88186959
    //   947: iand
    //   948: istore #5
    //   950: goto -> 128
    //   953: ldc_w -641166416
    //   956: dup
    //   957: ishr
    //   958: ldc_w 587270077
    //   961: ior
    //   962: ldc_w 1663936511
    //   965: iand
    //   966: istore #5
    //   968: goto -> 51
    //   971: pop2
    //   972: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   977: iconst_1
    //   978: anewarray java/lang/Object
    //   981: dup
    //   982: iconst_0
    //   983: dload_1
    //   984: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   989: aastore
    //   990: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   995: areturn
    //   996: aload_0
    //   997: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1002: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   1007: dstore_1
    //   1008: aload_0
    //   1009: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1014: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   1019: dstore_3
    //   1020: dload_3
    //   1021: dconst_1
    //   1022: dcmpl
    //   1023: iflt -> 25
    //   1026: ldc_w 760206058
    //   1029: dup
    //   1030: ishr
    //   1031: ldc_w 742388
    //   1034: ixor
    //   1035: ldc_w 'Āǈǘ܈'
    //   1038: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1043: checkcast java/lang/StringBuilder
    //   1046: goto -> 408
    //   1049: ldc_w -1200534250
    //   1052: dup
    //   1053: dup2
    //   1054: ior
    //   1055: ior
    //   1056: ishl
    //   1057: ldc_w -1481074612
    //   1060: ior
    //   1061: ldc_w -1346790306
    //   1064: iand
    //   1065: istore #5
    //   1067: goto -> 51
    //   1070: dload_1
    //   1071: <illegal opcode> JNT : (D)Ljava/lang/String;
    //   1076: areturn
    //   1077: dload_3
    //   1078: ldc2_w 1.0E-4
    //   1081: dcmpl
    //   1082: iflt -> 1049
    //   1085: ldc_w -153564903
    //   1088: ldc_w 1426474640
    //   1091: iushr
    //   1092: ldc_w 63192
    //   1095: ixor
    //   1096: ldc_w '䒢䗂䚂䳂'
    //   1099: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1104: checkcast java/lang/StringBuilder
    //   1107: goto -> 899
    //   1110: ldc_w -6310410
    //   1113: dup
    //   1114: ishr
    //   1115: ldc_w 328787271
    //   1118: ixor
    //   1119: istore #5
    //   1121: goto -> 778
    //   1124: pop2
    //   1125: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1130: iconst_1
    //   1131: anewarray java/lang/Object
    //   1134: dup
    //   1135: iconst_0
    //   1136: dload_1
    //   1137: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   1142: aastore
    //   1143: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   1148: areturn
    //   1149: dload_3
    //   1150: ldc2_w 0.01
    //   1153: dcmpl
    //   1154: iflt -> 347
    //   1157: ldc_w 836639860
    //   1160: ldc_w -1023027369
    //   1163: ixor
    //   1164: ldc_w -220476637
    //   1167: ixor
    //   1168: ldc_w 'Ɓ膄腺腠'
    //   1171: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1176: checkcast java/lang/StringBuilder
    //   1179: goto -> 326
    //   1182: swap
    //   1183: ldc_w -1564642392
    //   1186: ldc_w 773654312
    //   1189: iand
    //   1190: ldc_w 572326700
    //   1193: ixor
    //   1194: dup2
    //   1195: if_icmpge -> 933
    //   1198: pop
    //   1199: dup2
    //   1200: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1205: dup
    //   1206: ldc_w 65532
    //   1209: iand
    //   1210: iconst_2
    //   1211: ishr
    //   1212: swap
    //   1213: bipush #14
    //   1215: ishl
    //   1216: ior
    //   1217: dup
    //   1218: ldc_w 64512
    //   1221: iand
    //   1222: bipush #10
    //   1224: ishr
    //   1225: swap
    //   1226: bipush #6
    //   1228: ishl
    //   1229: ior
    //   1230: bipush #17
    //   1232: iadd
    //   1233: bipush #53
    //   1235: isub
    //   1236: dup
    //   1237: ldc_w 65024
    //   1240: iand
    //   1241: bipush #9
    //   1243: ishr
    //   1244: swap
    //   1245: bipush #7
    //   1247: ishl
    //   1248: ior
    //   1249: i2c
    //   1250: dup
    //   1251: dup2_x2
    //   1252: pop2
    //   1253: dup2_x2
    //   1254: dup2_x1
    //   1255: pop2
    //   1256: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1261: pop
    //   1262: ldc_w 872834878
    //   1265: ldc_w -1335883593
    //   1268: isub
    //   1269: ldc_w -2086248826
    //   1272: ixor
    //   1273: iadd
    //   1274: swap
    //   1275: goto -> 899
  }
  
  public void zb(double paramDouble) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: dload_1
    //   7: aload_0
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   13: iconst_5
    //   14: iadd
    //   15: i2d
    //   16: dsub
    //   17: dstore_3
    //   18: dload_3
    //   19: aload_0
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   25: bipush #10
    //   27: isub
    //   28: i2d
    //   29: ddiv
    //   30: dconst_0
    //   31: dconst_1
    //   32: <illegal opcode> JNT : (DDD)D
    //   37: dstore #5
    //   39: aload_0
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   45: dload #5
    //   47: aload_0
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   58: aload_0
    //   59: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   69: dsub
    //   70: dmul
    //   71: aload_0
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   77: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   82: dadd
    //   83: aload_0
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   89: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   94: <illegal opcode> JNT : (DD)D
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   104: return
  }
  
  public void yz(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 14
    //   6: aload_0
    //   7: aload_1
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   13: return
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   20: ifeq -> 6
    //   23: aload_0
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Lmb;
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   34: ifeq -> 6
    //   37: aload_1
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   43: sipush #259
    //   46: if_icmpne -> 6
    //   49: aload_0
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   55: aload_0
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   71: goto -> 6
  }
  
  public void yr(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 64
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   10: aload_1
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;DD)Z
    //   21: ifeq -> 55
    //   24: aload_1
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   30: ifne -> 55
    //   33: aload_0
    //   34: iconst_1
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   40: aload_0
    //   41: aload_1
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   52: goto -> 55
    //   55: aload_0
    //   56: aload_1
    //   57: iload_2
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   63: return
    //   64: goto -> 3
  }
  
  public void blk(class_11909 paramclass_11909) {
    // Byte code:
    //   0: goto -> 31
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   9: ifeq -> 34
    //   12: aload_1
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   18: ifne -> 34
    //   21: aload_0
    //   22: iconst_0
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   28: goto -> 34
    //   31: goto -> 3
    //   34: aload_0
    //   35: aload_1
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   41: return
  }
  
  public void oh(class_11909 paramclass_11909, double paramDouble1, double paramDouble2) {
    // Byte code:
    //   0: goto -> 14
    //   3: aload_0
    //   4: aload_1
    //   5: dload_2
    //   6: dload #4
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DD)V
    //   13: return
    //   14: goto -> 17
    //   17: aload_0
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   23: ifeq -> 3
    //   26: aload_0
    //   27: aload_1
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   38: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 144
    //   3: ldc_w 173294568
    //   6: goto -> 788
    //   9: ldc_w -2088701496
    //   12: goto -> 483
    //   15: pop
    //   16: goto -> 1135
    //   19: bipush #16
    //   21: ishr
    //   22: goto -> 1294
    //   25: bipush #27
    //   27: goto -> 57
    //   30: swap
    //   31: dup
    //   32: invokevirtual length : ()I
    //   35: swap
    //   36: dup_x2
    //   37: pop
    //   38: goto -> 350
    //   41: ldc_w 938676738
    //   44: goto -> 284
    //   47: pop
    //   48: goto -> 177
    //   51: ldc_w 1183780686
    //   54: goto -> 421
    //   57: isub
    //   58: goto -> 620
    //   61: ldc_w 1167488085
    //   64: goto -> 667
    //   67: ishr
    //   68: swap
    //   69: iconst_5
    //   70: goto -> 372
    //   73: ldc_w -1453222407
    //   76: ixor
    //   77: goto -> 974
    //   80: isub
    //   81: goto -> 154
    //   84: astore_0
    //   85: new java/lang/invoke/MutableCallSite
    //   88: dup
    //   89: aload_0
    //   90: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   93: areturn
    //   94: ldc_w 1167488085
    //   97: goto -> 924
    //   100: ldc_w 179630493
    //   103: goto -> 1004
    //   106: i2c
    //   107: goto -> 874
    //   110: ldc_w 1848661321
    //   113: goto -> 698
    //   116: dup
    //   117: goto -> 1344
    //   120: sipush #167
    //   123: iadd
    //   124: goto -> 675
    //   127: ldc_w -592618173
    //   130: goto -> 436
    //   133: ldc_w 1682114523
    //   136: goto -> 561
    //   139: bipush #26
    //   141: goto -> 1239
    //   144: goto -> 1330
    //   147: ishr
    //   148: swap
    //   149: bipush #11
    //   151: goto -> 1235
    //   154: dup
    //   155: goto -> 1190
    //   158: bipush #35
    //   160: goto -> 595
    //   163: dup
    //   164: goto -> 9
    //   167: isub
    //   168: goto -> 61
    //   171: if_icmpge -> 1142
    //   174: goto -> 15
    //   177: dup2
    //   178: invokevirtual charAt : (I)C
    //   181: goto -> 1131
    //   184: iushr
    //   185: goto -> 838
    //   188: ishl
    //   189: goto -> 828
    //   192: pop
    //   193: goto -> 224
    //   196: ldc_w 1206459454
    //   199: goto -> 616
    //   202: iadd
    //   203: goto -> 689
    //   206: ior
    //   207: goto -> 968
    //   210: dup
    //   211: goto -> 894
    //   214: ldc_w 65504
    //   217: goto -> 220
    //   220: iand
    //   221: goto -> 368
    //   224: aload_3
    //   225: iconst_0
    //   226: aaload
    //   227: checkcast java/lang/Integer
    //   230: invokevirtual intValue : ()I
    //   233: istore #4
    //   235: aload_3
    //   236: iconst_1
    //   237: aaload
    //   238: checkcast java/lang/String
    //   241: new java/lang/StringBuilder
    //   244: dup
    //   245: dup2_x1
    //   246: pop2
    //   247: invokespecial <init> : (Ljava/lang/String;)V
    //   250: ldc_w -1379092038
    //   253: goto -> 630
    //   256: bipush #12
    //   258: goto -> 864
    //   261: isub
    //   262: goto -> 624
    //   265: iand
    //   266: goto -> 30
    //   269: aload_0
    //   270: aload #7
    //   272: aload #5
    //   274: aload #6
    //   276: ldc oh
    //   278: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   281: goto -> 407
    //   284: isub
    //   285: goto -> 100
    //   288: pop
    //   289: goto -> 962
    //   292: bipush #7
    //   294: ishr
    //   295: goto -> 1018
    //   298: dup2
    //   299: if_icmpge -> 792
    //   302: goto -> 47
    //   305: ldc_w 1680525513
    //   308: goto -> 1350
    //   311: aload_0
    //   312: aload #7
    //   314: aload #6
    //   316: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   319: goto -> 407
    //   322: iadd
    //   323: goto -> 1015
    //   326: dup
    //   327: dup2_x2
    //   328: pop2
    //   329: dup2_x2
    //   330: dup2_x1
    //   331: pop2
    //   332: invokevirtual setCharAt : (IC)V
    //   335: goto -> 1310
    //   338: iand
    //   339: goto -> 1318
    //   342: isub
    //   343: goto -> 982
    //   346: isub
    //   347: goto -> 3
    //   350: dup2
    //   351: goto -> 171
    //   354: ixor
    //   355: goto -> 446
    //   358: ldc_w 2108523135
    //   361: goto -> 346
    //   364: ior
    //   365: goto -> 1098
    //   368: iconst_5
    //   369: goto -> 913
    //   372: ishl
    //   373: goto -> 572
    //   376: ixor
    //   377: goto -> 202
    //   380: ldc_w 1885887209
    //   383: goto -> 450
    //   386: ldc_w 2016018298
    //   389: goto -> 1026
    //   392: dup
    //   393: ldc_w 65535
    //   396: iand
    //   397: iconst_0
    //   398: ishr
    //   399: swap
    //   400: bipush #16
    //   402: ishl
    //   403: ior
    //   404: goto -> 1112
    //   407: dup
    //   408: getstatic oh.jpa : [Ljava/lang/invoke/MethodHandle;
    //   411: swap
    //   412: iload #10
    //   414: goto -> 589
    //   417: ixor
    //   418: goto -> 1108
    //   421: ixor
    //   422: goto -> 884
    //   425: ior
    //   426: goto -> 680
    //   429: dup
    //   430: ifnonnull -> 407
    //   433: goto -> 192
    //   436: ishr
    //   437: goto -> 784
    //   440: sipush #230
    //   443: goto -> 612
    //   446: i2c
    //   447: goto -> 326
    //   450: isub
    //   451: goto -> 462
    //   454: getstatic oh.jpa : [Ljava/lang/invoke/MethodHandle;
    //   457: iload #10
    //   459: goto -> 1300
    //   462: ldc_w 558458116
    //   465: goto -> 1127
    //   468: dup
    //   469: ldc_w 65534
    //   472: iand
    //   473: iconst_1
    //   474: ishr
    //   475: swap
    //   476: bipush #15
    //   478: ishl
    //   479: ior
    //   480: goto -> 642
    //   483: ishl
    //   484: goto -> 184
    //   487: pop
    //   488: goto -> 565
    //   491: ldc_w 586564238
    //   494: goto -> 1227
    //   497: pop2
    //   498: invokevirtual toString : ()Ljava/lang/String;
    //   501: ldc oh
    //   503: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   506: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   509: astore #6
    //   511: aload_3
    //   512: iconst_3
    //   513: aaload
    //   514: checkcast java/lang/String
    //   517: new java/lang/StringBuilder
    //   520: dup
    //   521: dup2_x1
    //   522: pop2
    //   523: invokespecial <init> : (Ljava/lang/String;)V
    //   526: ldc_w 1985354173
    //   529: goto -> 127
    //   532: isub
    //   533: goto -> 1249
    //   536: isub
    //   537: goto -> 386
    //   540: ixor
    //   541: goto -> 51
    //   544: ldc_w 1848661321
    //   547: goto -> 657
    //   550: dup2_x2
    //   551: pop2
    //   552: dup2_x2
    //   553: dup2_x1
    //   554: pop2
    //   555: invokevirtual setCharAt : (IC)V
    //   558: goto -> 870
    //   561: iadd
    //   562: goto -> 41
    //   565: dup2
    //   566: invokevirtual charAt : (I)C
    //   569: goto -> 1259
    //   572: ior
    //   573: goto -> 994
    //   576: dup
    //   577: iconst_0
    //   578: iand
    //   579: bipush #16
    //   581: ishr
    //   582: swap
    //   583: iconst_0
    //   584: ishl
    //   585: ior
    //   586: goto -> 844
    //   589: ldc_w 1725394343
    //   592: goto -> 1084
    //   595: iadd
    //   596: goto -> 1263
    //   599: ldc_w 1544551845
    //   602: goto -> 417
    //   605: sipush #236
    //   608: iadd
    //   609: goto -> 576
    //   612: ixor
    //   613: goto -> 1196
    //   616: ixor
    //   617: goto -> 1243
    //   620: dup
    //   621: goto -> 214
    //   624: ldc_w 2108523135
    //   627: goto -> 532
    //   630: ldc_w -907644557
    //   633: goto -> 685
    //   636: ldc_w 1695896838
    //   639: goto -> 540
    //   642: dup
    //   643: ldc_w 65528
    //   646: iand
    //   647: iconst_3
    //   648: ishr
    //   649: swap
    //   650: bipush #13
    //   652: ishl
    //   653: ior
    //   654: goto -> 392
    //   657: ixor
    //   658: goto -> 1184
    //   661: ldc_w -510721859
    //   664: goto -> 819
    //   667: ixor
    //   668: goto -> 878
    //   671: iadd
    //   672: goto -> 1092
    //   675: bipush #44
    //   677: goto -> 850
    //   680: bipush #64
    //   682: goto -> 354
    //   685: ixor
    //   686: goto -> 305
    //   689: goto -> 30
    //   692: ldc_w 2113719807
    //   695: goto -> 163
    //   698: ixor
    //   699: goto -> 380
    //   702: ior
    //   703: goto -> 1030
    //   706: i2c
    //   707: goto -> 945
    //   710: isub
    //   711: goto -> 988
    //   714: ldc_w 1550355469
    //   717: goto -> 1255
    //   720: aload_0
    //   721: aload #7
    //   723: aload #5
    //   725: aload #6
    //   727: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   730: goto -> 407
    //   733: ldc_w 65408
    //   736: iand
    //   737: goto -> 292
    //   740: iadd
    //   741: goto -> 106
    //   744: ixor
    //   745: goto -> 1035
    //   748: dup
    //   749: ldc_w 61440
    //   752: iand
    //   753: bipush #12
    //   755: ishr
    //   756: swap
    //   757: iconst_4
    //   758: ishl
    //   759: ior
    //   760: goto -> 605
    //   763: swap
    //   764: dup
    //   765: invokevirtual length : ()I
    //   768: swap
    //   769: dup_x2
    //   770: pop
    //   771: goto -> 298
    //   774: bipush #11
    //   776: goto -> 67
    //   779: bipush #38
    //   781: goto -> 1088
    //   784: iconst_0
    //   785: goto -> 206
    //   788: isub
    //   789: goto -> 1360
    //   792: pop2
    //   793: invokevirtual toString : ()Ljava/lang/String;
    //   796: astore #5
    //   798: aload_3
    //   799: iconst_2
    //   800: aaload
    //   801: checkcast java/lang/String
    //   804: new java/lang/StringBuilder
    //   807: dup
    //   808: dup2_x1
    //   809: pop2
    //   810: invokespecial <init> : (Ljava/lang/String;)V
    //   813: ldc_w -1877709965
    //   816: goto -> 599
    //   819: dup
    //   820: ldc_w 1734317192
    //   823: iadd
    //   824: ixor
    //   825: goto -> 73
    //   828: ior
    //   829: goto -> 210
    //   832: sipush #251
    //   835: goto -> 740
    //   838: ldc_w 2113719806
    //   841: goto -> 376
    //   844: bipush #91
    //   846: ixor
    //   847: goto -> 1008
    //   850: isub
    //   851: goto -> 1268
    //   854: if_icmpge -> 497
    //   857: goto -> 487
    //   860: isub
    //   861: goto -> 94
    //   864: ishr
    //   865: swap
    //   866: iconst_4
    //   867: goto -> 1219
    //   870: pop
    //   871: goto -> 661
    //   874: dup
    //   875: goto -> 1162
    //   878: ldc_w 1550355469
    //   881: goto -> 1180
    //   884: ldc_w 525870803
    //   887: goto -> 744
    //   890: iand
    //   891: goto -> 256
    //   894: ldc_w 65504
    //   897: goto -> 338
    //   900: ixor
    //   901: goto -> 1274
    //   904: iadd
    //   905: goto -> 133
    //   908: iconst_0
    //   909: iand
    //   910: goto -> 19
    //   913: ishr
    //   914: swap
    //   915: bipush #11
    //   917: goto -> 188
    //   920: ior
    //   921: goto -> 116
    //   924: ixor
    //   925: goto -> 714
    //   928: sipush #136
    //   931: goto -> 80
    //   934: swap
    //   935: dup
    //   936: invokevirtual length : ()I
    //   939: swap
    //   940: dup_x2
    //   941: pop
    //   942: goto -> 1000
    //   945: dup
    //   946: goto -> 550
    //   949: aload_0
    //   950: aload #7
    //   952: aload #5
    //   954: aload #6
    //   956: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   959: goto -> 407
    //   962: ldc_w -583172645
    //   965: goto -> 1306
    //   968: ldc_w 287325192
    //   971: goto -> 265
    //   974: iadd
    //   975: goto -> 1280
    //   978: aaload
    //   979: goto -> 429
    //   982: ldc_w 558458116
    //   985: goto -> 900
    //   988: ldc_w 93642428
    //   991: goto -> 904
    //   994: sipush #147
    //   997: goto -> 671
    //   1000: dup2
    //   1001: goto -> 854
    //   1004: iadd
    //   1005: goto -> 636
    //   1008: sipush #131
    //   1011: isub
    //   1012: goto -> 468
    //   1015: goto -> 934
    //   1018: swap
    //   1019: bipush #9
    //   1021: ishl
    //   1022: ior
    //   1023: goto -> 748
    //   1026: isub
    //   1027: goto -> 110
    //   1030: bipush #93
    //   1032: goto -> 1104
    //   1035: lookupswitch default -> 1283, 147256420 -> 949, 219412610 -> 720, 830222718 -> 720, 1236331461 -> 311, 1490611114 -> 269
    //   1084: isub
    //   1085: goto -> 358
    //   1088: iadd
    //   1089: goto -> 440
    //   1092: sipush #172
    //   1095: goto -> 1322
    //   1098: ldc_w 537157633
    //   1101: goto -> 1314
    //   1104: iadd
    //   1105: goto -> 25
    //   1108: iconst_0
    //   1109: goto -> 364
    //   1112: dup
    //   1113: ldc_w 32768
    //   1116: iand
    //   1117: bipush #15
    //   1119: ishr
    //   1120: swap
    //   1121: iconst_1
    //   1122: ishl
    //   1123: ior
    //   1124: goto -> 706
    //   1127: ixor
    //   1128: goto -> 1354
    //   1131: dup
    //   1132: goto -> 733
    //   1135: dup2
    //   1136: invokevirtual charAt : (I)C
    //   1139: goto -> 120
    //   1142: pop2
    //   1143: invokevirtual toString : ()Ljava/lang/String;
    //   1146: iconst_0
    //   1147: ldc oh
    //   1149: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1152: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1155: astore #7
    //   1157: iload #4
    //   1159: goto -> 491
    //   1162: dup2_x2
    //   1163: pop2
    //   1164: dup2_x2
    //   1165: dup2_x1
    //   1166: pop2
    //   1167: invokevirtual setCharAt : (IC)V
    //   1170: goto -> 288
    //   1173: aload_2
    //   1174: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1177: goto -> 84
    //   1180: ixor
    //   1181: goto -> 1206
    //   1184: ldc_w 1885887209
    //   1187: goto -> 342
    //   1190: ldc_w 61440
    //   1193: goto -> 890
    //   1196: sipush #159
    //   1199: goto -> 1215
    //   1202: ixor
    //   1203: goto -> 928
    //   1206: swap
    //   1207: aastore
    //   1208: goto -> 1173
    //   1211: isub
    //   1212: goto -> 544
    //   1215: ixor
    //   1216: goto -> 832
    //   1219: ishl
    //   1220: goto -> 702
    //   1223: iand
    //   1224: goto -> 774
    //   1227: isub
    //   1228: goto -> 196
    //   1231: iushr
    //   1232: goto -> 139
    //   1235: ishl
    //   1236: goto -> 425
    //   1239: ixor
    //   1240: goto -> 322
    //   1243: ldc_w 701154725
    //   1246: goto -> 710
    //   1249: ldc_w 173294568
    //   1252: goto -> 536
    //   1255: ixor
    //   1256: goto -> 978
    //   1259: dup
    //   1260: goto -> 908
    //   1263: bipush #24
    //   1265: goto -> 1326
    //   1268: sipush #216
    //   1271: goto -> 1202
    //   1274: ldc_w 1549618207
    //   1277: goto -> 167
    //   1280: goto -> 763
    //   1283: new java/lang/UnsupportedOperationException
    //   1286: dup
    //   1287: ldc_w 'Unsupported handle type!'
    //   1290: invokespecial <init> : (Ljava/lang/String;)V
    //   1293: athrow
    //   1294: swap
    //   1295: iconst_0
    //   1296: ishl
    //   1297: goto -> 920
    //   1300: ldc_w 1725394343
    //   1303: goto -> 261
    //   1306: dup
    //   1307: goto -> 1231
    //   1310: pop
    //   1311: goto -> 692
    //   1314: iand
    //   1315: goto -> 934
    //   1318: iconst_5
    //   1319: goto -> 147
    //   1322: isub
    //   1323: goto -> 158
    //   1326: ixor
    //   1327: goto -> 779
    //   1330: aload_3
    //   1331: iconst_4
    //   1332: aaload
    //   1333: checkcast java/lang/Integer
    //   1336: invokevirtual intValue : ()I
    //   1339: istore #10
    //   1341: goto -> 454
    //   1344: ldc_w 63488
    //   1347: goto -> 1223
    //   1350: ixor
    //   1351: goto -> 763
    //   1354: ldc_w 1549618207
    //   1357: goto -> 860
    //   1360: ldc_w 2016018298
    //   1363: goto -> 1211
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 33
    //   3: sipush #230
    //   6: isub
    //   7: goto -> 1024
    //   10: goto -> 825
    //   13: isub
    //   14: goto -> 403
    //   17: ishr
    //   18: goto -> 29
    //   21: isub
    //   22: goto -> 233
    //   25: ixor
    //   26: goto -> 1136
    //   29: iconst_1
    //   30: goto -> 299
    //   33: goto -> 90
    //   36: dup2
    //   37: invokevirtual charAt : (I)C
    //   40: goto -> 147
    //   43: bipush #49
    //   45: goto -> 593
    //   48: dup
    //   49: ifnonnull -> 921
    //   52: goto -> 363
    //   55: isub
    //   56: goto -> 731
    //   59: ldc_w 331334948
    //   62: goto -> 13
    //   65: if_icmpge -> 1052
    //   68: goto -> 1281
    //   71: dup
    //   72: ldc_w 65408
    //   75: goto -> 836
    //   78: iconst_0
    //   79: goto -> 367
    //   82: getstatic oh.jpa : [Ljava/lang/invoke/MethodHandle;
    //   85: iload #10
    //   87: goto -> 434
    //   90: iconst_0
    //   91: istore #11
    //   93: aload_3
    //   94: iconst_4
    //   95: aaload
    //   96: checkcast java/lang/Integer
    //   99: invokevirtual intValue : ()I
    //   102: istore #10
    //   104: goto -> 82
    //   107: bipush #115
    //   109: isub
    //   110: goto -> 252
    //   113: ldc_w 522109701
    //   116: goto -> 1215
    //   119: iand
    //   120: goto -> 1127
    //   123: aaload
    //   124: goto -> 48
    //   127: iconst_0
    //   128: goto -> 1270
    //   131: iadd
    //   132: goto -> 309
    //   135: ldc_w 1314882583
    //   138: goto -> 1115
    //   141: sipush #234
    //   144: goto -> 976
    //   147: sipush #134
    //   150: ixor
    //   151: goto -> 1319
    //   154: aload_3
    //   155: iconst_0
    //   156: aaload
    //   157: checkcast java/lang/Integer
    //   160: invokevirtual intValue : ()I
    //   163: istore #4
    //   165: aload_3
    //   166: iconst_1
    //   167: aaload
    //   168: checkcast java/lang/String
    //   171: new java/lang/StringBuilder
    //   174: dup
    //   175: dup2_x1
    //   176: pop2
    //   177: invokespecial <init> : (Ljava/lang/String;)V
    //   180: ldc_w 296344797
    //   183: goto -> 527
    //   186: iand
    //   187: goto -> 494
    //   190: ishl
    //   191: ior
    //   192: goto -> 107
    //   195: ldc_w 1971514537
    //   198: goto -> 994
    //   201: dup
    //   202: goto -> 419
    //   205: ldc_w -203527342
    //   208: goto -> 860
    //   211: ldc_w 2112783171
    //   214: goto -> 917
    //   217: ishr
    //   218: swap
    //   219: iconst_4
    //   220: goto -> 355
    //   223: dup
    //   224: goto -> 675
    //   227: ldc_w 19398792
    //   230: goto -> 1041
    //   233: ldc_w 1971514537
    //   236: goto -> 1238
    //   239: ishr
    //   240: swap
    //   241: bipush #9
    //   243: goto -> 388
    //   246: sipush #249
    //   249: goto -> 980
    //   252: dup
    //   253: ldc_w 65532
    //   256: goto -> 576
    //   259: iadd
    //   260: goto -> 842
    //   263: bipush #11
    //   265: goto -> 548
    //   268: pop
    //   269: goto -> 581
    //   272: isub
    //   273: goto -> 141
    //   276: ldc_w 95253074
    //   279: goto -> 1107
    //   282: sipush #251
    //   285: ixor
    //   286: goto -> 333
    //   289: sipush #212
    //   292: goto -> 998
    //   295: ixor
    //   296: goto -> 511
    //   299: ior
    //   300: goto -> 1306
    //   303: ldc_w 732230051
    //   306: goto -> 804
    //   309: goto -> 494
    //   312: swap
    //   313: dup
    //   314: invokevirtual length : ()I
    //   317: swap
    //   318: dup_x2
    //   319: pop
    //   320: goto -> 340
    //   323: astore_0
    //   324: new java/lang/invoke/MutableCallSite
    //   327: dup
    //   328: aload_0
    //   329: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   332: areturn
    //   333: sipush #130
    //   336: ixor
    //   337: goto -> 1002
    //   340: dup2
    //   341: goto -> 587
    //   344: dup2
    //   345: invokevirtual charAt : (I)C
    //   348: goto -> 282
    //   351: iand
    //   352: goto -> 893
    //   355: ishl
    //   356: goto -> 661
    //   359: ishl
    //   360: goto -> 856
    //   363: pop
    //   364: goto -> 914
    //   367: ishr
    //   368: swap
    //   369: bipush #16
    //   371: goto -> 359
    //   374: iadd
    //   375: goto -> 397
    //   378: sipush #181
    //   381: goto -> 272
    //   384: pop
    //   385: goto -> 988
    //   388: ishl
    //   389: ior
    //   390: goto -> 1007
    //   393: isub
    //   394: goto -> 59
    //   397: ldc_w 1285317302
    //   400: goto -> 639
    //   403: ldc_w 281102416
    //   406: goto -> 688
    //   409: ldc_w 281102416
    //   412: goto -> 1324
    //   415: dup
    //   416: goto -> 607
    //   419: ldc_w 65535
    //   422: goto -> 1291
    //   425: bipush #12
    //   427: goto -> 217
    //   430: pop
    //   431: goto -> 344
    //   434: ldc_w 522109701
    //   437: goto -> 21
    //   440: pop2
    //   441: invokevirtual toString : ()Ljava/lang/String;
    //   444: iconst_0
    //   445: ldc oh
    //   447: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   450: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   453: astore #6
    //   455: aload_3
    //   456: iconst_3
    //   457: aaload
    //   458: checkcast java/lang/String
    //   461: new java/lang/StringBuilder
    //   464: dup
    //   465: dup2_x1
    //   466: pop2
    //   467: invokespecial <init> : (Ljava/lang/String;)V
    //   470: ldc_w -1168404372
    //   473: goto -> 692
    //   476: ldc_w 1467137933
    //   479: goto -> 374
    //   482: ldc_w -1819800823
    //   485: goto -> 186
    //   488: ldc_w 2001889002
    //   491: goto -> 737
    //   494: swap
    //   495: dup
    //   496: invokevirtual length : ()I
    //   499: swap
    //   500: dup_x2
    //   501: pop
    //   502: goto -> 1123
    //   505: ldc_w 65528
    //   508: goto -> 539
    //   511: iadd
    //   512: goto -> 10
    //   515: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   518: goto -> 921
    //   521: ldc_w 2001889002
    //   524: goto -> 1132
    //   527: ldc_w 1329078664
    //   530: goto -> 1230
    //   533: ldc_w -960613846
    //   536: goto -> 556
    //   539: iand
    //   540: goto -> 961
    //   543: iand
    //   544: iconst_2
    //   545: goto -> 882
    //   548: isub
    //   549: goto -> 1093
    //   552: pop
    //   553: goto -> 36
    //   556: ixor
    //   557: goto -> 1167
    //   560: i2c
    //   561: goto -> 741
    //   564: ldc_w 1197332855
    //   567: goto -> 393
    //   570: ldc_w 1073666258
    //   573: goto -> 848
    //   576: iand
    //   577: iconst_2
    //   578: goto -> 1274
    //   581: ldc_w 2098281139
    //   584: goto -> 533
    //   587: if_icmpge -> 1179
    //   590: goto -> 552
    //   593: ixor
    //   594: goto -> 753
    //   597: isub
    //   598: goto -> 223
    //   601: if_icmpge -> 440
    //   604: goto -> 430
    //   607: ldc_w 61440
    //   610: goto -> 119
    //   613: iand
    //   614: goto -> 425
    //   617: iand
    //   618: goto -> 127
    //   621: dup2
    //   622: invokevirtual charAt : (I)C
    //   625: goto -> 3
    //   628: new java/lang/UnsupportedOperationException
    //   631: dup
    //   632: ldc_w 'Unsupported handle type!'
    //   635: invokespecial <init> : (Ljava/lang/String;)V
    //   638: athrow
    //   639: ixor
    //   640: goto -> 665
    //   643: ldc_w 2112783171
    //   646: goto -> 944
    //   649: ldc_w 1197332855
    //   652: goto -> 1222
    //   655: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   658: goto -> 921
    //   661: ior
    //   662: goto -> 1119
    //   665: ldc_w 1312144108
    //   668: goto -> 1338
    //   671: ixor
    //   672: goto -> 521
    //   675: ldc_w 61440
    //   678: goto -> 613
    //   681: ishr
    //   682: swap
    //   683: bipush #13
    //   685: goto -> 717
    //   688: isub
    //   689: goto -> 1285
    //   692: ldc_w -1588753499
    //   695: goto -> 1030
    //   698: isub
    //   699: goto -> 263
    //   702: ldc_w 803926544
    //   705: goto -> 800
    //   708: swap
    //   709: aastore
    //   710: goto -> 1045
    //   713: isub
    //   714: goto -> 476
    //   717: ishl
    //   718: goto -> 1234
    //   721: nop
    //   722: nop
    //   723: nop
    //   724: nop
    //   725: nop
    //   726: athrow
    //   727: iadd
    //   728: goto -> 135
    //   731: ldc_w 1073666258
    //   734: goto -> 671
    //   737: ixor
    //   738: goto -> 1260
    //   741: dup
    //   742: dup2_x2
    //   743: pop2
    //   744: dup2_x2
    //   745: dup2_x1
    //   746: pop2
    //   747: invokevirtual setCharAt : (IC)V
    //   750: goto -> 384
    //   753: iconst_1
    //   754: goto -> 698
    //   757: lookupswitch default -> 628, 745211485 -> 1081, 834333977 -> 1161, 1867731068 -> 655, 2100638811 -> 515
    //   800: isub
    //   801: goto -> 708
    //   804: ixor
    //   805: goto -> 276
    //   808: dup
    //   809: dup2_x2
    //   810: pop2
    //   811: dup2_x2
    //   812: dup2_x1
    //   813: pop2
    //   814: invokevirtual setCharAt : (IC)V
    //   817: goto -> 1142
    //   820: ishl
    //   821: ior
    //   822: goto -> 1146
    //   825: swap
    //   826: dup
    //   827: invokevirtual length : ()I
    //   830: swap
    //   831: dup_x2
    //   832: pop
    //   833: goto -> 852
    //   836: iand
    //   837: bipush #7
    //   839: goto -> 239
    //   842: ldc_w 690703532
    //   845: goto -> 713
    //   848: ixor
    //   849: goto -> 488
    //   852: dup2
    //   853: goto -> 65
    //   856: ior
    //   857: goto -> 903
    //   860: ldc_w 191317331
    //   863: ishr
    //   864: goto -> 929
    //   867: ixor
    //   868: goto -> 897
    //   871: ldc_w 331334948
    //   874: goto -> 984
    //   877: iconst_1
    //   878: iand
    //   879: goto -> 131
    //   882: ishr
    //   883: swap
    //   884: bipush #14
    //   886: goto -> 820
    //   889: dup
    //   890: goto -> 17
    //   893: iadd
    //   894: goto -> 965
    //   897: sipush #215
    //   900: goto -> 597
    //   903: bipush #112
    //   905: goto -> 1153
    //   908: ishr
    //   909: swap
    //   910: iconst_4
    //   911: goto -> 1111
    //   914: goto -> 154
    //   917: isub
    //   918: goto -> 649
    //   921: iload #11
    //   923: ifeq -> 934
    //   926: goto -> 1219
    //   929: iconst_0
    //   930: ior
    //   931: goto -> 877
    //   934: dup
    //   935: getstatic oh.jpa : [Ljava/lang/invoke/MethodHandle;
    //   938: swap
    //   939: iload #10
    //   941: goto -> 113
    //   944: isub
    //   945: goto -> 564
    //   948: ldc_w 1562324007
    //   951: goto -> 55
    //   954: dup
    //   955: ldc_w 65532
    //   958: goto -> 543
    //   961: iconst_3
    //   962: goto -> 681
    //   965: goto -> 312
    //   968: i2c
    //   969: goto -> 808
    //   972: iadd
    //   973: goto -> 1300
    //   976: isub
    //   977: goto -> 560
    //   980: iadd
    //   981: goto -> 289
    //   984: isub
    //   985: goto -> 409
    //   988: ldc_w 467766611
    //   991: goto -> 889
    //   994: isub
    //   995: goto -> 211
    //   998: ixor
    //   999: goto -> 201
    //   1002: iconst_4
    //   1003: isub
    //   1004: goto -> 1312
    //   1007: dup
    //   1008: ldc_w 65408
    //   1011: goto -> 1328
    //   1014: isub
    //   1015: goto -> 123
    //   1018: ldc_w 102017920
    //   1021: goto -> 972
    //   1024: sipush #253
    //   1027: goto -> 25
    //   1030: ishl
    //   1031: goto -> 1173
    //   1034: ishr
    //   1035: swap
    //   1036: bipush #9
    //   1038: goto -> 190
    //   1041: ixor
    //   1042: goto -> 312
    //   1045: aload_2
    //   1046: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1049: goto -> 323
    //   1052: pop2
    //   1053: invokevirtual toString : ()Ljava/lang/String;
    //   1056: ldc oh
    //   1058: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1061: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1064: invokevirtual returnType : ()Ljava/lang/Class;
    //   1067: astore #7
    //   1069: aload_0
    //   1070: aload #6
    //   1072: aload #5
    //   1074: aload #7
    //   1076: iload #4
    //   1078: goto -> 1242
    //   1081: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1084: goto -> 921
    //   1087: ldc_w -648809372
    //   1090: goto -> 617
    //   1093: sipush #187
    //   1096: goto -> 1226
    //   1099: ior
    //   1100: goto -> 378
    //   1103: dup
    //   1104: goto -> 505
    //   1107: ixor
    //   1108: goto -> 757
    //   1111: ishl
    //   1112: goto -> 1099
    //   1115: iadd
    //   1116: goto -> 303
    //   1119: i2c
    //   1120: goto -> 1248
    //   1123: dup2
    //   1124: goto -> 601
    //   1127: bipush #12
    //   1129: goto -> 908
    //   1132: ixor
    //   1133: goto -> 702
    //   1136: sipush #225
    //   1139: goto -> 1334
    //   1142: pop
    //   1143: goto -> 205
    //   1146: sipush #144
    //   1149: ixor
    //   1150: goto -> 968
    //   1153: iadd
    //   1154: goto -> 1103
    //   1157: iadd
    //   1158: goto -> 246
    //   1161: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1164: goto -> 921
    //   1167: ldc_w -1146156904
    //   1170: goto -> 295
    //   1173: ldc_w 1265765760
    //   1176: goto -> 1206
    //   1179: pop2
    //   1180: invokevirtual toString : ()Ljava/lang/String;
    //   1183: astore #5
    //   1185: aload_3
    //   1186: iconst_2
    //   1187: aaload
    //   1188: checkcast java/lang/String
    //   1191: new java/lang/StringBuilder
    //   1194: dup
    //   1195: dup2_x1
    //   1196: pop2
    //   1197: invokespecial <init> : (Ljava/lang/String;)V
    //   1200: ldc_w 1785854077
    //   1203: goto -> 1087
    //   1206: ixor
    //   1207: goto -> 825
    //   1210: ishl
    //   1211: ior
    //   1212: goto -> 954
    //   1215: isub
    //   1216: goto -> 195
    //   1219: goto -> 1045
    //   1222: isub
    //   1223: goto -> 871
    //   1226: iadd
    //   1227: goto -> 1295
    //   1230: iand
    //   1231: goto -> 227
    //   1234: ior
    //   1235: goto -> 415
    //   1238: isub
    //   1239: goto -> 643
    //   1242: ldc_w 1104055754
    //   1245: goto -> 259
    //   1248: dup
    //   1249: dup2_x2
    //   1250: pop2
    //   1251: dup2_x2
    //   1252: dup2_x1
    //   1253: pop2
    //   1254: invokevirtual setCharAt : (IC)V
    //   1257: goto -> 268
    //   1260: ldc_w 803926544
    //   1263: goto -> 1014
    //   1266: isub
    //   1267: goto -> 570
    //   1270: ior
    //   1271: goto -> 482
    //   1274: ishr
    //   1275: swap
    //   1276: bipush #14
    //   1278: goto -> 1210
    //   1281: pop
    //   1282: goto -> 621
    //   1285: ldc_w 1562324007
    //   1288: goto -> 1266
    //   1291: iand
    //   1292: goto -> 78
    //   1295: bipush #118
    //   1297: goto -> 867
    //   1300: ldc_w 428258031
    //   1303: goto -> 727
    //   1306: ldc_w 562425857
    //   1309: goto -> 351
    //   1312: sipush #132
    //   1315: ixor
    //   1316: goto -> 71
    //   1319: bipush #94
    //   1321: goto -> 1157
    //   1324: isub
    //   1325: goto -> 948
    //   1328: iand
    //   1329: bipush #7
    //   1331: goto -> 1034
    //   1334: iadd
    //   1335: goto -> 43
    //   1338: ixor
    //   1339: goto -> 1018
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\oh.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */