package jakarta.persistence;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Repeatable(PersistenceContexts.class)
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface PersistenceContext {
  String name() default "";
  
  String unitName() default "";
  
  PersistenceContextType type() default PersistenceContextType.TRANSACTION;
  
  SynchronizationType synchronization() default SynchronizationType.SYNCHRONIZED;
  
  PersistenceProperty[] properties() default {};
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\PersistenceContext.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */