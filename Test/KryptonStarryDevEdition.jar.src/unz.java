import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11909;

public class unz extends wj {
  public lo zsq;
  
  public static final MethodHandle[] vmc = new MethodHandle[1486470676 >>> 212339566 ^ 0x1624E];
  
  public unz(mb parammb, qee paramqee, int paramInt) {
    super(parammb, paramqee, paramInt);
    this.zsq = (lo)paramqee;
  }
  
  public void vk(mv parammv, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 87
    //   6: swap
    //   7: ldc 259551536
    //   9: ldc -215856716
    //   11: ishr
    //   12: sipush #245
    //   15: ixor
    //   16: dup2
    //   17: if_icmpge -> 325
    //   20: pop
    //   21: dup2
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   27: sipush #206
    //   30: ixor
    //   31: dup
    //   32: ldc 32768
    //   34: iand
    //   35: bipush #15
    //   37: ishr
    //   38: swap
    //   39: iconst_1
    //   40: ishl
    //   41: ior
    //   42: bipush #11
    //   44: isub
    //   45: bipush #41
    //   47: isub
    //   48: dup
    //   49: ldc 65532
    //   51: iand
    //   52: iconst_2
    //   53: ishr
    //   54: swap
    //   55: bipush #14
    //   57: ishl
    //   58: ior
    //   59: i2c
    //   60: dup
    //   61: dup2_x2
    //   62: pop2
    //   63: dup2_x2
    //   64: dup2_x1
    //   65: pop2
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   71: pop
    //   72: ldc 585647943
    //   74: ldc 2089695929
    //   76: iadd
    //   77: iconst_1
    //   78: ior
    //   79: ldc 69939
    //   81: iand
    //   82: iadd
    //   83: swap
    //   84: goto -> 6
    //   87: aload_0
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   93: iconst_5
    //   94: iadd
    //   95: istore #5
    //   97: aload_0
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   103: aload_0
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   109: iadd
    //   110: aload_0
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   116: iadd
    //   117: aload_0
    //   118: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   123: iconst_2
    //   124: idiv
    //   125: iadd
    //   126: istore #6
    //   128: iload #6
    //   130: iconst_4
    //   131: isub
    //   132: istore #7
    //   134: aload_0
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;)Llo;
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   150: istore #8
    //   152: aload_0
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)Llo;
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   163: astore #12
    //   165: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   170: checkcast java/lang/StringBuilder
    //   173: aload #12
    //   175: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   180: ldc 867037819
    //   182: ldc -968901651
    //   184: dup
    //   185: ishl
    //   186: iand
    //   187: iconst_0
    //   188: ior
    //   189: ldc -2066724306
    //   191: iand
    //   192: ldc '@'
    //   194: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   199: checkcast java/lang/StringBuilder
    //   202: goto -> 6
    //   205: swap
    //   206: ldc -1835161957
    //   208: ldc -2035166905
    //   210: iadd
    //   211: ldc 424638443
    //   213: ixor
    //   214: dup2
    //   215: if_icmpge -> 291
    //   218: pop
    //   219: dup2
    //   220: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   225: bipush #69
    //   227: ixor
    //   228: dup
    //   229: ldc 61440
    //   231: iand
    //   232: bipush #12
    //   234: ishr
    //   235: swap
    //   236: iconst_4
    //   237: ishl
    //   238: ior
    //   239: dup
    //   240: ldc 65528
    //   242: iand
    //   243: iconst_3
    //   244: ishr
    //   245: swap
    //   246: bipush #13
    //   248: ishl
    //   249: ior
    //   250: bipush #20
    //   252: iadd
    //   253: dup
    //   254: ldc 64512
    //   256: iand
    //   257: bipush #10
    //   259: ishr
    //   260: swap
    //   261: bipush #6
    //   263: ishl
    //   264: ior
    //   265: i2c
    //   266: dup
    //   267: dup2_x2
    //   268: pop2
    //   269: dup2_x2
    //   270: dup2_x1
    //   271: pop2
    //   272: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   277: pop
    //   278: ldc 474910446
    //   280: ldc -250157357
    //   282: imul
    //   283: ldc 1067295275
    //   285: ixor
    //   286: iadd
    //   287: swap
    //   288: goto -> 205
    //   291: pop2
    //   292: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   297: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   302: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   307: dload #10
    //   309: iload #7
    //   311: i2d
    //   312: aload_0
    //   313: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   318: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   323: pop2
    //   324: return
    //   325: pop2
    //   326: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   331: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   341: astore #9
    //   343: aload_1
    //   344: aload #9
    //   346: iload #5
    //   348: i2d
    //   349: iload #7
    //   351: i2d
    //   352: <illegal opcode> JNT : ()Lpw;
    //   357: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   362: pop2
    //   363: iload #5
    //   365: i2d
    //   366: aload_1
    //   367: aload #9
    //   369: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   374: dadd
    //   375: dstore #10
    //   377: aload_1
    //   378: iload #8
    //   380: istore #13
    //   382: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   387: checkcast java/lang/StringBuilder
    //   390: iload #13
    //   392: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   397: ldc -606435872
    //   399: ldc -143998616
    //   401: isub
    //   402: iconst_0
    //   403: ior
    //   404: ldc 303051268
    //   406: iand
    //   407: ldc '㾳즳ힳ즳얳즳잳'
    //   409: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   414: checkcast java/lang/StringBuilder
    //   417: goto -> 205
  }
  
  public void yr(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 62
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   10: aload_1
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;DD)Z
    //   21: ifeq -> 65
    //   24: aload_1
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   30: ifne -> 65
    //   33: aload_0
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   39: aload_0
    //   40: aload_0
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)Llo;
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   51: checkcast ka
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   59: goto -> 65
    //   62: goto -> 3
    //   65: aload_0
    //   66: aload_1
    //   67: iload_2
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   73: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 292
    //   3: ior
    //   4: goto -> 12
    //   7: bipush #18
    //   9: goto -> 575
    //   12: sipush #171
    //   15: goto -> 955
    //   18: pop
    //   19: goto -> 1067
    //   22: ldc_w 2046075370
    //   25: goto -> 787
    //   28: isub
    //   29: goto -> 220
    //   32: ixor
    //   33: goto -> 226
    //   36: ior
    //   37: goto -> 813
    //   40: ldc_w -881946648
    //   43: goto -> 746
    //   46: ixor
    //   47: goto -> 1229
    //   50: iand
    //   51: goto -> 613
    //   54: ldc_w 1661753023
    //   57: goto -> 1278
    //   60: dup
    //   61: goto -> 1353
    //   64: dup
    //   65: goto -> 313
    //   68: iconst_4
    //   69: goto -> 546
    //   72: ior
    //   73: goto -> 937
    //   76: goto -> 613
    //   79: aload_0
    //   80: aload #7
    //   82: aload #5
    //   84: aload #6
    //   86: ldc unz
    //   88: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   91: goto -> 1268
    //   94: ior
    //   95: goto -> 512
    //   98: dup
    //   99: dup2_x2
    //   100: pop2
    //   101: dup2_x2
    //   102: dup2_x1
    //   103: pop2
    //   104: invokevirtual setCharAt : (IC)V
    //   107: goto -> 303
    //   110: ishr
    //   111: swap
    //   112: bipush #12
    //   114: goto -> 817
    //   117: isub
    //   118: goto -> 54
    //   121: new java/lang/UnsupportedOperationException
    //   124: dup
    //   125: ldc_w 'Unsupported handle type!'
    //   128: invokespecial <init> : (Ljava/lang/String;)V
    //   131: athrow
    //   132: dup
    //   133: goto -> 40
    //   136: lookupswitch default -> 121, 185875192 -> 470, 732559920 -> 252, 743415448 -> 1034, 1632622809 -> 252, 1867763945 -> 79
    //   188: ldc_w -133991587
    //   191: goto -> 36
    //   194: ishl
    //   195: goto -> 307
    //   198: ldc_w 1260974839
    //   201: goto -> 132
    //   204: ixor
    //   205: goto -> 987
    //   208: if_icmpge -> 425
    //   211: goto -> 951
    //   214: ldc_w -808547279
    //   217: goto -> 445
    //   220: ldc_w 1589866250
    //   223: goto -> 1203
    //   226: swap
    //   227: dup
    //   228: invokevirtual length : ()I
    //   231: swap
    //   232: dup_x2
    //   233: pop
    //   234: goto -> 980
    //   237: bipush #13
    //   239: goto -> 1018
    //   242: ldc_w 2046075370
    //   245: goto -> 1257
    //   248: isub
    //   249: goto -> 1223
    //   252: aload_0
    //   253: aload #7
    //   255: aload #5
    //   257: aload #6
    //   259: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   262: goto -> 1268
    //   265: bipush #104
    //   267: goto -> 766
    //   270: ldc_w 1483636096
    //   273: goto -> 32
    //   276: dup
    //   277: dup2_x2
    //   278: pop2
    //   279: dup2_x2
    //   280: dup2_x1
    //   281: pop2
    //   282: invokevirtual setCharAt : (IC)V
    //   285: goto -> 18
    //   288: ior
    //   289: goto -> 647
    //   292: goto -> 391
    //   295: i2c
    //   296: goto -> 98
    //   299: isub
    //   300: goto -> 265
    //   303: pop
    //   304: goto -> 198
    //   307: ldc_w -570425343
    //   310: goto -> 1358
    //   313: ldc_w 65520
    //   316: goto -> 821
    //   319: iconst_1
    //   320: goto -> 534
    //   323: ldc 64512
    //   325: goto -> 518
    //   328: ishl
    //   329: goto -> 903
    //   332: sipush #179
    //   335: goto -> 538
    //   338: ishl
    //   339: goto -> 288
    //   342: goto -> 226
    //   345: dup
    //   346: goto -> 579
    //   349: swap
    //   350: aastore
    //   351: goto -> 1111
    //   354: ldc_w 1072238135
    //   357: goto -> 762
    //   360: pop
    //   361: goto -> 877
    //   364: ldc_w 1737285596
    //   367: goto -> 530
    //   370: sipush #221
    //   373: goto -> 862
    //   376: iand
    //   377: goto -> 237
    //   380: iconst_0
    //   381: iadd
    //   382: goto -> 332
    //   385: ldc_w 325735414
    //   388: goto -> 929
    //   391: aload_3
    //   392: iconst_4
    //   393: aaload
    //   394: checkcast java/lang/Integer
    //   397: invokevirtual intValue : ()I
    //   400: istore #10
    //   402: goto -> 943
    //   405: ldc_w -461289906
    //   408: goto -> 1172
    //   411: ldc_w 655478871
    //   414: goto -> 963
    //   417: isub
    //   418: goto -> 597
    //   421: ixor
    //   422: goto -> 1028
    //   425: pop2
    //   426: invokevirtual toString : ()Ljava/lang/String;
    //   429: iconst_0
    //   430: ldc unz
    //   432: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   435: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   438: astore #7
    //   440: iload #4
    //   442: goto -> 1239
    //   445: iand
    //   446: goto -> 567
    //   449: isub
    //   450: goto -> 607
    //   453: dup
    //   454: ifnonnull -> 1268
    //   457: goto -> 959
    //   460: iadd
    //   461: goto -> 342
    //   464: ldc_w 1336663400
    //   467: goto -> 417
    //   470: aload_0
    //   471: aload #7
    //   473: aload #5
    //   475: aload #6
    //   477: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   480: goto -> 1268
    //   483: i2c
    //   484: goto -> 501
    //   487: iand
    //   488: goto -> 526
    //   491: iadd
    //   492: goto -> 242
    //   495: ldc_w 1605852053
    //   498: goto -> 1051
    //   501: dup
    //   502: goto -> 776
    //   505: dup2
    //   506: invokevirtual charAt : (I)C
    //   509: goto -> 345
    //   512: sipush #161
    //   515: goto -> 797
    //   518: iand
    //   519: goto -> 872
    //   522: isub
    //   523: goto -> 1176
    //   526: iconst_3
    //   527: goto -> 888
    //   530: iadd
    //   531: goto -> 1166
    //   534: ior
    //   535: goto -> 214
    //   538: iadd
    //   539: goto -> 975
    //   542: iand
    //   543: goto -> 742
    //   546: ishr
    //   547: swap
    //   548: bipush #12
    //   550: goto -> 624
    //   553: ixor
    //   554: goto -> 349
    //   557: ldc_w 84705441
    //   560: goto -> 839
    //   563: isub
    //   564: goto -> 1061
    //   567: iadd
    //   568: goto -> 76
    //   571: dup
    //   572: goto -> 1014
    //   575: ixor
    //   576: goto -> 1118
    //   579: ldc 65528
    //   581: iand
    //   582: goto -> 637
    //   585: ldc_w 1605852053
    //   588: goto -> 1235
    //   591: ldc_w 655478871
    //   594: goto -> 553
    //   597: ldc_w 858660821
    //   600: goto -> 522
    //   603: iadd
    //   604: goto -> 917
    //   607: ldc_w 560095328
    //   610: goto -> 998
    //   613: swap
    //   614: dup
    //   615: invokevirtual length : ()I
    //   618: swap
    //   619: dup_x2
    //   620: pop
    //   621: goto -> 758
    //   624: ishl
    //   625: goto -> 94
    //   628: sipush #252
    //   631: goto -> 299
    //   634: goto -> 987
    //   637: iconst_3
    //   638: ishr
    //   639: goto -> 1261
    //   642: bipush #29
    //   644: goto -> 754
    //   647: sipush #140
    //   650: goto -> 1207
    //   653: isub
    //   654: goto -> 1211
    //   657: ldc_w -229494961
    //   660: goto -> 188
    //   663: ldc_w 1116258133
    //   666: goto -> 491
    //   669: sipush #173
    //   672: goto -> 967
    //   675: aload_3
    //   676: iconst_0
    //   677: aaload
    //   678: checkcast java/lang/Integer
    //   681: invokevirtual intValue : ()I
    //   684: istore #4
    //   686: aload_3
    //   687: iconst_1
    //   688: aaload
    //   689: checkcast java/lang/String
    //   692: new java/lang/StringBuilder
    //   695: dup
    //   696: dup2_x1
    //   697: pop2
    //   698: invokespecial <init> : (Ljava/lang/String;)V
    //   701: ldc_w 741818048
    //   704: goto -> 571
    //   707: iadd
    //   708: goto -> 634
    //   711: pop2
    //   712: invokevirtual toString : ()Ljava/lang/String;
    //   715: astore #5
    //   717: aload_3
    //   718: iconst_2
    //   719: aaload
    //   720: checkcast java/lang/String
    //   723: new java/lang/StringBuilder
    //   726: dup
    //   727: dup2_x1
    //   728: pop2
    //   729: invokespecial <init> : (Ljava/lang/String;)V
    //   732: ldc_w -1252010152
    //   735: goto -> 1008
    //   738: iadd
    //   739: goto -> 7
    //   742: iconst_4
    //   743: goto -> 110
    //   746: imul
    //   747: goto -> 933
    //   750: isub
    //   751: goto -> 495
    //   754: isub
    //   755: goto -> 1134
    //   758: dup2
    //   759: goto -> 208
    //   762: isub
    //   763: goto -> 825
    //   766: ixor
    //   767: goto -> 807
    //   770: ldc_w 1785456958
    //   773: goto -> 563
    //   776: dup2_x2
    //   777: pop2
    //   778: dup2_x2
    //   779: dup2_x1
    //   780: pop2
    //   781: invokevirtual setCharAt : (IC)V
    //   784: goto -> 1138
    //   787: isub
    //   788: goto -> 591
    //   791: ldc_w 1314127622
    //   794: goto -> 248
    //   797: iadd
    //   798: goto -> 60
    //   801: ldc_w 730622053
    //   804: goto -> 449
    //   807: sipush #237
    //   810: goto -> 1299
    //   813: iconst_1
    //   814: goto -> 1085
    //   817: ishl
    //   818: goto -> 1157
    //   821: iand
    //   822: goto -> 68
    //   825: ldc_w 1661753023
    //   828: goto -> 421
    //   831: ixor
    //   832: goto -> 385
    //   835: aaload
    //   836: goto -> 453
    //   839: iand
    //   840: goto -> 460
    //   843: dup
    //   844: goto -> 1105
    //   847: ishl
    //   848: goto -> 1186
    //   851: ixor
    //   852: goto -> 64
    //   855: sipush #253
    //   858: isub
    //   859: goto -> 1190
    //   862: ixor
    //   863: goto -> 1338
    //   866: if_icmpge -> 1303
    //   869: goto -> 360
    //   872: bipush #10
    //   874: goto -> 1282
    //   877: dup2
    //   878: invokevirtual charAt : (I)C
    //   881: goto -> 380
    //   884: pop
    //   885: goto -> 505
    //   888: ishr
    //   889: swap
    //   890: bipush #13
    //   892: goto -> 328
    //   895: iadd
    //   896: goto -> 1142
    //   899: iadd
    //   900: goto -> 22
    //   903: ior
    //   904: goto -> 1295
    //   907: sipush #243
    //   910: goto -> 46
    //   913: isub
    //   914: goto -> 1289
    //   917: sipush #243
    //   920: goto -> 1073
    //   923: ldc_w 1072238135
    //   926: goto -> 117
    //   929: ixor
    //   930: goto -> 801
    //   933: iushr
    //   934: goto -> 319
    //   937: ldc_w -1828188126
    //   940: goto -> 50
    //   943: getstatic unz.vmc : [Ljava/lang/invoke/MethodHandle;
    //   946: iload #10
    //   948: goto -> 1055
    //   951: pop
    //   952: goto -> 1127
    //   955: iadd
    //   956: goto -> 1348
    //   959: pop
    //   960: goto -> 675
    //   963: ixor
    //   964: goto -> 835
    //   967: isub
    //   968: goto -> 1253
    //   971: ixor
    //   972: goto -> 354
    //   975: bipush #92
    //   977: goto -> 851
    //   980: dup2
    //   981: if_icmpge -> 711
    //   984: goto -> 884
    //   987: swap
    //   988: dup
    //   989: invokevirtual length : ()I
    //   992: swap
    //   993: dup_x2
    //   994: pop
    //   995: goto -> 1249
    //   998: isub
    //   999: goto -> 364
    //   1002: ldc_w 1785456958
    //   1005: goto -> 913
    //   1008: ldc_w 620706248
    //   1011: goto -> 1077
    //   1014: iadd
    //   1015: goto -> 270
    //   1018: ishr
    //   1019: swap
    //   1020: iconst_3
    //   1021: goto -> 847
    //   1024: isub
    //   1025: goto -> 483
    //   1028: ldc_w 1116258133
    //   1031: goto -> 899
    //   1034: aload_0
    //   1035: aload #7
    //   1037: aload #6
    //   1039: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1042: goto -> 1268
    //   1045: ldc_w 1063763653
    //   1048: goto -> 831
    //   1051: iadd
    //   1052: goto -> 1002
    //   1055: ldc_w 1314127622
    //   1058: goto -> 28
    //   1061: ldc_w 1658155633
    //   1064: goto -> 1199
    //   1067: ldc_w 1118004958
    //   1070: goto -> 1151
    //   1073: isub
    //   1074: goto -> 370
    //   1077: imul
    //   1078: goto -> 1099
    //   1081: iadd
    //   1082: goto -> 295
    //   1085: ior
    //   1086: goto -> 557
    //   1089: astore_0
    //   1090: new java/lang/invoke/MutableCallSite
    //   1093: dup
    //   1094: aload_0
    //   1095: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1098: areturn
    //   1099: ldc_w -361048896
    //   1102: goto -> 204
    //   1105: ldc_w 65520
    //   1108: goto -> 542
    //   1111: aload_2
    //   1112: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1115: goto -> 1089
    //   1118: bipush #44
    //   1120: goto -> 603
    //   1123: ixor
    //   1124: goto -> 464
    //   1127: dup2
    //   1128: invokevirtual charAt : (I)C
    //   1131: goto -> 855
    //   1134: dup
    //   1135: goto -> 1217
    //   1138: pop
    //   1139: goto -> 657
    //   1142: bipush #45
    //   1144: goto -> 1024
    //   1147: isub
    //   1148: goto -> 642
    //   1151: ldc_w -1700808744
    //   1154: goto -> 194
    //   1157: ior
    //   1158: goto -> 669
    //   1161: bipush #51
    //   1163: goto -> 1081
    //   1166: ldc_w 2061309315
    //   1169: goto -> 1123
    //   1172: iushr
    //   1173: goto -> 1195
    //   1176: ldc_w 1431098146
    //   1179: goto -> 1182
    //   1182: isub
    //   1183: goto -> 136
    //   1186: ior
    //   1187: goto -> 907
    //   1190: bipush #41
    //   1192: goto -> 1147
    //   1195: iconst_0
    //   1196: goto -> 72
    //   1199: ixor
    //   1200: goto -> 923
    //   1203: isub
    //   1204: goto -> 585
    //   1207: isub
    //   1208: goto -> 843
    //   1211: sipush #168
    //   1214: goto -> 895
    //   1217: ldc_w 57344
    //   1220: goto -> 376
    //   1223: ldc_w 1589866250
    //   1226: goto -> 750
    //   1229: sipush #204
    //   1232: goto -> 1245
    //   1235: iadd
    //   1236: goto -> 770
    //   1239: ldc_w 100607226
    //   1242: goto -> 1344
    //   1245: isub
    //   1246: goto -> 628
    //   1249: dup2
    //   1250: goto -> 866
    //   1253: i2c
    //   1254: goto -> 276
    //   1257: isub
    //   1258: goto -> 411
    //   1261: swap
    //   1262: bipush #13
    //   1264: ishl
    //   1265: goto -> 3
    //   1268: dup
    //   1269: getstatic unz.vmc : [Ljava/lang/invoke/MethodHandle;
    //   1272: swap
    //   1273: iload #10
    //   1275: goto -> 791
    //   1278: ixor
    //   1279: goto -> 663
    //   1282: ishr
    //   1283: swap
    //   1284: bipush #6
    //   1286: goto -> 338
    //   1289: ldc_w 1658155633
    //   1292: goto -> 971
    //   1295: dup
    //   1296: goto -> 323
    //   1299: iadd
    //   1300: goto -> 1161
    //   1303: pop2
    //   1304: invokevirtual toString : ()Ljava/lang/String;
    //   1307: ldc unz
    //   1309: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1312: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1315: astore #6
    //   1317: aload_3
    //   1318: iconst_3
    //   1319: aaload
    //   1320: checkcast java/lang/String
    //   1323: new java/lang/StringBuilder
    //   1326: dup
    //   1327: dup2_x1
    //   1328: pop2
    //   1329: invokespecial <init> : (Ljava/lang/String;)V
    //   1332: ldc_w -793362316
    //   1335: goto -> 405
    //   1338: sipush #195
    //   1341: goto -> 653
    //   1344: isub
    //   1345: goto -> 1045
    //   1348: bipush #19
    //   1350: goto -> 738
    //   1353: ldc 65528
    //   1355: goto -> 487
    //   1358: ixor
    //   1359: goto -> 707
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 344
    //   3: ishr
    //   4: swap
    //   5: iconst_5
    //   6: goto -> 862
    //   9: dup
    //   10: goto -> 1136
    //   13: swap
    //   14: bipush #11
    //   16: ishl
    //   17: ior
    //   18: goto -> 27
    //   21: bipush #15
    //   23: iadd
    //   24: goto -> 674
    //   27: bipush #81
    //   29: iadd
    //   30: goto -> 797
    //   33: ldc_w 1035420739
    //   36: goto -> 43
    //   39: imul
    //   40: goto -> 235
    //   43: iadd
    //   44: goto -> 211
    //   47: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   50: goto -> 365
    //   53: ldc_w 814866932
    //   56: goto -> 759
    //   59: dup2
    //   60: invokevirtual charAt : (I)C
    //   63: goto -> 9
    //   66: dup
    //   67: ldc 65528
    //   69: iand
    //   70: iconst_3
    //   71: ishr
    //   72: swap
    //   73: bipush #13
    //   75: ishl
    //   76: ior
    //   77: goto -> 132
    //   80: i2c
    //   81: goto -> 1281
    //   84: pop
    //   85: goto -> 619
    //   88: pop2
    //   89: invokevirtual toString : ()Ljava/lang/String;
    //   92: astore #5
    //   94: aload_3
    //   95: iconst_2
    //   96: aaload
    //   97: checkcast java/lang/String
    //   100: new java/lang/StringBuilder
    //   103: dup
    //   104: dup2_x1
    //   105: pop2
    //   106: invokespecial <init> : (Ljava/lang/String;)V
    //   109: ldc_w -1143899911
    //   112: goto -> 199
    //   115: isub
    //   116: goto -> 241
    //   119: iadd
    //   120: goto -> 1285
    //   123: iand
    //   124: iconst_3
    //   125: goto -> 520
    //   128: isub
    //   129: goto -> 1124
    //   132: sipush #186
    //   135: iadd
    //   136: goto -> 743
    //   139: ixor
    //   140: goto -> 610
    //   143: ldc_w 2054467775
    //   146: goto -> 1032
    //   149: new java/lang/UnsupportedOperationException
    //   152: dup
    //   153: ldc_w 'Unsupported handle type!'
    //   156: invokespecial <init> : (Ljava/lang/String;)V
    //   159: athrow
    //   160: pop
    //   161: goto -> 1130
    //   164: ixor
    //   165: goto -> 942
    //   168: ixor
    //   169: goto -> 887
    //   172: ishl
    //   173: ior
    //   174: goto -> 793
    //   177: dup
    //   178: ishr
    //   179: goto -> 640
    //   182: ishr
    //   183: swap
    //   184: iconst_4
    //   185: goto -> 937
    //   188: iconst_1
    //   189: ior
    //   190: goto -> 681
    //   193: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   196: goto -> 365
    //   199: ldc_w -1125776554
    //   202: goto -> 39
    //   205: iand
    //   206: bipush #11
    //   208: goto -> 994
    //   211: ldc_w 1766921680
    //   214: goto -> 448
    //   217: dup
    //   218: dup2_x2
    //   219: pop2
    //   220: dup2_x2
    //   221: dup2_x1
    //   222: pop2
    //   223: invokevirtual setCharAt : (IC)V
    //   226: goto -> 437
    //   229: ldc_w 746540664
    //   232: goto -> 739
    //   235: ldc_w 411012774
    //   238: goto -> 763
    //   241: ldc_w 532816859
    //   244: goto -> 1186
    //   247: ishl
    //   248: ior
    //   249: goto -> 1311
    //   252: iadd
    //   253: goto -> 494
    //   256: sipush #252
    //   259: isub
    //   260: goto -> 527
    //   263: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   266: goto -> 365
    //   269: dup
    //   270: ldc_w 65408
    //   273: iand
    //   274: bipush #7
    //   276: ishr
    //   277: swap
    //   278: bipush #9
    //   280: ishl
    //   281: ior
    //   282: goto -> 1318
    //   285: dup2
    //   286: goto -> 712
    //   289: ixor
    //   290: goto -> 323
    //   293: dup2
    //   294: invokevirtual charAt : (I)C
    //   297: goto -> 256
    //   300: dup
    //   301: ldc_w 65504
    //   304: goto -> 1119
    //   307: dup
    //   308: ldc_w 65408
    //   311: iand
    //   312: bipush #7
    //   314: ishr
    //   315: swap
    //   316: bipush #9
    //   318: ishl
    //   319: ior
    //   320: goto -> 733
    //   323: swap
    //   324: dup
    //   325: invokevirtual length : ()I
    //   328: swap
    //   329: dup_x2
    //   330: pop
    //   331: goto -> 285
    //   334: ixor
    //   335: goto -> 813
    //   338: ldc_w 1399943258
    //   341: goto -> 626
    //   344: goto -> 688
    //   347: ldc_w 1049122452
    //   350: goto -> 767
    //   353: dup
    //   354: dup2_x2
    //   355: pop2
    //   356: dup2_x2
    //   357: dup2_x1
    //   358: pop2
    //   359: invokevirtual setCharAt : (IC)V
    //   362: goto -> 160
    //   365: iload #11
    //   367: ifeq -> 1295
    //   370: goto -> 411
    //   373: aload_3
    //   374: iconst_0
    //   375: aaload
    //   376: checkcast java/lang/Integer
    //   379: invokevirtual intValue : ()I
    //   382: istore #4
    //   384: aload_3
    //   385: iconst_1
    //   386: aaload
    //   387: checkcast java/lang/String
    //   390: new java/lang/StringBuilder
    //   393: dup
    //   394: dup2_x1
    //   395: pop2
    //   396: invokespecial <init> : (Ljava/lang/String;)V
    //   399: ldc_w -1410296229
    //   402: goto -> 1291
    //   405: ldc_w -1410296229
    //   408: goto -> 289
    //   411: goto -> 1194
    //   414: goto -> 1021
    //   417: dup
    //   418: ldc_w 65504
    //   421: goto -> 1097
    //   424: nop
    //   425: nop
    //   426: nop
    //   427: nop
    //   428: nop
    //   429: athrow
    //   430: dup
    //   431: ldc_w 65534
    //   434: goto -> 547
    //   437: pop
    //   438: goto -> 604
    //   441: dup
    //   442: ldc_w 65504
    //   445: goto -> 959
    //   448: iadd
    //   449: goto -> 338
    //   452: pop2
    //   453: invokevirtual toString : ()Ljava/lang/String;
    //   456: iconst_0
    //   457: ldc unz
    //   459: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   462: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   465: astore #6
    //   467: aload_3
    //   468: iconst_3
    //   469: aaload
    //   470: checkcast java/lang/String
    //   473: new java/lang/StringBuilder
    //   476: dup
    //   477: dup2_x1
    //   478: pop2
    //   479: invokespecial <init> : (Ljava/lang/String;)V
    //   482: ldc_w -1105654953
    //   485: goto -> 143
    //   488: ldc_w 1049122452
    //   491: goto -> 334
    //   494: ldc_w 1399943258
    //   497: goto -> 1201
    //   500: iand
    //   501: bipush #12
    //   503: goto -> 182
    //   506: iadd
    //   507: goto -> 1084
    //   510: dup
    //   511: ldc 61440
    //   513: goto -> 500
    //   516: isub
    //   517: goto -> 910
    //   520: ishr
    //   521: swap
    //   522: bipush #13
    //   524: goto -> 916
    //   527: dup
    //   528: ldc_w 65504
    //   531: iand
    //   532: iconst_5
    //   533: ishr
    //   534: swap
    //   535: bipush #11
    //   537: ishl
    //   538: ior
    //   539: goto -> 307
    //   542: ishl
    //   543: ior
    //   544: goto -> 1180
    //   547: iand
    //   548: iconst_1
    //   549: goto -> 1212
    //   552: isub
    //   553: goto -> 1155
    //   556: isub
    //   557: goto -> 560
    //   560: lookupswitch default -> 149, 182410825 -> 47, 831528529 -> 193, 925831268 -> 1247, 1062231870 -> 263
    //   604: ldc_w 945015253
    //   607: goto -> 1253
    //   610: swap
    //   611: aastore
    //   612: goto -> 1194
    //   615: iadd
    //   616: goto -> 991
    //   619: dup2
    //   620: invokevirtual charAt : (I)C
    //   623: goto -> 881
    //   626: ixor
    //   627: goto -> 347
    //   630: ixor
    //   631: goto -> 33
    //   634: ldc_w 252354608
    //   637: goto -> 948
    //   640: ldc_w -43617
    //   643: ixor
    //   644: goto -> 615
    //   647: iadd
    //   648: goto -> 53
    //   651: iconst_5
    //   652: ishr
    //   653: goto -> 13
    //   656: ldc_w 863231773
    //   659: goto -> 552
    //   662: ldc_w 814866932
    //   665: goto -> 630
    //   668: iand
    //   669: bipush #6
    //   671: goto -> 1090
    //   674: dup
    //   675: ldc_w 63488
    //   678: goto -> 205
    //   681: ldc_w 673185793
    //   684: iand
    //   685: goto -> 921
    //   688: iconst_0
    //   689: istore #11
    //   691: aload_3
    //   692: iconst_4
    //   693: aaload
    //   694: checkcast java/lang/Integer
    //   697: invokevirtual intValue : ()I
    //   700: istore #10
    //   702: goto -> 867
    //   705: dup
    //   706: ldc_w 63488
    //   709: goto -> 1060
    //   712: if_icmpge -> 88
    //   715: goto -> 84
    //   718: ishl
    //   719: ior
    //   720: goto -> 1149
    //   723: astore_0
    //   724: new java/lang/invoke/MutableCallSite
    //   727: dup
    //   728: aload_0
    //   729: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   732: areturn
    //   733: bipush #66
    //   735: isub
    //   736: goto -> 848
    //   739: iadd
    //   740: goto -> 1143
    //   743: dup
    //   744: ldc_w 65408
    //   747: iand
    //   748: bipush #7
    //   750: ishr
    //   751: swap
    //   752: bipush #9
    //   754: ishl
    //   755: ior
    //   756: goto -> 1262
    //   759: ixor
    //   760: goto -> 1161
    //   763: ixor
    //   764: goto -> 776
    //   767: ixor
    //   768: goto -> 981
    //   771: ishl
    //   772: ior
    //   773: goto -> 510
    //   776: swap
    //   777: dup
    //   778: invokevirtual length : ()I
    //   781: swap
    //   782: dup_x2
    //   783: pop
    //   784: goto -> 1008
    //   787: ldc_w 1687871081
    //   790: goto -> 556
    //   793: i2c
    //   794: goto -> 353
    //   797: sipush #209
    //   800: isub
    //   801: goto -> 1077
    //   804: iconst_1
    //   805: ior
    //   806: goto -> 1070
    //   809: iadd
    //   810: goto -> 414
    //   813: ldc_w 1418501075
    //   816: goto -> 968
    //   819: pop2
    //   820: invokevirtual toString : ()Ljava/lang/String;
    //   823: ldc unz
    //   825: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   828: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   831: invokevirtual returnType : ()Ljava/lang/Class;
    //   834: astore #7
    //   836: aload_0
    //   837: aload #6
    //   839: aload #5
    //   841: aload #7
    //   843: iload #4
    //   845: goto -> 656
    //   848: sipush #142
    //   851: iadd
    //   852: goto -> 269
    //   855: goto -> 373
    //   858: ior
    //   859: goto -> 405
    //   862: ishl
    //   863: ior
    //   864: goto -> 1271
    //   867: getstatic unz.vmc : [Ljava/lang/invoke/MethodHandle;
    //   870: iload #10
    //   872: goto -> 875
    //   875: ldc_w 722845912
    //   878: goto -> 1066
    //   881: bipush #12
    //   883: iadd
    //   884: goto -> 1102
    //   887: ldc_w 624799253
    //   890: goto -> 128
    //   893: ldc_w 740010944
    //   896: goto -> 115
    //   899: aaload
    //   900: goto -> 1112
    //   903: ldc_w 773089115
    //   906: iadd
    //   907: goto -> 804
    //   910: ldc_w -93015873
    //   913: goto -> 929
    //   916: ishl
    //   917: ior
    //   918: goto -> 1049
    //   921: iadd
    //   922: goto -> 972
    //   925: pop
    //   926: goto -> 1015
    //   929: ixor
    //   930: goto -> 1021
    //   933: iadd
    //   934: goto -> 662
    //   937: ishl
    //   938: ior
    //   939: goto -> 441
    //   942: ldc_w 391816817
    //   945: goto -> 168
    //   948: iadd
    //   949: goto -> 787
    //   952: ishr
    //   953: swap
    //   954: bipush #11
    //   956: goto -> 718
    //   959: iand
    //   960: iconst_5
    //   961: goto -> 952
    //   964: dup2
    //   965: goto -> 1305
    //   968: ixor
    //   969: goto -> 899
    //   972: goto -> 776
    //   975: ldc_w 2041347069
    //   978: goto -> 1004
    //   981: ldc_w 1418501075
    //   984: goto -> 139
    //   987: pop
    //   988: goto -> 293
    //   991: goto -> 323
    //   994: ishr
    //   995: swap
    //   996: iconst_5
    //   997: goto -> 1266
    //   1000: ixor
    //   1001: goto -> 229
    //   1004: isub
    //   1005: goto -> 634
    //   1008: dup2
    //   1009: if_icmpge -> 452
    //   1012: goto -> 987
    //   1015: ldc_w 1435023024
    //   1018: goto -> 903
    //   1021: swap
    //   1022: dup
    //   1023: invokevirtual length : ()I
    //   1026: swap
    //   1027: dup_x2
    //   1028: pop
    //   1029: goto -> 964
    //   1032: dup_x1
    //   1033: ishl
    //   1034: goto -> 516
    //   1037: ldc_w 722845912
    //   1040: goto -> 1000
    //   1043: ldc_w 1924544924
    //   1046: goto -> 933
    //   1049: sipush #169
    //   1052: isub
    //   1053: goto -> 430
    //   1056: pop
    //   1057: goto -> 59
    //   1060: iand
    //   1061: bipush #11
    //   1063: goto -> 3
    //   1066: ixor
    //   1067: goto -> 1174
    //   1070: ldc_w 69378341
    //   1073: iand
    //   1074: goto -> 809
    //   1077: sipush #226
    //   1080: isub
    //   1081: goto -> 705
    //   1084: ldc_w 1766921680
    //   1087: goto -> 252
    //   1090: ishr
    //   1091: swap
    //   1092: bipush #10
    //   1094: goto -> 172
    //   1097: iand
    //   1098: iconst_5
    //   1099: goto -> 1240
    //   1102: dup
    //   1103: ldc 65528
    //   1105: goto -> 123
    //   1108: ixor
    //   1109: goto -> 1219
    //   1112: dup
    //   1113: ifnonnull -> 365
    //   1116: goto -> 1225
    //   1119: iand
    //   1120: iconst_5
    //   1121: goto -> 1167
    //   1124: ldc_w 916277758
    //   1127: goto -> 1277
    //   1130: ldc_w -357316563
    //   1133: goto -> 177
    //   1136: ldc_w 65504
    //   1139: iand
    //   1140: goto -> 651
    //   1143: ldc_w 879511937
    //   1146: goto -> 1190
    //   1149: bipush #118
    //   1151: ixor
    //   1152: goto -> 80
    //   1155: ldc_w 1555673898
    //   1158: goto -> 164
    //   1161: ldc_w 1035420739
    //   1164: goto -> 506
    //   1167: ishr
    //   1168: swap
    //   1169: bipush #11
    //   1171: goto -> 247
    //   1174: ldc_w 746540664
    //   1177: goto -> 119
    //   1180: bipush #83
    //   1182: iadd
    //   1183: goto -> 21
    //   1186: iadd
    //   1187: goto -> 975
    //   1190: ixor
    //   1191: goto -> 1043
    //   1194: aload_2
    //   1195: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1198: goto -> 723
    //   1201: ixor
    //   1202: goto -> 488
    //   1205: sipush #134
    //   1208: isub
    //   1209: goto -> 300
    //   1212: ishr
    //   1213: swap
    //   1214: bipush #15
    //   1216: goto -> 542
    //   1219: ldc_w 1924544924
    //   1222: goto -> 647
    //   1225: pop
    //   1226: goto -> 855
    //   1229: dup2_x2
    //   1230: pop2
    //   1231: dup2_x2
    //   1232: dup2_x1
    //   1233: pop2
    //   1234: invokevirtual setCharAt : (IC)V
    //   1237: goto -> 925
    //   1240: ishr
    //   1241: swap
    //   1242: bipush #11
    //   1244: goto -> 771
    //   1247: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1250: goto -> 365
    //   1253: ldc_w -1348039180
    //   1256: dup_x1
    //   1257: isub
    //   1258: ishr
    //   1259: goto -> 188
    //   1262: i2c
    //   1263: goto -> 217
    //   1266: ishl
    //   1267: ior
    //   1268: goto -> 1205
    //   1271: bipush #69
    //   1273: isub
    //   1274: goto -> 417
    //   1277: isub
    //   1278: goto -> 893
    //   1281: dup
    //   1282: goto -> 1229
    //   1285: ldc_w 879511937
    //   1288: goto -> 1108
    //   1291: dup
    //   1292: goto -> 858
    //   1295: dup
    //   1296: getstatic unz.vmc : [Ljava/lang/invoke/MethodHandle;
    //   1299: swap
    //   1300: iload #10
    //   1302: goto -> 1037
    //   1305: if_icmpge -> 819
    //   1308: goto -> 1056
    //   1311: dup
    //   1312: ldc_w 65472
    //   1315: goto -> 668
    //   1318: dup
    //   1319: ldc 64512
    //   1321: iand
    //   1322: bipush #10
    //   1324: ishr
    //   1325: swap
    //   1326: bipush #6
    //   1328: ishl
    //   1329: ior
    //   1330: goto -> 66
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar\\unz.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */