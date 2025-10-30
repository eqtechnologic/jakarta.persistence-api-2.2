package jakarta.persistence;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Table {
  String name() default "";
  
  String catalog() default "";
  
  String schema() default "";
  
  UniqueConstraint[] uniqueConstraints() default {};
  
  Index[] indexes() default {};
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\Table.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */