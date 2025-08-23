package com.google.android.libraries.places.widget.internal.p154ui;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.internal.zzkp;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzb extends RecyclerView.AbstractC4683u {
    final /* synthetic */ AutocompleteImplFragment zza;

    public zzb(AutocompleteImplFragment autocompleteImplFragment) {
        this.zza = autocompleteImplFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
    public final void onScrollStateChanged(RecyclerView recyclerView, int i14) {
        if (i14 == 1) {
            try {
                this.zza.zzg().zze();
                this.zza.zzh().clearFocus();
            } catch (Error | RuntimeException e14) {
                zzkp.zzb(e14);
                throw e14;
            }
        }
    }
}
