package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import java.lang.ref.WeakReference;

/* compiled from: SnackbarManager.java */
/* renamed from: com.google.android.material.snackbar.a */
/* loaded from: classes10.dex */
public class C19036a {

    /* renamed from: e */
    public static C19036a f62790e;

    /* renamed from: a */
    @NonNull
    public final Object f62791a = new Object();

    /* renamed from: b */
    @NonNull
    public final Handler f62792b = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: c */
    public c f62793c;

    /* renamed from: d */
    public c f62794d;

    /* compiled from: SnackbarManager.java */
    /* renamed from: com.google.android.material.snackbar.a$a */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (message.what != 0) {
                return false;
            }
            C19036a.this.m51588d((c) message.obj);
            return true;
        }
    }

    /* compiled from: SnackbarManager.java */
    /* renamed from: com.google.android.material.snackbar.a$b */
    public interface b {
        /* renamed from: a */
        void mo51563a();

        /* renamed from: b */
        void mo51564b(int i14);
    }

    /* compiled from: SnackbarManager.java */
    /* renamed from: com.google.android.material.snackbar.a$c */
    public static class c {

        /* renamed from: a */
        @NonNull
        public final WeakReference<b> f62796a;

        /* renamed from: b */
        public int f62797b;

        /* renamed from: c */
        public boolean f62798c;

        public c(int i14, b bVar) {
            this.f62796a = new WeakReference<>(bVar);
            this.f62797b = i14;
        }

        /* renamed from: a */
        public boolean m51599a(b bVar) {
            return bVar != null && this.f62796a.get() == bVar;
        }
    }

    /* renamed from: c */
    public static C19036a m51585c() {
        if (f62790e == null) {
            f62790e = new C19036a();
        }
        return f62790e;
    }

    /* renamed from: a */
    public final boolean m51586a(@NonNull c cVar, int i14) {
        b bVar = cVar.f62796a.get();
        if (bVar == null) {
            return false;
        }
        this.f62792b.removeCallbacksAndMessages(cVar);
        bVar.mo51564b(i14);
        return true;
    }

    /* renamed from: b */
    public void m51587b(b bVar, int i14) {
        synchronized (this.f62791a) {
            try {
                if (m51590f(bVar)) {
                    m51586a(this.f62793c, i14);
                } else if (m51591g(bVar)) {
                    m51586a(this.f62794d, i14);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: d */
    public void m51588d(@NonNull c cVar) {
        synchronized (this.f62791a) {
            try {
                if (this.f62793c == cVar || this.f62794d == cVar) {
                    m51586a(cVar, 2);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: e */
    public boolean m51589e(b bVar) {
        boolean z14;
        synchronized (this.f62791a) {
            try {
                z14 = m51590f(bVar) || m51591g(bVar);
            } finally {
            }
        }
        return z14;
    }

    /* renamed from: f */
    public final boolean m51590f(b bVar) {
        c cVar = this.f62793c;
        return cVar != null && cVar.m51599a(bVar);
    }

    /* renamed from: g */
    public final boolean m51591g(b bVar) {
        c cVar = this.f62794d;
        return cVar != null && cVar.m51599a(bVar);
    }

    /* renamed from: h */
    public void m51592h(b bVar) {
        synchronized (this.f62791a) {
            try {
                if (m51590f(bVar)) {
                    this.f62793c = null;
                    if (this.f62794d != null) {
                        m51598n();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: i */
    public void m51593i(b bVar) {
        synchronized (this.f62791a) {
            try {
                if (m51590f(bVar)) {
                    m51596l(this.f62793c);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: j */
    public void m51594j(b bVar) {
        synchronized (this.f62791a) {
            try {
                if (m51590f(bVar)) {
                    c cVar = this.f62793c;
                    if (!cVar.f62798c) {
                        cVar.f62798c = true;
                        this.f62792b.removeCallbacksAndMessages(cVar);
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: k */
    public void m51595k(b bVar) {
        synchronized (this.f62791a) {
            try {
                if (m51590f(bVar)) {
                    c cVar = this.f62793c;
                    if (cVar.f62798c) {
                        cVar.f62798c = false;
                        m51596l(cVar);
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: l */
    public final void m51596l(@NonNull c cVar) {
        int i14 = cVar.f62797b;
        if (i14 == -2) {
            return;
        }
        if (i14 <= 0) {
            i14 = i14 == -1 ? ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED : 2750;
        }
        this.f62792b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f62792b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i14);
    }

    /* renamed from: m */
    public void m51597m(int i14, b bVar) {
        synchronized (this.f62791a) {
            try {
                if (m51590f(bVar)) {
                    c cVar = this.f62793c;
                    cVar.f62797b = i14;
                    this.f62792b.removeCallbacksAndMessages(cVar);
                    m51596l(this.f62793c);
                    return;
                }
                if (m51591g(bVar)) {
                    this.f62794d.f62797b = i14;
                } else {
                    this.f62794d = new c(i14, bVar);
                }
                c cVar2 = this.f62793c;
                if (cVar2 == null || !m51586a(cVar2, 4)) {
                    this.f62793c = null;
                    m51598n();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: n */
    public final void m51598n() {
        c cVar = this.f62794d;
        if (cVar != null) {
            this.f62793c = cVar;
            this.f62794d = null;
            b bVar = cVar.f62796a.get();
            if (bVar != null) {
                bVar.mo51563a();
            } else {
                this.f62793c = null;
            }
        }
    }
}
