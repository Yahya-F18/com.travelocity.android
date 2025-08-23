package os3;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.Comparator;
import java.util.concurrent.Callable;
import ms3.InterfaceC53123a;
import ms3.InterfaceC53125c;
import ms3.InterfaceC53126d;
import ms3.InterfaceC53127e;
import ms3.InterfaceC53128f;
import rx3.InterfaceC66732c;
import ts3.C74126a;

/* compiled from: Functions.java */
/* renamed from: os3.a */
/* loaded from: classes11.dex */
public final class C58327a {

    /* renamed from: a */
    public static final InterfaceC53126d<Object, Object> f232110a = new g();

    /* renamed from: b */
    public static final Runnable f232111b = new d();

    /* renamed from: c */
    public static final InterfaceC53123a f232112c = new a();

    /* renamed from: d */
    public static final InterfaceC53125c<Object> f232113d = new b();

    /* renamed from: e */
    public static final InterfaceC53125c<Throwable> f232114e = new e();

    /* renamed from: f */
    public static final InterfaceC53125c<Throwable> f232115f = new k();

    /* renamed from: g */
    public static final InterfaceC53127e f232116g = new c();

    /* renamed from: h */
    public static final InterfaceC53128f<Object> f232117h = new l();

    /* renamed from: i */
    public static final InterfaceC53128f<Object> f232118i = new f();

    /* renamed from: j */
    public static final Callable<Object> f232119j = new j();

    /* renamed from: k */
    public static final Comparator<Object> f232120k = new i();

    /* renamed from: l */
    public static final InterfaceC53125c<InterfaceC66732c> f232121l = new h();

    /* compiled from: Functions.java */
    /* renamed from: os3.a$c */
    public static final class c implements InterfaceC53127e {
    }

    /* compiled from: Functions.java */
    /* renamed from: os3.a$e */
    public static final class e implements InterfaceC53125c<Throwable> {
        @Override // ms3.InterfaceC53125c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th4) {
            C74126a.m233714k(th4);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: os3.a$f */
    public static final class f implements InterfaceC53128f<Object> {
    }

    /* compiled from: Functions.java */
    /* renamed from: os3.a$h */
    public static final class h implements InterfaceC53125c<InterfaceC66732c> {
        @Override // ms3.InterfaceC53125c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(InterfaceC66732c interfaceC66732c) throws Exception {
            interfaceC66732c.request(Long.MAX_VALUE);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: os3.a$i */
    public static final class i implements Comparator<Object> {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: os3.a$j */
    public static final class j implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: os3.a$k */
    public static final class k implements InterfaceC53125c<Throwable> {
        @Override // ms3.InterfaceC53125c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th4) {
            C74126a.m233714k(new OnErrorNotImplementedException(th4));
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: os3.a$l */
    public static final class l implements InterfaceC53128f<Object> {
    }

    /* compiled from: Functions.java */
    /* renamed from: os3.a$a */
    public static final class a implements InterfaceC53123a {
        public String toString() {
            return "EmptyAction";
        }

        @Override // ms3.InterfaceC53123a
        public void run() {
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: os3.a$d */
    public static final class d implements Runnable {
        public String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: os3.a$b */
    public static final class b implements InterfaceC53125c<Object> {
        public String toString() {
            return "EmptyConsumer";
        }

        @Override // ms3.InterfaceC53125c
        public void accept(Object obj) {
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: os3.a$g */
    public static final class g implements InterfaceC53126d<Object, Object> {
        public String toString() {
            return "IdentityFunction";
        }

        @Override // ms3.InterfaceC53126d
        public Object apply(Object obj) {
            return obj;
        }
    }
}
