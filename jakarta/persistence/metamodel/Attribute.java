/*    */ package jakarta.persistence.metamodel;
/*    */ 
/*    */ import java.lang.reflect.Member;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Attribute<X, Y>
/*    */ {
/*    */   String getName();
/*    */   
/*    */   PersistentAttributeType getPersistentAttributeType();
/*    */   
/*    */   ManagedType<X> getDeclaringType();
/*    */   
/*    */   Class<Y> getJavaType();
/*    */   
/*    */   Member getJavaMember();
/*    */   
/*    */   boolean isAssociation();
/*    */   
/*    */   boolean isCollection();
/*    */   
/*    */   public enum PersistentAttributeType
/*    */   {
/* 31 */     MANY_TO_ONE,
/*    */ 
/*    */     
/* 34 */     ONE_TO_ONE,
/*    */ 
/*    */     
/* 37 */     BASIC,
/*    */ 
/*    */     
/* 40 */     EMBEDDED,
/*    */ 
/*    */     
/* 43 */     MANY_TO_MANY,
/*    */ 
/*    */     
/* 46 */     ONE_TO_MANY,
/*    */ 
/*    */     
/* 49 */     ELEMENT_COLLECTION;
/*    */   }
/*    */ }


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\metamodel\Attribute.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */