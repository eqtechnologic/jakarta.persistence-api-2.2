package jakarta.persistence;

public interface PersistenceUnitUtil extends PersistenceUtil {
  boolean isLoaded(Object paramObject, String paramString);
  
  boolean isLoaded(Object paramObject);
  
  Object getIdentifier(Object paramObject);
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\PersistenceUnitUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */