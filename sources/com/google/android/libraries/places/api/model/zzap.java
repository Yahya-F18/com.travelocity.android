package com.google.android.libraries.places.api.model;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzap extends PhotoMetadata {
    private final String zza;
    private final int zzb;
    private final int zzc;
    private final String zzd;
    private final String zze;
    private final AuthorAttributions zzf;

    public zzap(String str, int i14, int i15, String str2, String str3, AuthorAttributions authorAttributions) {
        if (str == null) {
            throw new NullPointerException("Null attributions");
        }
        this.zza = str;
        this.zzb = i14;
        this.zzc = i15;
        if (str2 == null) {
            throw new NullPointerException("Null photoReference");
        }
        this.zzd = str2;
        this.zze = str3;
        this.zzf = authorAttributions;
    }

    public final boolean equals(Object obj) {
        String str;
        AuthorAttributions authorAttributions;
        if (obj == this) {
            return true;
        }
        if (obj instanceof PhotoMetadata) {
            PhotoMetadata photoMetadata = (PhotoMetadata) obj;
            if (this.zza.equals(photoMetadata.getAttributions()) && this.zzb == photoMetadata.getHeight() && this.zzc == photoMetadata.getWidth() && this.zzd.equals(photoMetadata.zza()) && ((str = this.zze) != null ? str.equals(photoMetadata.zzb()) : photoMetadata.zzb() == null) && ((authorAttributions = this.zzf) != null ? authorAttributions.equals(photoMetadata.getAuthorAttributions()) : photoMetadata.getAuthorAttributions() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public String getAttributions() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public AuthorAttributions getAuthorAttributions() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public int getHeight() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public int getWidth() {
        return this.zzc;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc) * 1000003) ^ this.zzd.hashCode();
        String str = this.zze;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        AuthorAttributions authorAttributions = this.zzf;
        return iHashCode2 ^ (authorAttributions != null ? authorAttributions.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzf);
        int i14 = this.zzb;
        int length = String.valueOf(i14).length();
        int i15 = this.zzc;
        int length2 = String.valueOf(i15).length();
        String str = this.zze;
        int length3 = String.valueOf(str).length();
        int length4 = strValueOf.length();
        String str2 = this.zza;
        int length5 = str2.length() + 36 + length + 8 + length2;
        String str3 = this.zzd;
        StringBuilder sb4 = new StringBuilder(length5 + 17 + str3.length() + 7 + length3 + 21 + length4 + 1);
        sb4.append("PhotoMetadata{attributions=");
        sb4.append(str2);
        sb4.append(", height=");
        sb4.append(i14);
        sb4.append(", width=");
        sb4.append(i15);
        sb4.append(", photoReference=");
        sb4.append(str3);
        sb4.append(", name=");
        sb4.append(str);
        sb4.append(", authorAttributions=");
        sb4.append(strValueOf);
        sb4.append("}");
        return sb4.toString();
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final String zza() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final String zzb() {
        return this.zze;
    }
}
