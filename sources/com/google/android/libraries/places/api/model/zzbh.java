package com.google.android.libraries.places.api.model;

import com.google.android.libraries.places.api.model.SubDestination;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbh extends SubDestination.Builder {
    private String zza;
    private String zzb;

    @Override // com.google.android.libraries.places.api.model.SubDestination.Builder
    public final SubDestination build() {
        String str;
        String str2 = this.zza;
        if (str2 != null && (str = this.zzb) != null) {
            return new zzec(str2, str);
        }
        StringBuilder sb4 = new StringBuilder();
        if (this.zza == null) {
            sb4.append(" id");
        }
        if (this.zzb == null) {
            sb4.append(" name");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb4.toString()));
    }

    @Override // com.google.android.libraries.places.api.model.SubDestination.Builder
    public final SubDestination.Builder setId(String str) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.SubDestination.Builder
    public final SubDestination.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zzb = str;
        return this;
    }
}
