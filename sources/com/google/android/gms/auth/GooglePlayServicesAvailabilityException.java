package com.google.android.gms.auth;

import android.content.Intent;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
public class GooglePlayServicesAvailabilityException extends UserRecoverableAuthException {
    private final int zza;

    public GooglePlayServicesAvailabilityException(int i14, String str, Intent intent) {
        super(str, intent);
        this.zza = i14;
    }

    public int getConnectionStatusCode() {
        return this.zza;
    }
}
