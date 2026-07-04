import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2791;
import net.minecraft.class_2919;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import net.minecraft.class_6880;

public class ke extends usf {
  public static pw eyz;
  
  public dc jv;
  
  public dc nr;
  
  public Map wa;
  
  public Map ll;
  
  public static final MethodHandle[] vnx;
  
  public ke() {
    // Byte code:
    //   0: goto -> 119
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: iconst_m1
    //   10: <illegal opcode> JNT : ()Lyb;
    //   15: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   18: aload_0
    //   19: ldc -58501044
    //   21: ldc 392205811
    //   23: ldc 1022034745
    //   25: ishr
    //   26: iadd
    //   27: iconst_0
    //   28: ior
    //   29: ldc 57442432
    //   31: iand
    //   32: ldc '莬?톬쎬'
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   39: checkcast java/lang/StringBuilder
    //   42: goto -> 204
    //   45: swap
    //   46: ldc -77171838
    //   48: ldc 1805798117
    //   50: swap
    //   51: isub
    //   52: ldc 1882969958
    //   54: ixor
    //   55: dup2
    //   56: if_icmpge -> 453
    //   59: pop
    //   60: dup2
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   66: dup
    //   67: ldc 65024
    //   69: iand
    //   70: bipush #9
    //   72: ishr
    //   73: swap
    //   74: bipush #7
    //   76: ishl
    //   77: ior
    //   78: bipush #45
    //   80: iadd
    //   81: bipush #67
    //   83: iadd
    //   84: bipush #45
    //   86: ixor
    //   87: sipush #196
    //   90: iadd
    //   91: i2c
    //   92: dup
    //   93: dup2_x2
    //   94: pop2
    //   95: dup2_x2
    //   96: dup2_x1
    //   97: pop2
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   103: pop
    //   104: ldc -754299778
    //   106: ldc 449503972
    //   108: iadd
    //   109: iconst_1
    //   110: ior
    //   111: ldc 34258949
    //   113: iand
    //   114: iadd
    //   115: swap
    //   116: goto -> 45
    //   119: goto -> 429
    //   122: swap
    //   123: ldc 772408220
    //   125: ldc 374931184
    //   127: ishr
    //   128: bipush #16
    //   130: ior
    //   131: ldc 1385054260
    //   133: iand
    //   134: dup2
    //   135: if_icmpge -> 3
    //   138: pop
    //   139: dup2
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   145: dup
    //   146: ldc 65534
    //   148: iand
    //   149: iconst_1
    //   150: ishr
    //   151: swap
    //   152: bipush #15
    //   154: ishl
    //   155: ior
    //   156: sipush #228
    //   159: iadd
    //   160: dup
    //   161: ldc 32768
    //   163: iand
    //   164: bipush #15
    //   166: ishr
    //   167: swap
    //   168: iconst_1
    //   169: ishl
    //   170: ior
    //   171: iconst_4
    //   172: iadd
    //   173: bipush #83
    //   175: isub
    //   176: i2c
    //   177: dup
    //   178: dup2_x2
    //   179: pop2
    //   180: dup2_x2
    //   181: dup2_x1
    //   182: pop2
    //   183: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   188: pop
    //   189: ldc -617135394
    //   191: ldc 1241631078
    //   193: isub
    //   194: iconst_1
    //   195: ior
    //   196: ldc 675939847
    //   198: iand
    //   199: iadd
    //   200: swap
    //   201: goto -> 122
    //   204: swap
    //   205: ldc 727449642
    //   207: dup
    //   208: ldc -500409323
    //   210: iadd
    //   211: iushr
    //   212: iconst_5
    //   213: ixor
    //   214: dup2
    //   215: if_icmpge -> 303
    //   218: pop
    //   219: dup2
    //   220: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   225: dup
    //   226: ldc 61440
    //   228: iand
    //   229: bipush #12
    //   231: ishr
    //   232: swap
    //   233: iconst_4
    //   234: ishl
    //   235: ior
    //   236: dup
    //   237: ldc 65472
    //   239: iand
    //   240: bipush #6
    //   242: ishr
    //   243: swap
    //   244: bipush #10
    //   246: ishl
    //   247: ior
    //   248: bipush #107
    //   250: isub
    //   251: dup
    //   252: ldc 65532
    //   254: iand
    //   255: iconst_2
    //   256: ishr
    //   257: swap
    //   258: bipush #14
    //   260: ishl
    //   261: ior
    //   262: dup
    //   263: ldc 65504
    //   265: iand
    //   266: iconst_5
    //   267: ishr
    //   268: swap
    //   269: bipush #11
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
    //   286: ldc -1267884182
    //   288: ldc 691580379
    //   290: dup_x1
    //   291: iadd
    //   292: iushr
    //   293: iconst_1
    //   294: ior
    //   295: ldc -1643769711
    //   297: iand
    //   298: iadd
    //   299: swap
    //   300: goto -> 204
    //   303: pop2
    //   304: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   309: dconst_1
    //   310: ldc2_w 255.0
    //   313: ldc2_w 125.0
    //   316: dconst_1
    //   317: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   322: checkcast dc
    //   325: putfield jv : Ldc;
    //   328: aload_0
    //   329: ldc 478978295
    //   331: ldc -1877664915
    //   333: isub
    //   334: ldc -1938324086
    //   336: ixor
    //   337: ldc '柾臾⿾㷾㧾'
    //   339: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   344: checkcast java/lang/StringBuilder
    //   347: goto -> 45
    //   350: swap
    //   351: ldc -271336317
    //   353: ldc -2033544671
    //   355: ishl
    //   356: bipush #16
    //   358: ior
    //   359: ldc 541065976
    //   361: iand
    //   362: dup2
    //   363: if_icmpge -> 519
    //   366: pop
    //   367: dup2
    //   368: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   373: dup
    //   374: ldc 64512
    //   376: iand
    //   377: bipush #10
    //   379: ishr
    //   380: swap
    //   381: bipush #6
    //   383: ishl
    //   384: ior
    //   385: bipush #55
    //   387: isub
    //   388: sipush #194
    //   391: iadd
    //   392: sipush #203
    //   395: ixor
    //   396: bipush #118
    //   398: isub
    //   399: i2c
    //   400: dup
    //   401: dup2_x2
    //   402: pop2
    //   403: dup2_x2
    //   404: dup2_x1
    //   405: pop2
    //   406: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   411: pop
    //   412: ldc 1799530361
    //   414: ldc 353137191
    //   416: dup_x1
    //   417: ishl
    //   418: ishl
    //   419: iconst_0
    //   420: ior
    //   421: ldc -935100215
    //   423: iand
    //   424: iadd
    //   425: swap
    //   426: goto -> 350
    //   429: aload_0
    //   430: ldc 1977569073
    //   432: dup
    //   433: ldc 1823125180
    //   435: ixor
    //   436: iand
    //   437: ldc 290799873
    //   439: ixor
    //   440: ldc '᏾៾対⯾៾揾⟾対៾䯿돿⟾鏾᯾៾揾'
    //   442: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   447: checkcast java/lang/StringBuilder
    //   450: goto -> 350
    //   453: pop2
    //   454: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   459: dconst_1
    //   460: ldc2_w 10.0
    //   463: ldc2_w 5.0
    //   466: dconst_1
    //   467: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   472: checkcast dc
    //   475: putfield nr : Ldc;
    //   478: aload_0
    //   479: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   484: checkcast java/util/concurrent/ConcurrentHashMap
    //   487: putfield wa : Ljava/util/Map;
    //   490: aload_0
    //   491: iconst_2
    //   492: anewarray qee
    //   495: dup
    //   496: iconst_0
    //   497: aload_0
    //   498: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   503: aastore
    //   504: dup
    //   505: iconst_1
    //   506: aload_0
    //   507: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   512: aastore
    //   513: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   518: return
    //   519: pop2
    //   520: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   525: ldc 1249916621
    //   527: dup
    //   528: ishl
    //   529: ldc 114925568
    //   531: ixor
    //   532: ldc 'ﻌﻱﻴﻪﻻﺦﻴﻭﻺﻮﻭﻸﻱﻺﻭﻻ'
    //   534: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   539: checkcast java/lang/StringBuilder
    //   542: goto -> 122
  }
  
  public native void mg();
  
  public void q() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   12: return
  }
  
  @bd
  public void jw(wy paramwy) {
    // Byte code:
    //   0: goto -> 120
    //   3: ldc 562869977
    //   5: dup
    //   6: ishl
    //   7: ldc 20763120
    //   9: ior
    //   10: ldc 1342174715
    //   12: iand
    //   13: istore #8
    //   15: goto -> 430
    //   18: ldc 1745328781
    //   20: ldc 242738806
    //   22: dup2
    //   23: imul
    //   24: iushr
    //   25: iadd
    //   26: ldc -1695748876
    //   28: ior
    //   29: ldc -1678971147
    //   31: iand
    //   32: istore #8
    //   34: goto -> 601
    //   37: iload #6
    //   39: ineg
    //   40: iconst_1
    //   41: iadd
    //   42: iload_3
    //   43: iadd
    //   44: istore #7
    //   46: goto -> 581
    //   49: ldc -2135733798
    //   51: ldc -1734933157
    //   53: iushr
    //   54: ldc -1980340932
    //   56: ixor
    //   57: istore #8
    //   59: goto -> 430
    //   62: aload_0
    //   63: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   73: ifnull -> 128
    //   76: aload_0
    //   77: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   82: ifnonnull -> 146
    //   85: goto -> 128
    //   88: iload #7
    //   90: iload #6
    //   92: iload_3
    //   93: iadd
    //   94: if_icmpgt -> 49
    //   97: aload_0
    //   98: iload #7
    //   100: iload #4
    //   102: iload #6
    //   104: iadd
    //   105: iload #5
    //   107: isub
    //   108: aload_1
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;IILjava/lang/Object;)V
    //   114: iinc #7, 1
    //   117: goto -> 3
    //   120: ldc_w -1944542406
    //   123: istore #8
    //   125: goto -> 62
    //   128: ldc_w -740681626
    //   131: dup
    //   132: imul
    //   133: ldc_w -1474177468
    //   136: ior
    //   137: ldc_w -118499476
    //   140: iand
    //   141: istore #8
    //   143: goto -> 328
    //   146: ldc_w -1030599566
    //   149: ldc_w 2108426014
    //   152: isub
    //   153: ldc_w 858259979
    //   156: ior
    //   157: ldc_w -1145529669
    //   160: iand
    //   161: istore #8
    //   163: goto -> 328
    //   166: iinc #6, 1
    //   169: goto -> 18
    //   172: aload_1
    //   173: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_4587;
    //   178: astore #6
    //   180: aload #6
    //   182: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   187: return
    //   188: iload #6
    //   190: iload #5
    //   192: if_icmpgt -> 380
    //   195: iload #6
    //   197: ineg
    //   198: iload_3
    //   199: iadd
    //   200: istore #7
    //   202: goto -> 3
    //   205: aload_0
    //   206: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_757;
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_4184;
    //   221: astore_2
    //   222: aload_2
    //   223: ifnull -> 500
    //   226: aload_1
    //   227: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_4587;
    //   232: astore_3
    //   233: aload_3
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   239: aload_2
    //   240: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_243;
    //   245: astore #4
    //   247: aload_3
    //   248: <illegal opcode> JNT : ()Lnet/minecraft/class_7833;
    //   253: aload_2
    //   254: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   259: <illegal opcode> JNT : (Ljava/lang/Object;F)Lorg/joml/Quaternionf;
    //   264: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   269: aload_3
    //   270: <illegal opcode> JNT : ()Lnet/minecraft/class_7833;
    //   275: aload_2
    //   276: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   281: ldc_w 180.0
    //   284: fadd
    //   285: <illegal opcode> JNT : (Ljava/lang/Object;F)Lorg/joml/Quaternionf;
    //   290: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   295: aload_3
    //   296: aload #4
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   303: dneg
    //   304: aload #4
    //   306: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   311: dneg
    //   312: aload #4
    //   314: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   319: dneg
    //   320: <illegal opcode> JNT : (Ljava/lang/Object;DDD)V
    //   325: goto -> 500
    //   328: iload #8
    //   330: ldc_w 649383694
    //   333: iadd
    //   334: ldc_w 1799231951
    //   337: iadd
    //   338: ldc_w 42733967
    //   341: ixor
    //   342: ldc_w 1960421471
    //   345: iadd
    //   346: ldc_w 1506365493
    //   349: isub
    //   350: ldc_w 1772138056
    //   353: ixor
    //   354: lookupswitch default -> 564, -1954021911 -> 205, 168011952 -> 564
    //   380: ldc_w 994757180
    //   383: ldc_w 1896066494
    //   386: imul
    //   387: ldc_w 1044605897
    //   390: ixor
    //   391: istore #8
    //   393: goto -> 601
    //   396: iload #7
    //   398: iload #6
    //   400: iload_3
    //   401: iadd
    //   402: if_icmpge -> 565
    //   405: aload_0
    //   406: iload #7
    //   408: iload #4
    //   410: iload #6
    //   412: isub
    //   413: iload #5
    //   415: iadd
    //   416: iconst_1
    //   417: iadd
    //   418: aload_1
    //   419: <illegal opcode> JNT : (Ljava/lang/Object;IILjava/lang/Object;)V
    //   424: iinc #7, 1
    //   427: goto -> 581
    //   430: iload #8
    //   432: ldc_w 380731619
    //   435: isub
    //   436: ldc_w 1024364828
    //   439: isub
    //   440: ldc_w 1119246099
    //   443: ixor
    //   444: ldc_w 492047101
    //   447: ixor
    //   448: ldc_w 1173392560
    //   451: isub
    //   452: ldc_w 1719006572
    //   455: isub
    //   456: lookupswitch default -> 37, -1761067792 -> 396, -1116894041 -> 37, 571571469 -> 166, 1144545283 -> 88
    //   500: aload_0
    //   501: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   506: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   511: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   516: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   521: istore_3
    //   522: aload_0
    //   523: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   528: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   533: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   538: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   543: istore #4
    //   545: aload_0
    //   546: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   551: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   556: istore #5
    //   558: iconst_0
    //   559: istore #6
    //   561: goto -> 18
    //   564: return
    //   565: ldc_w 1276709566
    //   568: ldc_w 2010437476
    //   571: ixor
    //   572: ldc_w -560436964
    //   575: ixor
    //   576: istore #8
    //   578: goto -> 430
    //   581: ldc_w 4681032
    //   584: ldc_w -298855086
    //   587: ixor
    //   588: ldc_w 1883563233
    //   591: ior
    //   592: ldc_w 1910306533
    //   595: iand
    //   596: istore #8
    //   598: goto -> 430
    //   601: iload #8
    //   603: ldc_w 2096366603
    //   606: isub
    //   607: ldc_w 1475341670
    //   610: isub
    //   611: ldc_w 1068413891
    //   614: ixor
    //   615: ldc_w 1716400843
    //   618: isub
    //   619: ldc_w 1664726522
    //   622: isub
    //   623: ldc_w 1967718045
    //   626: isub
    //   627: lookupswitch default -> 188, -1160419611 -> 188, 2101380785 -> 172
  }
  
  public void ir(int paramInt1, int paramInt2, wy paramwy) {
    // Byte code:
    //   0: goto -> 128
    //   3: iload #11
    //   5: ldc_w 378789890
    //   8: isub
    //   9: ldc_w 1555685719
    //   12: isub
    //   13: ldc_w 1910366009
    //   16: iadd
    //   17: ldc_w 1406837147
    //   20: iadd
    //   21: ldc_w 47508969
    //   24: isub
    //   25: ldc_w 1451981739
    //   28: iadd
    //   29: lookupswitch default -> 350, -1952850961 -> 156, 1352012365 -> 350
    //   56: ldc_w 1132325102
    //   59: dup
    //   60: imul
    //   61: ldc_w 86291446
    //   64: ixor
    //   65: istore #11
    //   67: goto -> 3
    //   70: aload #7
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   77: ifeq -> 353
    //   80: aload #7
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   87: checkcast java/util/Map$Entry
    //   90: astore #8
    //   92: aload #8
    //   94: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   99: checkcast td
    //   102: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   112: <illegal opcode> JNT : ()Lpw;
    //   117: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   122: if_icmpeq -> 136
    //   125: goto -> 70
    //   128: ldc_w 607620517
    //   131: istore #11
    //   133: goto -> 280
    //   136: aload #8
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   143: checkcast java/util/Set
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   151: astore #9
    //   153: goto -> 56
    //   156: aload #9
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   163: ifeq -> 354
    //   166: aload #9
    //   168: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   173: checkcast net/minecraft/class_243
    //   176: astore #10
    //   178: aload_3
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   184: aload #10
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   191: aload #10
    //   193: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   198: aload #10
    //   200: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   205: aload #10
    //   207: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   212: dconst_1
    //   213: dadd
    //   214: aload #10
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   221: dconst_1
    //   222: dadd
    //   223: aload #10
    //   225: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   230: dconst_1
    //   231: dadd
    //   232: aload_0
    //   233: aload_0
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   239: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   244: <illegal opcode> JNT : (Ljava/lang/Object;I)Lpw;
    //   249: aload_0
    //   250: aload_0
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   256: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;I)Lpw;
    //   266: <illegal opcode> JNT : ()Ltt;
    //   271: iconst_0
    //   272: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   277: goto -> 56
    //   280: iload_1
    //   281: iload_2
    //   282: <illegal opcode> JNT : (II)J
    //   287: lstore #4
    //   289: aload_0
    //   290: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   295: lload #4
    //   297: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   302: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   307: ifeq -> 353
    //   310: aload_0
    //   311: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   316: lload #4
    //   318: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   323: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   328: checkcast java/util/Map
    //   331: astore #6
    //   333: aload #6
    //   335: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   340: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   345: astore #7
    //   347: goto -> 70
    //   350: goto -> 70
    //   353: return
    //   354: ldc_w 974891908
    //   357: ldc_w -640638499
    //   360: ixor
    //   361: ldc_w 175424784
    //   364: ior
    //   365: ldc_w -1166748362
    //   368: iand
    //   369: istore #11
    //   371: goto -> 3
  }
  
  public void vku() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   17: aload_0
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   28: ifnull -> 51
    //   31: aload_0
    //   32: <illegal opcode> JNT : ()Ljava/util/Map;
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/Map;)V
    //   42: aload_0
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   48: goto -> 51
    //   51: return
  }
  
  public pw hmpt(int paramInt) {
    // Byte code:
    //   0: goto -> 21
    //   3: sipush #191
    //   6: bipush #64
    //   8: sipush #191
    //   11: iload_1
    //   12: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   17: checkcast pw
    //   20: areturn
    //   21: goto -> 3
  }
  
  @bd
  public void lg(rz paramrz) {
    // Byte code:
    //   0: goto -> 40
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   9: ifnonnull -> 43
    //   12: aload_0
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   23: ifnull -> 43
    //   26: aload_0
    //   27: <illegal opcode> JNT : ()Ljava/util/Map;
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/Map;)V
    //   37: goto -> 43
    //   40: goto -> 3
    //   43: aload_0
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   54: aload_1
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   65: aload_1
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;II)Lnet/minecraft/class_2818;
    //   81: astore_2
    //   82: aload_0
    //   83: aload_2
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   89: return
  }
  
  @bd
  public void sdw(sgr paramsgr) {
    // Byte code:
    //   0: goto -> 118
    //   3: aload #5
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   10: ifeq -> 121
    //   13: aload #5
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   20: checkcast java/util/Set
    //   23: astore #6
    //   25: aload #6
    //   27: aload #4
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   34: pop
    //   35: goto -> 3
    //   38: aload_1
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   49: lstore_2
    //   50: aload_0
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   56: lload_2
    //   57: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   67: ifeq -> 121
    //   70: aload_1
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_243;
    //   81: astore #4
    //   83: aload_0
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   89: lload_2
    //   90: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   100: checkcast java/util/Map
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Collection;
    //   108: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   113: astore #5
    //   115: goto -> 3
    //   118: goto -> 122
    //   121: return
    //   122: aload_1
    //   123: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   133: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   143: ifne -> 38
    //   146: return
  }
  
  public void tk() {
    // Byte code:
    //   0: goto -> 32
    //   3: aload_1
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   9: ifeq -> 55
    //   12: aload_1
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   18: checkcast net/minecraft/class_2818
    //   21: astore_2
    //   22: aload_0
    //   23: aload_2
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   29: goto -> 39
    //   32: ldc_w 930038270
    //   35: istore_3
    //   36: goto -> 69
    //   39: ldc_w 1759420626
    //   42: ldc_w 1242294843
    //   45: imul
    //   46: ldc_w 676788420
    //   49: ixor
    //   50: istore_3
    //   51: goto -> 84
    //   54: return
    //   55: ldc_w -585012317
    //   58: dup
    //   59: swap
    //   60: iand
    //   61: ldc_w 1374306956
    //   64: ixor
    //   65: istore_3
    //   66: goto -> 84
    //   69: aload_0
    //   70: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   80: ifnonnull -> 136
    //   83: return
    //   84: iload_3
    //   85: ldc_w 1539399835
    //   88: iadd
    //   89: ldc_w 478119209
    //   92: isub
    //   93: ldc_w 1913960322
    //   96: iadd
    //   97: ldc_w 1061989150
    //   100: ixor
    //   101: ldc_w 489274581
    //   104: iadd
    //   105: ldc_w 307834001
    //   108: ixor
    //   109: lookupswitch default -> 3, 214956163 -> 54, 778489292 -> 3
    //   136: <illegal opcode> JNT : ()Ljava/util/List;
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   146: astore_1
    //   147: goto -> 39
  }
  
  public void rqb(class_2791 paramclass_2791) {
    // Byte code:
    //   0: goto -> 248
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   9: ifnonnull -> 13
    //   12: return
    //   13: aload_1
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   19: astore_2
    //   20: aload_2
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   26: lstore_3
    //   27: aload_0
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   38: astore #5
    //   40: aload_0
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   46: lload_3
    //   47: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   57: ifne -> 419
    //   60: aload #5
    //   62: ifnonnull -> 453
    //   65: goto -> 419
    //   68: ldc_w -232503520
    //   71: dup
    //   72: imul
    //   73: ldc_w -1649698760
    //   76: ixor
    //   77: istore #24
    //   79: goto -> 861
    //   82: iload #18
    //   84: iload #17
    //   86: if_icmpge -> 373
    //   89: aload #15
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   96: fconst_1
    //   97: fcmpl
    //   98: ifeq -> 322
    //   101: aload #10
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   108: fconst_1
    //   109: aload #15
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   116: fdiv
    //   117: fcmpl
    //   118: iflt -> 322
    //   121: goto -> 397
    //   124: ldc_w 98006966
    //   127: ldc_w 73790294
    //   130: iushr
    //   131: ldc_w 193655606
    //   134: ixor
    //   135: istore #24
    //   137: goto -> 806
    //   140: aload #15
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   147: ifeq -> 232
    //   150: aload #16
    //   152: aload_0
    //   153: aload #5
    //   155: aload #10
    //   157: aload #22
    //   159: aload #15
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   166: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)Ljava/util/ArrayList;
    //   171: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   176: pop
    //   177: goto -> 397
    //   180: iload #24
    //   182: ldc_w 269736442
    //   185: ixor
    //   186: ldc_w 694011892
    //   189: isub
    //   190: ldc_w 1319987370
    //   193: isub
    //   194: ldc_w 1913961699
    //   197: ixor
    //   198: ldc_w 1337254848
    //   201: isub
    //   202: ldc_w 280172780
    //   205: isub
    //   206: lookupswitch default -> 860, 209038710 -> 860, 1920983913 -> 660
    //   232: ldc_w 1745505238
    //   235: ldc_w -51305891
    //   238: imul
    //   239: ldc_w -1232758254
    //   242: ixor
    //   243: istore #24
    //   245: goto -> 928
    //   248: ldc_w -320202358
    //   251: istore #24
    //   253: goto -> 3
    //   256: ldc_w 1540022646
    //   259: ldc_w 1305101538
    //   262: ixor
    //   263: ldc_w -575335700
    //   266: ior
    //   267: ldc_w -4779283
    //   270: iand
    //   271: istore #24
    //   273: goto -> 806
    //   276: aload #16
    //   278: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   283: ifne -> 68
    //   286: aload #13
    //   288: aload #15
    //   290: aload #16
    //   292: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   297: pop
    //   298: goto -> 68
    //   301: aload_0
    //   302: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   307: lload_3
    //   308: <illegal opcode> JNT : (J)Ljava/lang/Long;
    //   313: aload #13
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   320: pop
    //   321: return
    //   322: ldc_w 766194315
    //   325: dup
    //   326: iushr
    //   327: ldc_w 534952659
    //   330: ixor
    //   331: istore #24
    //   333: goto -> 861
    //   336: aload #16
    //   338: aload_0
    //   339: aload #5
    //   341: aload #10
    //   343: aload #22
    //   345: aload #15
    //   347: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   352: aload #15
    //   354: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   359: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IF)Ljava/util/ArrayList;
    //   364: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   369: pop
    //   370: goto -> 397
    //   373: ldc_w 2062789369
    //   376: ldc_w 1107699395
    //   379: ldc_w -1921305400
    //   382: ior
    //   383: ixor
    //   384: ldc_w 443917005
    //   387: ior
    //   388: ldc_w 1534583757
    //   391: iand
    //   392: istore #24
    //   394: goto -> 861
    //   397: iinc #18, 1
    //   400: goto -> 403
    //   403: ldc_w -104750598
    //   406: ldc_w 1250673554
    //   409: imul
    //   410: ldc_w 1807532710
    //   413: ixor
    //   414: istore #24
    //   416: goto -> 861
    //   419: ldc_w -1435305885
    //   422: ldc_w -1170292115
    //   425: iadd
    //   426: ldc_w -495573899
    //   429: ixor
    //   430: istore #24
    //   432: goto -> 180
    //   435: ldc_w 1496615433
    //   438: dup
    //   439: iand
    //   440: ldc_w 1724319142
    //   443: ior
    //   444: ldc_w -137406474
    //   447: iand
    //   448: istore #24
    //   450: goto -> 928
    //   453: ldc_w 618797694
    //   456: dup
    //   457: swap
    //   458: ishr
    //   459: ldc_w 149771374
    //   462: ixor
    //   463: istore #24
    //   465: goto -> 180
    //   468: aload #14
    //   470: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   475: ifeq -> 256
    //   478: aload #14
    //   480: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   485: checkcast td
    //   488: astore #15
    //   490: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   495: checkcast java/util/HashSet
    //   498: astore #16
    //   500: aload #10
    //   502: lload #11
    //   504: aload #15
    //   506: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   511: aload #15
    //   513: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   518: <illegal opcode> JNT : (Ljava/lang/Object;JII)V
    //   523: aload #15
    //   525: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6017;
    //   530: aload #10
    //   532: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   537: istore #17
    //   539: iconst_0
    //   540: istore #18
    //   542: goto -> 403
    //   545: aload #10
    //   547: bipush #16
    //   549: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   554: iload #8
    //   556: iadd
    //   557: istore #19
    //   559: aload #10
    //   561: bipush #16
    //   563: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   568: iload #9
    //   570: iadd
    //   571: istore #20
    //   573: aload #15
    //   575: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6122;
    //   580: aload #10
    //   582: aload #15
    //   584: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_5868;
    //   589: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)I
    //   594: istore #21
    //   596: iload #19
    //   598: iload #21
    //   600: iload #20
    //   602: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   607: checkcast net/minecraft/class_2338
    //   610: astore #22
    //   612: aload_1
    //   613: iload #19
    //   615: iload #21
    //   617: iload #20
    //   619: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_6880;
    //   624: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Optional;
    //   629: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   634: checkcast net/minecraft/class_5321
    //   637: astore #23
    //   639: aload_0
    //   640: aload #23
    //   642: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   647: aload #15
    //   649: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   654: ifne -> 435
    //   657: goto -> 397
    //   660: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   665: checkcast java/util/HashSet
    //   668: astore #6
    //   670: aload_2
    //   671: iconst_1
    //   672: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/util/stream/Stream;
    //   677: aload #5
    //   679: aload #6
    //   681: <illegal opcode> accept : (Lnet/minecraft/class_638;Ljava/util/Set;)Ljava/util/function/Consumer;
    //   686: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   691: aload #6
    //   693: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   698: aload_0
    //   699: <illegal opcode> apply : (Lke;)Ljava/util/function/Function;
    //   704: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   709: <illegal opcode> JNT : ()Ljava/util/stream/Collector;
    //   714: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   719: checkcast java/util/Set
    //   722: astore #7
    //   724: aload_2
    //   725: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   730: iconst_4
    //   731: ishl
    //   732: istore #8
    //   734: aload_2
    //   735: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   740: iconst_4
    //   741: ishl
    //   742: istore #9
    //   744: <illegal opcode> JNT : ()Lnet/minecraft/class_2919$class_6675;
    //   749: lconst_0
    //   750: <illegal opcode> JNT : (Ljava/lang/Object;J)Lnet/minecraft/class_5819;
    //   755: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   760: checkcast net/minecraft/class_2919
    //   763: astore #10
    //   765: aload #10
    //   767: ldc2_w 6608149111735331168
    //   770: iload #8
    //   772: iload #9
    //   774: <illegal opcode> JNT : (Ljava/lang/Object;JII)J
    //   779: lstore #11
    //   781: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   786: checkcast java/util/HashMap
    //   789: astore #13
    //   791: aload #7
    //   793: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   798: astore #14
    //   800: goto -> 124
    //   803: goto -> 124
    //   806: iload #24
    //   808: ldc_w 367791886
    //   811: iadd
    //   812: ldc_w 1967480182
    //   815: ixor
    //   816: ldc_w 582758349
    //   819: isub
    //   820: ldc_w 848913083
    //   823: isub
    //   824: ldc_w 1880567090
    //   827: isub
    //   828: ldc_w 879946947
    //   831: iadd
    //   832: lookupswitch default -> 468, -1019704222 -> 468, -269833835 -> 301
    //   860: return
    //   861: iload #24
    //   863: ldc_w 1984729353
    //   866: ixor
    //   867: ldc_w 2117577991
    //   870: iadd
    //   871: ldc_w 1799057063
    //   874: iadd
    //   875: ldc_w 404967144
    //   878: iadd
    //   879: ldc_w 1155307926
    //   882: iadd
    //   883: ldc_w 1234768161
    //   886: iadd
    //   887: lookupswitch default -> 276, -930499960 -> 82, -105401335 -> 545, -45790959 -> 276, 254927486 -> 803
    //   928: iload #24
    //   930: ldc_w 1411756679
    //   933: ixor
    //   934: ldc_w 1931979641
    //   937: isub
    //   938: ldc_w 834835126
    //   941: iadd
    //   942: ldc_w 80220786
    //   945: isub
    //   946: ldc_w 2121926350
    //   949: ixor
    //   950: ldc_w 1552672787
    //   953: iadd
    //   954: lookupswitch default -> 336, 5994293 -> 140, 1296992843 -> 336
  }
  
  public List vh(class_5321 paramclass_5321) {
    // Byte code:
    //   0: goto -> 104
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Collection;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Optional;
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   29: checkcast java/util/List
    //   32: areturn
    //   33: ldc_w 2039754668
    //   36: ldc_w 1456439122
    //   39: ldc_w 1166257441
    //   42: ior
    //   43: iushr
    //   44: ldc_w 1563761665
    //   47: ixor
    //   48: istore_2
    //   49: goto -> 52
    //   52: iload_2
    //   53: ldc_w 1608452656
    //   56: isub
    //   57: ldc_w 1647529770
    //   60: iadd
    //   61: ldc_w 2105838002
    //   64: iadd
    //   65: ldc_w 941592004
    //   68: isub
    //   69: ldc_w 552395032
    //   72: ixor
    //   73: ldc_w 1871691024
    //   76: ixor
    //   77: lookupswitch default -> 3, -426357032 -> 3, -343078893 -> 147
    //   104: ldc_w 872606352
    //   107: istore_2
    //   108: goto -> 111
    //   111: aload_0
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   117: ifnonnull -> 33
    //   120: aload_0
    //   121: <illegal opcode> JNT : ()Ljava/util/Map;
    //   126: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/Map;)V
    //   131: goto -> 33
    //   134: ldc_w -713715516
    //   137: dup
    //   138: iushr
    //   139: ldc_w 1869383908
    //   142: ixor
    //   143: istore_2
    //   144: goto -> 52
    //   147: aload_0
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   153: aload_1
    //   154: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   159: ifeq -> 134
    //   162: aload_0
    //   163: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   168: aload_1
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   174: checkcast java/util/List
    //   177: areturn
  }
  
  public ArrayList uf(class_638 paramclass_638, class_2919 paramclass_2919, class_2338 paramclass_2338, int paramInt, float paramFloat) {
    // Byte code:
    //   0: goto -> 28
    //   3: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   8: checkcast java/util/ArrayList
    //   11: areturn
    //   12: ldc_w -1409107604
    //   15: ldc_w -1147319368
    //   18: iand
    //   19: ldc_w -1837426551
    //   22: ixor
    //   23: istore #28
    //   25: goto -> 502
    //   28: ldc_w 1336769734
    //   31: istore #28
    //   33: goto -> 158
    //   36: iload #27
    //   38: iload #23
    //   40: iload #24
    //   42: iadd
    //   43: if_icmpgt -> 482
    //   46: iload #22
    //   48: aload_1
    //   49: <illegal opcode> JNT : ()Lnet/minecraft/class_2902$class_2903;
    //   54: iload #26
    //   56: iload #27
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;II)I
    //   63: if_icmpgt -> 138
    //   66: aload_0
    //   67: aload_1
    //   68: aload_2
    //   69: iload #4
    //   71: dload #9
    //   73: dload #11
    //   75: dload #13
    //   77: dload #15
    //   79: dload #17
    //   81: dload #19
    //   83: iload #21
    //   85: iload #22
    //   87: iload #23
    //   89: iload #24
    //   91: iload #25
    //   93: fload #5
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IDDDDDDIIIIIF)Ljava/util/ArrayList;
    //   100: areturn
    //   101: ldc_w -1019900339
    //   104: ldc_w 86273182
    //   107: imul
    //   108: ldc_w 255669315
    //   111: ior
    //   112: ldc_w -1082264341
    //   115: iand
    //   116: istore #28
    //   118: goto -> 425
    //   121: iload #26
    //   123: iload #21
    //   125: iload #24
    //   127: iadd
    //   128: if_icmpgt -> 101
    //   131: iload #23
    //   133: istore #27
    //   135: goto -> 12
    //   138: ldc_w -203648287
    //   141: ldc_w -589699707
    //   144: ishl
    //   145: ldc_w 644153869
    //   148: ior
    //   149: ldc_w -1494383843
    //   152: iand
    //   153: istore #28
    //   155: goto -> 502
    //   158: aload_2
    //   159: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   164: ldc_w 3.1415927
    //   167: fmul
    //   168: fstore #6
    //   170: iload #4
    //   172: i2f
    //   173: ldc_w 8.0
    //   176: fdiv
    //   177: fstore #7
    //   179: iload #4
    //   181: i2f
    //   182: ldc_w 16.0
    //   185: fdiv
    //   186: fconst_2
    //   187: fmul
    //   188: fconst_1
    //   189: fadd
    //   190: fconst_2
    //   191: fdiv
    //   192: <illegal opcode> JNT : (F)I
    //   197: istore #8
    //   199: aload_3
    //   200: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   205: i2d
    //   206: fload #6
    //   208: f2d
    //   209: <illegal opcode> JNT : (D)D
    //   214: fload #7
    //   216: f2d
    //   217: dmul
    //   218: dadd
    //   219: dstore #9
    //   221: aload_3
    //   222: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   227: i2d
    //   228: fload #6
    //   230: f2d
    //   231: <illegal opcode> JNT : (D)D
    //   236: fload #7
    //   238: f2d
    //   239: dmul
    //   240: dsub
    //   241: dstore #11
    //   243: aload_3
    //   244: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   249: i2d
    //   250: fload #6
    //   252: f2d
    //   253: <illegal opcode> JNT : (D)D
    //   258: fload #7
    //   260: f2d
    //   261: dmul
    //   262: dadd
    //   263: dstore #13
    //   265: aload_3
    //   266: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   271: i2d
    //   272: fload #6
    //   274: f2d
    //   275: <illegal opcode> JNT : (D)D
    //   280: fload #7
    //   282: f2d
    //   283: dmul
    //   284: dsub
    //   285: dstore #15
    //   287: aload_3
    //   288: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   293: aload_2
    //   294: iconst_3
    //   295: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   300: iadd
    //   301: iconst_2
    //   302: isub
    //   303: i2d
    //   304: dstore #17
    //   306: aload_3
    //   307: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   312: aload_2
    //   313: iconst_3
    //   314: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   319: iadd
    //   320: iconst_2
    //   321: isub
    //   322: i2d
    //   323: dstore #19
    //   325: aload_3
    //   326: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   331: fload #7
    //   333: <illegal opcode> JNT : (F)I
    //   338: isub
    //   339: iload #8
    //   341: isub
    //   342: istore #21
    //   344: aload_3
    //   345: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   350: iconst_2
    //   351: isub
    //   352: iload #8
    //   354: isub
    //   355: istore #22
    //   357: aload_3
    //   358: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   363: fload #7
    //   365: <illegal opcode> JNT : (F)I
    //   370: isub
    //   371: iload #8
    //   373: isub
    //   374: istore #23
    //   376: iconst_2
    //   377: fload #7
    //   379: <illegal opcode> JNT : (F)I
    //   384: iload #8
    //   386: iadd
    //   387: imul
    //   388: istore #24
    //   390: iconst_2
    //   391: iconst_2
    //   392: iload #8
    //   394: iadd
    //   395: imul
    //   396: istore #25
    //   398: iload #21
    //   400: istore #26
    //   402: goto -> 405
    //   405: ldc_w 911736373
    //   408: ldc_w 934163075
    //   411: isub
    //   412: ldc_w -2108409118
    //   415: ior
    //   416: ldc_w -2016019730
    //   419: iand
    //   420: istore #28
    //   422: goto -> 425
    //   425: iload #28
    //   427: ldc_w 1732119410
    //   430: ixor
    //   431: ldc_w 1447635362
    //   434: iadd
    //   435: ldc_w 203763780
    //   438: ixor
    //   439: ldc_w 1969755845
    //   442: ixor
    //   443: ldc_w 1997534672
    //   446: iadd
    //   447: ldc_w 867173327
    //   450: isub
    //   451: lookupswitch default -> 3, -2066206796 -> 121, 2065793491 -> 3
    //   476: iinc #26, 1
    //   479: goto -> 405
    //   482: ldc_w 124034749
    //   485: ldc_w -1234919183
    //   488: ishl
    //   489: ldc_w -2057285212
    //   492: ior
    //   493: ldc_w -438274641
    //   496: iand
    //   497: istore #28
    //   499: goto -> 502
    //   502: iload #28
    //   504: ldc_w 1119671283
    //   507: ixor
    //   508: ldc_w 1475437715
    //   511: ixor
    //   512: ldc_w 1429802233
    //   515: iadd
    //   516: ldc_w 2108024387
    //   519: ixor
    //   520: ldc_w 2017423818
    //   523: iadd
    //   524: ldc_w 983574848
    //   527: ixor
    //   528: lookupswitch default -> 564, -878530936 -> 476, 1219096195 -> 36, 1461959855 -> 564
    //   564: iinc #27, 1
    //   567: goto -> 12
  }
  
  public ArrayList kfg(class_638 paramclass_638, class_2919 paramclass_2919, int paramInt1, double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, float paramFloat) {
    // Byte code:
    //   0: goto -> 888
    //   3: iinc #49, 1
    //   6: goto -> 700
    //   9: iload #55
    //   11: iload #48
    //   13: if_icmpgt -> 1192
    //   16: iload #55
    //   18: i2d
    //   19: ldc2_w 0.5
    //   22: dadd
    //   23: dload #41
    //   25: dsub
    //   26: dload #35
    //   28: ddiv
    //   29: dstore #56
    //   31: dload #50
    //   33: dload #50
    //   35: dmul
    //   36: dload #53
    //   38: dload #53
    //   40: dmul
    //   41: dadd
    //   42: dload #56
    //   44: dload #56
    //   46: dmul
    //   47: dadd
    //   48: dconst_1
    //   49: dcmpg
    //   50: ifge -> 959
    //   53: iload #49
    //   55: iload #16
    //   57: isub
    //   58: iload #52
    //   60: iload #17
    //   62: isub
    //   63: iload #19
    //   65: imul
    //   66: iadd
    //   67: iload #55
    //   69: iload #18
    //   71: isub
    //   72: iload #19
    //   74: imul
    //   75: iload #20
    //   77: imul
    //   78: iadd
    //   79: istore #58
    //   81: aload #22
    //   83: iload #58
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;I)Z
    //   90: ifne -> 959
    //   93: aload #22
    //   95: iload #58
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   102: aload #23
    //   104: iload #49
    //   106: iload #52
    //   108: iload #55
    //   110: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_2338$class_2339;
    //   115: pop
    //   116: iload #52
    //   118: bipush #-64
    //   120: if_icmplt -> 959
    //   123: iload #52
    //   125: sipush #320
    //   128: if_icmpge -> 959
    //   131: aload_1
    //   132: aload #23
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   139: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   144: ifeq -> 959
    //   147: aload_0
    //   148: aload_1
    //   149: aload #23
    //   151: fload #21
    //   153: aload_2
    //   154: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;)Z
    //   159: ifeq -> 959
    //   162: aload #25
    //   164: iload #49
    //   166: i2d
    //   167: iload #52
    //   169: i2d
    //   170: iload #55
    //   172: i2d
    //   173: <illegal opcode> JNT : (DDD)Ljava/lang/Object;
    //   178: checkcast net/minecraft/class_243
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   186: pop
    //   187: goto -> 959
    //   190: iinc #26, 1
    //   193: goto -> 872
    //   196: ldc_w -401530863
    //   199: ldc_w 493143389
    //   202: isub
    //   203: ldc_w 1742145434
    //   206: ixor
    //   207: istore #59
    //   209: goto -> 739
    //   212: iload #26
    //   214: iload_3
    //   215: if_icmpge -> 848
    //   218: iload #26
    //   220: i2f
    //   221: iload_3
    //   222: i2f
    //   223: fdiv
    //   224: fstore #35
    //   226: fload #35
    //   228: f2d
    //   229: dload #4
    //   231: dload #6
    //   233: <illegal opcode> JNT : (DDD)D
    //   238: dstore #27
    //   240: fload #35
    //   242: f2d
    //   243: dload #12
    //   245: dload #14
    //   247: <illegal opcode> JNT : (DDD)D
    //   252: dstore #29
    //   254: fload #35
    //   256: f2d
    //   257: dload #8
    //   259: dload #10
    //   261: <illegal opcode> JNT : (DDD)D
    //   266: dstore #31
    //   268: aload_2
    //   269: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   274: iload_3
    //   275: i2d
    //   276: dmul
    //   277: ldc2_w 16.0
    //   280: ddiv
    //   281: dstore #33
    //   283: ldc_w 3.1415927
    //   286: fload #35
    //   288: fmul
    //   289: f2d
    //   290: <illegal opcode> JNT : (D)F
    //   295: fconst_1
    //   296: fadd
    //   297: f2d
    //   298: dload #33
    //   300: dmul
    //   301: dconst_1
    //   302: dadd
    //   303: ldc2_w 2.0
    //   306: ddiv
    //   307: dstore #36
    //   309: aload #24
    //   311: iload #26
    //   313: iconst_4
    //   314: imul
    //   315: dload #27
    //   317: dastore
    //   318: aload #24
    //   320: iload #26
    //   322: iconst_4
    //   323: imul
    //   324: iconst_1
    //   325: iadd
    //   326: dload #29
    //   328: dastore
    //   329: aload #24
    //   331: iload #26
    //   333: iconst_4
    //   334: imul
    //   335: iconst_2
    //   336: iadd
    //   337: dload #31
    //   339: dastore
    //   340: aload #24
    //   342: iload #26
    //   344: iconst_4
    //   345: imul
    //   346: iconst_3
    //   347: iadd
    //   348: dload #36
    //   350: dastore
    //   351: iinc #26, 1
    //   354: goto -> 899
    //   357: aload #24
    //   359: iload #26
    //   361: iconst_4
    //   362: imul
    //   363: iconst_3
    //   364: iadd
    //   365: ldc2_w -1.0
    //   368: dastore
    //   369: goto -> 941
    //   372: ldc_w -969107124
    //   375: ldc_w 1163289084
    //   378: ldc_w 955018974
    //   381: iand
    //   382: iadd
    //   383: ldc_w 78765747
    //   386: ixor
    //   387: istore #59
    //   389: goto -> 739
    //   392: ldc_w 642812957
    //   395: ldc_w -686854452
    //   398: imul
    //   399: ldc_w -859804528
    //   402: ior
    //   403: ldc_w -287281192
    //   406: iand
    //   407: istore #59
    //   409: goto -> 739
    //   412: iconst_0
    //   413: istore #26
    //   415: goto -> 392
    //   418: iconst_0
    //   419: istore #26
    //   421: goto -> 872
    //   424: iload #59
    //   426: ldc_w 2141595440
    //   429: ixor
    //   430: ldc_w 414394082
    //   433: iadd
    //   434: ldc_w 1006065833
    //   437: iadd
    //   438: ldc_w 663333090
    //   441: iadd
    //   442: ldc_w 525480837
    //   445: iadd
    //   446: ldc_w 1974339763
    //   449: isub
    //   450: lookupswitch default -> 866, 542728015 -> 476, 1116177369 -> 866
    //   476: iload #35
    //   478: iload_3
    //   479: if_icmpge -> 196
    //   482: aload #24
    //   484: iload #35
    //   486: iconst_4
    //   487: imul
    //   488: iconst_3
    //   489: iadd
    //   490: daload
    //   491: dconst_0
    //   492: dcmpg
    //   493: ifle -> 941
    //   496: aload #24
    //   498: iload #26
    //   500: iconst_4
    //   501: imul
    //   502: daload
    //   503: aload #24
    //   505: iload #35
    //   507: iconst_4
    //   508: imul
    //   509: daload
    //   510: dsub
    //   511: dstore #27
    //   513: aload #24
    //   515: iload #26
    //   517: iconst_4
    //   518: imul
    //   519: iconst_1
    //   520: iadd
    //   521: daload
    //   522: aload #24
    //   524: iload #35
    //   526: iconst_4
    //   527: imul
    //   528: iconst_1
    //   529: iadd
    //   530: daload
    //   531: dsub
    //   532: dstore #29
    //   534: aload #24
    //   536: iload #26
    //   538: iconst_4
    //   539: imul
    //   540: iconst_2
    //   541: iadd
    //   542: daload
    //   543: aload #24
    //   545: iload #35
    //   547: iconst_4
    //   548: imul
    //   549: iconst_2
    //   550: iadd
    //   551: daload
    //   552: dsub
    //   553: dstore #31
    //   555: aload #24
    //   557: iload #26
    //   559: iconst_4
    //   560: imul
    //   561: iconst_3
    //   562: iadd
    //   563: daload
    //   564: aload #24
    //   566: iload #35
    //   568: iconst_4
    //   569: imul
    //   570: iconst_3
    //   571: iadd
    //   572: daload
    //   573: dsub
    //   574: dstore #33
    //   576: dload #33
    //   578: dload #33
    //   580: dmul
    //   581: dload #27
    //   583: dload #27
    //   585: dmul
    //   586: dload #29
    //   588: dload #29
    //   590: dmul
    //   591: dadd
    //   592: dload #31
    //   594: dload #31
    //   596: dmul
    //   597: dadd
    //   598: dcmpl
    //   599: ifle -> 941
    //   602: dload #33
    //   604: dconst_0
    //   605: dcmpl
    //   606: ifle -> 357
    //   609: aload #24
    //   611: iload #35
    //   613: iconst_4
    //   614: imul
    //   615: iconst_3
    //   616: iadd
    //   617: ldc2_w -1.0
    //   620: dastore
    //   621: goto -> 941
    //   624: iload #26
    //   626: iload_3
    //   627: iconst_1
    //   628: isub
    //   629: if_icmpge -> 372
    //   632: aload #24
    //   634: iload #26
    //   636: iconst_4
    //   637: imul
    //   638: iconst_3
    //   639: iadd
    //   640: daload
    //   641: dconst_0
    //   642: dcmpg
    //   643: ifle -> 196
    //   646: iload #26
    //   648: iconst_1
    //   649: iadd
    //   650: istore #35
    //   652: goto -> 832
    //   655: iload #52
    //   657: iload #47
    //   659: if_icmpgt -> 3
    //   662: iload #52
    //   664: i2d
    //   665: ldc2_w 0.5
    //   668: dadd
    //   669: dload #39
    //   671: dsub
    //   672: dload #35
    //   674: ddiv
    //   675: dstore #53
    //   677: dload #50
    //   679: dload #50
    //   681: dmul
    //   682: dload #53
    //   684: dload #53
    //   686: dmul
    //   687: dadd
    //   688: dconst_1
    //   689: dcmpg
    //   690: ifge -> 1192
    //   693: iload #45
    //   695: istore #55
    //   697: goto -> 9
    //   700: iload #49
    //   702: iload #46
    //   704: if_icmpgt -> 190
    //   707: iload #49
    //   709: i2d
    //   710: ldc2_w 0.5
    //   713: dadd
    //   714: dload #37
    //   716: dsub
    //   717: dload #35
    //   719: ddiv
    //   720: dstore #50
    //   722: dload #50
    //   724: dload #50
    //   726: dmul
    //   727: dconst_1
    //   728: dcmpg
    //   729: ifge -> 3
    //   732: iload #44
    //   734: istore #52
    //   736: goto -> 655
    //   739: iload #59
    //   741: ldc_w 1287531785
    //   744: isub
    //   745: ldc_w 836632217
    //   748: ixor
    //   749: ldc_w 588877280
    //   752: isub
    //   753: ldc_w 2056552322
    //   756: iadd
    //   757: ldc_w 1161301374
    //   760: iadd
    //   761: ldc_w 973300939
    //   764: iadd
    //   765: lookupswitch default -> 624, -1609293537 -> 212, -1509480864 -> 896, 459631862 -> 418, 672608935 -> 935, 876249369 -> 412, 1160079148 -> 1016, 1754669569 -> 624
    //   832: ldc_w 1415106388
    //   835: ldc_w -1643683627
    //   838: ishr
    //   839: ldc_w -2061031038
    //   842: ixor
    //   843: istore #59
    //   845: goto -> 424
    //   848: ldc_w -1113078526
    //   851: dup
    //   852: ldc_w 372344900
    //   855: iushr
    //   856: imul
    //   857: ldc_w -661219232
    //   860: ixor
    //   861: istore #59
    //   863: goto -> 739
    //   866: iinc #35, 1
    //   869: goto -> 832
    //   872: ldc_w 1741408454
    //   875: ldc_w 803715303
    //   878: imul
    //   879: ldc_w 162222155
    //   882: ixor
    //   883: istore #59
    //   885: goto -> 739
    //   888: ldc_w 1979269108
    //   891: istore #59
    //   893: goto -> 965
    //   896: aload #25
    //   898: areturn
    //   899: ldc_w -1150445429
    //   902: ldc_w -1158276571
    //   905: ldc_w -300506060
    //   908: ior
    //   909: iushr
    //   910: ldc_w 1161721197
    //   913: ixor
    //   914: istore #59
    //   916: goto -> 739
    //   919: ldc_w 2116632832
    //   922: ldc_w 1991951474
    //   925: iadd
    //   926: ldc_w -1079022457
    //   929: ixor
    //   930: istore #59
    //   932: goto -> 739
    //   935: iinc #26, 1
    //   938: goto -> 392
    //   941: ldc_w 1612086264
    //   944: dup
    //   945: ishr
    //   946: ldc_w 1661540266
    //   949: ior
    //   950: ldc_w -7643221
    //   953: iand
    //   954: istore #59
    //   956: goto -> 424
    //   959: iinc #55, 1
    //   962: goto -> 9
    //   965: iload #19
    //   967: iload #20
    //   969: imul
    //   970: iload #19
    //   972: imul
    //   973: <illegal opcode> JNT : (I)Ljava/lang/Object;
    //   978: checkcast java/util/BitSet
    //   981: astore #22
    //   983: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   988: checkcast net/minecraft/class_2338$class_2339
    //   991: astore #23
    //   993: iload_3
    //   994: iconst_4
    //   995: imul
    //   996: newarray double
    //   998: astore #24
    //   1000: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1005: checkcast java/util/ArrayList
    //   1008: astore #25
    //   1010: iconst_0
    //   1011: istore #26
    //   1013: goto -> 899
    //   1016: iload #26
    //   1018: iload_3
    //   1019: if_icmpge -> 919
    //   1022: aload #24
    //   1024: iload #26
    //   1026: iconst_4
    //   1027: imul
    //   1028: iconst_3
    //   1029: iadd
    //   1030: daload
    //   1031: dstore #35
    //   1033: dload #35
    //   1035: dconst_0
    //   1036: dcmpg
    //   1037: iflt -> 190
    //   1040: aload #24
    //   1042: iload #26
    //   1044: iconst_4
    //   1045: imul
    //   1046: daload
    //   1047: dstore #37
    //   1049: aload #24
    //   1051: iload #26
    //   1053: iconst_4
    //   1054: imul
    //   1055: iconst_1
    //   1056: iadd
    //   1057: daload
    //   1058: dstore #39
    //   1060: aload #24
    //   1062: iload #26
    //   1064: iconst_4
    //   1065: imul
    //   1066: iconst_2
    //   1067: iadd
    //   1068: daload
    //   1069: dstore #41
    //   1071: dload #37
    //   1073: dload #35
    //   1075: dsub
    //   1076: <illegal opcode> JNT : (D)I
    //   1081: iload #16
    //   1083: <illegal opcode> JNT : (II)I
    //   1088: istore #43
    //   1090: dload #39
    //   1092: dload #35
    //   1094: dsub
    //   1095: <illegal opcode> JNT : (D)I
    //   1100: iload #17
    //   1102: <illegal opcode> JNT : (II)I
    //   1107: istore #44
    //   1109: dload #41
    //   1111: dload #35
    //   1113: dsub
    //   1114: <illegal opcode> JNT : (D)I
    //   1119: iload #18
    //   1121: <illegal opcode> JNT : (II)I
    //   1126: istore #45
    //   1128: dload #37
    //   1130: dload #35
    //   1132: dadd
    //   1133: <illegal opcode> JNT : (D)I
    //   1138: iload #43
    //   1140: <illegal opcode> JNT : (II)I
    //   1145: istore #46
    //   1147: dload #39
    //   1149: dload #35
    //   1151: dadd
    //   1152: <illegal opcode> JNT : (D)I
    //   1157: iload #44
    //   1159: <illegal opcode> JNT : (II)I
    //   1164: istore #47
    //   1166: dload #41
    //   1168: dload #35
    //   1170: dadd
    //   1171: <illegal opcode> JNT : (D)I
    //   1176: iload #45
    //   1178: <illegal opcode> JNT : (II)I
    //   1183: istore #48
    //   1185: iload #43
    //   1187: istore #49
    //   1189: goto -> 700
    //   1192: iinc #52, 1
    //   1195: goto -> 655
  }
  
  public boolean yjp(class_638 paramclass_638, class_2338 paramclass_2338, float paramFloat, class_2919 paramclass_2919) {
    // Byte code:
    //   0: goto -> 211
    //   3: iconst_1
    //   4: ireturn
    //   5: iinc #7, 1
    //   8: goto -> 50
    //   11: ldc_w 1600409701
    //   14: ldc_w -894133324
    //   17: dup
    //   18: ior
    //   19: ishl
    //   20: ldc_w 1927890342
    //   23: ixor
    //   24: istore #9
    //   26: goto -> 91
    //   29: <illegal opcode> JNT : ()[Lnet/minecraft/class_2350;
    //   34: checkcast [Lnet/minecraft/class_2350;
    //   37: astore #5
    //   39: aload #5
    //   41: arraylength
    //   42: istore #6
    //   44: iconst_0
    //   45: istore #7
    //   47: goto -> 50
    //   50: ldc_w 1567035682
    //   53: ldc_w -715068112
    //   56: iadd
    //   57: ldc_w -636332907
    //   60: ior
    //   61: ldc_w -77900617
    //   64: iand
    //   65: istore #9
    //   67: goto -> 246
    //   70: ldc_w -1355241166
    //   73: ldc_w 1417546762
    //   76: swap
    //   77: iand
    //   78: ldc_w 841134889
    //   81: ior
    //   82: ldc_w 2143008681
    //   85: iand
    //   86: istore #9
    //   88: goto -> 246
    //   91: iload #9
    //   93: ldc_w 1674078574
    //   96: iadd
    //   97: ldc_w 2028362157
    //   100: ixor
    //   101: ldc_w 40616180
    //   104: iadd
    //   105: ldc_w 773087213
    //   108: isub
    //   109: ldc_w 468099593
    //   112: iadd
    //   113: ldc_w 552298537
    //   116: iadd
    //   117: lookupswitch default -> 3, -1315872270 -> 3, -1025927177 -> 29
    //   144: iload #7
    //   146: iload #6
    //   148: if_icmpge -> 70
    //   151: aload #5
    //   153: iload #7
    //   155: aaload
    //   156: astore #8
    //   158: aload_1
    //   159: aload_2
    //   160: aload #8
    //   162: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2382;
    //   167: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   172: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   177: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   182: ifne -> 5
    //   185: fload_3
    //   186: fconst_1
    //   187: fcmpl
    //   188: ifeq -> 5
    //   191: iconst_0
    //   192: ireturn
    //   193: ldc_w 747598867
    //   196: ldc_w -187931679
    //   199: iushr
    //   200: ldc_w 1942598060
    //   203: ixor
    //   204: istore #9
    //   206: goto -> 91
    //   209: iconst_1
    //   210: ireturn
    //   211: ldc_w 1696912206
    //   214: istore #9
    //   216: goto -> 219
    //   219: fload_3
    //   220: fconst_0
    //   221: fcmpl
    //   222: ifeq -> 11
    //   225: fload_3
    //   226: fconst_1
    //   227: fcmpl
    //   228: ifeq -> 193
    //   231: aload #4
    //   233: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   238: fload_3
    //   239: fcmpl
    //   240: iflt -> 193
    //   243: goto -> 11
    //   246: iload #9
    //   248: ldc_w 67965944
    //   251: isub
    //   252: ldc_w 2099284942
    //   255: isub
    //   256: ldc_w 1340061783
    //   259: isub
    //   260: ldc_w 1249029664
    //   263: isub
    //   264: ldc_w 572059233
    //   267: ixor
    //   268: ldc_w 1034275839
    //   271: ixor
    //   272: lookupswitch default -> 144, -1049728060 -> 144, 84380018 -> 209
  }
  
  public ArrayList ky(class_638 paramclass_638, class_2919 paramclass_2919, class_2338 paramclass_2338, int paramInt) {
    // Byte code:
    //   0: goto -> 110
    //   3: aload #5
    //   5: areturn
    //   6: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   11: checkcast java/util/ArrayList
    //   14: astore #5
    //   16: aload_2
    //   17: iload #4
    //   19: iconst_1
    //   20: iadd
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   26: istore #6
    //   28: iconst_0
    //   29: istore #7
    //   31: goto -> 34
    //   34: ldc_w -738120011
    //   37: ldc_w 1488590402
    //   40: iand
    //   41: ldc_w -104601721
    //   44: ixor
    //   45: istore #11
    //   47: goto -> 50
    //   50: iload #11
    //   52: ldc_w 506986843
    //   55: ixor
    //   56: ldc_w 643405660
    //   59: iadd
    //   60: ldc_w 2025614405
    //   63: ixor
    //   64: ldc_w 1792727587
    //   67: ixor
    //   68: ldc_w 1552026470
    //   71: iadd
    //   72: ldc_w 1456953383
    //   75: iadd
    //   76: lookupswitch default -> 118, -278091678 -> 3, 2139959787 -> 118
    //   104: iinc #7, 1
    //   107: goto -> 34
    //   110: ldc_w 1776581473
    //   113: istore #11
    //   115: goto -> 6
    //   118: iload #7
    //   120: iload #6
    //   122: if_icmpge -> 272
    //   125: iload #7
    //   127: bipush #7
    //   129: <illegal opcode> JNT : (II)I
    //   134: istore #4
    //   136: aload_0
    //   137: aload_2
    //   138: iload #4
    //   140: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)I
    //   145: aload_3
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   151: iadd
    //   152: istore #8
    //   154: aload_0
    //   155: aload_2
    //   156: iload #4
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)I
    //   163: aload_3
    //   164: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   169: iadd
    //   170: istore #9
    //   172: aload_0
    //   173: aload_2
    //   174: iload #4
    //   176: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)I
    //   181: aload_3
    //   182: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   187: iadd
    //   188: istore #10
    //   190: aload_1
    //   191: iload #8
    //   193: iload #9
    //   195: iload #10
    //   197: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   202: checkcast net/minecraft/class_2338
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   210: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   215: ifeq -> 104
    //   218: aload_0
    //   219: aload_1
    //   220: iload #8
    //   222: iload #9
    //   224: iload #10
    //   226: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   231: checkcast net/minecraft/class_2338
    //   234: fconst_1
    //   235: aload_2
    //   236: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;)Z
    //   241: ifeq -> 104
    //   244: aload #5
    //   246: iload #8
    //   248: i2d
    //   249: iload #9
    //   251: i2d
    //   252: iload #10
    //   254: i2d
    //   255: <illegal opcode> JNT : (DDD)Ljava/lang/Object;
    //   260: checkcast net/minecraft/class_243
    //   263: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   268: pop
    //   269: goto -> 104
    //   272: ldc_w -272206262
    //   275: ldc_w 1475036191
    //   278: ishl
    //   279: ldc_w 371481100
    //   282: ixor
    //   283: istore #11
    //   285: goto -> 50
  }
  
  public int fuf(class_2919 paramclass_2919, int paramInt) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_1
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   12: aload_1
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   18: fsub
    //   19: iload_2
    //   20: i2f
    //   21: fmul
    //   22: <illegal opcode> JNT : (F)I
    //   27: ireturn
  }
  
  static {
    // Byte code:
    //   0: ldc ke
    //   2: invokestatic init : (Ljava/lang/Class;)V
    //   5: ldc_w -1963534882
    //   8: ldc_w -1681700837
    //   11: iand
    //   12: ldc_w -1966980809
    //   15: ixor
    //   16: anewarray java/lang/invoke/MethodHandle
    //   19: putstatic ke.vnx : [Ljava/lang/invoke/MethodHandle;
    //   22: goto -> 44
    //   25: sipush #130
    //   28: bipush #98
    //   30: bipush #83
    //   32: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   37: checkcast pw
    //   40: putstatic ke.eyz : Lpw;
    //   43: return
    //   44: goto -> 25
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 797
    //   3: dup2
    //   4: invokevirtual charAt : (I)C
    //   7: goto -> 698
    //   10: ldc_w 65520
    //   13: iand
    //   14: goto -> 1059
    //   17: isub
    //   18: goto -> 194
    //   21: ior
    //   22: goto -> 851
    //   25: iand
    //   26: goto -> 1272
    //   29: iand
    //   30: goto -> 138
    //   33: ldc_w 437591429
    //   36: goto -> 1258
    //   39: iconst_0
    //   40: goto -> 987
    //   43: bipush #39
    //   45: goto -> 355
    //   48: iadd
    //   49: goto -> 491
    //   52: pop
    //   53: goto -> 162
    //   56: iconst_4
    //   57: goto -> 991
    //   60: ishl
    //   61: goto -> 516
    //   64: iand
    //   65: goto -> 128
    //   68: ldc_w 63488
    //   71: goto -> 272
    //   74: sipush #236
    //   77: goto -> 264
    //   80: pop2
    //   81: invokevirtual toString : ()Ljava/lang/String;
    //   84: astore #5
    //   86: aload_3
    //   87: iconst_2
    //   88: aaload
    //   89: checkcast java/lang/String
    //   92: new java/lang/StringBuilder
    //   95: dup
    //   96: dup2_x1
    //   97: pop2
    //   98: invokespecial <init> : (Ljava/lang/String;)V
    //   101: ldc_w 1381765104
    //   104: goto -> 564
    //   107: dup2
    //   108: goto -> 716
    //   111: iadd
    //   112: goto -> 1232
    //   115: dup
    //   116: goto -> 68
    //   119: isub
    //   120: goto -> 204
    //   123: bipush #105
    //   125: goto -> 1064
    //   128: bipush #16
    //   130: goto -> 276
    //   133: bipush #83
    //   135: goto -> 955
    //   138: iadd
    //   139: goto -> 254
    //   142: iadd
    //   143: goto -> 1178
    //   146: dup
    //   147: goto -> 1035
    //   150: iconst_0
    //   151: goto -> 64
    //   154: ixor
    //   155: goto -> 827
    //   158: iadd
    //   159: goto -> 385
    //   162: ldc_w -2101393179
    //   165: goto -> 650
    //   168: ldc_w 46316154
    //   171: goto -> 662
    //   174: ixor
    //   175: goto -> 907
    //   178: ishl
    //   179: goto -> 576
    //   182: dup
    //   183: dup2_x2
    //   184: pop2
    //   185: dup2_x2
    //   186: dup2_x1
    //   187: pop2
    //   188: invokevirtual setCharAt : (IC)V
    //   191: goto -> 52
    //   194: sipush #246
    //   197: goto -> 806
    //   200: ishl
    //   201: goto -> 632
    //   204: ldc_w 530195628
    //   207: goto -> 1028
    //   210: aload_2
    //   211: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   214: goto -> 869
    //   217: ixor
    //   218: goto -> 115
    //   221: ishl
    //   222: goto -> 1148
    //   225: iadd
    //   226: goto -> 510
    //   229: sipush #151
    //   232: goto -> 865
    //   235: imul
    //   236: goto -> 783
    //   239: bipush #117
    //   241: goto -> 506
    //   244: pop
    //   245: goto -> 656
    //   248: ldc_w 1898721983
    //   251: goto -> 309
    //   254: goto -> 1122
    //   257: ishr
    //   258: swap
    //   259: bipush #14
    //   261: goto -> 530
    //   264: ixor
    //   265: goto -> 767
    //   268: isub
    //   269: goto -> 43
    //   272: iand
    //   273: goto -> 711
    //   276: ishr
    //   277: swap
    //   278: iconst_0
    //   279: goto -> 1416
    //   282: ldc_w -1588591839
    //   285: goto -> 1101
    //   288: dup2_x2
    //   289: pop2
    //   290: dup2_x2
    //   291: dup2_x1
    //   292: pop2
    //   293: invokevirtual setCharAt : (IC)V
    //   296: goto -> 390
    //   299: ixor
    //   300: goto -> 1203
    //   303: ldc_w 2115758090
    //   306: goto -> 1365
    //   309: isub
    //   310: goto -> 394
    //   313: ldc_w 1022358990
    //   316: goto -> 487
    //   319: ldc_w 1644826413
    //   322: goto -> 934
    //   325: sipush #237
    //   328: goto -> 268
    //   331: ishr
    //   332: swap
    //   333: iconst_5
    //   334: goto -> 502
    //   337: swap
    //   338: iconst_4
    //   339: ishl
    //   340: goto -> 616
    //   343: ldc_w 65520
    //   346: goto -> 763
    //   349: ldc_w 2115758090
    //   352: goto -> 48
    //   355: isub
    //   356: goto -> 520
    //   359: iconst_5
    //   360: goto -> 1109
    //   363: ldc_w 44171425
    //   366: goto -> 1002
    //   369: iand
    //   370: goto -> 359
    //   373: iand
    //   374: goto -> 1268
    //   377: isub
    //   378: goto -> 541
    //   381: ior
    //   382: goto -> 1355
    //   385: swap
    //   386: aastore
    //   387: goto -> 210
    //   390: pop
    //   391: goto -> 481
    //   394: ldc_w 1455567227
    //   397: goto -> 624
    //   400: aaload
    //   401: goto -> 603
    //   404: iadd
    //   405: goto -> 597
    //   408: pop2
    //   409: invokevirtual toString : ()Ljava/lang/String;
    //   412: ldc ke
    //   414: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   417: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   420: astore #6
    //   422: aload_3
    //   423: iconst_3
    //   424: aaload
    //   425: checkcast java/lang/String
    //   428: new java/lang/StringBuilder
    //   431: dup
    //   432: dup2_x1
    //   433: pop2
    //   434: invokespecial <init> : (Ljava/lang/String;)V
    //   437: ldc_w -201295603
    //   440: goto -> 1010
    //   443: ldc_w 929257087
    //   446: goto -> 111
    //   449: aload_3
    //   450: iconst_0
    //   451: aaload
    //   452: checkcast java/lang/Integer
    //   455: invokevirtual intValue : ()I
    //   458: istore #4
    //   460: aload_3
    //   461: iconst_1
    //   462: aaload
    //   463: checkcast java/lang/String
    //   466: new java/lang/StringBuilder
    //   469: dup
    //   470: dup2_x1
    //   471: pop2
    //   472: invokespecial <init> : (Ljava/lang/String;)V
    //   475: ldc_w -536992167
    //   478: goto -> 313
    //   481: ldc_w -1815809280
    //   484: goto -> 1392
    //   487: iadd
    //   488: goto -> 546
    //   491: ldc_w 1382721471
    //   494: goto -> 789
    //   497: bipush #68
    //   499: goto -> 1340
    //   502: ishl
    //   503: goto -> 21
    //   506: ixor
    //   507: goto -> 810
    //   510: ldc_w 651390636
    //   513: goto -> 1144
    //   516: iconst_1
    //   517: goto -> 1238
    //   520: sipush #195
    //   523: goto -> 899
    //   526: pop
    //   527: goto -> 927
    //   530: ishl
    //   531: goto -> 1024
    //   534: swap
    //   535: bipush #12
    //   537: ishl
    //   538: goto -> 861
    //   541: bipush #63
    //   543: goto -> 707
    //   546: ldc_w 485366823
    //   549: goto -> 560
    //   552: ishl
    //   553: goto -> 381
    //   556: isub
    //   557: goto -> 736
    //   560: ixor
    //   561: goto -> 1377
    //   564: ldc_w -1291705589
    //   567: goto -> 299
    //   570: bipush #12
    //   572: ishr
    //   573: goto -> 337
    //   576: ior
    //   577: goto -> 1051
    //   580: ldc_w 996207602
    //   583: goto -> 225
    //   586: bipush #9
    //   588: goto -> 686
    //   591: ldc_w 1249882211
    //   594: goto -> 831
    //   597: ldc_w 1504630464
    //   600: goto -> 773
    //   603: dup
    //   604: ifnonnull -> 841
    //   607: goto -> 1020
    //   610: sipush #237
    //   613: goto -> 1398
    //   616: ior
    //   617: goto -> 325
    //   620: ixor
    //   621: goto -> 443
    //   624: ixor
    //   625: goto -> 580
    //   628: dup2
    //   629: goto -> 757
    //   632: ior
    //   633: goto -> 74
    //   636: i2c
    //   637: goto -> 938
    //   640: ldc_w 1055014454
    //   643: goto -> 158
    //   646: dup
    //   647: goto -> 1242
    //   650: ldc_w 1441536594
    //   653: goto -> 60
    //   656: ldc_w -889914679
    //   659: goto -> 1162
    //   662: isub
    //   663: goto -> 1289
    //   666: aload_3
    //   667: iconst_4
    //   668: aaload
    //   669: checkcast java/lang/Integer
    //   672: invokevirtual intValue : ()I
    //   675: istore #10
    //   677: goto -> 722
    //   680: ldc_w 1644826413
    //   683: goto -> 879
    //   686: ishr
    //   687: swap
    //   688: bipush #7
    //   690: goto -> 221
    //   693: ldc 65532
    //   695: goto -> 373
    //   698: iconst_3
    //   699: iadd
    //   700: goto -> 1350
    //   703: dup2
    //   704: goto -> 1406
    //   707: iadd
    //   708: goto -> 1041
    //   711: bipush #11
    //   713: goto -> 331
    //   716: if_icmpge -> 408
    //   719: goto -> 526
    //   722: getstatic ke.vnx : [Ljava/lang/invoke/MethodHandle;
    //   725: iload #10
    //   727: goto -> 730
    //   730: ldc_w 437591429
    //   733: goto -> 1055
    //   736: ldc_w 530195628
    //   739: goto -> 1133
    //   742: iadd
    //   743: goto -> 591
    //   746: dup2_x2
    //   747: pop2
    //   748: dup2_x2
    //   749: dup2_x1
    //   750: pop2
    //   751: invokevirtual setCharAt : (IC)V
    //   754: goto -> 244
    //   757: if_icmpge -> 80
    //   760: goto -> 975
    //   763: iand
    //   764: goto -> 56
    //   767: sipush #167
    //   770: goto -> 1285
    //   773: iadd
    //   774: goto -> 1262
    //   777: ldc_w 1953178693
    //   780: goto -> 119
    //   783: ldc_w 898719489
    //   786: goto -> 154
    //   789: ixor
    //   790: goto -> 319
    //   793: dup
    //   794: goto -> 150
    //   797: goto -> 666
    //   800: ldc_w 1953178693
    //   803: goto -> 556
    //   806: ixor
    //   807: goto -> 133
    //   810: sipush #243
    //   813: goto -> 983
    //   816: new java/lang/UnsupportedOperationException
    //   819: dup
    //   820: ldc_w 'Unsupported handle type!'
    //   823: invokespecial <init> : (Ljava/lang/String;)V
    //   826: athrow
    //   827: iadd
    //   828: goto -> 883
    //   831: iadd
    //   832: goto -> 1344
    //   835: ldc_w 476185623
    //   838: goto -> 29
    //   841: dup
    //   842: getstatic ke.vnx : [Ljava/lang/invoke/MethodHandle;
    //   845: swap
    //   846: iload #10
    //   848: goto -> 33
    //   851: sipush #204
    //   854: goto -> 1402
    //   857: dup
    //   858: goto -> 1116
    //   861: ior
    //   862: goto -> 497
    //   865: ixor
    //   866: goto -> 857
    //   869: astore_0
    //   870: new java/lang/invoke/MutableCallSite
    //   873: dup
    //   874: aload_0
    //   875: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   878: areturn
    //   879: isub
    //   880: goto -> 777
    //   883: goto -> 1247
    //   886: aload_0
    //   887: aload #7
    //   889: aload #5
    //   891: aload #6
    //   893: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   896: goto -> 841
    //   899: iadd
    //   900: goto -> 646
    //   903: i2c
    //   904: goto -> 182
    //   907: ldc_w 919568595
    //   910: goto -> 620
    //   913: ldc_w 1918152457
    //   916: goto -> 979
    //   919: dup
    //   920: goto -> 343
    //   923: iadd
    //   924: goto -> 640
    //   927: dup2
    //   928: invokevirtual charAt : (I)C
    //   931: goto -> 146
    //   934: isub
    //   935: goto -> 800
    //   938: dup
    //   939: goto -> 746
    //   942: aload_0
    //   943: aload #7
    //   945: aload #5
    //   947: aload #6
    //   949: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   952: goto -> 841
    //   955: ixor
    //   956: goto -> 793
    //   959: iand
    //   960: goto -> 586
    //   963: ldc_w 1661312605
    //   966: goto -> 174
    //   969: sipush #166
    //   972: goto -> 17
    //   975: pop
    //   976: goto -> 1220
    //   979: iadd
    //   980: goto -> 1172
    //   983: iadd
    //   984: goto -> 610
    //   987: ior
    //   988: goto -> 363
    //   991: ishr
    //   992: swap
    //   993: bipush #12
    //   995: goto -> 200
    //   998: ior
    //   999: goto -> 919
    //   1002: iand
    //   1003: goto -> 1122
    //   1006: ixor
    //   1007: goto -> 248
    //   1010: dup
    //   1011: swap
    //   1012: iadd
    //   1013: goto -> 39
    //   1016: iconst_1
    //   1017: goto -> 1373
    //   1020: pop
    //   1021: goto -> 449
    //   1024: ior
    //   1025: goto -> 1227
    //   1028: iadd
    //   1029: goto -> 913
    //   1032: goto -> 1377
    //   1035: ldc 61440
    //   1037: iand
    //   1038: goto -> 570
    //   1041: dup
    //   1042: goto -> 1276
    //   1045: ldc_w 1918152457
    //   1048: goto -> 404
    //   1051: i2c
    //   1052: goto -> 1412
    //   1055: ixor
    //   1056: goto -> 303
    //   1059: iconst_4
    //   1060: ishr
    //   1061: goto -> 534
    //   1064: ixor
    //   1065: goto -> 969
    //   1068: isub
    //   1069: goto -> 168
    //   1072: pop
    //   1073: goto -> 3
    //   1076: ldc_w 1382721471
    //   1079: goto -> 1152
    //   1082: aload_0
    //   1083: aload #7
    //   1085: aload #5
    //   1087: aload #6
    //   1089: ldc ke
    //   1091: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1094: goto -> 841
    //   1097: dup
    //   1098: goto -> 693
    //   1101: iand
    //   1102: goto -> 1168
    //   1105: iadd
    //   1106: goto -> 1016
    //   1109: ishr
    //   1110: swap
    //   1111: bipush #11
    //   1113: goto -> 178
    //   1116: ldc_w 65520
    //   1119: goto -> 25
    //   1122: swap
    //   1123: dup
    //   1124: invokevirtual length : ()I
    //   1127: swap
    //   1128: dup_x2
    //   1129: pop
    //   1130: goto -> 703
    //   1133: iadd
    //   1134: goto -> 1045
    //   1137: ishr
    //   1138: swap
    //   1139: bipush #12
    //   1141: goto -> 552
    //   1144: ixor
    //   1145: goto -> 1156
    //   1148: ior
    //   1149: goto -> 229
    //   1152: ixor
    //   1153: goto -> 680
    //   1156: ldc_w 875635597
    //   1159: goto -> 1068
    //   1162: ldc_w 1226465731
    //   1165: goto -> 1105
    //   1168: iadd
    //   1169: goto -> 1032
    //   1172: ldc_w 1504630464
    //   1175: goto -> 742
    //   1178: bipush #7
    //   1180: goto -> 217
    //   1183: pop2
    //   1184: invokevirtual toString : ()Ljava/lang/String;
    //   1187: iconst_0
    //   1188: ldc ke
    //   1190: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1193: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1196: astore #7
    //   1198: iload #4
    //   1200: goto -> 963
    //   1203: ldc_w -513921797
    //   1206: goto -> 1388
    //   1209: aload_0
    //   1210: aload #7
    //   1212: aload #6
    //   1214: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1217: goto -> 841
    //   1220: dup2
    //   1221: invokevirtual charAt : (I)C
    //   1224: goto -> 1281
    //   1227: bipush #98
    //   1229: goto -> 142
    //   1232: ldc_w 1182161050
    //   1235: goto -> 1006
    //   1238: ior
    //   1239: goto -> 835
    //   1242: ldc 65024
    //   1244: goto -> 959
    //   1247: swap
    //   1248: dup
    //   1249: invokevirtual length : ()I
    //   1252: swap
    //   1253: dup_x2
    //   1254: pop
    //   1255: goto -> 107
    //   1258: ixor
    //   1259: goto -> 349
    //   1262: ldc_w 1249882211
    //   1265: goto -> 923
    //   1268: iconst_2
    //   1269: goto -> 257
    //   1272: iconst_4
    //   1273: goto -> 1137
    //   1276: ldc 65504
    //   1278: goto -> 369
    //   1281: dup
    //   1282: goto -> 10
    //   1285: isub
    //   1286: goto -> 636
    //   1289: lookupswitch default -> 816, 914477729 -> 942, 1125919468 -> 886, 1367903523 -> 1082, 2089574662 -> 1209, 2135678626 -> 942
    //   1340: iadd
    //   1341: goto -> 123
    //   1344: ldc_w 1055014454
    //   1347: goto -> 1361
    //   1350: bipush #47
    //   1352: goto -> 1369
    //   1355: sipush #198
    //   1358: goto -> 377
    //   1361: iadd
    //   1362: goto -> 400
    //   1365: iadd
    //   1366: goto -> 1076
    //   1369: ixor
    //   1370: goto -> 1097
    //   1373: ior
    //   1374: goto -> 282
    //   1377: swap
    //   1378: dup
    //   1379: invokevirtual length : ()I
    //   1382: swap
    //   1383: dup_x2
    //   1384: pop
    //   1385: goto -> 628
    //   1388: ixor
    //   1389: goto -> 1247
    //   1392: ldc_w 717819109
    //   1395: goto -> 235
    //   1398: ixor
    //   1399: goto -> 903
    //   1402: isub
    //   1403: goto -> 239
    //   1406: if_icmpge -> 1183
    //   1409: goto -> 1072
    //   1412: dup
    //   1413: goto -> 288
    //   1416: ishl
    //   1417: goto -> 998
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1295
    //   3: dup2
    //   4: goto -> 1283
    //   7: dup
    //   8: goto -> 1131
    //   11: dup
    //   12: goto -> 1141
    //   15: ldc_w 732708156
    //   18: goto -> 897
    //   21: goto -> 587
    //   24: ior
    //   25: goto -> 474
    //   28: bipush #23
    //   30: goto -> 1339
    //   33: iconst_1
    //   34: goto -> 204
    //   37: ior
    //   38: goto -> 384
    //   41: sipush #209
    //   44: isub
    //   45: goto -> 507
    //   48: bipush #74
    //   50: goto -> 1242
    //   53: ldc_w 1850841998
    //   56: goto -> 108
    //   59: ldc_w 2082547867
    //   62: goto -> 1116
    //   65: goto -> 568
    //   68: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   71: goto -> 1018
    //   74: ldc 65534
    //   76: iand
    //   77: goto -> 418
    //   80: i2c
    //   81: goto -> 522
    //   84: dup2
    //   85: invokevirtual charAt : (I)C
    //   88: goto -> 11
    //   91: ldc_w 65535
    //   94: goto -> 212
    //   97: ldc_w 1434890699
    //   100: goto -> 564
    //   103: bipush #69
    //   105: goto -> 159
    //   108: iadd
    //   109: goto -> 1267
    //   112: ldc_w 15208448
    //   115: goto -> 360
    //   118: swap
    //   119: bipush #15
    //   121: ishl
    //   122: goto -> 24
    //   125: dup
    //   126: goto -> 1260
    //   129: iconst_0
    //   130: goto -> 1112
    //   133: nop
    //   134: nop
    //   135: nop
    //   136: nop
    //   137: nop
    //   138: athrow
    //   139: dup
    //   140: goto -> 1073
    //   143: dup
    //   144: goto -> 368
    //   147: sipush #169
    //   150: goto -> 443
    //   153: ldc_w 65535
    //   156: goto -> 1218
    //   159: isub
    //   160: goto -> 488
    //   163: ixor
    //   164: goto -> 15
    //   167: iconst_0
    //   168: goto -> 974
    //   171: ldc_w 1589064406
    //   174: goto -> 1104
    //   177: iadd
    //   178: goto -> 1147
    //   181: ldc_w 1745506443
    //   184: goto -> 1181
    //   187: dup
    //   188: goto -> 74
    //   191: iconst_5
    //   192: goto -> 693
    //   195: bipush #31
    //   197: goto -> 671
    //   200: iconst_3
    //   201: goto -> 1001
    //   204: ior
    //   205: goto -> 271
    //   208: iand
    //   209: goto -> 191
    //   212: iand
    //   213: goto -> 403
    //   216: ldc_w 321443694
    //   219: goto -> 811
    //   222: ior
    //   223: goto -> 48
    //   226: ishr
    //   227: swap
    //   228: bipush #16
    //   230: goto -> 1214
    //   233: ldc_w 825155537
    //   236: goto -> 399
    //   239: ldc_w 65535
    //   242: goto -> 451
    //   245: ldc_w 1285424928
    //   248: goto -> 718
    //   251: ldc_w 879531532
    //   254: goto -> 407
    //   257: ldc_w 1277157499
    //   260: goto -> 954
    //   263: pop
    //   264: goto -> 84
    //   267: ior
    //   268: goto -> 459
    //   271: ldc_w 68288669
    //   274: goto -> 638
    //   277: dup
    //   278: goto -> 91
    //   281: ior
    //   282: goto -> 1062
    //   285: ldc_w 1076101648
    //   288: goto -> 1014
    //   291: ishl
    //   292: goto -> 518
    //   295: sipush #182
    //   298: goto -> 634
    //   301: iand
    //   302: goto -> 439
    //   305: astore_0
    //   306: new java/lang/invoke/MutableCallSite
    //   309: dup
    //   310: aload_0
    //   311: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   314: areturn
    //   315: dup2_x2
    //   316: pop2
    //   317: dup2_x2
    //   318: dup2_x1
    //   319: pop2
    //   320: invokevirtual setCharAt : (IC)V
    //   323: goto -> 1081
    //   326: isub
    //   327: goto -> 97
    //   330: iadd
    //   331: goto -> 1312
    //   334: iconst_0
    //   335: goto -> 1319
    //   338: ishl
    //   339: goto -> 364
    //   342: ior
    //   343: goto -> 112
    //   346: bipush #10
    //   348: ishr
    //   349: goto -> 793
    //   352: iadd
    //   353: goto -> 1093
    //   356: i2c
    //   357: goto -> 722
    //   360: iand
    //   361: goto -> 568
    //   364: ior
    //   365: goto -> 28
    //   368: imul
    //   369: goto -> 542
    //   372: ixor
    //   373: goto -> 1298
    //   376: iadd
    //   377: goto -> 1440
    //   380: dup
    //   381: goto -> 1368
    //   384: dup
    //   385: goto -> 559
    //   388: dup2_x2
    //   389: pop2
    //   390: dup2_x2
    //   391: dup2_x1
    //   392: pop2
    //   393: invokevirtual setCharAt : (IC)V
    //   396: goto -> 463
    //   399: iadd
    //   400: goto -> 526
    //   403: iconst_0
    //   404: goto -> 226
    //   407: ixor
    //   408: goto -> 1289
    //   411: ishr
    //   412: swap
    //   413: bipush #16
    //   415: goto -> 338
    //   418: iconst_1
    //   419: ishr
    //   420: goto -> 118
    //   423: ishl
    //   424: goto -> 222
    //   427: iconst_1
    //   428: goto -> 467
    //   431: getstatic ke.vnx : [Ljava/lang/invoke/MethodHandle;
    //   434: iload #10
    //   436: goto -> 171
    //   439: iconst_0
    //   440: goto -> 411
    //   443: isub
    //   444: goto -> 295
    //   447: ior
    //   448: goto -> 334
    //   451: iand
    //   452: goto -> 579
    //   455: iadd
    //   456: goto -> 1357
    //   459: i2c
    //   460: goto -> 675
    //   463: pop
    //   464: goto -> 1202
    //   467: ishr
    //   468: swap
    //   469: bipush #15
    //   471: goto -> 1329
    //   474: bipush #95
    //   476: goto -> 655
    //   479: bipush #98
    //   481: goto -> 372
    //   484: dup
    //   485: goto -> 153
    //   488: bipush #110
    //   490: goto -> 1232
    //   493: ldc_w -1039282667
    //   496: goto -> 163
    //   499: isub
    //   500: goto -> 583
    //   503: iadd
    //   504: goto -> 147
    //   507: dup
    //   508: goto -> 830
    //   511: ishr
    //   512: swap
    //   513: bipush #7
    //   515: goto -> 423
    //   518: ior
    //   519: goto -> 887
    //   522: dup
    //   523: goto -> 315
    //   526: ldc_w 406234703
    //   529: goto -> 1389
    //   532: iand
    //   533: goto -> 427
    //   536: ldc_w 667204842
    //   539: goto -> 845
    //   542: iconst_0
    //   543: goto -> 342
    //   546: dup
    //   547: ifnonnull -> 1018
    //   550: goto -> 1385
    //   553: if_icmpge -> 853
    //   556: goto -> 815
    //   559: ldc 65504
    //   561: goto -> 208
    //   564: ixor
    //   565: goto -> 1120
    //   568: swap
    //   569: dup
    //   570: invokevirtual length : ()I
    //   573: swap
    //   574: dup_x2
    //   575: pop
    //   576: goto -> 987
    //   579: iconst_0
    //   580: goto -> 819
    //   583: dup
    //   584: goto -> 981
    //   587: aload_2
    //   588: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   591: goto -> 305
    //   594: swap
    //   595: dup
    //   596: invokevirtual length : ()I
    //   599: swap
    //   600: dup_x2
    //   601: pop
    //   602: goto -> 3
    //   605: ldc_w 2125805789
    //   608: goto -> 615
    //   611: ixor
    //   612: goto -> 251
    //   615: ixor
    //   616: goto -> 1175
    //   619: ldc 65024
    //   621: goto -> 659
    //   624: iand
    //   625: goto -> 200
    //   628: ldc_w 308456622
    //   631: goto -> 326
    //   634: isub
    //   635: goto -> 1323
    //   638: iand
    //   639: goto -> 455
    //   642: goto -> 1026
    //   645: ldc_w 1277157499
    //   648: goto -> 997
    //   651: ior
    //   652: goto -> 33
    //   655: ixor
    //   656: goto -> 484
    //   659: iand
    //   660: goto -> 1068
    //   663: iadd
    //   664: goto -> 479
    //   667: iand
    //   668: goto -> 1171
    //   671: iadd
    //   672: goto -> 103
    //   675: dup
    //   676: goto -> 388
    //   679: iadd
    //   680: goto -> 1153
    //   683: isub
    //   684: goto -> 605
    //   687: ldc_w 1285424928
    //   690: goto -> 376
    //   693: ishr
    //   694: swap
    //   695: bipush #11
    //   697: goto -> 1349
    //   700: iadd
    //   701: goto -> 1165
    //   704: ldc_w 321443694
    //   707: goto -> 1353
    //   710: ior
    //   711: goto -> 1126
    //   714: ixor
    //   715: goto -> 59
    //   718: iadd
    //   719: goto -> 908
    //   722: dup
    //   723: dup2_x2
    //   724: pop2
    //   725: dup2_x2
    //   726: dup2_x1
    //   727: pop2
    //   728: invokevirtual setCharAt : (IC)V
    //   731: goto -> 1308
    //   734: ldc_w 52499234
    //   737: goto -> 1279
    //   740: ior
    //   741: goto -> 1333
    //   744: dup2
    //   745: invokevirtual charAt : (I)C
    //   748: goto -> 41
    //   751: aaload
    //   752: goto -> 546
    //   755: pop2
    //   756: invokevirtual toString : ()Ljava/lang/String;
    //   759: astore #5
    //   761: aload_3
    //   762: iconst_2
    //   763: aaload
    //   764: checkcast java/lang/String
    //   767: new java/lang/StringBuilder
    //   770: dup
    //   771: dup2_x1
    //   772: pop2
    //   773: invokespecial <init> : (Ljava/lang/String;)V
    //   776: ldc_w -1846188919
    //   779: goto -> 125
    //   782: swap
    //   783: dup
    //   784: invokevirtual length : ()I
    //   787: swap
    //   788: dup_x2
    //   789: pop
    //   790: goto -> 826
    //   793: swap
    //   794: bipush #6
    //   796: ishl
    //   797: goto -> 37
    //   800: new java/lang/UnsupportedOperationException
    //   803: dup
    //   804: ldc_w 'Unsupported handle type!'
    //   807: invokespecial <init> : (Ljava/lang/String;)V
    //   810: athrow
    //   811: iadd
    //   812: goto -> 233
    //   815: pop
    //   816: goto -> 901
    //   819: ishr
    //   820: swap
    //   821: bipush #16
    //   823: goto -> 291
    //   826: dup2
    //   827: goto -> 553
    //   830: ldc 65534
    //   832: goto -> 532
    //   835: isub
    //   836: goto -> 882
    //   839: ldc_w -463151188
    //   842: goto -> 139
    //   845: iadd
    //   846: goto -> 1393
    //   849: iadd
    //   850: goto -> 216
    //   853: pop2
    //   854: invokevirtual toString : ()Ljava/lang/String;
    //   857: ldc ke
    //   859: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   862: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   865: invokevirtual returnType : ()Ljava/lang/Class;
    //   868: astore #7
    //   870: aload_0
    //   871: aload #6
    //   873: aload #5
    //   875: aload #7
    //   877: iload #4
    //   879: goto -> 628
    //   882: bipush #70
    //   884: goto -> 499
    //   887: dup
    //   888: goto -> 619
    //   891: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   894: goto -> 1018
    //   897: ixor
    //   898: goto -> 330
    //   901: dup2
    //   902: invokevirtual charAt : (I)C
    //   905: goto -> 187
    //   908: ldc_w 170559527
    //   911: goto -> 1373
    //   914: pop2
    //   915: invokevirtual toString : ()Ljava/lang/String;
    //   918: iconst_0
    //   919: ldc ke
    //   921: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   924: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   927: astore #6
    //   929: aload_3
    //   930: iconst_3
    //   931: aaload
    //   932: checkcast java/lang/String
    //   935: new java/lang/StringBuilder
    //   938: dup
    //   939: dup2_x1
    //   940: pop2
    //   941: invokespecial <init> : (Ljava/lang/String;)V
    //   944: ldc_w -1358317275
    //   947: goto -> 380
    //   950: isub
    //   951: goto -> 195
    //   954: isub
    //   955: goto -> 751
    //   958: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   961: goto -> 1018
    //   964: isub
    //   965: goto -> 536
    //   968: ldc_w 268632065
    //   971: goto -> 667
    //   974: ishr
    //   975: swap
    //   976: bipush #16
    //   978: goto -> 1364
    //   981: ldc_w 65535
    //   984: goto -> 301
    //   987: dup2
    //   988: goto -> 1159
    //   991: ldc_w 1589064406
    //   994: goto -> 849
    //   997: isub
    //   998: goto -> 1099
    //   1001: ishr
    //   1002: swap
    //   1003: bipush #13
    //   1005: goto -> 1085
    //   1008: ldc_w 607809428
    //   1011: goto -> 679
    //   1014: iand
    //   1015: goto -> 782
    //   1018: iload #11
    //   1020: ifeq -> 1250
    //   1023: goto -> 21
    //   1026: aload_3
    //   1027: iconst_0
    //   1028: aaload
    //   1029: checkcast java/lang/Integer
    //   1032: invokevirtual intValue : ()I
    //   1035: istore #4
    //   1037: aload_3
    //   1038: iconst_1
    //   1039: aaload
    //   1040: checkcast java/lang/String
    //   1043: new java/lang/StringBuilder
    //   1046: dup
    //   1047: dup2_x1
    //   1048: pop2
    //   1049: invokespecial <init> : (Ljava/lang/String;)V
    //   1052: ldc_w 973557551
    //   1055: goto -> 143
    //   1058: dup
    //   1059: goto -> 239
    //   1062: sipush #169
    //   1065: goto -> 700
    //   1068: bipush #9
    //   1070: goto -> 511
    //   1073: iand
    //   1074: goto -> 1360
    //   1077: ixor
    //   1078: goto -> 277
    //   1081: pop
    //   1082: goto -> 839
    //   1085: ishl
    //   1086: goto -> 710
    //   1089: iadd
    //   1090: goto -> 181
    //   1093: sipush #181
    //   1096: goto -> 950
    //   1099: swap
    //   1100: aastore
    //   1101: goto -> 587
    //   1104: iadd
    //   1105: goto -> 704
    //   1108: pop
    //   1109: goto -> 744
    //   1112: ior
    //   1113: goto -> 1208
    //   1116: isub
    //   1117: goto -> 257
    //   1120: ldc_w 1284154641
    //   1123: goto -> 683
    //   1126: bipush #25
    //   1128: goto -> 663
    //   1131: ldc_w 65528
    //   1134: goto -> 624
    //   1137: isub
    //   1138: goto -> 645
    //   1141: ldc 64512
    //   1143: iand
    //   1144: goto -> 346
    //   1147: ldc_w 406234703
    //   1150: goto -> 1089
    //   1153: ldc_w 20272992
    //   1156: goto -> 1198
    //   1159: if_icmpge -> 755
    //   1162: goto -> 263
    //   1165: sipush #200
    //   1168: goto -> 835
    //   1171: iadd
    //   1172: goto -> 65
    //   1175: ldc_w 904927635
    //   1178: goto -> 1315
    //   1181: isub
    //   1182: goto -> 245
    //   1185: ior
    //   1186: goto -> 968
    //   1189: bipush #63
    //   1191: goto -> 352
    //   1194: ior
    //   1195: goto -> 1058
    //   1198: ixor
    //   1199: goto -> 53
    //   1202: ldc_w -375262424
    //   1205: goto -> 493
    //   1208: ldc_w -1939467708
    //   1211: goto -> 1436
    //   1214: ishl
    //   1215: goto -> 267
    //   1218: iand
    //   1219: goto -> 167
    //   1222: ldc_w 1745506443
    //   1225: goto -> 1381
    //   1228: iadd
    //   1229: goto -> 129
    //   1232: isub
    //   1233: goto -> 80
    //   1236: ldc_w 879531532
    //   1239: goto -> 714
    //   1242: iadd
    //   1243: goto -> 1189
    //   1246: iadd
    //   1247: goto -> 356
    //   1250: dup
    //   1251: getstatic ke.vnx : [Ljava/lang/invoke/MethodHandle;
    //   1254: swap
    //   1255: iload #10
    //   1257: goto -> 991
    //   1260: ldc_w -1515783205
    //   1263: iand
    //   1264: goto -> 1228
    //   1267: ldc_w 565894639
    //   1270: goto -> 964
    //   1273: sipush #154
    //   1276: goto -> 1077
    //   1279: dup
    //   1280: goto -> 651
    //   1283: if_icmpge -> 914
    //   1286: goto -> 1108
    //   1289: ldc_w 2082547867
    //   1292: goto -> 1137
    //   1295: goto -> 1446
    //   1298: iconst_1
    //   1299: goto -> 1246
    //   1302: ldc_w 825155537
    //   1305: goto -> 177
    //   1308: pop
    //   1309: goto -> 734
    //   1312: goto -> 782
    //   1315: isub
    //   1316: goto -> 1008
    //   1319: ior
    //   1320: goto -> 285
    //   1323: sipush #217
    //   1326: goto -> 1377
    //   1329: ishl
    //   1330: goto -> 740
    //   1333: sipush #152
    //   1336: goto -> 503
    //   1339: isub
    //   1340: goto -> 1273
    //   1343: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1346: goto -> 1018
    //   1349: ishl
    //   1350: goto -> 1194
    //   1353: iadd
    //   1354: goto -> 1302
    //   1357: goto -> 594
    //   1360: iconst_1
    //   1361: goto -> 1185
    //   1364: ishl
    //   1365: goto -> 281
    //   1368: dup_x1
    //   1369: ixor
    //   1370: goto -> 447
    //   1373: ixor
    //   1374: goto -> 1236
    //   1377: isub
    //   1378: goto -> 7
    //   1381: isub
    //   1382: goto -> 687
    //   1385: pop
    //   1386: goto -> 642
    //   1389: iadd
    //   1390: goto -> 1222
    //   1393: lookupswitch default -> 800, 894248463 -> 1343, 1651563006 -> 958, 1689981741 -> 68, 1732490276 -> 891
    //   1436: iand
    //   1437: goto -> 594
    //   1440: ldc_w 170559527
    //   1443: goto -> 611
    //   1446: iconst_0
    //   1447: istore #11
    //   1449: aload_3
    //   1450: iconst_4
    //   1451: aaload
    //   1452: checkcast java/lang/Integer
    //   1455: invokevirtual intValue : ()I
    //   1458: istore #10
    //   1460: goto -> 431
  }
  
  public static native void guard();
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ke.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */