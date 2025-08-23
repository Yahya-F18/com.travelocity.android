package com.google.android.libraries.places.api.net;

import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.RoutingSummary;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzv extends SearchByTextResponse {
    private final List zza;
    private final List zzb;

    public /* synthetic */ zzv(List list, List list2, byte[] bArr) {
        this.zza = list;
        this.zzb = list2;
    }

    public final boolean equals(Object obj) {
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof SearchByTextResponse) {
            SearchByTextResponse searchByTextResponse = (SearchByTextResponse) obj;
            if (this.zza.equals(searchByTextResponse.getPlaces()) && ((list = this.zzb) != null ? list.equals(searchByTextResponse.getRoutingSummaries()) : searchByTextResponse.getRoutingSummaries() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.net.SearchByTextResponse
    public final List<Place> getPlaces() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.net.SearchByTextResponse
    public final List<RoutingSummary> getRoutingSummaries() {
        return this.zzb;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        List list = this.zzb;
        return (list == null ? 0 : list.hashCode()) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.zzb);
        StringBuilder sb4 = new StringBuilder(length + 47 + strValueOf.length() + 1);
        sb4.append("SearchByTextResponse{places=");
        sb4.append(string);
        sb4.append(", routingSummaries=");
        sb4.append(strValueOf);
        sb4.append("}");
        return sb4.toString();
    }
}
