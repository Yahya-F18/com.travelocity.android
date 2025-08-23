package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import mm3.C52615w;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzly implements Parcelable {
    public static final Parcelable.Creator<zzly> CREATOR = new zzlx();
    private final zzlc zza;
    private final AutocompleteActivityMode zzb;
    private final AutocompleteSessionToken zzc;
    private boolean zzd;
    private boolean zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;
    private boolean zzk;
    private String zzl;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zzp;
    private long zzq;
    private final zzdj zzr;

    public /* synthetic */ zzly(Parcel parcel, byte[] bArr) {
        this.zza = (zzlc) parcel.readParcelable(zzlc.class.getClassLoader());
        this.zzb = (AutocompleteActivityMode) parcel.readParcelable(AutocompleteActivityMode.class.getClassLoader());
        this.zzc = (AutocompleteSessionToken) parcel.readParcelable(AutocompleteSessionToken.class.getClassLoader());
        this.zzj = zzB(parcel);
        this.zzd = zzB(parcel);
        this.zze = zzB(parcel);
        this.zzi = parcel.readInt();
        this.zzf = parcel.readInt();
        this.zzg = parcel.readInt();
        this.zzk = zzB(parcel);
        this.zzh = parcel.readInt();
        this.zzl = C52615w.m165337e(parcel.readString());
        this.zzm = parcel.readInt();
        this.zzn = parcel.readInt();
        this.zzo = zzB(parcel);
        this.zzp = parcel.readInt();
        this.zzq = parcel.readLong();
        this.zzr = new zzdm();
    }

    private static boolean zzB(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    private final boolean zzC() {
        return this.zzq != -1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        parcel.writeParcelable(this.zza, i14);
        parcel.writeParcelable(this.zzb, i14);
        parcel.writeParcelable(this.zzc, i14);
        parcel.writeInt(this.zzj ? 1 : 0);
        parcel.writeInt(this.zzd ? 1 : 0);
        parcel.writeInt(this.zze ? 1 : 0);
        parcel.writeInt(this.zzi);
        parcel.writeInt(this.zzf);
        parcel.writeInt(this.zzg);
        parcel.writeInt(this.zzk ? 1 : 0);
        parcel.writeInt(this.zzh);
        parcel.writeString(this.zzl);
        parcel.writeInt(this.zzm);
        parcel.writeInt(this.zzn);
        parcel.writeInt(this.zzo ? 1 : 0);
        parcel.writeInt(this.zzp);
        parcel.writeLong(this.zzq);
    }

    public final void zzA() {
        if (zzC()) {
            this.zzp += (int) (this.zzr.zza() - this.zzq);
            this.zzq = -1L;
        }
    }

    public final zzlc zza() {
        return this.zza;
    }

    public final AutocompleteActivityMode zzb() {
        return this.zzb;
    }

    public final AutocompleteSessionToken zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzj;
    }

    public final boolean zze() {
        return this.zzd;
    }

    public final boolean zzf() {
        return this.zze;
    }

    public final int zzg() {
        return this.zzi;
    }

    public final int zzh() {
        return this.zzf;
    }

    public final int zzi() {
        return this.zzg;
    }

    public final int zzj() {
        return this.zzh;
    }

    public final String zzk() {
        return this.zzl;
    }

    public final int zzl() {
        return this.zzm;
    }

    public final int zzm() {
        return this.zzn;
    }

    public final boolean zzn() {
        return this.zzo;
    }

    public final int zzo() {
        return this.zzp;
    }

    public final void zzp(int i14) {
        this.zzj = true;
        this.zzi = i14;
    }

    public final void zzq() {
        this.zzd = true;
    }

    public final void zzr() {
        if (this.zzd || this.zzk) {
            return;
        }
        this.zze = true;
    }

    public final void zzs() {
        this.zzf++;
    }

    public final void zzt() {
        this.zzg++;
    }

    public final void zzu() {
        this.zzk = true;
    }

    public final void zzv() {
        this.zzh++;
    }

    public final void zzw(String str) {
        this.zzm++;
        this.zzl = str;
    }

    public final void zzx() {
        this.zzn++;
    }

    public final void zzy() {
        this.zzo = true;
    }

    public final void zzz() {
        if (zzC()) {
            return;
        }
        this.zzq = this.zzr.zza();
    }

    public zzly(zzlc zzlcVar, AutocompleteActivityMode autocompleteActivityMode, String str, zzdj zzdjVar) {
        this.zza = zzlcVar;
        this.zzb = autocompleteActivityMode;
        this.zzc = AutocompleteSessionToken.newInstance();
        this.zzl = C52615w.m165337e(str);
        this.zzi = -1;
        this.zzq = -1L;
        this.zzr = zzdjVar;
    }
}
