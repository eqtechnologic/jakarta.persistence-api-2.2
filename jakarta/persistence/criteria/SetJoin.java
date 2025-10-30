package jakarta.persistence.criteria;

import jakarta.persistence.metamodel.Bindable;
import jakarta.persistence.metamodel.PluralAttribute;
import jakarta.persistence.metamodel.SetAttribute;
import java.util.Set;

public interface SetJoin<Z, E> extends PluralJoin<Z, Set<E>, E> {
  SetJoin<Z, E> on(Expression<Boolean> paramExpression);
  
  SetJoin<Z, E> on(Predicate... paramVarArgs);
  
  SetAttribute<? super Z, E> getModel();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\SetJoin.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */