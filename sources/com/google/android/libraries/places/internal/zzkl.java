package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzkl extends zzkn {
    private final String zza;
    private final int zzb;
    private final int zzc;

    public /* synthetic */ zzkl(String str, int i14, int i15, byte[] bArr) {
        this.zza = str;
        this.zzb = i14;
        this.zzc = i15;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzkn) {
            zzkn zzknVar = (zzkn) obj;
            if (this.zza.equals(zzknVar.zza()) && this.zzb == zzknVar.zzb() && this.zzc == zzknVar.zzc()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzc ^ ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb) * 1000003);
    }

    public final String toString() {
        String str = this.zzc != 1 ? "AUTOCOMPLETE_WIDGET" : "PROGRAMMATIC_API";
        int i14 = this.zzb;
        String str2 = this.zza;
        StringBuilder sb4 = new StringBuilder(str2.length() + 40 + String.valueOf(i14).length() + 16 + str.length() + 1);
        sb4.append("ClientProfile{packageName=");
        sb4.append(str2);
        sb4.append(", versionCode=");
        sb4.append(i14);
        sb4.append(", requestSource=");
        sb4.append(str);
        sb4.append("}");
        return sb4.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzkn
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzkn
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzkn
    public final int zzc() {
        return this.zzc;
    }
}
