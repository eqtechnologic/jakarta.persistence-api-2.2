package jakarta.persistence.metamodel;

import java.util.Map;

public interface MapAttribute<X, K, V> extends PluralAttribute<X, Map<K, V>, V> {
  Class<K> getKeyJavaType();
  
  Type<K> getKeyType();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\metamodel\MapAttribute.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */