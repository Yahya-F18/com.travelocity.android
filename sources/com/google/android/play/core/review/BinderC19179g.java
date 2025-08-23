package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import gm3.AbstractBinderC30374g;
import gm3.C30376i;
import gm3.C30387t;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: com.google.android.play.core.review.g */
/* loaded from: classes10.dex */
public class BinderC19179g extends AbstractBinderC30374g {

    /* renamed from: e */
    public final C30376i f63332e;

    /* renamed from: f */
    public final TaskCompletionSource f63333f;

    /* renamed from: g */
    public final /* synthetic */ C19181i f63334g;

    public BinderC19179g(C19181i c19181i, C30376i c30376i, TaskCompletionSource taskCompletionSource) {
        this.f63334g = c19181i;
        this.f63332e = c30376i;
        this.f63333f = taskCompletionSource;
    }

    @Override // gm3.InterfaceC30375h
    /* renamed from: a */
    public void mo52215a(Bundle bundle) throws RemoteException {
        C30387t c30387t = this.f63334g.f63337a;
        if (c30387t != null) {
            c30387t.m90761r(this.f63333f);
        }
        this.f63332e.m90740d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
