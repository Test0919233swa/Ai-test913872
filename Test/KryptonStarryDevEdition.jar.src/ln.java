import java.util.ArrayList;
import java.util.List;

public class ln {
  public String nb;
  
  public List wvm = new ArrayList();
  
  public ln(String paramString) {
    this.nb = paramString;
  }
  
  public boolean djx(kj paramkj) {
    return this.wvm.add(paramkj);
  }
  
  public boolean kjy(xj paramxj) {
    return (fg(paramxj) != null);
  }
  
  public kj fg(xj paramxj) {
    if (paramxj == null)
      return null; 
    for (kj kj : this.wvm) {
      if (kj.afa.hps().equals(paramxj))
        return kj; 
    } 
    return null;
  }
  
  public String iro() {
    return this.nb;
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\ln.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */