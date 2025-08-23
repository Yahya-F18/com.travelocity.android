package com.google.android.libraries.places.widget.internal.p154ui;

import androidx.view.AbstractC1524s;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zza extends AbstractC1524s {
    final /* synthetic */ AutocompleteImplFragment zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zza(AutocompleteImplFragment autocompleteImplFragment, boolean z14) {
        super(true);
        this.zza = autocompleteImplFragment;
    }

    @Override // androidx.view.AbstractC1524s
    public final void handleOnBackPressed() {
        this.zza.zzg().zzj();
    }
}
