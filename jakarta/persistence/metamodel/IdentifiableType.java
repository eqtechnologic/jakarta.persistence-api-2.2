package jakarta.persistence.metamodel;

import java.util.Set;

public interface IdentifiableType<X> extends ManagedType<X> {
  <Y> SingularAttribute<? super X, Y> getId(Class<Y> paramClass);
  
  <Y> SingularAttribute<X, Y> getDeclaredId(Class<Y> paramClass);
  
  <Y> SingularAttribute<? super X, Y> getVersion(Class<Y> paramClass);
  
  <Y> SingularAttribute<X, Y> getDeclaredVersion(Class<Y> paramClass);
  
  IdentifiableType<? super X> getSupertype();
  
  boolean hasSingleIdAttribute();
  
  boolean hasVersionAttribute();
  
  Set<SingularAttribute<? super X, ?>> getIdClassAttributes();
  
  Type<?> getIdType();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\metamodel\IdentifiableType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */