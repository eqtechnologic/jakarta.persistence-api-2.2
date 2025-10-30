package jakarta.persistence;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({})
@Retention(RetentionPolicy.RUNTIME)
public @interface StoredProcedureParameter {
  String name() default "";
  
  ParameterMode mode() default ParameterMode.IN;
  
  Class type();
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\StoredProcedureParameter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */