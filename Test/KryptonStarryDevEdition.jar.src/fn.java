import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11909;

public class fn extends wj {
  public fpb mz;
  
  public pw ury;
  
  public pw uph;
  
  public float ce = 4.0F;
  
  public int yl = 15;
  
  public static final MethodHandle[] jqv = new MethodHandle[(2029877838 + -1250251726 | 0x4D) & 0x9107095F];
  
  public fn(mb parammb, qee paramqee, int paramInt) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: aload_1
    //   8: aload_2
    //   9: iload_3
    //   10: invokespecial <init> : (Lmb;Lqee;I)V
    //   13: aload_0
    //   14: bipush #30
    //   16: bipush #30
    //   18: bipush #35
    //   20: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   25: checkcast pw
    //   28: putfield ury : Lpw;
    //   31: aload_0
    //   32: bipush #60
    //   34: bipush #60
    //   36: bipush #65
    //   38: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   43: checkcast pw
    //   46: putfield uph : Lpw;
    //   49: aload_0
    //   50: ldc 4.0
    //   52: putfield ce : F
    //   55: aload_0
    //   56: bipush #15
    //   58: putfield yl : I
    //   61: aload_0
    //   62: aload_2
    //   63: checkcast fpb
    //   66: putfield mz : Lfpb;
    //   69: return
  }
  
  public void vk(mv parammv, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 149
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: iconst_5
    //   10: iadd
    //   11: istore #5
    //   13: aload_0
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   19: aload_0
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   25: iadd
    //   26: aload_0
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   32: iadd
    //   33: bipush #9
    //   35: iadd
    //   36: istore #6
    //   38: aload_0
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)Lfpb;
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   49: astore #15
    //   51: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   56: checkcast java/lang/StringBuilder
    //   59: aload #15
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   66: ldc ':'
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   78: astore #7
    //   80: aload_1
    //   81: aload #7
    //   83: iload #5
    //   85: i2d
    //   86: iload #6
    //   88: i2d
    //   89: <illegal opcode> JNT : ()Lpw;
    //   94: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   99: pop2
    //   100: aload_0
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;)Lfpb;
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   111: astore #16
    //   113: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   118: checkcast java/lang/StringBuilder
    //   121: aload #16
    //   123: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   128: ldc 1465390910
    //   130: ldc 317619840
    //   132: iushr
    //   133: ldc 1465390910
    //   135: ixor
    //   136: ldc 'ຂୂ'
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   143: checkcast java/lang/StringBuilder
    //   146: goto -> 348
    //   149: goto -> 3
    //   152: pop2
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   163: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   168: astore #8
    //   170: iload #5
    //   172: i2d
    //   173: aload_1
    //   174: aload #8
    //   176: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   181: dadd
    //   182: ldc2_w 5.0
    //   185: dadd
    //   186: dstore #9
    //   188: aload_0
    //   189: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   194: i2d
    //   195: dload #9
    //   197: dsub
    //   198: aload_0
    //   199: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   204: i2d
    //   205: dadd
    //   206: ldc2_w 5.0
    //   209: dsub
    //   210: d2i
    //   211: istore #11
    //   213: iload #6
    //   215: iconst_2
    //   216: isub
    //   217: istore #12
    //   219: bipush #18
    //   221: istore #13
    //   223: aload_1
    //   224: aload_0
    //   225: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   230: dload #9
    //   232: iload #12
    //   234: i2d
    //   235: dload #9
    //   237: iload #11
    //   239: i2d
    //   240: dadd
    //   241: iload #12
    //   243: iload #13
    //   245: iadd
    //   246: i2d
    //   247: ldc2_w 4.0
    //   250: ldc2_w 4.0
    //   253: ldc2_w 4.0
    //   256: ldc2_w 4.0
    //   259: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   264: aload_1
    //   265: aload_0
    //   266: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   271: dload #9
    //   273: dconst_1
    //   274: dadd
    //   275: iload #12
    //   277: iconst_1
    //   278: iadd
    //   279: i2d
    //   280: dload #9
    //   282: iload #11
    //   284: i2d
    //   285: dadd
    //   286: dconst_1
    //   287: dsub
    //   288: iload #12
    //   290: iload #13
    //   292: iadd
    //   293: iconst_1
    //   294: isub
    //   295: i2d
    //   296: ldc2_w 3.5
    //   299: ldc2_w 3.5
    //   302: ldc2_w 3.5
    //   305: ldc2_w 3.5
    //   308: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   313: aload_0
    //   314: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   319: astore #14
    //   321: aload_1
    //   322: aload #14
    //   324: dload #9
    //   326: ldc2_w 4.0
    //   329: dadd
    //   330: iload #12
    //   332: iconst_3
    //   333: iadd
    //   334: i2d
    //   335: aload_0
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   341: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   346: pop2
    //   347: return
    //   348: swap
    //   349: ldc -2042646408
    //   351: dup
    //   352: swap
    //   353: ior
    //   354: ldc -2042646406
    //   356: ixor
    //   357: dup2
    //   358: if_icmpge -> 152
    //   361: pop
    //   362: dup2
    //   363: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   368: bipush #95
    //   370: isub
    //   371: sipush #132
    //   374: iadd
    //   375: bipush #7
    //   377: ixor
    //   378: dup
    //   379: ldc 65504
    //   381: iand
    //   382: iconst_5
    //   383: ishr
    //   384: swap
    //   385: bipush #11
    //   387: ishl
    //   388: ior
    //   389: bipush #59
    //   391: isub
    //   392: i2c
    //   393: dup
    //   394: dup2_x2
    //   395: pop2
    //   396: dup2_x2
    //   397: dup2_x1
    //   398: pop2
    //   399: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   404: pop
    //   405: ldc -819112151
    //   407: ldc 1186133924
    //   409: ldc 89074661
    //   411: iand
    //   412: imul
    //   413: iconst_1
    //   414: ior
    //   415: ldc -1047262557
    //   417: iand
    //   418: iadd
    //   419: swap
    //   420: goto -> 348
  }
  
  public String ak() {
    // Byte code:
    //   0: goto -> 540
    //   3: ldc_w 2121036118
    //   6: ldc_w 1141303823
    //   9: ldc_w -529774295
    //   12: ishl
    //   13: ior
    //   14: ldc_w 1654396745
    //   17: ixor
    //   18: istore #5
    //   20: goto -> 399
    //   23: ldc_w -1074712945
    //   26: dup
    //   27: iand
    //   28: ldc_w 1872614550
    //   31: ixor
    //   32: istore #5
    //   34: goto -> 399
    //   37: aload_2
    //   38: iconst_0
    //   39: bipush #12
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/String;
    //   46: astore #4
    //   48: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   53: checkcast java/lang/StringBuilder
    //   56: aload #4
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   63: ldc_w 200837197
    //   66: ldc_w -239370149
    //   69: ldc_w -977858714
    //   72: isub
    //   73: imul
    //   74: iconst_0
    //   75: ior
    //   76: ldc_w 1917011464
    //   79: iand
    //   80: ldc_w '???'
    //   83: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   88: checkcast java/lang/StringBuilder
    //   91: goto -> 183
    //   94: ldc_w -1464190506
    //   97: ldc_w -1839544270
    //   100: ldc_w -723366831
    //   103: ishr
    //   104: iushr
    //   105: ldc_w 345553
    //   108: ixor
    //   109: ldc_w '밯믏'
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   117: checkcast java/lang/StringBuilder
    //   120: goto -> 468
    //   123: pop2
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   129: aload_1
    //   130: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    //   135: astore_2
    //   136: aload_2
    //   137: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   142: bipush #15
    //   144: if_icmpgt -> 3
    //   147: aload_2
    //   148: areturn
    //   149: aload_1
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   155: iconst_1
    //   156: if_icmpne -> 452
    //   159: aload_1
    //   160: iconst_0
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   166: checkcast java/lang/String
    //   169: astore_2
    //   170: aload_2
    //   171: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   176: bipush #15
    //   178: if_icmpgt -> 23
    //   181: aload_2
    //   182: areturn
    //   183: swap
    //   184: ldc_w -997314985
    //   187: ldc_w 679462245
    //   190: isub
    //   191: iconst_1
    //   192: ior
    //   193: ldc_w 1114735119
    //   196: iand
    //   197: dup2
    //   198: if_icmpge -> 548
    //   201: pop
    //   202: dup2
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   208: dup
    //   209: ldc_w 65024
    //   212: iand
    //   213: bipush #9
    //   215: ishr
    //   216: swap
    //   217: bipush #7
    //   219: ishl
    //   220: ior
    //   221: bipush #42
    //   223: iadd
    //   224: dup
    //   225: ldc_w 61440
    //   228: iand
    //   229: bipush #12
    //   231: ishr
    //   232: swap
    //   233: iconst_4
    //   234: ishl
    //   235: ior
    //   236: sipush #172
    //   239: isub
    //   240: sipush #171
    //   243: isub
    //   244: i2c
    //   245: dup
    //   246: dup2_x2
    //   247: pop2
    //   248: dup2_x2
    //   249: dup2_x1
    //   250: pop2
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   256: pop
    //   257: ldc_w 571404270
    //   260: ldc_w -1803926654
    //   263: imul
    //   264: iconst_1
    //   265: ior
    //   266: ldc_w 1345506305
    //   269: iand
    //   270: iadd
    //   271: swap
    //   272: goto -> 183
    //   275: ldc_w 1202829801
    //   278: dup
    //   279: ishl
    //   280: ldc_w 130919585
    //   283: ixor
    //   284: istore #5
    //   286: goto -> 565
    //   289: iload #5
    //   291: ldc_w 529027590
    //   294: iadd
    //   295: ldc_w 1165955308
    //   298: isub
    //   299: ldc_w 1652604598
    //   302: ixor
    //   303: ldc_w 515023705
    //   306: ixor
    //   307: ldc_w 295326922
    //   310: ixor
    //   311: ldc_w 1593892659
    //   314: isub
    //   315: lookupswitch default -> 94, -1945803976 -> 149, 1622712518 -> 94
    //   340: iload #5
    //   342: ldc_w 1076703682
    //   345: ixor
    //   346: ldc_w 1455418541
    //   349: ixor
    //   350: ldc_w 1154255836
    //   353: isub
    //   354: ldc_w 1569726375
    //   357: iadd
    //   358: ldc_w 446495036
    //   361: ixor
    //   362: ldc_w 708159703
    //   365: ixor
    //   366: lookupswitch default -> 392, -1566652292 -> 123, -999689555 -> 392
    //   392: pop2
    //   393: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   398: areturn
    //   399: iload #5
    //   401: ldc_w 718022495
    //   404: isub
    //   405: ldc_w 38532767
    //   408: iadd
    //   409: ldc_w 938207244
    //   412: isub
    //   413: ldc_w 1420483962
    //   416: ixor
    //   417: ldc_w 765260907
    //   420: ixor
    //   421: ldc_w 1191716528
    //   424: iadd
    //   425: lookupswitch default -> 37, 214600946 -> 37, 1346301708 -> 892
    //   452: ldc_w 1250630844
    //   455: ldc_w 879755947
    //   458: iand
    //   459: ldc_w -133696150
    //   462: ixor
    //   463: istore #5
    //   465: goto -> 289
    //   468: ldc_w 69515699
    //   471: ldc_w 902857106
    //   474: ldc_w 1913305639
    //   477: ishr
    //   478: iushr
    //   479: ldc_w -1239620288
    //   482: ior
    //   483: ldc_w -142805555
    //   486: iand
    //   487: istore #5
    //   489: goto -> 565
    //   492: aload_0
    //   493: <illegal opcode> JNT : (Ljava/lang/Object;)Lfpb;
    //   498: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   503: astore_1
    //   504: aload_1
    //   505: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   510: ifeq -> 963
    //   513: ldc_w 270817494
    //   516: ldc_w -206026719
    //   519: imul
    //   520: iconst_0
    //   521: ior
    //   522: ldc_w -1602223039
    //   525: iand
    //   526: ldc_w ''
    //   529: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   534: checkcast java/lang/StringBuilder
    //   537: goto -> 275
    //   540: ldc_w 1862533629
    //   543: istore #5
    //   545: goto -> 492
    //   548: pop2
    //   549: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   554: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   559: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   564: areturn
    //   565: iload #5
    //   567: ldc_w 796778719
    //   570: isub
    //   571: ldc_w 511287046
    //   574: ixor
    //   575: ldc_w 305244763
    //   578: isub
    //   579: ldc_w 431011222
    //   582: ixor
    //   583: ldc_w 1479792081
    //   586: isub
    //   587: ldc_w 1856831559
    //   590: ixor
    //   591: lookupswitch default -> 704, -970385303 -> 704, 679313034 -> 616
    //   616: swap
    //   617: ldc_w -973139239
    //   620: ldc_w 756203939
    //   623: iushr
    //   624: iconst_2
    //   625: ior
    //   626: ldc_w -2042620922
    //   629: iand
    //   630: dup2
    //   631: if_icmpge -> 943
    //   634: pop
    //   635: dup2
    //   636: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   641: dup
    //   642: ldc_w 49152
    //   645: iand
    //   646: bipush #14
    //   648: ishr
    //   649: swap
    //   650: iconst_2
    //   651: ishl
    //   652: ior
    //   653: bipush #91
    //   655: iadd
    //   656: sipush #166
    //   659: iadd
    //   660: dup
    //   661: ldc 65504
    //   663: iand
    //   664: iconst_5
    //   665: ishr
    //   666: swap
    //   667: bipush #11
    //   669: ishl
    //   670: ior
    //   671: sipush #159
    //   674: iadd
    //   675: i2c
    //   676: dup
    //   677: dup2_x2
    //   678: pop2
    //   679: dup2_x2
    //   680: dup2_x1
    //   681: pop2
    //   682: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   687: pop
    //   688: ldc_w -1208711363
    //   691: dup
    //   692: ishl
    //   693: iconst_1
    //   694: ior
    //   695: ldc_w 315810487
    //   698: iand
    //   699: iadd
    //   700: swap
    //   701: goto -> 468
    //   704: swap
    //   705: ldc_w 950932042
    //   708: ldc_w -1170315058
    //   711: isub
    //   712: ldc_w 2121247103
    //   715: ixor
    //   716: dup2
    //   717: if_icmpge -> 979
    //   720: pop
    //   721: dup2
    //   722: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   727: bipush #27
    //   729: iadd
    //   730: dup
    //   731: ldc_w 65520
    //   734: iand
    //   735: iconst_4
    //   736: ishr
    //   737: swap
    //   738: bipush #12
    //   740: ishl
    //   741: ior
    //   742: sipush #186
    //   745: ixor
    //   746: dup
    //   747: ldc_w 65024
    //   750: iand
    //   751: bipush #9
    //   753: ishr
    //   754: swap
    //   755: bipush #7
    //   757: ishl
    //   758: ior
    //   759: bipush #73
    //   761: isub
    //   762: i2c
    //   763: dup
    //   764: dup2_x2
    //   765: pop2
    //   766: dup2_x2
    //   767: dup2_x1
    //   768: pop2
    //   769: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   774: pop
    //   775: ldc_w 1943670136
    //   778: dup
    //   779: ishr
    //   780: bipush #114
    //   782: ixor
    //   783: iadd
    //   784: swap
    //   785: goto -> 275
    //   788: swap
    //   789: ldc_w 1895625437
    //   792: ldc_w 616413497
    //   795: isub
    //   796: ldc_w 1279211943
    //   799: ixor
    //   800: dup2
    //   801: if_icmpge -> 875
    //   804: pop
    //   805: dup2
    //   806: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   811: sipush #251
    //   814: ixor
    //   815: dup
    //   816: ldc_w 32768
    //   819: iand
    //   820: bipush #15
    //   822: ishr
    //   823: swap
    //   824: iconst_1
    //   825: ishl
    //   826: ior
    //   827: dup
    //   828: ldc_w 65024
    //   831: iand
    //   832: bipush #9
    //   834: ishr
    //   835: swap
    //   836: bipush #7
    //   838: ishl
    //   839: ior
    //   840: bipush #127
    //   842: isub
    //   843: sipush #249
    //   846: ixor
    //   847: i2c
    //   848: dup
    //   849: dup2_x2
    //   850: pop2
    //   851: dup2_x2
    //   852: dup2_x1
    //   853: pop2
    //   854: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   859: pop
    //   860: ldc_w 294808633
    //   863: ldc_w -1414574666
    //   866: ishr
    //   867: bipush #71
    //   869: ixor
    //   870: iadd
    //   871: swap
    //   872: goto -> 788
    //   875: pop2
    //   876: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   881: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   886: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   891: areturn
    //   892: aload_2
    //   893: iconst_0
    //   894: bipush #12
    //   896: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/String;
    //   901: astore_3
    //   902: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   907: checkcast java/lang/StringBuilder
    //   910: aload_3
    //   911: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   916: ldc_w -1759205237
    //   919: ldc_w 1267245220
    //   922: ixor
    //   923: iconst_0
    //   924: ior
    //   925: ldc_w 591619024
    //   928: iand
    //   929: ldc_w '固固固'
    //   932: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   937: checkcast java/lang/StringBuilder
    //   940: goto -> 788
    //   943: ldc_w -1827560567
    //   946: ldc_w -908911604
    //   949: ior
    //   950: ldc_w 740610083
    //   953: ior
    //   954: ldc_w 1877399731
    //   957: iand
    //   958: istore #5
    //   960: goto -> 340
    //   963: ldc_w 586990077
    //   966: ldc_w 1023654749
    //   969: ior
    //   970: ldc_w -1822740023
    //   973: ixor
    //   974: istore #5
    //   976: goto -> 289
    //   979: ldc_w 473357866
    //   982: ldc_w 196145645
    //   985: iushr
    //   986: ldc_w -848350302
    //   989: ixor
    //   990: istore #5
    //   992: goto -> 340
  }
  
  public void yr(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 71
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   10: aload_1
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;DD)Z
    //   21: ifeq -> 62
    //   24: aload_1
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   30: ifne -> 62
    //   33: aload_0
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   39: aload_0
    //   40: aload_0
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)Lfpb;
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   51: checkcast ie
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   59: goto -> 62
    //   62: aload_0
    //   63: aload_1
    //   64: iload_2
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   70: return
    //   71: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1299
    //   3: i2c
    //   4: goto -> 290
    //   7: dup
    //   8: ldc_w 65532
    //   11: goto -> 1275
    //   14: pop
    //   15: goto -> 562
    //   18: ldc_w 1481258557
    //   21: goto -> 286
    //   24: ldc_w 1338173688
    //   27: goto -> 849
    //   30: bipush #14
    //   32: ishr
    //   33: goto -> 97
    //   36: sipush #162
    //   39: isub
    //   40: goto -> 988
    //   43: ldc_w 506494321
    //   46: goto -> 1048
    //   49: ldc_w 605189001
    //   52: goto -> 80
    //   55: dup2_x2
    //   56: pop2
    //   57: dup2_x2
    //   58: dup2_x1
    //   59: pop2
    //   60: invokevirtual setCharAt : (IC)V
    //   63: goto -> 1230
    //   66: ishr
    //   67: swap
    //   68: iconst_4
    //   69: goto -> 1016
    //   72: getstatic fn.jqv : [Ljava/lang/invoke/MethodHandle;
    //   75: iload #10
    //   77: goto -> 1042
    //   80: isub
    //   81: goto -> 635
    //   84: ldc_w 1390673533
    //   87: goto -> 140
    //   90: ldc_w 49152
    //   93: iand
    //   94: goto -> 30
    //   97: swap
    //   98: iconst_2
    //   99: ishl
    //   100: ior
    //   101: goto -> 886
    //   104: iadd
    //   105: goto -> 417
    //   108: swap
    //   109: dup
    //   110: invokevirtual length : ()I
    //   113: swap
    //   114: dup_x2
    //   115: pop
    //   116: goto -> 1291
    //   119: iand
    //   120: iconst_0
    //   121: goto -> 744
    //   124: ixor
    //   125: goto -> 1213
    //   128: iand
    //   129: iconst_0
    //   130: goto -> 479
    //   133: dup
    //   134: ldc_w 65024
    //   137: goto -> 1027
    //   140: isub
    //   141: goto -> 826
    //   144: ishr
    //   145: swap
    //   146: bipush #7
    //   148: goto -> 404
    //   151: ixor
    //   152: goto -> 709
    //   155: swap
    //   156: bipush #11
    //   158: ishl
    //   159: ior
    //   160: goto -> 1151
    //   163: isub
    //   164: goto -> 1092
    //   167: ishr
    //   168: swap
    //   169: iconst_5
    //   170: goto -> 669
    //   173: iand
    //   174: bipush #7
    //   176: goto -> 1179
    //   179: ishl
    //   180: ior
    //   181: goto -> 939
    //   184: ishl
    //   185: ior
    //   186: goto -> 952
    //   189: iand
    //   190: bipush #15
    //   192: goto -> 623
    //   195: sipush #189
    //   198: isub
    //   199: goto -> 318
    //   202: dup
    //   203: goto -> 533
    //   206: aload_2
    //   207: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   210: goto -> 864
    //   213: aload_0
    //   214: aload #7
    //   216: aload #5
    //   218: aload #6
    //   220: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   223: goto -> 1327
    //   226: ldc_w 1899485511
    //   229: goto -> 1313
    //   232: iadd
    //   233: goto -> 874
    //   236: ldc_w 570477970
    //   239: goto -> 811
    //   242: dup
    //   243: ldc_w 32768
    //   246: goto -> 189
    //   249: isub
    //   250: goto -> 1021
    //   253: dup
    //   254: ldc_w 61440
    //   257: goto -> 1168
    //   260: bipush #103
    //   262: isub
    //   263: goto -> 3
    //   266: iadd
    //   267: goto -> 815
    //   270: iconst_1
    //   271: ior
    //   272: goto -> 382
    //   275: aload_0
    //   276: aload #7
    //   278: aload #6
    //   280: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   283: goto -> 1327
    //   286: isub
    //   287: goto -> 356
    //   290: dup
    //   291: dup2_x2
    //   292: pop2
    //   293: dup2_x2
    //   294: dup2_x1
    //   295: pop2
    //   296: invokevirtual setCharAt : (IC)V
    //   299: goto -> 736
    //   302: iand
    //   303: goto -> 1060
    //   306: ldc_w 117383745
    //   309: goto -> 1309
    //   312: ldc_w -1960365409
    //   315: goto -> 1052
    //   318: dup
    //   319: ldc_w 57344
    //   322: goto -> 1343
    //   325: ishr
    //   326: swap
    //   327: bipush #13
    //   329: goto -> 179
    //   332: sipush #199
    //   335: ixor
    //   336: goto -> 242
    //   339: iand
    //   340: bipush #9
    //   342: goto -> 144
    //   345: ldc_w -1964082372
    //   348: ixor
    //   349: goto -> 725
    //   352: isub
    //   353: goto -> 43
    //   356: ldc_w 1390673533
    //   359: goto -> 352
    //   362: ldc_w 315141214
    //   365: goto -> 151
    //   368: ishl
    //   369: ior
    //   370: goto -> 253
    //   373: ldc_w 1593305715
    //   376: goto -> 1117
    //   379: goto -> 725
    //   382: ldc_w 874054657
    //   385: iand
    //   386: goto -> 232
    //   389: ishl
    //   390: ior
    //   391: goto -> 674
    //   394: aaload
    //   395: goto -> 589
    //   398: ldc_w 1199487082
    //   401: goto -> 409
    //   404: ishl
    //   405: ior
    //   406: goto -> 1271
    //   409: ixor
    //   410: goto -> 49
    //   413: i2c
    //   414: goto -> 202
    //   417: lookupswitch default -> 1134, 172121235 -> 1355, 1316136149 -> 275, 1584361655 -> 1385, 1723733994 -> 213, 2075967804 -> 213
    //   468: ldc_w -770139578
    //   471: iushr
    //   472: goto -> 758
    //   475: iconst_0
    //   476: goto -> 1033
    //   479: ishr
    //   480: swap
    //   481: bipush #16
    //   483: goto -> 184
    //   486: ldc_w 1113221043
    //   489: goto -> 104
    //   492: iadd
    //   493: goto -> 306
    //   496: ishl
    //   497: ior
    //   498: goto -> 332
    //   501: aload_3
    //   502: iconst_0
    //   503: aaload
    //   504: checkcast java/lang/Integer
    //   507: invokevirtual intValue : ()I
    //   510: istore #4
    //   512: aload_3
    //   513: iconst_1
    //   514: aaload
    //   515: checkcast java/lang/String
    //   518: new java/lang/StringBuilder
    //   521: dup
    //   522: dup2_x1
    //   523: pop2
    //   524: invokespecial <init> : (Ljava/lang/String;)V
    //   527: ldc_w -1874363370
    //   530: goto -> 980
    //   533: dup2_x2
    //   534: pop2
    //   535: dup2_x2
    //   536: dup2_x1
    //   537: pop2
    //   538: invokevirtual setCharAt : (IC)V
    //   541: goto -> 596
    //   544: dup
    //   545: ldc_w 65024
    //   548: goto -> 339
    //   551: dup
    //   552: goto -> 1102
    //   555: ldc_w 1423444065
    //   558: iand
    //   559: goto -> 1226
    //   562: dup2
    //   563: invokevirtual charAt : (I)C
    //   566: goto -> 853
    //   569: pop2
    //   570: invokevirtual toString : ()Ljava/lang/String;
    //   573: iconst_0
    //   574: ldc fn
    //   576: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   579: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   582: astore #7
    //   584: iload #4
    //   586: goto -> 769
    //   589: dup
    //   590: ifnonnull -> 1327
    //   593: goto -> 644
    //   596: pop
    //   597: goto -> 1375
    //   600: dup2
    //   601: invokevirtual charAt : (I)C
    //   604: goto -> 551
    //   607: ldc_w 234061469
    //   610: goto -> 1012
    //   613: dup2
    //   614: goto -> 1207
    //   617: iand
    //   618: bipush #10
    //   620: goto -> 1085
    //   623: ishr
    //   624: swap
    //   625: iconst_1
    //   626: goto -> 969
    //   629: ldc_w 1703290905
    //   632: goto -> 1267
    //   635: ldc_w 1638783010
    //   638: goto -> 266
    //   641: goto -> 1060
    //   644: pop
    //   645: goto -> 501
    //   648: ldc_w 427453561
    //   651: swap
    //   652: iadd
    //   653: goto -> 345
    //   656: isub
    //   657: goto -> 394
    //   660: ishl
    //   661: ior
    //   662: goto -> 1337
    //   665: pop
    //   666: goto -> 600
    //   669: ishl
    //   670: ior
    //   671: goto -> 544
    //   674: bipush #39
    //   676: ixor
    //   677: goto -> 799
    //   680: ixor
    //   681: goto -> 18
    //   684: dup
    //   685: ldc_w 61440
    //   688: goto -> 1162
    //   691: ishr
    //   692: swap
    //   693: iconst_4
    //   694: goto -> 720
    //   697: ldc_w 5067406
    //   700: goto -> 302
    //   703: ishr
    //   704: swap
    //   705: iconst_3
    //   706: goto -> 368
    //   709: ldc_w 963624876
    //   712: goto -> 1081
    //   715: ishl
    //   716: ior
    //   717: goto -> 843
    //   720: ishl
    //   721: ior
    //   722: goto -> 781
    //   725: swap
    //   726: dup
    //   727: invokevirtual length : ()I
    //   730: swap
    //   731: dup_x2
    //   732: pop
    //   733: goto -> 860
    //   736: pop
    //   737: goto -> 312
    //   740: iadd
    //   741: goto -> 629
    //   744: ishr
    //   745: swap
    //   746: bipush #16
    //   748: goto -> 928
    //   751: ishr
    //   752: swap
    //   753: bipush #7
    //   755: goto -> 496
    //   758: iconst_1
    //   759: ior
    //   760: goto -> 832
    //   763: ldc_w 948200800
    //   766: goto -> 1098
    //   769: ldc_w 1137956163
    //   772: goto -> 1071
    //   775: ldc_w 1703290905
    //   778: goto -> 1381
    //   781: dup
    //   782: ldc_w 65535
    //   785: goto -> 119
    //   788: dup
    //   789: ldc_w 65024
    //   792: goto -> 1398
    //   795: iand
    //   796: goto -> 475
    //   799: bipush #127
    //   801: ixor
    //   802: goto -> 260
    //   805: ldc_w 807778106
    //   808: goto -> 492
    //   811: ixor
    //   812: goto -> 995
    //   815: ldc_w 1641266308
    //   818: goto -> 1295
    //   821: iand
    //   822: iconst_3
    //   823: goto -> 325
    //   826: ldc_w 506494321
    //   829: goto -> 163
    //   832: ldc_w 872514593
    //   835: iand
    //   836: goto -> 839
    //   839: iadd
    //   840: goto -> 641
    //   843: bipush #51
    //   845: ixor
    //   846: goto -> 413
    //   849: isub
    //   850: goto -> 1112
    //   853: sipush #215
    //   856: ixor
    //   857: goto -> 195
    //   860: dup2
    //   861: goto -> 974
    //   864: astore_0
    //   865: new java/lang/invoke/MutableCallSite
    //   868: dup
    //   869: aload_0
    //   870: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   873: areturn
    //   874: goto -> 108
    //   877: dup
    //   878: goto -> 55
    //   881: iconst_1
    //   882: ior
    //   883: goto -> 555
    //   886: sipush #226
    //   889: isub
    //   890: goto -> 133
    //   893: pop2
    //   894: invokevirtual toString : ()Ljava/lang/String;
    //   897: ldc fn
    //   899: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   902: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   905: astore #6
    //   907: aload_3
    //   908: iconst_3
    //   909: aaload
    //   910: checkcast java/lang/String
    //   913: new java/lang/StringBuilder
    //   916: dup
    //   917: dup2_x1
    //   918: pop2
    //   919: invokespecial <init> : (Ljava/lang/String;)V
    //   922: ldc_w 1903431363
    //   925: goto -> 648
    //   928: ishl
    //   929: ior
    //   930: goto -> 1186
    //   933: ldc_w 728284499
    //   936: goto -> 795
    //   939: bipush #100
    //   941: isub
    //   942: goto -> 945
    //   945: sipush #145
    //   948: ixor
    //   949: goto -> 788
    //   952: sipush #180
    //   955: iadd
    //   956: goto -> 684
    //   959: ldc_w 1338173688
    //   962: goto -> 656
    //   965: isub
    //   966: goto -> 84
    //   969: ishl
    //   970: ior
    //   971: goto -> 1005
    //   974: if_icmpge -> 569
    //   977: goto -> 14
    //   980: ldc_w 365851205
    //   983: swap
    //   984: ishl
    //   985: goto -> 1127
    //   988: dup
    //   989: ldc_w 63488
    //   992: goto -> 1121
    //   995: ldc_w 1481258557
    //   998: goto -> 965
    //   1001: dup
    //   1002: goto -> 90
    //   1005: dup
    //   1006: ldc_w 65528
    //   1009: goto -> 821
    //   1012: ixor
    //   1013: goto -> 236
    //   1016: ishl
    //   1017: ior
    //   1018: goto -> 1280
    //   1021: ldc_w 234061469
    //   1024: goto -> 1158
    //   1027: iand
    //   1028: bipush #9
    //   1030: goto -> 751
    //   1033: ior
    //   1034: goto -> 697
    //   1037: ishl
    //   1038: ior
    //   1039: goto -> 1349
    //   1042: ldc_w 315141214
    //   1045: goto -> 124
    //   1048: isub
    //   1049: goto -> 373
    //   1052: ldc_w -1587827977
    //   1055: dup2
    //   1056: iand
    //   1057: goto -> 1174
    //   1060: swap
    //   1061: dup
    //   1062: invokevirtual length : ()I
    //   1065: swap
    //   1066: dup_x2
    //   1067: pop
    //   1068: goto -> 613
    //   1071: iadd
    //   1072: goto -> 805
    //   1075: if_icmpge -> 1240
    //   1078: goto -> 665
    //   1081: isub
    //   1082: goto -> 607
    //   1085: ishr
    //   1086: swap
    //   1087: bipush #6
    //   1089: goto -> 660
    //   1092: ldc_w 1593305715
    //   1095: goto -> 740
    //   1098: iadd
    //   1099: goto -> 1234
    //   1102: ldc 65504
    //   1104: iand
    //   1105: goto -> 1370
    //   1108: pop
    //   1109: goto -> 1302
    //   1112: swap
    //   1113: aastore
    //   1114: goto -> 206
    //   1117: iadd
    //   1118: goto -> 775
    //   1121: iand
    //   1122: bipush #11
    //   1124: goto -> 167
    //   1127: ldc_w -1858076672
    //   1130: ixor
    //   1131: goto -> 108
    //   1134: new java/lang/UnsupportedOperationException
    //   1137: dup
    //   1138: ldc_w 'Unsupported handle type!'
    //   1141: invokespecial <init> : (Ljava/lang/String;)V
    //   1144: athrow
    //   1145: ldc_w 570477970
    //   1148: goto -> 680
    //   1151: dup
    //   1152: ldc_w 65535
    //   1155: goto -> 128
    //   1158: ixor
    //   1159: goto -> 1145
    //   1162: iand
    //   1163: bipush #12
    //   1165: goto -> 691
    //   1168: iand
    //   1169: bipush #12
    //   1171: goto -> 66
    //   1174: ishl
    //   1175: ishr
    //   1176: goto -> 881
    //   1179: ishr
    //   1180: swap
    //   1181: bipush #9
    //   1183: goto -> 1037
    //   1186: dup
    //   1187: ldc_w 65408
    //   1190: goto -> 173
    //   1193: aload_3
    //   1194: iconst_4
    //   1195: aaload
    //   1196: checkcast java/lang/Integer
    //   1199: invokevirtual intValue : ()I
    //   1202: istore #10
    //   1204: goto -> 72
    //   1207: if_icmpge -> 893
    //   1210: goto -> 1108
    //   1213: ldc_w 963624876
    //   1216: goto -> 249
    //   1219: ishr
    //   1220: swap
    //   1221: bipush #7
    //   1223: goto -> 715
    //   1226: iadd
    //   1227: goto -> 379
    //   1230: pop
    //   1231: goto -> 226
    //   1234: ldc_w 982442560
    //   1237: goto -> 1287
    //   1240: pop2
    //   1241: invokevirtual toString : ()Ljava/lang/String;
    //   1244: astore #5
    //   1246: aload_3
    //   1247: iconst_2
    //   1248: aaload
    //   1249: checkcast java/lang/String
    //   1252: new java/lang/StringBuilder
    //   1255: dup
    //   1256: dup2_x1
    //   1257: pop2
    //   1258: invokespecial <init> : (Ljava/lang/String;)V
    //   1261: ldc_w 154438525
    //   1264: goto -> 933
    //   1267: ixor
    //   1268: goto -> 24
    //   1271: i2c
    //   1272: goto -> 877
    //   1275: iand
    //   1276: iconst_2
    //   1277: goto -> 1320
    //   1280: dup
    //   1281: ldc_w 64512
    //   1284: goto -> 617
    //   1287: isub
    //   1288: goto -> 398
    //   1291: dup2
    //   1292: goto -> 1075
    //   1295: isub
    //   1296: goto -> 486
    //   1299: goto -> 1193
    //   1302: dup2
    //   1303: invokevirtual charAt : (I)C
    //   1306: goto -> 1001
    //   1309: ixor
    //   1310: goto -> 763
    //   1313: ldc_w -806813140
    //   1316: iadd
    //   1317: goto -> 270
    //   1320: ishr
    //   1321: swap
    //   1322: bipush #14
    //   1324: goto -> 389
    //   1327: dup
    //   1328: getstatic fn.jqv : [Ljava/lang/invoke/MethodHandle;
    //   1331: swap
    //   1332: iload #10
    //   1334: goto -> 362
    //   1337: bipush #38
    //   1339: iadd
    //   1340: goto -> 7
    //   1343: iand
    //   1344: bipush #13
    //   1346: goto -> 703
    //   1349: bipush #126
    //   1351: isub
    //   1352: goto -> 36
    //   1355: aload_0
    //   1356: aload #7
    //   1358: aload #5
    //   1360: aload #6
    //   1362: ldc fn
    //   1364: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1367: goto -> 1327
    //   1370: iconst_5
    //   1371: ishr
    //   1372: goto -> 155
    //   1375: ldc_w -40847476
    //   1378: goto -> 468
    //   1381: ixor
    //   1382: goto -> 959
    //   1385: aload_0
    //   1386: aload #7
    //   1388: aload #5
    //   1390: aload #6
    //   1392: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1395: goto -> 1327
    //   1398: iand
    //   1399: bipush #9
    //   1401: goto -> 1219
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 780
    //   3: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   6: goto -> 315
    //   9: dup2_x2
    //   10: pop2
    //   11: dup2_x2
    //   12: dup2_x1
    //   13: pop2
    //   14: invokevirtual setCharAt : (IC)V
    //   17: goto -> 1358
    //   20: ldc_w 1054535728
    //   23: goto -> 524
    //   26: ldc_w 2052363529
    //   29: goto -> 520
    //   32: pop
    //   33: goto -> 1105
    //   36: iconst_5
    //   37: goto -> 1068
    //   40: ixor
    //   41: goto -> 908
    //   44: iand
    //   45: bipush #14
    //   47: goto -> 1368
    //   50: iand
    //   51: bipush #16
    //   53: goto -> 1030
    //   56: ldc_w 635186037
    //   59: goto -> 107
    //   62: ldc_w 1928709554
    //   65: goto -> 647
    //   68: swap
    //   69: dup
    //   70: invokevirtual length : ()I
    //   73: swap
    //   74: dup_x2
    //   75: pop
    //   76: goto -> 1326
    //   79: ldc_w -930784356
    //   82: goto -> 354
    //   85: isub
    //   86: goto -> 1140
    //   89: iadd
    //   90: goto -> 1350
    //   93: iconst_4
    //   94: ixor
    //   95: goto -> 881
    //   98: iand
    //   99: iconst_2
    //   100: goto -> 302
    //   103: dup
    //   104: goto -> 887
    //   107: iadd
    //   108: goto -> 1099
    //   111: ldc_w 473724500
    //   114: goto -> 975
    //   117: dup
    //   118: ifnonnull -> 315
    //   121: goto -> 1161
    //   124: dup
    //   125: getstatic fn.jqv : [Ljava/lang/invoke/MethodHandle;
    //   128: swap
    //   129: iload #10
    //   131: goto -> 334
    //   134: sipush #177
    //   137: goto -> 378
    //   140: dup
    //   141: goto -> 194
    //   144: ldc_w 635186037
    //   147: goto -> 1390
    //   150: bipush #62
    //   152: iadd
    //   153: goto -> 1311
    //   156: ldc_w -2011334805
    //   159: iushr
    //   160: goto -> 346
    //   163: isub
    //   164: goto -> 284
    //   167: iadd
    //   168: goto -> 919
    //   171: ldc_w 1027161195
    //   174: goto -> 1079
    //   177: ldc_w 49152
    //   180: iand
    //   181: goto -> 1290
    //   184: ldc_w 1151268616
    //   187: goto -> 1172
    //   190: isub
    //   191: goto -> 56
    //   194: ldc_w 65528
    //   197: goto -> 1026
    //   200: iconst_1
    //   201: ior
    //   202: goto -> 1211
    //   205: aload_3
    //   206: iconst_0
    //   207: aaload
    //   208: checkcast java/lang/Integer
    //   211: invokevirtual intValue : ()I
    //   214: istore #4
    //   216: aload_3
    //   217: iconst_1
    //   218: aaload
    //   219: checkcast java/lang/String
    //   222: new java/lang/StringBuilder
    //   225: dup
    //   226: dup2_x1
    //   227: pop2
    //   228: invokespecial <init> : (Ljava/lang/String;)V
    //   231: ldc_w 192885364
    //   234: goto -> 1124
    //   237: ldc_w -545259908
    //   240: goto -> 408
    //   243: dup
    //   244: ldc_w 65532
    //   247: goto -> 98
    //   250: dup
    //   251: iconst_0
    //   252: goto -> 50
    //   255: ldc_w 353859712
    //   258: goto -> 85
    //   261: nop
    //   262: nop
    //   263: nop
    //   264: nop
    //   265: nop
    //   266: athrow
    //   267: bipush #93
    //   269: iadd
    //   270: goto -> 1256
    //   273: ior
    //   274: goto -> 323
    //   277: ldc_w 1950875781
    //   280: iand
    //   281: goto -> 503
    //   284: ldc_w 473724500
    //   287: goto -> 1277
    //   290: i2c
    //   291: goto -> 1252
    //   294: iadd
    //   295: goto -> 405
    //   298: isub
    //   299: goto -> 184
    //   302: ishr
    //   303: swap
    //   304: bipush #14
    //   306: goto -> 382
    //   309: ldc_w 1928709554
    //   312: goto -> 1003
    //   315: iload #11
    //   317: ifeq -> 124
    //   320: goto -> 1190
    //   323: bipush #116
    //   325: goto -> 538
    //   328: bipush #25
    //   330: iadd
    //   331: goto -> 398
    //   334: ldc_w 1285428400
    //   337: goto -> 1022
    //   340: if_icmpge -> 470
    //   343: goto -> 661
    //   346: imul
    //   347: goto -> 971
    //   350: ior
    //   351: goto -> 589
    //   354: ldc_w 1747762154
    //   357: goto -> 1095
    //   360: bipush #15
    //   362: iadd
    //   363: goto -> 1016
    //   366: sipush #185
    //   369: ixor
    //   370: goto -> 1269
    //   373: ishl
    //   374: ior
    //   375: goto -> 360
    //   378: iadd
    //   379: goto -> 140
    //   382: ishl
    //   383: ior
    //   384: goto -> 991
    //   387: new java/lang/UnsupportedOperationException
    //   390: dup
    //   391: ldc_w 'Unsupported handle type!'
    //   394: invokespecial <init> : (Ljava/lang/String;)V
    //   397: athrow
    //   398: sipush #168
    //   401: iadd
    //   402: goto -> 1117
    //   405: goto -> 68
    //   408: ixor
    //   409: goto -> 952
    //   412: swap
    //   413: iconst_2
    //   414: ishl
    //   415: ior
    //   416: goto -> 93
    //   419: dup2
    //   420: goto -> 340
    //   423: lookupswitch default -> 387, 296737711 -> 1380, 857144228 -> 1362, 1609629131 -> 859, 1759870159 -> 3
    //   464: ldc_w 65408
    //   467: goto -> 1273
    //   470: pop2
    //   471: invokevirtual toString : ()Ljava/lang/String;
    //   474: astore #5
    //   476: aload_3
    //   477: iconst_2
    //   478: aaload
    //   479: checkcast java/lang/String
    //   482: new java/lang/StringBuilder
    //   485: dup
    //   486: dup2_x1
    //   487: pop2
    //   488: invokespecial <init> : (Ljava/lang/String;)V
    //   491: ldc_w 573356215
    //   494: goto -> 696
    //   497: ldc_w 1740774023
    //   500: goto -> 298
    //   503: iadd
    //   504: goto -> 901
    //   507: dup2
    //   508: invokevirtual charAt : (I)C
    //   511: goto -> 643
    //   514: if_icmpge -> 802
    //   517: goto -> 606
    //   520: ixor
    //   521: goto -> 1231
    //   524: iadd
    //   525: goto -> 675
    //   528: ishl
    //   529: ior
    //   530: goto -> 250
    //   533: iand
    //   534: iconst_4
    //   535: goto -> 925
    //   538: ixor
    //   539: goto -> 134
    //   542: goto -> 205
    //   545: ldc_w 1159343438
    //   548: goto -> 1401
    //   551: i2c
    //   552: goto -> 1296
    //   555: ldc_w 1998415514
    //   558: goto -> 932
    //   561: iconst_1
    //   562: goto -> 570
    //   565: ldc 65504
    //   567: goto -> 1334
    //   570: ior
    //   571: goto -> 774
    //   574: ldc_w 1243916159
    //   577: goto -> 1064
    //   580: pop
    //   581: goto -> 79
    //   584: ishl
    //   585: ior
    //   586: goto -> 150
    //   589: ldc_w 1375767594
    //   592: goto -> 855
    //   595: isub
    //   596: goto -> 1225
    //   599: aload_2
    //   600: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   603: goto -> 720
    //   606: pop
    //   607: goto -> 894
    //   610: pop2
    //   611: invokevirtual toString : ()Ljava/lang/String;
    //   614: ldc fn
    //   616: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   619: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   622: invokevirtual returnType : ()Ljava/lang/Class;
    //   625: astore #7
    //   627: aload_0
    //   628: aload #6
    //   630: aload #5
    //   632: aload #7
    //   634: iload #4
    //   636: goto -> 555
    //   639: iadd
    //   640: goto -> 1374
    //   643: dup
    //   644: goto -> 177
    //   647: iadd
    //   648: goto -> 1089
    //   651: sipush #200
    //   654: goto -> 1286
    //   657: isub
    //   658: goto -> 309
    //   661: pop
    //   662: goto -> 507
    //   665: iand
    //   666: iconst_0
    //   667: goto -> 783
    //   670: dup
    //   671: iushr
    //   672: goto -> 769
    //   675: aaload
    //   676: goto -> 117
    //   679: iconst_0
    //   680: istore #11
    //   682: aload_3
    //   683: iconst_4
    //   684: aaload
    //   685: checkcast java/lang/Integer
    //   688: invokevirtual intValue : ()I
    //   691: istore #10
    //   693: goto -> 1044
    //   696: ldc_w 1345091305
    //   699: goto -> 595
    //   702: ldc_w 72477573
    //   705: goto -> 1394
    //   708: ldc_w 1826417487
    //   711: goto -> 1036
    //   714: bipush #11
    //   716: ishr
    //   717: goto -> 796
    //   720: astore_0
    //   721: new java/lang/invoke/MutableCallSite
    //   724: dup
    //   725: aload_0
    //   726: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   729: areturn
    //   730: pop
    //   731: goto -> 1134
    //   734: ldc_w 1054535728
    //   737: goto -> 838
    //   740: ixor
    //   741: goto -> 1150
    //   744: ior
    //   745: goto -> 946
    //   748: dup2
    //   749: goto -> 514
    //   752: ishl
    //   753: goto -> 273
    //   756: ishr
    //   757: swap
    //   758: bipush #11
    //   760: goto -> 528
    //   763: sipush #173
    //   766: goto -> 936
    //   769: iconst_1
    //   770: ior
    //   771: goto -> 277
    //   774: ldc_w 18566663
    //   777: goto -> 1012
    //   780: goto -> 679
    //   783: ishr
    //   784: swap
    //   785: bipush #16
    //   787: goto -> 584
    //   790: ldc_w 398691496
    //   793: goto -> 967
    //   796: swap
    //   797: iconst_5
    //   798: ishl
    //   799: goto -> 744
    //   802: pop2
    //   803: invokevirtual toString : ()Ljava/lang/String;
    //   806: iconst_0
    //   807: ldc fn
    //   809: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   812: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   815: astore #6
    //   817: aload_3
    //   818: iconst_3
    //   819: aaload
    //   820: checkcast java/lang/String
    //   823: new java/lang/StringBuilder
    //   826: dup
    //   827: dup2_x1
    //   828: pop2
    //   829: invokespecial <init> : (Ljava/lang/String;)V
    //   832: ldc_w -2068792496
    //   835: goto -> 1263
    //   838: iadd
    //   839: goto -> 1338
    //   842: if_icmpge -> 610
    //   845: goto -> 32
    //   848: ishr
    //   849: swap
    //   850: bipush #13
    //   852: goto -> 1300
    //   855: iand
    //   856: goto -> 68
    //   859: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   862: goto -> 315
    //   865: ishl
    //   866: goto -> 1322
    //   869: dup
    //   870: dup2_x2
    //   871: pop2
    //   872: dup2_x2
    //   873: dup2_x1
    //   874: pop2
    //   875: invokevirtual setCharAt : (IC)V
    //   878: goto -> 730
    //   881: bipush #47
    //   883: isub
    //   884: goto -> 267
    //   887: ldc_w 63488
    //   890: iand
    //   891: goto -> 714
    //   894: dup2
    //   895: invokevirtual charAt : (I)C
    //   898: goto -> 1343
    //   901: goto -> 1150
    //   904: iconst_3
    //   905: goto -> 848
    //   908: ldc_w 2052363529
    //   911: goto -> 1237
    //   914: ishl
    //   915: ior
    //   916: goto -> 290
    //   919: ldc_w 1461563527
    //   922: goto -> 1248
    //   925: ishr
    //   926: swap
    //   927: bipush #12
    //   929: goto -> 1281
    //   932: iadd
    //   933: goto -> 171
    //   936: iadd
    //   937: goto -> 1185
    //   940: ldc_w 1679277881
    //   943: goto -> 639
    //   946: sipush #238
    //   949: goto -> 1181
    //   952: swap
    //   953: dup
    //   954: invokevirtual length : ()I
    //   957: swap
    //   958: dup_x2
    //   959: pop
    //   960: goto -> 419
    //   963: iadd
    //   964: goto -> 497
    //   967: isub
    //   968: goto -> 144
    //   971: iconst_0
    //   972: goto -> 350
    //   975: isub
    //   976: goto -> 20
    //   979: dup
    //   980: ldc 65504
    //   982: goto -> 1007
    //   985: ldc_w 803233960
    //   988: goto -> 1318
    //   991: dup
    //   992: ldc_w 65535
    //   995: goto -> 665
    //   998: iand
    //   999: iconst_4
    //   1000: goto -> 1241
    //   1003: iadd
    //   1004: goto -> 790
    //   1007: iand
    //   1008: iconst_5
    //   1009: goto -> 756
    //   1012: iand
    //   1013: goto -> 294
    //   1016: bipush #60
    //   1018: ixor
    //   1019: goto -> 979
    //   1022: ixor
    //   1023: goto -> 26
    //   1026: iand
    //   1027: goto -> 904
    //   1030: ishr
    //   1031: swap
    //   1032: iconst_0
    //   1033: goto -> 1112
    //   1036: iadd
    //   1037: goto -> 574
    //   1040: isub
    //   1041: goto -> 111
    //   1044: getstatic fn.jqv : [Ljava/lang/invoke/MethodHandle;
    //   1047: iload #10
    //   1049: goto -> 1083
    //   1052: iand
    //   1053: bipush #10
    //   1055: goto -> 1218
    //   1058: ldc_w 2022134329
    //   1061: goto -> 1040
    //   1064: ixor
    //   1065: goto -> 985
    //   1068: ishr
    //   1069: swap
    //   1070: bipush #11
    //   1072: goto -> 752
    //   1075: dup
    //   1076: goto -> 565
    //   1079: isub
    //   1080: goto -> 545
    //   1083: ldc_w 1285428400
    //   1086: goto -> 40
    //   1089: ldc_w 398691496
    //   1092: goto -> 190
    //   1095: imul
    //   1096: goto -> 561
    //   1099: ldc_w 2022134329
    //   1102: goto -> 163
    //   1105: dup2
    //   1106: invokevirtual charAt : (I)C
    //   1109: goto -> 103
    //   1112: ishl
    //   1113: ior
    //   1114: goto -> 1165
    //   1117: dup
    //   1118: ldc_w 64512
    //   1121: goto -> 1052
    //   1124: ldc_w -548286852
    //   1127: goto -> 1146
    //   1130: dup
    //   1131: goto -> 464
    //   1134: ldc_w -1458604636
    //   1137: goto -> 670
    //   1140: ldc_w 2051861561
    //   1143: goto -> 963
    //   1146: ior
    //   1147: goto -> 237
    //   1150: swap
    //   1151: dup
    //   1152: invokevirtual length : ()I
    //   1155: swap
    //   1156: dup_x2
    //   1157: pop
    //   1158: goto -> 748
    //   1161: pop
    //   1162: goto -> 542
    //   1165: dup
    //   1166: ldc_w 65520
    //   1169: goto -> 998
    //   1172: iadd
    //   1173: goto -> 423
    //   1176: bipush #7
    //   1178: goto -> 1304
    //   1181: isub
    //   1182: goto -> 763
    //   1185: bipush #28
    //   1187: goto -> 1386
    //   1190: goto -> 599
    //   1193: dup
    //   1194: ldc_w 65520
    //   1197: goto -> 533
    //   1200: dup2_x2
    //   1201: pop2
    //   1202: dup2_x2
    //   1203: dup2_x1
    //   1204: pop2
    //   1205: invokevirtual setCharAt : (IC)V
    //   1208: goto -> 580
    //   1211: ldc_w 1375773867
    //   1214: iand
    //   1215: goto -> 89
    //   1218: ishr
    //   1219: swap
    //   1220: bipush #6
    //   1222: goto -> 1353
    //   1225: ldc_w -771735090
    //   1228: goto -> 740
    //   1231: ldc_w 1679277881
    //   1234: goto -> 167
    //   1237: ixor
    //   1238: goto -> 940
    //   1241: ishr
    //   1242: swap
    //   1243: bipush #12
    //   1245: goto -> 914
    //   1248: isub
    //   1249: goto -> 62
    //   1252: dup
    //   1253: goto -> 9
    //   1256: dup
    //   1257: ldc_w 49152
    //   1260: goto -> 44
    //   1263: ldc_w 977587611
    //   1266: goto -> 156
    //   1269: i2c
    //   1270: goto -> 869
    //   1273: iand
    //   1274: goto -> 1176
    //   1277: isub
    //   1278: goto -> 734
    //   1281: ishl
    //   1282: ior
    //   1283: goto -> 328
    //   1286: ixor
    //   1287: goto -> 1130
    //   1290: bipush #14
    //   1292: ishr
    //   1293: goto -> 412
    //   1296: dup
    //   1297: goto -> 1200
    //   1300: ishl
    //   1301: goto -> 1330
    //   1304: ishr
    //   1305: swap
    //   1306: bipush #9
    //   1308: goto -> 865
    //   1311: sipush #242
    //   1314: ixor
    //   1315: goto -> 1193
    //   1318: ixor
    //   1319: goto -> 255
    //   1322: ior
    //   1323: goto -> 551
    //   1326: dup2
    //   1327: goto -> 842
    //   1330: ior
    //   1331: goto -> 651
    //   1334: iand
    //   1335: goto -> 36
    //   1338: swap
    //   1339: aastore
    //   1340: goto -> 599
    //   1343: sipush #210
    //   1346: ixor
    //   1347: goto -> 243
    //   1350: goto -> 952
    //   1353: ishl
    //   1354: ior
    //   1355: goto -> 366
    //   1358: pop
    //   1359: goto -> 702
    //   1362: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1365: goto -> 315
    //   1368: ishr
    //   1369: swap
    //   1370: iconst_2
    //   1371: goto -> 373
    //   1374: ldc_w 1461563527
    //   1377: goto -> 657
    //   1380: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1383: goto -> 315
    //   1386: ixor
    //   1387: goto -> 1075
    //   1390: iadd
    //   1391: goto -> 1058
    //   1394: ldc_w -936541628
    //   1397: imul
    //   1398: goto -> 200
    //   1401: ixor
    //   1402: goto -> 708
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\fn.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */