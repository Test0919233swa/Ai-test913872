import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public enum ix {
  ev, gix, dsx;
  
  public static final MethodHandle[] edn;
  
  static {
    // Byte code:
    //   0: ldc -1355826758
    //   2: ldc -793113039
    //   4: iushr
    //   5: sipush #22402
    //   8: ixor
    //   9: anewarray java/lang/invoke/MethodHandle
    //   12: putstatic ix.edn : [Ljava/lang/invoke/MethodHandle;
    //   15: goto -> 57
    //   18: pop2
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   24: iconst_0
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   30: checkcast ix
    //   33: putstatic ix.ev : Lix;
    //   36: ldc -1807666200
    //   38: dup
    //   39: swap
    //   40: iand
    //   41: ldc -1807666200
    //   43: ixor
    //   44: ldc 'ƁƆƘƐƌƀƁƉƂƈ'
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   51: checkcast java/lang/StringBuilder
    //   54: goto -> 60
    //   57: goto -> 348
    //   60: swap
    //   61: ldc 247714900
    //   63: ldc -975139481
    //   65: imul
    //   66: ldc 977056198
    //   68: ixor
    //   69: dup2
    //   70: if_icmpge -> 127
    //   73: pop
    //   74: dup2
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   80: sipush #185
    //   83: isub
    //   84: sipush #182
    //   87: iadd
    //   88: bipush #24
    //   90: iadd
    //   91: sipush #179
    //   94: isub
    //   95: sipush #173
    //   98: ixor
    //   99: i2c
    //   100: dup
    //   101: dup2_x2
    //   102: pop2
    //   103: dup2_x2
    //   104: dup2_x1
    //   105: pop2
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   111: pop
    //   112: ldc -173551317
    //   114: ldc -2101759342
    //   116: ior
    //   117: iconst_0
    //   118: ior
    //   119: ldc 4194373
    //   121: iand
    //   122: iadd
    //   123: swap
    //   124: goto -> 60
    //   127: pop2
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   133: iconst_1
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   139: checkcast ix
    //   142: putstatic ix.gix : Lix;
    //   145: ldc -185067021
    //   147: ldc 747361418
    //   149: iadd
    //   150: ldc 562294397
    //   152: ixor
    //   153: ldc 'ＬＨＥＪＧＡ：ＶＪＱＰ'
    //   155: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   160: checkcast java/lang/StringBuilder
    //   163: goto -> 196
    //   166: pop2
    //   167: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   172: iconst_2
    //   173: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   178: checkcast ix
    //   181: putstatic ix.dsx : Lix;
    //   184: <illegal opcode> JNT : ()[Lix;
    //   189: checkcast [Lix;
    //   192: putstatic ix.ahh : [Lix;
    //   195: return
    //   196: swap
    //   197: ldc 941050598
    //   199: ldc 1296139426
    //   201: ldc 497618793
    //   203: iadd
    //   204: isub
    //   205: bipush #11
    //   207: ior
    //   208: ldc 542181391
    //   210: iand
    //   211: dup2
    //   212: if_icmpge -> 166
    //   215: pop
    //   216: dup2
    //   217: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   222: sipush #171
    //   225: iadd
    //   226: sipush #149
    //   229: iadd
    //   230: dup
    //   231: iconst_0
    //   232: iand
    //   233: bipush #16
    //   235: ishr
    //   236: swap
    //   237: iconst_0
    //   238: ishl
    //   239: ior
    //   240: bipush #88
    //   242: isub
    //   243: bipush #93
    //   245: ixor
    //   246: i2c
    //   247: dup
    //   248: dup2_x2
    //   249: pop2
    //   250: dup2_x2
    //   251: dup2_x1
    //   252: pop2
    //   253: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   258: pop
    //   259: ldc 324827670
    //   261: ldc -1240656830
    //   263: iand
    //   264: iconst_1
    //   265: ior
    //   266: ldc -2116001243
    //   268: iand
    //   269: iadd
    //   270: swap
    //   271: goto -> 196
    //   274: swap
    //   275: ldc -383145477
    //   277: ldc 1725786507
    //   279: iushr
    //   280: iconst_0
    //   281: ior
    //   282: ldc 352338508
    //   284: iand
    //   285: dup2
    //   286: if_icmpge -> 18
    //   289: pop
    //   290: dup2
    //   291: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   296: bipush #100
    //   298: iadd
    //   299: sipush #208
    //   302: iadd
    //   303: bipush #35
    //   305: ixor
    //   306: bipush #97
    //   308: iadd
    //   309: dup
    //   310: ldc 65528
    //   312: iand
    //   313: iconst_3
    //   314: ishr
    //   315: swap
    //   316: bipush #13
    //   318: ishl
    //   319: ior
    //   320: i2c
    //   321: dup
    //   322: dup2_x2
    //   323: pop2
    //   324: dup2_x2
    //   325: dup2_x1
    //   326: pop2
    //   327: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   332: pop
    //   333: ldc -370836360
    //   335: ldc -2075002781
    //   337: ixor
    //   338: iconst_0
    //   339: ior
    //   340: ldc -1845484959
    //   342: iand
    //   343: iadd
    //   344: swap
    //   345: goto -> 274
    //   348: ldc -863794020
    //   350: ldc -240683650
    //   352: iand
    //   353: iconst_0
    //   354: ior
    //   355: ldc 1014796642
    //   357: iand
    //   358: ldc 'øĀø°'
    //   360: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   365: checkcast java/lang/StringBuilder
    //   368: goto -> 274
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1297
    //   3: ishr
    //   4: swap
    //   5: bipush #10
    //   7: goto -> 1325
    //   10: dup
    //   11: goto -> 771
    //   14: iand
    //   15: bipush #10
    //   17: goto -> 677
    //   20: lookupswitch default -> 1089, 353054224 -> 1118, 489930076 -> 408, 1190161663 -> 122, 1204895347 -> 301, 1842398695 -> 122
    //   72: ior
    //   73: goto -> 424
    //   76: sipush #230
    //   79: goto -> 1074
    //   82: ldc 1422737035
    //   84: goto -> 140
    //   87: astore_0
    //   88: new java/lang/invoke/MutableCallSite
    //   91: dup
    //   92: aload_0
    //   93: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   96: areturn
    //   97: ldc 1105100056
    //   99: goto -> 377
    //   102: iadd
    //   103: goto -> 82
    //   106: dup
    //   107: ldc 32768
    //   109: goto -> 344
    //   112: bipush #106
    //   114: ixor
    //   115: goto -> 438
    //   118: dup2
    //   119: goto -> 522
    //   122: aload_0
    //   123: aload #7
    //   125: aload #5
    //   127: aload #6
    //   129: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   132: goto -> 278
    //   135: ldc 1141517050
    //   137: goto -> 658
    //   140: ixor
    //   141: goto -> 1313
    //   144: isub
    //   145: goto -> 1235
    //   148: ldc -1482827525
    //   150: goto -> 1049
    //   153: ldc 2090310088
    //   155: goto -> 1010
    //   158: iand
    //   159: bipush #10
    //   161: goto -> 806
    //   164: ishr
    //   165: swap
    //   166: iconst_5
    //   167: goto -> 790
    //   170: dup
    //   171: ifnonnull -> 278
    //   174: goto -> 217
    //   177: ldc 65024
    //   179: goto -> 710
    //   182: swap
    //   183: bipush #7
    //   185: ishl
    //   186: goto -> 731
    //   189: sipush #168
    //   192: goto -> 385
    //   195: ldc 805688569
    //   197: goto -> 952
    //   200: iand
    //   201: bipush #6
    //   203: goto -> 3
    //   206: ishl
    //   207: ior
    //   208: goto -> 328
    //   211: ldc -120224834
    //   213: ixor
    //   214: goto -> 779
    //   217: pop
    //   218: goto -> 825
    //   221: iadd
    //   222: goto -> 235
    //   225: ldc 65024
    //   227: iand
    //   228: goto -> 1250
    //   231: pop
    //   232: goto -> 975
    //   235: ldc 1993420413
    //   237: goto -> 593
    //   240: ldc 1770847726
    //   242: goto -> 358
    //   245: ior
    //   246: goto -> 1161
    //   249: ishr
    //   250: swap
    //   251: bipush #14
    //   253: goto -> 1133
    //   256: ishr
    //   257: swap
    //   258: bipush #10
    //   260: goto -> 1193
    //   263: iadd
    //   264: goto -> 528
    //   267: iand
    //   268: bipush #11
    //   270: goto -> 164
    //   273: ldc 617194188
    //   275: goto -> 1026
    //   278: dup
    //   279: getstatic ix.edn : [Ljava/lang/invoke/MethodHandle;
    //   282: swap
    //   283: iload #10
    //   285: goto -> 403
    //   288: dup
    //   289: goto -> 225
    //   292: ishl
    //   293: ior
    //   294: goto -> 783
    //   297: pop
    //   298: goto -> 982
    //   301: aload_0
    //   302: aload #7
    //   304: aload #5
    //   306: aload #6
    //   308: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   311: goto -> 278
    //   314: pop
    //   315: goto -> 544
    //   318: iadd
    //   319: goto -> 634
    //   322: dup
    //   323: ldc 65535
    //   325: goto -> 1138
    //   328: dup
    //   329: ldc 64512
    //   331: goto -> 742
    //   334: isub
    //   335: goto -> 273
    //   338: bipush #82
    //   340: ixor
    //   341: goto -> 1061
    //   344: iand
    //   345: bipush #15
    //   347: goto -> 1155
    //   350: ixor
    //   351: goto -> 419
    //   354: ixor
    //   355: goto -> 1282
    //   358: isub
    //   359: goto -> 1240
    //   362: ishl
    //   363: goto -> 1043
    //   366: goto -> 666
    //   369: getstatic ix.edn : [Ljava/lang/invoke/MethodHandle;
    //   372: iload #10
    //   374: goto -> 653
    //   377: ixor
    //   378: goto -> 1205
    //   381: ishr
    //   382: goto -> 684
    //   385: ixor
    //   386: goto -> 459
    //   389: isub
    //   390: goto -> 1256
    //   393: ldc 1178568786
    //   395: goto -> 450
    //   398: ldc 363512607
    //   400: goto -> 362
    //   403: ldc 1449580923
    //   405: goto -> 144
    //   408: aload_0
    //   409: aload #7
    //   411: aload #6
    //   413: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   416: goto -> 278
    //   419: ldc 2070926128
    //   421: goto -> 1057
    //   424: bipush #98
    //   426: goto -> 1225
    //   429: ldc 415475699
    //   431: goto -> 381
    //   434: i2c
    //   435: goto -> 876
    //   438: dup
    //   439: ldc 65532
    //   441: goto -> 1172
    //   444: bipush #105
    //   446: ixor
    //   447: goto -> 619
    //   450: isub
    //   451: goto -> 240
    //   454: ldc 1141517050
    //   456: goto -> 1035
    //   459: sipush #205
    //   462: goto -> 1039
    //   465: dup
    //   466: goto -> 901
    //   469: if_icmpge -> 905
    //   472: goto -> 231
    //   475: if_icmpge -> 485
    //   478: goto -> 297
    //   481: isub
    //   482: goto -> 454
    //   485: pop2
    //   486: invokevirtual toString : ()Ljava/lang/String;
    //   489: astore #5
    //   491: aload_3
    //   492: iconst_2
    //   493: aaload
    //   494: checkcast java/lang/String
    //   497: new java/lang/StringBuilder
    //   500: dup
    //   501: dup2_x1
    //   502: pop2
    //   503: invokespecial <init> : (Ljava/lang/String;)V
    //   506: ldc 1877844195
    //   508: goto -> 398
    //   511: ldc 1660201904
    //   513: goto -> 354
    //   516: ldc -1333685964
    //   518: ixor
    //   519: goto -> 626
    //   522: if_icmpge -> 560
    //   525: goto -> 861
    //   528: ldc 1178568786
    //   530: goto -> 630
    //   533: dup2_x2
    //   534: pop2
    //   535: dup2_x2
    //   536: dup2_x1
    //   537: pop2
    //   538: invokevirtual setCharAt : (IC)V
    //   541: goto -> 748
    //   544: ldc -53251979
    //   546: goto -> 945
    //   549: ishr
    //   550: swap
    //   551: iconst_0
    //   552: goto -> 1188
    //   555: bipush #59
    //   557: goto -> 589
    //   560: pop2
    //   561: invokevirtual toString : ()Ljava/lang/String;
    //   564: iconst_0
    //   565: ldc ix
    //   567: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   570: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   573: astore #7
    //   575: iload #4
    //   577: goto -> 813
    //   580: dup
    //   581: iconst_0
    //   582: goto -> 1276
    //   585: isub
    //   586: goto -> 1217
    //   589: isub
    //   590: goto -> 76
    //   593: isub
    //   594: goto -> 1014
    //   597: aload_3
    //   598: iconst_4
    //   599: aaload
    //   600: checkcast java/lang/Integer
    //   603: invokevirtual intValue : ()I
    //   606: istore #10
    //   608: goto -> 369
    //   611: ixor
    //   612: goto -> 865
    //   615: ixor
    //   616: goto -> 960
    //   619: dup
    //   620: ldc_w 65472
    //   623: goto -> 200
    //   626: iadd
    //   627: goto -> 366
    //   630: isub
    //   631: goto -> 640
    //   634: ldc_w 1542387419
    //   637: goto -> 102
    //   640: ldc 1770847726
    //   642: goto -> 795
    //   645: pop
    //   646: goto -> 1020
    //   649: iand
    //   650: goto -> 1143
    //   653: ldc 1449580923
    //   655: goto -> 1085
    //   658: isub
    //   659: goto -> 153
    //   662: dup2
    //   663: goto -> 475
    //   666: swap
    //   667: dup
    //   668: invokevirtual length : ()I
    //   671: swap
    //   672: dup_x2
    //   673: pop
    //   674: goto -> 118
    //   677: ishr
    //   678: swap
    //   679: bipush #6
    //   681: goto -> 292
    //   684: sipush #-1953
    //   687: goto -> 611
    //   690: ldc_w 27839560
    //   693: goto -> 1266
    //   696: sipush #151
    //   699: iadd
    //   700: goto -> 819
    //   703: ishr
    //   704: swap
    //   705: bipush #6
    //   707: goto -> 1005
    //   710: iand
    //   711: goto -> 756
    //   714: ishr
    //   715: swap
    //   716: bipush #6
    //   718: goto -> 971
    //   721: dup
    //   722: ldc 64512
    //   724: goto -> 158
    //   727: dup
    //   728: goto -> 177
    //   731: ior
    //   732: goto -> 189
    //   735: ishr
    //   736: swap
    //   737: bipush #7
    //   739: goto -> 1330
    //   742: iand
    //   743: bipush #10
    //   745: goto -> 703
    //   748: pop
    //   749: goto -> 1319
    //   752: iadd
    //   753: goto -> 1152
    //   756: bipush #9
    //   758: goto -> 735
    //   761: ldc_w 27839560
    //   764: goto -> 481
    //   767: ixor
    //   768: goto -> 666
    //   771: ior
    //   772: goto -> 148
    //   775: i2c
    //   776: goto -> 1148
    //   779: iadd
    //   780: goto -> 1198
    //   783: sipush #249
    //   786: iadd
    //   787: goto -> 799
    //   790: ishl
    //   791: ior
    //   792: goto -> 106
    //   795: isub
    //   796: goto -> 1300
    //   799: sipush #164
    //   802: iadd
    //   803: goto -> 721
    //   806: ishr
    //   807: swap
    //   808: bipush #6
    //   810: goto -> 1030
    //   813: ldc_w 120569994
    //   816: goto -> 1288
    //   819: bipush #54
    //   821: iadd
    //   822: goto -> 338
    //   825: aload_3
    //   826: iconst_0
    //   827: aaload
    //   828: checkcast java/lang/Integer
    //   831: invokevirtual intValue : ()I
    //   834: istore #4
    //   836: aload_3
    //   837: iconst_1
    //   838: aaload
    //   839: checkcast java/lang/String
    //   842: new java/lang/StringBuilder
    //   845: dup
    //   846: dup2_x1
    //   847: pop2
    //   848: invokespecial <init> : (Ljava/lang/String;)V
    //   851: ldc_w -1023523770
    //   854: goto -> 429
    //   857: iconst_0
    //   858: goto -> 767
    //   861: pop
    //   862: goto -> 1210
    //   865: swap
    //   866: dup
    //   867: invokevirtual length : ()I
    //   870: swap
    //   871: dup_x2
    //   872: pop
    //   873: goto -> 662
    //   876: dup
    //   877: dup2_x2
    //   878: pop2
    //   879: dup2_x2
    //   880: dup2_x1
    //   881: pop2
    //   882: invokevirtual setCharAt : (IC)V
    //   885: goto -> 314
    //   888: bipush #19
    //   890: isub
    //   891: goto -> 322
    //   894: ishr
    //   895: swap
    //   896: bipush #16
    //   898: goto -> 1292
    //   901: ixor
    //   902: goto -> 857
    //   905: pop2
    //   906: invokevirtual toString : ()Ljava/lang/String;
    //   909: ldc ix
    //   911: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   914: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   917: astore #6
    //   919: aload_3
    //   920: iconst_3
    //   921: aaload
    //   922: checkcast java/lang/String
    //   925: new java/lang/StringBuilder
    //   928: dup
    //   929: dup2_x1
    //   930: pop2
    //   931: invokespecial <init> : (Ljava/lang/String;)V
    //   934: ldc_w -928175174
    //   937: goto -> 465
    //   940: ldc 64512
    //   942: goto -> 649
    //   945: ldc_w 67564490
    //   948: ixor
    //   949: goto -> 211
    //   952: ixor
    //   953: goto -> 20
    //   956: isub
    //   957: goto -> 1068
    //   960: swap
    //   961: dup
    //   962: invokevirtual length : ()I
    //   965: swap
    //   966: dup_x2
    //   967: pop
    //   968: goto -> 989
    //   971: ishl
    //   972: goto -> 245
    //   975: dup2
    //   976: invokevirtual charAt : (I)C
    //   979: goto -> 1229
    //   982: dup2
    //   983: invokevirtual charAt : (I)C
    //   986: goto -> 288
    //   989: dup2
    //   990: goto -> 469
    //   993: sipush #214
    //   996: isub
    //   997: goto -> 1306
    //   1000: ldc 2090310088
    //   1002: goto -> 263
    //   1005: ishl
    //   1006: ior
    //   1007: goto -> 888
    //   1010: iadd
    //   1011: goto -> 393
    //   1014: ldc_w 830755939
    //   1017: goto -> 1221
    //   1020: ldc_w -1103243951
    //   1023: goto -> 1181
    //   1026: isub
    //   1027: goto -> 1261
    //   1030: ishl
    //   1031: ior
    //   1032: goto -> 444
    //   1035: isub
    //   1036: goto -> 1000
    //   1039: isub
    //   1040: goto -> 1246
    //   1043: ldc_w -2147483648
    //   1046: goto -> 615
    //   1049: ixor
    //   1050: goto -> 752
    //   1053: ixor
    //   1054: goto -> 727
    //   1057: ixor
    //   1058: goto -> 690
    //   1061: dup
    //   1062: ldc_w 63488
    //   1065: goto -> 267
    //   1068: sipush #180
    //   1071: goto -> 1053
    //   1074: ixor
    //   1075: goto -> 775
    //   1078: aload_2
    //   1079: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1082: goto -> 87
    //   1085: isub
    //   1086: goto -> 97
    //   1089: new java/lang/UnsupportedOperationException
    //   1092: dup
    //   1093: ldc_w 'Unsupported handle type!'
    //   1096: invokespecial <init> : (Ljava/lang/String;)V
    //   1099: athrow
    //   1100: iand
    //   1101: bipush #6
    //   1103: goto -> 256
    //   1106: dup
    //   1107: dup2_x2
    //   1108: pop2
    //   1109: dup2_x2
    //   1110: dup2_x1
    //   1111: pop2
    //   1112: invokevirtual setCharAt : (IC)V
    //   1115: goto -> 645
    //   1118: aload_0
    //   1119: aload #7
    //   1121: aload #5
    //   1123: aload #6
    //   1125: ldc ix
    //   1127: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1130: goto -> 278
    //   1133: ishl
    //   1134: ior
    //   1135: goto -> 696
    //   1138: iand
    //   1139: iconst_0
    //   1140: goto -> 894
    //   1143: bipush #10
    //   1145: goto -> 714
    //   1148: dup
    //   1149: goto -> 533
    //   1152: goto -> 865
    //   1155: ishr
    //   1156: swap
    //   1157: iconst_1
    //   1158: goto -> 206
    //   1161: bipush #51
    //   1163: goto -> 956
    //   1166: ldc_w 554345584
    //   1169: goto -> 221
    //   1172: iand
    //   1173: iconst_2
    //   1174: goto -> 249
    //   1177: i2c
    //   1178: goto -> 1106
    //   1181: ldc_w 247219300
    //   1184: ixor
    //   1185: goto -> 516
    //   1188: ishl
    //   1189: ior
    //   1190: goto -> 434
    //   1193: ishl
    //   1194: ior
    //   1195: goto -> 580
    //   1198: goto -> 960
    //   1201: ixor
    //   1202: goto -> 761
    //   1205: ldc 2070926128
    //   1207: goto -> 1201
    //   1210: dup2
    //   1211: invokevirtual charAt : (I)C
    //   1214: goto -> 112
    //   1217: aaload
    //   1218: goto -> 170
    //   1221: iadd
    //   1222: goto -> 195
    //   1225: ixor
    //   1226: goto -> 555
    //   1229: bipush #17
    //   1231: iadd
    //   1232: goto -> 1270
    //   1235: ldc 1105100056
    //   1237: goto -> 350
    //   1240: ldc_w 2044481133
    //   1243: goto -> 334
    //   1246: dup
    //   1247: goto -> 940
    //   1250: bipush #9
    //   1252: ishr
    //   1253: goto -> 182
    //   1256: ldc 617194188
    //   1258: goto -> 585
    //   1261: swap
    //   1262: aastore
    //   1263: goto -> 1078
    //   1266: isub
    //   1267: goto -> 135
    //   1270: dup
    //   1271: ldc 64512
    //   1273: goto -> 14
    //   1276: iand
    //   1277: bipush #16
    //   1279: goto -> 549
    //   1282: ldc_w 1029955313
    //   1285: goto -> 318
    //   1288: isub
    //   1289: goto -> 511
    //   1292: ishl
    //   1293: ior
    //   1294: goto -> 1177
    //   1297: goto -> 597
    //   1300: ldc_w 2044481133
    //   1303: goto -> 389
    //   1306: dup
    //   1307: ldc_w 65472
    //   1310: goto -> 1100
    //   1313: ldc_w 1506395255
    //   1316: goto -> 1334
    //   1319: ldc_w -1482827526
    //   1322: goto -> 10
    //   1325: ishl
    //   1326: ior
    //   1327: goto -> 993
    //   1330: ishl
    //   1331: goto -> 72
    //   1334: isub
    //   1335: goto -> 1166
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1235
    //   3: ldc_w 2016988126
    //   6: goto -> 1062
    //   9: pop
    //   10: goto -> 1105
    //   13: ishl
    //   14: ior
    //   15: goto -> 286
    //   18: bipush #112
    //   20: goto -> 1076
    //   23: iand
    //   24: iconst_4
    //   25: goto -> 974
    //   28: isub
    //   29: goto -> 777
    //   32: bipush #68
    //   34: goto -> 408
    //   37: dup
    //   38: ldc_w 49152
    //   41: goto -> 707
    //   44: i2c
    //   45: goto -> 925
    //   48: ldc_w 1339547266
    //   51: goto -> 246
    //   54: swap
    //   55: bipush #13
    //   57: ishl
    //   58: goto -> 250
    //   61: ishr
    //   62: swap
    //   63: iconst_2
    //   64: goto -> 846
    //   67: isub
    //   68: goto -> 1266
    //   71: ldc_w -1175092409
    //   74: goto -> 84
    //   77: ishr
    //   78: swap
    //   79: bipush #7
    //   81: goto -> 670
    //   84: dup
    //   85: goto -> 1156
    //   88: bipush #83
    //   90: goto -> 1045
    //   93: ldc_w -1546632371
    //   96: ishr
    //   97: goto -> 558
    //   100: ixor
    //   101: goto -> 392
    //   104: dup
    //   105: ldc_w 49152
    //   108: goto -> 223
    //   111: ldc_w 24374023
    //   114: goto -> 851
    //   117: ldc_w 65534
    //   120: goto -> 1343
    //   123: aload_2
    //   124: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   127: goto -> 624
    //   130: ixor
    //   131: goto -> 1041
    //   134: iand
    //   135: goto -> 1322
    //   138: dup
    //   139: goto -> 1194
    //   142: bipush #121
    //   144: goto -> 215
    //   147: ishl
    //   148: ior
    //   149: goto -> 37
    //   152: ixor
    //   153: goto -> 815
    //   156: swap
    //   157: dup
    //   158: invokevirtual length : ()I
    //   161: swap
    //   162: dup_x2
    //   163: pop
    //   164: goto -> 1361
    //   167: ixor
    //   168: goto -> 142
    //   171: sipush #221
    //   174: isub
    //   175: goto -> 104
    //   178: dup
    //   179: goto -> 280
    //   182: ixor
    //   183: goto -> 1218
    //   186: bipush #42
    //   188: goto -> 1190
    //   191: ishl
    //   192: goto -> 791
    //   195: sipush #245
    //   198: isub
    //   199: goto -> 433
    //   202: nop
    //   203: nop
    //   204: nop
    //   205: nop
    //   206: nop
    //   207: athrow
    //   208: swap
    //   209: bipush #10
    //   211: ishl
    //   212: goto -> 855
    //   215: ixor
    //   216: goto -> 44
    //   219: iadd
    //   220: goto -> 18
    //   223: iand
    //   224: bipush #14
    //   226: goto -> 541
    //   229: iadd
    //   230: goto -> 913
    //   233: if_icmpge -> 465
    //   236: goto -> 1335
    //   239: dup2
    //   240: invokevirtual charAt : (I)C
    //   243: goto -> 1149
    //   246: iadd
    //   247: goto -> 254
    //   250: ior
    //   251: goto -> 88
    //   254: ldc_w 900662047
    //   257: goto -> 429
    //   260: iadd
    //   261: goto -> 494
    //   264: ldc_w 1881245543
    //   267: goto -> 898
    //   270: iconst_0
    //   271: goto -> 1017
    //   274: sipush #182
    //   277: goto -> 167
    //   280: ldc_w 40947022
    //   283: goto -> 314
    //   286: dup
    //   287: ldc 32768
    //   289: goto -> 318
    //   292: sipush #216
    //   295: goto -> 219
    //   298: ldc_w 1339547266
    //   301: goto -> 260
    //   304: ldc_w -744131864
    //   307: goto -> 178
    //   310: dup
    //   311: goto -> 117
    //   314: ixor
    //   315: goto -> 703
    //   318: iand
    //   319: bipush #15
    //   321: goto -> 1143
    //   324: aload_3
    //   325: iconst_0
    //   326: aaload
    //   327: checkcast java/lang/Integer
    //   330: invokevirtual intValue : ()I
    //   333: istore #4
    //   335: aload_3
    //   336: iconst_1
    //   337: aaload
    //   338: checkcast java/lang/String
    //   341: new java/lang/StringBuilder
    //   344: dup
    //   345: dup2_x1
    //   346: pop2
    //   347: invokespecial <init> : (Ljava/lang/String;)V
    //   350: ldc_w 1333302292
    //   353: goto -> 638
    //   356: imul
    //   357: goto -> 1308
    //   360: swap
    //   361: aastore
    //   362: goto -> 123
    //   365: pop2
    //   366: invokevirtual toString : ()Ljava/lang/String;
    //   369: astore #5
    //   371: aload_3
    //   372: iconst_2
    //   373: aaload
    //   374: checkcast java/lang/String
    //   377: new java/lang/StringBuilder
    //   380: dup
    //   381: dup2_x1
    //   382: pop2
    //   383: invokespecial <init> : (Ljava/lang/String;)V
    //   386: ldc_w -1942775615
    //   389: goto -> 699
    //   392: ldc_w 2060682937
    //   395: goto -> 829
    //   398: iconst_1
    //   399: goto -> 547
    //   402: bipush #6
    //   404: ishr
    //   405: goto -> 208
    //   408: ixor
    //   409: goto -> 186
    //   412: ldc_w 1877001078
    //   415: goto -> 508
    //   418: bipush #25
    //   420: goto -> 981
    //   423: ldc_w 362604317
    //   426: goto -> 634
    //   429: isub
    //   430: goto -> 664
    //   433: dup
    //   434: ldc_w 65520
    //   437: goto -> 23
    //   440: ldc 65535
    //   442: goto -> 954
    //   445: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   448: goto -> 569
    //   451: sipush #170
    //   454: goto -> 1331
    //   457: ishl
    //   458: goto -> 504
    //   461: iadd
    //   462: goto -> 906
    //   465: pop2
    //   466: invokevirtual toString : ()Ljava/lang/String;
    //   469: ldc ix
    //   471: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   474: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   477: invokevirtual returnType : ()Ljava/lang/Class;
    //   480: astore #7
    //   482: aload_0
    //   483: aload #6
    //   485: aload #5
    //   487: aload #7
    //   489: iload #4
    //   491: goto -> 1087
    //   494: ldc_w 900662047
    //   497: goto -> 67
    //   500: isub
    //   501: goto -> 298
    //   504: ior
    //   505: goto -> 274
    //   508: ixor
    //   509: goto -> 577
    //   512: ldc_w 531373433
    //   515: goto -> 781
    //   518: swap
    //   519: dup
    //   520: invokevirtual length : ()I
    //   523: swap
    //   524: dup_x2
    //   525: pop
    //   526: goto -> 533
    //   529: ixor
    //   530: goto -> 3
    //   533: dup2
    //   534: goto -> 233
    //   537: ixor
    //   538: goto -> 412
    //   541: ishr
    //   542: swap
    //   543: iconst_2
    //   544: goto -> 13
    //   547: ishr
    //   548: swap
    //   549: bipush #15
    //   551: goto -> 457
    //   554: iand
    //   555: goto -> 518
    //   558: iconst_1
    //   559: ior
    //   560: goto -> 760
    //   563: ldc_w 542610427
    //   566: goto -> 825
    //   569: iload #11
    //   571: ifeq -> 1166
    //   574: goto -> 929
    //   577: lookupswitch default -> 943, 251257800 -> 989, 1030181717 -> 721, 1229198885 -> 445, 2141648833 -> 658
    //   620: iconst_0
    //   621: goto -> 1080
    //   624: astore_0
    //   625: new java/lang/invoke/MutableCallSite
    //   628: dup
    //   629: aload_0
    //   630: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   633: areturn
    //   634: iadd
    //   635: goto -> 1066
    //   638: dup
    //   639: goto -> 356
    //   642: swap
    //   643: dup
    //   644: invokevirtual length : ()I
    //   647: swap
    //   648: dup_x2
    //   649: pop
    //   650: goto -> 909
    //   653: ldc 65024
    //   655: goto -> 134
    //   658: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   661: goto -> 569
    //   664: ldc_w 1824813964
    //   667: goto -> 1182
    //   670: ishl
    //   671: goto -> 1027
    //   674: if_icmpge -> 1272
    //   677: goto -> 799
    //   680: ldc_w 598431794
    //   683: goto -> 100
    //   686: ixor
    //   687: goto -> 1160
    //   690: i2c
    //   691: goto -> 1206
    //   694: bipush #32
    //   696: goto -> 1224
    //   699: dup
    //   700: goto -> 995
    //   703: isub
    //   704: goto -> 892
    //   707: iand
    //   708: bipush #14
    //   710: goto -> 61
    //   713: ixor
    //   714: goto -> 264
    //   717: iadd
    //   718: goto -> 919
    //   721: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   724: goto -> 569
    //   727: ldc_w 1460701796
    //   730: goto -> 767
    //   733: imul
    //   734: goto -> 270
    //   737: bipush #20
    //   739: goto -> 795
    //   742: dup
    //   743: goto -> 932
    //   746: sipush #169
    //   749: goto -> 28
    //   752: isub
    //   753: goto -> 1176
    //   756: ixor
    //   757: goto -> 310
    //   760: ldc_w 394070077
    //   763: iand
    //   764: goto -> 461
    //   767: iand
    //   768: goto -> 156
    //   771: ldc_w 542610427
    //   774: goto -> 752
    //   777: dup
    //   778: goto -> 653
    //   781: ixor
    //   782: goto -> 968
    //   785: ldc_w 1503965686
    //   788: goto -> 1351
    //   791: ior
    //   792: goto -> 694
    //   795: ixor
    //   796: goto -> 1012
    //   799: pop
    //   800: goto -> 239
    //   803: pop
    //   804: goto -> 883
    //   807: iadd
    //   808: goto -> 785
    //   811: iadd
    //   812: goto -> 821
    //   815: ldc_w 932818687
    //   818: goto -> 879
    //   821: aaload
    //   822: goto -> 865
    //   825: isub
    //   826: goto -> 680
    //   829: isub
    //   830: goto -> 48
    //   833: ldc_w 691484733
    //   836: goto -> 985
    //   839: ior
    //   840: goto -> 727
    //   843: goto -> 518
    //   846: ishl
    //   847: ior
    //   848: goto -> 1355
    //   851: ixor
    //   852: goto -> 1139
    //   855: ior
    //   856: goto -> 451
    //   859: if_icmpge -> 365
    //   862: goto -> 9
    //   865: dup
    //   866: ifnonnull -> 569
    //   869: goto -> 803
    //   872: dup2
    //   873: invokevirtual charAt : (I)C
    //   876: goto -> 138
    //   879: iadd
    //   880: goto -> 962
    //   883: goto -> 324
    //   886: ldc_w 1881245543
    //   889: goto -> 1327
    //   892: ldc_w 30389059
    //   895: goto -> 130
    //   898: ixor
    //   899: goto -> 833
    //   902: ixor
    //   903: goto -> 642
    //   906: goto -> 642
    //   909: dup2
    //   910: goto -> 674
    //   913: ldc_w 1329153400
    //   916: goto -> 152
    //   919: ldc_w 531373433
    //   922: goto -> 529
    //   925: dup
    //   926: goto -> 1122
    //   929: goto -> 123
    //   932: dup2_x2
    //   933: pop2
    //   934: dup2_x2
    //   935: dup2_x1
    //   936: pop2
    //   937: invokevirtual setCharAt : (IC)V
    //   940: goto -> 1347
    //   943: new java/lang/UnsupportedOperationException
    //   946: dup
    //   947: ldc_w 'Unsupported handle type!'
    //   950: invokespecial <init> : (Ljava/lang/String;)V
    //   953: athrow
    //   954: iand
    //   955: goto -> 620
    //   958: iadd
    //   959: goto -> 1133
    //   962: ldc_w 551648273
    //   965: goto -> 1186
    //   968: ldc_w 2016988126
    //   971: goto -> 811
    //   974: ishr
    //   975: swap
    //   976: bipush #12
    //   978: goto -> 147
    //   981: iadd
    //   982: goto -> 32
    //   985: iadd
    //   986: goto -> 512
    //   989: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   992: goto -> 569
    //   995: ishl
    //   996: goto -> 1116
    //   999: iconst_3
    //   1000: ishr
    //   1001: goto -> 54
    //   1004: getstatic ix.edn : [Ljava/lang/invoke/MethodHandle;
    //   1007: iload #10
    //   1009: goto -> 771
    //   1012: bipush #106
    //   1014: goto -> 958
    //   1017: ior
    //   1018: goto -> 1243
    //   1021: ldc_w 1417178402
    //   1024: goto -> 93
    //   1027: ior
    //   1028: goto -> 737
    //   1031: ldc_w 691484733
    //   1034: goto -> 717
    //   1037: pop
    //   1038: goto -> 304
    //   1041: iadd
    //   1042: goto -> 1053
    //   1045: ixor
    //   1046: goto -> 1112
    //   1049: dup
    //   1050: goto -> 1228
    //   1053: goto -> 156
    //   1056: ldc_w 227922754
    //   1059: goto -> 733
    //   1062: iadd
    //   1063: goto -> 360
    //   1066: ldc_w 1234953224
    //   1069: goto -> 182
    //   1072: pop
    //   1073: goto -> 1021
    //   1076: iadd
    //   1077: goto -> 1318
    //   1080: ishr
    //   1081: swap
    //   1082: bipush #16
    //   1084: goto -> 191
    //   1087: ldc_w 1689878511
    //   1090: goto -> 229
    //   1093: ldc_w 901301199
    //   1096: goto -> 807
    //   1099: bipush #28
    //   1101: ixor
    //   1102: goto -> 171
    //   1105: dup2
    //   1106: invokevirtual charAt : (I)C
    //   1109: goto -> 1049
    //   1112: dup
    //   1113: goto -> 440
    //   1116: ldc_w 409416066
    //   1119: goto -> 902
    //   1122: dup2_x2
    //   1123: pop2
    //   1124: dup2_x2
    //   1125: dup2_x1
    //   1126: pop2
    //   1127: invokevirtual setCharAt : (IC)V
    //   1130: goto -> 1037
    //   1133: sipush #173
    //   1136: goto -> 756
    //   1139: iadd
    //   1140: goto -> 843
    //   1143: ishr
    //   1144: swap
    //   1145: iconst_1
    //   1146: goto -> 1238
    //   1149: sipush #250
    //   1152: ixor
    //   1153: goto -> 195
    //   1156: iushr
    //   1157: goto -> 111
    //   1160: ldc_w 2060682937
    //   1163: goto -> 500
    //   1166: dup
    //   1167: getstatic ix.edn : [Ljava/lang/invoke/MethodHandle;
    //   1170: swap
    //   1171: iload #10
    //   1173: goto -> 563
    //   1176: ldc_w 598431794
    //   1179: goto -> 686
    //   1182: ixor
    //   1183: goto -> 886
    //   1186: iadd
    //   1187: goto -> 1093
    //   1190: isub
    //   1191: goto -> 1312
    //   1194: ldc 65528
    //   1196: iand
    //   1197: goto -> 999
    //   1200: bipush #81
    //   1202: ixor
    //   1203: goto -> 690
    //   1206: dup
    //   1207: dup2_x2
    //   1208: pop2
    //   1209: dup2_x2
    //   1210: dup2_x1
    //   1211: pop2
    //   1212: invokevirtual setCharAt : (IC)V
    //   1215: goto -> 1072
    //   1218: ldc_w 381981841
    //   1221: goto -> 537
    //   1224: isub
    //   1225: goto -> 418
    //   1228: ldc_w 65472
    //   1231: iand
    //   1232: goto -> 402
    //   1235: goto -> 1249
    //   1238: ishl
    //   1239: ior
    //   1240: goto -> 1200
    //   1243: ldc_w -871661565
    //   1246: goto -> 554
    //   1249: iconst_0
    //   1250: istore #11
    //   1252: aload_3
    //   1253: iconst_4
    //   1254: aaload
    //   1255: checkcast java/lang/Integer
    //   1258: invokevirtual intValue : ()I
    //   1261: istore #10
    //   1263: goto -> 1004
    //   1266: ldc_w 1824813964
    //   1269: goto -> 713
    //   1272: pop2
    //   1273: invokevirtual toString : ()Ljava/lang/String;
    //   1276: iconst_0
    //   1277: ldc ix
    //   1279: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1282: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1285: astore #6
    //   1287: aload_3
    //   1288: iconst_3
    //   1289: aaload
    //   1290: checkcast java/lang/String
    //   1293: new java/lang/StringBuilder
    //   1296: dup
    //   1297: dup2_x1
    //   1298: pop2
    //   1299: invokespecial <init> : (Ljava/lang/String;)V
    //   1302: ldc_w -602148982
    //   1305: goto -> 1056
    //   1308: iconst_0
    //   1309: goto -> 839
    //   1312: sipush #138
    //   1315: goto -> 1339
    //   1318: i2c
    //   1319: goto -> 742
    //   1322: bipush #9
    //   1324: goto -> 77
    //   1327: ixor
    //   1328: goto -> 1031
    //   1331: ixor
    //   1332: goto -> 746
    //   1335: pop
    //   1336: goto -> 872
    //   1339: ixor
    //   1340: goto -> 292
    //   1343: iand
    //   1344: goto -> 398
    //   1347: pop
    //   1348: goto -> 71
    //   1351: isub
    //   1352: goto -> 423
    //   1355: bipush #117
    //   1357: ixor
    //   1358: goto -> 1099
    //   1361: dup2
    //   1362: goto -> 859
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */