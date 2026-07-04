public class vko {
  public static void jmo(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6, double paramDouble7, double paramDouble8, pw parampw1, pw parampw2, double paramDouble9) {
    if (paramDouble9 <= 0.0D)
      return; 
    if (paramDouble3 < paramDouble1) {
      double d = paramDouble1;
      paramDouble1 = paramDouble3;
      paramDouble3 = d;
    } 
    if (paramDouble4 < paramDouble2) {
      double d = paramDouble2;
      paramDouble2 = paramDouble4;
      paramDouble4 = d;
    } 
    double d1 = paramDouble3 - paramDouble1;
    double d2 = paramDouble4 - paramDouble2;
    if (d1 <= 0.0D || d2 <= 0.0D)
      return; 
    paramDouble9 = Math.min(paramDouble9, Math.min(d1, d2) / 2.0D);
    double d3 = Math.min(d1, d2) / 2.0D;
    paramDouble5 = Math.max(0.0D, Math.min(paramDouble5, d3));
    paramDouble6 = Math.max(0.0D, Math.min(paramDouble6, d3));
    paramDouble7 = Math.max(0.0D, Math.min(paramDouble7, d3));
    paramDouble8 = Math.max(0.0D, Math.min(paramDouble8, d3));
    double d4 = paramDouble1 + paramDouble9;
    double d5 = paramDouble2 + paramDouble9;
    double d6 = paramDouble3 - paramDouble9;
    double d7 = paramDouble4 - paramDouble9;
    double d8 = Math.max(0.0D, paramDouble5 - paramDouble9);
    double d9 = Math.max(0.0D, paramDouble6 - paramDouble9);
    double d10 = Math.max(0.0D, paramDouble7 - paramDouble9);
    double d11 = Math.max(0.0D, paramDouble8 - paramDouble9);
    int i = (int)Math.ceil(paramDouble2);
    int j = (int)Math.floor(paramDouble4);
    int k = (int)Math.ceil(d5);
    int m = (int)Math.floor(d7);
    boolean bool = xa.so.bsw();
    if (!bool)
      xa.so.ceb(); 
    for (int n = i; n < j; n++) {
      double d12 = n + 0.5D;
      double d13 = (d12 - paramDouble2) / d2;
      pw pw1 = bhv(parampw1, parampw2, (float)d13);
      double d14 = qab(paramDouble1, paramDouble2, paramDouble4, d12, paramDouble5, paramDouble7);
      double d15 = lfa(paramDouble3, paramDouble2, paramDouble4, d12, paramDouble6, paramDouble8);
      int i1 = (int)Math.ceil(d14);
      int i2 = (int)Math.floor(d15);
      if (i2 > i1)
        if (n < k || n >= m) {
          xa.so.ejsz(i1, n, (i2 - i1), 1.0D, pw1);
        } else {
          double d16 = qab(d4, d5, d7, d12, d8, d10);
          double d17 = lfa(d6, d5, d7, d12, d9, d11);
          int i3 = (int)Math.ceil(d16);
          int i4 = (int)Math.floor(d17);
          if (i3 > i1)
            xa.so.ejsz(i1, n, (Math.min(i3, i2) - i1), 1.0D, pw1); 
          if (i2 > i4)
            xa.so.ejsz(Math.max(i4, i1), n, (i2 - Math.max(i4, i1)), 1.0D, pw1); 
        }  
    } 
    if (!bool)
      xa.so.xrk(); 
  }
  
  public static void lwi(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, pw parampw1, pw parampw2, double paramDouble6) {
    jmo(paramDouble1, paramDouble2, paramDouble3, paramDouble4, paramDouble5, paramDouble5, paramDouble5, paramDouble5, parampw1, parampw2, paramDouble6);
  }
  
  public static pw bhv(pw parampw1, pw parampw2, float paramFloat) {
    if (paramFloat < 0.0F) {
      paramFloat = 0.0F;
    } else if (paramFloat > 1.0F) {
      paramFloat = 1.0F;
    } 
    int i = (int)(parampw1.kfl + (parampw2.kfl - parampw1.kfl) * paramFloat);
    int j = (int)(parampw1.smq + (parampw2.smq - parampw1.smq) * paramFloat);
    int k = (int)(parampw1.gx + (parampw2.gx - parampw1.gx) * paramFloat);
    int m = (int)(parampw1.qg + (parampw2.qg - parampw1.qg) * paramFloat);
    return new pw(i, j, k, m);
  }
  
  public static double qab(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6) {
    if (paramDouble4 < paramDouble2 + paramDouble5) {
      double d = paramDouble2 + paramDouble5 - paramDouble4;
      return paramDouble1 + paramDouble5 - Math.sqrt(Math.max(0.0D, paramDouble5 * paramDouble5 - d * d));
    } 
    if (paramDouble4 > paramDouble3 - paramDouble6) {
      double d = paramDouble4 - paramDouble3 - paramDouble6;
      return paramDouble1 + paramDouble6 - Math.sqrt(Math.max(0.0D, paramDouble6 * paramDouble6 - d * d));
    } 
    return paramDouble1;
  }
  
  public static double lfa(double paramDouble1, double paramDouble2, double paramDouble3, double paramDouble4, double paramDouble5, double paramDouble6) {
    if (paramDouble4 < paramDouble2 + paramDouble5) {
      double d = paramDouble2 + paramDouble5 - paramDouble4;
      return paramDouble1 - paramDouble5 + Math.sqrt(Math.max(0.0D, paramDouble5 * paramDouble5 - d * d));
    } 
    if (paramDouble4 > paramDouble3 - paramDouble6) {
      double d = paramDouble4 - paramDouble3 - paramDouble6;
      return paramDouble1 - paramDouble6 + Math.sqrt(Math.max(0.0D, paramDouble6 * paramDouble6 - d * d));
    } 
    return paramDouble1;
  }
  
  static {
  
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\vko.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */