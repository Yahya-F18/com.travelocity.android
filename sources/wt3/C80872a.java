package wt3;

import java.util.concurrent.Callable;
import js3.AbstractC37964d;
import rs3.C65941b;
import rs3.C65942c;
import rs3.C65943d;
import rs3.C65949j;
import rs3.C65950k;
import ts3.C74126a;

/* compiled from: Schedulers.java */
/* renamed from: wt3.a */
/* loaded from: classes11.dex */
public final class C80872a {

    /* renamed from: a */
    public static final AbstractC37964d f334085a = C74126a.m233710g(new h());

    /* renamed from: b */
    public static final AbstractC37964d f334086b = C74126a.m233707d(new b());

    /* renamed from: c */
    public static final AbstractC37964d f334087c = C74126a.m233708e(new c());

    /* renamed from: d */
    public static final AbstractC37964d f334088d = C65950k.m206993d();

    /* renamed from: e */
    public static final AbstractC37964d f334089e = C74126a.m233709f(new f());

    /* compiled from: Schedulers.java */
    /* renamed from: wt3.a$a */
    public static final class a {

        /* renamed from: a */
        public static final AbstractC37964d f334090a = new C65941b();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: wt3.a$b */
    public static final class b implements Callable<AbstractC37964d> {
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC37964d call() throws Exception {
            return a.f334090a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: wt3.a$c */
    public static final class c implements Callable<AbstractC37964d> {
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC37964d call() throws Exception {
            return d.f334091a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: wt3.a$d */
    public static final class d {

        /* renamed from: a */
        public static final AbstractC37964d f334091a = new C65942c();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: wt3.a$e */
    public static final class e {

        /* renamed from: a */
        public static final AbstractC37964d f334092a = new C65943d();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: wt3.a$f */
    public static final class f implements Callable<AbstractC37964d> {
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC37964d call() throws Exception {
            return e.f334092a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: wt3.a$g */
    public static final class g {

        /* renamed from: a */
        public static final AbstractC37964d f334093a = new C65949j();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: wt3.a$h */
    public static final class h implements Callable<AbstractC37964d> {
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC37964d call() throws Exception {
            return g.f334093a;
        }
    }

    /* renamed from: a */
    public static AbstractC37964d m255880a() {
        return C74126a.m233715l(f334087c);
    }
}
