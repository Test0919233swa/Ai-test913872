import java.io.File;
import java.util.Comparator;
import java.util.List;

public class cb {
  public static String[] fvh;
  
  public static List exj;
  
  public static String kab;
  
  public static kj stp;
  
  public static oq jgt;
  
  public static boolean eck;
  
  public static void ke() {
    if (eck)
      return; 
    eck = true;
    dqk();
  }
  
  public static void dqk() {
    exj.clear();
    for (String str : fvh)
      e.fuz(exj, str); 
    for (String str : e.clw())
      e.me(exj, new File(str), fvh); 
    exj.sort(Comparator.comparing(ln::iro));
    kab = e.mfo(fvh[0]).ker();
    stp = ypc(kab).fg(xj.djt);
    jjx(stp);
  }
  
  public static void jjx(kj paramkj) {
    // Byte code:
    //   0: getstatic cb.jgt : Loq;
    //   3: ifnull -> 26
    //   6: getstatic cb.jgt : Loq;
    //   9: getfield kj : Lkj;
    //   12: aload_0
    //   13: invokevirtual equals : (Ljava/lang/Object;)Z
    //   16: ifeq -> 20
    //   19: return
    //   20: getstatic cb.jgt : Loq;
    //   23: invokevirtual sue : ()V
    //   26: new oq
    //   29: dup
    //   30: aload_0
    //   31: invokespecial <init> : (Lkj;)V
    //   34: putstatic cb.jgt : Loq;
    //   37: goto -> 309
    //   40: astore_1
    //   41: aload_0
    //   42: getstatic cb.stp : Lkj;
    //   45: invokevirtual equals : (Ljava/lang/Object;)Z
    //   48: ifeq -> 171
    //   51: new java/lang/RuntimeException
    //   54: dup
    //   55: aload_0
    //   56: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
    //   59: astore_2
    //   60: new java/lang/StringBuilder
    //   63: dup
    //   64: invokespecial <init> : ()V
    //   67: ldc 1064669369
    //   69: ldc 706961145
    //   71: iand
    //   72: iconst_0
    //   73: ior
    //   74: ldc -1806684668
    //   76: iand
    //   77: new java/lang/StringBuilder
    //   80: dup
    //   81: ldc '<ĕĝâęĚVêãVâãĕĚVĚęĜĕéâêVĜãäê0V'
    //   83: invokespecial <init> : (Ljava/lang/String;)V
    //   86: swap
    //   87: ldc 526883950
    //   89: ldc -1743145747
    //   91: dup
    //   92: iand
    //   93: iushr
    //   94: bipush #29
    //   96: ior
    //   97: ldc 335610975
    //   99: iand
    //   100: dup2
    //   101: if_icmpge -> 152
    //   104: pop
    //   105: dup2
    //   106: invokevirtual charAt : (I)C
    //   109: sipush #154
    //   112: isub
    //   113: bipush #7
    //   115: isub
    //   116: sipush #152
    //   119: ixor
    //   120: sipush #249
    //   123: ixor
    //   124: bipush #76
    //   126: iadd
    //   127: i2c
    //   128: dup
    //   129: dup2_x2
    //   130: pop2
    //   131: dup2_x2
    //   132: dup2_x1
    //   133: pop2
    //   134: invokevirtual setCharAt : (IC)V
    //   137: pop
    //   138: ldc 1541697290
    //   140: ldc -29509358
    //   142: iushr
    //   143: sipush #5880
    //   146: ixor
    //   147: iadd
    //   148: swap
    //   149: goto -> 86
    //   152: pop2
    //   153: invokevirtual toString : ()Ljava/lang/String;
    //   156: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   159: aload_2
    //   160: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   163: invokevirtual toString : ()Ljava/lang/String;
    //   166: aload_1
    //   167: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;)V
    //   170: athrow
    //   171: getstatic java/lang/System.err : Ljava/io/PrintStream;
    //   174: aload_0
    //   175: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
    //   178: astore_3
    //   179: new java/lang/StringBuilder
    //   182: dup
    //   183: invokespecial <init> : ()V
    //   186: ldc 1572535216
    //   188: ldc 1153903955
    //   190: iand
    //   191: iconst_0
    //   192: ior
    //   193: ldc -1418198910
    //   195: iand
    //   196: new java/lang/StringBuilder
    //   199: dup
    //   200: ldc '憱ᆳ醳솳决䆳Ư䆴Ư솳ᆳ䆳Ư憳䆴ꆰƯ'
    //   202: invokespecial <init> : (Ljava/lang/String;)V
    //   205: swap
    //   206: ldc 691669231
    //   208: ldc -1567104542
    //   210: ishr
    //   211: bipush #20
    //   213: ior
    //   214: ldc -1542370283
    //   216: iand
    //   217: dup2
    //   218: if_icmpge -> 282
    //   221: pop
    //   222: dup2
    //   223: invokevirtual charAt : (I)C
    //   226: bipush #34
    //   228: isub
    //   229: sipush #147
    //   232: isub
    //   233: sipush #248
    //   236: ixor
    //   237: dup
    //   238: ldc 63488
    //   240: iand
    //   241: bipush #11
    //   243: ishr
    //   244: swap
    //   245: iconst_5
    //   246: ishl
    //   247: ior
    //   248: dup
    //   249: ldc 65534
    //   251: iand
    //   252: iconst_1
    //   253: ishr
    //   254: swap
    //   255: bipush #15
    //   257: ishl
    //   258: ior
    //   259: i2c
    //   260: dup
    //   261: dup2_x2
    //   262: pop2
    //   263: dup2_x2
    //   264: dup2_x1
    //   265: pop2
    //   266: invokevirtual setCharAt : (IC)V
    //   269: pop
    //   270: ldc 1846875516
    //   272: dup
    //   273: iand
    //   274: ldc 1846875517
    //   276: ixor
    //   277: iadd
    //   278: swap
    //   279: goto -> 205
    //   282: pop2
    //   283: invokevirtual toString : ()Ljava/lang/String;
    //   286: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   289: aload_3
    //   290: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   293: invokevirtual toString : ()Ljava/lang/String;
    //   296: invokevirtual println : (Ljava/lang/String;)V
    //   299: aload_1
    //   300: invokevirtual printStackTrace : ()V
    //   303: getstatic cb.stp : Lkj;
    //   306: invokestatic jjx : (Lkj;)V
    //   309: return
    // Exception table:
    //   from	to	target	type
    //   26	37	40	java/lang/Exception
  }
  
  public static ln ypc(String paramString) {
    for (ln ln : exj) {
      if (ln.iro().equalsIgnoreCase(paramString))
        return ln; 
    } 
    return null;
  }
  
  static {
    // Byte code:
    //   0: iconst_1
    //   1: anewarray java/lang/String
    //   4: dup
    //   5: iconst_0
    //   6: ldc 387039709
    //   8: ldc -1029472585
    //   10: ishr
    //   11: bipush #46
    //   13: ixor
    //   14: new java/lang/StringBuilder
    //   17: dup
    //   18: ldc 'ĉĒđė'
    //   20: invokespecial <init> : (Ljava/lang/String;)V
    //   23: swap
    //   24: ldc -360337339
    //   26: ldc -1482113589
    //   28: ishr
    //   29: ldc -175950
    //   31: ixor
    //   32: dup2
    //   33: if_icmpge -> 105
    //   36: pop
    //   37: dup2
    //   38: invokevirtual charAt : (I)C
    //   41: bipush #7
    //   43: iadd
    //   44: sipush #170
    //   47: isub
    //   48: dup
    //   49: ldc 49152
    //   51: iand
    //   52: bipush #14
    //   54: ishr
    //   55: swap
    //   56: iconst_2
    //   57: ishl
    //   58: ior
    //   59: dup
    //   60: ldc 32768
    //   62: iand
    //   63: bipush #15
    //   65: ishr
    //   66: swap
    //   67: iconst_1
    //   68: ishl
    //   69: ior
    //   70: dup
    //   71: ldc 65528
    //   73: iand
    //   74: iconst_3
    //   75: ishr
    //   76: swap
    //   77: bipush #13
    //   79: ishl
    //   80: ior
    //   81: i2c
    //   82: dup
    //   83: dup2_x2
    //   84: pop2
    //   85: dup2_x2
    //   86: dup2_x1
    //   87: pop2
    //   88: invokevirtual setCharAt : (IC)V
    //   91: pop
    //   92: ldc -2061784932
    //   94: ldc -815579966
    //   96: ior
    //   97: ldc -813974305
    //   99: ixor
    //   100: iadd
    //   101: swap
    //   102: goto -> 23
    //   105: pop2
    //   106: invokevirtual toString : ()Ljava/lang/String;
    //   109: aastore
    //   110: putstatic cb.fvh : [Ljava/lang/String;
    //   113: new java/util/ArrayList
    //   116: dup
    //   117: invokespecial <init> : ()V
    //   120: putstatic cb.exj : Ljava/util/List;
    //   123: iconst_0
    //   124: putstatic cb.eck : Z
    //   127: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\cb.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */