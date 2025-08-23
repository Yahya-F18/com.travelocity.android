package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.InterfaceC4892b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.C4918g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p567r8.C63818a0;
import p567r8.C63820b0;
import p567r8.InterfaceC63827f;
import p731x8.C81815u;
import p731x8.WorkGenerationalId;

/* compiled from: CommandHandler.java */
/* renamed from: androidx.work.impl.background.systemalarm.b */
/* loaded from: classes12.dex */
public class C4913b implements InterfaceC63827f {

    /* renamed from: i */
    public static final String f26919i = AbstractC4957v.m23600i("CommandHandler");

    /* renamed from: d */
    public final Context f26920d;

    /* renamed from: e */
    public final Map<WorkGenerationalId, C4917f> f26921e = new HashMap();

    /* renamed from: f */
    public final Object f26922f = new Object();

    /* renamed from: g */
    public final InterfaceC4892b f26923g;

    /* renamed from: h */
    public final C63820b0 f26924h;

    public C4913b(@NonNull Context context, InterfaceC4892b interfaceC4892b, @NonNull C63820b0 c63820b0) {
        this.f26920d = context;
        this.f26923g = interfaceC4892b;
        this.f26924h = c63820b0;
    }

    /* renamed from: a */
    public static Intent m23470a(@NonNull Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    /* renamed from: b */
    public static Intent m23471b(@NonNull Context context, @NonNull WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return m23477q(intent, workGenerationalId);
    }

    /* renamed from: c */
    public static Intent m23472c(@NonNull Context context, @NonNull WorkGenerationalId workGenerationalId, boolean z14) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z14);
        return m23477q(intent, workGenerationalId);
    }

    /* renamed from: d */
    public static Intent m23473d(@NonNull Context context, @NonNull WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return m23477q(intent, workGenerationalId);
    }

    /* renamed from: f */
    public static Intent m23474f(@NonNull Context context, @NonNull WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return m23477q(intent, workGenerationalId);
    }

    /* renamed from: m */
    public static boolean m23475m(Bundle bundle, @NonNull String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: p */
    public static WorkGenerationalId m23476p(@NonNull Intent intent) {
        return new WorkGenerationalId(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    /* renamed from: q */
    public static Intent m23477q(@NonNull Intent intent, @NonNull WorkGenerationalId workGenerationalId) {
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_WORKSPEC_GENERATION", workGenerationalId.getGeneration());
        return intent;
    }

    @Override // p567r8.InterfaceC63827f
    /* renamed from: e */
    public void mo23478e(@NonNull WorkGenerationalId workGenerationalId, boolean z14) {
        synchronized (this.f26922f) {
            try {
                C4917f c4917fRemove = this.f26921e.remove(workGenerationalId);
                this.f26924h.m198570c(workGenerationalId);
                if (c4917fRemove != null) {
                    c4917fRemove.m23494g(z14);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: g */
    public final void m23479g(@NonNull Intent intent, int i14, @NonNull C4918g c4918g) {
        AbstractC4957v.m23598e().mo23601a(f26919i, "Handling constraints changed " + intent);
        new C4914c(this.f26920d, this.f26923g, i14, c4918g).m23487a();
    }

    /* renamed from: h */
    public final void m23480h(@NonNull Intent intent, int i14, @NonNull C4918g c4918g) {
        synchronized (this.f26922f) {
            try {
                WorkGenerationalId workGenerationalIdM23476p = m23476p(intent);
                AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
                String str = f26919i;
                abstractC4957vM23598e.mo23601a(str, "Handing delay met for " + workGenerationalIdM23476p);
                if (this.f26921e.containsKey(workGenerationalIdM23476p)) {
                    AbstractC4957v.m23598e().mo23601a(str, "WorkSpec " + workGenerationalIdM23476p + " is is already being handled for ACTION_DELAY_MET");
                } else {
                    C4917f c4917f = new C4917f(this.f26920d, i14, c4918g, this.f26924h.m198571d(workGenerationalIdM23476p));
                    this.f26921e.put(workGenerationalIdM23476p, c4917f);
                    c4917f.m23493f();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: i */
    public final void m23481i(@NonNull Intent intent, int i14) {
        WorkGenerationalId workGenerationalIdM23476p = m23476p(intent);
        boolean z14 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        AbstractC4957v.m23598e().mo23601a(f26919i, "Handling onExecutionCompleted " + intent + ", " + i14);
        mo23478e(workGenerationalIdM23476p, z14);
    }

    /* renamed from: j */
    public final void m23482j(@NonNull Intent intent, int i14, @NonNull C4918g c4918g) {
        AbstractC4957v.m23598e().mo23601a(f26919i, "Handling reschedule " + intent + ", " + i14);
        c4918g.m23502g().m198603B();
    }

    /* renamed from: k */
    public final void m23483k(@NonNull Intent intent, int i14, @NonNull C4918g c4918g) {
        WorkGenerationalId workGenerationalIdM23476p = m23476p(intent);
        AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
        String str = f26919i;
        abstractC4957vM23598e.mo23601a(str, "Handling schedule work for " + workGenerationalIdM23476p);
        WorkDatabase workDatabaseM198614y = c4918g.m23502g().m198614y();
        workDatabaseM198614y.beginTransaction();
        try {
            C81815u c81815uMo259184u = workDatabaseM198614y.mo23441f().mo259184u(workGenerationalIdM23476p.getWorkSpecId());
            if (c81815uMo259184u == null) {
                AbstractC4957v.m23598e().mo23608k(str, "Skipping scheduling " + workGenerationalIdM23476p + " because it's no longer in the DB");
                return;
            }
            if (c81815uMo259184u.state.m23404b()) {
                AbstractC4957v.m23598e().mo23608k(str, "Skipping scheduling " + workGenerationalIdM23476p + "because it is finished.");
                return;
            }
            long jM259140c = c81815uMo259184u.m259140c();
            if (c81815uMo259184u.m259147k()) {
                AbstractC4957v.m23598e().mo23601a(str, "Opportunistically setting an alarm for " + workGenerationalIdM23476p + "at " + jM259140c);
                C4912a.m23467c(this.f26920d, workDatabaseM198614y, workGenerationalIdM23476p, jM259140c);
                c4918g.m23501f().mo954c().execute(new C4918g.b(c4918g, m23470a(this.f26920d), i14));
            } else {
                AbstractC4957v.m23598e().mo23601a(str, "Setting up Alarms for " + workGenerationalIdM23476p + "at " + jM259140c);
                C4912a.m23467c(this.f26920d, workDatabaseM198614y, workGenerationalIdM23476p, jM259140c);
            }
            workDatabaseM198614y.setTransactionSuccessful();
        } finally {
            workDatabaseM198614y.endTransaction();
        }
    }

    /* renamed from: l */
    public final void m23484l(@NonNull Intent intent, @NonNull C4918g c4918g) {
        List<C63818a0> listM198569b;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i14 = extras.getInt("KEY_WORKSPEC_GENERATION");
            listM198569b = new ArrayList<>(1);
            C63818a0 c63818a0M198570c = this.f26924h.m198570c(new WorkGenerationalId(string, i14));
            if (c63818a0M198570c != null) {
                listM198569b.add(c63818a0M198570c);
            }
        } else {
            listM198569b = this.f26924h.m198569b(string);
        }
        for (C63818a0 c63818a0 : listM198569b) {
            AbstractC4957v.m23598e().mo23601a(f26919i, "Handing stopWork work for " + string);
            c4918g.m23504i().m198595c(c63818a0);
            C4912a.m23465a(this.f26920d, c4918g.m23502g().m198614y(), c63818a0.getId());
            c4918g.mo23478e(c63818a0.getId(), false);
        }
    }

    /* renamed from: n */
    public boolean m23485n() {
        boolean z14;
        synchronized (this.f26922f) {
            z14 = !this.f26921e.isEmpty();
        }
        return z14;
    }

    /* renamed from: o */
    public void m23486o(@NonNull Intent intent, int i14, @NonNull C4918g c4918g) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            m23479g(intent, i14, c4918g);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            m23482j(intent, i14, c4918g);
            return;
        }
        if (!m23475m(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            AbstractC4957v.m23598e().mo23603c(f26919i, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            m23483k(intent, i14, c4918g);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            m23480h(intent, i14, c4918g);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            m23484l(intent, c4918g);
            return;
        }
        if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            m23481i(intent, i14);
            return;
        }
        AbstractC4957v.m23598e().mo23608k(f26919i, "Ignoring intent " + intent);
    }
}
