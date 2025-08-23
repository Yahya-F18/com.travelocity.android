package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.InterfaceC8821c;

/* compiled from: DefaultConnectivityMonitor.java */
/* renamed from: com.bumptech.glide.manager.e */
/* loaded from: classes17.dex */
public final class C8823e implements InterfaceC8821c {

    /* renamed from: d */
    public final Context f44175d;

    /* renamed from: e */
    public final InterfaceC8821c.a f44176e;

    public C8823e(@NonNull Context context, @NonNull InterfaceC8821c.a aVar) {
        this.f44175d = context.getApplicationContext();
        this.f44176e = aVar;
    }

    /* renamed from: i */
    public final void m35384i() {
        SingletonConnectivityReceiver.m35367a(this.f44175d).m35370d(this.f44176e);
    }

    /* renamed from: j */
    public final void m35385j() {
        SingletonConnectivityReceiver.m35367a(this.f44175d).m35371e(this.f44176e);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public void onStart() {
        m35384i();
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public void onStop() {
        m35385j();
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public void onDestroy() {
    }
}
