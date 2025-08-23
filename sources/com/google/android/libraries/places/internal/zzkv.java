package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzkv extends zzld {
    private AutocompleteActivityMode zza;
    private AbstractC55507l0 zzb;
    private zzlc zzc;
    private String zzd;
    private String zze;
    private LocationBias zzf;
    private LocationRestriction zzg;
    private AbstractC55507l0 zzh;
    private TypeFilter zzi;
    private AbstractC55507l0 zzj;
    private int zzk;
    private int zzl;
    private String zzm;
    private byte zzn;

    public zzkv() {
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zza(AutocompleteActivityMode autocompleteActivityMode) {
        if (autocompleteActivityMode == null) {
            throw new NullPointerException("Null mode");
        }
        this.zza = autocompleteActivityMode;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zzb(List list) {
        this.zzb = AbstractC55507l0.m172900u(list);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zzc(zzlc zzlcVar) {
        if (zzlcVar == null) {
            throw new NullPointerException("Null origin");
        }
        this.zzc = zzlcVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zzd(String str) {
        this.zzd = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zze(String str) {
        this.zze = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zzf(LocationBias locationBias) {
        this.zzf = locationBias;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zzg(LocationRestriction locationRestriction) {
        this.zzg = locationRestriction;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zzh(List list) {
        this.zzh = AbstractC55507l0.m172900u(list);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zzi(TypeFilter typeFilter) {
        this.zzi = typeFilter;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zzj(List list) {
        this.zzj = AbstractC55507l0.m172900u(list);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zzk(int i14) {
        this.zzk = i14;
        this.zzn = (byte) (this.zzn | 1);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zzl(int i14) {
        this.zzl = i14;
        this.zzn = (byte) (this.zzn | 2);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzld zzm(String str) {
        this.zzm = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzld
    public final zzle zzn() {
        AutocompleteActivityMode autocompleteActivityMode;
        AbstractC55507l0 abstractC55507l0;
        zzlc zzlcVar;
        AbstractC55507l0 abstractC55507l02;
        AbstractC55507l0 abstractC55507l03;
        if (this.zzn == 3 && (autocompleteActivityMode = this.zza) != null && (abstractC55507l0 = this.zzb) != null && (zzlcVar = this.zzc) != null && (abstractC55507l02 = this.zzh) != null && (abstractC55507l03 = this.zzj) != null) {
            return new zzky(autocompleteActivityMode, abstractC55507l0, zzlcVar, this.zzd, this.zze, this.zzf, this.zzg, abstractC55507l02, this.zzi, abstractC55507l03, this.zzk, this.zzl, this.zzm);
        }
        StringBuilder sb4 = new StringBuilder();
        if (this.zza == null) {
            sb4.append(" mode");
        }
        if (this.zzb == null) {
            sb4.append(" placeFields");
        }
        if (this.zzc == null) {
            sb4.append(" origin");
        }
        if (this.zzh == null) {
            sb4.append(" countries");
        }
        if (this.zzj == null) {
            sb4.append(" typesFilter");
        }
        if ((this.zzn & 1) == 0) {
            sb4.append(" primaryColor");
        }
        if ((this.zzn & 2) == 0) {
            sb4.append(" primaryColorDark");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb4.toString()));
    }

    public zzkv(zzle zzleVar) {
        this.zza = zzleVar.zza();
        this.zzb = zzleVar.zzb();
        this.zzc = zzleVar.zzc();
        this.zzd = zzleVar.zzd();
        this.zze = zzleVar.zze();
        this.zzf = zzleVar.zzf();
        this.zzg = zzleVar.zzg();
        this.zzh = zzleVar.zzh();
        this.zzi = zzleVar.zzi();
        this.zzj = zzleVar.zzj();
        this.zzk = zzleVar.zzk();
        this.zzl = zzleVar.zzl();
        this.zzm = zzleVar.zzm();
        this.zzn = (byte) 3;
    }
}
