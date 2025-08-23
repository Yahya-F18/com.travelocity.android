package androidx.media3.exoplayer.audio;

/* compiled from: AudioOffloadSupport.java */
/* renamed from: androidx.media3.exoplayer.audio.i */
/* loaded from: classes.dex */
public final class C4277i {

    /* renamed from: d */
    public static final C4277i f23425d = new b().m19759d();

    /* renamed from: a */
    public final boolean f23426a;

    /* renamed from: b */
    public final boolean f23427b;

    /* renamed from: c */
    public final boolean f23428c;

    /* compiled from: AudioOffloadSupport.java */
    /* renamed from: androidx.media3.exoplayer.audio.i$b */
    public static final class b {

        /* renamed from: a */
        public boolean f23429a;

        /* renamed from: b */
        public boolean f23430b;

        /* renamed from: c */
        public boolean f23431c;

        /* renamed from: d */
        public C4277i m19759d() {
            if (this.f23429a || !(this.f23430b || this.f23431c)) {
                return new C4277i(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        /* renamed from: e */
        public b m19760e(boolean z14) {
            this.f23429a = z14;
            return this;
        }

        /* renamed from: f */
        public b m19761f(boolean z14) {
            this.f23430b = z14;
            return this;
        }

        /* renamed from: g */
        public b m19762g(boolean z14) {
            this.f23431c = z14;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4277i.class == obj.getClass()) {
            C4277i c4277i = (C4277i) obj;
            if (this.f23426a == c4277i.f23426a && this.f23427b == c4277i.f23427b && this.f23428c == c4277i.f23428c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f23426a ? 1 : 0) << 2) + ((this.f23427b ? 1 : 0) << 1) + (this.f23428c ? 1 : 0);
    }

    public C4277i(b bVar) {
        this.f23426a = bVar.f23429a;
        this.f23427b = bVar.f23430b;
        this.f23428c = bVar.f23431c;
    }
}
