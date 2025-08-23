package wk3;

import al3.C1344a;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;
import pk3.AbstractC60512p;
import tk3.C72904a;
import xk3.InterfaceC83159d;

/* compiled from: JobInfoScheduler.java */
/* renamed from: wk3.d */
/* loaded from: classes10.dex */
public class C80000d implements InterfaceC80020x {

    /* renamed from: a */
    public final Context f330117a;

    /* renamed from: b */
    public final InterfaceC83159d f330118b;

    /* renamed from: c */
    public final AbstractC80002f f330119c;

    public C80000d(Context context, InterfaceC83159d interfaceC83159d, AbstractC80002f abstractC80002f) {
        this.f330117a = context;
        this.f330118b = interfaceC83159d;
        this.f330119c = abstractC80002f;
    }

    @Override // wk3.InterfaceC80020x
    /* renamed from: a */
    public void mo252350a(AbstractC60512p abstractC60512p, int i14, boolean z14) {
        ComponentName componentName = new ComponentName(this.f330117a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f330117a.getSystemService("jobscheduler");
        int iM252352c = m252352c(abstractC60512p);
        if (!z14 && m252353d(jobScheduler, iM252352c, i14)) {
            C72904a.m229578a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", abstractC60512p);
            return;
        }
        long jMo262442A0 = this.f330118b.mo262442A0(abstractC60512p);
        JobInfo.Builder builderM252359c = this.f330119c.m252359c(new JobInfo.Builder(iM252352c, componentName), abstractC60512p.mo189022d(), jMo262442A0, i14);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i14);
        persistableBundle.putString("backendName", abstractC60512p.mo189020b());
        persistableBundle.putInt("priority", C1344a.m4316a(abstractC60512p.mo189022d()));
        if (abstractC60512p.mo189021c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(abstractC60512p.mo189021c(), 0));
        }
        builderM252359c.setExtras(persistableBundle);
        C72904a.m229579b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", abstractC60512p, Integer.valueOf(iM252352c), Long.valueOf(this.f330119c.m252360g(abstractC60512p.mo189022d(), jMo262442A0, i14)), Long.valueOf(jMo262442A0), Integer.valueOf(i14));
        jobScheduler.schedule(builderM252359c.build());
    }

    @Override // wk3.InterfaceC80020x
    /* renamed from: b */
    public void mo252351b(AbstractC60512p abstractC60512p, int i14) {
        mo252350a(abstractC60512p, i14, false);
    }

    /* renamed from: c */
    public int m252352c(AbstractC60512p abstractC60512p) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f330117a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(abstractC60512p.mo189020b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(C1344a.m4316a(abstractC60512p.mo189022d())).array());
        if (abstractC60512p.mo189021c() != null) {
            adler32.update(abstractC60512p.mo189021c());
        }
        return (int) adler32.getValue();
    }

    /* renamed from: d */
    public final boolean m252353d(JobScheduler jobScheduler, int i14, int i15) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i16 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i14) {
                if (i16 >= i15) {
                    return true;
                }
            }
        }
        return false;
    }
}
