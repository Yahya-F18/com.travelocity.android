package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.view.ServiceC4082c0;
import androidx.work.AbstractC4957v;
import androidx.work.impl.background.systemalarm.C4918g;
import p768y8.C84977z;

/* loaded from: classes12.dex */
public class SystemAlarmService extends ServiceC4082c0 implements C4918g.c {

    /* renamed from: g */
    public static final String f26915g = AbstractC4957v.m23600i("SystemAlarmService");

    /* renamed from: e */
    public C4918g f26916e;

    /* renamed from: f */
    public boolean f26917f;

    @Override // androidx.work.impl.background.systemalarm.C4918g.c
    /* renamed from: b */
    public void mo23463b() {
        this.f26917f = true;
        AbstractC4957v.m23598e().mo23601a(f26915g, "All commands completed in dispatcher");
        C84977z.m267249a();
        stopSelf();
    }

    /* renamed from: e */
    public final void m23464e() {
        C4918g c4918g = new C4918g(this);
        this.f26916e = c4918g;
        c4918g.m23508m(this);
    }

    @Override // androidx.view.ServiceC4082c0, android.app.Service
    public void onCreate() {
        super.onCreate();
        m23464e();
        this.f26917f = false;
    }

    @Override // androidx.view.ServiceC4082c0, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f26917f = true;
        this.f26916e.m23506k();
    }

    @Override // androidx.view.ServiceC4082c0, android.app.Service
    public int onStartCommand(Intent intent, int i14, int i15) {
        super.onStartCommand(intent, i14, i15);
        if (this.f26917f) {
            AbstractC4957v.m23598e().mo23605f(f26915g, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.f26916e.m23506k();
            m23464e();
            this.f26917f = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f26916e.m23497a(intent, i15);
        return 3;
    }
}
