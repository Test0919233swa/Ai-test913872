public interface kz {
  public static final int UPDATE_FRAME_COUNT = 1;
  
  public static final int UPDATE_CONVERT_COMPLETE = 2;
  
  void converterUpdate(int paramInt1, int paramInt2, int paramInt3);
  
  void parsedFrame(int paramInt, zb paramzb);
  
  void readFrame(int paramInt, zb paramzb);
  
  void decodedFrame(int paramInt, zb paramzb, qp paramqp);
  
  boolean converterException(Throwable paramThrowable);
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\kz.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */