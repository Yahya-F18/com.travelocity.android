package com.google.android.play.core.appupdate;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.play.core.appupdate.internal.AbstractC19145p;
import com.google.android.play.core.appupdate.internal.C19146q;
import com.google.android.play.core.install.InstallState;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.i */
/* loaded from: classes10.dex */
public final class C19126i extends AbstractC19145p {
    public C19126i(Context context) {
        super(new C19146q("AppUpdateListenerRegistry"), new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"), context);
    }

    @Override // com.google.android.play.core.appupdate.internal.AbstractC19145p
    /* renamed from: a */
    public final void mo52138a(Context context, Intent intent) {
        if (!context.getPackageName().equals(intent.getStringExtra("package.name"))) {
            this.f63273a.m52180a("ListenerRegistryBroadcastReceiver received broadcast for third party app: %s", intent.getStringExtra("package.name"));
            return;
        }
        this.f63273a.m52180a("List of extras in received intent:", new Object[0]);
        for (String str : intent.getExtras().keySet()) {
            this.f63273a.m52180a("Key: %s; value: %s", str, intent.getExtras().get(str));
        }
        InstallState installStateM52202f = InstallState.m52202f(intent, this.f63273a);
        this.f63273a.m52180a("ListenerRegistryBroadcastReceiver.onReceive: %s", installStateM52202f);
        m52178b(installStateM52202f);
    }
}
