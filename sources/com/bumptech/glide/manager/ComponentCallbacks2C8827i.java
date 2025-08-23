package com.bumptech.glide.manager;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import androidx.annotation.NonNull;

/* compiled from: FirstFrameAndAfterTrimMemoryWaiter.java */
/* renamed from: com.bumptech.glide.manager.i */
/* loaded from: classes17.dex */
public final class ComponentCallbacks2C8827i implements InterfaceC8829k, ComponentCallbacks2 {
    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(20);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8829k
    /* renamed from: a */
    public void mo35386a(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i14) {
    }
}
