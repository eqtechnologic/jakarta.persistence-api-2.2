package jakarta.persistence.spi;

import jakarta.persistence.EntityManagerFactory;
import java.util.Map;

public interface PersistenceProvider {
  EntityManagerFactory createEntityManagerFactory(String paramString, Map paramMap);
  
  EntityManagerFactory createContainerEntityManagerFactory(PersistenceUnitInfo paramPersistenceUnitInfo, Map paramMap);
  
  void generateSchema(PersistenceUnitInfo paramPersistenceUnitInfo, Map paramMap);
  
  boolean generateSchema(String paramString, Map paramMap);
  
  ProviderUtil getProviderUtil();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\spi\PersistenceProvider.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */