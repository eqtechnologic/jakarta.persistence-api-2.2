package jakarta.persistence.criteria;

import jakarta.persistence.metamodel.Bindable;
import jakarta.persistence.metamodel.CollectionAttribute;
import jakarta.persistence.metamodel.PluralAttribute;
import java.util.Collection;

public interface CollectionJoin<Z, E> extends PluralJoin<Z, Collection<E>, E> {
  CollectionJoin<Z, E> on(Expression<Boolean> paramExpression);
  
  CollectionJoin<Z, E> on(Predicate... paramVarArgs);
  
  CollectionAttribute<? super Z, E> getModel();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\CollectionJoin.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */