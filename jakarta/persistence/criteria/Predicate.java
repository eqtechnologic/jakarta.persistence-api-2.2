/*    */ package jakarta.persistence.criteria;
/*    */ 
/*    */ import java.util.List;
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
/*    */ public interface Predicate
/*    */   extends Expression<Boolean>
/*    */ {
/*    */   BooleanOperator getOperator();
/*    */   
/*    */   boolean isNegated();
/*    */   
/*    */   List<Expression<Boolean>> getExpressions();
/*    */   
/*    */   Predicate not();
/*    */   
/*    */   public enum BooleanOperator
/*    */   {
/* 31 */     AND, OR;
/*    */   }
/*    */ }


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\criteria\Predicate.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */