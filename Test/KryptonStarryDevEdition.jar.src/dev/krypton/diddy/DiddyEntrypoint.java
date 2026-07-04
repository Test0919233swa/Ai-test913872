/*     */ package dev.krypton.diddy;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Method;
/*     */ import java.lang.reflect.Modifier;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.IdentityHashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ExecutorService;
/*     */ import java.util.concurrent.Executors;
/*     */ import net.fabricmc.api.ClientModInitializer;
/*     */ import net.fabricmc.api.ModInitializer;
/*     */ import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;
/*     */ import org.lwjgl.glfw.GLFW;
/*     */ 
/*     */ public final class DiddyEntrypoint implements PreLaunchEntrypoint, ModInitializer, ClientModInitializer {
/*     */   private static boolean lastRightShift;
/*     */   private static Object clientInstance;
/*     */   private static Object kryptonClient;
/*     */   private static long lastOpenFailureLog;
/*     */   private static int nkiRenderCalls;
/*     */   private static int nkiQppCalls;
/*     */   private static int forcedNkiQppCalls;
/*     */   private static int vpQppCalls;
/*     */   private static int forcedVpQppCalls;
/*     */   private static int hudEnableChecks;
/*     */   private static int autosaveTicks;
/*     */   private static boolean clickGuiPrimed;
/*     */   private static Object configAppliedToManager;
/*     */   private static boolean applyingConfig;
/*     */   private static boolean savingConfig;
/*  35 */   private static final Set<Object> initializedModules = Collections.newSetFromMap(new IdentityHashMap<>());
/*  36 */   private static final IdentityHashMap<Object, Object> keybindOwners = new IdentityHashMap<>();
/*     */ 
/*     */   
/*     */   public void onPreLaunch() {
/*  40 */     ensureKryptonClientSkeleton();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onInitialize() {
/*  45 */     ensureKryptonClientSkeleton();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onInitializeClient() {
/*  50 */     ensureKryptonClientSkeleton();
/*     */   }
/*     */   
/*     */   public static synchronized void initializeClientAtMinecraftTail(Object paramObject) {
/*  54 */     bindClient(paramObject);
/*     */   }
/*     */   
/*     */   public static void onClientTick(Object paramObject) {
/*  58 */     bindClient(paramObject);
/*     */     
/*  60 */     dispatchEvent("xr");
/*  61 */     if (isInGame(paramObject) && (++hudEnableChecks & 0x1F) == 1) {
/*  62 */       primeClickGuiState();
/*  63 */       enableHudModule();
/*  64 */       initializeEnabledModules();
/*     */     } 
/*  66 */     if (isInGame(paramObject)) {
/*  67 */       dispatchEvent("mk");
/*     */     }
/*  69 */     forwardMovementKeys(paramObject);
/*     */     
/*  71 */     boolean bool = isRightShiftDown(paramObject);
/*  72 */     if (bool && !lastRightShift && !shouldSuppressKeybinds()) {
/*  73 */       openClickGui(paramObject);
/*     */     }
/*  75 */     lastRightShift = bool;
/*  76 */     autosaveAppliedConfig();
/*     */   }
/*     */   
/*     */   private static synchronized void bindClient(Object paramObject) {
/*  80 */     if (paramObject == null) {
/*     */       return;
/*     */     }
/*     */     
/*  84 */     clientInstance = paramObject;
/*     */     try {
/*  86 */       ClassLoader classLoader = DiddyEntrypoint.class.getClassLoader();
/*  87 */       Class<?> clazz = Class.forName("fa", true, classLoader);
/*  88 */       ensureKryptonClientSkeleton();
/*     */       
/*  90 */       setStaticField(clazz, "lr", paramObject);
/*  91 */       setStaticField(clazz, "euq", kryptonClient);
/*  92 */       ensureClientField(clazz, "qn", Class.forName("xw", true, classLoader));
/*  93 */       ensureRealClientField(clazz, "bs", Class.forName("nc", true, classLoader));
/*  94 */       setInstanceField(kryptonClient, "config", clazz.getField("qn").get(kryptonClient));
/*  95 */       ensureClientField(clazz, "av", Class.forName("mdl", true, classLoader));
/*  96 */       ensureRenderMatrixStack(classLoader);
/*  97 */       initializeRenderer(classLoader);
/*  98 */       initializeFontRenderer(classLoader);
/*  99 */       normalizeCategoryNames(classLoader);
/* 100 */       applyConfigOnce(clazz);
/* 101 */     } catch (ReflectiveOperationException reflectiveOperationException) {
/* 102 */       throw new RuntimeException("Failed to bind Krypton client state", reflectiveOperationException);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void ensureRenderMatrixStack() {
/* 107 */     ensureRenderMatrixStack(DiddyEntrypoint.class.getClassLoader());
/*     */   }
/*     */   
/*     */   private static void ensureRenderMatrixStack(ClassLoader paramClassLoader) {
/*     */     try {
/* 112 */       Class<?> clazz = Class.forName("fa", true, paramClassLoader);
/* 113 */       Field field = clazz.getField("wwv");
/* 114 */       if (field.get(null) == null) {
/* 115 */         Class<?> clazz1 = Class.forName("net.minecraft.class_4587", false, paramClassLoader);
/* 116 */         field.set(null, clazz1.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
/*     */       } 
/* 118 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static synchronized void ensureKryptonClientSkeleton() {
/*     */     try {
/* 124 */       ClassLoader classLoader = DiddyEntrypoint.class.getClassLoader();
/* 125 */       Class<?> clazz = Class.forName("fa", true, classLoader);
/* 126 */       if (kryptonClient == null) {
/* 127 */         kryptonClient = allocateWithoutConstructor(clazz);
/*     */       }
/* 129 */       setStaticField(clazz, "euq", kryptonClient);
/* 130 */       ensureAllocatedClientField(clazz, "qn", Class.forName("xw", true, classLoader));
/* 131 */       setInstanceField(kryptonClient, "config", clazz.getField("qn").get(kryptonClient));
/* 132 */       ensureMinimalModuleManager(clazz, Class.forName("nc", true, classLoader));
/* 133 */       ensureAllocatedClientField(clazz, "av", Class.forName("mdl", true, classLoader));
/* 134 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static Object allocateWithoutConstructor(Class<?> paramClass) throws ReflectiveOperationException {
/* 139 */     Constructor constructor1 = Object.class.getDeclaredConstructor(new Class[0]);
/* 140 */     constructor1.setAccessible(true);
/* 141 */     Class<?> clazz = Class.forName("sun.reflect.ReflectionFactory");
/* 142 */     Object object = clazz.getMethod("getReflectionFactory", new Class[0]).invoke(null, new Object[0]);
/* 143 */     Method method = clazz.getMethod("newConstructorForSerialization", new Class[] { Class.class, Constructor.class });
/* 144 */     Constructor constructor2 = (Constructor)method.invoke(object, new Object[] { paramClass, constructor1 });
/* 145 */     constructor2.setAccessible(true);
/* 146 */     return constructor2.newInstance(new Object[0]);
/*     */   }
/*     */   
/*     */   private static void ensureAllocatedClientField(Class<?> paramClass1, String paramString, Class<?> paramClass2) throws ReflectiveOperationException {
/* 150 */     Field field = paramClass1.getField(paramString);
/* 151 */     Object object = field.get(kryptonClient);
/* 152 */     if (object == null || !paramClass2.isInstance(object)) {
/* 153 */       field.set(kryptonClient, allocateWithoutConstructor(paramClass2));
/*     */     }
/*     */   }
/*     */   
/*     */   private static void ensureMinimalModuleManager(Class<?> paramClass1, Class<?> paramClass2) throws ReflectiveOperationException {
/* 158 */     Field field = paramClass1.getField("bs");
/* 159 */     Object object1 = field.get(kryptonClient);
/* 160 */     if (object1 != null && paramClass2.isInstance(object1)) {
/*     */       return;
/*     */     }
/* 163 */     Object object2 = allocateWithoutConstructor(paramClass2);
/* 164 */     ArrayList arrayList = new ArrayList();
/* 165 */     setInstanceField(object2, "modules", arrayList);
/* 166 */     setInstanceField(object2, "bt", arrayList);
/* 167 */     field.set(kryptonClient, object2);
/*     */   }
/*     */   
/*     */   private static boolean isRightShiftDown(Object paramObject) {
/*     */     try {
/* 172 */       Method method1 = paramObject.getClass().getMethod("method_22683", new Class[0]);
/* 173 */       Object object = method1.invoke(paramObject, new Object[0]);
/* 174 */       Method method2 = object.getClass().getMethod("method_4490", new Class[0]);
/* 175 */       long l = ((Long)method2.invoke(object, new Object[0])).longValue();
/* 176 */       return (GLFW.glfwGetKey(l, 344) == 1);
/* 177 */     } catch (ReflectiveOperationException reflectiveOperationException) {
/* 178 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void openClickGui(Object paramObject) {
/*     */     try {
/* 184 */       if (paramObject == null) {
/* 185 */         paramObject = clientInstance;
/*     */       }
/* 187 */       if (paramObject == null) {
/*     */         return;
/*     */       }
/* 190 */       if (!isInGame(paramObject)) {
/*     */         return;
/*     */       }
/* 193 */       if (shouldSuppressKeybinds()) {
/*     */         return;
/*     */       }
/*     */       
/* 197 */       bindClient(paramObject);
/* 198 */       Object object1 = getCurrentScreen(paramObject);
/* 199 */       if (isClickGuiScreen(object1)) {
/*     */         return;
/*     */       }
/* 202 */       Object object2 = clickGuiScreen();
/* 203 */       setClientField("os", shouldRenderBehindClickGui(object1) ? object1 : null);
/* 204 */       setClientField("ql", null);
/* 205 */       setClientField("eag", object2);
/* 206 */       setScreen(paramObject, object2);
/* 207 */       setClientField("eag", object2);
/* 208 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {
/* 209 */       long l = System.currentTimeMillis();
/* 210 */       if (l - lastOpenFailureLog > 5000L) {
/* 211 */         lastOpenFailureLog = l;
/* 212 */         reflectiveOperationException.printStackTrace();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Object clickGuiScreen() throws ReflectiveOperationException {
/* 218 */     return createClickGuiScreen();
/*     */   }
/*     */   
/*     */   private static void primeClickGuiState() {
/* 222 */     if (clickGuiPrimed) {
/*     */       return;
/*     */     }
/*     */     try {
/* 226 */       createClickGuiScreen();
/* 227 */       clickGuiPrimed = true;
/* 228 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   public static Object createClickGuiScreen() throws ReflectiveOperationException {
/* 233 */     Class<?> clazz = Class.forName("vp", true, DiddyEntrypoint.class.getClassLoader());
/* 234 */     Field field = Class.forName("fa", true, DiddyEntrypoint.class.getClassLoader()).getField("eag");
/* 235 */     if (kryptonClient == null) {
/* 236 */       Class<?> clazz1 = Class.forName("fa", true, DiddyEntrypoint.class.getClassLoader());
/* 237 */       Constructor<?> constructor = clazz1.getDeclaredConstructor(new Class[0]);
/* 238 */       constructor.setAccessible(true);
/* 239 */       kryptonClient = constructor.newInstance(new Object[0]);
/* 240 */       clazz1.getField("euq").set(null, kryptonClient);
/*     */     } 
/* 242 */     Object object1 = field.get(kryptonClient);
/* 243 */     if (clazz.isInstance(object1)) {
/* 244 */       return object1;
/*     */     }
/* 246 */     Object object2 = constructClickGuiWithoutBeacon(clazz);
/* 247 */     field.set(kryptonClient, object2);
/* 248 */     return object2;
/*     */   }
/*     */   
/*     */   private static Object constructClickGuiWithoutBeacon(Class<?> paramClass) throws ReflectiveOperationException {
/* 252 */     ClassLoader classLoader = DiddyEntrypoint.class.getClassLoader();
/* 253 */     Object object1 = allocateScreenWithBaseConstructor(paramClass, emptyText(classLoader));
/*     */     
/* 255 */     ArrayList<Object> arrayList = new ArrayList();
/* 256 */     setInstanceField(object1, "cvs", arrayList);
/* 257 */     setInstanceField(object1, "ie", null);
/* 258 */     setInstanceField(object1, "ru", Double.valueOf(-1.0D));
/* 259 */     setInstanceField(object1, "bh", null);
/*     */     
/* 261 */     Class<?> clazz1 = Class.forName("yb", true, classLoader);
/* 262 */     normalizeCategoryNames(classLoader);
/* 263 */     Object[] arrayOfObject = (Object[])clazz1.getMethod("values", new Class[0]).invoke(null, new Object[0]);
/* 264 */     Class<?> clazz2 = Class.forName("xx", true, classLoader);
/* 265 */     Constructor<?> constructor1 = clazz2.getDeclaredConstructor(new Class[] { int.class, int.class, int.class, int.class, clazz1, paramClass });
/*     */     
/* 267 */     constructor1.setAccessible(true);
/*     */     
/* 269 */     byte b = 50;
/* 270 */     for (Object object3 : arrayOfObject) {
/* 271 */       Object object4 = constructor1.newInstance(new Object[] { Integer.valueOf(b), Integer.valueOf(50), Integer.valueOf(230), Integer.valueOf(30), object3, object1 });
/* 272 */       arrayList.add(object4);
/* 273 */       b += 250;
/*     */     } 
/*     */     
/* 276 */     Class<?> clazz3 = Class.forName("io", true, classLoader);
/* 277 */     Constructor<?> constructor2 = clazz3.getDeclaredConstructor(new Class[] { int.class, int.class, int.class, paramClass });
/* 278 */     constructor2.setAccessible(true);
/* 279 */     Object object2 = constructor2.newInstance(new Object[] { Integer.valueOf(b), Integer.valueOf(50), Integer.valueOf(230), object1 });
/* 280 */     setInstanceField(object1, "qjq", object2);
/* 281 */     return object1;
/*     */   }
/*     */   
/*     */   private static void normalizeCategoryNames(ClassLoader paramClassLoader) {
/*     */     try {
/* 286 */       Class<?> clazz = Class.forName("yb", true, paramClassLoader);
/* 287 */       Object[] arrayOfObject = (Object[])clazz.getMethod("values", new Class[0]).invoke(null, new Object[0]);
/* 288 */       for (Object object : arrayOfObject) {
/* 289 */         setStringFieldIfPresent(object, "name", "StarryDev");
/* 290 */         setStringFieldIfPresent(object, "pzn", "StarryDev");
/*     */       } 
/* 292 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static void setStringFieldIfPresent(Object paramObject, String paramString1, String paramString2) {
/* 297 */     if (paramObject == null) {
/*     */       return;
/*     */     }
/*     */     try {
/* 301 */       Field field = declaredField(paramObject.getClass(), paramString1);
/* 302 */       field.setAccessible(true);
/* 303 */       field.set(paramObject, paramString2);
/* 304 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static Object allocateScreenWithBaseConstructor(Class<?> paramClass, Object paramObject) throws ReflectiveOperationException {
/* 309 */     ClassLoader classLoader = DiddyEntrypoint.class.getClassLoader();
/* 310 */     Class<?> clazz1 = Class.forName("net.minecraft.class_2561", false, classLoader);
/* 311 */     Class<?> clazz2 = Class.forName("net.minecraft.class_437", false, classLoader);
/* 312 */     Constructor<?> constructor = clazz2.getDeclaredConstructor(new Class[] { clazz1 });
/* 313 */     constructor.setAccessible(true);
/*     */     
/* 315 */     Class<?> clazz3 = Class.forName("sun.reflect.ReflectionFactory");
/* 316 */     Object object = clazz3.getMethod("getReflectionFactory", new Class[0]).invoke(null, new Object[0]);
/* 317 */     Method method = clazz3.getMethod("newConstructorForSerialization", new Class[] { Class.class, Constructor.class });
/* 318 */     Constructor constructor1 = (Constructor)method.invoke(object, new Object[] { paramClass, constructor });
/* 319 */     constructor1.setAccessible(true);
/* 320 */     return constructor1.newInstance(new Object[] { paramObject });
/*     */   }
/*     */   
/*     */   private static Object emptyText(ClassLoader paramClassLoader) throws ReflectiveOperationException {
/* 324 */     Class<?> clazz = Class.forName("net.minecraft.class_2561", false, paramClassLoader);
/* 325 */     for (Method method : clazz.getMethods()) {
/* 326 */       if (Modifier.isStatic(method.getModifiers()) && clazz.isAssignableFrom(method.getReturnType())) {
/*     */ 
/*     */         
/* 329 */         Class[] arrayOfClass = method.getParameterTypes();
/* 330 */         if (arrayOfClass.length == 1 && arrayOfClass[0] == String.class) {
/* 331 */           method.setAccessible(true);
/* 332 */           return method.invoke(null, new Object[] { "" });
/*     */         } 
/*     */       } 
/* 335 */     }  throw new NoSuchMethodException("empty text factory");
/*     */   }
/*     */   
/*     */   private static boolean shouldRenderBehindClickGui(Object paramObject) {
/* 339 */     return (paramObject != null && !"vp".equals(paramObject.getClass().getName()) && !"nki".equals(paramObject.getClass().getName()));
/*     */   }
/*     */   
/*     */   private static boolean isClickGuiScreen(Object paramObject) {
/* 343 */     if (paramObject == null) {
/* 344 */       return false;
/*     */     }
/* 346 */     String str = paramObject.getClass().getName();
/* 347 */     return "vp".equals(str);
/*     */   }
/*     */   
/*     */   private static void setScreen(Object paramObject1, Object paramObject2) throws ReflectiveOperationException {
/* 351 */     Class<?> clazz = Class.forName("net.minecraft.class_437", false, DiddyEntrypoint.class.getClassLoader());
/* 352 */     Method method = paramObject1.getClass().getMethod("method_1507", new Class[] { clazz });
/* 353 */     method.invoke(paramObject1, new Object[] { paramObject2 });
/*     */   }
/*     */   
/*     */   private static Object getCurrentScreen(Object paramObject) {
/*     */     try {
/* 358 */       Field field = paramObject.getClass().getDeclaredField("field_1755");
/* 359 */       field.setAccessible(true);
/* 360 */       return field.get(paramObject);
/* 361 */     } catch (ReflectiveOperationException reflectiveOperationException) {
/* 362 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean isInGame(Object paramObject) {
/* 367 */     if (paramObject == null) {
/* 368 */       return false;
/*     */     }
/*     */     try {
/* 371 */       Field field1 = paramObject.getClass().getDeclaredField("field_1687");
/* 372 */       Field field2 = paramObject.getClass().getDeclaredField("field_1724");
/* 373 */       field1.setAccessible(true);
/* 374 */       field2.setAccessible(true);
/* 375 */       return (field1.get(paramObject) != null && field2.get(paramObject) != null);
/* 376 */     } catch (ReflectiveOperationException reflectiveOperationException) {
/* 377 */       return false;
/*     */     } 
/*     */   }
/*     */   private static void enableHudModule() {
/*     */     try {
/*     */       Iterable iterable;
/* 383 */       Class<?> clazz = Class.forName("usf", true, DiddyEntrypoint.class.getClassLoader());
/* 384 */       Method method = kryptonClient.getClass().getMethod("modules", new Class[0]);
/* 385 */       Object object = method.invoke(kryptonClient, new Object[0]);
/* 386 */       if (object instanceof Iterable) { iterable = (Iterable)object; }
/*     */       else
/*     */       { return; }
/* 389 */        for (Object object1 : iterable) {
/* 390 */         if (object1 == null || !clazz.isInstance(object1)) {
/*     */           continue;
/*     */         }
/* 393 */         String str = moduleName(object1);
/* 394 */         if (!"hud".equalsIgnoreCase(str)) {
/*     */           continue;
/*     */         }
/*     */         
/* 398 */         Method method1 = Class.forName("nc", true, DiddyEntrypoint.class.getClassLoader()).getMethod("setModuleEnabled", new Class[] { clazz, boolean.class });
/* 399 */         method1.invoke(null, new Object[] { object1, Boolean.valueOf(true) });
/* 400 */         initializeModule(object1);
/*     */         return;
/*     */       } 
/* 403 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */   
/*     */   private static void initializeEnabledModules() {
/*     */     try {
/*     */       Iterable iterable;
/* 409 */       Class<?> clazz = Class.forName("usf", true, DiddyEntrypoint.class.getClassLoader());
/* 410 */       Method method1 = kryptonClient.getClass().getMethod("modules", new Class[0]);
/* 411 */       Object object = method1.invoke(kryptonClient, new Object[0]);
/* 412 */       if (object instanceof Iterable) { iterable = (Iterable)object; }
/*     */       else
/*     */       { return; }
/*     */       
/* 416 */       Method method2 = Class.forName("nc", true, DiddyEntrypoint.class.getClassLoader()).getMethod("moduleEnabled", new Class[] { clazz });
/* 417 */       for (Object object1 : iterable) {
/* 418 */         if (object1 != null && clazz.isInstance(object1) && Boolean.TRUE.equals(method2.invoke(null, new Object[] { object1 }))) {
/* 419 */           initializeModule(object1);
/*     */         }
/*     */       } 
/* 422 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static void initializeModule(Object paramObject) {
/* 427 */     if (paramObject == null || !initializedModules.add(paramObject)) {
/*     */       return;
/*     */     }
/* 430 */     if (shouldSkipModuleLifecycle(paramObject)) {
/*     */       return;
/*     */     }
/*     */     try {
/* 434 */       paramObject.getClass().getMethod("mg", new Class[0]).invoke(paramObject, new Object[0]);
/* 435 */     } catch (Throwable throwable) {
/* 436 */       fallbackModuleStart(paramObject);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void fallbackModuleLifecycle(Object paramObject, boolean paramBoolean) {
/* 441 */     if (paramBoolean) {
/* 442 */       fallbackModuleStart(paramObject);
/*     */     } else {
/* 444 */       fallbackModuleStop(paramObject);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void fallbackModuleStart(Object paramObject) {
/* 449 */     if (paramObject == null) {
/*     */       return;
/*     */     }
/* 452 */     ensureModuleExecutors(paramObject);
/*     */   }
/*     */   
/*     */   private static void fallbackModuleStop(Object paramObject) {
/* 456 */     if (paramObject == null) {
/*     */       return;
/*     */     }
/* 459 */     for (Field field : allFields(paramObject.getClass())) {
/* 460 */       if (!ExecutorService.class.isAssignableFrom(field.getType())) {
/*     */         continue;
/*     */       }
/*     */       try {
/* 464 */         field.setAccessible(true);
/* 465 */         Object object = field.get(paramObject);
/* 466 */         if (object instanceof ExecutorService) { ExecutorService executorService = (ExecutorService)object; if (!executorService.isShutdown())
/* 467 */             executorService.shutdownNow();  }
/*     */       
/* 469 */       } catch (Throwable throwable) {}
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static void ensureModuleExecutors(Object paramObject) {
/* 475 */     for (Iterator<Field> iterator = allFields(paramObject.getClass()).iterator(); iterator.hasNext(); ) { Field field = iterator.next();
/* 476 */       if (!ExecutorService.class.isAssignableFrom(field.getType())) {
/*     */         continue;
/*     */       }
/*     */       try {
/* 480 */         field.setAccessible(true);
/* 481 */         Object object = field.get(paramObject);
/* 482 */         if (object instanceof ExecutorService) { ExecutorService executorService = (ExecutorService)object; if (!executorService.isShutdown())
/*     */             continue;  }
/*     */         
/* 485 */         String str = paramObject.getClass().getName();
/* 486 */         field.set(paramObject, Executors.newSingleThreadExecutor(paramRunnable -> {
/*     */                 Thread thread = new Thread(paramRunnable, "krypton-" + paramString + "-" + paramField.getName());
/*     */                 thread.setDaemon(true);
/*     */                 return thread;
/*     */               }));
/* 491 */       } catch (Throwable throwable) {} }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   private static List<Field> allFields(Class<?> paramClass) {
/* 497 */     ArrayList<? super Field> arrayList = new ArrayList();
/* 498 */     Class<?> clazz = paramClass;
/* 499 */     while (clazz != null) {
/* 500 */       Collections.addAll(arrayList, clazz.getDeclaredFields());
/* 501 */       clazz = clazz.getSuperclass();
/*     */     } 
/* 503 */     return (List)arrayList;
/*     */   }
/*     */   
/*     */   public static void forwardMovementKeys() {
/* 507 */     forwardMovementKeys(clientInstance);
/*     */   }
/*     */   
/*     */   private static void forwardMovementKeys(Object paramObject) {
/* 511 */     if (paramObject == null || !isClickGuiScreen(getCurrentScreen(paramObject))) {
/*     */       return;
/*     */     }
/*     */     try {
/* 515 */       Field field = declaredField(paramObject.getClass(), "field_1690");
/* 516 */       field.setAccessible(true);
/* 517 */       Object object1 = field.get(paramObject);
/* 518 */       Object object2 = paramObject.getClass().getMethod("method_22683", new Class[0]).invoke(paramObject, new Object[0]);
/* 519 */       long l = ((Long)object2.getClass().getMethod("method_4490", new Class[0]).invoke(object2, new Object[0])).longValue();
/* 520 */       setKeyPressed(object1, "field_1894", l, new int[] { 87, 265 });
/* 521 */       setKeyPressed(object1, "field_1913", l, new int[] { 65, 263 });
/* 522 */       setKeyPressed(object1, "field_1881", l, new int[] { 83, 264 });
/* 523 */       setKeyPressed(object1, "field_1849", l, new int[] { 68, 262 });
/* 524 */       setKeyPressed(object1, "field_1903", l, new int[] { 32 });
/* 525 */       setKeyPressed(object1, "field_1832", l, new int[] { 340 });
/* 526 */       setKeyPressed(object1, "field_1867", l, new int[] { 341 });
/* 527 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static void setKeyPressed(Object paramObject, String paramString, long paramLong, int... paramVarArgs) throws ReflectiveOperationException {
/* 532 */     Field field = declaredField(paramObject.getClass(), paramString);
/* 533 */     field.setAccessible(true);
/* 534 */     Object object = field.get(paramObject);
/* 535 */     int i = 0;
/* 536 */     for (int j : paramVarArgs) {
/* 537 */       i |= (GLFW.glfwGetKey(paramLong, j) == 1) ? 1 : 0;
/*     */     }
/* 539 */     object.getClass().getMethod("method_23481", new Class[] { boolean.class }).invoke(object, new Object[] { Boolean.valueOf(i) });
/*     */   }
/*     */   
/*     */   public static boolean shouldForceVpRender() {
/* 543 */     return false;
/*     */   }
/*     */   
/*     */   public static boolean shouldSuppressKeybinds() {
/* 547 */     Object object = getCurrentScreen(clientInstance);
/* 548 */     return (object != null && !isClickGuiScreen(object));
/*     */   }
/*     */   public static void handleKeyPress(long paramLong, int paramInt, Object paramObject) {
/*     */     int i;
/* 552 */     if (paramInt != 1 || paramObject == null || shouldSuppressKeybinds()) {
/*     */       return;
/*     */     }
/*     */     try {
/*     */       Number number;
/* 557 */       Object object = paramObject.getClass().getMethod("comp_4795", new Class[0]).invoke(paramObject, new Object[0]);
/* 558 */       if (object instanceof Number) { number = (Number)object; }
/*     */       else
/*     */       { return; }
/* 561 */        i = number.intValue();
/* 562 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {
/*     */       return;
/*     */     } 
/* 565 */     if (i == -1) {
/*     */       return;
/*     */     }
/* 568 */     if (toggleModuleKeybind(i)) {
/*     */       return;
/*     */     }
/* 571 */     if (i == 344) {
/* 572 */       openClickGui(clientInstance);
/*     */     }
/*     */   }
/*     */   
/*     */   private static boolean toggleModuleKeybind(int paramInt) {
/*     */     try {
/* 578 */       Class<?> clazz = Class.forName("fa", true, DiddyEntrypoint.class.getClassLoader());
/* 579 */       Object object1 = clazz.getField("euq").get(null);
/* 580 */       if (object1 == null) {
/* 581 */         return false;
/*     */       }
/* 583 */       Object object2 = clazz.getField("bs").get(object1);
/* 584 */       if (object2 == null) {
/* 585 */         return false;
/*     */       }
/* 587 */       Object object3 = object2.getClass().getMethod("handleKeybind", new Class[] { int.class }).invoke(object2, new Object[] { Integer.valueOf(paramInt) });
/* 588 */       return Boolean.TRUE.equals(object3);
/* 589 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {
/* 590 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean shouldSkipModuleLifecycle(Object paramObject) {
/* 595 */     String str = moduleName(paramObject);
/* 596 */     return ("Krypton+".equalsIgnoreCase(str) || (paramObject != null && "izs".equals(paramObject.getClass().getName())));
/*     */   }
/*     */   
/*     */   public static void saveConfig() {
/* 600 */     if (savingConfig || applyingConfig || configAppliedToManager == null) {
/*     */       return;
/*     */     }
/* 603 */     savingConfig = true;
/*     */     
/* 605 */     try { Object object = getConfigObject();
/* 606 */       if (object != null) {
/* 607 */         object.getClass().getMethod("saveCurrent", new Class[0]).invoke(object, new Object[0]);
/*     */       } }
/* 609 */     catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {  }
/*     */     finally
/* 611 */     { savingConfig = false; }
/*     */   
/*     */   }
/*     */   
/*     */   public static void registerKeybindSetting(Object paramObject1, Object paramObject2) {
/* 616 */     if (paramObject1 == null || paramObject2 == null) {
/*     */       return;
/*     */     }
/* 619 */     synchronized (keybindOwners) {
/* 620 */       keybindOwners.put(paramObject1, paramObject2);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void syncKeybindOwner(Object paramObject) {
/*     */     Object object;
/* 626 */     synchronized (keybindOwners) {
/* 627 */       object = keybindOwners.get(paramObject);
/*     */     } 
/* 629 */     if (object == null) {
/*     */       return;
/*     */     }
/*     */     try {
/*     */       Object object1;
/*     */       try {
/* 635 */         object1 = paramObject.getClass().getMethod("fh", new Class[0]).invoke(paramObject, new Object[0]);
/* 636 */       } catch (NoSuchMethodException noSuchMethodException) {
/* 637 */         object1 = paramObject.getClass().getMethod("wo", new Class[0]).invoke(paramObject, new Object[0]);
/*     */       } 
/* 639 */       if (object1 instanceof Number) { Number number = (Number)object1;
/* 640 */         int i = number.intValue();
/*     */         try {
/* 642 */           object.getClass().getMethod("mw", new Class[] { int.class }).invoke(object, new Object[] { Integer.valueOf(i) });
/* 643 */         } catch (ReflectiveOperationException reflectiveOperationException) {}
/*     */         
/*     */         try {
/* 646 */           Field field = declaredField(object.getClass(), "jm");
/* 647 */           field.setAccessible(true);
/* 648 */           field.setInt(object, i);
/* 649 */         } catch (ReflectiveOperationException reflectiveOperationException) {} }
/*     */ 
/*     */     
/* 652 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static void applyConfigOnce(Class<?> paramClass) {
/*     */     try {
/* 658 */       Object object1 = paramClass.getField("bs").get(kryptonClient);
/* 659 */       if (object1 != null && object1 == configAppliedToManager) {
/*     */         return;
/*     */       }
/* 662 */       if (object1 != null) { Object object = object1.getClass().getMethod("kx", new Class[0]).invoke(object1, new Object[0]); if (object instanceof List) { List list = (List)object; if (list.isEmpty())
/*     */             return;  } else { return; }  }
/*     */       else { return; }
/* 665 */        Object object2 = getConfigObject();
/* 666 */       if (object2 != null) {
/* 667 */         applyingConfig = true;
/*     */         try {
/* 669 */           object2.getClass().getMethod("applyConfig", new Class[0]).invoke(object2, new Object[0]);
/* 670 */           configAppliedToManager = object1;
/* 671 */           autosaveTicks = 0;
/*     */         } finally {
/* 673 */           applyingConfig = false;
/*     */         } 
/*     */       } 
/* 676 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {
/* 677 */       applyingConfig = false;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void autosaveAppliedConfig() {
/* 682 */     if (configAppliedToManager == null) {
/*     */       return;
/*     */     }
/* 685 */     if (++autosaveTicks >= 20) {
/* 686 */       autosaveTicks = 0;
/* 687 */       saveConfig();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static Object getConfigObject() throws ReflectiveOperationException {
/* 692 */     if (kryptonClient == null) {
/* 693 */       return null;
/*     */     }
/* 695 */     Class<?> clazz = Class.forName("fa", true, DiddyEntrypoint.class.getClassLoader());
/* 696 */     Object object = clazz.getField("qn").get(kryptonClient);
/* 697 */     if (object == null) {
/*     */       try {
/* 699 */         object = clazz.getDeclaredMethod("ru", new Class[] { long.class }).invoke(kryptonClient, new Object[] { Long.valueOf(0L) });
/* 700 */       } catch (ReflectiveOperationException reflectiveOperationException) {}
/*     */     }
/*     */     
/* 703 */     return object;
/*     */   }
/*     */ 
/*     */   
/*     */   private static String moduleName(Object paramObject) {
/*     */     try {
/* 709 */       Method method = Class.forName("nc", true, DiddyEntrypoint.class.getClassLoader()).getMethod("moduleName", new Class[] { Class.forName("usf", true, DiddyEntrypoint.class.getClassLoader()) });
/* 710 */       Object object = method.invoke(null, new Object[] { paramObject });
/* 711 */       return (object == null) ? "" : object.toString();
/* 712 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {
/* 713 */       return "";
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void dispatchEvent(String paramString) {
/*     */     try {
/* 719 */       ClassLoader classLoader = DiddyEntrypoint.class.getClassLoader();
/* 720 */       Object object = Class.forName(paramString, true, classLoader).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
/*     */       
/* 722 */       Method method = Class.forName("mdl", true, classLoader).getMethod("ae", new Class[] { Class.forName("bll", true, classLoader) });
/* 723 */       method.invoke(null, new Object[] { object });
/* 724 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static void setStaticField(Class<?> paramClass, String paramString, Object paramObject) throws ReflectiveOperationException {
/* 729 */     Field field = paramClass.getField(paramString);
/* 730 */     field.set(null, paramObject);
/*     */   }
/*     */   
/*     */   private static void setClientField(String paramString, Object paramObject) throws ReflectiveOperationException {
/* 734 */     Field field = Class.forName("fa", true, DiddyEntrypoint.class.getClassLoader()).getField(paramString);
/* 735 */     field.set(kryptonClient, paramObject);
/*     */   }
/*     */   
/*     */   private static void setInstanceField(Object paramObject1, String paramString, Object paramObject2) throws ReflectiveOperationException {
/* 739 */     Field field = declaredField(paramObject1.getClass(), paramString);
/* 740 */     field.setAccessible(true);
/* 741 */     field.set(paramObject1, paramObject2);
/*     */   }
/*     */   
/*     */   private static Field declaredField(Class<?> paramClass, String paramString) throws NoSuchFieldException {
/* 745 */     Class<?> clazz = paramClass;
/* 746 */     while (clazz != null) {
/*     */       try {
/* 748 */         return clazz.getDeclaredField(paramString);
/* 749 */       } catch (NoSuchFieldException noSuchFieldException) {
/* 750 */         clazz = clazz.getSuperclass();
/*     */       } 
/*     */     } 
/* 753 */     throw new NoSuchFieldException(paramString);
/*     */   }
/*     */   
/*     */   private static void ensureClientField(Class<?> paramClass1, String paramString, Class<?> paramClass2) throws ReflectiveOperationException {
/* 757 */     Field field = paramClass1.getField(paramString);
/* 758 */     Object object = field.get(kryptonClient);
/* 759 */     if (object == null || !paramClass2.isInstance(object) || isUnconstructedConfig(object, paramClass2)) {
/* 760 */       Constructor<?> constructor = paramClass2.getDeclaredConstructor(new Class[0]);
/* 761 */       constructor.setAccessible(true);
/* 762 */       field.set(kryptonClient, constructor.newInstance(new Object[0]));
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isUnconstructedConfig(Object paramObject, Class<?> paramClass) {
/* 767 */     if (!"xw".equals(paramClass.getName())) {
/* 768 */       return false;
/*     */     }
/*     */     try {
/* 771 */       Field field = declaredField(paramClass, "leg");
/* 772 */       field.setAccessible(true);
/* 773 */       return (field.get(paramObject) == null);
/* 774 */     } catch (ReflectiveOperationException reflectiveOperationException) {
/* 775 */       return true;
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void ensureRealClientField(Class<?> paramClass1, String paramString, Class<?> paramClass2) throws ReflectiveOperationException {
/* 780 */     Field field = paramClass1.getField(paramString);
/* 781 */     Object object = field.get(kryptonClient);
/* 782 */     if (paramClass2.isInstance(object)) {
/*     */       try {
/* 784 */         Object object1 = paramClass2.getMethod("kx", new Class[0]).invoke(object, new Object[0]);
/* 785 */         if (object1 instanceof List) { List list = (List)object1; if (!list.isEmpty())
/*     */             return;  }
/*     */       
/* 788 */       } catch (ReflectiveOperationException reflectiveOperationException) {
/*     */         return;
/*     */       } 
/*     */     }
/*     */     
/* 793 */     Constructor<?> constructor = paramClass2.getDeclaredConstructor(new Class[0]);
/* 794 */     constructor.setAccessible(true);
/* 795 */     field.set(kryptonClient, constructor.newInstance(new Object[0]));
/*     */   }
/*     */   
/*     */   private static void initializeRenderer(ClassLoader paramClassLoader) {
/*     */     try {
/* 800 */       Class<?> clazz = Class.forName("xa", true, paramClassLoader);
/* 801 */       Field field = clazz.getField("so");
/* 802 */       if (field.get(null) == null) {
/* 803 */         Method method = clazz.getMethod("smv", new Class[0]);
/* 804 */         method.invoke(null, new Object[0]);
/*     */       } 
/* 806 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static void initializeFontRenderer(ClassLoader paramClassLoader) {
/*     */     try {
/* 812 */       Class<?> clazz1 = Class.forName("nt", true, paramClassLoader);
/* 813 */       clazz1.getField("oei").get(null);
/*     */       
/* 815 */       Object object = Class.forName("cu", true, paramClassLoader).getMethod("nkq", new Class[0]).invoke(null, new Object[0]);
/* 816 */       if (object != null) {
/*     */         return;
/*     */       }
/*     */       
/* 820 */       Class<?> clazz2 = Class.forName("cb", true, paramClassLoader);
/* 821 */       Method method = clazz2.getMethod("ke", new Class[0]);
/* 822 */       method.invoke(null, new Object[0]);
/* 823 */       object = Class.forName("cu", true, paramClassLoader).getMethod("nkq", new Class[0]).invoke(null, new Object[0]);
/* 824 */       if (object == null) {
/* 825 */         disableCustomFont(paramClassLoader);
/*     */       }
/* 827 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {
/* 828 */       disableCustomFont(paramClassLoader);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void disableCustomFont(ClassLoader paramClassLoader) {
/*     */     try {
/* 834 */       Class<?> clazz = Class.forName("izs", true, paramClassLoader);
/* 835 */       Field field = clazz.getField("mct");
/* 836 */       Object object = field.get(null);
/* 837 */       if (object != null) {
/* 838 */         Method method = object.getClass().getMethod("obi", new Class[] { boolean.class });
/* 839 */         method.invoke(object, new Object[] { Boolean.valueOf(false) });
/*     */       } 
/* 841 */       Class.forName("nt", true, paramClassLoader).getField("oei").get(null);
/* 842 */     } catch (ReflectiveOperationException|LinkageError reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   public static Object getClientInstance() {
/* 847 */     return clientInstance;
/*     */   }
/*     */   
/*     */   public static void onNkiRenderHead(Object paramObject) {
/* 851 */     normalizeNkiScreen(paramObject);
/*     */   }
/*     */   
/*     */   public static void onNkiQppHead(Object paramObject) {
/* 855 */     normalizeNkiScreen(paramObject);
/*     */   }
/*     */   
/*     */   public static void onForcedNkiQpp(Object paramObject) {
/* 859 */     normalizeNkiScreen(paramObject);
/*     */   }
/*     */   
/*     */   public static void onForcedNkiQppFailure(Throwable paramThrowable) {
/* 863 */     long l = System.currentTimeMillis();
/* 864 */     if (l - lastOpenFailureLog > 5000L) {
/* 865 */       lastOpenFailureLog = l;
/* 866 */       paramThrowable.printStackTrace();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void onVpQppHead(Object paramObject) {
/* 871 */     vpQppCalls++;
/* 872 */     forwardMovementKeys();
/*     */   }
/*     */   
/*     */   public static void onForcedVpQpp(Object paramObject) {
/* 876 */     forcedVpQppCalls++;
/*     */   }
/*     */   
/*     */   public static void onForcedVpQppFailure(Throwable paramThrowable) {
/* 880 */     long l = System.currentTimeMillis();
/* 881 */     if (l - lastOpenFailureLog > 5000L) {
/* 882 */       lastOpenFailureLog = l;
/* 883 */       paramThrowable.printStackTrace();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void normalizeNkiScreen(Object paramObject) {
/* 888 */     if (paramObject == null || !"nki".equals(paramObject.getClass().getName())) {
/*     */       return;
/*     */     }
/*     */     try {
/* 892 */       Field field1 = paramObject.getClass().getField("ht");
/* 893 */       Field field2 = paramObject.getClass().getField("ikh");
/* 894 */       Field field3 = paramObject.getClass().getField("oy");
/* 895 */       if (field3.getInt(paramObject) == 0) {
/* 896 */         field3.setInt(paramObject, 255);
/*     */       }
/* 898 */     } catch (ReflectiveOperationException reflectiveOperationException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private static String describeNki(Object paramObject) {
/* 903 */     if (paramObject == null) {
/* 904 */       return "null";
/*     */     }
/*     */     try {
/* 907 */       return "ht=" + String.valueOf(paramObject.getClass().getField("ht").get(paramObject)) + " ikh=" + 
/* 908 */         String.valueOf(paramObject.getClass().getField("ikh").get(paramObject)) + " pdl=" + 
/* 909 */         String.valueOf(paramObject.getClass().getField("pdl").get(paramObject)) + " xnj=" + 
/* 910 */         String.valueOf(paramObject.getClass().getField("xnj").get(paramObject)) + " wpn=" + 
/* 911 */         String.valueOf(paramObject.getClass().getField("wpn").get(paramObject)) + " oy=" + 
/* 912 */         String.valueOf(paramObject.getClass().getField("oy").get(paramObject));
/* 913 */     } catch (ReflectiveOperationException reflectiveOperationException) {
/* 914 */       return paramObject.getClass().getName();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\est, deep scan on alt computer and testing\KryptonStarryDevEdition.jar!\dev\krypton\diddy\DiddyEntrypoint.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */