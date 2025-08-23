package com.quantummetric.instrument.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.annotation.NonNull;

/* renamed from: com.quantummetric.instrument.internal.h */
/* loaded from: classes11.dex */
public final class C20025h {

    /* renamed from: a */
    private ConnectivityManager f67851a;

    /* renamed from: b */
    private AnonymousClass1 f67852b;

    /* renamed from: c */
    private final Context f67853c;

    public C20025h(Context context) {
        this.f67853c = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.net.ConnectivityManager$NetworkCallback, com.quantummetric.instrument.internal.h$1] */
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public final void m57311a() {
        if (!C20020ed.m57210a(this.f67853c, "android.permission.ACCESS_NETWORK_STATE")) {
            C20012dx.m57161a(-53, "UNKNOWN", null, new C19991dc[0]);
            return;
        }
        this.f67851a = (ConnectivityManager) this.f67853c.getSystemService("connectivity");
        ?? r04 = new ConnectivityManager.NetworkCallback() { // from class: com.quantummetric.instrument.internal.h.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(@NonNull Network network) {
                super.onAvailable(network);
                C20025h.this.m57312b();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(@NonNull Network network) {
                super.onLost(network);
            }
        };
        this.f67852b = r04;
        this.f67851a.registerDefaultNetworkCallback(r04);
    }

    /* renamed from: b */
    public final void m57312b() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            if (!C20020ed.m57210a(this.f67853c, "android.permission.ACCESS_NETWORK_STATE") || C20014dz.m57169b()) {
                return;
            }
            Context context = this.f67853c;
            String str = "UNKNOWN";
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (C20020ed.m57210a(context, "android.permission.ACCESS_NETWORK_STATE") && (activeNetwork = connectivityManager.getActiveNetwork()) != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                if (networkCapabilities.hasTransport(1)) {
                    str = "WIFI";
                } else if (networkCapabilities.hasTransport(0)) {
                    str = "MOBILE";
                }
            }
            C20012dx.m57161a(-53, str, null, new C19991dc[0]);
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public final void m57313c() {
        ConnectivityManager connectivityManager = this.f67851a;
        if (connectivityManager != null) {
            connectivityManager.unregisterNetworkCallback(this.f67852b);
        }
    }
}
