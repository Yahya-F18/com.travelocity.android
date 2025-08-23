package com.google.android.libraries.places.api.model;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzaa extends zzek {
    private int zza;
    private int zzb;
    private int zzc;
    private byte zzd;

    public final zzek zza(int i14) {
        this.zza = i14;
        this.zzd = (byte) (this.zzd | 1);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzek
    public final zzek zzb(int i14) {
        this.zzb = i14;
        this.zzd = (byte) (this.zzd | 2);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzek
    public final zzek zzc(int i14) {
        this.zzc = i14;
        this.zzd = (byte) (this.zzd | 4);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzek
    public final LocalDate zzd() {
        if (this.zzd == 7) {
            return new zzcs(this.zza, this.zzb, this.zzc);
        }
        StringBuilder sb4 = new StringBuilder();
        if ((this.zzd & 1) == 0) {
            sb4.append(" year");
        }
        if ((this.zzd & 2) == 0) {
            sb4.append(" month");
        }
        if ((this.zzd & 4) == 0) {
            sb4.append(" day");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb4.toString()));
    }
}
