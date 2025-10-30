package jakarta.persistence.metamodel;

import java.util.Set;

public interface Metamodel {
  <X> EntityType<X> entity(Class<X> paramClass);
  
  <X> ManagedType<X> managedType(Class<X> paramClass);
  
  <X> EmbeddableType<X> embeddable(Class<X> paramClass);
  
  Set<ManagedType<?>> getManagedTypes();
  
  Set<EntityType<?>> getEntities();
  
  Set<EmbeddableType<?>> getEmbeddables();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\metamodel\Metamodel.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */