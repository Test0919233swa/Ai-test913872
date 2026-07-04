/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ 
/*     */ public class nc {
/*   6 */   public static final MethodHandle[] ict = new MethodHandle[0];
/*   7 */   private static final String[] MODULE_CLASSES = new String[] { "ac", "aj", "al", "an", "ap", "apk", "av", "ax", "azz", "bg", "bq", "bs", "cks", "cl", "d", "dht", "egg", "egh", "f", "ffv", "fp", "gc", "gy", "gz", "ho", "ijq", "iko", "ip", "is", "izs", "ja", "jl", "k", "kd", "ke", "kh", "kl", "ku", "la", "ld", "lmy", "lwu", "mh", "mob", "mu", "my", "nd", "nq", "nw", "o", "ok", "ow", "oz", "pkx", "qc", "qpf", "qw", "rnu", "sf", "sn", "ss", "tc", "tfw", "tlk", "tn", "tv", "ue", "ui", "uy", "v", "vap", "vb", "vu", "wfu", "wgp", "xax", "xk", "xpl", "xu", "xy", "yj", "ze", "zk", "zr", "zt" };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object bt;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  20 */   private final List modules = new ArrayList();
/*     */   
/*     */   public nc() {
/*  23 */     this.bt = this.modules;
/*  24 */     seedModules();
/*     */   }
/*     */   
/*     */   public List kx() {
/*  28 */     return this.modules;
/*     */   }
/*     */   
/*     */   public usf fs(String paramString, int paramInt) {
/*  32 */     if (paramString == null) {
/*  33 */       return null;
/*     */     }
/*  35 */     for (usf usf : this.modules) {
/*  36 */       if (usf instanceof usf) {
/*  37 */         usf usf1 = usf;
/*  38 */         if (paramString.equals(moduleName(usf1))) {
/*  39 */           return usf1;
/*     */         }
/*     */       } 
/*     */     } 
/*  43 */     if (paramInt >= 0 && paramInt < this.modules.size() && this.modules.get(paramInt) instanceof usf) {
/*  44 */       return this.modules.get(paramInt);
/*     */     }
/*  46 */     return null;
/*     */   }
/*     */   
/*     */   public List px() {
/*  50 */     return this.modules;
/*     */   }
/*     */   
/*     */   public List ocp(yb paramyb) {
/*  54 */     if (paramyb == null) {
/*  55 */       return this.modules;
/*     */     }
/*  57 */     ArrayList<usf> arrayList = new ArrayList();
/*  58 */     for (usf usf : this.modules) {
/*  59 */       if (usf instanceof usf && moduleCategory(usf) == paramyb) {
/*  60 */         arrayList.add(usf);
/*     */       }
/*     */     } 
/*  63 */     return arrayList;
/*     */   }
/*     */   
/*     */   public usf is(Class paramClass) {
/*  67 */     if (paramClass == null) {
/*  68 */       return null;
/*     */     }
/*  70 */     for (usf usf : this.modules) {
/*  71 */       if (paramClass.isInstance(usf)) {
/*  72 */         return usf;
/*     */       }
/*     */     } 
/*  75 */     return null;
/*     */   }
/*     */   
/*     */   public void ko(usf paramusf, int paramInt) {
/*  79 */     if (paramusf != null) {
/*     */       try {
/*  81 */         paramusf.mw(paramInt);
/*  82 */       } catch (Throwable throwable) {}
/*     */       
/*  84 */       paramusf.jm = paramInt;
/*  85 */       saveConfig();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void sr(ek paramek) {
/*  90 */     if (paramek == null || paramek.ubd == null || paramek.wad != 1) {
/*     */       return;
/*     */     }
/*  93 */     int i = paramek.ubd.comp_4795();
/*  94 */     if (i == -1) {
/*     */       return;
/*     */     }
/*  97 */     for (usf usf : this.modules) {
/*  98 */       if (usf instanceof usf) { usf usf1 = usf;
/*     */ 
/*     */         
/* 101 */         ab(paramek, usf1);
/* 102 */         if (paramek.ay())
/*     */           return;  }
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean handleKeybind(int paramInt) {
/* 109 */     if (paramInt == -1) {
/* 110 */       return false;
/*     */     }
/* 112 */     for (usf usf : this.modules) {
/* 113 */       if (usf instanceof usf) { usf usf1 = usf;
/*     */ 
/*     */         
/* 116 */         if (matchesKeybind(usf1, paramInt)) {
/* 117 */           setModuleEnabled(usf1, !moduleEnabled(usf1));
/* 118 */           saveConfig();
/* 119 */           return true;
/*     */         }  }
/*     */     
/* 122 */     }  return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void xu(vgo paramvgo) {}
/*     */ 
/*     */   
/*     */   public static void ug(vgo paramvgo, usf paramusf) {}
/*     */   
/*     */   public static void ab(ek paramek, usf paramusf) {
/* 132 */     if (paramek == null || paramusf == null || paramek.ubd == null || paramek.wad != 1) {
/*     */       return;
/*     */     }
/* 135 */     int i = paramek.ubd.comp_4795();
/* 136 */     if (!matchesKeybind(paramusf, i)) {
/*     */       return;
/*     */     }
/* 139 */     setModuleEnabled(paramusf, !moduleEnabled(paramusf));
/* 140 */     paramek.li();
/*     */   }
/*     */   
/*     */   private static boolean matchesKeybind(usf paramusf, int paramInt) {
/* 144 */     if (paramusf == null) {
/* 145 */       return false;
/*     */     }
/* 147 */     int i = paramusf.jm;
/* 148 */     return (paramInt != -1 && i == paramInt && !isClickGuiModule(paramusf));
/*     */   }
/*     */   
/*     */   public static boolean mgn(yb paramyb, usf paramusf) {
/* 152 */     return (paramusf != null && moduleCategory(paramusf) == paramyb);
/*     */   }
/*     */   
/*     */   public static boolean jqc(String paramString, usf paramusf) {
/* 156 */     return (paramusf != null && paramString != null && paramString.equals(moduleName(paramusf)));
/*     */   }
/*     */ 
/*     */   
/*     */   static void au(int paramInt) {}
/*     */ 
/*     */   
/*     */   public void __jnt__init__335709356644597222__() {}
/*     */ 
/*     */   
/*     */   public static void guard() {}
/*     */   
/*     */   private void seedModules() {
/* 169 */     if (!this.modules.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 173 */     seedRealModules();
/* 174 */     if (!this.modules.isEmpty()) {
/*     */       return;
/*     */     }
/*     */     
/* 178 */     yb[] arrayOfYb = categories();
/* 179 */     if (arrayOfYb.length == 0) {
/*     */       return;
/*     */     }
/*     */     
/* 183 */     add("KillAura", "Attacks nearby targets", 0, category(arrayOfYb, 0));
/* 184 */     add("AutoTotem", "Keeps a totem ready", 0, category(arrayOfYb, 0));
/* 185 */     add("Velocity", "Adjusts knockback", 0, category(arrayOfYb, 0));
/* 186 */     add("Speed", "Movement speed module", 0, category(arrayOfYb, 1));
/* 187 */     add("Fly", "Air movement module", 0, category(arrayOfYb, 1));
/* 188 */     add("NoFall", "Prevents fall damage", 0, category(arrayOfYb, 1));
/* 189 */     add("ESP", "Highlights entities", 0, category(arrayOfYb, 2));
/* 190 */     add("Fullbright", "Raises world brightness", 0, category(arrayOfYb, 2));
/* 191 */     add("HUD", "Draws the client overlay", 0, category(arrayOfYb, 2));
/* 192 */     add("Scaffold", "Places blocks while moving", 0, category(arrayOfYb, 4));
/* 193 */     add("ChestStealer", "Moves chest items quickly", 0, category(arrayOfYb, 3));
/* 194 */     add("ClickGUI", "Opens this screen", 344, category(arrayOfYb, 5));
/*     */   }
/*     */   
/*     */   private void add(String paramString1, String paramString2, int paramInt, yb paramyb) {
/* 198 */     if (paramyb == null) {
/*     */       return;
/*     */     }
/*     */     try {
/* 202 */       DiddyModule diddyModule = new DiddyModule(paramString1, paramString2, paramInt, paramyb);
/* 203 */       ensureKeybindSetting(diddyModule);
/* 204 */       this.modules.add(diddyModule);
/* 205 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private void seedRealModules() {
/* 210 */     ClassLoader classLoader = nc.class.getClassLoader();
/* 211 */     for (String str : MODULE_CLASSES) {
/*     */       try {
/* 213 */         Class<?> clazz = Class.forName(str, true, classLoader);
/* 214 */         if (usf.class.isAssignableFrom(clazz))
/*     */         
/*     */         { 
/* 217 */           Constructor<?> constructor = clazz.getDeclaredConstructor(new Class[0]);
/* 218 */           constructor.setAccessible(true);
/* 219 */           Object object = constructor.newInstance(new Object[0]);
/* 220 */           usf usf = (usf)object;
/* 221 */           ensureKeybindSetting(usf);
/* 222 */           this.modules.add(usf); } 
/* 223 */       } catch (Throwable throwable) {}
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static yb[] categories() {
/*     */     try {
/* 230 */       return yb.values();
/* 231 */     } catch (Throwable throwable) {
/* 232 */       return new yb[0];
/*     */     } 
/*     */   }
/*     */   
/*     */   private static yb category(yb[] paramArrayOfyb, int paramInt) {
/* 237 */     return (paramArrayOfyb.length == 0) ? null : paramArrayOfyb[Math.floorMod(paramInt, paramArrayOfyb.length)];
/*     */   }
/*     */   
/*     */   public static String moduleName(usf paramusf) {
/*     */     try {
/* 242 */       String str = paramusf.lj();
/* 243 */       if (str != null) {
/* 244 */         return str;
/*     */       }
/* 246 */     } catch (Throwable throwable) {}
/*     */     
/* 248 */     return paramusf.nb;
/*     */   }
/*     */   
/*     */   public static String moduleDescription(usf paramusf) {
/*     */     try {
/* 253 */       String str = paramusf.gf();
/* 254 */       if (str != null) {
/* 255 */         return str;
/*     */       }
/* 257 */     } catch (Throwable throwable) {}
/*     */     
/* 259 */     return (paramusf.pn == null) ? "" : paramusf.pn;
/*     */   }
/*     */   
/*     */   public static yb moduleCategory(usf paramusf) {
/*     */     try {
/* 264 */       return paramusf.dj();
/* 265 */     } catch (Throwable throwable) {
/* 266 */       return paramusf.mi;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean moduleEnabled(usf paramusf) {
/* 271 */     return (paramusf != null && paramusf.gw);
/*     */   }
/*     */   
/*     */   public static void setModuleEnabled(usf paramusf, boolean paramBoolean) {
/*     */     try {
/* 276 */       paramusf.wz(paramBoolean);
/*     */       return;
/* 278 */     } catch (Throwable throwable) {
/*     */       
/* 280 */       paramusf.gw = paramBoolean;
/*     */       return;
/*     */     } 
/*     */   } public static void ensureKeybindSetting(usf paramusf) {
/* 284 */     if (paramusf == null || isClickGuiModule(paramusf)) {
/*     */       return;
/*     */     }
/*     */     try {
/* 288 */       List list = paramusf.qme();
/* 289 */       hq hq = null;
/* 290 */       for (Iterator<Object> iterator = list.iterator(); iterator.hasNext(); ) {
/* 291 */         hq hq1 = (hq)iterator.next();
/* 292 */         if (hq1 instanceof hq) { hq hq2 = hq1; if (!isModuleKeybindSetting(hq2)) {
/*     */             continue;
/*     */           }
/* 295 */           if (hq == null) {
/* 296 */             hq = hq2; continue;
/*     */           } 
/* 298 */           iterator.remove(); }
/*     */       
/*     */       } 
/* 301 */       if (hq == null) {
/* 302 */         hq = new hq("Keybind", paramusf.jm, true);
/* 303 */         paramusf.gk(hq);
/*     */       } 
/* 305 */       registerKeybindSetting(hq, paramusf);
/* 306 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   public static void syncKeybindFromSetting(usf paramusf) {
/* 311 */     if (paramusf == null) {
/*     */       return;
/*     */     }
/*     */     try {
/* 315 */       for (hq hq : paramusf.qme()) {
/* 316 */         if (hq instanceof hq) { hq hq1 = hq; if (isModuleKeybindSetting(hq1)) {
/* 317 */             int i = hq1.fh();
/*     */             try {
/* 319 */               paramusf.mw(i);
/* 320 */             } catch (Throwable throwable) {}
/*     */             
/* 322 */             paramusf.jm = i; return;
/*     */           }  }
/*     */       
/*     */       } 
/* 326 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   public static void syncKeybindSetting(usf paramusf) {
/* 331 */     if (paramusf == null) {
/*     */       return;
/*     */     }
/*     */     try {
/* 335 */       for (hq hq : paramusf.qme()) {
/* 336 */         if (hq instanceof hq) { hq hq1 = hq; if (isModuleKeybindSetting(hq1)) {
/* 337 */             hq1.zzu(paramusf.jm); return;
/*     */           }  }
/*     */       
/*     */       } 
/* 341 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isClickGuiModule(usf paramusf) {
/* 346 */     String str = moduleName(paramusf);
/* 347 */     return ("Krypton+".equalsIgnoreCase(str) || "ClickGUI"
/* 348 */       .equalsIgnoreCase(str) || "izs"
/* 349 */       .equals(paramusf.getClass().getName()));
/*     */   }
/*     */   
/*     */   private static boolean isModuleKeybindSetting(hq paramhq) {
/* 353 */     if (paramhq == null) {
/* 354 */       return false;
/*     */     }
/*     */     try {
/* 357 */       if (paramhq.uct()) {
/* 358 */         return true;
/*     */       }
/* 360 */     } catch (Throwable throwable) {}
/*     */     
/*     */     try {
/* 363 */       String str = paramhq.fdy();
/* 364 */       if ("Keybind".equalsIgnoreCase(str)) {
/* 365 */         return true;
/*     */       }
/* 367 */     } catch (Throwable throwable) {}
/*     */     
/*     */     try {
/* 370 */       return "Keybind".equalsIgnoreCase(paramhq.nb);
/* 371 */     } catch (Throwable throwable) {
/* 372 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void saveConfig() {
/*     */     try {
/* 378 */       Class.forName("dev.krypton.diddy.DiddyEntrypoint")
/* 379 */         .getMethod("saveConfig", new Class[0])
/* 380 */         .invoke(null, new Object[0]);
/* 381 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static void registerKeybindSetting(Object paramObject, usf paramusf) {
/*     */     try {
/* 387 */       Class.forName("dev.krypton.diddy.DiddyEntrypoint")
/* 388 */         .getMethod("registerKeybindSetting", new Class[] { Object.class, Object.class
/* 389 */           }).invoke(null, new Object[] { paramObject, paramusf });
/* 390 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\nc.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */