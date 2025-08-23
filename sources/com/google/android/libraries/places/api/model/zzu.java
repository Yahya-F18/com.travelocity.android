package com.google.android.libraries.places.api.model;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzu extends EncodedPolyline {
    private final String zza;

    public zzu(String str) {
        if (str == null) {
            throw new NullPointerException("Null encodedPolyline");
        }
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EncodedPolyline) {
            return this.zza.equals(((EncodedPolyline) obj).getEncodedPolyline());
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.EncodedPolyline
    public final String getEncodedPolyline() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        String str = this.zza;
        StringBuilder sb4 = new StringBuilder(str.length() + 33);
        sb4.append("EncodedPolyline{encodedPolyline=");
        sb4.append(str);
        sb4.append("}");
        return sb4.toString();
    }
}
