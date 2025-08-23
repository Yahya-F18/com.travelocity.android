package p282h8;

import android.os.Build;
import androidx.annotation.NonNull;
import ex3.C25966a;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ApiFeature.java */
/* renamed from: h8.a */
/* loaded from: classes12.dex */
public abstract class AbstractC31498a implements InterfaceC31502e {

    /* renamed from: c */
    public static final Set<AbstractC31498a> f118084c = new HashSet();

    /* renamed from: a */
    public final String f118085a;

    /* renamed from: b */
    public final String f118086b;

    /* compiled from: ApiFeature.java */
    /* renamed from: h8.a$a */
    public static class a {

        /* renamed from: a */
        public static final Set<String> f118087a = new HashSet(Arrays.asList(C31510m.m93707d().mo93697a()));
    }

    /* compiled from: ApiFeature.java */
    /* renamed from: h8.a$b */
    public static class b extends AbstractC31498a {
        public b(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        @Override // p282h8.AbstractC31498a
        /* renamed from: b */
        public final boolean mo93691b() {
            return true;
        }
    }

    /* compiled from: ApiFeature.java */
    /* renamed from: h8.a$c */
    public static class c extends AbstractC31498a {
        public c(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        @Override // p282h8.AbstractC31498a
        /* renamed from: b */
        public final boolean mo93691b() {
            return true;
        }
    }

    /* compiled from: ApiFeature.java */
    /* renamed from: h8.a$d */
    public static class d extends AbstractC31498a {
        public d(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        @Override // p282h8.AbstractC31498a
        /* renamed from: b */
        public final boolean mo93691b() {
            return false;
        }
    }

    /* compiled from: ApiFeature.java */
    /* renamed from: h8.a$e */
    public static class e extends AbstractC31498a {
        public e(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        @Override // p282h8.AbstractC31498a
        /* renamed from: b */
        public final boolean mo93691b() {
            return true;
        }
    }

    /* compiled from: ApiFeature.java */
    /* renamed from: h8.a$f */
    public static class f extends AbstractC31498a {
        public f(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        @Override // p282h8.AbstractC31498a
        /* renamed from: b */
        public final boolean mo93691b() {
            return true;
        }
    }

    /* compiled from: ApiFeature.java */
    /* renamed from: h8.a$g */
    public static class g extends AbstractC31498a {
        public g(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        @Override // p282h8.AbstractC31498a
        /* renamed from: b */
        public final boolean mo93691b() {
            return true;
        }
    }

    /* compiled from: ApiFeature.java */
    /* renamed from: h8.a$h */
    public static class h extends AbstractC31498a {
        public h(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        @Override // p282h8.AbstractC31498a
        /* renamed from: b */
        public final boolean mo93691b() {
            return true;
        }
    }

    /* compiled from: ApiFeature.java */
    /* renamed from: h8.a$i */
    public static class i extends AbstractC31498a {
        public i(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        @Override // p282h8.AbstractC31498a
        /* renamed from: b */
        public final boolean mo93691b() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    public AbstractC31498a(@NonNull String str, @NonNull String str2) {
        this.f118085a = str;
        this.f118086b = str2;
        f118084c.add(this);
    }

    @NonNull
    /* renamed from: d */
    public static Set<AbstractC31498a> m93689d() {
        return Collections.unmodifiableSet(f118084c);
    }

    @Override // p282h8.InterfaceC31502e
    @NonNull
    /* renamed from: a */
    public String mo93690a() {
        return this.f118085a;
    }

    /* renamed from: b */
    public abstract boolean mo93691b();

    /* renamed from: c */
    public boolean mo93692c() {
        return C25966a.m76928b(a.f118087a, this.f118086b);
    }

    @Override // p282h8.InterfaceC31502e
    public boolean isSupported() {
        return mo93691b() || mo93692c();
    }
}
