package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzld {
    public abstract zzld zza(AutocompleteActivityMode autocompleteActivityMode);

    public abstract zzld zzb(List list);

    public abstract zzld zzc(zzlc zzlcVar);

    public abstract zzld zzd(String str);

    public abstract zzld zze(String str);

    public abstract zzld zzf(LocationBias locationBias);

    public abstract zzld zzg(LocationRestriction locationRestriction);

    public abstract zzld zzh(List list);

    @Deprecated
    public abstract zzld zzi(TypeFilter typeFilter);

    public abstract zzld zzj(List list);

    public abstract zzld zzk(int i14);

    public abstract zzld zzl(int i14);

    public abstract zzld zzm(String str);

    public abstract zzle zzn();

    @Deprecated
    public final zzld zzo(String str) {
        return zzh(str == null ? AbstractC55507l0.m172888A() : AbstractC55507l0.m172889B(str));
    }
}
