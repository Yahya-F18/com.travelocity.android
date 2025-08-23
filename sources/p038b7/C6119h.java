package p038b7;

import androidx.media3.common.util.C4197k0;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p261g5.C28880a;
import p664v6.InterfaceC77302k;

/* compiled from: TtmlSubtitle.java */
/* renamed from: b7.h */
/* loaded from: classes12.dex */
public final class C6119h implements InterfaceC77302k {

    /* renamed from: d */
    public final C6114c f32037d;

    /* renamed from: e */
    public final long[] f32038e;

    /* renamed from: f */
    public final Map<String, C6118g> f32039f;

    /* renamed from: g */
    public final Map<String, C6116e> f32040g;

    /* renamed from: h */
    public final Map<String, String> f32041h;

    public C6119h(C6114c c6114c, Map<String, C6118g> map, Map<String, C6116e> map2, Map<String, String> map3) {
        this.f32037d = c6114c;
        this.f32040g = map2;
        this.f32041h = map3;
        this.f32039f = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.f32038e = c6114c.m27123j();
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: a */
    public long mo27188a(int i14) {
        return this.f32038e[i14];
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: b */
    public int mo27189b() {
        return this.f32038e.length;
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: i */
    public int mo27190i(long j14) {
        int iM19245d = C4197k0.m19245d(this.f32038e, j14, false, false);
        if (iM19245d < this.f32038e.length) {
            return iM19245d;
        }
        return -1;
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: k */
    public List<C28880a> mo27191k(long j14) {
        return this.f32037d.m27121h(j14, this.f32039f, this.f32040g, this.f32041h);
    }
}
