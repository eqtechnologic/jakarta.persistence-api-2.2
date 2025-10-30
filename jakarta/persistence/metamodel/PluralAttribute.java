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
/*    */ 
/*    */ public interface PluralAttribute<X, C, E>
/*    */   extends Attribute<X, C>, Bindable<E>
/*    */ {
/*    */   CollectionType getCollectionType();
/*    */   
/*    */   Type<E> getElementType();
/*    */   
/*    */   public enum CollectionType
/*    */   {
/* 34 */     COLLECTION,
/*    */ 
/*    */     
/* 37 */     SET,
/*    */ 
/*    */     
/* 40 */     LIST,
/*    */ 
/*    */     
/* 43 */     MAP;
/*    */   }
/*    */ }


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\metamodel\PluralAttribute.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */