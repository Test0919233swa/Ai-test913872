import net.minecraft.class_124;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2583;
import net.minecraft.class_5251;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class pw {
  public static pw olz = new pw(255, 255, 255);
  
  public static pw iig = new pw(192, 192, 192);
  
  public static pw qpu = new pw(128, 128, 128);
  
  public static pw ixb = new pw(64, 64, 64);
  
  public static pw vdw = new pw(0, 0, 0);
  
  public static pw qnj = new pw(255, 0, 0);
  
  public static pw hip = new pw(255, 175, 175);
  
  public static pw nzx = new pw(255, 200, 0);
  
  public static pw sgs = new pw(255, 255, 0);
  
  public static pw ojp = new pw(0, 255, 0);
  
  public static pw enh = new pw(255, 0, 255);
  
  public static pw wdi = new pw(0, 255, 255);
  
  public static pw pfw = new pw(0, 0, 255);
  
  public int kfl;
  
  public int smq;
  
  public int gx;
  
  public int qg;
  
  public pw() {
    this(255, 255, 255, 255);
  }
  
  public pw(int paramInt1, int paramInt2, int paramInt3) {
    this.kfl = paramInt1;
    this.smq = paramInt2;
    this.gx = paramInt3;
    this.qg = 255;
    fpuo();
  }
  
  public pw(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    this.kfl = paramInt1;
    this.smq = paramInt2;
    this.gx = paramInt3;
    this.qg = paramInt4;
    fpuo();
  }
  
  public pw(float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    this.kfl = (int)(paramFloat1 * 255.0F);
    this.smq = (int)(paramFloat2 * 255.0F);
    this.gx = (int)(paramFloat3 * 255.0F);
    this.qg = (int)(paramFloat4 * 255.0F);
    fpuo();
  }
  
  public pw(int paramInt) {
    this.kfl = bdn(paramInt);
    this.smq = xsw(paramInt);
    this.gx = xd(paramInt);
    this.qg = moq(paramInt);
  }
  
  public pw(pw parampw) {
    this.kfl = parampw.kfl;
    this.smq = parampw.smq;
    this.gx = parampw.gx;
    this.qg = parampw.qg;
  }
  
  public pw(class_124 paramclass_124) {
    if (paramclass_124.method_543()) {
      this.kfl = bdn(paramclass_124.method_532().intValue());
      this.smq = xsw(paramclass_124.method_532().intValue());
      this.gx = xd(paramclass_124.method_532().intValue());
      this.qg = moq(paramclass_124.method_532().intValue());
    } else {
      this.kfl = 255;
      this.smq = 255;
      this.gx = 255;
      this.qg = 255;
    } 
  }
  
  public pw(class_5251 paramclass_5251) {
    this.kfl = bdn(paramclass_5251.method_27716());
    this.smq = xsw(paramclass_5251.method_27716());
    this.gx = xd(paramclass_5251.method_27716());
    this.qg = moq(paramclass_5251.method_27716());
  }
  
  public pw(class_2583 paramclass_2583) {
    class_5251 class_5251 = paramclass_2583.method_10973();
    if (class_5251 == null) {
      this.kfl = 255;
      this.smq = 255;
      this.gx = 255;
      this.qg = 255;
    } else {
      this.kfl = bdn(class_5251.method_27716());
      this.smq = xsw(class_5251.method_27716());
      this.gx = xd(class_5251.method_27716());
      this.qg = moq(class_5251.method_27716());
    } 
  }
  
  public static int fam(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    return (paramInt1 << 16) + (paramInt2 << 8) + paramInt3 + (paramInt4 << 24);
  }
  
  public static int bdn(int paramInt) {
    return paramInt >> 16 & 0xFF;
  }
  
  public static int xsw(int paramInt) {
    return paramInt >> 8 & 0xFF;
  }
  
  public static int xd(int paramInt) {
    return paramInt & 0xFF;
  }
  
  public static int moq(int paramInt) {
    return paramInt >> 24 & 0xFF;
  }
  
  public static pw ppe(double paramDouble1, double paramDouble2, double paramDouble3) {
    if (paramDouble2 <= 0.0D) {
      double d9 = paramDouble3;
      double d10 = paramDouble3;
      double d11 = paramDouble3;
      return new pw((int)(d9 * 255.0D), (int)(d10 * 255.0D), (int)(d11 * 255.0D), 255);
    } 
    double d1 = paramDouble1;
    if (d1 >= 360.0D)
      d1 = 0.0D; 
    d1 /= 60.0D;
    int i = (int)d1;
    double d5 = d1 - i;
    double d2 = paramDouble3 * (1.0D - paramDouble2);
    double d3 = paramDouble3 * (1.0D - paramDouble2 * d5);
    double d4 = paramDouble3 * (1.0D - paramDouble2 * (1.0D - d5));
    switch (i) {
      case 0:
        d6 = paramDouble3;
        d7 = d4;
        d8 = d2;
        return new pw((int)(d6 * 255.0D), (int)(d7 * 255.0D), (int)(d8 * 255.0D), 255);
      case 1:
        d6 = d3;
        d7 = paramDouble3;
        d8 = d2;
        return new pw((int)(d6 * 255.0D), (int)(d7 * 255.0D), (int)(d8 * 255.0D), 255);
      case 2:
        d6 = d2;
        d7 = paramDouble3;
        d8 = d4;
        return new pw((int)(d6 * 255.0D), (int)(d7 * 255.0D), (int)(d8 * 255.0D), 255);
      case 3:
        d6 = d2;
        d7 = d3;
        d8 = paramDouble3;
        return new pw((int)(d6 * 255.0D), (int)(d7 * 255.0D), (int)(d8 * 255.0D), 255);
      case 4:
        d6 = d4;
        d7 = d2;
        d8 = paramDouble3;
        return new pw((int)(d6 * 255.0D), (int)(d7 * 255.0D), (int)(d8 * 255.0D), 255);
    } 
    double d6 = paramDouble3;
    double d7 = d2;
    double d8 = d3;
    return new pw((int)(d6 * 255.0D), (int)(d7 * 255.0D), (int)(d8 * 255.0D), 255);
  }
  
  public static float[] xxy(int paramInt1, int paramInt2, int paramInt3, float[] paramArrayOffloat) {
    float f2;
    float f3;
    if (paramArrayOffloat == null)
      paramArrayOffloat = new float[3]; 
    int i = Math.max(paramInt1, Math.max(paramInt2, paramInt3));
    int j = Math.min(paramInt1, Math.min(paramInt2, paramInt3));
    float f1 = i / 255.0F;
    if (i != 0) {
      f2 = (i - j) / i;
    } else {
      f2 = 0.0F;
    } 
    if (f2 == 0.0F) {
      f3 = 0.0F;
    } else {
      float f4 = (i - paramInt1) / (i - j);
      float f5 = (i - paramInt2) / (i - j);
      float f6 = (i - paramInt3) / (i - j);
      if (paramInt1 == i) {
        f3 = f6 - f5;
      } else if (paramInt2 == i) {
        f3 = 2.0F + f4 - f6;
      } else {
        f3 = 4.0F + f5 - f4;
      } 
      f3 /= 6.0F;
      if (f3 < 0.0F)
        f3++; 
    } 
    paramArrayOffloat[0] = f3;
    paramArrayOffloat[1] = f2;
    paramArrayOffloat[2] = f1;
    return paramArrayOffloat;
  }
  
  public static int dag(float paramFloat1, float paramFloat2, float paramFloat3) {
    int i = 0;
    int j = 0;
    int k = 0;
    if (paramFloat2 == 0.0F) {
      i = j = k = (int)(paramFloat3 * 255.0F + 0.5F);
    } else {
      float f1 = (paramFloat1 - (float)Math.floor(paramFloat1)) * 6.0F;
      float f2 = f1 - (float)Math.floor(f1);
      float f3 = paramFloat3 * (1.0F - paramFloat2);
      float f4 = paramFloat3 * (1.0F - paramFloat2 * f2);
      float f5 = paramFloat3 * (1.0F - paramFloat2 * (1.0F - f2));
      switch ((int)f1) {
        case 0:
          i = (int)(paramFloat3 * 255.0F + 0.5F);
          j = (int)(f5 * 255.0F + 0.5F);
          k = (int)(f3 * 255.0F + 0.5F);
          break;
        case 1:
          i = (int)(f4 * 255.0F + 0.5F);
          j = (int)(paramFloat3 * 255.0F + 0.5F);
          k = (int)(f3 * 255.0F + 0.5F);
          break;
        case 2:
          i = (int)(f3 * 255.0F + 0.5F);
          j = (int)(paramFloat3 * 255.0F + 0.5F);
          k = (int)(f5 * 255.0F + 0.5F);
          break;
        case 3:
          i = (int)(f3 * 255.0F + 0.5F);
          j = (int)(f4 * 255.0F + 0.5F);
          k = (int)(paramFloat3 * 255.0F + 0.5F);
          break;
        case 4:
          i = (int)(f5 * 255.0F + 0.5F);
          j = (int)(f3 * 255.0F + 0.5F);
          k = (int)(paramFloat3 * 255.0F + 0.5F);
          break;
        case 5:
          i = (int)(paramFloat3 * 255.0F + 0.5F);
          j = (int)(f3 * 255.0F + 0.5F);
          k = (int)(f4 * 255.0F + 0.5F);
          break;
      } 
    } 
    return 0xFF000000 | i << 16 | j << 8 | k;
  }
  
  public static pw rqtv(float paramFloat1, float paramFloat2, float paramFloat3) {
    int i = dag(paramFloat1, paramFloat2, paramFloat3);
    return new pw(i >> 16 & 0xFF, i >> 8 & 0xFF, i & 0xFF, 255);
  }
  
  public pw ojk(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    this.kfl = paramInt1;
    this.smq = paramInt2;
    this.gx = paramInt3;
    this.qg = paramInt4;
    fpuo();
    return this;
  }
  
  public pw kbs(int paramInt) {
    this.kfl = paramInt;
    fpuo();
    return this;
  }
  
  public pw ocm(int paramInt) {
    this.smq = paramInt;
    fpuo();
    return this;
  }
  
  public pw hoh(int paramInt) {
    this.gx = paramInt;
    fpuo();
    return this;
  }
  
  public pw pd(int paramInt) {
    this.qg = paramInt;
    fpuo();
    return this;
  }
  
  public pw tu(pw parampw) {
    this.kfl = parampw.kfl;
    this.smq = parampw.smq;
    this.gx = parampw.gx;
    this.qg = parampw.qg;
    fpuo();
    return this;
  }
  
  public boolean tbw(String paramString) {
    String[] arrayOfString = paramString.split(",");
    if (arrayOfString.length != 3 && arrayOfString.length != 4)
      return false; 
    try {
      int i = Integer.parseInt(arrayOfString[0]);
      int j = Integer.parseInt(arrayOfString[1]);
      int k = Integer.parseInt(arrayOfString[2]);
      int m = (arrayOfString.length == 4) ? Integer.parseInt(arrayOfString[3]) : this.qg;
      this.kfl = i;
      this.smq = j;
      this.gx = k;
      this.qg = m;
      return true;
    } catch (NumberFormatException numberFormatException) {
      return false;
    } 
  }
  
  public pw cbaa() {
    return new pw(this.kfl, this.smq, this.gx, this.qg);
  }
  
  public class_5251 zgo() {
    return class_5251.method_27717(jrs());
  }
  
  public class_2583 ezy() {
    return class_2583.field_24360.method_27703(zgo());
  }
  
  public class_2583 ivf(class_2583 paramclass_2583) {
    return paramclass_2583.method_27703(zgo());
  }
  
  public int jtr() {
    return this.kfl;
  }
  
  public int kj() {
    return this.smq;
  }
  
  public int lgv() {
    return this.gx;
  }
  
  public int ly() {
    return this.qg;
  }
  
  public int lil() {
    return jrs();
  }
  
  public pw rhj() {
    byte b = 3;
    int i = this.kfl;
    int j = this.smq;
    int k = this.gx;
    if (i == 0 && j == 0 && k == 0)
      return new pw(b, b, b, this.qg); 
    if (i > 0 && i < b)
      i = b; 
    if (j > 0 && j < b)
      j = b; 
    if (k > 0 && k < b)
      k = b; 
    return new pw(Math.min((int)(i / 0.7D), 255), Math.min((int)(j / 0.7D), 255), Math.min((int)(k / 0.7D), 255), this.qg);
  }
  
  public pw iz() {
    return new pw(Math.max((int)(this.kfl * 0.7D), 0), Math.max((int)(this.smq * 0.7D), 0), Math.max((int)(this.gx * 0.7D), 0), this.qg);
  }
  
  public void fpuo() {
    if (this.kfl < 0) {
      this.kfl = 0;
    } else if (this.kfl > 255) {
      this.kfl = 255;
    } 
    if (this.smq < 0) {
      this.smq = 0;
    } else if (this.smq > 255) {
      this.smq = 255;
    } 
    if (this.gx < 0) {
      this.gx = 0;
    } else if (this.gx > 255) {
      this.gx = 255;
    } 
    if (this.qg < 0) {
      this.qg = 0;
    } else if (this.qg > 255) {
      this.qg = 255;
    } 
  }
  
  public class_243 vsn() {
    return new class_243(this.kfl / 255.0D, this.smq / 255.0D, this.gx / 255.0D);
  }
  
  public Vector3f yzi() {
    return new Vector3f(this.kfl / 255.0F, this.smq / 255.0F, this.gx / 255.0F);
  }
  
  public Vector4f gava() {
    return new Vector4f(this.kfl / 255.0F, this.smq / 255.0F, this.gx / 255.0F, this.qg / 255.0F);
  }
  
  public int jrs() {
    return fam(this.kfl, this.smq, this.gx, this.qg);
  }
  
  public class_2487 cbx() {
    class_2487 class_2487 = new class_2487();
    class_2487.method_10569("r", this.kfl);
    class_2487.method_10569("g", this.smq);
    class_2487.method_10569("b", this.gx);
    class_2487.method_10569("a", this.qg);
    return class_2487;
  }
  
  public pw wwr(class_2487 paramclass_2487) {
    this.kfl = paramclass_2487.method_68083("r", 0);
    this.smq = paramclass_2487.method_68083("g", 0);
    this.gx = paramclass_2487.method_68083("b", 0);
    this.qg = paramclass_2487.method_68083("a", 0);
    fpuo();
    return this;
  }
  
  public String toString() {
    int m = this.qg;
    int k = this.gx;
    int j = this.smq;
    int i = this.kfl;
    return i + " " + j + " " + k + " " + m;
  }
  
  public boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (paramObject == null || getClass() != paramObject.getClass())
      return false; 
    pw pw1 = (pw)paramObject;
    return (this.kfl == pw1.kfl && this.smq == pw1.smq && this.gx == pw1.gx && this.qg == pw1.qg);
  }
  
  public int hashCode() {
    null = this.kfl;
    null = 31 * null + this.smq;
    null = 31 * null + this.gx;
    return 31 * null + this.qg;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\pw.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */