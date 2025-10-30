package jakarta.persistence.criteria;

import jakarta.persistence.metamodel.Bindable;
import jakarta.persistence.metamodel.ListAttribute;
import jakarta.persistence.metamodel.PluralAttribute;
import java.util.List;

public interface ListJoin<Z, E> extends PluralJoin<Z, List<E>, E> {
  ListJoin<Z, E> on(Expression<Boolean> paramExpression);
  
  ListJoin<Z, E> on(Predicate... paramVarArgs);
  
  ListAttribute<? super Z, E> getModel();
  
  Expression<Integer> index();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\ListJoin.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */