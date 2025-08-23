package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import gm3.AbstractRunnableC30377j;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: com.google.android.play.core.review.f */
/* loaded from: classes10.dex */
public final class C19178f extends AbstractRunnableC30377j {

    /* renamed from: e */
    public final /* synthetic */ TaskCompletionSource f63330e;

    /* renamed from: f */
    public final /* synthetic */ C19181i f63331f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19178f(C19181i c19181i, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f63331f = c19181i;
        this.f63330e = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, gm3.f] */
    @Override // gm3.AbstractRunnableC30377j
    /* renamed from: a */
    public final void mo52214a() {
        try {
            ?? M90758e = this.f63331f.f63337a.m90758e();
            String str = this.f63331f.f63338b;
            Bundle bundleM52219a = C19182j.m52219a();
            C19181i c19181i = this.f63331f;
            M90758e.mo90734d(str, bundleM52219a, new BinderC19180h(c19181i, this.f63330e, c19181i.f63338b));
        } catch (RemoteException e14) {
            C19181i.f63336c.m90739c(e14, "error requesting in-app review for %s", this.f63331f.f63338b);
            this.f63330e.trySetException(new RuntimeException(e14));
        }
    }
}
