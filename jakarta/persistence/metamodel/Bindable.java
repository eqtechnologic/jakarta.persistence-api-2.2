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
/*    */ 
/*    */ public interface Bindable<T>
/*    */ {
/*    */   BindableType getBindableType();
/*    */   
/*    */   Class<T> getBindableJavaType();
/*    */   
/*    */   public enum BindableType
/*    */   {
/* 32 */     SINGULAR_ATTRIBUTE,
/*    */ 
/*    */     
/* 35 */     PLURAL_ATTRIBUTE,
/*    */ 
/*    */     
/* 38 */     ENTITY_TYPE;
/*    */   }
/*    */ }


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\metamodel\Bindable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */