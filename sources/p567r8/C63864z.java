package p567r8;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.C4894c;
import androidx.work.InterfaceC4892b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p614t8.C71878c;
import p731x8.C81815u;
import p731x8.InterfaceC81816v;
import p731x8.WorkGenerationalId;
import p768y8.C84969r;

/* compiled from: Schedulers.java */
/* renamed from: r8.z */
/* loaded from: classes12.dex */
public class C63864z {

    /* renamed from: a */
    public static final String f254679a = AbstractC4957v.m23600i("Schedulers");

    /* renamed from: b */
    public static /* synthetic */ void m198672b(List list, WorkGenerationalId workGenerationalId, C4894c c4894c, WorkDatabase workDatabase) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC63861w) it.next()).mo198670d(workGenerationalId.getWorkSpecId());
        }
        m198676f(c4894c, workDatabase, list);
    }

    @NonNull
    /* renamed from: c */
    public static InterfaceC63861w m198673c(@NonNull Context context, @NonNull WorkDatabase workDatabase, C4894c c4894c) {
        C71878c c71878c = new C71878c(context, workDatabase, c4894c);
        C84969r.m267236c(context, SystemJobService.class, true);
        AbstractC4957v.m23598e().mo23601a(f254679a, "Created SystemJobScheduler and enabled SystemJobService");
        return c71878c;
    }

    /* renamed from: d */
    public static void m198674d(InterfaceC81816v interfaceC81816v, InterfaceC4892b interfaceC4892b, List<C81815u> list) {
        if (list.size() > 0) {
            long jCurrentTimeMillis = interfaceC4892b.currentTimeMillis();
            Iterator<C81815u> it = list.iterator();
            while (it.hasNext()) {
                interfaceC81816v.mo259186w(it.next().id, jCurrentTimeMillis);
            }
        }
    }

    /* renamed from: e */
    public static void m198675e(@NonNull final List<InterfaceC63861w> list, @NonNull C63857u c63857u, @NonNull final Executor executor, @NonNull final WorkDatabase workDatabase, @NonNull final C4894c c4894c) {
        c63857u.m198632e(new InterfaceC63827f() { // from class: r8.x
            @Override // p567r8.InterfaceC63827f
            /* renamed from: e */
            public final void mo23478e(WorkGenerationalId workGenerationalId, boolean z14) {
                executor.execute(new Runnable() { // from class: r8.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        C63864z.m198672b(list, workGenerationalId, c4894c, workDatabase);
                    }
                });
            }
        });
    }

    /* renamed from: f */
    public static void m198676f(@NonNull C4894c c4894c, @NonNull WorkDatabase workDatabase, List<InterfaceC63861w> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        InterfaceC81816v interfaceC81816vMo23441f = workDatabase.mo23441f();
        workDatabase.beginTransaction();
        try {
            List<C81815u> listMo259175l = interfaceC81816vMo23441f.mo259175l();
            m198674d(interfaceC81816vMo23441f, c4894c.getClock(), listMo259175l);
            List<C81815u> listMo259188y = interfaceC81816vMo23441f.mo259188y(c4894c.getMaxSchedulerLimit());
            m198674d(interfaceC81816vMo23441f, c4894c.getClock(), listMo259188y);
            if (listMo259175l != null) {
                listMo259188y.addAll(listMo259175l);
            }
            List<C81815u> listMo259171h = interfaceC81816vMo23441f.mo259171h(200);
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (listMo259188y.size() > 0) {
                C81815u[] c81815uArr = (C81815u[]) listMo259188y.toArray(new C81815u[listMo259188y.size()]);
                for (InterfaceC63861w interfaceC63861w : list) {
                    if (interfaceC63861w.mo198669c()) {
                        interfaceC63861w.mo198668a(c81815uArr);
                    }
                }
            }
            if (listMo259171h.size() > 0) {
                C81815u[] c81815uArr2 = (C81815u[]) listMo259171h.toArray(new C81815u[listMo259171h.size()]);
                for (InterfaceC63861w interfaceC63861w2 : list) {
                    if (!interfaceC63861w2.mo198669c()) {
                        interfaceC63861w2.mo198668a(c81815uArr2);
                    }
                }
            }
        } catch (Throwable th4) {
            workDatabase.endTransaction();
            throw th4;
        }
    }
}
