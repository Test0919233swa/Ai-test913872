/*     */ import com.google.gson.JsonArray;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.google.gson.JsonPrimitive;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.BufferedWriter;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Method;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Stream;
/*     */ 
/*     */ public class xw {
/*  18 */   public static final MethodHandle[] bax = new MethodHandle[0];
/*  19 */   private static final String[] CATEGORY_NAMES = new String[] { "StarryDev", "StarryDev", "StarryDev", "StarryDev", "StarryDev", "StarryDev" };
/*     */ 
/*     */   
/*  22 */   private static final String[][] MODULE_ROWS = new String[][] { { "KillAura", "Attacks nearby targets", "0" }, { "AutoTotem", "Keeps a totem ready", "0" }, { "Velocity", "Adjusts knockback", "0" }, { "Speed", "Movement speed module", "1" }, { "Fly", "Air movement module", "1" }, { "NoFall", "Prevents fall damage", "1" }, { "ESP", "Highlights entities", "2" }, { "Fullbright", "Raises world brightness", "2" }, { "HUD", "Draws the client overlay", "2" }, { "ChestStealer", "Moves chest items quickly", "3" }, { "Scaffold", "Places blocks while moving", "4" }, { "ClickGUI", "Opens this screen", "5" } };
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
/*  36 */   public JsonObject leg = new JsonObject();
/*     */   private final Path configDir;
/*     */   private final Path activeProfilePath;
/*     */   private Path configPath;
/*     */   
/*     */   public xw() {
/*  42 */     this.configDir = Path.of(System.getProperty("user.dir", "."), new String[] { "config", "kryptonplus" });
/*  43 */     this.activeProfilePath = this.configDir.resolve("active-profile.txt");
/*  44 */     this.configPath = readActiveConfigPath();
/*  45 */     loadFromDisk();
/*     */   }
/*     */   
/*     */   public String ns() {
/*  49 */     return nck(false).toString();
/*     */   }
/*     */   
/*     */   public String cg() {
/*  53 */     return nck(true).toString();
/*     */   }
/*     */   
/*     */   public JsonObject nck(boolean paramBoolean) {
/*  57 */     JsonObject jsonObject1 = (this.leg == null) ? new JsonObject() : this.leg.deepCopy();
/*  58 */     JsonObject jsonObject2 = new JsonObject();
/*  59 */     for (usf usf : modules()) {
/*  60 */       if (usf instanceof usf) { usf usf1 = usf;
/*  61 */         String str = nc.moduleName(usf1);
/*  62 */         jsonObject2.add((str == null || str.isBlank()) ? usf1.getClass().getName() : str, (JsonElement)
/*  63 */             moduleToJson(usf1, paramBoolean)); }
/*     */     
/*     */     } 
/*  66 */     jsonObject1.add("modules", (JsonElement)jsonObject2);
/*  67 */     return jsonObject1;
/*     */   }
/*     */   
/*     */   public void lp(qee paramqee, usf paramusf) {
/*     */     try {
/*  72 */       paramqee.l();
/*  73 */     } catch (Throwable throwable) {}
/*     */     
/*  75 */     saveCurrent();
/*     */   }
/*     */   
/*     */   public void za() {
/*  79 */     saveCurrent();
/*  80 */     publishGuiData(null);
/*     */   }
/*     */   
/*     */   public void cq(String paramString, boolean paramBoolean) {
/*  84 */     rzs(paramString, paramBoolean, false);
/*     */   }
/*     */   
/*     */   public void rzs(String paramString, boolean paramBoolean1, boolean paramBoolean2) {
/*  88 */     if (paramBoolean1) {
/*  89 */       saveProfile(paramString, paramBoolean2);
/*     */     } else {
/*  91 */       loadProfileOrJson(paramString);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void fz(qee paramqee, JsonElement paramJsonElement, usf paramusf) {
/*  96 */     if (paramqee == null || paramJsonElement == null || paramJsonElement.isJsonNull()) {
/*     */       return;
/*     */     }
/*     */     try {
/* 100 */       paramqee.vz(paramJsonElement);
/* 101 */       applySettingValue(paramqee, paramJsonElement);
/* 102 */       paramqee.l();
/* 103 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   public void hsx(qee paramqee, JsonObject paramJsonObject) {
/* 108 */     if (paramqee == null || paramJsonObject == null) {
/*     */       return;
/*     */     }
/*     */     try {
/* 112 */       paramJsonObject.add(settingName(paramqee), settingToJson(paramqee));
/* 113 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   public void yw(bmc parambmc, byte[]... paramVarArgs) {}
/*     */ 
/*     */   
/*     */   public void ppu(int paramInt) {
/* 121 */     loadProfileByIndex(paramInt);
/*     */   }
/*     */   
/*     */   public void ddc(int paramInt, String paramString) {
/* 125 */     if (paramString != null && !paramString.isBlank()) {
/* 126 */       saveProfile(paramString, false);
/*     */     }
/* 128 */     publishGuiData(paramString);
/*     */   }
/*     */   
/*     */   public void yt(int paramInt) {
/* 132 */     saveProfileByIndex(paramInt);
/* 133 */     publishGuiData(null);
/*     */   }
/*     */   
/*     */   public void zr(int paramInt) {
/* 137 */     deleteProfileByIndex(paramInt);
/* 138 */     publishGuiData(null);
/*     */   }
/*     */   
/*     */   public void djd(int paramInt) {
/* 142 */     loadProfileByIndex(paramInt);
/* 143 */     publishGuiData(null);
/*     */   }
/*     */   
/*     */   public void sp(String paramString) {
/* 147 */     saveProfile(paramString, false);
/* 148 */     publishGuiData(paramString);
/*     */   }
/*     */   
/*     */   public void by(String paramString) {
/* 152 */     loadProfileOrJson(paramString);
/* 153 */     publishGuiData(paramString);
/*     */   }
/*     */   
/*     */   public void ghp() {
/* 157 */     loadProfileOrJson("default");
/* 158 */     publishGuiData(null);
/*     */   }
/*     */   
/*     */   public void ucc() {
/* 162 */     saveProfile("default", false);
/* 163 */     publishGuiData(null);
/*     */   }
/*     */   
/*     */   public void vd(String paramString) {
/* 167 */     deleteProfile(paramString);
/* 168 */     publishGuiData(paramString);
/*     */   }
/*     */   
/*     */   public int dgx(String paramString) {
/* 172 */     return 0;
/*     */   }
/*     */   
/*     */   public List svi(String paramString) {
/* 176 */     return categoryRows();
/*     */   }
/*     */   
/*     */   public List ppn(String paramString) {
/* 180 */     return moduleRows(paramString);
/*     */   }
/*     */   
/*     */   private static ArrayList categoryRows() {
/* 184 */     ArrayList<iy> arrayList = new ArrayList();
/* 185 */     yb[] arrayOfYb = categories();
/* 186 */     if (arrayOfYb.length != 0) {
/* 187 */       for (byte b1 = 0; b1 < arrayOfYb.length; b1++) {
/* 188 */         arrayList.add(new iy(b1, categoryName(arrayOfYb[b1], b1), 0L));
/*     */       }
/* 190 */       return arrayList;
/*     */     } 
/* 192 */     for (byte b = 0; b < CATEGORY_NAMES.length; b++) {
/* 193 */       arrayList.add(new iy(b, CATEGORY_NAMES[b], 0L));
/*     */     }
/* 195 */     return arrayList;
/*     */   }
/*     */   
/*     */   private static ArrayList moduleRows(String paramString) {
/* 199 */     ArrayList<ev> arrayList = new ArrayList();
/* 200 */     String str = (paramString == null) ? "" : paramString.trim().toLowerCase();
/* 201 */     List<Object> list = modules();
/* 202 */     if (!list.isEmpty()) {
/* 203 */       for (byte b1 = 0; b1 < list.size(); b1++) {
/* 204 */         usf usf = (usf)list.get(b1);
/* 205 */         if (usf instanceof usf) { usf usf1 = usf;
/*     */ 
/*     */           
/* 208 */           String str1 = safe(nc.moduleName(usf1));
/* 209 */           String str2 = safe(nc.moduleDescription(usf1));
/* 210 */           yb yb = nc.moduleCategory(usf1);
/* 211 */           String str3 = categoryName(yb, (yb == null) ? 0 : yb.ordinal());
/* 212 */           if (str.isEmpty() || str1
/* 213 */             .toLowerCase().contains(str) || str2
/* 214 */             .toLowerCase().contains(str) || str3
/* 215 */             .toLowerCase().contains(str))
/*     */           {
/*     */             
/* 218 */             arrayList.add(new ev(b1, str1, str2, (yb == null) ? 0 : yb.ordinal())); }  }
/*     */       
/* 220 */       }  return arrayList;
/*     */     } 
/* 222 */     for (byte b = 0; b < MODULE_ROWS.length; b++) {
/* 223 */       String[] arrayOfString = MODULE_ROWS[b];
/* 224 */       if (str.isEmpty() || arrayOfString[0]
/* 225 */         .toLowerCase().contains(str) || arrayOfString[1]
/* 226 */         .toLowerCase().contains(str) || CATEGORY_NAMES[
/* 227 */           Integer.parseInt(arrayOfString[2])].toLowerCase().contains(str))
/*     */       {
/*     */         
/* 230 */         arrayList.add(new ev(b, arrayOfString[0], arrayOfString[1], Integer.parseInt(arrayOfString[2]))); } 
/*     */     } 
/* 232 */     return arrayList;
/*     */   }
/*     */   
/*     */   private static List modules() {
/* 236 */     Object object = fa.euq;
/* 237 */     if (object instanceof fa) { fa fa = (fa)object;
/*     */       try {
/* 239 */         Object object1 = fa.bs;
/* 240 */         if (object1 instanceof nc) { nc nc = (nc)object1;
/* 241 */           return nc.kx(); }
/*     */       
/* 243 */       } catch (Throwable throwable) {} }
/*     */ 
/*     */     
/* 246 */     return Collections.emptyList();
/*     */   }
/*     */   
/*     */   private static yb[] categories() {
/*     */     try {
/* 251 */       return yb.values();
/* 252 */     } catch (Throwable throwable) {
/* 253 */       return new yb[0];
/*     */     } 
/*     */   }
/*     */   
/*     */   private static String categoryName(yb paramyb, int paramInt) {
/* 258 */     return "StarryDev";
/*     */   }
/*     */   
/*     */   private static String safe(String paramString) {
/* 262 */     return (paramString == null) ? "" : paramString;
/*     */   }
/*     */   
/*     */   private static void publishGuiData(String paramString) {
/* 266 */     nki nki = currentGui();
/* 267 */     if (nki == null) {
/*     */       return;
/*     */     }
/* 270 */     nki.ds(0, categoryRows());
/* 271 */     nki.ehf(moduleRows(paramString));
/*     */   }
/*     */   
/*     */   private static nki currentGui() {
/* 275 */     Object object = fa.euq;
/* 276 */     if (object instanceof fa) { fa fa = (fa)object; Object object1 = fa.ql; if (object1 instanceof nki) return (nki)object1;
/*     */        }
/*     */     
/* 279 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void guard() {}
/*     */   
/*     */   public void applyConfig() {
/* 286 */     applyJson(this.leg);
/*     */   }
/*     */   
/*     */   private void applyJson(JsonObject paramJsonObject) {
/* 290 */     JsonObject jsonObject = object(paramJsonObject, "modules");
/* 291 */     if (jsonObject == null) {
/*     */       return;
/*     */     }
/* 294 */     for (usf usf : modules()) {
/* 295 */       if (usf instanceof usf) { usf usf1 = usf;
/*     */ 
/*     */         
/* 298 */         String str = nc.moduleName(usf1);
/* 299 */         JsonObject jsonObject1 = object(jsonObject, str);
/* 300 */         if (jsonObject1 == null) {
/* 301 */           jsonObject1 = object(jsonObject, usf1.getClass().getName());
/*     */         }
/* 303 */         if (jsonObject1 == null) {
/*     */           continue;
/*     */         }
/* 306 */         JsonElement jsonElement1 = jsonObject1.get("enabled");
/* 307 */         if (jsonElement1 != null && jsonElement1.isJsonPrimitive() && jsonElement1.getAsJsonPrimitive().isBoolean()) {
/* 308 */           nc.setModuleEnabled(usf1, jsonElement1.getAsBoolean());
/*     */         }
/* 310 */         JsonElement jsonElement2 = jsonObject1.get("key");
/* 311 */         if (jsonElement2 != null && jsonElement2.isJsonPrimitive() && jsonElement2.getAsJsonPrimitive().isNumber()) {
/* 312 */           int i = jsonElement2.getAsInt();
/*     */           try {
/* 314 */             usf1.mw(i);
/* 315 */           } catch (Throwable throwable) {}
/*     */           
/* 317 */           usf1.jm = i;
/*     */         } 
/* 319 */         nc.ensureKeybindSetting(usf1);
/* 320 */         nc.syncKeybindSetting(usf1);
/* 321 */         JsonObject jsonObject2 = object(jsonObject1, "settings");
/* 322 */         if (jsonObject2 != null)
/* 323 */           applySettings(usf1, jsonObject2);  }
/*     */     
/*     */     } 
/*     */   }
/*     */   
/*     */   public void saveCurrent() {
/* 329 */     this.leg = nck(false);
/* 330 */     saveToDisk();
/*     */   }
/*     */   
/*     */   private JsonObject moduleToJson(usf paramusf, boolean paramBoolean) {
/* 334 */     nc.ensureKeybindSetting(paramusf);
/* 335 */     JsonObject jsonObject1 = new JsonObject();
/* 336 */     jsonObject1.addProperty("enabled", Boolean.valueOf(nc.moduleEnabled(paramusf)));
/* 337 */     jsonObject1.addProperty("key", Integer.valueOf(paramusf.jm));
/* 338 */     jsonObject1.addProperty("class", paramusf.getClass().getName());
/* 339 */     JsonObject jsonObject2 = new JsonObject();
/* 340 */     JsonArray jsonArray = new JsonArray();
/*     */     try {
/* 342 */       for (qee qee : paramusf.qme()) {
/* 343 */         if (qee instanceof qee) { qee qee1 = qee;
/*     */ 
/*     */           
/* 346 */           if (isModuleKeybindSetting(qee1)) {
/*     */             continue;
/*     */           }
/* 349 */           if (paramBoolean) {
/*     */             try {
/* 351 */               if (!qee1.s()) {
/*     */                 continue;
/*     */               }
/* 354 */             } catch (Throwable throwable) {}
/*     */           }
/*     */           
/* 357 */           JsonElement jsonElement = settingToJson(qee1);
/* 358 */           jsonObject2.add(settingName(qee1), jsonElement);
/*     */           
/* 360 */           JsonObject jsonObject = new JsonObject();
/* 361 */           jsonObject.addProperty("name", settingName(qee1));
/* 362 */           jsonObject.addProperty("field", qee1.nb);
/* 363 */           jsonObject.addProperty("class", qee1.getClass().getName());
/* 364 */           jsonObject.add("value", jsonElement);
/* 365 */           jsonArray.add((JsonElement)jsonObject); } 
/*     */       } 
/* 367 */     } catch (Throwable throwable) {}
/*     */     
/* 369 */     jsonObject1.add("settings", (JsonElement)jsonObject2);
/* 370 */     jsonObject1.add("settingsList", (JsonElement)jsonArray);
/* 371 */     return jsonObject1;
/*     */   }
/*     */   
/*     */   private void applySettings(usf paramusf, JsonObject paramJsonObject) {
/* 375 */     JsonArray jsonArray = null;
/*     */     try {
/* 377 */       JsonObject jsonObject = findSavedModule(paramusf);
/* 378 */       JsonElement jsonElement = (jsonObject == null) ? null : jsonObject.get("settingsList");
/* 379 */       if (jsonElement != null && jsonElement.isJsonArray()) {
/* 380 */         jsonArray = jsonElement.getAsJsonArray();
/*     */       }
/* 382 */     } catch (Throwable throwable) {}
/*     */     
/*     */     try {
/* 385 */       byte b = 0;
/* 386 */       for (qee qee : paramusf.qme()) {
/* 387 */         if (qee instanceof qee) { qee qee1 = qee;
/*     */ 
/*     */           
/* 390 */           if (isModuleKeybindSetting(qee1)) {
/*     */             continue;
/*     */           }
/* 393 */           JsonElement jsonElement = paramJsonObject.get(settingName(qee1));
/* 394 */           if (jsonElement == null) {
/* 395 */             jsonElement = paramJsonObject.get(qee1.nb);
/*     */           }
/* 397 */           if (jsonElement == null) {
/* 398 */             jsonElement = valueFromSettingsList(jsonArray, qee1, b);
/*     */           }
/* 400 */           fz(qee1, jsonElement, paramusf);
/* 401 */           b++; } 
/*     */       } 
/* 403 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private JsonObject findSavedModule(usf paramusf) {
/* 408 */     JsonObject jsonObject1 = object(this.leg, "modules");
/* 409 */     if (jsonObject1 == null || paramusf == null) {
/* 410 */       return null;
/*     */     }
/* 412 */     String str = nc.moduleName(paramusf);
/* 413 */     JsonObject jsonObject2 = object(jsonObject1, str);
/* 414 */     if (jsonObject2 == null) {
/* 415 */       jsonObject2 = object(jsonObject1, paramusf.getClass().getName());
/*     */     }
/* 417 */     return jsonObject2;
/*     */   }
/*     */   
/*     */   private static JsonElement valueFromSettingsList(JsonArray paramJsonArray, qee paramqee, int paramInt) {
/* 421 */     if (paramJsonArray == null || paramqee == null) {
/* 422 */       return null;
/*     */     }
/* 424 */     String str1 = settingName(paramqee);
/* 425 */     String str2 = paramqee.nb;
/* 426 */     String str3 = paramqee.getClass().getName();
/* 427 */     JsonObject jsonObject = null;
/* 428 */     if (paramInt >= 0 && paramInt < paramJsonArray.size()) {
/* 429 */       JsonElement jsonElement = paramJsonArray.get(paramInt);
/* 430 */       if (jsonElement != null && jsonElement.isJsonObject()) {
/* 431 */         jsonObject = jsonElement.getAsJsonObject();
/* 432 */         if (matchesSettingEntry(jsonObject, str1, str2, str3)) {
/* 433 */           return jsonObject.get("value");
/*     */         }
/*     */       } 
/*     */     } 
/* 437 */     for (JsonElement jsonElement : paramJsonArray) {
/* 438 */       if (jsonElement == null || !jsonElement.isJsonObject()) {
/*     */         continue;
/*     */       }
/* 441 */       JsonObject jsonObject1 = jsonElement.getAsJsonObject();
/* 442 */       if (matchesSettingEntry(jsonObject1, str1, str2, str3)) {
/* 443 */         return jsonObject1.get("value");
/*     */       }
/*     */     } 
/* 446 */     return null;
/*     */   }
/*     */   
/*     */   private static boolean matchesSettingEntry(JsonObject paramJsonObject, String paramString1, String paramString2, String paramString3) {
/* 450 */     if (paramJsonObject == null) {
/* 451 */       return false;
/*     */     }
/* 453 */     String str1 = string(paramJsonObject, "class");
/* 454 */     if (str1 != null && paramString3 != null && !str1.equals(paramString3)) {
/* 455 */       return false;
/*     */     }
/* 457 */     String str2 = string(paramJsonObject, "name");
/* 458 */     String str3 = string(paramJsonObject, "field");
/* 459 */     return ((str2 != null && str2.equals(paramString1)) || (str3 != null && str3
/* 460 */       .equals(paramString2)));
/*     */   }
/*     */   
/*     */   private static String string(JsonObject paramJsonObject, String paramString) {
/* 464 */     JsonElement jsonElement = (paramJsonObject == null) ? null : paramJsonObject.get(paramString);
/* 465 */     return (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) ? 
/* 466 */       jsonElement.getAsString() : 
/* 467 */       null;
/*     */   }
/*     */   
/*     */   private void saveProfile(String paramString, boolean paramBoolean) {
/* 471 */     String str = normalizeProfileName(paramString);
/* 472 */     this.configPath = this.configDir.resolve(str + ".json");
/* 473 */     this.leg = nck(paramBoolean);
/* 474 */     saveToDisk();
/*     */   }
/*     */   
/*     */   private void loadProfileOrJson(String paramString) {
/* 478 */     if (paramString != null && paramString.trim().startsWith("{")) {
/*     */       try {
/* 480 */         JsonElement jsonElement = JsonParser.parseString(paramString);
/* 481 */         if (jsonElement != null && jsonElement.isJsonObject()) {
/* 482 */           this.leg = jsonElement.getAsJsonObject();
/* 483 */           applyJson(this.leg);
/* 484 */           saveToDisk();
/*     */         } 
/* 486 */       } catch (Throwable throwable) {}
/*     */       
/*     */       return;
/*     */     } 
/* 490 */     String str = normalizeProfileName(paramString);
/* 491 */     this.configPath = this.configDir.resolve(str + ".json");
/* 492 */     loadFromDisk();
/* 493 */     applyConfig();
/*     */   }
/*     */   
/*     */   private void loadProfileByIndex(int paramInt) {
/* 497 */     Path path = profileByIndex(paramInt);
/* 498 */     if (path == null) {
/*     */       return;
/*     */     }
/* 501 */     this.configPath = path;
/* 502 */     loadFromDisk();
/* 503 */     applyConfig();
/*     */   }
/*     */   
/*     */   private void saveProfileByIndex(int paramInt) {
/* 507 */     Path path = profileByIndex(paramInt);
/* 508 */     if (path != null) {
/* 509 */       this.configPath = path;
/*     */     }
/* 511 */     saveCurrent();
/*     */   }
/*     */   
/*     */   private void deleteProfileByIndex(int paramInt) {
/* 515 */     Path path = profileByIndex(paramInt);
/* 516 */     if (path != null) {
/* 517 */       deleteProfile(path.getFileName().toString().replaceFirst("\\.json$", ""));
/*     */     }
/*     */   }
/*     */   
/*     */   private void deleteProfile(String paramString) {
/*     */     try {
/* 523 */       Files.deleteIfExists(this.configDir.resolve(normalizeProfileName(paramString) + ".json"));
/* 524 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private Path profileByIndex(int paramInt) {
/*     */     try {
/* 530 */       List<Path> list = listProfiles();
/* 531 */       if (paramInt >= 0 && paramInt < list.size()) {
/* 532 */         return list.get(paramInt);
/*     */       }
/* 534 */     } catch (Throwable throwable) {}
/*     */     
/* 536 */     return null;
/*     */   }
/*     */   
/*     */   private List<Path> listProfiles() throws IOException {
/* 540 */     if (!Files.isDirectory(this.configDir, new java.nio.file.LinkOption[0])) {
/* 541 */       return Collections.emptyList();
/*     */     }
/* 543 */     Stream<Path> stream = Files.list(this.configDir);
/*     */ 
/*     */ 
/*     */     
/* 547 */     try { List<Path> list = stream.filter(paramPath -> paramPath.getFileName().toString().endsWith(".json")).sorted(Comparator.comparing(paramPath -> paramPath.getFileName().toString())).toList();
/* 548 */       if (stream != null) stream.close();  return list; }
/*     */     catch (Throwable throwable) { if (stream != null)
/*     */         try { stream.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 553 */      } private void loadFromDisk() { try { if (!Files.isRegularFile(this.configPath, new java.nio.file.LinkOption[0])) {
/* 554 */         this.leg = new JsonObject();
/*     */         return;
/*     */       } 
/* 557 */       BufferedReader bufferedReader = Files.newBufferedReader(this.configPath, StandardCharsets.UTF_8); 
/* 558 */       try { JsonElement jsonElement = JsonParser.parseReader(bufferedReader);
/* 559 */         this.leg = (jsonElement != null && jsonElement.isJsonObject()) ? jsonElement.getAsJsonObject() : new JsonObject();
/* 560 */         if (bufferedReader != null) bufferedReader.close();  } catch (Throwable throwable) { if (bufferedReader != null)
/* 561 */           try { bufferedReader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Throwable throwable)
/* 562 */     { this.leg = new JsonObject(); }
/*     */      }
/*     */ 
/*     */   
/*     */   private void saveToDisk() {
/*     */     try {
/* 568 */       Files.createDirectories(this.configPath.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/* 569 */       BufferedWriter bufferedWriter = Files.newBufferedWriter(this.configPath, StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]); 
/* 570 */       try { bufferedWriter.write((this.leg == null) ? "{}" : this.leg.toString());
/* 571 */         if (bufferedWriter != null) bufferedWriter.close();  } catch (Throwable throwable) { if (bufferedWriter != null)
/* 572 */           try { bufferedWriter.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  Files.writeString(this.activeProfilePath, profileName(this.configPath), StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
/* 573 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private Path readActiveConfigPath() {
/*     */     try {
/* 579 */       if (Files.isRegularFile(this.activeProfilePath, new java.nio.file.LinkOption[0])) {
/* 580 */         String str = Files.readString(this.activeProfilePath, StandardCharsets.UTF_8).trim();
/* 581 */         if (!str.isBlank()) {
/* 582 */           return this.configDir.resolve(normalizeProfileName(str) + ".json");
/*     */         }
/*     */       } 
/* 585 */     } catch (Throwable throwable) {}
/*     */     
/* 587 */     return this.configDir.resolve("default.json");
/*     */   }
/*     */   
/*     */   private static JsonObject object(JsonObject paramJsonObject, String paramString) {
/* 591 */     if (paramJsonObject == null || paramString == null) {
/* 592 */       return null;
/*     */     }
/* 594 */     JsonElement jsonElement = paramJsonObject.get(paramString);
/* 595 */     return (jsonElement != null && jsonElement.isJsonObject()) ? jsonElement.getAsJsonObject() : null;
/*     */   }
/*     */   
/*     */   private static String settingName(qee paramqee) {
/*     */     try {
/* 600 */       String str = paramqee.fdy();
/* 601 */       if (str != null && !str.isBlank()) {
/* 602 */         return str;
/*     */       }
/* 604 */     } catch (Throwable throwable) {}
/*     */     
/*     */     try {
/* 607 */       if (paramqee.nb != null && !paramqee.nb.isBlank()) {
/* 608 */         return paramqee.nb;
/*     */       }
/* 610 */     } catch (Throwable throwable) {}
/*     */     
/* 612 */     return paramqee.getClass().getName();
/*     */   }
/*     */   
/*     */   private static JsonElement settingToJson(qee paramqee) {
/* 616 */     JsonElement jsonElement = pickerSettingToJson(paramqee);
/* 617 */     if (jsonElement != null) {
/* 618 */       return jsonElement;
/*     */     }
/*     */     try {
/* 621 */       JsonElement jsonElement1 = paramqee.r();
/* 622 */       if (jsonElement1 != null) {
/* 623 */         return jsonElement1;
/*     */       }
/* 625 */     } catch (Throwable throwable) {}
/*     */     
/* 627 */     return reflectiveSettingJson(paramqee);
/*     */   }
/*     */   
/*     */   private static JsonElement pickerSettingToJson(qee paramqee) {
/* 631 */     if (paramqee == null) {
/* 632 */       return null;
/*     */     }
/* 634 */     String str = paramqee.getClass().getName();
/* 635 */     if ("efi".equals(str) || "zv".equals(str)) {
/* 636 */       return (JsonElement)colorMapSettingToJson(paramqee, str);
/*     */     }
/* 638 */     if ("lo".equals(str) || "pdf".equals(str) || "em".equals(str)) {
/* 639 */       return (JsonElement)setSettingToJson(paramqee, str);
/*     */     }
/* 641 */     return null;
/*     */   }
/*     */   
/*     */   private static JsonObject colorMapSettingToJson(qee paramqee, String paramString) {
/* 645 */     JsonObject jsonObject = new JsonObject();
/* 646 */     Map<?, ?> map1 = mapField(paramqee, "jky");
/* 647 */     Map<?, ?> map2 = mapField(paramqee, "ta");
/* 648 */     Map<?, ?> map3 = (map1 != null) ? map1 : map2;
/* 649 */     if (map3 == null) {
/* 650 */       return jsonObject;
/*     */     }
/* 652 */     for (Map.Entry<?, ?> entry : map3.entrySet()) {
/* 653 */       String str = pickerId(paramString, entry.getKey());
/* 654 */       if (str == null || str.isBlank()) {
/*     */         continue;
/*     */       }
/* 657 */       jsonObject.add(str, (JsonElement)colorJson(entry.getValue()));
/*     */     } 
/* 659 */     return jsonObject;
/*     */   }
/*     */   
/*     */   private static JsonArray setSettingToJson(qee paramqee, String paramString) {
/* 663 */     JsonArray jsonArray = new JsonArray();
/* 664 */     Set<?> set1 = setField(paramqee, "bm");
/* 665 */     Set<?> set2 = setField(paramqee, "vngs");
/* 666 */     Set<?> set3 = (set1 != null) ? set1 : set2;
/* 667 */     if (set3 == null) {
/* 668 */       return jsonArray;
/*     */     }
/* 670 */     ArrayList<String> arrayList = new ArrayList();
/* 671 */     for (Object object : set3) {
/* 672 */       String str = pickerId(paramString, object);
/* 673 */       if (str != null && !str.isBlank()) {
/* 674 */         arrayList.add(str);
/*     */       }
/*     */     } 
/* 677 */     Collections.sort(arrayList);
/* 678 */     for (String str : arrayList) {
/* 679 */       jsonArray.add(str);
/*     */     }
/* 681 */     return jsonArray;
/*     */   }
/*     */   
/*     */   private static Map<?, ?> mapField(Object paramObject, String paramString) {
/*     */     try {
/* 686 */       Object object = paramObject.getClass().getField(paramString).get(paramObject);
/* 687 */       Map<?, ?> map = (Map)object; return (object instanceof Map) ? map : null;
/* 688 */     } catch (Throwable throwable) {
/* 689 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Set<?> setField(Object paramObject, String paramString) {
/*     */     try {
/* 695 */       Object object = paramObject.getClass().getField(paramString).get(paramObject);
/* 696 */       Set<?> set = (Set)object; return (object instanceof Set) ? set : null;
/* 697 */     } catch (Throwable throwable) {
/* 698 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static String pickerId(String paramString, Object paramObject) {
/* 703 */     if (paramObject == null) {
/* 704 */       return null;
/*     */     }
/* 706 */     switch (paramString) { case "efi": case "lo": 
/*     */       case "zv": 
/*     */       default:
/* 709 */         break; }  Object object = null;
/*     */     
/* 711 */     if (object != null) {
/*     */       try {
/* 713 */         Class<?> clazz = Class.forName(paramString, true, xw.class.getClassLoader());
/* 714 */         for (Method method : clazz.getMethods()) {
/* 715 */           if (method.getName().equals(object) && method.getParameterCount() == 1)
/*     */           {
/*     */             
/* 718 */             if (method.getParameterTypes()[0].isAssignableFrom(paramObject.getClass())) {
/*     */ 
/*     */               
/* 721 */               Object object1 = method.invoke(null, new Object[] { paramObject });
/* 722 */               if (object1 != null)
/* 723 */                 return object1.toString(); 
/*     */             }  } 
/*     */         } 
/* 726 */       } catch (Throwable throwable) {}
/*     */     }
/*     */     
/* 729 */     String str = paramObject.toString();
/* 730 */     int i = str.indexOf('{');
/* 731 */     int j = str.indexOf('}', i + 1);
/* 732 */     if (i >= 0 && j > i) {
/* 733 */       return str.substring(i + 1, j);
/*     */     }
/* 735 */     return str;
/*     */   }
/*     */   
/*     */   private static JsonObject colorJson(Object paramObject) {
/* 739 */     JsonObject jsonObject = new JsonObject();
/* 740 */     jsonObject.addProperty("r", Integer.valueOf(colorComponent(paramObject, "kfl", 255)));
/* 741 */     jsonObject.addProperty("g", Integer.valueOf(colorComponent(paramObject, "smq", 255)));
/* 742 */     jsonObject.addProperty("b", Integer.valueOf(colorComponent(paramObject, "gx", 255)));
/* 743 */     jsonObject.addProperty("a", Integer.valueOf(colorComponent(paramObject, "qg", 255)));
/* 744 */     return jsonObject;
/*     */   }
/*     */   
/*     */   private static int colorComponent(Object paramObject, String paramString, int paramInt) {
/* 748 */     if (paramObject == null) {
/* 749 */       return paramInt;
/*     */     }
/*     */     try {
/* 752 */       return paramObject.getClass().getField(paramString).getInt(paramObject);
/* 753 */     } catch (Throwable throwable) {
/* 754 */       return paramInt;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void applySettingValue(qee paramqee, JsonElement paramJsonElement) {
/* 759 */     if (paramqee == null || paramJsonElement == null || paramJsonElement.isJsonNull()) {
/*     */       return;
/*     */     }
/* 762 */     String str = paramqee.getClass().getName();
/*     */     try {
/* 764 */       if (paramJsonElement.isJsonPrimitive()) {
/* 765 */         JsonPrimitive jsonPrimitive = paramJsonElement.getAsJsonPrimitive();
/* 766 */         if (jsonPrimitive.isBoolean()) {
/* 767 */           boolean bool = jsonPrimitive.getAsBoolean();
/* 768 */           if ("gr".equals(str)) {
/* 769 */             setBooleanField(paramqee, "mkk", bool);
/* 770 */             setBooleanField(paramqee, "wbf", bool);
/*     */           } 
/*     */           return;
/*     */         } 
/* 774 */         if (jsonPrimitive.isNumber()) {
/* 775 */           double d = jsonPrimitive.getAsDouble();
/* 776 */           if ("dc".equals(str)) {
/* 777 */             setDoubleField(paramqee, "cyo", d);
/* 778 */             setDoubleField(paramqee, "hf", d);
/* 779 */           } else if ("hq".equals(str)) {
/* 780 */             int i = jsonPrimitive.getAsInt();
/* 781 */             setIntField(paramqee, "pt", i);
/* 782 */             setIntField(paramqee, "upv", i);
/* 783 */           } else if ("to".equals(str)) {
/* 784 */             int i = jsonPrimitive.getAsInt();
/* 785 */             setIntField(paramqee, "jkm", i);
/* 786 */             setIntField(paramqee, "dy", i);
/*     */           } 
/*     */           return;
/*     */         } 
/* 790 */         if (jsonPrimitive.isString() && "kq".equals(str)) {
/* 791 */           String str1 = jsonPrimitive.getAsString();
/* 792 */           setObjectField(paramqee, "wz", str1);
/* 793 */           setObjectField(paramqee, "ko", str1);
/*     */         } 
/*     */         return;
/*     */       } 
/* 797 */       if (paramJsonElement.isJsonObject()) {
/* 798 */         JsonObject jsonObject = paramJsonElement.getAsJsonObject();
/* 799 */         if ("yl".equals(str)) {
/* 800 */           setIntField(paramqee, "zyv", intValue(jsonObject, "x", -1));
/* 801 */           setIntField(paramqee, "jcu", intValue(jsonObject, "y", -1));
/*     */           return;
/*     */         } 
/* 804 */         if ("zf".equals(str)) {
/* 805 */           Object object = colorValue(jsonObject);
/* 806 */           if (object != null) {
/* 807 */             setObjectField(paramqee, "v", object);
/* 808 */             setObjectField(paramqee, "u", object);
/*     */           } 
/* 810 */           if (jsonObject.has("hue")) {
/* 811 */             setDoubleField(paramqee, "dc", jsonObject.get("hue").getAsDouble());
/*     */           }
/*     */           return;
/*     */         } 
/*     */       } 
/* 816 */       if (paramJsonElement.isJsonArray() && "fpb".equals(str)) {
/* 817 */         ArrayList<String> arrayList = new ArrayList();
/* 818 */         for (JsonElement jsonElement : paramJsonElement.getAsJsonArray()) {
/* 819 */           if (jsonElement != null && jsonElement.isJsonPrimitive()) {
/* 820 */             arrayList.add(jsonElement.getAsString());
/*     */           }
/*     */         } 
/* 823 */         setObjectField(paramqee, "ud", arrayList);
/*     */       } 
/* 825 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static int intValue(JsonObject paramJsonObject, String paramString, int paramInt) {
/*     */     try {
/* 831 */       JsonElement jsonElement = paramJsonObject.get(paramString);
/* 832 */       return (jsonElement == null) ? paramInt : jsonElement.getAsInt();
/* 833 */     } catch (Throwable throwable) {
/* 834 */       return paramInt;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Object colorValue(JsonObject paramJsonObject) {
/*     */     try {
/* 840 */       Class<?> clazz = Class.forName("pw", true, xw.class.getClassLoader());
/* 841 */       return clazz.getConstructor(new Class[] { int.class, int.class, int.class, int.class }).newInstance(new Object[] {
/* 842 */             Integer.valueOf(intValue(paramJsonObject, "r", 255)), 
/* 843 */             Integer.valueOf(intValue(paramJsonObject, "g", 255)), 
/* 844 */             Integer.valueOf(intValue(paramJsonObject, "b", 255)), 
/* 845 */             Integer.valueOf(intValue(paramJsonObject, "a", 255)) });
/* 846 */     } catch (Throwable throwable) {
/* 847 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void setBooleanField(Object paramObject, String paramString, boolean paramBoolean) {
/*     */     try {
/* 853 */       Field field = paramObject.getClass().getField(paramString);
/* 854 */       field.setBoolean(paramObject, paramBoolean);
/* 855 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static void setIntField(Object paramObject, String paramString, int paramInt) {
/*     */     try {
/* 861 */       Field field = paramObject.getClass().getField(paramString);
/* 862 */       field.setInt(paramObject, paramInt);
/* 863 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static void setDoubleField(Object paramObject, String paramString, double paramDouble) {
/*     */     try {
/* 869 */       Field field = paramObject.getClass().getField(paramString);
/* 870 */       field.setDouble(paramObject, paramDouble);
/* 871 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static void setObjectField(Object paramObject1, String paramString, Object paramObject2) {
/*     */     try {
/* 877 */       Field field = paramObject1.getClass().getField(paramString);
/* 878 */       field.set(paramObject1, paramObject2);
/* 879 */     } catch (Throwable throwable) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static JsonElement reflectiveSettingJson(qee paramqee) {
/* 884 */     JsonObject jsonObject = new JsonObject();
/*     */     try {
/* 886 */       for (Field field : paramqee.getClass().getFields()) {
/* 887 */         if (!Modifier.isStatic(field.getModifiers())) {
/*     */ 
/*     */           
/* 890 */           Class<?> clazz = field.getType();
/* 891 */           if (clazz == String.class)
/* 892 */           { Object object = field.get(paramqee);
/* 893 */             if (object != null) {
/* 894 */               jsonObject.addProperty(field.getName(), object.toString());
/*     */             } }
/* 896 */           else if (clazz == boolean.class || clazz == Boolean.class)
/* 897 */           { jsonObject.addProperty(field.getName(), Boolean.valueOf(field.getBoolean(paramqee))); }
/* 898 */           else if (clazz == int.class || clazz == Integer.class)
/* 899 */           { jsonObject.addProperty(field.getName(), Integer.valueOf(field.getInt(paramqee))); }
/* 900 */           else if (clazz == long.class || clazz == Long.class)
/* 901 */           { jsonObject.addProperty(field.getName(), Long.valueOf(field.getLong(paramqee))); }
/* 902 */           else if (clazz == float.class || clazz == Float.class || clazz == double.class || clazz == Double.class)
/* 903 */           { jsonObject.addProperty(field.getName(), Double.valueOf(field.getDouble(paramqee))); } 
/*     */         } 
/*     */       } 
/* 906 */     } catch (Throwable throwable) {}
/*     */     
/* 908 */     return (JsonElement)jsonObject;
/*     */   }
/*     */   
/*     */   private static String normalizeProfileName(String paramString) {
/* 912 */     String str = (paramString == null || paramString.isBlank()) ? "default" : paramString.trim();
/* 913 */     str = str.replace('\\', '_').replace('/', '_').replace(':', '_');
/* 914 */     str = str.replaceAll("[^A-Za-z0-9._ -]", "_").trim();
/* 915 */     return str.isBlank() ? "default" : str;
/*     */   }
/*     */   
/*     */   private static String profileName(Path paramPath) {
/* 919 */     if (paramPath == null || paramPath.getFileName() == null) {
/* 920 */       return "default";
/*     */     }
/* 922 */     return paramPath.getFileName().toString().replaceFirst("\\.json$", "");
/*     */   }
/*     */   
/*     */   private static boolean isModuleKeybindSetting(qee paramqee) {
/*     */     try {
/* 927 */       if (paramqee instanceof hq) { hq hq = (hq)paramqee; if (hq.uct())
/* 928 */           return true;  }
/*     */     
/* 930 */     } catch (Throwable throwable) {}
/*     */     
/*     */     try {
/* 933 */       String str = settingName(paramqee);
/* 934 */       return "Keybind".equalsIgnoreCase(str);
/* 935 */     } catch (Throwable throwable) {
/* 936 */       return false;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\xw.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */