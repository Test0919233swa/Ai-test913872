public class bc {
  public static pw ruo(int paramInt1, int paramInt2) {
    pw pw = izs.duf.m();
    int i = pw.kfl;
    int j = pw.smq;
    int k = pw.gx;
    return izs.uqa.ax() ? qje(paramInt2, paramInt1) : (izs.lis.ax() ? plz(new pw(i, j, k, paramInt1), paramInt2, 20) : new pw(i, j, k, paramInt1));
  }
  
  public static pw qje(int paramInt1, int paramInt2) {
    pw pw = pw.rqtv((float)((System.currentTimeMillis() * 3L + (paramInt1 * 175)) % 7200L) / 7200.0F, 0.6F, 1.0F);
    return new pw(pw.kfl, pw.smq, pw.gx, paramInt2);
  }
  
  public static pw plz(pw parampw, int paramInt1, int paramInt2) {
    float[] arrayOfFloat = new float[3];
    pw.xxy(parampw.kfl, parampw.smq, parampw.gx, arrayOfFloat);
    float f = Math.abs(((float)(System.currentTimeMillis() % 2000L) / 1000.0F + paramInt1 / paramInt2 * 2.0F) % 2.0F - 1.0F);
    arrayOfFloat[2] = 0.25F + 0.75F * f % 2.0F;
    int i = pw.dag(arrayOfFloat[0], arrayOfFloat[1], arrayOfFloat[2]);
    return new pw(i >> 16 & 0xFF, i >> 8 & 0xFF, i & 0xFF, parampw.qg);
  }
  
  public static pw vb(float paramFloat, pw parampw1, pw parampw2) {
    return new pw((int)qok.vep(paramFloat, parampw2.kfl, parampw1.kfl), (int)qok.vep(paramFloat, parampw2.smq, parampw1.smq), (int)qok.vep(paramFloat, parampw2.gx, parampw1.gx));
  }
  
  public static pw wzv(float paramFloat, int paramInt, pw parampw) {
    return new pw(parampw.kfl, parampw.smq, parampw.gx, (int)qok.vep(paramFloat, parampw.qg, paramInt));
  }
  
  public static pw jyq(pw parampw1, pw parampw2, float paramFloat) {
    int i = pc(Math.round(parampw1.kfl + paramFloat * (parampw2.kfl - parampw1.kfl)), 0, 255);
    int j = pc(Math.round(parampw1.smq + paramFloat * (parampw2.smq - parampw1.smq)), 0, 255);
    int k = pc(Math.round(parampw1.gx + paramFloat * (parampw2.gx - parampw1.gx)), 0, 255);
    int m = pc(Math.round(parampw1.qg + paramFloat * (parampw2.qg - parampw1.qg)), 0, 255);
    return new pw(i, j, k, m);
  }
  
  public static int pc(int paramInt1, int paramInt2, int paramInt3) {
    return Math.max(paramInt2, Math.min(paramInt3, paramInt1));
  }
  
  public static int td(int paramInt1, int paramInt2, float paramFloat) {
    int i = paramInt1 >> 24 & 0xFF;
    int j = paramInt2 >> 24 & 0xFF;
    int k = paramInt1 >> 16 & 0xFF;
    int m = paramInt2 >> 16 & 0xFF;
    int n = paramInt1 >> 8 & 0xFF;
    int i1 = paramInt2 >> 8 & 0xFF;
    int i2 = paramInt1 & 0xFF;
    int i3 = paramInt2 & 0xFF;
    int i4 = pc(Math.round(i + paramFloat * (j - i)), 0, 255);
    int i5 = pc(Math.round(k + paramFloat * (m - k)), 0, 255);
    int i6 = pc(Math.round(n + paramFloat * (i1 - n)), 0, 255);
    int i7 = pc(Math.round(i2 + paramFloat * (i3 - i2)), 0, 255);
    return i4 << 24 | i5 << 16 | i6 << 8 | i7;
  }
  
  static {
  
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\bc.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */