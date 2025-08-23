package kr3;

import kr3.AbstractRunnableC41590c0;
import lr3.InterfaceC45132b;

/* compiled from: GetPendingLinkTask.java */
/* renamed from: kr3.t */
/* loaded from: classes11.dex */
public final class C41610t extends AbstractRunnableC41590c0<C41588b0> {

    /* renamed from: e */
    public final InterfaceC41589c f165417e;

    /* renamed from: f */
    public final InterfaceC41605o f165418f;

    /* renamed from: g */
    public final InterfaceC45132b f165419g;

    /* renamed from: h */
    public final String f165420h;

    public C41610t(InterfaceC41589c interfaceC41589c, InterfaceC41605o interfaceC41605o, InterfaceC45132b interfaceC45132b, String str, AbstractRunnableC41590c0.a<C41588b0> aVar) {
        super(aVar);
        this.f165417e = interfaceC41589c;
        this.f165418f = interfaceC41605o;
        this.f165419g = interfaceC45132b;
        this.f165420h = str;
    }

    @Override // kr3.AbstractRunnableC41590c0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C41588b0 mo131061a() throws Exception {
        return this.f165417e.mo131084e(this.f165420h, this.f165419g.mo131177a() ? this.f165418f.mo131148b() : null, this.f165418f.mo131147a());
    }
}
