package meteordevelopment.meteorclient.utils;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface PostInit {
  Class<?>[] dependencies() default {};
}


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclien\\utils\PostInit.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */