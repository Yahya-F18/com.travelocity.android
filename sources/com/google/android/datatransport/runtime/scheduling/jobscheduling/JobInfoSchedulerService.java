package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import al3.C1344a;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import pk3.AbstractC60512p;
import pk3.C60517u;

/* loaded from: classes10.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i14 = jobParameters.getExtras().getInt("priority");
        int i15 = jobParameters.getExtras().getInt("attemptNumber");
        C60517u.m189062f(getApplicationContext());
        AbstractC60512p.a aVarMo189026d = AbstractC60512p.m189054a().mo189024b(string).mo189026d(C1344a.m4317b(i14));
        if (string2 != null) {
            aVarMo189026d.mo189025c(Base64.decode(string2, 0));
        }
        C60517u.m189060c().m189064e().m252378m(aVarMo189026d.mo189023a(), i15, new Runnable() { // from class: wk3.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f330120d.jobFinished(jobParameters, false);
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
