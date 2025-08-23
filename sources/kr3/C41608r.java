package kr3;

import java.util.List;
import kr3.AbstractRunnableC41590c0;
import lr3.InterfaceC45132b;

/* compiled from: EventReportingTask.java */
/* renamed from: kr3.r */
/* loaded from: classes11.dex */
public final class C41608r extends AbstractRunnableC41590c0<Void> {

    /* renamed from: e */
    public final InterfaceC41589c f165411e;

    /* renamed from: f */
    public final List<C41607q> f165412f;

    /* renamed from: g */
    public final InterfaceC41605o f165413g;

    /* renamed from: h */
    public final InterfaceC45132b f165414h;

    public C41608r(InterfaceC41589c interfaceC41589c, InterfaceC41605o interfaceC41605o, InterfaceC45132b interfaceC45132b, List<C41607q> list, AbstractRunnableC41590c0.a<Void> aVar) {
        super(aVar);
        this.f165411e = interfaceC41589c;
        this.f165413g = interfaceC41605o;
        this.f165414h = interfaceC45132b;
        this.f165412f = list;
    }

    @Override // kr3.AbstractRunnableC41590c0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void mo131061a() throws Exception {
        return this.f165411e.mo131083d(this.f165412f, this.f165414h.mo131177a() ? this.f165413g.mo131148b() : null);
    }
}
