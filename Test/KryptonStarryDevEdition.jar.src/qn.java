import java.io.InputStream;

public class qn extends kj {
  public String nb;
  
  public qn(sd paramsd, String paramString) {
    super(paramsd);
    this.nb = paramString;
  }
  
  public InputStream xf() {
    // Byte code:
    //   0: aload_0
    //   1: getfield nb : Ljava/lang/String;
    //   4: invokestatic aje : (Ljava/lang/String;)Ljava/io/InputStream;
    //   7: astore_1
    //   8: aload_1
    //   9: ifnonnull -> 141
    //   12: new java/lang/RuntimeException
    //   15: dup
    //   16: aload_0
    //   17: getfield nb : Ljava/lang/String;
    //   20: astore_2
    //   21: new java/lang/StringBuilder
    //   24: dup
    //   25: invokespecial <init> : ()V
    //   28: ldc 573242443
    //   30: ldc -1838155115
    //   32: isub
    //   33: iconst_0
    //   34: ior
    //   35: ldc 1615076873
    //   37: iand
    //   38: new java/lang/StringBuilder
    //   41: dup
    //   42: ldc '肻点₹낹ꂹꂸႹ₹Ⴙꂹ삹낸点₹ꂸ点¹肹Ⴙ¹ꂸ'
    //   44: invokespecial <init> : (Ljava/lang/String;)V
    //   47: swap
    //   48: ldc 1644184080
    //   50: ldc 236276214
    //   52: ishl
    //   53: bipush #28
    //   55: ior
    //   56: ldc 1115251135
    //   58: iand
    //   59: dup2
    //   60: if_icmpge -> 118
    //   63: pop
    //   64: dup2
    //   65: invokevirtual charAt : (I)C
    //   68: sipush #156
    //   71: ixor
    //   72: bipush #56
    //   74: ixor
    //   75: dup
    //   76: ldc 61440
    //   78: iand
    //   79: bipush #12
    //   81: ishr
    //   82: swap
    //   83: iconst_4
    //   84: ishl
    //   85: ior
    //   86: sipush #254
    //   89: ixor
    //   90: sipush #192
    //   93: isub
    //   94: i2c
    //   95: dup
    //   96: dup2_x2
    //   97: pop2
    //   98: dup2_x2
    //   99: dup2_x1
    //   100: pop2
    //   101: invokevirtual setCharAt : (IC)V
    //   104: pop
    //   105: ldc 639092376
    //   107: ldc -140281472
    //   109: ixor
    //   110: ldc -776683751
    //   112: ixor
    //   113: iadd
    //   114: swap
    //   115: goto -> 47
    //   118: pop2
    //   119: invokevirtual toString : ()Ljava/lang/String;
    //   122: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   125: aload_2
    //   126: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   129: ldc '.'
    //   131: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   134: invokevirtual toString : ()Ljava/lang/String;
    //   137: invokespecial <init> : (Ljava/lang/String;)V
    //   140: athrow
    //   141: aload_1
    //   142: areturn
  }
  
  public String toString() {
    // Byte code:
    //   0: aload_0
    //   1: invokespecial toString : ()Ljava/lang/String;
    //   4: astore_1
    //   5: new java/lang/StringBuilder
    //   8: dup
    //   9: invokespecial <init> : ()V
    //   12: aload_1
    //   13: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   16: ldc 1894998812
    //   18: ldc -1494282723
    //   20: isub
    //   21: ldc -905685761
    //   23: ixor
    //   24: new java/lang/StringBuilder
    //   27: dup
    //   28: ldc '瀍选쀊\\t《뀊\\t倊\\r'
    //   30: invokespecial <init> : (Ljava/lang/String;)V
    //   33: swap
    //   34: ldc -1539684321
    //   36: ldc 1884644119
    //   38: swap
    //   39: isub
    //   40: iconst_2
    //   41: ior
    //   42: ldc 816054286
    //   44: iand
    //   45: dup2
    //   46: if_icmpge -> 113
    //   49: pop
    //   50: dup2
    //   51: invokevirtual charAt : (I)C
    //   54: sipush #223
    //   57: isub
    //   58: dup
    //   59: iconst_0
    //   60: iand
    //   61: bipush #16
    //   63: ishr
    //   64: swap
    //   65: iconst_0
    //   66: ishl
    //   67: ior
    //   68: sipush #214
    //   71: ixor
    //   72: dup
    //   73: ldc 61440
    //   75: iand
    //   76: bipush #12
    //   78: ishr
    //   79: swap
    //   80: iconst_4
    //   81: ishl
    //   82: ior
    //   83: sipush #154
    //   86: iadd
    //   87: i2c
    //   88: dup
    //   89: dup2_x2
    //   90: pop2
    //   91: dup2_x2
    //   92: dup2_x1
    //   93: pop2
    //   94: invokevirtual setCharAt : (IC)V
    //   97: pop
    //   98: ldc -716694535
    //   100: ldc -1966168483
    //   102: imul
    //   103: iconst_0
    //   104: ior
    //   105: ldc 101212163
    //   107: iand
    //   108: iadd
    //   109: swap
    //   110: goto -> 33
    //   113: pop2
    //   114: invokevirtual toString : ()Ljava/lang/String;
    //   117: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   120: invokevirtual toString : ()Ljava/lang/String;
    //   123: areturn
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\qn.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */