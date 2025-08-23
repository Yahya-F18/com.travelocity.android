package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.C1737a;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
public final class zzcr {
    private static final C1737a zza = new C1737a();

    public static synchronized Uri zza(String str) {
        C1737a c1737a = zza;
        Uri uri = (Uri) c1737a.get("com.google.android.gms.auth_account");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
        c1737a.put("com.google.android.gms.auth_account", uri2);
        return uri2;
    }
}
