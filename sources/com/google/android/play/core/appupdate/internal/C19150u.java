package com.google.android.play.core.appupdate.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.u */
/* loaded from: classes10.dex */
public final class C19150u extends AbstractRunnableC19147r {

    /* renamed from: e */
    public final /* synthetic */ TaskCompletionSource f63284e;

    /* renamed from: f */
    public final /* synthetic */ AbstractRunnableC19147r f63285f;

    /* renamed from: g */
    public final /* synthetic */ C19130b0 f63286g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19150u(C19130b0 c19130b0, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, AbstractRunnableC19147r abstractRunnableC19147r) {
        super(taskCompletionSource);
        this.f63286g = c19130b0;
        this.f63284e = taskCompletionSource2;
        this.f63285f = abstractRunnableC19147r;
    }

    @Override // com.google.android.play.core.appupdate.internal.AbstractRunnableC19147r
    /* renamed from: a */
    public final void mo52185a() {
        synchronized (this.f63286g.f63255f) {
            try {
                C19130b0.m52153n(this.f63286g, this.f63284e);
                if (this.f63286g.f63260k.getAndIncrement() > 0) {
                    this.f63286g.f63251b.m52183d("Already connected to the service.", new Object[0]);
                }
                C19130b0.m52155p(this.f63286g, this.f63285f);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
