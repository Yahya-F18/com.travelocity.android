package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.InterfaceC8821c;
import p005a3.C0149a;

/* compiled from: DefaultConnectivityMonitorFactory.java */
/* renamed from: com.bumptech.glide.manager.f */
/* loaded from: classes17.dex */
public class C8824f implements InterfaceC8822d {
    @Override // com.bumptech.glide.manager.InterfaceC8822d
    @NonNull
    /* renamed from: a */
    public InterfaceC8821c mo35383a(@NonNull Context context, @NonNull InterfaceC8821c.a aVar) {
        boolean z14 = C0149a.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z14 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z14 ? new C8823e(context, aVar) : new C8834p();
    }
}
