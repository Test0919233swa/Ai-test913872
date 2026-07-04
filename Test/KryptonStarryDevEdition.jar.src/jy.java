/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class jy
/*     */   implements lp
/*     */ {
/*     */   protected we azr;
/*     */   protected zb zvf;
/*     */   protected b pcs;
/*     */   protected b xqf;
/*     */   protected qp jmh;
/*     */   protected int pcl;
/*     */   protected int ils;
/*     */   protected int odhs;
/*     */   protected fr[] jzc;
/*  43 */   protected qk srtj = null;
/*     */ 
/*     */   
/*     */   public jy() {
/*  47 */     this.srtj = new qk();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void create(we stream0, zb header0, b filtera, b filterb, qp buffer0, int which_ch0) {
/*  54 */     this.azr = stream0;
/*  55 */     this.zvf = header0;
/*  56 */     this.pcs = filtera;
/*  57 */     this.xqf = filterb;
/*  58 */     this.jmh = buffer0;
/*  59 */     this.pcl = which_ch0;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void decodeFrame() throws ae {
/*  66 */     this.odhs = this.zvf.oxx();
/*  67 */     this.jzc = new fr[32];
/*  68 */     this.ils = this.zvf.pol();
/*     */     
/*  70 */     createSubbands();
/*     */     
/*  72 */     readAllocation();
/*  73 */     readScaleFactorSelection();
/*     */     
/*  75 */     if (this.srtj != null || this.zvf.vsr()) {
/*     */       
/*  77 */       readScaleFactors();
/*     */       
/*  79 */       readSampleData();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void createSubbands() {
/*  87 */     if (this.ils == 3) {
/*  88 */       for (int i = 0; i < this.odhs; i++)
/*  89 */         this.jzc[i] = new dt(i); 
/*  90 */     } else if (this.ils == 1) {
/*     */       int i;
/*  92 */       for (i = 0; i < this.zvf.hcr(); i++)
/*  93 */         this.jzc[i] = new yq(i); 
/*  94 */       for (; i < this.odhs; i++) {
/*  95 */         this.jzc[i] = new fi(i);
/*     */       }
/*     */     } else {
/*     */       
/*  99 */       for (int i = 0; i < this.odhs; i++) {
/* 100 */         this.jzc[i] = new yq(i);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readAllocation() throws ae {
/* 107 */     for (int i = 0; i < this.odhs; i++) {
/* 108 */       this.jzc[i].read_allocation(this.azr, this.zvf, this.srtj);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readScaleFactorSelection() {}
/*     */ 
/*     */ 
/*     */   
/*     */   protected void readScaleFactors() {
/* 119 */     for (int i = 0; i < this.odhs; i++) {
/* 120 */       this.jzc[i].read_scalefactor(this.azr, this.zvf);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void readSampleData() {
/* 125 */     boolean read_ready = false;
/* 126 */     boolean write_ready = false;
/* 127 */     int mode = this.zvf.pol();
/*     */     
/*     */     while (true) {
/*     */       int i;
/* 131 */       for (i = 0; i < this.odhs; i++) {
/* 132 */         read_ready = this.jzc[i].read_sampledata(this.azr);
/*     */       }
/*     */       do {
/* 135 */         for (i = 0; i < this.odhs; i++) {
/* 136 */           write_ready = this.jzc[i].put_next_sample(this.pcl, this.pcs, this.xqf);
/*     */         }
/* 138 */         this.pcs.ife(this.jmh);
/* 139 */         if (this.pcl != 0 || mode == 3)
/* 140 */           continue;  this.xqf.ife(this.jmh);
/* 141 */       } while (!write_ready || 
/* 142 */         !read_ready);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static abstract class fr
/*     */   {
/* 157 */     public static final float[] scalefactors = new float[] { 2.0F, 1.587401F, 1.2599211F, 1.0F, 0.7937005F, 0.62996054F, 0.5F, 0.39685026F, 0.31498027F, 0.25F, 0.19842513F, 0.15749013F, 0.125F, 0.099212565F, 0.07874507F, 0.0625F, 0.049606282F, 0.039372534F, 0.03125F, 0.024803141F, 0.019686267F, 0.015625F, 0.012401571F, 0.009843133F, 0.0078125F, 0.0062007853F, 0.0049215667F, 0.00390625F, 0.0031003926F, 0.0024607833F, 0.001953125F, 0.0015501963F, 0.0012303917F, 9.765625E-4F, 7.7509816E-4F, 6.1519584E-4F, 4.8828125E-4F, 3.8754908E-4F, 3.0759792E-4F, 2.4414062E-4F, 1.9377454E-4F, 1.5379896E-4F, 1.2207031E-4F, 9.688727E-5F, 7.689948E-5F, 6.1035156E-5F, 4.8443635E-5F, 3.844974E-5F, 3.0517578E-5F, 2.4221818E-5F, 1.922487E-5F, 1.5258789E-5F, 1.2110909E-5F, 9.612435E-6F, 7.6293945E-6F, 6.0554544E-6F, 4.8062175E-6F, 3.8146973E-6F, 3.0277272E-6F, 2.4031087E-6F, 1.9073486E-6F, 1.5138636E-6F, 1.2015544E-6F, 0.0F };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public abstract void read_allocation(we param1we, zb param1zb, qk param1qk) throws ae;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public abstract void read_scalefactor(we param1we, zb param1zb);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public abstract boolean read_sampledata(we param1we);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public abstract boolean put_next_sample(int param1Int, b param1b1, b param1b2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static class dt
/*     */     extends fr
/*     */   {
/* 192 */     public static final float[] table_factor = new float[] { 0.0F, 0.6666667F, 0.2857143F, 0.13333334F, 0.06451613F, 0.031746034F, 0.015748031F, 0.007843138F, 0.0039138943F, 0.0019550342F, 9.770396E-4F, 4.884005E-4F, 2.4417043E-4F, 1.2207776E-4F, 6.103702E-5F };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 201 */     public static final float[] table_offset = new float[] { 0.0F, -0.6666667F, -0.8571429F, -0.9333334F, -0.9677419F, -0.98412704F, -0.992126F, -0.9960785F, -0.99804306F, -0.9990225F, -0.9995115F, -0.99975586F, -0.9998779F, -0.99993896F, -0.9999695F };
/*     */ 
/*     */     
/*     */     protected int subbandnumber;
/*     */ 
/*     */     
/*     */     protected int samplenumber;
/*     */     
/*     */     protected int allocation;
/*     */     
/*     */     protected float scalefactor;
/*     */     
/*     */     protected int samplelength;
/*     */     
/*     */     protected float sample;
/*     */     
/*     */     protected float factor;
/*     */     
/*     */     protected float offset;
/*     */ 
/*     */     
/*     */     public dt(int subbandnumber) {
/* 223 */       this.subbandnumber = subbandnumber;
/* 224 */       this.samplenumber = 0;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void read_allocation(we stream, zb header, qk crc) throws ae {
/* 232 */       if ((this.allocation = stream.um(4)) == 15)
/*     */       {
/*     */         
/* 235 */         throw new ae(514, null);
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 240 */       if (crc != null) crc.bdd(this.allocation, 4); 
/* 241 */       if (this.allocation != 0) {
/*     */         
/* 243 */         this.samplelength = this.allocation + 1;
/* 244 */         this.factor = table_factor[this.allocation];
/* 245 */         this.offset = table_offset[this.allocation];
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void read_scalefactor(we stream, zb header) {
/* 254 */       if (this.allocation != 0) this.scalefactor = scalefactors[stream.um(6)];
/*     */     
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean read_sampledata(we stream) {
/* 262 */       if (this.allocation != 0)
/*     */       {
/* 264 */         this.sample = stream.um(this.samplelength);
/*     */       }
/* 266 */       if (++this.samplenumber == 12) {
/*     */         
/* 268 */         this.samplenumber = 0;
/* 269 */         return true;
/*     */       } 
/* 271 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean put_next_sample(int channels, b filter1, b filter2) {
/* 279 */       if (this.allocation != 0 && channels != 2) {
/*     */         
/* 281 */         float scaled_sample = (this.sample * this.factor + this.offset) * this.scalefactor;
/* 282 */         filter1.yu(scaled_sample, this.subbandnumber);
/*     */       } 
/* 284 */       return true;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static class fi
/*     */     extends dt
/*     */   {
/*     */     protected float sux;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public fi(int subbandnumber) {
/* 300 */       super(subbandnumber);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void read_allocation(we stream, zb header, qk crc) throws ae {
/* 308 */       super.read_allocation(stream, header, crc);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void read_scalefactor(we stream, zb header) {
/* 316 */       if (this.allocation != 0) {
/*     */         
/* 318 */         this.scalefactor = scalefactors[stream.um(6)];
/* 319 */         this.sux = scalefactors[stream.um(6)];
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean read_sampledata(we stream) {
/* 328 */       return super.read_sampledata(stream);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean put_next_sample(int channels, b filter1, b filter2) {
/* 336 */       if (this.allocation != 0) {
/*     */         
/* 338 */         this.sample = this.sample * this.factor + this.offset;
/* 339 */         if (channels == 0) {
/*     */           
/* 341 */           float sample1 = this.sample * this.scalefactor;
/* 342 */           float sample2 = this.sample * this.sux;
/* 343 */           filter1.yu(sample1, this.subbandnumber);
/* 344 */           filter2.yu(sample2, this.subbandnumber);
/*     */         }
/* 346 */         else if (channels == 1) {
/*     */           
/* 348 */           float sample1 = this.sample * this.scalefactor;
/* 349 */           filter1.yu(sample1, this.subbandnumber);
/*     */         }
/*     */         else {
/*     */           
/* 353 */           float sample2 = this.sample * this.sux;
/* 354 */           filter1.yu(sample2, this.subbandnumber);
/*     */         } 
/*     */       } 
/* 357 */       return true;
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   static class yq
/*     */     extends dt
/*     */   {
/*     */     protected int xb;
/*     */     
/*     */     protected float sux;
/*     */     
/*     */     protected int ii;
/*     */     
/*     */     protected float foo;
/*     */     
/*     */     protected float go;
/*     */     
/*     */     protected float gcr;
/*     */     
/*     */     public yq(int subbandnumber) {
/* 378 */       super(subbandnumber);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void read_allocation(we stream, zb header, qk crc) throws ae {
/* 386 */       this.allocation = stream.um(4);
/* 387 */       this.xb = stream.um(4);
/* 388 */       if (crc != null) {
/*     */         
/* 390 */         crc.bdd(this.allocation, 4);
/* 391 */         crc.bdd(this.xb, 4);
/*     */       } 
/* 393 */       if (this.allocation != 0) {
/*     */         
/* 395 */         this.samplelength = this.allocation + 1;
/* 396 */         this.factor = table_factor[this.allocation];
/* 397 */         this.offset = table_offset[this.allocation];
/*     */       } 
/* 399 */       if (this.xb != 0) {
/*     */         
/* 401 */         this.ii = this.xb + 1;
/* 402 */         this.go = table_factor[this.xb];
/* 403 */         this.gcr = table_offset[this.xb];
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void read_scalefactor(we stream, zb header) {
/* 412 */       if (this.allocation != 0) this.scalefactor = scalefactors[stream.um(6)]; 
/* 413 */       if (this.xb != 0) this.sux = scalefactors[stream.um(6)];
/*     */     
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean read_sampledata(we stream) {
/* 421 */       boolean returnvalue = super.read_sampledata(stream);
/* 422 */       if (this.xb != 0)
/*     */       {
/* 424 */         this.foo = stream.um(this.ii);
/*     */       }
/* 426 */       return returnvalue;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean put_next_sample(int channels, b filter1, b filter2) {
/* 434 */       super.put_next_sample(channels, filter1, filter2);
/* 435 */       if (this.xb != 0 && channels != 1) {
/*     */         
/* 437 */         float sample2 = (this.foo * this.go + this.gcr) * this.sux;
/*     */         
/* 439 */         if (channels == 0) {
/* 440 */           filter2.yu(sample2, this.subbandnumber);
/*     */         } else {
/* 442 */           filter1.yu(sample2, this.subbandnumber);
/*     */         } 
/* 444 */       }  return true;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\jy.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */