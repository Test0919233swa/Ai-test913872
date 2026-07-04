import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class bi extends wj {
  public gr qr;
  
  public float ce = 3.0F;
  
  public pw aet;
  
  public pw yq;
  
  public int loi = 13;
  
  public float lb = 0.002F;
  
  public float yf;
  
  public static final MethodHandle[] qfd = new MethodHandle[-437607303 >>> -437607303 ^ 0x39];
  
  public bi(mb parammb, qee paramqee, int paramInt) {
    // Byte code:
    //   0: goto -> 104
    //   3: fconst_0
    //   4: goto -> 7
    //   7: putfield yf : F
    //   10: return
    //   11: aload_0
    //   12: aload_1
    //   13: aload_2
    //   14: iload_3
    //   15: invokespecial <init> : (Lmb;Lqee;I)V
    //   18: aload_0
    //   19: ldc 3.0
    //   21: putfield ce : F
    //   24: aload_0
    //   25: bipush #100
    //   27: bipush #100
    //   29: bipush #110
    //   31: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   36: checkcast pw
    //   39: putfield aet : Lpw;
    //   42: aload_0
    //   43: bipush #40
    //   45: bipush #40
    //   47: bipush #45
    //   49: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   54: checkcast pw
    //   57: putfield yq : Lpw;
    //   60: aload_0
    //   61: bipush #13
    //   63: putfield loi : I
    //   66: aload_0
    //   67: ldc 0.002
    //   69: putfield lb : F
    //   72: aload_0
    //   73: fconst_0
    //   74: putfield yf : F
    //   77: aload_0
    //   78: aload_2
    //   79: checkcast gr
    //   82: putfield qr : Lgr;
    //   85: aload_0
    //   86: aload_0
    //   87: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   97: ifeq -> 3
    //   100: fconst_1
    //   101: goto -> 7
    //   104: goto -> 11
  }
  
  public void vk(mv parammv, int paramInt1, int paramInt2, float paramFloat) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: fload #4
    //   8: ldc 0.05
    //   10: fmul
    //   11: fstore #5
    //   13: aload_0
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   24: ifeq -> 160
    //   27: fconst_1
    //   28: goto -> 31
    //   31: fstore #6
    //   33: aload_0
    //   34: aload_0
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   40: f2d
    //   41: fload #6
    //   43: f2d
    //   44: ldc2_w 0.0020000000949949026
    //   47: fload #5
    //   49: f2d
    //   50: <illegal opcode> JNT : (DDDD)D
    //   55: d2f
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   61: aload_0
    //   62: aload_0
    //   63: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   68: f2d
    //   69: dconst_0
    //   70: dconst_1
    //   71: <illegal opcode> JNT : (DDD)D
    //   76: d2f
    //   77: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   82: aload_0
    //   83: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   88: aload_0
    //   89: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   94: iadd
    //   95: aload_0
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   101: iadd
    //   102: aload_0
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   108: iconst_2
    //   109: idiv
    //   110: iadd
    //   111: bipush #6
    //   113: isub
    //   114: istore #7
    //   116: aload_1
    //   117: aload_0
    //   118: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   123: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   128: aload_0
    //   129: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   134: bipush #27
    //   136: iadd
    //   137: i2d
    //   138: iload #7
    //   140: i2d
    //   141: <illegal opcode> JNT : ()Lpw;
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   151: pop2
    //   152: aload_0
    //   153: aload_1
    //   154: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   159: return
    //   160: fconst_0
    //   161: goto -> 31
  }
  
  public void ozs(mv parammv) {
    // Byte code:
    //   0: goto -> 4
    //   3: return
    //   4: goto -> 7
    //   7: aload_0
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   13: bipush #8
    //   15: iadd
    //   16: istore_2
    //   17: aload_0
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   23: aload_0
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   29: iadd
    //   30: aload_0
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   36: iadd
    //   37: aload_0
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   43: iconst_2
    //   44: idiv
    //   45: iadd
    //   46: bipush #6
    //   48: isub
    //   49: istore_3
    //   50: aload_1
    //   51: aload_0
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   57: iload_2
    //   58: i2d
    //   59: iload_3
    //   60: i2d
    //   61: iload_2
    //   62: bipush #13
    //   64: iadd
    //   65: i2d
    //   66: iload_3
    //   67: bipush #13
    //   69: iadd
    //   70: i2d
    //   71: ldc2_w 3.0
    //   74: ldc2_w 3.0
    //   77: ldc2_w 3.0
    //   80: ldc2_w 3.0
    //   83: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   88: aload_1
    //   89: aload_0
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   95: iload_2
    //   96: iconst_1
    //   97: iadd
    //   98: i2d
    //   99: iload_3
    //   100: iconst_1
    //   101: iadd
    //   102: i2d
    //   103: iload_2
    //   104: bipush #13
    //   106: iadd
    //   107: iconst_1
    //   108: isub
    //   109: i2d
    //   110: iload_3
    //   111: bipush #13
    //   113: iadd
    //   114: iconst_1
    //   115: isub
    //   116: i2d
    //   117: ldc2_w 2.5
    //   120: ldc2_w 2.5
    //   123: ldc2_w 2.5
    //   126: ldc2_w 2.5
    //   129: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   134: aload_0
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   140: ldc 0.01
    //   142: fcmpl
    //   143: ifle -> 3
    //   146: aload_0
    //   147: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   152: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   157: aload_0
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   163: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   168: aload_0
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   179: ldc_w 255.0
    //   182: aload_0
    //   183: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   188: fmul
    //   189: f2i
    //   190: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   195: checkcast pw
    //   198: astore #4
    //   200: ldc_w 9.0
    //   203: fstore #5
    //   205: iload_2
    //   206: iconst_2
    //   207: iadd
    //   208: i2f
    //   209: fload #5
    //   211: fconst_1
    //   212: aload_0
    //   213: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   218: fsub
    //   219: fmul
    //   220: fconst_2
    //   221: fdiv
    //   222: fadd
    //   223: fstore #6
    //   225: iload_3
    //   226: iconst_2
    //   227: iadd
    //   228: i2f
    //   229: fload #5
    //   231: fconst_1
    //   232: aload_0
    //   233: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   238: fsub
    //   239: fmul
    //   240: fconst_2
    //   241: fdiv
    //   242: fadd
    //   243: fstore #7
    //   245: aload_1
    //   246: aload #4
    //   248: fload #6
    //   250: f2d
    //   251: fload #7
    //   253: f2d
    //   254: fload #6
    //   256: fload #5
    //   258: aload_0
    //   259: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   264: fmul
    //   265: fadd
    //   266: f2d
    //   267: fload #7
    //   269: fload #5
    //   271: aload_0
    //   272: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   277: fmul
    //   278: fadd
    //   279: f2d
    //   280: ldc2_w 1.5
    //   283: ldc2_w 1.5
    //   286: ldc2_w 1.5
    //   289: ldc2_w 1.5
    //   292: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   297: aload_0
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   303: ldc_w 0.7
    //   306: fcmpl
    //   307: ifle -> 3
    //   310: aload_0
    //   311: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   316: ldc_w 0.7
    //   319: fsub
    //   320: ldc_w 3.33
    //   323: fmul
    //   324: fstore #8
    //   326: aload_1
    //   327: aload_0
    //   328: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   333: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   338: aload_0
    //   339: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   344: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   349: aload_0
    //   350: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   355: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   360: ldc_w 40.0
    //   363: fload #8
    //   365: fmul
    //   366: f2i
    //   367: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   372: checkcast pw
    //   375: iload_2
    //   376: iconst_1
    //   377: isub
    //   378: i2d
    //   379: iload_3
    //   380: iconst_1
    //   381: isub
    //   382: i2d
    //   383: iload_2
    //   384: bipush #13
    //   386: iadd
    //   387: iconst_1
    //   388: iadd
    //   389: i2d
    //   390: iload_3
    //   391: bipush #13
    //   393: iadd
    //   394: iconst_1
    //   395: iadd
    //   396: i2d
    //   397: ldc2_w 3.5
    //   400: ldc2_w 3.5
    //   403: ldc2_w 3.5
    //   406: ldc2_w 3.5
    //   409: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   414: goto -> 3
  }
  
  public void yz(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 14
    //   6: aload_0
    //   7: aload_1
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   13: return
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   20: ifeq -> 6
    //   23: aload_0
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Lmb;
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   34: ifeq -> 6
    //   37: aload_1
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   43: sipush #259
    //   46: if_icmpne -> 6
    //   49: aload_0
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   55: aload_0
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   71: goto -> 6
  }
  
  public void yr(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: aload_1
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   13: aload_1
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;DD)Z
    //   24: ifeq -> 50
    //   27: aload_1
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   33: ifne -> 50
    //   36: aload_0
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   47: goto -> 50
    //   50: aload_0
    //   51: aload_1
    //   52: iload_2
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   58: return
  }
  
  public void zxs() {
    // Byte code:
    //   0: goto -> 38
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: aload_0
    //   10: aload_0
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   21: ifeq -> 28
    //   24: fconst_1
    //   25: goto -> 32
    //   28: fconst_0
    //   29: goto -> 32
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   37: return
    //   38: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1296
    //   3: bipush #6
    //   5: ishr
    //   6: goto -> 1111
    //   9: ldc_w 1907205554
    //   12: goto -> 197
    //   15: ldc_w 1936778743
    //   18: goto -> 1091
    //   21: ldc_w -42110937
    //   24: goto -> 1007
    //   27: ldc_w 739316666
    //   30: goto -> 773
    //   33: ior
    //   34: goto -> 710
    //   37: ior
    //   38: goto -> 270
    //   41: ldc_w 222550049
    //   44: goto -> 1254
    //   47: ldc_w 1815938103
    //   50: goto -> 115
    //   53: sipush #241
    //   56: iadd
    //   57: goto -> 466
    //   60: getstatic bi.qfd : [Ljava/lang/invoke/MethodHandle;
    //   63: iload #10
    //   65: goto -> 191
    //   68: ldc_w 515569494
    //   71: goto -> 1210
    //   74: dup
    //   75: goto -> 279
    //   78: iadd
    //   79: goto -> 972
    //   82: iand
    //   83: goto -> 1311
    //   86: aload_0
    //   87: aload #7
    //   89: aload #5
    //   91: aload #6
    //   93: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   96: goto -> 1235
    //   99: iadd
    //   100: goto -> 1373
    //   103: pop
    //   104: goto -> 716
    //   107: ixor
    //   108: goto -> 810
    //   111: iconst_0
    //   112: goto -> 943
    //   115: iadd
    //   116: goto -> 1018
    //   119: ixor
    //   120: goto -> 804
    //   123: bipush #44
    //   125: goto -> 649
    //   128: ixor
    //   129: goto -> 1206
    //   132: iadd
    //   133: goto -> 1326
    //   136: swap
    //   137: dup
    //   138: invokevirtual length : ()I
    //   141: swap
    //   142: dup_x2
    //   143: pop
    //   144: goto -> 308
    //   147: ishl
    //   148: ior
    //   149: goto -> 370
    //   152: bipush #7
    //   154: ixor
    //   155: goto -> 460
    //   158: goto -> 830
    //   161: ior
    //   162: goto -> 900
    //   165: ldc_w 2070025887
    //   168: goto -> 1123
    //   171: ldc_w 824377344
    //   174: goto -> 1119
    //   177: dup
    //   178: goto -> 406
    //   181: ishr
    //   182: swap
    //   183: iconst_2
    //   184: goto -> 1079
    //   187: iadd
    //   188: goto -> 158
    //   191: ldc_w 590231406
    //   194: goto -> 1158
    //   197: ixor
    //   198: goto -> 1316
    //   201: pop2
    //   202: invokevirtual toString : ()Ljava/lang/String;
    //   205: ldc bi
    //   207: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   210: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   213: astore #6
    //   215: aload_3
    //   216: iconst_3
    //   217: aaload
    //   218: checkcast java/lang/String
    //   221: new java/lang/StringBuilder
    //   224: dup
    //   225: dup2_x1
    //   226: pop2
    //   227: invokespecial <init> : (Ljava/lang/String;)V
    //   230: ldc_w -605315825
    //   233: goto -> 549
    //   236: ixor
    //   237: goto -> 15
    //   240: ldc_w 1387045411
    //   243: goto -> 760
    //   246: ishl
    //   247: ior
    //   248: goto -> 879
    //   251: ldc_w 425571988
    //   254: goto -> 236
    //   257: iand
    //   258: goto -> 830
    //   261: iand
    //   262: iconst_2
    //   263: goto -> 742
    //   266: iadd
    //   267: goto -> 165
    //   270: dup
    //   271: goto -> 1170
    //   274: ishl
    //   275: ior
    //   276: goto -> 543
    //   279: ldc_w 65472
    //   282: iand
    //   283: goto -> 3
    //   286: ishr
    //   287: swap
    //   288: bipush #14
    //   290: goto -> 990
    //   293: ior
    //   294: goto -> 1200
    //   297: swap
    //   298: dup
    //   299: invokevirtual length : ()I
    //   302: swap
    //   303: dup_x2
    //   304: pop
    //   305: goto -> 1101
    //   308: dup2
    //   309: goto -> 1144
    //   312: iand
    //   313: iconst_2
    //   314: goto -> 785
    //   317: aload_3
    //   318: iconst_0
    //   319: aaload
    //   320: checkcast java/lang/Integer
    //   323: invokevirtual intValue : ()I
    //   326: istore #4
    //   328: aload_3
    //   329: iconst_1
    //   330: aaload
    //   331: checkcast java/lang/String
    //   334: new java/lang/StringBuilder
    //   337: dup
    //   338: dup2_x1
    //   339: pop2
    //   340: invokespecial <init> : (Ljava/lang/String;)V
    //   343: ldc_w -194563805
    //   346: goto -> 954
    //   349: ldc_w 267744399
    //   352: goto -> 555
    //   355: dup
    //   356: goto -> 1344
    //   359: ixor
    //   360: goto -> 873
    //   363: ishr
    //   364: swap
    //   365: bipush #14
    //   367: goto -> 246
    //   370: i2c
    //   371: goto -> 355
    //   374: ldc_w 1827209481
    //   377: goto -> 1176
    //   380: i2c
    //   381: goto -> 663
    //   384: aload_0
    //   385: aload #7
    //   387: aload #5
    //   389: aload #6
    //   391: ldc bi
    //   393: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   396: goto -> 1235
    //   399: ishr
    //   400: swap
    //   401: bipush #16
    //   403: goto -> 438
    //   406: ixor
    //   407: goto -> 1359
    //   410: if_icmpge -> 471
    //   413: goto -> 513
    //   416: aload_2
    //   417: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   420: goto -> 684
    //   423: ldc_w -13218290
    //   426: goto -> 863
    //   429: ishr
    //   430: swap
    //   431: iconst_4
    //   432: goto -> 274
    //   435: goto -> 136
    //   438: ishl
    //   439: goto -> 37
    //   442: dup
    //   443: dup2_x2
    //   444: pop2
    //   445: dup2_x2
    //   446: dup2_x1
    //   447: pop2
    //   448: invokevirtual setCharAt : (IC)V
    //   451: goto -> 1087
    //   454: ldc_w 1212435716
    //   457: goto -> 950
    //   460: bipush #105
    //   462: isub
    //   463: goto -> 521
    //   466: bipush #59
    //   468: goto -> 517
    //   471: pop2
    //   472: invokevirtual toString : ()Ljava/lang/String;
    //   475: iconst_0
    //   476: ldc bi
    //   478: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   481: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   484: astore #7
    //   486: iload #4
    //   488: goto -> 240
    //   491: ldc_w 222550049
    //   494: goto -> 639
    //   497: sipush #198
    //   500: goto -> 583
    //   503: ldc_w 735740797
    //   506: goto -> 1162
    //   509: dup
    //   510: goto -> 675
    //   513: pop
    //   514: goto -> 1337
    //   517: isub
    //   518: goto -> 694
    //   521: dup
    //   522: ldc_w 65532
    //   525: goto -> 1214
    //   528: iadd
    //   529: goto -> 380
    //   532: ishl
    //   533: goto -> 171
    //   536: dup
    //   537: ldc_w 65532
    //   540: goto -> 623
    //   543: bipush #45
    //   545: ixor
    //   546: goto -> 536
    //   549: ldc_w -287096737
    //   552: goto -> 653
    //   555: ixor
    //   556: goto -> 47
    //   559: sipush #237
    //   562: goto -> 999
    //   565: bipush #26
    //   567: goto -> 1127
    //   570: aload_0
    //   571: aload #7
    //   573: aload #5
    //   575: aload #6
    //   577: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   580: goto -> 1235
    //   583: ixor
    //   584: goto -> 857
    //   587: ldc_w 67125249
    //   590: iand
    //   591: goto -> 890
    //   594: iadd
    //   595: goto -> 754
    //   598: bipush #43
    //   600: goto -> 78
    //   603: ldc_w -87104606
    //   606: goto -> 509
    //   609: aload_3
    //   610: iconst_4
    //   611: aaload
    //   612: checkcast java/lang/Integer
    //   615: invokevirtual intValue : ()I
    //   618: istore #10
    //   620: goto -> 60
    //   623: iand
    //   624: iconst_2
    //   625: goto -> 286
    //   628: ishl
    //   629: ior
    //   630: goto -> 1274
    //   633: ldc_w 1300363704
    //   636: goto -> 1250
    //   639: isub
    //   640: goto -> 966
    //   643: sipush #218
    //   646: goto -> 1150
    //   649: isub
    //   650: goto -> 559
    //   653: isub
    //   654: goto -> 982
    //   657: ldc_w 1975058626
    //   660: goto -> 1258
    //   663: dup
    //   664: dup2_x2
    //   665: pop2
    //   666: dup2_x2
    //   667: dup2_x1
    //   668: pop2
    //   669: invokevirtual setCharAt : (IC)V
    //   672: goto -> 731
    //   675: imul
    //   676: goto -> 1219
    //   679: bipush #65
    //   681: goto -> 528
    //   684: astore_0
    //   685: new java/lang/invoke/MutableCallSite
    //   688: dup
    //   689: aload_0
    //   690: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   693: areturn
    //   694: bipush #63
    //   696: goto -> 1303
    //   699: iadd
    //   700: goto -> 123
    //   703: ldc_w -1713165586
    //   706: ior
    //   707: goto -> 1245
    //   710: sipush #197
    //   713: goto -> 699
    //   716: dup2
    //   717: invokevirtual charAt : (I)C
    //   720: goto -> 53
    //   723: ishl
    //   724: goto -> 33
    //   727: iand
    //   728: goto -> 1196
    //   731: pop
    //   732: goto -> 1268
    //   735: sipush #155
    //   738: isub
    //   739: goto -> 152
    //   742: ishr
    //   743: swap
    //   744: bipush #14
    //   746: goto -> 628
    //   749: bipush #15
    //   751: goto -> 1138
    //   754: ldc_w 2070025887
    //   757: goto -> 1154
    //   760: ixor
    //   761: goto -> 68
    //   764: goto -> 297
    //   767: ldc_w 65535
    //   770: goto -> 727
    //   773: ixor
    //   774: goto -> 503
    //   777: iand
    //   778: goto -> 187
    //   781: ishl
    //   782: goto -> 939
    //   785: ishr
    //   786: swap
    //   787: bipush #14
    //   789: goto -> 147
    //   792: isub
    //   793: goto -> 251
    //   796: dup
    //   797: goto -> 1105
    //   800: pop
    //   801: goto -> 317
    //   804: ldc_w 739316666
    //   807: goto -> 359
    //   810: ldc_w 1936778743
    //   813: goto -> 1355
    //   816: ldc_w 590231406
    //   819: goto -> 1322
    //   822: iand
    //   823: goto -> 111
    //   826: isub
    //   827: goto -> 643
    //   830: swap
    //   831: dup
    //   832: invokevirtual length : ()I
    //   835: swap
    //   836: dup_x2
    //   837: pop
    //   838: goto -> 1083
    //   841: aload_0
    //   842: aload #7
    //   844: aload #6
    //   846: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   849: goto -> 1235
    //   852: bipush #115
    //   854: goto -> 132
    //   857: sipush #216
    //   860: goto -> 1307
    //   863: ixor
    //   864: goto -> 297
    //   867: sipush #182
    //   870: goto -> 826
    //   873: ldc_w 735740797
    //   876: goto -> 792
    //   879: dup
    //   880: ldc_w 61440
    //   883: goto -> 1095
    //   886: iadd
    //   887: goto -> 349
    //   890: iadd
    //   891: goto -> 764
    //   894: ldc_w 1213185008
    //   897: goto -> 703
    //   900: sipush #193
    //   903: goto -> 1369
    //   906: if_icmpge -> 201
    //   909: goto -> 986
    //   912: pop2
    //   913: invokevirtual toString : ()Ljava/lang/String;
    //   916: astore #5
    //   918: aload_3
    //   919: iconst_2
    //   920: aaload
    //   921: checkcast java/lang/String
    //   924: new java/lang/StringBuilder
    //   927: dup
    //   928: dup2_x1
    //   929: pop2
    //   930: invokespecial <init> : (Ljava/lang/String;)V
    //   933: ldc_w -1691941116
    //   936: goto -> 21
    //   939: ior
    //   940: goto -> 1299
    //   943: ishr
    //   944: swap
    //   945: bipush #16
    //   947: goto -> 781
    //   950: iadd
    //   951: goto -> 1291
    //   954: ldc_w 1121760240
    //   957: goto -> 532
    //   960: ldc_w 425571988
    //   963: goto -> 107
    //   966: ldc_w 1212435716
    //   969: goto -> 99
    //   972: dup
    //   973: goto -> 767
    //   976: ldc_w 1737205688
    //   979: goto -> 594
    //   982: iconst_0
    //   983: goto -> 1186
    //   986: pop
    //   987: goto -> 1011
    //   990: ishl
    //   991: ior
    //   992: goto -> 1131
    //   995: iadd
    //   996: goto -> 633
    //   999: isub
    //   1000: goto -> 598
    //   1003: iand
    //   1004: goto -> 749
    //   1007: ishr
    //   1008: goto -> 423
    //   1011: dup2
    //   1012: invokevirtual charAt : (I)C
    //   1015: goto -> 74
    //   1018: lookupswitch default -> 1068, 560420994 -> 86, 653883881 -> 570, 915131327 -> 384, 1607877676 -> 86, 1850248920 -> 841
    //   1068: new java/lang/UnsupportedOperationException
    //   1071: dup
    //   1072: ldc_w 'Unsupported handle type!'
    //   1075: invokespecial <init> : (Ljava/lang/String;)V
    //   1078: athrow
    //   1079: ishl
    //   1080: goto -> 161
    //   1083: dup2
    //   1084: goto -> 410
    //   1087: pop
    //   1088: goto -> 603
    //   1091: iadd
    //   1092: goto -> 976
    //   1095: iand
    //   1096: bipush #12
    //   1098: goto -> 429
    //   1101: dup2
    //   1102: goto -> 906
    //   1105: ldc_w 32768
    //   1108: goto -> 1003
    //   1111: swap
    //   1112: bipush #10
    //   1114: ishl
    //   1115: ior
    //   1116: goto -> 735
    //   1119: ixor
    //   1120: goto -> 136
    //   1123: iadd
    //   1124: goto -> 491
    //   1127: iadd
    //   1128: goto -> 679
    //   1131: dup
    //   1132: ldc_w 65532
    //   1135: goto -> 261
    //   1138: ishr
    //   1139: swap
    //   1140: iconst_1
    //   1141: goto -> 723
    //   1144: if_icmpge -> 912
    //   1147: goto -> 103
    //   1150: isub
    //   1151: goto -> 852
    //   1154: iadd
    //   1155: goto -> 41
    //   1158: iadd
    //   1159: goto -> 657
    //   1162: isub
    //   1163: goto -> 960
    //   1166: isub
    //   1167: goto -> 374
    //   1170: ldc_w 65535
    //   1173: goto -> 822
    //   1176: ixor
    //   1177: goto -> 1262
    //   1180: ldc_w 1737205688
    //   1183: goto -> 266
    //   1186: ior
    //   1187: goto -> 1229
    //   1190: ldc_w 1975058626
    //   1193: goto -> 119
    //   1196: iconst_0
    //   1197: goto -> 399
    //   1200: ldc_w 1677871369
    //   1203: goto -> 777
    //   1206: iadd
    //   1207: goto -> 435
    //   1210: ixor
    //   1211: goto -> 9
    //   1214: iand
    //   1215: iconst_2
    //   1216: goto -> 363
    //   1219: iconst_1
    //   1220: goto -> 293
    //   1223: ldc_w 1305873202
    //   1226: goto -> 1166
    //   1229: ldc_w 47546441
    //   1232: goto -> 257
    //   1235: dup
    //   1236: getstatic bi.qfd : [Ljava/lang/invoke/MethodHandle;
    //   1239: swap
    //   1240: iload #10
    //   1242: goto -> 816
    //   1245: iconst_1
    //   1246: ior
    //   1247: goto -> 587
    //   1250: iadd
    //   1251: goto -> 1223
    //   1254: isub
    //   1255: goto -> 454
    //   1258: ixor
    //   1259: goto -> 27
    //   1262: ldc_w 116224288
    //   1265: goto -> 886
    //   1268: ldc_w 1131514186
    //   1271: goto -> 177
    //   1274: dup
    //   1275: ldc_w 65532
    //   1278: goto -> 312
    //   1281: bipush #30
    //   1283: ixor
    //   1284: goto -> 497
    //   1287: pop
    //   1288: goto -> 894
    //   1291: swap
    //   1292: aastore
    //   1293: goto -> 416
    //   1296: goto -> 609
    //   1299: i2c
    //   1300: goto -> 442
    //   1303: ixor
    //   1304: goto -> 867
    //   1307: isub
    //   1308: goto -> 796
    //   1311: bipush #14
    //   1313: goto -> 181
    //   1316: ldc_w 1215146240
    //   1319: goto -> 995
    //   1322: iadd
    //   1323: goto -> 1190
    //   1326: dup
    //   1327: goto -> 1363
    //   1330: dup
    //   1331: ifnonnull -> 1235
    //   1334: goto -> 800
    //   1337: dup2
    //   1338: invokevirtual charAt : (I)C
    //   1341: goto -> 1281
    //   1344: dup2_x2
    //   1345: pop2
    //   1346: dup2_x2
    //   1347: dup2_x1
    //   1348: pop2
    //   1349: invokevirtual setCharAt : (IC)V
    //   1352: goto -> 1287
    //   1355: iadd
    //   1356: goto -> 1180
    //   1359: iconst_1
    //   1360: goto -> 128
    //   1363: ldc_w 49152
    //   1366: goto -> 82
    //   1369: iadd
    //   1370: goto -> 565
    //   1373: aaload
    //   1374: goto -> 1330
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 535
    //   3: ldc_w 49152
    //   6: goto -> 896
    //   9: ldc_w 1944073463
    //   12: goto -> 768
    //   15: ior
    //   16: goto -> 1011
    //   19: ldc_w 285472576
    //   22: goto -> 25
    //   25: isub
    //   26: goto -> 1303
    //   29: sipush #16512
    //   32: goto -> 1354
    //   35: ior
    //   36: goto -> 427
    //   39: pop
    //   40: goto -> 149
    //   43: swap
    //   44: bipush #16
    //   46: ishl
    //   47: goto -> 35
    //   50: iconst_0
    //   51: ishr
    //   52: goto -> 43
    //   55: ixor
    //   56: goto -> 1337
    //   59: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   62: goto -> 549
    //   65: iand
    //   66: goto -> 672
    //   69: sipush #147
    //   72: goto -> 309
    //   75: goto -> 906
    //   78: ixor
    //   79: goto -> 1297
    //   82: isub
    //   83: goto -> 1252
    //   86: isub
    //   87: goto -> 417
    //   90: ldc_w 383028528
    //   93: goto -> 706
    //   96: sipush #218
    //   99: goto -> 917
    //   102: iadd
    //   103: goto -> 995
    //   106: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   109: goto -> 549
    //   112: goto -> 710
    //   115: iadd
    //   116: goto -> 1119
    //   119: dup
    //   120: getstatic bi.qfd : [Ljava/lang/invoke/MethodHandle;
    //   123: swap
    //   124: iload #10
    //   126: goto -> 1001
    //   129: ishl
    //   130: ior
    //   131: goto -> 202
    //   134: dup2
    //   135: goto -> 1160
    //   138: ldc_w 391368881
    //   141: ishl
    //   142: goto -> 856
    //   145: ior
    //   146: goto -> 510
    //   149: ldc_w 73933335
    //   152: goto -> 959
    //   155: dup
    //   156: ldc_w 65504
    //   159: goto -> 1228
    //   162: dup
    //   163: goto -> 538
    //   166: ishl
    //   167: goto -> 90
    //   170: ixor
    //   171: goto -> 784
    //   174: getstatic bi.qfd : [Ljava/lang/invoke/MethodHandle;
    //   177: iload #10
    //   179: goto -> 736
    //   182: ldc_w 65528
    //   185: iand
    //   186: goto -> 495
    //   189: ldc_w 898900
    //   192: goto -> 594
    //   195: dup
    //   196: ldc_w 49152
    //   199: goto -> 375
    //   202: sipush #144
    //   205: iadd
    //   206: goto -> 583
    //   209: dup
    //   210: dup2_x2
    //   211: pop2
    //   212: dup2_x2
    //   213: dup2_x1
    //   214: pop2
    //   215: invokevirtual setCharAt : (IC)V
    //   218: goto -> 526
    //   221: ixor
    //   222: goto -> 242
    //   225: iconst_0
    //   226: goto -> 965
    //   229: bipush #108
    //   231: iadd
    //   232: goto -> 721
    //   235: ishr
    //   236: swap
    //   237: bipush #12
    //   239: goto -> 248
    //   242: ldc_w 1913312
    //   245: goto -> 440
    //   248: ishl
    //   249: ior
    //   250: goto -> 229
    //   253: goto -> 1343
    //   256: isub
    //   257: goto -> 275
    //   260: dup
    //   261: goto -> 3
    //   264: dup2_x2
    //   265: pop2
    //   266: dup2_x2
    //   267: dup2_x1
    //   268: pop2
    //   269: invokevirtual setCharAt : (IC)V
    //   272: goto -> 39
    //   275: ldc_w 698207221
    //   278: goto -> 102
    //   281: ldc_w 541097072
    //   284: goto -> 55
    //   287: iadd
    //   288: goto -> 1094
    //   291: swap
    //   292: aastore
    //   293: goto -> 1213
    //   296: dup2
    //   297: invokevirtual charAt : (I)C
    //   300: goto -> 772
    //   303: iand
    //   304: bipush #6
    //   306: goto -> 742
    //   309: iadd
    //   310: goto -> 1007
    //   313: pop
    //   314: goto -> 881
    //   317: iadd
    //   318: goto -> 779
    //   321: ior
    //   322: goto -> 260
    //   325: pop
    //   326: goto -> 1206
    //   329: new java/lang/UnsupportedOperationException
    //   332: dup
    //   333: ldc_w 'Unsupported handle type!'
    //   336: invokespecial <init> : (Ljava/lang/String;)V
    //   339: athrow
    //   340: sipush #213
    //   343: goto -> 877
    //   346: ldc_w 1208626477
    //   349: goto -> 1209
    //   352: ixor
    //   353: goto -> 1283
    //   356: iconst_0
    //   357: goto -> 1104
    //   360: ishl
    //   361: ior
    //   362: goto -> 1242
    //   365: ishr
    //   366: swap
    //   367: iconst_0
    //   368: goto -> 888
    //   371: iadd
    //   372: goto -> 614
    //   375: iand
    //   376: bipush #14
    //   378: goto -> 975
    //   381: pop2
    //   382: invokevirtual toString : ()Ljava/lang/String;
    //   385: iconst_0
    //   386: ldc bi
    //   388: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   391: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   394: astore #6
    //   396: aload_3
    //   397: iconst_3
    //   398: aaload
    //   399: checkcast java/lang/String
    //   402: new java/lang/StringBuilder
    //   405: dup
    //   406: dup2_x1
    //   407: pop2
    //   408: invokespecial <init> : (Ljava/lang/String;)V
    //   411: ldc_w 383028528
    //   414: goto -> 162
    //   417: ldc_w -396088631
    //   420: goto -> 1289
    //   423: iadd
    //   424: goto -> 1313
    //   427: sipush #211
    //   430: goto -> 82
    //   433: swap
    //   434: bipush #13
    //   436: ishl
    //   437: goto -> 321
    //   440: iadd
    //   441: goto -> 291
    //   444: ishl
    //   445: ior
    //   446: goto -> 195
    //   449: ldc_w 65535
    //   452: iand
    //   453: goto -> 50
    //   456: ior
    //   457: goto -> 608
    //   460: pop
    //   461: goto -> 1380
    //   464: iadd
    //   465: goto -> 579
    //   468: if_icmpge -> 381
    //   471: goto -> 313
    //   474: iconst_0
    //   475: istore #11
    //   477: aload_3
    //   478: iconst_4
    //   479: aaload
    //   480: checkcast java/lang/Integer
    //   483: invokevirtual intValue : ()I
    //   486: istore #10
    //   488: goto -> 174
    //   491: pop
    //   492: goto -> 1330
    //   495: iconst_3
    //   496: ishr
    //   497: goto -> 433
    //   500: ixor
    //   501: goto -> 628
    //   504: ldc_w 1495581509
    //   507: goto -> 78
    //   510: ldc_w 536720982
    //   513: goto -> 1048
    //   516: astore_0
    //   517: new java/lang/invoke/MutableCallSite
    //   520: dup
    //   521: aload_0
    //   522: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   525: areturn
    //   526: pop
    //   527: goto -> 1262
    //   530: bipush #11
    //   532: goto -> 865
    //   535: goto -> 474
    //   538: dup
    //   539: imul
    //   540: goto -> 166
    //   543: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   546: goto -> 549
    //   549: iload #11
    //   551: ifeq -> 119
    //   554: goto -> 1358
    //   557: ldc_w -17053162
    //   560: goto -> 86
    //   563: ldc_w 442898778
    //   566: goto -> 1224
    //   569: ishl
    //   570: ior
    //   571: goto -> 991
    //   574: bipush #16
    //   576: goto -> 365
    //   579: i2c
    //   580: goto -> 861
    //   583: dup
    //   584: ldc_w 65472
    //   587: goto -> 303
    //   590: ishl
    //   591: goto -> 1100
    //   594: ixor
    //   595: goto -> 1042
    //   598: isub
    //   599: goto -> 985
    //   602: ldc_w 1156488458
    //   605: goto -> 695
    //   608: ldc_w 102133988
    //   611: goto -> 1326
    //   614: ldc_w 1510627321
    //   617: goto -> 1198
    //   620: iadd
    //   621: goto -> 96
    //   624: ixor
    //   625: goto -> 871
    //   628: ldc_w 1451585106
    //   631: goto -> 798
    //   634: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   637: goto -> 549
    //   640: aload_3
    //   641: iconst_0
    //   642: aaload
    //   643: checkcast java/lang/Integer
    //   646: invokevirtual intValue : ()I
    //   649: istore #4
    //   651: aload_3
    //   652: iconst_1
    //   653: aaload
    //   654: checkcast java/lang/String
    //   657: new java/lang/StringBuilder
    //   660: dup
    //   661: dup2_x1
    //   662: pop2
    //   663: invokespecial <init> : (Ljava/lang/String;)V
    //   666: ldc_w 1098201977
    //   669: goto -> 602
    //   672: iconst_0
    //   673: goto -> 456
    //   676: ishr
    //   677: swap
    //   678: bipush #12
    //   680: goto -> 444
    //   683: aaload
    //   684: goto -> 1108
    //   687: dup
    //   688: goto -> 449
    //   691: isub
    //   692: goto -> 840
    //   695: ior
    //   696: goto -> 356
    //   699: dup2
    //   700: if_icmpge -> 802
    //   703: goto -> 491
    //   706: ixor
    //   707: goto -> 906
    //   710: swap
    //   711: dup
    //   712: invokevirtual length : ()I
    //   715: swap
    //   716: dup_x2
    //   717: pop
    //   718: goto -> 1258
    //   721: dup
    //   722: ldc_w 65520
    //   725: goto -> 831
    //   728: isub
    //   729: goto -> 1268
    //   732: iadd
    //   733: goto -> 1176
    //   736: ldc_w 356128581
    //   739: goto -> 624
    //   742: ishr
    //   743: swap
    //   744: bipush #10
    //   746: goto -> 360
    //   749: sipush #133
    //   752: goto -> 1023
    //   755: ior
    //   756: goto -> 1037
    //   759: bipush #14
    //   761: goto -> 1082
    //   764: ixor
    //   765: goto -> 969
    //   768: isub
    //   769: goto -> 563
    //   772: sipush #154
    //   775: iadd
    //   776: goto -> 1319
    //   779: bipush #29
    //   781: goto -> 352
    //   784: ldc_w 541097072
    //   787: goto -> 500
    //   790: iadd
    //   791: goto -> 112
    //   794: iadd
    //   795: goto -> 189
    //   798: iadd
    //   799: goto -> 504
    //   802: pop2
    //   803: invokevirtual toString : ()Ljava/lang/String;
    //   806: ldc bi
    //   808: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   811: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   814: invokevirtual returnType : ()Ljava/lang/Class;
    //   817: astore #7
    //   819: aload_0
    //   820: aload #6
    //   822: aload #5
    //   824: aload #7
    //   826: iload #4
    //   828: goto -> 9
    //   831: iand
    //   832: iconst_4
    //   833: goto -> 676
    //   836: isub
    //   837: goto -> 749
    //   840: sipush #148
    //   843: goto -> 620
    //   846: ldc_w 328492826
    //   849: goto -> 1188
    //   852: ixor
    //   853: goto -> 846
    //   856: iconst_1
    //   857: ior
    //   858: goto -> 1369
    //   861: dup
    //   862: goto -> 264
    //   865: ishr
    //   866: swap
    //   867: iconst_5
    //   868: goto -> 1027
    //   871: ldc_w 328492826
    //   874: goto -> 598
    //   877: isub
    //   878: goto -> 1233
    //   881: dup2
    //   882: invokevirtual charAt : (I)C
    //   885: goto -> 1115
    //   888: ishl
    //   889: goto -> 15
    //   892: iadd
    //   893: goto -> 75
    //   896: iand
    //   897: goto -> 759
    //   900: sipush #234
    //   903: goto -> 728
    //   906: swap
    //   907: dup
    //   908: invokevirtual length : ()I
    //   911: swap
    //   912: dup_x2
    //   913: pop
    //   914: goto -> 699
    //   917: ixor
    //   918: goto -> 900
    //   921: dup2_x2
    //   922: pop2
    //   923: dup2_x2
    //   924: dup2_x1
    //   925: pop2
    //   926: invokevirtual setCharAt : (IC)V
    //   929: goto -> 460
    //   932: pop2
    //   933: invokevirtual toString : ()Ljava/lang/String;
    //   936: astore #5
    //   938: aload_3
    //   939: iconst_2
    //   940: aaload
    //   941: checkcast java/lang/String
    //   944: new java/lang/StringBuilder
    //   947: dup
    //   948: dup2_x1
    //   949: pop2
    //   950: invokespecial <init> : (Ljava/lang/String;)V
    //   953: ldc_w 1542802758
    //   956: goto -> 1056
    //   959: ldc_w 531993682
    //   962: goto -> 145
    //   965: iand
    //   966: goto -> 574
    //   969: sipush #247
    //   972: goto -> 1172
    //   975: ishr
    //   976: swap
    //   977: iconst_2
    //   978: goto -> 129
    //   981: isub
    //   982: goto -> 1192
    //   985: ldc_w 99663826
    //   988: goto -> 732
    //   991: i2c
    //   992: goto -> 209
    //   995: ldc_w 1510627321
    //   998: goto -> 170
    //   1001: ldc_w 356128581
    //   1004: goto -> 852
    //   1007: dup
    //   1008: goto -> 225
    //   1011: sipush #221
    //   1014: goto -> 317
    //   1017: nop
    //   1018: nop
    //   1019: nop
    //   1020: nop
    //   1021: nop
    //   1022: athrow
    //   1023: ixor
    //   1024: goto -> 1279
    //   1027: ishl
    //   1028: goto -> 755
    //   1031: ldc_w 99663826
    //   1034: goto -> 1248
    //   1037: bipush #56
    //   1039: goto -> 464
    //   1042: ldc_w 2049249754
    //   1045: goto -> 981
    //   1048: ixor
    //   1049: goto -> 790
    //   1052: iadd
    //   1053: goto -> 683
    //   1056: ldc_w -593283711
    //   1059: goto -> 65
    //   1062: dup
    //   1063: ldc_w 65520
    //   1066: goto -> 1274
    //   1069: ldc_w 63488
    //   1072: goto -> 1365
    //   1075: ishr
    //   1076: swap
    //   1077: bipush #11
    //   1079: goto -> 569
    //   1082: ishr
    //   1083: swap
    //   1084: iconst_2
    //   1085: goto -> 590
    //   1088: ldc_w 873524732
    //   1091: goto -> 1202
    //   1094: ldc_w 1495581509
    //   1097: goto -> 221
    //   1100: ior
    //   1101: goto -> 69
    //   1104: ior
    //   1105: goto -> 29
    //   1108: dup
    //   1109: ifnonnull -> 549
    //   1112: goto -> 325
    //   1115: dup
    //   1116: goto -> 182
    //   1119: lookupswitch default -> 329, 506038268 -> 106, 799433006 -> 59, 1063747191 -> 543, 1735619370 -> 634
    //   1160: if_icmpge -> 932
    //   1163: goto -> 1293
    //   1166: ldc_w 1030213730
    //   1169: goto -> 115
    //   1172: isub
    //   1173: goto -> 1376
    //   1176: ldc_w 1208626477
    //   1179: goto -> 256
    //   1182: ldc_w 698207221
    //   1185: goto -> 371
    //   1188: isub
    //   1189: goto -> 1031
    //   1192: ldc_w 558342781
    //   1195: goto -> 1238
    //   1198: ixor
    //   1199: goto -> 281
    //   1202: ixor
    //   1203: goto -> 19
    //   1206: goto -> 640
    //   1209: isub
    //   1210: goto -> 1182
    //   1213: aload_2
    //   1214: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1217: goto -> 516
    //   1220: dup
    //   1221: goto -> 921
    //   1224: iadd
    //   1225: goto -> 1088
    //   1228: iand
    //   1229: iconst_5
    //   1230: goto -> 1075
    //   1233: bipush #16
    //   1235: goto -> 691
    //   1238: iadd
    //   1239: goto -> 1166
    //   1242: bipush #88
    //   1244: iadd
    //   1245: goto -> 155
    //   1248: iadd
    //   1249: goto -> 346
    //   1252: sipush #186
    //   1255: goto -> 1361
    //   1258: dup2
    //   1259: goto -> 468
    //   1262: ldc_w -1101520753
    //   1265: goto -> 138
    //   1268: sipush #199
    //   1271: goto -> 764
    //   1274: iand
    //   1275: iconst_4
    //   1276: goto -> 235
    //   1279: dup
    //   1280: goto -> 1069
    //   1283: sipush #133
    //   1286: goto -> 836
    //   1289: ixor
    //   1290: goto -> 892
    //   1293: pop
    //   1294: goto -> 296
    //   1297: ldc_w 1913312
    //   1300: goto -> 1052
    //   1303: ldc_w 970533401
    //   1306: goto -> 423
    //   1309: iadd
    //   1310: goto -> 253
    //   1313: ldc_w 575011200
    //   1316: goto -> 794
    //   1319: sipush #240
    //   1322: ixor
    //   1323: goto -> 1062
    //   1326: iand
    //   1327: goto -> 710
    //   1330: dup2
    //   1331: invokevirtual charAt : (I)C
    //   1334: goto -> 687
    //   1337: ldc_w 1451585106
    //   1340: goto -> 287
    //   1343: swap
    //   1344: dup
    //   1345: invokevirtual length : ()I
    //   1348: swap
    //   1349: dup_x2
    //   1350: pop
    //   1351: goto -> 134
    //   1354: iand
    //   1355: goto -> 1343
    //   1358: goto -> 1213
    //   1361: iadd
    //   1362: goto -> 340
    //   1365: iand
    //   1366: goto -> 530
    //   1369: ldc_w 811600639
    //   1372: iand
    //   1373: goto -> 1309
    //   1376: i2c
    //   1377: goto -> 1220
    //   1380: ldc_w -413141794
    //   1383: goto -> 557
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\bi.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */