import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class vp extends class_437 implements lk {
  public List cvs;
  
  public io qjq;
  
  public pw og;
  
  public String ie;
  
  public int wno;
  
  public int ci;
  
  public double ru;
  
  public String bh;
  
  public static final MethodHandle[] dge = new MethodHandle[(711013692 >> 711013692 | 0xF0) & 0xE151B6F0];
  
  public vp() {
    // Byte code:
    //   0: goto -> 499
    //   3: <illegal opcode> JNT : ()J
    //   8: <illegal opcode> JNT : (J)Ljava/lang/String;
    //   13: astore_1
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Class;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/ClassLoader;
    //   25: ldc -746922880
    //   27: dup
    //   28: ishr
    //   29: ldc -746922880
    //   31: ixor
    //   32: ldc '˖ˌˠˤ˚ˀˤʐˤʬ'
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   39: checkcast java/lang/StringBuilder
    //   42: goto -> 187
    //   45: pop2
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/io/InputStream;
    //   56: astore_2
    //   57: aload_2
    //   58: <illegal opcode> JNT : ()Ljava/nio/charset/Charset;
    //   63: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   68: checkcast java/io/InputStreamReader
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   76: checkcast java/io/BufferedReader
    //   79: astore_3
    //   80: aload_3
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   91: astore #4
    //   93: aload #4
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   100: astore #5
    //   102: <illegal opcode> JNT : ()Ljava/lang/String;
    //   107: astore #6
    //   109: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   114: checkcast bmc
    //   117: iconst_3
    //   118: anewarray [B
    //   121: dup
    //   122: iconst_0
    //   123: aload #5
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;)[B
    //   130: checkcast [B
    //   133: aastore
    //   134: dup
    //   135: iconst_1
    //   136: aload #6
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)[B
    //   143: checkcast [B
    //   146: aastore
    //   147: dup
    //   148: iconst_2
    //   149: aload_1
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;)[B
    //   155: checkcast [B
    //   158: aastore
    //   159: <illegal opcode> JNT : (Ljava/lang/Object;[[B)[B
    //   164: checkcast [B
    //   167: astore #7
    //   169: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   174: checkcast jtf
    //   177: aload #7
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;[B)V
    //   184: goto -> 268
    //   187: swap
    //   188: ldc -845395113
    //   190: dup
    //   191: isub
    //   192: bipush #10
    //   194: ior
    //   195: ldc -1718160438
    //   197: iand
    //   198: dup2
    //   199: if_icmpge -> 45
    //   202: pop
    //   203: dup2
    //   204: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   209: bipush #70
    //   211: iadd
    //   212: dup
    //   213: ldc 63488
    //   215: iand
    //   216: bipush #11
    //   218: ishr
    //   219: swap
    //   220: iconst_5
    //   221: ishl
    //   222: ior
    //   223: dup
    //   224: ldc 65472
    //   226: iand
    //   227: bipush #6
    //   229: ishr
    //   230: swap
    //   231: bipush #10
    //   233: ishl
    //   234: ior
    //   235: sipush #217
    //   238: isub
    //   239: sipush #217
    //   242: ixor
    //   243: i2c
    //   244: dup
    //   245: dup2_x2
    //   246: pop2
    //   247: dup2_x2
    //   248: dup2_x1
    //   249: pop2
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   255: pop
    //   256: ldc 238518420
    //   258: ldc -1157457318
    //   260: iushr
    //   261: iconst_2
    //   262: ixor
    //   263: iadd
    //   264: swap
    //   265: goto -> 187
    //   268: goto -> 316
    //   271: iload #8
    //   273: ldc 208735726
    //   275: iadd
    //   276: ldc 942734924
    //   278: ixor
    //   279: ldc 338174378
    //   281: ixor
    //   282: ldc 1496550578
    //   284: iadd
    //   285: ldc 1103833712
    //   287: iadd
    //   288: ldc 1704891641
    //   290: isub
    //   291: lookupswitch default -> 373, -1100354238 -> 337, -68529415 -> 373
    //   316: bipush #50
    //   318: istore_1
    //   319: <illegal opcode> JNT : ()[Lyb;
    //   324: checkcast [Lyb;
    //   327: astore_2
    //   328: aload_2
    //   329: arraylength
    //   330: istore_3
    //   331: iconst_0
    //   332: istore #4
    //   334: goto -> 479
    //   337: aload_0
    //   338: iload_1
    //   339: bipush #50
    //   341: sipush #230
    //   344: aload_0
    //   345: <illegal opcode> JNT : (IIILjava/lang/Object;)Ljava/lang/Object;
    //   350: checkcast io
    //   353: putfield qjq : Lio;
    //   356: return
    //   357: ldc_w -1886177881
    //   360: ldc_w -1911984139
    //   363: iushr
    //   364: ldc_w -1734343827
    //   367: ixor
    //   368: istore #8
    //   370: goto -> 271
    //   373: iload #4
    //   375: iload_3
    //   376: if_icmpge -> 357
    //   379: aload_2
    //   380: iload #4
    //   382: aaload
    //   383: astore #5
    //   385: aload_0
    //   386: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   391: iload_1
    //   392: bipush #50
    //   394: sipush #230
    //   397: bipush #30
    //   399: aload #5
    //   401: aload_0
    //   402: <illegal opcode> JNT : (IIIILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   407: checkcast xx
    //   410: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   415: pop
    //   416: wide iinc #1 250
    //   422: iinc #4, 1
    //   425: goto -> 479
    //   428: astore_1
    //   429: iconst_0
    //   430: <illegal opcode> JNT : (I)V
    //   435: goto -> 316
    //   438: aload_0
    //   439: <illegal opcode> JNT : ()Lnet/minecraft/class_5250;
    //   444: invokespecial <init> : (Lnet/minecraft/class_2561;)V
    //   447: aload_0
    //   448: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   453: checkcast java/util/ArrayList
    //   456: putfield cvs : Ljava/util/List;
    //   459: aload_0
    //   460: aconst_null
    //   461: putfield ie : Ljava/lang/String;
    //   464: aload_0
    //   465: ldc2_w -1.0
    //   468: putfield ru : D
    //   471: aload_0
    //   472: aconst_null
    //   473: putfield bh : Ljava/lang/String;
    //   476: goto -> 3
    //   479: ldc_w -1387664388
    //   482: ldc_w -558740267
    //   485: ior
    //   486: ldc_w -1809776320
    //   489: ior
    //   490: ldc_w -568204984
    //   493: iand
    //   494: istore #8
    //   496: goto -> 271
    //   499: ldc_w 423317383
    //   502: istore #8
    //   504: goto -> 438
    // Exception table:
    //   from	to	target	type
    //   3	268	428	java/lang/Exception
  }
  
  public boolean jzm() {
    // Byte code:
    //   0: goto -> 97
    //   3: aload_1
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   9: ifeq -> 63
    //   12: aload_1
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   18: checkcast xx
    //   21: astore_2
    //   22: aload_2
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   28: ifeq -> 33
    //   31: iconst_1
    //   32: ireturn
    //   33: goto -> 78
    //   36: aload_0
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   47: astore_1
    //   48: goto -> 78
    //   51: aload_0
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)Lio;
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   62: ireturn
    //   63: ldc_w -1650715978
    //   66: ldc_w 161128796
    //   69: ishl
    //   70: ldc_w -1178055804
    //   73: ixor
    //   74: istore_3
    //   75: goto -> 104
    //   78: ldc_w 1558426962
    //   81: ldc_w 391359874
    //   84: imul
    //   85: ldc_w -1866727095
    //   88: ior
    //   89: ldc_w -1161957031
    //   92: iand
    //   93: istore_3
    //   94: goto -> 104
    //   97: ldc_w -1013815148
    //   100: istore_3
    //   101: goto -> 36
    //   104: iload_3
    //   105: ldc_w 1305115006
    //   108: iadd
    //   109: ldc_w 1860442242
    //   112: iadd
    //   113: ldc_w 673837215
    //   116: isub
    //   117: ldc_w 183487768
    //   120: ixor
    //   121: ldc_w 1752885564
    //   124: iadd
    //   125: ldc_w 1070833485
    //   128: isub
    //   129: lookupswitch default -> 3, -1924502548 -> 51, 2018912673 -> 3
  }
  
  public void chx(String paramString, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: aload_1
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   13: aload_0
    //   14: iload_2
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   20: aload_0
    //   21: iload_3
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   27: return
  }
  
  public void method_56131() {
    // Byte code:
    //   0: goto -> 20
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: return
    //   10: aload_0
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   16: ifnonnull -> 3
    //   19: return
    //   20: goto -> 10
  }
  
  public void method_25420(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   11: checkcast net/minecraft/class_310
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   19: ifnonnull -> 36
    //   22: aload_0
    //   23: aload_1
    //   24: iload_2
    //   25: iload_3
    //   26: fload #4
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIF)V
    //   33: goto -> 36
    //   36: return
  }
  
  public void method_25394(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 29
    //   3: if_icmpeq -> 242
    //   6: aload_0
    //   7: ldc_w 0.05
    //   10: <illegal opcode> JNT : ()Lgr;
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   20: ifeq -> 382
    //   23: sipush #200
    //   26: goto -> 223
    //   29: ldc_w 1953147723
    //   32: istore #5
    //   34: goto -> 37
    //   37: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   42: checkcast net/minecraft/class_310
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   50: aload_0
    //   51: if_acmpne -> 366
    //   54: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   59: checkcast fa
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   67: checkcast net/minecraft/class_437
    //   70: ifnull -> 156
    //   73: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   78: checkcast fa
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   86: checkcast net/minecraft/class_437
    //   89: aload_1
    //   90: iconst_0
    //   91: iconst_0
    //   92: fload #4
    //   94: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIF)V
    //   99: goto -> 156
    //   102: aload_0
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   108: ifnonnull -> 176
    //   111: aload_0
    //   112: iconst_0
    //   113: iconst_0
    //   114: iconst_0
    //   115: iconst_0
    //   116: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   121: checkcast pw
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;Lpw;)V
    //   129: goto -> 136
    //   132: iconst_0
    //   133: goto -> 3
    //   136: ldc_w -1181525207
    //   139: ldc_w -47160928
    //   142: ishl
    //   143: ldc_w 137021078
    //   146: ior
    //   147: ldc_w -914628649
    //   150: iand
    //   151: istore #5
    //   153: goto -> 261
    //   156: ldc_w -1049972337
    //   159: dup
    //   160: dup_x1
    //   161: ishr
    //   162: iand
    //   163: ldc_w 880848520
    //   166: ior
    //   167: ldc_w -1081802770
    //   170: iand
    //   171: istore #5
    //   173: goto -> 261
    //   176: ldc_w 2067501666
    //   179: ldc_w -1782561538
    //   182: ior
    //   183: ldc_w -846370848
    //   186: ixor
    //   187: istore #5
    //   189: goto -> 261
    //   192: aload_0
    //   193: iconst_0
    //   194: iconst_0
    //   195: iconst_0
    //   196: aload_0
    //   197: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   207: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   212: checkcast pw
    //   215: <illegal opcode> JNT : (Ljava/lang/Object;Lpw;)V
    //   220: goto -> 136
    //   223: aload_0
    //   224: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   229: <illegal opcode> JNT : (FILjava/lang/Object;)Lpw;
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;Lpw;)V
    //   239: goto -> 242
    //   242: ldc_w -2009199491
    //   245: dup
    //   246: ior
    //   247: ldc_w 1486186498
    //   250: ior
    //   251: ldc_w 1492642142
    //   254: iand
    //   255: istore #5
    //   257: goto -> 261
    //   260: return
    //   261: iload #5
    //   263: ldc_w 1169583354
    //   266: ixor
    //   267: ldc_w 1828998535
    //   270: iadd
    //   271: ldc_w 1321017247
    //   274: ixor
    //   275: ldc_w 1661149043
    //   278: iadd
    //   279: ldc_w 1856021469
    //   282: isub
    //   283: ldc_w 1880615308
    //   286: isub
    //   287: lookupswitch default -> 102, -1747934612 -> 102, -696913291 -> 260, -75910795 -> 336, 784516862 -> 192, 1224925118 -> 386
    //   336: aload_0
    //   337: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   342: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   347: <illegal opcode> JNT : ()Lgr;
    //   352: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   357: ifeq -> 132
    //   360: sipush #200
    //   363: goto -> 3
    //   366: ldc_w -400518888
    //   369: ldc_w -2097338389
    //   372: ishl
    //   373: ldc_w -290677097
    //   376: ixor
    //   377: istore #5
    //   379: goto -> 261
    //   382: iconst_0
    //   383: goto -> 223
    //   386: aload_0
    //   387: aload_1
    //   388: iload_2
    //   389: iload_3
    //   390: fload #4
    //   392: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIF)V
    //   397: goto -> 366
  }
  
  public void qpp(class_332 paramclass_332, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 810
    //   3: iload #19
    //   5: ldc_w 1648969267
    //   8: ixor
    //   9: ldc_w 936540130
    //   12: iadd
    //   13: ldc_w 2126380141
    //   16: iadd
    //   17: ldc_w 407239480
    //   20: iadd
    //   21: ldc_w 1752624058
    //   24: isub
    //   25: ldc_w 1384357726
    //   28: isub
    //   29: lookupswitch default -> 402, -2094319691 -> 402, 1082227547 -> 671, 1534921770 -> 87
    //   64: ldc_w 801061775
    //   67: ldc_w -64499022
    //   70: dup2
    //   71: iushr
    //   72: ishl
    //   73: iadd
    //   74: ldc_w 1189924947
    //   77: ior
    //   78: ldc_w -286404353
    //   81: iand
    //   82: istore #19
    //   84: goto -> 3
    //   87: aload_0
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;)Lio;
    //   93: aload #5
    //   95: iload_2
    //   96: iload_3
    //   97: fload #4
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIF)V
    //   104: aload_0
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;)Lio;
    //   110: iload_2
    //   111: i2d
    //   112: iload_3
    //   113: i2d
    //   114: fload #4
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;DDF)V
    //   121: aload_0
    //   122: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   127: ifnull -> 308
    //   130: aload_0
    //   131: aload #5
    //   133: aload_0
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   139: aload_0
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   145: i2d
    //   146: aload_0
    //   147: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   152: i2d
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DD)V
    //   158: aload_0
    //   159: aconst_null
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   165: goto -> 308
    //   168: <illegal opcode> JNT : ()Lmv;
    //   173: astore #5
    //   175: aload #5
    //   177: aload_1
    //   178: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   183: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   188: checkcast net/minecraft/class_310
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   196: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   201: istore #6
    //   203: iload_2
    //   204: iload #6
    //   206: imul
    //   207: istore_2
    //   208: iload_3
    //   209: iload #6
    //   211: imul
    //   212: istore_3
    //   213: aload_0
    //   214: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   219: ifnull -> 794
    //   222: aload_0
    //   223: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   228: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   233: ifle -> 794
    //   236: aload #5
    //   238: dconst_0
    //   239: dconst_0
    //   240: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   245: checkcast net/minecraft/class_310
    //   248: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   253: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   258: i2d
    //   259: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   264: checkcast net/minecraft/class_310
    //   267: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   272: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   277: i2d
    //   278: iconst_0
    //   279: iconst_0
    //   280: iconst_0
    //   281: aload_0
    //   282: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   287: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   292: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   297: checkcast pw
    //   300: <illegal opcode> JNT : (Ljava/lang/Object;DDDDLjava/lang/Object;)V
    //   305: goto -> 794
    //   308: ldc_w -959057835
    //   311: ldc_w 1762751567
    //   314: dup_x1
    //   315: isub
    //   316: imul
    //   317: ldc_w 218371381
    //   320: ior
    //   321: ldc_w 1560679797
    //   324: iand
    //   325: istore #19
    //   327: goto -> 3
    //   330: iconst_0
    //   331: goto -> 860
    //   334: swap
    //   335: ldc_w -374934636
    //   338: dup
    //   339: ishl
    //   340: ldc_w 960495623
    //   343: ixor
    //   344: dup2
    //   345: if_icmpge -> 818
    //   348: pop
    //   349: dup2
    //   350: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   355: bipush #44
    //   357: ixor
    //   358: bipush #61
    //   360: iadd
    //   361: bipush #119
    //   363: iadd
    //   364: bipush #102
    //   366: ixor
    //   367: sipush #155
    //   370: isub
    //   371: i2c
    //   372: dup
    //   373: dup2_x2
    //   374: pop2
    //   375: dup2_x2
    //   376: dup2_x1
    //   377: pop2
    //   378: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   383: pop
    //   384: ldc_w -1138741306
    //   387: ldc_w 1453603161
    //   390: ior
    //   391: iconst_0
    //   392: ior
    //   393: ldc_w 32769
    //   396: iand
    //   397: iadd
    //   398: swap
    //   399: goto -> 334
    //   402: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   407: checkcast net/minecraft/class_310
    //   410: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   415: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   420: istore #7
    //   422: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   427: checkcast net/minecraft/class_310
    //   430: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   440: istore #8
    //   442: sipush #160
    //   445: istore #9
    //   447: bipush #36
    //   449: istore #10
    //   451: iload #7
    //   453: iload #9
    //   455: isub
    //   456: iconst_2
    //   457: idiv
    //   458: istore #11
    //   460: iload #8
    //   462: bipush #52
    //   464: isub
    //   465: istore #12
    //   467: iload_2
    //   468: iload #11
    //   470: if_icmplt -> 330
    //   473: iload_2
    //   474: iload #11
    //   476: iload #9
    //   478: iadd
    //   479: if_icmpge -> 330
    //   482: iload_3
    //   483: iload #12
    //   485: if_icmplt -> 330
    //   488: iload_3
    //   489: iload #12
    //   491: iload #10
    //   493: iadd
    //   494: if_icmpge -> 330
    //   497: iconst_1
    //   498: goto -> 860
    //   501: astore #14
    //   503: aload #5
    //   505: aload #14
    //   507: iload #11
    //   509: i2d
    //   510: iload #12
    //   512: i2d
    //   513: iload #11
    //   515: iload #9
    //   517: iadd
    //   518: i2d
    //   519: iload #12
    //   521: iload #10
    //   523: iadd
    //   524: i2d
    //   525: ldc2_w 7.0
    //   528: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDD)V
    //   533: aload #5
    //   535: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   540: dstore #15
    //   542: aload #5
    //   544: ldc_w 1123149568
    //   547: ldc_w -1736119410
    //   550: swap
    //   551: ixor
    //   552: ldc_w -629863282
    //   555: ixor
    //   556: ldc_w '('
    //   559: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   564: checkcast java/lang/StringBuilder
    //   567: goto -> 334
    //   570: bipush #28
    //   572: bipush #28
    //   574: bipush #38
    //   576: sipush #215
    //   579: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   584: checkcast pw
    //   587: goto -> 501
    //   590: swap
    //   591: ldc_w -442325175
    //   594: ldc_w 337667469
    //   597: imul
    //   598: ldc_w 1135996978
    //   601: ixor
    //   602: dup2
    //   603: if_icmpge -> 738
    //   606: pop
    //   607: dup2
    //   608: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   613: dup
    //   614: ldc_w 65535
    //   617: iand
    //   618: iconst_0
    //   619: ishr
    //   620: swap
    //   621: bipush #16
    //   623: ishl
    //   624: ior
    //   625: sipush #175
    //   628: ixor
    //   629: bipush #6
    //   631: isub
    //   632: sipush #237
    //   635: isub
    //   636: sipush #162
    //   639: iadd
    //   640: i2c
    //   641: dup
    //   642: dup2_x2
    //   643: pop2
    //   644: dup2_x2
    //   645: dup2_x1
    //   646: pop2
    //   647: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   652: pop
    //   653: ldc_w 1522673175
    //   656: ldc_w 647064719
    //   659: dup_x1
    //   660: ior
    //   661: ior
    //   662: ldc_w 2127785630
    //   665: ixor
    //   666: iadd
    //   667: swap
    //   668: goto -> 590
    //   671: aload #7
    //   673: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   678: ifeq -> 722
    //   681: aload #7
    //   683: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   688: checkcast xx
    //   691: astore #8
    //   693: aload #8
    //   695: aload #5
    //   697: iload_2
    //   698: iload_3
    //   699: fload #4
    //   701: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIF)V
    //   706: aload #8
    //   708: iload_2
    //   709: i2d
    //   710: iload_3
    //   711: i2d
    //   712: fload #4
    //   714: <illegal opcode> JNT : (Ljava/lang/Object;DDF)V
    //   719: goto -> 64
    //   722: ldc_w -193487453
    //   725: ldc_w 532898021
    //   728: ishr
    //   729: ldc_w -632562331
    //   732: ixor
    //   733: istore #19
    //   735: goto -> 3
    //   738: pop2
    //   739: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   744: iload #11
    //   746: iload #9
    //   748: iconst_2
    //   749: idiv
    //   750: iadd
    //   751: iconst_3
    //   752: isub
    //   753: i2d
    //   754: dload #17
    //   756: ldc2_w 2.0
    //   759: ddiv
    //   760: dsub
    //   761: iload #12
    //   763: i2d
    //   764: iload #10
    //   766: i2d
    //   767: dload #15
    //   769: dsub
    //   770: ldc2_w 2.0
    //   773: ddiv
    //   774: dadd
    //   775: <illegal opcode> JNT : ()Lpw;
    //   780: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   785: pop2
    //   786: aload #5
    //   788: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   793: return
    //   794: aload_0
    //   795: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   800: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   805: astore #7
    //   807: goto -> 64
    //   810: ldc_w 50863555
    //   813: istore #19
    //   815: goto -> 168
    //   818: pop2
    //   819: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   824: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   829: dstore #17
    //   831: aload #5
    //   833: ldc_w 781516621
    //   836: ldc_w 1903314503
    //   839: iushr
    //   840: iconst_0
    //   841: ior
    //   842: ldc_w 1503675904
    //   845: iand
    //   846: ldc_w ';ok'
    //   849: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   854: checkcast java/lang/StringBuilder
    //   857: goto -> 590
    //   860: istore #13
    //   862: iload #13
    //   864: ifeq -> 570
    //   867: bipush #60
    //   869: bipush #60
    //   871: bipush #80
    //   873: sipush #240
    //   876: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   881: checkcast pw
    //   884: goto -> 501
  }
  
  public boolean method_25404(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 146
    //   3: ldc_w 304093500
    //   6: ldc_w -1515116808
    //   9: iand
    //   10: ldc_w 1626056753
    //   13: ixor
    //   14: istore #4
    //   16: goto -> 19
    //   19: iload #4
    //   21: ldc_w 1398763141
    //   24: iadd
    //   25: ldc_w 1157789384
    //   28: iadd
    //   29: ldc_w 1045796505
    //   32: ixor
    //   33: ldc_w 211361357
    //   36: ixor
    //   37: ldc_w 1018697888
    //   40: iadd
    //   41: ldc_w 1420598193
    //   44: iadd
    //   45: lookupswitch default -> 72, -1937187170 -> 154, 1564850643 -> 72
    //   72: aload_2
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   78: ifeq -> 101
    //   81: aload_2
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   87: checkcast xx
    //   90: astore_3
    //   91: aload_3
    //   92: aload_1
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   98: goto -> 3
    //   101: ldc_w -1217227124
    //   104: dup
    //   105: ishr
    //   106: ldc_w 805743948
    //   109: ior
    //   110: ldc_w 830913996
    //   113: iand
    //   114: istore #4
    //   116: goto -> 19
    //   119: aload_0
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)Lio;
    //   125: aload_1
    //   126: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   131: aload_0
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   137: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   142: astore_2
    //   143: goto -> 3
    //   146: ldc_w -786438777
    //   149: istore #4
    //   151: goto -> 119
    //   154: aload_0
    //   155: aload_1
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   161: ireturn
  }
  
  public boolean method_25400(class_11905 paramclass_11905) {
    // Byte code:
    //   0: goto -> 23
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lio;
    //   9: aload_1
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   15: aload_0
    //   16: aload_1
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   22: ireturn
    //   23: goto -> 3
  }
  
  public boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 3
    //   3: ldc_w -2089175638
    //   6: istore #11
    //   8: goto -> 173
    //   11: aload_0
    //   12: aload_1
    //   13: iload_2
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)Z
    //   19: ireturn
    //   20: ldc_w -2044663523
    //   23: ldc_w -1240789455
    //   26: ior
    //   27: ldc_w 1580771868
    //   30: ixor
    //   31: istore #11
    //   33: goto -> 36
    //   36: iload #11
    //   38: ldc_w 133774985
    //   41: ixor
    //   42: ldc_w 763816085
    //   45: isub
    //   46: ldc_w 238498667
    //   49: isub
    //   50: ldc_w 2031777247
    //   53: ixor
    //   54: ldc_w 132038505
    //   57: ixor
    //   58: ldc_w 1880668737
    //   61: ixor
    //   62: lookupswitch default -> 88, -1158664353 -> 11, 238569666 -> 88
    //   88: aload #5
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   95: ifeq -> 20
    //   98: aload #5
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   105: checkcast xx
    //   108: astore #6
    //   110: aload #6
    //   112: aload #4
    //   114: iload_2
    //   115: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   120: goto -> 123
    //   123: ldc_w 1628813265
    //   126: ldc_w 1465609267
    //   129: iadd
    //   130: ldc_w 51014328
    //   133: ior
    //   134: ldc_w 1004501756
    //   137: iand
    //   138: istore #11
    //   140: goto -> 36
    //   143: aload_0
    //   144: <illegal opcode> JNT : (Ljava/lang/Object;)Lio;
    //   149: aload #4
    //   151: iload_2
    //   152: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   157: aload_0
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   163: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   168: astore #5
    //   170: goto -> 123
    //   173: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   178: checkcast net/minecraft/class_310
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   191: istore_3
    //   192: aload_1
    //   193: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   198: iload_3
    //   199: i2d
    //   200: dmul
    //   201: aload_1
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   207: iload_3
    //   208: i2d
    //   209: dmul
    //   210: aload_1
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_11910;
    //   216: <illegal opcode> JNT : (DDLjava/lang/Object;)Ljava/lang/Object;
    //   221: checkcast net/minecraft/class_11909
    //   224: astore #4
    //   226: aload_1
    //   227: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   232: ifne -> 143
    //   235: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   240: checkcast net/minecraft/class_310
    //   243: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   248: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   253: istore #5
    //   255: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   260: checkcast net/minecraft/class_310
    //   263: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   268: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   273: istore #6
    //   275: sipush #160
    //   278: istore #7
    //   280: bipush #36
    //   282: istore #8
    //   284: iload #5
    //   286: iload #7
    //   288: isub
    //   289: iconst_2
    //   290: idiv
    //   291: istore #9
    //   293: iload #6
    //   295: bipush #52
    //   297: isub
    //   298: istore #10
    //   300: aload #4
    //   302: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   307: iload #9
    //   309: i2d
    //   310: dcmpl
    //   311: iflt -> 143
    //   314: aload #4
    //   316: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   321: iload #9
    //   323: iload #7
    //   325: iadd
    //   326: i2d
    //   327: dcmpg
    //   328: ifge -> 143
    //   331: aload #4
    //   333: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   338: iload #10
    //   340: i2d
    //   341: dcmpl
    //   342: iflt -> 143
    //   345: aload #4
    //   347: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   352: iload #10
    //   354: iload #8
    //   356: iadd
    //   357: i2d
    //   358: dcmpg
    //   359: ifge -> 143
    //   362: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   367: checkcast net/minecraft/class_310
    //   370: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   375: checkcast nki
    //   378: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   383: aload_0
    //   384: aload_1
    //   385: iload_2
    //   386: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)Z
    //   391: ireturn
  }
  
  public boolean method_25403(class_11909 paramclass_11909, double paramDouble1, double paramDouble2) {
    // Byte code:
    //   0: goto -> 201
    //   3: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   8: checkcast net/minecraft/class_310
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   21: istore #6
    //   23: aload_1
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   29: iload #6
    //   31: i2d
    //   32: dmul
    //   33: aload_1
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   39: iload #6
    //   41: i2d
    //   42: dmul
    //   43: aload_1
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_11910;
    //   49: <illegal opcode> JNT : (DDLjava/lang/Object;)Ljava/lang/Object;
    //   54: checkcast net/minecraft/class_11909
    //   57: astore #7
    //   59: aload_0
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Lio;
    //   65: aload #7
    //   67: dload_2
    //   68: dload #4
    //   70: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DD)V
    //   75: aload_0
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   86: astore #8
    //   88: goto -> 209
    //   91: iload #10
    //   93: ldc_w 1484820306
    //   96: ixor
    //   97: ldc_w 595933232
    //   100: iadd
    //   101: ldc_w 1086932875
    //   104: iadd
    //   105: ldc_w 1874945159
    //   108: ixor
    //   109: ldc_w 1216748513
    //   112: iadd
    //   113: ldc_w 80095892
    //   116: iadd
    //   117: lookupswitch default -> 223, -1583574666 -> 144, 2096055678 -> 223
    //   144: aload #8
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   151: ifeq -> 181
    //   154: aload #8
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   161: checkcast xx
    //   164: astore #9
    //   166: aload #9
    //   168: aload #7
    //   170: dload_2
    //   171: dload #4
    //   173: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DD)V
    //   178: goto -> 209
    //   181: ldc_w 1316655710
    //   184: ldc_w 1600388751
    //   187: ishl
    //   188: ldc_w -2070571903
    //   191: ior
    //   192: ldc_w -1227489807
    //   195: iand
    //   196: istore #10
    //   198: goto -> 91
    //   201: ldc_w -1236735096
    //   204: istore #10
    //   206: goto -> 3
    //   209: ldc_w 945593285
    //   212: dup
    //   213: iadd
    //   214: ldc_w -8710381
    //   217: ixor
    //   218: istore #10
    //   220: goto -> 91
    //   223: aload_0
    //   224: aload_1
    //   225: dload_2
    //   226: dload #4
    //   228: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DD)Z
    //   233: ireturn
  }
  
  public boolean method_25401(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4) {
    // Byte code:
    //   0: goto -> 214
    //   3: ldc_w 509860974
    //   6: ldc_w -1133548014
    //   9: dup_x1
    //   10: ior
    //   11: iushr
    //   12: ldc_w 1348403703
    //   15: ixor
    //   16: istore #12
    //   18: goto -> 59
    //   21: aload #10
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   28: ifeq -> 112
    //   31: aload #10
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   38: checkcast xx
    //   41: astore #11
    //   43: aload #11
    //   45: dload_1
    //   46: dload_3
    //   47: dload #5
    //   49: dload #7
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)V
    //   56: goto -> 3
    //   59: iload #12
    //   61: ldc_w 146750810
    //   64: iadd
    //   65: ldc_w 1714121786
    //   68: ixor
    //   69: ldc_w 745796404
    //   72: ixor
    //   73: ldc_w 8615927
    //   76: ixor
    //   77: ldc_w 1838781731
    //   80: iadd
    //   81: ldc_w 1051443262
    //   84: iadd
    //   85: lookupswitch default -> 193, -1073009385 -> 21, 416134674 -> 193
    //   112: ldc_w -77528003
    //   115: ldc_w 571797679
    //   118: ishr
    //   119: ldc_w -496255956
    //   122: ixor
    //   123: istore #12
    //   125: goto -> 59
    //   128: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   133: checkcast net/minecraft/class_310
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   146: istore #9
    //   148: dload_1
    //   149: iload #9
    //   151: i2d
    //   152: dmul
    //   153: dstore_1
    //   154: dload_3
    //   155: iload #9
    //   157: i2d
    //   158: dmul
    //   159: dstore_3
    //   160: aload_0
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)Lio;
    //   166: dload_1
    //   167: dload_3
    //   168: dload #5
    //   170: dload #7
    //   172: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)V
    //   177: aload_0
    //   178: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   183: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   188: astore #10
    //   190: goto -> 3
    //   193: aload_0
    //   194: dload_1
    //   195: iload #9
    //   197: i2d
    //   198: ddiv
    //   199: dload_3
    //   200: iload #9
    //   202: i2d
    //   203: ddiv
    //   204: dload #5
    //   206: dload #7
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Z
    //   213: ireturn
    //   214: ldc_w -742717410
    //   217: istore #12
    //   219: goto -> 128
  }
  
  public boolean method_25421() {
    return false;
  }
  
  public void method_25419() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   11: checkcast fa
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Lnc;
    //   19: ldc_w izs
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lusf;
    //   27: checkcast izs
    //   30: iconst_0
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   36: aload_0
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   42: return
  }
  
  public void hgo() {
    // Byte code:
    //   0: goto -> 66
    //   3: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   8: checkcast net/minecraft/class_310
    //   11: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   16: checkcast fa
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   24: checkcast net/minecraft/class_437
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   32: aload_0
    //   33: aconst_null
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;Lpw;)V
    //   39: aload_0
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)Lio;
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   50: aload_0
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   61: astore_1
    //   62: goto -> 120
    //   65: return
    //   66: ldc_w 878133248
    //   69: istore_3
    //   70: goto -> 3
    //   73: aload_1
    //   74: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   79: ifeq -> 101
    //   82: aload_1
    //   83: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   88: checkcast xx
    //   91: astore_2
    //   92: aload_2
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   98: goto -> 120
    //   101: ldc_w -900975430
    //   104: ldc_w 1149810451
    //   107: ishr
    //   108: ldc_w 579601588
    //   111: ior
    //   112: ldc_w -275972684
    //   115: iand
    //   116: istore_3
    //   117: goto -> 135
    //   120: ldc_w 1969499361
    //   123: dup
    //   124: dup
    //   125: imul
    //   126: ishl
    //   127: ldc_w -1345308037
    //   130: ixor
    //   131: istore_3
    //   132: goto -> 135
    //   135: iload_3
    //   136: ldc_w 1595847963
    //   139: iadd
    //   140: ldc_w 733435015
    //   143: isub
    //   144: ldc_w 523721208
    //   147: iadd
    //   148: ldc_w 860697412
    //   151: iadd
    //   152: ldc_w 653249332
    //   155: ixor
    //   156: ldc_w 551953923
    //   159: isub
    //   160: lookupswitch default -> 73, -855280454 -> 73, 850459309 -> 65
  }
  
  public boolean method_25406(class_11909 paramclass_11909) {
    // Byte code:
    //   0: goto -> 217
    //   3: iload #6
    //   5: ldc_w 1165925215
    //   8: isub
    //   9: ldc_w 1440644456
    //   12: iadd
    //   13: ldc_w 1258192758
    //   16: isub
    //   17: ldc_w 1994821305
    //   20: isub
    //   21: ldc_w 2140192791
    //   24: ixor
    //   25: ldc_w 1143125671
    //   28: isub
    //   29: lookupswitch default -> 56, -991237694 -> 56, 907104585 -> 209
    //   56: aload #4
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   63: ifeq -> 187
    //   66: aload #4
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   73: checkcast xx
    //   76: astore #5
    //   78: aload #5
    //   80: aload_3
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   86: goto -> 89
    //   89: ldc_w 1449302315
    //   92: ldc_w -40389579
    //   95: dup_x1
    //   96: ior
    //   97: ior
    //   98: ldc_w -673893989
    //   101: ixor
    //   102: istore #6
    //   104: goto -> 3
    //   107: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   112: checkcast net/minecraft/class_310
    //   115: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   125: istore_2
    //   126: aload_1
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   132: iload_2
    //   133: i2d
    //   134: dmul
    //   135: aload_1
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   141: iload_2
    //   142: i2d
    //   143: dmul
    //   144: aload_1
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_11910;
    //   150: <illegal opcode> JNT : (DDLjava/lang/Object;)Ljava/lang/Object;
    //   155: checkcast net/minecraft/class_11909
    //   158: astore_3
    //   159: aload_0
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;)Lio;
    //   165: aload_3
    //   166: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   171: aload_0
    //   172: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   177: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   182: astore #4
    //   184: goto -> 89
    //   187: ldc_w -1855393226
    //   190: dup
    //   191: ldc_w -850878522
    //   194: ixor
    //   195: iadd
    //   196: ldc_w -1776249847
    //   199: ior
    //   200: ldc_w -1220807603
    //   203: iand
    //   204: istore #6
    //   206: goto -> 3
    //   209: aload_0
    //   210: aload_1
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   216: ireturn
    //   217: ldc_w -1490006995
    //   220: istore #6
    //   222: goto -> 107
  }
  
  public void ucu(mv parammv, String paramString, double paramDouble1, double paramDouble2) {
    // Byte code:
    //   0: goto -> 52
    //   3: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   8: checkcast net/minecraft/class_310
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1041;
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   21: istore #9
    //   23: dload_3
    //   24: dload #7
    //   26: dadd
    //   27: ldc2_w 10.0
    //   30: dadd
    //   31: iload #9
    //   33: i2d
    //   34: dcmpl
    //   35: ifle -> 160
    //   38: iload #9
    //   40: i2d
    //   41: dload #7
    //   43: dsub
    //   44: ldc2_w 10.0
    //   47: dsub
    //   48: dstore_3
    //   49: goto -> 160
    //   52: ldc_w 1231956630
    //   55: istore #10
    //   57: goto -> 316
    //   60: aload_2
    //   61: aload_0
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   72: ifeq -> 280
    //   75: aload_0
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   81: ldc2_w -1.0
    //   84: dcmpl
    //   85: ifeq -> 280
    //   88: aload_0
    //   89: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   94: dstore #7
    //   96: goto -> 3
    //   99: iload #10
    //   101: ldc_w 217487492
    //   104: iadd
    //   105: ldc_w 128474918
    //   108: isub
    //   109: ldc_w 1929052390
    //   112: isub
    //   113: ldc_w 554977238
    //   116: iadd
    //   117: ldc_w 759893207
    //   120: ixor
    //   121: ldc_w 1391438893
    //   124: iadd
    //   125: lookupswitch default -> 237, -901122394 -> 237, -356773125 -> 60, 923261946 -> 315
    //   160: aload_1
    //   161: bipush #40
    //   163: bipush #40
    //   165: bipush #40
    //   167: sipush #200
    //   170: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   175: checkcast pw
    //   178: dload_3
    //   179: ldc2_w 5.0
    //   182: dsub
    //   183: dload #5
    //   185: ldc2_w 5.0
    //   188: dsub
    //   189: dload_3
    //   190: dload #7
    //   192: dadd
    //   193: ldc2_w 5.0
    //   196: dadd
    //   197: dload #5
    //   199: ldc2_w 15.0
    //   202: dadd
    //   203: ldc2_w 6.0
    //   206: ldc2_w 6.0
    //   209: ldc2_w 6.0
    //   212: ldc2_w 6.0
    //   215: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   220: aload_1
    //   221: aload_2
    //   222: dload_3
    //   223: dload #5
    //   225: <illegal opcode> JNT : ()Lpw;
    //   230: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   235: pop2
    //   236: return
    //   237: aload_1
    //   238: aload_2
    //   239: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   244: dstore #7
    //   246: aload_0
    //   247: aload_2
    //   248: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   253: aload_0
    //   254: dload #7
    //   256: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   261: goto -> 3
    //   264: ldc_w 1032687244
    //   267: ldc_w -1900495010
    //   270: iand
    //   271: ldc_w 194471879
    //   274: ixor
    //   275: istore #10
    //   277: goto -> 99
    //   280: ldc_w 224597823
    //   283: ldc_w 560272062
    //   286: dup2
    //   287: iadd
    //   288: ishl
    //   289: iadd
    //   290: ldc_w 1808453983
    //   293: ixor
    //   294: istore #10
    //   296: goto -> 99
    //   299: ldc_w -2107658300
    //   302: ldc_w -298889198
    //   305: ior
    //   306: ldc_w -74162918
    //   309: ixor
    //   310: istore #10
    //   312: goto -> 99
    //   315: return
    //   316: aload_2
    //   317: ifnull -> 299
    //   320: aload_2
    //   321: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   326: ifne -> 264
    //   329: goto -> 299
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 462
    //   3: ldc_w -1178299217
    //   6: dup2
    //   7: ixor
    //   8: goto -> 668
    //   11: ishl
    //   12: ior
    //   13: goto -> 481
    //   16: dup
    //   17: goto -> 294
    //   20: sipush #211
    //   23: goto -> 926
    //   26: ldc_w 648583641
    //   29: goto -> 447
    //   32: new java/lang/UnsupportedOperationException
    //   35: dup
    //   36: ldc_w 'Unsupported handle type!'
    //   39: invokespecial <init> : (Ljava/lang/String;)V
    //   42: athrow
    //   43: dup2
    //   44: invokevirtual charAt : (I)C
    //   47: goto -> 59
    //   50: pop
    //   51: goto -> 1192
    //   54: swap
    //   55: aastore
    //   56: goto -> 1130
    //   59: bipush #31
    //   61: iadd
    //   62: goto -> 106
    //   65: aload_0
    //   66: aload #7
    //   68: aload #5
    //   70: aload #6
    //   72: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   75: goto -> 426
    //   78: ldc_w 1049938718
    //   81: goto -> 1141
    //   84: ldc_w -950100932
    //   87: goto -> 1207
    //   90: ishr
    //   91: swap
    //   92: iconst_0
    //   93: goto -> 529
    //   96: isub
    //   97: goto -> 864
    //   100: ldc_w 381298415
    //   103: goto -> 1322
    //   106: bipush #18
    //   108: ixor
    //   109: goto -> 1099
    //   112: swap
    //   113: dup
    //   114: invokevirtual length : ()I
    //   117: swap
    //   118: dup_x2
    //   119: pop
    //   120: goto -> 276
    //   123: ldc_w 419427508
    //   126: goto -> 1245
    //   129: pop2
    //   130: invokevirtual toString : ()Ljava/lang/String;
    //   133: astore #5
    //   135: aload_3
    //   136: iconst_2
    //   137: aaload
    //   138: checkcast java/lang/String
    //   141: new java/lang/StringBuilder
    //   144: dup
    //   145: dup2_x1
    //   146: pop2
    //   147: invokespecial <init> : (Ljava/lang/String;)V
    //   150: ldc_w 1527801203
    //   153: goto -> 847
    //   156: ixor
    //   157: goto -> 734
    //   160: ishr
    //   161: swap
    //   162: bipush #13
    //   164: goto -> 1360
    //   167: ldc_w 464023796
    //   170: goto -> 156
    //   173: bipush #10
    //   175: goto -> 225
    //   178: dup
    //   179: ldc_w 65528
    //   182: goto -> 1015
    //   185: ior
    //   186: goto -> 1202
    //   189: iadd
    //   190: goto -> 911
    //   193: aload_3
    //   194: iconst_0
    //   195: aaload
    //   196: checkcast java/lang/Integer
    //   199: invokevirtual intValue : ()I
    //   202: istore #4
    //   204: aload_3
    //   205: iconst_1
    //   206: aaload
    //   207: checkcast java/lang/String
    //   210: new java/lang/StringBuilder
    //   213: dup
    //   214: dup2_x1
    //   215: pop2
    //   216: invokespecial <init> : (Ljava/lang/String;)V
    //   219: ldc_w 1042608550
    //   222: goto -> 341
    //   225: ishr
    //   226: swap
    //   227: bipush #6
    //   229: goto -> 765
    //   232: ldc_w 64512
    //   235: iand
    //   236: goto -> 471
    //   239: ishl
    //   240: goto -> 347
    //   243: pop
    //   244: goto -> 684
    //   247: ixor
    //   248: goto -> 422
    //   251: ldc_w 2009538112
    //   254: goto -> 987
    //   257: dup
    //   258: goto -> 1162
    //   261: iand
    //   262: goto -> 853
    //   265: swap
    //   266: dup
    //   267: invokevirtual length : ()I
    //   270: swap
    //   271: dup_x2
    //   272: pop
    //   273: goto -> 1145
    //   276: dup2
    //   277: goto -> 858
    //   280: dup
    //   281: goto -> 581
    //   284: ldc_w 700394741
    //   287: goto -> 1063
    //   290: iadd
    //   291: goto -> 1354
    //   294: dup2_x2
    //   295: pop2
    //   296: dup2_x2
    //   297: dup2_x1
    //   298: pop2
    //   299: invokevirtual setCharAt : (IC)V
    //   302: goto -> 1122
    //   305: ldc_w 126523129
    //   308: goto -> 843
    //   311: bipush #111
    //   313: goto -> 1168
    //   316: ldc_w -671383889
    //   319: goto -> 284
    //   322: ixor
    //   323: goto -> 112
    //   326: bipush #13
    //   328: goto -> 1172
    //   331: i2c
    //   332: goto -> 16
    //   335: ldc_w 648583641
    //   338: goto -> 1028
    //   341: ldc_w 1520914575
    //   344: goto -> 1182
    //   347: ior
    //   348: goto -> 740
    //   351: iadd
    //   352: goto -> 280
    //   355: swap
    //   356: bipush #6
    //   358: ishl
    //   359: goto -> 700
    //   362: iand
    //   363: goto -> 486
    //   366: pop2
    //   367: invokevirtual toString : ()Ljava/lang/String;
    //   370: iconst_0
    //   371: ldc vp
    //   373: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   376: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   379: astore #7
    //   381: iload #4
    //   383: goto -> 1302
    //   386: bipush #7
    //   388: goto -> 1298
    //   391: ldc_w 356741220
    //   394: goto -> 247
    //   397: isub
    //   398: goto -> 311
    //   401: pop
    //   402: goto -> 193
    //   405: ldc_w 1807387377
    //   408: goto -> 1330
    //   411: bipush #83
    //   413: ixor
    //   414: goto -> 386
    //   417: bipush #121
    //   419: goto -> 351
    //   422: iadd
    //   423: goto -> 1199
    //   426: dup
    //   427: getstatic vp.dge : [Ljava/lang/invoke/MethodHandle;
    //   430: swap
    //   431: iload #10
    //   433: goto -> 251
    //   436: sipush #253
    //   439: goto -> 745
    //   442: bipush #89
    //   444: goto -> 607
    //   447: iadd
    //   448: goto -> 920
    //   451: isub
    //   452: goto -> 100
    //   455: ishr
    //   456: swap
    //   457: bipush #10
    //   459: goto -> 1137
    //   462: goto -> 1217
    //   465: ldc_w 438864400
    //   468: goto -> 451
    //   471: bipush #10
    //   473: ishr
    //   474: goto -> 355
    //   477: i2c
    //   478: goto -> 1043
    //   481: iconst_4
    //   482: ixor
    //   483: goto -> 981
    //   486: bipush #16
    //   488: goto -> 1116
    //   491: swap
    //   492: dup
    //   493: invokevirtual length : ()I
    //   496: swap
    //   497: dup_x2
    //   498: pop
    //   499: goto -> 870
    //   502: dup
    //   503: goto -> 1024
    //   506: ldc_w 419427508
    //   509: goto -> 571
    //   512: ixor
    //   513: goto -> 265
    //   516: iadd
    //   517: goto -> 465
    //   520: ishl
    //   521: ior
    //   522: goto -> 1155
    //   525: dup
    //   526: goto -> 891
    //   529: ishl
    //   530: ior
    //   531: goto -> 178
    //   534: dup
    //   535: dup2_x2
    //   536: pop2
    //   537: dup2_x2
    //   538: dup2_x1
    //   539: pop2
    //   540: invokevirtual setCharAt : (IC)V
    //   543: goto -> 243
    //   546: iand
    //   547: iconst_1
    //   548: goto -> 1315
    //   551: iadd
    //   552: goto -> 1109
    //   555: if_icmpge -> 1259
    //   558: goto -> 1126
    //   561: iadd
    //   562: goto -> 1106
    //   565: sipush #171
    //   568: goto -> 1086
    //   571: iadd
    //   572: goto -> 837
    //   575: ldc_w 148871
    //   578: goto -> 512
    //   581: ldc 65472
    //   583: goto -> 261
    //   586: ldc_w 1194901299
    //   589: goto -> 1346
    //   592: ior
    //   593: goto -> 1149
    //   596: dup
    //   597: ldc_w 64512
    //   600: goto -> 724
    //   603: aaload
    //   604: goto -> 820
    //   607: ixor
    //   608: goto -> 477
    //   611: dup2
    //   612: invokevirtual charAt : (I)C
    //   615: goto -> 644
    //   618: ixor
    //   619: goto -> 565
    //   622: getstatic vp.dge : [Ljava/lang/invoke/MethodHandle;
    //   625: iload #10
    //   627: goto -> 827
    //   630: isub
    //   631: goto -> 326
    //   634: ldc_w 1452407911
    //   637: goto -> 696
    //   640: iconst_1
    //   641: goto -> 1255
    //   644: dup
    //   645: goto -> 232
    //   648: ldc_w 126523129
    //   651: goto -> 887
    //   654: ixor
    //   655: goto -> 491
    //   658: iand
    //   659: goto -> 561
    //   662: ldc_w 335013685
    //   665: goto -> 96
    //   668: imul
    //   669: imul
    //   670: goto -> 934
    //   673: if_icmpge -> 366
    //   676: goto -> 1055
    //   679: bipush #6
    //   681: goto -> 1308
    //   684: ldc_w 348653313
    //   687: goto -> 3
    //   690: ldc_w 1529414194
    //   693: goto -> 654
    //   696: ixor
    //   697: goto -> 662
    //   700: ior
    //   701: goto -> 257
    //   704: iadd
    //   705: goto -> 123
    //   708: dup
    //   709: iconst_0
    //   710: goto -> 749
    //   713: ishr
    //   714: swap
    //   715: bipush #6
    //   717: goto -> 520
    //   720: iand
    //   721: goto -> 173
    //   724: iand
    //   725: bipush #10
    //   727: goto -> 713
    //   730: ixor
    //   731: goto -> 690
    //   734: ldc_w 1748419906
    //   737: goto -> 973
    //   740: bipush #115
    //   742: goto -> 189
    //   745: ixor
    //   746: goto -> 417
    //   749: iand
    //   750: bipush #16
    //   752: goto -> 90
    //   755: astore_0
    //   756: new java/lang/invoke/MutableCallSite
    //   759: dup
    //   760: aload_0
    //   761: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   764: areturn
    //   765: ishl
    //   766: goto -> 592
    //   769: lookupswitch default -> 32, 638906331 -> 896, 842276034 -> 1032, 1029290222 -> 941, 1485459960 -> 941, 1538166632 -> 65
    //   820: dup
    //   821: ifnonnull -> 426
    //   824: goto -> 401
    //   827: ldc_w 2009538112
    //   830: goto -> 704
    //   833: ixor
    //   834: goto -> 954
    //   837: ldc_w 1194901299
    //   840: goto -> 1067
    //   843: isub
    //   844: goto -> 335
    //   847: ldc_w 1926136755
    //   850: goto -> 874
    //   853: bipush #6
    //   855: goto -> 455
    //   858: if_icmpge -> 129
    //   861: goto -> 50
    //   864: ldc_w 1307744032
    //   867: goto -> 977
    //   870: dup2
    //   871: goto -> 555
    //   874: ldc_w -1634070007
    //   877: ishr
    //   878: goto -> 730
    //   881: ldc_w 1151258624
    //   884: goto -> 1082
    //   887: isub
    //   888: goto -> 26
    //   891: ldc 65472
    //   893: goto -> 930
    //   896: aload_0
    //   897: aload #7
    //   899: aload #5
    //   901: aload #6
    //   903: ldc vp
    //   905: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   908: goto -> 426
    //   911: bipush #25
    //   913: goto -> 630
    //   916: ishl
    //   917: goto -> 1090
    //   920: ldc_w 1439315913
    //   923: goto -> 1237
    //   926: ixor
    //   927: goto -> 442
    //   930: iand
    //   931: goto -> 679
    //   934: ldc_w -132830733
    //   937: ixor
    //   938: goto -> 551
    //   941: aload_0
    //   942: aload #7
    //   944: aload #5
    //   946: aload #6
    //   948: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   951: goto -> 426
    //   954: ldc_w 1748419906
    //   957: goto -> 1059
    //   960: sipush #165
    //   963: ixor
    //   964: goto -> 1350
    //   967: ldc_w 297863745
    //   970: goto -> 658
    //   973: iadd
    //   974: goto -> 648
    //   977: iadd
    //   978: goto -> 1003
    //   981: bipush #92
    //   983: iadd
    //   984: goto -> 596
    //   987: iadd
    //   988: goto -> 506
    //   991: iushr
    //   992: goto -> 575
    //   995: isub
    //   996: goto -> 1334
    //   999: iadd
    //   1000: goto -> 603
    //   1003: ldc_w 1989351950
    //   1006: goto -> 290
    //   1009: ldc_w 2114077563
    //   1012: goto -> 1326
    //   1015: iand
    //   1016: iconst_3
    //   1017: goto -> 160
    //   1020: isub
    //   1021: goto -> 436
    //   1024: iconst_0
    //   1025: goto -> 362
    //   1028: iadd
    //   1029: goto -> 1249
    //   1032: aload_0
    //   1033: aload #7
    //   1035: aload #6
    //   1037: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1040: goto -> 426
    //   1043: dup
    //   1044: dup2_x2
    //   1045: pop2
    //   1046: dup2_x2
    //   1047: dup2_x1
    //   1048: pop2
    //   1049: invokevirtual setCharAt : (IC)V
    //   1052: goto -> 1365
    //   1055: pop
    //   1056: goto -> 43
    //   1059: iadd
    //   1060: goto -> 305
    //   1063: isub
    //   1064: goto -> 640
    //   1067: ixor
    //   1068: goto -> 405
    //   1071: bipush #78
    //   1073: goto -> 1020
    //   1076: ldc_w -696930835
    //   1079: goto -> 1094
    //   1082: iadd
    //   1083: goto -> 1009
    //   1086: iadd
    //   1087: goto -> 20
    //   1090: ior
    //   1091: goto -> 525
    //   1094: dup
    //   1095: ishr
    //   1096: goto -> 991
    //   1099: dup
    //   1100: ldc_w 65534
    //   1103: goto -> 546
    //   1106: goto -> 112
    //   1109: goto -> 265
    //   1112: iadd
    //   1113: goto -> 634
    //   1116: ishr
    //   1117: swap
    //   1118: iconst_0
    //   1119: goto -> 916
    //   1122: pop
    //   1123: goto -> 1186
    //   1126: pop
    //   1127: goto -> 611
    //   1130: aload_2
    //   1131: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1134: goto -> 755
    //   1137: ishl
    //   1138: goto -> 185
    //   1141: isub
    //   1142: goto -> 167
    //   1145: dup2
    //   1146: goto -> 673
    //   1149: sipush #215
    //   1152: goto -> 1294
    //   1155: sipush #186
    //   1158: isub
    //   1159: goto -> 708
    //   1162: ldc_w 64512
    //   1165: goto -> 720
    //   1168: ixor
    //   1169: goto -> 331
    //   1172: iadd
    //   1173: goto -> 1176
    //   1176: sipush #227
    //   1179: goto -> 397
    //   1182: imul
    //   1183: goto -> 1340
    //   1186: ldc_w -769790887
    //   1189: goto -> 84
    //   1192: dup2
    //   1193: invokevirtual charAt : (I)C
    //   1196: goto -> 411
    //   1199: goto -> 491
    //   1202: bipush #47
    //   1204: goto -> 618
    //   1207: ixor
    //   1208: goto -> 391
    //   1211: ldc_w 1807387377
    //   1214: goto -> 1241
    //   1217: aload_3
    //   1218: iconst_4
    //   1219: aaload
    //   1220: checkcast java/lang/Integer
    //   1223: invokevirtual intValue : ()I
    //   1226: istore #10
    //   1228: goto -> 622
    //   1231: ldc_w 1049938718
    //   1234: goto -> 995
    //   1237: iadd
    //   1238: goto -> 54
    //   1241: iadd
    //   1242: goto -> 1231
    //   1245: iadd
    //   1246: goto -> 586
    //   1249: ldc_w 1439315913
    //   1252: goto -> 999
    //   1255: ior
    //   1256: goto -> 967
    //   1259: pop2
    //   1260: invokevirtual toString : ()Ljava/lang/String;
    //   1263: ldc vp
    //   1265: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1268: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1271: astore #6
    //   1273: aload_3
    //   1274: iconst_3
    //   1275: aaload
    //   1276: checkcast java/lang/String
    //   1279: new java/lang/StringBuilder
    //   1282: dup
    //   1283: dup2_x1
    //   1284: pop2
    //   1285: invokespecial <init> : (Ljava/lang/String;)V
    //   1288: ldc_w 1219556282
    //   1291: goto -> 1076
    //   1294: ixor
    //   1295: goto -> 502
    //   1298: ixor
    //   1299: goto -> 1071
    //   1302: ldc_w 120732230
    //   1305: goto -> 1112
    //   1308: ishr
    //   1309: swap
    //   1310: bipush #10
    //   1312: goto -> 239
    //   1315: ishr
    //   1316: swap
    //   1317: bipush #15
    //   1319: goto -> 11
    //   1322: ixor
    //   1323: goto -> 881
    //   1326: iadd
    //   1327: goto -> 769
    //   1330: iadd
    //   1331: goto -> 78
    //   1334: ldc_w 464023796
    //   1337: goto -> 833
    //   1340: ldc_w 1097915322
    //   1343: goto -> 322
    //   1346: ixor
    //   1347: goto -> 1211
    //   1350: i2c
    //   1351: goto -> 534
    //   1354: ldc_w 820564043
    //   1357: goto -> 516
    //   1360: ishl
    //   1361: ior
    //   1362: goto -> 960
    //   1365: pop
    //   1366: goto -> 316
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1109
    //   3: sipush #187
    //   6: ixor
    //   7: goto -> 1059
    //   10: i2c
    //   11: goto -> 83
    //   14: iadd
    //   15: goto -> 80
    //   18: isub
    //   19: goto -> 1188
    //   22: isub
    //   23: goto -> 181
    //   26: ixor
    //   27: goto -> 693
    //   30: bipush #13
    //   32: ishr
    //   33: goto -> 973
    //   36: iand
    //   37: iconst_3
    //   38: goto -> 301
    //   41: ior
    //   42: goto -> 150
    //   45: ixor
    //   46: goto -> 1171
    //   49: i2c
    //   50: goto -> 1295
    //   53: pop2
    //   54: invokevirtual toString : ()Ljava/lang/String;
    //   57: astore #5
    //   59: aload_3
    //   60: iconst_2
    //   61: aaload
    //   62: checkcast java/lang/String
    //   65: new java/lang/StringBuilder
    //   68: dup
    //   69: dup2_x1
    //   70: pop2
    //   71: invokespecial <init> : (Ljava/lang/String;)V
    //   74: ldc_w -915733652
    //   77: goto -> 653
    //   80: goto -> 693
    //   83: dup
    //   84: dup2_x2
    //   85: pop2
    //   86: dup2_x2
    //   87: dup2_x1
    //   88: pop2
    //   89: invokevirtual setCharAt : (IC)V
    //   92: goto -> 1223
    //   95: pop
    //   96: goto -> 600
    //   99: dup
    //   100: getstatic vp.dge : [Ljava/lang/invoke/MethodHandle;
    //   103: swap
    //   104: iload #10
    //   106: goto -> 729
    //   109: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   112: goto -> 565
    //   115: pop2
    //   116: invokevirtual toString : ()Ljava/lang/String;
    //   119: ldc vp
    //   121: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   124: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   127: invokevirtual returnType : ()Ljava/lang/Class;
    //   130: astore #7
    //   132: aload_0
    //   133: aload #6
    //   135: aload #5
    //   137: aload #7
    //   139: iload #4
    //   141: goto -> 1148
    //   144: ldc_w 1978490983
    //   147: goto -> 1167
    //   150: ldc_w 143675396
    //   153: goto -> 1359
    //   156: ldc_w 1515113951
    //   159: goto -> 1399
    //   162: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   165: goto -> 565
    //   168: ldc_w 521030176
    //   171: goto -> 864
    //   174: dup
    //   175: ldc_w 65535
    //   178: goto -> 617
    //   181: ldc_w 1807288931
    //   184: goto -> 801
    //   187: dup
    //   188: goto -> 667
    //   191: dup
    //   192: ldc_w 65532
    //   195: goto -> 1305
    //   198: ixor
    //   199: goto -> 875
    //   202: iadd
    //   203: goto -> 1127
    //   206: ishr
    //   207: swap
    //   208: iconst_3
    //   209: goto -> 579
    //   212: nop
    //   213: nop
    //   214: nop
    //   215: nop
    //   216: nop
    //   217: athrow
    //   218: ishr
    //   219: swap
    //   220: iconst_0
    //   221: goto -> 1429
    //   224: ldc_w 1978490983
    //   227: goto -> 327
    //   230: aload_3
    //   231: iconst_0
    //   232: aaload
    //   233: checkcast java/lang/Integer
    //   236: invokevirtual intValue : ()I
    //   239: istore #4
    //   241: aload_3
    //   242: iconst_1
    //   243: aaload
    //   244: checkcast java/lang/String
    //   247: new java/lang/StringBuilder
    //   250: dup
    //   251: dup2_x1
    //   252: pop2
    //   253: invokespecial <init> : (Ljava/lang/String;)V
    //   256: ldc_w -904359524
    //   259: goto -> 750
    //   262: ishr
    //   263: swap
    //   264: bipush #9
    //   266: goto -> 482
    //   269: iand
    //   270: iconst_1
    //   271: goto -> 759
    //   274: ishr
    //   275: swap
    //   276: bipush #7
    //   278: goto -> 526
    //   281: iand
    //   282: goto -> 1393
    //   285: dup
    //   286: goto -> 659
    //   289: ldc_w 1371249616
    //   292: goto -> 854
    //   295: ldc_w -2147163732
    //   298: goto -> 1194
    //   301: ishr
    //   302: swap
    //   303: bipush #13
    //   305: goto -> 1227
    //   308: ldc_w 949266369
    //   311: goto -> 775
    //   314: dup
    //   315: ldc_w 65534
    //   318: goto -> 269
    //   321: if_icmpge -> 53
    //   324: goto -> 1123
    //   327: ixor
    //   328: goto -> 448
    //   331: pop2
    //   332: invokevirtual toString : ()Ljava/lang/String;
    //   335: iconst_0
    //   336: ldc vp
    //   338: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   341: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   344: astore #6
    //   346: aload_3
    //   347: iconst_3
    //   348: aaload
    //   349: checkcast java/lang/String
    //   352: new java/lang/StringBuilder
    //   355: dup
    //   356: dup2_x1
    //   357: pop2
    //   358: invokespecial <init> : (Ljava/lang/String;)V
    //   361: ldc_w 1428958923
    //   364: goto -> 285
    //   367: iand
    //   368: iconst_4
    //   369: goto -> 435
    //   372: lookupswitch default -> 509, 990779591 -> 162, 1171387225 -> 1142, 1408613418 -> 955, 1999430951 -> 109
    //   416: dup
    //   417: ifnonnull -> 565
    //   420: goto -> 95
    //   423: ldc_w 1674592474
    //   426: goto -> 1105
    //   429: ldc_w 1057409891
    //   432: goto -> 22
    //   435: ishr
    //   436: swap
    //   437: bipush #12
    //   439: goto -> 754
    //   442: ldc_w 1497028056
    //   445: goto -> 596
    //   448: ldc_w 1637249430
    //   451: goto -> 1243
    //   454: pop
    //   455: goto -> 1117
    //   458: iand
    //   459: bipush #10
    //   461: goto -> 881
    //   464: iadd
    //   465: goto -> 901
    //   468: goto -> 1017
    //   471: iand
    //   472: iconst_0
    //   473: goto -> 1263
    //   476: ldc_w 11298958
    //   479: goto -> 464
    //   482: ishl
    //   483: ior
    //   484: goto -> 1160
    //   487: iand
    //   488: iconst_3
    //   489: goto -> 1236
    //   492: isub
    //   493: goto -> 372
    //   496: ldc_w 949266369
    //   499: goto -> 833
    //   502: dup
    //   503: ldc_w 65528
    //   506: goto -> 36
    //   509: new java/lang/UnsupportedOperationException
    //   512: dup
    //   513: ldc_w 'Unsupported handle type!'
    //   516: invokespecial <init> : (Ljava/lang/String;)V
    //   519: athrow
    //   520: iand
    //   521: bipush #16
    //   523: goto -> 218
    //   526: ishl
    //   527: ior
    //   528: goto -> 573
    //   531: ldc_w 1637249430
    //   534: goto -> 718
    //   537: iadd
    //   538: goto -> 636
    //   541: iand
    //   542: isub
    //   543: goto -> 837
    //   546: iand
    //   547: bipush #11
    //   549: goto -> 552
    //   552: ishr
    //   553: swap
    //   554: iconst_5
    //   555: goto -> 1024
    //   558: ldc_w 2024567059
    //   561: iushr
    //   562: goto -> 1352
    //   565: iload #11
    //   567: ifeq -> 99
    //   570: goto -> 468
    //   573: bipush #21
    //   575: ixor
    //   576: goto -> 191
    //   579: ishl
    //   580: ior
    //   581: goto -> 680
    //   584: iand
    //   585: goto -> 987
    //   588: i2c
    //   589: goto -> 663
    //   592: ixor
    //   593: goto -> 156
    //   596: ixor
    //   597: goto -> 476
    //   600: goto -> 230
    //   603: ldc_w -1585264653
    //   606: goto -> 558
    //   609: pop
    //   610: goto -> 1281
    //   613: dup2
    //   614: goto -> 321
    //   617: iand
    //   618: iconst_0
    //   619: goto -> 907
    //   622: iadd
    //   623: goto -> 766
    //   626: if_icmpge -> 331
    //   629: goto -> 609
    //   632: ixor
    //   633: goto -> 769
    //   636: aaload
    //   637: goto -> 416
    //   640: sipush #231
    //   643: isub
    //   644: goto -> 868
    //   647: iand
    //   648: bipush #9
    //   650: goto -> 274
    //   653: ldc_w 7127527
    //   656: goto -> 45
    //   659: ior
    //   660: goto -> 1252
    //   663: dup
    //   664: goto -> 1270
    //   667: ldc_w 32768
    //   670: iand
    //   671: goto -> 674
    //   674: bipush #15
    //   676: ishr
    //   677: goto -> 811
    //   680: dup
    //   681: ldc_w 65535
    //   684: goto -> 471
    //   687: ldc_w 1312592034
    //   690: goto -> 492
    //   693: swap
    //   694: dup
    //   695: invokevirtual length : ()I
    //   698: swap
    //   699: dup_x2
    //   700: pop
    //   701: goto -> 613
    //   704: isub
    //   705: goto -> 224
    //   708: dup2
    //   709: goto -> 626
    //   712: ldc_w 910175913
    //   715: goto -> 704
    //   718: iadd
    //   719: goto -> 496
    //   722: dup
    //   723: ldc_w 57344
    //   726: goto -> 1154
    //   729: ldc_w 521030176
    //   732: goto -> 1201
    //   735: iand
    //   736: iconst_1
    //   737: goto -> 1288
    //   740: astore_0
    //   741: new java/lang/invoke/MutableCallSite
    //   744: dup
    //   745: aload_0
    //   746: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   749: areturn
    //   750: dup
    //   751: goto -> 281
    //   754: ishl
    //   755: ior
    //   756: goto -> 888
    //   759: ishr
    //   760: swap
    //   761: bipush #15
    //   763: goto -> 1179
    //   766: goto -> 1043
    //   769: ldc_w 583430087
    //   772: goto -> 1175
    //   775: ixor
    //   776: goto -> 1342
    //   779: ishl
    //   780: ior
    //   781: goto -> 961
    //   784: ishl
    //   785: ior
    //   786: goto -> 722
    //   789: getstatic vp.dge : [Ljava/lang/invoke/MethodHandle;
    //   792: iload #10
    //   794: goto -> 168
    //   797: dup
    //   798: goto -> 944
    //   801: iadd
    //   802: goto -> 687
    //   805: iand
    //   806: bipush #6
    //   808: goto -> 921
    //   811: swap
    //   812: iconst_1
    //   813: ishl
    //   814: ior
    //   815: goto -> 823
    //   818: swap
    //   819: aastore
    //   820: goto -> 1017
    //   823: bipush #40
    //   825: isub
    //   826: goto -> 937
    //   829: dup2
    //   830: goto -> 858
    //   833: ixor
    //   834: goto -> 1092
    //   837: ldc_w -1108934864
    //   840: ixor
    //   841: goto -> 14
    //   844: iadd
    //   845: goto -> 818
    //   848: ldc_w 583430087
    //   851: goto -> 951
    //   854: isub
    //   855: goto -> 998
    //   858: if_icmpge -> 115
    //   861: goto -> 1338
    //   864: ixor
    //   865: goto -> 1363
    //   868: dup
    //   869: ldc_w 32768
    //   872: goto -> 1037
    //   875: ldc_w 11298958
    //   878: goto -> 1348
    //   881: ishr
    //   882: swap
    //   883: bipush #6
    //   885: goto -> 784
    //   888: sipush #189
    //   891: isub
    //   892: goto -> 1256
    //   895: iand
    //   896: bipush #7
    //   898: goto -> 262
    //   901: ldc_w 1674592474
    //   904: goto -> 632
    //   907: ishr
    //   908: swap
    //   909: bipush #16
    //   911: goto -> 1212
    //   914: dup
    //   915: ldc_w 65520
    //   918: goto -> 367
    //   921: ishr
    //   922: swap
    //   923: bipush #10
    //   925: goto -> 928
    //   928: ishl
    //   929: ior
    //   930: goto -> 502
    //   933: iadd
    //   934: goto -> 1409
    //   937: sipush #208
    //   940: iadd
    //   941: goto -> 1415
    //   944: ldc_w 57344
    //   947: iand
    //   948: goto -> 30
    //   951: iadd
    //   952: goto -> 1217
    //   955: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   958: goto -> 565
    //   961: bipush #52
    //   963: ixor
    //   964: goto -> 1386
    //   967: ishr
    //   968: swap
    //   969: iconst_1
    //   970: goto -> 1070
    //   973: swap
    //   974: iconst_3
    //   975: ishl
    //   976: ior
    //   977: goto -> 1086
    //   980: ishr
    //   981: swap
    //   982: bipush #14
    //   984: goto -> 1112
    //   987: swap
    //   988: dup
    //   989: invokevirtual length : ()I
    //   992: swap
    //   993: dup_x2
    //   994: pop
    //   995: goto -> 708
    //   998: ldc_w 49916148
    //   1001: goto -> 18
    //   1004: sipush #224
    //   1007: ixor
    //   1008: goto -> 174
    //   1011: ldc_w 697133109
    //   1014: goto -> 592
    //   1017: aload_2
    //   1018: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1021: goto -> 740
    //   1024: ishl
    //   1025: ior
    //   1026: goto -> 314
    //   1029: ldc_w -1243171023
    //   1032: dup2
    //   1033: isub
    //   1034: goto -> 541
    //   1037: iand
    //   1038: bipush #15
    //   1040: goto -> 967
    //   1043: swap
    //   1044: dup
    //   1045: invokevirtual length : ()I
    //   1048: swap
    //   1049: dup_x2
    //   1050: pop
    //   1051: goto -> 829
    //   1054: dup
    //   1055: iconst_0
    //   1056: goto -> 520
    //   1059: dup
    //   1060: ldc_w 65408
    //   1063: goto -> 895
    //   1066: isub
    //   1067: goto -> 289
    //   1070: ishl
    //   1071: ior
    //   1072: goto -> 1403
    //   1075: pop
    //   1076: goto -> 603
    //   1079: dup2
    //   1080: invokevirtual charAt : (I)C
    //   1083: goto -> 187
    //   1086: dup
    //   1087: ldc 65472
    //   1089: goto -> 805
    //   1092: ldc_w 1942106184
    //   1095: goto -> 537
    //   1098: dup2
    //   1099: invokevirtual charAt : (I)C
    //   1102: goto -> 1299
    //   1105: ixor
    //   1106: goto -> 848
    //   1109: goto -> 1310
    //   1112: ishl
    //   1113: ior
    //   1114: goto -> 1054
    //   1117: ldc_w 1315407457
    //   1120: goto -> 1029
    //   1123: pop
    //   1124: goto -> 1079
    //   1127: goto -> 987
    //   1130: sipush #242
    //   1133: ixor
    //   1134: goto -> 49
    //   1137: ishl
    //   1138: ior
    //   1139: goto -> 1205
    //   1142: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1145: goto -> 565
    //   1148: ldc_w 883490792
    //   1151: goto -> 1066
    //   1154: iand
    //   1155: bipush #13
    //   1157: goto -> 206
    //   1160: sipush #253
    //   1163: iadd
    //   1164: goto -> 588
    //   1167: ixor
    //   1168: goto -> 531
    //   1171: iconst_0
    //   1172: goto -> 1232
    //   1175: iadd
    //   1176: goto -> 712
    //   1179: ishl
    //   1180: ior
    //   1181: goto -> 3
    //   1184: isub
    //   1185: goto -> 144
    //   1188: ldc_w 297034852
    //   1191: goto -> 933
    //   1194: ldc_w 538527281
    //   1197: ior
    //   1198: goto -> 1422
    //   1201: ixor
    //   1202: goto -> 442
    //   1205: dup
    //   1206: ldc_w 65024
    //   1209: goto -> 647
    //   1212: ishl
    //   1213: ior
    //   1214: goto -> 1375
    //   1217: ldc_w 910175913
    //   1220: goto -> 1184
    //   1223: pop
    //   1224: goto -> 295
    //   1227: ishl
    //   1228: ior
    //   1229: goto -> 640
    //   1232: ior
    //   1233: goto -> 1369
    //   1236: ishr
    //   1237: swap
    //   1238: bipush #13
    //   1240: goto -> 1137
    //   1243: iadd
    //   1244: goto -> 308
    //   1247: ishl
    //   1248: ior
    //   1249: goto -> 1130
    //   1252: iconst_0
    //   1253: goto -> 41
    //   1256: dup
    //   1257: ldc_w 65534
    //   1260: goto -> 735
    //   1263: ishr
    //   1264: swap
    //   1265: bipush #16
    //   1267: goto -> 1247
    //   1270: dup2_x2
    //   1271: pop2
    //   1272: dup2_x2
    //   1273: dup2_x1
    //   1274: pop2
    //   1275: invokevirtual setCharAt : (IC)V
    //   1278: goto -> 1075
    //   1281: dup2
    //   1282: invokevirtual charAt : (I)C
    //   1285: goto -> 797
    //   1288: ishr
    //   1289: swap
    //   1290: bipush #15
    //   1292: goto -> 779
    //   1295: dup
    //   1296: goto -> 1327
    //   1299: bipush #36
    //   1301: isub
    //   1302: goto -> 914
    //   1305: iand
    //   1306: iconst_2
    //   1307: goto -> 980
    //   1310: iconst_0
    //   1311: istore #11
    //   1313: aload_3
    //   1314: iconst_4
    //   1315: aaload
    //   1316: checkcast java/lang/Integer
    //   1319: invokevirtual intValue : ()I
    //   1322: istore #10
    //   1324: goto -> 789
    //   1327: dup2_x2
    //   1328: pop2
    //   1329: dup2_x2
    //   1330: dup2_x1
    //   1331: pop2
    //   1332: invokevirtual setCharAt : (IC)V
    //   1335: goto -> 454
    //   1338: pop
    //   1339: goto -> 1098
    //   1342: ldc_w 1942106184
    //   1345: goto -> 844
    //   1348: iadd
    //   1349: goto -> 423
    //   1352: sipush #5169
    //   1355: ixor
    //   1356: goto -> 202
    //   1359: iand
    //   1360: goto -> 1043
    //   1363: ldc_w 1497028056
    //   1366: goto -> 198
    //   1369: ldc_w 347082036
    //   1372: goto -> 584
    //   1375: dup
    //   1376: ldc_w 64512
    //   1379: goto -> 458
    //   1382: iadd
    //   1383: goto -> 1011
    //   1386: dup
    //   1387: ldc_w 65528
    //   1390: goto -> 487
    //   1393: ldc_w -904359524
    //   1396: goto -> 26
    //   1399: ixor
    //   1400: goto -> 429
    //   1403: dup
    //   1404: ldc 63488
    //   1406: goto -> 546
    //   1409: ldc_w 1294189011
    //   1412: goto -> 1382
    //   1415: sipush #194
    //   1418: iadd
    //   1419: goto -> 1004
    //   1422: ldc_w -1608652868
    //   1425: ixor
    //   1426: goto -> 622
    //   1429: ishl
    //   1430: ior
    //   1431: goto -> 10
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\vp.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */