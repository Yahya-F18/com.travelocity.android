package com.quantummetric.instrument.internal;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Looper;
import android.os.Process;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.q */
/* loaded from: classes11.dex */
public final class C20041q {

    /* renamed from: a */
    private final C19985cy f67994a;

    /* renamed from: b */
    private a f67995b;

    /* renamed from: c */
    private ActivityManager f67996c;

    /* renamed from: d */
    private volatile int f67997d;

    /* renamed from: com.quantummetric.instrument.internal.q$a */
    public static class a extends Thread {

        /* renamed from: a */
        private final C19985cy f67998a;

        /* renamed from: d */
        private boolean f68001d;

        /* renamed from: e */
        private boolean f68002e;

        /* renamed from: f */
        private long f68003f;

        /* renamed from: g */
        private int f68004g;

        /* renamed from: h */
        private boolean f68005h;

        /* renamed from: k */
        private final C20041q f68008k;

        /* renamed from: b */
        private volatile long f67999b = -1;

        /* renamed from: c */
        private volatile boolean f68000c = false;

        /* renamed from: i */
        private int f68006i = 0;

        /* renamed from: j */
        private final AnonymousClass1 f68007j = new Runnable() { // from class: com.quantummetric.instrument.internal.q.a.1
            @Override // java.lang.Runnable
            public final void run() {
                a.this.f67999b = System.currentTimeMillis();
            }
        };

        /* JADX WARN: Type inference failed for: r0v2, types: [com.quantummetric.instrument.internal.q$a$1] */
        public a(C19973cm c19973cm, C20041q c20041q, C19985cy c19985cy) {
            this.f68004g = 3;
            this.f68005h = true;
            this.f68008k = c20041q;
            this.f67998a = c19985cy;
            JSONObject jSONObjectOptJSONObject = c19973cm.optJSONObject("fui");
            if (jSONObjectOptJSONObject != null) {
                this.f68004g = jSONObjectOptJSONObject.optInt("interval_sec", this.f68004g);
                this.f68005h = jSONObjectOptJSONObject.optBoolean(CommunicationCenterScreenKt.MAIN_DESTINATION, this.f68005h);
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() throws InterruptedException {
            boolean z14;
            super.run();
            try {
                int iHashCode = hashCode();
                this.f68006i = iHashCode;
                this.f68008k.f67997d = iHashCode;
                if (this.f68004g < 2) {
                    this.f68000c = true;
                }
                long j14 = 0;
                while (!C20014dz.m57169b() && !this.f68000c && this.f68008k.f67997d == this.f68006i) {
                    C19911ag.m56200c(this.f68007j);
                    if (this.f68003f == 0) {
                        z14 = false;
                    } else if (this.f68002e || System.currentTimeMillis() - this.f68003f >= ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY) {
                        this.f68003f = 0L;
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (this.f68008k.f67996c != null) {
                        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = this.f68008k.f67996c.getProcessesInErrorState();
                        if (processesInErrorState != null) {
                            for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                                if (processErrorStateInfo.condition == 2 && processErrorStateInfo.pid == Process.myPid()) {
                                    boolean z15 = Debug.isDebuggerConnected() || Debug.waitingForDebugger();
                                    if (!this.f68002e && !z15) {
                                        this.f68002e = true;
                                        C20012dx.m57161a(-52, processErrorStateInfo.tag, null, new C19991dc[0]);
                                    }
                                }
                            }
                            this.f68002e = false;
                        } else {
                            this.f68002e = false;
                        }
                    }
                    if (j14 != 0) {
                        Thread.sleep((!z14 ? this.f68004g : 1) * 1000);
                    }
                    if (this.f67999b == j14) {
                        boolean z16 = Debug.isDebuggerConnected() || Debug.waitingForDebugger();
                        if (!this.f68001d && !z14 && !z16) {
                            this.f68003f = System.currentTimeMillis();
                            C20012dx.m57161a(-19, this.f68005h ? C20020ed.m57200a(Looper.getMainLooper().getThread().getStackTrace()) : "", null, new C19991dc[0]);
                            if (this.f67998a.m56816b()) {
                                this.f67998a.m56819e().f67712a.m57362a();
                            }
                            this.f68001d = true;
                        }
                    } else {
                        this.f68001d = false;
                    }
                    j14 = this.f67999b;
                }
            } catch (Exception unused) {
            }
        }
    }

    public C20041q(C19985cy c19985cy) {
        this.f67994a = c19985cy;
        try {
            this.f67996c = (ActivityManager) c19985cy.m56826l().getSystemService("activity");
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public final void m57404b() {
        a aVar = this.f67995b;
        if (aVar != null) {
            aVar.f68000c = true;
        }
        if (this.f67994a.m56817c()) {
            a aVar2 = new a(this.f67994a.m56820f(), this, this.f67994a);
            this.f67995b = aVar2;
            aVar2.start();
        }
    }

    /* renamed from: a */
    public final void m57403a() {
        a aVar = this.f67995b;
        if (aVar != null) {
            aVar.f68000c = true;
        }
    }
}
