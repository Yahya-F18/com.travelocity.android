package io.branch.referral;

import android.os.AsyncTask;

/* compiled from: BranchAsyncTask.java */
/* renamed from: io.branch.referral.e */
/* loaded from: classes11.dex */
public abstract class AbstractAsyncTaskC35126e<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    /* renamed from: a */
    public final AsyncTask<Params, Progress, Result> m105021a(Params... paramsArr) {
        try {
            return executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, paramsArr);
        } catch (Exception e14) {
            C35134i.m105077m("Caught Exception " + e14.getMessage());
            return this.execute(paramsArr);
        }
    }
}
