package jakarta.persistence;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.metamodel.Metamodel;
import java.util.Map;

public interface EntityManagerFactory {
  EntityManager createEntityManager();
  
  EntityManager createEntityManager(Map paramMap);
  
  EntityManager createEntityManager(SynchronizationType paramSynchronizationType);
  
  EntityManager createEntityManager(SynchronizationType paramSynchronizationType, Map paramMap);
  
  CriteriaBuilder getCriteriaBuilder();
  
  Metamodel getMetamodel();
  
  boolean isOpen();
  
  void close();
  
  Map<String, Object> getProperties();
  
  Cache getCache();
  
  PersistenceUnitUtil getPersistenceUnitUtil();
  
  void addNamedQuery(String paramString, Query paramQuery);
  
  <T> T unwrap(Class<T> paramClass);
  
  <T> void addNamedEntityGraph(String paramString, EntityGraph<T> paramEntityGraph);
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\EntityManagerFactory.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */