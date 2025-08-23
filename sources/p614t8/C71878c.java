package p614t8;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.C4894c;
import androidx.work.C4903g0;
import androidx.work.EnumC4891a0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p397l3.InterfaceC42819b;
import p567r8.InterfaceC63861w;
import p731x8.C81806l;
import p731x8.C81815u;
import p731x8.C81818x;
import p731x8.InterfaceC81816v;
import p731x8.SystemIdInfo;
import p731x8.WorkGenerationalId;
import p768y8.C84963l;

/* compiled from: SystemJobScheduler.java */
/* renamed from: t8.c */
/* loaded from: classes12.dex */
public class C71878c implements InterfaceC63861w {

    /* renamed from: i */
    public static final String f288157i = AbstractC4957v.m23600i("SystemJobScheduler");

    /* renamed from: d */
    public final Context f288158d;

    /* renamed from: e */
    public final JobScheduler f288159e;

    /* renamed from: f */
    public final C71877b f288160f;

    /* renamed from: g */
    public final WorkDatabase f288161g;

    /* renamed from: h */
    public final C4894c f288162h;

    public C71878c(@NonNull Context context, @NonNull WorkDatabase workDatabase, @NonNull C4894c c4894c) {
        this(context, workDatabase, c4894c, (JobScheduler) context.getSystemService("jobscheduler"), new C71877b(context, c4894c.getClock()));
    }

    /* renamed from: b */
    public static void m224301b(@NonNull Context context) {
        List<JobInfo> listM224304g;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listM224304g = m224304g(context, jobScheduler)) == null || listM224304g.isEmpty()) {
            return;
        }
        Iterator<JobInfo> it = listM224304g.iterator();
        while (it.hasNext()) {
            m224302e(jobScheduler, it.next().getId());
        }
    }

    /* renamed from: e */
    public static void m224302e(@NonNull JobScheduler jobScheduler, int i14) {
        try {
            jobScheduler.cancel(i14);
        } catch (Throwable th4) {
            AbstractC4957v.m23598e().mo23604d(f288157i, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i14)), th4);
        }
    }

    /* renamed from: f */
    public static List<Integer> m224303f(@NonNull Context context, @NonNull JobScheduler jobScheduler, @NonNull String str) {
        List<JobInfo> listM224304g = m224304g(context, jobScheduler);
        if (listM224304g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listM224304g) {
            WorkGenerationalId workGenerationalIdM224305h = m224305h(jobInfo);
            if (workGenerationalIdM224305h != null && str.equals(workGenerationalIdM224305h.getWorkSpecId())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static List<JobInfo> m224304g(@NonNull Context context, @NonNull JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th4) {
            AbstractC4957v.m23598e().mo23604d(f288157i, "getAllPendingJobs() is not reliable on this device.", th4);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static WorkGenerationalId m224305h(@NonNull JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static boolean m224306i(@NonNull Context context, @NonNull WorkDatabase workDatabase) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listM224304g = m224304g(context, jobScheduler);
        List<String> listMo259114f = workDatabase.mo23438c().mo259114f();
        boolean z14 = false;
        HashSet hashSet = new HashSet(listM224304g != null ? listM224304g.size() : 0);
        if (listM224304g != null && !listM224304g.isEmpty()) {
            for (JobInfo jobInfo : listM224304g) {
                WorkGenerationalId workGenerationalIdM224305h = m224305h(jobInfo);
                if (workGenerationalIdM224305h != null) {
                    hashSet.add(workGenerationalIdM224305h.getWorkSpecId());
                } else {
                    m224302e(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator<String> it = listMo259114f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!hashSet.contains(it.next())) {
                AbstractC4957v.m23598e().mo23601a(f288157i, "Reconciling jobs");
                z14 = true;
                break;
            }
        }
        if (!z14) {
            return z14;
        }
        workDatabase.beginTransaction();
        try {
            InterfaceC81816v interfaceC81816vMo23441f = workDatabase.mo23441f();
            Iterator<String> it4 = listMo259114f.iterator();
            while (it4.hasNext()) {
                interfaceC81816vMo23441f.mo259186w(it4.next(), -1L);
            }
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            return z14;
        } catch (Throwable th4) {
            workDatabase.endTransaction();
            throw th4;
        }
    }

    @Override // p567r8.InterfaceC63861w
    /* renamed from: a */
    public void mo198668a(@NonNull C81815u... c81815uArr) {
        C84963l c84963l = new C84963l(this.f288161g);
        for (C81815u c81815u : c81815uArr) {
            this.f288161g.beginTransaction();
            try {
                C81815u c81815uMo259184u = this.f288161g.mo23441f().mo259184u(c81815u.id);
                if (c81815uMo259184u == null) {
                    AbstractC4957v.m23598e().mo23608k(f288157i, "Skipping scheduling " + c81815u.id + " because it's no longer in the DB");
                    this.f288161g.setTransactionSuccessful();
                } else if (c81815uMo259184u.state != C4903g0.c.ENQUEUED) {
                    AbstractC4957v.m23598e().mo23608k(f288157i, "Skipping scheduling " + c81815u.id + " because it is no longer enqueued");
                    this.f288161g.setTransactionSuccessful();
                } else {
                    WorkGenerationalId workGenerationalIdM259199a = C81818x.m259199a(c81815u);
                    SystemIdInfo systemIdInfoMo259113e = this.f288161g.mo23438c().mo259113e(workGenerationalIdM259199a);
                    int iM267222e = systemIdInfoMo259113e != null ? systemIdInfoMo259113e.systemId : c84963l.m267222e(this.f288162h.getMinJobSchedulerId(), this.f288162h.getMaxJobSchedulerId());
                    if (systemIdInfoMo259113e == null) {
                        this.f288161g.mo23438c().mo259116h(C81806l.m259122a(workGenerationalIdM259199a, iM267222e));
                    }
                    m224307j(c81815u, iM267222e);
                    this.f288161g.setTransactionSuccessful();
                }
            } finally {
                this.f288161g.endTransaction();
            }
        }
    }

    @Override // p567r8.InterfaceC63861w
    /* renamed from: c */
    public boolean mo198669c() {
        return true;
    }

    @Override // p567r8.InterfaceC63861w
    /* renamed from: d */
    public void mo198670d(@NonNull String str) {
        List<Integer> listM224303f = m224303f(this.f288158d, this.f288159e, str);
        if (listM224303f == null || listM224303f.isEmpty()) {
            return;
        }
        Iterator<Integer> it = listM224303f.iterator();
        while (it.hasNext()) {
            m224302e(this.f288159e, it.next().intValue());
        }
        this.f288161g.mo23438c().mo259117i(str);
    }

    /* renamed from: j */
    public void m224307j(@NonNull C81815u c81815u, int i14) {
        JobInfo jobInfoM224300a = this.f288160f.m224300a(c81815u, i14);
        AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
        String str = f288157i;
        abstractC4957vM23598e.mo23601a(str, "Scheduling work ID " + c81815u.id + "Job ID " + i14);
        try {
            if (this.f288159e.schedule(jobInfoM224300a) == 0) {
                AbstractC4957v.m23598e().mo23608k(str, "Unable to schedule work ID " + c81815u.id);
                if (c81815u.expedited && c81815u.outOfQuotaPolicy == EnumC4891a0.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    c81815u.expedited = false;
                    AbstractC4957v.m23598e().mo23601a(str, String.format("Scheduling a non-expedited job (work ID %s)", c81815u.id));
                    m224307j(c81815u, i14);
                }
            }
        } catch (IllegalStateException e14) {
            List<JobInfo> listM224304g = m224304g(this.f288158d, this.f288159e);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listM224304g != null ? listM224304g.size() : 0), Integer.valueOf(this.f288161g.mo23441f().mo259183t().size()), Integer.valueOf(this.f288162h.getMaxSchedulerLimit()));
            AbstractC4957v.m23598e().mo23603c(f288157i, str2);
            IllegalStateException illegalStateException = new IllegalStateException(str2, e14);
            InterfaceC42819b<Throwable> interfaceC42819bM23343l = this.f288162h.m23343l();
            if (interfaceC42819bM23343l == null) {
                throw illegalStateException;
            }
            interfaceC42819bM23343l.accept(illegalStateException);
        } catch (Throwable th4) {
            AbstractC4957v.m23598e().mo23604d(f288157i, "Unable to schedule " + c81815u, th4);
        }
    }

    public C71878c(@NonNull Context context, @NonNull WorkDatabase workDatabase, @NonNull C4894c c4894c, @NonNull JobScheduler jobScheduler, @NonNull C71877b c71877b) {
        this.f288158d = context;
        this.f288159e = jobScheduler;
        this.f288160f = c71877b;
        this.f288161g = workDatabase;
        this.f288162h = c4894c;
    }
}
