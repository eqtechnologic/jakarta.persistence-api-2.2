package jakarta.persistence.criteria;

import jakarta.persistence.metamodel.Bindable;
import jakarta.persistence.metamodel.EntityType;

public interface Root<X> extends From<X, X> {
  EntityType<X> getModel();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\Root.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */