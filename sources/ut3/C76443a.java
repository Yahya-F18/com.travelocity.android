package ut3;

import java.util.concurrent.Executor;
import mt3.C53188b;
import mt3.C53192f;
import mt3.C53193g;
import mt3.C53201o;
import mt3.C53202p;
import tt3.C74134a;
import ws3.AbstractC80857y;
import zs3.InterfaceC88528r;

/* compiled from: Schedulers.java */
/* renamed from: ut3.a */
/* loaded from: classes11.dex */
public final class C76443a {

    /* renamed from: a */
    public static final AbstractC80857y f310005a = C74134a.m233744i(new h());

    /* renamed from: b */
    public static final AbstractC80857y f310006b = C74134a.m233741f(new b());

    /* renamed from: c */
    public static final AbstractC80857y f310007c = C74134a.m233742g(new c());

    /* renamed from: d */
    public static final AbstractC80857y f310008d = C53202p.m166914h();

    /* renamed from: e */
    public static final AbstractC80857y f310009e = C74134a.m233743h(new f());

    /* compiled from: Schedulers.java */
    /* renamed from: ut3.a$a */
    public static final class a {

        /* renamed from: a */
        public static final AbstractC80857y f310010a = new C53188b();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: ut3.a$b */
    public static final class b implements InterfaceC88528r<AbstractC80857y> {
        @Override // zs3.InterfaceC88528r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC80857y get() {
            return a.f310010a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: ut3.a$c */
    public static final class c implements InterfaceC88528r<AbstractC80857y> {
        @Override // zs3.InterfaceC88528r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC80857y get() {
            return d.f310011a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: ut3.a$d */
    public static final class d {

        /* renamed from: a */
        public static final AbstractC80857y f310011a = new C53192f();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: ut3.a$e */
    public static final class e {

        /* renamed from: a */
        public static final AbstractC80857y f310012a = new C53193g();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: ut3.a$f */
    public static final class f implements InterfaceC88528r<AbstractC80857y> {
        @Override // zs3.InterfaceC88528r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC80857y get() {
            return e.f310012a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: ut3.a$g */
    public static final class g {

        /* renamed from: a */
        public static final AbstractC80857y f310013a = new C53201o();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: ut3.a$h */
    public static final class h implements InterfaceC88528r<AbstractC80857y> {
        @Override // zs3.InterfaceC88528r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC80857y get() {
            return g.f310013a;
        }
    }

    /* renamed from: a */
    public static AbstractC80857y m239497a() {
        return C74134a.m233754s(f310006b);
    }

    /* renamed from: b */
    public static AbstractC80857y m239498b(Executor executor) {
        return m239499c(executor, false, false);
    }

    /* renamed from: c */
    public static AbstractC80857y m239499c(Executor executor, boolean z14, boolean z15) {
        return C74134a.m233740e(executor, z14, z15);
    }

    /* renamed from: d */
    public static AbstractC80857y m239500d() {
        return C74134a.m233756u(f310007c);
    }

    /* renamed from: e */
    public static AbstractC80857y m239501e() {
        return C74134a.m233758w(f310005a);
    }

    /* renamed from: f */
    public static AbstractC80857y m239502f() {
        return f310008d;
    }
}
