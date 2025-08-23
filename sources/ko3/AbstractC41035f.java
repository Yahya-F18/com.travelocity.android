package ko3;

import androidx.annotation.NonNull;
import ko3.C41031b;

/* compiled from: TokenResult.java */
/* renamed from: ko3.f */
/* loaded from: classes10.dex */
public abstract class AbstractC41035f {

    /* compiled from: TokenResult.java */
    /* renamed from: ko3.f$a */
    public static abstract class a {
        @NonNull
        /* renamed from: a */
        public abstract AbstractC41035f mo122916a();

        @NonNull
        /* renamed from: b */
        public abstract a mo122917b(@NonNull b bVar);

        @NonNull
        /* renamed from: c */
        public abstract a mo122918c(@NonNull String str);

        @NonNull
        /* renamed from: d */
        public abstract a mo122919d(long j14);
    }

    /* compiled from: TokenResult.java */
    /* renamed from: ko3.f$b */
    public enum b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    @NonNull
    /* renamed from: a */
    public static a m122947a() {
        return new C41031b.b().mo122919d(0L);
    }

    /* renamed from: b */
    public abstract b mo122913b();

    /* renamed from: c */
    public abstract String mo122914c();

    @NonNull
    /* renamed from: d */
    public abstract long mo122915d();
}
