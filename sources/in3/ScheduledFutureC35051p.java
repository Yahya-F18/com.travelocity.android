package in3;

import android.annotation.SuppressLint;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p462o2.AbstractC56827a;

/* compiled from: DelegatingScheduledFuture.java */
@SuppressLint({"RestrictedApi"})
/* renamed from: in3.p */
/* loaded from: classes10.dex */
public class ScheduledFutureC35051p<V> extends AbstractC56827a<V> implements ScheduledFuture<V> {

    /* renamed from: k */
    public final ScheduledFuture<?> f133590k;

    /* compiled from: DelegatingScheduledFuture.java */
    /* renamed from: in3.p$a */
    public class a implements b<V> {
        public a() {
        }

        @Override // in3.ScheduledFutureC35051p.b
        /* renamed from: a */
        public void mo104726a(Throwable th4) {
            ScheduledFutureC35051p.this.mo177237y(th4);
        }

        @Override // in3.ScheduledFutureC35051p.b
        public void set(V v14) {
            ScheduledFutureC35051p.this.mo177236x(v14);
        }
    }

    /* compiled from: DelegatingScheduledFuture.java */
    /* renamed from: in3.p$b */
    public interface b<T> {
        /* renamed from: a */
        void mo104726a(Throwable th4);

        void set(T t14);
    }

    /* compiled from: DelegatingScheduledFuture.java */
    /* renamed from: in3.p$c */
    public interface c<T> {
        /* renamed from: a */
        ScheduledFuture<?> mo104709a(b<T> bVar);
    }

    public ScheduledFutureC35051p(c<V> cVar) {
        this.f133590k = cVar.mo104709a(new a());
    }

    @Override // java.lang.Comparable
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        return this.f133590k.compareTo(delayed);
    }

    @Override // p462o2.AbstractC56827a
    /* renamed from: b */
    public void mo104725b() {
        this.f133590k.cancel(m177228A());
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.f133590k.getDelay(timeUnit);
    }
}
