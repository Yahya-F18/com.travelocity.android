package com.google.android.play.core.appupdate.internal;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.x */
/* loaded from: classes10.dex */
public final class C19153x extends AbstractRunnableC19147r {

    /* renamed from: e */
    public final /* synthetic */ IBinder f63288e;

    /* renamed from: f */
    public final /* synthetic */ ServiceConnectionC19128a0 f63289f;

    public C19153x(ServiceConnectionC19128a0 serviceConnectionC19128a0, IBinder iBinder) {
        this.f63289f = serviceConnectionC19128a0;
        this.f63288e = iBinder;
    }

    @Override // com.google.android.play.core.appupdate.internal.AbstractRunnableC19147r
    /* renamed from: a */
    public final void mo52185a() throws RemoteException {
        this.f63289f.f63248d.f63262m = AbstractBinderC19139j.m52174T(this.f63288e);
        C19130b0.m52156q(this.f63289f.f63248d);
        this.f63289f.f63248d.f63256g = false;
        Iterator it = this.f63289f.f63248d.f63253d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f63289f.f63248d.f63253d.clear();
    }
}
