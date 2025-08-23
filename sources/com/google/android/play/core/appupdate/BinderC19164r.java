package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.appupdate.internal.AbstractBinderC19141l;
import com.google.android.play.core.appupdate.internal.C19146q;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.r */
/* loaded from: classes10.dex */
public class BinderC19164r extends AbstractBinderC19141l {

    /* renamed from: e */
    public final C19146q f63306e;

    /* renamed from: f */
    public final TaskCompletionSource f63307f;

    /* renamed from: g */
    public final /* synthetic */ C19166t f63308g;

    public BinderC19164r(C19166t c19166t, C19146q c19146q, TaskCompletionSource taskCompletionSource) {
        this.f63308g = c19166t;
        this.f63306e = c19146q;
        this.f63307f = taskCompletionSource;
    }

    @Override // com.google.android.play.core.appupdate.internal.InterfaceC19142m
    /* renamed from: a */
    public void mo52175a(Bundle bundle) throws RemoteException {
        this.f63308g.f63313a.m52162u(this.f63307f);
        this.f63306e.m52183d("onCompleteUpdate", new Object[0]);
    }

    @Override // com.google.android.play.core.appupdate.internal.InterfaceC19142m
    /* renamed from: o */
    public void mo52176o(Bundle bundle) throws RemoteException {
        this.f63308g.f63313a.m52162u(this.f63307f);
        this.f63306e.m52183d("onRequestInfo", new Object[0]);
    }
}
