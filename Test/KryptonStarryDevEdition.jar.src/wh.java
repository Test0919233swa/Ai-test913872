import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.HashMap;
import net.minecraft.class_12137;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3545;
import net.minecraft.class_4587;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

public class wh {
  public static wh ek = new wh();
  
  public static boolean jf;
  
  public HashMap ba = new HashMap<>();
  
  public HashMap hmb = new HashMap<>();
  
  public GpuTextureView cb;
  
  public GpuTextureView se;
  
  public pw wm;
  
  public RenderPipeline br;
  
  @Nullable
  public xcl zx;
  
  @Nullable
  public GpuBuffer aq;
  
  @Nullable
  public GpuBuffer r;
  
  public Matrix4f jq;
  
  public static wh hxu() {
    // Byte code:
    //   0: getstatic wh.jf : Z
    //   3: ifeq -> 103
    //   6: new java/lang/IllegalStateException
    //   9: dup
    //   10: ldc 1442393945
    //   12: ldc 809088216
    //   14: iushr
    //   15: bipush #85
    //   17: ixor
    //   18: new java/lang/StringBuilder
    //   21: dup
    //   22: ldc '巩滩桩烩橩浩灩潩䗩橩泩潩濩晩泩杩桩䗩浩棩䗩屩桩潩槩廩桩泩柩桩滩桩滩䗩煩晩潩䗩泩浩濩䗩桩泩柩桩柩'
    //   24: invokespecial <init> : (Ljava/lang/String;)V
    //   27: swap
    //   28: ldc 1105624620
    //   30: dup
    //   31: ishl
    //   32: ldc 1742913583
    //   34: ixor
    //   35: dup2
    //   36: if_icmpge -> 95
    //   39: pop
    //   40: dup2
    //   41: invokevirtual charAt : (I)C
    //   44: bipush #23
    //   46: iadd
    //   47: dup
    //   48: ldc 65408
    //   50: iand
    //   51: bipush #7
    //   53: ishr
    //   54: swap
    //   55: bipush #9
    //   57: ishl
    //   58: ior
    //   59: bipush #34
    //   61: isub
    //   62: sipush #201
    //   65: isub
    //   66: bipush #127
    //   68: iadd
    //   69: i2c
    //   70: dup
    //   71: dup2_x2
    //   72: pop2
    //   73: dup2_x2
    //   74: dup2_x1
    //   75: pop2
    //   76: invokevirtual setCharAt : (IC)V
    //   79: pop
    //   80: ldc -1331558060
    //   82: ldc -1391548691
    //   84: ior
    //   85: iconst_1
    //   86: ior
    //   87: ldc 1079070721
    //   89: iand
    //   90: iadd
    //   91: swap
    //   92: goto -> 27
    //   95: pop2
    //   96: invokevirtual toString : ()Ljava/lang/String;
    //   99: invokespecial <init> : (Ljava/lang/String;)V
    //   102: athrow
    //   103: iconst_1
    //   104: putstatic wh.jf : Z
    //   107: getstatic wh.ek : Lwh;
    //   110: areturn
  }
  
  public static void oiw() {
    class_243 class_243 = ((class_310)fa.lr).field_1773.method_19418().method_71156();
    RenderSystem.getModelViewStack().translate(0.0F, (float)-class_243.field_1351, 0.0F);
  }
  
  public wh cx(GpuTextureView paramGpuTextureView1, GpuTextureView paramGpuTextureView2) {
    this.cb = paramGpuTextureView1;
    this.se = paramGpuTextureView2;
    return this;
  }
  
  public wh yc(class_276 paramclass_276) {
    this.cb = paramclass_276.method_71639();
    this.se = paramclass_276.method_71640();
    return this;
  }
  
  public wh rg(pw parampw) {
    this.wm = parampw;
    return this;
  }
  
  public wh hi(RenderPipeline paramRenderPipeline) {
    this.br = paramRenderPipeline;
    return this;
  }
  
  public wh ye(GpuBuffer paramGpuBuffer1, GpuBuffer paramGpuBuffer2) {
    this.aq = paramGpuBuffer1;
    this.r = paramGpuBuffer2;
    return this;
  }
  
  public wh v(xcl paramxcl) {
    this.zx = paramxcl;
    return this;
  }
  
  public wh qm(xcl paramxcl, Matrix4f paramMatrix4f) {
    this.zx = paramxcl;
    return sk(paramMatrix4f);
  }
  
  public wh xq(xcl paramxcl, class_4587 paramclass_4587) {
    this.zx = paramxcl;
    return hq(paramclass_4587);
  }
  
  public wh sk(Matrix4f paramMatrix4f) {
    this.jq = paramMatrix4f;
    return this;
  }
  
  public wh hq(class_4587 paramclass_4587) {
    this.jq = paramclass_4587.method_23760().method_23761();
    return this;
  }
  
  public wh ey() {
    return ye(dj.tps, dj.xq);
  }
  
  public wh aq(String paramString, GpuBufferSlice paramGpuBufferSlice) {
    this.ba.put(paramString, paramGpuBufferSlice);
    return this;
  }
  
  public wh h(String paramString, GpuTextureView paramGpuTextureView, class_12137 paramclass_12137) {
    if (paramString != null && paramGpuTextureView != null && paramclass_12137 != null)
      this.hmb.put(paramString, new class_3545(paramGpuTextureView, paramclass_12137)); 
    return this;
  }
  
  public void jg() {
    // Byte code:
    //   0: aload_0
    //   1: getfield zx : Lxcl;
    //   4: ifnull -> 24
    //   7: aload_0
    //   8: getfield zx : Lxcl;
    //   11: invokevirtual qsw : ()Z
    //   14: ifeq -> 24
    //   17: aload_0
    //   18: getfield zx : Lxcl;
    //   21: invokevirtual zfy : ()V
    //   24: aload_0
    //   25: getfield zx : Lxcl;
    //   28: ifnull -> 41
    //   31: aload_0
    //   32: getfield zx : Lxcl;
    //   35: invokevirtual nni : ()I
    //   38: goto -> 66
    //   41: aload_0
    //   42: getfield r : Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   45: ifnull -> 62
    //   48: aload_0
    //   49: getfield r : Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   52: invokevirtual size : ()J
    //   55: ldc2_w 4
    //   58: ldiv
    //   59: goto -> 65
    //   62: ldc2_w -1
    //   65: l2i
    //   66: istore_1
    //   67: iload_1
    //   68: ifle -> 635
    //   71: getstatic gpz.nnb : Z
    //   74: ifne -> 84
    //   77: aload_0
    //   78: getfield jq : Lorg/joml/Matrix4f;
    //   81: ifnull -> 91
    //   84: invokestatic getModelViewStack : ()Lorg/joml/Matrix4fStack;
    //   87: invokevirtual pushMatrix : ()Lorg/joml/Matrix4fStack;
    //   90: pop
    //   91: aload_0
    //   92: getfield jq : Lorg/joml/Matrix4f;
    //   95: ifnull -> 109
    //   98: invokestatic getModelViewStack : ()Lorg/joml/Matrix4fStack;
    //   101: aload_0
    //   102: getfield jq : Lorg/joml/Matrix4f;
    //   105: invokevirtual mul : (Lorg/joml/Matrix4fc;)Lorg/joml/Matrix4f;
    //   108: pop
    //   109: getstatic gpz.nnb : Z
    //   112: ifeq -> 118
    //   115: invokestatic oiw : ()V
    //   118: aload_0
    //   119: getfield zx : Lxcl;
    //   122: ifnull -> 135
    //   125: aload_0
    //   126: getfield zx : Lxcl;
    //   129: invokevirtual oxq : ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   132: goto -> 139
    //   135: aload_0
    //   136: getfield aq : Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   139: astore_2
    //   140: aload_0
    //   141: getfield zx : Lxcl;
    //   144: ifnull -> 157
    //   147: aload_0
    //   148: getfield zx : Lxcl;
    //   151: invokevirtual voj : ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   154: goto -> 161
    //   157: aload_0
    //   158: getfield r : Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   161: astore_3
    //   162: aload_0
    //   163: getfield wm : Lpw;
    //   166: ifnull -> 206
    //   169: aload_0
    //   170: getfield wm : Lpw;
    //   173: getfield qg : I
    //   176: aload_0
    //   177: getfield wm : Lpw;
    //   180: getfield kfl : I
    //   183: aload_0
    //   184: getfield wm : Lpw;
    //   187: getfield smq : I
    //   190: aload_0
    //   191: getfield wm : Lpw;
    //   194: getfield gx : I
    //   197: invokestatic method_61324 : (IIII)I
    //   200: invokestatic of : (I)Ljava/util/OptionalInt;
    //   203: goto -> 209
    //   206: invokestatic empty : ()Ljava/util/OptionalInt;
    //   209: astore #4
    //   211: getstatic gpz.rpq : Lorg/joml/Matrix4f;
    //   214: astore #5
    //   216: invokestatic getModelViewStack : ()Lorg/joml/Matrix4fStack;
    //   219: astore #6
    //   221: aload #5
    //   223: aload #6
    //   225: invokestatic ukx : (Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
    //   228: astore #7
    //   230: aload_0
    //   231: getfield se : Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   234: ifnull -> 281
    //   237: aload_0
    //   238: getfield br : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   241: invokevirtual wantsDepthTexture : ()Z
    //   244: ifeq -> 281
    //   247: invokestatic getDevice : ()Lcom/mojang/blaze3d/systems/GpuDevice;
    //   250: invokeinterface createCommandEncoder : ()Lcom/mojang/blaze3d/systems/CommandEncoder;
    //   255: <illegal opcode> get : ()Ljava/util/function/Supplier;
    //   260: aload_0
    //   261: getfield cb : Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   264: aload #4
    //   266: aload_0
    //   267: getfield se : Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   270: invokestatic empty : ()Ljava/util/OptionalDouble;
    //   273: invokeinterface createRenderPass : (Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalInt;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/blaze3d/systems/RenderPass;
    //   278: goto -> 305
    //   281: invokestatic getDevice : ()Lcom/mojang/blaze3d/systems/GpuDevice;
    //   284: invokeinterface createCommandEncoder : ()Lcom/mojang/blaze3d/systems/CommandEncoder;
    //   289: <illegal opcode> get : ()Ljava/util/function/Supplier;
    //   294: aload_0
    //   295: getfield cb : Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   298: aload #4
    //   300: invokeinterface createRenderPass : (Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalInt;)Lcom/mojang/blaze3d/systems/RenderPass;
    //   305: astore #8
    //   307: aload #8
    //   309: aload_0
    //   310: getfield br : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   313: invokeinterface setPipeline : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
    //   318: aload #8
    //   320: ldc_w 24024703
    //   323: dup
    //   324: ishl
    //   325: iconst_0
    //   326: ior
    //   327: ldc_w 372734951
    //   330: iand
    //   331: new java/lang/StringBuilder
    //   334: dup
    //   335: ldc_w 'ǵӵԵҕ５͵ԕ͵'
    //   338: invokespecial <init> : (Ljava/lang/String;)V
    //   341: swap
    //   342: ldc_w -702002735
    //   345: ldc_w -590377581
    //   348: ior
    //   349: ldc_w -554709541
    //   352: ixor
    //   353: dup2
    //   354: if_icmpge -> 422
    //   357: pop
    //   358: dup2
    //   359: invokevirtual charAt : (I)C
    //   362: sipush #244
    //   365: ixor
    //   366: sipush #191
    //   369: iadd
    //   370: dup
    //   371: ldc_w 65504
    //   374: iand
    //   375: iconst_5
    //   376: ishr
    //   377: swap
    //   378: bipush #11
    //   380: ishl
    //   381: ior
    //   382: dup
    //   383: iconst_0
    //   384: iand
    //   385: bipush #16
    //   387: ishr
    //   388: swap
    //   389: iconst_0
    //   390: ishl
    //   391: ior
    //   392: bipush #63
    //   394: iadd
    //   395: i2c
    //   396: dup
    //   397: dup2_x2
    //   398: pop2
    //   399: dup2_x2
    //   400: dup2_x1
    //   401: pop2
    //   402: invokevirtual setCharAt : (IC)V
    //   405: pop
    //   406: ldc_w -1033907595
    //   409: dup
    //   410: ishl
    //   411: iconst_1
    //   412: ior
    //   413: ldc_w -1610174371
    //   416: iand
    //   417: iadd
    //   418: swap
    //   419: goto -> 341
    //   422: pop2
    //   423: invokevirtual toString : ()Ljava/lang/String;
    //   426: aload #7
    //   428: invokeinterface setUniform : (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
    //   433: aload_0
    //   434: getfield ba : Ljava/util/HashMap;
    //   437: invokevirtual keySet : ()Ljava/util/Set;
    //   440: invokeinterface iterator : ()Ljava/util/Iterator;
    //   445: astore #9
    //   447: aload #9
    //   449: invokeinterface hasNext : ()Z
    //   454: ifeq -> 493
    //   457: aload #9
    //   459: invokeinterface next : ()Ljava/lang/Object;
    //   464: checkcast java/lang/String
    //   467: astore #10
    //   469: aload #8
    //   471: aload #10
    //   473: aload_0
    //   474: getfield ba : Ljava/util/HashMap;
    //   477: aload #10
    //   479: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   482: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
    //   485: invokeinterface setUniform : (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
    //   490: goto -> 447
    //   493: aload_0
    //   494: getfield hmb : Ljava/util/HashMap;
    //   497: invokevirtual keySet : ()Ljava/util/Set;
    //   500: invokeinterface iterator : ()Ljava/util/Iterator;
    //   505: astore #9
    //   507: aload #9
    //   509: invokeinterface hasNext : ()Z
    //   514: ifeq -> 577
    //   517: aload #9
    //   519: invokeinterface next : ()Ljava/lang/Object;
    //   524: checkcast java/lang/String
    //   527: astore #10
    //   529: aload #8
    //   531: aload #10
    //   533: aload_0
    //   534: getfield hmb : Ljava/util/HashMap;
    //   537: aload #10
    //   539: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   542: checkcast net/minecraft/class_3545
    //   545: invokevirtual method_15442 : ()Ljava/lang/Object;
    //   548: checkcast com/mojang/blaze3d/textures/GpuTextureView
    //   551: aload_0
    //   552: getfield hmb : Ljava/util/HashMap;
    //   555: aload #10
    //   557: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   560: checkcast net/minecraft/class_3545
    //   563: invokevirtual method_15441 : ()Ljava/lang/Object;
    //   566: checkcast net/minecraft/class_12137
    //   569: invokeinterface bindTexture : (Ljava/lang/String;Lcom/mojang/blaze3d/textures/GpuTextureView;Lnet/minecraft/class_12137;)V
    //   574: goto -> 507
    //   577: aload #8
    //   579: iconst_0
    //   580: aload_2
    //   581: invokeinterface setVertexBuffer : (ILcom/mojang/blaze3d/buffers/GpuBuffer;)V
    //   586: aload #8
    //   588: aload_3
    //   589: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5595.field_27373 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;
    //   592: invokeinterface setIndexBuffer : (Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;)V
    //   597: aload #8
    //   599: iconst_0
    //   600: iconst_0
    //   601: iload_1
    //   602: iconst_1
    //   603: invokeinterface drawIndexed : (IIII)V
    //   608: aload #8
    //   610: invokeinterface close : ()V
    //   615: getstatic gpz.nnb : Z
    //   618: ifne -> 628
    //   621: aload_0
    //   622: getfield jq : Lorg/joml/Matrix4f;
    //   625: ifnull -> 635
    //   628: invokestatic getModelViewStack : ()Lorg/joml/Matrix4fStack;
    //   631: invokevirtual popMatrix : ()Lorg/joml/Matrix4fStack;
    //   634: pop
    //   635: aload_0
    //   636: aconst_null
    //   637: putfield cb : Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   640: aload_0
    //   641: aconst_null
    //   642: putfield se : Lcom/mojang/blaze3d/textures/GpuTextureView;
    //   645: aload_0
    //   646: aconst_null
    //   647: putfield wm : Lpw;
    //   650: aload_0
    //   651: aconst_null
    //   652: putfield br : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   655: aload_0
    //   656: aconst_null
    //   657: putfield zx : Lxcl;
    //   660: aload_0
    //   661: aconst_null
    //   662: putfield aq : Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   665: aload_0
    //   666: aconst_null
    //   667: putfield r : Lcom/mojang/blaze3d/buffers/GpuBuffer;
    //   670: aload_0
    //   671: aconst_null
    //   672: putfield jq : Lorg/joml/Matrix4f;
    //   675: aload_0
    //   676: getfield ba : Ljava/util/HashMap;
    //   679: invokevirtual clear : ()V
    //   682: aload_0
    //   683: getfield hmb : Ljava/util/HashMap;
    //   686: invokevirtual clear : ()V
    //   689: iconst_0
    //   690: putstatic wh.jf : Z
    //   693: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\wh.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */