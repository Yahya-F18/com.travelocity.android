package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p567r8.C63818a0;
import p567r8.C63820b0;
import p567r8.C63846o0;
import p567r8.C63848p0;
import p567r8.C63857u;
import p567r8.InterfaceC63827f;
import p567r8.InterfaceC63844n0;
import p731x8.WorkGenerationalId;

/* loaded from: classes12.dex */
public class SystemJobService extends JobService implements InterfaceC63827f {

    /* renamed from: h */
    public static final String f26965h = AbstractC4957v.m23600i("SystemJobService");

    /* renamed from: d */
    public C63848p0 f26966d;

    /* renamed from: e */
    public final Map<WorkGenerationalId, JobParameters> f26967e = new HashMap();

    /* renamed from: f */
    public final C63820b0 f26968f = new C63820b0();

    /* renamed from: g */
    public InterfaceC63844n0 f26969g;

    /* renamed from: androidx.work.impl.background.systemjob.SystemJobService$a */
    public static class C4919a {
        /* renamed from: a */
        public static String[] m23511a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        /* renamed from: b */
        public static Uri[] m23512b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    /* renamed from: androidx.work.impl.background.systemjob.SystemJobService$b */
    public static class C4920b {
        /* renamed from: a */
        public static Network m23513a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    /* renamed from: androidx.work.impl.background.systemjob.SystemJobService$c */
    public static class C4921c {
        /* renamed from: a */
        public static int m23514a(JobParameters jobParameters) {
            return SystemJobService.m23509a(jobParameters.getStopReason());
        }
    }

    /* renamed from: a */
    public static int m23509a(int i14) {
        switch (i14) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return i14;
            default:
                return -512;
        }
    }

    /* renamed from: b */
    public static WorkGenerationalId m23510b(@NonNull JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new WorkGenerationalId(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p567r8.InterfaceC63827f
    /* renamed from: e */
    public void mo23478e(@NonNull WorkGenerationalId workGenerationalId, boolean z14) {
        JobParameters jobParametersRemove;
        AbstractC4957v.m23598e().mo23601a(f26965h, workGenerationalId.getWorkSpecId() + " executed on JobScheduler");
        synchronized (this.f26967e) {
            jobParametersRemove = this.f26967e.remove(workGenerationalId);
        }
        this.f26968f.m198570c(workGenerationalId);
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, z14);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            C63848p0 c63848p0M198601t = C63848p0.m198601t(getApplicationContext());
            this.f26966d = c63848p0M198601t;
            C63857u c63857uM198611v = c63848p0M198601t.m198611v();
            this.f26969g = new C63846o0(c63857uM198611v, this.f26966d.m198615z());
            c63857uM198611v.m198632e(this);
        } catch (IllegalStateException e14) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e14);
            }
            AbstractC4957v.m23598e().mo23608k(f26965h, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C63848p0 c63848p0 = this.f26966d;
        if (c63848p0 != null) {
            c63848p0.m198611v().m198639m(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@NonNull JobParameters jobParameters) {
        if (this.f26966d == null) {
            AbstractC4957v.m23598e().mo23601a(f26965h, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        WorkGenerationalId workGenerationalIdM23510b = m23510b(jobParameters);
        if (workGenerationalIdM23510b == null) {
            AbstractC4957v.m23598e().mo23603c(f26965h, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.f26967e) {
            try {
                if (this.f26967e.containsKey(workGenerationalIdM23510b)) {
                    AbstractC4957v.m23598e().mo23601a(f26965h, "Job is already being executed by SystemJobService: " + workGenerationalIdM23510b);
                    return false;
                }
                AbstractC4957v.m23598e().mo23601a(f26965h, "onStartJob for " + workGenerationalIdM23510b);
                this.f26967e.put(workGenerationalIdM23510b, jobParameters);
                WorkerParameters.C4889a c4889a = new WorkerParameters.C4889a();
                if (C4919a.m23512b(jobParameters) != null) {
                    c4889a.f26797b = Arrays.asList(C4919a.m23512b(jobParameters));
                }
                if (C4919a.m23511a(jobParameters) != null) {
                    c4889a.f26796a = Arrays.asList(C4919a.m23511a(jobParameters));
                }
                c4889a.f26798c = C4920b.m23513a(jobParameters);
                this.f26969g.mo198596d(this.f26968f.m198571d(workGenerationalIdM23510b), c4889a);
                return true;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NonNull JobParameters jobParameters) {
        if (this.f26966d == null) {
            AbstractC4957v.m23598e().mo23601a(f26965h, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        WorkGenerationalId workGenerationalIdM23510b = m23510b(jobParameters);
        if (workGenerationalIdM23510b == null) {
            AbstractC4957v.m23598e().mo23603c(f26965h, "WorkSpec id not found!");
            return false;
        }
        AbstractC4957v.m23598e().mo23601a(f26965h, "onStopJob for " + workGenerationalIdM23510b);
        synchronized (this.f26967e) {
            this.f26967e.remove(workGenerationalIdM23510b);
        }
        C63818a0 c63818a0M198570c = this.f26968f.m198570c(workGenerationalIdM23510b);
        if (c63818a0M198570c != null) {
            this.f26969g.m198594b(c63818a0M198570c, Build.VERSION.SDK_INT >= 31 ? C4921c.m23514a(jobParameters) : -512);
        }
        return !this.f26966d.m198611v().m198636j(workGenerationalIdM23510b.getWorkSpecId());
    }
}
