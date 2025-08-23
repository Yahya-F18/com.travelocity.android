package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.appupdate.internal.C19146q;
import com.google.android.play.core.install.InstallException;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.s */
/* loaded from: classes10.dex */
public final class BinderC19165s extends BinderC19164r {

    /* renamed from: h */
    public final String f63309h;

    /* renamed from: i */
    public final /* synthetic */ C19166t f63310i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC19165s(C19166t c19166t, TaskCompletionSource taskCompletionSource, String str) {
        super(c19166t, new C19146q("OnRequestInstallCallback"), taskCompletionSource);
        this.f63310i = c19166t;
        this.f63309h = str;
    }

    @Override // com.google.android.play.core.appupdate.BinderC19164r, com.google.android.play.core.appupdate.internal.InterfaceC19142m
    /* renamed from: o */
    public final void mo52176o(Bundle bundle) throws RemoteException {
        super.mo52176o(bundle);
        if (bundle.getInt("error.code", -2) != 0) {
            this.f63307f.trySetException(new InstallException(bundle.getInt("error.code", -2)));
        } else {
            this.f63307f.trySetResult(C19166t.m52192d(this.f63310i, bundle, this.f63309h));
        }
    }
}
