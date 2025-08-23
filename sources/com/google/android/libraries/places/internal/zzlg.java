package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;
import mm3.C52609q;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzlg {
    public static zzlg zzg() {
        return zzr(1).zzf();
    }

    public static zzlg zzh() {
        return zzr(2).zzf();
    }

    public static zzlg zzi() {
        return zzr(3).zzf();
    }

    public static zzlg zzj() {
        return zzr(4).zzf();
    }

    public static zzlg zzk(List list) {
        C52609q.m165296q(list);
        zzlf zzlfVarZzr = zzr(5);
        zzlfVarZzr.zzb(list);
        return zzlfVarZzr.zzf();
    }

    public static zzlg zzl(String str) {
        C52609q.m165296q(str);
        zzlf zzlfVarZzr = zzr(6);
        zzlfVarZzr.zza(str);
        return zzlfVarZzr.zzf();
    }

    public static zzlg zzm(String str, Status status) {
        C52609q.m165296q(str);
        C52609q.m165296q(status);
        zzlf zzlfVarZzr = zzr(7);
        zzlfVarZzr.zza(str);
        zzlfVarZzr.zze(status);
        return zzlfVarZzr.zzf();
    }

    public static zzlg zzn(Place place) {
        C52609q.m165296q(place);
        zzlf zzlfVarZzr = zzr(8);
        zzlfVarZzr.zzc(place);
        return zzlfVarZzr.zzf();
    }

    public static zzlg zzo(AutocompletePrediction autocompletePrediction, Status status) {
        C52609q.m165296q(autocompletePrediction);
        C52609q.m165296q(status);
        zzlf zzlfVarZzr = zzr(9);
        zzlfVarZzr.zzd(autocompletePrediction);
        zzlfVarZzr.zze(status);
        return zzlfVarZzr.zzf();
    }

    public static zzlg zzp() {
        zzlf zzlfVarZzr = zzr(10);
        zzlfVarZzr.zze(new Status(16));
        return zzlfVarZzr.zzf();
    }

    public static zzlg zzq(Status status) {
        C52609q.m165296q(status);
        zzlf zzlfVarZzr = zzr(10);
        zzlfVarZzr.zze(status);
        return zzlfVarZzr.zzf();
    }

    private static zzlf zzr(int i14) {
        zzkz zzkzVar = new zzkz();
        zzkzVar.zzg(i14);
        return zzkzVar;
    }

    public abstract String zza();

    public abstract AbstractC55507l0 zzb();

    public abstract Place zzc();

    public abstract AutocompletePrediction zzd();

    public abstract Status zze();

    public abstract int zzf();
}
