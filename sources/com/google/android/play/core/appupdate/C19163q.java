package com.google.android.play.core.appupdate;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.appupdate.internal.AbstractRunnableC19147r;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.q */
/* loaded from: classes10.dex */
public final class C19163q extends AbstractRunnableC19147r {

    /* renamed from: e */
    public final /* synthetic */ String f63303e;

    /* renamed from: f */
    public final /* synthetic */ TaskCompletionSource f63304f;

    /* renamed from: g */
    public final /* synthetic */ C19166t f63305g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19163q(C19166t c19166t, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f63305g = c19166t;
        this.f63303e = str;
        this.f63304f = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.play.core.appupdate.internal.k] */
    @Override // com.google.android.play.core.appupdate.internal.AbstractRunnableC19147r
    /* renamed from: a */
    public final void mo52185a() {
        try {
            ?? M52159e = this.f63305g.f63313a.m52159e();
            C19166t c19166t = this.f63305g;
            M52159e.mo52173u(c19166t.f63314b, C19166t.m52191b(c19166t, this.f63303e), new BinderC19165s(this.f63305g, this.f63304f, this.f63303e));
        } catch (RemoteException e14) {
            C19166t.f63311e.m52182c(e14, "requestUpdateInfo(%s)", this.f63303e);
            this.f63304f.trySetException(new RuntimeException(e14));
        }
    }
}
