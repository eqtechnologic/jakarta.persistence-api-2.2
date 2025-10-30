package jakarta.persistence.criteria;

import jakarta.persistence.metamodel.PluralAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import java.util.Set;

public interface FetchParent<Z, X> {
  Set<Fetch<X, ?>> getFetches();
  
  <Y> Fetch<X, Y> fetch(SingularAttribute<? super X, Y> paramSingularAttribute);
  
  <Y> Fetch<X, Y> fetch(SingularAttribute<? super X, Y> paramSingularAttribute, JoinType paramJoinType);
  
  <Y> Fetch<X, Y> fetch(PluralAttribute<? super X, ?, Y> paramPluralAttribute);
  
  <Y> Fetch<X, Y> fetch(PluralAttribute<? super X, ?, Y> paramPluralAttribute, JoinType paramJoinType);
  
  <X, Y> Fetch<X, Y> fetch(String paramString);
  
  <X, Y> Fetch<X, Y> fetch(String paramString, JoinType paramJoinType);
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\FetchParent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */