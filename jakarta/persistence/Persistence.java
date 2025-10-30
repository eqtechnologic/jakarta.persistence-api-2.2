/*     */ package jakarta.persistence;
/*     */ 
/*     */ import jakarta.persistence.spi.LoadState;
/*     */ import jakarta.persistence.spi.PersistenceProvider;
/*     */ import jakarta.persistence.spi.PersistenceProviderResolver;
/*     */ import jakarta.persistence.spi.PersistenceProviderResolverHolder;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Persistence
/*     */ {
/*     */   @Deprecated
/*     */   public static final String PERSISTENCE_PROVIDER = "jakarta.persistence.spi.PeristenceProvider";
/*     */   
/*     */   public static EntityManagerFactory createEntityManagerFactory(String persistenceUnitName) {
/*  54 */     return createEntityManagerFactory(persistenceUnitName, null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static EntityManagerFactory createEntityManagerFactory(String persistenceUnitName, Map properties) {
/*  73 */     EntityManagerFactory emf = null;
/*  74 */     PersistenceProviderResolver resolver = PersistenceProviderResolverHolder.getPersistenceProviderResolver();
/*     */     
/*  76 */     List<PersistenceProvider> providers = resolver.getPersistenceProviders();
/*     */     
/*  78 */     for (PersistenceProvider provider : providers) {
/*  79 */       emf = provider.createEntityManagerFactory(persistenceUnitName, properties);
/*  80 */       if (emf != null) {
/*     */         break;
/*     */       }
/*     */     } 
/*  84 */     if (emf == null) {
/*  85 */       throw new PersistenceException("No Persistence provider for EntityManager named " + persistenceUnitName);
/*     */     }
/*  87 */     return emf;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void generateSchema(String persistenceUnitName, Map map) {
/* 110 */     PersistenceProviderResolver resolver = PersistenceProviderResolverHolder.getPersistenceProviderResolver();
/* 111 */     List<PersistenceProvider> providers = resolver.getPersistenceProviders();
/*     */     
/* 113 */     for (PersistenceProvider provider : providers) {
/* 114 */       if (provider.generateSchema(persistenceUnitName, map)) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 119 */     throw new PersistenceException("No Persistence provider to generate schema named " + persistenceUnitName);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PersistenceUtil getPersistenceUtil() {
/* 129 */     return new PersistenceUtilImpl();
/*     */   }
/*     */ 
/*     */   
/*     */   private static class PersistenceUtilImpl
/*     */     implements PersistenceUtil
/*     */   {
/*     */     private PersistenceUtilImpl() {}
/*     */     
/*     */     public boolean isLoaded(Object entity, String attributeName) {
/* 139 */       PersistenceProviderResolver resolver = PersistenceProviderResolverHolder.getPersistenceProviderResolver();
/*     */       
/* 141 */       List<PersistenceProvider> providers = resolver.getPersistenceProviders();
/*     */       
/* 143 */       for (PersistenceProvider provider : providers) {
/* 144 */         LoadState loadstate = provider.getProviderUtil().isLoadedWithoutReference(entity, attributeName);
/* 145 */         if (loadstate == LoadState.LOADED)
/* 146 */           return true; 
/* 147 */         if (loadstate == LoadState.NOT_LOADED) {
/* 148 */           return false;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 153 */       for (PersistenceProvider provider : providers) {
/* 154 */         LoadState loadstate = provider.getProviderUtil().isLoadedWithReference(entity, attributeName);
/* 155 */         if (loadstate == LoadState.LOADED)
/* 156 */           return true; 
/* 157 */         if (loadstate == LoadState.NOT_LOADED) {
/* 158 */           return false;
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 163 */       return true;
/*     */     }
/*     */     
/*     */     public boolean isLoaded(Object entity) {
/* 167 */       PersistenceProviderResolver resolver = PersistenceProviderResolverHolder.getPersistenceProviderResolver();
/*     */       
/* 169 */       List<PersistenceProvider> providers = resolver.getPersistenceProviders();
/*     */       
/* 171 */       for (PersistenceProvider provider : providers) {
/* 172 */         LoadState loadstate = provider.getProviderUtil().isLoaded(entity);
/* 173 */         if (loadstate == LoadState.LOADED)
/* 174 */           return true; 
/* 175 */         if (loadstate == LoadState.NOT_LOADED) {
/* 176 */           return false;
/*     */         }
/*     */       } 
/*     */       
/* 180 */       return true;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Deprecated
/* 198 */   protected static final Set<PersistenceProvider> providers = new HashSet<>();
/*     */ }


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\Persistence.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */