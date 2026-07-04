/*      */ import java.io.IOException;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ final class b
/*      */ {
/*      */   private float[] pgz;
/*      */   private float[] rxd;
/*      */   private float[] fix;
/*      */   private int uyu;
/*      */   private float[] dh;
/*      */   private int xhq;
/*      */   private float vsi;
/*      */   private float[] lod;
/*      */   
/*      */   public b(int channelnumber, float factor, float[] eq0) {
/*   73 */     if (paf == null) {
/*      */       
/*   75 */       paf = xr();
/*   76 */       atq = nu(paf, 16);
/*      */     } 
/*      */     
/*   79 */     this.pgz = new float[512];
/*   80 */     this.rxd = new float[512];
/*   81 */     this.dh = new float[32];
/*   82 */     this.xhq = channelnumber;
/*   83 */     this.vsi = factor;
/*   84 */     mri(this.lod);
/*      */ 
/*      */     
/*   87 */     ui();
/*      */   }
/*      */ 
/*      */   
/*      */   public void mri(float[] eq0) {
/*   92 */     this.lod = eq0;
/*   93 */     if (this.lod == null) {
/*      */       
/*   95 */       this.lod = new float[32];
/*   96 */       for (int i = 0; i < 32; i++)
/*   97 */         this.lod[i] = 1.0F; 
/*      */     } 
/*   99 */     if (this.lod.length < 32)
/*      */     {
/*  101 */       throw new IllegalArgumentException("eq0");
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void ui() {
/*  139 */     for (int p = 0; p < 512; p++) {
/*  140 */       this.rxd[p] = 0.0F; this.pgz[p] = 0.0F;
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  145 */     for (int p2 = 0; p2 < 32; p2++) {
/*  146 */       this.dh[p2] = 0.0F;
/*      */     }
/*  148 */     this.fix = this.pgz;
/*  149 */     this.uyu = 15;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void yu(float sample, int subbandnumber) {
/*  158 */     this.dh[subbandnumber] = this.lod[subbandnumber] * sample;
/*      */   }
/*      */ 
/*      */   
/*      */   public void cfgj(float[] s) {
/*  163 */     for (int i = 31; i >= 0; i--)
/*      */     {
/*  165 */       this.dh[i] = s[i] * this.lod[i];
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void vye() {
/*  197 */     float new_v31 = 0.0F, new_v30 = new_v31, new_v29 = new_v30, new_v28 = new_v29, new_v27 = new_v28, new_v26 = new_v27, new_v25 = new_v26, new_v24 = new_v25, new_v23 = new_v24, new_v22 = new_v23, new_v21 = new_v22, new_v20 = new_v21, new_v19 = new_v20, new_v18 = new_v19, new_v17 = new_v18, new_v16 = new_v17, new_v15 = new_v16, new_v14 = new_v15, new_v13 = new_v14, new_v12 = new_v13, new_v11 = new_v12, new_v10 = new_v11, new_v9 = new_v10, new_v8 = new_v9, new_v7 = new_v8, new_v6 = new_v7, new_v5 = new_v6, new_v4 = new_v5, new_v3 = new_v4, new_v2 = new_v3, new_v1 = new_v2, new_v0 = new_v1;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  207 */     float[] s = this.dh;
/*      */     
/*  209 */     float s0 = s[0];
/*  210 */     float s1 = s[1];
/*  211 */     float s2 = s[2];
/*  212 */     float s3 = s[3];
/*  213 */     float s4 = s[4];
/*  214 */     float s5 = s[5];
/*  215 */     float s6 = s[6];
/*  216 */     float s7 = s[7];
/*  217 */     float s8 = s[8];
/*  218 */     float s9 = s[9];
/*  219 */     float s10 = s[10];
/*  220 */     float s11 = s[11];
/*  221 */     float s12 = s[12];
/*  222 */     float s13 = s[13];
/*  223 */     float s14 = s[14];
/*  224 */     float s15 = s[15];
/*  225 */     float s16 = s[16];
/*  226 */     float s17 = s[17];
/*  227 */     float s18 = s[18];
/*  228 */     float s19 = s[19];
/*  229 */     float s20 = s[20];
/*  230 */     float s21 = s[21];
/*  231 */     float s22 = s[22];
/*  232 */     float s23 = s[23];
/*  233 */     float s24 = s[24];
/*  234 */     float s25 = s[25];
/*  235 */     float s26 = s[26];
/*  236 */     float s27 = s[27];
/*  237 */     float s28 = s[28];
/*  238 */     float s29 = s[29];
/*  239 */     float s30 = s[30];
/*  240 */     float s31 = s[31];
/*      */     
/*  242 */     float p0 = s0 + s31;
/*  243 */     float p1 = s1 + s30;
/*  244 */     float p2 = s2 + s29;
/*  245 */     float p3 = s3 + s28;
/*  246 */     float p4 = s4 + s27;
/*  247 */     float p5 = s5 + s26;
/*  248 */     float p6 = s6 + s25;
/*  249 */     float p7 = s7 + s24;
/*  250 */     float p8 = s8 + s23;
/*  251 */     float p9 = s9 + s22;
/*  252 */     float p10 = s10 + s21;
/*  253 */     float p11 = s11 + s20;
/*  254 */     float p12 = s12 + s19;
/*  255 */     float p13 = s13 + s18;
/*  256 */     float p14 = s14 + s17;
/*  257 */     float p15 = s15 + s16;
/*      */     
/*  259 */     float pp0 = p0 + p15;
/*  260 */     float pp1 = p1 + p14;
/*  261 */     float pp2 = p2 + p13;
/*  262 */     float pp3 = p3 + p12;
/*  263 */     float pp4 = p4 + p11;
/*  264 */     float pp5 = p5 + p10;
/*  265 */     float pp6 = p6 + p9;
/*  266 */     float pp7 = p7 + p8;
/*  267 */     float pp8 = (p0 - p15) * khv;
/*  268 */     float pp9 = (p1 - p14) * ab;
/*  269 */     float pp10 = (p2 - p13) * bxd;
/*  270 */     float pp11 = (p3 - p12) * erf;
/*  271 */     float pp12 = (p4 - p11) * rjw;
/*  272 */     float pp13 = (p5 - p10) * tju;
/*  273 */     float pp14 = (p6 - p9) * zgq;
/*  274 */     float pp15 = (p7 - p8) * tfl;
/*      */     
/*  276 */     p0 = pp0 + pp7;
/*  277 */     p1 = pp1 + pp6;
/*  278 */     p2 = pp2 + pp5;
/*  279 */     p3 = pp3 + pp4;
/*  280 */     p4 = (pp0 - pp7) * lrq;
/*  281 */     p5 = (pp1 - pp6) * tbd;
/*  282 */     p6 = (pp2 - pp5) * wzg;
/*  283 */     p7 = (pp3 - pp4) * vey;
/*  284 */     p8 = pp8 + pp15;
/*  285 */     p9 = pp9 + pp14;
/*  286 */     p10 = pp10 + pp13;
/*  287 */     p11 = pp11 + pp12;
/*  288 */     p12 = (pp8 - pp15) * lrq;
/*  289 */     p13 = (pp9 - pp14) * tbd;
/*  290 */     p14 = (pp10 - pp13) * wzg;
/*  291 */     p15 = (pp11 - pp12) * vey;
/*      */ 
/*      */     
/*  294 */     pp0 = p0 + p3;
/*  295 */     pp1 = p1 + p2;
/*  296 */     pp2 = (p0 - p3) * ntvh;
/*  297 */     pp3 = (p1 - p2) * ecf;
/*  298 */     pp4 = p4 + p7;
/*  299 */     pp5 = p5 + p6;
/*  300 */     pp6 = (p4 - p7) * ntvh;
/*  301 */     pp7 = (p5 - p6) * ecf;
/*  302 */     pp8 = p8 + p11;
/*  303 */     pp9 = p9 + p10;
/*  304 */     pp10 = (p8 - p11) * ntvh;
/*  305 */     pp11 = (p9 - p10) * ecf;
/*  306 */     pp12 = p12 + p15;
/*  307 */     pp13 = p13 + p14;
/*  308 */     pp14 = (p12 - p15) * ntvh;
/*  309 */     pp15 = (p13 - p14) * ecf;
/*      */     
/*  311 */     p0 = pp0 + pp1;
/*  312 */     p1 = (pp0 - pp1) * mwu;
/*  313 */     p2 = pp2 + pp3;
/*  314 */     p3 = (pp2 - pp3) * mwu;
/*  315 */     p4 = pp4 + pp5;
/*  316 */     p5 = (pp4 - pp5) * mwu;
/*  317 */     p6 = pp6 + pp7;
/*  318 */     p7 = (pp6 - pp7) * mwu;
/*  319 */     p8 = pp8 + pp9;
/*  320 */     p9 = (pp8 - pp9) * mwu;
/*  321 */     p10 = pp10 + pp11;
/*  322 */     p11 = (pp10 - pp11) * mwu;
/*  323 */     p12 = pp12 + pp13;
/*  324 */     p13 = (pp12 - pp13) * mwu;
/*  325 */     p14 = pp14 + pp15;
/*  326 */     p15 = (pp14 - pp15) * mwu;
/*      */ 
/*      */ 
/*      */     
/*  330 */     new_v19 = -(new_v4 = (new_v12 = p7) + p5) - p6;
/*  331 */     new_v27 = -p6 - p7 - p4;
/*  332 */     new_v6 = (new_v10 = (new_v14 = p15) + p11) + p13;
/*  333 */     new_v17 = -(new_v2 = p15 + p13 + p9) - p14; float tmp1;
/*  334 */     new_v21 = (tmp1 = -p14 - p15 - p10 - p11) - p13;
/*  335 */     new_v29 = -p14 - p15 - p12 - p8;
/*  336 */     new_v25 = tmp1 - p12;
/*  337 */     new_v31 = -p0;
/*  338 */     new_v0 = p1;
/*  339 */     new_v23 = -(new_v8 = p3) - p2;
/*      */     
/*  341 */     p0 = (s0 - s31) * qdf;
/*  342 */     p1 = (s1 - s30) * fuc;
/*  343 */     p2 = (s2 - s29) * szb;
/*  344 */     p3 = (s3 - s28) * xpf;
/*  345 */     p4 = (s4 - s27) * uec;
/*  346 */     p5 = (s5 - s26) * hsx;
/*  347 */     p6 = (s6 - s25) * laa;
/*  348 */     p7 = (s7 - s24) * pog;
/*  349 */     p8 = (s8 - s23) * qcd;
/*  350 */     p9 = (s9 - s22) * iql;
/*  351 */     p10 = (s10 - s21) * qvf;
/*  352 */     p11 = (s11 - s20) * rrm;
/*  353 */     p12 = (s12 - s19) * hxb;
/*  354 */     p13 = (s13 - s18) * nus;
/*  355 */     p14 = (s14 - s17) * ye;
/*  356 */     p15 = (s15 - s16) * lwl;
/*      */ 
/*      */     
/*  359 */     pp0 = p0 + p15;
/*  360 */     pp1 = p1 + p14;
/*  361 */     pp2 = p2 + p13;
/*  362 */     pp3 = p3 + p12;
/*  363 */     pp4 = p4 + p11;
/*  364 */     pp5 = p5 + p10;
/*  365 */     pp6 = p6 + p9;
/*  366 */     pp7 = p7 + p8;
/*  367 */     pp8 = (p0 - p15) * khv;
/*  368 */     pp9 = (p1 - p14) * ab;
/*  369 */     pp10 = (p2 - p13) * bxd;
/*  370 */     pp11 = (p3 - p12) * erf;
/*  371 */     pp12 = (p4 - p11) * rjw;
/*  372 */     pp13 = (p5 - p10) * tju;
/*  373 */     pp14 = (p6 - p9) * zgq;
/*  374 */     pp15 = (p7 - p8) * tfl;
/*      */ 
/*      */     
/*  377 */     p0 = pp0 + pp7;
/*  378 */     p1 = pp1 + pp6;
/*  379 */     p2 = pp2 + pp5;
/*  380 */     p3 = pp3 + pp4;
/*  381 */     p4 = (pp0 - pp7) * lrq;
/*  382 */     p5 = (pp1 - pp6) * tbd;
/*  383 */     p6 = (pp2 - pp5) * wzg;
/*  384 */     p7 = (pp3 - pp4) * vey;
/*  385 */     p8 = pp8 + pp15;
/*  386 */     p9 = pp9 + pp14;
/*  387 */     p10 = pp10 + pp13;
/*  388 */     p11 = pp11 + pp12;
/*  389 */     p12 = (pp8 - pp15) * lrq;
/*  390 */     p13 = (pp9 - pp14) * tbd;
/*  391 */     p14 = (pp10 - pp13) * wzg;
/*  392 */     p15 = (pp11 - pp12) * vey;
/*      */ 
/*      */     
/*  395 */     pp0 = p0 + p3;
/*  396 */     pp1 = p1 + p2;
/*  397 */     pp2 = (p0 - p3) * ntvh;
/*  398 */     pp3 = (p1 - p2) * ecf;
/*  399 */     pp4 = p4 + p7;
/*  400 */     pp5 = p5 + p6;
/*  401 */     pp6 = (p4 - p7) * ntvh;
/*  402 */     pp7 = (p5 - p6) * ecf;
/*  403 */     pp8 = p8 + p11;
/*  404 */     pp9 = p9 + p10;
/*  405 */     pp10 = (p8 - p11) * ntvh;
/*  406 */     pp11 = (p9 - p10) * ecf;
/*  407 */     pp12 = p12 + p15;
/*  408 */     pp13 = p13 + p14;
/*  409 */     pp14 = (p12 - p15) * ntvh;
/*  410 */     pp15 = (p13 - p14) * ecf;
/*      */ 
/*      */     
/*  413 */     p0 = pp0 + pp1;
/*  414 */     p1 = (pp0 - pp1) * mwu;
/*  415 */     p2 = pp2 + pp3;
/*  416 */     p3 = (pp2 - pp3) * mwu;
/*  417 */     p4 = pp4 + pp5;
/*  418 */     p5 = (pp4 - pp5) * mwu;
/*  419 */     p6 = pp6 + pp7;
/*  420 */     p7 = (pp6 - pp7) * mwu;
/*  421 */     p8 = pp8 + pp9;
/*  422 */     p9 = (pp8 - pp9) * mwu;
/*  423 */     p10 = pp10 + pp11;
/*  424 */     p11 = (pp10 - pp11) * mwu;
/*  425 */     p12 = pp12 + pp13;
/*  426 */     p13 = (pp12 - pp13) * mwu;
/*  427 */     p14 = pp14 + pp15;
/*  428 */     p15 = (pp14 - pp15) * mwu;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  434 */     new_v5 = (new_v11 = (new_v13 = (new_v15 = p15) + p7) + p11) + p5 + p13;
/*      */     
/*  436 */     new_v7 = (new_v9 = p15 + p11 + p3) + p13;
/*  437 */     new_v16 = -(new_v1 = (tmp1 = p13 + p15 + p9) + p1) - p14;
/*  438 */     new_v18 = -(new_v3 = tmp1 + p5 + p7) - p6 - p14;
/*      */     
/*  440 */     new_v22 = (tmp1 = -p10 - p11 - p14 - p15) - p13 - p2 - p3;
/*      */     
/*  442 */     new_v20 = tmp1 - p13 - p5 - p6 - p7;
/*  443 */     new_v24 = tmp1 - p12 - p2 - p3; float tmp2;
/*  444 */     new_v26 = tmp1 - p12 - (tmp2 = p4 + p6 + p7);
/*  445 */     new_v30 = (tmp1 = -p8 - p12 - p14 - p15) - p0;
/*  446 */     new_v28 = tmp1 - tmp2;
/*      */ 
/*      */ 
/*      */     
/*  450 */     float[] dest = this.fix;
/*      */     
/*  452 */     int pos = this.uyu;
/*      */     
/*  454 */     dest[0 + pos] = new_v0;
/*  455 */     dest[16 + pos] = new_v1;
/*  456 */     dest[32 + pos] = new_v2;
/*  457 */     dest[48 + pos] = new_v3;
/*  458 */     dest[64 + pos] = new_v4;
/*  459 */     dest[80 + pos] = new_v5;
/*  460 */     dest[96 + pos] = new_v6;
/*  461 */     dest[112 + pos] = new_v7;
/*  462 */     dest[128 + pos] = new_v8;
/*  463 */     dest[144 + pos] = new_v9;
/*  464 */     dest[160 + pos] = new_v10;
/*  465 */     dest[176 + pos] = new_v11;
/*  466 */     dest[192 + pos] = new_v12;
/*  467 */     dest[208 + pos] = new_v13;
/*  468 */     dest[224 + pos] = new_v14;
/*  469 */     dest[240 + pos] = new_v15;
/*      */ 
/*      */     
/*  472 */     dest[256 + pos] = 0.0F;
/*      */ 
/*      */     
/*  475 */     dest[272 + pos] = -new_v15;
/*  476 */     dest[288 + pos] = -new_v14;
/*  477 */     dest[304 + pos] = -new_v13;
/*  478 */     dest[320 + pos] = -new_v12;
/*  479 */     dest[336 + pos] = -new_v11;
/*  480 */     dest[352 + pos] = -new_v10;
/*  481 */     dest[368 + pos] = -new_v9;
/*  482 */     dest[384 + pos] = -new_v8;
/*  483 */     dest[400 + pos] = -new_v7;
/*  484 */     dest[416 + pos] = -new_v6;
/*  485 */     dest[432 + pos] = -new_v5;
/*  486 */     dest[448 + pos] = -new_v4;
/*  487 */     dest[464 + pos] = -new_v3;
/*  488 */     dest[480 + pos] = -new_v2;
/*  489 */     dest[496 + pos] = -new_v1;
/*      */ 
/*      */     
/*  492 */     dest = (this.fix == this.pgz) ? this.rxd : this.pgz;
/*      */     
/*  494 */     dest[0 + pos] = -new_v0;
/*      */     
/*  496 */     dest[16 + pos] = new_v16;
/*  497 */     dest[32 + pos] = new_v17;
/*  498 */     dest[48 + pos] = new_v18;
/*  499 */     dest[64 + pos] = new_v19;
/*  500 */     dest[80 + pos] = new_v20;
/*  501 */     dest[96 + pos] = new_v21;
/*  502 */     dest[112 + pos] = new_v22;
/*  503 */     dest[128 + pos] = new_v23;
/*  504 */     dest[144 + pos] = new_v24;
/*  505 */     dest[160 + pos] = new_v25;
/*  506 */     dest[176 + pos] = new_v26;
/*  507 */     dest[192 + pos] = new_v27;
/*  508 */     dest[208 + pos] = new_v28;
/*  509 */     dest[224 + pos] = new_v29;
/*  510 */     dest[240 + pos] = new_v30;
/*  511 */     dest[256 + pos] = new_v31;
/*      */ 
/*      */     
/*  514 */     dest[272 + pos] = new_v30;
/*  515 */     dest[288 + pos] = new_v29;
/*  516 */     dest[304 + pos] = new_v28;
/*  517 */     dest[320 + pos] = new_v27;
/*  518 */     dest[336 + pos] = new_v26;
/*  519 */     dest[352 + pos] = new_v25;
/*  520 */     dest[368 + pos] = new_v24;
/*  521 */     dest[384 + pos] = new_v23;
/*  522 */     dest[400 + pos] = new_v22;
/*  523 */     dest[416 + pos] = new_v21;
/*  524 */     dest[432 + pos] = new_v20;
/*  525 */     dest[448 + pos] = new_v19;
/*  526 */     dest[464 + pos] = new_v18;
/*  527 */     dest[480 + pos] = new_v17;
/*  528 */     dest[496 + pos] = new_v16;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void wv() {
/*  584 */     float[] new_v = new float[32];
/*  585 */     float[] p = new float[16];
/*  586 */     float[] pp = new float[16];
/*      */ 
/*      */     
/*  589 */     for (int i = 31; i >= 0; i--)
/*      */     {
/*  591 */       new_v[i] = 0.0F;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  598 */     float[] x1 = this.dh;
/*      */     
/*  600 */     p[0] = x1[0] + x1[31];
/*  601 */     p[1] = x1[1] + x1[30];
/*  602 */     p[2] = x1[2] + x1[29];
/*  603 */     p[3] = x1[3] + x1[28];
/*  604 */     p[4] = x1[4] + x1[27];
/*  605 */     p[5] = x1[5] + x1[26];
/*  606 */     p[6] = x1[6] + x1[25];
/*  607 */     p[7] = x1[7] + x1[24];
/*  608 */     p[8] = x1[8] + x1[23];
/*  609 */     p[9] = x1[9] + x1[22];
/*  610 */     p[10] = x1[10] + x1[21];
/*  611 */     p[11] = x1[11] + x1[20];
/*  612 */     p[12] = x1[12] + x1[19];
/*  613 */     p[13] = x1[13] + x1[18];
/*  614 */     p[14] = x1[14] + x1[17];
/*  615 */     p[15] = x1[15] + x1[16];
/*      */     
/*  617 */     pp[0] = p[0] + p[15];
/*  618 */     pp[1] = p[1] + p[14];
/*  619 */     pp[2] = p[2] + p[13];
/*  620 */     pp[3] = p[3] + p[12];
/*  621 */     pp[4] = p[4] + p[11];
/*  622 */     pp[5] = p[5] + p[10];
/*  623 */     pp[6] = p[6] + p[9];
/*  624 */     pp[7] = p[7] + p[8];
/*  625 */     pp[8] = (p[0] - p[15]) * khv;
/*  626 */     pp[9] = (p[1] - p[14]) * ab;
/*  627 */     pp[10] = (p[2] - p[13]) * bxd;
/*  628 */     pp[11] = (p[3] - p[12]) * erf;
/*  629 */     pp[12] = (p[4] - p[11]) * rjw;
/*  630 */     pp[13] = (p[5] - p[10]) * tju;
/*  631 */     pp[14] = (p[6] - p[9]) * zgq;
/*  632 */     pp[15] = (p[7] - p[8]) * tfl;
/*      */     
/*  634 */     p[0] = pp[0] + pp[7];
/*  635 */     p[1] = pp[1] + pp[6];
/*  636 */     p[2] = pp[2] + pp[5];
/*  637 */     p[3] = pp[3] + pp[4];
/*  638 */     p[4] = (pp[0] - pp[7]) * lrq;
/*  639 */     p[5] = (pp[1] - pp[6]) * tbd;
/*  640 */     p[6] = (pp[2] - pp[5]) * wzg;
/*  641 */     p[7] = (pp[3] - pp[4]) * vey;
/*  642 */     p[8] = pp[8] + pp[15];
/*  643 */     p[9] = pp[9] + pp[14];
/*  644 */     p[10] = pp[10] + pp[13];
/*  645 */     p[11] = pp[11] + pp[12];
/*  646 */     p[12] = (pp[8] - pp[15]) * lrq;
/*  647 */     p[13] = (pp[9] - pp[14]) * tbd;
/*  648 */     p[14] = (pp[10] - pp[13]) * wzg;
/*  649 */     p[15] = (pp[11] - pp[12]) * vey;
/*      */ 
/*      */     
/*  652 */     pp[0] = p[0] + p[3];
/*  653 */     pp[1] = p[1] + p[2];
/*  654 */     pp[2] = (p[0] - p[3]) * ntvh;
/*  655 */     pp[3] = (p[1] - p[2]) * ecf;
/*  656 */     pp[4] = p[4] + p[7];
/*  657 */     pp[5] = p[5] + p[6];
/*  658 */     pp[6] = (p[4] - p[7]) * ntvh;
/*  659 */     pp[7] = (p[5] - p[6]) * ecf;
/*  660 */     pp[8] = p[8] + p[11];
/*  661 */     pp[9] = p[9] + p[10];
/*  662 */     pp[10] = (p[8] - p[11]) * ntvh;
/*  663 */     pp[11] = (p[9] - p[10]) * ecf;
/*  664 */     pp[12] = p[12] + p[15];
/*  665 */     pp[13] = p[13] + p[14];
/*  666 */     pp[14] = (p[12] - p[15]) * ntvh;
/*  667 */     pp[15] = (p[13] - p[14]) * ecf;
/*      */     
/*  669 */     p[0] = pp[0] + pp[1];
/*  670 */     p[1] = (pp[0] - pp[1]) * mwu;
/*  671 */     p[2] = pp[2] + pp[3];
/*  672 */     p[3] = (pp[2] - pp[3]) * mwu;
/*  673 */     p[4] = pp[4] + pp[5];
/*  674 */     p[5] = (pp[4] - pp[5]) * mwu;
/*  675 */     p[6] = pp[6] + pp[7];
/*  676 */     p[7] = (pp[6] - pp[7]) * mwu;
/*  677 */     p[8] = pp[8] + pp[9];
/*  678 */     p[9] = (pp[8] - pp[9]) * mwu;
/*  679 */     p[10] = pp[10] + pp[11];
/*  680 */     p[11] = (pp[10] - pp[11]) * mwu;
/*  681 */     p[12] = pp[12] + pp[13];
/*  682 */     p[13] = (pp[12] - pp[13]) * mwu;
/*  683 */     p[14] = pp[14] + pp[15];
/*  684 */     p[15] = (pp[14] - pp[15]) * mwu;
/*      */ 
/*      */ 
/*      */     
/*  688 */     new_v[12] = p[7]; new_v[4] = p[7] + p[5]; new_v[19] = -(p[7] + p[5]) - p[6];
/*  689 */     new_v[27] = -p[6] - p[7] - p[4];
/*  690 */     new_v[14] = p[15]; new_v[10] = p[15] + p[11]; new_v[6] = p[15] + p[11] + p[13];
/*  691 */     new_v[2] = p[15] + p[13] + p[9]; new_v[17] = -(p[15] + p[13] + p[9]) - p[14]; float tmp1;
/*  692 */     new_v[21] = (tmp1 = -p[14] - p[15] - p[10] - p[11]) - p[13];
/*  693 */     new_v[29] = -p[14] - p[15] - p[12] - p[8];
/*  694 */     new_v[25] = tmp1 - p[12];
/*  695 */     new_v[31] = -p[0];
/*  696 */     new_v[0] = p[1];
/*  697 */     new_v[8] = p[3]; new_v[23] = -p[3] - p[2];
/*      */     
/*  699 */     p[0] = (x1[0] - x1[31]) * qdf;
/*  700 */     p[1] = (x1[1] - x1[30]) * fuc;
/*  701 */     p[2] = (x1[2] - x1[29]) * szb;
/*  702 */     p[3] = (x1[3] - x1[28]) * xpf;
/*  703 */     p[4] = (x1[4] - x1[27]) * uec;
/*  704 */     p[5] = (x1[5] - x1[26]) * hsx;
/*  705 */     p[6] = (x1[6] - x1[25]) * laa;
/*  706 */     p[7] = (x1[7] - x1[24]) * pog;
/*  707 */     p[8] = (x1[8] - x1[23]) * qcd;
/*  708 */     p[9] = (x1[9] - x1[22]) * iql;
/*  709 */     p[10] = (x1[10] - x1[21]) * qvf;
/*  710 */     p[11] = (x1[11] - x1[20]) * rrm;
/*  711 */     p[12] = (x1[12] - x1[19]) * hxb;
/*  712 */     p[13] = (x1[13] - x1[18]) * nus;
/*  713 */     p[14] = (x1[14] - x1[17]) * ye;
/*  714 */     p[15] = (x1[15] - x1[16]) * lwl;
/*      */ 
/*      */     
/*  717 */     pp[0] = p[0] + p[15];
/*  718 */     pp[1] = p[1] + p[14];
/*  719 */     pp[2] = p[2] + p[13];
/*  720 */     pp[3] = p[3] + p[12];
/*  721 */     pp[4] = p[4] + p[11];
/*  722 */     pp[5] = p[5] + p[10];
/*  723 */     pp[6] = p[6] + p[9];
/*  724 */     pp[7] = p[7] + p[8];
/*  725 */     pp[8] = (p[0] - p[15]) * khv;
/*  726 */     pp[9] = (p[1] - p[14]) * ab;
/*  727 */     pp[10] = (p[2] - p[13]) * bxd;
/*  728 */     pp[11] = (p[3] - p[12]) * erf;
/*  729 */     pp[12] = (p[4] - p[11]) * rjw;
/*  730 */     pp[13] = (p[5] - p[10]) * tju;
/*  731 */     pp[14] = (p[6] - p[9]) * zgq;
/*  732 */     pp[15] = (p[7] - p[8]) * tfl;
/*      */ 
/*      */     
/*  735 */     p[0] = pp[0] + pp[7];
/*  736 */     p[1] = pp[1] + pp[6];
/*  737 */     p[2] = pp[2] + pp[5];
/*  738 */     p[3] = pp[3] + pp[4];
/*  739 */     p[4] = (pp[0] - pp[7]) * lrq;
/*  740 */     p[5] = (pp[1] - pp[6]) * tbd;
/*  741 */     p[6] = (pp[2] - pp[5]) * wzg;
/*  742 */     p[7] = (pp[3] - pp[4]) * vey;
/*  743 */     p[8] = pp[8] + pp[15];
/*  744 */     p[9] = pp[9] + pp[14];
/*  745 */     p[10] = pp[10] + pp[13];
/*  746 */     p[11] = pp[11] + pp[12];
/*  747 */     p[12] = (pp[8] - pp[15]) * lrq;
/*  748 */     p[13] = (pp[9] - pp[14]) * tbd;
/*  749 */     p[14] = (pp[10] - pp[13]) * wzg;
/*  750 */     p[15] = (pp[11] - pp[12]) * vey;
/*      */ 
/*      */     
/*  753 */     pp[0] = p[0] + p[3];
/*  754 */     pp[1] = p[1] + p[2];
/*  755 */     pp[2] = (p[0] - p[3]) * ntvh;
/*  756 */     pp[3] = (p[1] - p[2]) * ecf;
/*  757 */     pp[4] = p[4] + p[7];
/*  758 */     pp[5] = p[5] + p[6];
/*  759 */     pp[6] = (p[4] - p[7]) * ntvh;
/*  760 */     pp[7] = (p[5] - p[6]) * ecf;
/*  761 */     pp[8] = p[8] + p[11];
/*  762 */     pp[9] = p[9] + p[10];
/*  763 */     pp[10] = (p[8] - p[11]) * ntvh;
/*  764 */     pp[11] = (p[9] - p[10]) * ecf;
/*  765 */     pp[12] = p[12] + p[15];
/*  766 */     pp[13] = p[13] + p[14];
/*  767 */     pp[14] = (p[12] - p[15]) * ntvh;
/*  768 */     pp[15] = (p[13] - p[14]) * ecf;
/*      */ 
/*      */     
/*  771 */     p[0] = pp[0] + pp[1];
/*  772 */     p[1] = (pp[0] - pp[1]) * mwu;
/*  773 */     p[2] = pp[2] + pp[3];
/*  774 */     p[3] = (pp[2] - pp[3]) * mwu;
/*  775 */     p[4] = pp[4] + pp[5];
/*  776 */     p[5] = (pp[4] - pp[5]) * mwu;
/*  777 */     p[6] = pp[6] + pp[7];
/*  778 */     p[7] = (pp[6] - pp[7]) * mwu;
/*  779 */     p[8] = pp[8] + pp[9];
/*  780 */     p[9] = (pp[8] - pp[9]) * mwu;
/*  781 */     p[10] = pp[10] + pp[11];
/*  782 */     p[11] = (pp[10] - pp[11]) * mwu;
/*  783 */     p[12] = pp[12] + pp[13];
/*  784 */     p[13] = (pp[12] - pp[13]) * mwu;
/*  785 */     p[14] = pp[14] + pp[15];
/*  786 */     p[15] = (pp[14] - pp[15]) * mwu;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  792 */     new_v[15] = p[15]; new_v[13] = p[15] + p[7]; new_v[11] = p[15] + p[7] + p[11]; new_v[5] = p[15] + p[7] + p[11] + p[5] + p[13];
/*      */     
/*  794 */     new_v[9] = p[15] + p[11] + p[3]; new_v[7] = p[15] + p[11] + p[3] + p[13];
/*  795 */     new_v[1] = (tmp1 = p[13] + p[15] + p[9]) + p[1]; new_v[16] = -((tmp1 = p[13] + p[15] + p[9]) + p[1]) - p[14];
/*  796 */     new_v[3] = tmp1 + p[5] + p[7]; new_v[18] = -(tmp1 + p[5] + p[7]) - p[6] - p[14];
/*      */     
/*  798 */     new_v[22] = (tmp1 = -p[10] - p[11] - p[14] - p[15]) - p[13] - p[2] - p[3];
/*      */     
/*  800 */     new_v[20] = tmp1 - p[13] - p[5] - p[6] - p[7];
/*  801 */     new_v[24] = tmp1 - p[12] - p[2] - p[3]; float tmp2;
/*  802 */     new_v[26] = tmp1 - p[12] - (tmp2 = p[4] + p[6] + p[7]);
/*  803 */     new_v[30] = (tmp1 = -p[8] - p[12] - p[14] - p[15]) - p[0];
/*  804 */     new_v[28] = tmp1 - tmp2;
/*      */ 
/*      */     
/*  807 */     x1 = new_v;
/*      */     
/*  809 */     float[] dest = this.fix;
/*      */     
/*  811 */     dest[0 + this.uyu] = x1[0];
/*  812 */     dest[16 + this.uyu] = x1[1];
/*  813 */     dest[32 + this.uyu] = x1[2];
/*  814 */     dest[48 + this.uyu] = x1[3];
/*  815 */     dest[64 + this.uyu] = x1[4];
/*  816 */     dest[80 + this.uyu] = x1[5];
/*  817 */     dest[96 + this.uyu] = x1[6];
/*  818 */     dest[112 + this.uyu] = x1[7];
/*  819 */     dest[128 + this.uyu] = x1[8];
/*  820 */     dest[144 + this.uyu] = x1[9];
/*  821 */     dest[160 + this.uyu] = x1[10];
/*  822 */     dest[176 + this.uyu] = x1[11];
/*  823 */     dest[192 + this.uyu] = x1[12];
/*  824 */     dest[208 + this.uyu] = x1[13];
/*  825 */     dest[224 + this.uyu] = x1[14];
/*  826 */     dest[240 + this.uyu] = x1[15];
/*      */ 
/*      */     
/*  829 */     dest[256 + this.uyu] = 0.0F;
/*      */ 
/*      */     
/*  832 */     dest[272 + this.uyu] = -x1[15];
/*  833 */     dest[288 + this.uyu] = -x1[14];
/*  834 */     dest[304 + this.uyu] = -x1[13];
/*  835 */     dest[320 + this.uyu] = -x1[12];
/*  836 */     dest[336 + this.uyu] = -x1[11];
/*  837 */     dest[352 + this.uyu] = -x1[10];
/*  838 */     dest[368 + this.uyu] = -x1[9];
/*  839 */     dest[384 + this.uyu] = -x1[8];
/*  840 */     dest[400 + this.uyu] = -x1[7];
/*  841 */     dest[416 + this.uyu] = -x1[6];
/*  842 */     dest[432 + this.uyu] = -x1[5];
/*  843 */     dest[448 + this.uyu] = -x1[4];
/*  844 */     dest[464 + this.uyu] = -x1[3];
/*  845 */     dest[480 + this.uyu] = -x1[2];
/*  846 */     dest[496 + this.uyu] = -x1[1];
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*  856 */   private float[] fpr = new float[32];
/*      */   
/*      */   private static final double ok = 3.141592653589793D;
/*      */   
/*      */   private void bkf(qp buffer) {
/*  861 */     float[] vp = this.fix;
/*      */     
/*  863 */     float[] tmpOut = this.fpr;
/*  864 */     int dvp = 0;
/*      */ 
/*      */     
/*  867 */     for (int i = 0; i < 32; i++) {
/*      */ 
/*      */       
/*  870 */       float[] dp = atq[i];
/*  871 */       float pcm_sample = (vp[0 + dvp] * dp[0] + vp[15 + dvp] * dp[1] + vp[14 + dvp] * dp[2] + vp[13 + dvp] * dp[3] + vp[12 + dvp] * dp[4] + vp[11 + dvp] * dp[5] + vp[10 + dvp] * dp[6] + vp[9 + dvp] * dp[7] + vp[8 + dvp] * dp[8] + vp[7 + dvp] * dp[9] + vp[6 + dvp] * dp[10] + vp[5 + dvp] * dp[11] + vp[4 + dvp] * dp[12] + vp[3 + dvp] * dp[13] + vp[2 + dvp] * dp[14] + vp[1 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  889 */       tmpOut[i] = pcm_sample;
/*      */       
/*  891 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void zdo(qp buffer) {
/*  897 */     float[] vp = this.fix;
/*      */     
/*  899 */     float[] tmpOut = this.fpr;
/*  900 */     int dvp = 0;
/*      */ 
/*      */     
/*  903 */     for (int i = 0; i < 32; i++) {
/*      */       
/*  905 */       float[] dp = atq[i];
/*      */ 
/*      */       
/*  908 */       float pcm_sample = (vp[1 + dvp] * dp[0] + vp[0 + dvp] * dp[1] + vp[15 + dvp] * dp[2] + vp[14 + dvp] * dp[3] + vp[13 + dvp] * dp[4] + vp[12 + dvp] * dp[5] + vp[11 + dvp] * dp[6] + vp[10 + dvp] * dp[7] + vp[9 + dvp] * dp[8] + vp[8 + dvp] * dp[9] + vp[7 + dvp] * dp[10] + vp[6 + dvp] * dp[11] + vp[5 + dvp] * dp[12] + vp[4 + dvp] * dp[13] + vp[3 + dvp] * dp[14] + vp[2 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  926 */       tmpOut[i] = pcm_sample;
/*      */       
/*  928 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void uzz(qp buffer) {
/*  933 */     float[] vp = this.fix;
/*      */ 
/*      */     
/*  936 */     float[] tmpOut = this.fpr;
/*  937 */     int dvp = 0;
/*      */ 
/*      */     
/*  940 */     for (int i = 0; i < 32; i++) {
/*      */       
/*  942 */       float[] dp = atq[i];
/*      */ 
/*      */       
/*  945 */       float pcm_sample = (vp[2 + dvp] * dp[0] + vp[1 + dvp] * dp[1] + vp[0 + dvp] * dp[2] + vp[15 + dvp] * dp[3] + vp[14 + dvp] * dp[4] + vp[13 + dvp] * dp[5] + vp[12 + dvp] * dp[6] + vp[11 + dvp] * dp[7] + vp[10 + dvp] * dp[8] + vp[9 + dvp] * dp[9] + vp[8 + dvp] * dp[10] + vp[7 + dvp] * dp[11] + vp[6 + dvp] * dp[12] + vp[5 + dvp] * dp[13] + vp[4 + dvp] * dp[14] + vp[3 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  963 */       tmpOut[i] = pcm_sample;
/*      */       
/*  965 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void yqs(qp buffer) {
/*  971 */     float[] vp = this.fix;
/*      */     
/*  973 */     int idx = 0;
/*      */     
/*  975 */     float[] tmpOut = this.fpr;
/*  976 */     int dvp = 0;
/*      */ 
/*      */     
/*  979 */     for (int i = 0; i < 32; i++) {
/*      */       
/*  981 */       float[] dp = atq[i];
/*      */ 
/*      */       
/*  984 */       float pcm_sample = (vp[3 + dvp] * dp[0] + vp[2 + dvp] * dp[1] + vp[1 + dvp] * dp[2] + vp[0 + dvp] * dp[3] + vp[15 + dvp] * dp[4] + vp[14 + dvp] * dp[5] + vp[13 + dvp] * dp[6] + vp[12 + dvp] * dp[7] + vp[11 + dvp] * dp[8] + vp[10 + dvp] * dp[9] + vp[9 + dvp] * dp[10] + vp[8 + dvp] * dp[11] + vp[7 + dvp] * dp[12] + vp[6 + dvp] * dp[13] + vp[5 + dvp] * dp[14] + vp[4 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1002 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1004 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void bwkp(qp buffer) {
/* 1010 */     float[] vp = this.fix;
/*      */ 
/*      */     
/* 1013 */     float[] tmpOut = this.fpr;
/* 1014 */     int dvp = 0;
/*      */ 
/*      */     
/* 1017 */     for (int i = 0; i < 32; i++) {
/*      */       
/* 1019 */       float[] dp = atq[i];
/*      */ 
/*      */       
/* 1022 */       float pcm_sample = (vp[4 + dvp] * dp[0] + vp[3 + dvp] * dp[1] + vp[2 + dvp] * dp[2] + vp[1 + dvp] * dp[3] + vp[0 + dvp] * dp[4] + vp[15 + dvp] * dp[5] + vp[14 + dvp] * dp[6] + vp[13 + dvp] * dp[7] + vp[12 + dvp] * dp[8] + vp[11 + dvp] * dp[9] + vp[10 + dvp] * dp[10] + vp[9 + dvp] * dp[11] + vp[8 + dvp] * dp[12] + vp[7 + dvp] * dp[13] + vp[6 + dvp] * dp[14] + vp[5 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1040 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1042 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void mdr(qp buffer) {
/* 1048 */     float[] vp = this.fix;
/*      */ 
/*      */     
/* 1051 */     float[] tmpOut = this.fpr;
/* 1052 */     int dvp = 0;
/*      */ 
/*      */     
/* 1055 */     for (int i = 0; i < 32; i++) {
/*      */       
/* 1057 */       float[] dp = atq[i];
/*      */ 
/*      */       
/* 1060 */       float pcm_sample = (vp[5 + dvp] * dp[0] + vp[4 + dvp] * dp[1] + vp[3 + dvp] * dp[2] + vp[2 + dvp] * dp[3] + vp[1 + dvp] * dp[4] + vp[0 + dvp] * dp[5] + vp[15 + dvp] * dp[6] + vp[14 + dvp] * dp[7] + vp[13 + dvp] * dp[8] + vp[12 + dvp] * dp[9] + vp[11 + dvp] * dp[10] + vp[10 + dvp] * dp[11] + vp[9 + dvp] * dp[12] + vp[8 + dvp] * dp[13] + vp[7 + dvp] * dp[14] + vp[6 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1078 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1080 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void ufa(qp buffer) {
/* 1086 */     float[] vp = this.fix;
/*      */     
/* 1088 */     float[] tmpOut = this.fpr;
/* 1089 */     int dvp = 0;
/*      */ 
/*      */     
/* 1092 */     for (int i = 0; i < 32; i++) {
/*      */       
/* 1094 */       float[] dp = atq[i];
/*      */ 
/*      */       
/* 1097 */       float pcm_sample = (vp[6 + dvp] * dp[0] + vp[5 + dvp] * dp[1] + vp[4 + dvp] * dp[2] + vp[3 + dvp] * dp[3] + vp[2 + dvp] * dp[4] + vp[1 + dvp] * dp[5] + vp[0 + dvp] * dp[6] + vp[15 + dvp] * dp[7] + vp[14 + dvp] * dp[8] + vp[13 + dvp] * dp[9] + vp[12 + dvp] * dp[10] + vp[11 + dvp] * dp[11] + vp[10 + dvp] * dp[12] + vp[9 + dvp] * dp[13] + vp[8 + dvp] * dp[14] + vp[7 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1115 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1117 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void auh(qp buffer) {
/* 1123 */     float[] vp = this.fix;
/*      */ 
/*      */     
/* 1126 */     float[] tmpOut = this.fpr;
/* 1127 */     int dvp = 0;
/*      */ 
/*      */     
/* 1130 */     for (int i = 0; i < 32; i++) {
/*      */       
/* 1132 */       float[] dp = atq[i];
/*      */ 
/*      */       
/* 1135 */       float pcm_sample = (vp[7 + dvp] * dp[0] + vp[6 + dvp] * dp[1] + vp[5 + dvp] * dp[2] + vp[4 + dvp] * dp[3] + vp[3 + dvp] * dp[4] + vp[2 + dvp] * dp[5] + vp[1 + dvp] * dp[6] + vp[0 + dvp] * dp[7] + vp[15 + dvp] * dp[8] + vp[14 + dvp] * dp[9] + vp[13 + dvp] * dp[10] + vp[12 + dvp] * dp[11] + vp[11 + dvp] * dp[12] + vp[10 + dvp] * dp[13] + vp[9 + dvp] * dp[14] + vp[8 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1153 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1155 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void tim(qp buffer) {
/* 1160 */     float[] vp = this.fix;
/*      */ 
/*      */     
/* 1163 */     float[] tmpOut = this.fpr;
/* 1164 */     int dvp = 0;
/*      */ 
/*      */     
/* 1167 */     for (int i = 0; i < 32; i++) {
/*      */       
/* 1169 */       float[] dp = atq[i];
/*      */ 
/*      */       
/* 1172 */       float pcm_sample = (vp[8 + dvp] * dp[0] + vp[7 + dvp] * dp[1] + vp[6 + dvp] * dp[2] + vp[5 + dvp] * dp[3] + vp[4 + dvp] * dp[4] + vp[3 + dvp] * dp[5] + vp[2 + dvp] * dp[6] + vp[1 + dvp] * dp[7] + vp[0 + dvp] * dp[8] + vp[15 + dvp] * dp[9] + vp[14 + dvp] * dp[10] + vp[13 + dvp] * dp[11] + vp[12 + dvp] * dp[12] + vp[11 + dvp] * dp[13] + vp[10 + dvp] * dp[14] + vp[9 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1190 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1192 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void sqq(qp buffer) {
/* 1198 */     float[] vp = this.fix;
/*      */ 
/*      */     
/* 1201 */     float[] tmpOut = this.fpr;
/* 1202 */     int dvp = 0;
/*      */ 
/*      */     
/* 1205 */     for (int i = 0; i < 32; i++) {
/*      */       
/* 1207 */       float[] dp = atq[i];
/*      */ 
/*      */       
/* 1210 */       float pcm_sample = (vp[9 + dvp] * dp[0] + vp[8 + dvp] * dp[1] + vp[7 + dvp] * dp[2] + vp[6 + dvp] * dp[3] + vp[5 + dvp] * dp[4] + vp[4 + dvp] * dp[5] + vp[3 + dvp] * dp[6] + vp[2 + dvp] * dp[7] + vp[1 + dvp] * dp[8] + vp[0 + dvp] * dp[9] + vp[15 + dvp] * dp[10] + vp[14 + dvp] * dp[11] + vp[13 + dvp] * dp[12] + vp[12 + dvp] * dp[13] + vp[11 + dvp] * dp[14] + vp[10 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1228 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1230 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void zlf(qp buffer) {
/* 1236 */     float[] vp = this.fix;
/*      */     
/* 1238 */     float[] tmpOut = this.fpr;
/* 1239 */     int dvp = 0;
/*      */ 
/*      */     
/* 1242 */     for (int i = 0; i < 32; i++) {
/*      */       
/* 1244 */       float[] dp = atq[i];
/*      */ 
/*      */       
/* 1247 */       float pcm_sample = (vp[10 + dvp] * dp[0] + vp[9 + dvp] * dp[1] + vp[8 + dvp] * dp[2] + vp[7 + dvp] * dp[3] + vp[6 + dvp] * dp[4] + vp[5 + dvp] * dp[5] + vp[4 + dvp] * dp[6] + vp[3 + dvp] * dp[7] + vp[2 + dvp] * dp[8] + vp[1 + dvp] * dp[9] + vp[0 + dvp] * dp[10] + vp[15 + dvp] * dp[11] + vp[14 + dvp] * dp[12] + vp[13 + dvp] * dp[13] + vp[12 + dvp] * dp[14] + vp[11 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1265 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1267 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void eby(qp buffer) {
/* 1272 */     float[] vp = this.fix;
/*      */ 
/*      */     
/* 1275 */     float[] tmpOut = this.fpr;
/* 1276 */     int dvp = 0;
/*      */ 
/*      */     
/* 1279 */     for (int i = 0; i < 32; i++) {
/*      */       
/* 1281 */       float[] dp = atq[i];
/*      */ 
/*      */       
/* 1284 */       float pcm_sample = (vp[11 + dvp] * dp[0] + vp[10 + dvp] * dp[1] + vp[9 + dvp] * dp[2] + vp[8 + dvp] * dp[3] + vp[7 + dvp] * dp[4] + vp[6 + dvp] * dp[5] + vp[5 + dvp] * dp[6] + vp[4 + dvp] * dp[7] + vp[3 + dvp] * dp[8] + vp[2 + dvp] * dp[9] + vp[1 + dvp] * dp[10] + vp[0 + dvp] * dp[11] + vp[15 + dvp] * dp[12] + vp[14 + dvp] * dp[13] + vp[13 + dvp] * dp[14] + vp[12 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1302 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1304 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void dhq(qp buffer) {
/* 1309 */     float[] vp = this.fix;
/*      */     
/* 1311 */     float[] tmpOut = this.fpr;
/* 1312 */     int dvp = 0;
/*      */ 
/*      */     
/* 1315 */     for (int i = 0; i < 32; i++) {
/*      */       
/* 1317 */       float[] dp = atq[i];
/*      */ 
/*      */       
/* 1320 */       float pcm_sample = (vp[12 + dvp] * dp[0] + vp[11 + dvp] * dp[1] + vp[10 + dvp] * dp[2] + vp[9 + dvp] * dp[3] + vp[8 + dvp] * dp[4] + vp[7 + dvp] * dp[5] + vp[6 + dvp] * dp[6] + vp[5 + dvp] * dp[7] + vp[4 + dvp] * dp[8] + vp[3 + dvp] * dp[9] + vp[2 + dvp] * dp[10] + vp[1 + dvp] * dp[11] + vp[0 + dvp] * dp[12] + vp[15 + dvp] * dp[13] + vp[14 + dvp] * dp[14] + vp[13 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1338 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1340 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void poi(qp buffer) {
/* 1345 */     float[] vp = this.fix;
/*      */ 
/*      */     
/* 1348 */     float[] tmpOut = this.fpr;
/* 1349 */     int dvp = 0;
/*      */ 
/*      */     
/* 1352 */     for (int i = 0; i < 32; i++) {
/*      */       
/* 1354 */       float[] dp = atq[i];
/*      */ 
/*      */       
/* 1357 */       float pcm_sample = (vp[13 + dvp] * dp[0] + vp[12 + dvp] * dp[1] + vp[11 + dvp] * dp[2] + vp[10 + dvp] * dp[3] + vp[9 + dvp] * dp[4] + vp[8 + dvp] * dp[5] + vp[7 + dvp] * dp[6] + vp[6 + dvp] * dp[7] + vp[5 + dvp] * dp[8] + vp[4 + dvp] * dp[9] + vp[3 + dvp] * dp[10] + vp[2 + dvp] * dp[11] + vp[1 + dvp] * dp[12] + vp[0 + dvp] * dp[13] + vp[15 + dvp] * dp[14] + vp[14 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1375 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1377 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void knp(qp buffer) {
/* 1382 */     float[] vp = this.fix;
/*      */ 
/*      */     
/* 1385 */     float[] tmpOut = this.fpr;
/* 1386 */     int dvp = 0;
/*      */ 
/*      */     
/* 1389 */     for (int i = 0; i < 32; i++) {
/*      */       
/* 1391 */       float[] dp = atq[i];
/*      */ 
/*      */       
/* 1394 */       float pcm_sample = (vp[14 + dvp] * dp[0] + vp[13 + dvp] * dp[1] + vp[12 + dvp] * dp[2] + vp[11 + dvp] * dp[3] + vp[10 + dvp] * dp[4] + vp[9 + dvp] * dp[5] + vp[8 + dvp] * dp[6] + vp[7 + dvp] * dp[7] + vp[6 + dvp] * dp[8] + vp[5 + dvp] * dp[9] + vp[4 + dvp] * dp[10] + vp[3 + dvp] * dp[11] + vp[2 + dvp] * dp[12] + vp[1 + dvp] * dp[13] + vp[0 + dvp] * dp[14] + vp[15 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1412 */       tmpOut[i] = pcm_sample;
/*      */       
/* 1414 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void ygn(qp buffer) {
/* 1419 */     float[] vp = this.fix;
/*      */ 
/*      */     
/* 1422 */     float[] tmpOut = this.fpr;
/* 1423 */     int dvp = 0;
/*      */ 
/*      */     
/* 1426 */     for (int i = 0; i < 32; i++) {
/*      */ 
/*      */       
/* 1429 */       float[] dp = atq[i];
/* 1430 */       float pcm_sample = (vp[15 + dvp] * dp[0] + vp[14 + dvp] * dp[1] + vp[13 + dvp] * dp[2] + vp[12 + dvp] * dp[3] + vp[11 + dvp] * dp[4] + vp[10 + dvp] * dp[5] + vp[9 + dvp] * dp[6] + vp[8 + dvp] * dp[7] + vp[7 + dvp] * dp[8] + vp[6 + dvp] * dp[9] + vp[5 + dvp] * dp[10] + vp[4 + dvp] * dp[11] + vp[3 + dvp] * dp[12] + vp[2 + dvp] * dp[13] + vp[1 + dvp] * dp[14] + vp[0 + dvp] * dp[15]) * this.vsi;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1448 */       tmpOut[i] = pcm_sample;
/* 1449 */       dvp += 16;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void jx(qp buffer) {
/* 1456 */     switch (this.uyu) {
/*      */       
/*      */       case 0:
/* 1459 */         bkf(buffer);
/*      */         break;
/*      */       case 1:
/* 1462 */         zdo(buffer);
/*      */         break;
/*      */       case 2:
/* 1465 */         uzz(buffer);
/*      */         break;
/*      */       case 3:
/* 1468 */         yqs(buffer);
/*      */         break;
/*      */       case 4:
/* 1471 */         bwkp(buffer);
/*      */         break;
/*      */       case 5:
/* 1474 */         mdr(buffer);
/*      */         break;
/*      */       case 6:
/* 1477 */         ufa(buffer);
/*      */         break;
/*      */       case 7:
/* 1480 */         auh(buffer);
/*      */         break;
/*      */       case 8:
/* 1483 */         tim(buffer);
/*      */         break;
/*      */       case 9:
/* 1486 */         sqq(buffer);
/*      */         break;
/*      */       case 10:
/* 1489 */         zlf(buffer);
/*      */         break;
/*      */       case 11:
/* 1492 */         eby(buffer);
/*      */         break;
/*      */       case 12:
/* 1495 */         dhq(buffer);
/*      */         break;
/*      */       case 13:
/* 1498 */         poi(buffer);
/*      */         break;
/*      */       case 14:
/* 1501 */         knp(buffer);
/*      */         break;
/*      */       case 15:
/* 1504 */         ygn(buffer);
/*      */         break;
/*      */     } 
/*      */     
/* 1508 */     if (buffer != null)
/*      */     {
/* 1510 */       buffer.appendSamples(this.xhq, this.fpr);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void ife(qp buffer) {
/* 1549 */     vye();
/* 1550 */     jx(buffer);
/*      */     
/* 1552 */     this.uyu = this.uyu + 1 & 0xF;
/* 1553 */     this.fix = (this.fix == this.pgz) ? this.rxd : this.pgz;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1561 */     for (int p = 0; p < 32; p++) {
/* 1562 */       this.dh[p] = 0.0F;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/* 1567 */   private static final float qdf = (float)(1.0D / 2.0D * Math.cos(0.04908738521234052D));
/* 1568 */   private static final float fuc = (float)(1.0D / 2.0D * Math.cos(0.14726215563702155D));
/* 1569 */   private static final float szb = (float)(1.0D / 2.0D * Math.cos(0.2454369260617026D));
/* 1570 */   private static final float xpf = (float)(1.0D / 2.0D * Math.cos(0.3436116964863836D));
/* 1571 */   private static final float uec = (float)(1.0D / 2.0D * Math.cos(0.44178646691106466D));
/* 1572 */   private static final float hsx = (float)(1.0D / 2.0D * Math.cos(0.5399612373357456D));
/* 1573 */   private static final float laa = (float)(1.0D / 2.0D * Math.cos(0.6381360077604268D));
/* 1574 */   private static final float pog = (float)(1.0D / 2.0D * Math.cos(0.7363107781851077D));
/* 1575 */   private static final float qcd = (float)(1.0D / 2.0D * Math.cos(0.8344855486097889D));
/* 1576 */   private static final float iql = (float)(1.0D / 2.0D * Math.cos(0.9326603190344698D));
/* 1577 */   private static final float qvf = (float)(1.0D / 2.0D * Math.cos(1.030835089459151D));
/* 1578 */   private static final float rrm = (float)(1.0D / 2.0D * Math.cos(1.1290098598838318D));
/* 1579 */   private static final float hxb = (float)(1.0D / 2.0D * Math.cos(1.227184630308513D));
/* 1580 */   private static final float nus = (float)(1.0D / 2.0D * Math.cos(1.325359400733194D));
/* 1581 */   private static final float ye = (float)(1.0D / 2.0D * Math.cos(1.423534171157875D));
/* 1582 */   private static final float lwl = (float)(1.0D / 2.0D * Math.cos(1.521708941582556D));
/* 1583 */   private static final float khv = (float)(1.0D / 2.0D * Math.cos(0.09817477042468103D));
/* 1584 */   private static final float ab = (float)(1.0D / 2.0D * Math.cos(0.2945243112740431D));
/* 1585 */   private static final float bxd = (float)(1.0D / 2.0D * Math.cos(0.4908738521234052D));
/* 1586 */   private static final float erf = (float)(1.0D / 2.0D * Math.cos(0.6872233929727672D));
/* 1587 */   private static final float rjw = (float)(1.0D / 2.0D * Math.cos(0.8835729338221293D));
/* 1588 */   private static final float tju = (float)(1.0D / 2.0D * Math.cos(1.0799224746714913D));
/* 1589 */   private static final float zgq = (float)(1.0D / 2.0D * Math.cos(1.2762720155208536D));
/* 1590 */   private static final float tfl = (float)(1.0D / 2.0D * Math.cos(1.4726215563702154D));
/* 1591 */   private static final float lrq = (float)(1.0D / 2.0D * Math.cos(0.19634954084936207D));
/* 1592 */   private static final float tbd = (float)(1.0D / 2.0D * Math.cos(0.5890486225480862D));
/* 1593 */   private static final float wzg = (float)(1.0D / 2.0D * Math.cos(0.9817477042468103D));
/* 1594 */   private static final float vey = (float)(1.0D / 2.0D * Math.cos(1.3744467859455345D));
/* 1595 */   private static final float ntvh = (float)(1.0D / 2.0D * Math.cos(0.39269908169872414D));
/* 1596 */   private static final float ecf = (float)(1.0D / 2.0D * Math.cos(1.1780972450961724D));
/* 1597 */   private static final float mwu = (float)(1.0D / 2.0D * Math.cos(0.7853981633974483D));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1603 */   private static float[] paf = null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/* 1610 */   private static float[][] atq = (float[][])null;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static float[] xr() {
/*      */     try {
/* 1620 */       Class<float> elemType = float.class;
/* 1621 */       Object o = vzk.obr("sfd.ser", elemType, 512);
/* 1622 */       return (float[])o;
/*      */     }
/* 1624 */     catch (IOException ex) {
/*      */       
/* 1626 */       throw new ExceptionInInitializerError(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static float[][] nu(float[] array, int blockSize) {
/* 1645 */     int size = array.length / blockSize;
/* 1646 */     float[][] split = new float[size][];
/* 1647 */     for (int i = 0; i < size; i++)
/*      */     {
/* 1649 */       split[i] = rk(array, i * blockSize, blockSize);
/*      */     }
/* 1651 */     return split;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static float[] rk(float[] array, int offs, int len) {
/* 1665 */     if (offs + len > array.length)
/*      */     {
/* 1667 */       len = array.length - offs;
/*      */     }
/*      */     
/* 1670 */     if (len < 0) {
/* 1671 */       len = 0;
/*      */     }
/* 1673 */     float[] subarray = new float[len];
/* 1674 */     for (int i = 0; i < len; i++)
/*      */     {
/* 1676 */       subarray[i] = array[offs + i];
/*      */     }
/*      */     
/* 1679 */     return subarray;
/*      */   }
/*      */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\b.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */