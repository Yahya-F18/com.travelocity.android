package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzgb extends com.google.android.gms.internal.measurement.zzbu implements zzfz {
    public zzgb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final zzap zza(zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        Parcel parcelZza = zza(21, parcelM49775b_);
        zzap zzapVar = (zzap) com.google.android.gms.internal.measurement.zzbw.zza(parcelZza, zzap.CREATOR);
        parcelZza.recycle();
        return zzapVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final String zzb(zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        Parcel parcelZza = zza(11, parcelM49775b_);
        String string = parcelZza.readString();
        parcelZza.recycle();
        return string;
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zzc(zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        zzb(27, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zzd(zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        zzb(4, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zze(zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        zzb(18, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zzf(zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        zzb(20, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zzg(zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        zzb(26, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zzh(zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        zzb(6, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zzi(zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        zzb(25, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final List<zzog> zza(zzp zzpVar, Bundle bundle) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, bundle);
        Parcel parcelZza = zza(24, parcelM49775b_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzog.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final List<zzpm> zza(zzp zzpVar, boolean z14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, z14);
        Parcel parcelZza = zza(7, parcelM49775b_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzpm.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final List<zzag> zza(String str, String str2, zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        Parcel parcelZza = zza(16, parcelM49775b_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzag.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final List<zzag> zza(String str, String str2, String str3) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        parcelM49775b_.writeString(str3);
        Parcel parcelZza = zza(17, parcelM49775b_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzag.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final List<zzpm> zza(String str, String str2, boolean z14, zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, z14);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        Parcel parcelZza = zza(14, parcelM49775b_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzpm.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final List<zzpm> zza(String str, String str2, String str3, boolean z14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        parcelM49775b_.writeString(str3);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, z14);
        Parcel parcelZza = zza(15, parcelM49775b_);
        ArrayList arrayListCreateTypedArrayList = parcelZza.createTypedArrayList(zzpm.CREATOR);
        parcelZza.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zza(zzp zzpVar, zzop zzopVar, zzgf zzgfVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzopVar);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzgfVar);
        zzb(29, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zza(zzbl zzblVar, zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzblVar);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        zzb(1, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zza(zzbl zzblVar, String str, String str2) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzblVar);
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        zzb(5, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zza(zzp zzpVar, Bundle bundle, zzga zzgaVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, bundle);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzgaVar);
        zzb(31, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zza(zzag zzagVar, zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzagVar);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        zzb(12, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zza(zzag zzagVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzagVar);
        zzb(13, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zza(long j14, String str, String str2, String str3) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeLong(j14);
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        parcelM49775b_.writeString(str3);
        zzb(10, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zza(Bundle bundle, zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, bundle);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        zzb(19, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zza(zzpm zzpmVar, zzp zzpVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpmVar);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        zzb(2, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final void zza(zzp zzpVar, zzae zzaeVar) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzpVar);
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzaeVar);
        zzb(30, parcelM49775b_);
    }

    @Override // com.google.android.gms.measurement.internal.zzfz
    public final byte[] zza(zzbl zzblVar, String str) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        com.google.android.gms.internal.measurement.zzbw.zza(parcelM49775b_, zzblVar);
        parcelM49775b_.writeString(str);
        Parcel parcelZza = zza(9, parcelM49775b_);
        byte[] bArrCreateByteArray = parcelZza.createByteArray();
        parcelZza.recycle();
        return bArrCreateByteArray;
    }
}
