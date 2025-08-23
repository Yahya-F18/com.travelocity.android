package p462o2;

import androidx.annotation.NonNull;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: CallbackToFutureAdapter.java */
/* renamed from: o2.c */
/* loaded from: classes.dex */
public final class C56829c {

    /* compiled from: CallbackToFutureAdapter.java */
    /* renamed from: o2.c$a */
    public static final class a<T> {

        /* renamed from: a */
        public Object f225138a;

        /* renamed from: b */
        public d<T> f225139b;

        /* renamed from: c */
        public C56830d<Void> f225140c = C56830d.m177256B();

        /* renamed from: d */
        public boolean f225141d;

        /* renamed from: a */
        public void m177248a() {
            this.f225138a = null;
            this.f225139b = null;
            this.f225140c.mo177236x(null);
        }

        /* renamed from: b */
        public boolean m177249b(T t14) {
            this.f225141d = true;
            d<T> dVar = this.f225139b;
            boolean z14 = dVar != null && dVar.m177254b(t14);
            if (z14) {
                m177251d();
            }
            return z14;
        }

        /* renamed from: c */
        public boolean m177250c() {
            this.f225141d = true;
            d<T> dVar = this.f225139b;
            boolean z14 = dVar != null && dVar.m177253a(true);
            if (z14) {
                m177251d();
            }
            return z14;
        }

        /* renamed from: d */
        public final void m177251d() {
            this.f225138a = null;
            this.f225139b = null;
            this.f225140c = null;
        }

        /* renamed from: e */
        public boolean m177252e(@NonNull Throwable th4) {
            this.f225141d = true;
            d<T> dVar = this.f225139b;
            boolean z14 = dVar != null && dVar.m177255c(th4);
            if (z14) {
                m177251d();
            }
            return z14;
        }

        public void finalize() {
            C56830d<Void> c56830d;
            d<T> dVar = this.f225139b;
            if (dVar != null && !dVar.isDone()) {
                dVar.m177255c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f225138a));
            }
            if (this.f225141d || (c56830d = this.f225140c) == null) {
                return;
            }
            c56830d.mo177236x(null);
        }
    }

    /* compiled from: CallbackToFutureAdapter.java */
    /* renamed from: o2.c$b */
    public static final class b extends Throwable {
        public b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* compiled from: CallbackToFutureAdapter.java */
    /* renamed from: o2.c$c */
    public interface c<T> {
        /* renamed from: a */
        Object mo65561a(@NonNull a<T> aVar) throws Exception;
    }

    /* compiled from: CallbackToFutureAdapter.java */
    /* renamed from: o2.c$d */
    public static final class d<T> implements InterfaceFutureC19207o<T> {

        /* renamed from: d */
        public final WeakReference<a<T>> f225142d;

        /* renamed from: e */
        public final AbstractC56827a<T> f225143e = new a();

        /* compiled from: CallbackToFutureAdapter.java */
        /* renamed from: o2.c$d$a */
        public class a extends AbstractC56827a<T> {
            public a() {
            }

            @Override // p462o2.AbstractC56827a
            /* renamed from: u */
            public String mo177233u() {
                a<T> aVar = d.this.f225142d.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f225138a + "]";
            }
        }

        public d(a<T> aVar) {
            this.f225142d = new WeakReference<>(aVar);
        }

        /* renamed from: a */
        public boolean m177253a(boolean z14) {
            return this.f225143e.cancel(z14);
        }

        @Override // com.google.common.util.concurrent.InterfaceFutureC19207o
        public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
            this.f225143e.addListener(runnable, executor);
        }

        /* renamed from: b */
        public boolean m177254b(T t14) {
            return this.f225143e.mo177236x(t14);
        }

        /* renamed from: c */
        public boolean m177255c(Throwable th4) {
            return this.f225143e.mo177237y(th4);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z14) {
            a<T> aVar = this.f225142d.get();
            boolean zCancel = this.f225143e.cancel(z14);
            if (zCancel && aVar != null) {
                aVar.m177248a();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            return this.f225143e.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f225143e.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f225143e.isDone();
        }

        public String toString() {
            return this.f225143e.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long j14, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f225143e.get(j14, timeUnit);
        }
    }

    @NonNull
    /* renamed from: a */
    public static <T> InterfaceFutureC19207o<T> m177247a(@NonNull c<T> cVar) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f225139b = dVar;
        aVar.f225138a = cVar.getClass();
        try {
            Object objMo65561a = cVar.mo65561a(aVar);
            if (objMo65561a == null) {
                return dVar;
            }
            aVar.f225138a = objMo65561a;
            return dVar;
        } catch (Exception e14) {
            dVar.m177255c(e14);
            return dVar;
        }
    }
}
