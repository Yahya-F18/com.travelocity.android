package wk3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import mk3.C52410c;
import pk3.AbstractC60505i;
import pk3.AbstractC60512p;
import pk3.C60504h;
import qk3.AbstractC62594f;
import qk3.AbstractC62595g;
import qk3.InterfaceC62593e;
import qk3.InterfaceC62601m;
import sk3.C69025a;
import sk3.C69027c;
import tk3.C72904a;
import xk3.AbstractC83173k;
import xk3.InterfaceC83157c;
import xk3.InterfaceC83159d;
import yk3.InterfaceC85694a;
import zk3.InterfaceC87970a;

/* compiled from: Uploader.java */
/* renamed from: wk3.r */
/* loaded from: classes10.dex */
public class C80014r {

    /* renamed from: a */
    public final Context f330153a;

    /* renamed from: b */
    public final InterfaceC62593e f330154b;

    /* renamed from: c */
    public final InterfaceC83159d f330155c;

    /* renamed from: d */
    public final InterfaceC80020x f330156d;

    /* renamed from: e */
    public final Executor f330157e;

    /* renamed from: f */
    public final InterfaceC85694a f330158f;

    /* renamed from: g */
    public final InterfaceC87970a f330159g;

    /* renamed from: h */
    public final InterfaceC87970a f330160h;

    /* renamed from: i */
    public final InterfaceC83157c f330161i;

    public C80014r(Context context, InterfaceC62593e interfaceC62593e, InterfaceC83159d interfaceC83159d, InterfaceC80020x interfaceC80020x, Executor executor, InterfaceC85694a interfaceC85694a, InterfaceC87970a interfaceC87970a, InterfaceC87970a interfaceC87970a2, InterfaceC83157c interfaceC83157c) {
        this.f330153a = context;
        this.f330154b = interfaceC62593e;
        this.f330155c = interfaceC83159d;
        this.f330156d = interfaceC80020x;
        this.f330157e = executor;
        this.f330158f = interfaceC85694a;
        this.f330159g = interfaceC87970a;
        this.f330160h = interfaceC87970a2;
        this.f330161i = interfaceC83157c;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m252367b(C80014r c80014r, Iterable iterable, AbstractC60512p abstractC60512p, long j14) {
        c80014r.f330155c.mo262449s0(iterable);
        c80014r.f330155c.mo262443H0(abstractC60512p, c80014r.f330159g.mo276702i() + j14);
        return null;
    }

    /* renamed from: c */
    public static /* synthetic */ Object m252368c(C80014r c80014r) {
        c80014r.f330161i.mo262439a();
        return null;
    }

    /* renamed from: e */
    public static /* synthetic */ Object m252370e(C80014r c80014r, Iterable iterable) {
        c80014r.f330155c.mo262445P(iterable);
        return null;
    }

    /* renamed from: f */
    public static /* synthetic */ Object m252371f(C80014r c80014r, AbstractC60512p abstractC60512p, int i14) {
        c80014r.f330156d.mo252351b(abstractC60512p, i14 + 1);
        return null;
    }

    /* renamed from: g */
    public static /* synthetic */ Object m252372g(C80014r c80014r, AbstractC60512p abstractC60512p, long j14) {
        c80014r.f330155c.mo262443H0(abstractC60512p, c80014r.f330159g.mo276702i() + j14);
        return null;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m252373h(C80014r c80014r, Map map) {
        c80014r.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            c80014r.f330161i.mo262441c(((Integer) r0.getValue()).intValue(), C69027c.b.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    /* renamed from: i */
    public static /* synthetic */ void m252374i(final C80014r c80014r, final AbstractC60512p abstractC60512p, final int i14, Runnable runnable) {
        c80014r.getClass();
        try {
            try {
                InterfaceC85694a interfaceC85694a = c80014r.f330158f;
                final InterfaceC83159d interfaceC83159d = c80014r.f330155c;
                Objects.requireNonNull(interfaceC83159d);
                interfaceC85694a.mo262511d(new InterfaceC85694a.a() { // from class: wk3.i
                    @Override // yk3.InterfaceC85694a.a
                    public final Object execute() {
                        return Integer.valueOf(interfaceC83159d.cleanUp());
                    }
                });
                if (c80014r.m252376k()) {
                    c80014r.m252377l(abstractC60512p, i14);
                } else {
                    c80014r.f330158f.mo262511d(new InterfaceC85694a.a() { // from class: wk3.j
                        @Override // yk3.InterfaceC85694a.a
                        public final Object execute() {
                            return C80014r.m252371f(this.f330134a, abstractC60512p, i14);
                        }
                    });
                }
                runnable.run();
            } catch (SynchronizationException unused) {
                c80014r.f330156d.mo252351b(abstractC60512p, i14 + 1);
                runnable.run();
            }
        } catch (Throwable th4) {
            runnable.run();
            throw th4;
        }
    }

    /* renamed from: j */
    public AbstractC60505i m252375j(InterfaceC62601m interfaceC62601m) {
        InterfaceC85694a interfaceC85694a = this.f330158f;
        final InterfaceC83157c interfaceC83157c = this.f330161i;
        Objects.requireNonNull(interfaceC83157c);
        return interfaceC62601m.mo172500a(AbstractC60505i.m189035a().mo189002i(this.f330159g.mo276702i()).mo189008o(this.f330160h.mo276702i()).mo189007n("GDT_CLIENT_METRICS").mo189001h(new C60504h(C52410c.m164858b("proto"), ((C69025a) interfaceC85694a.mo262511d(new InterfaceC85694a.a() { // from class: wk3.h
            @Override // yk3.InterfaceC85694a.a
            public final Object execute() {
                return interfaceC83157c.mo262440b();
            }
        })).m215921f())).mo188997d());
    }

    /* renamed from: k */
    public boolean m252376k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f330153a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* renamed from: l */
    public AbstractC62595g m252377l(final AbstractC60512p abstractC60512p, int i14) {
        AbstractC62595g abstractC62595gMo172501b;
        InterfaceC62601m interfaceC62601m = this.f330154b.get(abstractC60512p.mo189020b());
        AbstractC62595g abstractC62595gM194856e = AbstractC62595g.m194856e(0L);
        final long j14 = 0;
        while (((Boolean) this.f330158f.mo262511d(new InterfaceC85694a.a() { // from class: wk3.k
            @Override // yk3.InterfaceC85694a.a
            public final Object execute() {
                return Boolean.valueOf(this.f330137a.f330155c.mo262444M(abstractC60512p));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f330158f.mo262511d(new InterfaceC85694a.a() { // from class: wk3.l
                @Override // yk3.InterfaceC85694a.a
                public final Object execute() {
                    return this.f330139a.f330155c.mo262448b0(abstractC60512p);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return abstractC62595gM194856e;
            }
            if (interfaceC62601m == null) {
                C72904a.m229578a("Uploader", "Unknown backend for %s, deleting event batch for it...", abstractC60512p);
                abstractC62595gMo172501b = AbstractC62595g.m194854a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC83173k) it.next()).mo262436b());
                }
                if (abstractC60512p.m189055e()) {
                    arrayList.add(this.m252375j(interfaceC62601m));
                }
                abstractC62595gMo172501b = interfaceC62601m.mo172501b(AbstractC62594f.m194853a().mo194845b(arrayList).mo194846c(abstractC60512p.mo189021c()).mo194844a());
            }
            abstractC62595gM194856e = abstractC62595gMo172501b;
            if (abstractC62595gM194856e.mo194848c() == AbstractC62595g.a.TRANSIENT_ERROR) {
                final C80014r c80014r = this;
                final AbstractC60512p abstractC60512p2 = abstractC60512p;
                this.f330158f.mo262511d(new InterfaceC85694a.a() { // from class: wk3.m
                    @Override // yk3.InterfaceC85694a.a
                    public final Object execute() {
                        return C80014r.m252367b(this.f330141a, iterable, abstractC60512p2, j14);
                    }
                });
                c80014r.f330156d.mo252350a(abstractC60512p2, i14 + 1, true);
                return abstractC62595gM194856e;
            }
            final C80014r c80014r2 = this;
            AbstractC60512p abstractC60512p3 = abstractC60512p;
            c80014r2.f330158f.mo262511d(new InterfaceC85694a.a() { // from class: wk3.n
                @Override // yk3.InterfaceC85694a.a
                public final Object execute() {
                    return C80014r.m252370e(this.f330145a, iterable);
                }
            });
            if (abstractC62595gM194856e.mo194848c() == AbstractC62595g.a.OK) {
                long jMax = Math.max(j14, abstractC62595gM194856e.mo194847b());
                if (abstractC60512p3.m189055e()) {
                    c80014r2.f330158f.mo262511d(new InterfaceC85694a.a() { // from class: wk3.o
                        @Override // yk3.InterfaceC85694a.a
                        public final Object execute() {
                            return C80014r.m252368c(this.f330147a);
                        }
                    });
                }
                j14 = jMax;
            } else if (abstractC62595gM194856e.mo194848c() == AbstractC62595g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it4 = iterable.iterator();
                while (it4.hasNext()) {
                    String strMo188995n = ((AbstractC83173k) it4.next()).mo262436b().mo188995n();
                    if (map.containsKey(strMo188995n)) {
                        map.put(strMo188995n, Integer.valueOf(((Integer) map.get(strMo188995n)).intValue() + 1));
                    } else {
                        map.put(strMo188995n, 1);
                    }
                }
                c80014r2.f330158f.mo262511d(new InterfaceC85694a.a() { // from class: wk3.p
                    @Override // yk3.InterfaceC85694a.a
                    public final Object execute() {
                        return C80014r.m252373h(this.f330148a, map);
                    }
                });
            }
            this = c80014r2;
            abstractC60512p = abstractC60512p3;
        }
        final C80014r c80014r3 = this;
        final AbstractC60512p abstractC60512p4 = abstractC60512p;
        c80014r3.f330158f.mo262511d(new InterfaceC85694a.a() { // from class: wk3.q
            @Override // yk3.InterfaceC85694a.a
            public final Object execute() {
                return C80014r.m252372g(this.f330150a, abstractC60512p4, j14);
            }
        });
        return abstractC62595gM194856e;
    }

    /* renamed from: m */
    public void m252378m(final AbstractC60512p abstractC60512p, final int i14, final Runnable runnable) {
        this.f330157e.execute(new Runnable() { // from class: wk3.g
            @Override // java.lang.Runnable
            public final void run() {
                C80014r.m252374i(this.f330128d, abstractC60512p, i14, runnable);
            }
        });
    }
}
