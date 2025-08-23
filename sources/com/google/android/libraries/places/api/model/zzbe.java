package com.google.android.libraries.places.api.model;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzbe extends SearchAlongRouteParameters {
    private final Polyline zza;

    public zzbe(Polyline polyline) {
        if (polyline == null) {
            throw new NullPointerException("Null polyline");
        }
        this.zza = polyline;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SearchAlongRouteParameters) {
            return this.zza.equals(((SearchAlongRouteParameters) obj).getPolyline());
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.SearchAlongRouteParameters
    public final Polyline getPolyline() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        String string = this.zza.toString();
        StringBuilder sb4 = new StringBuilder(string.length() + 37);
        sb4.append("SearchAlongRouteParameters{polyline=");
        sb4.append(string);
        sb4.append("}");
        return sb4.toString();
    }
}
