package com.google.android.gms.common;

import android.content.Intent;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* loaded from: classes10.dex */
public class GooglePlayServicesRepairableException extends UserRecoverableException {
    private final int zza;

    public GooglePlayServicesRepairableException(int i14, @NonNull String str, @NonNull Intent intent) {
        super(str, intent);
        this.zza = i14;
    }

    public int getConnectionStatusCode() {
        return this.zza;
    }
}
