/*     */ package jakarta.persistence.spi;
/*     */ 
/*     */ import java.lang.ref.ReferenceQueue;
/*     */ import java.lang.ref.SoftReference;
/*     */ import java.lang.ref.WeakReference;
/*     */ import java.security.AccessController;
/*     */ import java.security.PrivilegedAction;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.ServiceConfigurationError;
/*     */ import java.util.ServiceLoader;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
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
/*     */ public class PersistenceProviderResolverHolder
/*     */ {
/*  45 */   private static PersistenceProviderResolver singleton = new DefaultPersistenceProviderResolver();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static PersistenceProviderResolver getPersistenceProviderResolver() {
/*  53 */     return singleton;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setPersistenceProviderResolver(PersistenceProviderResolver resolver) {
/*  62 */     if (resolver == null) {
/*  63 */       singleton = new DefaultPersistenceProviderResolver();
/*     */     } else {
/*  65 */       singleton = resolver;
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
/*     */   private static class DefaultPersistenceProviderResolver
/*     */     implements PersistenceProviderResolver
/*     */   {
/*  82 */     private volatile HashMap<CacheKey, PersistenceProviderReference> providers = new HashMap<>();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  87 */     private static final ReferenceQueue referenceQueue = new ReferenceQueue();
/*     */     
/*     */     private static final String LOGGER_SUBSYSTEM = "jakarta.persistence.spi";
/*     */     
/*     */     private Logger logger;
/*     */     
/*     */     public List<PersistenceProvider> getPersistenceProviders() {
/*  94 */       processQueue();
/*     */       
/*  96 */       ClassLoader loader = getContextClassLoader();
/*  97 */       CacheKey cacheKey = new CacheKey(loader);
/*  98 */       PersistenceProviderReference providersReferent = this.providers.get(cacheKey);
/*  99 */       List<PersistenceProvider> loadedProviders = null;
/*     */       
/* 101 */       if (providersReferent != null) {
/* 102 */         loadedProviders = providersReferent.get();
/*     */       }
/*     */       
/* 105 */       if (loadedProviders == null) {
/* 106 */         loadedProviders = new ArrayList<>();
/* 107 */         Iterator<PersistenceProvider> ipp = ServiceLoader.<PersistenceProvider>load(PersistenceProvider.class, loader).iterator();
/*     */         try {
/* 109 */           while (ipp.hasNext()) {
/*     */             try {
/* 111 */               PersistenceProvider pp = ipp.next();
/* 112 */               loadedProviders.add(pp);
/* 113 */             } catch (ServiceConfigurationError sce) {
/* 114 */               log(Level.FINEST, sce.toString());
/*     */             } 
/*     */           } 
/* 117 */         } catch (ServiceConfigurationError sce) {
/* 118 */           log(Level.FINEST, sce.toString());
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 123 */         if (loadedProviders.isEmpty()) {
/* 124 */           log(Level.WARNING, "No valid providers found.");
/*     */         }
/*     */         
/* 127 */         providersReferent = new PersistenceProviderReference(loadedProviders, referenceQueue, cacheKey);
/*     */         
/* 129 */         this.providers.put(cacheKey, providersReferent);
/*     */       } 
/*     */       
/* 132 */       return loadedProviders;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private void processQueue() {
/*     */       CacheKeyReference ref;
/* 140 */       while ((ref = (CacheKeyReference)referenceQueue.poll()) != null) {
/* 141 */         this.providers.remove(ref.getCacheKey());
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private static ClassLoader getContextClassLoader() {
/* 149 */       if (System.getSecurityManager() == null) {
/* 150 */         return Thread.currentThread().getContextClassLoader();
/*     */       }
/* 152 */       return AccessController.<ClassLoader>doPrivileged(new PrivilegedAction<ClassLoader>() {
/*     */             public ClassLoader run() {
/* 154 */               return Thread.currentThread().getContextClassLoader();
/*     */             }
/*     */           });
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private void log(Level level, String message) {
/* 166 */       if (this.logger == null) {
/* 167 */         this.logger = Logger.getLogger("jakarta.persistence.spi");
/*     */       }
/* 169 */       this.logger.log(level, "jakarta.persistence.spi::" + message);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void clearCachedProviders() {
/* 176 */       this.providers.clear();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private DefaultPersistenceProviderResolver() {}
/*     */ 
/*     */ 
/*     */     
/*     */     private static interface CacheKeyReference
/*     */     {
/*     */       PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.CacheKey getCacheKey();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private class CacheKey
/*     */       implements Cloneable
/*     */     {
/*     */       private PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.LoaderReference loaderRef;
/*     */ 
/*     */       
/*     */       private int hashCodeCache;
/*     */ 
/*     */       
/*     */       CacheKey(ClassLoader loader) {
/* 202 */         if (loader == null) {
/* 203 */           this.loaderRef = null;
/*     */         } else {
/* 205 */           this.loaderRef = new PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.LoaderReference(loader, PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.referenceQueue, this);
/*     */         } 
/* 207 */         calculateHashCode();
/*     */       }
/*     */       
/*     */       ClassLoader getLoader() {
/* 211 */         return (this.loaderRef != null) ? this.loaderRef.get() : null;
/*     */       }
/*     */       
/*     */       public boolean equals(Object other) {
/* 215 */         if (this == other) {
/* 216 */           return true;
/*     */         }
/*     */         
/* 219 */         try { CacheKey otherEntry = (CacheKey)other;
/*     */           
/* 221 */           if (this.hashCodeCache != otherEntry.hashCodeCache) {
/* 222 */             return false;
/*     */           }
/*     */           
/* 225 */           if (this.loaderRef == null) {
/* 226 */             return (otherEntry.loaderRef == null);
/*     */           }
/* 228 */           ClassLoader loader = this.loaderRef.get();
/* 229 */           return (otherEntry.loaderRef != null && loader != null && loader == otherEntry.loaderRef
/*     */ 
/*     */ 
/*     */             
/* 233 */             .get()); }
/* 234 */         catch (NullPointerException nullPointerException) {  }
/* 235 */         catch (ClassCastException classCastException) {}
/*     */ 
/*     */         
/* 238 */         return false;
/*     */       }
/*     */       
/*     */       public int hashCode() {
/* 242 */         return this.hashCodeCache;
/*     */       }
/*     */       
/*     */       private void calculateHashCode() {
/* 246 */         ClassLoader loader = getLoader();
/* 247 */         if (loader != null) {
/* 248 */           this.hashCodeCache = loader.hashCode();
/*     */         }
/*     */       }
/*     */       
/*     */       public Object clone() {
/*     */         try {
/* 254 */           CacheKey clone = (CacheKey)super.clone();
/* 255 */           if (this.loaderRef != null) {
/* 256 */             clone.loaderRef = new PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.LoaderReference(this.loaderRef.get(), PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.referenceQueue, clone);
/*     */           }
/* 258 */           return clone;
/* 259 */         } catch (CloneNotSupportedException e) {
/*     */           
/* 261 */           throw new InternalError();
/*     */         } 
/*     */       }
/*     */       
/*     */       public String toString() {
/* 266 */         return "CacheKey[" + getLoader() + ")]";
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private class LoaderReference
/*     */       extends WeakReference<ClassLoader>
/*     */       implements CacheKeyReference
/*     */     {
/*     */       private PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.CacheKey cacheKey;
/*     */ 
/*     */ 
/*     */       
/*     */       LoaderReference(ClassLoader referent, ReferenceQueue<? super ClassLoader> q, PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.CacheKey key) {
/* 281 */         super(referent, q);
/* 282 */         this.cacheKey = key;
/*     */       }
/*     */       
/*     */       public PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.CacheKey getCacheKey() {
/* 286 */         return this.cacheKey;
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     private class PersistenceProviderReference
/*     */       extends SoftReference<List<PersistenceProvider>>
/*     */       implements CacheKeyReference
/*     */     {
/*     */       private PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.CacheKey cacheKey;
/*     */ 
/*     */       
/*     */       PersistenceProviderReference(List<PersistenceProvider> referent, ReferenceQueue<? super List<PersistenceProvider>> q, PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.CacheKey key) {
/* 300 */         super(referent, q);
/* 301 */         this.cacheKey = key;
/*     */       }
/*     */       
/*     */       public PersistenceProviderResolverHolder.DefaultPersistenceProviderResolver.CacheKey getCacheKey() {
/* 305 */         return this.cacheKey;
/*     */       }
/*     */     }
/*     */   }
/*     */ }


/* Location:              D:\ADA24_03\ada\target\build\ReleaseKit\BaseAddOnModules\eQubeADA-4.0.0.23-SNAPSHOT\Server\Installable\lib\jakarta\thirdPartyLib\jakarta.persistence-api-2.2.jar!\jakarta\persistence\spi\PersistenceProviderResolverHolder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */