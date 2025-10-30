package jakarta.persistence;

import java.util.List;

public interface Tuple {
  <X> X get(TupleElement<X> paramTupleElement);
  
  <X> X get(String paramString, Class<X> paramClass);
  
  Object get(String paramString);
  
  <X> X get(int paramInt, Class<X> paramClass);
  
  Object get(int paramInt);
  
  Object[] toArray();
  
  List<TupleElement<?>> getElements();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\Tuple.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */