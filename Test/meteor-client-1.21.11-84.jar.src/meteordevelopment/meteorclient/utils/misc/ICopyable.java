package meteordevelopment.meteorclient.utils.misc;

public interface ICopyable<T extends ICopyable<T>> {
  T set(T paramT);
  
  T copy();
}


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclien\\utils\misc\ICopyable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */