package jakarta.persistence.criteria;

import jakarta.persistence.TupleElement;
import java.util.List;

public interface Selection<X> extends TupleElement<X> {
  Selection<X> alias(String paramString);
  
  boolean isCompoundSelection();
  
  List<Selection<?>> getCompoundSelectionItems();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\Selection.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */