package com.onetrust.otpublishers.headless.Internal.Network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Network.k */
/* loaded from: classes11.dex */
public class C19588k {
    /* renamed from: a */
    public boolean m55381a(@NonNull Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        boolean z14 = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
        OTLogger.m55341a(4, "NWUtils", "isConnected = " + z14);
        return z14;
    }
}
