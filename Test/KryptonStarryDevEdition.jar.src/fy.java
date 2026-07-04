import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11909;

public class fy extends wj {
  public em zcpg;
  
  public pw psx;
  
  public pw zir;
  
  public pw gf;
  
  public float ce = 4.0F;
  
  public static final MethodHandle[] zzm = new MethodHandle[1274908308 << -1929442452 ^ 0xD8E94037];
  
  public fy(mb parammb, qee paramqee, int paramInt) {
    // Byte code:
    //   0: goto -> 82
    //   3: aload_0
    //   4: aload_1
    //   5: aload_2
    //   6: iload_3
    //   7: invokespecial <init> : (Lmb;Lqee;I)V
    //   10: aload_0
    //   11: bipush #100
    //   13: sipush #255
    //   16: bipush #100
    //   18: bipush #30
    //   20: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   25: checkcast pw
    //   28: putfield psx : Lpw;
    //   31: aload_0
    //   32: bipush #30
    //   34: bipush #30
    //   36: bipush #35
    //   38: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   43: checkcast pw
    //   46: putfield zir : Lpw;
    //   49: aload_0
    //   50: bipush #60
    //   52: bipush #60
    //   54: bipush #65
    //   56: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   61: checkcast pw
    //   64: putfield gf : Lpw;
    //   67: aload_0
    //   68: ldc 4.0
    //   70: putfield ce : F
    //   73: aload_0
    //   74: aload_2
    //   75: checkcast em
    //   78: putfield zcpg : Lem;
    //   81: return
    //   82: goto -> 3
  }
  
  public void vk(mv parammv, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 234
    //   3: astore #16
    //   5: aload_1
    //   6: aload #15
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   13: dstore #17
    //   15: aload_1
    //   16: aload #15
    //   18: dload #9
    //   20: iload #11
    //   22: iconst_2
    //   23: idiv
    //   24: i2d
    //   25: dadd
    //   26: dload #17
    //   28: ldc2_w 2.0
    //   31: ddiv
    //   32: dsub
    //   33: iload #13
    //   35: iconst_4
    //   36: iadd
    //   37: i2d
    //   38: aload #16
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   45: pop2
    //   46: return
    //   47: pop2
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   63: astore #15
    //   65: iload #14
    //   67: ifle -> 237
    //   70: aload_0
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   76: goto -> 3
    //   79: swap
    //   80: ldc 1982234875
    //   82: ldc -89388001
    //   84: iand
    //   85: iconst_2
    //   86: ior
    //   87: ldc -1996378810
    //   89: iand
    //   90: dup2
    //   91: if_icmpge -> 260
    //   94: pop
    //   95: dup2
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   101: bipush #16
    //   103: iadd
    //   104: bipush #109
    //   106: isub
    //   107: bipush #32
    //   109: ixor
    //   110: dup
    //   111: ldc 65024
    //   113: iand
    //   114: bipush #9
    //   116: ishr
    //   117: swap
    //   118: bipush #7
    //   120: ishl
    //   121: ior
    //   122: bipush #74
    //   124: iadd
    //   125: i2c
    //   126: dup
    //   127: dup2_x2
    //   128: pop2
    //   129: dup2_x2
    //   130: dup2_x1
    //   131: pop2
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   137: pop
    //   138: ldc -861811832
    //   140: ldc -123316117
    //   142: isub
    //   143: ldc -738495716
    //   145: ixor
    //   146: iadd
    //   147: swap
    //   148: goto -> 79
    //   151: swap
    //   152: ldc 1312892278
    //   154: ldc -1897697107
    //   156: ishr
    //   157: iconst_4
    //   158: ior
    //   159: ldc -510063244
    //   161: iand
    //   162: dup2
    //   163: if_icmpge -> 47
    //   166: pop
    //   167: dup2
    //   168: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   173: bipush #51
    //   175: iadd
    //   176: bipush #46
    //   178: isub
    //   179: sipush #205
    //   182: isub
    //   183: dup
    //   184: ldc 65472
    //   186: iand
    //   187: bipush #6
    //   189: ishr
    //   190: swap
    //   191: bipush #10
    //   193: ishl
    //   194: ior
    //   195: dup
    //   196: ldc 64512
    //   198: iand
    //   199: bipush #10
    //   201: ishr
    //   202: swap
    //   203: bipush #6
    //   205: ishl
    //   206: ior
    //   207: i2c
    //   208: dup
    //   209: dup2_x2
    //   210: pop2
    //   211: dup2_x2
    //   212: dup2_x1
    //   213: pop2
    //   214: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   219: pop
    //   220: ldc 353763370
    //   222: dup
    //   223: iadd
    //   224: iconst_1
    //   225: ior
    //   226: ldc 1103266953
    //   228: iand
    //   229: iadd
    //   230: swap
    //   231: goto -> 151
    //   234: goto -> 463
    //   237: sipush #150
    //   240: sipush #150
    //   243: sipush #150
    //   246: sipush #200
    //   249: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   254: checkcast pw
    //   257: goto -> 3
    //   260: pop2
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   266: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   271: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   276: astore #8
    //   278: iload #5
    //   280: i2d
    //   281: aload_1
    //   282: aload #8
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   289: dadd
    //   290: ldc2_w 5.0
    //   293: dadd
    //   294: dstore #9
    //   296: bipush #60
    //   298: istore #11
    //   300: bipush #22
    //   302: istore #12
    //   304: iload #6
    //   306: iload #12
    //   308: iconst_2
    //   309: idiv
    //   310: isub
    //   311: istore #13
    //   313: aload_1
    //   314: aload_0
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   320: dload #9
    //   322: iload #13
    //   324: i2d
    //   325: dload #9
    //   327: iload #11
    //   329: i2d
    //   330: dadd
    //   331: iload #13
    //   333: iload #12
    //   335: iadd
    //   336: i2d
    //   337: ldc2_w 4.0
    //   340: ldc2_w 4.0
    //   343: ldc2_w 4.0
    //   346: ldc2_w 4.0
    //   349: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   354: aload_1
    //   355: aload_0
    //   356: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   361: dload #9
    //   363: dconst_1
    //   364: dadd
    //   365: iload #13
    //   367: iconst_1
    //   368: iadd
    //   369: i2d
    //   370: dload #9
    //   372: iload #11
    //   374: i2d
    //   375: dadd
    //   376: dconst_1
    //   377: dsub
    //   378: iload #13
    //   380: iload #12
    //   382: iadd
    //   383: iconst_1
    //   384: isub
    //   385: i2d
    //   386: ldc2_w 3.5
    //   389: ldc2_w 3.5
    //   392: ldc2_w 3.5
    //   395: ldc2_w 3.5
    //   398: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   403: aload_0
    //   404: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   409: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   414: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   419: istore #14
    //   421: iload #14
    //   423: istore #21
    //   425: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   430: checkcast java/lang/StringBuilder
    //   433: iload #21
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   440: ldc 2105307567
    //   442: ldc 317626856
    //   444: iushr
    //   445: iconst_0
    //   446: ior
    //   447: ldc -1786609150
    //   449: iand
    //   450: ldc 'èěĭĴ'
    //   452: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   457: checkcast java/lang/StringBuilder
    //   460: goto -> 151
    //   463: aload_0
    //   464: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   469: iconst_5
    //   470: iadd
    //   471: istore #5
    //   473: aload_0
    //   474: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   479: aload_0
    //   480: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   485: iadd
    //   486: aload_0
    //   487: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   492: iadd
    //   493: aload_0
    //   494: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   499: iconst_2
    //   500: idiv
    //   501: iadd
    //   502: istore #6
    //   504: iload #6
    //   506: bipush #8
    //   508: isub
    //   509: istore #7
    //   511: aload_1
    //   512: aload_0
    //   513: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   518: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   523: astore #19
    //   525: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   530: checkcast java/lang/StringBuilder
    //   533: aload #19
    //   535: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   540: ldc_w ':'
    //   543: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   548: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   553: iload #5
    //   555: i2d
    //   556: iload #7
    //   558: i2d
    //   559: <illegal opcode> JNT : ()Lpw;
    //   564: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   569: pop2
    //   570: aload_0
    //   571: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   576: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   581: astore #20
    //   583: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   588: checkcast java/lang/StringBuilder
    //   591: aload #20
    //   593: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   598: ldc_w 2116861311
    //   601: ldc_w -1912551366
    //   604: ishl
    //   605: ldc_w -67108864
    //   608: ixor
    //   609: ldc_w '긼'
    //   612: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   617: checkcast java/lang/StringBuilder
    //   620: goto -> 79
  }
  
  public void yr(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 71
    //   3: aload_0
    //   4: aload_1
    //   5: iload_2
    //   6: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   11: return
    //   12: aload_0
    //   13: aload_1
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   19: aload_1
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;DD)Z
    //   30: ifeq -> 3
    //   33: aload_1
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   39: ifne -> 3
    //   42: aload_0
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   48: aload_0
    //   49: aload_0
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   60: checkcast ga
    //   63: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   68: goto -> 3
    //   71: goto -> 12
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 390
    //   3: iand
    //   4: goto -> 620
    //   7: goto -> 1284
    //   10: aaload
    //   11: goto -> 1090
    //   14: iconst_1
    //   15: ior
    //   16: goto -> 1002
    //   19: iand
    //   20: iconst_4
    //   21: goto -> 1364
    //   24: bipush #13
    //   26: ishr
    //   27: goto -> 1229
    //   30: ldc_w 180616055
    //   33: goto -> 719
    //   36: bipush #77
    //   38: goto -> 256
    //   41: sipush #163
    //   44: goto -> 994
    //   47: ishr
    //   48: swap
    //   49: bipush #6
    //   51: goto -> 1322
    //   54: pop2
    //   55: invokevirtual toString : ()Ljava/lang/String;
    //   58: ldc fy
    //   60: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   63: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   66: astore #6
    //   68: aload_3
    //   69: iconst_3
    //   70: aaload
    //   71: checkcast java/lang/String
    //   74: new java/lang/StringBuilder
    //   77: dup
    //   78: dup2_x1
    //   79: pop2
    //   80: invokespecial <init> : (Ljava/lang/String;)V
    //   83: ldc_w -165617128
    //   86: goto -> 384
    //   89: ldc_w 1221980951
    //   92: goto -> 1255
    //   95: isub
    //   96: goto -> 393
    //   99: ishl
    //   100: ior
    //   101: goto -> 373
    //   104: dup2_x2
    //   105: pop2
    //   106: dup2_x2
    //   107: dup2_x1
    //   108: pop2
    //   109: invokevirtual setCharAt : (IC)V
    //   112: goto -> 918
    //   115: ishr
    //   116: swap
    //   117: bipush #13
    //   119: goto -> 1025
    //   122: ldc 65024
    //   124: iand
    //   125: goto -> 1052
    //   128: pop2
    //   129: invokevirtual toString : ()Ljava/lang/String;
    //   132: astore #5
    //   134: aload_3
    //   135: iconst_2
    //   136: aaload
    //   137: checkcast java/lang/String
    //   140: new java/lang/StringBuilder
    //   143: dup
    //   144: dup2_x1
    //   145: pop2
    //   146: invokespecial <init> : (Ljava/lang/String;)V
    //   149: ldc_w -1490874440
    //   152: goto -> 668
    //   155: ldc_w 1565591546
    //   158: goto -> 289
    //   161: ishl
    //   162: goto -> 1213
    //   165: ishl
    //   166: goto -> 1171
    //   169: ixor
    //   170: goto -> 36
    //   173: dup
    //   174: goto -> 947
    //   177: ishr
    //   178: ishl
    //   179: goto -> 14
    //   182: ldc_w 1772362573
    //   185: goto -> 211
    //   188: iadd
    //   189: goto -> 469
    //   192: iand
    //   193: goto -> 1097
    //   196: goto -> 1347
    //   199: ldc_w 255761760
    //   202: goto -> 1239
    //   205: sipush #198
    //   208: goto -> 1021
    //   211: iadd
    //   212: goto -> 550
    //   215: dup2
    //   216: goto -> 502
    //   219: iadd
    //   220: goto -> 196
    //   223: ldc_w 1571455872
    //   226: goto -> 1217
    //   229: ldc_w 1571455872
    //   232: goto -> 275
    //   235: dup
    //   236: ldc_w 65535
    //   239: goto -> 1336
    //   242: pop
    //   243: goto -> 672
    //   246: ishr
    //   247: swap
    //   248: iconst_4
    //   249: goto -> 293
    //   252: isub
    //   253: goto -> 1009
    //   256: isub
    //   257: goto -> 264
    //   260: dup
    //   261: goto -> 1041
    //   264: dup
    //   265: goto -> 588
    //   268: dup
    //   269: ldc_w 61440
    //   272: goto -> 737
    //   275: isub
    //   276: goto -> 10
    //   279: astore_0
    //   280: new java/lang/invoke/MutableCallSite
    //   283: dup
    //   284: aload_0
    //   285: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   288: areturn
    //   289: isub
    //   290: goto -> 229
    //   293: ishl
    //   294: goto -> 937
    //   297: iconst_0
    //   298: goto -> 604
    //   301: isub
    //   302: goto -> 89
    //   305: ldc_w 51051576
    //   308: goto -> 647
    //   311: isub
    //   312: goto -> 350
    //   315: iadd
    //   316: goto -> 747
    //   319: ldc_w 373899101
    //   322: goto -> 743
    //   325: ldc_w 1565591546
    //   328: goto -> 1197
    //   331: ixor
    //   332: goto -> 823
    //   335: ixor
    //   336: goto -> 1347
    //   339: new java/lang/UnsupportedOperationException
    //   342: dup
    //   343: ldc_w 'Unsupported handle type!'
    //   346: invokespecial <init> : (Ljava/lang/String;)V
    //   349: athrow
    //   350: ldc_w 1523519452
    //   353: goto -> 683
    //   356: sipush #154
    //   359: iadd
    //   360: goto -> 964
    //   363: ldc_w 54286475
    //   366: goto -> 527
    //   369: ishr
    //   370: goto -> 990
    //   373: dup
    //   374: ldc_w 65408
    //   377: goto -> 941
    //   380: iand
    //   381: goto -> 219
    //   384: ldc_w -1073331115
    //   387: goto -> 448
    //   390: goto -> 1383
    //   393: bipush #34
    //   395: goto -> 960
    //   398: lookupswitch default -> 339, 111598274 -> 783, 189827578 -> 566, 455109959 -> 514, 1183863873 -> 859, 1676652808 -> 783
    //   448: ldc_w 1115201696
    //   451: ishr
    //   452: goto -> 1332
    //   455: iand
    //   456: goto -> 297
    //   459: ldc_w 38971357
    //   462: goto -> 260
    //   465: ixor
    //   466: goto -> 926
    //   469: sipush #244
    //   472: goto -> 95
    //   475: bipush #36
    //   477: ixor
    //   478: goto -> 531
    //   481: ldc 64512
    //   483: goto -> 192
    //   486: bipush #83
    //   488: iadd
    //   489: goto -> 475
    //   492: ldc_w -859907971
    //   495: goto -> 662
    //   498: iand
    //   499: goto -> 900
    //   502: if_icmpge -> 54
    //   505: goto -> 971
    //   508: bipush #51
    //   510: iadd
    //   511: goto -> 268
    //   514: aload_0
    //   515: aload #7
    //   517: aload #5
    //   519: aload #6
    //   521: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   524: goto -> 1118
    //   527: iadd
    //   528: goto -> 1341
    //   531: dup
    //   532: ldc_w 65520
    //   535: goto -> 19
    //   538: pop
    //   539: goto -> 1034
    //   542: ior
    //   543: goto -> 1072
    //   546: isub
    //   547: goto -> 849
    //   550: ldc_w 1407757521
    //   553: goto -> 311
    //   556: ldc_w 65535
    //   559: goto -> 455
    //   562: isub
    //   563: goto -> 1084
    //   566: aload_0
    //   567: aload #7
    //   569: aload #5
    //   571: aload #6
    //   573: ldc fy
    //   575: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   578: goto -> 1118
    //   581: dup2
    //   582: invokevirtual charAt : (I)C
    //   585: goto -> 1058
    //   588: ldc_w 61440
    //   591: goto -> 753
    //   594: ldc_w 424633483
    //   597: goto -> 465
    //   600: isub
    //   601: goto -> 1276
    //   604: ishr
    //   605: swap
    //   606: bipush #16
    //   608: goto -> 165
    //   611: ishl
    //   612: ior
    //   613: goto -> 508
    //   616: dup
    //   617: goto -> 556
    //   620: iadd
    //   621: goto -> 7
    //   624: dup
    //   625: dup2_x2
    //   626: pop2
    //   627: dup2_x2
    //   628: dup2_x1
    //   629: pop2
    //   630: invokevirtual setCharAt : (IC)V
    //   633: goto -> 779
    //   636: i2c
    //   637: goto -> 870
    //   640: ishr
    //   641: swap
    //   642: bipush #9
    //   644: goto -> 932
    //   647: iadd
    //   648: goto -> 155
    //   651: dup2_x2
    //   652: pop2
    //   653: dup2_x2
    //   654: dup2_x1
    //   655: pop2
    //   656: invokevirtual setCharAt : (IC)V
    //   659: goto -> 242
    //   662: ldc_w -1708043922
    //   665: goto -> 369
    //   668: dup
    //   669: goto -> 1163
    //   672: ldc_w 1453061948
    //   675: goto -> 1397
    //   678: bipush #92
    //   680: goto -> 723
    //   683: ixor
    //   684: goto -> 954
    //   687: aload_3
    //   688: iconst_0
    //   689: aaload
    //   690: checkcast java/lang/Integer
    //   693: invokevirtual intValue : ()I
    //   696: istore #4
    //   698: aload_3
    //   699: iconst_1
    //   700: aaload
    //   701: checkcast java/lang/String
    //   704: new java/lang/StringBuilder
    //   707: dup
    //   708: dup2_x1
    //   709: pop2
    //   710: invokespecial <init> : (Ljava/lang/String;)V
    //   713: ldc_w -1670135074
    //   716: goto -> 1193
    //   719: iadd
    //   720: goto -> 398
    //   723: iadd
    //   724: goto -> 636
    //   727: sipush #128
    //   730: goto -> 188
    //   733: ixor
    //   734: goto -> 1284
    //   737: iand
    //   738: bipush #12
    //   740: goto -> 1066
    //   743: isub
    //   744: goto -> 594
    //   747: ldc_w 534390759
    //   750: goto -> 546
    //   753: iand
    //   754: goto -> 1378
    //   757: if_icmpge -> 128
    //   760: goto -> 1251
    //   763: ldc_w 1411561412
    //   766: goto -> 315
    //   769: ldc_w 255761760
    //   772: goto -> 331
    //   775: iadd
    //   776: goto -> 1358
    //   779: pop
    //   780: goto -> 492
    //   783: aload_0
    //   784: aload #7
    //   786: aload #5
    //   788: aload #6
    //   790: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   793: goto -> 1118
    //   796: sipush #237
    //   799: isub
    //   800: goto -> 1310
    //   803: iadd
    //   804: goto -> 1049
    //   807: ixor
    //   808: goto -> 1175
    //   811: ixor
    //   812: goto -> 30
    //   815: dup
    //   816: goto -> 481
    //   819: ixor
    //   820: goto -> 1295
    //   823: ldc_w 1411561412
    //   826: goto -> 775
    //   829: pop2
    //   830: invokevirtual toString : ()Ljava/lang/String;
    //   833: iconst_0
    //   834: ldc fy
    //   836: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   839: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   842: astore #7
    //   844: iload #4
    //   846: goto -> 319
    //   849: ldc_w 803852230
    //   852: goto -> 1306
    //   855: ixor
    //   856: goto -> 182
    //   859: aload_0
    //   860: aload #7
    //   862: aload #6
    //   864: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   867: goto -> 1118
    //   870: dup
    //   871: goto -> 104
    //   874: i2c
    //   875: goto -> 922
    //   878: swap
    //   879: dup
    //   880: invokevirtual length : ()I
    //   883: swap
    //   884: dup_x2
    //   885: pop
    //   886: goto -> 215
    //   889: ishl
    //   890: ior
    //   891: goto -> 356
    //   894: ldc_w -1490874440
    //   897: goto -> 986
    //   900: bipush #11
    //   902: goto -> 1326
    //   905: isub
    //   906: goto -> 1102
    //   909: swap
    //   910: aastore
    //   911: goto -> 1371
    //   914: iadd
    //   915: goto -> 815
    //   918: pop
    //   919: goto -> 459
    //   922: dup
    //   923: goto -> 651
    //   926: ldc_w 597032435
    //   929: goto -> 1108
    //   932: ishl
    //   933: ior
    //   934: goto -> 486
    //   937: ior
    //   938: goto -> 981
    //   941: iand
    //   942: bipush #7
    //   944: goto -> 640
    //   947: ldc_w 57344
    //   950: iand
    //   951: goto -> 24
    //   954: ldc_w 735545345
    //   957: goto -> 905
    //   960: iadd
    //   961: goto -> 1167
    //   964: dup
    //   965: ldc_w 65528
    //   968: goto -> 1148
    //   971: pop
    //   972: goto -> 581
    //   975: ldc_w 63488
    //   978: goto -> 498
    //   981: bipush #35
    //   983: goto -> 600
    //   986: ixor
    //   987: goto -> 878
    //   990: iconst_0
    //   991: goto -> 1045
    //   994: iadd
    //   995: goto -> 1078
    //   998: dup2
    //   999: goto -> 757
    //   1002: ldc_w 1207971867
    //   1005: iand
    //   1006: goto -> 803
    //   1009: ldc_w 51051576
    //   1012: goto -> 1404
    //   1015: ldc_w -1047957000
    //   1018: goto -> 733
    //   1021: ixor
    //   1022: goto -> 1207
    //   1025: ishl
    //   1026: ior
    //   1027: goto -> 874
    //   1030: isub
    //   1031: goto -> 1301
    //   1034: dup2
    //   1035: invokevirtual charAt : (I)C
    //   1038: goto -> 796
    //   1041: iadd
    //   1042: goto -> 1247
    //   1045: ior
    //   1046: goto -> 1142
    //   1049: goto -> 878
    //   1052: bipush #9
    //   1054: ishr
    //   1055: goto -> 1259
    //   1058: dup
    //   1059: goto -> 122
    //   1062: ior
    //   1063: goto -> 616
    //   1066: ishr
    //   1067: swap
    //   1068: iconst_4
    //   1069: goto -> 99
    //   1072: ldc_w 1092231233
    //   1075: goto -> 380
    //   1078: sipush #155
    //   1081: goto -> 1189
    //   1084: ldc_w 803852230
    //   1087: goto -> 252
    //   1090: dup
    //   1091: ifnonnull -> 1118
    //   1094: goto -> 1159
    //   1097: bipush #10
    //   1099: goto -> 47
    //   1102: ldc_w 459316059
    //   1105: goto -> 811
    //   1108: ixor
    //   1109: goto -> 1153
    //   1112: ldc_w 1221980951
    //   1115: goto -> 1235
    //   1118: dup
    //   1119: getstatic fy.zzm : [Ljava/lang/invoke/MethodHandle;
    //   1122: swap
    //   1123: iload #10
    //   1125: goto -> 363
    //   1128: ishr
    //   1129: swap
    //   1130: bipush #16
    //   1132: goto -> 611
    //   1135: dup2
    //   1136: invokevirtual charAt : (I)C
    //   1139: goto -> 173
    //   1142: ldc_w 34049
    //   1145: goto -> 3
    //   1148: iand
    //   1149: iconst_3
    //   1150: goto -> 115
    //   1153: ldc_w 526262687
    //   1156: goto -> 855
    //   1159: pop
    //   1160: goto -> 687
    //   1163: iand
    //   1164: goto -> 894
    //   1167: i2c
    //   1168: goto -> 624
    //   1171: ior
    //   1172: goto -> 1267
    //   1175: iconst_0
    //   1176: goto -> 335
    //   1179: ior
    //   1180: goto -> 41
    //   1183: ldc_w 64380952
    //   1186: goto -> 301
    //   1189: isub
    //   1190: goto -> 205
    //   1193: dup
    //   1194: goto -> 807
    //   1197: isub
    //   1198: goto -> 223
    //   1201: if_icmpge -> 829
    //   1204: goto -> 538
    //   1207: sipush #181
    //   1210: goto -> 1243
    //   1213: ior
    //   1214: goto -> 727
    //   1217: isub
    //   1218: goto -> 909
    //   1221: getstatic fy.zzm : [Ljava/lang/invoke/MethodHandle;
    //   1224: iload #10
    //   1226: goto -> 1316
    //   1229: swap
    //   1230: iconst_3
    //   1231: ishl
    //   1232: goto -> 1062
    //   1235: ixor
    //   1236: goto -> 769
    //   1239: ixor
    //   1240: goto -> 763
    //   1243: iadd
    //   1244: goto -> 678
    //   1247: iconst_1
    //   1248: goto -> 542
    //   1251: pop
    //   1252: goto -> 1135
    //   1255: ixor
    //   1256: goto -> 199
    //   1259: swap
    //   1260: bipush #7
    //   1262: ishl
    //   1263: ior
    //   1264: goto -> 235
    //   1267: bipush #44
    //   1269: goto -> 819
    //   1272: isub
    //   1273: goto -> 1112
    //   1276: dup
    //   1277: goto -> 975
    //   1280: dup2
    //   1281: goto -> 1201
    //   1284: swap
    //   1285: dup
    //   1286: invokevirtual length : ()I
    //   1289: swap
    //   1290: dup_x2
    //   1291: pop
    //   1292: goto -> 1280
    //   1295: sipush #201
    //   1298: goto -> 914
    //   1301: bipush #66
    //   1303: goto -> 169
    //   1306: isub
    //   1307: goto -> 305
    //   1310: sipush #232
    //   1313: goto -> 1030
    //   1316: ldc_w 54286475
    //   1319: goto -> 1408
    //   1322: ishl
    //   1323: goto -> 1179
    //   1326: ishr
    //   1327: swap
    //   1328: iconst_5
    //   1329: goto -> 161
    //   1332: imul
    //   1333: goto -> 1015
    //   1336: iand
    //   1337: iconst_0
    //   1338: goto -> 1128
    //   1341: ldc_w 64380952
    //   1344: goto -> 1272
    //   1347: swap
    //   1348: dup
    //   1349: invokevirtual length : ()I
    //   1352: swap
    //   1353: dup_x2
    //   1354: pop
    //   1355: goto -> 998
    //   1358: ldc_w 534390759
    //   1361: goto -> 562
    //   1364: ishr
    //   1365: swap
    //   1366: bipush #12
    //   1368: goto -> 889
    //   1371: aload_2
    //   1372: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1375: goto -> 279
    //   1378: bipush #12
    //   1380: goto -> 246
    //   1383: aload_3
    //   1384: iconst_4
    //   1385: aaload
    //   1386: checkcast java/lang/Integer
    //   1389: invokevirtual intValue : ()I
    //   1392: istore #10
    //   1394: goto -> 1221
    //   1397: ldc_w 87413126
    //   1400: dup
    //   1401: goto -> 177
    //   1404: iadd
    //   1405: goto -> 325
    //   1408: iadd
    //   1409: goto -> 1183
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1075
    //   3: ishl
    //   4: ior
    //   5: goto -> 1183
    //   8: pop
    //   9: goto -> 193
    //   12: ldc_w 1773204375
    //   15: goto -> 510
    //   18: iconst_0
    //   19: goto -> 1029
    //   22: iand
    //   23: goto -> 550
    //   26: ldc_w 326211331
    //   29: goto -> 1258
    //   32: isub
    //   33: goto -> 397
    //   36: bipush #32
    //   38: isub
    //   39: goto -> 1152
    //   42: ldc_w 2038789313
    //   45: goto -> 695
    //   48: iadd
    //   49: goto -> 1206
    //   52: bipush #25
    //   54: goto -> 57
    //   57: iadd
    //   58: goto -> 791
    //   61: ishl
    //   62: ior
    //   63: goto -> 567
    //   66: ldc_w 948611394
    //   69: goto -> 460
    //   72: isub
    //   73: goto -> 854
    //   76: ldc_w 245769304
    //   79: goto -> 105
    //   82: i2c
    //   83: goto -> 385
    //   86: dup2
    //   87: goto -> 964
    //   90: bipush #18
    //   92: goto -> 479
    //   95: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   98: goto -> 936
    //   101: isub
    //   102: goto -> 109
    //   105: ixor
    //   106: goto -> 122
    //   109: i2c
    //   110: goto -> 444
    //   113: bipush #16
    //   115: goto -> 532
    //   118: isub
    //   119: goto -> 403
    //   122: ldc_w 1512155337
    //   125: goto -> 72
    //   128: dup
    //   129: getstatic fy.zzm : [Ljava/lang/invoke/MethodHandle;
    //   132: swap
    //   133: iload #10
    //   135: goto -> 836
    //   138: pop2
    //   139: invokevirtual toString : ()Ljava/lang/String;
    //   142: ldc fy
    //   144: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   147: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   150: invokevirtual returnType : ()Ljava/lang/Class;
    //   153: astore #7
    //   155: aload_0
    //   156: aload #6
    //   158: aload #5
    //   160: aload #7
    //   162: iload #4
    //   164: goto -> 999
    //   167: ixor
    //   168: goto -> 177
    //   171: ldc_w -336424830
    //   174: goto -> 223
    //   177: ldc_w 96580903
    //   180: goto -> 1202
    //   183: ldc_w -936013959
    //   186: goto -> 557
    //   189: iconst_1
    //   190: goto -> 1281
    //   193: ldc_w -475047104
    //   196: goto -> 801
    //   199: ldc_w -117923931
    //   202: goto -> 1045
    //   205: iand
    //   206: bipush #6
    //   208: goto -> 323
    //   211: sipush #181
    //   214: goto -> 494
    //   217: if_icmpge -> 905
    //   220: goto -> 778
    //   223: imul
    //   224: goto -> 1266
    //   227: ixor
    //   228: goto -> 970
    //   231: iadd
    //   232: goto -> 674
    //   235: iadd
    //   236: goto -> 1272
    //   239: astore_0
    //   240: new java/lang/invoke/MutableCallSite
    //   243: dup
    //   244: aload_0
    //   245: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   248: areturn
    //   249: sipush #239
    //   252: isub
    //   253: goto -> 608
    //   256: ldc_w 478688620
    //   259: goto -> 1352
    //   262: iadd
    //   263: goto -> 1026
    //   266: if_icmpge -> 730
    //   269: goto -> 850
    //   272: aload_3
    //   273: iconst_0
    //   274: aaload
    //   275: checkcast java/lang/Integer
    //   278: invokevirtual intValue : ()I
    //   281: istore #4
    //   283: aload_3
    //   284: iconst_1
    //   285: aaload
    //   286: checkcast java/lang/String
    //   289: new java/lang/StringBuilder
    //   292: dup
    //   293: dup2_x1
    //   294: pop2
    //   295: invokespecial <init> : (Ljava/lang/String;)V
    //   298: ldc_w -508078750
    //   301: goto -> 171
    //   304: ixor
    //   305: goto -> 1096
    //   308: ishr
    //   309: swap
    //   310: bipush #6
    //   312: goto -> 822
    //   315: iconst_1
    //   316: goto -> 613
    //   319: isub
    //   320: goto -> 994
    //   323: ishr
    //   324: swap
    //   325: bipush #10
    //   327: goto -> 3
    //   330: iconst_0
    //   331: goto -> 1061
    //   334: sipush #203
    //   337: goto -> 1304
    //   340: ldc_w 1795678537
    //   343: goto -> 846
    //   346: bipush #118
    //   348: isub
    //   349: goto -> 1078
    //   352: bipush #24
    //   354: iadd
    //   355: goto -> 346
    //   358: isub
    //   359: goto -> 1158
    //   362: nop
    //   363: nop
    //   364: nop
    //   365: nop
    //   366: nop
    //   367: athrow
    //   368: ldc_w 65534
    //   371: goto -> 872
    //   374: swap
    //   375: dup
    //   376: invokevirtual length : ()I
    //   379: swap
    //   380: dup_x2
    //   381: pop
    //   382: goto -> 1348
    //   385: dup
    //   386: dup2_x2
    //   387: pop2
    //   388: dup2_x2
    //   389: dup2_x1
    //   390: pop2
    //   391: invokevirtual setCharAt : (IC)V
    //   394: goto -> 1233
    //   397: ldc_w 475047105
    //   400: goto -> 542
    //   403: lookupswitch default -> 1243, 518451360 -> 1039, 833326990 -> 1196, 975835130 -> 95, 1262365564 -> 948
    //   444: dup
    //   445: dup2_x2
    //   446: pop2
    //   447: dup2_x2
    //   448: dup2_x1
    //   449: pop2
    //   450: invokevirtual setCharAt : (IC)V
    //   453: goto -> 546
    //   456: ixor
    //   457: goto -> 498
    //   460: isub
    //   461: goto -> 1114
    //   464: goto -> 272
    //   467: iand
    //   468: bipush #12
    //   470: goto -> 772
    //   473: ldc_w 1877019009
    //   476: goto -> 1254
    //   479: iadd
    //   480: goto -> 52
    //   483: ishr
    //   484: swap
    //   485: bipush #7
    //   487: goto -> 1049
    //   490: iadd
    //   491: goto -> 32
    //   494: ixor
    //   495: goto -> 1330
    //   498: ldc_w 1512155337
    //   501: goto -> 657
    //   504: sipush #249
    //   507: goto -> 880
    //   510: isub
    //   511: goto -> 1237
    //   514: ldc_w 1346623485
    //   517: goto -> 889
    //   520: bipush #30
    //   522: iadd
    //   523: goto -> 82
    //   526: ishr
    //   527: swap
    //   528: iconst_4
    //   529: goto -> 1092
    //   532: ishr
    //   533: swap
    //   534: iconst_0
    //   535: goto -> 901
    //   538: ishl
    //   539: goto -> 897
    //   542: ixor
    //   543: goto -> 262
    //   546: pop
    //   547: goto -> 1065
    //   550: iadd
    //   551: goto -> 1219
    //   554: goto -> 1120
    //   557: iadd
    //   558: goto -> 199
    //   561: ldc_w 1765287183
    //   564: goto -> 167
    //   567: dup
    //   568: ldc_w 65504
    //   571: goto -> 884
    //   574: ldc_w 61440
    //   577: goto -> 626
    //   580: iand
    //   581: bipush #6
    //   583: goto -> 1212
    //   586: ldc_w 1167419219
    //   589: goto -> 227
    //   592: pop
    //   593: goto -> 464
    //   596: iconst_1
    //   597: ior
    //   598: goto -> 645
    //   601: dup2
    //   602: invokevirtual charAt : (I)C
    //   605: goto -> 954
    //   608: bipush #92
    //   610: goto -> 319
    //   613: ishr
    //   614: swap
    //   615: bipush #15
    //   617: goto -> 538
    //   620: ldc_w 1968782276
    //   623: goto -> 1084
    //   626: iand
    //   627: goto -> 678
    //   630: iadd
    //   631: goto -> 1193
    //   634: swap
    //   635: dup
    //   636: invokevirtual length : ()I
    //   639: swap
    //   640: dup_x2
    //   641: pop
    //   642: goto -> 86
    //   645: ldc_w 680058909
    //   648: iand
    //   649: goto -> 630
    //   652: bipush #10
    //   654: goto -> 308
    //   657: isub
    //   658: goto -> 1033
    //   661: ixor
    //   662: goto -> 724
    //   665: dup
    //   666: ishl
    //   667: goto -> 596
    //   670: isub
    //   671: goto -> 830
    //   674: i2c
    //   675: goto -> 982
    //   678: bipush #12
    //   680: goto -> 526
    //   683: dup_x1
    //   684: goto -> 490
    //   687: isub
    //   688: goto -> 12
    //   691: isub
    //   692: goto -> 620
    //   695: iadd
    //   696: goto -> 330
    //   699: bipush #13
    //   701: goto -> 1295
    //   704: getstatic fy.zzm : [Ljava/lang/invoke/MethodHandle;
    //   707: iload #10
    //   709: goto -> 514
    //   712: ldc_w 464414669
    //   715: goto -> 932
    //   718: ldc_w 948611394
    //   721: goto -> 1100
    //   724: ldc_w 1877019009
    //   727: goto -> 1189
    //   730: pop2
    //   731: invokevirtual toString : ()Ljava/lang/String;
    //   734: iconst_0
    //   735: ldc fy
    //   737: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   740: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   743: astore #6
    //   745: aload_3
    //   746: iconst_3
    //   747: aaload
    //   748: checkcast java/lang/String
    //   751: new java/lang/StringBuilder
    //   754: dup
    //   755: dup2_x1
    //   756: pop2
    //   757: invokespecial <init> : (Ljava/lang/String;)V
    //   760: ldc_w 818090028
    //   763: goto -> 183
    //   766: ldc_w 245769304
    //   769: goto -> 456
    //   772: ishr
    //   773: swap
    //   774: iconst_4
    //   775: goto -> 1104
    //   778: pop
    //   779: goto -> 1226
    //   782: ior
    //   783: goto -> 1222
    //   786: ldc 64512
    //   788: goto -> 960
    //   791: bipush #51
    //   793: goto -> 101
    //   796: ishl
    //   797: ior
    //   798: goto -> 520
    //   801: dup
    //   802: goto -> 683
    //   805: dup
    //   806: ldc_w 61440
    //   809: goto -> 467
    //   812: ldc_w 1514210819
    //   815: goto -> 22
    //   818: ixor
    //   819: goto -> 26
    //   822: ishl
    //   823: goto -> 1262
    //   826: ixor
    //   827: goto -> 561
    //   830: ldc_w 464414669
    //   833: goto -> 235
    //   836: ldc_w 1346623485
    //   839: goto -> 661
    //   842: iadd
    //   843: goto -> 211
    //   846: iadd
    //   847: goto -> 189
    //   850: pop
    //   851: goto -> 601
    //   854: ldc_w 802656591
    //   857: goto -> 670
    //   860: sipush #180
    //   863: goto -> 1308
    //   866: ldc_w 526623690
    //   869: goto -> 687
    //   872: iand
    //   873: goto -> 315
    //   876: ixor
    //   877: goto -> 1164
    //   880: ixor
    //   881: goto -> 1299
    //   884: iand
    //   885: iconst_5
    //   886: goto -> 1131
    //   889: ixor
    //   890: goto -> 473
    //   893: dup2
    //   894: goto -> 217
    //   897: ior
    //   898: goto -> 334
    //   901: ishl
    //   902: goto -> 1277
    //   905: pop2
    //   906: invokevirtual toString : ()Ljava/lang/String;
    //   909: astore #5
    //   911: aload_3
    //   912: iconst_2
    //   913: aaload
    //   914: checkcast java/lang/String
    //   917: new java/lang/StringBuilder
    //   920: dup
    //   921: dup2_x1
    //   922: pop2
    //   923: invokespecial <init> : (Ljava/lang/String;)V
    //   926: ldc_w 1313313180
    //   929: goto -> 42
    //   932: iadd
    //   933: goto -> 1071
    //   936: iload #11
    //   938: ifeq -> 128
    //   941: goto -> 554
    //   944: isub
    //   945: goto -> 712
    //   948: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   951: goto -> 936
    //   954: bipush #104
    //   956: ixor
    //   957: goto -> 1336
    //   960: iand
    //   961: goto -> 652
    //   964: if_icmpge -> 138
    //   967: goto -> 1148
    //   970: ldc_w 10586368
    //   973: goto -> 48
    //   976: ldc_w 940705922
    //   979: goto -> 1005
    //   982: dup
    //   983: dup2_x2
    //   984: pop2
    //   985: dup2_x2
    //   986: dup2_x1
    //   987: pop2
    //   988: invokevirtual setCharAt : (IC)V
    //   991: goto -> 8
    //   994: bipush #8
    //   996: goto -> 304
    //   999: ldc_w 1517429086
    //   1002: goto -> 1179
    //   1005: iand
    //   1006: goto -> 374
    //   1009: iconst_0
    //   1010: istore #11
    //   1012: aload_3
    //   1013: iconst_4
    //   1014: aaload
    //   1015: checkcast java/lang/Integer
    //   1018: invokevirtual intValue : ()I
    //   1021: istore #10
    //   1023: goto -> 704
    //   1026: goto -> 1164
    //   1029: iand
    //   1030: goto -> 113
    //   1033: ldc_w 802656591
    //   1036: goto -> 944
    //   1039: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1042: goto -> 936
    //   1045: ixor
    //   1046: goto -> 634
    //   1049: ishl
    //   1050: ior
    //   1051: goto -> 1324
    //   1054: dup2
    //   1055: invokevirtual charAt : (I)C
    //   1058: goto -> 36
    //   1061: ior
    //   1062: goto -> 976
    //   1065: ldc_w -1241573205
    //   1068: goto -> 340
    //   1071: aaload
    //   1072: goto -> 1341
    //   1075: goto -> 1009
    //   1078: dup
    //   1079: ldc 65024
    //   1081: goto -> 1318
    //   1084: iadd
    //   1085: goto -> 766
    //   1088: ixor
    //   1089: goto -> 90
    //   1092: ishl
    //   1093: goto -> 782
    //   1096: dup
    //   1097: goto -> 574
    //   1100: isub
    //   1101: goto -> 866
    //   1104: ishl
    //   1105: ior
    //   1106: goto -> 352
    //   1109: bipush #119
    //   1111: goto -> 1088
    //   1114: ldc_w 526623690
    //   1117: goto -> 358
    //   1120: aload_2
    //   1121: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1124: goto -> 239
    //   1127: dup
    //   1128: goto -> 18
    //   1131: ishr
    //   1132: swap
    //   1133: bipush #11
    //   1135: goto -> 796
    //   1138: ldc_w -680326240
    //   1141: goto -> 665
    //   1144: dup
    //   1145: goto -> 786
    //   1148: pop
    //   1149: goto -> 1054
    //   1152: bipush #42
    //   1154: iadd
    //   1155: goto -> 805
    //   1158: ldc_w 1773204375
    //   1161: goto -> 691
    //   1164: swap
    //   1165: dup
    //   1166: invokevirtual length : ()I
    //   1169: swap
    //   1170: dup_x2
    //   1171: pop
    //   1172: goto -> 893
    //   1175: ixor
    //   1176: goto -> 860
    //   1179: ixor
    //   1180: goto -> 586
    //   1183: dup
    //   1184: ldc 65472
    //   1186: goto -> 580
    //   1189: isub
    //   1190: goto -> 718
    //   1193: goto -> 634
    //   1196: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1199: goto -> 936
    //   1202: iadd
    //   1203: goto -> 256
    //   1206: ldc_w 2033310487
    //   1209: goto -> 826
    //   1212: ishr
    //   1213: swap
    //   1214: bipush #10
    //   1216: goto -> 61
    //   1219: goto -> 374
    //   1222: dup
    //   1223: goto -> 368
    //   1226: dup2
    //   1227: invokevirtual charAt : (I)C
    //   1230: goto -> 249
    //   1233: pop
    //   1234: goto -> 1138
    //   1237: ldc_w 1968782276
    //   1240: goto -> 1285
    //   1243: new java/lang/UnsupportedOperationException
    //   1246: dup
    //   1247: ldc_w 'Unsupported handle type!'
    //   1250: invokespecial <init> : (Ljava/lang/String;)V
    //   1253: athrow
    //   1254: isub
    //   1255: goto -> 66
    //   1258: iadd
    //   1259: goto -> 1289
    //   1262: ior
    //   1263: goto -> 699
    //   1266: ldc_w 1808038852
    //   1269: goto -> 876
    //   1272: swap
    //   1273: aastore
    //   1274: goto -> 1120
    //   1277: ior
    //   1278: goto -> 1109
    //   1281: ior
    //   1282: goto -> 812
    //   1285: iadd
    //   1286: goto -> 76
    //   1289: ldc_w 536589635
    //   1292: goto -> 118
    //   1295: isub
    //   1296: goto -> 1127
    //   1299: bipush #25
    //   1301: goto -> 842
    //   1304: ixor
    //   1305: goto -> 504
    //   1308: ixor
    //   1309: goto -> 1144
    //   1312: ldc_w 291022637
    //   1315: goto -> 818
    //   1318: iand
    //   1319: bipush #9
    //   1321: goto -> 483
    //   1324: dup
    //   1325: ldc 65472
    //   1327: goto -> 205
    //   1330: sipush #167
    //   1333: goto -> 231
    //   1336: bipush #7
    //   1338: goto -> 1175
    //   1341: dup
    //   1342: ifnonnull -> 936
    //   1345: goto -> 592
    //   1348: dup2
    //   1349: goto -> 266
    //   1352: isub
    //   1353: goto -> 1312
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\fy.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */