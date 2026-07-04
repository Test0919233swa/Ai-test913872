import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum bo {
  saa, wdq, dwa;
  
  public String name;
  
  public static final MethodHandle[] glr;
  
  bo(String paramString1) {
    this.name = paramString1;
  }
  
  public String toString() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: areturn
  }
  
  static {
    // Byte code:
    //   0: ldc 211902157
    //   2: ldc 383565185
    //   4: ishr
    //   5: bipush #34
    //   7: ior
    //   8: ldc -651210589
    //   10: iand
    //   11: anewarray java/lang/invoke/MethodHandle
    //   14: putstatic bo.glr : [Ljava/lang/invoke/MethodHandle;
    //   17: goto -> 315
    //   20: ldc 381921587
    //   22: ldc 667036363
    //   24: dup
    //   25: iadd
    //   26: iushr
    //   27: bipush #91
    //   29: ixor
    //   30: ldc ' ᜐᛠᝰᘀᝀ'
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   37: checkcast java/lang/StringBuilder
    //   40: goto -> 550
    //   43: pop2
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   49: iconst_2
    //   50: ldc -1933098418
    //   52: dup
    //   53: imul
    //   54: iconst_0
    //   55: ior
    //   56: ldc -2130378703
    //   58: iand
    //   59: ldc '≌ㅌ㫌㍌㑌㡌㧌㵌'
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   66: checkcast java/lang/StringBuilder
    //   69: goto -> 220
    //   72: swap
    //   73: ldc -1099581309
    //   75: ldc 442417811
    //   77: dup_x1
    //   78: ior
    //   79: ixor
    //   80: bipush #12
    //   82: ior
    //   83: ldc 34637228
    //   85: iand
    //   86: dup2
    //   87: if_icmpge -> 510
    //   90: pop
    //   91: dup2
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   97: bipush #82
    //   99: iadd
    //   100: bipush #91
    //   102: isub
    //   103: sipush #249
    //   106: ixor
    //   107: dup
    //   108: ldc 65408
    //   110: iand
    //   111: bipush #7
    //   113: ishr
    //   114: swap
    //   115: bipush #9
    //   117: ishl
    //   118: ior
    //   119: sipush #243
    //   122: ixor
    //   123: i2c
    //   124: dup
    //   125: dup2_x2
    //   126: pop2
    //   127: dup2_x2
    //   128: dup2_x1
    //   129: pop2
    //   130: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   135: pop
    //   136: ldc 2116665100
    //   138: dup
    //   139: ixor
    //   140: iconst_1
    //   141: ior
    //   142: ldc -927437217
    //   144: iand
    //   145: iadd
    //   146: swap
    //   147: goto -> 72
    //   150: pop2
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
    //   161: checkcast bo
    //   164: putstatic bo.saa : Lbo;
    //   167: ldc -720048721
    //   169: ldc -1538633674
    //   171: iadd
    //   172: iconst_0
    //   173: ior
    //   174: ldc 41975824
    //   176: iand
    //   177: ldc '￁ￌ￐￈￁ￂￅￔ￉ￃ￁ￌ'
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   184: checkcast java/lang/StringBuilder
    //   187: goto -> 318
    //   190: pop2
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   196: iconst_1
    //   197: ldc -462195792
    //   199: ldc -1158923811
    //   201: isub
    //   202: iconst_0
    //   203: ior
    //   204: ldc -1002945024
    //   206: iand
    //   207: ldc '娂侂䆂䶂䨂䢂䰂䎂丂䤂䨂侂'
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   214: checkcast java/lang/StringBuilder
    //   217: goto -> 72
    //   220: swap
    //   221: ldc -698523602
    //   223: ldc 546641846
    //   225: dup2
    //   226: ior
    //   227: ishl
    //   228: iushr
    //   229: ldc -698523610
    //   231: ixor
    //   232: dup2
    //   233: if_icmpge -> 481
    //   236: pop
    //   237: dup2
    //   238: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   243: dup
    //   244: ldc 65534
    //   246: iand
    //   247: iconst_1
    //   248: ishr
    //   249: swap
    //   250: bipush #15
    //   252: ishl
    //   253: ior
    //   254: bipush #102
    //   256: isub
    //   257: dup
    //   258: ldc 65408
    //   260: iand
    //   261: bipush #7
    //   263: ishr
    //   264: swap
    //   265: bipush #9
    //   267: ishl
    //   268: ior
    //   269: dup
    //   270: ldc 57344
    //   272: iand
    //   273: bipush #13
    //   275: ishr
    //   276: swap
    //   277: iconst_3
    //   278: ishl
    //   279: ior
    //   280: dup
    //   281: ldc 65532
    //   283: iand
    //   284: iconst_2
    //   285: ishr
    //   286: swap
    //   287: bipush #14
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
    //   304: ldc -229338324
    //   306: dup
    //   307: ixor
    //   308: iconst_1
    //   309: ixor
    //   310: iadd
    //   311: swap
    //   312: goto -> 220
    //   315: goto -> 20
    //   318: swap
    //   319: ldc 480593728
    //   321: ldc -263342520
    //   323: ior
    //   324: bipush #12
    //   326: ior
    //   327: bipush #14
    //   329: iand
    //   330: dup2
    //   331: if_icmpge -> 190
    //   334: pop
    //   335: dup2
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   341: bipush #36
    //   343: isub
    //   344: dup
    //   345: ldc 65535
    //   347: iand
    //   348: iconst_0
    //   349: ishr
    //   350: swap
    //   351: bipush #16
    //   353: ishl
    //   354: ior
    //   355: dup
    //   356: ldc 65535
    //   358: iand
    //   359: iconst_0
    //   360: ishr
    //   361: swap
    //   362: bipush #16
    //   364: ishl
    //   365: ior
    //   366: bipush #79
    //   368: isub
    //   369: sipush #243
    //   372: iadd
    //   373: i2c
    //   374: dup
    //   375: dup2_x2
    //   376: pop2
    //   377: dup2_x2
    //   378: dup2_x1
    //   379: pop2
    //   380: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   385: pop
    //   386: ldc 1159670293
    //   388: dup
    //   389: ixor
    //   390: iconst_1
    //   391: ior
    //   392: ldc 1094158589
    //   394: iand
    //   395: iadd
    //   396: swap
    //   397: goto -> 318
    //   400: swap
    //   401: ldc 748096043
    //   403: ldc 357086374
    //   405: imul
    //   406: ldc -2144414748
    //   408: ixor
    //   409: dup2
    //   410: if_icmpge -> 150
    //   413: pop
    //   414: dup2
    //   415: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   420: sipush #160
    //   423: iadd
    //   424: sipush #195
    //   427: iadd
    //   428: dup
    //   429: ldc 65520
    //   431: iand
    //   432: iconst_4
    //   433: ishr
    //   434: swap
    //   435: bipush #12
    //   437: ishl
    //   438: ior
    //   439: dup
    //   440: ldc 65532
    //   442: iand
    //   443: iconst_2
    //   444: ishr
    //   445: swap
    //   446: bipush #14
    //   448: ishl
    //   449: ior
    //   450: sipush #152
    //   453: ixor
    //   454: i2c
    //   455: dup
    //   456: dup2_x2
    //   457: pop2
    //   458: dup2_x2
    //   459: dup2_x1
    //   460: pop2
    //   461: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   466: pop
    //   467: ldc 923657978
    //   469: ldc 2005805849
    //   471: swap
    //   472: ishl
    //   473: ldc 1677721601
    //   475: ixor
    //   476: iadd
    //   477: swap
    //   478: goto -> 400
    //   481: pop2
    //   482: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   487: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
    //   492: checkcast bo
    //   495: putstatic bo.dwa : Lbo;
    //   498: <illegal opcode> JNT : ()[Lbo;
    //   503: checkcast [Lbo;
    //   506: putstatic bo.anu : [Lbo;
    //   509: return
    //   510: pop2
    //   511: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   516: <illegal opcode> JNT : (Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
    //   521: checkcast bo
    //   524: putstatic bo.wdq : Lbo;
    //   527: ldc 1795710497
    //   529: ldc -84095328
    //   531: iushr
    //   532: iconst_0
    //   533: ior
    //   534: ldc -2076770042
    //   536: iand
    //   537: ldc '঵व౵࠵ࢵવ෵༵'
    //   539: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   544: checkcast java/lang/StringBuilder
    //   547: goto -> 641
    //   550: swap
    //   551: ldc 1848776446
    //   553: ldc -1668945947
    //   555: iushr
    //   556: iconst_4
    //   557: ior
    //   558: ldc -603043314
    //   560: iand
    //   561: dup2
    //   562: if_icmpge -> 736
    //   565: pop
    //   566: dup2
    //   567: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   572: dup
    //   573: ldc 63488
    //   575: iand
    //   576: bipush #11
    //   578: ishr
    //   579: swap
    //   580: iconst_5
    //   581: ishl
    //   582: ior
    //   583: dup
    //   584: ldc 32768
    //   586: iand
    //   587: bipush #15
    //   589: ishr
    //   590: swap
    //   591: iconst_1
    //   592: ishl
    //   593: ior
    //   594: dup
    //   595: ldc 64512
    //   597: iand
    //   598: bipush #10
    //   600: ishr
    //   601: swap
    //   602: bipush #6
    //   604: ishl
    //   605: ior
    //   606: bipush #90
    //   608: ixor
    //   609: sipush #230
    //   612: isub
    //   613: i2c
    //   614: dup
    //   615: dup2_x2
    //   616: pop2
    //   617: dup2_x2
    //   618: dup2_x1
    //   619: pop2
    //   620: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   625: pop
    //   626: ldc 894445560
    //   628: ldc -516890538
    //   630: iadd
    //   631: iconst_1
    //   632: ior
    //   633: ldc -921407439
    //   635: iand
    //   636: iadd
    //   637: swap
    //   638: goto -> 550
    //   641: swap
    //   642: ldc 1112128601
    //   644: ldc -963041333
    //   646: isub
    //   647: bipush #8
    //   649: ior
    //   650: ldc -2142493880
    //   652: iand
    //   653: dup2
    //   654: if_icmpge -> 43
    //   657: pop
    //   658: dup2
    //   659: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   664: bipush #53
    //   666: isub
    //   667: dup
    //   668: ldc_w 65504
    //   671: iand
    //   672: iconst_5
    //   673: ishr
    //   674: swap
    //   675: bipush #11
    //   677: ishl
    //   678: ior
    //   679: sipush #202
    //   682: ixor
    //   683: dup
    //   684: ldc 65520
    //   686: iand
    //   687: iconst_4
    //   688: ishr
    //   689: swap
    //   690: bipush #12
    //   692: ishl
    //   693: ior
    //   694: dup
    //   695: ldc 57344
    //   697: iand
    //   698: bipush #13
    //   700: ishr
    //   701: swap
    //   702: iconst_3
    //   703: ishl
    //   704: ior
    //   705: i2c
    //   706: dup
    //   707: dup2_x2
    //   708: pop2
    //   709: dup2_x2
    //   710: dup2_x1
    //   711: pop2
    //   712: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   717: pop
    //   718: ldc_w 1840650474
    //   721: ldc_w -2006571859
    //   724: iushr
    //   725: iconst_1
    //   726: ior
    //   727: ldc_w -637009337
    //   730: iand
    //   731: iadd
    //   732: swap
    //   733: goto -> 641
    //   736: pop2
    //   737: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   742: iconst_0
    //   743: ldc_w -1359659323
    //   746: dup
    //   747: iushr
    //   748: ldc_w 91728374
    //   751: ixor
    //   752: ldc_w '㎝㷝㰝㹝㦝㪝'
    //   755: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   760: checkcast java/lang/StringBuilder
    //   763: goto -> 400
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 665
    //   3: bipush #11
    //   5: goto -> 806
    //   8: ishl
    //   9: ior
    //   10: goto -> 350
    //   13: ldc_w -785260345
    //   16: goto -> 258
    //   19: ldc_w 274340276
    //   22: goto -> 1105
    //   25: dup
    //   26: ldc 65535
    //   28: goto -> 1080
    //   31: iconst_0
    //   32: goto -> 1193
    //   35: iand
    //   36: bipush #12
    //   38: goto -> 1013
    //   41: ldc_w 248947990
    //   44: goto -> 834
    //   47: ior
    //   48: goto -> 980
    //   51: dup2
    //   52: invokevirtual charAt : (I)C
    //   55: goto -> 865
    //   58: ixor
    //   59: goto -> 659
    //   62: dup
    //   63: ldc 65408
    //   65: goto -> 228
    //   68: isub
    //   69: goto -> 1100
    //   72: bipush #7
    //   74: ishr
    //   75: goto -> 879
    //   78: ixor
    //   79: goto -> 1286
    //   82: iconst_m1
    //   83: ixor
    //   84: goto -> 492
    //   87: ldc_w -2126475008
    //   90: goto -> 887
    //   93: sipush #176
    //   96: goto -> 1205
    //   99: lookupswitch default -> 309, 946065 -> 1049, 323489478 -> 1273, 1248223451 -> 1209, 1326638546 -> 936, 2001025435 -> 1273
    //   148: goto -> 157
    //   151: ldc_w 1600173250
    //   154: goto -> 718
    //   157: swap
    //   158: dup
    //   159: invokevirtual length : ()I
    //   162: swap
    //   163: dup_x2
    //   164: pop
    //   165: goto -> 1035
    //   168: ldc_w 1211431278
    //   171: goto -> 891
    //   174: ixor
    //   175: goto -> 706
    //   178: ishl
    //   179: ior
    //   180: goto -> 965
    //   183: ishl
    //   184: ior
    //   185: goto -> 500
    //   188: ldc_w 1513753734
    //   191: goto -> 58
    //   194: pop
    //   195: goto -> 1357
    //   198: ldc_w 676437755
    //   201: goto -> 573
    //   204: ishr
    //   205: swap
    //   206: bipush #10
    //   208: goto -> 183
    //   211: sipush #137
    //   214: ixor
    //   215: goto -> 1140
    //   218: if_icmpge -> 612
    //   221: goto -> 915
    //   224: ior
    //   225: goto -> 1333
    //   228: iand
    //   229: bipush #7
    //   231: goto -> 925
    //   234: ldc_w 1925118416
    //   237: goto -> 600
    //   240: iadd
    //   241: goto -> 1147
    //   244: dup
    //   245: isub
    //   246: goto -> 378
    //   249: iconst_1
    //   250: goto -> 1076
    //   253: ishl
    //   254: ior
    //   255: goto -> 62
    //   258: ldc_w -780903075
    //   261: ishr
    //   262: goto -> 82
    //   265: goto -> 998
    //   268: ldc_w 1513753734
    //   271: goto -> 78
    //   274: iadd
    //   275: goto -> 581
    //   278: ldc_w 360122123
    //   281: goto -> 496
    //   284: ishr
    //   285: swap
    //   286: bipush #15
    //   288: goto -> 550
    //   291: sipush #198
    //   294: goto -> 1318
    //   297: ldc 65408
    //   299: iand
    //   300: goto -> 72
    //   303: iand
    //   304: bipush #14
    //   306: goto -> 1066
    //   309: new java/lang/UnsupportedOperationException
    //   312: dup
    //   313: ldc_w 'Unsupported handle type!'
    //   316: invokespecial <init> : (Ljava/lang/String;)V
    //   319: athrow
    //   320: ldc_w 1982086961
    //   323: goto -> 1310
    //   326: isub
    //   327: goto -> 234
    //   330: ldc_w 2973123
    //   333: goto -> 994
    //   336: ishl
    //   337: goto -> 47
    //   340: pop
    //   341: goto -> 13
    //   344: ishr
    //   345: swap
    //   346: iconst_5
    //   347: goto -> 1091
    //   350: bipush #31
    //   352: iadd
    //   353: goto -> 1043
    //   356: iconst_0
    //   357: goto -> 522
    //   360: isub
    //   361: goto -> 507
    //   364: dup
    //   365: goto -> 297
    //   368: isub
    //   369: goto -> 486
    //   372: ldc_w 1312859986
    //   375: goto -> 1329
    //   378: iconst_1
    //   379: ior
    //   380: goto -> 733
    //   383: dup
    //   384: dup2_x2
    //   385: pop2
    //   386: dup2_x2
    //   387: dup2_x1
    //   388: pop2
    //   389: invokevirtual setCharAt : (IC)V
    //   392: goto -> 194
    //   395: dup2
    //   396: goto -> 476
    //   399: iand
    //   400: bipush #6
    //   402: goto -> 204
    //   405: dup
    //   406: ldc 65532
    //   408: goto -> 728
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
    //   432: ldc_w -618673331
    //   435: goto -> 534
    //   438: iadd
    //   439: goto -> 278
    //   442: pop
    //   443: goto -> 1163
    //   446: dup2_x2
    //   447: pop2
    //   448: dup2_x2
    //   449: dup2_x1
    //   450: pop2
    //   451: invokevirtual setCharAt : (IC)V
    //   454: goto -> 442
    //   457: ldc_w -1265002250
    //   460: goto -> 1072
    //   463: iand
    //   464: iconst_1
    //   465: goto -> 284
    //   468: i2c
    //   469: goto -> 383
    //   472: ixor
    //   473: goto -> 998
    //   476: if_icmpge -> 1370
    //   479: goto -> 875
    //   482: isub
    //   483: goto -> 653
    //   486: ldc_w 1925118416
    //   489: goto -> 604
    //   492: iadd
    //   493: goto -> 148
    //   496: ixor
    //   497: goto -> 754
    //   500: sipush #244
    //   503: iadd
    //   504: goto -> 668
    //   507: dup
    //   508: goto -> 356
    //   511: ldc_w 2103366529
    //   514: goto -> 970
    //   517: bipush #80
    //   519: goto -> 68
    //   522: iand
    //   523: goto -> 1109
    //   526: iconst_0
    //   527: goto -> 830
    //   530: ixor
    //   531: goto -> 320
    //   534: ldc_w -2055015853
    //   537: goto -> 224
    //   540: dup
    //   541: getstatic bo.glr : [Ljava/lang/invoke/MethodHandle;
    //   544: swap
    //   545: iload #10
    //   547: goto -> 562
    //   550: ishl
    //   551: ior
    //   552: goto -> 1224
    //   555: goto -> 1231
    //   558: i2c
    //   559: goto -> 986
    //   562: ldc_w 934712832
    //   565: goto -> 438
    //   568: ishl
    //   569: ior
    //   570: goto -> 859
    //   573: isub
    //   574: goto -> 511
    //   577: dup
    //   578: goto -> 910
    //   581: swap
    //   582: aastore
    //   583: goto -> 1133
    //   586: pop
    //   587: goto -> 1156
    //   590: ldc_w 1073526899
    //   593: goto -> 482
    //   596: ixor
    //   597: goto -> 1169
    //   600: ixor
    //   601: goto -> 1114
    //   604: ixor
    //   605: goto -> 372
    //   608: pop
    //   609: goto -> 767
    //   612: pop2
    //   613: invokevirtual toString : ()Ljava/lang/String;
    //   616: ldc bo
    //   618: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   621: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   624: astore #6
    //   626: aload_3
    //   627: iconst_3
    //   628: aaload
    //   629: checkcast java/lang/String
    //   632: new java/lang/StringBuilder
    //   635: dup
    //   636: dup2_x1
    //   637: pop2
    //   638: invokespecial <init> : (Ljava/lang/String;)V
    //   641: ldc_w 1486759671
    //   644: goto -> 812
    //   647: ldc_w 2103366529
    //   650: goto -> 596
    //   653: ldc_w 649905013
    //   656: goto -> 1306
    //   659: ldc_w 1151743379
    //   662: goto -> 174
    //   665: goto -> 1242
    //   668: dup
    //   669: ldc_w 49152
    //   672: goto -> 303
    //   675: iand
    //   676: bipush #6
    //   678: goto -> 760
    //   681: dup
    //   682: goto -> 974
    //   685: ishr
    //   686: swap
    //   687: iconst_2
    //   688: goto -> 336
    //   691: ixor
    //   692: goto -> 712
    //   695: dup
    //   696: ldc_w 65472
    //   699: goto -> 675
    //   702: isub
    //   703: goto -> 647
    //   706: ldc_w 641631295
    //   709: goto -> 274
    //   712: ldc_w 641631295
    //   715: goto -> 1339
    //   718: iand
    //   719: goto -> 157
    //   722: ldc_w 934712832
    //   725: goto -> 1009
    //   728: iand
    //   729: iconst_2
    //   730: goto -> 1363
    //   733: ldc_w 2130612841
    //   736: iand
    //   737: goto -> 1292
    //   740: sipush #175
    //   743: isub
    //   744: goto -> 211
    //   747: ishr
    //   748: swap
    //   749: bipush #13
    //   751: goto -> 178
    //   754: ldc_w 676437755
    //   757: goto -> 702
    //   760: ishr
    //   761: swap
    //   762: bipush #10
    //   764: goto -> 568
    //   767: aload_3
    //   768: iconst_0
    //   769: aaload
    //   770: checkcast java/lang/Integer
    //   773: invokevirtual intValue : ()I
    //   776: istore #4
    //   778: aload_3
    //   779: iconst_1
    //   780: aaload
    //   781: checkcast java/lang/String
    //   784: new java/lang/StringBuilder
    //   787: dup
    //   788: dup2_x1
    //   789: pop2
    //   790: invokespecial <init> : (Ljava/lang/String;)V
    //   793: ldc_w 242845803
    //   796: goto -> 41
    //   799: dup2
    //   800: invokevirtual charAt : (I)C
    //   803: goto -> 364
    //   806: ishr
    //   807: swap
    //   808: iconst_5
    //   809: goto -> 1019
    //   812: dup
    //   813: goto -> 1201
    //   816: getstatic bo.glr : [Ljava/lang/invoke/MethodHandle;
    //   819: iload #10
    //   821: goto -> 722
    //   824: ldc_w 360122123
    //   827: goto -> 1189
    //   830: ior
    //   831: goto -> 87
    //   834: ishr
    //   835: goto -> 31
    //   838: iand
    //   839: bipush #11
    //   841: goto -> 344
    //   844: ishl
    //   845: ior
    //   846: goto -> 1256
    //   849: ishl
    //   850: ior
    //   851: goto -> 25
    //   854: ishl
    //   855: ior
    //   856: goto -> 1300
    //   859: bipush #87
    //   861: ixor
    //   862: goto -> 1351
    //   865: bipush #61
    //   867: ixor
    //   868: goto -> 517
    //   871: ixor
    //   872: goto -> 168
    //   875: pop
    //   876: goto -> 51
    //   879: swap
    //   880: bipush #9
    //   882: ishl
    //   883: ior
    //   884: goto -> 405
    //   887: iand
    //   888: goto -> 1231
    //   891: iadd
    //   892: goto -> 1120
    //   895: astore_0
    //   896: new java/lang/invoke/MutableCallSite
    //   899: dup
    //   900: aload_0
    //   901: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   904: areturn
    //   905: iand
    //   906: iconst_3
    //   907: goto -> 747
    //   910: ldc 63488
    //   912: goto -> 1343
    //   915: pop
    //   916: goto -> 799
    //   919: ishr
    //   920: swap
    //   921: iconst_3
    //   922: goto -> 8
    //   925: ishr
    //   926: swap
    //   927: bipush #9
    //   929: goto -> 1419
    //   932: ior
    //   933: goto -> 93
    //   936: aload_0
    //   937: aload #7
    //   939: aload #5
    //   941: aload #6
    //   943: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   946: goto -> 540
    //   949: ldc_w 1633447085
    //   952: goto -> 871
    //   955: ldc_w 2136674219
    //   958: goto -> 990
    //   961: aaload
    //   962: goto -> 1262
    //   965: iconst_5
    //   966: isub
    //   967: goto -> 1296
    //   970: ixor
    //   971: goto -> 1407
    //   974: ldc_w 49152
    //   977: goto -> 1269
    //   980: sipush #195
    //   983: goto -> 1179
    //   986: dup
    //   987: goto -> 446
    //   990: ixor
    //   991: goto -> 1085
    //   994: iand
    //   995: goto -> 1314
    //   998: swap
    //   999: dup
    //   1000: invokevirtual length : ()I
    //   1003: swap
    //   1004: dup_x2
    //   1005: pop
    //   1006: goto -> 1175
    //   1009: iadd
    //   1010: goto -> 824
    //   1013: ishr
    //   1014: swap
    //   1015: iconst_4
    //   1016: goto -> 849
    //   1019: ishl
    //   1020: goto -> 1197
    //   1023: if_icmpge -> 411
    //   1026: goto -> 586
    //   1029: dup
    //   1030: ldc 65534
    //   1032: goto -> 463
    //   1035: dup2
    //   1036: goto -> 1023
    //   1039: ishl
    //   1040: goto -> 932
    //   1043: dup
    //   1044: ldc 63488
    //   1046: goto -> 838
    //   1049: aload_0
    //   1050: aload #7
    //   1052: aload #6
    //   1054: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1057: goto -> 540
    //   1060: ldc_w 374565399
    //   1063: goto -> 1347
    //   1066: ishr
    //   1067: swap
    //   1068: iconst_2
    //   1069: goto -> 253
    //   1072: ishl
    //   1073: goto -> 249
    //   1076: ior
    //   1077: goto -> 330
    //   1080: iand
    //   1081: iconst_0
    //   1082: goto -> 1126
    //   1085: ldc_w 204683849
    //   1088: goto -> 1096
    //   1091: ishl
    //   1092: ior
    //   1093: goto -> 1029
    //   1096: ixor
    //   1097: goto -> 19
    //   1100: bipush #65
    //   1102: goto -> 240
    //   1105: iadd
    //   1106: goto -> 949
    //   1109: bipush #16
    //   1111: goto -> 1183
    //   1114: ldc_w 1312859986
    //   1117: goto -> 1152
    //   1120: ldc_w 477224999
    //   1123: goto -> 530
    //   1126: ishr
    //   1127: swap
    //   1128: bipush #16
    //   1130: goto -> 854
    //   1133: aload_2
    //   1134: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1137: goto -> 895
    //   1140: dup
    //   1141: ldc_w 61440
    //   1144: goto -> 35
    //   1147: bipush #73
    //   1149: goto -> 360
    //   1152: isub
    //   1153: goto -> 188
    //   1156: dup2
    //   1157: invokevirtual charAt : (I)C
    //   1160: goto -> 740
    //   1163: ldc_w -1699905697
    //   1166: goto -> 244
    //   1169: ldc_w 991823432
    //   1172: goto -> 326
    //   1175: dup2
    //   1176: goto -> 218
    //   1179: ixor
    //   1180: goto -> 577
    //   1183: ishr
    //   1184: swap
    //   1185: iconst_0
    //   1186: goto -> 1039
    //   1189: ixor
    //   1190: goto -> 198
    //   1193: ior
    //   1194: goto -> 151
    //   1197: ior
    //   1198: goto -> 291
    //   1201: iand
    //   1202: goto -> 526
    //   1205: isub
    //   1206: goto -> 681
    //   1209: aload_0
    //   1210: aload #7
    //   1212: aload #5
    //   1214: aload #6
    //   1216: ldc bo
    //   1218: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1221: goto -> 540
    //   1224: dup
    //   1225: ldc_w 65528
    //   1228: goto -> 905
    //   1231: swap
    //   1232: dup
    //   1233: invokevirtual length : ()I
    //   1236: swap
    //   1237: dup_x2
    //   1238: pop
    //   1239: goto -> 395
    //   1242: aload_3
    //   1243: iconst_4
    //   1244: aaload
    //   1245: checkcast java/lang/Integer
    //   1248: invokevirtual intValue : ()I
    //   1251: istore #10
    //   1253: goto -> 816
    //   1256: bipush #9
    //   1258: isub
    //   1259: goto -> 695
    //   1262: dup
    //   1263: ifnonnull -> 540
    //   1266: goto -> 608
    //   1269: iand
    //   1270: goto -> 1390
    //   1273: aload_0
    //   1274: aload #7
    //   1276: aload #5
    //   1278: aload #6
    //   1280: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1283: goto -> 540
    //   1286: ldc_w 1151743379
    //   1289: goto -> 691
    //   1292: iadd
    //   1293: goto -> 265
    //   1296: i2c
    //   1297: goto -> 1395
    //   1300: dup
    //   1301: ldc 57344
    //   1303: goto -> 1413
    //   1306: iadd
    //   1307: goto -> 1060
    //   1310: iadd
    //   1311: goto -> 99
    //   1314: iadd
    //   1315: goto -> 555
    //   1318: iadd
    //   1319: goto -> 468
    //   1322: dup
    //   1323: ldc_w 65472
    //   1326: goto -> 399
    //   1329: isub
    //   1330: goto -> 268
    //   1333: ldc_w -543163553
    //   1336: goto -> 472
    //   1339: iadd
    //   1340: goto -> 961
    //   1343: iand
    //   1344: goto -> 3
    //   1347: iadd
    //   1348: goto -> 955
    //   1351: bipush #123
    //   1353: isub
    //   1354: goto -> 1322
    //   1357: ldc_w -1307656494
    //   1360: goto -> 457
    //   1363: ishr
    //   1364: swap
    //   1365: bipush #14
    //   1367: goto -> 844
    //   1370: pop2
    //   1371: invokevirtual toString : ()Ljava/lang/String;
    //   1374: iconst_0
    //   1375: ldc bo
    //   1377: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1380: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1383: astore #7
    //   1385: iload #4
    //   1387: goto -> 590
    //   1390: bipush #14
    //   1392: goto -> 685
    //   1395: dup
    //   1396: dup2_x2
    //   1397: pop2
    //   1398: dup2_x2
    //   1399: dup2_x1
    //   1400: pop2
    //   1401: invokevirtual setCharAt : (IC)V
    //   1404: goto -> 340
    //   1407: ldc_w 991823432
    //   1410: goto -> 368
    //   1413: iand
    //   1414: bipush #13
    //   1416: goto -> 919
    //   1419: ishl
    //   1420: ior
    //   1421: goto -> 558
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 577
    //   3: dup
    //   4: goto -> 801
    //   7: ixor
    //   8: goto -> 271
    //   11: ishl
    //   12: ior
    //   13: goto -> 209
    //   16: ldc_w 308589748
    //   19: goto -> 1170
    //   22: ldc_w 347568602
    //   25: goto -> 462
    //   28: sipush #157
    //   31: goto -> 890
    //   34: ldc_w 170674
    //   37: goto -> 870
    //   40: dup
    //   41: dup2_x2
    //   42: pop2
    //   43: dup2_x2
    //   44: dup2_x1
    //   45: pop2
    //   46: invokevirtual setCharAt : (IC)V
    //   49: goto -> 1275
    //   52: iconst_1
    //   53: goto -> 75
    //   56: ishr
    //   57: swap
    //   58: bipush #10
    //   60: goto -> 1106
    //   63: iand
    //   64: goto -> 394
    //   67: imul
    //   68: goto -> 52
    //   71: isub
    //   72: goto -> 580
    //   75: ior
    //   76: goto -> 1202
    //   79: lookupswitch default -> 405, 84993416 -> 758, 909234316 -> 805, 1075046294 -> 1263, 1173326845 -> 1343
    //   120: swap
    //   121: aastore
    //   122: goto -> 973
    //   125: pop
    //   126: goto -> 1174
    //   129: iadd
    //   130: goto -> 133
    //   133: bipush #52
    //   135: goto -> 1069
    //   138: aload_3
    //   139: iconst_0
    //   140: aaload
    //   141: checkcast java/lang/Integer
    //   144: invokevirtual intValue : ()I
    //   147: istore #4
    //   149: aload_3
    //   150: iconst_1
    //   151: aaload
    //   152: checkcast java/lang/String
    //   155: new java/lang/StringBuilder
    //   158: dup
    //   159: dup2_x1
    //   160: pop2
    //   161: invokespecial <init> : (Ljava/lang/String;)V
    //   164: ldc_w -1498643358
    //   167: goto -> 833
    //   170: aaload
    //   171: goto -> 736
    //   174: ldc_w 49152
    //   177: goto -> 1051
    //   180: ldc_w 692244771
    //   183: goto -> 508
    //   186: iconst_0
    //   187: iadd
    //   188: goto -> 967
    //   191: dup
    //   192: ldc 65520
    //   194: goto -> 747
    //   197: ldc_w 1074991235
    //   200: goto -> 1098
    //   203: sipush #176
    //   206: goto -> 1080
    //   209: bipush #34
    //   211: isub
    //   212: goto -> 416
    //   215: isub
    //   216: goto -> 246
    //   219: pop2
    //   220: invokevirtual toString : ()Ljava/lang/String;
    //   223: astore #5
    //   225: aload_3
    //   226: iconst_2
    //   227: aaload
    //   228: checkcast java/lang/String
    //   231: new java/lang/StringBuilder
    //   234: dup
    //   235: dup2_x1
    //   236: pop2
    //   237: invokespecial <init> : (Ljava/lang/String;)V
    //   240: ldc_w 904936382
    //   243: goto -> 1380
    //   246: ldc_w 1719239026
    //   249: goto -> 1147
    //   252: swap
    //   253: dup
    //   254: invokevirtual length : ()I
    //   257: swap
    //   258: dup_x2
    //   259: pop
    //   260: goto -> 1135
    //   263: iadd
    //   264: goto -> 1370
    //   267: ior
    //   268: goto -> 850
    //   271: ldc_w 1765818297
    //   274: goto -> 558
    //   277: iadd
    //   278: goto -> 1092
    //   281: bipush #14
    //   283: goto -> 906
    //   286: ishr
    //   287: swap
    //   288: iconst_5
    //   289: goto -> 1307
    //   292: iushr
    //   293: goto -> 34
    //   296: pop
    //   297: goto -> 1116
    //   300: iconst_0
    //   301: istore #11
    //   303: aload_3
    //   304: iconst_4
    //   305: aaload
    //   306: checkcast java/lang/Integer
    //   309: invokevirtual intValue : ()I
    //   312: istore #10
    //   314: goto -> 480
    //   317: pop2
    //   318: invokevirtual toString : ()Ljava/lang/String;
    //   321: iconst_0
    //   322: ldc bo
    //   324: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   327: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   330: astore #6
    //   332: aload_3
    //   333: iconst_3
    //   334: aaload
    //   335: checkcast java/lang/String
    //   338: new java/lang/StringBuilder
    //   341: dup
    //   342: dup2_x1
    //   343: pop2
    //   344: invokespecial <init> : (Ljava/lang/String;)V
    //   347: ldc_w -1644544796
    //   350: goto -> 3
    //   353: iadd
    //   354: goto -> 1059
    //   357: iload #11
    //   359: ifeq -> 1297
    //   362: goto -> 442
    //   365: ldc_w 1877806240
    //   368: goto -> 1194
    //   371: ldc_w 1969587702
    //   374: goto -> 1065
    //   377: ldc_w 800478483
    //   380: goto -> 67
    //   383: dup
    //   384: ldc_w 49152
    //   387: goto -> 986
    //   390: ixor
    //   391: goto -> 466
    //   394: swap
    //   395: dup
    //   396: invokevirtual length : ()I
    //   399: swap
    //   400: dup_x2
    //   401: pop
    //   402: goto -> 1339
    //   405: new java/lang/UnsupportedOperationException
    //   408: dup
    //   409: ldc_w 'Unsupported handle type!'
    //   412: invokespecial <init> : (Ljava/lang/String;)V
    //   415: athrow
    //   416: dup
    //   417: ldc_w 65472
    //   420: goto -> 498
    //   423: ldc_w 1505957616
    //   426: goto -> 1293
    //   429: ishl
    //   430: ior
    //   431: goto -> 383
    //   434: ixor
    //   435: goto -> 16
    //   438: isub
    //   439: goto -> 1143
    //   442: goto -> 973
    //   445: iand
    //   446: goto -> 252
    //   449: ldc_w 328209001
    //   452: goto -> 1047
    //   455: ishr
    //   456: swap
    //   457: bipush #7
    //   459: goto -> 957
    //   462: iadd
    //   463: goto -> 699
    //   466: sipush #220
    //   469: goto -> 1253
    //   472: pop
    //   473: goto -> 648
    //   476: ior
    //   477: goto -> 659
    //   480: getstatic bo.glr : [Ljava/lang/invoke/MethodHandle;
    //   483: iload #10
    //   485: goto -> 769
    //   488: iand
    //   489: goto -> 572
    //   492: ldc_w 134930083
    //   495: goto -> 263
    //   498: iand
    //   499: bipush #6
    //   501: goto -> 56
    //   504: iconst_0
    //   505: goto -> 1055
    //   508: ixor
    //   509: goto -> 634
    //   512: ishr
    //   513: swap
    //   514: iconst_2
    //   515: goto -> 705
    //   518: ixor
    //   519: goto -> 449
    //   522: ixor
    //   523: goto -> 22
    //   526: iand
    //   527: goto -> 1249
    //   530: isub
    //   531: goto -> 894
    //   534: dup
    //   535: ldc 57344
    //   537: goto -> 919
    //   540: sipush #195
    //   543: isub
    //   544: goto -> 874
    //   547: sipush #206
    //   550: goto -> 1289
    //   553: bipush #56
    //   555: goto -> 390
    //   558: isub
    //   559: goto -> 900
    //   562: ishr
    //   563: swap
    //   564: iconst_3
    //   565: goto -> 429
    //   568: ixor
    //   569: goto -> 79
    //   572: bipush #9
    //   574: goto -> 455
    //   577: goto -> 300
    //   580: sipush #247
    //   583: goto -> 886
    //   586: ldc_w 444670626
    //   589: goto -> 1088
    //   592: isub
    //   593: goto -> 203
    //   596: dup
    //   597: goto -> 671
    //   600: astore_0
    //   601: new java/lang/invoke/MutableCallSite
    //   604: dup
    //   605: aload_0
    //   606: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   609: areturn
    //   610: goto -> 394
    //   613: sipush #188
    //   616: isub
    //   617: goto -> 688
    //   620: ldc_w 1765818297
    //   623: goto -> 530
    //   626: iand
    //   627: goto -> 1122
    //   630: ixor
    //   631: goto -> 596
    //   634: ldc_w 663105056
    //   637: goto -> 937
    //   640: ior
    //   641: goto -> 1376
    //   644: iadd
    //   645: goto -> 1077
    //   648: dup2
    //   649: invokevirtual charAt : (I)C
    //   652: goto -> 540
    //   655: ishl
    //   656: goto -> 933
    //   659: ldc_w 1762918792
    //   662: goto -> 63
    //   665: ldc_w 328209001
    //   668: goto -> 929
    //   671: ldc_w 65472
    //   674: goto -> 626
    //   677: ldc_w 379661460
    //   680: goto -> 1166
    //   683: bipush #14
    //   685: goto -> 512
    //   688: bipush #106
    //   690: goto -> 630
    //   693: ldc_w 1969587702
    //   696: goto -> 522
    //   699: ldc_w 1670689635
    //   702: goto -> 856
    //   705: ishl
    //   706: goto -> 1184
    //   709: iushr
    //   710: goto -> 839
    //   713: dup
    //   714: dup2_x2
    //   715: pop2
    //   716: dup2_x2
    //   717: dup2_x1
    //   718: pop2
    //   719: invokevirtual setCharAt : (IC)V
    //   722: goto -> 1102
    //   725: dup2
    //   726: invokevirtual charAt : (I)C
    //   729: goto -> 186
    //   732: ixor
    //   733: goto -> 120
    //   736: dup
    //   737: ifnonnull -> 357
    //   740: goto -> 125
    //   743: pop
    //   744: goto -> 725
    //   747: iand
    //   748: iconst_4
    //   749: goto -> 912
    //   752: ldc_w 49152
    //   755: goto -> 787
    //   758: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   761: goto -> 357
    //   764: iand
    //   765: iconst_4
    //   766: goto -> 1177
    //   769: ldc_w 379661460
    //   772: goto -> 1155
    //   775: bipush #111
    //   777: ixor
    //   778: goto -> 191
    //   781: ldc_w 1400428211
    //   784: goto -> 434
    //   787: iand
    //   788: goto -> 683
    //   791: sipush #164
    //   794: goto -> 438
    //   797: isub
    //   798: goto -> 1151
    //   801: isub
    //   802: goto -> 504
    //   805: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   808: goto -> 357
    //   811: ldc_w 65024
    //   814: goto -> 488
    //   817: if_icmpge -> 317
    //   820: goto -> 1084
    //   823: ior
    //   824: goto -> 197
    //   827: ldc_w 1910474811
    //   830: goto -> 1073
    //   833: ldc_w 30928494
    //   836: goto -> 292
    //   839: iconst_0
    //   840: goto -> 476
    //   843: ldc_w -2075780392
    //   846: imul
    //   847: goto -> 1023
    //   850: sipush #186
    //   853: goto -> 592
    //   856: ixor
    //   857: goto -> 620
    //   860: sipush #142
    //   863: iadd
    //   864: goto -> 775
    //   867: goto -> 252
    //   870: ixor
    //   871: goto -> 1349
    //   874: dup
    //   875: ldc 63488
    //   877: goto -> 945
    //   880: nop
    //   881: nop
    //   882: nop
    //   883: nop
    //   884: nop
    //   885: athrow
    //   886: ixor
    //   887: goto -> 1208
    //   890: isub
    //   891: goto -> 791
    //   894: ldc_w 1717782841
    //   897: goto -> 941
    //   900: ldc_w 1717782841
    //   903: goto -> 215
    //   906: ishr
    //   907: swap
    //   908: iconst_2
    //   909: goto -> 655
    //   912: ishr
    //   913: swap
    //   914: bipush #12
    //   916: goto -> 11
    //   919: iand
    //   920: bipush #13
    //   922: goto -> 562
    //   925: imul
    //   926: goto -> 1019
    //   929: isub
    //   930: goto -> 586
    //   933: ior
    //   934: goto -> 553
    //   937: isub
    //   938: goto -> 827
    //   941: isub
    //   942: goto -> 1013
    //   945: iand
    //   946: bipush #11
    //   948: goto -> 286
    //   951: ishr
    //   952: swap
    //   953: iconst_2
    //   954: goto -> 1312
    //   957: ishl
    //   958: goto -> 267
    //   961: ldc_w 347568602
    //   964: goto -> 353
    //   967: sipush #200
    //   970: goto -> 129
    //   973: aload_2
    //   974: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   977: goto -> 600
    //   980: ldc_w 187441671
    //   983: goto -> 1009
    //   986: iand
    //   987: bipush #14
    //   989: goto -> 951
    //   992: ixor
    //   993: goto -> 781
    //   996: dup2
    //   997: invokevirtual charAt : (I)C
    //   1000: goto -> 613
    //   1003: ldc_w 1225295250
    //   1006: goto -> 992
    //   1009: iadd
    //   1010: goto -> 371
    //   1013: ldc_w 1719239026
    //   1016: goto -> 518
    //   1019: iconst_1
    //   1020: goto -> 823
    //   1023: ldc_w 954113137
    //   1026: ixor
    //   1027: goto -> 644
    //   1030: ldc_w 444670626
    //   1033: goto -> 732
    //   1036: ishl
    //   1037: ior
    //   1038: goto -> 534
    //   1041: ldc_w 187441671
    //   1044: goto -> 1198
    //   1047: isub
    //   1048: goto -> 1030
    //   1051: iand
    //   1052: goto -> 281
    //   1055: ior
    //   1056: goto -> 1317
    //   1059: ldc_w 1670689635
    //   1062: goto -> 7
    //   1065: ixor
    //   1066: goto -> 961
    //   1069: isub
    //   1070: goto -> 28
    //   1073: iadd
    //   1074: goto -> 365
    //   1077: goto -> 1349
    //   1080: iadd
    //   1081: goto -> 1127
    //   1084: pop
    //   1085: goto -> 996
    //   1088: ixor
    //   1089: goto -> 170
    //   1092: sipush #220
    //   1095: goto -> 797
    //   1098: iand
    //   1099: goto -> 1335
    //   1102: pop
    //   1103: goto -> 1188
    //   1106: ishl
    //   1107: ior
    //   1108: goto -> 1279
    //   1111: bipush #85
    //   1113: goto -> 71
    //   1116: ldc_w -102943222
    //   1119: goto -> 843
    //   1122: bipush #6
    //   1124: goto -> 1159
    //   1127: dup
    //   1128: goto -> 752
    //   1131: ishl
    //   1132: goto -> 640
    //   1135: dup2
    //   1136: goto -> 1257
    //   1139: dup2
    //   1140: goto -> 1214
    //   1143: dup
    //   1144: goto -> 811
    //   1147: ixor
    //   1148: goto -> 665
    //   1151: i2c
    //   1152: goto -> 713
    //   1155: ixor
    //   1156: goto -> 980
    //   1159: ishr
    //   1160: swap
    //   1161: bipush #10
    //   1163: goto -> 1131
    //   1166: ixor
    //   1167: goto -> 1041
    //   1170: ixor
    //   1171: goto -> 492
    //   1174: goto -> 138
    //   1177: ishr
    //   1178: swap
    //   1179: bipush #12
    //   1181: goto -> 1036
    //   1184: ior
    //   1185: goto -> 547
    //   1188: ldc_w 1563541059
    //   1191: goto -> 1364
    //   1194: iadd
    //   1195: goto -> 1003
    //   1198: iadd
    //   1199: goto -> 693
    //   1202: ldc_w 1082393097
    //   1205: goto -> 526
    //   1208: sipush #230
    //   1211: goto -> 277
    //   1214: if_icmpge -> 219
    //   1217: goto -> 472
    //   1220: pop2
    //   1221: invokevirtual toString : ()Ljava/lang/String;
    //   1224: ldc bo
    //   1226: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1229: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1232: invokevirtual returnType : ()Ljava/lang/Class;
    //   1235: astore #7
    //   1237: aload_0
    //   1238: aload #6
    //   1240: aload #5
    //   1242: aload #7
    //   1244: iload #4
    //   1246: goto -> 423
    //   1249: iadd
    //   1250: goto -> 867
    //   1253: iadd
    //   1254: goto -> 1111
    //   1257: if_icmpge -> 1220
    //   1260: goto -> 743
    //   1263: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1266: goto -> 357
    //   1269: dup
    //   1270: ldc 65520
    //   1272: goto -> 764
    //   1275: pop
    //   1276: goto -> 1283
    //   1279: i2c
    //   1280: goto -> 1323
    //   1283: ldc_w 1506634411
    //   1286: goto -> 377
    //   1289: iadd
    //   1290: goto -> 1360
    //   1293: iadd
    //   1294: goto -> 180
    //   1297: dup
    //   1298: getstatic bo.glr : [Ljava/lang/invoke/MethodHandle;
    //   1301: swap
    //   1302: iload #10
    //   1304: goto -> 677
    //   1307: ishl
    //   1308: ior
    //   1309: goto -> 1269
    //   1312: ishl
    //   1313: ior
    //   1314: goto -> 860
    //   1317: ldc_w -2121833400
    //   1320: goto -> 445
    //   1323: dup
    //   1324: dup2_x2
    //   1325: pop2
    //   1326: dup2_x2
    //   1327: dup2_x1
    //   1328: pop2
    //   1329: invokevirtual setCharAt : (IC)V
    //   1332: goto -> 296
    //   1335: iadd
    //   1336: goto -> 610
    //   1339: dup2
    //   1340: goto -> 817
    //   1343: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1346: goto -> 357
    //   1349: swap
    //   1350: dup
    //   1351: invokevirtual length : ()I
    //   1354: swap
    //   1355: dup_x2
    //   1356: pop
    //   1357: goto -> 1139
    //   1360: i2c
    //   1361: goto -> 40
    //   1364: ldc_w 1882515775
    //   1367: goto -> 925
    //   1370: ldc_w 845318297
    //   1373: goto -> 568
    //   1376: dup
    //   1377: goto -> 174
    //   1380: ldc_w -139167353
    //   1383: goto -> 709
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\bo.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */