package p590s;

import androidx.annotation.NonNull;
import java.util.Set;

/* compiled from: Config.java */
/* renamed from: s.d */
/* loaded from: classes.dex */
public interface InterfaceC66917d {

    /* compiled from: Config.java */
    /* renamed from: s.d$a */
    public static abstract class a<T> {
        @NonNull
        /* renamed from: a */
        public static <T> a<T> m209757a(@NonNull String str, @NonNull Class<?> cls) {
            return m209758b(str, cls, null);
        }

        @NonNull
        /* renamed from: b */
        public static <T> a<T> m209758b(@NonNull String str, @NonNull Class<?> cls, Object obj) {
            return new C66914a(str, cls, obj);
        }

        @NonNull
        /* renamed from: c */
        public abstract String mo209749c();

        /* renamed from: d */
        public abstract Object mo209750d();

        @NonNull
        /* renamed from: e */
        public abstract Class<T> mo209751e();
    }

    /* compiled from: Config.java */
    /* renamed from: s.d$b */
    public enum b {
        ALWAYS_OVERRIDE,
        REQUIRED,
        OPTIONAL
    }

    /* renamed from: f */
    static boolean m209752f(@NonNull b bVar, @NonNull b bVar2) {
        b bVar3 = b.ALWAYS_OVERRIDE;
        if (bVar == bVar3 && bVar2 == bVar3) {
            return true;
        }
        b bVar4 = b.REQUIRED;
        return bVar == bVar4 && bVar2 == bVar4;
    }

    @NonNull
    /* renamed from: a */
    Set<b> mo209753a(@NonNull a<?> aVar);

    @NonNull
    /* renamed from: b */
    Set<a<?>> mo209754b();

    /* renamed from: c */
    <ValueT> ValueT mo209755c(@NonNull a<ValueT> aVar, @NonNull b bVar);

    /* renamed from: d */
    <ValueT> ValueT mo209756d(@NonNull a<ValueT> aVar, ValueT valuet);
}
