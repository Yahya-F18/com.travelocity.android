package kotlin.reflect.jvm.internal.impl.storage;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;
import kotlin.text.StringsKt;
import nv3.C56314a;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class LockBasedStorageManager implements StorageManager {

    /* renamed from: d */
    public static final String f163696d = StringsKt.m130342o1(LockBasedStorageManager.class.getCanonicalName(), TypeaheadConstants.DOT_VALUE, "");

    /* renamed from: e */
    public static final StorageManager f163697e = new C41303a("NO_LOCKS", ExceptionHandlingStrategy.f163701a, EmptySimpleLock.f163695b);

    /* renamed from: a */
    public final SimpleLock f163698a;

    /* renamed from: b */
    public final ExceptionHandlingStrategy f163699b;

    /* renamed from: c */
    public final String f163700c;

    public interface ExceptionHandlingStrategy {

        /* renamed from: a */
        public static final ExceptionHandlingStrategy f163701a = new C41302a();

        /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$ExceptionHandlingStrategy$a */
        public static class C41302a implements ExceptionHandlingStrategy {
            /* renamed from: b */
            public static /* synthetic */ void m129368b(int i14) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }

            @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.ExceptionHandlingStrategy
            @NotNull
            /* renamed from: a */
            public RuntimeException mo129367a(@NotNull Throwable th4) {
                if (th4 == null) {
                    m129368b(0);
                }
                throw ExceptionUtilsKt.m130042b(th4);
            }
        }

        @NotNull
        /* renamed from: a */
        RuntimeException mo129367a(@NotNull Throwable th4);
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$a */
    public static class C41303a extends LockBasedStorageManager {
        public C41303a(String str, ExceptionHandlingStrategy exceptionHandlingStrategy, SimpleLock simpleLock) {
            super(str, exceptionHandlingStrategy, simpleLock, null);
        }

        /* renamed from: j */
        public static /* synthetic */ void m129369j(int i14) {
            String str = i14 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i14 != 1 ? 3 : 2];
            if (i14 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i14 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i14 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String str2 = String.format(str, objArr);
            if (i14 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager
        @NotNull
        /* renamed from: p */
        public <K, V> C41316n<V> mo129366p(@NotNull String str, K k14) {
            if (str == null) {
                m129369j(0);
            }
            C41316n<V> c41316nM129391a = C41316n.m129391a();
            if (c41316nM129391a == null) {
                m129369j(1);
            }
            return c41316nM129391a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$b */
    public class C41304b<T> extends C41311i<T> {

        /* renamed from: g */
        public final /* synthetic */ Object f163702g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41304b(LockBasedStorageManager lockBasedStorageManager, Function0 function0, Object obj) {
            super(lockBasedStorageManager, function0);
            this.f163702g = obj;
        }

        /* renamed from: a */
        private static /* synthetic */ void m129370a(int i14) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C41309g
        @NotNull
        /* renamed from: h */
        public C41316n<T> mo129371h(boolean z14) {
            C41316n<T> c41316nM129392d = C41316n.m129392d(this.f163702g);
            if (c41316nM129392d == null) {
                m129370a(0);
            }
            return c41316nM129392d;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$c */
    public class C41305c<T> extends AbstractC41312j<T> {

        /* renamed from: h */
        public final /* synthetic */ Function1 f163704h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f163705i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41305c(LockBasedStorageManager lockBasedStorageManager, Function0 function0, Function1 function1, Function1 function12) {
            super(lockBasedStorageManager, function0);
            this.f163704h = function1;
            this.f163705i = function12;
        }

        /* renamed from: a */
        private static /* synthetic */ void m129372a(int i14) {
            String str = i14 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[i14 != 2 ? 2 : 3];
            if (i14 != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
                objArr[0] = "value";
            }
            if (i14 != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }
            if (i14 == 2) {
                objArr[2] = "doPostCompute";
            }
            String str2 = String.format(str, objArr);
            if (i14 == 2) {
                throw new IllegalArgumentException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C41309g
        @NotNull
        /* renamed from: h */
        public C41316n<T> mo129371h(boolean z14) {
            Function1 function1 = this.f163704h;
            if (function1 == null) {
                C41316n<T> c41316nMo129371h = super.mo129371h(z14);
                if (c41316nMo129371h == null) {
                    m129372a(0);
                }
                return c41316nMo129371h;
            }
            C41316n<T> c41316nM129392d = C41316n.m129392d(function1.invoke(Boolean.valueOf(z14)));
            if (c41316nM129392d == null) {
                m129372a(1);
            }
            return c41316nM129392d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.AbstractC41310h
        /* renamed from: i */
        public void mo129373i(@NotNull T t14) {
            if (t14 == null) {
                m129372a(2);
            }
            this.f163705i.invoke(t14);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$d */
    public static class C41306d<K, V> extends C41307e<K, V> implements CacheWithNotNullValues<K, V> {
        public /* synthetic */ C41306d(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, C41303a c41303a) {
            this(lockBasedStorageManager, concurrentMap);
        }

        /* renamed from: g */
        private static /* synthetic */ void m129374g(int i14) {
            String str = i14 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i14 != 3 ? 3 : 2];
            if (i14 == 1) {
                objArr[0] = "map";
            } else if (i14 == 2) {
                objArr[0] = "computation";
            } else if (i14 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i14 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i14 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i14 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i14 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C41307e, kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues
        @NotNull
        /* renamed from: a */
        public V mo129348a(K k14, @NotNull Function0<? extends V> function0) {
            if (function0 == null) {
                m129374g(2);
            }
            V v14 = (V) super.mo129348a(k14, function0);
            if (v14 == null) {
                m129374g(3);
            }
            return v14;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41306d(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<C41308f<K, V>, Object> concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, null);
            if (lockBasedStorageManager == null) {
                m129374g(0);
            }
            if (concurrentMap == null) {
                m129374g(1);
            }
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$e */
    public static class C41307e<K, V> extends C41313k<C41308f<K, V>, V> implements CacheWithNullableValues<K, V> {

        /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$e$a */
        public class a implements Function1<C41308f<K, V>, V> {
            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public V invoke(C41308f<K, V> c41308f) {
                return (V) c41308f.f163708b.invoke();
            }
        }

        public /* synthetic */ C41307e(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, C41303a c41303a) {
            this(lockBasedStorageManager, concurrentMap);
        }

        /* renamed from: g */
        private static /* synthetic */ void m129375g(int i14) {
            Object[] objArr = new Object[3];
            if (i14 == 1) {
                objArr[0] = "map";
            } else if (i14 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i14 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* renamed from: a */
        public V mo129348a(K k14, @NotNull Function0<? extends V> function0) {
            if (function0 == null) {
                m129375g(2);
            }
            return invoke(new C41308f(k14, function0));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41307e(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<C41308f<K, V>, Object> concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, new a());
            if (lockBasedStorageManager == null) {
                m129375g(0);
            }
            if (concurrentMap == null) {
                m129375g(1);
            }
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$f */
    public static class C41308f<K, V> {

        /* renamed from: a */
        public final K f163707a;

        /* renamed from: b */
        public final Function0<? extends V> f163708b;

        public C41308f(K k14, Function0<? extends V> function0) {
            this.f163707a = k14;
            this.f163708b = function0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f163707a.equals(((C41308f) obj).f163707a);
        }

        public int hashCode() {
            return this.f163707a.hashCode();
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$h */
    public static abstract class AbstractC41310h<T> extends C41309g<T> {

        /* renamed from: g */
        public volatile C56314a<T> f163712g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AbstractC41310h(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull Function0<? extends T> function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                m129381a(0);
            }
            if (function0 == null) {
                m129381a(1);
            }
            this.f163712g = null;
        }

        /* renamed from: a */
        private static /* synthetic */ void m129381a(int i14) {
            Object[] objArr = new Object[3];
            if (i14 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C41309g
        /* renamed from: g */
        public final void mo129380g(T t14) {
            this.f163712g = new C56314a<>(t14);
            try {
                mo129373i(t14);
            } finally {
                this.f163712g = null;
            }
        }

        /* renamed from: i */
        public abstract void mo129373i(T t14);

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C41309g, kotlin.jvm.functions.Function0
        public T invoke() {
            C56314a<T> c56314a = this.f163712g;
            return (c56314a == null || !c56314a.m175472b()) ? (T) super.invoke() : c56314a.m175471a();
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$i */
    public static class C41311i<T> extends C41309g<T> implements NotNullLazyValue<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41311i(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull Function0<? extends T> function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                m129382a(0);
            }
            if (function0 == null) {
                m129382a(1);
            }
        }

        /* renamed from: a */
        private static /* synthetic */ void m129382a(int i14) {
            String str = i14 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i14 != 2 ? 3 : 2];
            if (i14 == 1) {
                objArr[0] = "computable";
            } else if (i14 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i14 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i14 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i14 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C41309g, kotlin.jvm.functions.Function0
        @NotNull
        public T invoke() {
            T t14 = (T) super.invoke();
            if (t14 == null) {
                m129382a(2);
            }
            return t14;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$j */
    public static abstract class AbstractC41312j<T> extends AbstractC41310h<T> implements NotNullLazyValue<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AbstractC41312j(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull Function0<? extends T> function0) {
            super(lockBasedStorageManager, function0);
            if (lockBasedStorageManager == null) {
                m129383a(0);
            }
            if (function0 == null) {
                m129383a(1);
            }
        }

        /* renamed from: a */
        private static /* synthetic */ void m129383a(int i14) {
            String str = i14 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i14 != 2 ? 3 : 2];
            if (i14 == 1) {
                objArr[0] = "computable";
            } else if (i14 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i14 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i14 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i14 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.AbstractC41310h, kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C41309g, kotlin.jvm.functions.Function0
        @NotNull
        public T invoke() {
            T t14 = (T) super.invoke();
            if (t14 == null) {
                m129383a(2);
            }
            return t14;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$k */
    public static class C41313k<K, V> implements MemoizedFunctionToNullable<K, V> {

        /* renamed from: d */
        public final LockBasedStorageManager f163713d;

        /* renamed from: e */
        public final ConcurrentMap<K, Object> f163714e;

        /* renamed from: f */
        public final Function1<? super K, ? extends V> f163715f;

        public C41313k(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<K, Object> concurrentMap, @NotNull Function1<? super K, ? extends V> function1) {
            if (lockBasedStorageManager == null) {
                m129384g(0);
            }
            if (concurrentMap == null) {
                m129384g(1);
            }
            if (function1 == null) {
                m129384g(2);
            }
            this.f163713d = lockBasedStorageManager;
            this.f163714e = concurrentMap;
            this.f163715f = function1;
        }

        /* renamed from: g */
        private static /* synthetic */ void m129384g(int i14) {
            String str = (i14 == 3 || i14 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i14 == 3 || i14 == 4) ? 2 : 3];
            if (i14 == 1) {
                objArr[0] = "map";
            } else if (i14 == 2) {
                objArr[0] = "compute";
            } else if (i14 == 3 || i14 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i14 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i14 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i14 != 3 && i14 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i14 != 3 && i14 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* renamed from: h */
        public final AssertionError m129385h(K k14, Object obj) {
            return (AssertionError) LockBasedStorageManager.m129354q(new AssertionError("Inconsistent key detected. " + EnumC41315m.COMPUTING + " is expected, was: " + obj + ", most probably race condition detected on input " + k14 + " under " + this.f163713d));
        }

        @NotNull
        /* renamed from: i */
        public final AssertionError m129386i(K k14, Object obj) {
            AssertionError assertionError = (AssertionError) LockBasedStorageManager.m129354q(new AssertionError("Race condition detected on input " + k14 + ". Old value is " + obj + " under " + this.f163713d));
            if (assertionError == null) {
                m129384g(4);
            }
            return assertionError;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[Catch: all -> 0x003b, PHI: r0
  0x003e: PHI (r0v6 java.lang.Object) = (r0v5 java.lang.Object), (r0v17 java.lang.Object) binds: [B:10:0x0020, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public V invoke(K r6) {
            /*
                r5 = this;
                java.util.concurrent.ConcurrentMap<K, java.lang.Object> r0 = r5.f163714e
                java.lang.Object r0 = r0.get(r6)
                if (r0 == 0) goto L11
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m r1 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m.COMPUTING
                if (r0 == r1) goto L11
                java.lang.Object r5 = kotlin.reflect.jvm.internal.impl.utils.WrappedValues.m130073d(r0)
                return r5
            L11:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager r0 = r5.f163713d
                kotlin.reflect.jvm.internal.impl.storage.SimpleLock r0 = r0.f163698a
                r0.lock()
                java.util.concurrent.ConcurrentMap<K, java.lang.Object> r0 = r5.f163714e     // Catch: java.lang.Throwable -> L3b
                java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L3b
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m r1 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m.COMPUTING     // Catch: java.lang.Throwable -> L3b
                if (r0 != r1) goto L3e
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m r0 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m.RECURSION_WAS_DETECTED     // Catch: java.lang.Throwable -> L3b
                r2 = 1
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$n r2 = r5.m129388k(r6, r2)     // Catch: java.lang.Throwable -> L3b
                boolean r3 = r2.m129394c()     // Catch: java.lang.Throwable -> L3b
                if (r3 != 0) goto L3e
                java.lang.Object r6 = r2.m129393b()     // Catch: java.lang.Throwable -> L3b
            L33:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager r5 = r5.f163713d
                kotlin.reflect.jvm.internal.impl.storage.SimpleLock r5 = r5.f163698a
                r5.unlock()
                return r6
            L3b:
                r6 = move-exception
                goto Ld3
            L3e:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m r2 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m.RECURSION_WAS_DETECTED     // Catch: java.lang.Throwable -> L3b
                if (r0 != r2) goto L52
                r2 = 0
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$n r2 = r5.m129388k(r6, r2)     // Catch: java.lang.Throwable -> L3b
                boolean r3 = r2.m129394c()     // Catch: java.lang.Throwable -> L3b
                if (r3 != 0) goto L52
                java.lang.Object r6 = r2.m129393b()     // Catch: java.lang.Throwable -> L3b
                goto L33
            L52:
                if (r0 == 0) goto L59
                java.lang.Object r6 = kotlin.reflect.jvm.internal.impl.utils.WrappedValues.m130073d(r0)     // Catch: java.lang.Throwable -> L3b
                goto L33
            L59:
                r0 = 0
                java.util.concurrent.ConcurrentMap<K, java.lang.Object> r2 = r5.f163714e     // Catch: java.lang.Throwable -> L7e
                r2.put(r6, r1)     // Catch: java.lang.Throwable -> L7e
                kotlin.jvm.functions.Function1<? super K, ? extends V> r2 = r5.f163715f     // Catch: java.lang.Throwable -> L7e
                java.lang.Object r2 = r2.invoke(r6)     // Catch: java.lang.Throwable -> L7e
                java.util.concurrent.ConcurrentMap<K, java.lang.Object> r3 = r5.f163714e     // Catch: java.lang.Throwable -> L7e
                java.lang.Object r4 = kotlin.reflect.jvm.internal.impl.utils.WrappedValues.m130071b(r2)     // Catch: java.lang.Throwable -> L7e
                java.lang.Object r3 = r3.put(r6, r4)     // Catch: java.lang.Throwable -> L7e
                if (r3 != r1) goto L79
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager r5 = r5.f163713d
                kotlin.reflect.jvm.internal.impl.storage.SimpleLock r5 = r5.f163698a
                r5.unlock()
                return r2
            L79:
                java.lang.AssertionError r0 = r5.m129386i(r6, r3)     // Catch: java.lang.Throwable -> L7e
                throw r0     // Catch: java.lang.Throwable -> L7e
            L7e:
                r1 = move-exception
                boolean r2 = kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt.m130041a(r1)     // Catch: java.lang.Throwable -> L3b
                if (r2 == 0) goto L9d
                java.util.concurrent.ConcurrentMap<K, java.lang.Object> r0 = r5.f163714e     // Catch: java.lang.Throwable -> L97
                java.lang.Object r0 = r0.remove(r6)     // Catch: java.lang.Throwable -> L97
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m r2 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m.COMPUTING     // Catch: java.lang.Throwable -> L3b
                if (r0 == r2) goto L94
                java.lang.AssertionError r6 = r5.m129385h(r6, r0)     // Catch: java.lang.Throwable -> L3b
                throw r6     // Catch: java.lang.Throwable -> L3b
            L94:
                java.lang.RuntimeException r1 = (java.lang.RuntimeException) r1     // Catch: java.lang.Throwable -> L3b
                throw r1     // Catch: java.lang.Throwable -> L3b
            L97:
                r0 = move-exception
                java.lang.AssertionError r6 = r5.m129389m(r6, r0)     // Catch: java.lang.Throwable -> L3b
                throw r6     // Catch: java.lang.Throwable -> L3b
            L9d:
                if (r1 == r0) goto Lbd
                java.util.concurrent.ConcurrentMap<K, java.lang.Object> r0 = r5.f163714e     // Catch: java.lang.Throwable -> L3b
                java.lang.Object r2 = kotlin.reflect.jvm.internal.impl.utils.WrappedValues.m130072c(r1)     // Catch: java.lang.Throwable -> L3b
                java.lang.Object r0 = r0.put(r6, r2)     // Catch: java.lang.Throwable -> L3b
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m r2 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m.COMPUTING     // Catch: java.lang.Throwable -> L3b
                if (r0 == r2) goto Lb2
                java.lang.AssertionError r6 = r5.m129386i(r6, r0)     // Catch: java.lang.Throwable -> L3b
                throw r6     // Catch: java.lang.Throwable -> L3b
            Lb2:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager r6 = r5.f163713d     // Catch: java.lang.Throwable -> L3b
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$ExceptionHandlingStrategy r6 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.m129351k(r6)     // Catch: java.lang.Throwable -> L3b
                java.lang.RuntimeException r6 = r6.mo129367a(r1)     // Catch: java.lang.Throwable -> L3b
                throw r6     // Catch: java.lang.Throwable -> L3b
            Lbd:
                java.util.concurrent.ConcurrentMap<K, java.lang.Object> r0 = r5.f163714e     // Catch: java.lang.Throwable -> Lcd
                r0.remove(r6)     // Catch: java.lang.Throwable -> Lcd
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager r6 = r5.f163713d     // Catch: java.lang.Throwable -> L3b
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$ExceptionHandlingStrategy r6 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.m129351k(r6)     // Catch: java.lang.Throwable -> L3b
                java.lang.RuntimeException r6 = r6.mo129367a(r1)     // Catch: java.lang.Throwable -> L3b
                throw r6     // Catch: java.lang.Throwable -> L3b
            Lcd:
                r0 = move-exception
                java.lang.AssertionError r6 = r5.m129389m(r6, r0)     // Catch: java.lang.Throwable -> L3b
                throw r6     // Catch: java.lang.Throwable -> L3b
            Ld3:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager r5 = r5.f163713d
                kotlin.reflect.jvm.internal.impl.storage.SimpleLock r5 = r5.f163698a
                r5.unlock()
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C41313k.invoke(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable
        /* renamed from: j */
        public boolean mo129387j(K k14) {
            Object obj = this.f163714e.get(k14);
            return (obj == null || obj == EnumC41315m.COMPUTING) ? false : true;
        }

        @NotNull
        /* renamed from: k */
        public C41316n<V> m129388k(K k14, boolean z14) {
            C41316n<V> c41316nMo129366p = this.f163713d.mo129366p("", k14);
            if (c41316nMo129366p == null) {
                m129384g(3);
            }
            return c41316nMo129366p;
        }

        /* renamed from: m */
        public final AssertionError m129389m(K k14, Throwable th4) {
            return (AssertionError) LockBasedStorageManager.m129354q(new AssertionError("Unable to remove " + k14 + " under " + this.f163713d, th4));
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$l */
    public static class C41314l<K, V> extends C41313k<K, V> implements MemoizedFunctionToNotNull<K, V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41314l(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull ConcurrentMap<K, Object> concurrentMap, @NotNull Function1<? super K, ? extends V> function1) {
            super(lockBasedStorageManager, concurrentMap, function1);
            if (lockBasedStorageManager == null) {
                m129390g(0);
            }
            if (concurrentMap == null) {
                m129390g(1);
            }
            if (function1 == null) {
                m129390g(2);
            }
        }

        /* renamed from: g */
        private static /* synthetic */ void m129390g(int i14) {
            String str = i14 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i14 != 3 ? 3 : 2];
            if (i14 == 1) {
                objArr[0] = "map";
            } else if (i14 == 2) {
                objArr[0] = "compute";
            } else if (i14 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i14 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i14 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i14 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C41313k, kotlin.jvm.functions.Function1
        @NotNull
        public V invoke(K k14) {
            V v14 = (V) super.invoke(k14);
            if (v14 == null) {
                m129390g(3);
            }
            return v14;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m */
    public enum EnumC41315m {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$n */
    public static class C41316n<T> {

        /* renamed from: a */
        public final T f163720a;

        /* renamed from: b */
        public final boolean f163721b;

        public C41316n(T t14, boolean z14) {
            this.f163720a = t14;
            this.f163721b = z14;
        }

        @NotNull
        /* renamed from: a */
        public static <T> C41316n<T> m129391a() {
            return new C41316n<>(null, true);
        }

        @NotNull
        /* renamed from: d */
        public static <T> C41316n<T> m129392d(T t14) {
            return new C41316n<>(t14, false);
        }

        /* renamed from: b */
        public T m129393b() {
            return this.f163720a;
        }

        /* renamed from: c */
        public boolean m129394c() {
            return this.f163721b;
        }

        public String toString() {
            return m129394c() ? "FALL_THROUGH" : String.valueOf(this.f163720a);
        }
    }

    public /* synthetic */ LockBasedStorageManager(String str, ExceptionHandlingStrategy exceptionHandlingStrategy, SimpleLock simpleLock, C41303a c41303a) {
        this(str, exceptionHandlingStrategy, simpleLock);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void m129350j(int r13) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.m129350j(int):void");
    }

    @NotNull
    /* renamed from: m */
    public static <K> ConcurrentMap<K, Object> m129353m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    @NotNull
    /* renamed from: q */
    public static <T extends Throwable> T m129354q(@NotNull T t14) {
        if (t14 == null) {
            m129350j(36);
        }
        StackTraceElement[] stackTrace = t14.getStackTrace();
        int length = stackTrace.length;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                i14 = -1;
                break;
            }
            if (!stackTrace[i14].getClassName().startsWith(f163696d)) {
                break;
            }
            i14++;
        }
        List listSubList = Arrays.asList(stackTrace).subList(i14, length);
        t14.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
        return t14;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    @NotNull
    /* renamed from: a */
    public <T> NotNullLazyValue<T> mo129355a(@NotNull Function0<? extends T> function0, @NotNull T t14) {
        if (function0 == null) {
            m129350j(26);
        }
        if (t14 == null) {
            m129350j(27);
        }
        return new C41304b(this, function0, t14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    @NotNull
    /* renamed from: b */
    public <T> NotNullLazyValue<T> mo129356b(@NotNull Function0<? extends T> function0, Function1<? super Boolean, ? extends T> function1, @NotNull Function1<? super T, Unit> function12) {
        if (function0 == null) {
            m129350j(28);
        }
        if (function12 == null) {
            m129350j(29);
        }
        return new C41305c(this, function0, function1, function12);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    @NotNull
    /* renamed from: c */
    public <K, V> MemoizedFunctionToNullable<K, V> mo129357c(@NotNull Function1<? super K, ? extends V> function1) {
        if (function1 == null) {
            m129350j(19);
        }
        MemoizedFunctionToNullable<K, V> memoizedFunctionToNullableM129365o = m129365o(function1, m129353m());
        if (memoizedFunctionToNullableM129365o == null) {
            m129350j(20);
        }
        return memoizedFunctionToNullableM129365o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    @NotNull
    /* renamed from: d */
    public <K, V> CacheWithNotNullValues<K, V> mo129358d() {
        return new C41306d(this, m129353m(), null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    @NotNull
    /* renamed from: e */
    public <T> NotNullLazyValue<T> mo129359e(@NotNull Function0<? extends T> function0) {
        if (function0 == null) {
            m129350j(23);
        }
        return new C41311i(this, function0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    /* renamed from: f */
    public <T> T mo129360f(@NotNull Function0<? extends T> function0) {
        if (function0 == null) {
            m129350j(34);
        }
        this.f163698a.lock();
        try {
            return function0.invoke();
        } finally {
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    @NotNull
    /* renamed from: g */
    public <T> NullableLazyValue<T> mo129361g(@NotNull Function0<? extends T> function0) {
        if (function0 == null) {
            m129350j(30);
        }
        return new C41309g(this, function0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    @NotNull
    /* renamed from: h */
    public <K, V> CacheWithNullableValues<K, V> mo129362h() {
        return new C41307e(this, m129353m(), null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.StorageManager
    @NotNull
    /* renamed from: i */
    public <K, V> MemoizedFunctionToNotNull<K, V> mo129363i(@NotNull Function1<? super K, ? extends V> function1) {
        if (function1 == null) {
            m129350j(9);
        }
        MemoizedFunctionToNotNull<K, V> memoizedFunctionToNotNullM129364n = m129364n(function1, m129353m());
        if (memoizedFunctionToNotNullM129364n == null) {
            m129350j(10);
        }
        return memoizedFunctionToNotNullM129364n;
    }

    @NotNull
    /* renamed from: n */
    public <K, V> MemoizedFunctionToNotNull<K, V> m129364n(@NotNull Function1<? super K, ? extends V> function1, @NotNull ConcurrentMap<K, Object> concurrentMap) {
        if (function1 == null) {
            m129350j(14);
        }
        if (concurrentMap == null) {
            m129350j(15);
        }
        return new C41314l(this, concurrentMap, function1);
    }

    @NotNull
    /* renamed from: o */
    public <K, V> MemoizedFunctionToNullable<K, V> m129365o(@NotNull Function1<? super K, ? extends V> function1, @NotNull ConcurrentMap<K, Object> concurrentMap) {
        if (function1 == null) {
            m129350j(21);
        }
        if (concurrentMap == null) {
            m129350j(22);
        }
        return new C41313k(this, concurrentMap, function1);
    }

    @NotNull
    /* renamed from: p */
    public <K, V> C41316n<V> mo129366p(@NotNull String str, K k14) {
        String str2;
        if (str == null) {
            m129350j(35);
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Recursion detected ");
        sb4.append(str);
        if (k14 == null) {
            str2 = "";
        } else {
            str2 = "on input: " + k14;
        }
        sb4.append(str2);
        sb4.append(" under ");
        sb4.append(this);
        throw ((AssertionError) m129354q(new AssertionError(sb4.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f163700c + ")";
    }

    public LockBasedStorageManager(@NotNull String str, @NotNull ExceptionHandlingStrategy exceptionHandlingStrategy, @NotNull SimpleLock simpleLock) {
        if (str == null) {
            m129350j(4);
        }
        if (exceptionHandlingStrategy == null) {
            m129350j(5);
        }
        if (simpleLock == null) {
            m129350j(6);
        }
        this.f163698a = simpleLock;
        this.f163699b = exceptionHandlingStrategy;
        this.f163700c = str;
    }

    public LockBasedStorageManager(String str) {
        this(str, (Runnable) null, (Function1<InterruptedException, Unit>) null);
    }

    public LockBasedStorageManager(String str, Runnable runnable, Function1<InterruptedException, Unit> function1) {
        this(str, ExceptionHandlingStrategy.f163701a, SimpleLock.f163722a.m129396a(runnable, function1));
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$g */
    public static class C41309g<T> implements NullableLazyValue<T> {

        /* renamed from: d */
        public final LockBasedStorageManager f163709d;

        /* renamed from: e */
        public final Function0<? extends T> f163710e;

        /* renamed from: f */
        public volatile Object f163711f;

        public C41309g(@NotNull LockBasedStorageManager lockBasedStorageManager, @NotNull Function0<? extends T> function0) {
            if (lockBasedStorageManager == null) {
                m129378a(0);
            }
            if (function0 == null) {
                m129378a(1);
            }
            this.f163711f = EnumC41315m.NOT_COMPUTED;
            this.f163709d = lockBasedStorageManager;
            this.f163710e = function0;
        }

        /* renamed from: a */
        private static /* synthetic */ void m129378a(int i14) {
            String str = (i14 == 2 || i14 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i14 == 2 || i14 == 3) ? 2 : 3];
            if (i14 == 1) {
                objArr[0] = "computable";
            } else if (i14 == 2 || i14 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i14 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i14 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i14 != 2 && i14 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i14 != 2 && i14 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* renamed from: c */
        public boolean m129379c() {
            return (this.f163711f == EnumC41315m.NOT_COMPUTED || this.f163711f == EnumC41315m.COMPUTING) ? false : true;
        }

        @NotNull
        /* renamed from: h */
        public C41316n<T> mo129371h(boolean z14) {
            C41316n<T> c41316nMo129366p = this.f163709d.mo129366p("in a lazy value", null);
            if (c41316nMo129366p == null) {
                m129378a(2);
            }
            return c41316nMo129366p;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public T invoke() {
            /*
                r4 = this;
                java.lang.Object r0 = r4.f163711f
                boolean r1 = r0 instanceof kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m
                if (r1 != 0) goto Lb
                java.lang.Object r4 = kotlin.reflect.jvm.internal.impl.utils.WrappedValues.m130075f(r0)
                return r4
            Lb:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager r0 = r4.f163709d
                kotlin.reflect.jvm.internal.impl.storage.SimpleLock r0 = r0.f163698a
                r0.lock()
                java.lang.Object r0 = r4.f163711f     // Catch: java.lang.Throwable -> L24
                boolean r1 = r0 instanceof kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m     // Catch: java.lang.Throwable -> L24
                if (r1 != 0) goto L26
                java.lang.Object r0 = kotlin.reflect.jvm.internal.impl.utils.WrappedValues.m130075f(r0)     // Catch: java.lang.Throwable -> L24
            L1c:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager r4 = r4.f163709d
                kotlin.reflect.jvm.internal.impl.storage.SimpleLock r4 = r4.f163698a
                r4.unlock()
                return r0
            L24:
                r0 = move-exception
                goto L85
            L26:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m r1 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m.COMPUTING     // Catch: java.lang.Throwable -> L24
                if (r0 != r1) goto L3e
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m r2 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m.RECURSION_WAS_DETECTED     // Catch: java.lang.Throwable -> L24
                r4.f163711f = r2     // Catch: java.lang.Throwable -> L24
                r2 = 1
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$n r2 = r4.mo129371h(r2)     // Catch: java.lang.Throwable -> L24
                boolean r3 = r2.m129394c()     // Catch: java.lang.Throwable -> L24
                if (r3 != 0) goto L3e
                java.lang.Object r0 = r2.m129393b()     // Catch: java.lang.Throwable -> L24
                goto L1c
            L3e:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m r2 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m.RECURSION_WAS_DETECTED     // Catch: java.lang.Throwable -> L24
                if (r0 != r2) goto L52
                r0 = 0
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$n r0 = r4.mo129371h(r0)     // Catch: java.lang.Throwable -> L24
                boolean r2 = r0.m129394c()     // Catch: java.lang.Throwable -> L24
                if (r2 != 0) goto L52
                java.lang.Object r0 = r0.m129393b()     // Catch: java.lang.Throwable -> L24
                goto L1c
            L52:
                r4.f163711f = r1     // Catch: java.lang.Throwable -> L24
                kotlin.jvm.functions.Function0<? extends T> r0 = r4.f163710e     // Catch: java.lang.Throwable -> L60
                java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L60
                r4.mo129380g(r0)     // Catch: java.lang.Throwable -> L60
                r4.f163711f = r0     // Catch: java.lang.Throwable -> L60
                goto L1c
            L60:
                r0 = move-exception
                boolean r1 = kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt.m130041a(r0)     // Catch: java.lang.Throwable -> L24
                if (r1 != 0) goto L7e
                java.lang.Object r1 = r4.f163711f     // Catch: java.lang.Throwable -> L24
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m r2 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m.COMPUTING     // Catch: java.lang.Throwable -> L24
                if (r1 != r2) goto L73
                java.lang.Object r1 = kotlin.reflect.jvm.internal.impl.utils.WrappedValues.m130072c(r0)     // Catch: java.lang.Throwable -> L24
                r4.f163711f = r1     // Catch: java.lang.Throwable -> L24
            L73:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager r1 = r4.f163709d     // Catch: java.lang.Throwable -> L24
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$ExceptionHandlingStrategy r1 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.m129351k(r1)     // Catch: java.lang.Throwable -> L24
                java.lang.RuntimeException r0 = r1.mo129367a(r0)     // Catch: java.lang.Throwable -> L24
                throw r0     // Catch: java.lang.Throwable -> L24
            L7e:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager$m r1 = kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.EnumC41315m.NOT_COMPUTED     // Catch: java.lang.Throwable -> L24
                r4.f163711f = r1     // Catch: java.lang.Throwable -> L24
                java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0     // Catch: java.lang.Throwable -> L24
                throw r0     // Catch: java.lang.Throwable -> L24
            L85:
                kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager r4 = r4.f163709d
                kotlin.reflect.jvm.internal.impl.storage.SimpleLock r4 = r4.f163698a
                r4.unlock()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.C41309g.invoke():java.lang.Object");
        }

        /* renamed from: g */
        public void mo129380g(T t14) {
        }
    }
}
