import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.function.Consumer;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_437;

public class y extends qup {
  public static pw xj;
  
  public pw pg;
  
  public Consumer iai;
  
  public class_437 vjrq;
  
  public int yqz = 20;
  
  public int ti = 200;
  
  public int laq = 20;
  
  public int zp = 15;
  
  public int ixp = 4;
  
  public int[] zgv;
  
  public boolean ikn;
  
  public boolean nz;
  
  public double dc;
  
  public double jpk;
  
  public double qlj;
  
  public double gek;
  
  public int[] uik;
  
  public static final MethodHandle[] uhy;
  
  public y(String paramString, pw parampw, Consumer paramConsumer, class_437 paramclass_437) {
    // Byte code:
    //   0: goto -> 320
    //   3: iload #7
    //   5: iload #6
    //   7: if_icmpge -> 327
    //   10: iload #7
    //   12: i2d
    //   13: iload #6
    //   15: i2d
    //   16: ddiv
    //   17: ldc2_w 360.0
    //   20: dmul
    //   21: dstore #8
    //   23: aload_0
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   29: iload #7
    //   31: dload #8
    //   33: dconst_1
    //   34: dconst_1
    //   35: <illegal opcode> JNT : (DDD)Lpw;
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   45: iastore
    //   46: iinc #7, 1
    //   49: goto -> 262
    //   52: aload_0
    //   53: aload_1
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   59: astore #10
    //   61: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   66: checkcast java/lang/StringBuilder
    //   69: ldc -1224305128
    //   71: dup
    //   72: iushr
    //   73: iconst_0
    //   74: ior
    //   75: ldc -544011520
    //   77: iand
    //   78: ldc '볟쟟욟쟟젟먟랟'
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   85: checkcast java/lang/StringBuilder
    //   88: goto -> 343
    //   91: pop2
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   102: aload #10
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   114: invokespecial <init> : (Ljava/lang/String;)V
    //   117: aload_0
    //   118: bipush #20
    //   120: putfield yqz : I
    //   123: aload_0
    //   124: sipush #200
    //   127: putfield ti : I
    //   130: aload_0
    //   131: bipush #20
    //   133: putfield laq : I
    //   136: aload_0
    //   137: bipush #15
    //   139: putfield zp : I
    //   142: aload_0
    //   143: iconst_4
    //   144: putfield ixp : I
    //   147: aload_0
    //   148: iconst_0
    //   149: putfield ikn : Z
    //   152: aload_0
    //   153: iconst_0
    //   154: putfield nz : Z
    //   157: aload_0
    //   158: ldc2_w -1.0
    //   161: putfield gek : D
    //   164: aload_0
    //   165: aload_2
    //   166: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   171: putfield pg : Lpw;
    //   174: aload_0
    //   175: aload_3
    //   176: putfield iai : Ljava/util/function/Consumer;
    //   179: aload_0
    //   180: aload #4
    //   182: putfield vjrq : Lnet/minecraft/class_437;
    //   185: aload_2
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   191: aload_2
    //   192: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   197: aload_2
    //   198: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   203: aconst_null
    //   204: <illegal opcode> JNT : (III[F)[F
    //   209: checkcast [F
    //   212: astore #5
    //   214: aload_0
    //   215: aload #5
    //   217: iconst_0
    //   218: faload
    //   219: ldc 360.0
    //   221: fmul
    //   222: f2d
    //   223: putfield dc : D
    //   226: aload_0
    //   227: aload #5
    //   229: iconst_1
    //   230: faload
    //   231: f2d
    //   232: putfield jpk : D
    //   235: aload_0
    //   236: aload #5
    //   238: iconst_2
    //   239: faload
    //   240: f2d
    //   241: putfield qlj : D
    //   244: bipush #50
    //   246: istore #6
    //   248: aload_0
    //   249: iload #6
    //   251: newarray int
    //   253: putfield zgv : [I
    //   256: iconst_0
    //   257: istore #7
    //   259: goto -> 262
    //   262: ldc 1716666050
    //   264: ldc -912046587
    //   266: isub
    //   267: ldc -1260046415
    //   269: ixor
    //   270: istore #11
    //   272: goto -> 275
    //   275: iload #11
    //   277: ldc 1660526751
    //   279: isub
    //   280: ldc 353134508
    //   282: ixor
    //   283: ldc 639382574
    //   285: isub
    //   286: ldc 18049531
    //   288: iadd
    //   289: ldc 1021312065
    //   291: ixor
    //   292: ldc 223720744
    //   294: isub
    //   295: lookupswitch default -> 342, -1976250713 -> 3, 6307702 -> 342
    //   320: ldc -1088276528
    //   322: istore #11
    //   324: goto -> 52
    //   327: ldc 1548558917
    //   329: ldc -892881552
    //   331: dup_x1
    //   332: iushr
    //   333: ishl
    //   334: ldc 1356223837
    //   336: ixor
    //   337: istore #11
    //   339: goto -> 275
    //   342: return
    //   343: swap
    //   344: ldc 2060836148
    //   346: dup
    //   347: ldc 1481820091
    //   349: iadd
    //   350: imul
    //   351: ldc 461296523
    //   353: ixor
    //   354: dup2
    //   355: if_icmpge -> 91
    //   358: pop
    //   359: dup2
    //   360: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   365: bipush #97
    //   367: ixor
    //   368: dup
    //   369: ldc 64512
    //   371: iand
    //   372: bipush #10
    //   374: ishr
    //   375: swap
    //   376: bipush #6
    //   378: ishl
    //   379: ior
    //   380: bipush #85
    //   382: iadd
    //   383: dup
    //   384: ldc 65504
    //   386: iand
    //   387: iconst_5
    //   388: ishr
    //   389: swap
    //   390: bipush #11
    //   392: ishl
    //   393: ior
    //   394: dup
    //   395: ldc 65408
    //   397: iand
    //   398: bipush #7
    //   400: ishr
    //   401: swap
    //   402: bipush #9
    //   404: ishl
    //   405: ior
    //   406: i2c
    //   407: dup
    //   408: dup2_x2
    //   409: pop2
    //   410: dup2_x2
    //   411: dup2_x1
    //   412: pop2
    //   413: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   418: pop
    //   419: ldc 1785265564
    //   421: dup
    //   422: imul
    //   423: iconst_1
    //   424: ior
    //   425: ldc 133317
    //   427: iand
    //   428: iadd
    //   429: swap
    //   430: goto -> 343
  }
  
  public int rvj() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: bipush #70
    //   8: istore_1
    //   9: bipush #8
    //   11: istore_2
    //   12: iload_1
    //   13: iconst_2
    //   14: imul
    //   15: iload_2
    //   16: iadd
    //   17: istore_3
    //   18: iload_3
    //   19: bipush #40
    //   21: iadd
    //   22: istore #4
    //   24: sipush #275
    //   27: istore #5
    //   29: iload #4
    //   31: iload #5
    //   33: <illegal opcode> JNT : (II)I
    //   38: ireturn
  }
  
  public int hc() {
    return 370;
  }
  
  public pw rc() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   12: aload_0
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   18: aload_0
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   24: <illegal opcode> JNT : (DDD)Lpw;
    //   29: astore_1
    //   30: aload_1
    //   31: sipush #255
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   39: aload_1
    //   40: areturn
  }
  
  public void yeu() {
    // Byte code:
    //   0: goto -> 9
    //   3: iinc #2, 1
    //   6: goto -> 113
    //   9: ldc_w -1740105639
    //   12: istore #8
    //   14: goto -> 133
    //   17: aload_0
    //   18: aload_0
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   29: bipush #50
    //   31: istore_1
    //   32: aload_0
    //   33: iload_1
    //   34: iload_1
    //   35: imul
    //   36: newarray int
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;[I)V
    //   43: iconst_0
    //   44: istore_2
    //   45: goto -> 113
    //   48: ldc_w -1882685010
    //   51: ldc_w -1456289577
    //   54: ishl
    //   55: ldc_w 298543815
    //   58: ixor
    //   59: istore #8
    //   61: goto -> 272
    //   64: ldc_w 731945630
    //   67: ldc_w -2030561437
    //   70: ixor
    //   71: ldc_w -660257770
    //   74: ior
    //   75: ldc_w -656021930
    //   78: iand
    //   79: istore #8
    //   81: goto -> 272
    //   84: ldc_w 40969599
    //   87: dup
    //   88: ixor
    //   89: ldc_w 783733499
    //   92: ior
    //   93: ldc_w -1363216385
    //   96: iand
    //   97: istore #8
    //   99: goto -> 218
    //   102: iload_2
    //   103: iload_1
    //   104: if_icmpge -> 84
    //   107: iconst_0
    //   108: istore_3
    //   109: goto -> 64
    //   112: return
    //   113: ldc_w -358212877
    //   116: ldc_w -1922125501
    //   119: ior
    //   120: ldc_w 549933696
    //   123: ior
    //   124: ldc_w 702018224
    //   127: iand
    //   128: istore #8
    //   130: goto -> 218
    //   133: aload_0
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   139: aload_0
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   145: dsub
    //   146: <illegal opcode> JNT : (D)D
    //   151: ldc2_w 0.01
    //   154: dcmpg
    //   155: ifge -> 17
    //   158: return
    //   159: iload_3
    //   160: iload_1
    //   161: if_icmpge -> 48
    //   164: iload_3
    //   165: i2d
    //   166: iload_1
    //   167: i2d
    //   168: ddiv
    //   169: dstore #4
    //   171: dconst_1
    //   172: iload_2
    //   173: i2d
    //   174: iload_1
    //   175: i2d
    //   176: ddiv
    //   177: dsub
    //   178: dstore #6
    //   180: aload_0
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   186: iload_2
    //   187: iload_1
    //   188: imul
    //   189: iload_3
    //   190: iadd
    //   191: aload_0
    //   192: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   197: dload #4
    //   199: dload #6
    //   201: <illegal opcode> JNT : (DDD)Lpw;
    //   206: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   211: iastore
    //   212: iinc #3, 1
    //   215: goto -> 64
    //   218: iload #8
    //   220: ldc_w 250117323
    //   223: iadd
    //   224: ldc_w 1452249333
    //   227: isub
    //   228: ldc_w 433552715
    //   231: ixor
    //   232: ldc_w 143860661
    //   235: iadd
    //   236: ldc_w 1970726556
    //   239: isub
    //   240: ldc_w 1980632220
    //   243: ixor
    //   244: lookupswitch default -> 112, -402977745 -> 112, -115479430 -> 102
    //   272: iload #8
    //   274: ldc_w 262411554
    //   277: ixor
    //   278: ldc_w 519234537
    //   281: isub
    //   282: ldc_w 322260500
    //   285: iadd
    //   286: ldc_w 573715909
    //   289: iadd
    //   290: ldc_w 1643590838
    //   293: isub
    //   294: ldc_w 1453707947
    //   297: iadd
    //   298: lookupswitch default -> 3, -728580662 -> 3, -496693415 -> 159
  }
  
  public void pn(mv parammv, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, float paramFloat) {
    // Byte code:
    //   0: goto -> 357
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: istore #9
    //   11: iload_2
    //   12: bipush #20
    //   14: iadd
    //   15: istore #10
    //   17: iload_3
    //   18: bipush #14
    //   20: iadd
    //   21: istore #11
    //   23: aload_0
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   29: aload_0
    //   30: aload_1
    //   31: iload #10
    //   33: iload #11
    //   35: sipush #200
    //   38: sipush #200
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   46: iload #10
    //   48: sipush #200
    //   51: iadd
    //   52: bipush #15
    //   54: iadd
    //   55: istore #12
    //   57: iload #11
    //   59: istore #13
    //   61: aload_0
    //   62: aload_1
    //   63: iload #12
    //   65: iload #13
    //   67: bipush #20
    //   69: sipush #200
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   77: iload #11
    //   79: sipush #200
    //   82: iadd
    //   83: bipush #15
    //   85: iadd
    //   86: istore #14
    //   88: iload #9
    //   90: bipush #40
    //   92: isub
    //   93: bipush #15
    //   95: isub
    //   96: iconst_2
    //   97: idiv
    //   98: istore #15
    //   100: bipush #30
    //   102: istore #16
    //   104: aload_1
    //   105: bipush #50
    //   107: bipush #50
    //   109: bipush #55
    //   111: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   116: checkcast pw
    //   119: iload #10
    //   121: iconst_1
    //   122: isub
    //   123: i2d
    //   124: iload #14
    //   126: iconst_1
    //   127: isub
    //   128: i2d
    //   129: iload #10
    //   131: iload #15
    //   133: iadd
    //   134: iconst_1
    //   135: iadd
    //   136: i2d
    //   137: iload #14
    //   139: iload #16
    //   141: iadd
    //   142: iconst_1
    //   143: iadd
    //   144: i2d
    //   145: ldc2_w 4.0
    //   148: ldc2_w 4.0
    //   151: ldc2_w 4.0
    //   154: ldc2_w 4.0
    //   157: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   162: aload_1
    //   163: aload_0
    //   164: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   174: aload_0
    //   175: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   180: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   185: aload_0
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   196: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   201: checkcast pw
    //   204: iload #10
    //   206: i2d
    //   207: iload #14
    //   209: i2d
    //   210: iload #10
    //   212: iload #15
    //   214: iadd
    //   215: i2d
    //   216: iload #14
    //   218: iload #16
    //   220: iadd
    //   221: i2d
    //   222: ldc2_w 3.0
    //   225: ldc2_w 3.0
    //   228: ldc2_w 3.0
    //   231: ldc2_w 3.0
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   239: aload_1
    //   240: ldc_w -4255684
    //   243: ldc_w -1451208466
    //   246: ior
    //   247: iconst_0
    //   248: ior
    //   249: ldc_w 4194304
    //   252: iand
    //   253: ldc_w '䰂퀂쀂鐂'
    //   256: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   261: checkcast java/lang/StringBuilder
    //   264: goto -> 1054
    //   267: swap
    //   268: ldc_w 245652696
    //   271: ldc_w -314549179
    //   274: imul
    //   275: bipush #6
    //   277: ior
    //   278: ldc_w 173082886
    //   281: iand
    //   282: dup2
    //   283: if_icmpge -> 1034
    //   286: pop
    //   287: dup2
    //   288: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   293: dup
    //   294: ldc_w 65528
    //   297: iand
    //   298: iconst_3
    //   299: ishr
    //   300: swap
    //   301: bipush #13
    //   303: ishl
    //   304: ior
    //   305: bipush #33
    //   307: ixor
    //   308: bipush #92
    //   310: iadd
    //   311: bipush #94
    //   313: isub
    //   314: dup
    //   315: ldc_w 57344
    //   318: iand
    //   319: bipush #13
    //   321: ishr
    //   322: swap
    //   323: iconst_3
    //   324: ishl
    //   325: ior
    //   326: i2c
    //   327: dup
    //   328: dup2_x2
    //   329: pop2
    //   330: dup2_x2
    //   331: dup2_x1
    //   332: pop2
    //   333: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   338: pop
    //   339: ldc_w -1684244501
    //   342: ldc_w 182880973
    //   345: ior
    //   346: iconst_1
    //   347: ior
    //   348: ldc_w 1140850689
    //   351: iand
    //   352: iadd
    //   353: swap
    //   354: goto -> 1278
    //   357: ldc_w 1621064898
    //   360: istore #29
    //   362: goto -> 3
    //   365: pop2
    //   366: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   371: iload #20
    //   373: iload #15
    //   375: iconst_2
    //   376: idiv
    //   377: iadd
    //   378: i2d
    //   379: dload #21
    //   381: ldc2_w 2.0
    //   384: ddiv
    //   385: dsub
    //   386: iload #14
    //   388: iload #16
    //   390: iadd
    //   391: iconst_5
    //   392: iadd
    //   393: i2d
    //   394: <illegal opcode> JNT : ()Lpw;
    //   399: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   404: pop2
    //   405: bipush #70
    //   407: istore #23
    //   409: bipush #8
    //   411: istore #24
    //   413: aload_0
    //   414: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   419: aload_0
    //   420: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   425: iadd
    //   426: bipush #45
    //   428: isub
    //   429: istore #25
    //   431: bipush #30
    //   433: istore #26
    //   435: iload_2
    //   436: iload #9
    //   438: iadd
    //   439: iload #23
    //   441: isub
    //   442: bipush #20
    //   444: isub
    //   445: istore #27
    //   447: iload #27
    //   449: iload #23
    //   451: isub
    //   452: iload #24
    //   454: isub
    //   455: istore #28
    //   457: aload_0
    //   458: aload_1
    //   459: ldc_w 1053565340
    //   462: ldc_w 1148442154
    //   465: iand
    //   466: iconst_0
    //   467: ior
    //   468: ldc_w 53236371
    //   471: iand
    //   472: ldc_w '둤ꑤ'
    //   475: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   480: checkcast java/lang/StringBuilder
    //   483: goto -> 920
    //   486: swap
    //   487: ldc_w -1803695485
    //   490: ldc_w -1551541516
    //   493: ishl
    //   494: ldc_w -1473249277
    //   497: ixor
    //   498: dup2
    //   499: if_icmpge -> 365
    //   502: pop
    //   503: dup2
    //   504: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   509: dup
    //   510: ldc_w 65532
    //   513: iand
    //   514: iconst_2
    //   515: ishr
    //   516: swap
    //   517: bipush #14
    //   519: ishl
    //   520: ior
    //   521: dup
    //   522: ldc 65504
    //   524: iand
    //   525: iconst_5
    //   526: ishr
    //   527: swap
    //   528: bipush #11
    //   530: ishl
    //   531: ior
    //   532: bipush #78
    //   534: ixor
    //   535: dup
    //   536: ldc_w 65472
    //   539: iand
    //   540: bipush #6
    //   542: ishr
    //   543: swap
    //   544: bipush #10
    //   546: ishl
    //   547: ior
    //   548: bipush #13
    //   550: isub
    //   551: i2c
    //   552: dup
    //   553: dup2_x2
    //   554: pop2
    //   555: dup2_x2
    //   556: dup2_x1
    //   557: pop2
    //   558: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   563: pop
    //   564: ldc_w 1389650774
    //   567: ldc_w -1916140971
    //   570: iushr
    //   571: iconst_1
    //   572: ior
    //   573: ldc_w 631567713
    //   576: iand
    //   577: iadd
    //   578: swap
    //   579: goto -> 486
    //   582: iload #29
    //   584: ldc_w 261407728
    //   587: isub
    //   588: ldc_w 1243529476
    //   591: iadd
    //   592: ldc_w 470114747
    //   595: ixor
    //   596: ldc_w 620100358
    //   599: iadd
    //   600: ldc_w 2004120567
    //   603: isub
    //   604: ldc_w 35513987
    //   607: isub
    //   608: lookupswitch default -> 1402, -872115619 -> 1402, 789530501 -> 267
    //   636: pop2
    //   637: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   642: <illegal opcode> JNT : ()Lpw;
    //   647: iload #28
    //   649: iload #25
    //   651: iload #23
    //   653: iload #26
    //   655: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   660: return
    //   661: pop2
    //   662: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   667: iload #10
    //   669: iload #15
    //   671: iconst_2
    //   672: idiv
    //   673: iadd
    //   674: i2d
    //   675: dload #17
    //   677: ldc2_w 2.0
    //   680: ddiv
    //   681: dsub
    //   682: iload #14
    //   684: iload #16
    //   686: iadd
    //   687: iconst_5
    //   688: iadd
    //   689: i2d
    //   690: <illegal opcode> JNT : ()Lpw;
    //   695: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   700: pop2
    //   701: aload_0
    //   702: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   707: astore #19
    //   709: iload #10
    //   711: iload #15
    //   713: iadd
    //   714: bipush #15
    //   716: iadd
    //   717: istore #20
    //   719: aload_1
    //   720: bipush #50
    //   722: bipush #50
    //   724: bipush #55
    //   726: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   731: checkcast pw
    //   734: iload #20
    //   736: iconst_1
    //   737: isub
    //   738: i2d
    //   739: iload #14
    //   741: iconst_1
    //   742: isub
    //   743: i2d
    //   744: iload #20
    //   746: iload #15
    //   748: iadd
    //   749: iconst_1
    //   750: iadd
    //   751: i2d
    //   752: iload #14
    //   754: iload #16
    //   756: iadd
    //   757: iconst_1
    //   758: iadd
    //   759: i2d
    //   760: ldc2_w 4.0
    //   763: ldc2_w 4.0
    //   766: ldc2_w 4.0
    //   769: ldc2_w 4.0
    //   772: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   777: aload_1
    //   778: aload #19
    //   780: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   785: aload #19
    //   787: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   792: aload #19
    //   794: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   799: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   804: checkcast pw
    //   807: iload #20
    //   809: i2d
    //   810: iload #14
    //   812: i2d
    //   813: iload #20
    //   815: iload #15
    //   817: iadd
    //   818: i2d
    //   819: iload #14
    //   821: iload #16
    //   823: iadd
    //   824: i2d
    //   825: ldc2_w 3.0
    //   828: ldc2_w 3.0
    //   831: ldc2_w 3.0
    //   834: ldc2_w 3.0
    //   837: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   842: aload_1
    //   843: ldc_w 242043998
    //   846: dup
    //   847: iand
    //   848: ldc_w 242043998
    //   851: ixor
    //   852: ldc_w 'ﾸ뾽㾆'
    //   855: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   860: checkcast java/lang/StringBuilder
    //   863: goto -> 1141
    //   866: iload #29
    //   868: ldc_w 324337774
    //   871: isub
    //   872: ldc_w 46215284
    //   875: ixor
    //   876: ldc_w 1234873506
    //   879: isub
    //   880: ldc_w 1753234859
    //   883: isub
    //   884: ldc_w 171650879
    //   887: ixor
    //   888: ldc_w 1231482880
    //   891: ixor
    //   892: lookupswitch default -> 636, -1942785844 -> 979, 1856173565 -> 636
    //   920: ldc_w 233291034
    //   923: ldc_w 1831090357
    //   926: ishl
    //   927: ldc_w 35361622
    //   930: ior
    //   931: ldc_w 379322231
    //   934: iand
    //   935: istore #29
    //   937: goto -> 582
    //   940: pop2
    //   941: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   946: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   951: dstore #21
    //   953: aload_1
    //   954: ldc_w -145959219
    //   957: ldc_w -436992676
    //   960: iadd
    //   961: ldc_w -582951895
    //   964: ixor
    //   965: ldc_w '䜋朎꜐'
    //   968: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   973: checkcast java/lang/StringBuilder
    //   976: goto -> 486
    //   979: pop2
    //   980: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   985: aload_0
    //   986: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   991: iload #27
    //   993: iload #25
    //   995: iload #23
    //   997: iload #26
    //   999: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   1004: aload_0
    //   1005: aload_1
    //   1006: ldc_w 727931021
    //   1009: ldc_w -516387533
    //   1012: dup2
    //   1013: ishl
    //   1014: ixor
    //   1015: imul
    //   1016: ldc_w 1772113175
    //   1019: ixor
    //   1020: ldc_w 'śŹŶŻŽŴ'
    //   1023: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1028: checkcast java/lang/StringBuilder
    //   1031: goto -> 1278
    //   1034: ldc_w -1331718354
    //   1037: ldc_w 1151810759
    //   1040: ior
    //   1041: ldc_w -2044714527
    //   1044: ior
    //   1045: ldc_w -9427463
    //   1048: iand
    //   1049: istore #29
    //   1051: goto -> 866
    //   1054: swap
    //   1055: ldc_w 2018550022
    //   1058: ldc_w 73601062
    //   1061: dup_x1
    //   1062: ior
    //   1063: ior
    //   1064: ldc_w 2087956782
    //   1067: ixor
    //   1068: dup2
    //   1069: if_icmpge -> 1237
    //   1072: pop
    //   1073: dup2
    //   1074: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1079: dup
    //   1080: ldc 64512
    //   1082: iand
    //   1083: bipush #10
    //   1085: ishr
    //   1086: swap
    //   1087: bipush #6
    //   1089: ishl
    //   1090: ior
    //   1091: sipush #201
    //   1094: ixor
    //   1095: bipush #36
    //   1097: iadd
    //   1098: sipush #192
    //   1101: isub
    //   1102: sipush #145
    //   1105: iadd
    //   1106: i2c
    //   1107: dup
    //   1108: dup2_x2
    //   1109: pop2
    //   1110: dup2_x2
    //   1111: dup2_x1
    //   1112: pop2
    //   1113: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1118: pop
    //   1119: ldc_w -1189592668
    //   1122: ldc_w -1219420289
    //   1125: ldc_w -213191461
    //   1128: isub
    //   1129: imul
    //   1130: iconst_1
    //   1131: ior
    //   1132: ldc_w 1174929537
    //   1135: iand
    //   1136: iadd
    //   1137: swap
    //   1138: goto -> 1054
    //   1141: swap
    //   1142: ldc_w -886808919
    //   1145: ldc_w -1385035488
    //   1148: iadd
    //   1149: iconst_3
    //   1150: ior
    //   1151: ldc_w 123797511
    //   1154: iand
    //   1155: dup2
    //   1156: if_icmpge -> 940
    //   1159: pop
    //   1160: dup2
    //   1161: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1166: bipush #98
    //   1168: ixor
    //   1169: bipush #111
    //   1171: iadd
    //   1172: dup
    //   1173: ldc_w 49152
    //   1176: iand
    //   1177: bipush #14
    //   1179: ishr
    //   1180: swap
    //   1181: iconst_2
    //   1182: ishl
    //   1183: ior
    //   1184: iconst_2
    //   1185: isub
    //   1186: sipush #212
    //   1189: isub
    //   1190: i2c
    //   1191: dup
    //   1192: dup2_x2
    //   1193: pop2
    //   1194: dup2_x2
    //   1195: dup2_x1
    //   1196: pop2
    //   1197: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1202: pop
    //   1203: ldc_w -1367254129
    //   1206: ldc_w -790102362
    //   1209: isub
    //   1210: ldc_w -577151768
    //   1213: ixor
    //   1214: iadd
    //   1215: swap
    //   1216: goto -> 1141
    //   1219: ldc_w 2059797060
    //   1222: dup
    //   1223: ishr
    //   1224: ldc_w -1868977534
    //   1227: ior
    //   1228: ldc_w -555898182
    //   1231: iand
    //   1232: istore #29
    //   1234: goto -> 866
    //   1237: pop2
    //   1238: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1243: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   1248: dstore #17
    //   1250: aload_1
    //   1251: ldc_w -1958835546
    //   1254: ldc_w -349914189
    //   1257: ixor
    //   1258: iconst_0
    //   1259: ior
    //   1260: ldc_w 170182312
    //   1263: iand
    //   1264: ldc_w '䀳<쀹䀹쀹;쀷耺'
    //   1267: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1272: checkcast java/lang/StringBuilder
    //   1275: goto -> 1299
    //   1278: ldc_w 1104561348
    //   1281: ldc_w -2089253117
    //   1284: swap
    //   1285: iand
    //   1286: ldc_w 1680132654
    //   1289: ior
    //   1290: ldc_w -315827601
    //   1293: iand
    //   1294: istore #29
    //   1296: goto -> 582
    //   1299: swap
    //   1300: ldc_w 1657651141
    //   1303: ldc_w 990188775
    //   1306: ishl
    //   1307: bipush #8
    //   1309: ior
    //   1310: ldc_w -2011161509
    //   1313: iand
    //   1314: dup2
    //   1315: if_icmpge -> 661
    //   1318: pop
    //   1319: dup2
    //   1320: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1325: dup
    //   1326: ldc_w 49152
    //   1329: iand
    //   1330: bipush #14
    //   1332: ishr
    //   1333: swap
    //   1334: iconst_2
    //   1335: ishl
    //   1336: ior
    //   1337: dup
    //   1338: ldc_w 32768
    //   1341: iand
    //   1342: bipush #15
    //   1344: ishr
    //   1345: swap
    //   1346: iconst_1
    //   1347: ishl
    //   1348: ior
    //   1349: sipush #252
    //   1352: isub
    //   1353: dup
    //   1354: iconst_0
    //   1355: iand
    //   1356: bipush #16
    //   1358: ishr
    //   1359: swap
    //   1360: iconst_0
    //   1361: ishl
    //   1362: ior
    //   1363: dup
    //   1364: ldc_w 65534
    //   1367: iand
    //   1368: iconst_1
    //   1369: ishr
    //   1370: swap
    //   1371: bipush #15
    //   1373: ishl
    //   1374: ior
    //   1375: i2c
    //   1376: dup
    //   1377: dup2_x2
    //   1378: pop2
    //   1379: dup2_x2
    //   1380: dup2_x1
    //   1381: pop2
    //   1382: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1387: pop
    //   1388: ldc_w -76232949
    //   1391: dup
    //   1392: iand
    //   1393: ldc_w -76232950
    //   1396: ixor
    //   1397: iadd
    //   1398: swap
    //   1399: goto -> 1299
    //   1402: swap
    //   1403: ldc_w 1255838741
    //   1406: ldc_w -819390075
    //   1409: isub
    //   1410: ldc_w 2075228818
    //   1413: ixor
    //   1414: dup2
    //   1415: if_icmpge -> 1219
    //   1418: pop
    //   1419: dup2
    //   1420: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1425: bipush #64
    //   1427: isub
    //   1428: bipush #33
    //   1430: isub
    //   1431: dup
    //   1432: ldc 64512
    //   1434: iand
    //   1435: bipush #10
    //   1437: ishr
    //   1438: swap
    //   1439: bipush #6
    //   1441: ishl
    //   1442: ior
    //   1443: bipush #65
    //   1445: ixor
    //   1446: sipush #227
    //   1449: ixor
    //   1450: i2c
    //   1451: dup
    //   1452: dup2_x2
    //   1453: pop2
    //   1454: dup2_x2
    //   1455: dup2_x1
    //   1456: pop2
    //   1457: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1462: pop
    //   1463: ldc_w -1591739776
    //   1466: ldc_w 2135051404
    //   1469: iadd
    //   1470: ldc_w 543311629
    //   1473: ixor
    //   1474: iadd
    //   1475: swap
    //   1476: goto -> 920
  }
  
  public void nl(mv parammv, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: goto -> 261
    //   3: ldc_w -2092187718
    //   6: ldc_w 871609374
    //   9: ishr
    //   10: ldc_w -191706052
    //   13: ior
    //   14: ldc_w -167776579
    //   17: iand
    //   18: istore #11
    //   20: goto -> 43
    //   23: ldc_w 1747632712
    //   26: ldc_w 1068361711
    //   29: ishl
    //   30: ldc_w 283893249
    //   33: ior
    //   34: ldc_w -588251149
    //   37: iand
    //   38: istore #11
    //   40: goto -> 43
    //   43: iload #11
    //   45: ldc_w 1069970206
    //   48: iadd
    //   49: ldc_w 1745424067
    //   52: ixor
    //   53: ldc_w 302735861
    //   56: iadd
    //   57: ldc_w 2033286086
    //   60: iadd
    //   61: ldc_w 901744775
    //   64: isub
    //   65: ldc_w 86982855
    //   68: iadd
    //   69: lookupswitch default -> 269, -1199831788 -> 110, 1399584215 -> 269
    //   96: ldc_w -1933375631
    //   99: dup
    //   100: imul
    //   101: ldc_w 300444511
    //   104: ixor
    //   105: istore #11
    //   107: goto -> 180
    //   110: iload #8
    //   112: iload #6
    //   114: if_icmpge -> 23
    //   117: aload_0
    //   118: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   123: iload #7
    //   125: iload #6
    //   127: imul
    //   128: iload #8
    //   130: iadd
    //   131: iaload
    //   132: istore #9
    //   134: iload #9
    //   136: <illegal opcode> JNT : (I)Ljava/lang/Object;
    //   141: checkcast pw
    //   144: astore #10
    //   146: aload_1
    //   147: iload_2
    //   148: iload #8
    //   150: iconst_4
    //   151: imul
    //   152: iadd
    //   153: i2d
    //   154: iload_3
    //   155: iload #7
    //   157: iconst_4
    //   158: imul
    //   159: iadd
    //   160: i2d
    //   161: ldc2_w 4.0
    //   164: ldc2_w 4.0
    //   167: aload #10
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;DDDDLjava/lang/Object;)V
    //   174: iinc #8, 1
    //   177: goto -> 3
    //   180: iload #11
    //   182: ldc_w 1204537171
    //   185: ixor
    //   186: ldc_w 791217356
    //   189: isub
    //   190: ldc_w 940656590
    //   193: ixor
    //   194: ldc_w 1601467217
    //   197: ixor
    //   198: ldc_w 1267456209
    //   201: isub
    //   202: ldc_w 1511457550
    //   205: iadd
    //   206: lookupswitch default -> 287, -54786565 -> 287, 364922531 -> 232
    //   232: iload #7
    //   234: iload #6
    //   236: if_icmpge -> 96
    //   239: iconst_0
    //   240: istore #8
    //   242: goto -> 3
    //   245: ldc_w -959027257
    //   248: ldc_w -835295367
    //   251: isub
    //   252: ldc_w 806546136
    //   255: ixor
    //   256: istore #11
    //   258: goto -> 180
    //   261: ldc_w -1699201106
    //   264: istore #11
    //   266: goto -> 275
    //   269: iinc #7, 1
    //   272: goto -> 245
    //   275: iload #4
    //   277: iconst_4
    //   278: idiv
    //   279: istore #6
    //   281: iconst_0
    //   282: istore #7
    //   284: goto -> 245
    //   287: aload_1
    //   288: bipush #50
    //   290: bipush #50
    //   292: bipush #55
    //   294: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   299: checkcast pw
    //   302: iload_2
    //   303: iconst_1
    //   304: isub
    //   305: i2d
    //   306: iload_3
    //   307: iconst_1
    //   308: isub
    //   309: i2d
    //   310: iload_2
    //   311: iload #4
    //   313: iadd
    //   314: iconst_1
    //   315: iadd
    //   316: i2d
    //   317: iload_3
    //   318: iload #5
    //   320: iadd
    //   321: iconst_1
    //   322: iadd
    //   323: i2d
    //   324: ldc2_w 2.0
    //   327: ldc2_w 2.0
    //   330: ldc2_w 2.0
    //   333: ldc2_w 2.0
    //   336: dconst_1
    //   337: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDDD)V
    //   342: iload_2
    //   343: aload_0
    //   344: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   349: iload #4
    //   351: i2d
    //   352: dmul
    //   353: d2i
    //   354: iadd
    //   355: istore #7
    //   357: iload_3
    //   358: dconst_1
    //   359: aload_0
    //   360: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   365: dsub
    //   366: iload #5
    //   368: i2d
    //   369: dmul
    //   370: d2i
    //   371: iadd
    //   372: istore #8
    //   374: aload_1
    //   375: iconst_0
    //   376: iconst_0
    //   377: iconst_0
    //   378: sipush #200
    //   381: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   386: checkcast pw
    //   389: iload #7
    //   391: i2d
    //   392: iload #8
    //   394: i2d
    //   395: ldc2_w 6.0
    //   398: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDD)V
    //   403: aload_1
    //   404: sipush #255
    //   407: sipush #255
    //   410: sipush #255
    //   413: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   418: checkcast pw
    //   421: iload #7
    //   423: i2d
    //   424: iload #8
    //   426: i2d
    //   427: ldc2_w 5.0
    //   430: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDD)V
    //   435: aload_0
    //   436: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   441: astore #9
    //   443: aload_1
    //   444: aload #9
    //   446: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   451: aload #9
    //   453: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   458: aload #9
    //   460: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   465: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   470: checkcast pw
    //   473: iload #7
    //   475: i2d
    //   476: iload #8
    //   478: i2d
    //   479: ldc2_w 4.0
    //   482: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDD)V
    //   487: return
  }
  
  public void avv(mv parammv, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: goto -> 252
    //   3: ldc_w 1438859548
    //   6: dup
    //   7: ldc_w -1989789694
    //   10: ishr
    //   11: iadd
    //   12: ldc_w 1344529666
    //   15: ior
    //   16: ldc_w 1416363806
    //   19: iand
    //   20: istore #10
    //   22: goto -> 201
    //   25: aload_1
    //   26: bipush #50
    //   28: bipush #50
    //   30: bipush #55
    //   32: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   37: checkcast pw
    //   40: iload_2
    //   41: iconst_1
    //   42: isub
    //   43: i2d
    //   44: iload_3
    //   45: iconst_1
    //   46: isub
    //   47: i2d
    //   48: iload_2
    //   49: iload #4
    //   51: iadd
    //   52: iconst_1
    //   53: iadd
    //   54: i2d
    //   55: iload_3
    //   56: iload #5
    //   58: iadd
    //   59: iconst_1
    //   60: iadd
    //   61: i2d
    //   62: ldc2_w 2.0
    //   65: ldc2_w 2.0
    //   68: ldc2_w 2.0
    //   71: ldc2_w 2.0
    //   74: dconst_1
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDDD)V
    //   80: iload_3
    //   81: aload_0
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   87: ldc2_w 360.0
    //   90: ddiv
    //   91: iload #5
    //   93: i2d
    //   94: dmul
    //   95: d2i
    //   96: iadd
    //   97: istore #7
    //   99: aload_1
    //   100: iconst_0
    //   101: iconst_0
    //   102: iconst_0
    //   103: sipush #180
    //   106: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   111: checkcast pw
    //   114: iload_2
    //   115: iconst_2
    //   116: isub
    //   117: i2d
    //   118: iload #7
    //   120: iconst_2
    //   121: isub
    //   122: i2d
    //   123: iload_2
    //   124: iload #4
    //   126: iadd
    //   127: iconst_2
    //   128: iadd
    //   129: i2d
    //   130: iload #7
    //   132: iconst_2
    //   133: iadd
    //   134: i2d
    //   135: ldc2_w 2.0
    //   138: ldc2_w 2.0
    //   141: ldc2_w 2.0
    //   144: ldc2_w 2.0
    //   147: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   152: aload_1
    //   153: sipush #255
    //   156: sipush #255
    //   159: sipush #255
    //   162: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   167: checkcast pw
    //   170: iload_2
    //   171: iconst_1
    //   172: isub
    //   173: i2d
    //   174: iload #7
    //   176: iconst_1
    //   177: isub
    //   178: i2d
    //   179: iload_2
    //   180: iload #4
    //   182: iadd
    //   183: iconst_1
    //   184: iadd
    //   185: i2d
    //   186: iload #7
    //   188: iconst_1
    //   189: iadd
    //   190: i2d
    //   191: dconst_1
    //   192: dconst_1
    //   193: dconst_1
    //   194: dconst_1
    //   195: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   200: return
    //   201: iload #10
    //   203: ldc_w 1071464731
    //   206: ixor
    //   207: ldc_w 1520182225
    //   210: ixor
    //   211: ldc_w 837612864
    //   214: ixor
    //   215: ldc_w 1402467457
    //   218: ixor
    //   219: ldc_w 1702124318
    //   222: ixor
    //   223: ldc_w 1138396266
    //   226: isub
    //   227: lookupswitch default -> 25, -1112706654 -> 260, -292339539 -> 25
    //   252: ldc_w 1635191621
    //   255: istore #10
    //   257: goto -> 319
    //   260: iload #7
    //   262: iload #6
    //   264: if_icmpge -> 3
    //   267: aload_0
    //   268: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   273: iload #7
    //   275: iaload
    //   276: istore #8
    //   278: iload #8
    //   280: <illegal opcode> JNT : (I)Ljava/lang/Object;
    //   285: checkcast pw
    //   288: astore #9
    //   290: aload_1
    //   291: iload_2
    //   292: i2d
    //   293: iload_3
    //   294: iload #7
    //   296: iconst_4
    //   297: imul
    //   298: iadd
    //   299: i2d
    //   300: iload #4
    //   302: i2d
    //   303: ldc2_w 4.0
    //   306: aload #9
    //   308: <illegal opcode> JNT : (Ljava/lang/Object;DDDDLjava/lang/Object;)V
    //   313: iinc #7, 1
    //   316: goto -> 331
    //   319: iload #5
    //   321: iconst_4
    //   322: idiv
    //   323: istore #6
    //   325: iconst_0
    //   326: istore #7
    //   328: goto -> 331
    //   331: ldc_w 1410949099
    //   334: dup
    //   335: iand
    //   336: ldc_w 936417778
    //   339: ixor
    //   340: istore #10
    //   342: goto -> 201
  }
  
  public boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 186
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   15: istore_3
    //   16: aload_0
    //   17: aload_1
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   28: istore #4
    //   30: bipush #70
    //   32: istore #5
    //   34: bipush #8
    //   36: istore #6
    //   38: aload_0
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   44: istore #7
    //   46: aload_0
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   52: istore #8
    //   54: aload_0
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   60: aload_0
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   66: iadd
    //   67: iconst_1
    //   68: iadd
    //   69: bipush #14
    //   71: iadd
    //   72: istore #9
    //   74: aload_0
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   80: bipush #20
    //   82: iadd
    //   83: istore #10
    //   85: iload #9
    //   87: istore #11
    //   89: aload_0
    //   90: iload_3
    //   91: i2d
    //   92: iload #4
    //   94: i2d
    //   95: iload #10
    //   97: iload #11
    //   99: sipush #200
    //   102: sipush #200
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   110: ifeq -> 388
    //   113: aload_0
    //   114: iconst_1
    //   115: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   120: aload_0
    //   121: iload_3
    //   122: i2d
    //   123: iload #4
    //   125: i2d
    //   126: iload #10
    //   128: iload #11
    //   130: sipush #200
    //   133: sipush #200
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)V
    //   141: iconst_1
    //   142: ireturn
    //   143: aload_0
    //   144: iload_3
    //   145: i2d
    //   146: iload #4
    //   148: i2d
    //   149: iload #17
    //   151: iload #14
    //   153: iload #5
    //   155: iload #15
    //   157: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   162: ifeq -> 216
    //   165: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   170: checkcast net/minecraft/class_310
    //   173: aload_0
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   184: iconst_1
    //   185: ireturn
    //   186: ldc_w -513280308
    //   189: istore #18
    //   191: goto -> 3
    //   194: iconst_0
    //   195: ireturn
    //   196: ldc_w -1749946779
    //   199: ldc_w 1350437176
    //   202: iand
    //   203: ldc_w 1092009103
    //   206: ior
    //   207: ldc_w -314590033
    //   210: iand
    //   211: istore #18
    //   213: goto -> 337
    //   216: ldc_w 438972125
    //   219: ldc_w 797458093
    //   222: ixor
    //   223: ldc_w 1838739478
    //   226: ixor
    //   227: istore #18
    //   229: goto -> 337
    //   232: aload_0
    //   233: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   238: iload #8
    //   240: iadd
    //   241: bipush #45
    //   243: isub
    //   244: istore #14
    //   246: bipush #30
    //   248: istore #15
    //   250: aload_0
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   256: iload #7
    //   258: iadd
    //   259: iload #5
    //   261: isub
    //   262: bipush #20
    //   264: isub
    //   265: istore #16
    //   267: iload #16
    //   269: iload #5
    //   271: isub
    //   272: iload #6
    //   274: isub
    //   275: istore #17
    //   277: aload_0
    //   278: iload_3
    //   279: i2d
    //   280: iload #4
    //   282: i2d
    //   283: iload #16
    //   285: iload #14
    //   287: iload #5
    //   289: iload #15
    //   291: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   296: ifeq -> 196
    //   299: aload_0
    //   300: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/function/Consumer;
    //   305: aload_0
    //   306: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   311: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   316: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   321: checkcast net/minecraft/class_310
    //   324: aload_0
    //   325: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   330: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   335: iconst_1
    //   336: ireturn
    //   337: iload #18
    //   339: ldc_w 30701264
    //   342: isub
    //   343: ldc_w 830467821
    //   346: ixor
    //   347: ldc_w 335217427
    //   350: iadd
    //   351: ldc_w 1260295817
    //   354: isub
    //   355: ldc_w 390447622
    //   358: isub
    //   359: ldc_w 131580824
    //   362: isub
    //   363: lookupswitch default -> 143, -1210281442 -> 143, 282619495 -> 194
    //   388: iload #10
    //   390: sipush #200
    //   393: iadd
    //   394: bipush #15
    //   396: iadd
    //   397: istore #12
    //   399: iload #11
    //   401: istore #13
    //   403: aload_0
    //   404: iload_3
    //   405: i2d
    //   406: iload #4
    //   408: i2d
    //   409: iload #12
    //   411: iload #13
    //   413: bipush #20
    //   415: sipush #200
    //   418: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   423: ifeq -> 232
    //   426: aload_0
    //   427: iconst_1
    //   428: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   433: aload_0
    //   434: iload #4
    //   436: i2d
    //   437: iload #13
    //   439: sipush #200
    //   442: <illegal opcode> JNT : (Ljava/lang/Object;DII)V
    //   447: iconst_1
    //   448: ireturn
  }
  
  public boolean method_25406(class_11909 paramclass_11909) {
    // Byte code:
    //   0: goto -> 19
    //   3: aload_0
    //   4: iconst_0
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   10: aload_0
    //   11: iconst_0
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   17: iconst_0
    //   18: ireturn
    //   19: goto -> 3
  }
  
  public boolean method_25403(class_11909 paramclass_11909, double paramDouble1, double paramDouble2) {
    // Byte code:
    //   0: goto -> 220
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   9: ifeq -> 200
    //   12: aload_0
    //   13: iload #7
    //   15: i2d
    //   16: iload #10
    //   18: sipush #200
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;DII)V
    //   26: iconst_1
    //   27: ireturn
    //   28: iconst_0
    //   29: ireturn
    //   30: iload #11
    //   32: ldc_w 1485791492
    //   35: ixor
    //   36: ldc_w 2018459348
    //   39: isub
    //   40: ldc_w 2050563853
    //   43: iadd
    //   44: ldc_w 771887892
    //   47: ixor
    //   48: ldc_w 57114582
    //   51: ixor
    //   52: ldc_w 876415541
    //   55: isub
    //   56: lookupswitch default -> 28, 158589735 -> 3, 2085164977 -> 28
    //   84: aload_0
    //   85: aload_1
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   96: istore #6
    //   98: aload_0
    //   99: aload_1
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   110: istore #7
    //   112: aload_0
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   118: aload_0
    //   119: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   124: iadd
    //   125: iconst_1
    //   126: iadd
    //   127: bipush #14
    //   129: iadd
    //   130: istore #8
    //   132: aload_0
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   138: bipush #20
    //   140: iadd
    //   141: istore #9
    //   143: iload #8
    //   145: istore #10
    //   147: aload_0
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   153: ifeq -> 180
    //   156: aload_0
    //   157: iload #6
    //   159: i2d
    //   160: iload #7
    //   162: i2d
    //   163: iload #9
    //   165: iload #10
    //   167: sipush #200
    //   170: sipush #200
    //   173: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)V
    //   178: iconst_1
    //   179: ireturn
    //   180: ldc_w 853316623
    //   183: ldc_w -1646890220
    //   186: ixor
    //   187: ldc_w 1348780129
    //   190: ior
    //   191: ldc_w 1457834213
    //   194: iand
    //   195: istore #11
    //   197: goto -> 30
    //   200: ldc_w 731282898
    //   203: ldc_w -862228647
    //   206: iushr
    //   207: ldc_w -1015673362
    //   210: ior
    //   211: ldc_w -948551697
    //   214: iand
    //   215: istore #11
    //   217: goto -> 30
    //   220: ldc_w -1519938674
    //   223: istore #11
    //   225: goto -> 84
  }
  
  public void pgf(double paramDouble1, double paramDouble2, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: goto -> 50
    //   3: aload_0
    //   4: dload_1
    //   5: iload #5
    //   7: i2d
    //   8: dsub
    //   9: iload #7
    //   11: i2d
    //   12: ddiv
    //   13: dconst_0
    //   14: dconst_1
    //   15: <illegal opcode> JNT : (DDD)D
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   25: aload_0
    //   26: dconst_1
    //   27: dload_3
    //   28: iload #6
    //   30: i2d
    //   31: dsub
    //   32: iload #8
    //   34: i2d
    //   35: ddiv
    //   36: dsub
    //   37: dconst_0
    //   38: dconst_1
    //   39: <illegal opcode> JNT : (DDD)D
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   49: return
    //   50: goto -> 3
  }
  
  public void ljn(double paramDouble, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: goto -> 31
    //   3: aload_0
    //   4: dload_1
    //   5: iload_3
    //   6: i2d
    //   7: dsub
    //   8: iload #4
    //   10: i2d
    //   11: ddiv
    //   12: ldc2_w 360.0
    //   15: dmul
    //   16: dconst_0
    //   17: ldc2_w 359.99
    //   20: <illegal opcode> JNT : (DDD)D
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   30: return
    //   31: goto -> 3
  }
  
  public boolean method_25404(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 22
    //   3: ldc_w -1511615940
    //   6: ldc_w 1958272088
    //   9: iadd
    //   10: ldc_w 1126209912
    //   13: ior
    //   14: ldc_w -613827720
    //   17: iand
    //   18: istore_2
    //   19: goto -> 31
    //   22: ldc_w -1616559951
    //   25: istore_2
    //   26: goto -> 84
    //   29: iconst_0
    //   30: ireturn
    //   31: iload_2
    //   32: ldc_w 1541002603
    //   35: iadd
    //   36: ldc_w 811473439
    //   39: isub
    //   40: ldc_w 1389013325
    //   43: iadd
    //   44: ldc_w 832281602
    //   47: iadd
    //   48: ldc_w 614952840
    //   51: isub
    //   52: ldc_w 925007825
    //   55: ixor
    //   56: lookupswitch default -> 132, -1317967652 -> 132, -783928486 -> 29
    //   84: aload_1
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   90: sipush #256
    //   93: if_icmpne -> 117
    //   96: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   101: checkcast net/minecraft/class_310
    //   104: aload_0
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   110: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   115: iconst_1
    //   116: ireturn
    //   117: ldc_w 1162334233
    //   120: ldc_w -1790956430
    //   123: iushr
    //   124: ldc_w -82275157
    //   127: ixor
    //   128: istore_2
    //   129: goto -> 31
    //   132: aload_1
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   138: sipush #257
    //   141: if_icmpne -> 3
    //   144: aload_0
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/function/Consumer;
    //   150: aload_0
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   161: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   166: checkcast net/minecraft/class_310
    //   169: aload_0
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   175: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   180: iconst_1
    //   181: ireturn
  }
  
  static {
    // Byte code:
    //   0: ldc_w -860098319
    //   3: ldc_w -1718397439
    //   6: ixor
    //   7: bipush #49
    //   9: ior
    //   10: ldc_w 134629817
    //   13: iand
    //   14: anewarray java/lang/invoke/MethodHandle
    //   17: putstatic y.uhy : [Ljava/lang/invoke/MethodHandle;
    //   20: goto -> 23
    //   23: goto -> 26
    //   26: sipush #150
    //   29: sipush #150
    //   32: sipush #150
    //   35: sipush #255
    //   38: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   43: checkcast pw
    //   46: putstatic y.xj : Lpw;
    //   49: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1005
    //   3: ixor
    //   4: goto -> 442
    //   7: ldc 65408
    //   9: goto -> 1348
    //   12: dup
    //   13: goto -> 216
    //   16: iconst_4
    //   17: goto -> 1034
    //   20: iand
    //   21: goto -> 714
    //   24: ldc_w 351961861
    //   27: goto -> 382
    //   30: aload_0
    //   31: aload #7
    //   33: aload #5
    //   35: aload #6
    //   37: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   40: goto -> 523
    //   43: bipush #10
    //   45: goto -> 1117
    //   48: iconst_0
    //   49: goto -> 1344
    //   52: goto -> 313
    //   55: ishl
    //   56: goto -> 1233
    //   59: ixor
    //   60: goto -> 1288
    //   63: iadd
    //   64: goto -> 302
    //   67: dup
    //   68: goto -> 1156
    //   71: iadd
    //   72: goto -> 231
    //   75: bipush #33
    //   77: goto -> 602
    //   80: dup2
    //   81: goto -> 759
    //   84: iadd
    //   85: goto -> 845
    //   88: isub
    //   89: goto -> 24
    //   92: dup2
    //   93: invokevirtual charAt : (I)C
    //   96: goto -> 1298
    //   99: ishl
    //   100: goto -> 1326
    //   103: ldc_w 2067839475
    //   106: goto -> 983
    //   109: pop2
    //   110: invokevirtual toString : ()Ljava/lang/String;
    //   113: astore #5
    //   115: aload_3
    //   116: iconst_2
    //   117: aaload
    //   118: checkcast java/lang/String
    //   121: new java/lang/StringBuilder
    //   124: dup
    //   125: dup2_x1
    //   126: pop2
    //   127: invokespecial <init> : (Ljava/lang/String;)V
    //   130: ldc_w 709976364
    //   133: goto -> 418
    //   136: dup2
    //   137: goto -> 1131
    //   140: isub
    //   141: goto -> 412
    //   144: dup
    //   145: goto -> 572
    //   148: ldc_w 61440
    //   151: iand
    //   152: goto -> 176
    //   155: ldc_w 49152
    //   158: goto -> 1148
    //   161: swap
    //   162: aastore
    //   163: goto -> 306
    //   166: ior
    //   167: goto -> 199
    //   170: ldc_w 1779185438
    //   173: goto -> 284
    //   176: bipush #12
    //   178: ishr
    //   179: goto -> 787
    //   182: ldc_w 737092850
    //   185: goto -> 67
    //   188: ishr
    //   189: swap
    //   190: iconst_2
    //   191: goto -> 679
    //   194: bipush #10
    //   196: goto -> 728
    //   199: dup
    //   200: goto -> 155
    //   203: pop
    //   204: goto -> 182
    //   207: ior
    //   208: goto -> 75
    //   211: ldc 64512
    //   213: goto -> 1204
    //   216: iand
    //   217: goto -> 48
    //   220: goto -> 512
    //   223: isub
    //   224: goto -> 722
    //   227: imul
    //   228: goto -> 504
    //   231: lookupswitch default -> 946, 676138086 -> 30, 1171910306 -> 30, 1353073510 -> 624, 1448390065 -> 1137, 2007951975 -> 457
    //   280: isub
    //   281: goto -> 1057
    //   284: iadd
    //   285: goto -> 1302
    //   288: iand
    //   289: goto -> 194
    //   292: ldc_w -1873870023
    //   295: goto -> 1067
    //   298: dup
    //   299: goto -> 211
    //   302: dup
    //   303: goto -> 1112
    //   306: aload_2
    //   307: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   310: goto -> 586
    //   313: swap
    //   314: dup
    //   315: invokevirtual length : ()I
    //   318: swap
    //   319: dup_x2
    //   320: pop
    //   321: goto -> 876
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
    //   350: ldc_w 1218773260
    //   353: goto -> 999
    //   356: sipush #212
    //   359: goto -> 1041
    //   362: iand
    //   363: goto -> 830
    //   366: pop
    //   367: goto -> 580
    //   370: ishl
    //   371: goto -> 1247
    //   374: dup
    //   375: goto -> 923
    //   378: isub
    //   379: goto -> 1075
    //   382: isub
    //   383: goto -> 1255
    //   386: isub
    //   387: goto -> 498
    //   390: iadd
    //   391: goto -> 661
    //   394: ldc_w 1980990555
    //   397: goto -> 1169
    //   400: iand
    //   401: goto -> 494
    //   404: ixor
    //   405: goto -> 802
    //   408: ior
    //   409: goto -> 860
    //   412: ldc_w 1262531897
    //   415: goto -> 928
    //   418: ldc_w -531719856
    //   421: goto -> 940
    //   424: isub
    //   425: goto -> 1273
    //   428: ishr
    //   429: swap
    //   430: bipush #9
    //   432: goto -> 1243
    //   435: sipush #159
    //   438: isub
    //   439: goto -> 793
    //   442: bipush #18
    //   444: goto -> 1200
    //   447: isub
    //   448: goto -> 637
    //   451: bipush #124
    //   453: ixor
    //   454: goto -> 1352
    //   457: aload_0
    //   458: aload #7
    //   460: aload #5
    //   462: aload #6
    //   464: ldc y
    //   466: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   469: goto -> 523
    //   472: iadd
    //   473: goto -> 824
    //   476: ior
    //   477: goto -> 298
    //   480: ldc_w 1952762951
    //   483: goto -> 84
    //   486: iadd
    //   487: goto -> 735
    //   490: i2c
    //   491: goto -> 1251
    //   494: iadd
    //   495: goto -> 1362
    //   498: ldc_w 1980990555
    //   501: goto -> 919
    //   504: iconst_1
    //   505: goto -> 576
    //   508: isub
    //   509: goto -> 480
    //   512: swap
    //   513: dup
    //   514: invokevirtual length : ()I
    //   517: swap
    //   518: dup_x2
    //   519: pop
    //   520: goto -> 80
    //   523: dup
    //   524: getstatic y.uhy : [Ljava/lang/invoke/MethodHandle;
    //   527: swap
    //   528: iload #10
    //   530: goto -> 1227
    //   533: dup
    //   534: ifnonnull -> 523
    //   537: goto -> 612
    //   540: ldc_w 1779185438
    //   543: goto -> 1081
    //   546: sipush #186
    //   549: goto -> 745
    //   552: i2c
    //   553: goto -> 690
    //   556: ixor
    //   557: goto -> 356
    //   560: iadd
    //   561: goto -> 220
    //   564: isub
    //   565: goto -> 765
    //   568: iadd
    //   569: goto -> 808
    //   572: iadd
    //   573: goto -> 1102
    //   576: ior
    //   577: goto -> 987
    //   580: ldc_w 839600603
    //   583: goto -> 1411
    //   586: astore_0
    //   587: new java/lang/invoke/MutableCallSite
    //   590: dup
    //   591: aload_0
    //   592: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   595: areturn
    //   596: ishr
    //   597: swap
    //   598: iconst_2
    //   599: goto -> 1308
    //   602: iadd
    //   603: goto -> 552
    //   606: ldc_w 698531856
    //   609: goto -> 835
    //   612: pop
    //   613: goto -> 324
    //   616: iand
    //   617: goto -> 16
    //   620: dup
    //   621: goto -> 839
    //   624: aload_0
    //   625: aload #7
    //   627: aload #5
    //   629: aload #6
    //   631: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   634: goto -> 523
    //   637: ldc_w 1262531897
    //   640: goto -> 1376
    //   643: ldc_w 1196301365
    //   646: goto -> 140
    //   649: sipush #251
    //   652: goto -> 3
    //   655: sipush #154
    //   658: goto -> 486
    //   661: ldc_w 1414474505
    //   664: goto -> 872
    //   667: ior
    //   668: goto -> 292
    //   671: getstatic y.uhy : [Ljava/lang/invoke/MethodHandle;
    //   674: iload #10
    //   676: goto -> 1292
    //   679: ishl
    //   680: goto -> 207
    //   683: ishr
    //   684: swap
    //   685: bipush #11
    //   687: goto -> 370
    //   690: dup
    //   691: dup2_x2
    //   692: pop2
    //   693: dup2_x2
    //   694: dup2_x1
    //   695: pop2
    //   696: invokevirtual setCharAt : (IC)V
    //   699: goto -> 1063
    //   702: ldc_w -2147467232
    //   705: goto -> 1152
    //   708: ldc_w 351961861
    //   711: goto -> 280
    //   714: iconst_5
    //   715: goto -> 683
    //   718: iand
    //   719: goto -> 560
    //   722: ldc_w 169181490
    //   725: goto -> 568
    //   728: ishr
    //   729: swap
    //   730: bipush #6
    //   732: goto -> 55
    //   735: dup
    //   736: goto -> 1365
    //   739: ldc_w 1196301365
    //   742: goto -> 447
    //   745: iadd
    //   746: goto -> 855
    //   749: sipush #140
    //   752: goto -> 404
    //   755: ishl
    //   756: goto -> 979
    //   759: if_icmpge -> 109
    //   762: goto -> 814
    //   765: ldc_w 2067839475
    //   768: goto -> 957
    //   771: ldc_w -1793851390
    //   774: goto -> 1358
    //   777: ldc_w 860017032
    //   780: goto -> 1030
    //   783: pop
    //   784: goto -> 92
    //   787: swap
    //   788: iconst_4
    //   789: ishl
    //   790: goto -> 969
    //   793: bipush #55
    //   795: goto -> 1422
    //   798: isub
    //   799: goto -> 1406
    //   802: sipush #240
    //   805: goto -> 378
    //   808: ldc_w 571678009
    //   811: goto -> 961
    //   814: pop
    //   815: goto -> 1095
    //   818: ldc_w 1899042551
    //   821: goto -> 472
    //   824: ldc_w 345471084
    //   827: goto -> 508
    //   830: bipush #14
    //   832: goto -> 596
    //   835: iand
    //   836: goto -> 313
    //   839: ldc_w 49152
    //   842: goto -> 362
    //   845: ldc_w 204283816
    //   848: goto -> 223
    //   851: iconst_0
    //   852: goto -> 1214
    //   855: bipush #72
    //   857: goto -> 63
    //   860: ldc_w 1073875587
    //   863: goto -> 718
    //   866: ldc_w 889637282
    //   869: goto -> 1261
    //   872: ixor
    //   873: goto -> 973
    //   876: dup2
    //   877: goto -> 1237
    //   880: ishl
    //   881: goto -> 1160
    //   884: pop2
    //   885: invokevirtual toString : ()Ljava/lang/String;
    //   888: ldc y
    //   890: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   893: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   896: astore #6
    //   898: aload_3
    //   899: iconst_3
    //   900: aaload
    //   901: checkcast java/lang/String
    //   904: new java/lang/StringBuilder
    //   907: dup
    //   908: dup2_x1
    //   909: pop2
    //   910: invokespecial <init> : (Ljava/lang/String;)V
    //   913: ldc_w -1839462547
    //   916: goto -> 12
    //   919: ixor
    //   920: goto -> 1053
    //   923: ldc 64512
    //   925: goto -> 288
    //   928: isub
    //   929: goto -> 1089
    //   932: isub
    //   933: goto -> 739
    //   936: pop
    //   937: goto -> 1124
    //   940: dup2
    //   941: imul
    //   942: ishr
    //   943: goto -> 965
    //   946: new java/lang/UnsupportedOperationException
    //   949: dup
    //   950: ldc_w 'Unsupported handle type!'
    //   953: invokespecial <init> : (Ljava/lang/String;)V
    //   956: athrow
    //   957: iadd
    //   958: goto -> 170
    //   961: ixor
    //   962: goto -> 1208
    //   965: isub
    //   966: goto -> 1430
    //   969: ior
    //   970: goto -> 1164
    //   973: ldc_w 998935931
    //   976: goto -> 71
    //   979: ior
    //   980: goto -> 1085
    //   983: iadd
    //   984: goto -> 540
    //   987: ldc_w 638715273
    //   990: goto -> 400
    //   993: ldc_w 441930446
    //   996: goto -> 1049
    //   999: ldc_w 840613783
    //   1002: goto -> 1385
    //   1005: goto -> 1330
    //   1008: dup2_x2
    //   1009: pop2
    //   1010: dup2_x2
    //   1011: dup2_x1
    //   1012: pop2
    //   1013: invokevirtual setCharAt : (IC)V
    //   1016: goto -> 366
    //   1019: bipush #14
    //   1021: goto -> 188
    //   1024: sipush #246
    //   1027: goto -> 798
    //   1030: isub
    //   1031: goto -> 103
    //   1034: ishr
    //   1035: swap
    //   1036: bipush #12
    //   1038: goto -> 755
    //   1041: ixor
    //   1042: goto -> 374
    //   1045: ixor
    //   1046: goto -> 649
    //   1049: isub
    //   1050: goto -> 708
    //   1053: aaload
    //   1054: goto -> 533
    //   1057: ldc_w 1113379604
    //   1060: goto -> 1397
    //   1063: pop
    //   1064: goto -> 1106
    //   1067: iand
    //   1068: goto -> 1312
    //   1071: iadd
    //   1072: goto -> 1316
    //   1075: sipush #208
    //   1078: goto -> 556
    //   1081: iadd
    //   1082: goto -> 993
    //   1085: dup
    //   1086: goto -> 7
    //   1089: ldc_w 860017032
    //   1092: goto -> 564
    //   1095: dup2
    //   1096: invokevirtual charAt : (I)C
    //   1099: goto -> 435
    //   1102: iconst_1
    //   1103: goto -> 408
    //   1106: ldc_w -676169058
    //   1109: goto -> 144
    //   1112: ldc 65504
    //   1114: goto -> 20
    //   1117: ishr
    //   1118: swap
    //   1119: bipush #6
    //   1121: goto -> 880
    //   1124: dup2
    //   1125: invokevirtual charAt : (I)C
    //   1128: goto -> 451
    //   1131: if_icmpge -> 884
    //   1134: goto -> 783
    //   1137: aload_0
    //   1138: aload #7
    //   1140: aload #6
    //   1142: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1145: goto -> 523
    //   1148: iand
    //   1149: goto -> 1019
    //   1152: iand
    //   1153: goto -> 512
    //   1156: imul
    //   1157: goto -> 1393
    //   1160: ior
    //   1161: goto -> 1401
    //   1164: bipush #93
    //   1166: goto -> 1045
    //   1169: ixor
    //   1170: goto -> 161
    //   1173: ishr
    //   1174: swap
    //   1175: bipush #7
    //   1177: goto -> 99
    //   1180: pop2
    //   1181: invokevirtual toString : ()Ljava/lang/String;
    //   1184: iconst_0
    //   1185: ldc y
    //   1187: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1190: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1193: astore #7
    //   1195: iload #4
    //   1197: goto -> 866
    //   1200: ixor
    //   1201: goto -> 1380
    //   1204: iand
    //   1205: goto -> 43
    //   1208: ldc_w 1480381843
    //   1211: goto -> 390
    //   1214: ior
    //   1215: goto -> 702
    //   1218: bipush #7
    //   1220: goto -> 428
    //   1223: iadd
    //   1224: goto -> 546
    //   1227: ldc_w 1050532400
    //   1230: goto -> 932
    //   1233: ior
    //   1234: goto -> 620
    //   1237: if_icmpge -> 1180
    //   1240: goto -> 936
    //   1243: ishl
    //   1244: goto -> 476
    //   1247: ior
    //   1248: goto -> 655
    //   1251: dup
    //   1252: goto -> 1008
    //   1255: ldc_w 1113379604
    //   1258: goto -> 386
    //   1261: iadd
    //   1262: goto -> 818
    //   1265: ior
    //   1266: goto -> 771
    //   1269: iand
    //   1270: goto -> 1417
    //   1273: i2c
    //   1274: goto -> 1434
    //   1277: swap
    //   1278: dup
    //   1279: invokevirtual length : ()I
    //   1282: swap
    //   1283: dup_x2
    //   1284: pop
    //   1285: goto -> 136
    //   1288: dup
    //   1289: goto -> 1446
    //   1292: ldc_w 1050532400
    //   1295: goto -> 1426
    //   1298: dup
    //   1299: goto -> 148
    //   1302: ldc_w 441930446
    //   1305: goto -> 88
    //   1308: ishl
    //   1309: goto -> 166
    //   1312: iadd
    //   1313: goto -> 52
    //   1316: sipush #204
    //   1319: goto -> 1322
    //   1322: iadd
    //   1323: goto -> 1371
    //   1326: ior
    //   1327: goto -> 490
    //   1330: aload_3
    //   1331: iconst_4
    //   1332: aaload
    //   1333: checkcast java/lang/Integer
    //   1336: invokevirtual intValue : ()I
    //   1339: istore #10
    //   1341: goto -> 671
    //   1344: ior
    //   1345: goto -> 606
    //   1348: iand
    //   1349: goto -> 1218
    //   1352: sipush #239
    //   1355: goto -> 1071
    //   1358: iand
    //   1359: goto -> 1277
    //   1362: goto -> 1277
    //   1365: ldc_w 65024
    //   1368: goto -> 1269
    //   1371: bipush #30
    //   1373: goto -> 59
    //   1376: isub
    //   1377: goto -> 777
    //   1380: bipush #68
    //   1382: goto -> 1223
    //   1385: ior
    //   1386: goto -> 851
    //   1389: iadd
    //   1390: goto -> 1024
    //   1393: iconst_1
    //   1394: goto -> 667
    //   1397: isub
    //   1398: goto -> 394
    //   1401: bipush #9
    //   1403: goto -> 1389
    //   1406: bipush #104
    //   1408: goto -> 424
    //   1411: ldc_w -2024500587
    //   1414: goto -> 227
    //   1417: bipush #9
    //   1419: goto -> 1173
    //   1422: ixor
    //   1423: goto -> 749
    //   1426: isub
    //   1427: goto -> 643
    //   1430: iconst_0
    //   1431: goto -> 1265
    //   1434: dup
    //   1435: dup2_x2
    //   1436: pop2
    //   1437: dup2_x2
    //   1438: dup2_x1
    //   1439: pop2
    //   1440: invokevirtual setCharAt : (IC)V
    //   1443: goto -> 203
    //   1446: ldc_w 65520
    //   1449: goto -> 616
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 954
    //   3: bipush #9
    //   5: ishr
    //   6: goto -> 271
    //   9: dup2
    //   10: if_icmpge -> 711
    //   13: goto -> 366
    //   16: isub
    //   17: goto -> 1153
    //   20: ldc_w -2067927668
    //   23: goto -> 362
    //   26: isub
    //   27: goto -> 996
    //   30: bipush #125
    //   32: goto -> 1161
    //   35: pop
    //   36: goto -> 1188
    //   39: iadd
    //   40: goto -> 61
    //   43: ldc_w 1689244465
    //   46: goto -> 755
    //   49: isub
    //   50: goto -> 505
    //   53: dup2
    //   54: goto -> 336
    //   57: iadd
    //   58: goto -> 851
    //   61: lookupswitch default -> 1035, 896643935 -> 1289, 1393759714 -> 638, 1672648295 -> 1071, 1974578770 -> 1243
    //   104: iadd
    //   105: goto -> 220
    //   108: ldc_w 1881939045
    //   111: goto -> 796
    //   114: ishr
    //   115: swap
    //   116: bipush #6
    //   118: goto -> 248
    //   121: aload_3
    //   122: iconst_0
    //   123: aaload
    //   124: checkcast java/lang/Integer
    //   127: invokevirtual intValue : ()I
    //   130: istore #4
    //   132: aload_3
    //   133: iconst_1
    //   134: aaload
    //   135: checkcast java/lang/String
    //   138: new java/lang/StringBuilder
    //   141: dup
    //   142: dup2_x1
    //   143: pop2
    //   144: invokespecial <init> : (Ljava/lang/String;)V
    //   147: ldc_w 875460844
    //   150: goto -> 285
    //   153: ldc_w 1546907159
    //   156: goto -> 792
    //   159: ldc_w 1006507910
    //   162: goto -> 347
    //   165: iadd
    //   166: goto -> 291
    //   169: ldc_w -1837072331
    //   172: iand
    //   173: goto -> 399
    //   176: ldc_w 15678343
    //   179: goto -> 57
    //   182: ixor
    //   183: goto -> 614
    //   186: iconst_4
    //   187: ixor
    //   188: goto -> 650
    //   191: ldc_w 2082838003
    //   194: goto -> 574
    //   197: ldc_w 731594719
    //   200: goto -> 590
    //   203: ldc_w 731594719
    //   206: goto -> 526
    //   209: swap
    //   210: dup
    //   211: invokevirtual length : ()I
    //   214: swap
    //   215: dup_x2
    //   216: pop
    //   217: goto -> 9
    //   220: swap
    //   221: aastore
    //   222: goto -> 264
    //   225: ldc_w -2015517975
    //   228: iushr
    //   229: goto -> 473
    //   232: sipush #238
    //   235: goto -> 256
    //   238: ldc_w 1064375784
    //   241: goto -> 39
    //   244: ior
    //   245: goto -> 1138
    //   248: ishl
    //   249: goto -> 244
    //   252: iadd
    //   253: goto -> 1336
    //   256: isub
    //   257: goto -> 808
    //   260: isub
    //   261: goto -> 30
    //   264: aload_2
    //   265: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   268: goto -> 1311
    //   271: swap
    //   272: bipush #7
    //   274: ishl
    //   275: goto -> 1201
    //   278: ldc_w -328163964
    //   281: imul
    //   282: goto -> 774
    //   285: ldc_w -43254875
    //   288: goto -> 906
    //   291: goto -> 696
    //   294: dup
    //   295: ldc_w 65024
    //   298: iand
    //   299: bipush #9
    //   301: ishr
    //   302: swap
    //   303: bipush #7
    //   305: ishl
    //   306: ior
    //   307: goto -> 1052
    //   310: ldc_w 65024
    //   313: iand
    //   314: goto -> 3
    //   317: ishl
    //   318: goto -> 971
    //   321: dup
    //   322: ldc_w 61440
    //   325: iand
    //   326: bipush #12
    //   328: ishr
    //   329: swap
    //   330: iconst_4
    //   331: ishl
    //   332: ior
    //   333: goto -> 413
    //   336: if_icmpge -> 877
    //   339: goto -> 35
    //   342: bipush #10
    //   344: goto -> 989
    //   347: isub
    //   348: goto -> 867
    //   351: ldc_w 1054708520
    //   354: goto -> 278
    //   357: iconst_2
    //   358: ixor
    //   359: goto -> 321
    //   362: isub
    //   363: goto -> 586
    //   366: pop
    //   367: goto -> 1205
    //   370: iadd
    //   371: goto -> 1144
    //   374: isub
    //   375: goto -> 108
    //   378: dup
    //   379: ldc_w 32768
    //   382: iand
    //   383: bipush #15
    //   385: ishr
    //   386: swap
    //   387: iconst_1
    //   388: ishl
    //   389: ior
    //   390: goto -> 759
    //   393: ldc_w 1128800274
    //   396: goto -> 1249
    //   399: iadd
    //   400: goto -> 635
    //   403: ldc_w -67139906
    //   406: goto -> 873
    //   409: pop
    //   410: goto -> 838
    //   413: dup
    //   414: ldc_w 32768
    //   417: iand
    //   418: bipush #15
    //   420: ishr
    //   421: swap
    //   422: iconst_1
    //   423: ishl
    //   424: ior
    //   425: goto -> 454
    //   428: swap
    //   429: bipush #7
    //   431: ishl
    //   432: ior
    //   433: goto -> 294
    //   436: ixor
    //   437: goto -> 1305
    //   440: ldc_w 1480391802
    //   443: goto -> 104
    //   446: i2c
    //   447: goto -> 1008
    //   450: ixor
    //   451: goto -> 548
    //   454: dup
    //   455: ldc_w 65535
    //   458: iand
    //   459: iconst_0
    //   460: ishr
    //   461: swap
    //   462: bipush #16
    //   464: ishl
    //   465: ior
    //   466: goto -> 1321
    //   469: ixor
    //   470: goto -> 602
    //   473: iconst_1
    //   474: ior
    //   475: goto -> 169
    //   478: pop
    //   479: goto -> 1182
    //   482: ldc_w 1113465385
    //   485: goto -> 812
    //   488: ldc_w 1071403201
    //   491: goto -> 252
    //   494: ior
    //   495: goto -> 393
    //   498: ldc_w 65024
    //   501: iand
    //   502: goto -> 666
    //   505: ldc_w 646407180
    //   508: goto -> 374
    //   511: dup
    //   512: ldc_w 61440
    //   515: iand
    //   516: bipush #12
    //   518: ishr
    //   519: swap
    //   520: iconst_4
    //   521: ishl
    //   522: ior
    //   523: goto -> 1020
    //   526: ixor
    //   527: goto -> 176
    //   530: dup2
    //   531: if_icmpge -> 1098
    //   534: goto -> 409
    //   537: ldc_w 491038076
    //   540: goto -> 1223
    //   543: ldc 64512
    //   545: goto -> 707
    //   548: ldc_w 1480391802
    //   551: goto -> 1094
    //   554: dup
    //   555: ldc_w 65520
    //   558: iand
    //   559: iconst_4
    //   560: ishr
    //   561: swap
    //   562: bipush #12
    //   564: ishl
    //   565: ior
    //   566: goto -> 933
    //   569: bipush #10
    //   571: goto -> 114
    //   574: ixor
    //   575: goto -> 238
    //   578: iload #11
    //   580: ifeq -> 913
    //   583: goto -> 1227
    //   586: iconst_0
    //   587: goto -> 598
    //   590: ixor
    //   591: goto -> 1046
    //   594: dup
    //   595: goto -> 624
    //   598: ior
    //   599: goto -> 948
    //   602: iconst_0
    //   603: goto -> 494
    //   606: ixor
    //   607: goto -> 159
    //   610: dup
    //   611: goto -> 1212
    //   614: ldc_w 1571097889
    //   617: goto -> 975
    //   620: ixor
    //   621: goto -> 537
    //   624: dup2_x2
    //   625: pop2
    //   626: dup2_x2
    //   627: dup2_x1
    //   628: pop2
    //   629: invokevirtual setCharAt : (IC)V
    //   632: goto -> 478
    //   635: goto -> 209
    //   638: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   641: goto -> 578
    //   644: nop
    //   645: nop
    //   646: nop
    //   647: nop
    //   648: nop
    //   649: athrow
    //   650: i2c
    //   651: goto -> 594
    //   654: ldc_w 242064290
    //   657: goto -> 182
    //   660: ldc_w 1689244465
    //   663: goto -> 606
    //   666: bipush #9
    //   668: ishr
    //   669: goto -> 428
    //   672: getstatic y.uhy : [Ljava/lang/invoke/MethodHandle;
    //   675: iload #10
    //   677: goto -> 203
    //   680: dup
    //   681: ldc_w 65472
    //   684: iand
    //   685: bipush #6
    //   687: ishr
    //   688: swap
    //   689: bipush #10
    //   691: ishl
    //   692: ior
    //   693: goto -> 446
    //   696: swap
    //   697: dup
    //   698: invokevirtual length : ()I
    //   701: swap
    //   702: dup_x2
    //   703: pop
    //   704: goto -> 53
    //   707: iand
    //   708: goto -> 569
    //   711: pop2
    //   712: invokevirtual toString : ()Ljava/lang/String;
    //   715: astore #5
    //   717: aload_3
    //   718: iconst_2
    //   719: aaload
    //   720: checkcast java/lang/String
    //   723: new java/lang/StringBuilder
    //   726: dup
    //   727: dup2_x1
    //   728: pop2
    //   729: invokespecial <init> : (Ljava/lang/String;)V
    //   732: ldc_w 258761350
    //   735: goto -> 403
    //   738: isub
    //   739: goto -> 923
    //   742: bipush #66
    //   744: goto -> 16
    //   747: dup
    //   748: goto -> 498
    //   751: ixor
    //   752: goto -> 660
    //   755: ixor
    //   756: goto -> 1195
    //   759: dup
    //   760: ldc_w 65532
    //   763: iand
    //   764: iconst_2
    //   765: ishr
    //   766: swap
    //   767: bipush #14
    //   769: ishl
    //   770: ior
    //   771: goto -> 1253
    //   774: ldc_w -1895864159
    //   777: ixor
    //   778: goto -> 1170
    //   781: swap
    //   782: dup
    //   783: invokevirtual length : ()I
    //   786: swap
    //   787: dup_x2
    //   788: pop
    //   789: goto -> 530
    //   792: iadd
    //   793: goto -> 488
    //   796: iadd
    //   797: goto -> 482
    //   800: ldc_w -1276346759
    //   803: swap
    //   804: ishl
    //   805: goto -> 1077
    //   808: i2c
    //   809: goto -> 610
    //   812: ixor
    //   813: goto -> 191
    //   816: iand
    //   817: goto -> 342
    //   820: goto -> 121
    //   823: iadd
    //   824: goto -> 654
    //   827: sipush #172
    //   830: iadd
    //   831: goto -> 511
    //   834: iadd
    //   835: goto -> 979
    //   838: dup2
    //   839: invokevirtual charAt : (I)C
    //   842: goto -> 827
    //   845: bipush #100
    //   847: iadd
    //   848: goto -> 378
    //   851: ldc_w 1723681675
    //   854: goto -> 823
    //   857: ldc_w 1325342491
    //   860: goto -> 49
    //   863: pop
    //   864: goto -> 1230
    //   867: ldc_w 793460950
    //   870: goto -> 450
    //   873: isub
    //   874: goto -> 1299
    //   877: pop2
    //   878: invokevirtual toString : ()Ljava/lang/String;
    //   881: ldc y
    //   883: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   886: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   889: invokevirtual returnType : ()Ljava/lang/Class;
    //   892: astore #7
    //   894: aload_0
    //   895: aload #6
    //   897: aload #5
    //   899: aload #7
    //   901: iload #4
    //   903: goto -> 1346
    //   906: ldc_w -1297242541
    //   909: iand
    //   910: goto -> 469
    //   913: dup
    //   914: getstatic y.uhy : [Ljava/lang/invoke/MethodHandle;
    //   917: swap
    //   918: iload #10
    //   920: goto -> 197
    //   923: ldc_w 793460950
    //   926: goto -> 1268
    //   929: pop
    //   930: goto -> 820
    //   933: dup
    //   934: ldc_w 65532
    //   937: iand
    //   938: iconst_2
    //   939: ishr
    //   940: swap
    //   941: bipush #14
    //   943: ishl
    //   944: ior
    //   945: goto -> 845
    //   948: ldc_w -2146916091
    //   951: goto -> 1342
    //   954: goto -> 1272
    //   957: iconst_2
    //   958: goto -> 1134
    //   961: sipush #157
    //   964: goto -> 26
    //   967: pop
    //   968: goto -> 351
    //   971: ior
    //   972: goto -> 957
    //   975: ixor
    //   976: goto -> 1084
    //   979: ldc_w 242064290
    //   982: goto -> 436
    //   985: dup
    //   986: goto -> 310
    //   989: ishr
    //   990: swap
    //   991: bipush #6
    //   993: goto -> 317
    //   996: bipush #123
    //   998: goto -> 1157
    //   1001: dup
    //   1002: ifnonnull -> 578
    //   1005: goto -> 929
    //   1008: dup
    //   1009: dup2_x2
    //   1010: pop2
    //   1011: dup2_x2
    //   1012: dup2_x1
    //   1013: pop2
    //   1014: invokevirtual setCharAt : (IC)V
    //   1017: goto -> 967
    //   1020: dup
    //   1021: ldc_w 49152
    //   1024: iand
    //   1025: bipush #14
    //   1027: ishr
    //   1028: swap
    //   1029: iconst_2
    //   1030: ishl
    //   1031: ior
    //   1032: goto -> 357
    //   1035: new java/lang/UnsupportedOperationException
    //   1038: dup
    //   1039: ldc_w 'Unsupported handle type!'
    //   1042: invokespecial <init> : (Ljava/lang/String;)V
    //   1045: athrow
    //   1046: ldc_w 15678343
    //   1049: goto -> 370
    //   1052: dup
    //   1053: ldc_w 65532
    //   1056: iand
    //   1057: iconst_2
    //   1058: ishr
    //   1059: swap
    //   1060: bipush #14
    //   1062: ishl
    //   1063: ior
    //   1064: goto -> 554
    //   1067: dup
    //   1068: goto -> 543
    //   1071: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1074: goto -> 578
    //   1077: ldc_w 536870912
    //   1080: ixor
    //   1081: goto -> 696
    //   1084: ldc_w 491038076
    //   1087: goto -> 751
    //   1090: ixor
    //   1091: goto -> 781
    //   1094: iadd
    //   1095: goto -> 1174
    //   1098: pop2
    //   1099: invokevirtual toString : ()Ljava/lang/String;
    //   1102: iconst_0
    //   1103: ldc y
    //   1105: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1108: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1111: astore #6
    //   1113: aload_3
    //   1114: iconst_3
    //   1115: aaload
    //   1116: checkcast java/lang/String
    //   1119: new java/lang/StringBuilder
    //   1122: dup
    //   1123: dup2_x1
    //   1124: pop2
    //   1125: invokespecial <init> : (Ljava/lang/String;)V
    //   1128: ldc_w -583760771
    //   1131: goto -> 800
    //   1134: iadd
    //   1135: goto -> 232
    //   1138: sipush #199
    //   1141: goto -> 260
    //   1144: ldc_w 1723681675
    //   1147: goto -> 834
    //   1150: goto -> 781
    //   1153: dup
    //   1154: goto -> 1165
    //   1157: iadd
    //   1158: goto -> 742
    //   1161: iadd
    //   1162: goto -> 961
    //   1165: ldc 64512
    //   1167: goto -> 816
    //   1170: iadd
    //   1171: goto -> 1150
    //   1174: aaload
    //   1175: goto -> 1001
    //   1178: ixor
    //   1179: goto -> 857
    //   1182: ldc_w -155220742
    //   1185: goto -> 225
    //   1188: dup2
    //   1189: invokevirtual charAt : (I)C
    //   1192: goto -> 985
    //   1195: ldc_w 1006507910
    //   1198: goto -> 738
    //   1201: ior
    //   1202: goto -> 1067
    //   1205: dup2
    //   1206: invokevirtual charAt : (I)C
    //   1209: goto -> 747
    //   1212: dup2_x2
    //   1213: pop2
    //   1214: dup2_x2
    //   1215: dup2_x1
    //   1216: pop2
    //   1217: invokevirtual setCharAt : (IC)V
    //   1220: goto -> 863
    //   1223: ixor
    //   1224: goto -> 43
    //   1227: goto -> 264
    //   1230: ldc_w -401456649
    //   1233: goto -> 20
    //   1236: sipush #178
    //   1239: iadd
    //   1240: goto -> 680
    //   1243: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1246: goto -> 578
    //   1249: iand
    //   1250: goto -> 209
    //   1253: dup
    //   1254: ldc_w 57344
    //   1257: iand
    //   1258: bipush #13
    //   1260: ishr
    //   1261: swap
    //   1262: iconst_3
    //   1263: ishl
    //   1264: ior
    //   1265: goto -> 186
    //   1268: ixor
    //   1269: goto -> 440
    //   1272: iconst_0
    //   1273: istore #11
    //   1275: aload_3
    //   1276: iconst_4
    //   1277: aaload
    //   1278: checkcast java/lang/Integer
    //   1281: invokevirtual intValue : ()I
    //   1284: istore #10
    //   1286: goto -> 672
    //   1289: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1292: goto -> 578
    //   1295: isub
    //   1296: goto -> 153
    //   1299: ldc_w 325901256
    //   1302: goto -> 1090
    //   1305: ldc_w 1571097889
    //   1308: goto -> 620
    //   1311: astore_0
    //   1312: new java/lang/invoke/MutableCallSite
    //   1315: dup
    //   1316: aload_0
    //   1317: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1320: areturn
    //   1321: dup
    //   1322: ldc_w 57344
    //   1325: iand
    //   1326: bipush #13
    //   1328: ishr
    //   1329: swap
    //   1330: iconst_3
    //   1331: ishl
    //   1332: ior
    //   1333: goto -> 1236
    //   1336: ldc_w 1222666446
    //   1339: goto -> 1178
    //   1342: iand
    //   1343: goto -> 165
    //   1346: ldc_w 39635513
    //   1349: goto -> 1295
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\y.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */