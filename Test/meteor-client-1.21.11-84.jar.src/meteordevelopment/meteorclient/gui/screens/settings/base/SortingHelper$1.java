/*     */ package meteordevelopment.meteorclient.gui.screens.settings.base;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ 
/*     */ class null implements Iterable<T> {
/*     */   @NotNull
/*     */   public Iterator<T> iterator() {
/* 107 */     return new Iterator() {
/* 108 */         private final Iterator<SortingHelper.Entry<T>> it = sortedList.iterator();
/*     */         
/*     */         public boolean hasNext() {
/* 112 */           return this.it.hasNext();
/*     */         }
/*     */         
/*     */         public T next() {
/* 117 */           return ((SortingHelper.Entry<T>)this.it.next()).value();
/*     */         }
/*     */       };
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\gui\screens\settings\base\SortingHelper$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */