package com.google.android.libraries.places.api.net.kotlin;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest$Builder;", "invoke"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
final class zzi extends Lambda implements Function1 {
    final /* synthetic */ CancellationTokenSource zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzi(CancellationTokenSource cancellationTokenSource) {
        super(1);
        this.zza = cancellationTokenSource;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        FindCurrentPlaceRequest.Builder findCurrentPlaceRequest = (FindCurrentPlaceRequest.Builder) obj;
        Intrinsics.checkNotNullParameter(findCurrentPlaceRequest, "$this$findCurrentPlaceRequest");
        findCurrentPlaceRequest.setCancellationToken(this.zza.getToken());
        return Unit.f159932a;
    }
}
