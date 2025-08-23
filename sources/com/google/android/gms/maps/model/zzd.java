package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.profile.settings.SettingsBaseActionHandlerImpl;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.maps.zzba;

/* compiled from: com.google.android.gms:play-services-maps@@18.2.0 */
@SafeParcelable.Class(creator = "FeatureLayerOptionsCreator")
/* loaded from: classes10.dex */
public final class zzd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new zze();
    private static final zzba zza = zzba.zzi("ADMINISTRATIVE_AREA_LEVEL_1", "ADMINISTRATIVE_AREA_LEVEL_2", SettingsBaseActionHandlerImpl.COUNTRY, "LOCALITY", "POSTAL_CODE", "SCHOOL_DISTRICT", new String[0]);

    @SafeParcelable.Field(getter = "getFeatureType", m49763id = 1)
    private final String zzb;

    @SafeParcelable.Constructor
    public zzd(@SafeParcelable.Param(m49764id = 1) String str) {
        this.zzb = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        String str = this.zzb;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, str, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
