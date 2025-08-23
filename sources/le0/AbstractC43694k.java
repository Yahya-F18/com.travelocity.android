package le0;

import ce0.C8014f;

/* compiled from: DownsampleStrategy.java */
/* renamed from: le0.k */
/* loaded from: classes17.dex */
public abstract class AbstractC43694k {

    /* renamed from: a */
    public static final AbstractC43694k f174924a = new a();

    /* renamed from: b */
    public static final AbstractC43694k f174925b = new b();

    /* renamed from: c */
    public static final AbstractC43694k f174926c = new e();

    /* renamed from: d */
    public static final AbstractC43694k f174927d = new c();

    /* renamed from: e */
    public static final AbstractC43694k f174928e;

    /* renamed from: f */
    public static final AbstractC43694k f174929f;

    /* renamed from: g */
    public static final AbstractC43694k f174930g;

    /* renamed from: h */
    public static final C8014f<AbstractC43694k> f174931h;

    /* renamed from: i */
    public static final boolean f174932i;

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: le0.k$a */
    public static class a extends AbstractC43694k {
        @Override // le0.AbstractC43694k
        /* renamed from: a */
        public g mo137154a(int i14, int i15, int i16, int i17) {
            return g.QUALITY;
        }

        @Override // le0.AbstractC43694k
        /* renamed from: b */
        public float mo137155b(int i14, int i15, int i16, int i17) {
            if (Math.min(i15 / i17, i14 / i16) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r0);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: le0.k$b */
    public static class b extends AbstractC43694k {
        @Override // le0.AbstractC43694k
        /* renamed from: a */
        public g mo137154a(int i14, int i15, int i16, int i17) {
            return g.MEMORY;
        }

        @Override // le0.AbstractC43694k
        /* renamed from: b */
        public float mo137155b(int i14, int i15, int i16, int i17) {
            int iCeil = (int) Math.ceil(Math.max(i15 / i17, i14 / i16));
            return 1.0f / (r1 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: le0.k$c */
    public static class c extends AbstractC43694k {
        @Override // le0.AbstractC43694k
        /* renamed from: a */
        public g mo137154a(int i14, int i15, int i16, int i17) {
            return mo137155b(i14, i15, i16, i17) == 1.0f ? g.QUALITY : AbstractC43694k.f174926c.mo137154a(i14, i15, i16, i17);
        }

        @Override // le0.AbstractC43694k
        /* renamed from: b */
        public float mo137155b(int i14, int i15, int i16, int i17) {
            return Math.min(1.0f, AbstractC43694k.f174926c.mo137155b(i14, i15, i16, i17));
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: le0.k$d */
    public static class d extends AbstractC43694k {
        @Override // le0.AbstractC43694k
        /* renamed from: a */
        public g mo137154a(int i14, int i15, int i16, int i17) {
            return g.QUALITY;
        }

        @Override // le0.AbstractC43694k
        /* renamed from: b */
        public float mo137155b(int i14, int i15, int i16, int i17) {
            return Math.max(i16 / i14, i17 / i15);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: le0.k$e */
    public static class e extends AbstractC43694k {
        @Override // le0.AbstractC43694k
        /* renamed from: a */
        public g mo137154a(int i14, int i15, int i16, int i17) {
            return AbstractC43694k.f174932i ? g.QUALITY : g.MEMORY;
        }

        @Override // le0.AbstractC43694k
        /* renamed from: b */
        public float mo137155b(int i14, int i15, int i16, int i17) {
            if (AbstractC43694k.f174932i) {
                return Math.min(i16 / i14, i17 / i15);
            }
            if (Math.max(i15 / i17, i14 / i16) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r0);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: le0.k$f */
    public static class f extends AbstractC43694k {
        @Override // le0.AbstractC43694k
        /* renamed from: a */
        public g mo137154a(int i14, int i15, int i16, int i17) {
            return g.QUALITY;
        }

        @Override // le0.AbstractC43694k
        /* renamed from: b */
        public float mo137155b(int i14, int i15, int i16, int i17) {
            return 1.0f;
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* renamed from: le0.k$g */
    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f174928e = dVar;
        f174929f = new f();
        f174930g = dVar;
        f174931h = C8014f.m33014f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        f174932i = true;
    }

    /* renamed from: a */
    public abstract g mo137154a(int i14, int i15, int i16, int i17);

    /* renamed from: b */
    public abstract float mo137155b(int i14, int i15, int i16, int i17);
}
