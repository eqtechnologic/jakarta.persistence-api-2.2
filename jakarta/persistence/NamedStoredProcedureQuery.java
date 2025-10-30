package jakarta.persistence;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Repeatable(NamedStoredProcedureQueries.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface NamedStoredProcedureQuery {
  String name();
  
  String procedureName();
  
  StoredProcedureParameter[] parameters() default {};
  
  Class[] resultClasses() default {};
  
  String[] resultSetMappings() default {};
  
  QueryHint[] hints() default {};
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\NamedStoredProcedureQuery.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */