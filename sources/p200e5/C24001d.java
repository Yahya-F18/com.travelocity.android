package p200e5;

import android.media.AudioAttributes;
import androidx.media3.common.util.C4197k0;

/* compiled from: AudioAttributes.java */
/* renamed from: e5.d */
/* loaded from: classes.dex */
public final class C24001d {

    /* renamed from: g */
    public static final C24001d f84350g = new e().m70553a();

    /* renamed from: h */
    public static final String f84351h = C4197k0.m19193E0(0);

    /* renamed from: i */
    public static final String f84352i = C4197k0.m19193E0(1);

    /* renamed from: j */
    public static final String f84353j = C4197k0.m19193E0(2);

    /* renamed from: k */
    public static final String f84354k = C4197k0.m19193E0(3);

    /* renamed from: l */
    public static final String f84355l = C4197k0.m19193E0(4);

    /* renamed from: m */
    @Deprecated
    public static final InterfaceC24009h<C24001d> f84356m = new C23997b();

    /* renamed from: a */
    public final int f84357a;

    /* renamed from: b */
    public final int f84358b;

    /* renamed from: c */
    public final int f84359c;

    /* renamed from: d */
    public final int f84360d;

    /* renamed from: e */
    public final int f84361e;

    /* renamed from: f */
    public d f84362f;

    /* compiled from: AudioAttributes.java */
    /* renamed from: e5.d$b */
    public static final class b {
        /* renamed from: a */
        public static void m70551a(AudioAttributes.Builder builder, int i14) {
            builder.setAllowedCapturePolicy(i14);
        }
    }

    /* compiled from: AudioAttributes.java */
    /* renamed from: e5.d$c */
    public static final class c {
        /* renamed from: a */
        public static void m70552a(AudioAttributes.Builder builder, int i14) {
            builder.setSpatializationBehavior(i14);
        }
    }

    /* compiled from: AudioAttributes.java */
    /* renamed from: e5.d$d */
    public static final class d {

        /* renamed from: a */
        public final AudioAttributes f84363a;

        public d(C24001d c24001d) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c24001d.f84357a).setFlags(c24001d.f84358b).setUsage(c24001d.f84359c);
            int i14 = C4197k0.f23020a;
            if (i14 >= 29) {
                b.m70551a(usage, c24001d.f84360d);
            }
            if (i14 >= 32) {
                c.m70552a(usage, c24001d.f84361e);
            }
            this.f84363a = usage.build();
        }
    }

    /* compiled from: AudioAttributes.java */
    /* renamed from: e5.d$e */
    public static final class e {

        /* renamed from: a */
        public int f84364a = 0;

        /* renamed from: b */
        public int f84365b = 0;

        /* renamed from: c */
        public int f84366c = 1;

        /* renamed from: d */
        public int f84367d = 1;

        /* renamed from: e */
        public int f84368e = 0;

        /* renamed from: a */
        public C24001d m70553a() {
            return new C24001d(this.f84364a, this.f84365b, this.f84366c, this.f84367d, this.f84368e);
        }
    }

    /* renamed from: a */
    public d m70550a() {
        if (this.f84362f == null) {
            this.f84362f = new d();
        }
        return this.f84362f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C24001d.class == obj.getClass()) {
            C24001d c24001d = (C24001d) obj;
            if (this.f84357a == c24001d.f84357a && this.f84358b == c24001d.f84358b && this.f84359c == c24001d.f84359c && this.f84360d == c24001d.f84360d && this.f84361e == c24001d.f84361e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f84357a) * 31) + this.f84358b) * 31) + this.f84359c) * 31) + this.f84360d) * 31) + this.f84361e;
    }

    public C24001d(int i14, int i15, int i16, int i17, int i18) {
        this.f84357a = i14;
        this.f84358b = i15;
        this.f84359c = i16;
        this.f84360d = i17;
        this.f84361e = i18;
    }
}
