package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class ReflectProperties {

    public static class LazySoftVal<T> extends Val<T> implements Function0<T> {

        /* renamed from: e */
        public final Function0<T> f160588e;

        /* renamed from: f */
        public volatile SoftReference<Object> f160589f;

        public LazySoftVal(T t14, @NotNull Function0<T> function0) {
            if (function0 == null) {
                m124356i(0);
            }
            this.f160589f = null;
            this.f160588e = function0;
            if (t14 != null) {
                this.f160589f = new SoftReference<>(m124357a(t14));
            }
        }

        /* renamed from: i */
        public static /* synthetic */ void m124356i(int i14) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.ReflectProperties.Val, kotlin.jvm.functions.Function0
        public T invoke() {
            Object obj;
            SoftReference<Object> softReference = this.f160589f;
            if (softReference != null && (obj = softReference.get()) != null) {
                return m124359h(obj);
            }
            T tInvoke = this.f160588e.invoke();
            this.f160589f = new SoftReference<>(m124357a(tInvoke));
            return tInvoke;
        }
    }

    public static abstract class Val<T> {

        /* renamed from: d */
        public static final Object f160590d = new C41133a();

        /* renamed from: kotlin.reflect.jvm.internal.ReflectProperties$Val$a */
        public static class C41133a {
        }

        /* renamed from: a */
        public Object m124357a(T t14) {
            return t14 == null ? f160590d : t14;
        }

        /* renamed from: g */
        public final T m124358g(Object obj, Object obj2) {
            return invoke();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: h */
        public T m124359h(Object obj) {
            if (obj == f160590d) {
                return null;
            }
            return obj;
        }

        public abstract T invoke();
    }

    /* renamed from: a */
    public static /* synthetic */ void m124353a(int i14) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }

    @NotNull
    /* renamed from: b */
    public static <T> LazySoftVal<T> m124354b(T t14, @NotNull Function0<T> function0) {
        if (function0 == null) {
            m124353a(0);
        }
        return new LazySoftVal<>(t14, function0);
    }

    @NotNull
    /* renamed from: c */
    public static <T> LazySoftVal<T> m124355c(@NotNull Function0<T> function0) {
        if (function0 == null) {
            m124353a(1);
        }
        return m124354b(null, function0);
    }
}
