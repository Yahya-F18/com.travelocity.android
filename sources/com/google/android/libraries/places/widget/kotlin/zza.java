package com.google.android.libraries.places.widget.kotlin;

import com.google.android.libraries.places.widget.AutocompleteSupportFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
final class zza extends Lambda implements Function0 {
    final /* synthetic */ AutocompleteSupportFragment zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zza(AutocompleteSupportFragment autocompleteSupportFragment) {
        super(0);
        this.zza = autocompleteSupportFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        this.zza.setOnPlaceSelectedListener(null);
        return Unit.f159932a;
    }
}
