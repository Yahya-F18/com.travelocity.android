package p200e5;

import androidx.media3.common.util.C4176a;

/* compiled from: FrameInfo.java */
/* renamed from: e5.s */
/* loaded from: classes.dex */
public class C24022s {

    /* renamed from: a */
    public final C24013j f84546a;

    /* renamed from: b */
    public final int f84547b;

    /* renamed from: c */
    public final int f84548c;

    /* renamed from: d */
    public final float f84549d;

    /* renamed from: e */
    public final long f84550e;

    /* compiled from: FrameInfo.java */
    /* renamed from: e5.s$b */
    public static final class b {

        /* renamed from: a */
        public C24013j f84551a;

        /* renamed from: b */
        public int f84552b;

        /* renamed from: c */
        public int f84553c;

        /* renamed from: d */
        public float f84554d = 1.0f;

        /* renamed from: e */
        public long f84555e;

        public b(C24013j c24013j, int i14, int i15) {
            this.f84551a = c24013j;
            this.f84552b = i14;
            this.f84553c = i15;
        }

        /* renamed from: a */
        public C24022s m70685a() {
            return new C24022s(this.f84551a, this.f84552b, this.f84553c, this.f84554d, this.f84555e);
        }

        /* renamed from: b */
        public b m70686b(float f14) {
            this.f84554d = f14;
            return this;
        }
    }

    public C24022s(C24013j c24013j, int i14, int i15, float f14, long j14) {
        C4176a.m19071b(i14 > 0, "width must be positive, but is: " + i14);
        C4176a.m19071b(i15 > 0, "height must be positive, but is: " + i15);
        this.f84546a = c24013j;
        this.f84547b = i14;
        this.f84548c = i15;
        this.f84549d = f14;
        this.f84550e = j14;
    }
}
