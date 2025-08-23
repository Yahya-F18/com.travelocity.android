package com.google.android.play.core.appupdate.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.r */
/* loaded from: classes10.dex */
public abstract class AbstractRunnableC19147r implements Runnable {

    /* renamed from: d */
    public final TaskCompletionSource f63280d;

    public AbstractRunnableC19147r() {
        this.f63280d = null;
    }

    /* renamed from: a */
    public abstract void mo52185a();

    /* renamed from: b */
    public final TaskCompletionSource m52186b() {
        return this.f63280d;
    }

    /* renamed from: c */
    public final void m52187c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f63280d;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo52185a();
        } catch (Exception e14) {
            m52187c(e14);
        }
    }

    public AbstractRunnableC19147r(TaskCompletionSource taskCompletionSource) {
        this.f63280d = taskCompletionSource;
    }
}
