import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.minecraft.class_11908;
import net.minecraft.class_11909;

public class lt extends wj {
  public gr knf;
  
  public mo mr;
  
  public int loi = 13;
  
  public float ce = 3.0F;
  
  public pw aet;
  
  public pw yq;
  
  public pw wsl;
  
  public pw ajn;
  
  public float lb = 0.002F;
  
  public float yf;
  
  public static final MethodHandle[] thl = new MethodHandle[(0x1D0039D & 0x1D0039D | 0x6C) & 0x2C2C786E];
  
  public lt(mb parammb, gr paramgr, mo parammo, int paramInt) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: aload_1
    //   8: aload_2
    //   9: iload #4
    //   11: invokespecial <init> : (Lmb;Lqee;I)V
    //   14: aload_0
    //   15: bipush #13
    //   17: putfield loi : I
    //   20: aload_0
    //   21: ldc 3.0
    //   23: putfield ce : F
    //   26: aload_0
    //   27: bipush #100
    //   29: bipush #100
    //   31: bipush #110
    //   33: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   38: checkcast pw
    //   41: putfield aet : Lpw;
    //   44: aload_0
    //   45: bipush #40
    //   47: bipush #40
    //   49: bipush #45
    //   51: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   56: checkcast pw
    //   59: putfield yq : Lpw;
    //   62: aload_0
    //   63: bipush #30
    //   65: bipush #30
    //   67: bipush #35
    //   69: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   74: checkcast pw
    //   77: putfield wsl : Lpw;
    //   80: aload_0
    //   81: bipush #60
    //   83: bipush #60
    //   85: bipush #65
    //   87: <illegal opcode> JNT : (III)Ljava/lang/Object;
    //   92: checkcast pw
    //   95: putfield ajn : Lpw;
    //   98: aload_0
    //   99: ldc 0.002
    //   101: putfield lb : F
    //   104: aload_0
    //   105: fconst_0
    //   106: putfield yf : F
    //   109: aload_0
    //   110: aload_2
    //   111: putfield knf : Lgr;
    //   114: aload_0
    //   115: aload_3
    //   116: putfield mr : Lmo;
    //   119: aload_0
    //   120: aload_2
    //   121: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   126: ifeq -> 133
    //   129: fconst_1
    //   130: goto -> 137
    //   133: fconst_0
    //   134: goto -> 137
    //   137: putfield yf : F
    //   140: return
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
    //   24: ifeq -> 31
    //   27: fconst_1
    //   28: goto -> 35
    //   31: fconst_0
    //   32: goto -> 35
    //   35: fstore #6
    //   37: aload_0
    //   38: aload_0
    //   39: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   44: f2d
    //   45: fload #6
    //   47: f2d
    //   48: ldc2_w 0.0020000000949949026
    //   51: fload #5
    //   53: f2d
    //   54: <illegal opcode> JNT : (DDDD)D
    //   59: d2f
    //   60: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   65: aload_0
    //   66: aload_0
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   72: f2d
    //   73: dconst_0
    //   74: dconst_1
    //   75: <illegal opcode> JNT : (DDD)D
    //   80: d2f
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   86: aload_0
    //   87: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   92: aload_0
    //   93: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   98: iadd
    //   99: aload_0
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   105: iadd
    //   106: aload_0
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   112: iconst_2
    //   113: idiv
    //   114: iadd
    //   115: bipush #6
    //   117: isub
    //   118: istore #7
    //   120: aload_1
    //   121: aload_0
    //   122: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   132: aload_0
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   138: bipush #27
    //   140: iadd
    //   141: i2d
    //   142: iload #7
    //   144: i2d
    //   145: <illegal opcode> JNT : ()Lpw;
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   155: pop2
    //   156: aload_0
    //   157: aload_1
    //   158: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   163: aload_0
    //   164: aload_1
    //   165: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   170: return
  }
  
  public void txq(mv parammv) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   12: bipush #8
    //   14: iadd
    //   15: istore_2
    //   16: aload_0
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   22: aload_0
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   28: iadd
    //   29: aload_0
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   35: iadd
    //   36: aload_0
    //   37: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   42: iconst_2
    //   43: idiv
    //   44: iadd
    //   45: bipush #6
    //   47: isub
    //   48: istore_3
    //   49: aload_1
    //   50: aload_0
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   56: iload_2
    //   57: i2d
    //   58: iload_3
    //   59: i2d
    //   60: iload_2
    //   61: bipush #13
    //   63: iadd
    //   64: i2d
    //   65: iload_3
    //   66: bipush #13
    //   68: iadd
    //   69: i2d
    //   70: ldc2_w 3.0
    //   73: ldc2_w 3.0
    //   76: ldc2_w 3.0
    //   79: ldc2_w 3.0
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   87: aload_1
    //   88: aload_0
    //   89: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   94: iload_2
    //   95: iconst_1
    //   96: iadd
    //   97: i2d
    //   98: iload_3
    //   99: iconst_1
    //   100: iadd
    //   101: i2d
    //   102: iload_2
    //   103: bipush #13
    //   105: iadd
    //   106: iconst_1
    //   107: isub
    //   108: i2d
    //   109: iload_3
    //   110: bipush #13
    //   112: iadd
    //   113: iconst_1
    //   114: isub
    //   115: i2d
    //   116: ldc2_w 2.5
    //   119: ldc2_w 2.5
    //   122: ldc2_w 2.5
    //   125: ldc2_w 2.5
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDD)V
    //   133: aload_0
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;)F
    //   139: ldc_w 0.01
    //   142: fcmpl
    //   143: ifle -> 417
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
    //   307: ifle -> 417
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
    //   414: goto -> 417
    //   417: return
  }
  
  public void qzd(mv parammv) {
    // Byte code:
    //   0: goto -> 285
    //   3: ldc_w -1810829274
    //   6: ldc_w -1707371615
    //   9: swap
    //   10: iand
    //   11: ldc_w 1216621278
    //   14: ior
    //   15: ldc_w 1575381982
    //   18: iand
    //   19: istore #7
    //   21: goto -> 44
    //   24: ldc_w -723322078
    //   27: ldc_w -99606766
    //   30: iadd
    //   31: ldc_w 923198853
    //   34: ior
    //   35: ldc_w 925296583
    //   38: iand
    //   39: istore #7
    //   41: goto -> 44
    //   44: iload #7
    //   46: ldc_w 256899663
    //   49: iadd
    //   50: ldc_w 1569741542
    //   53: iadd
    //   54: ldc_w 826866685
    //   57: ixor
    //   58: ldc_w 2035094042
    //   61: ixor
    //   62: ldc_w 202322399
    //   65: iadd
    //   66: ldc_w 1636720025
    //   69: isub
    //   70: lookupswitch default -> 284, -1769756253 -> 284, 937573946 -> 293
    //   96: bipush #22
    //   98: istore_2
    //   99: aload_0
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   105: aload_0
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   111: iadd
    //   112: iload_2
    //   113: isub
    //   114: bipush #8
    //   116: isub
    //   117: istore_3
    //   118: aload_0
    //   119: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   124: aload_0
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   130: iadd
    //   131: aload_0
    //   132: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   137: iadd
    //   138: aload_0
    //   139: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   144: iconst_2
    //   145: idiv
    //   146: iadd
    //   147: istore #4
    //   149: iload #4
    //   151: iload_2
    //   152: iconst_2
    //   153: idiv
    //   154: isub
    //   155: istore #5
    //   157: aload_1
    //   158: aload_0
    //   159: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   164: iload_3
    //   165: i2d
    //   166: iload #5
    //   168: i2d
    //   169: iload_3
    //   170: iload_2
    //   171: iadd
    //   172: i2d
    //   173: iload #5
    //   175: iload_2
    //   176: iadd
    //   177: i2d
    //   178: ldc2_w 6.0
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDD)V
    //   186: aload_1
    //   187: aload_0
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;)Lpw;
    //   193: iload_3
    //   194: i2d
    //   195: iload #5
    //   197: i2d
    //   198: iload_3
    //   199: iload_2
    //   200: iadd
    //   201: i2d
    //   202: iload #5
    //   204: iload_2
    //   205: iadd
    //   206: i2d
    //   207: ldc2_w 6.0
    //   210: ldc2_w 6.0
    //   213: ldc2_w 6.0
    //   216: ldc2_w 6.0
    //   219: dconst_1
    //   220: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDDDDDDDD)V
    //   225: aload_0
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;)Lmo;
    //   231: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   236: astore #6
    //   238: aload #6
    //   240: ifnull -> 3
    //   243: aload #6
    //   245: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   250: if_acmpeq -> 3
    //   253: aload_1
    //   254: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_332;
    //   259: aload #6
    //   261: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   266: checkcast net/minecraft/class_1799
    //   269: iload_3
    //   270: iconst_3
    //   271: iadd
    //   272: iload #5
    //   274: iconst_3
    //   275: iadd
    //   276: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;II)V
    //   281: goto -> 24
    //   284: return
    //   285: ldc_w -737500679
    //   288: istore #7
    //   290: goto -> 96
    //   293: aload_1
    //   294: ldc_w '?'
    //   297: iload_3
    //   298: iload_2
    //   299: iconst_2
    //   300: idiv
    //   301: iadd
    //   302: iconst_3
    //   303: isub
    //   304: i2d
    //   305: iload #5
    //   307: iconst_4
    //   308: iadd
    //   309: i2d
    //   310: sipush #150
    //   313: sipush #150
    //   316: sipush #150
    //   319: sipush #200
    //   322: <illegal opcode> JNT : (IIII)Ljava/lang/Object;
    //   327: checkcast pw
    //   330: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;)D
    //   335: pop2
    //   336: goto -> 24
  }
  
  public boolean ibh(double paramDouble1, double paramDouble2) {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: bipush #22
    //   8: istore #5
    //   10: aload_0
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   16: aload_0
    //   17: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   22: iadd
    //   23: iload #5
    //   25: isub
    //   26: bipush #8
    //   28: isub
    //   29: istore #6
    //   31: aload_0
    //   32: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   37: aload_0
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   43: iadd
    //   44: aload_0
    //   45: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   50: iadd
    //   51: aload_0
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   57: iconst_2
    //   58: idiv
    //   59: iadd
    //   60: istore #7
    //   62: iload #7
    //   64: iload #5
    //   66: iconst_2
    //   67: idiv
    //   68: isub
    //   69: istore #8
    //   71: dload_1
    //   72: iload #6
    //   74: i2d
    //   75: dcmpl
    //   76: iflt -> 114
    //   79: dload_1
    //   80: iload #6
    //   82: iload #5
    //   84: iadd
    //   85: i2d
    //   86: dcmpg
    //   87: ifgt -> 114
    //   90: dload_3
    //   91: iload #8
    //   93: i2d
    //   94: dcmpl
    //   95: iflt -> 114
    //   98: dload_3
    //   99: iload #8
    //   101: iload #5
    //   103: iadd
    //   104: i2d
    //   105: dcmpg
    //   106: ifgt -> 114
    //   109: iconst_1
    //   110: goto -> 113
    //   113: ireturn
    //   114: iconst_0
    //   115: goto -> 113
  }
  
  public void yz(class_11908 paramclass_11908) {
    // Byte code:
    //   0: goto -> 11
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   10: return
    //   11: goto -> 14
    //   14: aload_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   20: ifeq -> 3
    //   23: aload_0
    //   24: <illegal opcode> JNT : (Ljava/lang/Object;)Lmb;
    //   29: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   34: ifeq -> 3
    //   37: aload_1
    //   38: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   43: sipush #259
    //   46: if_icmpne -> 3
    //   49: aload_0
    //   50: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   55: aload_0
    //   56: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   71: goto -> 3
  }
  
  public void yr(class_11909 paramclass_11909, boolean paramBoolean) {
    // Byte code:
    //   0: goto -> 169
    //   3: aload_0
    //   4: aload_1
    //   5: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   10: aload_1
    //   11: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   16: <illegal opcode> JNT : (Ljava/lang/Object;DD)Z
    //   21: ifeq -> 176
    //   24: aload_1
    //   25: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   30: ifne -> 176
    //   33: aload_0
    //   34: aload_1
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   40: aload_1
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   46: <illegal opcode> JNT : (Ljava/lang/Object;DD)Z
    //   51: ifeq -> 154
    //   54: aload_0
    //   55: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   60: aload_0
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)Lmo;
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   76: goto -> 176
    //   79: aload_0
    //   80: aload_1
    //   81: iload_2
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   87: return
    //   88: iload_3
    //   89: ldc_w 787432291
    //   92: iadd
    //   93: ldc_w 2089351612
    //   96: ixor
    //   97: ldc_w 506901281
    //   100: iadd
    //   101: ldc_w 539830975
    //   104: isub
    //   105: ldc_w 1867607130
    //   108: ixor
    //   109: ldc_w 1939817601
    //   112: iadd
    //   113: lookupswitch default -> 140, -1392145297 -> 140, -426416030 -> 79
    //   140: aload_0
    //   141: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   146: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   151: goto -> 176
    //   154: ldc_w 2091038589
    //   157: dup
    //   158: dup_x1
    //   159: ishl
    //   160: iadd
    //   161: ldc_w -384524042
    //   164: ixor
    //   165: istore_3
    //   166: goto -> 88
    //   169: ldc_w -711214076
    //   172: istore_3
    //   173: goto -> 3
    //   176: ldc_w 1697784904
    //   179: ldc_w -593716176
    //   182: ior
    //   183: ldc_w -912570374
    //   186: ixor
    //   187: istore_3
    //   188: goto -> 88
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
    //   21: ifeq -> 34
    //   24: fconst_1
    //   25: goto -> 28
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;F)V
    //   33: return
    //   34: fconst_0
    //   35: goto -> 28
    //   38: goto -> 3
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1188
    //   3: pop2
    //   4: invokevirtual toString : ()Ljava/lang/String;
    //   7: astore #5
    //   9: aload_3
    //   10: iconst_2
    //   11: aaload
    //   12: checkcast java/lang/String
    //   15: new java/lang/StringBuilder
    //   18: dup
    //   19: dup2_x1
    //   20: pop2
    //   21: invokespecial <init> : (Ljava/lang/String;)V
    //   24: ldc_w 432114998
    //   27: goto -> 862
    //   30: ldc_w 262199448
    //   33: goto -> 1037
    //   36: goto -> 120
    //   39: isub
    //   40: goto -> 935
    //   43: isub
    //   44: goto -> 147
    //   47: i2c
    //   48: goto -> 408
    //   51: dup
    //   52: goto -> 141
    //   55: iushr
    //   56: goto -> 1027
    //   59: isub
    //   60: goto -> 135
    //   63: ldc_w -1605868975
    //   66: goto -> 296
    //   69: iand
    //   70: bipush #15
    //   72: goto -> 1334
    //   75: aload_0
    //   76: aload #7
    //   78: aload #5
    //   80: aload #6
    //   82: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   85: goto -> 619
    //   88: aload_3
    //   89: iconst_0
    //   90: aaload
    //   91: checkcast java/lang/Integer
    //   94: invokevirtual intValue : ()I
    //   97: istore #4
    //   99: aload_3
    //   100: iconst_1
    //   101: aaload
    //   102: checkcast java/lang/String
    //   105: new java/lang/StringBuilder
    //   108: dup
    //   109: dup2_x1
    //   110: pop2
    //   111: invokespecial <init> : (Ljava/lang/String;)V
    //   114: ldc_w -1997702797
    //   117: goto -> 286
    //   120: swap
    //   121: dup
    //   122: invokevirtual length : ()I
    //   125: swap
    //   126: dup_x2
    //   127: pop
    //   128: goto -> 453
    //   131: pop
    //   132: goto -> 527
    //   135: ldc_w 1586351869
    //   138: goto -> 601
    //   141: ldc_w 65528
    //   144: goto -> 931
    //   147: ldc_w 745242837
    //   150: goto -> 1184
    //   153: ldc_w 638191952
    //   156: goto -> 810
    //   159: new java/lang/UnsupportedOperationException
    //   162: dup
    //   163: ldc_w 'Unsupported handle type!'
    //   166: invokespecial <init> : (Ljava/lang/String;)V
    //   169: athrow
    //   170: ishr
    //   171: swap
    //   172: bipush #16
    //   174: goto -> 1391
    //   177: iadd
    //   178: goto -> 1228
    //   181: ixor
    //   182: goto -> 355
    //   185: isub
    //   186: goto -> 51
    //   189: ishl
    //   190: ior
    //   191: goto -> 382
    //   194: swap
    //   195: dup
    //   196: invokevirtual length : ()I
    //   199: swap
    //   200: dup_x2
    //   201: pop
    //   202: goto -> 828
    //   205: bipush #81
    //   207: goto -> 262
    //   210: ixor
    //   211: goto -> 1350
    //   214: sipush #186
    //   217: goto -> 185
    //   220: ldc_w -1809657491
    //   223: goto -> 412
    //   226: ldc_w 1036011194
    //   229: goto -> 1380
    //   232: ishr
    //   233: swap
    //   234: iconst_1
    //   235: goto -> 1051
    //   238: ldc_w -634870703
    //   241: goto -> 436
    //   244: ldc_w 1108362753
    //   247: iand
    //   248: goto -> 641
    //   251: sipush #227
    //   254: iadd
    //   255: goto -> 1095
    //   258: iand
    //   259: goto -> 194
    //   262: ixor
    //   263: goto -> 740
    //   266: ishl
    //   267: ior
    //   268: goto -> 822
    //   271: isub
    //   272: goto -> 1128
    //   275: aload_0
    //   276: aload #7
    //   278: aload #6
    //   280: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   283: goto -> 619
    //   286: ldc_w -1236218492
    //   289: goto -> 732
    //   292: i2c
    //   293: goto -> 1056
    //   296: iand
    //   297: goto -> 1085
    //   300: isub
    //   301: goto -> 153
    //   304: dup2_x2
    //   305: pop2
    //   306: dup2_x2
    //   307: dup2_x1
    //   308: pop2
    //   309: invokevirtual setCharAt : (IC)V
    //   312: goto -> 1214
    //   315: ixor
    //   316: goto -> 1089
    //   319: sipush #160
    //   322: ixor
    //   323: goto -> 375
    //   326: aload_0
    //   327: aload #7
    //   329: aload #5
    //   331: aload #6
    //   333: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   336: goto -> 619
    //   339: getstatic lt.thl : [Ljava/lang/invoke/MethodHandle;
    //   342: iload #10
    //   344: goto -> 1274
    //   347: isub
    //   348: goto -> 1371
    //   351: iadd
    //   352: goto -> 1157
    //   355: ldc_w 415065434
    //   358: goto -> 645
    //   361: ior
    //   362: goto -> 677
    //   365: bipush #105
    //   367: ixor
    //   368: goto -> 401
    //   371: ixor
    //   372: goto -> 521
    //   375: dup
    //   376: ldc_w 32768
    //   379: goto -> 688
    //   382: i2c
    //   383: goto -> 1134
    //   386: ior
    //   387: goto -> 1280
    //   390: isub
    //   391: goto -> 1356
    //   394: dup2
    //   395: invokevirtual charAt : (I)C
    //   398: goto -> 319
    //   401: dup
    //   402: ldc_w 57344
    //   405: goto -> 1004
    //   408: dup
    //   409: goto -> 304
    //   412: ldc_w 1282513015
    //   415: goto -> 889
    //   418: ldc_w 222990467
    //   421: goto -> 300
    //   424: iconst_1
    //   425: ior
    //   426: goto -> 244
    //   429: sipush #210
    //   432: ixor
    //   433: goto -> 251
    //   436: ldc_w 93992544
    //   439: iand
    //   440: goto -> 1329
    //   443: dup
    //   444: goto -> 1106
    //   447: ldc_w 1188925927
    //   450: goto -> 1311
    //   453: dup2
    //   454: goto -> 726
    //   457: ixor
    //   458: goto -> 30
    //   461: sipush #244
    //   464: iadd
    //   465: goto -> 214
    //   468: dup
    //   469: iconst_0
    //   470: goto -> 925
    //   473: ixor
    //   474: goto -> 443
    //   477: ishr
    //   478: swap
    //   479: bipush #13
    //   481: goto -> 1041
    //   484: ishl
    //   485: ior
    //   486: goto -> 1201
    //   489: iand
    //   490: bipush #11
    //   492: goto -> 873
    //   495: iconst_1
    //   496: goto -> 1264
    //   499: ldc_w 190909205
    //   502: goto -> 39
    //   505: ldc_w 875853871
    //   508: goto -> 59
    //   511: ldc_w 875853871
    //   514: goto -> 271
    //   517: iadd
    //   518: goto -> 671
    //   521: ldc_w 1927778498
    //   524: goto -> 457
    //   527: dup2
    //   528: invokevirtual charAt : (I)C
    //   531: goto -> 461
    //   534: ldc_w 65532
    //   537: iand
    //   538: goto -> 1340
    //   541: ishl
    //   542: ior
    //   543: goto -> 1031
    //   546: ldc_w 550519061
    //   549: goto -> 560
    //   552: ior
    //   553: goto -> 1178
    //   556: isub
    //   557: goto -> 1173
    //   560: isub
    //   561: goto -> 499
    //   564: swap
    //   565: bipush #14
    //   567: ishl
    //   568: ior
    //   569: goto -> 1322
    //   572: aload_3
    //   573: iconst_4
    //   574: aaload
    //   575: checkcast java/lang/Integer
    //   578: invokevirtual intValue : ()I
    //   581: istore #10
    //   583: goto -> 339
    //   586: ior
    //   587: goto -> 804
    //   590: ldc_w 951351207
    //   593: goto -> 879
    //   596: iand
    //   597: iconst_2
    //   598: goto -> 1160
    //   601: ixor
    //   602: goto -> 883
    //   605: isub
    //   606: goto -> 511
    //   609: dup
    //   610: goto -> 534
    //   613: ldc_w 638191952
    //   616: goto -> 347
    //   619: dup
    //   620: getstatic lt.thl : [Ljava/lang/invoke/MethodHandle;
    //   623: swap
    //   624: iload #10
    //   626: goto -> 1167
    //   629: dup2
    //   630: goto -> 832
    //   633: iand
    //   634: goto -> 120
    //   637: pop
    //   638: goto -> 220
    //   641: iadd
    //   642: goto -> 845
    //   645: isub
    //   646: goto -> 505
    //   649: ishl
    //   650: ior
    //   651: goto -> 468
    //   654: dup2
    //   655: invokevirtual charAt : (I)C
    //   658: goto -> 609
    //   661: ldc_w 222990467
    //   664: goto -> 1249
    //   667: ior
    //   668: goto -> 1376
    //   671: ldc_w 563248891
    //   674: goto -> 907
    //   677: iconst_0
    //   678: goto -> 552
    //   681: ishr
    //   682: swap
    //   683: bipush #12
    //   685: goto -> 1238
    //   688: iand
    //   689: bipush #15
    //   691: goto -> 232
    //   694: aload_0
    //   695: aload #7
    //   697: aload #5
    //   699: aload #6
    //   701: ldc lt
    //   703: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   706: goto -> 619
    //   709: iand
    //   710: goto -> 818
    //   713: ishr
    //   714: swap
    //   715: bipush #15
    //   717: goto -> 1345
    //   720: ldc_w 2043334228
    //   723: goto -> 1078
    //   726: if_icmpge -> 3
    //   729: goto -> 131
    //   732: ishl
    //   733: goto -> 915
    //   736: isub
    //   737: goto -> 546
    //   740: sipush #241
    //   743: goto -> 1102
    //   746: ldc_w 1555919275
    //   749: goto -> 736
    //   752: lookupswitch default -> 159, 318658015 -> 275, 810350338 -> 75, 955577114 -> 326, 1389896058 -> 75, 2121371629 -> 694
    //   804: sipush #244
    //   807: goto -> 556
    //   810: isub
    //   811: goto -> 1197
    //   814: ior
    //   815: goto -> 1072
    //   818: iconst_4
    //   819: goto -> 681
    //   822: bipush #120
    //   824: iadd
    //   825: goto -> 986
    //   828: dup2
    //   829: goto -> 980
    //   832: if_icmpge -> 941
    //   835: goto -> 1234
    //   838: dup
    //   839: ldc_w 65532
    //   842: goto -> 596
    //   845: goto -> 993
    //   848: iadd
    //   849: goto -> 661
    //   852: isub
    //   853: goto -> 1222
    //   856: ldc_w -20168408
    //   859: goto -> 55
    //   862: ldc_w 576809325
    //   865: goto -> 1286
    //   868: iand
    //   869: iconst_1
    //   870: goto -> 713
    //   873: ishr
    //   874: swap
    //   875: iconst_5
    //   876: goto -> 649
    //   879: ixor
    //   880: goto -> 447
    //   883: ldc_w 1909310339
    //   886: goto -> 852
    //   889: imul
    //   890: goto -> 495
    //   893: sipush #133
    //   896: ixor
    //   897: goto -> 365
    //   900: dup
    //   901: ldc_w 65534
    //   904: goto -> 868
    //   907: iadd
    //   908: goto -> 418
    //   911: iadd
    //   912: goto -> 919
    //   915: iconst_0
    //   916: goto -> 814
    //   919: ldc_w 563248891
    //   922: goto -> 848
    //   925: iand
    //   926: bipush #16
    //   928: goto -> 1268
    //   931: iand
    //   932: goto -> 1253
    //   935: ldc_w 1759526169
    //   938: goto -> 371
    //   941: pop2
    //   942: invokevirtual toString : ()Ljava/lang/String;
    //   945: ldc lt
    //   947: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   950: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   953: astore #6
    //   955: aload_3
    //   956: iconst_3
    //   957: aaload
    //   958: checkcast java/lang/String
    //   961: new java/lang/StringBuilder
    //   964: dup
    //   965: dup2_x1
    //   966: pop2
    //   967: invokespecial <init> : (Ljava/lang/String;)V
    //   970: ldc_w -1125003147
    //   973: goto -> 856
    //   976: pop
    //   977: goto -> 654
    //   980: if_icmpge -> 1291
    //   983: goto -> 976
    //   986: dup
    //   987: ldc_w 65535
    //   990: goto -> 1152
    //   993: swap
    //   994: dup
    //   995: invokevirtual length : ()I
    //   998: swap
    //   999: dup_x2
    //   1000: pop
    //   1001: goto -> 629
    //   1004: iand
    //   1005: bipush #13
    //   1007: goto -> 1146
    //   1010: ishr
    //   1011: swap
    //   1012: bipush #9
    //   1014: goto -> 1362
    //   1017: astore_0
    //   1018: new java/lang/invoke/MutableCallSite
    //   1021: dup
    //   1022: aload_0
    //   1023: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1026: areturn
    //   1027: iconst_0
    //   1028: goto -> 386
    //   1031: bipush #120
    //   1033: ixor
    //   1034: goto -> 1122
    //   1037: isub
    //   1038: goto -> 752
    //   1041: ishl
    //   1042: goto -> 586
    //   1045: ldc_w 1132146061
    //   1048: goto -> 1367
    //   1051: ishl
    //   1052: ior
    //   1053: goto -> 900
    //   1056: dup
    //   1057: dup2_x2
    //   1058: pop2
    //   1059: dup2_x2
    //   1060: dup2_x1
    //   1061: pop2
    //   1062: invokevirtual setCharAt : (IC)V
    //   1065: goto -> 637
    //   1068: pop
    //   1069: goto -> 720
    //   1072: ldc_w 1630011584
    //   1075: goto -> 633
    //   1078: ldc_w 1141191922
    //   1081: isub
    //   1082: goto -> 424
    //   1085: iadd
    //   1086: goto -> 36
    //   1089: ldc_w 1909310339
    //   1092: goto -> 43
    //   1095: dup
    //   1096: ldc_w 63488
    //   1099: goto -> 489
    //   1102: isub
    //   1103: goto -> 292
    //   1106: ldc_w 65520
    //   1109: goto -> 709
    //   1112: iand
    //   1113: bipush #7
    //   1115: goto -> 1010
    //   1118: pop
    //   1119: goto -> 88
    //   1122: bipush #34
    //   1124: isub
    //   1125: goto -> 47
    //   1128: ldc_w 1586351869
    //   1131: goto -> 315
    //   1134: dup
    //   1135: dup2_x2
    //   1136: pop2
    //   1137: dup2_x2
    //   1138: dup2_x1
    //   1139: pop2
    //   1140: invokevirtual setCharAt : (IC)V
    //   1143: goto -> 1068
    //   1146: ishr
    //   1147: swap
    //   1148: iconst_3
    //   1149: goto -> 189
    //   1152: iand
    //   1153: iconst_0
    //   1154: goto -> 170
    //   1157: goto -> 194
    //   1160: ishr
    //   1161: swap
    //   1162: bipush #14
    //   1164: goto -> 484
    //   1167: ldc_w 857104053
    //   1170: goto -> 210
    //   1173: bipush #17
    //   1175: goto -> 473
    //   1178: ldc_w -1005453184
    //   1181: goto -> 1218
    //   1184: iadd
    //   1185: goto -> 1208
    //   1188: goto -> 572
    //   1191: bipush #59
    //   1193: ixor
    //   1194: goto -> 1257
    //   1197: aaload
    //   1198: goto -> 1315
    //   1201: dup
    //   1202: ldc_w 65408
    //   1205: goto -> 1112
    //   1208: ldc_w 773534668
    //   1211: goto -> 911
    //   1214: pop
    //   1215: goto -> 238
    //   1218: iand
    //   1219: goto -> 993
    //   1222: ldc_w 745242837
    //   1225: goto -> 177
    //   1228: ldc_w 773534668
    //   1231: goto -> 517
    //   1234: pop
    //   1235: goto -> 394
    //   1238: ishl
    //   1239: goto -> 667
    //   1242: ldc_w 204902681
    //   1245: iand
    //   1246: goto -> 351
    //   1249: isub
    //   1250: goto -> 613
    //   1253: iconst_3
    //   1254: goto -> 477
    //   1257: sipush #248
    //   1260: iadd
    //   1261: goto -> 838
    //   1264: ior
    //   1265: goto -> 63
    //   1268: ishr
    //   1269: swap
    //   1270: iconst_0
    //   1271: goto -> 541
    //   1274: ldc_w 857104053
    //   1277: goto -> 181
    //   1280: ldc_w 1224737807
    //   1283: goto -> 258
    //   1286: dup
    //   1287: iand
    //   1288: goto -> 361
    //   1291: pop2
    //   1292: invokevirtual toString : ()Ljava/lang/String;
    //   1295: iconst_0
    //   1296: ldc lt
    //   1298: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1301: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   1304: astore #7
    //   1306: iload #4
    //   1308: goto -> 1045
    //   1311: isub
    //   1312: goto -> 226
    //   1315: dup
    //   1316: ifnonnull -> 619
    //   1319: goto -> 1118
    //   1322: dup
    //   1323: ldc_w 32768
    //   1326: goto -> 69
    //   1329: iconst_1
    //   1330: ior
    //   1331: goto -> 1242
    //   1334: ishr
    //   1335: swap
    //   1336: iconst_1
    //   1337: goto -> 266
    //   1340: iconst_2
    //   1341: ishr
    //   1342: goto -> 564
    //   1345: ishl
    //   1346: ior
    //   1347: goto -> 1191
    //   1350: ldc_w 415065434
    //   1353: goto -> 605
    //   1356: sipush #225
    //   1359: goto -> 1396
    //   1362: ishl
    //   1363: ior
    //   1364: goto -> 893
    //   1367: isub
    //   1368: goto -> 590
    //   1371: swap
    //   1372: aastore
    //   1373: goto -> 1384
    //   1376: iconst_2
    //   1377: goto -> 390
    //   1380: isub
    //   1381: goto -> 746
    //   1384: aload_2
    //   1385: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1388: goto -> 1017
    //   1391: ishl
    //   1392: ior
    //   1393: goto -> 429
    //   1396: ixor
    //   1397: goto -> 205
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 145
    //   3: swap
    //   4: bipush #7
    //   6: ishl
    //   7: ior
    //   8: goto -> 1230
    //   11: ldc_w 1549365240
    //   14: goto -> 422
    //   17: iushr
    //   18: goto -> 499
    //   21: ldc_w 1354470833
    //   24: goto -> 1002
    //   27: iand
    //   28: bipush #15
    //   30: goto -> 613
    //   33: ishl
    //   34: ior
    //   35: goto -> 1060
    //   38: ldc_w 1564282816
    //   41: goto -> 1265
    //   44: lookupswitch default -> 95, 707874379 -> 815, 1350725404 -> 111, 2055411146 -> 560, 2078767480 -> 267
    //   88: dup
    //   89: ldc_w 61440
    //   92: goto -> 1083
    //   95: new java/lang/UnsupportedOperationException
    //   98: dup
    //   99: ldc_w 'Unsupported handle type!'
    //   102: invokespecial <init> : (Ljava/lang/String;)V
    //   105: athrow
    //   106: iconst_1
    //   107: ior
    //   108: goto -> 1095
    //   111: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   114: goto -> 155
    //   117: ldc_w 239876228
    //   120: goto -> 862
    //   123: goto -> 1269
    //   126: isub
    //   127: goto -> 702
    //   130: isub
    //   131: goto -> 1184
    //   134: swap
    //   135: dup
    //   136: invokevirtual length : ()I
    //   139: swap
    //   140: dup_x2
    //   141: pop
    //   142: goto -> 1052
    //   145: goto -> 866
    //   148: dup
    //   149: ldc_w 65535
    //   152: goto -> 1160
    //   155: iload #11
    //   157: ifeq -> 175
    //   160: goto -> 1177
    //   163: swap
    //   164: bipush #9
    //   166: ishl
    //   167: ior
    //   168: goto -> 389
    //   171: isub
    //   172: goto -> 1033
    //   175: dup
    //   176: getstatic lt.thl : [Ljava/lang/invoke/MethodHandle;
    //   179: swap
    //   180: iload #10
    //   182: goto -> 1073
    //   185: ishl
    //   186: ior
    //   187: goto -> 444
    //   190: isub
    //   191: goto -> 981
    //   194: isub
    //   195: goto -> 1133
    //   198: isub
    //   199: goto -> 21
    //   202: ldc_w 1432846922
    //   205: goto -> 1156
    //   208: sipush #215
    //   211: ixor
    //   212: goto -> 353
    //   215: aload_3
    //   216: iconst_0
    //   217: aaload
    //   218: checkcast java/lang/Integer
    //   221: invokevirtual intValue : ()I
    //   224: istore #4
    //   226: aload_3
    //   227: iconst_1
    //   228: aaload
    //   229: checkcast java/lang/String
    //   232: new java/lang/StringBuilder
    //   235: dup
    //   236: dup2_x1
    //   237: pop2
    //   238: invokespecial <init> : (Ljava/lang/String;)V
    //   241: ldc_w 528856571
    //   244: goto -> 329
    //   247: aload_2
    //   248: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   251: goto -> 692
    //   254: ishl
    //   255: ior
    //   256: goto -> 376
    //   259: getstatic lt.thl : [Ljava/lang/invoke/MethodHandle;
    //   262: iload #10
    //   264: goto -> 493
    //   267: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   270: goto -> 155
    //   273: sipush #246
    //   276: iadd
    //   277: goto -> 1013
    //   280: ldc_w 1207383288
    //   283: goto -> 803
    //   286: iadd
    //   287: goto -> 726
    //   290: ldc_w 1236181003
    //   293: goto -> 763
    //   296: dup2
    //   297: goto -> 341
    //   300: bipush #27
    //   302: isub
    //   303: goto -> 88
    //   306: ldc_w 65024
    //   309: iand
    //   310: goto -> 852
    //   313: ishr
    //   314: swap
    //   315: iconst_5
    //   316: goto -> 767
    //   319: ldc_w 633854833
    //   322: goto -> 858
    //   325: iadd
    //   326: goto -> 720
    //   329: ldc_w -104998262
    //   332: goto -> 977
    //   335: ldc_w 1564282816
    //   338: goto -> 1219
    //   341: if_icmpge -> 1192
    //   344: goto -> 832
    //   347: ldc_w 2126366051
    //   350: goto -> 198
    //   353: dup
    //   354: ldc_w 57344
    //   357: goto -> 451
    //   360: dup
    //   361: goto -> 306
    //   364: ishr
    //   365: swap
    //   366: iconst_4
    //   367: goto -> 1128
    //   370: iand
    //   371: bipush #11
    //   373: goto -> 313
    //   376: dup
    //   377: ldc_w 65520
    //   380: goto -> 911
    //   383: bipush #18
    //   385: isub
    //   386: goto -> 1280
    //   389: sipush #137
    //   392: isub
    //   393: goto -> 426
    //   396: ishr
    //   397: swap
    //   398: iconst_3
    //   399: goto -> 906
    //   402: goto -> 1363
    //   405: ldc_w 1179354510
    //   408: goto -> 922
    //   411: ior
    //   412: goto -> 779
    //   415: ldc_w 65408
    //   418: iand
    //   419: goto -> 894
    //   422: iadd
    //   423: goto -> 1304
    //   426: dup
    //   427: ldc_w 65472
    //   430: goto -> 750
    //   433: ior
    //   434: goto -> 679
    //   437: ldc_w 18092423
    //   440: iand
    //   441: goto -> 665
    //   444: dup
    //   445: ldc_w 63488
    //   448: goto -> 370
    //   451: iand
    //   452: bipush #13
    //   454: goto -> 396
    //   457: nop
    //   458: nop
    //   459: nop
    //   460: nop
    //   461: nop
    //   462: athrow
    //   463: swap
    //   464: aastore
    //   465: goto -> 247
    //   468: dup2
    //   469: goto -> 732
    //   472: bipush #11
    //   474: isub
    //   475: goto -> 738
    //   478: dup
    //   479: goto -> 1018
    //   482: ldc_w 1534730484
    //   485: goto -> 325
    //   488: ishl
    //   489: ior
    //   490: goto -> 836
    //   493: ldc_w 382069698
    //   496: goto -> 194
    //   499: iconst_0
    //   500: goto -> 411
    //   503: dup2
    //   504: invokevirtual charAt : (I)C
    //   507: goto -> 603
    //   510: i2c
    //   511: goto -> 478
    //   514: ldc_w -581980396
    //   517: isub
    //   518: goto -> 106
    //   521: dup
    //   522: ldc_w 65534
    //   525: goto -> 687
    //   528: dup
    //   529: dup2_x2
    //   530: pop2
    //   531: dup2_x2
    //   532: dup2_x1
    //   533: pop2
    //   534: invokevirtual setCharAt : (IC)V
    //   537: goto -> 1079
    //   540: iadd
    //   541: goto -> 594
    //   544: ishl
    //   545: ior
    //   546: goto -> 1378
    //   549: ldc_w 1265960753
    //   552: goto -> 950
    //   555: dup
    //   556: iadd
    //   557: goto -> 1339
    //   560: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   563: goto -> 155
    //   566: ldc_w 1704211281
    //   569: goto -> 433
    //   572: ishl
    //   573: ior
    //   574: goto -> 588
    //   577: ishl
    //   578: ior
    //   579: goto -> 1384
    //   582: ldc_w 892465688
    //   585: goto -> 555
    //   588: bipush #76
    //   590: ixor
    //   591: goto -> 383
    //   594: goto -> 134
    //   597: ishr
    //   598: swap
    //   599: iconst_0
    //   600: goto -> 33
    //   603: dup
    //   604: goto -> 415
    //   607: ishr
    //   608: swap
    //   609: iconst_0
    //   610: goto -> 544
    //   613: ishr
    //   614: swap
    //   615: iconst_1
    //   616: goto -> 185
    //   619: pop2
    //   620: invokevirtual toString : ()Ljava/lang/String;
    //   623: iconst_0
    //   624: ldc lt
    //   626: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   629: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   632: astore #6
    //   634: aload_3
    //   635: iconst_3
    //   636: aaload
    //   637: checkcast java/lang/String
    //   640: new java/lang/StringBuilder
    //   643: dup
    //   644: dup2_x1
    //   645: pop2
    //   646: invokespecial <init> : (Ljava/lang/String;)V
    //   649: ldc_w 278933712
    //   652: goto -> 566
    //   655: ldc_w 2104714053
    //   658: goto -> 286
    //   661: dup
    //   662: goto -> 954
    //   665: iadd
    //   666: goto -> 402
    //   669: iand
    //   670: goto -> 134
    //   673: bipush #61
    //   675: iadd
    //   676: goto -> 510
    //   679: iconst_0
    //   680: goto -> 1292
    //   683: pop
    //   684: goto -> 776
    //   687: iand
    //   688: iconst_1
    //   689: goto -> 1149
    //   692: astore_0
    //   693: new java/lang/invoke/MutableCallSite
    //   696: dup
    //   697: aload_0
    //   698: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   701: areturn
    //   702: ldc_w 1744821449
    //   705: goto -> 171
    //   708: dup
    //   709: ifnonnull -> 155
    //   712: goto -> 683
    //   715: iand
    //   716: iconst_4
    //   717: goto -> 1389
    //   720: ldc_w 2053550387
    //   723: goto -> 772
    //   726: ldc_w 1549365240
    //   729: goto -> 1029
    //   732: if_icmpge -> 1310
    //   735: goto -> 1296
    //   738: sipush #186
    //   741: isub
    //   742: goto -> 521
    //   745: iconst_1
    //   746: ior
    //   747: goto -> 1121
    //   750: iand
    //   751: bipush #6
    //   753: goto -> 796
    //   756: ishr
    //   757: swap
    //   758: bipush #12
    //   760: goto -> 577
    //   763: isub
    //   764: goto -> 202
    //   767: ishl
    //   768: ior
    //   769: goto -> 1108
    //   772: ixor
    //   773: goto -> 290
    //   776: goto -> 215
    //   779: ldc_w 541229058
    //   782: goto -> 669
    //   785: if_icmpge -> 619
    //   788: goto -> 987
    //   791: ishr
    //   792: iand
    //   793: goto -> 745
    //   796: ishr
    //   797: swap
    //   798: bipush #10
    //   800: goto -> 572
    //   803: isub
    //   804: goto -> 482
    //   807: ixor
    //   808: goto -> 1357
    //   811: ixor
    //   812: goto -> 38
    //   815: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   818: goto -> 155
    //   821: iand
    //   822: bipush #13
    //   824: goto -> 1351
    //   827: iand
    //   828: iconst_4
    //   829: goto -> 756
    //   832: pop
    //   833: goto -> 1248
    //   836: i2c
    //   837: goto -> 661
    //   840: ishl
    //   841: ior
    //   842: goto -> 845
    //   845: sipush #244
    //   848: iadd
    //   849: goto -> 472
    //   852: bipush #9
    //   854: ishr
    //   855: goto -> 3
    //   858: ixor
    //   859: goto -> 1363
    //   862: iadd
    //   863: goto -> 44
    //   866: iconst_0
    //   867: istore #11
    //   869: aload_3
    //   870: iconst_4
    //   871: aaload
    //   872: checkcast java/lang/Integer
    //   875: invokevirtual intValue : ()I
    //   878: istore #10
    //   880: goto -> 259
    //   883: ishl
    //   884: ior
    //   885: goto -> 273
    //   888: ldc_w 261626283
    //   891: goto -> 1139
    //   894: bipush #7
    //   896: ishr
    //   897: goto -> 163
    //   900: iand
    //   901: bipush #16
    //   903: goto -> 597
    //   906: ishl
    //   907: ior
    //   908: goto -> 926
    //   911: iand
    //   912: iconst_4
    //   913: goto -> 1039
    //   916: ldc_w 261626283
    //   919: goto -> 1404
    //   922: isub
    //   923: goto -> 1286
    //   926: dup
    //   927: ldc_w 49152
    //   930: goto -> 1171
    //   933: iand
    //   934: bipush #16
    //   936: goto -> 607
    //   939: ishl
    //   940: ior
    //   941: goto -> 208
    //   944: ldc_w 2104714053
    //   947: goto -> 1408
    //   950: isub
    //   951: goto -> 463
    //   954: dup2_x2
    //   955: pop2
    //   956: dup2_x2
    //   957: dup2_x1
    //   958: pop2
    //   959: invokevirtual setCharAt : (IC)V
    //   962: goto -> 1374
    //   965: ishl
    //   966: ior
    //   967: goto -> 995
    //   970: ldc_w -92570999
    //   973: dup
    //   974: goto -> 791
    //   977: isub
    //   978: goto -> 319
    //   981: ldc_w 228702883
    //   984: goto -> 1180
    //   987: pop
    //   988: goto -> 1241
    //   991: iand
    //   992: goto -> 1269
    //   995: dup
    //   996: ldc_w 65520
    //   999: goto -> 827
    //   1002: isub
    //   1003: goto -> 117
    //   1006: dup
    //   1007: ldc_w 32768
    //   1010: goto -> 27
    //   1013: dup
    //   1014: iconst_0
    //   1015: goto -> 933
    //   1018: dup2_x2
    //   1019: pop2
    //   1020: dup2_x2
    //   1021: dup2_x1
    //   1022: pop2
    //   1023: invokevirtual setCharAt : (IC)V
    //   1026: goto -> 1300
    //   1029: iadd
    //   1030: goto -> 405
    //   1033: ldc_w 228702883
    //   1036: goto -> 811
    //   1039: ishr
    //   1040: swap
    //   1041: bipush #12
    //   1043: goto -> 840
    //   1046: ldc_w 38291488
    //   1049: goto -> 991
    //   1052: dup2
    //   1053: goto -> 785
    //   1056: ixor
    //   1057: goto -> 549
    //   1060: dup
    //   1061: ldc_w 65520
    //   1064: goto -> 715
    //   1067: ldc_w -368544662
    //   1070: goto -> 970
    //   1073: ldc_w 382069698
    //   1076: goto -> 126
    //   1079: pop
    //   1080: goto -> 1143
    //   1083: iand
    //   1084: bipush #12
    //   1086: goto -> 364
    //   1089: ishr
    //   1090: swap
    //   1091: iconst_2
    //   1092: goto -> 488
    //   1095: ldc_w 69228609
    //   1098: iand
    //   1099: goto -> 540
    //   1102: ldc_w 1115311168
    //   1105: goto -> 17
    //   1108: sipush #220
    //   1111: isub
    //   1112: goto -> 673
    //   1115: ldc_w 1722133444
    //   1118: goto -> 1237
    //   1121: ldc_w 358796039
    //   1124: iand
    //   1125: goto -> 1255
    //   1128: ishl
    //   1129: ior
    //   1130: goto -> 148
    //   1133: ldc_w 1744821449
    //   1136: goto -> 190
    //   1139: iadd
    //   1140: goto -> 944
    //   1143: ldc_w -933604558
    //   1146: goto -> 514
    //   1149: ishr
    //   1150: swap
    //   1151: bipush #15
    //   1153: goto -> 939
    //   1156: iadd
    //   1157: goto -> 1115
    //   1160: iand
    //   1161: iconst_0
    //   1162: goto -> 1344
    //   1165: ldc_w 1246730554
    //   1168: goto -> 1400
    //   1171: iand
    //   1172: bipush #14
    //   1174: goto -> 1089
    //   1177: goto -> 247
    //   1180: ixor
    //   1181: goto -> 335
    //   1184: aaload
    //   1185: goto -> 708
    //   1188: isub
    //   1189: goto -> 1259
    //   1192: pop2
    //   1193: invokevirtual toString : ()Ljava/lang/String;
    //   1196: astore #5
    //   1198: aload_3
    //   1199: iconst_2
    //   1200: aaload
    //   1201: checkcast java/lang/String
    //   1204: new java/lang/StringBuilder
    //   1207: dup
    //   1208: dup2_x1
    //   1209: pop2
    //   1210: invokespecial <init> : (Ljava/lang/String;)V
    //   1213: ldc_w 1319458772
    //   1216: goto -> 1102
    //   1219: isub
    //   1220: goto -> 888
    //   1223: sipush #196
    //   1226: ixor
    //   1227: goto -> 300
    //   1230: dup
    //   1231: ldc_w 57344
    //   1234: goto -> 821
    //   1237: iadd
    //   1238: goto -> 347
    //   1241: dup2
    //   1242: invokevirtual charAt : (I)C
    //   1245: goto -> 1223
    //   1248: dup2
    //   1249: invokevirtual charAt : (I)C
    //   1252: goto -> 360
    //   1255: iadd
    //   1256: goto -> 123
    //   1259: ldc_w 315908424
    //   1262: goto -> 807
    //   1265: isub
    //   1266: goto -> 916
    //   1269: swap
    //   1270: dup
    //   1271: invokevirtual length : ()I
    //   1274: swap
    //   1275: dup_x2
    //   1276: pop
    //   1277: goto -> 468
    //   1280: bipush #59
    //   1282: isub
    //   1283: goto -> 1006
    //   1286: ldc_w 315908424
    //   1289: goto -> 1056
    //   1292: ior
    //   1293: goto -> 1046
    //   1296: pop
    //   1297: goto -> 503
    //   1300: pop
    //   1301: goto -> 1067
    //   1304: ldc_w 1179354510
    //   1307: goto -> 1188
    //   1310: pop2
    //   1311: invokevirtual toString : ()Ljava/lang/String;
    //   1314: ldc lt
    //   1316: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   1319: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   1322: invokevirtual returnType : ()Ljava/lang/Class;
    //   1325: astore #7
    //   1327: aload_0
    //   1328: aload #6
    //   1330: aload #5
    //   1332: aload #7
    //   1334: iload #4
    //   1336: goto -> 1165
    //   1339: iconst_1
    //   1340: ior
    //   1341: goto -> 437
    //   1344: ishr
    //   1345: swap
    //   1346: bipush #16
    //   1348: goto -> 965
    //   1351: ishr
    //   1352: swap
    //   1353: iconst_3
    //   1354: goto -> 254
    //   1357: ldc_w 1265960753
    //   1360: goto -> 130
    //   1363: swap
    //   1364: dup
    //   1365: invokevirtual length : ()I
    //   1368: swap
    //   1369: dup_x2
    //   1370: pop
    //   1371: goto -> 296
    //   1374: pop
    //   1375: goto -> 582
    //   1378: bipush #112
    //   1380: iadd
    //   1381: goto -> 1396
    //   1384: dup
    //   1385: iconst_0
    //   1386: goto -> 900
    //   1389: ishr
    //   1390: swap
    //   1391: bipush #12
    //   1393: goto -> 883
    //   1396: i2c
    //   1397: goto -> 528
    //   1400: iadd
    //   1401: goto -> 280
    //   1404: iadd
    //   1405: goto -> 655
    //   1408: iadd
    //   1409: goto -> 11
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\lt.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */