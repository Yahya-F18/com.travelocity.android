package p768y8;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p011a9.InterfaceExecutorC0344a;

/* compiled from: SerialExecutorImpl.java */
/* renamed from: y8.u */
/* loaded from: classes12.dex */
public class C84972u implements InterfaceExecutorC0344a {

    /* renamed from: e */
    public final Executor f349921e;

    /* renamed from: f */
    public Runnable f349922f;

    /* renamed from: d */
    public final ArrayDeque<a> f349920d = new ArrayDeque<>();

    /* renamed from: g */
    public final Object f349923g = new Object();

    /* compiled from: SerialExecutorImpl.java */
    /* renamed from: y8.u$a */
    public static class a implements Runnable {

        /* renamed from: d */
        public final C84972u f349924d;

        /* renamed from: e */
        public final Runnable f349925e;

        public a(@NonNull C84972u c84972u, @NonNull Runnable runnable) {
            this.f349924d = c84972u;
            this.f349925e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f349925e.run();
                synchronized (this.f349924d.f349923g) {
                    this.f349924d.m267244a();
                }
            } catch (Throwable th4) {
                synchronized (this.f349924d.f349923g) {
                    this.f349924d.m267244a();
                    throw th4;
                }
            }
        }
    }

    public C84972u(@NonNull Executor executor) {
        this.f349921e = executor;
    }

    @Override // p011a9.InterfaceExecutorC0344a
    /* renamed from: J */
    public boolean mo951J() {
        boolean z14;
        synchronized (this.f349923g) {
            z14 = !this.f349920d.isEmpty();
        }
        return z14;
    }

    /* renamed from: a */
    public void m267244a() {
        a aVarPoll = this.f349920d.poll();
        this.f349922f = aVarPoll;
        if (aVarPoll != null) {
            this.f349921e.execute(aVarPoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        synchronized (this.f349923g) {
            try {
                this.f349920d.add(new a(this, runnable));
                if (this.f349922f == null) {
                    m267244a();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
