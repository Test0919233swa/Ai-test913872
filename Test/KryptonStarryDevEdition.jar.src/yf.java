import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum yf {
  bo, fi, jtx, xcp, xi;
  
  public int aw;
  
  public static final MethodHandle[] vkoq;
  
  yf(int paramInt1) {
    this.aw = paramInt1;
  }
  
  public int wwo() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: ireturn
    //   10: goto -> 3
  }
  
  static {
    // Byte code:
    //   0: ldc -739981593
    //   2: ldc 749236662
    //   4: imul
    //   5: ldc -603365608
    //   7: ixor
    //   8: anewarray java/lang/invoke/MethodHandle
    //   11: putstatic yf.vkoq : [Ljava/lang/invoke/MethodHandle;
    //   14: goto -> 467
    //   17: swap
    //   18: ldc -2134656023
    //   20: ldc -62192465
    //   22: ixor
    //   23: iconst_0
    //   24: ior
    //   25: ldc 6308004
    //   27: iand
    //   28: dup2
    //   29: if_icmpge -> 152
    //   32: pop
    //   33: dup2
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   39: iconst_2
    //   40: isub
    //   41: sipush #151
    //   44: iadd
    //   45: dup
    //   46: ldc 65504
    //   48: iand
    //   49: iconst_5
    //   50: ishr
    //   51: swap
    //   52: bipush #11
    //   54: ishl
    //   55: ior
    //   56: bipush #36
    //   58: isub
    //   59: dup
    //   60: ldc 65024
    //   62: iand
    //   63: bipush #9
    //   65: ishr
    //   66: swap
    //   67: bipush #7
    //   69: ishl
    //   70: ior
    //   71: i2c
    //   72: dup
    //   73: dup2_x2
    //   74: pop2
    //   75: dup2_x2
    //   76: dup2_x1
    //   77: pop2
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   83: pop
    //   84: ldc 32178393
    //   86: dup
    //   87: ishr
    //   88: iconst_1
    //   89: ior
    //   90: ldc -1056289403
    //   92: iand
    //   93: iadd
    //   94: swap
    //   95: goto -> 17
    //   98: ldc 1364445353
    //   100: ldc -1768104663
    //   102: ishr
    //   103: iconst_0
    //   104: ior
    //   105: ldc -1203289591
    //   107: iand
    //   108: ldc '䇩䧩㧩䇩⧩駩ꇩ'
    //   110: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   115: checkcast java/lang/StringBuilder
    //   118: goto -> 564
    //   121: pop2
    //   122: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   127: iconst_4
    //   128: iconst_4
    //   129: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/Object;
    //   134: checkcast yf
    //   137: putstatic yf.xi : Lyf;
    //   140: <illegal opcode> JNT : ()[Lyf;
    //   145: checkcast [Lyf;
    //   148: putstatic yf.wi : [Lyf;
    //   151: return
    //   152: pop2
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   158: iconst_1
    //   159: iconst_1
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/Object;
    //   165: checkcast yf
    //   168: putstatic yf.fi : Lyf;
    //   171: ldc 1603474514
    //   173: ldc -2073194271
    //   175: ior
    //   176: iconst_0
    //   177: ior
    //   178: ldc 536870924
    //   180: iand
    //   181: ldc '顺驺ꁺ険繺鑺'
    //   183: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   188: checkcast java/lang/StringBuilder
    //   191: goto -> 294
    //   194: swap
    //   195: ldc -1104755295
    //   197: ldc 62915173
    //   199: ishr
    //   200: ldc -34523605
    //   202: ixor
    //   203: dup2
    //   204: if_icmpge -> 121
    //   207: pop
    //   208: dup2
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   214: bipush #87
    //   216: ixor
    //   217: sipush #227
    //   220: ixor
    //   221: bipush #37
    //   223: iadd
    //   224: bipush #25
    //   226: iadd
    //   227: iconst_4
    //   228: iadd
    //   229: i2c
    //   230: dup
    //   231: dup2_x2
    //   232: pop2
    //   233: dup2_x2
    //   234: dup2_x1
    //   235: pop2
    //   236: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   241: pop
    //   242: ldc 846099653
    //   244: dup
    //   245: ior
    //   246: iconst_0
    //   247: ior
    //   248: ldc -1988034271
    //   250: iand
    //   251: iadd
    //   252: swap
    //   253: goto -> 194
    //   256: pop2
    //   257: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   262: iconst_0
    //   263: iconst_0
    //   264: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/Object;
    //   269: checkcast yf
    //   272: putstatic yf.bo : Lyf;
    //   275: ldc -1089592081
    //   277: dup
    //   278: ixor
    //   279: iconst_0
    //   280: ixor
    //   281: ldc 'Ͻ䏽쏼Ͻ'
    //   283: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   288: checkcast java/lang/StringBuilder
    //   291: goto -> 17
    //   294: swap
    //   295: ldc -384080616
    //   297: dup
    //   298: iadd
    //   299: ldc -768161226
    //   301: ixor
    //   302: dup2
    //   303: if_icmpge -> 385
    //   306: pop
    //   307: dup2
    //   308: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   313: dup
    //   314: ldc 65504
    //   316: iand
    //   317: iconst_5
    //   318: ishr
    //   319: swap
    //   320: bipush #11
    //   322: ishl
    //   323: ior
    //   324: dup
    //   325: ldc 49152
    //   327: iand
    //   328: bipush #14
    //   330: ishr
    //   331: swap
    //   332: iconst_2
    //   333: ishl
    //   334: ior
    //   335: bipush #79
    //   337: isub
    //   338: dup
    //   339: ldc 65472
    //   341: iand
    //   342: bipush #6
    //   344: ishr
    //   345: swap
    //   346: bipush #10
    //   348: ishl
    //   349: ior
    //   350: sipush #253
    //   353: isub
    //   354: i2c
    //   355: dup
    //   356: dup2_x2
    //   357: pop2
    //   358: dup2_x2
    //   359: dup2_x1
    //   360: pop2
    //   361: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   366: pop
    //   367: ldc 224045111
    //   369: ldc 1055474445
    //   371: ldc -1907358300
    //   373: ishr
    //   374: iadd
    //   375: iconst_1
    //   376: ior
    //   377: ldc 1814331521
    //   379: iand
    //   380: iadd
    //   381: swap
    //   382: goto -> 294
    //   385: pop2
    //   386: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   391: iconst_2
    //   392: iconst_2
    //   393: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/Object;
    //   398: checkcast yf
    //   401: putstatic yf.jtx : Lyf;
    //   404: ldc 621094692
    //   406: ldc -1260620593
    //   408: ishr
    //   409: iconst_0
    //   410: ior
    //   411: ldc -1617645451
    //   413: iand
    //   414: ldc '쀮.0'
    //   416: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   421: checkcast java/lang/StringBuilder
    //   424: goto -> 470
    //   427: pop2
    //   428: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   433: iconst_3
    //   434: iconst_3
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/Object;
    //   440: checkcast yf
    //   443: putstatic yf.xcp : Lyf;
    //   446: ldc -672889059
    //   448: ldc -458483557
    //   450: ior
    //   451: ldc -135487585
    //   453: ixor
    //   454: ldc '¾¹¡·¥¦'
    //   456: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   461: checkcast java/lang/StringBuilder
    //   464: goto -> 194
    //   467: goto -> 98
    //   470: swap
    //   471: ldc 975037041
    //   473: dup
    //   474: ishl
    //   475: iconst_3
    //   476: ior
    //   477: ldc 822721167
    //   479: iand
    //   480: dup2
    //   481: if_icmpge -> 427
    //   484: pop
    //   485: dup2
    //   486: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   491: dup
    //   492: ldc 65408
    //   494: iand
    //   495: bipush #7
    //   497: ishr
    //   498: swap
    //   499: bipush #9
    //   501: ishl
    //   502: ior
    //   503: dup
    //   504: ldc_w 64512
    //   507: iand
    //   508: bipush #10
    //   510: ishr
    //   511: swap
    //   512: bipush #6
    //   514: ishl
    //   515: ior
    //   516: dup
    //   517: ldc_w 57344
    //   520: iand
    //   521: bipush #13
    //   523: ishr
    //   524: swap
    //   525: iconst_3
    //   526: ishl
    //   527: ior
    //   528: bipush #16
    //   530: isub
    //   531: sipush #231
    //   534: ixor
    //   535: i2c
    //   536: dup
    //   537: dup2_x2
    //   538: pop2
    //   539: dup2_x2
    //   540: dup2_x1
    //   541: pop2
    //   542: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   547: pop
    //   548: ldc_w -1837124404
    //   551: ldc_w -1175779463
    //   554: ixor
    //   555: ldc_w 731165620
    //   558: ixor
    //   559: iadd
    //   560: swap
    //   561: goto -> 470
    //   564: swap
    //   565: ldc_w 1242092824
    //   568: ldc_w -1479867888
    //   571: iand
    //   572: bipush #7
    //   574: ior
    //   575: ldc_w 1489134671
    //   578: iand
    //   579: dup2
    //   580: if_icmpge -> 256
    //   583: pop
    //   584: dup2
    //   585: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   590: sipush #245
    //   593: isub
    //   594: sipush #252
    //   597: isub
    //   598: dup
    //   599: ldc_w 63488
    //   602: iand
    //   603: bipush #11
    //   605: ishr
    //   606: swap
    //   607: iconst_5
    //   608: ishl
    //   609: ior
    //   610: bipush #88
    //   612: iadd
    //   613: sipush #233
    //   616: iadd
    //   617: i2c
    //   618: dup
    //   619: dup2_x2
    //   620: pop2
    //   621: dup2_x2
    //   622: dup2_x1
    //   623: pop2
    //   624: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   629: pop
    //   630: ldc_w -783817360
    //   633: ldc_w 1668006576
    //   636: isub
    //   637: iconst_1
    //   638: ior
    //   639: ldc_w 33704989
    //   642: iand
    //   643: iadd
    //   644: swap
    //   645: goto -> 564
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1177
    //   3: sipush #172
    //   6: goto -> 521
    //   9: ldc_w 32768
    //   12: goto -> 934
    //   15: ldc_w 1379475086
    //   18: goto -> 311
    //   21: ldc_w 2114577783
    //   24: goto -> 541
    //   27: ixor
    //   28: goto -> 560
    //   31: ishl
    //   32: ior
    //   33: goto -> 343
    //   36: iand
    //   37: goto -> 1402
    //   40: ixor
    //   41: goto -> 402
    //   44: iconst_0
    //   45: goto -> 600
    //   48: pop
    //   49: goto -> 1186
    //   52: ior
    //   53: goto -> 15
    //   56: bipush #15
    //   58: goto -> 980
    //   61: bipush #44
    //   63: isub
    //   64: goto -> 1372
    //   67: ixor
    //   68: goto -> 812
    //   71: aload_0
    //   72: aload #7
    //   74: aload #5
    //   76: aload #6
    //   78: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   81: goto -> 460
    //   84: iadd
    //   85: goto -> 305
    //   88: imul
    //   89: goto -> 380
    //   92: ldc_w 65520
    //   95: goto -> 785
    //   98: ixor
    //   99: goto -> 506
    //   102: ldc_w 370454279
    //   105: goto -> 27
    //   108: ldc_w 2124207684
    //   111: goto -> 556
    //   114: iadd
    //   115: goto -> 21
    //   118: iadd
    //   119: goto -> 1024
    //   122: dup
    //   123: goto -> 755
    //   126: ishr
    //   127: swap
    //   128: bipush #12
    //   130: goto -> 315
    //   133: ldc_w 2114577783
    //   136: goto -> 1423
    //   139: ldc_w 694952046
    //   142: goto -> 394
    //   145: ldc_w 1482175045
    //   148: goto -> 926
    //   151: ior
    //   152: goto -> 1427
    //   155: ldc_w 492083862
    //   158: goto -> 938
    //   161: dup
    //   162: goto -> 1225
    //   165: iand
    //   166: iconst_5
    //   167: goto -> 789
    //   170: ixor
    //   171: goto -> 1067
    //   174: ldc_w -1351225005
    //   177: goto -> 88
    //   180: iconst_0
    //   181: goto -> 52
    //   184: dup
    //   185: ldc_w 64512
    //   188: goto -> 1171
    //   191: dup2
    //   192: goto -> 699
    //   195: ldc_w 1482175045
    //   198: goto -> 488
    //   201: ixor
    //   202: goto -> 1435
    //   205: ldc_w 1669998932
    //   208: goto -> 1439
    //   211: aload_0
    //   212: aload #7
    //   214: aload #6
    //   216: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   219: goto -> 460
    //   222: aload_3
    //   223: iconst_0
    //   224: aaload
    //   225: checkcast java/lang/Integer
    //   228: invokevirtual intValue : ()I
    //   231: istore #4
    //   233: aload_3
    //   234: iconst_1
    //   235: aaload
    //   236: checkcast java/lang/String
    //   239: new java/lang/StringBuilder
    //   242: dup
    //   243: dup2_x1
    //   244: pop2
    //   245: invokespecial <init> : (Ljava/lang/String;)V
    //   248: ldc_w -891567469
    //   251: goto -> 608
    //   254: iand
    //   255: bipush #12
    //   257: goto -> 876
    //   260: sipush #183
    //   263: goto -> 1203
    //   266: ishr
    //   267: swap
    //   268: bipush #6
    //   270: goto -> 1410
    //   273: ior
    //   274: goto -> 338
    //   277: ishl
    //   278: ior
    //   279: goto -> 942
    //   282: ishl
    //   283: goto -> 1232
    //   286: ixor
    //   287: goto -> 1119
    //   290: swap
    //   291: dup
    //   292: invokevirtual length : ()I
    //   295: swap
    //   296: dup_x2
    //   297: pop
    //   298: goto -> 1406
    //   301: iadd
    //   302: goto -> 155
    //   305: ldc_w 500150558
    //   308: goto -> 853
    //   311: iand
    //   312: goto -> 492
    //   315: ishl
    //   316: goto -> 151
    //   319: iand
    //   320: goto -> 180
    //   323: bipush #103
    //   325: goto -> 355
    //   328: iand
    //   329: goto -> 1207
    //   332: ldc_w 2058983025
    //   335: goto -> 477
    //   338: bipush #8
    //   340: goto -> 1270
    //   343: i2c
    //   344: goto -> 122
    //   347: swap
    //   348: bipush #14
    //   350: ishl
    //   351: ior
    //   352: goto -> 510
    //   355: isub
    //   356: goto -> 3
    //   359: isub
    //   360: goto -> 1103
    //   363: dup
    //   364: dup2_x2
    //   365: pop2
    //   366: dup2_x2
    //   367: dup2_x1
    //   368: pop2
    //   369: invokevirtual setCharAt : (IC)V
    //   372: goto -> 976
    //   375: bipush #107
    //   377: goto -> 386
    //   380: ldc_w -395986878
    //   383: goto -> 201
    //   386: iadd
    //   387: goto -> 711
    //   390: ixor
    //   391: goto -> 1073
    //   394: isub
    //   395: goto -> 894
    //   398: isub
    //   399: goto -> 44
    //   402: ldc_w 1956570565
    //   405: goto -> 930
    //   408: ishl
    //   409: ior
    //   410: goto -> 1001
    //   413: pop2
    //   414: invokevirtual toString : ()Ljava/lang/String;
    //   417: astore #5
    //   419: aload_3
    //   420: iconst_2
    //   421: aaload
    //   422: checkcast java/lang/String
    //   425: new java/lang/StringBuilder
    //   428: dup
    //   429: dup2_x1
    //   430: pop2
    //   431: invokespecial <init> : (Ljava/lang/String;)V
    //   434: ldc_w -816551519
    //   437: goto -> 997
    //   440: ldc_w 600692826
    //   443: goto -> 604
    //   446: ishl
    //   447: goto -> 537
    //   450: iand
    //   451: bipush #11
    //   453: goto -> 769
    //   456: pop
    //   457: goto -> 1301
    //   460: dup
    //   461: getstatic yf.vkoq : [Ljava/lang/invoke/MethodHandle;
    //   464: swap
    //   465: iload #10
    //   467: goto -> 1295
    //   470: sipush #196
    //   473: iadd
    //   474: goto -> 61
    //   477: iadd
    //   478: goto -> 133
    //   481: ishr
    //   482: swap
    //   483: bipush #11
    //   485: goto -> 585
    //   488: ixor
    //   489: goto -> 1180
    //   492: swap
    //   493: dup
    //   494: invokevirtual length : ()I
    //   497: swap
    //   498: dup_x2
    //   499: pop
    //   500: goto -> 191
    //   503: goto -> 290
    //   506: iadd
    //   507: goto -> 766
    //   510: dup
    //   511: ldc_w 64512
    //   514: goto -> 779
    //   517: aaload
    //   518: goto -> 738
    //   521: isub
    //   522: goto -> 824
    //   525: dup
    //   526: dup2_x2
    //   527: pop2
    //   528: dup2_x2
    //   529: dup2_x1
    //   530: pop2
    //   531: invokevirtual setCharAt : (IC)V
    //   534: goto -> 715
    //   537: ior
    //   538: goto -> 596
    //   541: ixor
    //   542: goto -> 440
    //   545: swap
    //   546: dup
    //   547: invokevirtual length : ()I
    //   550: swap
    //   551: dup_x2
    //   552: pop
    //   553: goto -> 1331
    //   556: ixor
    //   557: goto -> 1036
    //   560: ldc_w 1238474645
    //   563: goto -> 834
    //   566: isub
    //   567: goto -> 695
    //   570: ior
    //   571: goto -> 260
    //   574: bipush #78
    //   576: goto -> 1394
    //   579: ldc_w 2122134514
    //   582: goto -> 1249
    //   585: ishl
    //   586: goto -> 273
    //   589: dup
    //   590: ldc_w 63488
    //   593: goto -> 450
    //   596: dup
    //   597: goto -> 1215
    //   600: ixor
    //   601: goto -> 290
    //   604: iadd
    //   605: goto -> 630
    //   608: ldc_w -1844618576
    //   611: goto -> 1398
    //   614: ldc 49152
    //   616: goto -> 845
    //   619: dup
    //   620: goto -> 614
    //   623: ishr
    //   624: swap
    //   625: bipush #6
    //   627: goto -> 31
    //   630: swap
    //   631: aastore
    //   632: goto -> 948
    //   635: ishl
    //   636: goto -> 570
    //   639: pop2
    //   640: invokevirtual toString : ()Ljava/lang/String;
    //   643: ldc yf
    //   645: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   648: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   651: astore #6
    //   653: aload_3
    //   654: iconst_3
    //   655: aaload
    //   656: checkcast java/lang/String
    //   659: new java/lang/StringBuilder
    //   662: dup
    //   663: dup2_x1
    //   664: pop2
    //   665: invokespecial <init> : (Ljava/lang/String;)V
    //   668: ldc_w -1391812482
    //   671: goto -> 1325
    //   674: pop
    //   675: goto -> 678
    //   678: ldc_w 671849689
    //   681: goto -> 688
    //   684: dup
    //   685: goto -> 92
    //   688: ldc_w 177390936
    //   691: iadd
    //   692: goto -> 1279
    //   695: dup
    //   696: goto -> 745
    //   699: if_icmpge -> 906
    //   702: goto -> 48
    //   705: ldc_w 500150558
    //   708: goto -> 301
    //   711: dup
    //   712: goto -> 9
    //   715: pop
    //   716: goto -> 1366
    //   719: aload_0
    //   720: aload #7
    //   722: aload #5
    //   724: aload #6
    //   726: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   729: goto -> 460
    //   732: ldc_w 2058983025
    //   735: goto -> 114
    //   738: dup
    //   739: ifnonnull -> 460
    //   742: goto -> 1384
    //   745: ldc 65504
    //   747: goto -> 1079
    //   750: ishl
    //   751: ior
    //   752: goto -> 184
    //   755: dup2_x2
    //   756: pop2
    //   757: dup2_x2
    //   758: dup2_x1
    //   759: pop2
    //   760: invokevirtual setCharAt : (IC)V
    //   763: goto -> 674
    //   766: goto -> 545
    //   769: ishr
    //   770: swap
    //   771: iconst_5
    //   772: goto -> 277
    //   775: ishl
    //   776: goto -> 808
    //   779: iand
    //   780: bipush #10
    //   782: goto -> 266
    //   785: iand
    //   786: goto -> 796
    //   789: ishr
    //   790: swap
    //   791: bipush #11
    //   793: goto -> 1274
    //   796: iconst_4
    //   797: goto -> 126
    //   800: getstatic yf.vkoq : [Ljava/lang/invoke/MethodHandle;
    //   803: iload #10
    //   805: goto -> 579
    //   808: ior
    //   809: goto -> 1284
    //   812: ldc_w 435180335
    //   815: goto -> 40
    //   818: ldc_w 2126779208
    //   821: goto -> 1109
    //   824: sipush #160
    //   827: goto -> 566
    //   830: ixor
    //   831: goto -> 732
    //   834: ixor
    //   835: goto -> 1354
    //   838: ishr
    //   839: swap
    //   840: bipush #15
    //   842: goto -> 775
    //   845: iand
    //   846: goto -> 1238
    //   849: i2c
    //   850: goto -> 363
    //   853: iadd
    //   854: goto -> 1197
    //   857: iadd
    //   858: goto -> 195
    //   861: iand
    //   862: iconst_4
    //   863: goto -> 1288
    //   866: iconst_5
    //   867: goto -> 481
    //   870: ldc_w 2012401673
    //   873: goto -> 282
    //   876: ishr
    //   877: swap
    //   878: iconst_4
    //   879: goto -> 408
    //   882: ixor
    //   883: goto -> 332
    //   886: isub
    //   887: goto -> 684
    //   890: isub
    //   891: goto -> 849
    //   894: ldc_w 1669998932
    //   897: goto -> 857
    //   900: ldc_w -1040112384
    //   903: goto -> 986
    //   906: pop2
    //   907: invokevirtual toString : ()Ljava/lang/String;
    //   910: iconst_0
    //   911: ldc yf
    //   913: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   916: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   919: astore #7
    //   921: iload #4
    //   923: goto -> 108
    //   926: ixor
    //   927: goto -> 1388
    //   930: iadd
    //   931: goto -> 1008
    //   934: iand
    //   935: goto -> 56
    //   938: isub
    //   939: goto -> 139
    //   942: dup
    //   943: ldc 65504
    //   945: goto -> 165
    //   948: aload_2
    //   949: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   952: goto -> 1089
    //   955: aload_0
    //   956: aload #7
    //   958: aload #5
    //   960: aload #6
    //   962: ldc yf
    //   964: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   967: goto -> 460
    //   970: bipush #73
    //   972: iadd
    //   973: goto -> 1018
    //   976: pop
    //   977: goto -> 1243
    //   980: ishr
    //   981: swap
    //   982: iconst_1
    //   983: goto -> 446
    //   986: iand
    //   987: goto -> 545
    //   990: dup2
    //   991: invokevirtual charAt : (I)C
    //   994: goto -> 161
    //   997: dup
    //   998: goto -> 398
    //   1001: dup
    //   1002: ldc_w 65520
    //   1005: goto -> 861
    //   1008: ldc_w 727731584
    //   1011: goto -> 170
    //   1014: isub
    //   1015: goto -> 1308
    //   1018: sipush #222
    //   1021: goto -> 886
    //   1024: sipush #168
    //   1027: goto -> 1014
    //   1030: ldc_w 600692826
    //   1033: goto -> 1099
    //   1036: ldc_w 70527974
    //   1039: goto -> 1431
    //   1042: aload_3
    //   1043: iconst_4
    //   1044: aaload
    //   1045: checkcast java/lang/Integer
    //   1048: invokevirtual intValue : ()I
    //   1051: istore #10
    //   1053: goto -> 800
    //   1056: new java/lang/UnsupportedOperationException
    //   1059: dup
    //   1060: ldc_w 'Unsupported handle type!'
    //   1063: invokespecial <init> : (Ljava/lang/String;)V
    //   1066: athrow
    //   1067: ldc_w 487266220
    //   1070: goto -> 286
    //   1073: sipush #213
    //   1076: goto -> 890
    //   1079: iand
    //   1080: goto -> 866
    //   1083: sipush #249
    //   1086: goto -> 118
    //   1089: astore_0
    //   1090: new java/lang/invoke/MutableCallSite
    //   1093: dup
    //   1094: aload_0
    //   1095: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1098: areturn
    //   1099: iadd
    //   1100: goto -> 517
    //   1103: ldc_w 694952046
    //   1106: goto -> 1221
    //   1109: isub
    //   1110: goto -> 102
    //   1113: ishr
    //   1114: swap
    //   1115: iconst_2
    //   1116: goto -> 635
    //   1119: lookupswitch default -> 1056, 302578056 -> 211, 318569893 -> 719, 438813892 -> 71, 1314711934 -> 71, 1656861105 -> 955
    //   1168: goto -> 492
    //   1171: iand
    //   1172: bipush #10
    //   1174: goto -> 623
    //   1177: goto -> 1042
    //   1180: ldc_w 967980899
    //   1183: goto -> 882
    //   1186: dup2
    //   1187: invokevirtual charAt : (I)C
    //   1190: goto -> 970
    //   1193: ior
    //   1194: goto -> 900
    //   1197: ldc_w 492083862
    //   1200: goto -> 359
    //   1203: iadd
    //   1204: goto -> 1083
    //   1207: iconst_1
    //   1208: goto -> 838
    //   1211: ior
    //   1212: goto -> 619
    //   1215: ldc_w 65534
    //   1218: goto -> 328
    //   1221: isub
    //   1222: goto -> 205
    //   1225: ldc_w 65532
    //   1228: iand
    //   1229: goto -> 1379
    //   1232: ldc_w -1356031487
    //   1235: goto -> 98
    //   1238: bipush #14
    //   1240: goto -> 1113
    //   1243: ldc_w 1220382545
    //   1246: goto -> 174
    //   1249: iadd
    //   1250: goto -> 705
    //   1253: ishr
    //   1254: swap
    //   1255: bipush #13
    //   1257: goto -> 1321
    //   1260: bipush #73
    //   1262: ixor
    //   1263: goto -> 323
    //   1266: iadd
    //   1267: goto -> 503
    //   1270: iadd
    //   1271: goto -> 574
    //   1274: ishl
    //   1275: ior
    //   1276: goto -> 1314
    //   1279: iconst_0
    //   1280: ior
    //   1281: goto -> 1341
    //   1284: i2c
    //   1285: goto -> 525
    //   1288: ishr
    //   1289: swap
    //   1290: bipush #12
    //   1292: goto -> 750
    //   1295: ldc_w 2122134514
    //   1298: goto -> 84
    //   1301: dup2
    //   1302: invokevirtual charAt : (I)C
    //   1305: goto -> 1260
    //   1308: sipush #182
    //   1311: goto -> 390
    //   1314: dup
    //   1315: ldc_w 61440
    //   1318: goto -> 254
    //   1321: ishl
    //   1322: goto -> 1211
    //   1325: ldc_w -1464350352
    //   1328: goto -> 319
    //   1331: dup2
    //   1332: goto -> 1335
    //   1335: if_icmpge -> 413
    //   1338: goto -> 456
    //   1341: ldc_w 1159762251
    //   1344: iand
    //   1345: goto -> 1266
    //   1348: if_icmpge -> 639
    //   1351: goto -> 1419
    //   1354: ldc_w 310743629
    //   1357: goto -> 67
    //   1360: ldc_w 65528
    //   1363: goto -> 36
    //   1366: ldc_w -606628275
    //   1369: goto -> 870
    //   1372: sipush #225
    //   1375: isub
    //   1376: goto -> 589
    //   1379: iconst_2
    //   1380: ishr
    //   1381: goto -> 347
    //   1384: pop
    //   1385: goto -> 222
    //   1388: ldc_w 967980899
    //   1391: goto -> 830
    //   1394: isub
    //   1395: goto -> 375
    //   1398: iushr
    //   1399: goto -> 1415
    //   1402: iconst_3
    //   1403: goto -> 1253
    //   1406: dup2
    //   1407: goto -> 1348
    //   1410: ishl
    //   1411: ior
    //   1412: goto -> 470
    //   1415: iconst_0
    //   1416: goto -> 1193
    //   1419: pop
    //   1420: goto -> 990
    //   1423: ixor
    //   1424: goto -> 1030
    //   1427: dup
    //   1428: goto -> 1360
    //   1431: isub
    //   1432: goto -> 818
    //   1435: iadd
    //   1436: goto -> 1168
    //   1439: iadd
    //   1440: goto -> 145
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 333
    //   3: ishr
    //   4: swap
    //   5: iconst_0
    //   6: goto -> 710
    //   9: dup
    //   10: goto -> 958
    //   13: dup
    //   14: dup2_x2
    //   15: pop2
    //   16: dup2_x2
    //   17: dup2_x1
    //   18: pop2
    //   19: invokevirtual setCharAt : (IC)V
    //   22: goto -> 1077
    //   25: nop
    //   26: nop
    //   27: nop
    //   28: nop
    //   29: nop
    //   30: athrow
    //   31: iconst_0
    //   32: goto -> 950
    //   35: dup
    //   36: getstatic yf.vkoq : [Ljava/lang/invoke/MethodHandle;
    //   39: swap
    //   40: iload #10
    //   42: goto -> 165
    //   45: ishl
    //   46: ior
    //   47: goto -> 64
    //   50: isub
    //   51: goto -> 234
    //   54: ixor
    //   55: goto -> 368
    //   58: ldc_w 861666028
    //   61: goto -> 1373
    //   64: dup
    //   65: ldc_w 65532
    //   68: goto -> 733
    //   71: ldc_w 2013395048
    //   74: goto -> 1196
    //   77: aaload
    //   78: goto -> 1091
    //   81: iadd
    //   82: goto -> 1257
    //   85: iadd
    //   86: goto -> 885
    //   89: iadd
    //   90: goto -> 1316
    //   93: ishl
    //   94: ior
    //   95: goto -> 997
    //   98: ixor
    //   99: goto -> 486
    //   102: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   105: goto -> 1124
    //   108: pop2
    //   109: invokevirtual toString : ()Ljava/lang/String;
    //   112: ldc yf
    //   114: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   117: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   120: invokevirtual returnType : ()Ljava/lang/Class;
    //   123: astore #7
    //   125: aload_0
    //   126: aload #6
    //   128: aload #5
    //   130: aload #7
    //   132: iload #4
    //   134: goto -> 58
    //   137: iand
    //   138: goto -> 1323
    //   141: ishl
    //   142: goto -> 419
    //   145: goto -> 1309
    //   148: sipush #177
    //   151: iadd
    //   152: goto -> 1347
    //   155: dup
    //   156: ldc 65504
    //   158: goto -> 1164
    //   161: iand
    //   162: goto -> 1153
    //   165: ldc_w 467732952
    //   168: goto -> 633
    //   171: swap
    //   172: dup
    //   173: invokevirtual length : ()I
    //   176: swap
    //   177: dup_x2
    //   178: pop
    //   179: goto -> 1081
    //   182: ishr
    //   183: swap
    //   184: iconst_0
    //   185: goto -> 141
    //   188: ldc_w 734558439
    //   191: goto -> 1045
    //   194: dup
    //   195: dup
    //   196: goto -> 1148
    //   199: ldc_w 1094582042
    //   202: goto -> 1296
    //   205: dup
    //   206: goto -> 54
    //   209: iconst_0
    //   210: goto -> 1369
    //   213: sipush #136
    //   216: isub
    //   217: goto -> 1304
    //   220: bipush #10
    //   222: goto -> 500
    //   225: bipush #16
    //   227: goto -> 182
    //   230: isub
    //   231: goto -> 797
    //   234: lookupswitch default -> 1185, 93331145 -> 862, 148410094 -> 102, 1037235620 -> 803, 1358079944 -> 1279
    //   276: ldc_w 251483725
    //   279: goto -> 993
    //   282: if_icmpge -> 108
    //   285: goto -> 573
    //   288: iand
    //   289: bipush #16
    //   291: goto -> 868
    //   294: ixor
    //   295: goto -> 1098
    //   298: ishl
    //   299: ior
    //   300: goto -> 1016
    //   303: bipush #9
    //   305: goto -> 1405
    //   308: iand
    //   309: goto -> 303
    //   312: dup2
    //   313: invokevirtual charAt : (I)C
    //   316: goto -> 439
    //   319: ixor
    //   320: goto -> 683
    //   323: ixor
    //   324: goto -> 89
    //   327: ldc_w 1933834031
    //   330: goto -> 1292
    //   333: goto -> 845
    //   336: dup
    //   337: ldc_w 65534
    //   340: goto -> 458
    //   343: sipush #156
    //   346: goto -> 511
    //   349: ldc_w 16779269
    //   352: iand
    //   353: goto -> 1054
    //   356: isub
    //   357: goto -> 929
    //   360: dup
    //   361: goto -> 757
    //   364: ixor
    //   365: goto -> 902
    //   368: iconst_1
    //   369: goto -> 323
    //   372: iadd
    //   373: goto -> 1132
    //   376: ixor
    //   377: goto -> 1332
    //   380: ldc_w 936618812
    //   383: goto -> 372
    //   386: bipush #72
    //   388: goto -> 689
    //   391: ldc_w 1060931164
    //   394: goto -> 729
    //   397: dup
    //   398: goto -> 1085
    //   401: dup2
    //   402: invokevirtual charAt : (I)C
    //   405: goto -> 1038
    //   408: dup
    //   409: ldc_w 65528
    //   412: goto -> 891
    //   415: dup
    //   416: goto -> 940
    //   419: ior
    //   420: goto -> 507
    //   423: getstatic yf.vkoq : [Ljava/lang/invoke/MethodHandle;
    //   426: iload #10
    //   428: goto -> 480
    //   431: iconst_0
    //   432: goto -> 954
    //   435: iand
    //   436: goto -> 1109
    //   439: sipush #238
    //   442: ixor
    //   443: goto -> 213
    //   446: isub
    //   447: goto -> 276
    //   450: isub
    //   451: goto -> 188
    //   454: i2c
    //   455: goto -> 725
    //   458: iand
    //   459: iconst_1
    //   460: goto -> 1392
    //   463: dup2
    //   464: goto -> 610
    //   467: ldc_w 1756937299
    //   470: goto -> 446
    //   473: ishr
    //   474: swap
    //   475: bipush #7
    //   477: goto -> 649
    //   480: ldc_w 467732952
    //   483: goto -> 81
    //   486: ldc_w 1245362242
    //   489: goto -> 586
    //   492: goto -> 1109
    //   495: swap
    //   496: aastore
    //   497: goto -> 1309
    //   500: ishr
    //   501: swap
    //   502: bipush #6
    //   504: goto -> 1358
    //   507: i2c
    //   508: goto -> 13
    //   511: iadd
    //   512: goto -> 1012
    //   515: ldc_w 61440
    //   518: iand
    //   519: goto -> 643
    //   522: pop
    //   523: goto -> 401
    //   526: pop2
    //   527: invokevirtual toString : ()Ljava/lang/String;
    //   530: astore #5
    //   532: aload_3
    //   533: iconst_2
    //   534: aaload
    //   535: checkcast java/lang/String
    //   538: new java/lang/StringBuilder
    //   541: dup
    //   542: dup2_x1
    //   543: pop2
    //   544: invokespecial <init> : (Ljava/lang/String;)V
    //   547: ldc_w 1802390011
    //   550: goto -> 565
    //   553: dup
    //   554: goto -> 515
    //   557: i2c
    //   558: goto -> 1267
    //   561: iand
    //   562: goto -> 171
    //   565: ldc_w -1004956969
    //   568: swap
    //   569: ishl
    //   570: goto -> 209
    //   573: pop
    //   574: goto -> 744
    //   577: ishl
    //   578: ior
    //   579: goto -> 1362
    //   582: ixor
    //   583: goto -> 343
    //   586: ixor
    //   587: goto -> 327
    //   590: ldc_w 1202277684
    //   593: goto -> 161
    //   596: ixor
    //   597: goto -> 71
    //   600: isub
    //   601: goto -> 604
    //   604: ldc_w 1700430395
    //   607: goto -> 319
    //   610: if_icmpge -> 1200
    //   613: goto -> 522
    //   616: iand
    //   617: bipush #16
    //   619: goto -> 3
    //   622: ldc_w 1933834031
    //   625: goto -> 376
    //   628: iconst_1
    //   629: ior
    //   630: goto -> 349
    //   633: iadd
    //   634: goto -> 719
    //   637: sipush #168
    //   640: goto -> 674
    //   643: bipush #12
    //   645: ishr
    //   646: goto -> 1285
    //   649: ishl
    //   650: goto -> 841
    //   653: iand
    //   654: goto -> 220
    //   657: ldc_w 1862998491
    //   660: goto -> 663
    //   663: iadd
    //   664: goto -> 199
    //   667: ishr
    //   668: swap
    //   669: bipush #14
    //   671: goto -> 93
    //   674: isub
    //   675: goto -> 987
    //   678: iconst_1
    //   679: ixor
    //   680: goto -> 1328
    //   683: ldc_w 596398936
    //   686: goto -> 911
    //   689: isub
    //   690: goto -> 397
    //   693: dup
    //   694: ldc_w 65520
    //   697: goto -> 1104
    //   700: ior
    //   701: goto -> 1142
    //   704: ldc_w 697822764
    //   707: goto -> 98
    //   710: ishl
    //   711: ior
    //   712: goto -> 1003
    //   715: ior
    //   716: goto -> 9
    //   719: ldc_w 191748289
    //   722: goto -> 450
    //   725: dup
    //   726: goto -> 1381
    //   729: isub
    //   730: goto -> 77
    //   733: iand
    //   734: iconst_2
    //   735: goto -> 667
    //   738: bipush #88
    //   740: ixor
    //   741: goto -> 933
    //   744: dup2
    //   745: invokevirtual charAt : (I)C
    //   748: goto -> 553
    //   751: iand
    //   752: bipush #6
    //   754: goto -> 767
    //   757: ior
    //   758: goto -> 431
    //   761: ldc_w 1478037881
    //   764: goto -> 596
    //   767: ishr
    //   768: swap
    //   769: bipush #10
    //   771: goto -> 577
    //   774: ldc_w 697822764
    //   777: goto -> 294
    //   780: ldc_w 1145737974
    //   783: goto -> 970
    //   786: ldc 65024
    //   788: goto -> 137
    //   791: if_icmpge -> 526
    //   794: goto -> 977
    //   797: ldc_w 734558439
    //   800: goto -> 1300
    //   803: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   806: goto -> 1124
    //   809: aload_3
    //   810: iconst_0
    //   811: aaload
    //   812: checkcast java/lang/Integer
    //   815: invokevirtual intValue : ()I
    //   818: istore #4
    //   820: aload_3
    //   821: iconst_1
    //   822: aaload
    //   823: checkcast java/lang/String
    //   826: new java/lang/StringBuilder
    //   829: dup
    //   830: dup2_x1
    //   831: pop2
    //   832: invokespecial <init> : (Ljava/lang/String;)V
    //   835: ldc_w -2050676121
    //   838: goto -> 360
    //   841: ior
    //   842: goto -> 1253
    //   845: iconst_0
    //   846: istore #11
    //   848: aload_3
    //   849: iconst_4
    //   850: aaload
    //   851: checkcast java/lang/Integer
    //   854: invokevirtual intValue : ()I
    //   857: istore #10
    //   859: goto -> 423
    //   862: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   865: goto -> 1124
    //   868: ishr
    //   869: swap
    //   870: iconst_0
    //   871: goto -> 1072
    //   874: ldc_w 407150994
    //   877: goto -> 205
    //   880: ishl
    //   881: ior
    //   882: goto -> 408
    //   885: ldc_w 432073236
    //   888: goto -> 50
    //   891: iand
    //   892: iconst_3
    //   893: goto -> 963
    //   896: ldc_w 1094582042
    //   899: goto -> 364
    //   902: ldc_w 936618812
    //   905: goto -> 1120
    //   908: goto -> 171
    //   911: ixor
    //   912: goto -> 1399
    //   915: dup2
    //   916: goto -> 791
    //   919: iand
    //   920: bipush #10
    //   922: goto -> 1021
    //   925: iadd
    //   926: goto -> 896
    //   929: dup
    //   930: goto -> 786
    //   933: sipush #232
    //   936: ixor
    //   937: goto -> 557
    //   940: iand
    //   941: goto -> 1028
    //   944: ldc_w 546384930
    //   947: goto -> 600
    //   950: iand
    //   951: goto -> 225
    //   954: ior
    //   955: goto -> 981
    //   958: ldc 65024
    //   960: goto -> 308
    //   963: ishr
    //   964: swap
    //   965: bipush #13
    //   967: goto -> 1342
    //   970: ldc_w -537954849
    //   973: iushr
    //   974: goto -> 678
    //   977: pop
    //   978: goto -> 312
    //   981: ldc_w 1209012608
    //   984: goto -> 435
    //   987: sipush #233
    //   990: goto -> 356
    //   993: ixor
    //   994: goto -> 761
    //   997: dup
    //   998: ldc 65472
    //   1000: goto -> 751
    //   1003: bipush #78
    //   1005: isub
    //   1006: goto -> 1065
    //   1009: goto -> 809
    //   1012: dup
    //   1013: goto -> 31
    //   1016: dup
    //   1017: iconst_0
    //   1018: goto -> 288
    //   1021: ishr
    //   1022: swap
    //   1023: bipush #6
    //   1025: goto -> 298
    //   1028: iconst_0
    //   1029: goto -> 700
    //   1032: ldc_w -763437005
    //   1035: goto -> 194
    //   1038: sipush #188
    //   1041: ixor
    //   1042: goto -> 386
    //   1045: isub
    //   1046: goto -> 704
    //   1049: ishl
    //   1050: ior
    //   1051: goto -> 738
    //   1054: iadd
    //   1055: goto -> 492
    //   1058: ishr
    //   1059: swap
    //   1060: bipush #12
    //   1062: goto -> 1049
    //   1065: sipush #207
    //   1068: iadd
    //   1069: goto -> 336
    //   1072: ishl
    //   1073: ior
    //   1074: goto -> 454
    //   1077: pop
    //   1078: goto -> 874
    //   1081: dup2
    //   1082: goto -> 282
    //   1085: ldc_w 64512
    //   1088: goto -> 653
    //   1091: dup
    //   1092: ifnonnull -> 1124
    //   1095: goto -> 1138
    //   1098: ldc_w 1245362242
    //   1101: goto -> 1377
    //   1104: iand
    //   1105: iconst_4
    //   1106: goto -> 1058
    //   1109: swap
    //   1110: dup
    //   1111: invokevirtual length : ()I
    //   1114: swap
    //   1115: dup_x2
    //   1116: pop
    //   1117: goto -> 915
    //   1120: iadd
    //   1121: goto -> 391
    //   1124: iload #11
    //   1126: ifeq -> 35
    //   1129: goto -> 145
    //   1132: ldc_w 1060931164
    //   1135: goto -> 1354
    //   1138: pop
    //   1139: goto -> 1009
    //   1142: ldc_w 1073220
    //   1145: goto -> 561
    //   1148: ishr
    //   1149: iand
    //   1150: goto -> 628
    //   1153: swap
    //   1154: dup
    //   1155: invokevirtual length : ()I
    //   1158: swap
    //   1159: dup_x2
    //   1160: pop
    //   1161: goto -> 463
    //   1164: iand
    //   1165: iconst_5
    //   1166: goto -> 1242
    //   1169: bipush #25
    //   1171: ixor
    //   1172: goto -> 148
    //   1175: astore_0
    //   1176: new java/lang/invoke/MutableCallSite
    //   1179: dup
    //   1180: aload_0
    //   1181: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1184: areturn
    //   1185: new java/lang/UnsupportedOperationException
    //   1188: dup
    //   1189: ldc_w 'Unsupported handle type!'
    //   1192: invokespecial <init> : (Ljava/lang/String;)V
    //   1195: athrow
    //   1196: isub
    //   1197: goto -> 944
    //   1200: pop2
    //   1201: invokevirtual toString : ()Ljava/lang/String;
    //   1204: iconst_0
    //   1205: ldc yf
    //   1207: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1210: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1213: astore #6
    //   1215: aload_3
    //   1216: iconst_3
    //   1217: aaload
    //   1218: checkcast java/lang/String
    //   1221: new java/lang/StringBuilder
    //   1224: dup
    //   1225: dup2_x1
    //   1226: pop2
    //   1227: invokespecial <init> : (Ljava/lang/String;)V
    //   1230: ldc_w -575992013
    //   1233: goto -> 415
    //   1236: bipush #127
    //   1238: iadd
    //   1239: goto -> 155
    //   1242: ishr
    //   1243: swap
    //   1244: bipush #11
    //   1246: goto -> 45
    //   1249: pop
    //   1250: goto -> 780
    //   1253: iconst_0
    //   1254: goto -> 582
    //   1257: ldc_w 191748289
    //   1260: goto -> 230
    //   1263: pop
    //   1264: goto -> 1032
    //   1267: dup
    //   1268: dup2_x2
    //   1269: pop2
    //   1270: dup2_x2
    //   1271: dup2_x1
    //   1272: pop2
    //   1273: invokevirtual setCharAt : (IC)V
    //   1276: goto -> 1263
    //   1279: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1282: goto -> 1124
    //   1285: swap
    //   1286: iconst_4
    //   1287: ishl
    //   1288: ior
    //   1289: goto -> 1236
    //   1292: ixor
    //   1293: goto -> 657
    //   1296: ixor
    //   1297: goto -> 380
    //   1300: isub
    //   1301: goto -> 774
    //   1304: dup
    //   1305: iconst_0
    //   1306: goto -> 616
    //   1309: aload_2
    //   1310: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1313: goto -> 1175
    //   1316: goto -> 1153
    //   1319: ishl
    //   1320: goto -> 1338
    //   1323: bipush #9
    //   1325: goto -> 473
    //   1328: iadd
    //   1329: goto -> 908
    //   1332: ldc_w 1862998491
    //   1335: goto -> 925
    //   1338: ior
    //   1339: goto -> 637
    //   1342: ishl
    //   1343: ior
    //   1344: goto -> 693
    //   1347: dup
    //   1348: ldc_w 64512
    //   1351: goto -> 919
    //   1354: isub
    //   1355: goto -> 495
    //   1358: ishl
    //   1359: goto -> 715
    //   1362: sipush #223
    //   1365: ixor
    //   1366: goto -> 1169
    //   1369: ior
    //   1370: goto -> 590
    //   1373: isub
    //   1374: goto -> 467
    //   1377: ixor
    //   1378: goto -> 622
    //   1381: dup2_x2
    //   1382: pop2
    //   1383: dup2_x2
    //   1384: dup2_x1
    //   1385: pop2
    //   1386: invokevirtual setCharAt : (IC)V
    //   1389: goto -> 1249
    //   1392: ishr
    //   1393: swap
    //   1394: bipush #15
    //   1396: goto -> 880
    //   1399: ldc_w 1111953514
    //   1402: goto -> 85
    //   1405: ishr
    //   1406: swap
    //   1407: bipush #7
    //   1409: goto -> 1319
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\yf.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */