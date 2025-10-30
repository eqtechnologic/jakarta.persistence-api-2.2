package jakarta.persistence;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface DiscriminatorColumn {
  String name() default "DTYPE";
  
  DiscriminatorType discriminatorType() default DiscriminatorType.STRING;
  
  String columnDefinition() default "";
  
  int length() default 31;
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\DiscriminatorColumn.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */