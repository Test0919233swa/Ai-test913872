import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

public class xcl {
  public VertexFormat pbv;
  
  public int rpqv;
  
  public double htv = 1.0D;
  
  public ByteBuffer wc = null;
  
  public long vte;
  
  public long zkv;
  
  public ByteBuffer pbx = null;
  
  public long hwf;
  
  public int noh;
  
  public int jfp;
  
  public boolean us;
  
  public double onm;
  
  public double hlj;
  
  public xcl(RenderPipeline paramRenderPipeline) {
    this(paramRenderPipeline.getVertexFormat(), paramRenderPipeline.getVertexFormatMode());
  }
  
  public xcl(VertexFormat paramVertexFormat, VertexFormat.class_5596 paramclass_5596) {
    this.pbv = paramVertexFormat;
    this.rpqv = paramVertexFormat.getVertexSize();
  }
  
  public xcl(VertexFormat paramVertexFormat, VertexFormat.class_5596 paramclass_5596, int paramInt1, int paramInt2) {
    this(paramVertexFormat, paramclass_5596);
    hpa(paramInt1, paramInt2);
  }
  
  public void zag() {
    // Byte code:
    //   0: aload_0
    //   1: getfield us : Z
    //   4: ifeq -> 121
    //   7: new java/lang/IllegalStateException
    //   10: dup
    //   11: ldc 176145869
    //   13: ldc -233761057
    //   15: ldc 916351940
    //   17: ishl
    //   18: iand
    //   19: ldc 1131968
    //   21: ixor
    //   22: new java/lang/StringBuilder
    //   25: dup
    //   26: ldc '₏ₕꂐ悇悔ₕꂕₖ悗₆ꂔₔₕꂑₖₕₔ悐ₕₔₒ悔ₑₖₖ悗ꂕ悇'
    //   28: invokespecial <init> : (Ljava/lang/String;)V
    //   31: swap
    //   32: ldc -316157001
    //   34: ldc 903518291
    //   36: ldc -1491315894
    //   38: ixor
    //   39: ishr
    //   40: bipush #41
    //   42: ior
    //   43: bipush #43
    //   45: iand
    //   46: dup2
    //   47: if_icmpge -> 113
    //   50: pop
    //   51: dup2
    //   52: invokevirtual charAt : (I)C
    //   55: bipush #100
    //   57: ixor
    //   58: sipush #205
    //   61: isub
    //   62: dup
    //   63: ldc 61440
    //   65: iand
    //   66: bipush #12
    //   68: ishr
    //   69: swap
    //   70: iconst_4
    //   71: ishl
    //   72: ior
    //   73: sipush #174
    //   76: isub
    //   77: dup
    //   78: ldc 65532
    //   80: iand
    //   81: iconst_2
    //   82: ishr
    //   83: swap
    //   84: bipush #14
    //   86: ishl
    //   87: ior
    //   88: i2c
    //   89: dup
    //   90: dup2_x2
    //   91: pop2
    //   92: dup2_x2
    //   93: dup2_x1
    //   94: pop2
    //   95: invokevirtual setCharAt : (IC)V
    //   98: pop
    //   99: ldc 2119793981
    //   101: dup
    //   102: ixor
    //   103: iconst_1
    //   104: ior
    //   105: ldc -1796522563
    //   107: iand
    //   108: iadd
    //   109: swap
    //   110: goto -> 31
    //   113: pop2
    //   114: invokevirtual toString : ()Ljava/lang/String;
    //   117: invokespecial <init> : (Ljava/lang/String;)V
    //   120: athrow
    //   121: aload_0
    //   122: aload_0
    //   123: getfield vte : J
    //   126: putfield zkv : J
    //   129: aload_0
    //   130: iconst_0
    //   131: putfield noh : I
    //   134: aload_0
    //   135: iconst_0
    //   136: putfield jfp : I
    //   139: aload_0
    //   140: iconst_1
    //   141: putfield us : Z
    //   144: getstatic gpz.nnb : Z
    //   147: ifeq -> 185
    //   150: getstatic fa.lr : Ljava/lang/Object;
    //   153: checkcast net/minecraft/class_310
    //   156: getfield field_1773 : Lnet/minecraft/class_757;
    //   159: invokevirtual method_19418 : ()Lnet/minecraft/class_4184;
    //   162: invokevirtual method_71156 : ()Lnet/minecraft/class_243;
    //   165: astore_1
    //   166: aload_0
    //   167: aload_1
    //   168: getfield field_1352 : D
    //   171: putfield onm : D
    //   174: aload_0
    //   175: aload_1
    //   176: getfield field_1350 : D
    //   179: putfield hlj : D
    //   182: goto -> 195
    //   185: aload_0
    //   186: dconst_0
    //   187: putfield onm : D
    //   190: aload_0
    //   191: dconst_0
    //   192: putfield hlj : D
    //   195: return
  }
  
  public xcl gqf(double paramDouble1, double paramDouble2, double paramDouble3) {
    long l = this.zkv;
    MemoryUtil.memPutFloat(l, (float)(paramDouble1 - this.onm));
    MemoryUtil.memPutFloat(l + 4L, (float)paramDouble2);
    MemoryUtil.memPutFloat(l + 8L, (float)(paramDouble3 - this.hlj));
    this.zkv += 12L;
    return this;
  }
  
  public xcl dky(double paramDouble1, double paramDouble2) {
    long l = this.zkv;
    MemoryUtil.memPutFloat(l, (float)paramDouble1);
    MemoryUtil.memPutFloat(l + 4L, (float)paramDouble2);
    this.zkv += 8L;
    return this;
  }
  
  public xcl cmk(float paramFloat1, float paramFloat2) {
    long l = this.zkv;
    MemoryUtil.memPutFloat(l, paramFloat1);
    MemoryUtil.memPutFloat(l + 4L, paramFloat2);
    this.zkv += 8L;
    return this;
  }
  
  public xcl arf(pw parampw) {
    long l = this.zkv;
    MemoryUtil.memPutByte(l, (byte)parampw.kfl);
    MemoryUtil.memPutByte(l + 1L, (byte)parampw.smq);
    MemoryUtil.memPutByte(l + 2L, (byte)parampw.gx);
    MemoryUtil.memPutByte(l + 3L, (byte)(int)(parampw.qg * (float)this.htv));
    this.zkv += 4L;
    return this;
  }
  
  public int zea() {
    return this.noh++;
  }
  
  public void rlw(int paramInt1, int paramInt2) {
    long l = this.hwf + this.jfp * 4L;
    MemoryUtil.memPutInt(l, paramInt1);
    MemoryUtil.memPutInt(l + 4L, paramInt2);
    this.jfp += 2;
  }
  
  public void uhx(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    long l = this.hwf + this.jfp * 4L;
    MemoryUtil.memPutInt(l, paramInt1);
    MemoryUtil.memPutInt(l + 4L, paramInt2);
    MemoryUtil.memPutInt(l + 8L, paramInt3);
    MemoryUtil.memPutInt(l + 12L, paramInt3);
    MemoryUtil.memPutInt(l + 16L, paramInt4);
    MemoryUtil.memPutInt(l + 20L, paramInt1);
    this.jfp += 6;
  }
  
  public void jj(int paramInt1, int paramInt2, int paramInt3) {
    long l = this.hwf + this.jfp * 4L;
    MemoryUtil.memPutInt(l, paramInt1);
    MemoryUtil.memPutInt(l + 4L, paramInt2);
    MemoryUtil.memPutInt(l + 8L, paramInt3);
    this.jfp += 3;
  }
  
  public void asd() {
    fyg(4, 6);
  }
  
  public void hks() {
    fyg(3, 3);
  }
  
  public void nc() {
    fyg(2, 2);
  }
  
  public void fyg(int paramInt1, int paramInt2) {
    if (this.wc == null || this.pbx == null) {
      hpa(1024, 2048);
      return;
    } 
    if ((this.noh + paramInt1) * this.rpqv >= this.wc.capacity()) {
      int i = bnb();
      int j = Math.max(this.wc.capacity() * 2, this.wc.capacity() + paramInt1 * this.rpqv);
      ByteBuffer byteBuffer = BufferUtils.createByteBuffer(j);
      MemoryUtil.memCopy(MemoryUtil.memAddress0(this.wc), MemoryUtil.memAddress0(byteBuffer), i);
      this.wc = byteBuffer;
      this.vte = MemoryUtil.memAddress0(this.wc);
      this.zkv = this.vte + i;
    } 
    if ((this.jfp + paramInt2) * 4 >= this.pbx.capacity()) {
      int i = Math.max(this.pbx.capacity() * 2, this.pbx.capacity() + paramInt2 * 4);
      ByteBuffer byteBuffer = BufferUtils.createByteBuffer(i);
      MemoryUtil.memCopy(MemoryUtil.memAddress0(this.pbx), MemoryUtil.memAddress0(byteBuffer), this.jfp * 4L);
      this.pbx = byteBuffer;
      this.hwf = MemoryUtil.memAddress0(this.pbx);
    } 
  }
  
  public void hpa(int paramInt1, int paramInt2) {
    this.wc = BufferUtils.createByteBuffer(this.rpqv * paramInt1);
    this.zkv = this.vte = MemoryUtil.memAddress0(this.wc);
    this.pbx = BufferUtils.createByteBuffer(paramInt2 * 4);
    this.hwf = MemoryUtil.memAddress0(this.pbx);
  }
  
  public void zfy() {
    // Byte code:
    //   0: aload_0
    //   1: getfield us : Z
    //   4: ifne -> 122
    //   7: new java/lang/IllegalStateException
    //   10: dup
    //   11: ldc 2026562710
    //   13: ldc 871800725
    //   15: ior
    //   16: iconst_0
    //   17: ior
    //   18: ldc -2080309208
    //   20: iand
    //   21: new java/lang/StringBuilder
    //   24: dup
    //   25: ldc '濡迢ΰ翟翣?῟⿟鿟迣꿣忣忣?鿟쿢ΰ⿣忣鿟翣俣?鿟뿣⿣忣?⿣翣쿣翟'
    //   27: invokespecial <init> : (Ljava/lang/String;)V
    //   30: swap
    //   31: ldc 76485429
    //   33: dup
    //   34: isub
    //   35: bipush #37
    //   37: ior
    //   38: ldc -1752862235
    //   40: iand
    //   41: dup2
    //   42: if_icmpge -> 114
    //   45: pop
    //   46: dup2
    //   47: invokevirtual charAt : (I)C
    //   50: dup
    //   51: ldc 49152
    //   53: iand
    //   54: bipush #14
    //   56: ishr
    //   57: swap
    //   58: iconst_2
    //   59: ishl
    //   60: ior
    //   61: sipush #176
    //   64: iadd
    //   65: dup
    //   66: iconst_0
    //   67: iand
    //   68: bipush #16
    //   70: ishr
    //   71: swap
    //   72: iconst_0
    //   73: ishl
    //   74: ior
    //   75: dup
    //   76: ldc 49152
    //   78: iand
    //   79: bipush #14
    //   81: ishr
    //   82: swap
    //   83: iconst_2
    //   84: ishl
    //   85: ior
    //   86: sipush #154
    //   89: ixor
    //   90: i2c
    //   91: dup
    //   92: dup2_x2
    //   93: pop2
    //   94: dup2_x2
    //   95: dup2_x1
    //   96: pop2
    //   97: invokevirtual setCharAt : (IC)V
    //   100: pop
    //   101: ldc 1250559954
    //   103: ldc 3559302
    //   105: isub
    //   106: ldc 1247000653
    //   108: ixor
    //   109: iadd
    //   110: swap
    //   111: goto -> 30
    //   114: pop2
    //   115: invokevirtual toString : ()Ljava/lang/String;
    //   118: invokespecial <init> : (Ljava/lang/String;)V
    //   121: athrow
    //   122: aload_0
    //   123: iconst_0
    //   124: putfield us : Z
    //   127: return
  }
  
  public boolean qsw() {
    return this.us;
  }
  
  public GpuBuffer oxq() {
    this.wc.limit(bnb());
    return this.pbv.uploadImmediateVertexBuffer(this.wc);
  }
  
  public GpuBuffer voj() {
    this.pbx.limit(this.jfp * 4);
    return this.pbv.uploadImmediateIndexBuffer(this.pbx);
  }
  
  public int nni() {
    return this.jfp;
  }
  
  public int bnb() {
    return (int)(this.zkv - this.vte);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\xcl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */