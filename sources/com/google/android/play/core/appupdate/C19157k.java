package com.google.android.play.core.appupdate;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.view.result.IntentSenderRequest;
import com.google.android.gms.tasks.Task;
import p224f.AbstractC26144b;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.k */
/* loaded from: classes10.dex */
public final class C19157k implements InterfaceC19118b {

    /* renamed from: a */
    public final C19166t f63292a;

    /* renamed from: b */
    public final C19126i f63293b;

    /* renamed from: c */
    public final Context f63294c;

    /* renamed from: d */
    public final Handler f63295d = new Handler(Looper.getMainLooper());

    public C19157k(C19166t c19166t, C19126i c19126i, Context context) {
        this.f63292a = c19166t;
        this.f63293b = c19126i;
        this.f63294c = context;
    }

    @Override // com.google.android.play.core.appupdate.InterfaceC19118b
    /* renamed from: a */
    public final boolean mo52126a(C19116a c19116a, AbstractC26144b<IntentSenderRequest> abstractC26144b, AbstractC19121d abstractC19121d) {
        if (c19116a == null || abstractC26144b == null || abstractC19121d == null || !c19116a.m52120b(abstractC19121d) || c19116a.m52124g()) {
            return false;
        }
        c19116a.m52123f();
        abstractC26144b.m77483a(new IntentSenderRequest.C1521a(c19116a.m52122d(abstractC19121d).getIntentSender()).m4792a());
        return true;
    }

    @Override // com.google.android.play.core.appupdate.InterfaceC19118b
    /* renamed from: b */
    public final Task<C19116a> mo52127b() {
        return this.f63292a.m52198c(this.f63294c.getPackageName());
    }
}
