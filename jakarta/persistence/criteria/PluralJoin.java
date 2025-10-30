package jakarta.persistence.criteria;

import jakarta.persistence.metamodel.Bindable;
import jakarta.persistence.metamodel.PluralAttribute;

public interface PluralJoin<Z, C, E> extends Join<Z, E> {
  PluralAttribute<? super Z, C, E> getModel();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\PluralJoin.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */