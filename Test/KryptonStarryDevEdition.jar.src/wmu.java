import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11909;

public class wmu extends wj {
  public kq mza;
  
  public pw ury;
  
  public pw uph;
  
  public float ce = 4.0F;
  
  public int yl = 7;
  
  public static final MethodHandle[] pkw = new MethodHandle[29891828 * 1044655738 ^ 0x9761A474];
  
  public wmu(mb parammb, qee paramqee, int paramInt) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: aload_1
    //   8: aload_2
    //   9: iload_3
    //   10: invokespecial <init> : (Lmb;Lqee;I)V
    //   13: aload_0
    //   14: bipush #30
    //   16: bipush #30
    //   18: bipush #35
    //   20: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   25: checkcast pw
    //   28: putfield ury : Lpw;
    //   31: aload_0
    //   32: bipush #60
    //   34: bipush #60
    //   36: bipush #65
    //   38: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   43: checkcast pw
    //   46: putfield uph : Lpw;
    //   49: aload_0
    //   50: ldc 4.0
    //   52: putfield ce : F
    //   55: aload_0
    //   56: bipush #7
    //   58: putfield yl : I
    //   61: aload_0
    //   62: aload_2
    //   63: checkcast kq
    //   66: putfield mza : Lkq;
    //   69: return
  }
  
  public void vk(mv parammv, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 217
    //   6: pop2
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   22: astore #8
    //   24: iload #5
    //   26: i2d
    //   27: aload_1
    //   28: aload #8
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   35: dadd
    //   36: ldc2_w 5.0
    //   39: dadd
    //   40: dstore #9
    //   42: aload_0
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   48: i2d
    //   49: dload #9
    //   51: dsub
    //   52: aload_0
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   58: i2d
    //   59: dadd
    //   60: ldc2_w 5.0
    //   63: dsub
    //   64: d2i
    //   65: istore #11
    //   67: iload #6
    //   69: iconst_2
    //   70: isub
    //   71: istore #12
    //   73: bipush #18
    //   75: istore #13
    //   77: aload_1
    //   78: aload_0
    //   79: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   84: dload #9
    //   86: iload #12
    //   88: i2d
    //   89: dload #9
    //   91: iload #11
    //   93: i2d
    //   94: dadd
    //   95: iload #12
    //   97: iload #13
    //   99: iadd
    //   100: i2d
    //   101: ldc2_w 4.0
    //   104: ldc2_w 4.0
    //   107: ldc2_w 4.0
    //   110: ldc2_w 4.0
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   118: aload_1
    //   119: aload_0
    //   120: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   125: dload #9
    //   127: dconst_1
    //   128: dadd
    //   129: iload #12
    //   131: iconst_1
    //   132: iadd
    //   133: i2d
    //   134: dload #9
    //   136: iload #11
    //   138: i2d
    //   139: dadd
    //   140: dconst_1
    //   141: dsub
    //   142: iload #12
    //   144: iload #13
    //   146: iadd
    //   147: iconst_1
    //   148: isub
    //   149: i2d
    //   150: ldc2_w 3.5
    //   153: ldc2_w 3.5
    //   156: ldc2_w 3.5
    //   159: ldc2_w 3.5
    //   162: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   167: aload_0
    //   168: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   173: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   178: astore #14
    //   180: aload_0
    //   181: aload #14
    //   183: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    //   188: astore #15
    //   190: aload_1
    //   191: aload #15
    //   193: dload #9
    //   195: ldc2_w 4.0
    //   198: dadd
    //   199: iload #12
    //   201: iconst_3
    //   202: iadd
    //   203: i2d
    //   204: aload_0
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   210: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   215: pop2
    //   216: return
    //   217: aload_0
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   223: iconst_5
    //   224: iadd
    //   225: istore #5
    //   227: aload_0
    //   228: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   233: aload_0
    //   234: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   239: iadd
    //   240: aload_0
    //   241: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   246: iadd
    //   247: bipush #9
    //   249: iadd
    //   250: istore #6
    //   252: aload_0
    //   253: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   258: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   263: astore #16
    //   265: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   270: checkcast java/lang/StringBuilder
    //   273: aload #16
    //   275: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   280: ldc ':'
    //   282: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   287: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   292: astore #7
    //   294: aload_1
    //   295: aload #7
    //   297: iload #5
    //   299: i2d
    //   300: iload #6
    //   302: i2d
    //   303: <illegal opcode> JNT : ()Lpw;
    //   308: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   313: pop2
    //   314: aload_0
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   320: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   325: astore #17
    //   327: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   332: checkcast java/lang/StringBuilder
    //   335: aload #17
    //   337: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   342: ldc -1869099769
    //   344: ldc -1668004601
    //   346: iand
    //   347: iconst_0
    //   348: ior
    //   349: ldc 1766490632
    //   351: iand
    //   352: ldc ''
    //   354: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   359: checkcast java/lang/StringBuilder
    //   362: goto -> 365
    //   365: swap
    //   366: ldc 1905848938
    //   368: ldc -1906706332
    //   370: swap
    //   371: iadd
    //   372: iconst_2
    //   373: ior
    //   374: ldc 524306
    //   376: iand
    //   377: dup2
    //   378: if_icmpge -> 6
    //   381: pop
    //   382: dup2
    //   383: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   388: dup
    //   389: ldc 65504
    //   391: iand
    //   392: iconst_5
    //   393: ishr
    //   394: swap
    //   395: bipush #11
    //   397: ishl
    //   398: ior
    //   399: bipush #57
    //   401: ixor
    //   402: sipush #189
    //   405: ixor
    //   406: bipush #13
    //   408: iadd
    //   409: dup
    //   410: ldc 61440
    //   412: iand
    //   413: bipush #12
    //   415: ishr
    //   416: swap
    //   417: iconst_4
    //   418: ishl
    //   419: ior
    //   420: i2c
    //   421: dup
    //   422: dup2_x2
    //   423: pop2
    //   424: dup2_x2
    //   425: dup2_x1
    //   426: pop2
    //   427: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   432: pop
    //   433: ldc_w 1653314491
    //   436: ldc_w -417048056
    //   439: ishl
    //   440: ldc_w -1953252607
    //   443: ixor
    //   444: iadd
    //   445: swap
    //   446: goto -> 365
  }
  
  public String ha(String paramString) {
    // Byte code:
    //   0: goto -> 209
    //   3: aload_1
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   9: bipush #7
    //   11: if_icmpgt -> 145
    //   14: aload_1
    //   15: areturn
    //   16: aload_1
    //   17: iconst_0
    //   18: iconst_4
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;II)Ljava/lang/String;
    //   24: astore_2
    //   25: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   30: checkcast java/lang/StringBuilder
    //   33: aload_2
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   39: ldc_w -1273119910
    //   42: dup
    //   43: ishl
    //   44: ldc_w 1744830464
    //   47: ixor
    //   48: ldc_w 'ĉĉĉ'
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   56: checkcast java/lang/StringBuilder
    //   59: goto -> 285
    //   62: swap
    //   63: ldc_w 418670095
    //   66: dup
    //   67: ior
    //   68: ldc_w 418670092
    //   71: ixor
    //   72: dup2
    //   73: if_icmpge -> 371
    //   76: pop
    //   77: dup2
    //   78: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   83: bipush #124
    //   85: iadd
    //   86: dup
    //   87: ldc_w 65528
    //   90: iand
    //   91: iconst_3
    //   92: ishr
    //   93: swap
    //   94: bipush #13
    //   96: ishl
    //   97: ior
    //   98: sipush #247
    //   101: iadd
    //   102: dup
    //   103: ldc_w 65535
    //   106: iand
    //   107: iconst_0
    //   108: ishr
    //   109: swap
    //   110: bipush #16
    //   112: ishl
    //   113: ior
    //   114: iconst_3
    //   115: ixor
    //   116: i2c
    //   117: dup
    //   118: dup2_x2
    //   119: pop2
    //   120: dup2_x2
    //   121: dup2_x1
    //   122: pop2
    //   123: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   128: pop
    //   129: ldc_w 1067172051
    //   132: dup
    //   133: imul
    //   134: iconst_0
    //   135: ior
    //   136: ldc_w 21004803
    //   139: iand
    //   140: iadd
    //   141: swap
    //   142: goto -> 62
    //   145: ldc_w 1268623978
    //   148: ldc_w -913697743
    //   151: imul
    //   152: ldc_w 1452593617
    //   155: ixor
    //   156: istore_3
    //   157: goto -> 216
    //   160: ldc_w 1673913212
    //   163: ldc_w -1354318377
    //   166: ishl
    //   167: ldc_w -1489136017
    //   170: ixor
    //   171: istore_3
    //   172: goto -> 216
    //   175: aload_1
    //   176: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   181: ifeq -> 160
    //   184: ldc_w 1718048949
    //   187: dup
    //   188: ishl
    //   189: iconst_0
    //   190: ior
    //   191: ldc_w 6143234
    //   194: iand
    //   195: ldc_w '碌碌碌'
    //   198: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   203: checkcast java/lang/StringBuilder
    //   206: goto -> 62
    //   209: ldc_w -1233472867
    //   212: istore_3
    //   213: goto -> 175
    //   216: iload_3
    //   217: ldc_w 29803971
    //   220: isub
    //   221: ldc_w 1609816426
    //   224: ixor
    //   225: ldc_w 2126846967
    //   228: isub
    //   229: ldc_w 1289209232
    //   232: isub
    //   233: ldc_w 1646989644
    //   236: isub
    //   237: ldc_w 49417395
    //   240: ixor
    //   241: lookupswitch default -> 16, -1104692884 -> 16, 407837248 -> 3
    //   268: pop2
    //   269: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   274: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   279: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   284: areturn
    //   285: swap
    //   286: ldc_w 1012203296
    //   289: dup
    //   290: ishr
    //   291: ldc_w 1012203299
    //   294: ixor
    //   295: dup2
    //   296: if_icmpge -> 268
    //   299: pop
    //   300: dup2
    //   301: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   306: sipush #221
    //   309: ixor
    //   310: bipush #70
    //   312: isub
    //   313: bipush #30
    //   315: isub
    //   316: dup
    //   317: ldc_w 32768
    //   320: iand
    //   321: bipush #15
    //   323: ishr
    //   324: swap
    //   325: iconst_1
    //   326: ishl
    //   327: ior
    //   328: dup
    //   329: ldc_w 65520
    //   332: iand
    //   333: iconst_4
    //   334: ishr
    //   335: swap
    //   336: bipush #12
    //   338: ishl
    //   339: ior
    //   340: i2c
    //   341: dup
    //   342: dup2_x2
    //   343: pop2
    //   344: dup2_x2
    //   345: dup2_x1
    //   346: pop2
    //   347: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   352: pop
    //   353: ldc_w 423114953
    //   356: ldc_w 450948300
    //   359: ixor
    //   360: iconst_1
    //   361: ior
    //   362: ldc_w -268295413
    //   365: iand
    //   366: iadd
    //   367: swap
    //   368: goto -> 285
    //   371: pop2
    //   372: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   377: areturn
  }
  
  public void yr(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 62
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   10: aload_1
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;DD)Z
    //   21: ifeq -> 65
    //   24: aload_1
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   30: ifne -> 65
    //   33: aload_0
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   39: aload_0
    //   40: aload_0
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   51: checkcast bh
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   59: goto -> 65
    //   62: goto -> 3
    //   65: aload_0
    //   66: aload_1
    //   67: iload_2
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   73: return
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 532
    //   3: bipush #16
    //   5: goto -> 810
    //   8: ishl
    //   9: goto -> 1335
    //   12: isub
    //   13: goto -> 991
    //   16: dup
    //   17: ldc_w 65520
    //   20: iand
    //   21: iconst_4
    //   22: ishr
    //   23: swap
    //   24: bipush #12
    //   26: ishl
    //   27: ior
    //   28: goto -> 1078
    //   31: bipush #52
    //   33: isub
    //   34: goto -> 949
    //   37: ixor
    //   38: goto -> 257
    //   41: ldc_w 1553180326
    //   44: goto -> 1217
    //   47: ldc_w -1504304638
    //   50: goto -> 895
    //   53: iand
    //   54: goto -> 881
    //   57: iadd
    //   58: goto -> 67
    //   61: ldc_w 815756345
    //   64: goto -> 822
    //   67: ldc_w 1952877024
    //   70: goto -> 383
    //   73: ishl
    //   74: goto -> 577
    //   77: ldc_w -1065435389
    //   80: goto -> 276
    //   83: iadd
    //   84: goto -> 942
    //   87: ldc_w 1185554239
    //   90: goto -> 57
    //   93: isub
    //   94: goto -> 619
    //   97: iadd
    //   98: goto -> 1396
    //   101: ixor
    //   102: goto -> 511
    //   105: ixor
    //   106: goto -> 1288
    //   109: swap
    //   110: dup
    //   111: invokevirtual length : ()I
    //   114: swap
    //   115: dup_x2
    //   116: pop
    //   117: goto -> 1074
    //   120: ldc_w -99870977
    //   123: goto -> 1213
    //   126: pop2
    //   127: invokevirtual toString : ()Ljava/lang/String;
    //   130: ldc wmu
    //   132: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   135: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   138: astore #6
    //   140: aload_3
    //   141: iconst_3
    //   142: aaload
    //   143: checkcast java/lang/String
    //   146: new java/lang/StringBuilder
    //   149: dup
    //   150: dup2_x1
    //   151: pop2
    //   152: invokespecial <init> : (Ljava/lang/String;)V
    //   155: ldc_w 1511653208
    //   158: goto -> 752
    //   161: iadd
    //   162: goto -> 460
    //   165: iadd
    //   166: goto -> 218
    //   169: dup
    //   170: goto -> 802
    //   173: ldc_w 1420690861
    //   176: goto -> 826
    //   179: iand
    //   180: goto -> 109
    //   183: isub
    //   184: goto -> 889
    //   187: isub
    //   188: goto -> 597
    //   191: dup2
    //   192: isub
    //   193: iushr
    //   194: goto -> 628
    //   197: aload_0
    //   198: aload #7
    //   200: aload #5
    //   202: aload #6
    //   204: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   207: goto -> 648
    //   210: i2c
    //   211: goto -> 1000
    //   214: isub
    //   215: goto -> 239
    //   218: ldc_w 1819401928
    //   221: goto -> 365
    //   224: ior
    //   225: goto -> 1030
    //   228: aload_0
    //   229: aload #7
    //   231: aload #6
    //   233: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   236: goto -> 648
    //   239: dup
    //   240: goto -> 1174
    //   243: aload_3
    //   244: iconst_4
    //   245: aaload
    //   246: checkcast java/lang/Integer
    //   249: invokevirtual intValue : ()I
    //   252: istore #10
    //   254: goto -> 1298
    //   257: ldc_w 768345316
    //   260: goto -> 12
    //   263: aload_2
    //   264: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   267: goto -> 1084
    //   270: ldc_w 1819401928
    //   273: goto -> 603
    //   276: ldc_w -517866979
    //   279: goto -> 169
    //   282: ldc_w -1085811400
    //   285: goto -> 191
    //   288: iand
    //   289: goto -> 1277
    //   292: ixor
    //   293: goto -> 1221
    //   296: aaload
    //   297: goto -> 342
    //   300: ixor
    //   301: goto -> 505
    //   304: isub
    //   305: goto -> 296
    //   308: ldc_w 32768
    //   311: goto -> 847
    //   314: iadd
    //   315: goto -> 1231
    //   318: iconst_0
    //   319: goto -> 553
    //   322: isub
    //   323: goto -> 987
    //   326: if_icmpge -> 126
    //   329: goto -> 456
    //   332: ldc_w 91231570
    //   335: goto -> 105
    //   338: i2c
    //   339: goto -> 835
    //   342: dup
    //   343: ifnonnull -> 648
    //   346: goto -> 673
    //   349: dup2
    //   350: if_icmpge -> 1107
    //   353: goto -> 1339
    //   356: bipush #72
    //   358: goto -> 932
    //   361: iconst_3
    //   362: goto -> 542
    //   365: iadd
    //   366: goto -> 607
    //   369: dup
    //   370: goto -> 591
    //   373: goto -> 416
    //   376: ldc_w -1106116285
    //   379: iand
    //   380: goto -> 1012
    //   383: ixor
    //   384: goto -> 710
    //   387: ior
    //   388: goto -> 962
    //   391: ishl
    //   392: goto -> 632
    //   395: ldc_w 1520226590
    //   398: goto -> 161
    //   401: iadd
    //   402: goto -> 270
    //   405: dup
    //   406: goto -> 1156
    //   409: ishr
    //   410: swap
    //   411: bipush #12
    //   413: goto -> 391
    //   416: swap
    //   417: dup
    //   418: invokevirtual length : ()I
    //   421: swap
    //   422: dup_x2
    //   423: pop
    //   424: goto -> 349
    //   427: iadd
    //   428: goto -> 1210
    //   431: bipush #122
    //   433: goto -> 300
    //   436: dup2
    //   437: invokevirtual charAt : (I)C
    //   440: goto -> 31
    //   443: ldc_w 2056647645
    //   446: goto -> 314
    //   449: dup2
    //   450: invokevirtual charAt : (I)C
    //   453: goto -> 470
    //   456: pop
    //   457: goto -> 449
    //   460: ldc_w 1420690861
    //   463: goto -> 187
    //   466: ishl
    //   467: goto -> 387
    //   470: sipush #147
    //   473: isub
    //   474: goto -> 369
    //   477: iand
    //   478: goto -> 758
    //   481: ldc_w 37290112
    //   484: goto -> 1227
    //   487: iadd
    //   488: goto -> 1253
    //   491: iadd
    //   492: goto -> 173
    //   495: ldc_w 65408
    //   498: goto -> 928
    //   501: isub
    //   502: goto -> 1282
    //   505: sipush #166
    //   508: goto -> 778
    //   511: ldc_w 1512273671
    //   514: goto -> 501
    //   517: aload_0
    //   518: aload #7
    //   520: aload #5
    //   522: aload #6
    //   524: ldc wmu
    //   526: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   529: goto -> 648
    //   532: goto -> 243
    //   535: ishr
    //   536: swap
    //   537: bipush #9
    //   539: goto -> 73
    //   542: ishr
    //   543: swap
    //   544: bipush #13
    //   546: goto -> 581
    //   549: isub
    //   550: goto -> 338
    //   553: ior
    //   554: goto -> 481
    //   557: dup
    //   558: dup2_x2
    //   559: pop2
    //   560: dup2_x2
    //   561: dup2_x1
    //   562: pop2
    //   563: invokevirtual setCharAt : (IC)V
    //   566: goto -> 782
    //   569: pop
    //   570: goto -> 47
    //   573: dup
    //   574: goto -> 738
    //   577: ior
    //   578: goto -> 830
    //   581: ishl
    //   582: goto -> 1026
    //   585: if_icmpge -> 857
    //   588: goto -> 681
    //   591: ldc_w 65520
    //   594: goto -> 53
    //   597: ldc_w 2056647645
    //   600: goto -> 1094
    //   603: iadd
    //   604: goto -> 87
    //   607: ldc_w 1185554239
    //   610: goto -> 669
    //   613: ishr
    //   614: swap
    //   615: iconst_1
    //   616: goto -> 466
    //   619: bipush #89
    //   621: goto -> 877
    //   624: iadd
    //   625: goto -> 332
    //   628: ior
    //   629: goto -> 120
    //   632: ior
    //   633: goto -> 431
    //   636: pop
    //   637: goto -> 77
    //   640: dup
    //   641: dup2
    //   642: ior
    //   643: ior
    //   644: iushr
    //   645: goto -> 1098
    //   648: dup
    //   649: getstatic wmu.pkw : [Ljava/lang/invoke/MethodHandle;
    //   652: swap
    //   653: iload #10
    //   655: goto -> 41
    //   658: swap
    //   659: dup
    //   660: invokevirtual length : ()I
    //   663: swap
    //   664: dup_x2
    //   665: pop
    //   666: goto -> 1022
    //   669: iadd
    //   670: goto -> 816
    //   673: pop
    //   674: goto -> 1042
    //   677: iadd
    //   678: goto -> 936
    //   681: pop
    //   682: goto -> 436
    //   685: bipush #14
    //   687: goto -> 487
    //   690: sipush #250
    //   693: ixor
    //   694: goto -> 972
    //   697: aload_0
    //   698: aload #7
    //   700: aload #5
    //   702: aload #6
    //   704: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   707: goto -> 648
    //   710: ldc_w 594856478
    //   713: goto -> 37
    //   716: ldc_w 1995249191
    //   719: goto -> 640
    //   722: ldc_w 1553180326
    //   725: goto -> 292
    //   728: ishl
    //   729: goto -> 996
    //   732: ldc_w 583421548
    //   735: goto -> 1317
    //   738: ldc_w 64512
    //   741: goto -> 288
    //   744: ixor
    //   745: goto -> 966
    //   748: ixor
    //   749: goto -> 851
    //   752: ldc_w -994331851
    //   755: goto -> 915
    //   758: bipush #15
    //   760: goto -> 1401
    //   763: dup
    //   764: ldc_w 49152
    //   767: iand
    //   768: bipush #14
    //   770: ishr
    //   771: swap
    //   772: iconst_2
    //   773: ishl
    //   774: ior
    //   775: goto -> 945
    //   778: ixor
    //   779: goto -> 573
    //   782: pop
    //   783: goto -> 716
    //   786: bipush #7
    //   788: goto -> 535
    //   791: bipush #72
    //   793: isub
    //   794: goto -> 1258
    //   797: bipush #19
    //   799: goto -> 549
    //   802: ishr
    //   803: goto -> 1206
    //   806: dup
    //   807: goto -> 308
    //   810: ishr
    //   811: swap
    //   812: iconst_0
    //   813: goto -> 1273
    //   816: ldc_w 1952877024
    //   819: goto -> 744
    //   822: isub
    //   823: goto -> 1150
    //   826: isub
    //   827: goto -> 443
    //   830: bipush #85
    //   832: goto -> 677
    //   835: dup
    //   836: dup2_x2
    //   837: pop2
    //   838: dup2_x2
    //   839: dup2_x1
    //   840: pop2
    //   841: invokevirtual setCharAt : (IC)V
    //   844: goto -> 636
    //   847: iand
    //   848: goto -> 1248
    //   851: ldc_w 768345316
    //   854: goto -> 304
    //   857: pop2
    //   858: invokevirtual toString : ()Ljava/lang/String;
    //   861: iconst_0
    //   862: ldc wmu
    //   864: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   867: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   870: astore #7
    //   872: iload #4
    //   874: goto -> 1325
    //   877: isub
    //   878: goto -> 806
    //   881: iconst_4
    //   882: goto -> 409
    //   885: ior
    //   886: goto -> 318
    //   889: ldc_w 114226343
    //   892: goto -> 1343
    //   895: ldc_w -1407001591
    //   898: goto -> 1331
    //   901: dup
    //   902: ldc 65504
    //   904: iand
    //   905: iconst_5
    //   906: ishr
    //   907: swap
    //   908: bipush #11
    //   910: ishl
    //   911: ior
    //   912: goto -> 791
    //   915: dup2
    //   916: ishl
    //   917: iand
    //   918: goto -> 1294
    //   921: sipush #180
    //   924: ixor
    //   925: goto -> 16
    //   928: iand
    //   929: goto -> 786
    //   932: iadd
    //   933: goto -> 685
    //   936: sipush #215
    //   939: goto -> 97
    //   942: goto -> 109
    //   945: i2c
    //   946: goto -> 557
    //   949: sipush #144
    //   952: goto -> 322
    //   955: dup2
    //   956: invokevirtual charAt : (I)C
    //   959: goto -> 690
    //   962: dup
    //   963: goto -> 1016
    //   966: ldc_w 594856478
    //   969: goto -> 748
    //   972: dup
    //   973: ldc_w 65532
    //   976: iand
    //   977: iconst_2
    //   978: ishr
    //   979: swap
    //   980: bipush #14
    //   982: ishl
    //   983: ior
    //   984: goto -> 1186
    //   987: dup
    //   988: goto -> 495
    //   991: swap
    //   992: aastore
    //   993: goto -> 263
    //   996: ior
    //   997: goto -> 356
    //   1000: dup
    //   1001: dup2_x2
    //   1002: pop2
    //   1003: dup2_x2
    //   1004: dup2_x1
    //   1005: pop2
    //   1006: invokevirtual setCharAt : (IC)V
    //   1009: goto -> 569
    //   1012: iadd
    //   1013: goto -> 373
    //   1016: ldc_w 65528
    //   1019: goto -> 1134
    //   1022: dup2
    //   1023: goto -> 326
    //   1026: ior
    //   1027: goto -> 405
    //   1030: ldc_w 562299013
    //   1033: goto -> 179
    //   1036: ldc_w 803134798
    //   1039: goto -> 401
    //   1042: aload_3
    //   1043: iconst_0
    //   1044: aaload
    //   1045: checkcast java/lang/Integer
    //   1048: invokevirtual intValue : ()I
    //   1051: istore #4
    //   1053: aload_3
    //   1054: iconst_1
    //   1055: aaload
    //   1056: checkcast java/lang/String
    //   1059: new java/lang/StringBuilder
    //   1062: dup
    //   1063: dup2_x1
    //   1064: pop2
    //   1065: invokespecial <init> : (Ljava/lang/String;)V
    //   1068: ldc_w 747024131
    //   1071: goto -> 1168
    //   1074: dup2
    //   1075: goto -> 585
    //   1078: bipush #95
    //   1080: ixor
    //   1081: goto -> 901
    //   1084: astore_0
    //   1085: new java/lang/invoke/MutableCallSite
    //   1088: dup
    //   1089: aload_0
    //   1090: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1093: areturn
    //   1094: iadd
    //   1095: goto -> 1036
    //   1098: iconst_1
    //   1099: ior
    //   1100: goto -> 376
    //   1103: ixor
    //   1104: goto -> 83
    //   1107: pop2
    //   1108: invokevirtual toString : ()Ljava/lang/String;
    //   1111: astore #5
    //   1113: aload_3
    //   1114: iconst_2
    //   1115: aaload
    //   1116: checkcast java/lang/String
    //   1119: new java/lang/StringBuilder
    //   1122: dup
    //   1123: dup2_x1
    //   1124: pop2
    //   1125: invokespecial <init> : (Ljava/lang/String;)V
    //   1128: ldc_w -99871024
    //   1131: goto -> 282
    //   1134: iand
    //   1135: goto -> 361
    //   1138: ldc_w 1439317839
    //   1141: goto -> 624
    //   1144: ldc_w -97303048
    //   1147: goto -> 1103
    //   1150: ldc_w 896601036
    //   1153: goto -> 101
    //   1156: ldc_w 32768
    //   1159: goto -> 477
    //   1162: ldc_w -1065435387
    //   1165: goto -> 1313
    //   1168: ldc_w -197076389
    //   1171: goto -> 885
    //   1174: iconst_0
    //   1175: goto -> 1407
    //   1178: iconst_0
    //   1179: goto -> 224
    //   1182: ixor
    //   1183: goto -> 61
    //   1186: dup
    //   1187: ldc_w 65408
    //   1190: iand
    //   1191: bipush #7
    //   1193: ishr
    //   1194: swap
    //   1195: bipush #9
    //   1197: ishl
    //   1198: ior
    //   1199: goto -> 921
    //   1202: ior
    //   1203: goto -> 797
    //   1206: isub
    //   1207: goto -> 1162
    //   1210: goto -> 658
    //   1213: ixor
    //   1214: goto -> 658
    //   1217: ixor
    //   1218: goto -> 395
    //   1221: ldc_w 1520226590
    //   1224: goto -> 491
    //   1227: iand
    //   1228: goto -> 416
    //   1231: ldc_w 803134798
    //   1234: goto -> 165
    //   1237: new java/lang/UnsupportedOperationException
    //   1240: dup
    //   1241: ldc_w 'Unsupported handle type!'
    //   1244: invokespecial <init> : (Ljava/lang/String;)V
    //   1247: athrow
    //   1248: bipush #15
    //   1250: goto -> 613
    //   1253: bipush #38
    //   1255: goto -> 214
    //   1258: dup
    //   1259: ldc_w 65532
    //   1262: iand
    //   1263: iconst_2
    //   1264: ishr
    //   1265: swap
    //   1266: bipush #14
    //   1268: ishl
    //   1269: ior
    //   1270: goto -> 763
    //   1273: ishl
    //   1274: goto -> 1202
    //   1277: bipush #10
    //   1279: goto -> 1306
    //   1282: ldc_w 731437961
    //   1285: goto -> 1321
    //   1288: ldc_w 725277729
    //   1291: goto -> 1182
    //   1294: ior
    //   1295: goto -> 1178
    //   1298: getstatic wmu.pkw : [Ljava/lang/invoke/MethodHandle;
    //   1301: iload #10
    //   1303: goto -> 722
    //   1306: ishr
    //   1307: swap
    //   1308: bipush #6
    //   1310: goto -> 728
    //   1313: ixor
    //   1314: goto -> 427
    //   1317: isub
    //   1318: goto -> 1347
    //   1321: ixor
    //   1322: goto -> 732
    //   1325: ldc_w 2088934876
    //   1328: goto -> 183
    //   1331: isub
    //   1332: goto -> 1144
    //   1335: ior
    //   1336: goto -> 210
    //   1339: pop
    //   1340: goto -> 955
    //   1343: ixor
    //   1344: goto -> 1138
    //   1347: lookupswitch default -> 1237, 1060406868 -> 197, 1165715146 -> 697, 1533690280 -> 228, 1639035969 -> 517, 1993439156 -> 697
    //   1396: bipush #16
    //   1398: goto -> 93
    //   1401: ishr
    //   1402: swap
    //   1403: iconst_1
    //   1404: goto -> 8
    //   1407: iand
    //   1408: goto -> 3
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 907
    //   3: ldc_w 65532
    //   6: iand
    //   7: goto -> 50
    //   10: isub
    //   11: goto -> 642
    //   14: swap
    //   15: bipush #14
    //   17: ishl
    //   18: ior
    //   19: goto -> 767
    //   22: iand
    //   23: bipush #14
    //   25: goto -> 782
    //   28: dup
    //   29: goto -> 1404
    //   32: ishr
    //   33: swap
    //   34: iconst_0
    //   35: goto -> 137
    //   38: ldc_w -1584532834
    //   41: goto -> 1330
    //   44: sipush #218
    //   47: goto -> 692
    //   50: iconst_2
    //   51: ishr
    //   52: goto -> 14
    //   55: ior
    //   56: goto -> 352
    //   59: ishl
    //   60: ior
    //   61: goto -> 900
    //   64: aaload
    //   65: goto -> 1319
    //   68: iand
    //   69: bipush #11
    //   71: goto -> 1181
    //   74: pop
    //   75: goto -> 1377
    //   78: ishr
    //   79: swap
    //   80: iconst_3
    //   81: goto -> 59
    //   84: i2c
    //   85: goto -> 28
    //   88: sipush #244
    //   91: goto -> 1159
    //   94: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   97: goto -> 187
    //   100: ldc_w 1514866942
    //   103: goto -> 1232
    //   106: ldc_w 785505029
    //   109: goto -> 220
    //   112: ldc_w 423539024
    //   115: goto -> 166
    //   118: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   121: goto -> 187
    //   124: swap
    //   125: aastore
    //   126: goto -> 654
    //   129: ixor
    //   130: goto -> 1307
    //   133: iadd
    //   134: goto -> 446
    //   137: ishl
    //   138: ior
    //   139: goto -> 476
    //   142: ixor
    //   143: goto -> 1081
    //   146: ixor
    //   147: goto -> 298
    //   150: ldc_w 1937517512
    //   153: goto -> 875
    //   156: iadd
    //   157: goto -> 1390
    //   160: nop
    //   161: nop
    //   162: nop
    //   163: nop
    //   164: nop
    //   165: athrow
    //   166: iadd
    //   167: goto -> 967
    //   170: dup
    //   171: ldc_w 32768
    //   174: goto -> 1384
    //   177: ldc_w 65472
    //   180: goto -> 1000
    //   183: isub
    //   184: goto -> 788
    //   187: iload #11
    //   189: ifeq -> 552
    //   192: goto -> 712
    //   195: dup
    //   196: goto -> 1254
    //   199: ldc_w 1379634834
    //   202: goto -> 142
    //   205: ishl
    //   206: ior
    //   207: goto -> 620
    //   210: iand
    //   211: goto -> 883
    //   214: iand
    //   215: bipush #15
    //   217: goto -> 1364
    //   220: ixor
    //   221: goto -> 320
    //   224: dup
    //   225: goto -> 586
    //   228: isub
    //   229: goto -> 199
    //   232: dup
    //   233: goto -> 3
    //   236: bipush #46
    //   238: isub
    //   239: goto -> 1213
    //   242: ldc_w 614517514
    //   245: goto -> 854
    //   248: ldc_w 1769329117
    //   251: goto -> 562
    //   254: iand
    //   255: iconst_4
    //   256: goto -> 893
    //   259: iand
    //   260: iconst_0
    //   261: goto -> 1275
    //   264: pop2
    //   265: invokevirtual toString : ()Ljava/lang/String;
    //   268: ldc wmu
    //   270: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   273: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   276: invokevirtual returnType : ()Ljava/lang/Class;
    //   279: astore #7
    //   281: aload_0
    //   282: aload #6
    //   284: aload #5
    //   286: aload #7
    //   288: iload #4
    //   290: goto -> 1415
    //   293: ishl
    //   294: ior
    //   295: goto -> 236
    //   298: ldc_w 1709709627
    //   301: goto -> 308
    //   304: iand
    //   305: goto -> 740
    //   308: iadd
    //   309: goto -> 792
    //   312: ior
    //   313: goto -> 1290
    //   316: iconst_0
    //   317: goto -> 778
    //   320: ldc_w 1496557027
    //   323: goto -> 399
    //   326: ldc_w 831133763
    //   329: iand
    //   330: goto -> 1209
    //   333: iadd
    //   334: goto -> 106
    //   337: bipush #14
    //   339: goto -> 368
    //   342: goto -> 435
    //   345: sipush #184
    //   348: ixor
    //   349: goto -> 44
    //   352: sipush #165
    //   355: goto -> 598
    //   358: ishr
    //   359: swap
    //   360: iconst_0
    //   361: goto -> 665
    //   364: ixor
    //   365: goto -> 1222
    //   368: ishr
    //   369: swap
    //   370: iconst_2
    //   371: goto -> 921
    //   374: dup
    //   375: ldc_w 63488
    //   378: goto -> 68
    //   381: ldc_w 81952537
    //   384: goto -> 228
    //   387: if_icmpge -> 1035
    //   390: goto -> 74
    //   393: ldc_w 1977025487
    //   396: goto -> 675
    //   399: ixor
    //   400: goto -> 706
    //   403: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   406: goto -> 187
    //   409: bipush #33
    //   411: goto -> 836
    //   414: ldc_w 32768
    //   417: iand
    //   418: goto -> 761
    //   421: ixor
    //   422: goto -> 723
    //   425: ldc_w 1769329117
    //   428: goto -> 1396
    //   431: pop
    //   432: goto -> 973
    //   435: swap
    //   436: dup
    //   437: invokevirtual length : ()I
    //   440: swap
    //   441: dup_x2
    //   442: pop
    //   443: goto -> 751
    //   446: goto -> 723
    //   449: ishl
    //   450: ior
    //   451: goto -> 1264
    //   454: i2c
    //   455: goto -> 511
    //   458: iconst_4
    //   459: goto -> 1018
    //   462: bipush #88
    //   464: ixor
    //   465: goto -> 1271
    //   468: getstatic wmu.pkw : [Ljava/lang/invoke/MethodHandle;
    //   471: iload #10
    //   473: goto -> 248
    //   476: sipush #240
    //   479: ixor
    //   480: goto -> 84
    //   483: dup
    //   484: ldc_w 65532
    //   487: goto -> 1249
    //   490: ior
    //   491: goto -> 409
    //   494: sipush #141
    //   497: ixor
    //   498: goto -> 1152
    //   501: ishr
    //   502: swap
    //   503: bipush #14
    //   505: goto -> 293
    //   508: goto -> 925
    //   511: dup
    //   512: dup2_x2
    //   513: pop2
    //   514: dup2_x2
    //   515: dup2_x1
    //   516: pop2
    //   517: invokevirtual setCharAt : (IC)V
    //   520: goto -> 1141
    //   523: dup2
    //   524: goto -> 387
    //   527: ishl
    //   528: ior
    //   529: goto -> 483
    //   532: ior
    //   533: goto -> 991
    //   536: ishr
    //   537: swap
    //   538: iconst_1
    //   539: goto -> 205
    //   542: ishl
    //   543: ior
    //   544: goto -> 170
    //   547: bipush #6
    //   549: goto -> 1134
    //   552: dup
    //   553: getstatic wmu.pkw : [Ljava/lang/invoke/MethodHandle;
    //   556: swap
    //   557: iload #10
    //   559: goto -> 425
    //   562: isub
    //   563: goto -> 755
    //   566: ixor
    //   567: goto -> 1313
    //   570: ishl
    //   571: goto -> 490
    //   574: ldc_w 423539024
    //   577: goto -> 910
    //   580: ldc_w -1083470586
    //   583: goto -> 304
    //   586: ldc_w 65520
    //   589: goto -> 1031
    //   592: if_icmpge -> 1087
    //   595: goto -> 431
    //   598: isub
    //   599: goto -> 224
    //   602: dup
    //   603: ldc_w 32768
    //   606: goto -> 214
    //   609: new java/lang/UnsupportedOperationException
    //   612: dup
    //   613: ldc_w 'Unsupported handle type!'
    //   616: invokespecial <init> : (Ljava/lang/String;)V
    //   619: athrow
    //   620: bipush #95
    //   622: isub
    //   623: goto -> 602
    //   626: ldc_w 292772954
    //   629: goto -> 333
    //   632: iand
    //   633: bipush #16
    //   635: goto -> 358
    //   638: isub
    //   639: goto -> 1025
    //   642: ldc_w 292772954
    //   645: goto -> 1421
    //   648: ldc_w 614517514
    //   651: goto -> 957
    //   654: aload_2
    //   655: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   658: goto -> 1195
    //   661: dup
    //   662: goto -> 864
    //   665: ishl
    //   666: ior
    //   667: goto -> 1145
    //   670: dup
    //   671: iadd
    //   672: goto -> 914
    //   675: isub
    //   676: goto -> 574
    //   679: ishl
    //   680: goto -> 55
    //   683: goto -> 740
    //   686: iand
    //   687: bipush #16
    //   689: goto -> 32
    //   692: iadd
    //   693: goto -> 1163
    //   696: ldc_w 1209426480
    //   699: goto -> 10
    //   702: ior
    //   703: goto -> 772
    //   706: ldc_w 1279030632
    //   709: goto -> 840
    //   712: goto -> 654
    //   715: dup
    //   716: goto -> 414
    //   719: iadd
    //   720: goto -> 1243
    //   723: swap
    //   724: dup
    //   725: invokevirtual length : ()I
    //   728: swap
    //   729: dup_x2
    //   730: pop
    //   731: goto -> 523
    //   734: ldc_w 49152
    //   737: goto -> 1400
    //   740: swap
    //   741: dup
    //   742: invokevirtual length : ()I
    //   745: swap
    //   746: dup_x2
    //   747: pop
    //   748: goto -> 1425
    //   751: dup2
    //   752: goto -> 592
    //   755: ldc_w 1977025487
    //   758: goto -> 1167
    //   761: bipush #15
    //   763: ishr
    //   764: goto -> 1236
    //   767: dup
    //   768: iconst_0
    //   769: goto -> 632
    //   772: ldc_w 72359973
    //   775: goto -> 210
    //   778: ior
    //   779: goto -> 580
    //   782: ishr
    //   783: swap
    //   784: iconst_2
    //   785: goto -> 449
    //   788: iconst_0
    //   789: goto -> 312
    //   792: lookupswitch default -> 609, 78392238 -> 1075, 1560751802 -> 94, 1560998460 -> 403, 1750035045 -> 118
    //   836: isub
    //   837: goto -> 1296
    //   840: iadd
    //   841: goto -> 150
    //   844: iadd
    //   845: goto -> 648
    //   848: ldc_w 756318889
    //   851: goto -> 1187
    //   854: iadd
    //   855: goto -> 64
    //   858: bipush #122
    //   860: iadd
    //   861: goto -> 1068
    //   864: dup2_x2
    //   865: pop2
    //   866: dup2_x2
    //   867: dup2_x1
    //   868: pop2
    //   869: invokevirtual setCharAt : (IC)V
    //   872: goto -> 1343
    //   875: iadd
    //   876: goto -> 242
    //   879: iconst_1
    //   880: goto -> 702
    //   883: iadd
    //   884: goto -> 342
    //   887: ldc_w 785505029
    //   890: goto -> 566
    //   893: ishr
    //   894: swap
    //   895: bipush #12
    //   897: goto -> 980
    //   900: dup
    //   901: ldc_w 49152
    //   904: goto -> 22
    //   907: goto -> 1347
    //   910: iadd
    //   911: goto -> 696
    //   914: ldc_w -624736871
    //   917: ixor
    //   918: goto -> 133
    //   921: ishl
    //   922: goto -> 532
    //   925: aload_3
    //   926: iconst_0
    //   927: aaload
    //   928: checkcast java/lang/Integer
    //   931: invokevirtual intValue : ()I
    //   934: istore #4
    //   936: aload_3
    //   937: iconst_1
    //   938: aaload
    //   939: checkcast java/lang/String
    //   942: new java/lang/StringBuilder
    //   945: dup
    //   946: dup2_x1
    //   947: pop2
    //   948: invokespecial <init> : (Ljava/lang/String;)V
    //   951: ldc_w 1781000489
    //   954: goto -> 848
    //   957: iadd
    //   958: goto -> 124
    //   961: ldc_w 1577831079
    //   964: goto -> 146
    //   967: ldc_w 1209426480
    //   970: goto -> 1228
    //   973: dup2
    //   974: invokevirtual charAt : (I)C
    //   977: goto -> 345
    //   980: ishl
    //   981: ior
    //   982: goto -> 858
    //   985: ldc_w 3478516
    //   988: goto -> 421
    //   991: bipush #20
    //   993: goto -> 1010
    //   996: ixor
    //   997: goto -> 381
    //   1000: iand
    //   1001: goto -> 547
    //   1004: ldc_w -125702168
    //   1007: goto -> 195
    //   1010: isub
    //   1011: goto -> 1191
    //   1014: ixor
    //   1015: goto -> 961
    //   1018: ishr
    //   1019: swap
    //   1020: bipush #12
    //   1022: goto -> 570
    //   1025: ldc_w 949648453
    //   1028: goto -> 1014
    //   1031: iand
    //   1032: goto -> 458
    //   1035: pop2
    //   1036: invokevirtual toString : ()Ljava/lang/String;
    //   1039: astore #5
    //   1041: aload_3
    //   1042: iconst_2
    //   1043: aaload
    //   1044: checkcast java/lang/String
    //   1047: new java/lang/StringBuilder
    //   1050: dup
    //   1051: dup2_x1
    //   1052: pop2
    //   1053: invokespecial <init> : (Ljava/lang/String;)V
    //   1056: ldc_w 564329576
    //   1059: goto -> 1123
    //   1062: iand
    //   1063: bipush #13
    //   1065: goto -> 78
    //   1068: dup
    //   1069: ldc_w 57344
    //   1072: goto -> 1062
    //   1075: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1078: goto -> 187
    //   1081: ldc_w 1240226695
    //   1084: goto -> 364
    //   1087: pop2
    //   1088: invokevirtual toString : ()Ljava/lang/String;
    //   1091: iconst_0
    //   1092: ldc wmu
    //   1094: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1097: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1100: astore #6
    //   1102: aload_3
    //   1103: iconst_3
    //   1104: aaload
    //   1105: checkcast java/lang/String
    //   1108: new java/lang/StringBuilder
    //   1111: dup
    //   1112: dup2_x1
    //   1113: pop2
    //   1114: invokespecial <init> : (Ljava/lang/String;)V
    //   1117: ldc_w 1018584001
    //   1120: goto -> 100
    //   1123: ldc_w 827336077
    //   1126: goto -> 183
    //   1129: iconst_0
    //   1130: ior
    //   1131: goto -> 326
    //   1134: ishr
    //   1135: swap
    //   1136: bipush #10
    //   1138: goto -> 679
    //   1141: pop
    //   1142: goto -> 1004
    //   1145: dup
    //   1146: ldc_w 65520
    //   1149: goto -> 254
    //   1152: dup
    //   1153: ldc_w 65535
    //   1156: goto -> 259
    //   1159: ixor
    //   1160: goto -> 454
    //   1163: dup
    //   1164: goto -> 734
    //   1167: isub
    //   1168: goto -> 112
    //   1171: ldc_w -312368436
    //   1174: goto -> 670
    //   1177: pop
    //   1178: goto -> 508
    //   1181: ishr
    //   1182: swap
    //   1183: iconst_5
    //   1184: goto -> 542
    //   1187: ishr
    //   1188: goto -> 985
    //   1191: dup
    //   1192: goto -> 177
    //   1195: astore_0
    //   1196: new java/lang/invoke/MutableCallSite
    //   1199: dup
    //   1200: aload_0
    //   1201: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1204: areturn
    //   1205: pop
    //   1206: goto -> 1370
    //   1209: iadd
    //   1210: goto -> 683
    //   1213: dup
    //   1214: iconst_0
    //   1215: goto -> 686
    //   1218: iand
    //   1219: goto -> 435
    //   1222: ldc_w 1563895688
    //   1225: goto -> 1326
    //   1228: isub
    //   1229: goto -> 626
    //   1232: ishr
    //   1233: goto -> 316
    //   1236: swap
    //   1237: iconst_1
    //   1238: ishl
    //   1239: ior
    //   1240: goto -> 1429
    //   1243: ldc_w 1937517512
    //   1246: goto -> 844
    //   1249: iand
    //   1250: iconst_2
    //   1251: goto -> 501
    //   1254: iadd
    //   1255: goto -> 879
    //   1258: ldc_w 1542179596
    //   1261: goto -> 156
    //   1264: sipush #167
    //   1267: iadd
    //   1268: goto -> 494
    //   1271: i2c
    //   1272: goto -> 661
    //   1275: ishr
    //   1276: swap
    //   1277: bipush #16
    //   1279: goto -> 1302
    //   1282: isub
    //   1283: goto -> 88
    //   1286: pop
    //   1287: goto -> 38
    //   1290: ldc_w 253823232
    //   1293: goto -> 1218
    //   1296: sipush #178
    //   1299: goto -> 1282
    //   1302: ishl
    //   1303: ior
    //   1304: goto -> 462
    //   1307: ldc_w 1279030632
    //   1310: goto -> 719
    //   1313: ldc_w 1496557027
    //   1316: goto -> 129
    //   1319: dup
    //   1320: ifnonnull -> 187
    //   1323: goto -> 1177
    //   1326: isub
    //   1327: goto -> 1258
    //   1330: ldc_w 562942395
    //   1333: ixor
    //   1334: goto -> 1129
    //   1337: if_icmpge -> 264
    //   1340: goto -> 1205
    //   1343: pop
    //   1344: goto -> 1171
    //   1347: iconst_0
    //   1348: istore #11
    //   1350: aload_3
    //   1351: iconst_4
    //   1352: aaload
    //   1353: checkcast java/lang/Integer
    //   1356: invokevirtual intValue : ()I
    //   1359: istore #10
    //   1361: goto -> 468
    //   1364: ishr
    //   1365: swap
    //   1366: iconst_1
    //   1367: goto -> 527
    //   1370: dup2
    //   1371: invokevirtual charAt : (I)C
    //   1374: goto -> 715
    //   1377: dup2
    //   1378: invokevirtual charAt : (I)C
    //   1381: goto -> 232
    //   1384: iand
    //   1385: bipush #15
    //   1387: goto -> 536
    //   1390: ldc_w 1175722986
    //   1393: goto -> 638
    //   1396: isub
    //   1397: goto -> 393
    //   1400: iand
    //   1401: goto -> 337
    //   1404: dup2_x2
    //   1405: pop2
    //   1406: dup2_x2
    //   1407: dup2_x1
    //   1408: pop2
    //   1409: invokevirtual setCharAt : (IC)V
    //   1412: goto -> 1286
    //   1415: ldc_w 1515325275
    //   1418: goto -> 996
    //   1421: iadd
    //   1422: goto -> 887
    //   1425: dup2
    //   1426: goto -> 1337
    //   1429: sipush #186
    //   1432: isub
    //   1433: goto -> 374
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\wmu.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */