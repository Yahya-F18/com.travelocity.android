package p599s8;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.C4894c;
import androidx.work.C4903g0;
import androidx.work.InterfaceC4897d0;
import androidx.work.impl.constraints.trackers.C4934m;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import p011a9.InterfaceC0345b;
import p567r8.C63818a0;
import p567r8.C63820b0;
import p567r8.C63857u;
import p567r8.InterfaceC63827f;
import p567r8.InterfaceC63844n0;
import p567r8.InterfaceC63861w;
import p635u8.AbstractC75055b;
import p635u8.C75058e;
import p635u8.C75059f;
import p635u8.InterfaceC75057d;
import p731x8.C81815u;
import p731x8.C81818x;
import p731x8.WorkGenerationalId;
import p768y8.C84971t;
import xv3.InterfaceC84046b2;

/* compiled from: GreedyScheduler.java */
/* renamed from: s8.b */
/* loaded from: classes12.dex */
public class C68046b implements InterfaceC63861w, InterfaceC75057d, InterfaceC63827f {

    /* renamed from: r */
    public static final String f272105r = AbstractC4957v.m23600i("GreedyScheduler");

    /* renamed from: d */
    public final Context f272106d;

    /* renamed from: f */
    public C68045a f272108f;

    /* renamed from: g */
    public boolean f272109g;

    /* renamed from: j */
    public final C63857u f272112j;

    /* renamed from: k */
    public final InterfaceC63844n0 f272113k;

    /* renamed from: l */
    public final C4894c f272114l;

    /* renamed from: n */
    public Boolean f272116n;

    /* renamed from: o */
    public final C75058e f272117o;

    /* renamed from: p */
    public final InterfaceC0345b f272118p;

    /* renamed from: q */
    public final C68048d f272119q;

    /* renamed from: e */
    public final Map<WorkGenerationalId, InterfaceC84046b2> f272107e = new HashMap();

    /* renamed from: h */
    public final Object f272110h = new Object();

    /* renamed from: i */
    public final C63820b0 f272111i = new C63820b0();

    /* renamed from: m */
    public final Map<WorkGenerationalId, b> f272115m = new HashMap();

    /* compiled from: GreedyScheduler.java */
    /* renamed from: s8.b$b */
    public static class b {

        /* renamed from: a */
        public final int f272120a;

        /* renamed from: b */
        public final long f272121b;

        public b(int i14, long j14) {
            this.f272120a = i14;
            this.f272121b = j14;
        }
    }

    public C68046b(@NonNull Context context, @NonNull C4894c c4894c, @NonNull C4934m c4934m, @NonNull C63857u c63857u, @NonNull InterfaceC63844n0 interfaceC63844n0, @NonNull InterfaceC0345b interfaceC0345b) {
        this.f272106d = context;
        InterfaceC4897d0 runnableScheduler = c4894c.getRunnableScheduler();
        this.f272108f = new C68045a(this, runnableScheduler, c4894c.getClock());
        this.f272119q = new C68048d(runnableScheduler, interfaceC63844n0);
        this.f272118p = interfaceC0345b;
        this.f272117o = new C75058e(c4934m);
        this.f272114l = c4894c;
        this.f272112j = c63857u;
        this.f272113k = interfaceC63844n0;
    }

    @Override // p567r8.InterfaceC63861w
    /* renamed from: a */
    public void mo198668a(@NonNull C81815u... c81815uArr) {
        if (this.f272116n == null) {
            m213559f();
        }
        if (!this.f272116n.booleanValue()) {
            AbstractC4957v.m23598e().mo23605f(f272105r, "Ignoring schedule request in a secondary process");
            return;
        }
        m213560g();
        HashSet<C81815u> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (C81815u c81815u : c81815uArr) {
            if (!this.f272111i.m198568a(C81818x.m259199a(c81815u))) {
                long jMax = Math.max(c81815u.m259140c(), m213562i(c81815u));
                long jCurrentTimeMillis = this.f272114l.getClock().currentTimeMillis();
                if (c81815u.state == C4903g0.c.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax) {
                        C68045a c68045a = this.f272108f;
                        if (c68045a != null) {
                            c68045a.m213557a(c81815u, jMax);
                        }
                    } else if (c81815u.m259147k()) {
                        if (c81815u.constraints.getRequiresDeviceIdle()) {
                            AbstractC4957v.m23598e().mo23601a(f272105r, "Ignoring " + c81815u + ". Requires device idle.");
                        } else if (c81815u.constraints.m23372e()) {
                            AbstractC4957v.m23598e().mo23601a(f272105r, "Ignoring " + c81815u + ". Requires ContentUri triggers.");
                        } else {
                            hashSet.add(c81815u);
                            hashSet2.add(c81815u.id);
                        }
                    } else if (!this.f272111i.m198568a(C81818x.m259199a(c81815u))) {
                        AbstractC4957v.m23598e().mo23601a(f272105r, "Starting work for " + c81815u.id);
                        C63818a0 c63818a0M198572e = this.f272111i.m198572e(c81815u);
                        this.f272119q.m213566c(c63818a0M198572e);
                        this.f272113k.m198597e(c63818a0M198572e);
                    }
                }
            }
        }
        synchronized (this.f272110h) {
            try {
                if (!hashSet.isEmpty()) {
                    AbstractC4957v.m23598e().mo23601a(f272105r, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    for (C81815u c81815u2 : hashSet) {
                        WorkGenerationalId workGenerationalIdM259199a = C81818x.m259199a(c81815u2);
                        if (!this.f272107e.containsKey(workGenerationalIdM259199a)) {
                            this.f272107e.put(workGenerationalIdM259199a, C75059f.m235302b(this.f272117o, c81815u2, this.f272118p.mo952a(), this));
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // p635u8.InterfaceC75057d
    /* renamed from: b */
    public void mo23491b(@NonNull C81815u c81815u, @NonNull AbstractC75055b abstractC75055b) {
        WorkGenerationalId workGenerationalIdM259199a = C81818x.m259199a(c81815u);
        if (abstractC75055b instanceof AbstractC75055b.a) {
            if (this.f272111i.m198568a(workGenerationalIdM259199a)) {
                return;
            }
            AbstractC4957v.m23598e().mo23601a(f272105r, "Constraints met: Scheduling work ID " + workGenerationalIdM259199a);
            C63818a0 c63818a0M198571d = this.f272111i.m198571d(workGenerationalIdM259199a);
            this.f272119q.m213566c(c63818a0M198571d);
            this.f272113k.m198597e(c63818a0M198571d);
            return;
        }
        AbstractC4957v.m23598e().mo23601a(f272105r, "Constraints not met: Cancelling work ID " + workGenerationalIdM259199a);
        C63818a0 c63818a0M198570c = this.f272111i.m198570c(workGenerationalIdM259199a);
        if (c63818a0M198570c != null) {
            this.f272119q.m213565b(c63818a0M198570c);
            this.f272113k.m198594b(c63818a0M198570c, ((AbstractC75055b.ConstraintsNotMet) abstractC75055b).getReason());
        }
    }

    @Override // p567r8.InterfaceC63861w
    /* renamed from: c */
    public boolean mo198669c() {
        return false;
    }

    @Override // p567r8.InterfaceC63861w
    /* renamed from: d */
    public void mo198670d(@NonNull String str) {
        if (this.f272116n == null) {
            m213559f();
        }
        if (!this.f272116n.booleanValue()) {
            AbstractC4957v.m23598e().mo23605f(f272105r, "Ignoring schedule request in non-main process");
            return;
        }
        m213560g();
        AbstractC4957v.m23598e().mo23601a(f272105r, "Cancelling work ID " + str);
        C68045a c68045a = this.f272108f;
        if (c68045a != null) {
            c68045a.m213558b(str);
        }
        for (C63818a0 c63818a0 : this.f272111i.m198569b(str)) {
            this.f272119q.m213565b(c63818a0);
            this.f272113k.m198595c(c63818a0);
        }
    }

    @Override // p567r8.InterfaceC63827f
    /* renamed from: e */
    public void mo23478e(@NonNull WorkGenerationalId workGenerationalId, boolean z14) {
        C63818a0 c63818a0M198570c = this.f272111i.m198570c(workGenerationalId);
        if (c63818a0M198570c != null) {
            this.f272119q.m213565b(c63818a0M198570c);
        }
        m213561h(workGenerationalId);
        if (z14) {
            return;
        }
        synchronized (this.f272110h) {
            this.f272115m.remove(workGenerationalId);
        }
    }

    /* renamed from: f */
    public final void m213559f() {
        this.f272116n = Boolean.valueOf(C84971t.m267243b(this.f272106d, this.f272114l));
    }

    /* renamed from: g */
    public final void m213560g() {
        if (this.f272109g) {
            return;
        }
        this.f272112j.m198632e(this);
        this.f272109g = true;
    }

    /* renamed from: h */
    public final void m213561h(@NonNull WorkGenerationalId workGenerationalId) {
        InterfaceC84046b2 interfaceC84046b2Remove;
        synchronized (this.f272110h) {
            interfaceC84046b2Remove = this.f272107e.remove(workGenerationalId);
        }
        if (interfaceC84046b2Remove != null) {
            AbstractC4957v.m23598e().mo23601a(f272105r, "Stopping tracking for " + workGenerationalId);
            interfaceC84046b2Remove.mo264434d(null);
        }
    }

    /* renamed from: i */
    public final long m213562i(C81815u c81815u) {
        long jMax;
        synchronized (this.f272110h) {
            try {
                WorkGenerationalId workGenerationalIdM259199a = C81818x.m259199a(c81815u);
                b bVar = this.f272115m.get(workGenerationalIdM259199a);
                if (bVar == null) {
                    bVar = new b(c81815u.runAttemptCount, this.f272114l.getClock().currentTimeMillis());
                    this.f272115m.put(workGenerationalIdM259199a, bVar);
                }
                jMax = bVar.f272121b + (Math.max((c81815u.runAttemptCount - bVar.f272120a) - 5, 0) * 30000);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return jMax;
    }
}
