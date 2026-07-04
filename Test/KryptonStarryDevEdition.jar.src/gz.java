import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import net.minecraft.class_2248;
import net.minecraft.class_2818;
import net.minecraft.class_2874;

public class gz extends usf {
  public dc jv;
  
  public gr zv;
  
  public efi ue;
  
  public Map kfs;
  
  public Set tz;
  
  public ExecutorService hmv;
  
  public class_2874 esb;
  
  public static final MethodHandle[] qiy = new MethodHandle[(1682202297 * 58631119 | 0x68) & 0x88109CE8];
  
  public gz() {
    // Byte code:
    //   0: goto -> 696
    //   3: swap
    //   4: ldc 1481381720
    //   6: ldc -1209624601
    //   8: dup2
    //   9: ixor
    //   10: iushr
    //   11: iushr
    //   12: bipush #9
    //   14: ior
    //   15: ldc -749095873
    //   17: iand
    //   18: dup2
    //   19: if_icmpge -> 699
    //   22: pop
    //   23: dup2
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   29: dup
    //   30: ldc 61440
    //   32: iand
    //   33: bipush #12
    //   35: ishr
    //   36: swap
    //   37: iconst_4
    //   38: ishl
    //   39: ior
    //   40: sipush #191
    //   43: isub
    //   44: bipush #91
    //   46: iadd
    //   47: bipush #70
    //   49: ixor
    //   50: dup
    //   51: ldc 64512
    //   53: iand
    //   54: bipush #10
    //   56: ishr
    //   57: swap
    //   58: bipush #6
    //   60: ishl
    //   61: ior
    //   62: i2c
    //   63: dup
    //   64: dup2_x2
    //   65: pop2
    //   66: dup2_x2
    //   67: dup2_x1
    //   68: pop2
    //   69: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   74: pop
    //   75: ldc 845697189
    //   77: ldc -1099151805
    //   79: dup
    //   80: ior
    //   81: ior
    //   82: ldc -1099147546
    //   84: ixor
    //   85: iadd
    //   86: swap
    //   87: goto -> 3
    //   90: swap
    //   91: ldc -1763747802
    //   93: ldc -1697752623
    //   95: iadd
    //   96: ldc 833466847
    //   98: ixor
    //   99: dup2
    //   100: if_icmpge -> 289
    //   103: pop
    //   104: dup2
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   110: bipush #74
    //   112: iadd
    //   113: bipush #7
    //   115: iadd
    //   116: dup
    //   117: ldc 65472
    //   119: iand
    //   120: bipush #6
    //   122: ishr
    //   123: swap
    //   124: bipush #10
    //   126: ishl
    //   127: ior
    //   128: dup
    //   129: ldc 49152
    //   131: iand
    //   132: bipush #14
    //   134: ishr
    //   135: swap
    //   136: iconst_2
    //   137: ishl
    //   138: ior
    //   139: sipush #248
    //   142: iadd
    //   143: i2c
    //   144: dup
    //   145: dup2_x2
    //   146: pop2
    //   147: dup2_x2
    //   148: dup2_x1
    //   149: pop2
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   155: pop
    //   156: ldc -1161309468
    //   158: ldc -1070358997
    //   160: ishl
    //   161: ldc 1050091521
    //   163: ixor
    //   164: iadd
    //   165: swap
    //   166: goto -> 90
    //   169: pop2
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   175: iconst_0
    //   176: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   181: checkcast gr
    //   184: ldc -268867411
    //   186: ldc -1415390863
    //   188: ishl
    //   189: ldc -782630912
    //   191: ixor
    //   192: ldc '넊벊롊뷊볊ꠊ롊ꠊ묊멊뮊륊ꠊ릊벊믊뭊ꠊ빊믊뵊벊ꠊ룊벊믊볊볊먊롊멊벊ꠊ봊믊ꠊ봊먊륊ꠊ뢊묊믊룊뫊'
    //   194: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   199: checkcast java/lang/StringBuilder
    //   202: goto -> 3
    //   205: swap
    //   206: ldc 1319761512
    //   208: ldc 311293590
    //   210: ldc -1250367797
    //   212: iushr
    //   213: ixor
    //   214: bipush #7
    //   216: ior
    //   217: ldc -2146428913
    //   219: iand
    //   220: dup2
    //   221: if_icmpge -> 169
    //   224: pop
    //   225: dup2
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   231: sipush #224
    //   234: ixor
    //   235: dup
    //   236: ldc 49152
    //   238: iand
    //   239: bipush #14
    //   241: ishr
    //   242: swap
    //   243: iconst_2
    //   244: ishl
    //   245: ior
    //   246: bipush #114
    //   248: iadd
    //   249: dup
    //   250: ldc 65504
    //   252: iand
    //   253: iconst_5
    //   254: ishr
    //   255: swap
    //   256: bipush #11
    //   258: ishl
    //   259: ior
    //   260: bipush #97
    //   262: iadd
    //   263: i2c
    //   264: dup
    //   265: dup2_x2
    //   266: pop2
    //   267: dup2_x2
    //   268: dup2_x1
    //   269: pop2
    //   270: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   275: pop
    //   276: ldc -614111462
    //   278: ldc -1442523273
    //   280: imul
    //   281: ldc 102875927
    //   283: ixor
    //   284: iadd
    //   285: swap
    //   286: goto -> 205
    //   289: pop2
    //   290: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   295: iconst_m1
    //   296: <illegal opcode> JNT : ()Lyb;
    //   301: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   304: aload_0
    //   305: ldc -958683913
    //   307: ldc -327938453
    //   309: swap
    //   310: iand
    //   311: iconst_0
    //   312: ior
    //   313: ldc 596488348
    //   315: iand
    //   316: ldc '̐Ѩ҈шА'
    //   318: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   323: checkcast java/lang/StringBuilder
    //   326: goto -> 378
    //   329: aload_0
    //   330: ldc 1255437999
    //   332: ldc -650545945
    //   334: ishl
    //   335: ldc 1782273920
    //   337: ixor
    //   338: ldc '⒁鲁邁ꂁ肁검㢁悁沁'
    //   340: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   345: checkcast java/lang/StringBuilder
    //   348: goto -> 740
    //   351: pop2
    //   352: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   357: ldc -1240716095
    //   359: ldc -1267499527
    //   361: ior
    //   362: ldc -1233158663
    //   364: ixor
    //   365: ldc ''
    //   367: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   372: checkcast java/lang/StringBuilder
    //   375: goto -> 90
    //   378: swap
    //   379: ldc -482063663
    //   381: dup
    //   382: dup
    //   383: isub
    //   384: ixor
    //   385: ldc -482063660
    //   387: ixor
    //   388: dup2
    //   389: if_icmpge -> 645
    //   392: pop
    //   393: dup2
    //   394: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   399: dup
    //   400: ldc 65504
    //   402: iand
    //   403: iconst_5
    //   404: ishr
    //   405: swap
    //   406: bipush #11
    //   408: ishl
    //   409: ior
    //   410: dup
    //   411: ldc 49152
    //   413: iand
    //   414: bipush #14
    //   416: ishr
    //   417: swap
    //   418: iconst_2
    //   419: ishl
    //   420: ior
    //   421: dup
    //   422: ldc 65535
    //   424: iand
    //   425: iconst_0
    //   426: ishr
    //   427: swap
    //   428: bipush #16
    //   430: ishl
    //   431: ior
    //   432: sipush #158
    //   435: isub
    //   436: bipush #125
    //   438: iadd
    //   439: i2c
    //   440: dup
    //   441: dup2_x2
    //   442: pop2
    //   443: dup2_x2
    //   444: dup2_x1
    //   445: pop2
    //   446: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   451: pop
    //   452: ldc -1126352642
    //   454: ldc -1880957860
    //   456: ishr
    //   457: bipush #-6
    //   459: ixor
    //   460: iadd
    //   461: swap
    //   462: goto -> 378
    //   465: pop2
    //   466: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   471: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   476: checkcast efi
    //   479: putfield ue : Lefi;
    //   482: aload_0
    //   483: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   488: checkcast java/util/concurrent/ConcurrentHashMap
    //   491: putfield kfs : Ljava/util/Map;
    //   494: aload_0
    //   495: <illegal opcode> JNT : ()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
    //   500: putfield tz : Ljava/util/Set;
    //   503: aload_0
    //   504: iconst_3
    //   505: anewarray qee
    //   508: dup
    //   509: iconst_0
    //   510: aload_0
    //   511: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   516: aastore
    //   517: dup
    //   518: iconst_1
    //   519: aload_0
    //   520: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   525: aastore
    //   526: dup
    //   527: iconst_2
    //   528: aload_0
    //   529: <illegal opcode> JNT : (Ljava/lang/Object;)Lefi;
    //   534: aastore
    //   535: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   540: aload_0
    //   541: <illegal opcode> JNT : (Ljava/lang/Object;)Lefi;
    //   546: aload_0
    //   547: <illegal opcode> run : (Lgz;)Ljava/lang/Runnable;
    //   552: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   557: pop
    //   558: return
    //   559: swap
    //   560: ldc_w -1585824238
    //   563: ldc_w 1440711166
    //   566: imul
    //   567: bipush #6
    //   569: ior
    //   570: ldc_w 50397223
    //   573: iand
    //   574: dup2
    //   575: if_icmpge -> 465
    //   578: pop
    //   579: dup2
    //   580: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   585: bipush #35
    //   587: isub
    //   588: dup
    //   589: ldc 49152
    //   591: iand
    //   592: bipush #14
    //   594: ishr
    //   595: swap
    //   596: iconst_2
    //   597: ishl
    //   598: ior
    //   599: bipush #30
    //   601: iadd
    //   602: dup
    //   603: ldc 65504
    //   605: iand
    //   606: iconst_5
    //   607: ishr
    //   608: swap
    //   609: bipush #11
    //   611: ishl
    //   612: ior
    //   613: bipush #32
    //   615: isub
    //   616: i2c
    //   617: dup
    //   618: dup2_x2
    //   619: pop2
    //   620: dup2_x2
    //   621: dup2_x1
    //   622: pop2
    //   623: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   628: pop
    //   629: ldc_w 2008577028
    //   632: dup
    //   633: ishr
    //   634: iconst_1
    //   635: ior
    //   636: ldc_w -268414811
    //   639: iand
    //   640: iadd
    //   641: swap
    //   642: goto -> 559
    //   645: pop2
    //   646: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   651: dconst_1
    //   652: ldc2_w 255.0
    //   655: ldc2_w 125.0
    //   658: dconst_1
    //   659: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   664: checkcast dc
    //   667: putfield jv : Ldc;
    //   670: aload_0
    //   671: ldc_w 2104364367
    //   674: ldc_w 568299498
    //   677: ishr
    //   678: ldc_w 2055043
    //   681: ixor
    //   682: ldc_w '罣肋뼃뼓胣肋肓'
    //   685: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   690: checkcast java/lang/StringBuilder
    //   693: goto -> 205
    //   696: goto -> 329
    //   699: pop2
    //   700: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   705: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   710: putfield zv : Lgr;
    //   713: aload_0
    //   714: ldc_w -2138513413
    //   717: ldc_w 10237399
    //   720: ishr
    //   721: iconst_0
    //   722: ior
    //   723: bipush #26
    //   725: iand
    //   726: ldc_w '茫葻蒓萳葳蒳'
    //   729: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   734: checkcast java/lang/StringBuilder
    //   737: goto -> 559
    //   740: swap
    //   741: ldc_w -813105746
    //   744: ldc_w -1930766153
    //   747: dup2
    //   748: imul
    //   749: isub
    //   750: ishr
    //   751: bipush #9
    //   753: ior
    //   754: sipush #137
    //   757: iand
    //   758: dup2
    //   759: if_icmpge -> 351
    //   762: pop
    //   763: dup2
    //   764: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   769: dup
    //   770: ldc_w 65408
    //   773: iand
    //   774: bipush #7
    //   776: ishr
    //   777: swap
    //   778: bipush #9
    //   780: ishl
    //   781: ior
    //   782: bipush #89
    //   784: ixor
    //   785: dup
    //   786: ldc_w 32768
    //   789: iand
    //   790: bipush #15
    //   792: ishr
    //   793: swap
    //   794: iconst_1
    //   795: ishl
    //   796: ior
    //   797: dup
    //   798: ldc_w 65532
    //   801: iand
    //   802: iconst_2
    //   803: ishr
    //   804: swap
    //   805: bipush #14
    //   807: ishl
    //   808: ior
    //   809: dup
    //   810: ldc_w 65532
    //   813: iand
    //   814: iconst_2
    //   815: ishr
    //   816: swap
    //   817: bipush #14
    //   819: ishl
    //   820: ior
    //   821: i2c
    //   822: dup
    //   823: dup2_x2
    //   824: pop2
    //   825: dup2_x2
    //   826: dup2_x1
    //   827: pop2
    //   828: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   833: pop
    //   834: ldc_w -152245793
    //   837: ldc_w -1351770757
    //   840: ldc_w -1293544921
    //   843: ishl
    //   844: isub
    //   845: iconst_0
    //   846: ior
    //   847: ldc_w 698466721
    //   850: iand
    //   851: iadd
    //   852: swap
    //   853: goto -> 740
  }
  
  public void mg() {
    // Byte code:
    //   0: goto -> 304
    //   3: ldc_w -1268215313
    //   6: ldc_w 318535088
    //   9: ior
    //   10: ldc_w 916061303
    //   13: ixor
    //   14: istore_3
    //   15: goto -> 33
    //   18: ldc_w 1737778736
    //   21: ldc_w -1048185655
    //   24: iushr
    //   25: ldc_w 1326254232
    //   28: ixor
    //   29: istore_3
    //   30: goto -> 207
    //   33: iload_3
    //   34: ldc_w 1331352385
    //   37: isub
    //   38: ldc_w 279904412
    //   41: isub
    //   42: ldc_w 179709816
    //   45: ixor
    //   46: ldc_w 854600952
    //   49: ixor
    //   50: ldc_w 698412026
    //   53: isub
    //   54: ldc_w 570431251
    //   57: isub
    //   58: lookupswitch default -> 206, -864273634 -> 170, -180502013 -> 206
    //   84: aload_0
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   90: aload_0
    //   91: <illegal opcode> JNT : ()Ljava/util/concurrent/ExecutorService;
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/concurrent/ExecutorService;)V
    //   101: aload_0
    //   102: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   112: aload_0
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   118: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   123: aload_0
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   129: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   134: ifnull -> 289
    //   137: aload_0
    //   138: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   143: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   148: ifnonnull -> 3
    //   151: goto -> 289
    //   154: return
    //   155: ldc_w 620814282
    //   158: ldc_w 651791042
    //   161: iadd
    //   162: ldc_w 1440172301
    //   165: ixor
    //   166: istore_3
    //   167: goto -> 207
    //   170: aload_0
    //   171: aload_0
    //   172: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   177: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   182: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2874;
    //   187: <illegal opcode> JNT : (Ljava/lang/Object;Lnet/minecraft/class_2874;)V
    //   192: <illegal opcode> JNT : ()Ljava/util/List;
    //   197: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   202: astore_1
    //   203: goto -> 18
    //   206: return
    //   207: iload_3
    //   208: ldc_w 629190683
    //   211: isub
    //   212: ldc_w 1931086874
    //   215: iadd
    //   216: ldc_w 203287943
    //   219: ixor
    //   220: ldc_w 477049139
    //   223: iadd
    //   224: ldc_w 1526157769
    //   227: iadd
    //   228: ldc_w 1557089445
    //   231: iadd
    //   232: lookupswitch default -> 260, 1005674920 -> 154, 1694221006 -> 260
    //   260: aload_1
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   266: ifeq -> 155
    //   269: aload_1
    //   270: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   275: checkcast net/minecraft/class_2818
    //   278: astore_2
    //   279: aload_0
    //   280: aload_2
    //   281: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   286: goto -> 18
    //   289: ldc_w 1514484917
    //   292: ldc_w -1195260935
    //   295: iand
    //   296: ldc_w -1058823460
    //   299: ixor
    //   300: istore_3
    //   301: goto -> 33
    //   304: ldc_w 1969791938
    //   307: istore_3
    //   308: goto -> 84
  }
  
  public void q() {
    // Byte code:
    //   0: goto -> 63
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   25: aload_0
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   31: ifnull -> 66
    //   34: aload_0
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   45: ifne -> 66
    //   48: aload_0
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   59: pop
    //   60: goto -> 66
    //   63: goto -> 3
    //   66: aload_0
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   72: return
  }
  
  @bd
  public void fu(mk parammk) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 42
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2874;
    //   22: astore_2
    //   23: aload_0
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2874;
    //   29: aload_2
    //   30: if_acmpeq -> 57
    //   33: aload_0
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   39: goto -> 57
    //   42: aload_0
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   53: ifnonnull -> 6
    //   56: return
    //   57: aload_0
    //   58: aload_2
    //   59: <illegal opcode> JNT : (Ljava/lang/Object;Lnet/minecraft/class_2874;)V
    //   64: return
  }
  
  @bd
  public void lg(rz paramrz) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_1
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   17: aload_1
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   28: <illegal opcode> JNT : (II)Ljava/lang/Object;
    //   33: checkcast net/minecraft/class_1923
    //   36: astore_2
    //   37: aload_0
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   48: aload_2
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   54: aload_2
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;II)Lnet/minecraft/class_2818;
    //   65: astore_3
    //   66: aload_0
    //   67: aload_3
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   73: return
  }
  
  @bd
  public void sdw(sgr paramsgr) {
    // Byte code:
    //   0: goto -> 245
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lefi;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   14: astore_2
    //   15: aload_2
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   21: ifeq -> 29
    //   24: return
    //   25: iconst_0
    //   26: goto -> 197
    //   29: aload_1
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   40: istore_3
    //   41: aload_1
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   52: istore #4
    //   54: aload_1
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2338;
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   65: istore #5
    //   67: aload_1
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   78: astore #6
    //   80: aload_1
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   91: astore #7
    //   93: aload_2
    //   94: aload #7
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   101: ifeq -> 25
    //   104: aload_2
    //   105: aload #6
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   112: ifne -> 25
    //   115: iconst_1
    //   116: goto -> 197
    //   119: iconst_0
    //   120: goto -> 230
    //   123: ldc_w -422824844
    //   126: ldc_w -1828037913
    //   129: ldc_w 1296803035
    //   132: ior
    //   133: ior
    //   134: ldc_w -935520995
    //   137: ixor
    //   138: istore #10
    //   140: goto -> 143
    //   143: iload #10
    //   145: ldc_w 1317870888
    //   148: ixor
    //   149: ldc_w 172523605
    //   152: ixor
    //   153: ldc_w 475481036
    //   156: ixor
    //   157: ldc_w 1689104138
    //   160: ixor
    //   161: ldc_w 1153802463
    //   164: iadd
    //   165: ldc_w 1243958834
    //   168: ixor
    //   169: lookupswitch default -> 273, -446133005 -> 196, 448165130 -> 273
    //   196: return
    //   197: istore #8
    //   199: iload #8
    //   201: ifne -> 119
    //   204: aload_2
    //   205: aload #7
    //   207: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   212: ifne -> 119
    //   215: aload_2
    //   216: aload #6
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   223: ifeq -> 119
    //   226: iconst_1
    //   227: goto -> 230
    //   230: istore #9
    //   232: iload #8
    //   234: ifne -> 123
    //   237: iload #9
    //   239: ifeq -> 253
    //   242: goto -> 123
    //   245: ldc_w -296381482
    //   248: istore #10
    //   250: goto -> 3
    //   253: ldc_w 368237431
    //   256: ldc_w -2019341635
    //   259: isub
    //   260: ldc_w 1454788689
    //   263: ior
    //   264: ldc_w 1471642201
    //   267: iand
    //   268: istore #10
    //   270: goto -> 143
    //   273: aload_0
    //   274: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   279: aload_0
    //   280: iload_3
    //   281: iload #4
    //   283: iload #5
    //   285: iload #8
    //   287: aload #7
    //   289: <illegal opcode> run : (Lgz;IIIZLnet/minecraft/class_2248;)Ljava/lang/Runnable;
    //   294: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    //   299: pop
    //   300: goto -> 253
  }
  
  @bd
  public void jw(wy paramwy) {
    // Byte code:
    //   0: goto -> 11
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   10: return
    //   11: goto -> 3
  }
  
  public void rbu(class_2818 paramclass_2818) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/ExecutorService;
    //   12: aload_0
    //   13: aload_1
    //   14: <illegal opcode> run : (Lgz;Lnet/minecraft/class_2818;)Ljava/lang/Runnable;
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/concurrent/Future;
    //   24: pop
    //   25: return
  }
  
  public void wcq(int paramInt1, int paramInt2) {
    // Byte code:
    //   0: goto -> 140
    //   3: iload_1
    //   4: iload_2
    //   5: <illegal opcode> JNT : (II)Ljava/lang/Object;
    //   10: checkcast net/minecraft/class_1923
    //   13: astore_3
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   20: aload_3
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   26: ifne -> 223
    //   29: return
    //   30: ldc_w 1718768429
    //   33: ldc_w 1790787873
    //   36: isub
    //   37: ldc_w 396378347
    //   40: ior
    //   41: ldc_w 938399211
    //   44: iand
    //   45: istore #7
    //   47: goto -> 148
    //   50: aload #4
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   57: ifeq -> 30
    //   60: aload #4
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   67: checkcast java/util/Map$Entry
    //   70: astore #5
    //   72: aload #5
    //   74: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   79: checkcast net/minecraft/class_2338
    //   82: astore #6
    //   84: aload #6
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   91: iconst_4
    //   92: ishr
    //   93: iload_1
    //   94: if_icmpne -> 137
    //   97: aload #6
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   104: iconst_4
    //   105: ishr
    //   106: iload_2
    //   107: if_icmpne -> 137
    //   110: aload_0
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   116: aload #6
    //   118: aload #5
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   125: checkcast net/minecraft/class_2248
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   133: pop
    //   134: goto -> 137
    //   137: goto -> 201
    //   140: ldc_w -2047022389
    //   143: istore #7
    //   145: goto -> 3
    //   148: iload #7
    //   150: ldc_w 1743039583
    //   153: iadd
    //   154: ldc_w 1704518928
    //   157: isub
    //   158: ldc_w 1572513382
    //   161: isub
    //   162: ldc_w 470615837
    //   165: ixor
    //   166: ldc_w 1139133128
    //   169: iadd
    //   170: ldc_w 881003058
    //   173: isub
    //   174: lookupswitch default -> 200, -811911329 -> 200, 1432062328 -> 50
    //   200: return
    //   201: ldc_w -1388447917
    //   204: ldc_w -1424855134
    //   207: dup
    //   208: iushr
    //   209: imul
    //   210: ldc_w -1591431418
    //   213: ior
    //   214: ldc_w -1251688681
    //   217: iand
    //   218: istore #7
    //   220: goto -> 148
    //   223: aload_0
    //   224: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   229: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   239: astore #4
    //   241: goto -> 201
  }
  
  public pw ydu(class_2248 paramclass_2248, int paramInt) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lefi;
    //   12: aload_1
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lpw;
    //   18: astore_3
    //   19: aload_3
    //   20: ifnull -> 51
    //   23: aload_3
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   29: aload_3
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   35: aload_3
    //   36: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   41: iload_2
    //   42: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   47: checkcast pw
    //   50: areturn
    //   51: <illegal opcode> JNT : ()Lnet/minecraft/class_7922;
    //   56: aload_1
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2960;
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   67: istore #4
    //   69: iload #4
    //   71: i2l
    //   72: <illegal opcode> JNT : (J)Ljava/lang/Object;
    //   77: checkcast java/util/Random
    //   80: astore #5
    //   82: bipush #100
    //   84: aload #5
    //   86: sipush #156
    //   89: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   94: iadd
    //   95: istore #6
    //   97: bipush #100
    //   99: aload #5
    //   101: sipush #156
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   109: iadd
    //   110: istore #7
    //   112: bipush #100
    //   114: aload #5
    //   116: sipush #156
    //   119: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   124: iadd
    //   125: istore #8
    //   127: iload #6
    //   129: iload #7
    //   131: iload #8
    //   133: iload_2
    //   134: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   139: checkcast pw
    //   142: areturn
  }
  
  public void vpn(wy paramwy) {
    // Byte code:
    //   0: goto -> 615
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   14: ifnull -> 134
    //   17: aload_0
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   28: ifnull -> 134
    //   31: aload_0
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   42: ifeq -> 364
    //   45: goto -> 134
    //   48: aload #7
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   55: ifeq -> 595
    //   58: aload #7
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   65: checkcast java/util/Map$Entry
    //   68: astore #8
    //   70: aload #8
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   77: checkcast net/minecraft/class_2338
    //   80: astore #9
    //   82: aload #9
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   89: iconst_4
    //   90: ishr
    //   91: istore #10
    //   93: aload #9
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   100: iconst_4
    //   101: ishr
    //   102: istore #11
    //   104: iload #10
    //   106: iload_3
    //   107: isub
    //   108: <illegal opcode> JNT : (I)I
    //   113: iload_2
    //   114: if_icmpgt -> 384
    //   117: iload #11
    //   119: iload #4
    //   121: isub
    //   122: <illegal opcode> JNT : (I)I
    //   127: iload_2
    //   128: if_icmple -> 400
    //   131: goto -> 384
    //   134: ldc_w -270099302
    //   137: ldc_w 1906934110
    //   140: ior
    //   141: ldc_w 671117681
    //   144: ior
    //   145: ldc_w -1145112203
    //   148: iand
    //   149: istore #14
    //   151: goto -> 311
    //   154: return
    //   155: iload #14
    //   157: ldc_w 2038557413
    //   160: isub
    //   161: ldc_w 1042220476
    //   164: isub
    //   165: ldc_w 368348746
    //   168: isub
    //   169: ldc_w 2065674085
    //   172: ixor
    //   173: ldc_w 1262503281
    //   176: isub
    //   177: ldc_w 1597324024
    //   180: iadd
    //   181: lookupswitch default -> 48, -2128911080 -> 626, 1519625394 -> 48
    //   208: aload_0
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   214: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_315;
    //   219: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   224: istore_2
    //   225: aload_0
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   231: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   236: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   241: iconst_4
    //   242: ishr
    //   243: istore_3
    //   244: aload_0
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   255: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   260: iconst_4
    //   261: ishr
    //   262: istore #4
    //   264: aload_0
    //   265: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   270: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   275: istore #5
    //   277: aload_0
    //   278: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   283: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   288: istore #6
    //   290: aload_0
    //   291: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   296: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   301: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   306: astore #7
    //   308: goto -> 384
    //   311: iload #14
    //   313: ldc_w 362549411
    //   316: iadd
    //   317: ldc_w 1862208956
    //   320: iadd
    //   321: ldc_w 568238192
    //   324: isub
    //   325: ldc_w 1463763566
    //   328: ixor
    //   329: ldc_w 487501661
    //   332: ixor
    //   333: ldc_w 1723153322
    //   336: ixor
    //   337: lookupswitch default -> 208, 854565373 -> 154, 1537005136 -> 208
    //   364: ldc_w -1749505417
    //   367: ldc_w -882064449
    //   370: ior
    //   371: ldc_w 67338248
    //   374: ior
    //   375: ldc_w 341545690
    //   378: iand
    //   379: istore #14
    //   381: goto -> 311
    //   384: ldc_w 567852925
    //   387: ldc_w 643796140
    //   390: iushr
    //   391: ldc_w 185885362
    //   394: ixor
    //   395: istore #14
    //   397: goto -> 155
    //   400: aload #8
    //   402: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   407: checkcast net/minecraft/class_2248
    //   410: astore #12
    //   412: aload_0
    //   413: aload #12
    //   415: iload #5
    //   417: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Lpw;
    //   422: astore #13
    //   424: aload_1
    //   425: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   430: aload #9
    //   432: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   437: i2d
    //   438: aload #9
    //   440: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   445: i2d
    //   446: aload #9
    //   448: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   453: i2d
    //   454: aload #9
    //   456: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   461: iconst_1
    //   462: iadd
    //   463: i2d
    //   464: aload #9
    //   466: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   471: iconst_1
    //   472: iadd
    //   473: i2d
    //   474: aload #9
    //   476: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   481: iconst_1
    //   482: iadd
    //   483: i2d
    //   484: aload #13
    //   486: aload #13
    //   488: <illegal opcode> JNT : ()Ltt;
    //   493: iconst_0
    //   494: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   499: iload #6
    //   501: ifeq -> 623
    //   504: aload_1
    //   505: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   510: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   515: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   520: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   525: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   530: <illegal opcode> JNT : ()Lnet/minecraft/class_243;
    //   535: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   540: aload #9
    //   542: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   547: i2d
    //   548: ldc2_w 0.5
    //   551: dadd
    //   552: aload #9
    //   554: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   559: i2d
    //   560: ldc2_w 0.5
    //   563: dadd
    //   564: aload #9
    //   566: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   571: i2d
    //   572: ldc2_w 0.5
    //   575: dadd
    //   576: aload_0
    //   577: aload #12
    //   579: sipush #255
    //   582: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Lpw;
    //   587: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;)V
    //   592: goto -> 623
    //   595: ldc_w -811316488
    //   598: ldc_w -1271797842
    //   601: iand
    //   602: ldc_w 1674526167
    //   605: ior
    //   606: ldc_w -204521505
    //   609: iand
    //   610: istore #14
    //   612: goto -> 155
    //   615: ldc_w -1362623201
    //   618: istore #14
    //   620: goto -> 3
    //   623: goto -> 384
    //   626: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 925
    //   3: dup
    //   4: ldc 65504
    //   6: iand
    //   7: iconst_5
    //   8: ishr
    //   9: swap
    //   10: bipush #11
    //   12: ishl
    //   13: ior
    //   14: goto -> 801
    //   17: iadd
    //   18: goto -> 80
    //   21: iadd
    //   22: goto -> 182
    //   25: if_icmpge -> 504
    //   28: goto -> 857
    //   31: ishl
    //   32: ior
    //   33: goto -> 432
    //   36: dup
    //   37: ldc 65504
    //   39: goto -> 1138
    //   42: iadd
    //   43: goto -> 707
    //   46: sipush #231
    //   49: iadd
    //   50: goto -> 1287
    //   53: pop
    //   54: goto -> 464
    //   57: swap
    //   58: dup
    //   59: invokevirtual length : ()I
    //   62: swap
    //   63: dup_x2
    //   64: pop
    //   65: goto -> 543
    //   68: dup
    //   69: dup2_x2
    //   70: pop2
    //   71: dup2_x2
    //   72: dup2_x1
    //   73: pop2
    //   74: invokevirtual setCharAt : (IC)V
    //   77: goto -> 1283
    //   80: goto -> 443
    //   83: ldc_w -1415128189
    //   86: goto -> 407
    //   89: isub
    //   90: goto -> 402
    //   93: dup2
    //   94: if_icmpge -> 1298
    //   97: goto -> 327
    //   100: iadd
    //   101: goto -> 335
    //   104: ixor
    //   105: goto -> 288
    //   108: dup
    //   109: ldc_w 32768
    //   112: iand
    //   113: bipush #15
    //   115: ishr
    //   116: swap
    //   117: iconst_1
    //   118: ishl
    //   119: ior
    //   120: goto -> 1171
    //   123: swap
    //   124: dup
    //   125: invokevirtual length : ()I
    //   128: swap
    //   129: dup_x2
    //   130: pop
    //   131: goto -> 1193
    //   134: ishl
    //   135: goto -> 1229
    //   138: ldc_w 2102802289
    //   141: goto -> 1067
    //   144: dup
    //   145: ldc_w -1765354826
    //   148: ishl
    //   149: iadd
    //   150: goto -> 361
    //   153: i2c
    //   154: goto -> 68
    //   157: swap
    //   158: aastore
    //   159: goto -> 389
    //   162: ixor
    //   163: goto -> 157
    //   166: sipush #194
    //   169: goto -> 1351
    //   172: iadd
    //   173: goto -> 551
    //   176: ldc_w 1690628188
    //   179: goto -> 331
    //   182: goto -> 57
    //   185: bipush #112
    //   187: iadd
    //   188: goto -> 999
    //   191: ldc_w 821223468
    //   194: goto -> 197
    //   197: ixor
    //   198: goto -> 481
    //   201: iadd
    //   202: goto -> 1186
    //   205: ldc_w 1594546266
    //   208: goto -> 162
    //   211: ldc_w 62931836
    //   214: goto -> 539
    //   217: sipush #218
    //   220: iadd
    //   221: goto -> 1324
    //   224: iand
    //   225: iconst_4
    //   226: goto -> 265
    //   229: ldc_w 1323856863
    //   232: iadd
    //   233: goto -> 738
    //   236: bipush #39
    //   238: iadd
    //   239: goto -> 309
    //   242: bipush #15
    //   244: goto -> 1014
    //   247: ixor
    //   248: goto -> 791
    //   251: ixor
    //   252: goto -> 498
    //   255: ldc_w 1442906625
    //   258: goto -> 1294
    //   261: dup
    //   262: goto -> 876
    //   265: ishr
    //   266: swap
    //   267: bipush #12
    //   269: goto -> 31
    //   272: ldc_w 1832976353
    //   275: goto -> 626
    //   278: ldc_w 492399118
    //   281: goto -> 1254
    //   284: isub
    //   285: goto -> 176
    //   288: ldc_w 1717830822
    //   291: goto -> 251
    //   294: swap
    //   295: bipush #12
    //   297: ishl
    //   298: goto -> 906
    //   301: iand
    //   302: goto -> 871
    //   305: pop
    //   306: goto -> 630
    //   309: sipush #172
    //   312: ixor
    //   313: goto -> 46
    //   316: dup2_x2
    //   317: pop2
    //   318: dup2_x2
    //   319: dup2_x1
    //   320: pop2
    //   321: invokevirtual setCharAt : (IC)V
    //   324: goto -> 53
    //   327: pop
    //   328: goto -> 774
    //   331: iadd
    //   332: goto -> 674
    //   335: ldc_w 584123565
    //   338: goto -> 104
    //   341: i2c
    //   342: goto -> 1098
    //   345: bipush #63
    //   347: ixor
    //   348: goto -> 185
    //   351: iadd
    //   352: goto -> 261
    //   355: ldc_w 1479619322
    //   358: goto -> 172
    //   361: iconst_1
    //   362: ior
    //   363: goto -> 755
    //   366: sipush #247
    //   369: iadd
    //   370: goto -> 1205
    //   373: ldc_w 559629566
    //   376: goto -> 42
    //   379: dup
    //   380: ldc 61440
    //   382: goto -> 768
    //   385: isub
    //   386: goto -> 724
    //   389: aload_2
    //   390: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   393: goto -> 1151
    //   396: ldc_w 2102802289
    //   399: goto -> 1147
    //   402: bipush #125
    //   404: goto -> 945
    //   407: ldc_w 1905888780
    //   410: imul
    //   411: goto -> 454
    //   414: dup
    //   415: goto -> 1165
    //   418: sipush #141
    //   421: goto -> 730
    //   424: iand
    //   425: goto -> 1277
    //   428: ixor
    //   429: goto -> 935
    //   432: dup
    //   433: ldc_w 65534
    //   436: goto -> 1052
    //   439: ixor
    //   440: goto -> 1345
    //   443: swap
    //   444: dup
    //   445: invokevirtual length : ()I
    //   448: swap
    //   449: dup_x2
    //   450: pop
    //   451: goto -> 93
    //   454: ishr
    //   455: goto -> 211
    //   458: ldc_w 1594546266
    //   461: goto -> 823
    //   464: ldc_w 543081945
    //   467: goto -> 785
    //   470: aload_0
    //   471: aload #7
    //   473: aload #6
    //   475: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   478: goto -> 616
    //   481: ldc_w 559629566
    //   484: goto -> 100
    //   487: ishr
    //   488: swap
    //   489: bipush #6
    //   491: goto -> 1233
    //   494: aaload
    //   495: goto -> 928
    //   498: ldc_w 492399118
    //   501: goto -> 670
    //   504: pop2
    //   505: invokevirtual toString : ()Ljava/lang/String;
    //   508: ldc gz
    //   510: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   513: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   516: astore #6
    //   518: aload_3
    //   519: iconst_3
    //   520: aaload
    //   521: checkcast java/lang/String
    //   524: new java/lang/StringBuilder
    //   527: dup
    //   528: dup2_x1
    //   529: pop2
    //   530: invokespecial <init> : (Ljava/lang/String;)V
    //   533: ldc_w 919162399
    //   536: goto -> 641
    //   539: ixor
    //   540: goto -> 123
    //   543: dup2
    //   544: goto -> 949
    //   547: isub
    //   548: goto -> 1318
    //   551: ldc_w 1984097112
    //   554: goto -> 647
    //   557: ixor
    //   558: goto -> 57
    //   561: lookupswitch default -> 1330, 815012709 -> 1258, 948776082 -> 1258, 991044076 -> 470, 1812065785 -> 694, 2029675798 -> 1077
    //   612: dup
    //   613: goto -> 850
    //   616: dup
    //   617: getstatic gz.qiy : [Ljava/lang/invoke/MethodHandle;
    //   620: swap
    //   621: iload #10
    //   623: goto -> 191
    //   626: ixor
    //   627: goto -> 138
    //   630: dup2
    //   631: invokevirtual charAt : (I)C
    //   634: goto -> 612
    //   637: dup
    //   638: goto -> 316
    //   641: ldc_w 2005841504
    //   644: goto -> 424
    //   647: ixor
    //   648: goto -> 561
    //   651: ldc_w -188407903
    //   654: goto -> 557
    //   657: ior
    //   658: goto -> 166
    //   661: ior
    //   662: goto -> 255
    //   665: ldc 64512
    //   667: goto -> 1355
    //   670: iadd
    //   671: goto -> 959
    //   674: ldc_w 1990446744
    //   677: goto -> 1128
    //   680: aload_3
    //   681: iconst_4
    //   682: aaload
    //   683: checkcast java/lang/Integer
    //   686: invokevirtual intValue : ()I
    //   689: istore #10
    //   691: goto -> 1246
    //   694: aload_0
    //   695: aload #7
    //   697: aload #5
    //   699: aload #6
    //   701: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   704: goto -> 616
    //   707: ldc_w 584123565
    //   710: goto -> 439
    //   713: iadd
    //   714: goto -> 205
    //   717: dup2
    //   718: invokevirtual charAt : (I)C
    //   721: goto -> 345
    //   724: ldc_w 519728706
    //   727: goto -> 1201
    //   730: isub
    //   731: goto -> 1241
    //   734: ixor
    //   735: goto -> 414
    //   738: iconst_1
    //   739: ior
    //   740: goto -> 1121
    //   743: bipush #10
    //   745: goto -> 748
    //   748: ishr
    //   749: swap
    //   750: bipush #6
    //   752: goto -> 1197
    //   755: ldc_w -1439561077
    //   758: iand
    //   759: goto -> 17
    //   762: ldc_w 981760280
    //   765: goto -> 428
    //   768: iand
    //   769: bipush #12
    //   771: goto -> 1061
    //   774: dup2
    //   775: invokevirtual charAt : (I)C
    //   778: goto -> 366
    //   781: ior
    //   782: goto -> 1006
    //   785: ldc_w 546762936
    //   788: goto -> 781
    //   791: ldc_w 359100405
    //   794: goto -> 385
    //   797: ior
    //   798: goto -> 1110
    //   801: dup
    //   802: ldc_w 57344
    //   805: iand
    //   806: bipush #13
    //   808: ishr
    //   809: swap
    //   810: iconst_3
    //   811: ishl
    //   812: ior
    //   813: goto -> 891
    //   816: ishr
    //   817: swap
    //   818: bipush #15
    //   820: goto -> 861
    //   823: ixor
    //   824: goto -> 494
    //   827: ixor
    //   828: goto -> 396
    //   831: dup
    //   832: iconst_0
    //   833: iand
    //   834: bipush #16
    //   836: ishr
    //   837: swap
    //   838: iconst_0
    //   839: ishl
    //   840: ior
    //   841: goto -> 108
    //   844: ldc_w 337684368
    //   847: goto -> 284
    //   850: ldc_w 65520
    //   853: iand
    //   854: goto -> 914
    //   857: pop
    //   858: goto -> 717
    //   861: ishl
    //   862: ior
    //   863: goto -> 379
    //   866: ishl
    //   867: ior
    //   868: goto -> 236
    //   871: bipush #10
    //   873: goto -> 487
    //   876: ldc 64512
    //   878: goto -> 301
    //   881: dup
    //   882: goto -> 1143
    //   885: ldc_w 600778344
    //   888: goto -> 713
    //   891: bipush #61
    //   893: isub
    //   894: goto -> 217
    //   897: pop
    //   898: goto -> 1132
    //   901: ishl
    //   902: ior
    //   903: goto -> 341
    //   906: ior
    //   907: goto -> 1223
    //   910: dup
    //   911: goto -> 665
    //   914: iconst_4
    //   915: ishr
    //   916: goto -> 294
    //   919: ldc_w 821223468
    //   922: goto -> 955
    //   925: goto -> 680
    //   928: dup
    //   929: ifnonnull -> 616
    //   932: goto -> 1237
    //   935: ldc_w 1127339194
    //   938: goto -> 247
    //   941: iadd
    //   942: goto -> 458
    //   945: iadd
    //   946: goto -> 910
    //   949: if_icmpge -> 965
    //   952: goto -> 305
    //   955: ixor
    //   956: goto -> 373
    //   959: ldc_w 1832976353
    //   962: goto -> 827
    //   965: pop2
    //   966: invokevirtual toString : ()Ljava/lang/String;
    //   969: astore #5
    //   971: aload_3
    //   972: iconst_2
    //   973: aaload
    //   974: checkcast java/lang/String
    //   977: new java/lang/StringBuilder
    //   980: dup
    //   981: dup2_x1
    //   982: pop2
    //   983: invokespecial <init> : (Ljava/lang/String;)V
    //   986: ldc_w 1006909376
    //   989: goto -> 83
    //   992: ishr
    //   993: swap
    //   994: bipush #11
    //   996: goto -> 866
    //   999: sipush #152
    //   1002: iadd
    //   1003: goto -> 36
    //   1006: iconst_1
    //   1007: goto -> 661
    //   1010: isub
    //   1011: goto -> 885
    //   1014: ishr
    //   1015: swap
    //   1016: iconst_1
    //   1017: goto -> 134
    //   1020: aload_3
    //   1021: iconst_0
    //   1022: aaload
    //   1023: checkcast java/lang/Integer
    //   1026: invokevirtual intValue : ()I
    //   1029: istore #4
    //   1031: aload_3
    //   1032: iconst_1
    //   1033: aaload
    //   1034: checkcast java/lang/String
    //   1037: new java/lang/StringBuilder
    //   1040: dup
    //   1041: dup2_x1
    //   1042: pop2
    //   1043: invokespecial <init> : (Ljava/lang/String;)V
    //   1046: ldc_w 1697125201
    //   1049: goto -> 881
    //   1052: iand
    //   1053: iconst_1
    //   1054: goto -> 816
    //   1057: ixor
    //   1058: goto -> 443
    //   1061: ishr
    //   1062: swap
    //   1063: iconst_4
    //   1064: goto -> 901
    //   1067: ixor
    //   1068: goto -> 1115
    //   1071: ldc_w 2046503975
    //   1074: goto -> 1341
    //   1077: aload_0
    //   1078: aload #7
    //   1080: aload #5
    //   1082: aload #6
    //   1084: ldc gz
    //   1086: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1089: goto -> 616
    //   1092: ldc_w 610939438
    //   1095: goto -> 1010
    //   1098: dup
    //   1099: dup2_x2
    //   1100: pop2
    //   1101: dup2_x2
    //   1102: dup2_x1
    //   1103: pop2
    //   1104: invokevirtual setCharAt : (IC)V
    //   1107: goto -> 897
    //   1110: bipush #19
    //   1112: goto -> 351
    //   1115: ldc_w 610939438
    //   1118: goto -> 547
    //   1121: ldc_w -2146432447
    //   1124: iand
    //   1125: goto -> 201
    //   1128: ixor
    //   1129: goto -> 1071
    //   1132: ldc_w -333685283
    //   1135: goto -> 229
    //   1138: iand
    //   1139: iconst_5
    //   1140: goto -> 992
    //   1143: imul
    //   1144: goto -> 651
    //   1147: ixor
    //   1148: goto -> 1092
    //   1151: astore_0
    //   1152: new java/lang/invoke/MutableCallSite
    //   1155: dup
    //   1156: aload_0
    //   1157: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1160: areturn
    //   1161: iand
    //   1162: goto -> 242
    //   1165: ldc_w 32768
    //   1168: goto -> 1161
    //   1171: dup
    //   1172: ldc_w 65532
    //   1175: iand
    //   1176: iconst_2
    //   1177: ishr
    //   1178: swap
    //   1179: bipush #14
    //   1181: ishl
    //   1182: ior
    //   1183: goto -> 153
    //   1186: goto -> 123
    //   1189: ixor
    //   1190: goto -> 278
    //   1193: dup2
    //   1194: goto -> 25
    //   1197: ishl
    //   1198: goto -> 797
    //   1201: isub
    //   1202: goto -> 844
    //   1205: dup
    //   1206: ldc 65535
    //   1208: iand
    //   1209: iconst_0
    //   1210: ishr
    //   1211: swap
    //   1212: bipush #16
    //   1214: ishl
    //   1215: ior
    //   1216: goto -> 3
    //   1219: i2c
    //   1220: goto -> 637
    //   1223: sipush #243
    //   1226: goto -> 89
    //   1229: ior
    //   1230: goto -> 1219
    //   1233: ishl
    //   1234: goto -> 657
    //   1237: pop
    //   1238: goto -> 1020
    //   1241: bipush #125
    //   1243: goto -> 734
    //   1246: getstatic gz.qiy : [Ljava/lang/invoke/MethodHandle;
    //   1249: iload #10
    //   1251: goto -> 919
    //   1254: iadd
    //   1255: goto -> 272
    //   1258: aload_0
    //   1259: aload #7
    //   1261: aload #5
    //   1263: aload #6
    //   1265: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1268: goto -> 616
    //   1271: ldc_w -1211566796
    //   1274: goto -> 144
    //   1277: ldc_w 914884096
    //   1280: goto -> 1057
    //   1283: pop
    //   1284: goto -> 1271
    //   1287: dup
    //   1288: ldc_w 65520
    //   1291: goto -> 224
    //   1294: iand
    //   1295: goto -> 21
    //   1298: pop2
    //   1299: invokevirtual toString : ()Ljava/lang/String;
    //   1302: iconst_0
    //   1303: ldc gz
    //   1305: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1308: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1311: astore #7
    //   1313: iload #4
    //   1315: goto -> 762
    //   1318: ldc_w 600778344
    //   1321: goto -> 941
    //   1324: bipush #121
    //   1326: iadd
    //   1327: goto -> 831
    //   1330: new java/lang/UnsupportedOperationException
    //   1333: dup
    //   1334: ldc_w 'Unsupported handle type!'
    //   1337: invokespecial <init> : (Ljava/lang/String;)V
    //   1340: athrow
    //   1341: isub
    //   1342: goto -> 355
    //   1345: ldc_w 1717830822
    //   1348: goto -> 1189
    //   1351: isub
    //   1352: goto -> 418
    //   1355: iand
    //   1356: goto -> 743
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 53
    //   3: sipush #229
    //   6: ixor
    //   7: goto -> 1158
    //   10: iand
    //   11: goto -> 203
    //   14: isub
    //   15: goto -> 375
    //   18: iand
    //   19: goto -> 44
    //   22: iand
    //   23: goto -> 624
    //   26: ishl
    //   27: ior
    //   28: goto -> 445
    //   31: ishr
    //   32: swap
    //   33: bipush #12
    //   35: goto -> 776
    //   38: ldc_w 487639100
    //   41: goto -> 729
    //   44: bipush #9
    //   46: goto -> 1326
    //   49: iand
    //   50: goto -> 1173
    //   53: goto -> 399
    //   56: dup2_x2
    //   57: pop2
    //   58: dup2_x2
    //   59: dup2_x1
    //   60: pop2
    //   61: invokevirtual setCharAt : (IC)V
    //   64: goto -> 1236
    //   67: iadd
    //   68: goto -> 104
    //   71: dup
    //   72: goto -> 56
    //   75: iconst_1
    //   76: ior
    //   77: goto -> 1248
    //   80: ldc_w 359000103
    //   83: goto -> 224
    //   86: dup
    //   87: getstatic gz.qiy : [Ljava/lang/invoke/MethodHandle;
    //   90: swap
    //   91: iload #10
    //   93: goto -> 345
    //   96: ishr
    //   97: goto -> 652
    //   100: dup2
    //   101: goto -> 1280
    //   104: goto -> 1063
    //   107: ldc_w 1784406554
    //   110: goto -> 186
    //   113: ishr
    //   114: swap
    //   115: bipush #13
    //   117: goto -> 1074
    //   120: goto -> 796
    //   123: iadd
    //   124: goto -> 250
    //   127: dup
    //   128: goto -> 982
    //   131: pop
    //   132: goto -> 462
    //   135: ishl
    //   136: goto -> 1240
    //   139: ixor
    //   140: goto -> 555
    //   143: ixor
    //   144: goto -> 1230
    //   147: iand
    //   148: iconst_2
    //   149: goto -> 901
    //   152: dup
    //   153: ldc 65504
    //   155: goto -> 733
    //   158: i2c
    //   159: goto -> 1084
    //   162: goto -> 837
    //   165: dup
    //   166: goto -> 1112
    //   169: pop
    //   170: goto -> 327
    //   173: ishr
    //   174: swap
    //   175: bipush #14
    //   177: goto -> 26
    //   180: if_icmpge -> 259
    //   183: goto -> 131
    //   186: ixor
    //   187: goto -> 1295
    //   190: ldc_w 759255041
    //   193: goto -> 888
    //   196: ixor
    //   197: goto -> 1307
    //   200: goto -> 1385
    //   203: iconst_5
    //   204: goto -> 870
    //   207: ldc_w 404966759
    //   210: goto -> 614
    //   213: ldc_w 862533385
    //   216: isub
    //   217: goto -> 75
    //   220: ior
    //   221: goto -> 190
    //   224: isub
    //   225: goto -> 295
    //   228: ishl
    //   229: goto -> 1377
    //   232: ldc_w 980844178
    //   235: goto -> 1259
    //   238: dup
    //   239: goto -> 770
    //   242: getstatic gz.qiy : [Ljava/lang/invoke/MethodHandle;
    //   245: iload #10
    //   247: goto -> 1224
    //   250: bipush #55
    //   252: goto -> 1059
    //   255: dup
    //   256: goto -> 22
    //   259: pop2
    //   260: invokevirtual toString : ()Ljava/lang/String;
    //   263: iconst_0
    //   264: ldc gz
    //   266: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   269: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   272: astore #6
    //   274: aload_3
    //   275: iconst_3
    //   276: aaload
    //   277: checkcast java/lang/String
    //   280: new java/lang/StringBuilder
    //   283: dup
    //   284: dup2_x1
    //   285: pop2
    //   286: invokespecial <init> : (Ljava/lang/String;)V
    //   289: ldc_w 1779212095
    //   292: goto -> 255
    //   295: ldc_w 1831585738
    //   298: goto -> 579
    //   301: ldc_w 1234080941
    //   304: goto -> 844
    //   307: ldc_w 1240896076
    //   310: goto -> 96
    //   313: isub
    //   314: goto -> 1005
    //   317: ldc_w 1424674148
    //   320: goto -> 363
    //   323: iadd
    //   324: goto -> 158
    //   327: ldc_w -1675073855
    //   330: goto -> 307
    //   333: ldc_w 985878999
    //   336: goto -> 1344
    //   339: ldc_w 158512893
    //   342: goto -> 1184
    //   345: ldc_w 965454904
    //   348: goto -> 738
    //   351: ldc_w 1017831211
    //   354: goto -> 313
    //   357: sipush #213
    //   360: goto -> 1117
    //   363: isub
    //   364: goto -> 351
    //   367: iconst_1
    //   368: goto -> 1400
    //   371: iand
    //   372: goto -> 1125
    //   375: dup
    //   376: goto -> 854
    //   379: sipush #183
    //   382: goto -> 1150
    //   385: bipush #125
    //   387: goto -> 494
    //   390: bipush #73
    //   392: goto -> 14
    //   395: ixor
    //   396: goto -> 864
    //   399: iconst_0
    //   400: istore #11
    //   402: aload_3
    //   403: iconst_4
    //   404: aaload
    //   405: checkcast java/lang/Integer
    //   408: invokevirtual intValue : ()I
    //   411: istore #10
    //   413: goto -> 242
    //   416: pop2
    //   417: invokevirtual toString : ()Ljava/lang/String;
    //   420: ldc gz
    //   422: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   425: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   428: invokevirtual returnType : ()Ljava/lang/Class;
    //   431: astore #7
    //   433: aload_0
    //   434: aload #6
    //   436: aload #5
    //   438: aload #7
    //   440: iload #4
    //   442: goto -> 515
    //   445: dup
    //   446: ldc_w 65520
    //   449: goto -> 908
    //   452: isub
    //   453: goto -> 483
    //   456: ldc_w 288680713
    //   459: goto -> 897
    //   462: dup2
    //   463: invokevirtual charAt : (I)C
    //   466: goto -> 1322
    //   469: isub
    //   470: goto -> 1163
    //   473: pop
    //   474: goto -> 634
    //   477: ldc_w 288680713
    //   480: goto -> 452
    //   483: ldc_w 980844178
    //   486: goto -> 1121
    //   489: iconst_5
    //   490: ishr
    //   491: goto -> 746
    //   494: isub
    //   495: goto -> 618
    //   498: ishr
    //   499: swap
    //   500: bipush #11
    //   502: goto -> 647
    //   505: ishr
    //   506: swap
    //   507: iconst_2
    //   508: goto -> 536
    //   511: iadd
    //   512: goto -> 848
    //   515: ldc_w 342691090
    //   518: goto -> 1363
    //   521: ldc_w 1831585738
    //   524: goto -> 196
    //   527: i2c
    //   528: goto -> 71
    //   531: iand
    //   532: iconst_2
    //   533: goto -> 173
    //   536: ishl
    //   537: goto -> 860
    //   540: iadd
    //   541: goto -> 339
    //   544: bipush #77
    //   546: iadd
    //   547: goto -> 152
    //   550: bipush #93
    //   552: goto -> 1255
    //   555: ldc_w 1784406554
    //   558: goto -> 593
    //   561: ldc 65504
    //   563: iand
    //   564: goto -> 489
    //   567: iload #11
    //   569: ifeq -> 86
    //   572: goto -> 162
    //   575: ixor
    //   576: goto -> 67
    //   579: ixor
    //   580: goto -> 1188
    //   583: iand
    //   584: goto -> 1100
    //   587: ldc_w 404966759
    //   590: goto -> 139
    //   593: ixor
    //   594: goto -> 673
    //   597: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   600: goto -> 567
    //   603: iadd
    //   604: goto -> 587
    //   607: dup
    //   608: ldc_w 65408
    //   611: goto -> 999
    //   614: ixor
    //   615: goto -> 107
    //   618: sipush #235
    //   621: goto -> 1244
    //   624: ldc_w 1779212095
    //   627: goto -> 1108
    //   630: ior
    //   631: goto -> 1318
    //   634: dup2
    //   635: invokevirtual charAt : (I)C
    //   638: goto -> 3
    //   641: ldc_w 65528
    //   644: goto -> 968
    //   647: ishl
    //   648: ior
    //   649: goto -> 1411
    //   652: ldc_w -408953
    //   655: goto -> 575
    //   658: ldc_w 17544503
    //   661: goto -> 213
    //   664: dup2
    //   665: goto -> 679
    //   668: ishl
    //   669: ior
    //   670: goto -> 1130
    //   673: ldc_w 1896784278
    //   676: goto -> 913
    //   679: if_icmpge -> 416
    //   682: goto -> 721
    //   685: bipush #94
    //   687: iadd
    //   688: goto -> 789
    //   691: ishl
    //   692: ior
    //   693: goto -> 527
    //   696: iconst_0
    //   697: ishr
    //   698: goto -> 753
    //   701: astore_0
    //   702: new java/lang/invoke/MutableCallSite
    //   705: dup
    //   706: aload_0
    //   707: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   710: areturn
    //   711: iand
    //   712: goto -> 1422
    //   715: ldc_w 1353046623
    //   718: goto -> 511
    //   721: pop
    //   722: goto -> 1217
    //   725: dup
    //   726: goto -> 1333
    //   729: isub
    //   730: goto -> 1096
    //   733: iand
    //   734: iconst_5
    //   735: goto -> 498
    //   738: iadd
    //   739: goto -> 207
    //   742: isub
    //   743: goto -> 917
    //   746: swap
    //   747: bipush #11
    //   749: ishl
    //   750: goto -> 1418
    //   753: swap
    //   754: bipush #16
    //   756: ishl
    //   757: ior
    //   758: goto -> 544
    //   761: iadd
    //   762: goto -> 333
    //   765: bipush #82
    //   767: goto -> 123
    //   770: ldc 65535
    //   772: iand
    //   773: goto -> 696
    //   776: ishl
    //   777: ior
    //   778: goto -> 1263
    //   781: isub
    //   782: goto -> 892
    //   785: ior
    //   786: goto -> 1367
    //   789: dup
    //   790: ldc_w 65532
    //   793: goto -> 147
    //   796: aload_3
    //   797: iconst_0
    //   798: aaload
    //   799: checkcast java/lang/Integer
    //   802: invokevirtual intValue : ()I
    //   805: istore #4
    //   807: aload_3
    //   808: iconst_1
    //   809: aaload
    //   810: checkcast java/lang/String
    //   813: new java/lang/StringBuilder
    //   816: dup
    //   817: dup2_x1
    //   818: pop2
    //   819: invokespecial <init> : (Ljava/lang/String;)V
    //   822: ldc_w -1355976646
    //   825: goto -> 38
    //   828: ldc_w 1316984383
    //   831: goto -> 761
    //   834: goto -> 1173
    //   837: aload_2
    //   838: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   841: goto -> 701
    //   844: isub
    //   845: goto -> 828
    //   848: ldc_w 57737711
    //   851: goto -> 742
    //   854: ldc_w 65024
    //   857: goto -> 18
    //   860: ior
    //   861: goto -> 390
    //   864: ldc_w 1146016587
    //   867: goto -> 781
    //   870: ishr
    //   871: swap
    //   872: bipush #11
    //   874: goto -> 1140
    //   877: bipush #43
    //   879: goto -> 1104
    //   882: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   885: goto -> 567
    //   888: iand
    //   889: goto -> 1063
    //   892: swap
    //   893: aastore
    //   894: goto -> 837
    //   897: isub
    //   898: goto -> 232
    //   901: ishr
    //   902: swap
    //   903: bipush #14
    //   905: goto -> 668
    //   908: iand
    //   909: iconst_4
    //   910: goto -> 31
    //   913: isub
    //   914: goto -> 456
    //   917: lookupswitch default -> 1352, 139800537 -> 1144, 152328140 -> 597, 447432972 -> 1270, 1760748439 -> 882
    //   960: iadd
    //   961: goto -> 1286
    //   964: ior
    //   965: goto -> 976
    //   968: iand
    //   969: goto -> 1045
    //   972: isub
    //   973: goto -> 477
    //   976: ldc_w 339742643
    //   979: goto -> 49
    //   982: dup2_x2
    //   983: pop2
    //   984: dup2_x2
    //   985: dup2_x1
    //   986: pop2
    //   987: invokevirtual setCharAt : (IC)V
    //   990: goto -> 1194
    //   993: sipush #220
    //   996: goto -> 960
    //   999: iand
    //   1000: bipush #7
    //   1002: goto -> 1404
    //   1005: ldc_w 867263230
    //   1008: goto -> 540
    //   1011: pop2
    //   1012: invokevirtual toString : ()Ljava/lang/String;
    //   1015: astore #5
    //   1017: aload_3
    //   1018: iconst_2
    //   1019: aaload
    //   1020: checkcast java/lang/String
    //   1023: new java/lang/StringBuilder
    //   1026: dup
    //   1027: dup2_x1
    //   1028: pop2
    //   1029: invokespecial <init> : (Ljava/lang/String;)V
    //   1032: ldc_w 1153805106
    //   1035: goto -> 1202
    //   1038: ishr
    //   1039: swap
    //   1040: bipush #16
    //   1042: goto -> 1136
    //   1045: iconst_3
    //   1046: goto -> 113
    //   1049: ldc_w 359000103
    //   1052: goto -> 1055
    //   1055: isub
    //   1056: goto -> 521
    //   1059: ixor
    //   1060: goto -> 877
    //   1063: swap
    //   1064: dup
    //   1065: invokevirtual length : ()I
    //   1068: swap
    //   1069: dup_x2
    //   1070: pop
    //   1071: goto -> 100
    //   1074: ishl
    //   1075: goto -> 785
    //   1078: ldc_w -133226511
    //   1081: goto -> 725
    //   1084: dup
    //   1085: dup2_x2
    //   1086: pop2
    //   1087: dup2_x2
    //   1088: dup2_x1
    //   1089: pop2
    //   1090: invokevirtual setCharAt : (IC)V
    //   1093: goto -> 169
    //   1096: iconst_0
    //   1097: goto -> 220
    //   1100: iconst_0
    //   1101: goto -> 1038
    //   1104: ixor
    //   1105: goto -> 550
    //   1108: ixor
    //   1109: goto -> 1385
    //   1112: ldc 65535
    //   1114: goto -> 583
    //   1117: isub
    //   1118: goto -> 1154
    //   1121: isub
    //   1122: goto -> 80
    //   1125: bipush #14
    //   1127: goto -> 505
    //   1130: bipush #85
    //   1132: isub
    //   1133: goto -> 607
    //   1136: ishl
    //   1137: goto -> 1373
    //   1140: ishl
    //   1141: goto -> 630
    //   1144: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1147: goto -> 567
    //   1150: iadd
    //   1151: goto -> 357
    //   1154: dup
    //   1155: goto -> 641
    //   1158: bipush #13
    //   1160: goto -> 1348
    //   1163: aaload
    //   1164: goto -> 1337
    //   1167: ldc_w 1723892729
    //   1170: goto -> 711
    //   1173: swap
    //   1174: dup
    //   1175: invokevirtual length : ()I
    //   1178: swap
    //   1179: dup_x2
    //   1180: pop
    //   1181: goto -> 1381
    //   1184: ixor
    //   1185: goto -> 301
    //   1188: ldc_w 1051888666
    //   1191: goto -> 395
    //   1194: pop
    //   1195: goto -> 1078
    //   1198: ixor
    //   1199: goto -> 765
    //   1202: ldc_w -1780707824
    //   1205: goto -> 228
    //   1208: pop
    //   1209: goto -> 120
    //   1212: bipush #93
    //   1214: goto -> 1198
    //   1217: dup2
    //   1218: invokevirtual charAt : (I)C
    //   1221: goto -> 238
    //   1224: ldc_w 965454904
    //   1227: goto -> 603
    //   1230: ldc_w 1146016587
    //   1233: goto -> 469
    //   1236: pop
    //   1237: goto -> 658
    //   1240: ior
    //   1241: goto -> 165
    //   1244: isub
    //   1245: goto -> 1212
    //   1248: ldc_w 810287569
    //   1251: iand
    //   1252: goto -> 1276
    //   1255: iadd
    //   1256: goto -> 993
    //   1259: isub
    //   1260: goto -> 1049
    //   1263: sipush #217
    //   1266: ixor
    //   1267: goto -> 685
    //   1270: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1273: goto -> 567
    //   1276: iadd
    //   1277: goto -> 200
    //   1280: if_icmpge -> 1011
    //   1283: goto -> 473
    //   1286: dup
    //   1287: goto -> 1290
    //   1290: ldc 65504
    //   1292: goto -> 10
    //   1295: ldc_w 1896784278
    //   1298: goto -> 972
    //   1301: nop
    //   1302: nop
    //   1303: nop
    //   1304: nop
    //   1305: nop
    //   1306: athrow
    //   1307: ldc_w 1051888666
    //   1310: goto -> 143
    //   1313: ldc 49152
    //   1315: goto -> 371
    //   1318: i2c
    //   1319: goto -> 127
    //   1322: dup
    //   1323: goto -> 561
    //   1326: ishr
    //   1327: swap
    //   1328: bipush #7
    //   1330: goto -> 135
    //   1333: iushr
    //   1334: goto -> 367
    //   1337: dup
    //   1338: ifnonnull -> 567
    //   1341: goto -> 1208
    //   1344: iadd
    //   1345: goto -> 715
    //   1348: iadd
    //   1349: goto -> 1396
    //   1352: new java/lang/UnsupportedOperationException
    //   1355: dup
    //   1356: ldc_w 'Unsupported handle type!'
    //   1359: invokespecial <init> : (Ljava/lang/String;)V
    //   1362: athrow
    //   1363: isub
    //   1364: goto -> 317
    //   1367: sipush #186
    //   1370: goto -> 323
    //   1373: ior
    //   1374: goto -> 379
    //   1377: iconst_0
    //   1378: goto -> 964
    //   1381: dup2
    //   1382: goto -> 180
    //   1385: swap
    //   1386: dup
    //   1387: invokevirtual length : ()I
    //   1390: swap
    //   1391: dup_x2
    //   1392: pop
    //   1393: goto -> 664
    //   1396: dup
    //   1397: goto -> 1313
    //   1400: ior
    //   1401: goto -> 1167
    //   1404: ishr
    //   1405: swap
    //   1406: bipush #9
    //   1408: goto -> 691
    //   1411: dup
    //   1412: ldc_w 65532
    //   1415: goto -> 531
    //   1418: ior
    //   1419: goto -> 385
    //   1422: iadd
    //   1423: goto -> 834
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\gz.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */