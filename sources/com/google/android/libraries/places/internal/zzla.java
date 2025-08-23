package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzla extends zzlg {
    private final String zza;
    private final AbstractC55507l0 zzb;
    private final Place zzc;
    private final AutocompletePrediction zzd;
    private final Status zze;
    private final int zzf;

    public /* synthetic */ zzla(int i14, String str, AbstractC55507l0 abstractC55507l0, Place place, AutocompletePrediction autocompletePrediction, Status status, byte[] bArr) {
        this.zzf = i14;
        this.zza = str;
        this.zzb = abstractC55507l0;
        this.zzc = place;
        this.zzd = autocompletePrediction;
        this.zze = status;
    }

    public final boolean equals(Object obj) {
        String str;
        AbstractC55507l0 abstractC55507l0;
        Place place;
        AutocompletePrediction autocompletePrediction;
        Status status;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzlg) {
            zzlg zzlgVar = (zzlg) obj;
            if (this.zzf == zzlgVar.zzf() && ((str = this.zza) != null ? str.equals(zzlgVar.zza()) : zzlgVar.zza() == null) && ((abstractC55507l0 = this.zzb) != null ? abstractC55507l0.equals(zzlgVar.zzb()) : zzlgVar.zzb() == null) && ((place = this.zzc) != null ? place.equals(zzlgVar.zzc()) : zzlgVar.zzc() == null) && ((autocompletePrediction = this.zzd) != null ? autocompletePrediction.equals(zzlgVar.zzd()) : zzlgVar.zzd() == null) && ((status = this.zze) != null ? status.equals(zzlgVar.zze()) : zzlgVar.zze() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i14 = this.zzf;
        AbstractC55507l0 abstractC55507l0 = this.zzb;
        int iHashCode2 = abstractC55507l0 == null ? 0 : abstractC55507l0.hashCode();
        int i15 = iHashCode ^ ((i14 ^ 1000003) * 1000003);
        Place place = this.zzc;
        int iHashCode3 = ((((i15 * 1000003) ^ iHashCode2) * 1000003) ^ (place == null ? 0 : place.hashCode())) * 1000003;
        AutocompletePrediction autocompletePrediction = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (autocompletePrediction == null ? 0 : autocompletePrediction.hashCode())) * 1000003;
        Status status = this.zze;
        return iHashCode4 ^ (status != null ? status.hashCode() : 0);
    }

    public final String toString() {
        String str;
        switch (this.zzf) {
            case 1:
                str = "START";
                break;
            case 2:
                str = "RESET";
                break;
            case 3:
                str = "LOADING";
                break;
            case 4:
                str = "TRY_AGAIN_PROGRESS_LOADING";
                break;
            case 5:
                str = "SUCCESS_PREDICTIONS";
                break;
            case 6:
                str = "FAILURE_NO_PREDICTIONS";
                break;
            case 7:
                str = "FAILURE_PREDICTIONS";
                break;
            case 8:
                str = "SUCCESS_SELECTION";
                break;
            case 9:
                str = "FAILURE_SELECTION";
                break;
            default:
                str = "FAILURE_UNRESOLVABLE";
                break;
        }
        String str2 = this.zza;
        AbstractC55507l0 abstractC55507l0 = this.zzb;
        Place place = this.zzc;
        AutocompletePrediction autocompletePrediction = this.zzd;
        Status status = this.zze;
        int length = str.length();
        String strValueOf = String.valueOf(abstractC55507l0);
        String strValueOf2 = String.valueOf(place);
        String strValueOf3 = String.valueOf(autocompletePrediction);
        String strValueOf4 = String.valueOf(status);
        StringBuilder sb4 = new StringBuilder(length + 31 + String.valueOf(str2).length() + 14 + strValueOf.length() + 8 + strValueOf2.length() + 13 + strValueOf3.length() + 9 + strValueOf4.length() + 1);
        sb4.append("AutocompleteState{type=");
        sb4.append(str);
        sb4.append(", query=");
        sb4.append(str2);
        sb4.append(", predictions=");
        sb4.append(strValueOf);
        sb4.append(", place=");
        sb4.append(strValueOf2);
        sb4.append(", prediction=");
        sb4.append(strValueOf3);
        sb4.append(", status=");
        sb4.append(strValueOf4);
        sb4.append("}");
        return sb4.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzlg
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzlg
    public final AbstractC55507l0 zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzlg
    public final Place zzc() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzlg
    public final AutocompletePrediction zzd() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzlg
    public final Status zze() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzlg
    public final int zzf() {
        return this.zzf;
    }
}
