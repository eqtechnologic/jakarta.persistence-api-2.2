package jakarta.persistence.criteria;

import jakarta.persistence.metamodel.Bindable;
import jakarta.persistence.metamodel.MapAttribute;
import jakarta.persistence.metamodel.PluralAttribute;
import jakarta.persistence.metamodel.SingularAttribute;

public interface Path<X> extends Expression<X> {
  Bindable<X> getModel();
  
  Path<?> getParentPath();
  
  <Y> Path<Y> get(SingularAttribute<? super X, Y> paramSingularAttribute);
  
  <E, C extends java.util.Collection<E>> Expression<C> get(PluralAttribute<X, C, E> paramPluralAttribute);
  
  <K, V, M extends java.util.Map<K, V>> Expression<M> get(MapAttribute<X, K, V> paramMapAttribute);
  
  Expression<Class<? extends X>> type();
  
  <Y> Path<Y> get(String paramString);
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\Path.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */