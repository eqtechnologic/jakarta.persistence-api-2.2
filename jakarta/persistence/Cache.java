package jakarta.persistence;

public interface Cache {
  boolean contains(Class paramClass, Object paramObject);
  
  void evict(Class paramClass, Object paramObject);
  
  void evict(Class paramClass);
  
  void evictAll();
  
  <T> T unwrap(Class<T> paramClass);
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\Cache.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */