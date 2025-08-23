package com.salesforce.marketingcloud.util;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.location.LocationServices;

/* renamed from: com.salesforce.marketingcloud.util.b */
/* loaded from: classes11.dex */
public class C20346b {

    /* renamed from: a */
    private static Boolean f69632a;

    /* renamed from: b */
    private static Boolean f69633b;

    private C20346b() {
    }

    /* renamed from: a */
    public static boolean m58997a() throws ClassNotFoundException {
        if (f69633b == null) {
            try {
                Class.forName("org.altbeacon.beacon.BeaconManager");
                f69633b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f69633b = Boolean.FALSE;
            }
        }
        return f69633b.booleanValue();
    }

    /* renamed from: b */
    public static boolean m58998b() {
        if (f69632a == null) {
            try {
                Api<Api.ApiOptions.NoOptions> api = LocationServices.API;
                f69632a = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f69632a = Boolean.FALSE;
            }
        }
        return f69632a.booleanValue();
    }
}
