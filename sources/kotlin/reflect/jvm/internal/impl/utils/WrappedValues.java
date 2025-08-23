package kotlin.reflect.jvm.internal.impl.utils;

import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class WrappedValues {

    /* renamed from: a */
    public static final Object f164195a = new C41349a();

    /* renamed from: b */
    public static volatile boolean f164196b = false;

    public static class WrappedProcessCanceledException extends RuntimeException {
        public WrappedProcessCanceledException(Throwable th4) {
            super("Rethrow stored exception", th4);
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.WrappedValues$a */
    public static class C41349a {
        public String toString() {
            return "NULL_VALUE";
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.WrappedValues$b */
    public static final class C41350b {

        /* renamed from: a */
        public final Throwable f164197a;

        public /* synthetic */ C41350b(Throwable th4, C41349a c41349a) {
            this(th4);
        }

        /* renamed from: a */
        public static /* synthetic */ void m130076a(int i14) {
            String str = i14 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i14 != 1 ? 3 : 2];
            if (i14 != 1) {
                objArr[0] = "throwable";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            }
            if (i14 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            } else {
                objArr[1] = "getThrowable";
            }
            if (i14 != 1) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i14 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @NotNull
        /* renamed from: b */
        public Throwable m130077b() {
            Throwable th4 = this.f164197a;
            if (th4 == null) {
                m130076a(1);
            }
            return th4;
        }

        public String toString() {
            return this.f164197a.toString();
        }

        public C41350b(@NotNull Throwable th4) {
            if (th4 == null) {
                m130076a(0);
            }
            this.f164197a = th4;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m130070a(int i14) {
        String str = (i14 == 1 || i14 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 1 || i14 == 2) ? 2 : 3];
        if (i14 == 1 || i14 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        } else if (i14 != 3) {
            objArr[0] = "value";
        } else {
            objArr[0] = "throwable";
        }
        if (i14 == 1 || i14 == 2) {
            objArr[1] = "escapeNull";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        }
        if (i14 != 1 && i14 != 2) {
            if (i14 == 3) {
                objArr[2] = "escapeThrowable";
            } else if (i14 != 4) {
                objArr[2] = "unescapeNull";
            } else {
                objArr[2] = "unescapeExceptionOrNull";
            }
        }
        String str2 = String.format(str, objArr);
        if (i14 != 1 && i14 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    /* renamed from: b */
    public static <V> Object m130071b(V v14) {
        if (v14 == null && (v14 = (V) f164195a) == null) {
            m130070a(1);
        }
        return v14;
    }

    @NotNull
    /* renamed from: c */
    public static Object m130072c(@NotNull Throwable th4) {
        if (th4 == null) {
            m130070a(3);
        }
        return new C41350b(th4, null);
    }

    /* renamed from: d */
    public static <V> V m130073d(@NotNull Object obj) {
        if (obj == null) {
            m130070a(4);
        }
        return (V) m130074e(m130075f(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static <V> V m130074e(@NotNull Object obj) {
        if (obj == 0) {
            m130070a(0);
        }
        if (obj == f164195a) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static <V> V m130075f(Object obj) {
        if (!(obj instanceof C41350b)) {
            return obj;
        }
        Throwable thM130077b = ((C41350b) obj).m130077b();
        if (f164196b && ExceptionUtilsKt.m130041a(thM130077b)) {
            throw new WrappedProcessCanceledException(thM130077b);
        }
        throw ExceptionUtilsKt.m130042b(thM130077b);
    }
}
