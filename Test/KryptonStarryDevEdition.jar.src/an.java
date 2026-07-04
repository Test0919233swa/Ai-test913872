import dev.krypton.native.Loader;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.class_1923;
import net.minecraft.class_2561;
import net.minecraft.class_2818;
import net.minecraft.class_6574;

public class an extends usf {
  public double[] do;
  
  public class_6574 tr;
  
  public ExecutorService hmv;
  
  public HashSet snf;
  
  public int tqf;
  
  public int pcf;
  
  public volatile boolean rbj;
  
  public volatile boolean iem;
  
  public static final MethodHandle[] zhv = new MethodHandle[(0x12209E9C | 0x12209E9C) ^ 0x12209E2B];
  
  public an() {
    // Byte code:
    //   0: goto -> 187
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: ldc 1233670411
    //   11: dup
    //   12: iushr
    //   13: iconst_0
    //   14: ior
    //   15: ldc 1693617904
    //   17: iand
    //   18: ldc '穀ﭬﮔפּ﮼襤謁﯌﮼ﮤﭬלּﭬﮜ﯌﮼襤לּﭤ﯌ﮔﭼ﮼襤שּׁ﯄襤הּבֿפּ﮴ﮜלּﭼ襤ﮄבֿﯔבֿﮄ襤磻梅ﮜﮔ﯌﯄謁戴瘝襤ﮜﮔﮄﯬ塞'
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   25: checkcast java/lang/StringBuilder
    //   28: goto -> 31
    //   31: swap
    //   32: ldc 2128065866
    //   34: dup
    //   35: ishr
    //   36: bipush #56
    //   38: ior
    //   39: ldc 597707322
    //   41: iand
    //   42: dup2
    //   43: if_icmpge -> 115
    //   46: pop
    //   47: dup2
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   53: dup
    //   54: ldc 61440
    //   56: iand
    //   57: bipush #12
    //   59: ishr
    //   60: swap
    //   61: iconst_4
    //   62: ishl
    //   63: ior
    //   64: bipush #72
    //   66: isub
    //   67: bipush #120
    //   69: iadd
    //   70: dup
    //   71: ldc 65408
    //   73: iand
    //   74: bipush #7
    //   76: ishr
    //   77: swap
    //   78: bipush #9
    //   80: ishl
    //   81: ior
    //   82: sipush #252
    //   85: iadd
    //   86: i2c
    //   87: dup
    //   88: dup2_x2
    //   89: pop2
    //   90: dup2_x2
    //   91: dup2_x1
    //   92: pop2
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   98: pop
    //   99: ldc -1492422314
    //   101: ldc -960631495
    //   103: ldc -852480063
    //   105: isub
    //   106: iand
    //   107: ldc -1593233071
    //   109: ixor
    //   110: iadd
    //   111: swap
    //   112: goto -> 31
    //   115: pop2
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   121: iconst_m1
    //   122: <illegal opcode> JNT : ()Lyb;
    //   127: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   130: aload_0
    //   131: bipush #8
    //   133: newarray double
    //   135: dup
    //   136: iconst_0
    //   137: dconst_1
    //   138: dastore
    //   139: dup
    //   140: iconst_1
    //   141: ldc2_w 0.875
    //   144: dastore
    //   145: dup
    //   146: iconst_2
    //   147: ldc2_w 0.75
    //   150: dastore
    //   151: dup
    //   152: iconst_3
    //   153: ldc2_w 0.625
    //   156: dastore
    //   157: dup
    //   158: iconst_4
    //   159: ldc2_w 0.5
    //   162: dastore
    //   163: dup
    //   164: iconst_5
    //   165: ldc2_w 0.375
    //   168: dastore
    //   169: dup
    //   170: bipush #6
    //   172: ldc2_w 0.25
    //   175: dastore
    //   176: dup
    //   177: bipush #7
    //   179: ldc2_w 0.125
    //   182: dastore
    //   183: putfield do : [D
    //   186: return
    //   187: goto -> 190
    //   190: aload_0
    //   191: ldc 1552358167
    //   193: ldc -1770244987
    //   195: ixor
    //   196: iconst_0
    //   197: ior
    //   198: ldc 268701705
    //   200: iand
    //   201: ldc '새쨈쵈쮈쫈레솈쩈쮈줈쥈첈'
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   208: checkcast java/lang/StringBuilder
    //   211: goto -> 214
    //   214: swap
    //   215: ldc 1143051233
    //   217: dup
    //   218: ishr
    //   219: ldc 571525628
    //   221: ixor
    //   222: dup2
    //   223: if_icmpge -> 3
    //   226: pop
    //   227: dup2
    //   228: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   233: dup
    //   234: ldc 61440
    //   236: iand
    //   237: bipush #12
    //   239: ishr
    //   240: swap
    //   241: iconst_4
    //   242: ishl
    //   243: ior
    //   244: bipush #90
    //   246: iadd
    //   247: sipush #229
    //   250: isub
    //   251: dup
    //   252: ldc 64512
    //   254: iand
    //   255: bipush #10
    //   257: ishr
    //   258: swap
    //   259: bipush #6
    //   261: ishl
    //   262: ior
    //   263: dup
    //   264: iconst_0
    //   265: iand
    //   266: bipush #16
    //   268: ishr
    //   269: swap
    //   270: iconst_0
    //   271: ishl
    //   272: ior
    //   273: i2c
    //   274: dup
    //   275: dup2_x2
    //   276: pop2
    //   277: dup2_x2
    //   278: dup2_x1
    //   279: pop2
    //   280: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   285: pop
    //   286: ldc 1671991357
    //   288: ldc 1480309418
    //   290: imul
    //   291: iconst_1
    //   292: ior
    //   293: ldc 17039689
    //   295: iand
    //   296: iadd
    //   297: swap
    //   298: goto -> 214
  }
  
  public native void mg();
  
  public void q() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   12: ifnull -> 44
    //   15: aload_0
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   26: ifne -> 44
    //   29: aload_0
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   40: pop
    //   41: goto -> 44
    //   44: aload_0
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   50: return
  }
  
  public boolean ujo() {
    // Byte code:
    //   0: goto -> 244
    //   3: ldc -1634451692
    //   5: ldc 450234543
    //   7: ishl
    //   8: ldc 1027129169
    //   10: ixor
    //   11: istore #12
    //   13: goto -> 396
    //   16: aload_2
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   22: ifeq -> 356
    //   25: aload_2
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   31: checkcast net/minecraft/class_2818
    //   34: astore_3
    //   35: aload_3
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   41: astore #4
    //   43: aload #4
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   50: istore #5
    //   52: aload #4
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   59: istore #6
    //   61: iconst_1
    //   62: istore #7
    //   64: iload #5
    //   66: istore #8
    //   68: goto -> 681
    //   71: ldc -1052005956
    //   73: ldc 1591322950
    //   75: ixor
    //   76: ldc 274252065
    //   78: ixor
    //   79: istore #12
    //   81: goto -> 576
    //   84: iconst_0
    //   85: ireturn
    //   86: iload #10
    //   88: bipush #10
    //   90: if_icmpge -> 649
    //   93: aload_1
    //   94: iload #8
    //   96: iload #10
    //   98: iload #9
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_2680;
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   110: astore #11
    //   112: aload #11
    //   114: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   119: if_acmpeq -> 643
    //   122: iconst_0
    //   123: istore #7
    //   125: goto -> 540
    //   128: ldc_w -503703941
    //   131: ldc_w -1126296207
    //   134: ior
    //   135: ldc_w 45708224
    //   138: ior
    //   139: ldc_w 582582212
    //   142: iand
    //   143: istore #12
    //   145: goto -> 448
    //   148: ldc_w -19881112
    //   151: ldc_w -290363392
    //   154: dup2
    //   155: imul
    //   156: iand
    //   157: iand
    //   158: ldc_w -470679586
    //   161: ixor
    //   162: istore #12
    //   164: goto -> 302
    //   167: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   172: checkcast ns
    //   175: astore_1
    //   176: <illegal opcode> JNT : ()Ljava/util/List;
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   186: astore_2
    //   187: goto -> 148
    //   190: iload #12
    //   192: ldc_w 427383242
    //   195: ixor
    //   196: ldc_w 1321337443
    //   199: iadd
    //   200: ldc_w 1287961591
    //   203: iadd
    //   204: ldc_w 74432502
    //   207: ixor
    //   208: ldc_w 598315729
    //   211: isub
    //   212: ldc_w 253549686
    //   215: ixor
    //   216: lookupswitch default -> 84, 943681110 -> 167, 1231623595 -> 84
    //   244: ldc_w -1586355558
    //   247: istore #12
    //   249: goto -> 268
    //   252: ldc_w -741976815
    //   255: ldc_w 1796407772
    //   258: iand
    //   259: ldc_w -1721277321
    //   262: ixor
    //   263: istore #12
    //   265: goto -> 190
    //   268: aload_0
    //   269: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   274: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   279: ifnull -> 560
    //   282: aload_0
    //   283: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   288: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   293: ifnonnull -> 252
    //   296: goto -> 560
    //   299: goto -> 148
    //   302: iload #12
    //   304: ldc_w 642847628
    //   307: ixor
    //   308: ldc_w 650425047
    //   311: isub
    //   312: ldc_w 1272900805
    //   315: ixor
    //   316: ldc_w 867650878
    //   319: isub
    //   320: ldc_w 888506572
    //   323: isub
    //   324: ldc_w 240446640
    //   327: ixor
    //   328: lookupswitch default -> 16, -321163726 -> 673, 1845564164 -> 16
    //   356: ldc_w 1947483572
    //   359: dup
    //   360: iadd
    //   361: ldc_w 32920716
    //   364: ior
    //   365: ldc_w 66581678
    //   368: iand
    //   369: istore #12
    //   371: goto -> 302
    //   374: iinc #9, 4
    //   377: goto -> 3
    //   380: iload #9
    //   382: iload #6
    //   384: bipush #16
    //   386: iadd
    //   387: if_icmpge -> 500
    //   390: iconst_0
    //   391: istore #10
    //   393: goto -> 128
    //   396: iload #12
    //   398: ldc_w 1876111068
    //   401: iadd
    //   402: ldc_w 1435283255
    //   405: iadd
    //   406: ldc_w 2109819483
    //   409: iadd
    //   410: ldc_w 790061674
    //   413: ixor
    //   414: ldc_w 6783059
    //   417: isub
    //   418: ldc_w 1518317423
    //   421: ixor
    //   422: lookupswitch default -> 380, 270707437 -> 380, 717526080 -> 675
    //   448: iload #12
    //   450: ldc_w 409824738
    //   453: ixor
    //   454: ldc_w 190047987
    //   457: ixor
    //   458: ldc_w 1871874619
    //   461: isub
    //   462: ldc_w 1283463207
    //   465: ixor
    //   466: ldc_w 1754751560
    //   469: ixor
    //   470: ldc_w 2103741771
    //   473: ixor
    //   474: lookupswitch default -> 86, -1736014414 -> 86, 876362401 -> 374
    //   500: ldc_w -1655205840
    //   503: ldc_w 34090549
    //   506: dup2
    //   507: iadd
    //   508: ishr
    //   509: iushr
    //   510: ldc_w 454340986
    //   513: ior
    //   514: ldc_w 1065267578
    //   517: iand
    //   518: istore #12
    //   520: goto -> 396
    //   523: iload #8
    //   525: iload #5
    //   527: bipush #16
    //   529: iadd
    //   530: if_icmpge -> 540
    //   533: iload #6
    //   535: istore #9
    //   537: goto -> 3
    //   540: ldc_w 1470137900
    //   543: ldc_w -518524483
    //   546: iadd
    //   547: ldc_w -1773870682
    //   550: ior
    //   551: ldc_w -565712410
    //   554: iand
    //   555: istore #12
    //   557: goto -> 576
    //   560: ldc_w -96168999
    //   563: ldc_w 2091459553
    //   566: ishl
    //   567: ldc_w 1058691718
    //   570: ixor
    //   571: istore #12
    //   573: goto -> 190
    //   576: iload #12
    //   578: ldc_w 871296138
    //   581: isub
    //   582: ldc_w 2039222554
    //   585: isub
    //   586: ldc_w 1993842515
    //   589: ixor
    //   590: ldc_w 1483773681
    //   593: iadd
    //   594: ldc_w 2090749919
    //   597: iadd
    //   598: ldc_w 147522136
    //   601: ixor
    //   602: lookupswitch default -> 299, 1407607737 -> 636, 1634484332 -> 299, 1815650792 -> 523
    //   636: iload #7
    //   638: ifeq -> 71
    //   641: iconst_1
    //   642: ireturn
    //   643: iinc #10, 1
    //   646: goto -> 128
    //   649: ldc_w 885740616
    //   652: ldc_w -1616167658
    //   655: ldc_w 237002096
    //   658: imul
    //   659: iadd
    //   660: ldc_w -866591599
    //   663: ior
    //   664: ldc_w -270730031
    //   667: iand
    //   668: istore #12
    //   670: goto -> 448
    //   673: iconst_0
    //   674: ireturn
    //   675: iinc #8, 4
    //   678: goto -> 681
    //   681: ldc_w 150122329
    //   684: ldc_w 494749058
    //   687: ldc_w 1469551665
    //   690: iushr
    //   691: iadd
    //   692: ldc_w -1369661632
    //   695: ixor
    //   696: istore #12
    //   698: goto -> 576
  }
  
  @bd
  public void aw(ih paramih) {
    // Byte code:
    //   0: goto -> 22
    //   3: aload_0
    //   4: iconst_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   10: aload_0
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/HashSet;
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   21: return
    //   22: goto -> 3
  }
  
  @bd
  public void lg(rz paramrz) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   17: aload_1
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   28: aload_1
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;II)Lnet/minecraft/class_2818;
    //   44: astore_2
    //   45: aload_0
    //   46: aload_2
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   52: return
  }
  
  @bd
  public void jw(wy paramwy) {
    // Byte code:
    //   0: goto -> 183
    //   3: return
    //   4: aload_2
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   10: ifeq -> 244
    //   13: aload_2
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   19: checkcast net/minecraft/class_1923
    //   22: astore_3
    //   23: aload_0
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   34: aload_3
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   40: aload_3
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;II)Z
    //   51: ifne -> 79
    //   54: aload_2
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   60: goto -> 63
    //   63: ldc_w 1413759546
    //   66: ldc_w 718575204
    //   69: ixor
    //   70: ldc_w 523051384
    //   73: ixor
    //   74: istore #13
    //   76: goto -> 191
    //   79: aload_3
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   85: i2d
    //   86: dstore #4
    //   88: aload_3
    //   89: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   94: i2d
    //   95: dstore #6
    //   97: dload #4
    //   99: ldc2_w 16.0
    //   102: dadd
    //   103: dstore #8
    //   105: dload #6
    //   107: ldc2_w 16.0
    //   110: dadd
    //   111: dstore #10
    //   113: iconst_0
    //   114: sipush #255
    //   117: iconst_0
    //   118: bipush #100
    //   120: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   125: checkcast pw
    //   128: astore #12
    //   130: aload_1
    //   131: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   136: dload #4
    //   138: ldc2_w 63.0
    //   141: dload #6
    //   143: dload #8
    //   145: ldc2_w 63.099998474121094
    //   148: dload #10
    //   150: aload #12
    //   152: aload #12
    //   154: <illegal opcode> JNT : ()Ltt;
    //   159: iconst_0
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   165: goto -> 63
    //   168: aload_0
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/HashSet;
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   179: astore_2
    //   180: goto -> 63
    //   183: ldc_w 1593240646
    //   186: istore #13
    //   188: goto -> 168
    //   191: iload #13
    //   193: ldc_w 1247216564
    //   196: iadd
    //   197: ldc_w 873780803
    //   200: iadd
    //   201: ldc_w 1012244590
    //   204: iadd
    //   205: ldc_w 1501786168
    //   208: ixor
    //   209: ldc_w 1520554939
    //   212: isub
    //   213: ldc_w 1501459698
    //   216: isub
    //   217: lookupswitch default -> 4, -1847863546 -> 4, 643591777 -> 3
    //   244: ldc_w -1761963796
    //   247: ldc_w 2057764364
    //   250: swap
    //   251: imul
    //   252: ldc_w -374423615
    //   255: ixor
    //   256: istore #13
    //   258: goto -> 191
  }
  
  public void izp() {
    // Byte code:
    //   0: goto -> 50
    //   3: return
    //   4: aload_0
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   10: ifeq -> 3
    //   13: aload_0
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   19: ifne -> 3
    //   22: aload_0
    //   23: iconst_1
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   29: aload_0
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   35: aload_0
    //   36: <illegal opcode> run : (Lan;)Ljava/lang/Runnable;
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    //   46: pop
    //   47: goto -> 3
    //   50: goto -> 4
  }
  
  public void nox() {
    // Byte code:
    //   0: goto -> 136
    //   3: ldc_w 2045994220
    //   6: ldc_w -1258192453
    //   9: ldc_w -400700322
    //   12: iushr
    //   13: iand
    //   14: ldc_w 1630878097
    //   17: ixor
    //   18: istore_3
    //   19: goto -> 84
    //   22: ldc_w 1934457457
    //   25: ldc_w 437126363
    //   28: ldc_w -1808307951
    //   31: ior
    //   32: ishr
    //   33: ldc_w 133570067
    //   36: ixor
    //   37: istore_3
    //   38: goto -> 84
    //   41: aload_1
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   47: ifeq -> 22
    //   50: aload_1
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   56: checkcast net/minecraft/class_2818
    //   59: astore_2
    //   60: aload_0
    //   61: aload_2
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   67: goto -> 3
    //   70: <illegal opcode> JNT : ()Ljava/util/List;
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   80: astore_1
    //   81: goto -> 3
    //   84: iload_3
    //   85: ldc_w 1457635519
    //   88: iadd
    //   89: ldc_w 1187767232
    //   92: iadd
    //   93: ldc_w 1472142730
    //   96: iadd
    //   97: ldc_w 1139730940
    //   100: iadd
    //   101: ldc_w 1123233158
    //   104: iadd
    //   105: ldc_w 1849085610
    //   108: ixor
    //   109: lookupswitch default -> 41, -1280123466 -> 41, -361613054 -> 143
    //   136: ldc_w -407511769
    //   139: istore_3
    //   140: goto -> 70
    //   143: return
  }
  
  public void su(class_2818 paramclass_2818) {
    // Byte code:
    //   0: goto -> 89
    //   3: iload_2
    //   4: ldc_w 1825075425
    //   7: ixor
    //   8: ldc_w 699960057
    //   11: iadd
    //   12: ldc_w 380680774
    //   15: iadd
    //   16: ldc_w 856816470
    //   19: iadd
    //   20: ldc_w 659942464
    //   23: iadd
    //   24: ldc_w 646937933
    //   27: isub
    //   28: lookupswitch default -> 73, -1817401743 -> 73, 45711925 -> 96
    //   56: ldc_w 588435181
    //   59: dup
    //   60: iand
    //   61: ldc_w -1027661752
    //   64: ior
    //   65: ldc_w -352341156
    //   68: iand
    //   69: istore_2
    //   70: goto -> 3
    //   73: aload_0
    //   74: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   79: ifeq -> 56
    //   82: aload_0
    //   83: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   88: return
    //   89: ldc_w -1774832974
    //   92: istore_2
    //   93: goto -> 135
    //   96: aload_0
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   102: aload_0
    //   103: aload_1
    //   104: <illegal opcode> run : (Lan;Lnet/minecraft/class_2818;)Ljava/lang/Runnable;
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    //   114: pop
    //   115: return
    //   116: ldc_w 756456750
    //   119: ldc_w 995776076
    //   122: iadd
    //   123: ldc_w 864159240
    //   126: ior
    //   127: ldc_w -207188467
    //   130: iand
    //   131: istore_2
    //   132: goto -> 3
    //   135: aload_0
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   141: ifeq -> 116
    //   144: return
  }
  
  public void oso() {
    // Byte code:
    //   0: goto -> 491
    //   3: ldc_w -492333262
    //   6: ldc_w -1998275538
    //   9: ldc_w 1054737055
    //   12: iushr
    //   13: ishl
    //   14: ldc_w -1899406873
    //   17: ixor
    //   18: istore #9
    //   20: goto -> 281
    //   23: ldc_w 565202808
    //   26: dup
    //   27: isub
    //   28: ldc_w -158398084
    //   31: ior
    //   32: ldc_w -140522498
    //   35: iand
    //   36: istore #9
    //   38: goto -> 658
    //   41: aload_0
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   47: aload_0
    //   48: <illegal opcode> run : (Lan;)Ljava/lang/Runnable;
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   58: goto -> 638
    //   61: ldc_w -259999744
    //   64: ldc_w -629661427
    //   67: iushr
    //   68: ldc_w -970947749
    //   71: ior
    //   72: ldc_w -298524673
    //   75: iand
    //   76: istore #9
    //   78: goto -> 745
    //   81: iinc #5, 1
    //   84: goto -> 168
    //   87: aload #4
    //   89: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   94: bipush #20
    //   96: if_icmpge -> 3
    //   99: aload_0
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   105: aload_0
    //   106: <illegal opcode> run : (Lan;)Ljava/lang/Runnable;
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   116: return
    //   117: iload #5
    //   119: aload_1
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   125: iload_3
    //   126: iadd
    //   127: if_icmpge -> 141
    //   130: aload_1
    //   131: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   136: istore #6
    //   138: goto -> 552
    //   141: ldc_w -879868046
    //   144: ldc_w 1727392429
    //   147: iadd
    //   148: ldc_w -195824644
    //   151: ixor
    //   152: istore #9
    //   154: goto -> 281
    //   157: aload_0
    //   158: aload #4
    //   160: aload_1
    //   161: iload_3
    //   162: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   167: return
    //   168: ldc_w -1709717163
    //   171: ldc_w -1768521253
    //   174: ior
    //   175: ldc_w 2133706603
    //   178: ixor
    //   179: istore #9
    //   181: goto -> 281
    //   184: iload #5
    //   186: ifeq -> 820
    //   189: aload_0
    //   190: iconst_0
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   196: aload_0
    //   197: iconst_0
    //   198: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   203: return
    //   204: ldc_w -1121717252
    //   207: ldc_w -1008643268
    //   210: iushr
    //   211: ldc_w -1367246329
    //   214: ior
    //   215: ldc_w -287835153
    //   218: iand
    //   219: istore #9
    //   221: goto -> 658
    //   224: iinc #7, -1
    //   227: goto -> 204
    //   230: aload_0
    //   231: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   236: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   241: ifnonnull -> 61
    //   244: aload_0
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   255: ifnull -> 638
    //   258: goto -> 61
    //   261: ldc_w 1094146962
    //   264: ldc_w -1517376799
    //   267: ior
    //   268: ldc_w -1341721555
    //   271: ior
    //   272: ldc_w -1304496513
    //   275: iand
    //   276: istore #9
    //   278: goto -> 745
    //   281: iload #9
    //   283: ldc_w 652666763
    //   286: isub
    //   287: ldc_w 64731061
    //   290: isub
    //   291: ldc_w 1705703068
    //   294: iadd
    //   295: ldc_w 1310104052
    //   298: isub
    //   299: ldc_w 871505283
    //   302: iadd
    //   303: ldc_w 1942421502
    //   306: ixor
    //   307: lookupswitch default -> 340, -1805819088 -> 87, 529313168 -> 340, 1908086369 -> 117
    //   340: iconst_1
    //   341: istore #5
    //   343: aload #4
    //   345: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   350: astore #6
    //   352: goto -> 261
    //   355: aload #6
    //   357: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   362: ifeq -> 413
    //   365: aload #6
    //   367: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   372: checkcast net/minecraft/class_2338
    //   375: astore #7
    //   377: aload_0
    //   378: aload #7
    //   380: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   385: aload #7
    //   387: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   392: aload #7
    //   394: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   399: <illegal opcode> JNT : (Ljava/lang/Object;III)Z
    //   404: ifne -> 736
    //   407: iconst_0
    //   408: istore #5
    //   410: goto -> 413
    //   413: ldc_w -1235310588
    //   416: ldc_w 828295061
    //   419: dup_x1
    //   420: ior
    //   421: iushr
    //   422: ldc_w 812860598
    //   425: ixor
    //   426: istore #9
    //   428: goto -> 745
    //   431: iload #7
    //   433: iconst_1
    //   434: if_icmplt -> 23
    //   437: aload_2
    //   438: iload #5
    //   440: iload #7
    //   442: iload #6
    //   444: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_2680;
    //   449: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   454: astore #8
    //   456: aload #8
    //   458: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   463: if_acmpne -> 224
    //   466: aload #4
    //   468: iload #5
    //   470: iload #7
    //   472: iload #6
    //   474: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   479: checkcast net/minecraft/class_2338
    //   482: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   487: pop
    //   488: goto -> 224
    //   491: ldc_w -1265790326
    //   494: istore #9
    //   496: goto -> 568
    //   499: iload #9
    //   501: ldc_w 118156129
    //   504: isub
    //   505: ldc_w 1188572595
    //   508: isub
    //   509: ldc_w 1709133921
    //   512: ixor
    //   513: ldc_w 564752088
    //   516: iadd
    //   517: ldc_w 661364257
    //   520: ixor
    //   521: ldc_w 1629760187
    //   524: isub
    //   525: lookupswitch default -> 618, 193140532 -> 81, 608118515 -> 618
    //   552: ldc_w -1340600316
    //   555: ldc_w -704671457
    //   558: ior
    //   559: ldc_w -962799371
    //   562: ixor
    //   563: istore #9
    //   565: goto -> 499
    //   568: aload_0
    //   569: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   574: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   579: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   584: astore_1
    //   585: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   590: checkcast ns
    //   593: astore_2
    //   594: bipush #16
    //   596: istore_3
    //   597: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   602: checkcast java/util/ArrayList
    //   605: astore #4
    //   607: aload_1
    //   608: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   613: istore #5
    //   615: goto -> 168
    //   618: iload #6
    //   620: aload_1
    //   621: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   626: iload_3
    //   627: iadd
    //   628: if_icmpge -> 712
    //   631: bipush #7
    //   633: istore #7
    //   635: goto -> 204
    //   638: ldc_w -2119475464
    //   641: ldc_w 587763702
    //   644: iushr
    //   645: ldc_w -986786775
    //   648: ior
    //   649: ldc_w -578881605
    //   652: iand
    //   653: istore #9
    //   655: goto -> 745
    //   658: iload #9
    //   660: ldc_w 1884126314
    //   663: isub
    //   664: ldc_w 666922015
    //   667: isub
    //   668: ldc_w 1558769438
    //   671: isub
    //   672: ldc_w 672178922
    //   675: isub
    //   676: ldc_w 1555128109
    //   679: iadd
    //   680: ldc_w 764803866
    //   683: isub
    //   684: lookupswitch default -> 739, -1063951471 -> 431, 144896766 -> 739
    //   712: ldc_w -1480650151
    //   715: ldc_w -717042618
    //   718: ldc_w -379515773
    //   721: ishr
    //   722: iand
    //   723: ldc_w 492775843
    //   726: ior
    //   727: ldc_w -1646265921
    //   730: iand
    //   731: istore #9
    //   733: goto -> 499
    //   736: goto -> 261
    //   739: iinc #6, 1
    //   742: goto -> 552
    //   745: iload #9
    //   747: ldc_w 2091988759
    //   750: iadd
    //   751: ldc_w 1011951179
    //   754: ixor
    //   755: ldc_w 338827015
    //   758: isub
    //   759: ldc_w 774896069
    //   762: ixor
    //   763: ldc_w 2016389327
    //   766: isub
    //   767: ldc_w 682229678
    //   770: isub
    //   771: lookupswitch default -> 41, -1549545354 -> 41, -1502132918 -> 157, -1298984361 -> 184, 828859542 -> 355, 1800674089 -> 230
    //   820: ldc_w -1371530462
    //   823: ldc_w 271260606
    //   826: iadd
    //   827: ldc_w 870282986
    //   830: ixor
    //   831: istore #9
    //   833: goto -> 745
  }
  
  public void qib(ArrayList paramArrayList, class_1923 paramclass_1923, int paramInt) {
    // Byte code:
    //   0: ldc_w 280000
    //   3: istore #4
    //   5: iload #4
    //   7: ineg
    //   8: istore #5
    //   10: iload #4
    //   12: istore #6
    //   14: iload #6
    //   16: iload #5
    //   18: isub
    //   19: istore #7
    //   21: iload #7
    //   23: iload_3
    //   24: idiv
    //   25: iconst_1
    //   26: iadd
    //   27: istore #8
    //   29: iload #8
    //   31: i2l
    //   32: iload #8
    //   34: i2l
    //   35: lmul
    //   36: lstore #9
    //   38: new java/util/concurrent/atomic/AtomicLong
    //   41: dup
    //   42: lconst_0
    //   43: invokespecial <init> : (J)V
    //   46: astore #11
    //   48: new java/util/concurrent/atomic/AtomicBoolean
    //   51: dup
    //   52: iconst_0
    //   53: invokespecial <init> : (Z)V
    //   56: astore #12
    //   58: invokestatic getRuntime : ()Ljava/lang/Runtime;
    //   61: invokevirtual availableProcessors : ()I
    //   64: istore #13
    //   66: iload #13
    //   68: invokestatic newFixedThreadPool : (I)Ljava/util/concurrent/ExecutorService;
    //   71: astore #14
    //   73: invokestatic currentTimeMillis : ()J
    //   76: lstore #15
    //   78: new java/lang/Thread
    //   81: dup
    //   82: aload_0
    //   83: aload #12
    //   85: aload #11
    //   87: lload #15
    //   89: lload #9
    //   91: <illegal opcode> run : (Lan;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/atomic/AtomicLong;JJ)Ljava/lang/Runnable;
    //   96: invokespecial <init> : (Ljava/lang/Runnable;)V
    //   99: astore #17
    //   101: aload #17
    //   103: invokevirtual start : ()V
    //   106: new java/util/ArrayList
    //   109: dup
    //   110: invokespecial <init> : ()V
    //   113: astore #18
    //   115: iload #8
    //   117: iload #13
    //   119: idiv
    //   120: istore #19
    //   122: iload #8
    //   124: iload #13
    //   126: irem
    //   127: istore #20
    //   129: iconst_0
    //   130: istore #21
    //   132: iload #21
    //   134: iload #13
    //   136: if_icmpge -> 220
    //   139: iload #21
    //   141: iload #19
    //   143: imul
    //   144: iload #21
    //   146: iload #20
    //   148: invokestatic min : (II)I
    //   151: iadd
    //   152: istore #22
    //   154: iload #22
    //   156: iload #19
    //   158: iadd
    //   159: iload #21
    //   161: iload #20
    //   163: if_icmpge -> 170
    //   166: iconst_1
    //   167: goto -> 171
    //   170: iconst_0
    //   171: iadd
    //   172: istore #23
    //   174: aload_0
    //   175: iload #22
    //   177: iload #23
    //   179: aload #12
    //   181: iload #5
    //   183: iload_3
    //   184: iload #8
    //   186: aload #11
    //   188: aload_1
    //   189: aload_2
    //   190: lload #15
    //   192: <illegal opcode> run : (Lan;IILjava/util/concurrent/atomic/AtomicBoolean;IIILjava/util/concurrent/atomic/AtomicLong;Ljava/util/ArrayList;Lnet/minecraft/class_1923;J)Ljava/lang/Runnable;
    //   197: aload #14
    //   199: invokestatic runAsync : (Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;
    //   202: astore #24
    //   204: aload #18
    //   206: aload #24
    //   208: invokeinterface add : (Ljava/lang/Object;)Z
    //   213: pop
    //   214: iinc #21, 1
    //   217: goto -> 132
    //   220: aload #18
    //   222: iconst_0
    //   223: anewarray java/util/concurrent/CompletableFuture
    //   226: invokeinterface toArray : ([Ljava/lang/Object;)[Ljava/lang/Object;
    //   231: checkcast [Ljava/util/concurrent/CompletableFuture;
    //   234: invokestatic allOf : ([Ljava/util/concurrent/CompletableFuture;)Ljava/util/concurrent/CompletableFuture;
    //   237: invokevirtual join : ()Ljava/lang/Object;
    //   240: pop
    //   241: goto -> 246
    //   244: astore #21
    //   246: aload #17
    //   248: invokevirtual interrupt : ()V
    //   251: aload #14
    //   253: invokeinterface shutdown : ()V
    //   258: aload #12
    //   260: invokevirtual get : ()Z
    //   263: ifne -> 279
    //   266: aload_0
    //   267: getfield lr : Lnet/minecraft/class_310;
    //   270: aload_0
    //   271: <illegal opcode> run : (Lan;)Ljava/lang/Runnable;
    //   276: invokevirtual execute : (Ljava/lang/Runnable;)V
    //   279: return
    // Exception table:
    //   from	to	target	type
    //   220	241	244	java/lang/Exception
  }
  
  public boolean mro(int paramInt1, int paramInt2, int paramInt3) {
    // Byte code:
    //   0: goto -> 3
    //   3: ldc_w 186443899
    //   6: istore #7
    //   8: goto -> 64
    //   11: iload #7
    //   13: ldc_w 742050781
    //   16: isub
    //   17: ldc_w 91898449
    //   20: ixor
    //   21: ldc_w 1705696314
    //   24: ixor
    //   25: ldc_w 1948087461
    //   28: iadd
    //   29: ldc_w 853750614
    //   32: ixor
    //   33: ldc_w 1402192086
    //   36: isub
    //   37: lookupswitch default -> 83, -814321258 -> 83, 1234864755 -> 73
    //   64: iload_2
    //   65: bipush #8
    //   67: if_icmplt -> 143
    //   70: iconst_0
    //   71: ireturn
    //   72: ireturn
    //   73: iload_2
    //   74: ifgt -> 127
    //   77: iconst_1
    //   78: ireturn
    //   79: iconst_0
    //   80: goto -> 72
    //   83: aload_0
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)[D
    //   89: iload_2
    //   90: daload
    //   91: dstore #4
    //   93: aload_0
    //   94: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6574;
    //   99: iload_1
    //   100: iload_2
    //   101: iload_3
    //   102: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_5819;
    //   107: astore #6
    //   109: aload #6
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   116: f2d
    //   117: dload #4
    //   119: dcmpg
    //   120: ifge -> 79
    //   123: iconst_1
    //   124: goto -> 72
    //   127: ldc_w 512530424
    //   130: ldc_w -1540513173
    //   133: ishr
    //   134: ldc_w 693505865
    //   137: ixor
    //   138: istore #7
    //   140: goto -> 11
    //   143: ldc_w 2134255658
    //   146: ldc_w 1259690495
    //   149: isub
    //   150: ldc_w -2086983474
    //   153: ior
    //   154: ldc_w -2015659538
    //   157: iand
    //   158: istore #7
    //   160: goto -> 11
  }
  
  public boolean dv(int paramInt1, int paramInt2, int paramInt3) {
    // Byte code:
    //   0: goto -> 162
    //   3: iload_2
    //   4: bipush #8
    //   6: if_icmplt -> 11
    //   9: iconst_0
    //   10: ireturn
    //   11: ldc_w 1096632689
    //   14: ldc_w 529705523
    //   17: ishl
    //   18: ldc_w 1475838429
    //   21: ixor
    //   22: istore #7
    //   24: goto -> 85
    //   27: aload_0
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)[D
    //   33: iload_2
    //   34: daload
    //   35: dstore #4
    //   37: aload_0
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6574;
    //   43: iload_1
    //   44: aload_0
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   50: iadd
    //   51: iload_2
    //   52: iload_3
    //   53: aload_0
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   59: iadd
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_5819;
    //   65: astore #6
    //   67: aload #6
    //   69: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   74: f2d
    //   75: dload #4
    //   77: dcmpg
    //   78: ifge -> 142
    //   81: iconst_1
    //   82: goto -> 170
    //   85: iload #7
    //   87: ldc_w 998403362
    //   90: isub
    //   91: ldc_w 509455201
    //   94: iadd
    //   95: ldc_w 712820412
    //   98: iadd
    //   99: ldc_w 864824210
    //   102: isub
    //   103: ldc_w 596127919
    //   106: iadd
    //   107: ldc_w 2093864091
    //   110: ixor
    //   111: lookupswitch default -> 136, 1696489326 -> 136, 1925257305 -> 27
    //   136: iload_2
    //   137: ifgt -> 146
    //   140: iconst_1
    //   141: ireturn
    //   142: iconst_0
    //   143: goto -> 170
    //   146: ldc_w 1521519040
    //   149: ldc_w 1111765560
    //   152: iadd
    //   153: ldc_w -1941145262
    //   156: ixor
    //   157: istore #7
    //   159: goto -> 85
    //   162: ldc_w 530032979
    //   165: istore #7
    //   167: goto -> 3
    //   170: ireturn
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 86
    //   3: dup2
    //   4: iadd
    //   5: ixor
    //   6: goto -> 565
    //   9: i2c
    //   10: goto -> 496
    //   13: iand
    //   14: goto -> 1243
    //   17: bipush #25
    //   19: goto -> 123
    //   22: pop
    //   23: goto -> 448
    //   26: pop
    //   27: goto -> 50
    //   30: ldc_w 1471241708
    //   33: goto -> 911
    //   36: ldc_w 299740311
    //   39: goto -> 1114
    //   42: isub
    //   43: goto -> 141
    //   46: ixor
    //   47: goto -> 370
    //   50: aload_3
    //   51: iconst_0
    //   52: aaload
    //   53: checkcast java/lang/Integer
    //   56: invokevirtual intValue : ()I
    //   59: istore #4
    //   61: aload_3
    //   62: iconst_1
    //   63: aaload
    //   64: checkcast java/lang/String
    //   67: new java/lang/StringBuilder
    //   70: dup
    //   71: dup2_x1
    //   72: pop2
    //   73: invokespecial <init> : (Ljava/lang/String;)V
    //   76: ldc_w -1525388138
    //   79: goto -> 1000
    //   82: i2c
    //   83: goto -> 1283
    //   86: goto -> 1146
    //   89: iadd
    //   90: goto -> 106
    //   93: ldc_w 2039858812
    //   96: goto -> 428
    //   99: aload_2
    //   100: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   103: goto -> 1401
    //   106: sipush #239
    //   109: goto -> 432
    //   112: bipush #57
    //   114: goto -> 328
    //   117: iand
    //   118: bipush #12
    //   120: goto -> 745
    //   123: iadd
    //   124: goto -> 389
    //   127: pop
    //   128: goto -> 1124
    //   131: iadd
    //   132: goto -> 1325
    //   135: ldc_w 463859534
    //   138: goto -> 591
    //   141: ldc_w 992438663
    //   144: goto -> 271
    //   147: ior
    //   148: goto -> 620
    //   151: ldc_w 642627899
    //   154: goto -> 1313
    //   157: ldc_w -993936123
    //   160: goto -> 1053
    //   163: ixor
    //   164: goto -> 1267
    //   167: isub
    //   168: goto -> 36
    //   171: ldc_w 1636188001
    //   174: goto -> 1411
    //   177: bipush #55
    //   179: goto -> 855
    //   182: ixor
    //   183: goto -> 518
    //   186: ixor
    //   187: goto -> 112
    //   190: swap
    //   191: dup
    //   192: invokevirtual length : ()I
    //   195: swap
    //   196: dup_x2
    //   197: pop
    //   198: goto -> 1234
    //   201: ior
    //   202: goto -> 1098
    //   205: sipush #246
    //   208: iadd
    //   209: goto -> 758
    //   212: ldc_w 1392641033
    //   215: iand
    //   216: goto -> 1088
    //   219: ishr
    //   220: swap
    //   221: bipush #16
    //   223: goto -> 569
    //   226: dup
    //   227: goto -> 633
    //   230: getstatic an.zhv : [Ljava/lang/invoke/MethodHandle;
    //   233: iload #10
    //   235: goto -> 151
    //   238: iconst_1
    //   239: goto -> 1063
    //   242: ldc_w 155888857
    //   245: goto -> 455
    //   248: iand
    //   249: goto -> 822
    //   252: bipush #7
    //   254: goto -> 382
    //   257: dup
    //   258: goto -> 487
    //   261: ldc_w 32768
    //   264: goto -> 561
    //   267: iadd
    //   268: goto -> 336
    //   271: ixor
    //   272: goto -> 859
    //   275: ldc_w 508806740
    //   278: goto -> 163
    //   281: iadd
    //   282: goto -> 257
    //   285: swap
    //   286: dup
    //   287: invokevirtual length : ()I
    //   290: swap
    //   291: dup_x2
    //   292: pop
    //   293: goto -> 616
    //   296: aload_0
    //   297: aload #7
    //   299: aload #5
    //   301: aload #6
    //   303: ldc an
    //   305: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   308: goto -> 1067
    //   311: aload_0
    //   312: aload #7
    //   314: aload #5
    //   316: aload #6
    //   318: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   321: goto -> 1067
    //   324: isub
    //   325: goto -> 540
    //   328: isub
    //   329: goto -> 226
    //   332: ixor
    //   333: goto -> 1223
    //   336: iconst_1
    //   337: goto -> 147
    //   340: ior
    //   341: goto -> 901
    //   344: ldc_w 894340507
    //   347: goto -> 1379
    //   350: ldc_w -1542979565
    //   353: goto -> 1371
    //   356: iand
    //   357: goto -> 252
    //   360: iconst_1
    //   361: goto -> 704
    //   364: ldc_w 14024768
    //   367: goto -> 466
    //   370: ldc_w 1641922414
    //   373: goto -> 1059
    //   376: sipush #136
    //   379: goto -> 483
    //   382: ishr
    //   383: swap
    //   384: bipush #9
    //   386: goto -> 1301
    //   389: dup
    //   390: goto -> 261
    //   393: ldc_w 65520
    //   396: goto -> 248
    //   399: ishr
    //   400: swap
    //   401: bipush #12
    //   403: goto -> 1238
    //   406: dup
    //   407: ldc_w 63488
    //   410: goto -> 574
    //   413: ixor
    //   414: goto -> 344
    //   417: ishr
    //   418: swap
    //   419: iconst_1
    //   420: goto -> 832
    //   423: bipush #100
    //   425: goto -> 89
    //   428: isub
    //   429: goto -> 788
    //   432: ixor
    //   433: goto -> 1383
    //   436: ldc_w 1097030181
    //   439: goto -> 1041
    //   442: if_icmpge -> 1171
    //   445: goto -> 514
    //   448: dup2
    //   449: invokevirtual charAt : (I)C
    //   452: goto -> 205
    //   455: ixor
    //   456: goto -> 1202
    //   459: goto -> 285
    //   462: ixor
    //   463: goto -> 242
    //   466: iand
    //   467: goto -> 190
    //   470: ldc_w 1683802971
    //   473: goto -> 1425
    //   476: sipush #198
    //   479: iadd
    //   480: goto -> 626
    //   483: ixor
    //   484: goto -> 1228
    //   487: ldc 65408
    //   489: goto -> 883
    //   492: isub
    //   493: goto -> 849
    //   496: dup
    //   497: dup2_x2
    //   498: pop2
    //   499: dup2_x2
    //   500: dup2_x1
    //   501: pop2
    //   502: invokevirtual setCharAt : (IC)V
    //   505: goto -> 639
    //   508: ishr
    //   509: swap
    //   510: iconst_5
    //   511: goto -> 580
    //   514: pop
    //   515: goto -> 715
    //   518: swap
    //   519: dup
    //   520: invokevirtual length : ()I
    //   523: swap
    //   524: dup_x2
    //   525: pop
    //   526: goto -> 605
    //   529: ishl
    //   530: goto -> 1004
    //   533: goto -> 518
    //   536: isub
    //   537: goto -> 1198
    //   540: ldc_w 1899929757
    //   543: goto -> 492
    //   546: sipush #198
    //   549: isub
    //   550: goto -> 17
    //   553: iadd
    //   554: goto -> 1025
    //   557: pop
    //   558: goto -> 157
    //   561: iand
    //   562: goto -> 658
    //   565: ixor
    //   566: goto -> 1130
    //   569: ishl
    //   570: ior
    //   571: goto -> 476
    //   574: iand
    //   575: bipush #11
    //   577: goto -> 508
    //   580: ishl
    //   581: ior
    //   582: goto -> 837
    //   585: ldc_w 2039858812
    //   588: goto -> 711
    //   591: ixor
    //   592: goto -> 924
    //   595: ishr
    //   596: goto -> 844
    //   599: ldc_w 1008314403
    //   602: goto -> 462
    //   605: dup2
    //   606: goto -> 1118
    //   609: sipush #247
    //   612: iadd
    //   613: goto -> 406
    //   616: dup2
    //   617: goto -> 812
    //   620: ldc_w -1807947639
    //   623: goto -> 1142
    //   626: dup
    //   627: ldc_w 65520
    //   630: goto -> 995
    //   633: ldc_w 65534
    //   636: goto -> 1321
    //   639: pop
    //   640: goto -> 1015
    //   643: new java/lang/UnsupportedOperationException
    //   646: dup
    //   647: ldc_w 'Unsupported handle type!'
    //   650: invokespecial <init> : (Ljava/lang/String;)V
    //   653: athrow
    //   654: ishl
    //   655: goto -> 201
    //   658: bipush #15
    //   660: goto -> 1389
    //   663: sipush #253
    //   666: iadd
    //   667: goto -> 609
    //   670: iconst_0
    //   671: goto -> 1045
    //   674: ldc_w 124519176
    //   677: goto -> 1415
    //   680: ldc_w -299741724
    //   683: goto -> 741
    //   686: dup
    //   687: dup2_x2
    //   688: pop2
    //   689: dup2_x2
    //   690: dup2_x1
    //   691: pop2
    //   692: invokevirtual setCharAt : (IC)V
    //   695: goto -> 557
    //   698: ldc_w 992438663
    //   701: goto -> 907
    //   704: ishr
    //   705: swap
    //   706: bipush #15
    //   708: goto -> 1279
    //   711: isub
    //   712: goto -> 275
    //   715: dup2
    //   716: invokevirtual charAt : (I)C
    //   719: goto -> 1031
    //   722: ishl
    //   723: goto -> 818
    //   726: ldc_w 1622674953
    //   729: goto -> 13
    //   732: ishr
    //   733: swap
    //   734: iconst_0
    //   735: goto -> 654
    //   738: goto -> 190
    //   741: ishl
    //   742: goto -> 238
    //   745: ishr
    //   746: swap
    //   747: iconst_4
    //   748: goto -> 1208
    //   751: dup
    //   752: ldc_w 65535
    //   755: goto -> 783
    //   758: bipush #64
    //   760: ixor
    //   761: goto -> 751
    //   764: iconst_1
    //   765: ior
    //   766: goto -> 212
    //   769: ior
    //   770: goto -> 364
    //   773: dup
    //   774: goto -> 393
    //   777: ldc_w 1471241708
    //   780: goto -> 1138
    //   783: iand
    //   784: iconst_0
    //   785: goto -> 219
    //   788: ldc_w 508806740
    //   791: goto -> 413
    //   794: bipush #16
    //   796: goto -> 732
    //   799: aload_0
    //   800: aload #7
    //   802: aload #5
    //   804: aload #6
    //   806: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   809: goto -> 1067
    //   812: if_icmpge -> 1329
    //   815: goto -> 879
    //   818: ior
    //   819: goto -> 1021
    //   822: iconst_4
    //   823: goto -> 887
    //   826: ldc_w 124311394
    //   829: goto -> 869
    //   832: ishl
    //   833: ior
    //   834: goto -> 1395
    //   837: dup
    //   838: ldc_w 32768
    //   841: goto -> 873
    //   844: bipush #8
    //   846: goto -> 182
    //   849: ldc_w 1569382834
    //   852: goto -> 1305
    //   855: iadd
    //   856: goto -> 376
    //   859: ldc_w 1683802971
    //   862: goto -> 865
    //   865: isub
    //   866: goto -> 980
    //   869: ixor
    //   870: goto -> 436
    //   873: iand
    //   874: bipush #15
    //   876: goto -> 417
    //   879: pop
    //   880: goto -> 1160
    //   883: iand
    //   884: goto -> 1109
    //   887: ishr
    //   888: swap
    //   889: bipush #12
    //   891: goto -> 1167
    //   894: dup
    //   895: ifnonnull -> 1067
    //   898: goto -> 26
    //   901: sipush #146
    //   904: goto -> 332
    //   907: ixor
    //   908: goto -> 470
    //   911: isub
    //   912: goto -> 585
    //   915: ixor
    //   916: goto -> 777
    //   919: swap
    //   920: aastore
    //   921: goto -> 99
    //   924: lookupswitch default -> 643, 292321112 -> 311, 337049937 -> 799, 416176095 -> 1077, 1969294996 -> 799, 2081265264 -> 296
    //   976: iconst_0
    //   977: goto -> 1037
    //   980: ldc_w 2004677955
    //   983: goto -> 1134
    //   986: ldc 65408
    //   988: goto -> 356
    //   991: iadd
    //   992: goto -> 738
    //   995: iand
    //   996: iconst_4
    //   997: goto -> 399
    //   1000: dup
    //   1001: goto -> 3
    //   1004: ior
    //   1005: goto -> 423
    //   1008: ishr
    //   1009: swap
    //   1010: bipush #9
    //   1012: goto -> 722
    //   1015: ldc_w 822116124
    //   1018: goto -> 680
    //   1021: dup
    //   1022: goto -> 986
    //   1025: ldc_w 124519176
    //   1028: goto -> 167
    //   1031: bipush #63
    //   1033: ixor
    //   1034: goto -> 177
    //   1037: iand
    //   1038: goto -> 794
    //   1041: isub
    //   1042: goto -> 1217
    //   1045: ior
    //   1046: goto -> 350
    //   1049: i2c
    //   1050: goto -> 686
    //   1053: ldc_w 1547785745
    //   1056: goto -> 267
    //   1059: ixor
    //   1060: goto -> 599
    //   1063: ior
    //   1064: goto -> 726
    //   1067: dup
    //   1068: getstatic an.zhv : [Ljava/lang/invoke/MethodHandle;
    //   1071: swap
    //   1072: iload #10
    //   1074: goto -> 1419
    //   1077: aload_0
    //   1078: aload #7
    //   1080: aload #6
    //   1082: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1085: goto -> 1067
    //   1088: iadd
    //   1089: goto -> 533
    //   1092: sipush #209
    //   1095: goto -> 186
    //   1098: bipush #93
    //   1100: goto -> 1309
    //   1103: ldc_w 299740311
    //   1106: goto -> 131
    //   1109: bipush #7
    //   1111: goto -> 1008
    //   1114: iadd
    //   1115: goto -> 919
    //   1118: if_icmpge -> 1247
    //   1121: goto -> 22
    //   1124: ldc_w -942808701
    //   1127: goto -> 1364
    //   1130: iconst_0
    //   1131: goto -> 769
    //   1134: iadd
    //   1135: goto -> 674
    //   1138: isub
    //   1139: goto -> 93
    //   1142: iand
    //   1143: goto -> 991
    //   1146: aload_3
    //   1147: iconst_4
    //   1148: aaload
    //   1149: checkcast java/lang/Integer
    //   1152: invokevirtual intValue : ()I
    //   1155: istore #10
    //   1157: goto -> 230
    //   1160: dup2
    //   1161: invokevirtual charAt : (I)C
    //   1164: goto -> 546
    //   1167: ishl
    //   1168: goto -> 1375
    //   1171: pop2
    //   1172: invokevirtual toString : ()Ljava/lang/String;
    //   1175: astore #5
    //   1177: aload_3
    //   1178: iconst_2
    //   1179: aaload
    //   1180: checkcast java/lang/String
    //   1183: new java/lang/StringBuilder
    //   1186: dup
    //   1187: dup2_x1
    //   1188: pop2
    //   1189: invokespecial <init> : (Ljava/lang/String;)V
    //   1192: ldc_w 1651575173
    //   1195: goto -> 171
    //   1198: dup
    //   1199: goto -> 976
    //   1202: ldc_w 1868620250
    //   1205: goto -> 324
    //   1208: ishl
    //   1209: ior
    //   1210: goto -> 82
    //   1213: iadd
    //   1214: goto -> 9
    //   1217: ldc_w 893282221
    //   1220: goto -> 46
    //   1223: bipush #33
    //   1225: goto -> 1213
    //   1228: sipush #128
    //   1231: goto -> 536
    //   1234: dup2
    //   1235: goto -> 442
    //   1238: ishl
    //   1239: ior
    //   1240: goto -> 663
    //   1243: iadd
    //   1244: goto -> 459
    //   1247: pop2
    //   1248: invokevirtual toString : ()Ljava/lang/String;
    //   1251: iconst_0
    //   1252: ldc an
    //   1254: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1257: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1260: astore #7
    //   1262: iload #4
    //   1264: goto -> 826
    //   1267: ldc_w 894340507
    //   1270: goto -> 42
    //   1273: ldc_w 2004677955
    //   1276: goto -> 553
    //   1279: ishl
    //   1280: goto -> 1317
    //   1283: dup
    //   1284: dup2_x2
    //   1285: pop2
    //   1286: dup2_x2
    //   1287: dup2_x1
    //   1288: pop2
    //   1289: invokevirtual setCharAt : (IC)V
    //   1292: goto -> 127
    //   1295: ldc_w 2095215098
    //   1298: goto -> 595
    //   1301: ishl
    //   1302: goto -> 340
    //   1305: iadd
    //   1306: goto -> 135
    //   1309: isub
    //   1310: goto -> 1092
    //   1313: ixor
    //   1314: goto -> 30
    //   1317: ior
    //   1318: goto -> 773
    //   1321: iand
    //   1322: goto -> 360
    //   1325: aaload
    //   1326: goto -> 894
    //   1329: pop2
    //   1330: invokevirtual toString : ()Ljava/lang/String;
    //   1333: ldc an
    //   1335: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1338: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1341: astore #6
    //   1343: aload_3
    //   1344: iconst_3
    //   1345: aaload
    //   1346: checkcast java/lang/String
    //   1349: new java/lang/StringBuilder
    //   1352: dup
    //   1353: dup2_x1
    //   1354: pop2
    //   1355: invokespecial <init> : (Ljava/lang/String;)V
    //   1358: ldc_w 564541303
    //   1361: goto -> 1295
    //   1364: ldc_w 1271247760
    //   1367: ixor
    //   1368: goto -> 764
    //   1371: iand
    //   1372: goto -> 285
    //   1375: ior
    //   1376: goto -> 1049
    //   1379: isub
    //   1380: goto -> 698
    //   1383: sipush #232
    //   1386: goto -> 281
    //   1389: ishr
    //   1390: swap
    //   1391: iconst_1
    //   1392: goto -> 529
    //   1395: dup
    //   1396: ldc 61440
    //   1398: goto -> 117
    //   1401: astore_0
    //   1402: new java/lang/invoke/MutableCallSite
    //   1405: dup
    //   1406: aload_0
    //   1407: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1410: areturn
    //   1411: ixor
    //   1412: goto -> 670
    //   1415: isub
    //   1416: goto -> 1103
    //   1419: ldc_w 642627899
    //   1422: goto -> 915
    //   1425: isub
    //   1426: goto -> 1273
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 65
    //   3: ldc_w 63488
    //   6: goto -> 762
    //   9: ldc_w 561391714
    //   12: goto -> 1079
    //   15: if_icmpge -> 600
    //   18: goto -> 1223
    //   21: dup
    //   22: goto -> 137
    //   25: isub
    //   26: goto -> 700
    //   29: pop
    //   30: goto -> 1120
    //   33: ixor
    //   34: goto -> 248
    //   37: ldc_w 842927020
    //   40: goto -> 1260
    //   43: iadd
    //   44: goto -> 980
    //   47: iand
    //   48: goto -> 529
    //   51: isub
    //   52: goto -> 399
    //   55: dup_x1
    //   56: goto -> 99
    //   59: sipush #234
    //   62: goto -> 1167
    //   65: goto -> 1103
    //   68: dup2
    //   69: goto -> 766
    //   72: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   75: goto -> 552
    //   78: ldc_w 880983293
    //   81: goto -> 582
    //   84: ldc 61440
    //   86: goto -> 47
    //   89: sipush #194
    //   92: goto -> 519
    //   95: dup
    //   96: goto -> 3
    //   99: ixor
    //   100: goto -> 845
    //   103: bipush #97
    //   105: goto -> 348
    //   108: isub
    //   109: goto -> 1312
    //   112: isub
    //   113: goto -> 569
    //   116: goto -> 865
    //   119: ldc_w 65024
    //   122: goto -> 240
    //   125: ixor
    //   126: goto -> 990
    //   129: dup
    //   130: goto -> 538
    //   133: iadd
    //   134: goto -> 204
    //   137: dup2_x2
    //   138: pop2
    //   139: dup2_x2
    //   140: dup2_x1
    //   141: pop2
    //   142: invokevirtual setCharAt : (IC)V
    //   145: goto -> 1351
    //   148: pop
    //   149: goto -> 575
    //   152: bipush #9
    //   154: goto -> 1034
    //   157: iadd
    //   158: goto -> 677
    //   161: iadd
    //   162: goto -> 1292
    //   165: ldc_w 586138979
    //   168: goto -> 792
    //   171: if_icmpge -> 705
    //   174: goto -> 976
    //   177: ldc_w 2101723442
    //   180: goto -> 436
    //   183: ldc_w 1364353207
    //   186: goto -> 357
    //   189: ldc_w 1154424524
    //   192: goto -> 1015
    //   195: bipush #83
    //   197: goto -> 209
    //   200: pop
    //   201: goto -> 9
    //   204: bipush #60
    //   206: goto -> 157
    //   209: ixor
    //   210: goto -> 89
    //   213: pop
    //   214: goto -> 772
    //   217: ixor
    //   218: goto -> 1005
    //   221: goto -> 446
    //   224: ixor
    //   225: goto -> 1264
    //   228: iadd
    //   229: goto -> 855
    //   232: isub
    //   233: goto -> 1231
    //   236: i2c
    //   237: goto -> 938
    //   240: iand
    //   241: goto -> 152
    //   244: ishl
    //   245: goto -> 457
    //   248: ldc_w 169278467
    //   251: goto -> 682
    //   254: isub
    //   255: goto -> 300
    //   258: ixor
    //   259: goto -> 1145
    //   262: goto -> 285
    //   265: iadd
    //   266: goto -> 840
    //   269: sipush #227
    //   272: goto -> 25
    //   275: ldc_w 959400614
    //   278: goto -> 1318
    //   281: dup
    //   282: goto -> 119
    //   285: swap
    //   286: dup
    //   287: invokevirtual length : ()I
    //   290: swap
    //   291: dup_x2
    //   292: pop
    //   293: goto -> 68
    //   296: isub
    //   297: goto -> 411
    //   300: sipush #230
    //   303: goto -> 958
    //   306: lookupswitch default -> 375, 572012576 -> 1268, 1106066285 -> 1237, 1175928612 -> 1243, 1543438642 -> 72
    //   348: ixor
    //   349: goto -> 1255
    //   352: bipush #29
    //   354: goto -> 1227
    //   357: isub
    //   358: goto -> 756
    //   361: isub
    //   362: goto -> 1175
    //   365: astore_0
    //   366: new java/lang/invoke/MutableCallSite
    //   369: dup
    //   370: aload_0
    //   371: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   374: areturn
    //   375: new java/lang/UnsupportedOperationException
    //   378: dup
    //   379: ldc_w 'Unsupported handle type!'
    //   382: invokespecial <init> : (Ljava/lang/String;)V
    //   385: athrow
    //   386: iadd
    //   387: goto -> 37
    //   390: dup
    //   391: goto -> 1161
    //   394: bipush #16
    //   396: goto -> 690
    //   399: ldc_w 475237796
    //   402: goto -> 361
    //   405: ldc_w 140639393
    //   408: goto -> 511
    //   411: sipush #133
    //   414: goto -> 265
    //   417: iconst_1
    //   418: goto -> 1274
    //   421: ldc_w -1642893119
    //   424: goto -> 108
    //   427: ior
    //   428: goto -> 880
    //   431: bipush #11
    //   433: goto -> 1051
    //   436: ldc_w 1661255262
    //   439: goto -> 55
    //   442: iconst_0
    //   443: goto -> 1011
    //   446: swap
    //   447: dup
    //   448: invokevirtual length : ()I
    //   451: swap
    //   452: dup_x2
    //   453: pop
    //   454: goto -> 515
    //   457: ior
    //   458: goto -> 1127
    //   461: iadd
    //   462: goto -> 889
    //   465: dup
    //   466: getstatic an.zhv : [Ljava/lang/invoke/MethodHandle;
    //   469: swap
    //   470: iload #10
    //   472: goto -> 1057
    //   475: isub
    //   476: goto -> 849
    //   479: dup
    //   480: ifnonnull -> 552
    //   483: goto -> 148
    //   486: dup
    //   487: goto -> 1001
    //   490: dup2
    //   491: invokevirtual charAt : (I)C
    //   494: goto -> 390
    //   497: iadd
    //   498: goto -> 566
    //   501: ldc_w -620888073
    //   504: goto -> 986
    //   507: ishl
    //   508: goto -> 417
    //   511: ixor
    //   512: goto -> 895
    //   515: dup2
    //   516: goto -> 171
    //   519: iadd
    //   520: goto -> 523
    //   523: sipush #194
    //   526: goto -> 254
    //   529: bipush #12
    //   531: goto -> 1151
    //   534: ishl
    //   535: goto -> 962
    //   538: ldc_w 57344
    //   541: goto -> 885
    //   544: isub
    //   545: goto -> 1063
    //   548: ixor
    //   549: goto -> 183
    //   552: iload #11
    //   554: ifeq -> 465
    //   557: goto -> 116
    //   560: ldc_w 2024267954
    //   563: goto -> 1282
    //   566: goto -> 990
    //   569: sipush #144
    //   572: goto -> 1047
    //   575: goto -> 1181
    //   578: ior
    //   579: goto -> 922
    //   582: ixor
    //   583: goto -> 786
    //   586: ixor
    //   587: goto -> 825
    //   590: ldc_w 1764293822
    //   593: goto -> 586
    //   596: iand
    //   597: goto -> 1085
    //   600: pop2
    //   601: invokevirtual toString : ()Ljava/lang/String;
    //   604: iconst_0
    //   605: ldc an
    //   607: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   610: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   613: astore #6
    //   615: aload_3
    //   616: iconst_3
    //   617: aaload
    //   618: checkcast java/lang/String
    //   621: new java/lang/StringBuilder
    //   624: dup
    //   625: dup2_x1
    //   626: pop2
    //   627: invokespecial <init> : (Ljava/lang/String;)V
    //   630: ldc_w -1086118670
    //   633: goto -> 486
    //   636: ixor
    //   637: goto -> 916
    //   640: ldc_w 639123178
    //   643: goto -> 696
    //   646: pop2
    //   647: invokevirtual toString : ()Ljava/lang/String;
    //   650: astore #5
    //   652: aload_3
    //   653: iconst_2
    //   654: aaload
    //   655: checkcast java/lang/String
    //   658: new java/lang/StringBuilder
    //   661: dup
    //   662: dup2_x1
    //   663: pop2
    //   664: invokespecial <init> : (Ljava/lang/String;)V
    //   667: ldc_w -1361415725
    //   670: goto -> 421
    //   673: iadd
    //   674: goto -> 405
    //   677: bipush #62
    //   679: goto -> 475
    //   682: iadd
    //   683: goto -> 1139
    //   686: dup2
    //   687: goto -> 15
    //   690: ishr
    //   691: swap
    //   692: iconst_0
    //   693: goto -> 950
    //   696: ixor
    //   697: goto -> 228
    //   700: bipush #20
    //   702: goto -> 133
    //   705: pop2
    //   706: invokevirtual toString : ()Ljava/lang/String;
    //   709: ldc an
    //   711: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   714: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   717: invokevirtual returnType : ()Ljava/lang/Class;
    //   720: astore #7
    //   722: aload_0
    //   723: aload #6
    //   725: aload #5
    //   727: aload #7
    //   729: iload #4
    //   731: goto -> 560
    //   734: ldc_w 1378932635
    //   737: goto -> 232
    //   740: iand
    //   741: goto -> 446
    //   744: ldc_w 241717367
    //   747: goto -> 640
    //   750: ldc_w 817306133
    //   753: goto -> 43
    //   756: ldc_w 84429138
    //   759: goto -> 872
    //   762: iand
    //   763: goto -> 431
    //   766: if_icmpge -> 646
    //   769: goto -> 29
    //   772: ldc_w -1268706169
    //   775: goto -> 744
    //   778: ior
    //   779: goto -> 501
    //   782: ishl
    //   783: goto -> 954
    //   786: ldc_w 600673186
    //   789: goto -> 386
    //   792: iadd
    //   793: goto -> 830
    //   796: bipush #56
    //   798: goto -> 296
    //   801: isub
    //   802: goto -> 59
    //   805: ldc_w 2135293823
    //   808: goto -> 1301
    //   811: ldc_w -1643539819
    //   814: goto -> 596
    //   817: iadd
    //   818: goto -> 262
    //   821: isub
    //   822: goto -> 281
    //   825: swap
    //   826: aastore
    //   827: goto -> 865
    //   830: ldc_w 1059665509
    //   833: goto -> 1171
    //   836: i2c
    //   837: goto -> 21
    //   840: bipush #96
    //   842: goto -> 161
    //   845: ior
    //   846: goto -> 805
    //   849: sipush #161
    //   852: goto -> 1093
    //   855: ldc_w -590249179
    //   858: goto -> 1024
    //   861: iadd
    //   862: goto -> 352
    //   865: aload_2
    //   866: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   869: goto -> 365
    //   872: ixor
    //   873: goto -> 275
    //   876: ior
    //   877: goto -> 129
    //   880: bipush #20
    //   882: goto -> 112
    //   885: iand
    //   886: goto -> 1322
    //   889: ldc_w 1430916362
    //   892: goto -> 636
    //   895: ldc_w 1619920507
    //   898: goto -> 548
    //   901: iadd
    //   902: goto -> 836
    //   905: sipush #222
    //   908: ixor
    //   909: goto -> 796
    //   912: ixor
    //   913: goto -> 734
    //   916: ldc_w 169278467
    //   919: goto -> 934
    //   922: dup
    //   923: goto -> 1355
    //   926: getstatic an.zhv : [Ljava/lang/invoke/MethodHandle;
    //   929: iload #10
    //   931: goto -> 1217
    //   934: iadd
    //   935: goto -> 78
    //   938: dup
    //   939: dup2_x2
    //   940: pop2
    //   941: dup2_x2
    //   942: dup2_x1
    //   943: pop2
    //   944: invokevirtual setCharAt : (IC)V
    //   947: goto -> 200
    //   950: ishl
    //   951: goto -> 427
    //   954: ior
    //   955: goto -> 269
    //   958: iadd
    //   959: goto -> 1019
    //   962: ior
    //   963: goto -> 1157
    //   966: ishl
    //   967: goto -> 876
    //   970: sipush #4139
    //   973: goto -> 740
    //   976: pop
    //   977: goto -> 1305
    //   980: ldc_w 636182026
    //   983: goto -> 673
    //   986: ixor
    //   987: goto -> 285
    //   990: swap
    //   991: dup
    //   992: invokevirtual length : ()I
    //   995: swap
    //   996: dup_x2
    //   997: pop
    //   998: goto -> 686
    //   1001: ishr
    //   1002: goto -> 442
    //   1005: sipush #148
    //   1008: goto -> 901
    //   1011: ior
    //   1012: goto -> 970
    //   1015: iadd
    //   1016: goto -> 1345
    //   1019: bipush #65
    //   1021: goto -> 217
    //   1024: ixor
    //   1025: goto -> 817
    //   1028: ldc_w 600673186
    //   1031: goto -> 1278
    //   1034: ishr
    //   1035: swap
    //   1036: bipush #7
    //   1038: goto -> 966
    //   1041: swap
    //   1042: iconst_4
    //   1043: ishl
    //   1044: goto -> 578
    //   1047: iadd
    //   1048: goto -> 195
    //   1051: ishr
    //   1052: swap
    //   1053: iconst_5
    //   1054: goto -> 244
    //   1057: ldc_w 446680925
    //   1060: goto -> 258
    //   1063: ldc_w 1764293822
    //   1066: goto -> 224
    //   1069: isub
    //   1070: goto -> 189
    //   1073: ishr
    //   1074: swap
    //   1075: iconst_3
    //   1076: goto -> 782
    //   1079: ldc_w 1443713824
    //   1082: goto -> 507
    //   1085: iadd
    //   1086: goto -> 221
    //   1089: iand
    //   1090: goto -> 394
    //   1093: iadd
    //   1094: goto -> 236
    //   1097: nop
    //   1098: nop
    //   1099: nop
    //   1100: nop
    //   1101: nop
    //   1102: athrow
    //   1103: iconst_0
    //   1104: istore #11
    //   1106: aload_3
    //   1107: iconst_4
    //   1108: aaload
    //   1109: checkcast java/lang/Integer
    //   1112: invokevirtual intValue : ()I
    //   1115: istore #10
    //   1117: goto -> 926
    //   1120: dup2
    //   1121: invokevirtual charAt : (I)C
    //   1124: goto -> 905
    //   1127: sipush #146
    //   1130: goto -> 801
    //   1133: ldc_w 419008375
    //   1136: goto -> 778
    //   1139: ldc_w 880983293
    //   1142: goto -> 1213
    //   1145: ldc_w 1378932635
    //   1148: goto -> 51
    //   1151: ishr
    //   1152: swap
    //   1153: iconst_4
    //   1154: goto -> 534
    //   1157: i2c
    //   1158: goto -> 1333
    //   1161: ldc 61440
    //   1163: iand
    //   1164: goto -> 1286
    //   1167: iadd
    //   1168: goto -> 1297
    //   1171: ixor
    //   1172: goto -> 306
    //   1175: ldc_w 1154424524
    //   1178: goto -> 461
    //   1181: aload_3
    //   1182: iconst_0
    //   1183: aaload
    //   1184: checkcast java/lang/Integer
    //   1187: invokevirtual intValue : ()I
    //   1190: istore #4
    //   1192: aload_3
    //   1193: iconst_1
    //   1194: aaload
    //   1195: checkcast java/lang/String
    //   1198: new java/lang/StringBuilder
    //   1201: dup
    //   1202: dup2_x1
    //   1203: pop2
    //   1204: invokespecial <init> : (Ljava/lang/String;)V
    //   1207: ldc_w -1030359865
    //   1210: goto -> 1133
    //   1213: ixor
    //   1214: goto -> 1028
    //   1217: ldc_w 446680925
    //   1220: goto -> 912
    //   1223: pop
    //   1224: goto -> 490
    //   1227: isub
    //   1228: goto -> 95
    //   1231: ldc_w 475237796
    //   1234: goto -> 1069
    //   1237: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1240: goto -> 552
    //   1243: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1246: goto -> 552
    //   1249: bipush #98
    //   1251: iadd
    //   1252: goto -> 103
    //   1255: bipush #45
    //   1257: goto -> 821
    //   1260: isub
    //   1261: goto -> 590
    //   1264: aaload
    //   1265: goto -> 479
    //   1268: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1271: goto -> 552
    //   1274: ior
    //   1275: goto -> 811
    //   1278: iadd
    //   1279: goto -> 1327
    //   1282: iadd
    //   1283: goto -> 750
    //   1286: bipush #12
    //   1288: ishr
    //   1289: goto -> 1041
    //   1292: bipush #18
    //   1294: goto -> 861
    //   1297: dup
    //   1298: goto -> 84
    //   1301: ixor
    //   1302: goto -> 497
    //   1305: dup2
    //   1306: invokevirtual charAt : (I)C
    //   1309: goto -> 1249
    //   1312: ldc_w 281477394
    //   1315: goto -> 125
    //   1318: isub
    //   1319: goto -> 165
    //   1322: bipush #13
    //   1324: goto -> 1073
    //   1327: ldc_w 842927020
    //   1330: goto -> 544
    //   1333: dup
    //   1334: dup2_x2
    //   1335: pop2
    //   1336: dup2_x2
    //   1337: dup2_x1
    //   1338: pop2
    //   1339: invokevirtual setCharAt : (IC)V
    //   1342: goto -> 213
    //   1345: ldc_w 1430916362
    //   1348: goto -> 33
    //   1351: pop
    //   1352: goto -> 177
    //   1355: iconst_0
    //   1356: goto -> 1089
  }
  
  public static native void guard();
  
  static {
    Loader.init(an.class);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\an.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */