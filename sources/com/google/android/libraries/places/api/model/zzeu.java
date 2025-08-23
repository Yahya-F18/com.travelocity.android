package com.google.android.libraries.places.api.model;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.RoutingParameters;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzeu implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    @SuppressLint({"AmbiguousGranuleClass"})
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return RoutingParameters.RoutingPreference.valueOf((String) C52609q.m165296q(parcel.readString()));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i14) {
        return new RoutingParameters.RoutingPreference[i14];
    }
}
