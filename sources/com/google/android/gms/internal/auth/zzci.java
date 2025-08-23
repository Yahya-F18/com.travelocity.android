package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.C1739a1;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
public final class zzci {
    private final C1739a1 zza;

    public zzci(C1739a1 c1739a1) {
        this.zza = c1739a1;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        C1739a1 c1739a1;
        if (uri != null) {
            c1739a1 = (C1739a1) this.zza.get(uri.toString());
        } else {
            c1739a1 = null;
        }
        if (c1739a1 == null) {
            return null;
        }
        return (String) c1739a1.get("".concat(str3));
    }
}
