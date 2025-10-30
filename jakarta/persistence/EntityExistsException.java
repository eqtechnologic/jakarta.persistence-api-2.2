/*    */ package jakarta.persistence;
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
/*    */ public class EntityExistsException
/*    */   extends PersistenceException
/*    */ {
/*    */   public EntityExistsException() {}
/*    */   
/*    */   public EntityExistsException(String message) {
/* 51 */     super(message);
/*    */   }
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
/*    */   public EntityExistsException(String message, Throwable cause) {
/* 64 */     super(message, cause);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public EntityExistsException(Throwable cause) {
/* 75 */     super(cause);
/*    */   }
/*    */ }


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\EntityExistsException.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */