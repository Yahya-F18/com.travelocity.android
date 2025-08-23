package kr3;

import java.util.List;
import kr3.AbstractRunnableC41590c0;
import lr3.InterfaceC45132b;

/* compiled from: ActivityReportingTask.java */
/* renamed from: kr3.a */
/* loaded from: classes11.dex */
public class C41585a extends AbstractRunnableC41590c0<Void> {

    /* renamed from: e */
    public final InterfaceC41589c f165299e;

    /* renamed from: f */
    public final InterfaceC41605o f165300f;

    /* renamed from: g */
    public final InterfaceC45132b f165301g;

    /* renamed from: h */
    public final String f165302h;

    /* renamed from: i */
    public final List<InterfaceC41598h> f165303i;

    /* renamed from: j */
    public final String f165304j;

    public C41585a(InterfaceC41589c interfaceC41589c, InterfaceC41605o interfaceC41605o, InterfaceC45132b interfaceC45132b, String str, List<InterfaceC41598h> list, String str2, AbstractRunnableC41590c0.a<Void> aVar) {
        super(aVar);
        this.f165299e = interfaceC41589c;
        this.f165300f = interfaceC41605o;
        this.f165301g = interfaceC45132b;
        this.f165302h = str;
        this.f165303i = list;
        this.f165304j = str2;
    }

    @Override // kr3.AbstractRunnableC41590c0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void mo131061a() throws Exception {
        return this.f165299e.mo131082c(this.f165302h, this.f165303i, this.f165304j, this.f165301g.mo131177a() ? this.f165300f.mo131148b() : null);
    }

    @Override // kr3.AbstractRunnableC41590c0, java.lang.Runnable
    public /* bridge */ /* synthetic */ void run() {
        super.run();
    }
}
