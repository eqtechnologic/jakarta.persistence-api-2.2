package jakarta.persistence;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Repeatable(SecondaryTables.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface SecondaryTable {
  String name();
  
  String catalog() default "";
  
  String schema() default "";
  
  PrimaryKeyJoinColumn[] pkJoinColumns() default {};
  
  ForeignKey foreignKey() default @ForeignKey(ConstraintMode.PROVIDER_DEFAULT);
  
  UniqueConstraint[] uniqueConstraints() default {};
  
  Index[] indexes() default {};
}


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\SecondaryTable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */