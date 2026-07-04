/*     */ package meteordevelopment.meteorclient.systems.accounts;
/*     */ 
/*     */ class GameOwnershipResponse {
/*     */   private Item[] items;
/*     */   
/*     */   private static class Item {
/*     */     private String name;
/*     */   }
/*     */   
/*     */   private boolean hasGameOwnership() {
/* 278 */     boolean hasProduct = false;
/* 279 */     boolean hasGame = false;
/* 281 */     for (Item item : this.items) {
/* 282 */       if (item.name.equals("product_minecraft")) {
/* 282 */         hasProduct = true;
/* 283 */       } else if (item.name.equals("game_minecraft")) {
/* 283 */         hasGame = true;
/*     */       } 
/*     */     } 
/* 286 */     return (hasProduct && hasGame);
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\accounts\MicrosoftLogin$GameOwnershipResponse.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */