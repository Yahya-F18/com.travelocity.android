package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzkw extends zzle {
    private final AutocompleteActivityMode zza;
    private final AbstractC55507l0 zzb;
    private final zzlc zzc;
    private final String zzd;
    private final String zze;
    private final LocationBias zzf;
    private final LocationRestriction zzg;
    private final AbstractC55507l0 zzh;
    private final TypeFilter zzi;
    private final AbstractC55507l0 zzj;
    private final int zzk;
    private final int zzl;
    private final String zzm;

    public zzkw(AutocompleteActivityMode autocompleteActivityMode, AbstractC55507l0 abstractC55507l0, zzlc zzlcVar, String str, String str2, LocationBias locationBias, LocationRestriction locationRestriction, AbstractC55507l0 abstractC55507l02, TypeFilter typeFilter, AbstractC55507l0 abstractC55507l03, int i14, int i15, String str3) {
        if (autocompleteActivityMode == null) {
            throw new NullPointerException("Null mode");
        }
        this.zza = autocompleteActivityMode;
        if (abstractC55507l0 == null) {
            throw new NullPointerException("Null placeFields");
        }
        this.zzb = abstractC55507l0;
        if (zzlcVar == null) {
            throw new NullPointerException("Null origin");
        }
        this.zzc = zzlcVar;
        this.zzd = str;
        this.zze = str2;
        this.zzf = locationBias;
        this.zzg = locationRestriction;
        if (abstractC55507l02 == null) {
            throw new NullPointerException("Null countries");
        }
        this.zzh = abstractC55507l02;
        this.zzi = typeFilter;
        if (abstractC55507l03 == null) {
            throw new NullPointerException("Null typesFilter");
        }
        this.zzj = abstractC55507l03;
        this.zzk = i14;
        this.zzl = i15;
        this.zzm = str3;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        LocationBias locationBias;
        LocationRestriction locationRestriction;
        TypeFilter typeFilter;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzle) {
            zzle zzleVar = (zzle) obj;
            if (this.zza.equals(zzleVar.zza()) && this.zzb.equals(zzleVar.zzb()) && this.zzc.equals(zzleVar.zzc()) && ((str = this.zzd) != null ? str.equals(zzleVar.zzd()) : zzleVar.zzd() == null) && ((str2 = this.zze) != null ? str2.equals(zzleVar.zze()) : zzleVar.zze() == null) && ((locationBias = this.zzf) != null ? locationBias.equals(zzleVar.zzf()) : zzleVar.zzf() == null) && ((locationRestriction = this.zzg) != null ? locationRestriction.equals(zzleVar.zzg()) : zzleVar.zzg() == null) && this.zzh.equals(zzleVar.zzh()) && ((typeFilter = this.zzi) != null ? typeFilter.equals(zzleVar.zzi()) : zzleVar.zzi() == null) && this.zzj.equals(zzleVar.zzj()) && this.zzk == zzleVar.zzk() && this.zzl == zzleVar.zzl() && ((str3 = this.zzm) != null ? str3.equals(zzleVar.zzm()) : zzleVar.zzm() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode();
        String str = this.zzd;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.zze;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        LocationBias locationBias = this.zzf;
        int iHashCode4 = (iHashCode3 ^ (locationBias == null ? 0 : locationBias.hashCode())) * 1000003;
        LocationRestriction locationRestriction = this.zzg;
        int iHashCode5 = (((iHashCode4 ^ (locationRestriction == null ? 0 : locationRestriction.hashCode())) * 1000003) ^ this.zzh.hashCode()) * 1000003;
        TypeFilter typeFilter = this.zzi;
        int iHashCode6 = (((((((iHashCode5 ^ (typeFilter == null ? 0 : typeFilter.hashCode())) * 1000003) ^ this.zzj.hashCode()) * 1000003) ^ this.zzk) * 1000003) ^ this.zzl) * 1000003;
        String str3 = this.zzm;
        return iHashCode6 ^ (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String string2 = this.zzb.toString();
        int length2 = string2.length();
        String string3 = this.zzc.toString();
        int length3 = string3.length();
        AbstractC55507l0 abstractC55507l0 = this.zzj;
        TypeFilter typeFilter = this.zzi;
        AbstractC55507l0 abstractC55507l02 = this.zzh;
        LocationRestriction locationRestriction = this.zzg;
        String strValueOf = String.valueOf(this.zzf);
        String strValueOf2 = String.valueOf(locationRestriction);
        String string4 = abstractC55507l02.toString();
        String strValueOf3 = String.valueOf(typeFilter);
        String string5 = abstractC55507l0.toString();
        String str = this.zzd;
        int length4 = String.valueOf(str).length();
        String str2 = this.zze;
        int length5 = String.valueOf(str2).length();
        int length6 = strValueOf.length();
        int length7 = strValueOf2.length();
        int length8 = string4.length();
        int length9 = strValueOf3.length();
        int length10 = string5.length();
        int i14 = this.zzk;
        int length11 = String.valueOf(i14).length();
        int i15 = this.zzl;
        int length12 = String.valueOf(i15).length();
        String str3 = this.zzm;
        StringBuilder sb4 = new StringBuilder(length + 39 + length2 + 9 + length3 + 15 + length4 + 7 + length5 + 15 + length6 + 22 + length7 + 12 + length8 + 13 + length9 + 14 + length10 + 15 + length11 + 19 + length12 + 13 + String.valueOf(str3).length() + 1);
        sb4.append("AutocompleteOptions{mode=");
        sb4.append(string);
        sb4.append(", placeFields=");
        sb4.append(string2);
        sb4.append(", origin=");
        sb4.append(string3);
        sb4.append(", initialQuery=");
        sb4.append(str);
        sb4.append(", hint=");
        sb4.append(str2);
        sb4.append(", locationBias=");
        sb4.append(strValueOf);
        sb4.append(", locationRestriction=");
        sb4.append(strValueOf2);
        sb4.append(", countries=");
        sb4.append(string4);
        sb4.append(", typeFilter=");
        sb4.append(strValueOf3);
        sb4.append(", typesFilter=");
        sb4.append(string5);
        sb4.append(", primaryColor=");
        sb4.append(i14);
        sb4.append(", primaryColorDark=");
        sb4.append(i15);
        sb4.append(", regionCode=");
        sb4.append(str3);
        sb4.append("}");
        return sb4.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final AutocompleteActivityMode zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final AbstractC55507l0 zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final zzlc zzc() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final String zzd() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final String zze() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final LocationBias zzf() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final LocationRestriction zzg() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final AbstractC55507l0 zzh() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    @Deprecated
    public final TypeFilter zzi() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final AbstractC55507l0 zzj() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final int zzk() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final int zzl() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final String zzm() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.places.internal.zzle
    public final zzld zzn() {
        return new zzkv(this);
    }
}
