package com.google.android.libraries.places.api.auth;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzd extends zzb {
    private final boolean zzb;
    private final String zzc;
    private final String zzd;

    public /* synthetic */ zzd(boolean z14, String str, String str2, byte[] bArr) {
        this.zzb = z14;
        this.zzc = str;
        this.zzd = str2;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzb) {
            zzb zzbVar = (zzb) obj;
            if (this.zzb == zzbVar.zza() && ((str = this.zzc) != null ? str.equals(zzbVar.zzb()) : zzbVar.zzb() == null) && ((str2 = this.zzd) != null ? str2.equals(zzbVar.zzc()) : zzbVar.zzc() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zzc;
        int iHashCode = (str == null ? 0 : str.hashCode()) ^ (((true != this.zzb ? 1237 : 1231) ^ 1000003) * 1000003);
        String str2 = this.zzd;
        return (iHashCode * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        boolean z14 = this.zzb;
        int length = String.valueOf(z14).length();
        String str = this.zzc;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzd;
        StringBuilder sb4 = new StringBuilder(length + 47 + length2 + 26 + String.valueOf(str2).length() + 1);
        sb4.append("AppCheckResult{appCheckEnabled=");
        sb4.append(z14);
        sb4.append(", appCheckToken=");
        sb4.append(str);
        sb4.append(", appCheckTokenFetchError=");
        sb4.append(str2);
        sb4.append("}");
        return sb4.toString();
    }

    @Override // com.google.android.libraries.places.api.auth.zzb
    public final boolean zza() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.auth.zzb
    public final String zzb() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.auth.zzb
    public final String zzc() {
        return this.zzd;
    }
}
