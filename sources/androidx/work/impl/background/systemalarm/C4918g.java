package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p011a9.InterfaceC0345b;
import p011a9.InterfaceExecutorC0344a;
import p567r8.C63820b0;
import p567r8.C63846o0;
import p567r8.C63848p0;
import p567r8.C63857u;
import p567r8.InterfaceC63827f;
import p567r8.InterfaceC63844n0;
import p731x8.WorkGenerationalId;
import p768y8.C84957f0;
import p768y8.C84977z;

/* compiled from: SystemAlarmDispatcher.java */
/* renamed from: androidx.work.impl.background.systemalarm.g */
/* loaded from: classes12.dex */
public class C4918g implements InterfaceC63827f {

    /* renamed from: o */
    public static final String f26948o = AbstractC4957v.m23600i("SystemAlarmDispatcher");

    /* renamed from: d */
    public final Context f26949d;

    /* renamed from: e */
    public final InterfaceC0345b f26950e;

    /* renamed from: f */
    public final C84957f0 f26951f;

    /* renamed from: g */
    public final C63857u f26952g;

    /* renamed from: h */
    public final C63848p0 f26953h;

    /* renamed from: i */
    public final C4913b f26954i;

    /* renamed from: j */
    public final List<Intent> f26955j;

    /* renamed from: k */
    public Intent f26956k;

    /* renamed from: l */
    public c f26957l;

    /* renamed from: m */
    public C63820b0 f26958m;

    /* renamed from: n */
    public final InterfaceC63844n0 f26959n;

    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.g$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executorMo954c;
            d dVar;
            synchronized (C4918g.this.f26955j) {
                C4918g c4918g = C4918g.this;
                c4918g.f26956k = c4918g.f26955j.get(0);
            }
            Intent intent = C4918g.this.f26956k;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = C4918g.this.f26956k.getIntExtra("KEY_START_ID", 0);
                AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
                String str = C4918g.f26948o;
                abstractC4957vM23598e.mo23601a(str, "Processing command " + C4918g.this.f26956k + ", " + intExtra);
                PowerManager.WakeLock wakeLockM267250b = C84977z.m267250b(C4918g.this.f26949d, action + " (" + intExtra + ")");
                try {
                    AbstractC4957v.m23598e().mo23601a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockM267250b);
                    wakeLockM267250b.acquire();
                    C4918g c4918g2 = C4918g.this;
                    c4918g2.f26954i.m23486o(c4918g2.f26956k, intExtra, c4918g2);
                    AbstractC4957v.m23598e().mo23601a(str, "Releasing operation wake lock (" + action + ") " + wakeLockM267250b);
                    wakeLockM267250b.release();
                    executorMo954c = C4918g.this.f26950e.mo954c();
                    dVar = new d(C4918g.this);
                } catch (Throwable th4) {
                    try {
                        AbstractC4957v abstractC4957vM23598e2 = AbstractC4957v.m23598e();
                        String str2 = C4918g.f26948o;
                        abstractC4957vM23598e2.mo23604d(str2, "Unexpected error in onHandleIntent", th4);
                        AbstractC4957v.m23598e().mo23601a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockM267250b);
                        wakeLockM267250b.release();
                        executorMo954c = C4918g.this.f26950e.mo954c();
                        dVar = new d(C4918g.this);
                    } catch (Throwable th5) {
                        AbstractC4957v.m23598e().mo23601a(C4918g.f26948o, "Releasing operation wake lock (" + action + ") " + wakeLockM267250b);
                        wakeLockM267250b.release();
                        C4918g.this.f26950e.mo954c().execute(new d(C4918g.this));
                        throw th5;
                    }
                }
                executorMo954c.execute(dVar);
            }
        }
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.g$b */
    public static class b implements Runnable {

        /* renamed from: d */
        public final C4918g f26961d;

        /* renamed from: e */
        public final Intent f26962e;

        /* renamed from: f */
        public final int f26963f;

        public b(@NonNull C4918g c4918g, @NonNull Intent intent, int i14) {
            this.f26961d = c4918g;
            this.f26962e = intent;
            this.f26963f = i14;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f26961d.m23497a(this.f26962e, this.f26963f);
        }
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.g$c */
    public interface c {
        /* renamed from: b */
        void mo23463b();
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.g$d */
    public static class d implements Runnable {

        /* renamed from: d */
        public final C4918g f26964d;

        public d(@NonNull C4918g c4918g) {
            this.f26964d = c4918g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f26964d.m23499c();
        }
    }

    public C4918g(@NonNull Context context) {
        this(context, null, null, null);
    }

    /* renamed from: a */
    public boolean m23497a(@NonNull Intent intent, int i14) {
        AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
        String str = f26948o;
        abstractC4957vM23598e.mo23601a(str, "Adding command " + intent + " (" + i14 + ")");
        m23498b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            AbstractC4957v.m23598e().mo23608k(str, "Unknown command. Ignoring");
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && m23505j("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i14);
        synchronized (this.f26955j) {
            try {
                boolean zIsEmpty = this.f26955j.isEmpty();
                this.f26955j.add(intent);
                if (zIsEmpty) {
                    m23507l();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final void m23498b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    /* renamed from: c */
    public void m23499c() {
        AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
        String str = f26948o;
        abstractC4957vM23598e.mo23601a(str, "Checking if commands are complete.");
        m23498b();
        synchronized (this.f26955j) {
            try {
                if (this.f26956k != null) {
                    AbstractC4957v.m23598e().mo23601a(str, "Removing command " + this.f26956k);
                    if (!this.f26955j.remove(0).equals(this.f26956k)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f26956k = null;
                }
                InterfaceExecutorC0344a interfaceExecutorC0344aMo955d = this.f26950e.mo955d();
                if (!this.f26954i.m23485n() && this.f26955j.isEmpty() && !interfaceExecutorC0344aMo955d.mo951J()) {
                    AbstractC4957v.m23598e().mo23601a(str, "No more commands & intents.");
                    c cVar = this.f26957l;
                    if (cVar != null) {
                        cVar.mo23463b();
                    }
                } else if (!this.f26955j.isEmpty()) {
                    m23507l();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: d */
    public C63857u m23500d() {
        return this.f26952g;
    }

    @Override // p567r8.InterfaceC63827f
    /* renamed from: e */
    public void mo23478e(@NonNull WorkGenerationalId workGenerationalId, boolean z14) {
        this.f26950e.mo954c().execute(new b(this, C4913b.m23472c(this.f26949d, workGenerationalId, z14), 0));
    }

    /* renamed from: f */
    public InterfaceC0345b m23501f() {
        return this.f26950e;
    }

    /* renamed from: g */
    public C63848p0 m23502g() {
        return this.f26953h;
    }

    /* renamed from: h */
    public C84957f0 m23503h() {
        return this.f26951f;
    }

    /* renamed from: i */
    public InterfaceC63844n0 m23504i() {
        return this.f26959n;
    }

    /* renamed from: j */
    public final boolean m23505j(@NonNull String str) {
        m23498b();
        synchronized (this.f26955j) {
            try {
                Iterator<Intent> it = this.f26955j.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: k */
    public void m23506k() {
        AbstractC4957v.m23598e().mo23601a(f26948o, "Destroying SystemAlarmDispatcher");
        this.f26952g.m198639m(this);
        this.f26957l = null;
    }

    /* renamed from: l */
    public final void m23507l() {
        m23498b();
        PowerManager.WakeLock wakeLockM267250b = C84977z.m267250b(this.f26949d, "ProcessCommand");
        try {
            wakeLockM267250b.acquire();
            this.f26953h.m198615z().m953b(new a());
        } finally {
            wakeLockM267250b.release();
        }
    }

    /* renamed from: m */
    public void m23508m(@NonNull c cVar) {
        if (this.f26957l != null) {
            AbstractC4957v.m23598e().mo23603c(f26948o, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.f26957l = cVar;
        }
    }

    public C4918g(@NonNull Context context, C63857u c63857u, C63848p0 c63848p0, InterfaceC63844n0 interfaceC63844n0) {
        Context applicationContext = context.getApplicationContext();
        this.f26949d = applicationContext;
        this.f26958m = new C63820b0();
        c63848p0 = c63848p0 == null ? C63848p0.m198601t(context) : c63848p0;
        this.f26953h = c63848p0;
        this.f26954i = new C4913b(applicationContext, c63848p0.m198609r().getClock(), this.f26958m);
        this.f26951f = new C84957f0(c63848p0.m198609r().getRunnableScheduler());
        c63857u = c63857u == null ? c63848p0.m198611v() : c63857u;
        this.f26952g = c63857u;
        InterfaceC0345b interfaceC0345bM198615z = c63848p0.m198615z();
        this.f26950e = interfaceC0345bM198615z;
        this.f26959n = interfaceC63844n0 == null ? new C63846o0(c63857u, interfaceC0345bM198615z) : interfaceC63844n0;
        c63857u.m198632e(this);
        this.f26955j = new ArrayList();
        this.f26956k = null;
    }
}
