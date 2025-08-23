package com.quantummetric.instrument.internal;

import com.quantummetric.instrument.internal.RunnableC19976cp;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.co */
/* loaded from: classes11.dex */
public final class C19975co {

    /* renamed from: a */
    private final C19985cy f67165a;

    /* renamed from: b */
    private boolean f67166b;

    /* renamed from: d */
    private Timer f67168d;

    /* renamed from: c */
    private int f67167c = 10;

    /* renamed from: e */
    private final InterfaceC20018eb<RunnableC19976cp.a> f67169e = new InterfaceC20018eb<RunnableC19976cp.a>() { // from class: com.quantummetric.instrument.internal.co.1
        @Override // com.quantummetric.instrument.internal.InterfaceC20018eb
        /* renamed from: a */
        public final /* synthetic */ void mo56291a(RunnableC19976cp.a aVar) {
            RunnableC19976cp.a aVar2 = aVar;
            if (aVar2 != null) {
                try {
                    if (C20020ed.m57232b(aVar2.f67181b) || C20014dz.m57169b() || !C19975co.this.f67165a.m56817c()) {
                        return;
                    }
                    if (C19975co.this.f67165a.m56820f().toString().equals(new JSONObject(aVar2.f67181b).toString())) {
                        return;
                    }
                    C19975co.m56675b(C19975co.this);
                } catch (Exception unused) {
                }
            }
        }
    };

    public C19975co(C19985cy c19985cy) {
        this.f67165a = c19985cy;
    }

    /* renamed from: b */
    public static /* synthetic */ void m56675b(C19975co c19975co) {
        if (c19975co.f67165a.m56816b()) {
            c19975co.f67165a.m56819e().m57143a(true);
        }
    }

    /* renamed from: a */
    public final void m56678a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f67166b = jSONObject.optBoolean("enabled", this.f67166b);
            this.f67167c = jSONObject.optInt("interval_sec", this.f67167c);
        } else {
            this.f67166b = false;
        }
        if (this.f67166b) {
            Timer timer = this.f67168d;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = new Timer();
            this.f67168d = timer2;
            long j14 = this.f67167c * 1000;
            timer2.schedule(new TimerTask() { // from class: com.quantummetric.instrument.internal.co.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        if (C19975co.this.f67166b && !C19994df.f67412t && C19975co.this.f67165a.m56817c()) {
                            if (C20014dz.m57169b()) {
                                return;
                            }
                            new RunnableC19976cp(C19975co.this.f67165a.m56819e().m57151g(), C19975co.this.f67169e).m56682a().m56687b();
                            return;
                        }
                        cancel();
                    } catch (Exception unused) {
                    }
                }
            }, j14, j14);
        }
    }
}
