import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum p {
  hdo, sye, crj, fax, jts, jkb, wcn;
  
  public static final MethodHandle[] jdh;
  
  static {
    // Byte code:
    //   0: ldc p
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc -1639895255
    //   7: ldc -1998611607
    //   9: ior
    //   10: bipush #13
    //   12: ior
    //   13: ldc 18890927
    //   15: iand
    //   16: anewarray java/lang/invoke/MethodHandle
    //   19: putstatic p.jdh : [Ljava/lang/invoke/MethodHandle;
    //   22: goto -> 732
    //   25: pop2
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   31: iconst_1
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   37: checkcast p
    //   40: putstatic p.sye : Lp;
    //   43: ldc 519534281
    //   45: ldc -144964229
    //   47: ixor
    //   48: iconst_0
    //   49: ior
    //   50: ldc 67406917
    //   52: iand
    //   53: ldc 'ӮҮӾҮӾҎ؎ՎԞЮ֎ӾѮԾՎ'
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   60: checkcast java/lang/StringBuilder
    //   63: goto -> 237
    //   66: swap
    //   67: ldc 280560979
    //   69: ldc -1182258445
    //   71: ldc -286411042
    //   73: ishr
    //   74: ishr
    //   75: bipush #18
    //   77: ior
    //   78: ldc -436846689
    //   80: iand
    //   81: dup2
    //   82: if_icmpge -> 25
    //   85: pop
    //   86: dup2
    //   87: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   92: dup
    //   93: ldc 65532
    //   95: iand
    //   96: iconst_2
    //   97: ishr
    //   98: swap
    //   99: bipush #14
    //   101: ishl
    //   102: ior
    //   103: dup
    //   104: ldc 65528
    //   106: iand
    //   107: iconst_3
    //   108: ishr
    //   109: swap
    //   110: bipush #13
    //   112: ishl
    //   113: ior
    //   114: sipush #173
    //   117: iadd
    //   118: sipush #148
    //   121: isub
    //   122: sipush #159
    //   125: iadd
    //   126: i2c
    //   127: dup
    //   128: dup2_x2
    //   129: pop2
    //   130: dup2_x2
    //   131: dup2_x1
    //   132: pop2
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   138: pop
    //   139: ldc -1092290934
    //   141: ldc -768126089
    //   143: swap
    //   144: iadd
    //   145: iconst_0
    //   146: ior
    //   147: ldc 1249944967
    //   149: iand
    //   150: iadd
    //   151: swap
    //   152: goto -> 66
    //   155: swap
    //   156: ldc -1873671762
    //   158: dup
    //   159: ishl
    //   160: bipush #14
    //   162: ior
    //   163: ldc 949248830
    //   165: iand
    //   166: dup2
    //   167: if_icmpge -> 735
    //   170: pop
    //   171: dup2
    //   172: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   177: bipush #84
    //   179: iadd
    //   180: sipush #156
    //   183: isub
    //   184: dup
    //   185: ldc 65504
    //   187: iand
    //   188: iconst_5
    //   189: ishr
    //   190: swap
    //   191: bipush #11
    //   193: ishl
    //   194: ior
    //   195: dup
    //   196: ldc 65534
    //   198: iand
    //   199: iconst_1
    //   200: ishr
    //   201: swap
    //   202: bipush #15
    //   204: ishl
    //   205: ior
    //   206: bipush #108
    //   208: ixor
    //   209: i2c
    //   210: dup
    //   211: dup2_x2
    //   212: pop2
    //   213: dup2_x2
    //   214: dup2_x1
    //   215: pop2
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   221: pop
    //   222: ldc -1033113053
    //   224: dup
    //   225: ldc -1466270327
    //   227: iushr
    //   228: iushr
    //   229: bipush #96
    //   231: ixor
    //   232: iadd
    //   233: swap
    //   234: goto -> 155
    //   237: swap
    //   238: ldc 1014119782
    //   240: dup
    //   241: iand
    //   242: ldc 1014119785
    //   244: ixor
    //   245: dup2
    //   246: if_icmpge -> 520
    //   249: pop
    //   250: dup2
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   256: sipush #216
    //   259: isub
    //   260: sipush #186
    //   263: iadd
    //   264: dup
    //   265: ldc 57344
    //   267: iand
    //   268: bipush #13
    //   270: ishr
    //   271: swap
    //   272: iconst_3
    //   273: ishl
    //   274: ior
    //   275: dup
    //   276: ldc 65535
    //   278: iand
    //   279: iconst_0
    //   280: ishr
    //   281: swap
    //   282: bipush #16
    //   284: ishl
    //   285: ior
    //   286: dup
    //   287: ldc 65408
    //   289: iand
    //   290: bipush #7
    //   292: ishr
    //   293: swap
    //   294: bipush #9
    //   296: ishl
    //   297: ior
    //   298: i2c
    //   299: dup
    //   300: dup2_x2
    //   301: pop2
    //   302: dup2_x2
    //   303: dup2_x1
    //   304: pop2
    //   305: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   310: pop
    //   311: ldc 1558013113
    //   313: ldc -1132603158
    //   315: imul
    //   316: iconst_1
    //   317: ior
    //   318: ldc 37765761
    //   320: iand
    //   321: iadd
    //   322: swap
    //   323: goto -> 237
    //   326: pop2
    //   327: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   332: bipush #6
    //   334: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   339: checkcast p
    //   342: putstatic p.wcn : Lp;
    //   345: <illegal opcode> JNT : ()[Lp;
    //   350: checkcast [Lp;
    //   353: putstatic p.jlh : [Lp;
    //   356: return
    //   357: swap
    //   358: ldc 327919759
    //   360: ldc -24888377
    //   362: ldc 1634587783
    //   364: iushr
    //   365: iand
    //   366: bipush #11
    //   368: ior
    //   369: ldc 38954367
    //   371: iand
    //   372: dup2
    //   373: if_icmpge -> 805
    //   376: pop
    //   377: dup2
    //   378: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   383: dup
    //   384: iconst_0
    //   385: iand
    //   386: bipush #16
    //   388: ishr
    //   389: swap
    //   390: iconst_0
    //   391: ishl
    //   392: ior
    //   393: sipush #243
    //   396: isub
    //   397: sipush #183
    //   400: iadd
    //   401: bipush #19
    //   403: iadd
    //   404: dup
    //   405: iconst_0
    //   406: iand
    //   407: bipush #16
    //   409: ishr
    //   410: swap
    //   411: iconst_0
    //   412: ishl
    //   413: ior
    //   414: i2c
    //   415: dup
    //   416: dup2_x2
    //   417: pop2
    //   418: dup2_x2
    //   419: dup2_x1
    //   420: pop2
    //   421: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   426: pop
    //   427: ldc 542611016
    //   429: ldc -515346009
    //   431: iushr
    //   432: ldc 4239149
    //   434: ixor
    //   435: iadd
    //   436: swap
    //   437: goto -> 357
    //   440: pop2
    //   441: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   446: iconst_0
    //   447: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   452: checkcast p
    //   455: putstatic p.hdo : Lp;
    //   458: ldc -580855748
    //   460: ldc 1171771850
    //   462: dup_x1
    //   463: isub
    //   464: isub
    //   465: ldc -1370567848
    //   467: ixor
    //   468: ldc ''
    //   470: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   475: checkcast java/lang/StringBuilder
    //   478: goto -> 66
    //   481: pop2
    //   482: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   487: iconst_4
    //   488: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   493: checkcast p
    //   496: putstatic p.jts : Lp;
    //   499: ldc 734047096
    //   501: ldc -1600747769
    //   503: ishl
    //   504: ldc -531252224
    //   506: ixor
    //   507: ldc 'nvn{pnwl|}x{n'
    //   509: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   514: checkcast java/lang/StringBuilder
    //   517: goto -> 357
    //   520: pop2
    //   521: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   526: iconst_2
    //   527: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   532: checkcast p
    //   535: putstatic p.crj : Lp;
    //   538: ldc 580680325
    //   540: dup
    //   541: ishl
    //   542: ldc 1401901216
    //   544: ixor
    //   545: ldc_w 'ई཈ઈࣈঈࣈଈഈઈఈैઈဈ่'
    //   548: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   553: checkcast java/lang/StringBuilder
    //   556: goto -> 155
    //   559: swap
    //   560: ldc_w -231841868
    //   563: ldc_w 1549703889
    //   566: dup
    //   567: iushr
    //   568: imul
    //   569: ldc_w -877270521
    //   572: ixor
    //   573: dup2
    //   574: if_icmpge -> 326
    //   577: pop
    //   578: dup2
    //   579: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   584: sipush #253
    //   587: isub
    //   588: sipush #162
    //   591: iadd
    //   592: bipush #24
    //   594: iadd
    //   595: dup
    //   596: ldc_w 64512
    //   599: iand
    //   600: bipush #10
    //   602: ishr
    //   603: swap
    //   604: bipush #6
    //   606: ishl
    //   607: ior
    //   608: bipush #83
    //   610: isub
    //   611: i2c
    //   612: dup
    //   613: dup2_x2
    //   614: pop2
    //   615: dup2_x2
    //   616: dup2_x1
    //   617: pop2
    //   618: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   623: pop
    //   624: ldc_w 1015717758
    //   627: ldc_w 476284234
    //   630: iand
    //   631: iconst_1
    //   632: ior
    //   633: ldc_w 590182561
    //   636: iand
    //   637: iadd
    //   638: swap
    //   639: goto -> 559
    //   642: swap
    //   643: ldc_w -964651191
    //   646: ldc_w 1794540128
    //   649: ishl
    //   650: ldc_w -964651187
    //   653: ixor
    //   654: dup2
    //   655: if_icmpge -> 440
    //   658: pop
    //   659: dup2
    //   660: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   665: sipush #224
    //   668: isub
    //   669: dup
    //   670: ldc 65535
    //   672: iand
    //   673: iconst_0
    //   674: ishr
    //   675: swap
    //   676: bipush #16
    //   678: ishl
    //   679: ior
    //   680: bipush #87
    //   682: iadd
    //   683: bipush #109
    //   685: isub
    //   686: dup
    //   687: ldc_w 65024
    //   690: iand
    //   691: bipush #9
    //   693: ishr
    //   694: swap
    //   695: bipush #7
    //   697: ishl
    //   698: ior
    //   699: i2c
    //   700: dup
    //   701: dup2_x2
    //   702: pop2
    //   703: dup2_x2
    //   704: dup2_x1
    //   705: pop2
    //   706: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   711: pop
    //   712: ldc_w -1615148974
    //   715: ldc_w 1360517990
    //   718: ldc_w 1981095452
    //   721: ishl
    //   722: ior
    //   723: ldc_w -4536237
    //   726: ixor
    //   727: iadd
    //   728: swap
    //   729: goto -> 642
    //   732: goto -> 780
    //   735: pop2
    //   736: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   741: iconst_3
    //   742: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   747: checkcast p
    //   750: putstatic p.fax : Lp;
    //   753: ldc_w 881937636
    //   756: ldc_w 1512697145
    //   759: ixor
    //   760: iconst_0
    //   761: ior
    //   762: ldc_w -2130293728
    //   765: iand
    //   766: ldc_w 'ᗡᔡᓡᖡቡᒡዡᣡᗡᐡၡᛡᒡᅡᖡᗡ'
    //   769: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   774: checkcast java/lang/StringBuilder
    //   777: goto -> 850
    //   780: ldc_w -538502986
    //   783: ldc_w -18097100
    //   786: ior
    //   787: ldc_w -1057610
    //   790: ixor
    //   791: ldc_w '鋶裶飶諶'
    //   794: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   799: checkcast java/lang/StringBuilder
    //   802: goto -> 642
    //   805: pop2
    //   806: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   811: iconst_5
    //   812: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   817: checkcast p
    //   820: putstatic p.jkb : Lp;
    //   823: ldc_w 1620825764
    //   826: ldc_w -29759984
    //   829: iand
    //   830: iconst_0
    //   831: ior
    //   832: ldc_w 208023587
    //   835: iand
    //   836: ldc_w '籅衅桅桅灅葅桅졅衅ꁅ鱅'
    //   839: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   844: checkcast java/lang/StringBuilder
    //   847: goto -> 559
    //   850: swap
    //   851: ldc_w -812129215
    //   854: dup
    //   855: iushr
    //   856: ldc_w 1741419056
    //   859: ixor
    //   860: dup2
    //   861: if_icmpge -> 481
    //   864: pop
    //   865: dup2
    //   866: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   871: sipush #190
    //   874: ixor
    //   875: sipush #243
    //   878: isub
    //   879: bipush #84
    //   881: iadd
    //   882: dup
    //   883: iconst_0
    //   884: iand
    //   885: bipush #16
    //   887: ishr
    //   888: swap
    //   889: iconst_0
    //   890: ishl
    //   891: ior
    //   892: dup
    //   893: ldc_w 65472
    //   896: iand
    //   897: bipush #6
    //   899: ishr
    //   900: swap
    //   901: bipush #10
    //   903: ishl
    //   904: ior
    //   905: i2c
    //   906: dup
    //   907: dup2_x2
    //   908: pop2
    //   909: dup2_x2
    //   910: dup2_x1
    //   911: pop2
    //   912: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   917: pop
    //   918: ldc_w 2030968410
    //   921: ldc_w 2098144372
    //   924: iadd
    //   925: ldc_w -165854513
    //   928: ixor
    //   929: iadd
    //   930: swap
    //   931: goto -> 850
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1108
    //   3: swap
    //   4: bipush #15
    //   6: ishl
    //   7: goto -> 245
    //   10: lookupswitch default -> 677, 377513469 -> 740, 403838466 -> 821, 656788182 -> 1282, 923420098 -> 1311, 1171053487 -> 1282
    //   60: ldc_w 795760138
    //   63: goto -> 1117
    //   66: iadd
    //   67: goto -> 787
    //   70: isub
    //   71: goto -> 1133
    //   74: ldc_w 1471255507
    //   77: goto -> 358
    //   80: goto -> 322
    //   83: ldc_w 552840607
    //   86: goto -> 318
    //   89: sipush #195
    //   92: goto -> 95
    //   95: iadd
    //   96: goto -> 1093
    //   99: ior
    //   100: goto -> 864
    //   103: ldc_w 1507377371
    //   106: goto -> 534
    //   109: ldc_w 1464091153
    //   112: goto -> 1358
    //   115: isub
    //   116: goto -> 301
    //   119: ishr
    //   120: swap
    //   121: bipush #16
    //   123: goto -> 405
    //   126: ldc_w -851725128
    //   129: goto -> 109
    //   132: bipush #125
    //   134: goto -> 564
    //   137: ishl
    //   138: ior
    //   139: goto -> 1237
    //   142: ldc_w -483335493
    //   145: goto -> 1272
    //   148: ldc_w 975318176
    //   151: goto -> 725
    //   154: dup
    //   155: goto -> 353
    //   158: iand
    //   159: goto -> 442
    //   162: dup_x1
    //   163: iushr
    //   164: goto -> 1252
    //   167: if_icmpge -> 199
    //   170: goto -> 666
    //   173: sipush #200
    //   176: goto -> 1328
    //   179: ldc_w 1350602305
    //   182: goto -> 158
    //   185: iand
    //   186: bipush #9
    //   188: goto -> 307
    //   191: i2c
    //   192: goto -> 1121
    //   195: iadd
    //   196: goto -> 1143
    //   199: pop2
    //   200: invokevirtual toString : ()Ljava/lang/String;
    //   203: ldc p
    //   205: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   208: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   211: astore #6
    //   213: aload_3
    //   214: iconst_3
    //   215: aaload
    //   216: checkcast java/lang/String
    //   219: new java/lang/StringBuilder
    //   222: dup
    //   223: dup2_x1
    //   224: pop2
    //   225: invokespecial <init> : (Ljava/lang/String;)V
    //   228: ldc_w -97538967
    //   231: goto -> 154
    //   234: dup
    //   235: goto -> 933
    //   238: iadd
    //   239: goto -> 60
    //   242: goto -> 1030
    //   245: ior
    //   246: goto -> 380
    //   249: iadd
    //   250: goto -> 420
    //   253: ldc_w 1775114690
    //   256: goto -> 1098
    //   259: ldc_w 1354360561
    //   262: goto -> 115
    //   265: iadd
    //   266: goto -> 1088
    //   269: ldc_w 242323479
    //   272: goto -> 1332
    //   275: ishr
    //   276: swap
    //   277: bipush #6
    //   279: goto -> 844
    //   282: sipush #155
    //   285: ixor
    //   286: goto -> 1060
    //   289: isub
    //   290: goto -> 643
    //   293: ior
    //   294: goto -> 1051
    //   297: ixor
    //   298: goto -> 426
    //   301: ldc_w 1879985146
    //   304: goto -> 297
    //   307: ishr
    //   308: swap
    //   309: bipush #7
    //   311: goto -> 928
    //   314: ior
    //   315: goto -> 576
    //   318: ixor
    //   319: goto -> 760
    //   322: swap
    //   323: dup
    //   324: invokevirtual length : ()I
    //   327: swap
    //   328: dup_x2
    //   329: pop
    //   330: goto -> 708
    //   333: ldc_w 939902307
    //   336: goto -> 249
    //   339: ldc_w 1105549027
    //   342: goto -> 1080
    //   345: iadd
    //   346: goto -> 389
    //   349: iadd
    //   350: goto -> 80
    //   353: dup
    //   354: ishr
    //   355: goto -> 1256
    //   358: ixor
    //   359: goto -> 854
    //   362: if_icmpge -> 968
    //   365: goto -> 572
    //   368: iconst_3
    //   369: goto -> 961
    //   372: dup
    //   373: goto -> 1347
    //   376: ixor
    //   377: goto -> 1111
    //   380: bipush #22
    //   382: goto -> 890
    //   385: ixor
    //   386: goto -> 339
    //   389: i2c
    //   390: goto -> 372
    //   393: ldc_w 1354360561
    //   396: goto -> 619
    //   399: ishr
    //   400: swap
    //   401: iconst_1
    //   402: goto -> 629
    //   405: ishl
    //   406: ior
    //   407: goto -> 436
    //   410: astore_0
    //   411: new java/lang/invoke/MutableCallSite
    //   414: dup
    //   415: aload_0
    //   416: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   419: areturn
    //   420: ldc_w 1782166670
    //   423: goto -> 70
    //   426: ldc_w 1002185749
    //   429: goto -> 779
    //   432: iadd
    //   433: goto -> 501
    //   436: bipush #43
    //   438: isub
    //   439: goto -> 282
    //   442: iadd
    //   443: goto -> 1077
    //   446: ishr
    //   447: swap
    //   448: iconst_2
    //   449: goto -> 137
    //   452: dup
    //   453: goto -> 1041
    //   456: ldc_w 205367502
    //   459: goto -> 432
    //   462: isub
    //   463: goto -> 456
    //   466: bipush #91
    //   468: goto -> 943
    //   471: bipush #62
    //   473: ixor
    //   474: goto -> 653
    //   477: bipush #61
    //   479: goto -> 482
    //   482: ixor
    //   483: goto -> 173
    //   486: ldc 65528
    //   488: goto -> 874
    //   491: if_icmpge -> 599
    //   494: goto -> 552
    //   497: ior
    //   498: goto -> 179
    //   501: ldc_w 627633891
    //   504: goto -> 265
    //   507: aaload
    //   508: goto -> 733
    //   511: ldc_w 939902307
    //   514: goto -> 1244
    //   517: dup2
    //   518: invokevirtual charAt : (I)C
    //   521: goto -> 1336
    //   524: dup
    //   525: ldc 65535
    //   527: goto -> 594
    //   530: i2c
    //   531: goto -> 1299
    //   534: dup
    //   535: iadd
    //   536: goto -> 755
    //   539: ldc_w 1078745601
    //   542: iand
    //   543: goto -> 939
    //   546: bipush #62
    //   548: isub
    //   549: goto -> 530
    //   552: pop
    //   553: goto -> 517
    //   556: iadd
    //   557: goto -> 191
    //   560: dup2
    //   561: goto -> 362
    //   564: iadd
    //   565: goto -> 953
    //   568: iadd
    //   569: goto -> 898
    //   572: pop
    //   573: goto -> 688
    //   576: dup
    //   577: goto -> 486
    //   580: iadd
    //   581: goto -> 848
    //   584: ldc_w -1843350773
    //   587: goto -> 162
    //   590: pop
    //   591: goto -> 126
    //   594: iand
    //   595: iconst_0
    //   596: goto -> 119
    //   599: pop2
    //   600: invokevirtual toString : ()Ljava/lang/String;
    //   603: iconst_0
    //   604: ldc p
    //   606: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   609: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   612: astore #7
    //   614: iload #4
    //   616: goto -> 660
    //   619: isub
    //   620: goto -> 1102
    //   623: ldc_w 2061926258
    //   626: goto -> 238
    //   629: ishl
    //   630: ior
    //   631: goto -> 524
    //   634: bipush #11
    //   636: goto -> 1177
    //   639: iand
    //   640: goto -> 634
    //   643: ldc_w 704859791
    //   646: goto -> 1268
    //   649: ishl
    //   650: goto -> 293
    //   653: dup
    //   654: ldc_w 49152
    //   657: goto -> 1187
    //   660: ldc_w 376908980
    //   663: goto -> 1017
    //   666: pop
    //   667: goto -> 670
    //   670: dup2
    //   671: invokevirtual charAt : (I)C
    //   674: goto -> 452
    //   677: new java/lang/UnsupportedOperationException
    //   680: dup
    //   681: ldc_w 'Unsupported handle type!'
    //   684: invokespecial <init> : (Ljava/lang/String;)V
    //   687: athrow
    //   688: dup2
    //   689: invokevirtual charAt : (I)C
    //   692: goto -> 1071
    //   695: ldc_w 1733730918
    //   698: goto -> 729
    //   701: aload_2
    //   702: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   705: goto -> 410
    //   708: dup2
    //   709: goto -> 167
    //   712: bipush #107
    //   714: goto -> 345
    //   717: ixor
    //   718: goto -> 947
    //   721: iand
    //   722: goto -> 349
    //   725: iand
    //   726: goto -> 908
    //   729: isub
    //   730: goto -> 511
    //   733: dup
    //   734: ifnonnull -> 807
    //   737: goto -> 924
    //   740: aload_0
    //   741: aload #7
    //   743: aload #5
    //   745: aload #6
    //   747: ldc p
    //   749: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   752: goto -> 807
    //   755: iconst_1
    //   756: ior
    //   757: goto -> 539
    //   760: ldc_w 1105549027
    //   763: goto -> 1264
    //   766: ldc_w 283730571
    //   769: goto -> 1001
    //   772: dup
    //   773: ldc_w 32768
    //   776: goto -> 878
    //   779: ixor
    //   780: goto -> 1276
    //   783: ior
    //   784: goto -> 1322
    //   787: ldc_w 627633891
    //   790: goto -> 1183
    //   793: ishl
    //   794: goto -> 904
    //   797: ixor
    //   798: goto -> 1021
    //   801: ldc_w -1355194240
    //   804: goto -> 1295
    //   807: dup
    //   808: getstatic p.jdh : [Ljava/lang/invoke/MethodHandle;
    //   811: swap
    //   812: iload #10
    //   814: goto -> 884
    //   817: ior
    //   818: goto -> 148
    //   821: aload_0
    //   822: aload #7
    //   824: aload #5
    //   826: aload #6
    //   828: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   831: goto -> 807
    //   834: sipush #232
    //   837: goto -> 1067
    //   840: dup2
    //   841: goto -> 491
    //   844: ishl
    //   845: goto -> 314
    //   848: sipush #174
    //   851: goto -> 1193
    //   854: ldc_w 1608415899
    //   857: goto -> 195
    //   860: iand
    //   861: goto -> 1342
    //   864: ldc_w -1517121149
    //   867: goto -> 1084
    //   870: iconst_1
    //   871: goto -> 497
    //   874: iand
    //   875: goto -> 368
    //   878: iand
    //   879: bipush #15
    //   881: goto -> 399
    //   884: ldc_w 552840607
    //   887: goto -> 385
    //   890: ixor
    //   891: goto -> 477
    //   894: iconst_0
    //   895: goto -> 99
    //   898: sipush #143
    //   901: goto -> 376
    //   904: ior
    //   905: goto -> 466
    //   908: swap
    //   909: dup
    //   910: invokevirtual length : ()I
    //   913: swap
    //   914: dup_x2
    //   915: pop
    //   916: goto -> 560
    //   919: iconst_1
    //   920: ishr
    //   921: goto -> 3
    //   924: pop
    //   925: goto -> 1205
    //   928: ishl
    //   929: ior
    //   930: goto -> 471
    //   933: ldc_w 64512
    //   936: goto -> 860
    //   939: iadd
    //   940: goto -> 242
    //   943: iadd
    //   944: goto -> 1025
    //   947: ldc_w 1002185749
    //   950: goto -> 1260
    //   953: dup
    //   954: goto -> 1149
    //   957: iconst_0
    //   958: goto -> 817
    //   961: ishr
    //   962: swap
    //   963: bipush #13
    //   965: goto -> 793
    //   968: pop2
    //   969: invokevirtual toString : ()Ljava/lang/String;
    //   972: astore #5
    //   974: aload_3
    //   975: iconst_2
    //   976: aaload
    //   977: checkcast java/lang/String
    //   980: new java/lang/StringBuilder
    //   983: dup
    //   984: dup2_x1
    //   985: pop2
    //   986: invokespecial <init> : (Ljava/lang/String;)V
    //   989: ldc_w -1076887029
    //   992: goto -> 766
    //   995: ldc_w 1188757980
    //   998: goto -> 289
    //   1001: ixor
    //   1002: goto -> 801
    //   1005: ldc_w 1782166670
    //   1008: goto -> 462
    //   1011: sipush #215
    //   1014: goto -> 580
    //   1017: ixor
    //   1018: goto -> 74
    //   1021: iconst_1
    //   1022: goto -> 783
    //   1025: bipush #75
    //   1027: goto -> 568
    //   1030: swap
    //   1031: dup
    //   1032: invokevirtual length : ()I
    //   1035: swap
    //   1036: dup_x2
    //   1037: pop
    //   1038: goto -> 840
    //   1041: ldc 65534
    //   1043: iand
    //   1044: goto -> 919
    //   1047: ixor
    //   1048: goto -> 234
    //   1051: bipush #124
    //   1053: goto -> 1201
    //   1056: pop
    //   1057: goto -> 103
    //   1060: dup
    //   1061: ldc_w 65024
    //   1064: goto -> 185
    //   1067: iadd
    //   1068: goto -> 89
    //   1071: bipush #36
    //   1073: iadd
    //   1074: goto -> 834
    //   1077: goto -> 908
    //   1080: ixor
    //   1081: goto -> 393
    //   1084: iand
    //   1085: goto -> 1030
    //   1088: swap
    //   1089: aastore
    //   1090: goto -> 701
    //   1093: bipush #81
    //   1095: goto -> 1047
    //   1098: isub
    //   1099: goto -> 623
    //   1102: ldc_w 1879985146
    //   1105: goto -> 717
    //   1108: goto -> 1155
    //   1111: sipush #177
    //   1114: goto -> 556
    //   1117: iadd
    //   1118: goto -> 10
    //   1121: dup
    //   1122: dup2_x2
    //   1123: pop2
    //   1124: dup2_x2
    //   1125: dup2_x1
    //   1126: pop2
    //   1127: invokevirtual setCharAt : (IC)V
    //   1130: goto -> 590
    //   1133: ldc_w 205367502
    //   1136: goto -> 66
    //   1139: isub
    //   1140: goto -> 333
    //   1143: ldc_w 906172987
    //   1146: goto -> 1197
    //   1149: ldc_w 63488
    //   1152: goto -> 639
    //   1155: aload_3
    //   1156: iconst_4
    //   1157: aaload
    //   1158: checkcast java/lang/Integer
    //   1161: invokevirtual intValue : ()I
    //   1164: istore #10
    //   1166: goto -> 1169
    //   1169: getstatic p.jdh : [Ljava/lang/invoke/MethodHandle;
    //   1172: iload #10
    //   1174: goto -> 83
    //   1177: ishr
    //   1178: swap
    //   1179: iconst_5
    //   1180: goto -> 649
    //   1183: iadd
    //   1184: goto -> 507
    //   1187: iand
    //   1188: bipush #14
    //   1190: goto -> 446
    //   1193: ixor
    //   1194: goto -> 132
    //   1197: ixor
    //   1198: goto -> 269
    //   1201: iadd
    //   1202: goto -> 712
    //   1205: aload_3
    //   1206: iconst_0
    //   1207: aaload
    //   1208: checkcast java/lang/Integer
    //   1211: invokevirtual intValue : ()I
    //   1214: istore #4
    //   1216: aload_3
    //   1217: iconst_1
    //   1218: aaload
    //   1219: checkcast java/lang/String
    //   1222: new java/lang/StringBuilder
    //   1225: dup
    //   1226: dup2_x1
    //   1227: pop2
    //   1228: invokespecial <init> : (Ljava/lang/String;)V
    //   1231: ldc_w -1771614621
    //   1234: goto -> 584
    //   1237: sipush #140
    //   1240: ixor
    //   1241: goto -> 546
    //   1244: iadd
    //   1245: goto -> 1005
    //   1248: pop
    //   1249: goto -> 142
    //   1252: iushr
    //   1253: goto -> 957
    //   1256: ishl
    //   1257: goto -> 894
    //   1260: ixor
    //   1261: goto -> 695
    //   1264: ixor
    //   1265: goto -> 259
    //   1268: isub
    //   1269: goto -> 253
    //   1272: dup
    //   1273: goto -> 797
    //   1276: ldc_w 1733730918
    //   1279: goto -> 1139
    //   1282: aload_0
    //   1283: aload #7
    //   1285: aload #5
    //   1287: aload #6
    //   1289: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1292: goto -> 807
    //   1295: ixor
    //   1296: goto -> 322
    //   1299: dup
    //   1300: dup2_x2
    //   1301: pop2
    //   1302: dup2_x2
    //   1303: dup2_x1
    //   1304: pop2
    //   1305: invokevirtual setCharAt : (IC)V
    //   1308: goto -> 1056
    //   1311: aload_0
    //   1312: aload #7
    //   1314: aload #6
    //   1316: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1319: goto -> 807
    //   1322: ldc_w -1407854721
    //   1325: goto -> 721
    //   1328: iadd
    //   1329: goto -> 1011
    //   1332: ixor
    //   1333: goto -> 995
    //   1336: bipush #62
    //   1338: ixor
    //   1339: goto -> 772
    //   1342: bipush #10
    //   1344: goto -> 275
    //   1347: dup2_x2
    //   1348: pop2
    //   1349: dup2_x2
    //   1350: dup2_x1
    //   1351: pop2
    //   1352: invokevirtual setCharAt : (IC)V
    //   1355: goto -> 1248
    //   1358: imul
    //   1359: goto -> 870
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1160
    //   3: dup2
    //   4: goto -> 869
    //   7: ldc_w 65472
    //   10: goto -> 593
    //   13: dup2
    //   14: invokevirtual charAt : (I)C
    //   17: goto -> 1129
    //   20: ldc_w 63488
    //   23: goto -> 1381
    //   26: iadd
    //   27: goto -> 765
    //   30: bipush #55
    //   32: goto -> 790
    //   35: ldc_w 2130643808
    //   38: goto -> 168
    //   41: ishr
    //   42: swap
    //   43: bipush #10
    //   45: goto -> 900
    //   48: bipush #6
    //   50: isub
    //   51: goto -> 308
    //   54: dup
    //   55: ldc 65504
    //   57: goto -> 1389
    //   60: pop
    //   61: goto -> 1359
    //   64: pop2
    //   65: invokevirtual toString : ()Ljava/lang/String;
    //   68: astore #5
    //   70: aload_3
    //   71: iconst_2
    //   72: aaload
    //   73: checkcast java/lang/String
    //   76: new java/lang/StringBuilder
    //   79: dup
    //   80: dup2_x1
    //   81: pop2
    //   82: invokespecial <init> : (Ljava/lang/String;)V
    //   85: ldc_w 1345906393
    //   88: goto -> 634
    //   91: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   94: goto -> 300
    //   97: isub
    //   98: goto -> 547
    //   101: ldc_w 1700727867
    //   104: goto -> 462
    //   107: ishr
    //   108: swap
    //   109: iconst_1
    //   110: goto -> 1261
    //   113: getstatic p.jdh : [Ljava/lang/invoke/MethodHandle;
    //   116: iload #10
    //   118: goto -> 1013
    //   121: dup
    //   122: getstatic p.jdh : [Ljava/lang/invoke/MethodHandle;
    //   125: swap
    //   126: iload #10
    //   128: goto -> 364
    //   131: iand
    //   132: goto -> 992
    //   135: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   138: goto -> 300
    //   141: ishr
    //   142: swap
    //   143: bipush #16
    //   145: goto -> 172
    //   148: dup2_x2
    //   149: pop2
    //   150: dup2_x2
    //   151: dup2_x1
    //   152: pop2
    //   153: invokevirtual setCharAt : (IC)V
    //   156: goto -> 494
    //   159: bipush #83
    //   161: goto -> 778
    //   164: iadd
    //   165: goto -> 774
    //   168: iadd
    //   169: goto -> 1178
    //   172: ishl
    //   173: goto -> 808
    //   176: iconst_0
    //   177: goto -> 141
    //   180: dup
    //   181: goto -> 1283
    //   184: ishl
    //   185: ior
    //   186: goto -> 439
    //   189: sipush #200
    //   192: goto -> 320
    //   195: new java/lang/UnsupportedOperationException
    //   198: dup
    //   199: ldc_w 'Unsupported handle type!'
    //   202: invokespecial <init> : (Ljava/lang/String;)V
    //   205: athrow
    //   206: ldc_w 1307918780
    //   209: goto -> 664
    //   212: iadd
    //   213: goto -> 614
    //   216: sipush #189
    //   219: goto -> 746
    //   222: ldc_w 746133537
    //   225: goto -> 212
    //   228: lookupswitch default -> 195, 150404641 -> 1003, 774713353 -> 427, 932437308 -> 135, 2142185227 -> 91
    //   272: iadd
    //   273: goto -> 604
    //   276: bipush #126
    //   278: goto -> 855
    //   281: iadd
    //   282: goto -> 1141
    //   285: bipush #12
    //   287: goto -> 875
    //   290: bipush #9
    //   292: ishr
    //   293: goto -> 324
    //   296: ixor
    //   297: goto -> 844
    //   300: iload #11
    //   302: ifeq -> 121
    //   305: goto -> 771
    //   308: dup
    //   309: ldc 57344
    //   311: goto -> 523
    //   314: bipush #86
    //   316: iadd
    //   317: goto -> 48
    //   320: iadd
    //   321: goto -> 1253
    //   324: swap
    //   325: bipush #7
    //   327: ishl
    //   328: ior
    //   329: goto -> 54
    //   332: dup2
    //   333: goto -> 336
    //   336: if_icmpge -> 64
    //   339: goto -> 1187
    //   342: if_icmpge -> 1196
    //   345: goto -> 865
    //   348: ldc_w -801620305
    //   351: goto -> 834
    //   354: ldc_w 1148165412
    //   357: goto -> 910
    //   360: ixor
    //   361: goto -> 917
    //   364: ldc_w 1101246879
    //   367: goto -> 558
    //   370: ldc_w 882213691
    //   373: goto -> 921
    //   376: ldc_w 838725827
    //   379: goto -> 498
    //   382: iadd
    //   383: goto -> 449
    //   386: goto -> 844
    //   389: ldc_w -887170935
    //   392: goto -> 360
    //   395: ior
    //   396: goto -> 502
    //   399: ldc_w 65024
    //   402: iand
    //   403: goto -> 290
    //   406: isub
    //   407: goto -> 376
    //   410: ldc_w 1640437239
    //   413: goto -> 97
    //   416: ishl
    //   417: ior
    //   418: goto -> 1293
    //   421: ishr
    //   422: swap
    //   423: iconst_5
    //   424: goto -> 726
    //   427: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   430: goto -> 300
    //   433: ldc_w 1896145728
    //   436: goto -> 1369
    //   439: bipush #26
    //   441: ixor
    //   442: goto -> 904
    //   445: iconst_0
    //   446: goto -> 1035
    //   449: ldc_w 480835600
    //   452: goto -> 786
    //   455: dup2
    //   456: invokevirtual charAt : (I)C
    //   459: goto -> 512
    //   462: iadd
    //   463: goto -> 1303
    //   466: ior
    //   467: goto -> 30
    //   470: iadd
    //   471: goto -> 704
    //   474: iadd
    //   475: goto -> 445
    //   478: ldc_w 1797399677
    //   481: goto -> 755
    //   484: i2c
    //   485: goto -> 710
    //   488: bipush #110
    //   490: ixor
    //   491: goto -> 1061
    //   494: pop
    //   495: goto -> 370
    //   498: iadd
    //   499: goto -> 1277
    //   502: ldc_w 236012320
    //   505: goto -> 583
    //   508: dup
    //   509: goto -> 399
    //   512: sipush #168
    //   515: isub
    //   516: goto -> 285
    //   519: isub
    //   520: goto -> 1265
    //   523: iand
    //   524: bipush #13
    //   526: goto -> 624
    //   529: ishr
    //   530: swap
    //   531: bipush #16
    //   533: goto -> 1167
    //   536: ishr
    //   537: swap
    //   538: bipush #11
    //   540: goto -> 184
    //   543: ishl
    //   544: goto -> 668
    //   547: ldc_w 1896145728
    //   550: goto -> 1347
    //   553: ldc 65535
    //   555: goto -> 932
    //   558: ixor
    //   559: goto -> 957
    //   562: ldc_w 32768
    //   565: goto -> 610
    //   568: ior
    //   569: goto -> 276
    //   572: swap
    //   573: dup
    //   574: invokevirtual length : ()I
    //   577: swap
    //   578: dup_x2
    //   579: pop
    //   580: goto -> 332
    //   583: iand
    //   584: goto -> 572
    //   587: ldc_w 2117037482
    //   590: goto -> 1009
    //   593: iand
    //   594: goto -> 1124
    //   597: ishr
    //   598: swap
    //   599: bipush #6
    //   601: goto -> 543
    //   604: sipush #130
    //   607: goto -> 519
    //   610: iand
    //   611: goto -> 1053
    //   614: ldc_w 2034111302
    //   617: goto -> 676
    //   620: dup
    //   621: goto -> 148
    //   624: ishr
    //   625: swap
    //   626: iconst_3
    //   627: goto -> 416
    //   630: ixor
    //   631: goto -> 879
    //   634: ldc_w 541261182
    //   637: goto -> 474
    //   640: ldc_w -1926954561
    //   643: ixor
    //   644: goto -> 800
    //   647: iconst_0
    //   648: istore #11
    //   650: aload_3
    //   651: iconst_4
    //   652: aaload
    //   653: checkcast java/lang/Integer
    //   656: invokevirtual intValue : ()I
    //   659: istore #10
    //   661: goto -> 113
    //   664: iand
    //   665: goto -> 1039
    //   668: ior
    //   669: goto -> 1156
    //   672: ixor
    //   673: goto -> 794
    //   676: ixor
    //   677: goto -> 228
    //   680: ldc_w 50679981
    //   683: goto -> 1078
    //   686: dup
    //   687: goto -> 20
    //   690: iand
    //   691: bipush #7
    //   693: goto -> 1071
    //   696: pop
    //   697: goto -> 13
    //   700: iadd
    //   701: goto -> 680
    //   704: ldc_w 1207060999
    //   707: goto -> 1365
    //   710: dup
    //   711: dup2_x2
    //   712: pop2
    //   713: dup2_x2
    //   714: dup2_x1
    //   715: pop2
    //   716: invokevirtual setCharAt : (IC)V
    //   719: goto -> 730
    //   722: ixor
    //   723: goto -> 410
    //   726: ishl
    //   727: goto -> 892
    //   730: pop
    //   731: goto -> 348
    //   734: bipush #113
    //   736: goto -> 1385
    //   739: dup
    //   740: ifnonnull -> 300
    //   743: goto -> 1313
    //   746: iadd
    //   747: goto -> 484
    //   750: bipush #11
    //   752: goto -> 1088
    //   755: isub
    //   756: goto -> 812
    //   759: ldc_w 2117037482
    //   762: goto -> 26
    //   765: ldc_w 1797399677
    //   768: goto -> 1333
    //   771: goto -> 885
    //   774: ishr
    //   775: goto -> 953
    //   778: isub
    //   779: goto -> 896
    //   782: ixor
    //   783: goto -> 189
    //   786: ixor
    //   787: goto -> 1317
    //   790: iadd
    //   791: goto -> 734
    //   794: ldc_w 1321081962
    //   797: goto -> 406
    //   800: iadd
    //   801: goto -> 1184
    //   804: ixor
    //   805: goto -> 216
    //   808: ior
    //   809: goto -> 686
    //   812: aaload
    //   813: goto -> 739
    //   816: ldc_w 1336521802
    //   819: goto -> 700
    //   822: dup
    //   823: dup2_x2
    //   824: pop2
    //   825: dup2_x2
    //   826: dup2_x1
    //   827: pop2
    //   828: invokevirtual setCharAt : (IC)V
    //   831: goto -> 60
    //   834: ldc_w -307976997
    //   837: goto -> 859
    //   840: iadd
    //   841: goto -> 1398
    //   844: swap
    //   845: dup
    //   846: invokevirtual length : ()I
    //   849: swap
    //   850: dup_x2
    //   851: pop
    //   852: goto -> 3
    //   855: iadd
    //   856: goto -> 936
    //   859: ldc_w 1548028957
    //   862: goto -> 164
    //   865: pop
    //   866: goto -> 455
    //   869: if_icmpge -> 963
    //   872: goto -> 696
    //   875: ixor
    //   876: goto -> 1239
    //   879: ldc_w 260953374
    //   882: goto -> 382
    //   885: aload_2
    //   886: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   889: goto -> 1243
    //   892: ior
    //   893: goto -> 942
    //   896: dup
    //   897: goto -> 562
    //   900: ishl
    //   901: goto -> 466
    //   904: dup
    //   905: ldc 65408
    //   907: goto -> 690
    //   910: ldc_w 1680416316
    //   913: ior
    //   914: goto -> 1309
    //   917: iadd
    //   918: goto -> 386
    //   921: ldc_w -1485799043
    //   924: isub
    //   925: goto -> 640
    //   928: iconst_0
    //   929: goto -> 395
    //   932: iand
    //   933: goto -> 176
    //   936: sipush #195
    //   939: goto -> 1067
    //   942: sipush #140
    //   945: goto -> 782
    //   948: swap
    //   949: aastore
    //   950: goto -> 885
    //   953: iconst_1
    //   954: goto -> 1377
    //   957: ldc_w 260953374
    //   960: goto -> 281
    //   963: pop2
    //   964: invokevirtual toString : ()Ljava/lang/String;
    //   967: ldc p
    //   969: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   972: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   975: invokevirtual returnType : ()Ljava/lang/Class;
    //   978: astore #7
    //   980: aload_0
    //   981: aload #6
    //   983: aload #5
    //   985: aload #7
    //   987: iload #4
    //   989: goto -> 1172
    //   992: swap
    //   993: dup
    //   994: invokevirtual length : ()I
    //   997: swap
    //   998: dup_x2
    //   999: pop
    //   1000: goto -> 1299
    //   1003: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1006: goto -> 300
    //   1009: iadd
    //   1010: goto -> 478
    //   1013: ldc_w 1101246879
    //   1016: goto -> 630
    //   1019: nop
    //   1020: nop
    //   1021: nop
    //   1022: nop
    //   1023: nop
    //   1024: athrow
    //   1025: bipush #10
    //   1027: goto -> 597
    //   1030: bipush #11
    //   1032: goto -> 421
    //   1035: ior
    //   1036: goto -> 1271
    //   1039: ldc_w 89129260
    //   1042: goto -> 296
    //   1045: isub
    //   1046: goto -> 433
    //   1049: iand
    //   1050: goto -> 1025
    //   1053: bipush #15
    //   1055: goto -> 107
    //   1058: goto -> 1092
    //   1061: dup
    //   1062: ldc 65535
    //   1064: goto -> 1136
    //   1067: iadd
    //   1068: goto -> 180
    //   1071: ishr
    //   1072: swap
    //   1073: bipush #9
    //   1075: goto -> 1354
    //   1078: isub
    //   1079: goto -> 759
    //   1082: ldc_w 1958560776
    //   1085: goto -> 1147
    //   1088: iand
    //   1089: goto -> 1329
    //   1092: aload_3
    //   1093: iconst_0
    //   1094: aaload
    //   1095: checkcast java/lang/Integer
    //   1098: invokevirtual intValue : ()I
    //   1101: istore #4
    //   1103: aload_3
    //   1104: iconst_1
    //   1105: aaload
    //   1106: checkcast java/lang/String
    //   1109: new java/lang/StringBuilder
    //   1112: dup
    //   1113: dup2_x1
    //   1114: pop2
    //   1115: invokespecial <init> : (Ljava/lang/String;)V
    //   1118: ldc_w -1323929506
    //   1121: goto -> 354
    //   1124: bipush #6
    //   1126: goto -> 41
    //   1129: sipush #155
    //   1132: isub
    //   1133: goto -> 159
    //   1136: iand
    //   1137: iconst_0
    //   1138: goto -> 529
    //   1141: ldc_w 480835600
    //   1144: goto -> 722
    //   1147: imul
    //   1148: goto -> 389
    //   1151: bipush #24
    //   1153: goto -> 272
    //   1156: dup
    //   1157: goto -> 553
    //   1160: goto -> 647
    //   1163: iadd
    //   1164: goto -> 816
    //   1167: ishl
    //   1168: ior
    //   1169: goto -> 314
    //   1172: ldc_w 597487720
    //   1175: goto -> 1289
    //   1178: ldc_w 1176563470
    //   1181: goto -> 1343
    //   1184: goto -> 572
    //   1187: pop
    //   1188: goto -> 1232
    //   1191: bipush #52
    //   1193: goto -> 804
    //   1196: pop2
    //   1197: invokevirtual toString : ()Ljava/lang/String;
    //   1200: iconst_0
    //   1201: ldc p
    //   1203: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1206: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1209: astore #6
    //   1211: aload_3
    //   1212: iconst_3
    //   1213: aaload
    //   1214: checkcast java/lang/String
    //   1217: new java/lang/StringBuilder
    //   1220: dup
    //   1221: dup2_x1
    //   1222: pop2
    //   1223: invokespecial <init> : (Ljava/lang/String;)V
    //   1226: ldc_w -1789361361
    //   1229: goto -> 206
    //   1232: dup2
    //   1233: invokevirtual charAt : (I)C
    //   1236: goto -> 508
    //   1239: dup
    //   1240: goto -> 7
    //   1243: astore_0
    //   1244: new java/lang/invoke/MutableCallSite
    //   1247: dup
    //   1248: aload_0
    //   1249: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1252: areturn
    //   1253: i2c
    //   1254: goto -> 822
    //   1257: iadd
    //   1258: goto -> 1191
    //   1261: ishl
    //   1262: goto -> 568
    //   1265: sipush #233
    //   1268: goto -> 1257
    //   1271: ldc_w 167774472
    //   1274: goto -> 131
    //   1277: ldc_w 1948647165
    //   1280: goto -> 470
    //   1283: ldc_w 64512
    //   1286: goto -> 1049
    //   1289: isub
    //   1290: goto -> 1337
    //   1293: bipush #117
    //   1295: ixor
    //   1296: goto -> 1394
    //   1299: dup2
    //   1300: goto -> 342
    //   1303: ldc_w 1336521802
    //   1306: goto -> 840
    //   1309: imul
    //   1310: goto -> 928
    //   1313: pop
    //   1314: goto -> 1058
    //   1317: ldc_w 1640437239
    //   1320: goto -> 1045
    //   1323: ldc_w 1700727867
    //   1326: goto -> 1163
    //   1329: iadd
    //   1330: goto -> 1351
    //   1333: isub
    //   1334: goto -> 948
    //   1337: ldc_w 462939552
    //   1340: goto -> 672
    //   1343: isub
    //   1344: goto -> 222
    //   1347: isub
    //   1348: goto -> 1323
    //   1351: goto -> 992
    //   1354: ishl
    //   1355: ior
    //   1356: goto -> 488
    //   1359: ldc_w -1380423023
    //   1362: goto -> 1082
    //   1365: ixor
    //   1366: goto -> 35
    //   1369: isub
    //   1370: goto -> 101
    //   1373: isub
    //   1374: goto -> 587
    //   1377: ior
    //   1378: goto -> 750
    //   1381: iand
    //   1382: goto -> 1030
    //   1385: ixor
    //   1386: goto -> 1151
    //   1389: iand
    //   1390: iconst_5
    //   1391: goto -> 536
    //   1394: i2c
    //   1395: goto -> 620
    //   1398: ldc_w 50679981
    //   1401: goto -> 1373
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\p.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */