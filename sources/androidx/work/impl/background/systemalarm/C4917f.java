package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.impl.background.systemalarm.C4918g;
import androidx.work.impl.constraints.trackers.C4934m;
import java.util.concurrent.Executor;
import p567r8.C63818a0;
import p635u8.AbstractC75055b;
import p635u8.C75058e;
import p635u8.C75059f;
import p635u8.InterfaceC75057d;
import p731x8.C81815u;
import p731x8.WorkGenerationalId;
import p768y8.C84957f0;
import p768y8.C84977z;
import xv3.AbstractC84087k0;
import xv3.InterfaceC84046b2;

/* compiled from: DelayMetCommandHandler.java */
/* renamed from: androidx.work.impl.background.systemalarm.f */
/* loaded from: classes12.dex */
public class C4917f implements InterfaceC75057d, C84957f0.a {

    /* renamed from: r */
    public static final String f26933r = AbstractC4957v.m23600i("DelayMetCommandHandler");

    /* renamed from: d */
    public final Context f26934d;

    /* renamed from: e */
    public final int f26935e;

    /* renamed from: f */
    public final WorkGenerationalId f26936f;

    /* renamed from: g */
    public final C4918g f26937g;

    /* renamed from: h */
    public final C75058e f26938h;

    /* renamed from: i */
    public final Object f26939i;

    /* renamed from: j */
    public int f26940j;

    /* renamed from: k */
    public final Executor f26941k;

    /* renamed from: l */
    public final Executor f26942l;

    /* renamed from: m */
    public PowerManager.WakeLock f26943m;

    /* renamed from: n */
    public boolean f26944n;

    /* renamed from: o */
    public final C63818a0 f26945o;

    /* renamed from: p */
    public final AbstractC84087k0 f26946p;

    /* renamed from: q */
    public volatile InterfaceC84046b2 f26947q;

    public C4917f(@NonNull Context context, int i14, @NonNull C4918g c4918g, @NonNull C63818a0 c63818a0) {
        this.f26934d = context;
        this.f26935e = i14;
        this.f26937g = c4918g;
        this.f26936f = c63818a0.getId();
        this.f26945o = c63818a0;
        C4934m c4934mM198613x = c4918g.m23502g().m198613x();
        this.f26941k = c4918g.m23501f().mo955d();
        this.f26942l = c4918g.m23501f().mo954c();
        this.f26946p = c4918g.m23501f().mo952a();
        this.f26938h = new C75058e(c4934mM198613x);
        this.f26944n = false;
        this.f26940j = 0;
        this.f26939i = new Object();
    }

    @Override // p768y8.C84957f0.a
    /* renamed from: a */
    public void mo23490a(@NonNull WorkGenerationalId c81807m) {
        AbstractC4957v.m23598e().mo23601a(f26933r, "Exceeded time limits on execution for " + c81807m);
        this.f26941k.execute(new RunnableC4915d(this));
    }

    @Override // p635u8.InterfaceC75057d
    /* renamed from: b */
    public void mo23491b(@NonNull C81815u c81815u, @NonNull AbstractC75055b abstractC75055b) {
        if (abstractC75055b instanceof AbstractC75055b.a) {
            this.f26941k.execute(new RunnableC4916e(this));
        } else {
            this.f26941k.execute(new RunnableC4915d(this));
        }
    }

    /* renamed from: e */
    public final void m23492e() {
        synchronized (this.f26939i) {
            try {
                if (this.f26947q != null) {
                    this.f26947q.mo264434d(null);
                }
                this.f26937g.m23503h().m267213b(this.f26936f);
                PowerManager.WakeLock wakeLock = this.f26943m;
                if (wakeLock != null && wakeLock.isHeld()) {
                    AbstractC4957v.m23598e().mo23601a(f26933r, "Releasing wakelock " + this.f26943m + "for WorkSpec " + this.f26936f);
                    this.f26943m.release();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: f */
    public void m23493f() {
        String strM259124b = this.f26936f.getWorkSpecId();
        this.f26943m = C84977z.m267250b(this.f26934d, strM259124b + " (" + this.f26935e + ")");
        AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
        String str = f26933r;
        abstractC4957vM23598e.mo23601a(str, "Acquiring wakelock " + this.f26943m + "for WorkSpec " + strM259124b);
        this.f26943m.acquire();
        C81815u c81815uMo259184u = this.f26937g.m23502g().m198614y().mo23441f().mo259184u(strM259124b);
        if (c81815uMo259184u == null) {
            this.f26941k.execute(new RunnableC4915d(this));
            return;
        }
        boolean zM259147k = c81815uMo259184u.m259147k();
        this.f26944n = zM259147k;
        if (zM259147k) {
            this.f26947q = C75059f.m235302b(this.f26938h, c81815uMo259184u, this.f26946p, this);
            return;
        }
        AbstractC4957v.m23598e().mo23601a(str, "No constraints for " + strM259124b);
        this.f26941k.execute(new RunnableC4916e(this));
    }

    /* renamed from: g */
    public void m23494g(boolean z14) {
        AbstractC4957v.m23598e().mo23601a(f26933r, "onExecuted " + this.f26936f + ", " + z14);
        m23492e();
        if (z14) {
            this.f26942l.execute(new C4918g.b(this.f26937g, C4913b.m23473d(this.f26934d, this.f26936f), this.f26935e));
        }
        if (this.f26944n) {
            this.f26942l.execute(new C4918g.b(this.f26937g, C4913b.m23470a(this.f26934d), this.f26935e));
        }
    }

    /* renamed from: h */
    public final void m23495h() {
        if (this.f26940j != 0) {
            AbstractC4957v.m23598e().mo23601a(f26933r, "Already started work for " + this.f26936f);
            return;
        }
        this.f26940j = 1;
        AbstractC4957v.m23598e().mo23601a(f26933r, "onAllConstraintsMet for " + this.f26936f);
        if (this.f26937g.m23500d().m198641o(this.f26945o)) {
            this.f26937g.m23503h().m267212a(this.f26936f, 600000L, this);
        } else {
            m23492e();
        }
    }

    /* renamed from: i */
    public final void m23496i() {
        String strM259124b = this.f26936f.getWorkSpecId();
        if (this.f26940j >= 2) {
            AbstractC4957v.m23598e().mo23601a(f26933r, "Already stopped work for " + strM259124b);
            return;
        }
        this.f26940j = 2;
        AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
        String str = f26933r;
        abstractC4957vM23598e.mo23601a(str, "Stopping work for WorkSpec " + strM259124b);
        this.f26942l.execute(new C4918g.b(this.f26937g, C4913b.m23474f(this.f26934d, this.f26936f), this.f26935e));
        if (!this.f26937g.m23500d().m198637k(this.f26936f.getWorkSpecId())) {
            AbstractC4957v.m23598e().mo23601a(str, "Processor does not have WorkSpec " + strM259124b + ". No need to reschedule");
            return;
        }
        AbstractC4957v.m23598e().mo23601a(str, "WorkSpec " + strM259124b + " needs to be rescheduled");
        this.f26942l.execute(new C4918g.b(this.f26937g, C4913b.m23473d(this.f26934d, this.f26936f), this.f26935e));
    }
}
