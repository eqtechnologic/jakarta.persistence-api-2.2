package jakarta.persistence.criteria;

import java.util.List;
import java.util.Set;

public interface Subquery<T> extends AbstractQuery<T>, Expression<T> {
  Subquery<T> select(Expression<T> paramExpression);
  
  Subquery<T> where(Expression<Boolean> paramExpression);
  
  Subquery<T> where(Predicate... paramVarArgs);
  
  Subquery<T> groupBy(Expression<?>... paramVarArgs);
  
  Subquery<T> groupBy(List<Expression<?>> paramList);
  
  Subquery<T> having(Expression<Boolean> paramExpression);
  
  Subquery<T> having(Predicate... paramVarArgs);
  
  Subquery<T> distinct(boolean paramBoolean);
  
  <Y> Root<Y> correlate(Root<Y> paramRoot);
  
  <X, Y> Join<X, Y> correlate(Join<X, Y> paramJoin);
  
  <X, Y> CollectionJoin<X, Y> correlate(CollectionJoin<X, Y> paramCollectionJoin);
  
  <X, Y> SetJoin<X, Y> correlate(SetJoin<X, Y> paramSetJoin);
  
  <X, Y> ListJoin<X, Y> correlate(ListJoin<X, Y> paramListJoin);
  
  <X, K, V> MapJoin<X, K, V> correlate(MapJoin<X, K, V> paramMapJoin);
  
  AbstractQuery<?> getParent();
  
  CommonAbstractCriteria getContainingQuery();
  
  Expression<T> getSelection();
  
  Set<Join<?, ?>> getCorrelatedJoins();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\Subquery.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */