import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;
import org.lwjgl.BufferUtils;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;

public class e {
  public static byte[] txl(InputStream paramInputStream) {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual readAllBytes : ()[B
    //   4: areturn
    //   5: astore_1
    //   6: getstatic java/lang/System.err : Ljava/io/PrintStream;
    //   9: aload_1
    //   10: invokevirtual getMessage : ()Ljava/lang/String;
    //   13: astore_2
    //   14: new java/lang/StringBuilder
    //   17: dup
    //   18: invokespecial <init> : ()V
    //   21: ldc -758941919
    //   23: ldc -1758815648
    //   25: dup
    //   26: ishr
    //   27: iushr
    //   28: ldc -758941919
    //   30: ixor
    //   31: new java/lang/StringBuilder
    //   34: dup
    //   35: ldc '耽䀱䀱2䀱쀦䀱耵耶쀵耴䀲4쀦䀴䀱2耳쀦1쀱䀱耵耶耳䀿쀦'
    //   37: invokespecial <init> : (Ljava/lang/String;)V
    //   40: swap
    //   41: ldc -298753193
    //   43: ldc -1256359862
    //   45: ior
    //   46: bipush #24
    //   48: ior
    //   49: ldc 12747931
    //   51: iand
    //   52: dup2
    //   53: if_icmpge -> 111
    //   56: pop
    //   57: dup2
    //   58: invokevirtual charAt : (I)C
    //   61: dup
    //   62: ldc 49152
    //   64: iand
    //   65: bipush #14
    //   67: ishr
    //   68: swap
    //   69: iconst_2
    //   70: ishl
    //   71: ior
    //   72: sipush #189
    //   75: ixor
    //   76: bipush #35
    //   78: isub
    //   79: sipush #159
    //   82: iadd
    //   83: sipush #130
    //   86: isub
    //   87: i2c
    //   88: dup
    //   89: dup2_x2
    //   90: pop2
    //   91: dup2_x2
    //   92: dup2_x1
    //   93: pop2
    //   94: invokevirtual setCharAt : (IC)V
    //   97: pop
    //   98: ldc 816237728
    //   100: ldc -324009695
    //   102: ishr
    //   103: ldc 408118865
    //   105: ixor
    //   106: iadd
    //   107: swap
    //   108: goto -> 40
    //   111: pop2
    //   112: invokevirtual toString : ()Ljava/lang/String;
    //   115: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   118: aload_2
    //   119: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   122: invokevirtual toString : ()Ljava/lang/String;
    //   125: invokevirtual println : (Ljava/lang/String;)V
    //   128: iconst_0
    //   129: newarray byte
    //   131: areturn
    // Exception table:
    //   from	to	target	type
    //   0	4	5	java/lang/Exception
  }
  
  public static sd qa(File paramFile) {
    return fq(bt(paramFile));
  }
  
  public static sd mfo(String paramString) {
    return fq(aje(paramString));
  }
  
  public static sd fq(InputStream paramInputStream) {
    if (paramInputStream == null)
      return null; 
    byte[] arrayOfByte = txl(paramInputStream);
    if (arrayOfByte.length < 5)
      return null; 
    if (arrayOfByte[0] != 0 || arrayOfByte[1] != 1 || arrayOfByte[2] != 0 || arrayOfByte[3] != 0 || arrayOfByte[4] != 0)
      return null; 
    ByteBuffer byteBuffer1 = BufferUtils.createByteBuffer(arrayOfByte.length).put(arrayOfByte).flip();
    STBTTFontinfo sTBTTFontinfo = STBTTFontinfo.create();
    if (!STBTruetype.stbtt_InitFont(sTBTTFontinfo, byteBuffer1))
      return null; 
    ByteBuffer byteBuffer2 = STBTruetype.stbtt_GetFontNameString(sTBTTFontinfo, 3, 1, 1033, 1);
    ByteBuffer byteBuffer3 = STBTruetype.stbtt_GetFontNameString(sTBTTFontinfo, 3, 1, 1033, 2);
    return (byteBuffer3 == null || byteBuffer2 == null) ? null : new sd(StandardCharsets.UTF_16.decode(byteBuffer2).toString(), xj.vro(StandardCharsets.UTF_16.decode(byteBuffer3).toString()));
  }
  
  public static Set clw() {
    // Byte code:
    //   0: new java/util/HashSet
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: astore_0
    //   8: aload_0
    //   9: ldc 1056676016
    //   11: dup
    //   12: ldc -1753683707
    //   14: iushr
    //   15: iushr
    //   16: ldc 33021125
    //   18: ixor
    //   19: new java/lang/StringBuilder
    //   22: dup
    //   23: ldc 'ꀧꀃꁗꀃ鼷ꀟꀻꀳꀓ'
    //   25: invokespecial <init> : (Ljava/lang/String;)V
    //   28: swap
    //   29: ldc -749471206
    //   31: dup
    //   32: ldc -1046889786
    //   34: isub
    //   35: iushr
    //   36: bipush #8
    //   38: ior
    //   39: ldc 1566859979
    //   41: iand
    //   42: dup2
    //   43: if_icmpge -> 123
    //   46: pop
    //   47: dup2
    //   48: invokevirtual charAt : (I)C
    //   51: dup
    //   52: ldc 65024
    //   54: iand
    //   55: bipush #9
    //   57: ishr
    //   58: swap
    //   59: bipush #7
    //   61: ishl
    //   62: ior
    //   63: dup
    //   64: ldc 65535
    //   66: iand
    //   67: iconst_0
    //   68: ishr
    //   69: swap
    //   70: bipush #16
    //   72: ishl
    //   73: ior
    //   74: dup
    //   75: ldc 49152
    //   77: iand
    //   78: bipush #14
    //   80: ishr
    //   81: swap
    //   82: iconst_2
    //   83: ishl
    //   84: ior
    //   85: sipush #195
    //   88: iadd
    //   89: dup
    //   90: ldc 63488
    //   92: iand
    //   93: bipush #11
    //   95: ishr
    //   96: swap
    //   97: iconst_5
    //   98: ishl
    //   99: ior
    //   100: i2c
    //   101: dup
    //   102: dup2_x2
    //   103: pop2
    //   104: dup2_x2
    //   105: dup2_x1
    //   106: pop2
    //   107: invokevirtual setCharAt : (IC)V
    //   110: pop
    //   111: ldc -137847056
    //   113: dup
    //   114: ishl
    //   115: ldc -1628438527
    //   117: ixor
    //   118: iadd
    //   119: swap
    //   120: goto -> 28
    //   123: pop2
    //   124: invokevirtual toString : ()Ljava/lang/String;
    //   127: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   130: astore_3
    //   131: new java/lang/StringBuilder
    //   134: dup
    //   135: invokespecial <init> : ()V
    //   138: aload_3
    //   139: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   142: ldc -530267773
    //   144: ldc -1438421890
    //   146: ishr
    //   147: iconst_0
    //   148: ior
    //   149: iconst_0
    //   150: iand
    //   151: new java/lang/StringBuilder
    //   154: dup
    //   155: ldc '⢟⒠゠Რ⢟ಠ⢠Ⲡ䒠墠'
    //   157: invokespecial <init> : (Ljava/lang/String;)V
    //   160: swap
    //   161: ldc 699020582
    //   163: dup
    //   164: iadd
    //   165: ldc 1398041158
    //   167: ixor
    //   168: dup2
    //   169: if_icmpge -> 237
    //   172: pop
    //   173: dup2
    //   174: invokevirtual charAt : (I)C
    //   177: sipush #157
    //   180: isub
    //   181: dup
    //   182: ldc 49152
    //   184: iand
    //   185: bipush #14
    //   187: ishr
    //   188: swap
    //   189: iconst_2
    //   190: ishl
    //   191: ior
    //   192: dup
    //   193: ldc 61440
    //   195: iand
    //   196: bipush #12
    //   198: ishr
    //   199: swap
    //   200: iconst_4
    //   201: ishl
    //   202: ior
    //   203: sipush #248
    //   206: ixor
    //   207: bipush #93
    //   209: ixor
    //   210: i2c
    //   211: dup
    //   212: dup2_x2
    //   213: pop2
    //   214: dup2_x2
    //   215: dup2_x1
    //   216: pop2
    //   217: invokevirtual setCharAt : (IC)V
    //   220: pop
    //   221: ldc -152744392
    //   223: ldc -975870922
    //   225: ldc -873279098
    //   227: ixor
    //   228: iand
    //   229: ldc 103089201
    //   231: ixor
    //   232: iadd
    //   233: swap
    //   234: goto -> 160
    //   237: pop2
    //   238: invokevirtual toString : ()Ljava/lang/String;
    //   241: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   244: invokevirtual toString : ()Ljava/lang/String;
    //   247: invokeinterface add : (Ljava/lang/Object;)Z
    //   252: pop
    //   253: invokestatic wnh : ()Ljava/util/List;
    //   256: invokeinterface iterator : ()Ljava/util/Iterator;
    //   261: astore_1
    //   262: aload_1
    //   263: invokeinterface hasNext : ()Z
    //   268: ifeq -> 302
    //   271: aload_1
    //   272: invokeinterface next : ()Ljava/lang/Object;
    //   277: checkcast java/io/File
    //   280: astore_2
    //   281: aload_2
    //   282: invokevirtual exists : ()Z
    //   285: ifeq -> 299
    //   288: aload_0
    //   289: aload_2
    //   290: invokevirtual getAbsolutePath : ()Ljava/lang/String;
    //   293: invokeinterface add : (Ljava/lang/Object;)Z
    //   298: pop
    //   299: goto -> 262
    //   302: invokestatic glw : ()Ljava/util/List;
    //   305: invokeinterface iterator : ()Ljava/util/Iterator;
    //   310: astore_1
    //   311: aload_1
    //   312: invokeinterface hasNext : ()Z
    //   317: ifeq -> 351
    //   320: aload_1
    //   321: invokeinterface next : ()Ljava/lang/Object;
    //   326: checkcast java/io/File
    //   329: astore_2
    //   330: aload_2
    //   331: invokevirtual exists : ()Z
    //   334: ifeq -> 348
    //   337: aload_0
    //   338: aload_2
    //   339: invokevirtual getAbsolutePath : ()Ljava/lang/String;
    //   342: invokeinterface add : (Ljava/lang/Object;)Z
    //   347: pop
    //   348: goto -> 311
    //   351: aload_0
    //   352: areturn
  }
  
  public static List wnh() {
    // Byte code:
    //   0: getstatic sea.oz : [I
    //   3: invokestatic method_668 : ()Lnet/minecraft/class_156$class_158;
    //   6: invokevirtual ordinal : ()I
    //   9: iaload
    //   10: lookupswitch default -> 541, 1 -> 36, 2 -> 280
    //   36: new java/io/File
    //   39: dup
    //   40: ldc -435422610
    //   42: ldc 210079699
    //   44: ishl
    //   45: ldc -747634688
    //   47: ixor
    //   48: new java/lang/StringBuilder
    //   51: dup
    //   52: ldc '腱腴腹Ŵƞſ腾腽腹'
    //   54: invokespecial <init> : (Ljava/lang/String;)V
    //   57: swap
    //   58: ldc 437597281
    //   60: dup
    //   61: ishr
    //   62: ldc 218798649
    //   64: ixor
    //   65: dup2
    //   66: if_icmpge -> 133
    //   69: pop
    //   70: dup2
    //   71: invokevirtual charAt : (I)C
    //   74: bipush #48
    //   76: iadd
    //   77: sipush #209
    //   80: isub
    //   81: sipush #234
    //   84: ixor
    //   85: dup
    //   86: ldc 65472
    //   88: iand
    //   89: bipush #6
    //   91: ishr
    //   92: swap
    //   93: bipush #10
    //   95: ishl
    //   96: ior
    //   97: dup
    //   98: ldc 65024
    //   100: iand
    //   101: bipush #9
    //   103: ishr
    //   104: swap
    //   105: bipush #7
    //   107: ishl
    //   108: ior
    //   109: i2c
    //   110: dup
    //   111: dup2_x2
    //   112: pop2
    //   113: dup2_x2
    //   114: dup2_x1
    //   115: pop2
    //   116: invokevirtual setCharAt : (IC)V
    //   119: pop
    //   120: ldc -640453678
    //   122: ldc 1835416568
    //   124: iand
    //   125: ldc 1229075409
    //   127: ixor
    //   128: iadd
    //   129: swap
    //   130: goto -> 57
    //   133: pop2
    //   134: invokevirtual toString : ()Ljava/lang/String;
    //   137: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   140: astore_0
    //   141: new java/lang/StringBuilder
    //   144: dup
    //   145: invokespecial <init> : ()V
    //   148: aload_0
    //   149: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   152: ldc -1734792863
    //   154: ldc 536315126
    //   156: ishr
    //   157: sipush #-414
    //   160: ixor
    //   161: new java/lang/StringBuilder
    //   164: dup
    //   165: ldc 'ĶęĊĊĞùĎùĶĦćûùĆĶĥāûČćċćĀĎĶįāĈþćďċĶĠćĈĎċ'
    //   167: invokespecial <init> : (Ljava/lang/String;)V
    //   170: swap
    //   171: ldc 752033731
    //   173: ldc -602562652
    //   175: ishr
    //   176: bipush #34
    //   178: ior
    //   179: ldc 1225968679
    //   181: iand
    //   182: dup2
    //   183: if_icmpge -> 261
    //   186: pop
    //   187: dup2
    //   188: invokevirtual charAt : (I)C
    //   191: dup
    //   192: ldc 65408
    //   194: iand
    //   195: bipush #7
    //   197: ishr
    //   198: swap
    //   199: bipush #9
    //   201: ishl
    //   202: ior
    //   203: dup
    //   204: ldc 65472
    //   206: iand
    //   207: bipush #6
    //   209: ishr
    //   210: swap
    //   211: bipush #10
    //   213: ishl
    //   214: ior
    //   215: dup
    //   216: ldc_w 65528
    //   219: iand
    //   220: iconst_3
    //   221: ishr
    //   222: swap
    //   223: bipush #13
    //   225: ishl
    //   226: ior
    //   227: bipush #57
    //   229: isub
    //   230: sipush #161
    //   233: ixor
    //   234: i2c
    //   235: dup
    //   236: dup2_x2
    //   237: pop2
    //   238: dup2_x2
    //   239: dup2_x1
    //   240: pop2
    //   241: invokevirtual setCharAt : (IC)V
    //   244: pop
    //   245: ldc_w 2071831702
    //   248: dup
    //   249: ishr
    //   250: iconst_1
    //   251: ior
    //   252: ldc_w -1577499135
    //   255: iand
    //   256: iadd
    //   257: swap
    //   258: goto -> 170
    //   261: pop2
    //   262: invokevirtual toString : ()Ljava/lang/String;
    //   265: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   268: invokevirtual toString : ()Ljava/lang/String;
    //   271: invokespecial <init> : (Ljava/lang/String;)V
    //   274: invokestatic of : (Ljava/lang/Object;)Ljava/util/List;
    //   277: goto -> 1054
    //   280: new java/io/File
    //   283: dup
    //   284: ldc_w 428200762
    //   287: ldc_w -1501870334
    //   290: iadd
    //   291: ldc_w -1073669572
    //   294: ixor
    //   295: new java/lang/StringBuilder
    //   298: dup
    //   299: ldc_w '胋胊胃Ê¨Å胈胇胃'
    //   302: invokespecial <init> : (Ljava/lang/String;)V
    //   305: swap
    //   306: ldc_w 978060186
    //   309: ldc_w 814110327
    //   312: imul
    //   313: ldc_w 1697081503
    //   316: ixor
    //   317: dup2
    //   318: if_icmpge -> 405
    //   321: pop
    //   322: dup2
    //   323: invokevirtual charAt : (I)C
    //   326: dup
    //   327: ldc 65472
    //   329: iand
    //   330: bipush #6
    //   332: ishr
    //   333: swap
    //   334: bipush #10
    //   336: ishl
    //   337: ior
    //   338: dup
    //   339: ldc_w 64512
    //   342: iand
    //   343: bipush #10
    //   345: ishr
    //   346: swap
    //   347: bipush #6
    //   349: ishl
    //   350: ior
    //   351: sipush #145
    //   354: isub
    //   355: dup
    //   356: ldc_w 64512
    //   359: iand
    //   360: bipush #10
    //   362: ishr
    //   363: swap
    //   364: bipush #6
    //   366: ishl
    //   367: ior
    //   368: dup
    //   369: ldc_w 65504
    //   372: iand
    //   373: iconst_5
    //   374: ishr
    //   375: swap
    //   376: bipush #11
    //   378: ishl
    //   379: ior
    //   380: i2c
    //   381: dup
    //   382: dup2_x2
    //   383: pop2
    //   384: dup2_x2
    //   385: dup2_x1
    //   386: pop2
    //   387: invokevirtual setCharAt : (IC)V
    //   390: pop
    //   391: ldc_w 1701403413
    //   394: ldc_w -1068309379
    //   397: ishr
    //   398: iconst_2
    //   399: ixor
    //   400: iadd
    //   401: swap
    //   402: goto -> 305
    //   405: pop2
    //   406: invokevirtual toString : ()Ljava/lang/String;
    //   409: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   412: astore_1
    //   413: new java/lang/StringBuilder
    //   416: dup
    //   417: invokespecial <init> : ()V
    //   420: aload_1
    //   421: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   424: ldc_w -256240386
    //   427: ldc_w 461876499
    //   430: isub
    //   431: ldc_w -718116885
    //   434: ixor
    //   435: new java/lang/StringBuilder
    //   438: dup
    //   439: ldc_w 'ŀƴȨʌɌʈɌ˨ŀƜɀȼɔɐŀ'
    //   442: invokespecial <init> : (Ljava/lang/String;)V
    //   445: swap
    //   446: ldc_w -453615569
    //   449: ldc_w -1780953565
    //   452: ixor
    //   453: bipush #11
    //   455: ior
    //   456: ldc_w 80740719
    //   459: iand
    //   460: dup2
    //   461: if_icmpge -> 522
    //   464: pop
    //   465: dup2
    //   466: invokevirtual charAt : (I)C
    //   469: bipush #104
    //   471: iadd
    //   472: bipush #65
    //   474: ixor
    //   475: sipush #130
    //   478: isub
    //   479: sipush #171
    //   482: isub
    //   483: dup
    //   484: ldc_w 65532
    //   487: iand
    //   488: iconst_2
    //   489: ishr
    //   490: swap
    //   491: bipush #14
    //   493: ishl
    //   494: ior
    //   495: i2c
    //   496: dup
    //   497: dup2_x2
    //   498: pop2
    //   499: dup2_x2
    //   500: dup2_x1
    //   501: pop2
    //   502: invokevirtual setCharAt : (IC)V
    //   505: pop
    //   506: ldc_w 560524513
    //   509: ldc_w 492038993
    //   512: dup
    //   513: ixor
    //   514: iand
    //   515: iconst_1
    //   516: ixor
    //   517: iadd
    //   518: swap
    //   519: goto -> 445
    //   522: pop2
    //   523: invokevirtual toString : ()Ljava/lang/String;
    //   526: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   529: invokevirtual toString : ()Ljava/lang/String;
    //   532: invokespecial <init> : (Ljava/lang/String;)V
    //   535: invokestatic of : (Ljava/lang/Object;)Ljava/util/List;
    //   538: goto -> 1054
    //   541: new java/io/File
    //   544: dup
    //   545: ldc_w 2143557914
    //   548: ldc_w -681361067
    //   551: imul
    //   552: iconst_0
    //   553: ior
    //   554: ldc_w 168824849
    //   557: iand
    //   558: new java/lang/StringBuilder
    //   561: dup
    //   562: ldc_w '恻偻塻롹衻끻ꁻ'
    //   565: invokespecial <init> : (Ljava/lang/String;)V
    //   568: swap
    //   569: ldc_w 1399846076
    //   572: ldc_w -1435858571
    //   575: imul
    //   576: iconst_1
    //   577: ior
    //   578: ldc_w 1073743899
    //   581: iand
    //   582: dup2
    //   583: if_icmpge -> 655
    //   586: pop
    //   587: dup2
    //   588: invokevirtual charAt : (I)C
    //   591: sipush #215
    //   594: ixor
    //   595: sipush #168
    //   598: ixor
    //   599: dup
    //   600: ldc_w 57344
    //   603: iand
    //   604: bipush #13
    //   606: ishr
    //   607: swap
    //   608: iconst_3
    //   609: ishl
    //   610: ior
    //   611: dup
    //   612: ldc 49152
    //   614: iand
    //   615: bipush #14
    //   617: ishr
    //   618: swap
    //   619: iconst_2
    //   620: ishl
    //   621: ior
    //   622: sipush #249
    //   625: ixor
    //   626: i2c
    //   627: dup
    //   628: dup2_x2
    //   629: pop2
    //   630: dup2_x2
    //   631: dup2_x1
    //   632: pop2
    //   633: invokevirtual setCharAt : (IC)V
    //   636: pop
    //   637: ldc_w -1351979434
    //   640: dup
    //   641: ldc_w -1962537627
    //   644: iand
    //   645: ishr
    //   646: ldc_w -84498716
    //   649: ixor
    //   650: iadd
    //   651: swap
    //   652: goto -> 568
    //   655: pop2
    //   656: invokevirtual toString : ()Ljava/lang/String;
    //   659: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   662: astore_2
    //   663: new java/lang/StringBuilder
    //   666: dup
    //   667: invokespecial <init> : ()V
    //   670: aload_2
    //   671: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   674: ldc_w -129250778
    //   677: ldc_w -1653208286
    //   680: ldc_w 1734985823
    //   683: ishr
    //   684: ior
    //   685: iconst_0
    //   686: ior
    //   687: iconst_0
    //   688: iand
    //   689: new java/lang/StringBuilder
    //   692: dup
    //   693: ldc_w 'ֺ֚൚ය఺௺൚ฺֺ೚௺บ౺ֺಚයක๚ฺ'
    //   696: invokespecial <init> : (Ljava/lang/String;)V
    //   699: swap
    //   700: ldc_w -503165434
    //   703: dup
    //   704: iushr
    //   705: bipush #19
    //   707: ior
    //   708: ldc_w -1337686445
    //   711: iand
    //   712: dup2
    //   713: if_icmpge -> 793
    //   716: pop
    //   717: dup2
    //   718: invokevirtual charAt : (I)C
    //   721: sipush #173
    //   724: iadd
    //   725: sipush #135
    //   728: isub
    //   729: dup
    //   730: ldc 65535
    //   732: iand
    //   733: iconst_0
    //   734: ishr
    //   735: swap
    //   736: bipush #16
    //   738: ishl
    //   739: ior
    //   740: dup
    //   741: ldc_w 32768
    //   744: iand
    //   745: bipush #15
    //   747: ishr
    //   748: swap
    //   749: iconst_1
    //   750: ishl
    //   751: ior
    //   752: dup
    //   753: ldc 65472
    //   755: iand
    //   756: bipush #6
    //   758: ishr
    //   759: swap
    //   760: bipush #10
    //   762: ishl
    //   763: ior
    //   764: i2c
    //   765: dup
    //   766: dup2_x2
    //   767: pop2
    //   768: dup2_x2
    //   769: dup2_x1
    //   770: pop2
    //   771: invokevirtual setCharAt : (IC)V
    //   774: pop
    //   775: ldc_w -562475638
    //   778: ldc_w 353233491
    //   781: ishl
    //   782: iconst_1
    //   783: ior
    //   784: ldc_w 321008713
    //   787: iand
    //   788: iadd
    //   789: swap
    //   790: goto -> 699
    //   793: pop2
    //   794: invokevirtual toString : ()Ljava/lang/String;
    //   797: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   800: invokevirtual toString : ()Ljava/lang/String;
    //   803: invokespecial <init> : (Ljava/lang/String;)V
    //   806: new java/io/File
    //   809: dup
    //   810: ldc_w 357970221
    //   813: ldc_w 896320492
    //   816: ior
    //   817: iconst_0
    //   818: ior
    //   819: ldc_w 8391680
    //   822: iand
    //   823: new java/lang/StringBuilder
    //   826: dup
    //   827: ldc_w 'ￋￍ￻ￌ￶￑￳￻'
    //   830: invokespecial <init> : (Ljava/lang/String;)V
    //   833: swap
    //   834: ldc_w -996941248
    //   837: ldc_w 544199485
    //   840: isub
    //   841: ldc_w -1541140726
    //   844: ixor
    //   845: dup2
    //   846: if_icmpge -> 898
    //   849: pop
    //   850: dup2
    //   851: invokevirtual charAt : (I)C
    //   854: bipush #87
    //   856: iadd
    //   857: sipush #135
    //   860: iadd
    //   861: sipush #238
    //   864: ixor
    //   865: bipush #18
    //   867: isub
    //   868: bipush #64
    //   870: iadd
    //   871: i2c
    //   872: dup
    //   873: dup2_x2
    //   874: pop2
    //   875: dup2_x2
    //   876: dup2_x1
    //   877: pop2
    //   878: invokevirtual setCharAt : (IC)V
    //   881: pop
    //   882: ldc_w 1489679382
    //   885: ldc_w 374559623
    //   888: iadd
    //   889: ldc_w 1864239004
    //   892: ixor
    //   893: iadd
    //   894: swap
    //   895: goto -> 833
    //   898: pop2
    //   899: invokevirtual toString : ()Ljava/lang/String;
    //   902: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   905: astore_3
    //   906: new java/lang/StringBuilder
    //   909: dup
    //   910: invokespecial <init> : ()V
    //   913: aload_3
    //   914: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   917: ldc_w -1532181665
    //   920: ldc_w 1365371402
    //   923: ishl
    //   924: iconst_0
    //   925: ior
    //   926: ldc_w 2097429
    //   929: iand
    //   930: new java/lang/StringBuilder
    //   933: dup
    //   934: ldc_w 'ԀԄФЀЄѼѰ'
    //   937: invokespecial <init> : (Ljava/lang/String;)V
    //   940: swap
    //   941: ldc_w 1021472808
    //   944: ldc_w -89055692
    //   947: iushr
    //   948: iconst_1
    //   949: ior
    //   950: ldc_w 1997426743
    //   953: iand
    //   954: dup2
    //   955: if_icmpge -> 1038
    //   958: pop
    //   959: dup2
    //   960: invokevirtual charAt : (I)C
    //   963: dup
    //   964: ldc_w 57344
    //   967: iand
    //   968: bipush #13
    //   970: ishr
    //   971: swap
    //   972: iconst_3
    //   973: ishl
    //   974: ior
    //   975: dup
    //   976: ldc_w 65504
    //   979: iand
    //   980: iconst_5
    //   981: ishr
    //   982: swap
    //   983: bipush #11
    //   985: ishl
    //   986: ior
    //   987: bipush #109
    //   989: ixor
    //   990: sipush #254
    //   993: isub
    //   994: dup
    //   995: ldc 65535
    //   997: iand
    //   998: iconst_0
    //   999: ishr
    //   1000: swap
    //   1001: bipush #16
    //   1003: ishl
    //   1004: ior
    //   1005: i2c
    //   1006: dup
    //   1007: dup2_x2
    //   1008: pop2
    //   1009: dup2_x2
    //   1010: dup2_x1
    //   1011: pop2
    //   1012: invokevirtual setCharAt : (IC)V
    //   1015: pop
    //   1016: ldc_w 1848278334
    //   1019: ldc_w 800718106
    //   1022: ldc_w -1058954738
    //   1025: ixor
    //   1026: isub
    //   1027: iconst_1
    //   1028: ior
    //   1029: ldc_w 18956561
    //   1032: iand
    //   1033: iadd
    //   1034: swap
    //   1035: goto -> 940
    //   1038: pop2
    //   1039: invokevirtual toString : ()Ljava/lang/String;
    //   1042: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1045: invokevirtual toString : ()Ljava/lang/String;
    //   1048: invokespecial <init> : (Ljava/lang/String;)V
    //   1051: invokestatic of : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   1054: areturn
  }
  
  public static List glw() {
    // Byte code:
    //   0: getstatic sea.oz : [I
    //   3: invokestatic method_668 : ()Lnet/minecraft/class_156$class_158;
    //   6: invokevirtual ordinal : ()I
    //   9: iaload
    //   10: lookupswitch default -> 395, 1 -> 36, 2 -> 273
    //   36: new java/io/File
    //   39: dup
    //   40: ldc_w -1252302462
    //   43: ldc_w -1528526408
    //   46: ishr
    //   47: iconst_0
    //   48: ior
    //   49: iconst_2
    //   50: iand
    //   51: new java/lang/StringBuilder
    //   54: dup
    //   55: ldc_w '耈耘耘'
    //   58: invokespecial <init> : (Ljava/lang/String;)V
    //   61: swap
    //   62: ldc_w 2087187995
    //   65: ldc_w -1356379600
    //   68: ior
    //   69: bipush #10
    //   71: ior
    //   72: ldc_w 9961486
    //   75: iand
    //   76: dup2
    //   77: if_icmpge -> 140
    //   80: pop
    //   81: dup2
    //   82: invokevirtual charAt : (I)C
    //   85: sipush #179
    //   88: iadd
    //   89: bipush #20
    //   91: isub
    //   92: sipush #169
    //   95: isub
    //   96: dup
    //   97: ldc_w 32768
    //   100: iand
    //   101: bipush #15
    //   103: ishr
    //   104: swap
    //   105: iconst_1
    //   106: ishl
    //   107: ior
    //   108: bipush #87
    //   110: iadd
    //   111: i2c
    //   112: dup
    //   113: dup2_x2
    //   114: pop2
    //   115: dup2_x2
    //   116: dup2_x1
    //   117: pop2
    //   118: invokevirtual setCharAt : (IC)V
    //   121: pop
    //   122: ldc_w -18720877
    //   125: ldc_w 1434270169
    //   128: iushr
    //   129: iconst_1
    //   130: ior
    //   131: ldc_w -410277503
    //   134: iand
    //   135: iadd
    //   136: swap
    //   137: goto -> 61
    //   140: pop2
    //   141: invokevirtual toString : ()Ljava/lang/String;
    //   144: invokestatic getenv : (Ljava/lang/String;)Ljava/lang/String;
    //   147: astore_0
    //   148: new java/lang/StringBuilder
    //   151: dup
    //   152: invokespecial <init> : ()V
    //   155: aload_0
    //   156: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   159: ldc_w 585848083
    //   162: dup
    //   163: iushr
    //   164: iconst_0
    //   165: ior
    //   166: ldc_w 1757941762
    //   169: iand
    //   170: new java/lang/StringBuilder
    //   173: dup
    //   174: ldc_w '⏪⑪ᶪṪ᧪ᢪ'
    //   177: invokespecial <init> : (Ljava/lang/String;)V
    //   180: swap
    //   181: ldc_w -745144458
    //   184: ldc_w 381514172
    //   187: ixor
    //   188: ldc_w -987197748
    //   191: ixor
    //   192: dup2
    //   193: if_icmpge -> 254
    //   196: pop
    //   197: dup2
    //   198: invokevirtual charAt : (I)C
    //   201: bipush #106
    //   203: ixor
    //   204: dup
    //   205: ldc 65472
    //   207: iand
    //   208: bipush #6
    //   210: ishr
    //   211: swap
    //   212: bipush #10
    //   214: ishl
    //   215: ior
    //   216: bipush #47
    //   218: isub
    //   219: bipush #117
    //   221: ixor
    //   222: bipush #50
    //   224: iadd
    //   225: i2c
    //   226: dup
    //   227: dup2_x2
    //   228: pop2
    //   229: dup2_x2
    //   230: dup2_x1
    //   231: pop2
    //   232: invokevirtual setCharAt : (IC)V
    //   235: pop
    //   236: ldc_w 949026776
    //   239: ldc_w 1676215313
    //   242: ishl
    //   243: iconst_1
    //   244: ior
    //   245: ldc_w 5025459
    //   248: iand
    //   249: iadd
    //   250: swap
    //   251: goto -> 180
    //   254: pop2
    //   255: invokevirtual toString : ()Ljava/lang/String;
    //   258: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   261: invokevirtual toString : ()Ljava/lang/String;
    //   264: invokespecial <init> : (Ljava/lang/String;)V
    //   267: invokestatic of : (Ljava/lang/Object;)Ljava/util/List;
    //   270: goto -> 524
    //   273: new java/io/File
    //   276: dup
    //   277: ldc_w -1866409404
    //   280: dup
    //   281: ishr
    //   282: iconst_0
    //   283: ior
    //   284: ldc_w 37933067
    //   287: iand
    //   288: new java/lang/StringBuilder
    //   291: dup
    //   292: ldc_w 'ીᏀ᱀ᯀᬀཀᅀીऀ၀ྀᮀเᮀ᱀ીࢀᫀ᪀ᬀᯀી'
    //   295: invokespecial <init> : (Ljava/lang/String;)V
    //   298: swap
    //   299: ldc_w 1042851529
    //   302: dup
    //   303: dup2
    //   304: ishr
    //   305: ixor
    //   306: ixor
    //   307: ldc_w 2036805
    //   310: ixor
    //   311: dup2
    //   312: if_icmpge -> 382
    //   315: pop
    //   316: dup2
    //   317: invokevirtual charAt : (I)C
    //   320: dup
    //   321: ldc_w 65504
    //   324: iand
    //   325: iconst_5
    //   326: ishr
    //   327: swap
    //   328: bipush #11
    //   330: ishl
    //   331: ior
    //   332: bipush #80
    //   334: iadd
    //   335: dup
    //   336: ldc_w 65534
    //   339: iand
    //   340: iconst_1
    //   341: ishr
    //   342: swap
    //   343: bipush #15
    //   345: ishl
    //   346: ior
    //   347: bipush #18
    //   349: ixor
    //   350: bipush #18
    //   352: isub
    //   353: i2c
    //   354: dup
    //   355: dup2_x2
    //   356: pop2
    //   357: dup2_x2
    //   358: dup2_x1
    //   359: pop2
    //   360: invokevirtual setCharAt : (IC)V
    //   363: pop
    //   364: ldc_w -628992402
    //   367: ldc_w 1806114798
    //   370: isub
    //   371: iconst_1
    //   372: ior
    //   373: ldc_w -2130656943
    //   376: iand
    //   377: iadd
    //   378: swap
    //   379: goto -> 298
    //   382: pop2
    //   383: invokevirtual toString : ()Ljava/lang/String;
    //   386: invokespecial <init> : (Ljava/lang/String;)V
    //   389: invokestatic of : (Ljava/lang/Object;)Ljava/util/List;
    //   392: goto -> 524
    //   395: new java/io/File
    //   398: dup
    //   399: ldc_w 287590005
    //   402: ldc_w -2021199907
    //   405: imul
    //   406: ldc_w 1045827073
    //   409: ixor
    //   410: new java/lang/StringBuilder
    //   413: dup
    //   414: ldc_w '踿빁깁ꙁ踿깁噁ṁꙁ㹁踿䙁蹁虁뙁깁踿'
    //   417: invokespecial <init> : (Ljava/lang/String;)V
    //   420: swap
    //   421: ldc_w 1825806709
    //   424: ldc_w -1765869272
    //   427: ishr
    //   428: ldc_w 7132040
    //   431: ixor
    //   432: dup2
    //   433: if_icmpge -> 514
    //   436: pop
    //   437: dup2
    //   438: invokevirtual charAt : (I)C
    //   441: sipush #194
    //   444: iadd
    //   445: dup
    //   446: ldc 65472
    //   448: iand
    //   449: bipush #6
    //   451: ishr
    //   452: swap
    //   453: bipush #10
    //   455: ishl
    //   456: ior
    //   457: dup
    //   458: ldc_w 32768
    //   461: iand
    //   462: bipush #15
    //   464: ishr
    //   465: swap
    //   466: iconst_1
    //   467: ishl
    //   468: ior
    //   469: sipush #184
    //   472: isub
    //   473: dup
    //   474: ldc 65472
    //   476: iand
    //   477: bipush #6
    //   479: ishr
    //   480: swap
    //   481: bipush #10
    //   483: ishl
    //   484: ior
    //   485: i2c
    //   486: dup
    //   487: dup2_x2
    //   488: pop2
    //   489: dup2_x2
    //   490: dup2_x1
    //   491: pop2
    //   492: invokevirtual setCharAt : (IC)V
    //   495: pop
    //   496: ldc_w 500948887
    //   499: dup
    //   500: ldc_w -847501330
    //   503: ishl
    //   504: ishl
    //   505: ldc_w 500948886
    //   508: ixor
    //   509: iadd
    //   510: swap
    //   511: goto -> 420
    //   514: pop2
    //   515: invokevirtual toString : ()Ljava/lang/String;
    //   518: invokespecial <init> : (Ljava/lang/String;)V
    //   521: invokestatic of : (Ljava/lang/Object;)Ljava/util/List;
    //   524: areturn
  }
  
  public static void fuz(List paramList, String paramString) {
    // Byte code:
    //   0: aload_1
    //   1: invokestatic mfo : (Ljava/lang/String;)Lsd;
    //   4: astore_2
    //   5: aload_2
    //   6: ifnonnull -> 10
    //   9: return
    //   10: new qn
    //   13: dup
    //   14: aload_2
    //   15: aload_1
    //   16: invokespecial <init> : (Lsd;Ljava/lang/String;)V
    //   19: astore_3
    //   20: aload_0
    //   21: aload_3
    //   22: invokestatic hyq : (Ljava/util/List;Lkj;)Z
    //   25: ifne -> 160
    //   28: getstatic java/lang/System.err : Ljava/io/PrintStream;
    //   31: aload_3
    //   32: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
    //   35: astore #4
    //   37: new java/lang/StringBuilder
    //   40: dup
    //   41: invokespecial <init> : ()V
    //   44: ldc_w -1157047597
    //   47: ldc_w -1015956264
    //   50: ior
    //   51: ldc_w -75890981
    //   54: ixor
    //   55: new java/lang/StringBuilder
    //   58: dup
    //   59: ldc_w 'ɿΥεγνΣȫσωȫγωΥΣȫΧϝεγσεϏȫοωϏσȫ'
    //   62: invokespecial <init> : (Ljava/lang/String;)V
    //   65: swap
    //   66: ldc_w -160773171
    //   69: ldc_w 1632182221
    //   72: ior
    //   73: bipush #16
    //   75: ior
    //   76: ldc_w 143917084
    //   79: iand
    //   80: dup2
    //   81: if_icmpge -> 142
    //   84: pop
    //   85: dup2
    //   86: invokevirtual charAt : (I)C
    //   89: sipush #140
    //   92: ixor
    //   93: bipush #101
    //   95: iadd
    //   96: dup
    //   97: ldc_w 65534
    //   100: iand
    //   101: iconst_1
    //   102: ishr
    //   103: swap
    //   104: bipush #15
    //   106: ishl
    //   107: ior
    //   108: bipush #127
    //   110: isub
    //   111: sipush #231
    //   114: isub
    //   115: i2c
    //   116: dup
    //   117: dup2_x2
    //   118: pop2
    //   119: dup2_x2
    //   120: dup2_x1
    //   121: pop2
    //   122: invokevirtual setCharAt : (IC)V
    //   125: pop
    //   126: ldc_w -924866628
    //   129: ldc_w -1644992128
    //   132: iadd
    //   133: ldc_w 1725108541
    //   136: ixor
    //   137: iadd
    //   138: swap
    //   139: goto -> 65
    //   142: pop2
    //   143: invokevirtual toString : ()Ljava/lang/String;
    //   146: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   149: aload #4
    //   151: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   154: invokevirtual toString : ()Ljava/lang/String;
    //   157: invokevirtual println : (Ljava/lang/String;)V
    //   160: return
  }
  
  public static void me(List paramList, File paramFile, String[] paramArrayOfString) {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual exists : ()Z
    //   4: ifeq -> 14
    //   7: aload_1
    //   8: invokevirtual isDirectory : ()Z
    //   11: ifne -> 15
    //   14: return
    //   15: aload_1
    //   16: <illegal opcode> accept : ()Ljava/io/FileFilter;
    //   21: invokevirtual listFiles : (Ljava/io/FileFilter;)[Ljava/io/File;
    //   24: astore_3
    //   25: aload_3
    //   26: ifnonnull -> 30
    //   29: return
    //   30: aload_3
    //   31: astore #4
    //   33: aload #4
    //   35: arraylength
    //   36: istore #5
    //   38: iconst_0
    //   39: istore #6
    //   41: iload #6
    //   43: iload #5
    //   45: if_icmpge -> 299
    //   48: aload #4
    //   50: iload #6
    //   52: aaload
    //   53: astore #7
    //   55: aload #7
    //   57: invokevirtual isDirectory : ()Z
    //   60: ifeq -> 73
    //   63: aload_0
    //   64: aload #7
    //   66: aload_2
    //   67: invokestatic me : (Ljava/util/List;Ljava/io/File;[Ljava/lang/String;)V
    //   70: goto -> 293
    //   73: aload #7
    //   75: invokestatic qa : (Ljava/io/File;)Lsd;
    //   78: astore #8
    //   80: aload #8
    //   82: ifnonnull -> 88
    //   85: goto -> 293
    //   88: iconst_0
    //   89: istore #9
    //   91: aload_2
    //   92: astore #10
    //   94: aload #10
    //   96: arraylength
    //   97: istore #11
    //   99: iconst_0
    //   100: istore #12
    //   102: iload #12
    //   104: iload #11
    //   106: if_icmpge -> 141
    //   109: aload #10
    //   111: iload #12
    //   113: aaload
    //   114: astore #13
    //   116: aload #13
    //   118: aload #8
    //   120: invokevirtual ker : ()Ljava/lang/String;
    //   123: invokevirtual equals : (Ljava/lang/Object;)Z
    //   126: ifeq -> 135
    //   129: iconst_1
    //   130: istore #9
    //   132: goto -> 141
    //   135: iinc #12, 1
    //   138: goto -> 102
    //   141: iload #9
    //   143: ifeq -> 149
    //   146: goto -> 293
    //   149: new rpn
    //   152: dup
    //   153: aload #8
    //   155: aload #7
    //   157: invokevirtual toPath : ()Ljava/nio/file/Path;
    //   160: invokespecial <init> : (Lsd;Ljava/nio/file/Path;)V
    //   163: astore #10
    //   165: aload_0
    //   166: aload #10
    //   168: invokestatic hyq : (Ljava/util/List;Lkj;)Z
    //   171: ifne -> 293
    //   174: getstatic java/lang/System.err : Ljava/io/PrintStream;
    //   177: aload #10
    //   179: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
    //   182: astore #14
    //   184: new java/lang/StringBuilder
    //   187: dup
    //   188: invokespecial <init> : ()V
    //   191: ldc_w 1418814634
    //   194: dup
    //   195: iand
    //   196: ldc_w 1418814634
    //   199: ixor
    //   200: new java/lang/StringBuilder
    //   203: dup
    //   204: ldc_w 'ﾐ￭￵￺￱￲ﾮￂ￿ﾮ￺￿￭￲ﾮￃￅￃￂ￱￹ﾮ￰￿￸ￂﾮ'
    //   207: invokespecial <init> : (Ljava/lang/String;)V
    //   210: swap
    //   211: ldc_w 1012039264
    //   214: ldc_w 386746714
    //   217: ishr
    //   218: bipush #20
    //   220: ixor
    //   221: dup2
    //   222: if_icmpge -> 275
    //   225: pop
    //   226: dup2
    //   227: invokevirtual charAt : (I)C
    //   230: bipush #94
    //   232: ixor
    //   233: bipush #29
    //   235: ixor
    //   236: bipush #96
    //   238: ixor
    //   239: bipush #88
    //   241: isub
    //   242: sipush #235
    //   245: iadd
    //   246: i2c
    //   247: dup
    //   248: dup2_x2
    //   249: pop2
    //   250: dup2_x2
    //   251: dup2_x1
    //   252: pop2
    //   253: invokevirtual setCharAt : (IC)V
    //   256: pop
    //   257: ldc_w 1719799619
    //   260: dup
    //   261: dup_x1
    //   262: iushr
    //   263: iand
    //   264: iconst_1
    //   265: ior
    //   266: ldc_w 1479815313
    //   269: iand
    //   270: iadd
    //   271: swap
    //   272: goto -> 210
    //   275: pop2
    //   276: invokevirtual toString : ()Ljava/lang/String;
    //   279: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   282: aload #14
    //   284: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   287: invokevirtual toString : ()Ljava/lang/String;
    //   290: invokevirtual println : (Ljava/lang/String;)V
    //   293: iinc #6, 1
    //   296: goto -> 41
    //   299: return
  }
  
  public static boolean hyq(List<ln> paramList, kj paramkj) {
    if (paramkj == null)
      return false; 
    sd sd = paramkj.afa;
    ln ln = top(paramList, sd.ker());
    if (ln == null) {
      ln = new ln(sd.ker());
      paramList.add(ln);
    } 
    return ln.kjy(sd.hps()) ? false : ln.djx(paramkj);
  }
  
  public static ln top(List paramList, String paramString) {
    for (ln ln : paramList) {
      if (ln.iro().equalsIgnoreCase(paramString))
        return ln; 
    } 
    return null;
  }
  
  public static InputStream aje(String paramString) {
    // Byte code:
    //   0: ldc e
    //   2: aload_0
    //   3: astore_1
    //   4: new java/lang/StringBuilder
    //   7: dup
    //   8: invokespecial <init> : ()V
    //   11: ldc_w -809781891
    //   14: ldc_w 880979634
    //   17: iand
    //   18: iconst_0
    //   19: ior
    //   20: ldc_w 723540042
    //   23: iand
    //   24: new java/lang/StringBuilder
    //   27: dup
    //   28: ldc_w '聄聽聮聮聧n聮聄聢e聡dn聤c聄g聤cn聮聄'
    //   31: invokespecial <init> : (Ljava/lang/String;)V
    //   34: swap
    //   35: ldc_w -1415228315
    //   38: dup
    //   39: ixor
    //   40: bipush #22
    //   42: ior
    //   43: ldc_w 1903737150
    //   46: iand
    //   47: dup2
    //   48: if_icmpge -> 110
    //   51: pop
    //   52: dup2
    //   53: invokevirtual charAt : (I)C
    //   56: dup
    //   57: ldc_w 32768
    //   60: iand
    //   61: bipush #15
    //   63: ishr
    //   64: swap
    //   65: iconst_1
    //   66: ishl
    //   67: ior
    //   68: bipush #16
    //   70: ixor
    //   71: bipush #116
    //   73: isub
    //   74: sipush #185
    //   77: ixor
    //   78: bipush #109
    //   80: isub
    //   81: i2c
    //   82: dup
    //   83: dup2_x2
    //   84: pop2
    //   85: dup2_x2
    //   86: dup2_x1
    //   87: pop2
    //   88: invokevirtual setCharAt : (IC)V
    //   91: pop
    //   92: ldc_w -706820405
    //   95: dup
    //   96: ldc_w 1718158113
    //   99: iushr
    //   100: ior
    //   101: sipush #-6162
    //   104: ixor
    //   105: iadd
    //   106: swap
    //   107: goto -> 34
    //   110: pop2
    //   111: invokevirtual toString : ()Ljava/lang/String;
    //   114: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   117: aload_1
    //   118: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   121: ldc_w -1162210170
    //   124: ldc_w 1589585543
    //   127: ishr
    //   128: iconst_0
    //   129: ior
    //   130: ldc_w 557136
    //   133: iand
    //   134: new java/lang/StringBuilder
    //   137: dup
    //   138: ldc_w 'ƽȃȃǵ'
    //   141: invokespecial <init> : (Ljava/lang/String;)V
    //   144: swap
    //   145: ldc_w 1586704043
    //   148: ldc_w 572160472
    //   151: ixor
    //   152: ldc_w 2089375607
    //   155: ixor
    //   156: dup2
    //   157: if_icmpge -> 209
    //   160: pop
    //   161: dup2
    //   162: invokevirtual charAt : (I)C
    //   165: bipush #61
    //   167: iadd
    //   168: bipush #66
    //   170: iadd
    //   171: bipush #84
    //   173: isub
    //   174: sipush #235
    //   177: isub
    //   178: sipush #207
    //   181: isub
    //   182: i2c
    //   183: dup
    //   184: dup2_x2
    //   185: pop2
    //   186: dup2_x2
    //   187: dup2_x1
    //   188: pop2
    //   189: invokevirtual setCharAt : (IC)V
    //   192: pop
    //   193: ldc_w -1086520838
    //   196: ldc_w -355041332
    //   199: iushr
    //   200: ldc_w 783313
    //   203: ixor
    //   204: iadd
    //   205: swap
    //   206: goto -> 144
    //   209: pop2
    //   210: invokevirtual toString : ()Ljava/lang/String;
    //   213: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   216: invokevirtual toString : ()Ljava/lang/String;
    //   219: invokevirtual getResourceAsStream : (Ljava/lang/String;)Ljava/io/InputStream;
    //   222: areturn
  }
  
  public static InputStream bt(File paramFile) {
    try {
      return new FileInputStream(paramFile);
    } catch (FileNotFoundException fileNotFoundException) {
      fileNotFoundException.printStackTrace();
      return null;
    } 
  }
  
  static {
  
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\e.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */