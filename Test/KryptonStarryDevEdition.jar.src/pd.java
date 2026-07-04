import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import java.util.Map;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2248;

public class pd extends qup {
  public efi zzk;
  
  public List hen;
  
  public int egl = 11;
  
  public int zhe = 6;
  
  public Map loh;
  
  public int nxa = 40;
  
  public int dzx = 8;
  
  public wc af;
  
  public List kdr;
  
  public int yyo;
  
  public int czyr;
  
  public int ywf;
  
  public static final MethodHandle[] ick = new MethodHandle[(0xC7E51DDF | 0xC28ADBF | 0x142) & 0x4166];
  
  public pd(gb paramgb, efi paramefi) {
    // Byte code:
    //   0: goto -> 83
    //   3: aload_0
    //   4: aload_1
    //   5: putfield bkf : Lgb;
    //   8: aload_0
    //   9: ldc -1122989534
    //   11: ldc 1502785611
    //   13: ldc -1989848113
    //   15: iand
    //   16: ior
    //   17: iconst_0
    //   18: ior
    //   19: ldc 4530304
    //   21: iand
    //   22: ldc 'ﭧ練憎著﨟ﭟ憎練憎裏履'
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   29: checkcast java/lang/StringBuilder
    //   32: goto -> 212
    //   35: <illegal opcode> JNT : ()Lnet/minecraft/class_7922;
    //   40: aload_0
    //   41: <illegal opcode> accept : (Lpd;)Ljava/util/function/Consumer;
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   51: goto -> 311
    //   54: pop2
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   65: aload_0
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   71: aload_0
    //   72: <illegal opcode> run : (Lpd;)Ljava/lang/Runnable;
    //   77: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   82: return
    //   83: ldc 413657184
    //   85: istore #4
    //   87: goto -> 3
    //   90: pop2
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   96: invokespecial <init> : (Ljava/lang/String;)V
    //   99: aload_0
    //   100: bipush #11
    //   102: putfield egl : I
    //   105: aload_0
    //   106: bipush #6
    //   108: putfield zhe : I
    //   111: aload_0
    //   112: bipush #40
    //   114: putfield nxa : I
    //   117: aload_0
    //   118: bipush #8
    //   120: putfield dzx : I
    //   123: aload_0
    //   124: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   129: checkcast wc
    //   132: putfield af : Lwc;
    //   135: aload_0
    //   136: iconst_0
    //   137: putfield yyo : I
    //   140: aload_0
    //   141: iconst_0
    //   142: putfield czyr : I
    //   145: aload_0
    //   146: iconst_0
    //   147: putfield ywf : I
    //   150: aload_0
    //   151: aload_2
    //   152: putfield zzk : Lefi;
    //   155: aload_0
    //   156: aload_2
    //   157: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   162: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   167: checkcast java/util/HashMap
    //   170: putfield loh : Ljava/util/Map;
    //   173: aload_0
    //   174: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   179: checkcast java/util/ArrayList
    //   182: putfield hen : Ljava/util/List;
    //   185: aload_2
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   191: astore_3
    //   192: aload_3
    //   193: ifnull -> 291
    //   196: aload_0
    //   197: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   202: aload_3
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   208: pop
    //   209: goto -> 311
    //   212: swap
    //   213: ldc 1044871308
    //   215: ldc -1680796402
    //   217: iand
    //   218: ldc 440471552
    //   220: ixor
    //   221: dup2
    //   222: if_icmpge -> 90
    //   225: pop
    //   226: dup2
    //   227: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   232: dup
    //   233: ldc 65535
    //   235: iand
    //   236: iconst_0
    //   237: ishr
    //   238: swap
    //   239: bipush #16
    //   241: ishl
    //   242: ior
    //   243: dup
    //   244: ldc 65528
    //   246: iand
    //   247: iconst_3
    //   248: ishr
    //   249: swap
    //   250: bipush #13
    //   252: ishl
    //   253: ior
    //   254: sipush #219
    //   257: iadd
    //   258: sipush #178
    //   261: iadd
    //   262: sipush #187
    //   265: ixor
    //   266: i2c
    //   267: dup
    //   268: dup2_x2
    //   269: pop2
    //   270: dup2_x2
    //   271: dup2_x1
    //   272: pop2
    //   273: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   278: pop
    //   279: ldc -419525744
    //   281: dup
    //   282: iand
    //   283: ldc -419525743
    //   285: ixor
    //   286: iadd
    //   287: swap
    //   288: goto -> 212
    //   291: ldc 966930011
    //   293: ldc_w 181107453
    //   296: swap
    //   297: iushr
    //   298: ldc_w -1955981094
    //   301: ior
    //   302: ldc_w -1149526050
    //   305: iand
    //   306: istore #4
    //   308: goto -> 469
    //   311: ldc_w 900881473
    //   314: ldc_w -2092840945
    //   317: ldc_w -987600212
    //   320: imul
    //   321: ishl
    //   322: ldc_w -308352172
    //   325: ixor
    //   326: istore #4
    //   328: goto -> 469
    //   331: swap
    //   332: ldc_w 827383595
    //   335: ldc_w 49399928
    //   338: iushr
    //   339: bipush #56
    //   341: ixor
    //   342: dup2
    //   343: if_icmpge -> 54
    //   346: pop
    //   347: dup2
    //   348: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   353: sipush #165
    //   356: ixor
    //   357: dup
    //   358: ldc 65528
    //   360: iand
    //   361: iconst_3
    //   362: ishr
    //   363: swap
    //   364: bipush #13
    //   366: ishl
    //   367: ior
    //   368: dup
    //   369: ldc 65528
    //   371: iand
    //   372: iconst_3
    //   373: ishr
    //   374: swap
    //   375: bipush #13
    //   377: ishl
    //   378: ior
    //   379: bipush #105
    //   381: iadd
    //   382: sipush #192
    //   385: iadd
    //   386: i2c
    //   387: dup
    //   388: dup2_x2
    //   389: pop2
    //   390: dup2_x2
    //   391: dup2_x1
    //   392: pop2
    //   393: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   398: pop
    //   399: ldc_w -1847363274
    //   402: ldc_w -992390152
    //   405: dup2
    //   406: ior
    //   407: ior
    //   408: ixor
    //   409: ldc_w 1142424265
    //   412: ixor
    //   413: iadd
    //   414: swap
    //   415: goto -> 331
    //   418: aload_0
    //   419: aload_0
    //   420: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   425: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   430: checkcast java/util/ArrayList
    //   433: putfield kdr : Ljava/util/List;
    //   436: aload_0
    //   437: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   442: ldc_w -570680549
    //   445: ldc_w -1198127261
    //   448: imul
    //   449: iconst_0
    //   450: ior
    //   451: ldc_w -391102322
    //   454: iand
    //   455: ldc_w '쨚쾚캚틚츚콚쇚쇚쇚'
    //   458: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   463: checkcast java/lang/StringBuilder
    //   466: goto -> 331
    //   469: iload #4
    //   471: ldc_w 2019323770
    //   474: ixor
    //   475: ldc_w 1245570105
    //   478: iadd
    //   479: ldc_w 241201892
    //   482: isub
    //   483: ldc_w 627758503
    //   486: ixor
    //   487: ldc_w 392962133
    //   490: isub
    //   491: ldc_w 948341770
    //   494: isub
    //   495: lookupswitch default -> 418, -1165586189 -> 35, 1490187205 -> 418
  }
  
  public String rnw() {
    // Byte code:
    //   0: goto -> 67
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lefi;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   19: aload_0
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   30: istore_2
    //   31: astore_1
    //   32: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   37: checkcast java/lang/StringBuilder
    //   40: ldc_w -138054388
    //   43: ldc_w 1224229035
    //   46: dup_x1
    //   47: ixor
    //   48: ishr
    //   49: ldc_w 9564289
    //   52: ixor
    //   53: ldc_w 'ưర೰ৰ௰說ǰ೰ర೰ධ෰￯說'
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   61: checkcast java/lang/StringBuilder
    //   64: goto -> 129
    //   67: ldc_w 244146014
    //   70: istore_3
    //   71: goto -> 3
    //   74: ldc_w 1875140785
    //   77: ldc_w 1348914430
    //   80: isub
    //   81: ldc_w -929814352
    //   84: ixor
    //   85: istore_3
    //   86: goto -> 557
    //   89: pop2
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   100: aload_1
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   106: ldc_w 912239323
    //   109: dup
    //   110: ior
    //   111: ldc_w 912239323
    //   114: ixor
    //   115: ldc_w 'ǽǿ'
    //   118: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   123: checkcast java/lang/StringBuilder
    //   126: goto -> 146
    //   129: ldc_w -763766461
    //   132: dup
    //   133: imul
    //   134: ldc_w -1337274649
    //   137: ior
    //   138: ldc_w -1312100633
    //   141: iand
    //   142: istore_3
    //   143: goto -> 333
    //   146: ldc_w 252553286
    //   149: ldc_w 287692034
    //   152: iadd
    //   153: ldc_w -2023406959
    //   156: ixor
    //   157: istore_3
    //   158: goto -> 333
    //   161: ldc_w 847754894
    //   164: dup
    //   165: imul
    //   166: ldc_w 1680454584
    //   169: ior
    //   170: ldc_w 2125070267
    //   173: iand
    //   174: istore_3
    //   175: goto -> 557
    //   178: swap
    //   179: ldc_w -1176010192
    //   182: ldc_w 351474282
    //   185: imul
    //   186: ldc_w -1802287122
    //   189: ixor
    //   190: dup2
    //   191: if_icmpge -> 74
    //   194: pop
    //   195: dup2
    //   196: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   201: bipush #50
    //   203: iadd
    //   204: sipush #162
    //   207: isub
    //   208: dup
    //   209: ldc_w 65472
    //   212: iand
    //   213: bipush #6
    //   215: ishr
    //   216: swap
    //   217: bipush #10
    //   219: ishl
    //   220: ior
    //   221: bipush #124
    //   223: iadd
    //   224: bipush #63
    //   226: isub
    //   227: i2c
    //   228: dup
    //   229: dup2_x2
    //   230: pop2
    //   231: dup2_x2
    //   232: dup2_x1
    //   233: pop2
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   239: pop
    //   240: ldc_w -1282977168
    //   243: ldc_w -113705105
    //   246: ldc_w 1575224528
    //   249: iand
    //   250: iadd
    //   251: ldc_w 212293297
    //   254: ixor
    //   255: iadd
    //   256: swap
    //   257: goto -> 129
    //   260: swap
    //   261: ldc_w 1184250121
    //   264: ldc_w -1066665354
    //   267: ixor
    //   268: ldc_w -2030189705
    //   271: ixor
    //   272: dup2
    //   273: if_icmpge -> 161
    //   276: pop
    //   277: dup2
    //   278: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   283: sipush #145
    //   286: isub
    //   287: sipush #138
    //   290: isub
    //   291: sipush #226
    //   294: isub
    //   295: sipush #222
    //   298: isub
    //   299: bipush #16
    //   301: ixor
    //   302: i2c
    //   303: dup
    //   304: dup2_x2
    //   305: pop2
    //   306: dup2_x2
    //   307: dup2_x1
    //   308: pop2
    //   309: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   314: pop
    //   315: ldc_w 1191495999
    //   318: ldc_w -1805328202
    //   321: dup_x1
    //   322: ior
    //   323: ixor
    //   324: ldc_w 1124075784
    //   327: ixor
    //   328: iadd
    //   329: swap
    //   330: goto -> 523
    //   333: iload_3
    //   334: ldc_w 485054617
    //   337: iadd
    //   338: ldc_w 1332555302
    //   341: ixor
    //   342: ldc_w 1267946844
    //   345: ixor
    //   346: ldc_w 644858070
    //   349: iadd
    //   350: ldc_w 1541331851
    //   353: isub
    //   354: ldc_w 1686605801
    //   357: iadd
    //   358: lookupswitch default -> 260, -485988720 -> 260, -270903236 -> 436, -110972370 -> 178
    //   392: pop2
    //   393: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   398: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   403: iload_2
    //   404: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   409: ldc_w -1336123923
    //   412: ldc_w -40407878
    //   415: imul
    //   416: iconst_0
    //   417: ior
    //   418: ldc_w 21512396
    //   421: iand
    //   422: ldc_w '͍͚͎͖̋͗̾̔'
    //   425: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   430: checkcast java/lang/StringBuilder
    //   433: goto -> 523
    //   436: swap
    //   437: ldc_w 846555304
    //   440: ldc_w -1587406918
    //   443: ldc_w 1380787529
    //   446: imul
    //   447: isub
    //   448: iconst_0
    //   449: ior
    //   450: ldc_w -2038352893
    //   453: iand
    //   454: dup2
    //   455: if_icmpge -> 616
    //   458: pop
    //   459: dup2
    //   460: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   465: sipush #143
    //   468: ixor
    //   469: sipush #203
    //   472: isub
    //   473: bipush #21
    //   475: isub
    //   476: sipush #154
    //   479: ixor
    //   480: dup
    //   481: ldc_w 49152
    //   484: iand
    //   485: bipush #14
    //   487: ishr
    //   488: swap
    //   489: iconst_2
    //   490: ishl
    //   491: ior
    //   492: i2c
    //   493: dup
    //   494: dup2_x2
    //   495: pop2
    //   496: dup2_x2
    //   497: dup2_x1
    //   498: pop2
    //   499: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   504: pop
    //   505: ldc_w -889267418
    //   508: ldc_w -1052348194
    //   511: isub
    //   512: iconst_1
    //   513: ior
    //   514: ldc_w -2080303689
    //   517: iand
    //   518: iadd
    //   519: swap
    //   520: goto -> 146
    //   523: ldc_w -652649142
    //   526: dup
    //   527: isub
    //   528: ldc_w -1708641907
    //   531: ior
    //   532: ldc_w -1153548337
    //   535: iand
    //   536: istore_3
    //   537: goto -> 333
    //   540: pop2
    //   541: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   546: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   551: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   556: areturn
    //   557: iload_3
    //   558: ldc_w 515421849
    //   561: iadd
    //   562: ldc_w 991325502
    //   565: iadd
    //   566: ldc_w 93705446
    //   569: isub
    //   570: ldc_w 1803526705
    //   573: isub
    //   574: ldc_w 150400928
    //   577: ixor
    //   578: ldc_w 1448259885
    //   581: ixor
    //   582: lookupswitch default -> 89, -1912996022 -> 392, -1641596594 -> 89, 298269429 -> 540
    //   616: ldc_w -353396585
    //   619: dup
    //   620: ior
    //   621: ldc_w 5008784
    //   624: ixor
    //   625: istore_3
    //   626: goto -> 557
  }
  
  public int rvj() {
    return 580;
  }
  
  public int hc() {
    return 460;
  }
  
  public void pn(mv parammv, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6, float paramFloat) {
    // Byte code:
    //   0: goto -> 2536
    //   3: aload_0
    //   4: aload_0
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   10: iload #35
    //   12: <illegal opcode> JNT : (II)I
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   22: aload_0
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   28: istore #32
    //   30: goto -> 3017
    //   33: ldc_w 1928030255
    //   36: ldc_w -1489531806
    //   39: imul
    //   40: ldc_w -209826664
    //   43: ixor
    //   44: istore #49
    //   46: goto -> 1268
    //   49: bipush #35
    //   51: bipush #35
    //   53: bipush #40
    //   55: sipush #255
    //   58: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   63: checkcast pw
    //   66: astore #46
    //   68: goto -> 374
    //   71: pop2
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   77: goto -> 2544
    //   80: iload #49
    //   82: ldc_w 875640301
    //   85: iadd
    //   86: ldc_w 158766345
    //   89: isub
    //   90: ldc_w 1302489876
    //   93: isub
    //   94: ldc_w 173644580
    //   97: iadd
    //   98: ldc_w 328965707
    //   101: iadd
    //   102: ldc_w 262651124
    //   105: isub
    //   106: lookupswitch default -> 725, -1975394144 -> 725, 946770719 -> 3, 1292120396 -> 1320
    //   140: iload #45
    //   142: ifeq -> 3037
    //   145: aload_0
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   151: aload #44
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   158: checkcast pw
    //   161: astore #47
    //   163: aload_1
    //   164: iconst_0
    //   165: iconst_0
    //   166: iconst_0
    //   167: sipush #200
    //   170: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   175: checkcast pw
    //   178: iload #42
    //   180: bipush #40
    //   182: iadd
    //   183: bipush #14
    //   185: isub
    //   186: i2d
    //   187: iload #43
    //   189: iconst_2
    //   190: iadd
    //   191: i2d
    //   192: iload #42
    //   194: bipush #40
    //   196: iadd
    //   197: iconst_2
    //   198: isub
    //   199: i2d
    //   200: iload #43
    //   202: bipush #14
    //   204: iadd
    //   205: i2d
    //   206: ldc2_w 3.0
    //   209: ldc2_w 3.0
    //   212: ldc2_w 3.0
    //   215: ldc2_w 3.0
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   223: aload_1
    //   224: aload #47
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   231: aload #47
    //   233: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   238: aload #47
    //   240: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   245: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   250: checkcast pw
    //   253: iload #42
    //   255: bipush #40
    //   257: iadd
    //   258: bipush #13
    //   260: isub
    //   261: i2d
    //   262: iload #43
    //   264: iconst_3
    //   265: iadd
    //   266: i2d
    //   267: iload #42
    //   269: bipush #40
    //   271: iadd
    //   272: iconst_3
    //   273: isub
    //   274: i2d
    //   275: iload #43
    //   277: bipush #13
    //   279: iadd
    //   280: i2d
    //   281: ldc2_w 2.0
    //   284: ldc2_w 2.0
    //   287: ldc2_w 2.0
    //   290: ldc2_w 2.0
    //   293: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   298: goto -> 3037
    //   301: pop2
    //   302: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   307: iload #12
    //   309: iload #10
    //   311: iconst_2
    //   312: idiv
    //   313: iadd
    //   314: i2d
    //   315: dload #16
    //   317: ldc2_w 2.0
    //   320: ddiv
    //   321: dsub
    //   322: iload #9
    //   324: bipush #8
    //   326: iadd
    //   327: i2d
    //   328: aload #15
    //   330: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   335: pop2
    //   336: aload_0
    //   337: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   342: iconst_1
    //   343: if_icmpne -> 2753
    //   346: sipush #255
    //   349: iconst_1
    //   350: <illegal opcode> JNT : (II)Lpw;
    //   355: goto -> 2149
    //   358: ldc_w 16583397
    //   361: ldc_w -723139606
    //   364: imul
    //   365: ldc_w 1711290003
    //   368: ixor
    //   369: istore #49
    //   371: goto -> 1691
    //   374: ldc_w -374799766
    //   377: ldc_w -2085675618
    //   380: iadd
    //   381: ldc_w 1124866247
    //   384: ior
    //   385: ldc_w 2140125663
    //   388: iand
    //   389: istore #49
    //   391: goto -> 1474
    //   394: pop2
    //   395: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   400: <illegal opcode> JNT : ()Lpw;
    //   405: iload #43
    //   407: iload #39
    //   409: iload #40
    //   411: iload #41
    //   413: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   418: aload_0
    //   419: aload_1
    //   420: ldc_w 2071231181
    //   423: ldc_w -1413500432
    //   426: iand
    //   427: ldc_w 724840640
    //   430: ixor
    //   431: ldc_w 'Ӥঀ६ड़ঘѐӜঀঀ'
    //   434: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   439: checkcast java/lang/StringBuilder
    //   442: goto -> 2737
    //   445: iload_2
    //   446: bipush #20
    //   448: iadd
    //   449: istore #26
    //   451: aload_0
    //   452: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   457: ifne -> 3053
    //   460: iload #23
    //   462: iload #25
    //   464: iadd
    //   465: bipush #15
    //   467: iadd
    //   468: goto -> 1369
    //   471: aload #31
    //   473: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   478: ifeq -> 2335
    //   481: aload_0
    //   482: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   487: ifne -> 358
    //   490: ldc_w 1267821845
    //   493: ldc_w -1600309161
    //   496: iand
    //   497: iconst_0
    //   498: ior
    //   499: ldc_w -821815958
    //   502: iand
    //   503: ldc_w '¸ÙÌÖÙÍÕÝÐÙßØÎ'
    //   506: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   511: checkcast java/lang/StringBuilder
    //   514: goto -> 3070
    //   517: iload #49
    //   519: ldc_w 131771957
    //   522: isub
    //   523: ldc_w 463214976
    //   526: isub
    //   527: ldc_w 551329558
    //   530: isub
    //   531: ldc_w 1689333800
    //   534: ixor
    //   535: ldc_w 1692958258
    //   538: isub
    //   539: ldc_w 1886850044
    //   542: isub
    //   543: lookupswitch default -> 829, -557665383 -> 829, -438814357 -> 3168, 1639786427 -> 2936
    //   576: aload_1
    //   577: aload #46
    //   579: iload #42
    //   581: i2d
    //   582: iload #43
    //   584: i2d
    //   585: iload #42
    //   587: bipush #40
    //   589: iadd
    //   590: i2d
    //   591: iload #43
    //   593: bipush #40
    //   595: iadd
    //   596: i2d
    //   597: ldc2_w 4.0
    //   600: ldc2_w 4.0
    //   603: ldc2_w 4.0
    //   606: ldc2_w 4.0
    //   609: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   614: aload_1
    //   615: aload #44
    //   617: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   622: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   627: checkcast net/minecraft/class_1799
    //   630: iload #42
    //   632: iload #43
    //   634: bipush #40
    //   636: fconst_2
    //   637: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;IIIF)V
    //   642: iload #6
    //   644: iload #42
    //   646: if_icmplt -> 1140
    //   649: iload #6
    //   651: iload #42
    //   653: bipush #40
    //   655: iadd
    //   656: if_icmpgt -> 1140
    //   659: iload #7
    //   661: iload #43
    //   663: if_icmplt -> 1140
    //   666: iload #7
    //   668: iload #43
    //   670: bipush #40
    //   672: iadd
    //   673: if_icmpgt -> 1140
    //   676: aload_1
    //   677: sipush #200
    //   680: iconst_1
    //   681: <illegal opcode> JNT : (II)Lpw;
    //   686: iload #42
    //   688: i2d
    //   689: iload #43
    //   691: i2d
    //   692: iload #42
    //   694: bipush #40
    //   696: iadd
    //   697: i2d
    //   698: iload #43
    //   700: bipush #40
    //   702: iadd
    //   703: i2d
    //   704: ldc2_w 4.0
    //   707: ldc2_w 4.0
    //   710: ldc2_w 4.0
    //   713: ldc2_w 4.0
    //   716: dconst_1
    //   717: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDDD)V
    //   722: goto -> 1140
    //   725: iload #33
    //   727: bipush #6
    //   729: if_icmple -> 1812
    //   732: bipush #6
    //   734: istore #36
    //   736: iload #26
    //   738: iload #28
    //   740: iadd
    //   741: iload #36
    //   743: isub
    //   744: iconst_5
    //   745: isub
    //   746: istore #37
    //   748: iload #27
    //   750: iconst_5
    //   751: iadd
    //   752: istore #38
    //   754: iload #30
    //   756: bipush #10
    //   758: isub
    //   759: istore #39
    //   761: aload_1
    //   762: bipush #20
    //   764: bipush #20
    //   766: bipush #25
    //   768: sipush #150
    //   771: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   776: checkcast pw
    //   779: iload #37
    //   781: i2d
    //   782: iload #38
    //   784: i2d
    //   785: iload #37
    //   787: iload #36
    //   789: iadd
    //   790: i2d
    //   791: iload #38
    //   793: iload #39
    //   795: iadd
    //   796: i2d
    //   797: ldc2_w 3.0
    //   800: ldc2_w 3.0
    //   803: ldc2_w 3.0
    //   806: ldc2_w 3.0
    //   809: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   814: iload #35
    //   816: ifle -> 1653
    //   819: iload #32
    //   821: i2f
    //   822: iload #35
    //   824: i2f
    //   825: fdiv
    //   826: goto -> 1870
    //   829: swap
    //   830: ldc_w -1309981677
    //   833: ldc_w 31763063
    //   836: ishr
    //   837: sipush #-153
    //   840: ixor
    //   841: dup2
    //   842: if_icmpge -> 1111
    //   845: pop
    //   846: dup2
    //   847: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   852: bipush #43
    //   854: iadd
    //   855: dup
    //   856: ldc 65535
    //   858: iand
    //   859: iconst_0
    //   860: ishr
    //   861: swap
    //   862: bipush #16
    //   864: ishl
    //   865: ior
    //   866: dup
    //   867: ldc_w 57344
    //   870: iand
    //   871: bipush #13
    //   873: ishr
    //   874: swap
    //   875: iconst_3
    //   876: ishl
    //   877: ior
    //   878: bipush #121
    //   880: isub
    //   881: sipush #128
    //   884: isub
    //   885: i2c
    //   886: dup
    //   887: dup2_x2
    //   888: pop2
    //   889: dup2_x2
    //   890: dup2_x1
    //   891: pop2
    //   892: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   897: pop
    //   898: ldc_w -1160585336
    //   901: ldc_w -1222943361
    //   904: swap
    //   905: ixor
    //   906: ldc_w 231310070
    //   909: ixor
    //   910: iadd
    //   911: swap
    //   912: goto -> 2522
    //   915: pop2
    //   916: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   921: aload_0
    //   922: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   927: iload #42
    //   929: iload #39
    //   931: iload #40
    //   933: iload #41
    //   935: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   940: aload_0
    //   941: aload_1
    //   942: ldc_w -944224012
    //   945: ldc_w -1197412030
    //   948: imul
    //   949: iconst_0
    //   950: ior
    //   951: ldc_w 67465235
    //   954: iand
    //   955: ldc_w '殴⾴ִ⮴឴ᦴ'
    //   958: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   963: checkcast java/lang/StringBuilder
    //   966: goto -> 1536
    //   969: pop2
    //   970: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   975: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   980: iload #48
    //   982: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   987: ldc_w ')'
    //   990: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   995: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1000: astore #19
    //   1002: aload_1
    //   1003: aload #19
    //   1005: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   1010: dstore #20
    //   1012: aload_1
    //   1013: aload #19
    //   1015: iload #13
    //   1017: iload #10
    //   1019: iconst_2
    //   1020: idiv
    //   1021: iadd
    //   1022: i2d
    //   1023: dload #20
    //   1025: ldc2_w 2.0
    //   1028: ddiv
    //   1029: dsub
    //   1030: iload #9
    //   1032: bipush #8
    //   1034: iadd
    //   1035: i2d
    //   1036: aload #15
    //   1038: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   1043: pop2
    //   1044: iload_2
    //   1045: bipush #20
    //   1047: iadd
    //   1048: istore #22
    //   1050: iload #9
    //   1052: iload #11
    //   1054: iadd
    //   1055: bipush #10
    //   1057: iadd
    //   1058: istore #23
    //   1060: iload #4
    //   1062: bipush #40
    //   1064: isub
    //   1065: istore #24
    //   1067: bipush #30
    //   1069: istore #25
    //   1071: aload_0
    //   1072: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1077: ifne -> 445
    //   1080: aload_0
    //   1081: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   1086: aload_1
    //   1087: iload #22
    //   1089: i2d
    //   1090: iload #23
    //   1092: i2d
    //   1093: iload #24
    //   1095: i2d
    //   1096: iload #25
    //   1098: i2d
    //   1099: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDD)V
    //   1104: goto -> 445
    //   1107: fconst_0
    //   1108: goto -> 1870
    //   1111: ldc_w -1133662446
    //   1114: ldc_w 2067440631
    //   1117: iand
    //   1118: ldc_w 1194609704
    //   1121: ior
    //   1122: ldc_w 1463058239
    //   1125: iand
    //   1126: istore #49
    //   1128: goto -> 2791
    //   1131: aload_0
    //   1132: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1137: goto -> 2257
    //   1140: ldc_w -666720179
    //   1143: ldc_w -906619320
    //   1146: ixor
    //   1147: ldc_w 1677730284
    //   1150: ior
    //   1151: ldc_w -294885890
    //   1154: iand
    //   1155: istore #49
    //   1157: goto -> 1474
    //   1160: astore #14
    //   1162: aload_1
    //   1163: aload #14
    //   1165: iload #12
    //   1167: i2d
    //   1168: iload #9
    //   1170: i2d
    //   1171: iload #12
    //   1173: iload #10
    //   1175: iadd
    //   1176: i2d
    //   1177: iload #9
    //   1179: iload #11
    //   1181: iadd
    //   1182: i2d
    //   1183: ldc2_w 5.0
    //   1186: ldc2_w 5.0
    //   1189: ldc2_w 5.0
    //   1192: ldc2_w 5.0
    //   1195: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   1200: sipush #245
    //   1203: sipush #245
    //   1206: sipush #245
    //   1209: sipush #255
    //   1212: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1217: checkcast pw
    //   1220: astore #15
    //   1222: aload_1
    //   1223: ldc_w -1724743219
    //   1226: ldc_w 975768116
    //   1229: ishr
    //   1230: iconst_0
    //   1231: ior
    //   1232: sipush #588
    //   1235: iand
    //   1236: ldc_w '毌ퟌퟌ忌ퟌ폌쏌ꏌ'
    //   1239: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1244: checkcast java/lang/StringBuilder
    //   1247: goto -> 2416
    //   1250: ldc_w -1364789831
    //   1253: dup
    //   1254: iadd
    //   1255: ldc_w -2037316435
    //   1258: ior
    //   1259: ldc_w -1611555667
    //   1262: iand
    //   1263: istore #49
    //   1265: goto -> 2791
    //   1268: iload #49
    //   1270: ldc_w 1639642085
    //   1273: iadd
    //   1274: ldc_w 1875536291
    //   1277: isub
    //   1278: ldc_w 952662467
    //   1281: iadd
    //   1282: ldc_w 856398748
    //   1285: iadd
    //   1286: ldc_w 1902743674
    //   1289: isub
    //   1290: ldc_w 1769309842
    //   1293: ixor
    //   1294: lookupswitch default -> 1550, 864910035 -> 1550, 1222405663 -> 2655
    //   1320: aload #31
    //   1322: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1327: bipush #66
    //   1329: <illegal opcode> JNT : (II)I
    //   1334: istore #36
    //   1336: iload #32
    //   1338: bipush #11
    //   1340: imul
    //   1341: istore #37
    //   1343: iload #37
    //   1345: iload #36
    //   1347: iadd
    //   1348: aload #31
    //   1350: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1355: <illegal opcode> JNT : (II)I
    //   1360: istore #38
    //   1362: iload #37
    //   1364: istore #39
    //   1366: goto -> 1832
    //   1369: istore #27
    //   1371: iload #4
    //   1373: bipush #40
    //   1375: isub
    //   1376: istore #28
    //   1378: aload_0
    //   1379: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1384: istore #29
    //   1386: iload #29
    //   1388: iload #27
    //   1390: aload_0
    //   1391: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1396: isub
    //   1397: isub
    //   1398: bipush #75
    //   1400: isub
    //   1401: istore #30
    //   1403: aload_1
    //   1404: bipush #25
    //   1406: bipush #25
    //   1408: bipush #30
    //   1410: sipush #255
    //   1413: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   1418: checkcast pw
    //   1421: iload #26
    //   1423: i2d
    //   1424: iload #27
    //   1426: i2d
    //   1427: iload #26
    //   1429: iload #28
    //   1431: iadd
    //   1432: i2d
    //   1433: iload #27
    //   1435: iload #30
    //   1437: iadd
    //   1438: i2d
    //   1439: ldc2_w 5.0
    //   1442: ldc2_w 5.0
    //   1445: ldc2_w 5.0
    //   1448: ldc2_w 5.0
    //   1451: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   1456: aload_0
    //   1457: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1462: ifne -> 2235
    //   1465: aload_0
    //   1466: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   1471: goto -> 1633
    //   1474: iload #49
    //   1476: ldc_w 1529123413
    //   1479: ixor
    //   1480: ldc_w 1502199168
    //   1483: isub
    //   1484: ldc_w 1465927672
    //   1487: isub
    //   1488: ldc_w 579637794
    //   1491: ixor
    //   1492: ldc_w 223233174
    //   1495: iadd
    //   1496: ldc_w 1301486329
    //   1499: iadd
    //   1500: lookupswitch default -> 576, -456468329 -> 3317, -57436529 -> 576, 125534194 -> 140
    //   1536: ldc_w 996784740
    //   1539: dup
    //   1540: ixor
    //   1541: ldc_w -1744770932
    //   1544: ixor
    //   1545: istore #49
    //   1547: goto -> 517
    //   1550: swap
    //   1551: ldc_w -1316620116
    //   1554: ldc_w -1361064295
    //   1557: iushr
    //   1558: bipush #87
    //   1560: ixor
    //   1561: dup2
    //   1562: if_icmpge -> 2773
    //   1565: pop
    //   1566: dup2
    //   1567: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1572: dup
    //   1573: ldc 65528
    //   1575: iand
    //   1576: iconst_3
    //   1577: ishr
    //   1578: swap
    //   1579: bipush #13
    //   1581: ishl
    //   1582: ior
    //   1583: dup
    //   1584: ldc_w 57344
    //   1587: iand
    //   1588: bipush #13
    //   1590: ishr
    //   1591: swap
    //   1592: iconst_3
    //   1593: ishl
    //   1594: ior
    //   1595: bipush #94
    //   1597: isub
    //   1598: bipush #105
    //   1600: isub
    //   1601: bipush #93
    //   1603: iadd
    //   1604: i2c
    //   1605: dup
    //   1606: dup2_x2
    //   1607: pop2
    //   1608: dup2_x2
    //   1609: dup2_x1
    //   1610: pop2
    //   1611: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1616: pop
    //   1617: ldc_w 1615825501
    //   1620: ldc_w -1945276916
    //   1623: imul
    //   1624: ldc_w -1813548451
    //   1627: ixor
    //   1628: iadd
    //   1629: swap
    //   1630: goto -> 3070
    //   1633: astore #31
    //   1635: aload_0
    //   1636: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1641: ifne -> 1131
    //   1644: aload_0
    //   1645: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1650: goto -> 2257
    //   1653: ldc_w 666717390
    //   1656: ldc_w 394734358
    //   1659: dup_x1
    //   1660: imul
    //   1661: ishr
    //   1662: ldc_w 2028809734
    //   1665: ior
    //   1666: ldc_w -17879066
    //   1669: iand
    //   1670: istore #49
    //   1672: goto -> 1691
    //   1675: ldc_w 628636631
    //   1678: ldc_w 56886017
    //   1681: iadd
    //   1682: ldc_w -778560339
    //   1685: ixor
    //   1686: istore #49
    //   1688: goto -> 1691
    //   1691: iload #49
    //   1693: ldc_w 1834505012
    //   1696: ixor
    //   1697: ldc_w 1751711369
    //   1700: iadd
    //   1701: ldc_w 1532736035
    //   1704: isub
    //   1705: ldc_w 261170043
    //   1708: isub
    //   1709: ldc_w 1567276249
    //   1712: iadd
    //   1713: ldc_w 1086349273
    //   1716: ixor
    //   1717: lookupswitch default -> 1107, -1346172708 -> 471, -1160197902 -> 2009, 500152416 -> 2498, 811351503 -> 1107
    //   1760: iload #49
    //   1762: ldc_w 69223972
    //   1765: isub
    //   1766: ldc_w 584880799
    //   1769: ixor
    //   1770: ldc_w 1693013416
    //   1773: iadd
    //   1774: ldc_w 1872061544
    //   1777: ixor
    //   1778: ldc_w 1491997920
    //   1781: isub
    //   1782: ldc_w 1112589299
    //   1785: ixor
    //   1786: lookupswitch default -> 71, -1485326337 -> 71, 1695324636 -> 3061
    //   1812: ldc_w -257823318
    //   1815: ldc_w 745482530
    //   1818: ior
    //   1819: ldc_w 1100247553
    //   1822: ior
    //   1823: ldc_w 1637777153
    //   1826: iand
    //   1827: istore #49
    //   1829: goto -> 80
    //   1832: ldc_w -823238027
    //   1835: dup
    //   1836: iand
    //   1837: ldc_w -232660414
    //   1840: ior
    //   1841: ldc_w -227940773
    //   1844: iand
    //   1845: istore #49
    //   1847: goto -> 1691
    //   1850: ldc_w -571949683
    //   1853: ldc_w -1198200673
    //   1856: isub
    //   1857: ldc_w -608566782
    //   1860: ior
    //   1861: ldc_w -608206021
    //   1864: iand
    //   1865: istore #49
    //   1867: goto -> 2791
    //   1870: fstore #40
    //   1872: ldc_w 40.0
    //   1875: iload #39
    //   1877: i2f
    //   1878: ldc_w 6.0
    //   1881: iload #33
    //   1883: i2f
    //   1884: fdiv
    //   1885: fmul
    //   1886: <illegal opcode> JNT : (FF)F
    //   1891: fstore #41
    //   1893: iload #38
    //   1895: iload #39
    //   1897: i2f
    //   1898: fload #41
    //   1900: fsub
    //   1901: fload #40
    //   1903: fmul
    //   1904: f2i
    //   1905: iadd
    //   1906: istore #42
    //   1908: aload_1
    //   1909: sipush #255
    //   1912: iconst_1
    //   1913: <illegal opcode> JNT : (II)Lpw;
    //   1918: iload #37
    //   1920: i2d
    //   1921: iload #42
    //   1923: i2d
    //   1924: iload #37
    //   1926: iload #36
    //   1928: iadd
    //   1929: i2d
    //   1930: iload #42
    //   1932: i2f
    //   1933: fload #41
    //   1935: fadd
    //   1936: f2d
    //   1937: ldc2_w 3.0
    //   1940: ldc2_w 3.0
    //   1943: ldc2_w 3.0
    //   1946: ldc2_w 3.0
    //   1949: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   1954: goto -> 1812
    //   1957: iload_3
    //   1958: bipush #9
    //   1960: iadd
    //   1961: istore #9
    //   1963: sipush #150
    //   1966: istore #10
    //   1968: bipush #30
    //   1970: istore #11
    //   1972: iload_2
    //   1973: bipush #20
    //   1975: iadd
    //   1976: istore #12
    //   1978: iload #12
    //   1980: iload #10
    //   1982: iadd
    //   1983: bipush #10
    //   1985: iadd
    //   1986: istore #13
    //   1988: aload_0
    //   1989: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1994: ifne -> 3323
    //   1997: sipush #255
    //   2000: iconst_1
    //   2001: <illegal opcode> JNT : (II)Lpw;
    //   2006: goto -> 1160
    //   2009: iload #39
    //   2011: iload #38
    //   2013: if_icmpge -> 1675
    //   2016: iload #39
    //   2018: iload #37
    //   2020: isub
    //   2021: bipush #11
    //   2023: idiv
    //   2024: istore #40
    //   2026: iload #39
    //   2028: iload #37
    //   2030: isub
    //   2031: bipush #11
    //   2033: irem
    //   2034: istore #41
    //   2036: iload #26
    //   2038: iconst_5
    //   2039: iadd
    //   2040: iload #41
    //   2042: iload #34
    //   2044: imul
    //   2045: iadd
    //   2046: istore #42
    //   2048: iload #27
    //   2050: iconst_5
    //   2051: iadd
    //   2052: iload #40
    //   2054: iload #34
    //   2056: imul
    //   2057: iadd
    //   2058: istore #43
    //   2060: aload #31
    //   2062: iload #39
    //   2064: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   2069: checkcast net/minecraft/class_2248
    //   2072: astore #44
    //   2074: aload_0
    //   2075: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   2080: aload #44
    //   2082: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   2087: istore #45
    //   2089: iload #45
    //   2091: ifeq -> 49
    //   2094: aload_0
    //   2095: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   2100: aload #44
    //   2102: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   2107: checkcast pw
    //   2110: astore #47
    //   2112: aload #47
    //   2114: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2119: aload #47
    //   2121: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2126: aload #47
    //   2128: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2133: sipush #150
    //   2136: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2141: checkcast pw
    //   2144: astore #46
    //   2146: goto -> 374
    //   2149: astore #18
    //   2151: aload_1
    //   2152: aload #18
    //   2154: iload #13
    //   2156: i2d
    //   2157: iload #9
    //   2159: i2d
    //   2160: iload #13
    //   2162: iload #10
    //   2164: iadd
    //   2165: i2d
    //   2166: iload #9
    //   2168: iload #11
    //   2170: iadd
    //   2171: i2d
    //   2172: ldc2_w 5.0
    //   2175: ldc2_w 5.0
    //   2178: ldc2_w 5.0
    //   2181: ldc2_w 5.0
    //   2184: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   2189: aload_0
    //   2190: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   2195: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2200: istore #48
    //   2202: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2207: checkcast java/lang/StringBuilder
    //   2210: ldc_w -812951114
    //   2213: ldc_w 415764132
    //   2216: ixor
    //   2217: ldc_w -683452654
    //   2220: ixor
    //   2221: ldc_w '霩✨弨✨ᜨ鼨✨ἨＪ㼪'
    //   2224: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2229: checkcast java/lang/StringBuilder
    //   2232: goto -> 3086
    //   2235: aload_0
    //   2236: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   2241: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   2246: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2251: checkcast java/util/ArrayList
    //   2254: goto -> 1633
    //   2257: istore #32
    //   2259: aload #31
    //   2261: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2266: i2d
    //   2267: ldc2_w 11.0
    //   2270: ddiv
    //   2271: <illegal opcode> JNT : (D)D
    //   2276: d2i
    //   2277: istore #33
    //   2279: bipush #48
    //   2281: istore #34
    //   2283: iconst_0
    //   2284: iload #33
    //   2286: bipush #6
    //   2288: isub
    //   2289: <illegal opcode> JNT : (II)I
    //   2294: istore #35
    //   2296: aload_0
    //   2297: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2302: ifne -> 3297
    //   2305: aload_0
    //   2306: aload_0
    //   2307: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2312: iload #35
    //   2314: <illegal opcode> JNT : (II)I
    //   2319: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   2324: aload_0
    //   2325: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2330: istore #32
    //   2332: goto -> 3017
    //   2335: aload_0
    //   2336: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   2341: iload #29
    //   2343: iadd
    //   2344: bipush #40
    //   2346: isub
    //   2347: istore #39
    //   2349: bipush #100
    //   2351: istore #40
    //   2353: bipush #30
    //   2355: istore #41
    //   2357: iload_2
    //   2358: iload #4
    //   2360: iadd
    //   2361: iload #40
    //   2363: isub
    //   2364: bipush #20
    //   2366: isub
    //   2367: istore #42
    //   2369: iload #42
    //   2371: iload #40
    //   2373: isub
    //   2374: bipush #10
    //   2376: isub
    //   2377: istore #43
    //   2379: iload #43
    //   2381: iload #40
    //   2383: isub
    //   2384: bipush #10
    //   2386: isub
    //   2387: istore #44
    //   2389: aload_0
    //   2390: aload_1
    //   2391: ldc_w 1176919455
    //   2394: dup
    //   2395: iadd
    //   2396: iconst_0
    //   2397: ior
    //   2398: ldc_w 43205697
    //   2401: iand
    //   2402: ldc_w '翾䀀쀀'
    //   2405: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2410: checkcast java/lang/StringBuilder
    //   2413: goto -> 2522
    //   2416: swap
    //   2417: ldc_w -917274440
    //   2420: dup
    //   2421: ishl
    //   2422: bipush #10
    //   2424: ior
    //   2425: ldc_w 1159187294
    //   2428: iand
    //   2429: dup2
    //   2430: if_icmpge -> 3258
    //   2433: pop
    //   2434: dup2
    //   2435: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2440: bipush #60
    //   2442: isub
    //   2443: sipush #152
    //   2446: iadd
    //   2447: bipush #43
    //   2449: ixor
    //   2450: dup
    //   2451: ldc_w 64512
    //   2454: iand
    //   2455: bipush #10
    //   2457: ishr
    //   2458: swap
    //   2459: bipush #6
    //   2461: ishl
    //   2462: ior
    //   2463: sipush #154
    //   2466: ixor
    //   2467: i2c
    //   2468: dup
    //   2469: dup2_x2
    //   2470: pop2
    //   2471: dup2_x2
    //   2472: dup2_x1
    //   2473: pop2
    //   2474: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2479: pop
    //   2480: ldc_w 318553469
    //   2483: ldc_w -457526121
    //   2486: isub
    //   2487: iconst_1
    //   2488: ior
    //   2489: ldc_w 9245977
    //   2492: iand
    //   2493: iadd
    //   2494: swap
    //   2495: goto -> 2416
    //   2498: ldc_w 965568453
    //   2501: ldc_w 1713265593
    //   2504: ishr
    //   2505: bipush #28
    //   2507: ixor
    //   2508: ldc_w '︇ﺋﶯﺷﹿﺋﺻﻛﹻﶯﹻﻣﹿﻣﺻﺟﻣﻟ'
    //   2511: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2516: checkcast java/lang/StringBuilder
    //   2519: goto -> 33
    //   2522: ldc_w 2108316437
    //   2525: dup
    //   2526: imul
    //   2527: ldc_w -1901225213
    //   2530: ixor
    //   2531: istore #49
    //   2533: goto -> 517
    //   2536: ldc_w -230719081
    //   2539: istore #49
    //   2541: goto -> 1957
    //   2544: astore #39
    //   2546: sipush #150
    //   2549: sipush #150
    //   2552: sipush #150
    //   2555: sipush #200
    //   2558: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2563: checkcast pw
    //   2566: astore #40
    //   2568: aload_1
    //   2569: aload #39
    //   2571: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   2576: dstore #41
    //   2578: aload_1
    //   2579: aload #39
    //   2581: iload #26
    //   2583: iload #28
    //   2585: iconst_2
    //   2586: idiv
    //   2587: iadd
    //   2588: i2d
    //   2589: dload #41
    //   2591: ldc2_w 2.0
    //   2594: ddiv
    //   2595: dsub
    //   2596: iload #27
    //   2598: iload #30
    //   2600: iconst_2
    //   2601: idiv
    //   2602: iadd
    //   2603: bipush #10
    //   2605: isub
    //   2606: i2d
    //   2607: aload #40
    //   2609: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   2614: pop2
    //   2615: goto -> 2335
    //   2618: pop2
    //   2619: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2624: bipush #70
    //   2626: bipush #40
    //   2628: bipush #40
    //   2630: sipush #255
    //   2633: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2638: checkcast pw
    //   2641: iload #44
    //   2643: iload #39
    //   2645: iload #40
    //   2647: iload #41
    //   2649: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIII)V
    //   2654: return
    //   2655: swap
    //   2656: ldc_w -555195782
    //   2659: ldc_w -1364669534
    //   2662: ishl
    //   2663: bipush #18
    //   2665: ior
    //   2666: ldc_w -2075762158
    //   2669: iand
    //   2670: dup2
    //   2671: if_icmpge -> 3343
    //   2674: pop
    //   2675: dup2
    //   2676: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2681: dup
    //   2682: ldc_w 65532
    //   2685: iand
    //   2686: iconst_2
    //   2687: ishr
    //   2688: swap
    //   2689: bipush #14
    //   2691: ishl
    //   2692: ior
    //   2693: bipush #94
    //   2695: iadd
    //   2696: sipush #185
    //   2699: isub
    //   2700: sipush #148
    //   2703: ixor
    //   2704: sipush #156
    //   2707: iadd
    //   2708: i2c
    //   2709: dup
    //   2710: dup2_x2
    //   2711: pop2
    //   2712: dup2_x2
    //   2713: dup2_x1
    //   2714: pop2
    //   2715: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2720: pop
    //   2721: ldc_w 1949385021
    //   2724: ldc_w 390442084
    //   2727: iand
    //   2728: ldc_w 335609893
    //   2731: ixor
    //   2732: iadd
    //   2733: swap
    //   2734: goto -> 33
    //   2737: ldc_w 33723578
    //   2740: ldc_w 1975005132
    //   2743: iand
    //   2744: ldc_w 601513716
    //   2747: ixor
    //   2748: istore #49
    //   2750: goto -> 517
    //   2753: bipush #50
    //   2755: bipush #50
    //   2757: bipush #55
    //   2759: sipush #255
    //   2762: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   2767: checkcast pw
    //   2770: goto -> 2149
    //   2773: ldc_w -641831013
    //   2776: dup
    //   2777: imul
    //   2778: ldc_w -765244890
    //   2781: ior
    //   2782: ldc_w -546616729
    //   2785: iand
    //   2786: istore #49
    //   2788: goto -> 1760
    //   2791: iload #49
    //   2793: ldc_w 1440148530
    //   2796: isub
    //   2797: ldc_w 1574489419
    //   2800: ixor
    //   2801: ldc_w 2038660100
    //   2804: ixor
    //   2805: ldc_w 1030643174
    //   2808: iadd
    //   2809: ldc_w 1872407991
    //   2812: ixor
    //   2813: ldc_w 347307644
    //   2816: isub
    //   2817: lookupswitch default -> 2618, -1677479762 -> 394, -1344125903 -> 2618, -113590498 -> 915
    //   2852: swap
    //   2853: ldc_w 595364047
    //   2856: ldc_w -1184111037
    //   2859: ishl
    //   2860: iconst_2
    //   2861: ior
    //   2862: ldc_w -1071959666
    //   2865: iand
    //   2866: dup2
    //   2867: if_icmpge -> 301
    //   2870: pop
    //   2871: dup2
    //   2872: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2877: sipush #253
    //   2880: isub
    //   2881: sipush #149
    //   2884: iadd
    //   2885: bipush #112
    //   2887: ixor
    //   2888: dup
    //   2889: ldc_w 65504
    //   2892: iand
    //   2893: iconst_5
    //   2894: ishr
    //   2895: swap
    //   2896: bipush #11
    //   2898: ishl
    //   2899: ior
    //   2900: bipush #90
    //   2902: isub
    //   2903: i2c
    //   2904: dup
    //   2905: dup2_x2
    //   2906: pop2
    //   2907: dup2_x2
    //   2908: dup2_x1
    //   2909: pop2
    //   2910: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2915: pop
    //   2916: ldc_w -1257461095
    //   2919: ldc_w 1799641731
    //   2922: ldc_w 530538378
    //   2925: iand
    //   2926: imul
    //   2927: ldc_w -1580438605
    //   2930: ixor
    //   2931: iadd
    //   2932: swap
    //   2933: goto -> 2852
    //   2936: swap
    //   2937: ldc_w 432954644
    //   2940: dup
    //   2941: swap
    //   2942: ishl
    //   2943: bipush #6
    //   2945: ior
    //   2946: ldc_w 716153230
    //   2949: iand
    //   2950: dup2
    //   2951: if_icmpge -> 1850
    //   2954: pop
    //   2955: dup2
    //   2956: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2961: bipush #75
    //   2963: iadd
    //   2964: dup
    //   2965: ldc_w 65024
    //   2968: iand
    //   2969: bipush #9
    //   2971: ishr
    //   2972: swap
    //   2973: bipush #7
    //   2975: ishl
    //   2976: ior
    //   2977: sipush #187
    //   2980: ixor
    //   2981: sipush #193
    //   2984: iadd
    //   2985: bipush #116
    //   2987: iadd
    //   2988: i2c
    //   2989: dup
    //   2990: dup2_x2
    //   2991: pop2
    //   2992: dup2_x2
    //   2993: dup2_x1
    //   2994: pop2
    //   2995: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3000: pop
    //   3001: ldc_w -1949824165
    //   3004: ldc_w -1110757340
    //   3007: ior
    //   3008: ldc_w -1077200002
    //   3011: ixor
    //   3012: iadd
    //   3013: swap
    //   3014: goto -> 1536
    //   3017: ldc_w 428573836
    //   3020: ldc_w -1697355308
    //   3023: ishl
    //   3024: ldc_w -1768149419
    //   3027: ior
    //   3028: ldc_w -1629634721
    //   3031: iand
    //   3032: istore #49
    //   3034: goto -> 80
    //   3037: ldc_w 1539236103
    //   3040: ldc_w 1076619860
    //   3043: iand
    //   3044: ldc_w 1195475699
    //   3047: ixor
    //   3048: istore #49
    //   3050: goto -> 1474
    //   3053: iload #23
    //   3055: bipush #15
    //   3057: iadd
    //   3058: goto -> 1369
    //   3061: pop2
    //   3062: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3067: goto -> 2544
    //   3070: ldc_w -1475884873
    //   3073: dup
    //   3074: dup
    //   3075: ixor
    //   3076: ishr
    //   3077: ldc_w -962976339
    //   3080: ixor
    //   3081: istore #49
    //   3083: goto -> 1268
    //   3086: swap
    //   3087: ldc_w 1356302281
    //   3090: ldc_w -517028237
    //   3093: imul
    //   3094: bipush #10
    //   3096: ior
    //   3097: ldc_w 1610746538
    //   3100: iand
    //   3101: dup2
    //   3102: if_icmpge -> 969
    //   3105: pop
    //   3106: dup2
    //   3107: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3112: bipush #11
    //   3114: ixor
    //   3115: sipush #151
    //   3118: iadd
    //   3119: bipush #54
    //   3121: iadd
    //   3122: bipush #19
    //   3124: iadd
    //   3125: dup
    //   3126: ldc_w 63488
    //   3129: iand
    //   3130: bipush #11
    //   3132: ishr
    //   3133: swap
    //   3134: iconst_5
    //   3135: ishl
    //   3136: ior
    //   3137: i2c
    //   3138: dup
    //   3139: dup2_x2
    //   3140: pop2
    //   3141: dup2_x2
    //   3142: dup2_x1
    //   3143: pop2
    //   3144: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3149: pop
    //   3150: ldc_w 236442333
    //   3153: ldc_w 1373329453
    //   3156: isub
    //   3157: iconst_1
    //   3158: ior
    //   3159: ldc_w 1107428623
    //   3162: iand
    //   3163: iadd
    //   3164: swap
    //   3165: goto -> 3086
    //   3168: swap
    //   3169: ldc_w -1205061526
    //   3172: dup
    //   3173: iushr
    //   3174: bipush #9
    //   3176: ior
    //   3177: ldc_w 982541561
    //   3180: iand
    //   3181: dup2
    //   3182: if_icmpge -> 1250
    //   3185: pop
    //   3186: dup2
    //   3187: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3192: dup
    //   3193: ldc_w 61440
    //   3196: iand
    //   3197: bipush #12
    //   3199: ishr
    //   3200: swap
    //   3201: iconst_4
    //   3202: ishl
    //   3203: ior
    //   3204: dup
    //   3205: ldc_w 65472
    //   3208: iand
    //   3209: bipush #6
    //   3211: ishr
    //   3212: swap
    //   3213: bipush #10
    //   3215: ishl
    //   3216: ior
    //   3217: sipush #206
    //   3220: isub
    //   3221: sipush #129
    //   3224: ixor
    //   3225: sipush #167
    //   3228: isub
    //   3229: i2c
    //   3230: dup
    //   3231: dup2_x2
    //   3232: pop2
    //   3233: dup2_x2
    //   3234: dup2_x1
    //   3235: pop2
    //   3236: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3241: pop
    //   3242: ldc_w -764183197
    //   3245: ldc_w -414746665
    //   3248: ishl
    //   3249: ldc_w -1317011455
    //   3252: ixor
    //   3253: iadd
    //   3254: swap
    //   3255: goto -> 2737
    //   3258: pop2
    //   3259: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3264: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   3269: dstore #16
    //   3271: aload_1
    //   3272: ldc_w -789747084
    //   3275: ldc_w -1091339861
    //   3278: ishr
    //   3279: ldc_w -385619
    //   3282: ixor
    //   3283: ldc_w '፸ᤘᤘ྘ᑘᤘᦸᠸᤸᨸ'
    //   3286: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3291: checkcast java/lang/StringBuilder
    //   3294: goto -> 2852
    //   3297: ldc_w 1770386947
    //   3300: ldc_w -1096232052
    //   3303: iushr
    //   3304: ldc_w 1292427472
    //   3307: ior
    //   3308: ldc_w 2111431380
    //   3311: iand
    //   3312: istore #49
    //   3314: goto -> 80
    //   3317: iinc #39, 1
    //   3320: goto -> 1832
    //   3323: bipush #50
    //   3325: bipush #50
    //   3327: bipush #55
    //   3329: sipush #255
    //   3332: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   3337: checkcast pw
    //   3340: goto -> 1160
    //   3343: ldc_w 995370716
    //   3346: dup
    //   3347: ixor
    //   3348: ldc_w -1404474044
    //   3351: ior
    //   3352: ldc_w -1125290641
    //   3355: iand
    //   3356: istore #49
    //   3358: goto -> 1760
  }
  
  public boolean method_25402(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 1190
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   19: checkcast java/util/ArrayList
    //   22: goto -> 597
    //   25: ldc_w 1256401557
    //   28: ldc_w 609913718
    //   31: isub
    //   32: ldc_w -2001666044
    //   35: ior
    //   36: ldc_w -638246707
    //   39: iand
    //   40: istore #37
    //   42: goto -> 1015
    //   45: swap
    //   46: ldc_w 1914684203
    //   49: dup
    //   50: ixor
    //   51: iconst_3
    //   52: ior
    //   53: ldc_w 1350094175
    //   56: iand
    //   57: dup2
    //   58: if_icmpge -> 412
    //   61: pop
    //   62: dup2
    //   63: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   68: dup
    //   69: ldc_w 32768
    //   72: iand
    //   73: bipush #15
    //   75: ishr
    //   76: swap
    //   77: iconst_1
    //   78: ishl
    //   79: ior
    //   80: bipush #40
    //   82: ixor
    //   83: sipush #197
    //   86: ixor
    //   87: sipush #187
    //   90: isub
    //   91: sipush #203
    //   94: ixor
    //   95: i2c
    //   96: dup
    //   97: dup2_x2
    //   98: pop2
    //   99: dup2_x2
    //   100: dup2_x1
    //   101: pop2
    //   102: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   107: pop
    //   108: ldc_w -2003491801
    //   111: ldc_w -405918997
    //   114: ldc_w 1743675870
    //   117: isub
    //   118: iand
    //   119: ldc_w 143982596
    //   122: ixor
    //   123: iadd
    //   124: swap
    //   125: goto -> 45
    //   128: aload_0
    //   129: iload_3
    //   130: i2d
    //   131: iload #4
    //   133: i2d
    //   134: iload #12
    //   136: iload #8
    //   138: iload #9
    //   140: iload #10
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   147: ifeq -> 159
    //   150: aload_0
    //   151: iconst_1
    //   152: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   157: iconst_1
    //   158: ireturn
    //   159: ldc_w 1360830406
    //   162: ldc_w -159553014
    //   165: iand
    //   166: ldc_w -911178856
    //   169: ixor
    //   170: istore #37
    //   172: goto -> 1117
    //   175: aload_0
    //   176: iload_3
    //   177: i2d
    //   178: iload #4
    //   180: i2d
    //   181: iload #18
    //   183: iload #13
    //   185: iload #14
    //   187: iload #15
    //   189: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   194: ifeq -> 1168
    //   197: aload_0
    //   198: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   208: iconst_1
    //   209: ireturn
    //   210: aload_0
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;)Lgb;
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   221: aload #35
    //   223: aload #34
    //   225: aload_0
    //   226: aload #33
    //   228: <illegal opcode> accept : (Lpd;Lnet/minecraft/class_2248;)Ljava/util/function/Consumer;
    //   233: aload_0
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   239: checkcast y
    //   242: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   247: goto -> 1198
    //   250: istore #21
    //   252: iload #5
    //   254: bipush #40
    //   256: isub
    //   257: istore #22
    //   259: iload #6
    //   261: iload #21
    //   263: aload_0
    //   264: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   269: isub
    //   270: isub
    //   271: bipush #75
    //   273: isub
    //   274: istore #23
    //   276: aload_0
    //   277: iload_3
    //   278: i2d
    //   279: iload #4
    //   281: i2d
    //   282: iload #20
    //   284: iload #21
    //   286: iload #22
    //   288: iload #23
    //   290: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   295: ifeq -> 826
    //   298: aload_0
    //   299: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   304: ifne -> 1222
    //   307: aload_0
    //   308: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   313: goto -> 597
    //   316: aload_0
    //   317: aload #33
    //   319: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lpw;
    //   324: astore #34
    //   326: aload_0
    //   327: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   332: aload #33
    //   334: aload #34
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   341: pop
    //   342: goto -> 1198
    //   345: ldc_w 1660041795
    //   348: ldc_w -929091424
    //   351: imul
    //   352: ldc_w -418414470
    //   355: ixor
    //   356: istore #37
    //   358: goto -> 617
    //   361: iload #37
    //   363: ldc_w 680869606
    //   366: iadd
    //   367: ldc_w 707175419
    //   370: iadd
    //   371: ldc_w 636834419
    //   374: isub
    //   375: ldc_w 1263262314
    //   378: isub
    //   379: ldc_w 380363875
    //   382: ixor
    //   383: ldc_w 1277716454
    //   386: ixor
    //   387: lookupswitch default -> 1461, -1829506420 -> 3, 1437024525 -> 1461
    //   412: pop2
    //   413: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   418: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   423: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   428: astore #35
    //   430: goto -> 210
    //   433: aload_0
    //   434: aload_1
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   440: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   445: istore_3
    //   446: aload_0
    //   447: aload_1
    //   448: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   453: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   458: istore #4
    //   460: aload_0
    //   461: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   466: istore #5
    //   468: aload_0
    //   469: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   474: istore #6
    //   476: aload_0
    //   477: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   482: istore #7
    //   484: aload_0
    //   485: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   490: iload #7
    //   492: iadd
    //   493: iconst_1
    //   494: iadd
    //   495: bipush #9
    //   497: iadd
    //   498: istore #8
    //   500: sipush #150
    //   503: istore #9
    //   505: bipush #30
    //   507: istore #10
    //   509: aload_0
    //   510: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   515: bipush #20
    //   517: iadd
    //   518: istore #11
    //   520: iload #11
    //   522: iload #9
    //   524: iadd
    //   525: bipush #10
    //   527: iadd
    //   528: istore #12
    //   530: aload_0
    //   531: iload_3
    //   532: i2d
    //   533: iload #4
    //   535: i2d
    //   536: iload #11
    //   538: iload #8
    //   540: iload #9
    //   542: iload #10
    //   544: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   549: ifeq -> 581
    //   552: aload_0
    //   553: iconst_0
    //   554: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   559: iconst_1
    //   560: ireturn
    //   561: ldc_w 519766986
    //   564: ldc_w 1099650028
    //   567: ishl
    //   568: ldc_w 1615728415
    //   571: ior
    //   572: ldc_w -304091137
    //   575: iand
    //   576: istore #37
    //   578: goto -> 617
    //   581: ldc_w 1302893159
    //   584: ldc_w -2079440577
    //   587: ior
    //   588: ldc_w 2059106024
    //   591: ixor
    //   592: istore #37
    //   594: goto -> 1117
    //   597: astore #24
    //   599: aload_0
    //   600: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   605: ifne -> 1238
    //   608: aload_0
    //   609: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   614: goto -> 684
    //   617: iload #37
    //   619: ldc_w 278432097
    //   622: ixor
    //   623: ldc_w 1168136921
    //   626: iadd
    //   627: ldc_w 1425441923
    //   630: ixor
    //   631: ldc_w 420793451
    //   634: ixor
    //   635: ldc_w 816513807
    //   638: iadd
    //   639: ldc_w 709073874
    //   642: iadd
    //   643: lookupswitch default -> 316, -1935321752 -> 938, -697079648 -> 842, 619160093 -> 316, 715251951 -> 1387
    //   684: istore #25
    //   686: bipush #48
    //   688: istore #26
    //   690: iload #25
    //   692: bipush #11
    //   694: imul
    //   695: istore #27
    //   697: iload_3
    //   698: iload #20
    //   700: isub
    //   701: iconst_5
    //   702: isub
    //   703: istore #28
    //   705: iload #4
    //   707: iload #21
    //   709: isub
    //   710: iconst_5
    //   711: isub
    //   712: istore #29
    //   714: iload #28
    //   716: iload #26
    //   718: idiv
    //   719: istore #30
    //   721: iload #29
    //   723: iload #26
    //   725: idiv
    //   726: istore #31
    //   728: iload #30
    //   730: iflt -> 826
    //   733: iload #30
    //   735: bipush #11
    //   737: if_icmpge -> 826
    //   740: iload #27
    //   742: iload #31
    //   744: bipush #11
    //   746: imul
    //   747: iadd
    //   748: iload #30
    //   750: iadd
    //   751: istore #32
    //   753: iload #32
    //   755: iflt -> 826
    //   758: iload #32
    //   760: aload #24
    //   762: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   767: if_icmpge -> 826
    //   770: aload #24
    //   772: iload #32
    //   774: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   779: checkcast net/minecraft/class_2248
    //   782: astore #33
    //   784: aload_1
    //   785: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   790: ifne -> 993
    //   793: aload_0
    //   794: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   799: aload #33
    //   801: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   806: ifeq -> 345
    //   809: aload_0
    //   810: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   815: aload #33
    //   817: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   822: pop
    //   823: goto -> 1198
    //   826: ldc_w 642299852
    //   829: ldc_w -694011498
    //   832: iushr
    //   833: ldc_w 766118941
    //   836: ixor
    //   837: istore #37
    //   839: goto -> 361
    //   842: aload_0
    //   843: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   848: aload #33
    //   850: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   855: checkcast pw
    //   858: astore #34
    //   860: aload #33
    //   862: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_5250;
    //   867: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   872: astore #35
    //   874: aload #35
    //   876: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   881: bipush #20
    //   883: if_icmple -> 210
    //   886: aload #35
    //   888: iconst_0
    //   889: bipush #17
    //   891: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/String;
    //   896: astore #36
    //   898: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   903: checkcast java/lang/StringBuilder
    //   906: aload #36
    //   908: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   913: ldc_w -1592156579
    //   916: ldc_w 489540430
    //   919: iadd
    //   920: ldc_w -1102616149
    //   923: ixor
    //   924: ldc_w '肦肦肦'
    //   927: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   932: checkcast java/lang/StringBuilder
    //   935: goto -> 45
    //   938: aload_1
    //   939: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   944: iconst_1
    //   945: if_icmpne -> 1198
    //   948: aload_0
    //   949: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   954: aload #33
    //   956: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   961: ifne -> 561
    //   964: aload_0
    //   965: aload #33
    //   967: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lpw;
    //   972: astore #34
    //   974: aload_0
    //   975: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   980: aload #33
    //   982: aload #34
    //   984: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   989: pop
    //   990: goto -> 561
    //   993: ldc_w 997159457
    //   996: dup
    //   997: ldc_w -499592295
    //   1000: iadd
    //   1001: iand
    //   1002: ldc_w 637807319
    //   1005: ior
    //   1006: ldc_w 1719549943
    //   1009: iand
    //   1010: istore #37
    //   1012: goto -> 617
    //   1015: iload #37
    //   1017: ldc_w 591766234
    //   1020: iadd
    //   1021: ldc_w 1085661305
    //   1024: ixor
    //   1025: ldc_w 1132853532
    //   1028: ixor
    //   1029: ldc_w 1917610459
    //   1032: isub
    //   1033: ldc_w 1984909143
    //   1036: iadd
    //   1037: ldc_w 1638912027
    //   1040: isub
    //   1041: lookupswitch default -> 1076, -1636998276 -> 175, -1473047894 -> 1076, 1259983075 -> 1405
    //   1076: iload #8
    //   1078: iload #10
    //   1080: iadd
    //   1081: bipush #10
    //   1083: iadd
    //   1084: istore #19
    //   1086: aload_0
    //   1087: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1092: bipush #20
    //   1094: iadd
    //   1095: istore #20
    //   1097: aload_0
    //   1098: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1103: ifne -> 1214
    //   1106: iload #19
    //   1108: bipush #30
    //   1110: iadd
    //   1111: bipush #15
    //   1113: iadd
    //   1114: goto -> 250
    //   1117: iload #37
    //   1119: ldc_w 373941340
    //   1122: iadd
    //   1123: ldc_w 1378709997
    //   1126: ixor
    //   1127: ldc_w 1924529311
    //   1130: iadd
    //   1131: ldc_w 1447466421
    //   1134: iadd
    //   1135: ldc_w 1774027604
    //   1138: iadd
    //   1139: ldc_w 56951594
    //   1142: isub
    //   1143: lookupswitch default -> 128, -825750884 -> 128, 758132377 -> 1247
    //   1168: ldc_w -626021657
    //   1171: ldc_w -669701217
    //   1174: dup
    //   1175: ixor
    //   1176: ishr
    //   1177: ldc_w 1629503762
    //   1180: ior
    //   1181: ldc_w -475376302
    //   1184: iand
    //   1185: istore #37
    //   1187: goto -> 1015
    //   1190: ldc_w -92913449
    //   1193: istore #37
    //   1195: goto -> 433
    //   1198: ldc_w -149679141
    //   1201: ldc_w -340224881
    //   1204: imul
    //   1205: ldc_w -1036940743
    //   1208: ixor
    //   1209: istore #37
    //   1211: goto -> 617
    //   1214: iload #19
    //   1216: bipush #15
    //   1218: iadd
    //   1219: goto -> 250
    //   1222: ldc_w -253044120
    //   1225: ldc_w -1224673119
    //   1228: ishl
    //   1229: ldc_w 119541717
    //   1232: ixor
    //   1233: istore #37
    //   1235: goto -> 361
    //   1238: aload_0
    //   1239: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1244: goto -> 684
    //   1247: aload_0
    //   1248: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1253: iload #6
    //   1255: iadd
    //   1256: bipush #40
    //   1258: isub
    //   1259: istore #13
    //   1261: bipush #100
    //   1263: istore #14
    //   1265: bipush #30
    //   1267: istore #15
    //   1269: aload_0
    //   1270: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1275: iload #5
    //   1277: iadd
    //   1278: iload #14
    //   1280: isub
    //   1281: bipush #20
    //   1283: isub
    //   1284: istore #16
    //   1286: iload #16
    //   1288: iload #14
    //   1290: isub
    //   1291: bipush #10
    //   1293: isub
    //   1294: istore #17
    //   1296: iload #17
    //   1298: iload #14
    //   1300: isub
    //   1301: bipush #10
    //   1303: isub
    //   1304: istore #18
    //   1306: aload_0
    //   1307: iload_3
    //   1308: i2d
    //   1309: iload #4
    //   1311: i2d
    //   1312: iload #16
    //   1314: iload #13
    //   1316: iload #14
    //   1318: iload #15
    //   1320: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   1325: ifeq -> 25
    //   1328: aload_0
    //   1329: <illegal opcode> JNT : (Ljava/lang/Object;)Lefi;
    //   1334: aload_0
    //   1335: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   1340: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1345: checkcast java/util/HashMap
    //   1348: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1353: aload_0
    //   1354: <illegal opcode> JNT : (Ljava/lang/Object;)Lgb;
    //   1359: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1364: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1369: checkcast fa
    //   1372: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1377: checkcast vp
    //   1380: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1385: iconst_1
    //   1386: ireturn
    //   1387: iconst_1
    //   1388: ireturn
    //   1389: ldc_w -1718415808
    //   1392: ldc_w 1103327145
    //   1395: iand
    //   1396: ldc_w -630736220
    //   1399: ixor
    //   1400: istore #37
    //   1402: goto -> 1015
    //   1405: aload_0
    //   1406: iload_3
    //   1407: i2d
    //   1408: iload #4
    //   1410: i2d
    //   1411: iload #17
    //   1413: iload #13
    //   1415: iload #14
    //   1417: iload #15
    //   1419: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   1424: ifeq -> 1389
    //   1427: aload_0
    //   1428: <illegal opcode> JNT : (Ljava/lang/Object;)Lgb;
    //   1433: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1438: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1443: checkcast fa
    //   1446: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1451: checkcast vp
    //   1454: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1459: iconst_1
    //   1460: ireturn
    //   1461: aload_0
    //   1462: aload_1
    //   1463: iload_2
    //   1464: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)Z
    //   1469: ireturn
  }
  
  public pw qla(class_2248 paramclass_2248) {
    // Byte code:
    //   0: goto -> 91
    //   3: <illegal opcode> JNT : ()Lnet/minecraft/class_7922;
    //   8: aload_1
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2960;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   19: istore_2
    //   20: iload_2
    //   21: i2l
    //   22: <illegal opcode> JNT : (J)Ljava/lang/Object;
    //   27: checkcast java/util/Random
    //   30: astore_3
    //   31: bipush #100
    //   33: aload_3
    //   34: sipush #156
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   42: iadd
    //   43: istore #4
    //   45: bipush #100
    //   47: aload_3
    //   48: sipush #156
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   56: iadd
    //   57: istore #5
    //   59: bipush #100
    //   61: aload_3
    //   62: sipush #156
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;I)I
    //   70: iadd
    //   71: istore #6
    //   73: iload #4
    //   75: iload #5
    //   77: iload #6
    //   79: sipush #255
    //   82: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   87: checkcast pw
    //   90: areturn
    //   91: goto -> 3
  }
  
  public boolean method_25401(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4) {
    // Byte code:
    //   0: goto -> 316
    //   3: aload_0
    //   4: dload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   10: i2d
    //   11: dstore_1
    //   12: aload_0
    //   13: dload_3
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;D)I
    //   19: i2d
    //   20: dstore_3
    //   21: aload_0
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   27: istore #9
    //   29: aload_0
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   35: istore #10
    //   37: aload_0
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   43: istore #11
    //   45: aload_0
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   51: iload #11
    //   53: iadd
    //   54: iconst_1
    //   55: iadd
    //   56: bipush #9
    //   58: iadd
    //   59: istore #12
    //   61: iload #12
    //   63: bipush #30
    //   65: iadd
    //   66: bipush #10
    //   68: iadd
    //   69: istore #13
    //   71: aload_0
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   77: bipush #20
    //   79: iadd
    //   80: istore #14
    //   82: aload_0
    //   83: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   88: ifne -> 421
    //   91: iload #13
    //   93: bipush #30
    //   95: iadd
    //   96: bipush #15
    //   98: iadd
    //   99: goto -> 165
    //   102: dload #7
    //   104: dconst_0
    //   105: dcmpl
    //   106: ifle -> 324
    //   109: aload_0
    //   110: iconst_0
    //   111: aload_0
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   117: iconst_1
    //   118: isub
    //   119: <illegal opcode> JNT : (II)I
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   129: goto -> 502
    //   132: iconst_1
    //   133: ireturn
    //   134: dload #7
    //   136: dconst_0
    //   137: dcmpg
    //   138: ifge -> 502
    //   141: aload_0
    //   142: iload #20
    //   144: aload_0
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   150: iconst_1
    //   151: iadd
    //   152: <illegal opcode> JNT : (II)I
    //   157: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   162: goto -> 502
    //   165: istore #15
    //   167: iload #9
    //   169: bipush #40
    //   171: isub
    //   172: istore #16
    //   174: iload #10
    //   176: iload #15
    //   178: aload_0
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   184: isub
    //   185: isub
    //   186: bipush #75
    //   188: isub
    //   189: istore #17
    //   191: aload_0
    //   192: dload_1
    //   193: dload_3
    //   194: iload #14
    //   196: iload #15
    //   198: iload #16
    //   200: iload #17
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;DDIIII)Z
    //   207: ifeq -> 522
    //   210: aload_0
    //   211: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   216: ifne -> 405
    //   219: aload_0
    //   220: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   225: goto -> 242
    //   228: ldc_w 2141332687
    //   231: dup
    //   232: iushr
    //   233: ldc_w -1119855381
    //   236: ixor
    //   237: istore #21
    //   239: goto -> 546
    //   242: astore #18
    //   244: aload #18
    //   246: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   251: i2d
    //   252: ldc2_w 11.0
    //   255: ddiv
    //   256: <illegal opcode> JNT : (D)D
    //   261: d2i
    //   262: istore #19
    //   264: iconst_0
    //   265: iload #19
    //   267: bipush #6
    //   269: isub
    //   270: <illegal opcode> JNT : (II)I
    //   275: istore #20
    //   277: aload_0
    //   278: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   283: ifne -> 429
    //   286: dload #7
    //   288: dconst_0
    //   289: dcmpl
    //   290: ifle -> 228
    //   293: aload_0
    //   294: iconst_0
    //   295: aload_0
    //   296: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   301: iconst_1
    //   302: isub
    //   303: <illegal opcode> JNT : (II)I
    //   308: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   313: goto -> 502
    //   316: ldc_w 1006444288
    //   319: istore #21
    //   321: goto -> 3
    //   324: ldc_w -540862161
    //   327: ldc_w -24426070
    //   330: isub
    //   331: ldc_w -876328294
    //   334: ixor
    //   335: istore #21
    //   337: goto -> 546
    //   340: iload #21
    //   342: ldc_w 765928908
    //   345: ixor
    //   346: ldc_w 1241707002
    //   349: iadd
    //   350: ldc_w 1505956631
    //   353: ixor
    //   354: ldc_w 157567875
    //   357: isub
    //   358: ldc_w 745121021
    //   361: iadd
    //   362: ldc_w 654709392
    //   365: isub
    //   366: lookupswitch default -> 449, -936589252 -> 392, 1143469379 -> 449
    //   392: aload_0
    //   393: dload_1
    //   394: dload_3
    //   395: dload #5
    //   397: dload #7
    //   399: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Z
    //   404: ireturn
    //   405: ldc_w -540348481
    //   408: ldc_w 376134979
    //   411: ishr
    //   412: ldc_w 297186159
    //   415: ixor
    //   416: istore #21
    //   418: goto -> 340
    //   421: iload #13
    //   423: bipush #15
    //   425: iadd
    //   426: goto -> 165
    //   429: ldc_w 738958702
    //   432: ldc_w 1079910525
    //   435: ixor
    //   436: ldc_w -2002598237
    //   439: ior
    //   440: ldc_w -290789709
    //   443: iand
    //   444: istore #21
    //   446: goto -> 546
    //   449: aload_0
    //   450: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   455: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   460: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   465: checkcast java/util/ArrayList
    //   468: goto -> 242
    //   471: dload #7
    //   473: dconst_0
    //   474: dcmpg
    //   475: ifge -> 502
    //   478: aload_0
    //   479: iload #20
    //   481: aload_0
    //   482: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   487: iconst_1
    //   488: iadd
    //   489: <illegal opcode> JNT : (II)I
    //   494: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   499: goto -> 502
    //   502: ldc_w -1054083691
    //   505: ldc_w 421392804
    //   508: ishr
    //   509: ldc_w 35586066
    //   512: ior
    //   513: ldc_w 727647127
    //   516: iand
    //   517: istore #21
    //   519: goto -> 546
    //   522: ldc_w 1371193365
    //   525: ldc_w 714375785
    //   528: ldc_w -1862201932
    //   531: iand
    //   532: isub
    //   533: ldc_w 642024454
    //   536: ior
    //   537: ldc_w -296974969
    //   540: iand
    //   541: istore #21
    //   543: goto -> 340
    //   546: iload #21
    //   548: ldc_w 815093200
    //   551: isub
    //   552: ldc_w 1559653375
    //   555: iadd
    //   556: ldc_w 2074223312
    //   559: isub
    //   560: ldc_w 770695681
    //   563: ixor
    //   564: ldc_w 1127142467
    //   567: isub
    //   568: ldc_w 1249506937
    //   571: isub
    //   572: lookupswitch default -> 471, -1301829037 -> 134, 585461079 -> 102, 1756680131 -> 471, 1770604983 -> 132
  }
  
  public boolean method_25404(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 22
    //   3: ldc_w 313431215
    //   6: ldc_w 1645578974
    //   9: iand
    //   10: ldc_w -382906244
    //   13: ior
    //   14: ldc_w -33727874
    //   17: iand
    //   18: istore_2
    //   19: goto -> 70
    //   22: ldc_w -317643543
    //   25: istore_2
    //   26: goto -> 145
    //   29: ldc_w 1803410638
    //   32: ldc_w 2111502755
    //   35: ishr
    //   36: ldc_w 442870072
    //   39: ixor
    //   40: istore_2
    //   41: goto -> 70
    //   44: aload_0
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   50: ifne -> 29
    //   53: aload_0
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   59: aload_1
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   65: ifeq -> 29
    //   68: iconst_1
    //   69: ireturn
    //   70: iload_2
    //   71: ldc_w 451728789
    //   74: ixor
    //   75: ldc_w 318076408
    //   78: isub
    //   79: ldc_w 548698160
    //   82: ixor
    //   83: ldc_w 1135848207
    //   86: ixor
    //   87: ldc_w 194879734
    //   90: ixor
    //   91: ldc_w 1629887316
    //   94: isub
    //   95: lookupswitch default -> 224, 657481958 -> 44, 826607521 -> 224, 1034736602 -> 216
    //   128: ldc_w 1710719918
    //   131: ldc_w 133018579
    //   134: dup_x1
    //   135: ixor
    //   136: imul
    //   137: ldc_w 1776589133
    //   140: ixor
    //   141: istore_2
    //   142: goto -> 70
    //   145: aload_1
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   151: sipush #256
    //   154: if_icmpne -> 3
    //   157: aload_0
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;)Lefi;
    //   163: aload_0
    //   164: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   174: checkcast java/util/HashMap
    //   177: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   182: aload_0
    //   183: <illegal opcode> JNT : (Ljava/lang/Object;)Lgb;
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   193: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   198: checkcast fa
    //   201: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   206: checkcast vp
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   214: iconst_1
    //   215: ireturn
    //   216: aload_0
    //   217: aload_1
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   223: ireturn
    //   224: aload_1
    //   225: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   230: sipush #257
    //   233: if_icmpne -> 128
    //   236: aload_0
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;)Lefi;
    //   242: aload_0
    //   243: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   248: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   253: checkcast java/util/HashMap
    //   256: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   261: aload_0
    //   262: <illegal opcode> JNT : (Ljava/lang/Object;)Lgb;
    //   267: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   272: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   277: checkcast fa
    //   280: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   285: checkcast vp
    //   288: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   293: iconst_1
    //   294: ireturn
  }
  
  public boolean method_25400(class_11905 paramclass_11905) {
    // Byte code:
    //   0: goto -> 27
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: ifne -> 25
    //   12: aload_0
    //   13: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   18: aload_1
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   24: ireturn
    //   25: iconst_1
    //   26: ireturn
    //   27: goto -> 3
  }
  
  public void olt() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 67
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   22: astore_1
    //   23: aload_0
    //   24: aload_0
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   35: aload_1
    //   36: <illegal opcode> test : (Ljava/lang/String;)Ljava/util/function/Predicate;
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/stream/Stream;
    //   46: <illegal opcode> JNT : ()Ljava/util/stream/Collector;
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   56: checkcast java/util/List
    //   59: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/List;)V
    //   64: goto -> 109
    //   67: aload_0
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;)Lwc;
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   83: ifeq -> 6
    //   86: aload_0
    //   87: aload_0
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/List;
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   98: checkcast java/util/ArrayList
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/List;)V
    //   106: goto -> 109
    //   109: aload_0
    //   110: iconst_0
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   116: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1257
    //   3: ixor
    //   4: goto -> 1326
    //   7: ldc_w 1372373057
    //   10: goto -> 1036
    //   13: iand
    //   14: iconst_2
    //   15: goto -> 105
    //   18: ior
    //   19: goto -> 1148
    //   22: i2c
    //   23: goto -> 548
    //   26: ldc_w 649712248
    //   29: goto -> 789
    //   32: sipush #153
    //   35: goto -> 1303
    //   38: aload_0
    //   39: aload #7
    //   41: aload #6
    //   43: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   46: goto -> 274
    //   49: bipush #25
    //   51: isub
    //   52: goto -> 808
    //   55: ior
    //   56: goto -> 81
    //   59: ldc_w 1825439793
    //   62: goto -> 154
    //   65: dup
    //   66: ldc_w 65408
    //   69: iand
    //   70: bipush #7
    //   72: ishr
    //   73: swap
    //   74: bipush #9
    //   76: ishl
    //   77: ior
    //   78: goto -> 124
    //   81: sipush #216
    //   84: goto -> 1322
    //   87: ishr
    //   88: swap
    //   89: bipush #13
    //   91: goto -> 241
    //   94: bipush #9
    //   96: goto -> 1137
    //   99: ldc_w 1293297345
    //   102: goto -> 1059
    //   105: ishr
    //   106: swap
    //   107: bipush #14
    //   109: goto -> 870
    //   112: ldc_w 1221327778
    //   115: goto -> 1280
    //   118: ldc_w 1221327778
    //   121: goto -> 1236
    //   124: dup
    //   125: ldc_w 65024
    //   128: iand
    //   129: bipush #9
    //   131: ishr
    //   132: swap
    //   133: bipush #7
    //   135: ishl
    //   136: ior
    //   137: goto -> 609
    //   140: aload_3
    //   141: iconst_4
    //   142: aaload
    //   143: checkcast java/lang/Integer
    //   146: invokevirtual intValue : ()I
    //   149: istore #10
    //   151: goto -> 634
    //   154: isub
    //   155: goto -> 1121
    //   158: isub
    //   159: goto -> 235
    //   162: aload_0
    //   163: aload #7
    //   165: aload #5
    //   167: aload #6
    //   169: ldc pd
    //   171: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   174: goto -> 274
    //   177: i2c
    //   178: goto -> 405
    //   181: ldc_w -1070774856
    //   184: goto -> 1063
    //   187: iadd
    //   188: goto -> 727
    //   191: ishr
    //   192: swap
    //   193: bipush #12
    //   195: goto -> 393
    //   198: iand
    //   199: goto -> 214
    //   202: ior
    //   203: goto -> 536
    //   206: imul
    //   207: goto -> 181
    //   210: aaload
    //   211: goto -> 257
    //   214: iconst_0
    //   215: goto -> 452
    //   218: ldc_w 1223678011
    //   221: goto -> 1339
    //   224: iadd
    //   225: goto -> 446
    //   228: dup
    //   229: ldc_w 65532
    //   232: goto -> 13
    //   235: ldc_w 1293297345
    //   238: goto -> 489
    //   241: ishl
    //   242: ior
    //   243: goto -> 564
    //   246: dup
    //   247: ldc_w 32768
    //   250: goto -> 864
    //   253: ior
    //   254: goto -> 766
    //   257: dup
    //   258: ifnonnull -> 274
    //   261: goto -> 1100
    //   264: iadd
    //   265: goto -> 1104
    //   268: ldc_w -1027604479
    //   271: goto -> 1127
    //   274: dup
    //   275: getstatic pd.ick : [Ljava/lang/invoke/MethodHandle;
    //   278: swap
    //   279: iload #10
    //   281: goto -> 992
    //   284: pop
    //   285: goto -> 776
    //   288: bipush #72
    //   290: isub
    //   291: goto -> 998
    //   294: iadd
    //   295: goto -> 628
    //   298: ldc_w 1825439793
    //   301: goto -> 693
    //   304: ior
    //   305: goto -> 1073
    //   308: pop2
    //   309: invokevirtual toString : ()Ljava/lang/String;
    //   312: astore #5
    //   314: aload_3
    //   315: iconst_2
    //   316: aaload
    //   317: checkcast java/lang/String
    //   320: new java/lang/StringBuilder
    //   323: dup
    //   324: dup2_x1
    //   325: pop2
    //   326: invokespecial <init> : (Ljava/lang/String;)V
    //   329: ldc_w 1205778533
    //   332: goto -> 417
    //   335: ishl
    //   336: ior
    //   337: goto -> 1198
    //   340: dup
    //   341: goto -> 1311
    //   344: imul
    //   345: goto -> 1043
    //   348: dup
    //   349: goto -> 1186
    //   352: ldc_w 2028869402
    //   355: goto -> 401
    //   358: aload_3
    //   359: iconst_0
    //   360: aaload
    //   361: checkcast java/lang/Integer
    //   364: invokevirtual intValue : ()I
    //   367: istore #4
    //   369: aload_3
    //   370: iconst_1
    //   371: aaload
    //   372: checkcast java/lang/String
    //   375: new java/lang/StringBuilder
    //   378: dup
    //   379: dup2_x1
    //   380: pop2
    //   381: invokespecial <init> : (Ljava/lang/String;)V
    //   384: ldc_w -1918211205
    //   387: goto -> 1013
    //   390: goto -> 1219
    //   393: ishl
    //   394: goto -> 253
    //   397: iadd
    //   398: goto -> 986
    //   401: isub
    //   402: goto -> 1162
    //   405: dup
    //   406: dup2_x2
    //   407: pop2
    //   408: dup2_x2
    //   409: dup2_x1
    //   410: pop2
    //   411: invokevirtual setCharAt : (IC)V
    //   414: goto -> 284
    //   417: ldc_w -979481738
    //   420: goto -> 344
    //   423: aload_0
    //   424: aload #7
    //   426: aload #5
    //   428: aload #6
    //   430: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   433: goto -> 274
    //   436: ldc_w 631161295
    //   439: goto -> 1154
    //   442: iadd
    //   443: goto -> 210
    //   446: ldc_w 2072611855
    //   449: goto -> 1032
    //   452: ishr
    //   453: swap
    //   454: bipush #16
    //   456: goto -> 709
    //   459: swap
    //   460: bipush #14
    //   462: ishl
    //   463: ior
    //   464: goto -> 602
    //   467: ldc_w 403181575
    //   470: iand
    //   471: goto -> 577
    //   474: ixor
    //   475: goto -> 1109
    //   478: ldc_w 381748237
    //   481: goto -> 886
    //   484: iconst_1
    //   485: ior
    //   486: goto -> 1355
    //   489: iadd
    //   490: goto -> 7
    //   493: astore_0
    //   494: new java/lang/invoke/MutableCallSite
    //   497: dup
    //   498: aload_0
    //   499: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   502: areturn
    //   503: isub
    //   504: goto -> 99
    //   507: new java/lang/UnsupportedOperationException
    //   510: dup
    //   511: ldc_w 'Unsupported handle type!'
    //   514: invokespecial <init> : (Ljava/lang/String;)V
    //   517: athrow
    //   518: iadd
    //   519: goto -> 697
    //   522: pop
    //   523: goto -> 642
    //   526: ldc_w 1125679181
    //   529: goto -> 264
    //   532: pop
    //   533: goto -> 1343
    //   536: ldc_w 23085600
    //   539: goto -> 560
    //   542: ldc_w 1604392664
    //   545: goto -> 158
    //   548: dup
    //   549: dup2_x2
    //   550: pop2
    //   551: dup2_x2
    //   552: dup2_x1
    //   553: pop2
    //   554: invokevirtual setCharAt : (IC)V
    //   557: goto -> 1144
    //   560: iand
    //   561: goto -> 797
    //   564: dup
    //   565: ldc 65535
    //   567: goto -> 1350
    //   570: dup2
    //   571: if_icmpge -> 308
    //   574: goto -> 532
    //   577: iadd
    //   578: goto -> 390
    //   581: iadd
    //   582: goto -> 526
    //   585: dup2
    //   586: goto -> 858
    //   589: pop
    //   590: goto -> 759
    //   593: iand
    //   594: iconst_3
    //   595: goto -> 87
    //   598: iadd
    //   599: goto -> 756
    //   602: sipush #211
    //   605: isub
    //   606: goto -> 1172
    //   609: dup
    //   610: ldc_w 65504
    //   613: iand
    //   614: iconst_5
    //   615: ishr
    //   616: swap
    //   617: bipush #11
    //   619: ishl
    //   620: ior
    //   621: goto -> 746
    //   624: iand
    //   625: goto -> 1219
    //   628: ldc_w 855324769
    //   631: goto -> 1117
    //   634: getstatic pd.ick : [Ljava/lang/invoke/MethodHandle;
    //   637: iload #10
    //   639: goto -> 1362
    //   642: dup2
    //   643: invokevirtual charAt : (I)C
    //   646: goto -> 1081
    //   649: pop
    //   650: goto -> 909
    //   653: ishl
    //   654: ior
    //   655: goto -> 228
    //   658: i2c
    //   659: goto -> 340
    //   662: ldc_w 1032594947
    //   665: goto -> 294
    //   668: ishr
    //   669: swap
    //   670: iconst_1
    //   671: goto -> 335
    //   674: sipush #200
    //   677: goto -> 474
    //   680: aload_0
    //   681: aload #7
    //   683: aload #5
    //   685: aload #6
    //   687: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   690: goto -> 274
    //   693: isub
    //   694: goto -> 218
    //   697: dup
    //   698: goto -> 1378
    //   701: ixor
    //   702: goto -> 662
    //   705: ixor
    //   706: goto -> 436
    //   709: ishl
    //   710: goto -> 55
    //   713: dup
    //   714: ldc 65535
    //   716: iand
    //   717: iconst_0
    //   718: ishr
    //   719: swap
    //   720: bipush #16
    //   722: ishl
    //   723: ior
    //   724: goto -> 890
    //   727: ldc_w 662618508
    //   730: goto -> 1253
    //   733: sipush #163
    //   736: ixor
    //   737: goto -> 1094
    //   740: ldc_w 534638510
    //   743: goto -> 701
    //   746: bipush #75
    //   748: iadd
    //   749: goto -> 177
    //   752: ishl
    //   753: goto -> 304
    //   756: goto -> 797
    //   759: dup2
    //   760: invokevirtual charAt : (I)C
    //   763: goto -> 1179
    //   766: sipush #207
    //   769: goto -> 1204
    //   772: iand
    //   773: goto -> 94
    //   776: ldc_w -314323641
    //   779: goto -> 964
    //   782: ishr
    //   783: swap
    //   784: bipush #16
    //   786: goto -> 653
    //   789: iadd
    //   790: goto -> 112
    //   793: iand
    //   794: goto -> 1168
    //   797: swap
    //   798: dup
    //   799: invokevirtual length : ()I
    //   802: swap
    //   803: dup_x2
    //   804: pop
    //   805: goto -> 585
    //   808: dup
    //   809: ldc_w 65532
    //   812: iand
    //   813: iconst_2
    //   814: ishr
    //   815: swap
    //   816: bipush #14
    //   818: ishl
    //   819: ior
    //   820: goto -> 288
    //   823: pop2
    //   824: invokevirtual toString : ()Ljava/lang/String;
    //   827: ldc pd
    //   829: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   832: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   835: astore #6
    //   837: aload_3
    //   838: iconst_3
    //   839: aaload
    //   840: checkcast java/lang/String
    //   843: new java/lang/StringBuilder
    //   846: dup
    //   847: dup2_x1
    //   848: pop2
    //   849: invokespecial <init> : (Ljava/lang/String;)V
    //   852: ldc_w 655523325
    //   855: goto -> 1131
    //   858: if_icmpge -> 823
    //   861: goto -> 522
    //   864: iand
    //   865: bipush #15
    //   867: goto -> 668
    //   870: ishl
    //   871: ior
    //   872: goto -> 733
    //   875: swap
    //   876: dup
    //   877: invokevirtual length : ()I
    //   880: swap
    //   881: dup_x2
    //   882: pop
    //   883: goto -> 1383
    //   886: isub
    //   887: goto -> 352
    //   890: dup
    //   891: ldc_w 65534
    //   894: iand
    //   895: iconst_1
    //   896: ishr
    //   897: swap
    //   898: bipush #15
    //   900: ishl
    //   901: ior
    //   902: goto -> 65
    //   905: iand
    //   906: goto -> 1284
    //   909: ldc_w -1512636268
    //   912: goto -> 1240
    //   915: lookupswitch default -> 507, 431661221 -> 423, 956165016 -> 38, 1403171188 -> 680, 1721884329 -> 423, 1783750201 -> 162
    //   964: dup
    //   965: ishl
    //   966: goto -> 1208
    //   969: ishr
    //   970: swap
    //   971: bipush #11
    //   973: goto -> 752
    //   976: iadd
    //   977: goto -> 1040
    //   980: ldc_w 1604392664
    //   983: goto -> 503
    //   986: ldc_w 662618508
    //   989: goto -> 1113
    //   992: ldc_w 1390617633
    //   995: goto -> 397
    //   998: dup
    //   999: ldc_w 49152
    //   1002: iand
    //   1003: bipush #14
    //   1005: ishr
    //   1006: swap
    //   1007: iconst_2
    //   1008: ishl
    //   1009: ior
    //   1010: goto -> 713
    //   1013: dup
    //   1014: swap
    //   1015: iadd
    //   1016: goto -> 1374
    //   1019: ldc_w 76224532
    //   1022: goto -> 1085
    //   1025: ldc_w 65532
    //   1028: iand
    //   1029: goto -> 1288
    //   1032: isub
    //   1033: goto -> 1067
    //   1036: iadd
    //   1037: goto -> 1368
    //   1040: goto -> 875
    //   1043: iconst_0
    //   1044: goto -> 202
    //   1047: ldc_w 329714134
    //   1050: goto -> 705
    //   1053: ldc_w -756323284
    //   1056: goto -> 1019
    //   1059: iadd
    //   1060: goto -> 1192
    //   1063: ixor
    //   1064: goto -> 875
    //   1067: ldc_w 289230976
    //   1070: goto -> 1307
    //   1073: dup
    //   1074: goto -> 1297
    //   1077: ior
    //   1078: goto -> 1089
    //   1081: dup
    //   1082: goto -> 1025
    //   1085: ishl
    //   1086: goto -> 268
    //   1089: bipush #31
    //   1091: goto -> 518
    //   1094: bipush #46
    //   1096: ixor
    //   1097: goto -> 658
    //   1100: pop
    //   1101: goto -> 358
    //   1104: swap
    //   1105: aastore
    //   1106: goto -> 1332
    //   1109: dup
    //   1110: goto -> 1213
    //   1113: ixor
    //   1114: goto -> 59
    //   1117: iadd
    //   1118: goto -> 915
    //   1121: ldc_w 1223678011
    //   1124: goto -> 3
    //   1127: ixor
    //   1128: goto -> 976
    //   1131: ldc_w 627453464
    //   1134: goto -> 206
    //   1137: ishr
    //   1138: swap
    //   1139: bipush #7
    //   1141: goto -> 1293
    //   1144: pop
    //   1145: goto -> 1053
    //   1148: ldc_w 8923393
    //   1151: goto -> 624
    //   1154: isub
    //   1155: goto -> 478
    //   1158: iadd
    //   1159: goto -> 118
    //   1162: ldc_w 954489804
    //   1165: goto -> 224
    //   1168: iconst_4
    //   1169: goto -> 191
    //   1172: sipush #238
    //   1175: isub
    //   1176: goto -> 246
    //   1179: sipush #190
    //   1182: iadd
    //   1183: goto -> 674
    //   1186: ldc_w 65520
    //   1189: goto -> 793
    //   1192: ldc_w 1372373057
    //   1195: goto -> 581
    //   1198: bipush #50
    //   1200: iadd
    //   1201: goto -> 1230
    //   1204: iadd
    //   1205: goto -> 22
    //   1208: iconst_1
    //   1209: ior
    //   1210: goto -> 467
    //   1213: ldc_w 65504
    //   1216: goto -> 905
    //   1219: swap
    //   1220: dup
    //   1221: invokevirtual length : ()I
    //   1224: swap
    //   1225: dup_x2
    //   1226: pop
    //   1227: goto -> 570
    //   1230: dup
    //   1231: ldc 65528
    //   1233: goto -> 593
    //   1236: ixor
    //   1237: goto -> 980
    //   1240: ldc_w 1683647051
    //   1243: iushr
    //   1244: goto -> 484
    //   1247: if_icmpge -> 1260
    //   1250: goto -> 589
    //   1253: ixor
    //   1254: goto -> 298
    //   1257: goto -> 140
    //   1260: pop2
    //   1261: invokevirtual toString : ()Ljava/lang/String;
    //   1264: iconst_0
    //   1265: ldc pd
    //   1267: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1270: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1273: astore #7
    //   1275: iload #4
    //   1277: goto -> 1047
    //   1280: ixor
    //   1281: goto -> 542
    //   1284: iconst_5
    //   1285: goto -> 969
    //   1288: iconst_2
    //   1289: ishr
    //   1290: goto -> 459
    //   1293: ishl
    //   1294: goto -> 1077
    //   1297: ldc_w 65024
    //   1300: goto -> 772
    //   1303: iadd
    //   1304: goto -> 348
    //   1307: ixor
    //   1308: goto -> 740
    //   1311: dup2_x2
    //   1312: pop2
    //   1313: dup2_x2
    //   1314: dup2_x1
    //   1315: pop2
    //   1316: invokevirtual setCharAt : (IC)V
    //   1319: goto -> 649
    //   1322: ixor
    //   1323: goto -> 32
    //   1326: ldc_w 649712248
    //   1329: goto -> 1158
    //   1332: aload_2
    //   1333: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1336: goto -> 493
    //   1339: ixor
    //   1340: goto -> 26
    //   1343: dup2
    //   1344: invokevirtual charAt : (I)C
    //   1347: goto -> 49
    //   1350: iand
    //   1351: iconst_0
    //   1352: goto -> 782
    //   1355: ldc_w 1024001041
    //   1358: iand
    //   1359: goto -> 598
    //   1362: ldc_w 1390617633
    //   1365: goto -> 187
    //   1368: ldc_w 1125679181
    //   1371: goto -> 442
    //   1374: iconst_0
    //   1375: goto -> 18
    //   1378: ldc 65535
    //   1380: goto -> 198
    //   1383: dup2
    //   1384: goto -> 1247
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1188
    //   3: goto -> 471
    //   6: ldc_w 1785498515
    //   9: goto -> 764
    //   12: iadd
    //   13: goto -> 524
    //   16: isub
    //   17: goto -> 878
    //   20: ldc_w -2119427454
    //   23: goto -> 306
    //   26: iand
    //   27: goto -> 704
    //   30: ldc_w -231030712
    //   33: goto -> 739
    //   36: ixor
    //   37: goto -> 488
    //   40: bipush #13
    //   42: goto -> 49
    //   45: pop
    //   46: goto -> 1159
    //   49: ishr
    //   50: swap
    //   51: iconst_3
    //   52: goto -> 972
    //   55: iand
    //   56: goto -> 120
    //   59: ishl
    //   60: ior
    //   61: goto -> 672
    //   64: aload_2
    //   65: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   68: goto -> 632
    //   71: sipush #219
    //   74: goto -> 494
    //   77: isub
    //   78: goto -> 399
    //   81: swap
    //   82: dup
    //   83: invokevirtual length : ()I
    //   86: swap
    //   87: dup_x2
    //   88: pop
    //   89: goto -> 371
    //   92: isub
    //   93: goto -> 125
    //   96: ishl
    //   97: goto -> 1197
    //   100: ldc_w 1635429640
    //   103: goto -> 791
    //   106: isub
    //   107: goto -> 678
    //   110: sipush #229
    //   113: goto -> 1115
    //   116: ior
    //   117: goto -> 259
    //   120: bipush #7
    //   122: goto -> 360
    //   125: ldc_w 1640839067
    //   128: goto -> 528
    //   131: ixor
    //   132: goto -> 222
    //   135: ixor
    //   136: goto -> 448
    //   139: dup
    //   140: goto -> 1366
    //   143: dup2_x2
    //   144: pop2
    //   145: dup2_x2
    //   146: dup2_x1
    //   147: pop2
    //   148: invokevirtual setCharAt : (IC)V
    //   151: goto -> 265
    //   154: pop
    //   155: goto -> 227
    //   158: isub
    //   159: goto -> 1327
    //   162: bipush #65
    //   164: goto -> 657
    //   167: ldc_w 1900846899
    //   170: goto -> 193
    //   173: pop
    //   174: goto -> 290
    //   177: ldc_w 1578110992
    //   180: goto -> 325
    //   183: isub
    //   184: goto -> 1191
    //   187: ldc_w 1539915029
    //   190: goto -> 467
    //   193: ixor
    //   194: goto -> 1147
    //   197: sipush #239
    //   200: ixor
    //   201: goto -> 810
    //   204: ixor
    //   205: goto -> 1383
    //   208: ldc_w 44504551
    //   211: goto -> 1036
    //   214: ixor
    //   215: goto -> 760
    //   218: ixor
    //   219: goto -> 1086
    //   222: bipush #22
    //   224: goto -> 106
    //   227: dup2
    //   228: invokevirtual charAt : (I)C
    //   231: goto -> 1235
    //   234: iconst_0
    //   235: istore #11
    //   237: aload_3
    //   238: iconst_4
    //   239: aaload
    //   240: checkcast java/lang/Integer
    //   243: invokevirtual intValue : ()I
    //   246: istore #10
    //   248: goto -> 557
    //   251: pop
    //   252: goto -> 629
    //   255: ixor
    //   256: goto -> 941
    //   259: sipush #202
    //   262: goto -> 131
    //   265: pop
    //   266: goto -> 20
    //   269: ior
    //   270: goto -> 139
    //   273: sipush #204
    //   276: goto -> 1303
    //   279: ldc_w 65024
    //   282: iand
    //   283: goto -> 405
    //   286: iand
    //   287: goto -> 1106
    //   290: ldc_w -1218968339
    //   293: goto -> 1211
    //   296: ishr
    //   297: swap
    //   298: iconst_5
    //   299: goto -> 1053
    //   302: iand
    //   303: goto -> 1058
    //   306: dup
    //   307: ixor
    //   308: goto -> 930
    //   311: iand
    //   312: goto -> 471
    //   315: ldc_w 2015687630
    //   318: goto -> 387
    //   321: iadd
    //   322: goto -> 551
    //   325: iand
    //   326: goto -> 81
    //   329: iadd
    //   330: goto -> 1333
    //   333: pop2
    //   334: invokevirtual toString : ()Ljava/lang/String;
    //   337: astore #5
    //   339: aload_3
    //   340: iconst_2
    //   341: aaload
    //   342: checkcast java/lang/String
    //   345: new java/lang/StringBuilder
    //   348: dup
    //   349: dup2_x1
    //   350: pop2
    //   351: invokespecial <init> : (Ljava/lang/String;)V
    //   354: ldc_w 124901
    //   357: goto -> 1082
    //   360: ishr
    //   361: swap
    //   362: bipush #9
    //   364: goto -> 367
    //   367: ishl
    //   368: goto -> 1248
    //   371: dup2
    //   372: goto -> 1063
    //   375: iushr
    //   376: goto -> 1032
    //   379: ior
    //   380: goto -> 177
    //   383: i2c
    //   384: goto -> 947
    //   387: ixor
    //   388: goto -> 208
    //   391: pop
    //   392: goto -> 30
    //   395: ixor
    //   396: goto -> 514
    //   399: ldc_w 1945077323
    //   402: goto -> 183
    //   405: bipush #9
    //   407: ishr
    //   408: goto -> 1170
    //   411: goto -> 418
    //   414: ixor
    //   415: goto -> 733
    //   418: swap
    //   419: dup
    //   420: invokevirtual length : ()I
    //   423: swap
    //   424: dup_x2
    //   425: pop
    //   426: goto -> 543
    //   429: iadd
    //   430: goto -> 3
    //   433: ldc_w -530204511
    //   436: goto -> 311
    //   439: ishr
    //   440: swap
    //   441: iconst_5
    //   442: goto -> 646
    //   445: goto -> 81
    //   448: aaload
    //   449: goto -> 959
    //   452: ishl
    //   453: ior
    //   454: goto -> 1307
    //   457: iadd
    //   458: goto -> 411
    //   461: ldc_w 65408
    //   464: goto -> 286
    //   467: iadd
    //   468: goto -> 315
    //   471: swap
    //   472: dup
    //   473: invokevirtual length : ()I
    //   476: swap
    //   477: dup_x2
    //   478: pop
    //   479: goto -> 756
    //   482: ldc_w 310028319
    //   485: goto -> 1295
    //   488: ldc_w 44504551
    //   491: goto -> 547
    //   494: ixor
    //   495: goto -> 162
    //   498: dup
    //   499: getstatic pd.ick : [Ljava/lang/invoke/MethodHandle;
    //   502: swap
    //   503: iload #10
    //   505: goto -> 187
    //   508: ldc_w 1317236572
    //   511: goto -> 158
    //   514: ldc_w -280570933
    //   517: goto -> 668
    //   520: ixor
    //   521: goto -> 799
    //   524: iconst_0
    //   525: goto -> 379
    //   528: isub
    //   529: goto -> 482
    //   532: iadd
    //   533: goto -> 508
    //   536: ishr
    //   537: swap
    //   538: bipush #9
    //   540: goto -> 1299
    //   543: dup2
    //   544: goto -> 684
    //   547: iadd
    //   548: goto -> 565
    //   551: ldc_w 274714124
    //   554: goto -> 625
    //   557: getstatic pd.ick : [Ljava/lang/invoke/MethodHandle;
    //   560: iload #10
    //   562: goto -> 651
    //   565: ldc_w 805286563
    //   568: goto -> 1372
    //   571: dup
    //   572: goto -> 823
    //   575: ixor
    //   576: goto -> 110
    //   579: iand
    //   580: iconst_0
    //   581: goto -> 1376
    //   584: dup2_x2
    //   585: pop2
    //   586: dup2_x2
    //   587: dup2_x1
    //   588: pop2
    //   589: invokevirtual setCharAt : (IC)V
    //   592: goto -> 173
    //   595: ldc_w -1554558463
    //   598: goto -> 1252
    //   601: i2c
    //   602: goto -> 1178
    //   605: ishl
    //   606: goto -> 116
    //   609: bipush #11
    //   611: goto -> 16
    //   614: sipush #136
    //   617: isub
    //   618: goto -> 609
    //   621: ixor
    //   622: goto -> 273
    //   625: isub
    //   626: goto -> 768
    //   629: goto -> 840
    //   632: astore_0
    //   633: new java/lang/invoke/MutableCallSite
    //   636: dup
    //   637: aload_0
    //   638: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   641: areturn
    //   642: dup
    //   643: goto -> 1076
    //   646: ishl
    //   647: ior
    //   648: goto -> 816
    //   651: ldc_w 1539915029
    //   654: goto -> 329
    //   657: isub
    //   658: goto -> 1260
    //   661: dup2
    //   662: invokevirtual charAt : (I)C
    //   665: goto -> 614
    //   668: ixor
    //   669: goto -> 418
    //   672: bipush #33
    //   674: ixor
    //   675: goto -> 383
    //   678: sipush #130
    //   681: goto -> 204
    //   684: if_icmpge -> 333
    //   687: goto -> 154
    //   690: iand
    //   691: goto -> 40
    //   694: i2c
    //   695: goto -> 1135
    //   698: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   701: goto -> 1203
    //   704: iconst_1
    //   705: goto -> 1339
    //   708: dup
    //   709: goto -> 1387
    //   712: ishl
    //   713: goto -> 981
    //   716: new java/lang/UnsupportedOperationException
    //   719: dup
    //   720: ldc_w 'Unsupported handle type!'
    //   723: invokespecial <init> : (Ljava/lang/String;)V
    //   726: athrow
    //   727: iand
    //   728: bipush #11
    //   730: goto -> 296
    //   733: ldc_w 1785498515
    //   736: goto -> 532
    //   739: ldc_w 654189415
    //   742: goto -> 96
    //   745: ishr
    //   746: swap
    //   747: bipush #7
    //   749: goto -> 605
    //   752: ior
    //   753: goto -> 433
    //   756: dup2
    //   757: goto -> 1242
    //   760: iadd
    //   761: goto -> 445
    //   764: iadd
    //   765: goto -> 1352
    //   768: ldc_w 445287987
    //   771: goto -> 955
    //   774: swap
    //   775: bipush #9
    //   777: ishl
    //   778: goto -> 1166
    //   781: iadd
    //   782: goto -> 985
    //   785: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   788: goto -> 1203
    //   791: iadd
    //   792: goto -> 1129
    //   795: ixor
    //   796: goto -> 1217
    //   799: swap
    //   800: aastore
    //   801: goto -> 64
    //   804: sipush #222
    //   807: goto -> 1125
    //   810: bipush #97
    //   812: iadd
    //   813: goto -> 1346
    //   816: dup
    //   817: ldc_w 63488
    //   820: goto -> 727
    //   823: ldc_w 65408
    //   826: iand
    //   827: goto -> 935
    //   830: isub
    //   831: goto -> 804
    //   834: iand
    //   835: bipush #11
    //   837: goto -> 439
    //   840: aload_3
    //   841: iconst_0
    //   842: aaload
    //   843: checkcast java/lang/Integer
    //   846: invokevirtual intValue : ()I
    //   849: istore #4
    //   851: aload_3
    //   852: iconst_1
    //   853: aaload
    //   854: checkcast java/lang/String
    //   857: new java/lang/StringBuilder
    //   860: dup
    //   861: dup2_x1
    //   862: pop2
    //   863: invokespecial <init> : (Ljava/lang/String;)V
    //   866: ldc_w 1626580955
    //   869: goto -> 1401
    //   872: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   875: goto -> 1203
    //   878: sipush #142
    //   881: goto -> 621
    //   884: pop2
    //   885: invokevirtual toString : ()Ljava/lang/String;
    //   888: iconst_0
    //   889: ldc pd
    //   891: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   894: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   897: astore #6
    //   899: aload_3
    //   900: iconst_3
    //   901: aaload
    //   902: checkcast java/lang/String
    //   905: new java/lang/StringBuilder
    //   908: dup
    //   909: dup2_x1
    //   910: pop2
    //   911: invokespecial <init> : (Ljava/lang/String;)V
    //   914: ldc_w -1446673247
    //   917: goto -> 920
    //   920: ldc_w -1001851908
    //   923: goto -> 1362
    //   926: ior
    //   927: goto -> 71
    //   930: iconst_1
    //   931: ixor
    //   932: goto -> 457
    //   935: bipush #7
    //   937: ishr
    //   938: goto -> 774
    //   941: ldc_w 1370739004
    //   944: goto -> 520
    //   947: dup
    //   948: goto -> 143
    //   951: isub
    //   952: goto -> 167
    //   955: ixor
    //   956: goto -> 1119
    //   959: dup
    //   960: ifnonnull -> 1203
    //   963: goto -> 251
    //   966: nop
    //   967: nop
    //   968: nop
    //   969: nop
    //   970: nop
    //   971: athrow
    //   972: ishl
    //   973: goto -> 926
    //   976: bipush #95
    //   978: goto -> 1256
    //   981: ior
    //   982: goto -> 601
    //   985: ldc_w 342426351
    //   988: goto -> 1102
    //   991: lookupswitch default -> 716, 704847787 -> 872, 1717007009 -> 1229, 1732710879 -> 698, 1914056060 -> 785
    //   1032: iconst_1
    //   1033: goto -> 1393
    //   1036: iadd
    //   1037: goto -> 1314
    //   1040: sipush #138
    //   1043: goto -> 830
    //   1046: sipush #221
    //   1049: isub
    //   1050: goto -> 1320
    //   1053: ishl
    //   1054: ior
    //   1055: goto -> 197
    //   1058: bipush #9
    //   1060: goto -> 745
    //   1063: if_icmpge -> 884
    //   1066: goto -> 1397
    //   1069: ishr
    //   1070: swap
    //   1071: bipush #16
    //   1073: goto -> 452
    //   1076: ldc_w 65408
    //   1079: goto -> 55
    //   1082: dup
    //   1083: goto -> 12
    //   1086: ldc_w 1370739004
    //   1089: goto -> 135
    //   1092: iadd
    //   1093: goto -> 1096
    //   1096: ldc_w 797370589
    //   1099: goto -> 92
    //   1102: iadd
    //   1103: goto -> 100
    //   1106: bipush #7
    //   1108: goto -> 536
    //   1111: dup
    //   1112: goto -> 461
    //   1115: ixor
    //   1116: goto -> 694
    //   1119: ldc_w 813266263
    //   1122: goto -> 781
    //   1125: iadd
    //   1126: goto -> 976
    //   1129: ldc_w 1541627557
    //   1132: goto -> 1092
    //   1135: dup
    //   1136: dup2_x2
    //   1137: pop2
    //   1138: dup2_x2
    //   1139: dup2_x1
    //   1140: pop2
    //   1141: invokevirtual setCharAt : (IC)V
    //   1144: goto -> 391
    //   1147: ldc_w 957380051
    //   1150: goto -> 255
    //   1153: ldc_w 1023722285
    //   1156: goto -> 321
    //   1159: dup2
    //   1160: invokevirtual charAt : (I)C
    //   1163: goto -> 571
    //   1166: ior
    //   1167: goto -> 642
    //   1170: swap
    //   1171: bipush #7
    //   1173: ishl
    //   1174: ior
    //   1175: goto -> 1046
    //   1178: dup
    //   1179: goto -> 584
    //   1182: dup
    //   1183: ldc 65535
    //   1185: goto -> 1407
    //   1188: goto -> 234
    //   1191: ldc_w 1900846899
    //   1194: goto -> 795
    //   1197: ldc_w 492839937
    //   1200: goto -> 214
    //   1203: iload #11
    //   1205: ifeq -> 498
    //   1208: goto -> 1239
    //   1211: ldc_w -1588567374
    //   1214: goto -> 375
    //   1217: ldc_w 957380051
    //   1220: goto -> 218
    //   1223: ldc_w 65534
    //   1226: goto -> 26
    //   1229: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1232: goto -> 1203
    //   1235: dup
    //   1236: goto -> 279
    //   1239: goto -> 64
    //   1242: if_icmpge -> 1266
    //   1245: goto -> 45
    //   1248: ior
    //   1249: goto -> 1040
    //   1252: iand
    //   1253: goto -> 429
    //   1256: isub
    //   1257: goto -> 708
    //   1260: sipush #161
    //   1263: goto -> 575
    //   1266: pop2
    //   1267: invokevirtual toString : ()Ljava/lang/String;
    //   1270: ldc pd
    //   1272: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1275: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1278: invokevirtual returnType : ()Ljava/lang/Class;
    //   1281: astore #7
    //   1283: aload_0
    //   1284: aload #6
    //   1286: aload #5
    //   1288: aload #7
    //   1290: iload #4
    //   1292: goto -> 1153
    //   1295: isub
    //   1296: goto -> 991
    //   1299: ishl
    //   1300: goto -> 269
    //   1303: ixor
    //   1304: goto -> 1111
    //   1307: dup
    //   1308: ldc_w 63488
    //   1311: goto -> 834
    //   1314: ldc_w 805286563
    //   1317: goto -> 414
    //   1320: sipush #224
    //   1323: iadd
    //   1324: goto -> 1182
    //   1327: ldc_w 1945077323
    //   1330: goto -> 951
    //   1333: ldc_w 2015687630
    //   1336: goto -> 36
    //   1339: ishr
    //   1340: swap
    //   1341: bipush #15
    //   1343: goto -> 712
    //   1346: dup
    //   1347: ldc 65535
    //   1349: goto -> 579
    //   1352: ldc_w 1317236572
    //   1355: goto -> 77
    //   1358: iconst_0
    //   1359: goto -> 752
    //   1362: iushr
    //   1363: goto -> 1358
    //   1366: ldc_w 57344
    //   1369: goto -> 690
    //   1372: ixor
    //   1373: goto -> 6
    //   1376: ishr
    //   1377: swap
    //   1378: bipush #16
    //   1380: goto -> 59
    //   1383: dup
    //   1384: goto -> 1223
    //   1387: ldc_w 65024
    //   1390: goto -> 302
    //   1393: ior
    //   1394: goto -> 595
    //   1397: pop
    //   1398: goto -> 661
    //   1401: ldc_w -1883933680
    //   1404: goto -> 395
    //   1407: iand
    //   1408: iconst_0
    //   1409: goto -> 1069
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\pd.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */