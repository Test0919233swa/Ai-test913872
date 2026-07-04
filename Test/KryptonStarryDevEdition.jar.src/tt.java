public enum tt {
  fqw, kg, mko;
  
  public boolean qg() {
    return (this == fqw || this == mko);
  }
  
  public boolean bhr() {
    return (this == kg || this == mko);
  }
  
  static {
    // Byte code:
    //   0: new tt
    //   3: dup
    //   4: ldc -1449584384
    //   6: ldc 1340257813
    //   8: iadd
    //   9: ldc -109326571
    //   11: ixor
    //   12: new java/lang/StringBuilder
    //   15: dup
    //   16: ldc 'ၻఛ஻ಛ୛'
    //   18: invokespecial <init> : (Ljava/lang/String;)V
    //   21: swap
    //   22: ldc -1966888418
    //   24: ldc 2111956028
    //   26: ixor
    //   27: iconst_5
    //   28: ior
    //   29: ldc 5058781
    //   31: iand
    //   32: dup2
    //   33: if_icmpge -> 90
    //   36: pop
    //   37: dup2
    //   38: invokevirtual charAt : (I)C
    //   41: bipush #27
    //   43: isub
    //   44: dup
    //   45: ldc 65504
    //   47: iand
    //   48: iconst_5
    //   49: ishr
    //   50: swap
    //   51: bipush #11
    //   53: ishl
    //   54: ior
    //   55: iconst_0
    //   56: ixor
    //   57: sipush #252
    //   60: ixor
    //   61: bipush #51
    //   63: isub
    //   64: i2c
    //   65: dup
    //   66: dup2_x2
    //   67: pop2
    //   68: dup2_x2
    //   69: dup2_x1
    //   70: pop2
    //   71: invokevirtual setCharAt : (IC)V
    //   74: pop
    //   75: ldc -509018933
    //   77: ldc 1168362495
    //   79: ishl
    //   80: iconst_1
    //   81: ior
    //   82: ldc 1450263185
    //   84: iand
    //   85: iadd
    //   86: swap
    //   87: goto -> 21
    //   90: pop2
    //   91: invokevirtual toString : ()Ljava/lang/String;
    //   94: iconst_0
    //   95: invokespecial <init> : (Ljava/lang/String;I)V
    //   98: putstatic tt.fqw : Ltt;
    //   101: new tt
    //   104: dup
    //   105: ldc 2023678832
    //   107: ldc -1560061842
    //   109: ishl
    //   110: ldc -1193541632
    //   112: ixor
    //   113: new java/lang/StringBuilder
    //   116: dup
    //   117: ldc 'ｆ｀］＼Ｆ'
    //   119: invokespecial <init> : (Ljava/lang/String;)V
    //   122: swap
    //   123: ldc -564859470
    //   125: ldc 122299713
    //   127: ior
    //   128: iconst_4
    //   129: ior
    //   130: ldc 10551813
    //   132: iand
    //   133: dup2
    //   134: if_icmpge -> 186
    //   137: pop
    //   138: dup2
    //   139: invokevirtual charAt : (I)C
    //   142: bipush #70
    //   144: iadd
    //   145: sipush #144
    //   148: isub
    //   149: sipush #160
    //   152: iadd
    //   153: sipush #132
    //   156: iadd
    //   157: bipush #115
    //   159: ixor
    //   160: i2c
    //   161: dup
    //   162: dup2_x2
    //   163: pop2
    //   164: dup2_x2
    //   165: dup2_x1
    //   166: pop2
    //   167: invokevirtual setCharAt : (IC)V
    //   170: pop
    //   171: ldc -154565491
    //   173: ldc 1602123239
    //   175: isub
    //   176: iconst_1
    //   177: ior
    //   178: ldc 136331545
    //   180: iand
    //   181: iadd
    //   182: swap
    //   183: goto -> 122
    //   186: pop2
    //   187: invokevirtual toString : ()Ljava/lang/String;
    //   190: iconst_1
    //   191: invokespecial <init> : (Ljava/lang/String;I)V
    //   194: putstatic tt.kg : Ltt;
    //   197: new tt
    //   200: dup
    //   201: ldc -1541290428
    //   203: ldc -1498307279
    //   205: iadd
    //   206: ldc 1255369589
    //   208: ixor
    //   209: new java/lang/StringBuilder
    //   212: dup
    //   213: ldc '㼲缽뼾뼻'
    //   215: invokespecial <init> : (Ljava/lang/String;)V
    //   218: swap
    //   219: ldc -1629889034
    //   221: ldc -1940705861
    //   223: ldc 13630202
    //   225: iadd
    //   226: iushr
    //   227: iconst_0
    //   228: ior
    //   229: ldc -2105236723
    //   231: iand
    //   232: dup2
    //   233: if_icmpge -> 306
    //   236: pop
    //   237: dup2
    //   238: invokevirtual charAt : (I)C
    //   241: sipush #220
    //   244: iadd
    //   245: dup
    //   246: ldc 61440
    //   248: iand
    //   249: bipush #12
    //   251: ishr
    //   252: swap
    //   253: iconst_4
    //   254: ishl
    //   255: ior
    //   256: bipush #36
    //   258: iadd
    //   259: dup
    //   260: ldc 65408
    //   262: iand
    //   263: bipush #7
    //   265: ishr
    //   266: swap
    //   267: bipush #9
    //   269: ishl
    //   270: ior
    //   271: dup
    //   272: ldc 63488
    //   274: iand
    //   275: bipush #11
    //   277: ishr
    //   278: swap
    //   279: iconst_5
    //   280: ishl
    //   281: ior
    //   282: i2c
    //   283: dup
    //   284: dup2_x2
    //   285: pop2
    //   286: dup2_x2
    //   287: dup2_x1
    //   288: pop2
    //   289: invokevirtual setCharAt : (IC)V
    //   292: pop
    //   293: ldc 564408932
    //   295: ldc -1069936231
    //   297: ishl
    //   298: ldc -939524095
    //   300: ixor
    //   301: iadd
    //   302: swap
    //   303: goto -> 218
    //   306: pop2
    //   307: invokevirtual toString : ()Ljava/lang/String;
    //   310: iconst_2
    //   311: invokespecial <init> : (Ljava/lang/String;I)V
    //   314: putstatic tt.mko : Ltt;
    //   317: invokestatic zx : ()[Ltt;
    //   320: putstatic tt.jg : [Ltt;
    //   323: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\tt.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */