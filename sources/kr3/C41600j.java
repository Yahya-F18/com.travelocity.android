package kr3;

import android.util.Log;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kr3.AbstractRunnableC41590c0;
import lr3.InterfaceC45132b;

/* compiled from: ButtonRepositoryImpl.java */
/* renamed from: kr3.j */
/* loaded from: classes11.dex */
public final class C41600j implements InterfaceC41599i {

    /* renamed from: h */
    public static final String f165358h = InterfaceC41599i.class.getSimpleName();

    /* renamed from: i */
    public static InterfaceC41599i f165359i;

    /* renamed from: a */
    public final InterfaceC41589c f165360a;

    /* renamed from: b */
    public final InterfaceC41605o f165361b;

    /* renamed from: c */
    public final InterfaceC45132b f165362c;

    /* renamed from: d */
    public final InterfaceC41615y f165363d;

    /* renamed from: e */
    public final ExecutorService f165364e;

    /* renamed from: f */
    public boolean f165365f;

    /* renamed from: g */
    public List<AbstractRunnableC41590c0<?>> f165366g = new CopyOnWriteArrayList();

    public C41600j(InterfaceC41589c interfaceC41589c, InterfaceC41605o interfaceC41605o, InterfaceC45132b interfaceC45132b, InterfaceC41615y interfaceC41615y, ExecutorService executorService) {
        this.f165360a = interfaceC41589c;
        this.f165361b = interfaceC41605o;
        this.f165362c = interfaceC45132b;
        this.f165363d = interfaceC41615y;
        this.f165364e = executorService;
    }

    /* renamed from: k */
    public static InterfaceC41599i m131129k(InterfaceC41589c interfaceC41589c, InterfaceC41605o interfaceC41605o, InterfaceC45132b interfaceC45132b, InterfaceC41615y interfaceC41615y, ExecutorService executorService) {
        if (f165359i == null) {
            f165359i = new C41600j(interfaceC41589c, interfaceC41605o, interfaceC45132b, interfaceC41615y, executorService);
        }
        return f165359i;
    }

    @Override // kr3.InterfaceC41599i
    /* renamed from: a */
    public String mo131119a() {
        return this.f165360a.mo131080a();
    }

    @Override // kr3.InterfaceC41599i
    /* renamed from: b */
    public void mo131120b(String str) {
        this.f165365f = true;
        this.f165360a.mo131081b(str);
        Iterator<AbstractRunnableC41590c0<?>> it = this.f165366g.iterator();
        while (it.hasNext()) {
            this.f165364e.submit(it.next());
        }
        this.f165366g.clear();
    }

    @Override // kr3.InterfaceC41599i
    /* renamed from: c */
    public void mo131121c(boolean z14) {
        this.f165363d.mo131190c(z14);
    }

    @Override // kr3.InterfaceC41599i
    /* renamed from: d */
    public void mo131122d(String str) {
        this.f165363d.mo131191d(str);
    }

    @Override // kr3.InterfaceC41599i
    /* renamed from: e */
    public boolean mo131123e() {
        return this.f165363d.mo131192e();
    }

    @Override // kr3.InterfaceC41599i
    /* renamed from: f */
    public String mo131124f() {
        return this.f165363d.mo131193f();
    }

    @Override // kr3.InterfaceC41599i
    /* renamed from: g */
    public void mo131125g(String str, List<InterfaceC41598h> list) {
        m131130l(new C41585a(this.f165360a, this.f165361b, this.f165362c, str, list, mo131124f(), new a(str)));
    }

    @Override // kr3.InterfaceC41599i
    /* renamed from: h */
    public void mo131126h(InterfaceC41605o interfaceC41605o, InterfaceC45132b interfaceC45132b, AbstractRunnableC41590c0.a<C41588b0> aVar) {
        this.f165364e.submit(new C41610t(this.f165360a, interfaceC41605o, interfaceC45132b, mo131119a(), aVar));
    }

    @Override // kr3.InterfaceC41599i
    /* renamed from: i */
    public void mo131127i(InterfaceC41605o interfaceC41605o, InterfaceC45132b interfaceC45132b, C41607q c41607q) {
        m131130l(new C41608r(this.f165360a, interfaceC41605o, interfaceC45132b, Collections.singletonList(c41607q), new b(c41607q)));
    }

    /* renamed from: l */
    public final void m131130l(AbstractRunnableC41590c0<?> abstractRunnableC41590c0) {
        if (this.f165365f) {
            this.f165364e.submit(abstractRunnableC41590c0);
        } else {
            Log.d(f165358h, "Application ID unavailable! Queueing Task.");
            this.f165366g.add(abstractRunnableC41590c0);
        }
    }

    /* compiled from: ButtonRepositoryImpl.java */
    /* renamed from: kr3.j$a */
    public class a implements AbstractRunnableC41590c0.a<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f165367a;

        public a(String str) {
            this.f165367a = str;
        }

        @Override // kr3.AbstractRunnableC41590c0.a
        /* renamed from: a */
        public void mo131085a(Throwable th4) {
            Log.e(C41600j.f165358h, String.format("Error reporting user activity [%s]", this.f165367a), th4);
        }

        @Override // kr3.AbstractRunnableC41590c0.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo131086b(Void r14) {
        }
    }

    /* compiled from: ButtonRepositoryImpl.java */
    /* renamed from: kr3.j$b */
    public class b implements AbstractRunnableC41590c0.a<Void> {

        /* renamed from: a */
        public final /* synthetic */ C41607q f165369a;

        public b(C41607q c41607q) {
            this.f165369a = c41607q;
        }

        @Override // kr3.AbstractRunnableC41590c0.a
        /* renamed from: a */
        public void mo131085a(Throwable th4) {
            Log.e(C41600j.f165358h, String.format("Error reporting event [%s]", this.f165369a.m131167c()), th4);
        }

        @Override // kr3.AbstractRunnableC41590c0.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo131086b(Void r14) {
        }
    }
}
