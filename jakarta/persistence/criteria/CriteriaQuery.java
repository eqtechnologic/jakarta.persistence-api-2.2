package jakarta.persistence.criteria;

import java.util.List;
import java.util.Set;

public interface CriteriaQuery<T> extends AbstractQuery<T> {
  CriteriaQuery<T> select(Selection<? extends T> paramSelection);
  
  CriteriaQuery<T> multiselect(Selection<?>... paramVarArgs);
  
  CriteriaQuery<T> multiselect(List<Selection<?>> paramList);
  
  CriteriaQuery<T> where(Expression<Boolean> paramExpression);
  
  CriteriaQuery<T> where(Predicate... paramVarArgs);
  
  CriteriaQuery<T> groupBy(Expression<?>... paramVarArgs);
  
  CriteriaQuery<T> groupBy(List<Expression<?>> paramList);
  
  CriteriaQuery<T> having(Expression<Boolean> paramExpression);
  
  CriteriaQuery<T> having(Predicate... paramVarArgs);
  
  CriteriaQuery<T> orderBy(Order... paramVarArgs);
  
  CriteriaQuery<T> orderBy(List<Order> paramList);
  
  CriteriaQuery<T> distinct(boolean paramBoolean);
  
  List<Order> getOrderList();
  
  Set<ParameterExpression<?>> getParameters();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\CriteriaQuery.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */