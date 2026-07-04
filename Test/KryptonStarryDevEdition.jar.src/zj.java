import com.google.gson.JsonObject;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.nio.ByteBuffer;
import java.util.function.Consumer;

public abstract class zj {
  public static String[] ej;
  
  public static final MethodHandle[] noz;
  
  public static zj csy(Consumer paramConsumer) {
    // Byte code:
    //   0: goto -> 478
    //   3: ldc 302837504
    //   5: ldc 1052795870
    //   7: iand
    //   8: ldc 1153890849
    //   10: ixor
    //   11: istore #11
    //   13: goto -> 1033
    //   16: pop2
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   27: iload #7
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   39: aload_0
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   45: checkcast mn
    //   48: goto -> 166
    //   51: iload_2
    //   52: istore #7
    //   54: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   59: checkcast java/lang/StringBuilder
    //   62: ldc 1522564910
    //   64: ldc 1397534129
    //   66: ishl
    //   67: ldc -27525120
    //   69: ixor
    //   70: ldc '耿耿‼耿FF怾耿耾ꁄꀾ⁆쁅耾怽Fꀾ怽'
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   77: checkcast java/lang/StringBuilder
    //   80: goto -> 83
    //   83: swap
    //   84: ldc 1329537441
    //   86: dup
    //   87: iushr
    //   88: bipush #21
    //   90: ior
    //   91: ldc 4196373
    //   93: iand
    //   94: dup2
    //   95: if_icmpge -> 16
    //   98: pop
    //   99: dup2
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   105: dup
    //   106: ldc 32768
    //   108: iand
    //   109: bipush #15
    //   111: ishr
    //   112: swap
    //   113: iconst_1
    //   114: ishl
    //   115: ior
    //   116: dup
    //   117: ldc 49152
    //   119: iand
    //   120: bipush #14
    //   122: ishr
    //   123: swap
    //   124: iconst_2
    //   125: ishl
    //   126: ior
    //   127: sipush #210
    //   130: isub
    //   131: bipush #27
    //   133: ixor
    //   134: sipush #213
    //   137: isub
    //   138: i2c
    //   139: dup
    //   140: dup2_x2
    //   141: pop2
    //   142: dup2_x2
    //   143: dup2_x1
    //   144: pop2
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   150: pop
    //   151: ldc 1374650185
    //   153: ldc 1684179433
    //   155: iadd
    //   156: iconst_1
    //   157: ior
    //   158: ldc 1091413581
    //   160: iand
    //   161: iadd
    //   162: swap
    //   163: goto -> 83
    //   166: areturn
    //   167: ldc 369853539
    //   169: ldc 1970603763
    //   171: ixor
    //   172: ldc 137728704
    //   174: ior
    //   175: ldc -1938434101
    //   177: iand
    //   178: istore #11
    //   180: goto -> 739
    //   183: aload_2
    //   184: iload_3
    //   185: istore #10
    //   187: astore #9
    //   189: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   194: checkcast java/lang/StringBuilder
    //   197: aload #9
    //   199: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   204: iload #10
    //   206: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   216: aload_0
    //   217: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   222: checkcast fua
    //   225: goto -> 228
    //   228: areturn
    //   229: iload #5
    //   231: iload #4
    //   233: if_icmpge -> 634
    //   236: aload_3
    //   237: iload #5
    //   239: aaload
    //   240: astore #6
    //   242: aload #6
    //   244: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   249: astore_2
    //   250: aload_2
    //   251: ifnull -> 653
    //   254: goto -> 634
    //   257: iload #11
    //   259: ldc 788279188
    //   261: ixor
    //   262: ldc 80705856
    //   264: ixor
    //   265: ldc 35801334
    //   267: ixor
    //   268: ldc 147151590
    //   270: isub
    //   271: ldc 2095566773
    //   273: iadd
    //   274: ldc 1116290240
    //   276: isub
    //   277: lookupswitch default -> 882, -1398096672 -> 229, -1275552099 -> 882, -366548793 -> 485
    //   312: swap
    //   313: ldc 496301432
    //   315: ldc -882421550
    //   317: ior
    //   318: iconst_5
    //   319: ior
    //   320: ldc 536871437
    //   322: iand
    //   323: dup2
    //   324: if_icmpge -> 698
    //   327: pop
    //   328: dup2
    //   329: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   334: bipush #68
    //   336: isub
    //   337: dup
    //   338: ldc 65024
    //   340: iand
    //   341: bipush #9
    //   343: ishr
    //   344: swap
    //   345: bipush #7
    //   347: ishl
    //   348: ior
    //   349: dup
    //   350: ldc 65472
    //   352: iand
    //   353: bipush #6
    //   355: ishr
    //   356: swap
    //   357: bipush #10
    //   359: ishl
    //   360: ior
    //   361: sipush #202
    //   364: iadd
    //   365: sipush #204
    //   368: iadd
    //   369: i2c
    //   370: dup
    //   371: dup2_x2
    //   372: pop2
    //   373: dup2_x2
    //   374: dup2_x1
    //   375: pop2
    //   376: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   381: pop
    //   382: ldc 132736231
    //   384: ldc 1792323396
    //   386: ishl
    //   387: ldc 2123779697
    //   389: ixor
    //   390: iadd
    //   391: swap
    //   392: goto -> 312
    //   395: swap
    //   396: ldc -106868279
    //   398: dup
    //   399: imul
    //   400: iconst_4
    //   401: ior
    //   402: ldc 67112974
    //   404: iand
    //   405: dup2
    //   406: if_icmpge -> 720
    //   409: pop
    //   410: dup2
    //   411: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   416: dup
    //   417: ldc 64512
    //   419: iand
    //   420: bipush #10
    //   422: ishr
    //   423: swap
    //   424: bipush #6
    //   426: ishl
    //   427: ior
    //   428: sipush #192
    //   431: iadd
    //   432: dup
    //   433: ldc 57344
    //   435: iand
    //   436: bipush #13
    //   438: ishr
    //   439: swap
    //   440: iconst_3
    //   441: ishl
    //   442: ior
    //   443: sipush #220
    //   446: isub
    //   447: bipush #54
    //   449: isub
    //   450: i2c
    //   451: dup
    //   452: dup2_x2
    //   453: pop2
    //   454: dup2_x2
    //   455: dup2_x1
    //   456: pop2
    //   457: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   462: pop
    //   463: ldc -479971952
    //   465: ldc -1854106080
    //   467: dup_x1
    //   468: iushr
    //   469: iushr
    //   470: ldc 37245
    //   472: ixor
    //   473: iadd
    //   474: swap
    //   475: goto -> 395
    //   478: ldc -1870987775
    //   480: istore #11
    //   482: goto -> 797
    //   485: aload_2
    //   486: ifnonnull -> 853
    //   489: ldc -3138881
    //   491: dup
    //   492: iushr
    //   493: iconst_0
    //   494: ior
    //   495: ldc -1290461330
    //   497: iand
    //   498: ldc 'ꁽ싽뽽샽'
    //   500: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   505: checkcast java/lang/StringBuilder
    //   508: goto -> 395
    //   511: ldc -294636430
    //   513: ldc -294158967
    //   515: iushr
    //   516: ldc 1392548579
    //   518: ior
    //   519: ldc 1401477875
    //   521: iand
    //   522: istore #11
    //   524: goto -> 257
    //   527: iload_2
    //   528: bipush #10
    //   530: if_icmpge -> 543
    //   533: goto -> 3
    //   536: astore_3
    //   537: iinc #2, 1
    //   540: goto -> 784
    //   543: ldc -229981681
    //   545: ldc -656839503
    //   547: imul
    //   548: ldc 177772482
    //   550: ior
    //   551: ldc 1337892806
    //   553: iand
    //   554: istore #11
    //   556: goto -> 1033
    //   559: swap
    //   560: ldc 134768712
    //   562: ldc -938639898
    //   564: ixor
    //   565: iconst_5
    //   566: ior
    //   567: ldc 329910295
    //   569: iand
    //   570: dup2
    //   571: if_icmpge -> 659
    //   574: pop
    //   575: dup2
    //   576: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   581: dup
    //   582: ldc 65534
    //   584: iand
    //   585: iconst_1
    //   586: ishr
    //   587: swap
    //   588: bipush #15
    //   590: ishl
    //   591: ior
    //   592: bipush #57
    //   594: isub
    //   595: sipush #183
    //   598: iadd
    //   599: sipush #182
    //   602: ixor
    //   603: bipush #52
    //   605: iadd
    //   606: i2c
    //   607: dup
    //   608: dup2_x2
    //   609: pop2
    //   610: dup2_x2
    //   611: dup2_x1
    //   612: pop2
    //   613: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   618: pop
    //   619: ldc 528019318
    //   621: ldc 1419164301
    //   623: isub
    //   624: iconst_0
    //   625: ior
    //   626: ldc 873564161
    //   628: iand
    //   629: iadd
    //   630: swap
    //   631: goto -> 559
    //   634: ldc 1197619254
    //   636: ldc 408352355
    //   638: ldc -884698801
    //   640: iand
    //   641: ishr
    //   642: ldc -1869567848
    //   644: ior
    //   645: ldc -1214398789
    //   647: iand
    //   648: istore #11
    //   650: goto -> 257
    //   653: iinc #5, 1
    //   656: goto -> 511
    //   659: pop2
    //   660: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   665: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   670: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   675: astore_1
    //   676: aload_1
    //   677: ldc 1460557087
    //   679: ldc -724496747
    //   681: imul
    //   682: ldc -1639039733
    //   684: ixor
    //   685: ldc '聽聣聤'
    //   687: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   692: checkcast java/lang/StringBuilder
    //   695: goto -> 927
    //   698: pop2
    //   699: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   704: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   709: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   714: astore_2
    //   715: iconst_0
    //   716: istore_3
    //   717: goto -> 1015
    //   720: pop2
    //   721: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   726: astore_2
    //   727: goto -> 853
    //   730: iload_3
    //   731: bipush #10
    //   733: if_icmpge -> 1013
    //   736: goto -> 167
    //   739: iload #11
    //   741: ldc 513025806
    //   743: isub
    //   744: ldc 219299183
    //   746: isub
    //   747: ldc 1642393213
    //   749: isub
    //   750: ldc 906084211
    //   752: ixor
    //   753: ldc 1516596792
    //   755: ixor
    //   756: ldc 245509707
    //   758: ixor
    //   759: lookupswitch default -> 183, -1508858114 -> 730, 405586118 -> 183
    //   784: ldc 1869458161
    //   786: ldc 66724523
    //   788: ishr
    //   789: ldc 1421414489
    //   791: ixor
    //   792: istore #11
    //   794: goto -> 1033
    //   797: ldc -644090589
    //   799: dup
    //   800: ixor
    //   801: iconst_0
    //   802: ixor
    //   803: ldc 'ﶝ:"'
    //   805: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   810: checkcast java/lang/StringBuilder
    //   813: goto -> 559
    //   816: aconst_null
    //   817: astore_2
    //   818: <illegal opcode> JNT : ()[Ljava/lang/String;
    //   823: astore_3
    //   824: aload_3
    //   825: arraylength
    //   826: istore #4
    //   828: iconst_0
    //   829: istore #5
    //   831: goto -> 511
    //   834: pop2
    //   835: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   840: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   845: ifeq -> 816
    //   848: iconst_0
    //   849: istore_2
    //   850: goto -> 784
    //   853: ldc_w -1827081764
    //   856: dup
    //   857: iushr
    //   858: ldc_w -1437697876
    //   861: ior
    //   862: ldc_w -271680532
    //   865: iand
    //   866: istore #11
    //   868: goto -> 257
    //   871: goto -> 1013
    //   874: astore #4
    //   876: iinc #3, 1
    //   879: goto -> 1015
    //   882: aload_2
    //   883: astore #8
    //   885: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   890: checkcast java/lang/StringBuilder
    //   893: aload #8
    //   895: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   900: ldc_w 434047826
    //   903: ldc_w 397842040
    //   906: dup_x1
    //   907: ishr
    //   908: isub
    //   909: ldc_w 397842015
    //   912: ixor
    //   913: ldc_w 'ﾐ羫ﾭﾲﾪﾰ羲羫ﾏﾭ羱ﾪﾏ'
    //   916: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   921: checkcast java/lang/StringBuilder
    //   924: goto -> 312
    //   927: swap
    //   928: ldc_w -1084930091
    //   931: ldc_w 1684446183
    //   934: iushr
    //   935: ldc_w 25078412
    //   938: ixor
    //   939: dup2
    //   940: if_icmpge -> 834
    //   943: pop
    //   944: dup2
    //   945: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   950: dup
    //   951: ldc 49152
    //   953: iand
    //   954: bipush #14
    //   956: ishr
    //   957: swap
    //   958: iconst_2
    //   959: ishl
    //   960: ior
    //   961: sipush #211
    //   964: ixor
    //   965: bipush #101
    //   967: ixor
    //   968: sipush #156
    //   971: ixor
    //   972: dup
    //   973: ldc_w 65532
    //   976: iand
    //   977: iconst_2
    //   978: ishr
    //   979: swap
    //   980: bipush #14
    //   982: ishl
    //   983: ior
    //   984: i2c
    //   985: dup
    //   986: dup2_x2
    //   987: pop2
    //   988: dup2_x2
    //   989: dup2_x1
    //   990: pop2
    //   991: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   996: pop
    //   997: ldc_w -577641418
    //   1000: dup
    //   1001: imul
    //   1002: iconst_1
    //   1003: ior
    //   1004: ldc_w 56639513
    //   1007: iand
    //   1008: iadd
    //   1009: swap
    //   1010: goto -> 927
    //   1013: aconst_null
    //   1014: areturn
    //   1015: ldc_w -1706158313
    //   1018: ldc_w 1298673301
    //   1021: dup
    //   1022: ishl
    //   1023: iushr
    //   1024: ldc_w -936395793
    //   1027: ixor
    //   1028: istore #11
    //   1030: goto -> 739
    //   1033: iload #11
    //   1035: ldc_w 1787975767
    //   1038: isub
    //   1039: ldc_w 92863359
    //   1042: ixor
    //   1043: ldc_w 141563367
    //   1046: isub
    //   1047: ldc_w 186786783
    //   1050: ixor
    //   1051: ldc_w 1153119138
    //   1054: isub
    //   1055: ldc_w 1678097293
    //   1058: iadd
    //   1059: lookupswitch default -> 527, -1317333535 -> 871, 163122684 -> 51, 191034055 -> 527
    // Exception table:
    //   from	to	target	type
    //   3	166	536	java/io/IOException
    //   167	228	874	java/io/IOException
  }
  
  public void ut(ug paramug, JsonObject paramJsonObject) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 114
    //   6: pop2
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: <illegal opcode> JNT : ()Ljava/util/UUID;
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    //   27: aload_2
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)[B
    //   38: checkcast [B
    //   41: astore_3
    //   42: aload_3
    //   43: arraylength
    //   44: bipush #8
    //   46: iadd
    //   47: <illegal opcode> JNT : (I)Ljava/nio/ByteBuffer;
    //   52: astore #4
    //   54: aload #4
    //   56: aload_1
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   62: <illegal opcode> JNT : (I)I
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/nio/ByteBuffer;
    //   72: pop
    //   73: aload #4
    //   75: aload_3
    //   76: arraylength
    //   77: <illegal opcode> JNT : (I)I
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/nio/ByteBuffer;
    //   87: pop
    //   88: aload #4
    //   90: aload_3
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;[B)Ljava/nio/ByteBuffer;
    //   96: pop
    //   97: aload #4
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/ByteBuffer;
    //   104: pop
    //   105: aload_0
    //   106: aload #4
    //   108: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   113: return
    //   114: aload_2
    //   115: ldc_w -1476013196
    //   118: dup
    //   119: isub
    //   120: iconst_0
    //   121: ior
    //   122: ldc_w 1601517560
    //   125: iand
    //   126: ldc_w '232'
    //   129: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   134: checkcast java/lang/StringBuilder
    //   137: goto -> 140
    //   140: swap
    //   141: ldc_w 360305637
    //   144: dup
    //   145: ldc_w -414510154
    //   148: ishl
    //   149: isub
    //   150: ldc_w 473551840
    //   153: ixor
    //   154: dup2
    //   155: if_icmpge -> 6
    //   158: pop
    //   159: dup2
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   165: bipush #26
    //   167: ixor
    //   168: bipush #29
    //   170: iadd
    //   171: bipush #19
    //   173: iadd
    //   174: sipush #224
    //   177: iadd
    //   178: sipush #202
    //   181: isub
    //   182: i2c
    //   183: dup
    //   184: dup2_x2
    //   185: pop2
    //   186: dup2_x2
    //   187: dup2_x1
    //   188: pop2
    //   189: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   194: pop
    //   195: ldc_w 926560553
    //   198: dup
    //   199: ixor
    //   200: iconst_1
    //   201: ixor
    //   202: iadd
    //   203: swap
    //   204: goto -> 140
  }
  
  public abstract void xyn(ByteBuffer paramByteBuffer);
  
  public abstract void sws();
  
  static {
    // Byte code:
    //   0: ldc_w 193551494
    //   3: ldc_w -832920299
    //   6: ior
    //   7: ldc_w -807666210
    //   10: ixor
    //   11: anewarray java/lang/invoke/MethodHandle
    //   14: putstatic zj.noz : [Ljava/lang/invoke/MethodHandle;
    //   17: goto -> 220
    //   20: swap
    //   21: ldc_w -427572654
    //   24: ldc_w 1188696789
    //   27: ior
    //   28: ldc_w -421801260
    //   31: ixor
    //   32: dup2
    //   33: if_icmpge -> 297
    //   36: pop
    //   37: dup2
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   43: bipush #86
    //   45: ixor
    //   46: sipush #145
    //   49: ixor
    //   50: dup
    //   51: iconst_0
    //   52: iand
    //   53: bipush #16
    //   55: ishr
    //   56: swap
    //   57: iconst_0
    //   58: ishl
    //   59: ior
    //   60: bipush #114
    //   62: isub
    //   63: dup
    //   64: ldc_w 65535
    //   67: iand
    //   68: iconst_0
    //   69: ishr
    //   70: swap
    //   71: bipush #16
    //   73: ishl
    //   74: ior
    //   75: i2c
    //   76: dup
    //   77: dup2_x2
    //   78: pop2
    //   79: dup2_x2
    //   80: dup2_x1
    //   81: pop2
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   87: pop
    //   88: ldc_w 34579359
    //   91: ldc_w 975466681
    //   94: ixor
    //   95: ldc_w 942396199
    //   98: ixor
    //   99: iadd
    //   100: swap
    //   101: goto -> 242
    //   104: ldc_w -1326742361
    //   107: ldc_w -1783687750
    //   110: iushr
    //   111: ldc_w -1142765603
    //   114: ixor
    //   115: istore_0
    //   116: goto -> 153
    //   119: pop2
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   125: aastore
    //   126: dup
    //   127: iconst_1
    //   128: ldc_w 855789334
    //   131: ldc_w 69078443
    //   134: ishr
    //   135: ldc_w 417865
    //   138: ixor
    //   139: ldc_w 'ပ倓နထ倒途'
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   147: checkcast java/lang/StringBuilder
    //   150: goto -> 604
    //   153: iload_0
    //   154: ldc_w 857120498
    //   157: iadd
    //   158: ldc_w 700333995
    //   161: isub
    //   162: ldc_w 339609268
    //   165: ixor
    //   166: ldc_w 961748425
    //   169: ixor
    //   170: ldc_w 163556521
    //   173: iadd
    //   174: ldc_w 491056580
    //   177: isub
    //   178: lookupswitch default -> 507, -724501718 -> 623, 43823370 -> 335, 198063210 -> 20, 2112521701 -> 507
    //   220: ldc_w -1951345316
    //   223: istore_0
    //   224: goto -> 738
    //   227: ldc_w 1221061845
    //   230: ldc_w 543692962
    //   233: ishl
    //   234: ldc_w 317405509
    //   237: ixor
    //   238: istore_0
    //   239: goto -> 153
    //   242: ldc_w 1616934441
    //   245: ldc_w 1745361091
    //   248: ishl
    //   249: ldc_w 686034609
    //   252: ior
    //   253: ldc_w -1394192459
    //   256: iand
    //   257: istore_0
    //   258: goto -> 153
    //   261: pop2
    //   262: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   267: aastore
    //   268: dup
    //   269: iconst_2
    //   270: ldc_w -1433296018
    //   273: ldc_w 1898319555
    //   276: ishr
    //   277: iconst_0
    //   278: ior
    //   279: ldc_w 11305216
    //   282: iand
    //   283: ldc_w 'x'
    //   286: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   291: checkcast java/lang/StringBuilder
    //   294: goto -> 242
    //   297: ldc_w -351291120
    //   300: ldc_w -896909365
    //   303: iushr
    //   304: ldc_w 989858883
    //   307: ior
    //   308: ldc_w -6238397
    //   311: iand
    //   312: istore_0
    //   313: goto -> 429
    //   316: ldc_w 534834579
    //   319: ldc_w 1124837782
    //   322: ixor
    //   323: ldc_w 2013436089
    //   326: ior
    //   327: ldc_w 2134547899
    //   330: iand
    //   331: istore_0
    //   332: goto -> 429
    //   335: swap
    //   336: ldc_w 1734715806
    //   339: dup
    //   340: isub
    //   341: iconst_4
    //   342: ixor
    //   343: dup2
    //   344: if_icmpge -> 771
    //   347: pop
    //   348: dup2
    //   349: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   354: bipush #11
    //   356: isub
    //   357: sipush #217
    //   360: isub
    //   361: bipush #85
    //   363: iadd
    //   364: dup
    //   365: ldc_w 63488
    //   368: iand
    //   369: bipush #11
    //   371: ishr
    //   372: swap
    //   373: iconst_5
    //   374: ishl
    //   375: ior
    //   376: bipush #7
    //   378: isub
    //   379: i2c
    //   380: dup
    //   381: dup2_x2
    //   382: pop2
    //   383: dup2_x2
    //   384: dup2_x1
    //   385: pop2
    //   386: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   391: pop
    //   392: ldc_w 1322331753
    //   395: ldc_w 1388179487
    //   398: ixor
    //   399: iconst_1
    //   400: ior
    //   401: ldc_w 17834113
    //   404: iand
    //   405: iadd
    //   406: swap
    //   407: goto -> 227
    //   410: ldc_w -1038978513
    //   413: ldc_w -987839864
    //   416: ishl
    //   417: ldc_w -523255673
    //   420: ior
    //   421: ldc_w -35665265
    //   424: iand
    //   425: istore_0
    //   426: goto -> 429
    //   429: iload_0
    //   430: ldc_w 932997510
    //   433: isub
    //   434: ldc_w 936505586
    //   437: ixor
    //   438: ldc_w 1442746034
    //   441: iadd
    //   442: ldc_w 1394374299
    //   445: ixor
    //   446: ldc_w 854493373
    //   449: iadd
    //   450: ldc_w 790321125
    //   453: ixor
    //   454: lookupswitch default -> 704, -983529186 -> 261, -500434368 -> 119, 595593906 -> 704, 1752815912 -> 496
    //   496: pop2
    //   497: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   502: aastore
    //   503: putstatic zj.ej : [Ljava/lang/String;
    //   506: return
    //   507: swap
    //   508: ldc_w -938062064
    //   511: ldc_w 667266798
    //   514: imul
    //   515: bipush #6
    //   517: ior
    //   518: ldc_w -1979416561
    //   521: iand
    //   522: dup2
    //   523: if_icmpge -> 410
    //   526: pop
    //   527: dup2
    //   528: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   533: dup
    //   534: ldc_w 65408
    //   537: iand
    //   538: bipush #7
    //   540: ishr
    //   541: swap
    //   542: bipush #9
    //   544: ishl
    //   545: ior
    //   546: sipush #136
    //   549: ixor
    //   550: sipush #168
    //   553: ixor
    //   554: dup
    //   555: ldc 65472
    //   557: iand
    //   558: bipush #6
    //   560: ishr
    //   561: swap
    //   562: bipush #10
    //   564: ishl
    //   565: ior
    //   566: dup
    //   567: ldc 65534
    //   569: iand
    //   570: iconst_1
    //   571: ishr
    //   572: swap
    //   573: bipush #15
    //   575: ishl
    //   576: ior
    //   577: i2c
    //   578: dup
    //   579: dup2_x2
    //   580: pop2
    //   581: dup2_x2
    //   582: dup2_x1
    //   583: pop2
    //   584: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   589: pop
    //   590: ldc_w 139306102
    //   593: ldc_w -719749186
    //   596: iushr
    //   597: iconst_1
    //   598: ixor
    //   599: iadd
    //   600: swap
    //   601: goto -> 604
    //   604: ldc_w -1949098713
    //   607: ldc_w -368484691
    //   610: iadd
    //   611: ldc_w -1842735834
    //   614: ior
    //   615: ldc_w -1163166410
    //   618: iand
    //   619: istore_0
    //   620: goto -> 153
    //   623: swap
    //   624: ldc_w 274136596
    //   627: ldc_w 28101377
    //   630: iand
    //   631: ldc_w 313871
    //   634: ixor
    //   635: dup2
    //   636: if_icmpge -> 316
    //   639: pop
    //   640: dup2
    //   641: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   646: sipush #143
    //   649: ixor
    //   650: sipush #231
    //   653: ixor
    //   654: sipush #147
    //   657: isub
    //   658: bipush #79
    //   660: isub
    //   661: dup
    //   662: ldc_w 65535
    //   665: iand
    //   666: iconst_0
    //   667: ishr
    //   668: swap
    //   669: bipush #16
    //   671: ishl
    //   672: ior
    //   673: i2c
    //   674: dup
    //   675: dup2_x2
    //   676: pop2
    //   677: dup2_x2
    //   678: dup2_x1
    //   679: pop2
    //   680: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   685: pop
    //   686: ldc_w -1162526625
    //   689: ldc_w -1951832489
    //   692: iadd
    //   693: iconst_1
    //   694: ior
    //   695: ldc_w -1878976255
    //   698: iand
    //   699: iadd
    //   700: swap
    //   701: goto -> 104
    //   704: pop2
    //   705: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   710: aastore
    //   711: dup
    //   712: iconst_3
    //   713: ldc_w 1192146381
    //   716: ldc_w 371911770
    //   719: ior
    //   720: ldc_w 1462697439
    //   723: ixor
    //   724: ldc_w '?悑ꂑ뢑'
    //   727: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   732: checkcast java/lang/StringBuilder
    //   735: goto -> 227
    //   738: iconst_4
    //   739: anewarray java/lang/String
    //   742: dup
    //   743: iconst_0
    //   744: ldc_w 738682560
    //   747: ldc_w -1431200850
    //   750: iand
    //   751: iconst_0
    //   752: ior
    //   753: ldc_w 1137500204
    //   756: iand
    //   757: ldc_w 'ŒŎŁĩŜşŘŞŃŇŏĩŎŃŜ'
    //   760: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   765: checkcast java/lang/StringBuilder
    //   768: goto -> 104
    //   771: ldc_w 591441224
    //   774: dup
    //   775: ior
    //   776: ldc_w -585836551
    //   779: ixor
    //   780: istore_0
    //   781: goto -> 429
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 948
    //   3: ishr
    //   4: swap
    //   5: bipush #6
    //   7: goto -> 356
    //   10: ior
    //   11: goto -> 1276
    //   14: ldc_w -412764534
    //   17: goto -> 921
    //   20: dup
    //   21: ldc 32768
    //   23: iand
    //   24: bipush #15
    //   26: ishr
    //   27: swap
    //   28: iconst_1
    //   29: ishl
    //   30: ior
    //   31: goto -> 766
    //   34: dup
    //   35: goto -> 955
    //   38: pop
    //   39: goto -> 14
    //   42: ldc_w 1041629317
    //   45: goto -> 1002
    //   48: iadd
    //   49: goto -> 1102
    //   52: ixor
    //   53: goto -> 588
    //   56: ldc_w 2001694070
    //   59: goto -> 1272
    //   62: ldc_w 1136482110
    //   65: goto -> 1143
    //   68: ixor
    //   69: goto -> 860
    //   72: isub
    //   73: goto -> 978
    //   76: aload_3
    //   77: iconst_4
    //   78: aaload
    //   79: checkcast java/lang/Integer
    //   82: invokevirtual intValue : ()I
    //   85: istore #10
    //   87: goto -> 453
    //   90: ishl
    //   91: goto -> 294
    //   94: iadd
    //   95: goto -> 1372
    //   98: ldc_w -1356963843
    //   101: goto -> 1316
    //   104: ishl
    //   105: goto -> 998
    //   108: ishl
    //   109: ior
    //   110: goto -> 699
    //   113: ldc_w 1506184620
    //   116: goto -> 207
    //   119: ldc_w 399201506
    //   122: goto -> 1050
    //   125: dup
    //   126: ldc 65472
    //   128: goto -> 649
    //   131: lookupswitch default -> 1105, 84127125 -> 230, 1480385885 -> 194, 1659702577 -> 428, 1724353719 -> 898, 1797130288 -> 230
    //   180: i2c
    //   181: goto -> 917
    //   184: pop
    //   185: goto -> 671
    //   188: dup
    //   189: ldc 64512
    //   191: goto -> 1205
    //   194: aload_0
    //   195: aload #7
    //   197: aload #5
    //   199: aload #6
    //   201: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   204: goto -> 439
    //   207: ixor
    //   208: goto -> 313
    //   211: iconst_3
    //   212: ishr
    //   213: goto -> 834
    //   216: pop
    //   217: goto -> 62
    //   220: ishr
    //   221: swap
    //   222: iconst_5
    //   223: goto -> 1334
    //   226: iconst_0
    //   227: goto -> 736
    //   230: aload_0
    //   231: aload #7
    //   233: aload #5
    //   235: aload #6
    //   237: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   240: goto -> 439
    //   243: iand
    //   244: goto -> 568
    //   247: ldc_w 885727041
    //   250: goto -> 532
    //   253: pop2
    //   254: invokevirtual toString : ()Ljava/lang/String;
    //   257: astore #5
    //   259: aload_3
    //   260: iconst_2
    //   261: aaload
    //   262: checkcast java/lang/String
    //   265: new java/lang/StringBuilder
    //   268: dup
    //   269: dup2_x1
    //   270: pop2
    //   271: invokespecial <init> : (Ljava/lang/String;)V
    //   274: ldc_w 1356686482
    //   277: goto -> 606
    //   280: pop
    //   281: goto -> 485
    //   284: iadd
    //   285: goto -> 1386
    //   288: sipush #250
    //   291: goto -> 819
    //   294: ior
    //   295: goto -> 1264
    //   298: swap
    //   299: dup
    //   300: invokevirtual length : ()I
    //   303: swap
    //   304: dup_x2
    //   305: pop
    //   306: goto -> 871
    //   309: isub
    //   310: goto -> 331
    //   313: ldc_w 1741467770
    //   316: goto -> 1288
    //   319: ldc_w 820448094
    //   322: goto -> 655
    //   325: ldc_w 1999061181
    //   328: goto -> 396
    //   331: sipush #221
    //   334: goto -> 1324
    //   337: dup
    //   338: goto -> 991
    //   341: ldc_w 820448094
    //   344: goto -> 951
    //   347: pop
    //   348: goto -> 787
    //   351: bipush #121
    //   353: goto -> 678
    //   356: ishl
    //   357: ior
    //   358: goto -> 466
    //   361: pop2
    //   362: invokevirtual toString : ()Ljava/lang/String;
    //   365: ldc zj
    //   367: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   370: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   373: astore #6
    //   375: aload_3
    //   376: iconst_3
    //   377: aaload
    //   378: checkcast java/lang/String
    //   381: new java/lang/StringBuilder
    //   384: dup
    //   385: dup2_x1
    //   386: pop2
    //   387: invokespecial <init> : (Ljava/lang/String;)V
    //   390: ldc_w -1741033535
    //   393: goto -> 633
    //   396: iadd
    //   397: goto -> 519
    //   400: iand
    //   401: bipush #11
    //   403: goto -> 220
    //   406: pop
    //   407: goto -> 730
    //   410: isub
    //   411: goto -> 781
    //   414: dup
    //   415: goto -> 1251
    //   418: iadd
    //   419: goto -> 226
    //   422: ldc_w 1436340589
    //   425: goto -> 410
    //   428: aload_0
    //   429: aload #7
    //   431: aload #6
    //   433: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   436: goto -> 439
    //   439: dup
    //   440: getstatic zj.noz : [Ljava/lang/invoke/MethodHandle;
    //   443: swap
    //   444: iload #10
    //   446: goto -> 594
    //   449: ixor
    //   450: goto -> 1006
    //   453: getstatic zj.noz : [Ljava/lang/invoke/MethodHandle;
    //   456: iload #10
    //   458: goto -> 1235
    //   461: ishl
    //   462: ior
    //   463: goto -> 984
    //   466: sipush #163
    //   469: ixor
    //   470: goto -> 125
    //   473: ldc_w 1741467770
    //   476: goto -> 1088
    //   479: if_icmpge -> 1068
    //   482: goto -> 280
    //   485: dup2
    //   486: invokevirtual charAt : (I)C
    //   489: goto -> 1241
    //   492: ldc_w 630211716
    //   495: goto -> 745
    //   498: ixor
    //   499: goto -> 473
    //   502: ixor
    //   503: goto -> 113
    //   506: ldc_w -2067385280
    //   509: goto -> 1268
    //   512: dup2
    //   513: invokevirtual charAt : (I)C
    //   516: goto -> 1309
    //   519: ldc_w 885727041
    //   522: goto -> 284
    //   525: ishr
    //   526: swap
    //   527: bipush #16
    //   529: goto -> 90
    //   532: iadd
    //   533: goto -> 720
    //   536: swap
    //   537: dup
    //   538: invokevirtual length : ()I
    //   541: swap
    //   542: dup_x2
    //   543: pop
    //   544: goto -> 1347
    //   547: iconst_1
    //   548: ior
    //   549: goto -> 759
    //   552: iand
    //   553: goto -> 823
    //   556: sipush #171
    //   559: goto -> 94
    //   562: goto -> 298
    //   565: goto -> 536
    //   568: iconst_5
    //   569: goto -> 1116
    //   572: ldc_w 2001694070
    //   575: goto -> 842
    //   578: iadd
    //   579: goto -> 247
    //   582: ldc_w 181265691
    //   585: goto -> 72
    //   588: ldc_w 1506184620
    //   591: goto -> 498
    //   594: ldc_w 431046684
    //   597: goto -> 502
    //   600: bipush #15
    //   602: ishr
    //   603: goto -> 1211
    //   606: ldc_w 986764211
    //   609: goto -> 1046
    //   612: if_icmpge -> 361
    //   615: goto -> 726
    //   618: iconst_0
    //   619: goto -> 930
    //   622: ldc_w -2075678671
    //   625: iand
    //   626: goto -> 1191
    //   629: iconst_0
    //   630: goto -> 525
    //   633: ldc_w -620801671
    //   636: goto -> 418
    //   639: iadd
    //   640: goto -> 422
    //   643: dup
    //   644: ldc 32768
    //   646: goto -> 1096
    //   649: iand
    //   650: bipush #6
    //   652: goto -> 864
    //   655: isub
    //   656: goto -> 325
    //   659: ldc_w 65504
    //   662: goto -> 243
    //   665: ldc_w 598114615
    //   668: goto -> 1231
    //   671: dup2
    //   672: invokevirtual charAt : (I)C
    //   675: goto -> 337
    //   678: ixor
    //   679: goto -> 414
    //   682: astore_0
    //   683: new java/lang/invoke/MutableCallSite
    //   686: dup
    //   687: aload_0
    //   688: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   691: areturn
    //   692: aload_2
    //   693: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   696: goto -> 682
    //   699: sipush #223
    //   702: ixor
    //   703: goto -> 971
    //   706: ldc_w 1999061181
    //   709: goto -> 578
    //   712: isub
    //   713: goto -> 740
    //   716: i2c
    //   717: goto -> 34
    //   720: ldc_w 418083223
    //   723: goto -> 1320
    //   726: pop
    //   727: goto -> 512
    //   730: ldc_w 320478017
    //   733: goto -> 1257
    //   736: ior
    //   737: goto -> 506
    //   740: swap
    //   741: aastore
    //   742: goto -> 692
    //   745: iadd
    //   746: goto -> 1282
    //   749: isub
    //   750: goto -> 288
    //   753: ishr
    //   754: swap
    //   755: iconst_1
    //   756: goto -> 108
    //   759: ldc_w -270198351
    //   762: iand
    //   763: goto -> 48
    //   766: dup
    //   767: ldc_w 65520
    //   770: iand
    //   771: iconst_4
    //   772: ishr
    //   773: swap
    //   774: bipush #12
    //   776: ishl
    //   777: ior
    //   778: goto -> 1217
    //   781: ldc_w 616864759
    //   784: goto -> 1168
    //   787: aload_3
    //   788: iconst_0
    //   789: aaload
    //   790: checkcast java/lang/Integer
    //   793: invokevirtual intValue : ()I
    //   796: istore #4
    //   798: aload_3
    //   799: iconst_1
    //   800: aaload
    //   801: checkcast java/lang/String
    //   804: new java/lang/StringBuilder
    //   807: dup
    //   808: dup2_x1
    //   809: pop2
    //   810: invokespecial <init> : (Ljava/lang/String;)V
    //   813: ldc_w 1594723933
    //   816: goto -> 98
    //   819: ixor
    //   820: goto -> 180
    //   823: swap
    //   824: dup
    //   825: invokevirtual length : ()I
    //   828: swap
    //   829: dup_x2
    //   830: pop
    //   831: goto -> 1160
    //   834: swap
    //   835: bipush #13
    //   837: ishl
    //   838: ior
    //   839: goto -> 20
    //   842: iadd
    //   843: goto -> 882
    //   846: dup
    //   847: ldc 32768
    //   849: iand
    //   850: bipush #15
    //   852: ishr
    //   853: swap
    //   854: iconst_1
    //   855: ishl
    //   856: ior
    //   857: goto -> 1351
    //   860: iconst_0
    //   861: goto -> 10
    //   864: ishr
    //   865: swap
    //   866: bipush #10
    //   868: goto -> 461
    //   871: dup2
    //   872: if_icmpge -> 253
    //   875: goto -> 184
    //   878: iand
    //   879: goto -> 629
    //   882: ldc_w 892888159
    //   885: goto -> 1164
    //   888: sipush #183
    //   891: goto -> 309
    //   894: isub
    //   895: goto -> 341
    //   898: aload_0
    //   899: aload #7
    //   901: aload #5
    //   903: aload #6
    //   905: ldc zj
    //   907: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   910: goto -> 439
    //   913: ior
    //   914: goto -> 351
    //   917: dup
    //   918: goto -> 1149
    //   921: ldc_w -251437327
    //   924: ldc_w 1392521019
    //   927: goto -> 1123
    //   930: ior
    //   931: goto -> 1366
    //   934: dup
    //   935: ldc 57344
    //   937: iand
    //   938: bipush #13
    //   940: ishr
    //   941: swap
    //   942: iconst_3
    //   943: ishl
    //   944: ior
    //   945: goto -> 846
    //   948: goto -> 76
    //   951: isub
    //   952: goto -> 706
    //   955: dup2_x2
    //   956: pop2
    //   957: dup2_x2
    //   958: dup2_x1
    //   959: pop2
    //   960: invokevirtual setCharAt : (IC)V
    //   963: goto -> 406
    //   966: bipush #55
    //   968: goto -> 749
    //   971: dup
    //   972: ldc_w 63488
    //   975: goto -> 400
    //   978: ldc_w 303759903
    //   981: goto -> 1012
    //   984: sipush #132
    //   987: isub
    //   988: goto -> 1172
    //   991: ldc_w 65528
    //   994: iand
    //   995: goto -> 211
    //   998: ior
    //   999: goto -> 888
    //   1002: isub
    //   1003: goto -> 665
    //   1006: ldc_w 856851089
    //   1009: goto -> 894
    //   1012: iadd
    //   1013: goto -> 492
    //   1016: dup
    //   1017: ldc_w 63488
    //   1020: iand
    //   1021: bipush #11
    //   1023: ishr
    //   1024: swap
    //   1025: iconst_5
    //   1026: ishl
    //   1027: ior
    //   1028: goto -> 934
    //   1031: ldc_w 856851089
    //   1034: goto -> 1343
    //   1037: ixor
    //   1038: goto -> 119
    //   1041: iconst_1
    //   1042: ior
    //   1043: goto -> 622
    //   1046: isub
    //   1047: goto -> 618
    //   1050: ixor
    //   1051: goto -> 582
    //   1054: dup
    //   1055: ldc 57344
    //   1057: iand
    //   1058: bipush #13
    //   1060: ishr
    //   1061: swap
    //   1062: iconst_3
    //   1063: ishl
    //   1064: ior
    //   1065: goto -> 1016
    //   1068: pop2
    //   1069: invokevirtual toString : ()Ljava/lang/String;
    //   1072: iconst_0
    //   1073: ldc zj
    //   1075: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1078: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1081: astore #7
    //   1083: iload #4
    //   1085: goto -> 1199
    //   1088: ixor
    //   1089: goto -> 56
    //   1092: iadd
    //   1093: goto -> 565
    //   1096: iand
    //   1097: bipush #15
    //   1099: goto -> 753
    //   1102: goto -> 823
    //   1105: new java/lang/UnsupportedOperationException
    //   1108: dup
    //   1109: ldc_w 'Unsupported handle type!'
    //   1112: invokespecial <init> : (Ljava/lang/String;)V
    //   1115: athrow
    //   1116: ishr
    //   1117: swap
    //   1118: bipush #11
    //   1120: goto -> 104
    //   1123: iushr
    //   1124: iushr
    //   1125: goto -> 547
    //   1128: dup
    //   1129: ldc_w 61440
    //   1132: iand
    //   1133: bipush #12
    //   1135: ishr
    //   1136: swap
    //   1137: iconst_4
    //   1138: ishl
    //   1139: ior
    //   1140: goto -> 716
    //   1143: ldc_w -890590861
    //   1146: goto -> 68
    //   1149: dup2_x2
    //   1150: pop2
    //   1151: dup2_x2
    //   1152: dup2_x1
    //   1153: pop2
    //   1154: invokevirtual setCharAt : (IC)V
    //   1157: goto -> 216
    //   1160: dup2
    //   1161: goto -> 612
    //   1164: ixor
    //   1165: goto -> 1031
    //   1168: ixor
    //   1169: goto -> 42
    //   1172: sipush #208
    //   1175: iadd
    //   1176: goto -> 643
    //   1179: dup
    //   1180: dup2_x2
    //   1181: pop2
    //   1182: dup2_x2
    //   1183: dup2_x1
    //   1184: pop2
    //   1185: invokevirtual setCharAt : (IC)V
    //   1188: goto -> 38
    //   1191: iadd
    //   1192: goto -> 562
    //   1195: aaload
    //   1196: goto -> 1292
    //   1199: ldc_w 1461128214
    //   1202: goto -> 1037
    //   1205: iand
    //   1206: bipush #10
    //   1208: goto -> 3
    //   1211: swap
    //   1212: iconst_1
    //   1213: ishl
    //   1214: goto -> 913
    //   1217: sipush #214
    //   1220: isub
    //   1221: goto -> 1054
    //   1224: sipush #210
    //   1227: isub
    //   1228: goto -> 188
    //   1231: isub
    //   1232: goto -> 131
    //   1235: ldc_w 431046684
    //   1238: goto -> 52
    //   1241: dup
    //   1242: goto -> 1328
    //   1245: ldc_w 892888159
    //   1248: goto -> 449
    //   1251: ldc_w 65535
    //   1254: goto -> 878
    //   1257: ldc_w -938359949
    //   1260: isub
    //   1261: goto -> 1041
    //   1264: dup
    //   1265: goto -> 659
    //   1268: iand
    //   1269: goto -> 536
    //   1272: iadd
    //   1273: goto -> 1245
    //   1276: ldc_w 545259571
    //   1279: goto -> 1339
    //   1282: ldc_w 7287546
    //   1285: goto -> 639
    //   1288: ixor
    //   1289: goto -> 572
    //   1292: dup
    //   1293: ifnonnull -> 439
    //   1296: goto -> 347
    //   1299: ldc_w 975189225
    //   1302: goto -> 1305
    //   1305: ixor
    //   1306: goto -> 298
    //   1309: sipush #174
    //   1312: iadd
    //   1313: goto -> 1224
    //   1316: imul
    //   1317: goto -> 1299
    //   1320: isub
    //   1321: goto -> 1195
    //   1324: iadd
    //   1325: goto -> 556
    //   1328: ldc 32768
    //   1330: iand
    //   1331: goto -> 600
    //   1334: ishl
    //   1335: ior
    //   1336: goto -> 1378
    //   1339: iand
    //   1340: goto -> 1092
    //   1343: isub
    //   1344: goto -> 319
    //   1347: dup2
    //   1348: goto -> 479
    //   1351: dup
    //   1352: ldc 64512
    //   1354: iand
    //   1355: bipush #10
    //   1357: ishr
    //   1358: swap
    //   1359: bipush #6
    //   1361: ishl
    //   1362: ior
    //   1363: goto -> 1128
    //   1366: ldc_w 1620140544
    //   1369: goto -> 552
    //   1372: sipush #205
    //   1375: goto -> 1382
    //   1378: i2c
    //   1379: goto -> 1179
    //   1382: ixor
    //   1383: goto -> 966
    //   1386: ldc_w 418083223
    //   1389: goto -> 712
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 992
    //   3: ishl
    //   4: ior
    //   5: goto -> 714
    //   8: ldc_w 1318979873
    //   11: goto -> 661
    //   14: iadd
    //   15: goto -> 1127
    //   18: iadd
    //   19: goto -> 1266
    //   22: ldc_w 1665031824
    //   25: goto -> 1251
    //   28: ldc_w 1665031824
    //   31: goto -> 1014
    //   34: ishl
    //   35: ior
    //   36: goto -> 47
    //   39: ixor
    //   40: goto -> 1008
    //   43: ixor
    //   44: goto -> 1198
    //   47: sipush #212
    //   50: ixor
    //   51: goto -> 427
    //   54: pop
    //   55: goto -> 1104
    //   58: getstatic zj.noz : [Ljava/lang/invoke/MethodHandle;
    //   61: iload #10
    //   63: goto -> 980
    //   66: iand
    //   67: iconst_4
    //   68: goto -> 373
    //   71: ldc_w 1346302558
    //   74: goto -> 486
    //   77: dup
    //   78: ishl
    //   79: goto -> 692
    //   82: ior
    //   83: goto -> 807
    //   86: ldc_w -1929377734
    //   89: goto -> 1255
    //   92: ldc_w 1172341013
    //   95: goto -> 336
    //   98: i2c
    //   99: goto -> 1076
    //   102: ldc_w 1697062076
    //   105: goto -> 364
    //   108: dup
    //   109: isub
    //   110: goto -> 508
    //   113: aload_3
    //   114: iconst_0
    //   115: aaload
    //   116: checkcast java/lang/Integer
    //   119: invokevirtual intValue : ()I
    //   122: istore #4
    //   124: aload_3
    //   125: iconst_1
    //   126: aaload
    //   127: checkcast java/lang/String
    //   130: new java/lang/StringBuilder
    //   133: dup
    //   134: dup2_x1
    //   135: pop2
    //   136: invokespecial <init> : (Ljava/lang/String;)V
    //   139: ldc_w 1378488217
    //   142: goto -> 1292
    //   145: goto -> 747
    //   148: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   151: goto -> 532
    //   154: iadd
    //   155: goto -> 1070
    //   158: ldc_w 1587938293
    //   161: goto -> 168
    //   164: ixor
    //   165: goto -> 236
    //   168: iadd
    //   169: goto -> 457
    //   172: bipush #13
    //   174: ishr
    //   175: goto -> 1023
    //   178: swap
    //   179: dup
    //   180: invokevirtual length : ()I
    //   183: swap
    //   184: dup_x2
    //   185: pop
    //   186: goto -> 528
    //   189: ldc 57344
    //   191: iand
    //   192: goto -> 172
    //   195: iand
    //   196: bipush #16
    //   198: goto -> 546
    //   201: astore_0
    //   202: new java/lang/invoke/MutableCallSite
    //   205: dup
    //   206: aload_0
    //   207: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   210: areturn
    //   211: dup
    //   212: ldc 64512
    //   214: goto -> 1185
    //   217: ldc_w 1479431823
    //   220: goto -> 1281
    //   223: ldc_w 198149132
    //   226: goto -> 1045
    //   229: ldc_w -1314376492
    //   232: iand
    //   233: goto -> 1088
    //   236: lookupswitch default -> 888, 296113666 -> 1039, 494061408 -> 631, 993331332 -> 148, 1321864430 -> 950
    //   280: aload_2
    //   281: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   284: goto -> 201
    //   287: isub
    //   288: goto -> 1150
    //   291: iand
    //   292: iconst_4
    //   293: goto -> 1304
    //   296: goto -> 899
    //   299: dup
    //   300: goto -> 463
    //   303: bipush #60
    //   305: iadd
    //   306: goto -> 1002
    //   309: pop
    //   310: goto -> 1097
    //   313: goto -> 280
    //   316: nop
    //   317: nop
    //   318: nop
    //   319: nop
    //   320: nop
    //   321: athrow
    //   322: goto -> 113
    //   325: sipush #208
    //   328: ixor
    //   329: goto -> 672
    //   332: iadd
    //   333: goto -> 1210
    //   336: ixor
    //   337: goto -> 1331
    //   340: dup2
    //   341: goto -> 842
    //   344: iand
    //   345: bipush #15
    //   347: goto -> 518
    //   350: dup
    //   351: ldc 65472
    //   353: goto -> 969
    //   356: iadd
    //   357: goto -> 830
    //   360: iadd
    //   361: goto -> 470
    //   364: ixor
    //   365: goto -> 747
    //   368: ishl
    //   369: ior
    //   370: goto -> 665
    //   373: ishr
    //   374: swap
    //   375: bipush #12
    //   377: goto -> 34
    //   380: pop2
    //   381: invokevirtual toString : ()Ljava/lang/String;
    //   384: iconst_0
    //   385: ldc zj
    //   387: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   390: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   393: astore #6
    //   395: aload_3
    //   396: iconst_3
    //   397: aaload
    //   398: checkcast java/lang/String
    //   401: new java/lang/StringBuilder
    //   404: dup
    //   405: dup2_x1
    //   406: pop2
    //   407: invokespecial <init> : (Ljava/lang/String;)V
    //   410: ldc_w 1895156399
    //   413: goto -> 836
    //   416: ishr
    //   417: swap
    //   418: bipush #6
    //   420: goto -> 975
    //   423: isub
    //   424: goto -> 8
    //   427: sipush #241
    //   430: isub
    //   431: goto -> 1191
    //   434: iand
    //   435: bipush #6
    //   437: goto -> 819
    //   440: ishr
    //   441: swap
    //   442: bipush #15
    //   444: goto -> 1065
    //   447: iadd
    //   448: goto -> 1059
    //   451: if_icmpge -> 574
    //   454: goto -> 758
    //   457: ldc_w 2129516286
    //   460: goto -> 788
    //   463: ldc_w 65532
    //   466: iand
    //   467: goto -> 956
    //   470: aaload
    //   471: goto -> 1259
    //   474: iadd
    //   475: goto -> 145
    //   478: dup2
    //   479: goto -> 451
    //   482: pop
    //   483: goto -> 322
    //   486: ixor
    //   487: goto -> 552
    //   490: ishr
    //   491: swap
    //   492: bipush #10
    //   494: goto -> 1276
    //   497: ishr
    //   498: swap
    //   499: bipush #16
    //   501: goto -> 1034
    //   504: iconst_0
    //   505: goto -> 82
    //   508: iconst_1
    //   509: ixor
    //   510: goto -> 1272
    //   513: ishl
    //   514: ior
    //   515: goto -> 644
    //   518: ishr
    //   519: swap
    //   520: iconst_1
    //   521: goto -> 368
    //   524: iand
    //   525: goto -> 899
    //   528: dup2
    //   529: goto -> 649
    //   532: iload #11
    //   534: ifeq -> 621
    //   537: goto -> 313
    //   540: ldc_w 209297780
    //   543: goto -> 607
    //   546: ishr
    //   547: swap
    //   548: iconst_0
    //   549: goto -> 765
    //   552: ldc_w 414024089
    //   555: goto -> 43
    //   558: dup2_x2
    //   559: pop2
    //   560: dup2_x2
    //   561: dup2_x1
    //   562: pop2
    //   563: invokevirtual setCharAt : (IC)V
    //   566: goto -> 1030
    //   569: ishl
    //   570: ior
    //   571: goto -> 679
    //   574: pop2
    //   575: invokevirtual toString : ()Ljava/lang/String;
    //   578: ldc zj
    //   580: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   583: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   586: invokevirtual returnType : ()Ljava/lang/Class;
    //   589: astore #7
    //   591: aload_0
    //   592: aload #6
    //   594: aload #5
    //   596: aload #7
    //   598: iload #4
    //   600: goto -> 708
    //   603: ior
    //   604: goto -> 1179
    //   607: iadd
    //   608: goto -> 158
    //   611: dup
    //   612: ldc 65472
    //   614: goto -> 434
    //   617: ixor
    //   618: goto -> 22
    //   621: dup
    //   622: getstatic zj.noz : [Ljava/lang/invoke/MethodHandle;
    //   625: swap
    //   626: iload #10
    //   628: goto -> 944
    //   631: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   634: goto -> 532
    //   637: dup
    //   638: ldc_w 65520
    //   641: goto -> 291
    //   644: dup
    //   645: iconst_0
    //   646: goto -> 195
    //   649: if_icmpge -> 1365
    //   652: goto -> 309
    //   655: dup
    //   656: ldc 49152
    //   658: goto -> 858
    //   661: ixor
    //   662: goto -> 223
    //   665: sipush #189
    //   668: iadd
    //   669: goto -> 611
    //   672: sipush #237
    //   675: iadd
    //   676: goto -> 1156
    //   679: sipush #210
    //   682: isub
    //   683: goto -> 1049
    //   686: ishr
    //   687: swap
    //   688: iconst_4
    //   689: goto -> 569
    //   692: iconst_1
    //   693: ior
    //   694: goto -> 1216
    //   697: ldc_w 409952000
    //   700: goto -> 356
    //   703: iand
    //   704: iconst_0
    //   705: goto -> 497
    //   708: ldc_w 316203098
    //   711: goto -> 423
    //   714: dup
    //   715: ldc 64512
    //   717: goto -> 1173
    //   720: ishr
    //   721: swap
    //   722: iconst_3
    //   723: goto -> 513
    //   726: dup
    //   727: ldc_w 65520
    //   730: goto -> 66
    //   733: swap
    //   734: bipush #14
    //   736: ishl
    //   737: ior
    //   738: goto -> 882
    //   741: bipush #110
    //   743: isub
    //   744: goto -> 1160
    //   747: swap
    //   748: dup
    //   749: invokevirtual length : ()I
    //   752: swap
    //   753: dup_x2
    //   754: pop
    //   755: goto -> 478
    //   758: pop
    //   759: goto -> 931
    //   762: goto -> 178
    //   765: ishl
    //   766: ior
    //   767: goto -> 350
    //   770: ldc_w 1964139799
    //   773: goto -> 617
    //   776: iand
    //   777: bipush #13
    //   779: goto -> 720
    //   782: bipush #61
    //   784: ixor
    //   785: goto -> 637
    //   788: isub
    //   789: goto -> 92
    //   792: iand
    //   793: iconst_1
    //   794: goto -> 440
    //   797: ldc_w 1500660195
    //   800: goto -> 229
    //   803: iadd
    //   804: goto -> 1311
    //   807: ldc_w -2010083318
    //   810: goto -> 524
    //   813: ldc_w 1992977852
    //   816: goto -> 164
    //   819: ishr
    //   820: swap
    //   821: bipush #10
    //   823: goto -> 1018
    //   826: iconst_0
    //   827: goto -> 603
    //   830: ldc_w 1767617353
    //   833: goto -> 287
    //   836: ldc_w 198094323
    //   839: goto -> 1093
    //   842: if_icmpge -> 380
    //   845: goto -> 1247
    //   848: dup
    //   849: goto -> 558
    //   852: ldc_w 504138459
    //   855: goto -> 332
    //   858: iand
    //   859: bipush #14
    //   861: goto -> 921
    //   864: iadd
    //   865: goto -> 770
    //   868: ldc_w 1346302558
    //   871: goto -> 39
    //   874: iand
    //   875: goto -> 178
    //   878: iadd
    //   879: goto -> 762
    //   882: dup
    //   883: ldc 65534
    //   885: goto -> 792
    //   888: new java/lang/UnsupportedOperationException
    //   891: dup
    //   892: ldc_w 'Unsupported handle type!'
    //   895: invokespecial <init> : (Ljava/lang/String;)V
    //   898: athrow
    //   899: swap
    //   900: dup
    //   901: invokevirtual length : ()I
    //   904: swap
    //   905: dup_x2
    //   906: pop
    //   907: goto -> 340
    //   910: dup
    //   911: ldc 57344
    //   913: goto -> 1359
    //   916: ishl
    //   917: ior
    //   918: goto -> 1316
    //   921: ishr
    //   922: swap
    //   923: iconst_2
    //   924: goto -> 916
    //   927: iadd
    //   928: goto -> 852
    //   931: dup2
    //   932: invokevirtual charAt : (I)C
    //   935: goto -> 1055
    //   938: iand
    //   939: bipush #12
    //   941: goto -> 686
    //   944: ldc_w 2038828620
    //   947: goto -> 864
    //   950: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   953: goto -> 532
    //   956: iconst_2
    //   957: ishr
    //   958: goto -> 733
    //   961: dup
    //   962: goto -> 1341
    //   965: i2c
    //   966: goto -> 848
    //   969: iand
    //   970: bipush #6
    //   972: goto -> 490
    //   975: ishl
    //   976: ior
    //   977: goto -> 98
    //   980: ldc_w 2038828620
    //   983: goto -> 14
    //   986: ldc_w 136534436
    //   989: goto -> 108
    //   992: goto -> 1133
    //   995: dup2
    //   996: invokevirtual charAt : (I)C
    //   999: goto -> 1352
    //   1002: bipush #48
    //   1004: isub
    //   1005: goto -> 741
    //   1008: ldc_w 414024089
    //   1011: goto -> 1337
    //   1014: isub
    //   1015: goto -> 71
    //   1018: ishl
    //   1019: ior
    //   1020: goto -> 965
    //   1023: swap
    //   1024: iconst_3
    //   1025: ishl
    //   1026: ior
    //   1027: goto -> 655
    //   1030: pop
    //   1031: goto -> 797
    //   1034: ishl
    //   1035: ior
    //   1036: goto -> 1204
    //   1039: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1042: goto -> 532
    //   1045: iadd
    //   1046: goto -> 540
    //   1049: bipush #77
    //   1051: iadd
    //   1052: goto -> 325
    //   1055: dup
    //   1056: goto -> 189
    //   1059: ldc_w 790083249
    //   1062: goto -> 803
    //   1065: ishl
    //   1066: ior
    //   1067: goto -> 910
    //   1070: ldc_w 504138459
    //   1073: goto -> 447
    //   1076: dup
    //   1077: dup2_x2
    //   1078: pop2
    //   1079: dup2_x2
    //   1080: dup2_x1
    //   1081: pop2
    //   1082: invokevirtual setCharAt : (IC)V
    //   1085: goto -> 1227
    //   1088: iconst_1
    //   1089: ior
    //   1090: goto -> 1285
    //   1093: isub
    //   1094: goto -> 102
    //   1097: dup2
    //   1098: invokevirtual charAt : (I)C
    //   1101: goto -> 299
    //   1104: ldc_w -347215127
    //   1107: goto -> 77
    //   1110: ishl
    //   1111: ior
    //   1112: goto -> 1166
    //   1115: ishr
    //   1116: swap
    //   1117: iconst_3
    //   1118: goto -> 1231
    //   1121: ldc_w 1507375380
    //   1124: goto -> 927
    //   1127: ldc_w 1964139799
    //   1130: goto -> 1323
    //   1133: iconst_0
    //   1134: istore #11
    //   1136: aload_3
    //   1137: iconst_4
    //   1138: aaload
    //   1139: checkcast java/lang/Integer
    //   1142: invokevirtual intValue : ()I
    //   1145: istore #10
    //   1147: goto -> 58
    //   1150: ldc_w 1507375380
    //   1153: goto -> 154
    //   1156: i2c
    //   1157: goto -> 961
    //   1160: dup
    //   1161: ldc 57344
    //   1163: goto -> 776
    //   1166: dup
    //   1167: ldc_w 61440
    //   1170: goto -> 938
    //   1173: iand
    //   1174: bipush #10
    //   1176: goto -> 416
    //   1179: ldc_w -2147409919
    //   1182: goto -> 874
    //   1185: iand
    //   1186: bipush #10
    //   1188: goto -> 1240
    //   1191: dup
    //   1192: ldc_w 65535
    //   1195: goto -> 703
    //   1198: ldc_w 409952000
    //   1201: goto -> 18
    //   1204: dup
    //   1205: ldc 32768
    //   1207: goto -> 344
    //   1210: ldc_w 790083249
    //   1213: goto -> 360
    //   1216: ldc_w 606609483
    //   1219: iand
    //   1220: goto -> 878
    //   1223: isub
    //   1224: goto -> 1121
    //   1227: pop
    //   1228: goto -> 986
    //   1231: ishl
    //   1232: ior
    //   1233: goto -> 782
    //   1236: isub
    //   1237: goto -> 826
    //   1240: ishr
    //   1241: swap
    //   1242: bipush #6
    //   1244: goto -> 3
    //   1247: pop
    //   1248: goto -> 995
    //   1251: isub
    //   1252: goto -> 868
    //   1255: ixor
    //   1256: goto -> 504
    //   1259: dup
    //   1260: ifnonnull -> 532
    //   1263: goto -> 482
    //   1266: ldc_w 1767617353
    //   1269: goto -> 1223
    //   1272: iadd
    //   1273: goto -> 296
    //   1276: ishl
    //   1277: ior
    //   1278: goto -> 211
    //   1281: iadd
    //   1282: goto -> 813
    //   1285: ldc_w 1816374067
    //   1288: iand
    //   1289: goto -> 474
    //   1292: ldc_w -265584453
    //   1295: goto -> 1236
    //   1298: bipush #56
    //   1300: iadd
    //   1301: goto -> 303
    //   1304: ishr
    //   1305: swap
    //   1306: bipush #12
    //   1308: goto -> 1110
    //   1311: swap
    //   1312: aastore
    //   1313: goto -> 280
    //   1316: sipush #130
    //   1319: ixor
    //   1320: goto -> 726
    //   1323: ixor
    //   1324: goto -> 28
    //   1327: isub
    //   1328: goto -> 217
    //   1331: ldc_w 595186180
    //   1334: goto -> 1327
    //   1337: ixor
    //   1338: goto -> 697
    //   1341: dup2_x2
    //   1342: pop2
    //   1343: dup2_x2
    //   1344: dup2_x1
    //   1345: pop2
    //   1346: invokevirtual setCharAt : (IC)V
    //   1349: goto -> 54
    //   1352: sipush #171
    //   1355: isub
    //   1356: goto -> 1298
    //   1359: iand
    //   1360: bipush #13
    //   1362: goto -> 1115
    //   1365: pop2
    //   1366: invokevirtual toString : ()Ljava/lang/String;
    //   1369: astore #5
    //   1371: aload_3
    //   1372: iconst_2
    //   1373: aaload
    //   1374: checkcast java/lang/String
    //   1377: new java/lang/StringBuilder
    //   1380: dup
    //   1381: dup2_x1
    //   1382: pop2
    //   1383: invokespecial <init> : (Ljava/lang/String;)V
    //   1386: ldc_w -95999297
    //   1389: goto -> 86
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\zj.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */