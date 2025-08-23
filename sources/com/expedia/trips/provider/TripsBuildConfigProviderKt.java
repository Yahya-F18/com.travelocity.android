package com.expedia.trips.provider;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsBuildConfigProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsBuildConfigProviderViewModel;", "viewModel", "Lkotlin/Function0;", "", "content", "ProvideTripsBuildConfig", "(Lcom/expedia/trips/provider/TripsBuildConfigProviderViewModel;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ln0/u1;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "LocalTripsBuildConfigProvider", "Ln0/u1;", "getLocalTripsBuildConfigProvider", "()Ln0/u1;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsBuildConfigProviderKt {

    @NotNull
    private static final AbstractC53500u1<BuildConfigProvider> LocalTripsBuildConfigProvider = C53482q.m167588d(null, new Function0() { // from class: com.expedia.trips.provider.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsBuildConfigProviderKt.LocalTripsBuildConfigProvider$lambda$0();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final BuildConfigProvider LocalTripsBuildConfigProvider$lambda$0() {
        throw new IllegalStateException("No build config provided");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ProvideTripsBuildConfig(final com.expedia.trips.provider.TripsBuildConfigProviderViewModel r9, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.InterfaceC3048a r11, final int r12, final int r13) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.provider.TripsBuildConfigProviderKt.ProvideTripsBuildConfig(com.expedia.trips.provider.TripsBuildConfigProviderViewModel, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProvideTripsBuildConfig$lambda$1(TripsBuildConfigProviderViewModel tripsBuildConfigProviderViewModel, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ProvideTripsBuildConfig(tripsBuildConfigProviderViewModel, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    public static final AbstractC53500u1<BuildConfigProvider> getLocalTripsBuildConfigProvider() {
        return LocalTripsBuildConfigProvider;
    }
}
