import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.ArrayList;
import java.util.function.Predicate;
import net.minecraft.class_1792;
import net.minecraft.class_490;

public class h {
  public static final MethodHandle[] uiuv = new MethodHandle[(-1195253104 >> 361559316 | 0x36) & 0x36];
  
  public static void vtj(int paramInt) {
    // Byte code:
    //   0: goto -> 77
    //   3: ldc 2070791425
    //   5: ldc 1833542682
    //   7: dup
    //   8: ishr
    //   9: ior
    //   10: ldc -1227131284
    //   12: ixor
    //   13: istore_1
    //   14: goto -> 83
    //   17: iload_0
    //   18: iflt -> 128
    //   21: iload_0
    //   22: bipush #8
    //   24: if_icmple -> 3
    //   27: goto -> 128
    //   30: return
    //   31: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   36: checkcast net/minecraft/class_310
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   49: iload_0
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   55: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   60: checkcast net/minecraft/class_310
    //   63: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   68: checkcast dev/krypton/mixin/ClientPlayerInteractionManagerAccessor
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   76: return
    //   77: ldc -1286138400
    //   79: istore_1
    //   80: goto -> 17
    //   83: iload_1
    //   84: ldc 1984435274
    //   86: iadd
    //   87: ldc 1971598432
    //   89: iadd
    //   90: ldc 967874818
    //   92: ixor
    //   93: ldc 311100827
    //   95: iadd
    //   96: ldc 1402342785
    //   98: iadd
    //   99: ldc 553034486
    //   101: iadd
    //   102: lookupswitch default -> 31, -1663663919 -> 30, 122297141 -> 31
    //   128: ldc -970664822
    //   130: dup
    //   131: ldc 1999083341
    //   133: iand
    //   134: iushr
    //   135: ldc 1073744643
    //   137: ior
    //   138: ldc 1296816915
    //   140: iand
    //   141: istore_1
    //   142: goto -> 83
  }
  
  public static boolean dfs(Predicate paramPredicate) {
    // Byte code:
    //   0: goto -> 70
    //   3: aload_1
    //   4: iload_2
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   10: iconst_1
    //   11: ireturn
    //   12: ldc -1707117101
    //   14: ldc 1757089979
    //   16: imul
    //   17: ldc -1485043453
    //   19: ixor
    //   20: istore #4
    //   22: goto -> 148
    //   25: iload_2
    //   26: bipush #9
    //   28: if_icmpge -> 52
    //   31: aload_1
    //   32: iload_2
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   38: astore_3
    //   39: aload_0
    //   40: aload_3
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   46: ifne -> 12
    //   49: goto -> 220
    //   52: ldc 1156530324
    //   54: dup
    //   55: ldc 2007648667
    //   57: iand
    //   58: ixor
    //   59: ldc -536126136
    //   61: ior
    //   62: ldc -532939317
    //   64: iand
    //   65: istore #4
    //   67: goto -> 101
    //   70: ldc 702754817
    //   72: istore #4
    //   74: goto -> 77
    //   77: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   82: checkcast net/minecraft/class_310
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   95: astore_1
    //   96: iconst_0
    //   97: istore_2
    //   98: goto -> 204
    //   101: iload #4
    //   103: ldc 2090592398
    //   105: isub
    //   106: ldc 113283891
    //   108: iadd
    //   109: ldc 1664301704
    //   111: isub
    //   112: ldc 1290974991
    //   114: iadd
    //   115: ldc 1496544621
    //   117: ixor
    //   118: ldc 242335121
    //   120: iadd
    //   121: lookupswitch default -> 196, 424586922 -> 196, 559139765 -> 25
    //   148: iload #4
    //   150: ldc 980246519
    //   152: iadd
    //   153: ldc 177762825
    //   155: ixor
    //   156: ldc 612306786
    //   158: iadd
    //   159: ldc 1833002168
    //   161: isub
    //   162: ldc 1467234066
    //   164: ixor
    //   165: ldc 760662971
    //   167: iadd
    //   168: lookupswitch default -> 198, -1897484127 -> 198, -1038909597 -> 3
    //   196: iconst_0
    //   197: ireturn
    //   198: iinc #2, 1
    //   201: goto -> 204
    //   204: ldc -1309751379
    //   206: ldc 1850279713
    //   208: imul
    //   209: ldc 1391281169
    //   211: ior
    //   212: ldc -672278881
    //   214: iand
    //   215: istore #4
    //   217: goto -> 101
    //   220: ldc 1095674637
    //   222: ldc 1634432
    //   224: iadd
    //   225: ldc 985195076
    //   227: ior
    //   228: ldc -1095172226
    //   230: iand
    //   231: istore #4
    //   233: goto -> 148
  }
  
  public static boolean qzk(Predicate paramPredicate) {
    // Byte code:
    //   0: goto -> 229
    //   3: iload_2
    //   4: bipush #9
    //   6: if_icmpge -> 152
    //   9: aload_1
    //   10: iload_2
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   16: astore_3
    //   17: aload_0
    //   18: aload_3
    //   19: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   29: ifne -> 66
    //   32: goto -> 35
    //   35: ldc -724559914
    //   37: ldc -1010357514
    //   39: isub
    //   40: ldc -1369234679
    //   42: ior
    //   43: ldc -1351912643
    //   45: iand
    //   46: istore #4
    //   48: goto -> 106
    //   51: aload_1
    //   52: iload_2
    //   53: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   58: iconst_1
    //   59: ireturn
    //   60: iinc #2, 1
    //   63: goto -> 216
    //   66: ldc 1975230544
    //   68: ldc -652168874
    //   70: iushr
    //   71: ldc -1599420383
    //   73: ior
    //   74: ldc -1091831131
    //   76: iand
    //   77: istore #4
    //   79: goto -> 106
    //   82: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   87: checkcast net/minecraft/class_310
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   100: astore_1
    //   101: iconst_0
    //   102: istore_2
    //   103: goto -> 216
    //   106: iload #4
    //   108: ldc 1857809021
    //   110: isub
    //   111: ldc 2020715075
    //   113: iadd
    //   114: ldc 1967447639
    //   116: isub
    //   117: ldc 1949830815
    //   119: ixor
    //   120: ldc 513605683
    //   122: iadd
    //   123: ldc 689015137
    //   125: iadd
    //   126: lookupswitch default -> 60, -1999491553 -> 51, 2140328859 -> 60
    //   152: ldc -1104069978
    //   154: ldc -582388501
    //   156: ishl
    //   157: ldc 579569933
    //   159: ior
    //   160: ldc 1723853135
    //   162: iand
    //   163: istore #4
    //   165: goto -> 170
    //   168: iconst_0
    //   169: ireturn
    //   170: iload #4
    //   172: ldc 1384882242
    //   174: ixor
    //   175: ldc 289340687
    //   177: isub
    //   178: ldc 1934071461
    //   180: ixor
    //   181: ldc 1102649248
    //   183: iadd
    //   184: ldc 1189798498
    //   186: ixor
    //   187: ldc 610664910
    //   189: isub
    //   190: lookupswitch default -> 3, 87772953 -> 168, 920153257 -> 3
    //   216: ldc 1202172381
    //   218: ldc -1338721646
    //   220: iushr
    //   221: ldc -1844416908
    //   223: ixor
    //   224: istore #4
    //   226: goto -> 170
    //   229: ldc -1263430410
    //   231: istore #4
    //   233: goto -> 82
  }
  
  public static boolean vzb(class_1792 paramclass_1792) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> test : (Lnet/minecraft/class_1792;)Ljava/util/function/Predicate;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   17: ireturn
  }
  
  public static int kv(class_1792 paramclass_1792) {
    // Byte code:
    //   0: goto -> 54
    //   3: iconst_0
    //   4: istore_3
    //   5: aload_2
    //   6: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   11: bipush #9
    //   13: imul
    //   14: istore #4
    //   16: iconst_0
    //   17: istore #5
    //   19: goto -> 124
    //   22: ldc_w 857854294
    //   25: ldc_w -1132827665
    //   28: dup
    //   29: isub
    //   30: ishl
    //   31: ldc_w -603184472
    //   34: ior
    //   35: ldc_w -53596422
    //   38: iand
    //   39: istore #6
    //   41: goto -> 62
    //   44: iload_3
    //   45: ireturn
    //   46: iinc #5, 1
    //   49: goto -> 124
    //   52: iconst_0
    //   53: ireturn
    //   54: ldc_w -1163782321
    //   57: istore #6
    //   59: goto -> 201
    //   62: iload #6
    //   64: ldc_w 737996744
    //   67: isub
    //   68: ldc_w 1432693100
    //   71: ixor
    //   72: ldc_w 903875463
    //   75: isub
    //   76: ldc_w 963543710
    //   79: iadd
    //   80: ldc_w 534229347
    //   83: isub
    //   84: ldc_w 323455227
    //   87: iadd
    //   88: lookupswitch default -> 144, 1207127598 -> 144, 1749960838 -> 46, 2087217421 -> 44
    //   124: ldc_w 1526995074
    //   127: ldc_w -1951327103
    //   130: iadd
    //   131: ldc_w 294306267
    //   134: ior
    //   135: ldc_w 965660123
    //   138: iand
    //   139: istore #6
    //   141: goto -> 62
    //   144: iload #5
    //   146: iload #4
    //   148: if_icmpge -> 22
    //   151: aload_1
    //   152: iload #5
    //   154: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   159: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   164: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   169: aload_0
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   175: ifeq -> 184
    //   178: iinc #3, 1
    //   181: goto -> 184
    //   184: ldc_w 1805009737
    //   187: ldc_w 301349573
    //   190: swap
    //   191: iushr
    //   192: ldc_w 1345272734
    //   195: ixor
    //   196: istore #6
    //   198: goto -> 62
    //   201: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   206: checkcast net/minecraft/class_310
    //   209: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   214: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   219: astore_1
    //   220: aload_1
    //   221: instanceof net/minecraft/class_1707
    //   224: ifeq -> 52
    //   227: aload_1
    //   228: checkcast net/minecraft/class_1707
    //   231: astore_2
    //   232: goto -> 3
  }
  
  public static ArrayList iv(class_1792 paramclass_1792, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 39
    //   3: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   8: checkcast java/util/ArrayList
    //   11: astore_2
    //   12: iload_1
    //   13: ifeq -> 34
    //   16: iconst_0
    //   17: goto -> 69
    //   20: ldc_w -1521101200
    //   23: dup
    //   24: isub
    //   25: ldc_w 874013840
    //   28: ixor
    //   29: istore #4
    //   31: goto -> 95
    //   34: bipush #9
    //   36: goto -> 69
    //   39: ldc_w 1165952531
    //   42: istore #4
    //   44: goto -> 3
    //   47: ldc_w -1942853243
    //   50: ldc_w -1025919862
    //   53: iushr
    //   54: ldc_w 424768008
    //   57: ior
    //   58: ldc_w 2110878584
    //   61: iand
    //   62: istore #4
    //   64: goto -> 95
    //   67: aload_2
    //   68: areturn
    //   69: istore_3
    //   70: goto -> 79
    //   73: iinc #3, 1
    //   76: goto -> 79
    //   79: ldc_w 1436795131
    //   82: ldc_w 1049767109
    //   85: ixor
    //   86: ldc_w 823891823
    //   89: ixor
    //   90: istore #4
    //   92: goto -> 95
    //   95: iload #4
    //   97: ldc_w 1284778692
    //   100: isub
    //   101: ldc_w 1951083894
    //   104: isub
    //   105: ldc_w 153676430
    //   108: ixor
    //   109: ldc_w 496478638
    //   112: isub
    //   113: ldc_w 528111207
    //   116: isub
    //   117: ldc_w 1595320363
    //   120: iadd
    //   121: lookupswitch default -> 67, -1676243218 -> 67, -1301778001 -> 156, 1935645542 -> 73
    //   156: iload_3
    //   157: bipush #36
    //   159: if_icmpge -> 20
    //   162: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   167: checkcast net/minecraft/class_310
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   175: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   180: iload_3
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   191: aload_0
    //   192: if_acmpne -> 47
    //   195: aload_2
    //   196: iload_3
    //   197: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   207: pop
    //   208: goto -> 47
  }
  
  public static void lcg(class_1792 paramclass_1792, class_490 paramclass_490, int paramInt) {
    // Byte code:
    //   0: goto -> 30
    //   3: iconst_1
    //   4: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   9: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   14: checkcast net/minecraft/class_310
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   27: goto -> 51
    //   30: goto -> 52
    //   33: aload_3
    //   34: iconst_0
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   40: checkcast java/lang/Integer
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   48: goto -> 3
    //   51: return
    //   52: aload_0
    //   53: iconst_1
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/util/ArrayList;
    //   59: astore_3
    //   60: aload_3
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   66: ifne -> 51
    //   69: aload_3
    //   70: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   75: iload_2
    //   76: if_icmple -> 51
    //   79: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   84: checkcast net/minecraft/class_310
    //   87: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   92: aload_1
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   98: checkcast net/minecraft/class_1723
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   106: aload_3
    //   107: iconst_0
    //   108: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   113: checkcast java/lang/Integer
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   121: bipush #9
    //   123: if_icmpge -> 33
    //   126: aload_3
    //   127: iconst_0
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   133: checkcast java/lang/Integer
    //   136: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   141: bipush #36
    //   143: iadd
    //   144: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1090
    //   3: ishr
    //   4: swap
    //   5: bipush #14
    //   7: goto -> 748
    //   10: iconst_1
    //   11: ior
    //   12: goto -> 169
    //   15: isub
    //   16: goto -> 1103
    //   19: bipush #6
    //   21: goto -> 788
    //   24: ldc_w 1090601275
    //   27: goto -> 186
    //   30: ldc_w 65472
    //   33: goto -> 842
    //   36: iadd
    //   37: goto -> 997
    //   40: ishl
    //   41: ior
    //   42: goto -> 1030
    //   45: dup
    //   46: goto -> 1360
    //   49: pop2
    //   50: invokevirtual toString : ()Ljava/lang/String;
    //   53: iconst_0
    //   54: ldc h
    //   56: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   59: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   62: astore #7
    //   64: iload #4
    //   66: goto -> 640
    //   69: iadd
    //   70: goto -> 1003
    //   73: ldc_w 910391513
    //   76: goto -> 910
    //   79: ishr
    //   80: swap
    //   81: iconst_3
    //   82: goto -> 262
    //   85: astore_0
    //   86: new java/lang/invoke/MutableCallSite
    //   89: dup
    //   90: aload_0
    //   91: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   94: areturn
    //   95: ldc_w 64512
    //   98: iand
    //   99: goto -> 1109
    //   102: dup
    //   103: ifnonnull -> 1238
    //   106: goto -> 1261
    //   109: dup
    //   110: ldc_w 63488
    //   113: goto -> 155
    //   116: iadd
    //   117: goto -> 300
    //   120: ldc_w 280480320
    //   123: goto -> 733
    //   126: ishr
    //   127: swap
    //   128: iconst_5
    //   129: goto -> 737
    //   132: ixor
    //   133: goto -> 918
    //   136: ixor
    //   137: goto -> 180
    //   140: aload_0
    //   141: aload #7
    //   143: aload #5
    //   145: aload #6
    //   147: ldc h
    //   149: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   152: goto -> 1238
    //   155: iand
    //   156: bipush #11
    //   158: goto -> 1344
    //   161: ishl
    //   162: goto -> 1431
    //   165: isub
    //   166: goto -> 670
    //   169: ldc_w 67372033
    //   172: iand
    //   173: goto -> 676
    //   176: ixor
    //   177: goto -> 73
    //   180: ldc_w 1574793473
    //   183: goto -> 482
    //   186: iand
    //   187: goto -> 1414
    //   190: aload_0
    //   191: aload #7
    //   193: aload #6
    //   195: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   198: goto -> 1238
    //   201: ior
    //   202: goto -> 24
    //   205: isub
    //   206: goto -> 1228
    //   209: goto -> 1199
    //   212: ior
    //   213: goto -> 398
    //   216: ldc_w 345934622
    //   219: goto -> 722
    //   222: ixor
    //   223: goto -> 1052
    //   226: ldc_w 60376872
    //   229: goto -> 15
    //   232: ldc_w 343979770
    //   235: goto -> 816
    //   238: dup2
    //   239: invokevirtual charAt : (I)C
    //   242: goto -> 621
    //   245: ishr
    //   246: swap
    //   247: bipush #7
    //   249: goto -> 295
    //   252: isub
    //   253: goto -> 664
    //   256: ldc_w 1018380899
    //   259: goto -> 1296
    //   262: ishl
    //   263: ior
    //   264: goto -> 392
    //   267: iadd
    //   268: goto -> 462
    //   271: ldc_w 1327042762
    //   274: goto -> 252
    //   277: ixor
    //   278: goto -> 989
    //   281: iand
    //   282: goto -> 1410
    //   285: ishl
    //   286: ior
    //   287: goto -> 850
    //   290: iconst_0
    //   291: iand
    //   292: goto -> 1265
    //   295: ishl
    //   296: ior
    //   297: goto -> 1275
    //   300: ldc_w 1965262447
    //   303: goto -> 1292
    //   306: ldc_w 57344
    //   309: goto -> 1224
    //   312: iand
    //   313: bipush #9
    //   315: goto -> 245
    //   318: bipush #54
    //   320: goto -> 36
    //   323: isub
    //   324: goto -> 1387
    //   327: i2c
    //   328: goto -> 632
    //   331: ldc_w 343979770
    //   334: goto -> 205
    //   337: ior
    //   338: goto -> 327
    //   341: iand
    //   342: bipush #11
    //   344: goto -> 126
    //   347: bipush #57
    //   349: goto -> 458
    //   352: iand
    //   353: bipush #13
    //   355: goto -> 79
    //   358: swap
    //   359: aastore
    //   360: goto -> 1192
    //   363: ishl
    //   364: ior
    //   365: goto -> 781
    //   368: ldc_w -2071751595
    //   371: ixor
    //   372: goto -> 846
    //   375: iand
    //   376: bipush #16
    //   378: goto -> 546
    //   381: isub
    //   382: goto -> 1418
    //   385: ishr
    //   386: swap
    //   387: bipush #16
    //   389: goto -> 40
    //   392: bipush #50
    //   394: isub
    //   395: goto -> 625
    //   398: iconst_0
    //   399: goto -> 599
    //   402: pop
    //   403: goto -> 899
    //   406: pop2
    //   407: invokevirtual toString : ()Ljava/lang/String;
    //   410: ldc h
    //   412: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   415: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   418: astore #6
    //   420: aload_3
    //   421: iconst_3
    //   422: aaload
    //   423: checkcast java/lang/String
    //   426: new java/lang/StringBuilder
    //   429: dup
    //   430: dup2_x1
    //   431: pop2
    //   432: invokespecial <init> : (Ljava/lang/String;)V
    //   435: ldc_w 502743154
    //   438: goto -> 1329
    //   441: ldc_w 1750716572
    //   444: goto -> 1333
    //   447: dup2_x2
    //   448: pop2
    //   449: dup2_x2
    //   450: dup2_x1
    //   451: pop2
    //   452: invokevirtual setCharAt : (IC)V
    //   455: goto -> 773
    //   458: isub
    //   459: goto -> 795
    //   462: ldc_w 1145228909
    //   465: goto -> 1014
    //   468: swap
    //   469: bipush #6
    //   471: ishl
    //   472: ior
    //   473: goto -> 1185
    //   476: ldc_w 1946111454
    //   479: goto -> 580
    //   482: isub
    //   483: goto -> 216
    //   486: ishr
    //   487: swap
    //   488: bipush #11
    //   490: goto -> 1397
    //   493: isub
    //   494: goto -> 767
    //   497: dup
    //   498: ldc_w 32768
    //   501: goto -> 1323
    //   504: bipush #13
    //   506: goto -> 1304
    //   509: dup2
    //   510: goto -> 810
    //   513: new java/lang/UnsupportedOperationException
    //   516: dup
    //   517: ldc_w 'Unsupported handle type!'
    //   520: invokespecial <init> : (Ljava/lang/String;)V
    //   523: athrow
    //   524: ishl
    //   525: ior
    //   526: goto -> 742
    //   529: ldc_w 141312
    //   532: goto -> 906
    //   535: swap
    //   536: dup
    //   537: invokevirtual length : ()I
    //   540: swap
    //   541: dup_x2
    //   542: pop
    //   543: goto -> 777
    //   546: ishr
    //   547: swap
    //   548: iconst_0
    //   549: goto -> 285
    //   552: ishr
    //   553: swap
    //   554: bipush #15
    //   556: goto -> 1115
    //   559: pop
    //   560: goto -> 238
    //   563: ldc_w 345934622
    //   566: goto -> 993
    //   569: ior
    //   570: goto -> 318
    //   573: dup
    //   574: ldc_w 57344
    //   577: goto -> 352
    //   580: ixor
    //   581: goto -> 694
    //   584: ishl
    //   585: ior
    //   586: goto -> 109
    //   589: isub
    //   590: goto -> 1271
    //   593: ldc_w 744084499
    //   596: goto -> 212
    //   599: ior
    //   600: goto -> 529
    //   603: goto -> 535
    //   606: dup
    //   607: ldc_w 65535
    //   610: goto -> 801
    //   613: ixor
    //   614: goto -> 331
    //   617: iconst_3
    //   618: goto -> 277
    //   621: dup
    //   622: goto -> 290
    //   625: sipush #217
    //   628: iadd
    //   629: goto -> 1179
    //   632: dup
    //   633: goto -> 1079
    //   636: iconst_1
    //   637: goto -> 1393
    //   640: ldc_w 561636848
    //   643: goto -> 267
    //   646: ldc_w 1018380899
    //   649: goto -> 69
    //   652: bipush #38
    //   654: ixor
    //   655: goto -> 1220
    //   658: swap
    //   659: iconst_0
    //   660: ishl
    //   661: goto -> 1300
    //   664: ldc_w 2144863326
    //   667: goto -> 132
    //   670: ldc_w 184004778
    //   673: goto -> 613
    //   676: iadd
    //   677: goto -> 1378
    //   680: iushr
    //   681: goto -> 636
    //   684: ldc_w 128066038
    //   687: goto -> 726
    //   690: ishl
    //   691: goto -> 569
    //   694: ldc_w 2087584963
    //   697: goto -> 165
    //   700: ldc_w -1900436597
    //   703: goto -> 1024
    //   706: ldc_w 1548361688
    //   709: goto -> 136
    //   712: ldc_w 1574793473
    //   715: goto -> 1062
    //   718: iand
    //   719: goto -> 1199
    //   722: isub
    //   723: goto -> 358
    //   726: ldc_w 598690398
    //   729: imul
    //   730: goto -> 368
    //   733: isub
    //   734: goto -> 226
    //   737: ishl
    //   738: ior
    //   739: goto -> 1175
    //   742: bipush #107
    //   744: ixor
    //   745: goto -> 1310
    //   748: ishl
    //   749: ior
    //   750: goto -> 497
    //   753: aload_3
    //   754: iconst_4
    //   755: aaload
    //   756: checkcast java/lang/Integer
    //   759: invokevirtual intValue : ()I
    //   762: istore #10
    //   764: goto -> 1402
    //   767: ldc_w 679205757
    //   770: goto -> 222
    //   773: pop
    //   774: goto -> 441
    //   777: dup2
    //   778: goto -> 983
    //   781: dup
    //   782: ldc_w 65504
    //   785: goto -> 1009
    //   788: ishr
    //   789: swap
    //   790: bipush #10
    //   792: goto -> 690
    //   795: sipush #219
    //   798: goto -> 589
    //   801: iand
    //   802: iconst_0
    //   803: goto -> 385
    //   806: iconst_0
    //   807: goto -> 1037
    //   810: if_icmpge -> 857
    //   813: goto -> 402
    //   816: isub
    //   817: goto -> 120
    //   820: iand
    //   821: iconst_2
    //   822: goto -> 3
    //   825: dup
    //   826: dup2_x2
    //   827: pop2
    //   828: dup2_x2
    //   829: dup2_x1
    //   830: pop2
    //   831: invokevirtual setCharAt : (IC)V
    //   834: goto -> 1119
    //   837: dup
    //   838: iconst_0
    //   839: goto -> 375
    //   842: iand
    //   843: goto -> 19
    //   846: iadd
    //   847: goto -> 209
    //   850: sipush #142
    //   853: ixor
    //   854: goto -> 1093
    //   857: pop2
    //   858: invokevirtual toString : ()Ljava/lang/String;
    //   861: astore #5
    //   863: aload_3
    //   864: iconst_2
    //   865: aaload
    //   866: checkcast java/lang/String
    //   869: new java/lang/StringBuilder
    //   872: dup
    //   873: dup2_x1
    //   874: pop2
    //   875: invokespecial <init> : (Ljava/lang/String;)V
    //   878: ldc_w -2015669825
    //   881: goto -> 1340
    //   884: swap
    //   885: dup
    //   886: invokevirtual length : ()I
    //   889: swap
    //   890: dup_x2
    //   891: pop
    //   892: goto -> 509
    //   895: dup
    //   896: goto -> 95
    //   899: dup2
    //   900: invokevirtual charAt : (I)C
    //   903: goto -> 895
    //   906: iand
    //   907: goto -> 884
    //   910: isub
    //   911: goto -> 271
    //   914: ixor
    //   915: goto -> 1018
    //   918: lookupswitch default -> 513, 387733342 -> 1248, 666258789 -> 140, 1104443865 -> 190, 1275025873 -> 1248, 1774385220 -> 1066
    //   968: aaload
    //   969: goto -> 102
    //   972: imul
    //   973: goto -> 806
    //   976: dup2
    //   977: invokevirtual charAt : (I)C
    //   980: goto -> 1317
    //   983: if_icmpge -> 406
    //   986: goto -> 559
    //   989: dup
    //   990: goto -> 306
    //   993: isub
    //   994: goto -> 968
    //   997: sipush #161
    //   1000: goto -> 381
    //   1003: ldc_w 1946111454
    //   1006: goto -> 914
    //   1009: iand
    //   1010: iconst_5
    //   1011: goto -> 486
    //   1014: iadd
    //   1015: goto -> 1381
    //   1018: ldc_w 2087584963
    //   1021: goto -> 1058
    //   1024: ldc_w 1338311942
    //   1027: goto -> 1048
    //   1030: dup
    //   1031: ldc_w 63488
    //   1034: goto -> 341
    //   1037: ior
    //   1038: goto -> 1366
    //   1041: dup
    //   1042: ldc_w 65024
    //   1045: goto -> 312
    //   1048: isub
    //   1049: goto -> 1288
    //   1052: ldc_w 1329705685
    //   1055: goto -> 176
    //   1058: isub
    //   1059: goto -> 1214
    //   1062: isub
    //   1063: goto -> 563
    //   1066: aload_0
    //   1067: aload #7
    //   1069: aload #5
    //   1071: aload #6
    //   1073: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1076: goto -> 1238
    //   1079: dup2_x2
    //   1080: pop2
    //   1081: dup2_x2
    //   1082: dup2_x1
    //   1083: pop2
    //   1084: invokevirtual setCharAt : (IC)V
    //   1087: goto -> 1161
    //   1090: goto -> 753
    //   1093: bipush #56
    //   1095: isub
    //   1096: goto -> 606
    //   1099: dup2
    //   1100: goto -> 1165
    //   1103: ldc_w 1548361688
    //   1106: goto -> 1234
    //   1109: bipush #10
    //   1111: ishr
    //   1112: goto -> 468
    //   1115: ishl
    //   1116: goto -> 337
    //   1119: pop
    //   1120: goto -> 684
    //   1123: aload_3
    //   1124: iconst_0
    //   1125: aaload
    //   1126: checkcast java/lang/Integer
    //   1129: invokevirtual intValue : ()I
    //   1132: istore #4
    //   1134: aload_3
    //   1135: iconst_1
    //   1136: aaload
    //   1137: checkcast java/lang/String
    //   1140: new java/lang/StringBuilder
    //   1143: dup
    //   1144: dup2_x1
    //   1145: pop2
    //   1146: invokespecial <init> : (Ljava/lang/String;)V
    //   1149: ldc_w -642464927
    //   1152: goto -> 593
    //   1155: ishr
    //   1156: swap
    //   1157: iconst_1
    //   1158: goto -> 524
    //   1161: pop
    //   1162: goto -> 700
    //   1165: if_icmpge -> 49
    //   1168: goto -> 1171
    //   1171: pop
    //   1172: goto -> 976
    //   1175: i2c
    //   1176: goto -> 1427
    //   1179: bipush #49
    //   1181: ixor
    //   1182: goto -> 652
    //   1185: dup
    //   1186: ldc_w 65532
    //   1189: goto -> 820
    //   1192: aload_2
    //   1193: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1196: goto -> 85
    //   1199: swap
    //   1200: dup
    //   1201: invokevirtual length : ()I
    //   1204: swap
    //   1205: dup_x2
    //   1206: pop
    //   1207: goto -> 1099
    //   1210: ixor
    //   1211: goto -> 232
    //   1214: ldc_w 184004778
    //   1217: goto -> 1210
    //   1220: i2c
    //   1221: goto -> 825
    //   1224: iand
    //   1225: goto -> 504
    //   1228: ldc_w 280480320
    //   1231: goto -> 323
    //   1234: ixor
    //   1235: goto -> 712
    //   1238: dup
    //   1239: getstatic h.uiuv : [Ljava/lang/invoke/MethodHandle;
    //   1242: swap
    //   1243: iload #10
    //   1245: goto -> 256
    //   1248: aload_0
    //   1249: aload #7
    //   1251: aload #5
    //   1253: aload #6
    //   1255: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1258: goto -> 1238
    //   1261: pop
    //   1262: goto -> 1123
    //   1265: bipush #16
    //   1267: ishr
    //   1268: goto -> 658
    //   1271: dup
    //   1272: goto -> 30
    //   1275: dup
    //   1276: ldc_w 49152
    //   1279: goto -> 1282
    //   1282: iand
    //   1283: bipush #14
    //   1285: goto -> 1372
    //   1288: iconst_0
    //   1289: goto -> 201
    //   1292: isub
    //   1293: goto -> 1354
    //   1296: iadd
    //   1297: goto -> 476
    //   1300: ior
    //   1301: goto -> 617
    //   1304: ishr
    //   1305: swap
    //   1306: iconst_3
    //   1307: goto -> 161
    //   1310: sipush #171
    //   1313: ixor
    //   1314: goto -> 837
    //   1317: bipush #114
    //   1319: ixor
    //   1320: goto -> 1041
    //   1323: iand
    //   1324: bipush #15
    //   1326: goto -> 1155
    //   1329: dup
    //   1330: goto -> 972
    //   1333: ldc_w -123505837
    //   1336: ior
    //   1337: goto -> 10
    //   1340: dup
    //   1341: goto -> 680
    //   1344: ishr
    //   1345: swap
    //   1346: iconst_5
    //   1347: goto -> 363
    //   1350: isub
    //   1351: goto -> 706
    //   1354: ldc_w 115412984
    //   1357: goto -> 493
    //   1360: ldc_w 65534
    //   1363: goto -> 281
    //   1366: ldc_w 558548249
    //   1369: goto -> 718
    //   1372: ishr
    //   1373: swap
    //   1374: iconst_2
    //   1375: goto -> 584
    //   1378: goto -> 884
    //   1381: ldc_w 1803943846
    //   1384: goto -> 116
    //   1387: ldc_w 60376872
    //   1390: goto -> 1350
    //   1393: ixor
    //   1394: goto -> 535
    //   1397: ishl
    //   1398: ior
    //   1399: goto -> 573
    //   1402: getstatic h.uiuv : [Ljava/lang/invoke/MethodHandle;
    //   1405: iload #10
    //   1407: goto -> 646
    //   1410: iconst_1
    //   1411: goto -> 552
    //   1414: iadd
    //   1415: goto -> 603
    //   1418: bipush #60
    //   1420: goto -> 1423
    //   1423: ixor
    //   1424: goto -> 45
    //   1427: dup
    //   1428: goto -> 447
    //   1431: ior
    //   1432: goto -> 347
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 180
    //   3: ldc_w 284335554
    //   6: goto -> 848
    //   9: ishr
    //   10: swap
    //   11: iconst_4
    //   12: goto -> 1270
    //   15: ldc_w 65024
    //   18: goto -> 1289
    //   21: ixor
    //   22: goto -> 48
    //   25: ldc_w 701268608
    //   28: goto -> 1330
    //   31: dup2
    //   32: invokevirtual charAt : (I)C
    //   35: goto -> 1050
    //   38: ior
    //   39: goto -> 1095
    //   42: ldc_w 1612545669
    //   45: goto -> 617
    //   48: ldc_w 1323958447
    //   51: goto -> 82
    //   54: isub
    //   55: goto -> 1403
    //   58: bipush #67
    //   60: isub
    //   61: goto -> 1023
    //   64: nop
    //   65: nop
    //   66: nop
    //   67: nop
    //   68: nop
    //   69: athrow
    //   70: ldc_w 453038500
    //   73: goto -> 1388
    //   76: ldc_w 1303205667
    //   79: goto -> 1043
    //   82: ixor
    //   83: goto -> 76
    //   86: iadd
    //   87: goto -> 938
    //   90: pop
    //   91: goto -> 31
    //   94: dup
    //   95: ldc_w 65535
    //   98: iand
    //   99: iconst_0
    //   100: ishr
    //   101: swap
    //   102: bipush #16
    //   104: ishl
    //   105: ior
    //   106: goto -> 732
    //   109: ldc_w 747393341
    //   112: goto -> 21
    //   115: ishl
    //   116: goto -> 752
    //   119: dup
    //   120: ldc_w 65535
    //   123: iand
    //   124: iconst_0
    //   125: ishr
    //   126: swap
    //   127: bipush #16
    //   129: ishl
    //   130: ior
    //   131: goto -> 1091
    //   134: ior
    //   135: goto -> 25
    //   138: lookupswitch default -> 400, 1036508586 -> 1382, 1062191790 -> 263, 1187028247 -> 985, 1483109794 -> 183
    //   180: goto -> 760
    //   183: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   186: goto -> 269
    //   189: iadd
    //   190: goto -> 3
    //   193: dup
    //   194: goto -> 499
    //   197: ixor
    //   198: goto -> 380
    //   201: bipush #6
    //   203: goto -> 966
    //   206: ixor
    //   207: goto -> 349
    //   210: pop2
    //   211: invokevirtual toString : ()Ljava/lang/String;
    //   214: ldc h
    //   216: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   219: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   222: invokevirtual returnType : ()Ljava/lang/Class;
    //   225: astore #7
    //   227: aload_0
    //   228: aload #6
    //   230: aload #5
    //   232: aload #7
    //   234: iload #4
    //   236: goto -> 1071
    //   239: dup2_x2
    //   240: pop2
    //   241: dup2_x2
    //   242: dup2_x1
    //   243: pop2
    //   244: invokevirtual setCharAt : (IC)V
    //   247: goto -> 609
    //   250: ldc_w 1892900196
    //   253: goto -> 643
    //   256: ldc_w 65024
    //   259: iand
    //   260: goto -> 505
    //   263: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   266: goto -> 269
    //   269: iload #11
    //   271: ifeq -> 1150
    //   274: goto -> 1147
    //   277: dup
    //   278: goto -> 15
    //   281: ixor
    //   282: goto -> 339
    //   285: iand
    //   286: goto -> 791
    //   289: swap
    //   290: aastore
    //   291: goto -> 1180
    //   294: ishl
    //   295: goto -> 840
    //   298: aaload
    //   299: goto -> 654
    //   302: sipush #173
    //   305: goto -> 1127
    //   308: swap
    //   309: dup
    //   310: invokevirtual length : ()I
    //   313: swap
    //   314: dup_x2
    //   315: pop
    //   316: goto -> 373
    //   319: dup
    //   320: ldc_w 32768
    //   323: iand
    //   324: bipush #15
    //   326: ishr
    //   327: swap
    //   328: iconst_1
    //   329: ishl
    //   330: ior
    //   331: goto -> 1274
    //   334: bipush #108
    //   336: goto -> 1350
    //   339: iconst_4
    //   340: goto -> 698
    //   343: ldc_w 1169175851
    //   346: goto -> 1099
    //   349: dup
    //   350: goto -> 1009
    //   353: ior
    //   354: goto -> 334
    //   357: iadd
    //   358: goto -> 924
    //   361: dup2
    //   362: goto -> 1368
    //   365: iconst_0
    //   366: goto -> 613
    //   369: iadd
    //   370: goto -> 834
    //   373: dup2
    //   374: if_icmpge -> 210
    //   377: goto -> 1015
    //   380: ldc_w 451972741
    //   383: goto -> 1247
    //   386: ldc_w 8396800
    //   389: goto -> 1237
    //   392: iconst_0
    //   393: goto -> 134
    //   396: iadd
    //   397: goto -> 1334
    //   400: new java/lang/UnsupportedOperationException
    //   403: dup
    //   404: ldc_w 'Unsupported handle type!'
    //   407: invokespecial <init> : (Ljava/lang/String;)V
    //   410: athrow
    //   411: isub
    //   412: goto -> 1314
    //   415: ldc_w 61440
    //   418: goto -> 495
    //   421: dup
    //   422: ldc_w 63488
    //   425: iand
    //   426: bipush #11
    //   428: ishr
    //   429: swap
    //   430: iconst_5
    //   431: ishl
    //   432: ior
    //   433: goto -> 119
    //   436: aload_3
    //   437: iconst_0
    //   438: aaload
    //   439: checkcast java/lang/Integer
    //   442: invokevirtual intValue : ()I
    //   445: istore #4
    //   447: aload_3
    //   448: iconst_1
    //   449: aaload
    //   450: checkcast java/lang/String
    //   453: new java/lang/StringBuilder
    //   456: dup
    //   457: dup2_x1
    //   458: pop2
    //   459: invokespecial <init> : (Ljava/lang/String;)V
    //   462: ldc_w 1262398250
    //   465: goto -> 1241
    //   468: ldc_w -2109190469
    //   471: goto -> 1057
    //   474: ior
    //   475: goto -> 956
    //   478: iconst_1
    //   479: ior
    //   480: goto -> 1259
    //   483: ldc_w 2117352416
    //   486: goto -> 625
    //   489: ldc_w -1761326151
    //   492: goto -> 1176
    //   495: iand
    //   496: goto -> 1038
    //   499: ldc_w 65472
    //   502: goto -> 1378
    //   505: bipush #9
    //   507: ishr
    //   508: goto -> 817
    //   511: i2c
    //   512: goto -> 1123
    //   515: ldc_w 65532
    //   518: goto -> 285
    //   521: dup2
    //   522: goto -> 914
    //   525: ixor
    //   526: goto -> 193
    //   529: ldc_w 61440
    //   532: iand
    //   533: goto -> 1191
    //   536: ishr
    //   537: swap
    //   538: bipush #15
    //   540: goto -> 1087
    //   543: ixor
    //   544: goto -> 1164
    //   547: ldc_w 430055027
    //   550: goto -> 543
    //   553: goto -> 308
    //   556: ixor
    //   557: goto -> 943
    //   560: pop2
    //   561: invokevirtual toString : ()Ljava/lang/String;
    //   564: iconst_0
    //   565: ldc h
    //   567: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   570: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   573: astore #6
    //   575: aload_3
    //   576: iconst_3
    //   577: aaload
    //   578: checkcast java/lang/String
    //   581: new java/lang/StringBuilder
    //   584: dup
    //   585: dup2_x1
    //   586: pop2
    //   587: invokespecial <init> : (Ljava/lang/String;)V
    //   590: ldc_w -916661130
    //   593: goto -> 489
    //   596: ldc_w 1482620968
    //   599: goto -> 189
    //   602: ldc_w 1044292247
    //   605: ixor
    //   606: goto -> 706
    //   609: pop
    //   610: goto -> 468
    //   613: ior
    //   614: goto -> 386
    //   617: iadd
    //   618: goto -> 343
    //   621: ior
    //   622: goto -> 1251
    //   625: isub
    //   626: goto -> 547
    //   629: sipush #196
    //   632: goto -> 868
    //   635: ishl
    //   636: goto -> 929
    //   639: pop
    //   640: goto -> 1077
    //   643: ixor
    //   644: goto -> 1141
    //   647: dup2
    //   648: invokevirtual charAt : (I)C
    //   651: goto -> 795
    //   654: dup
    //   655: ifnonnull -> 269
    //   658: goto -> 1137
    //   661: pop2
    //   662: invokevirtual toString : ()Ljava/lang/String;
    //   665: astore #5
    //   667: aload_3
    //   668: iconst_2
    //   669: aaload
    //   670: checkcast java/lang/String
    //   673: new java/lang/StringBuilder
    //   676: dup
    //   677: dup2_x1
    //   678: pop2
    //   679: invokespecial <init> : (Ljava/lang/String;)V
    //   682: ldc_w 1860646235
    //   685: goto -> 995
    //   688: ixor
    //   689: goto -> 933
    //   692: ldc_w 453038500
    //   695: goto -> 844
    //   698: isub
    //   699: goto -> 980
    //   702: iadd
    //   703: goto -> 1003
    //   706: swap
    //   707: dup
    //   708: invokevirtual length : ()I
    //   711: swap
    //   712: dup_x2
    //   713: pop
    //   714: goto -> 361
    //   717: bipush #13
    //   719: goto -> 881
    //   722: dup
    //   723: goto -> 415
    //   726: ldc_w 1482620968
    //   729: goto -> 1083
    //   732: dup
    //   733: ldc_w 65472
    //   736: iand
    //   737: bipush #6
    //   739: ishr
    //   740: swap
    //   741: bipush #10
    //   743: ishl
    //   744: ior
    //   745: goto -> 897
    //   748: isub
    //   749: goto -> 298
    //   752: ior
    //   753: goto -> 302
    //   756: dup
    //   757: goto -> 1202
    //   760: iconst_0
    //   761: istore #11
    //   763: aload_3
    //   764: iconst_4
    //   765: aaload
    //   766: checkcast java/lang/Integer
    //   769: invokevirtual intValue : ()I
    //   772: istore #10
    //   774: goto -> 809
    //   777: ldc_w 289966034
    //   780: goto -> 1320
    //   783: iadd
    //   784: goto -> 977
    //   787: ixor
    //   788: goto -> 629
    //   791: iconst_2
    //   792: goto -> 1116
    //   795: dup
    //   796: goto -> 256
    //   799: astore_0
    //   800: new java/lang/invoke/MutableCallSite
    //   803: dup
    //   804: aload_0
    //   805: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   808: areturn
    //   809: getstatic h.uiuv : [Ljava/lang/invoke/MethodHandle;
    //   812: iload #10
    //   814: goto -> 596
    //   817: swap
    //   818: bipush #7
    //   820: ishl
    //   821: goto -> 353
    //   824: ldc_w 1303205667
    //   827: goto -> 748
    //   830: ixor
    //   831: goto -> 824
    //   834: ldc_w 1387963763
    //   837: goto -> 1346
    //   840: ior
    //   841: goto -> 1063
    //   844: ixor
    //   845: goto -> 1170
    //   848: iadd
    //   849: goto -> 42
    //   852: iand
    //   853: goto -> 1310
    //   856: ldc_w 284335554
    //   859: goto -> 396
    //   862: ldc_w 57344
    //   865: goto -> 973
    //   868: ixor
    //   869: goto -> 1232
    //   872: goto -> 436
    //   875: ldc_w 320641195
    //   878: goto -> 903
    //   881: ishr
    //   882: swap
    //   883: iconst_3
    //   884: goto -> 635
    //   887: iadd
    //   888: goto -> 109
    //   891: ldc_w 1323958447
    //   894: goto -> 830
    //   897: bipush #57
    //   899: iadd
    //   900: goto -> 421
    //   903: ldc_w 896227915
    //   906: ixor
    //   907: goto -> 478
    //   910: isub
    //   911: goto -> 777
    //   914: if_icmpge -> 661
    //   917: goto -> 1266
    //   920: ixor
    //   921: goto -> 891
    //   924: bipush #70
    //   926: goto -> 688
    //   929: ior
    //   930: goto -> 1197
    //   933: bipush #58
    //   935: goto -> 281
    //   938: bipush #64
    //   940: goto -> 411
    //   943: iadd
    //   944: goto -> 1047
    //   947: bipush #9
    //   949: goto -> 1213
    //   952: dup
    //   953: goto -> 1409
    //   956: ldc_w -1822658562
    //   959: goto -> 1067
    //   962: ior
    //   963: goto -> 1304
    //   966: ishr
    //   967: swap
    //   968: bipush #10
    //   970: goto -> 115
    //   973: iand
    //   974: goto -> 717
    //   977: goto -> 1293
    //   980: bipush #52
    //   982: goto -> 525
    //   985: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   988: goto -> 269
    //   991: iadd
    //   992: goto -> 1131
    //   995: ldc_w 1356437452
    //   998: swap
    //   999: ixor
    //   1000: goto -> 602
    //   1003: ldc_w 247985612
    //   1006: goto -> 54
    //   1009: ldc_w 65534
    //   1012: goto -> 852
    //   1015: pop
    //   1016: goto -> 1103
    //   1019: iadd
    //   1020: goto -> 1324
    //   1023: dup
    //   1024: ldc_w 65535
    //   1027: iand
    //   1028: iconst_0
    //   1029: ishr
    //   1030: swap
    //   1031: bipush #16
    //   1033: ishl
    //   1034: ior
    //   1035: goto -> 94
    //   1038: bipush #12
    //   1040: goto -> 9
    //   1043: isub
    //   1044: goto -> 289
    //   1047: goto -> 706
    //   1050: sipush #172
    //   1053: isub
    //   1054: goto -> 722
    //   1057: ldc_w -1856215729
    //   1060: goto -> 474
    //   1063: i2c
    //   1064: goto -> 1220
    //   1067: ixor
    //   1068: goto -> 783
    //   1071: ldc_w 617379164
    //   1074: goto -> 1019
    //   1077: ldc_w -895946225
    //   1080: goto -> 952
    //   1083: iadd
    //   1084: goto -> 856
    //   1087: ishl
    //   1088: goto -> 621
    //   1091: i2c
    //   1092: goto -> 756
    //   1095: dup
    //   1096: goto -> 862
    //   1099: iadd
    //   1100: goto -> 692
    //   1103: dup2
    //   1104: invokevirtual charAt : (I)C
    //   1107: goto -> 1374
    //   1110: ldc_w 747393341
    //   1113: goto -> 920
    //   1116: ishr
    //   1117: swap
    //   1118: bipush #14
    //   1120: goto -> 294
    //   1123: dup
    //   1124: goto -> 239
    //   1127: iadd
    //   1128: goto -> 511
    //   1131: ldc_w 1169175851
    //   1134: goto -> 1187
    //   1137: pop
    //   1138: goto -> 872
    //   1141: ldc_w 451972741
    //   1144: goto -> 887
    //   1147: goto -> 1180
    //   1150: dup
    //   1151: getstatic h.uiuv : [Ljava/lang/invoke/MethodHandle;
    //   1154: swap
    //   1155: iload #10
    //   1157: goto -> 726
    //   1160: ishl
    //   1161: goto -> 962
    //   1164: ldc_w 394998268
    //   1167: goto -> 1364
    //   1170: ldc_w 1892900196
    //   1173: goto -> 197
    //   1176: ior
    //   1177: goto -> 365
    //   1180: aload_2
    //   1181: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1184: goto -> 799
    //   1187: iadd
    //   1188: goto -> 70
    //   1191: bipush #12
    //   1193: ishr
    //   1194: goto -> 1396
    //   1197: bipush #75
    //   1199: goto -> 787
    //   1202: dup2_x2
    //   1203: pop2
    //   1204: dup2_x2
    //   1205: dup2_x1
    //   1206: pop2
    //   1207: invokevirtual setCharAt : (IC)V
    //   1210: goto -> 1392
    //   1213: ishr
    //   1214: swap
    //   1215: bipush #7
    //   1217: goto -> 1160
    //   1220: dup
    //   1221: dup2_x2
    //   1222: pop2
    //   1223: dup2_x2
    //   1224: dup2_x1
    //   1225: pop2
    //   1226: invokevirtual setCharAt : (IC)V
    //   1229: goto -> 639
    //   1232: bipush #41
    //   1234: goto -> 86
    //   1237: iand
    //   1238: goto -> 308
    //   1241: ldc_w 1998272186
    //   1244: goto -> 1360
    //   1247: iadd
    //   1248: goto -> 1110
    //   1251: dup
    //   1252: goto -> 515
    //   1255: iadd
    //   1256: goto -> 553
    //   1259: ldc_w 428347397
    //   1262: iand
    //   1263: goto -> 1255
    //   1266: pop
    //   1267: goto -> 647
    //   1270: ishl
    //   1271: goto -> 38
    //   1274: dup
    //   1275: ldc_w 65535
    //   1278: iand
    //   1279: iconst_0
    //   1280: ishr
    //   1281: swap
    //   1282: bipush #16
    //   1284: ishl
    //   1285: ior
    //   1286: goto -> 58
    //   1289: iand
    //   1290: goto -> 947
    //   1293: swap
    //   1294: dup
    //   1295: invokevirtual length : ()I
    //   1298: swap
    //   1299: dup_x2
    //   1300: pop
    //   1301: goto -> 521
    //   1304: sipush #231
    //   1307: goto -> 357
    //   1310: iconst_1
    //   1311: goto -> 536
    //   1314: sipush #253
    //   1317: goto -> 206
    //   1320: iadd
    //   1321: goto -> 483
    //   1324: ldc_w 1485718778
    //   1327: goto -> 369
    //   1330: iand
    //   1331: goto -> 1293
    //   1334: ldc_w 1612545669
    //   1337: goto -> 991
    //   1340: ldc_w 2030534657
    //   1343: goto -> 556
    //   1346: isub
    //   1347: goto -> 1354
    //   1350: isub
    //   1351: goto -> 277
    //   1354: ldc_w 681214675
    //   1357: goto -> 702
    //   1360: isub
    //   1361: goto -> 392
    //   1364: ixor
    //   1365: goto -> 138
    //   1368: if_icmpge -> 560
    //   1371: goto -> 90
    //   1374: dup
    //   1375: goto -> 529
    //   1378: iand
    //   1379: goto -> 201
    //   1382: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1385: goto -> 269
    //   1388: ixor
    //   1389: goto -> 250
    //   1392: pop
    //   1393: goto -> 875
    //   1396: swap
    //   1397: iconst_4
    //   1398: ishl
    //   1399: ior
    //   1400: goto -> 319
    //   1403: ldc_w 863591089
    //   1406: goto -> 910
    //   1409: ishl
    //   1410: goto -> 1340
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\h.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */