public class sd extends Record {
  public String yen;
  
  public xj wyh;
  
  public sd(String paramString, xj paramxj) {
    this.yen = paramString;
    this.wyh = paramxj;
  }
  
  public String toString() {
    String str2 = String.valueOf(this.wyh);
    String str1 = this.yen;
    return str1 + " " + str2;
  }
  
  public boolean cfo(sd paramsd) {
    return (this == paramsd) ? true : ((paramsd == null || this.yen == null || this.wyh == null) ? false : ((this.yen.equals(paramsd.yen) && this.wyh == paramsd.wyh)));
  }
  
  public int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lsd;)I
    //   6: ireturn
  }
  
  public boolean equals(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lsd;Ljava/lang/Object;)Z
    //   7: ireturn
  }
  
  public String ker() {
    return this.yen;
  }
  
  public xj hps() {
    return this.wyh;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\sd.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */