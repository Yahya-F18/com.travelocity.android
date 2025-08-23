package com.google.android.libraries.places.api.model;

import com.google.android.libraries.places.api.model.Money;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzae extends Money.Builder {
    private String zza;
    private Long zzb;
    private Integer zzc;

    @Override // com.google.android.libraries.places.api.model.Money.Builder
    public final Integer getNanos() {
        Integer num = this.zzc;
        if (num != null) {
            return num;
        }
        throw new IllegalStateException("Property \"nanos\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Money.Builder
    public final Long getUnits() {
        Long l14 = this.zzb;
        if (l14 != null) {
            return l14;
        }
        throw new IllegalStateException("Property \"units\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Money.Builder
    public final Money.Builder setCurrencyCode(String str) {
        if (str == null) {
            throw new NullPointerException("Null currencyCode");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Money.Builder
    public final Money.Builder setNanos(Integer num) {
        if (num == null) {
            throw new NullPointerException("Null nanos");
        }
        this.zzc = num;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Money.Builder
    public final Money.Builder setUnits(Long l14) {
        if (l14 == null) {
            throw new NullPointerException("Null units");
        }
        this.zzb = l14;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Money.Builder
    public final Money zza() {
        Long l14;
        Integer num;
        String str = this.zza;
        if (str != null && (l14 = this.zzb) != null && (num = this.zzc) != null) {
            return new zzcw(str, l14, num);
        }
        StringBuilder sb4 = new StringBuilder();
        if (this.zza == null) {
            sb4.append(" currencyCode");
        }
        if (this.zzb == null) {
            sb4.append(" units");
        }
        if (this.zzc == null) {
            sb4.append(" nanos");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb4.toString()));
    }
}
