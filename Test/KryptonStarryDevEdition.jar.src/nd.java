import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import net.minecraft.class_2818;
import net.minecraft.class_6574;

public class nd extends usf {
  public kq xee;
  
  public double[] do;
  
  public class_6574 tr;
  
  public ExecutorService hmv;
  
  public HashSet snf;
  
  public static final MethodHandle[] pgk = new MethodHandle[-828779736 >> 290664756 ^ 0xFFFFFC86];
  
  public nd() {
    // Byte code:
    //   0: goto -> 226
    //   3: swap
    //   4: ldc -1325629654
    //   6: ldc 1868511946
    //   8: iadd
    //   9: ldc 542882303
    //   11: ixor
    //   12: dup2
    //   13: if_icmpge -> 91
    //   16: pop
    //   17: dup2
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   23: bipush #19
    //   25: isub
    //   26: dup
    //   27: ldc 57344
    //   29: iand
    //   30: bipush #13
    //   32: ishr
    //   33: swap
    //   34: iconst_3
    //   35: ishl
    //   36: ior
    //   37: iconst_4
    //   38: ixor
    //   39: dup
    //   40: iconst_0
    //   41: iand
    //   42: bipush #16
    //   44: ishr
    //   45: swap
    //   46: iconst_0
    //   47: ishl
    //   48: ior
    //   49: dup
    //   50: ldc 64512
    //   52: iand
    //   53: bipush #10
    //   55: ishr
    //   56: swap
    //   57: bipush #6
    //   59: ishl
    //   60: ior
    //   61: i2c
    //   62: dup
    //   63: dup2_x2
    //   64: pop2
    //   65: dup2_x2
    //   66: dup2_x1
    //   67: pop2
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   73: pop
    //   74: ldc 170156161
    //   76: dup
    //   77: ldc -1230774583
    //   79: ixor
    //   80: ishr
    //   81: iconst_1
    //   82: ior
    //   83: ldc 1048597391
    //   85: iand
    //   86: iadd
    //   87: swap
    //   88: goto -> 3
    //   91: pop2
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   97: ldc ''
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   104: checkcast kq
    //   107: putfield xee : Lkq;
    //   110: aload_0
    //   111: bipush #8
    //   113: newarray double
    //   115: dup
    //   116: iconst_0
    //   117: dconst_1
    //   118: dastore
    //   119: dup
    //   120: iconst_1
    //   121: ldc2_w 0.875
    //   124: dastore
    //   125: dup
    //   126: iconst_2
    //   127: ldc2_w 0.75
    //   130: dastore
    //   131: dup
    //   132: iconst_3
    //   133: ldc2_w 0.625
    //   136: dastore
    //   137: dup
    //   138: iconst_4
    //   139: ldc2_w 0.5
    //   142: dastore
    //   143: dup
    //   144: iconst_5
    //   145: ldc2_w 0.375
    //   148: dastore
    //   149: dup
    //   150: bipush #6
    //   152: ldc2_w 0.25
    //   155: dastore
    //   156: dup
    //   157: bipush #7
    //   159: ldc2_w 0.125
    //   162: dastore
    //   163: putfield do : [D
    //   166: aload_0
    //   167: iconst_1
    //   168: anewarray qee
    //   171: dup
    //   172: iconst_0
    //   173: aload_0
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   179: aastore
    //   180: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   185: return
    //   186: pop2
    //   187: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   192: iconst_m1
    //   193: <illegal opcode> JNT : ()Lyb;
    //   198: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   201: aload_0
    //   202: ldc -614761483
    //   204: dup
    //   205: ldc -1715835405
    //   207: ior
    //   208: iushr
    //   209: sipush #438
    //   212: ixor
    //   213: ldc 'ꦓ늓뤓묓늓뤓逓ꦓ늓늓눓'
    //   215: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   220: checkcast java/lang/StringBuilder
    //   223: goto -> 3
    //   226: goto -> 338
    //   229: swap
    //   230: ldc 1987126730
    //   232: ldc 1626556308
    //   234: dup_x1
    //   235: ior
    //   236: ior
    //   237: bipush #36
    //   239: ior
    //   240: ldc -2012706761
    //   242: iand
    //   243: dup2
    //   244: if_icmpge -> 186
    //   247: pop
    //   248: dup2
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   254: sipush #134
    //   257: ixor
    //   258: sipush #197
    //   261: iadd
    //   262: bipush #51
    //   264: isub
    //   265: bipush #70
    //   267: ixor
    //   268: dup
    //   269: ldc 65472
    //   271: iand
    //   272: bipush #6
    //   274: ishr
    //   275: swap
    //   276: bipush #10
    //   278: ishl
    //   279: ior
    //   280: i2c
    //   281: dup
    //   282: dup2_x2
    //   283: pop2
    //   284: dup2_x2
    //   285: dup2_x1
    //   286: pop2
    //   287: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   292: pop
    //   293: ldc -1623013713
    //   295: ldc -2143594013
    //   297: isub
    //   298: iconst_1
    //   299: ior
    //   300: ldc 14712867
    //   302: iand
    //   303: iadd
    //   304: swap
    //   305: goto -> 229
    //   308: pop2
    //   309: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   314: ldc 979980805
    //   316: ldc -1524135970
    //   318: ldc -858568342
    //   320: ixor
    //   321: isub
    //   322: ldc -797670575
    //   324: ixor
    //   325: ldc 'ᆲ᧲᮲ᠲ᭲ܲ᭲ᳲ᭲ᬲ᧲ᝲ᧲ᩲᳲ᭲ܲᝲᤲᳲ᮲ᥲ᭲ܲᳲ᭲᧲᮲ᡲܲᝲᩲ᮲ᦲ᧲ᡲᳲᲲ៲ᢲᨲᣲܲ᭲ᣲᲲᶲᣲᲲܲ᭲ᣲᣲᠲ'
    //   327: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   332: checkcast java/lang/StringBuilder
    //   335: goto -> 229
    //   338: aload_0
    //   339: ldc -59676667
    //   341: dup
    //   342: isub
    //   343: iconst_0
    //   344: ixor
    //   345: ldc '쌝썭썭썥슅쎝쓅쓭쒵쓝슅쉵쓍쒵썥썭쐕'
    //   347: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   352: checkcast java/lang/StringBuilder
    //   355: goto -> 358
    //   358: swap
    //   359: ldc 1546574591
    //   361: dup
    //   362: ishr
    //   363: bipush #17
    //   365: ixor
    //   366: dup2
    //   367: if_icmpge -> 308
    //   370: pop
    //   371: dup2
    //   372: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   377: sipush #147
    //   380: ixor
    //   381: sipush #227
    //   384: isub
    //   385: dup
    //   386: ldc 49152
    //   388: iand
    //   389: bipush #14
    //   391: ishr
    //   392: swap
    //   393: iconst_2
    //   394: ishl
    //   395: ior
    //   396: sipush #207
    //   399: ixor
    //   400: dup
    //   401: ldc 65504
    //   403: iand
    //   404: iconst_5
    //   405: ishr
    //   406: swap
    //   407: bipush #11
    //   409: ishl
    //   410: ior
    //   411: i2c
    //   412: dup
    //   413: dup2_x2
    //   414: pop2
    //   415: dup2_x2
    //   416: dup2_x1
    //   417: pop2
    //   418: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   423: pop
    //   424: ldc 269310004
    //   426: ldc -570231232
    //   428: dup_x1
    //   429: iand
    //   430: iadd
    //   431: ldc -301775295
    //   433: ixor
    //   434: iadd
    //   435: swap
    //   436: goto -> 358
  }
  
  public void mg() {
    // Byte code:
    //   0: goto -> 175
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   19: lstore_1
    //   20: goto -> 26
    //   23: goto -> 263
    //   26: ldc -764037930
    //   28: dup
    //   29: dup
    //   30: isub
    //   31: ishr
    //   32: ldc -304854393
    //   34: ixor
    //   35: istore #4
    //   37: goto -> 183
    //   40: aload_0
    //   41: <illegal opcode> JNT : ()Ljava/util/concurrent/ExecutorService;
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/concurrent/ExecutorService;)V
    //   51: aload_0
    //   52: lload_1
    //   53: <illegal opcode> JNT : (J)Ljava/lang/Object;
    //   58: checkcast net/minecraft/class_6677
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6574;
    //   66: ldc -205253118
    //   68: ldc 642107091
    //   70: iadd
    //   71: ldc 436853973
    //   73: ixor
    //   74: ldc 'ȉȍȘȁȃȔȅȐȒǜȂȁȁȖȓȊȅȒȁ'
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   81: checkcast java/lang/StringBuilder
    //   84: goto -> 277
    //   87: pop2
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_5819;
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6574;
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;Lnet/minecraft/class_6574;)V
    //   108: aload_0
    //   109: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   114: checkcast java/util/HashSet
    //   117: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/HashSet;)V
    //   122: aload_0
    //   123: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   133: ifnull -> 159
    //   136: aload_0
    //   137: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   147: ifnull -> 159
    //   150: aload_0
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   156: goto -> 159
    //   159: ldc_w 86920512
    //   162: ldc_w 825819541
    //   165: ior
    //   166: ldc_w -1625718514
    //   169: ixor
    //   170: istore #4
    //   172: goto -> 183
    //   175: ldc_w 696410269
    //   178: istore #4
    //   180: goto -> 244
    //   183: iload #4
    //   185: ldc_w 780315246
    //   188: isub
    //   189: ldc_w 1539758760
    //   192: iadd
    //   193: ldc_w 1601679140
    //   196: isub
    //   197: ldc_w 2106028782
    //   200: isub
    //   201: ldc_w 1170175708
    //   204: isub
    //   205: ldc_w 1206659747
    //   208: isub
    //   209: lookupswitch default -> 23, 37448442 -> 23, 1824536964 -> 247, 2094521371 -> 40
    //   244: goto -> 3
    //   247: aload_0
    //   248: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   253: return
    //   254: astore_3
    //   255: aload_0
    //   256: iconst_0
    //   257: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   262: return
    //   263: ldc_w -1841163029
    //   266: dup
    //   267: ishl
    //   268: ldc_w -1432799374
    //   271: ixor
    //   272: istore #4
    //   274: goto -> 183
    //   277: swap
    //   278: ldc_w 2086187962
    //   281: ldc_w -1165745007
    //   284: ixor
    //   285: bipush #18
    //   287: ior
    //   288: ldc_w 673325271
    //   291: iand
    //   292: dup2
    //   293: if_icmpge -> 87
    //   296: pop
    //   297: dup2
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   303: dup
    //   304: iconst_0
    //   305: iand
    //   306: bipush #16
    //   308: ishr
    //   309: swap
    //   310: iconst_0
    //   311: ishl
    //   312: ior
    //   313: bipush #49
    //   315: isub
    //   316: sipush #135
    //   319: ixor
    //   320: bipush #39
    //   322: isub
    //   323: sipush #203
    //   326: isub
    //   327: i2c
    //   328: dup
    //   329: dup2_x2
    //   330: pop2
    //   331: dup2_x2
    //   332: dup2_x1
    //   333: pop2
    //   334: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   339: pop
    //   340: ldc_w 762286956
    //   343: ldc_w -1558104574
    //   346: iand
    //   347: iconst_1
    //   348: ior
    //   349: ldc_w -829536949
    //   352: iand
    //   353: iadd
    //   354: swap
    //   355: goto -> 277
    // Exception table:
    //   from	to	target	type
    //   3	26	254	java/lang/NumberFormatException
  }
  
  public void q() {
    // Byte code:
    //   0: goto -> 48
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: return
    //   10: aload_0
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   16: ifnull -> 3
    //   19: aload_0
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   30: ifne -> 3
    //   33: aload_0
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   44: pop
    //   45: goto -> 3
    //   48: goto -> 10
  }
  
  @bd
  public void aw(ih paramih) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/HashSet;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   17: return
  }
  
  @bd
  public void lg(rz paramrz) {
    // Byte code:
    //   0: goto -> 50
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   14: aload_1
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   25: aload_1
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;II)Lnet/minecraft/class_2818;
    //   41: astore_2
    //   42: aload_0
    //   43: aload_2
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   49: return
    //   50: goto -> 3
  }
  
  @bd
  public void jw(wy paramwy) {
    // Byte code:
    //   0: goto -> 200
    //   3: aload_3
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: i2d
    //   10: dstore #4
    //   12: aload_3
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   18: i2d
    //   19: dstore #6
    //   21: dload #4
    //   23: ldc2_w 16.0
    //   26: dadd
    //   27: dstore #8
    //   29: dload #6
    //   31: ldc2_w 16.0
    //   34: dadd
    //   35: dstore #10
    //   37: iconst_0
    //   38: sipush #255
    //   41: iconst_0
    //   42: bipush #100
    //   44: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   49: checkcast pw
    //   52: astore #12
    //   54: aload_1
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   60: dload #4
    //   62: ldc2_w 63.0
    //   65: dload #6
    //   67: dload #8
    //   69: ldc2_w 63.099998474121094
    //   72: dload #10
    //   74: aload #12
    //   76: aload #12
    //   78: <illegal opcode> JNT : ()Ltt;
    //   83: iconst_0
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   89: goto -> 114
    //   92: ldc_w -868774847
    //   95: ldc_w -953820744
    //   98: dup
    //   99: ior
    //   100: ishl
    //   101: ldc_w -1140382350
    //   104: ior
    //   105: ldc_w -1135122562
    //   108: iand
    //   109: istore #13
    //   111: goto -> 149
    //   114: ldc_w -525862963
    //   117: ldc_w 1794001343
    //   120: ishr
    //   121: ldc_w 531137036
    //   124: ior
    //   125: ldc_w 531401324
    //   128: iand
    //   129: istore #13
    //   131: goto -> 149
    //   134: aload_0
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/HashSet;
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   145: astore_2
    //   146: goto -> 114
    //   149: iload #13
    //   151: ldc_w 1448600763
    //   154: ixor
    //   155: ldc_w 291262660
    //   158: ixor
    //   159: ldc_w 1916040250
    //   162: iadd
    //   163: ldc_w 1066482680
    //   166: isub
    //   167: ldc_w 633799606
    //   170: iadd
    //   171: ldc_w 2115034225
    //   174: isub
    //   175: lookupswitch default -> 208, -714739564 -> 267, 855678362 -> 208
    //   200: ldc_w -323731275
    //   203: istore #13
    //   205: goto -> 134
    //   208: aload_2
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   214: ifeq -> 92
    //   217: aload_2
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   223: checkcast net/minecraft/class_1923
    //   226: astore_3
    //   227: aload_0
    //   228: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   233: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   238: aload_3
    //   239: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   244: aload_3
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;II)Z
    //   255: ifne -> 3
    //   258: aload_2
    //   259: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   264: goto -> 114
    //   267: return
  }
  
  public void nox() {
    // Byte code:
    //   0: goto -> 4
    //   3: return
    //   4: ldc_w 1719782327
    //   7: istore_3
    //   8: goto -> 93
    //   11: iload_3
    //   12: ldc_w 448808149
    //   15: ixor
    //   16: ldc_w 1731703898
    //   19: iadd
    //   20: ldc_w 114234276
    //   23: isub
    //   24: ldc_w 1471429261
    //   27: iadd
    //   28: ldc_w 261030975
    //   31: ixor
    //   32: ldc_w 635073328
    //   35: ixor
    //   36: lookupswitch default -> 3, 96577915 -> 64, 1610248023 -> 3
    //   64: aload_1
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   70: ifeq -> 122
    //   73: aload_1
    //   74: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   79: checkcast net/minecraft/class_2818
    //   82: astore_2
    //   83: aload_0
    //   84: aload_2
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   90: goto -> 107
    //   93: <illegal opcode> JNT : ()Ljava/util/List;
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   103: astore_1
    //   104: goto -> 107
    //   107: ldc_w 2007972697
    //   110: ldc_w 482952487
    //   113: imul
    //   114: ldc_w -1507180437
    //   117: ixor
    //   118: istore_3
    //   119: goto -> 11
    //   122: ldc_w 1123510984
    //   125: ldc_w -2117627985
    //   128: iushr
    //   129: ldc_w -1487767296
    //   132: ior
    //   133: ldc_w -279807552
    //   136: iand
    //   137: istore_3
    //   138: goto -> 11
  }
  
  public void su(class_2818 paramclass_2818) {
    // Byte code:
    //   0: goto -> 23
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   9: aload_0
    //   10: aload_1
    //   11: <illegal opcode> run : (Lnd;Lnet/minecraft/class_2818;)Ljava/lang/Runnable;
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    //   21: pop
    //   22: return
    //   23: goto -> 3
  }
  
  public boolean dv(int paramInt1, int paramInt2, int paramInt3) {
    // Byte code:
    //   0: goto -> 116
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)[D
    //   9: iload_2
    //   10: daload
    //   11: dstore #4
    //   13: aload_0
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6574;
    //   19: iload_1
    //   20: iload_2
    //   21: iload_3
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_5819;
    //   27: astore #6
    //   29: aload #6
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   36: f2d
    //   37: dload #4
    //   39: dcmpg
    //   40: ifge -> 156
    //   43: iconst_1
    //   44: goto -> 141
    //   47: ldc_w 1461945616
    //   50: ldc_w -939793048
    //   53: iushr
    //   54: ldc_w 1077844303
    //   57: ixor
    //   58: istore #7
    //   60: goto -> 63
    //   63: iload #7
    //   65: ldc_w 1414365971
    //   68: ixor
    //   69: ldc_w 1743227779
    //   72: isub
    //   73: ldc_w 583359486
    //   76: iadd
    //   77: ldc_w 605789142
    //   80: isub
    //   81: ldc_w 1983288538
    //   84: isub
    //   85: ldc_w 747462531
    //   88: iadd
    //   89: lookupswitch default -> 3, 540575942 -> 142, 1631402279 -> 3
    //   116: ldc_w 1582999938
    //   119: istore #7
    //   121: goto -> 148
    //   124: ldc_w 1248686049
    //   127: dup
    //   128: dup2
    //   129: isub
    //   130: iushr
    //   131: iushr
    //   132: ldc_w -1570456165
    //   135: ixor
    //   136: istore #7
    //   138: goto -> 63
    //   141: ireturn
    //   142: iload_2
    //   143: ifgt -> 47
    //   146: iconst_1
    //   147: ireturn
    //   148: iload_2
    //   149: bipush #8
    //   151: if_icmplt -> 124
    //   154: iconst_0
    //   155: ireturn
    //   156: iconst_0
    //   157: goto -> 141
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 129
    //   3: iconst_0
    //   4: goto -> 1005
    //   7: dup
    //   8: ldc_w 65520
    //   11: goto -> 318
    //   14: aload_0
    //   15: aload #7
    //   17: aload #5
    //   19: aload #6
    //   21: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   24: goto -> 357
    //   27: isub
    //   28: goto -> 435
    //   31: isub
    //   32: goto -> 367
    //   35: if_icmpge -> 1049
    //   38: goto -> 1222
    //   41: ixor
    //   42: goto -> 1157
    //   45: ixor
    //   46: goto -> 988
    //   49: i2c
    //   50: goto -> 1242
    //   53: aload_0
    //   54: aload #7
    //   56: aload #6
    //   58: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   61: goto -> 357
    //   64: sipush #197
    //   67: ixor
    //   68: goto -> 1328
    //   71: iadd
    //   72: goto -> 745
    //   75: iadd
    //   76: goto -> 398
    //   79: sipush #217
    //   82: ixor
    //   83: goto -> 476
    //   86: dup
    //   87: dup2_x2
    //   88: pop2
    //   89: dup2_x2
    //   90: dup2_x1
    //   91: pop2
    //   92: invokevirtual setCharAt : (IC)V
    //   95: goto -> 973
    //   98: iadd
    //   99: goto -> 728
    //   102: dup2
    //   103: goto -> 139
    //   106: iconst_0
    //   107: goto -> 286
    //   110: ldc_w 227344776
    //   113: goto -> 116
    //   116: isub
    //   117: goto -> 1273
    //   120: isub
    //   121: goto -> 110
    //   124: bipush #7
    //   126: goto -> 1201
    //   129: goto -> 779
    //   132: dup2
    //   133: invokevirtual charAt : (I)C
    //   136: goto -> 890
    //   139: if_icmpge -> 833
    //   142: goto -> 1309
    //   145: dup
    //   146: goto -> 282
    //   149: ldc_w 967211657
    //   152: goto -> 655
    //   155: ldc_w 1510970037
    //   158: goto -> 27
    //   161: ldc_w 1654925111
    //   164: goto -> 45
    //   167: ixor
    //   168: goto -> 381
    //   171: ldc_w 224478047
    //   174: goto -> 1391
    //   177: dup
    //   178: ldc_w 65528
    //   181: goto -> 572
    //   184: ldc_w 1820480082
    //   187: goto -> 659
    //   190: aload_2
    //   191: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   194: goto -> 242
    //   197: ixor
    //   198: goto -> 635
    //   201: ior
    //   202: goto -> 345
    //   205: pop
    //   206: goto -> 1102
    //   209: ior
    //   210: goto -> 1226
    //   213: bipush #111
    //   215: goto -> 1324
    //   218: ldc_w 118417613
    //   221: goto -> 554
    //   224: ldc_w -1261949681
    //   227: iand
    //   228: goto -> 1268
    //   231: ishl
    //   232: ior
    //   233: goto -> 1015
    //   236: bipush #34
    //   238: ixor
    //   239: goto -> 498
    //   242: astore_0
    //   243: new java/lang/invoke/MutableCallSite
    //   246: dup
    //   247: aload_0
    //   248: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   251: areturn
    //   252: ldc_w 434723155
    //   255: goto -> 75
    //   258: ldc_w 301404665
    //   261: iand
    //   262: goto -> 1264
    //   265: ishl
    //   266: ior
    //   267: goto -> 1133
    //   270: ior
    //   271: goto -> 671
    //   274: isub
    //   275: goto -> 1096
    //   278: ixor
    //   279: goto -> 155
    //   282: iushr
    //   283: goto -> 106
    //   286: ior
    //   287: goto -> 323
    //   290: iand
    //   291: goto -> 124
    //   294: ior
    //   295: goto -> 1218
    //   298: pop
    //   299: goto -> 1313
    //   302: bipush #38
    //   304: ixor
    //   305: goto -> 677
    //   308: ldc_w 935947770
    //   311: goto -> 329
    //   314: isub
    //   315: goto -> 591
    //   318: iand
    //   319: iconst_4
    //   320: goto -> 463
    //   323: ldc_w -1234943972
    //   326: goto -> 597
    //   329: isub
    //   330: goto -> 537
    //   333: ishl
    //   334: ior
    //   335: goto -> 236
    //   338: ishr
    //   339: swap
    //   340: bipush #13
    //   342: goto -> 458
    //   345: ldc_w 34213920
    //   348: goto -> 914
    //   351: ldc_w 227344776
    //   354: goto -> 31
    //   357: dup
    //   358: getstatic nd.pgk : [Ljava/lang/invoke/MethodHandle;
    //   361: swap
    //   362: iload #10
    //   364: goto -> 482
    //   367: ldc_w 968413680
    //   370: goto -> 278
    //   373: ior
    //   374: goto -> 431
    //   377: isub
    //   378: goto -> 351
    //   381: swap
    //   382: aastore
    //   383: goto -> 190
    //   386: ldc_w 873305551
    //   389: goto -> 41
    //   392: ldc_w 1510970037
    //   395: goto -> 1186
    //   398: ldc_w 1008518175
    //   401: goto -> 760
    //   404: goto -> 1069
    //   407: dup
    //   408: ldc_w 65532
    //   411: goto -> 734
    //   414: goto -> 1380
    //   417: dup2
    //   418: goto -> 35
    //   421: ldc_w 1362614677
    //   424: goto -> 427
    //   427: isub
    //   428: goto -> 149
    //   431: dup
    //   432: goto -> 629
    //   435: ldc_w 936072103
    //   438: goto -> 1092
    //   441: dup
    //   442: goto -> 1254
    //   445: iand
    //   446: iconst_4
    //   447: goto -> 879
    //   450: pop
    //   451: goto -> 690
    //   454: isub
    //   455: goto -> 577
    //   458: ishl
    //   459: ior
    //   460: goto -> 407
    //   463: ishr
    //   464: swap
    //   465: bipush #12
    //   467: goto -> 983
    //   470: if_icmpge -> 806
    //   473: goto -> 298
    //   476: bipush #120
    //   478: ixor
    //   479: goto -> 558
    //   482: ldc_w 118417613
    //   485: goto -> 564
    //   488: ldc_w 564107449
    //   491: goto -> 619
    //   494: dup
    //   495: goto -> 3
    //   498: dup
    //   499: ldc_w 65528
    //   502: goto -> 1190
    //   505: ior
    //   506: goto -> 684
    //   509: aload_0
    //   510: aload #7
    //   512: aload #5
    //   514: aload #6
    //   516: ldc nd
    //   518: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   521: goto -> 357
    //   524: isub
    //   525: goto -> 386
    //   528: isub
    //   529: imul
    //   530: goto -> 1285
    //   533: iadd
    //   534: goto -> 775
    //   537: ldc_w 1602116316
    //   540: goto -> 1001
    //   543: ldc_w 1122673895
    //   546: goto -> 524
    //   549: bipush #98
    //   551: goto -> 533
    //   554: iadd
    //   555: goto -> 1303
    //   558: bipush #114
    //   560: ixor
    //   561: goto -> 1041
    //   564: iadd
    //   565: goto -> 800
    //   568: ixor
    //   569: goto -> 1035
    //   572: iand
    //   573: iconst_3
    //   574: goto -> 338
    //   577: sipush #169
    //   580: goto -> 1108
    //   583: iadd
    //   584: goto -> 404
    //   587: iand
    //   588: goto -> 71
    //   591: ldc_w 1687258313
    //   594: goto -> 1022
    //   597: iand
    //   598: goto -> 1380
    //   601: dup
    //   602: ldc_w 61440
    //   605: goto -> 1349
    //   608: dup
    //   609: ldc 57344
    //   611: goto -> 1334
    //   614: bipush #16
    //   616: goto -> 1355
    //   619: isub
    //   620: goto -> 875
    //   623: ishr
    //   624: swap
    //   625: iconst_4
    //   626: goto -> 886
    //   629: ldc_w 61440
    //   632: goto -> 1214
    //   635: ldc_w 434723155
    //   638: goto -> 98
    //   641: dup
    //   642: ldc_w 61440
    //   645: goto -> 1369
    //   648: dup
    //   649: ifnonnull -> 357
    //   652: goto -> 450
    //   655: iadd
    //   656: goto -> 184
    //   659: ixor
    //   660: goto -> 1080
    //   663: getstatic nd.pgk : [Ljava/lang/invoke/MethodHandle;
    //   666: iload #10
    //   668: goto -> 218
    //   671: sipush #182
    //   674: goto -> 1365
    //   677: dup
    //   678: ldc_w 61440
    //   681: goto -> 1180
    //   684: ldc_w 5537985
    //   687: goto -> 587
    //   690: aload_3
    //   691: iconst_0
    //   692: aaload
    //   693: checkcast java/lang/Integer
    //   696: invokevirtual intValue : ()I
    //   699: istore #4
    //   701: aload_3
    //   702: iconst_1
    //   703: aaload
    //   704: checkcast java/lang/String
    //   707: new java/lang/StringBuilder
    //   710: dup
    //   711: dup2_x1
    //   712: pop2
    //   713: invokespecial <init> : (Ljava/lang/String;)V
    //   716: ldc_w -185332286
    //   719: goto -> 171
    //   722: ishr
    //   723: swap
    //   724: iconst_3
    //   725: goto -> 1030
    //   728: ldc_w 1008518175
    //   731: goto -> 274
    //   734: iand
    //   735: iconst_2
    //   736: goto -> 1290
    //   739: ldc_w 1687258313
    //   742: goto -> 197
    //   745: goto -> 897
    //   748: dup
    //   749: dup2_x2
    //   750: pop2
    //   751: dup2_x2
    //   752: dup2_x1
    //   753: pop2
    //   754: invokevirtual setCharAt : (IC)V
    //   757: goto -> 1345
    //   760: isub
    //   761: goto -> 161
    //   764: iadd
    //   765: goto -> 543
    //   768: dup
    //   769: ldc_w 65520
    //   772: goto -> 445
    //   775: i2c
    //   776: goto -> 748
    //   779: aload_3
    //   780: iconst_4
    //   781: aaload
    //   782: checkcast java/lang/Integer
    //   785: invokevirtual intValue : ()I
    //   788: istore #10
    //   790: goto -> 663
    //   793: dup2
    //   794: invokevirtual charAt : (I)C
    //   797: goto -> 302
    //   800: ldc_w 1565540727
    //   803: goto -> 377
    //   806: pop2
    //   807: invokevirtual toString : ()Ljava/lang/String;
    //   810: astore #5
    //   812: aload_3
    //   813: iconst_2
    //   814: aaload
    //   815: checkcast java/lang/String
    //   818: new java/lang/StringBuilder
    //   821: dup
    //   822: dup2_x1
    //   823: pop2
    //   824: invokespecial <init> : (Ljava/lang/String;)V
    //   827: ldc_w 905585568
    //   830: goto -> 1297
    //   833: pop2
    //   834: invokevirtual toString : ()Ljava/lang/String;
    //   837: ldc nd
    //   839: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   842: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   845: astore #6
    //   847: aload_3
    //   848: iconst_3
    //   849: aaload
    //   850: checkcast java/lang/String
    //   853: new java/lang/StringBuilder
    //   856: dup
    //   857: dup2_x1
    //   858: pop2
    //   859: invokespecial <init> : (Ljava/lang/String;)V
    //   862: ldc_w -1715837976
    //   865: goto -> 145
    //   868: sipush #180
    //   871: isub
    //   872: goto -> 768
    //   875: iconst_1
    //   876: goto -> 505
    //   879: ishr
    //   880: swap
    //   881: bipush #12
    //   883: goto -> 333
    //   886: ishl
    //   887: goto -> 209
    //   890: sipush #225
    //   893: isub
    //   894: goto -> 213
    //   897: swap
    //   898: dup
    //   899: invokevirtual length : ()I
    //   902: swap
    //   903: dup_x2
    //   904: pop
    //   905: goto -> 102
    //   908: bipush #33
    //   910: iadd
    //   911: goto -> 868
    //   914: iand
    //   915: goto -> 1069
    //   918: lookupswitch default -> 1231, 195057764 -> 53, 351359359 -> 1140, 511144175 -> 1140, 828518974 -> 509, 1179617938 -> 14
    //   968: ishl
    //   969: ior
    //   970: goto -> 608
    //   973: pop
    //   974: goto -> 1195
    //   977: ishr
    //   978: swap
    //   979: iconst_4
    //   980: goto -> 968
    //   983: ishl
    //   984: ior
    //   985: goto -> 641
    //   988: aaload
    //   989: goto -> 648
    //   992: ishl
    //   993: goto -> 373
    //   996: bipush #12
    //   998: goto -> 623
    //   1001: ixor
    //   1002: goto -> 918
    //   1005: iand
    //   1006: goto -> 614
    //   1009: ishr
    //   1010: swap
    //   1011: iconst_4
    //   1012: goto -> 1128
    //   1015: sipush #225
    //   1018: ixor
    //   1019: goto -> 7
    //   1022: ixor
    //   1023: goto -> 252
    //   1026: ixor
    //   1027: goto -> 897
    //   1030: ishl
    //   1031: ior
    //   1032: goto -> 177
    //   1035: ldc_w -87035244
    //   1038: goto -> 1026
    //   1041: i2c
    //   1042: goto -> 86
    //   1045: iadd
    //   1046: goto -> 549
    //   1049: pop2
    //   1050: invokevirtual toString : ()Ljava/lang/String;
    //   1053: iconst_0
    //   1054: ldc nd
    //   1056: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1059: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1062: astore #7
    //   1064: iload #4
    //   1066: goto -> 1208
    //   1069: swap
    //   1070: dup
    //   1071: invokevirtual length : ()I
    //   1074: swap
    //   1075: dup_x2
    //   1076: pop
    //   1077: goto -> 1361
    //   1080: ldc_w 1026866960
    //   1083: goto -> 764
    //   1086: ldc_w -515319857
    //   1089: goto -> 488
    //   1092: isub
    //   1093: goto -> 739
    //   1096: ldc_w 1654925111
    //   1099: goto -> 167
    //   1102: ldc_w 1796761206
    //   1105: goto -> 224
    //   1108: isub
    //   1109: goto -> 1340
    //   1112: ldc_w 1582982763
    //   1115: ldc_w 1246181927
    //   1118: goto -> 528
    //   1121: ishr
    //   1122: swap
    //   1123: bipush #13
    //   1125: goto -> 231
    //   1128: ishl
    //   1129: ior
    //   1130: goto -> 908
    //   1133: sipush #190
    //   1136: ixor
    //   1137: goto -> 79
    //   1140: aload_0
    //   1141: aload #7
    //   1143: aload #5
    //   1145: aload #6
    //   1147: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1150: goto -> 357
    //   1153: ixor
    //   1154: goto -> 392
    //   1157: ldc_w 1475351667
    //   1160: goto -> 1170
    //   1163: ldc_w -2128476861
    //   1166: iand
    //   1167: goto -> 583
    //   1170: isub
    //   1171: goto -> 308
    //   1174: ishr
    //   1175: swap
    //   1176: iconst_4
    //   1177: goto -> 1375
    //   1180: iand
    //   1181: bipush #12
    //   1183: goto -> 1009
    //   1186: isub
    //   1187: goto -> 1279
    //   1190: iand
    //   1191: iconst_3
    //   1192: goto -> 1121
    //   1195: ldc_w -1706393116
    //   1198: goto -> 1112
    //   1201: ishr
    //   1202: swap
    //   1203: bipush #9
    //   1205: goto -> 1260
    //   1208: ldc_w 172538149
    //   1211: goto -> 1320
    //   1214: iand
    //   1215: goto -> 996
    //   1218: iconst_0
    //   1219: goto -> 201
    //   1222: pop
    //   1223: goto -> 793
    //   1226: bipush #29
    //   1228: goto -> 454
    //   1231: new java/lang/UnsupportedOperationException
    //   1234: dup
    //   1235: ldc_w 'Unsupported handle type!'
    //   1238: invokespecial <init> : (Ljava/lang/String;)V
    //   1241: athrow
    //   1242: dup
    //   1243: dup2_x2
    //   1244: pop2
    //   1245: dup2_x2
    //   1246: dup2_x1
    //   1247: pop2
    //   1248: invokevirtual setCharAt : (IC)V
    //   1251: goto -> 205
    //   1254: ldc_w 65408
    //   1257: goto -> 290
    //   1260: ishl
    //   1261: goto -> 270
    //   1264: iadd
    //   1265: goto -> 414
    //   1268: iconst_1
    //   1269: ior
    //   1270: goto -> 258
    //   1273: ldc_w 968413680
    //   1276: goto -> 1153
    //   1279: ldc_w 936072103
    //   1282: goto -> 314
    //   1285: iconst_1
    //   1286: ior
    //   1287: goto -> 1163
    //   1290: ishr
    //   1291: swap
    //   1292: bipush #14
    //   1294: goto -> 265
    //   1297: ldc_w -818556620
    //   1300: goto -> 568
    //   1303: ldc_w 1565540727
    //   1306: goto -> 120
    //   1309: pop
    //   1310: goto -> 132
    //   1313: dup2
    //   1314: invokevirtual charAt : (I)C
    //   1317: goto -> 64
    //   1320: iadd
    //   1321: goto -> 421
    //   1324: ixor
    //   1325: goto -> 441
    //   1328: bipush #36
    //   1330: isub
    //   1331: goto -> 601
    //   1334: iand
    //   1335: bipush #13
    //   1337: goto -> 722
    //   1340: bipush #19
    //   1342: goto -> 1045
    //   1345: pop
    //   1346: goto -> 1086
    //   1349: iand
    //   1350: bipush #12
    //   1352: goto -> 977
    //   1355: ishr
    //   1356: swap
    //   1357: iconst_0
    //   1358: goto -> 992
    //   1361: dup2
    //   1362: goto -> 470
    //   1365: isub
    //   1366: goto -> 494
    //   1369: iand
    //   1370: bipush #12
    //   1372: goto -> 1174
    //   1375: ishl
    //   1376: ior
    //   1377: goto -> 49
    //   1380: swap
    //   1381: dup
    //   1382: invokevirtual length : ()I
    //   1385: swap
    //   1386: dup_x2
    //   1387: pop
    //   1388: goto -> 417
    //   1391: ldc_w -1405381184
    //   1394: isub
    //   1395: goto -> 294
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 607
    //   3: ldc_w 419241300
    //   6: goto -> 525
    //   9: isub
    //   10: goto -> 3
    //   13: iadd
    //   14: goto -> 825
    //   17: nop
    //   18: nop
    //   19: nop
    //   20: nop
    //   21: nop
    //   22: athrow
    //   23: ishr
    //   24: swap
    //   25: bipush #9
    //   27: goto -> 209
    //   30: iload #11
    //   32: ifeq -> 1286
    //   35: goto -> 1261
    //   38: dup
    //   39: iand
    //   40: goto -> 610
    //   43: dup
    //   44: ldc_w 65534
    //   47: iand
    //   48: iconst_1
    //   49: ishr
    //   50: swap
    //   51: bipush #15
    //   53: ishl
    //   54: ior
    //   55: goto -> 1310
    //   58: sipush #172
    //   61: ixor
    //   62: goto -> 635
    //   65: ishr
    //   66: swap
    //   67: iconst_0
    //   68: goto -> 413
    //   71: iconst_0
    //   72: istore #11
    //   74: aload_3
    //   75: iconst_4
    //   76: aaload
    //   77: checkcast java/lang/Integer
    //   80: invokevirtual intValue : ()I
    //   83: istore #10
    //   85: goto -> 275
    //   88: ldc_w 2115979051
    //   91: goto -> 614
    //   94: ldc_w 151519266
    //   97: goto -> 718
    //   100: iand
    //   101: bipush #6
    //   103: goto -> 1355
    //   106: ldc_w 431783642
    //   109: goto -> 201
    //   112: iadd
    //   113: goto -> 544
    //   116: sipush #233
    //   119: ixor
    //   120: goto -> 58
    //   123: ior
    //   124: goto -> 696
    //   127: ldc_w 1679913462
    //   130: goto -> 1152
    //   133: ldc 57344
    //   135: goto -> 599
    //   138: ishr
    //   139: swap
    //   140: iconst_1
    //   141: goto -> 1012
    //   144: dup2
    //   145: invokevirtual charAt : (I)C
    //   148: goto -> 407
    //   151: dup
    //   152: goto -> 349
    //   155: iadd
    //   156: goto -> 880
    //   159: ior
    //   160: goto -> 626
    //   163: iand
    //   164: goto -> 322
    //   167: sipush #207
    //   170: ixor
    //   171: goto -> 701
    //   174: goto -> 296
    //   177: iadd
    //   178: goto -> 990
    //   181: ixor
    //   182: goto -> 993
    //   185: pop
    //   186: goto -> 560
    //   189: ldc_w 32768
    //   192: goto -> 829
    //   195: ldc_w 431783642
    //   198: goto -> 595
    //   201: isub
    //   202: goto -> 690
    //   205: isub
    //   206: goto -> 1065
    //   209: ishl
    //   210: ior
    //   211: goto -> 1156
    //   214: sipush #196
    //   217: goto -> 1362
    //   220: ldc_w 1916228744
    //   223: goto -> 470
    //   226: iadd
    //   227: goto -> 844
    //   230: if_icmpge -> 953
    //   233: goto -> 658
    //   236: ixor
    //   237: goto -> 838
    //   240: iadd
    //   241: goto -> 174
    //   244: bipush #6
    //   246: goto -> 1198
    //   249: dup
    //   250: ldc_w 65520
    //   253: iand
    //   254: iconst_4
    //   255: ishr
    //   256: swap
    //   257: bipush #12
    //   259: ishl
    //   260: ior
    //   261: goto -> 753
    //   264: iadd
    //   265: goto -> 639
    //   268: dup
    //   269: ldc_w 65408
    //   272: goto -> 1139
    //   275: getstatic nd.pgk : [Ljava/lang/invoke/MethodHandle;
    //   278: iload #10
    //   280: goto -> 195
    //   283: aload_2
    //   284: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   287: goto -> 858
    //   290: if_icmpge -> 892
    //   293: goto -> 185
    //   296: swap
    //   297: dup
    //   298: invokevirtual length : ()I
    //   301: swap
    //   302: dup_x2
    //   303: pop
    //   304: goto -> 1205
    //   307: iadd
    //   308: goto -> 474
    //   311: dup
    //   312: ior
    //   313: goto -> 13
    //   316: bipush #69
    //   318: ixor
    //   319: goto -> 873
    //   322: swap
    //   323: dup
    //   324: invokevirtual length : ()I
    //   327: swap
    //   328: dup_x2
    //   329: pop
    //   330: goto -> 1053
    //   333: ldc_w 1262602379
    //   336: goto -> 155
    //   339: iadd
    //   340: goto -> 583
    //   343: iand
    //   344: bipush #7
    //   346: goto -> 357
    //   349: iand
    //   350: goto -> 789
    //   353: ishr
    //   354: goto -> 726
    //   357: ishr
    //   358: swap
    //   359: bipush #9
    //   361: goto -> 833
    //   364: ldc_w 1380606965
    //   367: goto -> 1016
    //   370: iadd
    //   371: goto -> 1057
    //   374: ldc_w 2105362257
    //   377: goto -> 945
    //   380: iadd
    //   381: goto -> 1071
    //   384: dup2
    //   385: if_icmpge -> 1087
    //   388: goto -> 707
    //   391: dup
    //   392: goto -> 189
    //   395: dup
    //   396: dup2_x2
    //   397: pop2
    //   398: dup2_x2
    //   399: dup2_x1
    //   400: pop2
    //   401: invokevirtual setCharAt : (IC)V
    //   404: goto -> 980
    //   407: bipush #40
    //   409: isub
    //   410: goto -> 432
    //   413: ishl
    //   414: ior
    //   415: goto -> 649
    //   418: i2c
    //   419: goto -> 1127
    //   422: ishl
    //   423: goto -> 850
    //   426: bipush #47
    //   428: iadd
    //   429: goto -> 461
    //   432: dup
    //   433: ldc 65472
    //   435: goto -> 100
    //   438: iconst_1
    //   439: ior
    //   440: goto -> 1034
    //   443: ldc_w 680593767
    //   446: goto -> 163
    //   449: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   452: goto -> 30
    //   455: ldc_w -175531141
    //   458: goto -> 793
    //   461: dup
    //   462: goto -> 133
    //   465: bipush #15
    //   467: goto -> 138
    //   470: isub
    //   471: goto -> 926
    //   474: lookupswitch default -> 814, 573910840 -> 1280, 744992675 -> 804, 1158259912 -> 449, 2017827036 -> 1227
    //   516: bipush #10
    //   518: goto -> 1145
    //   521: dup
    //   522: goto -> 311
    //   525: iadd
    //   526: goto -> 220
    //   529: pop
    //   530: goto -> 711
    //   533: dup
    //   534: ishr
    //   535: goto -> 932
    //   538: ldc_w 1900361003
    //   541: goto -> 9
    //   544: ldc_w 184702955
    //   547: goto -> 1123
    //   550: ishl
    //   551: ior
    //   552: goto -> 268
    //   555: ishl
    //   556: ior
    //   557: goto -> 167
    //   560: dup2
    //   561: invokevirtual charAt : (I)C
    //   564: goto -> 426
    //   567: iadd
    //   568: goto -> 1374
    //   571: ldc_w 811474890
    //   574: goto -> 307
    //   577: ldc_w 184702955
    //   580: goto -> 1077
    //   583: ldc_w 804667568
    //   586: goto -> 567
    //   589: iand
    //   590: bipush #16
    //   592: goto -> 984
    //   595: isub
    //   596: goto -> 88
    //   599: iand
    //   600: goto -> 653
    //   603: ishl
    //   604: goto -> 159
    //   607: goto -> 71
    //   610: iadd
    //   611: goto -> 714
    //   614: iadd
    //   615: goto -> 1081
    //   618: aaload
    //   619: goto -> 1239
    //   622: ior
    //   623: goto -> 1061
    //   626: bipush #25
    //   628: goto -> 686
    //   631: iadd
    //   632: goto -> 364
    //   635: i2c
    //   636: goto -> 1325
    //   639: sipush #225
    //   642: goto -> 370
    //   645: isub
    //   646: goto -> 798
    //   649: i2c
    //   650: goto -> 395
    //   653: bipush #13
    //   655: goto -> 1213
    //   658: pop
    //   659: goto -> 144
    //   662: ior
    //   663: goto -> 1380
    //   666: ldc_w 1900361003
    //   669: goto -> 999
    //   672: ior
    //   673: goto -> 94
    //   676: ior
    //   677: goto -> 443
    //   680: ldc_w 837143640
    //   683: goto -> 1296
    //   686: ixor
    //   687: goto -> 214
    //   690: ldc_w 2115979051
    //   693: goto -> 631
    //   696: bipush #88
    //   698: goto -> 264
    //   701: bipush #92
    //   703: ixor
    //   704: goto -> 1007
    //   707: pop
    //   708: goto -> 777
    //   711: goto -> 1166
    //   714: iconst_0
    //   715: goto -> 662
    //   718: iand
    //   719: goto -> 296
    //   722: iand
    //   723: goto -> 516
    //   726: ldc_w 248233
    //   729: goto -> 810
    //   732: dup
    //   733: ldc 65472
    //   735: iand
    //   736: bipush #6
    //   738: ishr
    //   739: swap
    //   740: bipush #10
    //   742: ishl
    //   743: ior
    //   744: goto -> 249
    //   747: ldc_w 419241300
    //   750: goto -> 226
    //   753: dup
    //   754: ldc 49152
    //   756: iand
    //   757: bipush #14
    //   759: ishr
    //   760: swap
    //   761: iconst_2
    //   762: ishl
    //   763: ior
    //   764: goto -> 43
    //   767: iand
    //   768: goto -> 244
    //   771: ldc_w 2105362257
    //   774: goto -> 380
    //   777: dup2
    //   778: invokevirtual charAt : (I)C
    //   781: goto -> 1047
    //   784: dup
    //   785: iconst_0
    //   786: goto -> 589
    //   789: iconst_0
    //   790: goto -> 672
    //   793: dup
    //   794: iushr
    //   795: goto -> 438
    //   798: ldc_w 1441588650
    //   801: goto -> 339
    //   804: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   807: goto -> 30
    //   810: ixor
    //   811: goto -> 177
    //   814: new java/lang/UnsupportedOperationException
    //   817: dup
    //   818: ldc_w 'Unsupported handle type!'
    //   821: invokespecial <init> : (Ljava/lang/String;)V
    //   824: athrow
    //   825: iconst_0
    //   826: goto -> 676
    //   829: iand
    //   830: goto -> 465
    //   833: ishl
    //   834: ior
    //   835: goto -> 784
    //   838: ldc_w 1945033922
    //   841: goto -> 181
    //   844: ldc_w 1916228744
    //   847: goto -> 205
    //   850: ior
    //   851: goto -> 391
    //   854: iadd
    //   855: goto -> 577
    //   858: astore_0
    //   859: new java/lang/invoke/MutableCallSite
    //   862: dup
    //   863: aload_0
    //   864: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   867: areturn
    //   868: ldc 64512
    //   870: goto -> 722
    //   873: dup
    //   874: ldc_w 65408
    //   877: goto -> 343
    //   880: ldc_w 2099304824
    //   883: goto -> 645
    //   886: ldc_w 1584296365
    //   889: goto -> 353
    //   892: pop2
    //   893: invokevirtual toString : ()Ljava/lang/String;
    //   896: ldc nd
    //   898: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   901: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   904: invokevirtual returnType : ()Ljava/lang/Class;
    //   907: astore #7
    //   909: aload_0
    //   910: aload #6
    //   912: aload #5
    //   914: aload #7
    //   916: iload #4
    //   918: goto -> 939
    //   921: swap
    //   922: aastore
    //   923: goto -> 283
    //   926: ldc_w 2134500672
    //   929: goto -> 854
    //   932: sipush #-264
    //   935: ixor
    //   936: goto -> 949
    //   939: ldc_w 316034417
    //   942: goto -> 236
    //   945: iadd
    //   946: goto -> 127
    //   949: iadd
    //   950: goto -> 1337
    //   953: pop2
    //   954: invokevirtual toString : ()Ljava/lang/String;
    //   957: astore #5
    //   959: aload_3
    //   960: iconst_2
    //   961: aaload
    //   962: checkcast java/lang/String
    //   965: new java/lang/StringBuilder
    //   968: dup
    //   969: dup2_x1
    //   970: pop2
    //   971: invokespecial <init> : (Ljava/lang/String;)V
    //   974: ldc_w 1894703850
    //   977: goto -> 1300
    //   980: pop
    //   981: goto -> 455
    //   984: ishr
    //   985: swap
    //   986: iconst_0
    //   987: goto -> 555
    //   990: goto -> 322
    //   993: ldc_w 1385153241
    //   996: goto -> 1162
    //   999: isub
    //   1000: goto -> 747
    //   1003: iadd
    //   1004: goto -> 680
    //   1007: dup
    //   1008: iconst_0
    //   1009: goto -> 1255
    //   1012: ishl
    //   1013: goto -> 123
    //   1016: ixor
    //   1017: goto -> 771
    //   1020: dup
    //   1021: ldc 57344
    //   1023: iand
    //   1024: bipush #13
    //   1026: ishr
    //   1027: swap
    //   1028: iconst_3
    //   1029: ishl
    //   1030: ior
    //   1031: goto -> 1340
    //   1034: ldc_w 707500065
    //   1037: iand
    //   1038: goto -> 240
    //   1041: ldc_w 2033523359
    //   1044: goto -> 886
    //   1047: bipush #37
    //   1049: ixor
    //   1050: goto -> 732
    //   1053: dup2
    //   1054: goto -> 290
    //   1057: dup
    //   1058: goto -> 1250
    //   1061: dup
    //   1062: goto -> 868
    //   1065: ldc_w 2134500672
    //   1068: goto -> 112
    //   1071: ldc_w 1679913462
    //   1074: goto -> 1370
    //   1077: isub
    //   1078: goto -> 618
    //   1081: ldc_w 1380606965
    //   1084: goto -> 1223
    //   1087: pop2
    //   1088: invokevirtual toString : ()Ljava/lang/String;
    //   1091: iconst_0
    //   1092: ldc nd
    //   1094: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1097: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1100: astore #6
    //   1102: aload_3
    //   1103: iconst_3
    //   1104: aaload
    //   1105: checkcast java/lang/String
    //   1108: new java/lang/StringBuilder
    //   1111: dup
    //   1112: dup2_x1
    //   1113: pop2
    //   1114: invokespecial <init> : (Ljava/lang/String;)V
    //   1117: ldc_w 732002624
    //   1120: goto -> 521
    //   1123: isub
    //   1124: goto -> 921
    //   1127: dup
    //   1128: dup2_x2
    //   1129: pop2
    //   1130: dup2_x2
    //   1131: dup2_x1
    //   1132: pop2
    //   1133: invokevirtual setCharAt : (IC)V
    //   1136: goto -> 1209
    //   1139: iand
    //   1140: bipush #7
    //   1142: goto -> 23
    //   1145: ishr
    //   1146: swap
    //   1147: bipush #6
    //   1149: goto -> 603
    //   1152: iadd
    //   1153: goto -> 538
    //   1156: bipush #107
    //   1158: isub
    //   1159: goto -> 316
    //   1162: ixor
    //   1163: goto -> 333
    //   1166: aload_3
    //   1167: iconst_0
    //   1168: aaload
    //   1169: checkcast java/lang/Integer
    //   1172: invokevirtual intValue : ()I
    //   1175: istore #4
    //   1177: aload_3
    //   1178: iconst_1
    //   1179: aaload
    //   1180: checkcast java/lang/String
    //   1183: new java/lang/StringBuilder
    //   1186: dup
    //   1187: dup2_x1
    //   1188: pop2
    //   1189: invokespecial <init> : (Ljava/lang/String;)V
    //   1192: ldc_w 1993601628
    //   1195: goto -> 151
    //   1198: ishr
    //   1199: swap
    //   1200: bipush #10
    //   1202: goto -> 1246
    //   1205: dup2
    //   1206: goto -> 230
    //   1209: pop
    //   1210: goto -> 1041
    //   1213: ishr
    //   1214: swap
    //   1215: iconst_3
    //   1216: goto -> 422
    //   1219: pop
    //   1220: goto -> 1233
    //   1223: ixor
    //   1224: goto -> 374
    //   1227: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1230: goto -> 30
    //   1233: ldc_w -549997675
    //   1236: goto -> 533
    //   1239: dup
    //   1240: ifnonnull -> 30
    //   1243: goto -> 529
    //   1246: ishl
    //   1247: goto -> 622
    //   1250: ldc 65472
    //   1252: goto -> 767
    //   1255: iand
    //   1256: bipush #16
    //   1258: goto -> 65
    //   1261: goto -> 283
    //   1264: swap
    //   1265: dup
    //   1266: invokevirtual length : ()I
    //   1269: swap
    //   1270: dup_x2
    //   1271: pop
    //   1272: goto -> 384
    //   1275: bipush #116
    //   1277: goto -> 1306
    //   1280: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1283: goto -> 30
    //   1286: dup
    //   1287: getstatic nd.pgk : [Ljava/lang/invoke/MethodHandle;
    //   1290: swap
    //   1291: iload #10
    //   1293: goto -> 106
    //   1296: ixor
    //   1297: goto -> 571
    //   1300: ldc_w -684397884
    //   1303: goto -> 38
    //   1306: iadd
    //   1307: goto -> 418
    //   1310: dup
    //   1311: ldc_w 32768
    //   1314: iand
    //   1315: bipush #15
    //   1317: ishr
    //   1318: swap
    //   1319: iconst_1
    //   1320: ishl
    //   1321: ior
    //   1322: goto -> 1020
    //   1325: dup
    //   1326: dup2_x2
    //   1327: pop2
    //   1328: dup2_x2
    //   1329: dup2_x1
    //   1330: pop2
    //   1331: invokevirtual setCharAt : (IC)V
    //   1334: goto -> 1219
    //   1337: goto -> 1264
    //   1340: dup
    //   1341: ldc_w 32768
    //   1344: iand
    //   1345: bipush #15
    //   1347: ishr
    //   1348: swap
    //   1349: iconst_1
    //   1350: ishl
    //   1351: ior
    //   1352: goto -> 116
    //   1355: ishr
    //   1356: swap
    //   1357: bipush #10
    //   1359: goto -> 550
    //   1362: iadd
    //   1363: goto -> 1275
    //   1366: iand
    //   1367: goto -> 1264
    //   1370: iadd
    //   1371: goto -> 666
    //   1374: ldc_w 297410007
    //   1377: goto -> 1003
    //   1380: ldc_w 786496
    //   1383: goto -> 1366
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\nd.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */