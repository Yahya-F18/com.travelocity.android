package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.ServiceConnectionC19361h1;
import p594s3.ExecutorC67140i;

/* compiled from: WithinAppServiceBinder.java */
/* renamed from: com.google.firebase.messaging.e1 */
/* loaded from: classes10.dex */
public class BinderC19352e1 extends Binder {

    /* renamed from: e */
    public final a f63966e;

    /* compiled from: WithinAppServiceBinder.java */
    /* renamed from: com.google.firebase.messaging.e1$a */
    public interface a {
        /* renamed from: a */
        Task<Void> mo53482a(Intent intent);
    }

    public BinderC19352e1(a aVar) {
        this.f63966e = aVar;
    }

    /* renamed from: b */
    public void m53481b(final ServiceConnectionC19361h1.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f63966e.mo53482a(aVar.f63986a).addOnCompleteListener(new ExecutorC67140i(), new OnCompleteListener() { // from class: com.google.firebase.messaging.d1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                aVar.m53499d();
            }
        });
    }
}
