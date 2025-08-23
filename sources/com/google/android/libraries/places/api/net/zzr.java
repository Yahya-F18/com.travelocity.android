package com.google.android.libraries.places.api.net;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzr extends IsOpenResponse {
    private final Boolean zza;

    public zzr(Boolean bool) {
        this.zza = bool;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IsOpenResponse)) {
            return false;
        }
        IsOpenResponse isOpenResponse = (IsOpenResponse) obj;
        Boolean bool = this.zza;
        return bool == null ? isOpenResponse.isOpen() == null : bool.equals(isOpenResponse.isOpen());
    }

    public final int hashCode() {
        Boolean bool = this.zza;
        return (bool == null ? 0 : bool.hashCode()) ^ 1000003;
    }

    @Override // com.google.android.libraries.places.api.net.IsOpenResponse
    public final Boolean isOpen() {
        return this.zza;
    }

    public final String toString() {
        Boolean bool = this.zza;
        StringBuilder sb4 = new StringBuilder(String.valueOf(bool).length() + 23);
        sb4.append("IsOpenResponse{isOpen=");
        sb4.append(bool);
        sb4.append("}");
        return sb4.toString();
    }
}
