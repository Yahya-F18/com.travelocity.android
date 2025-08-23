package ko3;

import androidx.annotation.NonNull;
import ko3.C41030a;

/* compiled from: InstallationResponse.java */
/* renamed from: ko3.d */
/* loaded from: classes10.dex */
public abstract class AbstractC41033d {

    /* compiled from: InstallationResponse.java */
    /* renamed from: ko3.d$a */
    public static abstract class a {
        @NonNull
        /* renamed from: a */
        public abstract AbstractC41033d mo122907a();

        @NonNull
        /* renamed from: b */
        public abstract a mo122908b(@NonNull AbstractC41035f abstractC41035f);

        @NonNull
        /* renamed from: c */
        public abstract a mo122909c(@NonNull String str);

        @NonNull
        /* renamed from: d */
        public abstract a mo122910d(@NonNull String str);

        @NonNull
        /* renamed from: e */
        public abstract a mo122911e(@NonNull b bVar);

        @NonNull
        /* renamed from: f */
        public abstract a mo122912f(@NonNull String str);
    }

    /* compiled from: InstallationResponse.java */
    /* renamed from: ko3.d$b */
    public enum b {
        OK,
        BAD_CONFIG
    }

    @NonNull
    /* renamed from: a */
    public static a m122939a() {
        return new C41030a.b();
    }

    /* renamed from: b */
    public abstract AbstractC41035f mo122902b();

    /* renamed from: c */
    public abstract String mo122903c();

    /* renamed from: d */
    public abstract String mo122904d();

    /* renamed from: e */
    public abstract b mo122905e();

    /* renamed from: f */
    public abstract String mo122906f();
}
