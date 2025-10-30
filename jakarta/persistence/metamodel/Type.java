/*    */ package jakarta.persistence.metamodel;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface Type<X>
/*    */ {
/*    */   PersistenceType getPersistenceType();
/*    */   
/*    */   Class<X> getJavaType();
/*    */   
/*    */   public enum PersistenceType
/*    */   {
/* 31 */     ENTITY,
/*    */ 
/*    */     
/* 34 */     EMBEDDABLE,
/*    */ 
/*    */     
/* 37 */     MAPPED_SUPERCLASS,
/*    */ 
/*    */     
/* 40 */     BASIC;
/*    */   }
/*    */ }


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\metamodel\Type.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */