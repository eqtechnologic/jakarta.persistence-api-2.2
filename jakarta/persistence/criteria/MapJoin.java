package jakarta.persistence.criteria;

import jakarta.persistence.metamodel.Bindable;
import jakarta.persistence.metamodel.MapAttribute;
import jakarta.persistence.metamodel.PluralAttribute;
import java.util.Map;

public interface MapJoin<Z, K, V> extends PluralJoin<Z, Map<K, V>, V> {
  MapJoin<Z, K, V> on(Expression<Boolean> paramExpression);
  
  MapJoin<Z, K, V> on(Predicate... paramVarArgs);
  
  MapAttribute<? super Z, K, V> getModel();
  
  Path<K> key();
  
  Path<V> value();
  
  Expression<Map.Entry<K, V>> entry();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\MapJoin.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */