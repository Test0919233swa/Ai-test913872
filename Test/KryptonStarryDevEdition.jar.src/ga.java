import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class ga extends qup {
  public em zcpg;
  
  public int wwa = 3;
  
  public int zhe = 10;
  
  public int jna = 190;
  
  public int oiw = 30;
  
  public int pif = 10;
  
  public wc af;
  
  public List kda;
  
  public int yyo;
  
  public static final MethodHandle[] qwg = new MethodHandle[0x82D9E96A & 0x3E392D62 ^ 0x21929DA];
  
  public ga(fy paramfy, em paramem) {
    // Byte code:
    //   0: goto -> 62
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   20: aload_0
    //   21: <illegal opcode> run : (Lga;)Ljava/lang/Runnable;
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   31: return
    //   32: aload_0
    //   33: aload_1
    //   34: putfield otv : Lfy;
    //   37: aload_0
    //   38: ldc -2045365394
    //   40: ldc 1985001551
    //   42: iadd
    //   43: iconst_0
    //   44: ior
    //   45: sipush #1024
    //   48: iand
    //   49: ldc '蟯쿯蟯矯࿰濭蟮?矯꿯柯?࿰쟯蟯?࿰'
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   56: checkcast java/lang/StringBuilder
    //   59: goto -> 65
    //   62: goto -> 32
    //   65: swap
    //   66: ldc 411679730
    //   68: ldc 267216595
    //   70: ishr
    //   71: iconst_2
    //   72: ior
    //   73: ldc 1351414995
    //   75: iand
    //   76: dup2
    //   77: if_icmpge -> 240
    //   80: pop
    //   81: dup2
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   87: dup
    //   88: ldc 57344
    //   90: iand
    //   91: bipush #13
    //   93: ishr
    //   94: swap
    //   95: iconst_3
    //   96: ishl
    //   97: ior
    //   98: dup
    //   99: ldc 32768
    //   101: iand
    //   102: bipush #15
    //   104: ishr
    //   105: swap
    //   106: iconst_1
    //   107: ishl
    //   108: ior
    //   109: sipush #135
    //   112: iadd
    //   113: sipush #179
    //   116: iadd
    //   117: dup
    //   118: ldc 32768
    //   120: iand
    //   121: bipush #15
    //   123: ishr
    //   124: swap
    //   125: iconst_1
    //   126: ishl
    //   127: ior
    //   128: i2c
    //   129: dup
    //   130: dup2_x2
    //   131: pop2
    //   132: dup2_x2
    //   133: dup2_x1
    //   134: pop2
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   140: pop
    //   141: ldc 1757041281
    //   143: ldc -384281212
    //   145: imul
    //   146: iconst_1
    //   147: ior
    //   148: ldc -1404002253
    //   150: iand
    //   151: iadd
    //   152: swap
    //   153: goto -> 65
    //   156: swap
    //   157: ldc -1558406730
    //   159: ldc -1239205530
    //   161: iand
    //   162: bipush #9
    //   164: ior
    //   165: ldc 1558414985
    //   167: iand
    //   168: dup2
    //   169: if_icmpge -> 3
    //   172: pop
    //   173: dup2
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   179: bipush #85
    //   181: iadd
    //   182: dup
    //   183: ldc 65472
    //   185: iand
    //   186: bipush #6
    //   188: ishr
    //   189: swap
    //   190: bipush #10
    //   192: ishl
    //   193: ior
    //   194: bipush #12
    //   196: iadd
    //   197: sipush #129
    //   200: iadd
    //   201: dup
    //   202: ldc 65504
    //   204: iand
    //   205: iconst_5
    //   206: ishr
    //   207: swap
    //   208: bipush #11
    //   210: ishl
    //   211: ior
    //   212: i2c
    //   213: dup
    //   214: dup2_x2
    //   215: pop2
    //   216: dup2_x2
    //   217: dup2_x1
    //   218: pop2
    //   219: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   224: pop
    //   225: ldc -270086308
    //   227: ldc -1658885546
    //   229: iadd
    //   230: iconst_1
    //   231: ior
    //   232: ldc 1076380745
    //   234: iand
    //   235: iadd
    //   236: swap
    //   237: goto -> 156
    //   240: pop2
    //   241: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   246: invokespecial <init> : (Ljava/lang/String;)V
    //   249: aload_0
    //   250: iconst_3
    //   251: putfield wwa : I
    //   254: aload_0
    //   255: bipush #10
    //   257: putfield zhe : I
    //   260: aload_0
    //   261: sipush #190
    //   264: putfield jna : I
    //   267: aload_0
    //   268: bipush #30
    //   270: putfield oiw : I
    //   273: aload_0
    //   274: bipush #10
    //   276: putfield pif : I
    //   279: aload_0
    //   280: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   285: checkcast wc
    //   288: putfield af : Lwc;
    //   291: aload_0
    //   292: iconst_0
    //   293: putfield yyo : I
    //   296: aload_0
    //   297: aload_2
    //   298: putfield zcpg : Lem;
    //   301: aload_0
    //   302: <illegal opcode> JNT : ()Ljava/util/List;
    //   307: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   312: checkcast java/util/ArrayList
    //   315: putfield kda : Ljava/util/List;
    //   318: aload_0
    //   319: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   324: ldc -206694286
    //   326: dup
    //   327: ishl
    //   328: iconst_0
    //   329: ior
    //   330: ldc -2079066610
    //   332: iand
    //   333: ldc '瑭Ѯ汮ᱮ䱬䱬䱬'
    //   335: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   340: checkcast java/lang/StringBuilder
    //   343: goto -> 156
  }
  
  public int rvj() {
    return 650;
  }
  
  public int hc() {
    return 550;
  }
  
  public void pn(mv parammv, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, float paramFloat) {
    // Byte code:
    //   0: goto -> 334
    //   3: ldc 864226631
    //   5: dup
    //   6: ishl
    //   7: ldc -1247071604
    //   9: ixor
    //   10: istore #34
    //   12: goto -> 1818
    //   15: iload #22
    //   17: iload #21
    //   19: if_icmpge -> 314
    //   22: iload #22
    //   24: iload #20
    //   26: isub
    //   27: iconst_3
    //   28: idiv
    //   29: istore #23
    //   31: iload #22
    //   33: iload #20
    //   35: isub
    //   36: iconst_3
    //   37: irem
    //   38: istore #24
    //   40: iload #13
    //   42: iconst_5
    //   43: iadd
    //   44: iload #24
    //   46: sipush #200
    //   49: imul
    //   50: iadd
    //   51: istore #25
    //   53: iload #14
    //   55: iconst_5
    //   56: iadd
    //   57: iload #23
    //   59: bipush #40
    //   61: imul
    //   62: iadd
    //   63: istore #26
    //   65: aload_0
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   71: iload #22
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   78: checkcast sq
    //   81: astore #27
    //   83: aload_0
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   89: aload #27
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   96: istore #28
    //   98: iload #28
    //   100: ifeq -> 294
    //   103: bipush #100
    //   105: iconst_1
    //   106: <illegal opcode> JNT : (II)Lpw;
    //   111: goto -> 932
    //   114: ldc_w 200447443
    //   117: ldc_w 626772600
    //   120: ixor
    //   121: ldc_w -630083500
    //   124: ior
    //   125: ldc_w -92802826
    //   128: iand
    //   129: istore #34
    //   131: goto -> 1818
    //   134: ldc_w -528846968
    //   137: dup
    //   138: ior
    //   139: ldc_w 302088484
    //   142: ior
    //   143: ldc_w 302483303
    //   146: iand
    //   147: istore #34
    //   149: goto -> 2235
    //   152: ldc_w 1187260165
    //   155: ldc_w 6146025
    //   158: iushr
    //   159: ldc_w 1096723632
    //   162: ior
    //   163: ldc_w 1367260604
    //   166: iand
    //   167: istore #34
    //   169: goto -> 2235
    //   172: swap
    //   173: ldc_w -1292412373
    //   176: ldc_w 591870457
    //   179: iadd
    //   180: bipush #21
    //   182: ior
    //   183: ldc_w 683699157
    //   186: iand
    //   187: dup2
    //   188: if_icmpge -> 1202
    //   191: pop
    //   192: dup2
    //   193: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   198: sipush #172
    //   201: isub
    //   202: bipush #95
    //   204: iadd
    //   205: bipush #122
    //   207: isub
    //   208: dup
    //   209: ldc 57344
    //   211: iand
    //   212: bipush #13
    //   214: ishr
    //   215: swap
    //   216: iconst_3
    //   217: ishl
    //   218: ior
    //   219: bipush #74
    //   221: ixor
    //   222: i2c
    //   223: dup
    //   224: dup2_x2
    //   225: pop2
    //   226: dup2_x2
    //   227: dup2_x1
    //   228: pop2
    //   229: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   234: pop
    //   235: ldc_w -1247442513
    //   238: ldc_w -1113975017
    //   241: ishr
    //   242: sipush #-150
    //   245: ixor
    //   246: iadd
    //   247: swap
    //   248: goto -> 172
    //   251: iinc #22, 1
    //   254: goto -> 1457
    //   257: pop2
    //   258: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   263: bipush #40
    //   265: bipush #40
    //   267: bipush #70
    //   269: sipush #255
    //   272: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   277: checkcast pw
    //   280: iload #28
    //   282: iload #22
    //   284: iload #23
    //   286: iload #24
    //   288: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   293: return
    //   294: bipush #35
    //   296: bipush #35
    //   298: bipush #40
    //   300: sipush #255
    //   303: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   308: checkcast pw
    //   311: goto -> 932
    //   314: ldc_w -1678949625
    //   317: ldc_w -2103725914
    //   320: isub
    //   321: ldc_w -722958330
    //   324: ior
    //   325: ldc_w -688346577
    //   328: iand
    //   329: istore #34
    //   331: goto -> 2049
    //   334: ldc_w -548838083
    //   337: istore #34
    //   339: goto -> 504
    //   342: swap
    //   343: ldc_w 2116996054
    //   346: ldc_w 740884551
    //   349: iand
    //   350: ldc_w 740819010
    //   353: ixor
    //   354: dup2
    //   355: if_icmpge -> 1888
    //   358: pop
    //   359: dup2
    //   360: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   365: dup
    //   366: ldc_w 65532
    //   369: iand
    //   370: iconst_2
    //   371: ishr
    //   372: swap
    //   373: bipush #14
    //   375: ishl
    //   376: ior
    //   377: sipush #234
    //   380: ixor
    //   381: sipush #212
    //   384: isub
    //   385: dup
    //   386: ldc_w 65520
    //   389: iand
    //   390: iconst_4
    //   391: ishr
    //   392: swap
    //   393: bipush #12
    //   395: ishl
    //   396: ior
    //   397: dup
    //   398: ldc_w 65408
    //   401: iand
    //   402: bipush #7
    //   404: ishr
    //   405: swap
    //   406: bipush #9
    //   408: ishl
    //   409: ior
    //   410: i2c
    //   411: dup
    //   412: dup2_x2
    //   413: pop2
    //   414: dup2_x2
    //   415: dup2_x1
    //   416: pop2
    //   417: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   422: pop
    //   423: ldc_w -763584345
    //   426: ldc_w 349065649
    //   429: ldc_w 1792137179
    //   432: iushr
    //   433: isub
    //   434: ldc_w -763584348
    //   437: ixor
    //   438: iadd
    //   439: swap
    //   440: goto -> 1265
    //   443: pop2
    //   444: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   449: bipush #70
    //   451: bipush #40
    //   453: bipush #40
    //   455: sipush #255
    //   458: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   463: checkcast pw
    //   466: iload #27
    //   468: iload #22
    //   470: iload #23
    //   472: iload #24
    //   474: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   479: aload_0
    //   480: aload_1
    //   481: ldc_w -461505274
    //   484: dup
    //   485: iushr
    //   486: ldc_w 59897844
    //   489: ixor
    //   490: ldc_w '葡Ѷ葲葰ѹ'
    //   493: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   498: checkcast java/lang/StringBuilder
    //   501: goto -> 2009
    //   504: iload_2
    //   505: bipush #20
    //   507: iadd
    //   508: istore #9
    //   510: iload_3
    //   511: bipush #19
    //   513: iadd
    //   514: istore #10
    //   516: iload #4
    //   518: bipush #40
    //   520: isub
    //   521: istore #11
    //   523: bipush #30
    //   525: istore #12
    //   527: aload_0
    //   528: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   533: aload_1
    //   534: iload #9
    //   536: i2d
    //   537: iload #10
    //   539: i2d
    //   540: iload #11
    //   542: i2d
    //   543: iload #12
    //   545: i2d
    //   546: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDD)V
    //   551: iload_2
    //   552: bipush #20
    //   554: iadd
    //   555: istore #13
    //   557: iload #10
    //   559: iload #12
    //   561: iadd
    //   562: bipush #15
    //   564: iadd
    //   565: istore #14
    //   567: iload #4
    //   569: bipush #40
    //   571: isub
    //   572: istore #15
    //   574: iload #5
    //   576: iload #14
    //   578: iload_3
    //   579: isub
    //   580: isub
    //   581: bipush #60
    //   583: isub
    //   584: istore #16
    //   586: aload_1
    //   587: bipush #25
    //   589: bipush #25
    //   591: bipush #30
    //   593: sipush #255
    //   596: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   601: checkcast pw
    //   604: iload #13
    //   606: i2d
    //   607: iload #14
    //   609: i2d
    //   610: iload #13
    //   612: iload #15
    //   614: iadd
    //   615: i2d
    //   616: iload #14
    //   618: iload #16
    //   620: iadd
    //   621: i2d
    //   622: ldc2_w 5.0
    //   625: ldc2_w 5.0
    //   628: ldc2_w 5.0
    //   631: ldc2_w 5.0
    //   634: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   639: aload_0
    //   640: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   645: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   650: i2d
    //   651: ldc2_w 3.0
    //   654: ddiv
    //   655: <illegal opcode> JNT : (D)D
    //   660: d2i
    //   661: istore #17
    //   663: iconst_0
    //   664: iload #17
    //   666: bipush #10
    //   668: isub
    //   669: <illegal opcode> JNT : (II)I
    //   674: istore #18
    //   676: aload_0
    //   677: aload_0
    //   678: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   683: iload #18
    //   685: <illegal opcode> JNT : (II)I
    //   690: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   695: iload #17
    //   697: bipush #10
    //   699: if_icmple -> 1397
    //   702: bipush #6
    //   704: istore #19
    //   706: iload #13
    //   708: iload #15
    //   710: iadd
    //   711: iload #19
    //   713: isub
    //   714: iconst_5
    //   715: isub
    //   716: istore #20
    //   718: iload #14
    //   720: iconst_5
    //   721: iadd
    //   722: istore #21
    //   724: iload #16
    //   726: bipush #10
    //   728: isub
    //   729: istore #22
    //   731: aload_1
    //   732: bipush #20
    //   734: bipush #20
    //   736: bipush #25
    //   738: sipush #150
    //   741: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   746: checkcast pw
    //   749: iload #20
    //   751: i2d
    //   752: iload #21
    //   754: i2d
    //   755: iload #20
    //   757: iload #19
    //   759: iadd
    //   760: i2d
    //   761: iload #21
    //   763: iload #22
    //   765: iadd
    //   766: i2d
    //   767: ldc2_w 3.0
    //   770: ldc2_w 3.0
    //   773: ldc2_w 3.0
    //   776: ldc2_w 3.0
    //   779: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   784: aload_0
    //   785: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   790: i2f
    //   791: iload #18
    //   793: i2f
    //   794: fdiv
    //   795: fstore #23
    //   797: ldc_w 40.0
    //   800: iload #22
    //   802: i2f
    //   803: ldc_w 10.0
    //   806: iload #17
    //   808: i2f
    //   809: fdiv
    //   810: fmul
    //   811: <illegal opcode> JNT : (FF)F
    //   816: fstore #24
    //   818: iload #21
    //   820: iload #22
    //   822: i2f
    //   823: fload #24
    //   825: fsub
    //   826: fload #23
    //   828: fmul
    //   829: f2i
    //   830: iadd
    //   831: istore #25
    //   833: aload_1
    //   834: aload_0
    //   835: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   840: iload #20
    //   842: i2d
    //   843: iload #25
    //   845: i2d
    //   846: iload #20
    //   848: iload #19
    //   850: iadd
    //   851: i2d
    //   852: iload #25
    //   854: i2f
    //   855: fload #24
    //   857: fadd
    //   858: f2d
    //   859: ldc2_w 3.0
    //   862: ldc2_w 3.0
    //   865: ldc2_w 3.0
    //   868: ldc2_w 3.0
    //   871: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   876: goto -> 1397
    //   879: pop2
    //   880: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   885: <illegal opcode> JNT : ()Lpw;
    //   890: iload #26
    //   892: iload #22
    //   894: iload #23
    //   896: iload #24
    //   898: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   903: aload_0
    //   904: aload_1
    //   905: ldc_w 517359273
    //   908: ldc_w -1721399169
    //   911: iand
    //   912: iconst_0
    //   913: ior
    //   914: ldc_w -1064192512
    //   917: iand
    //   918: ldc_w '«ÉíÉç'
    //   921: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   926: checkcast java/lang/StringBuilder
    //   929: goto -> 114
    //   932: astore #29
    //   934: aload_1
    //   935: aload #29
    //   937: iload #25
    //   939: i2d
    //   940: iload #26
    //   942: i2d
    //   943: iload #25
    //   945: sipush #190
    //   948: iadd
    //   949: i2d
    //   950: iload #26
    //   952: bipush #30
    //   954: iadd
    //   955: i2d
    //   956: ldc2_w 4.0
    //   959: ldc2_w 4.0
    //   962: ldc2_w 4.0
    //   965: ldc2_w 4.0
    //   968: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   973: aload #27
    //   975: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   980: astore #30
    //   982: sipush #245
    //   985: sipush #245
    //   988: sipush #245
    //   991: sipush #255
    //   994: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   999: checkcast pw
    //   1002: astore #31
    //   1004: aload_1
    //   1005: aload #30
    //   1007: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   1012: dstore #32
    //   1014: aload_1
    //   1015: aload #30
    //   1017: iload #25
    //   1019: bipush #95
    //   1021: iadd
    //   1022: i2d
    //   1023: dload #32
    //   1025: ldc2_w 2.0
    //   1028: ddiv
    //   1029: dsub
    //   1030: iload #26
    //   1032: bipush #8
    //   1034: iadd
    //   1035: i2d
    //   1036: aload #31
    //   1038: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   1043: pop2
    //   1044: iload #28
    //   1046: ifeq -> 134
    //   1049: aload_1
    //   1050: bipush #100
    //   1052: sipush #255
    //   1055: bipush #100
    //   1057: bipush #80
    //   1059: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1064: checkcast pw
    //   1067: iload #25
    //   1069: iconst_2
    //   1070: iadd
    //   1071: i2d
    //   1072: iload #26
    //   1074: iconst_2
    //   1075: iadd
    //   1076: i2d
    //   1077: iload #25
    //   1079: sipush #190
    //   1082: iadd
    //   1083: iconst_2
    //   1084: isub
    //   1085: i2d
    //   1086: iload #26
    //   1088: bipush #30
    //   1090: iadd
    //   1091: iconst_2
    //   1092: isub
    //   1093: i2d
    //   1094: ldc2_w 4.0
    //   1097: ldc2_w 4.0
    //   1100: ldc2_w 4.0
    //   1103: ldc2_w 4.0
    //   1106: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   1111: goto -> 134
    //   1114: iload_3
    //   1115: iload #5
    //   1117: iadd
    //   1118: bipush #45
    //   1120: isub
    //   1121: istore #22
    //   1123: bipush #80
    //   1125: istore #23
    //   1127: bipush #30
    //   1129: istore #24
    //   1131: iload_2
    //   1132: iload #4
    //   1134: iadd
    //   1135: iload #23
    //   1137: isub
    //   1138: bipush #20
    //   1140: isub
    //   1141: istore #25
    //   1143: iload #25
    //   1145: iload #23
    //   1147: isub
    //   1148: bipush #10
    //   1150: isub
    //   1151: istore #26
    //   1153: iload #26
    //   1155: iload #23
    //   1157: isub
    //   1158: bipush #10
    //   1160: isub
    //   1161: istore #27
    //   1163: iload #27
    //   1165: iload #23
    //   1167: isub
    //   1168: bipush #10
    //   1170: isub
    //   1171: istore #28
    //   1173: aload_0
    //   1174: aload_1
    //   1175: ldc_w -1372557901
    //   1178: ldc_w -812127158
    //   1181: iushr
    //   1182: iconst_0
    //   1183: ior
    //   1184: ldc_w -1555803228
    //   1187: iand
    //   1188: ldc_w '惲⃴샶ꃴ'
    //   1191: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1196: checkcast java/lang/StringBuilder
    //   1199: goto -> 1265
    //   1202: pop2
    //   1203: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1208: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   1213: dstore #23
    //   1215: aload_1
    //   1216: ldc_w 1766423679
    //   1219: ldc_w 1317094346
    //   1222: ldc_w 2102381578
    //   1225: imul
    //   1226: imul
    //   1227: iconst_0
    //   1228: ior
    //   1229: ldc_w -1575874368
    //   1232: iand
    //   1233: ldc_w '翏뿗￻㿉翗뿈￉㿈翗ￔ㿗㿉翗ￔ뿔￻翉뿗㿕翗￈'
    //   1236: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1241: checkcast java/lang/StringBuilder
    //   1244: goto -> 1908
    //   1247: ldc_w -404590991
    //   1250: ldc_w -1514050364
    //   1253: dup
    //   1254: imul
    //   1255: ishl
    //   1256: ldc_w 1907472513
    //   1259: ixor
    //   1260: istore #34
    //   1262: goto -> 1473
    //   1265: ldc_w 789808461
    //   1268: ldc_w -683906880
    //   1271: ixor
    //   1272: ldc_w -1765884229
    //   1275: ixor
    //   1276: istore #34
    //   1278: goto -> 1818
    //   1281: pop2
    //   1282: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1287: aload_0
    //   1288: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   1293: iload #25
    //   1295: iload #22
    //   1297: iload #23
    //   1299: iload #24
    //   1301: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   1306: aload_0
    //   1307: aload_1
    //   1308: ldc_w 295722115
    //   1311: ldc_w 1768775478
    //   1314: iushr
    //   1315: iconst_0
    //   1316: ior
    //   1317: ldc_w 385308065
    //   1320: iand
    //   1321: ldc_w '䱯孯懯屯嵯惯'
    //   1324: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1329: checkcast java/lang/StringBuilder
    //   1332: goto -> 3
    //   1335: aload_0
    //   1336: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   1341: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1346: ifeq -> 1114
    //   1349: sipush #150
    //   1352: sipush #150
    //   1355: sipush #150
    //   1358: sipush #200
    //   1361: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1366: checkcast pw
    //   1369: astore #22
    //   1371: aload_1
    //   1372: ldc_w -1097876643
    //   1375: ldc_w 895396944
    //   1378: ishl
    //   1379: ldc_w -1151533056
    //   1382: ixor
    //   1383: ldc_w '胇ꃋ䃔胋⃌䃋惌胋샎胋샎⃎䃔背ꃋ胋샌'
    //   1386: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1391: checkcast java/lang/StringBuilder
    //   1394: goto -> 172
    //   1397: aload_0
    //   1398: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   1403: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1408: bipush #30
    //   1410: <illegal opcode> JNT : (II)I
    //   1415: istore #19
    //   1417: aload_0
    //   1418: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1423: iconst_3
    //   1424: imul
    //   1425: istore #20
    //   1427: iload #20
    //   1429: iload #19
    //   1431: iadd
    //   1432: aload_0
    //   1433: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   1438: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1443: <illegal opcode> JNT : (II)I
    //   1448: istore #21
    //   1450: iload #20
    //   1452: istore #22
    //   1454: goto -> 1457
    //   1457: ldc_w -737335216
    //   1460: ldc_w 448915794
    //   1463: iushr
    //   1464: ldc_w 698814362
    //   1467: ixor
    //   1468: istore #34
    //   1470: goto -> 2049
    //   1473: iload #34
    //   1475: ldc_w 1861663425
    //   1478: iadd
    //   1479: ldc_w 13328587
    //   1482: ixor
    //   1483: ldc_w 1398821540
    //   1486: isub
    //   1487: ldc_w 652636025
    //   1490: isub
    //   1491: ldc_w 1384930673
    //   1494: ixor
    //   1495: ldc_w 1372228454
    //   1498: iadd
    //   1499: lookupswitch default -> 443, -1736206461 -> 443, -552693121 -> 879, 489029306 -> 257, 676550158 -> 1281
    //   1540: iload #6
    //   1542: iload #25
    //   1544: if_icmplt -> 152
    //   1547: iload #6
    //   1549: iload #25
    //   1551: sipush #190
    //   1554: iadd
    //   1555: if_icmpgt -> 152
    //   1558: iload #7
    //   1560: iload #26
    //   1562: if_icmplt -> 152
    //   1565: iload #7
    //   1567: iload #26
    //   1569: bipush #30
    //   1571: iadd
    //   1572: if_icmpgt -> 152
    //   1575: aload_1
    //   1576: sipush #200
    //   1579: iconst_1
    //   1580: <illegal opcode> JNT : (II)Lpw;
    //   1585: iload #25
    //   1587: i2d
    //   1588: iload #26
    //   1590: i2d
    //   1591: iload #25
    //   1593: sipush #190
    //   1596: iadd
    //   1597: i2d
    //   1598: iload #26
    //   1600: bipush #30
    //   1602: iadd
    //   1603: i2d
    //   1604: ldc2_w 4.0
    //   1607: ldc2_w 4.0
    //   1610: ldc2_w 4.0
    //   1613: ldc2_w 4.0
    //   1616: dconst_1
    //   1617: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDDD)V
    //   1622: goto -> 152
    //   1625: swap
    //   1626: ldc_w -245330706
    //   1629: ldc_w -1472355193
    //   1632: dup2
    //   1633: ior
    //   1634: ishl
    //   1635: iadd
    //   1636: iconst_1
    //   1637: ior
    //   1638: ldc_w 675365397
    //   1641: iand
    //   1642: dup2
    //   1643: if_icmpge -> 2029
    //   1646: pop
    //   1647: dup2
    //   1648: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1653: dup
    //   1654: ldc 65504
    //   1656: iand
    //   1657: iconst_5
    //   1658: ishr
    //   1659: swap
    //   1660: bipush #11
    //   1662: ishl
    //   1663: ior
    //   1664: sipush #174
    //   1667: iadd
    //   1668: sipush #140
    //   1671: ixor
    //   1672: bipush #92
    //   1674: isub
    //   1675: dup
    //   1676: ldc_w 64512
    //   1679: iand
    //   1680: bipush #10
    //   1682: ishr
    //   1683: swap
    //   1684: bipush #6
    //   1686: ishl
    //   1687: ior
    //   1688: i2c
    //   1689: dup
    //   1690: dup2_x2
    //   1691: pop2
    //   1692: dup2_x2
    //   1693: dup2_x1
    //   1694: pop2
    //   1695: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1700: pop
    //   1701: ldc_w -1784772931
    //   1704: ldc_w 116215502
    //   1707: ldc_w -1919191089
    //   1710: iand
    //   1711: ishl
    //   1712: ldc_w -1582350335
    //   1715: ixor
    //   1716: iadd
    //   1717: swap
    //   1718: goto -> 2009
    //   1721: swap
    //   1722: ldc_w -640389438
    //   1725: ldc_w -317196233
    //   1728: dup_x1
    //   1729: isub
    //   1730: ishr
    //   1731: ldc_w -154887
    //   1734: ixor
    //   1735: dup2
    //   1736: if_icmpge -> 1989
    //   1739: pop
    //   1740: dup2
    //   1741: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1746: bipush #111
    //   1748: isub
    //   1749: dup
    //   1750: ldc_w 65520
    //   1753: iand
    //   1754: iconst_4
    //   1755: ishr
    //   1756: swap
    //   1757: bipush #12
    //   1759: ishl
    //   1760: ior
    //   1761: dup
    //   1762: ldc 32768
    //   1764: iand
    //   1765: bipush #15
    //   1767: ishr
    //   1768: swap
    //   1769: iconst_1
    //   1770: ishl
    //   1771: ior
    //   1772: dup
    //   1773: ldc_w 65520
    //   1776: iand
    //   1777: iconst_4
    //   1778: ishr
    //   1779: swap
    //   1780: bipush #12
    //   1782: ishl
    //   1783: ior
    //   1784: bipush #85
    //   1786: isub
    //   1787: i2c
    //   1788: dup
    //   1789: dup2_x2
    //   1790: pop2
    //   1791: dup2_x2
    //   1792: dup2_x1
    //   1793: pop2
    //   1794: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1799: pop
    //   1800: ldc_w 930876811
    //   1803: ldc_w 1199231885
    //   1806: ixor
    //   1807: iconst_1
    //   1808: ior
    //   1809: ldc_w 190382345
    //   1812: iand
    //   1813: iadd
    //   1814: swap
    //   1815: goto -> 3
    //   1818: iload #34
    //   1820: ldc_w 234463729
    //   1823: ixor
    //   1824: ldc_w 2111369083
    //   1827: ixor
    //   1828: ldc_w 1666563559
    //   1831: ixor
    //   1832: ldc_w 297785541
    //   1835: iadd
    //   1836: ldc_w 1522806504
    //   1839: ixor
    //   1840: ldc_w 472377466
    //   1843: isub
    //   1844: lookupswitch default -> 1625, -2082928114 -> 2143, -1187418290 -> 342, 129314132 -> 1721, 1420367650 -> 1625
    //   1888: ldc_w -456868099
    //   1891: ldc_w -433075495
    //   1894: ishr
    //   1895: ldc_w -2146872212
    //   1898: ior
    //   1899: ldc_w -1886814596
    //   1902: iand
    //   1903: istore #34
    //   1905: goto -> 1473
    //   1908: swap
    //   1909: ldc_w 1599072483
    //   1912: ldc_w -1703966370
    //   1915: iand
    //   1916: bipush #21
    //   1918: ior
    //   1919: ldc_w 1629500477
    //   1922: iand
    //   1923: dup2
    //   1924: if_icmpge -> 2100
    //   1927: pop
    //   1928: dup2
    //   1929: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1934: bipush #66
    //   1936: ixor
    //   1937: sipush #251
    //   1940: ixor
    //   1941: sipush #159
    //   1944: ixor
    //   1945: dup
    //   1946: ldc_w 49152
    //   1949: iand
    //   1950: bipush #14
    //   1952: ishr
    //   1953: swap
    //   1954: iconst_2
    //   1955: ishl
    //   1956: ior
    //   1957: sipush #169
    //   1960: iadd
    //   1961: i2c
    //   1962: dup
    //   1963: dup2_x2
    //   1964: pop2
    //   1965: dup2_x2
    //   1966: dup2_x1
    //   1967: pop2
    //   1968: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1973: pop
    //   1974: ldc_w 1774500696
    //   1977: ldc_w -1987307462
    //   1980: iushr
    //   1981: bipush #27
    //   1983: ixor
    //   1984: iadd
    //   1985: swap
    //   1986: goto -> 1908
    //   1989: ldc_w 465855701
    //   1992: ldc_w 856761507
    //   1995: ior
    //   1996: ldc_w -498482804
    //   1999: ior
    //   2000: ldc_w -269497971
    //   2003: iand
    //   2004: istore #34
    //   2006: goto -> 1473
    //   2009: ldc_w 1907657680
    //   2012: ldc_w -842184946
    //   2015: imul
    //   2016: ldc_w 186649282
    //   2019: ior
    //   2020: ldc_w 266873799
    //   2023: iand
    //   2024: istore #34
    //   2026: goto -> 1818
    //   2029: ldc_w -754842762
    //   2032: ldc_w 1521301909
    //   2035: iushr
    //   2036: ldc_w -1512058560
    //   2039: ior
    //   2040: ldc_w -1512047126
    //   2043: iand
    //   2044: istore #34
    //   2046: goto -> 1473
    //   2049: iload #34
    //   2051: ldc_w 2108924356
    //   2054: iadd
    //   2055: ldc_w 1656384291
    //   2058: ixor
    //   2059: ldc_w 1133714332
    //   2062: isub
    //   2063: ldc_w 2065018246
    //   2066: iadd
    //   2067: ldc_w 440232097
    //   2070: iadd
    //   2071: ldc_w 245246419
    //   2074: ixor
    //   2075: lookupswitch default -> 1335, -1891102080 -> 1335, 423533530 -> 15
    //   2100: pop2
    //   2101: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2106: iload #13
    //   2108: iload #15
    //   2110: iconst_2
    //   2111: idiv
    //   2112: iadd
    //   2113: i2d
    //   2114: dload #23
    //   2116: ldc2_w 2.0
    //   2119: ddiv
    //   2120: dsub
    //   2121: iload #14
    //   2123: iload #16
    //   2125: iconst_2
    //   2126: idiv
    //   2127: iadd
    //   2128: bipush #10
    //   2130: isub
    //   2131: i2d
    //   2132: aload #22
    //   2134: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   2139: pop2
    //   2140: goto -> 1114
    //   2143: swap
    //   2144: ldc_w -1687913186
    //   2147: ldc_w 430288058
    //   2150: dup
    //   2151: ishr
    //   2152: ishr
    //   2153: ldc_w -26373647
    //   2156: ixor
    //   2157: dup2
    //   2158: if_icmpge -> 1247
    //   2161: pop
    //   2162: dup2
    //   2163: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2168: sipush #129
    //   2171: iadd
    //   2172: dup
    //   2173: ldc_w 65532
    //   2176: iand
    //   2177: iconst_2
    //   2178: ishr
    //   2179: swap
    //   2180: bipush #14
    //   2182: ishl
    //   2183: ior
    //   2184: sipush #231
    //   2187: ixor
    //   2188: sipush #131
    //   2191: isub
    //   2192: dup
    //   2193: ldc 32768
    //   2195: iand
    //   2196: bipush #15
    //   2198: ishr
    //   2199: swap
    //   2200: iconst_1
    //   2201: ishl
    //   2202: ior
    //   2203: i2c
    //   2204: dup
    //   2205: dup2_x2
    //   2206: pop2
    //   2207: dup2_x2
    //   2208: dup2_x1
    //   2209: pop2
    //   2210: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2215: pop
    //   2216: ldc_w -1055444224
    //   2219: ldc_w 2063833470
    //   2222: dup2
    //   2223: isub
    //   2224: ior
    //   2225: iadd
    //   2226: ldc_w 1076546815
    //   2229: ixor
    //   2230: iadd
    //   2231: swap
    //   2232: goto -> 114
    //   2235: iload #34
    //   2237: ldc_w 423425492
    //   2240: isub
    //   2241: ldc_w 1321977058
    //   2244: ixor
    //   2245: ldc_w 1190019184
    //   2248: iadd
    //   2249: ldc_w 573062902
    //   2252: ixor
    //   2253: ldc_w 1893462243
    //   2256: isub
    //   2257: ldc_w 1830432370
    //   2260: ixor
    //   2261: lookupswitch default -> 1540, 15571331 -> 1540, 1936635143 -> 251
  }
  
  public boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 644
    //   3: ldc_w 1451452300
    //   6: ldc_w -787796447
    //   9: swap
    //   10: ixor
    //   11: ldc_w 5051016
    //   14: ior
    //   15: ldc_w 955062954
    //   18: iand
    //   19: istore #30
    //   21: goto -> 40
    //   24: ldc_w -436194000
    //   27: ldc_w -604103677
    //   30: ior
    //   31: ldc_w 704501670
    //   34: ixor
    //   35: istore #30
    //   37: goto -> 40
    //   40: iload #30
    //   42: ldc_w 732269366
    //   45: ixor
    //   46: ldc_w 671228958
    //   49: isub
    //   50: ldc_w 1950856246
    //   53: iadd
    //   54: ldc_w 1486648177
    //   57: iadd
    //   58: ldc_w 598573542
    //   61: isub
    //   62: ldc_w 895392729
    //   65: isub
    //   66: lookupswitch default -> 553, 151387130 -> 588, 1232881517 -> 675, 1475621287 -> 553, 2000582504 -> 108
    //   108: aload_0
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   114: bipush #20
    //   116: iadd
    //   117: istore #17
    //   119: iload #8
    //   121: bipush #19
    //   123: iadd
    //   124: istore #18
    //   126: iload #18
    //   128: bipush #30
    //   130: iadd
    //   131: bipush #15
    //   133: iadd
    //   134: istore #19
    //   136: iload #5
    //   138: bipush #40
    //   140: isub
    //   141: istore #20
    //   143: iload #9
    //   145: iload #19
    //   147: iload #8
    //   149: isub
    //   150: isub
    //   151: bipush #60
    //   153: isub
    //   154: istore #21
    //   156: aload_0
    //   157: iload_3
    //   158: i2d
    //   159: iload #4
    //   161: i2d
    //   162: iload #17
    //   164: iload #19
    //   166: iload #20
    //   168: iload #21
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   175: ifeq -> 652
    //   178: aload_0
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   184: iconst_3
    //   185: imul
    //   186: istore #22
    //   188: iload_3
    //   189: iload #17
    //   191: isub
    //   192: iconst_5
    //   193: isub
    //   194: istore #23
    //   196: iload #4
    //   198: iload #19
    //   200: isub
    //   201: iconst_5
    //   202: isub
    //   203: istore #24
    //   205: iload #23
    //   207: sipush #200
    //   210: idiv
    //   211: istore #25
    //   213: iload #24
    //   215: bipush #40
    //   217: idiv
    //   218: istore #26
    //   220: iload #25
    //   222: iflt -> 652
    //   225: iload #25
    //   227: iconst_3
    //   228: if_icmpge -> 652
    //   231: iload #22
    //   233: iload #26
    //   235: iconst_3
    //   236: imul
    //   237: iadd
    //   238: iload #25
    //   240: iadd
    //   241: istore #27
    //   243: iload #27
    //   245: iflt -> 652
    //   248: iload #27
    //   250: aload_0
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   256: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   261: if_icmpge -> 652
    //   264: iload #25
    //   266: sipush #200
    //   269: imul
    //   270: istore #28
    //   272: iload #26
    //   274: bipush #40
    //   276: imul
    //   277: istore #29
    //   279: iload #23
    //   281: iload #28
    //   283: if_icmplt -> 652
    //   286: iload #23
    //   288: iload #28
    //   290: sipush #190
    //   293: iadd
    //   294: if_icmpgt -> 652
    //   297: iload #24
    //   299: iload #29
    //   301: if_icmplt -> 652
    //   304: iload #24
    //   306: iload #29
    //   308: bipush #30
    //   310: iadd
    //   311: if_icmpgt -> 652
    //   314: aload_0
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   320: aload_0
    //   321: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   326: iload #27
    //   328: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   333: checkcast sq
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   341: iconst_1
    //   342: ireturn
    //   343: aload_0
    //   344: aload_1
    //   345: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   350: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   355: istore_3
    //   356: aload_0
    //   357: aload_1
    //   358: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   363: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   368: istore #4
    //   370: aload_0
    //   371: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   376: istore #5
    //   378: aload_0
    //   379: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   384: istore #6
    //   386: aload_0
    //   387: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   392: istore #7
    //   394: aload_0
    //   395: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   400: iload #7
    //   402: iadd
    //   403: iconst_1
    //   404: iadd
    //   405: istore #8
    //   407: iload #6
    //   409: iload #7
    //   411: isub
    //   412: iconst_1
    //   413: isub
    //   414: istore #9
    //   416: iload #8
    //   418: iload #9
    //   420: iadd
    //   421: bipush #45
    //   423: isub
    //   424: istore #10
    //   426: bipush #80
    //   428: istore #11
    //   430: bipush #30
    //   432: istore #12
    //   434: aload_0
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   440: iload #5
    //   442: iadd
    //   443: iload #11
    //   445: isub
    //   446: bipush #20
    //   448: isub
    //   449: istore #13
    //   451: iload #13
    //   453: iload #11
    //   455: isub
    //   456: bipush #10
    //   458: isub
    //   459: istore #14
    //   461: iload #14
    //   463: iload #11
    //   465: isub
    //   466: bipush #10
    //   468: isub
    //   469: istore #15
    //   471: iload #15
    //   473: iload #11
    //   475: isub
    //   476: bipush #10
    //   478: isub
    //   479: istore #16
    //   481: aload_0
    //   482: iload_3
    //   483: i2d
    //   484: iload #4
    //   486: i2d
    //   487: iload #13
    //   489: iload #10
    //   491: iload #11
    //   493: iload #12
    //   495: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   500: ifeq -> 537
    //   503: aload_0
    //   504: <illegal opcode> JNT : (Ljava/lang/Object;)Lfy;
    //   509: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   514: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   519: checkcast fa
    //   522: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   527: checkcast vp
    //   530: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   535: iconst_1
    //   536: ireturn
    //   537: ldc_w -673376114
    //   540: ldc_w 939722169
    //   543: isub
    //   544: ldc_w 156209107
    //   547: ixor
    //   548: istore #30
    //   550: goto -> 40
    //   553: aload_0
    //   554: iload_3
    //   555: i2d
    //   556: iload #4
    //   558: i2d
    //   559: iload #15
    //   561: iload #10
    //   563: iload #11
    //   565: iload #12
    //   567: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   572: ifeq -> 24
    //   575: aload_0
    //   576: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   581: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   586: iconst_1
    //   587: ireturn
    //   588: aload_0
    //   589: iload_3
    //   590: i2d
    //   591: iload #4
    //   593: i2d
    //   594: iload #14
    //   596: iload #10
    //   598: iload #11
    //   600: iload #12
    //   602: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   607: ifeq -> 661
    //   610: aload_0
    //   611: <illegal opcode> JNT : (Ljava/lang/Object;)Lfy;
    //   616: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   621: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   626: checkcast fa
    //   629: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   634: checkcast vp
    //   637: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   642: iconst_1
    //   643: ireturn
    //   644: ldc_w 724088354
    //   647: istore #30
    //   649: goto -> 343
    //   652: aload_0
    //   653: aload_1
    //   654: iload_2
    //   655: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)Z
    //   660: ireturn
    //   661: ldc_w 578410297
    //   664: dup
    //   665: ior
    //   666: ldc_w 96606162
    //   669: ixor
    //   670: istore #30
    //   672: goto -> 40
    //   675: aload_0
    //   676: iload_3
    //   677: i2d
    //   678: iload #4
    //   680: i2d
    //   681: iload #16
    //   683: iload #10
    //   685: iload #11
    //   687: iload #12
    //   689: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   694: ifeq -> 3
    //   697: aload_0
    //   698: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   703: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   708: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   713: iconst_1
    //   714: ireturn
  }
  
  public boolean method_25401(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4) {
    // Byte code:
    //   0: goto -> 19
    //   3: ldc_w 2022519113
    //   6: dup
    //   7: dup_x1
    //   8: ior
    //   9: isub
    //   10: ldc_w 96993875
    //   13: ixor
    //   14: istore #21
    //   16: goto -> 43
    //   19: ldc_w -1327717200
    //   22: istore #21
    //   24: goto -> 142
    //   27: ldc_w -415394694
    //   30: ldc_w -358730899
    //   33: iushr
    //   34: ldc_w 1218920133
    //   37: ixor
    //   38: istore #21
    //   40: goto -> 43
    //   43: iload #21
    //   45: ldc_w 354107973
    //   48: isub
    //   49: ldc_w 1611809155
    //   52: ixor
    //   53: ldc_w 34764956
    //   56: ixor
    //   57: ldc_w 73710696
    //   60: ixor
    //   61: ldc_w 1364452412
    //   64: iadd
    //   65: ldc_w 1522984822
    //   68: ixor
    //   69: lookupswitch default -> 140, -1294283069 -> 140, -34422087 -> 109
    //   96: aload_0
    //   97: dload_1
    //   98: dload_3
    //   99: dload #5
    //   101: dload #7
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Z
    //   108: ireturn
    //   109: dload #7
    //   111: dconst_0
    //   112: dcmpg
    //   113: ifge -> 3
    //   116: aload_0
    //   117: iload #20
    //   119: aload_0
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   125: iconst_1
    //   126: iadd
    //   127: <illegal opcode> JNT : (II)I
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   137: goto -> 3
    //   140: iconst_1
    //   141: ireturn
    //   142: aload_0
    //   143: dload_1
    //   144: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   149: i2d
    //   150: dstore_1
    //   151: aload_0
    //   152: dload_3
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   158: i2d
    //   159: dstore_3
    //   160: aload_0
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   166: istore #9
    //   168: aload_0
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   174: istore #10
    //   176: aload_0
    //   177: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   182: istore #11
    //   184: aload_0
    //   185: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   190: iload #11
    //   192: iadd
    //   193: iconst_1
    //   194: iadd
    //   195: istore #12
    //   197: iload #10
    //   199: iload #11
    //   201: isub
    //   202: iconst_1
    //   203: isub
    //   204: istore #13
    //   206: iload #12
    //   208: bipush #19
    //   210: iadd
    //   211: istore #14
    //   213: aload_0
    //   214: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   219: bipush #20
    //   221: iadd
    //   222: istore #15
    //   224: iload #14
    //   226: bipush #30
    //   228: iadd
    //   229: bipush #15
    //   231: iadd
    //   232: istore #16
    //   234: iload #9
    //   236: bipush #40
    //   238: isub
    //   239: istore #17
    //   241: iload #13
    //   243: iload #16
    //   245: iload #12
    //   247: isub
    //   248: isub
    //   249: bipush #60
    //   251: isub
    //   252: istore #18
    //   254: aload_0
    //   255: dload_1
    //   256: dload_3
    //   257: iload #15
    //   259: iload #16
    //   261: iload #17
    //   263: iload #18
    //   265: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   270: ifeq -> 96
    //   273: aload_0
    //   274: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   279: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   284: i2d
    //   285: ldc2_w 3.0
    //   288: ddiv
    //   289: <illegal opcode> JNT : (D)D
    //   294: d2i
    //   295: istore #19
    //   297: iconst_0
    //   298: iload #19
    //   300: bipush #10
    //   302: isub
    //   303: <illegal opcode> JNT : (II)I
    //   308: istore #20
    //   310: dload #7
    //   312: dconst_0
    //   313: dcmpl
    //   314: ifle -> 27
    //   317: aload_0
    //   318: iconst_0
    //   319: aload_0
    //   320: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   325: iconst_1
    //   326: isub
    //   327: <illegal opcode> JNT : (II)I
    //   332: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   337: goto -> 3
  }
  
  public boolean method_25404(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 214
    //   3: aload_1
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: sipush #256
    //   12: if_icmpne -> 172
    //   15: aload_0
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;)Lfy;
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   26: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   31: checkcast fa
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   39: checkcast vp
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   47: iconst_1
    //   48: ireturn
    //   49: aload_0
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   55: aload_1
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   61: ifeq -> 189
    //   64: iconst_1
    //   65: ireturn
    //   66: aload_1
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   72: sipush #257
    //   75: if_icmpne -> 221
    //   78: aload_0
    //   79: <illegal opcode> JNT : (Ljava/lang/Object;)Lfy;
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   89: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   94: checkcast fa
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   102: checkcast vp
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   110: iconst_1
    //   111: ireturn
    //   112: iload_2
    //   113: ldc_w 1390026262
    //   116: iadd
    //   117: ldc_w 805053284
    //   120: iadd
    //   121: ldc_w 861015576
    //   124: ixor
    //   125: ldc_w 450936757
    //   128: ixor
    //   129: ldc_w 500076755
    //   132: isub
    //   133: ldc_w 1347127961
    //   136: ixor
    //   137: lookupswitch default -> 66, 64554279 -> 49, 554640320 -> 66, 693841767 -> 206
    //   172: ldc_w -1128119657
    //   175: dup
    //   176: iushr
    //   177: ldc_w -704819326
    //   180: ior
    //   181: ldc_w -167817278
    //   184: iand
    //   185: istore_2
    //   186: goto -> 112
    //   189: ldc_w 394974375
    //   192: dup
    //   193: ixor
    //   194: ldc_w 600525319
    //   197: ior
    //   198: ldc_w -1343521257
    //   201: iand
    //   202: istore_2
    //   203: goto -> 112
    //   206: aload_0
    //   207: aload_1
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   213: ireturn
    //   214: ldc_w 437610678
    //   217: istore_2
    //   218: goto -> 3
    //   221: ldc_w 1075329246
    //   224: dup
    //   225: ixor
    //   226: ldc_w 1016546818
    //   229: ixor
    //   230: istore_2
    //   231: goto -> 112
  }
  
  public boolean method_25400(class_11905 paramclass_11905) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   12: aload_1
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   18: ireturn
  }
  
  public void pxv() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 74
    //   6: aload_0
    //   7: iconst_0
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   13: return
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   30: astore_1
    //   31: aload_0
    //   32: <illegal opcode> JNT : ()Ljava/util/List;
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   42: aload_1
    //   43: <illegal opcode> test : (Ljava/lang/String;)Ljava/util/function/Predicate;
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   53: <illegal opcode> JNT : ()Ljava/util/stream/Collector;
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   63: checkcast java/util/List
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/List;)V
    //   71: goto -> 6
    //   74: aload_0
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   90: ifeq -> 14
    //   93: aload_0
    //   94: <illegal opcode> JNT : ()Ljava/util/List;
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   104: checkcast java/util/ArrayList
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/List;)V
    //   112: goto -> 6
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1191
    //   3: pop
    //   4: goto -> 724
    //   7: if_icmpge -> 472
    //   10: goto -> 21
    //   13: dup2
    //   14: goto -> 454
    //   17: ior
    //   18: goto -> 808
    //   21: pop
    //   22: goto -> 45
    //   25: dup
    //   26: goto -> 248
    //   29: iand
    //   30: goto -> 551
    //   33: isub
    //   34: goto -> 1009
    //   37: iconst_5
    //   38: goto -> 1172
    //   41: isub
    //   42: goto -> 157
    //   45: dup2
    //   46: invokevirtual charAt : (I)C
    //   49: goto -> 444
    //   52: aload_3
    //   53: iconst_0
    //   54: aaload
    //   55: checkcast java/lang/Integer
    //   58: invokevirtual intValue : ()I
    //   61: istore #4
    //   63: aload_3
    //   64: iconst_1
    //   65: aaload
    //   66: checkcast java/lang/String
    //   69: new java/lang/StringBuilder
    //   72: dup
    //   73: dup2_x1
    //   74: pop2
    //   75: invokespecial <init> : (Ljava/lang/String;)V
    //   78: ldc_w 248811691
    //   81: goto -> 911
    //   84: dup
    //   85: dup2_x2
    //   86: pop2
    //   87: dup2_x2
    //   88: dup2_x1
    //   89: pop2
    //   90: invokevirtual setCharAt : (IC)V
    //   93: goto -> 772
    //   96: ixor
    //   97: goto -> 1239
    //   100: dup
    //   101: ldc_w 63488
    //   104: goto -> 1166
    //   107: swap
    //   108: aastore
    //   109: goto -> 1228
    //   112: swap
    //   113: dup
    //   114: invokevirtual length : ()I
    //   117: swap
    //   118: dup_x2
    //   119: pop
    //   120: goto -> 13
    //   123: bipush #107
    //   125: goto -> 332
    //   128: ixor
    //   129: goto -> 731
    //   132: aload_0
    //   133: aload #7
    //   135: aload #6
    //   137: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   140: goto -> 1134
    //   143: ldc_w 121482400
    //   146: goto -> 1001
    //   149: ixor
    //   150: goto -> 767
    //   153: i2c
    //   154: goto -> 1179
    //   157: ldc_w 1263623288
    //   160: goto -> 259
    //   163: ishl
    //   164: ior
    //   165: goto -> 1300
    //   168: ldc_w 1172754529
    //   171: goto -> 828
    //   174: ldc_w -1836838911
    //   177: iand
    //   178: goto -> 1220
    //   181: isub
    //   182: goto -> 961
    //   185: ldc_w 1995529199
    //   188: goto -> 899
    //   191: ixor
    //   192: goto -> 25
    //   195: bipush #115
    //   197: goto -> 1046
    //   200: ishl
    //   201: goto -> 17
    //   204: aload_0
    //   205: aload #7
    //   207: aload #5
    //   209: aload #6
    //   211: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   214: goto -> 1134
    //   217: ixor
    //   218: goto -> 948
    //   221: ishl
    //   222: ior
    //   223: goto -> 615
    //   226: sipush #181
    //   229: goto -> 1118
    //   232: dup
    //   233: dup2_x2
    //   234: pop2
    //   235: dup2_x2
    //   236: dup2_x1
    //   237: pop2
    //   238: invokevirtual setCharAt : (IC)V
    //   241: goto -> 562
    //   244: iand
    //   245: goto -> 287
    //   248: ldc 32768
    //   250: goto -> 244
    //   253: ldc_w 734230952
    //   256: goto -> 96
    //   259: isub
    //   260: goto -> 776
    //   263: ldc_w 1949275535
    //   266: goto -> 279
    //   269: ldc_w 667756907
    //   272: goto -> 181
    //   275: dup2
    //   276: goto -> 7
    //   279: isub
    //   280: goto -> 1150
    //   283: iadd
    //   284: goto -> 123
    //   287: bipush #15
    //   289: goto -> 977
    //   292: bipush #53
    //   294: goto -> 997
    //   297: ixor
    //   298: goto -> 1090
    //   301: sipush #219
    //   304: ixor
    //   305: goto -> 688
    //   308: ixor
    //   309: goto -> 450
    //   312: ldc_w 150970210
    //   315: goto -> 578
    //   318: isub
    //   319: goto -> 814
    //   322: sipush #178
    //   325: goto -> 983
    //   328: isub
    //   329: goto -> 269
    //   332: ixor
    //   333: goto -> 153
    //   336: ldc_w 976246788
    //   339: goto -> 582
    //   342: astore_0
    //   343: new java/lang/invoke/MutableCallSite
    //   346: dup
    //   347: aload_0
    //   348: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   351: areturn
    //   352: ldc_w 1792469009
    //   355: goto -> 1205
    //   358: dup
    //   359: dup_x1
    //   360: goto -> 745
    //   363: ldc_w 1172754528
    //   366: goto -> 1130
    //   369: iadd
    //   370: goto -> 1050
    //   373: ishl
    //   374: goto -> 824
    //   377: ldc_w 2003300291
    //   380: goto -> 590
    //   383: isub
    //   384: goto -> 253
    //   387: ldc_w 692961855
    //   390: goto -> 903
    //   393: lookupswitch default -> 604, 28641224 -> 705, 126541100 -> 132, 485624086 -> 204, 597270585 -> 886, 1507019162 -> 204
    //   444: bipush #121
    //   446: ixor
    //   447: goto -> 954
    //   450: iadd
    //   451: goto -> 782
    //   454: if_icmpge -> 1264
    //   457: goto -> 673
    //   460: ldc_w 222885222
    //   463: goto -> 1075
    //   466: ldc_w 924970476
    //   469: goto -> 1104
    //   472: pop2
    //   473: invokevirtual toString : ()Ljava/lang/String;
    //   476: ldc ga
    //   478: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   481: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   484: astore #6
    //   486: aload_3
    //   487: iconst_3
    //   488: aaload
    //   489: checkcast java/lang/String
    //   492: new java/lang/StringBuilder
    //   495: dup
    //   496: dup2_x1
    //   497: pop2
    //   498: invokespecial <init> : (Ljava/lang/String;)V
    //   501: ldc_w 1393760473
    //   504: goto -> 460
    //   507: bipush #25
    //   509: goto -> 191
    //   512: ldc_w -865836728
    //   515: goto -> 358
    //   518: sipush #185
    //   521: goto -> 318
    //   524: iand
    //   525: iconst_0
    //   526: goto -> 1029
    //   529: ldc_w 924970476
    //   532: goto -> 789
    //   535: sipush #186
    //   538: isub
    //   539: goto -> 322
    //   542: iand
    //   543: goto -> 37
    //   546: ldc 65504
    //   548: goto -> 542
    //   551: iconst_5
    //   552: goto -> 923
    //   555: dup2
    //   556: invokevirtual charAt : (I)C
    //   559: goto -> 967
    //   562: pop
    //   563: goto -> 512
    //   566: pop
    //   567: goto -> 363
    //   570: ixor
    //   571: goto -> 874
    //   574: ixor
    //   575: goto -> 507
    //   578: isub
    //   579: goto -> 352
    //   582: iand
    //   583: goto -> 112
    //   586: ishr
    //   587: goto -> 168
    //   590: iand
    //   591: goto -> 1194
    //   594: dup
    //   595: goto -> 1288
    //   598: ishr
    //   599: swap
    //   600: iconst_5
    //   601: goto -> 221
    //   604: new java/lang/UnsupportedOperationException
    //   607: dup
    //   608: ldc_w 'Unsupported handle type!'
    //   611: invokespecial <init> : (Ljava/lang/String;)V
    //   614: athrow
    //   615: sipush #160
    //   618: iadd
    //   619: goto -> 301
    //   622: pop2
    //   623: invokevirtual toString : ()Ljava/lang/String;
    //   626: astore #5
    //   628: aload_3
    //   629: iconst_2
    //   630: aaload
    //   631: checkcast java/lang/String
    //   634: new java/lang/StringBuilder
    //   637: dup
    //   638: dup2_x1
    //   639: pop2
    //   640: invokespecial <init> : (Ljava/lang/String;)V
    //   643: ldc_w -242811494
    //   646: goto -> 594
    //   649: sipush #201
    //   652: goto -> 1224
    //   655: isub
    //   656: goto -> 263
    //   659: isub
    //   660: goto -> 757
    //   663: ior
    //   664: goto -> 377
    //   667: ldc_w 1089234382
    //   670: goto -> 1260
    //   673: pop
    //   674: goto -> 555
    //   677: i2c
    //   678: goto -> 232
    //   681: dup
    //   682: ldc_w 65535
    //   685: goto -> 1313
    //   688: dup
    //   689: ldc 57344
    //   691: goto -> 1036
    //   694: ixor
    //   695: goto -> 880
    //   698: dup
    //   699: ifnonnull -> 1134
    //   702: goto -> 934
    //   705: aload_0
    //   706: aload #7
    //   708: aload #5
    //   710: aload #6
    //   712: ldc ga
    //   714: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   717: goto -> 1134
    //   720: dup2
    //   721: goto -> 843
    //   724: dup2
    //   725: invokevirtual charAt : (I)C
    //   728: goto -> 535
    //   731: ldc_w 922136151
    //   734: goto -> 785
    //   737: iadd
    //   738: goto -> 754
    //   741: iconst_0
    //   742: goto -> 973
    //   745: imul
    //   746: ixor
    //   747: goto -> 1056
    //   750: iadd
    //   751: goto -> 312
    //   754: goto -> 112
    //   757: ldc_w 1949275535
    //   760: goto -> 328
    //   763: iconst_0
    //   764: goto -> 663
    //   767: bipush #22
    //   769: goto -> 574
    //   772: pop
    //   773: goto -> 942
    //   776: ldc_w 682841859
    //   779: goto -> 570
    //   782: goto -> 856
    //   785: ixor
    //   786: goto -> 143
    //   789: isub
    //   790: goto -> 667
    //   793: ishl
    //   794: ior
    //   795: goto -> 1099
    //   798: ldc_w 720373951
    //   801: goto -> 804
    //   804: ixor
    //   805: goto -> 185
    //   808: sipush #215
    //   811: goto -> 283
    //   814: sipush #149
    //   817: goto -> 369
    //   820: aaload
    //   821: goto -> 698
    //   824: ior
    //   825: goto -> 195
    //   828: ixor
    //   829: goto -> 737
    //   832: ldc_w 1875599448
    //   835: goto -> 1235
    //   838: ishl
    //   839: ior
    //   840: goto -> 100
    //   843: if_icmpge -> 622
    //   846: goto -> 3
    //   849: sipush #211
    //   852: ixor
    //   853: goto -> 677
    //   856: swap
    //   857: dup
    //   858: invokevirtual length : ()I
    //   861: swap
    //   862: dup_x2
    //   863: pop
    //   864: goto -> 720
    //   867: ishr
    //   868: swap
    //   869: bipush #16
    //   871: goto -> 838
    //   874: ldc_w 660149370
    //   877: goto -> 750
    //   880: ldc_w 314886208
    //   883: goto -> 308
    //   886: aload_0
    //   887: aload #7
    //   889: aload #5
    //   891: aload #6
    //   893: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   896: goto -> 1134
    //   899: ixor
    //   900: goto -> 1214
    //   903: ixor
    //   904: goto -> 1108
    //   907: isub
    //   908: goto -> 529
    //   911: ldc_w 219159569
    //   914: goto -> 930
    //   917: ldc_w 1089234382
    //   920: goto -> 1284
    //   923: ishr
    //   924: swap
    //   925: bipush #11
    //   927: goto -> 373
    //   930: iadd
    //   931: goto -> 1245
    //   934: pop
    //   935: goto -> 52
    //   938: ixor
    //   939: goto -> 832
    //   942: ldc_w -1966186063
    //   945: goto -> 987
    //   948: ldc_w 1605442468
    //   951: goto -> 655
    //   954: dup
    //   955: ldc_w 65535
    //   958: goto -> 524
    //   961: ldc_w 734230952
    //   964: goto -> 128
    //   967: bipush #80
    //   969: iadd
    //   970: goto -> 292
    //   973: ior
    //   974: goto -> 336
    //   977: ishr
    //   978: swap
    //   979: iconst_1
    //   980: goto -> 1042
    //   983: ixor
    //   984: goto -> 1025
    //   987: ldc_w -1744131600
    //   990: goto -> 694
    //   993: i2c
    //   994: goto -> 84
    //   997: ixor
    //   998: goto -> 1079
    //   1001: isub
    //   1002: goto -> 466
    //   1005: iadd
    //   1006: goto -> 518
    //   1009: ldc_w 1321592872
    //   1012: goto -> 1162
    //   1015: dup
    //   1016: goto -> 546
    //   1019: ldc_w 287060548
    //   1022: goto -> 33
    //   1025: dup
    //   1026: goto -> 1255
    //   1029: ishr
    //   1030: swap
    //   1031: bipush #16
    //   1033: goto -> 793
    //   1036: iand
    //   1037: bipush #13
    //   1039: goto -> 1307
    //   1042: ishl
    //   1043: goto -> 1114
    //   1046: iadd
    //   1047: goto -> 649
    //   1050: sipush #196
    //   1053: goto -> 1251
    //   1056: iconst_1
    //   1057: ior
    //   1058: goto -> 174
    //   1061: aload_3
    //   1062: iconst_4
    //   1063: aaload
    //   1064: checkcast java/lang/Integer
    //   1067: invokevirtual intValue : ()I
    //   1070: istore #10
    //   1072: goto -> 1122
    //   1075: isub
    //   1076: goto -> 741
    //   1079: bipush #29
    //   1081: goto -> 1005
    //   1084: ldc_w 692961855
    //   1087: goto -> 938
    //   1090: ldc_w 121482400
    //   1093: goto -> 907
    //   1096: goto -> 1194
    //   1099: iconst_3
    //   1100: ixor
    //   1101: goto -> 681
    //   1104: isub
    //   1105: goto -> 917
    //   1108: ldc_w 1875599448
    //   1111: goto -> 217
    //   1114: ior
    //   1115: goto -> 1156
    //   1118: ixor
    //   1119: goto -> 1015
    //   1122: getstatic ga.qwg : [Ljava/lang/invoke/MethodHandle;
    //   1125: iload #10
    //   1127: goto -> 1084
    //   1130: dup
    //   1131: goto -> 586
    //   1134: dup
    //   1135: getstatic ga.qwg : [Ljava/lang/invoke/MethodHandle;
    //   1138: swap
    //   1139: iload #10
    //   1141: goto -> 387
    //   1144: ldc_w 1605442468
    //   1147: goto -> 659
    //   1150: ldc_w 667756907
    //   1153: goto -> 383
    //   1156: sipush #133
    //   1159: goto -> 1296
    //   1162: iadd
    //   1163: goto -> 798
    //   1166: iand
    //   1167: bipush #11
    //   1169: goto -> 598
    //   1172: ishr
    //   1173: swap
    //   1174: bipush #11
    //   1176: goto -> 200
    //   1179: dup
    //   1180: dup2_x2
    //   1181: pop2
    //   1182: dup2_x2
    //   1183: dup2_x1
    //   1184: pop2
    //   1185: invokevirtual setCharAt : (IC)V
    //   1188: goto -> 566
    //   1191: goto -> 1061
    //   1194: swap
    //   1195: dup
    //   1196: invokevirtual length : ()I
    //   1199: swap
    //   1200: dup_x2
    //   1201: pop
    //   1202: goto -> 275
    //   1205: iadd
    //   1206: goto -> 393
    //   1209: bipush #71
    //   1211: goto -> 149
    //   1214: ldc_w 1735441560
    //   1217: goto -> 41
    //   1220: iadd
    //   1221: goto -> 1096
    //   1224: isub
    //   1225: goto -> 1209
    //   1228: aload_2
    //   1229: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1232: goto -> 342
    //   1235: ixor
    //   1236: goto -> 1144
    //   1239: ldc_w 922136151
    //   1242: goto -> 297
    //   1245: ldc_w 467971260
    //   1248: goto -> 1292
    //   1251: iadd
    //   1252: goto -> 226
    //   1255: ldc 65504
    //   1257: goto -> 29
    //   1260: ixor
    //   1261: goto -> 107
    //   1264: pop2
    //   1265: invokevirtual toString : ()Ljava/lang/String;
    //   1268: iconst_0
    //   1269: ldc ga
    //   1271: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1274: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1277: astore #7
    //   1279: iload #4
    //   1281: goto -> 1019
    //   1284: ixor
    //   1285: goto -> 820
    //   1288: ixor
    //   1289: goto -> 763
    //   1292: ixor
    //   1293: goto -> 856
    //   1296: iadd
    //   1297: goto -> 993
    //   1300: sipush #239
    //   1303: ixor
    //   1304: goto -> 849
    //   1307: ishr
    //   1308: swap
    //   1309: iconst_3
    //   1310: goto -> 163
    //   1313: iand
    //   1314: iconst_0
    //   1315: goto -> 867
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 165
    //   3: getstatic ga.qwg : [Ljava/lang/invoke/MethodHandle;
    //   6: iload #10
    //   8: goto -> 743
    //   11: swap
    //   12: bipush #14
    //   14: ishl
    //   15: ior
    //   16: goto -> 888
    //   19: isub
    //   20: goto -> 1208
    //   23: ldc_w 563779869
    //   26: goto -> 161
    //   29: pop
    //   30: goto -> 788
    //   33: ldc_w 1389899149
    //   36: goto -> 749
    //   39: sipush #177
    //   42: goto -> 330
    //   45: swap
    //   46: dup
    //   47: invokevirtual length : ()I
    //   50: swap
    //   51: dup_x2
    //   52: pop
    //   53: goto -> 456
    //   56: dup
    //   57: dup2_x2
    //   58: pop2
    //   59: dup2_x2
    //   60: dup2_x1
    //   61: pop2
    //   62: invokevirtual setCharAt : (IC)V
    //   65: goto -> 1366
    //   68: ldc_w 65520
    //   71: goto -> 557
    //   74: isub
    //   75: goto -> 202
    //   78: dup
    //   79: getstatic ga.qwg : [Ljava/lang/invoke/MethodHandle;
    //   82: swap
    //   83: iload #10
    //   85: goto -> 565
    //   88: iadd
    //   89: goto -> 978
    //   92: ishl
    //   93: goto -> 524
    //   96: new java/lang/UnsupportedOperationException
    //   99: dup
    //   100: ldc_w 'Unsupported handle type!'
    //   103: invokespecial <init> : (Ljava/lang/String;)V
    //   106: athrow
    //   107: ishl
    //   108: goto -> 1172
    //   111: dup
    //   112: dup2_x2
    //   113: pop2
    //   114: dup2_x2
    //   115: dup2_x1
    //   116: pop2
    //   117: invokevirtual setCharAt : (IC)V
    //   120: goto -> 29
    //   123: ldc_w 805417170
    //   126: goto -> 215
    //   129: sipush #146
    //   132: goto -> 678
    //   135: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   138: goto -> 735
    //   141: ishl
    //   142: ior
    //   143: goto -> 280
    //   146: ixor
    //   147: goto -> 535
    //   150: iadd
    //   151: goto -> 1311
    //   154: dup2
    //   155: invokevirtual charAt : (I)C
    //   158: goto -> 1295
    //   161: ixor
    //   162: goto -> 1202
    //   165: goto -> 926
    //   168: ldc_w -1567646809
    //   171: goto -> 192
    //   174: isub
    //   175: goto -> 381
    //   178: iadd
    //   179: goto -> 988
    //   182: sipush #216
    //   185: goto -> 326
    //   188: ixor
    //   189: goto -> 342
    //   192: ldc_w 1457851460
    //   195: goto -> 1268
    //   198: isub
    //   199: goto -> 1234
    //   202: swap
    //   203: aastore
    //   204: goto -> 728
    //   207: ixor
    //   208: goto -> 1242
    //   211: iconst_0
    //   212: goto -> 1226
    //   215: iand
    //   216: goto -> 45
    //   219: iadd
    //   220: goto -> 794
    //   223: ldc_w 669534960
    //   226: goto -> 1058
    //   229: ishl
    //   230: ior
    //   231: goto -> 1117
    //   234: ixor
    //   235: goto -> 627
    //   238: if_icmpge -> 415
    //   241: goto -> 352
    //   244: sipush #180
    //   247: goto -> 178
    //   250: ixor
    //   251: goto -> 260
    //   254: ldc_w 1945494008
    //   257: goto -> 760
    //   260: bipush #9
    //   262: goto -> 219
    //   265: ishl
    //   266: goto -> 561
    //   269: dup2_x2
    //   270: pop2
    //   271: dup2_x2
    //   272: dup2_x1
    //   273: pop2
    //   274: invokevirtual setCharAt : (IC)V
    //   277: goto -> 1146
    //   280: bipush #104
    //   282: iadd
    //   283: goto -> 753
    //   286: ixor
    //   287: goto -> 307
    //   290: ldc_w 1056084480
    //   293: goto -> 1285
    //   296: dup
    //   297: ldc_w 65408
    //   300: goto -> 844
    //   303: ixor
    //   304: goto -> 1069
    //   307: swap
    //   308: dup
    //   309: invokevirtual length : ()I
    //   312: swap
    //   313: dup_x2
    //   314: pop
    //   315: goto -> 1109
    //   318: iadd
    //   319: goto -> 446
    //   322: ixor
    //   323: goto -> 1360
    //   326: ixor
    //   327: goto -> 129
    //   330: ixor
    //   331: goto -> 244
    //   334: dup
    //   335: goto -> 1130
    //   338: isub
    //   339: goto -> 506
    //   342: ldc_w 2036367642
    //   345: goto -> 1370
    //   348: iadd
    //   349: goto -> 968
    //   352: pop
    //   353: goto -> 894
    //   356: dup
    //   357: ldc_w 65024
    //   360: goto -> 1354
    //   363: ixor
    //   364: goto -> 1230
    //   367: dup
    //   368: ixor
    //   369: goto -> 723
    //   372: goto -> 45
    //   375: ldc_w 1163609961
    //   378: goto -> 234
    //   381: ldc_w 1428593403
    //   384: goto -> 943
    //   387: ixor
    //   388: goto -> 290
    //   391: iadd
    //   392: goto -> 610
    //   395: isub
    //   396: goto -> 518
    //   399: sipush #240
    //   402: goto -> 363
    //   405: iand
    //   406: goto -> 1137
    //   409: ldc_w 1946003146
    //   412: goto -> 912
    //   415: pop2
    //   416: invokevirtual toString : ()Ljava/lang/String;
    //   419: astore #5
    //   421: aload_3
    //   422: iconst_2
    //   423: aaload
    //   424: checkcast java/lang/String
    //   427: new java/lang/StringBuilder
    //   430: dup
    //   431: dup2_x1
    //   432: pop2
    //   433: invokespecial <init> : (Ljava/lang/String;)V
    //   436: ldc_w 1490969947
    //   439: goto -> 409
    //   442: iadd
    //   443: goto -> 1187
    //   446: ldc_w 1321690273
    //   449: goto -> 88
    //   452: ishl
    //   453: goto -> 1010
    //   456: dup2
    //   457: goto -> 496
    //   460: ixor
    //   461: goto -> 838
    //   464: isub
    //   465: goto -> 1018
    //   468: bipush #110
    //   470: iadd
    //   471: goto -> 1150
    //   474: i2c
    //   475: goto -> 1077
    //   478: dup2
    //   479: invokevirtual charAt : (I)C
    //   482: goto -> 334
    //   485: ldc_w 1744083579
    //   488: goto -> 74
    //   491: bipush #13
    //   493: goto -> 1087
    //   496: if_icmpge -> 571
    //   499: goto -> 1238
    //   502: ixor
    //   503: goto -> 672
    //   506: sipush #218
    //   509: goto -> 303
    //   512: if_icmpge -> 809
    //   515: goto -> 1113
    //   518: ldc_w 1325205080
    //   521: goto -> 322
    //   524: ior
    //   525: goto -> 1063
    //   528: ishr
    //   529: swap
    //   530: bipush #12
    //   532: goto -> 265
    //   535: iadd
    //   536: goto -> 995
    //   539: dup
    //   540: ifnonnull -> 735
    //   543: goto -> 922
    //   546: iconst_4
    //   547: goto -> 528
    //   550: sipush #197
    //   553: iadd
    //   554: goto -> 356
    //   557: iand
    //   558: goto -> 546
    //   561: ior
    //   562: goto -> 783
    //   565: ldc_w 1727053631
    //   568: goto -> 442
    //   571: pop2
    //   572: invokevirtual toString : ()Ljava/lang/String;
    //   575: iconst_0
    //   576: ldc ga
    //   578: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   581: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   584: astore #6
    //   586: aload_3
    //   587: iconst_3
    //   588: aaload
    //   589: checkcast java/lang/String
    //   592: new java/lang/StringBuilder
    //   595: dup
    //   596: dup2_x1
    //   597: pop2
    //   598: invokespecial <init> : (Ljava/lang/String;)V
    //   601: ldc_w -2137068011
    //   604: goto -> 1332
    //   607: goto -> 1176
    //   610: ldc_w 742120210
    //   613: goto -> 318
    //   616: ishr
    //   617: swap
    //   618: bipush #13
    //   620: goto -> 107
    //   623: dup
    //   624: goto -> 68
    //   627: lookupswitch default -> 96, 637367396 -> 701, 1057948936 -> 1326, 1111102167 -> 1160, 1212633084 -> 135
    //   668: iand
    //   669: goto -> 1073
    //   672: ldc_w 1751553994
    //   675: goto -> 387
    //   678: isub
    //   679: goto -> 399
    //   682: ixor
    //   683: goto -> 871
    //   686: i2c
    //   687: goto -> 56
    //   690: ldc_w 1945494008
    //   693: goto -> 502
    //   696: ishl
    //   697: ior
    //   698: goto -> 770
    //   701: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   704: goto -> 735
    //   707: ldc_w 1395454911
    //   710: goto -> 856
    //   713: sipush #158
    //   716: goto -> 1156
    //   719: iadd
    //   720: goto -> 707
    //   723: iconst_1
    //   724: ixor
    //   725: goto -> 901
    //   728: aload_2
    //   729: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   732: goto -> 1316
    //   735: iload #11
    //   737: ifeq -> 78
    //   740: goto -> 992
    //   743: ldc_w 1727053631
    //   746: goto -> 391
    //   749: iadd
    //   750: goto -> 690
    //   753: dup
    //   754: ldc_w 63488
    //   757: goto -> 1081
    //   760: ixor
    //   761: goto -> 952
    //   764: ldc_w 1426651096
    //   767: goto -> 1142
    //   770: bipush #11
    //   772: iadd
    //   773: goto -> 550
    //   776: ishr
    //   777: swap
    //   778: bipush #9
    //   780: goto -> 141
    //   783: bipush #57
    //   785: goto -> 250
    //   788: ldc_w -209617041
    //   791: goto -> 223
    //   794: bipush #82
    //   796: goto -> 1272
    //   799: isub
    //   800: goto -> 877
    //   803: nop
    //   804: nop
    //   805: nop
    //   806: nop
    //   807: nop
    //   808: athrow
    //   809: pop2
    //   810: invokevirtual toString : ()Ljava/lang/String;
    //   813: ldc ga
    //   815: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   818: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   821: invokevirtual returnType : ()Ljava/lang/Class;
    //   824: astore #7
    //   826: aload_0
    //   827: aload #6
    //   829: aload #5
    //   831: aload #7
    //   833: iload #4
    //   835: goto -> 23
    //   838: ldc_w 2101727465
    //   841: goto -> 286
    //   844: iand
    //   845: bipush #7
    //   847: goto -> 776
    //   850: ldc_w -1107151018
    //   853: goto -> 367
    //   856: iadd
    //   857: goto -> 1103
    //   860: ishr
    //   861: swap
    //   862: bipush #7
    //   864: goto -> 1280
    //   867: ixor
    //   868: goto -> 916
    //   871: ldc_w 1389899149
    //   874: goto -> 1307
    //   877: bipush #118
    //   879: goto -> 958
    //   882: ldc_w 65528
    //   885: goto -> 668
    //   888: dup
    //   889: ldc 65472
    //   891: goto -> 1338
    //   894: dup2
    //   895: invokevirtual charAt : (I)C
    //   898: goto -> 468
    //   901: iadd
    //   902: goto -> 372
    //   905: ishr
    //   906: swap
    //   907: bipush #9
    //   909: goto -> 452
    //   912: iadd
    //   913: goto -> 211
    //   916: ldc_w 1056084480
    //   919: goto -> 395
    //   922: pop
    //   923: goto -> 1199
    //   926: iconst_0
    //   927: istore #11
    //   929: aload_3
    //   930: iconst_4
    //   931: aaload
    //   932: checkcast java/lang/Integer
    //   935: invokevirtual intValue : ()I
    //   938: istore #10
    //   940: goto -> 3
    //   943: isub
    //   944: goto -> 375
    //   947: iconst_2
    //   948: ishr
    //   949: goto -> 11
    //   952: ldc_w 1751553994
    //   955: goto -> 867
    //   958: ixor
    //   959: goto -> 623
    //   962: ldc_w -1325400064
    //   965: goto -> 1246
    //   968: ldc_w 1321690273
    //   971: goto -> 1344
    //   974: iand
    //   975: goto -> 491
    //   978: ldc_w 1426651096
    //   981: goto -> 682
    //   984: ixor
    //   985: goto -> 1214
    //   988: dup
    //   989: goto -> 882
    //   992: goto -> 728
    //   995: goto -> 307
    //   998: ishr
    //   999: swap
    //   1000: bipush #10
    //   1002: goto -> 696
    //   1005: ishl
    //   1006: ior
    //   1007: goto -> 474
    //   1010: ior
    //   1011: goto -> 686
    //   1014: ixor
    //   1015: goto -> 485
    //   1018: iand
    //   1019: goto -> 1124
    //   1022: aload_3
    //   1023: iconst_0
    //   1024: aaload
    //   1025: checkcast java/lang/Integer
    //   1028: invokevirtual intValue : ()I
    //   1031: istore #4
    //   1033: aload_3
    //   1034: iconst_1
    //   1035: aaload
    //   1036: checkcast java/lang/String
    //   1039: new java/lang/StringBuilder
    //   1042: dup
    //   1043: dup2_x1
    //   1044: pop2
    //   1045: invokespecial <init> : (Ljava/lang/String;)V
    //   1048: ldc_w 1097553073
    //   1051: goto -> 1348
    //   1054: ishl
    //   1055: goto -> 962
    //   1058: dup2
    //   1059: ixor
    //   1060: goto -> 464
    //   1063: sipush #232
    //   1066: goto -> 150
    //   1069: dup
    //   1070: goto -> 1250
    //   1073: iconst_3
    //   1074: goto -> 616
    //   1077: dup
    //   1078: goto -> 269
    //   1081: iand
    //   1082: bipush #11
    //   1084: goto -> 1193
    //   1087: ishr
    //   1088: swap
    //   1089: iconst_3
    //   1090: goto -> 92
    //   1093: ishr
    //   1094: swap
    //   1095: iconst_1
    //   1096: goto -> 229
    //   1099: dup2
    //   1100: goto -> 238
    //   1103: ldc_w 1285062022
    //   1106: goto -> 984
    //   1109: dup2
    //   1110: goto -> 512
    //   1113: pop
    //   1114: goto -> 154
    //   1117: sipush #244
    //   1120: iadd
    //   1121: goto -> 296
    //   1124: ldc_w 1392579904
    //   1127: goto -> 207
    //   1130: ldc_w 65532
    //   1133: iand
    //   1134: goto -> 947
    //   1137: bipush #7
    //   1139: goto -> 905
    //   1142: ixor
    //   1143: goto -> 33
    //   1146: pop
    //   1147: goto -> 850
    //   1150: sipush #173
    //   1153: goto -> 799
    //   1156: ixor
    //   1157: goto -> 39
    //   1160: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1163: goto -> 735
    //   1166: ldc_w 1494629065
    //   1169: goto -> 174
    //   1172: ior
    //   1173: goto -> 1276
    //   1176: swap
    //   1177: dup
    //   1178: invokevirtual length : ()I
    //   1181: swap
    //   1182: dup_x2
    //   1183: pop
    //   1184: goto -> 1099
    //   1187: ldc_w 742120210
    //   1190: goto -> 348
    //   1193: ishr
    //   1194: swap
    //   1195: iconst_5
    //   1196: goto -> 1005
    //   1199: goto -> 1022
    //   1202: ldc_w 139352368
    //   1205: goto -> 719
    //   1208: ldc_w 606780326
    //   1211: goto -> 188
    //   1214: ldc_w 307067791
    //   1217: goto -> 19
    //   1220: dup
    //   1221: ldc 32768
    //   1223: goto -> 1262
    //   1226: ior
    //   1227: goto -> 123
    //   1230: i2c
    //   1231: goto -> 111
    //   1234: aaload
    //   1235: goto -> 539
    //   1238: pop
    //   1239: goto -> 478
    //   1242: iadd
    //   1243: goto -> 607
    //   1246: ixor
    //   1247: goto -> 1176
    //   1250: ldc_w 65408
    //   1253: goto -> 405
    //   1256: ldc_w 1325205080
    //   1259: goto -> 1014
    //   1262: iand
    //   1263: bipush #15
    //   1265: goto -> 1093
    //   1268: imul
    //   1269: goto -> 1289
    //   1272: isub
    //   1273: goto -> 182
    //   1276: dup
    //   1277: goto -> 1302
    //   1280: ishl
    //   1281: ior
    //   1282: goto -> 1220
    //   1285: isub
    //   1286: goto -> 1256
    //   1289: ldc_w 1070869597
    //   1292: goto -> 146
    //   1295: sipush #193
    //   1298: isub
    //   1299: goto -> 713
    //   1302: ldc 57344
    //   1304: goto -> 974
    //   1307: iadd
    //   1308: goto -> 254
    //   1311: bipush #112
    //   1313: goto -> 338
    //   1316: astore_0
    //   1317: new java/lang/invoke/MutableCallSite
    //   1320: dup
    //   1321: aload_0
    //   1322: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1325: areturn
    //   1326: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1329: goto -> 735
    //   1332: ldc_w -35963140
    //   1335: goto -> 460
    //   1338: iand
    //   1339: bipush #6
    //   1341: goto -> 998
    //   1344: iadd
    //   1345: goto -> 764
    //   1348: ldc_w -1536442120
    //   1351: goto -> 1054
    //   1354: iand
    //   1355: bipush #9
    //   1357: goto -> 860
    //   1360: ldc_w 1744083579
    //   1363: goto -> 198
    //   1366: pop
    //   1367: goto -> 168
    //   1370: isub
    //   1371: goto -> 1166
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ga.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */