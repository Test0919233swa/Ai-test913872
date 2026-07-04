package meteordevelopment.meteorclient.utils.other;

public interface Container {
  Iterable<Snapper.Element> getElements();
  
  boolean shouldNotSnapTo(Snapper.Element paramElement);
  
  int getSnappingRange();
}


/* Location:              C:\Users\neonr\Downloads\meteor-client-1.21.11-84.jar!\meteordevelopment\meteorclien\\utils\other\Snapper$Container.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */