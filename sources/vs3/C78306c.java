package vs3;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import tt3.C74134a;
import ws3.AbstractC80857y;
import xs3.InterfaceC83962c;

/* compiled from: HandlerScheduler.java */
/* renamed from: vs3.c */
/* loaded from: classes11.dex */
public final class C78306c extends AbstractC80857y {

    /* renamed from: c */
    public final Handler f320764c;

    /* renamed from: d */
    public final boolean f320765d;

    /* compiled from: HandlerScheduler.java */
    /* renamed from: vs3.c$a */
    public static final class a extends AbstractC80857y.c {

        /* renamed from: d */
        public final Handler f320766d;

        /* renamed from: e */
        public final boolean f320767e;

        /* renamed from: f */
        public volatile boolean f320768f;

        public a(Handler handler, boolean z14) {
            this.f320766d = handler;
            this.f320767e = z14;
        }

        @Override // ws3.AbstractC80857y.c
        @SuppressLint({"NewApi"})
        /* renamed from: c */
        public InterfaceC83962c mo84793c(Runnable runnable, long j14, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f320768f) {
                return InterfaceC83962c.m264285i();
            }
            b bVar = new b(this.f320766d, C74134a.m233757v(runnable));
            Message messageObtain = Message.obtain(this.f320766d, bVar);
            messageObtain.obj = this;
            if (this.f320767e) {
                messageObtain.setAsynchronous(true);
            }
            this.f320766d.sendMessageDelayed(messageObtain, timeUnit.toMillis(j14));
            if (!this.f320768f) {
                return bVar;
            }
            this.f320766d.removeCallbacks(bVar);
            return InterfaceC83962c.m264285i();
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f320768f = true;
            this.f320766d.removeCallbacksAndMessages(this);
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f320768f;
        }
    }

    /* compiled from: HandlerScheduler.java */
    /* renamed from: vs3.c$b */
    public static final class b implements Runnable, InterfaceC83962c {

        /* renamed from: d */
        public final Handler f320769d;

        /* renamed from: e */
        public final Runnable f320770e;

        /* renamed from: f */
        public volatile boolean f320771f;

        public b(Handler handler, Runnable runnable) {
            this.f320769d = handler;
            this.f320770e = runnable;
        }

        @Override // xs3.InterfaceC83962c
        public void dispose() {
            this.f320769d.removeCallbacks(this);
            this.f320771f = true;
        }

        @Override // xs3.InterfaceC83962c
        public boolean isDisposed() {
            return this.f320771f;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f320770e.run();
            } catch (Throwable th4) {
                C74134a.m233755t(th4);
            }
        }
    }

    public C78306c(Handler handler, boolean z14) {
        this.f320764c = handler;
        this.f320765d = z14;
    }

    @Override // ws3.AbstractC80857y
    /* renamed from: c */
    public AbstractC80857y.c mo84788c() {
        return new a(this.f320764c, this.f320765d);
    }

    @Override // ws3.AbstractC80857y
    @SuppressLint({"NewApi"})
    /* renamed from: f */
    public InterfaceC83962c mo84789f(Runnable runnable, long j14, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        b bVar = new b(this.f320764c, C74134a.m233757v(runnable));
        Message messageObtain = Message.obtain(this.f320764c, bVar);
        if (this.f320765d) {
            messageObtain.setAsynchronous(true);
        }
        this.f320764c.sendMessageDelayed(messageObtain, timeUnit.toMillis(j14));
        return bVar;
    }
}
