import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.function.Predicate;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2680;

public class nw extends usf {
  public gr msd;
  
  public dc wzw;
  
  public boolean jar;
  
  public int lvm;
  
  public int wwat;
  
  public static final MethodHandle[] hwd = new MethodHandle[(-2052542132 * -505043212 | 0x61) & 0x8343196D];
  
  public nw() {
    // Byte code:
    //   0: goto -> 500
    //   3: swap
    //   4: ldc 1753565586
    //   6: ldc 1825538424
    //   8: ior
    //   9: bipush #21
    //   11: ior
    //   12: ldc 305144853
    //   14: iand
    //   15: dup2
    //   16: if_icmpge -> 503
    //   19: pop
    //   20: dup2
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   26: dup
    //   27: ldc 63488
    //   29: iand
    //   30: bipush #11
    //   32: ishr
    //   33: swap
    //   34: iconst_5
    //   35: ishl
    //   36: ior
    //   37: sipush #240
    //   40: isub
    //   41: dup
    //   42: ldc 32768
    //   44: iand
    //   45: bipush #15
    //   47: ishr
    //   48: swap
    //   49: iconst_1
    //   50: ishl
    //   51: ior
    //   52: dup
    //   53: ldc 65520
    //   55: iand
    //   56: iconst_4
    //   57: ishr
    //   58: swap
    //   59: bipush #12
    //   61: ishl
    //   62: ior
    //   63: dup
    //   64: ldc 65528
    //   66: iand
    //   67: iconst_3
    //   68: ishr
    //   69: swap
    //   70: bipush #13
    //   72: ishl
    //   73: ior
    //   74: i2c
    //   75: dup
    //   76: dup2_x2
    //   77: pop2
    //   78: dup2_x2
    //   79: dup2_x1
    //   80: pop2
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   86: pop
    //   87: ldc -563996516
    //   89: ldc 749290990
    //   91: isub
    //   92: iconst_1
    //   93: ior
    //   94: ldc 1107561809
    //   96: iand
    //   97: iadd
    //   98: swap
    //   99: goto -> 3
    //   102: pop2
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   108: iconst_1
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   114: checkcast gr
    //   117: putfield msd : Lgr;
    //   120: aload_0
    //   121: ldc 422919111
    //   123: ldc 789805421
    //   125: dup2
    //   126: ishl
    //   127: iand
    //   128: ishl
    //   129: iconst_0
    //   130: ior
    //   131: ldc 4882472
    //   133: iand
    //   134: ldc '肉胣胯胙聇肋胫胑胉胝聇肧胑胫胍胑胣胯胉胕胑'
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   141: checkcast java/lang/StringBuilder
    //   144: goto -> 3
    //   147: swap
    //   148: ldc 1135660581
    //   150: dup
    //   151: ishr
    //   152: bipush #10
    //   154: ior
    //   155: ldc 1298278538
    //   157: iand
    //   158: dup2
    //   159: if_icmpge -> 102
    //   162: pop
    //   163: dup2
    //   164: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   169: sipush #155
    //   172: ixor
    //   173: dup
    //   174: ldc 32768
    //   176: iand
    //   177: bipush #15
    //   179: ishr
    //   180: swap
    //   181: iconst_1
    //   182: ishl
    //   183: ior
    //   184: bipush #94
    //   186: iadd
    //   187: sipush #188
    //   190: isub
    //   191: bipush #82
    //   193: isub
    //   194: i2c
    //   195: dup
    //   196: dup2_x2
    //   197: pop2
    //   198: dup2_x2
    //   199: dup2_x1
    //   200: pop2
    //   201: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   206: pop
    //   207: ldc -426823321
    //   209: ldc -943073908
    //   211: ishr
    //   212: ldc -104206
    //   214: ixor
    //   215: iadd
    //   216: swap
    //   217: goto -> 147
    //   220: swap
    //   221: ldc 68077987
    //   223: dup
    //   224: iand
    //   225: bipush #8
    //   227: ior
    //   228: ldc -230682083
    //   230: iand
    //   231: dup2
    //   232: if_icmpge -> 433
    //   235: pop
    //   236: dup2
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   242: sipush #138
    //   245: isub
    //   246: sipush #130
    //   249: isub
    //   250: sipush #232
    //   253: iadd
    //   254: dup
    //   255: ldc 65408
    //   257: iand
    //   258: bipush #7
    //   260: ishr
    //   261: swap
    //   262: bipush #9
    //   264: ishl
    //   265: ior
    //   266: dup
    //   267: ldc 49152
    //   269: iand
    //   270: bipush #14
    //   272: ishr
    //   273: swap
    //   274: iconst_2
    //   275: ishl
    //   276: ior
    //   277: i2c
    //   278: dup
    //   279: dup2_x2
    //   280: pop2
    //   281: dup2_x2
    //   282: dup2_x1
    //   283: pop2
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   289: pop
    //   290: ldc -2121372909
    //   292: ldc -1569369582
    //   294: iushr
    //   295: iconst_0
    //   296: ior
    //   297: ldc -1282997759
    //   299: iand
    //   300: iadd
    //   301: swap
    //   302: goto -> 220
    //   305: aload_0
    //   306: ldc 728716749
    //   308: ldc -1505057302
    //   310: isub
    //   311: iconst_0
    //   312: ior
    //   313: ldc 278007820
    //   315: iand
    //   316: ldc 'ࡄໄ຤คФતคคඤ'
    //   318: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   323: checkcast java/lang/StringBuilder
    //   326: goto -> 220
    //   329: swap
    //   330: ldc 108377580
    //   332: ldc -825502282
    //   334: ior
    //   335: ldc -822086191
    //   337: ixor
    //   338: dup2
    //   339: if_icmpge -> 460
    //   342: pop
    //   343: dup2
    //   344: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   349: dup
    //   350: ldc 64512
    //   352: iand
    //   353: bipush #10
    //   355: ishr
    //   356: swap
    //   357: bipush #6
    //   359: ishl
    //   360: ior
    //   361: dup
    //   362: ldc 65520
    //   364: iand
    //   365: iconst_4
    //   366: ishr
    //   367: swap
    //   368: bipush #12
    //   370: ishl
    //   371: ior
    //   372: dup
    //   373: ldc 65534
    //   375: iand
    //   376: iconst_1
    //   377: ishr
    //   378: swap
    //   379: bipush #15
    //   381: ishl
    //   382: ior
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
    //   395: ldc 65504
    //   397: iand
    //   398: iconst_5
    //   399: ishr
    //   400: swap
    //   401: bipush #11
    //   403: ishl
    //   404: ior
    //   405: i2c
    //   406: dup
    //   407: dup2_x2
    //   408: pop2
    //   409: dup2_x2
    //   410: dup2_x1
    //   411: pop2
    //   412: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   417: pop
    //   418: ldc -1914559062
    //   420: dup
    //   421: ldc 2073117288
    //   423: ishl
    //   424: ixor
    //   425: ldc 1875349419
    //   427: ixor
    //   428: iadd
    //   429: swap
    //   430: goto -> 329
    //   433: pop2
    //   434: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   439: ldc 944746776
    //   441: ldc 1566012100
    //   443: iadd
    //   444: ldc -1784208420
    //   446: ixor
    //   447: ldc '騀?저?쨀䀀퀀숀䀀숀??숀툀였숀??䀀툀였퀀쨀䀀?䀀쐀쨀䀀???'
    //   449: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   454: checkcast java/lang/StringBuilder
    //   457: goto -> 329
    //   460: pop2
    //   461: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   466: iconst_m1
    //   467: <illegal opcode> JNT : ()Lyb;
    //   472: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   475: aload_0
    //   476: ldc -456426895
    //   478: ldc -1289493391
    //   480: dup2
    //   481: ior
    //   482: ior
    //   483: ior
    //   484: ldc -135528847
    //   486: ixor
    //   487: ldc '胣\\t耗óâ\\n耑耓耖'
    //   489: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   494: checkcast java/lang/StringBuilder
    //   497: goto -> 147
    //   500: goto -> 305
    //   503: pop2
    //   504: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   509: dconst_1
    //   510: ldc2_w 100.0
    //   513: ldc2_w 5.0
    //   516: dconst_1
    //   517: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   522: checkcast dc
    //   525: putfield wzw : Ldc;
    //   528: aload_0
    //   529: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   534: aload_0
    //   535: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   540: dup
    //   541: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   546: pop
    //   547: <illegal opcode> get : (Lgr;)Ljava/util/function/Supplier;
    //   552: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   557: pop
    //   558: aload_0
    //   559: iconst_2
    //   560: anewarray qee
    //   563: dup
    //   564: iconst_0
    //   565: aload_0
    //   566: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   571: aastore
    //   572: dup
    //   573: iconst_1
    //   574: aload_0
    //   575: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   580: aastore
    //   581: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   586: return
  }
  
  public static double hlp(class_1799 paramclass_1799, class_2680 paramclass_2680, Predicate paramPredicate) {
    // Byte code:
    //   0: goto -> 175
    //   3: aload_2
    //   4: aload_0
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   10: ifeq -> 300
    //   13: aload_0
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   19: ifne -> 39
    //   22: goto -> 300
    //   25: ldc_w 653604541
    //   28: dup
    //   29: iand
    //   30: ldc_w 102519177
    //   33: ixor
    //   34: istore #5
    //   36: goto -> 224
    //   39: ldc_w -1590173062
    //   42: dup
    //   43: ishr
    //   44: ldc_w -1860122976
    //   47: ior
    //   48: ldc_w -1284323409
    //   51: iand
    //   52: istore #5
    //   54: goto -> 224
    //   57: ldc_w -227572154
    //   60: ldc_w -750338539
    //   63: isub
    //   64: ldc_w -1874811752
    //   67: ior
    //   68: ldc_w -1260997446
    //   71: iand
    //   72: istore #5
    //   74: goto -> 224
    //   77: ldc_w -196617981
    //   80: ldc_w -648346843
    //   83: ior
    //   84: ldc_w 596287856
    //   87: ior
    //   88: ldc_w 601551216
    //   91: iand
    //   92: istore #5
    //   94: goto -> 224
    //   97: aload_0
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   103: instanceof net/minecraft/class_1820
    //   106: ifeq -> 77
    //   109: aload_1
    //   110: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   115: instanceof net/minecraft/class_2397
    //   118: ifne -> 57
    //   121: goto -> 77
    //   124: aload_0
    //   125: aload_1
    //   126: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   131: ifne -> 57
    //   134: aload_0
    //   135: <illegal opcode> JNT : ()Lnet/minecraft/class_6862;
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   145: ifeq -> 25
    //   148: aload_1
    //   149: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   154: instanceof net/minecraft/class_2211
    //   157: ifne -> 57
    //   160: aload_1
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   166: instanceof net/minecraft/class_2202
    //   169: ifne -> 57
    //   172: goto -> 25
    //   175: ldc_w 562246705
    //   178: istore #5
    //   180: goto -> 3
    //   183: dconst_0
    //   184: dstore_3
    //   185: dload_3
    //   186: aload_0
    //   187: aload_1
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)F
    //   193: ldc_w 1000.0
    //   196: fmul
    //   197: f2d
    //   198: dadd
    //   199: dstore_3
    //   200: dload_3
    //   201: dreturn
    //   202: ldc2_w -1.0
    //   205: dreturn
    //   206: aload_1
    //   207: <illegal opcode> JNT : ()Lnet/minecraft/class_6862;
    //   212: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   217: ifne -> 57
    //   220: ldc2_w -1.0
    //   223: dreturn
    //   224: iload #5
    //   226: ldc_w 2135360054
    //   229: iadd
    //   230: ldc_w 1318530830
    //   233: iadd
    //   234: ldc_w 1240979140
    //   237: ixor
    //   238: ldc_w 1857481056
    //   241: iadd
    //   242: ldc_w 733912030
    //   245: iadd
    //   246: ldc_w 1948404977
    //   249: iadd
    //   250: lookupswitch default -> 124, -1663583978 -> 202, -1245175573 -> 97, -957954401 -> 206, -683737001 -> 124, 981521767 -> 183
    //   300: ldc_w -1734510803
    //   303: ldc_w -1036894848
    //   306: iand
    //   307: ldc_w 2046413791
    //   310: ixor
    //   311: istore #5
    //   313: goto -> 224
  }
  
  public static boolean sm(class_1792 paramclass_1792) {
    // Byte code:
    //   0: goto -> 15
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   14: ireturn
    //   15: goto -> 3
  }
  
  public static boolean arn(class_1799 paramclass_1799) {
    // Byte code:
    //   0: goto -> 133
    //   3: aload_0
    //   4: <illegal opcode> JNT : ()Lnet/minecraft/class_6862;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   14: ifne -> 159
    //   17: aload_0
    //   18: <illegal opcode> JNT : ()Lnet/minecraft/class_6862;
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   28: ifne -> 159
    //   31: aload_0
    //   32: <illegal opcode> JNT : ()Lnet/minecraft/class_6862;
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   42: ifne -> 159
    //   45: aload_0
    //   46: <illegal opcode> JNT : ()Lnet/minecraft/class_6862;
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   56: ifne -> 159
    //   59: aload_0
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   65: instanceof net/minecraft/class_1820
    //   68: ifeq -> 140
    //   71: goto -> 159
    //   74: iload_1
    //   75: ldc_w 1938315078
    //   78: ixor
    //   79: ldc_w 1774586351
    //   82: ixor
    //   83: ldc_w 1293938273
    //   86: ixor
    //   87: ldc_w 63410362
    //   90: ixor
    //   91: ldc_w 2062296029
    //   94: ixor
    //   95: ldc_w 813815388
    //   98: ixor
    //   99: lookupswitch default -> 129, -675286805 -> 129, 1651044925 -> 125
    //   124: ireturn
    //   125: iconst_1
    //   126: goto -> 124
    //   129: iconst_0
    //   130: goto -> 124
    //   133: ldc_w -1222173352
    //   136: istore_1
    //   137: goto -> 3
    //   140: ldc_w -1703348836
    //   143: ldc_w -309879277
    //   146: iadd
    //   147: ldc_w 1094984728
    //   150: ior
    //   151: ldc_w -272208616
    //   154: iand
    //   155: istore_1
    //   156: goto -> 74
    //   159: ldc_w 1771552118
    //   162: dup
    //   163: ishl
    //   164: ldc_w 554903502
    //   167: ixor
    //   168: istore_1
    //   169: goto -> 74
  }
  
  public void mg() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: return
    //   10: goto -> 3
  }
  
  public void q() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: return
    //   10: goto -> 3
  }
  
  @bd
  public void gd(mk parammk) {
    // Byte code:
    //   0: goto -> 121
    //   3: return
    //   4: aload_0
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   10: ifgt -> 143
    //   13: aload_0
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   19: ifeq -> 143
    //   22: aload_0
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   28: iconst_m1
    //   29: if_icmpeq -> 143
    //   32: aload_0
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   38: <illegal opcode> JNT : (I)V
    //   43: aload_0
    //   44: iconst_0
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   50: goto -> 128
    //   53: iload_2
    //   54: ldc_w 1669799046
    //   57: iadd
    //   58: ldc_w 72870247
    //   61: ixor
    //   62: ldc_w 725669032
    //   65: iadd
    //   66: ldc_w 1769791445
    //   69: ixor
    //   70: ldc_w 1776962489
    //   73: ixor
    //   74: ldc_w 354186163
    //   77: iadd
    //   78: lookupswitch default -> 3, -943941763 -> 3, -158964474 -> 104
    //   104: aload_0
    //   105: dup
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   111: iconst_1
    //   112: isub
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   118: goto -> 128
    //   121: ldc_w 2022536691
    //   124: istore_2
    //   125: goto -> 4
    //   128: ldc_w -427137150
    //   131: ldc_w 1113499869
    //   134: isub
    //   135: ldc_w -1154395722
    //   138: ixor
    //   139: istore_2
    //   140: goto -> 53
    //   143: ldc_w 719583259
    //   146: ldc_w 3845608
    //   149: ishr
    //   150: ldc_w 1330167442
    //   153: ixor
    //   154: istore_2
    //   155: goto -> 53
  }
  
  @bd
  public void dgi(da paramda) {
    // Byte code:
    //   0: goto -> 416
    //   3: iinc #6, 1
    //   6: goto -> 400
    //   9: dload #8
    //   11: dload #4
    //   13: dcmpl
    //   14: ifle -> 106
    //   17: dload #8
    //   19: dstore #4
    //   21: aload_0
    //   22: iload #6
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   29: goto -> 106
    //   32: ldc_w -1267819746
    //   35: ldc_w 633563265
    //   38: ixor
    //   39: ldc_w 1563874155
    //   42: ixor
    //   43: istore #10
    //   45: goto -> 297
    //   48: aload_0
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   59: aload_1
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   70: astore_2
    //   71: aload_0
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   77: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   87: astore_3
    //   88: ldc2_w -1.0
    //   91: dstore #4
    //   93: aload_0
    //   94: iconst_m1
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   100: iconst_0
    //   101: istore #6
    //   103: goto -> 400
    //   106: ldc_w 324387532
    //   109: ldc_w 131363219
    //   112: iushr
    //   113: ldc_w -530836015
    //   116: ixor
    //   117: istore #10
    //   119: goto -> 143
    //   122: ldc_w 550741541
    //   125: dup
    //   126: dup2
    //   127: iadd
    //   128: ishl
    //   129: ishr
    //   130: ldc_w -1711252070
    //   133: ior
    //   134: ldc_w -1680580646
    //   137: iand
    //   138: istore #10
    //   140: goto -> 297
    //   143: iload #10
    //   145: ldc_w 18832349
    //   148: iadd
    //   149: ldc_w 553040010
    //   152: isub
    //   153: ldc_w 326047706
    //   156: ixor
    //   157: ldc_w 961157089
    //   160: ixor
    //   161: ldc_w 2106407795
    //   164: iadd
    //   165: ldc_w 1267780566
    //   168: iadd
    //   169: lookupswitch default -> 9, -2091230573 -> 9, -1279278466 -> 3
    //   196: ldc_w -2079195207
    //   199: dup
    //   200: ixor
    //   201: ldc_w -1569658009
    //   204: ixor
    //   205: istore #10
    //   207: goto -> 297
    //   210: aload_0
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   221: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   226: astore_3
    //   227: aload_0
    //   228: aload_3
    //   229: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   234: ifeq -> 380
    //   237: aload_3
    //   238: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   243: ifeq -> 380
    //   246: aload_0
    //   247: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   252: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_315;
    //   257: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_304;
    //   262: iconst_0
    //   263: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   268: aload_1
    //   269: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   274: goto -> 380
    //   277: ldc_w 628263633
    //   280: ldc_w -2050063117
    //   283: ldc_w -1954454587
    //   286: iushr
    //   287: isub
    //   288: ldc_w -1782853390
    //   291: ixor
    //   292: istore #10
    //   294: goto -> 297
    //   297: iload #10
    //   299: ldc_w 2031902003
    //   302: isub
    //   303: ldc_w 1385889549
    //   306: isub
    //   307: ldc_w 1233021936
    //   310: ixor
    //   311: ldc_w 476980941
    //   314: isub
    //   315: ldc_w 221900533
    //   318: iadd
    //   319: ldc_w 524568030
    //   322: isub
    //   323: lookupswitch default -> 515, -555893692 -> 482, 455422350 -> 515, 1475275508 -> 483, 1696854826 -> 424, 1901029153 -> 553, 1908245554 -> 210
    //   380: ldc_w -1808623804
    //   383: ldc_w -162768479
    //   386: imul
    //   387: ldc_w 123546186
    //   390: ior
    //   391: ldc_w -1612726662
    //   394: iand
    //   395: istore #10
    //   397: goto -> 297
    //   400: ldc_w -763469776
    //   403: ldc_w 1366544371
    //   406: ixor
    //   407: ldc_w 630511763
    //   410: ixor
    //   411: istore #10
    //   413: goto -> 297
    //   416: ldc_w -2109111851
    //   419: istore #10
    //   421: goto -> 48
    //   424: iload #6
    //   426: bipush #9
    //   428: if_icmpge -> 122
    //   431: aload_0
    //   432: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   437: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   442: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   447: iload #6
    //   449: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   454: astore #7
    //   456: aload #7
    //   458: aload_2
    //   459: aload_0
    //   460: <illegal opcode> test : (Lnw;)Ljava/util/function/Predicate;
    //   465: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)D
    //   470: dstore #8
    //   472: dload #8
    //   474: dconst_0
    //   475: dcmpg
    //   476: ifge -> 537
    //   479: goto -> 106
    //   482: return
    //   483: aload_0
    //   484: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   489: iconst_m1
    //   490: if_icmpeq -> 32
    //   493: dload #4
    //   495: aload_3
    //   496: aload_2
    //   497: aload_0
    //   498: <illegal opcode> test : (Lnw;)Ljava/util/function/Predicate;
    //   503: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)D
    //   508: dcmpl
    //   509: ifgt -> 196
    //   512: goto -> 32
    //   515: aload_0
    //   516: aload_3
    //   517: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   522: ifne -> 196
    //   525: aload_3
    //   526: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   531: ifne -> 277
    //   534: goto -> 196
    //   537: ldc_w -1059781734
    //   540: ldc_w -2084203721
    //   543: isub
    //   544: ldc_w -1828732803
    //   547: ixor
    //   548: istore #10
    //   550: goto -> 143
    //   553: aload_0
    //   554: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   559: <illegal opcode> JNT : (I)V
    //   564: goto -> 277
  }
  
  public boolean rabn(class_1799 paramclass_1799) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   17: ifeq -> 61
    //   20: aload_1
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   26: aload_1
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   32: isub
    //   33: aload_1
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   39: aload_0
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   50: imul
    //   51: bipush #100
    //   53: idiv
    //   54: if_icmpge -> 61
    //   57: iconst_1
    //   58: goto -> 65
    //   61: iconst_0
    //   62: goto -> 65
    //   65: ireturn
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1251
    //   3: iushr
    //   4: goto -> 854
    //   7: aload_0
    //   8: aload #7
    //   10: aload #5
    //   12: aload #6
    //   14: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   17: goto -> 1326
    //   20: bipush #58
    //   22: goto -> 1430
    //   25: iand
    //   26: goto -> 776
    //   29: ixor
    //   30: goto -> 1145
    //   33: iconst_0
    //   34: goto -> 1382
    //   37: ldc_w 1000449881
    //   40: goto -> 493
    //   43: if_icmpge -> 376
    //   46: goto -> 156
    //   49: ior
    //   50: goto -> 56
    //   53: goto -> 1371
    //   56: ldc_w 144709381
    //   59: goto -> 927
    //   62: isub
    //   63: goto -> 1404
    //   66: iand
    //   67: iconst_2
    //   68: goto -> 533
    //   71: ldc_w 300686216
    //   74: goto -> 29
    //   77: dup
    //   78: ldc_w 65472
    //   81: goto -> 577
    //   84: bipush #84
    //   86: iadd
    //   87: goto -> 77
    //   90: dup
    //   91: goto -> 3
    //   94: dup2_x2
    //   95: pop2
    //   96: dup2_x2
    //   97: dup2_x1
    //   98: pop2
    //   99: invokevirtual setCharAt : (IC)V
    //   102: goto -> 489
    //   105: ixor
    //   106: goto -> 991
    //   109: ior
    //   110: goto -> 556
    //   113: bipush #63
    //   115: isub
    //   116: goto -> 414
    //   119: ldc_w 1811965650
    //   122: goto -> 1298
    //   125: isub
    //   126: goto -> 214
    //   129: ldc_w 610161388
    //   132: goto -> 1294
    //   135: ldc_w -868220350
    //   138: goto -> 429
    //   141: dup
    //   142: ldc_w 65024
    //   145: goto -> 977
    //   148: ishl
    //   149: goto -> 965
    //   152: iand
    //   153: goto -> 1130
    //   156: pop
    //   157: goto -> 1123
    //   160: ldc_w -1114969366
    //   163: goto -> 685
    //   166: iand
    //   167: bipush #12
    //   169: goto -> 832
    //   172: ior
    //   173: goto -> 437
    //   176: iand
    //   177: goto -> 692
    //   180: dup
    //   181: goto -> 230
    //   184: ldc_w 267916504
    //   187: goto -> 125
    //   190: ixor
    //   191: goto -> 1205
    //   194: ior
    //   195: goto -> 849
    //   198: bipush #26
    //   200: iadd
    //   201: goto -> 1320
    //   204: dup
    //   205: goto -> 1279
    //   208: ldc_w 1664916402
    //   211: goto -> 583
    //   214: ldc_w 2065239337
    //   217: goto -> 1336
    //   220: ishr
    //   221: swap
    //   222: iconst_0
    //   223: goto -> 823
    //   226: isub
    //   227: goto -> 681
    //   230: ldc_w 61440
    //   233: goto -> 1108
    //   236: ior
    //   237: goto -> 1344
    //   240: ldc_w -1648288832
    //   243: goto -> 1135
    //   246: iadd
    //   247: goto -> 20
    //   250: ixor
    //   251: goto -> 1386
    //   254: aload_3
    //   255: iconst_4
    //   256: aaload
    //   257: checkcast java/lang/Integer
    //   260: invokevirtual intValue : ()I
    //   263: istore #10
    //   265: goto -> 1065
    //   268: dup
    //   269: goto -> 697
    //   272: ixor
    //   273: goto -> 180
    //   276: ixor
    //   277: goto -> 754
    //   280: if_icmpge -> 602
    //   283: goto -> 362
    //   286: ldc_w 720615474
    //   289: goto -> 983
    //   292: iadd
    //   293: goto -> 655
    //   296: iand
    //   297: bipush #10
    //   299: goto -> 954
    //   302: iadd
    //   303: goto -> 1391
    //   306: goto -> 838
    //   309: iand
    //   310: goto -> 119
    //   313: pop2
    //   314: invokevirtual toString : ()Ljava/lang/String;
    //   317: ldc nw
    //   319: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   322: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   325: astore #6
    //   327: aload_3
    //   328: iconst_3
    //   329: aaload
    //   330: checkcast java/lang/String
    //   333: new java/lang/StringBuilder
    //   336: dup
    //   337: dup2_x1
    //   338: pop2
    //   339: invokespecial <init> : (Ljava/lang/String;)V
    //   342: ldc_w -678947791
    //   345: goto -> 872
    //   348: astore_0
    //   349: new java/lang/invoke/MutableCallSite
    //   352: dup
    //   353: aload_0
    //   354: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   357: areturn
    //   358: ior
    //   359: goto -> 135
    //   362: pop
    //   363: goto -> 465
    //   366: ixor
    //   367: goto -> 1008
    //   370: ldc_w 1266391250
    //   373: goto -> 1213
    //   376: pop2
    //   377: invokevirtual toString : ()Ljava/lang/String;
    //   380: iconst_0
    //   381: ldc nw
    //   383: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   386: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   389: astore #7
    //   391: iload #4
    //   393: goto -> 184
    //   396: sipush #242
    //   399: iadd
    //   400: goto -> 1239
    //   403: iconst_0
    //   404: ior
    //   405: goto -> 997
    //   408: ldc_w 1660180372
    //   411: goto -> 973
    //   414: dup
    //   415: ldc 64512
    //   417: goto -> 296
    //   420: ior
    //   421: goto -> 529
    //   424: ishl
    //   425: ior
    //   426: goto -> 1340
    //   429: iand
    //   430: goto -> 838
    //   433: i2c
    //   434: goto -> 204
    //   437: sipush #248
    //   440: goto -> 246
    //   443: ldc_w 879927985
    //   446: goto -> 819
    //   449: ldc_w 20779709
    //   452: goto -> 1119
    //   455: isub
    //   456: goto -> 649
    //   459: ldc 64512
    //   461: iand
    //   462: goto -> 540
    //   465: dup2
    //   466: invokevirtual charAt : (I)C
    //   469: goto -> 987
    //   472: dup2
    //   473: invokevirtual charAt : (I)C
    //   476: goto -> 1201
    //   479: iadd
    //   480: goto -> 53
    //   483: sipush #145
    //   486: goto -> 226
    //   489: pop
    //   490: goto -> 160
    //   493: iadd
    //   494: goto -> 71
    //   497: aload_3
    //   498: iconst_0
    //   499: aaload
    //   500: checkcast java/lang/Integer
    //   503: invokevirtual intValue : ()I
    //   506: istore #4
    //   508: aload_3
    //   509: iconst_1
    //   510: aaload
    //   511: checkcast java/lang/String
    //   514: new java/lang/StringBuilder
    //   517: dup
    //   518: dup2_x1
    //   519: pop2
    //   520: invokespecial <init> : (Ljava/lang/String;)V
    //   523: ldc_w 2089379575
    //   526: goto -> 1073
    //   529: iconst_1
    //   530: goto -> 49
    //   533: ishr
    //   534: swap
    //   535: bipush #14
    //   537: goto -> 911
    //   540: bipush #10
    //   542: ishr
    //   543: goto -> 768
    //   546: ldc_w 668943343
    //   549: goto -> 276
    //   552: isub
    //   553: goto -> 633
    //   556: ldc_w -1061396473
    //   559: goto -> 888
    //   562: ishr
    //   563: swap
    //   564: bipush #7
    //   566: goto -> 1302
    //   569: pop
    //   570: goto -> 472
    //   573: dup2
    //   574: goto -> 280
    //   577: iand
    //   578: bipush #6
    //   580: goto -> 1397
    //   583: ixor
    //   584: goto -> 408
    //   587: ldc_w 668943343
    //   590: goto -> 105
    //   593: iand
    //   594: goto -> 922
    //   597: ishl
    //   598: ior
    //   599: goto -> 710
    //   602: pop2
    //   603: invokevirtual toString : ()Ljava/lang/String;
    //   606: astore #5
    //   608: aload_3
    //   609: iconst_2
    //   610: aaload
    //   611: checkcast java/lang/String
    //   614: new java/lang/StringBuilder
    //   617: dup
    //   618: dup2_x1
    //   619: pop2
    //   620: invokespecial <init> : (Ljava/lang/String;)V
    //   623: ldc_w 1749279297
    //   626: goto -> 129
    //   629: dup2
    //   630: goto -> 1349
    //   633: ldc_w 1108119320
    //   636: goto -> 455
    //   639: sipush #131
    //   642: goto -> 896
    //   645: ishl
    //   646: goto -> 236
    //   649: ldc_w 936404137
    //   652: goto -> 1416
    //   655: goto -> 900
    //   658: new java/lang/UnsupportedOperationException
    //   661: dup
    //   662: ldc_w 'Unsupported handle type!'
    //   665: invokespecial <init> : (Ljava/lang/String;)V
    //   668: athrow
    //   669: dup
    //   670: goto -> 1290
    //   673: dup2
    //   674: goto -> 43
    //   677: ixor
    //   678: goto -> 744
    //   681: i2c
    //   682: goto -> 1359
    //   685: ldc_w -1774754073
    //   688: ishr
    //   689: goto -> 403
    //   692: bipush #15
    //   694: goto -> 1314
    //   697: ldc 65408
    //   699: goto -> 152
    //   702: ixor
    //   703: goto -> 961
    //   706: ishl
    //   707: goto -> 172
    //   710: dup
    //   711: ldc_w 65532
    //   714: goto -> 66
    //   717: ldc_w 752176985
    //   720: goto -> 1355
    //   723: aload_0
    //   724: aload #7
    //   726: aload #5
    //   728: aload #6
    //   730: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   733: goto -> 1326
    //   736: ixor
    //   737: goto -> 1040
    //   740: iadd
    //   741: goto -> 1209
    //   744: ldc_w 1660180372
    //   747: goto -> 1434
    //   750: isub
    //   751: goto -> 1420
    //   754: ldc_w 1740585067
    //   757: goto -> 760
    //   760: iadd
    //   761: goto -> 1086
    //   764: dup
    //   765: goto -> 94
    //   768: swap
    //   769: bipush #6
    //   771: ishl
    //   772: ior
    //   773: goto -> 1307
    //   776: bipush #16
    //   778: goto -> 220
    //   781: isub
    //   782: goto -> 433
    //   785: aload_2
    //   786: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   789: goto -> 348
    //   792: isub
    //   793: goto -> 1245
    //   796: ldc_w 1129567111
    //   799: goto -> 62
    //   802: dup
    //   803: ifnonnull -> 1326
    //   806: goto -> 878
    //   809: iadd
    //   810: goto -> 639
    //   813: ldc_w -1558517598
    //   816: goto -> 1096
    //   819: isub
    //   820: goto -> 1034
    //   823: ishl
    //   824: goto -> 194
    //   827: bipush #12
    //   829: goto -> 931
    //   832: ishr
    //   833: swap
    //   834: iconst_4
    //   835: goto -> 597
    //   838: swap
    //   839: dup
    //   840: invokevirtual length : ()I
    //   843: swap
    //   844: dup_x2
    //   845: pop
    //   846: goto -> 673
    //   849: bipush #68
    //   851: goto -> 302
    //   854: iconst_1
    //   855: goto -> 109
    //   858: isub
    //   859: goto -> 208
    //   862: pop
    //   863: goto -> 813
    //   866: ldc_w 1672879034
    //   869: goto -> 90
    //   872: ldc_w -449730171
    //   875: goto -> 702
    //   878: pop
    //   879: goto -> 497
    //   882: ldc_w 1266391250
    //   885: goto -> 1004
    //   888: iand
    //   889: goto -> 292
    //   892: isub
    //   893: goto -> 1196
    //   896: iadd
    //   897: goto -> 483
    //   900: swap
    //   901: dup
    //   902: invokevirtual length : ()I
    //   905: swap
    //   906: dup_x2
    //   907: pop
    //   908: goto -> 629
    //   911: ishl
    //   912: ior
    //   913: goto -> 396
    //   916: ldc_w 724412273
    //   919: goto -> 750
    //   922: bipush #9
    //   924: goto -> 1021
    //   927: iand
    //   928: goto -> 1438
    //   931: ishr
    //   932: swap
    //   933: iconst_4
    //   934: goto -> 645
    //   937: ldc 32768
    //   939: goto -> 176
    //   942: ldc_w 1108119320
    //   945: goto -> 792
    //   948: ldc_w 655772847
    //   951: goto -> 552
    //   954: ishr
    //   955: swap
    //   956: bipush #6
    //   958: goto -> 1263
    //   961: iconst_0
    //   962: goto -> 358
    //   965: ior
    //   966: goto -> 1028
    //   969: ior
    //   970: goto -> 1234
    //   973: ixor
    //   974: goto -> 1217
    //   977: iand
    //   978: bipush #9
    //   980: goto -> 562
    //   983: ixor
    //   984: goto -> 796
    //   987: dup
    //   988: goto -> 459
    //   991: ldc_w 1740585067
    //   994: goto -> 1017
    //   997: sipush #8227
    //   1000: iand
    //   1001: goto -> 479
    //   1004: ixor
    //   1005: goto -> 546
    //   1008: dup
    //   1009: goto -> 937
    //   1012: iconst_2
    //   1013: ishr
    //   1014: goto -> 1079
    //   1017: iadd
    //   1018: goto -> 443
    //   1021: ishr
    //   1022: swap
    //   1023: bipush #7
    //   1025: goto -> 706
    //   1028: sipush #182
    //   1031: goto -> 781
    //   1034: ldc_w 1664916402
    //   1037: goto -> 677
    //   1040: ldc_w 655772847
    //   1043: goto -> 1100
    //   1046: ixor
    //   1047: goto -> 286
    //   1050: aload_0
    //   1051: aload #7
    //   1053: aload #5
    //   1055: aload #6
    //   1057: ldc nw
    //   1059: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1062: goto -> 1326
    //   1065: getstatic nw.hwd : [Ljava/lang/invoke/MethodHandle;
    //   1068: iload #10
    //   1070: goto -> 882
    //   1073: ldc_w 1819437010
    //   1076: goto -> 309
    //   1079: swap
    //   1080: bipush #14
    //   1082: ishl
    //   1083: goto -> 969
    //   1086: ldc_w 879927985
    //   1089: goto -> 858
    //   1092: iadd
    //   1093: goto -> 449
    //   1096: dup
    //   1097: goto -> 420
    //   1100: isub
    //   1101: goto -> 942
    //   1104: iadd
    //   1105: goto -> 1139
    //   1108: iand
    //   1109: goto -> 827
    //   1112: ishr
    //   1113: swap
    //   1114: bipush #9
    //   1116: goto -> 148
    //   1119: ixor
    //   1120: goto -> 37
    //   1123: dup2
    //   1124: invokevirtual charAt : (I)C
    //   1127: goto -> 198
    //   1130: bipush #7
    //   1132: goto -> 1112
    //   1135: iand
    //   1136: goto -> 900
    //   1139: sipush #128
    //   1142: goto -> 366
    //   1145: lookupswitch default -> 658, 142481179 -> 1223, 958892032 -> 723, 1378993236 -> 723, 1716184825 -> 7, 2021056732 -> 1050
    //   1196: bipush #83
    //   1198: goto -> 809
    //   1201: dup
    //   1202: goto -> 1272
    //   1205: aaload
    //   1206: goto -> 802
    //   1209: dup
    //   1210: goto -> 1410
    //   1213: ixor
    //   1214: goto -> 587
    //   1217: ldc_w 752176985
    //   1220: goto -> 736
    //   1223: aload_0
    //   1224: aload #7
    //   1226: aload #6
    //   1228: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1231: goto -> 1326
    //   1234: bipush #51
    //   1236: goto -> 250
    //   1239: bipush #85
    //   1241: ixor
    //   1242: goto -> 113
    //   1245: ldc_w 936404137
    //   1248: goto -> 190
    //   1251: goto -> 254
    //   1254: swap
    //   1255: aastore
    //   1256: goto -> 785
    //   1259: ior
    //   1260: goto -> 669
    //   1263: ishl
    //   1264: ior
    //   1265: goto -> 141
    //   1268: pop
    //   1269: goto -> 866
    //   1272: ldc_w 65532
    //   1275: iand
    //   1276: goto -> 1012
    //   1279: dup2_x2
    //   1280: pop2
    //   1281: dup2_x2
    //   1282: dup2_x1
    //   1283: pop2
    //   1284: invokevirtual setCharAt : (IC)V
    //   1287: goto -> 1268
    //   1290: iconst_0
    //   1291: goto -> 25
    //   1294: ishr
    //   1295: goto -> 33
    //   1298: ixor
    //   1299: goto -> 1371
    //   1302: ishl
    //   1303: ior
    //   1304: goto -> 84
    //   1307: dup
    //   1308: ldc_w 61440
    //   1311: goto -> 166
    //   1314: ishr
    //   1315: swap
    //   1316: iconst_1
    //   1317: goto -> 1426
    //   1320: sipush #199
    //   1323: goto -> 1104
    //   1326: dup
    //   1327: getstatic nw.hwd : [Ljava/lang/invoke/MethodHandle;
    //   1330: swap
    //   1331: iload #10
    //   1333: goto -> 370
    //   1336: iadd
    //   1337: goto -> 916
    //   1340: i2c
    //   1341: goto -> 764
    //   1344: bipush #84
    //   1346: goto -> 740
    //   1349: if_icmpge -> 313
    //   1352: goto -> 569
    //   1355: ixor
    //   1356: goto -> 948
    //   1359: dup
    //   1360: dup2_x2
    //   1361: pop2
    //   1362: dup2_x2
    //   1363: dup2_x1
    //   1364: pop2
    //   1365: invokevirtual setCharAt : (IC)V
    //   1368: goto -> 862
    //   1371: swap
    //   1372: dup
    //   1373: invokevirtual length : ()I
    //   1376: swap
    //   1377: dup_x2
    //   1378: pop
    //   1379: goto -> 573
    //   1382: ior
    //   1383: goto -> 240
    //   1386: bipush #113
    //   1388: goto -> 272
    //   1391: sipush #223
    //   1394: goto -> 892
    //   1397: ishr
    //   1398: swap
    //   1399: bipush #10
    //   1401: goto -> 424
    //   1404: ldc_w 1125952745
    //   1407: goto -> 1092
    //   1410: ldc_w 65024
    //   1413: goto -> 593
    //   1416: ixor
    //   1417: goto -> 1254
    //   1420: ldc_w 446513410
    //   1423: goto -> 1046
    //   1426: ishl
    //   1427: goto -> 1259
    //   1430: ixor
    //   1431: goto -> 268
    //   1434: ixor
    //   1435: goto -> 717
    //   1438: iadd
    //   1439: goto -> 306
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1065
    //   3: ldc_w 726700575
    //   6: goto -> 80
    //   9: new java/lang/UnsupportedOperationException
    //   12: dup
    //   13: ldc_w 'Unsupported handle type!'
    //   16: invokespecial <init> : (Ljava/lang/String;)V
    //   19: athrow
    //   20: iadd
    //   21: goto -> 171
    //   24: ixor
    //   25: goto -> 119
    //   28: ixor
    //   29: goto -> 125
    //   32: iadd
    //   33: goto -> 967
    //   36: iand
    //   37: goto -> 382
    //   40: ldc_w 20188667
    //   43: goto -> 457
    //   46: iconst_0
    //   47: istore #11
    //   49: aload_3
    //   50: iconst_4
    //   51: aaload
    //   52: checkcast java/lang/Integer
    //   55: invokevirtual intValue : ()I
    //   58: istore #10
    //   60: goto -> 568
    //   63: ldc_w 2006873336
    //   66: goto -> 1249
    //   69: ixor
    //   70: goto -> 32
    //   73: dup
    //   74: ifnonnull -> 387
    //   77: goto -> 248
    //   80: isub
    //   81: goto -> 1370
    //   84: sipush #247
    //   87: goto -> 888
    //   90: ishr
    //   91: swap
    //   92: bipush #16
    //   94: goto -> 548
    //   97: ior
    //   98: goto -> 616
    //   101: iadd
    //   102: goto -> 1212
    //   105: dup
    //   106: goto -> 1383
    //   109: ldc_w 20188667
    //   112: goto -> 720
    //   115: iadd
    //   116: goto -> 1285
    //   119: ldc_w 544547318
    //   122: goto -> 115
    //   125: ldc_w 2006873336
    //   128: goto -> 637
    //   131: ldc_w 303360
    //   134: goto -> 403
    //   137: ldc_w 784645548
    //   140: goto -> 767
    //   143: dup
    //   144: goto -> 672
    //   147: iand
    //   148: goto -> 1409
    //   151: bipush #113
    //   153: goto -> 794
    //   156: iand
    //   157: goto -> 892
    //   160: pop
    //   161: goto -> 308
    //   164: ishr
    //   165: swap
    //   166: bipush #7
    //   168: goto -> 606
    //   171: bipush #113
    //   173: goto -> 1092
    //   176: iand
    //   177: goto -> 522
    //   180: pop
    //   181: goto -> 1312
    //   184: ldc_w 330072512
    //   187: goto -> 28
    //   190: dup2_x2
    //   191: pop2
    //   192: dup2_x2
    //   193: dup2_x1
    //   194: pop2
    //   195: invokevirtual setCharAt : (IC)V
    //   198: goto -> 160
    //   201: bipush #16
    //   203: goto -> 839
    //   206: iadd
    //   207: goto -> 40
    //   210: iadd
    //   211: goto -> 593
    //   214: ldc_w 1531935298
    //   217: goto -> 1224
    //   220: ishr
    //   221: swap
    //   222: bipush #12
    //   224: goto -> 395
    //   227: ldc_w -630847966
    //   230: isub
    //   231: goto -> 621
    //   234: ldc_w 1119042846
    //   237: goto -> 1414
    //   240: ixor
    //   241: goto -> 647
    //   244: ior
    //   245: goto -> 580
    //   248: pop
    //   249: goto -> 552
    //   252: pop2
    //   253: invokevirtual toString : ()Ljava/lang/String;
    //   256: iconst_0
    //   257: ldc nw
    //   259: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   262: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   265: astore #6
    //   267: aload_3
    //   268: iconst_3
    //   269: aaload
    //   270: checkcast java/lang/String
    //   273: new java/lang/StringBuilder
    //   276: dup
    //   277: dup2_x1
    //   278: pop2
    //   279: invokespecial <init> : (Ljava/lang/String;)V
    //   282: ldc_w 1811367122
    //   285: goto -> 931
    //   288: dup
    //   289: goto -> 993
    //   292: ior
    //   293: goto -> 131
    //   296: isub
    //   297: goto -> 143
    //   300: iconst_1
    //   301: goto -> 1150
    //   304: iconst_0
    //   305: goto -> 90
    //   308: ldc_w 1300728822
    //   311: goto -> 1241
    //   314: ldc_w 65024
    //   317: goto -> 976
    //   320: ixor
    //   321: goto -> 430
    //   324: ishr
    //   325: swap
    //   326: bipush #10
    //   328: goto -> 851
    //   331: ixor
    //   332: goto -> 1253
    //   335: iadd
    //   336: goto -> 864
    //   339: ishl
    //   340: goto -> 1019
    //   343: bipush #11
    //   345: ishr
    //   346: goto -> 970
    //   349: ixor
    //   350: goto -> 900
    //   353: ldc_w 1924976904
    //   356: goto -> 1140
    //   359: iadd
    //   360: goto -> 427
    //   363: swap
    //   364: dup
    //   365: invokevirtual length : ()I
    //   368: swap
    //   369: dup_x2
    //   370: pop
    //   371: goto -> 1096
    //   374: iadd
    //   375: goto -> 980
    //   378: iconst_0
    //   379: goto -> 292
    //   382: bipush #6
    //   384: goto -> 324
    //   387: iload #11
    //   389: ifeq -> 686
    //   392: goto -> 1037
    //   395: ishl
    //   396: goto -> 696
    //   399: isub
    //   400: goto -> 739
    //   403: iand
    //   404: goto -> 956
    //   407: if_icmpge -> 812
    //   410: goto -> 180
    //   413: aaload
    //   414: goto -> 73
    //   417: ixor
    //   418: goto -> 137
    //   421: ldc_w 65024
    //   424: goto -> 176
    //   427: goto -> 363
    //   430: ldc_w 1494114987
    //   433: goto -> 24
    //   436: if_icmpge -> 252
    //   439: goto -> 983
    //   442: ixor
    //   443: goto -> 537
    //   446: bipush #9
    //   448: goto -> 164
    //   451: ldc_w 691565902
    //   454: goto -> 1061
    //   457: ixor
    //   458: goto -> 451
    //   461: if_icmpge -> 493
    //   464: goto -> 668
    //   467: ldc_w 1005777560
    //   470: goto -> 1040
    //   473: sipush #166
    //   476: goto -> 757
    //   479: ixor
    //   480: goto -> 1013
    //   483: ldc 63488
    //   485: iand
    //   486: goto -> 343
    //   489: ixor
    //   490: goto -> 359
    //   493: pop2
    //   494: invokevirtual toString : ()Ljava/lang/String;
    //   497: ldc nw
    //   499: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   502: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   505: invokevirtual returnType : ()Ljava/lang/Class;
    //   508: astore #7
    //   510: aload_0
    //   511: aload #6
    //   513: aload #5
    //   515: aload #7
    //   517: iload #4
    //   519: goto -> 1076
    //   522: bipush #9
    //   524: goto -> 1054
    //   527: iand
    //   528: goto -> 304
    //   531: ldc_w 1293843052
    //   534: goto -> 320
    //   537: swap
    //   538: dup
    //   539: invokevirtual length : ()I
    //   542: swap
    //   543: dup_x2
    //   544: pop
    //   545: goto -> 682
    //   548: ishl
    //   549: goto -> 896
    //   552: goto -> 1338
    //   555: bipush #120
    //   557: goto -> 101
    //   560: ixor
    //   561: goto -> 1120
    //   564: iadd
    //   565: goto -> 700
    //   568: getstatic nw.hwd : [Ljava/lang/invoke/MethodHandle;
    //   571: iload #10
    //   573: goto -> 184
    //   576: imul
    //   577: goto -> 1399
    //   580: sipush #164
    //   583: goto -> 598
    //   586: sipush #195
    //   589: ixor
    //   590: goto -> 631
    //   593: bipush #123
    //   595: goto -> 753
    //   598: isub
    //   599: goto -> 602
    //   602: iconst_5
    //   603: goto -> 20
    //   606: ishl
    //   607: goto -> 97
    //   610: ldc_w 548060159
    //   613: goto -> 417
    //   616: bipush #107
    //   618: goto -> 1158
    //   621: imul
    //   622: goto -> 378
    //   625: ldc_w 411176339
    //   628: goto -> 999
    //   631: sipush #185
    //   634: goto -> 210
    //   637: ixor
    //   638: goto -> 870
    //   641: ldc_w 1293843052
    //   644: goto -> 1100
    //   647: bipush #35
    //   649: goto -> 331
    //   652: ldc_w 65472
    //   655: goto -> 36
    //   658: ior
    //   659: goto -> 1319
    //   662: ldc_w -880358457
    //   665: goto -> 1308
    //   668: pop
    //   669: goto -> 1234
    //   672: ldc_w 65532
    //   675: goto -> 156
    //   678: i2c
    //   679: goto -> 952
    //   682: dup2
    //   683: goto -> 407
    //   686: dup
    //   687: getstatic nw.hwd : [Ljava/lang/invoke/MethodHandle;
    //   690: swap
    //   691: iload #10
    //   693: goto -> 946
    //   696: ior
    //   697: goto -> 1245
    //   700: ldc_w 726700575
    //   703: goto -> 1418
    //   706: dup
    //   707: goto -> 1304
    //   710: ldc_w 1317153126
    //   713: goto -> 1162
    //   716: pop
    //   717: goto -> 905
    //   720: ixor
    //   721: goto -> 788
    //   724: ldc_w 1470135656
    //   727: goto -> 1277
    //   730: dup
    //   731: goto -> 483
    //   734: bipush #34
    //   736: goto -> 349
    //   739: ldc_w -1124706614
    //   742: goto -> 442
    //   745: ishl
    //   746: goto -> 927
    //   749: dup2
    //   750: goto -> 461
    //   753: ixor
    //   754: goto -> 1082
    //   757: isub
    //   758: goto -> 105
    //   761: ldc_w -264420726
    //   764: goto -> 662
    //   767: iadd
    //   768: goto -> 625
    //   771: nop
    //   772: nop
    //   773: nop
    //   774: nop
    //   775: nop
    //   776: athrow
    //   777: dup2
    //   778: ishr
    //   779: goto -> 1375
    //   782: ldc_w 1344792069
    //   785: goto -> 1088
    //   788: ldc_w 691565902
    //   791: goto -> 564
    //   794: iadd
    //   795: goto -> 288
    //   798: iconst_0
    //   799: goto -> 802
    //   802: iand
    //   803: goto -> 201
    //   806: ldc_w 1464260981
    //   809: goto -> 576
    //   812: pop2
    //   813: invokevirtual toString : ()Ljava/lang/String;
    //   816: astore #5
    //   818: aload_3
    //   819: iconst_2
    //   820: aaload
    //   821: checkcast java/lang/String
    //   824: new java/lang/StringBuilder
    //   827: dup
    //   828: dup2_x1
    //   829: pop2
    //   830: invokespecial <init> : (Ljava/lang/String;)V
    //   833: ldc_w 295623429
    //   836: goto -> 806
    //   839: ishr
    //   840: swap
    //   841: iconst_0
    //   842: goto -> 745
    //   845: ishr
    //   846: swap
    //   847: iconst_4
    //   848: goto -> 1050
    //   851: ishl
    //   852: goto -> 1154
    //   855: bipush #9
    //   857: goto -> 240
    //   860: isub
    //   861: goto -> 473
    //   864: ldc_w 601846245
    //   867: goto -> 206
    //   870: ldc_w 1005777560
    //   873: goto -> 1281
    //   876: pop
    //   877: goto -> 761
    //   880: ixor
    //   881: goto -> 374
    //   884: i2c
    //   885: goto -> 911
    //   888: ixor
    //   889: goto -> 1405
    //   892: iconst_2
    //   893: goto -> 1297
    //   896: ior
    //   897: goto -> 855
    //   900: bipush #56
    //   902: goto -> 1068
    //   905: ldc_w 1852521000
    //   908: goto -> 706
    //   911: dup
    //   912: dup2_x2
    //   913: pop2
    //   914: dup2_x2
    //   915: dup2_x1
    //   916: pop2
    //   917: invokevirtual setCharAt : (IC)V
    //   920: goto -> 876
    //   923: iadd
    //   924: goto -> 300
    //   927: ior
    //   928: goto -> 151
    //   931: ldc_w -1942511925
    //   934: goto -> 227
    //   937: dup
    //   938: goto -> 652
    //   941: bipush #34
    //   943: goto -> 560
    //   946: ldc_w 330072512
    //   949: goto -> 1072
    //   952: dup
    //   953: goto -> 190
    //   956: swap
    //   957: dup
    //   958: invokevirtual length : ()I
    //   961: swap
    //   962: dup_x2
    //   963: pop
    //   964: goto -> 749
    //   967: goto -> 956
    //   970: swap
    //   971: iconst_5
    //   972: ishl
    //   973: goto -> 244
    //   976: iand
    //   977: goto -> 446
    //   980: goto -> 537
    //   983: pop
    //   984: goto -> 1263
    //   987: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   990: goto -> 387
    //   993: ldc_w 65535
    //   996: goto -> 527
    //   999: iadd
    //   1000: goto -> 353
    //   1003: ldc_w 61440
    //   1006: goto -> 147
    //   1009: ior
    //   1010: goto -> 941
    //   1013: ldc_w 544547318
    //   1016: goto -> 335
    //   1019: ior
    //   1020: goto -> 734
    //   1023: ixor
    //   1024: goto -> 363
    //   1027: astore_0
    //   1028: new java/lang/invoke/MutableCallSite
    //   1031: dup
    //   1032: aload_0
    //   1033: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1036: areturn
    //   1037: goto -> 1270
    //   1040: isub
    //   1041: goto -> 641
    //   1044: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1047: goto -> 387
    //   1050: ishl
    //   1051: goto -> 1009
    //   1054: ishr
    //   1055: swap
    //   1056: bipush #7
    //   1058: goto -> 339
    //   1061: iadd
    //   1062: goto -> 3
    //   1065: goto -> 46
    //   1068: iadd
    //   1069: goto -> 678
    //   1072: ixor
    //   1073: goto -> 63
    //   1076: ldc_w 1898208107
    //   1079: goto -> 1216
    //   1082: sipush #196
    //   1085: goto -> 860
    //   1088: isub
    //   1089: goto -> 214
    //   1092: ixor
    //   1093: goto -> 555
    //   1096: dup2
    //   1097: goto -> 436
    //   1100: ixor
    //   1101: goto -> 1134
    //   1104: iand
    //   1105: goto -> 1220
    //   1108: dup
    //   1109: dup2_x2
    //   1110: pop2
    //   1111: dup2_x2
    //   1112: dup2_x1
    //   1113: pop2
    //   1114: invokevirtual setCharAt : (IC)V
    //   1117: goto -> 716
    //   1120: dup
    //   1121: goto -> 421
    //   1124: iadd
    //   1125: goto -> 724
    //   1128: ldc_w 478073339
    //   1131: goto -> 1124
    //   1134: ldc_w 1494114987
    //   1137: goto -> 479
    //   1140: ixor
    //   1141: goto -> 782
    //   1144: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1147: goto -> 387
    //   1150: iadd
    //   1151: goto -> 884
    //   1154: ior
    //   1155: goto -> 84
    //   1158: iadd
    //   1159: goto -> 1394
    //   1162: ldc_w 1718520926
    //   1165: iadd
    //   1166: goto -> 399
    //   1169: lookupswitch default -> 9, 972560513 -> 987, 1025389971 -> 1388, 1959269831 -> 1144, 2073141075 -> 1044
    //   1212: dup
    //   1213: goto -> 1003
    //   1216: iadd
    //   1217: goto -> 234
    //   1220: iconst_4
    //   1221: goto -> 220
    //   1224: iadd
    //   1225: goto -> 1128
    //   1228: ldc_w -1784797369
    //   1231: goto -> 69
    //   1234: dup2
    //   1235: invokevirtual charAt : (I)C
    //   1238: goto -> 586
    //   1241: dup
    //   1242: goto -> 777
    //   1245: dup
    //   1246: goto -> 314
    //   1249: ixor
    //   1250: goto -> 467
    //   1253: sipush #128
    //   1256: goto -> 296
    //   1259: ishl
    //   1260: goto -> 658
    //   1263: dup2
    //   1264: invokevirtual charAt : (I)C
    //   1267: goto -> 730
    //   1270: aload_2
    //   1271: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1274: goto -> 1027
    //   1277: isub
    //   1278: goto -> 1169
    //   1281: isub
    //   1282: goto -> 531
    //   1285: ldc_w 601846245
    //   1288: goto -> 1334
    //   1291: sipush #311
    //   1294: goto -> 489
    //   1297: ishr
    //   1298: swap
    //   1299: bipush #14
    //   1301: goto -> 1259
    //   1304: isub
    //   1305: goto -> 1330
    //   1308: imul
    //   1309: goto -> 1228
    //   1312: dup2
    //   1313: invokevirtual charAt : (I)C
    //   1316: goto -> 1323
    //   1319: i2c
    //   1320: goto -> 1108
    //   1323: sipush #135
    //   1326: isub
    //   1327: goto -> 937
    //   1330: iconst_1
    //   1331: goto -> 880
    //   1334: iadd
    //   1335: goto -> 109
    //   1338: aload_3
    //   1339: iconst_0
    //   1340: aaload
    //   1341: checkcast java/lang/Integer
    //   1344: invokevirtual intValue : ()I
    //   1347: istore #4
    //   1349: aload_3
    //   1350: iconst_1
    //   1351: aaload
    //   1352: checkcast java/lang/String
    //   1355: new java/lang/StringBuilder
    //   1358: dup
    //   1359: dup2_x1
    //   1360: pop2
    //   1361: invokespecial <init> : (Ljava/lang/String;)V
    //   1364: ldc_w 1910967438
    //   1367: goto -> 710
    //   1370: swap
    //   1371: aastore
    //   1372: goto -> 1270
    //   1375: iand
    //   1376: goto -> 1379
    //   1379: ishr
    //   1380: goto -> 1291
    //   1383: ldc 65520
    //   1385: goto -> 1104
    //   1388: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1391: goto -> 387
    //   1394: bipush #93
    //   1396: goto -> 923
    //   1399: ldc_w 1268733513
    //   1402: goto -> 1023
    //   1405: dup
    //   1406: goto -> 798
    //   1409: bipush #12
    //   1411: goto -> 845
    //   1414: ixor
    //   1415: goto -> 610
    //   1418: isub
    //   1419: goto -> 413
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\nw.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */