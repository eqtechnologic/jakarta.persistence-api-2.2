package jakarta.persistence;

import jakarta.persistence.metamodel.Attribute;
import java.util.List;

public interface Subgraph<T> {
  void addAttributeNodes(String... paramVarArgs);
  
  void addAttributeNodes(Attribute<T, ?>... paramVarArgs);
  
  <X> Subgraph<X> addSubgraph(Attribute<T, X> paramAttribute);
  
  <X> Subgraph<? extends X> addSubgraph(Attribute<T, X> paramAttribute, Class<? extends X> paramClass);
  
  <X> Subgraph<X> addSubgraph(String paramString);
  
  <X> Subgraph<X> addSubgraph(String paramString, Class<X> paramClass);
  
  <X> Subgraph<X> addKeySubgraph(Attribute<T, X> paramAttribute);
  
  <X> Subgraph<? extends X> addKeySubgraph(Attribute<T, X> paramAttribute, Class<? extends X> paramClass);
  
  <X> Subgraph<X> addKeySubgraph(String paramString);
  
  <X> Subgraph<X> addKeySubgraph(String paramString, Class<X> paramClass);
  
  List<AttributeNode<?>> getAttributeNodes();
  
  Class<T> getClassType();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\Subgraph.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */