import java.io.InputStream;
import java.nio.file.Path;

public class rpn extends kj {
  public Path zeid;
  
  public rpn(sd paramsd, Path paramPath) {
    super(paramsd);
    this.zeid = paramPath;
  }
  
  public InputStream xf() {
    // Byte code:
    //   0: aload_0
    //   1: getfield zeid : Ljava/nio/file/Path;
    //   4: invokeinterface toFile : ()Ljava/io/File;
    //   9: invokevirtual exists : ()Z
    //   12: ifne -> 114
    //   15: new java/lang/RuntimeException
    //   18: dup
    //   19: ldc -488319195
    //   21: dup
    //   22: dup
    //   23: iadd
    //   24: ixor
    //   25: iconst_0
    //   26: ior
    //   27: ldc -2147318656
    //   29: iand
    //   30: new java/lang/StringBuilder
    //   33: dup
    //   34: ldc '祐ﰯﮟﭟﭏﱏﯿ﯏ﯿײַﭏﭯﯿﯯﱏﱏﮏײַﱏﯯﯿ﯏ﯿﯯﭿﭟﰯﭟﲏﮟﰿﱏﰿ'
    //   36: invokespecial <init> : (Ljava/lang/String;)V
    //   39: swap
    //   40: ldc 870803787
    //   42: ldc 1305039176
    //   44: isub
    //   45: bipush #41
    //   47: ior
    //   48: ldc 10544301
    //   50: iand
    //   51: dup2
    //   52: if_icmpge -> 106
    //   55: pop
    //   56: dup2
    //   57: invokevirtual charAt : (I)C
    //   60: dup
    //   61: ldc 65520
    //   63: iand
    //   64: iconst_4
    //   65: ishr
    //   66: swap
    //   67: bipush #12
    //   69: ishl
    //   70: ior
    //   71: bipush #104
    //   73: iadd
    //   74: iconst_5
    //   75: iadd
    //   76: bipush #110
    //   78: iadd
    //   79: bipush #43
    //   81: isub
    //   82: i2c
    //   83: dup
    //   84: dup2_x2
    //   85: pop2
    //   86: dup2_x2
    //   87: dup2_x1
    //   88: pop2
    //   89: invokevirtual setCharAt : (IC)V
    //   92: pop
    //   93: ldc 642774118
    //   95: ldc -365382289
    //   97: ixor
    //   98: ldc -864599800
    //   100: ixor
    //   101: iadd
    //   102: swap
    //   103: goto -> 39
    //   106: pop2
    //   107: invokevirtual toString : ()Ljava/lang/String;
    //   110: invokespecial <init> : (Ljava/lang/String;)V
    //   113: athrow
    //   114: aload_0
    //   115: getfield zeid : Ljava/nio/file/Path;
    //   118: invokeinterface toFile : ()Ljava/io/File;
    //   123: invokestatic bt : (Ljava/io/File;)Ljava/io/InputStream;
    //   126: astore_1
    //   127: aload_1
    //   128: ifnonnull -> 265
    //   131: new java/lang/RuntimeException
    //   134: dup
    //   135: aload_0
    //   136: getfield zeid : Ljava/nio/file/Path;
    //   139: invokestatic valueOf : (Ljava/lang/Object;)Ljava/lang/String;
    //   142: astore_2
    //   143: new java/lang/StringBuilder
    //   146: dup
    //   147: invokespecial <init> : ()V
    //   150: ldc -1702298118
    //   152: ldc 314429015
    //   154: ishr
    //   155: iconst_0
    //   156: ior
    //   157: sipush #200
    //   160: iand
    //   161: new java/lang/StringBuilder
    //   164: dup
    //   165: ldc 'ᚻ芻ꊻ꺻銻躻纼캻못纼꺻못芻躻纼隻못뚻캻纼隻욻못늻纼'
    //   167: invokespecial <init> : (Ljava/lang/String;)V
    //   170: swap
    //   171: ldc -786872876
    //   173: ldc 2101778013
    //   175: ldc 962162778
    //   177: ishl
    //   178: iadd
    //   179: bipush #25
    //   181: ior
    //   182: ldc 838860859
    //   184: iand
    //   185: dup2
    //   186: if_icmpge -> 242
    //   189: pop
    //   190: dup2
    //   191: invokevirtual charAt : (I)C
    //   194: sipush #229
    //   197: iadd
    //   198: iconst_5
    //   199: iadd
    //   200: bipush #95
    //   202: ixor
    //   203: bipush #7
    //   205: iadd
    //   206: dup
    //   207: ldc 64512
    //   209: iand
    //   210: bipush #10
    //   212: ishr
    //   213: swap
    //   214: bipush #6
    //   216: ishl
    //   217: ior
    //   218: i2c
    //   219: dup
    //   220: dup2_x2
    //   221: pop2
    //   222: dup2_x2
    //   223: dup2_x1
    //   224: pop2
    //   225: invokevirtual setCharAt : (IC)V
    //   228: pop
    //   229: ldc 341011547
    //   231: ldc -1540633783
    //   233: iushr
    //   234: ldc 666039
    //   236: ixor
    //   237: iadd
    //   238: swap
    //   239: goto -> 170
    //   242: pop2
    //   243: invokevirtual toString : ()Ljava/lang/String;
    //   246: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   249: aload_2
    //   250: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   253: ldc '.'
    //   255: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   258: invokevirtual toString : ()Ljava/lang/String;
    //   261: invokespecial <init> : (Ljava/lang/String;)V
    //   264: athrow
    //   265: aload_1
    //   266: areturn
  }
  
  public String toString() {
    // Byte code:
    //   0: aload_0
    //   1: invokespecial toString : ()Ljava/lang/String;
    //   4: aload_0
    //   5: getfield zeid : Ljava/nio/file/Path;
    //   8: invokeinterface toString : ()Ljava/lang/String;
    //   13: astore_2
    //   14: astore_1
    //   15: new java/lang/StringBuilder
    //   18: dup
    //   19: invokespecial <init> : ()V
    //   22: aload_1
    //   23: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   26: ldc 1171240965
    //   28: ldc -1651443862
    //   30: ldc -313667710
    //   32: iushr
    //   33: iand
    //   34: iconst_0
    //   35: ior
    //   36: ldc -1073527228
    //   38: iand
    //   39: new java/lang/StringBuilder
    //   42: dup
    //   43: ldc 'ƧƯ'
    //   45: invokespecial <init> : (Ljava/lang/String;)V
    //   48: swap
    //   49: ldc -197024199
    //   51: ldc 22861228
    //   53: imul
    //   54: iconst_2
    //   55: ior
    //   56: ldc 1243267235
    //   58: iand
    //   59: dup2
    //   60: if_icmpge -> 112
    //   63: pop
    //   64: dup2
    //   65: invokevirtual charAt : (I)C
    //   68: sipush #135
    //   71: isub
    //   72: sipush #166
    //   75: ixor
    //   76: bipush #127
    //   78: isub
    //   79: bipush #71
    //   81: isub
    //   82: sipush #224
    //   85: ixor
    //   86: i2c
    //   87: dup
    //   88: dup2_x2
    //   89: pop2
    //   90: dup2_x2
    //   91: dup2_x1
    //   92: pop2
    //   93: invokevirtual setCharAt : (IC)V
    //   96: pop
    //   97: ldc 416635265
    //   99: ldc -1536545852
    //   101: ishl
    //   102: iconst_1
    //   103: ior
    //   104: ldc 805848013
    //   106: iand
    //   107: iadd
    //   108: swap
    //   109: goto -> 48
    //   112: pop2
    //   113: invokevirtual toString : ()Ljava/lang/String;
    //   116: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   119: aload_2
    //   120: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   123: ldc ')'
    //   125: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   128: invokevirtual toString : ()Ljava/lang/String;
    //   131: areturn
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\rpn.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */