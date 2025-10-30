package jakarta.persistence.spi;

import java.util.List;

public interface PersistenceProviderResolver {
  List<PersistenceProvider> getPersistenceProviders();
  
  void clearCachedProviders();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\spi\PersistenceProviderResolver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */