package com.google.android.libraries.places.api.model;

import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzd extends AddressComponent {
    private final String zza;
    private final String zzb;
    private final List zzc;

    public zzd(String str, String str2, List list) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        this.zzb = str2;
        if (list == null) {
            throw new NullPointerException("Null types");
        }
        this.zzc = list;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AddressComponent) {
            AddressComponent addressComponent = (AddressComponent) obj;
            if (this.zza.equals(addressComponent.getName()) && ((str = this.zzb) != null ? str.equals(addressComponent.getShortName()) : addressComponent.getShortName() == null) && this.zzc.equals(addressComponent.getTypes())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent
    public final String getName() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent
    public final String getShortName() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent
    public final List<String> getTypes() {
        return this.zzc;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        String str = this.zzb;
        return this.zzc.hashCode() ^ (((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003);
    }

    public final String toString() {
        String string = this.zzc.toString();
        String str = this.zzb;
        int length = String.valueOf(str).length();
        int length2 = string.length();
        String str2 = this.zza;
        StringBuilder sb4 = new StringBuilder(str2.length() + 34 + length + 8 + length2 + 1);
        sb4.append("AddressComponent{name=");
        sb4.append(str2);
        sb4.append(", shortName=");
        sb4.append(str);
        sb4.append(", types=");
        sb4.append(string);
        sb4.append("}");
        return sb4.toString();
    }
}
