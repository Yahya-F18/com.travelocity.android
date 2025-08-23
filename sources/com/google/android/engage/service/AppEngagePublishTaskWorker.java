package com.google.android.engage.service;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4956u;
import androidx.work.WorkerParameters;
import com.google.android.engage.service.AppEngageException;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.AbstractC19199g;
import com.google.common.util.concurrent.C19208p;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import mm3.InterfaceC52600h;
import p462o2.C56829c;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* loaded from: classes10.dex */
public abstract class AppEngagePublishTaskWorker extends AbstractC4956u {
    public AppEngagePublishTaskWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @NonNull
    /* renamed from: a */
    public abstract Task<Void> m49527a();

    @NonNull
    /* renamed from: c */
    public abstract AbstractC4956u.a m49528c(@NonNull AppEngageException appEngageException);

    @Override // androidx.work.AbstractC4956u
    @NonNull
    public InterfaceFutureC19207o<AbstractC4956u.a> startWork() {
        final Task<Void> taskM49527a = m49527a();
        return AbstractC19199g.m52267b(C56829c.m177247a(new C56829c.c() { // from class: dl3.p
            @Override // p462o2.C56829c.c
            /* renamed from: a */
            public final Object mo65561a(final C56829c.a aVar) {
                return taskM49527a.addOnCompleteListener(new OnCompleteListener() { // from class: dl3.s
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        C56829c.a aVar2 = aVar;
                        if (task.isCanceled()) {
                            aVar2.m177250c();
                            return;
                        }
                        if (task.isSuccessful()) {
                            aVar2.m177249b(task.getResult());
                            return;
                        }
                        Exception exception = task.getException();
                        if (exception == null) {
                            throw new IllegalStateException();
                        }
                        aVar2.m177252e(exception);
                    }
                });
            }
        })).m52269c(new InterfaceC52600h() { // from class: dl3.q
            @Override // mm3.InterfaceC52600h
            public final Object apply(Object obj) {
                return AbstractC4956u.a.m23594c();
            }
        }, C19208p.m52277a()).m52268a(AppEngageException.class, new InterfaceC52600h() { // from class: dl3.r
            @Override // mm3.InterfaceC52600h
            public final Object apply(Object obj) {
                return this.f77462d.m49528c((AppEngageException) obj);
            }
        }, C19208p.m52277a());
    }
}
