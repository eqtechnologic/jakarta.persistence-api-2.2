package jakarta.persistence.metamodel;

public interface SingularAttribute<X, T> extends Attribute<X, T>, Bindable<T> {
  boolean isId();
  
  boolean isVersion();
  
  boolean isOptional();
  
  Type<T> getType();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\metamodel\SingularAttribute.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */