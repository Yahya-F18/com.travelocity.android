package androidx.media3.exoplayer;

/* compiled from: RendererConfiguration.java */
/* renamed from: androidx.media3.exoplayer.k2 */
/* loaded from: classes.dex */
public final class C4374k2 {

    /* renamed from: c */
    public static final C4374k2 f24179c = new C4374k2(0, false);

    /* renamed from: a */
    public final int f24180a;

    /* renamed from: b */
    public final boolean f24181b;

    public C4374k2(int i14, boolean z14) {
        this.f24180a = i14;
        this.f24181b = z14;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4374k2.class == obj.getClass()) {
            C4374k2 c4374k2 = (C4374k2) obj;
            if (this.f24180a == c4374k2.f24180a && this.f24181b == c4374k2.f24181b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f24180a << 1) + (this.f24181b ? 1 : 0);
    }
}
