package pt2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.uq4;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUINavigationAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke/s3;", "Lpt2/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/s3;)Lpt2/e;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pt2.f */
/* loaded from: classes2.dex */
public final class C60976f {
    @NotNull
    /* renamed from: a */
    public static final TripsUINavigationAction m190426a(@NotNull UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "<this>");
        return new TripsUINavigationAction(uiLinkAction.getResource().getUri().getValue(), false, uiLinkAction.getTarget() == uq4.f202406g, uiLinkAction.getAccessibility(), uiLinkAction.getAnalytics().getClientSideAnalytics(), 2, null);
    }
}
