package androidx.media3.exoplayer.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4187f0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class Loader {

    /* renamed from: d */
    public static final C4456c f24798d = m21375g(false, -9223372036854775807L);

    /* renamed from: e */
    public static final C4456c f24799e = m21375g(true, -9223372036854775807L);

    /* renamed from: f */
    public static final C4456c f24800f;

    /* renamed from: g */
    public static final C4456c f24801g;

    /* renamed from: a */
    public final ExecutorService f24802a;

    /* renamed from: b */
    public HandlerC4457d<? extends InterfaceC4458e> f24803b;

    /* renamed from: c */
    public IOException f24804c;

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th4) {
            String str;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Unexpected ");
            sb4.append(th4.getClass().getSimpleName());
            if (th4.getMessage() != null) {
                str = ": " + th4.getMessage();
            } else {
                str = "";
            }
            sb4.append(str);
            super(sb4.toString(), th4);
        }
    }

    /* renamed from: androidx.media3.exoplayer.upstream.Loader$b */
    public interface InterfaceC4455b<T extends InterfaceC4458e> {
        /* renamed from: f */
        C4456c mo20502f(T t14, long j14, long j15, IOException iOException, int i14);

        /* renamed from: n */
        void mo20503n(T t14, long j14, long j15, boolean z14);

        /* renamed from: s */
        void mo20504s(T t14, long j14, long j15);
    }

    /* renamed from: androidx.media3.exoplayer.upstream.Loader$c */
    public static final class C4456c {

        /* renamed from: a */
        public final int f24805a;

        /* renamed from: b */
        public final long f24806b;

        /* renamed from: c */
        public boolean m21387c() {
            int i14 = this.f24805a;
            return i14 == 0 || i14 == 1;
        }

        public C4456c(int i14, long j14) {
            this.f24805a = i14;
            this.f24806b = j14;
        }
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: androidx.media3.exoplayer.upstream.Loader$d */
    public final class HandlerC4457d<T extends InterfaceC4458e> extends Handler implements Runnable {

        /* renamed from: d */
        public final int f24807d;

        /* renamed from: e */
        public final T f24808e;

        /* renamed from: f */
        public final long f24809f;

        /* renamed from: g */
        public InterfaceC4455b<T> f24810g;

        /* renamed from: h */
        public IOException f24811h;

        /* renamed from: i */
        public int f24812i;

        /* renamed from: j */
        public Thread f24813j;

        /* renamed from: k */
        public boolean f24814k;

        /* renamed from: l */
        public volatile boolean f24815l;

        public HandlerC4457d(Looper looper, T t14, InterfaceC4455b<T> interfaceC4455b, int i14, long j14) {
            super(looper);
            this.f24808e = t14;
            this.f24810g = interfaceC4455b;
            this.f24807d = i14;
            this.f24809f = j14;
        }

        /* renamed from: a */
        public void m21388a(boolean z14) {
            this.f24815l = z14;
            this.f24811h = null;
            if (hasMessages(0)) {
                this.f24814k = true;
                removeMessages(0);
                if (!z14) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f24814k = true;
                        this.f24808e.mo21263b();
                        Thread thread = this.f24813j;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
            if (z14) {
                m21390c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((InterfaceC4455b) C4176a.m19074e(this.f24810g)).mo20503n(this.f24808e, jElapsedRealtime, jElapsedRealtime - this.f24809f, true);
                this.f24810g = null;
            }
        }

        /* renamed from: b */
        public final void m21389b() {
            this.f24811h = null;
            Loader.this.f24802a.execute((Runnable) C4176a.m19074e(Loader.this.f24803b));
        }

        /* renamed from: c */
        public final void m21390c() {
            Loader.this.f24803b = null;
        }

        /* renamed from: d */
        public final long m21391d() {
            return Math.min((this.f24812i - 1) * 1000, 5000);
        }

        /* renamed from: e */
        public void m21392e(int i14) throws IOException {
            IOException iOException = this.f24811h;
            if (iOException != null && this.f24812i > i14) {
                throw iOException;
            }
        }

        /* renamed from: f */
        public void m21393f(long j14) {
            C4176a.m19076g(Loader.this.f24803b == null);
            Loader.this.f24803b = this;
            if (j14 > 0) {
                sendEmptyMessageDelayed(0, j14);
            } else {
                m21389b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f24815l) {
                return;
            }
            int i14 = message.what;
            if (i14 == 0) {
                m21389b();
                return;
            }
            if (i14 == 3) {
                throw ((Error) message.obj);
            }
            m21390c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j14 = jElapsedRealtime - this.f24809f;
            InterfaceC4455b interfaceC4455b = (InterfaceC4455b) C4176a.m19074e(this.f24810g);
            if (this.f24814k) {
                interfaceC4455b.mo20503n(this.f24808e, jElapsedRealtime, j14, false);
                return;
            }
            int i15 = message.what;
            if (i15 == 1) {
                try {
                    interfaceC4455b.mo20504s(this.f24808e, jElapsedRealtime, j14);
                    return;
                } catch (RuntimeException e14) {
                    C4203p.m19338d("LoadTask", "Unexpected exception handling load completed", e14);
                    Loader.this.f24804c = new UnexpectedLoaderException(e14);
                    return;
                }
            }
            if (i15 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f24811h = iOException;
            int i16 = this.f24812i + 1;
            this.f24812i = i16;
            C4456c c4456cMo20502f = interfaceC4455b.mo20502f(this.f24808e, jElapsedRealtime, j14, iOException, i16);
            if (c4456cMo20502f.f24805a == 3) {
                Loader.this.f24804c = this.f24811h;
            } else if (c4456cMo20502f.f24805a != 2) {
                if (c4456cMo20502f.f24805a == 1) {
                    this.f24812i = 1;
                }
                m21393f(c4456cMo20502f.f24806b != -9223372036854775807L ? c4456cMo20502f.f24806b : m21391d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z14;
            try {
                synchronized (this) {
                    z14 = this.f24814k;
                    this.f24813j = Thread.currentThread();
                }
                if (!z14) {
                    C4187f0.m19144a("load:" + this.f24808e.getClass().getSimpleName());
                    try {
                        this.f24808e.load();
                        C4187f0.m19146c();
                    } catch (Throwable th4) {
                        C4187f0.m19146c();
                        throw th4;
                    }
                }
                synchronized (this) {
                    this.f24813j = null;
                    Thread.interrupted();
                }
                if (this.f24815l) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e14) {
                if (this.f24815l) {
                    return;
                }
                obtainMessage(2, e14).sendToTarget();
            } catch (Error e15) {
                if (!this.f24815l) {
                    C4203p.m19338d("LoadTask", "Unexpected error loading stream", e15);
                    obtainMessage(3, e15).sendToTarget();
                }
                throw e15;
            } catch (Exception e16) {
                if (this.f24815l) {
                    return;
                }
                C4203p.m19338d("LoadTask", "Unexpected exception loading stream", e16);
                obtainMessage(2, new UnexpectedLoaderException(e16)).sendToTarget();
            } catch (OutOfMemoryError e17) {
                if (this.f24815l) {
                    return;
                }
                C4203p.m19338d("LoadTask", "OutOfMemory error loading stream", e17);
                obtainMessage(2, new UnexpectedLoaderException(e17)).sendToTarget();
            }
        }
    }

    /* renamed from: androidx.media3.exoplayer.upstream.Loader$e */
    public interface InterfaceC4458e {
        /* renamed from: b */
        void mo21263b();

        void load() throws IOException;
    }

    /* renamed from: androidx.media3.exoplayer.upstream.Loader$f */
    public interface InterfaceC4459f {
        /* renamed from: j */
        void mo21253j();
    }

    /* renamed from: androidx.media3.exoplayer.upstream.Loader$g */
    public static final class RunnableC4460g implements Runnable {

        /* renamed from: d */
        public final InterfaceC4459f f24817d;

        public RunnableC4460g(InterfaceC4459f interfaceC4459f) {
            this.f24817d = interfaceC4459f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f24817d.mo21253j();
        }
    }

    static {
        long j14 = -9223372036854775807L;
        f24800f = new C4456c(2, j14);
        f24801g = new C4456c(3, j14);
    }

    public Loader(String str) {
        this.f24802a = C4197k0.m19221S0("ExoPlayer:Loader:" + str);
    }

    /* renamed from: g */
    public static C4456c m21375g(boolean z14, long j14) {
        return new C4456c(z14 ? 1 : 0, j14);
    }

    /* renamed from: e */
    public void m21376e() {
        ((HandlerC4457d) C4176a.m19078i(this.f24803b)).m21388a(false);
    }

    /* renamed from: f */
    public void m21377f() {
        this.f24804c = null;
    }

    /* renamed from: h */
    public boolean m21378h() {
        return this.f24804c != null;
    }

    /* renamed from: i */
    public boolean m21379i() {
        return this.f24803b != null;
    }

    /* renamed from: j */
    public void m21380j() throws IOException {
        m21381k(Integer.MIN_VALUE);
    }

    /* renamed from: k */
    public void m21381k(int i14) throws IOException {
        IOException iOException = this.f24804c;
        if (iOException != null) {
            throw iOException;
        }
        HandlerC4457d<? extends InterfaceC4458e> handlerC4457d = this.f24803b;
        if (handlerC4457d != null) {
            if (i14 == Integer.MIN_VALUE) {
                i14 = handlerC4457d.f24807d;
            }
            handlerC4457d.m21392e(i14);
        }
    }

    /* renamed from: l */
    public void m21382l() {
        m21383m(null);
    }

    /* renamed from: m */
    public void m21383m(InterfaceC4459f interfaceC4459f) {
        HandlerC4457d<? extends InterfaceC4458e> handlerC4457d = this.f24803b;
        if (handlerC4457d != null) {
            handlerC4457d.m21388a(true);
        }
        if (interfaceC4459f != null) {
            this.f24802a.execute(new RunnableC4460g(interfaceC4459f));
        }
        this.f24802a.shutdown();
    }

    /* renamed from: n */
    public <T extends InterfaceC4458e> long m21384n(T t14, InterfaceC4455b<T> interfaceC4455b, int i14) {
        Looper looper = (Looper) C4176a.m19078i(Looper.myLooper());
        this.f24804c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC4457d(looper, t14, interfaceC4455b, i14, jElapsedRealtime).m21393f(0L);
        return jElapsedRealtime;
    }
}
