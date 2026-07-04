import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import java.util.Map;
import net.minecraft.class_5321;
import net.minecraft.class_5868;
import net.minecraft.class_6017;
import net.minecraft.class_6122;
import net.minecraft.class_6796;
import net.minecraft.class_6880;
import net.minecraft.class_7225;

public class td {
  public static List ncd;
  
  public int tuj;
  
  public int dy;
  
  public class_6017 emg;
  
  public class_6122 oug;
  
  public class_5868 feb;
  
  public float mwl;
  
  public float rkj;
  
  public int xbn;
  
  public pw kfp;
  
  public boolean oou;
  
  public static final MethodHandle[] fqj;
  
  public td(class_6796 paramclass_6796, int paramInt1, int paramInt2, pw parampw, int paramInt3, int paramInt4) {
    // Byte code:
    //   0: goto -> 140
    //   3: ldc 79252380
    //   5: ldc 1521399202
    //   7: dup_x1
    //   8: ixor
    //   9: ishl
    //   10: ldc 828947683
    //   12: ior
    //   13: ldc -1317486593
    //   15: iand
    //   16: istore #10
    //   18: goto -> 479
    //   21: aload_0
    //   22: invokespecial <init> : ()V
    //   25: aload_0
    //   26: iconst_1
    //   27: <illegal opcode> JNT : (I)Lnet/minecraft/class_6016;
    //   32: putfield emg : Lnet/minecraft/class_6017;
    //   35: aload_0
    //   36: fconst_1
    //   37: putfield mwl : F
    //   40: aload_0
    //   41: iload_2
    //   42: putfield tuj : I
    //   45: aload_0
    //   46: iload_3
    //   47: putfield dy : I
    //   50: aload_0
    //   51: aload #4
    //   53: putfield kfp : Lpw;
    //   56: aload_0
    //   57: aconst_null
    //   58: iload #5
    //   60: iload #6
    //   62: <illegal opcode> JNT : (II)Lnet/minecraft/class_5539;
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   72: checkcast net/minecraft/class_5868
    //   75: putfield feb : Lnet/minecraft/class_5868;
    //   78: aload_1
    //   79: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   89: astore #7
    //   91: goto -> 446
    //   94: iload #10
    //   96: ldc 597187858
    //   98: ixor
    //   99: ldc 50158194
    //   101: ixor
    //   102: ldc 1396561439
    //   104: isub
    //   105: ldc 1347044951
    //   107: isub
    //   108: ldc 1751377000
    //   110: ixor
    //   111: ldc 117016005
    //   113: isub
    //   114: lookupswitch default -> 342, -180325784 -> 342, 1709312808 -> 147
    //   140: ldc -595016443
    //   142: istore #10
    //   144: goto -> 21
    //   147: aload_1
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6880;
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   158: checkcast net/minecraft/class_2975
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_3037;
    //   166: astore #7
    //   168: aload #7
    //   170: instanceof net/minecraft/class_3124
    //   173: ifeq -> 405
    //   176: aload #7
    //   178: checkcast net/minecraft/class_3124
    //   181: astore #8
    //   183: aload_0
    //   184: aload #8
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   191: putfield rkj : F
    //   194: aload_0
    //   195: aload #8
    //   197: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   202: putfield xbn : I
    //   205: goto -> 389
    //   208: ldc 1368448408
    //   210: ldc 388147796
    //   212: iadd
    //   213: ldc 520123096
    //   215: ior
    //   216: ldc -1613433891
    //   218: iand
    //   219: istore #10
    //   221: goto -> 681
    //   224: pop2
    //   225: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   230: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   235: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   240: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   245: checkcast java/lang/IllegalStateException
    //   248: athrow
    //   249: swap
    //   250: ldc -955412203
    //   252: dup
    //   253: iand
    //   254: bipush #11
    //   256: ior
    //   257: ldc 273679915
    //   259: iand
    //   260: dup2
    //   261: if_icmpge -> 532
    //   264: pop
    //   265: dup2
    //   266: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   271: bipush #27
    //   273: ixor
    //   274: dup
    //   275: ldc 49152
    //   277: iand
    //   278: bipush #14
    //   280: ishr
    //   281: swap
    //   282: iconst_2
    //   283: ishl
    //   284: ior
    //   285: dup
    //   286: ldc 57344
    //   288: iand
    //   289: bipush #13
    //   291: ishr
    //   292: swap
    //   293: iconst_3
    //   294: ishl
    //   295: ior
    //   296: sipush #189
    //   299: ixor
    //   300: dup
    //   301: ldc 32768
    //   303: iand
    //   304: bipush #15
    //   306: ishr
    //   307: swap
    //   308: iconst_1
    //   309: ishl
    //   310: ior
    //   311: i2c
    //   312: dup
    //   313: dup2_x2
    //   314: pop2
    //   315: dup2_x2
    //   316: dup2_x1
    //   317: pop2
    //   318: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   323: pop
    //   324: ldc -1972663347
    //   326: ldc -758770043
    //   328: ldc -585514630
    //   330: ixor
    //   331: iand
    //   332: iconst_0
    //   333: ior
    //   334: ldc 546332721
    //   336: iand
    //   337: iadd
    //   338: swap
    //   339: goto -> 249
    //   342: aload #7
    //   344: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   349: ifeq -> 580
    //   352: aload #7
    //   354: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   359: checkcast net/minecraft/class_6797
    //   362: astore #8
    //   364: aload #8
    //   366: instanceof net/minecraft/class_6793
    //   369: ifeq -> 740
    //   372: aload_0
    //   373: aload #8
    //   375: checkcast dev/krypton/mixin/CountPlacementModifierAccessor
    //   378: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6017;
    //   383: putfield emg : Lnet/minecraft/class_6017;
    //   386: goto -> 462
    //   389: ldc_w 2062491156
    //   392: ldc_w -1800325573
    //   395: ishr
    //   396: ldc_w 1522285136
    //   399: ixor
    //   400: istore #10
    //   402: goto -> 479
    //   405: aload_1
    //   406: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   411: astore #9
    //   413: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   418: checkcast java/lang/StringBuilder
    //   421: ldc_w 760681034
    //   424: ldc_w -1335171335
    //   427: isub
    //   428: ldc_w 2095852369
    //   431: ixor
    //   432: ldc_w '搟吟借瀟䰟琟栞瀟吟‟栞'
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   440: checkcast java/lang/StringBuilder
    //   443: goto -> 249
    //   446: ldc_w -317778632
    //   449: ldc_w -12761207
    //   452: iadd
    //   453: ldc_w -87334118
    //   456: ixor
    //   457: istore #10
    //   459: goto -> 94
    //   462: ldc_w -1926544736
    //   465: ldc_w -572332840
    //   468: iushr
    //   469: ldc_w 515404073
    //   472: ixor
    //   473: istore #10
    //   475: goto -> 681
    //   478: return
    //   479: iload #10
    //   481: ldc_w 1606238489
    //   484: iadd
    //   485: ldc_w 1836819543
    //   488: ixor
    //   489: ldc_w 2061116779
    //   492: ixor
    //   493: ldc_w 401424400
    //   496: iadd
    //   497: ldc_w 1656887425
    //   500: isub
    //   501: ldc_w 1912595890
    //   504: iadd
    //   505: lookupswitch default -> 478, -721156219 -> 623, 766478849 -> 478
    //   532: pop2
    //   533: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   538: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   543: aload #9
    //   545: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   550: ldc_w -2032613048
    //   553: ldc_w 1237824820
    //   556: dup2
    //   557: ishr
    //   558: ishl
    //   559: ior
    //   560: iconst_0
    //   561: ior
    //   562: ldc_w 151064608
    //   565: iand
    //   566: ldc_w '஝ೝɽଽଢ଼෽ɽݝಽਝؽਝઝ෽ఝಽਝ۝ଢ଼ଽ਽஝੝̽૝೽ઝೝೝ'
    //   569: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   574: checkcast java/lang/StringBuilder
    //   577: goto -> 756
    //   580: ldc_w 1510131945
    //   583: dup
    //   584: iand
    //   585: ldc_w -752394382
    //   588: ixor
    //   589: istore #10
    //   591: goto -> 94
    //   594: goto -> 446
    //   597: aload #8
    //   599: instanceof net/minecraft/class_6799
    //   602: ifeq -> 462
    //   605: aload_0
    //   606: aload #8
    //   608: checkcast dev/krypton/mixin/RarityFilterPlacementModifierAccessor
    //   611: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   616: i2f
    //   617: putfield mwl : F
    //   620: goto -> 462
    //   623: aload_1
    //   624: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6880;
    //   629: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   634: checkcast net/minecraft/class_2975
    //   637: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_3031;
    //   642: instanceof net/minecraft/class_5875
    //   645: ifeq -> 3
    //   648: aload_0
    //   649: iconst_1
    //   650: putfield oou : Z
    //   653: goto -> 3
    //   656: aload #8
    //   658: instanceof net/minecraft/class_6795
    //   661: ifeq -> 208
    //   664: aload_0
    //   665: aload #8
    //   667: checkcast dev/krypton/mixin/HeightRangePlacementModifierAccessor
    //   670: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_6122;
    //   675: putfield oug : Lnet/minecraft/class_6122;
    //   678: goto -> 462
    //   681: iload #10
    //   683: ldc_w 1659984372
    //   686: isub
    //   687: ldc_w 9291714
    //   690: isub
    //   691: ldc_w 1956493618
    //   694: isub
    //   695: ldc_w 325159698
    //   698: iadd
    //   699: ldc_w 483831191
    //   702: ixor
    //   703: ldc_w 346465326
    //   706: ixor
    //   707: lookupswitch default -> 594, -1714216525 -> 656, 1368205431 -> 594, 1386589631 -> 597
    //   740: ldc_w -1531573751
    //   743: ldc_w 903216799
    //   746: ishl
    //   747: ldc_w -698452000
    //   750: ixor
    //   751: istore #10
    //   753: goto -> 681
    //   756: swap
    //   757: ldc_w -820341897
    //   760: ldc_w 618665949
    //   763: iand
    //   764: ldc_w 67113800
    //   767: ixor
    //   768: dup2
    //   769: if_icmpge -> 224
    //   772: pop
    //   773: dup2
    //   774: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   779: sipush #238
    //   782: ixor
    //   783: sipush #217
    //   786: iadd
    //   787: bipush #114
    //   789: ixor
    //   790: sipush #226
    //   793: iadd
    //   794: dup
    //   795: ldc_w 65504
    //   798: iand
    //   799: iconst_5
    //   800: ishr
    //   801: swap
    //   802: bipush #11
    //   804: ishl
    //   805: ior
    //   806: i2c
    //   807: dup
    //   808: dup2_x2
    //   809: pop2
    //   810: dup2_x2
    //   811: dup2_x1
    //   812: pop2
    //   813: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   818: pop
    //   819: ldc_w -87560046
    //   822: ldc_w 541671764
    //   825: ishl
    //   826: iconst_1
    //   827: ior
    //   828: ldc_w 847995181
    //   831: iand
    //   832: iadd
    //   833: swap
    //   834: goto -> 756
  }
  
  public static Map buz() {
    // Byte code:
    //   0: goto -> 1181
    //   3: <illegal opcode> JNT : ()Lnet/minecraft/class_7225$class_7874;
    //   8: astore_0
    //   9: aload_0
    //   10: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_7225$class_7226;
    //   20: astore_1
    //   21: aload_0
    //   22: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_7225$class_7226;
    //   32: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_6880$class_6883;
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   47: checkcast net/minecraft/class_7145
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_7723;
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   60: astore_2
    //   61: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   66: checkcast java/util/HashMap
    //   69: astore_3
    //   70: aload_2
    //   71: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   81: checkcast net/minecraft/class_5363
    //   84: astore #4
    //   86: aload #4
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2794;
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1966;
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   103: astore #5
    //   105: aload #5
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   117: astore #6
    //   119: aload #6
    //   121: <illegal opcode> apply : ()Ljava/util/function/Function;
    //   126: iconst_1
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/util/List;
    //   132: astore #7
    //   134: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   139: checkcast java/util/HashMap
    //   142: astore #8
    //   144: aload #8
    //   146: aload #7
    //   148: aload_1
    //   149: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   154: bipush #6
    //   156: bipush #47
    //   158: bipush #44
    //   160: bipush #54
    //   162: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   167: checkcast pw
    //   170: bipush #-64
    //   172: sipush #384
    //   175: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   180: aload #8
    //   182: aload #7
    //   184: aload_1
    //   185: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   190: bipush #6
    //   192: bipush #47
    //   194: bipush #44
    //   196: bipush #54
    //   198: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   203: checkcast pw
    //   206: bipush #-64
    //   208: sipush #384
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   216: aload #8
    //   218: aload #7
    //   220: aload_1
    //   221: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   226: bipush #6
    //   228: sipush #236
    //   231: sipush #173
    //   234: bipush #119
    //   236: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   241: checkcast pw
    //   244: bipush #-64
    //   246: sipush #384
    //   249: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   254: aload #8
    //   256: aload #7
    //   258: aload_1
    //   259: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   264: bipush #6
    //   266: sipush #236
    //   269: sipush #173
    //   272: bipush #119
    //   274: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   279: checkcast pw
    //   282: bipush #-64
    //   284: sipush #384
    //   287: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   292: aload #8
    //   294: aload #7
    //   296: aload_1
    //   297: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   302: bipush #6
    //   304: sipush #236
    //   307: sipush #173
    //   310: bipush #119
    //   312: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   317: checkcast pw
    //   320: bipush #-64
    //   322: sipush #384
    //   325: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   330: aload #8
    //   332: aload #7
    //   334: aload_1
    //   335: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   340: bipush #6
    //   342: sipush #247
    //   345: sipush #229
    //   348: bipush #30
    //   350: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   355: checkcast pw
    //   358: bipush #-64
    //   360: sipush #384
    //   363: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   368: aload #8
    //   370: aload #7
    //   372: aload_1
    //   373: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   378: bipush #6
    //   380: sipush #247
    //   383: sipush #229
    //   386: bipush #30
    //   388: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   393: checkcast pw
    //   396: bipush #-64
    //   398: sipush #384
    //   401: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   406: aload #8
    //   408: aload #7
    //   410: aload_1
    //   411: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   416: bipush #6
    //   418: sipush #247
    //   421: sipush #229
    //   424: bipush #30
    //   426: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   431: checkcast pw
    //   434: bipush #-64
    //   436: sipush #384
    //   439: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   444: aload #8
    //   446: aload #7
    //   448: aload_1
    //   449: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   454: bipush #6
    //   456: sipush #245
    //   459: bipush #7
    //   461: bipush #23
    //   463: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   468: checkcast pw
    //   471: bipush #-64
    //   473: sipush #384
    //   476: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   481: aload #8
    //   483: aload #7
    //   485: aload_1
    //   486: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   491: bipush #6
    //   493: sipush #245
    //   496: bipush #7
    //   498: bipush #23
    //   500: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   505: checkcast pw
    //   508: bipush #-64
    //   510: sipush #384
    //   513: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   518: aload #8
    //   520: aload #7
    //   522: aload_1
    //   523: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   528: bipush #6
    //   530: bipush #33
    //   532: sipush #244
    //   535: sipush #255
    //   538: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   543: checkcast pw
    //   546: bipush #-64
    //   548: sipush #384
    //   551: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   556: aload #8
    //   558: aload #7
    //   560: aload_1
    //   561: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   566: bipush #6
    //   568: bipush #33
    //   570: sipush #244
    //   573: sipush #255
    //   576: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   581: checkcast pw
    //   584: bipush #-64
    //   586: sipush #384
    //   589: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   594: aload #8
    //   596: aload #7
    //   598: aload_1
    //   599: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   604: bipush #6
    //   606: bipush #33
    //   608: sipush #244
    //   611: sipush #255
    //   614: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   619: checkcast pw
    //   622: bipush #-64
    //   624: sipush #384
    //   627: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   632: aload #8
    //   634: aload #7
    //   636: aload_1
    //   637: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   642: bipush #6
    //   644: bipush #33
    //   646: sipush #244
    //   649: sipush #255
    //   652: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   657: checkcast pw
    //   660: bipush #-64
    //   662: sipush #384
    //   665: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   670: aload #8
    //   672: aload #7
    //   674: aload_1
    //   675: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   680: bipush #6
    //   682: bipush #8
    //   684: bipush #26
    //   686: sipush #189
    //   689: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   694: checkcast pw
    //   697: bipush #-64
    //   699: sipush #384
    //   702: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   707: aload #8
    //   709: aload #7
    //   711: aload_1
    //   712: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   717: bipush #6
    //   719: bipush #8
    //   721: bipush #26
    //   723: sipush #189
    //   726: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   731: checkcast pw
    //   734: bipush #-64
    //   736: sipush #384
    //   739: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   744: aload #8
    //   746: aload #7
    //   748: aload_1
    //   749: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   754: bipush #6
    //   756: sipush #239
    //   759: sipush #151
    //   762: iconst_0
    //   763: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   768: checkcast pw
    //   771: bipush #-64
    //   773: sipush #384
    //   776: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   781: aload #8
    //   783: aload #7
    //   785: aload_1
    //   786: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   791: bipush #6
    //   793: sipush #239
    //   796: sipush #151
    //   799: iconst_0
    //   800: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   805: checkcast pw
    //   808: bipush #-64
    //   810: sipush #384
    //   813: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   818: aload #8
    //   820: aload #7
    //   822: aload_1
    //   823: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   828: bipush #6
    //   830: bipush #27
    //   832: sipush #209
    //   835: bipush #45
    //   837: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   842: checkcast pw
    //   845: bipush #-64
    //   847: sipush #384
    //   850: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   855: aload #6
    //   857: aload_3
    //   858: aload #8
    //   860: <illegal opcode> accept : (Ljava/util/Map;Ljava/util/Map;)Ljava/util/function/Consumer;
    //   865: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   870: aload_2
    //   871: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   876: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   881: checkcast net/minecraft/class_5363
    //   884: astore #9
    //   886: aload #9
    //   888: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2794;
    //   893: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1966;
    //   898: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   903: astore #10
    //   905: aload #10
    //   907: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   912: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   917: astore #11
    //   919: aload #11
    //   921: <illegal opcode> apply : ()Ljava/util/function/Function;
    //   926: iconst_1
    //   927: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/util/List;
    //   932: astore #12
    //   934: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   939: checkcast java/util/HashMap
    //   942: astore #13
    //   944: aload #13
    //   946: aload #12
    //   948: aload_1
    //   949: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   954: bipush #7
    //   956: sipush #255
    //   959: sipush #200
    //   962: iconst_0
    //   963: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   968: checkcast pw
    //   971: iconst_0
    //   972: sipush #128
    //   975: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   980: aload #13
    //   982: aload #12
    //   984: aload_1
    //   985: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   990: bipush #7
    //   992: sipush #255
    //   995: sipush #200
    //   998: iconst_0
    //   999: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1004: checkcast pw
    //   1007: iconst_0
    //   1008: sipush #128
    //   1011: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   1016: aload #13
    //   1018: aload #12
    //   1020: aload_1
    //   1021: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   1026: bipush #7
    //   1028: sipush #130
    //   1031: bipush #98
    //   1033: bipush #83
    //   1035: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1040: checkcast pw
    //   1043: iconst_0
    //   1044: sipush #128
    //   1047: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   1052: aload #13
    //   1054: aload #12
    //   1056: aload_1
    //   1057: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   1062: bipush #7
    //   1064: sipush #130
    //   1067: bipush #98
    //   1069: bipush #83
    //   1071: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1076: checkcast pw
    //   1079: iconst_0
    //   1080: sipush #128
    //   1083: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   1088: aload #13
    //   1090: aload #12
    //   1092: aload_1
    //   1093: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   1098: bipush #7
    //   1100: sipush #230
    //   1103: sipush #225
    //   1106: sipush #215
    //   1109: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1114: checkcast pw
    //   1117: iconst_0
    //   1118: sipush #128
    //   1121: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   1126: aload #13
    //   1128: aload #12
    //   1130: aload_1
    //   1131: <illegal opcode> JNT : ()Lnet/minecraft/class_5321;
    //   1136: bipush #7
    //   1138: sipush #230
    //   1141: sipush #225
    //   1144: sipush #215
    //   1147: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1152: checkcast pw
    //   1155: iconst_0
    //   1156: sipush #128
    //   1159: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;II)V
    //   1164: aload #11
    //   1166: aload_3
    //   1167: aload #13
    //   1169: <illegal opcode> accept : (Ljava/util/Map;Ljava/util/Map;)Ljava/util/function/Consumer;
    //   1174: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1179: aload_3
    //   1180: areturn
    //   1181: goto -> 3
  }
  
  public static void ysc(Map paramMap, List paramList, class_7225.class_7226 paramclass_7226, class_5321 paramclass_5321, int paramInt1, pw parampw, int paramInt2, int paramInt3) {
    // Byte code:
    //   0: goto -> 84
    //   3: aload_2
    //   4: aload_3
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_6880$class_6883;
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   15: checkcast net/minecraft/class_6796
    //   18: astore #8
    //   20: aload_1
    //   21: iload #4
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   28: checkcast net/minecraft/class_7510$class_6827
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/function/ToIntFunction;
    //   36: aload #8
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)I
    //   43: istore #9
    //   45: aload #8
    //   47: iload #4
    //   49: iload #9
    //   51: aload #5
    //   53: iload #6
    //   55: iload #7
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;IILjava/lang/Object;II)Ljava/lang/Object;
    //   62: checkcast td
    //   65: astore #10
    //   67: aload_0
    //   68: aload #8
    //   70: aload #10
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   77: pop
    //   78: goto -> 81
    //   81: goto -> 90
    //   84: goto -> 87
    //   87: goto -> 3
    //   90: return
    //   91: astore #8
    //   93: goto -> 90
    // Exception table:
    //   from	to	target	type
    //   3	81	91	java/lang/Exception
  }
  
  static {
    // Byte code:
    //   0: ldc_w 1743587533
    //   3: ldc_w 524511004
    //   6: dup
    //   7: iand
    //   8: ior
    //   9: sipush #165
    //   12: ior
    //   13: ldc_w -2147483403
    //   16: iand
    //   17: anewarray java/lang/invoke/MethodHandle
    //   20: putstatic td.fqj : [Ljava/lang/invoke/MethodHandle;
    //   23: goto -> 1577
    //   26: pop2
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   32: sipush #247
    //   35: sipush #229
    //   38: bipush #30
    //   40: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   45: checkcast pw
    //   48: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   58: checkcast dv
    //   61: aastore
    //   62: dup
    //   63: iconst_3
    //   64: ldc_w -627288685
    //   67: ldc_w -1411346160
    //   70: iushr
    //   71: ldc_w 55964
    //   74: ixor
    //   75: ldc_w '펧틏튏틯틿틷튧킇폿픗튯'
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   83: checkcast java/lang/StringBuilder
    //   86: goto -> 89
    //   89: swap
    //   90: ldc_w 1098131732
    //   93: ldc_w -922677164
    //   96: ior
    //   97: bipush #11
    //   99: ior
    //   100: ldc_w 579520171
    //   103: iand
    //   104: dup2
    //   105: if_icmpge -> 1076
    //   108: pop
    //   109: dup2
    //   110: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   115: dup
    //   116: ldc_w 65408
    //   119: iand
    //   120: bipush #7
    //   122: ishr
    //   123: swap
    //   124: bipush #9
    //   126: ishl
    //   127: ior
    //   128: bipush #66
    //   130: ixor
    //   131: dup
    //   132: ldc_w 61440
    //   135: iand
    //   136: bipush #12
    //   138: ishr
    //   139: swap
    //   140: iconst_4
    //   141: ishl
    //   142: ior
    //   143: sipush #244
    //   146: iadd
    //   147: sipush #252
    //   150: iadd
    //   151: i2c
    //   152: dup
    //   153: dup2_x2
    //   154: pop2
    //   155: dup2_x2
    //   156: dup2_x1
    //   157: pop2
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   163: pop
    //   164: ldc_w -167998703
    //   167: ldc_w 1784026472
    //   170: imul
    //   171: ldc_w 1740039145
    //   174: ixor
    //   175: iadd
    //   176: swap
    //   177: goto -> 89
    //   180: swap
    //   181: ldc_w 234796228
    //   184: dup
    //   185: iadd
    //   186: ldc_w 469592448
    //   189: ixor
    //   190: dup2
    //   191: if_icmpge -> 589
    //   194: pop
    //   195: dup2
    //   196: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   201: sipush #193
    //   204: iadd
    //   205: dup
    //   206: ldc_w 65520
    //   209: iand
    //   210: iconst_4
    //   211: ishr
    //   212: swap
    //   213: bipush #12
    //   215: ishl
    //   216: ior
    //   217: sipush #193
    //   220: isub
    //   221: sipush #141
    //   224: isub
    //   225: bipush #110
    //   227: iadd
    //   228: i2c
    //   229: dup
    //   230: dup2_x2
    //   231: pop2
    //   232: dup2_x2
    //   233: dup2_x1
    //   234: pop2
    //   235: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   240: pop
    //   241: ldc_w 1247186938
    //   244: ldc_w -527235746
    //   247: iand
    //   248: ldc_w 1074922843
    //   251: ixor
    //   252: iadd
    //   253: swap
    //   254: goto -> 180
    //   257: pop2
    //   258: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   263: sipush #255
    //   266: sipush #200
    //   269: iconst_0
    //   270: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   275: checkcast pw
    //   278: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   283: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   288: checkcast dv
    //   291: aastore
    //   292: dup
    //   293: bipush #9
    //   295: ldc_w -1184131159
    //   298: ldc_w -1639917364
    //   301: iand
    //   302: ldc_w -1740599160
    //   305: ixor
    //   306: ldc_w ''
    //   309: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   314: checkcast java/lang/StringBuilder
    //   317: goto -> 1478
    //   320: pop2
    //   321: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   326: sipush #236
    //   329: sipush #173
    //   332: bipush #119
    //   334: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   339: checkcast pw
    //   342: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   347: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   352: checkcast dv
    //   355: aastore
    //   356: dup
    //   357: iconst_2
    //   358: ldc_w 735774881
    //   361: ldc_w -2109823874
    //   364: isub
    //   365: iconst_0
    //   366: ior
    //   367: ldc_w 371298496
    //   370: iand
    //   371: ldc_w 'ẀրՠɠᯠƀРɀ'
    //   374: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   379: checkcast java/lang/StringBuilder
    //   382: goto -> 1141
    //   385: pop2
    //   386: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   391: sipush #245
    //   394: bipush #7
    //   396: bipush #23
    //   398: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   403: checkcast pw
    //   406: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   411: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   416: checkcast dv
    //   419: aastore
    //   420: dup
    //   421: bipush #7
    //   423: ldc_w 509330965
    //   426: dup
    //   427: iushr
    //   428: sipush #242
    //   431: ixor
    //   432: ldc_w '䌏漏瀏瀏攏爏‏伏爏攏'
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   440: checkcast java/lang/StringBuilder
    //   443: goto -> 977
    //   446: pop2
    //   447: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   452: sipush #239
    //   455: sipush #151
    //   458: iconst_0
    //   459: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   464: checkcast pw
    //   467: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   472: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   477: checkcast dv
    //   480: aastore
    //   481: dup
    //   482: bipush #8
    //   484: ldc_w 1042119017
    //   487: ldc_w -159904879
    //   490: ishl
    //   491: ldc_w -221118464
    //   494: ixor
    //   495: ldc_w '?ܰ┰രܰℰ累쬯ᬰᔰ԰累?ℰܰ'
    //   498: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   503: checkcast java/lang/StringBuilder
    //   506: goto -> 1223
    //   509: swap
    //   510: ldc_w 1314599974
    //   513: ldc_w -2124588669
    //   516: imul
    //   517: bipush #12
    //   519: ior
    //   520: ldc_w 138416269
    //   523: iand
    //   524: dup2
    //   525: if_icmpge -> 385
    //   528: pop
    //   529: dup2
    //   530: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   535: sipush #153
    //   538: iadd
    //   539: sipush #139
    //   542: iadd
    //   543: dup
    //   544: ldc 49152
    //   546: iand
    //   547: bipush #14
    //   549: ishr
    //   550: swap
    //   551: iconst_2
    //   552: ishl
    //   553: ior
    //   554: bipush #87
    //   556: ixor
    //   557: bipush #22
    //   559: iadd
    //   560: i2c
    //   561: dup
    //   562: dup2_x2
    //   563: pop2
    //   564: dup2_x2
    //   565: dup2_x1
    //   566: pop2
    //   567: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   572: pop
    //   573: ldc_w -1994772125
    //   576: ldc_w 62986734
    //   579: ixor
    //   580: ldc_w -1965348724
    //   583: ixor
    //   584: iadd
    //   585: swap
    //   586: goto -> 509
    //   589: pop2
    //   590: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   595: bipush #47
    //   597: bipush #44
    //   599: bipush #54
    //   601: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   606: checkcast pw
    //   609: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   614: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   619: checkcast dv
    //   622: aastore
    //   623: dup
    //   624: iconst_1
    //   625: ldc_w -372541924
    //   628: ldc_w 1528508724
    //   631: ishl
    //   632: iconst_0
    //   633: ior
    //   634: ldc_w 238165923
    //   637: iand
    //   638: ldc_w '８￀ogɗｨ￀ﾸ'
    //   641: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   646: checkcast java/lang/StringBuilder
    //   649: goto -> 894
    //   652: swap
    //   653: ldc_w 1597296717
    //   656: dup
    //   657: isub
    //   658: bipush #11
    //   660: ior
    //   661: ldc_w 1881378203
    //   664: iand
    //   665: dup2
    //   666: if_icmpge -> 750
    //   669: pop
    //   670: dup2
    //   671: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   676: dup
    //   677: ldc_w 65534
    //   680: iand
    //   681: iconst_1
    //   682: ishr
    //   683: swap
    //   684: bipush #15
    //   686: ishl
    //   687: ior
    //   688: dup
    //   689: ldc 57344
    //   691: iand
    //   692: bipush #13
    //   694: ishr
    //   695: swap
    //   696: iconst_3
    //   697: ishl
    //   698: ior
    //   699: dup
    //   700: ldc_w 65024
    //   703: iand
    //   704: bipush #9
    //   706: ishr
    //   707: swap
    //   708: bipush #7
    //   710: ishl
    //   711: ior
    //   712: bipush #45
    //   714: iadd
    //   715: sipush #163
    //   718: ixor
    //   719: i2c
    //   720: dup
    //   721: dup2_x2
    //   722: pop2
    //   723: dup2_x2
    //   724: dup2_x1
    //   725: pop2
    //   726: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   731: pop
    //   732: ldc_w -2013326543
    //   735: ldc_w 1733052976
    //   738: ixor
    //   739: iconst_0
    //   740: ior
    //   741: ldc_w 486835455
    //   744: iand
    //   745: iadd
    //   746: swap
    //   747: goto -> 652
    //   750: pop2
    //   751: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   756: bipush #27
    //   758: sipush #209
    //   761: bipush #45
    //   763: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   768: checkcast pw
    //   771: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   776: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   781: checkcast dv
    //   784: aastore
    //   785: dup
    //   786: iconst_5
    //   787: ldc_w -1474283498
    //   790: dup
    //   791: ixor
    //   792: iconst_0
    //   793: ixor
    //   794: ldc_w 'ଭཌྷතํ഍ޭઍ൭࿍'
    //   797: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   802: checkcast java/lang/StringBuilder
    //   805: goto -> 1399
    //   808: swap
    //   809: ldc_w -1023987355
    //   812: dup
    //   813: ior
    //   814: bipush #17
    //   816: ior
    //   817: ldc_w 553649299
    //   820: iand
    //   821: dup2
    //   822: if_icmpge -> 1643
    //   825: pop
    //   826: dup2
    //   827: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   832: dup
    //   833: ldc_w 65528
    //   836: iand
    //   837: iconst_3
    //   838: ishr
    //   839: swap
    //   840: bipush #13
    //   842: ishl
    //   843: ior
    //   844: sipush #177
    //   847: ixor
    //   848: bipush #104
    //   850: iadd
    //   851: dup
    //   852: ldc 49152
    //   854: iand
    //   855: bipush #14
    //   857: ishr
    //   858: swap
    //   859: iconst_2
    //   860: ishl
    //   861: ior
    //   862: bipush #117
    //   864: ixor
    //   865: i2c
    //   866: dup
    //   867: dup2_x2
    //   868: pop2
    //   869: dup2_x2
    //   870: dup2_x1
    //   871: pop2
    //   872: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   877: pop
    //   878: ldc_w -938763874
    //   881: ldc_w -1340371098
    //   884: imul
    //   885: ldc_w 51934965
    //   888: ixor
    //   889: iadd
    //   890: swap
    //   891: goto -> 808
    //   894: swap
    //   895: ldc_w 304316488
    //   898: ldc_w 1359403665
    //   901: isub
    //   902: bipush #8
    //   904: ior
    //   905: ldc_w 312693256
    //   908: iand
    //   909: dup2
    //   910: if_icmpge -> 320
    //   913: pop
    //   914: dup2
    //   915: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   920: sipush #191
    //   923: ixor
    //   924: sipush #248
    //   927: ixor
    //   928: dup
    //   929: ldc_w 65528
    //   932: iand
    //   933: iconst_3
    //   934: ishr
    //   935: swap
    //   936: bipush #13
    //   938: ishl
    //   939: ior
    //   940: sipush #180
    //   943: iadd
    //   944: sipush #214
    //   947: ixor
    //   948: i2c
    //   949: dup
    //   950: dup2_x2
    //   951: pop2
    //   952: dup2_x2
    //   953: dup2_x1
    //   954: pop2
    //   955: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   960: pop
    //   961: ldc_w 8914127
    //   964: ldc_w 1414495511
    //   967: iand
    //   968: ldc_w 525318
    //   971: ixor
    //   972: iadd
    //   973: swap
    //   974: goto -> 894
    //   977: swap
    //   978: ldc_w 2027503749
    //   981: dup
    //   982: ldc_w 1847224991
    //   985: iand
    //   986: ixor
    //   987: bipush #10
    //   989: ior
    //   990: ldc_w 1846974254
    //   993: iand
    //   994: dup2
    //   995: if_icmpge -> 446
    //   998: pop
    //   999: dup2
    //   1000: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1005: bipush #30
    //   1007: iadd
    //   1008: bipush #45
    //   1010: ixor
    //   1011: dup
    //   1012: ldc 49152
    //   1014: iand
    //   1015: bipush #14
    //   1017: ishr
    //   1018: swap
    //   1019: iconst_2
    //   1020: ishl
    //   1021: ior
    //   1022: dup
    //   1023: ldc_w 65534
    //   1026: iand
    //   1027: iconst_1
    //   1028: ishr
    //   1029: swap
    //   1030: bipush #15
    //   1032: ishl
    //   1033: ior
    //   1034: dup
    //   1035: ldc_w 65024
    //   1038: iand
    //   1039: bipush #9
    //   1041: ishr
    //   1042: swap
    //   1043: bipush #7
    //   1045: ishl
    //   1046: ior
    //   1047: i2c
    //   1048: dup
    //   1049: dup2_x2
    //   1050: pop2
    //   1051: dup2_x2
    //   1052: dup2_x1
    //   1053: pop2
    //   1054: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1059: pop
    //   1060: ldc_w 955573292
    //   1063: ldc_w -805139711
    //   1066: ior
    //   1067: ldc_w -118034644
    //   1070: ixor
    //   1071: iadd
    //   1072: swap
    //   1073: goto -> 977
    //   1076: pop2
    //   1077: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1082: bipush #33
    //   1084: sipush #244
    //   1087: sipush #255
    //   1090: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1095: checkcast pw
    //   1098: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   1103: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1108: checkcast dv
    //   1111: aastore
    //   1112: dup
    //   1113: iconst_4
    //   1114: ldc_w -1477914122
    //   1117: ldc_w -1431502583
    //   1120: iushr
    //   1121: iconst_0
    //   1122: ior
    //   1123: ldc_w 380108817
    //   1126: iand
    //   1127: ldc_w '岀傀䲀刀䪀儀䴀⬀往刀䲀'
    //   1130: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1135: checkcast java/lang/StringBuilder
    //   1138: goto -> 652
    //   1141: swap
    //   1142: ldc_w -634970050
    //   1145: ldc_w -462618563
    //   1148: imul
    //   1149: bipush #8
    //   1151: ior
    //   1152: ldc_w 4260137
    //   1155: iand
    //   1156: dup2
    //   1157: if_icmpge -> 26
    //   1160: pop
    //   1161: dup2
    //   1162: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1167: dup
    //   1168: ldc_w 65504
    //   1171: iand
    //   1172: iconst_5
    //   1173: ishr
    //   1174: swap
    //   1175: bipush #11
    //   1177: ishl
    //   1178: ior
    //   1179: sipush #137
    //   1182: ixor
    //   1183: bipush #40
    //   1185: iadd
    //   1186: sipush #158
    //   1189: iadd
    //   1190: sipush #252
    //   1193: isub
    //   1194: i2c
    //   1195: dup
    //   1196: dup2_x2
    //   1197: pop2
    //   1198: dup2_x2
    //   1199: dup2_x1
    //   1200: pop2
    //   1201: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1206: pop
    //   1207: ldc_w -1960740772
    //   1210: ldc_w -463348636
    //   1213: iand
    //   1214: ldc_w -2145298363
    //   1217: ixor
    //   1218: iadd
    //   1219: swap
    //   1220: goto -> 1141
    //   1223: swap
    //   1224: ldc_w 1640605943
    //   1227: dup
    //   1228: isub
    //   1229: bipush #15
    //   1231: ixor
    //   1232: dup2
    //   1233: if_icmpge -> 257
    //   1236: pop
    //   1237: dup2
    //   1238: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1243: sipush #227
    //   1246: isub
    //   1247: bipush #76
    //   1249: ixor
    //   1250: dup
    //   1251: ldc_w 65024
    //   1254: iand
    //   1255: bipush #9
    //   1257: ishr
    //   1258: swap
    //   1259: bipush #7
    //   1261: ishl
    //   1262: ior
    //   1263: bipush #105
    //   1265: isub
    //   1266: bipush #75
    //   1268: iadd
    //   1269: i2c
    //   1270: dup
    //   1271: dup2_x2
    //   1272: pop2
    //   1273: dup2_x2
    //   1274: dup2_x1
    //   1275: pop2
    //   1276: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1281: pop
    //   1282: ldc_w 1793543067
    //   1285: ldc_w 1836406503
    //   1288: imul
    //   1289: iconst_1
    //   1290: ior
    //   1291: ldc_w 17600771
    //   1294: iand
    //   1295: iadd
    //   1296: swap
    //   1297: goto -> 1223
    //   1300: pop2
    //   1301: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1306: bipush #8
    //   1308: bipush #26
    //   1310: sipush #189
    //   1313: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1318: checkcast pw
    //   1321: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   1326: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1331: checkcast dv
    //   1334: aastore
    //   1335: dup
    //   1336: bipush #6
    //   1338: ldc_w 2062567473
    //   1341: ldc_w -1767893007
    //   1344: ldc_w 1590518407
    //   1347: ishr
    //   1348: ior
    //   1349: ldc_w -178113
    //   1352: ixor
    //   1353: ldc_w '뻶ﻢ㻢绞㻞统뻟ﻢ㻳绷뻞ﻢ'
    //   1356: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1361: checkcast java/lang/StringBuilder
    //   1364: goto -> 509
    //   1367: bipush #11
    //   1369: anewarray dv
    //   1372: dup
    //   1373: iconst_0
    //   1374: ldc_w -2024142549
    //   1377: ldc_w -1842981695
    //   1380: imul
    //   1381: ldc_w 2017789291
    //   1384: ixor
    //   1385: ldc_w 'ᅯᐯፏ᏿༿ሯᑟᎏ'
    //   1388: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1393: checkcast java/lang/StringBuilder
    //   1396: goto -> 180
    //   1399: swap
    //   1400: ldc_w -1715978167
    //   1403: dup
    //   1404: imul
    //   1405: bipush #9
    //   1407: ior
    //   1408: ldc_w 14746379
    //   1411: iand
    //   1412: dup2
    //   1413: if_icmpge -> 1300
    //   1416: pop
    //   1417: dup2
    //   1418: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1423: bipush #37
    //   1425: ixor
    //   1426: bipush #40
    //   1428: isub
    //   1429: dup
    //   1430: ldc_w 65504
    //   1433: iand
    //   1434: iconst_5
    //   1435: ishr
    //   1436: swap
    //   1437: bipush #11
    //   1439: ishl
    //   1440: ior
    //   1441: bipush #17
    //   1443: ixor
    //   1444: bipush #10
    //   1446: ixor
    //   1447: i2c
    //   1448: dup
    //   1449: dup2_x2
    //   1450: pop2
    //   1451: dup2_x2
    //   1452: dup2_x1
    //   1453: pop2
    //   1454: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1459: pop
    //   1460: ldc_w -1724023806
    //   1463: ldc_w 414880850
    //   1466: ishl
    //   1467: iconst_1
    //   1468: ior
    //   1469: ldc_w 172472257
    //   1472: iand
    //   1473: iadd
    //   1474: swap
    //   1475: goto -> 1399
    //   1478: swap
    //   1479: ldc_w 1357097073
    //   1482: ldc_w 1157406297
    //   1485: iadd
    //   1486: bipush #14
    //   1488: ior
    //   1489: ldc_w 1778649135
    //   1492: iand
    //   1493: dup2
    //   1494: if_icmpge -> 1580
    //   1497: pop
    //   1498: dup2
    //   1499: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1504: bipush #76
    //   1506: iadd
    //   1507: dup
    //   1508: ldc_w 63488
    //   1511: iand
    //   1512: bipush #11
    //   1514: ishr
    //   1515: swap
    //   1516: iconst_5
    //   1517: ishl
    //   1518: ior
    //   1519: dup
    //   1520: ldc_w 65528
    //   1523: iand
    //   1524: iconst_3
    //   1525: ishr
    //   1526: swap
    //   1527: bipush #13
    //   1529: ishl
    //   1530: ior
    //   1531: dup
    //   1532: ldc_w 65472
    //   1535: iand
    //   1536: bipush #6
    //   1538: ishr
    //   1539: swap
    //   1540: bipush #10
    //   1542: ishl
    //   1543: ior
    //   1544: sipush #239
    //   1547: iadd
    //   1548: i2c
    //   1549: dup
    //   1550: dup2_x2
    //   1551: pop2
    //   1552: dup2_x2
    //   1553: dup2_x1
    //   1554: pop2
    //   1555: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1560: pop
    //   1561: ldc_w 912471536
    //   1564: dup
    //   1565: iand
    //   1566: iconst_1
    //   1567: ior
    //   1568: ldc_w -1046984697
    //   1571: iand
    //   1572: iadd
    //   1573: swap
    //   1574: goto -> 1478
    //   1577: goto -> 1367
    //   1580: pop2
    //   1581: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1586: sipush #130
    //   1589: bipush #98
    //   1591: bipush #83
    //   1593: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1598: checkcast pw
    //   1601: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   1606: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1611: checkcast dv
    //   1614: aastore
    //   1615: dup
    //   1616: bipush #10
    //   1618: ldc_w 51344191
    //   1621: dup
    //   1622: iushr
    //   1623: iconst_0
    //   1624: ior
    //   1625: ldc_w -318778451
    //   1628: iand
    //   1629: ldc_w '說雷辰說聾累不聾雷凌聾說'
    //   1632: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1637: checkcast java/lang/StringBuilder
    //   1640: goto -> 808
    //   1643: pop2
    //   1644: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1649: sipush #230
    //   1652: sipush #225
    //   1655: sipush #215
    //   1658: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   1663: checkcast pw
    //   1666: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   1671: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1676: checkcast dv
    //   1679: aastore
    //   1680: <illegal opcode> JNT : ([Ljava/lang/Object;)Ljava/util/List;
    //   1685: putstatic td.ncd : Ljava/util/List;
    //   1688: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1301
    //   3: ldc_w -483385856
    //   6: goto -> 37
    //   9: ishl
    //   10: goto -> 928
    //   13: ixor
    //   14: goto -> 861
    //   17: ldc_w 1010643277
    //   20: goto -> 292
    //   23: ixor
    //   24: goto -> 936
    //   27: ixor
    //   28: goto -> 1187
    //   31: ldc_w 63488
    //   34: goto -> 529
    //   37: iand
    //   38: goto -> 401
    //   41: ldc_w 549479021
    //   44: swap
    //   45: ixor
    //   46: goto -> 1095
    //   49: ldc_w 555118102
    //   52: goto -> 855
    //   55: isub
    //   56: goto -> 418
    //   59: iand
    //   60: goto -> 1034
    //   63: ldc_w 466861072
    //   66: goto -> 486
    //   69: astore_0
    //   70: new java/lang/invoke/MutableCallSite
    //   73: dup
    //   74: aload_0
    //   75: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   78: areturn
    //   79: ixor
    //   80: goto -> 1325
    //   83: ldc_w 1769052871
    //   86: goto -> 1417
    //   89: ldc_w 993474975
    //   92: goto -> 755
    //   95: ior
    //   96: goto -> 255
    //   99: ishr
    //   100: swap
    //   101: bipush #6
    //   103: goto -> 312
    //   106: iconst_1
    //   107: goto -> 397
    //   110: ixor
    //   111: goto -> 1197
    //   114: ldc_w 993474975
    //   117: goto -> 1213
    //   120: ishr
    //   121: swap
    //   122: iconst_5
    //   123: goto -> 507
    //   126: ldc_w 1191637953
    //   129: goto -> 962
    //   132: ldc_w 1249478777
    //   135: goto -> 55
    //   138: i2c
    //   139: goto -> 428
    //   142: ldc_w -1503260237
    //   145: ixor
    //   146: goto -> 1338
    //   149: ldc_w 680927751
    //   152: goto -> 1253
    //   155: ishr
    //   156: swap
    //   157: bipush #13
    //   159: goto -> 832
    //   162: dup
    //   163: ifnonnull -> 1370
    //   166: goto -> 1249
    //   169: lookupswitch default -> 496, 432731934 -> 1457, 778411029 -> 596, 976243073 -> 596, 1023308654 -> 1117, 1424505037 -> 1304
    //   220: sipush #141
    //   223: ixor
    //   224: goto -> 1228
    //   227: iadd
    //   228: goto -> 1319
    //   231: iadd
    //   232: goto -> 847
    //   235: ishl
    //   236: ior
    //   237: goto -> 1221
    //   240: dup
    //   241: ldc_w 64512
    //   244: goto -> 769
    //   247: swap
    //   248: bipush #12
    //   250: ishl
    //   251: ior
    //   252: goto -> 1047
    //   255: sipush #179
    //   258: goto -> 828
    //   261: ishr
    //   262: swap
    //   263: bipush #11
    //   265: goto -> 1270
    //   268: pop2
    //   269: invokevirtual toString : ()Ljava/lang/String;
    //   272: iconst_0
    //   273: ldc td
    //   275: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   278: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   281: astore #7
    //   283: iload #4
    //   285: goto -> 412
    //   288: ishl
    //   289: goto -> 1245
    //   292: ixor
    //   293: goto -> 338
    //   296: isub
    //   297: goto -> 1132
    //   300: swap
    //   301: aastore
    //   302: goto -> 1136
    //   305: dup
    //   306: ldc_w 65024
    //   309: goto -> 1167
    //   312: ishl
    //   313: ior
    //   314: goto -> 822
    //   317: ixor
    //   318: goto -> 169
    //   321: ixor
    //   322: goto -> 780
    //   325: bipush #11
    //   327: goto -> 1360
    //   330: ixor
    //   331: goto -> 899
    //   334: iadd
    //   335: goto -> 1347
    //   338: ldc_w 315304518
    //   341: goto -> 1054
    //   344: iand
    //   345: goto -> 775
    //   348: i2c
    //   349: goto -> 1284
    //   352: bipush #44
    //   354: goto -> 231
    //   357: dup
    //   358: ldc 49152
    //   360: goto -> 1451
    //   363: isub
    //   364: goto -> 114
    //   367: ixor
    //   368: goto -> 948
    //   371: dup2
    //   372: goto -> 1257
    //   375: goto -> 794
    //   378: ldc_w 1480324727
    //   381: goto -> 334
    //   384: dup
    //   385: goto -> 465
    //   388: goto -> 401
    //   391: ldc_w 1612657274
    //   394: goto -> 317
    //   397: iadd
    //   398: goto -> 715
    //   401: swap
    //   402: dup
    //   403: invokevirtual length : ()I
    //   406: swap
    //   407: dup_x2
    //   408: pop
    //   409: goto -> 1366
    //   412: ldc_w 1208173029
    //   415: goto -> 851
    //   418: ldc_w 627703618
    //   421: goto -> 1084
    //   424: iand
    //   425: goto -> 455
    //   428: dup
    //   429: dup2_x2
    //   430: pop2
    //   431: dup2_x2
    //   432: dup2_x1
    //   433: pop2
    //   434: invokevirtual setCharAt : (IC)V
    //   437: goto -> 954
    //   440: ishl
    //   441: ior
    //   442: goto -> 240
    //   445: sipush #201
    //   448: goto -> 23
    //   451: iadd
    //   452: goto -> 17
    //   455: iconst_3
    //   456: goto -> 155
    //   459: ldc_w 2121377417
    //   462: goto -> 367
    //   465: ldc_w 65520
    //   468: iand
    //   469: goto -> 805
    //   472: pop
    //   473: goto -> 1239
    //   476: iadd
    //   477: goto -> 993
    //   480: ldc_w 63488
    //   483: goto -> 344
    //   486: isub
    //   487: goto -> 391
    //   490: ldc_w 1483615421
    //   493: goto -> 110
    //   496: new java/lang/UnsupportedOperationException
    //   499: dup
    //   500: ldc_w 'Unsupported handle type!'
    //   503: invokespecial <init> : (Ljava/lang/String;)V
    //   506: athrow
    //   507: ishl
    //   508: goto -> 1017
    //   511: ixor
    //   512: goto -> 490
    //   515: sipush #165
    //   518: goto -> 1006
    //   521: i2c
    //   522: goto -> 644
    //   525: ixor
    //   526: goto -> 126
    //   529: iand
    //   530: goto -> 325
    //   533: iconst_0
    //   534: goto -> 958
    //   537: aload_3
    //   538: iconst_0
    //   539: aaload
    //   540: checkcast java/lang/Integer
    //   543: invokevirtual intValue : ()I
    //   546: istore #4
    //   548: aload_3
    //   549: iconst_1
    //   550: aaload
    //   551: checkcast java/lang/String
    //   554: new java/lang/StringBuilder
    //   557: dup
    //   558: dup2_x1
    //   559: pop2
    //   560: invokespecial <init> : (Ljava/lang/String;)V
    //   563: ldc_w 1100019480
    //   566: goto -> 987
    //   569: pop2
    //   570: invokevirtual toString : ()Ljava/lang/String;
    //   573: astore #5
    //   575: aload_3
    //   576: iconst_2
    //   577: aaload
    //   578: checkcast java/lang/String
    //   581: new java/lang/StringBuilder
    //   584: dup
    //   585: dup2_x1
    //   586: pop2
    //   587: invokespecial <init> : (Ljava/lang/String;)V
    //   590: ldc_w -1276865567
    //   593: goto -> 816
    //   596: aload_0
    //   597: aload #7
    //   599: aload #5
    //   601: aload #6
    //   603: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   606: goto -> 1370
    //   609: ishr
    //   610: swap
    //   611: iconst_2
    //   612: goto -> 235
    //   615: ldc_w 1975952094
    //   618: goto -> 1217
    //   621: ior
    //   622: goto -> 790
    //   625: iand
    //   626: goto -> 910
    //   629: goto -> 899
    //   632: isub
    //   633: goto -> 893
    //   636: ixor
    //   637: goto -> 63
    //   640: ixor
    //   641: goto -> 719
    //   644: dup
    //   645: dup2_x2
    //   646: pop2
    //   647: dup2_x2
    //   648: dup2_x1
    //   649: pop2
    //   650: invokevirtual setCharAt : (IC)V
    //   653: goto -> 472
    //   656: pop2
    //   657: invokevirtual toString : ()Ljava/lang/String;
    //   660: ldc td
    //   662: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   665: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   668: astore #6
    //   670: aload_3
    //   671: iconst_3
    //   672: aaload
    //   673: checkcast java/lang/String
    //   676: new java/lang/StringBuilder
    //   679: dup
    //   680: dup2_x1
    //   681: pop2
    //   682: invokespecial <init> : (Ljava/lang/String;)V
    //   685: ldc_w 1229049959
    //   688: goto -> 41
    //   691: dup2
    //   692: invokevirtual charAt : (I)C
    //   695: goto -> 220
    //   698: ldc_w 1191637953
    //   701: goto -> 1177
    //   704: sipush #221
    //   707: iadd
    //   708: goto -> 357
    //   711: pop
    //   712: goto -> 1181
    //   715: dup
    //   716: goto -> 874
    //   719: ldc_w 1027872648
    //   722: goto -> 725
    //   725: ixor
    //   726: goto -> 1039
    //   729: iadd
    //   730: goto -> 1193
    //   733: iushr
    //   734: goto -> 533
    //   737: iand
    //   738: goto -> 1234
    //   741: aload_3
    //   742: iconst_4
    //   743: aaload
    //   744: checkcast java/lang/Integer
    //   747: invokevirtual intValue : ()I
    //   750: istore #10
    //   752: goto -> 1071
    //   755: isub
    //   756: goto -> 1295
    //   759: pop
    //   760: goto -> 999
    //   763: ldc_w 2023313145
    //   766: goto -> 451
    //   769: iand
    //   770: bipush #10
    //   772: goto -> 99
    //   775: bipush #11
    //   777: goto -> 120
    //   780: dup
    //   781: goto -> 1380
    //   784: if_icmpge -> 656
    //   787: goto -> 1128
    //   790: dup
    //   791: goto -> 1435
    //   794: swap
    //   795: dup
    //   796: invokevirtual length : ()I
    //   799: swap
    //   800: dup_x2
    //   801: pop
    //   802: goto -> 371
    //   805: iconst_4
    //   806: ishr
    //   807: goto -> 247
    //   810: ldc_w 114627142
    //   813: goto -> 1030
    //   816: ldc_w 1012426384
    //   819: goto -> 836
    //   822: bipush #72
    //   824: isub
    //   825: goto -> 348
    //   828: iadd
    //   829: goto -> 352
    //   832: ishl
    //   833: goto -> 95
    //   836: iushr
    //   837: goto -> 1207
    //   840: ishr
    //   841: swap
    //   842: bipush #14
    //   844: goto -> 288
    //   847: dup
    //   848: goto -> 1403
    //   851: isub
    //   852: goto -> 763
    //   855: ldc_w 475167135
    //   858: goto -> 640
    //   861: ldc_w 76936776
    //   864: goto -> 1425
    //   867: ishr
    //   868: swap
    //   869: bipush #7
    //   871: goto -> 1399
    //   874: ldc_w 65504
    //   877: goto -> 920
    //   880: ldc_w 1249478777
    //   883: goto -> 1390
    //   886: ishr
    //   887: swap
    //   888: bipush #7
    //   890: goto -> 1394
    //   893: ldc_w 2121377417
    //   896: goto -> 13
    //   899: swap
    //   900: dup
    //   901: invokevirtual length : ()I
    //   904: swap
    //   905: dup_x2
    //   906: pop
    //   907: goto -> 1149
    //   910: iconst_2
    //   911: goto -> 840
    //   914: if_icmpge -> 569
    //   917: goto -> 759
    //   920: iand
    //   921: goto -> 1108
    //   924: ishl
    //   925: goto -> 1203
    //   928: ior
    //   929: goto -> 515
    //   932: aaload
    //   933: goto -> 162
    //   936: bipush #15
    //   938: goto -> 1409
    //   941: dup
    //   942: ldc_w 65024
    //   945: goto -> 1278
    //   948: ldc_w 76936776
    //   951: goto -> 227
    //   954: pop
    //   955: goto -> 49
    //   958: ior
    //   959: goto -> 3
    //   962: iadd
    //   963: goto -> 132
    //   966: dup
    //   967: goto -> 981
    //   970: dup2_x2
    //   971: pop2
    //   972: dup2_x2
    //   973: dup2_x1
    //   974: pop2
    //   975: invokevirtual setCharAt : (IC)V
    //   978: goto -> 711
    //   981: ldc_w 65528
    //   984: goto -> 424
    //   987: ldc_w 1826386567
    //   990: goto -> 733
    //   993: ldc_w 1947117782
    //   996: goto -> 1413
    //   999: dup2
    //   1000: invokevirtual charAt : (I)C
    //   1003: goto -> 384
    //   1006: ixor
    //   1007: goto -> 1058
    //   1010: ishr
    //   1011: swap
    //   1012: bipush #13
    //   1014: goto -> 9
    //   1017: ior
    //   1018: goto -> 445
    //   1021: bipush #27
    //   1023: goto -> 27
    //   1026: ior
    //   1027: goto -> 966
    //   1030: ixor
    //   1031: goto -> 698
    //   1034: bipush #9
    //   1036: goto -> 867
    //   1039: iadd
    //   1040: goto -> 629
    //   1043: ior
    //   1044: goto -> 1343
    //   1047: dup
    //   1048: ldc_w 65532
    //   1051: goto -> 1079
    //   1054: isub
    //   1055: goto -> 1143
    //   1058: sipush #213
    //   1061: goto -> 296
    //   1064: ldc_w -2141649901
    //   1067: iand
    //   1068: goto -> 1153
    //   1071: getstatic td.fqj : [Ljava/lang/invoke/MethodHandle;
    //   1074: iload #10
    //   1076: goto -> 378
    //   1079: iand
    //   1080: iconst_2
    //   1081: goto -> 1331
    //   1084: iadd
    //   1085: goto -> 932
    //   1088: sipush #229
    //   1091: isub
    //   1092: goto -> 106
    //   1095: ldc_w 1770107402
    //   1098: ixor
    //   1099: goto -> 794
    //   1102: ldc_w 65024
    //   1105: goto -> 59
    //   1108: iconst_5
    //   1109: goto -> 261
    //   1112: ishl
    //   1113: ior
    //   1114: goto -> 305
    //   1117: aload_0
    //   1118: aload #7
    //   1120: aload #6
    //   1122: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1125: goto -> 1370
    //   1128: pop
    //   1129: goto -> 691
    //   1132: dup
    //   1133: goto -> 1102
    //   1136: aload_2
    //   1137: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1140: goto -> 69
    //   1143: ldc_w 260823457
    //   1146: goto -> 79
    //   1149: dup2
    //   1150: goto -> 784
    //   1153: iadd
    //   1154: goto -> 388
    //   1157: ldc_w 1480324727
    //   1160: goto -> 476
    //   1163: iand
    //   1164: goto -> 1441
    //   1167: iand
    //   1168: bipush #9
    //   1170: goto -> 886
    //   1173: ishl
    //   1174: goto -> 621
    //   1177: iadd
    //   1178: goto -> 880
    //   1181: ldc_w -347971234
    //   1184: goto -> 142
    //   1187: sipush #244
    //   1190: goto -> 321
    //   1193: dup
    //   1194: goto -> 31
    //   1197: ldc_w 789443828
    //   1200: goto -> 636
    //   1203: ior
    //   1204: goto -> 1021
    //   1207: ldc_w 46052
    //   1210: goto -> 330
    //   1213: isub
    //   1214: goto -> 810
    //   1217: isub
    //   1218: goto -> 89
    //   1221: sipush #254
    //   1224: ixor
    //   1225: goto -> 1429
    //   1228: sipush #132
    //   1231: goto -> 729
    //   1234: bipush #7
    //   1236: goto -> 1263
    //   1239: ldc_w 646248394
    //   1242: goto -> 83
    //   1245: ior
    //   1246: goto -> 521
    //   1249: pop
    //   1250: goto -> 537
    //   1253: ixor
    //   1254: goto -> 1421
    //   1257: if_icmpge -> 268
    //   1260: goto -> 1274
    //   1263: ishr
    //   1264: swap
    //   1265: bipush #9
    //   1267: goto -> 924
    //   1270: ishl
    //   1271: goto -> 1026
    //   1274: pop
    //   1275: goto -> 1353
    //   1278: iand
    //   1279: bipush #9
    //   1281: goto -> 1288
    //   1284: dup
    //   1285: goto -> 970
    //   1288: ishr
    //   1289: swap
    //   1290: bipush #7
    //   1292: goto -> 440
    //   1295: ldc_w 114627142
    //   1298: goto -> 525
    //   1301: goto -> 741
    //   1304: aload_0
    //   1305: aload #7
    //   1307: aload #5
    //   1309: aload #6
    //   1311: ldc td
    //   1313: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1316: goto -> 1370
    //   1319: ldc_w 1975952094
    //   1322: goto -> 363
    //   1325: ldc_w 356159703
    //   1328: goto -> 511
    //   1331: ishr
    //   1332: swap
    //   1333: bipush #14
    //   1335: goto -> 1112
    //   1338: iconst_1
    //   1339: ior
    //   1340: goto -> 1064
    //   1343: dup
    //   1344: goto -> 480
    //   1347: ldc_w 1947117782
    //   1350: goto -> 632
    //   1353: dup2
    //   1354: invokevirtual charAt : (I)C
    //   1357: goto -> 1088
    //   1360: ishr
    //   1361: swap
    //   1362: iconst_5
    //   1363: goto -> 1173
    //   1366: dup2
    //   1367: goto -> 914
    //   1370: dup
    //   1371: getstatic td.fqj : [Ljava/lang/invoke/MethodHandle;
    //   1374: swap
    //   1375: iload #10
    //   1377: goto -> 1157
    //   1380: ldc_w 65532
    //   1383: goto -> 625
    //   1386: iadd
    //   1387: goto -> 300
    //   1390: isub
    //   1391: goto -> 1445
    //   1394: ishl
    //   1395: ior
    //   1396: goto -> 704
    //   1399: ishl
    //   1400: goto -> 1043
    //   1403: ldc_w 65408
    //   1406: goto -> 737
    //   1409: isub
    //   1410: goto -> 138
    //   1413: isub
    //   1414: goto -> 459
    //   1417: imul
    //   1418: goto -> 149
    //   1421: iadd
    //   1422: goto -> 375
    //   1425: iadd
    //   1426: goto -> 615
    //   1429: bipush #11
    //   1431: ixor
    //   1432: goto -> 941
    //   1435: ldc_w 65528
    //   1438: goto -> 1163
    //   1441: iconst_3
    //   1442: goto -> 1010
    //   1445: ldc_w 627703618
    //   1448: goto -> 1386
    //   1451: iand
    //   1452: bipush #14
    //   1454: goto -> 609
    //   1457: aload_0
    //   1458: aload #7
    //   1460: aload #5
    //   1462: aload #6
    //   1464: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1467: goto -> 1370
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 46
    //   3: ior
    //   4: goto -> 1224
    //   7: ldc_w 508170910
    //   10: goto -> 1079
    //   13: bipush #78
    //   15: goto -> 1312
    //   18: iload #11
    //   20: ifeq -> 740
    //   23: goto -> 1293
    //   26: ldc_w -2020954661
    //   29: goto -> 1326
    //   32: isub
    //   33: goto -> 661
    //   36: dup
    //   37: ldc 32768
    //   39: goto -> 816
    //   42: iconst_1
    //   43: goto -> 493
    //   46: goto -> 117
    //   49: ldc_w 64512
    //   52: goto -> 1282
    //   55: dup
    //   56: ldc_w 65520
    //   59: goto -> 1068
    //   62: iadd
    //   63: goto -> 838
    //   66: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   69: goto -> 18
    //   72: ishl
    //   73: goto -> 822
    //   76: iadd
    //   77: goto -> 1363
    //   80: ldc_w -181657753
    //   83: ixor
    //   84: goto -> 1170
    //   87: ldc_w 643810389
    //   90: goto -> 777
    //   93: iadd
    //   94: goto -> 234
    //   97: ishl
    //   98: ior
    //   99: goto -> 102
    //   102: sipush #217
    //   105: isub
    //   106: goto -> 610
    //   109: iadd
    //   110: goto -> 1302
    //   113: aaload
    //   114: goto -> 889
    //   117: iconst_0
    //   118: istore #11
    //   120: aload_3
    //   121: iconst_4
    //   122: aaload
    //   123: checkcast java/lang/Integer
    //   126: invokevirtual intValue : ()I
    //   129: istore #10
    //   131: goto -> 678
    //   134: dup2
    //   135: invokevirtual charAt : (I)C
    //   138: goto -> 1152
    //   141: ldc_w 1517696477
    //   144: goto -> 1107
    //   147: iand
    //   148: goto -> 42
    //   151: ixor
    //   152: goto -> 1083
    //   155: sipush #137
    //   158: ixor
    //   159: goto -> 1011
    //   162: isub
    //   163: goto -> 1097
    //   166: ldc_w 61440
    //   169: goto -> 1023
    //   172: ldc_w 1517696477
    //   175: goto -> 878
    //   178: ldc_w -2147483630
    //   181: goto -> 980
    //   184: isub
    //   185: goto -> 1058
    //   188: ldc_w 579488399
    //   191: goto -> 1103
    //   194: iadd
    //   195: goto -> 1052
    //   198: iadd
    //   199: goto -> 848
    //   202: aload_3
    //   203: iconst_0
    //   204: aaload
    //   205: checkcast java/lang/Integer
    //   208: invokevirtual intValue : ()I
    //   211: istore #4
    //   213: aload_3
    //   214: iconst_1
    //   215: aaload
    //   216: checkcast java/lang/String
    //   219: new java/lang/StringBuilder
    //   222: dup
    //   223: dup2_x1
    //   224: pop2
    //   225: invokespecial <init> : (Ljava/lang/String;)V
    //   228: ldc_w -1844183029
    //   231: goto -> 1120
    //   234: goto -> 550
    //   237: iushr
    //   238: goto -> 790
    //   241: ishl
    //   242: ior
    //   243: goto -> 1017
    //   246: isub
    //   247: goto -> 716
    //   250: ishr
    //   251: swap
    //   252: iconst_1
    //   253: goto -> 1144
    //   256: ixor
    //   257: goto -> 404
    //   260: ldc_w 445826287
    //   263: swap
    //   264: iushr
    //   265: goto -> 863
    //   268: bipush #10
    //   270: goto -> 321
    //   273: ldc_w 1361857459
    //   276: goto -> 1111
    //   279: dup
    //   280: dup2_x2
    //   281: pop2
    //   282: dup2_x2
    //   283: dup2_x1
    //   284: pop2
    //   285: invokevirtual setCharAt : (IC)V
    //   288: goto -> 750
    //   291: bipush #12
    //   293: goto -> 1073
    //   296: swap
    //   297: dup
    //   298: invokevirtual length : ()I
    //   301: swap
    //   302: dup_x2
    //   303: pop
    //   304: goto -> 500
    //   307: ldc_w 229951090
    //   310: goto -> 1250
    //   313: iconst_2
    //   314: goto -> 466
    //   317: ior
    //   318: goto -> 178
    //   321: ishr
    //   322: swap
    //   323: bipush #6
    //   325: goto -> 844
    //   328: ishr
    //   329: swap
    //   330: bipush #7
    //   332: goto -> 1228
    //   335: sipush #223
    //   338: goto -> 32
    //   341: dup
    //   342: goto -> 442
    //   345: ldc_w 1018019780
    //   348: goto -> 395
    //   351: ldc_w 1654194611
    //   354: goto -> 1087
    //   357: dup2
    //   358: invokevirtual charAt : (I)C
    //   361: goto -> 155
    //   364: dup2
    //   365: goto -> 540
    //   368: ldc_w 1823022665
    //   371: goto -> 184
    //   374: ior
    //   375: goto -> 1242
    //   378: ixor
    //   379: goto -> 307
    //   382: sipush #225
    //   385: isub
    //   386: goto -> 55
    //   389: ldc_w 508170910
    //   392: goto -> 162
    //   395: dup
    //   396: imul
    //   397: goto -> 237
    //   400: pop
    //   401: goto -> 1254
    //   404: i2c
    //   405: goto -> 638
    //   408: isub
    //   409: goto -> 832
    //   412: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   415: goto -> 18
    //   418: ishl
    //   419: goto -> 567
    //   422: sipush #143
    //   425: goto -> 256
    //   428: iand
    //   429: goto -> 550
    //   432: dup
    //   433: ldc 32768
    //   435: goto -> 473
    //   438: ixor
    //   439: goto -> 351
    //   442: ldc_w 65532
    //   445: goto -> 458
    //   448: ldc_w 637111403
    //   451: goto -> 1140
    //   454: dup2
    //   455: goto -> 632
    //   458: iand
    //   459: goto -> 313
    //   462: ixor
    //   463: goto -> 389
    //   466: ishr
    //   467: swap
    //   468: bipush #14
    //   470: goto -> 418
    //   473: iand
    //   474: bipush #15
    //   476: goto -> 250
    //   479: isub
    //   480: goto -> 561
    //   483: if_icmpge -> 1336
    //   486: goto -> 1027
    //   489: isub
    //   490: goto -> 686
    //   493: ishr
    //   494: swap
    //   495: bipush #15
    //   497: goto -> 970
    //   500: dup2
    //   501: goto -> 483
    //   504: pop2
    //   505: invokevirtual toString : ()Ljava/lang/String;
    //   508: iconst_0
    //   509: ldc td
    //   511: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   514: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   517: astore #6
    //   519: aload_3
    //   520: iconst_3
    //   521: aaload
    //   522: checkcast java/lang/String
    //   525: new java/lang/StringBuilder
    //   528: dup
    //   529: dup2_x1
    //   530: pop2
    //   531: invokespecial <init> : (Ljava/lang/String;)V
    //   534: ldc_w -680034710
    //   537: goto -> 345
    //   540: if_icmpge -> 571
    //   543: goto -> 935
    //   546: dup
    //   547: goto -> 754
    //   550: swap
    //   551: dup
    //   552: invokevirtual length : ()I
    //   555: swap
    //   556: dup_x2
    //   557: pop
    //   558: goto -> 364
    //   561: ldc_w 2037159420
    //   564: goto -> 194
    //   567: ior
    //   568: goto -> 692
    //   571: pop2
    //   572: invokevirtual toString : ()Ljava/lang/String;
    //   575: ldc td
    //   577: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   580: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   583: invokevirtual returnType : ()Ljava/lang/Class;
    //   586: astore #7
    //   588: aload_0
    //   589: aload #6
    //   591: aload #5
    //   593: aload #7
    //   595: iload #4
    //   597: goto -> 988
    //   600: astore_0
    //   601: new java/lang/invoke/MutableCallSite
    //   604: dup
    //   605: aload_0
    //   606: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   609: areturn
    //   610: sipush #211
    //   613: isub
    //   614: goto -> 882
    //   617: bipush #41
    //   619: goto -> 786
    //   622: ldc_w 461153679
    //   625: goto -> 246
    //   628: i2c
    //   629: goto -> 279
    //   632: if_icmpge -> 504
    //   635: goto -> 1260
    //   638: dup
    //   639: dup2_x2
    //   640: pop2
    //   641: dup2_x2
    //   642: dup2_x1
    //   643: pop2
    //   644: invokevirtual setCharAt : (IC)V
    //   647: goto -> 1220
    //   650: iand
    //   651: iconst_4
    //   652: goto -> 1004
    //   655: ldc_w 65534
    //   658: goto -> 147
    //   661: bipush #31
    //   663: goto -> 1037
    //   666: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   669: goto -> 18
    //   672: ldc_w -765293696
    //   675: goto -> 870
    //   678: getstatic td.fqj : [Ljava/lang/invoke/MethodHandle;
    //   681: iload #10
    //   683: goto -> 172
    //   686: ldc_w 1415524031
    //   689: goto -> 151
    //   692: dup
    //   693: goto -> 49
    //   696: pop
    //   697: goto -> 737
    //   700: aload_2
    //   701: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   704: goto -> 600
    //   707: bipush #91
    //   709: goto -> 859
    //   712: ixor
    //   713: goto -> 910
    //   716: ldc_w 1361857459
    //   719: goto -> 109
    //   722: ixor
    //   723: goto -> 448
    //   726: ishr
    //   727: swap
    //   728: bipush #12
    //   730: goto -> 97
    //   733: isub
    //   734: goto -> 974
    //   737: goto -> 202
    //   740: dup
    //   741: getstatic td.fqj : [Ljava/lang/invoke/MethodHandle;
    //   744: swap
    //   745: iload #10
    //   747: goto -> 141
    //   750: pop
    //   751: goto -> 1276
    //   754: ldc_w 65024
    //   757: goto -> 874
    //   760: new java/lang/UnsupportedOperationException
    //   763: dup
    //   764: ldc_w 'Unsupported handle type!'
    //   767: invokespecial <init> : (Ljava/lang/String;)V
    //   770: athrow
    //   771: ldc_w 461153679
    //   774: goto -> 1316
    //   777: isub
    //   778: goto -> 1179
    //   781: ishl
    //   782: ior
    //   783: goto -> 826
    //   786: iadd
    //   787: goto -> 707
    //   790: iconst_0
    //   791: goto -> 1132
    //   794: bipush #14
    //   796: goto -> 1232
    //   799: ldc_w -2108669029
    //   802: iand
    //   803: goto -> 945
    //   806: ldc_w -662500426
    //   809: goto -> 953
    //   812: ixor
    //   813: goto -> 918
    //   816: iand
    //   817: bipush #15
    //   819: goto -> 939
    //   822: ior
    //   823: goto -> 546
    //   826: bipush #92
    //   828: ixor
    //   829: goto -> 628
    //   832: ldc_w 1050478198
    //   835: goto -> 438
    //   838: ldc_w 1279085311
    //   841: goto -> 733
    //   844: ishl
    //   845: goto -> 906
    //   848: bipush #19
    //   850: goto -> 812
    //   853: ldc_w 303739253
    //   856: goto -> 76
    //   859: iadd
    //   860: goto -> 13
    //   863: sipush #212
    //   866: ixor
    //   867: goto -> 1159
    //   870: ixor
    //   871: goto -> 93
    //   874: iand
    //   875: goto -> 1115
    //   878: ixor
    //   879: goto -> 771
    //   882: dup
    //   883: ldc_w 65520
    //   886: goto -> 650
    //   889: dup
    //   890: ifnonnull -> 18
    //   893: goto -> 696
    //   896: isub
    //   897: goto -> 341
    //   900: sipush #235
    //   903: goto -> 198
    //   906: ior
    //   907: goto -> 1047
    //   910: swap
    //   911: aastore
    //   912: goto -> 700
    //   915: goto -> 1159
    //   918: sipush #162
    //   921: goto -> 896
    //   924: dup_x1
    //   925: iushr
    //   926: goto -> 374
    //   929: ldc_w 382412936
    //   932: goto -> 428
    //   935: pop
    //   936: goto -> 357
    //   939: ishr
    //   940: swap
    //   941: iconst_1
    //   942: goto -> 781
    //   945: iadd
    //   946: goto -> 915
    //   949: iadd
    //   950: goto -> 1236
    //   953: isub
    //   954: goto -> 672
    //   957: bipush #83
    //   959: goto -> 1064
    //   962: iadd
    //   963: goto -> 994
    //   966: isub
    //   967: goto -> 1126
    //   970: ishl
    //   971: goto -> 1308
    //   974: ldc_w 1640687396
    //   977: goto -> 408
    //   980: iand
    //   981: goto -> 296
    //   984: ixor
    //   985: goto -> 900
    //   988: ldc_w 1253526822
    //   991: goto -> 722
    //   994: ldc_w 1716487749
    //   997: goto -> 378
    //   1000: ixor
    //   1001: goto -> 1041
    //   1004: ishr
    //   1005: swap
    //   1006: bipush #12
    //   1008: goto -> 241
    //   1011: sipush #181
    //   1014: goto -> 984
    //   1017: bipush #49
    //   1019: isub
    //   1020: goto -> 432
    //   1023: iand
    //   1024: goto -> 291
    //   1027: pop
    //   1028: goto -> 134
    //   1031: ldc_w 1058763643
    //   1034: goto -> 479
    //   1037: iadd
    //   1038: goto -> 794
    //   1041: ldc_w 229951090
    //   1044: goto -> 712
    //   1047: bipush #48
    //   1049: goto -> 1175
    //   1052: ldc_w 1716487749
    //   1055: goto -> 1000
    //   1058: ldc_w 287438688
    //   1061: goto -> 62
    //   1064: iadd
    //   1065: goto -> 617
    //   1068: iand
    //   1069: iconst_4
    //   1070: goto -> 726
    //   1073: ishr
    //   1074: swap
    //   1075: iconst_4
    //   1076: goto -> 72
    //   1079: isub
    //   1080: goto -> 1031
    //   1083: iadd
    //   1084: goto -> 1149
    //   1087: ixor
    //   1088: goto -> 188
    //   1091: bipush #121
    //   1093: ixor
    //   1094: goto -> 36
    //   1097: ldc_w 1058763643
    //   1100: goto -> 966
    //   1103: iadd
    //   1104: goto -> 87
    //   1107: ixor
    //   1108: goto -> 622
    //   1111: iadd
    //   1112: goto -> 853
    //   1115: bipush #9
    //   1117: goto -> 328
    //   1120: ldc_w 1468462669
    //   1123: goto -> 924
    //   1126: ldc_w 2037159420
    //   1129: goto -> 962
    //   1132: ior
    //   1133: goto -> 929
    //   1136: ixor
    //   1137: goto -> 7
    //   1140: iadd
    //   1141: goto -> 368
    //   1144: ishl
    //   1145: ior
    //   1146: goto -> 1091
    //   1149: goto -> 296
    //   1152: sipush #185
    //   1155: ixor
    //   1156: goto -> 1332
    //   1159: swap
    //   1160: dup
    //   1161: invokevirtual length : ()I
    //   1164: swap
    //   1165: dup_x2
    //   1166: pop
    //   1167: goto -> 454
    //   1170: iconst_1
    //   1171: ior
    //   1172: goto -> 799
    //   1175: isub
    //   1176: goto -> 1246
    //   1179: lookupswitch default -> 760, 1182279834 -> 1320, 1537878064 -> 66, 1632349817 -> 412, 1992730342 -> 666
    //   1220: pop
    //   1221: goto -> 26
    //   1224: i2c
    //   1225: goto -> 1264
    //   1228: ishl
    //   1229: goto -> 3
    //   1232: isub
    //   1233: goto -> 957
    //   1236: ldc_w 1518755153
    //   1239: goto -> 1136
    //   1242: iconst_0
    //   1243: goto -> 317
    //   1246: dup
    //   1247: goto -> 166
    //   1250: ixor
    //   1251: goto -> 113
    //   1254: ldc_w -1427794121
    //   1257: goto -> 806
    //   1260: pop
    //   1261: goto -> 1286
    //   1264: dup
    //   1265: dup2_x2
    //   1266: pop2
    //   1267: dup2_x2
    //   1268: dup2_x1
    //   1269: pop2
    //   1270: invokevirtual setCharAt : (IC)V
    //   1273: goto -> 400
    //   1276: ldc_w -1985802461
    //   1279: goto -> 80
    //   1282: iand
    //   1283: goto -> 268
    //   1286: dup2
    //   1287: invokevirtual charAt : (I)C
    //   1290: goto -> 382
    //   1293: goto -> 700
    //   1296: nop
    //   1297: nop
    //   1298: nop
    //   1299: nop
    //   1300: nop
    //   1301: athrow
    //   1302: ldc_w 303739253
    //   1305: goto -> 949
    //   1308: ior
    //   1309: goto -> 335
    //   1312: isub
    //   1313: goto -> 422
    //   1316: isub
    //   1317: goto -> 273
    //   1320: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1323: goto -> 18
    //   1326: ldc_w 858488605
    //   1329: goto -> 489
    //   1332: dup
    //   1333: goto -> 655
    //   1336: pop2
    //   1337: invokevirtual toString : ()Ljava/lang/String;
    //   1340: astore #5
    //   1342: aload_3
    //   1343: iconst_2
    //   1344: aaload
    //   1345: checkcast java/lang/String
    //   1348: new java/lang/StringBuilder
    //   1351: dup
    //   1352: dup2_x1
    //   1353: pop2
    //   1354: invokespecial <init> : (Ljava/lang/String;)V
    //   1357: ldc_w -284733291
    //   1360: goto -> 260
    //   1363: ldc_w 1518755153
    //   1366: goto -> 462
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\td.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */