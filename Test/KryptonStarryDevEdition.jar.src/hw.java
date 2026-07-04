import java.io.IOException;

public interface hw {
  public static final long LENGTH_UNKNOWN = -1L;
  
  int read(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) throws IOException;
  
  boolean willReadBlock();
  
  boolean isSeekable();
  
  long length();
  
  long tell();
  
  long seek(long paramLong);
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\hw.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */