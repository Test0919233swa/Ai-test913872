import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.nio.ByteBuffer;
import java.util.function.Consumer;

public class mn extends zj {
  public RandomAccessFile ml;
  
  public Consumer ciy;
  
  public static final MethodHandle[] qjb = new MethodHandle[(0x258535FB | -660306541 * 524802089 | 0x11) & 0x280035];
  
  public mn(String paramString, Consumer paramConsumer) throws IOException {
    // Byte code:
    //   0: goto -> 269
    //   3: aload_0
    //   4: invokespecial <init> : ()V
    //   7: aload_0
    //   8: aload_1
    //   9: ldc -1852802280
    //   11: ldc 2135688768
    //   13: isub
    //   14: iconst_0
    //   15: ior
    //   16: ldc 539492353
    //   18: iand
    //   19: ldc '獫'
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   26: checkcast java/lang/StringBuilder
    //   29: goto -> 95
    //   32: pop2
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   43: checkcast java/io/RandomAccessFile
    //   46: putfield ml : Ljava/io/RandomAccessFile;
    //   49: aload_0
    //   50: aload_2
    //   51: putfield ciy : Ljava/util/function/Consumer;
    //   54: aload_0
    //   55: <illegal opcode> run : (Lmn;)Ljava/lang/Runnable;
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   65: checkcast java/lang/Thread
    //   68: astore_3
    //   69: aload_3
    //   70: ldc 518292582
    //   72: ldc 286362372
    //   74: dup
    //   75: ior
    //   76: imul
    //   77: iconst_0
    //   78: ior
    //   79: ldc 474252325
    //   81: iand
    //   82: ldc 'ΘϢ϶ϖϮϴϘP΢ΰΖPjPδϚϒϘPϸϠϴϚϒϘ'
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   89: checkcast java/lang/StringBuilder
    //   92: goto -> 175
    //   95: swap
    //   96: ldc 764789759
    //   98: ldc -493508366
    //   100: ixor
    //   101: iconst_2
    //   102: ior
    //   103: ldc 549586018
    //   105: iand
    //   106: dup2
    //   107: if_icmpge -> 32
    //   110: pop
    //   111: dup2
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   117: dup
    //   118: ldc 65520
    //   120: iand
    //   121: iconst_4
    //   122: ishr
    //   123: swap
    //   124: bipush #12
    //   126: ishl
    //   127: ior
    //   128: sipush #234
    //   131: ixor
    //   132: bipush #123
    //   134: iadd
    //   135: bipush #84
    //   137: ixor
    //   138: dup
    //   139: ldc 63488
    //   141: iand
    //   142: bipush #11
    //   144: ishr
    //   145: swap
    //   146: iconst_5
    //   147: ishl
    //   148: ior
    //   149: i2c
    //   150: dup
    //   151: dup2_x2
    //   152: pop2
    //   153: dup2_x2
    //   154: dup2_x1
    //   155: pop2
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   161: pop
    //   162: ldc 1545694702
    //   164: ldc 157261223
    //   166: ishl
    //   167: ldc 280426241
    //   169: ixor
    //   170: iadd
    //   171: swap
    //   172: goto -> 95
    //   175: swap
    //   176: ldc 943320760
    //   178: ldc -2087547098
    //   180: dup2
    //   181: ixor
    //   182: ixor
    //   183: ixor
    //   184: bipush #25
    //   186: ior
    //   187: ldc -520224611
    //   189: iand
    //   190: dup2
    //   191: if_icmpge -> 272
    //   194: pop
    //   195: dup2
    //   196: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   201: dup
    //   202: ldc 65528
    //   204: iand
    //   205: iconst_3
    //   206: ishr
    //   207: swap
    //   208: bipush #13
    //   210: ishl
    //   211: ior
    //   212: dup
    //   213: ldc 65520
    //   215: iand
    //   216: iconst_4
    //   217: ishr
    //   218: swap
    //   219: bipush #12
    //   221: ishl
    //   222: ior
    //   223: iconst_3
    //   224: ixor
    //   225: dup
    //   226: ldc 64512
    //   228: iand
    //   229: bipush #10
    //   231: ishr
    //   232: swap
    //   233: bipush #6
    //   235: ishl
    //   236: ior
    //   237: sipush #200
    //   240: isub
    //   241: i2c
    //   242: dup
    //   243: dup2_x2
    //   244: pop2
    //   245: dup2_x2
    //   246: dup2_x1
    //   247: pop2
    //   248: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   253: pop
    //   254: ldc -1020007649
    //   256: ldc 1454008353
    //   258: iand
    //   259: iconst_1
    //   260: ior
    //   261: ldc 486573921
    //   263: iand
    //   264: iadd
    //   265: swap
    //   266: goto -> 175
    //   269: goto -> 3
    //   272: pop2
    //   273: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   278: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   283: aload_3
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   289: return
  }
  
  public void xyn(ByteBuffer paramByteBuffer) {
    // Byte code:
    //   0: goto -> 65
    //   3: ldc 1689748612
    //   5: dup
    //   6: ior
    //   7: ldc 399957527
    //   9: ixor
    //   10: istore_3
    //   11: goto -> 71
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/io/RandomAccessFile;
    //   20: aload_1
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)[B
    //   26: checkcast [B
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;[B)V
    //   34: goto -> 40
    //   37: goto -> 116
    //   40: ldc 240699599
    //   42: ldc 896643109
    //   44: ixor
    //   45: ldc -1129311852
    //   47: ior
    //   48: ldc -1124098604
    //   50: iand
    //   51: istore_3
    //   52: goto -> 71
    //   55: astore_2
    //   56: aload_2
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   62: goto -> 116
    //   65: ldc -245643032
    //   67: istore_3
    //   68: goto -> 117
    //   71: iload_3
    //   72: ldc 62147010
    //   74: ixor
    //   75: ldc 1163707503
    //   77: isub
    //   78: ldc 729045236
    //   80: ixor
    //   81: ldc 1497475728
    //   83: iadd
    //   84: ldc 1314043839
    //   86: iadd
    //   87: ldc 240289489
    //   89: isub
    //   90: lookupswitch default -> 14, -1722945132 -> 14, -335106351 -> 37
    //   116: return
    //   117: goto -> 3
    // Exception table:
    //   from	to	target	type
    //   3	40	55	java/io/IOException
  }
  
  public void run() {
    // Byte code:
    //   0: goto -> 125
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   10: aload_1
    //   11: iconst_0
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   17: <illegal opcode> JNT : (I)I
    //   22: <illegal opcode> JNT : (I)Lug;
    //   27: astore_2
    //   28: aload_0
    //   29: aload_1
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   35: aload_1
    //   36: iconst_0
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   42: <illegal opcode> JNT : (I)I
    //   47: istore_3
    //   48: iload_3
    //   49: <illegal opcode> JNT : (I)Ljava/nio/ByteBuffer;
    //   54: astore #4
    //   56: aload_0
    //   57: aload #4
    //   59: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   64: <illegal opcode> JNT : ()Ljava/nio/charset/Charset;
    //   69: aload #4
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/ByteBuffer;
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/nio/CharBuffer;
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   86: astore #5
    //   88: aload_0
    //   89: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/function/Consumer;
    //   94: aload_2
    //   95: aload #5
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;)Lcom/google/gson/JsonElement;
    //   102: <illegal opcode> JNT : (Ljava/lang/Object;)Lcom/google/gson/JsonObject;
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   112: checkcast ms
    //   115: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   120: goto -> 3
    //   123: astore_2
    //   124: return
    //   125: goto -> 128
    //   128: iconst_4
    //   129: <illegal opcode> JNT : (I)Ljava/nio/ByteBuffer;
    //   134: astore_1
    //   135: goto -> 3
    // Exception table:
    //   from	to	target	type
    //   3	123	123	java/lang/Exception
  }
  
  public void ryo(ByteBuffer paramByteBuffer) throws IOException {
    // Byte code:
    //   0: goto -> 106
    //   3: ldc_w 1781669127
    //   6: ldc_w 1340581978
    //   9: iadd
    //   10: ldc_w -1990139166
    //   13: ior
    //   14: ldc_w -303238430
    //   17: iand
    //   18: istore_3
    //   19: goto -> 183
    //   22: ldc2_w 100
    //   25: <illegal opcode> JNT : (J)V
    //   30: goto -> 36
    //   33: goto -> 154
    //   36: ldc_w -1907927728
    //   39: dup
    //   40: ixor
    //   41: ldc_w -293914285
    //   44: ior
    //   45: ldc_w -285507753
    //   48: iand
    //   49: istore_3
    //   50: goto -> 183
    //   53: aload_0
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/io/RandomAccessFile;
    //   59: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   64: aload_1
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   70: i2l
    //   71: lcmp
    //   72: ifge -> 83
    //   75: <illegal opcode> JNT : ()V
    //   80: goto -> 3
    //   83: ldc_w 821307145
    //   86: ldc_w -1839604990
    //   89: ldc_w -104747757
    //   92: ixor
    //   93: iand
    //   94: ldc_w 1094099068
    //   97: ior
    //   98: ldc_w 1237316222
    //   101: iand
    //   102: istore_3
    //   103: goto -> 183
    //   106: ldc_w 986398413
    //   109: istore_3
    //   110: goto -> 173
    //   113: return
    //   114: astore_2
    //   115: aload_2
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   121: goto -> 154
    //   124: aload_1
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   130: ifeq -> 260
    //   133: aload_0
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/io/RandomAccessFile;
    //   139: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/FileChannel;
    //   144: aload_1
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   150: pop
    //   151: goto -> 83
    //   154: ldc_w -307731884
    //   157: ldc_w 1737939158
    //   160: imul
    //   161: ldc_w -733813278
    //   164: ior
    //   165: ldc_w -545329674
    //   168: iand
    //   169: istore_3
    //   170: goto -> 183
    //   173: aload_1
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/ByteBuffer;
    //   179: pop
    //   180: goto -> 154
    //   183: iload_3
    //   184: ldc_w 1418395495
    //   187: isub
    //   188: ldc_w 189449690
    //   191: ixor
    //   192: ldc_w 1132523193
    //   195: isub
    //   196: ldc_w 1418094697
    //   199: isub
    //   200: ldc_w 252987499
    //   203: ixor
    //   204: ldc_w 1398689126
    //   207: isub
    //   208: lookupswitch default -> 33, -1572233191 -> 33, -1437387042 -> 53, -303039904 -> 124, 1449717128 -> 113, 1966946734 -> 22
    //   260: ldc_w 151565588
    //   263: ldc_w 651534815
    //   266: ldc_w -956915968
    //   269: iadd
    //   270: iand
    //   271: ldc_w -2095903760
    //   274: ixor
    //   275: istore_3
    //   276: goto -> 183
    // Exception table:
    //   from	to	target	type
    //   3	36	114	java/lang/InterruptedException
  }
  
  public void sws() {
    // Byte code:
    //   0: goto -> 61
    //   3: ldc_w 1081055831
    //   6: ldc_w -2113123974
    //   9: imul
    //   10: ldc_w -1607480981
    //   13: ixor
    //   14: istore_2
    //   15: goto -> 71
    //   18: goto -> 60
    //   21: aload_0
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/io/RandomAccessFile;
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   32: goto -> 35
    //   35: ldc_w -1469456580
    //   38: ldc_w -1095134126
    //   41: iadd
    //   42: ldc_w 1464524523
    //   45: ixor
    //   46: istore_2
    //   47: goto -> 71
    //   50: astore_1
    //   51: aload_1
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   57: goto -> 60
    //   60: return
    //   61: ldc_w 1084114957
    //   64: istore_2
    //   65: goto -> 68
    //   68: goto -> 3
    //   71: iload_2
    //   72: ldc_w 1661119230
    //   75: iadd
    //   76: ldc_w 1221392121
    //   79: isub
    //   80: ldc_w 1650398864
    //   83: isub
    //   84: ldc_w 72241894
    //   87: ixor
    //   88: ldc_w 839456827
    //   91: ixor
    //   92: ldc_w 1555380167
    //   95: iadd
    //   96: lookupswitch default -> 21, -1732464618 -> 21, 985413582 -> 18
    // Exception table:
    //   from	to	target	type
    //   3	35	50	java/io/IOException
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 279
    //   3: ishr
    //   4: swap
    //   5: iconst_3
    //   6: goto -> 9
    //   9: ishl
    //   10: ior
    //   11: goto -> 814
    //   14: iadd
    //   15: goto -> 1307
    //   18: iand
    //   19: goto -> 1412
    //   22: if_icmpge -> 788
    //   25: goto -> 531
    //   28: sipush #245
    //   31: goto -> 894
    //   34: iadd
    //   35: goto -> 748
    //   38: isub
    //   39: goto -> 1438
    //   42: dup
    //   43: goto -> 677
    //   46: pop
    //   47: goto -> 983
    //   50: aload_0
    //   51: aload #7
    //   53: aload #5
    //   55: aload #6
    //   57: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   60: goto -> 557
    //   63: iadd
    //   64: goto -> 73
    //   67: ldc_w 560416650
    //   70: goto -> 759
    //   73: ldc_w 1956290569
    //   76: goto -> 334
    //   79: ixor
    //   80: goto -> 1456
    //   83: dup2
    //   84: goto -> 129
    //   87: ixor
    //   88: goto -> 605
    //   91: isub
    //   92: goto -> 373
    //   95: ishl
    //   96: goto -> 1380
    //   99: iadd
    //   100: goto -> 432
    //   103: iconst_0
    //   104: goto -> 601
    //   107: ior
    //   108: goto -> 956
    //   111: sipush #213
    //   114: goto -> 1452
    //   117: ldc_w -1844809431
    //   120: goto -> 18
    //   123: ldc_w 1605310828
    //   126: goto -> 888
    //   129: if_icmpge -> 915
    //   132: goto -> 473
    //   135: ldc_w 65532
    //   138: goto -> 1448
    //   141: iand
    //   142: goto -> 462
    //   145: dup
    //   146: ldc_w 65534
    //   149: goto -> 368
    //   152: iadd
    //   153: goto -> 845
    //   156: ldc_w 65534
    //   159: goto -> 141
    //   162: ishr
    //   163: swap
    //   164: bipush #14
    //   166: goto -> 300
    //   169: lookupswitch default -> 400, 44013819 -> 50, 135850341 -> 1046, 327488061 -> 289, 1115264660 -> 1191, 1437738592 -> 1191
    //   220: dup2
    //   221: invokevirtual charAt : (I)C
    //   224: goto -> 396
    //   227: dup
    //   228: ldc_w 65535
    //   231: goto -> 1167
    //   234: ixor
    //   235: goto -> 1131
    //   238: ixor
    //   239: goto -> 882
    //   242: ldc_w -1825515453
    //   245: goto -> 264
    //   248: ldc_w 2014111500
    //   251: goto -> 576
    //   254: swap
    //   255: aastore
    //   256: goto -> 1072
    //   259: ishl
    //   260: ior
    //   261: goto -> 951
    //   264: ldc_w -1066475403
    //   267: iadd
    //   268: goto -> 1159
    //   271: ixor
    //   272: goto -> 671
    //   275: ior
    //   276: goto -> 111
    //   279: goto -> 831
    //   282: dup
    //   283: ldc_w 65504
    //   286: goto -> 865
    //   289: aload_0
    //   290: aload #7
    //   292: aload #6
    //   294: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   297: goto -> 557
    //   300: ishl
    //   301: goto -> 484
    //   304: ldc_w 1583636339
    //   307: goto -> 580
    //   310: bipush #50
    //   312: goto -> 1270
    //   315: goto -> 1412
    //   318: bipush #25
    //   320: goto -> 234
    //   323: swap
    //   324: bipush #14
    //   326: ishl
    //   327: goto -> 729
    //   330: iand
    //   331: goto -> 1310
    //   334: ixor
    //   335: goto -> 808
    //   338: ldc_w 973802579
    //   341: goto -> 362
    //   344: ldc_w 1175900871
    //   347: goto -> 1444
    //   350: ior
    //   351: goto -> 1296
    //   354: iconst_0
    //   355: goto -> 107
    //   358: ixor
    //   359: goto -> 535
    //   362: ldc_w 1549192802
    //   365: goto -> 1208
    //   368: iand
    //   369: iconst_1
    //   370: goto -> 550
    //   373: ldc_w 1396006178
    //   376: goto -> 152
    //   379: ldc_w 557996158
    //   382: goto -> 878
    //   385: dup2_x2
    //   386: pop2
    //   387: dup2_x2
    //   388: dup2_x1
    //   389: pop2
    //   390: invokevirtual setCharAt : (IC)V
    //   393: goto -> 515
    //   396: dup
    //   397: goto -> 771
    //   400: new java/lang/UnsupportedOperationException
    //   403: dup
    //   404: ldc_w 'Unsupported handle type!'
    //   407: invokespecial <init> : (Ljava/lang/String;)V
    //   410: athrow
    //   411: ishl
    //   412: ior
    //   413: goto -> 1405
    //   416: ishr
    //   417: goto -> 1142
    //   420: dup
    //   421: goto -> 1083
    //   424: iadd
    //   425: goto -> 344
    //   428: iadd
    //   429: goto -> 315
    //   432: ldc_w 1764126572
    //   435: goto -> 1079
    //   438: ldc_w 1284388765
    //   441: goto -> 91
    //   444: ldc_w 401722718
    //   447: goto -> 1163
    //   450: ixor
    //   451: goto -> 304
    //   454: ior
    //   455: goto -> 946
    //   458: iand
    //   459: goto -> 1015
    //   462: iconst_1
    //   463: goto -> 477
    //   466: dup2
    //   467: invokevirtual charAt : (I)C
    //   470: goto -> 752
    //   473: pop
    //   474: goto -> 970
    //   477: ishr
    //   478: swap
    //   479: bipush #15
    //   481: goto -> 1026
    //   484: ior
    //   485: goto -> 310
    //   488: getstatic mn.qjb : [Ljava/lang/invoke/MethodHandle;
    //   491: iload #10
    //   493: goto -> 1030
    //   496: if_icmpge -> 689
    //   499: goto -> 523
    //   502: ldc_w 1366188349
    //   505: goto -> 1401
    //   508: ishr
    //   509: swap
    //   510: bipush #13
    //   512: goto -> 902
    //   515: pop
    //   516: goto -> 338
    //   519: ishl
    //   520: goto -> 275
    //   523: pop
    //   524: goto -> 466
    //   527: ixor
    //   528: goto -> 1179
    //   531: pop
    //   532: goto -> 220
    //   535: ldc_w 2018104303
    //   538: goto -> 640
    //   541: bipush #12
    //   543: goto -> 911
    //   546: i2c
    //   547: goto -> 1434
    //   550: ishr
    //   551: swap
    //   552: bipush #15
    //   554: goto -> 411
    //   557: dup
    //   558: getstatic mn.qjb : [Ljava/lang/invoke/MethodHandle;
    //   561: swap
    //   562: iload #10
    //   564: goto -> 1384
    //   567: iand
    //   568: iconst_0
    //   569: goto -> 1322
    //   572: aaload
    //   573: goto -> 1065
    //   576: isub
    //   577: goto -> 1036
    //   580: ixor
    //   581: goto -> 379
    //   584: sipush #237
    //   587: ixor
    //   588: goto -> 282
    //   591: ishr
    //   592: swap
    //   593: bipush #16
    //   595: goto -> 666
    //   598: goto -> 1353
    //   601: ior
    //   602: goto -> 117
    //   605: ldc_w 557996158
    //   608: goto -> 821
    //   611: ishr
    //   612: swap
    //   613: bipush #11
    //   615: goto -> 259
    //   618: isub
    //   619: goto -> 622
    //   622: sipush #153
    //   625: goto -> 1150
    //   628: iconst_1
    //   629: goto -> 1088
    //   632: iand
    //   633: goto -> 628
    //   636: iadd
    //   637: goto -> 1116
    //   640: ixor
    //   641: goto -> 859
    //   644: iconst_4
    //   645: goto -> 458
    //   648: ldc_w 336036295
    //   651: goto -> 1204
    //   654: dup
    //   655: goto -> 742
    //   658: iadd
    //   659: goto -> 354
    //   662: isub
    //   663: goto -> 103
    //   666: ishl
    //   667: ior
    //   668: goto -> 1290
    //   671: ldc_w 506331201
    //   674: goto -> 424
    //   677: ldc_w 65408
    //   680: goto -> 851
    //   683: ldc_w 1583636339
    //   686: goto -> 87
    //   689: pop2
    //   690: invokevirtual toString : ()Ljava/lang/String;
    //   693: ldc mn
    //   695: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   698: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   701: astore #6
    //   703: aload_3
    //   704: iconst_3
    //   705: aaload
    //   706: checkcast java/lang/String
    //   709: new java/lang/StringBuilder
    //   712: dup
    //   713: dup2_x1
    //   714: pop2
    //   715: invokespecial <init> : (Ljava/lang/String;)V
    //   718: ldc_w -1146676338
    //   721: goto -> 242
    //   724: iconst_0
    //   725: ishr
    //   726: goto -> 1329
    //   729: ior
    //   730: goto -> 942
    //   733: iconst_2
    //   734: ishr
    //   735: goto -> 323
    //   738: dup2
    //   739: goto -> 496
    //   742: ldc_w 65534
    //   745: goto -> 632
    //   748: i2c
    //   749: goto -> 962
    //   752: sipush #187
    //   755: iadd
    //   756: goto -> 227
    //   759: ixor
    //   760: goto -> 438
    //   763: iconst_2
    //   764: goto -> 162
    //   767: dup2
    //   768: goto -> 22
    //   771: ldc_w 65532
    //   774: iand
    //   775: goto -> 733
    //   778: ixor
    //   779: goto -> 42
    //   782: iand
    //   783: bipush #13
    //   785: goto -> 3
    //   788: pop2
    //   789: invokevirtual toString : ()Ljava/lang/String;
    //   792: iconst_0
    //   793: ldc mn
    //   795: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   798: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   801: astore #7
    //   803: iload #4
    //   805: goto -> 502
    //   808: ldc_w 1860756313
    //   811: goto -> 358
    //   814: dup
    //   815: ldc_w 65535
    //   818: goto -> 567
    //   821: iadd
    //   822: goto -> 1347
    //   825: ldc_w -535465358
    //   828: goto -> 662
    //   831: aload_3
    //   832: iconst_4
    //   833: aaload
    //   834: checkcast java/lang/Integer
    //   837: invokevirtual intValue : ()I
    //   840: istore #10
    //   842: goto -> 488
    //   845: ldc_w 338465229
    //   848: goto -> 238
    //   851: iand
    //   852: goto -> 906
    //   855: iadd
    //   856: goto -> 1106
    //   859: ldc_w 1099343395
    //   862: goto -> 1245
    //   865: iand
    //   866: iconst_5
    //   867: goto -> 611
    //   870: i2c
    //   871: goto -> 1274
    //   874: dup
    //   875: goto -> 1427
    //   878: iadd
    //   879: goto -> 248
    //   882: ldc_w 1120241336
    //   885: goto -> 63
    //   888: ldc_w -358904887
    //   891: goto -> 658
    //   894: isub
    //   895: goto -> 1154
    //   898: ixor
    //   899: goto -> 654
    //   902: ishl
    //   903: goto -> 1146
    //   906: bipush #7
    //   908: goto -> 1238
    //   911: isub
    //   912: goto -> 546
    //   915: pop2
    //   916: invokevirtual toString : ()Ljava/lang/String;
    //   919: astore #5
    //   921: aload_3
    //   922: iconst_2
    //   923: aaload
    //   924: checkcast java/lang/String
    //   927: new java/lang/StringBuilder
    //   930: dup
    //   931: dup2_x1
    //   932: pop2
    //   933: invokespecial <init> : (Ljava/lang/String;)V
    //   936: ldc_w 231111474
    //   939: goto -> 825
    //   942: dup
    //   943: goto -> 135
    //   946: bipush #11
    //   948: goto -> 898
    //   951: iconst_5
    //   952: iadd
    //   953: goto -> 870
    //   956: ldc_w -1584135543
    //   959: goto -> 1462
    //   962: dup
    //   963: goto -> 385
    //   966: iand
    //   967: goto -> 1353
    //   970: dup2
    //   971: invokevirtual charAt : (I)C
    //   974: goto -> 874
    //   977: ldc_w 535604548
    //   980: goto -> 271
    //   983: aload_3
    //   984: iconst_0
    //   985: aaload
    //   986: checkcast java/lang/Integer
    //   989: invokevirtual intValue : ()I
    //   992: istore #4
    //   994: aload_3
    //   995: iconst_1
    //   996: aaload
    //   997: checkcast java/lang/String
    //   1000: new java/lang/StringBuilder
    //   1003: dup
    //   1004: dup2_x1
    //   1005: pop2
    //   1006: invokespecial <init> : (Ljava/lang/String;)V
    //   1009: ldc_w -621213506
    //   1012: goto -> 1185
    //   1015: swap
    //   1016: dup
    //   1017: invokevirtual length : ()I
    //   1020: swap
    //   1021: dup_x2
    //   1022: pop
    //   1023: goto -> 83
    //   1026: ishl
    //   1027: goto -> 454
    //   1030: ldc_w 1341720121
    //   1033: goto -> 38
    //   1036: ldc_w 1658451845
    //   1039: goto -> 1249
    //   1042: ixor
    //   1043: goto -> 28
    //   1046: aload_0
    //   1047: aload #7
    //   1049: aload #5
    //   1051: aload #6
    //   1053: ldc mn
    //   1055: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1058: goto -> 557
    //   1061: isub
    //   1062: goto -> 444
    //   1065: dup
    //   1066: ifnonnull -> 557
    //   1069: goto -> 46
    //   1072: aload_2
    //   1073: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1076: goto -> 1228
    //   1079: ixor
    //   1080: goto -> 1136
    //   1083: ldc 65528
    //   1085: goto -> 330
    //   1088: ishr
    //   1089: swap
    //   1090: bipush #15
    //   1092: goto -> 95
    //   1095: ishl
    //   1096: ior
    //   1097: goto -> 145
    //   1100: iand
    //   1101: bipush #15
    //   1103: goto -> 1216
    //   1106: ldc_w 1175900871
    //   1109: goto -> 450
    //   1112: dup
    //   1113: goto -> 156
    //   1116: sipush #130
    //   1119: goto -> 1042
    //   1122: ixor
    //   1123: goto -> 977
    //   1126: ishl
    //   1127: ior
    //   1128: goto -> 584
    //   1131: bipush #71
    //   1133: goto -> 34
    //   1136: ldc_w 535604548
    //   1139: goto -> 79
    //   1142: iconst_0
    //   1143: goto -> 1286
    //   1146: ior
    //   1147: goto -> 541
    //   1150: isub
    //   1151: goto -> 1112
    //   1154: bipush #40
    //   1156: goto -> 778
    //   1159: iadd
    //   1160: goto -> 1423
    //   1163: iadd
    //   1164: goto -> 1374
    //   1167: iand
    //   1168: iconst_0
    //   1169: goto -> 591
    //   1172: ldc_w 1818833642
    //   1175: ishl
    //   1176: goto -> 1336
    //   1179: sipush #193
    //   1182: goto -> 636
    //   1185: ldc_w -1722038405
    //   1188: goto -> 416
    //   1191: aload_0
    //   1192: aload #7
    //   1194: aload #5
    //   1196: aload #6
    //   1198: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1201: goto -> 557
    //   1204: ixor
    //   1205: goto -> 1397
    //   1208: imul
    //   1209: goto -> 648
    //   1212: isub
    //   1213: goto -> 1301
    //   1216: ishr
    //   1217: swap
    //   1218: iconst_1
    //   1219: goto -> 1095
    //   1222: ldc_w 752761989
    //   1225: goto -> 1172
    //   1228: astore_0
    //   1229: new java/lang/invoke/MutableCallSite
    //   1232: dup
    //   1233: aload_0
    //   1234: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1237: areturn
    //   1238: ishr
    //   1239: swap
    //   1240: bipush #9
    //   1242: goto -> 519
    //   1245: iadd
    //   1246: goto -> 169
    //   1249: isub
    //   1250: goto -> 572
    //   1253: dup2_x2
    //   1254: pop2
    //   1255: dup2_x2
    //   1256: dup2_x1
    //   1257: pop2
    //   1258: invokevirtual setCharAt : (IC)V
    //   1261: goto -> 1314
    //   1264: ldc_w 545327896
    //   1267: goto -> 966
    //   1270: ixor
    //   1271: goto -> 1368
    //   1274: dup
    //   1275: dup2_x2
    //   1276: pop2
    //   1277: dup2_x2
    //   1278: dup2_x1
    //   1279: pop2
    //   1280: invokevirtual setCharAt : (IC)V
    //   1283: goto -> 1343
    //   1286: ior
    //   1287: goto -> 644
    //   1290: bipush #90
    //   1292: iadd
    //   1293: goto -> 1390
    //   1296: bipush #22
    //   1298: goto -> 527
    //   1301: ldc_w 1658451845
    //   1304: goto -> 1364
    //   1307: goto -> 1015
    //   1310: iconst_3
    //   1311: goto -> 508
    //   1314: pop
    //   1315: goto -> 123
    //   1318: ior
    //   1319: goto -> 1264
    //   1322: ishr
    //   1323: swap
    //   1324: bipush #16
    //   1326: goto -> 1126
    //   1329: swap
    //   1330: bipush #16
    //   1332: ishl
    //   1333: goto -> 350
    //   1336: ldc_w 2029130753
    //   1339: ixor
    //   1340: goto -> 428
    //   1343: pop
    //   1344: goto -> 1222
    //   1347: ldc_w 2014111500
    //   1350: goto -> 1212
    //   1353: swap
    //   1354: dup
    //   1355: invokevirtual length : ()I
    //   1358: swap
    //   1359: dup_x2
    //   1360: pop
    //   1361: goto -> 767
    //   1364: isub
    //   1365: goto -> 254
    //   1368: sipush #192
    //   1371: goto -> 618
    //   1374: ldc_w 1764126572
    //   1377: goto -> 1122
    //   1380: ior
    //   1381: goto -> 318
    //   1384: ldc_w 1341720121
    //   1387: goto -> 1061
    //   1390: dup
    //   1391: ldc_w 32768
    //   1394: goto -> 1100
    //   1397: iadd
    //   1398: goto -> 598
    //   1401: ixor
    //   1402: goto -> 67
    //   1405: dup
    //   1406: ldc_w 57344
    //   1409: goto -> 782
    //   1412: swap
    //   1413: dup
    //   1414: invokevirtual length : ()I
    //   1417: swap
    //   1418: dup_x2
    //   1419: pop
    //   1420: goto -> 738
    //   1423: iconst_0
    //   1424: goto -> 1318
    //   1427: ldc_w 65535
    //   1430: iand
    //   1431: goto -> 724
    //   1434: dup
    //   1435: goto -> 1253
    //   1438: ldc_w 401722718
    //   1441: goto -> 99
    //   1444: ixor
    //   1445: goto -> 683
    //   1448: iand
    //   1449: goto -> 763
    //   1452: isub
    //   1453: goto -> 420
    //   1456: ldc_w 506331201
    //   1459: goto -> 855
    //   1462: iand
    //   1463: goto -> 14
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 776
    //   3: dup
    //   4: dup2_x2
    //   5: pop2
    //   6: dup2_x2
    //   7: dup2_x1
    //   8: pop2
    //   9: invokevirtual setCharAt : (IC)V
    //   12: goto -> 484
    //   15: ixor
    //   16: goto -> 1048
    //   19: ldc_w 1186007177
    //   22: goto -> 271
    //   25: ldc_w 464511601
    //   28: goto -> 328
    //   31: ixor
    //   32: goto -> 627
    //   35: ldc_w 76594904
    //   38: goto -> 41
    //   41: iadd
    //   42: goto -> 1142
    //   45: ior
    //   46: goto -> 872
    //   49: ishl
    //   50: ior
    //   51: goto -> 342
    //   54: sipush #141
    //   57: isub
    //   58: goto -> 835
    //   61: ior
    //   62: goto -> 81
    //   65: ldc_w 682343274
    //   68: goto -> 167
    //   71: ldc_w 1691458109
    //   74: goto -> 646
    //   77: ishl
    //   78: goto -> 45
    //   81: i2c
    //   82: goto -> 3
    //   85: isub
    //   86: goto -> 1423
    //   89: iushr
    //   90: goto -> 1347
    //   93: isub
    //   94: goto -> 766
    //   97: iadd
    //   98: goto -> 562
    //   101: iconst_0
    //   102: istore #11
    //   104: aload_3
    //   105: iconst_4
    //   106: aaload
    //   107: checkcast java/lang/Integer
    //   110: invokevirtual intValue : ()I
    //   113: istore #10
    //   115: goto -> 1255
    //   118: ishr
    //   119: swap
    //   120: bipush #9
    //   122: goto -> 1437
    //   125: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   128: goto -> 1237
    //   131: ldc_w 2057929678
    //   134: goto -> 259
    //   137: dup2
    //   138: invokevirtual charAt : (I)C
    //   141: goto -> 348
    //   144: isub
    //   145: goto -> 772
    //   148: dup
    //   149: iconst_0
    //   150: goto -> 541
    //   153: pop
    //   154: goto -> 227
    //   157: ixor
    //   158: goto -> 422
    //   161: ishr
    //   162: swap
    //   163: iconst_2
    //   164: goto -> 49
    //   167: ixor
    //   168: goto -> 519
    //   171: isub
    //   172: goto -> 917
    //   175: nop
    //   176: nop
    //   177: nop
    //   178: nop
    //   179: nop
    //   180: athrow
    //   181: ior
    //   182: goto -> 1293
    //   185: ldc_w 464511601
    //   188: goto -> 93
    //   191: ldc_w 65408
    //   194: goto -> 532
    //   197: iconst_0
    //   198: goto -> 1222
    //   201: pop
    //   202: goto -> 525
    //   205: ldc_w -187820948
    //   208: goto -> 279
    //   211: isub
    //   212: goto -> 418
    //   215: dup
    //   216: ldc_w 49152
    //   219: goto -> 853
    //   222: ishl
    //   223: ior
    //   224: goto -> 292
    //   227: dup2
    //   228: invokevirtual charAt : (I)C
    //   231: goto -> 441
    //   234: ldc_w 386971190
    //   237: goto -> 320
    //   240: goto -> 627
    //   243: iushr
    //   244: goto -> 1126
    //   247: dup
    //   248: goto -> 842
    //   251: aaload
    //   252: goto -> 904
    //   255: iconst_5
    //   256: goto -> 1188
    //   259: iadd
    //   260: goto -> 304
    //   263: isub
    //   264: goto -> 1175
    //   267: ior
    //   268: goto -> 336
    //   271: isub
    //   272: goto -> 1105
    //   275: isub
    //   276: goto -> 1005
    //   279: isub
    //   280: goto -> 1433
    //   283: ior
    //   284: goto -> 1298
    //   287: bipush #14
    //   289: goto -> 693
    //   292: sipush #223
    //   295: iadd
    //   296: goto -> 1384
    //   299: bipush #7
    //   301: goto -> 701
    //   304: ldc_w 76594904
    //   307: goto -> 1171
    //   310: ixor
    //   311: goto -> 980
    //   314: bipush #16
    //   316: ishr
    //   317: goto -> 1353
    //   320: isub
    //   321: goto -> 25
    //   324: isub
    //   325: goto -> 1201
    //   328: isub
    //   329: goto -> 1207
    //   332: i2c
    //   333: goto -> 927
    //   336: sipush #179
    //   339: goto -> 85
    //   342: bipush #75
    //   344: ixor
    //   345: goto -> 897
    //   348: dup
    //   349: goto -> 1263
    //   352: ldc_w 1393614625
    //   355: ishl
    //   356: goto -> 1245
    //   359: iand
    //   360: goto -> 1343
    //   363: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   366: goto -> 1237
    //   369: ishl
    //   370: goto -> 61
    //   373: pop2
    //   374: invokevirtual toString : ()Ljava/lang/String;
    //   377: iconst_0
    //   378: ldc mn
    //   380: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   383: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   386: astore #6
    //   388: aload_3
    //   389: iconst_3
    //   390: aaload
    //   391: checkcast java/lang/String
    //   394: new java/lang/StringBuilder
    //   397: dup
    //   398: dup2_x1
    //   399: pop2
    //   400: invokespecial <init> : (Ljava/lang/String;)V
    //   403: ldc_w 544787952
    //   406: goto -> 1111
    //   409: pop
    //   410: goto -> 137
    //   413: bipush #7
    //   415: goto -> 1363
    //   418: dup
    //   419: goto -> 607
    //   422: bipush #111
    //   424: goto -> 1138
    //   427: dup2
    //   428: goto -> 1042
    //   431: ldc_w 57344
    //   434: goto -> 817
    //   437: iadd
    //   438: goto -> 131
    //   441: dup
    //   442: goto -> 506
    //   445: ldc_w -1317946441
    //   448: goto -> 243
    //   451: iadd
    //   452: goto -> 1378
    //   455: ishl
    //   456: ior
    //   457: goto -> 54
    //   460: ldc_w 359701242
    //   463: goto -> 991
    //   466: ldc_w 1687985517
    //   469: goto -> 735
    //   472: ishr
    //   473: swap
    //   474: iconst_3
    //   475: goto -> 1268
    //   478: ishr
    //   479: swap
    //   480: iconst_0
    //   481: goto -> 536
    //   484: pop
    //   485: goto -> 760
    //   488: isub
    //   489: goto -> 972
    //   492: dup
    //   493: goto -> 1031
    //   496: ldc_w 2088557002
    //   499: goto -> 275
    //   502: ior
    //   503: goto -> 287
    //   506: ldc_w 65534
    //   509: iand
    //   510: goto -> 1217
    //   513: ldc_w 65504
    //   516: goto -> 638
    //   519: ldc_w 1687985517
    //   522: goto -> 739
    //   525: dup2
    //   526: invokevirtual charAt : (I)C
    //   529: goto -> 582
    //   532: iand
    //   533: goto -> 413
    //   536: ishl
    //   537: ior
    //   538: goto -> 1226
    //   541: iand
    //   542: bipush #16
    //   544: goto -> 478
    //   547: ishr
    //   548: swap
    //   549: bipush #16
    //   551: goto -> 77
    //   554: ixor
    //   555: goto -> 197
    //   558: iand
    //   559: goto -> 642
    //   562: goto -> 980
    //   565: swap
    //   566: dup
    //   567: invokevirtual length : ()I
    //   570: swap
    //   571: dup_x2
    //   572: pop
    //   573: goto -> 427
    //   576: if_icmpge -> 373
    //   579: goto -> 153
    //   582: sipush #225
    //   585: iadd
    //   586: goto -> 995
    //   589: ldc_w 1070742978
    //   592: goto -> 324
    //   595: bipush #21
    //   597: goto -> 883
    //   600: ishr
    //   601: swap
    //   602: bipush #10
    //   604: goto -> 222
    //   607: ldc_w 65535
    //   610: goto -> 558
    //   613: dup
    //   614: goto -> 431
    //   617: ldc_w 65408
    //   620: goto -> 1374
    //   623: ixor
    //   624: goto -> 466
    //   627: swap
    //   628: dup
    //   629: invokevirtual length : ()I
    //   632: swap
    //   633: dup_x2
    //   634: pop
    //   635: goto -> 1023
    //   638: iand
    //   639: goto -> 255
    //   642: iconst_0
    //   643: goto -> 547
    //   646: iadd
    //   647: goto -> 1287
    //   650: ishl
    //   651: goto -> 502
    //   654: astore_0
    //   655: new java/lang/invoke/MutableCallSite
    //   658: dup
    //   659: aload_0
    //   660: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   663: areturn
    //   664: pop2
    //   665: invokevirtual toString : ()Ljava/lang/String;
    //   668: ldc mn
    //   670: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   673: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   676: invokevirtual returnType : ()Ljava/lang/Class;
    //   679: astore #7
    //   681: aload_0
    //   682: aload #6
    //   684: aload #5
    //   686: aload #7
    //   688: iload #4
    //   690: goto -> 460
    //   693: ixor
    //   694: goto -> 595
    //   697: iadd
    //   698: goto -> 240
    //   701: ishr
    //   702: swap
    //   703: bipush #9
    //   705: goto -> 650
    //   708: bipush #7
    //   710: goto -> 1152
    //   713: ldc_w 2127416593
    //   716: goto -> 352
    //   719: pop
    //   720: goto -> 713
    //   723: swap
    //   724: bipush #15
    //   726: ishl
    //   727: ior
    //   728: goto -> 148
    //   731: isub
    //   732: goto -> 931
    //   735: ixor
    //   736: goto -> 1159
    //   739: ixor
    //   740: goto -> 891
    //   743: ior
    //   744: goto -> 1015
    //   747: dup
    //   748: getstatic mn.qjb : [Ljava/lang/invoke/MethodHandle;
    //   751: swap
    //   752: iload #10
    //   754: goto -> 1085
    //   757: goto -> 1391
    //   760: ldc_w -2048196746
    //   763: goto -> 445
    //   766: ldc_w 1817530068
    //   769: goto -> 1069
    //   772: i2c
    //   773: goto -> 247
    //   776: goto -> 101
    //   779: iand
    //   780: bipush #7
    //   782: goto -> 118
    //   785: dup2
    //   786: goto -> 576
    //   789: iand
    //   790: bipush #15
    //   792: goto -> 1337
    //   795: ldc_w 386971190
    //   798: goto -> 1081
    //   801: dup2_x2
    //   802: pop2
    //   803: dup2_x2
    //   804: dup2_x1
    //   805: pop2
    //   806: invokevirtual setCharAt : (IC)V
    //   809: goto -> 719
    //   812: swap
    //   813: aastore
    //   814: goto -> 1181
    //   817: iand
    //   818: goto -> 1282
    //   821: ldc_w -130644064
    //   824: goto -> 1331
    //   827: iadd
    //   828: goto -> 589
    //   831: pop
    //   832: goto -> 757
    //   835: sipush #237
    //   838: ixor
    //   839: goto -> 332
    //   842: dup2_x2
    //   843: pop2
    //   844: dup2_x2
    //   845: dup2_x1
    //   846: pop2
    //   847: invokevirtual setCharAt : (IC)V
    //   850: goto -> 976
    //   853: iand
    //   854: bipush #14
    //   856: goto -> 161
    //   859: ldc_w 1920138983
    //   862: goto -> 1213
    //   865: iadd
    //   866: goto -> 234
    //   869: goto -> 565
    //   872: bipush #7
    //   874: goto -> 157
    //   877: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   880: goto -> 1237
    //   883: isub
    //   884: goto -> 1233
    //   887: ishl
    //   888: goto -> 267
    //   891: ldc_w 426272953
    //   894: goto -> 1359
    //   897: dup
    //   898: ldc_w 32768
    //   901: goto -> 789
    //   904: dup
    //   905: ifnonnull -> 1237
    //   908: goto -> 831
    //   911: ldc_w 2025805238
    //   914: goto -> 1272
    //   917: ldc_w 1278411159
    //   920: goto -> 1027
    //   923: iadd
    //   924: goto -> 71
    //   927: dup
    //   928: goto -> 801
    //   931: lookupswitch default -> 1115, 140519987 -> 363, 408760601 -> 1132, 1115265431 -> 877, 1500681359 -> 125
    //   972: iconst_1
    //   973: goto -> 283
    //   976: pop
    //   977: goto -> 821
    //   980: swap
    //   981: dup
    //   982: invokevirtual length : ()I
    //   985: swap
    //   986: dup_x2
    //   987: pop
    //   988: goto -> 785
    //   991: ixor
    //   992: goto -> 859
    //   995: dup
    //   996: goto -> 617
    //   999: sipush #676
    //   1002: goto -> 310
    //   1005: ldc_w 1389584260
    //   1008: goto -> 731
    //   1011: iadd
    //   1012: goto -> 35
    //   1015: dup
    //   1016: goto -> 513
    //   1019: ior
    //   1020: goto -> 1165
    //   1023: dup2
    //   1024: goto -> 1091
    //   1027: iadd
    //   1028: goto -> 496
    //   1031: ldc_w 65408
    //   1034: goto -> 1370
    //   1037: bipush #61
    //   1039: goto -> 1065
    //   1042: if_icmpge -> 1304
    //   1045: goto -> 409
    //   1048: bipush #65
    //   1050: goto -> 554
    //   1053: ldc_w 1390101097
    //   1056: goto -> 451
    //   1059: iand
    //   1060: bipush #6
    //   1062: goto -> 600
    //   1065: iadd
    //   1066: goto -> 492
    //   1069: iadd
    //   1070: goto -> 251
    //   1073: ixor
    //   1074: goto -> 697
    //   1077: iadd
    //   1078: goto -> 1037
    //   1081: isub
    //   1082: goto -> 185
    //   1085: ldc_w 1390101097
    //   1088: goto -> 923
    //   1091: if_icmpge -> 664
    //   1094: goto -> 201
    //   1097: ior
    //   1098: goto -> 1195
    //   1101: ishl
    //   1102: goto -> 743
    //   1105: ldc_w 1890014765
    //   1108: goto -> 263
    //   1111: dup
    //   1112: goto -> 89
    //   1115: new java/lang/UnsupportedOperationException
    //   1118: dup
    //   1119: ldc_w 'Unsupported handle type!'
    //   1122: invokespecial <init> : (Ljava/lang/String;)V
    //   1125: athrow
    //   1126: sipush #266
    //   1129: goto -> 1073
    //   1132: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1135: goto -> 1237
    //   1138: iadd
    //   1139: goto -> 613
    //   1142: ldc_w 682343274
    //   1145: goto -> 623
    //   1148: iand
    //   1149: goto -> 565
    //   1152: ishr
    //   1153: swap
    //   1154: bipush #9
    //   1156: goto -> 1101
    //   1159: ldc_w 426272953
    //   1162: goto -> 865
    //   1165: sipush #174
    //   1168: goto -> 211
    //   1171: iadd
    //   1172: goto -> 65
    //   1175: ldc_w 2131485694
    //   1178: goto -> 827
    //   1181: aload_2
    //   1182: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1185: goto -> 654
    //   1188: ishr
    //   1189: swap
    //   1190: bipush #11
    //   1192: goto -> 369
    //   1195: ldc_w 83887872
    //   1198: goto -> 1148
    //   1201: ldc_w 821791813
    //   1204: goto -> 171
    //   1207: ldc_w 1817530068
    //   1210: goto -> 1429
    //   1213: iadd
    //   1214: goto -> 19
    //   1217: iconst_1
    //   1218: ishr
    //   1219: goto -> 723
    //   1222: isub
    //   1223: goto -> 1276
    //   1226: dup
    //   1227: ldc_w 65472
    //   1230: goto -> 1059
    //   1233: dup
    //   1234: goto -> 191
    //   1237: iload #11
    //   1239: ifeq -> 747
    //   1242: goto -> 1252
    //   1245: ldc_w -40134109
    //   1248: ixor
    //   1249: goto -> 97
    //   1252: goto -> 1181
    //   1255: getstatic mn.qjb : [Ljava/lang/invoke/MethodHandle;
    //   1258: iload #10
    //   1260: goto -> 1053
    //   1263: iconst_0
    //   1264: iand
    //   1265: goto -> 314
    //   1268: ishl
    //   1269: goto -> 181
    //   1272: iushr
    //   1273: goto -> 999
    //   1276: sipush #237
    //   1279: goto -> 144
    //   1282: bipush #13
    //   1284: goto -> 472
    //   1287: ldc_w 2057929678
    //   1290: goto -> 1011
    //   1293: bipush #53
    //   1295: goto -> 15
    //   1298: ldc_w -2126740575
    //   1301: goto -> 359
    //   1304: pop2
    //   1305: invokevirtual toString : ()Ljava/lang/String;
    //   1308: astore #5
    //   1310: aload_3
    //   1311: iconst_2
    //   1312: aaload
    //   1313: checkcast java/lang/String
    //   1316: new java/lang/StringBuilder
    //   1319: dup
    //   1320: dup2_x1
    //   1321: pop2
    //   1322: invokespecial <init> : (Ljava/lang/String;)V
    //   1325: ldc_w -1456681676
    //   1328: goto -> 911
    //   1331: ldc_w 2104893334
    //   1334: goto -> 488
    //   1337: ishr
    //   1338: swap
    //   1339: iconst_1
    //   1340: goto -> 455
    //   1343: iadd
    //   1344: goto -> 869
    //   1347: sipush #8312
    //   1350: goto -> 31
    //   1353: swap
    //   1354: iconst_0
    //   1355: ishl
    //   1356: goto -> 1019
    //   1359: iadd
    //   1360: goto -> 795
    //   1363: ishr
    //   1364: swap
    //   1365: bipush #9
    //   1367: goto -> 887
    //   1370: iand
    //   1371: goto -> 708
    //   1374: iand
    //   1375: goto -> 299
    //   1378: ldc_w 1691458109
    //   1381: goto -> 437
    //   1384: dup
    //   1385: ldc_w 65408
    //   1388: goto -> 779
    //   1391: aload_3
    //   1392: iconst_0
    //   1393: aaload
    //   1394: checkcast java/lang/Integer
    //   1397: invokevirtual intValue : ()I
    //   1400: istore #4
    //   1402: aload_3
    //   1403: iconst_1
    //   1404: aaload
    //   1405: checkcast java/lang/String
    //   1408: new java/lang/StringBuilder
    //   1411: dup
    //   1412: dup2_x1
    //   1413: pop2
    //   1414: invokespecial <init> : (Ljava/lang/String;)V
    //   1417: ldc_w 1865256155
    //   1420: goto -> 205
    //   1423: sipush #196
    //   1426: goto -> 1077
    //   1429: iadd
    //   1430: goto -> 812
    //   1433: iconst_0
    //   1434: goto -> 1097
    //   1437: ishl
    //   1438: ior
    //   1439: goto -> 215
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\mn.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */