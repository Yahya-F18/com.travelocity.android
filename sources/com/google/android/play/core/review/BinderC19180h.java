package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import gm3.C30376i;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: com.google.android.play.core.review.h */
/* loaded from: classes10.dex */
public final class BinderC19180h extends BinderC19179g {

    /* renamed from: h */
    public final String f63335h;

    public BinderC19180h(C19181i c19181i, TaskCompletionSource taskCompletionSource, String str) {
        super(c19181i, new C30376i("OnRequestInstallCallback"), taskCompletionSource);
        this.f63335h = str;
    }

    @Override // com.google.android.play.core.review.BinderC19179g, gm3.InterfaceC30375h
    /* renamed from: a */
    public final void mo52215a(Bundle bundle) throws RemoteException {
        super.mo52215a(bundle);
        this.f63333f.trySetResult(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
