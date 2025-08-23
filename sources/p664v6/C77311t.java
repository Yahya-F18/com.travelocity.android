package p664v6;

import android.util.SparseArray;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p664v6.InterfaceC77309r;

/* compiled from: SubtitleTranscodingExtractorOutput.java */
/* renamed from: v6.t */
/* loaded from: classes12.dex */
public final class C77311t implements InterfaceC6095s {

    /* renamed from: d */
    public final InterfaceC6095s f314118d;

    /* renamed from: e */
    public final InterfaceC77309r.a f314119e;

    /* renamed from: f */
    public final SparseArray<C77313v> f314120f = new SparseArray<>();

    public C77311t(InterfaceC6095s interfaceC6095s, InterfaceC77309r.a aVar) {
        this.f314118d = interfaceC6095s;
        this.f314119e = aVar;
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: a */
    public void mo21244a(InterfaceC6078j0 interfaceC6078j0) {
        this.f314118d.mo21244a(interfaceC6078j0);
    }

    /* renamed from: b */
    public void m242611b() {
        for (int i14 = 0; i14 < this.f314120f.size(); i14++) {
            this.f314120f.valueAt(i14).m242615j();
        }
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: k */
    public void mo21254k() {
        this.f314118d.mo21254k();
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: m */
    public InterfaceC6086n0 mo21255m(int i14, int i15) {
        if (i15 != 3) {
            return this.f314118d.mo21255m(i14, i15);
        }
        C77313v c77313v = this.f314120f.get(i14);
        if (c77313v != null) {
            return c77313v;
        }
        C77313v c77313v2 = new C77313v(this.f314118d.mo21255m(i14, i15), this.f314119e);
        this.f314120f.put(i14, c77313v2);
        return c77313v2;
    }
}
