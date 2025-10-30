package jakarta.persistence.spi;

public interface ProviderUtil {
  LoadState isLoadedWithoutReference(Object paramObject, String paramString);
  
  LoadState isLoadedWithReference(Object paramObject, String paramString);
  
  LoadState isLoaded(Object paramObject);
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\spi\ProviderUtil.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */