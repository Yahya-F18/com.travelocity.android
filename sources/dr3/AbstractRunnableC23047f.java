package dr3;

/* compiled from: NamedRunnable.java */
/* renamed from: dr3.f */
/* loaded from: classes11.dex */
public abstract class AbstractRunnableC23047f implements Runnable {

    /* renamed from: d */
    public final String f79887d;

    public AbstractRunnableC23047f(String str, Object... objArr) {
        this.f79887d = String.format(str, objArr);
    }

    /* renamed from: a */
    public abstract void mo67524a();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f79887d);
        try {
            mo67524a();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
