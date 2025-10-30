package jakarta.persistence.criteria;

import jakarta.persistence.metamodel.Attribute;

public interface Join<Z, X> extends From<Z, X> {
  Join<Z, X> on(Expression<Boolean> paramExpression);
  
  Join<Z, X> on(Predicate... paramVarArgs);
  
  Predicate getOn();
  
  Attribute<? super Z, ?> getAttribute();
  
  From<?, Z> getParent();
  
  JoinType getJoinType();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\Join.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */