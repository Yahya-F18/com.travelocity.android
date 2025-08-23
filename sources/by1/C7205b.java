package by1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealsTrackingToggleActionInput.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lyw1/d;", "Lby1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyw1/d;)Lby1/a;", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: by1.b */
/* loaded from: classes18.dex */
public final class C7205b {
    @NotNull
    /* renamed from: a */
    public static final DealsTrackingToggleActionInput m30486a(@NotNull DealDiscoveryResultInput dealDiscoveryResultInput) {
        Intrinsics.checkNotNullParameter(dealDiscoveryResultInput, "<this>");
        return new DealsTrackingToggleActionInput(dealDiscoveryResultInput.m270726d(), dealDiscoveryResultInput.m270725c(), dealDiscoveryResultInput.m270728f(), dealDiscoveryResultInput.m270727e(), null, 16, null);
    }
}
