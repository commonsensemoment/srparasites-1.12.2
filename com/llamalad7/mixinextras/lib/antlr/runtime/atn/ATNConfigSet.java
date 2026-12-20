package com.llamalad7.mixinextras.lib.antlr.runtime.atn;

import com.llamalad7.mixinextras.lib.antlr.runtime.misc.AbstractEqualityComparator;
import com.llamalad7.mixinextras.lib.antlr.runtime.misc.Array2DHashSet;
import com.llamalad7.mixinextras.lib.antlr.runtime.misc.DoubleKeyMap;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class ATNConfigSet implements Set<ATNConfig> {
   protected boolean readonly;
   public AbstractConfigHashSet configLookup;
   public final ArrayList<ATNConfig> configs;
   public int uniqueAlt;
   protected BitSet conflictingAlts;
   public boolean hasSemanticContext;
   public boolean dipsIntoOuterContext;
   public final boolean fullCtx;
   private int cachedHashCode;

   public ATNConfigSet(boolean fullCtx) {
      this.readonly = false;
      this.configs = new ArrayList(7);
      this.cachedHashCode = -1;
      this.configLookup = new ConfigHashSet();
      this.fullCtx = fullCtx;
   }

   public ATNConfigSet() {
      this(true);
   }

   public boolean add(ATNConfig config) {
      return this.add(config, (DoubleKeyMap)null);
   }

   public boolean add(ATNConfig config, DoubleKeyMap<PredictionContext, PredictionContext, PredictionContext> mergeCache) {
      if (this.readonly) {
         throw new IllegalStateException("This set is readonly");
      } else {
         if (config.semanticContext != SemanticContext.Empty.Instance) {
            this.hasSemanticContext = true;
         }

         if (config.getOuterContextDepth() > 0) {
            this.dipsIntoOuterContext = true;
         }

         ATNConfig existing = (ATNConfig)this.configLookup.getOrAdd(config);
         if (existing == config) {
            this.cachedHashCode = -1;
            this.configs.add(config);
            return true;
         } else {
            boolean rootIsWildcard = !this.fullCtx;
            PredictionContext merged = PredictionContext.merge(existing.context, config.context, rootIsWildcard, mergeCache);
            existing.reachesIntoOuterContext = Math.max(existing.reachesIntoOuterContext, config.reachesIntoOuterContext);
            if (config.isPrecedenceFilterSuppressed()) {
               existing.setPrecedenceFilterSuppressed(true);
            }

            existing.context = merged;
            return true;
         }
      }
   }

   public List<ATNConfig> elements() {
      return this.configs;
   }

   public BitSet getAlts() {
      BitSet alts = new BitSet();

      for(ATNConfig config : this.configs) {
         alts.set(config.alt);
      }

      return alts;
   }

   public void optimizeConfigs(ATNSimulator interpreter) {
      if (this.readonly) {
         throw new IllegalStateException("This set is readonly");
      } else if (!this.configLookup.isEmpty()) {
         for(ATNConfig config : this.configs) {
            config.context = interpreter.getCachedContext(config.context);
         }

      }
   }

   public boolean addAll(Collection<? extends ATNConfig> coll) {
      for(ATNConfig c : coll) {
         this.add(c);
      }

      return false;
   }

   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ATNConfigSet)) {
         return false;
      } else {
         ATNConfigSet other = (ATNConfigSet)o;
         boolean same = this.configs != null && this.configs.equals(other.configs) && this.fullCtx == other.fullCtx && this.uniqueAlt == other.uniqueAlt && this.conflictingAlts == other.conflictingAlts && this.hasSemanticContext == other.hasSemanticContext && this.dipsIntoOuterContext == other.dipsIntoOuterContext;
         return same;
      }
   }

   public int hashCode() {
      if (this.isReadonly()) {
         if (this.cachedHashCode == -1) {
            this.cachedHashCode = this.configs.hashCode();
         }

         return this.cachedHashCode;
      } else {
         return this.configs.hashCode();
      }
   }

   public int size() {
      return this.configs.size();
   }

   public boolean isEmpty() {
      return this.configs.isEmpty();
   }

   public boolean contains(Object o) {
      if (this.configLookup == null) {
         throw new UnsupportedOperationException("This method is not implemented for readonly sets.");
      } else {
         return this.configLookup.contains(o);
      }
   }

   public Iterator<ATNConfig> iterator() {
      return this.configs.iterator();
   }

   public void clear() {
      if (this.readonly) {
         throw new IllegalStateException("This set is readonly");
      } else {
         this.configs.clear();
         this.cachedHashCode = -1;
         this.configLookup.clear();
      }
   }

   public boolean isReadonly() {
      return this.readonly;
   }

   public void setReadonly(boolean readonly) {
      this.readonly = readonly;
      this.configLookup = null;
   }

   public String toString() {
      StringBuilder buf = new StringBuilder();
      buf.append(this.elements().toString());
      if (this.hasSemanticContext) {
         buf.append(",hasSemanticContext=").append(this.hasSemanticContext);
      }

      if (this.uniqueAlt != 0) {
         buf.append(",uniqueAlt=").append(this.uniqueAlt);
      }

      if (this.conflictingAlts != null) {
         buf.append(",conflictingAlts=").append(this.conflictingAlts);
      }

      if (this.dipsIntoOuterContext) {
         buf.append(",dipsIntoOuterContext");
      }

      return buf.toString();
   }

   public ATNConfig[] toArray() {
      return (ATNConfig[])this.configLookup.toArray();
   }

   public <T> T[] toArray(T[] a) {
      return (T[])this.configLookup.toArray(a);
   }

   public boolean remove(Object o) {
      throw new UnsupportedOperationException();
   }

   public boolean containsAll(Collection<?> c) {
      throw new UnsupportedOperationException();
   }

   public boolean retainAll(Collection<?> c) {
      throw new UnsupportedOperationException();
   }

   public boolean removeAll(Collection<?> c) {
      throw new UnsupportedOperationException();
   }

   public static class ConfigHashSet extends AbstractConfigHashSet {
      public ConfigHashSet() {
         super(ATNConfigSet.ConfigEqualityComparator.INSTANCE);
      }
   }

   public static final class ConfigEqualityComparator extends AbstractEqualityComparator<ATNConfig> {
      public static final ConfigEqualityComparator INSTANCE = new ConfigEqualityComparator();

      private ConfigEqualityComparator() {
      }

      public int hashCode(ATNConfig o) {
         int hashCode = 7;
         hashCode = 31 * hashCode + o.state.stateNumber;
         hashCode = 31 * hashCode + o.alt;
         hashCode = 31 * hashCode + o.semanticContext.hashCode();
         return hashCode;
      }

      public boolean equals(ATNConfig a, ATNConfig b) {
         if (a == b) {
            return true;
         } else if (a != null && b != null) {
            return a.state.stateNumber == b.state.stateNumber && a.alt == b.alt && a.semanticContext.equals(b.semanticContext);
         } else {
            return false;
         }
      }
   }

   public abstract static class AbstractConfigHashSet extends Array2DHashSet<ATNConfig> {
      public AbstractConfigHashSet(AbstractEqualityComparator<? super ATNConfig> comparator) {
         this(comparator, 16, 2);
      }

      public AbstractConfigHashSet(AbstractEqualityComparator<? super ATNConfig> comparator, int initialCapacity, int initialBucketCapacity) {
         super(comparator, initialCapacity, initialBucketCapacity);
      }

      protected final ATNConfig asElementType(Object o) {
         return !(o instanceof ATNConfig) ? null : (ATNConfig)o;
      }

      protected final ATNConfig[][] createBuckets(int capacity) {
         return new ATNConfig[capacity][];
      }

      protected final ATNConfig[] createBucket(int capacity) {
         return new ATNConfig[capacity];
      }
   }
}
