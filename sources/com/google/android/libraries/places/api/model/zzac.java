package com.google.android.libraries.places.api.model;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzac extends zzel {
    private int zza;
    private int zzb;
    private byte zzc;

    public final zzel zza(int i14) {
        this.zza = i14;
        this.zzc = (byte) (this.zzc | 1);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzel
    public final zzel zzb(int i14) {
        this.zzb = i14;
        this.zzc = (byte) (this.zzc | 2);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzel
    public final LocalTime zzc() {
        if (this.zzc == 3) {
            return new zzcu(this.zza, this.zzb);
        }
        StringBuilder sb4 = new StringBuilder();
        if ((this.zzc & 1) == 0) {
            sb4.append(" hours");
        }
        if ((this.zzc & 2) == 0) {
            sb4.append(" minutes");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb4.toString()));
    }
}
