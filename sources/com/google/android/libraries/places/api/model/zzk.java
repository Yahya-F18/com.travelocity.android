package com.google.android.libraries.places.api.model;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzk extends zzef {
    private int zza;
    private int zzb;
    private byte zzc;

    @Override // com.google.android.libraries.places.api.model.zzef
    public final zzef zza(int i14) {
        this.zza = i14;
        this.zzc = (byte) (this.zzc | 1);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzef
    public final zzef zzb(int i14) {
        this.zzb = i14;
        this.zzc = (byte) (this.zzc | 2);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzef
    public final zzeg zzc() {
        if (this.zzc == 3) {
            return new zzby(this.zza, this.zzb);
        }
        StringBuilder sb4 = new StringBuilder();
        if ((this.zzc & 1) == 0) {
            sb4.append(" offset");
        }
        if ((this.zzc & 2) == 0) {
            sb4.append(" length");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb4.toString()));
    }
}
