import java.io.IOException;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.nio.ByteBuffer;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.function.Consumer;

public class fua extends zj {
  public Selector wol;
  
  public SocketChannel qun;
  
  public Consumer ciy;
  
  public static final MethodHandle[] ppm = new MethodHandle[(0x55AD421A & 0x55AD421A | 0x31) & 0x2050B839];
  
  public fua(String paramString, Consumer paramConsumer) throws IOException {
    // Byte code:
    //   0: goto -> 93
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   14: aload_3
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   20: return
    //   21: swap
    //   22: ldc -803590464
    //   24: ldc -1681540494
    //   26: isub
    //   27: ldc 877950039
    //   29: ixor
    //   30: dup2
    //   31: if_icmpge -> 3
    //   34: pop
    //   35: dup2
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   41: sipush #247
    //   44: isub
    //   45: bipush #88
    //   47: iadd
    //   48: sipush #192
    //   51: ixor
    //   52: dup
    //   53: ldc 32768
    //   55: iand
    //   56: bipush #15
    //   58: ishr
    //   59: swap
    //   60: iconst_1
    //   61: ishl
    //   62: ior
    //   63: sipush #249
    //   66: iadd
    //   67: i2c
    //   68: dup
    //   69: dup2_x2
    //   70: pop2
    //   71: dup2_x2
    //   72: dup2_x1
    //   73: pop2
    //   74: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   79: pop
    //   80: ldc -656981789
    //   82: ldc -1851566381
    //   84: iand
    //   85: ldc -1870446398
    //   87: ixor
    //   88: iadd
    //   89: swap
    //   90: goto -> 21
    //   93: goto -> 96
    //   96: aload_0
    //   97: invokespecial <init> : ()V
    //   100: aload_0
    //   101: <illegal opcode> JNT : ()Ljava/nio/channels/Selector;
    //   106: putfield wol : Ljava/nio/channels/Selector;
    //   109: aload_0
    //   110: aload_1
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/net/UnixDomainSocketAddress;
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/SocketChannel;
    //   121: putfield qun : Ljava/nio/channels/SocketChannel;
    //   124: aload_0
    //   125: aload_2
    //   126: putfield ciy : Ljava/util/function/Consumer;
    //   129: aload_0
    //   130: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/SocketChannel;
    //   135: iconst_0
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/nio/channels/SelectableChannel;
    //   141: pop
    //   142: aload_0
    //   143: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/SocketChannel;
    //   148: aload_0
    //   149: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/Selector;
    //   154: iconst_1
    //   155: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Ljava/nio/channels/SelectionKey;
    //   160: pop
    //   161: aload_0
    //   162: <illegal opcode> run : (Lfua;)Ljava/lang/Runnable;
    //   167: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   172: checkcast java/lang/Thread
    //   175: astore_3
    //   176: aload_3
    //   177: ldc 1720763558
    //   179: dup
    //   180: ldc 408491940
    //   182: iushr
    //   183: iushr
    //   184: ldc 1680433
    //   186: ixor
    //   187: ldc '耗耜耔耚￲耇\\n耄￲翹￲耕耓￲耕耓'
    //   189: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   194: checkcast java/lang/StringBuilder
    //   197: goto -> 21
  }
  
  public void run() {
    // Byte code:
    //   0: goto -> 557
    //   3: ldc 1097425557
    //   5: dup
    //   6: iand
    //   7: ldc 834685208
    //   9: ior
    //   10: ldc -1177518597
    //   12: iand
    //   13: istore #6
    //   15: goto -> 435
    //   18: aload_0
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/SocketChannel;
    //   24: aload_3
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   30: pop
    //   31: aload_3
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   37: ifeq -> 43
    //   40: goto -> 364
    //   43: ldc 852360933
    //   45: ldc 2002275927
    //   47: iadd
    //   48: ldc 2097204595
    //   50: ixor
    //   51: istore #6
    //   53: goto -> 435
    //   56: goto -> 3
    //   59: aload_0
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/SocketChannel;
    //   65: aload_2
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   71: pop
    //   72: aload_2
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   78: ifeq -> 378
    //   81: goto -> 364
    //   84: ldc -441488240
    //   86: ldc 1298852703
    //   88: isub
    //   89: ldc 652102692
    //   91: ior
    //   92: ldc 654245604
    //   94: iand
    //   95: istore #6
    //   97: goto -> 435
    //   100: <illegal opcode> JNT : ()Ljava/nio/charset/Charset;
    //   105: aload_3
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/ByteBuffer;
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/nio/CharBuffer;
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   121: astore #5
    //   123: aload_0
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/function/Consumer;
    //   129: aload #4
    //   131: aload #5
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;)Lcom/google/gson/JsonElement;
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)Lcom/google/gson/JsonObject;
    //   143: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   148: checkcast ms
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   156: aconst_null
    //   157: astore_3
    //   158: <illegal opcode> JNT : ()Lck;
    //   163: astore_1
    //   164: goto -> 364
    //   167: aload_2
    //   168: iconst_0
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   174: <illegal opcode> JNT : (I)I
    //   179: <illegal opcode> JNT : (I)Lug;
    //   184: astore #4
    //   186: <illegal opcode> JNT : ()Lck;
    //   191: astore_1
    //   192: aload_2
    //   193: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/ByteBuffer;
    //   198: pop
    //   199: goto -> 364
    //   202: ldc_w -1896135848
    //   205: ldc_w 338517135
    //   208: imul
    //   209: ldc_w -858815279
    //   212: ior
    //   213: ldc_w -536901903
    //   216: iand
    //   217: istore #6
    //   219: goto -> 435
    //   222: ldc_w 1073983326
    //   225: ldc_w 965087031
    //   228: ldc_w 864100884
    //   231: iand
    //   232: iushr
    //   233: ldc_w 1069817713
    //   236: ixor
    //   237: istore #6
    //   239: goto -> 435
    //   242: ldc_w 1904972380
    //   245: ldc_w -2119364638
    //   248: swap
    //   249: imul
    //   250: ldc_w -251526062
    //   253: ior
    //   254: ldc_w -114157998
    //   257: iand
    //   258: istore #6
    //   260: goto -> 435
    //   263: aload_0
    //   264: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/SocketChannel;
    //   269: aload_2
    //   270: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   275: pop
    //   276: aload_2
    //   277: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   282: ifeq -> 242
    //   285: goto -> 364
    //   288: aload_0
    //   289: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/Selector;
    //   294: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   299: pop
    //   300: aload_1
    //   301: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   306: ldc_w 1496151179
    //   309: isub
    //   310: ldc_w 262915924
    //   313: iadd
    //   314: ldc_w 1867760040
    //   317: iadd
    //   318: ldc_w 709298271
    //   321: ixor
    //   322: ldc_w 1728506686
    //   325: iadd
    //   326: ldc_w 2117950454
    //   329: ixor
    //   330: lookupswitch default -> 364, 144792730 -> 84, 144792732 -> 202, 144792733 -> 222
    //   364: ldc_w 94233823
    //   367: dup
    //   368: iushr
    //   369: ldc_w 883866896
    //   372: ixor
    //   373: istore #6
    //   375: goto -> 435
    //   378: ldc_w -554466002
    //   381: ldc_w 47269284
    //   384: ldc_w 365359323
    //   387: iadd
    //   388: ior
    //   389: ldc_w -1586037279
    //   392: ixor
    //   393: istore #6
    //   395: goto -> 435
    //   398: aload_2
    //   399: iconst_0
    //   400: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   405: <illegal opcode> JNT : (I)I
    //   410: <illegal opcode> JNT : (I)Ljava/nio/ByteBuffer;
    //   415: astore_3
    //   416: <illegal opcode> JNT : ()Lck;
    //   421: astore_1
    //   422: aload_2
    //   423: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/ByteBuffer;
    //   428: pop
    //   429: goto -> 364
    //   432: astore #5
    //   434: return
    //   435: iload #6
    //   437: ldc_w 1473826881
    //   440: isub
    //   441: ldc_w 748359127
    //   444: isub
    //   445: ldc_w 275313279
    //   448: ixor
    //   449: ldc_w 340618970
    //   452: ixor
    //   453: ldc_w 556778983
    //   456: isub
    //   457: ldc_w 558114812
    //   460: iadd
    //   461: lookupswitch default -> 100, -1503406914 -> 59, -1451394759 -> 288, -1271683982 -> 56, -1081474031 -> 263, -11447752 -> 167, 1301452433 -> 18, 1454088359 -> 100, 1890585780 -> 398
    //   536: <illegal opcode> JNT : ()Lck;
    //   541: astore_1
    //   542: iconst_4
    //   543: <illegal opcode> JNT : (I)Ljava/nio/ByteBuffer;
    //   548: astore_2
    //   549: aconst_null
    //   550: astore_3
    //   551: aconst_null
    //   552: astore #4
    //   554: goto -> 3
    //   557: ldc_w 2011676158
    //   560: istore #6
    //   562: goto -> 536
    // Exception table:
    //   from	to	target	type
    //   3	432	432	java/lang/Exception
  }
  
  public void xyn(ByteBuffer paramByteBuffer) {
    // Byte code:
    //   0: goto -> 117
    //   3: ldc_w -1819085756
    //   6: ldc_w 939947818
    //   9: dup_x1
    //   10: iushr
    //   11: ishr
    //   12: ldc_w -332349083
    //   15: ior
    //   16: ldc_w -273095811
    //   19: iand
    //   20: istore_3
    //   21: goto -> 65
    //   24: aload_0
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/SocketChannel;
    //   30: aload_1
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   36: pop
    //   37: goto -> 43
    //   40: goto -> 116
    //   43: ldc_w 197794362
    //   46: ldc_w 573670539
    //   49: ldc_w 1128398992
    //   52: ishr
    //   53: isub
    //   54: ldc_w 1290068981
    //   57: ixor
    //   58: istore_3
    //   59: goto -> 65
    //   62: goto -> 3
    //   65: iload_3
    //   66: ldc_w 1916097600
    //   69: isub
    //   70: ldc_w 1111145527
    //   73: ixor
    //   74: ldc_w 803902486
    //   77: isub
    //   78: ldc_w 1479789383
    //   81: iadd
    //   82: ldc_w 225046876
    //   85: ixor
    //   86: ldc_w 1771826736
    //   89: ixor
    //   90: lookupswitch default -> 24, -605770288 -> 40, 16324399 -> 24
    //   116: return
    //   117: ldc_w 1159990723
    //   120: istore_3
    //   121: goto -> 62
    //   124: astore_2
    //   125: aload_2
    //   126: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   131: goto -> 116
    // Exception table:
    //   from	to	target	type
    //   3	43	124	java/io/IOException
  }
  
  public void sws() {
    // Byte code:
    //   0: goto -> 61
    //   3: ldc_w 1061701042
    //   6: dup
    //   7: iushr
    //   8: ldc_w -187829084
    //   11: ixor
    //   12: istore_2
    //   13: goto -> 81
    //   16: goto -> 132
    //   19: aload_0
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/Selector;
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   30: aload_0
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/nio/channels/SocketChannel;
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   41: goto -> 44
    //   44: ldc_w 995193822
    //   47: dup
    //   48: iushr
    //   49: ldc_w 1180808266
    //   52: ior
    //   53: ldc_w 2011430506
    //   56: iand
    //   57: istore_2
    //   58: goto -> 81
    //   61: ldc_w 1967378928
    //   64: istore_2
    //   65: goto -> 68
    //   68: goto -> 3
    //   71: astore_1
    //   72: aload_1
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   78: goto -> 132
    //   81: iload_2
    //   82: ldc_w 589144730
    //   85: isub
    //   86: ldc_w 10336955
    //   89: iadd
    //   90: ldc_w 1415358048
    //   93: ixor
    //   94: ldc_w 143924249
    //   97: isub
    //   98: ldc_w 703819812
    //   101: iadd
    //   102: ldc_w 1849774252
    //   105: isub
    //   106: lookupswitch default -> 16, 719023466 -> 16, 959494486 -> 19
    //   132: return
    // Exception table:
    //   from	to	target	type
    //   3	44	71	java/io/IOException
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 864
    //   3: ldc_w 1353861327
    //   6: goto -> 562
    //   9: ldc_w 1199230021
    //   12: goto -> 1359
    //   15: iand
    //   16: bipush #13
    //   18: goto -> 101
    //   21: dup
    //   22: getstatic fua.ppm : [Ljava/lang/invoke/MethodHandle;
    //   25: swap
    //   26: iload #10
    //   28: goto -> 292
    //   31: iand
    //   32: goto -> 360
    //   35: iadd
    //   36: goto -> 1353
    //   39: ldc_w 1352871072
    //   42: goto -> 64
    //   45: ishl
    //   46: ior
    //   47: goto -> 1219
    //   50: dup2
    //   51: goto -> 472
    //   54: ixor
    //   55: goto -> 1037
    //   58: if_icmpge -> 247
    //   61: goto -> 428
    //   64: iadd
    //   65: goto -> 919
    //   68: astore_0
    //   69: new java/lang/invoke/MutableCallSite
    //   72: dup
    //   73: aload_0
    //   74: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   77: areturn
    //   78: dup
    //   79: ldc_w 57344
    //   82: goto -> 15
    //   85: pop
    //   86: goto -> 682
    //   89: bipush #10
    //   91: ishr
    //   92: goto -> 1248
    //   95: bipush #57
    //   97: isub
    //   98: goto -> 304
    //   101: ishr
    //   102: swap
    //   103: iconst_3
    //   104: goto -> 196
    //   107: bipush #15
    //   109: goto -> 664
    //   112: ixor
    //   113: goto -> 1017
    //   116: imul
    //   117: goto -> 343
    //   120: aaload
    //   121: goto -> 893
    //   124: ldc_w 771049523
    //   127: goto -> 309
    //   130: ldc_w 552867184
    //   133: goto -> 1288
    //   136: i2c
    //   137: goto -> 402
    //   140: getstatic fua.ppm : [Ljava/lang/invoke/MethodHandle;
    //   143: iload #10
    //   145: goto -> 1055
    //   148: ldc_w 109476414
    //   151: goto -> 642
    //   154: dup
    //   155: dup2_x2
    //   156: pop2
    //   157: dup2_x2
    //   158: dup2_x1
    //   159: pop2
    //   160: invokevirtual setCharAt : (IC)V
    //   163: goto -> 1051
    //   166: ishl
    //   167: ior
    //   168: goto -> 177
    //   171: ishr
    //   172: swap
    //   173: iconst_5
    //   174: goto -> 800
    //   177: sipush #206
    //   180: isub
    //   181: goto -> 835
    //   184: isub
    //   185: goto -> 39
    //   188: iadd
    //   189: goto -> 907
    //   192: ior
    //   193: goto -> 841
    //   196: ishl
    //   197: ior
    //   198: goto -> 1010
    //   201: swap
    //   202: dup
    //   203: invokevirtual length : ()I
    //   206: swap
    //   207: dup_x2
    //   208: pop
    //   209: goto -> 383
    //   212: ldc_w 1715186572
    //   215: goto -> 54
    //   218: ior
    //   219: goto -> 769
    //   222: ixor
    //   223: goto -> 201
    //   226: ishr
    //   227: swap
    //   228: iconst_3
    //   229: goto -> 592
    //   232: ixor
    //   233: goto -> 658
    //   236: iand
    //   237: goto -> 505
    //   240: dup2
    //   241: invokevirtual charAt : (I)C
    //   244: goto -> 319
    //   247: pop2
    //   248: invokevirtual toString : ()Ljava/lang/String;
    //   251: ldc fua
    //   253: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   256: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   259: astore #6
    //   261: aload_3
    //   262: iconst_3
    //   263: aaload
    //   264: checkcast java/lang/String
    //   267: new java/lang/StringBuilder
    //   270: dup
    //   271: dup2_x1
    //   272: pop2
    //   273: invokespecial <init> : (Ljava/lang/String;)V
    //   276: ldc_w 464771685
    //   279: goto -> 1386
    //   282: iand
    //   283: bipush #14
    //   285: goto -> 1231
    //   288: isub
    //   289: goto -> 136
    //   292: ldc_w 1784122103
    //   295: goto -> 112
    //   298: ishr
    //   299: swap
    //   300: iconst_2
    //   301: goto -> 539
    //   304: bipush #48
    //   306: goto -> 885
    //   309: isub
    //   310: goto -> 556
    //   313: ldc_w -998437264
    //   316: goto -> 911
    //   319: sipush #237
    //   322: ixor
    //   323: goto -> 443
    //   326: ldc_w 552867184
    //   329: goto -> 786
    //   332: sipush #143
    //   335: goto -> 724
    //   338: bipush #34
    //   340: goto -> 288
    //   343: ldc_w 1905142745
    //   346: goto -> 222
    //   349: ixor
    //   350: goto -> 1188
    //   353: ishr
    //   354: swap
    //   355: bipush #11
    //   357: goto -> 1315
    //   360: iconst_2
    //   361: goto -> 747
    //   364: ldc_w 1347428488
    //   367: goto -> 638
    //   370: imul
    //   371: goto -> 867
    //   374: iand
    //   375: iconst_5
    //   376: goto -> 1061
    //   379: pop
    //   380: goto -> 1082
    //   383: dup2
    //   384: goto -> 1339
    //   387: dup
    //   388: goto -> 959
    //   391: dup2_x2
    //   392: pop2
    //   393: dup2_x2
    //   394: dup2_x1
    //   395: pop2
    //   396: invokevirtual setCharAt : (IC)V
    //   399: goto -> 986
    //   402: dup
    //   403: dup2_x2
    //   404: pop2
    //   405: dup2_x2
    //   406: dup2_x1
    //   407: pop2
    //   408: invokevirtual setCharAt : (IC)V
    //   411: goto -> 670
    //   414: aload_3
    //   415: iconst_4
    //   416: aaload
    //   417: checkcast java/lang/Integer
    //   420: invokevirtual intValue : ()I
    //   423: istore #10
    //   425: goto -> 140
    //   428: pop
    //   429: goto -> 948
    //   432: dup
    //   433: ldc_w 49152
    //   436: goto -> 282
    //   439: isub
    //   440: goto -> 809
    //   443: dup
    //   444: ldc_w 63488
    //   447: goto -> 450
    //   450: iand
    //   451: bipush #11
    //   453: goto -> 171
    //   456: iadd
    //   457: goto -> 130
    //   460: dup
    //   461: goto -> 581
    //   464: ixor
    //   465: goto -> 364
    //   468: isub
    //   469: goto -> 652
    //   472: if_icmpge -> 611
    //   475: goto -> 379
    //   478: iadd
    //   479: goto -> 1333
    //   482: new java/lang/UnsupportedOperationException
    //   485: dup
    //   486: ldc_w 'Unsupported handle type!'
    //   489: invokespecial <init> : (Ljava/lang/String;)V
    //   492: athrow
    //   493: ldc_w 1287822986
    //   496: goto -> 850
    //   499: ldc_w 1270570573
    //   502: goto -> 805
    //   505: bipush #14
    //   507: goto -> 298
    //   510: ishr
    //   511: swap
    //   512: iconst_4
    //   513: goto -> 1005
    //   516: ldc_w 2061603940
    //   519: goto -> 938
    //   522: aload_2
    //   523: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   526: goto -> 68
    //   529: dup
    //   530: goto -> 391
    //   533: bipush #101
    //   535: iadd
    //   536: goto -> 780
    //   539: ishl
    //   540: goto -> 218
    //   543: iand
    //   544: bipush #13
    //   546: goto -> 226
    //   549: goto -> 201
    //   552: ixor
    //   553: goto -> 1068
    //   556: ldc_w 792314801
    //   559: goto -> 478
    //   562: isub
    //   563: goto -> 942
    //   566: iconst_1
    //   567: ior
    //   568: goto -> 1089
    //   571: ior
    //   572: goto -> 338
    //   575: iand
    //   576: bipush #15
    //   578: goto -> 822
    //   581: ldc_w 49152
    //   584: goto -> 236
    //   587: iushr
    //   588: isub
    //   589: goto -> 994
    //   592: ishl
    //   593: ior
    //   594: goto -> 857
    //   597: isub
    //   598: goto -> 718
    //   601: bipush #45
    //   603: iadd
    //   604: goto -> 646
    //   607: iadd
    //   608: goto -> 1136
    //   611: pop2
    //   612: invokevirtual toString : ()Ljava/lang/String;
    //   615: astore #5
    //   617: aload_3
    //   618: iconst_2
    //   619: aaload
    //   620: checkcast java/lang/String
    //   623: new java/lang/StringBuilder
    //   626: dup
    //   627: dup2_x1
    //   628: pop2
    //   629: invokespecial <init> : (Ljava/lang/String;)V
    //   632: ldc_w 625823960
    //   635: goto -> 1027
    //   638: isub
    //   639: goto -> 516
    //   642: iadd
    //   643: goto -> 326
    //   646: dup
    //   647: ldc 32768
    //   649: goto -> 575
    //   652: ldc_w 2126942330
    //   655: goto -> 184
    //   658: ldc_w 1154135718
    //   661: goto -> 714
    //   664: ishr
    //   665: swap
    //   666: iconst_1
    //   667: goto -> 1237
    //   670: pop
    //   671: goto -> 1102
    //   674: iadd
    //   675: goto -> 9
    //   678: iadd
    //   679: goto -> 1380
    //   682: aload_3
    //   683: iconst_0
    //   684: aaload
    //   685: checkcast java/lang/Integer
    //   688: invokevirtual intValue : ()I
    //   691: istore #4
    //   693: aload_3
    //   694: iconst_1
    //   695: aaload
    //   696: checkcast java/lang/String
    //   699: new java/lang/StringBuilder
    //   702: dup
    //   703: dup2_x1
    //   704: pop2
    //   705: invokespecial <init> : (Ljava/lang/String;)V
    //   708: ldc_w 1453009619
    //   711: goto -> 774
    //   714: iadd
    //   715: goto -> 212
    //   718: ldc_w 1617248375
    //   721: goto -> 232
    //   724: iadd
    //   725: goto -> 871
    //   728: dup
    //   729: ldc_w 61440
    //   732: goto -> 794
    //   735: sipush #153
    //   738: goto -> 188
    //   741: ldc_w 65532
    //   744: goto -> 31
    //   747: ishr
    //   748: swap
    //   749: bipush #14
    //   751: goto -> 1284
    //   754: aload_0
    //   755: aload #7
    //   757: aload #5
    //   759: aload #6
    //   761: ldc fua
    //   763: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   766: goto -> 21
    //   769: bipush #36
    //   771: goto -> 1078
    //   774: ldc_w -23921285
    //   777: goto -> 790
    //   780: bipush #38
    //   782: isub
    //   783: goto -> 1208
    //   786: ixor
    //   787: goto -> 120
    //   790: iand
    //   791: goto -> 1096
    //   794: iand
    //   795: bipush #12
    //   797: goto -> 510
    //   800: ishl
    //   801: ior
    //   802: goto -> 533
    //   805: ixor
    //   806: goto -> 1215
    //   809: ldc_w 1617248375
    //   812: goto -> 1311
    //   815: sipush #206
    //   818: iadd
    //   819: goto -> 432
    //   822: ishr
    //   823: swap
    //   824: iconst_1
    //   825: goto -> 1203
    //   828: sipush #216
    //   831: iadd
    //   832: goto -> 601
    //   835: bipush #83
    //   837: iadd
    //   838: goto -> 78
    //   841: ldc_w 403904771
    //   844: goto -> 955
    //   847: goto -> 1273
    //   850: ldc_w 1828113397
    //   853: imul
    //   854: goto -> 566
    //   857: sipush #244
    //   860: ixor
    //   861: goto -> 1023
    //   864: goto -> 414
    //   867: iconst_0
    //   868: goto -> 192
    //   871: sipush #128
    //   874: goto -> 1349
    //   877: i2c
    //   878: goto -> 154
    //   881: dup2
    //   882: goto -> 58
    //   885: isub
    //   886: goto -> 889
    //   889: dup
    //   890: goto -> 925
    //   893: dup
    //   894: ifnonnull -> 21
    //   897: goto -> 85
    //   900: dup
    //   901: ldc_w 57344
    //   904: goto -> 543
    //   907: dup
    //   908: goto -> 741
    //   911: dup
    //   912: dup_x1
    //   913: goto -> 587
    //   916: goto -> 1256
    //   919: ldc_w 632598804
    //   922: goto -> 464
    //   925: ldc 32768
    //   927: goto -> 1033
    //   930: iadd
    //   931: goto -> 124
    //   934: isub
    //   935: goto -> 499
    //   938: ixor
    //   939: goto -> 1108
    //   942: ldc_w 109476414
    //   945: goto -> 456
    //   948: dup2
    //   949: invokevirtual charAt : (I)C
    //   952: goto -> 95
    //   955: iand
    //   956: goto -> 1256
    //   959: ldc_w 64512
    //   962: iand
    //   963: goto -> 89
    //   966: pop2
    //   967: invokevirtual toString : ()Ljava/lang/String;
    //   970: iconst_0
    //   971: ldc fua
    //   973: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   976: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   979: astore #7
    //   981: iload #4
    //   983: goto -> 1267
    //   986: pop
    //   987: goto -> 493
    //   990: pop
    //   991: goto -> 240
    //   994: ldc_w -998487566
    //   997: ixor
    //   998: goto -> 1047
    //   1001: ior
    //   1002: goto -> 332
    //   1005: ishl
    //   1006: ior
    //   1007: goto -> 815
    //   1010: dup
    //   1011: ldc_w 65504
    //   1014: goto -> 1194
    //   1017: ldc_w 1060908871
    //   1020: goto -> 597
    //   1023: i2c
    //   1024: goto -> 529
    //   1027: ldc_w -1733718956
    //   1030: goto -> 370
    //   1033: iand
    //   1034: goto -> 107
    //   1037: ldc_w 2122500201
    //   1040: goto -> 35
    //   1043: iadd
    //   1044: goto -> 847
    //   1047: iadd
    //   1048: goto -> 549
    //   1051: pop
    //   1052: goto -> 313
    //   1055: ldc_w 1784122103
    //   1058: goto -> 349
    //   1061: ishr
    //   1062: swap
    //   1063: bipush #11
    //   1065: goto -> 166
    //   1068: ldc_w 2122500201
    //   1071: goto -> 674
    //   1074: ixor
    //   1075: goto -> 1273
    //   1078: iadd
    //   1079: goto -> 735
    //   1082: dup2
    //   1083: invokevirtual charAt : (I)C
    //   1086: goto -> 387
    //   1089: ldc_w -1542810995
    //   1092: iand
    //   1093: goto -> 1043
    //   1096: ldc_w 1452419155
    //   1099: goto -> 1074
    //   1102: ldc_w 845475928
    //   1105: goto -> 1305
    //   1108: ldc_w 1439297440
    //   1111: goto -> 607
    //   1114: aload_0
    //   1115: aload #7
    //   1117: aload #6
    //   1119: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1122: goto -> 21
    //   1125: swap
    //   1126: aastore
    //   1127: goto -> 522
    //   1130: ldc_w 1353861327
    //   1133: goto -> 1199
    //   1136: lookupswitch default -> 482, 36104610 -> 1292, 695128166 -> 1320, 1524202253 -> 1320, 1774509971 -> 1114, 1842172817 -> 754
    //   1188: ldc_w 1060908871
    //   1191: goto -> 439
    //   1194: iand
    //   1195: iconst_5
    //   1196: goto -> 353
    //   1199: isub
    //   1200: goto -> 148
    //   1203: ishl
    //   1204: ior
    //   1205: goto -> 728
    //   1208: dup
    //   1209: ldc_w 65504
    //   1212: goto -> 1369
    //   1215: iadd
    //   1216: goto -> 916
    //   1219: dup
    //   1220: ldc_w 65504
    //   1223: goto -> 374
    //   1226: ishl
    //   1227: ior
    //   1228: goto -> 900
    //   1231: ishr
    //   1232: swap
    //   1233: iconst_2
    //   1234: goto -> 1226
    //   1237: ishl
    //   1238: goto -> 1001
    //   1241: ishr
    //   1242: swap
    //   1243: bipush #11
    //   1245: goto -> 45
    //   1248: swap
    //   1249: bipush #6
    //   1251: ishl
    //   1252: ior
    //   1253: goto -> 1374
    //   1256: swap
    //   1257: dup
    //   1258: invokevirtual length : ()I
    //   1261: swap
    //   1262: dup_x2
    //   1263: pop
    //   1264: goto -> 881
    //   1267: ldc_w 1180492022
    //   1270: goto -> 930
    //   1273: swap
    //   1274: dup
    //   1275: invokevirtual length : ()I
    //   1278: swap
    //   1279: dup_x2
    //   1280: pop
    //   1281: goto -> 50
    //   1284: ishl
    //   1285: goto -> 571
    //   1288: ixor
    //   1289: goto -> 1125
    //   1292: aload_0
    //   1293: aload #7
    //   1295: aload #5
    //   1297: aload #6
    //   1299: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1302: goto -> 21
    //   1305: ldc_w -425094644
    //   1308: goto -> 934
    //   1311: ixor
    //   1312: goto -> 1363
    //   1315: ishl
    //   1316: ior
    //   1317: goto -> 877
    //   1320: aload_0
    //   1321: aload #7
    //   1323: aload #5
    //   1325: aload #6
    //   1327: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1330: goto -> 21
    //   1333: ldc_w 347089500
    //   1336: goto -> 468
    //   1339: if_icmpge -> 966
    //   1342: goto -> 990
    //   1345: isub
    //   1346: goto -> 3
    //   1349: isub
    //   1350: goto -> 460
    //   1353: ldc_w 1199230021
    //   1356: goto -> 1345
    //   1359: isub
    //   1360: goto -> 1130
    //   1363: ldc_w 1154135718
    //   1366: goto -> 678
    //   1369: iand
    //   1370: iconst_5
    //   1371: goto -> 1241
    //   1374: bipush #61
    //   1376: isub
    //   1377: goto -> 828
    //   1380: ldc_w 1715186572
    //   1383: goto -> 552
    //   1386: dup
    //   1387: goto -> 116
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1160
    //   3: swap
    //   4: dup
    //   5: invokevirtual length : ()I
    //   8: swap
    //   9: dup_x2
    //   10: pop
    //   11: goto -> 172
    //   14: sipush #166
    //   17: goto -> 277
    //   20: ldc_w 1867733761
    //   23: goto -> 1044
    //   26: pop
    //   27: goto -> 1066
    //   30: ldc_w 235467440
    //   33: goto -> 1235
    //   36: sipush #193
    //   39: goto -> 987
    //   42: ishl
    //   43: goto -> 1086
    //   46: iadd
    //   47: goto -> 36
    //   50: ior
    //   51: goto -> 359
    //   54: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   57: goto -> 1142
    //   60: iadd
    //   61: goto -> 295
    //   64: ixor
    //   65: goto -> 372
    //   68: dup
    //   69: ifnonnull -> 1142
    //   72: goto -> 327
    //   75: dup2
    //   76: invokevirtual charAt : (I)C
    //   79: goto -> 812
    //   82: goto -> 489
    //   85: ixor
    //   86: goto -> 898
    //   89: ixor
    //   90: goto -> 3
    //   93: sipush #146
    //   96: isub
    //   97: goto -> 869
    //   100: lookupswitch default -> 402, 193804661 -> 54, 573510179 -> 457, 1718807070 -> 1198, 2016138250 -> 243
    //   144: dup
    //   145: goto -> 846
    //   148: dup
    //   149: ldc_w 65024
    //   152: iand
    //   153: bipush #9
    //   155: ishr
    //   156: swap
    //   157: bipush #7
    //   159: ishl
    //   160: ior
    //   161: goto -> 891
    //   164: ixor
    //   165: goto -> 214
    //   168: ixor
    //   169: goto -> 1075
    //   172: dup2
    //   173: if_icmpge -> 1163
    //   176: goto -> 1210
    //   179: iadd
    //   180: goto -> 315
    //   183: goto -> 637
    //   186: bipush #16
    //   188: goto -> 1116
    //   191: isub
    //   192: goto -> 439
    //   195: pop
    //   196: goto -> 433
    //   199: isub
    //   200: goto -> 836
    //   203: swap
    //   204: dup
    //   205: invokevirtual length : ()I
    //   208: swap
    //   209: dup_x2
    //   210: pop
    //   211: goto -> 816
    //   214: ldc_w 68827616
    //   217: goto -> 512
    //   220: ldc_w 1891925298
    //   223: goto -> 1214
    //   226: ishr
    //   227: swap
    //   228: bipush #6
    //   230: goto -> 42
    //   233: pop
    //   234: goto -> 537
    //   237: ldc_w 235467440
    //   240: goto -> 168
    //   243: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   246: goto -> 1142
    //   249: ixor
    //   250: goto -> 203
    //   253: ldc_w -1164218079
    //   256: goto -> 929
    //   259: iadd
    //   260: goto -> 1277
    //   263: ldc_w 788630229
    //   266: goto -> 85
    //   269: dup
    //   270: goto -> 806
    //   273: iadd
    //   274: goto -> 800
    //   277: iadd
    //   278: goto -> 1269
    //   281: ior
    //   282: goto -> 863
    //   285: iadd
    //   286: goto -> 685
    //   289: ldc_w 1280729613
    //   292: goto -> 273
    //   295: dup
    //   296: goto -> 341
    //   299: bipush #37
    //   301: iadd
    //   302: goto -> 1150
    //   305: ixor
    //   306: goto -> 951
    //   309: sipush #134
    //   312: goto -> 561
    //   315: ldc_w 1776665650
    //   318: goto -> 468
    //   321: sipush #154
    //   324: goto -> 544
    //   327: pop
    //   328: goto -> 183
    //   331: ior
    //   332: goto -> 857
    //   335: ldc_w 2142374270
    //   338: goto -> 285
    //   341: ldc_w 65528
    //   344: goto -> 616
    //   347: dup2
    //   348: goto -> 788
    //   351: getstatic fua.ppm : [Ljava/lang/invoke/MethodHandle;
    //   354: iload #10
    //   356: goto -> 945
    //   359: bipush #89
    //   361: goto -> 713
    //   364: iconst_0
    //   365: goto -> 331
    //   368: iand
    //   369: goto -> 1039
    //   372: swap
    //   373: aastore
    //   374: goto -> 482
    //   377: dup
    //   378: ldc_w 65504
    //   381: iand
    //   382: iconst_5
    //   383: ishr
    //   384: swap
    //   385: bipush #11
    //   387: ishl
    //   388: ior
    //   389: goto -> 757
    //   392: astore_0
    //   393: new java/lang/invoke/MutableCallSite
    //   396: dup
    //   397: aload_0
    //   398: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   401: areturn
    //   402: new java/lang/UnsupportedOperationException
    //   405: dup
    //   406: ldc_w 'Unsupported handle type!'
    //   409: invokespecial <init> : (Ljava/lang/String;)V
    //   412: athrow
    //   413: iadd
    //   414: goto -> 451
    //   417: ldc_w -1134485436
    //   420: goto -> 973
    //   423: ixor
    //   424: goto -> 1204
    //   427: bipush #98
    //   429: iadd
    //   430: goto -> 269
    //   433: ldc_w 1204159116
    //   436: goto -> 585
    //   439: ldc_w 1065204937
    //   442: goto -> 612
    //   445: ldc_w 596572704
    //   448: goto -> 1031
    //   451: ldc_w 409789916
    //   454: goto -> 423
    //   457: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   460: goto -> 1142
    //   463: bipush #20
    //   465: goto -> 979
    //   468: isub
    //   469: goto -> 100
    //   472: ldc_w 1731842180
    //   475: goto -> 1126
    //   478: dup
    //   479: goto -> 553
    //   482: aload_2
    //   483: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   486: goto -> 392
    //   489: swap
    //   490: dup
    //   491: invokevirtual length : ()I
    //   494: swap
    //   495: dup_x2
    //   496: pop
    //   497: goto -> 347
    //   500: sipush #206
    //   503: goto -> 46
    //   506: bipush #15
    //   508: ishr
    //   509: goto -> 1136
    //   512: isub
    //   513: goto -> 1287
    //   516: ldc_w 1065204937
    //   519: goto -> 1094
    //   522: ldc_w -1937406153
    //   525: goto -> 1052
    //   528: ixor
    //   529: goto -> 30
    //   532: bipush #101
    //   534: goto -> 1108
    //   537: dup2
    //   538: invokevirtual charAt : (I)C
    //   541: goto -> 427
    //   544: ixor
    //   545: goto -> 573
    //   548: bipush #91
    //   550: goto -> 832
    //   553: ior
    //   554: goto -> 826
    //   557: ixor
    //   558: goto -> 1112
    //   561: ixor
    //   562: goto -> 500
    //   565: ixor
    //   566: goto -> 237
    //   569: ixor
    //   570: goto -> 679
    //   573: i2c
    //   574: goto -> 144
    //   577: i2c
    //   578: goto -> 933
    //   581: iand
    //   582: goto -> 489
    //   585: ldc_w -448450658
    //   588: dup
    //   589: iushr
    //   590: ishr
    //   591: goto -> 1081
    //   594: iconst_3
    //   595: goto -> 701
    //   598: ixor
    //   599: goto -> 14
    //   602: ldc_w 1928491725
    //   605: goto -> 842
    //   608: iand
    //   609: goto -> 708
    //   612: ixor
    //   613: goto -> 1192
    //   616: iand
    //   617: goto -> 594
    //   620: iconst_0
    //   621: istore #11
    //   623: aload_3
    //   624: iconst_4
    //   625: aaload
    //   626: checkcast java/lang/Integer
    //   629: invokevirtual intValue : ()I
    //   632: istore #10
    //   634: goto -> 351
    //   637: aload_3
    //   638: iconst_0
    //   639: aaload
    //   640: checkcast java/lang/Integer
    //   643: invokevirtual intValue : ()I
    //   646: istore #4
    //   648: aload_3
    //   649: iconst_1
    //   650: aaload
    //   651: checkcast java/lang/String
    //   654: new java/lang/StringBuilder
    //   657: dup
    //   658: dup2_x1
    //   659: pop2
    //   660: invokespecial <init> : (Ljava/lang/String;)V
    //   663: ldc_w -111781222
    //   666: goto -> 1293
    //   669: ishr
    //   670: swap
    //   671: iconst_3
    //   672: goto -> 1035
    //   675: ior
    //   676: goto -> 778
    //   679: ldc_w 171959427
    //   682: goto -> 179
    //   685: ldc_w 596572704
    //   688: goto -> 784
    //   691: pop
    //   692: goto -> 417
    //   695: ldc_w 388036885
    //   698: goto -> 528
    //   701: ishr
    //   702: swap
    //   703: bipush #13
    //   705: goto -> 1283
    //   708: bipush #10
    //   710: goto -> 226
    //   713: ixor
    //   714: goto -> 321
    //   717: bipush #63
    //   719: goto -> 60
    //   722: iadd
    //   723: goto -> 445
    //   726: ldc_w 1280729613
    //   729: goto -> 259
    //   732: ldc_w 1535308420
    //   735: goto -> 887
    //   738: ldc_w 1867733761
    //   741: goto -> 191
    //   744: if_icmpge -> 902
    //   747: goto -> 1324
    //   750: dup2
    //   751: invokevirtual charAt : (I)C
    //   754: goto -> 93
    //   757: dup
    //   758: ldc_w 65532
    //   761: iand
    //   762: iconst_2
    //   763: ishr
    //   764: swap
    //   765: bipush #14
    //   767: ishl
    //   768: ior
    //   769: goto -> 148
    //   772: ldc_w 564542276
    //   775: goto -> 983
    //   778: sipush #242
    //   781: goto -> 305
    //   784: isub
    //   785: goto -> 726
    //   788: if_icmpge -> 991
    //   791: goto -> 233
    //   794: ldc_w 57344
    //   797: goto -> 368
    //   800: ldc_w 16752795
    //   803: goto -> 557
    //   806: ldc_w 64512
    //   809: goto -> 608
    //   812: dup
    //   813: goto -> 1154
    //   816: dup2
    //   817: goto -> 744
    //   820: ldc_w 1522831993
    //   823: goto -> 164
    //   826: ldc_w 855845041
    //   829: goto -> 89
    //   832: ixor
    //   833: goto -> 463
    //   836: sipush #154
    //   839: goto -> 961
    //   842: ixor
    //   843: goto -> 738
    //   846: dup2_x2
    //   847: pop2
    //   848: dup2_x2
    //   849: dup2_x1
    //   850: pop2
    //   851: invokevirtual setCharAt : (IC)V
    //   854: goto -> 26
    //   857: ldc_w 38158368
    //   860: goto -> 581
    //   863: sipush #224
    //   866: goto -> 199
    //   869: dup
    //   870: ldc_w 57344
    //   873: iand
    //   874: bipush #13
    //   876: ishr
    //   877: swap
    //   878: iconst_3
    //   879: ishl
    //   880: ior
    //   881: goto -> 1299
    //   884: goto -> 482
    //   887: iadd
    //   888: goto -> 772
    //   891: sipush #230
    //   894: isub
    //   895: goto -> 299
    //   898: iadd
    //   899: goto -> 1239
    //   902: pop2
    //   903: invokevirtual toString : ()Ljava/lang/String;
    //   906: astore #5
    //   908: aload_3
    //   909: iconst_2
    //   910: aaload
    //   911: checkcast java/lang/String
    //   914: new java/lang/StringBuilder
    //   917: dup
    //   918: dup2_x1
    //   919: pop2
    //   920: invokespecial <init> : (Ljava/lang/String;)V
    //   923: ldc_w -744817311
    //   926: goto -> 472
    //   929: ixor
    //   930: goto -> 969
    //   933: dup
    //   934: dup2_x2
    //   935: pop2
    //   936: dup2_x2
    //   937: dup2_x1
    //   938: pop2
    //   939: invokevirtual setCharAt : (IC)V
    //   942: goto -> 691
    //   945: ldc_w 252597273
    //   948: goto -> 1090
    //   951: sipush #238
    //   954: goto -> 598
    //   957: iconst_0
    //   958: goto -> 965
    //   961: ixor
    //   962: goto -> 1027
    //   965: iand
    //   966: goto -> 186
    //   969: iadd
    //   970: goto -> 82
    //   973: ldc_w 117068132
    //   976: goto -> 1048
    //   979: iadd
    //   980: goto -> 717
    //   983: isub
    //   984: goto -> 220
    //   987: ixor
    //   988: goto -> 577
    //   991: pop2
    //   992: invokevirtual toString : ()Ljava/lang/String;
    //   995: iconst_0
    //   996: ldc fua
    //   998: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1001: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1004: astore #6
    //   1006: aload_3
    //   1007: iconst_3
    //   1008: aaload
    //   1009: checkcast java/lang/String
    //   1012: new java/lang/StringBuilder
    //   1015: dup
    //   1016: dup2_x1
    //   1017: pop2
    //   1018: invokespecial <init> : (Ljava/lang/String;)V
    //   1021: ldc_w 855845041
    //   1024: goto -> 478
    //   1027: dup
    //   1028: goto -> 957
    //   1031: isub
    //   1032: goto -> 289
    //   1035: ishl
    //   1036: goto -> 50
    //   1039: bipush #13
    //   1041: goto -> 669
    //   1044: isub
    //   1045: goto -> 516
    //   1048: ixor
    //   1049: goto -> 253
    //   1052: ixor
    //   1053: goto -> 263
    //   1056: ldc_w 130724564
    //   1059: goto -> 249
    //   1062: iadd
    //   1063: goto -> 1072
    //   1066: ldc_w -1551626781
    //   1069: goto -> 522
    //   1072: goto -> 3
    //   1075: ldc_w 2142374270
    //   1078: goto -> 722
    //   1081: iconst_0
    //   1082: ior
    //   1083: goto -> 1228
    //   1086: ior
    //   1087: goto -> 532
    //   1090: ixor
    //   1091: goto -> 602
    //   1094: ixor
    //   1095: goto -> 695
    //   1098: dup
    //   1099: getstatic fua.ppm : [Ljava/lang/invoke/MethodHandle;
    //   1102: swap
    //   1103: iload #10
    //   1105: goto -> 1332
    //   1108: isub
    //   1109: goto -> 548
    //   1112: aaload
    //   1113: goto -> 68
    //   1116: ishr
    //   1117: swap
    //   1118: iconst_0
    //   1119: goto -> 1224
    //   1122: ior
    //   1123: goto -> 309
    //   1126: ishr
    //   1127: goto -> 364
    //   1130: nop
    //   1131: nop
    //   1132: nop
    //   1133: nop
    //   1134: nop
    //   1135: athrow
    //   1136: swap
    //   1137: iconst_1
    //   1138: ishl
    //   1139: goto -> 281
    //   1142: iload #11
    //   1144: ifeq -> 1098
    //   1147: goto -> 884
    //   1150: i2c
    //   1151: goto -> 1312
    //   1154: ldc 32768
    //   1156: iand
    //   1157: goto -> 506
    //   1160: goto -> 620
    //   1163: pop2
    //   1164: invokevirtual toString : ()Ljava/lang/String;
    //   1167: ldc fua
    //   1169: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1172: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1175: invokevirtual returnType : ()Ljava/lang/Class;
    //   1178: astore #7
    //   1180: aload_0
    //   1181: aload #6
    //   1183: aload #5
    //   1185: aload #7
    //   1187: iload #4
    //   1189: goto -> 732
    //   1192: ldc_w 388036885
    //   1195: goto -> 565
    //   1198: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1201: goto -> 1142
    //   1204: ldc_w 2050350639
    //   1207: goto -> 569
    //   1210: pop
    //   1211: goto -> 750
    //   1214: ixor
    //   1215: goto -> 820
    //   1218: ldc_w 1928491725
    //   1221: goto -> 1273
    //   1224: ishl
    //   1225: goto -> 675
    //   1228: ldc_w -1794950365
    //   1231: iand
    //   1232: goto -> 1062
    //   1235: ixor
    //   1236: goto -> 335
    //   1239: goto -> 203
    //   1242: dup
    //   1243: ldc_w 64512
    //   1246: iand
    //   1247: bipush #10
    //   1249: ishr
    //   1250: swap
    //   1251: bipush #6
    //   1253: ishl
    //   1254: ior
    //   1255: goto -> 1258
    //   1258: sipush #200
    //   1261: ixor
    //   1262: goto -> 377
    //   1265: iushr
    //   1266: goto -> 1056
    //   1269: dup
    //   1270: goto -> 794
    //   1273: ixor
    //   1274: goto -> 20
    //   1277: ldc_w 16752795
    //   1280: goto -> 64
    //   1283: ishl
    //   1284: goto -> 1122
    //   1287: ldc_w 41699584
    //   1290: goto -> 413
    //   1293: ldc_w 1000946981
    //   1296: goto -> 1265
    //   1299: dup
    //   1300: iconst_0
    //   1301: iand
    //   1302: bipush #16
    //   1304: ishr
    //   1305: swap
    //   1306: iconst_0
    //   1307: ishl
    //   1308: ior
    //   1309: goto -> 1242
    //   1312: dup
    //   1313: dup2_x2
    //   1314: pop2
    //   1315: dup2_x2
    //   1316: dup2_x1
    //   1317: pop2
    //   1318: invokevirtual setCharAt : (IC)V
    //   1321: goto -> 195
    //   1324: pop
    //   1325: goto -> 75
    //   1328: ixor
    //   1329: goto -> 1218
    //   1332: ldc_w 252597273
    //   1335: goto -> 1328
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\fua.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */