import dev.krypton.native.Loader;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import net.minecraft.class_1923;
import net.minecraft.class_2680;
import net.minecraft.class_2818;

public class ss extends usf {
  public static int vx;
  
  public static int uza;
  
  public static int njd;
  
  public static int lnk;
  
  public static int mwd;
  
  public Set sbs;
  
  public Set sa;
  
  public Set vzi;
  
  public Queue fht;
  
  public static final MethodHandle[] wcm = new MethodHandle[1889932119 * (0x81CFB1E9 ^ 0x81CFB1E9) ^ 0x134];
  
  public ss() {
    // Byte code:
    //   0: goto -> 90
    //   3: swap
    //   4: ldc 956509392
    //   6: ldc 880512936
    //   8: iand
    //   9: ldc 805506189
    //   11: ixor
    //   12: dup2
    //   13: if_icmpge -> 259
    //   16: pop
    //   17: dup2
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   23: sipush #220
    //   26: iadd
    //   27: dup
    //   28: ldc 64512
    //   30: iand
    //   31: bipush #10
    //   33: ishr
    //   34: swap
    //   35: bipush #6
    //   37: ishl
    //   38: ior
    //   39: dup
    //   40: ldc 65534
    //   42: iand
    //   43: iconst_1
    //   44: ishr
    //   45: swap
    //   46: bipush #15
    //   48: ishl
    //   49: ior
    //   50: dup
    //   51: ldc 65504
    //   53: iand
    //   54: iconst_5
    //   55: ishr
    //   56: swap
    //   57: bipush #11
    //   59: ishl
    //   60: ior
    //   61: sipush #128
    //   64: ixor
    //   65: i2c
    //   66: dup
    //   67: dup2_x2
    //   68: pop2
    //   69: dup2_x2
    //   70: dup2_x1
    //   71: pop2
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   77: pop
    //   78: ldc -2054289195
    //   80: dup
    //   81: iadd
    //   82: ldc 186388907
    //   84: ixor
    //   85: iadd
    //   86: swap
    //   87: goto -> 3
    //   90: goto -> 93
    //   93: aload_0
    //   94: ldc 948362713
    //   96: dup
    //   97: iushr
    //   98: iconst_0
    //   99: ior
    //   100: ldc 736775968
    //   102: iand
    //   103: ldc '￴\\tￄ￧\\f'
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   110: checkcast java/lang/StringBuilder
    //   113: goto -> 3
    //   116: swap
    //   117: ldc -2931198
    //   119: dup
    //   120: ixor
    //   121: bipush #29
    //   123: ixor
    //   124: dup2
    //   125: if_icmpge -> 204
    //   128: pop
    //   129: dup2
    //   130: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   135: dup
    //   136: ldc 65472
    //   138: iand
    //   139: bipush #6
    //   141: ishr
    //   142: swap
    //   143: bipush #10
    //   145: ishl
    //   146: ior
    //   147: sipush #181
    //   150: ixor
    //   151: sipush #241
    //   154: isub
    //   155: dup
    //   156: ldc 49152
    //   158: iand
    //   159: bipush #14
    //   161: ishr
    //   162: swap
    //   163: iconst_2
    //   164: ishl
    //   165: ior
    //   166: dup
    //   167: ldc 57344
    //   169: iand
    //   170: bipush #13
    //   172: ishr
    //   173: swap
    //   174: iconst_3
    //   175: ishl
    //   176: ior
    //   177: i2c
    //   178: dup
    //   179: dup2_x2
    //   180: pop2
    //   181: dup2_x2
    //   182: dup2_x1
    //   183: pop2
    //   184: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   189: pop
    //   190: ldc 362930455
    //   192: ldc 1721965487
    //   194: iushr
    //   195: sipush #11074
    //   198: ixor
    //   199: iadd
    //   200: swap
    //   201: goto -> 116
    //   204: pop2
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   210: iconst_m1
    //   211: <illegal opcode> JNT : ()Lyb;
    //   216: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   219: aload_0
    //   220: <illegal opcode> JNT : ()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
    //   225: putfield sbs : Ljava/util/Set;
    //   228: aload_0
    //   229: <illegal opcode> JNT : ()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
    //   234: putfield sa : Ljava/util/Set;
    //   237: aload_0
    //   238: <illegal opcode> JNT : ()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
    //   243: putfield vzi : Ljava/util/Set;
    //   246: aload_0
    //   247: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   252: checkcast java/util/concurrent/ConcurrentLinkedQueue
    //   255: putfield fht : Ljava/util/Queue;
    //   258: return
    //   259: pop2
    //   260: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   265: ldc -1223450941
    //   267: ldc 1647969041
    //   269: ldc 1704332809
    //   271: ior
    //   272: imul
    //   273: iconst_0
    //   274: ior
    //   275: ldc -1375596352
    //   277: iand
    //   278: ldc 'ᆌၒၜ၈ၦᇀ၆ၐၪၜၖၦᇀၮၐ၊ၤ၊ᇀၠၘ၂ၲ၊ၤᇀၒၦᇜ'
    //   280: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   285: checkcast java/lang/StringBuilder
    //   288: goto -> 116
  }
  
  public native void mg();
  
  public void q() {
    // Byte code:
    //   0: goto -> 54
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   25: aload_0
    //   26: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   31: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   36: aload_0
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Queue;
    //   42: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   47: aload_0
    //   48: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   53: return
    //   54: goto -> 3
  }
  
  @bd
  public void aw(ih paramih) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   12: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   17: aload_0
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   28: aload_0
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   34: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   39: aload_0
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Queue;
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   50: return
  }
  
  @bd
  public void gfr(rz paramrz) {
    // Byte code:
    //   0: goto -> 53
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Queue;
    //   9: iconst_3
    //   10: newarray long
    //   12: dup
    //   13: iconst_0
    //   14: aload_1
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   20: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   25: i2l
    //   26: lastore
    //   27: dup
    //   28: iconst_1
    //   29: aload_1
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2672;
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   40: i2l
    //   41: lastore
    //   42: dup
    //   43: iconst_2
    //   44: lconst_0
    //   45: lastore
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   51: pop
    //   52: return
    //   53: goto -> 3
  }
  
  @bd
  public void gd(mk parammk) {
    // Byte code:
    //   0: goto -> 447
    //   3: iload #9
    //   5: ldc_w 769162549
    //   8: iadd
    //   9: ldc_w 967739193
    //   12: iadd
    //   13: ldc_w 1464596993
    //   16: iadd
    //   17: ldc_w 284751691
    //   20: iadd
    //   21: ldc_w 1973140216
    //   24: ixor
    //   25: ldc_w 2127734812
    //   28: isub
    //   29: lookupswitch default -> 352, -2085568989 -> 352, -1272724995 -> 86
    //   56: ldc_w 577005631
    //   59: ldc_w 676191489
    //   62: ixor
    //   63: ldc_w -1385868749
    //   66: ixor
    //   67: istore #9
    //   69: goto -> 3
    //   72: ldc_w 1535513914
    //   75: dup
    //   76: iadd
    //   77: ldc_w 1039570183
    //   80: ixor
    //   81: istore #9
    //   83: goto -> 279
    //   86: aload_0
    //   87: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   92: aload_0
    //   93: <illegal opcode> test : (Lss;)Ljava/util/function/Predicate;
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   103: pop
    //   104: aload_0
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   110: aload_0
    //   111: <illegal opcode> test : (Lss;)Ljava/util/function/Predicate;
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   121: pop
    //   122: aload_0
    //   123: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   128: aload_0
    //   129: <illegal opcode> test : (Lss;)Ljava/util/function/Predicate;
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   139: pop
    //   140: return
    //   141: aload_0
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   147: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   152: ifnull -> 508
    //   155: aload_0
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   166: ifnonnull -> 199
    //   169: goto -> 508
    //   172: ldc_w -928365646
    //   175: ldc_w -2065773850
    //   178: ior
    //   179: ldc_w 831721176
    //   182: ixor
    //   183: istore #9
    //   185: goto -> 279
    //   188: aload_0
    //   189: aload #8
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   196: goto -> 56
    //   199: ldc_w 1769214903
    //   202: dup
    //   203: ishl
    //   204: ldc_w 4441669
    //   207: ior
    //   208: ldc_w 207611759
    //   211: iand
    //   212: istore #9
    //   214: goto -> 455
    //   217: iload #7
    //   219: bipush #20
    //   221: if_icmpge -> 56
    //   224: aload_0
    //   225: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Queue;
    //   230: iconst_3
    //   231: newarray long
    //   233: dup
    //   234: iconst_0
    //   235: iload #5
    //   237: i2l
    //   238: lastore
    //   239: dup
    //   240: iconst_1
    //   241: iload #6
    //   243: i2l
    //   244: lastore
    //   245: dup
    //   246: iconst_2
    //   247: iload #7
    //   249: iconst_1
    //   250: iadd
    //   251: i2l
    //   252: lastore
    //   253: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   258: pop
    //   259: goto -> 56
    //   262: iconst_0
    //   263: istore_2
    //   264: aload_0
    //   265: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Queue;
    //   270: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   275: istore_3
    //   276: goto -> 56
    //   279: iload #9
    //   281: ldc_w 1383745100
    //   284: iadd
    //   285: ldc_w 638161880
    //   288: ixor
    //   289: ldc_w 878062532
    //   292: isub
    //   293: ldc_w 1121076126
    //   296: isub
    //   297: ldc_w 1442140564
    //   300: iadd
    //   301: ldc_w 1579821005
    //   304: isub
    //   305: lookupswitch default -> 217, -360426745 -> 217, 2082427084 -> 188
    //   332: ldc_w -774644824
    //   335: ldc_w -1600598822
    //   338: imul
    //   339: ldc_w 1401016871
    //   342: ior
    //   343: ldc_w 2007358439
    //   346: iand
    //   347: istore #9
    //   349: goto -> 3
    //   352: iload_2
    //   353: iinc #2, 1
    //   356: iload_3
    //   357: if_icmpge -> 332
    //   360: aload_0
    //   361: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Queue;
    //   366: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   371: checkcast [J
    //   374: dup
    //   375: astore #4
    //   377: ifnull -> 332
    //   380: aload #4
    //   382: iconst_0
    //   383: laload
    //   384: l2i
    //   385: istore #5
    //   387: aload #4
    //   389: iconst_1
    //   390: laload
    //   391: l2i
    //   392: istore #6
    //   394: aload #4
    //   396: iconst_2
    //   397: laload
    //   398: l2i
    //   399: istore #7
    //   401: aload_0
    //   402: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   407: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   412: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_631;
    //   417: iload #5
    //   419: iload #6
    //   421: <illegal opcode> JNT : (Ljava/lang/Object;II)Lnet/minecraft/class_2818;
    //   426: astore #8
    //   428: aload #8
    //   430: ifnull -> 172
    //   433: aload #8
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   440: ifeq -> 72
    //   443: goto -> 172
    //   446: return
    //   447: ldc_w 1351931821
    //   450: istore #9
    //   452: goto -> 141
    //   455: iload #9
    //   457: ldc_w 1704883155
    //   460: isub
    //   461: ldc_w 984960
    //   464: isub
    //   465: ldc_w 832154363
    //   468: ixor
    //   469: ldc_w 1566047234
    //   472: isub
    //   473: ldc_w 1445929916
    //   476: iadd
    //   477: ldc_w 659175258
    //   480: iadd
    //   481: lookupswitch default -> 262, -1288618211 -> 262, 292636320 -> 446
    //   508: ldc_w -380829604
    //   511: ldc_w 774063600
    //   514: ior
    //   515: ldc_w 109217922
    //   518: ior
    //   519: ldc_w 646174923
    //   522: iand
    //   523: istore #9
    //   525: goto -> 455
  }
  
  public void tgu(class_2818 paramclass_2818) {
    // Byte code:
    //   0: goto -> 832
    //   3: iload #6
    //   5: ifne -> 615
    //   8: return
    //   9: iload #7
    //   11: ifne -> 1172
    //   14: ldc_w 1178894134
    //   17: ldc_w -451901716
    //   20: imul
    //   21: iconst_0
    //   22: ior
    //   23: ldc_w 405042181
    //   26: iand
    //   27: ldc_w '䃄냄蓄铄죄胃ೄꃄ퓄룄계胃ᣄ꓄룄郄铄죄'
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   35: checkcast java/lang/StringBuilder
    //   38: goto -> 631
    //   41: ldc_w -1570088460
    //   44: ldc_w 659782866
    //   47: ior
    //   48: ldc_w -839232991
    //   51: ixor
    //   52: istore #12
    //   54: goto -> 212
    //   57: aload_1
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   63: astore_2
    //   64: aload_0
    //   65: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   70: aload_2
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   76: ifeq -> 532
    //   79: return
    //   80: ldc_w -1174211207
    //   83: ldc_w -831696056
    //   86: imul
    //   87: ldc_w 2126619298
    //   90: ixor
    //   91: istore #12
    //   93: goto -> 161
    //   96: ldc_w -257921397
    //   99: ldc_w 46611459
    //   102: isub
    //   103: ldc_w -289808641
    //   106: ixor
    //   107: istore #12
    //   109: goto -> 480
    //   112: pop2
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   118: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   123: iload #11
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   130: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   140: goto -> 1172
    //   143: ldc_w -37537278
    //   146: dup
    //   147: isub
    //   148: ldc_w -787703959
    //   151: ior
    //   152: ldc_w -739336339
    //   155: iand
    //   156: istore #12
    //   158: goto -> 770
    //   161: iload #12
    //   163: ldc_w 388887991
    //   166: iadd
    //   167: ldc_w 968362634
    //   170: ixor
    //   171: ldc_w 1344464662
    //   174: ixor
    //   175: ldc_w 1463475643
    //   178: iadd
    //   179: ldc_w 190246506
    //   182: isub
    //   183: ldc_w 809843966
    //   186: iadd
    //   187: lookupswitch default -> 1240, -2131862196 -> 1240, 1003143514 -> 877
    //   212: iload #12
    //   214: ldc_w 1981254065
    //   217: iadd
    //   218: ldc_w 709582353
    //   221: isub
    //   222: ldc_w 231733372
    //   225: isub
    //   226: ldc_w 551192556
    //   229: ixor
    //   230: ldc_w 939438001
    //   233: iadd
    //   234: ldc_w 1142026753
    //   237: iadd
    //   238: lookupswitch default -> 755, -1606254241 -> 1399, -553263003 -> 755, -542108158 -> 1310, 79201993 -> 1060
    //   280: ldc_w -943596642
    //   283: dup
    //   284: ishr
    //   285: ldc_w 1573635218
    //   288: ixor
    //   289: istore #12
    //   291: goto -> 480
    //   294: ldc_w -240683524
    //   297: ldc_w 1669884333
    //   300: dup2
    //   301: ishr
    //   302: ior
    //   303: ior
    //   304: ldc_w -2046295466
    //   307: ior
    //   308: ldc_w -1910990986
    //   311: iand
    //   312: istore #12
    //   314: goto -> 1009
    //   317: aload #8
    //   319: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   324: ifeq -> 719
    //   327: aload #8
    //   329: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   334: checkcast net/minecraft/class_1923
    //   337: astore #9
    //   339: aload #9
    //   341: aload_2
    //   342: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   347: ifeq -> 80
    //   350: goto -> 294
    //   353: ldc_w 1538347823
    //   356: ldc_w 10682281
    //   359: iadd
    //   360: ldc_w -480653256
    //   363: ixor
    //   364: istore #12
    //   366: goto -> 161
    //   369: pop2
    //   370: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   375: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   380: iload #10
    //   382: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   387: ldc_w 906448718
    //   390: dup
    //   391: swap
    //   392: ishl
    //   393: iconst_0
    //   394: ior
    //   395: ldc_w 539507978
    //   398: iand
    //   399: ldc_w 'ည၀ၠည'
    //   402: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   407: checkcast java/lang/StringBuilder
    //   410: goto -> 1071
    //   413: ldc_w 1148709231
    //   416: ldc_w -859172749
    //   419: ishr
    //   420: ldc_w -957405931
    //   423: ior
    //   424: ldc_w -151013571
    //   427: iand
    //   428: istore #12
    //   430: goto -> 212
    //   433: aload #7
    //   435: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   440: ifeq -> 1294
    //   443: aload #7
    //   445: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   450: checkcast java/lang/Integer
    //   453: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   458: istore #8
    //   460: aload_0
    //   461: aload_1
    //   462: iload #8
    //   464: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)I
    //   469: bipush #100
    //   471: if_icmplt -> 858
    //   474: iconst_1
    //   475: istore #6
    //   477: goto -> 1294
    //   480: iload #12
    //   482: ldc_w 1518852601
    //   485: isub
    //   486: ldc_w 2012574930
    //   489: iadd
    //   490: ldc_w 87319059
    //   493: ixor
    //   494: ldc_w 391488689
    //   497: iadd
    //   498: ldc_w 816220942
    //   501: iadd
    //   502: ldc_w 2062760075
    //   505: ixor
    //   506: lookupswitch default -> 112, 386149769 -> 369, 2019744927 -> 112
    //   532: aload_0
    //   533: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   538: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   543: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   548: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   553: istore_3
    //   554: aload_0
    //   555: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   560: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   565: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   570: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   575: istore #4
    //   577: aload_2
    //   578: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   583: iload_3
    //   584: isub
    //   585: <illegal opcode> JNT : (I)I
    //   590: aload_2
    //   591: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   596: iload #4
    //   598: isub
    //   599: <illegal opcode> JNT : (I)I
    //   604: <illegal opcode> JNT : (II)I
    //   609: bipush #9
    //   611: if_icmpgt -> 976
    //   614: return
    //   615: ldc_w 1494240019
    //   618: dup
    //   619: dup_x1
    //   620: iand
    //   621: ior
    //   622: ldc_w 1389353922
    //   625: ixor
    //   626: istore #12
    //   628: goto -> 770
    //   631: swap
    //   632: ldc_w -2027280563
    //   635: ldc_w -858126331
    //   638: iushr
    //   639: ldc_w 70865193
    //   642: ixor
    //   643: dup2
    //   644: if_icmpge -> 1332
    //   647: pop
    //   648: dup2
    //   649: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   654: bipush #99
    //   656: iadd
    //   657: sipush #241
    //   660: isub
    //   661: bipush #53
    //   663: isub
    //   664: dup
    //   665: ldc_w 63488
    //   668: iand
    //   669: bipush #11
    //   671: ishr
    //   672: swap
    //   673: iconst_5
    //   674: ishl
    //   675: ior
    //   676: dup
    //   677: ldc_w 32768
    //   680: iand
    //   681: bipush #15
    //   683: ishr
    //   684: swap
    //   685: iconst_1
    //   686: ishl
    //   687: ior
    //   688: i2c
    //   689: dup
    //   690: dup2_x2
    //   691: pop2
    //   692: dup2_x2
    //   693: dup2_x1
    //   694: pop2
    //   695: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   700: pop
    //   701: ldc_w 1805399103
    //   704: ldc_w -1976481214
    //   707: imul
    //   708: iconst_1
    //   709: ior
    //   710: ldc_w 605098049
    //   713: iand
    //   714: iadd
    //   715: swap
    //   716: goto -> 631
    //   719: ldc_w -1762489486
    //   722: ldc_w -1024582946
    //   725: ldc_w -1820428509
    //   728: ior
    //   729: imul
    //   730: ldc_w 881109182
    //   733: ixor
    //   734: istore #12
    //   736: goto -> 1009
    //   739: aload_0
    //   740: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   745: aload_2
    //   746: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   751: pop
    //   752: goto -> 1331
    //   755: iconst_0
    //   756: istore #6
    //   758: aload #5
    //   760: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   765: astore #7
    //   767: goto -> 143
    //   770: iload #12
    //   772: ldc_w 1785456156
    //   775: iadd
    //   776: ldc_w 127690890
    //   779: iadd
    //   780: ldc_w 1437101275
    //   783: isub
    //   784: ldc_w 1235444615
    //   787: ixor
    //   788: ldc_w 462516978
    //   791: isub
    //   792: ldc_w 157955236
    //   795: isub
    //   796: lookupswitch default -> 433, -688348771 -> 3, 1017145733 -> 739, 2144563997 -> 433
    //   832: ldc_w 1035782640
    //   835: istore #12
    //   837: goto -> 57
    //   840: ldc_w -2010837353
    //   843: dup
    //   844: iushr
    //   845: ldc_w 70485563
    //   848: ior
    //   849: ldc_w -2043164933
    //   852: iand
    //   853: istore #12
    //   855: goto -> 212
    //   858: goto -> 143
    //   861: ldc_w -1660278146
    //   864: ldc_w 75867755
    //   867: iushr
    //   868: ldc_w -1268133209
    //   871: ixor
    //   872: istore #12
    //   874: goto -> 1188
    //   877: goto -> 294
    //   880: swap
    //   881: ldc_w 1848919385
    //   884: ldc_w -1929708082
    //   887: imul
    //   888: ldc_w -1149058403
    //   891: ixor
    //   892: dup2
    //   893: if_icmpge -> 96
    //   896: pop
    //   897: dup2
    //   898: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   903: dup
    //   904: ldc_w 65520
    //   907: iand
    //   908: iconst_4
    //   909: ishr
    //   910: swap
    //   911: bipush #12
    //   913: ishl
    //   914: ior
    //   915: dup
    //   916: ldc 65504
    //   918: iand
    //   919: iconst_5
    //   920: ishr
    //   921: swap
    //   922: bipush #11
    //   924: ishl
    //   925: ior
    //   926: dup
    //   927: ldc_w 32768
    //   930: iand
    //   931: bipush #15
    //   933: ishr
    //   934: swap
    //   935: iconst_1
    //   936: ishl
    //   937: ior
    //   938: sipush #191
    //   941: ixor
    //   942: bipush #40
    //   944: ixor
    //   945: i2c
    //   946: dup
    //   947: dup2_x2
    //   948: pop2
    //   949: dup2_x2
    //   950: dup2_x1
    //   951: pop2
    //   952: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   957: pop
    //   958: ldc_w 202389275
    //   961: ldc_w 1261305104
    //   964: isub
    //   965: iconst_1
    //   966: ior
    //   967: ldc_w 521782273
    //   970: iand
    //   971: iadd
    //   972: swap
    //   973: goto -> 861
    //   976: aload_0
    //   977: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   982: aload_2
    //   983: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   988: pop
    //   989: aload_0
    //   990: aload_1
    //   991: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   996: astore #5
    //   998: aload #5
    //   1000: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1005: ifeq -> 413
    //   1008: return
    //   1009: iload #12
    //   1011: ldc_w 1224750794
    //   1014: isub
    //   1015: ldc_w 1858289894
    //   1018: isub
    //   1019: ldc_w 1114340897
    //   1022: isub
    //   1023: ldc_w 1733200746
    //   1026: ixor
    //   1027: ldc_w 91913333
    //   1030: ixor
    //   1031: ldc_w 1144609123
    //   1034: isub
    //   1035: lookupswitch default -> 9, -1381761705 -> 317, 1858713565 -> 9
    //   1060: aload_0
    //   1061: aload_2
    //   1062: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1067: ifeq -> 840
    //   1070: return
    //   1071: ldc_w 1233013023
    //   1074: dup
    //   1075: ior
    //   1076: ldc_w -2115996499
    //   1079: ixor
    //   1080: istore #12
    //   1082: goto -> 1188
    //   1085: swap
    //   1086: ldc_w -232803116
    //   1089: ldc_w 591195574
    //   1092: imul
    //   1093: iconst_4
    //   1094: ior
    //   1095: ldc_w 621021446
    //   1098: iand
    //   1099: dup2
    //   1100: if_icmpge -> 280
    //   1103: pop
    //   1104: dup2
    //   1105: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1110: bipush #34
    //   1112: ixor
    //   1113: dup
    //   1114: ldc_w 61440
    //   1117: iand
    //   1118: bipush #12
    //   1120: ishr
    //   1121: swap
    //   1122: iconst_4
    //   1123: ishl
    //   1124: ior
    //   1125: bipush #127
    //   1127: iadd
    //   1128: dup
    //   1129: ldc_w 65520
    //   1132: iand
    //   1133: iconst_4
    //   1134: ishr
    //   1135: swap
    //   1136: bipush #12
    //   1138: ishl
    //   1139: ior
    //   1140: bipush #16
    //   1142: isub
    //   1143: i2c
    //   1144: dup
    //   1145: dup2_x2
    //   1146: pop2
    //   1147: dup2_x2
    //   1148: dup2_x1
    //   1149: pop2
    //   1150: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1155: pop
    //   1156: ldc_w -1344356992
    //   1159: ldc_w 1844406864
    //   1162: ishr
    //   1163: sipush #-20513
    //   1166: ixor
    //   1167: iadd
    //   1168: swap
    //   1169: goto -> 1071
    //   1172: ldc_w 1093718920
    //   1175: ldc_w -623997351
    //   1178: ishl
    //   1179: ldc_w 357154968
    //   1182: ixor
    //   1183: istore #12
    //   1185: goto -> 212
    //   1188: iload #12
    //   1190: ldc_w 865099040
    //   1193: isub
    //   1194: ldc_w 859293825
    //   1197: iadd
    //   1198: ldc_w 319265298
    //   1201: ixor
    //   1202: ldc_w 616944845
    //   1205: isub
    //   1206: ldc_w 1236719101
    //   1209: iadd
    //   1210: ldc_w 1919766931
    //   1213: iadd
    //   1214: lookupswitch default -> 880, 1048877076 -> 880, 1923122628 -> 1085
    //   1240: aload #9
    //   1242: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1247: aload_2
    //   1248: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1253: isub
    //   1254: <illegal opcode> JNT : (I)I
    //   1259: aload #9
    //   1261: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1266: aload_2
    //   1267: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1272: isub
    //   1273: <illegal opcode> JNT : (I)I
    //   1278: <illegal opcode> JNT : (II)I
    //   1283: iload #6
    //   1285: if_icmpgt -> 353
    //   1288: iconst_1
    //   1289: istore #7
    //   1291: goto -> 719
    //   1294: ldc_w 1950624950
    //   1297: ldc_w -1810721060
    //   1300: ishr
    //   1301: ldc_w -1778956050
    //   1304: ixor
    //   1305: istore #12
    //   1307: goto -> 770
    //   1310: aload_0
    //   1311: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   1316: aload_2
    //   1317: <illegal opcode> test : (Lnet/minecraft/class_1923;)Ljava/util/function/Predicate;
    //   1322: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1327: pop
    //   1328: goto -> 1331
    //   1331: return
    //   1332: pop2
    //   1333: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1338: aload_2
    //   1339: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1344: bipush #16
    //   1346: imul
    //   1347: bipush #8
    //   1349: iadd
    //   1350: aload_2
    //   1351: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1356: bipush #16
    //   1358: imul
    //   1359: bipush #8
    //   1361: iadd
    //   1362: istore #11
    //   1364: istore #10
    //   1366: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1371: checkcast java/lang/StringBuilder
    //   1374: ldc_w 345461117
    //   1377: ldc_w -1816488217
    //   1380: ixor
    //   1381: ldc_w -2027042918
    //   1384: ixor
    //   1385: ldc_w '케관뜀'
    //   1388: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1393: checkcast java/lang/StringBuilder
    //   1396: goto -> 861
    //   1399: aload_0
    //   1400: aload_1
    //   1401: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1406: ifeq -> 41
    //   1409: aload_0
    //   1410: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   1415: aload_2
    //   1416: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1421: ifeq -> 1172
    //   1424: bipush #18
    //   1426: istore #6
    //   1428: iconst_0
    //   1429: istore #7
    //   1431: aload_0
    //   1432: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   1437: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   1442: astore #8
    //   1444: goto -> 294
  }
  
  public boolean uts(class_1923 paramclass_1923) {
    // Byte code:
    //   0: goto -> 347
    //   3: iload #6
    //   5: ldc_w 988072143
    //   8: ixor
    //   9: ldc_w 1387253654
    //   12: isub
    //   13: ldc_w 1801122200
    //   16: ixor
    //   17: ldc_w 1446387357
    //   20: isub
    //   21: ldc_w 1248935859
    //   24: iadd
    //   25: ldc_w 1343398205
    //   28: iadd
    //   29: lookupswitch default -> 146, 623271312 -> 146, 998396822 -> 248
    //   56: iconst_m1
    //   57: istore_2
    //   58: goto -> 160
    //   61: aload_0
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   72: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_631;
    //   77: aload #4
    //   79: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   84: aload #4
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;II)Lnet/minecraft/class_2818;
    //   96: astore #5
    //   98: aload #5
    //   100: ifnull -> 232
    //   103: aload #5
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   110: ifeq -> 258
    //   113: goto -> 232
    //   116: ldc_w 766919206
    //   119: dup
    //   120: iand
    //   121: ldc_w -1494334391
    //   124: ixor
    //   125: istore #6
    //   127: goto -> 178
    //   130: ldc_w -1358454872
    //   133: ldc_w 68049166
    //   136: iand
    //   137: ldc_w -523179012
    //   140: ixor
    //   141: istore #6
    //   143: goto -> 3
    //   146: iconst_0
    //   147: ireturn
    //   148: iinc #3, 1
    //   151: goto -> 325
    //   154: iinc #2, 1
    //   157: goto -> 160
    //   160: ldc_w -526688853
    //   163: dup
    //   164: ior
    //   165: ldc_w 1432531092
    //   168: ior
    //   169: ldc_w -704972098
    //   172: iand
    //   173: istore #6
    //   175: goto -> 3
    //   178: iload #6
    //   180: ldc_w 341213057
    //   183: iadd
    //   184: ldc_w 795985172
    //   187: isub
    //   188: ldc_w 1957464351
    //   191: isub
    //   192: ldc_w 1641751522
    //   195: isub
    //   196: ldc_w 284567611
    //   199: isub
    //   200: ldc_w 627078796
    //   203: isub
    //   204: lookupswitch default -> 154, 1192406137 -> 276, 1667134740 -> 154
    //   232: ldc_w 1570219578
    //   235: ldc_w 1411480883
    //   238: iand
    //   239: ldc_w 1906823056
    //   242: ixor
    //   243: istore #6
    //   245: goto -> 368
    //   248: iload_2
    //   249: iconst_1
    //   250: if_icmpgt -> 130
    //   253: iconst_m1
    //   254: istore_3
    //   255: goto -> 325
    //   258: ldc_w 2078372341
    //   261: dup
    //   262: ldc_w 1817345090
    //   265: ishl
    //   266: ishl
    //   267: ldc_w 887191097
    //   270: ixor
    //   271: istore #6
    //   273: goto -> 368
    //   276: iload_3
    //   277: iconst_1
    //   278: if_icmpgt -> 116
    //   281: aload_1
    //   282: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   287: iload_2
    //   288: iadd
    //   289: aload_1
    //   290: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   295: iload_3
    //   296: iadd
    //   297: <illegal opcode> JNT : (II)Ljava/lang/Object;
    //   302: checkcast net/minecraft/class_1923
    //   305: astore #4
    //   307: aload_0
    //   308: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   313: aload #4
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   320: ifeq -> 61
    //   323: iconst_1
    //   324: ireturn
    //   325: ldc_w -814409401
    //   328: ldc_w 1645882795
    //   331: dup
    //   332: isub
    //   333: ior
    //   334: ldc_w 722220500
    //   337: ior
    //   338: ldc_w 1871642612
    //   341: iand
    //   342: istore #6
    //   344: goto -> 178
    //   347: ldc_w 2091375138
    //   350: istore #6
    //   352: goto -> 56
    //   355: aload_0
    //   356: aload #5
    //   358: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   363: ifeq -> 232
    //   366: iconst_1
    //   367: ireturn
    //   368: iload #6
    //   370: ldc_w 293505719
    //   373: isub
    //   374: ldc_w 389817258
    //   377: isub
    //   378: ldc_w 1776516131
    //   381: iadd
    //   382: ldc_w 355763249
    //   385: ixor
    //   386: ldc_w 1414580960
    //   389: iadd
    //   390: ldc_w 863303214
    //   393: iadd
    //   394: lookupswitch default -> 148, -71238045 -> 148, 28608728 -> 355
  }
  
  public List rm(class_2818 paramclass_2818) {
    // Byte code:
    //   0: goto -> 154
    //   3: ldc_w -1534173529
    //   6: ldc_w 2000504390
    //   9: ishr
    //   10: ldc_w 419497529
    //   13: ior
    //   14: ldc_w -1083613637
    //   17: iand
    //   18: istore #7
    //   20: goto -> 29
    //   23: iinc #4, 1
    //   26: goto -> 3
    //   29: iload #7
    //   31: ldc_w 1193967131
    //   34: isub
    //   35: ldc_w 217207827
    //   38: isub
    //   39: ldc_w 1918600912
    //   42: iadd
    //   43: ldc_w 1050955595
    //   46: iadd
    //   47: ldc_w 1773832007
    //   50: iadd
    //   51: ldc_w 600799792
    //   54: ixor
    //   55: lookupswitch default -> 80, -1504586913 -> 80, 67080371 -> 176
    //   80: iload #4
    //   82: aload_3
    //   83: arraylength
    //   84: if_icmpge -> 162
    //   87: aload_3
    //   88: iload #4
    //   90: aaload
    //   91: astore #5
    //   93: aload #5
    //   95: ifnull -> 289
    //   98: aload #5
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   105: ifeq -> 138
    //   108: goto -> 289
    //   111: aload_1
    //   112: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   117: iload #4
    //   119: bipush #16
    //   121: imul
    //   122: iadd
    //   123: istore #6
    //   125: iload #6
    //   127: bipush #15
    //   129: iadd
    //   130: bipush #16
    //   132: if_icmpge -> 178
    //   135: goto -> 289
    //   138: ldc_w 702312619
    //   141: ldc_w -2091276550
    //   144: ixor
    //   145: ldc_w 1176057684
    //   148: ixor
    //   149: istore #7
    //   151: goto -> 210
    //   154: ldc_w 1717400715
    //   157: istore #7
    //   159: goto -> 264
    //   162: ldc_w -1961269465
    //   165: dup
    //   166: ishl
    //   167: ldc_w -719270705
    //   170: ixor
    //   171: istore #7
    //   173: goto -> 29
    //   176: aload_2
    //   177: areturn
    //   178: aload #5
    //   180: <illegal opcode> test : ()Ljava/util/function/Predicate;
    //   185: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   190: ifeq -> 289
    //   193: aload_2
    //   194: iload #4
    //   196: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   201: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   206: pop
    //   207: goto -> 289
    //   210: iload #7
    //   212: ldc_w 1903447779
    //   215: iadd
    //   216: ldc_w 476249206
    //   219: iadd
    //   220: ldc_w 624339414
    //   223: isub
    //   224: ldc_w 298694970
    //   227: ixor
    //   228: ldc_w 542565410
    //   231: isub
    //   232: ldc_w 1095571873
    //   235: iadd
    //   236: lookupswitch default -> 23, -1495871335 -> 23, 1709601073 -> 111
    //   264: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   269: checkcast java/util/ArrayList
    //   272: astore_2
    //   273: aload_1
    //   274: <illegal opcode> JNT : (Ljava/lang/Object;)[Lnet/minecraft/class_2826;
    //   279: checkcast [Lnet/minecraft/class_2826;
    //   282: astore_3
    //   283: iconst_0
    //   284: istore #4
    //   286: goto -> 3
    //   289: ldc_w 1014272399
    //   292: ldc_w 1969884460
    //   295: ixor
    //   296: ldc_w 1653742654
    //   299: ixor
    //   300: istore #7
    //   302: goto -> 210
  }
  
  public boolean siz(class_2818 paramclass_2818) {
    // Byte code:
    //   0: goto -> 23
    //   3: ldc_w -840608842
    //   6: ldc_w -497980186
    //   9: ior
    //   10: ldc_w 270304177
    //   13: ior
    //   14: ldc_w 1469957051
    //   17: iand
    //   18: istore #10
    //   20: goto -> 338
    //   23: ldc_w 1746700300
    //   26: istore #10
    //   28: goto -> 49
    //   31: iconst_0
    //   32: ireturn
    //   33: ldc_w 1005246959
    //   36: ldc_w -1885935945
    //   39: ishl
    //   40: ldc_w -219464870
    //   43: ixor
    //   44: istore #10
    //   46: goto -> 263
    //   49: aload_1
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   60: istore_2
    //   61: aload_1
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   72: istore_3
    //   73: aload_0
    //   74: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   79: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   84: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   89: bipush #16
    //   91: <illegal opcode> JNT : (II)I
    //   96: istore #4
    //   98: aload_0
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   114: istore #5
    //   116: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   121: checkcast net/minecraft/class_2338$class_2339
    //   124: astore #6
    //   126: iload #4
    //   128: istore #7
    //   130: goto -> 460
    //   133: iload #7
    //   135: iload #5
    //   137: if_icmpgt -> 247
    //   140: iconst_0
    //   141: istore #8
    //   143: goto -> 322
    //   146: iload #9
    //   148: bipush #16
    //   150: if_icmpge -> 207
    //   153: aload #6
    //   155: iload_2
    //   156: iload #8
    //   158: iadd
    //   159: iload #7
    //   161: iload_3
    //   162: iload #9
    //   164: iadd
    //   165: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_2338$class_2339;
    //   170: pop
    //   171: aload_1
    //   172: aload #6
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   179: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   184: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   189: if_acmpne -> 229
    //   192: iconst_1
    //   193: ireturn
    //   194: iload #8
    //   196: bipush #16
    //   198: if_icmpge -> 33
    //   201: iconst_0
    //   202: istore #9
    //   204: goto -> 3
    //   207: ldc_w 367325139
    //   210: ldc_w -1082727198
    //   213: dup
    //   214: ishr
    //   215: iand
    //   216: ldc_w 966709480
    //   219: ior
    //   220: ldc_w -107031060
    //   223: iand
    //   224: istore #10
    //   226: goto -> 338
    //   229: ldc_w 1938091068
    //   232: dup
    //   233: ishl
    //   234: ldc_w -1666098380
    //   237: ior
    //   238: ldc_w -587605188
    //   241: iand
    //   242: istore #10
    //   244: goto -> 338
    //   247: ldc_w -1256840941
    //   250: ldc_w -1549933801
    //   253: ishr
    //   254: ldc_w 1713342141
    //   257: ixor
    //   258: istore #10
    //   260: goto -> 406
    //   263: iload #10
    //   265: ldc_w 2075995973
    //   268: ixor
    //   269: ldc_w 1757417492
    //   272: isub
    //   273: ldc_w 534738052
    //   276: isub
    //   277: ldc_w 1792149836
    //   280: iadd
    //   281: ldc_w 997070787
    //   284: isub
    //   285: ldc_w 705792396
    //   288: isub
    //   289: lookupswitch default -> 194, -74909820 -> 400, 1973530241 -> 194
    //   316: iinc #8, 1
    //   319: goto -> 322
    //   322: ldc_w -1257820770
    //   325: ldc_w 631247751
    //   328: ior
    //   329: ldc_w 922016710
    //   332: ixor
    //   333: istore #10
    //   335: goto -> 263
    //   338: iload #10
    //   340: ldc_w 1151300837
    //   343: isub
    //   344: ldc_w 1524122188
    //   347: ixor
    //   348: ldc_w 2001895236
    //   351: ixor
    //   352: ldc_w 567428106
    //   355: isub
    //   356: ldc_w 1579063186
    //   359: ixor
    //   360: ldc_w 1191824106
    //   363: ixor
    //   364: lookupswitch default -> 316, -1965110715 -> 480, -1363918471 -> 316, 79000260 -> 146
    //   400: iinc #7, 1
    //   403: goto -> 460
    //   406: iload #10
    //   408: ldc_w 1447012902
    //   411: iadd
    //   412: ldc_w 359525666
    //   415: isub
    //   416: ldc_w 1660295891
    //   419: ixor
    //   420: ldc_w 1323009136
    //   423: ixor
    //   424: ldc_w 64014506
    //   427: isub
    //   428: ldc_w 2025381286
    //   431: isub
    //   432: lookupswitch default -> 31, 1050711180 -> 133, 2048262696 -> 31
    //   460: ldc_w -1433933179
    //   463: ldc_w 1785221969
    //   466: ishr
    //   467: ldc_w 1379213881
    //   470: ior
    //   471: ldc_w 1446373375
    //   474: iand
    //   475: istore #10
    //   477: goto -> 406
    //   480: iinc #9, 1
    //   483: goto -> 3
  }
  
  public int xpi(class_2818 paramclass_2818, int paramInt) {
    // Byte code:
    //   0: goto -> 25
    //   3: iinc #8, 1
    //   6: goto -> 386
    //   9: iload #8
    //   11: iload #5
    //   13: bipush #16
    //   15: iadd
    //   16: if_icmpge -> 428
    //   19: iconst_0
    //   20: istore #9
    //   22: goto -> 268
    //   25: ldc_w 1419665266
    //   28: istore #11
    //   30: goto -> 204
    //   33: iload #11
    //   35: ldc_w 435424942
    //   38: isub
    //   39: ldc_w 1412871505
    //   42: iadd
    //   43: ldc_w 1597463626
    //   46: iadd
    //   47: ldc_w 976674532
    //   50: iadd
    //   51: ldc_w 11921555
    //   54: isub
    //   55: ldc_w 460613237
    //   58: isub
    //   59: lookupswitch default -> 348, -1187105491 -> 348, 1909182878 -> 3
    //   84: iload #10
    //   86: bipush #16
    //   88: if_icmpge -> 449
    //   91: aload #6
    //   93: iload_3
    //   94: iload #9
    //   96: iadd
    //   97: iload #8
    //   99: iload #4
    //   101: iload #10
    //   103: iadd
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;III)Lnet/minecraft/class_2338$class_2339;
    //   109: pop
    //   110: aload_1
    //   111: aload #6
    //   113: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_2680;
    //   118: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2248;
    //   123: <illegal opcode> JNT : ()Lnet/minecraft/class_2248;
    //   128: if_acmpne -> 361
    //   131: iinc #7, 1
    //   134: goto -> 361
    //   137: iload #11
    //   139: ldc_w 361032213
    //   142: ixor
    //   143: ldc_w 1019773712
    //   146: ixor
    //   147: ldc_w 335380258
    //   150: ixor
    //   151: ldc_w 2147310550
    //   154: isub
    //   155: ldc_w 948620609
    //   158: iadd
    //   159: ldc_w 412983687
    //   162: ixor
    //   163: lookupswitch default -> 383, -1005052161 -> 9, 55923421 -> 383
    //   188: ldc_w 594716017
    //   191: ldc_w 2095357089
    //   194: iadd
    //   195: ldc_w 437419207
    //   198: ixor
    //   199: istore #11
    //   201: goto -> 33
    //   204: aload_1
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   210: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   215: istore_3
    //   216: aload_1
    //   217: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1923;
    //   222: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   227: istore #4
    //   229: aload_1
    //   230: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   235: iload_2
    //   236: bipush #16
    //   238: imul
    //   239: iadd
    //   240: istore #5
    //   242: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   247: checkcast net/minecraft/class_2338$class_2339
    //   250: astore #6
    //   252: iconst_0
    //   253: istore #7
    //   255: iload #5
    //   257: istore #8
    //   259: goto -> 386
    //   262: iinc #9, 1
    //   265: goto -> 268
    //   268: ldc_w -1964766082
    //   271: ldc_w 34563558
    //   274: imul
    //   275: ldc_w 11993156
    //   278: ior
    //   279: ldc_w 95920869
    //   282: iand
    //   283: istore #11
    //   285: goto -> 33
    //   288: iload #11
    //   290: ldc_w 868292511
    //   293: isub
    //   294: ldc_w 820607563
    //   297: iadd
    //   298: ldc_w 1187620832
    //   301: iadd
    //   302: ldc_w 805940183
    //   305: isub
    //   306: ldc_w 974071699
    //   309: iadd
    //   310: ldc_w 1776444694
    //   313: iadd
    //   314: lookupswitch default -> 262, -1688339719 -> 262, 564828116 -> 377, 1171133329 -> 84
    //   348: iload #9
    //   350: bipush #16
    //   352: if_icmpge -> 188
    //   355: iconst_0
    //   356: istore #10
    //   358: goto -> 410
    //   361: ldc_w 246150002
    //   364: ldc_w 189920452
    //   367: imul
    //   368: ldc_w 1695655742
    //   371: ixor
    //   372: istore #11
    //   374: goto -> 288
    //   377: iinc #10, 1
    //   380: goto -> 410
    //   383: iload #7
    //   385: ireturn
    //   386: ldc_w 1409711328
    //   389: ldc_w 1711162575
    //   392: ldc_w -215811875
    //   395: ixor
    //   396: imul
    //   397: ldc_w 21501994
    //   400: ior
    //   401: ldc_w -648030165
    //   404: iand
    //   405: istore #11
    //   407: goto -> 137
    //   410: ldc_w -1656990401
    //   413: dup
    //   414: iadd
    //   415: ldc_w -1915475967
    //   418: ior
    //   419: ldc_w -1913182157
    //   422: iand
    //   423: istore #11
    //   425: goto -> 288
    //   428: ldc_w 725264745
    //   431: ldc_w -1746133814
    //   434: swap
    //   435: isub
    //   436: ldc_w 1493865672
    //   439: ior
    //   440: ldc_w 1506713564
    //   443: iand
    //   444: istore #11
    //   446: goto -> 137
    //   449: ldc_w 1334274056
    //   452: ldc_w 1484025340
    //   455: imul
    //   456: ldc_w -478147173
    //   459: ior
    //   460: ldc_w -473153637
    //   463: iand
    //   464: istore #11
    //   466: goto -> 288
  }
  
  @bd
  public void jw(wy paramwy) {
    // Byte code:
    //   0: goto -> 284
    //   3: ldc_w -784729340
    //   6: ldc_w -1520222098
    //   9: iushr
    //   10: ldc_w 275850692
    //   13: ior
    //   14: ldc_w 1475980750
    //   17: iand
    //   18: istore #6
    //   20: goto -> 84
    //   23: ldc_w 5059277
    //   26: ldc_w -1508294727
    //   29: dup_x1
    //   30: iand
    //   31: iand
    //   32: ldc_w 951228406
    //   35: ior
    //   36: ldc_w -1195993098
    //   39: iand
    //   40: istore #6
    //   42: goto -> 84
    //   45: aload #4
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   52: ifeq -> 268
    //   55: aload #4
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   62: checkcast java/util/List
    //   65: astore #5
    //   67: aload_0
    //   68: aload_1
    //   69: aload #5
    //   71: aload_3
    //   72: bipush #9
    //   74: bipush #64
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V
    //   81: goto -> 294
    //   84: iload #6
    //   86: ldc_w 1137903951
    //   89: ixor
    //   90: ldc_w 685520921
    //   93: iadd
    //   94: ldc_w 1632107076
    //   97: iadd
    //   98: ldc_w 1804554922
    //   101: isub
    //   102: ldc_w 197420481
    //   105: ixor
    //   106: ldc_w 1477548135
    //   109: isub
    //   110: lookupswitch default -> 292, 568447382 -> 292, 975209286 -> 136
    //   136: aload_0
    //   137: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   147: checkcast java/util/ArrayList
    //   150: astore_2
    //   151: aload_0
    //   152: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   157: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   162: checkcast java/util/ArrayList
    //   165: astore_3
    //   166: aload_0
    //   167: aload_2
    //   168: bipush #9
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Ljava/util/List;
    //   175: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   180: astore #4
    //   182: goto -> 294
    //   185: aload_0
    //   186: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_638;
    //   196: ifnull -> 3
    //   199: aload_0
    //   200: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   210: ifnonnull -> 23
    //   213: goto -> 3
    //   216: iload #6
    //   218: ldc_w 1872903621
    //   221: iadd
    //   222: ldc_w 936049125
    //   225: isub
    //   226: ldc_w 1566326367
    //   229: iadd
    //   230: ldc_w 144198813
    //   233: iadd
    //   234: ldc_w 716988526
    //   237: isub
    //   238: ldc_w 1935044118
    //   241: iadd
    //   242: lookupswitch default -> 293, 816470498 -> 293, 1072140288 -> 45
    //   268: ldc_w 2076295322
    //   271: ldc_w -1471495272
    //   274: iushr
    //   275: ldc_w 1246002469
    //   278: ixor
    //   279: istore #6
    //   281: goto -> 216
    //   284: ldc_w 1328699862
    //   287: istore #6
    //   289: goto -> 185
    //   292: return
    //   293: return
    //   294: ldc_w 1108168707
    //   297: ldc_w 1220570138
    //   300: imul
    //   301: ldc_w 1960498994
    //   304: ixor
    //   305: istore #6
    //   307: goto -> 216
  }
  
  public List eca(List paramList, int paramInt) {
    // Byte code:
    //   0: goto -> 100
    //   3: iload #13
    //   5: ldc_w 1915946833
    //   8: iadd
    //   9: ldc_w 1811831364
    //   12: isub
    //   13: ldc_w 1086343011
    //   16: iadd
    //   17: ldc_w 2075452092
    //   20: iadd
    //   21: ldc_w 1448399570
    //   24: isub
    //   25: ldc_w 740456178
    //   28: iadd
    //   29: lookupswitch default -> 390, -170256395 -> 309, 711297931 -> 390
    //   56: ldc_w -1865021334
    //   59: dup
    //   60: isub
    //   61: ldc_w -261324621
    //   64: ixor
    //   65: istore #13
    //   67: goto -> 325
    //   70: iconst_2
    //   71: iload_2
    //   72: imul
    //   73: istore_3
    //   74: aload_1
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   80: newarray boolean
    //   82: astore #4
    //   84: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   89: checkcast java/util/ArrayList
    //   92: astore #5
    //   94: iconst_0
    //   95: istore #6
    //   97: goto -> 428
    //   100: ldc_w 346724771
    //   103: istore #13
    //   105: goto -> 70
    //   108: ldc_w -295719148
    //   111: ldc_w -533188049
    //   114: imul
    //   115: ldc_w 567337585
    //   118: ior
    //   119: ldc_w -1074726283
    //   122: iand
    //   123: istore #13
    //   125: goto -> 325
    //   128: iload #13
    //   130: ldc_w 1025519521
    //   133: isub
    //   134: ldc_w 1123453758
    //   137: isub
    //   138: ldc_w 2011250323
    //   141: iadd
    //   142: ldc_w 904386186
    //   145: isub
    //   146: ldc_w 2098139870
    //   149: iadd
    //   150: ldc_w 1392772501
    //   153: ixor
    //   154: lookupswitch default -> 287, -1289878301 -> 250, -522236825 -> 287, 1370319754 -> 322
    //   188: ldc_w -1772911035
    //   191: ldc_w 1824663805
    //   194: ixor
    //   195: ldc_w 1259257858
    //   198: ior
    //   199: ldc_w -814743742
    //   202: iand
    //   203: istore #13
    //   205: goto -> 325
    //   208: ldc_w -371402697
    //   211: ldc_w 507357297
    //   214: isub
    //   215: ldc_w 539509034
    //   218: ior
    //   219: ldc_w -1255616146
    //   222: iand
    //   223: istore #13
    //   225: goto -> 128
    //   228: iload #11
    //   230: aload_1
    //   231: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   236: if_icmpge -> 56
    //   239: aload #4
    //   241: iload #11
    //   243: baload
    //   244: ifeq -> 188
    //   247: goto -> 596
    //   250: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   255: checkcast java/util/ArrayList
    //   258: astore #7
    //   260: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   265: checkcast java/util/ArrayDeque
    //   268: astore #8
    //   270: aload #8
    //   272: iload #6
    //   274: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   279: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   284: goto -> 483
    //   287: iload #6
    //   289: aload_1
    //   290: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   295: if_icmpge -> 605
    //   298: aload #4
    //   300: iload #6
    //   302: baload
    //   303: ifeq -> 208
    //   306: goto -> 384
    //   309: aload #5
    //   311: aload #7
    //   313: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   318: pop
    //   319: goto -> 384
    //   322: aload #5
    //   324: areturn
    //   325: iload #13
    //   327: ldc_w 15688584
    //   330: iadd
    //   331: ldc_w 140050402
    //   334: isub
    //   335: ldc_w 1103926887
    //   338: ixor
    //   339: ldc_w 1207566288
    //   342: isub
    //   343: ldc_w 144972015
    //   346: iadd
    //   347: ldc_w 1190253783
    //   350: iadd
    //   351: lookupswitch default -> 602, -1979271739 -> 517, -1335205836 -> 602, 1659356786 -> 228
    //   384: iinc #6, 1
    //   387: goto -> 428
    //   390: aload #8
    //   392: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   397: ifne -> 501
    //   400: aload #8
    //   402: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   407: checkcast java/lang/Integer
    //   410: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   415: istore #9
    //   417: aload #4
    //   419: iload #9
    //   421: baload
    //   422: ifeq -> 448
    //   425: goto -> 483
    //   428: ldc_w 1907348095
    //   431: ldc_w -1222097393
    //   434: ishr
    //   435: ldc_w 1961461922
    //   438: ior
    //   439: ldc_w -168190486
    //   442: iand
    //   443: istore #13
    //   445: goto -> 128
    //   448: aload #4
    //   450: iload #9
    //   452: iconst_1
    //   453: bastore
    //   454: aload_1
    //   455: iload #9
    //   457: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   462: checkcast net/minecraft/class_1923
    //   465: astore #10
    //   467: aload #7
    //   469: aload #10
    //   471: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   476: pop
    //   477: iconst_0
    //   478: istore #11
    //   480: goto -> 108
    //   483: ldc_w 1981673456
    //   486: dup
    //   487: ldc_w 2143451814
    //   490: ior
    //   491: iushr
    //   492: ldc_w -1846668825
    //   495: ixor
    //   496: istore #13
    //   498: goto -> 3
    //   501: ldc_w 1163407835
    //   504: ldc_w 1846775295
    //   507: isub
    //   508: ldc_w -1977204875
    //   511: ixor
    //   512: istore #13
    //   514: goto -> 3
    //   517: aload_1
    //   518: iload #11
    //   520: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   525: checkcast net/minecraft/class_1923
    //   528: astore #12
    //   530: aload #10
    //   532: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   537: aload #12
    //   539: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   544: isub
    //   545: <illegal opcode> JNT : (I)I
    //   550: aload #10
    //   552: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   557: aload #12
    //   559: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   564: isub
    //   565: <illegal opcode> JNT : (I)I
    //   570: <illegal opcode> JNT : (II)I
    //   575: iload_3
    //   576: if_icmpgt -> 596
    //   579: aload #8
    //   581: iload #11
    //   583: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   588: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   593: goto -> 596
    //   596: iinc #11, 1
    //   599: goto -> 108
    //   602: goto -> 483
    //   605: ldc_w -989356381
    //   608: ldc_w -382487096
    //   611: iadd
    //   612: ldc_w 1099344404
    //   615: ior
    //   616: ldc_w -742936681
    //   619: iand
    //   620: istore #13
    //   622: goto -> 128
  }
  
  public void com(wy paramwy, List paramList1, List paramList2, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: goto -> 1049
    //   3: iinc #17, 1
    //   6: goto -> 1233
    //   9: ldc_w -1443331223
    //   12: ldc_w 1235573518
    //   15: isub
    //   16: ldc_w 438571934
    //   19: ior
    //   20: ldc_w 469759934
    //   23: iand
    //   24: istore #32
    //   26: goto -> 113
    //   29: ldc_w -2064438624
    //   32: ldc_w 798474144
    //   35: dup2
    //   36: imul
    //   37: ishl
    //   38: iand
    //   39: ldc_w -274356389
    //   42: ixor
    //   43: istore #32
    //   45: goto -> 113
    //   48: ldc_w -891328030
    //   51: ldc_w -865165113
    //   54: isub
    //   55: ldc_w -2003890987
    //   58: ior
    //   59: ldc_w -1699779369
    //   62: iand
    //   63: istore #32
    //   65: goto -> 113
    //   68: aload #13
    //   70: iload #15
    //   72: aaload
    //   73: iload #17
    //   75: iload #19
    //   77: iastore
    //   78: aload #14
    //   80: iload #15
    //   82: aaload
    //   83: iload #17
    //   85: iload #20
    //   87: iastore
    //   88: iload #19
    //   90: iload #12
    //   92: if_icmple -> 332
    //   95: iload #19
    //   97: istore #12
    //   99: goto -> 332
    //   102: aload_3
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   108: astore #10
    //   110: goto -> 192
    //   113: iload #32
    //   115: ldc_w 1091838050
    //   118: isub
    //   119: ldc_w 37158696
    //   122: iadd
    //   123: ldc_w 292478995
    //   126: isub
    //   127: ldc_w 1031320461
    //   130: isub
    //   131: ldc_w 280305993
    //   134: iadd
    //   135: ldc_w 467862718
    //   138: iadd
    //   139: lookupswitch default -> 1517, -1979056344 -> 1043, -1186290485 -> 717, -210562493 -> 1517, 634531410 -> 1752, 964869636 -> 1746
    //   188: iconst_1
    //   189: goto -> 825
    //   192: ldc_w -851251805
    //   195: dup
    //   196: ixor
    //   197: ldc_w 1340295865
    //   200: ior
    //   201: ldc_w 1342168063
    //   204: iand
    //   205: istore #32
    //   207: goto -> 263
    //   210: iload #12
    //   212: goto -> 825
    //   215: ldc_w -1942584462
    //   218: dup
    //   219: ixor
    //   220: ldc_w -954817943
    //   223: ior
    //   224: ldc_w -539579543
    //   227: iand
    //   228: istore #32
    //   230: goto -> 263
    //   233: iconst_0
    //   234: istore #20
    //   236: aload_3
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   242: astore #21
    //   244: goto -> 1253
    //   247: ldc_w -179289170
    //   250: ldc_w -1699149924
    //   253: iadd
    //   254: ldc_w 1674527959
    //   257: ixor
    //   258: istore #32
    //   260: goto -> 854
    //   263: iload #32
    //   265: ldc_w 1455031518
    //   268: ixor
    //   269: ldc_w 1715633076
    //   272: isub
    //   273: ldc_w 2034905892
    //   276: ixor
    //   277: ldc_w 1032567643
    //   280: iadd
    //   281: ldc_w 424813402
    //   284: iadd
    //   285: ldc_w 1827645514
    //   288: ixor
    //   289: lookupswitch default -> 418, -1380237581 -> 102, -1005429098 -> 418, 578342684 -> 1436, 1305831430 -> 596
    //   332: ldc_w -693040037
    //   335: ldc_w 407245951
    //   338: imul
    //   339: ldc_w 1668224249
    //   342: ixor
    //   343: istore #32
    //   345: goto -> 924
    //   348: sipush #255
    //   351: sipush #220
    //   354: iconst_0
    //   355: bipush #60
    //   357: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   362: checkcast pw
    //   365: astore #6
    //   367: sipush #255
    //   370: sipush #220
    //   373: iconst_0
    //   374: sipush #230
    //   377: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   382: checkcast pw
    //   385: astore #7
    //   387: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   392: checkcast java/util/TreeSet
    //   395: astore #8
    //   397: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   402: checkcast java/util/TreeSet
    //   405: astore #9
    //   407: aload_2
    //   408: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   413: astore #10
    //   415: goto -> 215
    //   418: aload #10
    //   420: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   425: ifeq -> 764
    //   428: aload #10
    //   430: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   435: checkcast net/minecraft/class_1923
    //   438: astore #11
    //   440: aload #8
    //   442: aload #11
    //   444: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   449: iload #4
    //   451: isub
    //   452: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   457: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   462: pop
    //   463: aload #8
    //   465: aload #11
    //   467: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   472: iload #4
    //   474: iadd
    //   475: iconst_1
    //   476: iadd
    //   477: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   482: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   487: pop
    //   488: aload #9
    //   490: aload #11
    //   492: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   497: iload #4
    //   499: isub
    //   500: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   505: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   510: pop
    //   511: aload #9
    //   513: aload #11
    //   515: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   520: iload #4
    //   522: iadd
    //   523: iconst_1
    //   524: iadd
    //   525: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   530: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   535: pop
    //   536: goto -> 215
    //   539: ldc_w -205279592
    //   542: dup
    //   543: ixor
    //   544: ldc_w -1551092761
    //   547: ior
    //   548: ldc_w -1409335297
    //   551: iand
    //   552: istore #32
    //   554: goto -> 263
    //   557: iload #15
    //   559: aload #10
    //   561: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   566: iconst_1
    //   567: isub
    //   568: if_icmpge -> 1324
    //   571: aload #10
    //   573: iload #15
    //   575: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   580: checkcast java/lang/Integer
    //   583: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   588: istore #16
    //   590: iconst_0
    //   591: istore #17
    //   593: goto -> 9
    //   596: aload #10
    //   598: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   603: ifeq -> 539
    //   606: aload #10
    //   608: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   613: checkcast net/minecraft/class_1923
    //   616: astore #11
    //   618: aload #8
    //   620: aload #11
    //   622: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   627: iload #4
    //   629: isub
    //   630: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   635: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   640: pop
    //   641: aload #8
    //   643: aload #11
    //   645: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   650: iload #4
    //   652: iadd
    //   653: iconst_1
    //   654: iadd
    //   655: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   660: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   665: pop
    //   666: aload #9
    //   668: aload #11
    //   670: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   675: iload #4
    //   677: isub
    //   678: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   683: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   688: pop
    //   689: aload #9
    //   691: aload #11
    //   693: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   698: iload #4
    //   700: iadd
    //   701: iconst_1
    //   702: iadd
    //   703: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   708: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   713: pop
    //   714: goto -> 192
    //   717: iload #17
    //   719: aload #11
    //   721: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   726: iconst_1
    //   727: isub
    //   728: if_icmpge -> 48
    //   731: aload #11
    //   733: iload #17
    //   735: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   740: checkcast java/lang/Integer
    //   743: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   748: istore #18
    //   750: iconst_0
    //   751: istore #19
    //   753: aload_2
    //   754: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   759: astore #20
    //   761: goto -> 787
    //   764: ldc_w 1057095809
    //   767: ldc_w 131649719
    //   770: ishl
    //   771: ldc_w 801440266
    //   774: ior
    //   775: ldc_w -1345894678
    //   778: iand
    //   779: istore #32
    //   781: goto -> 263
    //   784: goto -> 787
    //   787: ldc_w 197041621
    //   790: dup
    //   791: imul
    //   792: ldc_w 608540886
    //   795: ior
    //   796: ldc_w 1011341566
    //   799: iand
    //   800: istore #32
    //   802: goto -> 1273
    //   805: iload #16
    //   807: aload #10
    //   809: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   814: iconst_1
    //   815: isub
    //   816: if_icmpge -> 1340
    //   819: iconst_0
    //   820: istore #17
    //   822: goto -> 1233
    //   825: istore #15
    //   827: iconst_0
    //   828: istore #16
    //   830: goto -> 1366
    //   833: ldc_w 1750940739
    //   836: ldc_w -648335423
    //   839: iand
    //   840: ldc_w -1752948218
    //   843: ior
    //   844: ldc_w -675335514
    //   847: iand
    //   848: istore #32
    //   850: goto -> 854
    //   853: return
    //   854: iload #32
    //   856: ldc_w 1838980198
    //   859: isub
    //   860: ldc_w 417441350
    //   863: iadd
    //   864: ldc_w 1347808812
    //   867: isub
    //   868: ldc_w 1429175826
    //   871: iadd
    //   872: ldc_w 1386927420
    //   875: ixor
    //   876: ldc_w 1772870540
    //   879: isub
    //   880: lookupswitch default -> 188, -2019385133 -> 210, -1187369505 -> 1008, -384339226 -> 557, 1801818980 -> 188
    //   924: iload #32
    //   926: ldc_w 206174220
    //   929: ixor
    //   930: ldc_w 872552790
    //   933: ixor
    //   934: ldc_w 475031714
    //   937: iadd
    //   938: ldc_w 1852346729
    //   941: ixor
    //   942: ldc_w 924863243
    //   945: isub
    //   946: ldc_w 357620830
    //   949: isub
    //   950: lookupswitch default -> 68, -1572701992 -> 1360, 201568112 -> 68, 328357801 -> 1145
    //   984: ldc_w 543960371
    //   987: ldc_w -638259346
    //   990: ldc_w -850038653
    //   993: imul
    //   994: imul
    //   995: ldc_w 545264724
    //   998: ior
    //   999: ldc_w 696532565
    //   1002: iand
    //   1003: istore #32
    //   1005: goto -> 924
    //   1008: aload_2
    //   1009: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1014: iconst_1
    //   1015: if_icmpeq -> 833
    //   1018: iload #12
    //   1020: iconst_1
    //   1021: if_icmpgt -> 247
    //   1024: goto -> 833
    //   1027: ldc_w -158563236
    //   1030: ldc_w 1378161824
    //   1033: ishl
    //   1034: ldc_w -1602329959
    //   1037: ixor
    //   1038: istore #32
    //   1040: goto -> 1273
    //   1043: iinc #16, 1
    //   1046: goto -> 1366
    //   1049: ldc_w 762301263
    //   1052: istore #32
    //   1054: goto -> 348
    //   1057: aload #20
    //   1059: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1064: ifeq -> 1027
    //   1067: aload #20
    //   1069: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1074: checkcast net/minecraft/class_1923
    //   1077: astore #21
    //   1079: iload #16
    //   1081: aload #21
    //   1083: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1088: iload #4
    //   1090: isub
    //   1091: if_icmplt -> 784
    //   1094: iload #16
    //   1096: aload #21
    //   1098: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1103: iload #4
    //   1105: iadd
    //   1106: if_icmpgt -> 784
    //   1109: iload #18
    //   1111: aload #21
    //   1113: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1118: iload #4
    //   1120: isub
    //   1121: if_icmplt -> 784
    //   1124: iload #18
    //   1126: aload #21
    //   1128: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1133: iload #4
    //   1135: iadd
    //   1136: if_icmpgt -> 784
    //   1139: iinc #19, 1
    //   1142: goto -> 784
    //   1145: aload #21
    //   1147: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1152: ifeq -> 984
    //   1155: aload #21
    //   1157: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1162: checkcast net/minecraft/class_1923
    //   1165: astore #22
    //   1167: iload #16
    //   1169: aload #22
    //   1171: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1176: iload #4
    //   1178: isub
    //   1179: if_icmplt -> 1729
    //   1182: iload #16
    //   1184: aload #22
    //   1186: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1191: iload #4
    //   1193: iadd
    //   1194: if_icmpgt -> 1729
    //   1197: iload #18
    //   1199: aload #22
    //   1201: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1206: iload #4
    //   1208: isub
    //   1209: if_icmplt -> 1729
    //   1212: iload #18
    //   1214: aload #22
    //   1216: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1221: iload #4
    //   1223: iadd
    //   1224: if_icmpgt -> 1729
    //   1227: iinc #20, 1
    //   1230: goto -> 1729
    //   1233: ldc_w -24521318
    //   1236: ldc_w 985696705
    //   1239: ishr
    //   1240: ldc_w -2034322139
    //   1243: ior
    //   1244: ldc_w -2030060235
    //   1247: iand
    //   1248: istore #32
    //   1250: goto -> 113
    //   1253: ldc_w -1145514162
    //   1256: ldc_w -1923199578
    //   1259: ldc_w -852360880
    //   1262: iadd
    //   1263: ishr
    //   1264: ldc_w 900700781
    //   1267: ixor
    //   1268: istore #32
    //   1270: goto -> 924
    //   1273: iload #32
    //   1275: ldc_w 540773529
    //   1278: iadd
    //   1279: ldc_w 1165073584
    //   1282: iadd
    //   1283: ldc_w 326217541
    //   1286: iadd
    //   1287: ldc_w 18394643
    //   1290: ixor
    //   1291: ldc_w 1027867393
    //   1294: isub
    //   1295: ldc_w 804043436
    //   1298: ixor
    //   1299: lookupswitch default -> 1057, -1138117485 -> 233, 1087809074 -> 1057
    //   1324: ldc_w 1883693013
    //   1327: ldc_w 781919802
    //   1330: iushr
    //   1331: ldc_w -1070710131
    //   1334: ixor
    //   1335: istore #32
    //   1337: goto -> 854
    //   1340: ldc_w 17719770
    //   1343: ldc_w 701176055
    //   1346: ldc_w -915525857
    //   1349: isub
    //   1350: iand
    //   1351: ldc_w -1794461760
    //   1354: ixor
    //   1355: istore #32
    //   1357: goto -> 1382
    //   1360: iinc #17, 1
    //   1363: goto -> 9
    //   1366: ldc_w 1366815501
    //   1369: ldc_w -39993152
    //   1372: ixor
    //   1373: ldc_w -1445148202
    //   1376: ixor
    //   1377: istore #32
    //   1379: goto -> 1382
    //   1382: iload #32
    //   1384: ldc_w 1730532611
    //   1387: isub
    //   1388: ldc_w 2077518578
    //   1391: ixor
    //   1392: ldc_w 1111538951
    //   1395: isub
    //   1396: ldc_w 1392718230
    //   1399: iadd
    //   1400: ldc_w 1699586509
    //   1403: iadd
    //   1404: ldc_w 300726340
    //   1407: isub
    //   1408: lookupswitch default -> 853, -1168641537 -> 853, 1239985666 -> 805
    //   1436: aload #8
    //   1438: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1443: checkcast java/util/ArrayList
    //   1446: astore #10
    //   1448: aload #9
    //   1450: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1455: checkcast java/util/ArrayList
    //   1458: astore #11
    //   1460: iconst_0
    //   1461: istore #12
    //   1463: aload #10
    //   1465: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1470: iconst_1
    //   1471: isub
    //   1472: aload #11
    //   1474: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1479: iconst_1
    //   1480: isub
    //   1481: multianewarray[[I 2
    //   1485: astore #13
    //   1487: aload #10
    //   1489: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1494: iconst_1
    //   1495: isub
    //   1496: aload #11
    //   1498: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1503: iconst_1
    //   1504: isub
    //   1505: multianewarray[[I 2
    //   1509: astore #14
    //   1511: iconst_0
    //   1512: istore #15
    //   1514: goto -> 1713
    //   1517: aload #10
    //   1519: iload #16
    //   1521: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1526: checkcast java/lang/Integer
    //   1529: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1534: istore #18
    //   1536: aload #11
    //   1538: iload #17
    //   1540: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1545: checkcast java/lang/Integer
    //   1548: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1553: istore #19
    //   1555: aload #10
    //   1557: iload #16
    //   1559: iconst_1
    //   1560: iadd
    //   1561: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1566: checkcast java/lang/Integer
    //   1569: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1574: iconst_1
    //   1575: isub
    //   1576: istore #20
    //   1578: aload #11
    //   1580: iload #17
    //   1582: iconst_1
    //   1583: iadd
    //   1584: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   1589: checkcast java/lang/Integer
    //   1592: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1597: iconst_1
    //   1598: isub
    //   1599: istore #21
    //   1601: aload_0
    //   1602: aload #6
    //   1604: aload #14
    //   1606: iload #16
    //   1608: aaload
    //   1609: iload #17
    //   1611: iaload
    //   1612: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Lpw;
    //   1617: astore #22
    //   1619: aload_0
    //   1620: aload #7
    //   1622: aload #14
    //   1624: iload #16
    //   1626: aaload
    //   1627: iload #17
    //   1629: iaload
    //   1630: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;I)Lpw;
    //   1635: astore #23
    //   1637: iload #18
    //   1639: bipush #16
    //   1641: imul
    //   1642: i2d
    //   1643: dstore #24
    //   1645: iload #19
    //   1647: bipush #16
    //   1649: imul
    //   1650: i2d
    //   1651: dstore #26
    //   1653: iload #20
    //   1655: iconst_1
    //   1656: iadd
    //   1657: bipush #16
    //   1659: imul
    //   1660: i2d
    //   1661: dstore #28
    //   1663: iload #21
    //   1665: iconst_1
    //   1666: iadd
    //   1667: bipush #16
    //   1669: imul
    //   1670: i2d
    //   1671: dstore #30
    //   1673: aload_1
    //   1674: <illegal opcode> JNT : (Ljava/lang/Object;)Lgpz;
    //   1679: dload #24
    //   1681: iload #5
    //   1683: i2d
    //   1684: dload #26
    //   1686: dload #28
    //   1688: iload #5
    //   1690: iconst_2
    //   1691: iadd
    //   1692: i2d
    //   1693: dload #30
    //   1695: aload #22
    //   1697: aload #23
    //   1699: <illegal opcode> JNT : ()Ltt;
    //   1704: iconst_0
    //   1705: <illegal opcode> JNT : (Ljava/lang/Object;DDDDDDLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    //   1710: goto -> 3
    //   1713: ldc_w -732398907
    //   1716: ldc_w -410875209
    //   1719: ishl
    //   1720: ldc_w 852165000
    //   1723: ixor
    //   1724: istore #32
    //   1726: goto -> 854
    //   1729: goto -> 1253
    //   1732: ldc_w -1386402640
    //   1735: dup
    //   1736: ior
    //   1737: ldc_w -104690266
    //   1740: ixor
    //   1741: istore #32
    //   1743: goto -> 113
    //   1746: iinc #15, 1
    //   1749: goto -> 1713
    //   1752: iload #17
    //   1754: aload #11
    //   1756: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1761: iconst_1
    //   1762: isub
    //   1763: if_icmpge -> 29
    //   1766: aload #13
    //   1768: iload #16
    //   1770: aaload
    //   1771: iload #17
    //   1773: iaload
    //   1774: iload #15
    //   1776: if_icmpge -> 1732
    //   1779: goto -> 3
  }
  
  public pw nyk(pw parampw, int paramInt) {
    // Byte code:
    //   0: goto -> 95
    //   3: iload_2
    //   4: ifgt -> 9
    //   7: aload_1
    //   8: areturn
    //   9: ldc2_w 0.6
    //   12: iload_2
    //   13: i2d
    //   14: <illegal opcode> JNT : (DD)D
    //   19: dstore_3
    //   20: dconst_0
    //   21: aload_1
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   27: i2d
    //   28: dload_3
    //   29: dmul
    //   30: <illegal opcode> JNT : (DD)D
    //   35: d2i
    //   36: istore #5
    //   38: dconst_0
    //   39: aload_1
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   45: i2d
    //   46: dload_3
    //   47: dmul
    //   48: <illegal opcode> JNT : (DD)D
    //   53: d2i
    //   54: istore #6
    //   56: dconst_0
    //   57: aload_1
    //   58: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   63: i2d
    //   64: dload_3
    //   65: dmul
    //   66: <illegal opcode> JNT : (DD)D
    //   71: d2i
    //   72: istore #7
    //   74: iload #5
    //   76: iload #6
    //   78: iload #7
    //   80: aload_1
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   86: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   91: checkcast pw
    //   94: areturn
    //   95: goto -> 3
  }
  
  static {
    mwd = 20;
    lnk = 64;
    njd = 100;
    uza = 16;
    vx = 9;
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 8
    //   3: ishl
    //   4: ior
    //   5: goto -> 878
    //   8: goto -> 435
    //   11: ldc_w -699117939
    //   14: goto -> 1122
    //   17: isub
    //   18: goto -> 543
    //   21: iadd
    //   22: goto -> 1369
    //   25: ldc_w 231707941
    //   28: goto -> 282
    //   31: i2c
    //   32: goto -> 286
    //   35: ldc_w 9898531
    //   38: goto -> 579
    //   41: bipush #120
    //   43: ixor
    //   44: goto -> 1315
    //   47: if_icmpge -> 992
    //   50: goto -> 1075
    //   53: iadd
    //   54: goto -> 470
    //   57: ior
    //   58: goto -> 1293
    //   61: ldc_w 536870913
    //   64: goto -> 611
    //   67: dup
    //   68: ldc 57344
    //   70: goto -> 1110
    //   73: pop
    //   74: goto -> 459
    //   77: ldc_w 2110869607
    //   80: goto -> 431
    //   83: ishl
    //   84: ior
    //   85: goto -> 1065
    //   88: dup
    //   89: dup2_x2
    //   90: pop2
    //   91: dup2_x2
    //   92: dup2_x1
    //   93: pop2
    //   94: invokevirtual setCharAt : (IC)V
    //   97: goto -> 272
    //   100: iadd
    //   101: goto -> 645
    //   104: ishr
    //   105: swap
    //   106: bipush #6
    //   108: goto -> 981
    //   111: aload_3
    //   112: iconst_0
    //   113: aaload
    //   114: checkcast java/lang/Integer
    //   117: invokevirtual intValue : ()I
    //   120: istore #4
    //   122: aload_3
    //   123: iconst_1
    //   124: aaload
    //   125: checkcast java/lang/String
    //   128: new java/lang/StringBuilder
    //   131: dup
    //   132: dup2_x1
    //   133: pop2
    //   134: invokespecial <init> : (Ljava/lang/String;)V
    //   137: ldc_w 1297761594
    //   140: goto -> 587
    //   143: sipush #221
    //   146: isub
    //   147: goto -> 67
    //   150: goto -> 198
    //   153: ldc_w 938331571
    //   156: goto -> 1071
    //   159: ixor
    //   160: goto -> 77
    //   163: ldc_w 892759648
    //   166: imul
    //   167: goto -> 1159
    //   170: isub
    //   171: goto -> 1358
    //   174: goto -> 401
    //   177: ixor
    //   178: goto -> 651
    //   181: bipush #14
    //   183: goto -> 1243
    //   186: ldc_w 1535331573
    //   189: goto -> 519
    //   192: ldc_w 1159799908
    //   195: goto -> 21
    //   198: swap
    //   199: dup
    //   200: invokevirtual length : ()I
    //   203: swap
    //   204: dup_x2
    //   205: pop
    //   206: goto -> 1149
    //   209: iconst_0
    //   210: goto -> 769
    //   213: ior
    //   214: goto -> 1272
    //   217: lookupswitch default -> 1083, 843988866 -> 622, 854131473 -> 1041, 1164249254 -> 622, 1824737545 -> 695, 1902723677 -> 657
    //   268: ixor
    //   269: goto -> 955
    //   272: pop
    //   273: goto -> 11
    //   276: if_icmpge -> 1198
    //   279: goto -> 598
    //   282: iadd
    //   283: goto -> 708
    //   286: dup
    //   287: dup2_x2
    //   288: pop2
    //   289: dup2_x2
    //   290: dup2_x1
    //   291: pop2
    //   292: invokevirtual setCharAt : (IC)V
    //   295: goto -> 1379
    //   298: ldc_w -165891891
    //   301: goto -> 1375
    //   304: ldc_w 109723074
    //   307: goto -> 1256
    //   310: ldc_w 483570690
    //   313: goto -> 973
    //   316: bipush #10
    //   318: goto -> 886
    //   321: dup
    //   322: ldc_w 65532
    //   325: goto -> 1364
    //   328: iand
    //   329: bipush #15
    //   331: goto -> 1266
    //   334: ixor
    //   335: goto -> 986
    //   338: ldc_w 65408
    //   341: iand
    //   342: goto -> 1116
    //   345: ior
    //   346: goto -> 1233
    //   349: ldc_w 1198243475
    //   352: goto -> 860
    //   355: ldc 49152
    //   357: goto -> 691
    //   360: ishl
    //   361: goto -> 213
    //   364: ixor
    //   365: goto -> 932
    //   368: iconst_0
    //   369: goto -> 1024
    //   372: ishl
    //   373: ior
    //   374: goto -> 685
    //   377: ldc_w 1775247745
    //   380: goto -> 868
    //   383: i2c
    //   384: goto -> 1138
    //   387: pop
    //   388: goto -> 453
    //   391: astore_0
    //   392: new java/lang/invoke/MutableCallSite
    //   395: dup
    //   396: aload_0
    //   397: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   400: areturn
    //   401: swap
    //   402: dup
    //   403: invokevirtual length : ()I
    //   406: swap
    //   407: dup_x2
    //   408: pop
    //   409: goto -> 641
    //   412: ishr
    //   413: swap
    //   414: bipush #7
    //   416: goto -> 1094
    //   419: ldc_w 741089720
    //   422: goto -> 1299
    //   425: bipush #61
    //   427: iadd
    //   428: goto -> 591
    //   431: isub
    //   432: goto -> 304
    //   435: aload_3
    //   436: iconst_4
    //   437: aaload
    //   438: checkcast java/lang/Integer
    //   441: invokevirtual intValue : ()I
    //   444: istore #10
    //   446: goto -> 777
    //   449: iand
    //   450: goto -> 549
    //   453: ldc_w -104201681
    //   456: goto -> 163
    //   459: dup2
    //   460: invokevirtual charAt : (I)C
    //   463: goto -> 785
    //   466: ior
    //   467: goto -> 565
    //   470: ldc_w 1718328210
    //   473: goto -> 1079
    //   476: ldc_w -2143289334
    //   479: goto -> 449
    //   482: ldc_w 2004717215
    //   485: goto -> 170
    //   488: ishl
    //   489: goto -> 466
    //   492: dup2_x2
    //   493: pop2
    //   494: dup2_x2
    //   495: dup2_x1
    //   496: pop2
    //   497: invokevirtual setCharAt : (IC)V
    //   500: goto -> 387
    //   503: iand
    //   504: bipush #10
    //   506: goto -> 104
    //   509: dup
    //   510: goto -> 338
    //   513: ishr
    //   514: swap
    //   515: iconst_0
    //   516: goto -> 855
    //   519: iadd
    //   520: goto -> 35
    //   523: bipush #109
    //   525: iadd
    //   526: goto -> 321
    //   529: ixor
    //   530: goto -> 198
    //   533: isub
    //   534: goto -> 31
    //   537: ishr
    //   538: swap
    //   539: iconst_2
    //   540: goto -> 488
    //   543: sipush #232
    //   546: goto -> 177
    //   549: swap
    //   550: dup
    //   551: invokevirtual length : ()I
    //   554: swap
    //   555: dup_x2
    //   556: pop
    //   557: goto -> 1185
    //   560: iand
    //   561: iconst_5
    //   562: goto -> 1321
    //   565: sipush #174
    //   568: goto -> 1189
    //   571: ishl
    //   572: goto -> 61
    //   575: iadd
    //   576: goto -> 1416
    //   579: ixor
    //   580: goto -> 153
    //   583: iand
    //   584: goto -> 316
    //   587: dup
    //   588: goto -> 1285
    //   591: dup
    //   592: ldc_w 65535
    //   595: goto -> 897
    //   598: pop
    //   599: goto -> 848
    //   602: isub
    //   603: goto -> 828
    //   606: ldc 49152
    //   608: goto -> 893
    //   611: ixor
    //   612: goto -> 1052
    //   615: sipush #162
    //   618: ixor
    //   619: goto -> 1127
    //   622: aload_0
    //   623: aload #7
    //   625: aload #5
    //   627: aload #6
    //   629: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   632: goto -> 749
    //   635: ldc_w 938331571
    //   638: goto -> 53
    //   641: dup2
    //   642: goto -> 721
    //   645: ldc_w 50673226
    //   648: goto -> 804
    //   651: sipush #225
    //   654: goto -> 575
    //   657: aload_0
    //   658: aload #7
    //   660: aload #5
    //   662: aload #6
    //   664: ldc ss
    //   666: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   669: goto -> 749
    //   672: ishl
    //   673: ior
    //   674: goto -> 1333
    //   677: iadd
    //   678: goto -> 174
    //   681: pop
    //   682: goto -> 111
    //   685: bipush #76
    //   687: iadd
    //   688: goto -> 1142
    //   691: iand
    //   692: goto -> 181
    //   695: aload_0
    //   696: aload #7
    //   698: aload #5
    //   700: aload #6
    //   702: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   705: goto -> 749
    //   708: ldc_w 72733802
    //   711: goto -> 334
    //   714: ishr
    //   715: swap
    //   716: bipush #14
    //   718: goto -> 672
    //   721: if_icmpge -> 1383
    //   724: goto -> 73
    //   727: isub
    //   728: goto -> 192
    //   731: swap
    //   732: bipush #9
    //   734: ishl
    //   735: ior
    //   736: goto -> 841
    //   739: iadd
    //   740: goto -> 759
    //   743: ldc_w 2110869607
    //   746: goto -> 602
    //   749: dup
    //   750: getstatic ss.wcm : [Ljava/lang/invoke/MethodHandle;
    //   753: swap
    //   754: iload #10
    //   756: goto -> 902
    //   759: sipush #187
    //   762: goto -> 17
    //   765: ixor
    //   766: goto -> 349
    //   769: ior
    //   770: goto -> 476
    //   773: ior
    //   774: goto -> 209
    //   777: getstatic ss.wcm : [Ljava/lang/invoke/MethodHandle;
    //   780: iload #10
    //   782: goto -> 419
    //   785: bipush #10
    //   787: iadd
    //   788: goto -> 143
    //   791: ishr
    //   792: swap
    //   793: iconst_3
    //   794: goto -> 1193
    //   797: ishr
    //   798: swap
    //   799: bipush #12
    //   801: goto -> 1105
    //   804: isub
    //   805: goto -> 1260
    //   808: bipush #14
    //   810: goto -> 537
    //   813: iand
    //   814: iconst_4
    //   815: goto -> 797
    //   818: iand
    //   819: bipush #9
    //   821: goto -> 412
    //   824: iadd
    //   825: goto -> 310
    //   828: ldc_w 109723074
    //   831: goto -> 1170
    //   834: ldc_w 6569053
    //   837: iand
    //   838: goto -> 1239
    //   841: dup
    //   842: ldc_w 65520
    //   845: goto -> 813
    //   848: dup2
    //   849: invokevirtual charAt : (I)C
    //   852: goto -> 509
    //   855: ishl
    //   856: ior
    //   857: goto -> 949
    //   860: ixor
    //   861: goto -> 1180
    //   864: iadd
    //   865: goto -> 25
    //   868: isub
    //   869: goto -> 1303
    //   872: iand
    //   873: bipush #15
    //   875: goto -> 1012
    //   878: i2c
    //   879: goto -> 88
    //   882: ishl
    //   883: goto -> 57
    //   886: ishr
    //   887: swap
    //   888: bipush #6
    //   890: goto -> 360
    //   893: iand
    //   894: goto -> 808
    //   897: iand
    //   898: iconst_0
    //   899: goto -> 1278
    //   902: ldc_w 741089720
    //   905: goto -> 159
    //   908: dup
    //   909: iconst_0
    //   910: goto -> 1099
    //   913: ldc_w 1009575438
    //   916: goto -> 1060
    //   919: ldc_w -1117158067
    //   922: isub
    //   923: goto -> 773
    //   926: ldc_w -595675299
    //   929: goto -> 571
    //   932: ldc_w 2004717215
    //   935: goto -> 1252
    //   938: aload_2
    //   939: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   942: goto -> 391
    //   945: ixor
    //   946: goto -> 482
    //   949: bipush #103
    //   951: isub
    //   952: goto -> 41
    //   955: aaload
    //   956: goto -> 1028
    //   959: dup
    //   960: ldc_w 32768
    //   963: goto -> 872
    //   966: dup2
    //   967: invokevirtual charAt : (I)C
    //   970: goto -> 615
    //   973: iadd
    //   974: goto -> 217
    //   977: ixor
    //   978: goto -> 635
    //   981: ishl
    //   982: ior
    //   983: goto -> 425
    //   986: ldc_w 430119981
    //   989: goto -> 727
    //   992: pop2
    //   993: invokevirtual toString : ()Ljava/lang/String;
    //   996: iconst_0
    //   997: ldc ss
    //   999: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1002: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1005: astore #7
    //   1007: iload #4
    //   1009: goto -> 377
    //   1012: ishr
    //   1013: swap
    //   1014: iconst_1
    //   1015: goto -> 372
    //   1018: ldc_w 54134729
    //   1021: goto -> 926
    //   1024: ior
    //   1025: goto -> 298
    //   1028: dup
    //   1029: ifnonnull -> 749
    //   1032: goto -> 681
    //   1035: ldc_w 805369842
    //   1038: goto -> 364
    //   1041: aload_0
    //   1042: aload #7
    //   1044: aload #6
    //   1046: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1049: goto -> 749
    //   1052: iadd
    //   1053: goto -> 1249
    //   1056: dup
    //   1057: goto -> 355
    //   1060: dup_x1
    //   1061: ior
    //   1062: goto -> 345
    //   1065: dup
    //   1066: ldc 65504
    //   1068: goto -> 560
    //   1071: iadd
    //   1072: goto -> 1345
    //   1075: pop
    //   1076: goto -> 966
    //   1079: ixor
    //   1080: goto -> 1410
    //   1083: new java/lang/UnsupportedOperationException
    //   1086: dup
    //   1087: ldc_w 'Unsupported handle type!'
    //   1090: invokespecial <init> : (Ljava/lang/String;)V
    //   1093: athrow
    //   1094: ishl
    //   1095: ior
    //   1096: goto -> 383
    //   1099: iand
    //   1100: bipush #16
    //   1102: goto -> 513
    //   1105: ishl
    //   1106: ior
    //   1107: goto -> 1351
    //   1110: iand
    //   1111: bipush #13
    //   1113: goto -> 791
    //   1116: bipush #7
    //   1118: ishr
    //   1119: goto -> 731
    //   1122: dup
    //   1123: ishl
    //   1124: goto -> 1131
    //   1127: dup
    //   1128: goto -> 1340
    //   1131: ldc_w -1982750719
    //   1134: ixor
    //   1135: goto -> 677
    //   1138: dup
    //   1139: goto -> 492
    //   1142: dup
    //   1143: ldc_w 32768
    //   1146: goto -> 328
    //   1149: dup2
    //   1150: goto -> 276
    //   1153: ldc_w 9898531
    //   1156: goto -> 977
    //   1159: iconst_1
    //   1160: ior
    //   1161: goto -> 834
    //   1164: ldc_w 805369842
    //   1167: goto -> 945
    //   1170: iadd
    //   1171: goto -> 1164
    //   1174: ldc_w 410647953
    //   1177: goto -> 919
    //   1180: swap
    //   1181: aastore
    //   1182: goto -> 938
    //   1185: dup2
    //   1186: goto -> 47
    //   1189: iadd
    //   1190: goto -> 1056
    //   1193: ishl
    //   1194: ior
    //   1195: goto -> 1309
    //   1198: pop2
    //   1199: invokevirtual toString : ()Ljava/lang/String;
    //   1202: ldc ss
    //   1204: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1207: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1210: astore #6
    //   1212: aload_3
    //   1213: iconst_3
    //   1214: aaload
    //   1215: checkcast java/lang/String
    //   1218: new java/lang/StringBuilder
    //   1221: dup
    //   1222: dup2_x1
    //   1223: pop2
    //   1224: invokespecial <init> : (Ljava/lang/String;)V
    //   1227: ldc_w 2091335444
    //   1230: goto -> 1174
    //   1233: ldc_w -1133578673
    //   1236: goto -> 529
    //   1239: iadd
    //   1240: goto -> 150
    //   1243: ishr
    //   1244: swap
    //   1245: iconst_2
    //   1246: goto -> 882
    //   1249: goto -> 549
    //   1252: isub
    //   1253: goto -> 186
    //   1256: iadd
    //   1257: goto -> 1035
    //   1260: ldc_w 1964398963
    //   1263: goto -> 824
    //   1266: ishr
    //   1267: swap
    //   1268: iconst_1
    //   1269: goto -> 83
    //   1272: sipush #172
    //   1275: goto -> 739
    //   1278: ishr
    //   1279: swap
    //   1280: bipush #16
    //   1282: goto -> 1328
    //   1285: isub
    //   1286: goto -> 368
    //   1289: iadd
    //   1290: goto -> 1153
    //   1293: sipush #203
    //   1296: goto -> 533
    //   1299: ixor
    //   1300: goto -> 743
    //   1303: ldc_w 992320268
    //   1306: goto -> 864
    //   1309: dup
    //   1310: ldc 64512
    //   1312: goto -> 503
    //   1315: bipush #17
    //   1317: iadd
    //   1318: goto -> 523
    //   1321: ishr
    //   1322: swap
    //   1323: bipush #11
    //   1325: goto -> 3
    //   1328: ishl
    //   1329: ior
    //   1330: goto -> 959
    //   1333: dup
    //   1334: ldc_w 65024
    //   1337: goto -> 818
    //   1340: ldc 64512
    //   1342: goto -> 583
    //   1345: ldc_w 1718328210
    //   1348: goto -> 765
    //   1351: sipush #228
    //   1354: iadd
    //   1355: goto -> 908
    //   1358: ldc_w 1535331573
    //   1361: goto -> 1289
    //   1364: iand
    //   1365: iconst_2
    //   1366: goto -> 714
    //   1369: ldc_w 440033830
    //   1372: goto -> 100
    //   1375: iand
    //   1376: goto -> 401
    //   1379: pop
    //   1380: goto -> 1018
    //   1383: pop2
    //   1384: invokevirtual toString : ()Ljava/lang/String;
    //   1387: astore #5
    //   1389: aload_3
    //   1390: iconst_2
    //   1391: aaload
    //   1392: checkcast java/lang/String
    //   1395: new java/lang/StringBuilder
    //   1398: dup
    //   1399: dup2_x1
    //   1400: pop2
    //   1401: invokespecial <init> : (Ljava/lang/String;)V
    //   1404: ldc_w -1136503217
    //   1407: goto -> 913
    //   1410: ldc_w 1198243475
    //   1413: goto -> 268
    //   1416: dup
    //   1417: goto -> 606
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 975
    //   3: ldc_w 1529633573
    //   6: goto -> 1084
    //   9: ior
    //   10: goto -> 426
    //   13: ldc_w 61440
    //   16: goto -> 136
    //   19: iconst_1
    //   20: ior
    //   21: goto -> 54
    //   24: iconst_0
    //   25: istore #11
    //   27: aload_3
    //   28: iconst_4
    //   29: aaload
    //   30: checkcast java/lang/Integer
    //   33: invokevirtual intValue : ()I
    //   36: istore #10
    //   38: goto -> 1032
    //   41: dup2
    //   42: invokevirtual charAt : (I)C
    //   45: goto -> 479
    //   48: ldc_w 611244981
    //   51: goto -> 112
    //   54: ldc_w 17564417
    //   57: iand
    //   58: goto -> 1345
    //   61: pop2
    //   62: invokevirtual toString : ()Ljava/lang/String;
    //   65: iconst_0
    //   66: ldc ss
    //   68: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   71: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   74: astore #6
    //   76: aload_3
    //   77: iconst_3
    //   78: aaload
    //   79: checkcast java/lang/String
    //   82: new java/lang/StringBuilder
    //   85: dup
    //   86: dup2_x1
    //   87: pop2
    //   88: invokespecial <init> : (Ljava/lang/String;)V
    //   91: ldc_w 280432961
    //   94: goto -> 420
    //   97: ldc_w 649020604
    //   100: goto -> 1247
    //   103: ishl
    //   104: ior
    //   105: goto -> 551
    //   108: iconst_0
    //   109: goto -> 982
    //   112: ixor
    //   113: goto -> 668
    //   116: iconst_1
    //   117: ior
    //   118: goto -> 765
    //   121: ishl
    //   122: ior
    //   123: goto -> 1321
    //   126: ior
    //   127: goto -> 159
    //   130: ldc_w 831138705
    //   133: goto -> 816
    //   136: iand
    //   137: goto -> 811
    //   140: ixor
    //   141: goto -> 1188
    //   144: iand
    //   145: iconst_2
    //   146: goto -> 456
    //   149: ixor
    //   150: goto -> 885
    //   153: ldc_w 1923579905
    //   156: goto -> 1255
    //   159: bipush #77
    //   161: goto -> 1151
    //   164: isub
    //   165: goto -> 530
    //   168: dup
    //   169: ldc_w 63488
    //   172: goto -> 430
    //   175: swap
    //   176: dup
    //   177: invokevirtual length : ()I
    //   180: swap
    //   181: dup_x2
    //   182: pop
    //   183: goto -> 583
    //   186: lookupswitch default -> 328, 41042328 -> 840, 225587996 -> 1369, 956525660 -> 540, 1602081788 -> 1299
    //   228: ishl
    //   229: goto -> 836
    //   232: ixor
    //   233: goto -> 186
    //   236: iadd
    //   237: goto -> 785
    //   240: ldc_w 1367257797
    //   243: goto -> 579
    //   246: ishl
    //   247: ior
    //   248: goto -> 860
    //   251: ixor
    //   252: goto -> 1220
    //   255: sipush #190
    //   258: goto -> 722
    //   261: isub
    //   262: goto -> 1155
    //   265: iand
    //   266: bipush #11
    //   268: goto -> 1050
    //   271: iadd
    //   272: goto -> 658
    //   275: ixor
    //   276: goto -> 801
    //   279: bipush #6
    //   281: goto -> 343
    //   284: ldc_w -328470600
    //   287: goto -> 401
    //   290: ldc_w 1606538047
    //   293: goto -> 365
    //   296: sipush #131
    //   299: iadd
    //   300: goto -> 472
    //   303: if_icmpge -> 916
    //   306: goto -> 468
    //   309: dup
    //   310: ldc 65504
    //   312: goto -> 647
    //   315: goto -> 175
    //   318: isub
    //   319: goto -> 702
    //   322: bipush #94
    //   324: ixor
    //   325: goto -> 296
    //   328: new java/lang/UnsupportedOperationException
    //   331: dup
    //   332: ldc_w 'Unsupported handle type!'
    //   335: invokespecial <init> : (Ljava/lang/String;)V
    //   338: athrow
    //   339: ixor
    //   340: goto -> 625
    //   343: ishr
    //   344: swap
    //   345: bipush #10
    //   347: goto -> 749
    //   350: ldc_w 2041597318
    //   353: goto -> 275
    //   356: ishl
    //   357: ior
    //   358: goto -> 442
    //   361: ixor
    //   362: goto -> 350
    //   365: iadd
    //   366: goto -> 1305
    //   369: aload_3
    //   370: iconst_0
    //   371: aaload
    //   372: checkcast java/lang/Integer
    //   375: invokevirtual intValue : ()I
    //   378: istore #4
    //   380: aload_3
    //   381: iconst_1
    //   382: aaload
    //   383: checkcast java/lang/String
    //   386: new java/lang/StringBuilder
    //   389: dup
    //   390: dup2_x1
    //   391: pop2
    //   392: invokespecial <init> : (Ljava/lang/String;)V
    //   395: ldc_w -1254916625
    //   398: goto -> 1311
    //   401: ldc_w 1921292709
    //   404: ior
    //   405: goto -> 116
    //   408: iand
    //   409: bipush #15
    //   411: goto -> 726
    //   414: ldc_w 1810163023
    //   417: goto -> 1283
    //   420: ldc_w 1111730269
    //   423: goto -> 1028
    //   426: i2c
    //   427: goto -> 684
    //   430: iand
    //   431: bipush #11
    //   433: goto -> 772
    //   436: ldc_w 1873683235
    //   439: goto -> 875
    //   442: sipush #210
    //   445: iadd
    //   446: goto -> 168
    //   449: swap
    //   450: iconst_3
    //   451: ishl
    //   452: ior
    //   453: goto -> 1353
    //   456: ishr
    //   457: swap
    //   458: bipush #14
    //   460: goto -> 103
    //   463: bipush #93
    //   465: goto -> 261
    //   468: pop
    //   469: goto -> 41
    //   472: dup
    //   473: ldc_w 65528
    //   476: goto -> 635
    //   479: sipush #198
    //   482: ixor
    //   483: goto -> 463
    //   486: iand
    //   487: bipush #11
    //   489: goto -> 906
    //   492: iload #11
    //   494: ifeq -> 1040
    //   497: goto -> 882
    //   500: ishl
    //   501: ior
    //   502: goto -> 943
    //   505: ldc_w 1250991696
    //   508: goto -> 521
    //   511: ixor
    //   512: goto -> 1328
    //   515: iand
    //   516: bipush #9
    //   518: goto -> 1071
    //   521: ixor
    //   522: goto -> 732
    //   525: ishl
    //   526: ior
    //   527: goto -> 986
    //   530: ldc_w 1109799592
    //   533: goto -> 575
    //   536: ixor
    //   537: goto -> 1270
    //   540: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   543: goto -> 492
    //   546: iand
    //   547: iconst_3
    //   548: goto -> 1102
    //   551: sipush #244
    //   554: ixor
    //   555: goto -> 738
    //   558: isub
    //   559: goto -> 48
    //   562: bipush #36
    //   564: ixor
    //   565: goto -> 309
    //   568: dup
    //   569: ifnonnull -> 492
    //   572: goto -> 846
    //   575: iadd
    //   576: goto -> 850
    //   579: iadd
    //   580: goto -> 97
    //   583: dup2
    //   584: goto -> 303
    //   587: iand
    //   588: goto -> 279
    //   591: ishl
    //   592: ior
    //   593: goto -> 1237
    //   596: dup
    //   597: ldc_w 65528
    //   600: goto -> 546
    //   603: ixor
    //   604: goto -> 652
    //   607: i2c
    //   608: goto -> 1113
    //   611: pop
    //   612: goto -> 753
    //   615: pop
    //   616: goto -> 284
    //   619: ldc_w 1314819710
    //   622: goto -> 950
    //   625: ldc_w 852027607
    //   628: goto -> 631
    //   631: ixor
    //   632: goto -> 1065
    //   635: iand
    //   636: iconst_3
    //   637: goto -> 640
    //   640: ishr
    //   641: swap
    //   642: bipush #13
    //   644: goto -> 121
    //   647: iand
    //   648: iconst_5
    //   649: goto -> 778
    //   652: ldc_w 2041597318
    //   655: goto -> 536
    //   658: ldc_w 12829602
    //   661: goto -> 603
    //   664: ixor
    //   665: goto -> 130
    //   668: ldc_w 1587040638
    //   671: goto -> 232
    //   674: goto -> 1396
    //   677: dup2
    //   678: invokevirtual charAt : (I)C
    //   681: goto -> 971
    //   684: dup
    //   685: dup2_x2
    //   686: pop2
    //   687: dup2_x2
    //   688: dup2_x1
    //   689: pop2
    //   690: invokevirtual setCharAt : (IC)V
    //   693: goto -> 1098
    //   696: bipush #13
    //   698: ishr
    //   699: goto -> 449
    //   702: dup
    //   703: goto -> 1088
    //   706: iand
    //   707: bipush #10
    //   709: goto -> 1201
    //   712: dup
    //   713: goto -> 13
    //   716: ldc_w 1109799592
    //   719: goto -> 745
    //   722: iadd
    //   723: goto -> 1130
    //   726: ishr
    //   727: swap
    //   728: iconst_1
    //   729: goto -> 591
    //   732: ldc_w 78537434
    //   735: goto -> 664
    //   738: sipush #206
    //   741: iadd
    //   742: goto -> 1275
    //   745: iadd
    //   746: goto -> 619
    //   749: ishl
    //   750: goto -> 126
    //   753: dup2
    //   754: invokevirtual charAt : (I)C
    //   757: goto -> 562
    //   760: ishl
    //   761: ior
    //   762: goto -> 1194
    //   765: ldc_w 1048579
    //   768: iand
    //   769: goto -> 1016
    //   772: ishr
    //   773: swap
    //   774: iconst_5
    //   775: goto -> 1056
    //   778: ishr
    //   779: swap
    //   780: bipush #11
    //   782: goto -> 760
    //   785: ldc_w 649020604
    //   788: goto -> 1024
    //   791: astore_0
    //   792: new java/lang/invoke/MutableCallSite
    //   795: dup
    //   796: aload_0
    //   797: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   800: areturn
    //   801: aaload
    //   802: goto -> 568
    //   805: ldc_w -1534619808
    //   808: goto -> 251
    //   811: bipush #12
    //   813: goto -> 1334
    //   816: isub
    //   817: goto -> 716
    //   820: ldc_w 1367257797
    //   823: goto -> 236
    //   826: ishr
    //   827: swap
    //   828: iconst_1
    //   829: goto -> 228
    //   832: ixor
    //   833: goto -> 1375
    //   836: ior
    //   837: goto -> 712
    //   840: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   843: goto -> 492
    //   846: pop
    //   847: goto -> 1387
    //   850: ldc_w 1314819710
    //   853: goto -> 856
    //   856: ixor
    //   857: goto -> 240
    //   860: sipush #202
    //   863: ixor
    //   864: goto -> 596
    //   867: pop
    //   868: goto -> 436
    //   871: iadd
    //   872: goto -> 1390
    //   875: ldc_w -2092759717
    //   878: iadd
    //   879: goto -> 19
    //   882: goto -> 992
    //   885: ldc_w 1488470167
    //   888: goto -> 912
    //   891: bipush #15
    //   893: goto -> 826
    //   896: nop
    //   897: nop
    //   898: nop
    //   899: nop
    //   900: nop
    //   901: athrow
    //   902: ishl
    //   903: goto -> 153
    //   906: ishr
    //   907: swap
    //   908: iconst_5
    //   909: goto -> 1340
    //   912: ixor
    //   913: goto -> 175
    //   916: pop2
    //   917: invokevirtual toString : ()Ljava/lang/String;
    //   920: astore #5
    //   922: aload_3
    //   923: iconst_2
    //   924: aaload
    //   925: checkcast java/lang/String
    //   928: new java/lang/StringBuilder
    //   931: dup
    //   932: dup2_x1
    //   933: pop2
    //   934: invokespecial <init> : (Ljava/lang/String;)V
    //   937: ldc_w 220478587
    //   940: goto -> 3
    //   943: dup
    //   944: ldc_w 65532
    //   947: goto -> 144
    //   950: ixor
    //   951: goto -> 820
    //   954: iand
    //   955: goto -> 891
    //   958: dup
    //   959: ldc_w 63488
    //   962: goto -> 486
    //   965: ldc_w 201327648
    //   968: goto -> 1279
    //   971: dup
    //   972: goto -> 1078
    //   975: goto -> 24
    //   978: iadd
    //   979: goto -> 315
    //   982: ior
    //   983: goto -> 965
    //   986: dup
    //   987: ldc 64512
    //   989: goto -> 706
    //   992: aload_2
    //   993: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   996: goto -> 791
    //   999: ldc_w 1606538047
    //   1002: goto -> 271
    //   1005: dup
    //   1006: ldc_w 32768
    //   1009: goto -> 408
    //   1012: iadd
    //   1013: goto -> 255
    //   1016: iadd
    //   1017: goto -> 674
    //   1020: ixor
    //   1021: goto -> 1231
    //   1024: isub
    //   1025: goto -> 290
    //   1028: ior
    //   1029: goto -> 108
    //   1032: getstatic ss.wcm : [Ljava/lang/invoke/MethodHandle;
    //   1035: iload #10
    //   1037: goto -> 505
    //   1040: dup
    //   1041: getstatic ss.wcm : [Ljava/lang/invoke/MethodHandle;
    //   1044: swap
    //   1045: iload #10
    //   1047: goto -> 1135
    //   1050: ishr
    //   1051: swap
    //   1052: iconst_5
    //   1053: goto -> 525
    //   1056: ishl
    //   1057: ior
    //   1058: goto -> 607
    //   1061: ishl
    //   1062: goto -> 9
    //   1065: ldc_w 1231863237
    //   1068: goto -> 1020
    //   1071: ishr
    //   1072: swap
    //   1073: bipush #7
    //   1075: goto -> 500
    //   1078: ldc 57344
    //   1080: iand
    //   1081: goto -> 696
    //   1084: ishl
    //   1085: goto -> 805
    //   1088: ldc_w 32768
    //   1091: goto -> 954
    //   1094: dup2
    //   1095: goto -> 1293
    //   1098: pop
    //   1099: goto -> 414
    //   1102: ishr
    //   1103: swap
    //   1104: bipush #13
    //   1106: goto -> 356
    //   1109: dup
    //   1110: goto -> 1259
    //   1113: dup
    //   1114: dup2_x2
    //   1115: pop2
    //   1116: dup2_x2
    //   1117: dup2_x1
    //   1118: pop2
    //   1119: invokevirtual setCharAt : (IC)V
    //   1122: goto -> 867
    //   1125: ldc 65472
    //   1127: goto -> 587
    //   1130: bipush #63
    //   1132: goto -> 1349
    //   1135: ldc_w 1250991696
    //   1138: goto -> 511
    //   1141: sipush #141
    //   1144: goto -> 318
    //   1147: ixor
    //   1148: goto -> 1208
    //   1151: ixor
    //   1152: goto -> 1381
    //   1155: dup
    //   1156: goto -> 1125
    //   1159: pop2
    //   1160: invokevirtual toString : ()Ljava/lang/String;
    //   1163: ldc ss
    //   1165: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1168: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1171: invokevirtual returnType : ()Ljava/lang/Class;
    //   1174: astore #7
    //   1176: aload_0
    //   1177: aload #6
    //   1179: aload #5
    //   1181: aload #7
    //   1183: iload #4
    //   1185: goto -> 1214
    //   1188: ldc_w 129341292
    //   1191: goto -> 558
    //   1194: sipush #238
    //   1197: ixor
    //   1198: goto -> 1005
    //   1201: ishr
    //   1202: swap
    //   1203: bipush #6
    //   1205: goto -> 246
    //   1208: ldc_w 831138705
    //   1211: goto -> 164
    //   1214: ldc_w 402724121
    //   1217: goto -> 1317
    //   1220: swap
    //   1221: dup
    //   1222: invokevirtual length : ()I
    //   1225: swap
    //   1226: dup_x2
    //   1227: pop
    //   1228: goto -> 1094
    //   1231: ldc_w 182686008
    //   1234: goto -> 140
    //   1237: dup
    //   1238: ldc_w 63488
    //   1241: goto -> 265
    //   1244: goto -> 1220
    //   1247: isub
    //   1248: goto -> 999
    //   1251: dup2
    //   1252: goto -> 1287
    //   1255: ixor
    //   1256: goto -> 978
    //   1259: dup2_x2
    //   1260: pop2
    //   1261: dup2_x2
    //   1262: dup2_x1
    //   1263: pop2
    //   1264: invokevirtual setCharAt : (IC)V
    //   1267: goto -> 615
    //   1270: swap
    //   1271: aastore
    //   1272: goto -> 992
    //   1275: i2c
    //   1276: goto -> 1109
    //   1279: iand
    //   1280: goto -> 1396
    //   1283: dup
    //   1284: goto -> 902
    //   1287: if_icmpge -> 1159
    //   1290: goto -> 1365
    //   1293: if_icmpge -> 61
    //   1296: goto -> 611
    //   1299: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1302: goto -> 492
    //   1305: ldc_w 12829602
    //   1308: goto -> 361
    //   1311: ldc_w -309641864
    //   1314: goto -> 149
    //   1317: ixor
    //   1318: goto -> 1359
    //   1321: dup
    //   1322: ldc_w 65024
    //   1325: goto -> 515
    //   1328: ldc_w 78537434
    //   1331: goto -> 1147
    //   1334: ishr
    //   1335: swap
    //   1336: iconst_4
    //   1337: goto -> 1061
    //   1340: ishl
    //   1341: ior
    //   1342: goto -> 322
    //   1345: iadd
    //   1346: goto -> 1244
    //   1349: iadd
    //   1350: goto -> 1141
    //   1353: bipush #78
    //   1355: isub
    //   1356: goto -> 958
    //   1359: ldc_w 251738423
    //   1362: goto -> 871
    //   1365: pop
    //   1366: goto -> 677
    //   1369: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   1372: goto -> 492
    //   1375: ldc_w 2083102690
    //   1378: goto -> 339
    //   1381: sipush #173
    //   1384: goto -> 1012
    //   1387: goto -> 369
    //   1390: ldc_w 732369316
    //   1393: goto -> 832
    //   1396: swap
    //   1397: dup
    //   1398: invokevirtual length : ()I
    //   1401: swap
    //   1402: dup_x2
    //   1403: pop
    //   1404: goto -> 1251
  }
  
  public static native void guard();
  
  static {
    Loader.init(ss.class);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ss.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */