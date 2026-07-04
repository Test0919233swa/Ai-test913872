/*     */ package meteordevelopment.meteorclient.systems.waypoints;
/*     */ 
/*     */ import meteordevelopment.meteorclient.utils.world.Dimension;
/*     */ import net.minecraft.class_2338;
/*     */ 
/*     */ public class Builder {
/* 182 */   private String name = "";
/*     */   
/* 182 */   private String icon = "";
/*     */   
/* 183 */   private class_2338 pos = class_2338.field_10980;
/*     */   
/* 184 */   private Dimension dimension = Dimension.Overworld;
/*     */   
/*     */   public Builder name(String name) {
/* 187 */     this.name = name;
/* 188 */     return this;
/*     */   }
/*     */   
/*     */   public Builder icon(String icon) {
/* 192 */     this.icon = icon;
/* 193 */     return this;
/*     */   }
/*     */   
/*     */   public Builder pos(class_2338 pos) {
/* 197 */     this.pos = pos;
/* 198 */     return this;
/*     */   }
/*     */   
/*     */   public Builder dimension(Dimension dimension) {
/* 202 */     this.dimension = dimension;
/* 203 */     return this;
/*     */   }
/*     */   
/*     */   public Waypoint build() {
/* 207 */     Waypoint waypoint = new Waypoint();
/* 209 */     if (!this.name.equals(waypoint.name.getDefaultValue()))
/* 209 */       waypoint.name.set(this.name); 
/* 210 */     if (!this.icon.equals(waypoint.icon.getDefaultValue()))
/* 210 */       waypoint.icon.set(this.icon); 
/* 211 */     if (!this.pos.equals(waypoint.pos.getDefaultValue()))
/* 211 */       waypoint.pos.set(this.pos); 
/* 212 */     if (!this.dimension.equals(waypoint.dimension.getDefaultValue()))
/* 212 */       waypoint.dimension.set(this.dimension); 
/* 214 */     return waypoint;
/*     */   }
/*     */ }


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclient\systems\waypoints\Waypoint$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */