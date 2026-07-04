import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class ll extends qup {
  public zf tsk;
  
  public int yqz = 20;
  
  public int ti = 200;
  
  public int laq = 20;
  
  public int zp = 15;
  
  public int ixp = 4;
  
  public pw pg;
  
  public int[] zgv;
  
  public boolean ikn;
  
  public boolean nz;
  
  public double dc;
  
  public double jpk;
  
  public double qlj;
  
  public double gek;
  
  public int[] uik;
  
  public static final MethodHandle[] fvf = new MethodHandle[(1766086882 - 1766086882 | 0xEE) & 0xE10565FE];
  
  public ll(hd paramhd, zf paramzf) {
    // Byte code:
    //   0: goto -> 427
    //   3: aload_0
    //   4: aload_1
    //   5: putfield hc : Lhd;
    //   8: aload_0
    //   9: aload_2
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   20: astore #9
    //   22: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   27: checkcast java/lang/StringBuilder
    //   30: ldc 1455091213
    //   32: ldc -1227509951
    //   34: iadd
    //   35: iconst_0
    //   36: ior
    //   37: ldc -1033347056
    //   39: iand
    //   40: ldc '怈ꀍꀍ倍뀊뀏쀍怎倍퀈뀊'
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   47: checkcast java/lang/StringBuilder
    //   50: goto -> 352
    //   53: pop2
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   59: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   64: aload #9
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   76: invokespecial <init> : (Ljava/lang/String;)V
    //   79: aload_0
    //   80: bipush #20
    //   82: putfield yqz : I
    //   85: aload_0
    //   86: sipush #200
    //   89: putfield ti : I
    //   92: aload_0
    //   93: bipush #20
    //   95: putfield laq : I
    //   98: aload_0
    //   99: bipush #15
    //   101: putfield zp : I
    //   104: aload_0
    //   105: iconst_4
    //   106: putfield ixp : I
    //   109: aload_0
    //   110: iconst_0
    //   111: putfield ikn : Z
    //   114: aload_0
    //   115: iconst_0
    //   116: putfield nz : Z
    //   119: aload_0
    //   120: ldc2_w -1.0
    //   123: putfield gek : D
    //   126: aload_0
    //   127: aload_2
    //   128: putfield tsk : Lzf;
    //   131: aload_0
    //   132: aload_2
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   143: putfield pg : Lpw;
    //   146: aload_2
    //   147: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   152: astore_3
    //   153: aload_3
    //   154: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   159: aload_3
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   165: aload_3
    //   166: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   171: aconst_null
    //   172: <illegal opcode> JNT : (III[F)[F
    //   177: checkcast [F
    //   180: astore #4
    //   182: aload_0
    //   183: aload_2
    //   184: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   189: putfield dc : D
    //   192: aload_0
    //   193: aload #4
    //   195: iconst_1
    //   196: faload
    //   197: f2d
    //   198: putfield jpk : D
    //   201: aload_0
    //   202: aload #4
    //   204: iconst_2
    //   205: faload
    //   206: f2d
    //   207: putfield qlj : D
    //   210: bipush #50
    //   212: istore #5
    //   214: aload_0
    //   215: iload #5
    //   217: newarray int
    //   219: putfield zgv : [I
    //   222: iconst_0
    //   223: istore #6
    //   225: goto -> 292
    //   228: iload #6
    //   230: iload #5
    //   232: if_icmpge -> 277
    //   235: iload #6
    //   237: i2d
    //   238: iload #5
    //   240: i2d
    //   241: ddiv
    //   242: ldc2_w 360.0
    //   245: dmul
    //   246: dstore #7
    //   248: aload_0
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   254: iload #6
    //   256: dload #7
    //   258: dconst_1
    //   259: dconst_1
    //   260: <illegal opcode> JNT : (DDD)Lpw;
    //   265: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   270: iastore
    //   271: iinc #6, 1
    //   274: goto -> 292
    //   277: ldc 122228027
    //   279: dup
    //   280: ior
    //   281: ldc -450862820
    //   283: ior
    //   284: ldc -38373412
    //   286: iand
    //   287: istore #10
    //   289: goto -> 305
    //   292: ldc 940842120
    //   294: ldc 1280512202
    //   296: ishr
    //   297: ldc 1113177509
    //   299: ixor
    //   300: istore #10
    //   302: goto -> 305
    //   305: iload #10
    //   307: ldc 1642957501
    //   309: iadd
    //   310: ldc 594018579
    //   312: iadd
    //   313: ldc 343987803
    //   315: isub
    //   316: ldc 1826037022
    //   318: iadd
    //   319: ldc 1635269134
    //   321: isub
    //   322: ldc 1146650175
    //   324: ixor
    //   325: lookupswitch default -> 228, -86823144 -> 228, 621511582 -> 435
    //   352: swap
    //   353: ldc 134778929
    //   355: ldc 1170886628
    //   357: ior
    //   358: ldc 1305141243
    //   360: ixor
    //   361: dup2
    //   362: if_icmpge -> 53
    //   365: pop
    //   366: dup2
    //   367: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   372: dup
    //   373: ldc 61440
    //   375: iand
    //   376: bipush #12
    //   378: ishr
    //   379: swap
    //   380: iconst_4
    //   381: ishl
    //   382: ior
    //   383: sipush #145
    //   386: ixor
    //   387: bipush #45
    //   389: ixor
    //   390: sipush #229
    //   393: iadd
    //   394: sipush #220
    //   397: isub
    //   398: i2c
    //   399: dup
    //   400: dup2_x2
    //   401: pop2
    //   402: dup2_x2
    //   403: dup2_x1
    //   404: pop2
    //   405: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   410: pop
    //   411: ldc 52346022
    //   413: ldc -489944418
    //   415: imul
    //   416: iconst_1
    //   417: ior
    //   418: ldc_w -419430007
    //   421: iand
    //   422: iadd
    //   423: swap
    //   424: goto -> 352
    //   427: ldc_w -918545011
    //   430: istore #10
    //   432: goto -> 3
    //   435: return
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
    //   13: iconst_3
    //   14: imul
    //   15: iload_2
    //   16: iconst_2
    //   17: imul
    //   18: iadd
    //   19: istore_3
    //   20: iload_3
    //   21: bipush #40
    //   23: iadd
    //   24: istore #4
    //   26: sipush #275
    //   29: istore #5
    //   31: iload #4
    //   33: iload #5
    //   35: <illegal opcode> JNT : (II)I
    //   40: ireturn
  }
  
  public int hc() {
    return 370;
  }
  
  public void sz() {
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
    //   39: aload_0
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   45: aload_1
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   51: aload_0
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   57: aload_0
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   63: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   68: return
  }
  
  public void yeu() {
    // Byte code:
    //   0: goto -> 23
    //   3: ldc_w 1148005346
    //   6: ldc_w -337265228
    //   9: isub
    //   10: ldc_w -2041576526
    //   13: ior
    //   14: ldc_w -682082373
    //   17: iand
    //   18: istore #8
    //   20: goto -> 224
    //   23: ldc_w -1446730639
    //   26: istore #8
    //   28: goto -> 31
    //   31: aload_0
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   37: aload_0
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   43: dsub
    //   44: <illegal opcode> JNT : (D)D
    //   49: ldc2_w 0.01
    //   52: dcmpg
    //   53: ifge -> 193
    //   56: return
    //   57: iload_3
    //   58: iload_1
    //   59: if_icmpge -> 3
    //   62: iload_3
    //   63: i2d
    //   64: iload_1
    //   65: i2d
    //   66: ddiv
    //   67: dstore #4
    //   69: dconst_1
    //   70: iload_2
    //   71: i2d
    //   72: iload_1
    //   73: i2d
    //   74: ddiv
    //   75: dsub
    //   76: dstore #6
    //   78: aload_0
    //   79: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   84: iload_2
    //   85: iload_1
    //   86: imul
    //   87: iload_3
    //   88: iadd
    //   89: aload_0
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   95: dload #4
    //   97: dload #6
    //   99: <illegal opcode> JNT : (DDD)Lpw;
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   109: iastore
    //   110: iinc #3, 1
    //   113: goto -> 116
    //   116: ldc_w 1172641494
    //   119: dup
    //   120: iushr
    //   121: ldc_w 1914451630
    //   124: ixor
    //   125: istore #8
    //   127: goto -> 224
    //   130: iload_2
    //   131: iload_1
    //   132: if_icmpge -> 276
    //   135: iconst_0
    //   136: istore_3
    //   137: goto -> 116
    //   140: iload #8
    //   142: ldc_w 1130433083
    //   145: ixor
    //   146: ldc_w 48566286
    //   149: ixor
    //   150: ldc_w 1876666374
    //   153: isub
    //   154: ldc_w 780308064
    //   157: iadd
    //   158: ldc_w 879226409
    //   161: isub
    //   162: ldc_w 1045855475
    //   165: iadd
    //   166: lookupswitch default -> 130, -1037644627 -> 130, 1970648261 -> 192
    //   192: return
    //   193: aload_0
    //   194: aload_0
    //   195: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   200: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   205: bipush #50
    //   207: istore_1
    //   208: aload_0
    //   209: iload_1
    //   210: iload_1
    //   211: imul
    //   212: newarray int
    //   214: <illegal opcode> JNT : (Ljava/lang/Object;[I)V
    //   219: iconst_0
    //   220: istore_2
    //   221: goto -> 292
    //   224: iload #8
    //   226: ldc_w 1171559083
    //   229: ixor
    //   230: ldc_w 1592443568
    //   233: ixor
    //   234: ldc_w 2096623232
    //   237: isub
    //   238: ldc_w 1864409706
    //   241: iadd
    //   242: ldc_w 849824389
    //   245: isub
    //   246: ldc_w 593551747
    //   249: isub
    //   250: lookupswitch default -> 306, 88272772 -> 57, 1770981251 -> 306
    //   276: ldc_w -1108126888
    //   279: ldc_w -358417182
    //   282: ishl
    //   283: ldc_w 447310068
    //   286: ixor
    //   287: istore #8
    //   289: goto -> 140
    //   292: ldc_w 2102816276
    //   295: dup
    //   296: iadd
    //   297: ldc_w 1119457684
    //   300: ixor
    //   301: istore #8
    //   303: goto -> 140
    //   306: iinc #2, 1
    //   309: goto -> 292
  }
  
  public void pn(mv parammv, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, float paramFloat) {
    // Byte code:
    //   0: goto -> 1506
    //   3: swap
    //   4: ldc_w 1721844209
    //   7: ldc_w 1580862057
    //   10: ishl
    //   11: iconst_5
    //   12: ior
    //   13: ldc_w -1456994091
    //   16: iand
    //   17: dup2
    //   18: if_icmpge -> 1514
    //   21: pop
    //   22: dup2
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   28: dup
    //   29: ldc_w 49152
    //   32: iand
    //   33: bipush #14
    //   35: ishr
    //   36: swap
    //   37: iconst_2
    //   38: ishl
    //   39: ior
    //   40: dup
    //   41: ldc 61440
    //   43: iand
    //   44: bipush #12
    //   46: ishr
    //   47: swap
    //   48: iconst_4
    //   49: ishl
    //   50: ior
    //   51: dup
    //   52: ldc_w 65534
    //   55: iand
    //   56: iconst_1
    //   57: ishr
    //   58: swap
    //   59: bipush #15
    //   61: ishl
    //   62: ior
    //   63: bipush #62
    //   65: iadd
    //   66: dup
    //   67: ldc_w 65472
    //   70: iand
    //   71: bipush #6
    //   73: ishr
    //   74: swap
    //   75: bipush #10
    //   77: ishl
    //   78: ior
    //   79: i2c
    //   80: dup
    //   81: dup2_x2
    //   82: pop2
    //   83: dup2_x2
    //   84: dup2_x1
    //   85: pop2
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   91: pop
    //   92: ldc_w 1362839432
    //   95: ldc_w -92773537
    //   98: iushr
    //   99: iconst_1
    //   100: ixor
    //   101: iadd
    //   102: swap
    //   103: goto -> 1532
    //   106: pop2
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   117: dstore #32
    //   119: aload_1
    //   120: ldc_w 1925812256
    //   123: ldc_w -1614860585
    //   126: iand
    //   127: iconst_0
    //   128: ior
    //   129: ldc_w -1538065485
    //   132: iand
    //   133: ldc_w '꟭쏭쯭'
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   141: checkcast java/lang/StringBuilder
    //   144: goto -> 1171
    //   147: pop2
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   153: iload #10
    //   155: iload #15
    //   157: iconst_2
    //   158: idiv
    //   159: iadd
    //   160: i2d
    //   161: dload #18
    //   163: ldc2_w 2.0
    //   166: ddiv
    //   167: dsub
    //   168: iload #14
    //   170: iload #16
    //   172: iadd
    //   173: iconst_5
    //   174: iadd
    //   175: i2d
    //   176: aload #17
    //   178: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   183: pop2
    //   184: aload_0
    //   185: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   190: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   195: astore #20
    //   197: iload #10
    //   199: iload #15
    //   201: iadd
    //   202: bipush #15
    //   204: iadd
    //   205: istore #21
    //   207: aload_1
    //   208: bipush #50
    //   210: bipush #50
    //   212: bipush #55
    //   214: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   219: checkcast pw
    //   222: iload #21
    //   224: iconst_1
    //   225: isub
    //   226: i2d
    //   227: iload #14
    //   229: iconst_1
    //   230: isub
    //   231: i2d
    //   232: iload #21
    //   234: iload #15
    //   236: iadd
    //   237: iconst_1
    //   238: iadd
    //   239: i2d
    //   240: iload #14
    //   242: iload #16
    //   244: iadd
    //   245: iconst_1
    //   246: iadd
    //   247: i2d
    //   248: ldc2_w 4.0
    //   251: ldc2_w 4.0
    //   254: ldc2_w 4.0
    //   257: ldc2_w 4.0
    //   260: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   265: aload_1
    //   266: aload #20
    //   268: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   273: aload #20
    //   275: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   280: aload #20
    //   282: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   287: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   292: checkcast pw
    //   295: iload #21
    //   297: i2d
    //   298: iload #14
    //   300: i2d
    //   301: iload #21
    //   303: iload #15
    //   305: iadd
    //   306: i2d
    //   307: iload #14
    //   309: iload #16
    //   311: iadd
    //   312: i2d
    //   313: ldc2_w 3.0
    //   316: ldc2_w 3.0
    //   319: ldc2_w 3.0
    //   322: ldc2_w 3.0
    //   325: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   330: aload_1
    //   331: ldc_w 164792789
    //   334: ldc_w -167976577
    //   337: imul
    //   338: iconst_0
    //   339: ior
    //   340: ldc_w 100682308
    //   343: iand
    //   344: ldc_w '佼䔼㦼'
    //   347: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   352: checkcast java/lang/StringBuilder
    //   355: goto -> 1928
    //   358: swap
    //   359: ldc_w -534830476
    //   362: ldc_w -1437119055
    //   365: iadd
    //   366: ldc_w -1971949533
    //   369: ixor
    //   370: dup2
    //   371: if_icmpge -> 1640
    //   374: pop
    //   375: dup2
    //   376: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   381: bipush #44
    //   383: isub
    //   384: bipush #93
    //   386: ixor
    //   387: bipush #91
    //   389: isub
    //   390: dup
    //   391: ldc_w 49152
    //   394: iand
    //   395: bipush #14
    //   397: ishr
    //   398: swap
    //   399: iconst_2
    //   400: ishl
    //   401: ior
    //   402: sipush #240
    //   405: ixor
    //   406: i2c
    //   407: dup
    //   408: dup2_x2
    //   409: pop2
    //   410: dup2_x2
    //   411: dup2_x1
    //   412: pop2
    //   413: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   418: pop
    //   419: ldc_w 1941458559
    //   422: ldc_w 236724951
    //   425: imul
    //   426: iconst_0
    //   427: ior
    //   428: ldc_w -2130443245
    //   431: iand
    //   432: iadd
    //   433: swap
    //   434: goto -> 1383
    //   437: swap
    //   438: ldc_w 695251684
    //   441: ldc_w -804869673
    //   444: ldc_w -53819187
    //   447: isub
    //   448: ishr
    //   449: bipush #8
    //   451: ior
    //   452: ldc_w -621706616
    //   455: iand
    //   456: dup2
    //   457: if_icmpge -> 147
    //   460: pop
    //   461: dup2
    //   462: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   467: sipush #250
    //   470: isub
    //   471: dup
    //   472: ldc 61440
    //   474: iand
    //   475: bipush #12
    //   477: ishr
    //   478: swap
    //   479: iconst_4
    //   480: ishl
    //   481: ior
    //   482: bipush #18
    //   484: ixor
    //   485: sipush #247
    //   488: iadd
    //   489: bipush #99
    //   491: ixor
    //   492: i2c
    //   493: dup
    //   494: dup2_x2
    //   495: pop2
    //   496: dup2_x2
    //   497: dup2_x1
    //   498: pop2
    //   499: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   504: pop
    //   505: ldc_w -611271395
    //   508: dup
    //   509: iushr
    //   510: bipush #7
    //   512: ixor
    //   513: iadd
    //   514: swap
    //   515: goto -> 437
    //   518: pop2
    //   519: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   524: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   529: dstore #18
    //   531: aload_1
    //   532: ldc_w 1503018371
    //   535: dup
    //   536: ixor
    //   537: iconst_0
    //   538: ior
    //   539: ldc_w -860246983
    //   542: iand
    //   543: ldc_w '胬郪⃪ë⃪僪ꃫ냪'
    //   546: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   551: checkcast java/lang/StringBuilder
    //   554: goto -> 437
    //   557: iload #38
    //   559: ldc_w 1345096797
    //   562: isub
    //   563: ldc_w 2000604312
    //   566: isub
    //   567: ldc_w 250874103
    //   570: iadd
    //   571: ldc_w 698034003
    //   574: isub
    //   575: ldc_w 1759070212
    //   578: isub
    //   579: ldc_w 1665753161
    //   582: isub
    //   583: lookupswitch default -> 904, -72757922 -> 904, 1829448277 -> 608
    //   608: pop2
    //   609: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   614: iload #29
    //   616: iload #24
    //   618: iconst_2
    //   619: idiv
    //   620: iadd
    //   621: i2d
    //   622: dload #34
    //   624: ldc2_w 2.0
    //   627: ddiv
    //   628: dsub
    //   629: iload #26
    //   631: bipush #8
    //   633: iadd
    //   634: i2d
    //   635: aload #31
    //   637: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   642: pop2
    //   643: aload_1
    //   644: bipush #70
    //   646: bipush #50
    //   648: bipush #40
    //   650: sipush #255
    //   653: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   658: checkcast pw
    //   661: iload #30
    //   663: i2d
    //   664: iload #26
    //   666: i2d
    //   667: iload #30
    //   669: iload #24
    //   671: iadd
    //   672: i2d
    //   673: iload #26
    //   675: iload #27
    //   677: iadd
    //   678: i2d
    //   679: ldc2_w 5.0
    //   682: ldc2_w 5.0
    //   685: ldc2_w 5.0
    //   688: ldc2_w 5.0
    //   691: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   696: aload_1
    //   697: ldc_w 324426894
    //   700: ldc_w -480438
    //   703: iand
    //   704: ldc_w 324012042
    //   707: ixor
    //   708: ldc_w 'Ⴂ჈ფ჈ღ'
    //   711: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   716: checkcast java/lang/StringBuilder
    //   719: goto -> 1532
    //   722: ldc_w -744961525
    //   725: ldc_w 820518423
    //   728: iushr
    //   729: ldc_w 457197650
    //   732: ior
    //   733: ldc_w -1141047301
    //   736: iand
    //   737: istore #38
    //   739: goto -> 557
    //   742: pop2
    //   743: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   748: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   753: dstore #34
    //   755: aload_1
    //   756: ldc_w 525827243
    //   759: ldc_w -1704406670
    //   762: ior
    //   763: iconst_0
    //   764: ior
    //   765: ldc_w 536871424
    //   768: iand
    //   769: ldc_w 'ꏿ傀䤀厀劀嘀'
    //   772: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   777: checkcast java/lang/StringBuilder
    //   780: goto -> 1490
    //   783: iload #38
    //   785: ldc_w 1486567159
    //   788: isub
    //   789: ldc_w 1816634646
    //   792: ixor
    //   793: ldc_w 1959161280
    //   796: iadd
    //   797: ldc_w 47464655
    //   800: iadd
    //   801: ldc_w 227626577
    //   804: iadd
    //   805: ldc_w 1328670615
    //   808: ixor
    //   809: lookupswitch default -> 1553, -146662585 -> 358, 2067928584 -> 1553
    //   836: ldc_w 1570176169
    //   839: ldc_w -2018589147
    //   842: ior
    //   843: ldc_w 374062352
    //   846: ixor
    //   847: istore #38
    //   849: goto -> 852
    //   852: iload #38
    //   854: ldc_w 1586640046
    //   857: ixor
    //   858: ldc_w 1610543780
    //   861: isub
    //   862: ldc_w 1612016298
    //   865: iadd
    //   866: ldc_w 1408524415
    //   869: isub
    //   870: ldc_w 1230948610
    //   873: ixor
    //   874: ldc_w 281508520
    //   877: isub
    //   878: lookupswitch default -> 2017, -99627792 -> 2017, 635658201 -> 742
    //   904: pop2
    //   905: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   910: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   915: dstore #36
    //   917: aload_1
    //   918: ldc_w -1695984416
    //   921: ldc_w 390121154
    //   924: ior
    //   925: ldc_w -1612065054
    //   928: ixor
    //   929: ldc_w '敒敥敳敥整'
    //   932: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   937: checkcast java/lang/StringBuilder
    //   940: goto -> 1397
    //   943: pop2
    //   944: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   949: iload #30
    //   951: iload #24
    //   953: iconst_2
    //   954: idiv
    //   955: iadd
    //   956: i2d
    //   957: dload #36
    //   959: ldc2_w 2.0
    //   962: ddiv
    //   963: dsub
    //   964: iload #26
    //   966: bipush #8
    //   968: iadd
    //   969: i2d
    //   970: aload #31
    //   972: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   977: pop2
    //   978: return
    //   979: pop2
    //   980: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   985: iload #21
    //   987: iload #15
    //   989: iconst_2
    //   990: idiv
    //   991: iadd
    //   992: i2d
    //   993: dload #22
    //   995: ldc2_w 2.0
    //   998: ddiv
    //   999: dsub
    //   1000: iload #14
    //   1002: iload #16
    //   1004: iadd
    //   1005: iconst_5
    //   1006: iadd
    //   1007: i2d
    //   1008: aload #17
    //   1010: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   1015: pop2
    //   1016: bipush #70
    //   1018: istore #24
    //   1020: bipush #8
    //   1022: istore #25
    //   1024: aload_0
    //   1025: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1030: aload_0
    //   1031: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1036: iadd
    //   1037: bipush #45
    //   1039: isub
    //   1040: istore #26
    //   1042: bipush #30
    //   1044: istore #27
    //   1046: iload_2
    //   1047: iload #4
    //   1049: iadd
    //   1050: iload #24
    //   1052: isub
    //   1053: bipush #20
    //   1055: isub
    //   1056: istore #28
    //   1058: iload #28
    //   1060: iload #24
    //   1062: isub
    //   1063: iload #25
    //   1065: isub
    //   1066: istore #29
    //   1068: iload #29
    //   1070: iload #24
    //   1072: isub
    //   1073: iload #25
    //   1075: isub
    //   1076: istore #30
    //   1078: sipush #245
    //   1081: sipush #245
    //   1084: sipush #245
    //   1087: sipush #255
    //   1090: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1095: checkcast pw
    //   1098: astore #31
    //   1100: aload_1
    //   1101: sipush #255
    //   1104: iconst_1
    //   1105: <illegal opcode> JNT : (II)Lpw;
    //   1110: iload #28
    //   1112: i2d
    //   1113: iload #26
    //   1115: i2d
    //   1116: iload #28
    //   1118: iload #24
    //   1120: iadd
    //   1121: i2d
    //   1122: iload #26
    //   1124: iload #27
    //   1126: iadd
    //   1127: i2d
    //   1128: ldc2_w 5.0
    //   1131: ldc2_w 5.0
    //   1134: ldc2_w 5.0
    //   1137: ldc2_w 5.0
    //   1140: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   1145: aload_1
    //   1146: ldc_w -114605362
    //   1149: ldc_w 878324178
    //   1152: imul
    //   1153: ldc_w -1482962180
    //   1156: ixor
    //   1157: ldc_w '唜挜瘜朜'
    //   1160: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1165: checkcast java/lang/StringBuilder
    //   1168: goto -> 1282
    //   1171: ldc_w 2048177526
    //   1174: dup
    //   1175: iushr
    //   1176: ldc_w 463177728
    //   1179: ior
    //   1180: ldc_w 2145386165
    //   1183: iand
    //   1184: istore #38
    //   1186: goto -> 783
    //   1189: swap
    //   1190: ldc_w -359377136
    //   1193: ldc_w -1764645638
    //   1196: iand
    //   1197: ldc_w -2104490989
    //   1200: ixor
    //   1201: dup2
    //   1202: if_icmpge -> 979
    //   1205: pop
    //   1206: dup2
    //   1207: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1212: dup
    //   1213: iconst_0
    //   1214: iand
    //   1215: bipush #16
    //   1217: ishr
    //   1218: swap
    //   1219: iconst_0
    //   1220: ishl
    //   1221: ior
    //   1222: dup
    //   1223: ldc_w 64512
    //   1226: iand
    //   1227: bipush #10
    //   1229: ishr
    //   1230: swap
    //   1231: bipush #6
    //   1233: ishl
    //   1234: ior
    //   1235: dup
    //   1236: ldc_w 57344
    //   1239: iand
    //   1240: bipush #13
    //   1242: ishr
    //   1243: swap
    //   1244: iconst_3
    //   1245: ishl
    //   1246: ior
    //   1247: sipush #176
    //   1250: iadd
    //   1251: iconst_4
    //   1252: isub
    //   1253: i2c
    //   1254: dup
    //   1255: dup2_x2
    //   1256: pop2
    //   1257: dup2_x2
    //   1258: dup2_x1
    //   1259: pop2
    //   1260: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1265: pop
    //   1266: ldc_w -715642139
    //   1269: ldc_w 1041091036
    //   1272: iadd
    //   1273: ldc_w 325448896
    //   1276: ixor
    //   1277: iadd
    //   1278: swap
    //   1279: goto -> 1189
    //   1282: swap
    //   1283: ldc_w -1699171183
    //   1286: ldc_w 1362558790
    //   1289: iand
    //   1290: iconst_4
    //   1291: ior
    //   1292: ldc_w 713704389
    //   1295: iand
    //   1296: dup2
    //   1297: if_icmpge -> 106
    //   1300: pop
    //   1301: dup2
    //   1302: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1307: dup
    //   1308: ldc_w 64512
    //   1311: iand
    //   1312: bipush #10
    //   1314: ishr
    //   1315: swap
    //   1316: bipush #6
    //   1318: ishl
    //   1319: ior
    //   1320: dup
    //   1321: ldc_w 65408
    //   1324: iand
    //   1325: bipush #7
    //   1327: ishr
    //   1328: swap
    //   1329: bipush #9
    //   1331: ishl
    //   1332: ior
    //   1333: sipush #184
    //   1336: ixor
    //   1337: sipush #182
    //   1340: isub
    //   1341: dup
    //   1342: ldc_w 65408
    //   1345: iand
    //   1346: bipush #7
    //   1348: ishr
    //   1349: swap
    //   1350: bipush #9
    //   1352: ishl
    //   1353: ior
    //   1354: i2c
    //   1355: dup
    //   1356: dup2_x2
    //   1357: pop2
    //   1358: dup2_x2
    //   1359: dup2_x1
    //   1360: pop2
    //   1361: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1366: pop
    //   1367: ldc_w 1249877480
    //   1370: ldc_w 777786198
    //   1373: iand
    //   1374: ldc_w 173805889
    //   1377: ixor
    //   1378: iadd
    //   1379: swap
    //   1380: goto -> 1282
    //   1383: ldc_w -46541173
    //   1386: dup
    //   1387: ixor
    //   1388: ldc_w -1214541347
    //   1391: ixor
    //   1392: istore #38
    //   1394: goto -> 783
    //   1397: swap
    //   1398: ldc_w 1981428288
    //   1401: ldc_w 2134919225
    //   1404: iadd
    //   1405: iconst_5
    //   1406: ior
    //   1407: ldc_w 134251655
    //   1410: iand
    //   1411: dup2
    //   1412: if_icmpge -> 943
    //   1415: pop
    //   1416: dup2
    //   1417: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1422: dup
    //   1423: ldc_w 65472
    //   1426: iand
    //   1427: bipush #6
    //   1429: ishr
    //   1430: swap
    //   1431: bipush #10
    //   1433: ishl
    //   1434: ior
    //   1435: sipush #189
    //   1438: isub
    //   1439: sipush #133
    //   1442: isub
    //   1443: bipush #82
    //   1445: isub
    //   1446: dup
    //   1447: ldc_w 64512
    //   1450: iand
    //   1451: bipush #10
    //   1453: ishr
    //   1454: swap
    //   1455: bipush #6
    //   1457: ishl
    //   1458: ior
    //   1459: i2c
    //   1460: dup
    //   1461: dup2_x2
    //   1462: pop2
    //   1463: dup2_x2
    //   1464: dup2_x1
    //   1465: pop2
    //   1466: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1471: pop
    //   1472: ldc_w 621880769
    //   1475: ldc_w 1602310806
    //   1478: ior
    //   1479: iconst_0
    //   1480: ior
    //   1481: ldc_w 819241
    //   1484: iand
    //   1485: iadd
    //   1486: swap
    //   1487: goto -> 1397
    //   1490: ldc_w -1480468813
    //   1493: ldc_w 1013093892
    //   1496: iushr
    //   1497: ldc_w 1085182551
    //   1500: ixor
    //   1501: istore #38
    //   1503: goto -> 1740
    //   1506: ldc_w -910580188
    //   1509: istore #38
    //   1511: goto -> 2127
    //   1514: ldc_w -1272179459
    //   1517: dup
    //   1518: ldc_w -478201678
    //   1521: ishl
    //   1522: ior
    //   1523: ldc_w 1579350017
    //   1526: ixor
    //   1527: istore #38
    //   1529: goto -> 557
    //   1532: ldc_w 915786337
    //   1535: ldc_w 1630721843
    //   1538: swap
    //   1539: iushr
    //   1540: ldc_w -1958075355
    //   1543: ior
    //   1544: ldc_w -604066179
    //   1547: iand
    //   1548: istore #38
    //   1550: goto -> 1740
    //   1553: swap
    //   1554: ldc_w 84126738
    //   1557: ldc_w 1156878285
    //   1560: iadd
    //   1561: ldc_w 1241005019
    //   1564: ixor
    //   1565: dup2
    //   1566: if_icmpge -> 836
    //   1569: pop
    //   1570: dup2
    //   1571: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1576: bipush #91
    //   1578: iadd
    //   1579: dup
    //   1580: ldc_w 65532
    //   1583: iand
    //   1584: iconst_2
    //   1585: ishr
    //   1586: swap
    //   1587: bipush #14
    //   1589: ishl
    //   1590: ior
    //   1591: bipush #57
    //   1593: iadd
    //   1594: sipush #203
    //   1597: isub
    //   1598: dup
    //   1599: ldc_w 65408
    //   1602: iand
    //   1603: bipush #7
    //   1605: ishr
    //   1606: swap
    //   1607: bipush #9
    //   1609: ishl
    //   1610: ior
    //   1611: i2c
    //   1612: dup
    //   1613: dup2_x2
    //   1614: pop2
    //   1615: dup2_x2
    //   1616: dup2_x1
    //   1617: pop2
    //   1618: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1623: pop
    //   1624: ldc_w 1638736871
    //   1627: ldc_w -1563992426
    //   1630: ior
    //   1631: ldc_w -470843402
    //   1634: ixor
    //   1635: iadd
    //   1636: swap
    //   1637: goto -> 1171
    //   1640: ldc_w 378007633
    //   1643: ldc_w -1801434034
    //   1646: iushr
    //   1647: ldc_w -1924936366
    //   1650: ior
    //   1651: ldc_w -1923354638
    //   1654: iand
    //   1655: istore #38
    //   1657: goto -> 852
    //   1660: swap
    //   1661: ldc_w 1114785197
    //   1664: dup
    //   1665: ishr
    //   1666: ldc_w 136090
    //   1669: ixor
    //   1670: dup2
    //   1671: if_icmpge -> 518
    //   1674: pop
    //   1675: dup2
    //   1676: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1681: sipush #244
    //   1684: ixor
    //   1685: bipush #87
    //   1687: iadd
    //   1688: bipush #42
    //   1690: ixor
    //   1691: bipush #65
    //   1693: iadd
    //   1694: dup
    //   1695: ldc_w 65408
    //   1698: iand
    //   1699: bipush #7
    //   1701: ishr
    //   1702: swap
    //   1703: bipush #9
    //   1705: ishl
    //   1706: ior
    //   1707: i2c
    //   1708: dup
    //   1709: dup2_x2
    //   1710: pop2
    //   1711: dup2_x2
    //   1712: dup2_x1
    //   1713: pop2
    //   1714: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1719: pop
    //   1720: ldc_w -1048883390
    //   1723: ldc_w -1129952364
    //   1726: ldc_w 205493121
    //   1729: ior
    //   1730: ishr
    //   1731: sipush #-502
    //   1734: ixor
    //   1735: iadd
    //   1736: swap
    //   1737: goto -> 1660
    //   1740: iload #38
    //   1742: ldc_w 67861355
    //   1745: isub
    //   1746: ldc_w 910957597
    //   1749: isub
    //   1750: ldc_w 290688759
    //   1753: isub
    //   1754: ldc_w 320263443
    //   1757: isub
    //   1758: ldc_w 858876779
    //   1761: ixor
    //   1762: ldc_w 803918121
    //   1765: ixor
    //   1766: lookupswitch default -> 3, -255120920 -> 1829, 566462697 -> 3
    //   1792: pop2
    //   1793: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1798: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   1803: dstore #22
    //   1805: aload_1
    //   1806: ldc_w -1998351265
    //   1809: dup
    //   1810: imul
    //   1811: ldc_w 1719139137
    //   1814: ixor
    //   1815: ldc_w '텿?'
    //   1818: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1823: checkcast java/lang/StringBuilder
    //   1826: goto -> 1189
    //   1829: swap
    //   1830: ldc_w 1838182843
    //   1833: ldc_w 2130981642
    //   1836: isub
    //   1837: bipush #6
    //   1839: ior
    //   1840: ldc_w 17006598
    //   1843: iand
    //   1844: dup2
    //   1845: if_icmpge -> 722
    //   1848: pop
    //   1849: dup2
    //   1850: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1855: dup
    //   1856: ldc_w 57344
    //   1859: iand
    //   1860: bipush #13
    //   1862: ishr
    //   1863: swap
    //   1864: iconst_3
    //   1865: ishl
    //   1866: ior
    //   1867: dup
    //   1868: ldc_w 65472
    //   1871: iand
    //   1872: bipush #6
    //   1874: ishr
    //   1875: swap
    //   1876: bipush #10
    //   1878: ishl
    //   1879: ior
    //   1880: dup
    //   1881: ldc_w 65520
    //   1884: iand
    //   1885: iconst_4
    //   1886: ishr
    //   1887: swap
    //   1888: bipush #12
    //   1890: ishl
    //   1891: ior
    //   1892: sipush #178
    //   1895: ixor
    //   1896: bipush #78
    //   1898: iadd
    //   1899: i2c
    //   1900: dup
    //   1901: dup2_x2
    //   1902: pop2
    //   1903: dup2_x2
    //   1904: dup2_x1
    //   1905: pop2
    //   1906: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1911: pop
    //   1912: ldc_w 695461870
    //   1915: ldc_w -811584130
    //   1918: imul
    //   1919: ldc_w -858755803
    //   1922: ixor
    //   1923: iadd
    //   1924: swap
    //   1925: goto -> 1490
    //   1928: swap
    //   1929: ldc_w -1548529000
    //   1932: ldc_w 585952192
    //   1935: isub
    //   1936: ldc_w -2134481189
    //   1939: ixor
    //   1940: dup2
    //   1941: if_icmpge -> 1792
    //   1944: pop
    //   1945: dup2
    //   1946: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1951: dup
    //   1952: ldc_w 65024
    //   1955: iand
    //   1956: bipush #9
    //   1958: ishr
    //   1959: swap
    //   1960: bipush #7
    //   1962: ishl
    //   1963: ior
    //   1964: sipush #188
    //   1967: ixor
    //   1968: sipush #228
    //   1971: iadd
    //   1972: sipush #138
    //   1975: iadd
    //   1976: dup
    //   1977: ldc_w 57344
    //   1980: iand
    //   1981: bipush #13
    //   1983: ishr
    //   1984: swap
    //   1985: iconst_3
    //   1986: ishl
    //   1987: ior
    //   1988: i2c
    //   1989: dup
    //   1990: dup2_x2
    //   1991: pop2
    //   1992: dup2_x2
    //   1993: dup2_x1
    //   1994: pop2
    //   1995: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2000: pop
    //   2001: ldc_w -1638938987
    //   2004: ldc_w 1117794567
    //   2007: isub
    //   2008: ldc_w 1538233743
    //   2011: ixor
    //   2012: iadd
    //   2013: swap
    //   2014: goto -> 1928
    //   2017: pop2
    //   2018: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2023: iload #28
    //   2025: iload #24
    //   2027: iconst_2
    //   2028: idiv
    //   2029: iadd
    //   2030: i2d
    //   2031: dload #32
    //   2033: ldc2_w 2.0
    //   2036: ddiv
    //   2037: dsub
    //   2038: iload #26
    //   2040: bipush #8
    //   2042: iadd
    //   2043: i2d
    //   2044: aload #31
    //   2046: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   2051: pop2
    //   2052: aload_1
    //   2053: bipush #60
    //   2055: bipush #60
    //   2057: bipush #65
    //   2059: sipush #255
    //   2062: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2067: checkcast pw
    //   2070: iload #29
    //   2072: i2d
    //   2073: iload #26
    //   2075: i2d
    //   2076: iload #29
    //   2078: iload #24
    //   2080: iadd
    //   2081: i2d
    //   2082: iload #26
    //   2084: iload #27
    //   2086: iadd
    //   2087: i2d
    //   2088: ldc2_w 5.0
    //   2091: ldc2_w 5.0
    //   2094: ldc2_w 5.0
    //   2097: ldc2_w 5.0
    //   2100: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   2105: aload_1
    //   2106: ldc_w 1191307068
    //   2109: dup
    //   2110: ishr
    //   2111: iconst_4
    //   2112: ixor
    //   2113: ldc_w '섆䁎脋쁎䄉ċ'
    //   2116: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2121: checkcast java/lang/StringBuilder
    //   2124: goto -> 1383
    //   2127: iload_3
    //   2128: bipush #14
    //   2130: iadd
    //   2131: istore #9
    //   2133: iload_2
    //   2134: bipush #20
    //   2136: iadd
    //   2137: istore #10
    //   2139: iload #9
    //   2141: istore #11
    //   2143: aload_0
    //   2144: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   2149: aload_0
    //   2150: aload_1
    //   2151: iload #10
    //   2153: iload #11
    //   2155: sipush #200
    //   2158: sipush #200
    //   2161: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   2166: iload #10
    //   2168: sipush #200
    //   2171: iadd
    //   2172: bipush #15
    //   2174: iadd
    //   2175: istore #12
    //   2177: iload #11
    //   2179: istore #13
    //   2181: aload_0
    //   2182: aload_1
    //   2183: iload #12
    //   2185: iload #13
    //   2187: bipush #20
    //   2189: sipush #200
    //   2192: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   2197: iload #11
    //   2199: sipush #200
    //   2202: iadd
    //   2203: bipush #15
    //   2205: iadd
    //   2206: istore #14
    //   2208: iload #4
    //   2210: bipush #40
    //   2212: isub
    //   2213: bipush #15
    //   2215: isub
    //   2216: iconst_2
    //   2217: idiv
    //   2218: istore #15
    //   2220: bipush #30
    //   2222: istore #16
    //   2224: aload_1
    //   2225: bipush #50
    //   2227: bipush #50
    //   2229: bipush #55
    //   2231: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   2236: checkcast pw
    //   2239: iload #10
    //   2241: iconst_1
    //   2242: isub
    //   2243: i2d
    //   2244: iload #14
    //   2246: iconst_1
    //   2247: isub
    //   2248: i2d
    //   2249: iload #10
    //   2251: iload #15
    //   2253: iadd
    //   2254: iconst_1
    //   2255: iadd
    //   2256: i2d
    //   2257: iload #14
    //   2259: iload #16
    //   2261: iadd
    //   2262: iconst_1
    //   2263: iadd
    //   2264: i2d
    //   2265: ldc2_w 4.0
    //   2268: ldc2_w 4.0
    //   2271: ldc2_w 4.0
    //   2274: ldc2_w 4.0
    //   2277: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   2282: aload_1
    //   2283: aload_0
    //   2284: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   2289: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2294: aload_0
    //   2295: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   2300: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2305: aload_0
    //   2306: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   2311: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2316: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   2321: checkcast pw
    //   2324: iload #10
    //   2326: i2d
    //   2327: iload #14
    //   2329: i2d
    //   2330: iload #10
    //   2332: iload #15
    //   2334: iadd
    //   2335: i2d
    //   2336: iload #14
    //   2338: iload #16
    //   2340: iadd
    //   2341: i2d
    //   2342: ldc2_w 3.0
    //   2345: ldc2_w 3.0
    //   2348: ldc2_w 3.0
    //   2351: ldc2_w 3.0
    //   2354: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   2359: sipush #150
    //   2362: sipush #150
    //   2365: sipush #150
    //   2368: sipush #255
    //   2371: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2376: checkcast pw
    //   2379: astore #17
    //   2381: aload_1
    //   2382: ldc_w -624213168
    //   2385: dup
    //   2386: ishl
    //   2387: iconst_0
    //   2388: ior
    //   2389: ldc_w -1809533334
    //   2392: iand
    //   2393: ldc_w '♊㣊㍊㉊㍊㛊⽊㗊'
    //   2396: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2401: checkcast java/lang/StringBuilder
    //   2404: goto -> 1660
  }
  
  public void nl(mv parammv, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: goto -> 436
    //   3: aload_1
    //   4: bipush #50
    //   6: bipush #50
    //   8: bipush #55
    //   10: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   15: checkcast pw
    //   18: iload_2
    //   19: iconst_1
    //   20: isub
    //   21: i2d
    //   22: iload_3
    //   23: iconst_1
    //   24: isub
    //   25: i2d
    //   26: iload_2
    //   27: iload #4
    //   29: iadd
    //   30: iconst_1
    //   31: iadd
    //   32: i2d
    //   33: iload_3
    //   34: iload #5
    //   36: iadd
    //   37: iconst_1
    //   38: iadd
    //   39: i2d
    //   40: ldc2_w 2.0
    //   43: ldc2_w 2.0
    //   46: ldc2_w 2.0
    //   49: ldc2_w 2.0
    //   52: dconst_1
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDDD)V
    //   58: iload_2
    //   59: aload_0
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   65: iload #4
    //   67: i2d
    //   68: dmul
    //   69: d2i
    //   70: iadd
    //   71: istore #7
    //   73: iload_3
    //   74: dconst_1
    //   75: aload_0
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   81: dsub
    //   82: iload #5
    //   84: i2d
    //   85: dmul
    //   86: d2i
    //   87: iadd
    //   88: istore #8
    //   90: aload_1
    //   91: iconst_0
    //   92: iconst_0
    //   93: iconst_0
    //   94: sipush #200
    //   97: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   102: checkcast pw
    //   105: iload #7
    //   107: i2d
    //   108: iload #8
    //   110: i2d
    //   111: ldc2_w 6.0
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDD)V
    //   119: aload_1
    //   120: sipush #255
    //   123: sipush #255
    //   126: sipush #255
    //   129: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   134: checkcast pw
    //   137: iload #7
    //   139: i2d
    //   140: iload #8
    //   142: i2d
    //   143: ldc2_w 5.0
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDD)V
    //   151: aload_0
    //   152: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   157: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   162: astore #9
    //   164: aload_1
    //   165: aload #9
    //   167: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   172: aload #9
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   179: aload #9
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   186: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   191: checkcast pw
    //   194: iload #7
    //   196: i2d
    //   197: iload #8
    //   199: i2d
    //   200: ldc2_w 4.0
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDD)V
    //   208: return
    //   209: iload #4
    //   211: iconst_4
    //   212: idiv
    //   213: istore #6
    //   215: iconst_0
    //   216: istore #7
    //   218: goto -> 483
    //   221: ldc_w -68585990
    //   224: ldc_w 899956958
    //   227: isub
    //   228: ldc_w -323482030
    //   231: ior
    //   232: ldc_w -50835881
    //   235: iand
    //   236: istore #11
    //   238: goto -> 311
    //   241: iload #8
    //   243: iload #6
    //   245: if_icmpge -> 444
    //   248: aload_0
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   254: iload #7
    //   256: iload #6
    //   258: imul
    //   259: iload #8
    //   261: iadd
    //   262: iaload
    //   263: istore #9
    //   265: iload #9
    //   267: <illegal opcode> JNT : (I)Ljava/lang/Object;
    //   272: checkcast pw
    //   275: astore #10
    //   277: aload_1
    //   278: iload_2
    //   279: iload #8
    //   281: iconst_4
    //   282: imul
    //   283: iadd
    //   284: i2d
    //   285: iload_3
    //   286: iload #7
    //   288: iconst_4
    //   289: imul
    //   290: iadd
    //   291: i2d
    //   292: ldc2_w 4.0
    //   295: ldc2_w 4.0
    //   298: aload #10
    //   300: <illegal opcode> JNT : (Ljava/lang/Object;DDDDLjava/lang/Object;)V
    //   305: iinc #8, 1
    //   308: goto -> 364
    //   311: iload #11
    //   313: ldc_w 633472097
    //   316: isub
    //   317: ldc_w 1469021723
    //   320: iadd
    //   321: ldc_w 1475425511
    //   324: ixor
    //   325: ldc_w 1147662138
    //   328: ixor
    //   329: ldc_w 1205951035
    //   332: isub
    //   333: ldc_w 611098347
    //   336: iadd
    //   337: lookupswitch default -> 3, -371287939 -> 3, 685741351 -> 470
    //   364: ldc_w -1254228007
    //   367: ldc_w 1197102975
    //   370: iushr
    //   371: ldc_w 1709268574
    //   374: ior
    //   375: ldc_w 1844142078
    //   378: iand
    //   379: istore #11
    //   381: goto -> 384
    //   384: iload #11
    //   386: ldc_w 131428948
    //   389: ixor
    //   390: ldc_w 1977137421
    //   393: isub
    //   394: ldc_w 1424629259
    //   397: ixor
    //   398: ldc_w 1311036249
    //   401: iadd
    //   402: ldc_w 1519018611
    //   405: isub
    //   406: ldc_w 757950625
    //   409: ixor
    //   410: lookupswitch default -> 241, -2123975299 -> 241, -299046381 -> 464
    //   436: ldc_w -380013470
    //   439: istore #11
    //   441: goto -> 209
    //   444: ldc_w 1497750555
    //   447: ldc_w -3703311
    //   450: isub
    //   451: ldc_w 379628160
    //   454: ior
    //   455: ldc_w 380681168
    //   458: iand
    //   459: istore #11
    //   461: goto -> 384
    //   464: iinc #7, 1
    //   467: goto -> 483
    //   470: iload #7
    //   472: iload #6
    //   474: if_icmpge -> 221
    //   477: iconst_0
    //   478: istore #8
    //   480: goto -> 364
    //   483: ldc_w 164326295
    //   486: ldc_w 534958720
    //   489: imul
    //   490: ldc_w 770707568
    //   493: ior
    //   494: ldc_w 1039487984
    //   497: iand
    //   498: istore #11
    //   500: goto -> 311
  }
  
  public void avv(mv parammv, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: goto -> 3
    //   3: ldc_w -808510454
    //   6: istore #10
    //   8: goto -> 315
    //   11: iload #10
    //   13: ldc_w 1408194267
    //   16: isub
    //   17: ldc_w 2024162725
    //   20: ixor
    //   21: ldc_w 29520140
    //   24: isub
    //   25: ldc_w 63938400
    //   28: ixor
    //   29: ldc_w 1478711117
    //   32: isub
    //   33: ldc_w 608139803
    //   36: ixor
    //   37: lookupswitch default -> 240, -750674527 -> 64, 91650711 -> 240
    //   64: aload_1
    //   65: bipush #50
    //   67: bipush #50
    //   69: bipush #55
    //   71: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   76: checkcast pw
    //   79: iload_2
    //   80: iconst_1
    //   81: isub
    //   82: i2d
    //   83: iload_3
    //   84: iconst_1
    //   85: isub
    //   86: i2d
    //   87: iload_2
    //   88: iload #4
    //   90: iadd
    //   91: iconst_1
    //   92: iadd
    //   93: i2d
    //   94: iload_3
    //   95: iload #5
    //   97: iadd
    //   98: iconst_1
    //   99: iadd
    //   100: i2d
    //   101: ldc2_w 2.0
    //   104: ldc2_w 2.0
    //   107: ldc2_w 2.0
    //   110: ldc2_w 2.0
    //   113: dconst_1
    //   114: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDDD)V
    //   119: iload_3
    //   120: aload_0
    //   121: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   126: ldc2_w 360.0
    //   129: ddiv
    //   130: iload #5
    //   132: i2d
    //   133: dmul
    //   134: d2i
    //   135: iadd
    //   136: istore #7
    //   138: aload_1
    //   139: iconst_0
    //   140: iconst_0
    //   141: iconst_0
    //   142: sipush #180
    //   145: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   150: checkcast pw
    //   153: iload_2
    //   154: iconst_2
    //   155: isub
    //   156: i2d
    //   157: iload #7
    //   159: iconst_2
    //   160: isub
    //   161: i2d
    //   162: iload_2
    //   163: iload #4
    //   165: iadd
    //   166: iconst_2
    //   167: iadd
    //   168: i2d
    //   169: iload #7
    //   171: iconst_2
    //   172: iadd
    //   173: i2d
    //   174: ldc2_w 2.0
    //   177: ldc2_w 2.0
    //   180: ldc2_w 2.0
    //   183: ldc2_w 2.0
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   191: aload_1
    //   192: sipush #255
    //   195: sipush #255
    //   198: sipush #255
    //   201: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   206: checkcast pw
    //   209: iload_2
    //   210: iconst_1
    //   211: isub
    //   212: i2d
    //   213: iload #7
    //   215: iconst_1
    //   216: isub
    //   217: i2d
    //   218: iload_2
    //   219: iload #4
    //   221: iadd
    //   222: iconst_1
    //   223: iadd
    //   224: i2d
    //   225: iload #7
    //   227: iconst_1
    //   228: iadd
    //   229: i2d
    //   230: dconst_1
    //   231: dconst_1
    //   232: dconst_1
    //   233: dconst_1
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   239: return
    //   240: iload #7
    //   242: iload #6
    //   244: if_icmpge -> 327
    //   247: aload_0
    //   248: <illegal opcode> JNT : (Ljava/lang/Object;)[I
    //   253: iload #7
    //   255: iaload
    //   256: istore #8
    //   258: iload #8
    //   260: <illegal opcode> JNT : (I)Ljava/lang/Object;
    //   265: checkcast pw
    //   268: astore #9
    //   270: aload_1
    //   271: iload_2
    //   272: i2d
    //   273: iload_3
    //   274: iload #7
    //   276: iconst_4
    //   277: imul
    //   278: iadd
    //   279: i2d
    //   280: iload #4
    //   282: i2d
    //   283: ldc2_w 4.0
    //   286: aload #9
    //   288: <illegal opcode> JNT : (Ljava/lang/Object;DDDDLjava/lang/Object;)V
    //   293: iinc #7, 1
    //   296: goto -> 299
    //   299: ldc_w -233704294
    //   302: ldc_w -141540047
    //   305: ixor
    //   306: ldc_w 1563320976
    //   309: ixor
    //   310: istore #10
    //   312: goto -> 11
    //   315: iload #5
    //   317: iconst_4
    //   318: idiv
    //   319: istore #6
    //   321: iconst_0
    //   322: istore #7
    //   324: goto -> 299
    //   327: ldc_w -1955399676
    //   330: ldc_w -1952480396
    //   333: ldc_w 521479380
    //   336: ixor
    //   337: iadd
    //   338: ldc_w -1787284459
    //   341: ixor
    //   342: istore #10
    //   344: goto -> 11
  }
  
  public boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 653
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
    //   30: aload_0
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   36: istore #5
    //   38: aload_0
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   44: istore #6
    //   46: aload_0
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   52: bipush #45
    //   54: iadd
    //   55: istore #7
    //   57: aload_0
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   63: bipush #20
    //   65: iadd
    //   66: istore #8
    //   68: iload #7
    //   70: istore #9
    //   72: aload_0
    //   73: iload_3
    //   74: i2d
    //   75: iload #4
    //   77: i2d
    //   78: iload #8
    //   80: iload #9
    //   82: sipush #200
    //   85: sipush #200
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   93: ifeq -> 206
    //   96: aload_0
    //   97: iconst_1
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   103: aload_0
    //   104: iload_3
    //   105: i2d
    //   106: iload #4
    //   108: i2d
    //   109: iload #8
    //   111: iload #9
    //   113: sipush #200
    //   116: sipush #200
    //   119: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)V
    //   124: iconst_1
    //   125: ireturn
    //   126: iload #21
    //   128: ldc_w 1071529674
    //   131: ixor
    //   132: ldc_w 999749930
    //   135: iadd
    //   136: ldc_w 436001342
    //   139: ixor
    //   140: ldc_w 1925306131
    //   143: ixor
    //   144: ldc_w 874196096
    //   147: iadd
    //   148: ldc_w 1250658382
    //   151: ixor
    //   152: lookupswitch default -> 267, -2121202148 -> 267, -2009080201 -> 508, 1007519970 -> 499
    //   188: ldc_w -610355525
    //   191: dup
    //   192: imul
    //   193: ldc_w -769859308
    //   196: ior
    //   197: ldc_w -566238881
    //   200: iand
    //   201: istore #21
    //   203: goto -> 126
    //   206: iload #8
    //   208: sipush #200
    //   211: iadd
    //   212: bipush #15
    //   214: iadd
    //   215: istore #10
    //   217: iload #9
    //   219: istore #11
    //   221: aload_0
    //   222: iload_3
    //   223: i2d
    //   224: iload #4
    //   226: i2d
    //   227: iload #10
    //   229: iload #11
    //   231: bipush #20
    //   233: sipush #200
    //   236: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   241: ifeq -> 380
    //   244: aload_0
    //   245: iconst_1
    //   246: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   251: aload_0
    //   252: iload #4
    //   254: i2d
    //   255: iload #11
    //   257: sipush #200
    //   260: <illegal opcode> JNT : (Ljava/lang/Object;DII)V
    //   265: iconst_1
    //   266: ireturn
    //   267: aload_0
    //   268: iload_3
    //   269: i2d
    //   270: iload #4
    //   272: i2d
    //   273: iload #17
    //   275: iload #14
    //   277: iload #12
    //   279: iload #15
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   286: ifeq -> 340
    //   289: aload_0
    //   290: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   295: aload_0
    //   296: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   301: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   306: aload_0
    //   307: <illegal opcode> JNT : (Ljava/lang/Object;)Lhd;
    //   312: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   317: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   322: checkcast fa
    //   325: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   330: checkcast vp
    //   333: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   338: iconst_1
    //   339: ireturn
    //   340: ldc_w -1312286632
    //   343: ldc_w 264570851
    //   346: iadd
    //   347: ldc_w 340989312
    //   350: ior
    //   351: ldc_w -1611407900
    //   354: iand
    //   355: istore #21
    //   357: goto -> 126
    //   360: ldc_w -64727149
    //   363: ldc_w -1605909790
    //   366: ishl
    //   367: ldc_w 501483807
    //   370: ior
    //   371: ldc_w -176737
    //   374: iand
    //   375: istore #21
    //   377: goto -> 126
    //   380: bipush #70
    //   382: istore #12
    //   384: bipush #8
    //   386: istore #13
    //   388: aload_0
    //   389: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   394: iload #6
    //   396: iadd
    //   397: bipush #45
    //   399: isub
    //   400: istore #14
    //   402: bipush #30
    //   404: istore #15
    //   406: aload_0
    //   407: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   412: iload #5
    //   414: iadd
    //   415: iload #12
    //   417: isub
    //   418: bipush #20
    //   420: isub
    //   421: istore #16
    //   423: iload #16
    //   425: iload #12
    //   427: isub
    //   428: iload #13
    //   430: isub
    //   431: istore #17
    //   433: iload #17
    //   435: iload #12
    //   437: isub
    //   438: iload #13
    //   440: isub
    //   441: istore #18
    //   443: aload_0
    //   444: iload_3
    //   445: i2d
    //   446: iload #4
    //   448: i2d
    //   449: iload #16
    //   451: iload #14
    //   453: iload #12
    //   455: iload #15
    //   457: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   462: ifeq -> 360
    //   465: aload_0
    //   466: <illegal opcode> JNT : (Ljava/lang/Object;)Lhd;
    //   471: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   476: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   481: checkcast fa
    //   484: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   489: checkcast vp
    //   492: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   497: iconst_1
    //   498: ireturn
    //   499: aload_0
    //   500: aload_1
    //   501: iload_2
    //   502: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)Z
    //   507: ireturn
    //   508: aload_0
    //   509: iload_3
    //   510: i2d
    //   511: iload #4
    //   513: i2d
    //   514: iload #18
    //   516: iload #14
    //   518: iload #12
    //   520: iload #15
    //   522: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   527: ifeq -> 188
    //   530: aload_0
    //   531: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   536: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   541: astore #19
    //   543: aload_0
    //   544: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   549: aload #19
    //   551: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   556: aload #19
    //   558: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   563: aload #19
    //   565: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   570: aload #19
    //   572: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   577: aconst_null
    //   578: <illegal opcode> JNT : (III[F)[F
    //   583: checkcast [F
    //   586: astore #20
    //   588: aload_0
    //   589: aload #20
    //   591: iconst_0
    //   592: faload
    //   593: ldc_w 360.0
    //   596: fmul
    //   597: f2d
    //   598: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   603: aload_0
    //   604: aload #20
    //   606: iconst_1
    //   607: faload
    //   608: f2d
    //   609: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   614: aload_0
    //   615: aload #20
    //   617: iconst_2
    //   618: faload
    //   619: f2d
    //   620: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   625: aload_0
    //   626: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   631: aload_0
    //   632: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   637: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   642: aload_0
    //   643: ldc2_w -1.0
    //   646: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   651: iconst_1
    //   652: ireturn
    //   653: ldc_w 708455362
    //   656: istore #21
    //   658: goto -> 3
  }
  
  public boolean method_25406(class_11909 paramclass_11909) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: iconst_0
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   13: aload_0
    //   14: iconst_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   20: aload_0
    //   21: aload_1
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   27: ireturn
  }
  
  public boolean method_25403(class_11909 paramclass_11909, double paramDouble1, double paramDouble2) {
    // Byte code:
    //   0: goto -> 19
    //   3: ldc_w -1383527857
    //   6: ldc_w 566700477
    //   9: isub
    //   10: ldc_w -231990077
    //   13: ixor
    //   14: istore #11
    //   16: goto -> 27
    //   19: ldc_w 557596277
    //   22: istore #11
    //   24: goto -> 132
    //   27: iload #11
    //   29: ldc_w 1594092822
    //   32: ixor
    //   33: ldc_w 710472629
    //   36: ixor
    //   37: ldc_w 1815603701
    //   40: ixor
    //   41: ldc_w 1207790418
    //   44: ixor
    //   45: ldc_w 1356963762
    //   48: iadd
    //   49: ldc_w 1940392967
    //   52: ixor
    //   53: lookupswitch default -> 80, 200674304 -> 91, 673566125 -> 80
    //   80: aload_0
    //   81: aload_1
    //   82: dload_2
    //   83: dload #4
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DD)Z
    //   90: ireturn
    //   91: aload_0
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   97: ifeq -> 116
    //   100: aload_0
    //   101: iload #7
    //   103: i2d
    //   104: iload #10
    //   106: sipush #200
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;DII)V
    //   114: iconst_1
    //   115: ireturn
    //   116: ldc_w -1913881944
    //   119: ldc_w -1701443460
    //   122: imul
    //   123: ldc_w 1156387996
    //   126: ixor
    //   127: istore #11
    //   129: goto -> 27
    //   132: aload_0
    //   133: aload_1
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   139: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   144: istore #6
    //   146: aload_0
    //   147: aload_1
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   158: istore #7
    //   160: aload_0
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   166: bipush #45
    //   168: iadd
    //   169: istore #8
    //   171: aload_0
    //   172: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   177: bipush #20
    //   179: iadd
    //   180: istore #9
    //   182: iload #8
    //   184: istore #10
    //   186: aload_0
    //   187: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   192: ifeq -> 3
    //   195: aload_0
    //   196: iload #6
    //   198: i2d
    //   199: iload #7
    //   201: i2d
    //   202: iload #9
    //   204: iload #10
    //   206: sipush #200
    //   209: sipush #200
    //   212: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)V
    //   217: iconst_1
    //   218: ireturn
  }
  
  public void pgf(double paramDouble1, double paramDouble2, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: goto -> 56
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
    //   49: aload_0
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   55: return
    //   56: goto -> 3
  }
  
  public void ljn(double paramDouble, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: goto -> 37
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
    //   30: aload_0
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   36: return
    //   37: goto -> 3
  }
  
  public boolean method_25404(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 208
    //   3: aload_1
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: sipush #256
    //   12: if_icmpne -> 74
    //   15: aload_0
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;)Lzf;
    //   21: aload_0
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   32: aload_0
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)Lhd;
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   43: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   48: checkcast fa
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   56: checkcast vp
    //   59: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   64: iconst_1
    //   65: ireturn
    //   66: aload_0
    //   67: aload_1
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   73: ireturn
    //   74: ldc_w 1641168394
    //   77: ldc_w -275320618
    //   80: ldc_w 1956705013
    //   83: ishl
    //   84: ishr
    //   85: ldc_w 1031268896
    //   88: ixor
    //   89: istore_2
    //   90: goto -> 156
    //   93: aload_1
    //   94: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   99: sipush #257
    //   102: if_icmpne -> 139
    //   105: aload_0
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;)Lhd;
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   116: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   121: checkcast fa
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   129: checkcast vp
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   137: iconst_1
    //   138: ireturn
    //   139: ldc_w 1097494483
    //   142: dup
    //   143: imul
    //   144: ldc_w 9967124
    //   147: ior
    //   148: ldc_w 448714261
    //   151: iand
    //   152: istore_2
    //   153: goto -> 156
    //   156: iload_2
    //   157: ldc_w 885161069
    //   160: ixor
    //   161: ldc_w 52454897
    //   164: ixor
    //   165: ldc_w 973238003
    //   168: iadd
    //   169: ldc_w 474715199
    //   172: iadd
    //   173: ldc_w 696640092
    //   176: ixor
    //   177: ldc_w 1427045151
    //   180: isub
    //   181: lookupswitch default -> 93, -1828636779 -> 93, -12945976 -> 66
    //   208: ldc_w 219081844
    //   211: istore_2
    //   212: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 243
    //   3: getstatic ll.fvf : [Ljava/lang/invoke/MethodHandle;
    //   6: iload #10
    //   8: goto -> 1113
    //   11: sipush #238
    //   14: goto -> 993
    //   17: ldc_w 1149217291
    //   20: goto -> 617
    //   23: ishr
    //   24: swap
    //   25: bipush #9
    //   27: goto -> 1324
    //   30: ixor
    //   31: goto -> 296
    //   34: ldc_w 90320251
    //   37: goto -> 1208
    //   40: pop
    //   41: goto -> 929
    //   44: ldc_w 1149217291
    //   47: goto -> 676
    //   50: ior
    //   51: goto -> 935
    //   54: iand
    //   55: goto -> 1350
    //   58: dup2_x2
    //   59: pop2
    //   60: dup2_x2
    //   61: dup2_x1
    //   62: pop2
    //   63: invokevirtual setCharAt : (IC)V
    //   66: goto -> 40
    //   69: ldc_w 2084375784
    //   72: dup_x1
    //   73: goto -> 585
    //   76: dup
    //   77: goto -> 58
    //   80: bipush #99
    //   82: isub
    //   83: goto -> 956
    //   86: ishl
    //   87: goto -> 544
    //   90: ixor
    //   91: goto -> 1138
    //   94: ldc_w 1744602106
    //   97: goto -> 1320
    //   100: iushr
    //   101: goto -> 736
    //   104: aload_2
    //   105: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   108: goto -> 1194
    //   111: isub
    //   112: goto -> 397
    //   115: bipush #7
    //   117: isub
    //   118: goto -> 250
    //   121: aload_0
    //   122: aload #7
    //   124: aload #5
    //   126: aload #6
    //   128: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   131: goto -> 1086
    //   134: ldc_w -196131638
    //   137: goto -> 1048
    //   140: dup
    //   141: ldc_w 65535
    //   144: goto -> 572
    //   147: ldc_w 404417734
    //   150: goto -> 526
    //   153: if_icmpge -> 771
    //   156: goto -> 896
    //   159: iadd
    //   160: goto -> 473
    //   163: ixor
    //   164: goto -> 199
    //   167: ldc_w 1644861576
    //   170: goto -> 300
    //   173: pop2
    //   174: invokevirtual toString : ()Ljava/lang/String;
    //   177: iconst_0
    //   178: ldc ll
    //   180: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   183: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   186: astore #7
    //   188: iload #4
    //   190: goto -> 1414
    //   193: ldc_w 1128128523
    //   196: goto -> 356
    //   199: ldc_w 273479660
    //   202: goto -> 552
    //   205: i2c
    //   206: goto -> 360
    //   209: aload_3
    //   210: iconst_4
    //   211: aaload
    //   212: checkcast java/lang/Integer
    //   215: invokevirtual intValue : ()I
    //   218: istore #10
    //   220: goto -> 3
    //   223: ixor
    //   224: goto -> 1186
    //   227: ishr
    //   228: swap
    //   229: iconst_4
    //   230: goto -> 1163
    //   233: isub
    //   234: goto -> 436
    //   237: ldc_w 492680842
    //   240: goto -> 1182
    //   243: goto -> 209
    //   246: ishl
    //   247: goto -> 510
    //   250: sipush #140
    //   253: ixor
    //   254: goto -> 205
    //   257: ldc_w 878770177
    //   260: goto -> 274
    //   263: dup2_x2
    //   264: pop2
    //   265: dup2_x2
    //   266: dup2_x1
    //   267: pop2
    //   268: invokevirtual setCharAt : (IC)V
    //   271: goto -> 440
    //   274: ixor
    //   275: goto -> 1057
    //   278: ldc_w 65532
    //   281: goto -> 1015
    //   284: ior
    //   285: goto -> 1168
    //   288: iadd
    //   289: goto -> 483
    //   292: dup2
    //   293: goto -> 1009
    //   296: dup
    //   297: goto -> 1361
    //   300: isub
    //   301: goto -> 1052
    //   304: iand
    //   305: goto -> 431
    //   308: bipush #11
    //   310: ishr
    //   311: goto -> 1344
    //   314: ldc_w 65408
    //   317: goto -> 1371
    //   320: ishr
    //   321: swap
    //   322: bipush #16
    //   324: goto -> 1026
    //   327: dup
    //   328: ldc_w 65024
    //   331: goto -> 500
    //   334: ldc_w 794213489
    //   337: goto -> 655
    //   340: ldc_w 785919829
    //   343: goto -> 111
    //   346: dup
    //   347: goto -> 466
    //   350: ldc_w 1225263217
    //   353: goto -> 600
    //   356: iadd
    //   357: goto -> 94
    //   360: dup
    //   361: goto -> 263
    //   364: pop2
    //   365: invokevirtual toString : ()Ljava/lang/String;
    //   368: astore #5
    //   370: aload_3
    //   371: iconst_2
    //   372: aaload
    //   373: checkcast java/lang/String
    //   376: new java/lang/StringBuilder
    //   379: dup
    //   380: dup2_x1
    //   381: pop2
    //   382: invokespecial <init> : (Ljava/lang/String;)V
    //   385: ldc_w 1208089124
    //   388: goto -> 944
    //   391: ldc_w 1792245424
    //   394: goto -> 1061
    //   397: ldc_w 1644861576
    //   400: goto -> 233
    //   403: ldc_w 2087384746
    //   406: swap
    //   407: iand
    //   408: goto -> 687
    //   411: ldc_w 962829855
    //   414: goto -> 621
    //   417: bipush #104
    //   419: goto -> 1404
    //   422: ishl
    //   423: ior
    //   424: goto -> 140
    //   427: ishl
    //   428: goto -> 864
    //   431: bipush #11
    //   433: goto -> 625
    //   436: aaload
    //   437: goto -> 716
    //   440: pop
    //   441: goto -> 1076
    //   444: pop
    //   445: goto -> 845
    //   448: ldc_w 1972504724
    //   451: goto -> 651
    //   454: ldc_w 1128128523
    //   457: goto -> 663
    //   460: ldc 61440
    //   462: iand
    //   463: goto -> 1332
    //   466: ldc_w 63488
    //   469: iand
    //   470: goto -> 308
    //   473: ldc_w 1600406189
    //   476: goto -> 868
    //   479: pop
    //   480: goto -> 1212
    //   483: bipush #7
    //   485: goto -> 974
    //   488: ixor
    //   489: goto -> 761
    //   492: iadd
    //   493: goto -> 818
    //   496: isub
    //   497: goto -> 635
    //   500: iand
    //   501: bipush #9
    //   503: goto -> 904
    //   506: isub
    //   507: goto -> 1204
    //   510: ior
    //   511: goto -> 11
    //   514: isub
    //   515: goto -> 417
    //   518: i2c
    //   519: goto -> 76
    //   522: ixor
    //   523: goto -> 334
    //   526: dup
    //   527: goto -> 100
    //   530: iadd
    //   531: goto -> 1265
    //   534: ldc_w 90320251
    //   537: goto -> 163
    //   540: ishl
    //   541: goto -> 970
    //   544: ior
    //   545: goto -> 548
    //   548: i2c
    //   549: goto -> 879
    //   552: iadd
    //   553: goto -> 950
    //   556: bipush #7
    //   558: goto -> 23
    //   561: swap
    //   562: dup
    //   563: invokevirtual length : ()I
    //   566: swap
    //   567: dup_x2
    //   568: pop
    //   569: goto -> 1174
    //   572: iand
    //   573: iconst_0
    //   574: goto -> 320
    //   577: goto -> 561
    //   580: bipush #14
    //   582: goto -> 30
    //   585: isub
    //   586: imul
    //   587: goto -> 852
    //   590: isub
    //   591: goto -> 237
    //   594: iand
    //   595: bipush #12
    //   597: goto -> 227
    //   600: ixor
    //   601: goto -> 1126
    //   604: dup2
    //   605: invokevirtual charAt : (I)C
    //   608: goto -> 767
    //   611: dup
    //   612: ldc 61440
    //   614: goto -> 1107
    //   617: ixor
    //   618: goto -> 391
    //   621: ixor
    //   622: goto -> 350
    //   625: ishr
    //   626: swap
    //   627: iconst_5
    //   628: goto -> 427
    //   631: ixor
    //   632: goto -> 1393
    //   635: ldc_w 1220610788
    //   638: goto -> 659
    //   641: iconst_4
    //   642: goto -> 694
    //   645: ldc_w -492881857
    //   648: goto -> 1420
    //   651: iadd
    //   652: goto -> 534
    //   655: ixor
    //   656: goto -> 411
    //   659: isub
    //   660: goto -> 822
    //   663: iadd
    //   664: goto -> 1144
    //   667: pop
    //   668: goto -> 147
    //   671: bipush #11
    //   673: goto -> 828
    //   676: ixor
    //   677: goto -> 1065
    //   680: ldc_w 1610694813
    //   683: iand
    //   684: goto -> 1244
    //   687: ldc_w 71316512
    //   690: ixor
    //   691: goto -> 561
    //   694: ishr
    //   695: swap
    //   696: bipush #12
    //   698: goto -> 1037
    //   701: iconst_2
    //   702: goto -> 872
    //   705: dup
    //   706: ldc 61440
    //   708: goto -> 594
    //   711: bipush #114
    //   713: goto -> 506
    //   716: dup
    //   717: ifnonnull -> 1086
    //   720: goto -> 479
    //   723: sipush #182
    //   726: goto -> 514
    //   729: sipush #190
    //   732: isub
    //   733: goto -> 611
    //   736: ldc_w 6319026
    //   739: goto -> 223
    //   742: new java/lang/UnsupportedOperationException
    //   745: dup
    //   746: ldc_w 'Unsupported handle type!'
    //   749: invokespecial <init> : (Ljava/lang/String;)V
    //   752: athrow
    //   753: iadd
    //   754: goto -> 44
    //   757: dup
    //   758: goto -> 314
    //   761: ldc_w -26052427
    //   764: goto -> 631
    //   767: dup
    //   768: goto -> 460
    //   771: pop2
    //   772: invokevirtual toString : ()Ljava/lang/String;
    //   775: ldc ll
    //   777: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   780: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   783: astore #6
    //   785: aload_3
    //   786: iconst_3
    //   787: aaload
    //   788: checkcast java/lang/String
    //   791: new java/lang/StringBuilder
    //   794: dup
    //   795: dup2_x1
    //   796: pop2
    //   797: invokespecial <init> : (Ljava/lang/String;)V
    //   800: ldc_w -2025833119
    //   803: goto -> 403
    //   806: ior
    //   807: goto -> 723
    //   810: ixor
    //   811: goto -> 1254
    //   814: iadd
    //   815: goto -> 1424
    //   818: dup
    //   819: goto -> 278
    //   822: ldc_w 873982057
    //   825: goto -> 590
    //   828: ishr
    //   829: swap
    //   830: iconst_5
    //   831: goto -> 540
    //   834: aload_0
    //   835: aload #7
    //   837: aload #6
    //   839: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   842: goto -> 1086
    //   845: dup2
    //   846: invokevirtual charAt : (I)C
    //   849: goto -> 80
    //   852: iconst_1
    //   853: ior
    //   854: goto -> 680
    //   857: swap
    //   858: iconst_4
    //   859: ishl
    //   860: ior
    //   861: goto -> 705
    //   864: ior
    //   865: goto -> 1071
    //   868: iadd
    //   869: goto -> 17
    //   872: ishr
    //   873: swap
    //   874: bipush #14
    //   876: goto -> 246
    //   879: dup
    //   880: dup2_x2
    //   881: pop2
    //   882: dup2_x2
    //   883: dup2_x1
    //   884: pop2
    //   885: invokevirtual setCharAt : (IC)V
    //   888: goto -> 667
    //   891: bipush #121
    //   893: goto -> 1328
    //   896: pop
    //   897: goto -> 922
    //   900: dup2
    //   901: goto -> 153
    //   904: ishr
    //   905: swap
    //   906: bipush #7
    //   908: goto -> 911
    //   911: ishl
    //   912: ior
    //   913: goto -> 729
    //   916: ldc_w 1669121002
    //   919: goto -> 530
    //   922: dup2
    //   923: invokevirtual charAt : (I)C
    //   926: goto -> 346
    //   929: ldc_w -1710417858
    //   932: goto -> 134
    //   935: dup
    //   936: goto -> 1003
    //   939: ishl
    //   940: ior
    //   941: goto -> 115
    //   944: ldc_w -1233943919
    //   947: goto -> 488
    //   950: ldc_w 1600406189
    //   953: goto -> 753
    //   956: dup
    //   957: goto -> 1157
    //   960: ldc_w 65520
    //   963: goto -> 1316
    //   966: isub
    //   967: goto -> 916
    //   970: ior
    //   971: goto -> 518
    //   974: isub
    //   975: goto -> 757
    //   978: aload_0
    //   979: aload #7
    //   981: aload #5
    //   983: aload #6
    //   985: ldc ll
    //   987: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   990: goto -> 1086
    //   993: ixor
    //   994: goto -> 891
    //   997: iand
    //   998: bipush #7
    //   1000: goto -> 1041
    //   1003: ldc_w 57344
    //   1006: goto -> 54
    //   1009: if_icmpge -> 364
    //   1012: goto -> 1367
    //   1015: iand
    //   1016: goto -> 701
    //   1019: goto -> 1254
    //   1022: iand
    //   1023: goto -> 671
    //   1026: ishl
    //   1027: ior
    //   1028: goto -> 1150
    //   1031: if_icmpge -> 173
    //   1034: goto -> 444
    //   1037: ishl
    //   1038: goto -> 50
    //   1041: ishr
    //   1042: swap
    //   1043: bipush #9
    //   1045: goto -> 939
    //   1048: ishl
    //   1049: goto -> 257
    //   1052: swap
    //   1053: aastore
    //   1054: goto -> 104
    //   1057: iadd
    //   1058: goto -> 1100
    //   1061: ixor
    //   1062: goto -> 193
    //   1065: ldc_w 1792245424
    //   1068: goto -> 1096
    //   1071: bipush #69
    //   1073: goto -> 492
    //   1076: ldc_w -1047121212
    //   1079: goto -> 69
    //   1082: isub
    //   1083: goto -> 580
    //   1086: dup
    //   1087: getstatic ll.fvf : [Ljava/lang/invoke/MethodHandle;
    //   1090: swap
    //   1091: iload #10
    //   1093: goto -> 448
    //   1096: ixor
    //   1097: goto -> 454
    //   1100: goto -> 1393
    //   1103: iadd
    //   1104: goto -> 34
    //   1107: iand
    //   1108: bipush #12
    //   1110: goto -> 1248
    //   1113: ldc_w 1972504724
    //   1116: goto -> 1103
    //   1119: sipush #229
    //   1122: iadd
    //   1123: goto -> 327
    //   1126: ldc_w 1718397794
    //   1129: goto -> 496
    //   1132: ldc_w 273479660
    //   1135: goto -> 159
    //   1138: ldc_w 785919829
    //   1141: goto -> 1178
    //   1144: ldc_w 1744602106
    //   1147: goto -> 90
    //   1150: dup
    //   1151: ldc_w 65408
    //   1154: goto -> 997
    //   1157: ldc_w 63488
    //   1160: goto -> 304
    //   1163: ishl
    //   1164: ior
    //   1165: goto -> 1119
    //   1168: sipush #220
    //   1171: goto -> 814
    //   1174: dup2
    //   1175: goto -> 1031
    //   1178: isub
    //   1179: goto -> 167
    //   1182: iadd
    //   1183: goto -> 1338
    //   1186: iadd
    //   1187: goto -> 577
    //   1190: ixor
    //   1191: goto -> 711
    //   1194: astore_0
    //   1195: new java/lang/invoke/MutableCallSite
    //   1198: dup
    //   1199: aload_0
    //   1200: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1203: areturn
    //   1204: dup
    //   1205: goto -> 960
    //   1208: ixor
    //   1209: goto -> 1132
    //   1212: aload_3
    //   1213: iconst_0
    //   1214: aaload
    //   1215: checkcast java/lang/Integer
    //   1218: invokevirtual intValue : ()I
    //   1221: istore #4
    //   1223: aload_3
    //   1224: iconst_1
    //   1225: aaload
    //   1226: checkcast java/lang/String
    //   1229: new java/lang/StringBuilder
    //   1232: dup
    //   1233: dup2_x1
    //   1234: pop2
    //   1235: invokespecial <init> : (Ljava/lang/String;)V
    //   1238: ldc_w 492771915
    //   1241: goto -> 645
    //   1244: iadd
    //   1245: goto -> 1019
    //   1248: ishr
    //   1249: swap
    //   1250: iconst_4
    //   1251: goto -> 422
    //   1254: swap
    //   1255: dup
    //   1256: invokevirtual length : ()I
    //   1259: swap
    //   1260: dup_x2
    //   1261: pop
    //   1262: goto -> 292
    //   1265: lookupswitch default -> 742, 185603921 -> 121, 651887518 -> 978, 780242411 -> 834, 828761622 -> 1375, 1037950207 -> 1375
    //   1316: iand
    //   1317: goto -> 641
    //   1320: ixor
    //   1321: goto -> 340
    //   1324: ishl
    //   1325: goto -> 284
    //   1328: iadd
    //   1329: goto -> 1388
    //   1332: bipush #12
    //   1334: ishr
    //   1335: goto -> 857
    //   1338: ldc_w 477621897
    //   1341: goto -> 966
    //   1344: swap
    //   1345: iconst_5
    //   1346: ishl
    //   1347: goto -> 806
    //   1350: bipush #13
    //   1352: goto -> 1430
    //   1355: ldc_w -109942
    //   1358: goto -> 810
    //   1361: ldc_w 63488
    //   1364: goto -> 1022
    //   1367: pop
    //   1368: goto -> 604
    //   1371: iand
    //   1372: goto -> 556
    //   1375: aload_0
    //   1376: aload #7
    //   1378: aload #5
    //   1380: aload #6
    //   1382: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1385: goto -> 1086
    //   1388: bipush #26
    //   1390: goto -> 1190
    //   1393: swap
    //   1394: dup
    //   1395: invokevirtual length : ()I
    //   1398: swap
    //   1399: dup_x2
    //   1400: pop
    //   1401: goto -> 900
    //   1404: ixor
    //   1405: goto -> 1408
    //   1408: sipush #135
    //   1411: goto -> 288
    //   1414: ldc_w 1780623978
    //   1417: goto -> 522
    //   1420: iadd
    //   1421: goto -> 1355
    //   1424: sipush #133
    //   1427: goto -> 1082
    //   1430: ishr
    //   1431: swap
    //   1432: iconst_3
    //   1433: goto -> 86
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1215
    //   3: ldc_w -288100681
    //   6: ldc_w 1585465979
    //   9: goto -> 515
    //   12: ixor
    //   13: goto -> 16
    //   16: ldc_w 479433210
    //   19: goto -> 90
    //   22: dup
    //   23: getstatic ll.fvf : [Ljava/lang/invoke/MethodHandle;
    //   26: swap
    //   27: iload #10
    //   29: goto -> 177
    //   32: ldc_w -1341644206
    //   35: swap
    //   36: ishl
    //   37: goto -> 839
    //   40: iadd
    //   41: goto -> 582
    //   44: aaload
    //   45: goto -> 627
    //   48: iand
    //   49: goto -> 1170
    //   52: ldc_w -1307660228
    //   55: goto -> 478
    //   58: iand
    //   59: bipush #14
    //   61: goto -> 268
    //   64: ishr
    //   65: swap
    //   66: bipush #12
    //   68: goto -> 1338
    //   71: dup
    //   72: ldc_w 65534
    //   75: goto -> 415
    //   78: dup
    //   79: iconst_0
    //   80: goto -> 809
    //   83: ldc_w 170658561
    //   86: iand
    //   87: goto -> 1159
    //   90: ixor
    //   91: goto -> 1071
    //   94: iand
    //   95: bipush #6
    //   97: goto -> 1274
    //   100: bipush #121
    //   102: ixor
    //   103: goto -> 769
    //   106: ldc_w 841258494
    //   109: goto -> 1044
    //   112: ishr
    //   113: swap
    //   114: bipush #11
    //   116: goto -> 884
    //   119: iconst_1
    //   120: ior
    //   121: goto -> 549
    //   124: dup
    //   125: goto -> 1267
    //   128: bipush #25
    //   130: iadd
    //   131: goto -> 1285
    //   134: iconst_0
    //   135: ior
    //   136: goto -> 83
    //   139: iadd
    //   140: goto -> 1083
    //   143: ldc_w 956258271
    //   146: goto -> 1291
    //   149: i2c
    //   150: goto -> 906
    //   153: iand
    //   154: iand
    //   155: goto -> 119
    //   158: sipush #196
    //   161: isub
    //   162: goto -> 1423
    //   165: ldc_w 1902747718
    //   168: goto -> 213
    //   171: iand
    //   172: bipush #9
    //   174: goto -> 1218
    //   177: ldc_w 1279754872
    //   180: goto -> 293
    //   183: ldc_w 1099385501
    //   186: goto -> 1328
    //   189: ldc_w 366136364
    //   192: goto -> 1211
    //   195: iadd
    //   196: goto -> 52
    //   199: dup
    //   200: ldc_w 65472
    //   203: goto -> 94
    //   206: ldc_w -996099228
    //   209: dup_x1
    //   210: goto -> 153
    //   213: ixor
    //   214: goto -> 570
    //   217: sipush #242
    //   220: isub
    //   221: goto -> 604
    //   224: ishr
    //   225: swap
    //   226: iconst_3
    //   227: goto -> 366
    //   230: getstatic ll.fvf : [Ljava/lang/invoke/MethodHandle;
    //   233: iload #10
    //   235: goto -> 900
    //   238: iadd
    //   239: goto -> 778
    //   242: ishr
    //   243: swap
    //   244: bipush #7
    //   246: goto -> 634
    //   249: pop
    //   250: goto -> 797
    //   253: iadd
    //   254: goto -> 543
    //   257: dup
    //   258: ldc_w 49152
    //   261: goto -> 58
    //   264: iconst_0
    //   265: goto -> 1230
    //   268: ishr
    //   269: swap
    //   270: iconst_2
    //   271: goto -> 1225
    //   274: dup
    //   275: dup2_x2
    //   276: pop2
    //   277: dup2_x2
    //   278: dup2_x1
    //   279: pop2
    //   280: invokevirtual setCharAt : (IC)V
    //   283: goto -> 561
    //   286: dup
    //   287: ldc_w 65504
    //   290: goto -> 1349
    //   293: ixor
    //   294: goto -> 919
    //   297: isub
    //   298: goto -> 183
    //   301: swap
    //   302: dup
    //   303: invokevirtual length : ()I
    //   306: swap
    //   307: dup_x2
    //   308: pop
    //   309: goto -> 783
    //   312: ixor
    //   313: goto -> 670
    //   316: aload_3
    //   317: iconst_0
    //   318: aaload
    //   319: checkcast java/lang/Integer
    //   322: invokevirtual intValue : ()I
    //   325: istore #4
    //   327: aload_3
    //   328: iconst_1
    //   329: aaload
    //   330: checkcast java/lang/String
    //   333: new java/lang/StringBuilder
    //   336: dup
    //   337: dup2_x1
    //   338: pop2
    //   339: invokespecial <init> : (Ljava/lang/String;)V
    //   342: ldc_w 1034283485
    //   345: goto -> 1023
    //   348: iadd
    //   349: goto -> 143
    //   352: dup
    //   353: ldc_w 65534
    //   356: goto -> 1252
    //   359: ishr
    //   360: swap
    //   361: bipush #15
    //   363: goto -> 644
    //   366: ishl
    //   367: ior
    //   368: goto -> 100
    //   371: iadd
    //   372: goto -> 420
    //   375: ishr
    //   376: swap
    //   377: bipush #15
    //   379: goto -> 873
    //   382: ldc_w 1632728073
    //   385: goto -> 3
    //   388: ldc_w 866026847
    //   391: goto -> 1112
    //   394: new java/lang/UnsupportedOperationException
    //   397: dup
    //   398: ldc_w 'Unsupported handle type!'
    //   401: invokespecial <init> : (Ljava/lang/String;)V
    //   404: athrow
    //   405: ldc_w 1204354471
    //   408: goto -> 662
    //   411: pop
    //   412: goto -> 382
    //   415: iand
    //   416: iconst_1
    //   417: goto -> 359
    //   420: ldc_w 1345785249
    //   423: goto -> 618
    //   426: lookupswitch default -> 394, 21678789 -> 1307, 704114357 -> 952, 1127157044 -> 1123, 1814805615 -> 495
    //   468: iadd
    //   469: goto -> 388
    //   472: nop
    //   473: nop
    //   474: nop
    //   475: nop
    //   476: nop
    //   477: athrow
    //   478: ixor
    //   479: goto -> 301
    //   482: ldc_w 725701512
    //   485: goto -> 48
    //   488: dup
    //   489: ldc_w 57344
    //   492: goto -> 1388
    //   495: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   498: goto -> 654
    //   501: iadd
    //   502: goto -> 44
    //   505: iadd
    //   506: goto -> 1029
    //   509: ldc_w 655459668
    //   512: goto -> 1040
    //   515: isub
    //   516: ior
    //   517: goto -> 134
    //   520: ixor
    //   521: goto -> 878
    //   524: isub
    //   525: goto -> 1198
    //   528: isub
    //   529: goto -> 426
    //   532: dup2_x2
    //   533: pop2
    //   534: dup2_x2
    //   535: dup2_x1
    //   536: pop2
    //   537: invokevirtual setCharAt : (IC)V
    //   540: goto -> 1358
    //   543: ldc_w 1345785249
    //   546: goto -> 348
    //   549: ldc_w 308920525
    //   552: iand
    //   553: goto -> 733
    //   556: ishl
    //   557: ior
    //   558: goto -> 1416
    //   561: pop
    //   562: goto -> 763
    //   565: ishl
    //   566: ior
    //   567: goto -> 1116
    //   570: ldc_w 1555090715
    //   573: goto -> 468
    //   576: ldc_w -1258846919
    //   579: goto -> 1194
    //   582: ldc_w 2136681349
    //   585: goto -> 238
    //   588: dup2
    //   589: goto -> 1403
    //   592: bipush #13
    //   594: ishr
    //   595: goto -> 849
    //   598: bipush #17
    //   600: isub
    //   601: goto -> 71
    //   604: dup
    //   605: ldc_w 65024
    //   608: goto -> 1319
    //   611: sipush #164
    //   614: iadd
    //   615: goto -> 352
    //   618: iadd
    //   619: goto -> 1099
    //   622: ishl
    //   623: ior
    //   624: goto -> 158
    //   627: dup
    //   628: ifnonnull -> 654
    //   631: goto -> 1354
    //   634: ishl
    //   635: ior
    //   636: goto -> 1409
    //   639: iand
    //   640: iconst_4
    //   641: goto -> 64
    //   644: ishl
    //   645: ior
    //   646: goto -> 791
    //   649: ishl
    //   650: ior
    //   651: goto -> 1065
    //   654: iload #11
    //   656: ifeq -> 22
    //   659: goto -> 910
    //   662: ixor
    //   663: goto -> 509
    //   666: iadd
    //   667: goto -> 1146
    //   670: ldc_w 1555090715
    //   673: goto -> 1241
    //   676: iand
    //   677: bipush #9
    //   679: goto -> 1245
    //   682: dup
    //   683: ldc_w 65520
    //   686: goto -> 639
    //   689: swap
    //   690: bipush #10
    //   692: ishl
    //   693: ior
    //   694: goto -> 488
    //   697: pop2
    //   698: invokevirtual toString : ()Ljava/lang/String;
    //   701: iconst_0
    //   702: ldc ll
    //   704: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   707: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   710: astore #6
    //   712: aload_3
    //   713: iconst_3
    //   714: aaload
    //   715: checkcast java/lang/String
    //   718: new java/lang/StringBuilder
    //   721: dup
    //   722: dup2_x1
    //   723: pop2
    //   724: invokespecial <init> : (Ljava/lang/String;)V
    //   727: ldc_w -1039833900
    //   730: goto -> 189
    //   733: iadd
    //   734: goto -> 1378
    //   737: swap
    //   738: dup
    //   739: invokevirtual length : ()I
    //   742: swap
    //   743: dup_x2
    //   744: pop
    //   745: goto -> 588
    //   748: ishr
    //   749: swap
    //   750: bipush #15
    //   752: goto -> 1394
    //   755: i2c
    //   756: goto -> 1399
    //   759: dup
    //   760: goto -> 1381
    //   763: ldc_w 1016904672
    //   766: goto -> 32
    //   769: iconst_4
    //   770: iadd
    //   771: goto -> 815
    //   774: dup2
    //   775: goto -> 964
    //   778: swap
    //   779: aastore
    //   780: goto -> 1234
    //   783: dup2
    //   784: goto -> 1261
    //   787: isub
    //   788: goto -> 863
    //   791: bipush #20
    //   793: isub
    //   794: goto -> 1048
    //   797: dup2
    //   798: invokevirtual charAt : (I)C
    //   801: goto -> 124
    //   804: ishl
    //   805: ior
    //   806: goto -> 199
    //   809: iand
    //   810: bipush #16
    //   812: goto -> 833
    //   815: dup
    //   816: ldc_w 65534
    //   819: goto -> 1060
    //   822: dup2_x2
    //   823: pop2
    //   824: dup2_x2
    //   825: dup2_x1
    //   826: pop2
    //   827: invokevirtual setCharAt : (IC)V
    //   830: goto -> 411
    //   833: ishr
    //   834: swap
    //   835: iconst_0
    //   836: goto -> 1430
    //   839: ldc_w -1341644205
    //   842: ixor
    //   843: goto -> 505
    //   846: goto -> 316
    //   849: swap
    //   850: iconst_3
    //   851: ishl
    //   852: ior
    //   853: goto -> 682
    //   856: dup
    //   857: ldc_w 64512
    //   860: goto -> 958
    //   863: ldc_w 1902747718
    //   866: goto -> 312
    //   869: iconst_0
    //   870: goto -> 889
    //   873: ishl
    //   874: ior
    //   875: goto -> 598
    //   878: ldc_w 1378016914
    //   881: goto -> 1032
    //   884: ishl
    //   885: ior
    //   886: goto -> 1257
    //   889: ior
    //   890: goto -> 1313
    //   893: ishr
    //   894: swap
    //   895: bipush #6
    //   897: goto -> 556
    //   900: ldc_w 1279754872
    //   903: goto -> 12
    //   906: dup
    //   907: goto -> 822
    //   910: goto -> 1234
    //   913: ldc_w 52312149
    //   916: goto -> 253
    //   919: ldc_w 479433210
    //   922: goto -> 520
    //   925: pop2
    //   926: invokevirtual toString : ()Ljava/lang/String;
    //   929: astore #5
    //   931: aload_3
    //   932: iconst_2
    //   933: aaload
    //   934: checkcast java/lang/String
    //   937: new java/lang/StringBuilder
    //   940: dup
    //   941: dup2_x1
    //   942: pop2
    //   943: invokespecial <init> : (Ljava/lang/String;)V
    //   946: ldc_w -628701756
    //   949: goto -> 576
    //   952: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   955: goto -> 654
    //   958: iand
    //   959: bipush #10
    //   961: goto -> 893
    //   964: if_icmpge -> 979
    //   967: goto -> 1008
    //   970: iadd
    //   971: goto -> 913
    //   974: iand
    //   975: iconst_5
    //   976: goto -> 112
    //   979: pop2
    //   980: invokevirtual toString : ()Ljava/lang/String;
    //   983: ldc ll
    //   985: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   988: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   991: invokevirtual returnType : ()Ljava/lang/Class;
    //   994: astore #7
    //   996: aload_0
    //   997: aload #6
    //   999: aload #5
    //   1001: aload #7
    //   1003: iload #4
    //   1005: goto -> 1077
    //   1008: pop
    //   1009: goto -> 1204
    //   1012: ldc_w 866026847
    //   1015: goto -> 40
    //   1018: ishl
    //   1019: ior
    //   1020: goto -> 128
    //   1023: ldc_w 1953023583
    //   1026: goto -> 195
    //   1029: goto -> 1170
    //   1032: iadd
    //   1033: goto -> 1343
    //   1036: iand
    //   1037: goto -> 737
    //   1040: ixor
    //   1041: goto -> 1093
    //   1044: iadd
    //   1045: goto -> 1188
    //   1048: bipush #117
    //   1050: isub
    //   1051: goto -> 78
    //   1054: bipush #6
    //   1056: ishr
    //   1057: goto -> 689
    //   1060: iand
    //   1061: iconst_1
    //   1062: goto -> 375
    //   1065: bipush #53
    //   1067: isub
    //   1068: goto -> 1105
    //   1071: ldc_w 1378016914
    //   1074: goto -> 970
    //   1077: ldc_w 100063061
    //   1080: goto -> 297
    //   1083: ldc_w 465751158
    //   1086: goto -> 528
    //   1089: iadd
    //   1090: goto -> 106
    //   1093: ldc_w 375609426
    //   1096: goto -> 1089
    //   1099: ldc_w 956258271
    //   1102: goto -> 787
    //   1105: dup
    //   1106: ldc_w 65024
    //   1109: goto -> 171
    //   1112: iadd
    //   1113: goto -> 1332
    //   1116: sipush #200
    //   1119: ixor
    //   1120: goto -> 257
    //   1123: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1126: goto -> 654
    //   1129: iconst_0
    //   1130: istore #11
    //   1132: aload_3
    //   1133: iconst_4
    //   1134: aaload
    //   1135: checkcast java/lang/Integer
    //   1138: invokevirtual intValue : ()I
    //   1141: istore #10
    //   1143: goto -> 230
    //   1146: ldc_w 451126550
    //   1149: goto -> 524
    //   1152: dup
    //   1153: ldc_w 65532
    //   1156: goto -> 1302
    //   1159: iadd
    //   1160: goto -> 1325
    //   1163: ishr
    //   1164: swap
    //   1165: bipush #14
    //   1167: goto -> 622
    //   1170: swap
    //   1171: dup
    //   1172: invokevirtual length : ()I
    //   1175: swap
    //   1176: dup_x2
    //   1177: pop
    //   1178: goto -> 774
    //   1181: dup2
    //   1182: invokevirtual charAt : (I)C
    //   1185: goto -> 759
    //   1188: ldc_w 1705310455
    //   1191: goto -> 666
    //   1194: imul
    //   1195: goto -> 869
    //   1198: ldc_w 1931490328
    //   1201: goto -> 139
    //   1204: dup2
    //   1205: invokevirtual charAt : (I)C
    //   1208: goto -> 217
    //   1211: iushr
    //   1212: goto -> 264
    //   1215: goto -> 1129
    //   1218: ishr
    //   1219: swap
    //   1220: bipush #7
    //   1222: goto -> 804
    //   1225: ishl
    //   1226: ior
    //   1227: goto -> 856
    //   1230: ior
    //   1231: goto -> 482
    //   1234: aload_2
    //   1235: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1238: goto -> 1362
    //   1241: iadd
    //   1242: goto -> 1012
    //   1245: ishr
    //   1246: swap
    //   1247: bipush #7
    //   1249: goto -> 565
    //   1252: iand
    //   1253: iconst_1
    //   1254: goto -> 748
    //   1257: i2c
    //   1258: goto -> 274
    //   1261: if_icmpge -> 925
    //   1264: goto -> 1281
    //   1267: ldc_w 65472
    //   1270: iand
    //   1271: goto -> 1054
    //   1274: ishr
    //   1275: swap
    //   1276: bipush #10
    //   1278: goto -> 1018
    //   1281: pop
    //   1282: goto -> 1181
    //   1285: bipush #58
    //   1287: iadd
    //   1288: goto -> 611
    //   1291: isub
    //   1292: goto -> 165
    //   1295: ishr
    //   1296: swap
    //   1297: bipush #11
    //   1299: goto -> 649
    //   1302: iand
    //   1303: iconst_2
    //   1304: goto -> 1163
    //   1307: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1310: goto -> 654
    //   1313: ldc_w 807403856
    //   1316: goto -> 1036
    //   1319: iand
    //   1320: bipush #9
    //   1322: goto -> 242
    //   1325: goto -> 301
    //   1328: isub
    //   1329: goto -> 405
    //   1332: ldc_w 2136681349
    //   1335: goto -> 501
    //   1338: ishl
    //   1339: ior
    //   1340: goto -> 286
    //   1343: ldc_w 52312149
    //   1346: goto -> 371
    //   1349: iand
    //   1350: iconst_5
    //   1351: goto -> 1295
    //   1354: pop
    //   1355: goto -> 846
    //   1358: pop
    //   1359: goto -> 1372
    //   1362: astore_0
    //   1363: new java/lang/invoke/MutableCallSite
    //   1366: dup
    //   1367: aload_0
    //   1368: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1371: areturn
    //   1372: ldc_w -237028848
    //   1375: goto -> 206
    //   1378: goto -> 737
    //   1381: ldc_w 57344
    //   1384: iand
    //   1385: goto -> 592
    //   1388: iand
    //   1389: bipush #13
    //   1391: goto -> 224
    //   1394: ishl
    //   1395: ior
    //   1396: goto -> 149
    //   1399: dup
    //   1400: goto -> 532
    //   1403: if_icmpge -> 697
    //   1406: goto -> 249
    //   1409: sipush #192
    //   1412: isub
    //   1413: goto -> 1152
    //   1416: dup
    //   1417: ldc_w 65504
    //   1420: goto -> 974
    //   1423: dup
    //   1424: ldc_w 65024
    //   1427: goto -> 676
    //   1430: ishl
    //   1431: ior
    //   1432: goto -> 755
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ll.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */