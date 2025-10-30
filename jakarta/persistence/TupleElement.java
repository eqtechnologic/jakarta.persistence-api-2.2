package jakarta.persistence;

public interface TupleElement<X> {
  Class<? extends X> getJavaType();
  
  String getAlias();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\TupleElement.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */