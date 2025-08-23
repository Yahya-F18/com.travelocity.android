package kr3;

/* compiled from: Task.java */
/* renamed from: kr3.c0 */
/* loaded from: classes11.dex */
public abstract class AbstractRunnableC41590c0<T> implements Runnable {

    /* renamed from: d */
    public final a<T> f165322d;

    /* compiled from: Task.java */
    /* renamed from: kr3.c0$a */
    public interface a<T> {
        /* renamed from: a */
        void mo131085a(Throwable th4);

        /* renamed from: b */
        void mo131086b(T t14);
    }

    public AbstractRunnableC41590c0(a<T> aVar) {
        this.f165322d = aVar;
    }

    /* renamed from: a */
    public abstract T mo131061a() throws Exception;

    @Override // java.lang.Runnable
    public void run() {
        try {
            T tMo131061a = mo131061a();
            a<T> aVar = this.f165322d;
            if (aVar != null) {
                aVar.mo131086b(tMo131061a);
            }
        } catch (Exception e14) {
            a<T> aVar2 = this.f165322d;
            if (aVar2 != null) {
                aVar2.mo131085a(e14);
            }
        }
    }
}
