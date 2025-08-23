package pk3;

import java.util.concurrent.Executor;
import rk3.C65662d;
import rk3.InterfaceC65660b;

/* compiled from: ExecutionModule_ExecutorFactory.java */
/* renamed from: pk3.k */
/* loaded from: classes10.dex */
public final class C60507k implements InterfaceC65660b<Executor> {

    /* compiled from: ExecutionModule_ExecutorFactory.java */
    /* renamed from: pk3.k$a */
    public static final class a {

        /* renamed from: a */
        public static final C60507k f240613a = new C60507k();
    }

    /* renamed from: a */
    public static C60507k m189045a() {
        return a.f240613a;
    }

    /* renamed from: b */
    public static Executor m189046b() {
        return (Executor) C65662d.m205330d(AbstractC60506j.m189044a());
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return m189046b();
    }
}
