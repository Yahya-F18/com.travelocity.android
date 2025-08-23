package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzky extends zzkw {
    public static final Parcelable.Creator<zzky> CREATOR = new zzkx();

    public zzky(AutocompleteActivityMode autocompleteActivityMode, AbstractC55507l0 abstractC55507l0, zzlc zzlcVar, String str, String str2, LocationBias locationBias, LocationRestriction locationRestriction, AbstractC55507l0 abstractC55507l02, TypeFilter typeFilter, AbstractC55507l0 abstractC55507l03, int i14, int i15, String str3) {
        super(autocompleteActivityMode, abstractC55507l0, zzlcVar, str, str2, locationBias, locationRestriction, abstractC55507l02, typeFilter, abstractC55507l03, i14, i15, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        parcel.writeParcelable(zza(), i14);
        parcel.writeList(zzb().mo172856b());
        parcel.writeParcelable(zzc(), i14);
        if (zzd() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(zzd());
        }
        if (zze() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(zze());
        }
        parcel.writeParcelable(zzf(), i14);
        parcel.writeParcelable(zzg(), i14);
        parcel.writeList(zzh().mo172856b());
        parcel.writeParcelable(zzi(), i14);
        parcel.writeList(zzj().mo172856b());
        parcel.writeInt(zzk());
        parcel.writeInt(zzl());
        if (zzm() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(zzm());
        }
    }
}
