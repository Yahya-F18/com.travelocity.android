package jo3;

import androidx.annotation.NonNull;
import jo3.C37719a;
import jo3.C37721c;

/* compiled from: PersistedInstallationEntry.java */
/* renamed from: jo3.d */
/* loaded from: classes10.dex */
public abstract class AbstractC37722d {

    /* renamed from: a */
    @NonNull
    public static AbstractC37722d f144809a = m112912a().mo112890a();

    /* compiled from: PersistedInstallationEntry.java */
    /* renamed from: jo3.d$a */
    public static abstract class a {
        @NonNull
        /* renamed from: a */
        public abstract AbstractC37722d mo112890a();

        @NonNull
        /* renamed from: b */
        public abstract a mo112891b(String str);

        @NonNull
        /* renamed from: c */
        public abstract a mo112892c(long j14);

        @NonNull
        /* renamed from: d */
        public abstract a mo112893d(@NonNull String str);

        @NonNull
        /* renamed from: e */
        public abstract a mo112894e(String str);

        @NonNull
        /* renamed from: f */
        public abstract a mo112895f(String str);

        @NonNull
        /* renamed from: g */
        public abstract a mo112896g(@NonNull C37721c.a aVar);

        @NonNull
        /* renamed from: h */
        public abstract a mo112897h(long j14);
    }

    @NonNull
    /* renamed from: a */
    public static a m112912a() {
        return new C37719a.b().mo112897h(0L).mo112896g(C37721c.a.ATTEMPT_MIGRATION).mo112892c(0L);
    }

    /* renamed from: b */
    public abstract String mo112882b();

    /* renamed from: c */
    public abstract long mo112883c();

    /* renamed from: d */
    public abstract String mo112884d();

    /* renamed from: e */
    public abstract String mo112885e();

    /* renamed from: f */
    public abstract String mo112886f();

    @NonNull
    /* renamed from: g */
    public abstract C37721c.a mo112887g();

    /* renamed from: h */
    public abstract long mo112888h();

    /* renamed from: i */
    public boolean m112913i() {
        return mo112887g() == C37721c.a.REGISTER_ERROR;
    }

    /* renamed from: j */
    public boolean m112914j() {
        return mo112887g() == C37721c.a.NOT_GENERATED || mo112887g() == C37721c.a.ATTEMPT_MIGRATION;
    }

    /* renamed from: k */
    public boolean m112915k() {
        return mo112887g() == C37721c.a.REGISTERED;
    }

    /* renamed from: l */
    public boolean m112916l() {
        return mo112887g() == C37721c.a.UNREGISTERED;
    }

    /* renamed from: m */
    public boolean m112917m() {
        return mo112887g() == C37721c.a.ATTEMPT_MIGRATION;
    }

    @NonNull
    /* renamed from: n */
    public abstract a mo112889n();

    @NonNull
    /* renamed from: o */
    public AbstractC37722d m112918o(@NonNull String str, long j14, long j15) {
        return mo112889n().mo112891b(str).mo112892c(j14).mo112897h(j15).mo112890a();
    }

    @NonNull
    /* renamed from: p */
    public AbstractC37722d m112919p() {
        return mo112889n().mo112891b(null).mo112890a();
    }

    @NonNull
    /* renamed from: q */
    public AbstractC37722d m112920q(@NonNull String str) {
        return mo112889n().mo112894e(str).mo112896g(C37721c.a.REGISTER_ERROR).mo112890a();
    }

    @NonNull
    /* renamed from: r */
    public AbstractC37722d m112921r() {
        return mo112889n().mo112896g(C37721c.a.NOT_GENERATED).mo112890a();
    }

    @NonNull
    /* renamed from: s */
    public AbstractC37722d m112922s(@NonNull String str, @NonNull String str2, long j14, String str3, long j15) {
        return mo112889n().mo112893d(str).mo112896g(C37721c.a.REGISTERED).mo112891b(str3).mo112895f(str2).mo112892c(j15).mo112897h(j14).mo112890a();
    }

    @NonNull
    /* renamed from: t */
    public AbstractC37722d m112923t(@NonNull String str) {
        return mo112889n().mo112893d(str).mo112896g(C37721c.a.UNREGISTERED).mo112890a();
    }
}
