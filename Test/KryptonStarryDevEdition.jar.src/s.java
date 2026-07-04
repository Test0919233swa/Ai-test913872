import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.class_2960;

public abstract class s {
  public static List fsu;
  
  public static RenderPipeline lgp;
  
  public static RenderPipeline.Snippet dq;
  
  public static RenderPipeline jjm;
  
  public static RenderPipeline jzm;
  
  public static RenderPipeline meq;
  
  public static RenderPipeline iak;
  
  public static RenderPipeline mfh;
  
  public static RenderPipeline qkn;
  
  public static RenderPipeline nl;
  
  public static RenderPipeline zrp;
  
  public static RenderPipeline rmu;
  
  public static RenderPipeline lce;
  
  public static RenderPipeline mcw;
  
  public static RenderPipeline oka;
  
  public static RenderPipeline vrvh;
  
  public static RenderPipeline ngk;
  
  public static RenderPipeline mze;
  
  public static RenderPipeline hd(RenderPipeline paramRenderPipeline) {
    fsu.add(paramRenderPipeline);
    return paramRenderPipeline;
  }
  
  public static void yq() {
    GpuDevice gpuDevice = RenderSystem.getDevice();
    for (RenderPipeline renderPipeline : fsu)
      gpuDevice.precompilePipeline(renderPipeline, s::wso); 
  }
  
  static {
    // Byte code:
    //   0: new java/util/ArrayList
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: putstatic s.fsu : Ljava/util/List;
    //   10: new ixe
    //   13: dup
    //   14: iconst_0
    //   15: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   18: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   21: ldc 1429340403
    //   23: ldc -726619492
    //   25: isub
    //   26: iconst_0
    //   27: ior
    //   28: ldc 807444768
    //   30: iand
    //   31: new java/lang/StringBuilder
    //   34: dup
    //   35: ldc 'ｯｰｯｼｫｰｩｼªｯｪｮ｣ªｪｬ｣ｫｰｩｼ'
    //   37: invokespecial <init> : (Ljava/lang/String;)V
    //   40: swap
    //   41: ldc 729015004
    //   43: ldc -1078979733
    //   45: ixor
    //   46: ldc -1799097950
    //   48: ixor
    //   49: dup2
    //   50: if_icmpge -> 107
    //   53: pop
    //   54: dup2
    //   55: invokevirtual charAt : (I)C
    //   58: dup
    //   59: iconst_0
    //   60: iand
    //   61: bipush #16
    //   63: ishr
    //   64: swap
    //   65: iconst_0
    //   66: ishl
    //   67: ior
    //   68: sipush #164
    //   71: ixor
    //   72: bipush #13
    //   74: isub
    //   75: bipush #112
    //   77: iadd
    //   78: bipush #94
    //   80: ixor
    //   81: i2c
    //   82: dup
    //   83: dup2_x2
    //   84: pop2
    //   85: dup2_x2
    //   86: dup2_x1
    //   87: pop2
    //   88: invokevirtual setCharAt : (IC)V
    //   91: pop
    //   92: ldc 1549868278
    //   94: ldc 568487379
    //   96: isub
    //   97: iconst_0
    //   98: ior
    //   99: ldc -2055143395
    //   101: iand
    //   102: iadd
    //   103: swap
    //   104: goto -> 40
    //   107: pop2
    //   108: invokevirtual toString : ()Ljava/lang/String;
    //   111: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   114: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   117: getstatic zn.qmk : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   120: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   123: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   126: ldc 340755143
    //   128: ldc -91788618
    //   130: dup2
    //   131: ishl
    //   132: imul
    //   133: iushr
    //   134: ldc 340755143
    //   136: ixor
    //   137: new java/lang/StringBuilder
    //   140: dup
    //   141: ldc 'łŏŐœŌŁłöķĶłŃôķŁĶŒŌłłöőŐłŌõĽŌŁŃ'
    //   143: invokespecial <init> : (Ljava/lang/String;)V
    //   146: swap
    //   147: ldc 714443052
    //   149: dup
    //   150: ior
    //   151: bipush #18
    //   153: ior
    //   154: ldc -1804991329
    //   156: iand
    //   157: dup2
    //   158: if_icmpge -> 210
    //   161: pop
    //   162: dup2
    //   163: invokevirtual charAt : (I)C
    //   166: sipush #159
    //   169: isub
    //   170: bipush #53
    //   172: isub
    //   173: sipush #180
    //   176: ixor
    //   177: sipush #196
    //   180: isub
    //   181: bipush #93
    //   183: iadd
    //   184: i2c
    //   185: dup
    //   186: dup2_x2
    //   187: pop2
    //   188: dup2_x2
    //   189: dup2_x1
    //   190: pop2
    //   191: invokevirtual setCharAt : (IC)V
    //   194: pop
    //   195: ldc 2014245598
    //   197: ldc 902274928
    //   199: iadd
    //   200: iconst_1
    //   201: ior
    //   202: ldc 1342260241
    //   204: iand
    //   205: iadd
    //   206: swap
    //   207: goto -> 146
    //   210: pop2
    //   211: invokevirtual toString : ()Ljava/lang/String;
    //   214: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   217: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   220: ldc_w -358973058
    //   223: ldc_w -872917957
    //   226: ishl
    //   227: iconst_0
    //   228: ior
    //   229: ldc_w 138421003
    //   232: iand
    //   233: new java/lang/StringBuilder
    //   236: dup
    //   237: ldc_w '๠ഀఠಀಠเ๠נ฀෠๠຀֠฀เ෠ౠಠ๠๠נ෠ຠ຀඀ഠවಠ׀ೀเఠೠ'
    //   240: invokespecial <init> : (Ljava/lang/String;)V
    //   243: swap
    //   244: ldc_w -1437653697
    //   247: ldc_w 1800043080
    //   250: ishr
    //   251: iconst_1
    //   252: ior
    //   253: ldc_w 4268273
    //   256: iand
    //   257: dup2
    //   258: if_icmpge -> 335
    //   261: pop
    //   262: dup2
    //   263: invokevirtual charAt : (I)C
    //   266: dup
    //   267: ldc 61440
    //   269: iand
    //   270: bipush #12
    //   272: ishr
    //   273: swap
    //   274: iconst_4
    //   275: ishl
    //   276: ior
    //   277: dup
    //   278: ldc_w 65504
    //   281: iand
    //   282: iconst_5
    //   283: ishr
    //   284: swap
    //   285: bipush #11
    //   287: ishl
    //   288: ior
    //   289: dup
    //   290: ldc 65520
    //   292: iand
    //   293: iconst_4
    //   294: ishr
    //   295: swap
    //   296: bipush #12
    //   298: ishl
    //   299: ior
    //   300: sipush #230
    //   303: ixor
    //   304: sipush #230
    //   307: ixor
    //   308: i2c
    //   309: dup
    //   310: dup2_x2
    //   311: pop2
    //   312: dup2_x2
    //   313: dup2_x1
    //   314: pop2
    //   315: invokevirtual setCharAt : (IC)V
    //   318: pop
    //   319: ldc_w 1468695088
    //   322: ldc_w -2121958300
    //   325: iushr
    //   326: ldc_w 91793442
    //   329: ixor
    //   330: iadd
    //   331: swap
    //   332: goto -> 243
    //   335: pop2
    //   336: invokevirtual toString : ()Ljava/lang/String;
    //   339: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   342: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   345: ldc_w -1909920833
    //   348: ldc_w 952142744
    //   351: ior
    //   352: iconst_0
    //   353: ior
    //   354: ldc_w 18026496
    //   357: iand
    //   358: new java/lang/StringBuilder
    //   361: dup
    //   362: ldc_w '﹓繖빛﹗膬빓﹓㹓﹗'
    //   365: invokespecial <init> : (Ljava/lang/String;)V
    //   368: swap
    //   369: ldc_w -1596878872
    //   372: ldc_w 571021285
    //   375: ishl
    //   376: bipush #9
    //   378: ior
    //   379: ldc_w -1068760897
    //   382: iand
    //   383: dup2
    //   384: if_icmpge -> 452
    //   387: pop
    //   388: dup2
    //   389: invokevirtual charAt : (I)C
    //   392: dup
    //   393: ldc 65534
    //   395: iand
    //   396: iconst_1
    //   397: ishr
    //   398: swap
    //   399: bipush #15
    //   401: ishl
    //   402: ior
    //   403: sipush #214
    //   406: ixor
    //   407: dup
    //   408: ldc_w 57344
    //   411: iand
    //   412: bipush #13
    //   414: ishr
    //   415: swap
    //   416: iconst_3
    //   417: ishl
    //   418: ior
    //   419: bipush #26
    //   421: iadd
    //   422: bipush #92
    //   424: iadd
    //   425: i2c
    //   426: dup
    //   427: dup2_x2
    //   428: pop2
    //   429: dup2_x2
    //   430: dup2_x1
    //   431: pop2
    //   432: invokevirtual setCharAt : (IC)V
    //   435: pop
    //   436: ldc_w -1199606492
    //   439: ldc_w -1897367683
    //   442: ishr
    //   443: iconst_1
    //   444: ior
    //   445: iconst_3
    //   446: iand
    //   447: iadd
    //   448: swap
    //   449: goto -> 368
    //   452: pop2
    //   453: invokevirtual toString : ()Ljava/lang/String;
    //   456: invokevirtual inz : (Ljava/lang/String;)Lixe;
    //   459: ldc_w 1751000305
    //   462: ldc_w 849968135
    //   465: ishl
    //   466: iconst_0
    //   467: ior
    //   468: ldc_w 272729138
    //   471: iand
    //   472: new java/lang/StringBuilder
    //   475: dup
    //   476: ldc_w '\\b縈䘈䠈⠈戈䠈戈'
    //   479: invokespecial <init> : (Ljava/lang/String;)V
    //   482: swap
    //   483: ldc_w 301309515
    //   486: ldc_w 1535937854
    //   489: ishr
    //   490: bipush #8
    //   492: ixor
    //   493: dup2
    //   494: if_icmpge -> 577
    //   497: pop
    //   498: dup2
    //   499: invokevirtual charAt : (I)C
    //   502: dup
    //   503: ldc_w 65024
    //   506: iand
    //   507: bipush #9
    //   509: ishr
    //   510: swap
    //   511: bipush #7
    //   513: ishl
    //   514: ior
    //   515: dup
    //   516: ldc 65520
    //   518: iand
    //   519: iconst_4
    //   520: ishr
    //   521: swap
    //   522: bipush #12
    //   524: ishl
    //   525: ior
    //   526: bipush #69
    //   528: ixor
    //   529: dup
    //   530: ldc 61440
    //   532: iand
    //   533: bipush #12
    //   535: ishr
    //   536: swap
    //   537: iconst_4
    //   538: ishl
    //   539: ior
    //   540: dup
    //   541: iconst_0
    //   542: iand
    //   543: bipush #16
    //   545: ishr
    //   546: swap
    //   547: iconst_0
    //   548: ishl
    //   549: ior
    //   550: i2c
    //   551: dup
    //   552: dup2_x2
    //   553: pop2
    //   554: dup2_x2
    //   555: dup2_x1
    //   556: pop2
    //   557: invokevirtual setCharAt : (IC)V
    //   560: pop
    //   561: ldc_w 1193901636
    //   564: ldc_w -1179037991
    //   567: ior
    //   568: ldc_w -4620580
    //   571: ixor
    //   572: iadd
    //   573: swap
    //   574: goto -> 482
    //   577: pop2
    //   578: invokevirtual toString : ()Ljava/lang/String;
    //   581: getstatic net/minecraft/class_10789.field_60031 : Lnet/minecraft/class_10789;
    //   584: invokevirtual pp : (Ljava/lang/String;Lnet/minecraft/class_10789;)Lixe;
    //   587: ldc_w -1772390866
    //   590: ldc_w -591660344
    //   593: ixor
    //   594: iconst_0
    //   595: ior
    //   596: ldc_w 85287424
    //   599: iand
    //   600: new java/lang/StringBuilder
    //   603: dup
    //   604: ldc_w 'ｷﾊ羊羆ﾄ羇ﾂ署ﾀ羊ﾀ'
    //   607: invokespecial <init> : (Ljava/lang/String;)V
    //   610: swap
    //   611: ldc_w 1568903956
    //   614: ldc_w 563070241
    //   617: iand
    //   618: ldc_w 25395467
    //   621: ixor
    //   622: dup2
    //   623: if_icmpge -> 694
    //   626: pop
    //   627: dup2
    //   628: invokevirtual charAt : (I)C
    //   631: dup
    //   632: ldc_w 65504
    //   635: iand
    //   636: iconst_5
    //   637: ishr
    //   638: swap
    //   639: bipush #11
    //   641: ishl
    //   642: ior
    //   643: dup
    //   644: ldc_w 64512
    //   647: iand
    //   648: bipush #10
    //   650: ishr
    //   651: swap
    //   652: bipush #6
    //   654: ishl
    //   655: ior
    //   656: bipush #35
    //   658: iadd
    //   659: sipush #176
    //   662: iadd
    //   663: sipush #141
    //   666: iadd
    //   667: i2c
    //   668: dup
    //   669: dup2_x2
    //   670: pop2
    //   671: dup2_x2
    //   672: dup2_x1
    //   673: pop2
    //   674: invokevirtual setCharAt : (IC)V
    //   677: pop
    //   678: ldc_w 1289384579
    //   681: ldc_w -58136391
    //   684: ior
    //   685: ldc_w -52757830
    //   688: ixor
    //   689: iadd
    //   690: swap
    //   691: goto -> 610
    //   694: pop2
    //   695: invokevirtual toString : ()Ljava/lang/String;
    //   698: getstatic net/minecraft/class_10789.field_60031 : Lnet/minecraft/class_10789;
    //   701: invokevirtual pp : (Ljava/lang/String;Lnet/minecraft/class_10789;)Lixe;
    //   704: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   707: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   710: iconst_0
    //   711: invokevirtual sc : (Z)Lixe;
    //   714: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   717: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   720: iconst_0
    //   721: invokevirtual ok : (Z)Lixe;
    //   724: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   727: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   730: putstatic s.lgp : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   733: iconst_0
    //   734: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   737: invokestatic builder : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
    //   740: ldc_w 87158309
    //   743: ldc_w 863460075
    //   746: iushr
    //   747: iconst_0
    //   748: ior
    //   749: ldc_w 729895296
    //   752: iand
    //   753: new java/lang/StringBuilder
    //   756: dup
    //   757: ldc_w 'ꚁڂ㺂ኂ芁䊂'
    //   760: invokespecial <init> : (Ljava/lang/String;)V
    //   763: swap
    //   764: ldc_w 1731212290
    //   767: ldc_w 1540472942
    //   770: dup_x1
    //   771: ishr
    //   772: iadd
    //   773: bipush #8
    //   775: ior
    //   776: ldc_w 2138696
    //   779: iand
    //   780: dup2
    //   781: if_icmpge -> 864
    //   784: pop
    //   785: dup2
    //   786: invokevirtual charAt : (I)C
    //   789: dup
    //   790: ldc_w 65472
    //   793: iand
    //   794: bipush #6
    //   796: ishr
    //   797: swap
    //   798: bipush #10
    //   800: ishl
    //   801: ior
    //   802: sipush #213
    //   805: isub
    //   806: sipush #245
    //   809: isub
    //   810: dup
    //   811: ldc_w 49152
    //   814: iand
    //   815: bipush #14
    //   817: ishr
    //   818: swap
    //   819: iconst_2
    //   820: ishl
    //   821: ior
    //   822: dup
    //   823: ldc_w 65472
    //   826: iand
    //   827: bipush #6
    //   829: ishr
    //   830: swap
    //   831: bipush #10
    //   833: ishl
    //   834: ior
    //   835: i2c
    //   836: dup
    //   837: dup2_x2
    //   838: pop2
    //   839: dup2_x2
    //   840: dup2_x1
    //   841: pop2
    //   842: invokevirtual setCharAt : (IC)V
    //   845: pop
    //   846: ldc_w 1471339434
    //   849: ldc_w -1997791557
    //   852: ior
    //   853: iconst_0
    //   854: ior
    //   855: ldc_w 65605
    //   858: iand
    //   859: iadd
    //   860: swap
    //   861: goto -> 763
    //   864: pop2
    //   865: invokevirtual toString : ()Ljava/lang/String;
    //   868: getstatic net/minecraft/class_10789.field_60031 : Lnet/minecraft/class_10789;
    //   871: invokevirtual withUniform : (Ljava/lang/String;Lnet/minecraft/class_10789;)Lcom/mojang/blaze3d/pipeline/RenderPipeline$Builder;
    //   874: invokevirtual buildSnippet : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   877: putstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   880: new ixe
    //   883: dup
    //   884: iconst_1
    //   885: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   888: dup
    //   889: iconst_0
    //   890: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   893: aastore
    //   894: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   897: ldc_w 1699048234
    //   900: dup
    //   901: ishr
    //   902: ldc_w 1659226
    //   905: ixor
    //   906: new java/lang/StringBuilder
    //   909: dup
    //   910: ldc_w '烞槞烞旞泞槞滞旞⿞矞濞狞泞擞忞揞濞泞濞狞旞擞'
    //   913: invokespecial <init> : (Ljava/lang/String;)V
    //   916: swap
    //   917: ldc_w 586736549
    //   920: ldc_w 859099224
    //   923: swap
    //   924: ishr
    //   925: bipush #20
    //   927: ior
    //   928: ldc_w 1281642615
    //   931: iand
    //   932: dup2
    //   933: if_icmpge -> 1007
    //   936: pop
    //   937: dup2
    //   938: invokevirtual charAt : (I)C
    //   941: bipush #86
    //   943: isub
    //   944: dup
    //   945: ldc_w 32768
    //   948: iand
    //   949: bipush #15
    //   951: ishr
    //   952: swap
    //   953: iconst_1
    //   954: ishl
    //   955: ior
    //   956: bipush #55
    //   958: isub
    //   959: sipush #217
    //   962: isub
    //   963: dup
    //   964: ldc_w 65024
    //   967: iand
    //   968: bipush #9
    //   970: ishr
    //   971: swap
    //   972: bipush #7
    //   974: ishl
    //   975: ior
    //   976: i2c
    //   977: dup
    //   978: dup2_x2
    //   979: pop2
    //   980: dup2_x2
    //   981: dup2_x1
    //   982: pop2
    //   983: invokevirtual setCharAt : (IC)V
    //   986: pop
    //   987: ldc_w -1676689326
    //   990: ldc_w -372506413
    //   993: ldc_w -1998731040
    //   996: iand
    //   997: ixor
    //   998: ldc_w 348373139
    //   1001: ixor
    //   1002: iadd
    //   1003: swap
    //   1004: goto -> 916
    //   1007: pop2
    //   1008: invokevirtual toString : ()Ljava/lang/String;
    //   1011: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   1014: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   1017: getstatic net/minecraft/class_290.field_1576 : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   1020: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   1023: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   1026: ldc_w -1479764500
    //   1029: ldc_w -204074752
    //   1032: imul
    //   1033: ldc_w -314790912
    //   1036: ixor
    //   1037: new java/lang/StringBuilder
    //   1040: dup
    //   1041: ldc_w '⾧⩧㐧⭧⬧⟧⾧㢧⡧⢧⾧㒧⮧⢧⥧⢧⟧㣧⻧⬧⟧⽧'
    //   1044: invokespecial <init> : (Ljava/lang/String;)V
    //   1047: swap
    //   1048: ldc_w 1314834780
    //   1051: ldc_w -1485403521
    //   1054: swap
    //   1055: imul
    //   1056: bipush #22
    //   1058: ior
    //   1059: ldc_w 537166687
    //   1062: iand
    //   1063: dup2
    //   1064: if_icmpge -> 1127
    //   1067: pop
    //   1068: dup2
    //   1069: invokevirtual charAt : (I)C
    //   1072: bipush #25
    //   1074: iadd
    //   1075: dup
    //   1076: ldc_w 65472
    //   1079: iand
    //   1080: bipush #6
    //   1082: ishr
    //   1083: swap
    //   1084: bipush #10
    //   1086: ishl
    //   1087: ior
    //   1088: sipush #239
    //   1091: ixor
    //   1092: sipush #162
    //   1095: isub
    //   1096: sipush #197
    //   1099: iadd
    //   1100: i2c
    //   1101: dup
    //   1102: dup2_x2
    //   1103: pop2
    //   1104: dup2_x2
    //   1105: dup2_x1
    //   1106: pop2
    //   1107: invokevirtual setCharAt : (IC)V
    //   1110: pop
    //   1111: ldc_w -1710122445
    //   1114: ldc_w 1562225872
    //   1117: iand
    //   1118: ldc_w 403802129
    //   1121: ixor
    //   1122: iadd
    //   1123: swap
    //   1124: goto -> 1047
    //   1127: pop2
    //   1128: invokevirtual toString : ()Ljava/lang/String;
    //   1131: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   1134: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   1137: ldc_w -638124927
    //   1140: ldc_w 377049841
    //   1143: ior
    //   1144: ldc_w -536871183
    //   1147: ixor
    //   1148: new java/lang/StringBuilder
    //   1151: dup
    //   1152: ldc_w '翱㿬￭㿭￬뿱翱翢㿲翲翱翮翭翲㿳翲뿱뿢뿬뿱￭翬'
    //   1155: invokespecial <init> : (Ljava/lang/String;)V
    //   1158: swap
    //   1159: ldc_w 1890837094
    //   1162: ldc_w 864609526
    //   1165: iadd
    //   1166: ldc_w -1539520694
    //   1169: ixor
    //   1170: dup2
    //   1171: if_icmpge -> 1239
    //   1174: pop
    //   1175: dup2
    //   1176: invokevirtual charAt : (I)C
    //   1179: dup
    //   1180: ldc_w 49152
    //   1183: iand
    //   1184: bipush #14
    //   1186: ishr
    //   1187: swap
    //   1188: iconst_2
    //   1189: ishl
    //   1190: ior
    //   1191: bipush #15
    //   1193: ixor
    //   1194: sipush #194
    //   1197: isub
    //   1198: sipush #187
    //   1201: iadd
    //   1202: sipush #176
    //   1205: iadd
    //   1206: i2c
    //   1207: dup
    //   1208: dup2_x2
    //   1209: pop2
    //   1210: dup2_x2
    //   1211: dup2_x1
    //   1212: pop2
    //   1213: invokevirtual setCharAt : (IC)V
    //   1216: pop
    //   1217: ldc_w 2034444093
    //   1220: ldc_w -1017163798
    //   1223: ldc_w 622585937
    //   1226: ishl
    //   1227: iadd
    //   1228: iconst_1
    //   1229: ior
    //   1230: ldc_w 1621641411
    //   1233: iand
    //   1234: iadd
    //   1235: swap
    //   1236: goto -> 1158
    //   1239: pop2
    //   1240: invokevirtual toString : ()Ljava/lang/String;
    //   1243: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   1246: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   1249: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   1252: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   1255: iconst_0
    //   1256: invokevirtual sc : (Z)Lixe;
    //   1259: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   1262: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   1265: iconst_0
    //   1266: invokevirtual ok : (Z)Lixe;
    //   1269: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   1272: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   1275: putstatic s.jjm : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   1278: new ixe
    //   1281: dup
    //   1282: iconst_1
    //   1283: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   1286: dup
    //   1287: iconst_0
    //   1288: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   1291: aastore
    //   1292: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   1295: invokevirtual fyx : ()Lixe;
    //   1298: ldc_w 1695582291
    //   1301: ldc_w 1257427989
    //   1304: imul
    //   1305: ldc_w -675943729
    //   1308: ixor
    //   1309: new java/lang/StringBuilder
    //   1312: dup
    //   1313: ldc_w 'ŎĲŎĢľĲņĢJŪŊŖľĞĊĚŊľŊŖĢĞĊľĲņĢŚ'
    //   1316: invokespecial <init> : (Ljava/lang/String;)V
    //   1319: swap
    //   1320: ldc_w -2144294778
    //   1323: ldc_w -1998585236
    //   1326: ldc_w 508146285
    //   1329: imul
    //   1330: ior
    //   1331: ldc_w -503529502
    //   1334: ixor
    //   1335: dup2
    //   1336: if_icmpge -> 1404
    //   1339: pop
    //   1340: dup2
    //   1341: invokevirtual charAt : (I)C
    //   1344: bipush #96
    //   1346: iadd
    //   1347: bipush #102
    //   1349: isub
    //   1350: bipush #120
    //   1352: iadd
    //   1353: dup
    //   1354: iconst_0
    //   1355: iand
    //   1356: bipush #16
    //   1358: ishr
    //   1359: swap
    //   1360: iconst_0
    //   1361: ishl
    //   1362: ior
    //   1363: dup
    //   1364: ldc_w 65532
    //   1367: iand
    //   1368: iconst_2
    //   1369: ishr
    //   1370: swap
    //   1371: bipush #14
    //   1373: ishl
    //   1374: ior
    //   1375: i2c
    //   1376: dup
    //   1377: dup2_x2
    //   1378: pop2
    //   1379: dup2_x2
    //   1380: dup2_x1
    //   1381: pop2
    //   1382: invokevirtual setCharAt : (IC)V
    //   1385: pop
    //   1386: ldc_w -1784130648
    //   1389: ldc_w 1795565864
    //   1392: ishl
    //   1393: iconst_1
    //   1394: ior
    //   1395: ldc_w 1202214749
    //   1398: iand
    //   1399: iadd
    //   1400: swap
    //   1401: goto -> 1319
    //   1404: pop2
    //   1405: invokevirtual toString : ()Ljava/lang/String;
    //   1408: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   1411: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   1414: getstatic net/minecraft/class_290.field_1576 : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   1417: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_29344 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   1420: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   1423: ldc_w 308974633
    //   1426: ldc_w -1452292694
    //   1429: ior
    //   1430: iconst_0
    //   1431: ior
    //   1432: ldc_w 1073752128
    //   1435: iand
    //   1436: new java/lang/StringBuilder
    //   1439: dup
    //   1440: ldc_w 'ˁ˭ȉ˽˹˅ˁǑˍˑˁȑȁˑ˝ˑ˅Ǖʵ˹˅ʽ'
    //   1443: invokespecial <init> : (Ljava/lang/String;)V
    //   1446: swap
    //   1447: ldc_w 1895860966
    //   1450: ldc_w 651614235
    //   1453: ishr
    //   1454: bipush #22
    //   1456: ior
    //   1457: ldc_w 216377751
    //   1460: iand
    //   1461: dup2
    //   1462: if_icmpge -> 1524
    //   1465: pop
    //   1466: dup2
    //   1467: invokevirtual charAt : (I)C
    //   1470: bipush #109
    //   1472: ixor
    //   1473: bipush #18
    //   1475: ixor
    //   1476: sipush #211
    //   1479: isub
    //   1480: bipush #31
    //   1482: isub
    //   1483: dup
    //   1484: ldc_w 65532
    //   1487: iand
    //   1488: iconst_2
    //   1489: ishr
    //   1490: swap
    //   1491: bipush #14
    //   1493: ishl
    //   1494: ior
    //   1495: i2c
    //   1496: dup
    //   1497: dup2_x2
    //   1498: pop2
    //   1499: dup2_x2
    //   1500: dup2_x1
    //   1501: pop2
    //   1502: invokevirtual setCharAt : (IC)V
    //   1505: pop
    //   1506: ldc_w -334796551
    //   1509: ldc_w 718989479
    //   1512: ior
    //   1513: iconst_0
    //   1514: ior
    //   1515: ldc_w 2363649
    //   1518: iand
    //   1519: iadd
    //   1520: swap
    //   1521: goto -> 1446
    //   1524: pop2
    //   1525: invokevirtual toString : ()Ljava/lang/String;
    //   1528: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   1531: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   1534: ldc_w -783415690
    //   1537: ldc_w 355278780
    //   1540: ldc_w 1178323448
    //   1543: ixor
    //   1544: iadd
    //   1545: ldc_w 610589882
    //   1548: ixor
    //   1549: new java/lang/StringBuilder
    //   1552: dup
    //   1553: ldc_w 'ʬʧʾʻʺʭʬŠʯʠʬʰʼʠʣʠʭšʹʭʾʸ'
    //   1556: invokespecial <init> : (Ljava/lang/String;)V
    //   1559: swap
    //   1560: ldc_w 139359965
    //   1563: ldc_w -913466389
    //   1566: iushr
    //   1567: ldc_w 68056
    //   1570: ixor
    //   1571: dup2
    //   1572: if_icmpge -> 1627
    //   1575: pop
    //   1576: dup2
    //   1577: invokevirtual charAt : (I)C
    //   1580: sipush #151
    //   1583: ixor
    //   1584: sipush #157
    //   1587: isub
    //   1588: bipush #114
    //   1590: isub
    //   1591: sipush #136
    //   1594: isub
    //   1595: bipush #49
    //   1597: isub
    //   1598: i2c
    //   1599: dup
    //   1600: dup2_x2
    //   1601: pop2
    //   1602: dup2_x2
    //   1603: dup2_x1
    //   1604: pop2
    //   1605: invokevirtual setCharAt : (IC)V
    //   1608: pop
    //   1609: ldc_w -1312417910
    //   1612: ldc_w 1716343243
    //   1615: iand
    //   1616: iconst_1
    //   1617: ior
    //   1618: ldc_w 219152897
    //   1621: iand
    //   1622: iadd
    //   1623: swap
    //   1624: goto -> 1559
    //   1627: pop2
    //   1628: invokevirtual toString : ()Ljava/lang/String;
    //   1631: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   1634: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   1637: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   1640: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   1643: iconst_0
    //   1644: invokevirtual sc : (Z)Lixe;
    //   1647: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   1650: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   1653: iconst_0
    //   1654: invokevirtual ok : (Z)Lixe;
    //   1657: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   1660: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   1663: putstatic s.jzm : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   1666: new ixe
    //   1669: dup
    //   1670: iconst_1
    //   1671: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   1674: dup
    //   1675: iconst_0
    //   1676: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   1679: aastore
    //   1680: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   1683: ldc_w 1605340346
    //   1686: dup
    //   1687: ldc_w -1327166685
    //   1690: ior
    //   1691: ixor
    //   1692: ldc_w -1606417663
    //   1695: ixor
    //   1696: new java/lang/StringBuilder
    //   1699: dup
    //   1700: ldc_w 'ꥅ⥁ꥅ⤿ꥃ⥁ꥄ⤿⤤⥈⥄ꥆꥃꤿ⤼⤾⥄ꥃ⥄ꥆ⤿ꤿ⤼ꤿ⤿ꥅꥇꥁ'
    //   1703: invokespecial <init> : (Ljava/lang/String;)V
    //   1706: swap
    //   1707: ldc_w -1531308907
    //   1710: dup
    //   1711: ishr
    //   1712: sipush #-711
    //   1715: ixor
    //   1716: dup2
    //   1717: if_icmpge -> 1786
    //   1720: pop
    //   1721: dup2
    //   1722: invokevirtual charAt : (I)C
    //   1725: sipush #243
    //   1728: iadd
    //   1729: dup
    //   1730: ldc_w 65024
    //   1733: iand
    //   1734: bipush #9
    //   1736: ishr
    //   1737: swap
    //   1738: bipush #7
    //   1740: ishl
    //   1741: ior
    //   1742: bipush #30
    //   1744: ixor
    //   1745: bipush #75
    //   1747: ixor
    //   1748: dup
    //   1749: ldc_w 65472
    //   1752: iand
    //   1753: bipush #6
    //   1755: ishr
    //   1756: swap
    //   1757: bipush #10
    //   1759: ishl
    //   1760: ior
    //   1761: i2c
    //   1762: dup
    //   1763: dup2_x2
    //   1764: pop2
    //   1765: dup2_x2
    //   1766: dup2_x1
    //   1767: pop2
    //   1768: invokevirtual setCharAt : (IC)V
    //   1771: pop
    //   1772: ldc_w -1440993752
    //   1775: dup
    //   1776: iadd
    //   1777: ldc_w 1412979793
    //   1780: ixor
    //   1781: iadd
    //   1782: swap
    //   1783: goto -> 1706
    //   1786: pop2
    //   1787: invokevirtual toString : ()Ljava/lang/String;
    //   1790: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   1793: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   1796: getstatic net/minecraft/class_290.field_1576 : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   1799: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   1802: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   1805: ldc_w 1027395051
    //   1808: dup
    //   1809: iadd
    //   1810: ldc_w 2054790102
    //   1813: ixor
    //   1814: new java/lang/StringBuilder
    //   1817: dup
    //   1818: ldc_w '⛜⎜⍜⊜⑜✜⛜ᗜ▜◜⛜⇜⋜◜⒜◜✜ᘜ⠜⑜✜⚜'
    //   1821: invokespecial <init> : (Ljava/lang/String;)V
    //   1824: swap
    //   1825: ldc_w 737506528
    //   1828: dup
    //   1829: ishr
    //   1830: ldc_w 737506550
    //   1833: ixor
    //   1834: dup2
    //   1835: if_icmpge -> 1898
    //   1838: pop
    //   1839: dup2
    //   1840: invokevirtual charAt : (I)C
    //   1843: bipush #91
    //   1845: isub
    //   1846: bipush #60
    //   1848: isub
    //   1849: sipush #197
    //   1852: ixor
    //   1853: dup
    //   1854: ldc_w 65472
    //   1857: iand
    //   1858: bipush #6
    //   1860: ishr
    //   1861: swap
    //   1862: bipush #10
    //   1864: ishl
    //   1865: ior
    //   1866: bipush #39
    //   1868: isub
    //   1869: i2c
    //   1870: dup
    //   1871: dup2_x2
    //   1872: pop2
    //   1873: dup2_x2
    //   1874: dup2_x1
    //   1875: pop2
    //   1876: invokevirtual setCharAt : (IC)V
    //   1879: pop
    //   1880: ldc_w -1494864600
    //   1883: ldc_w 496208748
    //   1886: ior
    //   1887: iconst_1
    //   1888: ior
    //   1889: sipush #20499
    //   1892: iand
    //   1893: iadd
    //   1894: swap
    //   1895: goto -> 1824
    //   1898: pop2
    //   1899: invokevirtual toString : ()Ljava/lang/String;
    //   1902: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   1905: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   1908: ldc_w 775302413
    //   1911: ldc_w -1823368061
    //   1914: isub
    //   1915: iconst_0
    //   1916: ior
    //   1917: ldc_w 1073899857
    //   1920: iand
    //   1921: new java/lang/StringBuilder
    //   1924: dup
    //   1925: ldc_w 'ŮęĐĥĤůŮʪšŪŮĚĞŪŭŪůʫģůĐĢ'
    //   1928: invokespecial <init> : (Ljava/lang/String;)V
    //   1931: swap
    //   1932: ldc_w 1940498458
    //   1935: ldc_w 1237246106
    //   1938: ldc_w 890955594
    //   1941: iand
    //   1942: isub
    //   1943: ldc_w 1921959942
    //   1946: ixor
    //   1947: dup2
    //   1948: if_icmpge -> 2000
    //   1951: pop
    //   1952: dup2
    //   1953: invokevirtual charAt : (I)C
    //   1956: sipush #184
    //   1959: ixor
    //   1960: sipush #226
    //   1963: isub
    //   1964: bipush #56
    //   1966: isub
    //   1967: bipush #91
    //   1969: ixor
    //   1970: bipush #116
    //   1972: isub
    //   1973: i2c
    //   1974: dup
    //   1975: dup2_x2
    //   1976: pop2
    //   1977: dup2_x2
    //   1978: dup2_x1
    //   1979: pop2
    //   1980: invokevirtual setCharAt : (IC)V
    //   1983: pop
    //   1984: ldc_w -125729826
    //   1987: ldc_w 983276082
    //   1990: imul
    //   1991: ldc_w -1777775267
    //   1994: ixor
    //   1995: iadd
    //   1996: swap
    //   1997: goto -> 1931
    //   2000: pop2
    //   2001: invokevirtual toString : ()Ljava/lang/String;
    //   2004: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   2007: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   2010: getstatic com/mojang/blaze3d/platform/DepthTestFunction.LEQUAL_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   2013: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   2016: iconst_0
    //   2017: invokevirtual sc : (Z)Lixe;
    //   2020: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   2023: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   2026: iconst_0
    //   2027: invokevirtual ok : (Z)Lixe;
    //   2030: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   2033: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   2036: putstatic s.meq : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   2039: new ixe
    //   2042: dup
    //   2043: iconst_1
    //   2044: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   2047: dup
    //   2048: iconst_0
    //   2049: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   2052: aastore
    //   2053: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   2056: invokevirtual fyx : ()Lixe;
    //   2059: ldc_w 792801716
    //   2062: ldc_w -2142263198
    //   2065: isub
    //   2066: iconst_0
    //   2067: ior
    //   2068: ldc_w 269239944
    //   2071: iand
    //   2072: new java/lang/StringBuilder
    //   2075: dup
    //   2076: ldc_w 'Ｎ㼬Ｎ㼫Ｍ㼬缭㼫뼝뼯뼭缮ＭＫ뼩뼪뼭Ｍ뼭缮㼫Ｋ뼩Ｍ㼬缭㼫뼮뼩Ｋ㼫ＮＯＬ'
    //   2079: invokespecial <init> : (Ljava/lang/String;)V
    //   2082: swap
    //   2083: ldc_w 1636887091
    //   2086: ldc_w 1597633307
    //   2089: dup2
    //   2090: ishl
    //   2091: ixor
    //   2092: iadd
    //   2093: ldc_w 684383596
    //   2096: ixor
    //   2097: dup2
    //   2098: if_icmpge -> 2182
    //   2101: pop
    //   2102: dup2
    //   2103: invokevirtual charAt : (I)C
    //   2106: sipush #238
    //   2109: iadd
    //   2110: dup
    //   2111: iconst_0
    //   2112: iand
    //   2113: bipush #16
    //   2115: ishr
    //   2116: swap
    //   2117: iconst_0
    //   2118: ishl
    //   2119: ior
    //   2120: dup
    //   2121: ldc 65408
    //   2123: iand
    //   2124: bipush #7
    //   2126: ishr
    //   2127: swap
    //   2128: bipush #9
    //   2130: ishl
    //   2131: ior
    //   2132: dup
    //   2133: ldc_w 49152
    //   2136: iand
    //   2137: bipush #14
    //   2139: ishr
    //   2140: swap
    //   2141: iconst_2
    //   2142: ishl
    //   2143: ior
    //   2144: dup
    //   2145: ldc_w 65024
    //   2148: iand
    //   2149: bipush #9
    //   2151: ishr
    //   2152: swap
    //   2153: bipush #7
    //   2155: ishl
    //   2156: ior
    //   2157: i2c
    //   2158: dup
    //   2159: dup2_x2
    //   2160: pop2
    //   2161: dup2_x2
    //   2162: dup2_x1
    //   2163: pop2
    //   2164: invokevirtual setCharAt : (IC)V
    //   2167: pop
    //   2168: ldc_w -763501502
    //   2171: dup
    //   2172: ior
    //   2173: ldc_w -763501501
    //   2176: ixor
    //   2177: iadd
    //   2178: swap
    //   2179: goto -> 2082
    //   2182: pop2
    //   2183: invokevirtual toString : ()Ljava/lang/String;
    //   2186: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   2189: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   2192: getstatic net/minecraft/class_290.field_1576 : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   2195: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_29344 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   2198: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   2201: ldc_w 1486639505
    //   2204: ldc_w -156738548
    //   2207: iadd
    //   2208: ldc_w 1329900957
    //   2211: ixor
    //   2212: new java/lang/StringBuilder
    //   2215: dup
    //   2216: ldc_w '￣翞ￚ翜ￜ翣￣￁翢￡￣￙ￛ￡翠￡翣翁翥ￜ翣翤'
    //   2219: invokespecial <init> : (Ljava/lang/String;)V
    //   2222: swap
    //   2223: ldc_w -429085974
    //   2226: ldc_w 345822890
    //   2229: ishl
    //   2230: bipush #22
    //   2232: ior
    //   2233: ldc_w 135266583
    //   2236: iand
    //   2237: dup2
    //   2238: if_icmpge -> 2310
    //   2241: pop
    //   2242: dup2
    //   2243: invokevirtual charAt : (I)C
    //   2246: dup
    //   2247: ldc 65535
    //   2249: iand
    //   2250: iconst_0
    //   2251: ishr
    //   2252: swap
    //   2253: bipush #16
    //   2255: ishl
    //   2256: ior
    //   2257: dup
    //   2258: ldc 65535
    //   2260: iand
    //   2261: iconst_0
    //   2262: ishr
    //   2263: swap
    //   2264: bipush #16
    //   2266: ishl
    //   2267: ior
    //   2268: dup
    //   2269: ldc_w 32768
    //   2272: iand
    //   2273: bipush #15
    //   2275: ishr
    //   2276: swap
    //   2277: iconst_1
    //   2278: ishl
    //   2279: ior
    //   2280: bipush #43
    //   2282: iadd
    //   2283: sipush #129
    //   2286: iadd
    //   2287: i2c
    //   2288: dup
    //   2289: dup2_x2
    //   2290: pop2
    //   2291: dup2_x2
    //   2292: dup2_x1
    //   2293: pop2
    //   2294: invokevirtual setCharAt : (IC)V
    //   2297: pop
    //   2298: ldc_w 787534784
    //   2301: dup
    //   2302: isub
    //   2303: iconst_1
    //   2304: ixor
    //   2305: iadd
    //   2306: swap
    //   2307: goto -> 2222
    //   2310: pop2
    //   2311: invokevirtual toString : ()Ljava/lang/String;
    //   2314: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   2317: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   2320: ldc_w -1326749849
    //   2323: dup
    //   2324: ishr
    //   2325: iconst_0
    //   2326: ior
    //   2327: ldc_w 9578753
    //   2330: iand
    //   2331: new java/lang/StringBuilder
    //   2334: dup
    //   2335: ldc_w '⠂瀂蠂适怀怂耂怂䠂怂堀頂瀂ꀂ'
    //   2338: invokespecial <init> : (Ljava/lang/String;)V
    //   2341: swap
    //   2342: ldc_w 331425550
    //   2345: dup
    //   2346: imul
    //   2347: ldc_w -49199918
    //   2350: ixor
    //   2351: dup2
    //   2352: if_icmpge -> 2430
    //   2355: pop
    //   2356: dup2
    //   2357: invokevirtual charAt : (I)C
    //   2360: dup
    //   2361: ldc 65520
    //   2363: iand
    //   2364: iconst_4
    //   2365: ishr
    //   2366: swap
    //   2367: bipush #12
    //   2369: ishl
    //   2370: ior
    //   2371: dup
    //   2372: ldc_w 65504
    //   2375: iand
    //   2376: iconst_5
    //   2377: ishr
    //   2378: swap
    //   2379: bipush #11
    //   2381: ishl
    //   2382: ior
    //   2383: dup
    //   2384: ldc_w 65532
    //   2387: iand
    //   2388: iconst_2
    //   2389: ishr
    //   2390: swap
    //   2391: bipush #14
    //   2393: ishl
    //   2394: ior
    //   2395: sipush #139
    //   2398: iadd
    //   2399: sipush #184
    //   2402: ixor
    //   2403: i2c
    //   2404: dup
    //   2405: dup2_x2
    //   2406: pop2
    //   2407: dup2_x2
    //   2408: dup2_x1
    //   2409: pop2
    //   2410: invokevirtual setCharAt : (IC)V
    //   2413: pop
    //   2414: ldc_w -2047893146
    //   2417: ldc_w -1961310732
    //   2420: imul
    //   2421: ldc_w -1826008263
    //   2424: ixor
    //   2425: iadd
    //   2426: swap
    //   2427: goto -> 2341
    //   2430: pop2
    //   2431: invokevirtual toString : ()Ljava/lang/String;
    //   2434: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   2437: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   2440: getstatic com/mojang/blaze3d/platform/DepthTestFunction.LEQUAL_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   2443: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   2446: iconst_0
    //   2447: invokevirtual sc : (Z)Lixe;
    //   2450: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   2453: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   2456: iconst_0
    //   2457: invokevirtual ok : (Z)Lixe;
    //   2460: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   2463: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   2466: putstatic s.iak : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   2469: new ixe
    //   2472: dup
    //   2473: iconst_1
    //   2474: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   2477: dup
    //   2478: iconst_0
    //   2479: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   2482: aastore
    //   2483: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   2486: ldc_w -1591915421
    //   2489: ldc_w -806670975
    //   2492: ishr
    //   2493: ldc_w -795957711
    //   2496: ixor
    //   2497: new java/lang/StringBuilder
    //   2500: dup
    //   2501: ldc_w 'àÒàÊØÒÜÊ^êÒ¾ÆÞØÞäÊÈ'
    //   2504: invokespecial <init> : (Ljava/lang/String;)V
    //   2507: swap
    //   2508: ldc_w 962601774
    //   2511: ldc_w -1109895283
    //   2514: iand
    //   2515: bipush #19
    //   2517: ior
    //   2518: ldc_w -1030589421
    //   2521: iand
    //   2522: dup2
    //   2523: if_icmpge -> 2619
    //   2526: pop
    //   2527: dup2
    //   2528: invokevirtual charAt : (I)C
    //   2531: dup
    //   2532: ldc_w 57344
    //   2535: iand
    //   2536: bipush #13
    //   2538: ishr
    //   2539: swap
    //   2540: iconst_3
    //   2541: ishl
    //   2542: ior
    //   2543: dup
    //   2544: ldc_w 49152
    //   2547: iand
    //   2548: bipush #14
    //   2550: ishr
    //   2551: swap
    //   2552: iconst_2
    //   2553: ishl
    //   2554: ior
    //   2555: dup
    //   2556: ldc_w 65024
    //   2559: iand
    //   2560: bipush #9
    //   2562: ishr
    //   2563: swap
    //   2564: bipush #7
    //   2566: ishl
    //   2567: ior
    //   2568: dup
    //   2569: ldc_w 65532
    //   2572: iand
    //   2573: iconst_2
    //   2574: ishr
    //   2575: swap
    //   2576: bipush #14
    //   2578: ishl
    //   2579: ior
    //   2580: dup
    //   2581: ldc_w 63488
    //   2584: iand
    //   2585: bipush #11
    //   2587: ishr
    //   2588: swap
    //   2589: iconst_5
    //   2590: ishl
    //   2591: ior
    //   2592: i2c
    //   2593: dup
    //   2594: dup2_x2
    //   2595: pop2
    //   2596: dup2_x2
    //   2597: dup2_x1
    //   2598: pop2
    //   2599: invokevirtual setCharAt : (IC)V
    //   2602: pop
    //   2603: ldc_w -1539492726
    //   2606: ldc_w 947914114
    //   2609: iadd
    //   2610: ldc_w -591578611
    //   2613: ixor
    //   2614: iadd
    //   2615: swap
    //   2616: goto -> 2507
    //   2619: pop2
    //   2620: invokevirtual toString : ()Ljava/lang/String;
    //   2623: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   2626: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   2629: getstatic zn.vhg : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   2632: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   2635: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   2638: ldc_w 1398810427
    //   2641: ldc_w 1575717033
    //   2644: ishr
    //   2645: ldc_w 2732051
    //   2648: ixor
    //   2649: new java/lang/StringBuilder
    //   2652: dup
    //   2653: ldc_w '羒ﾍ羉ﾋ羋ﾒ羒罰ﾑ羐羒羈羊羐ﾏ羐ﾒｰﾔ羋ﾒﾓ'
    //   2656: invokespecial <init> : (Ljava/lang/String;)V
    //   2659: swap
    //   2660: ldc_w -2000342435
    //   2663: ldc_w 569880327
    //   2666: ixor
    //   2667: bipush #22
    //   2669: ior
    //   2670: ldc_w 1414079031
    //   2673: iand
    //   2674: dup2
    //   2675: if_icmpge -> 2743
    //   2678: pop
    //   2679: dup2
    //   2680: invokevirtual charAt : (I)C
    //   2683: sipush #193
    //   2686: iadd
    //   2687: bipush #106
    //   2689: iadd
    //   2690: sipush #132
    //   2693: isub
    //   2694: dup
    //   2695: ldc_w 32768
    //   2698: iand
    //   2699: bipush #15
    //   2701: ishr
    //   2702: swap
    //   2703: iconst_1
    //   2704: ishl
    //   2705: ior
    //   2706: dup
    //   2707: iconst_0
    //   2708: iand
    //   2709: bipush #16
    //   2711: ishr
    //   2712: swap
    //   2713: iconst_0
    //   2714: ishl
    //   2715: ior
    //   2716: i2c
    //   2717: dup
    //   2718: dup2_x2
    //   2719: pop2
    //   2720: dup2_x2
    //   2721: dup2_x1
    //   2722: pop2
    //   2723: invokevirtual setCharAt : (IC)V
    //   2726: pop
    //   2727: ldc_w -1115286509
    //   2730: dup
    //   2731: ishl
    //   2732: iconst_1
    //   2733: ior
    //   2734: ldc_w 1526823597
    //   2737: iand
    //   2738: iadd
    //   2739: swap
    //   2740: goto -> 2659
    //   2743: pop2
    //   2744: invokevirtual toString : ()Ljava/lang/String;
    //   2747: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   2750: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   2753: ldc_w -1835044448
    //   2756: dup
    //   2757: isub
    //   2758: iconst_0
    //   2759: ixor
    //   2760: new java/lang/StringBuilder
    //   2763: dup
    //   2764: ldc_w '饲䅲ॲⅲ⥲酲饲祼腲祲饲拾ᥲ祲慲祲酲煼ㅲ酲ॲ㥲'
    //   2767: invokespecial <init> : (Ljava/lang/String;)V
    //   2770: swap
    //   2771: ldc_w -2127019304
    //   2774: ldc_w -364582875
    //   2777: isub
    //   2778: ldc_w -1762436443
    //   2781: ixor
    //   2782: dup2
    //   2783: if_icmpge -> 2846
    //   2786: pop
    //   2787: dup2
    //   2788: invokevirtual charAt : (I)C
    //   2791: bipush #37
    //   2793: ixor
    //   2794: bipush #77
    //   2796: isub
    //   2797: sipush #237
    //   2800: isub
    //   2801: bipush #30
    //   2803: ixor
    //   2804: dup
    //   2805: ldc_w 63488
    //   2808: iand
    //   2809: bipush #11
    //   2811: ishr
    //   2812: swap
    //   2813: iconst_5
    //   2814: ishl
    //   2815: ior
    //   2816: i2c
    //   2817: dup
    //   2818: dup2_x2
    //   2819: pop2
    //   2820: dup2_x2
    //   2821: dup2_x1
    //   2822: pop2
    //   2823: invokevirtual setCharAt : (IC)V
    //   2826: pop
    //   2827: ldc_w 280186087
    //   2830: ldc_w 990112905
    //   2833: dup2
    //   2834: iand
    //   2835: iand
    //   2836: isub
    //   2837: ldc_w 11534439
    //   2840: ixor
    //   2841: iadd
    //   2842: swap
    //   2843: goto -> 2770
    //   2846: pop2
    //   2847: invokevirtual toString : ()Ljava/lang/String;
    //   2850: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   2853: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   2856: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   2859: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   2862: iconst_0
    //   2863: invokevirtual sc : (Z)Lixe;
    //   2866: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   2869: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   2872: iconst_1
    //   2873: invokevirtual ok : (Z)Lixe;
    //   2876: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   2879: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   2882: putstatic s.mfh : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   2885: new ixe
    //   2888: dup
    //   2889: iconst_1
    //   2890: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   2893: dup
    //   2894: iconst_0
    //   2895: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   2898: aastore
    //   2899: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   2902: ldc_w -812553133
    //   2905: ldc_w 1128322036
    //   2908: ishl
    //   2909: ldc_w -986710016
    //   2912: ixor
    //   2913: new java/lang/StringBuilder
    //   2916: dup
    //   2917: ldc_w '蠇焇蠇紇琇焇瘇紇뜇贇焇꜇笇眇琇眇訇紇簇꜇琇焇瘇紇謇'
    //   2920: invokespecial <init> : (Ljava/lang/String;)V
    //   2923: swap
    //   2924: ldc_w 857720578
    //   2927: ldc_w 872500983
    //   2930: ixor
    //   2931: ldc_w 119441900
    //   2934: ixor
    //   2935: dup2
    //   2936: if_icmpge -> 3015
    //   2939: pop
    //   2940: dup2
    //   2941: invokevirtual charAt : (I)C
    //   2944: dup
    //   2945: ldc 65535
    //   2947: iand
    //   2948: iconst_0
    //   2949: ishr
    //   2950: swap
    //   2951: bipush #16
    //   2953: ishl
    //   2954: ior
    //   2955: dup
    //   2956: ldc_w 63488
    //   2959: iand
    //   2960: bipush #11
    //   2962: ishr
    //   2963: swap
    //   2964: iconst_5
    //   2965: ishl
    //   2966: ior
    //   2967: sipush #158
    //   2970: isub
    //   2971: bipush #93
    //   2973: ixor
    //   2974: dup
    //   2975: ldc_w 57344
    //   2978: iand
    //   2979: bipush #13
    //   2981: ishr
    //   2982: swap
    //   2983: iconst_3
    //   2984: ishl
    //   2985: ior
    //   2986: i2c
    //   2987: dup
    //   2988: dup2_x2
    //   2989: pop2
    //   2990: dup2_x2
    //   2991: dup2_x1
    //   2992: pop2
    //   2993: invokevirtual setCharAt : (IC)V
    //   2996: pop
    //   2997: ldc_w 263795369
    //   3000: ldc_w -1279867186
    //   3003: iushr
    //   3004: iconst_1
    //   3005: ior
    //   3006: ldc_w -559153133
    //   3009: iand
    //   3010: iadd
    //   3011: swap
    //   3012: goto -> 2923
    //   3015: pop2
    //   3016: invokevirtual toString : ()Ljava/lang/String;
    //   3019: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   3022: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   3025: getstatic zn.vhg : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   3028: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_29344 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   3031: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   3034: ldc_w -22329429
    //   3037: ldc_w -1939246269
    //   3040: ishl
    //   3041: ldc_w -178635432
    //   3044: ixor
    //   3045: new java/lang/StringBuilder
    //   3048: dup
    //   3049: ldc_w '뿞?￡忠翠鿞뿞㿘?㿠뿞㿢뿠㿠忟㿠鿞Ῐ῟翠鿞忞'
    //   3052: invokespecial <init> : (Ljava/lang/String;)V
    //   3055: swap
    //   3056: ldc_w 746965781
    //   3059: dup
    //   3060: ishl
    //   3061: ldc_w 1654652950
    //   3064: ixor
    //   3065: dup2
    //   3066: if_icmpge -> 3130
    //   3069: pop
    //   3070: dup2
    //   3071: invokevirtual charAt : (I)C
    //   3074: dup
    //   3075: ldc_w 57344
    //   3078: iand
    //   3079: bipush #13
    //   3081: ishr
    //   3082: swap
    //   3083: iconst_3
    //   3084: ishl
    //   3085: ior
    //   3086: sipush #139
    //   3089: iadd
    //   3090: bipush #53
    //   3092: isub
    //   3093: sipush #186
    //   3096: ixor
    //   3097: sipush #130
    //   3100: iadd
    //   3101: i2c
    //   3102: dup
    //   3103: dup2_x2
    //   3104: pop2
    //   3105: dup2_x2
    //   3106: dup2_x1
    //   3107: pop2
    //   3108: invokevirtual setCharAt : (IC)V
    //   3111: pop
    //   3112: ldc_w -1059764199
    //   3115: ldc_w -1157267789
    //   3118: imul
    //   3119: iconst_1
    //   3120: ior
    //   3121: ldc_w -2122301435
    //   3124: iand
    //   3125: iadd
    //   3126: swap
    //   3127: goto -> 3055
    //   3130: pop2
    //   3131: invokevirtual toString : ()Ljava/lang/String;
    //   3134: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   3137: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   3140: ldc_w 441311757
    //   3143: dup
    //   3144: ishl
    //   3145: iconst_0
    //   3146: ior
    //   3147: ldc_w 1094455772
    //   3150: iand
    //   3151: new java/lang/StringBuilder
    //   3154: dup
    //   3155: ldc_w 'ਁ＀ﬀﰀँਁ였܁؁ਁ切؁́؁ँ씀ﴀँ︀'
    //   3158: invokespecial <init> : (Ljava/lang/String;)V
    //   3161: swap
    //   3162: ldc_w -1274418875
    //   3165: ldc_w -1622775064
    //   3168: iadd
    //   3169: bipush #22
    //   3171: ior
    //   3172: ldc_w -2069003434
    //   3175: iand
    //   3176: dup2
    //   3177: if_icmpge -> 3263
    //   3180: pop
    //   3181: dup2
    //   3182: invokevirtual charAt : (I)C
    //   3185: dup
    //   3186: ldc_w 64512
    //   3189: iand
    //   3190: bipush #10
    //   3192: ishr
    //   3193: swap
    //   3194: bipush #6
    //   3196: ishl
    //   3197: ior
    //   3198: dup
    //   3199: ldc_w 64512
    //   3202: iand
    //   3203: bipush #10
    //   3205: ishr
    //   3206: swap
    //   3207: bipush #6
    //   3209: ishl
    //   3210: ior
    //   3211: dup
    //   3212: ldc 65520
    //   3214: iand
    //   3215: iconst_4
    //   3216: ishr
    //   3217: swap
    //   3218: bipush #12
    //   3220: ishl
    //   3221: ior
    //   3222: sipush #151
    //   3225: isub
    //   3226: dup
    //   3227: iconst_0
    //   3228: iand
    //   3229: bipush #16
    //   3231: ishr
    //   3232: swap
    //   3233: iconst_0
    //   3234: ishl
    //   3235: ior
    //   3236: i2c
    //   3237: dup
    //   3238: dup2_x2
    //   3239: pop2
    //   3240: dup2_x2
    //   3241: dup2_x1
    //   3242: pop2
    //   3243: invokevirtual setCharAt : (IC)V
    //   3246: pop
    //   3247: ldc_w -1585420608
    //   3250: dup
    //   3251: iadd
    //   3252: iconst_1
    //   3253: ior
    //   3254: ldc_w 480321577
    //   3257: iand
    //   3258: iadd
    //   3259: swap
    //   3260: goto -> 3161
    //   3263: pop2
    //   3264: invokevirtual toString : ()Ljava/lang/String;
    //   3267: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   3270: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   3273: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   3276: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   3279: iconst_0
    //   3280: invokevirtual sc : (Z)Lixe;
    //   3283: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   3286: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   3289: iconst_1
    //   3290: invokevirtual ok : (Z)Lixe;
    //   3293: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   3296: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   3299: putstatic s.qkn : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   3302: new ixe
    //   3305: dup
    //   3306: iconst_1
    //   3307: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   3310: dup
    //   3311: iconst_0
    //   3312: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   3315: aastore
    //   3316: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   3319: ldc_w -1658085485
    //   3322: dup
    //   3323: ishl
    //   3324: ldc_w -57147392
    //   3327: ixor
    //   3328: new java/lang/StringBuilder
    //   3331: dup
    //   3332: ldc_w '䪋䫯䪋䫟䫻䫯䫳䫟䯷䪟䫯䨷䪛䫟䪫䪛䪟䪃䫟䫛'
    //   3335: invokespecial <init> : (Ljava/lang/String;)V
    //   3338: swap
    //   3339: ldc_w 1371009396
    //   3342: dup
    //   3343: ior
    //   3344: ldc_w 1371009376
    //   3347: ixor
    //   3348: dup2
    //   3349: if_icmpge -> 3428
    //   3352: pop
    //   3353: dup2
    //   3354: invokevirtual charAt : (I)C
    //   3357: dup
    //   3358: ldc 65535
    //   3360: iand
    //   3361: iconst_0
    //   3362: ishr
    //   3363: swap
    //   3364: bipush #16
    //   3366: ishl
    //   3367: ior
    //   3368: dup
    //   3369: ldc_w 63488
    //   3372: iand
    //   3373: bipush #11
    //   3375: ishr
    //   3376: swap
    //   3377: iconst_5
    //   3378: ishl
    //   3379: ior
    //   3380: bipush #105
    //   3382: ixor
    //   3383: dup
    //   3384: ldc 65408
    //   3386: iand
    //   3387: bipush #7
    //   3389: ishr
    //   3390: swap
    //   3391: bipush #9
    //   3393: ishl
    //   3394: ior
    //   3395: sipush #210
    //   3398: ixor
    //   3399: i2c
    //   3400: dup
    //   3401: dup2_x2
    //   3402: pop2
    //   3403: dup2_x2
    //   3404: dup2_x1
    //   3405: pop2
    //   3406: invokevirtual setCharAt : (IC)V
    //   3409: pop
    //   3410: ldc_w -2114597625
    //   3413: ldc_w 536491656
    //   3416: imul
    //   3417: iconst_1
    //   3418: ior
    //   3419: ldc_w 33886209
    //   3422: iand
    //   3423: iadd
    //   3424: swap
    //   3425: goto -> 3338
    //   3428: pop2
    //   3429: invokevirtual toString : ()Ljava/lang/String;
    //   3432: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   3435: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   3438: getstatic zn.uzp : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   3441: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   3444: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   3447: ldc_w 458212387
    //   3450: dup
    //   3451: iadd
    //   3452: iconst_0
    //   3453: ior
    //   3454: ldc_w -918530248
    //   3457: iand
    //   3458: new java/lang/StringBuilder
    //   3461: dup
    //   3462: ldc_w '´³ºGFµ´è«¨´¸·F£¸D¨¿¨µé¡Fµ·'
    //   3465: invokespecial <init> : (Ljava/lang/String;)V
    //   3468: swap
    //   3469: ldc_w 605960348
    //   3472: ldc_w -497345316
    //   3475: ior
    //   3476: bipush #18
    //   3478: ior
    //   3479: ldc_w 402702362
    //   3482: iand
    //   3483: dup2
    //   3484: if_icmpge -> 3538
    //   3487: pop
    //   3488: dup2
    //   3489: invokevirtual charAt : (I)C
    //   3492: bipush #113
    //   3494: ixor
    //   3495: sipush #181
    //   3498: ixor
    //   3499: iconst_4
    //   3500: isub
    //   3501: sipush #153
    //   3504: ixor
    //   3505: sipush #130
    //   3508: isub
    //   3509: i2c
    //   3510: dup
    //   3511: dup2_x2
    //   3512: pop2
    //   3513: dup2_x2
    //   3514: dup2_x1
    //   3515: pop2
    //   3516: invokevirtual setCharAt : (IC)V
    //   3519: pop
    //   3520: ldc_w 1272883033
    //   3523: ldc_w 1292555310
    //   3526: dup
    //   3527: imul
    //   3528: iand
    //   3529: ldc_w 1263804481
    //   3532: ixor
    //   3533: iadd
    //   3534: swap
    //   3535: goto -> 3468
    //   3538: pop2
    //   3539: invokevirtual toString : ()Ljava/lang/String;
    //   3542: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   3545: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   3548: ldc_w -1056724533
    //   3551: ldc_w 4404932
    //   3554: isub
    //   3555: iconst_0
    //   3556: ior
    //   3557: ldc_w 875531272
    //   3560: iand
    //   3561: new java/lang/StringBuilder
    //   3564: dup
    //   3565: ldc_w '˘ˍˆˉˊ˗˘ʔ˕˔˘˄˙ˊ˝˄ˈ˔ˑ˔˗ʓˋ˗ˆˌ'
    //   3568: invokespecial <init> : (Ljava/lang/String;)V
    //   3571: swap
    //   3572: ldc_w 1418583090
    //   3575: ldc_w -787359304
    //   3578: ishl
    //   3579: ldc_w 838860826
    //   3582: ixor
    //   3583: dup2
    //   3584: if_icmpge -> 3637
    //   3587: pop
    //   3588: dup2
    //   3589: invokevirtual charAt : (I)C
    //   3592: sipush #254
    //   3595: isub
    //   3596: sipush #205
    //   3599: isub
    //   3600: bipush #89
    //   3602: iadd
    //   3603: sipush #182
    //   3606: isub
    //   3607: bipush #61
    //   3609: isub
    //   3610: i2c
    //   3611: dup
    //   3612: dup2_x2
    //   3613: pop2
    //   3614: dup2_x2
    //   3615: dup2_x1
    //   3616: pop2
    //   3617: invokevirtual setCharAt : (IC)V
    //   3620: pop
    //   3621: ldc_w 162058693
    //   3624: ldc_w 733349710
    //   3627: ior
    //   3628: ldc_w 733927374
    //   3631: ixor
    //   3632: iadd
    //   3633: swap
    //   3634: goto -> 3571
    //   3637: pop2
    //   3638: invokevirtual toString : ()Ljava/lang/String;
    //   3641: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   3644: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   3647: ldc_w -1267344498
    //   3650: ldc_w 47582349
    //   3653: iand
    //   3654: ldc_w 5507212
    //   3657: ixor
    //   3658: new java/lang/StringBuilder
    //   3661: dup
    //   3662: ldc_w 'ꐃ翼⯼柼頃ꠃꐃ뀃柼'
    //   3665: invokespecial <init> : (Ljava/lang/String;)V
    //   3668: swap
    //   3669: ldc_w -922033628
    //   3672: ldc_w 1878839906
    //   3675: ixor
    //   3676: bipush #9
    //   3678: ior
    //   3679: ldc_w 577161
    //   3682: iand
    //   3683: dup2
    //   3684: if_icmpge -> 3743
    //   3687: pop
    //   3688: dup2
    //   3689: invokevirtual charAt : (I)C
    //   3692: dup
    //   3693: ldc_w 64512
    //   3696: iand
    //   3697: bipush #10
    //   3699: ishr
    //   3700: swap
    //   3701: bipush #6
    //   3703: ishl
    //   3704: ior
    //   3705: sipush #239
    //   3708: ixor
    //   3709: bipush #114
    //   3711: iadd
    //   3712: bipush #9
    //   3714: isub
    //   3715: bipush #6
    //   3717: iadd
    //   3718: i2c
    //   3719: dup
    //   3720: dup2_x2
    //   3721: pop2
    //   3722: dup2_x2
    //   3723: dup2_x1
    //   3724: pop2
    //   3725: invokevirtual setCharAt : (IC)V
    //   3728: pop
    //   3729: ldc_w 210941036
    //   3732: dup
    //   3733: ior
    //   3734: ldc_w 210941037
    //   3737: ixor
    //   3738: iadd
    //   3739: swap
    //   3740: goto -> 3668
    //   3743: pop2
    //   3744: invokevirtual toString : ()Ljava/lang/String;
    //   3747: invokevirtual inz : (Ljava/lang/String;)Lixe;
    //   3750: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   3753: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   3756: iconst_0
    //   3757: invokevirtual sc : (Z)Lixe;
    //   3760: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   3763: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   3766: iconst_1
    //   3767: invokevirtual ok : (Z)Lixe;
    //   3770: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   3773: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   3776: putstatic s.nl : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   3779: new ixe
    //   3782: dup
    //   3783: iconst_1
    //   3784: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   3787: dup
    //   3788: iconst_0
    //   3789: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   3792: aastore
    //   3793: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   3796: ldc_w -412499906
    //   3799: dup
    //   3800: ishl
    //   3801: iconst_0
    //   3802: ior
    //   3803: ldc_w 1808738285
    //   3806: iand
    //   3807: new java/lang/StringBuilder
    //   3810: dup
    //   3811: ldc_w 'ƶǍƶǉǒǍǔǉȓƻǓƸǒǊƣƺǉƾƺƹƸǉǊ'
    //   3814: invokespecial <init> : (Ljava/lang/String;)V
    //   3817: swap
    //   3818: ldc_w -1525390073
    //   3821: ldc_w 2044204041
    //   3824: isub
    //   3825: iconst_5
    //   3826: ior
    //   3827: ldc_w 1346579479
    //   3830: iand
    //   3831: dup2
    //   3832: if_icmpge -> 3885
    //   3835: pop
    //   3836: dup2
    //   3837: invokevirtual charAt : (I)C
    //   3840: bipush #100
    //   3842: isub
    //   3843: sipush #209
    //   3846: isub
    //   3847: bipush #17
    //   3849: iadd
    //   3850: bipush #113
    //   3852: isub
    //   3853: bipush #81
    //   3855: ixor
    //   3856: i2c
    //   3857: dup
    //   3858: dup2_x2
    //   3859: pop2
    //   3860: dup2_x2
    //   3861: dup2_x1
    //   3862: pop2
    //   3863: invokevirtual setCharAt : (IC)V
    //   3866: pop
    //   3867: ldc_w -1382814924
    //   3870: ldc_w 126793833
    //   3873: ior
    //   3874: iconst_1
    //   3875: ior
    //   3876: ldc_w 270533763
    //   3879: iand
    //   3880: iadd
    //   3881: swap
    //   3882: goto -> 3817
    //   3885: pop2
    //   3886: invokevirtual toString : ()Ljava/lang/String;
    //   3889: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   3892: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   3895: getstatic zn.vmx : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   3898: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   3901: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   3904: ldc_w 69836472
    //   3907: dup
    //   3908: iadd
    //   3909: ldc_w 139672944
    //   3912: ixor
    //   3913: new java/lang/StringBuilder
    //   3916: dup
    //   3917: ldc_w ''
    //   3920: invokespecial <init> : (Ljava/lang/String;)V
    //   3923: swap
    //   3924: ldc_w -810436089
    //   3927: ldc_w -102251517
    //   3930: iushr
    //   3931: bipush #26
    //   3933: ior
    //   3934: ldc_w -1040187206
    //   3937: iand
    //   3938: dup2
    //   3939: if_icmpge -> 4007
    //   3942: pop
    //   3943: dup2
    //   3944: invokevirtual charAt : (I)C
    //   3947: dup
    //   3948: ldc 65520
    //   3950: iand
    //   3951: iconst_4
    //   3952: ishr
    //   3953: swap
    //   3954: bipush #12
    //   3956: ishl
    //   3957: ior
    //   3958: dup
    //   3959: ldc_w 65532
    //   3962: iand
    //   3963: iconst_2
    //   3964: ishr
    //   3965: swap
    //   3966: bipush #14
    //   3968: ishl
    //   3969: ior
    //   3970: bipush #30
    //   3972: isub
    //   3973: bipush #103
    //   3975: ixor
    //   3976: sipush #138
    //   3979: iadd
    //   3980: i2c
    //   3981: dup
    //   3982: dup2_x2
    //   3983: pop2
    //   3984: dup2_x2
    //   3985: dup2_x1
    //   3986: pop2
    //   3987: invokevirtual setCharAt : (IC)V
    //   3990: pop
    //   3991: ldc_w 328334428
    //   3994: ldc_w 479837171
    //   3997: isub
    //   3998: ldc_w -151502744
    //   4001: ixor
    //   4002: iadd
    //   4003: swap
    //   4004: goto -> 3923
    //   4007: pop2
    //   4008: invokevirtual toString : ()Ljava/lang/String;
    //   4011: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   4014: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   4017: ldc_w 28671771
    //   4020: ldc_w 367546923
    //   4023: ior
    //   4024: iconst_0
    //   4025: ior
    //   4026: ldc_w 163844
    //   4029: iand
    //   4030: new java/lang/StringBuilder
    //   4033: dup
    //   4034: ldc_w '軠㫠因䫠䛠鋠軠ở髠Ỡ軠?諠䛠章?仠Ỡ⫠Ỡ鋠⋟䋠鋠因㻠'
    //   4037: invokespecial <init> : (Ljava/lang/String;)V
    //   4040: swap
    //   4041: ldc_w 1712120794
    //   4044: ldc_w -1186700718
    //   4047: ishl
    //   4048: ldc_w -1889009638
    //   4051: ixor
    //   4052: dup2
    //   4053: if_icmpge -> 4125
    //   4056: pop
    //   4057: dup2
    //   4058: invokevirtual charAt : (I)C
    //   4061: dup
    //   4062: ldc 65534
    //   4064: iand
    //   4065: iconst_1
    //   4066: ishr
    //   4067: swap
    //   4068: bipush #15
    //   4070: ishl
    //   4071: ior
    //   4072: sipush #145
    //   4075: iadd
    //   4076: dup
    //   4077: ldc_w 65024
    //   4080: iand
    //   4081: bipush #9
    //   4083: ishr
    //   4084: swap
    //   4085: bipush #7
    //   4087: ishl
    //   4088: ior
    //   4089: bipush #56
    //   4091: iadd
    //   4092: sipush #175
    //   4095: ixor
    //   4096: i2c
    //   4097: dup
    //   4098: dup2_x2
    //   4099: pop2
    //   4100: dup2_x2
    //   4101: dup2_x1
    //   4102: pop2
    //   4103: invokevirtual setCharAt : (IC)V
    //   4106: pop
    //   4107: ldc_w -231989534
    //   4110: ldc_w -112029303
    //   4113: imul
    //   4114: iconst_1
    //   4115: ior
    //   4116: sipush #17925
    //   4119: iand
    //   4120: iadd
    //   4121: swap
    //   4122: goto -> 4040
    //   4125: pop2
    //   4126: invokevirtual toString : ()Ljava/lang/String;
    //   4129: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   4132: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   4135: ldc_w 977004749
    //   4138: ldc_w -1519664575
    //   4141: ishl
    //   4142: ldc_w 1954009498
    //   4145: ixor
    //   4146: new java/lang/StringBuilder
    //   4149: dup
    //   4150: ldc_w '嚏䂏㖏䚏妏喏嚏厏䚏'
    //   4153: invokespecial <init> : (Ljava/lang/String;)V
    //   4156: swap
    //   4157: ldc_w 1073621092
    //   4160: ldc_w -230235354
    //   4163: imul
    //   4164: bipush #9
    //   4166: ior
    //   4167: ldc_w -1994648567
    //   4170: iand
    //   4171: dup2
    //   4172: if_icmpge -> 4243
    //   4175: pop
    //   4176: dup2
    //   4177: invokevirtual charAt : (I)C
    //   4180: bipush #81
    //   4182: iadd
    //   4183: bipush #33
    //   4185: iadd
    //   4186: dup
    //   4187: ldc_w 63488
    //   4190: iand
    //   4191: bipush #11
    //   4193: ishr
    //   4194: swap
    //   4195: iconst_5
    //   4196: ishl
    //   4197: ior
    //   4198: dup
    //   4199: ldc_w 57344
    //   4202: iand
    //   4203: bipush #13
    //   4205: ishr
    //   4206: swap
    //   4207: iconst_3
    //   4208: ishl
    //   4209: ior
    //   4210: sipush #226
    //   4213: isub
    //   4214: i2c
    //   4215: dup
    //   4216: dup2_x2
    //   4217: pop2
    //   4218: dup2_x2
    //   4219: dup2_x1
    //   4220: pop2
    //   4221: invokevirtual setCharAt : (IC)V
    //   4224: pop
    //   4225: ldc_w -1742579132
    //   4228: ldc_w 1151914798
    //   4231: ishl
    //   4232: iconst_1
    //   4233: ior
    //   4234: ldc_w 157991921
    //   4237: iand
    //   4238: iadd
    //   4239: swap
    //   4240: goto -> 4156
    //   4243: pop2
    //   4244: invokevirtual toString : ()Ljava/lang/String;
    //   4247: invokevirtual inz : (Ljava/lang/String;)Lixe;
    //   4250: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   4253: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   4256: iconst_0
    //   4257: invokevirtual sc : (Z)Lixe;
    //   4260: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   4263: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   4266: iconst_0
    //   4267: invokevirtual ok : (Z)Lixe;
    //   4270: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   4273: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   4276: putstatic s.zrp : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   4279: new ixe
    //   4282: dup
    //   4283: iconst_1
    //   4284: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   4287: dup
    //   4288: iconst_0
    //   4289: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   4292: aastore
    //   4293: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   4296: ldc_w 1256306790
    //   4299: ldc_w 780832454
    //   4302: isub
    //   4303: iconst_0
    //   4304: ior
    //   4305: ldc_w -2113928631
    //   4308: iand
    //   4309: new java/lang/StringBuilder
    //   4312: dup
    //   4313: ldc_w '鏥賥鏥胥蟥賥觥胥쫥郥賥뫥迥胥鯥迥'
    //   4316: invokespecial <init> : (Ljava/lang/String;)V
    //   4319: swap
    //   4320: ldc_w 1360773728
    //   4323: ldc_w 1817840298
    //   4326: dup2
    //   4327: ishl
    //   4328: imul
    //   4329: isub
    //   4330: ldc_w 902611568
    //   4333: ixor
    //   4334: dup2
    //   4335: if_icmpge -> 4412
    //   4338: pop
    //   4339: dup2
    //   4340: invokevirtual charAt : (I)C
    //   4343: bipush #28
    //   4345: iadd
    //   4346: dup
    //   4347: ldc_w 64512
    //   4350: iand
    //   4351: bipush #10
    //   4353: ishr
    //   4354: swap
    //   4355: bipush #6
    //   4357: ishl
    //   4358: ior
    //   4359: dup
    //   4360: ldc 65535
    //   4362: iand
    //   4363: iconst_0
    //   4364: ishr
    //   4365: swap
    //   4366: bipush #16
    //   4368: ishl
    //   4369: ior
    //   4370: bipush #121
    //   4372: ixor
    //   4373: dup
    //   4374: ldc_w 49152
    //   4377: iand
    //   4378: bipush #14
    //   4380: ishr
    //   4381: swap
    //   4382: iconst_2
    //   4383: ishl
    //   4384: ior
    //   4385: i2c
    //   4386: dup
    //   4387: dup2_x2
    //   4388: pop2
    //   4389: dup2_x2
    //   4390: dup2_x1
    //   4391: pop2
    //   4392: invokevirtual setCharAt : (IC)V
    //   4395: pop
    //   4396: ldc_w -2108501751
    //   4399: ldc_w -799295702
    //   4402: ixor
    //   4403: ldc_w 1376347682
    //   4406: ixor
    //   4407: iadd
    //   4408: swap
    //   4409: goto -> 4319
    //   4412: pop2
    //   4413: invokevirtual toString : ()Ljava/lang/String;
    //   4416: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   4419: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   4422: getstatic zn.uzp : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   4425: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   4428: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   4431: ldc_w -865265260
    //   4434: ldc_w 1587846454
    //   4437: dup_x1
    //   4438: iadd
    //   4439: isub
    //   4440: ldc_w 865265260
    //   4443: ixor
    //   4444: new java/lang/StringBuilder
    //   4447: dup
    //   4448: ldc_w 'भࡽࠍ࠽ࡍझभӭऽࡍॽऽӝढ़ࡍझऽ'
    //   4451: invokespecial <init> : (Ljava/lang/String;)V
    //   4454: swap
    //   4455: ldc_w -1732506521
    //   4458: dup
    //   4459: dup_x1
    //   4460: ishr
    //   4461: iadd
    //   4462: ldc_w -1746041746
    //   4465: ixor
    //   4466: dup2
    //   4467: if_icmpge -> 4532
    //   4470: pop
    //   4471: dup2
    //   4472: invokevirtual charAt : (I)C
    //   4475: sipush #203
    //   4478: isub
    //   4479: sipush #137
    //   4482: isub
    //   4483: sipush #169
    //   4486: isub
    //   4487: dup
    //   4488: ldc 65535
    //   4490: iand
    //   4491: iconst_0
    //   4492: ishr
    //   4493: swap
    //   4494: bipush #16
    //   4496: ishl
    //   4497: ior
    //   4498: dup
    //   4499: ldc 65520
    //   4501: iand
    //   4502: iconst_4
    //   4503: ishr
    //   4504: swap
    //   4505: bipush #12
    //   4507: ishl
    //   4508: ior
    //   4509: i2c
    //   4510: dup
    //   4511: dup2_x2
    //   4512: pop2
    //   4513: dup2_x2
    //   4514: dup2_x1
    //   4515: pop2
    //   4516: invokevirtual setCharAt : (IC)V
    //   4519: pop
    //   4520: ldc_w 1686647765
    //   4523: dup
    //   4524: isub
    //   4525: iconst_1
    //   4526: ixor
    //   4527: iadd
    //   4528: swap
    //   4529: goto -> 4454
    //   4532: pop2
    //   4533: invokevirtual toString : ()Ljava/lang/String;
    //   4536: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   4539: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   4542: ldc_w -2039272434
    //   4545: dup
    //   4546: imul
    //   4547: ldc_w 1143525572
    //   4550: ixor
    //   4551: new java/lang/StringBuilder
    //   4554: dup
    //   4555: ldc_w 'ɰɄȨȴȸɬɰŠɴȸʄɴŜȼɬȨɀ'
    //   4558: invokespecial <init> : (Ljava/lang/String;)V
    //   4561: swap
    //   4562: ldc_w -988233944
    //   4565: ldc_w -1883955943
    //   4568: iushr
    //   4569: bipush #115
    //   4571: ixor
    //   4572: dup2
    //   4573: if_icmpge -> 4641
    //   4576: pop
    //   4577: dup2
    //   4578: invokevirtual charAt : (I)C
    //   4581: bipush #80
    //   4583: isub
    //   4584: bipush #112
    //   4586: isub
    //   4587: dup
    //   4588: ldc 61440
    //   4590: iand
    //   4591: bipush #12
    //   4593: ishr
    //   4594: swap
    //   4595: iconst_4
    //   4596: ishl
    //   4597: ior
    //   4598: dup
    //   4599: ldc_w 65472
    //   4602: iand
    //   4603: bipush #6
    //   4605: ishr
    //   4606: swap
    //   4607: bipush #10
    //   4609: ishl
    //   4610: ior
    //   4611: bipush #7
    //   4613: iadd
    //   4614: i2c
    //   4615: dup
    //   4616: dup2_x2
    //   4617: pop2
    //   4618: dup2_x2
    //   4619: dup2_x1
    //   4620: pop2
    //   4621: invokevirtual setCharAt : (IC)V
    //   4624: pop
    //   4625: ldc_w -1202011081
    //   4628: dup
    //   4629: iushr
    //   4630: iconst_1
    //   4631: ior
    //   4632: ldc_w -362091389
    //   4635: iand
    //   4636: iadd
    //   4637: swap
    //   4638: goto -> 4561
    //   4641: pop2
    //   4642: invokevirtual toString : ()Ljava/lang/String;
    //   4645: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   4648: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   4651: ldc_w 2116400027
    //   4654: ldc_w -1389647018
    //   4657: imul
    //   4658: ldc_w 2041306898
    //   4661: ixor
    //   4662: new java/lang/StringBuilder
    //   4665: dup
    //   4666: ldc_w 'ꂚᲗ゗벚겚ꂚ풚'
    //   4669: invokespecial <init> : (Ljava/lang/String;)V
    //   4672: swap
    //   4673: ldc_w 1894129837
    //   4676: dup
    //   4677: ior
    //   4678: iconst_0
    //   4679: ior
    //   4680: ldc_w 33643595
    //   4683: iand
    //   4684: dup2
    //   4685: if_icmpge -> 4757
    //   4688: pop
    //   4689: dup2
    //   4690: invokevirtual charAt : (I)C
    //   4693: sipush #153
    //   4696: isub
    //   4697: dup
    //   4698: ldc 65534
    //   4700: iand
    //   4701: iconst_1
    //   4702: ishr
    //   4703: swap
    //   4704: bipush #15
    //   4706: ishl
    //   4707: ior
    //   4708: dup
    //   4709: ldc_w 65024
    //   4712: iand
    //   4713: bipush #9
    //   4715: ishr
    //   4716: swap
    //   4717: bipush #7
    //   4719: ishl
    //   4720: ior
    //   4721: bipush #122
    //   4723: ixor
    //   4724: bipush #99
    //   4726: iadd
    //   4727: i2c
    //   4728: dup
    //   4729: dup2_x2
    //   4730: pop2
    //   4731: dup2_x2
    //   4732: dup2_x1
    //   4733: pop2
    //   4734: invokevirtual setCharAt : (IC)V
    //   4737: pop
    //   4738: ldc_w 553608445
    //   4741: ldc_w 540545839
    //   4744: dup2
    //   4745: ishr
    //   4746: ishr
    //   4747: ior
    //   4748: ldc_w 553608444
    //   4751: ixor
    //   4752: iadd
    //   4753: swap
    //   4754: goto -> 4672
    //   4757: pop2
    //   4758: invokevirtual toString : ()Ljava/lang/String;
    //   4761: invokevirtual inz : (Ljava/lang/String;)Lixe;
    //   4764: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   4767: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   4770: iconst_0
    //   4771: invokevirtual sc : (Z)Lixe;
    //   4774: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   4777: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   4780: iconst_1
    //   4781: invokevirtual ok : (Z)Lixe;
    //   4784: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   4787: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   4790: putstatic s.rmu : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   4793: new ixe
    //   4796: dup
    //   4797: iconst_1
    //   4798: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   4801: dup
    //   4802: iconst_0
    //   4803: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   4806: aastore
    //   4807: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   4810: ldc_w -95325428
    //   4813: ldc_w 193432423
    //   4816: isub
    //   4817: iconst_0
    //   4818: ior
    //   4819: ldc_w 2234442
    //   4822: iand
    //   4823: new java/lang/StringBuilder
    //   4826: dup
    //   4827: ldc_w 'ꅏㅏꅏŎ慏ㅏ腏Ŏꅋꅏ酏텏ꅋㅏ煏셎ᅏŎ'
    //   4830: invokespecial <init> : (Ljava/lang/String;)V
    //   4833: swap
    //   4834: ldc_w -1970023249
    //   4837: ldc_w 328845104
    //   4840: ishl
    //   4841: bipush #19
    //   4843: ior
    //   4844: ldc_w 671146331
    //   4847: iand
    //   4848: dup2
    //   4849: if_icmpge -> 4922
    //   4852: pop
    //   4853: dup2
    //   4854: invokevirtual charAt : (I)C
    //   4857: sipush #206
    //   4860: isub
    //   4861: sipush #129
    //   4864: isub
    //   4865: dup
    //   4866: iconst_0
    //   4867: iand
    //   4868: bipush #16
    //   4870: ishr
    //   4871: swap
    //   4872: iconst_0
    //   4873: ishl
    //   4874: ior
    //   4875: dup
    //   4876: ldc 61440
    //   4878: iand
    //   4879: bipush #12
    //   4881: ishr
    //   4882: swap
    //   4883: iconst_4
    //   4884: ishl
    //   4885: ior
    //   4886: bipush #102
    //   4888: iadd
    //   4889: i2c
    //   4890: dup
    //   4891: dup2_x2
    //   4892: pop2
    //   4893: dup2_x2
    //   4894: dup2_x1
    //   4895: pop2
    //   4896: invokevirtual setCharAt : (IC)V
    //   4899: pop
    //   4900: ldc_w 1693644424
    //   4903: ldc_w -1932879709
    //   4906: ldc_w -1575764247
    //   4909: ishr
    //   4910: imul
    //   4911: iconst_1
    //   4912: ior
    //   4913: ldc_w 71892995
    //   4916: iand
    //   4917: iadd
    //   4918: swap
    //   4919: goto -> 4833
    //   4922: pop2
    //   4923: invokevirtual toString : ()Ljava/lang/String;
    //   4926: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   4929: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   4932: getstatic zn.qmk : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   4935: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   4938: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   4941: ldc_w -647483428
    //   4944: dup
    //   4945: ior
    //   4946: iconst_0
    //   4947: ior
    //   4948: ldc_w 33869857
    //   4951: iand
    //   4952: new java/lang/StringBuilder
    //   4955: dup
    //   4956: ldc_w '링껁ꟁ꫁ꯁ룁링痁뛁뗁링뫁珁뛁룁뗁꧁ꯁ링링痁ꣁꟁ링ꯁ瓁볁ꯁ룁뫁'
    //   4959: invokespecial <init> : (Ljava/lang/String;)V
    //   4962: swap
    //   4963: ldc_w 346272461
    //   4966: ldc_w -1750126912
    //   4969: ior
    //   4970: bipush #30
    //   4972: ior
    //   4973: ldc_w 135282974
    //   4976: iand
    //   4977: dup2
    //   4978: if_icmpge -> 5045
    //   4981: pop
    //   4982: dup2
    //   4983: invokevirtual charAt : (I)C
    //   4986: sipush #246
    //   4989: isub
    //   4990: dup
    //   4991: ldc_w 65532
    //   4994: iand
    //   4995: iconst_2
    //   4996: ishr
    //   4997: swap
    //   4998: bipush #14
    //   5000: ishl
    //   5001: ior
    //   5002: bipush #51
    //   5004: isub
    //   5005: dup
    //   5006: ldc_w 65472
    //   5009: iand
    //   5010: bipush #6
    //   5012: ishr
    //   5013: swap
    //   5014: bipush #10
    //   5016: ishl
    //   5017: ior
    //   5018: sipush #188
    //   5021: iadd
    //   5022: i2c
    //   5023: dup
    //   5024: dup2_x2
    //   5025: pop2
    //   5026: dup2_x2
    //   5027: dup2_x1
    //   5028: pop2
    //   5029: invokevirtual setCharAt : (IC)V
    //   5032: pop
    //   5033: ldc_w -493480165
    //   5036: dup
    //   5037: ixor
    //   5038: iconst_1
    //   5039: ixor
    //   5040: iadd
    //   5041: swap
    //   5042: goto -> 4962
    //   5045: pop2
    //   5046: invokevirtual toString : ()Ljava/lang/String;
    //   5049: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   5052: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   5055: ldc_w 913020597
    //   5058: ldc_w -1218991392
    //   5061: isub
    //   5062: iconst_0
    //   5063: ior
    //   5064: ldc_w -2145119192
    //   5067: iand
    //   5068: new java/lang/StringBuilder
    //   5071: dup
    //   5072: ldc_w '켝眝㼝圝弝윝켝꼟뜝꼝켝휝鼟뜝윝꼝伝弝켝켝꼟缝鼝㼝漝弝ꜟ朝윝㼝漝'
    //   5075: invokespecial <init> : (Ljava/lang/String;)V
    //   5078: swap
    //   5079: ldc_w 961777647
    //   5082: ldc_w 2091919459
    //   5085: imul
    //   5086: bipush #31
    //   5088: ior
    //   5089: ldc_w 29448863
    //   5092: iand
    //   5093: dup2
    //   5094: if_icmpge -> 5166
    //   5097: pop
    //   5098: dup2
    //   5099: invokevirtual charAt : (I)C
    //   5102: sipush #226
    //   5105: ixor
    //   5106: dup
    //   5107: ldc_w 63488
    //   5110: iand
    //   5111: bipush #11
    //   5113: ishr
    //   5114: swap
    //   5115: iconst_5
    //   5116: ishl
    //   5117: ior
    //   5118: bipush #28
    //   5120: isub
    //   5121: sipush #150
    //   5124: iadd
    //   5125: dup
    //   5126: iconst_0
    //   5127: iand
    //   5128: bipush #16
    //   5130: ishr
    //   5131: swap
    //   5132: iconst_0
    //   5133: ishl
    //   5134: ior
    //   5135: i2c
    //   5136: dup
    //   5137: dup2_x2
    //   5138: pop2
    //   5139: dup2_x2
    //   5140: dup2_x1
    //   5141: pop2
    //   5142: invokevirtual setCharAt : (IC)V
    //   5145: pop
    //   5146: ldc_w 213259930
    //   5149: ldc_w 751056861
    //   5152: dup
    //   5153: imul
    //   5154: imul
    //   5155: iconst_1
    //   5156: ior
    //   5157: ldc_w 9447441
    //   5160: iand
    //   5161: iadd
    //   5162: swap
    //   5163: goto -> 5078
    //   5166: pop2
    //   5167: invokevirtual toString : ()Ljava/lang/String;
    //   5170: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   5173: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   5176: ldc_w -96017442
    //   5179: ldc_w 1450674484
    //   5182: ishl
    //   5183: iconst_0
    //   5184: ior
    //   5185: ldc_w -2146747432
    //   5188: iand
    //   5189: new java/lang/StringBuilder
    //   5192: dup
    //   5193: ldc_w '쀾䀹耶쀺耿耾쀾>쀺'
    //   5196: invokespecial <init> : (Ljava/lang/String;)V
    //   5199: swap
    //   5200: ldc_w -528986828
    //   5203: ldc_w 2112629102
    //   5206: isub
    //   5207: ldc_w 1653351375
    //   5210: ixor
    //   5211: dup2
    //   5212: if_icmpge -> 5302
    //   5215: pop
    //   5216: dup2
    //   5217: invokevirtual charAt : (I)C
    //   5220: dup
    //   5221: ldc_w 65024
    //   5224: iand
    //   5225: bipush #9
    //   5227: ishr
    //   5228: swap
    //   5229: bipush #7
    //   5231: ishl
    //   5232: ior
    //   5233: dup
    //   5234: ldc_w 65532
    //   5237: iand
    //   5238: iconst_2
    //   5239: ishr
    //   5240: swap
    //   5241: bipush #14
    //   5243: ishl
    //   5244: ior
    //   5245: dup
    //   5246: ldc_w 65024
    //   5249: iand
    //   5250: bipush #9
    //   5252: ishr
    //   5253: swap
    //   5254: bipush #7
    //   5256: ishl
    //   5257: ior
    //   5258: dup
    //   5259: ldc_w 64512
    //   5262: iand
    //   5263: bipush #10
    //   5265: ishr
    //   5266: swap
    //   5267: bipush #6
    //   5269: ishl
    //   5270: ior
    //   5271: sipush #134
    //   5274: isub
    //   5275: i2c
    //   5276: dup
    //   5277: dup2_x2
    //   5278: pop2
    //   5279: dup2_x2
    //   5280: dup2_x1
    //   5281: pop2
    //   5282: invokevirtual setCharAt : (IC)V
    //   5285: pop
    //   5286: ldc_w 1696551586
    //   5289: ldc_w 1005508988
    //   5292: ishl
    //   5293: ldc_w 536870913
    //   5296: ixor
    //   5297: iadd
    //   5298: swap
    //   5299: goto -> 5199
    //   5302: pop2
    //   5303: invokevirtual toString : ()Ljava/lang/String;
    //   5306: invokevirtual inz : (Ljava/lang/String;)Lixe;
    //   5309: ldc_w -514603939
    //   5312: ldc_w 1782159342
    //   5315: iand
    //   5316: ldc_w 1611760716
    //   5319: ixor
    //   5320: new java/lang/StringBuilder
    //   5323: dup
    //   5324: ldc_w '睘嵘塘杘籘硘睘牘杘䭘'
    //   5327: invokespecial <init> : (Ljava/lang/String;)V
    //   5330: swap
    //   5331: ldc_w -1826118553
    //   5334: ldc_w -133726570
    //   5337: iushr
    //   5338: iconst_2
    //   5339: ior
    //   5340: ldc_w 1070357691
    //   5343: iand
    //   5344: dup2
    //   5345: if_icmpge -> 5423
    //   5348: pop
    //   5349: dup2
    //   5350: invokevirtual charAt : (I)C
    //   5353: dup
    //   5354: ldc_w 65532
    //   5357: iand
    //   5358: iconst_2
    //   5359: ishr
    //   5360: swap
    //   5361: bipush #14
    //   5363: ishl
    //   5364: ior
    //   5365: bipush #65
    //   5367: isub
    //   5368: dup
    //   5369: ldc 65535
    //   5371: iand
    //   5372: iconst_0
    //   5373: ishr
    //   5374: swap
    //   5375: bipush #16
    //   5377: ishl
    //   5378: ior
    //   5379: sipush #213
    //   5382: ixor
    //   5383: dup
    //   5384: ldc_w 65472
    //   5387: iand
    //   5388: bipush #6
    //   5390: ishr
    //   5391: swap
    //   5392: bipush #10
    //   5394: ishl
    //   5395: ior
    //   5396: i2c
    //   5397: dup
    //   5398: dup2_x2
    //   5399: pop2
    //   5400: dup2_x2
    //   5401: dup2_x1
    //   5402: pop2
    //   5403: invokevirtual setCharAt : (IC)V
    //   5406: pop
    //   5407: ldc_w 445839714
    //   5410: ldc_w 1883863362
    //   5413: ior
    //   5414: ldc_w 2061236579
    //   5417: ixor
    //   5418: iadd
    //   5419: swap
    //   5420: goto -> 5330
    //   5423: pop2
    //   5424: invokevirtual toString : ()Ljava/lang/String;
    //   5427: invokevirtual inz : (Ljava/lang/String;)Lixe;
    //   5430: ldc_w -249866688
    //   5433: dup
    //   5434: imul
    //   5435: ldc_w -829485056
    //   5438: ixor
    //   5439: new java/lang/StringBuilder
    //   5442: dup
    //   5443: ldc_w '耤;5耶耮<耶<'
    //   5446: invokespecial <init> : (Ljava/lang/String;)V
    //   5449: swap
    //   5450: ldc_w -607468872
    //   5453: ldc_w 1640993980
    //   5456: iand
    //   5457: iconst_0
    //   5458: ior
    //   5459: ldc_w 839149835
    //   5462: iand
    //   5463: dup2
    //   5464: if_icmpge -> 5532
    //   5467: pop
    //   5468: dup2
    //   5469: invokevirtual charAt : (I)C
    //   5472: dup
    //   5473: iconst_0
    //   5474: iand
    //   5475: bipush #16
    //   5477: ishr
    //   5478: swap
    //   5479: iconst_0
    //   5480: ishl
    //   5481: ior
    //   5482: dup
    //   5483: ldc_w 32768
    //   5486: iand
    //   5487: bipush #15
    //   5489: ishr
    //   5490: swap
    //   5491: iconst_1
    //   5492: ishl
    //   5493: ior
    //   5494: sipush #168
    //   5497: ixor
    //   5498: sipush #224
    //   5501: ixor
    //   5502: bipush #81
    //   5504: ixor
    //   5505: i2c
    //   5506: dup
    //   5507: dup2_x2
    //   5508: pop2
    //   5509: dup2_x2
    //   5510: dup2_x1
    //   5511: pop2
    //   5512: invokevirtual setCharAt : (IC)V
    //   5515: pop
    //   5516: ldc_w -1281516067
    //   5519: ldc_w -216216516
    //   5522: ishr
    //   5523: iconst_1
    //   5524: ior
    //   5525: iconst_5
    //   5526: iand
    //   5527: iadd
    //   5528: swap
    //   5529: goto -> 5449
    //   5532: pop2
    //   5533: invokevirtual toString : ()Ljava/lang/String;
    //   5536: getstatic net/minecraft/class_10789.field_60031 : Lnet/minecraft/class_10789;
    //   5539: invokevirtual pp : (Ljava/lang/String;Lnet/minecraft/class_10789;)Lixe;
    //   5542: ldc_w -1796732646
    //   5545: ldc_w -2022663415
    //   5548: ishl
    //   5549: iconst_0
    //   5550: ior
    //   5551: ldc_w 776029024
    //   5554: iand
    //   5555: new java/lang/StringBuilder
    //   5558: dup
    //   5559: ldc_w 'ĤȄɤɔɄŌɤˌɤ'
    //   5562: invokespecial <init> : (Ljava/lang/String;)V
    //   5565: swap
    //   5566: ldc_w 1013175900
    //   5569: ldc_w -1495336589
    //   5572: isub
    //   5573: ldc_w -1786454816
    //   5576: ixor
    //   5577: dup2
    //   5578: if_icmpge -> 5649
    //   5581: pop
    //   5582: dup2
    //   5583: invokevirtual charAt : (I)C
    //   5586: sipush #158
    //   5589: iadd
    //   5590: bipush #101
    //   5592: iadd
    //   5593: bipush #111
    //   5595: ixor
    //   5596: dup
    //   5597: ldc_w 64512
    //   5600: iand
    //   5601: bipush #10
    //   5603: ishr
    //   5604: swap
    //   5605: bipush #6
    //   5607: ishl
    //   5608: ior
    //   5609: dup
    //   5610: ldc_w 65024
    //   5613: iand
    //   5614: bipush #9
    //   5616: ishr
    //   5617: swap
    //   5618: bipush #7
    //   5620: ishl
    //   5621: ior
    //   5622: i2c
    //   5623: dup
    //   5624: dup2_x2
    //   5625: pop2
    //   5626: dup2_x2
    //   5627: dup2_x1
    //   5628: pop2
    //   5629: invokevirtual setCharAt : (IC)V
    //   5632: pop
    //   5633: ldc_w -1642084436
    //   5636: ldc_w -2053518026
    //   5639: iand
    //   5640: ldc_w -2078685915
    //   5643: ixor
    //   5644: iadd
    //   5645: swap
    //   5646: goto -> 5565
    //   5649: pop2
    //   5650: invokevirtual toString : ()Ljava/lang/String;
    //   5653: getstatic net/minecraft/class_10789.field_60031 : Lnet/minecraft/class_10789;
    //   5656: invokevirtual pp : (Ljava/lang/String;Lnet/minecraft/class_10789;)Lixe;
    //   5659: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   5662: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   5665: iconst_0
    //   5666: invokevirtual sc : (Z)Lixe;
    //   5669: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   5672: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   5675: iconst_0
    //   5676: invokevirtual ok : (Z)Lixe;
    //   5679: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   5682: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   5685: putstatic s.lce : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   5688: new ixe
    //   5691: dup
    //   5692: iconst_1
    //   5693: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   5696: dup
    //   5697: iconst_0
    //   5698: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   5701: aastore
    //   5702: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   5705: ldc_w -87533504
    //   5708: ldc_w 1322358308
    //   5711: ishl
    //   5712: ldc_w -1400536064
    //   5715: ixor
    //   5716: new java/lang/StringBuilder
    //   5719: dup
    //   5720: ldc_w '必뿆必㿇?뿆ῆ㿇翎鿇?㿅鿅翎?翆翅ῆ'
    //   5723: invokespecial <init> : (Ljava/lang/String;)V
    //   5726: swap
    //   5727: ldc_w -984228526
    //   5730: ldc_w -2007704487
    //   5733: imul
    //   5734: ldc_w -1812698736
    //   5737: ixor
    //   5738: dup2
    //   5739: if_icmpge -> 5802
    //   5742: pop
    //   5743: dup2
    //   5744: invokevirtual charAt : (I)C
    //   5747: bipush #52
    //   5749: ixor
    //   5750: dup
    //   5751: ldc_w 57344
    //   5754: iand
    //   5755: bipush #13
    //   5757: ishr
    //   5758: swap
    //   5759: iconst_3
    //   5760: ishl
    //   5761: ior
    //   5762: sipush #190
    //   5765: ixor
    //   5766: sipush #223
    //   5769: iadd
    //   5770: bipush #99
    //   5772: ixor
    //   5773: i2c
    //   5774: dup
    //   5775: dup2_x2
    //   5776: pop2
    //   5777: dup2_x2
    //   5778: dup2_x1
    //   5779: pop2
    //   5780: invokevirtual setCharAt : (IC)V
    //   5783: pop
    //   5784: ldc_w 1981404589
    //   5787: ldc_w 86112573
    //   5790: ishr
    //   5791: iconst_0
    //   5792: ior
    //   5793: ldc_w -1550005983
    //   5796: iand
    //   5797: iadd
    //   5798: swap
    //   5799: goto -> 5726
    //   5802: pop2
    //   5803: invokevirtual toString : ()Ljava/lang/String;
    //   5806: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   5809: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   5812: getstatic zn.qmk : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   5815: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   5818: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   5821: ldc_w -1489735332
    //   5824: dup
    //   5825: dup
    //   5826: isub
    //   5827: ishr
    //   5828: ldc_w -1489735332
    //   5831: ixor
    //   5832: new java/lang/StringBuilder
    //   5835: dup
    //   5836: ldc_w '＞ＡＨＭＬ７＞ｚＧＥ＜７｣；Ｌ７＝'
    //   5839: invokespecial <init> : (Ljava/lang/String;)V
    //   5842: swap
    //   5843: ldc_w 1870101815
    //   5846: ldc_w 1717264152
    //   5849: isub
    //   5850: ldc_w 152837646
    //   5853: ixor
    //   5854: dup2
    //   5855: if_icmpge -> 5907
    //   5858: pop
    //   5859: dup2
    //   5860: invokevirtual charAt : (I)C
    //   5863: bipush #123
    //   5865: iadd
    //   5866: sipush #142
    //   5869: iadd
    //   5870: sipush #219
    //   5873: ixor
    //   5874: bipush #91
    //   5876: isub
    //   5877: bipush #46
    //   5879: isub
    //   5880: i2c
    //   5881: dup
    //   5882: dup2_x2
    //   5883: pop2
    //   5884: dup2_x2
    //   5885: dup2_x1
    //   5886: pop2
    //   5887: invokevirtual setCharAt : (IC)V
    //   5890: pop
    //   5891: ldc_w 468165201
    //   5894: dup
    //   5895: ior
    //   5896: iconst_1
    //   5897: ior
    //   5898: ldc_w -1610589011
    //   5901: iand
    //   5902: iadd
    //   5903: swap
    //   5904: goto -> 5842
    //   5907: pop2
    //   5908: invokevirtual toString : ()Ljava/lang/String;
    //   5911: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   5914: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   5917: ldc_w 15824573
    //   5920: ldc_w 676069350
    //   5923: ishl
    //   5924: iconst_0
    //   5925: ior
    //   5926: ldc_w -1031778247
    //   5929: iand
    //   5930: new java/lang/StringBuilder
    //   5933: dup
    //   5934: ldc_w 'Ⴊ࿊໪ཊཪႊႪࠪຊ၊ᅪႊสཊဪᄪညࠊ༊ႊ໪༪'
    //   5937: invokespecial <init> : (Ljava/lang/String;)V
    //   5940: swap
    //   5941: ldc_w -530958465
    //   5944: ldc_w 175782518
    //   5947: ishl
    //   5948: ldc_w -541065194
    //   5951: ixor
    //   5952: dup2
    //   5953: if_icmpge -> 6020
    //   5956: pop
    //   5957: dup2
    //   5958: invokevirtual charAt : (I)C
    //   5961: bipush #74
    //   5963: ixor
    //   5964: dup
    //   5965: ldc_w 65504
    //   5968: iand
    //   5969: iconst_5
    //   5970: ishr
    //   5971: swap
    //   5972: bipush #11
    //   5974: ishl
    //   5975: ior
    //   5976: bipush #21
    //   5978: isub
    //   5979: dup
    //   5980: iconst_0
    //   5981: iand
    //   5982: bipush #16
    //   5984: ishr
    //   5985: swap
    //   5986: iconst_0
    //   5987: ishl
    //   5988: ior
    //   5989: iconst_1
    //   5990: iadd
    //   5991: i2c
    //   5992: dup
    //   5993: dup2_x2
    //   5994: pop2
    //   5995: dup2_x2
    //   5996: dup2_x1
    //   5997: pop2
    //   5998: invokevirtual setCharAt : (IC)V
    //   6001: pop
    //   6002: ldc_w -1292729576
    //   6005: ldc_w -853914779
    //   6008: iadd
    //   6009: iconst_0
    //   6010: ior
    //   6011: ldc_w 890318979
    //   6014: iand
    //   6015: iadd
    //   6016: swap
    //   6017: goto -> 5940
    //   6020: pop2
    //   6021: invokevirtual toString : ()Ljava/lang/String;
    //   6024: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   6027: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   6030: ldc_w -1397752600
    //   6033: dup
    //   6034: imul
    //   6035: ldc_w 2131333696
    //   6038: ixor
    //   6039: new java/lang/StringBuilder
    //   6042: dup
    //   6043: ldc_w '୎৮ा੎୾ା୎ଞ੎'
    //   6046: invokespecial <init> : (Ljava/lang/String;)V
    //   6049: swap
    //   6050: ldc_w 1463268236
    //   6053: dup
    //   6054: ixor
    //   6055: bipush #9
    //   6057: ior
    //   6058: ldc_w 1355960459
    //   6061: iand
    //   6062: dup2
    //   6063: if_icmpge -> 6148
    //   6066: pop
    //   6067: dup2
    //   6068: invokevirtual charAt : (I)C
    //   6071: dup
    //   6072: ldc 61440
    //   6074: iand
    //   6075: bipush #12
    //   6077: ishr
    //   6078: swap
    //   6079: iconst_4
    //   6080: ishl
    //   6081: ior
    //   6082: dup
    //   6083: ldc_w 49152
    //   6086: iand
    //   6087: bipush #14
    //   6089: ishr
    //   6090: swap
    //   6091: iconst_2
    //   6092: ishl
    //   6093: ior
    //   6094: bipush #127
    //   6096: iadd
    //   6097: dup
    //   6098: ldc 65520
    //   6100: iand
    //   6101: iconst_4
    //   6102: ishr
    //   6103: swap
    //   6104: bipush #12
    //   6106: ishl
    //   6107: ior
    //   6108: dup
    //   6109: ldc_w 65472
    //   6112: iand
    //   6113: bipush #6
    //   6115: ishr
    //   6116: swap
    //   6117: bipush #10
    //   6119: ishl
    //   6120: ior
    //   6121: i2c
    //   6122: dup
    //   6123: dup2_x2
    //   6124: pop2
    //   6125: dup2_x2
    //   6126: dup2_x1
    //   6127: pop2
    //   6128: invokevirtual setCharAt : (IC)V
    //   6131: pop
    //   6132: ldc_w -1623683555
    //   6135: ldc_w -2097161668
    //   6138: ishr
    //   6139: iconst_0
    //   6140: ior
    //   6141: iconst_1
    //   6142: iand
    //   6143: iadd
    //   6144: swap
    //   6145: goto -> 6049
    //   6148: pop2
    //   6149: invokevirtual toString : ()Ljava/lang/String;
    //   6152: invokevirtual inz : (Ljava/lang/String;)Lixe;
    //   6155: ldc_w 36728492
    //   6158: ldc_w -1482540379
    //   6161: iadd
    //   6162: ldc_w -1445811887
    //   6165: ixor
    //   6166: new java/lang/StringBuilder
    //   6169: dup
    //   6170: ldc_w '஀เൠ඀ୀ࿠ീ࿠'
    //   6173: invokespecial <init> : (Ljava/lang/String;)V
    //   6176: swap
    //   6177: ldc_w 410274741
    //   6180: ldc_w 1413133606
    //   6183: ior
    //   6184: bipush #8
    //   6186: ior
    //   6187: ldc_w -1551826872
    //   6190: iand
    //   6191: dup2
    //   6192: if_icmpge -> 6280
    //   6195: pop
    //   6196: dup2
    //   6197: invokevirtual charAt : (I)C
    //   6200: dup
    //   6201: ldc 65520
    //   6203: iand
    //   6204: iconst_4
    //   6205: ishr
    //   6206: swap
    //   6207: bipush #12
    //   6209: ishl
    //   6210: ior
    //   6211: dup
    //   6212: ldc 65534
    //   6214: iand
    //   6215: iconst_1
    //   6216: ishr
    //   6217: swap
    //   6218: bipush #15
    //   6220: ishl
    //   6221: ior
    //   6222: bipush #30
    //   6224: ixor
    //   6225: dup
    //   6226: ldc_w 65472
    //   6229: iand
    //   6230: bipush #6
    //   6232: ishr
    //   6233: swap
    //   6234: bipush #10
    //   6236: ishl
    //   6237: ior
    //   6238: dup
    //   6239: ldc_w 64512
    //   6242: iand
    //   6243: bipush #10
    //   6245: ishr
    //   6246: swap
    //   6247: bipush #6
    //   6249: ishl
    //   6250: ior
    //   6251: i2c
    //   6252: dup
    //   6253: dup2_x2
    //   6254: pop2
    //   6255: dup2_x2
    //   6256: dup2_x1
    //   6257: pop2
    //   6258: invokevirtual setCharAt : (IC)V
    //   6261: pop
    //   6262: ldc_w 211829621
    //   6265: ldc_w -1513187383
    //   6268: isub
    //   6269: iconst_1
    //   6270: ior
    //   6271: ldc_w 405034001
    //   6274: iand
    //   6275: iadd
    //   6276: swap
    //   6277: goto -> 6176
    //   6280: pop2
    //   6281: invokevirtual toString : ()Ljava/lang/String;
    //   6284: getstatic net/minecraft/class_10789.field_60031 : Lnet/minecraft/class_10789;
    //   6287: invokevirtual pp : (Ljava/lang/String;Lnet/minecraft/class_10789;)Lixe;
    //   6290: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   6293: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   6296: iconst_0
    //   6297: invokevirtual sc : (Z)Lixe;
    //   6300: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   6303: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   6306: iconst_0
    //   6307: invokevirtual ok : (Z)Lixe;
    //   6310: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   6313: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   6316: putstatic s.mcw : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   6319: new ixe
    //   6322: dup
    //   6323: iconst_1
    //   6324: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   6327: dup
    //   6328: iconst_0
    //   6329: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   6332: aastore
    //   6333: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   6336: ldc_w 1183076774
    //   6339: dup
    //   6340: ishr
    //   6341: ldc_w 18485574
    //   6344: ixor
    //   6345: new java/lang/StringBuilder
    //   6348: dup
    //   6349: ldc_w '蛳譳蛳赳裳譳蟳赳桳跳裳蕳藳桳蕳蛳'
    //   6352: invokespecial <init> : (Ljava/lang/String;)V
    //   6355: swap
    //   6356: ldc_w 40567919
    //   6359: ldc_w -1530590468
    //   6362: iadd
    //   6363: ldc_w -1490022533
    //   6366: ixor
    //   6367: dup2
    //   6368: if_icmpge -> 6430
    //   6371: pop
    //   6372: dup2
    //   6373: invokevirtual charAt : (I)C
    //   6376: sipush #202
    //   6379: isub
    //   6380: bipush #41
    //   6382: ixor
    //   6383: dup
    //   6384: ldc 65408
    //   6386: iand
    //   6387: bipush #7
    //   6389: ishr
    //   6390: swap
    //   6391: bipush #9
    //   6393: ishl
    //   6394: ior
    //   6395: sipush #190
    //   6398: isub
    //   6399: bipush #62
    //   6401: ixor
    //   6402: i2c
    //   6403: dup
    //   6404: dup2_x2
    //   6405: pop2
    //   6406: dup2_x2
    //   6407: dup2_x1
    //   6408: pop2
    //   6409: invokevirtual setCharAt : (IC)V
    //   6412: pop
    //   6413: ldc_w -1655098778
    //   6416: ldc_w 1501031006
    //   6419: swap
    //   6420: iadd
    //   6421: ldc_w -154067771
    //   6424: ixor
    //   6425: iadd
    //   6426: swap
    //   6427: goto -> 6355
    //   6430: pop2
    //   6431: invokevirtual toString : ()Ljava/lang/String;
    //   6434: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   6437: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   6440: getstatic zn.qmk : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   6443: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   6446: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   6449: ldc_w -56904047
    //   6452: ldc_w -90401543
    //   6455: iushr
    //   6456: iconst_0
    //   6457: ior
    //   6458: ldc_w -1590535807
    //   6461: iand
    //   6462: new java/lang/StringBuilder
    //   6465: dup
    //   6466: ldc_w '힀흀'
    //   6469: invokespecial <init> : (Ljava/lang/String;)V
    //   6472: swap
    //   6473: ldc_w -846639116
    //   6476: ldc_w 1249680797
    //   6479: iushr
    //   6480: bipush #17
    //   6482: ior
    //   6483: ldc_w 1766613169
    //   6486: iand
    //   6487: dup2
    //   6488: if_icmpge -> 6571
    //   6491: pop
    //   6492: dup2
    //   6493: invokevirtual charAt : (I)C
    //   6496: dup
    //   6497: ldc_w 65024
    //   6500: iand
    //   6501: bipush #9
    //   6503: ishr
    //   6504: swap
    //   6505: bipush #7
    //   6507: ishl
    //   6508: ior
    //   6509: dup
    //   6510: ldc 65535
    //   6512: iand
    //   6513: iconst_0
    //   6514: ishr
    //   6515: swap
    //   6516: bipush #16
    //   6518: ishl
    //   6519: ior
    //   6520: sipush #133
    //   6523: isub
    //   6524: dup
    //   6525: ldc_w 57344
    //   6528: iand
    //   6529: bipush #13
    //   6531: ishr
    //   6532: swap
    //   6533: iconst_3
    //   6534: ishl
    //   6535: ior
    //   6536: sipush #250
    //   6539: iadd
    //   6540: i2c
    //   6541: dup
    //   6542: dup2_x2
    //   6543: pop2
    //   6544: dup2_x2
    //   6545: dup2_x1
    //   6546: pop2
    //   6547: invokevirtual setCharAt : (IC)V
    //   6550: pop
    //   6551: ldc_w -2131559887
    //   6554: ldc_w 2133952231
    //   6557: ldc_w 184441836
    //   6560: ixor
    //   6561: iadd
    //   6562: ldc_w -155003075
    //   6565: ixor
    //   6566: iadd
    //   6567: swap
    //   6568: goto -> 6472
    //   6571: pop2
    //   6572: invokevirtual toString : ()Ljava/lang/String;
    //   6575: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   6578: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   6581: ldc_w -917712128
    //   6584: ldc_w -1978243052
    //   6587: dup2
    //   6588: ior
    //   6589: ior
    //   6590: ior
    //   6591: ldc_w -882967788
    //   6594: ixor
    //   6595: new java/lang/StringBuilder
    //   6598: dup
    //   6599: ldc_w 'ᢰỰᴰᯰᰰᡰᢰධᱰᷰᠰᡰᆰᠰᣰ൰᭰ᡰᴰ᮰'
    //   6602: invokespecial <init> : (Ljava/lang/String;)V
    //   6605: swap
    //   6606: ldc_w 29313002
    //   6609: ldc_w -1843432036
    //   6612: ior
    //   6613: ldc_w -1816168470
    //   6616: ixor
    //   6617: dup2
    //   6618: if_icmpge -> 6692
    //   6621: pop
    //   6622: dup2
    //   6623: invokevirtual charAt : (I)C
    //   6626: dup
    //   6627: ldc 65520
    //   6629: iand
    //   6630: iconst_4
    //   6631: ishr
    //   6632: swap
    //   6633: bipush #12
    //   6635: ishl
    //   6636: ior
    //   6637: sipush #159
    //   6640: isub
    //   6641: sipush #168
    //   6644: iadd
    //   6645: dup
    //   6646: ldc_w 65532
    //   6649: iand
    //   6650: iconst_2
    //   6651: ishr
    //   6652: swap
    //   6653: bipush #14
    //   6655: ishl
    //   6656: ior
    //   6657: bipush #22
    //   6659: ixor
    //   6660: i2c
    //   6661: dup
    //   6662: dup2_x2
    //   6663: pop2
    //   6664: dup2_x2
    //   6665: dup2_x1
    //   6666: pop2
    //   6667: invokevirtual setCharAt : (IC)V
    //   6670: pop
    //   6671: ldc_w -1023272097
    //   6674: ldc_w -1997756997
    //   6677: dup2
    //   6678: ixor
    //   6679: imul
    //   6680: ixor
    //   6681: iconst_1
    //   6682: ior
    //   6683: ldc_w 237076517
    //   6686: iand
    //   6687: iadd
    //   6688: swap
    //   6689: goto -> 6605
    //   6692: pop2
    //   6693: invokevirtual toString : ()Ljava/lang/String;
    //   6696: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   6699: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   6702: ldc_w -1150168481
    //   6705: ldc_w 420109927
    //   6708: isub
    //   6709: iconst_0
    //   6710: ior
    //   6711: ldc_w 421005315
    //   6714: iand
    //   6715: new java/lang/StringBuilder
    //   6718: dup
    //   6719: ldc_w 'ϭҕѱέСϱϭЉέ'
    //   6722: invokespecial <init> : (Ljava/lang/String;)V
    //   6725: swap
    //   6726: ldc_w -2043917768
    //   6729: ldc_w -729921184
    //   6732: ldc_w -1186454347
    //   6735: isub
    //   6736: iand
    //   6737: ldc_w 35913761
    //   6740: ixor
    //   6741: dup2
    //   6742: if_icmpge -> 6799
    //   6745: pop
    //   6746: dup2
    //   6747: invokevirtual charAt : (I)C
    //   6750: bipush #14
    //   6752: iadd
    //   6753: sipush #158
    //   6756: isub
    //   6757: bipush #29
    //   6759: isub
    //   6760: dup
    //   6761: ldc_w 65532
    //   6764: iand
    //   6765: iconst_2
    //   6766: ishr
    //   6767: swap
    //   6768: bipush #14
    //   6770: ishl
    //   6771: ior
    //   6772: sipush #165
    //   6775: ixor
    //   6776: i2c
    //   6777: dup
    //   6778: dup2_x2
    //   6779: pop2
    //   6780: dup2_x2
    //   6781: dup2_x1
    //   6782: pop2
    //   6783: invokevirtual setCharAt : (IC)V
    //   6786: pop
    //   6787: ldc_w -320497215
    //   6790: dup
    //   6791: isub
    //   6792: iconst_1
    //   6793: ixor
    //   6794: iadd
    //   6795: swap
    //   6796: goto -> 6725
    //   6799: pop2
    //   6800: invokevirtual toString : ()Ljava/lang/String;
    //   6803: invokevirtual inz : (Ljava/lang/String;)Lixe;
    //   6806: ldc_w 690301647
    //   6809: ldc_w 513818682
    //   6812: imul
    //   6813: ldc_w -1602260250
    //   6816: ixor
    //   6817: new java/lang/StringBuilder
    //   6820: dup
    //   6821: ldc_w ' 쀄倅 䀂င䀅င'
    //   6824: invokespecial <init> : (Ljava/lang/String;)V
    //   6827: swap
    //   6828: ldc_w 1525910296
    //   6831: ldc_w 481326305
    //   6834: ishl
    //   6835: bipush #8
    //   6837: ior
    //   6838: ldc_w 1074807242
    //   6841: iand
    //   6842: dup2
    //   6843: if_icmpge -> 6916
    //   6846: pop
    //   6847: dup2
    //   6848: invokevirtual charAt : (I)C
    //   6851: dup
    //   6852: ldc 61440
    //   6854: iand
    //   6855: bipush #12
    //   6857: ishr
    //   6858: swap
    //   6859: iconst_4
    //   6860: ishl
    //   6861: ior
    //   6862: dup
    //   6863: iconst_0
    //   6864: iand
    //   6865: bipush #16
    //   6867: ishr
    //   6868: swap
    //   6869: iconst_0
    //   6870: ishl
    //   6871: ior
    //   6872: sipush #178
    //   6875: iadd
    //   6876: dup
    //   6877: ldc 65535
    //   6879: iand
    //   6880: iconst_0
    //   6881: ishr
    //   6882: swap
    //   6883: bipush #16
    //   6885: ishl
    //   6886: ior
    //   6887: sipush #146
    //   6890: isub
    //   6891: i2c
    //   6892: dup
    //   6893: dup2_x2
    //   6894: pop2
    //   6895: dup2_x2
    //   6896: dup2_x1
    //   6897: pop2
    //   6898: invokevirtual setCharAt : (IC)V
    //   6901: pop
    //   6902: ldc_w -858561519
    //   6905: dup
    //   6906: iadd
    //   6907: ldc_w -1717123037
    //   6910: ixor
    //   6911: iadd
    //   6912: swap
    //   6913: goto -> 6827
    //   6916: pop2
    //   6917: invokevirtual toString : ()Ljava/lang/String;
    //   6920: getstatic net/minecraft/class_10789.field_60031 : Lnet/minecraft/class_10789;
    //   6923: invokevirtual pp : (Ljava/lang/String;Lnet/minecraft/class_10789;)Lixe;
    //   6926: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   6929: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   6932: iconst_0
    //   6933: invokevirtual sc : (Z)Lixe;
    //   6936: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   6939: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   6942: iconst_0
    //   6943: invokevirtual ok : (Z)Lixe;
    //   6946: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   6949: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   6952: putstatic s.oka : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   6955: new ixe
    //   6958: dup
    //   6959: iconst_1
    //   6960: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   6963: dup
    //   6964: iconst_0
    //   6965: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   6968: aastore
    //   6969: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   6972: ldc_w 1062943293
    //   6975: ldc_w 2143892579
    //   6978: iadd
    //   6979: iconst_0
    //   6980: ior
    //   6981: ldc_w 1075347463
    //   6984: iand
    //   6985: new java/lang/StringBuilder
    //   6988: dup
    //   6989: ldc_w '÷ð÷ìóðõì¶ùöüõëìëæîóèúú'
    //   6992: invokespecial <init> : (Ljava/lang/String;)V
    //   6995: swap
    //   6996: ldc_w -888364289
    //   6999: ldc_w -194733599
    //   7002: dup_x1
    //   7003: ior
    //   7004: iadd
    //   7005: ldc_w -204384778
    //   7008: ixor
    //   7009: dup2
    //   7010: if_icmpge -> 7062
    //   7013: pop
    //   7014: dup2
    //   7015: invokevirtual charAt : (I)C
    //   7018: bipush #88
    //   7020: iadd
    //   7021: bipush #126
    //   7023: isub
    //   7024: sipush #199
    //   7027: iadd
    //   7028: bipush #106
    //   7030: isub
    //   7031: sipush #190
    //   7034: isub
    //   7035: i2c
    //   7036: dup
    //   7037: dup2_x2
    //   7038: pop2
    //   7039: dup2_x2
    //   7040: dup2_x1
    //   7041: pop2
    //   7042: invokevirtual setCharAt : (IC)V
    //   7045: pop
    //   7046: ldc_w -742939176
    //   7049: dup
    //   7050: iadd
    //   7051: iconst_1
    //   7052: ior
    //   7053: ldc_w 1074802693
    //   7056: iand
    //   7057: iadd
    //   7058: swap
    //   7059: goto -> 6995
    //   7062: pop2
    //   7063: invokevirtual toString : ()Ljava/lang/String;
    //   7066: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   7069: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   7072: getstatic zn.qmk : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   7075: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   7078: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   7081: ldc_w -2130358788
    //   7084: ldc_w 1219463775
    //   7087: ishr
    //   7088: iconst_m1
    //   7089: ixor
    //   7090: new java/lang/StringBuilder
    //   7093: dup
    //   7094: ldc_w 'ľđĈčČĿľźĿĺļĻčČčĊĒĕĈľľŻŃČĿĽ'
    //   7097: invokespecial <init> : (Ljava/lang/String;)V
    //   7100: swap
    //   7101: ldc_w -540607347
    //   7104: dup
    //   7105: ishr
    //   7106: ldc_w -66003
    //   7109: ixor
    //   7110: dup2
    //   7111: if_icmpge -> 7165
    //   7114: pop
    //   7115: dup2
    //   7116: invokevirtual charAt : (I)C
    //   7119: sipush #136
    //   7122: isub
    //   7123: sipush #207
    //   7126: ixor
    //   7127: bipush #28
    //   7129: ixor
    //   7130: bipush #109
    //   7132: iadd
    //   7133: bipush #95
    //   7135: isub
    //   7136: i2c
    //   7137: dup
    //   7138: dup2_x2
    //   7139: pop2
    //   7140: dup2_x2
    //   7141: dup2_x1
    //   7142: pop2
    //   7143: invokevirtual setCharAt : (IC)V
    //   7146: pop
    //   7147: ldc_w -316541265
    //   7150: dup
    //   7151: dup_x1
    //   7152: ixor
    //   7153: iand
    //   7154: iconst_1
    //   7155: ior
    //   7156: ldc_w 30756057
    //   7159: iand
    //   7160: iadd
    //   7161: swap
    //   7162: goto -> 7100
    //   7165: pop2
    //   7166: invokevirtual toString : ()Ljava/lang/String;
    //   7169: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   7172: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   7175: ldc_w 1856059592
    //   7178: ldc_w -1902592233
    //   7181: ldc_w 1849167213
    //   7184: ishl
    //   7185: ishr
    //   7186: ldc_w 1856059592
    //   7189: ixor
    //   7190: new java/lang/StringBuilder
    //   7193: dup
    //   7194: ldc_w '피풼'
    //   7197: invokespecial <init> : (Ljava/lang/String;)V
    //   7200: swap
    //   7201: ldc_w 546145035
    //   7204: ldc_w 1733716395
    //   7207: ishr
    //   7208: ldc_w 266666
    //   7211: ixor
    //   7212: dup2
    //   7213: if_icmpge -> 7294
    //   7216: pop
    //   7217: dup2
    //   7218: invokevirtual charAt : (I)C
    //   7221: dup
    //   7222: ldc 65535
    //   7224: iand
    //   7225: iconst_0
    //   7226: ishr
    //   7227: swap
    //   7228: bipush #16
    //   7230: ishl
    //   7231: ior
    //   7232: sipush #189
    //   7235: isub
    //   7236: dup
    //   7237: ldc_w 64512
    //   7240: iand
    //   7241: bipush #10
    //   7243: ishr
    //   7244: swap
    //   7245: bipush #6
    //   7247: ishl
    //   7248: ior
    //   7249: dup
    //   7250: ldc_w 57344
    //   7253: iand
    //   7254: bipush #13
    //   7256: ishr
    //   7257: swap
    //   7258: iconst_3
    //   7259: ishl
    //   7260: ior
    //   7261: sipush #135
    //   7264: iadd
    //   7265: i2c
    //   7266: dup
    //   7267: dup2_x2
    //   7268: pop2
    //   7269: dup2_x2
    //   7270: dup2_x1
    //   7271: pop2
    //   7272: invokevirtual setCharAt : (IC)V
    //   7275: pop
    //   7276: ldc_w 70738625
    //   7279: ldc_w 2085397031
    //   7282: iadd
    //   7283: iconst_1
    //   7284: ior
    //   7285: ldc_w 141697555
    //   7288: iand
    //   7289: iadd
    //   7290: swap
    //   7291: goto -> 7200
    //   7294: pop2
    //   7295: invokevirtual toString : ()Ljava/lang/String;
    //   7298: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   7301: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   7304: ldc_w 394500006
    //   7307: ldc_w 297481626
    //   7310: ldc_w 293701431
    //   7313: iadd
    //   7314: imul
    //   7315: ldc_w 313833094
    //   7318: ixor
    //   7319: new java/lang/StringBuilder
    //   7322: dup
    //   7323: ldc_w '砳렌㠱砳렰㠋砷㠲'
    //   7326: invokespecial <init> : (Ljava/lang/String;)V
    //   7329: swap
    //   7330: ldc_w 1435585776
    //   7333: dup
    //   7334: ishl
    //   7335: ldc_w 1290797065
    //   7338: ixor
    //   7339: dup2
    //   7340: if_icmpge -> 7407
    //   7343: pop
    //   7344: dup2
    //   7345: invokevirtual charAt : (I)C
    //   7348: sipush #146
    //   7351: ixor
    //   7352: sipush #135
    //   7355: isub
    //   7356: dup
    //   7357: ldc_w 63488
    //   7360: iand
    //   7361: bipush #11
    //   7363: ishr
    //   7364: swap
    //   7365: iconst_5
    //   7366: ishl
    //   7367: ior
    //   7368: sipush #231
    //   7371: ixor
    //   7372: dup
    //   7373: ldc_w 65528
    //   7376: iand
    //   7377: iconst_3
    //   7378: ishr
    //   7379: swap
    //   7380: bipush #13
    //   7382: ishl
    //   7383: ior
    //   7384: i2c
    //   7385: dup
    //   7386: dup2_x2
    //   7387: pop2
    //   7388: dup2_x2
    //   7389: dup2_x1
    //   7390: pop2
    //   7391: invokevirtual setCharAt : (IC)V
    //   7394: pop
    //   7395: ldc_w -2028266424
    //   7398: dup
    //   7399: isub
    //   7400: iconst_1
    //   7401: ixor
    //   7402: iadd
    //   7403: swap
    //   7404: goto -> 7329
    //   7407: pop2
    //   7408: invokevirtual toString : ()Ljava/lang/String;
    //   7411: invokevirtual inz : (Ljava/lang/String;)Lixe;
    //   7414: ldc_w -239342005
    //   7417: dup
    //   7418: iadd
    //   7419: iconst_0
    //   7420: ior
    //   7421: ldc_w 469770249
    //   7424: iand
    //   7425: new java/lang/StringBuilder
    //   7428: dup
    //   7429: ldc_w 'öìñìì'
    //   7432: invokespecial <init> : (Ljava/lang/String;)V
    //   7435: swap
    //   7436: ldc_w 809615892
    //   7439: ldc_w 527257522
    //   7442: dup_x1
    //   7443: imul
    //   7444: iand
    //   7445: ldc_w 119606697
    //   7448: ixor
    //   7449: dup2
    //   7450: if_icmpge -> 7516
    //   7453: pop
    //   7454: dup2
    //   7455: invokevirtual charAt : (I)C
    //   7458: sipush #206
    //   7461: ixor
    //   7462: dup
    //   7463: ldc 65535
    //   7465: iand
    //   7466: iconst_0
    //   7467: ishr
    //   7468: swap
    //   7469: bipush #16
    //   7471: ishl
    //   7472: ior
    //   7473: bipush #93
    //   7475: ixor
    //   7476: dup
    //   7477: iconst_0
    //   7478: iand
    //   7479: bipush #16
    //   7481: ishr
    //   7482: swap
    //   7483: iconst_0
    //   7484: ishl
    //   7485: ior
    //   7486: bipush #30
    //   7488: isub
    //   7489: i2c
    //   7490: dup
    //   7491: dup2_x2
    //   7492: pop2
    //   7493: dup2_x2
    //   7494: dup2_x1
    //   7495: pop2
    //   7496: invokevirtual setCharAt : (IC)V
    //   7499: pop
    //   7500: ldc_w 1380712835
    //   7503: ldc_w 1201784747
    //   7506: iadd
    //   7507: ldc_w -1712469713
    //   7510: ixor
    //   7511: iadd
    //   7512: swap
    //   7513: goto -> 7435
    //   7516: pop2
    //   7517: invokevirtual toString : ()Ljava/lang/String;
    //   7520: getstatic net/minecraft/class_10789.field_60031 : Lnet/minecraft/class_10789;
    //   7523: invokevirtual pp : (Ljava/lang/String;Lnet/minecraft/class_10789;)Lixe;
    //   7526: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   7529: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   7532: iconst_0
    //   7533: invokevirtual sc : (Z)Lixe;
    //   7536: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   7539: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   7542: iconst_0
    //   7543: invokevirtual ok : (Z)Lixe;
    //   7546: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   7549: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   7552: putstatic s.vrvh : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   7555: new ixe
    //   7558: dup
    //   7559: iconst_1
    //   7560: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   7563: dup
    //   7564: iconst_0
    //   7565: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   7568: aastore
    //   7569: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   7572: ldc_w -2023052531
    //   7575: dup
    //   7576: ishl
    //   7577: iconst_0
    //   7578: ior
    //   7579: ldc_w -1600643935
    //   7582: iand
    //   7583: new java/lang/StringBuilder
    //   7586: dup
    //   7587: ldc_w '炽½炽삺ソ½傽삺悹邺ソ삽邽悺ꂽ肺䂽炽ソ삺'
    //   7590: invokespecial <init> : (Ljava/lang/String;)V
    //   7593: swap
    //   7594: ldc_w 803545727
    //   7597: ldc_w -1357580458
    //   7600: isub
    //   7601: ldc_w -2133841091
    //   7604: ixor
    //   7605: dup2
    //   7606: if_icmpge -> 7676
    //   7609: pop
    //   7610: dup2
    //   7611: invokevirtual charAt : (I)C
    //   7614: sipush #177
    //   7617: ixor
    //   7618: dup
    //   7619: ldc_w 49152
    //   7622: iand
    //   7623: bipush #14
    //   7625: ishr
    //   7626: swap
    //   7627: iconst_2
    //   7628: ishl
    //   7629: ior
    //   7630: dup
    //   7631: ldc_w 49152
    //   7634: iand
    //   7635: bipush #14
    //   7637: ishr
    //   7638: swap
    //   7639: iconst_2
    //   7640: ishl
    //   7641: ior
    //   7642: bipush #69
    //   7644: iadd
    //   7645: sipush #156
    //   7648: isub
    //   7649: i2c
    //   7650: dup
    //   7651: dup2_x2
    //   7652: pop2
    //   7653: dup2_x2
    //   7654: dup2_x1
    //   7655: pop2
    //   7656: invokevirtual setCharAt : (IC)V
    //   7659: pop
    //   7660: ldc_w 442240145
    //   7663: ldc_w -388912023
    //   7666: iand
    //   7667: ldc_w 139463680
    //   7670: ixor
    //   7671: iadd
    //   7672: swap
    //   7673: goto -> 7593
    //   7676: pop2
    //   7677: invokevirtual toString : ()Ljava/lang/String;
    //   7680: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   7683: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   7686: getstatic zn.qmk : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   7689: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   7692: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   7695: ldc_w 1259178037
    //   7698: ldc_w 933656840
    //   7701: swap
    //   7702: ior
    //   7703: iconst_0
    //   7704: ior
    //   7705: ldc_w 5244032
    //   7708: iand
    //   7709: new java/lang/StringBuilder
    //   7712: dup
    //   7713: ldc_w 'ꈀ谀縀萀蘀ꀀꈀᨀ耀鐀ꘀꀀ稀ꈀ縀阀鰀鐀蘀᠀ꠀ蘀ꀀꐀ'
    //   7716: invokespecial <init> : (Ljava/lang/String;)V
    //   7719: swap
    //   7720: ldc_w -1966127178
    //   7723: dup
    //   7724: ior
    //   7725: bipush #8
    //   7727: ior
    //   7728: ldc_w 823138328
    //   7731: iand
    //   7732: dup2
    //   7733: if_icmpge -> 7823
    //   7736: pop
    //   7737: dup2
    //   7738: invokevirtual charAt : (I)C
    //   7741: dup
    //   7742: ldc_w 57344
    //   7745: iand
    //   7746: bipush #13
    //   7748: ishr
    //   7749: swap
    //   7750: iconst_3
    //   7751: ishl
    //   7752: ior
    //   7753: dup
    //   7754: ldc_w 64512
    //   7757: iand
    //   7758: bipush #10
    //   7760: ishr
    //   7761: swap
    //   7762: bipush #6
    //   7764: ishl
    //   7765: ior
    //   7766: sipush #136
    //   7769: iadd
    //   7770: dup
    //   7771: ldc_w 32768
    //   7774: iand
    //   7775: bipush #15
    //   7777: ishr
    //   7778: swap
    //   7779: iconst_1
    //   7780: ishl
    //   7781: ior
    //   7782: dup
    //   7783: ldc_w 65528
    //   7786: iand
    //   7787: iconst_3
    //   7788: ishr
    //   7789: swap
    //   7790: bipush #13
    //   7792: ishl
    //   7793: ior
    //   7794: i2c
    //   7795: dup
    //   7796: dup2_x2
    //   7797: pop2
    //   7798: dup2_x2
    //   7799: dup2_x1
    //   7800: pop2
    //   7801: invokevirtual setCharAt : (IC)V
    //   7804: pop
    //   7805: ldc_w 1668259753
    //   7808: ldc_w -320778352
    //   7811: ior
    //   7812: iconst_0
    //   7813: ior
    //   7814: sipush #8193
    //   7817: iand
    //   7818: iadd
    //   7819: swap
    //   7820: goto -> 7719
    //   7823: pop2
    //   7824: invokevirtual toString : ()Ljava/lang/String;
    //   7827: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   7830: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   7833: ldc_w -2142350122
    //   7836: dup
    //   7837: isub
    //   7838: iconst_0
    //   7839: ior
    //   7840: ldc_w 194947815
    //   7843: iand
    //   7844: new java/lang/StringBuilder
    //   7847: dup
    //   7848: ldc_w '郄샅烆胅냅情郄僉惆Å냄情僆郄烆ヅ䃅Å냅⃉ꃅ情烆탅'
    //   7851: invokespecial <init> : (Ljava/lang/String;)V
    //   7854: swap
    //   7855: ldc_w 1134512502
    //   7858: ldc_w -831085949
    //   7861: ldc_w -1112426774
    //   7864: ishl
    //   7865: ishr
    //   7866: ldc_w 1134512494
    //   7869: ixor
    //   7870: dup2
    //   7871: if_icmpge -> 7944
    //   7874: pop
    //   7875: dup2
    //   7876: invokevirtual charAt : (I)C
    //   7879: sipush #192
    //   7882: isub
    //   7883: dup
    //   7884: ldc_w 64512
    //   7887: iand
    //   7888: bipush #10
    //   7890: ishr
    //   7891: swap
    //   7892: bipush #6
    //   7894: ishl
    //   7895: ior
    //   7896: dup
    //   7897: ldc_w 65532
    //   7900: iand
    //   7901: iconst_2
    //   7902: ishr
    //   7903: swap
    //   7904: bipush #14
    //   7906: ishl
    //   7907: ior
    //   7908: sipush #249
    //   7911: ixor
    //   7912: bipush #61
    //   7914: isub
    //   7915: i2c
    //   7916: dup
    //   7917: dup2_x2
    //   7918: pop2
    //   7919: dup2_x2
    //   7920: dup2_x1
    //   7921: pop2
    //   7922: invokevirtual setCharAt : (IC)V
    //   7925: pop
    //   7926: ldc_w 504446068
    //   7929: ldc_w -595709628
    //   7932: iadd
    //   7933: iconst_1
    //   7934: ior
    //   7935: ldc_w 22057031
    //   7938: iand
    //   7939: iadd
    //   7940: swap
    //   7941: goto -> 7854
    //   7944: pop2
    //   7945: invokevirtual toString : ()Ljava/lang/String;
    //   7948: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   7951: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   7954: ldc_w 188895132
    //   7957: ldc_w -1750104910
    //   7960: ishr
    //   7961: iconst_0
    //   7962: ior
    //   7963: ldc_w 127629320
    //   7966: iand
    //   7967: new java/lang/StringBuilder
    //   7970: dup
    //   7971: ldc_w '㽅뼏缘３㽅罄－㼑ｆ'
    //   7974: invokespecial <init> : (Ljava/lang/String;)V
    //   7977: swap
    //   7978: ldc_w 110868455
    //   7981: ldc_w -1069939026
    //   7984: ishl
    //   7985: ldc_w -302399479
    //   7988: ixor
    //   7989: dup2
    //   7990: if_icmpge -> 8050
    //   7993: pop
    //   7994: dup2
    //   7995: invokevirtual charAt : (I)C
    //   7998: bipush #35
    //   8000: iadd
    //   8001: sipush #241
    //   8004: iadd
    //   8005: bipush #24
    //   8007: ixor
    //   8008: bipush #36
    //   8010: isub
    //   8011: dup
    //   8012: ldc_w 49152
    //   8015: iand
    //   8016: bipush #14
    //   8018: ishr
    //   8019: swap
    //   8020: iconst_2
    //   8021: ishl
    //   8022: ior
    //   8023: i2c
    //   8024: dup
    //   8025: dup2_x2
    //   8026: pop2
    //   8027: dup2_x2
    //   8028: dup2_x1
    //   8029: pop2
    //   8030: invokevirtual setCharAt : (IC)V
    //   8033: pop
    //   8034: ldc_w 302631750
    //   8037: dup
    //   8038: ishl
    //   8039: iconst_1
    //   8040: ior
    //   8041: ldc_w 1837379157
    //   8044: iand
    //   8045: iadd
    //   8046: swap
    //   8047: goto -> 7977
    //   8050: pop2
    //   8051: invokevirtual toString : ()Ljava/lang/String;
    //   8054: invokevirtual inz : (Ljava/lang/String;)Lixe;
    //   8057: ldc_w -1462921287
    //   8060: ldc_w -900025367
    //   8063: isub
    //   8064: ldc_w -562895920
    //   8067: ixor
    //   8068: new java/lang/StringBuilder
    //   8071: dup
    //   8072: ldc_w '遝⡟ၟᡞ衞_ꡞꁝ衞 衞'
    //   8075: invokespecial <init> : (Ljava/lang/String;)V
    //   8078: swap
    //   8079: ldc_w -991683851
    //   8082: ldc_w 1032961482
    //   8085: ishr
    //   8086: bipush #14
    //   8088: ior
    //   8089: ldc_w 279119
    //   8092: iand
    //   8093: dup2
    //   8094: if_icmpge -> 8153
    //   8097: pop
    //   8098: dup2
    //   8099: invokevirtual charAt : (I)C
    //   8102: sipush #159
    //   8105: iadd
    //   8106: sipush #210
    //   8109: isub
    //   8110: bipush #40
    //   8112: isub
    //   8113: dup
    //   8114: ldc_w 63488
    //   8117: iand
    //   8118: bipush #11
    //   8120: ishr
    //   8121: swap
    //   8122: iconst_5
    //   8123: ishl
    //   8124: ior
    //   8125: bipush #16
    //   8127: isub
    //   8128: i2c
    //   8129: dup
    //   8130: dup2_x2
    //   8131: pop2
    //   8132: dup2_x2
    //   8133: dup2_x1
    //   8134: pop2
    //   8135: invokevirtual setCharAt : (IC)V
    //   8138: pop
    //   8139: ldc_w 158027201
    //   8142: dup
    //   8143: imul
    //   8144: ldc_w -1460425856
    //   8147: ixor
    //   8148: iadd
    //   8149: swap
    //   8150: goto -> 8078
    //   8153: pop2
    //   8154: invokevirtual toString : ()Ljava/lang/String;
    //   8157: getstatic net/minecraft/class_10789.field_60031 : Lnet/minecraft/class_10789;
    //   8160: invokevirtual pp : (Ljava/lang/String;Lnet/minecraft/class_10789;)Lixe;
    //   8163: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   8166: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   8169: iconst_0
    //   8170: invokevirtual sc : (Z)Lixe;
    //   8173: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   8176: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   8179: iconst_0
    //   8180: invokevirtual ok : (Z)Lixe;
    //   8183: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   8186: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   8189: putstatic s.ngk : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   8192: new ixe
    //   8195: dup
    //   8196: iconst_1
    //   8197: anewarray com/mojang/blaze3d/pipeline/RenderPipeline$Snippet
    //   8200: dup
    //   8201: iconst_0
    //   8202: getstatic s.dq : Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;
    //   8205: aastore
    //   8206: invokespecial <init> : ([Lcom/mojang/blaze3d/pipeline/RenderPipeline$Snippet;)V
    //   8209: ldc_w 420401299
    //   8212: ldc_w -2082451073
    //   8215: iadd
    //   8216: iconst_0
    //   8217: ior
    //   8218: ldc_w 571509857
    //   8221: iand
    //   8222: new java/lang/StringBuilder
    //   8225: dup
    //   8226: ldc_w 'μΠμΐάΠδΐʸ΄άϐτʸϐμ'
    //   8229: invokespecial <init> : (Ljava/lang/String;)V
    //   8232: swap
    //   8233: ldc_w -564240027
    //   8236: dup
    //   8237: isub
    //   8238: bipush #16
    //   8240: ixor
    //   8241: dup2
    //   8242: if_icmpge -> 8331
    //   8245: pop
    //   8246: dup2
    //   8247: invokevirtual charAt : (I)C
    //   8250: dup
    //   8251: ldc 65408
    //   8253: iand
    //   8254: bipush #7
    //   8256: ishr
    //   8257: swap
    //   8258: bipush #9
    //   8260: ishl
    //   8261: ior
    //   8262: dup
    //   8263: ldc_w 65472
    //   8266: iand
    //   8267: bipush #6
    //   8269: ishr
    //   8270: swap
    //   8271: bipush #10
    //   8273: ishl
    //   8274: ior
    //   8275: dup
    //   8276: ldc_w 65532
    //   8279: iand
    //   8280: iconst_2
    //   8281: ishr
    //   8282: swap
    //   8283: bipush #14
    //   8285: ishl
    //   8286: ior
    //   8287: dup
    //   8288: ldc_w 65528
    //   8291: iand
    //   8292: iconst_3
    //   8293: ishr
    //   8294: swap
    //   8295: bipush #13
    //   8297: ishl
    //   8298: ior
    //   8299: bipush #127
    //   8301: isub
    //   8302: i2c
    //   8303: dup
    //   8304: dup2_x2
    //   8305: pop2
    //   8306: dup2_x2
    //   8307: dup2_x1
    //   8308: pop2
    //   8309: invokevirtual setCharAt : (IC)V
    //   8312: pop
    //   8313: ldc_w 1703633325
    //   8316: ldc_w -977687627
    //   8319: isub
    //   8320: iconst_1
    //   8321: ior
    //   8322: ldc_w 1612843523
    //   8325: iand
    //   8326: iadd
    //   8327: swap
    //   8328: goto -> 8232
    //   8331: pop2
    //   8332: invokevirtual toString : ()Ljava/lang/String;
    //   8335: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   8338: invokevirtual gam : (Lnet/minecraft/class_2960;)Lixe;
    //   8341: getstatic zn.qmk : Lcom/mojang/blaze3d/vertex/VertexFormat;
    //   8344: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27379 : Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
    //   8347: invokevirtual oli : (Lcom/mojang/blaze3d/vertex/VertexFormat;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lixe;
    //   8350: ldc_w 345008802
    //   8353: ldc_w -1590317802
    //   8356: dup_x1
    //   8357: ishl
    //   8358: isub
    //   8359: iconst_0
    //   8360: ior
    //   8361: ldc_w 88736481
    //   8364: iand
    //   8365: new java/lang/StringBuilder
    //   8368: dup
    //   8369: ldc_w '聚_聓Q聑Z聚耼[聓聚聚Y_Z聜聙聐_<X聑ZY'
    //   8372: invokespecial <init> : (Ljava/lang/String;)V
    //   8375: swap
    //   8376: ldc_w -1023024510
    //   8379: ldc_w 115765467
    //   8382: ishr
    //   8383: bipush #-32
    //   8385: ixor
    //   8386: dup2
    //   8387: if_icmpge -> 8453
    //   8390: pop
    //   8391: dup2
    //   8392: invokevirtual charAt : (I)C
    //   8395: iconst_5
    //   8396: ixor
    //   8397: bipush #36
    //   8399: isub
    //   8400: iconst_2
    //   8401: ixor
    //   8402: dup
    //   8403: ldc_w 65532
    //   8406: iand
    //   8407: iconst_2
    //   8408: ishr
    //   8409: swap
    //   8410: bipush #14
    //   8412: ishl
    //   8413: ior
    //   8414: dup
    //   8415: ldc_w 57344
    //   8418: iand
    //   8419: bipush #13
    //   8421: ishr
    //   8422: swap
    //   8423: iconst_3
    //   8424: ishl
    //   8425: ior
    //   8426: i2c
    //   8427: dup
    //   8428: dup2_x2
    //   8429: pop2
    //   8430: dup2_x2
    //   8431: dup2_x1
    //   8432: pop2
    //   8433: invokevirtual setCharAt : (IC)V
    //   8436: pop
    //   8437: ldc_w -176522848
    //   8440: ldc_w 1427083405
    //   8443: ishl
    //   8444: ldc_w 1328807937
    //   8447: ixor
    //   8448: iadd
    //   8449: swap
    //   8450: goto -> 8375
    //   8453: pop2
    //   8454: invokevirtual toString : ()Ljava/lang/String;
    //   8457: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   8460: invokevirtual thj : (Lnet/minecraft/class_2960;)Lixe;
    //   8463: ldc_w -206577074
    //   8466: dup
    //   8467: ldc_w 1521201258
    //   8470: ior
    //   8471: ishr
    //   8472: sipush #-12609
    //   8475: ixor
    //   8476: new java/lang/StringBuilder
    //   8479: dup
    //   8480: ldc_w '胝è胤æ胦Ý胝胋Ü胤胝胝ÞèÝ胫胞胧èËçÝ胤胧'
    //   8483: invokespecial <init> : (Ljava/lang/String;)V
    //   8486: swap
    //   8487: ldc_w 84052052
    //   8490: ldc_w -731484850
    //   8493: imul
    //   8494: bipush #16
    //   8496: ior
    //   8497: ldc_w 26357850
    //   8500: iand
    //   8501: dup2
    //   8502: if_icmpge -> 8574
    //   8505: pop
    //   8506: dup2
    //   8507: invokevirtual charAt : (I)C
    //   8510: dup
    //   8511: ldc_w 65532
    //   8514: iand
    //   8515: iconst_2
    //   8516: ishr
    //   8517: swap
    //   8518: bipush #14
    //   8520: ishl
    //   8521: ior
    //   8522: dup
    //   8523: ldc_w 57344
    //   8526: iand
    //   8527: bipush #13
    //   8529: ishr
    //   8530: swap
    //   8531: iconst_3
    //   8532: ishl
    //   8533: ior
    //   8534: sipush #205
    //   8537: isub
    //   8538: sipush #139
    //   8541: isub
    //   8542: bipush #16
    //   8544: ixor
    //   8545: i2c
    //   8546: dup
    //   8547: dup2_x2
    //   8548: pop2
    //   8549: dup2_x2
    //   8550: dup2_x1
    //   8551: pop2
    //   8552: invokevirtual setCharAt : (IC)V
    //   8555: pop
    //   8556: ldc_w -2126424625
    //   8559: ldc_w -1794820298
    //   8562: ior
    //   8563: iconst_0
    //   8564: ior
    //   8565: ldc_w 168953857
    //   8568: iand
    //   8569: iadd
    //   8570: swap
    //   8571: goto -> 8486
    //   8574: pop2
    //   8575: invokevirtual toString : ()Ljava/lang/String;
    //   8578: invokestatic ou : (Ljava/lang/String;)Lnet/minecraft/class_2960;
    //   8581: invokevirtual ptz : (Lnet/minecraft/class_2960;)Lixe;
    //   8584: ldc_w 1504397682
    //   8587: ldc_w -2108056388
    //   8590: iand
    //   8591: ldc_w 591920
    //   8594: ixor
    //   8595: new java/lang/StringBuilder
    //   8598: dup
    //   8599: ldc_w '୏ꭍבֿ୎㭏פֿ୏?୎'
    //   8602: invokespecial <init> : (Ljava/lang/String;)V
    //   8605: swap
    //   8606: ldc_w 377984296
    //   8609: ldc_w 685098035
    //   8612: ior
    //   8613: iconst_1
    //   8614: ior
    //   8615: ldc_w 18883213
    //   8618: iand
    //   8619: dup2
    //   8620: if_icmpge -> 8693
    //   8623: pop
    //   8624: dup2
    //   8625: invokevirtual charAt : (I)C
    //   8628: sipush #197
    //   8631: iadd
    //   8632: dup
    //   8633: ldc_w 64512
    //   8636: iand
    //   8637: bipush #10
    //   8639: ishr
    //   8640: swap
    //   8641: bipush #6
    //   8643: ishl
    //   8644: ior
    //   8645: bipush #101
    //   8647: iadd
    //   8648: dup
    //   8649: ldc_w 65532
    //   8652: iand
    //   8653: iconst_2
    //   8654: ishr
    //   8655: swap
    //   8656: bipush #14
    //   8658: ishl
    //   8659: ior
    //   8660: sipush #229
    //   8663: isub
    //   8664: i2c
    //   8665: dup
    //   8666: dup2_x2
    //   8667: pop2
    //   8668: dup2_x2
    //   8669: dup2_x1
    //   8670: pop2
    //   8671: invokevirtual setCharAt : (IC)V
    //   8674: pop
    //   8675: ldc_w 1951869780
    //   8678: ldc_w 662679842
    //   8681: ishr
    //   8682: iconst_1
    //   8683: ior
    //   8684: ldc_w -492298199
    //   8687: iand
    //   8688: iadd
    //   8689: swap
    //   8690: goto -> 8605
    //   8693: pop2
    //   8694: invokevirtual toString : ()Ljava/lang/String;
    //   8697: invokevirtual inz : (Ljava/lang/String;)Lixe;
    //   8700: getstatic com/mojang/blaze3d/platform/DepthTestFunction.NO_DEPTH_TEST : Lcom/mojang/blaze3d/platform/DepthTestFunction;
    //   8703: invokevirtual miv : (Lcom/mojang/blaze3d/platform/DepthTestFunction;)Lixe;
    //   8706: iconst_0
    //   8707: invokevirtual sc : (Z)Lixe;
    //   8710: getstatic com/mojang/blaze3d/pipeline/BlendFunction.TRANSLUCENT : Lcom/mojang/blaze3d/pipeline/BlendFunction;
    //   8713: invokevirtual ybeh : (Lcom/mojang/blaze3d/pipeline/BlendFunction;)Lixe;
    //   8716: iconst_0
    //   8717: invokevirtual ok : (Z)Lixe;
    //   8720: invokevirtual wtq : ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   8723: invokestatic hd : (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   8726: putstatic s.mze : Lcom/mojang/blaze3d/pipeline/RenderPipeline;
    //   8729: return
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\s.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */