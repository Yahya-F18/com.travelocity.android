package com.google.android.libraries.places.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import mm3.C52609q;
import nm3.AbstractC55510m0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzku {
    private final Context zza;

    public zzku(Context context) {
        C52609q.m165297r(context, "Context must not be null.");
        this.zza = context;
    }

    public final AbstractC55510m0 zza() throws PackageManager.NameNotFoundException {
        Context context = this.zza;
        String packageName = context.getPackageName();
        String strZza = zzki.zza(context.getPackageManager(), packageName);
        AbstractC55510m0.a aVarM172914a = AbstractC55510m0.m172914a();
        if (packageName != null) {
            aVarM172914a.m172937f("X-Android-Package", packageName);
        }
        if (strZza != null) {
            aVarM172914a.m172937f("X-Android-Cert", strZza);
        }
        return aVarM172914a.m172934c();
    }
}
