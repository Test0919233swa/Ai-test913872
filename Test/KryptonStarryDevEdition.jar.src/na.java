import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11909;

public class na extends wj {
  public wo rvm;
  
  public pw zbf;
  
  public pw ury;
  
  public pw uph;
  
  public float ce = 4.0F;
  
  public static final MethodHandle[] gdy = new MethodHandle[(0x49BFCFB8 ^ 0x2B73C59A | 0x18) & 0x90300078];
  
  public na(mb parammb, qee paramqee, int paramInt) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: aload_1
    //   8: aload_2
    //   9: iload_3
    //   10: invokespecial <init> : (Lmb;Lqee;I)V
    //   13: aload_0
    //   14: bipush #120
    //   16: sipush #210
    //   19: sipush #255
    //   22: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   27: checkcast pw
    //   30: putfield zbf : Lpw;
    //   33: aload_0
    //   34: bipush #30
    //   36: bipush #30
    //   38: bipush #35
    //   40: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   45: checkcast pw
    //   48: putfield ury : Lpw;
    //   51: aload_0
    //   52: bipush #60
    //   54: bipush #60
    //   56: bipush #65
    //   58: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   63: checkcast pw
    //   66: putfield uph : Lpw;
    //   69: aload_0
    //   70: ldc 4.0
    //   72: putfield ce : F
    //   75: aload_0
    //   76: aload_2
    //   77: checkcast wo
    //   80: putfield rvm : Lwo;
    //   83: return
  }
  
  public void vk(mv parammv, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 484
    //   3: ldc ''
    //   5: goto -> 574
    //   8: pop2
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   19: aload #18
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   31: astore #14
    //   33: aload_1
    //   34: aload #14
    //   36: dload #9
    //   38: ldc2_w 4.0
    //   41: dadd
    //   42: iload #12
    //   44: iconst_3
    //   45: iadd
    //   46: i2d
    //   47: aload_0
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   58: pop2
    //   59: return
    //   60: swap
    //   61: ldc -172002380
    //   63: ldc 628148554
    //   65: iushr
    //   66: ldc 4026330
    //   68: ixor
    //   69: dup2
    //   70: if_icmpge -> 8
    //   73: pop
    //   74: dup2
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   80: sipush #148
    //   83: isub
    //   84: dup
    //   85: ldc 65520
    //   87: iand
    //   88: iconst_4
    //   89: ishr
    //   90: swap
    //   91: bipush #12
    //   93: ishl
    //   94: ior
    //   95: dup
    //   96: ldc 65504
    //   98: iand
    //   99: iconst_5
    //   100: ishr
    //   101: swap
    //   102: bipush #11
    //   104: ishl
    //   105: ior
    //   106: sipush #164
    //   109: ixor
    //   110: sipush #201
    //   113: iadd
    //   114: i2c
    //   115: dup
    //   116: dup2_x2
    //   117: pop2
    //   118: dup2_x2
    //   119: dup2_x1
    //   120: pop2
    //   121: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   126: pop
    //   127: ldc 876651329
    //   129: ldc -177866040
    //   131: ior
    //   132: iconst_0
    //   133: ior
    //   134: ldc 33685511
    //   136: iand
    //   137: iadd
    //   138: swap
    //   139: goto -> 60
    //   142: pop2
    //   143: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   158: astore #8
    //   160: iload #5
    //   162: i2d
    //   163: aload_1
    //   164: aload #8
    //   166: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   171: dadd
    //   172: ldc2_w 5.0
    //   175: dadd
    //   176: dstore #9
    //   178: aload_0
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   184: i2d
    //   185: dload #9
    //   187: dsub
    //   188: aload_0
    //   189: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   194: i2d
    //   195: dadd
    //   196: ldc2_w 5.0
    //   199: dsub
    //   200: d2i
    //   201: istore #11
    //   203: iload #6
    //   205: iconst_2
    //   206: isub
    //   207: istore #12
    //   209: bipush #18
    //   211: istore #13
    //   213: aload_1
    //   214: aload_0
    //   215: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   220: dload #9
    //   222: iload #12
    //   224: i2d
    //   225: dload #9
    //   227: iload #11
    //   229: i2d
    //   230: dadd
    //   231: iload #12
    //   233: iload #13
    //   235: iadd
    //   236: i2d
    //   237: ldc2_w 4.0
    //   240: ldc2_w 4.0
    //   243: ldc2_w 4.0
    //   246: ldc2_w 4.0
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   254: aload_1
    //   255: aload_0
    //   256: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   261: dload #9
    //   263: dconst_1
    //   264: dadd
    //   265: iload #12
    //   267: iconst_1
    //   268: iadd
    //   269: i2d
    //   270: dload #9
    //   272: iload #11
    //   274: i2d
    //   275: dadd
    //   276: dconst_1
    //   277: dsub
    //   278: iload #12
    //   280: iload #13
    //   282: iadd
    //   283: iconst_1
    //   284: isub
    //   285: i2d
    //   286: ldc2_w 3.5
    //   289: ldc2_w 3.5
    //   292: ldc2_w 3.5
    //   295: ldc2_w 3.5
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   303: aload_0
    //   304: <illegal opcode> JNT : (Ljava/lang/Object;)Lwo;
    //   309: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   314: aload_0
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;)Lwo;
    //   320: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   325: iconst_1
    //   326: if_icmpeq -> 3
    //   329: ldc 's'
    //   331: goto -> 574
    //   334: aload_0
    //   335: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   340: iconst_5
    //   341: iadd
    //   342: istore #5
    //   344: aload_0
    //   345: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   350: aload_0
    //   351: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   356: iadd
    //   357: aload_0
    //   358: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   363: iadd
    //   364: bipush #9
    //   366: iadd
    //   367: istore #6
    //   369: aload_0
    //   370: <illegal opcode> JNT : (Ljava/lang/Object;)Lwo;
    //   375: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   380: astore #15
    //   382: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   387: checkcast java/lang/StringBuilder
    //   390: aload #15
    //   392: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   397: ldc ':'
    //   399: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   404: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   409: astore #7
    //   411: aload_1
    //   412: aload #7
    //   414: iload #5
    //   416: i2d
    //   417: iload #6
    //   419: i2d
    //   420: <illegal opcode> JNT : ()Lpw;
    //   425: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   430: pop2
    //   431: aload_0
    //   432: <illegal opcode> JNT : (Ljava/lang/Object;)Lwo;
    //   437: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   442: astore #16
    //   444: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   449: checkcast java/lang/StringBuilder
    //   452: aload #16
    //   454: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   459: ldc_w 264021951
    //   462: dup
    //   463: ixor
    //   464: iconst_0
    //   465: ior
    //   466: ldc_w 1921232299
    //   469: iand
    //   470: ldc_w '胻Ė'
    //   473: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   478: checkcast java/lang/StringBuilder
    //   481: goto -> 487
    //   484: goto -> 334
    //   487: swap
    //   488: ldc_w 861354046
    //   491: ldc_w 250527487
    //   494: iand
    //   495: ldc_w 38156348
    //   498: ixor
    //   499: dup2
    //   500: if_icmpge -> 142
    //   503: pop
    //   504: dup2
    //   505: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   510: sipush #217
    //   513: isub
    //   514: dup
    //   515: ldc_w 65535
    //   518: iand
    //   519: iconst_0
    //   520: ishr
    //   521: swap
    //   522: bipush #16
    //   524: ishl
    //   525: ior
    //   526: dup
    //   527: ldc_w 49152
    //   530: iand
    //   531: bipush #14
    //   533: ishr
    //   534: swap
    //   535: iconst_2
    //   536: ishl
    //   537: ior
    //   538: bipush #70
    //   540: ixor
    //   541: sipush #146
    //   544: isub
    //   545: i2c
    //   546: dup
    //   547: dup2_x2
    //   548: pop2
    //   549: dup2_x2
    //   550: dup2_x1
    //   551: pop2
    //   552: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   557: pop
    //   558: ldc_w 1682424221
    //   561: ldc_w 107600108
    //   564: iushr
    //   565: ldc_w 410749
    //   568: ixor
    //   569: iadd
    //   570: swap
    //   571: goto -> 487
    //   574: astore #18
    //   576: istore #17
    //   578: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   583: checkcast java/lang/StringBuilder
    //   586: iload #17
    //   588: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   593: ldc_w -1744861785
    //   596: ldc_w 1033181961
    //   599: ixor
    //   600: iconst_0
    //   601: ior
    //   602: ldc_w 1351680000
    //   605: iand
    //   606: ldc_w 'ʒ窒纒Გڒ'
    //   609: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   614: checkcast java/lang/StringBuilder
    //   617: goto -> 60
  }
  
  public void yr(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 15
    //   6: aload_0
    //   7: aload_1
    //   8: iload_2
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   14: return
    //   15: aload_0
    //   16: aload_1
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   22: aload_1
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;DD)Z
    //   33: ifeq -> 6
    //   36: aload_1
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   42: ifne -> 6
    //   45: aload_0
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   51: aload_0
    //   52: aload_0
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;)Lwo;
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   63: checkcast lq
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   71: goto -> 6
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1285
    //   3: iadd
    //   4: goto -> 510
    //   7: ishr
    //   8: swap
    //   9: bipush #9
    //   11: goto -> 952
    //   14: ishr
    //   15: swap
    //   16: iconst_4
    //   17: goto -> 171
    //   20: ldc_w 63672313
    //   23: goto -> 553
    //   26: ior
    //   27: goto -> 283
    //   30: pop
    //   31: goto -> 945
    //   34: bipush #15
    //   36: goto -> 1399
    //   39: iand
    //   40: goto -> 1448
    //   43: ldc_w 65408
    //   46: iand
    //   47: goto -> 874
    //   50: bipush #99
    //   52: goto -> 1200
    //   55: ldc_w -2142665641
    //   58: goto -> 1132
    //   61: dup
    //   62: ifnonnull -> 1106
    //   65: goto -> 1128
    //   68: ldc_w -264389447
    //   71: goto -> 693
    //   74: isub
    //   75: goto -> 1267
    //   78: ldc_w 1713756575
    //   81: goto -> 1426
    //   84: ixor
    //   85: goto -> 1281
    //   88: ldc_w 1127277568
    //   91: goto -> 797
    //   94: i2c
    //   95: goto -> 1316
    //   98: dup
    //   99: goto -> 271
    //   102: i2c
    //   103: goto -> 1204
    //   106: isub
    //   107: goto -> 1185
    //   110: iand
    //   111: goto -> 34
    //   114: swap
    //   115: bipush #12
    //   117: ishl
    //   118: goto -> 707
    //   121: iadd
    //   122: goto -> 935
    //   125: dup2
    //   126: goto -> 435
    //   129: swap
    //   130: dup
    //   131: invokevirtual length : ()I
    //   134: swap
    //   135: dup_x2
    //   136: pop
    //   137: goto -> 787
    //   140: if_icmpge -> 401
    //   143: goto -> 1308
    //   146: bipush #12
    //   148: goto -> 14
    //   151: astore_0
    //   152: new java/lang/invoke/MutableCallSite
    //   155: dup
    //   156: aload_0
    //   157: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   160: areturn
    //   161: ldc_w 1355683853
    //   164: goto -> 459
    //   167: iand
    //   168: goto -> 600
    //   171: ishl
    //   172: goto -> 831
    //   175: aload_2
    //   176: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   179: goto -> 151
    //   182: ldc_w 677702474
    //   185: goto -> 815
    //   188: bipush #19
    //   190: goto -> 228
    //   193: iconst_0
    //   194: goto -> 1453
    //   197: ldc_w 272893953
    //   200: goto -> 1444
    //   203: isub
    //   204: goto -> 1258
    //   207: bipush #17
    //   209: goto -> 1092
    //   212: ldc_w 2133361670
    //   215: goto -> 735
    //   218: iconst_3
    //   219: goto -> 1301
    //   222: ldc_w 2036920037
    //   225: goto -> 731
    //   228: iadd
    //   229: goto -> 94
    //   232: isub
    //   233: goto -> 778
    //   236: ldc_w 1905456252
    //   239: goto -> 353
    //   242: ldc_w 2036920037
    //   245: goto -> 1062
    //   248: ixor
    //   249: goto -> 1241
    //   252: iadd
    //   253: goto -> 1191
    //   256: ishr
    //   257: swap
    //   258: bipush #12
    //   260: goto -> 1320
    //   263: dup
    //   264: goto -> 743
    //   267: iadd
    //   268: goto -> 1017
    //   271: iushr
    //   272: goto -> 1196
    //   275: iconst_3
    //   276: goto -> 973
    //   279: pop
    //   280: goto -> 992
    //   283: bipush #74
    //   285: goto -> 232
    //   288: iand
    //   289: goto -> 963
    //   292: iadd
    //   293: goto -> 88
    //   296: iand
    //   297: goto -> 1324
    //   300: iand
    //   301: goto -> 315
    //   304: dup
    //   305: goto -> 1489
    //   308: dup2
    //   309: invokevirtual charAt : (I)C
    //   312: goto -> 819
    //   315: iconst_0
    //   316: goto -> 1096
    //   319: aload_3
    //   320: iconst_4
    //   321: aaload
    //   322: checkcast java/lang/Integer
    //   325: invokevirtual intValue : ()I
    //   328: istore #10
    //   330: goto -> 1273
    //   333: ldc_w 65535
    //   336: goto -> 300
    //   339: ishl
    //   340: goto -> 921
    //   343: ldc_w 63488
    //   346: goto -> 39
    //   349: i2c
    //   350: goto -> 1405
    //   353: isub
    //   354: goto -> 669
    //   357: sipush #146
    //   360: goto -> 805
    //   363: ldc_w 1683704101
    //   366: goto -> 106
    //   369: ixor
    //   370: goto -> 697
    //   373: pop2
    //   374: invokevirtual toString : ()Ljava/lang/String;
    //   377: iconst_0
    //   378: ldc na
    //   380: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   383: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   386: astore #7
    //   388: iload #4
    //   390: goto -> 20
    //   393: ixor
    //   394: goto -> 1088
    //   397: iadd
    //   398: goto -> 1430
    //   401: pop2
    //   402: invokevirtual toString : ()Ljava/lang/String;
    //   405: astore #5
    //   407: aload_3
    //   408: iconst_2
    //   409: aaload
    //   410: checkcast java/lang/String
    //   413: new java/lang/StringBuilder
    //   416: dup
    //   417: dup2_x1
    //   418: pop2
    //   419: invokespecial <init> : (Ljava/lang/String;)V
    //   422: ldc_w -2115115573
    //   425: goto -> 55
    //   428: sipush #154
    //   431: iadd
    //   432: goto -> 263
    //   435: if_icmpge -> 373
    //   438: goto -> 30
    //   441: iadd
    //   442: goto -> 1298
    //   445: isub
    //   446: goto -> 236
    //   449: ldc_w 785069284
    //   452: goto -> 1288
    //   455: ishl
    //   456: goto -> 1485
    //   459: iadd
    //   460: goto -> 1247
    //   463: ldc_w 1504466181
    //   466: goto -> 121
    //   469: ldc_w 1663563656
    //   472: goto -> 1042
    //   475: bipush #108
    //   477: goto -> 252
    //   480: dup2_x2
    //   481: pop2
    //   482: dup2_x2
    //   483: dup2_x1
    //   484: pop2
    //   485: invokevirtual setCharAt : (IC)V
    //   488: goto -> 279
    //   491: ldc_w -1029242671
    //   494: ior
    //   495: goto -> 248
    //   498: dup
    //   499: goto -> 791
    //   502: iadd
    //   503: goto -> 50
    //   506: isub
    //   507: goto -> 222
    //   510: dup
    //   511: goto -> 590
    //   514: ixor
    //   515: goto -> 739
    //   518: ldc_w 65534
    //   521: goto -> 288
    //   524: ldc_w 1966244413
    //   527: goto -> 1013
    //   530: pop
    //   531: goto -> 580
    //   534: aload_0
    //   535: aload #7
    //   537: aload #6
    //   539: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   542: goto -> 1106
    //   545: isub
    //   546: goto -> 475
    //   549: ishl
    //   550: goto -> 193
    //   553: isub
    //   554: goto -> 463
    //   557: aload_0
    //   558: aload #7
    //   560: aload #5
    //   562: aload #6
    //   564: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   567: goto -> 1106
    //   570: iadd
    //   571: goto -> 188
    //   574: ldc_w 524502376
    //   577: goto -> 661
    //   580: ldc_w -1422427932
    //   583: goto -> 758
    //   586: ixor
    //   587: goto -> 469
    //   590: ldc_w 65528
    //   593: goto -> 907
    //   596: ior
    //   597: goto -> 857
    //   600: bipush #7
    //   602: goto -> 7
    //   605: pop2
    //   606: invokevirtual toString : ()Ljava/lang/String;
    //   609: ldc na
    //   611: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   614: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   617: astore #6
    //   619: aload_3
    //   620: iconst_3
    //   621: aaload
    //   622: checkcast java/lang/String
    //   625: new java/lang/StringBuilder
    //   628: dup
    //   629: dup2_x1
    //   630: pop2
    //   631: invokespecial <init> : (Ljava/lang/String;)V
    //   634: ldc_w 1582099159
    //   637: goto -> 650
    //   640: iadd
    //   641: goto -> 809
    //   644: ldc_w 1099600975
    //   647: goto -> 783
    //   650: ldc_w -823024665
    //   653: goto -> 549
    //   656: swap
    //   657: aastore
    //   658: goto -> 175
    //   661: isub
    //   662: goto -> 161
    //   665: isub
    //   666: goto -> 524
    //   669: ldc_w 1683704101
    //   672: goto -> 665
    //   675: iadd
    //   676: goto -> 1332
    //   679: ior
    //   680: goto -> 1083
    //   683: dup
    //   684: goto -> 518
    //   687: ldc_w 581238193
    //   690: goto -> 292
    //   693: ixor
    //   694: goto -> 129
    //   697: iadd
    //   698: goto -> 1103
    //   701: ishr
    //   702: swap
    //   703: iconst_5
    //   704: goto -> 866
    //   707: ior
    //   708: goto -> 683
    //   711: ior
    //   712: goto -> 1180
    //   715: ior
    //   716: goto -> 1052
    //   719: iconst_3
    //   720: goto -> 545
    //   723: dup
    //   724: goto -> 1036
    //   727: iand
    //   728: goto -> 218
    //   731: ixor
    //   732: goto -> 1216
    //   735: isub
    //   736: goto -> 574
    //   739: dup
    //   740: goto -> 343
    //   743: ldc_w 65408
    //   746: goto -> 167
    //   749: ixor
    //   750: goto -> 1230
    //   753: dup2
    //   754: ior
    //   755: goto -> 862
    //   758: ldc_w -1847296570
    //   761: goto -> 98
    //   764: iconst_1
    //   765: goto -> 1457
    //   768: dup
    //   769: goto -> 902
    //   772: ldc_w 1663563656
    //   775: goto -> 1312
    //   778: bipush #63
    //   780: goto -> 640
    //   783: iand
    //   784: goto -> 1384
    //   787: dup2
    //   788: goto -> 967
    //   791: ldc 65520
    //   793: iand
    //   794: goto -> 1253
    //   797: isub
    //   798: goto -> 842
    //   801: ior
    //   802: goto -> 1077
    //   805: ixor
    //   806: goto -> 1222
    //   809: sipush #228
    //   812: goto -> 884
    //   815: isub
    //   816: goto -> 242
    //   819: dup
    //   820: goto -> 43
    //   823: ishl
    //   824: goto -> 715
    //   827: ior
    //   828: goto -> 723
    //   831: ior
    //   832: goto -> 768
    //   835: dup2
    //   836: invokevirtual charAt : (I)C
    //   839: goto -> 428
    //   842: ldc_w 883759541
    //   845: goto -> 675
    //   848: ishl
    //   849: goto -> 1226
    //   852: bipush #9
    //   854: goto -> 3
    //   857: bipush #64
    //   859: goto -> 514
    //   862: imul
    //   863: goto -> 801
    //   866: ishl
    //   867: goto -> 711
    //   870: iadd
    //   871: goto -> 687
    //   874: bipush #7
    //   876: ishr
    //   877: goto -> 1415
    //   880: iadd
    //   881: goto -> 349
    //   884: isub
    //   885: goto -> 852
    //   888: ixor
    //   889: goto -> 719
    //   892: ldc_w 554614294
    //   895: goto -> 1263
    //   898: pop
    //   899: goto -> 1292
    //   902: ldc 65520
    //   904: goto -> 296
    //   907: iand
    //   908: goto -> 275
    //   911: ixor
    //   912: goto -> 212
    //   915: ldc_w 4299086
    //   918: goto -> 491
    //   921: ior
    //   922: goto -> 925
    //   925: sipush #211
    //   928: goto -> 1440
    //   931: pop
    //   932: goto -> 308
    //   935: ldc_w 532092133
    //   938: goto -> 911
    //   941: ixor
    //   942: goto -> 656
    //   945: dup2
    //   946: invokevirtual charAt : (I)C
    //   949: goto -> 498
    //   952: ishl
    //   953: goto -> 827
    //   956: ishr
    //   957: swap
    //   958: bipush #15
    //   960: goto -> 339
    //   963: iconst_1
    //   964: goto -> 956
    //   967: if_icmpge -> 605
    //   970: goto -> 931
    //   973: ishr
    //   974: swap
    //   975: bipush #13
    //   977: goto -> 823
    //   980: sipush #179
    //   983: goto -> 888
    //   986: ldc_w 1528166039
    //   989: goto -> 941
    //   992: ldc_w 769117501
    //   995: goto -> 78
    //   998: new java/lang/UnsupportedOperationException
    //   1001: dup
    //   1002: ldc_w 'Unsupported handle type!'
    //   1005: invokespecial <init> : (Ljava/lang/String;)V
    //   1008: athrow
    //   1009: ishr
    //   1010: goto -> 68
    //   1013: iadd
    //   1014: goto -> 986
    //   1017: sipush #240
    //   1020: goto -> 203
    //   1023: aload_0
    //   1024: aload #7
    //   1026: aload #5
    //   1028: aload #6
    //   1030: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1033: goto -> 1106
    //   1036: ldc_w 65528
    //   1039: goto -> 727
    //   1042: ixor
    //   1043: goto -> 182
    //   1046: ldc_w 785069284
    //   1049: goto -> 586
    //   1052: dup
    //   1053: goto -> 333
    //   1056: ldc_w 32768
    //   1059: goto -> 110
    //   1062: ixor
    //   1063: goto -> 1116
    //   1066: dup2_x2
    //   1067: pop2
    //   1068: dup2_x2
    //   1069: dup2_x1
    //   1070: pop2
    //   1071: invokevirtual setCharAt : (IC)V
    //   1074: goto -> 530
    //   1077: ldc_w -352846338
    //   1080: goto -> 84
    //   1083: bipush #23
    //   1085: goto -> 267
    //   1088: aaload
    //   1089: goto -> 61
    //   1092: isub
    //   1093: goto -> 304
    //   1096: ishr
    //   1097: swap
    //   1098: bipush #16
    //   1100: goto -> 1328
    //   1103: goto -> 1384
    //   1106: dup
    //   1107: getstatic na.gdy : [Ljava/lang/invoke/MethodHandle;
    //   1110: swap
    //   1111: iload #10
    //   1113: goto -> 892
    //   1116: ldc_w 567479
    //   1119: goto -> 74
    //   1122: ldc_w 554614294
    //   1125: goto -> 1422
    //   1128: pop
    //   1129: goto -> 1138
    //   1132: dup2
    //   1133: ishr
    //   1134: iand
    //   1135: goto -> 1009
    //   1138: aload_3
    //   1139: iconst_0
    //   1140: aaload
    //   1141: checkcast java/lang/Integer
    //   1144: invokevirtual intValue : ()I
    //   1147: istore #4
    //   1149: aload_3
    //   1150: iconst_1
    //   1151: aaload
    //   1152: checkcast java/lang/String
    //   1155: new java/lang/StringBuilder
    //   1158: dup
    //   1159: dup2_x1
    //   1160: pop2
    //   1161: invokespecial <init> : (Ljava/lang/String;)V
    //   1164: ldc_w -1034395661
    //   1167: goto -> 915
    //   1170: ldc_w 677702474
    //   1173: goto -> 506
    //   1176: dup2
    //   1177: goto -> 140
    //   1180: bipush #15
    //   1182: goto -> 880
    //   1185: ldc_w 1966244413
    //   1188: goto -> 397
    //   1191: bipush #22
    //   1193: goto -> 502
    //   1196: isub
    //   1197: goto -> 1476
    //   1200: iadd
    //   1201: goto -> 357
    //   1204: dup
    //   1205: dup2_x2
    //   1206: pop2
    //   1207: dup2_x2
    //   1208: dup2_x1
    //   1209: pop2
    //   1210: invokevirtual setCharAt : (IC)V
    //   1213: goto -> 898
    //   1216: ldc_w 567479
    //   1219: goto -> 445
    //   1222: dup
    //   1223: goto -> 1056
    //   1226: ior
    //   1227: goto -> 102
    //   1230: swap
    //   1231: dup
    //   1232: invokevirtual length : ()I
    //   1235: swap
    //   1236: dup_x2
    //   1237: pop
    //   1238: goto -> 1176
    //   1241: ldc_w 12568108
    //   1244: goto -> 749
    //   1247: ldc_w 587076066
    //   1250: goto -> 870
    //   1253: iconst_4
    //   1254: ishr
    //   1255: goto -> 114
    //   1258: bipush #96
    //   1260: goto -> 570
    //   1263: ixor
    //   1264: goto -> 449
    //   1267: ldc_w 1905456252
    //   1270: goto -> 1395
    //   1273: getstatic na.gdy : [Ljava/lang/invoke/MethodHandle;
    //   1276: iload #10
    //   1278: goto -> 1122
    //   1281: iadd
    //   1282: goto -> 1482
    //   1285: goto -> 319
    //   1288: ixor
    //   1289: goto -> 772
    //   1292: ldc_w -2131532290
    //   1295: goto -> 1409
    //   1298: goto -> 129
    //   1301: ishr
    //   1302: swap
    //   1303: bipush #13
    //   1305: goto -> 455
    //   1308: pop
    //   1309: goto -> 835
    //   1312: ixor
    //   1313: goto -> 1170
    //   1316: dup
    //   1317: goto -> 1066
    //   1320: ishl
    //   1321: goto -> 679
    //   1324: iconst_4
    //   1325: goto -> 256
    //   1328: ishl
    //   1329: goto -> 596
    //   1332: lookupswitch default -> 998, 512838200 -> 534, 1109629834 -> 557, 1635176540 -> 1023, 2010882439 -> 1461, 2103150331 -> 1023
    //   1384: swap
    //   1385: dup
    //   1386: invokevirtual length : ()I
    //   1389: swap
    //   1390: dup_x2
    //   1391: pop
    //   1392: goto -> 125
    //   1395: isub
    //   1396: goto -> 363
    //   1399: ishr
    //   1400: swap
    //   1401: iconst_1
    //   1402: goto -> 848
    //   1405: dup
    //   1406: goto -> 480
    //   1409: ldc_w -1563525757
    //   1412: goto -> 753
    //   1415: swap
    //   1416: bipush #9
    //   1418: ishl
    //   1419: goto -> 26
    //   1422: ixor
    //   1423: goto -> 1046
    //   1426: isub
    //   1427: goto -> 764
    //   1430: ldc_w 1528166039
    //   1433: goto -> 393
    //   1436: iand
    //   1437: goto -> 146
    //   1440: ixor
    //   1441: goto -> 207
    //   1444: iand
    //   1445: goto -> 441
    //   1448: bipush #11
    //   1450: goto -> 701
    //   1453: ior
    //   1454: goto -> 644
    //   1457: ior
    //   1458: goto -> 197
    //   1461: aload_0
    //   1462: aload #7
    //   1464: aload #5
    //   1466: aload #6
    //   1468: ldc na
    //   1470: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1473: goto -> 1106
    //   1476: ldc_w -1460672788
    //   1479: goto -> 369
    //   1482: goto -> 1230
    //   1485: ior
    //   1486: goto -> 980
    //   1489: ldc_w 61440
    //   1492: goto -> 1436
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 44
    //   3: ldc_w 309690175
    //   6: goto -> 546
    //   9: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   12: goto -> 374
    //   15: ldc_w 54449228
    //   18: goto -> 809
    //   21: i2c
    //   22: goto -> 1361
    //   25: sipush #239
    //   28: iadd
    //   29: goto -> 155
    //   32: if_icmpge -> 437
    //   35: goto -> 572
    //   38: ldc_w 889720836
    //   41: goto -> 222
    //   44: goto -> 122
    //   47: ldc_w -517163338
    //   50: goto -> 912
    //   53: sipush #187
    //   56: iadd
    //   57: goto -> 1330
    //   60: dup
    //   61: ldc 65520
    //   63: goto -> 526
    //   66: bipush #11
    //   68: goto -> 1269
    //   71: swap
    //   72: dup
    //   73: invokevirtual length : ()I
    //   76: swap
    //   77: dup_x2
    //   78: pop
    //   79: goto -> 1123
    //   82: ldc_w 1958320774
    //   85: goto -> 301
    //   88: swap
    //   89: iconst_3
    //   90: ishl
    //   91: ior
    //   92: goto -> 111
    //   95: iconst_1
    //   96: ior
    //   97: goto -> 1222
    //   100: pop
    //   101: goto -> 665
    //   104: ishr
    //   105: swap
    //   106: bipush #6
    //   108: goto -> 1229
    //   111: dup
    //   112: ldc_w 65535
    //   115: goto -> 1000
    //   118: isub
    //   119: goto -> 149
    //   122: iconst_0
    //   123: istore #11
    //   125: aload_3
    //   126: iconst_4
    //   127: aaload
    //   128: checkcast java/lang/Integer
    //   131: invokevirtual intValue : ()I
    //   134: istore #10
    //   136: goto -> 992
    //   139: ldc_w 561415067
    //   142: goto -> 404
    //   145: pop
    //   146: goto -> 899
    //   149: ldc_w 1782212062
    //   152: goto -> 408
    //   155: dup
    //   156: ldc_w 65528
    //   159: goto -> 690
    //   162: ldc_w -509549576
    //   165: goto -> 47
    //   168: bipush #33
    //   170: goto -> 226
    //   173: iconst_0
    //   174: goto -> 400
    //   177: iconst_5
    //   178: goto -> 826
    //   181: iadd
    //   182: goto -> 1239
    //   185: dup
    //   186: dup2_x2
    //   187: pop2
    //   188: dup2_x2
    //   189: dup2_x1
    //   190: pop2
    //   191: invokevirtual setCharAt : (IC)V
    //   194: goto -> 755
    //   197: iand
    //   198: goto -> 66
    //   201: iconst_3
    //   202: isub
    //   203: goto -> 25
    //   206: swap
    //   207: dup
    //   208: invokevirtual length : ()I
    //   211: swap
    //   212: dup_x2
    //   213: pop
    //   214: goto -> 988
    //   217: bipush #-121
    //   219: goto -> 1171
    //   222: isub
    //   223: goto -> 1314
    //   226: isub
    //   227: goto -> 1365
    //   230: dup
    //   231: dup2_x2
    //   232: pop2
    //   233: dup2_x2
    //   234: dup2_x1
    //   235: pop2
    //   236: invokevirtual setCharAt : (IC)V
    //   239: goto -> 522
    //   242: ishl
    //   243: ior
    //   244: goto -> 305
    //   247: i2c
    //   248: goto -> 230
    //   251: dup
    //   252: goto -> 1165
    //   255: ixor
    //   256: goto -> 284
    //   259: ixor
    //   260: goto -> 206
    //   263: ldc_w 561415067
    //   266: goto -> 255
    //   269: goto -> 71
    //   272: isub
    //   273: goto -> 15
    //   276: iadd
    //   277: goto -> 173
    //   280: ixor
    //   281: goto -> 1036
    //   284: ldc_w 889720836
    //   287: goto -> 1414
    //   290: iand
    //   291: bipush #16
    //   293: goto -> 1216
    //   296: swap
    //   297: aastore
    //   298: goto -> 626
    //   301: ixor
    //   302: goto -> 781
    //   305: dup
    //   306: ldc_w 65535
    //   309: goto -> 360
    //   312: iand
    //   313: bipush #7
    //   315: goto -> 1102
    //   318: dup
    //   319: ldc 65504
    //   321: goto -> 681
    //   324: isub
    //   325: goto -> 390
    //   328: dup
    //   329: ifnonnull -> 374
    //   332: goto -> 542
    //   335: dup2
    //   336: invokevirtual charAt : (I)C
    //   339: goto -> 819
    //   342: ldc_w 81687543
    //   345: goto -> 705
    //   348: ldc_w 1403945606
    //   351: goto -> 1343
    //   354: iand
    //   355: bipush #9
    //   357: goto -> 1053
    //   360: iand
    //   361: iconst_0
    //   362: goto -> 1141
    //   365: isub
    //   366: goto -> 643
    //   369: dup
    //   370: iconst_0
    //   371: goto -> 290
    //   374: iload #11
    //   376: ifeq -> 719
    //   379: goto -> 1286
    //   382: iadd
    //   383: goto -> 251
    //   386: dup
    //   387: goto -> 1009
    //   390: dup
    //   391: goto -> 675
    //   394: ishr
    //   395: swap
    //   396: iconst_3
    //   397: goto -> 776
    //   400: ior
    //   401: goto -> 1016
    //   404: ixor
    //   405: goto -> 38
    //   408: iadd
    //   409: goto -> 1351
    //   412: iadd
    //   413: goto -> 3
    //   416: iadd
    //   417: goto -> 582
    //   420: dup2_x2
    //   421: pop2
    //   422: dup2_x2
    //   423: dup2_x1
    //   424: pop2
    //   425: invokevirtual setCharAt : (IC)V
    //   428: goto -> 100
    //   431: bipush #43
    //   433: isub
    //   434: goto -> 1289
    //   437: pop2
    //   438: invokevirtual toString : ()Ljava/lang/String;
    //   441: astore #5
    //   443: aload_3
    //   444: iconst_2
    //   445: aaload
    //   446: checkcast java/lang/String
    //   449: new java/lang/StringBuilder
    //   452: dup
    //   453: dup2_x1
    //   454: pop2
    //   455: invokespecial <init> : (Ljava/lang/String;)V
    //   458: ldc_w -1263736872
    //   461: goto -> 1280
    //   464: iand
    //   465: goto -> 1357
    //   468: ior
    //   469: goto -> 637
    //   472: ldc_w 842539826
    //   475: goto -> 272
    //   478: ixor
    //   479: goto -> 263
    //   482: ishl
    //   483: ior
    //   484: goto -> 531
    //   487: pop2
    //   488: invokevirtual toString : ()Ljava/lang/String;
    //   491: ldc na
    //   493: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   496: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   499: invokevirtual returnType : ()Ljava/lang/Class;
    //   502: astore #7
    //   504: aload_0
    //   505: aload #6
    //   507: aload #5
    //   509: aload #7
    //   511: iload #4
    //   513: goto -> 1064
    //   516: ldc_w 109124684
    //   519: goto -> 365
    //   522: pop
    //   523: goto -> 162
    //   526: iand
    //   527: iconst_4
    //   528: goto -> 1246
    //   531: dup
    //   532: ldc_w 65472
    //   535: goto -> 936
    //   538: isub
    //   539: goto -> 342
    //   542: pop
    //   543: goto -> 1376
    //   546: iadd
    //   547: goto -> 946
    //   550: ishl
    //   551: ior
    //   552: goto -> 201
    //   555: ldc_w 1289853939
    //   558: goto -> 1410
    //   561: ishr
    //   562: swap
    //   563: bipush #12
    //   565: goto -> 618
    //   568: iconst_0
    //   569: goto -> 259
    //   572: pop
    //   573: goto -> 1379
    //   576: ldc_w 1704996643
    //   579: goto -> 1060
    //   582: ldc_w 616387720
    //   585: goto -> 1397
    //   588: if_icmpge -> 487
    //   591: goto -> 145
    //   594: iand
    //   595: bipush #13
    //   597: goto -> 394
    //   600: bipush #10
    //   602: goto -> 104
    //   605: ishr
    //   606: swap
    //   607: bipush #16
    //   609: goto -> 1275
    //   612: ldc_w 632539871
    //   615: goto -> 1318
    //   618: ishl
    //   619: goto -> 468
    //   622: dup2
    //   623: goto -> 729
    //   626: aload_2
    //   627: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   630: goto -> 709
    //   633: iadd
    //   634: goto -> 1096
    //   637: sipush #236
    //   640: goto -> 324
    //   643: ldc_w 1120849193
    //   646: goto -> 538
    //   649: i2c
    //   650: goto -> 185
    //   653: bipush #74
    //   655: isub
    //   656: goto -> 1089
    //   659: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   662: goto -> 374
    //   665: ldc_w -807601448
    //   668: goto -> 1022
    //   671: ixor
    //   672: goto -> 168
    //   675: ldc_w 64512
    //   678: goto -> 1265
    //   681: iand
    //   682: iconst_5
    //   683: goto -> 1029
    //   686: ixor
    //   687: goto -> 139
    //   690: iand
    //   691: iconst_3
    //   692: goto -> 1369
    //   695: sipush #237
    //   698: goto -> 671
    //   701: iadd
    //   702: goto -> 927
    //   705: iadd
    //   706: goto -> 1109
    //   709: astore_0
    //   710: new java/lang/invoke/MutableCallSite
    //   713: dup
    //   714: aload_0
    //   715: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   718: areturn
    //   719: dup
    //   720: getstatic na.gdy : [Ljava/lang/invoke/MethodHandle;
    //   723: swap
    //   724: iload #10
    //   726: goto -> 759
    //   729: if_icmpge -> 1175
    //   732: goto -> 1075
    //   735: ishl
    //   736: ior
    //   737: goto -> 60
    //   740: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   743: goto -> 374
    //   746: ishl
    //   747: ior
    //   748: goto -> 369
    //   751: ishl
    //   752: goto -> 1347
    //   755: pop
    //   756: goto -> 1083
    //   759: ldc_w 1704996643
    //   762: goto -> 416
    //   765: ixor
    //   766: goto -> 82
    //   769: ldc_w 1140850705
    //   772: iand
    //   773: goto -> 1322
    //   776: ishl
    //   777: ior
    //   778: goto -> 649
    //   781: ldc_w 1146826395
    //   784: goto -> 633
    //   787: bipush #65
    //   789: goto -> 1401
    //   792: isub
    //   793: goto -> 348
    //   796: ldc_w 842539826
    //   799: goto -> 942
    //   802: ldc_w 1549645481
    //   805: ixor
    //   806: goto -> 95
    //   809: isub
    //   810: goto -> 1259
    //   813: ldc_w 1288033490
    //   816: goto -> 841
    //   819: sipush #240
    //   822: ixor
    //   823: goto -> 177
    //   826: iadd
    //   827: goto -> 845
    //   830: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   833: goto -> 374
    //   836: ishl
    //   837: ior
    //   838: goto -> 53
    //   841: isub
    //   842: goto -> 887
    //   845: bipush #25
    //   847: goto -> 382
    //   850: ldc 65520
    //   852: goto -> 464
    //   855: aload_3
    //   856: iconst_0
    //   857: aaload
    //   858: checkcast java/lang/Integer
    //   861: invokevirtual intValue : ()I
    //   864: istore #4
    //   866: aload_3
    //   867: iconst_1
    //   868: aaload
    //   869: checkcast java/lang/String
    //   872: new java/lang/StringBuilder
    //   875: dup
    //   876: dup2_x1
    //   877: pop2
    //   878: invokespecial <init> : (Ljava/lang/String;)V
    //   881: ldc_w 457115110
    //   884: goto -> 1253
    //   887: ldc_w 1403945606
    //   890: goto -> 280
    //   893: ldc_w 54449228
    //   896: goto -> 118
    //   899: dup2
    //   900: invokevirtual charAt : (I)C
    //   903: goto -> 431
    //   906: nop
    //   907: nop
    //   908: nop
    //   909: nop
    //   910: nop
    //   911: athrow
    //   912: ishr
    //   913: goto -> 217
    //   916: new java/lang/UnsupportedOperationException
    //   919: dup
    //   920: ldc_w 'Unsupported handle type!'
    //   923: invokespecial <init> : (Ljava/lang/String;)V
    //   926: athrow
    //   927: goto -> 206
    //   930: ldc_w 616387720
    //   933: goto -> 1326
    //   936: iand
    //   937: bipush #6
    //   939: goto -> 1296
    //   942: isub
    //   943: goto -> 893
    //   946: lookupswitch default -> 916, 182359387 -> 659, 253716144 -> 740, 286290684 -> 9, 1244699201 -> 830
    //   988: dup2
    //   989: goto -> 588
    //   992: getstatic na.gdy : [Ljava/lang/invoke/MethodHandle;
    //   995: iload #10
    //   997: goto -> 576
    //   1000: iand
    //   1001: iconst_0
    //   1002: goto -> 605
    //   1005: iand
    //   1006: goto -> 1386
    //   1009: ldc_w 57344
    //   1012: iand
    //   1013: goto -> 1233
    //   1016: ldc_w 818487444
    //   1019: goto -> 1115
    //   1022: ldc_w 1429876658
    //   1025: ixor
    //   1026: goto -> 1070
    //   1029: ishr
    //   1030: swap
    //   1031: bipush #11
    //   1033: goto -> 836
    //   1036: ldc_w 1831995327
    //   1039: goto -> 478
    //   1042: isub
    //   1043: goto -> 555
    //   1046: sipush #216
    //   1049: ixor
    //   1050: goto -> 1154
    //   1053: ishr
    //   1054: swap
    //   1055: bipush #7
    //   1057: goto -> 550
    //   1060: iadd
    //   1061: goto -> 930
    //   1064: ldc_w 2084575685
    //   1067: goto -> 1042
    //   1070: iconst_1
    //   1071: ior
    //   1072: goto -> 769
    //   1075: pop
    //   1076: goto -> 335
    //   1079: ior
    //   1080: goto -> 247
    //   1083: ldc_w -801042119
    //   1086: goto -> 802
    //   1089: sipush #205
    //   1092: iadd
    //   1093: goto -> 1046
    //   1096: ldc_w 213434689
    //   1099: goto -> 412
    //   1102: ishr
    //   1103: swap
    //   1104: bipush #9
    //   1106: goto -> 242
    //   1109: ldc_w 2111758445
    //   1112: goto -> 765
    //   1115: iand
    //   1116: goto -> 71
    //   1119: iadd
    //   1120: goto -> 813
    //   1123: dup2
    //   1124: goto -> 32
    //   1127: ldc_w 912848448
    //   1130: iushr
    //   1131: goto -> 1310
    //   1134: sipush #245
    //   1137: ixor
    //   1138: goto -> 653
    //   1141: ishr
    //   1142: swap
    //   1143: bipush #16
    //   1145: goto -> 482
    //   1148: ldc_w 926518273
    //   1151: goto -> 1005
    //   1154: sipush #167
    //   1157: iadd
    //   1158: goto -> 21
    //   1161: iconst_0
    //   1162: goto -> 1242
    //   1165: ldc_w 63488
    //   1168: goto -> 197
    //   1171: ixor
    //   1172: goto -> 181
    //   1175: pop2
    //   1176: invokevirtual toString : ()Ljava/lang/String;
    //   1179: iconst_0
    //   1180: ldc na
    //   1182: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1185: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1188: astore #6
    //   1190: aload_3
    //   1191: iconst_3
    //   1192: aaload
    //   1193: checkcast java/lang/String
    //   1196: new java/lang/StringBuilder
    //   1199: dup
    //   1200: dup2_x1
    //   1201: pop2
    //   1202: invokespecial <init> : (Ljava/lang/String;)V
    //   1205: ldc_w -1574985900
    //   1208: goto -> 612
    //   1211: ishl
    //   1212: ior
    //   1213: goto -> 318
    //   1216: ishr
    //   1217: swap
    //   1218: iconst_0
    //   1219: goto -> 1211
    //   1222: ldc_w 562235463
    //   1225: iand
    //   1226: goto -> 701
    //   1229: ishl
    //   1230: goto -> 1079
    //   1233: bipush #13
    //   1235: ishr
    //   1236: goto -> 88
    //   1239: goto -> 1386
    //   1242: ior
    //   1243: goto -> 1148
    //   1246: ishr
    //   1247: swap
    //   1248: bipush #12
    //   1250: goto -> 746
    //   1253: ldc_w 1944571266
    //   1256: goto -> 276
    //   1259: ldc_w 1782212062
    //   1262: goto -> 1119
    //   1265: iand
    //   1266: goto -> 600
    //   1269: ishr
    //   1270: swap
    //   1271: iconst_5
    //   1272: goto -> 751
    //   1275: ishl
    //   1276: ior
    //   1277: goto -> 1303
    //   1280: ldc_w -2121834227
    //   1283: goto -> 1127
    //   1286: goto -> 626
    //   1289: dup
    //   1290: ldc_w 65024
    //   1293: goto -> 354
    //   1296: ishr
    //   1297: swap
    //   1298: bipush #10
    //   1300: goto -> 1405
    //   1303: dup
    //   1304: ldc_w 65408
    //   1307: goto -> 312
    //   1310: iand
    //   1311: goto -> 1161
    //   1314: aaload
    //   1315: goto -> 328
    //   1318: ishl
    //   1319: goto -> 568
    //   1322: iadd
    //   1323: goto -> 269
    //   1326: isub
    //   1327: goto -> 796
    //   1330: dup
    //   1331: ldc_w 57344
    //   1334: goto -> 594
    //   1337: ldc_w 1831995327
    //   1340: goto -> 686
    //   1343: ixor
    //   1344: goto -> 1337
    //   1347: ior
    //   1348: goto -> 787
    //   1351: ldc_w 1288033490
    //   1354: goto -> 792
    //   1357: iconst_4
    //   1358: goto -> 561
    //   1361: dup
    //   1362: goto -> 420
    //   1365: dup
    //   1366: goto -> 850
    //   1369: ishr
    //   1370: swap
    //   1371: bipush #13
    //   1373: goto -> 735
    //   1376: goto -> 855
    //   1379: dup2
    //   1380: invokevirtual charAt : (I)C
    //   1383: goto -> 386
    //   1386: swap
    //   1387: dup
    //   1388: invokevirtual length : ()I
    //   1391: swap
    //   1392: dup_x2
    //   1393: pop
    //   1394: goto -> 622
    //   1397: isub
    //   1398: goto -> 472
    //   1401: iadd
    //   1402: goto -> 695
    //   1405: ishl
    //   1406: ior
    //   1407: goto -> 1134
    //   1410: isub
    //   1411: goto -> 516
    //   1414: isub
    //   1415: goto -> 296
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\na.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */