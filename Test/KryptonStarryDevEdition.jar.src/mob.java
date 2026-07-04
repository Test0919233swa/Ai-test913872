import com.google.gson.Gson;
import dev.krypton.native.Loader;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.net.http.HttpClient;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1707;
import net.minecraft.class_1792;
import net.minecraft.class_1799;

public class mob extends usf {
  public mo sio;
  
  public em lfv;
  
  public em rlh;
  
  public kq feh;
  
  public gr vv;
  
  public to jb;
  
  public kq jtw;
  
  public dc nqs;
  
  public dc yz;
  
  public dc cwu;
  
  public gr lfc;
  
  public gr xal;
  
  public kq nv;
  
  public kq tq;
  
  public HttpClient qu;
  
  public Gson osk;
  
  public Map daz;
  
  public int hb;
  
  public boolean tul;
  
  public long tj;
  
  public boolean kgi;
  
  public boolean rhg;
  
  public boolean zu;
  
  public boolean gr;
  
  public boolean cde;
  
  public int gc;
  
  public int sfa;
  
  public String msu;
  
  public boolean lkd;
  
  public class_1792 chy;
  
  public double qz;
  
  public String zxs;
  
  public int sn;
  
  public Map nzf;
  
  public static final MethodHandle[] mom = new MethodHandle[(0x748B9DB2 | 0x612F68E3) ^ 0x75AFFE24];
  
  public mob() {
    // Byte code:
    //   0: goto -> 1539
    //   3: swap
    //   4: ldc 32091922
    //   6: ldc 239624581
    //   8: iand
    //   9: ldc 4727052
    //   11: ixor
    //   12: dup2
    //   13: if_icmpge -> 3509
    //   16: pop
    //   17: dup2
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   23: bipush #81
    //   25: ixor
    //   26: sipush #234
    //   29: isub
    //   30: bipush #79
    //   32: iadd
    //   33: bipush #112
    //   35: ixor
    //   36: dup
    //   37: ldc 57344
    //   39: iand
    //   40: bipush #13
    //   42: ishr
    //   43: swap
    //   44: iconst_3
    //   45: ishl
    //   46: ior
    //   47: i2c
    //   48: dup
    //   49: dup2_x2
    //   50: pop2
    //   51: dup2_x2
    //   52: dup2_x1
    //   53: pop2
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   59: pop
    //   60: ldc -931736758
    //   62: dup
    //   63: dup
    //   64: iadd
    //   65: ior
    //   66: ldc -654313505
    //   68: ixor
    //   69: iadd
    //   70: swap
    //   71: goto -> 3
    //   74: swap
    //   75: ldc 229614259
    //   77: ldc 1473117283
    //   79: ishl
    //   80: bipush #22
    //   82: ior
    //   83: ldc -1870517738
    //   85: iand
    //   86: dup2
    //   87: if_icmpge -> 2700
    //   90: pop
    //   91: dup2
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   97: sipush #241
    //   100: ixor
    //   101: dup
    //   102: ldc 65528
    //   104: iand
    //   105: iconst_3
    //   106: ishr
    //   107: swap
    //   108: bipush #13
    //   110: ishl
    //   111: ior
    //   112: sipush #175
    //   115: ixor
    //   116: sipush #232
    //   119: iadd
    //   120: bipush #10
    //   122: iadd
    //   123: i2c
    //   124: dup
    //   125: dup2_x2
    //   126: pop2
    //   127: dup2_x2
    //   128: dup2_x1
    //   129: pop2
    //   130: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   135: pop
    //   136: ldc -990368344
    //   138: ldc 506804523
    //   140: ldc 466070504
    //   142: ixor
    //   143: imul
    //   144: ldc 65312505
    //   146: ixor
    //   147: iadd
    //   148: swap
    //   149: goto -> 74
    //   152: pop2
    //   153: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   158: dconst_0
    //   159: ldc2_w 100.0
    //   162: ldc2_w 2.0
    //   165: dconst_1
    //   166: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   171: checkcast dc
    //   174: putfield nqs : Ldc;
    //   177: aload_0
    //   178: ldc 516108183
    //   180: ldc 1051157151
    //   182: isub
    //   183: ldc -535048968
    //   185: ixor
    //   186: ldc '0聉聋1聁E耿聋'
    //   188: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   193: checkcast java/lang/StringBuilder
    //   196: goto -> 1866
    //   199: swap
    //   200: ldc 1640800523
    //   202: dup
    //   203: ldc -431889742
    //   205: ishl
    //   206: iand
    //   207: ldc 786434
    //   209: ixor
    //   210: dup2
    //   211: if_icmpge -> 2740
    //   214: pop
    //   215: dup2
    //   216: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   221: sipush #142
    //   224: ixor
    //   225: sipush #226
    //   228: iadd
    //   229: bipush #12
    //   231: isub
    //   232: sipush #249
    //   235: ixor
    //   236: dup
    //   237: ldc 65528
    //   239: iand
    //   240: iconst_3
    //   241: ishr
    //   242: swap
    //   243: bipush #13
    //   245: ishl
    //   246: ior
    //   247: i2c
    //   248: dup
    //   249: dup2_x2
    //   250: pop2
    //   251: dup2_x2
    //   252: dup2_x1
    //   253: pop2
    //   254: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   259: pop
    //   260: ldc 1284489491
    //   262: ldc -1364646085
    //   264: iand
    //   265: ldc 210305298
    //   267: ixor
    //   268: iadd
    //   269: swap
    //   270: goto -> 199
    //   273: ldc -1949867303
    //   275: ldc -1042837973
    //   277: iadd
    //   278: ldc -108538774
    //   280: ixor
    //   281: istore_1
    //   282: goto -> 2647
    //   285: pop2
    //   286: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   291: <illegal opcode> JNT : ()Lq;
    //   296: ldc q
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   303: checkcast to
    //   306: ldc 1947073663
    //   308: ldc -129940149
    //   310: ixor
    //   311: iconst_0
    //   312: ior
    //   313: ldc 570442250
    //   315: iand
    //   316: ldc '嚣嚭횳嚷嚭횲회嚱嚶회횯嚭嚶횶嚯횵회횭嚷횶회嚭횴嚱회횮嚴嚯嚶횳횶회횵嚯嚵嚷嚱횵嚯회嚭嚷嚮횶嚱嚴횳회嚰嚷嚱회嚴횴嚯횳嚯횮회嚭횲횲회횶횰嚯회횶嚱嚳嚯'
    //   318: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   323: checkcast java/lang/StringBuilder
    //   326: goto -> 1671
    //   329: pop2
    //   330: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   335: ldc 393140300
    //   337: ldc 378784990
    //   339: isub
    //   340: iconst_0
    //   341: ior
    //   342: ldc -251636736
    //   344: iand
    //   345: ldc 'Ʌ'
    //   347: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   352: checkcast java/lang/StringBuilder
    //   355: goto -> 199
    //   358: pop2
    //   359: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   364: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   369: putfield vv : Lgr;
    //   372: aload_0
    //   373: ldc -1806828821
    //   375: ldc -1515032949
    //   377: iadd
    //   378: iconst_0
    //   379: ior
    //   380: ldc -1062796671
    //   382: iand
    //   383: ldc 'ᐨᔸᕠᕨ'
    //   385: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   390: checkcast java/lang/StringBuilder
    //   393: goto -> 3084
    //   396: pop2
    //   397: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   402: dconst_0
    //   403: ldc2_w 100.0
    //   406: ldc2_w 2.0
    //   409: dconst_1
    //   410: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   415: checkcast dc
    //   418: putfield yz : Ldc;
    //   421: aload_0
    //   422: ldc 1606706026
    //   424: ldc 1423935424
    //   426: imul
    //   427: iconst_0
    //   428: ior
    //   429: ldc 707922023
    //   431: iand
    //   432: ldc '溂瘂犂市眂肂脂蜂肂螂舂市眂纂蠂肂'
    //   434: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   439: checkcast java/lang/StringBuilder
    //   442: goto -> 1769
    //   445: ldc 5497726
    //   447: ldc 1799689088
    //   449: ior
    //   450: ldc -2063594687
    //   452: ior
    //   453: ldc -2021707963
    //   455: iand
    //   456: istore_1
    //   457: goto -> 950
    //   460: pop2
    //   461: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   466: iconst_m1
    //   467: <illegal opcode> JNT : ()Lyb;
    //   472: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ILyb;)V
    //   475: aload_0
    //   476: ldc 1816517295
    //   478: ldc 1259601888
    //   480: ishr
    //   481: iconst_0
    //   482: ior
    //   483: ldc -2111307776
    //   485: iand
    //   486: ldc_w '慄셉ⅉňⅉ셉Şⅅ腈ꅆꅉ'
    //   489: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   494: checkcast java/lang/StringBuilder
    //   497: goto -> 3
    //   500: swap
    //   501: ldc_w 191931354
    //   504: dup
    //   505: ishr
    //   506: bipush #14
    //   508: ixor
    //   509: dup2
    //   510: if_icmpge -> 3591
    //   513: pop
    //   514: dup2
    //   515: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   520: bipush #38
    //   522: isub
    //   523: dup
    //   524: ldc 57344
    //   526: iand
    //   527: bipush #13
    //   529: ishr
    //   530: swap
    //   531: iconst_3
    //   532: ishl
    //   533: ior
    //   534: dup
    //   535: ldc_w 61440
    //   538: iand
    //   539: bipush #12
    //   541: ishr
    //   542: swap
    //   543: iconst_4
    //   544: ishl
    //   545: ior
    //   546: dup
    //   547: ldc_w 65472
    //   550: iand
    //   551: bipush #6
    //   553: ishr
    //   554: swap
    //   555: bipush #10
    //   557: ishl
    //   558: ior
    //   559: iconst_5
    //   560: ixor
    //   561: i2c
    //   562: dup
    //   563: dup2_x2
    //   564: pop2
    //   565: dup2_x2
    //   566: dup2_x1
    //   567: pop2
    //   568: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   573: pop
    //   574: ldc_w -138529731
    //   577: ldc_w -668993426
    //   580: dup2
    //   581: iadd
    //   582: isub
    //   583: ishl
    //   584: iconst_1
    //   585: ior
    //   586: ldc_w 1108100615
    //   589: iand
    //   590: iadd
    //   591: swap
    //   592: goto -> 500
    //   595: pop2
    //   596: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   601: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lem;
    //   606: putfield rlh : Lem;
    //   609: aload_0
    //   610: ldc_w 1956619360
    //   613: ldc_w 677701807
    //   616: iushr
    //   617: ldc_w 59711
    //   620: ixor
    //   621: ldc_w '7ő"'
    //   624: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   629: checkcast java/lang/StringBuilder
    //   632: goto -> 3437
    //   635: swap
    //   636: ldc_w -1430305027
    //   639: ldc_w -1485114289
    //   642: iand
    //   643: ldc_w -1573239741
    //   646: ixor
    //   647: dup2
    //   648: if_icmpge -> 3776
    //   651: pop
    //   652: dup2
    //   653: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   658: sipush #211
    //   661: ixor
    //   662: iconst_5
    //   663: ixor
    //   664: bipush #43
    //   666: iadd
    //   667: dup
    //   668: iconst_0
    //   669: iand
    //   670: bipush #16
    //   672: ishr
    //   673: swap
    //   674: iconst_0
    //   675: ishl
    //   676: ior
    //   677: sipush #167
    //   680: ixor
    //   681: i2c
    //   682: dup
    //   683: dup2_x2
    //   684: pop2
    //   685: dup2_x2
    //   686: dup2_x1
    //   687: pop2
    //   688: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   693: pop
    //   694: ldc_w -1190896371
    //   697: ldc_w 1635116079
    //   700: imul
    //   701: ldc_w 1318955362
    //   704: ixor
    //   705: iadd
    //   706: swap
    //   707: goto -> 635
    //   710: pop2
    //   711: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   716: ldc_w ''
    //   719: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   724: checkcast kq
    //   727: ldc_w -195317965
    //   730: ldc_w -1573286980
    //   733: ishr
    //   734: iconst_m1
    //   735: ixor
    //   736: ldc_w ''
    //   739: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   744: checkcast java/lang/StringBuilder
    //   747: goto -> 1526
    //   750: swap
    //   751: ldc_w -2133015318
    //   754: ldc_w 1503821299
    //   757: iadd
    //   758: bipush #32
    //   760: ior
    //   761: ldc_w 553694247
    //   764: iand
    //   765: dup2
    //   766: if_icmpge -> 445
    //   769: pop
    //   770: dup2
    //   771: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   776: bipush #70
    //   778: iadd
    //   779: sipush #146
    //   782: iadd
    //   783: bipush #33
    //   785: ixor
    //   786: sipush #167
    //   789: ixor
    //   790: sipush #157
    //   793: ixor
    //   794: i2c
    //   795: dup
    //   796: dup2_x2
    //   797: pop2
    //   798: dup2_x2
    //   799: dup2_x1
    //   800: pop2
    //   801: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   806: pop
    //   807: ldc_w -1202531520
    //   810: ldc_w -769206167
    //   813: iand
    //   814: iconst_1
    //   815: ior
    //   816: ldc_w 796207037
    //   819: iand
    //   820: iadd
    //   821: swap
    //   822: goto -> 2354
    //   825: pop2
    //   826: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   831: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   836: checkcast em
    //   839: ldc_w 397886908
    //   842: ldc_w 1409878218
    //   845: isub
    //   846: ldc_w -1011991310
    //   849: ixor
    //   850: ldc_w 'ዲᖂᓒᐢᒲᖂᗢᑲᓲᖂᗢᗒႢᗢᖒႢᒲᔂᖒᐲᓢႢဢᓲᆂᐒᆂႢᓒᗲᗂᗒᓲᗒဲ'
    //   853: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   858: checkcast java/lang/StringBuilder
    //   861: goto -> 3357
    //   864: swap
    //   865: ldc_w 176355733
    //   868: ldc_w -1968483418
    //   871: iand
    //   872: ldc_w 176312739
    //   875: ixor
    //   876: dup2
    //   877: if_icmpge -> 1633
    //   880: pop
    //   881: dup2
    //   882: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   887: sipush #130
    //   890: isub
    //   891: dup
    //   892: ldc 65528
    //   894: iand
    //   895: iconst_3
    //   896: ishr
    //   897: swap
    //   898: bipush #13
    //   900: ishl
    //   901: ior
    //   902: dup
    //   903: ldc_w 32768
    //   906: iand
    //   907: bipush #15
    //   909: ishr
    //   910: swap
    //   911: iconst_1
    //   912: ishl
    //   913: ior
    //   914: bipush #47
    //   916: ixor
    //   917: sipush #209
    //   920: isub
    //   921: i2c
    //   922: dup
    //   923: dup2_x2
    //   924: pop2
    //   925: dup2_x2
    //   926: dup2_x1
    //   927: pop2
    //   928: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   933: pop
    //   934: ldc_w 1127741505
    //   937: ldc_w -851163573
    //   940: imul
    //   941: ldc_w -41189110
    //   944: ixor
    //   945: iadd
    //   946: swap
    //   947: goto -> 273
    //   950: iload_1
    //   951: ldc_w 1347539777
    //   954: ixor
    //   955: ldc_w 468689486
    //   958: ixor
    //   959: ldc_w 791732013
    //   962: isub
    //   963: ldc_w 1846599663
    //   966: ixor
    //   967: ldc_w 1533596866
    //   970: isub
    //   971: ldc_w 110225053
    //   974: ixor
    //   975: lookupswitch default -> 2989, -1632749907 -> 2989, -1074529243 -> 1042
    //   1000: pop2
    //   1001: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1006: iconst_0
    //   1007: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   1012: checkcast gr
    //   1015: ldc_w -1894505365
    //   1018: ldc_w -258130571
    //   1021: ishr
    //   1022: iconst_0
    //   1023: ior
    //   1024: sipush #128
    //   1027: iand
    //   1028: ldc_w 'V职聆聄聒F职聅/]聏P聄E耱/F聎P聑/N聄E/F职聍聏聐聐职PM/P聏E/E聏/聄聅职/c聢聛c/V聢聕聡'
    //   1031: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1036: checkcast java/lang/StringBuilder
    //   1039: goto -> 3225
    //   1042: pop2
    //   1043: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1048: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lkq;
    //   1053: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   1058: putfield tq : Lkq;
    //   1061: aload_0
    //   1062: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1067: checkcast java/util/HashMap
    //   1070: putfield daz : Ljava/util/Map;
    //   1073: aload_0
    //   1074: lconst_0
    //   1075: putfield tj : J
    //   1078: aload_0
    //   1079: iconst_0
    //   1080: putfield kgi : Z
    //   1083: aload_0
    //   1084: iconst_0
    //   1085: putfield rhg : Z
    //   1088: aload_0
    //   1089: iconst_0
    //   1090: putfield zu : Z
    //   1093: aload_0
    //   1094: iconst_0
    //   1095: putfield gr : Z
    //   1098: aload_0
    //   1099: iconst_0
    //   1100: putfield cde : Z
    //   1103: aload_0
    //   1104: iconst_0
    //   1105: putfield gc : I
    //   1108: aload_0
    //   1109: iconst_m1
    //   1110: putfield sfa : I
    //   1113: aload_0
    //   1114: ldc_w ''
    //   1117: putfield msu : Ljava/lang/String;
    //   1120: aload_0
    //   1121: iconst_0
    //   1122: putfield lkd : Z
    //   1125: aload_0
    //   1126: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   1131: putfield chy : Lnet/minecraft/class_1792;
    //   1134: aload_0
    //   1135: ldc2_w -1.0
    //   1138: putfield qz : D
    //   1141: aload_0
    //   1142: ldc_w ''
    //   1145: putfield zxs : Ljava/lang/String;
    //   1148: aload_0
    //   1149: iconst_0
    //   1150: putfield sn : I
    //   1153: aload_0
    //   1154: <illegal opcode> JNT : ()Ljava/util/Map;
    //   1159: putfield nzf : Ljava/util/Map;
    //   1162: aload_0
    //   1163: <illegal opcode> JNT : ()Ljava/net/http/HttpClient$Builder;
    //   1168: ldc2_w 5
    //   1171: <illegal opcode> JNT : (J)Ljava/time/Duration;
    //   1176: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/net/http/HttpClient$Builder;
    //   1181: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/net/http/HttpClient;
    //   1186: putfield qu : Ljava/net/http/HttpClient;
    //   1189: aload_0
    //   1190: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1195: checkcast com/google/gson/Gson
    //   1198: putfield osk : Lcom/google/gson/Gson;
    //   1201: aload_0
    //   1202: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   1207: aload_0
    //   1208: <illegal opcode> get : (Lmob;)Ljava/util/function/Supplier;
    //   1213: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   1218: pop
    //   1219: aload_0
    //   1220: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1225: aload_0
    //   1226: <illegal opcode> get : (Lmob;)Ljava/util/function/Supplier;
    //   1231: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   1236: pop
    //   1237: aload_0
    //   1238: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1243: aload_0
    //   1244: <illegal opcode> get : (Lmob;)Ljava/util/function/Supplier;
    //   1249: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   1254: pop
    //   1255: aload_0
    //   1256: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1261: aload_0
    //   1262: <illegal opcode> get : (Lmob;)Ljava/util/function/Supplier;
    //   1267: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   1272: pop
    //   1273: aload_0
    //   1274: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   1279: aload_0
    //   1280: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1285: dup
    //   1286: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1291: pop
    //   1292: <illegal opcode> get : (Lgr;)Ljava/util/function/Supplier;
    //   1297: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lqee;
    //   1302: pop
    //   1303: aload_0
    //   1304: bipush #14
    //   1306: anewarray qee
    //   1309: dup
    //   1310: iconst_0
    //   1311: aload_0
    //   1312: <illegal opcode> JNT : (Ljava/lang/Object;)Lmo;
    //   1317: aastore
    //   1318: dup
    //   1319: iconst_1
    //   1320: aload_0
    //   1321: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   1326: aastore
    //   1327: dup
    //   1328: iconst_2
    //   1329: aload_0
    //   1330: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   1335: aastore
    //   1336: dup
    //   1337: iconst_3
    //   1338: aload_0
    //   1339: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   1344: aastore
    //   1345: dup
    //   1346: iconst_4
    //   1347: aload_0
    //   1348: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1353: aastore
    //   1354: dup
    //   1355: iconst_5
    //   1356: aload_0
    //   1357: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   1362: aastore
    //   1363: dup
    //   1364: bipush #6
    //   1366: aload_0
    //   1367: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   1372: aastore
    //   1373: dup
    //   1374: bipush #7
    //   1376: aload_0
    //   1377: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1382: aastore
    //   1383: dup
    //   1384: bipush #8
    //   1386: aload_0
    //   1387: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1392: aastore
    //   1393: dup
    //   1394: bipush #9
    //   1396: aload_0
    //   1397: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1402: aastore
    //   1403: dup
    //   1404: bipush #10
    //   1406: aload_0
    //   1407: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1412: aastore
    //   1413: dup
    //   1414: bipush #11
    //   1416: aload_0
    //   1417: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1422: aastore
    //   1423: dup
    //   1424: bipush #12
    //   1426: aload_0
    //   1427: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   1432: aastore
    //   1433: dup
    //   1434: bipush #13
    //   1436: aload_0
    //   1437: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   1442: aastore
    //   1443: <illegal opcode> JNT : (Ljava/lang/Object;[Lqee;)V
    //   1448: return
    //   1449: swap
    //   1450: ldc_w 86692517
    //   1453: ldc_w -2037063446
    //   1456: ixor
    //   1457: bipush #12
    //   1459: ior
    //   1460: ldc_w 1480592413
    //   1463: iand
    //   1464: dup2
    //   1465: if_icmpge -> 152
    //   1468: pop
    //   1469: dup2
    //   1470: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1475: sipush #152
    //   1478: isub
    //   1479: bipush #44
    //   1481: isub
    //   1482: sipush #192
    //   1485: isub
    //   1486: bipush #32
    //   1488: ixor
    //   1489: dup
    //   1490: ldc_w 65520
    //   1493: iand
    //   1494: iconst_4
    //   1495: ishr
    //   1496: swap
    //   1497: bipush #12
    //   1499: ishl
    //   1500: ior
    //   1501: i2c
    //   1502: dup
    //   1503: dup2_x2
    //   1504: pop2
    //   1505: dup2_x2
    //   1506: dup2_x1
    //   1507: pop2
    //   1508: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1513: pop
    //   1514: ldc_w 1315662049
    //   1517: dup
    //   1518: isub
    //   1519: iconst_1
    //   1520: ixor
    //   1521: iadd
    //   1522: swap
    //   1523: goto -> 1449
    //   1526: ldc_w -690124079
    //   1529: dup
    //   1530: ishr
    //   1531: ldc_w -557865873
    //   1534: ixor
    //   1535: istore_1
    //   1536: goto -> 3034
    //   1539: ldc_w 2091253275
    //   1542: istore_1
    //   1543: goto -> 3562
    //   1546: pop2
    //   1547: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1552: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   1557: checkcast kq
    //   1560: putfield nv : Lkq;
    //   1563: aload_0
    //   1564: ldc_w 2018276963
    //   1567: dup
    //   1568: dup
    //   1569: ishr
    //   1570: iadd
    //   1571: ldc_w -2024405713
    //   1574: ixor
    //   1575: ldc_w 'RHGzz~'
    //   1578: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1583: checkcast java/lang/StringBuilder
    //   1586: goto -> 2447
    //   1589: pop2
    //   1590: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1595: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lto;
    //   1600: putfield jb : Lto;
    //   1603: aload_0
    //   1604: ldc_w -922081540
    //   1607: dup
    //   1608: ldc_w 1543008628
    //   1611: iadd
    //   1612: ishr
    //   1613: iconst_0
    //   1614: ior
    //   1615: sipush #709
    //   1618: iand
    //   1619: ldc_w '怼怨怹怮怠'
    //   1622: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1627: checkcast java/lang/StringBuilder
    //   1630: goto -> 3808
    //   1633: ldc_w -1626035499
    //   1636: ldc_w -1186104468
    //   1639: imul
    //   1640: ldc_w 2528278
    //   1643: ior
    //   1644: ldc_w -1937843138
    //   1647: iand
    //   1648: istore_1
    //   1649: goto -> 3725
    //   1652: ldc_w 1130132741
    //   1655: ldc_w 1432736683
    //   1658: iadd
    //   1659: ldc_w 208507667
    //   1662: ior
    //   1663: ldc_w 1291843351
    //   1666: iand
    //   1667: istore_1
    //   1668: goto -> 3725
    //   1671: swap
    //   1672: ldc_w 1380657782
    //   1675: ldc_w -802215463
    //   1678: iadd
    //   1679: bipush #68
    //   1681: ior
    //   1682: ldc_w 1300334663
    //   1685: iand
    //   1686: dup2
    //   1687: if_icmpge -> 1589
    //   1690: pop
    //   1691: dup2
    //   1692: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1697: dup
    //   1698: ldc_w 64512
    //   1701: iand
    //   1702: bipush #10
    //   1704: ishr
    //   1705: swap
    //   1706: bipush #6
    //   1708: ishl
    //   1709: ior
    //   1710: dup
    //   1711: ldc_w 61440
    //   1714: iand
    //   1715: bipush #12
    //   1717: ishr
    //   1718: swap
    //   1719: iconst_4
    //   1720: ishl
    //   1721: ior
    //   1722: sipush #166
    //   1725: iadd
    //   1726: dup
    //   1727: ldc_w 65024
    //   1730: iand
    //   1731: bipush #9
    //   1733: ishr
    //   1734: swap
    //   1735: bipush #7
    //   1737: ishl
    //   1738: ior
    //   1739: bipush #6
    //   1741: iadd
    //   1742: i2c
    //   1743: dup
    //   1744: dup2_x2
    //   1745: pop2
    //   1746: dup2_x2
    //   1747: dup2_x1
    //   1748: pop2
    //   1749: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1754: pop
    //   1755: ldc_w 1628899324
    //   1758: ldc_w -1749738593
    //   1761: iushr
    //   1762: iconst_1
    //   1763: ixor
    //   1764: iadd
    //   1765: swap
    //   1766: goto -> 1671
    //   1769: swap
    //   1770: ldc_w 1773690070
    //   1773: ldc_w -1153960807
    //   1776: imul
    //   1777: bipush #16
    //   1779: ior
    //   1780: ldc_w -805141488
    //   1783: iand
    //   1784: dup2
    //   1785: if_icmpge -> 2789
    //   1788: pop
    //   1789: dup2
    //   1790: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1795: dup
    //   1796: ldc_w 61440
    //   1799: iand
    //   1800: bipush #12
    //   1802: ishr
    //   1803: swap
    //   1804: iconst_4
    //   1805: ishl
    //   1806: ior
    //   1807: dup
    //   1808: ldc_w 49152
    //   1811: iand
    //   1812: bipush #14
    //   1814: ishr
    //   1815: swap
    //   1816: iconst_2
    //   1817: ishl
    //   1818: ior
    //   1819: bipush #127
    //   1821: isub
    //   1822: dup
    //   1823: ldc 57344
    //   1825: iand
    //   1826: bipush #13
    //   1828: ishr
    //   1829: swap
    //   1830: iconst_3
    //   1831: ishl
    //   1832: ior
    //   1833: sipush #164
    //   1836: isub
    //   1837: i2c
    //   1838: dup
    //   1839: dup2_x2
    //   1840: pop2
    //   1841: dup2_x2
    //   1842: dup2_x1
    //   1843: pop2
    //   1844: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1849: pop
    //   1850: ldc_w -1659024296
    //   1853: ldc_w 1028246104
    //   1856: ixor
    //   1857: ldc_w -1605073407
    //   1860: ixor
    //   1861: iadd
    //   1862: swap
    //   1863: goto -> 1769
    //   1866: swap
    //   1867: ldc_w -2042086918
    //   1870: ldc_w 1874514996
    //   1873: ishl
    //   1874: bipush #9
    //   1876: ior
    //   1877: ldc_w 541124523
    //   1880: iand
    //   1881: dup2
    //   1882: if_icmpge -> 396
    //   1885: pop
    //   1886: dup2
    //   1887: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1892: dup
    //   1893: ldc_w 49152
    //   1896: iand
    //   1897: bipush #14
    //   1899: ishr
    //   1900: swap
    //   1901: iconst_2
    //   1902: ishl
    //   1903: ior
    //   1904: sipush #201
    //   1907: iadd
    //   1908: bipush #58
    //   1910: isub
    //   1911: sipush #203
    //   1914: isub
    //   1915: dup
    //   1916: ldc_w 65534
    //   1919: iand
    //   1920: iconst_1
    //   1921: ishr
    //   1922: swap
    //   1923: bipush #15
    //   1925: ishl
    //   1926: ior
    //   1927: i2c
    //   1928: dup
    //   1929: dup2_x2
    //   1930: pop2
    //   1931: dup2_x2
    //   1932: dup2_x1
    //   1933: pop2
    //   1934: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1939: pop
    //   1940: ldc_w -1947607880
    //   1943: dup
    //   1944: dup
    //   1945: ishr
    //   1946: iushr
    //   1947: ldc_w 1146170
    //   1950: ixor
    //   1951: iadd
    //   1952: swap
    //   1953: goto -> 1866
    //   1956: ldc_w -1932787424
    //   1959: ldc_w 808304634
    //   1962: ior
    //   1963: ldc_w 1091861709
    //   1966: ior
    //   1967: ldc_w -474644787
    //   1970: iand
    //   1971: istore_1
    //   1972: goto -> 950
    //   1975: swap
    //   1976: ldc_w 1176801929
    //   1979: ldc_w -392708511
    //   1982: iand
    //   1983: bipush #12
    //   1985: ior
    //   1986: ldc_w -1516166130
    //   1989: iand
    //   1990: dup2
    //   1991: if_icmpge -> 3182
    //   1994: pop
    //   1995: dup2
    //   1996: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2001: bipush #123
    //   2003: isub
    //   2004: dup
    //   2005: ldc_w 49152
    //   2008: iand
    //   2009: bipush #14
    //   2011: ishr
    //   2012: swap
    //   2013: iconst_2
    //   2014: ishl
    //   2015: ior
    //   2016: dup
    //   2017: ldc_w 65504
    //   2020: iand
    //   2021: iconst_5
    //   2022: ishr
    //   2023: swap
    //   2024: bipush #11
    //   2026: ishl
    //   2027: ior
    //   2028: dup
    //   2029: ldc 57344
    //   2031: iand
    //   2032: bipush #13
    //   2034: ishr
    //   2035: swap
    //   2036: iconst_3
    //   2037: ishl
    //   2038: ior
    //   2039: sipush #133
    //   2042: iadd
    //   2043: i2c
    //   2044: dup
    //   2045: dup2_x2
    //   2046: pop2
    //   2047: dup2_x2
    //   2048: dup2_x1
    //   2049: pop2
    //   2050: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2055: pop
    //   2056: ldc_w 2046352955
    //   2059: dup
    //   2060: isub
    //   2061: iconst_1
    //   2062: ixor
    //   2063: iadd
    //   2064: swap
    //   2065: goto -> 1975
    //   2068: swap
    //   2069: ldc_w -95710789
    //   2072: dup
    //   2073: imul
    //   2074: ldc_w -226009456
    //   2077: ixor
    //   2078: dup2
    //   2079: if_icmpge -> 825
    //   2082: pop
    //   2083: dup2
    //   2084: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2089: sipush #190
    //   2092: ixor
    //   2093: bipush #90
    //   2095: iadd
    //   2096: bipush #83
    //   2098: ixor
    //   2099: sipush #249
    //   2102: iadd
    //   2103: dup
    //   2104: ldc_w 64512
    //   2107: iand
    //   2108: bipush #10
    //   2110: ishr
    //   2111: swap
    //   2112: bipush #6
    //   2114: ishl
    //   2115: ior
    //   2116: i2c
    //   2117: dup
    //   2118: dup2_x2
    //   2119: pop2
    //   2120: dup2_x2
    //   2121: dup2_x1
    //   2122: pop2
    //   2123: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2128: pop
    //   2129: ldc_w 699858518
    //   2132: ldc_w -908507810
    //   2135: ishl
    //   2136: ldc_w -2147483647
    //   2139: ixor
    //   2140: iadd
    //   2141: swap
    //   2142: goto -> 2068
    //   2145: pop2
    //   2146: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2151: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lgr;
    //   2156: putfield lfc : Lgr;
    //   2159: aload_0
    //   2160: ldc_w -1331697640
    //   2163: dup
    //   2164: ior
    //   2165: iconst_0
    //   2166: ior
    //   2167: ldc_w 205525894
    //   2170: iand
    //   2171: ldc_w 'ῠᙠᦀᤠ᷀ᡠᦠᡠᢀᢀ'
    //   2174: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2179: checkcast java/lang/StringBuilder
    //   2182: goto -> 2271
    //   2185: swap
    //   2186: ldc_w -905248507
    //   2189: ldc_w -657899081
    //   2192: iadd
    //   2193: ldc_w -1563147636
    //   2196: ixor
    //   2197: dup2
    //   2198: if_icmpge -> 1956
    //   2201: pop
    //   2202: dup2
    //   2203: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2208: bipush #20
    //   2210: isub
    //   2211: dup
    //   2212: ldc 57344
    //   2214: iand
    //   2215: bipush #13
    //   2217: ishr
    //   2218: swap
    //   2219: iconst_3
    //   2220: ishl
    //   2221: ior
    //   2222: sipush #140
    //   2225: ixor
    //   2226: sipush #179
    //   2229: ixor
    //   2230: dup
    //   2231: ldc_w 65520
    //   2234: iand
    //   2235: iconst_4
    //   2236: ishr
    //   2237: swap
    //   2238: bipush #12
    //   2240: ishl
    //   2241: ior
    //   2242: i2c
    //   2243: dup
    //   2244: dup2_x2
    //   2245: pop2
    //   2246: dup2_x2
    //   2247: dup2_x1
    //   2248: pop2
    //   2249: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2254: pop
    //   2255: ldc_w -1175743452
    //   2258: dup
    //   2259: iand
    //   2260: iconst_1
    //   2261: ior
    //   2262: ldc_w 100935755
    //   2265: iand
    //   2266: iadd
    //   2267: swap
    //   2268: goto -> 1526
    //   2271: swap
    //   2272: ldc_w 332289765
    //   2275: ldc_w -612671955
    //   2278: iadd
    //   2279: ldc_w -280382183
    //   2282: ixor
    //   2283: dup2
    //   2284: if_icmpge -> 2840
    //   2287: pop
    //   2288: dup2
    //   2289: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2294: dup
    //   2295: ldc_w 65504
    //   2298: iand
    //   2299: iconst_5
    //   2300: ishr
    //   2301: swap
    //   2302: bipush #11
    //   2304: ishl
    //   2305: ior
    //   2306: sipush #243
    //   2309: ixor
    //   2310: sipush #175
    //   2313: iadd
    //   2314: bipush #122
    //   2316: isub
    //   2317: dup
    //   2318: iconst_0
    //   2319: iand
    //   2320: bipush #16
    //   2322: ishr
    //   2323: swap
    //   2324: iconst_0
    //   2325: ishl
    //   2326: ior
    //   2327: i2c
    //   2328: dup
    //   2329: dup2_x2
    //   2330: pop2
    //   2331: dup2_x2
    //   2332: dup2_x1
    //   2333: pop2
    //   2334: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2339: pop
    //   2340: ldc_w 961975217
    //   2343: dup
    //   2344: imul
    //   2345: ldc_w 1646313568
    //   2348: ixor
    //   2349: iadd
    //   2350: swap
    //   2351: goto -> 2271
    //   2354: ldc_w -116311518
    //   2357: ldc_w -405045810
    //   2360: ishr
    //   2361: ldc_w 1335255814
    //   2364: ixor
    //   2365: istore_1
    //   2366: goto -> 3034
    //   2369: swap
    //   2370: ldc_w -28462573
    //   2373: ldc_w 443576638
    //   2376: ishr
    //   2377: bipush #32
    //   2379: ior
    //   2380: bipush #55
    //   2382: iand
    //   2383: dup2
    //   2384: if_icmpge -> 1652
    //   2387: pop
    //   2388: dup2
    //   2389: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2394: bipush #67
    //   2396: iadd
    //   2397: dup
    //   2398: ldc_w 32768
    //   2401: iand
    //   2402: bipush #15
    //   2404: ishr
    //   2405: swap
    //   2406: iconst_1
    //   2407: ishl
    //   2408: ior
    //   2409: bipush #42
    //   2411: iadd
    //   2412: sipush #247
    //   2415: isub
    //   2416: bipush #55
    //   2418: ixor
    //   2419: i2c
    //   2420: dup
    //   2421: dup2_x2
    //   2422: pop2
    //   2423: dup2_x2
    //   2424: dup2_x1
    //   2425: pop2
    //   2426: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2431: pop
    //   2432: ldc_w -360735759
    //   2435: dup
    //   2436: swap
    //   2437: ishl
    //   2438: ldc_w 937558017
    //   2441: ixor
    //   2442: iadd
    //   2443: swap
    //   2444: goto -> 3225
    //   2447: swap
    //   2448: ldc_w 381498496
    //   2451: ldc_w 846235240
    //   2454: iushr
    //   2455: ldc_w 1490227
    //   2458: ixor
    //   2459: dup2
    //   2460: if_icmpge -> 710
    //   2463: pop
    //   2464: dup2
    //   2465: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2470: dup
    //   2471: ldc_w 65535
    //   2474: iand
    //   2475: iconst_0
    //   2476: ishr
    //   2477: swap
    //   2478: bipush #16
    //   2480: ishl
    //   2481: ior
    //   2482: bipush #6
    //   2484: isub
    //   2485: dup
    //   2486: iconst_0
    //   2487: iand
    //   2488: bipush #16
    //   2490: ishr
    //   2491: swap
    //   2492: iconst_0
    //   2493: ishl
    //   2494: ior
    //   2495: bipush #93
    //   2497: ixor
    //   2498: bipush #70
    //   2500: iadd
    //   2501: i2c
    //   2502: dup
    //   2503: dup2_x2
    //   2504: pop2
    //   2505: dup2_x2
    //   2506: dup2_x1
    //   2507: pop2
    //   2508: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2513: pop
    //   2514: ldc_w 1005444516
    //   2517: ldc_w 1052131544
    //   2520: ldc_w 726621224
    //   2523: iadd
    //   2524: iand
    //   2525: iconst_1
    //   2526: ior
    //   2527: ldc_w -1810882555
    //   2530: iand
    //   2531: iadd
    //   2532: swap
    //   2533: goto -> 2447
    //   2536: pop2
    //   2537: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2542: ldc_w ''
    //   2545: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   2550: checkcast kq
    //   2553: ldc_w 83060242
    //   2556: dup
    //   2557: isub
    //   2558: iconst_0
    //   2559: ixor
    //   2560: ldc_w 'ｪﾜﾖ｣ﾠﾢﾝ｣ﾤﾦﾗ｣ﾚﾗ｣ﾡﾊ｣ﾗﾊﾓﾚﾝﾤ｣｜ﾢﾓﾚ｣ﾚﾝ｣ﾠﾛﾢﾗ'
    //   2563: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2568: checkcast java/lang/StringBuilder
    //   2571: goto -> 2354
    //   2574: swap
    //   2575: ldc_w -1664360838
    //   2578: ldc_w -1108713375
    //   2581: ldc_w -566373161
    //   2584: ishr
    //   2585: ior
    //   2586: sipush #-164
    //   2589: ixor
    //   2590: dup2
    //   2591: if_icmpge -> 460
    //   2594: pop
    //   2595: dup2
    //   2596: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2601: bipush #25
    //   2603: isub
    //   2604: bipush #113
    //   2606: isub
    //   2607: bipush #56
    //   2609: ixor
    //   2610: sipush #238
    //   2613: isub
    //   2614: sipush #220
    //   2617: iadd
    //   2618: i2c
    //   2619: dup
    //   2620: dup2_x2
    //   2621: pop2
    //   2622: dup2_x2
    //   2623: dup2_x1
    //   2624: pop2
    //   2625: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2630: pop
    //   2631: ldc_w -267810614
    //   2634: ldc_w -1914406349
    //   2637: isub
    //   2638: ldc_w 1646595734
    //   2641: ixor
    //   2642: iadd
    //   2643: swap
    //   2644: goto -> 2574
    //   2647: iload_1
    //   2648: ldc_w 1838149013
    //   2651: iadd
    //   2652: ldc_w 1168731887
    //   2655: ixor
    //   2656: ldc_w 2050267754
    //   2659: ixor
    //   2660: ldc_w 45050089
    //   2663: iadd
    //   2664: ldc_w 1857991104
    //   2667: isub
    //   2668: ldc_w 1053780086
    //   2671: isub
    //   2672: lookupswitch default -> 2369, -2059498986 -> 2369, 1935029817 -> 864
    //   2700: pop2
    //   2701: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2706: iconst_1
    //   2707: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   2712: checkcast gr
    //   2715: ldc_w 1117019447
    //   2718: ldc_w -1199104671
    //   2721: iand
    //   2722: ldc_w 8658209
    //   2725: ixor
    //   2726: ldc_w 'ҮӚؾ؞ϺӮӚӶتϺӂؾتӖӢӖӮӶتӖؾӂخϺӢؾزϺնҺՖϺӶӮتӖؾӂخ'
    //   2729: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2734: checkcast java/lang/StringBuilder
    //   2737: goto -> 273
    //   2740: pop2
    //   2741: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2746: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   2751: checkcast kq
    //   2754: putfield feh : Lkq;
    //   2757: aload_0
    //   2758: ldc_w 647001911
    //   2761: ldc_w 1993956208
    //   2764: ldc_w -1482106028
    //   2767: iadd
    //   2768: imul
    //   2769: iconst_0
    //   2770: ior
    //   2771: ldc_w 68226499
    //   2774: iand
    //   2775: ldc_w 'ÛÿóíõªÌÿă'
    //   2778: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2783: checkcast java/lang/StringBuilder
    //   2786: goto -> 3242
    //   2789: pop2
    //   2790: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2795: ldc2_w 10.0
    //   2798: ldc2_w 5000.0
    //   2801: ldc2_w 250.0
    //   2804: ldc2_w 10.0
    //   2807: <illegal opcode> JNT : (Ljava/lang/Object;DDDD)Ljava/lang/Object;
    //   2812: checkcast dc
    //   2815: ldc_w -1219278572
    //   2818: dup
    //   2819: ixor
    //   2820: iconst_0
    //   2821: ior
    //   2822: ldc_w 44842488
    //   2825: iand
    //   2826: ldc_w '঻൛๛һ൛౻฻ఛൻһ฻൛һປปఛ໻ྛһ฻රఛһ࢛઻ছһֻඛൻһഛඛ഻഻ඛ໛ఛ೛൛ൻ఻໛֛'
    //   2829: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2834: checkcast java/lang/StringBuilder
    //   2837: goto -> 3625
    //   2840: pop2
    //   2841: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2846: iconst_0
    //   2847: <illegal opcode> JNT : (Ljava/lang/Object;Z)Ljava/lang/Object;
    //   2852: checkcast gr
    //   2855: putfield xal : Lgr;
    //   2858: aload_0
    //   2859: ldc_w -1277797620
    //   2862: ldc_w 1406976292
    //   2865: iadd
    //   2866: ldc_w 129178672
    //   2869: ixor
    //   2870: ldc_w '聑VaV聚聚耸聐聡\YV'
    //   2873: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2878: checkcast java/lang/StringBuilder
    //   2881: goto -> 500
    //   2884: swap
    //   2885: ldc_w -368670782
    //   2888: ldc_w -1943573961
    //   2891: iand
    //   2892: iconst_0
    //   2893: ior
    //   2894: ldc_w 1111037066
    //   2897: iand
    //   2898: dup2
    //   2899: if_icmpge -> 1546
    //   2902: pop
    //   2903: dup2
    //   2904: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2909: dup
    //   2910: ldc_w 65472
    //   2913: iand
    //   2914: bipush #6
    //   2916: ishr
    //   2917: swap
    //   2918: bipush #10
    //   2920: ishl
    //   2921: ior
    //   2922: dup
    //   2923: ldc 57344
    //   2925: iand
    //   2926: bipush #13
    //   2928: ishr
    //   2929: swap
    //   2930: iconst_3
    //   2931: ishl
    //   2932: ior
    //   2933: dup
    //   2934: ldc 65528
    //   2936: iand
    //   2937: iconst_3
    //   2938: ishr
    //   2939: swap
    //   2940: bipush #13
    //   2942: ishl
    //   2943: ior
    //   2944: dup
    //   2945: ldc_w 65472
    //   2948: iand
    //   2949: bipush #6
    //   2951: ishr
    //   2952: swap
    //   2953: bipush #10
    //   2955: ishl
    //   2956: ior
    //   2957: sipush #151
    //   2960: iadd
    //   2961: i2c
    //   2962: dup
    //   2963: dup2_x2
    //   2964: pop2
    //   2965: dup2_x2
    //   2966: dup2_x1
    //   2967: pop2
    //   2968: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2973: pop
    //   2974: ldc_w -2058769101
    //   2977: ldc_w -1188087078
    //   2980: iushr
    //   2981: bipush #32
    //   2983: ixor
    //   2984: iadd
    //   2985: swap
    //   2986: goto -> 2884
    //   2989: pop2
    //   2990: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2995: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lkq;
    //   3000: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   3005: putfield jtw : Lkq;
    //   3008: aload_0
    //   3009: ldc_w 850138399
    //   3012: ldc_w -2040944217
    //   3015: ixor
    //   3016: ldc_w -1258963784
    //   3019: ixor
    //   3020: ldc_w 'ڄߴ߄ࢄߴ࢔ࠤΤפߴࡤ޴ऴ'
    //   3023: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3028: checkcast java/lang/StringBuilder
    //   3031: goto -> 1449
    //   3034: iload_1
    //   3035: ldc_w 1911303023
    //   3038: isub
    //   3039: ldc_w 1690776399
    //   3042: ixor
    //   3043: ldc_w 2068878730
    //   3046: iadd
    //   3047: ldc_w 1697256863
    //   3050: iadd
    //   3051: ldc_w 573964864
    //   3054: ixor
    //   3055: ldc_w 2143865470
    //   3058: isub
    //   3059: lookupswitch default -> 750, -1724233977 -> 750, 242414536 -> 2185
    //   3084: swap
    //   3085: ldc_w -2050511551
    //   3088: ldc_w 54551353
    //   3091: ixor
    //   3092: iconst_4
    //   3093: ior
    //   3094: ldc_w 1617953158
    //   3097: iand
    //   3098: dup2
    //   3099: if_icmpge -> 285
    //   3102: pop
    //   3103: dup2
    //   3104: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3109: dup
    //   3110: ldc_w 65504
    //   3113: iand
    //   3114: iconst_5
    //   3115: ishr
    //   3116: swap
    //   3117: bipush #11
    //   3119: ishl
    //   3120: ior
    //   3121: sipush #181
    //   3124: ixor
    //   3125: dup
    //   3126: ldc_w 65504
    //   3129: iand
    //   3130: iconst_5
    //   3131: ishr
    //   3132: swap
    //   3133: bipush #11
    //   3135: ishl
    //   3136: ior
    //   3137: dup
    //   3138: ldc_w 65024
    //   3141: iand
    //   3142: bipush #9
    //   3144: ishr
    //   3145: swap
    //   3146: bipush #7
    //   3148: ishl
    //   3149: ior
    //   3150: bipush #28
    //   3152: ixor
    //   3153: i2c
    //   3154: dup
    //   3155: dup2_x2
    //   3156: pop2
    //   3157: dup2_x2
    //   3158: dup2_x1
    //   3159: pop2
    //   3160: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3165: pop
    //   3166: ldc_w 922362045
    //   3169: ldc_w -1857570376
    //   3172: isub
    //   3173: ldc_w -1515034876
    //   3176: ixor
    //   3177: iadd
    //   3178: swap
    //   3179: goto -> 3084
    //   3182: pop2
    //   3183: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3188: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3193: checkcast em
    //   3196: putfield lfv : Lem;
    //   3199: aload_0
    //   3200: ldc_w -239507093
    //   3203: ldc_w 2124400954
    //   3206: isub
    //   3207: ldc_w 1931059249
    //   3210: ixor
    //   3211: ldc_w '޿꾿莿访ꮿ꾿ꎿ쮿쾿'
    //   3214: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3219: checkcast java/lang/StringBuilder
    //   3222: goto -> 2068
    //   3225: ldc_w -1773998347
    //   3228: dup
    //   3229: imul
    //   3230: ldc_w -1582259695
    //   3233: ior
    //   3234: ldc_w -1477317931
    //   3237: iand
    //   3238: istore_1
    //   3239: goto -> 2647
    //   3242: swap
    //   3243: ldc_w -1698197221
    //   3246: ldc_w 1395772410
    //   3249: iadd
    //   3250: bipush #8
    //   3252: ior
    //   3253: ldc_w 33825481
    //   3256: iand
    //   3257: dup2
    //   3258: if_icmpge -> 1000
    //   3261: pop
    //   3262: dup2
    //   3263: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3268: bipush #8
    //   3270: iadd
    //   3271: sipush #235
    //   3274: isub
    //   3275: bipush #72
    //   3277: isub
    //   3278: bipush #57
    //   3280: iadd
    //   3281: bipush #104
    //   3283: iadd
    //   3284: i2c
    //   3285: dup
    //   3286: dup2_x2
    //   3287: pop2
    //   3288: dup2_x2
    //   3289: dup2_x1
    //   3290: pop2
    //   3291: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3296: pop
    //   3297: ldc_w 682527439
    //   3300: ldc_w 2121920798
    //   3303: iand
    //   3304: iconst_1
    //   3305: ior
    //   3306: ldc_w 4213185
    //   3309: iand
    //   3310: iadd
    //   3311: swap
    //   3312: goto -> 3242
    //   3315: pop2
    //   3316: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3321: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ldc;
    //   3326: putfield cwu : Ldc;
    //   3329: aload_0
    //   3330: ldc_w 1002456046
    //   3333: dup
    //   3334: dup_x1
    //   3335: ishr
    //   3336: ishl
    //   3337: iconst_0
    //   3338: ior
    //   3339: ldc_w -2008995840
    //   3342: iand
    //   3343: ldc_w 'ﺆ︾﹦簾ﳾ￶ｾＶﳾｮ﹦咽︶︮︶︆ﻶ咽︶﹦﹮閭'
    //   3346: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3351: checkcast java/lang/StringBuilder
    //   3354: goto -> 74
    //   3357: swap
    //   3358: ldc_w 1536585353
    //   3361: dup
    //   3362: iushr
    //   3363: ldc_w 3001108
    //   3366: ixor
    //   3367: dup2
    //   3368: if_icmpge -> 595
    //   3371: pop
    //   3372: dup2
    //   3373: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3378: sipush #130
    //   3381: isub
    //   3382: sipush #133
    //   3385: iadd
    //   3386: sipush #133
    //   3389: ixor
    //   3390: dup
    //   3391: ldc_w 65520
    //   3394: iand
    //   3395: iconst_4
    //   3396: ishr
    //   3397: swap
    //   3398: bipush #12
    //   3400: ishl
    //   3401: ior
    //   3402: sipush #226
    //   3405: isub
    //   3406: i2c
    //   3407: dup
    //   3408: dup2_x2
    //   3409: pop2
    //   3410: dup2_x2
    //   3411: dup2_x1
    //   3412: pop2
    //   3413: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3418: pop
    //   3419: ldc_w 300244355
    //   3422: ldc_w -1158187348
    //   3425: iadd
    //   3426: iconst_0
    //   3427: ior
    //   3428: ldc_w 302189393
    //   3431: iand
    //   3432: iadd
    //   3433: swap
    //   3434: goto -> 3357
    //   3437: swap
    //   3438: ldc_w 1662338054
    //   3441: ldc_w 227793882
    //   3444: ixor
    //   3445: iconst_5
    //   3446: ior
    //   3447: ldc_w 2687015
    //   3450: iand
    //   3451: dup2
    //   3452: if_icmpge -> 329
    //   3455: pop
    //   3456: dup2
    //   3457: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3462: bipush #72
    //   3464: iadd
    //   3465: bipush #67
    //   3467: ixor
    //   3468: sipush #129
    //   3471: ixor
    //   3472: bipush #94
    //   3474: ixor
    //   3475: sipush #147
    //   3478: isub
    //   3479: i2c
    //   3480: dup
    //   3481: dup2_x2
    //   3482: pop2
    //   3483: dup2_x2
    //   3484: dup2_x1
    //   3485: pop2
    //   3486: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3491: pop
    //   3492: ldc_w 1459962283
    //   3495: dup
    //   3496: swap
    //   3497: iadd
    //   3498: iconst_1
    //   3499: ior
    //   3500: ldc_w 1358958753
    //   3503: iand
    //   3504: iadd
    //   3505: swap
    //   3506: goto -> 3437
    //   3509: pop2
    //   3510: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3515: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   3520: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   3525: checkcast mo
    //   3528: putfield sio : Lmo;
    //   3531: aload_0
    //   3532: ldc_w -1445236475
    //   3535: ldc_w -1491706297
    //   3538: dup2
    //   3539: iushr
    //   3540: iushr
    //   3541: ishl
    //   3542: iconst_0
    //   3543: ior
    //   3544: ldc_w 203526969
    //   3547: iand
    //   3548: ldc_w ';dY^Wdjc[dji'
    //   3551: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3556: checkcast java/lang/StringBuilder
    //   3559: goto -> 1975
    //   3562: aload_0
    //   3563: ldc_w -1469170809
    //   3566: dup
    //   3567: dup2
    //   3568: ishl
    //   3569: ior
    //   3570: ior
    //   3571: iconst_0
    //   3572: ior
    //   3573: sipush #1048
    //   3576: iand
    //   3577: ldc_w 'mqO~uKHHuzA|'
    //   3580: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3585: checkcast java/lang/StringBuilder
    //   3588: goto -> 635
    //   3591: pop2
    //   3592: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3597: ldc_w -1809116997
    //   3600: ldc_w 1162745768
    //   3603: swap
    //   3604: ishr
    //   3605: iconst_0
    //   3606: ior
    //   3607: ldc_w -708259644
    //   3610: iand
    //   3611: ldc_w '꿹俽'
    //   3614: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3619: checkcast java/lang/StringBuilder
    //   3622: goto -> 2884
    //   3625: swap
    //   3626: ldc_w -647698720
    //   3629: dup
    //   3630: iadd
    //   3631: ldc_w -1295397396
    //   3634: ixor
    //   3635: dup2
    //   3636: if_icmpge -> 3315
    //   3639: pop
    //   3640: dup2
    //   3641: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3646: sipush #187
    //   3649: ixor
    //   3650: dup
    //   3651: ldc_w 32768
    //   3654: iand
    //   3655: bipush #15
    //   3657: ishr
    //   3658: swap
    //   3659: iconst_1
    //   3660: ishl
    //   3661: ior
    //   3662: dup
    //   3663: ldc 57344
    //   3665: iand
    //   3666: bipush #13
    //   3668: ishr
    //   3669: swap
    //   3670: iconst_3
    //   3671: ishl
    //   3672: ior
    //   3673: dup
    //   3674: iconst_0
    //   3675: iand
    //   3676: bipush #16
    //   3678: ishr
    //   3679: swap
    //   3680: iconst_0
    //   3681: ishl
    //   3682: ior
    //   3683: dup
    //   3684: ldc_w 65024
    //   3687: iand
    //   3688: bipush #9
    //   3690: ishr
    //   3691: swap
    //   3692: bipush #7
    //   3694: ishl
    //   3695: ior
    //   3696: i2c
    //   3697: dup
    //   3698: dup2_x2
    //   3699: pop2
    //   3700: dup2_x2
    //   3701: dup2_x1
    //   3702: pop2
    //   3703: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3708: pop
    //   3709: ldc_w 2120222206
    //   3712: ldc_w 809172348
    //   3715: ishl
    //   3716: ldc_w -536870911
    //   3719: ixor
    //   3720: iadd
    //   3721: swap
    //   3722: goto -> 3625
    //   3725: iload_1
    //   3726: ldc_w 839698971
    //   3729: ixor
    //   3730: ldc_w 1139792250
    //   3733: iadd
    //   3734: ldc_w 2035541141
    //   3737: isub
    //   3738: ldc_w 1344312813
    //   3741: ixor
    //   3742: ldc_w 760972273
    //   3745: ixor
    //   3746: ldc_w 1453878569
    //   3749: iadd
    //   3750: lookupswitch default -> 358, -894662374 -> 358, -820147681 -> 2145
    //   3776: pop2
    //   3777: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   3782: ldc_w 240880952
    //   3785: ldc_w 1736174814
    //   3788: swap
    //   3789: iadd
    //   3790: ldc_w 1977055766
    //   3793: ixor
    //   3794: ldc_w 'çłÍńÙŇÍňÙÑŇŃłÕŉ×ňÍŃłÌŃŉŇÙÊŃņ×ÌÙÕń'
    //   3797: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   3802: checkcast java/lang/StringBuilder
    //   3805: goto -> 2574
    //   3808: swap
    //   3809: ldc_w -1220604675
    //   3812: dup
    //   3813: ldc_w -40388960
    //   3816: imul
    //   3817: isub
    //   3818: ldc_w -1436544806
    //   3821: ixor
    //   3822: dup2
    //   3823: if_icmpge -> 2536
    //   3826: pop
    //   3827: dup2
    //   3828: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   3833: dup
    //   3834: ldc 57344
    //   3836: iand
    //   3837: bipush #13
    //   3839: ishr
    //   3840: swap
    //   3841: iconst_3
    //   3842: ishl
    //   3843: ior
    //   3844: sipush #231
    //   3847: ixor
    //   3848: dup
    //   3849: ldc_w 65504
    //   3852: iand
    //   3853: iconst_5
    //   3854: ishr
    //   3855: swap
    //   3856: bipush #11
    //   3858: ishl
    //   3859: ior
    //   3860: dup
    //   3861: ldc_w 65520
    //   3864: iand
    //   3865: iconst_4
    //   3866: ishr
    //   3867: swap
    //   3868: bipush #12
    //   3870: ishl
    //   3871: ior
    //   3872: dup
    //   3873: ldc_w 65024
    //   3876: iand
    //   3877: bipush #9
    //   3879: ishr
    //   3880: swap
    //   3881: bipush #7
    //   3883: ishl
    //   3884: ior
    //   3885: i2c
    //   3886: dup
    //   3887: dup2_x2
    //   3888: pop2
    //   3889: dup2_x2
    //   3890: dup2_x1
    //   3891: pop2
    //   3892: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   3897: pop
    //   3898: ldc_w 263632335
    //   3901: ldc_w 633386044
    //   3904: imul
    //   3905: iconst_1
    //   3906: ior
    //   3907: ldc_w 302023787
    //   3910: iand
    //   3911: iadd
    //   3912: swap
    //   3913: goto -> 3808
  }
  
  public static double uqp(String paramString) {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   9: dreturn
    //   10: goto -> 3
  }
  
  public native void mg();
  
  public void q() {
    // Byte code:
    //   0: goto -> 10
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   9: return
    //   10: goto -> 3
  }
  
  @bd
  public void gd(mk parammk) {
    // Byte code:
    //   0: goto -> 1303
    //   3: aload_0
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Lmo;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   14: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   19: checkcast net/minecraft/class_1799
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2561;
    //   27: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   32: astore_3
    //   33: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   38: checkcast java/lang/StringBuilder
    //   41: astore #4
    //   43: aload_0
    //   44: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   59: astore #5
    //   61: goto -> 1216
    //   64: ldc_w 979674135
    //   67: ldc_w -1909736554
    //   70: ishl
    //   71: ldc_w -1068134130
    //   74: ior
    //   75: ldc_w -833236097
    //   78: iand
    //   79: istore #10
    //   81: goto -> 886
    //   84: aload_0
    //   85: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   90: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   95: aload_0
    //   96: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   101: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   106: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   116: bipush #15
    //   118: iconst_1
    //   119: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   124: aload_0
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   130: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   135: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   140: aload_0
    //   141: iconst_1
    //   142: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   147: aload_0
    //   148: bipush #20
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   155: return
    //   156: aload_0
    //   157: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   162: <illegal opcode> JNT : ()Lq;
    //   167: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   172: ifeq -> 1351
    //   175: aload_0
    //   176: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   181: return
    //   182: ldc_w -1170561148
    //   185: ldc_w 1686337607
    //   188: ldc_w -937391227
    //   191: iand
    //   192: iushr
    //   193: ldc_w -1343085776
    //   196: ixor
    //   197: istore #10
    //   199: goto -> 886
    //   202: aload_0
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   208: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_634;
    //   213: aload_0
    //   214: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   219: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   224: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   229: aload_0
    //   230: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   235: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   240: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   245: iconst_0
    //   246: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   251: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   256: i2d
    //   257: dmul
    //   258: dstore #7
    //   260: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   265: checkcast java/lang/StringBuilder
    //   268: ldc_w 2027212631
    //   271: dup
    //   272: iushr
    //   273: iconst_0
    //   274: ior
    //   275: ldc_w -1898438134
    //   278: iand
    //   279: ldc_w '↤ƥƬ憢ꆤ膥膥Ƭ'
    //   282: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   287: checkcast java/lang/StringBuilder
    //   290: goto -> 728
    //   293: ldc_w 903347554
    //   296: ldc_w 641942365
    //   299: isub
    //   300: ldc_w 671818346
    //   303: ior
    //   304: ldc_w -1167083798
    //   307: iand
    //   308: istore #10
    //   310: goto -> 333
    //   313: ldc_w -170236417
    //   316: ldc_w 2057280197
    //   319: iand
    //   320: ldc_w -1671305306
    //   323: ior
    //   324: ldc_w -1619658818
    //   327: iand
    //   328: istore #10
    //   330: goto -> 333
    //   333: iload #10
    //   335: ldc_w 1025967102
    //   338: iadd
    //   339: ldc_w 1264752532
    //   342: isub
    //   343: ldc_w 1643191034
    //   346: iadd
    //   347: ldc_w 741132402
    //   350: isub
    //   351: ldc_w 982814829
    //   354: isub
    //   355: ldc_w 2116050907
    //   358: ixor
    //   359: lookupswitch default -> 560, -1441153714 -> 1805, -1316800085 -> 1088, -1188327649 -> 1540, -1022865883 -> 960, -344113422 -> 1762, -146388496 -> 1464, 852094188 -> 1192, 870740633 -> 560, 1674186715 -> 1007, 1744930909 -> 156, 1763950388 -> 493, 1802279691 -> 1604, 1883169050 -> 1387
    //   472: ldc_w 51222976
    //   475: ldc_w 1303152037
    //   478: swap
    //   479: iadd
    //   480: ldc_w 1050829831
    //   483: ior
    //   484: ldc_w 1055882863
    //   487: iand
    //   488: istore #10
    //   490: goto -> 577
    //   493: aload_0
    //   494: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   499: ifeq -> 940
    //   502: aload_0
    //   503: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   508: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   513: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   518: iconst_0
    //   519: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   524: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   529: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   534: ifeq -> 1311
    //   537: aload_0
    //   538: iconst_0
    //   539: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   544: aload_0
    //   545: iconst_0
    //   546: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   551: aload_0
    //   552: bipush #40
    //   554: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   559: return
    //   560: aload_0
    //   561: dup
    //   562: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   567: iconst_1
    //   568: isub
    //   569: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   574: goto -> 815
    //   577: iload #10
    //   579: ldc_w 1611517080
    //   582: iadd
    //   583: ldc_w 969634405
    //   586: ixor
    //   587: ldc_w 1430659693
    //   590: isub
    //   591: ldc_w 1011926600
    //   594: isub
    //   595: ldc_w 1413757368
    //   598: iadd
    //   599: ldc_w 763137337
    //   602: isub
    //   603: lookupswitch default -> 1721, -77656963 -> 1741, 1017379940 -> 84, 1432285786 -> 1721
    //   636: ldc_w -182840307
    //   639: ldc_w -1668205452
    //   642: isub
    //   643: ldc_w 125655851
    //   646: ixor
    //   647: istore #10
    //   649: goto -> 333
    //   652: ldc_w -862797574
    //   655: ldc_w -197096044
    //   658: ior
    //   659: ldc_w 545354297
    //   662: ior
    //   663: ldc_w 1660812989
    //   666: iand
    //   667: istore #10
    //   669: goto -> 333
    //   672: ldc_w 1787231112
    //   675: ldc_w -455997634
    //   678: iadd
    //   679: ldc_w -416272286
    //   682: ixor
    //   683: istore #10
    //   685: goto -> 333
    //   688: ldc_w -2026355510
    //   691: ldc_w 1944124346
    //   694: isub
    //   695: ldc_w 551952491
    //   698: ior
    //   699: ldc_w -50974341
    //   702: iand
    //   703: istore #10
    //   705: goto -> 333
    //   708: ldc_w -1697428276
    //   711: ldc_w 367092321
    //   714: ishr
    //   715: ldc_w 129517604
    //   718: ior
    //   719: ldc_w -1749328339
    //   722: iand
    //   723: istore #10
    //   725: goto -> 1141
    //   728: swap
    //   729: ldc_w -602340121
    //   732: dup
    //   733: imul
    //   734: bipush #8
    //   736: ior
    //   737: ldc_w 8941964
    //   740: iand
    //   741: dup2
    //   742: if_icmpge -> 1503
    //   745: pop
    //   746: dup2
    //   747: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   752: dup
    //   753: ldc_w 65535
    //   756: iand
    //   757: iconst_0
    //   758: ishr
    //   759: swap
    //   760: bipush #16
    //   762: ishl
    //   763: ior
    //   764: bipush #113
    //   766: ixor
    //   767: sipush #254
    //   770: isub
    //   771: sipush #219
    //   774: ixor
    //   775: dup
    //   776: ldc 57344
    //   778: iand
    //   779: bipush #13
    //   781: ishr
    //   782: swap
    //   783: iconst_3
    //   784: ishl
    //   785: ior
    //   786: i2c
    //   787: dup
    //   788: dup2_x2
    //   789: pop2
    //   790: dup2_x2
    //   791: dup2_x1
    //   792: pop2
    //   793: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   798: pop
    //   799: ldc_w 59890423
    //   802: dup
    //   803: isub
    //   804: iconst_1
    //   805: ior
    //   806: ldc_w -935883323
    //   809: iand
    //   810: iadd
    //   811: swap
    //   812: goto -> 728
    //   815: ldc_w 907461605
    //   818: ldc_w 592741474
    //   821: iadd
    //   822: ldc_w 537764097
    //   825: ior
    //   826: ldc_w -1455576687
    //   829: iand
    //   830: istore #10
    //   832: goto -> 333
    //   835: aload #5
    //   837: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   842: ifeq -> 708
    //   845: aload #5
    //   847: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   852: checkcast sq
    //   855: astore #6
    //   857: aload #4
    //   859: aload #6
    //   861: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   866: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   871: pop
    //   872: aload #4
    //   874: ldc_w ' '
    //   877: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   882: pop
    //   883: goto -> 1216
    //   886: iload #10
    //   888: ldc_w 533600060
    //   891: iadd
    //   892: ldc_w 474849602
    //   895: iadd
    //   896: ldc_w 1129029978
    //   899: iadd
    //   900: ldc_w 1185740569
    //   903: isub
    //   904: ldc_w 369754440
    //   907: ixor
    //   908: ldc_w 1236129210
    //   911: iadd
    //   912: lookupswitch default -> 3, 884197439 -> 3, 1048719165 -> 202
    //   940: ldc_w -397561361
    //   943: ldc_w 1828455905
    //   946: isub
    //   947: ldc_w 19566640
    //   950: ior
    //   951: ldc_w 632214013
    //   954: iand
    //   955: istore #10
    //   957: goto -> 333
    //   960: aload_0
    //   961: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   966: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   971: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   976: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   981: ifeq -> 672
    //   984: iconst_0
    //   985: <illegal opcode> JNT : (I)V
    //   990: goto -> 672
    //   993: ldc_w -157399597
    //   996: dup
    //   997: ior
    //   998: ldc_w 1867109774
    //   1001: ixor
    //   1002: istore #10
    //   1004: goto -> 577
    //   1007: aload_0
    //   1008: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1013: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1018: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   1023: astore_3
    //   1024: aload_3
    //   1025: instanceof net/minecraft/class_1707
    //   1028: ifeq -> 182
    //   1031: aload_3
    //   1032: checkcast net/minecraft/class_1707
    //   1035: astore_2
    //   1036: aload_2
    //   1037: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1042: iconst_3
    //   1043: if_icmpeq -> 472
    //   1046: aload_0
    //   1047: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1052: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1057: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   1062: aload_0
    //   1063: bipush #20
    //   1065: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1070: return
    //   1071: aload_0
    //   1072: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   1077: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1082: checkcast net/minecraft/class_1799
    //   1085: goto -> 1566
    //   1088: return
    //   1089: pop2
    //   1090: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1095: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1100: aload #8
    //   1102: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1107: ldc_w ' '
    //   1110: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1115: aload #9
    //   1117: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1122: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1127: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1132: aload_0
    //   1133: bipush #20
    //   1135: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1140: return
    //   1141: iload #10
    //   1143: ldc_w 810825048
    //   1146: isub
    //   1147: ldc_w 132859421
    //   1150: iadd
    //   1151: ldc_w 990988707
    //   1154: isub
    //   1155: ldc_w 489846948
    //   1158: ixor
    //   1159: ldc_w 94390828
    //   1162: iadd
    //   1163: ldc_w 256211061
    //   1166: isub
    //   1167: lookupswitch default -> 835, -2101318597 -> 835, 795361177 -> 1650
    //   1192: aload_0
    //   1193: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1198: ifle -> 293
    //   1201: aload_0
    //   1202: dup
    //   1203: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1208: iconst_1
    //   1209: isub
    //   1210: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1215: return
    //   1216: ldc_w -2043582711
    //   1219: dup
    //   1220: ixor
    //   1221: ldc_w -187557122
    //   1224: ior
    //   1225: ldc_w -2982146
    //   1228: iand
    //   1229: istore #10
    //   1231: goto -> 1141
    //   1234: swap
    //   1235: ldc_w 2068474171
    //   1238: ldc_w -39113074
    //   1241: ixor
    //   1242: ldc_w -2032056394
    //   1245: ixor
    //   1246: dup2
    //   1247: if_icmpge -> 1089
    //   1250: pop
    //   1251: dup2
    //   1252: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1257: bipush #96
    //   1259: iadd
    //   1260: bipush #68
    //   1262: isub
    //   1263: bipush #63
    //   1265: iadd
    //   1266: bipush #25
    //   1268: ixor
    //   1269: bipush #60
    //   1271: iadd
    //   1272: i2c
    //   1273: dup
    //   1274: dup2_x2
    //   1275: pop2
    //   1276: dup2_x2
    //   1277: dup2_x1
    //   1278: pop2
    //   1279: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1284: pop
    //   1285: ldc_w 1738917402
    //   1288: ldc_w -1587019684
    //   1291: dup
    //   1292: ishl
    //   1293: iand
    //   1294: ldc_w 1073741825
    //   1297: ixor
    //   1298: iadd
    //   1299: swap
    //   1300: goto -> 1234
    //   1303: ldc_w 771934493
    //   1306: istore #10
    //   1308: goto -> 1706
    //   1311: ldc_w -1360703501
    //   1314: ldc_w -14703702
    //   1317: iadd
    //   1318: ldc_w -770465750
    //   1321: ior
    //   1322: ldc_w -623399297
    //   1325: iand
    //   1326: istore #10
    //   1328: goto -> 333
    //   1331: ldc_w -92052243
    //   1334: ldc_w 1294476674
    //   1337: ixor
    //   1338: ldc_w 676894216
    //   1341: ior
    //   1342: ldc_w 677164763
    //   1345: iand
    //   1346: istore #10
    //   1348: goto -> 333
    //   1351: ldc_w 370095447
    //   1354: ldc_w -213678060
    //   1357: ishl
    //   1358: ldc_w -1305103344
    //   1361: ixor
    //   1362: istore #10
    //   1364: goto -> 333
    //   1367: ldc_w 801213111
    //   1370: ldc_w -749931751
    //   1373: ishr
    //   1374: ldc_w -491833368
    //   1377: ior
    //   1378: ldc_w -152076309
    //   1381: iand
    //   1382: istore #10
    //   1384: goto -> 333
    //   1387: aload_0
    //   1388: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1393: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1398: ifeq -> 815
    //   1401: aload_0
    //   1402: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1407: ifeq -> 815
    //   1410: aload_0
    //   1411: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1416: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1421: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   1426: iconst_0
    //   1427: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   1432: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   1437: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1442: ifeq -> 1856
    //   1445: aload_0
    //   1446: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1451: ifne -> 652
    //   1454: aload_0
    //   1455: iconst_0
    //   1456: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1461: goto -> 815
    //   1464: aload_0
    //   1465: dup
    //   1466: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1471: dup_x1
    //   1472: iconst_1
    //   1473: isub
    //   1474: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1479: ifgt -> 636
    //   1482: aload_0
    //   1483: iconst_0
    //   1484: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1489: aload_0
    //   1490: <illegal opcode> JNT : ()Ljava/util/Map;
    //   1495: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/Map;)V
    //   1500: goto -> 636
    //   1503: pop2
    //   1504: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1509: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1514: dload #7
    //   1516: <illegal opcode> JNT : (Ljava/lang/Object;D)Ljava/lang/StringBuilder;
    //   1521: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1526: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1531: aload_0
    //   1532: bipush #20
    //   1534: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1539: return
    //   1540: aload_0
    //   1541: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1546: ifeq -> 688
    //   1549: aload_0
    //   1550: sipush #1200
    //   1553: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1558: aload_0
    //   1559: iconst_0
    //   1560: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1565: return
    //   1566: aload_0
    //   1567: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   1572: aload_0
    //   1573: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1578: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DLjava/lang/Object;)V
    //   1583: aload_0
    //   1584: iconst_0
    //   1585: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1590: aload_0
    //   1591: <illegal opcode> JNT : ()Ljava/util/Map;
    //   1596: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/Map;)V
    //   1601: goto -> 636
    //   1604: aload_0
    //   1605: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1610: ifeq -> 636
    //   1613: aload_0
    //   1614: aload_0
    //   1615: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   1620: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1625: ifeq -> 313
    //   1628: aload_0
    //   1629: aload_0
    //   1630: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   1635: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   1640: astore_2
    //   1641: aload_0
    //   1642: aload_2
    //   1643: ifnull -> 1071
    //   1646: aload_2
    //   1647: goto -> 1566
    //   1650: aload_0
    //   1651: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1656: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_634;
    //   1661: aload_3
    //   1662: aload #4
    //   1664: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1669: astore #9
    //   1671: astore #8
    //   1673: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1678: checkcast java/lang/StringBuilder
    //   1681: ldc_w -1971962528
    //   1684: dup
    //   1685: imul
    //   1686: iconst_0
    //   1687: ior
    //   1688: ldc_w -868214682
    //   1691: iand
    //   1692: ldc_w '￡ￚﾢ'
    //   1695: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1700: checkcast java/lang/StringBuilder
    //   1703: goto -> 1234
    //   1706: aload_0
    //   1707: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1712: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1717: ifnonnull -> 1331
    //   1720: return
    //   1721: aload_2
    //   1722: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1727: iconst_3
    //   1728: if_icmpne -> 1367
    //   1731: aload_0
    //   1732: aload_2
    //   1733: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1738: goto -> 1367
    //   1741: aload_2
    //   1742: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1747: bipush #6
    //   1749: if_icmpne -> 993
    //   1752: aload_0
    //   1753: aload_2
    //   1754: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1759: goto -> 1367
    //   1762: aload_0
    //   1763: iconst_1
    //   1764: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1769: aload_0
    //   1770: iconst_0
    //   1771: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1776: aload_0
    //   1777: bipush #20
    //   1779: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1784: return
    //   1785: ldc_w -1479512035
    //   1788: ldc_w 739757093
    //   1791: imul
    //   1792: ldc_w -691589602
    //   1795: ior
    //   1796: ldc_w -2625730
    //   1799: iand
    //   1800: istore #10
    //   1802: goto -> 577
    //   1805: aload_0
    //   1806: <illegal opcode> JNT : (Ljava/lang/Object;)Lto;
    //   1811: <illegal opcode> JNT : ()Lq;
    //   1816: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1821: ifeq -> 1367
    //   1824: aload_0
    //   1825: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1830: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1835: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   1840: astore_3
    //   1841: aload_3
    //   1842: instanceof net/minecraft/class_1707
    //   1845: ifeq -> 64
    //   1848: aload_3
    //   1849: checkcast net/minecraft/class_1707
    //   1852: astore_2
    //   1853: goto -> 1785
    //   1856: ldc_w 10356752
    //   1859: ldc_w 1635436686
    //   1862: ishr
    //   1863: ldc_w -801906399
    //   1866: ior
    //   1867: ldc_w -616564871
    //   1870: iand
    //   1871: istore #10
    //   1873: goto -> 333
  }
  
  public void htl() {
    // Byte code:
    //   0: goto -> 1117
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2561;
    //   14: iconst_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   20: goto -> 407
    //   23: ldc_w 1174984485
    //   26: ldc_w 812780449
    //   29: ldc_w 284365754
    //   32: imul
    //   33: iand
    //   34: ldc_w 2096790316
    //   37: ixor
    //   38: istore #4
    //   40: goto -> 43
    //   43: iload #4
    //   45: ldc_w 1987355954
    //   48: ixor
    //   49: ldc_w 1570891679
    //   52: iadd
    //   53: ldc_w 809884904
    //   56: isub
    //   57: ldc_w 84286059
    //   60: isub
    //   61: ldc_w 75039544
    //   64: iadd
    //   65: ldc_w 1234630428
    //   68: iadd
    //   69: lookupswitch default -> 443, -1091795490 -> 443, -259621896 -> 565, 1480649463 -> 1010
    //   104: swap
    //   105: ldc_w -1655434524
    //   108: ldc_w -2241645
    //   111: ishl
    //   112: bipush #48
    //   114: ior
    //   115: ldc_w 1209851959
    //   118: iand
    //   119: dup2
    //   120: if_icmpge -> 3
    //   123: pop
    //   124: dup2
    //   125: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   130: dup
    //   131: iconst_0
    //   132: iand
    //   133: bipush #16
    //   135: ishr
    //   136: swap
    //   137: iconst_0
    //   138: ishl
    //   139: ior
    //   140: dup
    //   141: ldc_w 65535
    //   144: iand
    //   145: iconst_0
    //   146: ishr
    //   147: swap
    //   148: bipush #16
    //   150: ishl
    //   151: ior
    //   152: bipush #113
    //   154: isub
    //   155: sipush #226
    //   158: ixor
    //   159: sipush #151
    //   162: iadd
    //   163: i2c
    //   164: dup
    //   165: dup2_x2
    //   166: pop2
    //   167: dup2_x2
    //   168: dup2_x1
    //   169: pop2
    //   170: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   175: pop
    //   176: ldc_w -453076603
    //   179: dup
    //   180: ishr
    //   181: ldc_w -14158643
    //   184: ixor
    //   185: iadd
    //   186: swap
    //   187: goto -> 104
    //   190: pop2
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   196: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   201: aload_3
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   207: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   212: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   217: aload_0
    //   218: iconst_0
    //   219: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   224: goto -> 545
    //   227: ldc_w -1507269313
    //   230: dup
    //   231: dup2
    //   232: ixor
    //   233: iadd
    //   234: imul
    //   235: ldc_w -185663120
    //   238: ixor
    //   239: istore #4
    //   241: goto -> 575
    //   244: iload #4
    //   246: ldc_w 843713807
    //   249: ixor
    //   250: ldc_w 78114571
    //   253: isub
    //   254: ldc_w 1157459671
    //   257: iadd
    //   258: ldc_w 681515714
    //   261: ixor
    //   262: ldc_w 111574974
    //   265: ixor
    //   266: ldc_w 52886750
    //   269: iadd
    //   270: lookupswitch default -> 1116, -1238587134 -> 1116, 157944301 -> 645, 816962429 -> 1149
    //   304: aload_0
    //   305: dup
    //   306: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   311: iconst_1
    //   312: iadd
    //   313: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   318: goto -> 545
    //   321: aload_0
    //   322: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   327: ifeq -> 23
    //   330: aload_0
    //   331: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   341: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   346: astore_2
    //   347: aload_2
    //   348: instanceof net/minecraft/class_1707
    //   351: ifeq -> 646
    //   354: aload_2
    //   355: checkcast net/minecraft/class_1707
    //   358: astore_1
    //   359: aload_0
    //   360: iconst_m1
    //   361: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   366: aload_1
    //   367: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   372: bipush #6
    //   374: if_icmpne -> 684
    //   377: aload_0
    //   378: aload_1
    //   379: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   384: goto -> 545
    //   387: ldc_w -1891342912
    //   390: ldc_w 141021706
    //   393: ldc_w -1055971776
    //   396: isub
    //   397: isub
    //   398: ldc_w -800842605
    //   401: ixor
    //   402: istore #4
    //   404: goto -> 43
    //   407: ldc_w 2057321469
    //   410: ldc_w 1777852489
    //   413: ishr
    //   414: ldc_w 1854936222
    //   417: ixor
    //   418: istore #4
    //   420: goto -> 244
    //   423: ldc_w 546272309
    //   426: ldc_w 790263378
    //   429: imul
    //   430: ldc_w 202380392
    //   433: ior
    //   434: ldc_w -1403767697
    //   437: iand
    //   438: istore #4
    //   440: goto -> 43
    //   443: aload_0
    //   444: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   449: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   454: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   459: instanceof net/minecraft/class_1707
    //   462: ifeq -> 423
    //   465: aload_0
    //   466: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   471: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_437;
    //   476: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2561;
    //   481: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   486: ldc_w 2137023348
    //   489: dup
    //   490: ldc_w 682526380
    //   493: iushr
    //   494: isub
    //   495: iconst_0
    //   496: ior
    //   497: ldc_w 8618128
    //   500: iand
    //   501: ldc_w '溎眎税礎'
    //   504: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   509: checkcast java/lang/StringBuilder
    //   512: goto -> 704
    //   515: aload_0
    //   516: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   521: bipush #40
    //   523: if_icmple -> 1125
    //   526: aload_0
    //   527: iconst_0
    //   528: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   533: aload_0
    //   534: ldc_w ''
    //   537: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   542: goto -> 545
    //   545: ldc_w -318535799
    //   548: ldc_w 1515214024
    //   551: ldc_w 1251369146
    //   554: ishl
    //   555: ior
    //   556: ldc_w 1962830135
    //   559: ixor
    //   560: istore #4
    //   562: goto -> 575
    //   565: aload_0
    //   566: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   571: ifeq -> 387
    //   574: return
    //   575: iload #4
    //   577: ldc_w 786981039
    //   580: isub
    //   581: ldc_w 137515297
    //   584: ixor
    //   585: ldc_w 1612968162
    //   588: ixor
    //   589: ldc_w 93103088
    //   592: isub
    //   593: ldc_w 524351194
    //   596: iadd
    //   597: ldc_w 1963777530
    //   600: ixor
    //   601: lookupswitch default -> 515, -1745304175 -> 515, -1306567563 -> 304, 171890838 -> 892, 1773428556 -> 644
    //   644: return
    //   645: return
    //   646: ldc_w 1906442166
    //   649: ldc_w 1900440783
    //   652: isub
    //   653: ldc_w 1007673623
    //   656: ixor
    //   657: istore #4
    //   659: goto -> 575
    //   662: ldc_w 973709129
    //   665: dup
    //   666: ldc_w -216536891
    //   669: ior
    //   670: iand
    //   671: ldc_w -787206128
    //   674: ior
    //   675: ldc_w -243896038
    //   678: iand
    //   679: istore #4
    //   681: goto -> 244
    //   684: aload_1
    //   685: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   690: iconst_3
    //   691: if_icmpne -> 545
    //   694: aload_0
    //   695: aload_1
    //   696: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   701: goto -> 545
    //   704: swap
    //   705: ldc_w 1363130386
    //   708: dup
    //   709: iadd
    //   710: ldc_w -1568706528
    //   713: ixor
    //   714: dup2
    //   715: if_icmpge -> 955
    //   718: pop
    //   719: dup2
    //   720: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   725: sipush #219
    //   728: isub
    //   729: bipush #51
    //   731: isub
    //   732: dup
    //   733: ldc_w 65532
    //   736: iand
    //   737: iconst_2
    //   738: ishr
    //   739: swap
    //   740: bipush #14
    //   742: ishl
    //   743: ior
    //   744: dup
    //   745: ldc_w 65504
    //   748: iand
    //   749: iconst_5
    //   750: ishr
    //   751: swap
    //   752: bipush #11
    //   754: ishl
    //   755: ior
    //   756: sipush #139
    //   759: isub
    //   760: i2c
    //   761: dup
    //   762: dup2_x2
    //   763: pop2
    //   764: dup2_x2
    //   765: dup2_x1
    //   766: pop2
    //   767: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   772: pop
    //   773: ldc_w 1124799397
    //   776: ldc_w 379400014
    //   779: ldc_w 1154608299
    //   782: ior
    //   783: ior
    //   784: iconst_1
    //   785: ior
    //   786: ldc_w 2097169
    //   789: iand
    //   790: iadd
    //   791: swap
    //   792: goto -> 704
    //   795: swap
    //   796: ldc_w 2087865329
    //   799: ldc_w -1860137446
    //   802: imul
    //   803: ldc_w 148595833
    //   806: ixor
    //   807: dup2
    //   808: if_icmpge -> 190
    //   811: pop
    //   812: dup2
    //   813: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   818: bipush #107
    //   820: iadd
    //   821: sipush #161
    //   824: ixor
    //   825: dup
    //   826: ldc_w 49152
    //   829: iand
    //   830: bipush #14
    //   832: ishr
    //   833: swap
    //   834: iconst_2
    //   835: ishl
    //   836: ior
    //   837: dup
    //   838: ldc_w 32768
    //   841: iand
    //   842: bipush #15
    //   844: ishr
    //   845: swap
    //   846: iconst_1
    //   847: ishl
    //   848: ior
    //   849: dup
    //   850: iconst_0
    //   851: iand
    //   852: bipush #16
    //   854: ishr
    //   855: swap
    //   856: iconst_0
    //   857: ishl
    //   858: ior
    //   859: i2c
    //   860: dup
    //   861: dup2_x2
    //   862: pop2
    //   863: dup2_x2
    //   864: dup2_x1
    //   865: pop2
    //   866: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   871: pop
    //   872: ldc_w 1255498598
    //   875: ldc_w -1304017772
    //   878: dup_x1
    //   879: imul
    //   880: imul
    //   881: iconst_1
    //   882: ior
    //   883: ldc_w -192790519
    //   886: iand
    //   887: iadd
    //   888: swap
    //   889: goto -> 795
    //   892: aload_0
    //   893: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   898: iconst_m1
    //   899: if_icmpne -> 227
    //   902: aload_0
    //   903: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   908: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_634;
    //   913: aload_0
    //   914: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   919: astore_3
    //   920: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   925: checkcast java/lang/StringBuilder
    //   928: ldc_w -1131337946
    //   931: ldc_w 1984674261
    //   934: dup
    //   935: isub
    //   936: ior
    //   937: ldc_w -1131337946
    //   940: ixor
    //   941: ldc_w '⁂A:'
    //   944: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   949: checkcast java/lang/StringBuilder
    //   952: goto -> 795
    //   955: pop2
    //   956: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   961: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   966: ifeq -> 423
    //   969: aload_0
    //   970: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   975: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   980: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   985: aload_0
    //   986: bipush #20
    //   988: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   993: return
    //   994: ldc_w -1276908058
    //   997: dup
    //   998: dup
    //   999: isub
    //   1000: ior
    //   1001: ldc_w 1770850382
    //   1004: ixor
    //   1005: istore #4
    //   1007: goto -> 244
    //   1010: <illegal opcode> JNT : ()J
    //   1015: lstore_1
    //   1016: lload_1
    //   1017: aload_0
    //   1018: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   1023: lsub
    //   1024: aload_0
    //   1025: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   1030: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1035: i2l
    //   1036: lcmp
    //   1037: ifle -> 994
    //   1040: aload_0
    //   1041: lload_1
    //   1042: <illegal opcode> JNT : (Ljava/lang/Object;J)V
    //   1047: aload_0
    //   1048: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   1053: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1058: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1063: ifeq -> 662
    //   1066: aload_0
    //   1067: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1072: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1077: ifeq -> 407
    //   1080: aload_0
    //   1081: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1086: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1091: ldc_w -1786328958
    //   1094: ldc_w -1831171961
    //   1097: ixor
    //   1098: ldc_w 123486213
    //   1101: ixor
    //   1102: ldc_w 'ţﾟﾹￌ￁ￜﾧﾝｱￜﾡﾯￜﾦﾫﾰￜﾯﾝﾰ￦ￜￏﾝﾰￜﾡﾰￜﾭﾯﾡﾦﾣￜ￫ﾙﾬﾡￜﾡﾦ￥ﾣﾙﾥﾝ￦'
    //   1105: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1110: checkcast java/lang/StringBuilder
    //   1113: goto -> 104
    //   1116: return
    //   1117: ldc_w 446971037
    //   1120: istore #4
    //   1122: goto -> 321
    //   1125: ldc_w 1286453357
    //   1128: ldc_w -1182257719
    //   1131: ldc_w -1327242980
    //   1134: imul
    //   1135: ixor
    //   1136: ldc_w -199827435
    //   1139: ior
    //   1140: ldc_w -197723049
    //   1143: iand
    //   1144: istore #4
    //   1146: goto -> 575
    //   1149: aload_0
    //   1150: iconst_1
    //   1151: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   1156: aload_0
    //   1157: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;
    //   1162: aload_0
    //   1163: <illegal opcode> accept : (Lmob;)Ljava/util/function/Consumer;
    //   1168: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;
    //   1173: pop
    //   1174: goto -> 994
  }
  
  public CompletableFuture ov() {
    // Byte code:
    //   0: goto -> 15
    //   3: aload_0
    //   4: <illegal opcode> get : (Lmob;)Ljava/util/function/Supplier;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;
    //   14: areturn
    //   15: goto -> 3
  }
  
  public void ki(List paramList) {
    // Byte code:
    //   0: goto -> 2166
    //   3: aload_3
    //   4: ldc_w 1710255026
    //   7: dup
    //   8: ishr
    //   9: iconst_0
    //   10: ior
    //   11: ldc_w 744793089
    //   14: iand
    //   15: ldc_w '㷕﷘㷔㷖'
    //   18: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   23: checkcast java/lang/StringBuilder
    //   26: goto -> 148
    //   29: pop2
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   35: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   40: ifeq -> 422
    //   43: goto -> 405
    //   46: swap
    //   47: ldc_w 1353569742
    //   50: ldc_w 602148076
    //   53: iadd
    //   54: iconst_2
    //   55: ior
    //   56: ldc_w 6555974
    //   59: iand
    //   60: dup2
    //   61: if_icmpge -> 354
    //   64: pop
    //   65: dup2
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   71: dup
    //   72: ldc_w 65408
    //   75: iand
    //   76: bipush #7
    //   78: ishr
    //   79: swap
    //   80: bipush #9
    //   82: ishl
    //   83: ior
    //   84: dup
    //   85: ldc_w 64512
    //   88: iand
    //   89: bipush #10
    //   91: ishr
    //   92: swap
    //   93: bipush #6
    //   95: ishl
    //   96: ior
    //   97: dup
    //   98: ldc_w 32768
    //   101: iand
    //   102: bipush #15
    //   104: ishr
    //   105: swap
    //   106: iconst_1
    //   107: ishl
    //   108: ior
    //   109: sipush #242
    //   112: iadd
    //   113: sipush #240
    //   116: iadd
    //   117: i2c
    //   118: dup
    //   119: dup2_x2
    //   120: pop2
    //   121: dup2_x2
    //   122: dup2_x1
    //   123: pop2
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   129: pop
    //   130: ldc_w -1645915286
    //   133: dup
    //   134: ldc_w 226179876
    //   137: ishr
    //   138: ior
    //   139: ldc_w -33597569
    //   142: ixor
    //   143: iadd
    //   144: swap
    //   145: goto -> 46
    //   148: swap
    //   149: ldc_w -778379167
    //   152: ldc_w -1553607837
    //   155: ishl
    //   156: ldc_w -1932066036
    //   159: ixor
    //   160: dup2
    //   161: if_icmpge -> 314
    //   164: pop
    //   165: dup2
    //   166: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   171: sipush #184
    //   174: iadd
    //   175: sipush #138
    //   178: iadd
    //   179: bipush #7
    //   181: iadd
    //   182: sipush #252
    //   185: iadd
    //   186: dup
    //   187: ldc_w 49152
    //   190: iand
    //   191: bipush #14
    //   193: ishr
    //   194: swap
    //   195: iconst_2
    //   196: ishl
    //   197: ior
    //   198: i2c
    //   199: dup
    //   200: dup2_x2
    //   201: pop2
    //   202: dup2_x2
    //   203: dup2_x1
    //   204: pop2
    //   205: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   210: pop
    //   211: ldc_w 476743466
    //   214: ldc_w -869455930
    //   217: isub
    //   218: iconst_1
    //   219: ior
    //   220: ldc_w -1526587239
    //   223: iand
    //   224: iadd
    //   225: swap
    //   226: goto -> 148
    //   229: swap
    //   230: ldc_w 1832737733
    //   233: dup
    //   234: iadd
    //   235: ldc_w -629491839
    //   238: ixor
    //   239: dup2
    //   240: if_icmpge -> 29
    //   243: pop
    //   244: dup2
    //   245: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   250: sipush #215
    //   253: iadd
    //   254: dup
    //   255: ldc_w 65504
    //   258: iand
    //   259: iconst_5
    //   260: ishr
    //   261: swap
    //   262: bipush #11
    //   264: ishl
    //   265: ior
    //   266: sipush #132
    //   269: isub
    //   270: bipush #125
    //   272: iadd
    //   273: dup
    //   274: ldc_w 65534
    //   277: iand
    //   278: iconst_1
    //   279: ishr
    //   280: swap
    //   281: bipush #15
    //   283: ishl
    //   284: ior
    //   285: i2c
    //   286: dup
    //   287: dup2_x2
    //   288: pop2
    //   289: dup2_x2
    //   290: dup2_x1
    //   291: pop2
    //   292: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   297: pop
    //   298: ldc_w 1905015156
    //   301: ldc_w 515823019
    //   304: iand
    //   305: ldc_w 277614881
    //   308: ixor
    //   309: iadd
    //   310: swap
    //   311: goto -> 229
    //   314: pop2
    //   315: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   320: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/gson/JsonObject;
    //   325: astore #4
    //   327: aload #4
    //   329: ldc_w -1438450967
    //   332: ldc_w 1972280695
    //   335: iushr
    //   336: sipush #340
    //   339: ixor
    //   340: ldc_w 'ﺇﺂ'
    //   343: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   348: checkcast java/lang/StringBuilder
    //   351: goto -> 46
    //   354: pop2
    //   355: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   360: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/gson/JsonElement;
    //   365: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   370: astore #5
    //   372: aload #5
    //   374: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   379: ldc_w -1886830967
    //   382: dup
    //   383: iand
    //   384: ldc_w -1886830967
    //   387: ixor
    //   388: ldc_w '᳉ᨉᵉᬉ᫉᥉Ᲊ៉ᢉᯉḉ'
    //   391: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   396: checkcast java/lang/StringBuilder
    //   399: goto -> 229
    //   402: goto -> 1921
    //   405: ldc_w 1767976383
    //   408: ldc_w 592397970
    //   411: swap
    //   412: ishr
    //   413: ldc_w 604128554
    //   416: ixor
    //   417: istore #19
    //   419: goto -> 1937
    //   422: ldc_w 413347691
    //   425: ldc_w -1866855595
    //   428: ishr
    //   429: ldc_w 1789286852
    //   432: ixor
    //   433: istore #19
    //   435: goto -> 1937
    //   438: ldc_w 1062549539
    //   441: dup
    //   442: imul
    //   443: ldc_w 1242575062
    //   446: ior
    //   447: ldc_w -13569290
    //   450: iand
    //   451: istore #19
    //   453: goto -> 1988
    //   456: ldc_w 1946163732
    //   459: ldc_w -2064934701
    //   462: ishr
    //   463: ldc_w -1758254396
    //   466: ixor
    //   467: istore #19
    //   469: goto -> 1852
    //   472: ldc_w -4202393
    //   475: dup
    //   476: imul
    //   477: ldc_w 1031821192
    //   480: ior
    //   481: ldc_w 1034442655
    //   484: iand
    //   485: istore #19
    //   487: goto -> 1852
    //   490: ldc_w 956345313
    //   493: dup
    //   494: dup
    //   495: isub
    //   496: ior
    //   497: ldc_w 549676378
    //   500: ior
    //   501: ldc_w 752051583
    //   504: iand
    //   505: istore #19
    //   507: goto -> 1852
    //   510: pop2
    //   511: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   516: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/gson/JsonElement;
    //   521: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   526: astore #9
    //   528: aload_0
    //   529: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   534: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   539: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   544: astore #10
    //   546: goto -> 613
    //   549: pop2
    //   550: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   555: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/gson/JsonElement;
    //   560: <illegal opcode> JNT : (Ljava/lang/Object;)J
    //   565: lstore #6
    //   567: aload_3
    //   568: ldc_w -876363560
    //   571: ldc_w -1647463762
    //   574: ixor
    //   575: ldc_w 1443787382
    //   578: ixor
    //   579: ldc_w 'ﾡSﾨﾨSﾮ'
    //   582: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   587: checkcast java/lang/StringBuilder
    //   590: goto -> 1534
    //   593: ldc_w 322976483
    //   596: ldc_w -1187464392
    //   599: iand
    //   600: ldc_w -922946146
    //   603: ior
    //   604: ldc_w -839059970
    //   607: iand
    //   608: istore #19
    //   610: goto -> 1988
    //   613: ldc_w -1794619870
    //   616: ldc_w -1865523120
    //   619: iadd
    //   620: ldc_w -1003988984
    //   623: ior
    //   624: ldc_w -688031475
    //   627: iand
    //   628: istore #19
    //   630: goto -> 2342
    //   633: swap
    //   634: ldc_w -1552954803
    //   637: ldc_w 1370258509
    //   640: ior
    //   641: ldc_w -202375607
    //   644: ixor
    //   645: dup2
    //   646: if_icmpge -> 510
    //   649: pop
    //   650: dup2
    //   651: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   656: dup
    //   657: ldc_w 63488
    //   660: iand
    //   661: bipush #11
    //   663: ishr
    //   664: swap
    //   665: iconst_5
    //   666: ishl
    //   667: ior
    //   668: dup
    //   669: ldc_w 65504
    //   672: iand
    //   673: iconst_5
    //   674: ishr
    //   675: swap
    //   676: bipush #11
    //   678: ishl
    //   679: ior
    //   680: sipush #146
    //   683: ixor
    //   684: dup
    //   685: ldc_w 64512
    //   688: iand
    //   689: bipush #10
    //   691: ishr
    //   692: swap
    //   693: bipush #6
    //   695: ishl
    //   696: ior
    //   697: bipush #61
    //   699: iadd
    //   700: i2c
    //   701: dup
    //   702: dup2_x2
    //   703: pop2
    //   704: dup2_x2
    //   705: dup2_x1
    //   706: pop2
    //   707: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   712: pop
    //   713: ldc_w 1704710954
    //   716: dup
    //   717: ishr
    //   718: ldc_w 1664757
    //   721: ixor
    //   722: iadd
    //   723: swap
    //   724: goto -> 633
    //   727: pop2
    //   728: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   733: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   738: aload #15
    //   740: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   745: ldc_w 995438212
    //   748: ldc_w -629680248
    //   751: iushr
    //   752: iconst_0
    //   753: ior
    //   754: ldc_w -872142256
    //   757: iand
    //   758: ldc_w '仄细웆?仄'
    //   761: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   766: checkcast java/lang/StringBuilder
    //   769: goto -> 490
    //   772: aload #10
    //   774: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   779: ifeq -> 1779
    //   782: aload #10
    //   784: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   789: checkcast java/util/Map$Entry
    //   792: astore #11
    //   794: aload #11
    //   796: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   801: checkcast java/lang/String
    //   804: astore #12
    //   806: aload #11
    //   808: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   813: checkcast java/lang/Double
    //   816: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   821: dstore #13
    //   823: aload #5
    //   825: aload #12
    //   827: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   832: ifeq -> 1757
    //   835: lload #6
    //   837: l2d
    //   838: dload #13
    //   840: dcmpg
    //   841: ifgt -> 1757
    //   844: aload_0
    //   845: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   850: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   855: ifeq -> 1028
    //   858: aload_0
    //   859: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   864: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   869: ifnull -> 1028
    //   872: aload_0
    //   873: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   878: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   883: aload #5
    //   885: aload_0
    //   886: lload #6
    //   888: l2d
    //   889: <illegal opcode> JNT : (Ljava/lang/Object;D)Ljava/lang/String;
    //   894: aload_0
    //   895: dload #13
    //   897: <illegal opcode> JNT : (Ljava/lang/Object;D)Ljava/lang/String;
    //   902: aload #9
    //   904: astore #18
    //   906: astore #17
    //   908: astore #16
    //   910: astore #15
    //   912: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   917: checkcast java/lang/StringBuilder
    //   920: ldc_w -552618760
    //   923: ldc_w 1268508021
    //   926: iand
    //   927: iconst_0
    //   928: ior
    //   929: ldc_w -1531950841
    //   932: iand
    //   933: ldc_w 'ＹԒغׂҲ׺Ԫ̊'
    //   936: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   941: checkcast java/lang/StringBuilder
    //   944: goto -> 456
    //   947: aload_0
    //   948: iconst_1
    //   949: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   954: aload_0
    //   955: aload #9
    //   957: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   962: goto -> 1735
    //   965: aload_3
    //   966: ldc_w -1818620535
    //   969: dup
    //   970: dup
    //   971: ishr
    //   972: isub
    //   973: ldc_w -1815068541
    //   976: ixor
    //   977: ldc_w 'Æ¼­«©'
    //   980: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   985: checkcast java/lang/StringBuilder
    //   988: goto -> 1181
    //   991: pop2
    //   992: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   997: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1002: aload #18
    //   1004: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1009: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1014: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2561;
    //   1019: iconst_0
    //   1020: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   1025: goto -> 1028
    //   1028: ldc_w 1321655853
    //   1031: ldc_w -400579709
    //   1034: ldc_w -55007787
    //   1037: ishl
    //   1038: iushr
    //   1039: ldc_w -1346437482
    //   1042: ixor
    //   1043: istore #19
    //   1045: goto -> 1793
    //   1048: pop2
    //   1049: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1054: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1059: aload #16
    //   1061: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1066: ldc_w -1391690975
    //   1069: ldc_w -905018358
    //   1072: ior
    //   1073: ldc_w -284229845
    //   1076: ixor
    //   1077: ldc_w '鿵韱⿷?￷?⿷蟷㟷?ퟷ뿷翷濵鿵'
    //   1080: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1085: checkcast java/lang/StringBuilder
    //   1088: goto -> 472
    //   1091: ldc_w 1396327352
    //   1094: dup
    //   1095: iand
    //   1096: ldc_w 1002943452
    //   1099: ixor
    //   1100: istore #19
    //   1102: goto -> 1988
    //   1105: swap
    //   1106: ldc_w -598105635
    //   1109: ldc_w -1252533281
    //   1112: isub
    //   1113: ldc_w 654427638
    //   1116: ixor
    //   1117: dup2
    //   1118: if_icmpge -> 438
    //   1121: pop
    //   1122: dup2
    //   1123: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1128: bipush #92
    //   1130: ixor
    //   1131: bipush #74
    //   1133: iadd
    //   1134: dup
    //   1135: ldc 65528
    //   1137: iand
    //   1138: iconst_3
    //   1139: ishr
    //   1140: swap
    //   1141: bipush #13
    //   1143: ishl
    //   1144: ior
    //   1145: bipush #31
    //   1147: iadd
    //   1148: sipush #179
    //   1151: ixor
    //   1152: i2c
    //   1153: dup
    //   1154: dup2_x2
    //   1155: pop2
    //   1156: dup2_x2
    //   1157: dup2_x1
    //   1158: pop2
    //   1159: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1164: pop
    //   1165: ldc_w 1965407571
    //   1168: ldc_w -2034032961
    //   1171: ior
    //   1172: ldc_w -135806978
    //   1175: ixor
    //   1176: iadd
    //   1177: swap
    //   1178: goto -> 456
    //   1181: swap
    //   1182: ldc_w 412174363
    //   1185: ldc_w -767695311
    //   1188: ishl
    //   1189: iconst_5
    //   1190: ior
    //   1191: ldc_w 1741215453
    //   1194: iand
    //   1195: dup2
    //   1196: if_icmpge -> 549
    //   1199: pop
    //   1200: dup2
    //   1201: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1206: sipush #161
    //   1209: iadd
    //   1210: sipush #230
    //   1213: isub
    //   1214: sipush #252
    //   1217: iadd
    //   1218: bipush #43
    //   1220: ixor
    //   1221: sipush #230
    //   1224: isub
    //   1225: i2c
    //   1226: dup
    //   1227: dup2_x2
    //   1228: pop2
    //   1229: dup2_x2
    //   1230: dup2_x1
    //   1231: pop2
    //   1232: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1237: pop
    //   1238: ldc_w 1807218974
    //   1241: ldc_w -724501534
    //   1244: ishr
    //   1245: iconst_0
    //   1246: ior
    //   1247: ldc_w -2062417895
    //   1250: iand
    //   1251: iadd
    //   1252: swap
    //   1253: goto -> 1181
    //   1256: pop2
    //   1257: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1262: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1267: aload #17
    //   1269: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1274: ldc_w 1699927980
    //   1277: ldc_w -664046007
    //   1280: imul
    //   1281: ldc_w 1491912716
    //   1284: ixor
    //   1285: ldc_w '뀀砀柼矾濾࿾ꟾ韾砀߾埾鿾鿾埾࿾䠀砀'
    //   1288: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1293: checkcast java/lang/StringBuilder
    //   1296: goto -> 1612
    //   1299: ldc_w -872735307
    //   1302: dup
    //   1303: ixor
    //   1304: ldc_w 1517386199
    //   1307: ixor
    //   1308: istore #19
    //   1310: goto -> 1988
    //   1313: swap
    //   1314: ldc_w -149470130
    //   1317: ldc_w 354371203
    //   1320: ior
    //   1321: ldc_w -148945186
    //   1324: ixor
    //   1325: dup2
    //   1326: if_icmpge -> 1091
    //   1329: pop
    //   1330: dup2
    //   1331: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1336: dup
    //   1337: ldc_w 63488
    //   1340: iand
    //   1341: bipush #11
    //   1343: ishr
    //   1344: swap
    //   1345: iconst_5
    //   1346: ishl
    //   1347: ior
    //   1348: sipush #238
    //   1351: iadd
    //   1352: dup
    //   1353: iconst_0
    //   1354: iand
    //   1355: bipush #16
    //   1357: ishr
    //   1358: swap
    //   1359: iconst_0
    //   1360: ishl
    //   1361: ior
    //   1362: bipush #8
    //   1364: isub
    //   1365: sipush #213
    //   1368: ixor
    //   1369: i2c
    //   1370: dup
    //   1371: dup2_x2
    //   1372: pop2
    //   1373: dup2_x2
    //   1374: dup2_x1
    //   1375: pop2
    //   1376: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1381: pop
    //   1382: ldc_w -1985899243
    //   1385: ldc_w 411854054
    //   1388: dup2
    //   1389: ixor
    //   1390: ishl
    //   1391: iand
    //   1392: iconst_1
    //   1393: ior
    //   1394: ldc_w 1184187797
    //   1397: iand
    //   1398: iadd
    //   1399: swap
    //   1400: goto -> 1612
    //   1403: swap
    //   1404: ldc_w -1426195450
    //   1407: ldc_w 1002018170
    //   1410: iushr
    //   1411: iconst_5
    //   1412: ior
    //   1413: ldc_w -540999985
    //   1416: iand
    //   1417: dup2
    //   1418: if_icmpge -> 593
    //   1421: pop
    //   1422: dup2
    //   1423: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1428: sipush #230
    //   1431: ixor
    //   1432: sipush #240
    //   1435: iadd
    //   1436: dup
    //   1437: ldc_w 63488
    //   1440: iand
    //   1441: bipush #11
    //   1443: ishr
    //   1444: swap
    //   1445: iconst_5
    //   1446: ishl
    //   1447: ior
    //   1448: bipush #84
    //   1450: ixor
    //   1451: dup
    //   1452: ldc_w 65535
    //   1455: iand
    //   1456: iconst_0
    //   1457: ishr
    //   1458: swap
    //   1459: bipush #16
    //   1461: ishl
    //   1462: ior
    //   1463: i2c
    //   1464: dup
    //   1465: dup2_x2
    //   1466: pop2
    //   1467: dup2_x2
    //   1468: dup2_x1
    //   1469: pop2
    //   1470: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1475: pop
    //   1476: ldc_w -1683124162
    //   1479: ldc_w -1151064796
    //   1482: iadd
    //   1483: ldc_w 1460778339
    //   1486: ixor
    //   1487: iadd
    //   1488: swap
    //   1489: goto -> 472
    //   1492: pop2
    //   1493: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1498: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/gson/JsonObject;
    //   1503: astore #8
    //   1505: aload #8
    //   1507: ldc_w 1461403410
    //   1510: ldc_w -542530103
    //   1513: imul
    //   1514: iconst_0
    //   1515: ior
    //   1516: ldc_w -2130665260
    //   1519: iand
    //   1520: ldc_w '쒒邒삒ꂒ'
    //   1523: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1528: checkcast java/lang/StringBuilder
    //   1531: goto -> 633
    //   1534: swap
    //   1535: ldc_w 1769519976
    //   1538: ldc_w -494719773
    //   1541: ldc_w 58450342
    //   1544: ixor
    //   1545: ixor
    //   1546: ldc_w -2004847061
    //   1549: ixor
    //   1550: dup2
    //   1551: if_icmpge -> 1492
    //   1554: pop
    //   1555: dup2
    //   1556: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1561: sipush #156
    //   1564: ixor
    //   1565: sipush #201
    //   1568: ixor
    //   1569: sipush #140
    //   1572: isub
    //   1573: sipush #220
    //   1576: ixor
    //   1577: sipush #191
    //   1580: iadd
    //   1581: i2c
    //   1582: dup
    //   1583: dup2_x2
    //   1584: pop2
    //   1585: dup2_x2
    //   1586: dup2_x1
    //   1587: pop2
    //   1588: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1593: pop
    //   1594: ldc_w 1833251657
    //   1597: ldc_w 21262663
    //   1600: iushr
    //   1601: iconst_1
    //   1602: ior
    //   1603: ldc_w 824509849
    //   1606: iand
    //   1607: iadd
    //   1608: swap
    //   1609: goto -> 1534
    //   1612: ldc_w 1154036588
    //   1615: ldc_w 884936941
    //   1618: ldc_w 167432054
    //   1621: ior
    //   1622: ishl
    //   1623: ldc_w -124551994
    //   1626: ixor
    //   1627: istore #19
    //   1629: goto -> 1852
    //   1632: swap
    //   1633: ldc_w -1718501325
    //   1636: ldc_w -1070404635
    //   1639: isub
    //   1640: iconst_1
    //   1641: ior
    //   1642: ldc_w 75574037
    //   1645: iand
    //   1646: dup2
    //   1647: if_icmpge -> 1299
    //   1650: pop
    //   1651: dup2
    //   1652: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1657: bipush #69
    //   1659: ixor
    //   1660: dup
    //   1661: ldc_w 65408
    //   1664: iand
    //   1665: bipush #7
    //   1667: ishr
    //   1668: swap
    //   1669: bipush #9
    //   1671: ishl
    //   1672: ior
    //   1673: sipush #157
    //   1676: isub
    //   1677: dup
    //   1678: ldc_w 65520
    //   1681: iand
    //   1682: iconst_4
    //   1683: ishr
    //   1684: swap
    //   1685: bipush #12
    //   1687: ishl
    //   1688: ior
    //   1689: dup
    //   1690: ldc_w 65535
    //   1693: iand
    //   1694: iconst_0
    //   1695: ishr
    //   1696: swap
    //   1697: bipush #16
    //   1699: ishl
    //   1700: ior
    //   1701: i2c
    //   1702: dup
    //   1703: dup2_x2
    //   1704: pop2
    //   1705: dup2_x2
    //   1706: dup2_x1
    //   1707: pop2
    //   1708: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1713: pop
    //   1714: ldc_w 363829560
    //   1717: ldc_w -609449476
    //   1720: dup_x1
    //   1721: iushr
    //   1722: ior
    //   1723: iconst_1
    //   1724: ior
    //   1725: ldc_w 5328897
    //   1728: iand
    //   1729: iadd
    //   1730: swap
    //   1731: goto -> 490
    //   1734: return
    //   1735: ldc_w -903131779
    //   1738: ldc_w 1193837578
    //   1741: dup
    //   1742: iadd
    //   1743: ior
    //   1744: ldc_w 22132290
    //   1747: ior
    //   1748: ldc_w 165279482
    //   1751: iand
    //   1752: istore #19
    //   1754: goto -> 1793
    //   1757: ldc_w 1844021148
    //   1760: ldc_w 341601347
    //   1763: iadd
    //   1764: ldc_w -159659355
    //   1767: ixor
    //   1768: istore #19
    //   1770: goto -> 1793
    //   1773: goto -> 613
    //   1776: goto -> 2163
    //   1779: ldc_w 1033867433
    //   1782: dup
    //   1783: iadd
    //   1784: ldc_w 725194357
    //   1787: ixor
    //   1788: istore #19
    //   1790: goto -> 2342
    //   1793: iload #19
    //   1795: ldc_w 801905442
    //   1798: ixor
    //   1799: ldc_w 113543949
    //   1802: isub
    //   1803: ldc_w 1322146985
    //   1806: iadd
    //   1807: ldc_w 1723766000
    //   1810: isub
    //   1811: ldc_w 496244619
    //   1814: ixor
    //   1815: ldc_w 470940761
    //   1818: iadd
    //   1819: lookupswitch default -> 1734, -830641113 -> 947, 914831848 -> 1734, 1018905832 -> 1773
    //   1852: iload #19
    //   1854: ldc_w 1025023136
    //   1857: iadd
    //   1858: ldc_w 1613225644
    //   1861: iadd
    //   1862: ldc_w 771392815
    //   1865: ixor
    //   1866: ldc_w 1183651082
    //   1869: isub
    //   1870: ldc_w 1273516656
    //   1873: ixor
    //   1874: ldc_w 310513836
    //   1877: isub
    //   1878: lookupswitch default -> 1105, -2037233895 -> 1105, -603852286 -> 1632, -387776508 -> 1403, 670181783 -> 1313
    //   1920: return
    //   1921: ldc_w 1196793825
    //   1924: ldc_w -1117614766
    //   1927: ishr
    //   1928: ldc_w -1166486905
    //   1931: ixor
    //   1932: istore #19
    //   1934: goto -> 2269
    //   1937: iload #19
    //   1939: ldc_w 1149457332
    //   1942: iadd
    //   1943: ldc_w 568723436
    //   1946: iadd
    //   1947: ldc_w 2070786549
    //   1950: iadd
    //   1951: ldc_w 1149177179
    //   1954: iadd
    //   1955: ldc_w 794872216
    //   1958: isub
    //   1959: ldc_w 1689200668
    //   1962: iadd
    //   1963: lookupswitch default -> 965, -968174987 -> 965, 2141634206 -> 402
    //   1988: iload #19
    //   1990: ldc_w 1503654766
    //   1993: isub
    //   1994: ldc_w 1320001173
    //   1997: ixor
    //   1998: ldc_w 645996526
    //   2001: ixor
    //   2002: ldc_w 265565440
    //   2005: ixor
    //   2006: ldc_w 822993149
    //   2009: isub
    //   2010: ldc_w 238620307
    //   2013: isub
    //   2014: lookupswitch default -> 1048, -750659197 -> 727, -664877413 -> 1256, 669139586 -> 1048, 694049021 -> 991
    //   2056: ldc_w 455183278
    //   2059: ldc_w 1735137406
    //   2062: ishl
    //   2063: ldc_w 2077706233
    //   2066: ior
    //   2067: ldc_w -2138115
    //   2070: iand
    //   2071: istore #19
    //   2073: goto -> 2269
    //   2076: astore #4
    //   2078: aload_0
    //   2079: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   2084: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2089: ifeq -> 2163
    //   2092: aload_0
    //   2093: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2098: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2103: ifnull -> 2163
    //   2106: aload_0
    //   2107: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   2112: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   2117: aload #4
    //   2119: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2124: astore #16
    //   2126: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2131: checkcast java/lang/StringBuilder
    //   2134: ldc_w -1055421080
    //   2137: ldc_w -1359180648
    //   2140: dup
    //   2141: ishl
    //   2142: iushr
    //   2143: iconst_0
    //   2144: ior
    //   2145: ldc_w 271057047
    //   2148: iand
    //   2149: ldc_w '⇿駿吀믿믿뇿믿฀꿿믿뇿駿闿맿맿鷿돿ꇿ฀跿뗿駿럿鷿뇿돿䨀฀'
    //   2152: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2157: checkcast java/lang/StringBuilder
    //   2160: goto -> 2184
    //   2163: goto -> 1921
    //   2166: ldc_w -1428330032
    //   2169: istore #19
    //   2171: goto -> 2174
    //   2174: aload_1
    //   2175: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   2180: astore_2
    //   2181: goto -> 1921
    //   2184: swap
    //   2185: ldc_w 1931631543
    //   2188: ldc_w 1169279015
    //   2191: isub
    //   2192: ldc_w 762352524
    //   2195: ixor
    //   2196: dup2
    //   2197: if_icmpge -> 2396
    //   2200: pop
    //   2201: dup2
    //   2202: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2207: dup
    //   2208: ldc_w 65024
    //   2211: iand
    //   2212: bipush #9
    //   2214: ishr
    //   2215: swap
    //   2216: bipush #7
    //   2218: ishl
    //   2219: ior
    //   2220: sipush #130
    //   2223: iadd
    //   2224: bipush #54
    //   2226: ixor
    //   2227: sipush #245
    //   2230: ixor
    //   2231: bipush #42
    //   2233: isub
    //   2234: i2c
    //   2235: dup
    //   2236: dup2_x2
    //   2237: pop2
    //   2238: dup2_x2
    //   2239: dup2_x1
    //   2240: pop2
    //   2241: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2246: pop
    //   2247: ldc_w -323381400
    //   2250: ldc_w -373741106
    //   2253: ldc_w 1153499716
    //   2256: iushr
    //   2257: ishl
    //   2258: iconst_1
    //   2259: ior
    //   2260: ldc_w 198237481
    //   2263: iand
    //   2264: iadd
    //   2265: swap
    //   2266: goto -> 2184
    //   2269: iload #19
    //   2271: ldc_w 1057288905
    //   2274: ixor
    //   2275: ldc_w 175927591
    //   2278: ixor
    //   2279: ldc_w 1052370015
    //   2282: iadd
    //   2283: ldc_w 1728227959
    //   2286: iadd
    //   2287: ldc_w 774197079
    //   2290: isub
    //   2291: ldc_w 1155192571
    //   2294: iadd
    //   2295: lookupswitch default -> 1920, -1960715631 -> 1920, 1265784630 -> 2320
    //   2320: aload_2
    //   2321: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   2326: ifeq -> 2056
    //   2329: aload_2
    //   2330: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2335: checkcast com/google/gson/JsonObject
    //   2338: astore_3
    //   2339: goto -> 3
    //   2342: iload #19
    //   2344: ldc_w 855941018
    //   2347: iadd
    //   2348: ldc_w 1636614459
    //   2351: iadd
    //   2352: ldc_w 1290453350
    //   2355: ixor
    //   2356: ldc_w 1773177182
    //   2359: ixor
    //   2360: ldc_w 776350876
    //   2363: iadd
    //   2364: ldc_w 1451904247
    //   2367: ixor
    //   2368: lookupswitch default -> 1776, -1501380457 -> 1776, -40373898 -> 772
    //   2396: pop2
    //   2397: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2402: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   2407: aload #16
    //   2409: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   2414: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2419: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2561;
    //   2424: iconst_0
    //   2425: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   2430: goto -> 2163
    // Exception table:
    //   from	to	target	type
    //   3	405	2076	java/lang/Exception
    //   422	1735	2076	java/lang/Exception
    //   1757	1779	2076	java/lang/Exception
  }
  
  public void jzv(class_1707 paramclass_1707) {
    // Byte code:
    //   0: goto -> 732
    //   3: ldc_w 772104240
    //   6: ldc_w -2116399684
    //   9: iushr
    //   10: ldc_w 501857592
    //   13: ior
    //   14: ldc_w 535690621
    //   17: iand
    //   18: istore #9
    //   20: goto -> 1366
    //   23: ldc_w -2114936895
    //   26: dup
    //   27: isub
    //   28: ldc_w -126149694
    //   31: ixor
    //   32: istore #9
    //   34: goto -> 1295
    //   37: ldc_w -315553890
    //   40: ldc_w 348672591
    //   43: dup
    //   44: isub
    //   45: iand
    //   46: ldc_w -777192905
    //   49: ixor
    //   50: istore #9
    //   52: goto -> 421
    //   55: ldc_w 1257770228
    //   58: dup
    //   59: ishr
    //   60: ldc_w 584017794
    //   63: ixor
    //   64: istore #9
    //   66: goto -> 785
    //   69: ldc_w -1654085365
    //   72: ldc_w 640790554
    //   75: dup
    //   76: ishr
    //   77: imul
    //   78: ldc_w -882059599
    //   81: ixor
    //   82: istore #9
    //   84: goto -> 785
    //   87: swap
    //   88: ldc_w 1295637017
    //   91: dup
    //   92: ior
    //   93: ldc_w 1295637014
    //   96: ixor
    //   97: dup2
    //   98: if_icmpge -> 1113
    //   101: pop
    //   102: dup2
    //   103: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   108: sipush #192
    //   111: ixor
    //   112: dup
    //   113: ldc_w 65532
    //   116: iand
    //   117: iconst_2
    //   118: ishr
    //   119: swap
    //   120: bipush #14
    //   122: ishl
    //   123: ior
    //   124: sipush #159
    //   127: isub
    //   128: dup
    //   129: ldc_w 63488
    //   132: iand
    //   133: bipush #11
    //   135: ishr
    //   136: swap
    //   137: iconst_5
    //   138: ishl
    //   139: ior
    //   140: bipush #89
    //   142: iadd
    //   143: i2c
    //   144: dup
    //   145: dup2_x2
    //   146: pop2
    //   147: dup2_x2
    //   148: dup2_x1
    //   149: pop2
    //   150: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   155: pop
    //   156: ldc_w -363903185
    //   159: ldc_w -1633809905
    //   162: ldc_w 1959200309
    //   165: imul
    //   166: ishr
    //   167: iconst_1
    //   168: ior
    //   169: iconst_1
    //   170: iand
    //   171: iadd
    //   172: swap
    //   173: goto -> 87
    //   176: goto -> 1013
    //   179: aload #4
    //   181: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   186: ifeq -> 3
    //   189: aload #4
    //   191: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   196: checkcast net/minecraft/class_2561
    //   199: astore #5
    //   201: aload #5
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   208: astore #6
    //   210: aload #6
    //   212: ldc_w -812435925
    //   215: dup
    //   216: isub
    //   217: iconst_0
    //   218: ior
    //   219: ldc_w -818666024
    //   222: iand
    //   223: ldc_w '䊻芽䊽芽ꊾ抿抾ɀʵ芺ʾ䊿抿芽抽'
    //   226: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   231: checkcast java/lang/StringBuilder
    //   234: goto -> 87
    //   237: swap
    //   238: ldc_w 1333356196
    //   241: dup
    //   242: ishr
    //   243: ldc_w 83334767
    //   246: ixor
    //   247: dup2
    //   248: if_icmpge -> 1420
    //   251: pop
    //   252: dup2
    //   253: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   258: bipush #46
    //   260: isub
    //   261: sipush #158
    //   264: ixor
    //   265: dup
    //   266: ldc_w 65504
    //   269: iand
    //   270: iconst_5
    //   271: ishr
    //   272: swap
    //   273: bipush #11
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
    //   290: ldc 65528
    //   292: iand
    //   293: iconst_3
    //   294: ishr
    //   295: swap
    //   296: bipush #13
    //   298: ishl
    //   299: ior
    //   300: i2c
    //   301: dup
    //   302: dup2_x2
    //   303: pop2
    //   304: dup2_x2
    //   305: dup2_x1
    //   306: pop2
    //   307: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   312: pop
    //   313: ldc_w 542740663
    //   316: ldc_w -1839056453
    //   319: ior
    //   320: iconst_0
    //   321: ior
    //   322: ldc_w 142869057
    //   325: iand
    //   326: iadd
    //   327: swap
    //   328: goto -> 928
    //   331: ldc_w -2122616305
    //   334: ldc_w 1426523798
    //   337: ishl
    //   338: ldc_w 109673773
    //   341: ior
    //   342: ldc_w 1324351295
    //   345: iand
    //   346: istore #9
    //   348: goto -> 421
    //   351: aload_0
    //   352: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   357: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   362: aload_0
    //   363: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   368: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   373: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   378: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   383: bipush #47
    //   385: iconst_1
    //   386: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   391: aload_0
    //   392: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   397: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   402: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   407: aload_0
    //   408: iconst_5
    //   409: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   414: return
    //   415: iinc #4, 1
    //   418: goto -> 37
    //   421: iload #9
    //   423: ldc_w 1241603107
    //   426: isub
    //   427: ldc_w 1395540698
    //   430: iadd
    //   431: ldc_w 1235881735
    //   434: isub
    //   435: ldc_w 763039815
    //   438: iadd
    //   439: ldc_w 315355408
    //   442: isub
    //   443: ldc_w 861914658
    //   446: iadd
    //   447: lookupswitch default -> 645, -830871246 -> 488, -549537984 -> 645, -46257814 -> 1365, 341522998 -> 852
    //   488: aload_0
    //   489: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   494: ifeq -> 331
    //   497: aload_0
    //   498: iconst_0
    //   499: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   504: aload_0
    //   505: ldc_w ''
    //   508: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   513: aload_0
    //   514: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   519: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   524: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   529: goto -> 1069
    //   532: aload_0
    //   533: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   538: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   543: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   548: aload_0
    //   549: iconst_1
    //   550: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   555: aload_0
    //   556: bipush #60
    //   558: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   563: aload_0
    //   564: iconst_0
    //   565: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   570: aload_0
    //   571: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   576: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   581: ifeq -> 1093
    //   584: aload #5
    //   586: <illegal opcode> JNT : ()Lnet/minecraft/class_1792$class_9635;
    //   591: aload_0
    //   592: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   597: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   602: <illegal opcode> JNT : ()Lnet/minecraft/class_1836$class_1837;
    //   607: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   612: astore #6
    //   614: aload_0
    //   615: aload #6
    //   617: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   622: dstore #7
    //   624: aload_0
    //   625: aload #5
    //   627: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   632: dload #7
    //   634: ldc_w ''
    //   637: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DLjava/lang/Object;)V
    //   642: goto -> 1093
    //   645: iload #4
    //   647: bipush #44
    //   649: if_icmpge -> 1532
    //   652: aload_1
    //   653: iload #4
    //   655: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   660: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   665: astore #5
    //   667: aload_0
    //   668: aload #5
    //   670: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   675: ifeq -> 55
    //   678: goto -> 1053
    //   681: iload #9
    //   683: ldc_w 1164236339
    //   686: ixor
    //   687: ldc_w 604273604
    //   690: ixor
    //   691: ldc_w 825831164
    //   694: ixor
    //   695: ldc_w 1992332884
    //   698: iadd
    //   699: ldc_w 167964570
    //   702: ixor
    //   703: ldc_w 216620688
    //   706: iadd
    //   707: lookupswitch default -> 1348, -1856854209 -> 970, 1610224111 -> 1348
    //   732: ldc_w 336857711
    //   735: istore #9
    //   737: goto -> 1178
    //   740: iconst_0
    //   741: istore #4
    //   743: goto -> 37
    //   746: aload_2
    //   747: <illegal opcode> JNT : ()Lnet/minecraft/class_1792$class_9635;
    //   752: aload_0
    //   753: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   758: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   763: <illegal opcode> JNT : ()Lnet/minecraft/class_1836$class_1837;
    //   768: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   773: astore_3
    //   774: aload_3
    //   775: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   780: astore #4
    //   782: goto -> 1013
    //   785: iload #9
    //   787: ldc_w 1844387790
    //   790: iadd
    //   791: ldc_w 1057933585
    //   794: isub
    //   795: ldc_w 1444099197
    //   798: iadd
    //   799: ldc_w 1352130749
    //   802: isub
    //   803: ldc_w 494644509
    //   806: ixor
    //   807: ldc_w 914759325
    //   810: ixor
    //   811: lookupswitch default -> 415, -414116115 -> 415, 427819363 -> 1214, 1407279567 -> 945, 2094448170 -> 1434
    //   852: aload_0
    //   853: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   858: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   863: aload_0
    //   864: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   869: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   874: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   879: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   884: bipush #49
    //   886: iconst_1
    //   887: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   892: aload_0
    //   893: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   898: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   903: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   908: aload_0
    //   909: aload_0
    //   910: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   915: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   920: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   925: goto -> 1069
    //   928: ldc_w -1845850454
    //   931: dup
    //   932: dup2
    //   933: ior
    //   934: isub
    //   935: iadd
    //   936: ldc_w 1608739751
    //   939: ixor
    //   940: istore #9
    //   942: goto -> 1295
    //   945: aload_0
    //   946: iconst_1
    //   947: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   952: aload_0
    //   953: aload_0
    //   954: <illegal opcode> JNT : (Ljava/lang/Object;)Ldc;
    //   959: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   964: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   969: return
    //   970: pop2
    //   971: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   976: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   981: ifne -> 351
    //   984: aload #6
    //   986: ldc_w 1194856977
    //   989: ldc_w 909514191
    //   992: ixor
    //   993: iconst_0
    //   994: ior
    //   995: ldc_w -1902063616
    //   998: iand
    //   999: ldc_w '΃ɳɣ̳ȣ'
    //   1002: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1007: checkcast java/lang/StringBuilder
    //   1010: goto -> 23
    //   1013: ldc_w -1287146460
    //   1016: ldc_w 370572652
    //   1019: ishr
    //   1020: ldc_w 541918977
    //   1023: ior
    //   1024: ldc_w 779980709
    //   1027: iand
    //   1028: istore #9
    //   1030: goto -> 1366
    //   1033: ldc_w -36488952
    //   1036: ldc_w -700852646
    //   1039: isub
    //   1040: ldc_w -1878506158
    //   1043: ior
    //   1044: ldc_w -227785350
    //   1047: iand
    //   1048: istore #9
    //   1050: goto -> 681
    //   1053: ldc_w -34580384
    //   1056: ldc_w -1674428889
    //   1059: iand
    //   1060: ldc_w 73458384
    //   1063: ixor
    //   1064: istore #9
    //   1066: goto -> 785
    //   1069: ldc_w 355420416
    //   1072: ldc_w 1112546670
    //   1075: ldc_w 1834788497
    //   1078: isub
    //   1079: imul
    //   1080: ldc_w -276010911
    //   1083: ior
    //   1084: ldc_w -5476759
    //   1087: iand
    //   1088: istore #9
    //   1090: goto -> 421
    //   1093: ldc_w 1463757636
    //   1096: ldc_w -1217141173
    //   1099: ior
    //   1100: ldc_w -33423258
    //   1103: ior
    //   1104: ldc_w -31324042
    //   1107: iand
    //   1108: istore #9
    //   1110: goto -> 785
    //   1113: pop2
    //   1114: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1119: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1124: ifeq -> 176
    //   1127: aload #5
    //   1129: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2583;
    //   1134: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1139: astore #7
    //   1141: aload #7
    //   1143: ldc_w 2113233684
    //   1146: ldc_w 2030315898
    //   1149: imul
    //   1150: iconst_0
    //   1151: ior
    //   1152: ldc_w -2084569052
    //   1155: iand
    //   1156: ldc_w 'Á⃁肾ꃀ'
    //   1159: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1164: checkcast java/lang/StringBuilder
    //   1167: goto -> 928
    //   1170: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   1175: goto -> 532
    //   1178: aload_1
    //   1179: bipush #47
    //   1181: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   1186: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   1191: astore_2
    //   1192: aload_2
    //   1193: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   1198: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1203: ifeq -> 746
    //   1206: aload_0
    //   1207: iconst_2
    //   1208: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   1213: return
    //   1214: return
    //   1215: swap
    //   1216: ldc_w -1387912986
    //   1219: ldc_w 1780972293
    //   1222: ishr
    //   1223: ldc_w -43372286
    //   1226: ixor
    //   1227: dup2
    //   1228: if_icmpge -> 1033
    //   1231: pop
    //   1232: dup2
    //   1233: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1238: sipush #163
    //   1241: isub
    //   1242: iconst_0
    //   1243: isub
    //   1244: bipush #48
    //   1246: ixor
    //   1247: dup
    //   1248: ldc_w 65520
    //   1251: iand
    //   1252: iconst_4
    //   1253: ishr
    //   1254: swap
    //   1255: bipush #12
    //   1257: ishl
    //   1258: ior
    //   1259: bipush #74
    //   1261: iadd
    //   1262: i2c
    //   1263: dup
    //   1264: dup2_x2
    //   1265: pop2
    //   1266: dup2_x2
    //   1267: dup2_x1
    //   1268: pop2
    //   1269: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1274: pop
    //   1275: ldc_w 1440422413
    //   1278: ldc_w 1020890693
    //   1281: ldc_w -709014062
    //   1284: ishl
    //   1285: ixor
    //   1286: ldc_w 1825511948
    //   1289: ixor
    //   1290: iadd
    //   1291: swap
    //   1292: goto -> 23
    //   1295: iload #9
    //   1297: ldc_w 4363382
    //   1300: ixor
    //   1301: ldc_w 1595554221
    //   1304: ixor
    //   1305: ldc_w 72937746
    //   1308: ixor
    //   1309: ldc_w 1127674070
    //   1312: isub
    //   1313: ldc_w 382161231
    //   1316: isub
    //   1317: ldc_w 1628566132
    //   1320: iadd
    //   1321: lookupswitch default -> 237, -1674745325 -> 237, -1433471142 -> 1215
    //   1348: pop2
    //   1349: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1354: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1359: ifeq -> 176
    //   1362: goto -> 351
    //   1365: return
    //   1366: iload #9
    //   1368: ldc_w 150325059
    //   1371: iadd
    //   1372: ldc_w 208909943
    //   1375: ixor
    //   1376: ldc_w 970978231
    //   1379: iadd
    //   1380: ldc_w 1758348113
    //   1383: isub
    //   1384: ldc_w 1096644055
    //   1387: ixor
    //   1388: ldc_w 63657485
    //   1391: ixor
    //   1392: lookupswitch default -> 179, -1188314712 -> 740, 1317342115 -> 179
    //   1420: ldc_w 1468552326
    //   1423: dup
    //   1424: iushr
    //   1425: ldc_w 1185723064
    //   1428: ixor
    //   1429: istore #9
    //   1431: goto -> 681
    //   1434: aload #5
    //   1436: aload_0
    //   1437: <illegal opcode> JNT : (Ljava/lang/Object;)Lmo;
    //   1442: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   1447: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1452: ifeq -> 1053
    //   1455: aload_0
    //   1456: aload #5
    //   1458: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1463: ifeq -> 1053
    //   1466: aload_0
    //   1467: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1472: ifeq -> 69
    //   1475: aload_0
    //   1476: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1481: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   1486: aload_0
    //   1487: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1492: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1497: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   1502: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   1507: iload #4
    //   1509: iconst_1
    //   1510: aload_0
    //   1511: <illegal opcode> JNT : (Ljava/lang/Object;)Lgr;
    //   1516: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1521: ifeq -> 1170
    //   1524: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   1529: goto -> 532
    //   1532: ldc_w -1601810787
    //   1535: ldc_w -844120703
    //   1538: iushr
    //   1539: ldc_w -2136463327
    //   1542: ior
    //   1543: ldc_w -907514711
    //   1546: iand
    //   1547: istore #9
    //   1549: goto -> 421
  }
  
  public void bu(class_1707 paramclass_1707) {
    // Byte code:
    //   0: goto -> 124
    //   3: return
    //   4: iload #6
    //   6: ldc_w 1745658370
    //   9: iadd
    //   10: ldc_w 1376245603
    //   13: isub
    //   14: ldc_w 1733210156
    //   17: ixor
    //   18: ldc_w 1184702044
    //   21: ixor
    //   22: ldc_w 1081757403
    //   25: isub
    //   26: ldc_w 774441143
    //   29: ixor
    //   30: lookupswitch default -> 3, 554027848 -> 191, 719577476 -> 150, 1016131983 -> 358, 1338639035 -> 3
    //   72: aload_1
    //   73: bipush #13
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1735;
    //   80: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1799;
    //   85: astore_2
    //   86: aload_0
    //   87: aload_2
    //   88: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   93: ifeq -> 336
    //   96: aload_0
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   102: ifeq -> 132
    //   105: aload_0
    //   106: iconst_0
    //   107: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   112: aload_0
    //   113: ldc_w ''
    //   116: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   121: goto -> 132
    //   124: ldc_w -682241417
    //   127: istore #6
    //   129: goto -> 72
    //   132: ldc_w -1748942784
    //   135: dup
    //   136: ldc_w -277965493
    //   139: iadd
    //   140: iadd
    //   141: ldc_w 1348525588
    //   144: ixor
    //   145: istore #6
    //   147: goto -> 4
    //   150: aload_0
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   156: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   161: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   166: aload_0
    //   167: bipush #10
    //   169: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   174: return
    //   175: ldc_w -1889914197
    //   178: ldc_w -1735411092
    //   181: iushr
    //   182: ldc_w 1837293147
    //   185: ixor
    //   186: istore #6
    //   188: goto -> 4
    //   191: aload_0
    //   192: aload_2
    //   193: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   198: ifeq -> 322
    //   201: aload_0
    //   202: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   207: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_636;
    //   212: aload_0
    //   213: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   218: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   223: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1703;
    //   228: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   233: bipush #15
    //   235: iconst_1
    //   236: <illegal opcode> JNT : ()Lnet/minecraft/class_1713;
    //   241: aload_0
    //   242: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   247: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   252: <illegal opcode> JNT : (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;)V
    //   257: aload_0
    //   258: bipush #20
    //   260: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   265: aload_2
    //   266: <illegal opcode> JNT : ()Lnet/minecraft/class_1792$class_9635;
    //   271: aload_0
    //   272: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   277: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   282: <illegal opcode> JNT : ()Lnet/minecraft/class_1836$class_1837;
    //   287: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   292: astore_3
    //   293: aload_0
    //   294: aload_3
    //   295: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   300: dstore #4
    //   302: aload_0
    //   303: aload_2
    //   304: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   309: dload #4
    //   311: ldc_w ''
    //   314: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;DLjava/lang/Object;)V
    //   319: goto -> 322
    //   322: ldc_w -2005888859
    //   325: dup
    //   326: iadd
    //   327: ldc_w 1275214478
    //   330: ixor
    //   331: istore #6
    //   333: goto -> 4
    //   336: ldc_w 1727015154
    //   339: dup
    //   340: ldc_w 1367743372
    //   343: isub
    //   344: iand
    //   345: ldc_w 1479537161
    //   348: ior
    //   349: ldc_w 1518335755
    //   352: iand
    //   353: istore #6
    //   355: goto -> 4
    //   358: aload_0
    //   359: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   364: ifeq -> 175
    //   367: aload_0
    //   368: iconst_0
    //   369: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   374: aload_0
    //   375: ldc_w ''
    //   378: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   383: goto -> 175
  }
  
  public double qk(List paramList) {
    // Byte code:
    //   0: goto -> 95
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: iconst_2
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/util/regex/Pattern;
    //   15: astore #6
    //   17: aload #6
    //   19: aload #5
    //   21: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/regex/Matcher;
    //   26: astore #7
    //   28: aload #7
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   35: ifeq -> 113
    //   38: aload #7
    //   40: iconst_1
    //   41: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/String;
    //   46: astore #8
    //   48: aload #7
    //   50: iconst_2
    //   51: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/String;
    //   56: ifnull -> 744
    //   59: aload #7
    //   61: iconst_2
    //   62: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/String;
    //   67: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   72: goto -> 205
    //   75: ldc_w 1312617473
    //   78: ldc_w 688392153
    //   81: iand
    //   82: ldc_w 1461049080
    //   85: ior
    //   86: ldc_w 1469570812
    //   89: iand
    //   90: istore #12
    //   92: goto -> 520
    //   95: ldc_w -870863627
    //   98: istore #12
    //   100: goto -> 433
    //   103: aload_1
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   109: astore_2
    //   110: goto -> 300
    //   113: goto -> 300
    //   116: swap
    //   117: ldc_w 1565199832
    //   120: dup
    //   121: swap
    //   122: imul
    //   123: ldc_w 223323735
    //   126: ixor
    //   127: dup2
    //   128: if_icmpge -> 914
    //   131: pop
    //   132: dup2
    //   133: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   138: dup
    //   139: iconst_0
    //   140: iand
    //   141: bipush #16
    //   143: ishr
    //   144: swap
    //   145: iconst_0
    //   146: ishl
    //   147: ior
    //   148: dup
    //   149: iconst_0
    //   150: iand
    //   151: bipush #16
    //   153: ishr
    //   154: swap
    //   155: iconst_0
    //   156: ishl
    //   157: ior
    //   158: sipush #167
    //   161: isub
    //   162: dup
    //   163: iconst_0
    //   164: iand
    //   165: bipush #16
    //   167: ishr
    //   168: swap
    //   169: iconst_0
    //   170: ishl
    //   171: ior
    //   172: sipush #204
    //   175: isub
    //   176: i2c
    //   177: dup
    //   178: dup2_x2
    //   179: pop2
    //   180: dup2_x2
    //   181: dup2_x1
    //   182: pop2
    //   183: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   188: pop
    //   189: ldc_w 2096807526
    //   192: ldc_w -1175274321
    //   195: iushr
    //   196: ldc_w 63988
    //   199: ixor
    //   200: iadd
    //   201: swap
    //   202: goto -> 449
    //   205: astore #9
    //   207: aload #8
    //   209: aload #9
    //   211: astore #11
    //   213: astore #10
    //   215: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   220: checkcast java/lang/StringBuilder
    //   223: aload #10
    //   225: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   230: aload #11
    //   232: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   237: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   242: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   247: dreturn
    //   248: iload #12
    //   250: ldc_w 493074109
    //   253: ixor
    //   254: ldc_w 1679296950
    //   257: isub
    //   258: ldc_w 1062443150
    //   261: iadd
    //   262: ldc_w 1466733533
    //   265: ixor
    //   266: ldc_w 1282575259
    //   269: ixor
    //   270: ldc_w 211294159
    //   273: isub
    //   274: lookupswitch default -> 736, -1512446161 -> 316, 115188351 -> 736
    //   300: ldc_w 1249202591
    //   303: ldc_w -1615921353
    //   306: imul
    //   307: ldc_w -977007756
    //   310: ixor
    //   311: istore #12
    //   313: goto -> 248
    //   316: aload_2
    //   317: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   322: ifeq -> 374
    //   325: aload_2
    //   326: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   331: checkcast net/minecraft/class_2561
    //   334: astore_3
    //   335: aload_3
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   341: astore #4
    //   343: aload #4
    //   345: ldc_w 258904172
    //   348: ldc_w 770512248
    //   351: ldc_w 211724251
    //   354: isub
    //   355: ior
    //   356: ldc_w 795803133
    //   359: ixor
    //   360: ldc_w 'ƛƲǜƜơƝǣǥǜǖǘǏǦƝƭǏǦƝǏƗƲơƝ'
    //   363: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   368: checkcast java/lang/StringBuilder
    //   371: goto -> 449
    //   374: ldc_w -1092892966
    //   377: ldc_w 1511633870
    //   380: imul
    //   381: ldc_w 1618859233
    //   384: ixor
    //   385: istore #12
    //   387: goto -> 248
    //   390: aload #4
    //   392: ldc_w 1612858835
    //   395: ldc_w 527959869
    //   398: ishl
    //   399: ldc_w 1610612736
    //   402: ixor
    //   403: ldc_w 'òÝＥì'
    //   406: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   411: checkcast java/lang/StringBuilder
    //   414: goto -> 816
    //   417: ldc_w -1093195085
    //   420: ldc_w -1529591152
    //   423: ixor
    //   424: ldc_w 1327895664
    //   427: ixor
    //   428: istore #12
    //   430: goto -> 520
    //   433: aload_1
    //   434: ifnull -> 75
    //   437: aload_1
    //   438: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   443: ifeq -> 417
    //   446: goto -> 75
    //   449: ldc_w 784628040
    //   452: ldc_w -873809713
    //   455: isub
    //   456: ldc_w 327032070
    //   459: ior
    //   460: ldc_w -679592698
    //   463: iand
    //   464: istore #12
    //   466: goto -> 684
    //   469: iload #12
    //   471: ldc_w 87868064
    //   474: iadd
    //   475: ldc_w 1351041340
    //   478: ixor
    //   479: ldc_w 1361565189
    //   482: isub
    //   483: ldc_w 1256022297
    //   486: isub
    //   487: ldc_w 211829981
    //   490: isub
    //   491: ldc_w 699091090
    //   494: iadd
    //   495: lookupswitch default -> 572, -1923879560 -> 770, -1788169763 -> 572
    //   520: iload #12
    //   522: ldc_w 945159693
    //   525: ixor
    //   526: ldc_w 529311551
    //   529: ixor
    //   530: ldc_w 2140462416
    //   533: ixor
    //   534: ldc_w 1488980385
    //   537: isub
    //   538: ldc_w 856639250
    //   541: iadd
    //   542: ldc_w 1499133409
    //   545: iadd
    //   546: lookupswitch default -> 740, 1091773315 -> 103, 1124238828 -> 740
    //   572: pop2
    //   573: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   578: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   583: ifne -> 390
    //   586: goto -> 300
    //   589: swap
    //   590: ldc_w 1352704113
    //   593: ldc_w -1104922611
    //   596: imul
    //   597: iconst_4
    //   598: ior
    //   599: ldc_w 344465924
    //   602: iand
    //   603: dup2
    //   604: if_icmpge -> 750
    //   607: pop
    //   608: dup2
    //   609: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   614: dup
    //   615: iconst_0
    //   616: iand
    //   617: bipush #16
    //   619: ishr
    //   620: swap
    //   621: iconst_0
    //   622: ishl
    //   623: ior
    //   624: sipush #221
    //   627: ixor
    //   628: bipush #44
    //   630: iadd
    //   631: dup
    //   632: iconst_0
    //   633: iand
    //   634: bipush #16
    //   636: ishr
    //   637: swap
    //   638: iconst_0
    //   639: ishl
    //   640: ior
    //   641: dup
    //   642: iconst_0
    //   643: iand
    //   644: bipush #16
    //   646: ishr
    //   647: swap
    //   648: iconst_0
    //   649: ishl
    //   650: ior
    //   651: i2c
    //   652: dup
    //   653: dup2_x2
    //   654: pop2
    //   655: dup2_x2
    //   656: dup2_x1
    //   657: pop2
    //   658: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   663: pop
    //   664: ldc_w -333647216
    //   667: ldc_w 1170434765
    //   670: dup
    //   671: ishr
    //   672: iushr
    //   673: iconst_1
    //   674: ior
    //   675: ldc_w -1406110973
    //   678: iand
    //   679: iadd
    //   680: swap
    //   681: goto -> 816
    //   684: iload #12
    //   686: ldc_w 737932325
    //   689: isub
    //   690: ldc_w 1875116373
    //   693: isub
    //   694: ldc_w 1924398791
    //   697: ixor
    //   698: ldc_w 873526353
    //   701: isub
    //   702: ldc_w 985774452
    //   705: iadd
    //   706: ldc_w 1956430794
    //   709: ixor
    //   710: lookupswitch default -> 589, -2012087982 -> 589, -1088266844 -> 116
    //   736: ldc2_w -1.0
    //   739: dreturn
    //   740: ldc2_w -1.0
    //   743: dreturn
    //   744: ldc_w ''
    //   747: goto -> 205
    //   750: ldc_w -1562587312
    //   753: ldc_w 548995120
    //   756: ior
    //   757: ldc_w 1426593053
    //   760: ior
    //   761: ldc_w 1603051453
    //   764: iand
    //   765: istore #12
    //   767: goto -> 469
    //   770: pop2
    //   771: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   776: ldc_w ''
    //   779: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;
    //   784: astore #5
    //   786: ldc_w 981071530
    //   789: ldc_w 73513300
    //   792: dup2
    //   793: ishr
    //   794: ishr
    //   795: imul
    //   796: iconst_0
    //   797: ior
    //   798: ldc_w 1212975683
    //   801: iand
    //   802: ldc_w 'ﮕﳉﱥﲅﱡﮉﮕﳙ﵍ﱥﴝﳉﱥﲅﱡﮉﮑﳙﮑﱥ︩ﮍﮕﳉﴉﲡﳭﳅﱡﮑﳙ'
    //   805: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   810: checkcast java/lang/StringBuilder
    //   813: goto -> 836
    //   816: ldc_w -1755684528
    //   819: ldc_w 1984109326
    //   822: ixor
    //   823: ldc_w 589725992
    //   826: ior
    //   827: ldc_w 938444205
    //   830: iand
    //   831: istore #12
    //   833: goto -> 684
    //   836: swap
    //   837: ldc_w 1092238171
    //   840: dup
    //   841: ishl
    //   842: bipush #31
    //   844: ior
    //   845: ldc_w 662909823
    //   848: iand
    //   849: dup2
    //   850: if_icmpge -> 3
    //   853: pop
    //   854: dup2
    //   855: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   860: sipush #170
    //   863: iadd
    //   864: dup
    //   865: ldc_w 65532
    //   868: iand
    //   869: iconst_2
    //   870: ishr
    //   871: swap
    //   872: bipush #14
    //   874: ishl
    //   875: ior
    //   876: bipush #51
    //   878: ixor
    //   879: sipush #169
    //   882: iadd
    //   883: bipush #67
    //   885: iadd
    //   886: i2c
    //   887: dup
    //   888: dup2_x2
    //   889: pop2
    //   890: dup2_x2
    //   891: dup2_x1
    //   892: pop2
    //   893: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   898: pop
    //   899: ldc_w 254872842
    //   902: dup
    //   903: swap
    //   904: iadd
    //   905: ldc_w 509745685
    //   908: ixor
    //   909: iadd
    //   910: swap
    //   911: goto -> 836
    //   914: ldc_w 2062746692
    //   917: dup
    //   918: ior
    //   919: ldc_w 1163257246
    //   922: ixor
    //   923: istore #12
    //   925: goto -> 469
  }
  
  public boolean tic(class_1799 paramclass_1799) {
    // Byte code:
    //   0: goto -> 1003
    //   3: pop2
    //   4: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   9: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2561;
    //   14: iconst_1
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   20: goto -> 347
    //   23: ldc_w -168440214
    //   26: ldc_w 798625147
    //   29: ior
    //   30: ldc_w -27032345
    //   33: ixor
    //   34: istore #10
    //   36: goto -> 62
    //   39: ldc_w 690593435
    //   42: ldc_w 1391462628
    //   45: ldc_w -1834482393
    //   48: ishl
    //   49: iand
    //   50: ldc_w 391962554
    //   53: ixor
    //   54: istore #10
    //   56: goto -> 615
    //   59: goto -> 1308
    //   62: iload #10
    //   64: ldc_w 1500869296
    //   67: iadd
    //   68: ldc_w 1955017754
    //   71: ixor
    //   72: ldc_w 574421781
    //   75: isub
    //   76: ldc_w 1255010824
    //   79: ixor
    //   80: ldc_w 1998987962
    //   83: iadd
    //   84: ldc_w 466936236
    //   87: ixor
    //   88: lookupswitch default -> 968, -1769017885 -> 968, -1519500881 -> 701, -1173450212 -> 492, 1418309584 -> 883
    //   132: ldc_w -1597999936
    //   135: ldc_w 233331219
    //   138: iand
    //   139: ldc_w 3867910
    //   142: ior
    //   143: ldc_w 1786768694
    //   146: iand
    //   147: istore #10
    //   149: goto -> 615
    //   152: iload #10
    //   154: ldc_w 463077880
    //   157: iadd
    //   158: ldc_w 1211532946
    //   161: iadd
    //   162: ldc_w 1067183836
    //   165: iadd
    //   166: ldc_w 1485213688
    //   169: ixor
    //   170: ldc_w 1110014623
    //   173: ixor
    //   174: ldc_w 1351762554
    //   177: isub
    //   178: lookupswitch default -> 532, -1758828669 -> 532, 1951146189 -> 59
    //   204: iload #10
    //   206: ldc_w 820688288
    //   209: ixor
    //   210: ldc_w 549401590
    //   213: ixor
    //   214: ldc_w 754635481
    //   217: iadd
    //   218: ldc_w 1979274678
    //   221: isub
    //   222: ldc_w 1271799565
    //   225: ixor
    //   226: ldc_w 11991192
    //   229: iadd
    //   230: lookupswitch default -> 860, 1193151913 -> 860, 1732450420 -> 3
    //   256: dload_3
    //   257: dload #5
    //   259: dcmpg
    //   260: ifgt -> 39
    //   263: iconst_1
    //   264: goto -> 1071
    //   267: iload #7
    //   269: aload_2
    //   270: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   275: iconst_1
    //   276: isub
    //   277: if_icmpge -> 132
    //   280: <illegal opcode> JNT : ()Ljava/io/PrintStream;
    //   285: iload #7
    //   287: aload_2
    //   288: iload #7
    //   290: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/Object;
    //   295: checkcast net/minecraft/class_2561
    //   298: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   303: astore #9
    //   305: istore #8
    //   307: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   312: checkcast java/lang/StringBuilder
    //   315: iload #8
    //   317: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   322: ldc_w -1654357222
    //   325: dup
    //   326: iadd
    //   327: iconst_0
    //   328: ior
    //   329: ldc_w 83937673
    //   332: iand
    //   333: ldc_w ''
    //   336: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   341: checkcast java/lang/StringBuilder
    //   344: goto -> 1214
    //   347: ldc_w 2074983814
    //   350: ldc_w -1808561038
    //   353: iadd
    //   354: ldc_w -372456853
    //   357: ixor
    //   358: istore #10
    //   360: goto -> 615
    //   363: aload_0
    //   364: iconst_0
    //   365: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   370: iconst_0
    //   371: ireturn
    //   372: ldc_w -1257163810
    //   375: ldc_w -1952706052
    //   378: imul
    //   379: ldc_w 990190258
    //   382: ior
    //   383: ldc_w 2068266747
    //   386: iand
    //   387: istore #10
    //   389: goto -> 152
    //   392: pop2
    //   393: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   398: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   403: aload #9
    //   405: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   410: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   415: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   420: iinc #7, 1
    //   423: goto -> 267
    //   426: ldc_w 1827102360
    //   429: dup
    //   430: ixor
    //   431: ldc_w -1018824835
    //   434: ixor
    //   435: istore #10
    //   437: goto -> 615
    //   440: ldc_w -1817485376
    //   443: dup
    //   444: iadd
    //   445: ldc_w 1645281784
    //   448: ior
    //   449: ldc_w 2115831294
    //   452: iand
    //   453: istore #10
    //   455: goto -> 204
    //   458: ldc_w -60303308
    //   461: dup
    //   462: imul
    //   463: ldc_w 1453178943
    //   466: ixor
    //   467: istore #10
    //   469: goto -> 204
    //   472: ldc_w -1232307619
    //   475: ldc_w 1669061644
    //   478: ishl
    //   479: ldc_w 470562980
    //   482: ior
    //   483: ldc_w 1007435245
    //   486: iand
    //   487: istore #10
    //   489: goto -> 615
    //   492: aload_0
    //   493: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   498: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   503: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   508: astore_2
    //   509: goto -> 1194
    //   512: aload_0
    //   513: <illegal opcode> JNT : (Ljava/lang/Object;)Lem;
    //   518: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Set;
    //   523: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Iterator;
    //   528: astore_2
    //   529: goto -> 1308
    //   532: goto -> 1194
    //   535: swap
    //   536: ldc_w 1140351191
    //   539: ldc_w -1951358553
    //   542: ishr
    //   543: ldc_w 8909019
    //   546: ixor
    //   547: dup2
    //   548: if_icmpge -> 458
    //   551: pop
    //   552: dup2
    //   553: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   558: bipush #111
    //   560: isub
    //   561: bipush #66
    //   563: ixor
    //   564: bipush #67
    //   566: iadd
    //   567: sipush #218
    //   570: ixor
    //   571: dup
    //   572: ldc_w 64512
    //   575: iand
    //   576: bipush #10
    //   578: ishr
    //   579: swap
    //   580: bipush #6
    //   582: ishl
    //   583: ior
    //   584: i2c
    //   585: dup
    //   586: dup2_x2
    //   587: pop2
    //   588: dup2_x2
    //   589: dup2_x1
    //   590: pop2
    //   591: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   596: pop
    //   597: ldc_w -1060301152
    //   600: ldc_w 2030642365
    //   603: iand
    //   604: iconst_1
    //   605: ior
    //   606: ldc_w 521599325
    //   609: iand
    //   610: iadd
    //   611: swap
    //   612: goto -> 844
    //   615: iload #10
    //   617: ldc_w 317477407
    //   620: ixor
    //   621: ldc_w 1708880354
    //   624: ixor
    //   625: ldc_w 836626532
    //   628: ixor
    //   629: ldc_w 1324099105
    //   632: ixor
    //   633: ldc_w 1795673465
    //   636: isub
    //   637: ldc_w 1051219768
    //   640: iadd
    //   641: lookupswitch default -> 1011, -1629248380 -> 256, -1043599382 -> 692, -602000771 -> 363, -408199461 -> 1011, 184199617 -> 999
    //   692: aload_0
    //   693: iconst_0
    //   694: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   699: iconst_0
    //   700: ireturn
    //   701: aload_1
    //   702: <illegal opcode> JNT : ()Lnet/minecraft/class_1792$class_9635;
    //   707: aload_0
    //   708: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   713: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   718: <illegal opcode> JNT : ()Lnet/minecraft/class_1836$class_1837;
    //   723: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
    //   728: astore_2
    //   729: aload_0
    //   730: aload_2
    //   731: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)D
    //   736: aload_1
    //   737: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   742: i2d
    //   743: ddiv
    //   744: dstore_3
    //   745: aload_0
    //   746: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   751: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   756: <illegal opcode> JNT : (Ljava/lang/Object;)D
    //   761: dstore #5
    //   763: dload #5
    //   765: ldc2_w -1.0
    //   768: dcmpl
    //   769: ifne -> 472
    //   772: aload_0
    //   773: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   778: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   783: ifnull -> 347
    //   786: aload_0
    //   787: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   792: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   797: ldc_w -1009392048
    //   800: ldc_w -788493669
    //   803: iand
    //   804: iconst_0
    //   805: ior
    //   806: ldc_w 644023458
    //   809: iand
    //   810: ldc_w '雽뻾﻿图雾껾仼컽ỿ雾꛾뛾'
    //   813: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   818: checkcast java/lang/StringBuilder
    //   821: goto -> 1093
    //   824: ldc_w 607065762
    //   827: ldc_w 1941829378
    //   830: ishl
    //   831: ldc_w 1501996340
    //   834: ior
    //   835: ldc_w 2078795126
    //   838: iand
    //   839: istore #10
    //   841: goto -> 152
    //   844: ldc_w 760184046
    //   847: ldc_w 702919568
    //   850: ior
    //   851: ldc_w -1312051727
    //   854: ixor
    //   855: istore #10
    //   857: goto -> 914
    //   860: pop2
    //   861: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   866: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2561;
    //   871: iconst_1
    //   872: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Z)V
    //   877: iconst_0
    //   878: istore #7
    //   880: goto -> 267
    //   883: aload_2
    //   884: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   889: ifeq -> 1072
    //   892: aload_2
    //   893: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   898: checkcast sq
    //   901: astore_3
    //   902: aload_3
    //   903: aload_1
    //   904: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   909: ifne -> 372
    //   912: iconst_0
    //   913: ireturn
    //   914: iload #10
    //   916: ldc_w 221317934
    //   919: isub
    //   920: ldc_w 1780030812
    //   923: isub
    //   924: ldc_w 1841247070
    //   927: isub
    //   928: ldc_w 309587926
    //   931: isub
    //   932: ldc_w 974571804
    //   935: iadd
    //   936: ldc_w 1702683884
    //   939: isub
    //   940: lookupswitch default -> 1113, 788659679 -> 1113, 2034297473 -> 535
    //   968: aload_2
    //   969: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   974: ifeq -> 23
    //   977: aload_2
    //   978: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   983: checkcast sq
    //   986: astore_3
    //   987: aload_3
    //   988: aload_1
    //   989: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   994: ifeq -> 824
    //   997: iconst_0
    //   998: ireturn
    //   999: iconst_0
    //   1000: goto -> 1071
    //   1003: ldc_w 1254244640
    //   1006: istore #10
    //   1008: goto -> 512
    //   1011: dload_3
    //   1012: ldc2_w -1.0
    //   1015: dcmpl
    //   1016: ifne -> 426
    //   1019: aload_0
    //   1020: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1025: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1030: ifnull -> 132
    //   1033: aload_0
    //   1034: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   1039: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   1044: ldc_w -260538766
    //   1047: ldc_w -945688545
    //   1050: ior
    //   1051: iconst_0
    //   1052: ior
    //   1053: ldc_w 134348928
    //   1056: iand
    //   1057: ldc_w '╉륉?蕉녉ꕉ酉腄Չ핉赉텉ꕉ뵉륉腄╉텉镉땉腄䅉쥉ꕉ赉镉'
    //   1060: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1065: checkcast java/lang/StringBuilder
    //   1068: goto -> 844
    //   1071: ireturn
    //   1072: ldc_w -1706130596
    //   1075: ldc_w 1829523903
    //   1078: swap
    //   1079: imul
    //   1080: ldc_w -1733549479
    //   1083: ior
    //   1084: ldc_w -1128482983
    //   1087: iand
    //   1088: istore #10
    //   1090: goto -> 62
    //   1093: ldc_w 1875729562
    //   1096: ldc_w 35943885
    //   1099: ishl
    //   1100: ldc_w 1348740461
    //   1103: ior
    //   1104: ldc_w 1373994863
    //   1107: iand
    //   1108: istore #10
    //   1110: goto -> 914
    //   1113: swap
    //   1114: ldc_w -1606911489
    //   1117: ldc_w -736041892
    //   1120: dup
    //   1121: imul
    //   1122: isub
    //   1123: bipush #9
    //   1125: ior
    //   1126: ldc_w 539624717
    //   1129: iand
    //   1130: dup2
    //   1131: if_icmpge -> 440
    //   1134: pop
    //   1135: dup2
    //   1136: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1141: bipush #99
    //   1143: iadd
    //   1144: sipush #164
    //   1147: iadd
    //   1148: dup
    //   1149: ldc_w 63488
    //   1152: iand
    //   1153: bipush #11
    //   1155: ishr
    //   1156: swap
    //   1157: iconst_5
    //   1158: ishl
    //   1159: ior
    //   1160: iconst_4
    //   1161: ixor
    //   1162: bipush #78
    //   1164: isub
    //   1165: i2c
    //   1166: dup
    //   1167: dup2_x2
    //   1168: pop2
    //   1169: dup2_x2
    //   1170: dup2_x1
    //   1171: pop2
    //   1172: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1177: pop
    //   1178: ldc_w 79980445
    //   1181: dup
    //   1182: ixor
    //   1183: iconst_1
    //   1184: ior
    //   1185: ldc_w -1476380701
    //   1188: iand
    //   1189: iadd
    //   1190: swap
    //   1191: goto -> 1093
    //   1194: ldc_w 739735192
    //   1197: ldc_w 890122350
    //   1200: iushr
    //   1201: ldc_w -1303998544
    //   1204: ior
    //   1205: ldc_w -1211109382
    //   1208: iand
    //   1209: istore #10
    //   1211: goto -> 62
    //   1214: swap
    //   1215: ldc_w -3412940
    //   1218: ldc_w -1501780785
    //   1221: iushr
    //   1222: iconst_0
    //   1223: ior
    //   1224: ldc_w 1491730498
    //   1227: iand
    //   1228: dup2
    //   1229: if_icmpge -> 392
    //   1232: pop
    //   1233: dup2
    //   1234: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1239: dup
    //   1240: ldc 65528
    //   1242: iand
    //   1243: iconst_3
    //   1244: ishr
    //   1245: swap
    //   1246: bipush #13
    //   1248: ishl
    //   1249: ior
    //   1250: dup
    //   1251: iconst_0
    //   1252: iand
    //   1253: bipush #16
    //   1255: ishr
    //   1256: swap
    //   1257: iconst_0
    //   1258: ishl
    //   1259: ior
    //   1260: dup
    //   1261: ldc_w 65534
    //   1264: iand
    //   1265: iconst_1
    //   1266: ishr
    //   1267: swap
    //   1268: bipush #15
    //   1270: ishl
    //   1271: ior
    //   1272: sipush #162
    //   1275: ixor
    //   1276: bipush #75
    //   1278: iadd
    //   1279: i2c
    //   1280: dup
    //   1281: dup2_x2
    //   1282: pop2
    //   1283: dup2_x2
    //   1284: dup2_x1
    //   1285: pop2
    //   1286: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1291: pop
    //   1292: ldc_w -992464220
    //   1295: dup
    //   1296: ixor
    //   1297: iconst_1
    //   1298: ior
    //   1299: ldc_w -370138041
    //   1302: iand
    //   1303: iadd
    //   1304: swap
    //   1305: goto -> 1214
    //   1308: ldc_w 264535066
    //   1311: ldc_w 1425622117
    //   1314: ixor
    //   1315: ldc_w 1746028037
    //   1318: ior
    //   1319: ldc_w 1748758293
    //   1322: iand
    //   1323: istore #10
    //   1325: goto -> 62
  }
  
  public String eye(double paramDouble) {
    // Byte code:
    //   0: goto -> 797
    //   3: ldc_w -1084818094
    //   6: ldc_w 1421897469
    //   9: ior
    //   10: ldc_w 1085939717
    //   13: ior
    //   14: ldc_w -927321857
    //   17: iand
    //   18: istore_3
    //   19: goto -> 568
    //   22: ldc_w 1517940441
    //   25: ldc_w 486800793
    //   28: iushr
    //   29: ldc_w 333008144
    //   32: ior
    //   33: ldc_w 1543372624
    //   36: iand
    //   37: istore_3
    //   38: goto -> 568
    //   41: swap
    //   42: ldc_w 120518603
    //   45: ldc_w 881436066
    //   48: iand
    //   49: iconst_4
    //   50: ior
    //   51: ldc_w 1100237421
    //   54: iand
    //   55: dup2
    //   56: if_icmpge -> 749
    //   59: pop
    //   60: dup2
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   66: dup
    //   67: ldc_w 65535
    //   70: iand
    //   71: iconst_0
    //   72: ishr
    //   73: swap
    //   74: bipush #16
    //   76: ishl
    //   77: ior
    //   78: dup
    //   79: ldc_w 65534
    //   82: iand
    //   83: iconst_1
    //   84: ishr
    //   85: swap
    //   86: bipush #15
    //   88: ishl
    //   89: ior
    //   90: sipush #165
    //   93: iadd
    //   94: bipush #84
    //   96: isub
    //   97: sipush #133
    //   100: isub
    //   101: i2c
    //   102: dup
    //   103: dup2_x2
    //   104: pop2
    //   105: dup2_x2
    //   106: dup2_x1
    //   107: pop2
    //   108: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   113: pop
    //   114: ldc_w -1272737483
    //   117: ldc_w -539987799
    //   120: iushr
    //   121: ldc_w 5902793
    //   124: ixor
    //   125: iadd
    //   126: swap
    //   127: goto -> 256
    //   130: swap
    //   131: ldc_w -1690456812
    //   134: ldc_w 1166414371
    //   137: iushr
    //   138: ldc_w 325563815
    //   141: ixor
    //   142: dup2
    //   143: if_icmpge -> 3
    //   146: pop
    //   147: dup2
    //   148: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   153: bipush #21
    //   155: iadd
    //   156: dup
    //   157: ldc_w 61440
    //   160: iand
    //   161: bipush #12
    //   163: ishr
    //   164: swap
    //   165: iconst_4
    //   166: ishl
    //   167: ior
    //   168: dup
    //   169: ldc_w 65504
    //   172: iand
    //   173: iconst_5
    //   174: ishr
    //   175: swap
    //   176: bipush #11
    //   178: ishl
    //   179: ior
    //   180: dup
    //   181: ldc_w 65504
    //   184: iand
    //   185: iconst_5
    //   186: ishr
    //   187: swap
    //   188: bipush #11
    //   190: ishl
    //   191: ior
    //   192: sipush #146
    //   195: ixor
    //   196: i2c
    //   197: dup
    //   198: dup2_x2
    //   199: pop2
    //   200: dup2_x2
    //   201: dup2_x1
    //   202: pop2
    //   203: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   208: pop
    //   209: ldc_w -1151602462
    //   212: ldc_w -878004698
    //   215: iand
    //   216: iconst_1
    //   217: ior
    //   218: ldc_w 810830237
    //   221: iand
    //   222: iadd
    //   223: swap
    //   224: goto -> 657
    //   227: pop2
    //   228: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   233: iconst_1
    //   234: anewarray java/lang/Object
    //   237: dup
    //   238: iconst_0
    //   239: dload_1
    //   240: ldc2_w 1000.0
    //   243: ddiv
    //   244: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   249: aastore
    //   250: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   255: areturn
    //   256: ldc_w 472892706
    //   259: ldc_w 1003350909
    //   262: swap
    //   263: isub
    //   264: ldc_w -264058800
    //   267: ior
    //   268: ldc_w -263988744
    //   271: iand
    //   272: istore_3
    //   273: goto -> 420
    //   276: ldc_w -941612392
    //   279: dup
    //   280: ishl
    //   281: ldc_w -531770882
    //   284: ixor
    //   285: istore_3
    //   286: goto -> 420
    //   289: pop2
    //   290: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   295: iconst_1
    //   296: anewarray java/lang/Object
    //   299: dup
    //   300: iconst_0
    //   301: dload_1
    //   302: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   307: aastore
    //   308: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   313: areturn
    //   314: swap
    //   315: ldc_w -1672935820
    //   318: dup
    //   319: dup2
    //   320: ishl
    //   321: ixor
    //   322: iadd
    //   323: ldc_w -1756230419
    //   326: ixor
    //   327: dup2
    //   328: if_icmpge -> 552
    //   331: pop
    //   332: dup2
    //   333: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   338: sipush #209
    //   341: iadd
    //   342: dup
    //   343: ldc_w 65472
    //   346: iand
    //   347: bipush #6
    //   349: ishr
    //   350: swap
    //   351: bipush #10
    //   353: ishl
    //   354: ior
    //   355: bipush #25
    //   357: isub
    //   358: dup
    //   359: ldc_w 65520
    //   362: iand
    //   363: iconst_4
    //   364: ishr
    //   365: swap
    //   366: bipush #12
    //   368: ishl
    //   369: ior
    //   370: sipush #158
    //   373: iadd
    //   374: i2c
    //   375: dup
    //   376: dup2_x2
    //   377: pop2
    //   378: dup2_x2
    //   379: dup2_x1
    //   380: pop2
    //   381: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   386: pop
    //   387: ldc_w -1583228668
    //   390: dup
    //   391: iand
    //   392: iconst_1
    //   393: ior
    //   394: ldc_w 403131
    //   397: iand
    //   398: iadd
    //   399: swap
    //   400: goto -> 276
    //   403: ldc_w -2063443396
    //   406: dup
    //   407: iadd
    //   408: ldc_w 1488504757
    //   411: ior
    //   412: ldc_w 1572523959
    //   415: iand
    //   416: istore_3
    //   417: goto -> 925
    //   420: iload_3
    //   421: ldc_w 2092774765
    //   424: isub
    //   425: ldc_w 1405555016
    //   428: ixor
    //   429: ldc_w 233823901
    //   432: isub
    //   433: ldc_w 1215699513
    //   436: iadd
    //   437: ldc_w 1896076570
    //   440: ixor
    //   441: ldc_w 624871344
    //   444: isub
    //   445: lookupswitch default -> 804, 109879925 -> 41, 216747988 -> 130, 1855935679 -> 314, 1901911689 -> 804
    //   488: dload_1
    //   489: ldc2_w 1000.0
    //   492: dcmpl
    //   493: iflt -> 403
    //   496: ldc_w 1012434749
    //   499: ldc_w 335398086
    //   502: ior
    //   503: iconst_0
    //   504: ior
    //   505: ldc_w -1073739776
    //   508: iand
    //   509: ldc_w 'ˑ˵̥ϕΉ'
    //   512: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   517: checkcast java/lang/StringBuilder
    //   520: goto -> 910
    //   523: pop2
    //   524: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   529: iconst_1
    //   530: anewarray java/lang/Object
    //   533: dup
    //   534: iconst_0
    //   535: dload_1
    //   536: ldc2_w 1000000.0
    //   539: ddiv
    //   540: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   545: aastore
    //   546: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   551: areturn
    //   552: ldc_w 908754780
    //   555: dup
    //   556: dup2
    //   557: ior
    //   558: ior
    //   559: iadd
    //   560: ldc_w 90131401
    //   563: ixor
    //   564: istore_3
    //   565: goto -> 568
    //   568: iload_3
    //   569: ldc_w 1624773804
    //   572: ixor
    //   573: ldc_w 1147589274
    //   576: ixor
    //   577: ldc_w 729087420
    //   580: ixor
    //   581: ldc_w 713796612
    //   584: iadd
    //   585: ldc_w 158693725
    //   588: isub
    //   589: ldc_w 536935300
    //   592: ixor
    //   593: lookupswitch default -> 523, -1479067098 -> 523, -930691688 -> 881, -462016476 -> 289, 489247429 -> 227
    //   636: ldc_w -1916503253
    //   639: dup
    //   640: ldc_w 1769574789
    //   643: ishr
    //   644: iadd
    //   645: ldc_w -1677228790
    //   648: ior
    //   649: ldc_w -1091582502
    //   652: iand
    //   653: istore_3
    //   654: goto -> 925
    //   657: ldc_w -1774562946
    //   660: ldc_w 1366001722
    //   663: ldc_w 1802561677
    //   666: isub
    //   667: ior
    //   668: ldc_w 802886728
    //   671: ixor
    //   672: istore_3
    //   673: goto -> 420
    //   676: ldc_w -194683830
    //   679: ldc_w -985556676
    //   682: imul
    //   683: ldc_w 290896057
    //   686: ixor
    //   687: istore_3
    //   688: goto -> 925
    //   691: dload_1
    //   692: ldc2_w 1.0E9
    //   695: dcmpl
    //   696: iflt -> 676
    //   699: ldc_w -596937417
    //   702: ldc_w -2121469755
    //   705: iushr
    //   706: ldc_w 115563433
    //   709: ixor
    //   710: ldc_w 'ⶫ⻫⟫㳫㏫'
    //   713: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   718: checkcast java/lang/StringBuilder
    //   721: goto -> 657
    //   724: ldc_w -1020227989
    //   727: ldc_w 101305564
    //   730: imul
    //   731: ldc_w -218454028
    //   734: ixor
    //   735: ldc_w '²ÄÌĴ'
    //   738: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   743: checkcast java/lang/StringBuilder
    //   746: goto -> 256
    //   749: ldc_w 408332025
    //   752: ldc_w 992553051
    //   755: ixor
    //   756: ldc_w -1881854511
    //   759: ixor
    //   760: istore_3
    //   761: goto -> 568
    //   764: dload_1
    //   765: ldc2_w 1000000.0
    //   768: dcmpl
    //   769: iflt -> 636
    //   772: ldc_w -2121912110
    //   775: ldc_w -1928525129
    //   778: ior
    //   779: ldc_w -1919993097
    //   782: ixor
    //   783: ldc_w '╭䥭奭⥮앭'
    //   786: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   791: checkcast java/lang/StringBuilder
    //   794: goto -> 276
    //   797: ldc_w 1299737939
    //   800: istore_3
    //   801: goto -> 691
    //   804: swap
    //   805: ldc_w -253415254
    //   808: ldc_w 1559251625
    //   811: iushr
    //   812: ldc_w 7893661
    //   815: ixor
    //   816: dup2
    //   817: if_icmpge -> 22
    //   820: pop
    //   821: dup2
    //   822: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   827: bipush #109
    //   829: isub
    //   830: dup
    //   831: ldc_w 65532
    //   834: iand
    //   835: iconst_2
    //   836: ishr
    //   837: swap
    //   838: bipush #14
    //   840: ishl
    //   841: ior
    //   842: bipush #8
    //   844: iadd
    //   845: bipush #64
    //   847: ixor
    //   848: sipush #196
    //   851: ixor
    //   852: i2c
    //   853: dup
    //   854: dup2_x2
    //   855: pop2
    //   856: dup2_x2
    //   857: dup2_x1
    //   858: pop2
    //   859: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   864: pop
    //   865: ldc_w 240022364
    //   868: ldc_w 2058803273
    //   871: imul
    //   872: ldc_w 555517245
    //   875: ixor
    //   876: iadd
    //   877: swap
    //   878: goto -> 910
    //   881: pop2
    //   882: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   887: iconst_1
    //   888: anewarray java/lang/Object
    //   891: dup
    //   892: iconst_0
    //   893: dload_1
    //   894: ldc2_w 1.0E9
    //   897: ddiv
    //   898: <illegal opcode> JNT : (D)Ljava/lang/Double;
    //   903: aastore
    //   904: <illegal opcode> JNT : (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/String;
    //   909: areturn
    //   910: ldc_w 711271893
    //   913: dup
    //   914: dup_x1
    //   915: ixor
    //   916: ishl
    //   917: ldc_w 1375173097
    //   920: ixor
    //   921: istore_3
    //   922: goto -> 420
    //   925: iload_3
    //   926: ldc_w 81395263
    //   929: ixor
    //   930: ldc_w 633853779
    //   933: ixor
    //   934: ldc_w 687875692
    //   937: ixor
    //   938: ldc_w 29183590
    //   941: isub
    //   942: ldc_w 414065890
    //   945: ixor
    //   946: ldc_w 154249192
    //   949: iadd
    //   950: lookupswitch default -> 764, -1778137298 -> 488, 1170334337 -> 764, 1601767061 -> 724
  }
  
  public void am(class_1792 paramclass_1792, double paramDouble, String paramString) {
    // Byte code:
    //   0: goto -> 42
    //   3: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   8: aload_0
    //   9: aload_0
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/Map;)V
    //   20: aload_0
    //   21: bipush #80
    //   23: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   28: aload_0
    //   29: iconst_1
    //   30: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   35: return
    //   36: ldc_w ''
    //   39: goto -> 3
    //   42: ldc_w -1330689854
    //   45: istore #6
    //   47: goto -> 103
    //   50: ldc_w 800589110
    //   53: dup
    //   54: ishl
    //   55: ldc_w -1948049876
    //   58: ixor
    //   59: istore #6
    //   61: goto -> 134
    //   64: <illegal opcode> JNT : (Ljava/lang/Object;Lnet/minecraft/class_1792;)V
    //   69: aload_0
    //   70: dload_2
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;D)V
    //   76: aload_0
    //   77: aload #4
    //   79: ifnull -> 87
    //   82: aload #4
    //   84: goto -> 3
    //   87: ldc_w 164308627
    //   90: ldc_w -888789048
    //   93: iand
    //   94: ldc_w -1542015346
    //   97: ixor
    //   98: istore #6
    //   100: goto -> 205
    //   103: aload_0
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   114: astore #5
    //   116: aload #5
    //   118: ifnull -> 257
    //   121: aload #5
    //   123: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   128: ifeq -> 50
    //   131: goto -> 257
    //   134: iload #6
    //   136: ldc_w 2036590899
    //   139: isub
    //   140: ldc_w 1848961191
    //   143: iadd
    //   144: ldc_w 1015281401
    //   147: ixor
    //   148: ldc_w 1046107363
    //   151: ixor
    //   152: ldc_w 349776931
    //   155: ixor
    //   156: ldc_w 1186038172
    //   159: isub
    //   160: lookupswitch default -> 256, 1136948178 -> 256, 1719865853 -> 188
    //   188: aload_0
    //   189: aload_1
    //   190: ifnull -> 273
    //   193: aload_1
    //   194: goto -> 64
    //   197: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   202: goto -> 64
    //   205: iload #6
    //   207: ldc_w 2046708796
    //   210: isub
    //   211: ldc_w 60894385
    //   214: iadd
    //   215: ldc_w 381238740
    //   218: isub
    //   219: ldc_w 1873217312
    //   222: isub
    //   223: ldc_w 423625092
    //   226: isub
    //   227: ldc_w 2144117710
    //   230: iadd
    //   231: lookupswitch default -> 36, 141447069 -> 197, 384028121 -> 36
    //   256: return
    //   257: ldc_w -1069391124
    //   260: ldc_w 193542556
    //   263: ishr
    //   264: ldc_w 1482392607
    //   267: ixor
    //   268: istore #6
    //   270: goto -> 134
    //   273: ldc_w 1622008798
    //   276: ldc_w 1409839116
    //   279: ishr
    //   280: ldc_w -1634135680
    //   283: ior
    //   284: ldc_w -1629490702
    //   287: iand
    //   288: istore #6
    //   290: goto -> 205
  }
  
  public Map mp() {
    // Byte code:
    //   0: goto -> 61
    //   3: ldc_w 319073582
    //   6: ldc_w -355251522
    //   9: iand
    //   10: ldc_w -2041479718
    //   13: ixor
    //   14: istore #5
    //   16: goto -> 299
    //   19: iinc #2, 1
    //   22: goto -> 45
    //   25: ldc_w -785889443
    //   28: ldc_w -364648979
    //   31: isub
    //   32: ldc_w 300906562
    //   35: ior
    //   36: ldc_w 301957103
    //   39: iand
    //   40: istore #5
    //   42: goto -> 138
    //   45: ldc_w -782873791
    //   48: ldc_w -117549381
    //   51: isub
    //   52: ldc_w 114216213
    //   55: ixor
    //   56: istore #5
    //   58: goto -> 138
    //   61: ldc_w 1137418444
    //   64: istore #5
    //   66: goto -> 274
    //   69: iload_2
    //   70: aload_0
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   76: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   81: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   86: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   91: if_icmpge -> 25
    //   94: aload_0
    //   95: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   100: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   105: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   110: iload_2
    //   111: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   116: astore_3
    //   117: aload_3
    //   118: ifnull -> 253
    //   121: aload_3
    //   122: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   127: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   132: ifeq -> 3
    //   135: goto -> 253
    //   138: iload #5
    //   140: ldc_w 744301247
    //   143: isub
    //   144: ldc_w 1755172866
    //   147: iadd
    //   148: ldc_w 1061524735
    //   151: isub
    //   152: ldc_w 2075561356
    //   155: ixor
    //   156: ldc_w 301783124
    //   159: isub
    //   160: ldc_w 1734472069
    //   163: iadd
    //   164: lookupswitch default -> 251, -893307557 -> 251, -175639156 -> 69
    //   192: aload_3
    //   193: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   198: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   203: astore #4
    //   205: aload_1
    //   206: aload #4
    //   208: aload_1
    //   209: aload #4
    //   211: iconst_0
    //   212: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   217: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   222: checkcast java/lang/Integer
    //   225: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   230: aload_3
    //   231: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   236: iadd
    //   237: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   242: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   247: pop
    //   248: goto -> 253
    //   251: aload_1
    //   252: areturn
    //   253: ldc_w -1940663551
    //   256: ldc_w 1198945029
    //   259: ishr
    //   260: ldc_w -149948187
    //   263: ixor
    //   264: istore #5
    //   266: goto -> 299
    //   269: iconst_0
    //   270: istore_2
    //   271: goto -> 45
    //   274: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   279: checkcast java/util/HashMap
    //   282: astore_1
    //   283: aload_0
    //   284: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   289: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   294: ifnonnull -> 269
    //   297: aload_1
    //   298: areturn
    //   299: iload #5
    //   301: ldc_w 252280307
    //   304: isub
    //   305: ldc_w 1449881032
    //   308: isub
    //   309: ldc_w 820331065
    //   312: ixor
    //   313: ldc_w 547203226
    //   316: ixor
    //   317: ldc_w 728027897
    //   320: isub
    //   321: ldc_w 1529652450
    //   324: ixor
    //   325: lookupswitch default -> 19, -1206703805 -> 192, -784918134 -> 19
  }
  
  public boolean tbu(class_1792 paramclass_1792) {
    // Byte code:
    //   0: goto -> 108
    //   3: ldc_w -1841141833
    //   6: dup
    //   7: iushr
    //   8: ldc_w 1327903425
    //   11: ior
    //   12: ldc_w -84029
    //   15: iand
    //   16: istore #6
    //   18: goto -> 21
    //   21: iload #6
    //   23: ldc_w 2032216040
    //   26: ixor
    //   27: ldc_w 323492899
    //   30: iadd
    //   31: ldc_w 1330798238
    //   34: isub
    //   35: ldc_w 1587584385
    //   38: iadd
    //   39: ldc_w 807664386
    //   42: isub
    //   43: ldc_w 1193612174
    //   46: iadd
    //   47: lookupswitch default -> 106, -409777308 -> 116, 1872660411 -> 106
    //   72: iconst_0
    //   73: goto -> 206
    //   76: aload_0
    //   77: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   87: ifnull -> 3
    //   90: aload_1
    //   91: ifnull -> 3
    //   94: aload_1
    //   95: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   100: if_acmpne -> 192
    //   103: goto -> 3
    //   106: iconst_0
    //   107: ireturn
    //   108: ldc_w -2090133105
    //   111: istore #6
    //   113: goto -> 76
    //   116: aload_0
    //   117: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   122: astore_2
    //   123: aload_1
    //   124: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   129: astore_3
    //   130: aload_0
    //   131: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   136: aload_3
    //   137: iconst_0
    //   138: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   143: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   148: checkcast java/lang/Integer
    //   151: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   156: istore #4
    //   158: aload_2
    //   159: aload_3
    //   160: iconst_0
    //   161: <illegal opcode> JNT : (I)Ljava/lang/Integer;
    //   166: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   171: checkcast java/lang/Integer
    //   174: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   179: istore #5
    //   181: iload #5
    //   183: iload #4
    //   185: if_icmple -> 72
    //   188: iconst_1
    //   189: goto -> 206
    //   192: ldc_w 180087427
    //   195: dup
    //   196: iand
    //   197: ldc_w -564061511
    //   200: ixor
    //   201: istore #6
    //   203: goto -> 21
    //   206: ireturn
  }
  
  public class_1799 lcv(class_1792 paramclass_1792) {
    // Byte code:
    //   0: goto -> 246
    //   3: ldc_w -1758351222
    //   6: ldc_w -291376446
    //   9: iadd
    //   10: ldc_w 1616399393
    //   13: ior
    //   14: ldc_w 1616432637
    //   17: iand
    //   18: istore #4
    //   20: goto -> 188
    //   23: iload #4
    //   25: ldc_w 1332687384
    //   28: iadd
    //   29: ldc_w 85365205
    //   32: ixor
    //   33: ldc_w 495157555
    //   36: iadd
    //   37: ldc_w 1553395330
    //   40: ixor
    //   41: ldc_w 1306247385
    //   44: ixor
    //   45: ldc_w 638371383
    //   48: isub
    //   49: lookupswitch default -> 92, -1240159411 -> 92, -990550797 -> 170
    //   76: ldc_w 921099768
    //   79: dup
    //   80: dup_x1
    //   81: ixor
    //   82: isub
    //   83: ldc_w -1131725269
    //   86: ixor
    //   87: istore #4
    //   89: goto -> 23
    //   92: iload_2
    //   93: aload_0
    //   94: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   99: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   104: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   114: if_icmpge -> 76
    //   117: aload_0
    //   118: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   123: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   128: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1661;
    //   133: iload_2
    //   134: <illegal opcode> JNT : (Ljava/lang/Object;I)Lnet/minecraft/class_1799;
    //   139: astore_3
    //   140: aload_3
    //   141: ifnull -> 240
    //   144: aload_3
    //   145: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   150: aload_1
    //   151: if_acmpne -> 240
    //   154: aload_3
    //   155: <illegal opcode> JNT : ()Lnet/minecraft/class_1792;
    //   160: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   165: ifne -> 240
    //   168: aload_3
    //   169: areturn
    //   170: aconst_null
    //   171: areturn
    //   172: ldc_w -1638682871
    //   175: ldc_w 1273692952
    //   178: iadd
    //   179: ldc_w -1313755328
    //   182: ixor
    //   183: istore #4
    //   185: goto -> 23
    //   188: iload #4
    //   190: ldc_w 1372905819
    //   193: iadd
    //   194: ldc_w 1444167876
    //   197: isub
    //   198: ldc_w 962147320
    //   201: iadd
    //   202: ldc_w 452303503
    //   205: isub
    //   206: ldc_w 1480231853
    //   209: isub
    //   210: ldc_w 1538340746
    //   213: ixor
    //   214: lookupswitch default -> 275, 250681227 -> 275, 2045987914 -> 254
    //   240: iinc #2, 1
    //   243: goto -> 172
    //   246: ldc_w -710781457
    //   249: istore #4
    //   251: goto -> 277
    //   254: iconst_0
    //   255: istore_2
    //   256: goto -> 172
    //   259: ldc_w 252833505
    //   262: ldc_w -309954023
    //   265: ixor
    //   266: ldc_w 1908532566
    //   269: ixor
    //   270: istore #4
    //   272: goto -> 188
    //   275: aconst_null
    //   276: areturn
    //   277: aload_0
    //   278: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_310;
    //   283: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_746;
    //   288: ifnull -> 259
    //   291: aload_1
    //   292: ifnonnull -> 3
    //   295: goto -> 259
  }
  
  public void dus(class_1799 paramclass_1799, double paramDouble, String paramString) {
    // Byte code:
    //   0: goto -> 507
    //   3: ldc_w 792866954
    //   6: ldc_w 416989016
    //   9: ishr
    //   10: ldc_w -1623166409
    //   13: ixor
    //   14: istore #13
    //   16: goto -> 108
    //   19: ldc_w -864833990
    //   22: ldc_w -1274068324
    //   25: swap
    //   26: ior
    //   27: ldc_w -374868946
    //   30: ixor
    //   31: istore #13
    //   33: goto -> 108
    //   36: astore #8
    //   38: aload_1
    //   39: ifnull -> 1448
    //   42: aload_1
    //   43: <illegal opcode> JNT : (Ljava/lang/Object;)I
    //   48: goto -> 476
    //   51: pop2
    //   52: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   57: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lak;
    //   62: pop
    //   63: aload_1
    //   64: ifnull -> 1114
    //   67: aload_1
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_2561;
    //   73: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   78: goto -> 36
    //   81: aload #7
    //   83: ldc_w 2130044489
    //   86: ldc_w -763391310
    //   89: ishr
    //   90: sipush #8125
    //   93: ixor
    //   94: ldc_w 'ǕƳǊǀƾ￻'
    //   97: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   102: checkcast java/lang/StringBuilder
    //   105: goto -> 19
    //   108: iload #13
    //   110: ldc_w 459216078
    //   113: iadd
    //   114: ldc_w 1169352022
    //   117: isub
    //   118: ldc_w 201305255
    //   121: ixor
    //   122: ldc_w 931885447
    //   125: ixor
    //   126: ldc_w 1853551742
    //   129: isub
    //   130: ldc_w 1426500071
    //   133: isub
    //   134: lookupswitch default -> 371, -2062098869 -> 2037, 342816963 -> 698, 1102573343 -> 371
    //   168: iload #13
    //   170: ldc_w 849837004
    //   173: isub
    //   174: ldc_w 1284846279
    //   177: iadd
    //   178: ldc_w 1413104460
    //   181: isub
    //   182: ldc_w 20163718
    //   185: iadd
    //   186: ldc_w 1429571098
    //   189: isub
    //   190: ldc_w 2049374458
    //   193: isub
    //   194: lookupswitch default -> 1352, -790737421 -> 81, -182967647 -> 1352, 310859347 -> 982
    //   228: iload #13
    //   230: ldc_w 799466048
    //   233: isub
    //   234: ldc_w 945215519
    //   237: isub
    //   238: ldc_w 1515382050
    //   241: iadd
    //   242: ldc_w 1151844005
    //   245: iadd
    //   246: ldc_w 1829032490
    //   249: isub
    //   250: ldc_w 867945120
    //   253: ixor
    //   254: lookupswitch default -> 1005, -1798245132 -> 1128, -1530684157 -> 1205, -967465725 -> 1005
    //   288: swap
    //   289: ldc_w -1776328843
    //   292: dup
    //   293: isub
    //   294: iconst_2
    //   295: ixor
    //   296: dup2
    //   297: if_icmpge -> 1958
    //   300: pop
    //   301: dup2
    //   302: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   307: dup
    //   308: ldc_w 49152
    //   311: iand
    //   312: bipush #14
    //   314: ishr
    //   315: swap
    //   316: iconst_2
    //   317: ishl
    //   318: ior
    //   319: bipush #118
    //   321: iadd
    //   322: sipush #169
    //   325: ixor
    //   326: dup
    //   327: ldc_w 65520
    //   330: iand
    //   331: iconst_4
    //   332: ishr
    //   333: swap
    //   334: bipush #12
    //   336: ishl
    //   337: ior
    //   338: sipush #168
    //   341: isub
    //   342: i2c
    //   343: dup
    //   344: dup2_x2
    //   345: pop2
    //   346: dup2_x2
    //   347: dup2_x1
    //   348: pop2
    //   349: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   354: pop
    //   355: ldc_w -1387476938
    //   358: ldc_w 36107114
    //   361: ishr
    //   362: ldc_w -1354957
    //   365: ixor
    //   366: iadd
    //   367: swap
    //   368: goto -> 288
    //   371: swap
    //   372: ldc_w 472449624
    //   375: ldc_w -1015991397
    //   378: iushr
    //   379: iconst_4
    //   380: ixor
    //   381: dup2
    //   382: if_icmpge -> 616
    //   385: pop
    //   386: dup2
    //   387: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   392: sipush #229
    //   395: iadd
    //   396: sipush #170
    //   399: iadd
    //   400: dup
    //   401: ldc_w 61440
    //   404: iand
    //   405: bipush #12
    //   407: ishr
    //   408: swap
    //   409: iconst_4
    //   410: ishl
    //   411: ior
    //   412: dup
    //   413: ldc_w 65408
    //   416: iand
    //   417: bipush #7
    //   419: ishr
    //   420: swap
    //   421: bipush #9
    //   423: ishl
    //   424: ior
    //   425: sipush #205
    //   428: iadd
    //   429: i2c
    //   430: dup
    //   431: dup2_x2
    //   432: pop2
    //   433: dup2_x2
    //   434: dup2_x1
    //   435: pop2
    //   436: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   441: pop
    //   442: ldc_w 106685966
    //   445: dup
    //   446: dup
    //   447: ishl
    //   448: iand
    //   449: ldc_w 229377
    //   452: ixor
    //   453: iadd
    //   454: swap
    //   455: goto -> 1452
    //   458: pop2
    //   459: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   464: aload #4
    //   466: iconst_1
    //   467: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)Lak;
    //   472: pop
    //   473: goto -> 913
    //   476: istore #9
    //   478: aload #7
    //   480: ldc_w 1838138977
    //   483: ldc_w -1673610955
    //   486: iand
    //   487: iconst_0
    //   488: ior
    //   489: ldc_w 1097939268
    //   492: iand
    //   493: ldc_w 'ỈἠᾨῨᵐ'
    //   496: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   501: checkcast java/lang/StringBuilder
    //   504: goto -> 1551
    //   507: ldc_w -1559944850
    //   510: istore #13
    //   512: goto -> 1725
    //   515: ldc_w -1977525977
    //   518: ldc_w 477230600
    //   521: ishr
    //   522: ldc_w -528121472
    //   525: ior
    //   526: ldc_w -36862048
    //   529: iand
    //   530: istore #13
    //   532: goto -> 168
    //   535: iload #13
    //   537: ldc_w 251945210
    //   540: iadd
    //   541: ldc_w 33933427
    //   544: isub
    //   545: ldc_w 1858742780
    //   548: isub
    //   549: ldc_w 1478156685
    //   552: isub
    //   553: ldc_w 1252764253
    //   556: ixor
    //   557: ldc_w 862469474
    //   560: iadd
    //   561: lookupswitch default -> 2211, -1154133378 -> 1827, -697930964 -> 933, 182026688 -> 2211
    //   596: ldc_w 1958953765
    //   599: ldc_w 1912977878
    //   602: iushr
    //   603: ldc_w -785548932
    //   606: ior
    //   607: ldc_w -248545796
    //   610: iand
    //   611: istore #13
    //   613: goto -> 1879
    //   616: ldc_w -1288083182
    //   619: dup
    //   620: ldc_w -1177237689
    //   623: ior
    //   624: ixor
    //   625: ldc_w -1222383968
    //   628: ixor
    //   629: istore #13
    //   631: goto -> 1879
    //   634: ldc_w 1334260103
    //   637: dup
    //   638: iushr
    //   639: ldc_w -640900431
    //   642: ixor
    //   643: istore #13
    //   645: goto -> 168
    //   648: ldc_w -94128562
    //   651: ldc_w -1311858148
    //   654: ior
    //   655: ldc_w 2091025437
    //   658: ixor
    //   659: istore #13
    //   661: goto -> 535
    //   664: pop2
    //   665: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   670: ldc_w 2139252455
    //   673: ldc_w -1937906617
    //   676: swap
    //   677: ishl
    //   678: iconst_0
    //   679: ior
    //   680: ldc_w -2130375651
    //   683: iand
    //   684: ldc_w 'UƬƣƬƯƷƬ'
    //   687: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   692: checkcast java/lang/StringBuilder
    //   695: goto -> 2133
    //   698: swap
    //   699: ldc_w 1244452415
    //   702: ldc_w 1101961789
    //   705: dup
    //   706: ixor
    //   707: ishl
    //   708: ldc_w 1244452409
    //   711: ixor
    //   712: dup2
    //   713: if_icmpge -> 1679
    //   716: pop
    //   717: dup2
    //   718: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   723: sipush #244
    //   726: iadd
    //   727: sipush #210
    //   730: isub
    //   731: sipush #237
    //   734: ixor
    //   735: bipush #27
    //   737: ixor
    //   738: sipush #177
    //   741: isub
    //   742: i2c
    //   743: dup
    //   744: dup2_x2
    //   745: pop2
    //   746: dup2_x2
    //   747: dup2_x1
    //   748: pop2
    //   749: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   754: pop
    //   755: ldc_w -2146771711
    //   758: ldc_w -711436741
    //   761: iadd
    //   762: iconst_1
    //   763: ior
    //   764: ldc_w -1606368253
    //   767: iand
    //   768: iadd
    //   769: swap
    //   770: goto -> 19
    //   773: swap
    //   774: ldc_w -71481990
    //   777: ldc_w 1066141743
    //   780: imul
    //   781: bipush #99
    //   783: ior
    //   784: ldc_w 22572659
    //   787: iand
    //   788: dup2
    //   789: if_icmpge -> 51
    //   792: pop
    //   793: dup2
    //   794: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   799: dup
    //   800: ldc_w 65535
    //   803: iand
    //   804: iconst_0
    //   805: ishr
    //   806: swap
    //   807: bipush #16
    //   809: ishl
    //   810: ior
    //   811: dup
    //   812: ldc_w 65534
    //   815: iand
    //   816: iconst_1
    //   817: ishr
    //   818: swap
    //   819: bipush #15
    //   821: ishl
    //   822: ior
    //   823: dup
    //   824: ldc_w 65504
    //   827: iand
    //   828: iconst_5
    //   829: ishr
    //   830: swap
    //   831: bipush #11
    //   833: ishl
    //   834: ior
    //   835: bipush #29
    //   837: ixor
    //   838: bipush #97
    //   840: iadd
    //   841: i2c
    //   842: dup
    //   843: dup2_x2
    //   844: pop2
    //   845: dup2_x2
    //   846: dup2_x1
    //   847: pop2
    //   848: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   853: pop
    //   854: ldc_w -412101973
    //   857: ldc_w 1426284102
    //   860: ixor
    //   861: ldc_w -1301508884
    //   864: ixor
    //   865: iadd
    //   866: swap
    //   867: goto -> 773
    //   870: aload #5
    //   872: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   877: checkcast pty
    //   880: astore #6
    //   882: aload #6
    //   884: ldc_w -1465166807
    //   887: ldc_w 1641756260
    //   890: ldc_w -567351588
    //   893: isub
    //   894: iand
    //   895: ldc_w -2136456184
    //   898: ixor
    //   899: ldc_w 'Ṡⓠ⊠Ⓚ⍠␠␀ᩀ₠␀⍠⑀⋠⒀'
    //   902: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   907: checkcast java/lang/StringBuilder
    //   910: goto -> 1472
    //   913: ldc_w 827242697
    //   916: ldc_w 1457936612
    //   919: ishr
    //   920: ldc_w 451712306
    //   923: ior
    //   924: ldc_w 989836595
    //   927: iand
    //   928: istore #13
    //   930: goto -> 168
    //   933: pop2
    //   934: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   939: ldc_w -2055087852
    //   942: ldc_w 879321289
    //   945: ixor
    //   946: iconst_0
    //   947: ior
    //   948: ldc_w 1197600
    //   951: iand
    //   952: ldc_w 'ڀ΀΀Ҁπ߀ހЀހՀπ߀Ӏ̀ހ݀ҀҀ߀ӀрՀ߀ӀЀπ؀܀؀߀ــ߀߀ҀЀۀπՀĀـ'
    //   955: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   960: checkcast java/lang/StringBuilder
    //   963: goto -> 773
    //   966: ldc_w -1392141154
    //   969: ldc_w 723557856
    //   972: iushr
    //   973: ldc_w -2096997080
    //   976: ixor
    //   977: istore #13
    //   979: goto -> 1396
    //   982: aload #6
    //   984: aload #7
    //   986: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   991: aload #6
    //   993: <illegal opcode> run : (Lpty;)Ljava/lang/Runnable;
    //   998: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;
    //   1003: pop
    //   1004: return
    //   1005: swap
    //   1006: ldc_w 1826315928
    //   1009: ldc_w -171016930
    //   1012: ishr
    //   1013: bipush #32
    //   1015: ior
    //   1016: ldc_w 782328172
    //   1019: iand
    //   1020: dup2
    //   1021: if_icmpge -> 1804
    //   1024: pop
    //   1025: dup2
    //   1026: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1031: bipush #15
    //   1033: ixor
    //   1034: dup
    //   1035: ldc_w 65535
    //   1038: iand
    //   1039: iconst_0
    //   1040: ishr
    //   1041: swap
    //   1042: bipush #16
    //   1044: ishl
    //   1045: ior
    //   1046: bipush #79
    //   1048: isub
    //   1049: dup
    //   1050: ldc_w 65504
    //   1053: iand
    //   1054: iconst_5
    //   1055: ishr
    //   1056: swap
    //   1057: bipush #11
    //   1059: ishl
    //   1060: ior
    //   1061: bipush #20
    //   1063: iadd
    //   1064: i2c
    //   1065: dup
    //   1066: dup2_x2
    //   1067: pop2
    //   1068: dup2_x2
    //   1069: dup2_x1
    //   1070: pop2
    //   1071: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1076: pop
    //   1077: ldc_w 617385931
    //   1080: ldc_w -1450956302
    //   1083: isub
    //   1084: ldc_w 2068342232
    //   1087: ixor
    //   1088: iadd
    //   1089: swap
    //   1090: goto -> 1772
    //   1093: ldc_w -257452072
    //   1096: ldc_w 692397113
    //   1099: ishr
    //   1100: ldc_w 613155112
    //   1103: ior
    //   1104: ldc_w 915358008
    //   1107: iand
    //   1108: istore #13
    //   1110: goto -> 1396
    //   1113: return
    //   1114: aload_0
    //   1115: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   1120: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1125: goto -> 36
    //   1128: swap
    //   1129: ldc_w 1629984017
    //   1132: ldc_w -1275493143
    //   1135: iushr
    //   1136: ldc_w 3183553
    //   1139: ixor
    //   1140: dup2
    //   1141: if_icmpge -> 1940
    //   1144: pop
    //   1145: dup2
    //   1146: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1151: dup
    //   1152: ldc_w 65535
    //   1155: iand
    //   1156: iconst_0
    //   1157: ishr
    //   1158: swap
    //   1159: bipush #16
    //   1161: ishl
    //   1162: ior
    //   1163: bipush #123
    //   1165: iadd
    //   1166: bipush #41
    //   1168: isub
    //   1169: sipush #242
    //   1172: ixor
    //   1173: bipush #65
    //   1175: iadd
    //   1176: i2c
    //   1177: dup
    //   1178: dup2_x2
    //   1179: pop2
    //   1180: dup2_x2
    //   1181: dup2_x1
    //   1182: pop2
    //   1183: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1188: pop
    //   1189: ldc_w 331314554
    //   1192: ldc_w 419093511
    //   1195: isub
    //   1196: ldc_w -87778958
    //   1199: ixor
    //   1200: iadd
    //   1201: swap
    //   1202: goto -> 1705
    //   1205: swap
    //   1206: ldc_w 1932677388
    //   1209: dup
    //   1210: ixor
    //   1211: sipush #239
    //   1214: ior
    //   1215: ldc_w 1517873647
    //   1218: iand
    //   1219: dup2
    //   1220: if_icmpge -> 648
    //   1223: pop
    //   1224: dup2
    //   1225: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1230: sipush #226
    //   1233: isub
    //   1234: dup
    //   1235: iconst_0
    //   1236: iand
    //   1237: bipush #16
    //   1239: ishr
    //   1240: swap
    //   1241: iconst_0
    //   1242: ishl
    //   1243: ior
    //   1244: sipush #152
    //   1247: ixor
    //   1248: dup
    //   1249: ldc_w 64512
    //   1252: iand
    //   1253: bipush #10
    //   1255: ishr
    //   1256: swap
    //   1257: bipush #6
    //   1259: ishl
    //   1260: ior
    //   1261: dup
    //   1262: ldc_w 65532
    //   1265: iand
    //   1266: iconst_2
    //   1267: ishr
    //   1268: swap
    //   1269: bipush #14
    //   1271: ishl
    //   1272: ior
    //   1273: i2c
    //   1274: dup
    //   1275: dup2_x2
    //   1276: pop2
    //   1277: dup2_x2
    //   1278: dup2_x1
    //   1279: pop2
    //   1280: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1285: pop
    //   1286: ldc_w 1807636517
    //   1289: ldc_w -1447594502
    //   1292: iadd
    //   1293: ldc_w 360042014
    //   1296: ixor
    //   1297: iadd
    //   1298: swap
    //   1299: goto -> 1756
    //   1302: pop2
    //   1303: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1308: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)V
    //   1313: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   1318: checkcast ak
    //   1321: astore #7
    //   1323: aload #7
    //   1325: ldc_w -1286815248
    //   1328: ldc_w -1095210108
    //   1331: ishl
    //   1332: iconst_0
    //   1333: ior
    //   1334: ldc_w 1260462152
    //   1337: iand
    //   1338: ldc_w '¨oﻛ'
    //   1341: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1346: checkcast java/lang/StringBuilder
    //   1349: goto -> 1705
    //   1352: aload #4
    //   1354: ifnull -> 913
    //   1357: aload #4
    //   1359: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1364: ifne -> 913
    //   1367: aload #7
    //   1369: ldc_w 869183783
    //   1372: ldc_w 745546096
    //   1375: dup_x1
    //   1376: iadd
    //   1377: imul
    //   1378: ldc_w 1253153040
    //   1381: ixor
    //   1382: ldc_w '直טּﭰﭰטּﮠ易'
    //   1385: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1390: checkcast java/lang/StringBuilder
    //   1393: goto -> 1452
    //   1396: iload #13
    //   1398: ldc_w 421933937
    //   1401: iadd
    //   1402: ldc_w 1569357743
    //   1405: iadd
    //   1406: ldc_w 1228748882
    //   1409: isub
    //   1410: ldc_w 220115895
    //   1413: ixor
    //   1414: ldc_w 1050078263
    //   1417: iadd
    //   1418: ldc_w 66569773
    //   1421: iadd
    //   1422: lookupswitch default -> 870, -1728822889 -> 1113, -1414872555 -> 870
    //   1448: iconst_1
    //   1449: goto -> 476
    //   1452: ldc_w -2097810056
    //   1455: ldc_w 1560824269
    //   1458: ldc_w -271000331
    //   1461: isub
    //   1462: ishr
    //   1463: ldc_w -1671504210
    //   1466: ixor
    //   1467: istore #13
    //   1469: goto -> 108
    //   1472: swap
    //   1473: ldc_w -2006120318
    //   1476: ldc_w -1490359773
    //   1479: swap
    //   1480: ishr
    //   1481: ldc_w -372589946
    //   1484: ixor
    //   1485: dup2
    //   1486: if_icmpge -> 1302
    //   1489: pop
    //   1490: dup2
    //   1491: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1496: sipush #128
    //   1499: isub
    //   1500: dup
    //   1501: ldc_w 65504
    //   1504: iand
    //   1505: iconst_5
    //   1506: ishr
    //   1507: swap
    //   1508: bipush #11
    //   1510: ishl
    //   1511: ior
    //   1512: bipush #12
    //   1514: isub
    //   1515: bipush #26
    //   1517: iadd
    //   1518: sipush #188
    //   1521: isub
    //   1522: i2c
    //   1523: dup
    //   1524: dup2_x2
    //   1525: pop2
    //   1526: dup2_x2
    //   1527: dup2_x1
    //   1528: pop2
    //   1529: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1534: pop
    //   1535: ldc_w 871163269
    //   1538: ldc_w -1198728492
    //   1541: ixor
    //   1542: ldc_w -1956626608
    //   1545: ixor
    //   1546: iadd
    //   1547: swap
    //   1548: goto -> 1472
    //   1551: swap
    //   1552: ldc_w -439489025
    //   1555: dup
    //   1556: dup_x1
    //   1557: ixor
    //   1558: iadd
    //   1559: ldc_w -439489030
    //   1562: ixor
    //   1563: dup2
    //   1564: if_icmpge -> 1984
    //   1567: pop
    //   1568: dup2
    //   1569: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   1574: dup
    //   1575: ldc_w 65532
    //   1578: iand
    //   1579: iconst_2
    //   1580: ishr
    //   1581: swap
    //   1582: bipush #14
    //   1584: ishl
    //   1585: ior
    //   1586: dup
    //   1587: ldc_w 65024
    //   1590: iand
    //   1591: bipush #9
    //   1593: ishr
    //   1594: swap
    //   1595: bipush #7
    //   1597: ishl
    //   1598: ior
    //   1599: dup
    //   1600: ldc_w 63488
    //   1603: iand
    //   1604: bipush #11
    //   1606: ishr
    //   1607: swap
    //   1608: iconst_5
    //   1609: ishl
    //   1610: ior
    //   1611: bipush #114
    //   1613: ixor
    //   1614: dup
    //   1615: ldc 57344
    //   1617: iand
    //   1618: bipush #13
    //   1620: ishr
    //   1621: swap
    //   1622: iconst_3
    //   1623: ishl
    //   1624: ior
    //   1625: i2c
    //   1626: dup
    //   1627: dup2_x2
    //   1628: pop2
    //   1629: dup2_x2
    //   1630: dup2_x1
    //   1631: pop2
    //   1632: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   1637: pop
    //   1638: ldc_w 1341652665
    //   1641: ldc_w -2146785745
    //   1644: ishr
    //   1645: iconst_0
    //   1646: ior
    //   1647: ldc_w -1212260351
    //   1650: iand
    //   1651: iadd
    //   1652: swap
    //   1653: goto -> 1551
    //   1656: pop2
    //   1657: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1662: aload_0
    //   1663: dload_2
    //   1664: <illegal opcode> JNT : (Ljava/lang/Object;D)Ljava/lang/String;
    //   1669: iconst_1
    //   1670: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)Lak;
    //   1675: pop
    //   1676: goto -> 515
    //   1679: ldc_w 833798721
    //   1682: ldc_w -1857283434
    //   1685: ldc_w -294205075
    //   1688: ishl
    //   1689: ior
    //   1690: ldc_w 70707569
    //   1693: ixor
    //   1694: istore #13
    //   1696: goto -> 1879
    //   1699: ldc_w ''
    //   1702: goto -> 2251
    //   1705: ldc_w -1942775453
    //   1708: ldc_w -128453801
    //   1711: imul
    //   1712: ldc_w 1429284630
    //   1715: ior
    //   1716: ldc_w -546085034
    //   1719: iand
    //   1720: istore #13
    //   1722: goto -> 228
    //   1725: aload_0
    //   1726: <illegal opcode> JNT : (Ljava/lang/Object;)Lkq;
    //   1731: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1736: astore #5
    //   1738: aload #5
    //   1740: ifnull -> 966
    //   1743: aload #5
    //   1745: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   1750: ifeq -> 1093
    //   1753: goto -> 966
    //   1756: ldc_w -1456419508
    //   1759: ldc_w -1075289620
    //   1762: iand
    //   1763: ldc_w 1688207657
    //   1766: ixor
    //   1767: istore #13
    //   1769: goto -> 228
    //   1772: ldc_w 238194458
    //   1775: ldc_w -1831102200
    //   1778: iand
    //   1779: ldc_w 702861677
    //   1782: ixor
    //   1783: istore #13
    //   1785: goto -> 228
    //   1788: pop2
    //   1789: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1794: iconst_1
    //   1795: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)Lak;
    //   1800: pop
    //   1801: goto -> 515
    //   1804: ldc_w -1590269398
    //   1807: ldc_w 1357826361
    //   1810: dup2
    //   1811: ixor
    //   1812: ishl
    //   1813: iand
    //   1814: ldc_w -1573127527
    //   1817: ior
    //   1818: ldc_w -1497628737
    //   1821: iand
    //   1822: istore #13
    //   1824: goto -> 535
    //   1827: pop2
    //   1828: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1833: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lak;
    //   1838: pop
    //   1839: aload #7
    //   1841: <illegal opcode> JNT : ()Lpw;
    //   1846: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lak;
    //   1851: pop
    //   1852: aload #7
    //   1854: ldc_w 764935910
    //   1857: ldc_w -449648262
    //   1860: ishl
    //   1861: ldc_w -1744830464
    //   1864: ixor
    //   1865: ldc_w 'ીీీீఠԀΠΠੀૠఠਠ஠ఀੀ΀ઠઠΠଠఀೠீీ஠஀ਠୀૠ੠஀ీ'
    //   1868: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1873: checkcast java/lang/StringBuilder
    //   1876: goto -> 1772
    //   1879: iload #13
    //   1881: ldc_w 281272218
    //   1884: iadd
    //   1885: ldc_w 808282787
    //   1888: isub
    //   1889: ldc_w 1202340536
    //   1892: isub
    //   1893: ldc_w 1892407006
    //   1896: ixor
    //   1897: ldc_w 1797856031
    //   1900: iadd
    //   1901: ldc_w 633189934
    //   1904: iadd
    //   1905: lookupswitch default -> 664, -1413919694 -> 1656, -1318953730 -> 664, -1191241913 -> 458
    //   1940: ldc_w -738314691
    //   1943: dup
    //   1944: ldc_w -810907405
    //   1947: iadd
    //   1948: ishr
    //   1949: ldc_w -1472285957
    //   1952: ixor
    //   1953: istore #13
    //   1955: goto -> 535
    //   1958: pop2
    //   1959: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1964: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   1969: iload #10
    //   1971: <illegal opcode> JNT : (Ljava/lang/Object;I)Ljava/lang/StringBuilder;
    //   1976: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1981: goto -> 2251
    //   1984: pop2
    //   1985: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   1990: aload #8
    //   1992: iload #9
    //   1994: iconst_1
    //   1995: if_icmple -> 1699
    //   1998: iload #9
    //   2000: istore #10
    //   2002: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2007: checkcast java/lang/StringBuilder
    //   2010: ldc_w -411903817
    //   2013: ldc_w -1021378254
    //   2016: dup
    //   2017: ishr
    //   2018: ishl
    //   2019: ldc_w -1184081024
    //   2022: ixor
    //   2023: ldc_w '심쒌'
    //   2026: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2031: checkcast java/lang/StringBuilder
    //   2034: goto -> 288
    //   2037: swap
    //   2038: ldc_w 581169958
    //   2041: dup
    //   2042: ishl
    //   2043: bipush #6
    //   2045: ior
    //   2046: ldc_w 50475102
    //   2049: iand
    //   2050: dup2
    //   2051: if_icmpge -> 596
    //   2054: pop
    //   2055: dup2
    //   2056: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2061: dup
    //   2062: ldc_w 65532
    //   2065: iand
    //   2066: iconst_2
    //   2067: ishr
    //   2068: swap
    //   2069: bipush #14
    //   2071: ishl
    //   2072: ior
    //   2073: sipush #186
    //   2076: isub
    //   2077: bipush #79
    //   2079: ixor
    //   2080: dup
    //   2081: ldc 65528
    //   2083: iand
    //   2084: iconst_3
    //   2085: ishr
    //   2086: swap
    //   2087: bipush #13
    //   2089: ishl
    //   2090: ior
    //   2091: dup
    //   2092: ldc_w 65024
    //   2095: iand
    //   2096: bipush #9
    //   2098: ishr
    //   2099: swap
    //   2100: bipush #7
    //   2102: ishl
    //   2103: ior
    //   2104: i2c
    //   2105: dup
    //   2106: dup2_x2
    //   2107: pop2
    //   2108: dup2_x2
    //   2109: dup2_x1
    //   2110: pop2
    //   2111: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2116: pop
    //   2117: ldc_w 2098468588
    //   2120: dup
    //   2121: ior
    //   2122: iconst_1
    //   2123: ior
    //   2124: ldc_w -2132063983
    //   2127: iand
    //   2128: iadd
    //   2129: swap
    //   2130: goto -> 3
    //   2133: swap
    //   2134: ldc_w 330844488
    //   2137: dup
    //   2138: imul
    //   2139: ldc_w 477766727
    //   2142: ixor
    //   2143: dup2
    //   2144: if_icmpge -> 1788
    //   2147: pop
    //   2148: dup2
    //   2149: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   2154: sipush #185
    //   2157: ixor
    //   2158: sipush #163
    //   2161: isub
    //   2162: bipush #33
    //   2164: ixor
    //   2165: dup
    //   2166: ldc_w 65535
    //   2169: iand
    //   2170: iconst_0
    //   2171: ishr
    //   2172: swap
    //   2173: bipush #16
    //   2175: ishl
    //   2176: ior
    //   2177: bipush #61
    //   2179: ixor
    //   2180: i2c
    //   2181: dup
    //   2182: dup2_x2
    //   2183: pop2
    //   2184: dup2_x2
    //   2185: dup2_x1
    //   2186: pop2
    //   2187: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   2192: pop
    //   2193: ldc_w 894251163
    //   2196: ldc_w 1851243648
    //   2199: ishl
    //   2200: iconst_0
    //   2201: ior
    //   2202: ldc_w 1109544449
    //   2205: iand
    //   2206: iadd
    //   2207: swap
    //   2208: goto -> 2133
    //   2211: pop2
    //   2212: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2217: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Lak;
    //   2222: pop
    //   2223: aload #7
    //   2225: ldc_w 1860621015
    //   2228: ldc_w 1055420291
    //   2231: swap
    //   2232: imul
    //   2233: ldc_w -94298875
    //   2236: ixor
    //   2237: ldc_w '膀䆁䆁Ɓㆁꅽ醀톀ᆀ熀冀ㆁ텼冀膁䆁텼ᅽ䆀醀ㆁㆀↁ䆀ᆀƁƁ冀䆁冀膁䆁冀ↁᆀ솀憀ſꆀㆀŽ慽ſㅿ䆁ƁƁⅿ텾ſ醁ᆁŽ酿ꅾꅿ慾兽醀冁膁ㅿ솀兽酿ↁ兾慿酿놀톀膁ꆀᅿᅾ녾憀熀兼ㅽ慾ㆁ醀ꆁ冀兼ㅽ䅾ᅽŽⅽ䅽膀䆁䆁Ɓㆁㆀ䆀䆀醀ㆁㆀↁ䆀ᆀƁƁㆀ톀醀ㆀㆁᅽㅽ兽ⅽㅽ腽ᅽ䅽兽ㅽ兽煽ⅽ兽Ž兽慽煽ⅽⅽ兽憀Žᅽↀ憀ŽŽㆀ冀ᅽ腽兽Ž酽ᅽ冀ㅽㆀᅽ煽酽腽兽ⅽⅽ酽慽ㆀ慽煽Ɓ熀憀ↁ톀ᆀ䆁텽熁冀ↀƁ慼ᆁ冁ᆀ솀醀䆁醁텽솀ㆁㆁ솀冀ㆁㆁ慼熁醀䆀䆁膀텽腽Ž慼膀冀醀熀膀䆁텽腽Ž'
    //   2240: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2245: checkcast java/lang/StringBuilder
    //   2248: goto -> 1756
    //   2251: astore #12
    //   2253: astore #11
    //   2255: <illegal opcode> JNT : ()Ljava/lang/Object;
    //   2260: checkcast java/lang/StringBuilder
    //   2263: aload #11
    //   2265: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   2270: aload #12
    //   2272: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   2277: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   2282: iconst_1
    //   2283: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)Lak;
    //   2288: pop
    //   2289: dload_2
    //   2290: dconst_0
    //   2291: dcmpl
    //   2292: ifle -> 634
    //   2295: aload #7
    //   2297: ldc_w -2046423969
    //   2300: ldc_w -1046952523
    //   2303: ishr
    //   2304: sipush #-976
    //   2307: ixor
    //   2308: ldc_w 'А萈䐎쐌䐍萚'
    //   2311: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2316: checkcast java/lang/StringBuilder
    //   2319: goto -> 3
  }
  
  public void vw() {
    // Byte code:
    //   0: goto -> 3
    //   3: goto -> 6
    //   6: aload_0
    //   7: iconst_0
    //   8: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   13: aload_0
    //   14: iconst_0
    //   15: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   20: aload_0
    //   21: lconst_0
    //   22: <illegal opcode> JNT : (Ljava/lang/Object;J)V
    //   27: aload_0
    //   28: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/util/Map;
    //   33: <illegal opcode> JNT : (Ljava/lang/Object;)V
    //   38: aload_0
    //   39: iconst_0
    //   40: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   45: aload_0
    //   46: iconst_0
    //   47: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   52: aload_0
    //   53: iconst_0
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   59: aload_0
    //   60: iconst_0
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   66: aload_0
    //   67: iconst_0
    //   68: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   73: aload_0
    //   74: iconst_0
    //   75: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   80: aload_0
    //   81: iconst_m1
    //   82: <illegal opcode> JNT : (Ljava/lang/Object;I)V
    //   87: aload_0
    //   88: ldc_w ''
    //   91: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/String;)V
    //   96: aload_0
    //   97: iconst_0
    //   98: <illegal opcode> JNT : (Ljava/lang/Object;Z)V
    //   103: aload_0
    //   104: <illegal opcode> JNT : ()Ljava/util/Map;
    //   109: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/util/Map;)V
    //   114: return
  }
  
  public boolean hvu(class_1799 paramclass_1799) {
    // Byte code:
    //   0: goto -> 41
    //   3: iconst_0
    //   4: ireturn
    //   5: aload_1
    //   6: ifnull -> 103
    //   9: aload_1
    //   10: <illegal opcode> JNT : (Ljava/lang/Object;)Z
    //   15: ifeq -> 21
    //   18: goto -> 103
    //   21: ldc_w 586660615
    //   24: dup
    //   25: dup2
    //   26: isub
    //   27: ixor
    //   28: ishl
    //   29: ldc_w -1058654165
    //   32: ior
    //   33: ldc_w -890881809
    //   36: iand
    //   37: istore_3
    //   38: goto -> 122
    //   41: ldc_w 855046885
    //   44: istore_3
    //   45: goto -> 5
    //   48: pop2
    //   49: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   54: <illegal opcode> JNT : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   59: ireturn
    //   60: aload_1
    //   61: <illegal opcode> JNT : (Ljava/lang/Object;)Lnet/minecraft/class_1792;
    //   66: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   71: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/String;
    //   76: astore_2
    //   77: aload_2
    //   78: ldc_w 1900573189
    //   81: ldc_w -1933558004
    //   84: ixor
    //   85: ldc_w -41399031
    //   88: ixor
    //   89: ldc_w '氕䀕琕倕䰕㐕栕ᰕ⠕尕耕'
    //   92: <illegal opcode> JNT : (Ljava/lang/Object;)Ljava/lang/Object;
    //   97: checkcast java/lang/StringBuilder
    //   100: goto -> 172
    //   103: ldc_w 139142904
    //   106: ldc_w 2045174107
    //   109: ixor
    //   110: ldc_w -2140008236
    //   113: ior
    //   114: ldc_w -2072602411
    //   117: iand
    //   118: istore_3
    //   119: goto -> 122
    //   122: iload_3
    //   123: ldc_w 608676601
    //   126: isub
    //   127: ldc_w 617106239
    //   130: ixor
    //   131: ldc_w 1920846865
    //   134: isub
    //   135: ldc_w 298541589
    //   138: iadd
    //   139: ldc_w 53060114
    //   142: isub
    //   143: ldc_w 1694647036
    //   146: iadd
    //   147: lookupswitch default -> 3, -2088960645 -> 60, 2047665617 -> 3
    //   172: swap
    //   173: ldc_w -1633380006
    //   176: dup
    //   177: ldc_w -567234110
    //   180: isub
    //   181: imul
    //   182: ldc_w 461980539
    //   185: ixor
    //   186: dup2
    //   187: if_icmpge -> 48
    //   190: pop
    //   191: dup2
    //   192: <illegal opcode> JNT : (Ljava/lang/Object;I)C
    //   197: sipush #175
    //   200: ixor
    //   201: sipush #183
    //   204: isub
    //   205: dup
    //   206: ldc_w 64512
    //   209: iand
    //   210: bipush #10
    //   212: ishr
    //   213: swap
    //   214: bipush #6
    //   216: ishl
    //   217: ior
    //   218: bipush #102
    //   220: isub
    //   221: iconst_2
    //   222: isub
    //   223: i2c
    //   224: dup
    //   225: dup2_x2
    //   226: pop2
    //   227: dup2_x2
    //   228: dup2_x1
    //   229: pop2
    //   230: <illegal opcode> JNT : (Ljava/lang/Object;IC)V
    //   235: pop
    //   236: ldc_w -227974256
    //   239: ldc_w 965416804
    //   242: isub
    //   243: iconst_1
    //   244: ior
    //   245: ldc_w 50434049
    //   248: iand
    //   249: iadd
    //   250: swap
    //   251: goto -> 172
  }
  
  public static Object 0(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1034
    //   3: isub
    //   4: goto -> 59
    //   7: ldc_w 49152
    //   10: goto -> 621
    //   13: ldc_w 2136752857
    //   16: goto -> 220
    //   19: iand
    //   20: goto -> 1160
    //   23: ishl
    //   24: goto -> 881
    //   27: isub
    //   28: goto -> 224
    //   31: ishl
    //   32: goto -> 1054
    //   35: bipush #66
    //   37: goto -> 27
    //   40: pop
    //   41: goto -> 849
    //   44: ldc_w 711420931
    //   47: goto -> 669
    //   50: ixor
    //   51: goto -> 1174
    //   54: bipush #62
    //   56: goto -> 681
    //   59: ldc_w 1218658846
    //   62: goto -> 768
    //   65: bipush #101
    //   67: goto -> 696
    //   70: sipush #240
    //   73: goto -> 116
    //   76: aload_2
    //   77: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   80: goto -> 106
    //   83: ldc_w 795168734
    //   86: goto -> 398
    //   89: ixor
    //   90: goto -> 35
    //   93: iadd
    //   94: goto -> 563
    //   97: bipush #71
    //   99: goto -> 569
    //   102: ixor
    //   103: goto -> 1269
    //   106: astore_0
    //   107: new java/lang/invoke/MutableCallSite
    //   110: dup
    //   111: aload_0
    //   112: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   115: areturn
    //   116: isub
    //   117: goto -> 806
    //   120: dup2
    //   121: invokevirtual charAt : (I)C
    //   124: goto -> 714
    //   127: ishr
    //   128: swap
    //   129: bipush #12
    //   131: goto -> 746
    //   134: dup2
    //   135: goto -> 1242
    //   138: ior
    //   139: goto -> 1378
    //   142: ixor
    //   143: goto -> 1068
    //   146: getstatic mob.mom : [Ljava/lang/invoke/MethodHandle;
    //   149: iload #10
    //   151: goto -> 256
    //   154: ldc_w 2066548596
    //   157: goto -> 1164
    //   160: i2c
    //   161: goto -> 625
    //   164: ishr
    //   165: goto -> 1343
    //   168: ldc_w 1316164180
    //   171: goto -> 1289
    //   174: goto -> 241
    //   177: dup
    //   178: dup2_x2
    //   179: pop2
    //   180: dup2_x2
    //   181: dup2_x1
    //   182: pop2
    //   183: invokevirtual setCharAt : (IC)V
    //   186: goto -> 802
    //   189: isub
    //   190: goto -> 300
    //   193: new java/lang/UnsupportedOperationException
    //   196: dup
    //   197: ldc_w 'Unsupported handle type!'
    //   200: invokespecial <init> : (Ljava/lang/String;)V
    //   203: athrow
    //   204: ldc_w 463793423
    //   207: goto -> 659
    //   210: ishr
    //   211: swap
    //   212: iconst_1
    //   213: goto -> 1195
    //   216: dup
    //   217: goto -> 480
    //   220: dup
    //   221: goto -> 23
    //   224: dup
    //   225: goto -> 232
    //   228: iand
    //   229: goto -> 1029
    //   232: ldc_w 65532
    //   235: goto -> 1265
    //   238: goto -> 541
    //   241: swap
    //   242: dup
    //   243: invokevirtual length : ()I
    //   246: swap
    //   247: dup_x2
    //   248: pop
    //   249: goto -> 887
    //   252: dup
    //   253: goto -> 1234
    //   256: ldc_w 865924980
    //   259: goto -> 917
    //   262: aload_3
    //   263: iconst_4
    //   264: aaload
    //   265: checkcast java/lang/Integer
    //   268: invokevirtual intValue : ()I
    //   271: istore #10
    //   273: goto -> 146
    //   276: iconst_2
    //   277: goto -> 1203
    //   280: ishl
    //   281: goto -> 138
    //   284: ldc_w 92306009
    //   287: goto -> 345
    //   290: iadd
    //   291: goto -> 925
    //   294: ldc_w 65534
    //   297: goto -> 515
    //   300: bipush #103
    //   302: goto -> 1082
    //   305: ior
    //   306: goto -> 1356
    //   309: iconst_0
    //   310: goto -> 772
    //   313: dup
    //   314: goto -> 339
    //   317: ldc_w 1042638648
    //   320: goto -> 102
    //   323: dup
    //   324: getstatic mob.mom : [Ljava/lang/invoke/MethodHandle;
    //   327: swap
    //   328: iload #10
    //   330: goto -> 451
    //   333: ldc_w 1112651792
    //   336: goto -> 810
    //   339: ldc_w 65520
    //   342: goto -> 798
    //   345: iadd
    //   346: goto -> 1062
    //   349: if_icmpge -> 583
    //   352: goto -> 947
    //   355: ior
    //   356: goto -> 814
    //   359: pop2
    //   360: invokevirtual toString : ()Ljava/lang/String;
    //   363: ldc mob
    //   365: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   368: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   371: astore #6
    //   373: aload_3
    //   374: iconst_3
    //   375: aaload
    //   376: checkcast java/lang/String
    //   379: new java/lang/StringBuilder
    //   382: dup
    //   383: dup2_x1
    //   384: pop2
    //   385: invokespecial <init> : (Ljava/lang/String;)V
    //   388: ldc_w 1896740720
    //   391: goto -> 1274
    //   394: iand
    //   395: goto -> 1003
    //   398: ixor
    //   399: goto -> 541
    //   402: iadd
    //   403: goto -> 1254
    //   406: iconst_4
    //   407: goto -> 127
    //   410: isub
    //   411: goto -> 573
    //   414: ldc_w -207804303
    //   417: goto -> 457
    //   420: ldc_w 648676413
    //   423: goto -> 142
    //   426: dup
    //   427: goto -> 294
    //   430: bipush #32
    //   432: goto -> 50
    //   435: ldc_w 32768
    //   438: goto -> 228
    //   441: ldc_w -1797258861
    //   444: goto -> 529
    //   447: isub
    //   448: goto -> 653
    //   451: ldc_w 865924980
    //   454: goto -> 511
    //   457: dup
    //   458: goto -> 1297
    //   461: ldc_w 1851282976
    //   464: goto -> 410
    //   467: ishr
    //   468: swap
    //   469: bipush #15
    //   471: goto -> 559
    //   474: ldc_w 1307173976
    //   477: goto -> 700
    //   480: ldc 65528
    //   482: goto -> 1058
    //   485: aload_0
    //   486: aload #7
    //   488: aload #6
    //   490: invokevirtual findConstructor : (Ljava/lang/Class;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   493: goto -> 323
    //   496: dup2
    //   497: invokevirtual charAt : (I)C
    //   500: goto -> 1096
    //   503: ixor
    //   504: goto -> 313
    //   507: isub
    //   508: goto -> 168
    //   511: iadd
    //   512: goto -> 721
    //   515: iand
    //   516: goto -> 959
    //   519: ldc_w 137616164
    //   522: goto -> 507
    //   525: iadd
    //   526: goto -> 843
    //   529: iand
    //   530: goto -> 1339
    //   533: dup
    //   534: goto -> 1014
    //   537: iadd
    //   538: goto -> 154
    //   541: swap
    //   542: dup
    //   543: invokevirtual length : ()I
    //   546: swap
    //   547: dup_x2
    //   548: pop
    //   549: goto -> 955
    //   552: ishr
    //   553: swap
    //   554: bipush #13
    //   556: goto -> 31
    //   559: ishl
    //   560: goto -> 1374
    //   563: sipush #231
    //   566: goto -> 1311
    //   569: iadd
    //   570: goto -> 65
    //   573: ldc_w 1717723314
    //   576: goto -> 1280
    //   579: pop
    //   580: goto -> 120
    //   583: pop2
    //   584: invokevirtual toString : ()Ljava/lang/String;
    //   587: astore #5
    //   589: aload_3
    //   590: iconst_2
    //   591: aaload
    //   592: checkcast java/lang/String
    //   595: new java/lang/StringBuilder
    //   598: dup
    //   599: dup2_x1
    //   600: pop2
    //   601: invokespecial <init> : (Ljava/lang/String;)V
    //   604: ldc_w 100860707
    //   607: goto -> 533
    //   610: pop
    //   611: goto -> 414
    //   614: ishr
    //   615: swap
    //   616: bipush #15
    //   618: goto -> 280
    //   621: iand
    //   622: goto -> 1103
    //   625: dup
    //   626: dup2_x2
    //   627: pop2
    //   628: dup2_x2
    //   629: dup2_x1
    //   630: pop2
    //   631: invokevirtual setCharAt : (IC)V
    //   634: goto -> 610
    //   637: ldc_w 1074553751
    //   640: goto -> 1293
    //   643: iconst_0
    //   644: goto -> 355
    //   647: ldc_w 65534
    //   650: goto -> 19
    //   653: ldc_w 1472482167
    //   656: goto -> 943
    //   659: iadd
    //   660: goto -> 317
    //   663: sipush #142
    //   666: goto -> 794
    //   669: iadd
    //   670: goto -> 708
    //   673: ior
    //   674: goto -> 333
    //   677: ior
    //   678: goto -> 441
    //   681: isub
    //   682: goto -> 1333
    //   685: bipush #65
    //   687: goto -> 93
    //   690: ishr
    //   691: swap
    //   692: iconst_2
    //   693: goto -> 1257
    //   696: isub
    //   697: goto -> 54
    //   700: iadd
    //   701: goto -> 461
    //   704: ixor
    //   705: goto -> 1108
    //   708: ldc_w 1485623875
    //   711: goto -> 704
    //   714: sipush #240
    //   717: isub
    //   718: goto -> 1351
    //   721: ldc_w 648676413
    //   724: goto -> 782
    //   727: i2c
    //   728: goto -> 177
    //   731: aload_0
    //   732: aload #7
    //   734: aload #5
    //   736: aload #6
    //   738: ldc mob
    //   740: invokevirtual findSpecial : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   743: goto -> 323
    //   746: ishl
    //   747: goto -> 1230
    //   750: iadd
    //   751: goto -> 174
    //   754: pop
    //   755: goto -> 496
    //   758: ldc_w 4231687
    //   761: goto -> 951
    //   764: ixor
    //   765: goto -> 519
    //   768: iadd
    //   769: goto -> 474
    //   772: ior
    //   773: goto -> 758
    //   776: ldc_w 1494039414
    //   779: goto -> 1179
    //   782: ixor
    //   783: goto -> 637
    //   786: iadd
    //   787: goto -> 204
    //   790: ior
    //   791: goto -> 160
    //   794: iadd
    //   795: goto -> 426
    //   798: iand
    //   799: goto -> 406
    //   802: pop
    //   803: goto -> 13
    //   806: i2c
    //   807: goto -> 931
    //   810: iand
    //   811: goto -> 241
    //   814: ldc_w 1436477928
    //   817: goto -> 394
    //   820: isub
    //   821: goto -> 44
    //   824: ldc_w 1798903316
    //   827: goto -> 907
    //   830: ldc_w 1252729877
    //   833: goto -> 820
    //   836: dup2
    //   837: invokevirtual charAt : (I)C
    //   840: goto -> 1022
    //   843: ldc_w 1042638648
    //   846: goto -> 1078
    //   849: aload_3
    //   850: iconst_0
    //   851: aaload
    //   852: checkcast java/lang/Integer
    //   855: invokevirtual intValue : ()I
    //   858: istore #4
    //   860: aload_3
    //   861: iconst_1
    //   862: aaload
    //   863: checkcast java/lang/String
    //   866: new java/lang/StringBuilder
    //   869: dup
    //   870: dup2_x1
    //   871: pop2
    //   872: invokespecial <init> : (Ljava/lang/String;)V
    //   875: ldc_w 795168734
    //   878: goto -> 252
    //   881: ldc_w -1308622847
    //   884: goto -> 1301
    //   887: dup2
    //   888: goto -> 971
    //   891: bipush #105
    //   893: goto -> 1261
    //   896: bipush #79
    //   898: goto -> 189
    //   901: ldc_w 578150013
    //   904: goto -> 3
    //   907: ldc_w 99546446
    //   910: goto -> 1214
    //   913: dup
    //   914: goto -> 647
    //   917: iadd
    //   918: goto -> 420
    //   921: ixor
    //   922: goto -> 685
    //   925: ldc_w 1494039414
    //   928: goto -> 447
    //   931: dup
    //   932: dup2_x2
    //   933: pop2
    //   934: dup2_x2
    //   935: dup2_x1
    //   936: pop2
    //   937: invokevirtual setCharAt : (IC)V
    //   940: goto -> 1191
    //   943: ixor
    //   944: goto -> 1086
    //   947: pop
    //   948: goto -> 836
    //   951: iand
    //   952: goto -> 750
    //   955: dup2
    //   956: goto -> 349
    //   959: iconst_1
    //   960: goto -> 467
    //   963: isub
    //   964: goto -> 1168
    //   967: ixor
    //   968: goto -> 164
    //   971: if_icmpge -> 983
    //   974: goto -> 579
    //   977: ldc_w 463793423
    //   980: goto -> 525
    //   983: pop2
    //   984: invokevirtual toString : ()Ljava/lang/String;
    //   987: iconst_0
    //   988: ldc mob
    //   990: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   993: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   996: astore #7
    //   998: iload #4
    //   1000: goto -> 901
    //   1003: swap
    //   1004: dup
    //   1005: invokevirtual length : ()I
    //   1008: swap
    //   1009: dup_x2
    //   1010: pop
    //   1011: goto -> 134
    //   1014: isub
    //   1015: goto -> 643
    //   1018: ior
    //   1019: goto -> 896
    //   1022: sipush #176
    //   1025: iadd
    //   1026: goto -> 1225
    //   1029: bipush #15
    //   1031: goto -> 210
    //   1034: goto -> 262
    //   1037: aload_0
    //   1038: aload #7
    //   1040: aload #5
    //   1042: aload #6
    //   1044: invokevirtual findVirtual : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1047: goto -> 323
    //   1050: iconst_3
    //   1051: goto -> 552
    //   1054: ior
    //   1055: goto -> 1305
    //   1058: iand
    //   1059: goto -> 1050
    //   1062: ldc_w 218190685
    //   1065: goto -> 1210
    //   1068: ldc_w 1074553751
    //   1071: goto -> 290
    //   1074: ixor
    //   1075: goto -> 913
    //   1078: ixor
    //   1079: goto -> 1187
    //   1082: ixor
    //   1083: goto -> 430
    //   1086: ldc_w 137616164
    //   1089: goto -> 963
    //   1092: dup
    //   1093: goto -> 435
    //   1096: sipush #236
    //   1099: isub
    //   1100: goto -> 97
    //   1103: bipush #14
    //   1105: goto -> 690
    //   1108: lookupswitch default -> 193, 341081630 -> 731, 692746859 -> 1037, 1226046573 -> 1361, 1419804240 -> 485, 1937644271 -> 1037
    //   1160: iconst_1
    //   1161: goto -> 614
    //   1164: iadd
    //   1165: goto -> 977
    //   1168: ldc_w 1316164180
    //   1171: goto -> 537
    //   1174: bipush #87
    //   1176: goto -> 1074
    //   1179: isub
    //   1180: goto -> 1248
    //   1183: iadd
    //   1184: goto -> 1199
    //   1187: aaload
    //   1188: goto -> 1382
    //   1191: pop
    //   1192: goto -> 824
    //   1195: ishl
    //   1196: goto -> 1018
    //   1199: iconst_0
    //   1200: goto -> 673
    //   1203: ishr
    //   1204: swap
    //   1205: bipush #14
    //   1207: goto -> 1347
    //   1210: ixor
    //   1211: goto -> 830
    //   1214: dup2
    //   1215: iushr
    //   1216: goto -> 967
    //   1219: ldc_w 2066548596
    //   1222: goto -> 786
    //   1225: bipush #88
    //   1227: goto -> 89
    //   1230: ior
    //   1231: goto -> 216
    //   1234: ior
    //   1235: goto -> 83
    //   1238: isub
    //   1239: goto -> 1092
    //   1242: if_icmpge -> 359
    //   1245: goto -> 754
    //   1248: ldc_w 1472482167
    //   1251: goto -> 764
    //   1254: goto -> 1003
    //   1257: ishl
    //   1258: goto -> 790
    //   1261: isub
    //   1262: goto -> 70
    //   1265: iand
    //   1266: goto -> 276
    //   1269: swap
    //   1270: aastore
    //   1271: goto -> 76
    //   1274: ldc_w 1283329050
    //   1277: goto -> 1183
    //   1280: ixor
    //   1281: goto -> 284
    //   1284: bipush #12
    //   1286: goto -> 1238
    //   1289: iadd
    //   1290: goto -> 1219
    //   1293: iadd
    //   1294: goto -> 776
    //   1297: ior
    //   1298: goto -> 309
    //   1301: ixor
    //   1302: goto -> 402
    //   1305: sipush #130
    //   1308: goto -> 1323
    //   1311: ixor
    //   1312: goto -> 663
    //   1315: ixor
    //   1316: goto -> 727
    //   1319: isub
    //   1320: goto -> 1284
    //   1323: isub
    //   1324: goto -> 891
    //   1327: sipush #196
    //   1330: goto -> 1315
    //   1333: sipush #229
    //   1336: goto -> 921
    //   1339: iadd
    //   1340: goto -> 238
    //   1343: iconst_1
    //   1344: goto -> 677
    //   1347: ishl
    //   1348: goto -> 305
    //   1351: bipush #102
    //   1353: goto -> 1319
    //   1356: bipush #17
    //   1358: goto -> 503
    //   1361: aload_0
    //   1362: aload #7
    //   1364: aload #5
    //   1366: aload #6
    //   1368: invokevirtual findStatic : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1371: goto -> 323
    //   1374: ior
    //   1375: goto -> 1327
    //   1378: dup
    //   1379: goto -> 7
    //   1382: dup
    //   1383: ifnonnull -> 323
    //   1386: goto -> 40
  }
  
  public static Object 1(MethodHandles.Lookup paramLookup, String paramString, MethodType paramMethodType, Object... paramVarArgs) {
    // Byte code:
    //   0: goto -> 1325
    //   3: ldc_w 1555237500
    //   6: goto -> 155
    //   9: bipush #123
    //   11: goto -> 770
    //   14: ldc_w 858687795
    //   17: goto -> 90
    //   20: isub
    //   21: goto -> 514
    //   24: ishr
    //   25: goto -> 195
    //   28: ixor
    //   29: goto -> 1273
    //   32: ldc_w 394309253
    //   35: goto -> 920
    //   38: dup
    //   39: ldc_w 65472
    //   42: goto -> 299
    //   45: ldc_w 1924722082
    //   48: goto -> 319
    //   51: dup
    //   52: goto -> 441
    //   55: iconst_0
    //   56: goto -> 1064
    //   59: ishr
    //   60: swap
    //   61: bipush #11
    //   63: goto -> 1149
    //   66: isub
    //   67: goto -> 1093
    //   70: bipush #37
    //   72: iadd
    //   73: goto -> 889
    //   76: invokevirtual findSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   79: goto -> 1085
    //   82: ior
    //   83: goto -> 228
    //   86: iadd
    //   87: goto -> 1126
    //   90: isub
    //   91: goto -> 289
    //   94: goto -> 650
    //   97: bipush #117
    //   99: goto -> 363
    //   102: sipush #139
    //   105: goto -> 213
    //   108: dup
    //   109: goto -> 914
    //   112: i2c
    //   113: goto -> 1417
    //   116: dup
    //   117: goto -> 1132
    //   120: ldc_w 1518109080
    //   123: goto -> 550
    //   126: if_icmpge -> 240
    //   129: goto -> 132
    //   132: pop
    //   133: goto -> 1306
    //   136: sipush #203
    //   139: goto -> 295
    //   142: dup
    //   143: goto -> 625
    //   146: ixor
    //   147: goto -> 526
    //   150: bipush #13
    //   152: goto -> 1267
    //   155: ixor
    //   156: goto -> 1382
    //   159: ior
    //   160: goto -> 108
    //   163: invokevirtual findStaticSetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   166: goto -> 1085
    //   169: ldc_w 1684207400
    //   172: goto -> 1350
    //   175: sipush #230
    //   178: isub
    //   179: goto -> 452
    //   182: ior
    //   183: goto -> 285
    //   186: iadd
    //   187: goto -> 980
    //   190: iadd
    //   191: ixor
    //   192: goto -> 1238
    //   195: iconst_0
    //   196: goto -> 510
    //   199: iadd
    //   200: goto -> 3
    //   203: dup
    //   204: getstatic mob.mom : [Ljava/lang/invoke/MethodHandle;
    //   207: swap
    //   208: iload #10
    //   210: goto -> 32
    //   213: iadd
    //   214: goto -> 390
    //   217: ishr
    //   218: swap
    //   219: bipush #6
    //   221: goto -> 632
    //   224: iand
    //   225: goto -> 367
    //   228: sipush #128
    //   231: goto -> 562
    //   234: ldc_w -252763190
    //   237: goto -> 743
    //   240: pop2
    //   241: invokevirtual toString : ()Ljava/lang/String;
    //   244: ldc mob
    //   246: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   249: invokestatic fromMethodDescriptorString : (Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/invoke/MethodType;
    //   252: invokevirtual returnType : ()Ljava/lang/Class;
    //   255: astore #7
    //   257: aload_0
    //   258: aload #6
    //   260: aload #5
    //   262: aload #7
    //   264: iload #4
    //   266: goto -> 879
    //   269: iadd
    //   270: goto -> 1367
    //   273: invokevirtual findGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   276: goto -> 1085
    //   279: ishr
    //   280: swap
    //   281: iconst_0
    //   282: goto -> 1216
    //   285: iconst_1
    //   286: goto -> 1354
    //   289: ldc_w 595403475
    //   292: goto -> 805
    //   295: iadd
    //   296: goto -> 1321
    //   299: iand
    //   300: bipush #6
    //   302: goto -> 1398
    //   305: bipush #83
    //   307: ixor
    //   308: goto -> 136
    //   311: isub
    //   312: goto -> 1068
    //   315: aaload
    //   316: goto -> 1167
    //   319: iadd
    //   320: goto -> 169
    //   323: iconst_0
    //   324: istore #11
    //   326: aload_3
    //   327: iconst_4
    //   328: aaload
    //   329: checkcast java/lang/Integer
    //   332: invokevirtual intValue : ()I
    //   335: istore #10
    //   337: goto -> 934
    //   340: ldc_w 64512
    //   343: goto -> 224
    //   346: ixor
    //   347: goto -> 864
    //   350: pop
    //   351: goto -> 492
    //   354: ishl
    //   355: ior
    //   356: goto -> 961
    //   359: iadd
    //   360: goto -> 615
    //   363: isub
    //   364: goto -> 1313
    //   367: bipush #10
    //   369: goto -> 217
    //   372: nop
    //   373: nop
    //   374: nop
    //   375: nop
    //   376: nop
    //   377: athrow
    //   378: ishr
    //   379: swap
    //   380: iconst_5
    //   381: goto -> 354
    //   384: sipush #247
    //   387: goto -> 791
    //   390: sipush #235
    //   393: goto -> 186
    //   396: ixor
    //   397: goto -> 858
    //   400: iadd
    //   401: goto -> 1232
    //   404: ldc_w 1901076059
    //   407: goto -> 1032
    //   410: pop2
    //   411: invokevirtual toString : ()Ljava/lang/String;
    //   414: astore #5
    //   416: aload_3
    //   417: iconst_2
    //   418: aaload
    //   419: checkcast java/lang/String
    //   422: new java/lang/StringBuilder
    //   425: dup
    //   426: dup2_x1
    //   427: pop2
    //   428: invokespecial <init> : (Ljava/lang/String;)V
    //   431: ldc_w -1028512615
    //   434: goto -> 1048
    //   437: i2c
    //   438: goto -> 116
    //   441: ldc 57344
    //   443: goto -> 1099
    //   446: ldc_w 1924722082
    //   449: goto -> 1107
    //   452: dup
    //   453: ldc_w 65472
    //   456: goto -> 571
    //   459: dup
    //   460: iadd
    //   461: goto -> 24
    //   464: ishl
    //   465: ior
    //   466: goto -> 175
    //   469: ldc_w -1742262271
    //   472: goto -> 1284
    //   475: sipush #156
    //   478: goto -> 1111
    //   481: ldc_w 1901076059
    //   484: goto -> 546
    //   487: bipush #7
    //   489: goto -> 903
    //   492: goto -> 1000
    //   495: iadd
    //   496: goto -> 94
    //   499: swap
    //   500: dup
    //   501: invokevirtual length : ()I
    //   504: swap
    //   505: dup_x2
    //   506: pop
    //   507: goto -> 636
    //   510: ior
    //   511: goto -> 520
    //   514: ldc_w 1517816263
    //   517: goto -> 396
    //   520: ldc_w 101937217
    //   523: goto -> 1292
    //   526: ldc_w 1132924963
    //   529: goto -> 359
    //   532: ixor
    //   533: goto -> 974
    //   536: ishl
    //   537: goto -> 1443
    //   540: ldc_w 510409276
    //   543: goto -> 766
    //   546: iadd
    //   547: goto -> 1392
    //   550: ldc_w 95407591
    //   553: dup2
    //   554: isub
    //   555: goto -> 190
    //   558: pop
    //   559: goto -> 1437
    //   562: ixor
    //   563: goto -> 1302
    //   566: bipush #11
    //   568: goto -> 588
    //   571: iand
    //   572: bipush #6
    //   574: goto -> 1078
    //   577: new java/lang/UnsupportedOperationException
    //   580: dup
    //   581: ldc_w 'Unsupported handle type!'
    //   584: invokespecial <init> : (Ljava/lang/String;)V
    //   587: athrow
    //   588: ishr
    //   589: swap
    //   590: iconst_5
    //   591: goto -> 536
    //   594: ixor
    //   595: goto -> 404
    //   598: ixor
    //   599: goto -> 1103
    //   602: iand
    //   603: bipush #7
    //   605: goto -> 1221
    //   608: ldc_w -804150305
    //   611: iand
    //   612: goto -> 495
    //   615: ldc_w 271285349
    //   618: goto -> 86
    //   621: ishl
    //   622: goto -> 885
    //   625: ldc_w 65532
    //   628: iand
    //   629: goto -> 956
    //   632: ishl
    //   633: goto -> 1433
    //   636: dup2
    //   637: goto -> 1328
    //   640: iconst_5
    //   641: goto -> 59
    //   644: bipush #52
    //   646: ixor
    //   647: goto -> 38
    //   650: swap
    //   651: dup
    //   652: invokevirtual length : ()I
    //   655: swap
    //   656: dup_x2
    //   657: pop
    //   658: goto -> 1228
    //   661: swap
    //   662: bipush #14
    //   664: ishl
    //   665: goto -> 82
    //   668: ldc_w 65408
    //   671: goto -> 1250
    //   674: ishr
    //   675: swap
    //   676: bipush #12
    //   678: goto -> 731
    //   681: isub
    //   682: goto -> 1296
    //   685: iadd
    //   686: goto -> 9
    //   689: ldc_w 479894452
    //   692: goto -> 833
    //   695: pop2
    //   696: invokevirtual toString : ()Ljava/lang/String;
    //   699: iconst_0
    //   700: ldc mob
    //   702: invokevirtual getClassLoader : ()Ljava/lang/ClassLoader;
    //   705: invokestatic forName : (Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    //   708: astore #6
    //   710: aload_3
    //   711: iconst_3
    //   712: aaload
    //   713: checkcast java/lang/String
    //   716: new java/lang/StringBuilder
    //   719: dup
    //   720: dup2_x1
    //   721: pop2
    //   722: invokespecial <init> : (Ljava/lang/String;)V
    //   725: ldc_w -811317491
    //   728: goto -> 540
    //   731: ishl
    //   732: goto -> 762
    //   735: ishl
    //   736: goto -> 159
    //   739: pop
    //   740: goto -> 1254
    //   743: imul
    //   744: goto -> 809
    //   747: ishl
    //   748: ior
    //   749: goto -> 1115
    //   752: dup2
    //   753: goto -> 819
    //   756: ldc_w 820790957
    //   759: goto -> 1358
    //   762: ior
    //   763: goto -> 384
    //   766: ishl
    //   767: goto -> 55
    //   770: isub
    //   771: goto -> 1143
    //   774: sipush #138
    //   777: iadd
    //   778: goto -> 112
    //   781: isub
    //   782: goto -> 446
    //   785: ldc_w 1181267941
    //   788: goto -> 532
    //   791: iadd
    //   792: goto -> 1362
    //   795: iand
    //   796: goto -> 269
    //   799: invokevirtual findStaticGetter : (Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;
    //   802: goto -> 1085
    //   805: isub
    //   806: goto -> 874
    //   809: ldc_w -1218220498
    //   812: goto -> 28
    //   815: isub
    //   816: goto -> 689
    //   819: if_icmpge -> 410
    //   822: goto -> 739
    //   825: goto -> 499
    //   828: bipush #49
    //   830: goto -> 1153
    //   833: iadd
    //   834: goto -> 1261
    //   837: pop
    //   838: goto -> 756
    //   841: ishl
    //   842: ior
    //   843: goto -> 853
    //   846: dup2
    //   847: invokevirtual charAt : (I)C
    //   850: goto -> 142
    //   853: dup
    //   854: iconst_0
    //   855: goto -> 1058
    //   858: ldc_w 858687795
    //   861: goto -> 311
    //   864: ldc_w 235096521
    //   867: goto -> 681
    //   870: iand
    //   871: goto -> 640
    //   874: swap
    //   875: aastore
    //   876: goto -> 1243
    //   879: ldc_w 875318681
    //   882: goto -> 199
    //   885: ior
    //   886: goto -> 475
    //   889: dup
    //   890: ldc_w 65408
    //   893: goto -> 602
    //   896: goto -> 1243
    //   899: iadd
    //   900: goto -> 825
    //   903: ishr
    //   904: swap
    //   905: bipush #9
    //   907: goto -> 735
    //   910: ixor
    //   911: goto -> 828
    //   914: ldc_w 65520
    //   917: goto -> 1317
    //   920: isub
    //   921: goto -> 1344
    //   924: isub
    //   925: goto -> 315
    //   928: ldc_w 63488
    //   931: goto -> 952
    //   934: getstatic mob.mom : [Ljava/lang/invoke/MethodHandle;
    //   937: iload #10
    //   939: goto -> 984
    //   942: isub
    //   943: goto -> 45
    //   946: ldc_w 68268369
    //   949: goto -> 795
    //   952: iand
    //   953: goto -> 566
    //   956: iconst_2
    //   957: ishr
    //   958: goto -> 661
    //   961: sipush #228
    //   964: isub
    //   965: goto -> 774
    //   968: ldc_w -2137355605
    //   971: goto -> 1074
    //   974: ldc_w 1441836559
    //   977: goto -> 146
    //   980: dup
    //   981: goto -> 668
    //   984: ldc_w 394309253
    //   987: goto -> 815
    //   990: pop
    //   991: goto -> 846
    //   994: ldc_w 1684207400
    //   997: goto -> 594
    //   1000: aload_3
    //   1001: iconst_0
    //   1002: aaload
    //   1003: checkcast java/lang/Integer
    //   1006: invokevirtual intValue : ()I
    //   1009: istore #4
    //   1011: aload_3
    //   1012: iconst_1
    //   1013: aaload
    //   1014: checkcast java/lang/String
    //   1017: new java/lang/StringBuilder
    //   1020: dup
    //   1021: dup2_x1
    //   1022: pop2
    //   1023: invokespecial <init> : (Ljava/lang/String;)V
    //   1026: ldc_w -2071558837
    //   1029: goto -> 234
    //   1032: iadd
    //   1033: goto -> 1042
    //   1036: iand
    //   1037: bipush #11
    //   1039: goto -> 378
    //   1042: ldc_w 329036809
    //   1045: goto -> 20
    //   1048: ldc_w 1073223409
    //   1051: goto -> 459
    //   1054: ixor
    //   1055: goto -> 1174
    //   1058: iand
    //   1059: bipush #16
    //   1061: goto -> 279
    //   1064: ior
    //   1065: goto -> 1157
    //   1068: ldc_w 595403475
    //   1071: goto -> 924
    //   1074: ishl
    //   1075: goto -> 469
    //   1078: ishr
    //   1079: swap
    //   1080: bipush #10
    //   1082: goto -> 841
    //   1085: iload #11
    //   1087: ifeq -> 203
    //   1090: goto -> 896
    //   1093: ldc_w 1517816263
    //   1096: goto -> 1288
    //   1099: iand
    //   1100: goto -> 150
    //   1103: dup
    //   1104: goto -> 1376
    //   1107: iadd
    //   1108: goto -> 994
    //   1111: ixor
    //   1112: goto -> 97
    //   1115: dup
    //   1116: ldc_w 63488
    //   1119: goto -> 1036
    //   1122: iconst_4
    //   1123: goto -> 674
    //   1126: ldc_w 569976507
    //   1129: goto -> 346
    //   1132: dup2_x2
    //   1133: pop2
    //   1134: dup2_x2
    //   1135: dup2_x1
    //   1136: pop2
    //   1137: invokevirtual setCharAt : (IC)V
    //   1140: goto -> 558
    //   1143: sipush #131
    //   1146: goto -> 598
    //   1149: ishl
    //   1150: goto -> 1163
    //   1153: ixor
    //   1154: goto -> 437
    //   1157: ldc_w 647488975
    //   1160: goto -> 1447
    //   1163: ior
    //   1164: goto -> 51
    //   1167: dup
    //   1168: ifnonnull -> 1085
    //   1171: goto -> 350
    //   1174: lookupswitch default -> 577, 43413581 -> 76, 1164354110 -> 799, 1168195052 -> 273, 1669454116 -> 163
    //   1216: ishl
    //   1217: ior
    //   1218: goto -> 70
    //   1221: ishr
    //   1222: swap
    //   1223: bipush #9
    //   1225: goto -> 747
    //   1228: dup2
    //   1229: goto -> 126
    //   1232: ldc_w 1288076140
    //   1235: goto -> 942
    //   1238: iconst_1
    //   1239: ior
    //   1240: goto -> 608
    //   1243: aload_2
    //   1244: invokevirtual asType : (Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;
    //   1247: goto -> 1334
    //   1250: iand
    //   1251: goto -> 487
    //   1254: dup2
    //   1255: invokevirtual charAt : (I)C
    //   1258: goto -> 305
    //   1261: ldc_w 1288076140
    //   1264: goto -> 781
    //   1267: ishr
    //   1268: swap
    //   1269: iconst_3
    //   1270: goto -> 621
    //   1273: swap
    //   1274: dup
    //   1275: invokevirtual length : ()I
    //   1278: swap
    //   1279: dup_x2
    //   1280: pop
    //   1281: goto -> 752
    //   1284: ixor
    //   1285: goto -> 899
    //   1288: ixor
    //   1289: goto -> 14
    //   1292: iand
    //   1293: goto -> 499
    //   1296: ldc_w 1939882274
    //   1299: goto -> 1054
    //   1302: dup
    //   1303: goto -> 928
    //   1306: dup2
    //   1307: invokevirtual charAt : (I)C
    //   1310: goto -> 644
    //   1313: i2c
    //   1314: goto -> 1405
    //   1317: iand
    //   1318: goto -> 1122
    //   1321: dup
    //   1322: goto -> 340
    //   1325: goto -> 323
    //   1328: if_icmpge -> 695
    //   1331: goto -> 990
    //   1334: astore_0
    //   1335: new java/lang/invoke/MutableCallSite
    //   1338: dup
    //   1339: aload_0
    //   1340: invokespecial <init> : (Ljava/lang/invoke/MethodHandle;)V
    //   1343: areturn
    //   1344: ldc_w 479894452
    //   1347: goto -> 400
    //   1350: ixor
    //   1351: goto -> 481
    //   1354: ior
    //   1355: goto -> 946
    //   1358: dup
    //   1359: goto -> 182
    //   1362: bipush #58
    //   1364: goto -> 910
    //   1367: goto -> 1273
    //   1370: sipush #252
    //   1373: goto -> 685
    //   1376: ldc_w 65504
    //   1379: goto -> 870
    //   1382: ldc_w 1419874739
    //   1385: goto -> 1429
    //   1388: pop
    //   1389: goto -> 120
    //   1392: ldc_w 329036809
    //   1395: goto -> 66
    //   1398: ishr
    //   1399: swap
    //   1400: bipush #10
    //   1402: goto -> 464
    //   1405: dup
    //   1406: dup2_x2
    //   1407: pop2
    //   1408: dup2_x2
    //   1409: dup2_x1
    //   1410: pop2
    //   1411: invokevirtual setCharAt : (IC)V
    //   1414: goto -> 837
    //   1417: dup
    //   1418: dup2_x2
    //   1419: pop2
    //   1420: dup2_x2
    //   1421: dup2_x1
    //   1422: pop2
    //   1423: invokevirtual setCharAt : (IC)V
    //   1426: goto -> 1388
    //   1429: isub
    //   1430: goto -> 785
    //   1433: ior
    //   1434: goto -> 1370
    //   1437: ldc_w 1127417062
    //   1440: goto -> 968
    //   1443: ior
    //   1444: goto -> 102
    //   1447: iand
    //   1448: goto -> 650
  }
  
  public static native void guard();
  
  static {
    Loader.init(mob.class);
  }
}


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\mob.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */