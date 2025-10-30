package jakarta.persistence.criteria;

import java.util.Collection;

public interface Expression<T> extends Selection<T> {
  Predicate isNull();
  
  Predicate isNotNull();
  
  Predicate in(Object... paramVarArgs);
  
  Predicate in(Expression<?>... paramVarArgs);
  
  Predicate in(Collection<?> paramCollection);
  
  Predicate in(Expression<Collection<?>> paramExpression);
  
  <X> Expression<X> as(Class<X> paramClass);
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\Expression.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */